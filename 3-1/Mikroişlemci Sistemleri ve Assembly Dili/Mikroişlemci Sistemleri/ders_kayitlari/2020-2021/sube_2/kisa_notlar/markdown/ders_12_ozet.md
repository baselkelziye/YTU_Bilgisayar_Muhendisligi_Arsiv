# Ders 12 Çalışma Özeti: Kesme Vektör Tablosu, 8259A Programlanabilir Kesme Denetleyicisi ve Kesme Programlama Örnekleri

## Genel Konular

- Kesme kavramının tekrarı
  - Kesme, işlemcinin bir olayı belirli aralıklarla yoklamak yerine olay gerçekleştiğinde gelen bir sinyalle haberdar edilmesidir. İşlemci o anki işine ara verir, kesmenin nedenine çözüm üretir, sonra kaldığı yerden devam eder.
  - Derste verilen benzetme: ders çalışırken 5 dakikada bir kovanın dolup dolmadığına bakmak yerine, kova dolunca bir hoparlörün haber vermesi.
- Kesme kaynakları (ekrandan, 00:10:00)
  - Yazılımsal: `INT`, `INTO`, `INT 3`.
  - Donanımsal: `INTR` ve `NMI`. Donanım kesmesinin onay (acknowledge) sinyali $\overline{INTA}$ ucundan gönderilir.
  - Kesmeyle ilgili bayraklar: `IF` (interrupt flag) ve `TF` (trap flag).
  - Kesme alt programından dönüş komutu: `IRET`.
- Kesme vektör tablosu (ekrandan, 00:15:00)
  - Tablo program değil, kesme alt programlarının adreslerini (CS ve IP) tutar.
  - 000H ile 3FFH arasında, toplam 1024 baytlık bir alandır. Her kesme tipi 4 bayt kaplar (2 bayt offset/IP, 2 bayt segment/CS). Bu yüzden 1024 / 4 = 256 kesme tipi vardır.
  - Her 4 baytlık girişin düzeni alttan üste: Offset (low), Offset (high), Segment (low), Segment (high).
  - Ayrılmış tipler:
    - 000H: Tip 0, sıfıra bölme (Divide By 0)
    - 004H: Tip 1, Single Step
    - 008H: Tip 2, NMI
    - 00CH: Tip 3, 1 baytlık Breakpoint
    - 010H: Tip 4, Overflow
  - 014H-080H arası: Reserved Interrupt Pointers. 080H-3FFH arası: kullanıcının kullanabileceği Available Interrupt Pointers.
  - Tip numarasından adres: $\text{adres} = 4 \times \text{tip}$ (örnek: tip 4 → 10H).
- Kesme işleminin adımları (ekrandan, 00:25:00)
  - Öncelik sırasıyla kesme olup olmadığı denetlenir.
  - Bayrak yazmacı yığına atılır (PUSHF), ardından `IF` ve `TF` sıfırlanır.
  - CS ve IP yığına atılır; yeni CS ve IP kesme vektör tablosundan okunur.
  - Kesme alt programı yürütülür, sonunda `IRET` ile dönülür: POP IP, POP CS, POPF.
  - POPF sayesinde, kesmeden önce `IF=1` ise dönüşte kesmeler otomatik olarak yeniden açık olur.
- Kesme bayrakları (ekrandan, 00:20:00)
  - `INTR` ucu yalnız `IF=1` ise kesme oluşturabilir. NMI'nin bayrağı yoktur, maskelenemez.
  - `TF=1` ise her komuttan sonra single-step kesmesi oluşur (debug amaçlı).
  - `STI` (set interrupt flag) ve `CLI` (clear interrupt flag) komutları vardır; `TF` için özel komut yoktur.
  - FLAGS yazmacında `I` biti 9. bit, `T` biti 8. bittir.
- INTR ile kesme kabulü ve tip bilgisi
  - Kesme denetleyicisi INTR ucunu 1 yapar. İşlemci iki $\overline{INTA}$ darbesi gönderir: ilki yalnız "aldım" anlamındadır, ikincisinden sonra denetleyici kesme tipini (vektör numarasını) veri yoluna koyar.
  - Veri yoluna adres değil tip numarası konur; adres işlemci içinde tip × 4 ile hesaplanır.
  - Basit donanım örneği: anahtarlarla ayarlanan bir tip numarası, $\overline{INTA}$ ile etkinleşen bir 74LS244 tamponu üzerinden veri yoluna verilir. Birkaç kesme kaynağı aynı yolla farklı tip numaraları üretecek şekilde genişletilebilir.
  - Daisy chain: birden fazla 8255'in kesme çıkışları VEYA'lanarak tek INTR ucuna bağlanır. Bu yöntemde kesmenin geldiği bilinir ama tipi bilinmez; kaynağı bulmak için C portları yazılımla tek tek denetlenir.
- 8259A PIC (programlanabilir kesme denetleyicisi) (ekrandan, 00:35:00)
  - 8 kesme istek girişi (IR0-IR7) vardır; master-slave (kaskat) bağlantıyla 8 × 8 = 64 kesmeye genişletilebilir. İsteklere öncelik atar ve maskeleme yapar.
  - Uçlar: D0-D7 veri, IR0-IR7 kesme istekleri, $\overline{WR}$, $\overline{RD}$, $\overline{CS}$, INT (işlemcinin INTR ucuna), $\overline{INTA}$ (işlemcinin $\overline{INTA}$ ucundan), A0 adres ucu, CAS2-CAS0 kaskat seçim uçları, $SP/\overline{EN}$ (slave program/enable buffer).
  - İç yapı: IRR (interrupt request register), ISR (in-service register), öncelik çözücü ve maske yazmacı.
- Kesme işlemleri sıralaması (ekrandan, 00:40:00)
  - IR7-0 uçlarından biri ya da birkaçı 1'e çıkar; 8259 istekleri değerlendirip CPU'ya INTR gönderir.
  - CPU $\overline{INTA}$ ile karşılık verir; en yüksek öncelikli kesmenin ISR biti 1, IRR biti 0 yapılır.
  - CPU ikinci $\overline{INTA}$ darbesini gönderir; 8259A kesme vektör numarasını veri yoluna koyar.
  - AEOI modunda ISR biti otomatik 0 yapılır; EOI modunda bunun için uygun bir komut beklenir.
- Komut kelimeleri: ICW ve OCW
  - Dört ICW (başlatma) ve üç OCW (işletim) kelimesi vardır. ICW'ler belirli bir akışla yazılır: önce A0=0 ile ICW1, sonra A0=1 ile ICW2; ICW1'de SNGL=0 ise ICW3, IC4=1 ise ICW4 yazılır.
  - ICW1 (A0=0, ekrandan, 00:45:00): D7-D5 = 0 (x86 için), D4 = 1, D3 = LTIM (1 seviye, 0 kenar tetikleme), D2 = 0, D1 = SNGL (1 tek, 0 kaskat), D0 = IC4 (1 ise ICW4 gerekir).
  - ICW2 (A0=1): T7-T0, IR0'a atanan vektör (tip) numarası.
  - ICW3: master'da hangi IR girişine slave bağlı olduğunu, slave'de kendi kimliğini (ör. 111 → 7) verir.
  - ICW4: µPM biti 8086 için 1, AEOI biti otomatik kesme sonu için 1 yapılır.
  - OCW1 (A0=1, ekrandan, 00:50:00): M7-M0 maske bitleri, 1 = maske kurulu.
  - OCW2 (A0=0): R (rotate), SL (specific), EOI, L2-L0 (işlem yapılacak IR seviyesi).
  - OCW3 (A0=0): ESMM, SMM (special mask mode), P (poll command), RR ve RIS (register read mode).
- Örnek 1: düğmeyle tetiklenen tip 40H kesmesi (Proteus, ekrandan, 01:05:00 ve 01:10:00)
  - 8259'un komut adresleri 60H ve 62H'dir (8259'un A0 ucu işlemcinin A1 hattına bağlıdır).
  - `NEWINT` kesme alt programı yalnızca `AX`'i bir artırıp `IRET` ile döner.
  - Ana program `NEWINT`'in offset ve segmentini vektör tablosunda tip 40H'nin girişine yazar, 8259'a ICW1 = 13H, ICW2 = 40H, ICW4 = 03H gönderir, `STI` ile kesmeleri açar ve boş bir sonsuz döngüye girer.
  - Simülasyonda düğmeye her basışta `AX` bir artar.
- Örnek 2: sıfıra bölme kesmesini değiştirme (ekrandan, 01:25:00)
  - Tip 0'ın (sıfıra bölme) vektör tablosundaki eski offset ve segmenti değişkenlerde saklanır, yerine yeni bir `NEWINT` alt programının adresi yazılır.
  - Böylece sıfıra bölme olduğunda işlemci kendi alt programımıza gider.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kesme vektör tablosunda program tutulmaz
  - Tabloda yalnızca kesme alt programının adresi (CS ve IP) vardır. Bu ayrım derste birkaç kez vurgulandı.
- Her kesme tipi 4 bayt kaplar
  - Tipten adres bulmak için 4 ile çarpılır. 8259 veri yoluna adres değil tip numarası koyar; adresi işlemci hesaplar. Hoca bunu "önemli bilgi" olarak belirtti.
- İki $\overline{INTA}$ darbesi
  - İlk darbede anlamlı bir veri okunmaz; vektör numarası ikinci darbeden sonra veri yoluna konur.
- ICW akışı kademelidir
  - Akışın ortasından girilemez: önce ICW1, sonra ICW2, sonra koşula göre ICW3 ve ICW4. Komut kelimelerinin ezberlenmesi gerekmez; bit tabloları kaynak belgede bulunur.
- Kesme alt programına girişte bayraklar
  - Bayraklar yığına `IF` ve `TF` sıfırlanmadan önce atıldığı için dönüşte POPF ile kesmeler kendiliğinden yeniden açılır. Aksi halde STI/CLI gibi komutlarla elle ayarlamak gerekirdi.

## Kısa Tekrar Notları

- Yazılımsal kesmeler: INT, INTO, INT 3. Donanımsal: INTR (maskelenebilir), NMI (maskelenemez, tip 2).
- Vektör tablosu 000H-3FFH, 1024 bayt, 256 tip, tip başına 4 bayt (offset + segment).
- Ayrılmış tipler: 0 sıfıra bölme, 1 single step, 2 NMI, 3 breakpoint, 4 overflow. Kullanıcıya açık bölge 080H-3FFH.
- Adres = 4 × tip. Tip 4 → 10H, tip 40H → 100H.
- Kesme girişi: PUSHF, IF=TF=0, PUSH CS, PUSH IP, yeni CS:IP tablodan. Dönüş: IRET (POP IP, POP CS, POPF).
- INTR yalnız IF=1 ise kabul edilir. STI/CLI ile IF değiştirilir; TF için özel komut yoktur.
- 8259A: IR0-IR7, kaskatla 64 kesme. İkinci $\overline{INTA}$'dan sonra vektör numarası veri yolunda.
- ICW1 (A0=0) → ICW2 (A0=1) → [ICW3, SNGL=0 ise] → [ICW4, IC4=1 ise].
- Örnekteki değerler: ICW1 = 13H (kenar tetikleme, tek 8259, ICW4 var), ICW2 = 40H (IR0 → tip 40H), ICW4 = 03H (AEOI = 1, 8086 modu).
- OCW1 maskeleme, OCW2 EOI/rotate, OCW3 poll ve yazmaç okuma.

## Detaylı Açıklamalar

- Kesme vektör tablosu ve adres hesabı
  - 8086'da bellek başındaki 1024 bayt kesme vektör tablosuna ayrılmıştır. Her girişte önce 2 baytlık offset (IP), sonra 2 baytlık segment (CS) bulunur. Bir kesme oluştuğunda işlemci tip numarasını 4 ile çarparak girişin adresini bulur, oradan yeni IP ve CS'yi yükler. Tip 4 için adres $4 \times 4 = 16 = 10\text{H}$'dir. Tablonun 014H'ye kadar olan kısmı tip 0-4'e, 014H-080H arası diğer ayrılmış tiplere (toplam $80\text{H}/4 = 32$ tip) ayrılmıştır. 080H'den 3FFH'ye kadar olan bölgeye ($256 - 32 = 224$ tip) kullanıcı kendi kesme alt programlarının adreslerini yazabilir.
- Kesmenin yürütülme akışı
  - Kesme kabul edildiğinde önce bayrak yazmacı yığına atılır, sonra `IF` ve `TF` sıfırlanır. Böylece alt program çalışırken yeni bir INTR kesmesi ya da single-step kesmesi araya girmez; girerse yığın karışır ve dönüşte yanlış değerler geri yüklenebilir. Ardından ana programın CS ve IP'si yığına atılır ve tablodaki adrese gidilir. `IRET`, IP, CS ve bayrakları sırayla geri alır. Bayraklar `IF=1` iken saklandığı için dönüşte kesmeler kendiliğinden açılır.
- 8259A ile kesme alma
  - IR girişlerinden biri etkinleşince 8259A işlemcinin INTR ucunu sürer. İşlemci birinci $\overline{INTA}$ darbesiyle isteği aldığını bildirir; 8259A bu sırada en yüksek öncelikli isteğin ISR bitini 1, IRR bitini 0 yapar. İkinci $\overline{INTA}$ darbesinden sonra 8259A vektör numarasını veri yoluna koyar. AEOI modunda ISR biti bu noktada otomatik sıfırlanır, böylece yeni kesmeler alınabilir; EOI modunda ise alt programın OCW2 ile kesme sonu komutu göndermesi gerekir.
- Örnek 1: 8259A ile düğme kesmesi
  - Proteus devresinde 8259'un seçim ucu bir kod çözücünün Y0 çıkışından gelir; 8259'un A0 ucu işlemcinin A1 hattına bağlıdır. Bu yüzden ICW1 60H adresine (A0=0), ICW2 ve ICW4 62H adresine (A0=1) yazılır. $SP/\overline{EN}$ ucuna 1 verilerek 8259 tek başına master olarak kullanılır; kaskat yapı yoktur. Düğme IR0 girişine bağlıdır.
  - Ana programdaki kod (ekrandan, 01:10:00):

    ```text
    XOR AX, AX
    MOV ES, AX                    ; ES = 0, vektör tablosunun segmenti
    MOV AL, 40H
    MOV AH, 4
    MUL AH                        ; AX = 40H * 4 = 100H
    MOV BX, AX
    LEA AX, NEWINT
    MOV WORD PTR ES:[BX], AX      ; offset
    MOV AX, CS
    MOV WORD PTR ES:[BX+2], AX    ; segment
    MOV AL, 13H
    OUT 60H, AL                   ; ICW1
    MOV AL, 40H
    OUT 62H, AL                   ; ICW2
    MOV AL, 03H
    OUT 62H, AL                   ; ICW4
    STI
    XOR AX, AX
    ENDLESS:
    JMP ENDLESS
    ```

  - `NEWINT` alt programı `PUSH BP`, `MOV BP, SP`, `INC AX`, `POP BP`, `IRET` komutlarından oluşur. Simülasyonda düğmeye her basışta `AX` bir artar (üç basışta 1'den 4'e çıktığı gösterildi).
  - Ders sonrası not: Hoca adresi anlatırken "40. tip, 160 adresine yazılır" dedi. Koddaki değer 40H'dir; $40\text{H} \times 4 = 100\text{H}$ (onluk 256) olur. "160" değeri 40'ın onluk alınmasıyla bulunur ($40 \times 4 = 160$) ve bu kod için doğru değildir. Hoca ICW1 adresini de bir yerde "66" diye söyledi; kodda adres 60H'dir.
- Örnek 2: sıfıra bölme kesmesini yeniden yönlendirme
  - Tip 0'ın girişi tablonun 0. ve 2. adreslerindedir. Program önce `ES:[0]` (offset) ve `ES:[2]` (segment) değerlerini `OLDOF` ve `OLDSG` değişkenlerine saklar, sonra `LEA AX, NEWINT` ile kendi alt programının offsetini `ES:[0]`'a, `CS`'yi `ES:[2]`'ye yazar (ekrandan, 01:25:00). Ana döngü iki diziden sırayla eleman alıp böler; `SI` dizi elemanları word olduğu için 2'şer artırılır. Bölen sıfır olduğunda işlemci yeni `NEWINT`'e gider.
  - Ekranda görünen `NEWINT`: `PUSH BP`, `MOV BP, SP`, `MOV AX, [BP+2]`, `ADD AX, 2`, `MOV [BP+2], AX`, `MOV AX, 0FFFFH`, `POP BP`, `IRET`. Yani yığındaki dönüş IP'si 2 artırılır ve bölüm yerine `AX`'e 0FFFFH yazılır. <!-- BELİRSİZ: ana döngünün tam kodu ve dizi değerleri karelerde görünmüyor. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
