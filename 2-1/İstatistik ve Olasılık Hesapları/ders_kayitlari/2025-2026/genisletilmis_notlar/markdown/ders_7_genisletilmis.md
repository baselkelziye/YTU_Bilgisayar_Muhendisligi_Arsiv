# Ders 7 Genişletilmiş Notu: Limit Teoremleri ve Yakınsama Türleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Limit Teoremlerine Giriş
- 2. Örneklem Ortalaması
- 3. Zayıf Büyük Sayılar Yasası
- 4. Python ile Örneklem Ortalaması Simülasyonu
- 5. Merkezi Limit Teoremi
- 6. CLT'nin Uygulanması ve Süreklilik Düzeltmesi
- 7. CLT Örnekleri
- 8. Yakınsama Türleri
- Örnek Sorular

## 1. Limit Teoremlerine Giriş

Ders büyük ölçüde İngilizce anlatıldı; hoca yer yer Türkçe konuştu. Anlatım, ekranda paylaşılan PDF slaytlar üzerine kalemle not alınarak, bir bölümü de canlı Python kodlamasıyla yürüdü. Bu derste yeni bölüme, olasılık teorisindeki limit teoremlerine ve olasılıkta yakınsamaya geçildi.

Slayttaki gerekçe şöyleydi (ekrandan, 00:20:00): limit teoremleri olasılık teorisinin temel sonuçlarıdır, tek tek gözlemlerin davranışı ile toplu davranış arasında köprü kurar ve istatistiksel çıkarımın temelini oluşturur. Derste iki ana teorem görülecekti:

- Büyük Sayılar Yasası (Law of Large Numbers, LLN)
- Merkezi Limit Teoremi (Central Limit Theorem, CLT)

Slayttaki şemada LLN ve CLT birlikte istatistiği besler, istatistik de mühendislik ve finans uygulamalarına uzanır.

## 2. Örneklem Ortalaması

Teoremlerden önce örneklem ortalamasının tanımlanması gerekiyordu. $X_1, X_2, \dots, X_n$ bağımsız ve aynı dağılımlı (independent and identically distributed, i.i.d.) rastgele değişkenler olsun; yani birbirlerinden bağımsızdırlar ve hepsinin dağılımı aynıdır. Örneklem ortalaması $\bar{X}$ şöyle tanımlanır (ekrandan, 00:25:00):

$$\bar{X} = \frac{X_1 + X_2 + \dots + X_n}{n}$$

Yani her rastgele değişkenden gelen değerler toplanır ve $n$'ye bölünür.

### 2.1 Ortalama ile örneklem ortalaması

Hoca iki kavramı ayırdı. $\mu$, teorik ortalamadır: bütün anakütlenin (popülasyonun) ortalaması. Frekansçı yaklaşımda $\mu$ hiçbir zaman bilinmez; onun yerine örneklemden hesaplanan $\bar{X}$ ile tahmin edilir. Örneklem ortalaması, bir örneklemden hesaplanan ve ortalamayı tahmin eden bir tahmin edicidir (estimator).

### 2.2 Örneklem ortalamasının özellikleri

Slayttaki özellikler (ekrandan, 00:25:00):

$$\mathbb{E}[\bar{X}] = \mathbb{E}[X_1] = \mu$$

$$\mathrm{Var}(\bar{X}) = \frac{\mathrm{Var}(X_1)}{n} = \frac{\sigma^2}{n}$$

Burada $n$ örneklemdeki gözlem sayısı, $\sigma^2$ ise anakütle varyansıdır; $\mu$ gibi $\sigma^2$ de hiçbir zaman tam bilinmez. Hoca bu sonuçları olasılık kitaplarında bulabileceğimizi ya da kendimizin de türetebileceğimizi söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu iki sonuç beklenen değerin doğrusallığından ve bağımsız değişkenlerin varyanslarının toplanmasından gelir: $\mathbb{E}[\bar{X}] = \frac{1}{n}\cdot n\mu = \mu$ ve $\mathrm{Var}(\bar{X}) = \frac{1}{n^2}\cdot n\sigma^2 = \frac{\sigma^2}{n}$.

### 2.3 $n$ sonsuza giderken

$\mathrm{Var}(\bar{X}) = \sigma^2/n$ formülünden açıkça görülen şey şudur: gözlem sayısı $n$ sonsuza giderse örneklem ortalamasının varyansı sıfıra gider ve örneklem ortalaması gerçek (anakütle) ortalamasına çok çok yakın olur. Slayttaki sezgi de budur: $n \to \infty$ iken $\bar{X}$ gerçek ortalama $\mu$'ye yaklaşır.

> **Hocanın vurgusu:** Bu yüzden toplanabildiği kadar çok gözlem toplanmalıdır. Örneklem sayısı $n$ önemlidir; daha çok örneklem toplarsanız tahmininizin varyansı düşer, tahmininiz gerçek ortalamaya yaklaşır.

## 3. Zayıf Büyük Sayılar Yasası

Büyük sayılar yasasının iki türü vardır: zayıf (weak) ve güçlü (strong). İkisi birbirine çok yakındır; bu bölümde zayıf yasa işlendi.

### 3.1 Teorem

Slayttaki teorem (ekrandan, 00:30:00): $X_1, X_2, \dots, X_n$ i.i.d. rastgele değişkenler olsun ve beklenen değerleri sonlu olsun, $\mathbb{E}[X_i] = \mu < \infty$. O zaman her $\epsilon > 0$ için

$$\lim_{n\to\infty} P(|\bar{X} - \mu| \ge \epsilon) = 0$$

Hoca "$< \infty$" yazımının "sonludur" demenin kısa gösterimi olduğunu belirtti. Teoremin söylediği şudur: gözlem sayısı arttıkça, gerçek ortalama ile örneklem ortalaması arasındaki farkın verilen herhangi bir $\epsilon$ değerinden büyük olma olasılığı sıfıra gider. Bu olasılık sıfıra gidiyorsa tersi, yani farkın $\epsilon$'dan küçük olma olasılığı bire gider. Başka bir deyişle, örneklem ortalamasının gerçek ortalamaya çok çok yakın olma olasılığı çok yüksektir.

Bu durum kısaca

$$\bar{X} \xrightarrow{p} \mu$$

diye yazılır ve "örneklem ortalaması olasılıkta $\mu$'ye yakınsar" (converges in probability) diye okunur. Bu gösterim yukarıdaki limit ifadesinin kısaltmasıdır.

### 3.2 Chebyshev eşitsizliğiyle ispat

Teorem, sonlu varyans varsayımıyla Chebyshev eşitsizliği kullanılarak ispatlanır. Chebyshev eşitsizliği kitabın önceki bölümünde geçen, iyi bilinen bir eşitsizliktir: örneklem ortalaması ile ortalamanın farkının $\epsilon$'dan büyük olma olasılığı, örneklem ortalamasının varyansı bölü $\epsilon^2$'den küçük ya da ona eşittir. İspat şu satırdır (ekrandan, 00:30:00):

$$P(|\bar{X} - \mu| \ge \epsilon) \le \frac{\mathrm{Var}(\bar{X})}{\epsilon^2} = \frac{\sigma^2/n}{\epsilon^2} = \frac{\sigma^2}{n\epsilon^2} \to 0 \quad (n \to \infty)$$

Sol taraf teoremdeki olasılığın aynısıdır. $\mathrm{Var}(\bar{X}) = \sigma^2/n$ yerine konunca $n$ paydaya geçer. Gerçek varyans $\sigma^2$ bir sabittir (sadece değerini bilmiyoruz), $\epsilon$ da sabittir; dolayısıyla $\sigma^2/\epsilon^2$ bir sabittir ve bu sabit $n$'ye bölünmektedir. Sabit bölü $n$, $n$ sonsuza giderken sıfıra yakınsar. İspat doğrudan Chebyshev eşitsizliğinden gelir.

### 3.3 Görselleştirme

Slayttaki grafikte (ekrandan, 00:40:00) gerçek ortalaması $\mu = 1$ olan bir dağılımdan üç ayrı simülasyon yapılmıştır. Yatay eksen örneklem büyüklüğü $n$ (0–200), dikey eksen örneklem ortalaması $\bar{X}$'tir. Küçük $n$ değerlerinde (ör. 20 civarı) üç eğri 0,85 ile 1,15 arasında dalgalanıyor; $n = 100$'den sonra üçü de 1'e çok yakın seyrediyor. Slayttaki gözlem: $n$ arttıkça örneklem ortalamaları gerçek ortalama $\mu = 1$'e yakınsar.

## 4. Python ile Örneklem Ortalaması Simülasyonu

Hoca bu sonucun bilgisayarda kolayca simüle edilebileceğini söyleyip canlı olarak bir Python programı yazdı. Amaç; önce 20, sonra 100 vb. rastgele sayı üretip örneklem ortalamalarını almak ve bunların gerçek ortalamaya nasıl yaklaştığını görmekti.

### 4.1 Rastgele hata ve gözlem

Önce `random` kütüphanesi içe aktarıldı; `random.random()` 0 ile 1 arasında rastgele bir ondalık sayı döndürür (ekrandan, 00:45:00). Sonra bir gözlem fonksiyonu yazıldı. Fikir şuydu: gerçek ortalama $\mu = 3$'tür, ama bir şeyi gözlediğimizde her zaman rastgele bir hata olur. Gözlem = gerçek ortalama + rastgele hata.

İlk hali yalnız pozitif hata ürettiği için (0 ile 1 arası) hoca 0,5 çıkararak hatayı $-0{,}5$ ile $0{,}5$ arasına çekti; böylece gözlem 3'ten küçük de olabildi. Sonra hatayı 2 ile çarpıp $-1$ ile $1$ arasına, oradan da bir `magnitude` (büyüklük) katsayısıyla çarparak istenen genişliğe getirdi. Ekrandaki son hali (ekrandan, 00:50:00):

```python
import random

def rand():
  magnitude = 5
  return magnitude*2*(random.random()-0.5)

def observe():
  mu = 3 # true mean
  error = rand() # random error
  return mu + error
```

Magnitude 5 olduğunda hata $-5$ ile $5$ arasında, gözlem de $3-5=-2$ ile $3+5=8$ arasında olur. Hoca bu hatanın varyansı belirlediğini, ama magnitude'un varyansla mı standart sapmayla mı ilgili olduğundan emin olmadığını söyledi.

> **Ders sonrası not:** $[-a, a]$ aralığında düzgün dağılımın varyansı $a^2/3$, standart sapması $a/\sqrt{3}$'tür. $a = 5$ için $\sigma^2 = 25/3 \approx 8{,}33$ olur; yani magnitude ne varyanstır ne standart sapma, standart sapmanın $\sqrt{3}$ katıdır (python ile kontrol edildi).

### 4.2 Örneklem ve örneklem ortalaması

Ardından $n$ gözlemlik bir örneklem üreten `sample(n)` ve ortalamayı hesaplayan `sample_mean` yazıldı (ekrandan, 00:55:00 ve 01:00:00). `sample` boş bir listeye $n$ gözlem ekleyip listeyi döndürür; `sample_mean` listedeki değerleri toplayıp eleman sayısına böler:

```python
def sample(n):
  observations = []
  for _ in range(n):
    observations.append(observe())
  return observations

def sample_mean(observations):
  return sum(observations) / len(observations)

n = 2
s = sample(n)
sm = sample_mean(s)
print(s, sm)
```

<!-- BELİRSİZ: sample(n) fonksiyonunun gövdesi karelerde kısmen kapalı; döngü satırları anlatıma ve görünen "observations.append(observe())" satırına göre yazıldı. -->

$n = 2$ ile ekranda çıkan örneklem ortalamaları 4,34; 0,73; 1,41 gibi değerlerdi (ekrandan, 00:55:00), yani 3'e hiç yakın değildi. $n = 20$ için 2,6 ve 3,6 gibi değerler çıktı, 3'e daha yakın. $n = 200$ için 2,7; 3,04; 3; $n = 2000$ için 3,06; 2,9; 3,0. $n = 20000$ için ekrandaki ortalama 3,0032 idi (ekrandan, 01:00:00). Gözlem sayısı arttıkça örneklem ortalaması gerçek ortalamaya gerçekten çok yaklaşıyordu.

### 4.3 Örneklem ortalaması bir rastgele değişkendir

Hoca dikkat çekti: programı her çalıştırdığımızda yeni bir örneklem, dolayısıyla yeni bir örneklem ortalaması elde ediyoruz. Demek ki elimizdeki örneklem ortalaması aslında bir rastgele değişkendir. Asıl ilgilendiğimiz şey örneklem ortalamasının beklenen değeridir. Beklenen değer de gerçek bir değerdir ve bilinmez; simülasyonda bunu tahmin etmek için örneklem ortalamalarından oluşan bir örneklem kurulur ve onun ortalaması alınır ("örneklem ortalamalarının örneklem ortalaması").

Bunun için `sample_of_sample_means(n, m)` yazıldı: $n$ gözlemlik $m$ tane örneklem üretir, her birinin ortalamasını bir listeye ekler (ekrandan, 01:05:00 ve 02:00:00):

```python
def sample_of_sample_means(n, m):
  sample_means = []
  for _ in range(m):
    s = sample(n)
    sm = sample_mean(s)
    sample_means.append(sm)
  return sample_means

ssm = sample_of_sample_means(2, 5)
smsm = sample_mean(ssm) # estimates E[sample mean]
```

İlk denemede $n = 2$, $m = 5$ ile beş örneklem ortalaması ve onların ortalaması ekrana basıldı (ör. ortalama 2,88; ekrandan, 01:05:00).

### 4.4 Örneklem varyansı

Simülasyona varyans da eklendi. Örneklem varyansı şöyle hesaplanır: önce örneklem ortalaması bulunur, her gözlemden ortalama çıkarılıp karesi alınır, bunlar toplanır ve $n$ yerine $n-1$'e bölünür:

$$S^2 = \frac{1}{n-1}\sum_{i=1}^{n} (X_i - \bar{X})^2$$

Hoca tahminen $n$'ye bölünmesi beklenebileceğini, ama $n-1$'e bölündüğünü ve nedeninin ileride öğrenileceğini söyledi. Örneklem varyansı $X$'in varyansını tam vermez ama tahmin eder; hoca tahtaya bunu "Sv" diye kısaltarak yazdı (ekrandan, 01:15:00). Kod:

```python
def sample_variance(observations):
  mean = sample_mean(observations)
  n = len(observations)
  variance = sum((x - mean)**2 for x in observations) / (n - 1)
  return variance

svsm = sample_variance(ssm) # estimates Var[sample mean]
```

<!-- BELİRSİZ: sample_variance gövdesinin orta satırları karelerde görünmüyor; yalnız tanım satırı, "(n - 1)" ve "return variance" görünüyor. Gövde anlatıma göre yazıldı. -->

### 4.5 Sonuçlar

Teoriye göre $n \to \infty$ iken iki şey olmalıydı: örneklem ortalamalarının ortalaması gerçek ortalama 3'e yaklaşmalı, örneklem ortalamalarının varyansı sıfıra gitmeli. $n = 2$, $m = 5$ ile ortalama 3,9, varyans 1,90 çıktı. Hoca daha iyi bir tahmin için $m = 100$ aldı ve $n$'yi büyüttü:

| $n$ | Örneklem ortalamalarının ortalaması | Örneklem ortalamalarının varyansı |
|---|---|---|
| 200 | 2,99 | yaklaşık 0,04 |
| 2000 | 3'e çok yakın | $10^{-3}$ mertebesi |
| 20000 | 3,00... | $10^{-4}$ mertebesi |
| 200000 | 2,9997 | $4{,}43 \times 10^{-5}$ (ekrandan, 02:00:00) |

<!-- BELİRSİZ: n = 2000 ve 20000 için varyans değerleri altyazıda "0, 0, 0, 3" ve "0'dan sonra üç sıfır" diye geçiyor; kare yok, mertebe olarak yazıldı. -->

Örneklem ortalamalarının varyansı sıfıra gidiyor ve ortalamaları gerçek ortalamaya çok yaklaşıyor. $n = 200000$'de çok sayıda rastgele sayı üretildiği için program biraz bekletti.

> **Ders sonrası not:** $\mathrm{Var}(\bar{X}) = \sigma^2/n = 8{,}33/n$ formülü $n = 200$ için 0,042, $n = 2000$ için 0,0042, $n = 20000$ için 0,00042, $n = 200000$ için $4{,}2\times10^{-5}$ verir; ekrandaki simülasyon sonuçları bununla uyumludur (python ile kontrol edildi).

Hoca, zayıf büyük sayılar yasasının slayttaki grafiğinin de bu örnek temel alınarak kendimiz tarafından simüle edilebileceğini söyledi: sayıları ürettikten sonra Python kütüphaneleriyle bir grafik çizmek yeterlidir.

## 5. Merkezi Limit Teoremi

Aradan sonra çok önemli bir teorem olan Merkezi Limit Teoremine geçildi.

### 5.1 Teorem

Slayttaki ifade (ekrandan, 01:35:00): $X_1, X_2, \dots, X_n$ i.i.d. rastgele değişkenler olsun ve

- beklenen değer: $\mathbb{E}[X_i] = \mu < \infty$,
- varyans: $0 < \mathrm{Var}(X_i) = \sigma^2 < \infty$

olsun. Normalleştirilmiş rastgele değişken şöyle tanımlanır:

$$Z_n = \frac{\bar{X} - \mu}{\sigma/\sqrt{n}} = \frac{X_1 + X_2 + \dots + X_n - n\mu}{\sqrt{n}\,\sigma}$$

O zaman $Z_n$ dağılımda standart normal bir rastgele değişkene yakınsar:

$$Z_n \xrightarrow{d} Z \sim \mathcal{N}(0,1)$$

Eşdeğer olarak:

$$\lim_{n\to\infty} P(Z_n \le x) = \Phi(x), \quad \text{her } x \in \mathbb{R} \text{ için}$$

Hoca normalleştirmeyi şöyle açıkladı: paydaki $\sigma/\sqrt{n}$, örneklem ortalamasının standart sapmasıdır. Yani örneklem ortalamasından kendi ortalaması çıkarılıp kendi standart sapmasına bölünüyor; bu bir normalleştirmedir. Elde edilen $Z_n$'nin dağılımı ortalaması 0, standart sapması 1 olan normal dağılıma benzer hale gelir. $\Phi(x)$ standart normalin birikimli dağılım fonksiyonudur; $Z_n$'nin birikimli dağılımı her $x$ için standart normalinkine dönüşür.

### 5.2 Yorum

Tanımda bir toplam vardır; ortalamadan söz ettiğimizde de yine bir toplam vardır. Teoremin söylediği şudur: rastgele değişkenlerin toplamı yaklaşık olarak normal dağılır. Yeterince büyük $n$ için toplamın dağılımı normal dağılımdır.

> **Hocanın vurgusu:** Sonuç çok geneldir: $X_i$'ler kesikli, sürekli ya da karışık olabilir; asıl dağılımın belli bir biçimde olması gerekmez, çarpık, düzgün, kesikli ya da sürekli olabilir. Sonuç $n$ sonsuza giderken geçerlidir.

### 5.3 Örnek: Bernoulli'den normale

Slayttaki örnek (ekrandan, 01:40:00): $X_1, \dots, X_n \sim$ Bernoulli($p$) olsun. Her birinin beklenen değeri $\mathbb{E}[X_i] = p$, varyansı $\mathrm{Var}(X_i) = p(1-p)$'dir. Bunlar toplanınca binom dağılımı elde edilir:

$$Y_n = X_1 + \dots + X_n \sim \text{Binom}(n, p)$$

Normalleştirmek için binomun ortalaması $np$ çıkarılır ve standart sapmasına, yani varyans $np(1-p)$'nin kareköküne bölünür:

$$Z_n = \frac{Y_n - np}{\sqrt{np(1-p)}} \xrightarrow{d} \mathcal{N}(0,1)$$

Slayttaki $n = 10$, $p = 0{,}5$ binom histogramı (0–8 arası değerler, en yüksek çubuk 5'te yaklaşık 0,25) şimdiden normal dağılıma benziyor; örneklem arttıkça benzerlik artar.

## 6. CLT'nin Uygulanması ve Süreklilik Düzeltmesi

### 6.1 Uygulama adımları

CLT'nin kullanılması gereken problemlerde genelde bir toplam vardır. Slayttaki adımlar (ekrandan, 01:45:00):

1. Rastgele değişkeni bir toplam olarak yaz: $Y = X_1 + \dots + X_n$.
2. $\mathbb{E}[Y] = n\mu$ ve $\mathrm{Var}(Y) = n\sigma^2$ bul.
3. Normalleştir: $Z = \dfrac{Y - n\mu}{\sqrt{n}\,\sigma}$ (beklenen değeri çıkar, standart sapmaya böl).
4. Normal yaklaşımı kullan: $Z \approx \mathcal{N}(0,1)$, yani ortalaması 0, varyansı 1 olan standart normal kabul et.

Bunun bir yaklaşım (approximation) olduğu unutulmamalıdır.

### 6.2 Süreklilik düzeltmesi

Kesikli bir değişkene sürekli bir dağılımla (normal) yaklaşırken dikkat edilmesi gereken bir nokta vardır. Hoca tahtada bir normal eğri üzerinde 2 değerini işaretleyerek açıkladı (ekrandan, 01:45:00): kesikli bir rastgele değişkende $P(X = 2)$ sıfır değildir, ama sürekli bir dağılımda tek bir noktanın olasılığı sıfırdır. Bu yüzden bir düzeltme gerekir: sürekli durumda 2 yerine değerin 1,5 ile 2,5 arasında olma olasılığı kullanılır. Bu olasılık sıfır değildir ve yaklaşık olarak $P(X = 2)$'ye eşittir.

Yani alt sınırdan 0,5 çıkarılır, üst sınıra 0,5 eklenir; aralık biraz genişletilerek kenarlardaki parçalar da hesaba katılır. Buna süreklilik düzeltmesi (continuity correction) denir. Slayttaki formül:

$$P(a \le Y \le b) \approx P\left(\frac{a - 0{,}5 - n\mu}{\sqrt{n}\,\sigma} \le Z \le \frac{b + 0{,}5 - n\mu}{\sqrt{n}\,\sigma}\right)$$

> **Hocanın vurgusu:** Kesikli bir rastgele değişkene sürekli bir rastgele değişkenle yaklaştığınız her durumda süreklilik düzeltmesi yapmanız gerekir. Normal rastgele değişken süreklidir.

## 7. CLT Örnekleri

### 7.1 Banka gişesi hizmet süreleri

Problem ve çözümü slayttadır (ekrandan, 01:50:00). Bir gişe memuru müşterilere bağımsız olarak hizmet veriyor; bir müşterinin hizmet süresi bir başkasınınkine bağlı değil. Her müşterinin hizmet süresi $X_i$ için ortalama $\mathbb{E}[X_i] = 2$ dakika (bazen daha kısa, bazen daha uzun), varyans $\mathrm{Var}(X_i) = 1$. $Y$, 50 müşteriye hizmet için toplam süre olsun. $P(90 < Y < 110)$ nedir?

Çözüm adımları:

- Toplam: $Y = X_1 + \dots + X_{50}$ (1. müşteri 2 dakika, 2. müşteri 1,8 dakika, 3. müşteri 3 dakika gibi).
- Beklenen değer: 50 müşteri, her biri ortalama 2 dakika, $\mathbb{E}[Y] = 50 \times 2 = 100$.
- Varyans: bir müşterinin varyansı 1, 50 ile çarpılır: $\mathrm{Var}(Y) = 50 \times 1 = 50$.
- Standart sapma: $\mathrm{SD}(Y) = \sqrt{50} \approx 7{,}07$.
- Normalleştirme, alt ve üst sınır için ayrı ayrı:

$$P(90 < Y < 110) = P\left(\frac{90 - 100}{7{,}07} < Z < \frac{110 - 100}{7{,}07}\right) = P(-1{,}41 < Z < 1{,}41)$$

- CLT'ye göre $Z$ standart normal dağılır ve standart normal sıfır etrafında simetriktir:

$$= \Phi(1{,}41) - \Phi(-1{,}41) = 2\Phi(1{,}41) - 1 \approx 2(0{,}9207) - 1 = 0{,}8414$$

Hoca tahtada çan eğrisini çizip $-1{,}41$ ile $1{,}41$ arasını taradı (ekrandan, 01:55:00): $1{,}41$'in birikimli değeri alınır, alt sınırın birikimli değeri çıkarılır ve bu fark aradaki alanı verir.

> **Ders sonrası not:** Hoca anlatırken sınır değerini birkaç kez "1,45" diye söyledi; slayttaki ve koddaki doğru değer $10/7{,}07 \approx 1{,}41$'dir. Tam değer $10/\sqrt{50} = 1{,}4142$ ile hesap $0{,}8427$ verir; slayttaki $0{,}8414$ yuvarlanmış $1{,}41$'den gelir (python ile kontrol edildi).

**$2\Phi(a) - 1$ eşitliği neden doğru?** Hoca bunu alanlarla açıkladı: iki kuyruğun her birinin alanına $A$, ortadaki alana $B$ denirse, toplam alan 1 olduğu için $2A + B = 1$'dir. $\Phi(a)$ ise sol kuyruk ile orta alanın toplamıdır, $\Phi(a) = A + B$. Buradan $2\Phi(a) = 2A + 2B$ ve $2\Phi(a) - 1 = (2A + 2B) - (2A + B) = B$ elde edilir (ara adım eklendi).

**$\Phi$ değerleri nereden bulunur?** Eski kitaplarda standart normal tabloları verilirdi; dersin kitabı ise bu değerler için MATLAB fonksiyonu veriyor. Hoca MATLAB yerine Python kullandı: SciPy kütüphanesi Python'la birlikte gelmediği için önce bir sanal ortam (virtual environment) oluşturup etkinleştirdi, `pip3 install scipy` ile kurdu ve şu kodu yazdı (ekrandan, 02:05:00):

```python
from scipy import stats

def cdf(x):
  return stats.norm.cdf(x)

print(cdf(1.41)-cdf(-1.41))
```

Çıktı $0{,}8414603170932153$ oldu (ekrandan, 02:05:00), slayttaki sonuçla aynı. Standart normal değerlerini bir tablodan ya da bilgisayarda Python gibi bir araçla almak gerekir; sonrası basit hesaptır.

### 7.2 Dijital iletişim (süreklilik düzeltmeli örnek)

Hoca kitaptaki örneklere bakmayı önerip slayttaki süreklilik düzeltmeli örneği gösterdi (ekrandan, 02:10:00). Bir iletişim sistemi paket başına 1000 bit gönderiyor; her bit bağımsız olarak $p = 0{,}1$ olasılıkla hatalı. 120'den fazla hata olma olasılığı nedir?

- $X_i \sim$ Bernoulli(0,1), $Y = \sum_{i=1}^{1000} X_i \sim$ Binom(1000; 0,1).
- $\mathbb{E}[Y] = 1000 \times 0{,}1 = 100$, $\mathrm{Var}(Y) = 1000 \times 0{,}1 \times 0{,}9 = 90$.
- Süreklilik düzeltmesiyle CLT:

$$P(Y > 120) = P(Y \ge 121) \approx P\left(Z \ge \frac{120{,}5 - 100}{\sqrt{90}}\right) = P\left(Z \ge \frac{20{,}5}{9{,}49}\right) = P(Z \ge 2{,}16)$$

$$= 1 - \Phi(2{,}16) \approx 1 - 0{,}9846 = 0{,}0154$$

Cevap: yaklaşık %1,5. Hoca 120 yerine 120,5 kullanılmasının süreklilik düzeltmesi olduğunu gösterdi.

> **Ek bilgi (derste anlatılmadı):** Aynı olasılığın binom dağılımından tam hesabı yaklaşık 0,0173'tür (python ile hesaplandı); CLT yaklaşımı bu durumda biraz düşük kalır, çünkü $p = 0{,}1$ ile binom dağılımı hafif sağa çarpıktır.

## 8. Yakınsama Türleri

Dersin son bölümünde rastgele değişken dizilerinin yakınsama türleri işlendi. Olasılıkta yakınsama daha önce görülmüştü; bunun dışında üç tür daha vardır: dağılımda yakınsama, hemen hemen kesin (almost sure) yakınsama ve ortalamada yakınsama. Bazıları diğerlerinden güçlüdür:

- Dağılımda yakınsama en zayıf türdür.
- Olasılıkta yakınsama ondan güçlüdür.
- Hemen hemen kesin yakınsama olasılıkta yakınsamadan güçlüdür.
- Ortalamada yakınsama da olasılıkta yakınsamadan güçlüdür.

<!-- BELİRSİZ: Yakınsama türleri özet slaytı, dağılımda yakınsama, hemen hemen kesin yakınsama ve SLLN slaytlarının karesi yok; bu tanımlar altyazıdaki anlatımdan standart gösterimle yazıldı. -->

### 8.1 Dağılımda yakınsama

$X_1, X_2, \dots$ dizisi, $n$ sonsuza giderken $X_n$'nin birikimli dağılım değeri $X$'inkine yakınsıyorsa $X$'e dağılımda yakınsar:

$$X_n \xrightarrow{d} X \quad \text{eğer} \quad \lim_{n\to\infty} F_{X_n}(x) = F_X(x)$$

Bu, $F_X$'in sürekli olduğu noktalar için istenir. En zayıf yakınsama türüdür, birikimli dağılım fonksiyonu (CDF) yakınsamasıdır. Merkezi Limit Teoremi dağılımda yakınsamanın bir örneğidir.

### 8.2 Olasılıkta yakınsama

Slayttaki tanım (ekrandan, 02:15:00): her $\epsilon > 0$ için

$$X_n \xrightarrow{p} X \quad \text{eğer} \quad \lim_{n\to\infty} P(|X_n - X| \ge \epsilon) = 0$$

Yorum: $X_n$'nin $X$'ten $\epsilon$'dan fazla farklı olma olasılığı $n \to \infty$ iken sıfıra gider; herhangi bir sabit $\epsilon$ düşünülebilir. Slayttaki grafikte $P(|X_n - X| \ge \epsilon)$, $n = 0$'da yaklaşık 0,4'ten başlayıp $n = 100$'e doğru sıfıra iniyor. WLLN bağlantısı: $\bar{X}_n \xrightarrow{p} \mu$ tam olarak zayıf büyük sayılar yasasıdır; $n$'inci örneklem ortalaması $n$ sonsuza giderken gerçek ortalamaya gider.

### 8.3 Hemen hemen kesin yakınsama

$\omega$ örnek uzayındaki sonuçları göstersin. $n$ sonsuza giderken $X_n(\omega)$'nın $X(\omega)$'ya yakınsadığı $\omega$'ların kümesinin olasılığı 1 ise hemen hemen kesin yakınsama vardır:

$$X_n \xrightarrow{a.s.} X \quad \text{eğer} \quad P\left(\left\{\omega : \lim_{n\to\infty} X_n(\omega) = X(\omega)\right\}\right) = 1$$

Yorum: hemen her sonuç $\omega$ için $X_1(\omega), X_2(\omega), \dots$ sayı dizisi $X(\omega)$'ya yakınsar.

**Güçlü Büyük Sayılar Yasası (SLLN):** Daha önce görülmemişti, burada öğrenildi. Hemen hemen kesin yakınsamanın örneğidir: $X_1, \dots, X_n$ i.i.d. ve beklenen değerleri $\mu$ sonlu ise örneklem ortalaması $n$ sonsuza giderken hemen hemen kesin olarak $\mu$'ye yakınsar:

$$\bar{X}_n \xrightarrow{a.s.} \mu$$

> **Ders sonrası not:** Hoca SLLN'yi okurken "$n$'ye yakınsar" dedi; doğrusu örneklem ortalamasının $\mu$'ye yakınsamasıdır.

### 8.4 Ortalamada yakınsama

Slayttaki tanım (ekrandan, 02:20:00): $r \ge 1$ için

$$X_n \xrightarrow{L^r} X \quad \text{eğer} \quad \lim_{n\to\infty} \mathbb{E}\left[|X_n - X|^r\right] = 0$$

Yani $X_n$ ile $X$ arasındaki farkın mutlak değerinin $r$'inci kuvvetinin beklenen değeri sıfıra gider. $r = 2$ ise buna ortalama kare yakınsaması (mean-square convergence) denir. Slayttaki özellikler: olasılıkta yakınsamadan güçlüdür, $r = 2$ özel durumu ortalama kare yakınsamasıdır ve varyans azalmasıyla ilişkilidir.

Slayttaki örnek: $X_n \sim$ Uniform($0, 1/n$) olsun. O zaman $X_n \xrightarrow{L^1} 0$, çünkü

$$\mathbb{E}[|X_n - 0|] = \mathbb{E}[X_n] = \frac{1}{2n} \to 0$$

Buradaki $\frac{1}{2}$ çarpanı düzgün dağılımın beklenen değerinden gelir: $(0, 1/n)$ aralığının orta noktası $\frac{1}{2n}$'dir.

> **Ders sonrası not:** Hoca bu ifadenin $n$ sonsuza giderken "sonsuza gittiğini" söyledi; doğrusu slayttaki gibi $\frac{1}{2n} \to 0$'dır. Ayrıca tanımı okurken üssü "kare" diye söyledi; tanımdaki üs genel $r$'dir, kare yalnız $r = 2$ özel durumudur.

> **Ek bilgi (derste anlatılmadı):** Ortalamada yakınsamanın olasılıkta yakınsamayı gerektirmesi Markov eşitsizliğinden gelir: $P(|X_n - X| \ge \epsilon) \le \mathbb{E}[|X_n - X|^r]/\epsilon^r$. Sağ taraf sıfıra giderse sol taraf da sıfıra gider; bu, WLLN ispatındaki Chebyshev adımının genellemesidir.

## Örnek Sorular

**Soru 1** (ekrandan, 01:50:00): Bir gişe memuru müşterilere bağımsız olarak hizmet veriyor. Hizmet süresi $X_i$ için $\mathbb{E}[X_i] = 2$ dakika ve $\mathrm{Var}(X_i) = 1$. $Y$, 50 müşteriye hizmet için toplam süre olsun. $P(90 < Y < 110)$ olasılığını bulun.

> **Çözüm (derste verildi):** $\mathbb{E}[Y] = 100$, $\mathrm{Var}(Y) = 50$, $\mathrm{SD}(Y) \approx 7{,}07$. $P(90 < Y < 110) = P(-1{,}41 < Z < 1{,}41) = 2\Phi(1{,}41) - 1 \approx 2(0{,}9207) - 1 = 0{,}8414$.

**Soru 2** (ekrandan, 02:10:00): Bir iletişim sistemi paket başına 1000 bit gönderiyor; her bit bağımsız olarak $p = 0{,}1$ olasılıkla hatalı. 120'den fazla hata olma olasılığını bulun.

> **Çözüm (derste verildi):** $Y \sim$ Binom(1000; 0,1), $\mathbb{E}[Y] = 100$, $\mathrm{Var}(Y) = 90$. Süreklilik düzeltmesiyle $P(Y > 120) = P(Y \ge 121) \approx P\left(Z \ge \frac{120{,}5 - 100}{\sqrt{90}}\right) = P(Z \ge 2{,}16) = 1 - \Phi(2{,}16) \approx 0{,}0154$, yaklaşık %1,5.

**Soru 3** (ekrandan, 02:20:00): $X_n \sim$ Uniform($0, 1/n$) ise $X_n$'nin $L^1$ anlamında 0'a yakınsadığını gösterin.

> **Çözüm (derste verildi):** $\mathbb{E}[|X_n - 0|] = \mathbb{E}[X_n] = \frac{1}{2n} \to 0$, dolayısıyla $X_n \xrightarrow{L^1} 0$.

## Dersin Toparlaması

Bu derste örneklem ortalamasından başlanarak olasılık teorisinin iki temel limit teoremi işlendi. Örneklem ortalamasının beklenen değeri gerçek ortalamaya eşittir ve varyansı $\sigma^2/n$ olduğu için gözlem sayısı arttıkça küçülür. Zayıf büyük sayılar yasası bunu olasılık diliyle söyler: örneklem ortalaması olasılıkta gerçek ortalamaya yakınsar; ispatı Chebyshev eşitsizliğinden doğrudan gelir. Hoca bu davranışı Python'da yazdığı bir simülasyonla da gösterdi. Merkezi Limit Teoremi ise asıl dağılım ne olursa olsun, normalleştirilmiş toplamın (ya da ortalamanın) dağılımda standart normale yakınsadığını söyler. Uygulamada toplam yazılır, beklenen değer ve varyans bulunur, normalleştirilir ve standart normal değerleri tablodan ya da yazılımdan alınır; kesikli değişkenlerde süreklilik düzeltmesi yapılır.

Son bölümde dört yakınsama türü ve aralarındaki güç ilişkisi görüldü: dağılımda yakınsama en zayıfıdır ve CLT bunun örneğidir; olasılıkta yakınsamanın örneği WLLN, hemen hemen kesin yakınsamanın örneği SLLN'dir; ortalamada ($L^r$) yakınsama da olasılıkta yakınsamadan güçlüdür. Hoca, CLT'nin ve bu yakınsama kavramlarının çok sayıda uygulaması olduğunu belirterek kitaptaki örnek ve problemlerin çalışılmasını önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
