# Ders 12 Genişletilmiş Notu: Kesme Vektör Tablosu, 8259A Programlanabilir Kesme Denetleyicisi ve Kesme Programlama Örnekleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kesme Kavramının Tekrarı ve Kesme Kaynakları
- 2. Kesme Vektör Tablosu
- 3. Kesme İşleminin Akışı ve Kesme Bayrakları
- 4. INTR Kesmesinin Kabulü ve Tip Bilgisinin Okunması
- 5. 8259A Programlanabilir Kesme Denetleyicisi
- 6. Başlatma ve İşletim Komut Kelimeleri (ICW, OCW)
- 7. Örnek 1: 8259A ile Düğmeyle Tetiklenen Kesme
- 8. Örnek 2: Sıfıra Bölme Kesmesinin Yeniden Yönlendirilmesi
- 9. Örnek Sorular

## 1. Kesme Kavramının Tekrarı ve Kesme Kaynakları

Ders, bir önceki derste giriş yapılan kesmelerin (interrupt) tekrarıyla başlar. Kesmeler, bir şeyi belirli zaman aralıklarıyla denetlemek yerine bir tepkiyi bir sinyale bağlamak istediğimiz durumlarda kullanılır. Hocanın benzetmesi şöyledir: ders çalışırken her 5 dakikada bir kalkıp kovanın dolup dolmadığına bakmak yerine, kova dolduğunda bir hoparlörün bize haber vermesini sağlarız. Bu haber ders çalışmamızı "keser"; biz gidip kovayla ilgilenir, sonra çalışmaya kaldığımız yerden devam ederiz. İşlemci açısından kesme de budur: işlemci kendi işleyişine ara verir, kesmenin nedenine çözüm üretir ve sonra ana programa döner.

Kesme kaynakları slaytta şöyle özetlenmiştir (ekrandan, 00:10:00):

- Yazılımsal olarak: `INT`, `INTO`, `INT 3`. Bunlar assembly'de standart adlardır.
- Donanımsal olarak: `INTR` ve `NMI`. NMI (non-maskable interrupt) maskelenemeyen ve yüksek öncelikli kesmedir.
  - Donanım kesmesiyle ilgili onay (acknowledge) sinyali: $\overline{INTA}$. Donanımsal kesme geldikten sonraki bütün süreç bu onay sinyalinin üretilmesi üzerinden işler.
- Kesmeyle ilgili bayraklar: `IF` (interrupt flag) ve `TF` (trap flag).
- Kesmeyle ilgili dönüş komutu: `IRET`. Kesme alt programına gidildikten sonra ana programa bu komutla dönülür.

## 2. Kesme Vektör Tablosu

### 2.1 Tablonun görevi

İşlemci ve 8259 gibi kesme entegreleri, kesme alt programlarına (subroutine) **kesme vektör tablosu** üzerinden gider. Hoca burada önemli bir ayrımı vurgular:

> **Hocanın vurgusu:** Kesme vektör tablosunda program tutulmaz. Tablo, kesme oluştuğunda gidilecek alt programın adresini tutar; kesmede ne olacağını değil, ne olacağını söyleyecek yerin adresini saklar.

Ana programdaki kod akışı CS (code segment) ve IP (instruction pointer) ikilisiyle belirlenir. Vektör tablosu da her kesme alt programı için bu CS ve IP değerlerini saklar.

### 2.2 Boyut ve tip sayısı

Tablo toplam 1024 baytlık bir alandır. Her kesmeye 4 bayt ayrılır: 2 bayt IP'yi (offset), 2 bayt CS'yi (segment) oluşturmak için. Buradan tip sayısı bulunur:

$$\frac{1024}{4} = 256 \text{ kesme tipi}$$

Adres olarak tablo 000H'den 3FFH'ye kadar uzanır ($3\text{FFH} + 1 = 400\text{H} = 1024$).

### 2.3 Tablonun yerleşimi

Slayttaki tablo alttan üste şöyledir (ekrandan, 00:15:00):

| Başlangıç adresi | İçerik |
|---|---|
| 000H | Divide By 0 (Tip 0) |
| 004H | Single Step (Tip 1) |
| 008H | NMI (Tip 2) |
| 00CH | 1 byte Breakpoint (Tip 3) |
| 010H | Overflow (Tip 4) |
| 014H - 080H | Reserved Interrupt Pointers |
| 080H - 3FFH | Available Interrupt Pointers |

Her bir 4 baytlık giriş, alttan üste Offset (low), Offset (high), Segment (low), Segment (high) baytlarından oluşur.

Tip 0, sıfıra bölme gibi tanımsız bir işlem olduğunda gidilecek hazır tanımlı kesmedir. Single step ve breakpoint kesmeleri debug için kullanılır. Tip 2 NMI'dir; donanımsal, yüksek öncelikli ve maskelenemeyen bir kesmedir. Hoca tiplerin numaralarının da önemli olduğunu, örneğin NMI'nin "tip 2 kesmesi" olarak bilinmesi gerektiğini söyler. Tip 4 ise taşma (overflow) durumundaki kesmedir.

014H ile 080H arasında başka ayrılmış (reserved) kesme noktaları vardır. 080H ile 3FFH arası ise kendi alt programlarımızın adreslerini koyabileceğimiz bölgedir.

Hoca ayrılmış bölgenin büyüklüğünü de hesaplar: 0 ile 80H arası $80\text{H} = 128$ bayttır, 4'e bölünce 32 tip eder. Yani ilk 32 tip ayrılmıştır, geriye $256 - 32 = 224$ tip kullanıcıya kalır.

### 2.4 Tipten adres hesaplama

Her tip 4 bayt kapladığı için bir tipin tablodaki adresi tip numarasının 4 katıdır:

$$\text{adres} = 4 \times \text{tip}$$

Örnek: tip 4'ün adresi $4 \times 4 = 16 = 10\text{H}$'dir; öncesinde 4 tane 4 baytlık blok (16 bayt) vardır. Tablodaki Overflow (Tip 4) satırının 010H'den başlaması bunu doğrular.

> **Hocanın vurgusu:** Her tip 4 bayt yer kaplar; efektif adresi hesaplarken bu kullanılır. Bu önemli bir bilgidir.

## 3. Kesme İşleminin Akışı ve Kesme Bayrakları

### 3.1 Kesmenin adım adım yürütülmesi

Kesme olup olmadığı öncelik sırasıyla denetlenir. Normal kesmeler arasında en yüksek öncelikli olan NMI'dir; ama sistem debug moduna girmişse single step ondan da önceliklidir. Ardından donanımsal INTR, en son yazılımsal INT gelir.

Kesme varsa şu adımlar izlenir:

- Bayrak yazmacı yığına atılır (PUSHF). Bayrak yazmacı (işaret, taşma vb. bitleriyle) çok önemli olduğu için en son güncel durumu sonra geri yükleyebilmek gerekir.
- `IF` ve `TF` sıfırlanır. Böylece alt programa geçildiğinde yeni bir kesme gelse bile sistem onu hissetmez. Aksi halde alt programın içinde yeni bir kesme alınır, yığın karışır ve dönüşte yığından yanlış değerler okunabilir.
- Ana programın CS değeri, sonra IP'si (offset) yığına atılır; böylece dönülecek yer belli olur.
- Yeni IP ve CS kesme vektör tablosundan okunur, çünkü gidilecek alt programın adresi orada tanımlıdır.
- Kesme alt programı yürütülür.

Dönüş tarafı slaytta şöyledir (ekrandan, 00:25:00):

- Kesme alt programının sonunda `IRET` ile dönülür.
- POP IP
- POP CS (bazı kesmelerin dönüşü bir sonraki adrese, bazılarının dönüşü ise kesme oluşturan adrese olur)
- POPF (kesme öncesi `IF←1` olarak ayarlanmışsa, kesme alt programı süresince `IF←0` yapılmıştı; kesme dönüşünde POPF ile otomatik olarak kesmeler açık olur)

Hoca POPF'in neden yapıldığını şöyle açıklar: bayraklar yığına `IF` ve `TF` henüz 1 iken atılmıştı, yani kesme alınabilir durumdaydı. Geri alınırken de aynı şekilde alınabilir durumda gelir. Eğer bayraklar sıfırlamadan sonra yığına atılsaydı, dönüşte kesmeleri `STI` gibi komutlarla elle açmak gerekirdi. Böylece ana programa kesmeler açık olarak dönülür.

### 3.2 Kesme bayrakları

Slayttaki bilgiler (ekrandan, 00:20:00):

- INTR ucu sadece `IF=1` ise kesme oluşturabilir.
- `TF=1` ise her komut işlendikten sonra single-step kesmesi oluşur (debug amaçlı).
- `STI`: set interrupt flag, `CLI`: clear interrupt flag. `TF` için özel komut yoktur.
- FLAGS yazmacının bit düzeni: 11 O, 10 D, 9 I, 8 T, 7 S, 6 Z, 4 A, 2 P, 0 C (diğer bitler boş).

NMI'nin bir bayrağı yoktur, çünkü maskelenemez. `IF` sıfır yapılarak yalnız INTR türündeki donanım kesmeleri engellenebilir. `TF` de kesme alt programının içinde debug'a girilmemesi için sıfırlanır; 1 yapılırsa her komuttan sonra kesme oluşturan adım adım (step by step) bir yapı elde edilir.

### 3.3 NMI ve INTR

Donanımsal kesmelerin en yüksek öncelikli olanı NMI'dir. Kesme vektör tablosunda tip 2'dir ve 08H adresinden başlar; işlemci tarafından içeride çözümlenir. Diğer donanımsal kesme INTR ucudur: `IF=1` iken etkindir, `IF=0` iken kesme kabul edilmez.

## 4. INTR Kesmesinin Kabulü ve Tip Bilgisinin Okunması

### 4.1 İki INTA darbesi

Bazı işlemciler tek bir kesme sinyaliyle çalışır, ama 8086'nın (ve 8259 ile kullanımının) kendine özgü bir kabul mekanizması vardır:

- 8259 kesme oluşunca işlemcinin INTR ucunu 1 yapar.
- 8086 kısa bir $\overline{INTA}$ darbesi gönderir. Bu, karşı tarafa "işlemi başlat" demek değildir; "aldım, haberim var" gibi yorumlanabilir. İlk $\overline{INTA}$'da veri yolunda anlamlı bir şey okunamaz.
- 8086 ikinci bir $\overline{INTA}$ darbesi gönderir (sinyal 0'a düşer, 1 olur, tekrar 0'a düşer). Bu ikinci darbeden sonra 8259 veri yoluna kesme tipini koyar. İşlemci bu iki darbeyi kendiliğinden gönderir.

> **Hocanın vurgusu:** Veri yoluna konan şey vektör tablosundaki adres değil, kesme tipidir (vektör numarası). Adresi işlemci kendi içinde hesaplar. Örneğin tip 4 gelirse 10H adresini işlemci 4 ile çarparak bulur.

### 4.2 Basit donanım kesmesi örneği

Slayttaki bir devre örneği anlatılır <!-- BELİRSİZ: bu slayt karelerde görünmüyor; devre altyazıdan aktarıldı. -->. Sağda bir GND, üstte bir VCC girişi ve DIP anahtarlar vardır; anahtarlarla bir ikilik sayı ayarlanır. Bu sayı bir 74LS244 tamponuna bağlıdır. Hatırlatma olarak 74LS244 tamponlama yapar ve girişteki değeri çıkışa aktarması için G uçlarının 0 olması gerekir. G uçları $\overline{INTA}$ sinyaline bağlıdır; bu yüzden işlemci $\overline{INTA}$ ürettiğinde anahtarlarla ayarlanan değer veri yoluna yazılır. Bu değer kesme vektör tablosundaki tipi belirler. Böyle bir devre yalnız tek bir tip için çalışan bir donanım kesmesidir; başka bir kesme istenirse anahtarlar ona göre ayarlanır. Hoca önce değeri 80H diye okur, sonra bunu 01H olarak düzeltir <!-- BELİRSİZ: anahtarlarla ayarlanan değerin 80H mi 01H mi olduğu altyazıdan kesinleşmiyor. -->. Okunan değer bir tip numarasıdır; adresi işlemci hesaplar.

### 4.3 Genişletme

Aynı fikir birden fazla kesme kaynağına genişletilebilir. Birkaç kesme ucunun (IR0, IR1, ...) bir kapıyla birleştirildiği bir devre anlatılır: hiçbir ucta kesme yoksa INTR tetiklenmez, $\overline{INTA}$ üretilmez ve veri yoluna tip bilgisi yazılmaz. Bir uçtan (örneğin IR0) kesme geldiğinde INTR tetiklenir, işlemci $\overline{INTA}$ üretir ve tampon üzerinden o uca karşılık gelen ikilik sayı veri yoluna yazılır. Böylece hangi kesmenin geldiği anlaşılır; bu sayı tip 0, 1, 2, ... ya da kullanıcı bölgesindeki herhangi bir tip olabilir. Yine tip öğrenilir, adres değil.

### 4.4 Daisy chain

Başka bir genişletme yöntemi, daha önce çevre birimi olarak kullanılan 8255 entegresiyle yapılır. 8255'in mod 1'inde PC0 ve PC3 uçları A ve B portlarının kesme çıkışlarıdır; bunlar 1 olursa ilgili porttan giriş var demektir. Birden fazla 8255'in bu uçları VEYA'lanarak işlemcinin INTR ucuna bağlanır; bu yönteme **daisy chain** denir. Böylece kesme geldiği anlaşılır, ama sorun şudur: kesmenin tipi (adresinin nasıl çözüleceği) öğrenilemez. Yalnız "kesme oldu mu olmadı mı" bilgisi vardır. Kaynağı bulmak için her entegrenin C portu yazılımla tek tek denetlenir; kesmenin geldiği yer bulunduktan sonra işlem yapılır.

## 5. 8259A Programlanabilir Kesme Denetleyicisi

### 5.1 Genel özellikler

8259A programlanabilir bir kesme kontrol devresidir. Vektör tablosunda kesmelerin nereye yerleştirileceğini ayarlamayı ve çok sayıda kesmeyi yönetmeyi sağlar. Tek bir 8259A'nın 8 kesme girişi vardır; her girişe bir slave 8259A bağlanarak $8 \times 8 = 64$ kesme denetlenebilir. Ayrıca kesme isteklerine öncelik atanabilir (örneğin IR0 mı IR1 mi önce).

### 5.2 Uçlar

Slayttaki uç listesi (ekrandan, 00:35:00):

- D0-D7: veri pinleri. Kesme tipi bu uçlardan iletilir.
- IR0-IR7: kesme istek pinleri.
- $\overline{WR}$, $\overline{RD}$, $\overline{CS}$: yazma, okuma ve entegre seçimi. $\overline{CS}$ entegreyi adres uzayına yerleştirmek için kullanılır.
- INT: işlemcinin INTR ucuna bağlanır.
- $\overline{INTA}$: işlemcinin $\overline{INTA}$ ucundan gelir.
- A0: adres ucu. Farklı komut kelimeleri arasında geçiş için kullanılır.
- CAS2-CAS0: kaskat seçim uçları.
- $SP/\overline{EN}$: slave program/enable buffer. Entegre yalnız master olarak kullanılacaksa bu uca 1 verilir.

Hoca ders kapsamında slave yapısının istenmeyeceğini, genelde master yapısında çalışılacağını söyler.

### 5.3 İç yapı

İç yapıda bir öncelik çözücü, IRR (interrupt request register) ve ISR (in-service register) vardır. IRR, gelen istekleri bir tür tampon gibi tutar; ISR ise o anda hizmet verilen kesmeyi gösterir. Ayrıca bazı kesmelerin maskelenmesini sağlayan bir maske yazmacı vardır; bu kısım işletim komutlarıyla (OCW) ayarlanır. $\overline{INTA}$ onayı kontrol biriminde işlenir.

### 5.4 Kesme işlemleri sıralaması

Slayttaki sıralama (ekrandan, 00:40:00):

- IR7-0 uçlarından biri veya birden fazlası 1'e çıkar.
- 8259 istekleri değerlendirip CPU'ya INTR gönderir.
- CPU, $\overline{INTA}$ ile karşılık verir.
- $\overline{INTA}$ 8259A tarafına erişince en yüksek öncelikli kesmeye ilişkin ISR biti 1, IRR biti 0 yapılır.
- CPU ikinci $\overline{INTA}$ darbesini gönderir, 8259A karşılık olarak kesme vektör numarasını veri yoluna koyar.
- AEOI modunda ISR biti 0 yapılır (EOI modunda ise ISR bitini 0 yapmak için uygun bir komut beklenir).

Hoca birinci $\overline{INTA}$'dan sonraki ISR/IRR değişiminin amacını şöyle açıklar: mevcut kesme işlenirken yeni gelen istekler karışmasın ve mevcut kesme bloğu işlendikten sonra anlamlandırılabilsin. AEOI (automatic end of interrupt) kullanılıyorsa vektör numarası veri yoluna konduktan sonra ISR biti otomatik sıfırlanır; kesme işleme alınmış sayılır ve yeni kesme alınabilir. Otomatik yapılmıyorsa ISR biti belirli bir süre sonra bir komutla sıfırlanabilir.

## 6. Başlatma ve İşletim Komut Kelimeleri (ICW, OCW)

### 6.1 Genel yapı ve akış

8259A'da iki tür komut kelimesi vardır: dört adet ICW (initialization command word, başlangıç ayarları) ve üç adet OCW (operation command word, işletim komutları). Tek bir 8 bitlik kelime bütün ayarlar için yetmediğinden birden çok kelime tanımlanmıştır. Hoca OCW'lerin genelde master-slave yapılarında kullanıldığını ve derste bunlara çok girilmeyeceğini söyler.

Entegrenin çalışması için $\overline{CS}$ 0 olmalıdır; 1 iken entegre hiçbir şey yapmaz. Buradaki A0, işlemcinin değil entegrenin A0 ucudur. ICW'ler şu akışla yazılır:

```text
1. A0 = 0 iken yazılan kelime ICW1'dir.
2. Ardından A0 = 1 iken yazılan kelime ICW2'dir.
3. ICW1'deki SNGL biti 0 ise (kaskat), aynı adrese yazılan sıradaki kelime ICW3'tür.
   SNGL = 1 ise (tek entegre) ICW3 atlanır.
4. ICW1'deki IC4 biti 1 ise, sıradaki kelime ICW4'tür.
   IC4 = 0 ise başka ICW yazılmaz.
```

> **Hocanın vurgusu:** Bu akış kademelidir ve çok önemlidir; akışa ortasından hiçbir şekilde girilemez. Örneğin A0 = 1 yapılsa bile ilk iş ICW2 programlanamaz, önce ICW1 yazılmalıdır.

### 6.2 ICW1 ve ICW2

Slayttaki tablolar (ekrandan, 00:45:00):

ICW1 (AD0 = 0):

| D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
|---|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | LTIM | 0 | SNGL | IC4 |

- D7-D5: x86 için 0.
- D4: 1.
- D3 (LTIM): 1 seviye tetikleme (level trigger), 0 kenar tetikleme (edge trigger). Hoca genelde kenar tetikleme seçildiğini söyler.
- D1 (SNGL): 1 = single (tek entegre), 0 = cascade.
- D0 (IC4): 1 = ICW4 gerekli, 0 = ICW4 gerekmez.

Hoca bu kelimede önemli olanın sağdaki iki bit olduğunu belirtir: biri ICW3'ün, diğeri ICW4'ün kullanılıp kullanılmayacağını söyler.

ICW2 (AD0 = 1):

| D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
|---|---|---|---|---|---|---|---|
| T7 | T6 | T5 | T4 | T3 | T2 | T1 | T0 |

Slayttaki açıklama: "T7=T0 is the assign to IR0, Vector address for ISR". Yani ICW2, IR0'a atanan vektör (tip) numarasını belirler; diğer girişlerin tipleri buna göre belirlenir.

> **Ek bilgi (derste anlatılmadı):** 8086 modunda ICW2'nin yalnız üst 5 biti (T7-T3) kullanılır; alt 3 bit (T2-T0) 8259A tarafından kesmeyi getiren IR girişinin numarasıyla doldurulur. Bu yüzden ICW2 = 40H yazıldığında IR0 tip 40H'ye, IR1 tip 41H'ye, ..., IR7 tip 47H'ye karşılık gelir. Hocanın "IR7 ile IR0 aynı şeyi söyler" ifadesi büyük olasılıkla bu ortak taban değeri kastetmektedir.

### 6.3 ICW3

ICW3 master-slave yapısını tanımlar ve yalnız ICW1'deki SNGL biti 0 (kaskat) ise yazılır; A0 = 1 olmalıdır (ICW1 dışındaki bütün kelimelerde olduğu gibi). Master için yazılan ICW3'te 8 bitten hangisi 1 ise o IR girişinde bir slave olduğu belirtilir; örneğin bir bit 1 verilirse o girişe başka bir entegre bağlı demektir. Hepsi 0 ise hiç slave yoktur. Slave için yazılan ICW3'te ise slave'in kimliği verilir; örneğin 111 verilirse slave kimliği 7 olur. Hoca master-slave yapısıyla çok uğraşılmayacağını, ama ICW3'ün mantığının bilinmesi gerektiğini söyler.

### 6.4 ICW4

ICW4 genelde açılır, yani ICW1'deki IC4 (D0) biti 1 yapılır. Amaç otomatik kesme sonunu (AEOI) etkinleştirmektir; IC4 = 0 olsaydı ICW4 yazılmaz ve otomatik kesme sonu biti de 0 kalırdı. ICW4'te µPM biti 8086 kullanıldığı için 1 olur, AEOI biti 1 yapılır, diğer bitler 0 bırakılır. AEOI = 1 olunca kesmenin bittiği otomatik olarak sinyal edilir.

### 6.5 OCW1, OCW2, OCW3

Slayttaki tablolar (ekrandan, 00:50:00):

- OCW1 (AD0 = 1): D7-D0 = M7-M0. Mi: interrupt mask, 1 = mask set, 0 = mask reset. IR0-IR7 girişleri tek tek maskelenebilir; örneğin yalnız IR0'dan gelenlerin alınması isteniyorsa diğerleri 1 yapılarak maskelenir.
- OCW2 (AD0 = 0): D7 = R (Rotate), D6 = SL (Specific), D5 = EOI, D4 = 0, D3 = 0, D2-D0 = L2-L0 (IR level to be acted upon, 0-7). Otomatik kesme sonu kullanılmıyorsa kesme sonu bu kelimeyle bildirilir; döndürmeli mi yoksa belirli bir seviyeye mi uygulanacağı burada seçilir.
- OCW3 (AD0 = 0): D7 = 0, D6 = ESMM, D5 = SMM (Special Mask Mode), D4 = 0, D3 = 1, D2 = P (Poll Command), D1 = RR, D0 = RIS (Register Read Mode).

Hoca OCW3'ü pek kullanmadıklarını, büyük olasılıkla bir okuma moduna soktuğunu söyler; slaytta da RR ve RIS bitlerinin yazmaç okuma modu olduğu görülür.

## 7. Örnek 1: 8259A ile Düğmeyle Tetiklenen Kesme

### 7.1 Problem

Örneğin sorusu: tip 40H'ye bir kesme alt programı yazılacak ve bu kesme bir düğmeye basıldığında çalışacak. Hoca soruyu önce söylemediğini, sonra "40. tipe bir interrupt yazalım ve düğmeye bastığımızda çalışsın" diye açıkladığını belirtir.

### 7.2 Devre ve adresleme

Proteus devresinde bir 8259 ve IR0'a bağlı, pull-down dirençli bir düğme vardır. 8259'un seçim ucu bir kod çözücünün Y0 çıkışından gelir; kod çözücünün girişlerine A2, A3, A4, etkinleştirme tarafına A5 ve A6 bağlıdır. A5 ve A6 1-1 gelince çözücü etkinleşir. 8259'un A0 ucu işlemcinin A1 hattına bağlıdır. Böylece komut kelimeleri 60H (A0 = 0) ve 62H (A0 = 1) adreslerine gönderilir. <!-- BELİRSİZ: devre şeması karelerde görünmüyor; bağlantılar altyazıdan, adresler koddan alındı. -->

$SP/\overline{EN}$ ucuna 1 verilir; bu, entegrenin master olarak kullanılacağını söyler. Hoca Proteus'ta bu ucun üstünde tümleyen işareti göründüğünü, ama normalde SP üzerinde böyle bir işaret olmadığını belirtir. 8259'un INT ucu işlemcinin INTR ucuna, işlemcinin $\overline{INTA}$ ucu 8259'un $\overline{INTA}$ ucuna bağlıdır. Kaskat yapı kullanılmaz.

### 7.3 Kod

Ekrandaki kodun ilgili kısmı (ekrandan, 01:10:00 ve 01:05:00):

```text
NEWINT  PROC FAR
        PUSH BP
        MOV BP, SP
        INC AX
        POP BP
        IRET
NEWINT  ENDP

START   PROC FAR
        MOV AX, DATA
        MOV DS, AX

        XOR AX, AX
        MOV ES, AX
        MOV AL, 40H
        MOV AH, 4
        MUL AH
        MOV BX, AX
        LEA AX, NEWINT
        MOV WORD PTR ES:[BX], AX
        MOV AX, CS
        MOV WORD PTR ES:[BX+2], AX

MOV AL, 13H
OUT 60H, AL
MOV AL, 40H
OUT 62H, AL
MOV AL, 03H
OUT 62H, AL
STI
XOR AX, AX
ENDLESS:
JMP ENDLESS
RET
START ENDP
```

Programda ayrıca bir `DELAY` yordamı vardır (CX = 000FH ile LOOP); hoca bunun önceki derslerden bilindiğini söyler.

### 7.4 8259'un ayarlanması

Hoca, komut kelimelerinin ezberlenmesine gerek olmadığını, bit tablolarının arayüz PDF'inde yazılı olduğunu hatırlatır.

- ICW1 = 13H, adres 60H (A0 = 0). Ekranda $0001\ 0011$ olarak yazılmıştır (ekrandan, 01:05:00). Bitler: D4 = 1, D3 (LTIM) = 0 yani kenar tetikleme, D1 (SNGL) = 1 yani tek entegre ve ICW3 kullanılmayacak, D0 (IC4) = 1 yani ICW4 kullanılacak.
- ICW2 = 40H, adres 62H (A0 = 1). IR0'a tip 40H atanır.
- SNGL = 1 olduğu için ICW3 atlanır; sıradaki kelime ICW4'tür.
- ICW4 = 03H, adres 62H. $0000\ 0011$: D1 = AEOI = 1 (otomatik kesme sonu), D0 = µPM = 1 (8086 modu). AEOI = 1 olduğu için kesme sonunu ayrıca bildirmek gerekmez.

Ardından `STI` gelir. Hoca öğrencilere `STI`'nin ne yaptığını sorar; bir öğrenci "set interrupt" diye cevaplar. Kesmeler açılmış olur, yani artık bir kesme gelirse işlenir. `XOR AX, AX` ile AX sıfırlanır ve boş bir sonsuz döngüye girilir. Döngü hiçbir şey yapmasa da IR0'dan gelen bir tetikleme ile kesme oluşur ve alt programda ne tanımlandıysa o çalışır.

### 7.5 Kesme alt programı

`NEWINT` kesmeye girildiğinde BP'yi yığına atar, SP'yi BP'ye kopyalar, `AX`'i bir artırır, BP'yi geri alır ve `IRET` ile ana programa döner. Yani bu kesmenin tek işi o anki `AX` değerini bir artırmaktır. Hoca BP ve SP işlemlerinin AX'in korunmasıyla ilgili olduğunu, bu satırlar silinirse AX'in tutulmayacağını söyler.

> **Ders sonrası not:** Bu alt programda `PUSH BP / MOV BP, SP / POP BP` satırları AX'in değerini etkilemez; AX yazmaçta kalır ve `INC AX` ile artar. Kesme girişinde işlemci yalnız bayrakları, CS'yi ve IP'yi yığına attığı için AX zaten korunur. Hocanın "bu satırlar silinirse AX tutulmaz" açıklaması büyük olasılıkla doğru değildir; bu satırlar yığındaki değerlere BP üzerinden erişmek için kullanılan kalıptır (Örnek 2'de olduğu gibi).

### 7.6 Alt programın vektör tablosuna bağlanması

Alt program yazılmıştır ama henüz programa "kesme gelince NEWINT'e git" denmemiştir; IR0'daki kesme NEWINT'e bağlanmamıştır. Bağlama işi `START`'ın başında yapılır:

- `XOR AX, AX` ve `MOV ES, AX`: ES = 0. Vektör tablosu bellekte 0000 segmentindedir.
- `MOV AL, 40H`, `MOV AH, 4`, `MUL AH`: AL ile AH çarpılır, sonuç AX'e yazılır. Tip numarası 4 ile çarpılarak tablodaki giriş adresi bulunur.
- `MOV BX, AX`: bu adres BX'te saklanır, çünkü ileride kullanılacaktır.
- `LEA AX, NEWINT`: NEWINT'in efektif adresi (offset) geçici olarak AX'e alınır.
- `MOV WORD PTR ES:[BX], AX`: offset, girişin alt iki baytına yazılır.
- `MOV AX, CS` ve `MOV WORD PTR ES:[BX+2], AX`: kodun segmenti, girişin iki fazlasına (segment bölgesine) yazılır.

Hoca bunu ekranda bir şemayla gösterir (ekrandan, 01:15:00): 0'dan 3FF'e uzanan tablo, içinde işaretlenen giriş ve bu girişin dört gözü; alttaki iki göz offset, üstteki iki göz segment. Giriş adresi A ise A ve A+1 offseti, A+2 ve A+3 segmenti tutar.

Sonuçta ICW2'de IR0'a tip 40H atandığı için düğmeye basıldığında 8259 veri yoluna 40H koyar; işlemci vektör tablosundan bu tipin adresini bulur, oraya gider ve NEWINT çalışır.

> **Ders sonrası not:** Hoca tipi "40. tip" diye ve giriş adresini "160" diye söyledi. Kodda tip 40H'dir (onluk 64). $40\text{H} \times 4 = 100\text{H}$ (onluk 256) olur; `MUL AH` sonrası AX = 0100H'dir. "160", 40'ın onluk sayı alınmasıyla bulunan $40 \times 4 = 160$ değeridir ve bu kod için doğru değildir. Hoca ICW1'in gönderildiği adresi de bir yerde "66" diye söyledi; kodda adres 60H'dir.

### 7.7 Simülasyon

Program Proteus'ta çalıştırılır. İşlemcinin yazmaçları debug penceresinden izlenebilir. Başta AX = 0'dır ve program çalışırken düğmeye basılmadıkça 0 kalır. Düğmeye bir kez basılınca AX = 1 olur; ardından üç kez daha basılınca AX = 4 olur. Hoca AX'in kaybolmamasını yine BP işlemlerine bağlar (yukarıdaki ders sonrası nota bakın).

### 7.8 Öğrenci sorusu: MUL yerine kaydırma

**Soru:** Hep 4 katına çıkarıldığı bilindiğine göre `MUL` yerine kaydırma (shift) kullanılabilir mi? Örneğin CX'e 2 atayıp CX kadar sola kaydırmak, sağdan 0 geleceği için 4 katına çıkarmış olur.

**Cevap:** Hoca önce "olur" der, sonra tahtada 40H'nin ikilik açılımını iki kez sola kaydırarak düşünür ve sonucun "hex olarak 160" etmeyeceğini, sola kaydırmanın ikilikte iki katına çıkarmak olduğunu ama onaltılıkta aynı şey olmadığını söyler. Sonunda denemek gerektiğini belirtir.

> **Ders sonrası not:** Sola bir bit kaydırmak sayının hangi tabanda yazıldığından bağımsız olarak 2 ile çarpmaktır; iki bit kaydırmak 4 ile çarpmaktır. AX = 0040H iki kez sola kaydırılırsa 0100H olur; bu, `MUL AH` sonucuyla aynıdır. Öğrencinin önerisi doğrudur. Tek dikkat edilecek nokta kaydırmanın 8 bitlik AL üzerinde değil 16 bitlik AX üzerinde yapılmasıdır: 40H AL'de iki kez kaydırılırsa taşan bit kaybolur ve AL = 00H olur. Hocanın karşılaştırdığı "160" değeri zaten hatalı olduğu için (7.6'daki nota bakın) sonuçlar uyuşmuyor gibi görünmüştür.

## 8. Örnek 2: Sıfıra Bölme Kesmesinin Yeniden Yönlendirilmesi

### 8.1 Fikir

Vektör tablosundaki bir girişin içeriği değiştirilerek bir kesme başka bir alt programa yönlendirilebilir. Örnek olarak tip 0 (sıfıra bölme) ele alınır; bu kesme tablonun 0'dan 3'e kadar (3 dahil) olan 4 baytını kaplar. Bu örnekte devre yoktur; yalnız mantığı gösteren bir koddur.

### 8.2 Kod

Ekrandaki kod (ekrandan, 01:25:00):

```text
NEWINT  PROC FAR
        PUSH BP
        MOV BP, SP
        MOV AX, [BP+2]
        ADD AX, 2
        MOV [BP+2], AX
        MOV AX, 0FFFFH
        POP BP

        IRET
NEWINT  ENDP

BASLA   PROC FAR
        PUSH DS
        XOR AX,AX
        PUSH AX

        MOV AX, DATASG
        MOV DS, AX

        XOR AX, AX
        MOV ES, AX
        MOV AX, WORD PTR ES:[0]
        MOV OLDOF, AX
        MOV AX, WORD PTR ES:[2]
        MOV OLDSG, AX
        LEA AX, NEWINT
        MOV WORD PTR ES:[0], AX
        MOV AX, CS
        MOV WORD PTR ES:[2], AX

        XOR SI, SI
```

### 8.3 Açıklama

Veri kesiminde birbirine bölünecek iki dizi (7 elemanlı, word) ve eski offset ile segmenti saklamak için `OLDOF` ve `OLDSG` değişkenleri tanımlanmıştır <!-- BELİRSİZ: veri kesimi ve dizi değerleri karelerde görünmüyor. -->.

- `XOR AX, AX` ve `MOV ES, AX`: ES = 0, vektör tablosuna erişim.
- `ES:[0]`: tip 0'ın offseti. Bu değer AX'e alınıp `OLDOF`'a yazılır.
- `ES:[2]`: tip 0'ın segmenti. `OLDSG`'ye yazılır. Böylece mevcut sıfıra bölme alt programının adresi saklanmış olur.
- `LEA AX, NEWINT` ile yeni alt programın offseti `ES:[0]`'a, `MOV AX, CS` ile segmenti `ES:[2]`'ye yazılır. Artık sıfıra bölme oluştuğunda işlemci kendi alt programımıza gider.

Ana döngüde SI ile birinci dizinin elemanı AX'e, ikinci dizinin elemanı BX'e alınır ve bölme yapılır. Bölmenin sonucuna göre kesme oluşur ya da oluşmaz. Diziler word olarak tanımlandığı için SI her adımda 2 artırılır; döngü CX ile 7 kez döner. <!-- BELİRSİZ: ana döngünün komutları karelerde görünmüyor; altyazıdan aktarıldı. -->

`NEWINT` alt programında BP yığına atılır ve SP BP'ye kopyalanır; böylece yığındaki değerlere BP üzerinden erişilir. `[BP+2]`, BP'nin hemen üstündeki değerdir, yani kesmenin yığına attığı dönüş IP'sidir. Bu değer 2 artırılıp yerine yazılır, ardından AX'e 0FFFFH yüklenir ve `IRET` ile dönülür. Hoca alt programda bir işlem yapıldığını ve sıfıra bölme uyarısının verildiğini söyler.

> **Ek bilgi (derste anlatılmadı):** Dönüş IP'sinin 2 artırılması büyük olasılıkla bölme komutunu (ör. `DIV BX`, 2 baytlık bir komut) atlamak içindir: bazı x86 işlemcilerde sıfıra bölme kesmesinde yığına atılan IP, bölme komutunun kendisini gösterir ve düzeltilmezse aynı komut tekrar çalışıp kesme sonsuz kez oluşur. AX'e yazılan 0FFFFH ise bölüm yerine kullanılan bir işaret değeridir.

Hoca bu örneğin özünü şöyle özetler: LEA (load effective address) komutunu ve vektör tablosundaki segment ve offset yerleşimine dikkat ederek MOV komutlarını kullanmak. Böylece sıfıra bölme oluştuğunda, sıfıra bölmenin standart kesmesinin yerinde bizim oluşturduğumuz başka bir kesme çalışır.

## 9. Örnek Sorular

### Soru 1 (derste sözlü, 00:14:50)

Tip 4 kesmesinin vektör tablosundaki adresi nedir?

> **Çözüm:** Her tip 4 bayt kapladığından adres $= 4 \times 4 = 16 = 10\text{H}$'dir. Slayttaki tabloda Overflow (Tip 4) 010H'den başlar.

### Soru 2 (derste sözlü, 00:15:15)

Vektör tablosu 256 tip kesmeyi nasıl adresleyebilir?

> **Çözüm:** Tablo 000H-3FFH arasında 1024 bayttır; her tip 4 bayt (2 bayt IP, 2 bayt CS) kapladığından $1024 / 4 = 256$ tip vardır.

### Soru 3 (derste sözlü, 01:07:48)

Programdaki `STI` komutu ne yapar?

> **Çözüm:** Set interrupt flag: `IF` bayrağını 1 yapar, böylece INTR ucundan gelen kesmeler kabul edilir.

### Soru 4 (ekrandan, 01:10:00; derste sözlü, 01:11:34)

Tip 40H'ye bir kesme alt programı yazın; bu kesme 8259A'nın IR0 girişine bağlı bir düğmeye basıldığında çalışsın ve her çalışmada AX'i bir artırsın. 8259A'nın komut adresleri 60H ve 62H'dir.

> **Çözüm:** Derste verilen çözüm 7. bölümdeki koddur. Özetle: ES = 0 yapılır; giriş adresi $40\text{H} \times 4 = 100\text{H}$ hesaplanır; `NEWINT`'in offseti `ES:[100H]`'e, CS'si `ES:[102H]`'ye yazılır. 8259A'ya ICW1 = 13H (60H'ye), ICW2 = 40H (62H'ye), ICW4 = 03H (62H'ye) gönderilir, `STI` ile kesmeler açılır ve sonsuz döngüye girilir. `NEWINT`, `INC AX` ve `IRET` içerir.

### Soru 5 (derste sözlü, 01:18:01)

Tip numarasını 4 ile çarpmak için `MUL` yerine sola kaydırma kullanılabilir mi?

> **Çözüm:** Evet. İki bit sola kaydırma 4 ile çarpmaya eşittir: `MOV AX, 40H`, `MOV CL, 2`, `SHL AX, CL` sonrası AX = 0100H olur, `MUL AH` ile aynı sonuç. Kaydırma 16 bitlik AX üzerinde yapılmalıdır; 8 bitlik AL'de yapılırsa sonuç taşar. Derste bu soru kesin olarak sonuçlandırılmadı (bkz. 7.8).

## Dersin Toparlaması

Bu derste 8086'da kesmelerin nasıl işlendiği baştan sona ele alındı. Kesme vektör tablosu, 256 kesme tipinin her biri için 4 baytlık bir adres (offset ve segment) tutan, 000H-3FFH arasındaki 1024 baytlık bir alandır; tip numarasından adres 4 ile çarpılarak bulunur. Kesme kabul edildiğinde bayraklar, CS ve IP yığına atılır, IF ve TF sıfırlanır ve tablodaki adrese gidilir; IRET ile hepsi geri alınır. INTR kesmelerinde işlemci iki INTA darbesi gönderir ve kesme denetleyicisi ikinci darbeden sonra veri yoluna kesme tipini koyar.

8259A programlanabilir kesme denetleyicisi sekiz kesme girişini yönetir, önceliklendirir ve maskeler; ICW1-ICW4 kelimeleriyle belirli bir sırayla başlatılır, OCW kelimeleriyle işletim sırasında ayarlanır. Proteus örneğinde IR0'a bağlı bir düğme tip 40H kesmesini tetikledi ve kesme alt programı AX'i artırdı. Son örnekte vektör tablosundaki tip 0 girişi değiştirilerek sıfıra bölme kesmesi kullanıcının alt programına yönlendirildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
