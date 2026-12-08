# Ders 8 Genişletilmiş Notu: Kod Çözücü, Kodlayıcı, ALU, Yedi Parçalı Gösterge, Üç Durumlu Tamponlar ve Maliyet

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. MUX ve DEMUX tekrarı
- 2. Üç adet 2x1 MUX ile yarı toplayıcı
- 3. Kod çözücü (decoder)
- 4. Kod çözücü ile tam toplayıcı
- 5. Kodlayıcı (encoder)
- 6. Aritmetik lojik birim (ALU)
- 7. Yedi parçalı gösterge
- 8. Çıkışların birbirine bağlanması: tri-state tamponlar ve açık kolektör
- 9. Maliyet faktörü ve karmaşıklık hesabı
- Örnek Sorular

## 1. MUX ve DEMUX tekrarı

Ders, bir önceki derste görülen seçici (multiplexer, MUX) ve dağıtıcı (demultiplexer, DEMUX) elemanlarının kısa bir tekrarıyla başladı. Bir MUX'un $2^n$ veri girişi vardır; örneğin dört girişli bir MUX'ta girişler $I_0, I_1, I_2, I_3$ diye adlandırılır. $2^n$ girişten birini seçmek için $n$ seçim (selection) ucu gerekir; dört giriş için bunlar $S_1$ ve $S_0$'dır. MUX'un tek bir çıkışı vardır ve genel olarak $2^n \times 1$ MUX diye gösterilir (ekrandan, 00:10:00).

Seçim uçlarında hangi bitin düşük anlamlı (LSB), hangisinin yüksek anlamlı (MSB) olduğu mutlaka belirtilmelidir. Hoca bunu şöyle açıkladı: seçim uçlarına "1 0" uygulandığında bu değer 1 olarak mı, 2 olarak mı okunacak? Anlamlılık sırası belli değilse hangi girişin seçildiği de belli olmaz.

DEMUX bunun tersidir: bir girişi ve $2^n$ çıkışı ($Z_0 \dots Z_{2^n-1}$) vardır, $1 \times 2^n$ DEMUX diye gösterilir. Seçim ucu sayısı yine $n$'dir. Örneğin çıkışta 8 uç varsa bu 8 uçtan birini 3 seçim ucuyla seçebiliriz.

## 2. Üç adet 2x1 MUX ile yarı toplayıcı

### 2.1 Soru ve yarı toplayıcının doğruluk tablosu

Hoca tekrarın ardından bir soru sordu: "3 tane 2x1 MUX kullanarak yarı toplayıcı gerçekleştiriniz" (ekrandan, 00:25:00). Önce yarı toplayıcının doğruluk tablosu öğrencilerle birlikte hatırlandı. Girişler $x$ ve $y$, çıkışlar toplam ($T$, sum) ve elde ($E$, carry) idi:

| $x$ | $y$ | $T$ | $E$ |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 |
| 1 | 0 | 1 | 0 |
| 1 | 1 | 0 | 1 |

Normalde toplam sütunu XOR kapısıyla, elde sütunu ise $x \cdot y$ yani AND kapısıyla gerçekleştirilir. Bu soruda kapı yerine yalnız 2x1 MUX kullanılacaktır.

Bir 2x1 MUX'un iki veri girişi ($I_0$, $I_1$), bir seçim ucu ($S$) ve bir çıkışı vardır; giriş sayısı $2^n = 2$ olduğundan $n = 1$, yani tek seçim ucu yeterlidir. Hoca girişlere $x$ ve $y$ dışında sabit lojik 0 ve lojik 1 de verilebileceğini söyledi. Sabit 1, ucun 5 volta bağlanması gibi düşünülebilir. Yani kullanılabilecek dört sinyal vardır: lojik 1, lojik 0, $x$ ve $y$.

> **Hocanın vurgusu:** Bu tarz sorular vizelerde ve finallerde mantık kurma becerisini ölçmek için gelebilir. Önemli olan nasıl bir bağlantı düzeni kurmanız gerektiğini sizin bulmanız. Bu tek çözüm değildir, çok farklı çözümler de üretilebilir.

### 2.2 Derste gösterilen çözüm

Hoca şu bağlantıyı çizdi (ekrandan, 00:25:00):

- Birinci MUX: $I_0 = 1$, $I_1 = 0$, seçim ucu $= y$. Bu MUX $y = 0$ iken 1, $y = 1$ iken 0 verir, yani çıkışı $\bar{y}$'dir.
- İkinci MUX (toplam): $I_0 = y$, $I_1 =$ birinci MUX'un çıkışı ($\bar{y}$), seçim ucu $= x$. Çıkışı $T$'dir.
- Üçüncü MUX (elde): $I_0 = 0$, $I_1 = y$, seçim ucu $= x$. Çıkışı $E$'dir.

Hoca devreyi dört giriş durumu için tek tek kontrol etti:

- $x = 0, y = 0$: Alttaki MUX'ta $x = 0$ olduğundan $I_0 = 0$ seçilir, $E = 0$. Toplam MUX'unda $I_0 = y = 0$ seçilir, $T = 0$.
- $x = 0, y = 1$: Elde MUX'u yine $I_0 = 0$ verir, $E = 0$. Toplam MUX'u $I_0 = y = 1$ verir, $T = 1$.
- $x = 1, y = 0$: Her iki MUX'ta da $I_1$ seçilir. Elde MUX'unun $I_1$'i $y = 0$ olduğundan $E = 0$. Toplam MUX'unun $I_1$'ine birinci MUX'un çıkışı gelir; $y = 0$ olduğundan birinci MUX $I_0 = 1$'i verir, $T = 1$.
- $x = 1, y = 1$: Elde MUX'u $I_1 = y = 1$ verir, $E = 1$. Birinci MUX $y = 1$ için $I_1 = 0$ verir; toplam MUX'u bunu seçer, $T = 0$.

Dört durumun dördü de doğruluk tablosunu sağlar. Cebirsel olarak $T = \bar{x}y + x\bar{y} = x \oplus y$ ve $E = \bar{x}\cdot 0 + x y = xy$ olur (python ile dört durum için doğrulandı).

Hoca bu yolun maliyetli olduğunu, çünkü basit kapılar yerine MUX kullanıldığını belirtti; ama yapılabilir olduğunu göstermek için önemlidir. Maliyet kavramına dersin sonunda dönüldü.

## 3. Kod çözücü (decoder)

### 3.1 Tanım

Hoca önce hazır kombinezonsal tümleşik devreler listesini hatırlattı: aritmetik devreler (yarı/tam toplayıcı, yarı/tam çıkarıcı, toplama-çıkarma devresi), seçiciler ve dağıtıcılar. Bu derste kod çözücüler, kodlayıcılar, aritmetik lojik birimler ve yedi parçalı göstergeler görülecek, ardından maliyet kavramı incelenecektir.

Kod çözücü, $n$ bitlik bir sözcüğün kodunu çözüp olası $2^n$ çıkış yolundan yalnız birini aktif hale getiren kombinezonsal devredir. Genel gösterimi $n \times 2^n$ decoder'dır. MUX'tan farklı olarak ayrı bir seçim ucu yoktur; girişin kendisi hangi çıkışın aktif olacağını belirler.

### 3.2 Üç girişli örnek

$n = 3$ için girişler $x$, $y$, $z$ olsun; $x$ en anlamlı bit (MSB), $z$ en anlamsız bit (LSB) olsun. Çıkış sayısı $2^3 = 8$'dir: $D_0 \dots D_7$ (ekrandan, 00:30:00).

- Giriş 000 ise değer 0'dır; yalnız $D_0 = 1$, diğer bütün çıkışlar 0 olur.
- Giriş 001 ise yalnız $D_1 = 1$ olur.
- Giriş 110 ise sayısal değer 6'dır; yalnız $D_6 = 1$, diğer her yerde 0 oluşur (ekrandan, 00:35:00).

### 3.3 Tümleyen çıkışlı decoder

Aynı çalışma mantığının tümleyen çıkışlı (çıkışlarında yuvarlak, yani değil işareti olan) türü de vardır. Bu türde mantık terstir: seçilmemiş bütün çıkışlar 1'de durur, yalnız giriş değerine karşılık gelen çıkış 0 olur. Örneğin 110 girişinde $D_6 = 0$, diğer yedi çıkış 1 olur (ekrandan, 00:35:00).

Hoca lojik devre çizimlerindeki genel kuralı şöyle özetledi:

- Çıkış normal çizilmişse 1 aktif, 0 pasif kabul edilir. Pasif durumda çıkış 0'da durur, aktive edilince 1 olur.
- Çıkış tümleyen olarak çizilmişse 1 pasif, 0 aktif kabul edilir.

Hangisinin kullanılacağı, seçilen ucun bağlandığı devrenin hangi seviyede aktif olduğuna göre belirlenir.

## 4. Kod çözücü ile tam toplayıcı

Kod çözücünün nasıl kullanılabileceğini göstermek için hoca "Tam toplayıcıyı kod çözücü kullanarak tasarlayınız" örneğini verdi (ekrandan, 00:35:00).

Tam toplayıcının üç girişi vardır: elde girişi $E_g$, $a$ ve $b$. Hoca kitaptaki sırayı izleyerek elde girişini en başa (MSB) yazdı. Doğruluk tablosu sekiz satırdır:

| $E_g$ | $a$ | $b$ | $T$ | $E$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 1 | 0 |
| 0 | 1 | 0 | 1 | 0 |
| 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 | 0 |
| 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 0 | 0 | 1 |
| 1 | 1 | 1 | 1 | 1 |

Mintermler (çarpımlar toplamı) cinsinden (ekrandan, 00:40:00):

$$T(E_g, a, b) = \sum(1, 2, 4, 7), \qquad E(E_g, a, b) = \sum(3, 5, 6, 7)$$

Normal çıkışlı bir decoder, ilgili sayı girişe geldiğinde o sayının çıkışında 1 üretir. Bu yüzden her çıkış aslında bir minterm'dir. 3x8'lik bir decoder alınır; girişlerine $E_g$ (MSB), $a$ ve $b$ (LSB) bağlanır. Toplam için $D_1, D_2, D_4, D_7$ çıkışları bir OR kapısına, elde için $D_3, D_5, D_6, D_7$ çıkışları ikinci bir OR kapısına bağlanır. Yani devre bir 3x8 decoder ve iki tane 4 girişli OR kapısından oluşur (ekrandan, 00:40:00). Minterm listeleri python ile doğrulandı.

<!-- BELİRSİZ: Bu bağlantının sözlü anlatımı altyazıda 00:37:58-00:44:08 arasında Whisper halüsinasyonu (art arda sayı sayma) nedeniyle kayıp. Devre ve formüller kareden alındı; aynı aralıkta kodlayıcı konusuna giriş de yapılmış olabilir. -->

> **Ek bilgi (derste anlatılmadı):** $n$ girişli herhangi bir Boolean fonksiyon, $n \times 2^n$ decoder ve fonksiyonun minterm'lerini toplayan bir OR kapısıyla gerçekleştirilebilir. Çıkış sayısı birden çok ise her çıkış için ayrı bir OR kapısı kullanılır ve decoder ortak kalır.

## 5. Kodlayıcı (encoder)

Kodlayıcı, kod çözücünün tersi yönde çalışır: $2^n$ girişi ($I_0 \dots I_{2^n-1}$) vardır ve $n$ bitlik çıkış üretir. Derste dört girişli ($I_3$ MSB, $I_0$ LSB), iki çıkışlı ve ek bir "Ready" (hazır) çıkışlı bir kodlayıcı tablosu kuruldu (ekrandan, 00:45:00 ve 01:00:00):

| $I_3$ | $I_2$ | $I_1$ | $I_0$ | $D_1$ | $D_2$ | Ready |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | φ | φ | 0 |
| 0 | 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 0 | 1 | φ | 0 | 1 | 1 |
| 0 | 1 | φ | φ | 1 | 0 | 1 |
| 1 | φ | φ | φ | 1 | 1 | 1 |

Tablonun okunuşu şöyledir:

- Bütün girişler 0 ise Ready 0'da durur, yani devre "hazırım" demez. Bu yüzden çıkışların ne olduğunun önemi yoktur (φ).
- Yalnız $I_0 = 1$ ise çıkış 00'dır ve Ready 1 olur; 0 numaralı uçta en yüksek değer olduğunu bildirir.
- $I_1 = 1$ ise $I_0$'ın 0 ya da 1 olmasının önemi yoktur (φ); önemli olan en anlamlı 1'in nerede olduğudur. Çıkış 01'dir.
- Aynı mantıkla $I_2$ en anlamlı 1 ise çıkış 10, $I_3$ en anlamlı 1 ise çıkış 11'dir.

Ready çıkışı, gelen girişe göre çıkışta oluşan değerin geçerli olduğunu diğer devrelere haber vermek için kullanılan ek bir bittir. Hoca bu yapının sayı sistemlerinin dönüşümünde en yüksek biti saptamakta kullanıldığını, işletim sistemlerinde de karşılaşılacağını söyledi.

**Soru:** Kodlayıcıdaki çıkışlar tam olarak hangi girişi ($I_0$, $I_1$, $I_2$, $I_3$) gösteriyor? **Cevap:** Çıkışlar, girişte 1 değerine sahip en yüksek anlamlı bitin yerini gösterir.

<!-- BELİRSİZ: Kodlayıcı anlatımının bir kısmı (00:44:09-00:45:57) altyazıda bozuk ve uzun satırlar halinde; çıkış sütunlarının hangisinin MSB olduğu sözlü olarak net değil. Tablo kareden alındı. -->

> **Ek bilgi (derste anlatılmadı):** Bu tür, birden çok giriş aynı anda 1 olduğunda en yüksek anlamlı girişe öncelik verdiği için "öncelikli kodlayıcı" (priority encoder) diye adlandırılır. Ready çıkışı kaynaklarda çoğunlukla "geçerli" (valid, V) çıkışı olarak geçer.

## 6. Aritmetik lojik birim (ALU)

### 6.1 Genel yapı

ALU (Arithmetic Logic Unit), toplama, çıkarma, tümleme, karşılaştırma, öteleme gibi birçok aritmetik ve mantıksal işlemin tek bir kutunun içinde yapılmasını sağlar. Hoca, ALU'ların özellikle mikroişlemcilerin ve yeni nesil mikrodenetleyicilerin içine bu işlemleri hızlı yapabilmek için konulduğunu söyledi.

Genel gösteriminde (ekrandan, 00:55:00):

- $n$ bitlik A girişi ve $n$ bitlik B girişi,
- hangi işlemin yapılacağını söyleyen $m$ bitlik işlem kodu,
- gerekiyorsa elde girişi $E_g$ ve elde çıkışı $E_{\text{ç}}$,
- $n$ bitlik F çıkışı vardır.

Hoca bunu, daha önce yapılan toplama-çıkarma devresine lojik işlemlerin eklenmiş hali gibi düşünmeyi önerdi. Çizimde bir hattın üzerine çizik atıp yanına 4 yazmak, o hattın aslında 4 telden oluştuğunu, yani 4 bit taşıdığını gösterir; örneğin A girişi $a_3, a_2, a_1, a_0$ tellerinden oluşur.

### 6.2 Örnek: 4 bitlik, 4 işlemli ALU

Örnekte istenen özellikler (ekrandan, 00:50:00):

1. 4 bitlik iki giriş: $A = a_3a_2a_1a_0$ ve $B = b_3b_2b_1b_0$ (her ikisinde de 3 numaralı bit MSB).
2. Elde girişi $E_g$ ve elde çıkışı $E_{\text{ç}}$.
3. 4 bitlik sonuç $F = f_3f_2f_1f_0$.
4. İşlem sayısı 4.

Dört işlemi kodlamak için işlem kodunda 2 bit yeterlidir: $m_1$ ve $m_0$. İşlem tablosu (ekrandan, 01:05:00):

| $m_1$ | $m_0$ | İşlem | Açıklama |
|---|---|---|---|
| 0 | 0 | $F = A + B$ | A ve B içerikleri toplanır |
| 0 | 1 | $F = A - B$ | A ve B içerikleri çıkarılır (farkı alınır) |
| 1 | 0 | $F = \bar{B}$ | B'nin tümleyeni çıkışta oluşur |
| 1 | 1 | $F = A$'nın 1 bit sağa ötelenmişi | A'nın içeriği 1 bit sağa ötelenir (right shift) |

### 6.3 Sağa öteleme örneği

$A = 1011$ olsun. 1 bit sağa ötelemede soldan 0 girer, bütün bitler bir sağa kayar ve en sağdaki 1 elde çıkışından çıkar (ekrandan, 01:05:00):

- Verilen: $A = 1011$.
- İşlem: soldan 0 girer, bitler sağa kayar.
- Sonuç: $F = 0101$, $E_{\text{ç}} = 1$.

Başta 0 varmış gibi kabul edilir. Hoca öteleyicinin elde girişini de kullanabileceğini gösterdi: $E_g \to f_3$, $a_3 \to f_2$, $a_2 \to f_1$, $a_1 \to f_0$, $a_0 \to E_{\text{ç}}$ (ekrandan, 01:05:00). Bu durumda soldan giren bit 0 yerine $E_g$ olur.

### 6.4 Blok tasarım

Bütün blokların hazır tümleşik devre olarak bulunduğu varsayılır. Gereken dört blok (ekrandan, 01:05:00):

- 4 bit toplayıcı,
- 4 bit çıkarıcı,
- 4 bit tümleyici,
- 4 bit öteleyici (sola ve sağa öteleyebildiği varsayılır).

Bağlantılar şöyle kurulur:

- Toplayıcıya ve çıkarıcıya hem A hem B (4'er bit) girer.
- Tümleyiciye yalnız B girer; A'yı bağlamaya gerek yoktur. Hoca önce A'yı da çizdi, sonra bu bağlantıyı gereksiz diye sildi.
- Öteleyiciye yalnız A girer.
- Elde girişi $E_g$ toplayıcıda ve çıkarıcıda kullanılır; tümlemede kullanılmaz; öteleyicide istenirse kullanılabilir.

Her bloğun 4 bitlik bir çıkışı vardır. Bu dört çıkıştan işlem koduna göre birini F'ye aktarmak için dört adet 4x1 MUX kullanılır; her MUX F'nin bir bitini seçer ve hepsinin seçim uçlarına $m_1m_0$ bağlanır.

Elde çıkışı toplayıcıdan, çıkarıcıdan ve öteleyicinin sağından çıkan bitten gelebilir; tümleyiciden gelmez. Hoca önce bu elde çıkışlarını bir OR kapısıyla birleştirip genel $E_{\text{ç}}$'yi oluşturdu (ekrandan, 01:20:00).

**Soru:** Girişlerde de MUX kullanıp sayıların toplayıcıya mı çıkarıcıya mı gideceğini seçmemiz gerekmiyor mu? **Cevap:** Hayır. Sayılar bütün bloklara gider ve hepsi aynı anda işlem yapar; istenen sonuç çıkıştaki MUX'larla seçilir.

Aradan sonra hoca bir öğrencinin elde çıkışıyla ilgili önerisine döndü. Elde çıkışlarını OR'lamak sorun yaratabilir: örneğin toplayıcının sonucu seçilmişken öteleyiciden 1 çıkarsa OR kapısı yanlışlıkla 1 verir. Bu yüzden elde çıkışını da $m_1m_0$ ile seçen bir MUX kullanmak daha mantıklıdır. Hoca, kitapta OR'lu gösterimin yer aldığını ama bu önerinin doğru olduğunu söyledi. Bir başka yol olarak, girişlerde 4x1'lik bir MUX yapısıyla A ve B yalnız ilgili bloğa aktarılırsa diğer bloklar sıfır üretir; o zaman çıkışta yalnız basit bir birleştirme yeterli olabilir.

## 7. Yedi parçalı gösterge

### 7.1 LED ve gösterge yapısı

Yedi parçalı gösterge (7-segment display), sonuçları görsel olarak kullanıcıya aktarmak için kullanılan, lojik devre ile LED'in birlikte kullanıldığı bir tümdevredir. Parçalar a (üst), b (sağ üst), c (sağ alt), d (alt), e (sol alt), f (sol üst) ve g (orta) diye adlandırılır; bazen nokta için sekizinci bir LED de bulunur (ekrandan, 01:25:00). Tümdevrenin besleme ($V_{CC}$, +5 V) ve toprak (ground) uçları vardır; diğer uçlara lojik 1 ya da 0 verilerek ilgili LED yakılır.

LED, "Light Emitting Diode" yani ışık yayan diyottur. Anot tarafında yeterli pozitif gerilim oluştuğunda, yani bir eşik değeri aşıldığında üzerinden akım geçer ve ışık yayar.

> **Ders sonrası not:** Hoca eşik gerilimi için 0,7 V gibi bir değer verdi. 0,7 V silisyum diyotlar için tipik değerdir; LED'lerde ileri yön gerilimi renge göre büyük olasılıkla 1,8 V ile 3,3 V arasındadır.

İki yapı vardır (ekrandan, 01:30:00):

- **Ortak anotlu:** Bütün LED'lerin anodu ortak +5 V beslemeye bağlıdır. Bir parçaya 0 verildiğinde (toprağa bağlandığında) akım akar ve o LED yanar.
- **Ortak katotlu:** Bütün LED'lerin katodu ortak toprağa bağlıdır. Bir parçaya 1 verildiğinde o LED yanar.

Örnekler: 0 için f, a, b, c, d, e yanar (g söner). 1 için yalnız b ve c yanar.

**Soru:** Bu LED'lerle animasyonlar da yapılıyor mu? **Cevap:** Evet, yapılıyor; temel kullanım ise devrede bulunan sayısal değerleri kullanıcıya görsel olarak aktarmaktır.

### 7.2 BCD girişli kod çevirici tasarımı

Önce LED tipine karar verilir; örnekte ortak katotlu yapı seçildi, yani 1 verilen LED yanar. 0'dan 9'a kadar on durum kodlanacağı için 4 bitlik giriş gerekir: $X_3$ (MSB), $X_2$, $X_1$, $X_0$. Arada bir "kara kutu" vardır; girişleri $X_3 \dots X_0$, çıkışları a-g'dir ve her çıkış göstergenin ilgili LED'ine bağlanır. Bu kara kutunun içi tasarlanır (ekrandan, 01:30:00).

Hoca tablonun bazı satırlarını doldurdu (ekrandan, 01:35:00):

| Rakam | $X_3X_2X_1X_0$ | a | b | c | d | e | f | g |
|---|---|---|---|---|---|---|---|---|
| 0 | 0000 | 1 | 1 | 1 | 1 | 1 | 1 | 0 |
| 1 | 0001 | 0 | 1 | 1 | 0 | 0 | 0 | 0 |
| 7 | 0111 | 1 | 1 | 1 | 0 | 0 | 0 | 0 |
| 8 | 1000 | 1 | 1 | 1 | 1 | 1 | 1 | 1 |
| 9 | 1001 | 1 | 1 | 1 | 0 | 0 | 1 | 1 |
| 10-15 | 1010-1111 | φ | φ | φ | φ | φ | φ | φ |

Sözlü olarak 3 için a, b, g, c ve d'ye 1 verilmesi gerektiği de söylendi. 9 için hoca d ve e'ye 0, diğerlerine 1 verdi. 1010'dan 1111'e kadar olan girişler BCD'de kullanılmadığı için don't care durumlarıdır.

### 7.3 a çıkışının Karnaugh haritası

a çıkışı için Karnaugh haritası (satırlar $X_3X_2$, sütunlar $X_1X_0$) şöyledir (ekrandan, 01:35:00):

| $X_3X_2$ \\ $X_1X_0$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | 1 | 0 | 1 | 1 |
| 01 | 0 | 1 | 1 | 0 |
| 11 | φ | φ | φ | φ |
| 10 | 1 | 1 | φ | φ |

Gruplama adımları:

- Alttaki iki satır (11 ve 10) birlikte sekizli bir komşuluk oluşturur: $X_3$.
- Dört köşe birlikte alınır: $\bar{X_2}\,\bar{X_0}$.
- Ortadaki 1'ler ($X_2 = 1$, $X_0 = 1$ olan hücreler): $X_2X_0$.
- 0011 hücresindeki 1'i kapsamak için iki seçenek vardır; hoca $X_1X_0$ grubunu seçti.

Sonuç:

$$a = X_3 + \bar{X_2}\,\bar{X_0} + X_2X_0 + X_1X_0$$

$\bar{X_2}\,\bar{X_0} + X_2X_0$ terimi $X_2$ ve $X_0$'ın XNOR'udur. Devre: $X_2$ ve $X_0$ bir XNOR kapısına, $X_1$ ve $X_0$ bir AND kapısına girer; bu iki çıkış ve $X_3$ bir OR kapısında toplanır. Bu ifade 0-9 arasında 0, 2, 3, 5, 7, 8, 9 için 1 verir (python ile doğrulandı); haritada 6'nın a hücresi boş bırakıldığı için 6 bu tasarımda a parçası olmadan gösterilir.

Kara kutunun tamamı için aynı işlem b, c, d, e, f ve g çıkışları için de yapılır. Ardından girişlere sayılar uygulanarak doğru LED'lerin yanıp yanmadığı kontrol edilir.

Normalde bu kod çevirici hazır olarak bulunur: 7447 tümdevresinin çıkışları dirençler üzerinden göstergenin a-g uçlarına bağlanır, besleme ve toprak bağlanınca girişe uygulanan BCD değere göre ilgili LED'ler yanar.

> **Ek bilgi (derste anlatılmadı):** 7447, ortak anotlu göstergeleri süren ve aktif-düşük çıkışlı bir BCD-7 parça kod çözücü/sürücüdür; ortak katotlu göstergeler için 7448 gibi aktif-yüksek çıkışlı karşılıkları kullanılır. 7447'nin standart karakterlerinde 6, üst parça (a) olmadan; 9 ise alt parça (d) olmadan gösterilir. Bu, derste 6 ve 9 için yapılan seçimlerle uyumludur.

## 8. Çıkışların birbirine bağlanması: tri-state tamponlar ve açık kolektör

### 8.1 Neden çıkışlar birleştirilmez?

Bir projede kapılar, MUX'lar, saklayıcılar, bellekler gibi birbirine bağlı birçok yapı bulunur. Ama aksi söylenmedikçe lojik birimlerin çıkışları birbirine bağlanmaz. Örneğin bir OR kapısının çıkışı ile bir MUX'un çıkışı aynı noktaya bağlanıp başka bir devrenin girişine verilirse ve biri 1, diğeri 0 üretirse o noktada 1 mi 0 mı oluşacağı belli olmaz; orada hem 1 hem 0 bağlıdır ve kararsız bir durum oluşur (ekrandan, 01:40:00). Hoca bunu totem pole çıkışlarda oluşan belirsizlik durumu olarak adlandırdı. Elektriksel devre gibi düşünüldüğünde çıkışların bağlantısının tam olarak net olması gerekir.

### 8.2 Ortak hat ve üç durumlu tamponlar

Bazen birden fazla devrenin çıkışı ortak bir hatta verilmek istenir. Bunun için her devrenin bir "seç" ucu olmalıdır: hattı 1 numaralı kutu kullanacaksa onun seçi 1, diğerlerininki 0 yapılır; 2 numaralı kutu kullanacaksa tersi yapılır (ekrandan, 01:45:00). Buna ortak hat kullanımı denir ve bunu sağlamak için üç durumlu (tri-state) tamponlar (buffer) kullanılır.

Tamponda giriş normalde aynen çıkışa aktarılır, ama bir de çıkış izni ucu vardır. İki türü vardır (ekrandan, 01:45:00):

**(1) Çıkış izni 0'da aktif** (izin ucunda değil işareti var):

| Çıkış izni | Giriş | Çıkış |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | HE |
| 1 | 1 | HE |

**(2) Çıkış izni 1'de aktif:**

| Çıkış izni | Giriş | Çıkış |
|---|---|---|
| 0 | 0 | HE |
| 0 | 1 | HE |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

HE, yüksek empedans (high impedance) demektir. Devrenin girişi ile çıkışı arasına çok yüksek bir direnç konmuş gibidir; giriş çıkışa aktarılmaz. Hoca bunu hava örneğiyle anlattı: bir telin ucu havadaysa, hava iletken olmadığı (direnci çok yüksek olduğu) için elektrik geçmez. Yüksek empedans, bir bakıma devreyi o noktadan koparmak, teli kesmek gibidir; hatta ne 0 ne 1 gider.

### 8.3 Açık kolektörlü çıkışlar

Ortak hatta çıkmanın ikinci yolu açık kolektörlü yapılardır; bunun ayrıntısı için transistör bilgisi gerekir. Hoca $x_1, x_2, x_3$ çıkışlarının ortak bir hatta bağlandığı ve hattın bir direnç (empedans) üzerinden +5 V'a bağlandığı bir yapı anlattı. Hat boşta kalmamalıdır; direnç üzerinden +5 V'a bağlandığında hat varsayılan olarak 1'de durur ve çıkışlardan biri hattı 0'a çektiğinde 0 olur.

<!-- BELİRSİZ: Açık kolektör anlatımı altyazıda dağınık (01:45:06-01:46:43); hangi giriş durumlarında hattın 0 ya da 1 olduğu net anlaşılmıyor ve bu bölümün karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** Açık kolektörlü çıkışlar ortak bir çekme (pull-up) direnciyle +5 V'a bağlandığında hat ancak bütün çıkışlar 1 iken 1 olur; herhangi biri 0 verirse hat 0'a çekilir. Bu bağlantıya "kablolu VE" (wired-AND) denir.

## 9. Maliyet faktörü ve karmaşıklık hesabı

### 9.1 Maliyet ve çalışma hızı

Bölüm 8'e geçildi. Bir sayısal sistem tasarlanırken en önemli iki kavram maliyet ve çalışma hızıdır (ekrandan, 01:50:00).

- **Maliyet:** Tasarım için geçen süre ve üretim maliyetlerinden oluşur. Üretim maliyetini düşürmek için eleman karmaşıklığı olabildiğince azaltılmalıdır: daha az sayıda eleman ya da benzer türde elemanlar kullanmak maliyeti düşürür.
- **Çalışma hızı:** Örneğin bir sinyal önce bir değil kapısından, sonra bir MUX'tan, sonra bir kapıdan geçiyorsa her katmanda bir gecikme yaşanır (ekrandan, 01:50:00). Gerçek zamanlı verilen $x$ girişinin çıkışta $y$'ye ulaşması için her katman gecikme ekler. Bu yüzden hız belirlenirken katmansal yapı ve giriş-çıkış arasındaki gecikme süreleri hesaba katılır.

Bunları azaltmak için devrenin karmaşıklık hesabı iyi yapılmalıdır. Karmaşıklık iki türlüdür:

- Eleman karmaşıklığı (component complexity),
- Zaman karmaşıklığı (time complexity).

### 9.2 Algoritma analizine benzetme

Hoca bunu algoritma analizindeki karmaşıklığa benzetti. Örneğin 10, 1, 2, 3, 5, 7 gibi bir dizi 1, 2, 3, 5, 7, 10 şeklinde sıralanacaksa birçok sıralama algoritması vardır. Bir tanesi her seferinde diziyi baştan sona tarayıp en küçüğü bulur ve sıradaki yere yerleştirir; $n$ elemanlı dizide bu yaklaşık $n^2$ işlem demektir. Başka algoritmalar diziyi ikiye böler, bir pivot belirleyip onun sağına ve soluna göre farklı stratejilerle sıralar. Bu algoritmaların zaman karmaşıklığı, dizinin uzunluğuna bağlı olarak $O(n^2)$ gibi gösterimlerle ifade edilir. Lojik devrelerde de bit sayısı ve diğer parametrelere bağlı benzer bir hesap yapılır.

### 9.3 Eleman karmaşıklığının parametreleri

- **Tümdevre sayısı:** Her tümdevre ek bir besleme ve toprak bağlantısı gerektirir; bunlar maliyet ve güç hesabında hesaba katılmalıdır. Örneğin bir tümdevrenin içinde kullanılmayan bir NOR kapısı boşta kalmışken ayrıca bir NOT tümdevresi eklemek yerine o boştaki kapı kullanılmalıdır (NOR ile değil işlemi yapılabildiği hatırlatıldı). Tümdevre sayısının artması güç harcamasını da etkiler. Bağlantı yolu az olduğunda baskılı devre kartı çizimi kolaylaşır.
- **Farklı türdeki tümdevre sayısı:** Bu da olabildiğince azaltılmalıdır.
- **Tümdevre uç sayısı:** Uç sayısı fazla olan tümdevreleri üretmek daha pahalıdır ve tümdevreler arası bağlantıyı karmaşıklaştırır.
- **Çalışma hızı:** Tümdevre kendisinden beklenen hızı en kötü durumda da sağlamalıdır. Arka arkaya eklenen yapılarda zaman analizi yapılıp girişten çıkışa geçiş için gereken en kısa süre belirlenmelidir.
- **Çıkış uçlarının yüklenme kapasitesi:** Bir çıkış ucuna ancak belli sayıda giriş ucu bağlanabilir. Bir çıkıştan alınan lojik 1 (5 V) birçok kara kutuya verildikçe her bağlantıdan akım çekilir ve gerilim düşer. Kapılar sonuçta transistörlü yapılardır; 5 V vermek istediğiniz kadar çıkışı besleyebileceğiniz anlamına gelmez. Hoca bunu bir şarj cihazıyla istediğiniz sayıda cihazı ya da bir bilgisayarı besleyememeye benzetti: belli bir noktadan sonra akım yetmez.

### 9.4 Büyük O gösterimi

Eleman ve zaman karmaşıklığında da algoritma analizindeki gibi büyük O gösterimi kullanılır. Örneğin karmaşıklık $O(n^2)$ ise $n$ arttıkça gereksinim karesel artar (ekrandan, 01:55:00). Bit sayısı 8'den 16'ya çıkarıldığında bit sayısı yalnız iki katına çıkar ama gereksinim çok daha hızlı büyüyebilir. Bu yüzden $n$'e bağlı karmaşıklık değerleri devrenin hızını belirleyen önemli bir kavramdır.

> **Ders sonrası not:** Hoca 8 bit için 64, 16 bit için 65536 değerini verdi. $O(n^2)$ için 8 bitte $8^2 = 64$, 16 bitte $16^2 = 256$ olur. 65536 ise $2^{16}$'dır ve üstel ($O(2^n)$) büyümeye karşılık gelir (python ile kontrol edildi).

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): 3 tane 2x1 MUX kullanarak yarı toplayıcıyı gerçekleştiriniz. Girişlere $x$, $y$, lojik 0 ve lojik 1 verilebilir.

> **Çözüm (derste verildi):** MUX1: $I_0 = 1$, $I_1 = 0$, $S = y$ → çıkış $\bar{y}$. MUX2: $I_0 = y$, $I_1 = \bar{y}$, $S = x$ → $T = \bar{x}y + x\bar{y} = x \oplus y$. MUX3: $I_0 = 0$, $I_1 = y$, $S = x$ → $E = xy$. Dört giriş durumu için kontrol: 00 → $T{=}0, E{=}0$; 01 → $1, 0$; 10 → $1, 0$; 11 → $0, 1$.

**Soru 2** (ekrandan, 00:35:00): Tam toplayıcıyı kod çözücü kullanarak tasarlayınız.

> **Çözüm (derste verildi):** $T(E_g,a,b) = \sum(1,2,4,7)$, $E(E_g,a,b) = \sum(3,5,6,7)$. Girişleri $E_g$ (MSB), $a$, $b$ (LSB) olan normal çıkışlı 3x8 decoder kullanılır; $D_1, D_2, D_4, D_7$ bir 4 girişli OR'a ($T$), $D_3, D_5, D_6, D_7$ ikinci bir 4 girişli OR'a ($E$) bağlanır (ekrandan, 00:40:00).

**Soru 3** (ekrandan, 00:50:00): 4 bitlik iki girişi (A, B), elde girişi ve elde çıkışı, 4 bitlik F sonucu olan ve $m_1m_0$ ile 4 işlem ($A+B$, $A-B$, $\bar{B}$, A'yı 1 bit sağa öteleme) yapan bir ALU tasarlayınız.

> **Çözüm (derste verildi):** 4 bit toplayıcı ve 4 bit çıkarıcıya A, B ve $E_g$; 4 bit tümleyiciye yalnız B; 4 bit öteleyiciye yalnız A bağlanır. Dört bloğun 4 bitlik çıkışları, seçim uçları $m_1m_0$ olan dört adet 4x1 MUX ile F'ye aktarılır. Elde çıkışı toplayıcı, çıkarıcı ve öteleyiciden gelir; derste bunlar OR ile birleştirildi, $m_1m_0$ ile seçen bir MUX kullanmanın daha doğru olduğu kabul edildi. Örnek: $A = 1011$ sağa ötelenince $F = 0101$, $E_{\text{ç}} = 1$.

**Soru 4** (derste sözlü, 01:31:41 ve ekrandan, 01:35:00): Ortak katotlu yedi parçalı gösterge için BCD girişten a çıkışının fonksiyonunu bulunuz (hocanın tablosuyla: a, 0, 2, 3, 5, 7, 8, 9'da 1; 10-15 don't care).

> **Çözüm (derste verildi):** Karnaugh haritasından $a = X_3 + \bar{X_2}\,\bar{X_0} + X_2X_0 + X_1X_0$. İkinci ve üçüncü terimler $X_2$ ile $X_0$'ın XNOR'udur; devre bir XNOR, bir AND ve bir OR kapısıyla kurulur.

## Dersin Toparlaması

Bu derste hazır kombinezonsal tümleşik devrelerin incelenmesi tamamlandı. MUX tekrarının ardından üç adet 2x1 MUX ile yarı toplayıcı kurularak hazır blokların herhangi bir fonksiyonu gerçekleştirmek için nasıl kullanılabileceği gösterildi. Kod çözücünün $n$ girişten $2^n$ çıkıştan birini aktif yaptığı, normal ve tümleyen çıkışlı türleri anlatıldı ve bir decoder ile iki OR kapısından tam toplayıcı kuruldu. Ters yönde çalışan kodlayıcıda, en anlamlı 1'in konumunu veren ve Ready çıkışıyla geçerliliği bildiren öncelikli yapı incelendi.

Ardından toplayıcı, çıkarıcı, tümleyici ve öteleyici bloklarının çıkışlarını işlem koduyla MUX'lardan seçen 4 bitlik bir ALU tasarlandı. Yedi parçalı göstergede ortak anot ve ortak katot yapıları, BCD girişli kod çeviricinin doğruluk tablosu ve a çıkışının Karnaugh haritasıyla sadeleştirilmesi gösterildi. Lojik çıkışların doğrudan birleştirilmemesi gerektiği, ortak hat için üç durumlu tamponların ve açık kolektörlü çıkışların kullanıldığı anlatıldı. Son olarak tasarımın maliyet ve hız açısından değerlendirilmesi, eleman ve zaman karmaşıklığı, yüklenme kapasitesi ve büyük O gösterimi ele alındı. Programlanabilir kombinezonsal devreler (PAL, PLA) bu derste anlatılmadı; bir sonraki derste ardışıl devrelerin temellerine geçileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
