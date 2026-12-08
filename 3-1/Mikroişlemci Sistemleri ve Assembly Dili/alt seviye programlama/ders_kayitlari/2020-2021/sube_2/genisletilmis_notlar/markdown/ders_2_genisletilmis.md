# Ders 2 Genişletilmiş Notu: Segmentler, Yığın, Bayraklar ve Belleğe Erişim

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Altyazı kaydın yalnız ilk yaklaşık 44 dakikasını kapsıyor ve gerçek kip ile korumalı kip karşılaştırmasının ortasında kesiliyor. Kaydın devamında ekranda görülen konular (veri aktarım ve aritmetik komutlar) altyazıda olmadığı için bu nota alınmadı. -->

## İçindekiler

- 1. Segmentler ve göreli konum ikilileri
- 2. Kod segmenti ve hexadecimal yazım kuralı
- 3. Yığın segmenti, PUSH ve POP
- 4. Veri ve ek segment, köşeli parantez kuralı
- 5. Bayraklar (Program Status Word)
- 6. CF ile AF farkı
- 7. Belleğe erişim: gerçek kip ve korumalı kip
- Örnek Sorular

## 1. Segmentler ve göreli konum ikilileri

Ders, önceki derste anlatılan fiziksel adres hesabının devamı olarak segmentlerle göreli konumların (offset) nasıl eşlendiğiyle başladı. 8086'da bellek segmentlere ayrılarak yönetilir (segmented memory management). Bir segment en fazla 64 KB olabilir. Bir programı oluşturan temel segmentler kod segmenti, veri segmenti ve yığın segmentidir; bunlara veri segmentinin uzantısı gibi kullanılan ek segment (extra segment) eklenir.

Her segment, kendi segment yazmacı ve o segment içindeki konumu tutan yazmaçlarla bir ikili oluşturur. Slayttaki tablo şöyledir (ekrandan, 00:10:00):

| Adresleme | Kesim | Göreli konum |
|---|---|---|
| Komut adresleme | CS | IP |
| Yığın adresleme | SS | SP |
| Yığın adresleme | SS | BP |
| Veri adresleme | DS | SI, DI, BX |
| Veri adresleme | ES | DI, SI, BX |

Slaytın sol tarafındaki özet de aynı şeyi söyler: kod kesimi CS:IP, yığın kesimi SS:[SP-BP], veri kesimi DS:[SI, DI, BX], ek kesim ES:[SI, DI, BX].

> **Ders sonrası not:** Hoca bir yerde programın "kod, stack ve extra segment" olmak üzere üç segmentten oluştuğunu söyledi, sonra veri segmentini de saydı. 8086'da dört segment yazmacı vardır: CS, DS, SS ve ES.

## 2. Kod segmenti ve hexadecimal yazım kuralı

Hoca 1 MB'lık belleği büyük bir kutu olarak çizdi ve içinde bir bölgeyi kod segmenti olarak işaretledi (ekrandan, 00:15:00). Kod segmentinin numarası CS yazmacında durur. Bu numara dört haneli bir hex sayıdır; hocanın örneği `0A12BH` oldu.

### 2.1 Harfle başlayan hex sayılar

Hex sayı rakamla değil harfle başlıyorsa başına 0 konur. Başa sıfır koymak sayının değerini değiştirmez, ama assembler'ın onu sayı olarak görmesini sağlar. Sıfır konmazsa `A12BH` yazısı, `A12BH` adlı bir değişken olarak anlaşılır. Değişken adları rakamla başlayamadığı için başa konan 0, sayıyı değişkenden ayırır. Tahtada `var → A12BH` ve `0A12BH` yan yana yazılarak bu fark gösterildi (ekrandan, 00:15:00).

### 2.2 CS:IP ve fiziksel adres

Kod segmentinin içinde, o an çalışan komutun yerini IP (instruction pointer) gösterir. CS ile IP birlikte kullanılınca RAM'de tam olarak hangi komutta olunduğu bulunur. Fiziksel adres önceki derste anlatılan formülle hesaplanır (ekrandan, 00:15:00):

$$FA = CS \times 16 + IP$$

### 2.3 EXE ve COM tipi programlar

Hoca derste yazılacak iki program türünü andı: EXE tipi ve COM tipi. COM tipi programda bütün segmentler bir arada toplanır; EXE tipinde kod, yığın ve veri ayrı segmentlerdedir. Bu derste ayrı segmentli EXE tipi düşünüldü; iki tür ilerideki derslerde ayrıntılı işlenecek.

## 3. Yığın segmenti, PUSH ve POP

Kod segmentinin altında ya da üstünde bellekte bir yerde yığın segmenti (SS) bulunur. Yığın segmentinin içindeki konumu stack pointer (SP) gösterir. Yığın segmentiyle kullanılan iki yazmaç SP ve BP'dir; BP'nin nasıl kullanıldığı ilerideki derslerde görülecek.

### 3.1 Yığının yapısı

Hoca yığını 0'dan 15'e numaralanmış bitlerle çizdi: her göz bir word, yani 2 byte'tır (ekrandan, 00:20:00). Bunun nedeni mimarinin 16 bitlik olmasıdır; bütün yazmaçlar 16 bittir ve yığına bir yazmacın değeri atılır.

Yığına değer PUSH komutuyla atılır. Örnekte sırasıyla şunlar atıldı (ekrandan, 00:20:00):

1. AX yazmacının değeri,
2. word tipinde tanımlı bir değişkenin değeri,
3. `0ABCDh` hex sayısı,
4. BX yazmacının değeri,
5. CX yazmacının değeri.

> **Ders sonrası not:** 8086'da sabiti doğrudan yığına atan `PUSH imm` biçimi yoktur; bu biçim 80186 ile gelmiştir. 8086'da sabit önce bir yazmaca konur, sonra yazmaç PUSH edilir. Hoca bu öğeyi yalnız yığına farklı türde değerlerin girebildiğini göstermek için kullandı.

### 3.2 Yığın boyutu ve SP'nin değişimi

Yığının boyutu program içinde belirlenebilir; örnekte 28h seçildi. Bu değer onluk tabanda değildir:

$$28h = 2 \times 16 + 8 = 40 \text{ byte}$$

Her eleman 2 byte olduğundan yığına en fazla $40 / 2 = 20$ değer atılabilir. Hoca bunun bir soru biçiminde sorulabileceğini söyledi (bkz. Örnek Sorular).

SP başlangıçta 28h'yi gösterir. Her PUSH'ta, yığın word düzeninde olduğu için 2 azalır:

| PUSH edilen | SP (sonra) |
|---|---|
| (başlangıç) | 28h |
| AX | 26h |
| word değişken | 24h |
| `0ABCDh` | 22h |
| BX | 20h |
| CX | 1Eh |

Son adım hex çıkarma gerektirir: $20h = 32$, $32 - 2 = 30$, $30 = 16 + 14 = 1Eh$ (E = 14). Hoca SP'nin hep bir adres tuttuğunu ve ikişer ikişer değiştiğini ayrıca vurguladı.

### 3.3 POP ve LIFO

Yığından değer POP komutuyla alınır. POP her zaman en üstteki değeri alır: önce CX, sonra BX, sonra `0ABCDh` ve böyle devam eder. İlk atılan AX en son alınır.

Hoca bunu bir kutuya üst üste konmuş kitaplarla anlattı: en alttaki "AX kitabını" almak için önce üstündeki bütün kitapları çıkarmak gerekir. Bu çalışma biçimine LIFO (Last In First Out, son giren ilk çıkar) ya da FILO (First In Last Out, ilk giren son çıkar) denir. Slaytta "LIPO" diye yazılmış olan ifade, tahtada LIFO olarak düzeltildi (ekrandan, 00:15:00).

Öğrenciler yığını veri yapıları derslerinde kendileri kodlamış olabilir; burada ise yığın, programın hazır bir segmentidir ve ona PUSH/POP gibi hazır komutlarla erişilir.

## 4. Veri ve ek segment, köşeli parantez kuralı

Veri segmenti (DS) değişkenlerin tutulduğu yerdir. Yüksek seviyeli dillerdeki bir dizi de bir değişkendir ve veri segmentinde tutulur; dizinin elemanına indisle erişmeye benzer biçimde, veri segmentinde SI (source index), DI (destination index) ve BX (base register) kullanılır.

Ek segment (ES) de veri segmenti gibi kullanılır. Veri segmenti 64 KB'tır; değişkenler buna sığmazsa ek segment devreye girer.

> **Hocanın vurgusu:** Köşeli parantez içinde, yani bellek adreslerken, yalnız SI, DI ve BX kullanılabilir. AX, CX gibi başka yazmaçlar bu amaçla kullanılamaz. Hoca bu hatanın çok sık yapıldığını söyledi.

> **Ek bilgi (derste anlatılmadı):** Yığın segmentine köşeli parantezle erişirken BP de kullanılır (`[BP]`); BP ile yapılan erişimde varsayılan segment SS'dir. Tablodaki SS:BP satırı bu kullanımı gösterir.

## 5. Bayraklar (Program Status Word)

Bayraklar (flags) Program Status Word (PSW) içinde tutulur. "Word" olduğu için boyutu 16 bit, yani 2 byte'tır (ekrandan, 00:30:00). 8086'da 16 bayrak yoktur, 9 bayrak vardır. 9 bit bir byte'a sığmadığı için bir sonraki boyut olan word kullanılır.

> **Ders sonrası not:** Hoca PSW'yi RAM içinde yer alan bir bellek alanı olarak andı. PSW (flags yazmacı) bellekte değil, işlemcinin içinde bir yazmaçtır.

Bayrakların PSW içindeki yerleri (ekrandan, 00:30:00):

| Bit | 15 | 14 | 13 | 12 | 11 | 10 | 9 | 8 | 7 | 6 | 5 | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Bayrak | - | - | - | - | OF | DF | IF | TF | SF | ZF | - | AF | - | PF | - | CF |

Hoca bu bit konumlarını ezberlemeye gerek olmadığını, kendisinin de gerektiğinde açıp baktığını söyledi.

Slayttaki görev tablosu (Set = 1, Clear/Reset = 0) (ekrandan, 00:30:00):

| Bayrak | Görevi |
|---|---|
| CF: Carry Flag | Elde/ödünç durumlarında CF set olur. |
| PF: Parity Flag | Even parity → Set, Odd parity → Clear (Even: Çift). |
| AF: Auxiliary CF | 8 bit işlemde 4'ten 5'e; 16 bit işlemde 8'den 9'a elde/ödünç aktarımı. |
| ZF: Zero Flag | İşlem sonucu 0 ise Set, değilse Clear. |
| SF: Sign Flag | İşlem sonucu negatif ise Set, pozitif ise Clear. |
| TF: Trap Flag | Adım bayrağı. Set ise her komuttan sonra kesme üretilerek program izlenir. |
| IF: Interrupt Flag | Maskelenebilir (maskable) kesmelerin kontrolü; 1 ise izin verilir. |
| DF: Direction Flag | Dizgi (string) işlemlerinde işlemin yönünü belirler. |
| OF: Overflow Flag | Aritmetik taşmada Set, aksi durumda Clear. |

Bayrakların büyük kısmına programcı doğrudan erişip değerini değiştirmez; komutlar çalışırken otomatik olarak etkilenirler.

### 5.1 CF (Carry Flag)

Elde ve ödünç durumlarını gösterir. Bir byte'ın tutabileceği en büyük değer 255'tir. İki tane 200 toplanırsa sonuç bir byte'a sığmaz; bunun anlaşılmasını CF sağlar. Benzer şekilde 100'den 120 çıkarılırsa bir ödünç (borrow) oluşur ve yine CF ile anlaşılır.

### 5.2 PF (Parity Flag)

Slayta göre even parity durumunda set, odd parity durumunda clear olur.

> **Ders sonrası not:** Hoca PF'yi işlem sonucunun tek mi çift mi olduğunu gösteren bayrak olarak anlattı ve "bir sayının çift olup olmadığını PF ile anlarsınız" dedi. Doğrusu: PF, sonucun düşük byte'ındaki 1 bitlerinin sayısı çift olduğunda set olur. Sayının kendisinin çift olup olmadığı en düşük bitinden (bit 0) anlaşılır; örneğin $3 = 00000011_2$ tek bir sayıdır ama iki tane 1 biti olduğu için PF = 1 verir.

### 5.3 AF (Auxiliary Carry Flag)

CF byte tabanlı işlemde byte'tan, word tabanlı işlemde word'den taşmayı gösterir. AF ise byte tabanlı işlemde nibble'dan, word tabanlı işlemde byte'tan taşmayı gösterir. Nibble 4 bittir; bir byte iki nibble'dan oluşur. Byte işleminde düşük nibble'dan yüksek nibble'a (4. bitten 5. bite) elde ya da ödünç geçerse AF set olur. 16 bitlik işlemde 8. bitten 9. bite geçişte AF set olur.

> **Hocanın vurgusu:** CF ile AF arasındaki fark önemlidir; hoca bunu iki kez tekrarladı.

### 5.4 ZF (Zero Flag)

İşlem sonucunun 0 olup olmadığını gösterir. Bir sayı sıfırla çarpılır ya da kendisinden çıkarılırsa sonuç 0 olur ve ZF set olur. Hoca bir döngü örneği verdi: "sayı sıfırdan farklı olduğu sürece bu işlemi yap" biçimindeki bir while döngüsünde, sayı azaltıla azaltıla gelirken sıfıra ulaşıp ulaşmadığı ZF ile denetlenir.

### 5.5 SF (Sign Flag)

İşlem sonucunun negatif mi pozitif mi olduğunu gösteren işaret bayrağıdır. 100'den 120 çıkarılırsa sonuç negatiftir, tersi pozitiftir. Negatifse bayrak 1 (set), pozitifse 0 (clear) olur.

### 5.6 TF (Trap Flag)

Kesmeler konusunda ayrıntılı işlenecek. Komutların adım adım çalıştırılmasını ve her adımda kesme üretilerek izlenmesini sağlar. Programcının kendisinin set ettiği bir bayraktır.

### 5.7 IF (Interrupt Flag)

Kesme (interrupt), program çalışırken başka bir işin araya girip çalışma isteği göndermesidir. IF set edilirse program kesme almaya açık olur; örneğin 100 satırlık bir programda işlemci arada başka işlerle uğraşabilir. IF clear yapılırsa program başlayıp bitene kadar bölünmez. Bu konu dönemin ilerleyen haftalarında işlenecek.

### 5.8 DF (Direction Flag)

String işlemlerinde dizginin bellekte hangi yönde (düşük adresten yükseğe mi, yüksekten düşüğe mi) işleneceğini belirler.

### 5.9 OF (Overflow Flag)

Aritmetik işlemlerde taşma olup olmadığını gösterir: taşma varsa 1, yoksa 0. Hoca bunu iki byte toplanırken sonucun byte'a sığmaması olarak anlattı.

> **Ders sonrası not:** OF işaretli (signed) sayılardaki taşmayı gösterir: iki pozitif sayının toplamı negatif ya da iki negatif sayının toplamı pozitif çıkarsa set olur. Sonucun işaretsiz olarak byte'a sığmamasını CF gösterir. Bu yüzden CF ve OF birbirinden bağımsız kurulabilir.

### 5.10 Soru: SF true/false denetiminde kullanılabilir mi?

**Soru:** SF, true/false gibi boolean denetimlerinde mi kullanılıyor, yoksa yalnız negatif sonuçlar için mi?

**Cevap:** SF doğrudan bir true/false bayrağı olarak kullanılamaz. Bir işlem yapılır; sonuç negatifse SF set olur. Programcı SF'yi kendi keyfine göre set edip ona göre denetim yapamaz. Ancak tasarlanan işlemin sonucu yanlış durumda negatif, doğru durumda pozitif çıkacak biçimde kurulursa SF bu amaçla dolaylı olarak kullanılabilir. Komutlar (mnemonic'ler) görülünce bu daha iyi oturacak.

## 6. CF ile AF farkı

Bir öğrenci CF ile AF arasındaki farkı sordu. Hoca iki byte'ı bit bit topladı (derste sözlü, 00:35:31):

$$01010111_2 + 10001101_2$$

<!-- BELİRSİZ: Hocanın tahtaya yazdığı toplama karede görünmüyor; sayılar altyazıdan alındı. Bit bit anlatım bu sayılarla tutarlı. -->

Toplama sağdan sola yapılır:

1. Bit 0: $1 + 1 = 0$, elde 1.
2. Bit 1: $1 + 0 + 1 = 0$, elde 1.
3. Bit 2: $1 + 1 + 1 = 1$, elde 1.
4. Bit 3: $0 + 1 + 1 = 0$, elde 1.

İlk üç adımda elde oluştuğu hâlde CF ve AF hâlâ 0'dır. Dördüncü adımda 3. bitten (dördüncü bitten) 4. bite (beşinci bite), yani düşük nibble'dan yüksek nibble'a bir elde geçer; bu noktada AF set olur. Toplama sürüp en anlamlı bitten (sekizinci bitten dokuzuncuya) bir elde taşarsa CF set olur.

Word işleminde de aynı mantık geçerlidir: AF 8. bitten 9. bite geçişte, CF en anlamlı bitten (16. bitten) taşmada set olur.

> **Ders sonrası not:** Bu toplamın sonucu $11100100_2 = E4h$ (onluk olarak $87 + 141 = 228$) çıkar: AF = 1, CF = 0. Hoca CF'yi "en sonda elde oluştuysa" diye varsayımsal olarak anlattı ve aynı durumda OF'nin de kurulacağını söyledi. Bu sayılarda en anlamlı bitten elde çıkmaz; işaretli yorumda $87 + (-115) = -28$ olup aralıktadır, bu yüzden OF de kurulmaz. CF ile OF her zaman birlikte kurulmaz.

## 7. Belleğe erişim: gerçek kip ve korumalı kip

Bilgisayarın çalışmasında işlemci ve bellek olmazsa olmazdır. Kod, veri, ek ve yığın segmentlerinin hepsi belleğin içindedir.

İşlemcinin adresleyebileceği bellek miktarı adres bacağı sayısına bağlıdır (ekrandan, 00:45:00):

$$20 \text{ bacak} \Rightarrow 2^{20} = 1 \text{ MB}$$

Hoca 1 MB'ın günümüz belleklerine göre küçük göründüğünü, ama çok daha kısıtlı belleklerle uzaya roket gönderilip gerekli işlemlerin yapıldığını hatırlattı.

Önceki derste anlatılan fiziksel adres hesabında farklı segment ve offset çiftleri aynı fiziksel adrese düşebilir; yani segmentler çakışabilir. Bu yüzden belleğe erişimde iki kip vardır. Slayttaki karşılaştırma (ekrandan, 00:45:00):

**Gerçek kip**

- 16 bitlik kesim yazmaçları sayesinde 64 KB'lık bloklara erişilebilir; toplam alan 1 MB'tır.
- Programlar birbirlerinin bellek alanına erişebilir; çoklu görev (multitasking) yoktur.
- Yazılımla BIOS kodlarına ya da donanıma doğrudan erişmek mümkündür.

**Korumalı kip**

- Bellek koruması vardır; programlar birbirlerinin alanına giremez. Çoklu görev desteklenir.
- Donanım, programların çalışma sırasını değiştirme hakkına sahiptir (preemptive multitasking).
- Korumalı kipte yazmaçlar 32 bittir.
- Günümüz işletim sistemleri açılışta işlemciyi korumalı kipe geçirerek çalışır.

Hoca gerçek kipte segment çakışmalarının denetiminin tamamen programcıya kaldığını söyledi. Korumalı kipte ise programlar birbirlerinin kod, yığın ve veri alanlarına giremez; bunu işletim sistemi korur. Hocanın örneğinde aynı anda bir kelime işlemci ve bir video konferans programı açıkken, yazılan yeni bir program video konferans programının kullandığı bellek alanına doğrudan erişemez; işletim sistemi o alanın segment ve offset değerlerini bu programa vermez. Bugünkü bilgisayarlar da korumalı kipte çalışır.

<!-- BELİRSİZ: Altyazı bu noktada ("Gerçek kip biraz daha...") kesiliyor; karşılaştırmanın devamı altyazıda yok. -->

## Örnek Sorular

**Soru 1** (derste sözlü, 00:17:02; ekrandan, 00:20:00): Boyutu 28h olan bir yığına en fazla kaç değer atılabilir?

> **Çözüm:** $28h = 2 \times 16 + 8 = 40$ byte. Yığının her elemanı bir word (2 byte) olduğundan $40 / 2 = 20$ değer atılabilir.

**Soru 2** (ekrandan, 00:20:00): 28h boyutlu yığına sırasıyla AX, bir word değişken, `0ABCDh`, BX ve CX atılıyor. SP her adımda hangi değeri alır ve POP ile ilk hangi değer çıkar?

> **Çözüm:** SP: 28h → 26h → 24h → 22h → 20h → 1Eh. Yığın LIFO çalıştığı için ilk POP en son atılan CX'i verir; AX en son çıkar.

**Soru 3** (derste sözlü, 00:28:44): Bir sayının çift olup olmadığı hangi bayrakla anlaşılabilir?

> **Çözüm:** Hoca PF (Parity Flag) dedi. Ders sonrası not: PF, sonucun düşük byte'ındaki 1 bitlerinin sayısının çift olup olmadığını gösterir, sayının çift olup olmadığını göstermez. Sayının çiftliği en düşük bitine bakılarak anlaşılır (bit 0 = 0 ise çift).

**Soru 4** (derste sözlü, 00:35:08): CF ile AF arasındaki fark nedir? $01010111_2 + 10001101_2$ toplamında hangisi set olur?

> **Çözüm:** AF, byte işleminde 3. bitten 4. bite (düşük nibble'dan yüksek nibble'a) elde geçince set olur; CF en anlamlı bitten taşan elde ile set olur. Bu toplamda bit 3'ten bit 4'e elde geçer, AF = 1. Sonuç $11100100_2 = E4h$ olup 8 bite sığar, CF = 0. (Sonuç python ile doğrulandı.)

**Soru 5** (derste sözlü, 00:38:26): SF, true/false gibi boolean denetimlerinde kullanılabilir mi?

> **Çözüm:** Doğrudan kullanılamaz. SF bir işlemin sonucu negatif olunca set olur; programcı onu keyfî olarak set edip denetleyemez. İşlem sonucu bir koşula göre negatif ya da pozitif çıkacak biçimde tasarlanırsa dolaylı olarak kullanılabilir.

## Dersin Toparlaması

Bu derste 8086'nın segment yapısı segment-offset ikilileriyle birlikte ele alındı: kod CS:IP ile, yığın SS:SP ve SS:BP ile, veri DS ve ES ile SI, DI ve BX üzerinden adreslenir. Harfle başlayan hex sayılara başa 0 konması, yığının word düzeninde LIFO çalışması, SP'nin PUSH'ta 2 azalıp POP'ta 2 artması ve yığın boyutundan kaç eleman sığacağının hesabı örnekle gösterildi. Ardından PSW'deki 9 bayrak tek tek anlatıldı ve CF ile AF farkı bit bit bir toplamayla açıklandı.

Son bölümde adres bacağı sayısıyla adreslenebilen bellek ilişkisi ($2^{20} = 1$ MB) ve gerçek kip ile korumalı kip karşılaştırıldı. TF ve IF'nin kullanımı kesmeler konusunda, DF'nin kullanımı string işlemlerinde, BP'nin kullanımı ve EXE/COM program türleri ise ilerideki derslerde ayrıntılı işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
