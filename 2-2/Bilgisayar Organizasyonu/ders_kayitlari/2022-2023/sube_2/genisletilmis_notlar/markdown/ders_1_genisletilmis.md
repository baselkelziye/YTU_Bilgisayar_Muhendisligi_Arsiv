# Ders 1 Genişletilmiş Notu: Bilgisayar Donanımına Giriş, Lojik Kapılar, Minterm ve Maxterm, Karnaugh Haritası, Sayı Gösterimleri, Multiplexer ve Decoder

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Konu Akışı
- 2. Temel Lojik Kapılar
- 3. Tam (Complete) Kapı Kümeleri ve Yalnız NAND ile Tasarım
- 4. Lojik Fonksiyonların İfade Biçimleri
- 5. Çoğunluk (Majority) Fonksiyonu: Minterm ve Maxterm
- 6. Boole Cebri, De Morgan ve NAND Dönüşümleri
- 7. Karnaugh Haritası ile İndirgeme
- 8. Sayı Gösterimleri: 1'e ve 2'ye Tümleyen
- 9. Don't Care Durumları
- 10. Karnaugh Haritasında XOR
- 11. Multiplexer (MUX)
- 12. Decoder
- Örnek Sorular

## 1. Dersin Kapsamı ve Konu Akışı

Dersin ilk bölümünde hoca, dersin nereden başlayıp nereye gideceğini haftalık plan üzerinden anlattı. İlk haftalar Lojik Devreler dersinin tekrarıdır: kapılar, kapıların birbiri cinsinden ifade edilmesi, minterm ve maxterm. Ardından bu kapılar kullanılarak bir saklayıcı (hafıza) biriminin nasıl elde edileceği görülür: D flip-flop ve diğer flip-flop türleri, kombinasyonel ve ardışıl devre mantığı, bunlarla sayıcı ve saklayıcı gerçekleme.

Ekrandaki haftalık plandaki konu başlıkları şunlardır (ekrandan, 00:10:00):

- Bilgisayar donanımına giriş
- Kombinasyonel ve ardışıl lojik devreler
- Saklayıcı ve sayıcılar, programlanabilir yapılar (PLD, PLA, PAL)
- Bellek birimleri (RAM, ROM)
- Saklayıcı transfer işlemleri ve ortak veri yolu oluşturma
- Komut yapısı ve adresleme yöntemleri
- Merkezi işlem birimi tasarımı
- Merkezi işlem birimi tasarımı ve pipeline ile veri işleme
- Giriş/çıkış birimleri ve haberleşme
- Ön bellek yapısı, eşleme (map) teknikleri
- Sanal bellek yapısı ve sayfa tabloları

Programlanabilir yapılar konusunda kapılarla çeşitli fonksiyonel devrelerin gerçeklenip ürün olarak kullanılması ele alınır; bu yapıların bugünkü en gelişmiş hali FPGA'dır. Bellek birimleri, ilk haftalarda kurulan kapı ve flip-flop yapılarıyla oluşturulur. Sonra bir saklayıcıdan diğerine hangi lojik birimlerle işlem yapılabileceği görülür ve bu birikim bir merkezi işlem biriminin, yani komutları çalıştıran yapının tasarımına götürür. Derste tek çevrimli (single cycle) bir işlemci mimarisi görülecektir. Son haftalarda giriş/çıkış birimleri, işlemcilerde L1 ve L2 cache diye bilinen ön bellek yapısı, bu yapıdaki eşleme teknikleri ve sayfa tabloları işlenir; bu bilgiler İşletim Sistemleri dersinde de kullanılır.

Referans kitap M. M. Mano ve C. R. Kime'nin *Logic and Computer Design Fundamentals* kitabının 5. baskısıdır (2015) (ekrandan, 00:10:00). Ders slaytları çoğunlukla bu kitabın bölümlerinden ve şekillerinden alınmıştır.

Bir öğrenci dersin sonunda küçük çaplı bir RAM ya da işlemci tasarımı yapabilmeyi beklediğini söyledi; hoca dersin kısmen tam olarak bu yöne gideceğini belirtti.

## 2. Temel Lojik Kapılar

Bir dijital tasarım, yani herhangi bir işlemi çalıştıracak bir işlem birimi, kapılarla ifade edilip tasarlanabilir. Gösterimler şöyledir: $X \cdot Y$ ya da $XY$ AND, $X + Y$ OR, üzerine konan tırnak ($X'$) değil (NOT) anlamına gelir. NAND "NOT AND", NOR "NOT OR" demektir; sembolde AND ya da OR kapısının ucuna küçük bir yuvarlak eklenir. XOR (exclusive OR) OR gibi çizilir ama girişte ikinci bir eğri vardır; çıkışı $XY' + X'Y$'dir. Buradaki $X$ ve $Y$ birer bitlik girişlerdir.

Ekrandaki doğruluk tabloları (ekrandan, 00:25:00):

| A | B | AND | OR | NAND | NOR | XOR |
|---|---|-----|----|------|-----|-----|
| 0 | 0 | 0 | 0 | 1 | 1 | 0 |
| 0 | 1 | 0 | 1 | 1 | 0 | 1 |
| 1 | 0 | 0 | 1 | 1 | 0 | 1 |
| 1 | 1 | 1 | 1 | 0 | 0 | 0 |

NOT kapısı için $A = 0 \Rightarrow F = 1$, $A = 1 \Rightarrow F = 0$.

Karıştırılabilecek olanlar NAND, NOR ve XOR'dur. NAND için önce AND'i düşünüp tersini almak yeterlidir: 0 ile 0 verildiğinde AND 0 verir, NAND 1 verir; 0 ile 1 verildiğinde AND 0 verir, NAND yine 1 verir. NOR da benzer şekilde OR'un tersidir. XOR ise girişler aynıyken 0, farklıyken 1 üretir.

Sayısal tasarımda NAND ve NOR kapıları öne çıkmıştır, çünkü bunlarla yapılan tasarımlar çoğunlukla AND ve OR ile yapılan tasarımlardan daha az transistör gerektirir. Bu da "diğer kapılar bunlar cinsinden gerçeklenebilir mi?" sorusunu doğurur (Bölüm 3).

> **Hocanın vurgusu:** Sınavlarda çizim de isteniyor. Çiziminize güvenmiyorsanız kapının üstüne adını (AND, NAND, NOR) yazın. Bazen tasarım doğru düşünülmüştür ama çizim bunu yansıtmaz.

### 2.1 Kapı gecikmesi

Hoca kapı gecikmesini sordu. Bir öğrenci kapının içindeki transistör sayısına bağlı bir gecikme oluştuğunu söyledi. Hoca, hangi sayısal tasarım kullanılırsa kullanılsın giriş ile çıkış arasında çok küçük de olsa mutlaka bir gecikme olacağını, bunun anahtarlama işleminden kaynaklandığını ve buna kapı gecikmesi dendiğini belirtti.

## 3. Tam (Complete) Kapı Kümeleri ve Yalnız NAND ile Tasarım

Ekrandaki tanımlar şöyledir (ekrandan, 00:30:00): bir kapı kümesi, herhangi bir lojik fonksiyon yalnız o kümedeki kapı türleriyle gerçeklenebiliyorsa tamdır (complete). Gereksiz (redundant) elemanı olmayan tam kümeye minimal tam küme denir. Örnek tam kümeler: {AND, OR, NOT} (minimal değil), {AND, NOT}, {OR, NOT}, {NAND}, {NOR}.

Hoca bunu lineer cebirdeki lineer bağımsızlık mantığına benzetti: kümedeki bir eleman diğerleri cinsinden ifade edilebiliyorsa küme minimal değildir.

### 3.1 AND'i OR ve NOT ile yazmak

**Soru:** AND, OR ya da NOT cinsinden (ya da ikisi birlikte) ifade edilebilir mi? **Cevap:** Bir öğrenci De Morgan kuralını önerdi. $AB = (A' + B')'$ yazılabilir. Devre olarak $A$ ve $B$ birer NOT kapısından geçirilir, bu iki çıkış bir OR'a girer, OR'un çıkışı yeniden bir NOT'tan geçirilir. Böylece AND, OR ve NOT ile gerçeklenmiş olur; bu yüzden {AND, OR, NOT} minimal değildir.

De Morgan kuralları:

$$(A + B)' = A' \cdot B', \qquad (A \cdot B)' = A' + B'$$

### 3.2 OR'u AND ve NOT ile yazmak

{AND, NOT} kümesinde AND ile NOT birbirinden elde edilemez ama OR elde edilir. Bir öğrencinin önerdiği gibi aynı mantıkla:

$$A + B = (A' \cdot B')'$$

NAND ve NOR ise tek başına her türlü kapıyı ifade edebilir. Tasarımların bu kapılara kaymasının bir nedeni de budur.

### 3.3 Yalnız NAND ile NOT

**Soru:** Yalnız NAND kullanarak NOT kapısı nasıl yapılır? **Cevap:** Bir öğrenci, girişin NAND'in iki ucuna birden bağlanmasını önerdi. Hoca bunu doğruladı: $A = 0$ ise iki giriş de 0 olur, çıkış 1'dir; $A = 1$ ise iki giriş de 1 olur, çıkış 0'dır. Yani $(A \cdot A)' = A'$.

### 3.4 Yalnız NAND ile AND

**Soru:** Yalnız NAND ile AND nasıl yapılır? **Cevap:** Bir öğrenci iki NAND ile çözülebileceğini söyledi. İlk NAND'in çıkışı $(XY)'$'dir; istenen ise $XY$'dir. Bu yüzden arkasına bir NOT gerekir; NOT da yine iki girişi birleştirilmiş bir NAND ile yapılır. Sonuç $((XY)')' = XY$. Hoca, bunun doğruluk tablosuyla kontrol edilmesini önerdi: 0, 0 girişinde ilk NAND 1 verir, ikinci NAND (NOT gibi) bunu 0 yapar; AND tablosunun ilk satırı sağlanır. Diğer satırlar da aynı şekilde kontrol edilebilir.

### 3.5 Yalnız NAND ile OR

Hoca bunu tersten düşünerek çözdü. Son kapı bir NAND ise ve çıkışın $X + Y$ olması isteniyorsa, De Morgan ile

$$X + Y = (X' \cdot Y')'$$

olduğundan son NAND'in girişleri $X'$ ve $Y'$ olmalıdır. Bunlar da iki girişi birleştirilmiş birer NAND ile elde edilir. Toplam 3 NAND kullanılır. Hoca farklı alternatiflerin de türetilebileceğini, bunun tek yol olmadığını belirtti.

## 4. Lojik Fonksiyonların İfade Biçimleri

Bir lojik fonksiyon girdileri (A, B, C gibi) alıp bir ya da birden fazla çıkış (F1, F2 gibi) üreten, içinde kapılar bulunan bir yapıdır. Ekrandaki slayta göre lojik fonksiyonlar birkaç biçimde ifade edilebilir (ekrandan, 00:40:00):

- Doğruluk tablosu (truth table)
- Lojik ifadeler (logical expressions)
- Grafik biçim (graphical form)
- HDL kodu

Klasik tasarım akışı şöyledir. Önce bütün giriş kombinasyonları için çıkışın ne olacağı yazılarak doğruluk tablosu oluşturulur. Sonra bu tablo lojik ifadeye çevrilir, örneğin $F_1 = A'B'C' + \ldots$; bu, çıkışın girişler cinsinden ifadesidir. Bu ifade çizilerek grafik biçime getirilebilir: $A$, $B$, $C$ birer NOT kapısından geçirilip bir AND kapısına sokulur ve çıkış $F_1$ olur. Aynı şey HDL (donanım tanımlama dili) koduyla da yazılabilir; bu kod derlendiğinde sayısal tasarımın altındaki ilgili kapıların hangilerinin etkin olacağını belirler.

### 4.1 Kaç farklı fonksiyon yazılabilir?

**Soru:** Üç değişkenle kaç farklı lojik fonksiyon yazılabilir? **Cevap:** 256. Üç değişkenli doğruluk tablosu $2^3 = 8$ satırdır, her satırın çıkışı 0 ya da 1 olabileceğinden toplam

$$2^{2^3} = 2^8 = 256$$

farklı fonksiyon vardır.

> **Hocanın vurgusu:** Bu, hocanın sorduğu sorulardan biridir.

## 5. Çoğunluk (Majority) Fonksiyonu: Minterm ve Maxterm

Çoğunluk fonksiyonu üç girişlidir; girişlerin çoğunluğu 1 ise çıkış 1, aksi halde 0'dır (ekrandan, 00:40:00). Doğruluk tablosu, sağdaki giriş en sık değişecek şekilde (0, 1, 0, 1, ...) bütün kombinasyonlar yazılarak kurulur:

| a | b | c | M |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 0 |
| 0 | 1 | 0 | 0 |
| 0 | 1 | 1 | 1 |
| 1 | 0 | 0 | 0 |
| 1 | 0 | 1 | 1 |
| 1 | 1 | 0 | 1 |
| 1 | 1 | 1 | 1 |

İki giriş 0, biri 1 ise çıkış 0'dır; 1'in hangi konumda olduğu önemli değildir.

### 5.1 Minterm biçimi (çarpımların toplamı)

Minterm, satırdaki değerleri 1'e tamamlayacak şekilde yazılan çarpım terimidir: değişken 0 ise tümleyeni, 1 ise kendisi yazılır. Sıfırıncı satır $a=0, b=0, c=0$ olduğu için $m_0 = a'b'c'$'dir. Fonksiyon

$$M = \sum_{i} m_i \cdot M(i)$$

şeklinde, her minterm o satırın çıkışıyla çarpılıp toplanarak yazılır. Tahtadaki satırlar (ekrandan, 00:50:00):

```text
m0 = a'.b'.c'  x 0
m1 = a'.b'.c   x 0
m2 = a'.b.c'   x 0
m3 = a'.b.c    x 1
m4 = a.b'.c'   x 0
m5 = a.b'.c    x 1
m6 = a.b.c'    x 1
m7 = a.b.c     x 1
```

0 ile çarpılan terimler düşer, yalnız çıkışı 1 olan satırlar kalır:

$$M = m_3 M(3) + m_5 M(5) + m_6 M(6) + m_7 M(7) = a'bc + ab'c + abc' + abc$$

> **Hocanın vurgusu:** Minterm ile çalışırken doğrudan çıkışı 1 olan satırlara bakıp yalnız onların mintermlerini toplamak pratik bir kolaylık sağlar.

Bu ifade kapılarla doğrudan gerçeklenebilir: örneğin ilk terim için $a$'nın değili alınır, $b$ ve $c$ ile birlikte bir AND'e verilir; dört terim ayrı ayrı elde edilip bir OR ile toplanır.

### 5.2 Maxterm biçimi (toplamların çarpımı)

Maxterm, satırdaki değerlerin toplamını 0 yapacak şekilde yazılan toplam terimidir: değişken 0 ise kendisi, 1 ise tümleyeni yazılır. Fonksiyon

$$M = \prod_{i=0}^{7} \big(M_i + M(i)\big)$$

şeklinde yazılır (ekrandan, 00:55:00). Sıfırıncı satır için $(a + b + c + 0)$, birinci satır için $(a + b + c' + 0)$, yedinci satır için $(a' + b' + c' + 1)$ gelir.

**Soru:** Pratik çözüm için hangi satırlar dikkate alınmalı? **Cevap:** Bir öğrencinin dediği gibi çıkışı 0 olan satırlar. Çıkışı 1 olan satırın terimi 1 ile toplandığı için 1 olur ve çarpımı etkilemez. Böylece yalnız 0, 1, 2 ve 4. satırlar kalır:

$$M = (a + b + c)(a + b + c')(a + b' + c)(a' + b + c)$$

> **Ders sonrası not:** Hoca son terimi gösterirken "beşinci satır" dedi; $a' + b + c$ terimi $a=1, b=0, c=0$ satırına, yani sıfırdan sayıldığında 4. satıra aittir.

Bu biçim de devreye dökülebilir: her parantez bir OR kapısıyla elde edilir, hepsi bir AND'e verilir.

**Soru:** Bir öğrenci, sadeleştirmede XOR kullanıldığını ve sıfırların sayısının çift ya da tek olmasıyla ilgili bir kural olduğunu hatırladığını söyledi. **Cevap:** Hoca, minterm ve maxterm ifadelerinin doğruluk tablosundan doğrudan elde edildiğini ve burada henüz sadeleştirme yapılmadığını belirtti; sadeleştirme Karnaugh haritasında yapılacak ve soru orada ele alınacaktı (Bölüm 10).

### 5.3 Lojik çıkarımla indirgenmiş biçim

Slayttaki çözüm doğrudan lojik çıkarımla yapılmıştır: çıkış hangi durumlarda 1 oluyor? $B$ ve $C$ birlikte 1 ise, $A$ ve $C$ birlikte 1 ise, $A$ ve $B$ birlikte 1 ise. Üçü birlikte 1 olduğu durum zaten bu terimlerin içinde kaldığı için ayrıca yazılmaz:

$$M = AB + BC + AC$$

Hoca, basit fonksiyonlarda bu tür kendi mantığınızı yürüterek çıkarım yapabileceğinizi, bunun minterm ifadesiyle aynı sonuca daha basit biçimde ulaştığını belirtti.

## 6. Boole Cebri, De Morgan ve NAND Dönüşümleri

AND ve OR, çarpma ve toplama gibi davranır ve onların özelliklerini taşır. Ekrandaki Boole eşitlikleri (ekrandan, 01:00:00):

| Ad | AND biçimi | OR biçimi |
|----|-----------|-----------|
| Etkisiz eleman (Identity) | $x \cdot 1 = x$ | $x + 0 = x$ |
| Tümleyen (Complement) | $x \cdot x' = 0$ | $x + x' = 1$ |
| Değişme (Commutative) | $x \cdot y = y \cdot x$ | $x + y = y + x$ |
| Dağılma (Distribution) | $x(y + z) = xy + xz$ | $x + yz = (x + y)(x + z)$ |
| Tek kuvvet (Idempotent) | $x \cdot x = x$ | $x + x = x$ |
| Yutan eleman (Null) | $x \cdot 0 = 0$ | $x + 1 = 1$ |

Hoca bu temel özelliklerin bilinmesinin beklendiğini, üzerinde ayrıca durmayacağını belirtti. Altı çizilmesi gereken formül De Morgan'dır: parantezin dışından değil alınıyorsa, içerideki bütün elemanların değili alınır ve işlem AND ise OR'a, OR ise AND'e döner.

### 6.1 $AB + CD$'yi yalnız NAND ile gerçekleme

Normalde $AB + CD$ iki AND ve bir OR ile yapılır. Yalnız NAND ile yapmak için yine tersten gidilir. Son kapı bir NAND olacaktır ve çıkışı

$$AB + CD = \big((AB + CD)'\big)' = \big((AB)' \cdot (CD)'\big)'$$

olarak yazılabilir. Demek ki son NAND'in girişleri $(AB)'$ ve $(CD)'$ olmalıdır. Doğrulama: bu iki giriş NAND'e girdiğinde önce AND'lenir, sonra değili alınır; De Morgan ile açıldığında $AB + CD$ elde edilir. $(AB)'$ girişleri $A$ ve $B$ olan bir NAND'den, $(CD)'$ girişleri $C$ ve $D$ olan bir NAND'den gelir. Böylece üç NAND'li iki seviyeli bir devre ortaya çıkar.

### 6.2 Çoğunluk fonksiyonunu yalnız NAND ile gerçekleme

Slayttaki devrede $A, B$; $B, C$ ve $A, C$ çiftleri üç ayrı iki girişli NAND'e girer ve $(AB)'$, $(BC)'$, $(AC)'$ üretilir. Bunlar üç girişli bir NAND'e verilir (ekrandan, 01:05:00):

$$F = \big((AB)' \cdot (BC)' \cdot (AC)'\big)'$$

Hoca bunu önce uzun yoldan açmaya başladı; bir öğrenci dıştaki değilin içerideki değilleri götüreceğini hatırlattı. Dıştaki değil De Morgan ile içeri dağıtıldığında AND'ler OR'a döner ve doğrudan

$$F = AB + BC + AC$$

bulunur. Hoca, bu kadar uğraşın her şeyi NAND ile göstermeye çalışmaktan kaynaklandığını, işin biraz bulmaca çözmeye benzediğini söyledi.

**Soru:** Bir öğrenci aynı devrenin üç girişli NAND yerine yalnız iki girişli NAND'lerle nasıl yapılacağını sordu. **Cevap:** Hoca, son çıkışın tek bir kapıdan geleceğini ve önüne iki kapı koyarak tersten gidilmesi gerektiğini söyledi ama derste bir çözüm vermedi; daha sonra dönüş yapacağını belirtti.

<!-- BELİRSİZ: İki girişli NAND'lerle çoğunluk fonksiyonu sorusunun çözümü derste verilmedi; Örnek Sorular'da çözüm derste verilmedi diye eklendi. -->

## 7. Karnaugh Haritası ile İndirgeme

Doğruluk tablosundan minterm ya da maxterm ile yazılan ifadeler hiçbir sadeleştirme yapmaz. Daha az kapı kullanmak istendiğinde indirgenmiş fonksiyonlara ihtiyaç vardır. Bunun yollarından biri Karnaugh haritasıdır.

### 7.1 Üç değişkenli harita

Üç girişli bir durumda haritanın üstüne iki değişken ($x_1x_2$), yanına bir değişken ($x_3$) yazılır (ekrandan, 01:35:00). Üstteki iki bitlik etiketler 00, 01, 11, 10 sırasıyla yazılır; düzgün ikili sırayla ilerlemez, çünkü komşu sütunlar arasında yalnız bir bit değişmelidir. Yandaki tek değişken için 0 ve 1 yazılır. Her minterm kendi kutusuna yerleştirilir: $000$ $m_0$'ın kutusuna, $001$ ($x_3 = 1$) $m_1$'in kutusuna gider; üst satır $m_0, m_2, m_6, m_4$, alt satır $m_1, m_3, m_7, m_5$ olur.

Örnekteki doğruluk tablosunun çıkışları $m_0 \ldots m_7$ için 1, 0, 1, 0, 1, 1, 1, 0'dır. Haritada:

| $x_3 \backslash x_1x_2$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 1 | 1 | 1 | 1 |
| 1 | 0 | 0 | 0 | 1 |

Amaç 1'leri 2'nin kuvveti büyüklüğünde (2, 4, 8) olabildiğince büyük gruplara almaktır; grup ne kadar büyükse sadeleşme o kadar fazladır.

İlk grup üst satırdaki dört 1'dir. Bu grupta $x_2$ hem 0 hem 1 iken çıkış 1'dir, $x_1$ de hem 0 hem 1 iken çıkış 1'dir; dolayısıyla $x_1$ ve $x_2$ terimde yer almaz. $x_3$ ise grubun tamamında 0'dır; minterm 1'e tamamlayan biçimde yazıldığı için terim $x_3'$ olur. Dörtlü grup iki değişkeni, ikili grup bir değişkeni düşürür.

Sağ alttaki tek 1 ($m_5$) tek başına alınmaz; üstündeki $m_4$ ile ikili grup yapılır. Bu grupta $x_3$ değişir ve düşer; $x_1 = 1$, $x_2 = 0$ sabittir. Terim $x_1x_2'$'dir. Sonuç:

$$f = x_3' + x_1x_2'$$

### 7.2 Dört değişkenli harita: iki bitlik karşılaştırıcı

Fonksiyonun girişleri $a_1, a_0, b_1, b_0$'dır; $(b_1b_0)_2$ ve $(a_1a_0)_2$ iki bitlik iki sayıdır (ekrandan, 01:45:00):

$$f(a_1, a_0, b_1, b_0) = \begin{cases} 1, & (b_1b_0)_2 > (a_1a_0)_2 \\ 0, & \text{diğer} \end{cases}$$

16 satırlık tablonun çıkış sütunu (satır sırası $a_1a_0b_1b_0 = 0000 \ldots 1111$), dörtlü gruplar halinde:

```text
a1a0 = 00 : 0 1 1 1
a1a0 = 01 : 0 0 1 1
a1a0 = 10 : 0 0 0 1
a1a0 = 11 : 0 0 0 0
```

Haritada satırlar $a_1a_0$, sütunlar $b_1b_0$ olarak 00, 01, 11, 10 sırasıyla yazılır. Kutuların satır numaraları şöyle yerleşir: ilk satır 0, 1, 3, 2; ikinci satır 4, 5, 7, 6; üçüncü satır ($a_1a_0 = 11$) 12, 13, 15, 14; dördüncü satır ($a_1a_0 = 10$) 8, 9, 11, 10. Bir öğrenci 8. satırın yerini sordu; hoca $a_1a_0 = 10$ satırı en altta olduğu için 8, 9, 10, 11'in son satıra gittiğini gösterdi.

| $a_1a_0 \backslash b_1b_0$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | 0 | 1 | 1 | 1 |
| 01 | 0 | 0 | 1 | 1 |
| 11 | 0 | 0 | 0 | 0 |
| 10 | 0 | 0 | 1 | 0 |

Sekizli grup yoktur. Gruplar:

- Dörtlü grup $\{3, 2, 7, 6\}$: $b_0$ ve $a_0$ değişir ve düşer; $b_1 = 1$, $a_1 = 0$ sabittir. Terim $a_1'b_1$.
- İkili grup $\{1, 3\}$: $b_1$ değişir; $a_1 = 0$, $a_0 = 0$, $b_0 = 1$ sabittir. Terim $a_1'a_0'b_0$.
- İkili grup $\{3, 11\}$ (bir öğrencinin önerisiyle 11 numaralı 1 üstündekiyle birleştirildi): $a_1$ değişir; $b_1 = b_0 = 1$, $a_0 = 0$ sabittir. Terim $a_0'b_1b_0$.

$$f = a_1'b_1 + a_1'a_0'b_0 + a_0'b_1b_0$$

Minterm biçiminde 6 terim olacak ve her biri dört değişkenin çarpımı olacaktı; indirgenmiş biçim çok daha basittir. Hoca aynı çalışmanın "büyük eşit" koşulu için de evde yapılmasını önerdi; birkaç farklı terim gelir.

**Soru:** Köşelerden gruplama yapılabilir mi? **Cevap:** Örneğin sol üst ve sağ üst köşe gibi kutuların ortak elemanı olup olmadığına bakılır. 0010 ile 1000 konumlarında olduğu gibi haritanın kenarları birbirine komşudur, dolayısıyla bu tür gruplamalar yapılabilir.

> **Ek bilgi (derste anlatılmadı):** Karnaugh haritası, sol-sağ ve üst-alt kenarları birbirine bağlı bir simit (torus) gibi düşünülür. Bu nedenle dört köşe kutusu ($m_0$, $m_2$, $m_8$, $m_{10}$) birlikte geçerli bir dörtlü grup oluşturur.

## 8. Sayı Gösterimleri: 1'e ve 2'ye Tümleyen

Hoca, ders boyunca sürekli 2'ye tümleyen mantığı kullanılacağı için bu slaytın çok önemli olduğunu söyledi (ekrandan, 01:50:00).

### 8.1 İşaretsiz gösterim ve onaltılık

İşaretsiz ikili sistemde negatif sayı yoktur; sayının onluk karşılığı doğrudan bulunur. Onaltılık yazmak için bitler sağdan dörtlü gruplara ayrılır ve her grubun değeri yazılır. Tahtadaki örnek:

$$0000\,1111_2 \rightarrow 0\,F_{16}$$

### 8.2 İşaretli gösterimler

Sayı hem pozitif hem negatif değer alabiliyorsa en yüksek anlamlı bit işaret biti olarak kullanılır: 1 ise negatif, 0 ise pozitif. $abcd$ biçimindeki bir sayıda $a$ işaret, geri kalanı genliktir (büyüklüktür).

Ekrandaki dört bitlik işaretli tamsayı tablosu (ekrandan, 01:50:00):

| $b_3b_2b_1b_0$ | İşaret-büyüklük | 1'e tümleyen | 2'ye tümleyen |
|---|---|---|---|
| 0111 | +7 | +7 | +7 |
| 0110 | +6 | +6 | +6 |
| 0101 | +5 | +5 | +5 |
| 0100 | +4 | +4 | +4 |
| 0011 | +3 | +3 | +3 |
| 0010 | +2 | +2 | +2 |
| 0001 | +1 | +1 | +1 |
| 0000 | +0 | +0 | +0 |
| 1000 | −0 | −7 | −8 |
| 1001 | −1 | −6 | −7 |
| 1010 | −2 | −5 | −6 |
| 1011 | −3 | −4 | −5 |
| 1100 | −4 | −3 | −4 |
| 1101 | −5 | −2 | −3 |
| 1110 | −6 | −1 | −2 |
| 1111 | −7 | −0 | −1 |

**1'e tümleyen:** İşaret biti 0 ise genlik olduğu gibi okunur. İşaret biti 1 ise geri kalan bitlerin tümleyeni (değili) alınır. Örneğin $1000$'da geri kalan $000$'ın tümleyeni $111 = 7$ olduğundan değer $-7$'dir. $1101$'de $101$'in tümleyeni $010 = 2$'dir, değer $-2$'dir.

**Soru:** 1'e tümleyenin sorunu nedir? **Cevap:** Bir öğrencinin söylediği gibi iki tane sıfır vardır: $+0$ ($0000$) ve $-0$ ($1111$). 2'ye tümleyen bu sorunu çözer.

**2'ye tümleyen:** İşaret biti 1 ise bitlerin tümleyeni alınır ve üstüne 1 eklenir; çıkan büyüklüğe eksi işareti konur.

Örnek 1: $1100$. İşaret biti 1, sayı negatif. Tümleyen $0011$, 1 eklenince $0100 = 4$. Değer $-4$.

Örnek 2: $0100$. İşaret biti 0, sayı pozitif; doğrudan $+4$.

> **Hocanın vurgusu:** Bu gösterimler önemli. Eksiğiniz varsa bu kısımlara dönüp çalışın.

## 9. Don't Care Durumları

**Soru:** Don't care nerede işe yarar? **Cevap:** Bir öğrencinin söylediği gibi bu değerleri 1 ya da 0 yaparak fonksiyon daha basit yazılabilir. Bazı tasarımlarda bazı giriş kombinasyonlarının çıkışı tasarımcı için önemli değildir. Tahtadaki küçük örnekte $AB = 00$ ve $01$ için çıkış 0 istenmiş, $10$ ve $11$ için "önemli değil" denmiştir; bu satırlar X ile gösterilir (ekrandan, 02:00:00). X, tasarımı nasıl sadeleştirecekse ona göre 1 ya da 0 kabul edilebilir.

### 9.1 Dört değişkenli örnek

Kitaptan alınan örnek (ekrandan, 02:00:00):

$$F(A,B,C,D) = \sum m(1, 3, 7, 11, 15), \qquad d(A,B,C,D) = \sum m(0, 2, 5)$$

Toplam sembolü ifadenin minterm cinsinden olduğunu söyler; $F$'teki konumlar haritada 1, $d$'deki konumlar don't care (X) olacaktır. (Hoca önce 15 yerine 16 yazdı, indisler 0'dan başladığı için 15 olması gerektiğini bir öğrencinin uyarısıyla düzeltti.) Haritada satırlar $AB$, sütunlar $CD$'dir; geri kalan kutular 0'dır:

| $AB \backslash CD$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | X | 1 | 1 | X |
| 01 | 0 | X | 1 | 0 |
| 11 | 0 | 0 | 1 | 0 |
| 10 | 0 | 0 | 1 | 0 |

Bir öğrenci X'leri istediğimiz gibi kullanıp ilk satırın tamamının dörtlü gruplanabileceğini önerdi. Gruplar:

- İlk satır (0, 1, 3, 2), X'ler 1 sayılarak: $C$ ve $D$ değişir, $A = B = 0$ sabittir. Terim $A'B'$.
- $CD = 11$ sütunu (3, 7, 15, 11): $A$ ve $B$ değişir, $C = D = 1$ sabittir. Terim $CD$.

$$F = A'B' + CD$$

5 numaralı X kullanılmamıştır; X'in kullanılması zorunlu değildir. Hoca başka bir gruplamanın da mümkün olduğunu gösterdi: ilk satır yerine bir başka dörtlü grup alınıp ikinci grup aynı bırakılabilir. Örneğin 1, 3, 5, 7 kutuları (5 numaralı X 1 sayılarak) dörtlü gruplanırsa bu grup $A'D$ verir ve $F = A'D + CD$ olur (ara adım eklendi: hangi dörtlünün çizildiği tahtada tam görünmüyor). Kullanılacak kapı sayısına göre istenen seçilebilir; bu tür soruların çoğunlukla tek bir çözümü yoktur.

<!-- BELİRSİZ: Hocanın alternatif gruplamada çizdiği dörtlü grubun hangisi olduğu altyazıdan ve karelerden kesin anlaşılamadı; A'D grubu uygun bir örnek olarak verildi. -->

## 10. Karnaugh Haritasında XOR

Önceki bölümde bir öğrencinin sorduğu XOR konusuna hoca kısaca döndü. İki değişkenli bir haritada 1'ler çaprazda duruyorsa ($A = 1, B = 0$ ve $A = 0, B = 1$ kutuları), fonksiyon

$$F = AB' + A'B = A \oplus B$$

olur; bu zaten XOR'un açılımıdır. Bu tür çapraz durumlar XOR ile yazılabilir.

Üç değişkenli bir haritada (yanda $A$, üstte $BC$; etiketler 00, 01, 11, 10, çünkü komşu kutular arasında tek bit değişir) 1'ler yine çapraz, dama tahtası gibi dizilmişse fonksiyon

$$F = A \oplus B \oplus C$$

şeklinde yazılabilir. Hoca bu açılımın neden böyle olduğunu evde denemeyi önerdi.

> **Ek bilgi (derste anlatılmadı):** $A \oplus B \oplus C$, girişlerdeki 1 sayısı tek olduğunda 1 verir (tek eşlik, odd parity). Bu mintermler (1, 2, 4, 7) Karnaugh haritasında hiçbiri birbirine komşu olmayan dama tahtası deseni oluşturur; bu yüzden normal gruplama ile sadeleşmezler ama XOR ile kısa yazılırlar.

## 11. Multiplexer (MUX)

Hoca, öğrencilerin MUX'u lojik dersinde gördüğünü teyit edip hızlıca üzerinden geçti.

### 11.1 Tanım

MUX'ta birden fazla (n tane) giriş vardır ve istenen zamanda bunlardan biri seçilip çıkışa bağlanır. Hoca bunu ses kaynaklarına benzetti: birinci kaynağı seçmek için 00 verilir ve o kaynak hatta bağlanır, 01 verilince diğer kaynak bağlanır. Ekrandaki tanım (ekrandan, 02:20:00):

- n adet ikili giriş (her biri 1 bit)
- $\log_2 n$ adet ikili seçim girişi
- 1 adet ikili çıkış
- İşlev: n girişten biri çıkışa yerleştirilir
- n-to-1 multiplexer diye adlandırılır

**Soru:** 4 girişli bir MUX'ta kaç seçim ucu olmalı? **Cevap:** $\log_2 4 = 2$.

"$n \times 1$ MUX" ya da "n-to-1" denildiğinde n girişli, 1 çıkışlı bir MUX anlaşılmalıdır.

### 11.2 2'ye 1 MUX

Seçim ucu $S$, girişler $W_0$ ve $W_1$, çıkış $F$ olsun. $S = 0$ ise $W_0$, $S = 1$ ise $W_1$ çıkışa bağlanır. Girişlerin değerleri bilinmediği için sembolik ilerlenir:

$$F = S' W_0 + S W_1$$

Bu ifade bir NOT, iki AND ve bir OR ile gerçeklenir: $S'$ ile $W_0$ AND'lenir, $S$ ile $W_1$ AND'lenir, ikisi OR'lanır.

### 11.3 4'e 1 MUX

Dört giriş vardır ve $S_1S_0$ çiftine göre çıkışa bağlanan kaynak değişir. Seçim değerinin onluk karşılığı hangi girişin seçildiğini gösterir: 00 $W_0$, 01 $W_1$, 10 $W_2$, 11 $W_3$ (ekrandan, 02:25:00).

| $S_1$ | $S_0$ | $f$ |
|---|---|---|
| 0 | 0 | $W_0$ |
| 0 | 1 | $W_1$ |
| 1 | 0 | $W_2$ |
| 1 | 1 | $W_3$ |

Bir öğrencinin ilk terimi söylemesiyle mintermler yazıldı (ekrandan, 02:25:00):

$$f = S_0' S_1' W_0 + S_0 S_1' W_1 + S_0' S_1 W_2 + S_0 S_1 W_3$$

Gerçeklemede ilk katta her terim için bir AND (seçim uçlarının uygun tümleyenleri ve ilgili $W$), son katta hepsini toplayan bir OR bulunur. Minterm cinsinden ifade edilen tasarımlarda çoğunlukla ilk kat AND, son kat OR olur. Bu yapı 8'e 1 ve 16'ya 1 MUX'lara genellenebilir.

### 11.4 2'ye 1 MUX'lardan 4'e 1 MUX

Hoca burada soyutlama kavramını anlattı: küçük bir tasarım yapılır ve bir kutuya konur. Bu, yazılımda bir fonksiyon yazıp paketlemeye ve sonra programın istenen yerinde çağırmaya benzer. Kutunun dışarıdan görünen uçları (iki giriş, bir seçim, bir çıkış) yeterlidir.

**Soru:** 2'ye 1 MUX'lar kullanılarak 4'e 1 MUX yapılabilir mi? **Cevap:** Bir öğrenci iki MUX'un dört girişi alacağını, bunların seçim uçlarının birleştirilip düşük anlamlı bite bağlanacağını, ikisinin çıkışının yeni bir MUX'a girip onun seçim ucunun yüksek anlamlı bit ($S_1$) olacağını söyledi. Toplam 3 MUX gerekir.

Yapı şöyledir (ekrandan, 02:35:00):

```text
W0 --+
     |-- [2:1 MUX, sec = S0] --+
W1 --+                         |
                               |-- [2:1 MUX, sec = S1] --> f
W2 --+                         |
     |-- [2:1 MUX, sec = S0] --+
W3 --+
```

Dört giriş ilk katta ikiye, son katta bire indirilir. Doğrulama: $S_1 = 0$, $S_0 = 1$ olsun. İlk kattaki iki MUX $S_0 = 1$ ile $W_1$ ve $W_3$'ü geçirir. Son MUX $S_1 = 0$ ile üstteki girişi, yani $W_1$'i seçer. 01 seçimi için beklenen çıkış $W_1$ olduğundan devre doğru çalışır. Hoca geri kalan üç durumun da aynı şekilde doğrulanabileceğini belirtti. Aynı mantıkla 2'ye 1 MUX'larla 8'e 1 MUX da yapılabilir: önce 8'den 4'e, sonra 4'ten 2'ye, sonra 2'den 1'e inilir.

### 11.5 4'e 1 MUX'lardan 16'ya 1 MUX

16 giriş için ilk katta 4 adet 4'e 1 MUX gerekir; bunların seçim uçları $S_1S_0$'a bağlanır. İlk kattan çıkan 4 sinyal son kattaki bir 4'e 1 MUX'a girer ve onun seçim uçları $S_3S_2$'dir (ekrandan, 02:35:00). **Soru:** Toplam kaç MUX gerekir? **Cevap:** Bir öğrencinin söylediği gibi 5.

### 11.6 MUX ile fonksiyon gerçekleme

**Soru:** Bölüm 7.2'deki iki bitlik karşılaştırıcı fonksiyonu MUX ile gerçeklenebilir mi, nasıl bir MUX gerekir? **Cevap:** Bir öğrencinin önerdiği gibi 16'ya 1 MUX kullanılabilir. 16 veri girişi ve $\log_2 16 = 4$ seçim ucu vardır. Doğruluk tablosundaki çıkış sütunu (0, 1, 1, 1, 0, 0, 1, 1, ...) sırasıyla veri girişlerine sabit olarak verilir; seçim uçlarına sırayı bozmadan $A_1, A_0, B_1, B_0$ bağlanır. Seçim 0000 olduğunda ilk giriş (0), 0001 olduğunda ikinci giriş (1) çıkışa yansır; yani MUX doğruluk tablosunu birebir uygular.

Hoca, işlemci tasarımında MUX'un farklı işlemlerin sonuçları arasından seçim için kullanılacağını belirtti: toplama, çıkarma, çarpma sonuçlarının hepsi bir MUX'un girişine gelir ve seçim değerleri değiştirilerek hangisinin çıkışa yansıyacağı ayarlanır.

## 12. Decoder

Decoder'da n giriş ve $2^n$ çıkış vardır. İleride adres çözümleme devrelerinde, yani RAM ve ROM tasarımında sıkça kullanılacaktır.

### 12.1 2'ye 4 decoder

Ekrandaki doğruluk tablosu (ekrandan, 02:40:00):

| En | $w_1$ | $w_0$ | $y_3$ | $y_2$ | $y_1$ | $y_0$ |
|---|---|---|---|---|---|---|
| 1 | 0 | 0 | 0 | 0 | 0 | 1 |
| 1 | 0 | 1 | 0 | 0 | 1 | 0 |
| 1 | 1 | 0 | 0 | 1 | 0 | 0 |
| 1 | 1 | 1 | 1 | 0 | 0 | 0 |
| 0 | – | – | 0 | 0 | 0 | 0 |

$w_1w_0$ girişinin onluk karşılığındaki çıkış etkin olur: 00'da $y_0$, 01'de $y_1$, 10'da $y_2$, 11'de $y_3$. Aynı anda yalnız bir çıkış 1 olabilir. Bir çip ya da sayısal tasarımda çoğunlukla bir enable (En) biti bulunur. Çip etkinleştirilirse çalışır; En = 0 verilirse girişler ne olursa olsun (tabloda tire ile gösterilen durum) bütün çıkışlar 0 olur.

Her çıkış için ayrı bir fonksiyon yazılır: $y_0 = f_1(w_0, w_1, En)$, ..., $y_3 = f_4(w_0, w_1, En)$. Her çıkış yalnız bir satırda 1 olduğu için o satırın mintermini yazmak yeterlidir (ekrandan, 02:45:00):

$$y_0 = En \cdot w_1' \cdot w_0', \quad y_1 = En \cdot w_1' \cdot w_0, \quad y_2 = En \cdot w_1 \cdot w_0', \quad y_3 = En \cdot w_1 \cdot w_0$$

Gerçeklemede her çıkış üç girişli bir AND kapısıdır; tümleyenler için iki NOT kapısı kullanılır. $y_0$ sıfırıncı mintermi, $y_1$ birinci, $y_2$ ikinci, $y_3$ üçüncü mintermi üretir. Hoca, bunun ileride işe yarayacağını söyledi: mintermlerle ilgili bir iş yapılacağı zaman akla hemen decoder gelmelidir.

### 12.2 Aktif-sıfır enable ve çıkışlar

**Soru:** Sembolde enable ucuna bir yuvarlak konur ve En'in üstü çizilirse bu ne anlama gelir? **Cevap:** Bir öğrenci sohbetten "sıfır aktif" yazdı. Bu durumda çipi etkinleştirmek için 1 yerine 0 verilmelidir. Yalnız enable aktif-sıfır ise $En = 0$ iken tablo yukarıdakiyle aynıdır, $En = 1$ iken bütün çıkışlar 0 olur.

Hem enable hem de çıkışlar aktif-sıfır olabilir (ekrandan, 02:50:00). O zaman çip $En = 0$ ile çalışır; seçilen çıkış, NOT uygulandığı için 1 yerine 0 görünür, diğer çıkışlar 1 olur:

| $\overline{En}$ | $w_1$ | $w_0$ | $y_3$ | $y_2$ | $y_1$ | $y_0$ |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 1 | 1 | 0 |
| 0 | 0 | 1 | 1 | 1 | 0 | 1 |
| 0 | 1 | 0 | 1 | 0 | 1 | 1 |
| 0 | 1 | 1 | 0 | 1 | 1 | 1 |
| 1 | – | – | 1 | 1 | 1 | 1 |

> **Ders sonrası not:** Derste bu tablonun $En = 1$ satırı "değişmedi" denerek önceki tablodaki gibi 0000 bırakıldı. Çıkışlar aktif-sıfır olduğunda "seçili değil" durumu 1 ile gösterildiğinden, çip etkin değilken bütün çıkışlar büyük olasılıkla 1111 olmalıdır; yukarıdaki tablo bu düzeltmeyle yazılmıştır.

4'e 16 decoder bir sonraki derse bırakıldı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:41:41): Üç değişkenle kaç farklı lojik fonksiyon yazılabilir?

> **Çözüm:** Doğruluk tablosu $2^3 = 8$ satırdır, her satırın çıkışı iki değer alabilir: $2^{2^3} = 256$.

**Soru 2** (derste sözlü, 00:30:18): Yalnız NAND kapıları kullanarak NOT, AND ve OR kapılarını gerçekleyiniz.

> **Çözüm:** NOT: girişi NAND'in iki ucuna bağla, $(AA)' = A'$. AND: NAND'in çıkışını NAND-NOT'tan geçir, $((XY)')' = XY$ (2 NAND). OR: $X$ ve $Y$'yi ayrı ayrı NAND-NOT'tan geçirip bir NAND'e ver, $(X'Y')' = X + Y$ (3 NAND).

**Soru 3** (ekrandan, 00:40:00): Üç girişli çoğunluk fonksiyonunun doğruluk tablosunu kurup minterm ve maxterm cinsinden yazınız.

> **Çözüm:** Çıkış sütunu 0, 0, 0, 1, 0, 1, 1, 1. Minterm: $M = a'bc + ab'c + abc' + abc$. Maxterm: $M = (a+b+c)(a+b+c')(a+b'+c)(a'+b+c)$. İndirgenmiş: $M = AB + BC + AC$.

**Soru 4** (ekrandan, 01:05:00): $AB + CD$ fonksiyonunu ve çoğunluk fonksiyonunu yalnız NAND kapılarıyla gerçekleyiniz.

> **Çözüm:** $AB + CD = \big((AB)'(CD)'\big)'$: iki NAND'in çıkışı üçüncü bir NAND'e. Çoğunluk: $F = \big((AB)'(BC)'(AC)'\big)'$: üç iki girişli NAND ve bir üç girişli NAND.

**Soru 5** (derste sözlü, 01:07:14): Çoğunluk fonksiyonunu yalnız iki girişli NAND kapılarıyla nasıl gerçeklersiniz?

> **Çözüm (derste verilmedi):** Üç girişli son NAND, iki girişli kapılarla şöyle açılabilir: önce $P = (AB)'$, $Q = (BC)'$, $R = (AC)'$ üç iki girişli NAND ile elde edilir. $F = (PQR)'$ için $PQ$ çarpımı bir NAND ve arkasından bir NAND-NOT ile ($T = ((PQ)')' = PQ$) üretilir, sonra $F = (T \cdot R)'$ son bir NAND ile alınır. Toplam 6 adet iki girişli NAND. Doğruluk tablosu ile kontrol edildiğinde sekiz satırın hepsinde çoğunluk fonksiyonunu verir.

**Soru 6** (ekrandan, 01:35:00): $m_0 \ldots m_7$ çıkışları 1, 0, 1, 0, 1, 1, 1, 0 olan üç değişkenli fonksiyonu Karnaugh haritasıyla indirgeyiniz.

> **Çözüm:** $x_3 = 0$ satırının dörtlü grubu $x_3'$, $\{m_4, m_5\}$ ikilisi $x_1x_2'$ verir: $f = x_3' + x_1x_2'$.

**Soru 7** (ekrandan, 01:45:00): $(b_1b_0)_2 > (a_1a_0)_2$ ise 1, aksi halde 0 veren fonksiyonun doğruluk tablosunu kurup Karnaugh haritasıyla indirgeyiniz. Aynı fonksiyonu bir MUX ile gerçekleyiniz.

> **Çözüm:** Çıkış sütunu: 0111 0011 0001 0000. Gruplar $\{2,3,6,7\}$, $\{1,3\}$, $\{3,11\}$: $f = a_1'b_1 + a_1'a_0'b_0 + a_0'b_1b_0$. MUX ile: 16'ya 1 MUX'un veri girişlerine çıkış sütunu sırasıyla verilir, seçim uçlarına $A_1A_0B_1B_0$ bağlanır.

**Soru 8** (ekrandan, 02:00:00): $F(A,B,C,D) = \sum m(1,3,7,11,15)$, $d(A,B,C,D) = \sum m(0,2,5)$ fonksiyonunu indirgeyiniz.

> **Çözüm:** İlk satır (X'ler 1 sayılarak) $A'B'$, $CD = 11$ sütunu $CD$: $F = A'B' + CD$. Alternatif: $F = A'D + CD$.

**Soru 9** (derste sözlü, 01:51:31 ve 01:53:05): 2'ye tümleyen gösterimde $1100$ ve $0100$ sayılarının değeri nedir?

> **Çözüm:** $1100$: işaret biti 1; tümleyen $0011$, $+1$ ile $0100 = 4$; değer $-4$. $0100$: işaret biti 0; değer $+4$.

**Soru 10** (derste sözlü, 02:25:38): 2'ye 1 MUX'lar kullanarak 4'e 1 MUX yapınız; 4'e 1 MUX'lar kullanarak 16'ya 1 MUX için kaç MUX gerekir?

> **Çözüm:** 4'e 1 için 3 adet 2'ye 1 MUX: ilk kattaki ikisinin seçim ucu $S_0$, son MUX'un seçim ucu $S_1$. 16'ya 1 için ilk katta 4, son katta 1, toplam 5 adet 4'e 1 MUX.

**Soru 11** (ekrandan, 02:45:00): 2'ye 4 decoder'ın çıkışlarını girişler cinsinden yazınız; enable ve çıkışlar aktif-sıfır olduğunda doğruluk tablosunu oluşturunuz.

> **Çözüm:** $y_0 = En\,w_1'w_0'$, $y_1 = En\,w_1'w_0$, $y_2 = En\,w_1w_0'$, $y_3 = En\,w_1w_0$. Aktif-sıfır enable ve çıkışlarda $En = 0$ iken seçilen çıkış 0, diğerleri 1; $En = 1$ iken (büyük olasılıkla) bütün çıkışlar 1 (Bölüm 12.2).

## Dersin Toparlaması

Bu derste Lojik Devreler dersinin donanım dersi için gereken kısmı tekrar edildi. Temel kapılar ve doğruluk tabloları, kapı gecikmesi, tam ve minimal tam kapı kümeleri ve yalnız NAND ile tasarım görüldü. Bir fonksiyonun doğruluk tablosu, lojik ifade, grafik biçim ve HDL ile ifade edilebileceği; doğruluk tablosundan minterm (çarpımların toplamı) ve maxterm (toplamların çarpımı) biçimlerinin nasıl yazılacağı çoğunluk fonksiyonu üzerinden çalışıldı. Bu ifadelerin sadeleştirme yapmadığı, sadeleştirme için Karnaugh haritasının ve don't care durumlarının kullanıldığı üç ve dört değişkenli örneklerle gösterildi. Ders boyunca kullanılacak 1'e ve 2'ye tümleyen gösterimleri hatırlatıldı.

Son bölümde kombinasyonel bloklara geçildi: MUX'un tanımı, 2'ye 1 ve 4'e 1 MUX'un ifadeleri, soyutlama ile küçük MUX'lardan büyük MUX kurma, MUX ile doğruluk tablosu gerçekleme ve 2'ye 4 decoder ile aktif-sıfır enable ve çıkışlar işlendi. MUX ileride işlemcide işlem sonuçları arasında seçim yapmak, decoder ise bellek adres çözümlemesi için kullanılacaktır. Bir sonraki derste 4'e 16 decoder ile başlanacak ve kısa bir tekrar bölümünden sonra yeni konulara geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
