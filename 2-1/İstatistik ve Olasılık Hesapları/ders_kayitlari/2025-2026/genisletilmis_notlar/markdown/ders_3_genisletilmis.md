# Ders 3 Genişletilmiş Notu: Ortak Dağılımlar: İki Rastgele Değişken (Kesikli ve Sürekli)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Neden Birden Fazla Rastgele Değişken?
- 2. Kesikli Ortak Dağılım: Ortak, Marjinal ve Koşullu PMF
- 3. Bağımsızlık ve Koşullu Beklenen Değer
- 4. Toplam Olasılık, Toplam Beklenen Değer ve Toplam Varyans Yasaları
- 5. İki Rastgele Değişkenin Fonksiyonları
- 6. Sürekli Ortak Dağılımlar
- 7. Sürekli Ortak Dağılım Örnekleri
- 8. Ortak CDF, Koşullu PDF/CDF ve Bağımsızlık
- 9. Sürekli Durumda Toplam Yasalar ve LOTUS
- Örnek Sorular

## 1. Neden Birden Fazla Rastgele Değişken?

Bir önceki derste iki rastgele değişken konusuna başlanmıştı; bu derste konu, slayt dizisinin "Joint Distributions: Two Random Variables" (kitabın 5. bölümü) ve ardından "Joint Continuous Random Variables" kısımlarıyla sürdürüldü (ekrandan, 00:05:00).

Hoca, gerçek hayatta tek bir rastgele değişkenle yetinmediğimizi vurguladı. Örneğin bir aileyi incelerken ailedeki kişi sayısıyla, ailenin geliriyle ve bireylerin yaşıyla ilgilenebiliriz. Gelir yaşla ilişkili olabilir; yani bu değişkenler birbirinden bağımsız değildir ve birlikte incelenmeleri gerekir. Birden fazla rastgele değişkeni birlikte incelemek için **ortak dağılım** (joint distribution) kullanılır.

Dersin genel kurgusu şudur: olaylar için daha önce kurulan kavramlar (koşullu olasılık, bağımsızlık, toplam olasılık yasası) önce kesikli rastgele değişkenlere, sonra sürekli rastgele değişkenlere taşınır. Hoca bunu "aslında kendimizi tekrar ediyoruz; mantığı olaylardan rastgele değişkenlere taşıyoruz" diye özetledi.

## 2. Kesikli Ortak Dağılım: Ortak, Marjinal ve Koşullu PMF

### 2.1 Ortak PMF

İki kesikli rastgele değişken $X$ ve $Y$ için **ortak olasılık kütle fonksiyonu** (joint PMF) şöyle tanımlanır:

$$P_{XY}(x,y) = P(X = x,\ Y = y).$$

Alışılmış özellikler yine geçerlidir: olasılıklar sıfırdan küçük olamaz ve bütün olasılıkların toplamı 1'dir. Ayrıca $X$ ve $Y$'nin birlikte alabileceği değer çiftlerinden oluşan bir **ortak değer kümesi** $R_{XY}$ tanımlanır.

Hoca ortak PMF'yi üç boyutlu uzayda canlandırdı: yatay eksenler $X$ ve $Y$'nin değerleridir; belirli $(x,y)$ noktalarında yükseklikleri olasılıklara eşit nokta kütleleri vardır.

### 2.2 Marjinal PMF

Ortak dağılımlar konuşulurken tek bir değişkenin PMF'sine **marjinal PMF** denir. Ortak PMF bireysel dağılımlar hakkındaki bütün bilgiyi içerir; marjinal, diğer değişken üzerinden toplanarak ("summing out") elde edilir (ekrandan, 00:10:00):

$$P_X(x) = \sum_{y_j \in R_Y} P_{XY}(x, y_j), \qquad P_Y(y) = \sum_{x_i \in R_X} P_{XY}(x_i, y).$$

Slayttaki şekilde $3 \times 3$'lük bir nokta ızgarasında $x = 1$ sütunundaki noktalar işaretlenmiş ve $P_X(1) = \sum_y P_{XY}(1,y)$ yazılmıştı: $X$'in 1 olma olasılığı, $x=1$ sütunundaki bütün kütlelerin toplamıdır. Hoca bunun **toplam olasılık yasasıyla** ilişkili olduğunu belirtti: $Y$'nin farklı değerleri örneklem uzayını ayrık parçalara böler ve $X = x$ olayının olasılığı bu parçalardaki olasılıkların toplamıdır.

### 2.3 Ortak CDF ve dikdörtgen olasılığı

PMF'nin yanında birikimli dağılım fonksiyonunun (CDF) da ortak sürümü vardır:

$$F_{XY}(x,y) = P(X \le x,\ Y \le y).$$

Hoca, önceki derste görülen dikdörtgen olasılık formülünü hatırlattı; formülün kendisi sürekli değişkenler kısmında yeniden ele alındı (Bölüm 8.1).

### 2.4 Koşullu PMF

İki rastgele değişkenden biri koşul olabilir. $Y = y_j$ olduğunu bildiğimizde $X$'in $x_i$ değerini alma olasılığı, koşullu olasılığın tanımından gelir (ekrandan, 00:15:00):

$$P_{X|Y}(x_i \mid y_j) = P(X = x_i \mid Y = y_j) = \frac{P_{XY}(x_i, y_j)}{P_Y(y_j)}.$$

Yani ortak olasılık, koşul olan değişkenin marjinal olasılığına bölünür. Sabit bir $y_j$ için bütün $x_i$'ler üzerinden toplanınca

$$\sum_{x_i} P_{X|Y}(x_i \mid y_j) = 1$$

elde edilir; dolayısıyla her $y_j$ için koşullu PMF geçerli bir PMF'dir. Slayttaki yorum: koşullu PMF, $Y = y_j$ gözlendikten sonra $X$ hakkındaki bilgimizi günceller. Slayttaki şekilde dış çember örneklem uzayını, içteki daire $Y = y_j$ olayını, onun içindeki küçük bölge de $X = x_i$ ile kesişimi gösteriyordu.

## 3. Bağımsızlık ve Koşullu Beklenen Değer

### 3.1 Bağımsızlık

Hoca sorudan başladı: $Y$'nin değerini bilmek, $X$'in bir değeri alma olasılığını değiştirir mi? Değiştirmiyorsa, yani

$$P(X = x \mid Y = y) = P(X = x)$$

ise $X$ ve $Y$ bağımsızdır. Aynı şey ters yönden de söylenebilir: $X$ değiştiğinde $Y$'nin olasılığı değişmiyorsa yine bağımsızlık vardır. Bu eşitlikler işlenince eşdeğer bir biçime ulaşılır:

$$P_{XY}(x,y) = P_X(x)\, P_Y(y) \quad \text{her } x \in R_X \text{ ve her } y \in R_Y \text{ için}.$$

Hoca bu eşdeğer ifadelerin (dört biçimin) hepsinin aynı anlama geldiğini, ama "her $x$ ve her $y$ için" koşulunun önemli olduğunu vurguladı: eşitliğin bazı noktalarda sağlanması yetmez.

### 3.2 Koşullu beklenen değer

$Y = y$ bildiğimizde $X$'in beklenen değeri nedir? $X$'in her değeri, koşullu olasılığıyla çarpılıp toplanır:

$$E[X \mid Y = y] = \sum_{x_i \in R_X} x_i\, P_{X|Y}(x_i \mid y).$$

Bu bir **koşullu beklenen değerdir**. Toplam bütün $x$'ler üzerinden alındığı için sonuç $x$'e bağlı değildir, ama $y$ değiştikçe değişir. Bu yüzden $E[X|Y]$ bir rastgele değişkendir ve $Y$'nin bir fonksiyonudur. Hoca bunu "$Y = y$ olduğunu bildiğimizde $X$ için yapabileceğimiz en iyi tahmin" diye yorumladı.

## 4. Toplam Olasılık, Toplam Beklenen Değer ve Toplam Varyans Yasaları

### 4.1 Toplam olasılık ve toplam beklenen değer

Rastgele değişkenler için **toplam olasılık yasası** (ekrandan, 00:20:00):

$$P(X \in A) = \sum_{y_j \in R_Y} P(X \in A \mid Y = y_j)\, P_Y(y_j).$$

Koşullu olasılık, koşulun marjinal olasılığıyla çarpılır ve bütün koşul değerleri üzerinden toplanır.

**Toplam beklenen değer yasası** (yinelenen beklenen değerler):

$$E[X] = E\big[E[X \mid Y]\big].$$

Koşullu beklenen değerin beklenen değeri alınınca $X$'in beklenen değeri elde edilir.

### 4.2 Uygulama: geometrik dağılımın beklenen değeri

Hoca bu yasanın güzel bir uygulamasını gösterdi (ekrandan, 00:20:00 ve 00:25:00). $X \sim \text{Geometric}(p)$ olsun; geometrik dağılım, Bernoulli denemelerinde (örneğin yazı-tura atışlarında) **ilk başarıya kadar** yapılan deneme sayısını modeller. Yazı (H) başarı sayılsın.

Beklenen değeri doğrudan tanımdan ve PMF'den hesaplamak geometrik seri gerektirdiği için biraz karmaşıktır. Bunun yerine **ilk atışa koşullanır**:

- İlk atışın yazı gelme olasılığı $P(H) = p$'dir ($p$, geometrik dağılımın parametresidir). Yazı gelirse ilk başarı için gereken atış sayısı tam olarak 1'dir: $E[X \mid H] = 1$.
- İlk atışın tura gelme olasılığı $P(T) = 1 - p$'dir. Bu durumda bir atış harcanmıştır. Geometrik dağılımın **hafızasızlık** özelliği nedeniyle bundan sonraki yazı için gereken atış sayısının dağılımı baştakiyle aynıdır. Bu yüzden $E[X \mid T] = 1 + E[X]$.

Toplam beklenen değer yasasıyla:

$$E[X] = E[X|H]\,P(H) + E[X|T]\,P(T) = 1 \cdot p + (1 + E[X])(1-p).$$

Bu, $E[X]$ için basit bir denklemdir. Açılırsa $E[X] = p + (1-p) + (1-p)E[X]$, yani $p\,E[X] = 1$ (ara adım eklendi) ve

$$E[X] = \frac{1}{p}.$$

### 4.3 Koşullu varyans

Koşullu varyans, bilinen varyans formülüne koşulun eklenmesiyle tanımlanır (ekrandan, 00:30:00):

$$\mathrm{Var}(X \mid Y = y) = E[X^2 \mid Y = y] - \big(E[X \mid Y = y]\big)^2.$$

### 4.4 Toplam varyans yasası

$$\mathrm{Var}(X) = E\big[\mathrm{Var}(X \mid Y)\big] + \mathrm{Var}\big(E[X \mid Y]\big).$$

Birinci terim koşullu varyansın beklenen değeri, ikinci terim koşullu beklenen değerin varyansıdır. Hoca ve slayt şu sezgiyi verdi:

- $E[\mathrm{Var}(X|Y)]$: grupların **içindeki** ortalama varyans,
- $\mathrm{Var}(E[X|Y])$: grup ortalamaları **arasındaki** varyans.

Slayttaki küçük veri kümesi (ekrandan, 00:30:00): $X$ bir kişinin boyu (cm), $Y$ ülkesi (A, B ya da C).

| Ülke | Boylar | Koşullu ortalama |
|---|---|---|
| A | 164, 165, 166 | $E[X \mid A] = 165$ |
| B | 174, 175, 176 | $E[X \mid B] = 175$ |
| C | 184, 185, 186 | $E[X \mid C] = 185$ |

Hoca ortalamaların kolayca görüldüğünü söyledi; varyansların hesaplanması ve formülün kontrolü evde yapılmak üzere bırakıldı. Bu kontrol Örnek Sorular bölümünde yapılmıştır.

## 5. İki Rastgele Değişkenin Fonksiyonları

### 5.1 $Z = g(X,Y)$'nin PMF'si

$Z$, $X$ ve $Y$'nin bir fonksiyonu olsun: $Z = g(X,Y)$. $Z$'nin $z$ değerini alma olasılığı, fonksiyonun $z$ verdiği bütün $(x_i, y_j)$ çiftlerinin ortak olasılıklarının toplamıdır (ekrandan, 00:35:00):

$$P_Z(z) = \sum_{(x_i, y_j) \in A_z} P_{XY}(x_i, y_j), \qquad A_z = \{(x_i, y_j) : g(x_i, y_j) = z\}.$$

### 5.2 İki değişkenli LOTUS

LOTUS'un beklenen değerle ilgili olduğunu hatırlatan hoca, iki değişkenli sürümünü verdi: bütün $(x,y)$ çiftleri üzerinden fonksiyon değeri olasılık kütlesiyle çarpılıp toplanır.

$$E[g(X,Y)] = \sum_{(x_i, y_j) \in R_{XY}} g(x_i, y_j)\, P_{XY}(x_i, y_j).$$

### 5.3 Beklenen değerin doğrusallığı

İlginç bir fonksiyon toplamdır: $g(X,Y) = X + Y$. Bu durumda

$$E[X + Y] = E[X] + E[Y].$$

Beklenen değer doğrusaldır. Slaytta bunun **bağımsızlıktan bağımsız olarak her zaman doğru** olduğu özellikle belirtilmişti (ekrandan, 00:35:00).

### 5.4 Örnek: maksimum ve minimum

$X$ ve $Y$ bağımsız, kesikli rastgele değişkenler; $Z = \max(X,Y)$ ve $W = \min(X,Y)$ olsun. $Z$'nin CDF'si isteniyor.

Maksimum alışılmış bir fonksiyon olmadığı için ilk bakışta kafa karıştırıcıdır; hoca bu durumda **tanımdan gitmenin** iyi bir fikir olduğunu söyledi:

$$F_Z(z) = P(Z \le z) = P\big(\max(X,Y) \le z\big).$$

İki sayının en büyüğü $z$'den küçük ya da eşitse ikisi de $z$'den küçük ya da eşittir: $P(X \le z, Y \le z)$. Bağımsızlık nedeniyle ortak olasılık marjinallerin çarpımı olur ve her çarpan bir CDF değeridir:

$$F_Z(z) = P(X \le z)\,P(Y \le z) = F_X(z)\, F_Y(z).$$

Minimum için benzer hesabın öğrencinin kendi araştırmasına bırakıldığını söyledi.

> **Ek bilgi (derste anlatılmadı):** Minimum için tümleyen olaydan gidilir: $\min(X,Y) > w$ ancak $X > w$ ve $Y > w$ ise sağlanır. Bağımsızlıkla $P(W > w) = (1 - F_X(w))(1 - F_Y(w))$, dolayısıyla $F_W(w) = 1 - (1 - F_X(w))(1 - F_Y(w))$ olur.

## 6. Sürekli Ortak Dağılımlar

### 6.1 Kesikliden sürekliye

Buraya kadar kesikli rastgele değişkenler konuşuldu. Sürekli değişkenlerde alışılmış değişiklikler yapılır (ekrandan, 00:40:00):

| Kesikli | Sürekli |
|---|---|
| PMF | PDF |
| Toplam $\sum$ | İntegral $\int$ |
| $P(X = x)$ | $f_X(x)\,dx$ |

Kesikli durumda tek tek değerlerin sıfırdan farklı olasılıkları vardır; sürekli durumda ise aralıklardan söz edilir ve aralık üzerinden integral alınır.

### 6.2 Ortak süreklilik tanımı ve özellikleri

$X$ ve $Y$, aşağıdaki çift katlı integral bütün $A$ kümeleri için $(X,Y)$'nin $A$'da olma olasılığını veriyorsa **ortak sürekli**dir:

$$P\big((X,Y) \in A\big) = \iint_A f_{XY}(x,y)\,dx\,dy.$$

Özellikler:

- $f_{XY}(x,y) \ge 0$ (hoca önce "sıfırdan farklı" deyip "negatif olmayan" diye düzeltti),
- $\iint_{\mathbb{R}^2} f_{XY}(x,y)\,dx\,dy = 1$: yoğunluğun $-\infty$'dan $+\infty$'a bütün düzlem üzerindeki integrali 1'dir.

Kesikli ortak dağılım üç boyutlu uzayda nokta kütleleri olarak canlandırılmıştı. Sürekli durumda ortak yoğunluk $f$, iki boyutlu düzlemin üzerinde bir **yüzey** oluşturur; slaytta $x, y \in [0,2]$ üzerinde, başlangıç noktası civarında 1 değerinden uzaklaştıkça sönen bir yoğunluk yüzeyi çizilmişti (ekrandan, 00:40:00). Bir bölge üzerindeki çift katlı integral, o bölgenin olasılığını, yani yüzeyin altındaki hacmi verir.

### 6.3 Marjinal ve koşullu yoğunluklar

Kesikli durumdakine benzer biçimde (ekrandan, 00:45:00):

$$f_X(x) = \int_{-\infty}^{\infty} f_{XY}(x,y)\,dy, \qquad f_Y(y) = \int_{-\infty}^{\infty} f_{XY}(x,y)\,dx.$$

$y$ üzerinden integral alınınca $X$'in marjinali elde edilir. Koşullu yoğunluk, ortak yoğunluğun koşul olan değişkenin marjinaline bölünmesidir:

$$f_{X|Y}(x|y) = \frac{f_{XY}(x,y)}{f_Y(y)}, \qquad f_{Y|X}(y|x) = \frac{f_{XY}(x,y)}{f_X(x)}.$$

Bağımsızlık: $X$ ve $Y$ bağımsızdır ancak ve ancak

$$f_{XY}(x,y) = f_X(x)\, f_Y(y).$$

Bu noktada soru olup olmadığı soruldu, ardından ara verildi.

## 7. Sürekli Ortak Dağılım Örnekleri

Aradan sonra "Joint Continuous Random Variables" slaytlarıyla örneklere geçildi.

### 7.1 Normalleştirme sabiti ve olasılık hesabı

Ortak yoğunluk $0 \le x \le 1$, $0 \le y \le 1$ için $f_{XY}(x,y) = x + cy$, diğer yerlerde 0 olsun. Yoğunluğun bütün düzlem üzerindeki integrali 1 olmalıdır. Hoca, sınırların $-\infty$ ve $+\infty$ yerine $0$ ve $1$ olmasının nedenini açıkladı: bu aralığın dışında yoğunluk sıfırdır ve sıfırın integrali de sıfırdır; o kısımlar yok sayılabilir. Bu integral hesaplanarak $c$ bulunur.

Hoca "diyelim ki $c$'yi $2/3$ bulduk" diyerek devam etti ve $P(0 \le X \le \tfrac12,\ 0 \le Y \le \tfrac12)$ olasılığını hesapladı (ekrandan, 01:05:00). Çift katlı integralde ortadan başlanır ve tek katlı integral gibi çözülür:

$$P = \int_0^{1/2}\int_0^{1/2} \left(x + \tfrac{2}{3}y\right) dx\,dy = \int_0^{1/2} \left[\frac{x^2}{2} + \frac{2xy}{3}\right]_{x=0}^{x=1/2} dy = \int_0^{1/2} \left(\frac18 + \frac{y}{3}\right) dy.$$

$x$ üzerinden integral alınınca $x$ ortadan kalkar; artık yalnız $y$ vardır. İkinci integral:

$$P = \left[\frac{y}{8} + \frac{y^2}{6}\right]_{y=0}^{y=1/2} = \frac{1}{16} + \frac{1}{24} = \frac{5}{48} \approx 0{,}104.$$

Son iki adım python ile doğrulandı. <!-- BELİRSİZ: karede son sonucun yalnız payı (3) görünüyor, paydası ekran dışında; hesaplanan değer 5/48 -->

Slayttaki integrasyon bölgesi şekli: birim kare içinde sol alt köşedeki $[0,\tfrac12] \times [0,\tfrac12]$ karesi $A$ olarak taranmıştı.

> **Ders sonrası not:** $x + cy$ yoğunluğunun birim karedeki integrali $\tfrac12 + \tfrac{c}{2}$ olduğundan normalleştirme koşulu $c = 1$ verir. $c = 2/3$ alınırsa toplam olasılık $\tfrac56$ olur, yani yoğunluk tam normalize değildir. Hoca değeri "diyelim ki" diye verdiği için örnek büyük olasılıkla yalnız çift katlı integral tekniğini göstermek amacıyla kurulmuştur. $c = 1$ ile aynı olasılık $\tfrac18$ çıkar (python ile doğrulandı).

### 7.2 Marjinal yoğunluk örneği

Ortak yoğunluk $f_{XY}(x,y) = x + \tfrac23 y$, $0 \le x, y \le 1$ olsun. $X$'in marjinalini bulmak için kurtulmak istediğimiz değişken olan $y$ üzerinden integral alınır. İntegral yine $-\infty$'dan $+\infty$'a tanımlıdır, ama $0$'dan önce ve $1$'den sonra integrand sıfır olduğu için yalnız $[0,1]$ üzerinden alınır:

$$f_X(x) = \int_0^1 \left(x + \tfrac23 y\right) dy = x + \tfrac13 \quad (0 \le x \le 1), \qquad f_X(x) = 0 \text{ diğer durumlarda}.$$

(Sonuç ifadesi ajan tarafından hesaplandı; derste yalnız yöntem gösterildi.)

> **Hocanın vurgusu:** Sınırlara çok dikkat edin; doğru sınırı kullandığınızdan emin olun. Bulduğunuz marjinal yalnız $[0,1]$ aralığında geçerlidir; bunu belirtmeli ve dışarıda 0 olduğunu yazmalısınız. Sonuç parçalı bir fonksiyondur.

$Y$'nin marjinalinin benzer şekilde bulunduğunu söyleyen hoca bu kısmı atladı.

### 7.3 Üçgen bölge

Ortak yoğunluk $f_{XY}(x,y) = c x^2 y$, $0 \le y \le x \le 1$, diğer yerlerde 0 (ekrandan, 01:10:00). İstenen: (1) $R_{XY}$ bölgesi ve $c$ sabiti, (2) $f_X(x)$ ve $f_Y(y)$.

**Bölge.** $x$ ve $y$ ikisi de $0$ ile $1$ arasındadır, ama aralarında bir ilişki vardır: $y$, $x$'ten büyük olamaz. Bu, $(0,0)$, $(1,0)$ ve $(1,1)$ köşeli, $y = x$ doğrusunun altında kalan üçgendir.

**Sabit.** Çift katlı integral yine 1 olmalıdır. Hocanın belirttiği püf nokta sınırlardır: $x$, $0$'dan $1$'e giderken $y$, $0$'dan $x$'e gitmelidir.

$$1 = \int_0^1 \int_0^x c x^2 y\,dy\,dx = \int_0^1 c x^2 \cdot \frac{x^2}{2}\,dx = \frac{c}{2}\cdot\frac{1}{5} = \frac{c}{10} \;\Rightarrow\; c = 10.$$

(Ara adımlar eklendi; $c = 10$ derste ve slaytta veriliyor.)

**Marjinaller.** $X$'in marjinali için $y$ üzerinden, yine $0$'dan $x$'e integral alınır; $Y$'nin marjinali için $x$ üzerinden integral alınır ve bu kez $x$, $y$ ile $1$ arasındadır:

$$f_X(x) = \int_0^x 10x^2 y\,dy = 5x^4 \quad (0 \le x \le 1),$$

$$f_Y(y) = \int_y^1 10x^2 y\,dx = \frac{10}{3}\,y\,(1 - y^3) \quad (0 \le y \le 1).$$

Slayt yalnız integralleri gösteriyor; son ifadeler ajan tarafından hesaplandı ve her ikisinin $[0,1]$ üzerindeki integralinin 1 olduğu python ile doğrulandı.

Hoca sınırları şekil üzerinden şöyle yorumladı: $x$'in aralığı düşünülürken üçgenin yatay kesitine bakılır ve $x$, $y$ ile $1$ arasında kalır; $y$'nin aralığı düşünülürken dikey kesite bakılır ve $y$, $0$ ile $x$ arasında kalır.

## 8. Ortak CDF, Koşullu PDF/CDF ve Bağımsızlık

### 8.1 Ortak CDF

Ortak birikimli dağılım fonksiyonu (ekrandan, 01:15:00):

$$F_{XY}(x,y) = P(X \le x,\ Y \le y) = \int_{-\infty}^{y}\int_{-\infty}^{x} f_{XY}(u,v)\,du\,dv.$$

$x$ ve $y$ integral sınırlarında kullanıldığı için integral değişkeni olarak başka harfler gerekir. Hoca $u$ ve $v$'ye **kukla değişken** (dummy variable) dendiğini, çünkü integral alındıktan sonra ortadan kalktıklarını açıkladı.

Yoğunluk ve CDF birbirine bağlıdır; CDF'nin $x$ ve $y$'ye göre türevi yoğunluğu verir:

$$f_{XY}(x,y) = \frac{\partial^2}{\partial x\,\partial y} F_{XY}(x,y).$$

Slayttaki temel özellikler:

- $F_X(x) = F_{XY}(x, \infty)$,
- $F_Y(y) = F_{XY}(\infty, y)$,
- $F_{XY}(\infty, \infty) = 1$,
- $F_{XY}(-\infty, y) = F_{XY}(x, -\infty) = 0$,
- $F_{XY}$ iki argümanında da süreklidir.

**Dikdörtgen olasılığı:**

$$P(x_1 < X \le x_2,\ y_1 < Y \le y_2) = F_{XY}(x_2, y_2) - F_{XY}(x_1, y_2) - F_{XY}(x_2, y_1) + F_{XY}(x_1, y_1).$$

<!-- BELİRSİZ: karede formülün yalnız ilk iki terimi görünüyor, kalan iki terim standart formülden tamamlandı -->

### 8.2 Koşullu PDF, CDF, beklenen değer ve varyans

Önce koşullu yoğunluk tanımlanır (ekrandan, 01:20:00):

$$f_{X|Y}(x|y) = \frac{f_{XY}(x,y)}{f_Y(y)}, \quad f_Y(y) > 0 \text{ koşuluyla}.$$

Diğer bütün koşullu büyüklükler bu yoğunluktan integralle elde edilir:

- Koşullu olasılık: $P(X \in A \mid Y = y) = \int_A f_{X|Y}(x|y)\,dx$,
- Koşullu CDF: $F_{X|Y}(x|y) = P(X \le x \mid Y = y) = \int_{-\infty}^{x} f_{X|Y}(u|y)\,du$,
- Koşullu beklenen değer: $E[X \mid Y = y] = \int_{-\infty}^{\infty} x\, f_{X|Y}(x|y)\,dx$,
- Koşullu varyans: $\mathrm{Var}(X \mid Y = y) = E[X^2 \mid Y = y] - \big(E[X \mid Y = y]\big)^2$.

> **Ders sonrası not:** Hoca bu büyüklüklerin koşullu yoğunluğun "türevi" ile elde edildiğini söyledi; slayttaki formüllerde (ve doğrusu) koşullu yoğunluğun **integrali** alınır.

### 8.3 Koşullu yoğunluk örneği

Ortak yoğunluğu verilen bir örnekte $x \in [0,1]$, $y \in [0,2]$ bölgesinde $X$'in $Y$ verildiğindeki koşullu yoğunluğu ve bir koşullu olasılık hesaplandı. Yöntem:

1. Koşullu yoğunluk için ortak yoğunluk marjinale bölünecektir. Ortak yoğunluk verildiği için yalnız marjinal bulunmalıdır.
2. $Y$'nin marjinali için $x$'ten kurtulmak gerekir; ortak yoğunluk $x$ üzerinden $0$'dan $1$'e integrallenir ve $f_Y(y)$ elde edilir.
3. Koşullu yoğunluk $f_{X|Y}(x|y) = f_{XY}(x,y) / f_Y(y)$ bölmesidir: payda ortak yoğunluk, paydada az önce bulunan marjinal vardır.
4. Koşullu olasılık, bu koşullu yoğunluğun $x$ üzerinden istenen aralıkta integraliyle bulunur.

<!-- BELİRSİZ: yoğunluğun tam ifadesi, koşul değeri ve integral sınırları karede yok. Altyazıda yoğunluk "3x²/2 + 3y² + 2xy" ve integral "1'den 1/2'ye" diye geçiyor; bu ifade verilen bölgede 11'e integrallendiği için büyük olasılıkla Whisper bozmasıdır -->

### 8.4 Sürekli değişkenlerde bağımsızlık

İki sürekli rastgele değişken, her $x, y$ için

$$f_{XY}(x,y) = f_X(x)\,f_Y(y)$$

ise bağımsızdır; eşdeğer olarak her $x, y$ için $F_{XY}(x,y) = F_X(x)\,F_Y(y)$ (ekrandan, 01:25:00). Slayttaki sonuçlar:

- $f_{X|Y}(x|y) = f_X(x)$,
- $f_{Y|X}(y|x) = f_Y(y)$,
- $E[XY] = E[X]\,E[Y]$,
- $E[g(X)h(Y)] = E[g(X)]\,E[h(Y)]$.

Hoca, koşullu yoğunluğun marjinale eşitliği gibi son iki ifadenin iki yönlü gerektirme olup olmadığından emin olmadığını, öğrencilerin kendilerinin kontrol etmesini söyledi.

> **Ek bilgi (derste anlatılmadı):** $f_Y(y) > 0$ olan her $y$ için $f_{X|Y}(x|y) = f_X(x)$ olması, $f_{XY} = f_X f_Y$ ile eşdeğerdir; bu yön iki yönlüdür. $E[XY] = E[X]E[Y]$ ise yalnız tek yönlüdür: bağımsızlık bunu gerektirir, ama bu eşitlik (ilişkisizlik) bağımsızlığı gerektirmez.

**Hızlı test:** Marjinaller yoksa bulunur ve çarpımlarının ortak yoğunluğa eşit olup olmadığına bakılır. Slayta göre ortak yoğunluk $f_1(x) f_2(y)$ biçiminde ayrışıyorsa değişkenler bağımsızdır. **Karşı örnek:** bölge değişkenleri birbirine bağlıyorsa (ör. $0 < x < y < 1$) değişkenler bağımsız değildir; çünkü $x$'in değeri $y$'nin alabileceği değerleri doğrudan kısıtlar.

### 8.5 Bağımsızlık örnekleri

Birinci örnekte $x, y > 0$ için üstel biçimli bir ortak yoğunluk verildi ve bağımsızlık soruldu. Önce marjinaller bulundu; bunlar $u(\cdot)$ birim basamak fonksiyonuyla yazıldı ($u$, 0'dan önce 0, 0'da ve sonrasında 1'dir). Marjinallerin çarpımı ortak yoğunluğu verdiği için değişkenler **bağımsızdır**. <!-- BELİRSİZ: altyazıda yoğunluk "2e^{-x-y}" diye geçiyor; bu ifade (0,∞)² üzerinde 2'ye integrallenir, tam biçim karede doğrulanamadı -->

İkinci örnekte sınırlar birbirine bağlıydı ($x$ ve $y$'nin aralıkları ilişkiliydi); yukarıdaki karşı örnek kuralı gereği bu değişkenler bağımsız değildir. <!-- BELİRSİZ: ikinci örneğin yoğunluğu altyazıda okunamıyor -->

## 9. Sürekli Durumda Toplam Yasalar ve LOTUS

### 9.1 Toplam olasılık, beklenen değer ve varyans

Sürekli sürümler (ekrandan, 01:30:00):

$$P(A) = \int_{-\infty}^{\infty} P(A \mid X = x)\, f_X(x)\,dx,$$

$$E[Y] = \int_{-\infty}^{\infty} E[Y \mid X = x]\, f_X(x)\,dx = E\big[E[Y \mid X]\big],$$

$$\mathrm{Var}(Y) = E\big[\mathrm{Var}(Y \mid X)\big] + \mathrm{Var}\big(E[Y \mid X]\big).$$

Hoca "beklenen değerin beklenen değeri" ifadesinin garip göründüğünü kabul etti: içteki $E[Y|X]$, $X$'in bir fonksiyonudur; dıştaki beklenen değer bu fonksiyonun $x$ üzerinden yoğunlukla ağırlıklı integralidir.

### 9.2 Örnek: düzgün dağılımlı parametreli üstel dağılım

$X \sim \text{Uniform}(1,2)$ ve $X$ verildiğinde $Y$, parametresi $X$ olan üstel dağılıma sahip olsun. $E[Y]$ ve $\mathrm{Var}(Y)$ isteniyor. Burada $X$ doğrudan, $Y$ ise koşullu olarak verilmiştir; bu yüzden toplam yasalar kullanılır.

Önce iç beklenen değer bulunur: $\lambda$ parametreli üstel dağılımın beklenen değeri $1/\lambda$ olduğundan $E[Y \mid X = x] = 1/x$ (ara adım eklendi). Ardından dış beklenen değer için integral alınır; $[1,2]$ üzerinde $f_X(x) = 1$'dir:

$$E[Y] = \int_1^2 \frac{1}{x}\cdot 1\,dx = \ln 2 \approx 0{,}693.$$

Varyans için hoca toplam varyans yasasının kullanılacağını söyledi ($E[\mathrm{Var}(Y|X)] + \mathrm{Var}(E[Y|X])$); hesabın kendisi derste yapılmadı, Örnek Sorular bölümünde verilmiştir.

### 9.3 İki değişkenli LOTUS

Herhangi bir $g(X,Y)$ fonksiyonunun beklenen değeri için $g(x,y)$, ortak yoğunlukla çarpılıp $x$ ve $y$ üzerinden integrallenir:

$$E[g(X,Y)] = \int_{-\infty}^{\infty}\int_{-\infty}^{\infty} g(x,y)\, f_{XY}(x,y)\,dx\,dy.$$

Örnek: ortak yoğunluk $f_{XY}(x,y) = x + y$, $0 \le x, y \le 1$; $E[XY]$ isteniyor. Hoca bunun çok basit olduğunu, yalnız çift katlı integralde $g(x,y) = xy$ ile ortak yoğunluk $x + y$'nin çarpımını integrallemek gerektiğini söyledi. Hesap Örnek Sorular bölümündedir.

### 9.4 Dersin genel uyarısı

Hoca, olaylar, kesikli ve sürekli rastgele değişkenler için aynı fikirlerin ve benzer denklemlerin tekrar ettiğini söyledi: toplam olasılık, beklenen değer ve varyans yasaları; bağımsızlık; koşullu, marjinal ve ortak dağılımlar.

> **Hocanın vurgusu:** Denklemler $-\infty$'dan $+\infty$'a yazılır, ama gerçek bir uygulamada $x$'in nerede tanımlı olduğunu düşünmek gerekir. $-\infty$ yerine $0$, $1$ ya da başka bir değer yazmanız gerekebilir; kendinizi tökezletmeyin, hata yapmayın.

Ders özeti slaytı (ekrandan, 01:35:00) bu uyarıyı "İntegral sınırları kritiktir: ortak PDF'nin tanım bölgesine dikkat edin!" diye tekrarlıyordu. Aynı slayttaki problem çözme stratejisi:

1. Ortak PDF'yi ve tanım bölgesini belirle.
2. Gerekirse normalleştirme sabitini bul.
3. Marjinalleri integralle hesapla.
4. İstenirse bağımsızlığı kontrol et.
5. Koşullu olasılık kurallarını uygula.
6. Toplam olasılık yasalarını kullan.

Hoca ayrıca derste yalnız özet ve genel bakış yaptığını, bu dersin kitaptan çalışılması ve kitaptaki problemlerin, alıştırmaların çözülmesi gerektiğini hatırlattı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): $X \sim \text{Geometric}(p)$ ise $E[X]$ nedir? İlk atışa koşullanarak toplam beklenen değer yasasını kullanın.

> **Çözüm (derste verildi):** $E[X] = E[X|H]P(H) + E[X|T]P(T) = 1\cdot p + (1 + E[X])(1-p)$. Buradan $p\,E[X] = 1$, yani $E[X] = 1/p$.

**Soru 2** (ekrandan, 00:30:00): $X$ boy (cm), $Y$ ülke. A: $\{164,165,166\}$, B: $\{174,175,176\}$, C: $\{184,185,186\}$. Koşullu varyansları hesaplayıp toplam varyans yasasını kontrol edin.

> **Çözüm (derste verilmedi):** Dokuz kişinin eşit olasılıklı olduğu varsayılır. Her ülkede değerler ortalamadan $-1, 0, +1$ saptığı için $\mathrm{Var}(X|Y) = \tfrac{1+0+1}{3} = \tfrac23$ (her grup için), dolayısıyla $E[\mathrm{Var}(X|Y)] = \tfrac23$. Grup ortalamaları $165, 175, 185$; bunların ortalaması $175$, sapmaları $-10, 0, 10$, varyansı $\mathrm{Var}(E[X|Y]) = \tfrac{200}{3}$. Toplam: $\tfrac23 + \tfrac{200}{3} = \tfrac{202}{3} \approx 67{,}33$. Dokuz değerin doğrudan varyansı da $67{,}33$ çıkar (python ile doğrulandı).

**Soru 3** (derste sözlü, 00:35:32): $X$, $Y$ bağımsız kesikli rastgele değişkenler, $Z = \max(X,Y)$. $Z$'nin CDF'sini bulun.

> **Çözüm (derste verildi):** $F_Z(z) = P(X \le z, Y \le z) = F_X(z)F_Y(z)$.

**Soru 4** (ekrandan, 01:05:00): $f_{XY}(x,y) = x + cy$ ($0 \le x,y \le 1$), $c = \tfrac23$ ile $P(0 \le X \le \tfrac12,\ 0 \le Y \le \tfrac12)$'yi bulun.

> **Çözüm:** $\int_0^{1/2}\left(\tfrac18 + \tfrac{y}{3}\right)dy = \tfrac{1}{16} + \tfrac{1}{24} = \tfrac{5}{48}$ (adımlar derste verildi; son sayı karede kesik, python ile hesaplandı). Normalleştirme için doğru sabit $c = 1$'dir; bu durumda sonuç $\tfrac18$ olur.

**Soru 5** (ekrandan, 01:10:00): $f_{XY}(x,y) = c x^2 y$, $0 \le y \le x \le 1$. (1) $R_{XY}$ bölgesini ve $c$'yi, (2) $f_X(x)$ ve $f_Y(y)$'yi bulun.

> **Çözüm:** Bölge $y = x$ doğrusunun altındaki üçgen; $1 = \int_0^1\int_0^x c x^2 y\,dy\,dx = c/10$, $c = 10$ (derste verildi). **Çözüm (derste verilmedi):** $f_X(x) = 5x^4$ ($0 \le x \le 1$), $f_Y(y) = \tfrac{10}{3}y(1-y^3)$ ($0 \le y \le 1$), dışarıda 0.

**Soru 6** (derste sözlü, 01:31:18): $X \sim \text{Uniform}(1,2)$, $Y \mid X \sim \text{Exponential}(X)$. $E[Y]$ ve $\mathrm{Var}(Y)$'yi bulun.

> **Çözüm:** $E[Y|X] = 1/X$, $E[Y] = \int_1^2 \tfrac{dx}{x} = \ln 2$ (derste verildi). **Çözüm (derste verilmedi):** $\mathrm{Var}(Y|X) = 1/X^2$, $E[\mathrm{Var}(Y|X)] = \int_1^2 x^{-2}dx = \tfrac12$; $\mathrm{Var}(E[Y|X]) = E[1/X^2] - (E[1/X])^2 = \tfrac12 - (\ln 2)^2$. Toplam $\mathrm{Var}(Y) = 1 - (\ln 2)^2 \approx 0{,}5195$ (python ile doğrulandı).

**Soru 7** (derste sözlü, 01:33:50): $f_{XY}(x,y) = x + y$, $0 \le x,y \le 1$ ise $E[XY]$ nedir?

> **Çözüm (derste verilmedi):** $E[XY] = \int_0^1\int_0^1 xy(x+y)\,dx\,dy = \int_0^1\int_0^1 (x^2 y + x y^2)\,dx\,dy = \tfrac13\cdot\tfrac12 + \tfrac12\cdot\tfrac13 = \tfrac13$ (python ile doğrulandı).

## Dersin Toparlaması

Bu derste ortak dağılım kavramı iki rastgele değişken için baştan sona kuruldu. Kesikli durumda ortak PMF, marjinal PMF (diğer değişken üzerinden toplama), koşullu PMF (ortak bölü marjinal), bağımsızlık (ortak eşittir marjinallerin çarpımı) ve koşullu beklenen değer tanımlandı. Toplam olasılık, toplam beklenen değer ve toplam varyans yasaları verildi; geometrik dağılımın beklenen değeri ilk atışa koşullanarak $1/p$ bulundu, boy örneğiyle toplam varyansın "grup içi ve gruplar arası varyans" sezgisi gösterildi. İki rastgele değişkenin fonksiyonları, iki değişkenli LOTUS, beklenen değerin doğrusallığı ve bağımsız değişkenlerin maksimumunun CDF'si ele alındı.

Ardından aynı yapı sürekli değişkenlere taşındı: toplamların yerini çift katlı integraller aldı; ortak, marjinal ve koşullu yoğunluklar, ortak CDF ve dikdörtgen olasılığı, bağımsızlık testleri ve sürekli toplam yasaları örneklerle işlendi. Dersin ana mesajı, aynı fikirlerin olaylar, kesikli ve sürekli değişkenler için tekrar ettiği ve sürekli problemlerde en kritik noktanın integral sınırlarını yoğunluğun tanım bölgesine göre doğru kurmak olduğudur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
