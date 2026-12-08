# Ders 2 Çalışma Özeti: Yığın, Bayraklar, Komut Çevrimi, Veri Aktarım ve Temel Aritmetik Komutlar

## Genel Konular

- Segmentler ve onlarla birlikte kullanılan yazmaçlar
  - Bellek segmentlere bölünür; bir segment en fazla 64K olabilir. EXE tipi programda kod, veri ve yığın segmentleri ayrıdır; COM tipi programda hepsi bir aradadır.
  - Kod kesimi `CS:IP` ikilisiyle, yığın kesimi `SS:SP` (ve `BP`) ile, veri kesimi `DS` ile birlikte `SI`, `DI`, `BX` yazmaçlarıyla adreslenir. Veri segmenti yetmezse ekstra segment (`ES`) kullanılır.
  - Fiziksel adres: $\text{segment} \times 16 + \text{offset}$ ile bulunan 20 bitlik değerdir (ekrandan, 00:15:00).
  - Harfle başlayan onaltılık sayının başına 0 konur (`0A12BH`). Konmazsa assembler onu `A12BH` adlı bir değişken sanar.
- Yığın (stack) ve PUSH/POP
  - Yığın LIFO (son giren ilk çıkar) çalışır ve word (2 byte) olarak düzenlenmiştir.
  - `PUSH` ile değer atılır, `SP` her seferinde 2 azalır; `POP` ile en üstteki değer alınır.
  - Örnek: boyutu `28h` olan yığına en çok $40/2 = 20$ word sığar. Sırasıyla AX, bir word değişken, `0ABCDh`, BX ve CX atılınca SP `28h → 26h → 24h → 22h → 20h → 1Eh` olur (ekrandan, 00:20:00).
- Bayraklar (PSW)
  - PSW 16 bitlik bir word'dür, ama 8086'da 9 bayrak kullanılır: CF, PF, AF, ZF, SF, TF, IF, DF, OF (ekrandan, 00:30:00).
  - Bayrakların çoğu komutların sonucuna göre kendiliğinden değişir; programcı doğrudan değiştirmez.
- Belleğe erişim: gerçek kip ve korumalı kip
  - Adreslenebilecek bellek adres bacağı sayısına bağlıdır: 20 bacak → $2^{20}$ = 1 MB.
  - Gerçek kipte 16 bitlik segment yazmaçlarıyla 64K'lık bloklara erişilir; programlar birbirinin alanına erişip değiştirebilir, çoklu görev yoktur, BIOS ve donanıma doğrudan erişilebilir.
  - Korumalı kipte bellek koruması ve (preemptive) çoklu görev vardır; günümüz işletim sistemleri bu kipte çalışır. Derste 8086 ile gerçek kipte çalışılır, sanal adresleme yoktur.
- İşlemcinin bir komutu adım adım çalıştırması
  - Instruction fetch → IP'nin bir sonraki byte'ı göstermesi → instruction decode → gerekirse operand fetch → IP'nin bir sonraki komutu göstermesi → execute (ekrandan, 00:55:00).
- Mnemonic yazımı ve instruction set okuma
  - Biçim: `{Etiket:} Mnemonic {{işlenen1,}, işlenen2} ;açıklama` (ekrandan, 01:20:00). Komutlar 0, 1 ya da 2 işlenen alır; `;` sonrası açıklamadır.
  - Instruction set tablosunda her komut için operand türü, object code, clock cycle, etkilenen bayraklar ve yapılan işlem yazar.
  - Object code'da büyük harf ya da rakam çifti bir byte'tır (`8B`); küçük harflerin her biri bir bittir (`aadddbbb`). `aa` adresleme/DISP uzunluğunu, `ddd` hedef yazmacı, `bbb` adresleme kipini, `[DISP]` yer değiştirme byte'larını gösterir.
  - Kısaltmalar: RW (8 adet 16 bit yazmaç), RB (8 adet 8 bit yazmaç), SR (segment yazmacı), DADDR (bellekteki veri), DATA8/DATA16 (anlık sayı), EA (etkin adres hesabı süresi).
- Veri aktarım komutları: MOV, LEA, LDS, LES, XCHG
- Aritmetik komutlar: ADD, ADC, SUB, SBB, INC, DEC, NEG, CMP

## Hocanın Özellikle Vurguladığı Kısımlar

- Köşeli parantez içinde veri adreslemek için yalnız `SI`, `DI`, `BX` kullanılır
  - AX, CX gibi yazmaçlar köşeli parantez içinde kullanılamaz; hoca bu hatanın çok yapıldığını söyledi.
  - **Ders sonrası not:** 8086'da `BP` de köşeli parantez içinde taban yazmacı olarak kullanılabilir. Varsayılan segmenti `SS`'tir.
- Instruction set "kutsal bilgi kaynağıdır"
  - Bir komut biçiminin var olup olmadığı, kaç byte tuttuğu, kaç clock cycle sürdüğü ve hangi bayrakları etkilediği yalnız instruction set'ten öğrenilir. Komutun farklı biçimleri farklı sayfalardadır; bütün sayfalar dolaşılmalıdır.
- Bellekte yer ve süre sorusu
  - `MOV BX, sayı` → `MOV RW,DADDR` satırı: `8B aadddbbb [DISP][DISP]`, yani 2 byte artı en çok 2 DISP byte'ı; süre `8+EA` clock cycle (ekrandan, 01:30:00).
  - `MOV AL, etiket` → `A0 PPQQ`: 3 byte, 10 clock cycle.
- Yazmaç bellekten çok hızlıdır
  - Yazmaçtan yazmaca MOV 2 clock cycle'dır; belleğe giden MOV `8+EA` ya da `10+EA`'dır. Hız için değişkenler mümkünse yazmaçta tutulmalıdır.
  - Byte ve word yazmaç kullanmak arasında süre farkı yoktur; az değişken varsa word yazmaç, çok değişken gerekiyorsa byte yazmaçlar (AH, AL, ...) seçilebilir.
- Akümülatör (AX/AL) ilk operant olunca komut daha kısa ve hızlıdır
  - `XCHG AX,RW` 1 byte ve 3 cycle; `XCHG RW,RW` 2 byte ve 4 cycle (ekrandan, 02:25:00).
  - `ADD AL,DATA8` (`04 YY`) 2 byte; `ADD RB,DATA8` (`80 11000ddd YY`) 3 byte; ikisi de 4 cycle (ekrandan, 02:30:00).
- LEA ile MOV farkı
  - `LEA SI, dizi` dizinin adresini, `MOV SI, dizi` dizinin değerini SI'ya koyar.
- Toplamada taşma ADC ile kurtarılır
  - Sonucun taşacağı biliniyorsa sonuç bir büyük yazmaçta oluşturulmalıdır.

## Kısa Tekrar Notları

- `CS:IP` kod, `SS:SP/BP` yığın, `DS:SI/DI/BX` veri adreslemesi içindir.
- Fiziksel adres = segment × 16 + offset (20 bit, 1 MB).
- Yığın LIFO'dur, word düzenlidir; PUSH'ta SP 2 azalır.
- 9 bayrak: CF, PF, AF, ZF, SF, TF, IF, DF, OF.
- Gerçek kip: koruma yok, çoklu görev yok, BIOS'a doğrudan erişim. Korumalı kip: koruma ve çoklu görev.
- Komut çevrimi: fetch, decode, (operand fetch), execute.
- MOV hedefe kaynağı kopyalar; iki operandın ikisi birden bellek olamaz.
- `LEA` adresi, `LDS/LES` bellekteki iki word'ü (yazmaca ve DS/ES'ye) yükler.
- `XCHG` iki operandı yer değiştirir; iki taraf birden bellek olamaz.
- `ADD op1,op2`: op1 ← op1 + op2. `ADC`: op1 ← op1 + op2 + CF.
- `SUB op1,op2`: op1 ← op1 − op2. `SBB`: op1 ← op1 − op2 − CF.
- `INC`/`DEC` tek operantlı, 1 artırır/azaltır. `NEG` ikiye tümleyen alır.
- `CMP` çıkarma yapar ama sonucu yazmaz, yalnız bayrakları değiştirir; ardından dallanma komutu gelir.
- Sayı sonekleri: yok → onluk, `B` → ikilik, `H` → onaltılık. Assembly büyük/küçük harfe duyarlı değildir.

## Detaylı Açıklamalar

### Yığının çalışması

Yığın segmentinin boyutu program içinde belirlenir. Hocanın örneğinde boyut `28h` = $2 \times 16 + 8 = 40$ byte'tır. Her eleman 2 byte olduğu için en çok 20 değer atılabilir. SP başta `28h`'yi gösterir. Her PUSH'ta 2 azalır: AX atılınca `26h`, bir word değişken atılınca `24h`, `0ABCDh` atılınca `22h`, BX atılınca `20h`, CX atılınca `1Eh` olur (onaltılıkta $20h - 2 = 1Eh$). POP ile önce en son atılan CX alınır. Hoca bunu kutuya üst üste konmuş kitaplara benzetti: en alttaki kitaba ulaşmak için üsttekilerin hepsini çıkarmak gerekir.

### Bayrakların anlamı

- **CF (Carry):** elde ya da ödünç olduğunda set olur. Örneğin iki 200 toplanınca sonuç bir byte'a sığmaz.
- **PF (Parity):** slaytta "Even parity → Set, Odd parity → Clear" yazar.
  - **Ders sonrası not:** Hoca PF'yi sonucun tek ya da çift sayı olmasıyla açıkladı. Doğrusu: PF, sonucun düşük byte'ındaki 1 bitlerinin sayısı çift ise 1 olur. Bir sayının çift olup olmadığı en düşük bitinden anlaşılır.
- **AF (Auxiliary carry):** slaytta 8 bitlik işlemde 4. bitten 5. bite, 16 bitlik işlemde 8. bitten 9. bite elde/ödünç aktarımı diye geçer.
  - **Ders sonrası not:** 8086'da AF işlem boyutundan bağımsız olarak hep düşük nibble'dan (bit 3'ten bit 4'e) elde/ödünçte set olur. BCD düzeltmeleri için kullanılır.
- **ZF (Zero):** işlem sonucu 0 ise set (1), 0'dan farklı ise clear (0) olur. Slayttaki "1 ise Clear" ifadesi "0'dan farklı ise Clear" diye okunmalıdır.
- **SF (Sign):** sonuç negatifse set, pozitifse clear olur. Programcı SF'yi kendi boolean değişkeni gibi kullanamaz; SF yalnız işlem sonucunu gösterir.
- **TF (Trap):** set olunca her komuttan sonra kesme üretilir, program adım adım izlenir.
- **IF (Interrupt):** maskelenebilir kesmelerin kontrolü; 1 ise kesmeye izin verilir. Clear edilirse program kesilmeden çalışır.
- **DF (Direction):** string işlemlerinde yazma yönünü (düşük adresten yükseğe ya da tersi) belirler.
- **OF (Overflow):** aritmetik taşmada set olur.
  - **Ders sonrası not:** OF işaretli taşmayı gösterir. İşaretsiz taşma CF ile anlaşılır.

### Gerçek ve korumalı kip

Gerçek kipte fiziksel adres hesabıyla belleğin istenen yerine erişilir; farklı segment:offset çiftleri aynı fiziksel adrese düşebilir ve çakışmayı programcı kontrol etmelidir. Korumalı kipte işletim sistemi programların birbirinin kod, veri ve yığın alanına girmesini engeller. Örneğin aynı anda açık olan başka bir programın belleğine doğrudan erişilemez. Slayda göre korumalı kipte yazmaçlar 32 bitliktir ve donanım programların çalışma sırasını değiştirebilir (preemptive multitasking) (ekrandan, 00:45:00).

- **Ders sonrası not:** Korumalı kip ilk kez 80286'da 16 bitlik yazmaçlarla geldi; 32 bitlik korumalı kip 80386 ile gelmiştir.

### Komut çevrimi

1. Instruction fetch: komutu belirleyen byte bellekteki kod alanından alınır.
2. IP bir sonraki byte'ı gösterecek şekilde değiştirilir.
3. Instruction decode: komutun ne olduğu (toplama, çıkarma, dallanma, karşılaştırma) ve hangi parametrelerle çalışacağı belirlenir.
4. Operand fetch: parametrelerden biri bellekteyse (örneğin AX'e eklenecek değişken) bellekten getirilir. Bellek gerekmiyorsa bu adım olmaz ve komut daha hızlı çalışır.
5. IP bir sonraki komutu gösterecek şekilde komutun byte uzunluğu kadar ilerletilir.
6. Execute: komut çalışır; sonuç, decode sırasında belirlenen operanda yazılır.

### MOV komutunun biçimleri

Ekrandaki instruction set tablolarından (ekrandan, 01:30:00 ve 01:55:00):

```text
MOV RW,DADDR      8B aadddbbb [DISP][DISP]    8+EA   ; MOV BX, sayi
MOV DADDR,RB      88 aasssbbb [DISP][DISP]    9+EA   ; MOV tmp, DL
MOV DADDR,RW      89 aasssbbb [DISP][DISP]    9+EA   ; MOV sayi2, AX
MOV AL,LABEL      A0 PPQQ                     10
MOV AX,LABEL      A1 PPQQ                     10
MOV LABEL,AL      A2 PPQQ                     10
MOV LABEL,AX      A3 PPQQ                     10
MOV SR,DADDR      8E aa0rrbbb [DISP][DISP]    8+EA
MOV DADDR,SR      8C aa0rrbbb [DISP][DISP]    9+EA
MOV DADDR,DATA8   C6 aa000bbb [DISP][DISP] YY      10+EA
MOV DADDR,DATA16  C7 aa000bbb [DISP][DISP] YYYY    10+EA
MOV RB,DATA8      10110ddd YY                 4*
MOV RW,DATA16     10111ddd YYYY               4*
MOV RBD,RBS       8A 11dddsss                 2*      ; MOV AH, AL
MOV RWD,RWS       8B 11dddsss                 2*      ; MOV AX, DX
MOV SR,RW         8E 110rrsss                 2*
MOV RW,SR         8C 110rrddd                 2*
```

- `*` işaretli süreler, çalışma süresinin komut getirme süresine eşit ya da ondan küçük olduğunu söyler (instruction set'te açıklanır).
- `MOV AX, AX` gibi bir komut da geçerlidir.
- DATA8 ile anlatılan sayı değişkenin tanımına bağlıdır: byte ise işaretsiz 0–255, işaretli −128..127; word ise işaretsiz 0–65535, işaretli −32768..32767. 16 bitlik sayıya örnek olarak 1 de yazılabilir.
- Değişkenler veri segmentinde, etiketler kod segmentinde bulunur. Aynı adla hem değişken hem etiket tanımlanırsa derleyici hata verir.
- **Ders sonrası not:** Hoca `MOV AL, L1` için "etiketin satır numarasını (adresini) AL'ye koyar" dedi. Tablodaki açıklamaya göre bu satır, LABEL ile doğrudan adreslenen bellekteki byte'ı AL'ye yükler (`[AL] ← [EA]`).

### LEA, LDS, LES

```text
LDS RW,DADDR   C5 aasssbbb [DISP][DISP]   16+EA   [RW] <- [EA], [DS] <- [EA+2]
LEA RW,DADDR   8D aasssbbb [DISP][DISP]   2+EA    [RW] <- OEA
LES RW,DADDR   C4 aasssbbb [DISP][DISP]   16+EA   [RW] <- [EA], [ES] <- [EA+2]
```

(ekrandan, 02:00:00)

- `LEA SI, dizi`: dizinin değeri 7, adresi `0ABCDh` ise SI = `ABCDh` olur. `MOV SI, dizi` olsaydı SI = 7 olurdu.
- `LDS AX, myvar`: köşeli parantez, adresin değil adresteki içeriğin alındığını gösterir. Bellekte düşük adresteki byte daha az anlamlıdır. Hocanın örneğinde AX'e `3412h`, DS'ye `myvar+2`'deki word olan `7856h` yüklenir. LES aynı işi ES ile yapar. Bu komutların görünmeyen bir operandı (DS ya da ES) vardır.

### XCHG

İki operandın değerini yer değiştirir (swap). C'de geçici değişkenle yapılan `tmp = a; a = b; b = tmp;` işinin karşılığıdır. Tabloda iki operandı da DADDR olan biçim yoktur; bir taraf mutlaka yazmaç olmalıdır (ekrandan, 02:25:00).

```text
XCHG RB,DADDR   86 aaregbbb [DISP][DISP]   17+EA
XCHG RW,DADDR   87 aaregbbb [DISP][DISP]   17+EA
XCHG AX,RW      10010reg                   3*
XCHG RB,RB      86 11regreg                4*
XCHG RW,RW      87 11regreg                4*
```

### ADD ve ADC örneği

`ADD op1, op2` iki operandı toplar, sonucu op1'e yazar. `MOV AX,2`, `MOV sayi,3`, `ADD AX,sayi` sonucu AX = 5 olur. ADD bütün durum bayraklarını (O, S, Z, A, P, C) etkiler.

Ekrandaki örnek (ekrandan, 02:40:00):

```text
MOV BL, 0FAh   ; 250
MOV AL, 64h    ; 100
ADD BL, AL     ; BL = 5Eh, CF = 1
MOV BH, 0
ADC BH, 0      ; BH = BH + 0 + CF = 1
               ; BX = 015Eh = 350
```

$FAh + 64h$: $A + 4 = E$; $F + 6 = 21 = 16 + 5$, yani 5 yaz elde 1. Sonuç byte'a `5Eh` olarak sığar, elde CF'ye gider. ADC ile elde BH'ye eklenince BX = `015Eh` = 350 olur.

- **Ders sonrası not:** Hoca bu toplamada OF'nin de set olacağını söyledi. İşaretli yorumda $-6 + 100 = 94$ olduğundan işaretli taşma yoktur, OF = 0 olur. Taşma yalnız işaretsiz taşmadır (CF = 1). Hocanın "95 kadarı taşmış" sözü de byte'ta kalan değeri vermez: byte'ta $350 - 256 = 94$ (`5Eh`) kalır.

### SUB, SBB, INC, DEC, NEG, CMP

- `SUB op1, op2`: op1 ← op1 − op2. `MOV AX,7`, `MOV sayi,9`, `SUB AX,sayi` → AX = −2.
- `SBB op1, op2`: op1 ← op1 − op2 − CF. AL'de çıkarma yapılıp ödünç oluşursa `SBB AH, 0` ödüncü yüksek byte'a yansıtır. CF 0 ise hiçbir şey çıkmaz, bu yüzden her durumda kullanılabilir.
- `INC AX`: `MOV AX,17h` sonrası AX = `18h` (ekrandan, 02:45:00). `DEC AX` ile `16h` olur.
- `NEG DH`: ikiye tümleyen alır. DH = `01101110b` = `6Eh` iken önce birlere tümleyen `10010001b`, sonra 1 eklenince `10010010b` = `92h` olur. Bir kez daha NEG yapılırsa yeniden `6Eh` olur.
- `CMP AX, BX`: AX − BX işlemini yapar ama ne AX ne BX değişir; sonuç yalnız bayraklarda oluşur (ekrandan, 02:55:00). Ardından J ile başlayan koşullu ya da koşulsuz dallanma komutu gelir. AX = 3, BX = 5 ise sonuç negatif olur, SF set olur. ZF set olursa (1) iki değer eşittir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
