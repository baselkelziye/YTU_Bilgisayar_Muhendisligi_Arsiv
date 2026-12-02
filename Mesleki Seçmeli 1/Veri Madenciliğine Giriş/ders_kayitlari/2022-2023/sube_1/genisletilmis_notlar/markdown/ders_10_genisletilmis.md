# Ders 10 Genişletilmiş Notu: Kümeleme Analizi: K-Means, Hiyerarşik Kümeleme ve DBSCAN

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders büyük ölçüde İngilizce anlatıldı ve altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor; bu boşluklar slayt ve tahta karelerinden tamamlandı.

## İçindekiler

- 1. Sınıflandırmadan Kümelemeye
- 2. Küme Nedir?
- 3. Kümeleme Türleri
- 4. K-Means Algoritması
- 5. Tek Boyutlu K-Means Örneği
- 6. Çok Boyutlu Veride Uzaklık ve Normalizasyon
- 7. Başlangıç Merkezlerinin Seçimi
- 8. Hiyerarşik Kümeleme
- 9. Kümeler Arası Benzerlik ve Ward Yöntemi
- 10. K-Means ve Hiyerarşik Kümelemenin Şekil Sorunu
- 11. Dirsek Yöntemiyle K Seçimi
- 12. DBSCAN: Yoğunluğa Dayalı Kümeleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Sınıflandırmadan Kümelemeye

Önceki haftalarda farklı sınıflandırma algoritmaları görülmüştü. Hoca, bu yöntemlerin hepsinin benzer bir ön işleme ve çalışma düzeni olduğunu hatırlattı: tahmin yapabilmek için veri eğitim ve test kümelerine ayrılır. Eğitimde modele etiketler gösterilir ve model veriden ve etiketlerden öğrenir; ardından test verisi için tahmin üretilir. Bu iki aşamalı, denetimli bir süreçtir.

Kümeleme analizinde ise veri etiketlemesi gerekmez. Hocanın deyişiyle süreç yalnız tanımlayıcıdır (descriptive): kümeleme analizinde tahmin yoktur. Kümeleme, verinin içindeki örüntüleri betimlemek için kullanılır. Dersin konusu bu yüzden "Cluster Analysis" başlığıyla açıldı (ekrandan, 00:05:00).

> **Ek bilgi (derste anlatılmadı):** Etiket kullanmadan veriden yapı çıkaran yöntemler denetimsiz öğrenme (unsupervised learning) olarak adlandırılır. Kümeleme bu ailenin en bilinen örneğidir.

## 2. Küme Nedir?

Bir veri kümesinde bazı gözlemler birbirine yakın gruplar oluşturabilir. Ekranda üç ayrı yerde toplanmış noktalar gösterildi; herkesin aynı cevabı vereceği açıktır: üç grup vardır. Bu grupları farklı renk ya da şekillerle gösterebiliriz. Asıl amaç, hangi nesnelerin birbirine benzer olduğunu ve diğerlerinden ayrıldığını bulmaktır.

Kümelemedeki hedef iki yönlüdür:

- Küme içi uzaklıklar (intra-cluster distances) en aza indirilmelidir; aynı kümedeki nesneler birbirine yakın olmalıdır.
- Kümeler arası uzaklıklar (inter-cluster distances) en çoğa çıkarılmalıdır; farklı kümeler birbirinden belirgin biçimde ayrılmalıdır.

### 2.1 Küme sayısının belirsizliği

Hoca daha sonra yaklaşık 20 nesneden oluşan bir nokta kümesi gösterip kaç küme gördüğümüzü sordu. Bir öğrenci altı küme dedi; başka cevaplar da geldi. Hocaya göre hepsi doğrudur: aynı veri için farklı kümeleme gösterimleri vardır. İki küme denirse bir grup bir tarafta, diğeri öbür tarafta görülür; altı küme denirse daha küçük gruplar görülür ve bu da geçerlidir. Hangisinin seçileceğine karar vermek kümelemenin en zor kısmı olabilir.

<!-- BELİRSİZ: Bu bölümdeki slayt karesi yok; altyazıda iki ve altı küme seçenekleri geçiyor, üçüncü bir seçenek (büyük olasılıkla dört küme) okunmuyor. -->

## 3. Kümeleme Türleri

Slaytta kümeleme türleri şöyle verildi (ekrandan, 00:10:00):

- Bir kümeleme (clustering), kümelerin bir kümesidir.
- Hiyerarşik ve bölümlemeli küme kümeleri arasında önemli bir ayrım vardır.
- Bölümlemeli kümeleme (partitional clustering): veri nesnelerinin örtüşmeyen alt kümelere (kümelere) bölünmesidir; her veri nesnesi tam olarak bir alt kümededir.
- Hiyerarşik kümeleme (hierarchical clustering): hiyerarşik bir ağaç olarak düzenlenmiş iç içe kümelerdir.

Hoca bölümlemeli kümelemede her nesnenin yalnız ve yalnız bir kümeye ait olabileceğini, birden fazla kümeye örtüşerek girmenin mümkün olmadığını vurguladı. Aynı veri kümesi farklı biçimlerde bölünebilir, ama her bölmede bir nesne tek kümededir.

Hiyerarşik kümelemede ise bir nesne farklı hiyerarşi seviyelerinde birden fazla kümeye ait olabilir. Örneğin $P_1$ yalnız en içteki birinci kümeye aittir, ama bu küme onu kapsayan dış kümenin parçasıdır. Bu yapı dendrogram olarak çizilebilir: dış bir küme, onun içinde iki öğeden oluşan iç kümeler ve iç kümenin dışında kalan öğeler farklı seviyelerde gösterilir.

## 4. K-Means Algoritması

Slayttaki tanım (ekrandan, 00:15:00):

- Bölümlemeli bir kümeleme yaklaşımıdır.
  - Her küme bir merkezle (centroid, merkez nokta) ilişkilidir.
  - Her nokta, merkezi kendisine en yakın olan kümeye atanır.
- Küme sayısı $K$ belirtilmelidir.
- Temel algoritma çok basittir:

```text
1: Select K points as the initial centroids.
2: repeat
3:    Form K clusters by assigning all points to the closest centroid.
4:    Recompute the centroid of each cluster.
5: until The centroids don't change
```

Türkçesiyle: başlangıç merkezleri olarak $K$ nokta seçilir; bütün noktalar en yakın merkeze atanarak $K$ küme oluşturulur; her kümenin merkezi yeniden hesaplanır; merkezler artık değişmeyene kadar bu tekrarlanır. Merkezler hareket etmediğinde kümeleme yakınsamış (converged) olur, algoritma durur ve son atama bizim kümelerimizdir.

> **Hocanın vurgusu:** Bu süreçte bir uyarı vardır: küme sayısını, yani $K$'yı önceden bilmemiz gerekir. $K$'yı önceden belirlemek her zaman kolay değildir.

## 5. Tek Boyutlu K-Means Örneği

Hoca algoritmayı tek boyutlu bir veriyle adım adım gösterdi (ekrandan, 00:20:00). Tahtaya $K=2$, $c_1 = 2$, $c_2 = 4$ yazdı.

**Verilen:** $x_1$ değerleri 2, 3, 4, 10, 11, 12, 20, 25, 30. $K = 2$. Başlangıç merkezleri rastgele seçilmiş: $\mu_1 = 2$, $\mu_2 = 4$.

**1. iterasyon ($t=1$):** Her nokta en yakın merkeze atanır. 2 ve 3 birinci merkeze yakındır. Hoca 10 için uzaklıkları gösterdi: ikinci merkeze uzaklık $10-4=6$, birinci merkeze $10-2=8$; bu yüzden 10 ikinci merkeze gider. Aynı şey 11, 12, 20, 25 ve 30 için de geçerlidir.

- Küme 1: {2, 3}
- Küme 2: {4, 10, 11, 12, 20, 25, 30}

Yeni merkezler:

$$\mu_1 = \frac{2+3}{2} = 2.5, \qquad \mu_2 = \frac{4+10+11+12+20+25+30}{7} = \frac{112}{7} = 16$$

**2. iterasyon ($t=2$):** 4'ün $\mu_1=2.5$'e uzaklığı 1.5, $\mu_2=16$'ya uzaklığı 12'dir; 4 birinci kümeye geçer. 10'un uzaklıkları 7.5 ve 6'dır; ikinci kümede kalır (ara adım eklendi).

- Küme 1: {2, 3, 4}
- Küme 2: {10, 11, 12, 20, 25, 30}

$$\mu_1 = \frac{2+3+4}{3} = 3, \qquad \mu_2 = \frac{10+11+12+20+25+30}{6} = \frac{108}{6} = 18$$

**3. iterasyon ($t=3$):** Slayttaki çizimde 10 artık birinci kümenin işaretiyle gösterilir: $|10-3| = 7 < |10-18| = 8$ (ara adım eklendi).

- Küme 1: {2, 3, 4, 10}, $\mu_1 = 19/4 = 4.75$
- Küme 2: {11, 12, 20, 25, 30}, $\mu_2 = 98/5 = 19.6$

**Sonraki iterasyonlar (ara adım eklendi):** 11 için $|11-4.75| = 6.25 < 8.6$, 12 için $7.25 < 7.6$; ikisi de birinci kümeye geçer. Merkezler $\mu_1 = 42/6 = 7$, $\mu_2 = 75/3 = 25$ olur ve bundan sonra atamalar değişmez.

**Sonuç:** Hocanın söylediği gibi 20, 25 ve 30 bir kümeye, 2, 3, 4, 10, 11 ve 12 diğer kümeye aittir.

> **Ders sonrası not:** Derste 3. iterasyondan sonraki adımlar sözlü olarak "birkaç iterasyon sonra" diye geçildi. Yukarıdaki ara adımlar python ile kontrol edildi; yakınsama 5. iterasyonda gerçekleşir.

Hoca örneğin yalnız basit bir gösterim olduğunu, k-means'in tek boyutla sınırlı olmadığını söyledi: öznitelik kümesi iki, dört ya da $n$ boyutlu olabilir.

## 6. Çok Boyutlu Veride Uzaklık ve Normalizasyon

### 6.1 Uzaklık ölçüsü

Birden fazla boyutlu veride bir uzaklık ölçüsü belirlemek gerekir. Hoca tahtaya $x_1, x_2, \dots, x_n$ sütunları ve $P_1, P_2, \dots, P_n$ satırlarından oluşan bir tablo çizdi (ekrandan, 00:25:00) ve $P_1$ ile $P_n$ ya da $P_2$ ile $P_3$ arasındaki uzaklığı nasıl hesaplayacağımızı sordu. Bunlar $n$ boyutlu vektörlerdir.

**Soru:** Çok boyutlu veride hangi ölçüyü kullanmalıyız? **Cevap:** Öğrencilerden Öklid ve kosinüs önerileri geldi. Hoca en basitinin Öklid uzaklığı olduğunu, kosinüs ya da başka benzerlik ölçülerinin de kullanılabileceğini söyledi; ikisi de kabul edilebilir, ama genelde Öklid kullanılır.

Tahtadaki formül (ekrandan, 00:25:00):

$$dist(P_1, P_n) = \sqrt{(x_{11} - x_{n1})^2 + (x_{12} - x_{n2})^2 + \dots}$$

Her boyut için fark alınıp karesi eklenir ve $n$ boyuta kadar devam edilir.

### 6.2 Öklid uzaklığında dikkat edilecek nokta

**Soru:** Öklid uzaklığını kullanırken neden dikkatli olmalıyız, ne ters gidebilir? Hoca bunu tahtadaki değerlerle somutlaştırdı (ekrandan, 00:25:00):

| Nokta | $x_1$ | $x_2$ | $x_3$ | $x_4$ | $x_5$ |
|---|---|---|---|---|---|
| $P_1$ | 1 | 10 | 100 | 4 | 5000 |
| $P_2$ | 3 | 19 | 300 | -5 | 10000 |

**Cevap:** Bir öğrencinin cevabıyla: normalizasyon. Öznitelikler aynı ölçekte değilse tek bir öznitelik diğerlerine hâkim olur ve sonucu bozar. Uzaklık mutlak bir ölçüdür; biz özniteliklerin aynı ölçekte olmasını isteriz. Hoca bunun k-en yakın komşu algoritmasında görülen fikrin aynısı olduğunu hatırlattı. Bu yüzden k-means'te önce veri normalize edilir, bütün özniteliklerin aynı ölçekte olduğundan emin olunur, sonra algoritma uygulanır.

> **Ders sonrası not:** Tablodaki değerlerle (derste hesaplanmadı) farkların kareleri 4, 81, 40000, 81 ve 25000000'dur; Öklid uzaklığı yaklaşık 5004.01 çıkar. Uzaklığın neredeyse tamamı son öznitelikten gelir. Değer python ile hesaplandı.

## 7. Başlangıç Merkezlerinin Seçimi

Hoca k-means'te bazı olası sorunlar olduğunu söyledi. Bunlardan biri başlangıç merkezlerinin nasıl seçileceğidir: merkezler rastgele seçilir, ama bu rastgele seçim en iyi seçim olmayabilir.

Slayttaki "Importance of Choosing Initial Centroids" örneğinde iki boyutlu, üç doğal grubu olan bir veri gösterildi (ekrandan, 00:30:00). İlk iterasyonda merkezlerden biri üstte, biri ortada, biri aşağıda yer alır. Hoca iterasyonlar boyunca merkezlerin nasıl hareket ettiğini çizdi: yeşil grup yukarıda toplanır, mavi merkez daha aşağı, kahverengi merkez başka bir yere kayar; iterasyon 3, 4, 5 ve 6'dan sonra kümeler artık değişmez. Karede alttaki iki ayrı nokta grubunun (solda daireler, sağda kareler) tek bir kahverengi kümede toplandığı görülür; yani kötü başlangıç, doğal grupları birleştiren bir sonuca yakınsamaya yol açabilir.

<!-- BELİRSİZ: 00:29:08-00:31:30 arasındaki anlatım (en iyi ve kötü başlangıç karşılaştırması) altyazıda okunmuyor. -->

Hoca çözüm yollarını şöyle sıraladı:

- Algoritmayı defalarca çalıştırmak. Ancak bunu kaba kuvvetle sürdüremeyiz; rastgele yanlış konumlara düşmek daha olasıdır, bu yüzden tek başına sorunu çözmez.
- Örnek (sample) alıp bu örnek üzerinde hiyerarşik kümeleme yapmak ve başlangıç merkezlerini oradan belirlemek.
- Son çözüm olarak ikiye bölen k-means (bisecting k-means).

### 7.1 Bisecting k-means

Hoca bisecting k-means'i k-means'in ilginç bir türevi olarak tanıttı. Onun anlatımına göre bu yöntemde $K$ ayarlanmaz; bunun yerine kümelerin ne zaman bölüneceğini belirleyen bir ölçüye ihtiyaç vardır. Bu ölçü küme içi uzaklık (intra-cluster distance) cinsinden tanımlanabilir: küme içi uzaklık belirlenen bir değerden büyükse küme ikiye bölünür.

<!-- BELİRSİZ: Bisecting k-means'in tahtada çizilen ayrıntıları (00:34:25-00:38:30) altyazıda okunmuyor ve bu ana ait kare yok. -->

> **Ek bilgi (derste anlatılmadı):** Ders kitaplarındaki standart bisecting k-means'te bütün noktalar tek kümeyle başlar; her adımda bir küme (örneğin SSE'si en büyük olan) 2-means ile ikiye bölünür ve bu, istenen $K$ küme sayısına ulaşana kadar sürer. Yani durma koşulu büyük olasılıkla ya $K$ ya da bir hata eşiğidir.

Hoca bu bölümü, aynı veri kümesi için başlangıç ayarına, parametrelere ve $K$'ya göre farklı kümelemeler elde edilebileceğini ve bunun olağan olduğunu söyleyerek kapattı.

## 8. Hiyerarşik Kümeleme

### 8.1 Birleştirici ve bölücü yöntemler

Slayttaki tanım (ekrandan, 01:00:00):

- Birleştirici (agglomerative):
  - Noktalarla, her biri ayrı bir küme olacak şekilde başla.
  - Her adımda en yakın küme çiftini birleştir; tek küme (ya da $k$ küme) kalana kadar sürdür.
- Bölücü (divisive):
  - Her şeyi kapsayan tek bir kümeyle başla.
  - Her adımda bir kümeyi böl; her kümede tek nokta kalana (ya da $k$ küme olana) kadar sürdür.
- Geleneksel hiyerarşik algoritmalar bir benzerlik ya da uzaklık matrisi kullanır ve her seferinde bir kümeyi birleştirir ya da böler.

Hoca iki yöntemin aynı fikir olduğunu, yalnız yönlerinin farklı olduğunu söyledi; genelde birleştirici yöntem kullanılır.

### 8.2 Tahtadaki altı noktalı örnek

Hoca altı nokta aldı: $P_1, P_2, P_3, P_4, P_5, P_6$ (ekrandan, 01:05:00). Bu noktalar için bir yakınlık (proximity) matrisi, yani uzaklık matrisi çizdi. Satırlar ve sütunlar $P_1$-$P_6$'dır. Bir noktanın kendisine uzaklığı 0'dır; diğer hücreler iki nokta arasındaki uzaklıkları gösterir (hoca örnek olarak 0.2, 0.5, 3, 5, 4, 3.3 gibi değerler söyledi). Matrisin her hücresi bir noktanın diğer her noktaya uzaklığını gösterir.

<!-- BELİRSİZ: Tahtadaki yakınlık matrisinin hücre değerleri karede tam okunmuyor. -->

Adımlar şöyledir:

1. Başlangıçta altı küme vardır ($C_1, \dots, C_6$) ve yakınlık matrisi hesaplanır.
2. Matristeki en küçük uzaklık $P_3$ ile $P_4$ arasındadır; bunlar birleştirilerek $C_{3,4}$ kümesi oluşur. Geriye $C_1$, $C_2$, $C_{3,4}$, $C_5$, $C_6$ kalır.
3. Yeni kümenin diğer kümelere uzaklığı (ortalama ya da başka bir ölçüyle) hesaplanır; yakınlık matrisi artık beş boyutludur.
4. Sonraki adımda $P_5$ ile $P_6$ birleştirilir ve $C_{5,6}$ oluşur (karede $P_5$ ile $P_6$'nın tek kutu içine alındığı görülür).
5. Her iterasyonda yakınlık matrisi güncellenir ve süreç tek küme kalana kadar tekrarlanır.

Sonuç bir dendrogramla gösterilir: yapraklarda $P_3$-$P_4$, $P_2$, $P_5$-$P_6$ gibi noktalar ve bunların birleşme seviyeleri yer alır. Dendrogram belirli bir yükseklikten kesildiğinde o seviyedeki kümeler elde edilir; daha aşağıdan kesmek daha çok, daha yukarıdan kesmek daha az küme verir. Hoca bu anlatımı aşağıdan yukarıya (bottom-up) olarak özetledi: her nokta bir küme olarak başlar ve sonunda bütün kümeler tek kümede birleşir. Ters yönde gitmek de mümkündür; o da yukarıdan aşağıya (top-down) olur.

> **Ders sonrası not:** Hoca bir yerde birleştirici yöntemi "top to bottom" diye andı, hemen ardından "bottom up" dedi. Birleştirici yöntem aşağıdan yukarıya (bottom-up), bölücü yöntem yukarıdan aşağıyadır (top-down).

### 8.3 Şirket örneği

Slaytta beş şirket için bir uzaklık matrisi ve sonuçta elde edilen dendrogram verildi (ekrandan, 01:10:00):

| | Co#1 | Co#2 | Co#3 | Co#4 | Co#5 |
|---|---|---|---|---|---|
| Company #1 | 0.00 | | | | |
| Company #2 | 1.49 | 0.00 | | | |
| Company #3 | 3.42 | 2.29 | 0.00 | | |
| Company #4 | 1.81 | 1.99 | 1.48 | 0.00 | |
| Company #5 | 5.05 | 4.82 | 4.94 | 4.83 | 0.00 |

Dendrogramda şirketler dikey eksende (1-5), birleşme uzaklığı yatay eksendedir (1-5). Birleşme sırası:

1. En küçük uzaklık 1.48'dir: Company #3 ile #4 birleşir.
2. Sonra 1.49: Company #1 ile #2 birleşir.
3. Ardından {1, 2} ve {3, 4} kümeleri birleşir. Çizimde bu birleşme düz çizgiyle yaklaşık 2 uzaklıkta, kesikli çizgiyle yaklaşık 3.4 uzaklıkta gösterilmiştir.
4. En son Company #5 diğer dört şirketin kümesine yaklaşık 4.8 uzaklıkta katılır.

<!-- BELİRSİZ: Slaytta hangi kümeler arası uzaklık ölçüsünün kullanıldığı yazmıyor ve altyazıda bu kısmın anlatımı okunmuyor. -->

> **Ders sonrası not:** Python ile kontrol edildi (derste hesaplanmadı): birleşme sırası MIN, MAX ve grup ortalaması ölçülerinin üçünde de aynıdır. {1, 2} ile {3, 4} kümelerinin uzaklığı MIN ile 1.81, MAX ile 3.42, grup ortalamasıyla 2.38'dir; Company #5'in katılma uzaklığı MIN ile 4.82, MAX ile 5.05, grup ortalamasıyla 4.91'dir. Dendrogramdaki kesikli çizgi (yaklaşık 3.4) büyük olasılıkla MAX ölçüsüne karşılık gelir.

## 9. Kümeler Arası Benzerlik ve Ward Yöntemi

### 9.1 İki küme arasındaki uzaklık nasıl tanımlanır?

Hoca, birden fazla küme olduğunda iki küme arasındaki benzerliğin ya da uzaklığın nasıl tanımlanacağını sordu. Tahtada iki küme ve aralarındaki uzaklıkları çizdi ($d_1$, $d_2$). Farklı ölçüler kullanılabilir:

- En küçük uzaklık (MIN): iki kümenin birbirine en yakın iki noktası arasındaki uzaklık. Hoca örneğinde $d_1 > d_2$ ise $C_2$ ile $C_3$'ün en yakın kümeler olduğunu söyledi.
- En büyük uzaklık (MAX): iki kümenin herhangi iki noktası arasındaki en büyük uzaklık.
- Grup ortalaması (group average): iki kümedeki bütün nokta çiftleri arasındaki uzaklıkların ortalaması.
- Ward yöntemi.

<!-- BELİRSİZ: 01:12:40-01:14:40 arasında anlatılan ölçüler ve tahtadaki çizim altyazıda okunmuyor; merkezler arası uzaklığın da anlatılıp anlatılmadığı belli değil. -->

### 9.2 Ward yöntemi

Hoca Ward yöntemini en sık kullanılan ölçülerden biri olarak tanıttı. Ward yöntemi grup ortalaması, en küçük ya da en büyük uzaklığı hesaplamak yerine iki kümeyi birleştirir ve birleşmenin karesel hata toplamında ne kadar artışa yol açtığına bakar. Örneğin $C_2$ ile $C_3$ birleştirildiğinde ortaya çıkan karesel hata toplamı hesaplanır; artışı en az olan çift birleştirilir.

Slayttaki özellikler (ekrandan, 01:20:00):

- İki kümenin benzerliği, iki küme birleştirildiğinde karesel hatadaki artışa dayanır.
  - Noktalar arası uzaklık olarak uzaklığın karesi kullanılırsa grup ortalamasına benzer.
- Gürültü ve aykırı değerlere daha az duyarlıdır.
- Küresel (globular) kümelere yatkındır.
- K-means'in hiyerarşik karşılığıdır.
  - K-means'i başlatmak için kullanılabilir.

> **Ek bilgi (derste anlatılmadı):** Ward yönteminin k-means'i başlatmak için kullanılabilmesi, 7. bölümdeki "örnek üzerinde hiyerarşik kümeleme yapıp başlangıç merkezlerini oradan almak" çözümüyle bağlantılıdır: hiyerarşik kümelemenin $K$ kümeye kesildiği seviyedeki küme merkezleri k-means'e başlangıç merkezi olarak verilir.

<!-- BELİRSİZ: 01:20:30-01:22:20 arasında hiyerarşik kümelemenin sorunları anlatılıyor, ancak altyazı okunmuyor ve bu ana ait slayt karesi yok. -->

## 10. K-Means ve Hiyerarşik Kümelemenin Şekil Sorunu

Hoca şimdiye kadar görülen hiyerarşik kümelemenin de k-means'in de genel (global) şekle odaklandığını belirtti. Tahtada iki çizim yaptı (ekrandan, 01:25:00):

- Sağdaki çizimde birbirinden ayrık, yuvarlak kümeler vardır; k-means bu tür kümeleri merkezlerine olan uzaklıklarla iyi bulur.
- Soldaki çizimde ise uzun, kıvrımlı ve iç içe geçmiş şekiller vardır. K-means merkezlere uzaklıkla çalıştığı için bu tür şekillerde iyi değildir: merkezler yanlış yerlere düşerse kıvrımlı bir şeklin parçalarını farklı kümelere, farklı şekillerin parçalarını aynı kümeye koyabilir.

Bu sorun DBSCAN'e geçişin gerekçesidir (bkz. 12. bölüm).

## 11. Dirsek Yöntemiyle K Seçimi

DBSCAN'e geçmeden önce hoca k-means'in bir özelliğine döndü: $K$ nasıl seçilir?

Tahtada üç grup halinde dağılmış noktalar çizdi (ekrandan, 01:30:00). Önce $K=1$ alındığını ve tek merkezin ortada bir yerde olduğunu varsaydı. Hata ölçüsü olarak küme içi karesel hata toplamını kullandı:

$$WSSE = \sum_{j=1}^{k} \sum_{i=1}^{n} (c_j - x_i)^2$$

Burada $c_j$ $j$. kümenin merkezi, $x_i$ o kümedeki noktalardır.

- $K=1$ iken bütün noktaların tek merkeze uzaklıkları toplanır. Gruplar arasında büyük boşluklar olduğu için bu çok büyük bir sayıdır (hoca örnek olarak 10000 ya da 1000 dedi; tahtadaki grafikte en üst değer 1000 civarındadır).
- $K=2$ iken iki merkez vardır ve hata belirgin biçimde düşer.
- $K=3$, $K=4$ ve sonrası için süreç tekrarlanır.

Hata $K$'ya göre çizildiğinde eğri önce keskin biçimde düşer, sonra bir kırılma noktasında düşüş hızı küçülür ve artık sert düşüş görülmez. Şekil bir dirseğe benzer; bu dirsek noktası $K$ için iyi bir adaydır. Bu yönteme dirsek yöntemi (elbow method) denir.

Her nokta kendi kümesi olursa her noktanın merkezi kendisi olacağından hata sıfıra iner; bu yüzden en küçük hatayı değil, dirseği aramak gerekir (ara adım eklendi; hoca bunu $K$'nın çok büyük değerlerinde hatanın sıfıra yaklaştığını söyleyerek belirtti).

Hoca dirseğin her zaman bu kadar net olmayabileceğini de ekledi: bazen iki kırılma noktası çıkabilir. Bu durumda iki aday $K$ değeri olur ve veriye göre hangisi daha iyi sonuç veriyorsa o seçilir.

> **Hocanın vurgusu:** $K$ sayısı veriye bağlıdır; sizin için en iyi $K$'nın ne olduğunu değerlendirmeniz gerekir.

## 12. DBSCAN: Yoğunluğa Dayalı Kümeleme

### 12.1 Temel kavramlar

Slayttaki tanım (ekrandan, 01:35:00):

- DBSCAN, yoğunluğa dayalı bir kümeleme (density-based clustering) algoritmasıdır.
- Hatırlatma: yoğunluğa dayalı kümelemede noktalar, çok yoğun olmayan bölgelerle ayrılmış yoğun bölgelere bölünür.
- Önemli sorular: Yoğunluğu nasıl ölçeriz? Yoğun bölge nedir?
- DBSCAN'de:
  - Bir $p$ noktasındaki yoğunluk: yarıçapı Eps olan bir çember içindeki nokta sayısı.
  - Yoğun bölge: en az MinPts nokta içeren, yarıçapı Eps olan bir çember.

Hoca slaytın yanına bir nokta etrafında Eps yarıçaplı bir çember çizdi ve Eps'in bir noktanın yoğunluğuna karar vermek için kullanılan parametre olduğunu söyledi.

### 12.2 Çekirdek, sınır ve gürültü noktaları

Noktalar üç türe ayrılır:

- Çekirdek nokta (core point): Eps komşuluğunda en az MinPts nokta bulunan nokta.
- Sınır nokta (border point): kendisi çekirdek nokta olmayan, ama bir çekirdek noktanın Eps komşuluğunda kalan nokta.
- Gürültü noktası (noise point): çekirdek ya da sınır noktası olmayan her nokta. Genelde kümelemenin dışında, seyrek bölgelerde yer alır; aykırı değer ya da gürültü olabilir.

Gürültü noktaları kümelemeden çıkarılır; sınır noktaları ve çekirdek noktaları kümeleri tanımlar.

Hoca sözlü örnekte en az nokta eşiğini (MinPts) 4, Eps'i de (uzaklığın birimi ne olursa olsun) 1 birim aldı ve tahtadaki noktaları tek tek çekirdek, sınır ya da gürültü olarak işaretledi.

<!-- BELİRSİZ: Tahtadaki MinPts = 4, Eps = 1 örneğinin noktaları ve hangi noktanın neden çekirdek ya da sınır olduğu (01:37:13-01:39:10) altyazıda okunmuyor ve bu ana ait kare yok. -->

Slayttaki örnekte (ekrandan, 01:40:00) solda özgün noktalar, sağda Eps = 10 ve MinPts = 4 ile elde edilen nokta türleri gösterilir: yeşil noktalar çekirdek, mavi noktalar sınır, kırmızı noktalar gürültüdür. Kırmızı noktalar şekillerin dışında, seyrek bölgelerde dağılmıştır.

### 12.3 DBSCAN algoritması

Hocanın anlatımına göre çekirdek ve sınır noktaları belirlendikten sonra:

1. Gürültü noktaları elenir.
2. Birbirinin Eps uzaklığı içinde olan iki çekirdek nokta ($p$ ve $q$) arasına bir kenar konur; böylece birbirine bağlı çekirdek noktalar belirlenir.
3. Birbirine bağlı her çekirdek nokta grubu ayrı bir küme oluşturur.
4. Her sınır nokta, ilişkili olduğu çekirdek noktanın kümesine atanır.

<!-- BELİRSİZ: 3. ve 4. adımların anlatımı (01:40:40-01:42:10) altyazıda kısmen okunuyor; adımlar hocanın "her çekirdek nokta bir küme başlatır" ifadesinden ve bağlamdan kuruldu. -->

### 12.4 Eps ve MinPts'in belirlenmesi

Hoca Eps ve en az nokta eşiğinin de bir şekilde belirlenmesi gerektiğini söyledi. Fikir şudur: bütün noktalar için $k$. en yakın komşuya (örnekte 4. en yakın komşuya) olan uzaklık hesaplanır ve bu uzaklıklar sıralanıp çizilir. Bazı noktalarda grafik keskin biçimde kırılır ve uzaklık hızla yükselir. Bu ani kırılma (diz) noktası, uzaklık eşiğini tanımlamak için iyi bir yerdir. Hocanın örneğinde 4 en yakın komşu kullanıldığında Eps için yaklaşık 10 iyi bir değerdir.

> **Ek bilgi (derste anlatılmadı):** Bu grafik genelde k-uzaklık (k-distance) grafiği olarak anılır ve $k$ değeri MinPts ile aynı alınır. Kümelerin içindeki noktaların $k$. komşusu yakındır; gürültü noktalarınınki ise uzaktır, kırılma bu geçişi gösterir.

### 12.5 DBSCAN ne zaman iyi çalışır, ne zaman zorlanır?

Slayttaki "When DBSCAN Works Well" örneğinde (ekrandan, 01:45:00) aynı özgün noktalar DBSCAN ile altı farklı renkli kümeye ayrılmıştır; kıvrımlı ve iç içe geçmiş şekiller doğru bulunur, dağınık noktalar gürültü olarak dışarıda kalır. Hoca aynı veriye k-means uygulansaydı merkezlerin bir bölgeyi bir küme, başka bir bölgeyi başka bir küme yapacağını, bunun da genel yapıya uymadığı için iyi şekiller vermeyeceğini söyledi.

DBSCAN'in zorlandığı durumlar:

- Kümelerin yoğunluğu farklı olduğunda: bir küme seyrek, başka bir küme yoğun olabilir; hatta tek bir şekil birden fazla yoğunluk içerebilir. Bu durumda kümeleri ayırt etmek zordur. Hoca çok yoğun, orta yoğun ve düşük yoğunluklu kümelerin bir arada olduğu durumda en iyi sonucun alınamayabileceğini söyledi.
- Parametrelere duyarlılık: farklı Eps seçimleri farklı küme şekilleri verir. Eps ve en az nokta eşiğinin sonuç üzerinde büyük etkisi vardır.

> **Hocanın vurgusu:** DBSCAN genellikle kümelerin yoğunluğu tekdüze olduğunda iyi çalışır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Tek boyutlu veri 2, 3, 4, 10, 11, 12, 20, 25, 30 olsun. $K=2$ ve başlangıç merkezleri $\mu_1 = 2$, $\mu_2 = 4$ ile k-means uygulayın. Her iterasyondaki kümeleri ve merkezleri bulun.

> **Çözüm:** $t=1$: {2, 3} ve {4, 10, 11, 12, 20, 25, 30}; $\mu_1 = 2.5$, $\mu_2 = 16$. $t=2$: {2, 3, 4} ve {10, 11, 12, 20, 25, 30}; $\mu_1 = 3$, $\mu_2 = 18$. $t=3$: {2, 3, 4, 10} ve {11, 12, 20, 25, 30}; $\mu_1 = 4.75$, $\mu_2 = 19.6$. $t=4$: {2, 3, 4, 10, 11, 12} ve {20, 25, 30}; $\mu_1 = 7$, $\mu_2 = 25$. $t=5$'te atamalar değişmez. Derste ilk iki iterasyon ve sonuç verildi; ara iterasyonlar python ile doğrulandı.

**Soru 2** (derste sözlü, 00:07:45): Ekrandaki nokta kümesinde kaç küme vardır?

> **Cevap (derste verilen):** Tek bir doğru cevap yoktur. İki küme de altı küme de geçerli gösterimlerdir; küme kavramı belirsizdir ve hangi gösterimin seçileceğine karar vermek kümelemenin en zor kısmı olabilir.

**Soru 3** (derste sözlü, 00:22:40): Çok boyutlu veride iki nokta arasındaki uzaklık için hangi ölçü kullanılabilir?

> **Cevap (derste verilen):** En basiti Öklid uzaklığıdır: $\sqrt{\sum_k (x_{1k} - x_{nk})^2}$. Kosinüs benzerliği gibi başka ölçüler de kullanılabilir.

**Soru 4** (ekrandan, 00:25:00): $P_1 = (1, 10, 100, 4, 5000)$ ve $P_2 = (3, 19, 300, -5, 10000)$ noktaları için Öklid uzaklığını kullanırken ne ters gidebilir?

> **Cevap (derste verilen):** Özniteliklerin ölçekleri farklıdır; büyük değerli öznitelik (son sütun) uzaklığa hâkim olur ve sonucu bozar. Önce normalizasyon yapılmalıdır.
>
> **Çözüm (derste verilmedi):** Farkların kareleri $4, 81, 40000, 81, 25000000$; toplam $25040166$; uzaklık $\approx 5004.01$. Uzaklığın yaklaşık tamamı son öznitelikten gelir (python ile hesaplandı).

**Soru 5** (ekrandan, 01:10:00): Beş şirketin uzaklık matrisi 8.3 bölümündeki tabloda verilmiştir. Birleştirici hiyerarşik kümelemede birleşme sırası nedir?

> **Cevap (slayttaki dendrogramdan):** Önce 3 ile 4 (1.48), sonra 1 ile 2 (1.49), sonra {1, 2} ile {3, 4}, en son 5.
>
> **Çözüm (derste verilmedi):** {1, 2} ile {3, 4} birleşme uzaklığı MIN ile 1.81, MAX ile 3.42, grup ortalamasıyla 2.38; 5'in katılma uzaklığı MIN ile 4.82, MAX ile 5.05, grup ortalamasıyla 4.91 (python ile hesaplandı).

**Soru 6** (derste sözlü, 01:25:07): K-means'te $K$ nasıl seçilir?

> **Cevap (derste verilen):** Her $K$ için $WSSE = \sum_{j=1}^{k}\sum_{i=1}^{n}(c_j - x_i)^2$ hesaplanıp $K$'ya göre çizilir. Hatanın keskin düşüşünün yavaşladığı dirsek noktası $K$ için iyi bir adaydır (dirsek yöntemi). İki aday çıkarsa veriye göre daha iyi sonuç veren seçilir.

## Dersin Toparlaması

Bu derste sınıflandırmadan farklı olarak etiket gerektirmeyen, tahmin yerine betimleme yapan kümeleme analizine geçildi. Kümelemenin amacı küme içi uzaklıkları en aza, kümeler arası uzaklıkları en çoğa indirmektir; ancak aynı veri için birden fazla geçerli kümeleme olabilir. Bölümlemeli kümelemenin temsilcisi olarak k-means ayrıntılı işlendi: algoritmanın adımları, tek boyutlu bir örnek, çok boyutlu veride Öklid uzaklığı ve normalizasyonun gerekliliği, başlangıç merkezlerinin önemi ve bu soruna karşı çözümler (çok kez çalıştırma, hiyerarşik kümelemeyle başlatma, bisecting k-means). $K$ seçimi için dirsek yöntemi gösterildi.

Ardından birleştirici ve bölücü hiyerarşik kümeleme, yakınlık matrisi ve dendrogram, kümeler arası uzaklık ölçüleri (MIN, MAX, grup ortalaması) ve Ward yöntemi anlatıldı. K-means ve hiyerarşik kümelemenin küresel şekillere yatkın olması, kıvrımlı ve iç içe şekilleri yakalayabilen yoğunluğa dayalı DBSCAN algoritmasına geçişin gerekçesi oldu. DBSCAN'de Eps ve MinPts parametreleri, çekirdek, sınır ve gürültü noktaları, algoritmanın adımları, k. en yakın komşu uzaklık grafiğiyle Eps seçimi ve yöntemin yoğunluğu farklı kümelerdeki zayıflığı ele alındı. Ders bu üç yaklaşımın (bölümlemeli, hiyerarşik ve yoğunluğa dayalı) avantaj ve dezavantajlarının karşılaştırılmasıyla kapandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
