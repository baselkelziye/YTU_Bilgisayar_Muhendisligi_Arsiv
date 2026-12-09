# Ders 6 Genişletilmiş Notu: Adresleme Kipleri ve Sözde Komutlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri: Komutlardan Adreslemeye ve Sözde Komutlara
- 2. Immediate ve Yazmaç Adresleme
- 3. Doğrudan Adresleme ve Word Yerleşim Kuralı
- 4. Yazmaç Dolaylı Adresleme
- 5. Baz Göreli Adresleme
- 6. Doğrudan İndisli Adresleme ve Dizinin Tipi
- 7. Örnek 1: İki Dizinin Elemanlarını Takas Etmek
- 8. Örnek 2: Word ve Byte Dizilerini Üçüncü Diziye Aktarmak
- 9. İşaret Genişletme Üzerine Soru-Cevap
- 10. Assembly Programının Derlenmesi ve Çalıştırılması
- 11. Sözde Komutlar
- 12. SEGMENT/ENDS ve Seçenekleri
- 13. ASSUME, EXE ve COM Programları
- 14. Veri Tanımlama: DB, DW, DD, DQ, DT
- 15. DUP ile Dizi ve Matris Tanımlama
- 16. PTR ile Tip Dönüşümü
- 17. LABEL
- 18. PROC/ENDP, OFFSET, SEG ve END
- 19. LENGTH, TYPE ve SIZE
- 20. İlk Tam EXE Programı: Üçgenin Tipi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri: Komutlardan Adreslemeye ve Sözde Komutlara

Önceki üç derste 8086 komut kümesindeki (instruction set) komutlar kategorilere ayrılarak incelendi: veri aktarım, aritmetik, dallanma, çevrim, bayrak, mantıksal, öteleme ve döndürme komutları ile katar işlemleri ve önekleri. Hoca, kullanılacak komutların birkaçı dışında hepsinin artık bilindiğini söyledi. Bu derste iki yeni konu var. Birincisi belleğe erişirken kullanılan adresleme kipleri (adresleme modları). İkincisi sözde komutlar (pseudo komutlar): komut kümesinde olmayan, makine karşılığı bulunmayan, kodun nasıl derleneceğini derleyiciye söyleyen ifadeler.

8086'nın sekiz adresleme kipi vardır. Katar (string) adresleme önceki derste MOVSB, SCASB, CMPSB gibi komutlarla görüldüğü için tekrar edilmedi. Port adresleme de mikroişlemci dersinde ayrıntılı işleneceği için geçildi. Bu derste kalan altı kip anlatıldı.

## 2. Immediate ve Yazmaç Adresleme

Hoca "adresleme" sözcüğünü burada geniş anlamda kullandı: bir yazmaca ya da belleğe veri koymak, veri aktarmak. Önceki derslerde MOV komutunun birçok biçimi görülmüştü. Bunlardan `MOV reg,data` ve `MOV mem,data` biçimleri immediate adreslemedir: bir yazmacın ya da değişkenin içine doğrudan sayısal bir değer atanır.

Yazmaç (register) adreslemede MOV'un iki tarafı da yazmaçtır (ekrandan, 00:10:00):

```text
MOV reg, reg
MOV DS, AX      ; iki 16 bitlik yazmaç
MOV DL, CH      ; iki 8 bitlik yazmaç
```

Bu kipte atanan değer her zaman bir yazmaçtan gelir.

## 3. Doğrudan Adresleme ve Word Yerleşim Kuralı

Hoca byte düzenli bir bellek çizdi. Her hücre 8 bitti (bit numaraları 0-7), adresler onaltılık yazılmıştı ve bu çizimde yukarı doğru artıyordu. Bellek word düzenli olsaydı bit numaraları 0-15 olurdu. `sayi` adlı değişken 0002h adresini gösteriyordu.

`MOV AX,sayi` yazıldığında AX 16 bit olduğu için yalnız 0002h'deki byte yetmez; bir üst adres olan 0003h'teki byte da alınır. Altyazıya göre sonuç AX = 2F00h'dir. <!-- BELİRSİZ: doğrudan adresleme slaytı karede görülmedi; bellek değerleri ve AX = 2F00h altyazıdan alındı. --> Bir öğrenci sayıyı neden ters sırada yazmadığımızı sordu. Hoca bunun başka bir sayı olacağını söyledi ve kuralı iki kez tekrarladı:

> **Hocanın vurgusu:** Yüksek adresteki byte sayının yüksek anlamlı kısmına, düşük adresteki byte düşük anlamlı kısmına yazılır. Derste örnekler hep aşağıdan yukarı artan adreslerle çözülüyor, ama sınavda adresler yukarıdan aşağı artacak biçimde verilebiliyor. Alışkanlıkla hemen üstteki byte'ı yüksek anlamlı kabul etmeyin; adresin hangi yönde arttığına bakın.

Hedef AL gibi bir byte yazmacıysa (`MOV AL,sayi`) yalnız `sayi`'nin gösterdiği byte alınır. Operandın bir değişken olduğu bu duruma doğrudan adresleme denir.

## 4. Yazmaç Dolaylı Adresleme

Bu kipte bir yazmaç işaretçi (pointer) gibi kullanılır. Hoca'nın örneğinde bellek şöyledir (ekrandan, 00:15:00):

| Adres | Değer |
|---|---|
| 0004h | |
| 0003h | 4Ah |
| 0002h | 13h ← sayi |
| 0001h | |

```text
LEA SI, sayi     ; SI = 0002h
MOV AX, [SI]     ; AX = 4A13h
```

LEA (load effective address) SI'ya `sayi`'nin adresini yükler: SI = 0002h. `MOV AX,[SI]` "SI'nın gösterdiği adresteki değeri al, AX'e koy" demektir. AX word olduğu için 0002h ve 0003h'teki iki byte alınır. Yüksek adresteki 4Ah yüksek kısma, düşük adresteki 13h düşük kısma yazılır: AX = 4A13h.

**Soru:** Hedef AL olsaydı ne olurdu? **Cevap:** AL'ye yalnız 13h alınırdı.

Aynı işi OFFSET sözde komutuyla da yapabiliriz: `MOV DI,OFFSET sayi` DI'ya `sayi`'nin adresini koyar. Slaytta adres yanlışlıkla 0003h yazılmıştı. Hoca bunu düzeltti, doğrusu 0002h'dir. Ardından `MOV AX,[DI]` yine bir word okur ve sonuç aynıdır.

## 5. Baz Göreli Adresleme

Hoca bu kipi bir karakter dizisiyle anlattı. `msg DB 'ASSEMBLY'` byte tanımlı bir dizidir; her harfin ASCII karşılığı 0010h adresinden başlayarak yerleşir (ekrandan, 00:20:00):

| Adres | Değer |
|---|---|
| 0017h | 59h |
| 0016h | 4Ch |
| 0015h | 42h |
| 0014h | 4Dh |
| 0013h | 45h |
| 0012h | 53h |
| 0011h | 53h |
| 0010h | 41h ← msg |

```text
LEA BX, msg         ; BX = 0010h
MOV AL, [BX+4]      ; AL = 4Dh
MOV AX, [BX+5]      ; AX = 4C42h
```

`[BX+4]` "BX'ten itibaren 4 byte ilerideki adres" demektir: 0014h, değer 4Dh. `[BX+5]` 0015h'yi gösterir. Hedef AX olduğu için 0015h ve 0016h birlikte okunur. Yüksek adresteki 4Ch önce yazılır: AX = 4C42h.

> **Hocanın vurgusu:** Köşeli parantez içine yazılabilecek yazmaçlar SI, DI ve BX'tir; başka yazmaç yazılamaz.

**Soru:** BX kullanılabildiğine göre BH yazılabilir mi? **Cevap:** Yazılamaz. Adres mutlaka bir word'lük değer olmalıdır.

> **Ders sonrası not:** Hoca köşeli parantez içinde yalnız BX, SI ve DI kullanılabileceğini söyledi. 8086'da büyük olasılıkla BP de kullanılabilir (`[BP]`, `[BP+SI]` gibi); BP ile yapılan erişim varsayılan olarak SS kesimine göredir.

## 6. Doğrudan İndisli Adresleme ve Dizinin Tipi

Doğrudan indisli (direct index) adresleme, yüksek seviyeli dillerdeki dizi erişimine çok benzer. Bir dizi döngü içinde gezilirken bir çevrim değişkeni (i gibi) artırılır. Ama önemli bir fark var:

> **Hocanın vurgusu:** Dizilerin tipi çok önemlidir. C ya da Python'da dizi short, int ya da double tanımlı olsun, i'yi 1 artırmak bir sonraki elemana geçmek demektir. Assembly'de ise artış miktarı programcıya bırakılmıştır: dizi byte tanımlıysa 1, word tanımlıysa 2, double word tanımlıysa 4 artırılır.

### 6.1 Byte dizisi

Aynı bellek alanı bu kez `dizi DB 41h, 53h, 53h, 45h, 4Dh, 42h, 4Ch, 59h` olarak tanımlanır (ekrandan, 00:25:00):

```text
XOR SI, SI          ; SI = 0
MOV AL, dizi[SI]    ; AL = 41h
INC SI              ; SI = 1
MOV AL, dizi[SI]    ; AL = 53h
```

`XOR SI,SI` bir sayıyı kendisiyle XOR'ladığı için SI'yı sıfırlar. `dizi[SI]` dizinin SI'ıncı byte'ıdır. Önce sıfırıncı byte (41h), INC sonrasında birinci byte (53h) alınır.

### 6.2 Word dizisi

Aynı byte'lar word olarak tanımlanırsa: `dizi2 DW 5341h, 4553h, 424Dh, 594Ch`. Her word'de yüksek adresteki byte yüksek kısımdadır; örneğin 0010h-0011h çifti 5341h'dir.

```text
XOR SI, SI
MOV AX, dizi2[SI]   ; AX = 5341h
INC SI
MOV AX, dizi2[SI]   ; AX = 5353h  (!)
```

İkinci okumada SI = 1 olduğu için 0011h ve 0012h birlikte okunur: AX = 5353h. Hoca, dizinin dört elemanından hiçbirinin 5353h olmadığını gösterdi. Bu değer sıfırıncı word'ün yüksek byte'ı ile birinci word'ün düşük byte'ından oluşmuştur. Word dizide indis 2 artırılmalıdır (`ADD SI,2`).

**Soru:** Döngüde indis artarken dizinin sonunu aşmamak için durduran bir komut var mı? **Cevap:** Döngü LOOP ile kuruluyorsa CX'e eleman sayısı (örneğin `MOV CX,4`) konur ve döngü en fazla o kadar döner. Dizinin eleman sayısını ve tipini programda öğrenmenin yolları da var; bunlar dersin sonunda (LENGTH, TYPE, SIZE) görüldü.

**Soru:** dizi2 word tanımlıyken değeri 8 bitlik bir yazmaca alsaydık ne olurdu? **Cevap:** `MOV AL,dizi2[SI]` doğrudan yazılamaz, çünkü AL byte, dizi2 word tanımlıdır. Tip dönüşümü gerekir: `MOV AL,BYTE PTR dizi2[SI]`. SI = 0 iken sıfırıncı byte olan 41h, SI = 1 iken 53h alınır.

**Soru:** `INC SI` yerine `dizi2[SI+1]` yazabilir miyiz? **Cevap:** Yazılabilir; bu yazmaca göre göreli adreslemedir. Ama döngüyü 300 kez döndürmek gerektiğinde her seferinde sabiti elle değiştirmek mümkün değildir. Döngüsüz küçük bir örnekte bu yol kullanılabilir.

**Soru:** SI = 10 olsa bu adrese yine erişilir mi? Dizinin dışına çıkınca "out of bound" hatası alınır mı? **Cevap:** Hata alınmaz; belleğin istenen her yerine erişilebilir. `MOV SI,10` sonrasında `MOV AX,dizi2[SI]` dizinin bittiği yerin ötesinde, içeriği bilinmeyen iki byte'ı okur. Hoca bunları XXh (düşük adres) ve YYh (yüksek adres) diye gösterdi: AX = YYXXh (ekrandan, 00:35:00).

Hoca bu kiplerle yapılamayacak bir adresleme kalmadığını söyleyerek kipleri bitirdi.

## 7. Örnek 1: İki Dizinin Elemanlarını Takas Etmek

Soru (ekrandan, 00:40:00): "2 dizinin yerini farklı adreslemeyle değiştirelim. d1, d2: byte tanımlı, n: dizilerin boyutu."

Eleman eleman yer değiştirmek için bir döngü gerekir ve dizi boyutu n olduğu için hemen CX'e n konur. Dizilerden birine yüksek seviyeli dillerdeki gibi SI indisiyle (`d1[SI]`), diğerine LEA ile alınan adres üzerinden (`[DI]`) erişilir. Hoca iki yolun farkını vurguladı: `XOR SI,SI` sonrasında SI'nın değeri 0'dır, yani bir indistir. `LEA DI,d2` sonrasında ise DI dört haneli onaltılık bir adres taşır (örneğin 1FA2h).

```text
        MOV  CX, n
        XOR  SI, SI          ; d1 -> SI = 0
        LEA  DI, d2          ; DI -> d2'nin adresi
DON:    MOV  AL, d1[SI]
        XCHG AL, [DI]
        MOV  d1[SI], AL
        INC  DI
        INC  SI
        LOOP DON
```

Adımlar: d1'in elemanı AL'ye alınır. `XCHG AL,[DI]` AL ile DI'nın gösterdiği byte'ı değiştirir; artık AL'de d2'nin elemanı vardır. Bu değer d1'deki yerine yazılır. Diziler byte tanımlı olduğu için iki indis de 1 artırılır.

**Soru:** Neden doğrudan `XCHG [DI],d1[SI]` yazmıyoruz? **Cevap:** Komut kümesinde XCHG için DADDR,DADDR (iki tarafı bellek) biçimi yoktur. Bu yüzden önce taraflardan biri yazmaca alınır. Hoca AL'yi seçmenin bilinçli olduğunu, akümülatör (AL/AX) üzerinden çalışan komutların daha hızlı olduğunu söyledi.

> **Ders sonrası not:** 8086'da XCHG'nin akümülatöre özel, tek byte'lık kısa kodlaması büyük olasılıkla yalnız `XCHG AX,reg16` biçimi içindir. `XCHG AL,[DI]` için böyle özel bir kodlama yoktur. AL'nin seçilmesi yine de doğru ve okunaklı bir tercihtir.

### 7.1 Yapılmaması gereken kullanımlar

Hoca iki yanlış kullanımı ayrıca gösterdi:

- `XOR SI,SI` sonrasında `MOV AL,[SI]`: Bu d1'in elemanını değil, belleğin 0 adresindeki byte'ı okur.
- `LEA DI,dizi` sonrasında `MOV AL,dizi[DI]`: DI zaten dizinin adresidir; dizi adı yeniden eklenince adres iki kez eklenmiş olur.

> **Hocanın vurgusu:** Bu tür yanlışlar sınavda her biri için puan kaybettirir. Adresleme kiplerini birbirine karıştırmayın.

## 8. Örnek 2: Word ve Byte Dizilerini Üçüncü Diziye Aktarmak

Soru (ekrandan, 00:45:00): "A şirketinde çalışanların doğum yılı d1 dizisinde, B şirketinde çalışanların yaşları d2 dizisinde tutulmaktadır. Önce A şirketinde çalışan a1 kişinin, sonra B şirketinde çalışan b2 kişinin bu bilgileri boyutu a1 + b1 olan d3 dizisine aktarmak için gerekli ASM kodunu yazalım." (Slaytta B şirketindeki kişi sayısı bir yerde b2, bir yerde b1 yazılmıştır; kodda b1 kullanıldı.)

### 8.1 Dizilerin tiplerini sorudan çıkarmak

Hoca soruyu çözmeden önce yorumladı. Doğum yılları 1962, 2001 gibi 255'ten büyük değerlerdir, bu yüzden d1 word tanımlanmalıdır. Yaş ise negatif olamaz ve gerçekte 0-255 aralığının dışına çıkmaz; bu yüzden d2 byte tanımlanır. Bunların ikisini birlikte tutacak d3 de word olmalıdır.

**Soru:** Yaşları da word tanımlasak yanlış mı olur? **Cevap:** Doğrudan hata değildir, ama gerekenden büyük alan kullanılmış olur. Bugün bir bilgisayarda 32 GB bellek olabilir, ama 8086'da en fazla 1 MB bellek vardır. Büyük dizileri gereksiz yere word tanımlamak ciddi bir dezavantajdır.

**Soru:** `LEA AX,d1` yazabilir miyim? **Cevap:** Yazılabilir; adres herhangi bir word yazmacına alınabilir. Örneğin d1'in adresinin iki katı isteniyorsa `LEA AX,d1` ve `SHL AX,1` yapılabilir. Yapılamayan şey AX'i köşeli parantez içinde işaretçi olarak kullanmaktır: `[AX]` yazılamaz (ekrandan, 00:55:00).

### 8.2 Kod

Bu çözümde d1'e ve d2'ye LEA ile alınan adresler üzerinden, d3'e ise yüksek seviyeli dillerdeki gibi BX indisiyle erişilir (ekrandan, 01:20:00):

```text
        LEA  DI, d1
        LEA  SI, d2
        XOR  BX, BX
        MOV  CX, a1
L1:     MOV  AX, [DI]
        MOV  d3[BX], AX
        ADD  DI, 2
        ADD  BX, 2
        LOOP L1
        MOV  CX, b1
L2:     MOV  AL, [SI]
        CBW
        MOV  d3[BX], AX
        ADD  BX, 2
        INC  SI
        LOOP L2
```

Birinci döngü d1'in a1 elemanını d3'ün başına taşır. Burada akla ilk gelen `MOV d3[BX],[DI]` komutudur. Hoca bunu özellikle uyardı: komut kümesinde bu biçim yoktur (bazı başka işlemcilerde vardır). Bu yüzden değer önce AX'e alınır, sonra d3'e yazılır. d1 ve d3 word tanımlı olduğu için iki indis de 2 artırılır. Örneğin DI 1234h ise 1236h olur, BX 0 ise 2 olur.

**Soru:** L1 etiketi `MOV CX,a1` satırının altında olmalı değil mi? Yoksa LOOP her turda CX'i yeniden a1 yapar. **Cevap:** Doğru; etiket sonraki satıra alındı.

İkinci döngüde d2 byte tanımlıdır, bu yüzden `MOV AL,[SI]` ile bir byte okunur. `MOV d3[BX],AL` yazılamaz, çünkü d3 word, AL byte'tır. Hoca öğrencilere çözüm sordu.

**Soru:** AH'yi sıfırlayıp (`XOR AH,AH`) AX üzerinden yazabilir miyiz? **Cevap:** Hoca bunun çözüme yakın olduğunu söyledi ve AL = FAh örneğini verdi. FAh'nin en anlamlı biti 1'dir, yani işaretli bakıldığında negatif bir sayıdır. AH'yi sıfırlamak bu işareti kaybettirir. Başka bir öğrenci doğru komutun CBW (convert byte to word) olduğunu söyledi. CBW AL'yi işaretine göre AX'e genişletir. Bu komut önceki derste görülmüştü.

Aktarımdan sonra BX 2 artırılır (d3 word), SI ise 1 artırılır (d2 byte). Böylece biri word, biri byte tanımlı iki dizi bir word dizisine art arda kopyalanmış olur.

**Soru:** Yaş zaten negatif olamıyor, o zaman AH'yi sıfırlamak da doğru değil mi? **Cevap:** Hoca bunun da bir çözüm olduğunu kabul etti. Ancak büyütme yapılıyorsa bu iş için özel tasarlanmış komutun kullanılmasını önerdi. Kodu okuyan biri CBW'yi görünce AL'nin genişletildiğini hemen anlar. `XOR AH,AH` gördüğünde ise AH'nin yukarıda başka işler için kullanıldığı bir programda neden sıfırlandığını sorabilir. Hoca ayrıca 128 yaşından büyük biri olsaydı bu değerin işaretli bakışla negatif görüneceğini hatırlattı.

**Soru:** XOR ile sıfırlamak CBW'den daha hızlı olabilir mi? **Cevap:** Hoca hız kritik değilse ve amaç büyütmekse, büyütme için tasarlanmış komutun kullanılması gerektiğini söyledi. Bu iş XOR ile daha iyi çözülebilseydi tasarımcılar CBW'yi zaten öyle gerçekleştirirdi. CBW'nin bir büyüğü de vardır.

> **Ders sonrası not:** Bu örnekte CBW ile `XOR AH,AH` büyük olasılıkla aynı şeyi yapmaz. CBW işaret genişletmesi yapar: AL'nin en anlamlı biti 1 ise AH = FFh olur. Yaşlar işaretsiz değerlerdir; 128-255 aralığındaki bir yaş CBW ile FF80h-FFFFh gibi yanlış bir word'e dönüşür. İşaretsiz değerler için doğru yol sıfırla genişletmedir (`XOR AH,AH` ya da `MOV AH,0`). Yaşlar 0-127 aralığında kaldıkça iki yöntem aynı sonucu verir.

> **Ek bilgi (derste anlatılmadı):** Hocanın "CBW'nin bir büyüğü" dediği komut büyük olasılıkla CWD'dir (convert word to doubleword). CWD AX'i işaretine göre DX:AX çiftine genişletir.

## 9. İşaret Genişletme Üzerine Soru-Cevap

**Soru:** CBW negatif sayıda AH'nin bütün bitlerini 1 yapıyordu. Neden yalnız en anlamlı biti 1, diğerlerini 0 yapmıyoruz? **Cevap:** Hoca bunu bir nibble üzerinde gösterdi (ekrandan, 01:25:00).

- 4 bitlik 1011 sayısının en anlamlı biti 1'dir, yani işaretli olarak negatiftir. İkiye tümleyeni alınır: bitler terslenir (0100), 1 eklenir (0101 = 5). Sayı -5'tir.
- Bu sayıyı bir byte'a taşırken en anlamlı bit bütün yeni bitlere kopyalanır: 1111 1011. En anlamlı biti 1 olduğu için negatiftir. İkiye tümleyeni: 0000 0100 + 1 = 0000 0101 = 5. Sayı yine -5'tir.
- Öğrencinin önerisiyle yalnız en üst bit 1 yapılırsa 1000 1011 elde edilir. İkiye tümleyeni: 0111 0100 + 1 = 0111 0101 = 75h. Sayı -75h olur (onluk -117). Değer bozulmuştur.

**Soru:** Önceki kodda en fazla yaşı 128 mi kabul ediyoruz? CBW 1 ile başlayan bir yaşı negatif anlamaz mı? **Cevap:** Bir bit dizisinin negatif ya da pozitif olması programcının ona nasıl baktığına bağlıdır. 1011 işaretli olarak -5, işaretsiz olarak 8 + 2 + 1 = 11'dir. Sayıyı işaretli değerlendirecekseniz greater/less içeren karşılaştırma komutlarını, işaretsiz değerlendirecekseniz above/below içeren komutları kullanırsınız.

> **Hocanın vurgusu:** Bu derste komutların doğru yazılması diğer derslerden daha kritiktir. "Kodumla ne yapmak istediğimi anladınız mı?" sorusu yeterli değildir; yanlış yazılmış bir komut yanlıştır.

## 10. Assembly Programının Derlenmesi ve Çalıştırılması

<!-- BELİRSİZ: Bu bölümün başında altyazıda yaklaşık iki dakikalık kesinti ve halüsinasyon tekrarları var; akışın ilk adımları slayttan alındı. -->

Slayttaki akış şöyledir (ekrandan, 01:30:00):

```text
Metin düzenleyici -> Dene.asm
Dene.asm  --Assembler-->  Dene.obj, Dene.lst   (hata varsa Dene.asm'ye dön)
Dene.obj  --Linker----->  Dene.exe, Dene.map   (hata varsa Dene.asm'ye dön)
Dene.exe  --Debugger--->  mantıksal hata varsa Dene.asm'ye dön
Dene.exe  --Exe2Com---->  Dene.com
Dene.com  --Debugger--->  mantıksal hata varsa Dene.asm'ye dön
```

Assembler yazım hatalarına bakar. Linker aşamasında da hata çıkabilir. Program birden çok dosyadan (örneğin beş ayrı fonksiyon dosyasından) oluşuyorsa her birinin nesne kodu ayrı ayrı üretilir, sonra hepsi tek bir linker adımıyla tek bir çalıştırılabilir dosyada birleştirilir. Hoca bunu GCC ile C dosyalarını derleyip bağlamaya benzetti.

Assembly'de iki tip program vardır: EXE ve COM. COM tipi program yazılsa bile önce bir .exe oluşur, ama bu dosya COM tipinde yazıldığı için doğrudan çalışmaz. Exe2Com programından geçirilerek çalıştırılabilir .com dosyası elde edilir.

Kodun başarıyla derlenmesi yalnız sözdizimi (syntax) hatası olmadığını gösterir; mantıksal hata olmadığı anlamına gelmez. Mantıksal hatalar debugger ile aranır, bulununca .asm dosyası düzeltilir ve süreç baştan tekrarlanır. Hoca bu döngüden ancak kod hem hatasız derlenip hem de mantıksal olarak doğru çalıştığında çıkıldığını söyledi.

## 11. Sözde Komutlar

Komut kümesinde yer alan ifadeler (mnemonic'ler) kodun kendisidir. Sözde komutlar ise derleyiciye bir işin nasıl yapılacağını söyleyen, biçimle ilgilenen ifadelerdir. Özellikleri (ekrandan, 01:35:00):

- Makine kodu karşılığı yoktur; komut kümesi tablosunda bulunmazlar.
- Bayraklar üzerinde etkileri yoktur.
- Debug ortamında görülmez ve kullanılamazlar.
- .lst dosyası, sözde komutlarla birlikte kodun kesim (segment) düzenine dağıtılmış hâlini gösterir. Kod, veri ve yığın kesimlerinin nasıl oluşturulacağı da sözde komutlarla söylenir.
- Veri tanımlamalarında kullanılırlar.
- Derleyici tarafından anlamlandırılırlar; derlemeden sonra çalışma sırasında hiçbir etkileri yoktur.

Hoca C'den bir benzetme yaptı: `if` bir komut (mnemonic) gibi, `int` ise bir sözde komut gibi düşünülebilir. Benzetme yalnız karşılaştırma amaçlıdır.

## 12. SEGMENT/ENDS ve Seçenekleri

Kesim tanımının biçimi (ekrandan, 01:45:00):

```text
kesim_ismi   SEGMENT {seçenekler}
             ...
kesim_ismi   ENDS
```

Kesim adı bir değişken adı gibi serbestçe verilir. SEGMENT açma, ENDS kapatma parantezi gibidir.

Hoca önce bir yanlış inancı düzeltti: Veri kesimi ve kod kesimi işlemcinin içinde değil, bellektedir. Program çalışırken komutlar bellekten alınıp komut kuyruğuna konur ve yürütülür.

### 12.1 Hizalama (alignment) tipi

Tanımlanan kesimin hangi sınırdan başlayacağını belirler: BYTE /1, WORD /2, PARA /16, PAGE /256. Hoca önceki kesimin 1234h adresinde bittiğini varsaydı (ekrandan, 01:40:00):

- BYTE: Yeni kesim hemen dibinden, 1235h'ten başlar.
- WORD: 2'ye tam bölünen ilk adresten, 1236h'den başlar; arada bir byte boş kalır.
- PARA (paragraf): 16'ya tam bölünen ilk adresten başlar. Onaltılık yazımda 16'ya bölünen sayıların son hanesi 0'dır: 1240h.
- PAGE: 256'lık sınırlardan, yani son iki hanesi 00 olan adresten başlar. 1234h'ten sonraki ilk böyle adres 1300h'dir. (ara adım eklendi)

Arada kalan byte'lar boş kalır.

### 12.2 Birleştirme (combine) tipi

Link işleminden sonra aynı isim verilmiş kesimlerin birleştirilmesi için kullanılır. Hoca Java'daki sınıfların derlenip tek bir çalıştırılabilir dosya oluşturmasına benzetti. Bir kesim en fazla 64 KB olabilir. Bir dosyadaki kod 256 byte, diğerindeki 112 byte tutuyorsa birleştirilmezse ikisi ayrı 64 KB'lık kesimler kaplar; birleştirilirse tek bir 64 KB'nın içine sığar. Seçenekler:

- PUBLIC: Aynı isimli kesimler birbirinin devamı olur.
- COMMON: Kesimler birbirinin üzerine yazılır (ileriki haftalarda görülecek).
- STACK: Kesim LIFO (son giren ilk çıkar) düzeninde çalışır.
- AT #####: Kesim belirtilen fiziksel adresten başlar. 8086'da fiziksel adres beş onaltılık haneden, yani 4·5 = 20 bitten oluşur.

### 12.3 Sınıf (class) tipi

Birleştirme tipi PUBLIC olarak tanımlanmış kesimlerin link sırasında birbirinin peşi sıra gelmesi için kullanılır ve tırnak içinde yazılır. Hizalamada BYTE, WORD, PARA, PAGE; birleştirmede PUBLIC, COMMON, STACK, AT gibi sabit sözcükler kullanılır. Sınıf tipi ise tırnak içinde ne yazılırsa o olur.

Örnekler:

```text
stacksg SEGMENT PARA STACK 'yigin'   ; paragraf hizalı, LIFO, sınıf adı serbest
codesg  SEGMENT PARA 'kod'           ; birleştirme tipi verilmemiş
datasg  SEGMENT PARA 'veri'
test    SEGMENT BYTE AT <fiziksel adres> 'sinif'
```

Birleştirme tipi kullanmak zorunlu değildir; verilmezse kesim yığın değil, standart bir kesimdir. Hizalama yerine PARA dışında BYTE, WORD ya da PAGE de yazılabilir. <!-- BELİRSİZ: yığın kesimi örneğindeki sınıf adı altyazıda "yağın" diye geçiyor; slayttaki tam yazım görülmedi. -->

## 13. ASSUME, EXE ve COM Programları

ASSUME tanımlanan kesim adlarını kesim yazmaçlarıyla eşleştirir (ekrandan, 01:50:00):

```text
ASSUME SS:stacksg, DS:datasg, CS:codesg     ; EXE tipi
ASSUME SS:mysg, CS:mysg, DS:mysg            ; COM tipi
```

EXE tipi programda üç ayrı kesim vardır: kod, veri ve yığın. COM tipi programda ise tek kesim vardır; üç kesim yazmacı da aynı kesime (`mysg`) bağlanır. Hoca EXE'nin "executable", COM'un "compact" (küçük) anlamına geldiğini, küçük programlar için COM'un kullanılabileceğini söyledi.

> **Ders sonrası not:** .COM uzantısı büyük olasılıkla "command" sözcüğünden gelir. "Compact" açıklaması büyük olasılıkla bir akılda tutma yoludur. COM programının küçük olması (tek kesim, en fazla 64 KB) ise doğrudur.

## 14. Veri Tanımlama: DB, DW, DD, DQ, DT

### 14.1 DB (define byte)

DB, veri kesiminde byte tipinde değişken tanımlar ve aynı anda ilk değerini verir (initialization). Slayttaki örnekler (ekrandan, 01:50:00):

```text
sayi1   DB 25
sayi2   DB 1Eh
sayi3   DB ?
sayi4   DB 1, 2, 3Fh, 0A4h, 5
strb    DB 'Assembly Dersi'
```

- `sayi1 DB 25`, C'deki `int sayi1 = 25;` gibi düşünülebilir (boyutlar göz ardı edilerek).
- `sayi3 DB ?` ilk değerin önemsiz olduğunu söyler; C'deki `int sayi3;` gibi.
- Değerler virgülle ayrılınca bir dizi tanımlanır: sayi4 beş elemanlıdır.
- Tırnak içinde bir katar yazılınca her karakteri bir byte olan bir dizi tanımlanır.

### 14.2 DW (define word) ve bellek yerleşimi

Hoca `sayiW1 DW 0ABCDh` tanımının belleğe nasıl yerleşeceğini öğrencilere sordu (ekrandan, 01:55:00). Bu çizimde adresler aşağı doğru artıyordu ve `sayiW1` 0252h'yi gösteriyordu. Öğrencilerden çeşitli cevaplar geldi. Hoca çözümü şöyle kurdu:

- Önce adreslerin hangi yönde arttığına bakılır. Burada aşağı doğru artıyor.
- Bellek byte düzenlidir; bir hücreye 0ABCDh'nin tamamı yazılamaz. Word, değişkenin gösterdiği byte ile ondan yüksek numaralı byte'a yerleşir.
- Düşük anlamlı kısım CDh düşük adrese (0252h), yüksek anlamlı kısım ABh yüksek adrese (0253h) yazılır. 0251h'deki değer bizi ilgilendirmez.

Baştaki 0 yalnız bir gösterimdir. `ABCDh` yazılsaydı derleyici bunu bir değişken adı sanabilirdi. Harfle başlayan onaltılık sayının başına 0 konur ki derleyici onun bir sayı olduğunu anlasın. Sayı tabanı sonekle belirtilir: ikilik için B, onaltılık için H, sekizlik için O. Soneki olmayan sayılar onluktur.

> **Hocanın vurgusu:** Önemli olan cevabın doğru ya da yanlış olması değil, fikir yürütmektir. Bu yerleşimler zamanla oturur.

İkinci soru `diziW DW 5, 10, 20` idi; diziW 0511h'yi gösteriyordu ve adresler yukarı doğru artıyordu (ekrandan, 02:00:00). Bir öğrenci 0511h'ye 5, 0513h'ye 10, 0515h'ye 20 yazıp aradaki byte'lara 00 koymayı önerdi. Hoca sayıları onaltılık iki byte'a çevirerek düzeltti:

| Adres | Değer | Açıklama |
|---|---|---|
| 0516h | 00h | 20 = 0014h, yüksek byte |
| 0515h | 14h | 20 = 0014h, düşük byte |
| 0514h | 00h | 10 = 000Ah, yüksek byte |
| 0513h | 0Ah | 10 = 000Ah, düşük byte |
| 0512h | 00h | 5 = 0005h, yüksek byte |
| 0511h | 05h | 5 = 0005h, düşük byte ← diziW |

> **Hocanın vurgusu:** Yüksek byte'lardaki sıfırlar mutlaka yazılır. Boş bırakılırsa oradaki eski değer kullanılır ve sonuç yanlış olur. Belleğe yerleştirme her yıl sınavda soruluyor.

**Soru:** `DB ?` dediğimizde orada C'deki gibi önceden bir veri olabilir mi? **Cevap:** Mutlaka vardır; ilk değerin ne olduğu bilinmez.

**Soru:** 20'yi 14 diye yazdık; onu da ayrıca onaltılığa çevirmemiz gerekmiyor mu? **Cevap:** 14 zaten onaltılıktır: 1·16 + 4 = 20. Bir kez çevirmek yeterlidir; tablodaki her değer onaltılıktır.

**Soru:** Değerleri belleğe onaltılık yazmak yalnız 8086'ya mı özgü? **Cevap:** Bu çizim yalnız bir illüstrasyondur; ikilik de yazılabilir. Debug ortamında her şey onaltılık göründüğü için şimdiden buna alışmak amaçlanmıştır. Diğer işlemcilerde de genellikle böyledir.

**Soru:** Ardışık satırlarda tanımlanan değişkenler bellekte art arda mı yerleşir? **Cevap:** Veri kesiminde art arda satırlarda yazıldıysa evet: önce ilk tanım düşük adreslere yerleşir, ardından sonraki başlar.

### 14.3 Diğer boyutlar

DD (define double word) word'ün iki katı (4 byte), DQ (define quad word) dört katı (8 byte), DT (define ten bytes) 10 byte'lık değer tanımlar. Hoca bunların ayrı ayrı incelenmesine gerek olmadığını, anahtar sözcüklerin bilinmesinin yeterli olduğunu söyledi.

## 15. DUP ile Dizi ve Matris Tanımlama

DUP (duplication factor), çok elemanlı dizileri kısa yoldan tanımlamak için kullanılır. DUP'un önündeki sayı kaç kez tekrarlanacağını, parantez içindeki değer her elemanın ilk değerini söyler (ekrandan, 02:10:00):

```text
Dizib2  DB 15 DUP(0)          ; her elemanı 0 olan 15 elemanlı byte dizi
Mb1     DB 3 DUP(4 DUP(8))    ; her elemanı 8 olan 3x4 byte matris
Diziw   DW 10 DUP(?)          ; 10 elemanlı word dizi, ilk değerler önemsiz
```

**Soru:** Diziw kaç byte'tır? **Cevap:** Her elemanı word (2 byte) olan 10 elemanlı dizi olduğu için 20 byte'tır.

> **Hocanın vurgusu:** Bu soru sınavda her zaman soruluyor ve sık yanlış yapılıyor. Mb1 için 3·4·8 ya da 3·8 yazanlar oluyor. DUP'un önündeki sayı tekrar sayısıdır, içindeki sayı ise matrisin her gözünün değeridir. Mb1 3·4 = 12 byte'tır.

## 16. PTR ile Tip Dönüşümü

PTR, tip dönüşümü (casting) için kullanılır. Örnekte bellek şöyledir; adresler yukarı doğru artmaktadır (ekrandan, 02:10:00):

| Adres | Değer |
|---|---|
| 0003h | 25h |
| 0002h | 15h ← sayib |
| 0001h | 35h |
| 0000h | 45h ← sayiw |

`sayib DB 15h` ve `sayiw DW 3545h` tanımlıdır. sayiw'nin yüksek anlamlı kısmı (35h) yüksek adreste, düşük anlamlı kısmı (45h) düşük adrestedir ve değişken düşük adresi gösterir.

```text
MOV AX, WORD PTR sayib       ; AX = 2515h
MOV AH, BYTE PTR sayiw       ; AH = 45h
MOV AL, BYTE PTR sayiw + 1   ; AL = 35h
```

- sayib byte tanımlı olsa da WORD PTR ile onun gösterdiği yerden bir word alınır: yüksek kısım 25h, düşük kısım 15h.
- BYTE PTR sayiw, sayiw'nin gösterdiği yerden tek byte alır: 45h.
- `sayiw + 1` bir sonraki adresi gösterir; oradan bir byte alınır: 35h.

## 17. LABEL

Moladan sonra LABEL sözde komutu anlatıldı. Programda değişkenler ve etiketler vardır; LABEL, veri kesiminde var olan değişkenlerin hemen üstüne yazılan ve onlara başka bir boyutla erişmeyi sağlayan bir etikettir. Boyutu tanımda belirtilir.

Hoca örneği elle yazdı. Altyazıya göre tanımlar şöyledir:

```text
yeniB   LABEL BYTE
sayiW   DW 2535h
yeniW   LABEL WORD
sayiB   DB 45h
sayiBC  DB 55h
```

<!-- BELİRSİZ: LABEL örneğinin yazıldığı anın karesi görülmedi; değişken adları ve değerler altyazıdan alındı. -->

- yeniB byte tipinde bir etikettir ve kendisinden sonra gelen tek byte'ı alır. sayiW = 2535h'nin düşük byte'ı düşük adreste olduğu için yeniB = 35h'dir.
- yeniW word tipindedir ve kendisinden sonra gelen bir word'ü alır. Bu word iki ayrı byte değişkenden oluşur: düşük adreste 45h, yüksek adreste 55h. yeniW = 5545h'dir.

```text
MOV AX, yeniW    ; AX = 5545h
MOV BL, yeniB    ; BL = 35h
```

Hoca assembly dilinin büyük/küçük harf ayırmadığını da hatırlattı; değişken adlarını okunaklı olsun diye karışık harfle yazdı.

**Soru:** LABEL ile gösterilen şeyin daha önce veri kesiminde tanımlı olması gerekir mi? **Cevap:** Kesinlikle gerekir. Etiket, tanımlı değişkenlerin üstüne yazılarak onların değerlerine bağlanır.

## 18. PROC/ENDP, OFFSET, SEG ve END

### 18.1 PROC/ENDP

C prosedürel bir dildir ve bütün işlemler bir fonksiyonun içinde yazılır; hiç fonksiyon yazılmasa bile `main` tanımlanmak zorundadır. Assembly'de de en az bir yordam (procedure) olmalıdır. Biçim (ekrandan, 02:25:00):

```text
yordam_ismi  PROC {NEAR/FAR}
             ...
             RET/RETF
yordam_ismi  ENDP
```

Aynı kesim içinde çalışacak yordam NEAR, kesimler arası çağrılacak yordam FAR tanımlanır. NEAR yordam RET ile, FAR yordam RETF ile döner; C'deki return gibidir. İnsanlar RET yazmaya alıştığı için derleyiciler FAR yordamda yazılan RET'i de RETF'e çevirir.

### 18.2 OFFSET

OFFSET, LEA ile aynı işlevi görür (ekrandan, 02:30:00). Tablo değişkeni 0713h'yi gösteriyorsa (0713h: 3Ch, 0714h: 7Fh, 0715h: 89h) `MOV AX,OFFSET Tablo` ile AX = 0713h olur. AX'e değişkenin içeriği değil adresi alınır.

### 18.3 END

Program birçok yordamdan ve kesimden oluşabilir. Programın en son satırına `END baslangic_noktasi` yazılır. C her zaman `main` fonksiyonundan başlar. Assembly'de ise programın hangi yordamdan başlayacağı END'den sonra yazılan yordam adıyla belirlenir.

### 18.4 SEG

SEG, bir değişkenin ya da yordamın bulunduğu kesimin değerini verir (ekrandan, 02:30:00):

```text
MOV ES, SEG sayiw        ; ES = sayiw'nin bulunduğu veri kesimi (ör. 12F2h)
MOV AX, SEG AramaProc    ; AX = yordamın bulunduğu kod kesimi (ör. FF12h)
```

Değişkenler veri kesiminde, yordamlar kod kesiminde bulunur. Örnekteki kesim değerleri hocanın rastgele seçtiği sayılardır.

## 19. LENGTH, TYPE ve SIZE

Hoca bu üç sözde komutu dersin başındaki "dizinin boyutunu programda öğrenebilir miyim?" sorusuna bağladı.

- **LENGTH:** Dizinin tanım tipinden (DW, DD, DQ...) bağımsız olarak DUP'tan önce gelen sayıyı döndürür. `tablo DW 15 DUP(?)` için `MOV AX,LENGTH tablo` ile AX = 15 = 000Fh olur.
- **TYPE:** Değişken tipinin kaç byte olduğunu döndürür, sizeof gibidir. Aynı tablo için TYPE tablo = 0002h'dir. DD tanımlı bir değişken için 0004h olur.
- **SIZE:** LENGTH·TYPE değerini döndürür. `tablo DW 20 DUP(?)` için SIZE tablo = 20·2 = 40 = 0028h'dir.

> **Hocanın vurgusu:** TYPE'ı SIZE ile karıştırmayın. TYPE yalnız elemanın boyutunu verir; "LENGTH 15 ise TYPE 30 döndürür" gibi düşünmek yanlıştır.

**Soru:** TYPE kullanmak için tablonun DUP ile tanımlanmış olması mı gerekir? **Cevap:** Gerekmez. Herhangi bir değişkenin kaç byte olduğunu öğrenmek için kullanılabilir. Örneğin büyük bir programda veri kesiminin uzak bir yerinde tanımlanmış bir değişkenin tipine göre farklı davranmak istendiğinde işe yarar.

## 20. İlk Tam EXE Programı: Üçgenin Tipi

Soru (ekrandan, 02:50:00): "3 kenarı bilinen üçgenin tipini bulunuz." Kenarlar a, b, c; tip = 1 eşkenar, tip = 2 ikizkenar, tip = 3 çeşitkenar.

### 20.1 Akış diyagramı

> **Hocanın vurgusu:** Bu tür problemlerde ilk iş her zaman akış diyagramını çizmektir. Dallar tek bir ortak noktada değil, düzgün biçimde birleştirilmelidir.

```text
a == b ?
  T -> a == c ?
         T -> tip = 1
         F -> tip = 2            (J2)
  F -> b == c ?
         T -> tip = 2            (J2)
         F -> a == c ?
                T -> tip = 2     (J2)
                F -> tip = 3
Bütün dallar -> JSON (son)
```

tip = 2'ye giden bütün dallar aynı J2 etiketinde toplanır.

### 20.2 Kod

Hoca programı baştan sona ilk kez yazdı (ekrandan, 02:50:00):

```text
datasg  SEGMENT PARA 'veri'
tip     DB ?
a       DB 12
b       DB 13
c       DB 12
datasg  ENDS

stacksg SEGMENT PARA STACK 's'
        DW 15 DUP(?)
stacksg ENDS

codesg  SEGMENT PARA 'kod'
        ASSUME CS:codesg, DS:datasg, SS:stacksg
ANA     PROC FAR
        PUSH DS
        XOR  AX, AX
        PUSH AX
        MOV  AX, datasg
        MOV  DS, AX

        MOV  AL, a
        MOV  BL, b
        MOV  CL, c
        CMP  AL, BL
        JE   J1
        CMP  BL, CL
        JE   J2
        CMP  AL, CL
        JE   J2
        MOV  tip, 3
        JMP  JSON
J1:     CMP  AL, CL
        JNE  J2
        MOV  tip, 1
        JMP  JSON
J2:     MOV  tip, 2
JSON:   RETF
ANA     ENDP
codesg  ENDS
        END  ANA
```

Kodun parçaları:

- **Veri kesimi:** Paragraf hizalı ve sınıf adı 'veri' olan kesimde üç kenar byte tanımlanır. Hoca iki kenar eşit olsun diye a ve c'ye 12 verdi; bu değerlerle sonuç tip = 2 (ikizkenar) olur. tip değişkeni de byte'tır ve başlangıç değeri önemsizdir (`?`). Sonuç bir yazmaçta da tutulabilirdi.
- **Yığın kesimi:** EXE tipi programda yığın kesimi olmalıdır. Birleştirme tipi STACK'tir. Boyut DUP'un önündeki sayıyla verilir; `DW 15 DUP(?)` 15 word'lük bir yığın ayırır.
- **Kod kesimi:** Önce ASSUME ile kesim adları CS, DS ve SS'e bağlanır (hepsi aynı satırda yazılır). Ardından ana yordam `ANA PROC FAR` olarak tanımlanır.
- **Standart beş satır:** PUSH DS ile başlayıp MOV DS,AX ile biten beş satır her EXE programında, programın ne yaptığından bağımsız olarak yazılır. Hoca bunların anlamını sonraki derse bıraktı.
- **Karşılaştırmalar:** Kenarlar önce AL, BL, CL'ye alınır. Akıştaki her karşılaştırma `CMP` ve `JE`/`JNE` ile yazılır, her dal `JMP JSON` ile sona atlar.
- **Bitiş:** JSON etiketinde RETF vardır, çünkü ana yordam FAR'dır. Sonra sırasıyla ENDP ile yordam, ENDS ile kod kesimi kapatılır ve `END ANA` ile başlangıç yordamı bildirilir.

Böylece Visual Studio gibi başka bir ortama ihtiyaç duymadan baştan sona çalışabilecek EXE tipi bir assembly programı yazılmış olur.

Programın mantığı a, b, c'nin olası durumlarıyla kontrol edilebilir: a = b = c için J1 dalında a == c olduğundan tip = 1 olur. a = b ≠ c için J1'den JNE ile J2'ye gidilir, tip = 2 olur. a = 12, b = 13, c = 12 için ilk iki karşılaştırma tutmaz, üçüncü tutar ve tip = 2 olur. Üç kenar farklıysa tip = 3 olur. (ara adım eklendi)

### 20.3 Program üzerine sorular

**Soru:** Kesimi PARA yerine başka bir tiple tanımlasaydık ne değişirdi? **Cevap:** WORD, BYTE ya da PAGE de yazılabilirdi; kodun akışı bakımından bir fark olmazdı. Hizalama tipi kesimin kendisini değil, önceki kesimle arasında ne kadar boşluk kalacağını belirler. Hoca bunun etkisinin debug ortamında daha iyi görüleceğini söyledi.

**Soru:** Kesimin boyutu içindeki veriye mi, koda mı göre belirlenir? **Cevap:** Her kesim en fazla 64 KB olabilir ve içine o kadar değer konabilir. Derlenince kullanılan kadar yer kaplar. İleriki haftalarda birçok kod kesimi tek bir 64 KB'lık kesimde birleştirilecek.

**Soru:** Önce `XOR AX,AX` sonra `PUSH AX` yapılıyor; ters sırada olması gerekmez mi? **Cevap:** Gerekmez. Bu satırların bir sebebi var, ama açıklaması uzun sürdüğü için sonraki derse bırakıldı.

**Soru:** EXE dosyası yalnız Windows'ta mı çalışır? **Cevap:** Üretilen EXE Microsoft tarafında çalışır. Derste DOSBox ortamında Microsoft Macro Assembler (MASM) kullanılacak. NASM gibi başka assembler'larla Linux ya da macOS üzerinde de assembly yazılabilir.

**Soru:** Yığın kesimine yazdığımız şey ne işe yarıyor? **Cevap:** Yığının boyutudur. `DW 12 DUP(?)` 12 word'lük yer ayırır; PUSH ile en fazla bu kadar değer atılabilir. Ancak EXE programında kesmeler (interrupt) de yığını kullanır, bu yüzden kullanıcıya daha az yer kalır. Bu programda hiç PUSH yapılmadı. Daha fazla PUSH gerekiyorsa DUP'un önündeki sayı büyütülür (16, 20, 40...). Hoca yığını hiç tanımlamamak yerine küçük de olsa tanımlamayı önerdi. Çok küçük tanımlanan yığına sığmayan değer atılırsa stack overflow hatası alınır.

> **Hocanın vurgusu:** Yığını DD ile tanımlamak onu "daha geniş" yapmaz. Yığın düzeni her zaman word'dür. `DD 10 DUP(?)` ile `DW 20 DUP(?)` aynı boyutta (40 byte) yer ayırır.

**Soru:** Veri kesiminde tip değişkenini tanımlamasaydık program çalışır mıydı? **Cevap:** Çalışırdı, ama o zaman sonucu tip yerine örneğin AH yazmacında oluşturmak gerekirdi ve program bittiğinde sonucun AH'de olduğu bilinmeliydi.

**Soru:** a, b, c'yi yazmaçlara aldık; tip'i de bir yazmaca almamız gerekir miydi? **Cevap:** Kenarları yazmaca almanın sebebi karşılaştırmadır: `CMP a,b` gibi iki tarafı bellek olan bir komut yoktur, en az bir taraf yazmaç olmalıdır. tip'e ise yalnız `MOV tip,1` gibi sabit atanıyor; komut kümesinde `MOV DADDR,data` biçimi olduğu için yazmaca gerek yoktur. Atanacak değer bir değişkenden gelseydi önce yazmaca alınması gerekirdi.

Hoca programı sonraki derste DOSBox'ta derleyip link edeceğini, debug ortamında satır satır farklı değerlerle çalıştırıp olası hataları düzelteceğini söyledi.

## Örnek Sorular

**1.** (ekrandan, 00:20:00) `msg DB 'ASSEMBLY'` 0010h'den başlıyor ve adresler yukarı doğru artıyor. `LEA BX,msg`, `MOV AL,[BX+4]`, `MOV AX,[BX+5]` sonrasında BX, AL ve AX nedir?

> **Çözüm:** BX = 0010h. AL = [0014h] = 4Dh ('M'). AX = [0016h]:[0015h] = 4C42h.

**2.** (ekrandan, 00:25:00) `dizi2 DW 5341h, 4553h, 424Dh, 594Ch` için `XOR SI,SI`, `MOV AX,dizi2[SI]`, `INC SI`, `MOV AX,dizi2[SI]` sonrasında AX değerleri nedir?

> **Çözüm:** İlk okuma AX = 5341h. İkinci okuma 0011h ve 0012h'yi birleştirir: AX = 5353h. Bu, dizinin hiçbir elemanı değildir; word dizide indis 2 artırılmalıdır.

**3.** (ekrandan, 00:40:00) d1 ve d2 byte tanımlı, boyutları n olan iki dizinin elemanlarını farklı adresleme kipleri kullanarak takas eden kodu yazınız.

> **Çözüm:** Bölüm 7'deki kod: d1'e `d1[SI]` ile, d2'ye `LEA DI,d2` sonrasında `[DI]` ile erişilir; `MOV AL,d1[SI]`, `XCHG AL,[DI]`, `MOV d1[SI],AL`, iki indis de 1 artırılır, LOOP ile n kez dönülür.

**4.** (ekrandan, 00:45:00) A şirketinde çalışanların doğum yılı d1 dizisinde, B şirketinde çalışanların yaşları d2 dizisinde tutulmaktadır. Önce A şirketinde çalışan a1 kişinin, sonra B şirketinde çalışan b1 kişinin bilgilerini boyutu a1 + b1 olan d3 dizisine aktaran ASM kodunu yazınız.

> **Çözüm:** d1 word, d2 byte, d3 word tanımlanır. Bölüm 8.2'deki kod: birinci döngüde `MOV AX,[DI]`, `MOV d3[BX],AX`, iki indis 2 artırılır; ikinci döngüde `MOV AL,[SI]`, genişletme, `MOV d3[BX],AX`, BX 2, SI 1 artırılır. Derste genişletme için CBW kullanıldı. Yaşlar işaretsiz olduğundan 128 ve üstü yaşlar için `XOR AH,AH` doğru sonuç verir (bkz. Bölüm 8'deki ders sonrası not).

**5.** (derste sözlü, 01:24:00) 4 bitlik 1011 sayısı 8 bite nasıl genişletilir? Yalnız en üst bit 1 yapılırsa hangi sayı elde edilir?

> **Çözüm:** İşaret biti kopyalanır: 1111 1011 = -5. Yalnız en üst bit 1 yapılırsa 1000 1011 elde edilir; ikiye tümleyeni 0111 0101 = 75h olduğundan sayı -75h (-117) olur.

**6.** (ekrandan, 01:55:00) `sayiW1 DW 0ABCDh` tanımı, adreslerin aşağı doğru arttığı bir bellekte 0252h'den başlayarak nasıl yerleşir?

> **Çözüm:** 0252h: CDh, 0253h: ABh. 0251h'deki değer önemsizdir.

**7.** (ekrandan, 02:00:00) `diziW DW 5, 10, 20` 0511h'den başlayarak, adresler yukarı doğru artarken nasıl yerleşir?

> **Çözüm:** 0511h: 05h, 0512h: 00h, 0513h: 0Ah, 0514h: 00h, 0515h: 14h, 0516h: 00h.

**8.** (ekrandan, 02:10:00) `Diziw DW 10 DUP(?)` kaç byte'tır? `Mb1 DB 3 DUP(4 DUP(8))` kaç byte'tır?

> **Çözüm:** Diziw 10·2 = 20 byte. Mb1 3·4 = 12 byte; 8 her elemanın ilk değeridir.

**9.** (ekrandan, 02:10:00) `sayiw DW 3545h` 0000h'de, `sayib DB 15h` 0002h'de ve 0003h'te 25h varken `MOV AX,WORD PTR sayib`, `MOV AH,BYTE PTR sayiw`, `MOV AL,BYTE PTR sayiw+1` sonuçları nedir?

> **Çözüm:** AX = 2515h, AH = 45h, AL = 35h.

**10.** (ekrandan, 02:30:00) Tablo 0713h'yi gösteriyorken `MOV AX,OFFSET Tablo` sonrasında AX nedir?

> **Çözüm:** AX = 0713h.

**11.** (derste sözlü, 02:30:44) `tablo DW 15 DUP(?)` için LENGTH ve TYPE, `tablo DW 20 DUP(?)` için SIZE nedir?

> **Çözüm:** LENGTH = 000Fh (15), TYPE = 0002h, SIZE = 20·2 = 40 = 0028h.

**12.** (ekrandan, 02:50:00) Üç kenarı bilinen üçgenin tipini (1 eşkenar, 2 ikizkenar, 3 çeşitkenar) bulan EXE tipi assembly programını yazınız.

> **Çözüm:** Bölüm 20.2'deki program.

## Dersin Toparlaması

Bu derste önce 8086'nın adresleme kipleri işlendi: immediate, yazmaç, doğrudan, yazmaç dolaylı, baz göreli ve doğrudan indisli adresleme. Bütün örneklerin ortak noktası word yerleşim kuralıydı: yüksek adresteki byte yüksek anlamlı kısma, düşük adresteki byte düşük anlamlı kısma gelir ve çizimde adreslerin hangi yönde arttığına bakılmalıdır. Dizi erişiminde indisin eleman boyutu kadar artırılması gerektiği, iki tarafı bellek olan komutların bulunmadığı ve byte değeri word'e taşırken genişletme gerektiği iki örnek üzerinde gösterildi.

İkinci yarıda derleme süreci ve sözde komutlar anlatıldı: SEGMENT/ENDS ve hizalama, birleştirme, sınıf seçenekleri; ASSUME; DB/DW/DD/DQ/DT; DUP; PTR; LABEL; PROC/ENDP; OFFSET; SEG; END; LENGTH, TYPE ve SIZE. Bunlar ilk tam EXE programında, üçgenin tipini bulan kodda bir araya getirildi. Sonraki derste bu program DOSBox ortamında derlenip link edilecek ve debug ortamında adım adım çalıştırılacak. EXE programının başındaki standart beş satırın anlamı da o zaman açıklanacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
