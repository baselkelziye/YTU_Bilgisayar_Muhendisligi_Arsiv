# Ders 4 Genişletilmiş Notu: Gama Dağılımı, Normal Dağılım ve Merkezi Limit Teoremi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Gama Dağılımına Dönüş
- 2. Gama Dağılımının Beklenen Değeri ve Varyansı
- 3. Gama Yoğunluğunun Şekli
- 4. Gama Olasılıklarının Hesaplanması
- 5. Normal Dağılım
- 6. Standart Normal Dağılım ve Dönüşüm
- 7. Normal Olasılıkların Hesaplanması
- 8. Örnek: Hane Geliri
- 9. Merkezi Limit Teoremi
- 10. Örnek: Disk Alanı
- 11. Merkezi Limit Teoreminin Önemi ve Binom Dağılımına Normal Yaklaşım
- 12. Süreklilik Düzeltmesi
- Örnek Sorular

## 1. Gama Dağılımına Dönüş

Ders, bir Zoom oturumunda hocanın tabletteki el yazısı notlarını paylaşmasıyla yürütüldü. Anlatım büyük ölçüde İngilizce, yer yer Türkçe açıklamalarla yapıldı.

Önceki derste sürekli olasılıklar ve önemli sürekli dağılımlar konuşulmuştu: önce düzgün (uniform) dağılım, sonra üstel (exponential) dağılım, en son da gama dağılımı. Gama dağılımı zaman için kullanılabildiği gibi fiziksel büyüklükler gibi başka şeyleri modellemek için de kullanılabilir. Esas olarak **birden fazla olayın gerçekleşmesi için geçen süreyi** modeller.

Gama dağılımının iki parametresi vardır:

- $\lambda$: üstel dağılımdaki $\lambda$ parametresiyle aynıdır (birim zamandaki olay oranı).
- $\alpha$: olay sayısıdır.

Üstel dağılım **bir** olay için bekleme süresini, gama dağılımı ise **$\alpha$ tane** olay için bekleme süresini modeller.

### 1.1 Yoğunluk fonksiyonu ve gama fonksiyonu

Olasılık yoğunluk fonksiyonu oldukça karmaşıktır; hoca bunun şu an ezberlenmesine gerek olmadığını söyledi:

$$f(x) = \frac{\lambda^\alpha}{\Gamma(\alpha)}\, x^{\alpha-1} e^{-\lambda x}, \qquad x > 0$$

Paydadaki $\Gamma$, gama fonksiyonudur; hoca dağılımın adının büyük olasılıkla buradan geldiğini söyledi. Gama fonksiyonu bir integral ile tanımlanır (ekrandan, 00:15:00):

$$\Gamma(\alpha) = \int_0^\infty x^{\alpha-1} e^{-x}\,dx, \qquad \alpha > 0$$

Bu integrale kısmi integrasyon (integration by parts) uygulanınca şu özellik elde edilir (ekrandan, 00:15:00):

$$\Gamma(\alpha + 1) = \alpha\,\Gamma(\alpha), \qquad \text{her } \alpha > 0 \text{ için}$$

Gama dağılımında $\alpha$ genel olarak herhangi bir pozitif gerçel sayı olabilir. Ama tam sayı olduğu varsayılırsa bu özellik doğrudan faktöriyeli hatırlatır:

$$\alpha \text{ tam sayı ise: } \Gamma(\alpha + 1) = \alpha!$$

Böylece $\alpha$ tam sayıyken yoğunluk formülü sadeleşir; paydadaki gama fonksiyonunun yerine faktöriyel yazılabilir: $\Gamma(\alpha) = (\alpha - 1)!$.

$\alpha = 1$ alınırsa (ekrandan, 00:15:00):

$$f(x) = \frac{\lambda^1}{\Gamma(1)}\, x^{1-1} e^{-\lambda x} = \lambda e^{-\lambda x}, \qquad x > 0$$

Bu, önceki derste görüldüğü gibi doğrudan üstel dağılımın yoğunluğudur ($\Gamma(1) = 0! = 1$).

## 2. Gama Dağılımının Beklenen Değeri ve Varyansı

Hoca $E(X)$ ve $\text{Var}(X)$'i bulmak için gama değişkeninin bir toplam olarak yazılabilmesinden yararlandı (ekrandan, 00:20:00):

$X \sim \text{Gamma}(\lambda, \alpha)$ ve $\alpha$ tam sayı ise

$$X = \underbrace{\text{Exponential}(\lambda) + \text{Exponential}(\lambda) + \dots + \text{Exponential}(\lambda)}_{\alpha \text{ tane}}$$

Yani gama rastgele değişkeni, $\alpha$ tane üstel rastgele değişkenin toplamıdır. Her iki tarafın beklenen değeri alınır. Üstel dağılımın beklenen değeri $1/\lambda$ olduğundan:

$$E(X) = \alpha \cdot \frac{1}{\lambda} = \frac{\alpha}{\lambda}$$

Varyans için üstel dağılımın varyansının $1/\lambda^2$ olduğu hatırlatıldı. Hoca burada $\alpha$'nın bir sabit olduğunu, varyanstan karesi alınarak çıkacağını söyledi ve tahtaya şunu yazdı (ekrandan, 00:25:00):

$$\text{Var}(X) = \alpha^2 \frac{1}{\lambda^2} = \frac{\alpha^2}{\lambda^2}$$

> **Ders sonrası not:** Hoca $\text{Var}(X) = \alpha^2/\lambda^2$ dedi; doğrusu $\text{Var}(X) = \alpha/\lambda^2$'dir. $X$, $\alpha$ tane **bağımsız** üstel değişkenin toplamıdır; bağımsız değişkenlerin toplamının varyansı varyansların toplamıdır: $\text{Var}(X) = \alpha \cdot \frac{1}{\lambda^2}$. Sabitin karesiyle dışarı çıkması ($\text{Var}(aY) = a^2\,\text{Var}(Y)$) yalnız tek bir değişkenin $a$ katı alındığında geçerlidir; $\alpha$ tane farklı değişkenin toplamı ile tek bir değişkenin $\alpha$ katı aynı şey değildir. Doğru formül, ders sonunda verilen "$\alpha \ge 30$ ise gama yerine normal kullanılabilir" yaklaşımında da gerekir.

## 3. Gama Yoğunluğunun Şekli

Hoca yoğunluğun $x$'e göre grafiğini $\alpha$'nın üç durumu için çizdi (ekrandan, 00:25:00):

- $\alpha = 1$: üstel dağılımdır. Eğri $x = 0$'da $\lambda$ değerinden başlar ve azalarak sıfıra yaklaşır.
- $\alpha < 1$: eğri sıfır yakınında çok yükselir (yoğunluk sonsuza gider), sonra hızla azalır ve yoğunluk sıfıra gider.
- $\alpha > 1$: eğri sıfırdan başlar, yükselir, bir tepe yapar, sonra azalır. Hoca bu durumu "ilginç" bulduğunu ve eğrinin bir ölçüde normal dağılıma benzediğini söyledi.

Gama dağılımı bu kadar farklı şekiller alabildiği için çok farklı şeyleri modellemek için kullanılabilir; zamanın yanında fiziksel büyüklükler de buna örnektir.

## 4. Gama Olasılıklarının Hesaplanması

Şimdiye kadar grafiğe bakıldı, ama olasılıkların nasıl hesaplanacağı konuşulmadı. Olasılık hesabı için CDF (birikimli dağılım fonksiyonu) gerekir, çünkü (ekrandan, 00:30:00):

$$P(a < X < b) = F(b) - F(a)$$

Ne yazık ki gama dağılımının CDF'si için analitik bir çözüm yoktur. Bu yüzden olasılık hesabı biraz sorunludur. Seçenekler şunlardır (ekrandan, 00:30:00):

- CDF değerlerini sayısal yaklaşımla hesaplayan **bilgisayar programları** kullanmak.
- **İstatistik kitaplarındaki tabloları** kullanmak.
- **Gama-Poisson formülü** kullanmak.
- İntegrali doğrudan almak. Bu durumda büyük olasılıkla kısmi integrasyon gerekir.

### 4.1 Gama-Poisson formülü

Buradaki düşünce, Poisson ve gama dağılımlarının birbiriyle ilişkili olmasıdır:

- Poisson rastgele değişkeni, verilen bir sürede gerçekleşen **nadir olay sayısıdır**.
- Gama rastgele değişkeni, $\alpha$ tane nadir olayın gerçekleşmesi için geçen **süredir**.

$T$, $\alpha$ olayın gerçekleşme süresi (gama), $X$ ise $t$ süresi içindeki olay sayısı (Poisson) olsun. "Süre $t$'den büyüktür" demek, "$t$ süresinde gerçekleşen olay sayısı $\alpha$'dan azdır" demekle eşdeğerdir. Benzer şekilde "süre en çok $t$'dir" demek, "$t$ süresinde en az $\alpha$ olay gerçekleşmiştir" demektir (ekrandan, 00:35:00):

$$P(T > t) = P(X < \alpha)$$

$$P(T \le t) = P(X \ge \alpha)$$

Poisson dağılımının formülü daha "güzel" ve hesaplaması daha kolay olduğu için gama olasılıkları bu yolla Poisson olasılıklarından hesaplanabilir. <!-- BELİRSİZ: Hoca Poisson parametresini "lambda sıfır çarpı t" gibi bir gösterimle andı (00:30:32); karede bu gösterim görülmedi. Genel olarak X'in parametresi λt'dir. -->

Hoca gama dağılımıyla ilgili çok örnek yapmadığını, kitaptaki (Baron'un kitabı) örneklere bakılmasını önerdi.

> **Ek bilgi (derste anlatılmadı):** Gama-Poisson formülü, $\alpha$ tam sayıyken gama CDF'sinin aslında sonlu bir Poisson toplamıyla yazılabileceğini gösterir: $P(T \le t) = 1 - \sum_{k=0}^{\alpha-1} e^{-\lambda t}\frac{(\lambda t)^k}{k!}$. "Analitik çözüm yok" ifadesi genel (tam sayı olmayan) $\alpha$ için geçerlidir.

## 5. Normal Dağılım

Hoca yeni ve "çok önemli" bir dağılıma, normal dağılıma geçti. Normal dağılımın iki parametresi vardır: $\mu$ ve $\sigma$ (ekrandan, 00:40:00):

$$X \sim \text{Normal}(\mu, \sigma)$$

$$f(x) = \frac{1}{\sigma\sqrt{2\pi}}\, e^{-\frac{(x-\mu)^2}{2\sigma^2}}$$

Bu sırada bir öğrenci, tahtada formülün başındaki sembolün omega gibi göründüğünü, sigma olması gerektiğini belirtti; hoca bunun sigma olduğunu doğruladı.

Yoğunluğun grafiği **çan biçimindedir** ve $\mu$ etrafında **simetriktir** (ekrandan, 00:40:00). $\sigma$'nın etkisi şöyledir:

- $\sigma$ küçüldükçe bütün olasılık $\mu$ çevresinde yoğunlaşır; eğri dar ve yüksek olur.
- $\sigma$ büyüdükçe olasılık yayılır; eğri geniş ve basık olur.

Bu dağılımın güzel tarafı parametrelerinin doğrudan ortalama ve standart sapma olmasıdır:

$$E(X) = \mu, \qquad \text{Var}(X) = \sigma^2 \quad (\sigma: \text{standart sapma})$$

## 6. Standart Normal Dağılım ve Dönüşüm

Normal dağılımın standart bir sürümü vardır. Standart normal dağılıma sahip değişken genellikle $Z$ ile gösterilir (ekrandan, 00:45:00):

$$Z \sim \text{Standard Normal} \iff Z \sim \text{Normal}(\mu = 0,\ \sigma = 1)$$

Bu değerler yukarıdaki formüle konunca $(x - \mu)$ yerine $z$, $2\sigma^2$ yerine $2$ ve $\sigma$ yerine $1$ gelir (ekrandan, 00:45:00):

$$f(z) = \frac{1}{\sqrt{2\pi}}\, e^{-z^2/2}$$

Grafik yine çan biçimli ve simetriktir; ortalaması 0, standart sapması 1'dir.

**Soru:** Standart normalin grafiğinde ortalama sıfır olduğuna göre eğrinin dikey eksene göre simetrik olması gerekmez mi? **Cevap:** Evet, eğri $z = 0$ çizgisine göre simetriktir. Eksenlerin illa sıfır noktasından geçecek şekilde çizilmesi gerekmez; karışıklık olmasın diye dikey eksen kenara çizildi. Simetri ekseni $z = 0$ olan kesik çizgidir.

### 6.1 Normalden standart normale dönüşüm

$X \sim \text{Normal}(\mu, \sigma)$ olsun. Bu değişken çok basit bir fikirle standart normale dönüştürülebilir (ekrandan, 00:50:00):

1. $X$'ten $\mu$ çıkarılır. Bu, grafiği merkeze, $\mu = 0$ noktasına kaydırır.
2. Sonuç $\sigma$'ya bölünür. Bu, standart sapmayı 1'e ölçekler.

$$Z = \frac{X - \mu}{\sigma}$$

Ters yönde de gidilebilir: $\sigma$ karşıya çarpım olarak, $\mu$ toplam olarak geçirilir:

$$X = \mu + \sigma Z$$

## 7. Normal Olasılıkların Hesaplanması

Olasılık hesabı için yine CDF gerekir: $P(a < X < b) = F(b) - F(a)$ (ekrandan, 00:55:00). Normal dağılımın yoğunluğu karmaşıktır ve CDF'si için de **analitik bir çözüm yoktur**. Seçenekler şunlardır (ekrandan, 00:55:00):

- Sayısal yaklaşım yapan **bilgisayar programları** kullanmak.
- **İstatistik kitaplarının sonundaki tabloları** kullanmak.

Kitaplardaki tablolar yalnız **standart normal dağılımın CDF'sini** verir. Nedeni şudur: $\mu$ ve $\sigma$ her değeri alabileceği için her normal dağılım için ayrı tablo yapılamaz; standart normalde ise ortalama 0 ve standart sapma 1 olarak bellidir. Standart olmayan değerler gerektiğinde $Z = (X - \mu)/\sigma$ dönüşümüyle tabloya geçilir.

Normal dağılım çok kullanıldığı için standart normal dağılımın CDF'sinin kendi sembolü vardır (ekrandan, 00:55:00):

$$\Phi(z) = P(Z \le z)$$

Hoca bu sembolün en azından bu derste bu anlama geldiğini, başka kitaplarda ya da derslerde farklı semboller kullanılabileceğini söyledi.

## 8. Örnek: Hane Geliri

Soru ekrana şöyle yazıldı (ekrandan, 01:00:00): Bir ülkede ortalama hane geliri 900 coin, standart sapma $\sigma = 200$ coin'dir. Gelirlerin normal dağıldığını varsayın. $P(600 < \text{gelir} < 1200)$ nedir?

Hoca "coin" yerine "para" denebileceğini, bunun bir oyundaki para gibi de düşünülebileceğini söyledi. Soru, geliri 600 ile 1200 coin arasında olan "orta direk"in oranını soruyor.

**Çözüm:**

- $X$: gelir, $X \sim \text{Normal}(\mu = 900, \sigma = 200)$.
- İstenen olasılık, normal eğrinin altında 600 ile 1200 arasında kalan alandır. Bu integral analitik olarak alınamadığı için soru önce standart normale dönüştürülür (ekrandan, 01:05:00):

$$z_1 = \frac{600 - 900}{200} = -1.5, \qquad z_2 = \frac{1200 - 900}{200} = 1.5$$

$$P(600 < X < 1200) = P(-1.5 < Z < 1.5) = \Phi(1.5) - \Phi(-1.5)$$

- Kitabın sonundaki tablodan $\Phi(1.5) = 0.9332$ ve $\Phi(-1.5) = 0.0668$ okunur.
- Sonuç: $0.9332 - 0.0668 = 0.8664$ (ara adım eklendi; hoca son çıkarmayı yapmadan "sonucu bulabilirsiniz" dedi). Yani hanelerin yaklaşık %86.6'sı orta gelir grubundadır. Değerler python ile doğrulandı.

> **Hocanın vurgusu:** Standart normal dağılım ve normal dağılım çok önemlidir, not alın.

### 8.1 Devam: ters CDF

Örnek şöyle devam etti (ekrandan, 01:10:00): En yoksul %3'lük haneye yiyecek kuponu (food tickets) verilecek. Hangi gelirin altındaki aileler kupon alır?

> **Ders sonrası not:** Hoca soruyu sözlü okurken bir an "%6" dedi; tahtada ve Türkçe açıklamada doğru değer %3'tür.

Soru, en yoksul %3'ün sınırının nerede olduğunu soruyor. Gelir sağa doğru artar, sola doğru gidildikçe hane yoksullaşır. Aranan $x$, solda kalan alanın 0.03 olduğu noktadır (ekrandan, 01:15:00):

$$F(x) = 0.03 \implies x = F^{-1}(0.03)$$

Burada $F^{-1}$ **ters CDF**'dir: birikimli olasılık verilir, ona karşılık gelen $x$ değeri bulunur.

**Çözüm:**

- Önce standart normalde düşünülür: $\Phi(z) = 0.03$ olan $z$ aranır, yani $z = \Phi^{-1}(0.03)$. Kitaptaki tablodan $z = -1.88$ bulunur (ekrandan, 01:15:00).
- Sonra $X = \mu + \sigma Z$ ile standart olmayana dönülür:

$$x = 900 + 200 \cdot (-1.88) = 524 \text{ coin}$$

Geliri yaklaşık 524 coin'in altında olan haneler kupon alır. (Python ile $\Phi^{-1}(0.03) \approx -1.881$, $x \approx 523.8$; tablo değeriyle sonuç 524'tür.)

## 9. Merkezi Limit Teoremi

Aradan sonra merkezi limit teoremine (Central Limit Theorem, CLT) geçildi. Hoca teoremi önce sözle yazdı (ekrandan, 01:35:00):

> Çok sayıda rastgele değişken toplandığında toplamın dağılımı yaklaşık olarak normaldir.

Sonra sembollerle ifade etti. $S_n$, $n$ tane rastgele değişkenin toplamı olsun:

$$S_n = X_1 + X_2 + \dots + X_n$$

$X_i$'ler **bağımsız** olsun ve hepsinin beklenen değeri ve varyansı aynı olsun (hoca bağımsızlık ve aynı beklenen değer/varyans koşulunu sonradan ekledi):

$$E(X_i) = \mu_0, \qquad \text{Var}(X_i) = \sigma_0^2$$

Teorem, $n \to \infty$ iken $S_n$'nin dağılımının normal dağılım olduğunu söyler (ekrandan, 01:40:00):

$$\lim_{n \to \infty} \text{distribution of } S_n = \text{Normal}(\mu = n\mu_0,\ \sigma^2 = n\sigma_0^2)$$

Hoca karışıklık olmasın diye tek değişkenin parametrelerine $\mu_0$ ve $\sigma_0$ adını verdi. Pratikte (ekrandan, 01:40:00):

$$n \ge 30 \text{ ise } n \text{ sonsuz kabul edilebilir ve merkezi limit teoremi kullanılabilir.}$$

> **Ek bilgi (derste anlatılmadı):** Teoremin kesin biçimi standartlaştırılmış toplam üzerinedir: $\dfrac{S_n - n\mu_0}{\sigma_0\sqrt{n}}$ dağılımı $n \to \infty$ iken standart normale yakınsar. $n$ sonsuza giderken $n\mu_0$ ve $n\sigma_0^2$ de büyüdüğünden, derste yazılan biçim "büyük $n$ için $S_n$ yaklaşık olarak bu normal gibi davranır" anlamında okunmalıdır. $n \ge 30$ kuralı bir pratik kuraldır; çok çarpık dağılımlarda daha büyük $n$ gerekebilir.

## 10. Örnek: Disk Alanı

Soru (ekrandan, 01:45:00): Bir sabit diskte 330 GB boş alan vardır. Bir program bir web sitesinden rastgele görüntüler indirir. Görüntülerin ortalama boyutu 1 GB, standart sapması 0.5 GB'tır. Boş alan 300 bağımsız görüntü için yeterli midir?

Hoca soruyu önce megabayt birimiyle okudu, sonra birimleri gigabayta çevirdi. Önce sezgiyle baktı: ortalama boyut 1 GB olduğuna göre 300 görüntü yaklaşık 300 GB tutar, boş alan da 330 GB civarındadır, yani büyük olasılıkla yeter. Soru bunun olasılığını soruyor.

**Çözüm:**

- Boş alanın yetmesi, görüntü boyutları toplamının 330 GB'tan küçük ya da eşit olması demektir (ekrandan, 01:45:00):

$$P(\text{boş alan yeter}) = P(\text{görüntü boyutları toplamı} \le 330 \text{ GB})$$

- Toplam $S_{300} = X_1 + X_2 + \dots + X_{300}$'dür; $X_i$, $i$'nci indirilen görüntünün boyutudur.
- $300 \ge 30$ olduğu için merkezi limit teoremi kullanılabilir (ekrandan, 01:50:00):

$$S_{300} \sim \text{Normal}\big(\mu = 300 \cdot 1 \text{ GB},\ \sigma^2 = 300 \cdot (0.5 \text{ GB})^2\big)$$

$$\mu = 300 \text{ GB}, \qquad \sigma^2 = 300 \cdot 0.25 = 75 \text{ GB}^2$$

- Standart normale dönüştürülür:

$$P(S_{300} \le 330) = \Phi\!\left(\frac{330 - 300}{\sqrt{75}}\right) = \Phi(3.46) = 0.9997$$

Değer kitaptaki tablodan okunur (ekrandan, 01:55:00). Python ile $\frac{30}{\sqrt{75}} \approx 3.464$ ve $\Phi(3.464) \approx 0.9997$ olarak doğrulandı. Yani 330 GB alanın 300 görüntüye yetme olasılığı neredeyse 1'dir.

### 10.1 Gösterim üzerine bir açıklama

Hoca bu örnekte normal dağılımı $(\mu, \sigma)$ yerine $(\mu, \sigma^2)$ ile yazdığını belirtti ve ikisinin aynı şey olduğunu açıkladı (ekrandan, 01:50:00):

$$X \sim \text{Normal}(\mu = \mu_0,\ \sigma = \sigma_0) \quad \text{ile} \quad X \sim \text{Normal}(\mu = \mu_0,\ \sigma^2 = \sigma_0^2)$$

aynı dağılımı gösterir, çünkü $\sqrt{\sigma_0^2} = \sigma_0$. Varyansla yazmak MLT'de kolaylık sağlar: hem ortalama hem varyans doğrudan $n$ ile çarpılır. Varyansın karekökü standart sapmadır; bu yüzden karıştırılmamalıdır.

Tablolarla ilgili bir soruya hoca tabloların ezberlenemeyecek kadar büyük olduğunu, ama tablo okumayı bilmenin gerektiğini söyledi; örnek olarak tabloda 3.46'nın aranıp 0.9997 değerinin bulunmasını önerdi. Tabloların belirli bir okuma düzeni vardır.

## 11. Merkezi Limit Teoreminin Önemi ve Binom Dağılımına Normal Yaklaşım

> **Hocanın vurgusu:** Merkezi limit teoremi çok önemlidir (ekrandan, 01:55:00).

Hoca bunun iki nedenini açıkladı.

**Birinci neden: toplamlar ve ortalamalar çok kullanılır.** Bir şeyin ortalaması hesaplanırken değerler toplanır ve eleman sayısına bölünür:

$$\bar{X} = \frac{1}{n} \sum_{i=1}^{n} X_i$$

$n$ büyükse ($n \ge 30$) toplam normal dağılır; $n$ bir sabit olduğundan sabit çarpı normal dağılım da normaldir. Yani pek çok ortalama yaklaşık normal dağılır. Hesaplamalarda ortalamalar çok kullanıldığı için MLT çok sık kullanılır.

**İkinci neden: bazı dağılımlar başka değişkenlerin toplamıdır.**

- Binom rastgele değişkeni, Bernoulli rastgele değişkenlerinin toplamıdır.
- Gama rastgele değişkeni, üstel rastgele değişkenlerin toplamıdır (bu derste görüldü).
- Negatif binom rastgele değişkeni, geometrik rastgele değişkenlerin toplamıdır (öğrenciler bu dağılımın derste görüldüğünü doğruladı).

Bu dağılımlar $n$ büyükken normal rastgele değişkenle yaklaşık hesaplanabilir. Örneğin gama dağılımında $\alpha \ge 30$ ise gama yerine normal kullanılabilir.

### 11.1 Binom dağılımına normal yaklaşım

Binom dağılımı (ekrandan, 02:05:00):

$$X \sim \text{Binomial}(n, p), \qquad P(X = x) = \binom{n}{x} p^x (1-p)^{n-x}$$

Sorun $\binom{n}{x}$ teriminde ortaya çıkar:

$$\binom{n}{x} = \frac{n!}{x!\,(n-x)!}$$

$n$ büyükse bu hesap zordur. Hoca tahtada $3000!$ ve $1503!$ gibi çok büyük faktöriyelleri örnek verdi (ekrandan, 02:05:00). Payın yanında paydadaki faktöriyeller de çok büyük olabilir.

Bunun yerine $n$ büyükse $X$'in normal dağıldığı varsayılabilir. Normal dağılımın parametreleri binomun bilinen beklenen değeri ve varyansından alınır (ekrandan, 02:05:00):

$$E(X) = np, \qquad \text{Var}(X) = \sigma^2 = np(1-p)$$

$$X \approx \text{Normal}\big(\mu = np,\ \sigma^2 = np(1-p)\big)$$

Hoca aynı fikrin gama ve negatif binom dağılımları için de kullanılabileceğini söyledi.

## 12. Süreklilik Düzeltmesi

Bu yaklaşımlarda dikkat edilmesi gereken bir nokta vardır: **süreklilik düzeltmesi** (continuity correction). Tahtadaki tanım (ekrandan, 02:10:00):

> Kesikli bir dağılım sürekli bir dağılımla yaklaşık hesaplanırken gerekir. Örnek: binom dağılımına normal yaklaşım.

$X$ binom, $Y$ ona yaklaşan normal dağılım olsun. Sorun şudur: kesikli dağılımlarda olasılık tek tek noktalardadır (olasılık kütle fonksiyonu), sürekli dağılımlarda ise tek bir noktanın olasılığı sıfırdır. Hoca bunu aynı grafik üzerinde binomun nokta olasılıklarını ve normal eğriyi çizerek gösterdi.

Bir $x$ değeri için $P(X = x)$ isteniyor olsun. Normal yaklaşımda karşılık gelen $P(Y = x)$ sıfırdır, çünkü normal sürekli bir dağılımdır (ekrandan, 02:15:00). Bu yüzden sürekli dağılımda $x$ bir **aralık** olarak düşünülür: $x$, sürekli dağılımda $x - \frac12$ ile $x + \frac12$ arasındaki alanla temsil edilir (ekrandan, 02:15:00):

$$\underbrace{P(X = x)}_{\text{kesikli}} \approx \underbrace{P\!\left(x - \tfrac12 < Y < x + \tfrac12\right)}_{\text{sürekli}}$$

### 12.1 Örnek: $P(X \le x)$

$P(X \le x) \approx P(Y \le x)$ yazmak **yanlıştır** (ekrandan, 02:20:00). Grafikte $x - 1$, $x$, $x + 1$ değerleri düşünülürse, $x$'in sürekli karşılığı $x + \frac12$'ye kadar uzanır. $X \le x$ koşulu $x$'i de içerdiğinden bu aralığın tamamı alınmalıdır:

$$P(X \le x) \approx P\!\left(Y \le x + \tfrac12\right)$$

### 12.2 Örnek: $P(3 < X \le 5)$

Sürekli dağılımda 3 değeri 2.5'ten 3.5'e, 4 değeri 3.5'ten 4.5'e, 5 değeri 4.5'ten 5.5'e kadar uzanır (ekrandan, 02:25:00).

- Alt sınır: $X > 3$, yani 3 dahil değildir. 3'ün aralığı 3.5'te bittiği için $Y > 3.5$ alınır (bir öğrenci de 3.5 cevabını verdi).
- Üst sınır: $X \le 5$, yani 5 dahildir. 5'in aralığı 5.5'te bittiği için $Y < 5.5$ alınır.

$$P(3 < X \le 5) \approx P(3.5 < Y < 5.5)$$

Koşul "5'ten küçük" olsaydı 5 dahil olmazdı; 5'in aralığı 4.5'ten başladığı için üst sınır 4.5 olurdu. Kısaca: "5'ten küçük" 4.5, "5'ten küçük ya da eşit" 5.5 demektir.

**Soru:** $X$ 3'ten büyük olduğu için 3.5 seçildi. Koşul "5'ten küçük" olsaydı 4.5 mi kullanılmalıydı? Tahtada 5.5 yazdığı için kafam karıştı. **Cevap:** Evet. Tahtadaki örnekte koşul "küçük ya da eşit" olduğu için 5.5 alındı. $P(3 < X < 5)$ için 5 dahil değildir ve sonuç şöyledir:

$$P(3 < X < 5) \approx P(3.5 < Y < 4.5)$$

### 12.3 Sürekli dağılımın sürekli dağılımla yaklaşımı

Süreklilik düzeltmesi **yalnız kesikli bir dağılım sürekli bir dağılımla yaklaşık hesaplanırken** kullanılır. Örneğin gama dağılımı normal ile yaklaşık hesaplanırken düzeltme gerekmez, çünkü gama da sürekli bir dağılımdır (ekrandan, 02:25:00):

$$X \sim \text{Gamma}, \quad Y \sim \text{Normal}: \qquad P(3 < X \le 5) \approx P(3 < Y < 5)$$

Değerler doğrudan kullanılır.

Bu konuyla sürekli dağılımlar bölümü (kitabın 4. bölümü) tamamlanmış oldu.

## Örnek Sorular

### Soru 1 (ekrandan, 01:00:00)

Bir ülkede ortalama hane geliri 900 coin, standart sapma 200 coin'dir. Gelirlerin normal dağıldığını varsayın. $P(600 < \text{gelir} < 1200)$ nedir?

> **Çözüm (derste verildi):** $z_1 = \frac{600-900}{200} = -1.5$, $z_2 = \frac{1200-900}{200} = 1.5$. $P = \Phi(1.5) - \Phi(-1.5) = 0.9332 - 0.0668 = 0.8664$. (Son çıkarma ara adım olarak eklendi.)

### Soru 2 (ekrandan, 01:10:00)

Aynı ülkede en yoksul %3'lük haneye yiyecek kuponu verilecektir. Hangi gelirin altındaki aileler kupon alır?

> **Çözüm (derste verildi):** $\Phi(z) = 0.03 \Rightarrow z = \Phi^{-1}(0.03) = -1.88$ (tablodan). $x = \mu + \sigma z = 900 + 200 \cdot (-1.88) = 524$ coin.

### Soru 3 (ekrandan, 01:45:00)

Bir sabit diskte 330 GB boş alan vardır. Bir program bir web sitesinden rastgele görüntüler indirir; görüntülerin ortalama boyutu 1 GB, standart sapması 0.5 GB'tır. Boş alan 300 bağımsız görüntü için yeterli midir? (Yetme olasılığını bulun.)

> **Çözüm (derste verildi):** MLT ile $S_{300} \approx \text{Normal}(\mu = 300,\ \sigma^2 = 300 \cdot 0.25 = 75)$. $P(S_{300} \le 330) = \Phi\!\left(\frac{30}{\sqrt{75}}\right) = \Phi(3.46) \approx 0.9997$.

### Soru 4 (ekrandan, 02:25:00)

$X$ binom, $Y$ ona yaklaşan normal dağılım olsun. $P(3 < X \le 5)$ normal yaklaşımla nasıl yazılır? $P(3 < X < 5)$ nasıl yazılır?

> **Çözüm (derste verildi):** Süreklilik düzeltmesiyle $P(3 < X \le 5) \approx P(3.5 < Y < 5.5)$ ve $P(3 < X < 5) \approx P(3.5 < Y < 4.5)$.

### Soru 5 (ekrandan, 02:25:00)

$X$ gama, $Y$ ona yaklaşan normal dağılım olsun. $P(3 < X \le 5)$ normal yaklaşımla nasıl yazılır?

> **Çözüm (derste verildi):** İki dağılım da sürekli olduğu için süreklilik düzeltmesi gerekmez: $P(3 < X \le 5) \approx P(3 < Y < 5)$.

## Dersin Toparlaması

Ders, sürekli dağılımlar bölümünü tamamladı. Gama dağılımı $\alpha$ olay için bekleme süresidir; tam sayı $\alpha$ için üstel değişkenlerin toplamı olarak yazılabilir ve bu yazım beklenen değer ile varyansı kolayca verir. Gama olasılıkları için CDF analitik olarak yazılamadığından bilgisayar programları, tablolar ya da Gama-Poisson formülü kullanılır. Normal dağılım, parametreleri doğrudan ortalama ve standart sapma olan simetrik çan eğrisidir. Her normal değişken $Z = (X - \mu)/\sigma$ ile standart normale dönüştürülür ve olasılıklar $\Phi$ tablosundan okunur; ters CDF sorularında ise $X = \mu + \sigma Z$ ile geri dönülür.

Merkezi limit teoremi, bağımsız ve aynı dağılımlı çok sayıda değişkenin toplamının (ve ortalamasının) yaklaşık normal dağıldığını söyler; pratikte $n \ge 30$ yeterli sayılır. Bu sayede binom, gama ve negatif binom gibi toplam olarak yazılabilen dağılımlar büyük parametrelerde normal ile yaklaşık hesaplanabilir. Kesikli bir dağılım sürekli bir dağılımla yaklaşık hesaplandığında süreklilik düzeltmesi ($\pm\frac12$) yapılmalıdır; sürekli bir dağılım başka bir sürekli dağılımla yaklaşık hesaplandığında ise düzeltme gerekmez.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
