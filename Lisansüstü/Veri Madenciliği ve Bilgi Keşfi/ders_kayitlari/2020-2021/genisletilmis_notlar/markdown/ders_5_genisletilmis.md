# Ders 5 Genişletilmiş Notu: Değer İndirgeme (ChiMerge ile Ayrıklaştırma) ve Naive Bayes Sınıflandırıcı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Değer İndirgeme ve Öz Nitelik Ayrıklaştırma
- 2. ChiMerge Tekniği
- 3. ChiMerge Örneği
- 4. Sınıflandırmaya Geçiş: Bayes Teoremi
- 5. Naive Bayes Sınıflandırıcı
- 6. Kredi Verisi Üzerinde Naive Bayes Örneği
- 7. Sıfır Olasılık Sorunu ve Laplace Düzeltmesi
- Örnek Sorular

## 1. Değer İndirgeme ve Öz Nitelik Ayrıklaştırma

### 1.1 Nerede kalmıştık

Veri indirgeme (data reduction) konusunda öz nitelik indirgeme (feature reduction) başlığı altında öz nitelik seçimi (feature selection) ve öz nitelik birleştirme (feature composition) yöntemleri görülmüştü. Bu derste aynı slayt setinin ("Data Mining: Data Reduction") kalan bölümü olan değer indirgeme (values reduction) tamamlandı, ardından sınıflandırma yöntemlerine geçildi. Hoca, örnekleri tablette tek tek çözmek çok zaman alacağı için değer indirgeme sunumuna örneklerin çözümlü slaytlarını eklediğini söyledi.

### 1.2 Değer indirgeme nedir

Slayta göre bir öz niteliğin aldığı ayrık değerlerin sayısını azaltmak, veri indirgeme aşamasındaki ikinci teknik grubudur ve bu tekniklere öz nitelik ayrıklaştırma (feature discretization) teknikleri denir (ekrandan, 00:05:00). Görevleri, sürekli öz niteliklerin değerlerini az sayıda aralığa bölmek ve her aralığı bir ayrık sembole eşlemektir.

Bu tekniklerin faydaları slaytta şöyle sıralanır:

- Veri tanımı sadeleşir; veri ve nihai veri madenciliği sonuçları daha kolay anlaşılır.
- Ayrık öz nitelik değerleriyle daha fazla veri madenciliği tekniği uygulanabilir.

Hoca ayrıklaştırmanın aslında daha önce öğrenilen basit veri yumuşatma (data smoothing) işlemiyle de yapılabildiğini hatırlattı: nümerik öz nitelik önce sıralanır, kaç aralığa bölüneceği baştan belirlenir; eşit frekanslı bölmeleme (equal frequency partitioning) yapılıyorsa her aralığa eşit sayıda değer konur, sonra her aralık ortalama değeri, sınır değerleri ya da medyanıyla temsil edilir.

### 1.3 Eski usul ayrıklaştırma ve kesim noktaları

"Eski usul" (old fashioned) ayrıklaştırma, öz nitelik hakkındaki ön bilgiye dayanarak elle yapılır. Slayttaki örnekte bir kişinin yaşı, veri madenciliği sürecinin başında 0 ile 150 yıl arasında sürekli bir değer olarak verilmiştir; sağduyu ya da uzlaşıyla çocuk, ergen, yetişkin, orta yaş ve yaşlı diye kategorik parçalara ayrılabilir. Bu durumda kesim noktaları (cut-off points) öznel olarak tanımlanmış olur (ekrandan, 00:05:00).

Hoca, yaş gibi sosyal bir bilgide bile çocukluğun kaç yaşında başlayıp bittiğine, ergenliğin ya da orta yaşın nereden başladığına karar vermenin kolay olmadığını vurguladı. Günümüzde bu kararın sisteme otomatik verdirilmesi istenir; ancak her alanda bu aralıklara karar verebilecek tecrübeli birini bulmak da kolay değildir. Bu yüzden iki soru cevaplanmalıdır:

- Kesim noktaları hangi değerlerden seçilecek?
- Oluşan her aralığı hangi temsilci değer (representative value) gösterecek?

Temsilci değer kategorik bir ad olabilir (çocukluk, ergenlik, yetişkinlik ya da low, medium, high). Ya da aralıklar 1, 2, 3, 4 gibi kukla değişkenlerle (dummy variable) temsil edilebilir.

## 2. ChiMerge Tekniği

### 2.1 Tanım

ChiMerge, bir öz niteliğin birden çok aralığının kalitesini $\chi^2$ istatistiğiyle analiz eden otomatik bir ayrıklaştırma algoritmasıdır (ekrandan, 00:10:00). Algoritma, birbirine komşu iki aralıktaki verinin dağılımları arasındaki benzerliği örneklerin çıkış sınıflarına göre belirler. $\chi^2$ testinin sonucu çıkış sınıfının aralıklardan bağımsız olduğunu gösteriyorsa aralıklar birleştirilir; aksi halde aralıklar arasındaki fark istatistiksel olarak anlamlıdır ve birleştirme yapılmaz.

Hoca burada hemen bir soru sordu: Bu yöntem için ne söyleyebiliriz? Cevap: ChiMerge **gözetimli (supervised)** bir yöntemdir, çünkü sınıf etiketine ihtiyaç duyar. Komşu aralıkların içindeki değerlerin sınıf etiketlerine bakılır; etiketler birbirine benziyorsa aralıklar birleştirilerek ilerlenir.

### 2.2 Algoritmanın adımları

Slaytta algoritmanın üç temel adımı verilmiştir:

- Nümerik öz niteliğin değerleri küçükten büyüğe sıralanır.
- Sıralı dizi üzerinde her değeri içine alacak, yani her aralıkta tek bir değer olacak şekilde aralık sınırları (başlangıç ve bitiş) tanımlanır.
- Komşu aralıklar arasında $\chi^2$ testi yapılarak aralıkların birleştirilebilir olup olmadığına karar verilir.

Test sonucu bir eşik değeriyle (threshold) karşılaştırılır. Ancak genelde bütün komşu aralık çiftleri için test yapıldıktan sonra yalnız en küçük sonucu veren çift birleştirilir. Yani her iterasyonda tek bir birleştirme yapılır, sonra testler tekrarlanır. Tekrarın nedeni, birleştirilen aralığın üstündeki ve altındaki komşularıyla ilişkisinin değişmesidir.

> **Hocanın vurgusu:** Her iterasyonda yalnız bir birleştirme yapılır. Birleştirmeden sonra bütün hesaplamalar yeniden yapılmalıdır, çünkü yeni aralığın komşularıyla ilişkisi değişmiştir.

### 2.3 $\chi^2$ testi

Test şu formülle hesaplanır:

$$\chi^2 = \sum_{i=1}^{2}\sum_{j=1}^{k} \frac{(A_{ij} - E_{ij})^2}{E_{ij}}$$

- $i$ 1'den 2'ye gider, çünkü test her seferinde iki komşu aralık arasında yapılır.
- $j$ 1'den $k$'ya gider; $k$ veri setindeki sınıf sayısıdır.
- $A_{ij}$: $i$. aralıkta $j$. sınıfa ait örnek sayısı.
- $E_{ij}$: $A_{ij}$'nin beklenen frekansı (expected frequency), $E_{ij} = \dfrac{R_i \cdot C_j}{N}$.
- $R_i$: $i$. aralıktaki örnek sayısı.
- $C_j$: $j$. sınıfa ait örnek sayısı (iki aralıkta toplam).
- $N$: iki aralıktaki toplam örnek sayısı.

> **Ders sonrası not:** Slayttaki formülde pay $(A_{ij} - E_{ij})$ olarak, karesi alınmadan yazılmıştır. Doğrusu $(A_{ij} - E_{ij})^2$'dir; slayttaki sayısal hesaplar da kareli formülle yapılmıştır.

### 2.4 Olumsallık tablosu

Hesap, bir istatistik tablosu, yani olumsallık tablosu (contingency table) üzerinde yapılır. İki sınıflı ($k = 2$) bir problemde iki aralığın birleşmesi incelenirken $2 \times 2$ tablo şu biçimdedir (ekrandan, 00:15:00):

| | Class 1 | Class 2 | $\Sigma$ |
|---|---|---|---|
| Interval-1 | $A_{11}$ | $A_{12}$ | $R_1$ |
| Interval-2 | $A_{21}$ | $A_{22}$ | $R_2$ |
| $\Sigma$ | $C_1$ | $C_2$ | $N$ |

Hoca tabloyu bir matris gibi düşünmeyi önerdi: birinci satır birinci aralıktaki örnekleri, ikinci satır ikinci aralıktaki örnekleri gösterir; sütunlar sınıflardır. Satır toplamları $R_i$, sütun toplamları $C_j$'dir.

## 3. ChiMerge Örneği

### 3.1 Veri seti

Örnekte 12 iki boyutlu örnek vardır: tek bir sürekli öz nitelik F ve çıkış sınıfını gösteren K sütunu (ekrandan, 00:25:00). Sınıf etiketleri 1 ve 2'dir; hoca bunların nümerik değil kategorik düşünülmesi gerektiğini, örneğin 1'in "low", 2'nin "high" anlamına gelebileceğini söyledi. F değerleri tabloya küçükten büyüğe sıralı konmuştur:

| Örnek | F | K |
|---|---|---|
| 1 | 1 | 1 |
| 2 | 3 | 2 |
| 3 | 7 | 1 |
| 4 | 8 | 1 |
| 5 | 9 | 1 |
| 6 | 11 | 2 |
| 7 | 23 | 2 |
| 8 | 37 | 1 |
| 9 | 39 | 2 |
| 10 | 45 | 1 |
| 11 | 46 | 1 |
| 12 | 59 | 1 |

### 3.2 Başlangıç aralıklarının kurulması

Algoritmanın ikinci adımına göre her aralıkta tek bir değer olacak şekilde sınırlar belirlenir. Hoca sınırları tablette, komşu iki değerin mümkün olduğunca tam ortasından seçti; böylece sınır her iki değere eşit uzaklıkta olur:

- İlk değer 1'in alt sınırı 0, 1 ile 3 arası 2.
- 3 ile 7 arası uzaklık 4 birimdir; yarısı alınarak sınır 5 olur.
- 7 ile 8 arası 7.5; 8 ile 9 arası 8.5; 9 ile 11 arası 10.
- 11 ile 23 arası 12 birimdir; yarısı 6 eklenerek 17.
- 23 ile 37 arası 30; 37 ile 39 arası 38; 39 ile 45 arası 42.
- 45 ile 46 arası 45.5; 46 ile 59 arası 52.5; son sınır 60.

Böylece 12 aralık oluşur: $[0,2], [2,5], [5,7.5], [7.5,8.5], [8.5,10], [10,17], [17,30], [30,38], [38,42], [42,45.5], [45.5,52.5], [52.5,60]$.

### 3.3 Sezgisel değerlendirme

Hesaba geçmeden önce hoca şu soruyu sordu: Amaç, tanımlanan her aralığın içinde olabildiğince aynı sınıftan örneklerin bulunmasıdır. Hiç işlem yapmadan, yalnız mantıkla, aralıklar nerede birleşir ve sonunda hangi aralıklar kalır? Bir öğrenci ilk kesim noktasını 5'e koyacağını söyledi; tartışma sonunda hoca, öğrencilerin mantıkla yaptığı bu değerlendirmeyi algoritmanın nasıl istatistiksel olarak yaptığını göreceklerini belirtti.

### 3.4 Birinci test: $[7.5, 8.5]$ ile $[8.5, 10]$

Testin nasıl yapıldığını göstermek için rastgele iki komşu aralık seçildi. $[7.5, 8.5]$ aralığında yalnız 8 değeri (sınıf 1), $[8.5, 10]$ aralığında yalnız 9 değeri (sınıf 1) vardır (ekrandan, 00:40:00):

| | K=1 | K=2 | $\Sigma$ |
|---|---|---|---|
| Interval [7.5, 8.5] | $A_{11}=1$ | $A_{12}=0$ | $R_1=1$ |
| Interval [8.5, 10] | $A_{21}=1$ | $A_{22}=0$ | $R_2=1$ |
| $\Sigma$ | $C_1=2$ | $C_2=0$ | $N=2$ |

Beklenen frekanslar:

- $E_{11} = R_1 C_1 / N = 1 \cdot 2 / 2 = 1$
- $E_{12} = R_1 C_2 / N = 1 \cdot 0 / 2 = 0$
- $E_{21} = R_2 C_1 / N = 1$
- $E_{22} = R_2 C_2 / N = 0$

$E_{12}$ ve $E_{22}$ sıfır çıktığı için formülde sıfıra bölme oluşur ve sonuç sonsuza gider. Bunu önlemek için bu değerler 0.1 alınır:

$$\chi^2 = \frac{(1-1)^2}{1} + \frac{(0-0.1)^2}{0.1} + \frac{(1-1)^2}{1} + \frac{(0-0.1)^2}{0.1} = 0 + 0.1 + 0 + 0.1 = 0.2$$

Serbestlik derecesi $d = 1$ için $\chi^2 = 0.2 < 2.706$ olduğundan, göreli sınıf frekanslarında anlamlı fark yoktur ve seçilen aralıklar birleştirilebilir. Yeni aralık $[7.5, 10]$ olur; daha geniş bir aralık elde edilmiş, ama bu aralığın komşularıyla ilişkisi değişmiştir.

> **Ders sonrası not:** Slayttaki tabloda ilk gösterimde $C_1 = 1$ yazıyordu. Hoca $C_1$'in sütun toplamı, yani birinci sınıfa ait toplam örnek sayısı olduğunu hatırlatarak bunu $C_1 = 2$ olarak düzeltti (00:36:04).

**Soru:** Sayı bölü sıfır sonsuza giderken neden sıfıra olabildiğince yakın bir değer seçiyoruz? Ayrıca 2.706 değeri nereden geliyor?
**Cevap:** 2.706, istatistikteki $\chi^2$ dağılım tablosundan, serbestlik derecesi 1 için seçilmiş bir değerdir. Bir eşik olarak kullanılır ama esnetilebilir: sonunda elde kalan aralık sayısı çok fazlaysa eşik biraz büyütülür, böylece çok sayıda küçük aralık yerine daha az sayıda geniş aralık kalır. Sıfıra bölmede ise amaç işlemin sonucunu alabilmektir; küçük bir değeri ihmal ederek sıfıra bölme probleminden kurtulmak için 0.1 ya da 0.01 gibi sıfıra çok yakın bir değer seçilir.

**Soru:** $\chi^2$ tablosunda serbestlik derecesiyle hangi değer kesiştirilerek 2.706 bulunuyor?
**Cevap:** Hoca değeri hatırlamadığını, tablonun açılıp kontrol edilebileceğini söyledi ve eşiğin esnetilebilir olduğunu, bu örnek için iyi seçilmiş bir değer olduğunu tekrarladı.

> **Ek bilgi (derste anlatılmadı):** 2.706, serbestlik derecesi 1 olan $\chi^2$ dağılımının yüzde 90'lık kantilidir, yani yüzde 10 anlamlılık düzeyine karşılık gelir. İki aralık ve $k$ sınıf için serbestlik derecesi $k - 1$'dir; iki sınıflı örnekte bu 1 eder.

### 3.5 Ara adım: $[0, 7.5]$ ile $[7.5, 10]$

Slaytta birleştirme sürecinin ortasından bir adım daha gösterilir; arada başka birleştirmelerin yapıldığı varsayılır (ekrandan, 00:45:00). Aynı slayt, birleştirmenin her iterasyonda yalnız en küçük $\chi^2$'li komşu çift için yapıldığını ve sürecin bir sonraki en küçük $\chi^2$'li çiftle devam ettiğini belirtir.

> **Ders sonrası not:** Slayt 33'te birleştirmenin "$X^2 >$ threshold" iken yapılacağı yazıyor. Derste anlatılan kural ve bütün örnekler birleştirmenin $\chi^2$ eşiğin **altında** iken yapıldığını gösterir; slayttaki işaret büyük olasılıkla yazım hatasıdır.

$[0, 7.5]$ aralığında 1, 3, 7 değerleri vardır: sınıf 1'den 2, sınıf 2'den 1 örnek, $R_1 = 3$. $[7.5, 10]$ aralığında 8 ve 9 vardır: sınıf 1'den 2, sınıf 2'den 0 örnek, $R_2 = 2$. Sütun toplamları $C_1 = 4$, $C_2 = 1$, $N = 5$.

| | K=1 | K=2 | $\Sigma$ |
|---|---|---|---|
| [0, 7.5] | 2 | 1 | 3 |
| [7.5, 10] | 2 | 0 | 2 |
| $\Sigma$ | 4 | 1 | 5 |

Beklenen frekanslar (ara adım eklendi): $E_{11} = 3 \cdot 4/5 = 2.4$, $E_{12} = 3 \cdot 1/5 = 0.6$, $E_{21} = 2 \cdot 4/5 = 1.6$, $E_{22} = 2 \cdot 1/5 = 0.4$.

$$\chi^2 = \frac{(2-2.4)^2}{2.4} + \frac{(1-0.6)^2}{0.6} + \frac{(2-1.6)^2}{1.6} + \frac{(0-0.4)^2}{0.4} \approx 0.067 + 0.267 + 0.1 + 0.4 = 0.833$$

Hoca sonucu 0.834 olarak verdi (python ile 0.833; fark yuvarlamadandır). Değer eşiğin altında olduğu için bu aralıklar da birleştirilebilir. Birleştirme adımları devam ettirildiğinde sonunda üç aralık kalır: $[0, 10]$, $[10, 42]$, $[42, 60]$. 60 değeri öz niteliğin üst sınırıdır. Bu aralıklar artık 1, 2, 3 gibi kukla değişkenlerle ya da low, medium, high gibi kategorik adlarla temsil edilebilir; ayrıklaştırmanın sonunda elde edilen budur.

### 3.6 Son test: $[0, 10]$ ile $[10, 42]$

Slayt $\chi^2$ testinin bir kez daha, $[0, 10]$ ile $[10, 42]$ için yapılmasını önerir; çünkü sezgisel değerlendirmede bu iki aralığın birleştirilemeyeceği söylenmişti (ekrandan, 00:50:00):

| | K=1 | K=2 | $\Sigma$ |
|---|---|---|---|
| Interval [0, 10] | $A_{11}=4$ | $A_{12}=1$ | $R_1=5$ |
| Interval [10, 42] | $A_{21}=1$ | $A_{22}=3$ | $R_2=4$ |
| $\Sigma$ | $C_1=5$ | $C_2=4$ | $N=9$ |

Slayttaki tabloda $N$ boş bırakılmıştır; hoca toplam örnek sayısını 9 olarak söyledi. Beklenen frekanslar: $E_{11} = 5 \cdot 5/9 = 2.78$, $E_{12} = 5 \cdot 4/9 = 2.22$, $E_{21} = 4 \cdot 5/9 = 2.22$, $E_{22} = 4 \cdot 4/9 = 1.78$.

$$\chi^2 = \frac{(4-2.78)^2}{2.78} + \frac{(1-2.22)^2}{2.22} + \frac{(1-2.22)^2}{2.22} + \frac{(3-1.78)^2}{1.78} = 2.72$$

$\chi^2 = 2.72 > 2.706$ olduğundan iki aralık arasında anlamlı fark vardır; birleştirme önerilmez. ChiMerge ile ayrıklaştırma bu şekilde gerçekleşir. Sayılar python ile doğrulandı (kesin değer 2.7225).

## 4. Sınıflandırmaya Geçiş: Bayes Teoremi

### 4.1 Yeni bölüm

Veri ön işleme kısmı bitti ve sınıflandırma (classification) başlığına geçildi. Bu başlık altında üç farklı sınıflayıcı öğrenilecek; ilki Bayes sınıflandırıcıdır. Slaytlar "Introduction to Data Mining, 2nd Edition" (Tan, Steinbach, Karpatne, Kumar) kitabının "Classification: Alternative Techniques — Bayesian Classifiers" bölümünden alınmıştır (ekrandan, 01:10:00). Hoca bu slaytların konuyu bir örnek üzerinden güzel anlattığını söyledi.

### 4.2 Koşullu olasılık ve Bayes teoremi

Bayes sınıflandırıcı, sınıflandırma problemleri için olasılıksal bir çerçevedir. Koşullu olasılık:

$$P(Y \mid X) = \frac{P(X, Y)}{P(X)}, \qquad P(X \mid Y) = \frac{P(X, Y)}{P(Y)}$$

Bayes teoremi, verilmiş bir $X$ için $Y$'nin olasılığını şöyle yazar:

$$P(Y \mid X) = \frac{P(X \mid Y)\, P(Y)}{P(X)}$$

### 4.3 Menenjit örneği

Hoca, koşullu olasılığın Bayes teoremiyle nasıl hesaplandığını gösteren bu giriş örneğini beğendiğini söyledi. Bir doktor, menenjitin zamanın %50'sinde boyun tutulmasına (stiff neck) yol açtığını biliyor: $P(S \mid M) = 0.5$. Önsel olasılıklar (prior probability) olarak herhangi bir hastanın menenjit olma olasılığı $P(M) = 1/50000$, boyun tutulması görülme olasılığı $P(S) = 1/20$ verilmiştir. Soru: Boyun tutulması olan bir hastanın menenjit olma olasılığı nedir?

$$P(M \mid S) = \frac{P(S \mid M)\, P(M)}{P(S)} = \frac{0.5 \times 1/50000}{1/20} = 0.0002$$

Sonuç python ile doğrulandı.

### 4.4 Bayes teoremini sınıflandırmada kullanmak

Her öz nitelik ve sınıf etiketi rastgele değişken kabul edilir (ekrandan, 01:15:00). Öz nitelikleri $(X_1, X_2, \dots, X_d)$ olan, yani $d$ boyutlu öz nitelik uzayında bir kayıt verildiğinde amaç sınıf $Y$'yi tahmin etmektir. Daha açık söylemek gerekirse, $P(Y \mid X_1, X_2, \dots, X_d)$'yi en büyük yapan $Y$ değeri bulunur. Bu bir sınıf etiketli, yani gözetimli yöntemdir.

Bunun için $Y$'nin alabileceği her değer için olasılık hesaplanır ve en büyük çıkan sınıf etiket olarak atanır. Slayttaki soru, $P(Y \mid X_1, \dots, X_d)$'nin doğrudan veriden kestirilip kestirilemeyeceğidir; Bayes teoremi bunu $P(X_1, \dots, X_d \mid Y)$ ve $P(Y)$ cinsinden yazmayı sağlar.

## 5. Naive Bayes Sınıflandırıcı

### 5.1 Örnek veri

Örnek veri setinde 10 kayıt vardır (ekrandan, 01:20:00). Veri bir kredi ile ilgilidir: Refund (geri ödeme durumu), Marital Status (medeni hal) ve Taxable Income (yıllık vergilendirilebilir gelir) öz nitelikleri, Evade ise çıkış değişkeni (sınıf etiketi, Yes/No) olarak verilmiştir.

| Tid | Refund | Marital Status | Taxable Income | Evade |
|---|---|---|---|---|
| 1 | Yes | Single | 125K | No |
| 2 | No | Married | 100K | No |
| 3 | No | Single | 70K | No |
| 4 | Yes | Married | 120K | No |
| 5 | No | Divorced | 95K | Yes |
| 6 | No | Married | 60K | No |
| 7 | Yes | Divorced | 220K | No |
| 8 | No | Single | 85K | Yes |
| 9 | No | Married | 75K | No |
| 10 | No | Single | 90K | Yes |

Test kaydı: $X = (\text{Refund} = \text{No}, \text{Divorced}, \text{Income} = 120\text{K})$. Bu kişinin Evade değerinin Yes mi No mu olacağı bulunacaktır. Bayes teoremine göre:

$$P(\text{Yes} \mid X) = \frac{P(X \mid \text{Yes})\, P(\text{Yes})}{P(X)}, \qquad P(\text{No} \mid X) = \frac{P(X \mid \text{No})\, P(\text{No})}{P(X)}$$

Bu iki olasılık hesaplanıp karşılaştırılır; büyük olan sınıf etiket olarak atanır. Asıl soru $P(X \mid \text{Yes})$ ve $P(X \mid \text{No})$'nun nasıl kestirileceğidir.

### 5.2 Koşullu bağımsızlık

$X$ bir dizi öz nitelikten oluşur. Bu öz niteliklerin sınıf verildiğinde birbirinden istatistiksel olarak bağımsız olduğu biliniyorsa, koşullu olasılık her bir öz niteliğin o sınıf içindeki olasılıklarının çarpımı olarak yazılabilir:

$$P(X_1, X_2, \dots, X_d \mid Y_j) = P(X_1 \mid Y_j)\, P(X_2 \mid Y_j) \cdots P(X_d \mid Y_j)$$

Slayttaki koşullu bağımsızlık örneği kol boyu ve okuma becerisidir: küçük çocukların kolu yetişkinlere göre kısadır ve okuma becerileri sınırlıdır. Ancak yaş sabit tutulduğunda kol boyu ile okuma becerisi arasında görünür bir ilişki kalmaz; yani bu iki özellik yaş verildiğinde koşullu bağımsızdır.

> **Hocanın vurgusu:** Olasılığı bu çarpım biçiminde yazabilmek için öz niteliklerin birbirinden bağımsız olduğunu biliyor olmak gerekir. Naive Bayes'te bu bir kabuldür: öz niteliklerin bağımsız olduğu varsayılarak olasılık çarpım şeklinde hesaplanır.

Örnek veride (ekrandan, 01:25:00):

$$P(X \mid \text{Yes}) = P(\text{Refund}=\text{No} \mid \text{Yes}) \times P(\text{Divorced} \mid \text{Yes}) \times P(\text{Income}=120\text{K} \mid \text{Yes})$$

$$P(X \mid \text{No}) = P(\text{Refund}=\text{No} \mid \text{No}) \times P(\text{Divorced} \mid \text{No}) \times P(\text{Income}=120\text{K} \mid \text{No})$$

### 5.3 Önsel olasılıklar

Hoca tablette $P(\text{Yes} \mid X)$ ve $P(\text{No} \mid X)$ ifadelerini yazdıktan sonra öğrencilere 10 örnekten kaçının Yes sınıfına ait olduğunu sordu; cevap 3 oldu (ekrandan, 01:30:00). Buna göre $P(\text{Yes}) = 3/10$, $P(\text{No}) = 7/10$. Bütün istatistikler eldeki veri setinden çıkarılır.

### 5.4 Kategorik öz niteliklerin olasılıkları

Yes sınıfında 3 kayıt vardır. Bunların kaçında Refund = No olduğuna bakılır: üçünde de, $P(\text{Refund}=\text{No} \mid \text{Yes}) = 3/3$. Yine Yes sınıfındaki 3 kayıttan kaçının boşanmış olduğuna bakılır: bir tanesi, $P(\text{Divorced} \mid \text{Yes}) = 1/3$. Kategorik öz niteliklerde bu olasılıklar tablodan sayılarak kolayca bulunur.

Hoca, olasılıkları tek tek yazmak yerine her kategorik öz nitelik için sınıfa göre bir sayım tablosu kurmanın hata riskini azalttığını gösterdi. Refund için:

| | Refund = Yes | Refund = No | Toplam |
|---|---|---|---|
| Evade = Yes | 0 | 3 | 3 |
| Evade = No | 3 | 4 | 7 |

Satır toplamlarının 3 ve 7 çıkması, Yes ve No sınıflarındaki örnek sayılarıyla uyuştuğu için sayımın doğru yapıldığını gösteren bir kontroldür. Bu tablodan örneğin $P(\text{Refund}=\text{No} \mid \text{No}) = 4/7$ okunur. Medeni hal için de benzer bir tablo kurulabilir.

### 5.5 Sürekli öz nitelik: normal dağılım

Gelir nümerik (sürekli) bir öz niteliktir; olasılığı sayarak bulunamaz. Kolay bir yol, öz niteliğin her sınıf içinde doğada çok rastlanan normal (Gauss) dağılıma uyduğunu varsaymaktır (ekrandan, 01:35:00):

$$P(X_i \mid Y_j) = \frac{1}{\sqrt{2\pi\sigma_{ij}^2}}\; e^{-\frac{(X_i - \mu_{ij})^2}{2\sigma_{ij}^2}}$$

Her $(X_i, Y_j)$ çifti için ayrı bir dağılım vardır. Dağılımın ortalaması ve varyansı biliniyorsa herhangi bir $x_i$ değerinin olasılığı bu formülden hesaplanır. Bunun için veri seti sınıflara ayrılır ve her sınıftaki gelir değerlerinin ortalaması ve varyansı bulunur.

No sınıfı için hoca gelir değerlerini tablette ayrı bir listeye taşıdı (ekrandan, 01:40:00): 125K, 100K, 70K, 120K, 60K, 220K, 75K (7 kayıt). Bu değerlerin:

- ortalaması $m = 110$,
- örneklem varyansı $s^2 = 2975$, standart sapması $s = 54.54$.

Normal dağılım denkleminde $x = 120$, $m = 110$, $s = 54.54$ yazılır:

$$P(\text{Income}=120 \mid \text{No}) = \frac{1}{\sqrt{2\pi}\,(54.54)}\; e^{-\frac{(120-110)^2}{2(2975)}} = 0.0072$$

Hoca bunu, ortalaması 110 olan bir çan eğrisi üzerinde 120 noktasının olasılığını hesaplamak diye çizerek anlattı. Değer python ile doğrulandı.

> **Ders sonrası not:** Hoca ortalamayı bir yerde 110.5 olarak söyledi; slaytta ve hesapta kullanılan değer 110'dur (python ile 110).

Yes sınıfı için aynı işlem yapılır: gelirler 95K, 85K, 90K; ortalama 90, varyans 25. Bu dağılımda 120 ortalamadan çok uzakta olduğu için $P(\text{Income}=120 \mid \text{Yes}) \approx 1.2 \times 10^{-9}$ olur.

**Soru:** Değer tek bir sayı değil de bir aralık olsaydı (örneğin 120 ile 132 arası), yine normal dağılım kullanabilir miydik?
**Cevap:** Hayır. Öz nitelik aralıklar halinde verilmişse, örneğin 100-120 "low", 120-130 "medium" gibi, aralıklar kendi içinde sıralanabilse bile kategorik gibi kullanılır; normal dağılım kullanılmaz. Değerler tek tek sürekli sayılar olarak veriliyorsa (130 yerine 132, 133 gibi yaklaşık değerler olsa bile) normal dağılım kullanılır.

**Soru:** Gelir öz niteliğinin değerleri sürekli olduğu için mi bu şekilde hesaplanıyor?
**Cevap:** Evet, nümerik, sürekli değerler olduğu için normal dağılımla hesaplanıyor.

## 6. Kredi Verisi Üzerinde Naive Bayes Örneği

### 6.1 Olasılık tablosu

Slayttaki bütün koşullu olasılıklar (ekrandan, 01:45:00):

| Olasılık | Değer |
|---|---|
| P(Refund = Yes \| No) | 3/7 |
| P(Refund = No \| No) | 4/7 |
| P(Refund = Yes \| Yes) | 0 |
| P(Refund = No \| Yes) | 1 |
| P(Marital Status = Single \| No) | 2/7 |
| P(Marital Status = Divorced \| No) | 1/7 |
| P(Marital Status = Married \| No) | 4/7 |
| P(Marital Status = Single \| Yes) | 2/3 |
| P(Marital Status = Divorced \| Yes) | 1/3 |
| P(Marital Status = Married \| Yes) | 0 |

Gelir için: No sınıfında ortalama 110, varyans 2975; Yes sınıfında ortalama 90, varyans 25. Hoca, tabloda test kaydı için gerekmeyen olasılıkların da verildiğini, bunun dikkat dağıtabileceğini, yalnız gerekli olanların kullanılacağını söyledi.

### 6.2 Hesap

Hoca tablette $P(\text{Yes} \mid X)$ formülünü tekrar yazdı ve $P(X \mid \text{Yes})$'deki $X$'in test kaydı (Refund = No, Divorced, Income = 120) olduğunu işaretledi (ekrandan, 01:50:00). Değerler yerine yazılır:

$$P(X \mid \text{No}) = \frac{4}{7} \times \frac{1}{7} \times 0.0072 = 0.0006$$

$$P(X \mid \text{Yes}) = 1 \times \frac{1}{3} \times 1.2 \times 10^{-9} = 4 \times 10^{-10}$$

Önsel olasılıklarla çarpılır (ara adım eklendi): $P(X \mid \text{No})P(\text{No}) \approx 0.000587 \times 0.7 \approx 4.1 \times 10^{-4}$; $P(X \mid \text{Yes})P(\text{Yes}) = 4 \times 10^{-10} \times 0.3 = 1.2 \times 10^{-10}$.

Paydaki $P(X)$ her iki olasılıkta da ortaktır; bu yüzden hesaplanmasına gerek yoktur. Yalnız paylar karşılaştırılarak hangisinin büyük olduğu söylenebilir:

$$P(X \mid \text{No})P(\text{No}) > P(X \mid \text{Yes})P(\text{Yes}) \;\Rightarrow\; P(\text{No} \mid X) > P(\text{Yes} \mid X) \;\Rightarrow\; \text{Class} = \text{No}$$

Değerler python ile doğrulandı.

**Soru:** Orada bir de $P(\text{Yes})$ olması gerekmiyor mu?
**Cevap:** $P(\text{Yes})$ yukarıdaki ifadede duruyor; hoca aşağıya yalnız $P(X \mid \text{Yes})$ kısmını taşıyıp açtığını söyledi.

## 7. Sıfır Olasılık Sorunu ve Laplace Düzeltmesi

### 7.1 Sorun

Slayttaki "Issues with Naive Bayes Classifier" örneğinde 7 numaralı kayıt silinmiş tablo ele alınır (ekrandan, 01:55:00). No sınıfında boşanmış tek kayıt 7 numaralı kayıt olduğu için, silindiğinde $P(\text{Marital Status} = \text{Divorced} \mid \text{No}) = 0$ olur. Kalan olasılıklar slaytta şöyledir: $P(\text{Refund}=\text{Yes} \mid \text{No}) = 2/6$, $P(\text{Refund}=\text{No} \mid \text{No}) = 4/6$, $P(\text{Single} \mid \text{No}) = 2/6$, $P(\text{Married} \mid \text{No}) = 4/6$; Yes sınıfının olasılıkları değişmez.

Bir durum bir sınıfta hiç görülmemişse onun olasılığı sıfır olur ve çarpımın tamamını sıfırlar. Bunun önüne geçmek için o durum için bir örnek eklenmiş gibi düşünülür ve bütün örnek sayıları birer artırılarak bir dengeleme yapılır. Bu işleme Laplace düzeltmesi (Laplace adjustment) denir. Hoca, Laplace düzeltmesinin nasıl yapıldığını gösteren ayrı bir örneği de slaytlara ekleyebileceğini söyledi.

> **Ders sonrası not:** Bu slaytta gelir istatistiklerinin ikinci satırı da "If class = No: sample mean = 90, sample variance = 25" diye yazılmış; bu satır Yes sınıfına aittir. Ayrıca No sınıfı için verilen ortalama 91 ve varyans 685 büyük olasılıkla hatalı ya da farklı yuvarlanmıştır: kalan altı No kaydından (125, 100, 70, 120, 60, 75) ortalama 91.67, örneklem varyansı 746.67 çıkar (python ile). Bu değerler derste ayrıca işlenmedi.

> **Ek bilgi (derste anlatılmadı):** Laplace düzeltmesinin yaygın biçimi $P(X_i = c \mid Y) = \dfrac{n_c + 1}{n + v}$'dir; $n_c$ sınıf içinde o değeri alan örnek sayısı, $n$ sınıftaki örnek sayısı, $v$ öz niteliğin alabileceği farklı değer sayısıdır. Böylece hiçbir olasılık sıfır olmaz ve olasılıkların toplamı yine 1 kalır.

### 7.2 Bağımsızlık kabulü sağlanmazsa

Naive Bayes'te öz niteliklerin bağımsız olduğu kabul edildi. Öz nitelikler arasında böyle bir bağımsızlıktan söz edilemiyorsa Bayes inanç ağı (Bayesian belief network) gibi başka bir teknik kullanılabilir. Hoca bu konuyu örnekleriyle öğrencilerin araştırmasını istedi; lisansüstü eğitimde hocanın ipucu vereceğini, konunun geniş kapsamda öğrenciler tarafından araştırılarak öğrenileceğini vurguladı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:27:02): 12 örnekli ChiMerge veri setinde (F: 1, 3, 7, 8, 9, 11, 23, 37, 39, 45, 46, 59; K: 1, 2, 1, 1, 1, 2, 2, 1, 2, 1, 1, 1) hiç hesap yapmadan, aynı sınıftan örneklerin aynı aralıkta toplanması hedefiyle kesim noktalarını nereye koyarsınız?

> **Çözüm:** Bir öğrenci ilk kesimi 5'e koyacağını söyledi. ChiMerge ile ($\chi^2$ eşiği 2.706) sonuçta kalan aralıklar $[0, 10]$, $[10, 42]$, $[42, 60]$'tır (slayttaki sonuç).

**Soru 2** (ekrandan, 00:40:00): $[7.5, 8.5]$ ve $[8.5, 10]$ aralıkları birleştirilebilir mi?

> **Çözüm:** $A_{11}=1, A_{12}=0, A_{21}=1, A_{22}=0$; $C_1 = 2$, $C_2 = 0$, $N = 2$. $E_{11} = E_{21} = 1$, $E_{12} = E_{22} = 0 \to 0.1$. $\chi^2 = 0 + 0.1 + 0 + 0.1 = 0.2 < 2.706$; birleştirilir, yeni aralık $[7.5, 10]$.

**Soru 3** (derste sözlü, 00:45:08): Birleştirme sürecinin ortasında $[0, 7.5]$ ve $[7.5, 10]$ aralıkları birleştirilebilir mi?

> **Çözüm:** Tablo: $[0,7.5]$ için (2, 1), $[7.5,10]$ için (2, 0); $N = 5$. $E$: 2.4, 0.6, 1.6, 0.4. $\chi^2 \approx 0.834$ (python: 0.833) $< 2.706$; birleştirilir.

**Soru 4** (ekrandan, 00:50:00): $[0, 10]$ ve $[10, 42]$ aralıkları birleştirilebilir mi?

> **Çözüm:** Tablo: (4, 1) ve (1, 3); $C_1 = 5$, $C_2 = 4$, $N = 9$. $E$: 2.78, 2.22, 2.22, 1.78. $\chi^2 = 2.72 > 2.706$; aralıklar arasında anlamlı fark var, birleştirme önerilmez.

**Soru 5** (ekrandan, 01:10:00): Menenjit zamanın %50'sinde boyun tutulmasına yol açıyor; $P(M) = 1/50000$, $P(S) = 1/20$. Boyun tutulması olan bir hastanın menenjit olma olasılığı nedir?

> **Çözüm:** $P(M \mid S) = \dfrac{0.5 \times 1/50000}{1/20} = 0.0002$ (python ile doğrulandı).

**Soru 6** (derste sözlü, 01:29:11): Örnek kredi veri setindeki 10 kayıttan kaçı Yes sınıfına aittir?

> **Çözüm:** 3 kayıt; $P(\text{Yes}) = 3/10$, $P(\text{No}) = 7/10$.

**Soru 7** (ekrandan, 01:20:00 ve 01:45:00): Kredi veri setine göre $X = (\text{Refund}=\text{No}, \text{Divorced}, \text{Income}=120\text{K})$ test kaydını Naive Bayes ile sınıflandırın.

> **Çözüm:** $P(\text{Income}=120 \mid \text{No}) = 0.0072$ (ortalama 110, varyans 2975), $P(\text{Income}=120 \mid \text{Yes}) = 1.2 \times 10^{-9}$ (ortalama 90, varyans 25). $P(X \mid \text{No}) = 4/7 \times 1/7 \times 0.0072 = 0.0006$; $P(X \mid \text{Yes}) = 1 \times 1/3 \times 1.2 \times 10^{-9} = 4 \times 10^{-10}$. $P(X \mid \text{No})P(\text{No}) > P(X \mid \text{Yes})P(\text{Yes})$, sınıf = No.

## Dersin Toparlaması

Dersin ilk bölümünde veri indirgemenin son konusu olan değer indirgeme tamamlandı. Sürekli bir öz niteliği az sayıda anlamlı aralığa bölmek için elle belirlenen öznel kesim noktaları yerine, sınıf etiketlerini kullanan gözetimli bir yöntem olan ChiMerge görüldü. Algoritma her değeri ayrı bir aralıkla başlatıp, komşu aralıkların sınıf dağılımlarını $\chi^2$ testiyle karşılaştırarak, her iterasyonda en benzer çifti birleştirir; eşiği aşan çiftler ayrı kalır. Örnekte 12 aralık sonunda üç aralığa indi.

İkinci bölümde sınıflandırmaya geçildi ve ilk sınıflayıcı olarak Bayes sınıflandırıcı işlendi. Bayes teoremiyle sonsal olasılık yazıldı, öz niteliklerin koşullu bağımsız olduğu kabulüyle (Naive Bayes) koşullu olasılık tek tek öz nitelik olasılıklarının çarpımına indirildi. Kategorik öz nitelikler sayımla, sürekli öz nitelikler sınıf içi normal dağılımla kestirildi ve bir kredi veri setinde test kaydı No sınıfına atandı. Sıfır olasılık sorunu için Laplace düzeltmesi, bağımsızlık kabulü sağlanmadığında ise Bayes inanç ağları anıldı; bu son konunun öğrenciler tarafından araştırılması istendi. Sınıflandırma başlığı altında iki sınıflayıcı daha işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
