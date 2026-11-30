# Ders 1 Genişletilmiş Notu: PMF ve CDF Tekrarı, Özel Kesikli Dağılımlar ve Sürekli Rastgele Değişkenler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. PMF ve CDF Tekrarı
- 2. Rastgele Değişken ve Değer Kümesi
- 3. Özel Kesikli Dağılımlar
- 4. Binom Dağılımının Poisson ile Yaklaşıklanması
- 5. Sürekli Rastgele Değişkenler
- 6. PDF ve CDF İlişkisi
- 7. Düzgün (Uniform) Dağılım
- 8. Beklenen Değer, Varyans ve LOTUS
- 9. Dönüşüm Yöntemi
- 10. Özel Sürekli Dağılımlara Giriş
- Örnek Sorular

## 1. PMF ve CDF Tekrarı

Ders büyük ölçüde İngilizce anlatıldı; hoca yer yer Türkçe açıklama yaptı. Anlatım, ekranda paylaşılan PDF slaytlar üzerinden yürüdü. Ders, kesikli rastgele değişkenlerdeki olasılık kütle fonksiyonu (PMF) ile birikimli dağılım fonksiyonu (CDF) arasındaki farkı toparlayan kısa bir tekrarla açıldı.

### 1.1 Olasılık kütle fonksiyonu (PMF)

PMF (Probability Mass Function), kesikli bir rastgele değişkenin **tam olarak** belirli bir değere eşit olma olasılığını verir:

$$p_X(x) = P(X = x)$$

Basit örnek adil zardır: her yüzün olasılığı $1/6 \approx 0{,}17$'dir. Daha zengin bir örnek olarak binom dağılımının PMF'si gösterildi (ekrandan, 00:05:00):

$$P(X = k) = \binom{n}{k} p^k (1-p)^{n-k}$$

Burada $n$ deneme sayısı, $p$ başarı olasılığı, $X$ (ya da $k$) başarı sayısıdır. Slayttaki grafik $n = 10$, $p = 0{,}3$ için çizilmiştir. PMF bir denklem olarak verildiği için her olasılık, $k$ yerine istenen değer konularak hesaplanır; örneğin $k = 0$ için $P(X=0) = 0{,}7^{10} \approx 0{,}0282$ (ara adım eklendi, python ile doğrulandı). Grafikte en yüksek çubuk $k = 3$'tedir ($\approx 0{,}267$).

### 1.2 Birikimli dağılım fonksiyonu (CDF)

CDF genelde büyük $F$ harfiyle gösterilir. $X$'in $x$ değerini **ya da daha küçüğünü** alma olasılığıdır:

$$F_X(x) = P(X \le x)$$

Hoca bunu bir PMF ve CDF grafiği üzerinde anlattı (ekrandan, 00:10:00). Ekrandaki PMF şöyledir:

| $x$ | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| $p_X(x)$ | 0,1 | 0,3 | 0,4 | 0,2 |
| $F_X(x)$ | 0,1 | 0,4 | 0,8 | 1 |

$F_X(0) = 0$'dır, çünkü 0 ya da daha küçük olası bir sonuç yoktur. $x = 1$'e gelince CDF $0{,}1$'e sıçrar; $x = 2$'de bu olasılığa $0{,}3$ eklenir ve CDF $0{,}4$ olur; böyle devam ederek en sonunda 1'e ulaşır.

İlginç nokta, iki olası değer arasındaki bir noktadır. Örneğin $x = 1{,}5$ olası bir sonuç olmadığı için PMF orada 0'dır. Ama CDF 0 değildir: CDF "$1{,}5$ ya da daha küçük" olma olasılığını sorar ve 1,5'ten küçük olan 1 değerinin olasılığı sıfırdan büyüktür. Bu yüzden $F_X(1{,}5) = F_X(1) = 0{,}1$'dir. Sonuç olarak kesikli değişkenlerin CDF'si bir **basamak fonksiyonudur**; sıçramalar PMF'nin sıfırdan farklı olduğu değerlerde olur.

### 1.3 PMF'den CDF'ye ve CDF'den PMF'ye

CDF, $x$ ya da daha küçük değerlerin olasılığı olduğu için kesikli durumda bir toplamdır:

$$F_X(x) = \sum_{k \le x} p_X(k)$$

Hoca bunu bir döngüye benzetti: döngü değişkeni $k$, $x$'e kadar ilerler ve her adımda $p_X(k)$ toplama eklenir. Zar örneğinde $x = 2$ için 1 ve 2'nin olasılıkları toplanır.

Ters yön de kolaydır. $F_X(x)$, $x$'e kadar (dahil) olasılık; $F_X(x-1)$, $x-1$'e kadar (dahil) olasılıktır. Farkları tam olarak $x$'in olasılığıdır (ekrandan, 00:15:00):

$$p_X(x) = F_X(x) - F_X(x-1)$$

Zar örneği: $p_X(3) = F_X(3) - F_X(2) = 0{,}5 - 0{,}3333 = 0{,}1667$.

### 1.4 "Olasılık dağılımı" ifadesi

Kitaplarda ya da konuşmalarda "olasılık dağılımı" denildiğinde PMF de CDF de kastedilebilir. İkisi birbirine dönüştürülebildiği için dağılımı ikisi de tam olarak belirler. Hangisinin kastedildiği bağlamdan anlaşılmalıdır.

Özet slaytında (ekrandan, 00:20:00) şu maddeler yer aldı:

- PMF tam değerlerin olasılığını verir: $p_X(x) = P(X = x)$.
- CDF birikimli olasılığı verir: $F_X(x) = P(X \le x)$.
- İlişki: $F_X(x) = \sum_{k \le x} p_X(k)$; ters yön: $p_X(x) = F_X(x) - F_X(x-1)$.
- PMF "ne olduğunu", CDF "bir noktaya kadar ne olduğunu" gösterir.
- PMF = tek tek ağırlıklar, CDF = birikimli (yürüyen) toplam.

## 2. Rastgele Değişken ve Değer Kümesi

Hoca ardından bir önceki haftanın konusu olan kesikli rastgele değişkenleri ve özel dağılımları özetledi. Rastgele değişken temelde rastgele bir sayıdır. Her rastgele değişkenin bir **değer kümesi** (range) vardır: alabileceği olası değerler. Slayttaki tanım ve örnekler (ekrandan, 00:25:00):

- Tanım: $X$'in değer kümesi, $\mathrm{Range}(X)$ ya da $R_X$, $X$'in olası değerlerinin kümesidir.
- 100 kez para atılıp tura sayısı sayılıyorsa: $R_X = \{0, 1, 2, \dots, 100\}$. Hiç tura gelmeyebilir ya da hepsi tura olabilir; arada her değer mümkündür.
- İlk turaya kadar atış sayısı: $R_Y = \{1, 2, 3, \dots\} = \mathbb{N}$. İlk atışta tura gelebilir; çok küçük olasılıkla hiç gelmeyebilir.
- Türkiye'de bir sonraki depreme kadar geçen süre: $R_T = [0, \infty)$. Deprem hemen şimdi olabilir.

Hoca değer kümesini belirlemenin çok önemli olduğunu, her problemde rastgele değişkenin ne olduğunu ve hangi değerleri alabileceğini düşünmek gerektiğini vurguladı.

Değer kümesi **sayılabilir** ise, yani $\{1,2,3,4,5\}$ gibi sonlu ya da doğal sayılar gibi sayılabilir sonsuz bir küme ise, değişken **kesiklidir**. Kesikli değişkenler için PMF kullanılır: değişken 0, 1 ve 2 değerlerini alabiliyorsa PMF bu üç olasılığı verir. PMF değerleri 0 ile 1 arasındadır ve hepsinin toplamı 1'dir.

### 2.1 Rastgele değişkenlerin bağımsızlığı

İki rastgele değişkenin ortak olasılığı tek tek olasılıklarının çarpımına eşitse bu değişkenler bağımsızdır:

$$P(X = x, Y = y) = P(X = x)\,P(Y = y)$$

Sezgisel anlamı, $X$'in gerçekleştiğini bilmenin $Y$'nin olasılığını değiştirmemesidir.

## 3. Özel Kesikli Dağılımlar

Önceki derste Bernoulli, geometrik, binom, Pascal ve hipergeometrik dağılımlar görülmüştü; Poisson bu derste yeni olarak eklendi. Hoca, her dağılımın arkasındaki "hikâyenin" (rastgele deneyin) bilinmesi gerektiğini, bir problem görüldüğünde ona hangi özel dağılımın uyduğunun söylenebilmesi gerektiğini belirtti.

> **Hocanın vurgusu:** Bir problemi okuduğunuzda hangi özel dağılımın o probleme uyduğunu söyleyebilmelisiniz.

### 3.1 Bernoulli dağılımı

Bernoulli deneyinin yalnızca **iki sonucu** vardır. Örnekler: yeni doğan bebeğin kız ya da erkek olması, bu dersi geçmek ya da kalmak, bir işe başvurup kabul edilmek ya da edilmemek, yarın yağmur yağması ya da yağmaması.

Rastgele değişkenler sayı gerektirdiği için Bernoulli'de iki sonuç her zaman 0 ve 1 ile eşlenir; örneğin işe kabul 1, ret 0. Tanım (ekrandan, 00:35:00):

$$X \sim \mathrm{Bernoulli}(p): \quad P_X(x) = \begin{cases} p & x = 1 \\ 1-p & x = 0 \\ 0 & \text{aksi halde} \end{cases}$$

Tek parametre $p$'dir: $p$ bilinirse dağılım hakkında her şey bilinir, çünkü $p$ 1'in olasılığıdır ve yalnız iki sonuç olduğundan 0'ın olasılığı $1-p$'dir. Slayttaki grafik $p = 0{,}3$ içindir ($P(0) = 0{,}7$, $P(1) = 0{,}3$). Slaytta ayrıca bir $A$ olayının **gösterge rastgele değişkeni** verildi: $A$ gerçekleşirse $I_A = 1$, aksi halde $I_A = 0$.

Hoca, birçok özel dağılımın Bernoulli denemeleri üzerine kurulduğunu belirtti.

### 3.2 Geometrik dağılım

Hikâye: bağımsız Bernoulli denemeleri **ilk başarıya kadar** tekrarlanır; $X$ gereken toplam deneme sayısıdır. Örnekler: bir futbol maçında ilk golü atmak için kaç şut gerektiği, bu dersi geçmek için derse kaç kez kaydolmak gerektiği. Değer kümesi 1'den başlar (ilk denemede başarı) ve sonsuza gider (başarının hiç gelmemesi).

Geometrik dağılımın **hafızasızlık** (memoryless) özelliği vardır: geçmiş geleceği etkilemez. Hoca bunu ardışık doğumlarla örnekledi: önceki çocukların cinsiyeti, sıradaki çocuğun kız olma olasılığını değiştirmez.

> **Ek bilgi (derste anlatılmadı):** Geometrik dağılımın PMF'si $P_X(k) = p(1-p)^{k-1}$, $k = 1, 2, \dots$ biçimindedir: ilk $k-1$ deneme başarısız, $k$-ıncı deneme başarılıdır. Hafızasızlık özelliği $P(X > m + n \mid X > m) = P(X > n)$ olarak yazılır.

### 3.3 Binom dağılımı

Hikâye: $n$ bağımsız Bernoulli denemesi yapılır, $X$ başarı sayısıdır. Tanım (ekrandan, 00:40:00):

$$X \sim \mathrm{Binomial}(n, p): \quad P_X(k) = \begin{cases} \binom{n}{k} p^k (1-p)^{n-k} & k = 0, 1, 2, \dots, n \\ 0 & \text{aksi halde} \end{cases}$$

Temel gözlem: binom değişkeni $n$ bağımsız Bernoulli($p$) değişkeninin toplamıdır:

$$X = X_1 + X_2 + \dots + X_n, \qquad X_i \sim \mathrm{Bernoulli}(p)$$

Slayttaki örnek: 10 para atışında tura sayısı, $X \sim \mathrm{Binomial}(10; 0{,}5)$. Hoca ayrıca iki çocuklu bir ailede kız çocuk sayısını ($n = 2$) ve bir satış örneğini verdi: bir satıcı telefonla 100 kişiyi arıyor ($n = 100$). Her arama bir Bernoulli denemesidir: aranan kişi ürünü alır ya da reddeder; $p$ tek bir aramanın başarı olasılığıdır. 100 kişiden 5'inin ürünü alma olasılığı bir binom olasılığıdır. Değer kümesi hiç satış olmamasından herkesin ürünü almasına (çok iyi bir satıcı ya da çok iyi bir ürün) kadar uzanır.

### 3.4 Pascal (negatif binom) dağılımı

Pascal dağılımı geometrik dağılımla ilişkilidir; yine başarıya kadar deneme sayısı sayılır. Geometrikte ilk başarı beklenir ($m = 1$), Pascal'da ise $m$ herhangi bir sayı olabilir. Örnekler: iki gol atmak için kaç şut gerektiği ($m = 2$), 5 ürün satmak için kaç kişinin aranması gerektiği. Tanım (ekrandan, 00:45:00):

$$X \sim \mathrm{Pascal}(m, p): \quad P_X(k) = \begin{cases} \binom{k-1}{m-1} p^m (1-p)^{k-m} & k = m, m+1, m+2, \dots \\ 0 & \text{aksi halde} \end{cases}$$

Rastgele deney: denemeler $m$-inci başarıya kadar tekrarlanır, $X$ gereken toplam deneme sayısıdır. Not: $\mathrm{Pascal}(1, p) = \mathrm{Geometric}(p)$. Slayttaki dizi örneği S-F-S-F-F-S'dir: 3. başarı 6. denemede geldiği için $X = 6$.

Değer kümesi: $m$ ürün satmak için en az $m$ kişi aranmalıdır (en iyi durum); en kötü durumda kimse almaz ve arama sonsuza kadar sürer. Grafikte $m = 3$, $p = 0{,}5$ için değerler 3'ten başlar ve sonsuza uzanır. Hoca formülün nasıl bulunduğunu düşünmeyi, bunun zor olmadığını söyleyerek alıştırma olarak bıraktı (bkz. Örnek Sorular).

### 3.5 Hipergeometrik dağılım

Bir torbada mavi ve kırmızı bilyeler vardır ve **yerine koymadan** örneğin 3 bilyelik bir örneklem çekilir. Çekilen bilyeler torbaya geri konmaz. Örneklemdeki belirli renkteki bilye sayısı hipergeometrik dağılıma uyar.

> **Ek bilgi (derste anlatılmadı):** Torbada $b$ mavi ve $r$ kırmızı bilye varsa ve $k$ bilye yerine koymadan çekilirse, mavi bilye sayısı $X$ için $P_X(x) = \dfrac{\binom{b}{x}\binom{r}{k-x}}{\binom{b+r}{k}}$'dır.

### 3.6 Poisson dağılımı

Poisson, belirli bir zaman (ya da alan) aralığında gerçekleşen olay sayısını modeller. Hoca bunu bir çağrı merkezi örneğiyle anlattı: müşteriler arıyor ve siz sorularını yanıtlıyorsunuz. Bir saatte kaç müşterinin aradığı bir Poisson değişkenidir; "bir saatte 3 kişinin araması olasılığı" bir Poisson olasılığıdır.

Poisson'un tek parametresi $\lambda$'dır: **aralık başına ortalama oran**. Poisson hesaplamak için ortalamanın bilinmesi gerekir; örneğin geçmiş verilerden bu çağrı merkezini saatte ortalama 10 kişinin (ya da slayttaki grafikte olduğu gibi 5 kişinin) aradığı biliniyor olabilir. Ortalama 5 iken bir saatte 2 kişinin arama olasılığı Poisson formülüyle bulunur. Tanım (ekrandan, 00:50:00):

$$X \sim \mathrm{Poisson}(\lambda): \quad P_X(k) = \begin{cases} \dfrac{e^{-\lambda}\lambda^k}{k!} & k = 0, 1, 2, \dots \\ 0 & \text{aksi halde} \end{cases}$$

Değer kümesi 0'dan başlar (bir saat boyunca kimse aramayabilir) ve üstten sınırsızdır.

Slayttaki uygulamalar: bir zaman ya da alan aralığında olay sayma, müşteri gelişleri, radyoaktif bozunma, çağrı merkezine gelen aramalar, ağ paketleri. Hoca bilgisayar mühendisliğinden bir örnek de verdi: bir yönlendirici (router) yazılımı yazılıyorsa, yönlendiricinin kapasitesini belirlemek için dakikada kaç paket gelebileceğini bilmek gerekir. Diğer örnekler: bir yılda Dünya'ya düşen meteor sayısı, bir dükkâna bir günde gelen müşteri sayısı.

> **Ek bilgi (derste anlatılmadı):** Poisson dağılımının beklenen değeri ve varyansı ikisi de $\lambda$'ya eşittir. $\lambda = 5$ için $P(X = 2) = e^{-5}\,5^2/2! \approx 0{,}084$'tür.

## 4. Binom Dağılımının Poisson ile Yaklaşıklanması

Poisson ile binom arasında bir ilişki vardır. Binom dağılımında $n$ çok büyük ve $p$ çok küçük olduğunda binom, Poisson ile yaklaşıklanabilir:

- "$n$ büyük" için farklı kaynaklar 20'den, 30'dan ya da 100'den büyük der; bu derste $n > 20$ alınacak.
- "$p$ küçük" için başarı olasılığı $p < 0{,}05$ alınır.
- Poisson'un parametresi $\lambda = np$ olarak seçilir.

Poisson ile yaklaşıklamak, binom yerine Poisson kullanmak demektir; bunun için de $\lambda$ gerekir, o da $n \cdot p$'dir.

Neden böyle bir şey yapılır? Çünkü $n$ büyükken binom CDF'sini hesaplamak zordur. Binom PMF'sinin başındaki $\binom{n}{k}$ terimi $n!$ içerir ve faktöriyel çok hızlı büyür. Hoca $n = 1000$ gibi bir değerde $1000!$'in 32 bitlik bir tamsayıya sığmayacağını söyledi. CDF hesaplarken bu PMF'lerden çok sayıda toplamak, yani çok sayıda büyük faktöriyel hesaplamak gerekir; $n$ büyük olduğundan $k$ da büyük olabilir. Bu da sayısal taşmaya (çoğunlukla taşma, bazen alttan taşma) yol açar. Özel kütüphanelerle hesaplanabilir ama bunlar yavaştır. Poisson'da ise $n!$ yoktur, yalnız $k!$ vardır ve hesap çok daha kolaydır.

> **Ek bilgi (derste anlatılmadı):** 32 bitlik işaretli tamsayıya sığan en büyük faktöriyel $12! = 479\,001\,600$'dür; $13!$ zaten taşar. $1000!$ yaklaşık 2568 basamaklı bir sayıdır (python ile doğrulandı).

Hoca Poisson CDF'sinin "güzel" bir kapalı formülü olduğunu hatırladığını söyleyip internette (Wikipedia'daki Poisson dağılımı sayfasında) aradı, ama bulamadı ve yanlış hatırladığını belirtti. Kapalı bir CDF formülü olmasa bile Poisson PMF'si kolay hesaplanır; bu yüzden $n$ çok büyükken binom yerine $\lambda = np$ olan Poisson kullanılabilir.

Bu bölümle önceki dersin tekrarı bitti ve derse ara verildi.

## 5. Sürekli Rastgele Değişkenler

Aradan sonra sürekli rastgele değişkenlere ve dağılımlarına geçildi. Kesikli değişkenlerin değer kümesi sayılabilirdi. Sürekli değişkenler ise değer kümesi **sayılamaz** olduğunda, yani bir aralık söz konusu olduğunda ortaya çıkar. Fiziksel ölçümler bunun tipik örneğidir: bir kişinin boyu herhangi bir gerçel sayı olabilir. Slayttaki karşılaştırma (ekrandan, 01:30:00):

| Kesikli rastgele değişkenler | Sürekli rastgele değişkenler |
|---|---|
| Sayılabilir sayıda olası değer | Sayılamaz (aralık ya da aralıkların birleşimi) |
| Belirli noktalar için $P(X = x) > 0$ | Her $x \in \mathbb{R}$ için $P(X = x) = 0$ |
| Olasılık kütle fonksiyonu (PMF) | Olasılık yoğunluk fonksiyonu (PDF) |
| Örnek: bir mağazadaki müşteri sayısı | Örnek: bir kişinin boyu |

Slayttaki temel fikir: sürekli rastgele değişkenlerde toplamların yerini integraller, PMF'lerin yerini PDF'ler alır.

### 5.1 Tek bir değerin olasılığı sıfırdır

Sürekli değişkenlerde tek bir değerin olasılığı her zaman 0'dır. Sınıftan rastgele seçilen birinin boyunun **tam olarak** 1,70 olma olasılığı sıfırdır. Hoca bunun, gerçel sayı doğrusunda herhangi iki sayı arasında sonsuz çok nokta bulunmasından kaynaklandığını söyledi: bu noktaların olasılıkları sıfır olmasaydı toplamları 1'i aşardı.

Bu yüzden sürekli değişkenlerde **aralıkların** olasılığı konuşulur: bir kişinin boyunun 1,70 ile 1,80 arasında olma olasılığı nedir? Doğrudan olasılık her zaman sıfır olduğu ve aralık olasılıkları istendiği için **olasılık yoğunluk fonksiyonu** (PDF) kullanılır; olasılık bu fonksiyonun integrali alınarak bulunur. Kesikli değişkenlerde CDF hesaplarken toplam alınıyordu; sürekli değişkenlerde çoğu zaman integral alınacaktır. İntegral, sürekli uzaydaki toplam gibidir.

### 5.2 Kütle ve yoğunluk

Kesikli olasılıkta PMF vardır: olasılık "kütleleri" belirli noktalarda toplanmıştır. Sürekli olasılıkta böyle tekil kütleler, olasılığın toplandığı noktalar yoktur; olasılığın tamamı değer kümesindeki bütün noktalara yayılmıştır. Bu yüzden $a$ ile $b$ arasındaki olasılıktan söz edilir. Slayttaki karşılaştırma (ekrandan, 01:35:00):

$$\text{Kesikli: } P(a \le X \le b) = \sum_{x_i \in [a,b]} P(X = x_i) \qquad \text{Sürekli: } P(a \le X \le b) = \int_a^b f_X(x)\,dx$$

Sürekli durumda olasılık bir **alan** hesabıdır: eğrinin $a$'dan $b$'ye integrali, eğrinin altındaki alanı verir. İntegrali alınan fonksiyon yoğunluk fonksiyonu $f_X(x)$'tir. İntegraldeki $x$ yalnızca bir kukla değişkendir; yerine $y$ ya da $z$ yazılabilir.

> **Hocanın vurgusu:** Sürekli olasılıklarda olasılık hesaplamak için yoğunluk fonksiyonunun integrali alınır. Bu çok önemlidir.

## 6. PDF ve CDF İlişkisi

PMF ile CDF arasında bir ilişki olduğu gibi, CDF ile PDF arasında da ilişki vardır. Sürekli bir değişkenin CDF'si biliniyorsa PDF türev alınarak bulunur (ekrandan, 01:40:00):

$$f_X(x) = \frac{dF_X(x)}{dx} = F_X'(x)$$

Bu, $F_X(x)$'in türevlenebildiği yerlerde geçerlidir; türev alındığı için birikimli fonksiyonun türevlenebilir olması gerekir. Hoca birçok problemde önce CDF'nin bulunduğunu, sonra ondan PDF'ye geçildiğini belirtti.

PDF'nin özellikleri (ekrandan, 01:40:00):

- $f_X(x) \ge 0$, her $x \in \mathbb{R}$ için. Yoğunluk negatif olamaz.
- $\int_{-\infty}^{\infty} f_X(x)\,dx = 1$ (toplam olasılık 1). Kesikli olasılıklarda toplamın 1 olmasına benzer.
- $P(a < X \le b) = F_X(b) - F_X(a) = \int_a^b f_X(x)\,dx$.
- $F_X(x) = \int_{-\infty}^{x} f_X(u)\,du$.

Üçüncü madde, CDF biliniyorsa olasılığın integral almadan, yalnızca iki CDF değerinin farkıyla bulunabileceğini söyler. Dördüncü madde ters yönü verir: yoğunluk biliniyorsa $-\infty$'dan $x$'e integral birikimli olasılığı verir. $\int_a^b f_X(x)\,dx$ ifadesi bu tanımla düzenlenirse CDF farkına ulaşılır.

Hoca ilişkileri şöyle bağladı: CDF olasılıklarla ilişkilidir; CDF farkı alınırsa olasılık, türevi alınırsa yoğunluk bulunur; yoğunluğun integrali alınırsa birikimli fonksiyon bulunur.

## 7. Düzgün (Uniform) Dağılım

İyi bilinen sürekli dağılımlardan biri ve en basiti düzgün dağılımdır. $X \sim \mathrm{Uniform}(a, b)$ diye yazılır. $a$ ile $b$ arasında yoğunluk sabittir:

$$f_X(x) = \begin{cases} \dfrac{1}{b-a} & a \le x \le b \\ 0 & \text{aksi halde} \end{cases}$$

$a$'da, $b$'de ve aradaki her noktada yoğunluk aynıdır; "düzgün" adı buradan gelir. Sabit değer $a$ ile $b$'den bulunur: $b - a$ hesaplanıp 1 bu farka bölünür.

CDF, yoğunluğun $-\infty$'dan $x$'e integrali alınarak kolayca bulunur (hoca bunu ev alıştırması olarak bıraktı; integralde kukla değişken $u$):

$$F_X(x) = \begin{cases} 0 & x < a \\ \dfrac{x-a}{b-a} & a \le x < b \\ 1 & x \ge b \end{cases}$$

Ortalama ve varyans da alıştırma olarak bırakıldı:

$$E[X] = \frac{a+b}{2}, \qquad \mathrm{Var}(X) = \frac{(b-a)^2}{12}$$

Ortalamanın $(a+b)/2$ olması beklendiği gibidir. Düzgün dağılım, bilgisayar programlamada rastgele sayı üretiminde çok kullanılır. Slaytta bir başka örnek olarak eşit olasılıklı bekleme süreleri verildi.

> **Ders sonrası not:** Hoca düzgün dağılım slaytındaki grafiği önce CDF grafiği sanarak "bu kısım yanlış, 1 olmalı" dedi; dersin ilerisinde (yaklaşık 02:02) grafiğin PDF grafiği olduğunu ve doğru olduğunu söyleyerek kendini düzeltti. PDF grafiği $a$ ile $b$ arasında $1/(b-a)$ yüksekliğinde sabit bir çizgidir.

## 8. Beklenen Değer, Varyans ve LOTUS

Kesikli durumda beklenen değer için toplam alınıyordu. Sürekli durumda $x$ yoğunlukla çarpılıp $-\infty$'dan $\infty$'a integral alınır (ekrandan, 01:50:00):

$$E[X] = \int_{-\infty}^{\infty} x\,f_X(x)\,dx$$

Varyans, $(X - \mu_X)^2$'nin beklenen değeridir:

$$\mathrm{Var}(X) = E\big[(X - \mu_X)^2\big] = \int_{-\infty}^{\infty} (x - \mu_X)^2 f_X(x)\,dx = E[X^2] - (E[X])^2$$

Varyansın integralini yazmak için **LOTUS** kullanılır. Adı "Law of the Unconscious Statistician" (bilinçsiz istatistikçinin yasası) ifadesinden gelir; hoca bu adın neden verildiğini bilmediğini söyleyerek adın komikliğine dikkat çekti. Bir $g(X)$ fonksiyonu için:

$$E[g(X)] = \int_{-\infty}^{\infty} g(x)\,f_X(x)\,dx$$

Varyansta $g(x) = (x - \mu_X)^2$ alınarak ilk integral elde edilir. Bu ifade biraz düzenlenirse ikinci biçim olan $E[X^2] - (E[X])^2$ bulunur. İki biçim birbirinden türetilebilir. Bazı problemlerde ikinci biçim daha kolaydır, bazılarında birinci biçim gerekir.

### 8.1 Örnek: $f_X(x) = 2x$

Slayttaki örnek (ekrandan, 01:55:00): $X$'in yoğunluğu $0 \le x \le 1$ için $f_X(x) = 2x$'tir. $E[X]$ ve $\mathrm{Var}(X)$ bulunacak.

Formülde integral $-\infty$'dan $\infty$'a iken çözümde $0$'dan $1$'e yazılmıştır. Nedeni şudur: yoğunluk yalnız $[0,1]$ aralığında $2x$ olarak tanımlanmıştır ve başka bir şey söylenmediği için 0'dan küçük ve 1'den büyük değerlerde yoğunluk örtük olarak 0'dır. 0 ile çarpılan her şeyin integrali 0 olduğundan $(-\infty, 0)$ ve $(1, \infty)$ parçaları atılır.

Beklenen değer:

$$E[X] = \int_0^1 x \cdot 2x\,dx = \int_0^1 2x^2\,dx = \left[\frac{2x^3}{3}\right]_0^1 = \frac{2}{3}$$

Varyans için ikinci biçim kullanılır, çünkü $E[X]$ zaten bulunmuştur ve $E[X^2]$'yi hesaplamak genelde daha kolaydır: $(x - \mu)^2$ ile çarpım integrali zorlaştırır, yalnızca $x^2$ olduğunda integral çok daha basittir.

$$E[X^2] = \int_0^1 x^2 \cdot 2x\,dx = \int_0^1 2x^3\,dx = \left[\frac{x^4}{2}\right]_0^1 = \frac{1}{2}$$

$$\mathrm{Var}(X) = E[X^2] - (E[X])^2 = \frac{1}{2} - \left(\frac{2}{3}\right)^2 = \frac{1}{2} - \frac{4}{9} = \frac{1}{18}$$

(Python ile doğrulandı: $1/18 \approx 0{,}0556$.)

Hoca slayttaki grafiğin bir şekilde hatalı olduğunu düşündüğünü söyledi. <!-- BELİRSİZ: Karede f(x)=2x doğrusu ve yaklaşık 0,67 düzeyinde yatay kesikli kırmızı bir çizgi görülüyor; hocanın neyi hatalı bulduğu altyazıdan net değil. -->

## 9. Dönüşüm Yöntemi

Bazen $X$'in yoğunluğu bilinir ve onunla ilişkili bir $Y$ rastgele değişkeni $X$'in bir fonksiyonu olarak elde edilir: $Y = g(X)$. Amaç $Y$'nin yoğunluğunu bulmaktır. Slayttaki teorem (ekrandan, 02:00:00):

$X$ sürekli bir rastgele değişken ve $Y = g(X)$ olsun; $g$ **kesin monoton** ve **türevlenebilir** ise:

$$f_Y(y) = \begin{cases} \dfrac{f_X(x)}{|g'(x)|} & g(x) = y \text{ olan } x \text{ için} \\ 0 & g(x) = y \text{ denkleminin çözümü yoksa} \end{cases}$$

Monoton, fonksiyonun yalnız arttığı ya da yalnız azaldığı anlamına gelir. Formülde $X$'in yoğunluğu $g$'nin türevinin mutlak değerine bölünür. Bu yönteme **dönüşüm yöntemi** (method of transformations) denir: $X$'in yoğunluğu $Y$'nin yoğunluğuna dönüştürülür.

**Genel durum:** $g$ kesin monoton değilse, ama bir kısmı artan, bir kısmı azalan, bir kısmı yine artan biçimde $n$ monoton parçaya bölünebiliyorsa, her parça için aynı bölme yapılır ve sonuçlar toplanır:

$$f_Y(y) = \sum_{i=1}^{n} \frac{f_X(x_i)}{|g'(x_i)|}$$

Burada $x_1, x_2, \dots, x_n$, $g(x) = y$ denkleminin bütün çözümleridir; her terimde $X$'in yoğunluğu ve $g$'nin türevi o $x_i$ noktasında hesaplanır.

### 9.1 Örnek: Üstel dönüşüm

Slayttaki örnek (ekrandan, 02:05:00): $X \sim \mathrm{Uniform}(0, 1)$ ve $Y = e^X$. $Y$'nin PDF'sini bulun.

Yani $Y$ elde etmek için önce rastgele bir $X$ üretilir, sonra bu değerin üsteli alınır.

- **Değer kümesi:** $X$'in değer kümesi parametrelerden $[0,1]$'dir. $x = 0$ için $e^0 = 1$, $x = 1$ için $e^1 = e$ olduğundan $Y \in [1, e]$.
- **Fonksiyon:** $g(x) = e^x$ kesin artandır (hep artar, hiç azalmaz), dolayısıyla dönüşüm doğrudan uygulanabilir.
- **Türev:** $g'(x) = e^x$. Üstel fonksiyonun güzel özelliği türevinin kendisine eşit olmasıdır.
- **Ters fonksiyon:** $y = e^x$ denkleminden $x = \ln y$ bulunur; $\ln$ üstelin tersidir.
- **$X$'in yoğunluğu:** $f_X(x) = \dfrac{1}{1 - 0} = 1$, $x \in [0, 1]$.

$Y$'nin yoğunluğu $Y$'nin değişkeni cinsinden yazılmalıdır; içinde $x$ kalamaz. Bu yüzden bütün $x$'ler $\ln y$ ile değiştirilir:

$$f_Y(y) = \frac{f_X(\ln y)}{\left|e^{\ln y}\right|} = \frac{1}{y}, \qquad 1 \le y \le e$$

$f_X$ her yerde 1 olduğu için pay 1'dir; $e^{\ln y} = y$ sadeleşir ve $y$ hep pozitif olduğundan mutlak değere de gerek kalmaz. (Sağlama, ara adım eklendi: $\int_1^e \frac{1}{y}\,dy = \ln e - \ln 1 = 1$.)

> **Hocanın vurgusu:** Bu dersi almamış biri, $Y = e^X$ olduğu için $Y$'nin PDF'sinin "$e$ üzeri $X$'in PDF'si" olduğunu söyleyebilir; bu yanlıştır. Türev alınmalı, mutlak değer alınmalı, $x$'ler $y$ cinsinden yazılmalı ve doğru değer kümesi bulunmalıdır.

## 10. Özel Sürekli Dağılımlara Giriş

Kesikli durumda binom, Bernoulli, geometrik gibi özel dağılımlar olduğu gibi, iyi bilinen özel sürekli dağılımlar da vardır. Bunların ilki düzgün dağılımdır ve bu derste zaten görüldü: $X \sim \mathrm{Uniform}(a,b)$, $a$ ile $b$ arasında sabit $1/(b-a)$ yoğunluk, başka her yerde 0; ortalama $(a+b)/2$, varyans $(b-a)^2/12$, CDF integralle kolayca bulunur.

Hoca bundan sonra üstel, normal ve gamma gibi diğer özel sürekli dağılımların, ayrıca bazı aralıklarda kesikli, bazı aralıklarda sürekli olan **karma (mixed) rastgele değişkenlerin** işleneceğini söyledi.

> **Hocanın vurgusu:** Derste yapılan bir özet ve genel bakıştır; öğrenilmesi gereken çok daha fazla şey vardır. Konular ders kitabından (Pishro-Nik) çalışılmalı, oradaki alıştırmalar ve problemler çözülmelidir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Adil bir zar atılıyor. CDF değerlerini kullanarak $p_X(3)$'ü bulun.

> **Çözüm (derste verildi):** $p_X(3) = F_X(3) - F_X(2) = 0{,}5 - 0{,}3333 = 0{,}1667$, yani $1/6$.

**Soru 2** (ekrandan, 00:10:00): PMF'si $p_X(1) = 0{,}1$, $p_X(2) = 0{,}3$, $p_X(3) = 0{,}4$, $p_X(4) = 0{,}2$ olan $X$ için CDF nedir? $F_X(1{,}5)$ kaçtır?

> **Çözüm (derste verildi, değerler ekrandaki grafikten):** $F_X(x)$, $x < 1$ için 0; $1 \le x < 2$ için 0,1; $2 \le x < 3$ için 0,4; $3 \le x < 4$ için 0,8; $x \ge 4$ için 1. $1{,}5$ olası bir değer olmadığı için $p_X(1{,}5) = 0$, ama $F_X(1{,}5) = F_X(1) = 0{,}1$.

**Soru 3** (derste sözlü, 00:46:49): Pascal dağılımının PMF'si $P_X(k) = \binom{k-1}{m-1}p^m(1-p)^{k-m}$ nasıl elde edilir?

> **Çözüm (derste verilmedi):** $X = k$ olması için $k$-ıncı deneme $m$-inci başarı olmalı, ilk $k-1$ denemede tam $m-1$ başarı bulunmalıdır. İlk $k-1$ denemede $m-1$ başarının yeri $\binom{k-1}{m-1}$ farklı biçimde seçilir. Her böyle dizinin olasılığı, toplam $m$ başarı ve $k-m$ başarısızlık içerdiği ve denemeler bağımsız olduğu için $p^m(1-p)^{k-m}$'dir. Çarpım formülü verir.

**Soru 4** (derste sözlü, 01:44:30 ve 02:13:07): $X \sim \mathrm{Uniform}(a,b)$ için yoğunluktan CDF'yi, ortalamayı ve varyansı türetin.

> **Çözüm (derste verilmedi):** $a \le x < b$ için $F_X(x) = \int_a^x \frac{1}{b-a}\,du = \frac{x-a}{b-a}$; $x < a$ için 0, $x \ge b$ için 1. $E[X] = \int_a^b \frac{x}{b-a}\,dx = \frac{b^2 - a^2}{2(b-a)} = \frac{a+b}{2}$. $E[X^2] = \int_a^b \frac{x^2}{b-a}\,dx = \frac{b^3 - a^3}{3(b-a)} = \frac{a^2 + ab + b^2}{3}$. $\mathrm{Var}(X) = \frac{a^2+ab+b^2}{3} - \frac{(a+b)^2}{4} = \frac{(b-a)^2}{12}$.

**Soru 5** (ekrandan, 01:55:00): $X$'in PDF'si $0 \le x \le 1$ için $f_X(x) = 2x$'tir. $E[X]$ ve $\mathrm{Var}(X)$'i bulun.

> **Çözüm (derste verildi):** $E[X] = \int_0^1 2x^2\,dx = 2/3$; $E[X^2] = \int_0^1 2x^3\,dx = 1/2$; $\mathrm{Var}(X) = 1/2 - (2/3)^2 = 1/18$.

**Soru 6** (ekrandan, 02:05:00): $X \sim \mathrm{Uniform}(0,1)$ ve $Y = e^X$ olsun. $Y$'nin PDF'sini bulun.

> **Çözüm (derste verildi):** $Y \in [1, e]$; $g(x) = e^x$ kesin artan, $g'(x) = e^x$, $x = \ln y$, $f_X = 1$. $f_Y(y) = \dfrac{f_X(\ln y)}{|e^{\ln y}|} = \dfrac{1}{y}$, $1 \le y \le e$.

## Dersin Toparlaması

Ders, kesikli rastgele değişkenlerde PMF ile CDF arasındaki ilişkiyi pekiştirerek başladı: PMF tek tek ağırlıkları, CDF birikimli toplamı verir; biri toplamayla, diğeri farkla birbirine dönüşür ve kesikli CDF bir basamak fonksiyonudur. Ardından önceki haftanın özel kesikli dağılımları her birinin arkasındaki rastgele deney üzerinden tekrar edildi (Bernoulli, geometrik, binom, Pascal, hipergeometrik), Poisson dağılımı yeni olarak eklendi ve büyük $n$, küçük $p$ için binomun $\lambda = np$ ile Poisson'a yaklaşıklanmasının hesaplama açısından neden yararlı olduğu anlatıldı.

İkinci bölümde sürekli rastgele değişkenlere geçildi: tek noktanın olasılığı sıfırdır, olasılık yoğunluk fonksiyonunun integralidir, PDF CDF'nin türevidir. Düzgün dağılım, sürekli beklenen değer ve varyans (LOTUS dahil) ile dönüşüm yöntemi örneklerle işlendi. Sonraki derslerde üstel, normal ve gamma gibi diğer özel sürekli dağılımlar ile karma rastgele değişkenler işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
