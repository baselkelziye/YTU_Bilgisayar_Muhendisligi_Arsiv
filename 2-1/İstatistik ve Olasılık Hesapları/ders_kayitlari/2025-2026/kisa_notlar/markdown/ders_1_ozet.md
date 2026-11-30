# Ders 1 Çalışma Özeti

## Genel Konular

- PMF ve CDF tekrarı (kesikli rastgele değişkenler)
  - Olasılık kütle fonksiyonu (PMF), kesikli bir rastgele değişkenin tam olarak belirli bir değeri alma olasılığını verir: $p_X(x) = P(X = x)$ (ekrandan, 00:20:00).
  - Örnek: Binom dağılımı, $n = 10$ deneme, $p = 0{,}3$ başarı olasılığı, $X$ = başarı sayısı (ekrandan, 00:05:00):
    - $P(X = k) = \binom{n}{k} p^k (1-p)^{n-k}$
    - Formül bilindiği için her $k$ değeri yerine konularak PMF'nin her olasılığı hesaplanabilir.
  - Birikimli dağılım fonksiyonu (CDF), genelde $F$ ile gösterilir ve $X$'in $x$ ya da daha küçük bir değer alma olasılığıdır: $F_X(x) = P(X \le x)$ (ekrandan, 00:20:00).
  - Kesikli değişkende CDF bir basamak fonksiyonudur; sıçramalar PMF'nin sıfırdan farklı olduğu değerlerde olur (ekrandan, 00:10:00).
    - Ekrandaki örnekte PMF: $p_X(1)=0{,}1$, $p_X(2)=0{,}3$, $p_X(3)=0{,}4$, $p_X(4)=0{,}2$; CDF sırasıyla $0{,}1$, $0{,}4$, $0{,}8$, $1$ değerlerine sıçrar.
    - $x = 1{,}5$ olası bir sonuç olmadığı için PMF orada 0'dır, ama CDF 0 değildir: 1,5'ten küçük olan 1 değerinin olasılığı birikmiştir.
  - PMF'den CDF: $F_X(x) = \sum_{k \le x} p_X(k)$ (bir döngüyle $x$'e kadar toplama).
  - CDF'den PMF: $p_X(x) = F_X(x) - F_X(x-1)$ (ekrandan, 00:15:00).
    - Zar örneği: $p_X(3) = F_X(3) - F_X(2) = 0{,}5 - 0{,}3333 = 0{,}1667$.
  - "Olasılık dağılımı" denince PMF de CDF de kastedilebilir; ikisi birbirine dönüştürülebildiği için dağılımı ikisi de tam belirler. Hangisinin kastedildiği bağlamdan anlaşılmalıdır.
- Kesikli rastgele değişkenler ve özel dağılımlar (önceki dersin tekrarı)
  - Rastgele değişken, sayısal değerli rastgele bir sonuçtur. Değer kümesi (range) $R_X$, $X$'in alabileceği değerlerin kümesidir (ekrandan, 00:25:00):
    - 100 kez para atışında tura sayısı: $R_X = \{0, 1, \dots, 100\}$
    - İlk turaya kadar atış sayısı: $R_Y = \{1, 2, 3, \dots\} = \mathbb{N}$
    - Bir sonraki depreme kadar geçen süre: $R_T = [0, \infty)$
  - Değer kümesi sayılabilirse (sonlu ya da doğal sayılar gibi sayılabilir sonsuz) değişken kesiklidir.
  - PMF değerleri 0 ile 1 arasındadır ve toplamları 1'dir.
  - Bağımsızlık: $P(X = x, Y = y) = P(X = x)\,P(Y = y)$. Sezgisel olarak $X$'in gerçekleştiğini bilmek $Y$'nin olasılığını değiştirmez.
  - Bernoulli($p$): iki sonuçlu tek deneme; başarı 1, başarısızlık 0 ile eşlenir; $P_X(1) = p$, $P_X(0) = 1-p$ (ekrandan, 00:35:00). Örnekler: sınavı geçme/kalma, işe kabul/ret, yarın yağmur yağması.
  - Geometrik: bağımsız Bernoulli denemeleri ilk başarıya kadar tekrarlanır, $X$ = toplam deneme sayısı; değer kümesi $1, 2, \dots$. Hafızasızlık özelliği vardır: geçmiş gelecek olasılığı etkilemez.
  - Binom($n, p$): $n$ bağımsız Bernoulli denemesinde başarı sayısı (ekrandan, 00:40:00):
    - $P_X(k) = \binom{n}{k} p^k (1-p)^{n-k}$, $k = 0, 1, \dots, n$
    - $X = X_1 + X_2 + \dots + X_n$, $X_i \sim$ Bernoulli($p$).
    - Örnek: 10 para atışında tura sayısı, $X \sim$ Binom(10; 0,5). Satış örneği: 100 kişi aranıyor, her arama bir Bernoulli denemesi.
  - Pascal (negatif binom)($m, p$): $m$-inci başarıya kadar toplam deneme sayısı (ekrandan, 00:45:00):
    - $P_X(k) = \binom{k-1}{m-1} p^m (1-p)^{k-m}$, $k = m, m+1, \dots$
    - Pascal(1, $p$) = Geometrik($p$). Örnek: S-F-S-F-F-S dizisinde 3. başarı için $X = 6$ deneme.
  - Hipergeometrik: torbadan yerine koymadan bilye çekilir; örneklemdeki belirli renkteki bilye sayısı hipergeometriktir.
  - Poisson($\lambda$): belirli bir zaman ya da alan aralığındaki olay sayısı; $\lambda$ aralık başına ortalama oran (ekrandan, 00:50:00):
    - $P_X(k) = \dfrac{e^{-\lambda}\lambda^k}{k!}$, $k = 0, 1, 2, \dots$
    - Uygulamalar: müşteri gelişleri, çağrı merkezine gelen aramalar, radyoaktif bozunma, ağ paketleri (ör. yönlendirici kapasitesi).
- Binomun Poisson ile yaklaşıklanması
  - $n$ büyük ($n > 20$; kaynaklara göre 30 ya da 100) ve $p$ küçük ($p < 0{,}05$) iken binom yerine Poisson kullanılabilir, $\lambda = np$ alınır.
  - Neden: büyük $n$ için $\binom{n}{k}$ içindeki $n!$ çok hızlı büyür; binom CDF'sini hesaplarken çok sayıda büyük faktöriyel gerekir ve sayısal taşma olur. Poisson'da yalnız $k!$ vardır.
- Sürekli rastgele değişkenler
  - Değer kümesi sayılamaz (aralık ya da aralıkların birleşimi); örnek: bir kişinin boyu (ekrandan, 01:30:00).
  - Tek bir değerin olasılığı her zaman 0'dır: $P(X = x) = 0$. Tek değer yerine aralık olasılığı sorulur (ör. boyun 1,70 ile 1,80 arasında olması).
  - Toplamların yerini integraller, PMF'nin yerini olasılık yoğunluk fonksiyonu (PDF) alır.
  - Kesikli: $P(a \le X \le b) = \sum_{x_i \in [a,b]} P(X = x_i)$; sürekli: $P(a \le X \le b) = \int_a^b f_X(x)\,dx$, yani eğri altındaki alan (ekrandan, 01:35:00).
- PDF ve CDF ilişkisi (ekrandan, 01:40:00)
  - $f_X(x) = \dfrac{dF_X(x)}{dx} = F_X'(x)$ ($F_X$'in türevlenebildiği yerlerde).
  - Özellikler: $f_X(x) \ge 0$; $\int_{-\infty}^{\infty} f_X(x)\,dx = 1$; $P(a < X \le b) = F_X(b) - F_X(a) = \int_a^b f_X(x)\,dx$; $F_X(x) = \int_{-\infty}^{x} f_X(u)\,du$.
- Düzgün (uniform) dağılım, $X \sim$ Uniform($a, b$)
  - $a$ ile $b$ arasında yoğunluk sabittir: $f_X(x) = \dfrac{1}{b-a}$, dışarıda 0.
  - CDF: $x < a$ için 0, $a \le x < b$ için $\dfrac{x-a}{b-a}$, $x \ge b$ için 1.
  - $E[X] = \dfrac{a+b}{2}$, $\mathrm{Var}(X) = \dfrac{(b-a)^2}{12}$ (türetilmesi ev alıştırması olarak bırakıldı).
  - Bilgisayar programlamada rastgele sayı üretiminde çok kullanılır; eşit olasılıklı bekleme süreleri örnek verildi.
- Beklenen değer, varyans ve LOTUS (ekrandan, 01:50:00)
  - $E[X] = \int_{-\infty}^{\infty} x f_X(x)\,dx$
  - $\mathrm{Var}(X) = E[(X-\mu_X)^2] = \int_{-\infty}^{\infty} (x-\mu_X)^2 f_X(x)\,dx = E[X^2] - (E[X])^2$
  - LOTUS (Law of the Unconscious Statistician): $E[g(X)] = \int_{-\infty}^{\infty} g(x) f_X(x)\,dx$
- Dönüşüm yöntemi (ekrandan, 02:00:00)
  - $Y = g(X)$, $g$ kesin monoton ve türevlenebilir ise: $f_Y(y) = \dfrac{f_X(x)}{|g'(x)|}$ ($g(x) = y$ olan $x$ için); $g(x) = y$'nin çözümü yoksa 0.
  - $g$ monoton değilse ama $n$ monoton parçaya bölünebiliyorsa: $f_Y(y) = \sum_{i=1}^{n} \dfrac{f_X(x_i)}{|g'(x_i)|}$, $x_1, \dots, x_n$ $g(x) = y$'nin bütün çözümleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bir problemi görünce hangi özel dağılımın uyduğunu tanıyabilmek gerekir
  - Her dağılımın arkasındaki "hikâye" (rastgele deney) bilinmeli: iki sonuçlu tek deneme Bernoulli, ilk başarıya kadar deneme geometrik, $n$ denemede başarı sayısı binom, $m$-inci başarıya kadar deneme Pascal, yerine koymadan çekiş hipergeometrik, bir aralıktaki olay sayısı Poisson.
  - Bu dağılımların çoğu Bernoulli denemeleri üzerine kuruludur.
- Değer kümesini (range) doğru belirlemek çok önemlidir
  - Rastgele değişkenin ne olduğu ve hangi değerleri alabileceği her problemde düşünülmelidir.
- Sürekli durumda olasılık integralle hesaplanır
  - Olasılık, yoğunluk fonksiyonunun integralidir; CDF farkı olasılığı, CDF'nin türevi yoğunluğu, yoğunluğun integrali CDF'yi verir.
- Varyansın iki biçimi
  - $E[X^2] - (E[X])^2$ biçimi çoğu zaman daha kolaydır, çünkü $x^2$ ile çarpmak $(x-\mu)^2$ ile çarpmaktan daha basit bir integral verir; bazı problemlerde ilk biçim gerekir.
- Dönüşümde sık yapılan hata
  - $Y = e^X$ ise $Y$'nin yoğunluğu "$e$ üzeri $X$'in yoğunluğu" değildir. Türev alınmalı, mutlak değer alınmalı, bütün $x$'ler $y$ cinsinden yazılmalı ve doğru değer kümesi bulunmalıdır.
- Dersteki anlatım bir özet ve genel bakıştır
  - Konuların ayrıntısı ders kitabından (Pishro-Nik) çalışılmalı, kitaptaki alıştırmalar ve problemler çözülmelidir.

## Kısa Tekrar Notları

- PMF: $p_X(x) = P(X = x)$; CDF: $F_X(x) = P(X \le x)$.
- Kesikli: $F_X(x) = \sum_{k \le x} p_X(k)$ ve $p_X(x) = F_X(x) - F_X(x-1)$; CDF basamak fonksiyonudur.
- PMF = tek tek ağırlıklar; CDF = birikimli toplam.
- Bernoulli($p$): $P(1) = p$, $P(0) = 1-p$.
- Binom: $\binom{n}{k}p^k(1-p)^{n-k}$; $n$ Bernoulli'nin toplamı.
- Pascal: $\binom{k-1}{m-1}p^m(1-p)^{k-m}$, $k \ge m$; Pascal(1, $p$) = Geometrik($p$).
- Poisson: $e^{-\lambda}\lambda^k/k!$, $k \ge 0$; $\lambda$ = aralık başına ortalama.
- $n > 20$ ve $p < 0{,}05$ ise Binom($n,p$) $\approx$ Poisson($np$).
- Sürekli değişkende $P(X = x) = 0$; olasılık = yoğunluğun integrali.
- $f_X = F_X'$, $F_X(x) = \int_{-\infty}^{x} f_X(u)\,du$, $\int f_X = 1$, $f_X \ge 0$.
- Uniform($a,b$): $f = 1/(b-a)$, $E = (a+b)/2$, $\mathrm{Var} = (b-a)^2/12$.
- $E[X] = \int x f_X$, $\mathrm{Var}(X) = E[X^2] - (E[X])^2$, LOTUS: $E[g(X)] = \int g f_X$.
- Dönüşüm: $f_Y(y) = \sum_i f_X(x_i)/|g'(x_i)|$, $g(x_i) = y$.
- $f_X(x) = 2x$ ($0 \le x \le 1$): $E[X] = 2/3$, $E[X^2] = 1/2$, $\mathrm{Var}(X) = 1/18$.
- $X \sim$ Uniform(0,1), $Y = e^X$: $f_Y(y) = 1/y$, $1 \le y \le e$.

## Detaylı Açıklamalar

- PMF ve CDF farkı
  - PMF tam olarak bir değerin olasılığını, CDF ise o değere kadar (o değer dahil) birikmiş olasılığı verir. Kesikli değişkende CDF, olası her değerde o değerin PMF'si kadar yukarı sıçrayan, aradaki değerlerde sabit kalan bir basamak fonksiyonudur. Olası en küçük değerin altında CDF 0'dır, olası en büyük değerden sonra 1'e ulaşır. Ekrandaki örnekte (ekrandan, 00:10:00) PMF $0{,}1$, $0{,}3$, $0{,}4$, $0{,}2$ olduğundan CDF $1$'de $0{,}1$'e, $2$'de $0{,}4$'e, $3$'te $0{,}8$'e, $4$'te $1$'e sıçrar. $x = 1{,}5$ gibi olası olmayan bir değerde PMF 0'dır, ama CDF $F_X(1{,}5) = F_X(1) = 0{,}1$ olur.
  - CDF'den PMF bulmak için ardışık iki CDF değerinin farkı alınır: $F_X(x)$ $x$'e kadar, $F_X(x-1)$ $x-1$'e kadar olasılık olduğundan farkı tam olarak $x$'in olasılığıdır. Adil zarda $F_X(3) = 3/6 = 0{,}5$, $F_X(2) = 2/6 \approx 0{,}3333$, fark $\approx 0{,}1667 = 1/6$ (ekrandan, 00:15:00).
- Özel kesikli dağılımlar
  - Bernoulli dağılımının tek parametresi $p$'dir: $p$ bilinirse dağılım tamamen bilinir, çünkü $P(1) = p$ ve yalnız iki sonuç olduğundan $P(0) = 1-p$. Ekrandaki grafikte $p = 0{,}3$ için $P(0) = 0{,}7$, $P(1) = 0{,}3$ çubukları görülür (ekrandan, 00:35:00). Aynı slaytta bir $A$ olayının gösterge değişkeni de verildi: $A$ gerçekleşirse $I_A = 1$, aksi halde 0.
  - Geometrik dağılımda bağımsız Bernoulli denemeleri ilk başarıya kadar sürer ve $X$ toplam deneme sayısıdır. Örnekler: bir futbol maçında ilk gole kadar atılan şut sayısı, bir dersi geçmek için kaç kez kaydolmak gerektiği. Değer kümesi 1'den başlar ve sonsuza gider. Hafızasızlık özelliği, önceki başarısız denemelerin sonraki denemenin başarı olasılığını değiştirmediğini söyler.
  - Binom dağılımında $n$ bağımsız Bernoulli denemesindeki başarı sayısı sayılır. Satış örneğinde 100 kişi aranır; her arama bir Bernoulli denemesidir (kişi ürünü alır ya da reddeder), $p$ tek bir aramanın başarı olasılığıdır. 100 aramadan 5'inin satışla sonuçlanma olasılığı binom olasılığıdır. Değer kümesi hiç satış olmamasından (0) herkesin almasına (100) kadardır.
  - Pascal dağılımı geometriğin genellemesidir: geometrikte $m = 1$ iken Pascal'da $m$ herhangi bir sayı olabilir. Örnek: 5 ürün satmak için kaç kişinin aranması gerektiği. En iyi durumda $m$ kişi aramak yeter, en kötü durumda arama sonsuza kadar sürebilir. Ekrandaki grafik $m = 3$, $p = 0{,}5$ için çizilmiştir ve değerler 3'ten başlar (ekrandan, 00:45:00). Hoca formülün nasıl elde edildiğini düşünmeyi alıştırma olarak önerdi.
  - Poisson dağılımında $\lambda$, geçmiş verilerden bilinen aralık başına ortalama olay sayısıdır. Örneğin bir çağrı merkezine geçmişte saatte ortalama 5 kişi aradıysa ($\lambda = 5$), bir saatte 2 kişinin arama olasılığı Poisson formülüyle hesaplanır. Değer kümesi 0'dan başlar ve üstten sınırsızdır. Bilgisayar mühendisliği örneği olarak bir yönlendirici yazılımının kapasitesini belirlemek için dakikada kaç paket gelebileceği verildi.
- Poisson yaklaşıklaması
  - $n$ büyük ve $p$ küçükken $\lambda = np$ alınarak binom yerine Poisson kullanılır. Hoca bunun nedenini hesaplama zorluğuyla açıkladı: $n = 1000$ gibi bir değerde $n!$ 32 bitlik tamsayıya sığmaz; binom CDF'si için bu büyük faktöriyellerden çok sayıda hesaplamak gerekir ve taşma olur. Özel kütüphaneler kullanılabilir ama yavaştır. Poisson'da $n!$ yoktur, yalnız $k!$ vardır.
  - Hoca derste Poisson CDF'si için "güzel" bir kapalı formül olduğunu hatırladığını söyleyip internette aradı, ama bulamadı ve yanlış hatırladığını belirtti. Poisson PMF'si yine de kolay hesaplanır.
- Sürekli rastgele değişkenlerde olasılık
  - Gerçel sayı doğrusunda iki sayı arasında sonsuz çok nokta vardır; tek noktalara sıfırdan büyük olasılık verilseydi toplam 1'i aşardı. Bu yüzden tek noktanın olasılığı 0'dır ve olasılık yoğunluk fonksiyonu altındaki alan olarak hesaplanır. Kesikli durumda olasılık belirli noktalarda toplanmış "kütleler" iken, sürekli durumda olasılık değer kümesinin bütün noktalarına yayılmıştır.
  - CDF biliniyorsa olasılık integral almadan $F_X(b) - F_X(a)$ ile bulunur; yoğunluk ise CDF'nin türevidir. Tersine, yoğunluk biliniyorsa $-\infty$'dan $x$'e integral CDF'yi verir. İntegraldeki değişken "kukla değişken"dir; $x$ yerine $u$, $y$, $z$ yazılabilir.
- Örnek: $f_X(x) = 2x$, $0 \le x \le 1$ (ekrandan, 01:55:00)
  - Yoğunluk yalnız $[0,1]$'de tanımlı verildiği için dışarıda 0 kabul edilir; bu yüzden $-\infty$'dan $\infty$'a integral $0$'dan $1$'e integrale indirgenir.
  - $E[X] = \int_0^1 x \cdot 2x\,dx = \int_0^1 2x^2\,dx = \left[\dfrac{2x^3}{3}\right]_0^1 = \dfrac{2}{3}$
  - $E[X^2] = \int_0^1 x^2 \cdot 2x\,dx = \int_0^1 2x^3\,dx = \left[\dfrac{x^4}{2}\right]_0^1 = \dfrac{1}{2}$
  - $\mathrm{Var}(X) = \dfrac{1}{2} - \left(\dfrac{2}{3}\right)^2 = \dfrac{1}{18}$ (python ile doğrulandı).
  - Hoca slayttaki grafiğin bir yerinin hatalı olduğunu düşündüğünü söyledi. <!-- BELİRSİZ: Grafikte f(x)=2x doğrusu ve yaklaşık 0,67 düzeyinde yatay kesikli bir çizgi var; hocanın neyi hatalı bulduğu altyazıdan net değil. -->
- Örnek: üstel dönüşüm (ekrandan, 02:05:00)
  - $X \sim$ Uniform(0,1), $Y = e^X$; $Y$'nin PDF'si isteniyor.
  - Değer kümesi: $X \in [0,1]$ olduğundan $Y \in [e^0, e^1] = [1, e]$.
  - $g(x) = e^x$ kesin artandır, dolayısıyla dönüşüm yöntemi doğrudan uygulanır; $g'(x) = e^x$, ters fonksiyon $x = \ln y$.
  - $f_X(x) = 1/(1-0) = 1$, $x \in [0,1]$.
  - $f_Y(y) = \dfrac{f_X(\ln y)}{|e^{\ln y}|} = \dfrac{1}{y}$, $1 \le y \le e$. $y$ hep pozitif olduğundan mutlak değere gerek kalmaz. Sağlama: $\int_1^e \frac{1}{y}\,dy = \ln e = 1$.

> **Ders sonrası not:** Hoca düzgün dağılım slaytındaki grafiği önce CDF sanıp "bu kısım yanlış, 1 olmalı" dedi; daha sonra (yaklaşık 02:02) grafiğin PDF grafiği olduğunu ve doğru olduğunu söyleyerek düzeltti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
