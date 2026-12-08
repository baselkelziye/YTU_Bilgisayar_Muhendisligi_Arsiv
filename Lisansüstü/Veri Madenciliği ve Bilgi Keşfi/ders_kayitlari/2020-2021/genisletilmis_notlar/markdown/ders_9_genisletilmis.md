# Ders 9 Genişletilmiş Notu: K-Means ve EM ile Bölümlemeli Kümeleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Karar ağacında bölme noktası sayısı üzerine kısa not
- 2. Kümelemeye giriş
- 3. Kümeleme türleri
- 4. Mesafe ölçüleri
- 5. K-means kümeleme
- 6. Yedi örnekli K-means örneği
- 7. K değerinin seçimi
- 8. EM (Expectation Maximization) ile kümeleme
- 9. EM ve K-means ilişkisi, çok boyutlu EM
- 10. Soru-cevaplar: atama, bağımsızlık, aykırı değerler
- 11. Uygulama alanları
- Örnek Sorular

## 1. Karar Ağacında Bölme Noktası Sayısı Üzerine Kısa Not

Dersin başındaki idari konuşmanın ardından, önceki sınavdaki bir karar ağacı sorusu üzerine akademik bir soru konuşuldu. Bir öğrenci, gelir aralığı (income range) öz niteliğinin tek başına veriyi saf biçimde ayırabildiğini söyledi: 75'ten küçükler "no", 75 ile 95 arası "yes", 95'ten büyükler "no" çıkıyordu.

Hoca bu çözümün gelir öz niteliğini iki kırılma noktasıyla üç parçaya böldüğünü belirtti. Derste anlatılan standartta, sürekli bir öz nitelik için karar ağacında **tek bir bölme noktası (split point)** kullanılır ve öz nitelik iki dala ayrılır. İki bölme noktası kullanıldığı için problem tek seviyede çözülebilir gibi görünmüştür; tek bölme noktası standardıyla çözüm farklılaşır.

> **Hocanın vurgusu:** Sürekli öz nitelikte tek bir split point kullanılır; iki split point kullanmak çözümü farklılaştırır.

## 2. Kümelemeye Giriş

Dönemin başında veri madenciliği stratejileri konuşulurken sınıflama, yani eğiticili öğrenme (supervised learning) ele alınmıştı. Bu hafta eğiticisiz öğrenmeye (unsupervised learning), yani **kümelemeye (clustering)** geçildi.

Kümelemede elimizdeki verinin sınıf etiketi yoktur. Örnekler (sample) arasındaki benzerlik ya da mesafe hesaplanır ve birbirine benzeyen örnekler aynı gruba konarak bir küme yapısı oluşturulur.

Kullanım alanlarına örnekler:

- Metin madenciliği (text mining) uygulamaları.
- Gönderilmiş postaların gruplanması.
- Müşterilerin alışveriş örüntülerinin (pattern) çıkarılması.
- Görüntü işlemede bölgelerin bulunması.

## 3. Kümeleme Türleri

Slaytta kümeleme yöntemleri iki ana gruba ayrıldı (ekrandan, 00:35:00):

- **Hiyerarşik algoritmalar:** Önceden kurulmuş kümeleri kullanarak ardışık kümeler bulur.
  - *Agglomerative ("bottom-up")*: Her eleman ayrı bir küme olarak başlar; kümeler birleştirilerek giderek büyür (aşağıdan yukarıya).
  - *Divisive ("top-down")*: Bütün veri tek küme olarak başlar; giderek daha küçük kümelere bölünür (yukarıdan aşağıya).
- **Bölümlemeli kümeleme (partitional clustering):** Bütün kümeleri bir seferde belirler. Bu gruba girenler:
  - K-means ve türevleri,
  - Fuzzy c-means kümeleme,
  - QT kümeleme algoritması,
  - Self-Organizing Feature Maps (SOFM).

Hiyerarşik algoritmalar bir sonraki haftanın konusudur. Bu haftanın konusu bölümlemeli kümelemedir. Hoca, K-means öğrenildikten sonra fuzzy c-means, EM (expectation maximization) ve SOFM yapılarının çok kolay kavranacağını söyledi; çünkü bunlar K-means'in mantığından türetilmiş ve onu iyileştiren yöntemlerdir. Fuzzy tarafına merakı olanlar için fuzzy c-means ilginç bir algoritmadır.

## 4. Mesafe Ölçüleri

Kümeleme örnekler arasındaki mesafeye ya da benzerliğe dayandığı için mesafe ölçüleri (distance measures) daha ayrıntılı ele alındı. Derste şimdiye kadar yalnız Öklid mesafesi kullanılmıştı; başka ölçüler de vardır.

**Öklid mesafesi (L2 normu).** $x$ ve $y$ iki örnek, $p$ öz nitelik sayısı (boyut) olsun:

$$d(x,y) = \sqrt{\sum_{i=1}^{p} |x_i - y_i|^2}$$

Her öz nitelikteki farkın kareleri toplanır ve karekök alınır. Formülde mutlak değer vardır, ama kare alındığında işaret zaten ortadan kalktığı için bunun pratikte bir etkisi yoktur.

**Manhattan mesafesi (L1 normu).** Farkların mutlak değerleri toplanır:

$$d(x,y) = \sum_{i=1}^{p} |x_i - y_i|$$

**Maksimum normu** (ekrandan, 00:40:00):

$$d(x,y) = \max_{1 \le i \le p} |x_i - y_i|$$

Hoca bu kavramları yeni duyan olup olmadığını sordu; sınıf bildiğini belirtince ayrıntıya girmedi.

> **Ek bilgi (derste anlatılmadı):** L1 mesafesine "Manhattan" denmesinin nedeni büyük olasılıkla, ızgara biçimindeki sokaklarda iki nokta arasında yalnız yatay ve dikey hareketle gidilen yolun uzunluğu olmasıdır. Maksimum normu ise $L_\infty$ normu ya da Chebyshev mesafesi olarak da bilinir.

Slayttaki diğer ölçüler (ekrandan, 00:40:00):

- **Mahalanobis mesafesi:** Değişkenlerdeki farklı ölçekleri ve korelasyonları düzeltir. Öz nitelikler normalize edilmemiş ve farklı ölçeklerdeyse daha doğru sonuç verir; bu yüzden bir alternatif olarak tercih edilir.
- **İç çarpım uzayı (inner product space):** Yüksek boyutlu veri kümelenirken iki vektör arasındaki açı mesafe ölçüsü olarak kullanılabilir.
- **Hamming mesafesi** (bazen edit distance): Bir elemanı diğerine çevirmek için gereken en az yer değiştirme sayısını ölçer. Daha önce kategorik öz nitelikler için konuşulmuştu; adında "distance" geçse de aslında bir benzerlik ölçüsü gibi kullanılır.

## 5. K-means Kümeleme

### 5.1 Tanım ve amaç

Elimizde $n$ örnek vardır ve bunları $K$ adet gruba (partition) ayırmak istiyoruz. Burada $K < n$'dir, yani küme sayısı örnek sayısından küçüktür. Slayttaki ifadeyle (ekrandan, 00:45:00):

- K-means, nesneleri öz niteliklerine göre $K$ gruba ayıran bir algoritmadır.
- $K$ pozitif bir tam sayıdır.
- Gruplama, veriler ile ait oldukları küme merkezi arasındaki uzaklıkların kareleri toplamını en küçük yaparak yapılır.

Oluşturulan kümeler birbiriyle kesişmeyen (disjoint), birbirinden tamamen ayrı alt kümelerdir. En küçük yapılmak istenen ölçüt:

$$J = \sum_{j=1}^{K} \sum_{n \in S_j} \lVert x_n - \mu_j \rVert^2$$

Burada $K$ küme sayısı, $S_j$ $j$. kümenin elemanları, $\mu_j$ $j$. kümenin merkezi, $x_n$ bu kümenin bir elemanıdır. Yani her kümedeki örneklerin kendi merkezlerine uzaklıklarının kareleri toplanır; bu toplamı en küçük yapan merkezler ve küme elemanları aranır.

### 5.2 Katı atama ve EM ile ilk karşılaştırma

K-means'te **katı atama (hard assignment)** vardır: bir örnek bir kümenin elemanıdır ya da değildir. Hoca burada EM yöntemine kısa bir giriş yaptı: EM'de her kümenin normal (Gauss) dağılım gösterdiği varsayılır; kümedeki örneklerin ortalaması ve standart sapması Gauss fonksiyonunun ortalaması ve standart sapması olarak alınır ve her örneğin o kümeye ait olma olasılığı hesaplanır. Merkeze yakın örnek o kümeye yüksek olasılıkla, uzak örnek düşük olasılıkla aittir. Hocaya göre EM, K-means'ten türetilmiş bir yöntemdir.

### 5.3 Algoritmanın adımları

Akış şemasında ve adım slaytlarında anlatılan sıra şöyledir:

1. **$K$'nın verilmesi:** Veri setinin kaç kümeye ayrılacağı dışarıdan verilir. Bu aslında zor bir karardır; her problemde küme sayısı baştan öngörülemeyebilir. Bu yüzden farklı $K$ değerleriyle deneme yapılabilir.
2. **Başlangıç merkezlerinin seçimi:** $K$ adet küme merkezi (centroid) örnek uzayından seçilir. Seçenekler:
   - rastgele seçmek,
   - verideki ilk $K$ örneği tek elemanlı kümeler olarak almak (slaytta "first K training samples" yazıyordu; hoca burada bir eğitim aşaması olmadığı için "training" demenin doğru olmadığını belirtti),
   - uzayda birbirinden en uzak $K$ noktayı seçmek.
3. **Atama ve güncelleme** (ekrandan, 00:50:00): Her örnek sırayla alınır ve her küme merkezine uzaklığı hesaplanır. Örnek en yakın merkezin kümesinde değilse o kümeye geçirilir; örneği kazanan ve kaybeden kümelerin merkezleri güncellenir.
4. **Durma kontrolü:** Adım 3, yakınsama sağlanana kadar tekrarlanır; yani veri üzerinden bir geçiş hiçbir yeni atamaya yol açmayana kadar.

Durma koşulu olarak başka seçenekler de kullanılabilir: belirli bir iterasyon sayısı ya da $J$'nin belirli bir değere inmesi.

Hoca, slayttaki adımların sıralamasında bir maddenin yanlış yere konduğunu ve akışın biraz karışık göründüğünü belirtti; doğru sıra yukarıdaki gibidir.

## 6. Yedi Örnekli K-means Örneği

### 6.1 Veri ve başlangıç

Örnek iki boyutlu düzlemde verilmiştir (ekrandan, 01:00:00). Hoca, iki boyutta kümeleri gözle ayırmanın kolay olduğunu, ama $n$ boyutlu bir uzayda bunun gözle yapılamayacağını, bu yüzden algoritmanın işimizi kolaylaştırdığını hatırlattı.

| Örnek | Değişken 1 | Değişken 2 |
|---|---|---|
| 1 | 1.0 | 1.0 |
| 2 | 1.5 | 2.0 |
| 3 | 3.0 | 4.0 |
| 4 | 5.0 | 7.0 |
| 5 | 3.5 | 5.0 |
| 6 | 4.5 | 5.0 |
| 7 | 3.5 | 4.5 |

$K = 2$ alınır. Başlangıç merkezleri rastgele seçilmiş gibi 1. ve 4. örneklerdir:

| | Örnek | Ortalama vektörü |
|---|---|---|
| Grup 1 | 1 | (1.0, 1.0) |
| Grup 2 | 4 | (5.0, 7.0) |

### 6.2 Birinci iterasyon: uzaklıklar ve atama

Her örneğin iki merkeze Öklid uzaklığı hesaplanır (ekrandan, 00:55:00). Örneğin 1. örnek birinci merkezin kendisi olduğu için ona uzaklığı 0'dır. İkinci merkeze, yani (5, 7) noktasına uzaklığı için birinci değişkendeki fark 4, ikinci değişkendeki fark 6'dır:

$$d = \sqrt{4^2 + 6^2} = \sqrt{52} \approx 7.21$$

2. örnek için slayttaki hesap:

$$d(m_1, 2) = \sqrt{|1.0-1.5|^2 + |1.0-2.0|^2} = \sqrt{1.25} \approx 1.12$$

$$d(m_2, 2) = \sqrt{|5.0-1.5|^2 + |7.0-2.0|^2} = \sqrt{37.25} \approx 6.10$$

Bütün uzaklıklar (gri hücreler, örneğin atandığı kümeyi gösterir):

| Örnek | Merkez 1 | Merkez 2 | Atanan küme |
|---|---|---|---|
| 1 | 0 | 7.21 | 1 |
| 2 (1.5, 2.0) | 1.12 | 6.10 | 1 |
| 3 | 3.61 | 3.61 | 1 |
| 4 | 7.21 | 0 | 2 |
| 5 | 4.72 | 2.5 | 2 |
| 6 | 5.31 | 2.06 | 2 |
| 7 | 4.30 | 2.92 | 2 |

> **Ders sonrası not:** 6. örnek için $\sqrt{3.5^2 + 4^2} = \sqrt{28.25} = 5.315$ çıkar; slayttaki 5.31 ile python sonucu 5.32 arasındaki fark yalnız yuvarlamadandır. Diğer bütün değerler python ile doğrulandı.

3. örnek iki merkeze de eşit uzaklıktadır (3.61). Hoca bunun önemli olmadığını anlattı: ilk iterasyonda hangi kümeye atanırsa atansın, sonraki iterasyonda gerekirse kendiliğinden düzelir. Bu durum aslında "yanlış atama" da değildir, iki uzaklık eşittir. Algoritmada genellikle ilk yapılan karşılaştırmanın sonucu kullanılır; slaytta da örnek 1. kümeye yazılmıştır.

Böylece kümeler {1, 2, 3} ve {4, 5, 6, 7} olur.

### 6.3 Yeni merkezler

Her kümenin yeni merkezi, o kümedeki örneklerin ortalamasıdır (ekrandan, 00:55:00):

$$m_1 = \left(\tfrac{1}{3}(1.0+1.5+3.0),\ \tfrac{1}{3}(1.0+2.0+4.0)\right) = (1.83,\ 2.33)$$

$$m_2 = \left(\tfrac{1}{4}(5.0+3.5+4.5+3.5),\ \tfrac{1}{4}(7.0+5.0+5.0+4.5)\right) = (4.12,\ 5.38)$$

Grafikte çizildiğinde merkezlerin kaydığı görülür.

### 6.4 İkinci iterasyon ve sonuç

Yeni merkezlerle bütün örneklerin uzaklıkları yeniden hesaplanır. Derste anlatılan sonuç: 1. ve 2. örnekler birinci kümede kalır, 3. örnek ikinci kümeye geçer; ikinci kümede beş örnek olur. Bu tablonun karesi yoktur; değerler python ile hesaplandı (ara adım eklendi):

| Örnek | $m_1 = (1.83, 2.33)$ | $m_2 = (4.12, 5.38)$ | Atanan küme |
|---|---|---|---|
| 1 | 1.57 | 5.38 | 1 |
| 2 | 0.47 | 4.28 | 1 |
| 3 | 2.03 | 1.78 | 2 |
| 4 | 5.64 | 1.85 | 2 |
| 5 | 3.14 | 0.73 | 2 |
| 6 | 3.77 | 0.53 | 2 |
| 7 | 2.73 | 1.08 | 2 |

Yeni merkezler bu kez birinci küme için iki örneğin, ikinci küme için beş örneğin ortalamasıdır: $m_1 = (1.25,\ 1.5)$ ve $m_2 = (3.9,\ 5.1)$ (ara adım eklendi). Bu merkezlerle bir sonraki iterasyonda hiçbir atama değişmez; algoritma durur. Son kümeler {1, 2} ve {3, 4, 5, 6, 7} olur. Slayttaki son grafik de iki örneğin birinci, beş örneğin ikinci kümede olduğu bu nihai durumu gösteriyordu.

Python ile hesaplanan $J$ değerleri iterasyonlar boyunca 33.25, 11.23 ve 8.53 olarak azalır; bu, algoritmanın $J$'yi küçülttüğünü gösterir (ara adım eklendi).

### 6.5 Genelleme ve üç kümeli hâl

Hoca bu örneğin iki değişkenle yapıldığını, ama aynı işlemin beş ya da on beş boyutlu bir öz nitelik uzayında da aynı Öklid kuralıyla (ya da başka bir mesafe ölçüsüyle) yapılabileceğini vurguladı. Küme sayısı da uygulamaya göre 3, 5 vb. seçilebilir; örneğin bir müşteri kümeleme uygulamasında müşterileri kaç gruba ayırmak istediğinize göre $K$ belirlenir.

Aynı örnek slaytta $K = 3$ için de gösterildi: ilk üç örnek başlangıç merkezi alındı, her örneğin $M_1$, $M_2$, $M_3$ merkezlerine uzaklığı üç sütunda hesaplandı ve birinci ve ikinci adım sonundaki kümeler gösterildi. <!-- BELİRSİZ: K=3 tablosunun ve sonuç kümelerinin karesi yok; slayttaki değerler nota alınamadı. -->

## 7. K Değerinin Seçimi

Bir öğrenci, $K$'yı seçmek için 2'den başlayıp belli bir sayıya kadar gitmeyi, kümeler arası uzaklığın büyük, küme içi standart sapmanın küçük olduğu noktayı bir grafikle belirlemeyi önerdi. Hoca bunu onayladı: $K$ baştan bilinmediği için farklı $K$ değerleri (2, 3, 4, ...) için maliyet $J$ hesaplanır ve grafiği çizilir. Grafikte **dirsek (elbow)** denen kırılma noktası uygun $K$'yı gösterir. Hangi $K$'nın uygun olduğuna karar vermek önemli adımlardan biridir.

> **Ek bilgi (derste anlatılmadı):** Optimum çözümlerde $K$ arttıkça $J$ büyük olasılıkla hep azalır ($K = n$ olduğunda $J = 0$). Bu yüzden en küçük $J$ değil, $J$'deki azalmanın belirgin biçimde yavaşladığı nokta seçilir.

## 8. EM (Expectation Maximization) ile Kümeleme

Aradan sonra K-means'e çok benzeyen EM kümeleme anlatıldı. Kaynak olarak bir kitap bölümü (PDF) kullanıldı ve hoca tablet ile üzerine çizimler yaptı.

### 8.1 Katı atamadan yumuşak atamaya

K-means'te her örnek bir kümeye 0-1 biçiminde aittir ya da değildir (hard assignment). EM'de ise **yumuşak atama (soft assignment)** yapılır: her örneğin her kümeye ait olma olasılığı vardır. Bu olasılık Bayes teoremiyle hesaplanır.

### 8.2 Bayes teoremi

Daha önce Naive Bayes sınıflamada kullanılan Bayes teoremi burada şöyle yazılır (ekrandan, 01:20:00):

$$P(\mathbf{x}_j) = \sum_{i=1}^{k} P(C_i \text{ and } \mathbf{x}_j) = \sum_{i=1}^{k} P(\mathbf{x}_j \mid C_i)\, P(C_i)$$

$$P(C_i \mid \mathbf{x}_j) = \frac{P(C_i \text{ and } \mathbf{x}_j)}{P(\mathbf{x}_j)} = \frac{P(\mathbf{x}_j \mid C_i)\, P(C_i)}{\sum_{a=1}^{k} P(\mathbf{x}_j \mid C_a)\, P(C_a)}$$

Yani:

$$\text{Sonsal olasılık } P(C_i \mid \mathbf{x}_j) = \frac{\text{Olabilirlik } P(\mathbf{x}_j \mid C_i) \times \text{Önsel olasılık } P(C_i)}{\text{Normalizasyon terimi } P(\mathbf{x}_j)}$$

Burada $P(C_i)$, $C_i$ kümesinin olma olasılığıdır; $P(\mathbf{x}_j \mid C_i)$, $C_i$ kümesi içinde $\mathbf{x}_j$'nin olma olasılığıdır (olabilirlik, likelihood). Paydadaki $P(\mathbf{x}_j)$ bütün kümeler üzerinden toplanan bir normalizasyon terimidir. Bilmediğimiz şey, bir noktanın verilen bir kümeye ait olma sonsal olasılığıdır; bunu, kümelerin olasılık modelinden hesaplayabildiğimiz olabilirlik ve önsel olasılık cinsinden buluruz.

### 8.3 Olabilirliğin normal dağılımla hesaplanması

Olabilirlik, her kümenin normal dağılım gösterdiği varsayılarak hesaplanır. Her $C_i$ kümesi için ortalama $\mu_i$ ve varyans $\sigma_i^2$ bilindiğinde, $\mathbf{x}_j$'nin bu dağılımdaki olabilirliği normal dağılım fonksiyonundan bulunur.

Hoca bunu tek boyutlu bir çizimle anlattı: $x$ ekseni üzerinde iki kümenin dağılımı çizilir, biri bir renkle ($C_1$), diğeri başka renkle ($C_2$). Her dağılımın ortalaması ve varyansı bilinir. Eksen üzerindeki herhangi bir $x$ değeri için bu değerin $C_1$'e ait olma ve $C_2$'ye ait olma olasılıkları, olabilirlik fonksiyonu üzerinden ayrı ayrı hesaplanabilir. Yapının özü budur.

### 8.4 Tek boyutta EM

Kaynaktaki tek boyutlu anlatım şöyledir (ekrandan, 01:25:00): Veri setinin $k = 2$ normal dağılımın karışımından, $f(x \mid \mu_1, \sigma_1^2)$ ve $f(x \mid \mu_2, \sigma_2^2)$, üretildiği varsayılır. Bu iki dağılım bulmak istediğimiz iki kümeyi temsil eder. Ancak elimizde yalnız karışımdan üretilmiş veri noktaları vardır; $\mu_1, \sigma_1^2, \mu_2, \sigma_2^2$ küme parametrelerini bilmeyiz. Amaç bu parametreleri EM yaklaşımıyla tahmin etmektir. Merkezler her değiştiğinde parametreler yeniden hesaplanır. EM üç adımdan oluşur: **ilklendirme, beklenti, maksimizasyon**.

**İlklendirme (initialization).** Her $C_i$ kümesi için ($i = 1, 2, \ldots, k$) $\mu_i$ ve $\sigma_i^2$ rastgele seçilir; K-means'te başlangıç merkezlerinin rastgele seçilmesine benzer. Ayrıca

$$P(C_i) = \frac{1}{k}$$

alınır; yani iki küme varsa her kümenin olasılığı başta $1/2$'dir.

**Beklenti adımı (expectation step).** $k$ kümenin parametreleri $\mu_i, \sigma_i^2, P(C_i)$ verildiğinde, bütün noktalar $x_j$ ($j = 1, \ldots, n$) ve bütün kümeler $C_i$ için olabilirlik hesaplanır. Normal dağılım varsayımıyla (ekrandan, 01:25:00):

$$P(x_j \mid C_i) = f(x_j \mid \mu_i, \sigma_i^2) = \frac{1}{\sqrt{2\pi}\,\sigma_i}\, e^{-\frac{(x_j - \mu_i)^2}{2\sigma_i^2}}$$

Herhangi bir $x_j$ için bu denklemde $x_j$, $\mu_i$ ve $\sigma_i$ yerine yazılarak fonksiyonun değeri bulunur. Sonra bu olabilirlik Bayes teoreminde yerine konur (ekrandan, 01:30:00):

$$P(C_i \mid x_j) = \frac{f(x_j \mid \mu_i, \sigma_i^2)\, P(C_i)}{\sum_{a=1}^{k} f(x_j \mid \mu_a, \sigma_a^2)\, P(C_a)}$$

**Maksimizasyon adımı (maximization step).** Bütün sonsal olasılıklar $P(C_i \mid x_j)$ bulunduktan sonra küme parametreleri $\mu_i'$, $\sigma_i'^2$, $P'(C_i)$ yeniden tahmin edilir. Kolaylık için bir noktanın $C_i$ kümesindeki **ağırlığı (weight)** şöyle tanımlanır:

$$w_i(x_j) = P(C_i \mid x_j)$$

Yeni ortalama, bütün noktaların ağırlıklı ortalamasıdır (ekrandan, 01:35:00):

$$\mu_i' = \frac{\sum_{j=1}^{n} w_i(x_j)\, x_j}{\sum_{j=1}^{n} w_i(x_j)}$$

Yeni varyans, bütün noktalar üzerinden ağırlıklı varyanstır:

$$\sigma_i'^2 = \frac{\sum_{j=1}^{n} w_i(x_j)\,(x_j - \mu_i)^2}{\sum_{j=1}^{n} w_i(x_j)}$$

Son olarak yeni küme olasılığı, toplam ağırlığın bu kümeye düşen payıdır:

$$P'(C_i) = \frac{\sum_{j=1}^{n} w_i(x_j)}{\sum_{a=1}^{k} \sum_{j=1}^{n} w_a(x_j)}$$

Güncellenmiş parametreler ve önsel olasılıklarla beklenti ve maksimizasyon adımları, örneğin ortalamalar bir iterasyondan diğerine çok az değişene kadar tekrarlanır (ekrandan, 01:55:00). Kaynakta ayrıca kümeler için normal karışım modeli varsayılsa da, $P(x_j \mid C_i)$'nin hesaplanma biçimi değiştirilerek EM'in başka modellere de uygulanabileceği belirtiliyor.

### 8.5 Ağırlıklı ortalamanın mantığı

Hoca bu kısmı "lütfen dikkat" diyerek birkaç kez vurguladı. K-means örneğinde yedi örnek vardı; bir kümeye ait örneklerin yalnızca kendi ortalaması alınarak yeni merkez bulunuyordu. EM'de ise veri setindeki **bütün** örnekler ($j = 1, \ldots, n$) her kümenin yeni merkezinin hesabına katılır; her biri o kümeye ait olma olasılığıyla, yani ağırlığıyla çarpılır. Bu bir ağırlıklı ortalamadır.

Varyans için de aynı mantık geçerlidir. Normalde bir kümenin varyansı, örneklerin ortalamadan farklarının kareleri toplamının örnek sayısının bir eksiğine bölünmesiyle bulunur. EM'de bu farklar ağırlıkla çarpılarak ağırlıklı varyans hesaplanır. Böylece her küme için bir merkez, bir varyans ve bir küme olasılığı elde edilir.

> **Hocanın vurgusu:** K-means'te bir örnek yalnız kendi kümesinin merkezini etkiler. EM'de bir örnek bütün kümelerin merkezlerini, o kümelere ait olma olasılığı oranında etkiler. Bu mantığı anlamak çok önemlidir.

> **Ek bilgi (derste anlatılmadı):** Slayttaki ağırlıklı varyans formülü ağırlıkların toplamına böler; bu büyük olasılıkla ağırlıklı en çok olabilirlik tahminidir. Derste hatırlatılan $n-1$ ile bölme ise yansız örnek varyansıdır. EM'in standart biçiminde payda ağırlıklar toplamıdır; varyans formülündeki $\mu_i$ yerine çoğu kaynakta yeni ortalama $\mu_i'$ kullanılır.

## 9. EM ve K-means İlişkisi, Çok Boyutlu EM

### 9.1 K-means, EM'in özel bir durumudur

Kaynakta "K-Means as specialization of EM" başlığıyla şu gösteriliyor (ekrandan, 01:45:00): Olabilirlik fonksiyonu şöyle değiştirilirse K-means algoritması elde edilir:

$$P(x_j \mid C_i) = \begin{cases} 1 & \text{eğer } C_i = \arg\min_a \{\delta(x_j, \mu_a)\} \\ 0 & \text{aksi hâlde} \end{cases}$$

Yani $x_j$ örneğinin $\mu_a$ merkezine uzaklığını en küçük yapan küme seçilir, ona 1, diğerlerine 0 verilir. Böylece katı atama yapılır ve EM yöntemi K-means olarak kullanılabilir.

### 9.2 İki boyutta görselleştirme

Hoca tablet üzerinde iki boyutlu bir çizim yaptı (ekrandan, 01:45:00): iki eksen "Var 1" ve "Var 2" olarak adlandırıldı. Bir küme merkezi ve varyansına göre bir küme bir renkle, ikinci küme başka bir renkle çizildi. Gauss dağılımlarının bir de yüksekliği vardır; bunu üçüncü bir boyut gibi düşünmek gerekir. Gauss dağılımının etek denen alt uçlarında da, çok düşük de olsa bir olasılık hesaplanabilir. İki kümenin kesiştiği bölgedeki noktalar her iki kümeyi de belli oranlarda etkiler.

Yöntemin **Gauss karışım modeli (Gaussian mixture model)** diye anılmasının nedeni budur: birbirinin içine geçmiş Gauss dağılımları vardır ve bu dağılımların bütünü sistemi oluşturur. Üçüncü bir küme ya da hepsini kapsayan daha büyük bir küme de olabilirdi; merkezler farklı yerlere kaymış olabilirdi. Önemli olan yapının mantığını kavramaktır.

### 9.3 Çok boyutlu EM

Tek boyutta varyans $\sigma$ ile gösterilir; $d$ boyutlu uzayda ise ortalama ve varyans vektör ve matris olur (ekrandan, 01:45:00):

- Her $C_i$ kümesi için $d$ boyutlu ortalama vektörü (mean vector): $\boldsymbol{\mu}_i = (\mu_i^1, \mu_i^2, \ldots, \mu_i^d)$. Her bileşen bir öz niteliğin ortalamasıdır.
- $d \times d$ kovaryans matrisi $\Sigma_i$. Ana köşegen her öz niteliğin kendisiyle değişimini, yani varyansını gösterir; köşegen dışı elemanlar öz nitelik çiftlerinin kovaryanslarıdır.

Olabilirlik için çok boyutlu Gauss dağılımı kullanılır. Hoca tek boyutlu formülle farkı şöyle anlattı: tek boyuttaki $\sqrt{2\pi\sigma^2}$ yerine $(2\pi)^{d/2}$ ve $|\Sigma_i|^{1/2}$ gelir; üstel kısımda ise $(\mathbf{x}_j - \boldsymbol{\mu}_i)$'nin transpozu, $\Sigma_i$'nin tersi ve $(\mathbf{x}_j - \boldsymbol{\mu}_i)$ çarpılır:

$$f(\mathbf{x}_j \mid \boldsymbol{\mu}_i, \Sigma_i) = \frac{1}{(2\pi)^{d/2}\, |\Sigma_i|^{1/2}} \exp\left\{ -\frac{(\mathbf{x}_j - \boldsymbol{\mu}_i)^T\, \Sigma_i^{-1}\, (\mathbf{x}_j - \boldsymbol{\mu}_i)}{2} \right\}$$

<!-- BELİRSİZ: Çok boyutlu Gauss formülünün slayttaki hâlinin karesi yok; formül sözlü anlatıma ve standart biçime göre yazıldı. -->

Hoca, tek boyutlu hâl anlaşılırsa bunun $d$ boyuta genişletilebileceğini söyledi; kaynakta sayısal örnek olmadığını, ama teorik anlatımın satır satır okunmaya değer olduğunu belirtti. Matematik dilini, yani notasyonu okuyabilmek bu konularda çok önemlidir.

## 10. Soru-Cevaplar: Atama, Bağımsızlık, Aykırı Değerler

**Soru:** K-means'te bir nokta en yakın merkezin kümesine atanıyordu. EM'de ise Gauss dağılımında merkeze daha çok yaklaşanı mı kümeye alıyoruz? **Cevap:** Hayır. Bir nokta (hoca bunu çizimde yeşil bir noktayla gösterdi) her iki küme merkezine olan uzaklığına göre her iki dağılımın içinde belli bir olasılıkla bulunur. Bir nokta yalnız bir kümenin elemanı sayılmaz; her nokta bütün kümelere belli bir olasılıkla aittir. Örneğin bir kümeye 0.90, diğerine 0.10 olasılıkla aitse, birinci kümenin merkezini %90, ikincisini %10 oranında etkiler.

**Soru:** Peki %90 yeterince büyük diye "bu kümeye aittir" kararı veriyor muyuz? **Cevap:** Kesinlikle hayır. Yeni merkezler hesaplanırken bütün örnekler o kümeye ait olma ağırlıklarıyla katılır. Aynı örnek bir kümeyi %1, başka bir kümeyi %88, bir diğerini %5 oranında etkileyebilir.

**Soru:** Değişkenlerin bağımsız ya da bağımlı olması bu yöntemi etkiler mi? **Cevap:** Hayır. Burada olasılık bir örnek için hesaplanır ve örnek bütün öz nitelikleriyle bir bütün olarak alınır. Naive Bayes'te ise olasılık her öz nitelik için ayrı hesaplanıyordu; Naive Bayes'teki öz niteliklerin bağımsızlığı varsayımına burada gerek yoktur.

**Soru:** Veride aykırı değer (outlier) varsa EM mi daha iyi sonuç verir, merkez tabanlı K-means mi? **Cevap:** Hocanın yorumuna göre aykırı değer, Gauss dağılımlarının çok dışında kalan bir noktadır. Her dağılıma uzaklığı çok büyük olduğu için kümelere ait olma koşullu olasılığı çok küçük çıkar; etkisi vardır ama çok azdır. Bu yüzden K-means'e göre EM'in aykırı değerlere karşı daha dayanıklı olduğu söylenebilir.

**Soru:** Bu düşük olasılık, bir noktanın aykırı değer olduğunu söylemek için de kullanılabilir mi? **Cevap:** Evet. Aykırı değer analizinde kümelemeden yararlanılır. K-means ile küme merkezleri bulunduktan sonra her örneğin merkezlere uzaklığına bakılarak merkezlerin çok dışında kalan örnekler aykırı değer olarak işaretlenebilir. Bunun için EM de K-means de kullanılabilir.

**Soru:** Gauss karışım modeli ile EM arasında fark var mı? **Cevap:** Fark değil, benzerlik var. EM yöntemi burada birden fazla Gauss dağılımının karışım modelidir: veri, kaç kümeye ayrıldıysa o kadar Gauss dağılımıyla temsil edilir. Bütün Gauss modelleri doğrudan toplanarak tek bir model kurulmaz, ama veri birden fazla Gauss dağılımıyla modellenir. Bu "her kümeye belli olasılıkla ait olma" fikri fuzzy c-means'te de görülür; orada bir üyelik derecesi (membership) hesaplanır, ama bu olabilirlik olasılığı biçiminde hesaplanmaz.

> **Ek bilgi (derste anlatılmadı):** Fuzzy c-means'te üyelik dereceleri büyük olasılıkla örneğin merkezlere olan göreli uzaklıklarından ve bir bulanıklık üssünden hesaplanır; bir örneğin bütün kümelere üyelik dereceleri toplamı 1'dir.

## 11. Uygulama Alanları

### 11.1 Renk kümeleme

Hoca kümeleme yöntemlerinin görüntü işlemedeki bir uygulamasını anlattı. RGB renk uzayında her biri 8 bit olan 3 kanallı, toplam 24 bitlik bir görüntüde yaklaşık 16 milyon renk vardır. Görüntüde kullanılan renkler kümelenerek daha az sayıda renkle, örneğin 256, 128 ya da 16 renkle ifade edilebilir. Görüntü düzenleme programları bunu genelleştirilmiş çözümlerle yapar; kümeleme ile ise verilen görüntüye özgü bir dönüşüm yapılabilir ve renk sayısını azaltmanın ne kadar hataya yol açtığı ölçülebilir.

Bu uygulamada K-means, fuzzy c-means ve yapay sinir ağlarındaki Self-Organizing Feature Map yöntemleri kullanılabilir; EM de renk uzayındaki renkleri kümelemek için bir alternatiftir. Çalışma uzayı RGB olduğundan üç boyutludur ve kümeler bu üç boyutlu uzayda kurulur. Hoca, algoritmaları hazır araç kullanmadan kendiniz yazdığınızda her yöntemin nasıl çalıştığını çok daha iyi anladığınızı da vurguladı.

### 11.2 Diğer uygulamalar

- Müşteri segmentasyonu da kümelemeyle yapılır.
- $K$ sayısının nasıl seçileceği üzerine ayrıca çalışmalar yapılabilir.

### 11.3 Kodlayarak öğrenmenin önemi

Hoca, EM modelini Python'da kolayca kodlayabileceğinizi; özellikle tek boyutlu hâlini yazarsanız yöntemi baştan sona anlayacağınızı söyledi. Hazır kütüphaneleri kullanmak kişiyi yalnız kullanıcı yapar; yöntemleri geliştiren kişi olmak isteyen, yapıları önce çok iyi anlamalıdır. Bu, yüksek lisans ve doktora çalışmalarının da amacıdır.

Hesaplamalarda kendi küçük fonksiyonlarınızı (standart sapma, mesafe, entropi gibi) kullanmanız da önerildi. Bu bir hesap makinesi kullanmaktan farklı değildir. Hoca standart sapmanın $n-1$'e bölünerek hesaplanmasını istedi; bazı hazır fonksiyonlar varsayılan olarak $n$'e böler (bir öğrencinin belirttiği gibi bu bir parametreyle değiştirilebilir).

## Örnek Sorular

**Soru 1** (ekrandan, 01:00:00 ve 00:55:00): Yedi örnek iki değişkenle veriliyor: 1 (1.0, 1.0), 2 (1.5, 2.0), 3 (3.0, 4.0), 4 (5.0, 7.0), 5 (3.5, 5.0), 6 (4.5, 5.0), 7 (3.5, 4.5). $K = 2$, başlangıç merkezleri $m_1 = (1.0, 1.0)$ ve $m_2 = (5.0, 7.0)$ alınarak K-means uygulayın.

> **Çözüm (derste verildi, son iterasyon değerleri python ile tamamlandı):** İlk atamada uzaklıklar Bölüm 6.2'deki tablodadır; kümeler {1, 2, 3} ve {4, 5, 6, 7} olur (3. örnek iki merkeze de 3.61 uzaklıkta, ilk karşılaştırmaya göre 1. kümeye yazılır). Yeni merkezler $m_1 = (1.83, 2.33)$, $m_2 = (4.12, 5.38)$. İkinci atamada 3. örnek 2. kümeye geçer (uzaklıklar 2.03 ve 1.78). Merkezler $(1.25, 1.5)$ ve $(3.9, 5.1)$ olur; sonraki iterasyonda atama değişmez. Son kümeler {1, 2} ve {3, 4, 5, 6, 7}.

**Soru 2** (derste sözlü, 00:50:50): K-means'te $K$ değeri nasıl belirlenebilir?

> **Cevap (derste verildi):** Farklı $K$ değerleri için $J$ (küme içi uzaklık kareleri toplamı) hesaplanıp $K$'ya karşı grafiği çizilir; grafikteki dirsek (elbow) noktası uygun $K$ olarak seçilir.

**Soru 3** (derste sözlü, 01:39:59): EM'de bir örnek, Gauss dağılımında merkeze en yakın olduğu kümeye mi atanır?

> **Cevap (derste verildi):** Hayır. EM yumuşak atama yapar; her örnek her kümeye bir olasılıkla aittir ve bütün kümelerin yeni merkezlerini bu olasılık (ağırlık) oranında etkiler. Yüksek olasılık olsa bile tek bir kümeye karar verilmez.

**Soru 4** (derste sözlü, 01:42:17): EM kümelemede öz niteliklerin bağımsız olması gerekir mi?

> **Cevap (derste verildi):** Hayır. Örnek bütün öz nitelikleriyle bir bütün olarak alınır; Naive Bayes'teki bağımsızlık varsayımına gerek yoktur.

**Soru 5** (derste sözlü, 01:43:55): Aykırı değer varsa EM mi K-means mi daha dayanıklıdır?

> **Cevap (derste verildi):** Aykırı değerin kümelere ait olma olasılığı çok küçük çıktığı için merkezlere etkisi çok azdır; hocanın yorumuna göre EM, K-means'e göre aykırı değerlere daha dayanıklıdır. Kümeleme aykırı değer tespiti için de kullanılabilir.

**Soru 6** (derste sözlü, 01:59:00): Gauss karışım modeli ile EM arasında bir fark var mı?

> **Cevap (derste verildi):** Fark değil benzerlik vardır: EM kümeleme, veriyi küme sayısı kadar Gauss dağılımının karışımıyla modeller.

**Soru 7** (derste sözlü, 00:30:23): Sürekli bir öz niteliğin (gelir aralığı) iki eşikle üç parçaya bölünmesi veriyi tek seviyede saf ayırıyorsa, karar ağacı için bu çözüm standart mıdır? <!-- BELİRSİZ: Sınav sorusunun tam metni ve veri tablosu kayıtta yok; yalnız tartışılan kısım alındı. -->

> **Cevap (derste verildi):** Hayır. Derste anlatılan standartta sürekli öz nitelik için tek bir bölme noktası kullanılır ve öz nitelik iki dala ayrılır; iki bölme noktası kullanmak çözümü farklılaştırır.

## Dersin Toparlaması

Bu derste eğiticisiz öğrenmeye, yani kümelemeye geçildi. Kümeleme yöntemleri hiyerarşik ve bölümlemeli olarak ikiye ayrıldı; örnekler arası benzerliği ölçmek için Öklid, Manhattan, maksimum normu, Mahalanobis, iç çarpım ve Hamming ölçüleri tanıtıldı. Bölümlemeli yöntemlerin temeli olan K-means; amaç fonksiyonu $J$, adımları, başlangıç merkezi seçimi, durma koşulları ve yedi örnekli bir örnekle adım adım işlendi. $K$'nın seçimi için dirsek yöntemi konuşuldu.

Ardından K-means'in olasılıksal genellemesi olan EM kümeleme anlatıldı: her kümenin Gauss dağılımı gösterdiği varsayılır; beklenti adımında Bayes teoremiyle her örneğin her kümeye ait olma olasılığı (ağırlık) hesaplanır; maksimizasyon adımında bu ağırlıklarla ağırlıklı ortalama, ağırlıklı varyans ve küme olasılıkları güncellenir. K-means'in EM'in 0/1 ağırlıklı özel durumu olduğu ve çok boyutta ortalama vektörü ile kovaryans matrisinin kullanıldığı gösterildi. Sonraki hafta hiyerarşik kümeleme yöntemlerine geçilecek; fuzzy c-means ve SOFM de bu haftaki mantığın üzerine kurulacak yöntemler olarak anıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
