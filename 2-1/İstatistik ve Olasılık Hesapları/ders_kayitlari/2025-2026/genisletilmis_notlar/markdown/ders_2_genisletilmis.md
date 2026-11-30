# Ders 2 Genişletilmiş Notu: Sürekli Dağılımlar, Karışık Rastgele Değişkenler ve Ortak Dağılımlara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sürekli Rastgele Değişkenlerin Tekrarı
- 2. Önemli Sürekli Dağılımlar
- 3. Karışık Rastgele Değişkenler
- 4. Dirac Delta "Fonksiyonu"
- 5. Genelleştirilmiş PDF
- 6. Dağılımların Gerçek Dünya Uygulamaları ve Bölüm Özeti
- 7. Ortak Dağılımlar: İki Rastgele Değişken
- Örnek Sorular

## 1. Sürekli Rastgele Değişkenlerin Tekrarı

Ders, Zoom üzerinden, slaytlar ekranda paylaşılarak ve büyük ölçüde İngilizce anlatıldı. Hoca slaytların üzerine kalemle not alıp çizim yaptı. İlk bölümde bir önceki derste başlanan "Continuous Random Variables and Their Distributions" konusunun kısa bir tekrarı yapıldı.

### 1.1 Kütle yerine yoğunluk

Kesikli dağılımların olasılık kütleleri belirli, ayrık değerlerdedir. Sürekli rastgele değişkenlerde ise tek bir noktanın olasılığı yoktur; değişken gerçel doğrunun her yerinde ya da bir aralıkta tanımlıdır. Sürekli rastgele değişkenin bir **yoğunluğu** (density, PDF) vardır ve bu yoğunluk birikimli dağılım fonksiyonunun (CDF) türevidir:

$$f_X(x) = \frac{d}{dx}F_X(x)$$

Genel kural şudur: kesikli durumda toplanan her şey sürekli durumda **integre edilir**.

- Yoğunluğun bütün gerçel doğru üzerindeki integrali 1'dir: $\int_{-\infty}^{\infty} f_X(x)\,dx = 1$.
- $X$'in $a$ ile $b$ arasında olma olasılığı: $P(a \le X \le b) = \int_a^b f_X(x)\,dx$.
- CDF, yoğunluğun $-\infty$'dan $x$'e integralidir: $F_X(x) = \int_{-\infty}^{x} f_X(u)\,du$.

### 1.2 Beklenen değer, varyans ve fonksiyonun beklenen değeri

Beklenen değer $x$ ile yoğunluğun çarpımının $-\infty$'dan $+\infty$'a integralidir:

$$E[X] = \int_{-\infty}^{\infty} x f_X(x)\,dx$$

Varyans $\mathrm{Var}(X) = E[(X-\mu_X)^2]$ ya da ikinci biçimiyle $\mathrm{Var}(X) = E[X^2] - \mu_X^2$'dir. Bir $g(X)$ fonksiyonunun beklenen değeri istendiğinde $x$ yerine $g(x)$ integre edilir:

$$E[g(X)] = \int_{-\infty}^{\infty} g(x) f_X(x)\,dx$$

### 1.3 Dönüşüm yönteminin hatırlatılması

Önceki derste görülen dönüşüm yöntemi de hatırlatıldı. $X$ sürekli bir rastgele değişken ve $Y = g(X)$ başka bir rastgele değişken olsun; amaç $Y$'nin yoğunluğunu bulmaktır. $g$ monoton olduğunda yoğunluk, $g$'nin türevinin mutlak değeri kullanılarak bulunur. $g$ monoton değilse tanım bölgesi $n$ parçaya ayrılır ve yoğunluk bu parçalar üzerinden **toplanarak** hesaplanır. <!-- BELİRSİZ: Dönüşüm formülünün anlatıldığı kısım (00:16–00:18) altyazıda büyük ölçüde bozuk; formülün tam hâli karelerde görülmedi. -->

> **Ek bilgi (derste anlatılmadı):** Bu yöntemin standart biçimi, $g$ monoton ve türevlenebilir iken $f_Y(y) = \frac{f_X(x_1)}{|g'(x_1)|}$ ($x_1 = g^{-1}(y)$), $g$ monoton değilse $f_Y(y) = \sum_{k} \frac{f_X(x_k)}{|g'(x_k)|}$ (toplam, $g(x_k) = y$ olan bütün $x_k$ kökleri üzerinden) şeklindedir.

## 2. Önemli Sürekli Dağılımlar

### 2.1 Düzgün (uniform) dağılım

Slayttaki örnek: $X \sim \mathrm{Uniform}(a,b)$ için PDF ve CDF'yi bulun (ekrandan, 00:15:00).

$$f_X(x) = \begin{cases} \dfrac{1}{b-a}, & a < x < b \\ 0, & \text{diğer} \end{cases}
\qquad
F_X(x) = \begin{cases} 0, & x < a \\ \dfrac{x-a}{b-a}, & a \le x < b \\ 1, & x \ge b \end{cases}$$

Yoğunluk $a$ ile $b$ arasında sabittir; formülde $x$ geçmez. Bu yüzden CDF bu aralıkta bir doğrudur. Ortalama, varyans ve CDF bu yoğunluktan integral alınarak hesaplanabilir.

### 2.2 Üstel (exponential) dağılım

$X \sim \mathrm{Exponential}(\lambda)$ ise PDF'si şöyledir (ekrandan, 00:20:00):

$$f_X(x) = \begin{cases} \lambda e^{-\lambda x}, & x > 0 \\ 0, & \text{diğer} \end{cases}$$

Dağılım yalnız pozitif $x$ için tanımlıdır; negatif $x$ için yoğunluk 0'dır. Slayttaki grafikte mavi eğri $\lambda = 1$, kırmızı eğri $\lambda = 2$, yeşil eğri $\lambda = 0.5$ içindir. Hepsinde değer, $x$ arttıkça üstel olarak azalır. Slayttaki özellikler:

- Ortalama: $E[X] = \dfrac{1}{\lambda}$
- Varyans: $\mathrm{Var}(X) = \dfrac{1}{\lambda^2}$
- CDF: $F_X(x) = 1 - e^{-\lambda x}$, $x \ge 0$

Hoca, ortalama, varyans ve CDF'yi integral alarak kendinizin bulmasını alıştırma olarak önerdi. Üstel dağılımda olasılık hesabı kolaydır, çünkü kapalı biçimli bir CDF vardır: her seferinde integral almak yerine CDF değerleri birbirinden çıkarılarak olasılıklar bulunur.

**Belleksizlik özelliği.** Üstel dağılım belleksizdir (ekrandan, 00:20:00):

$$P(X > s + t \mid X > s) = P(X > t)$$

$X$'in $s$'den büyük olduğunun bilinmesi, $s + t$'den büyük olma olasılığını değiştirmez; bu, $X$'in $t$'den büyük olma olasılığına eşittir. Bekleme süreleri açısından düşünüldüğünde, şimdiye kadar beklemiş olmak kalan bekleme hakkında hiçbir şeyi değiştirmez.

### 2.3 Normal dağılım

Normal dağılım önemlidir ve çan biçimindedir. İki parametresi vardır ve $X \sim N(\mu, \sigma^2)$ biçiminde yazılır: $\mu$ merkez, $\sigma$ standart sapma, $\sigma^2$ varyanstır. Yoğunluğu (ekrandan, 00:25:00):

$$f_X(x) = \frac{1}{\sigma\sqrt{2\pi}} \exp\left(-\frac{(x-\mu)^2}{2\sigma^2}\right)$$

Slayttaki grafikte:

- Mavi eğri: ortalaması 0, varyansı 1 olan normal dağılım.
- Kırmızı eğri: varyansı maviyle aynı (1), ortalaması 1. Ortalama değişince tepe noktası kayar.
- Yeşil eğri: ortalaması $-1$, varyansı 1'den büyük. Varyans grafiğin ne kadar yayıldığını gösterir; yeşil eğri daha basık ve geniştir.

Hoca slayttaki grafik açıklamasının (legend) bozuk göründüğünü belirtip üzerini çizdi (ekrandan, 00:30:00). Özellikler:

- Ortalama: $E[X] = \mu$
- Varyans: $\mathrm{Var}(X) = \sigma^2$
- $\mu$ etrafında simetrik

Yani ortalama ve varyans zaten parametre olarak verilmiştir. $\mu$'ye bazen doğrudan "mean" denir.

### 2.4 Standart normal dağılım

Normal dağılımın ne yazık ki güzel, kapalı biçimli bir CDF'si yoktur. Bu yüzden iyi bilinen bir normal dağılımın CDF değerleri hesaplanıp tablolaştırılmıştır; diğer normal dağılımların değerleri bundan elde edilir. Bu dağılıma **standart normal** denir. Standart normal de bir normal dağılımdır; genellikle $Z$ ile gösterilir, ortalaması 0, varyansı 1'dir: $Z \sim N(0,1)$.

Standart normalin CDF'si için özel bir sembol kullanılır: $F$ yerine büyük $\Phi$ (ekrandan, 00:25:00):

$$\Phi(x) = P(Z \le x) = \int_{-\infty}^{x} \frac{1}{\sqrt{2\pi}} e^{-t^2/2}\,dt$$

Hoca bu tanımın ezberlenmesi gerekmediğini, çünkü yalnızca CDF kuralının uygulanması olduğunu söyledi: normal yoğunlukta $\mu$ yerine 0, $\sigma^2$ yerine 1 konur ve $-\infty$'dan $x$'e integral alınır. İntegralin sınırında $x$ kullanıldığı için integral değişkeni olarak $u$, $t$ ya da $y$ gibi başka bir harf kullanılır. Bu bir kukla (dummy) değişkendir ve integral alındıktan sonra ortadan kalkar.

> **Hocanın vurgusu:** Standart normalin CDF'si bilinirse karşılık gelen herhangi bir normal dağılımın CDF'si elde edilebilir, tersi de geçerlidir.

> **Ek bilgi (derste anlatılmadı):** Bu dönüşüm standartlaştırma ile yapılır: $X \sim N(\mu,\sigma^2)$ ise $Z = \frac{X-\mu}{\sigma} \sim N(0,1)$ ve $F_X(x) = \Phi\left(\frac{x-\mu}{\sigma}\right)$.

### 2.5 Gama dağılımı

Gama dağılımının iki parametresi vardır: $\alpha$ ve $\lambda$. $X \sim \mathrm{Gamma}(\alpha, \lambda)$ biçiminde yazılır. Yoğunluğu oldukça karmaşıktır (hoca ezbere bilmediğini söyledi); yalnız pozitif $x$ için tanımlıdır (ekrandan, 00:35:00):

$$f_X(x) = \begin{cases} \dfrac{\lambda^\alpha x^{\alpha-1} e^{-\lambda x}}{\Gamma(\alpha)}, & x > 0 \\ 0, & \text{diğer} \end{cases}
\qquad \text{burada} \quad \Gamma(\alpha) = \int_0^\infty t^{\alpha-1} e^{-t}\,dt$$

$\alpha$ ve $\lambda$ değiştikçe dağılımın şekli değişir. Slayttaki grafikte $\lambda = 1$ iken $\alpha = 2$ ve $\alpha = 3$ için eğriler görülüyor. Hoca grafiğin açıklamasının karışık olduğunu belirtti. Özellikler:

- Ortalama: $E[X] = \dfrac{\alpha}{\lambda}$
- Varyans: $\mathrm{Var}(X) = \dfrac{\alpha}{\lambda^2}$
- Özel durumlar: $\mathrm{Gamma}(1, \lambda) = \mathrm{Exponential}(\lambda)$ ve $\mathrm{Gamma}(n/2, 1/2) = \chi^2_n$

$\alpha = 1$ alınırsa üstel dağılım elde edilir; yani üstel dağılım gamanın özel bir durumudur. Gama, üstel değişkenlerin toplamıyla da ilişkilidir. Gama ayrıca ki-kare dağılımıyla ilişkilidir; ki-kare dağılımı henüz işlenmedi, ileride bakılabilir.

Dağılımın adı gama fonksiyonundan gelir. Bu da karmaşık bir fonksiyondur; tam sayılarda faktöriyele çok benzer. Kesin tanımına ve kullanımına kitaptan bakılabilir.

> **Ek bilgi (derste anlatılmadı):** Pozitif tam sayılar için $\Gamma(n) = (n-1)!$'dir. Ayrıca $n$ tane bağımsız $\mathrm{Exponential}(\lambda)$ değişkeninin toplamı $\mathrm{Gamma}(n,\lambda)$ dağılımına uyar; hocanın "gama üstellerin toplamı gibidir" sözü bu ilişkiyi anlatır.

### 2.6 Dağılımların karşılaştırması

Bir slaytta farklı sürekli dağılımlar aynı grafikte gösterildi. Düzgün dağılım iki çizgiyle (sabit 0.5 değeriyle) gösterilmişti; mavi eğri üstel dağılım, yani $\alpha = 1$ olan gama dağılımıydı (ikisi aynı şeydir); kırmızı eğri normal, yeşil eğri gama dağılımıydı. Hoca grafiğin pek iyi olmadığını belirtti.

## 3. Karışık Rastgele Değişkenler

Şimdiye kadar önce kesikli, sonra sürekli rastgele değişkenler öğrenildi. Şimdi **karışık** (mixed) rastgele değişkenlere geçildi.

### 3.1 Tanım

Karışık rastgele değişkenin CDF'si hem kesikli hem sürekli bileşen içerir (ekrandan, 00:40:00):

$$F_X(x) = C(x) + D(x)$$

Burada $C(x)$ sürekli bir fonksiyon, $D(x)$ ise kesikli bir dağılımdan gelen bir **basamak fonksiyonudur**.

### 3.2 Hatırlatma: kesikli değişkenin CDF'si bir basamak fonksiyonudur

Bunun ne demek olduğunu görmek için kesikli rastgele değişkenler hatırlatıldı. Kesikli değişkenin CDF'si $x$'ten küçük ya da eşit bütün $x_i$ değerleri üzerinden olasılıkların toplamıdır:

$$F_X(x) = \sum_{x_i \le x} P(X = x_i)$$

Hoca tahtada bir örnek çizdi: $X$; $-1$, $0$ ve $2$ değerlerini alsın; olasılıklar $P(X=-1) = 0.2$, $P(X=0) = 0.5$, $P(X=2) = 0.3$ olsun. Bu, olasılık kütle fonksiyonudur (PMF). CDF çizildiğinde:

- $-1$'e kadar CDF 0'dır.
- $x = -1$'de 0.2'ye sıçrar ve $x = 0$'a kadar değişmez.
- $x = 0$'da 0.5 daha sıçrayarak 0.7 olur.
- $x = 2$'de bir sıçrama daha olur (1'e çıkar); aralarda CDF sabittir.

Grafik basamaklara benzer; bu yüzden kesikli değişkenin CDF'sine basamak fonksiyonu denir. Sıçrama noktaları, ayrık noktalardaki olasılık kütlelerini gösterir.

### 3.3 Örnek: 0'da kütle, (0,1)'de düzgün

Bir rastgele değişkenin hem kesikli hem sürekli bileşeni olduğu bir durum düşünülsün. Slayttaki örnek (ekrandan, 00:40:00):

$$X = \begin{cases} 0, & 0.3 \text{ olasılıkla} \\ \mathrm{Uniform}(0,1), & 0.7 \text{ olasılıkla} \end{cases}$$

0 ile 1 arasında $X$ düzgün dağılır ve bu kısmın olasılığı 0.7'dir; bu sürekli kısımdır. Ayrıca 0 noktasında 0.3 olasılıklı bir kütle vardır. CDF şöyle oluşur:

- 0'dan önce hiçbir olasılık yoktur; sıfırlar toplandığı için CDF 0'dır.
- $x = 0$'da CDF birden 0.3'e sıçrar. Bu sıçrama kesikli kısımdır (grafikte "Jump: 0.3").
- 0 ile 1 arasında sürekli kısım vardır; düzgün dağılımın CDF'si bir doğru olduğu için CDF doğrusal artar.
- 1'den sonra yeni olasılık yoktur; toplam olasılık 1'e ulaştığı için CDF 1'dir.

### 3.4 Beklenen değer

Karışık değişkenin beklenen değeri, her bileşenin beklenen değer katkısının toplamıdır (ekrandan, 00:50:00):

$$E[X] = \int_{-\infty}^{\infty} x\,c(x)\,dx + \sum_i x_i P(X = x_i)$$

İlk terim sürekli kısmın katkısıdır; küçük $c(x)$, sürekli kısmın yoğunluğudur. İkinci terim kesikli kısmın, yani nokta kütlelerinin katkısıdır.

## 4. Dirac Delta "Fonksiyonu"

Karışık rastgele değişkenleri daha iyi ifade etmenin yollarını bulmak için Dirac delta fonksiyonunu öğrenmek gerekir.

### 4.1 Birim basamağın "türevi"

Fikir, birim basamak fonksiyonunun türevini alarak yeni bir nesne elde etmektir (ekrandan, 00:55:00):

$$\delta(x) = \frac{d}{dx}u(x), \qquad u(x) = \begin{cases} 1, & x \ge 0 \\ 0, & x < 0 \end{cases}$$

$u(x)$'e **birim basamak fonksiyonu** denir: $x = 0$'da 0'dan 1'e bir basamak çıkılır. Basamak birim büyüklüktedir.

Türevi parça parça düşünelim:

- $x < 0$ iken $u(x) = 0$ sabittir; sabitin türevi 0 olduğu için $-\infty$'dan 0'a kadar $\delta(x) = 0$.
- $x \ge 0$ iken $u(x) = 1$ sabittir; yine türev 0'dır, 0'dan $+\infty$'a kadar $\delta(x) = 0$.
- İlginç olan $x = 0$'dır. Türev, fonksiyonun o noktada ne kadar değiştiğini söyler. $x = 0$'da fonksiyon bir anda 0'dan 1'e çıkar. Değişim sıfırdan farklı ama anlık olduğu için türev "sonsuz" olur.

Slayttaki temel özellikler (ekrandan, 00:55:00):

1. $\delta(x) = 0$ ($x \ne 0$); $x = 0$'da "$\infty$".
2. Her $\varepsilon > 0$ için $\int_{-\varepsilon}^{\varepsilon} \delta(x)\,dx = 1$.
3. Doğrusal birleşim $\sum_k a_k \delta(x - x_k)$ nokta kütlelerini modeller.

İkinci özelliğin sezgisi şudur: herhangi bir negatif değerden herhangi bir pozitif değere giderken bu basamağın üzerinden geçilir. Delta her yerde 0, yalnız 0'da sonsuzdur; integralde sonsuz bir değer neredeyse sıfır genişlikle çarpılır ve sonuç basamağın yüksekliği olan 1'dir. Grafik gösteriminde delta, 0 noktasında yüksekliği 1 olarak etiketlenmiş bir okla çizilir.

### 4.2 Neden öğreniyoruz?

Karışık ve kesikli değişkenlerin CDF'lerinde basamaklar vardır. Normalde türev tanımlamak için fonksiyonun sürekli olması gerekir. Bu sıçrama noktalarında fonksiyon sürekli değildir. Dirac delta bu basamakları modeller ve sıçrama noktalarındaki "türevi" verir.

### 4.3 Çalışma tanımı

Her sürekli $g$ fonksiyonu ve her $x_0$ değeri için (ekrandan, 00:55:00):

$$\int_{-\infty}^{\infty} g(x)\,\delta(x - x_0)\,dx = g(x_0)$$

Açıklama: $-\infty$'dan $+\infty$'a kadar $\delta(x - x_0)$ her yerde sıfırdır; dolayısıyla $g(x)$ her yerde sıfırla çarpılır. Tek istisna $x = x_0$'dır: orada $x - x_0 = 0$ olur ve deltanın integral katkısı 1'dir. Bu noktada $g(x)$ yerine $g(x_0)$ gelir; sonuç $g(x_0)$'dır.

### 4.4 Nokta kütleleri

Bir başka özellik: deltaların doğrusal birleşimi alınırsa, yani her $\delta(x - x_k)$ bir $a_k$ gerçel sayısıyla çarpılıp $k$ üzerinden toplanırsa, $\sum_k a_k \delta(x - x_k)$ nokta kütlelerini modeller. Kesikli olasılıklar da nokta kütleleridir.

## 5. Genelleştirilmiş PDF

### 5.1 Kesikli ve sürekli değişkenlerin birleştirilmesi

Dirac delta ile **genelleştirilmiş bir olasılık yoğunluk fonksiyonu** tanımlanabilir. Böylece kesikli ve sürekli rastgele değişkenlerin teorisi birleştirilir, ama delta fonksiyonlarını kullanmak gerekir (ekrandan, 01:05:00).

**Kesikli değişken, delta fonksiyonlarıyla.** $X$'in PMF'si $p_k = P(X = x_k)$ olsun; $x_k$ noktalarında nokta kütleleri vardır. Normalde kesikli değişkenlerin PDF'si yoktur, PMF'si vardır. Şimdi kesikli değişken için de yoğunluk tanımlanır:

$$f_X(x) = \sum_k p_k\,\delta(x - x_k)$$

Bütün olası $k$ değerleri üzerinden toplanır; toplamın içinde $k$'deki olasılık ve $\delta(x - x_k)$ vardır. Delta $x_k$ dışında her yerde sıfırdır.

Artık bir PDF olduğu için sürekli değişkenlerin integral araçları kesikli değişkenlerde de kullanılabilir:

$$P(X \in B) = \int_B f_X(x)\,dx = \sum_{x_k \in B} p_k, \qquad E[X] = \int_{-\infty}^{\infty} x f_X(x)\,dx = \sum_k x_k p_k$$

Yani $X$'in bir $B$ kümesinde olma olasılığı, yoğunluğun bu küme üzerindeki integralidir ve bilinen toplam formülünü verir. Beklenen değer de bilinen kesikli beklenen değeri verir. Kısacası, $X$ kesikli olsa bile bir yoğunluk yazılabilir.

**Sürekli değişken, olağan PDF ile.** Delta yoktur; $f_X(x)$ gerçek bir fonksiyondur. Yoğunluk doğrudan buraya gelir, hiçbir şey değişmez.

**Karışık değişken, iki kısmıyla.** Genel biçim:

$$f_X(x) = \underbrace{\sum_k a_k\,\delta(x - x_k)}_{\text{kesikli sıçramalar}} + \underbrace{g(x)}_{\text{sürekli kısım}}$$

Kesikli kısım için bütün $k$'ler üzerinden $a_k$ olasılık değerleri ve $\delta(x - x_k)$ toplanır; sürekli kısım için $g(x)$ yoğunluğu eklenir. Yoğunluk elde edildikten sonra birikimli dağılım bulunabilir, aralıkların olasılıkları hesaplanabilir; bu çok güçlü bir araçtır.

### 5.2 Örnek: deltalı karışık rastgele değişken

Slayttaki örnek (ekrandan, 01:10:00): $X$'in CDF'si

$$F_X(x) = \begin{cases} 0, & x < 0 \\ \frac14 + \frac12\left(1 - e^{-x}\right), & 0 \le x < 1 \\ 1, & x \ge 1 \end{cases}$$

**Türün belirlenmesi.** 0 ve 1'de sıçramalar olduğu için değişken karışıktır. Hoca CDF'yi slaytın üzerine çizdi (ekrandan, 01:20:00):

- CDF 0'a kadar 0, 1'den sonra 1'dir.
- $x = 0$'da $e^{-0} = 1$, $1 - 1 = 0$ olduğundan değer $\frac14$'tür. CDF 0'da 0'dan $\frac14$'e sıçrar; demek ki 0'da $\frac14$'lük bir nokta kütlesi vardır. Genelleştirilmiş PDF'de bu, $\frac14\delta(x)$ terimidir.
- 0 ile 1 arasında CDF $\frac14 + \frac12(1-e^{-x})$ eğrisini izleyerek artar.
- $x$ 1'e soldan yaklaşırken değer $\frac14 + \frac12(1 - e^{-1})$ olur. Bu değer derste bir öğrenci tarafından yaklaşık 0.56 olarak hesaplandı (ekranda "0.56" not edildi). 1'de CDF 1'e sıçrar.

**Slayttaki genelleştirilmiş PDF:**

$$f_X(x) = \frac14\delta(x) + \frac14\delta(x-1) + \frac12 e^{-x}u(x)$$

Hoca 0'daki $\frac14$'ün CDF'den doğrudan görüldüğünü, ama 1'deki kütlenin neden $\frac14$ olduğunu anlamadığını söyledi. İlk düşüncesi, CDF 0.56'dan 1'e sıçradığına göre 1'deki kütlenin yaklaşık $1 - 0.56 = 0.44$ olması gerektiğiydi. Konuyu kitaptan araştırmayı önerdi.

Aradan sonra hoca sürekli kısmın nereden geldiğini açıkladı: CDF'den yoğunluk elde etmek için CDF'nin türevi alınır:

$$\frac{d}{dx}\left[\frac14 + \frac12\left(1 - e^{-x}\right)\right] = \frac12 e^{-x}$$

$u(x)$ çarpanı bu yoğunluğun yalnız $x \ge 0$ için geçerli olduğunu gösterir: $x < 0$ iken $u(x) = 0$ olduğundan çarpım 0 olur. Sürekli yoğunluk aslında yalnız 0 ile 1 arasında $\frac12 e^{-x}$'tir. Hoca, öbür sınır için $-u(x-1)$ gibi bir basamak terimi eklenebileceğini, ama zaten $\delta(x-1)$ terimi olduğu için bunun gereksiz göründüğünü söyledi.

**$P(X > 0.5)$ hesabı.** Genelleştirilmiş PDF elde edildikten sonra olasılıklar iki yoldan hesaplanabilir (ekrandan, 01:25:00):

$$P(X > 0.5) = 1 - F_X(0.5) = \frac14 + \frac12 e^{-0.5} \approx 0.553 \qquad \text{ya da} \qquad \int_{0.5}^{\infty} f_X(x)\,dx$$

Ara adım (ara adım eklendi): $F_X(0.5) = \frac14 + \frac12 - \frac12 e^{-0.5} = \frac34 - \frac12 e^{-0.5}$, dolayısıyla $1 - F_X(0.5) = \frac14 + \frac12 e^{-0.5} \approx 0.25 + 0.3033 = 0.553$.

**Slayttaki momentler:** $E[X] = \frac14 \cdot 0 + \frac14 \cdot 1 + \frac12 \cdot 1 = \frac34$, $\mathrm{Var}(X) = \frac{11}{16}$ (ekrandan, 01:10:00).

> **Ders sonrası not:** Hoca aradan sonra "yaklaşımımız doğruydu, arkadaşımız yanlış bir sayı vermiş olmalı, sıçrama yaklaşık $\frac14$'e çıkıyor" dedi. Python ile kontrol edildiğinde $F_X(1^-) = \frac14 + \frac12(1 - e^{-1}) \approx 0.566$ çıkıyor; öğrencinin değeri doğrudur. 1'deki sıçrama $1 - 0.566 = \frac14 + \frac12 e^{-1} \approx 0.434$'tür, yani hocanın ilk düşüncesi doğruydu ve slayttaki $\frac14\delta(x-1)$ katsayısı verilen CDF ile tutarsızdır. Verilen CDF'ye uyan genelleştirilmiş PDF şudur: $f_X(x) = \frac14\delta(x) + \left(\frac14 + \frac12 e^{-1}\right)\delta(x-1) + \frac12 e^{-x}\left[u(x) - u(x-1)\right]$. Burada $-u(x-1)$ terimi gereklidir; yoksa sürekli kısım 1'den sonra da devam eder ve CDF $x \ge 1$'de 1'de sabit kalmaz. Bu doğru PDF ile $E[X] \approx 0.566$ ve $\mathrm{Var}(X) \approx 0.194$ bulunur. Slayttaki $E[X] = \frac34$ ve $\mathrm{Var}(X) = \frac{11}{16}$ değerleri, sürekli kısmı sonsuza uzanan slayt PDF'sinden hesaplanmıştır ve verilen CDF'ye ait değildir. $P(X > 0.5) \approx 0.553$ sonucu ise CDF'den doğrudan hesaplandığı için doğrudur.

## 6. Dağılımların Gerçek Dünya Uygulamaları ve Bölüm Özeti

### 6.1 Hangi dağılım nerede kullanılır?

Birçok özel dağılım görüldü. Bir problemde hangi dağılımın kullanılacağını bilmek ya da tahmin edebilmek önemlidir. Slayttaki uygulamalar (ekrandan, 01:55:00):

| Dağılım | Tipik uygulamalar |
|---|---|
| Düzgün | Rastgele sayı üretimi, GPS koordinatları, yuvarlama (round-off) hataları |
| Üstel | Bekleme süreleri (müşterinin gelmesi, çağrı), radyoaktif bozunma, bileşen ömrü |
| Normal | Boy, kilo, IQ puanları; ölçüm hataları; hisse getirileri (yaklaşık) |
| Gama | Yağış miktarları, sigorta talepleri, güvenilirlik analizi |

Gama dağılımının şekli çok esnektir: iki parametresi ($\alpha$, $\lambda$) değiştirilerek çok farklı şekiller elde edilir. Bu yüzden çok farklı amaçlarla kullanılabilir.

Normal dağılım ileride öğrenilecek **merkezi limit teoreminde** de kullanılır. Slayttaki ifade şöyledir: birçok bağımsız rastgele değişkenin toplamı, tek tek dağılımları ne olursa olsun normal dağılıma yaklaşır.

> **Hocanın vurgusu:** Merkezi limit teoremi çok önemli bir teoremdir; normal dağılım ve bu konular ileride çok kullanılacaktır.

### 6.2 Bölüm özeti

Sürekli rastgele değişkenlerde kütleler yerine yoğunluklar vardır. Bir yoğunluk 1'den büyük olabilir; olasılık, yoğunluk eğrisinin altındaki alandır. Bu yüzden olasılık bulmak için yoğunluk integre edilir; beklenen değer, varyans ve CDF de integrallerle bulunur. Düzgün, üstel, normal ve gama dağılımları öğrenildi. Karışık rastgele değişkenlerle sürekli dağılımlar kesikli dağılımlarla birleştirilebilir.

## 7. Ortak Dağılımlar: İki Rastgele Değişken

Dersin son bölümünde yeni bölüme, "Joint Distributions: Two Random Variables" (Probability and Statistics, Chapter 5) konusuna geçildi (ekrandan, 02:00:00).

### 7.1 Motivasyon

Ortak dağılımlarda birden fazla rastgele değişken vardır: iki, üç ya da daha fazla. Gerçek dünyada birçok problemde birbiriyle ilişkili birden fazla rastgele değişkeni birlikte incelemek gerekir. Hocanın örneği: bir ailedeki kişi sayısı, hane geliri ve aile üyelerinin yaşları. Ailede daha çok kişi varsa gelir de daha yüksek olabilir; aile üyeleri daha yaşlıysa gelir yine daha yüksek olabilir. Bu tür ilişkiler ortak dağılımlarla incelenir.

### 7.2 Ortak PMF

Önce kesikli durumla, yani olasılık kütleleriyle başlandı. İki kesikli rastgele değişken $X$ ve $Y$'nin **ortak olasılık kütle fonksiyonu** (ekrandan, 02:05:00):

$$P_{XY}(x,y) = P(X = x, Y = y)$$

Gösterimde virgül "ve" anlamına gelir. Bu ifade "$X$ rastgele değişkeninin küçük $x$ değerini alması **ve** $Y$ rastgele değişkeninin küçük $y$ değerini alması olasılığı" diye okunur; ikisinin birlikte doğru olması istenir. Özellikler:

1. Her $(x,y)$ için $P_{XY}(x,y) \ge 0$.
2. $\sum_{(x_i,y_j) \in R_{XY}} P_{XY}(x_i, y_j) = 1$.

İki değişken olduğu için olası değerler artık çiftlerdir: $X = x_0$, $Y = y_0$; $X = x_0$, $Y = y_1$ vb. Genellikle yalnız olasılığın sıfırdan büyük olduğu çiftlerle ilgilenilir; **ortak değer kümesi** şöyledir:

$$R_{XY} = \{(x,y) \mid P_{XY}(x,y) > 0\}$$

Ortak PMF üç boyutlu bir uzayda görselleştirilebilir: bir eksende $X$, bir eksende $Y$, düşey eksende $P_{XY}(x,y)$ olasılığı vardır ve her $(x,y)$ çiftinin üzerinde olasılığı kadar yükseklikte bir nokta çizilir (slaytta "3D visualization of joint PMF").

### 7.3 Marjinal PMF

Ortak olasılıklar bilinirse tek tek değişkenlerin olasılıkları ve dağılımları elde edilebilir. Bunlara **marjinal** dağılım denir; burada "tek tek" (individual) ile "marjinal" aynı anlamdadır. Marjinal dağılım, diğer değişken üzerinden toplanarak bulunur:

$$P_X(x) = \sum_{y} P_{XY}(x, y)$$

$Y$'nin bütün olası değerleri üzerinden ortak olasılık toplanır; böylece $Y$'den "kurtulunur" ve sonuçta yalnız $X$ kalır. Hoca bunu $Y = 0, 1, 2$ değerleri üzerinden toplama yaparak gösterdi.

### 7.4 Ortak CDF

Benzer şekilde **ortak birikimli dağılım fonksiyonu** tanımlanır (ekrandan, 02:15:00):

$$F_{XY}(x,y) = P(X \le x, Y \le y)$$

Yine virgül "ve" demektir; $X \le x$ ve $Y \le y$ koşullarının ikisi de sağlanmalıdır. Grafikte $(x,y)$ noktasının sol alt bölgesi, yani $x$'in $X$ için, $y$'nin $Y$ için üst sınır olduğu bölge taranır. Hoca bu bölgenin $-\infty$'a kadar uzandığını çizerek gösterdi. Özellikler:

- $0 \le F_{XY}(x,y) \le 1$
- $F_{XY}(-\infty, y) = 0$: $X$'in $-\infty$ ya da daha küçük olma olasılığı sıfırdır (limit alındığında $-\infty$ en küçük sayıdır).
- $F_{XY}(x, -\infty) = 0$: benzer şekilde.
- $F_{XY}(\infty, \infty) = 1$: değerler gerçel doğru üzerinde olduğu için $X$'in ve $Y$'nin $+\infty$ ya da daha küçük olması kesindir; birikmiş bütün olasılık oradadır ve toplamı 1'dir.

### 7.5 Ortak CDF'den marjinal CDF

Ortak dağılım biliniyorsa marjinal birikimli dağılımlar da elde edilebilir (ekrandan, 02:15:00):

$$F_X(x) = F_{XY}(x, \infty), \qquad F_Y(y) = F_{XY}(\infty, y)$$

Hoca birincisini sürekli durumda iki integralle gösterdi. $x$ sınırda kullanıldığı için integral değişkeni $k$ alındı:

$$F_{XY}(x,\infty) = \int_{-\infty}^{x} \left[\int_{-\infty}^{\infty} f_{XY}(k, y)\,dy\right] dk$$

Önce içteki $dy$ integrali hesaplanır. $-\infty$'dan $+\infty$'a ortak yoğunluğun $y$ üzerinden integrali, $y$'yi dışarı integre eder (marjinalleştirir) ve $X$'in marjinal yoğunluğunu verir. Sonra dıştaki integral bu yoğunluğun $-\infty$'dan $x$'e integrali, yani $F_X(x)$ olur. İkincisi de aynı şekilde gösterilebilir. Kısacası marjinal CDF'ler ortak CDF'de diğer değişkene $+\infty$ verilerek bulunur.

> **Ders sonrası not:** Hoca tahtada bir an iç integrali "$f_Y(y)$ verir" diye adlandırdı. $y$ üzerinden integral alındığında sonuç $y$'ye değil $k$'ye (yani $x$'e) bağlıdır; doğrusu, iç integral $X$'in marjinal yoğunluğu $f_X(k)$'yı verir.

### 7.6 Dikdörtgen olasılığı

Lemma 5.1 (ekrandan, 02:25:00): $x_1 \le x_2$ ve $y_1 \le y_2$ için

$$P(x_1 < X \le x_2,\; y_1 < Y \le y_2) = F_{XY}(x_2, y_2) - F_{XY}(x_1, y_2) - F_{XY}(x_2, y_1) + F_{XY}(x_1, y_1)$$

Formül karmaşık görünse de aslında köşeleri $(x_1,y_1)$, $(x_2,y_1)$, $(x_1,y_2)$, $(x_2,y_2)$ olan dikdörtgenin içindeki olasılığı verir. Ortak (sürekli) rastgele değişkenlerde olasılık hesaplamak temelde iki boyutta alan hesaplamaktır; üç boyutta hacim hesaplamak gerekeceği tahmin edilebilir.

> **Ek bilgi (derste anlatılmadı):** Formülün mantığı içerme-dışlamadır: $F(x_2,y_2)$ sol alttaki bütün bölgeyi verir; $F(x_1,y_2)$ ve $F(x_2,y_1)$ çıkarılınca dikdörtgenin solundaki ve altındaki bölgeler atılır. Sol alt köşedeki $F(x_1,y_1)$ bölgesi iki kez çıkarıldığı için bir kez geri eklenir.

### 7.7 Koşullu PMF

$Y = y_j$ verildiğinde $X = x_i$ olma olasılığı koşullu olasılıkla yazılır. Bu, ortak olasılığın (virgül "ve", yani kesişimdir) $Y$'nin marjinal olasılığına bölümüdür (ekrandan, 02:30:00):

$$P_{X|Y}(x_i \mid y_j) = P(X = x_i \mid Y = y_j) = \frac{P_{XY}(x_i, y_j)}{P_Y(y_j)}$$

Özellikler: sabit bir $y_j$ için $x_i$'ler üzerinden toplam 1'dir, $\sum_{x_i} P_{X|Y}(x_i \mid y_j) = 1$. Yani her $y_j$ için geçerli bir olasılık kütle fonksiyonu elde edilir. Yorum: $Y = y_j$ gözlendikten sonra $X$'in olasılıkları hakkındaki bilgi değişir (güncellenir).

### 7.8 Rastgele değişkenlerin bağımsızlığı

İki rastgele değişken, değer kümelerindeki **bütün** değerler için ortak olasılıkları marjinal olasılıklarının çarpımına eşitse bağımsızdır:

$$P_{XY}(x,y) = P_X(x)\,P_Y(y) \quad \text{her } x \in R_X,\; y \in R_Y \text{ için}$$

Bu koşulun denk başka gösterimleri de vardır:

- Ortak CDF marjinal CDF'lerin çarpımına eşitse: $F_{XY}(x,y) = F_X(x)F_Y(y)$, değişkenler yine bağımsızdır.
- $Y$ koşullu $X$ olasılığı koşulsuz $X$ olasılığına eşitse: $P_{X|Y}(x \mid y) = P_X(x)$, değişkenler bağımsızdır.

> **Hocanın vurgusu:** Tanımda "her değer için" bulunduğundan bütün çiftler kontrol edilmelidir: kesikli durumda bütün $(x,y)$ çiftleri, sürekli durumda da yine bütün çiftler.

## Örnek Sorular

### Soru 1: Düzgün dağılımın PDF ve CDF'si

(ekrandan, 00:15:00) $X \sim \mathrm{Uniform}(a,b)$ olsun. PDF'sini ve CDF'sini bulun.

**Çözüm (slaytta verildi):**

$$f_X(x) = \begin{cases} \frac{1}{b-a}, & a < x < b \\ 0, & \text{diğer} \end{cases} \qquad F_X(x) = \begin{cases} 0, & x < a \\ \frac{x-a}{b-a}, & a \le x < b \\ 1, & x \ge b \end{cases}$$

### Soru 2: Üstel dağılımın ortalaması, varyansı ve CDF'si

(derste sözlü, 00:21:23) $X \sim \mathrm{Exponential}(\lambda)$ için ortalamayı, varyansı ve CDF'yi integral alarak kendiniz bulun.

**Derste verilen sonuçlar:** $E[X] = 1/\lambda$, $\mathrm{Var}(X) = 1/\lambda^2$, $F_X(x) = 1 - e^{-\lambda x}$ ($x \ge 0$).

> **Çözüm (derste verilmedi):** $F_X(x) = \int_0^x \lambda e^{-\lambda u}\,du = \left[-e^{-\lambda u}\right]_0^x = 1 - e^{-\lambda x}$. Kısmi integrasyonla $E[X] = \int_0^\infty x\lambda e^{-\lambda x}\,dx = \frac1\lambda$ ve $E[X^2] = \int_0^\infty x^2 \lambda e^{-\lambda x}\,dx = \frac{2}{\lambda^2}$; dolayısıyla $\mathrm{Var}(X) = \frac{2}{\lambda^2} - \frac{1}{\lambda^2} = \frac{1}{\lambda^2}$.

### Soru 3: Deltalı karışık rastgele değişken

(ekrandan, 01:10:00) $X$'in CDF'si $F_X(x) = 0$ ($x<0$), $\frac14 + \frac12(1-e^{-x})$ ($0 \le x < 1$), $1$ ($x \ge 1$) olsun. Değişkenin türünü belirleyin, genelleştirilmiş PDF'sini yazın, $P(X > 0.5)$'i ve momentleri hesaplayın.

**Derste/slaytta verilen çözüm:** Tür: karışık (0 ve 1'de sıçramalar). Slayttaki genelleştirilmiş PDF $f_X(x) = \frac14\delta(x) + \frac14\delta(x-1) + \frac12 e^{-x}u(x)$; $P(X > 0.5) = 1 - F_X(0.5) = \frac14 + \frac12 e^{-0.5} \approx 0.553$; slayttaki momentler $E[X] = \frac34$, $\mathrm{Var}(X) = \frac{11}{16}$.

> **Çözüm (derste verilmedi, python ile doğrulandı):** Sıçramalar: 0'da $\frac14$, 1'de $1 - F_X(1^-) = \frac14 + \frac12 e^{-1} \approx 0.434$. Doğru genelleştirilmiş PDF $f_X(x) = \frac14\delta(x) + \left(\frac14 + \frac12 e^{-1}\right)\delta(x-1) + \frac12 e^{-x}[u(x) - u(x-1)]$. $P(X > 0.5) \approx 0.553$ (slaytla aynı). Momentler: $\int_0^1 x e^{-x}dx = 1 - 2e^{-1}$ ve $\int_0^1 x^2 e^{-x}dx = 2 - 5e^{-1}$ kullanılarak $E[X] = \frac12(1 - 2e^{-1}) + \frac14 + \frac12 e^{-1} = \frac34 - \frac12 e^{-1} \approx 0.566$, $E[X^2] = \frac12(2 - 5e^{-1}) + \frac14 + \frac12 e^{-1} = \frac54 - 2e^{-1} \approx 0.514$, $\mathrm{Var}(X) \approx 0.514 - 0.566^2 \approx 0.194$.

### Soru 4: Ortak PMF hesabı (Example 5.1)

(ekrandan, 02:10:00) $X$ ve $Y$'nin ortak PMF'si aşağıdaki gibidir. $P(X = 0, Y \le 1)$'i, marjinal PMF'leri bulun ve bağımsızlığı kontrol edin.

| | $Y=0$ | $Y=1$ | $Y=2$ |
|---|---|---|---|
| $X=0$ | $1/6$ | $1/4$ | $1/8$ |
| $X=1$ | $1/8$ | $1/6$ | $1/6$ |

**Derste verilen çözüm:** Olaylar ayrık olduğu için olasılıklar toplanır: $P(X=0, Y\le1) = P_{XY}(0,0) + P_{XY}(0,1) = \frac16 + \frac14 = \frac{5}{12}$. Marjinal PMF'ler ve bağımsızlık alıştırma olarak bırakıldı.

> **Çözüm (derste verilmedi, python ile doğrulandı):** Marjinaller satır ve sütun toplamlarıdır: $P_X(0) = \frac16 + \frac14 + \frac18 = \frac{13}{24}$, $P_X(1) = \frac18 + \frac16 + \frac16 = \frac{11}{24}$; $P_Y(0) = \frac16 + \frac18 = \frac{7}{24}$, $P_Y(1) = \frac14 + \frac16 = \frac{5}{12}$, $P_Y(2) = \frac18 + \frac16 = \frac{7}{24}$. Bağımsızlık: $P_X(0)P_Y(0) = \frac{13}{24}\cdot\frac{7}{24} = \frac{91}{576} \ne \frac16 = \frac{96}{576}$. Tek bir çiftte eşitlik bozulduğu için $X$ ve $Y$ bağımsız değildir.

## Dersin Toparlaması

Bu derste sürekli rastgele değişkenlerin temel araçları (yoğunluk, CDF, integralle beklenen değer ve varyans) tekrar edildikten sonra dört önemli sürekli dağılım işlendi: düzgün, üstel (belleksizlik özelliğiyle), normal (standart normal ve $\Phi$ gösterimiyle) ve gama (üstel ve ki-kare ile ilişkisiyle). Ardından CDF'si hem sürekli hem basamaklı kısım içeren karışık rastgele değişkenler tanıtıldı. Dirac delta, basamakların "türevi" olarak tanımlandı ve kesikli, sürekli ve karışık değişkenleri tek bir genelleştirilmiş PDF çatısında birleştirmek için kullanıldı. Bu bölümün örneğinde slayttaki genelleştirilmiş PDF ve momentlerin verilen CDF ile tutarsız olduğu görüldü; doğru değerler yukarıda verildi.

Son bölümde birden fazla rastgele değişkenin birlikte incelendiği ortak dağılımlara geçildi: ortak PMF, marjinal PMF, ortak CDF ve özellikleri, ortak CDF'den marjinal CDF, dikdörtgen olasılığı, koşullu PMF ve rastgele değişkenlerin bağımsızlığı. Normal dağılım ve merkezi limit teoremi ilerideki konularda sık kullanılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
