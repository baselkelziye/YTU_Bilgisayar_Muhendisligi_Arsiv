# Ders 5 Genişletilmiş Notu: Kümeleme Analizi: K-Means, Hiyerarşik Kümeleme ve DBSCAN

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kümeleme Analizine Giriş
- 2. Kümeleme Yaklaşımları: Bölmeli ve Hiyerarşik
- 3. K-Means Algoritması
- 4. K-Means'in Sorunları ve Başlangıç Merkezi Seçimi
- 5. Hiyerarşik Kümeleme
- 6. Kümeler Arası Uzaklık Ölçütleri ve Ward Yöntemi
- 7. Hiyerarşik Kümelemenin Sorunları
- 8. DBSCAN: Yoğunluk Temelli Kümeleme
- 9. K-Means İçin Küme Sayısı Seçimi: Dirsek Yöntemi
- Örnek Sorular

## 1. Kümeleme Analizine Giriş

Önceki derslerde sınıflandırma algoritmaları büyük ölçüde tamamlandı. Bu derste veri madenciliğinin öne çıkan diğer bir alanı olan kümeleme (cluster) analizine geçildi.

### 1.1 Kümeleme gözetimsiz bir yöntemdir

Veri madenciliğinde gözetimli (supervised), gözetimsiz (unsupervised), yarı gözetimli (semi-supervised) ve pekiştirmeli (reinforcement) öğrenme yöntemleri vardır. Kümeleme, gözetimsiz öğrenmenin en önemli analiz türlerinden biridir. Gözetimsiz tarafta anomali tespiti (anomaly detection) ve özellik çıkarımı gibi yaklaşımlar da yer alır.

Slayttaki tanım şöyledir: bir gruptaki nesnelerin birbirine benzer (ya da ilişkili), diğer gruplardaki nesnelerden ise farklı (ya da ilişkisiz) olduğu nesne gruplarını bulmak (ekrandan, 00:15:00). Slaytta üç eksenli bir uzayda birbirinden belirgin biçimde ayrılmış üç nokta öbeği (kırmızı, kahverengi ve mavi) gösterilir. Bu örnekte küme tanımı kolaydır, ama bu her zaman mümkün olmaz.

### 1.2 Kullanım alanları

Hoca kümelemenin sayısız uygulaması olduğunu belirtip birkaç örnek verdi:

- Pazar (müşteri) segmentasyonu: farklı geçmişlerden gelen müşteriler benzerliklerine göre gruplara ayrılır ve her grubun talepleri incelenir.
- Reklam: hangi kitleye hangi reklamın hedefleneceği gruplara göre tasarlanır.
- Biyoloji: benzer nitelik taşıyan genler bulunur ya da proteinlerin benzerliğinden işlevleri hakkında fikir edinilir.
- Markalar ve sosyal medya analizi: birbirine benzeyen kişiler gruplanır.

### 1.3 Kümelemenin iki amaç fonksiyonu

Kümeleme iki şeyi birlikte optimize eder. Birincisi küme içi benzerliği artırmaktır: bir kümedeki noktaların birbirine uzaklığı küçük olmalıdır. Uzaklık ile benzerlik ters orantılıdır; uzaklık kısa ise benzerlik yüksektir.

> **Ders sonrası not:** Hoca bu noktada "küme içindeki benzerlikler minimum olmalı" dedi; kastedilen, küme içindeki uzaklıkların en küçük (benzerliğin en büyük) olmasıdır. Hoca hemen ardından bunu uzaklık üzerinden doğru biçimde açıkladı.

**Soru:** İkinci amaç fonksiyonu nedir? **Cevap (öğrenci):** Kümelerin birbirinden olabildiğince farklı olmasını sağlamak. Hoca bu cevabı onayladı: küme içindekiler birbirine benziyorsa, farklı kümelerdeki noktalar da birbirinden o kadar farklı olmalıdır ki kümelerin ayrı şeyler olduğu net biçimde ortaya konabilsin. Özetle küme içi uzaklıklar en aza indirilir, kümeler arası uzaklıklar en büyük yapılır; ayrıştırma bu durumda en başarılı olur.

### 1.4 Küme kavramı belirsiz olabilir

Slaytta "Notion of a Cluster can be Ambiguous" başlığı altında 20 nokta ve "How many clusters?" sorusu gösterildi (ekrandan, 00:20:00). Öğrencilerden biri 2 dedi, bir diğeri küme sayısı artırılırsa 6 da denebileceğini söyledi. Hoca 4 cevabını beklediğini, noktaları dört gruba da ayırmanın mümkün olduğunu gösterdi. Her nokta ayrı kabul edilirse 20 küme bile denebilir.

Bir öğrenci, hangi sayı söylenirse noktaların o sayıya uydurulabileceğini belirtti. Hoca bunu doğruladı: noktalar arasındaki benzerlik tespit edilebilir, ama bir grubun nerede bittiğini ve diğerinin nerede başladığını belirlemek zordur. Küme sayısı, neyi kümelemek istediğinize ve hangi ölçüde bir uzaklığı "aynı küme" saydığınıza göre değişir. Kümelemede kesinlik değil, gerçeğe belli bir derecede yaklaşım vardır.

## 2. Kümeleme Yaklaşımları: Bölmeli ve Hiyerarşik

Slayttaki sınıflandırma şöyledir (ekrandan, 00:25:00):

- Partitional Clustering: K-means and its variants
- Hierarchical clustering: Agglomerative (Bottom-up) clustering, Top-Down clustering

### 2.1 Bölmeli kümeleme (partitional clustering)

Bölmeli kümelemede her nokta (her vektör) yalnız bir kümeye aittir. Orijinal noktalar örneğin üç kümeye bölündüğünde her nokta bu üç kümeden yalnız birinde yer alır. Bölmeli kümeleme genellikle k-means ve türevleriyle yapılır.

Hoca türev olarak X-means ve bulanık (fuzzy) sürümleri saydı. DBSCAN da yoğunluk temelli olmakla birlikte bölmeli bir kümeleme yöntemi olarak anıldı.

<!-- BELİRSİZ: Altyazıda "x-means, fuzzy x-means, fuzzy k-means" geçiyor; ikinci adın "fuzzy c-means" olması büyük olasılıktır. -->

### 2.2 Hiyerarşik kümeleme

Hiyerarşik kümelemede kümeler iç içedir ve bir nokta, bakılan hiyerarşi düzeyine göre birden çok kümeye ait olabilir. Slaytta dendrograma benzeyen iç içe çemberler üzerinde $P_2$ noktasının hem en içteki, hem ortadaki, hem de en dıştaki kümeye ait olduğu, $P_1$'in ise yalnız en dıştaki kümeye ait olduğu gösterildi.

Hiyerarşik kümeleme iki yönde yapılabilir: aşağıdan yukarı (agglomerative, bottom-up) ya da yukarıdan aşağı (top-down, divisive). İkisi de aynı yapıyı bulur; fark nereden başlandığındadır.

## 3. K-Means Algoritması

K-means çok yaygın bilinen ve kullanılan, fikri basit bir algoritmadır.

### 3.1 Veri noktaları vektördür

Tahtada $X_1$, $X_2$, $X_3$ eksenli bir uzayda dağılmış noktalar çizildi (ekrandan, 00:30:00). Uzayın üç boyutlu olması gerekmez, çok sayıda boyut olabilir. Hoca sınıftaki öğrencilerin arkadaş gruplarını kümeleme örneğini verdi: her öğrenci yaş, boy, başarı düzeyi gibi değişkenlerden oluşan bir vektördür. Tahtada $P_1 = (19;\ 1{,}8;\ \ldots)$, $P_2 = (20;\ 1{,}75;\ \ldots)$ biçiminde $P_n$'e kadar noktalar yazıldı; sütun başlıkları yaş, boy gibi özniteliklerdir.

### 3.2 İki girdi: uzaklık ölçütü ve k

K-means için iki şey gerekir. Birincisi bir uzaklık ölçütüdür; tahtada "uzaklık = 1 / benzerlik" ilişkisi yazıldı (ekrandan, 00:30:00). Uzaklık arttıkça benzerlik azalır. Ölçüt Öklid, Manhattan ya da kosinüs olabilir.

İkincisi küme sayısıdır. **Soru (hoca):** Kaç küme olacağına nasıl karar veriyoruz? **Cevap (öğrenci):** Parametre olarak belirlenmiyor mu? Hoca onayladı: k-means'te $k$ küme sayısıdır ve algoritmaya dışarıdan parametre olarak verilir. Algoritmanın varsayımı, kullanıcının bu sayıyı bildiğidir. Bu bilgi bir ön bilgiden ya da bir görselleştirmeden gelebilir. Tahtada örnek olarak "$k$ = küme sayısı = 3" yazıldı.

### 3.3 Algoritmanın adımları

$k = 3$ için üç merkez noktası (centroid) $C_1$, $C_2$, $C_3$ rastgele seçilir. Sonra:

1. Her noktanın her merkeze uzaklığı ($d_1$, $d_2$, $d_3$) hesaplanır ve nokta en yakın merkezin kümesine atanır. Tahtada bu kural $P_i \leftarrow \min(d(x, C_i))$ diye yazıldı (ekrandan, 00:35:00).
2. Atamadan sonra merkezler kendi kümelerinin tam ortasında değildir. Her merkez, kümesindeki noktaların ortalamasına (merkezine) kaydırılır.
3. Yeni merkezlere göre uzaklıklar yeniden hesaplanır ve atama tekrarlanır.

Bu işlem yakınsayana (converge) kadar, yani küme atamaları değişmeyene kadar sürer. Belli bir noktadan sonra merkezler çok az hareket eder, çünkü kümelerdeki noktalar artık değişmez. Sonuçta üç merkez ve çevrelerinde farklı sayıda noktadan oluşan son kümeler elde edilir.

### 3.4 Tek boyutlu örnek

Anlatımı kolaylaştırmak için tek bir doğru üzerinde $k=2$ ile bir örnek çözüldü.

<!-- BELİRSİZ: Bu örneğin slaytı 5 dakikalık karelere denk gelmedi. Değerler altyazıdan alındı; aşağıdaki bütün ara sonuçlar python ile yeniden hesaplandı ve hocanın söylediği 2,5 / 16 / 18 / 3 / 7 / 25 değerleriyle tutarlı çıktı. -->

**Verilen:** 9 nokta: 2, 3, 4, 10, 11, 12, 20, 25, 30. Başlangıç merkezleri 2 ve 4. Slaytta yuvarlaklar bir kümeyi, üçgenler diğer kümeyi gösterir.

**1. iterasyon:** 2 noktası 2'ye en yakındır. 3 noktası 2'ye ve 4'e eşit uzaklıktadır; atamaya birinci kümeden başlandığı için birinci kümeye konur. 4 ve geri kalan bütün noktalar 4'e daha yakındır, ikinci kümeye gider.

- Küme 1: {2, 3}, yeni merkez $(2+3)/2 = 2{,}5$
- Küme 2: {4, 10, 11, 12, 20, 25, 30}, yeni merkez $112/7 = 16$

**2. iterasyon:** 2, 3 ve 4, 2,5'e 16'dan daha yakındır. 10 noktası için $|10-2{,}5| = 7{,}5$ ve $|10-16| = 6$ olduğundan 10 ikinci kümeye gider; 11 ve 12 de öyle.

- Küme 1: {2, 3, 4}, yeni merkez 3
- Küme 2: {10, 11, 12, 20, 25, 30}, yeni merkez $108/6 = 18$

**3. iterasyon (ara adım eklendi):** 10 için $|10-3| = 7 < |10-18| = 8$, bu yüzden 10 birinci kümeye geçer; 11 için $8 > 7$ olduğundan 11 ikinci kümede kalır.

- Küme 1: {2, 3, 4, 10}, yeni merkez 4,75
- Küme 2: {11, 12, 20, 25, 30}, yeni merkez 19,6

**4. iterasyon (ara adım eklendi):** 11 için $6{,}25 < 8{,}6$, 12 için $7{,}25 < 7{,}6$; ikisi de birinci kümeye geçer.

- Küme 1: {2, 3, 4, 10, 11, 12}, yeni merkez 7
- Küme 2: {20, 25, 30}, yeni merkez 25

**5. iterasyon:** Hiçbir atama değişmez; merkezler 7 ve 25'te kalır. Altı yuvarlak birinci, üç üçgen ikinci kümededir. Buna yakınsama denir; kümeler son halini almıştır.

> **Ders sonrası not:** Hoca 3 noktasının "1. ile 3. kümeye" eşit uzaklıkta olduğunu söyledi; örnekte yalnız iki küme vardır, doğrusu birinci ve ikinci küme (merkezler 2 ve 4).

### 3.5 Özet

K-means'in mantığı basittir: bir uzaklık ölçütü tanımlanır, $k$ verilir, başlangıç merkezleri belirlenir ve atama ile merkez güncelleme tekrarlanarak kümeler ortaya çıkar.

## 4. K-Means'in Sorunları ve Başlangıç Merkezi Seçimi

### 4.1 Sorunlar

Slayttaki başlık "Issues and Limitations for K-means"tir (ekrandan, 00:40:00):

- How to choose initial centers?
- How to choose K?
- How to handle Outliers?
- Clusters different in: Shape, Density, Size

En büyük sorun küme sayısıdır: kaç küme olduğu nasıl verilecek? İkincisi başlangıç noktalarının nasıl seçileceği ve sonucu etkileyip etkilemediğidir. Bunların yanında kümelerin şekli, yapısı ve büyüklüğü, örneğin kümenin içbükey (konkav) mi dışbükey (konveks) mi olduğu, son kümelemeyi etkileyen başlıca etkenlerdir.

### 4.2 Başlangıç merkezlerinin önemi

Slayt başlığı "Importance of Choosing Initial Centroids"tir (ekrandan, 00:45:00). Grafikte $x$ ekseni yaklaşık $-2$ ile $2$, $y$ ekseni $0$ ile $3$ arasındadır. Yukarıda yeşil ve mavi noktalardan oluşan büyük bir öbek, aşağıda solda ve sağda iki küçük kırmızı öbek vardır. Gözle bakıldığında üç küme beklenir: üstteki öbek, sol alt öbek ve sağ alt öbek. Aradaki birkaç nokta ayrı bir küme oluşturmaz.

**Birinci senaryo:** Merkezlerden biri üstte, biri sol altta, biri sağ altta başlar. İkinci iterasyonda yeşilin merkezi aşağı kayar, mavinin ve kırmızının merkezleri de kendi öbeklerine doğru hareket eder. Hareket her iterasyonda azalır ve altıncı iterasyonda durur. Elde edilen yapı beklenen optimal kümelemedir.

**İkinci senaryo:** Aynı noktalar, ama merkezler farklı yerlerde başlar: iki merkez üstteki büyük öbekte (biri $y \approx 3$'te, biri $(0{,}6;\ 1{,}9)$ civarında), biri iki alt öbeğin arasında, $(-0{,}6;\ 0)$ civarındadır (ekrandan, 00:50:00). İkinci iterasyonda yeşil ve mavi merkezler üst öbeğin içinde yer değiştirir, alt merkez iki alt öbeğin ortasına ($x \approx 0$) gelir. Beşinci iterasyondan sonra hareket durur. Sonuçta üstteki öbek yeşil ve mavi olarak ikiye bölünmüş, alttaki iki kırmızı öbek tek bir kümede toplanmıştır. Alt öbeklerin noktaları kendi merkezlerine üstteki merkezlerden daha yakın olduğu için bu durum bir daha değişmez.

> **Hocanın vurgusu:** Aynı noktalar, başlangıç noktasının seçimine göre farklı biçimde kümelenebilir. Bu ciddi bir problemdir; elde edilen kümeleme optimal değildir.

### 4.3 Çözüm önerileri

Hoca bu sorunun nasıl çözülebileceğini sınıfa sordu.

**Öneri 1 (öğrenci):** Algoritmayı birden fazla kez çalıştırıp sonuçların ortalaması gibi bir şey almak. Hoca bunu iyi bir seçenek olarak kabul etti: çok kez denenip içlerinden uygun olan seçilebilir. Sorun, kaç kez denenmesi gerektiğidir. Tekrarlar noktaların nerede toplandığına dair fikir verir ve sonuçların ortalaması başlangıç olarak kullanılabilir.

**Öneri 2 (öğrenci):** Merkezleri birbirinden en uzak noktalardan seçmek. **Soru (hoca):** Bu seçime nasıl başlarız? **Cevap (öğrenci):** Birini rastgele seçip diğerlerini ona göre uzak noktalardan seçmek daha mantıklı görünüyor; ama hepsinin birbirinden uzak olması gerekirse başlatma maliyeti artar. Hoca bunun bir yöntem olabileceğini, yalnız ilk rastgele seçilen noktanın konumunun sorun çıkarabileceğini söyledi.

**Öneri 3 (öğrenci):** İlk noktayı bir eksende (örneğin $y$ ekseninde) en büyük değere sahip nokta olarak seçmek, ikinci merkezi ona en uzak nokta, üçüncü merkezi bu ikisine en uzak nokta olarak seçmek. Hoca bunun da işe yarayabileceğini, ama boyut sayısı arttıkça hangi boyuta göre en uç noktanın seçileceği sorusunun ortaya çıkacağını belirtti.

> **Ek bilgi (derste anlatılmadı):** Merkezleri birbirinden uzak seçme fikrinin yaygın bir sürümü k-means++ olarak bilinir. Bu yöntemde ilk merkez rastgele seçilir; sonraki her merkez, noktaların mevcut en yakın merkeze uzaklığının karesiyle orantılı bir olasılıkla seçilir. Böylece uç değerlere tamamen bağlı kalmadan merkezler birbirinden uzak dağılır.

Hocanın eklediği yöntemler:

- Örneklem almak: veriden bir örneklem alınır, bu örneklem üzerinde hiyerarşik kümeleme yapılır ve bulunan merkezler k-means'in başlangıç merkezleri olarak kullanılır. Örneklemin merkezleri de kümeyi yansıtır.
- $k$'dan fazla merkez seçmek: örneğin $k = 5$ kullanılacaksa 7 merkez rastgele seçilir ve içlerinden birbirine en uzak, en büyük boşlukları bırakan 5 tanesi alınır.
- Son işleme (post-processing): sonuçlara bakılır, kümeleme optimal değilse bazı merkezler elle yönlendirilerek yeniden seçilir.
- $k$ seçmeyi gerektirmeyen bisecting k-means.

### 4.4 Bisecting k-means

Öğrencilerin de belirttiği gibi başlangıç merkezlerinin birbirinden uzak olması optimal olmayan çözümlerin ortaya çıkmasını azaltır. Hocanın anlattığı biçimde bisecting k-means bu fikri kullanır ve küme sayısı yerine küme içi en büyük uzaklık için bir eşik ister. Tahtada eşik "size ≤ 5" diye yazıldı: her noktanın kendi küme merkezine uzaklığı 5'ten küçük olmalıdır (ekrandan, 00:55:00).

Adımlar şöyle anlatıldı:

1. Her noktanın her noktaya uzaklığına bakılır ve birbirine en uzak iki nokta başlangıç merkezi olarak alınır.
2. Bu iki merkezle normal k-means yapılır; iki küme elde edilir.
3. Her küme içinde en uzak mesafe bulunur. Bu mesafe eşikten büyükse küme yeniden ikiye bölünür (en uzak noktada yeni bir merkez, örneğin $C_3$ oluşur).
4. Bölme, bütün kümelerde en uzak mesafe eşiğin altına inene kadar her küme için ayrı ayrı sürdürülür.

Tahtadaki örnekte bu işlem sonunda 11 küme oluştu (ekrandan, 01:00:00).

**Soru (öğrenci):** Her noktanın her noktaya uzaklığını hesaplamak karmaşıklığı çok artırmaz mı? **Cevap:** Kare mertebesinde bir işlem olur, ama yalnız bir kez yapılır. Ayrıca boyutlardaki en büyük farklara (örneğin $x$ boyutundaki ve $y$ boyutundaki en büyük mesafeye) bakan sezgisel yöntemlerle her çift hesaplanmadan da yaklaşık sonuç bulunabilir. Boyut sayısı çok artarsa bu maliyet bir sorun olabilir.

Yöntemin özellikleri:

- Küme sayısı veriye göre kendiliğinden artar; bazı kümeler daha yoğun (dense), bazıları daha seyrek olabilir.
- Sorun yalnız taşınmış olur: $k$'yı tahmin etmek yerine bu kez uzaklık eşiği tahmin edilmelidir.
- Küme içindeki elemanların birbirine yakın olmasını garanti eder, ama kümeler arası uzaklık hakkında bir garanti vermez.
- Ayrık değerler tek başına küme oluşturabilir; çok az elemanlı kümeler ortaya çıkabilir. Bu bir ödünleşimdir (trade-off).

> **Ders sonrası not:** Literatürdeki standart bisecting k-means büyük olasılıkla eşik yerine hedef $k$ ile çalışır: bütün veri tek kümeyle başlar ve $k$ kümeye ulaşılana kadar her adımda bir küme (genellikle SSE'si en büyük olan) 2-means ile ikiye bölünür. Hocanın anlattığı, küme içi en büyük uzaklık eşiğiyle bölmeyi durduran bir varyanttır.

### 4.5 Yüksek boyut sorunu

Bütün bu yaklaşımlarda boyut sayısı arttıkça küme tanımı zorlaşır. Farklı boyutlarda farklı yoğunluklar ve farklı gruplaşmalar ortaya çıkabilir; kümelemenin neye göre yapılacağına karar vermek güçleşir.

## 5. Hiyerarşik Kümeleme

### 5.1 Tanım ve dendrogram

Slayttaki ifadeler şöyledir (ekrandan, 01:20:00):

- Produces a set of nested clusters organized as a hierarchical tree
- Can be visualized as a dendrogram: a tree like diagram that records the sequences of merges or splits

Slayttaki dendrogram altı nokta içindir: önce 1 ile 3 (yükseklik yaklaşık 0,05), sonra 2 ile 5 (yaklaşık 0,075) birleşir. Ardından $\{2,5\}$ ile 4 (yaklaşık 0,17), sonra $\{1,3\}$ ile $\{2,4,5\}$ (yaklaşık 0,175) birleşir. En sonda 6 noktası bütün kümeye katılır (yaklaşık 0,21). Yanındaki iç içe çemberler de aynı sırayı gösterir: 1 numaralı çember {1,3}, 2 numaralı {2,5}, 3 numaralı {2,4,5}, 4 numaralı {1,2,3,4,5}, 5 numaralı çember ise bütün noktaları kapsar.

Bir nokta birden çok kümeye ait olabilir, ama en az birine ait olmak zorundadır. Yapı bir ağaç gibi de gösterilebilir. Hiyerarşik kümelemede $k$ belirtmek gerekmez; küme sayısı hakkında bir ön koşul yoktur.

### 5.2 Agglomerative ve divisive yaklaşım

Aşağıdan yukarı (agglomerative, bottom-up) yaklaşım daha sık kullanılır. Başta her nokta ayrı bir kümedir; her adımda en yakın iki küme birleştirilerek bir üst hiyerarşi oluşturulur ve tek küme kalana kadar devam edilir.

Yukarıdan aşağı (divisive) yaklaşımda bunun tersi yapılır: bütün noktalar tek bir kümedir; birbirine uzak kısımlar ikiye bölünerek ayrıştırılır ve en sonda her nokta ayrı bir küme olur. Derste agglomerative yöntem üzerinden ilerlendi.

### 5.3 Yakınlık matrisi ile adım adım örnek

Tahtada beş nokta $P_1, P_2, P_3, P_4, P_5$ çizildi ve her noktanın diğer noktalara uzaklığı hesaplanıp bir matriste tutuldu. Bu matrise yakınlık matrisi (proximity matrix) denir (ekrandan, 01:25:00). Her noktanın kendisine uzaklığı sıfır olduğu için köşegen sıfırdır; matris simetriktir. Uzaklık için örneğin Öklid uzaklığı kullanılabilir.

Tahtaya yalnız ilk satır ve ilk sütun dolduruldu:

| | $P_1$ | $P_2$ | $P_3$ | $P_4$ | $P_5$ |
|---|---|---|---|---|---|
| $P_1$ | 0 | 0,7 | 0,9 | 1,5 | 4 |
| $P_2$ | 0,7 | 0 | | | |
| $P_3$ | 0,9 | | 0 | | |
| $P_4$ | 1,5 | | | 0 | |
| $P_5$ | 4 | | | | 0 |

<!-- BELİRSİZ: Tahtadaki P1–P3 hücresi el yazısında 0,7'ye de benziyor; değer, hocanın söylediği 0,9 olarak yazıldı. Matrisin geri kalan hücreleri tahtada boş bırakıldı. -->

Her adımda matristeki en küçük uzaklık bulunur ve tahtada $\min(d(p_i, p_j))$ diye yazıldı. Hoca "diyelim ki şu ikisi birbirine en yakın" diyerek $P_2$ ile $P_3$'ü birleştirdi; değerler varsayımsaldır. Akış şöyledir (ekrandan, 01:30:00):

1. Başlangıçta 5 küme vardır: $C_1, \ldots, C_5$.
2. $P_2$ ile $P_3$ birleşir ve orta noktaları yeni bir nokta gibi kabul edilir. Küme sayısı 4'e iner, yakınlık matrisi $4 \times 4$ olur ve uzaklıklar yeniden hesaplanır.
3. Yeni matriste en yakın çiftin $P_4$ ile $P_5$ olduğu varsayılır; birleşirler ve 3 küme kalır.
4. $3 \times 3$ matriste $C_1 = \{P_1\}$, $C_2 = \{P_2, P_3\}$, $C_3 = \{P_4, P_5\}$ için uzaklıklar 1,5, 1,7 ve 2,5 olarak verildi; en küçüğü $d(C_1, C_2) = 1{,}5$'tir. $C_1$ ile $C_2$ birleşir ve 2 küme kalır.
5. Son iki küme birleşir ve tek küme kalır.

<!-- BELİRSİZ: 4×4 matrisin değerleri altyazıda "0.7, 0.1.2" diye bozuk geçiyor ve tahtada tam okunmuyor; bu yüzden yazılmadı. -->

Başta beş küme, sonda bir küme vardır. Tahtadaki dendrogramda $P_2$–$P_3$ birleşmesi en altta, $P_4$–$P_5$ biraz yukarıda, $P_1$–$\{P_2,P_3\}$ daha yukarıda ve son birleşme en tepededir.

### 5.4 Dendrogramı kesmek

Hiyerarşik kümelemenin bir avantajı, dendrogramın hangi yükseklikten kesildiğine göre farklı sayıda küme görülebilmesidir. En alttan kesilirse her nokta ayrı bir kümedir ($k = 5$). Bir üstten kesilirse $P_1$, $\{P_2, P_3\}$, $P_4$, $P_5$ olmak üzere 4 küme görülür; tepeden bakıldığında bu bir bölmeli kümelemeye benzer. Daha yukarıdan kesilirse 3 küme ($P_1$, $\{P_2,P_3\}$, $\{P_4,P_5\}$) görülür. En tepeden bakılırsa tek küme vardır.

Özetle hiyerarşik kümelemede iki şey gerekir: yakınlık matrisi ve bir birleştirme kuralı. Her adımda en küçük uzaklıklı iki küme birleştirilir, matris güncellenir ve tek küme kalana kadar sürdürülür.

## 6. Kümeler Arası Uzaklık Ölçütleri ve Ward Yöntemi

Tek tek noktalar arasındaki uzaklığı bulmak kolaydır; ama birden çok noktadan oluşan iki kümenin birbirine ne kadar yakın olduğu nasıl ölçülür? Tahtada $C_1$, $C_2$, $C_3$ olmak üzere üç küme çizildi ve "$C_1$, $C_2$'ye mi yoksa $C_3$'e mi daha yakın?" diye soruldu (ekrandan, 01:35:00).

Bir öğrenci sınırlarının daha yakın olduğuna bakarak cevap verdiğini, ama orta noktalar arasındaki uzaklığa da bakılabileceğini söyledi. Bunun üzerine farklı ölçütler tartışıldı. Tahtada sırasıyla "min", "max" ve "Avr / Centre" yazıldı (ekrandan, 01:40:00).

### 6.1 Minimum (en yakın noktalar)

İki kümenin birbirine en yakın noktaları arasındaki uzaklığa bakılır. Tahtada $d_{13}$ ve $d_{12}$ diye iki uzaklık çizildi; hangisi kısaysa o küme daha yakın sayılır.

**Soru (hoca):** Bu ölçüt ne zaman çalışmaz? **Cevap (öğrenci):** Kümeler büyükse ve sınırları birbirine yakınsa. Hoca buna ayrık değerleri (outlier) de ekledi: kümenin çoğu uzakta olsa bile tek bir nokta diğer kümeye yakınsa, minimum ölçütü kümeyi o tarafa yakın gösterir. Tek bir ayrık değer küme algısını değiştirebilir.

### 6.2 Maksimum (en uzak noktalar)

İki kümenin birbirine en uzak noktaları karşılaştırılır. Minimumun tersi bir yaklaşımdır ve benzer biçimde ayrık değerlerden ya da kümelerin dağılımından etkilenebilir.

### 6.3 Merkezler arası uzaklık

Bir öğrencinin önerisiyle kümelerin merkezleri (centroid) arasındaki uzaklık da ölçüt olarak kullanılabilir. Her kümenin orta noktası hesaplanır; merkezleri daha yakın olan kümeler daha benzer sayılır.

### 6.4 Grup ortalaması

Bir öğrenci, iki kümedeki bütün noktaların birbirine olan uzaklıklarının ortalamasını almayı önerdi: birinci kümedeki her noktanın ikinci kümedeki her noktaya uzaklığı bulunur ve ortalaması alınır. Başka bir öğrenci ortalama almaya gerek olmadığını, toplam uzaklığın da kullanılabileceğini söyledi; hoca bunu onayladı. Bu yaklaşım grup ortalaması (group average) olarak geçer.

Slayttaki listede (slayt küçük resmi olarak görünüyor) MIN, MAX, Group Average, Distance Between Centroids ve "Other methods driven by an objective function – Ward's Method uses squared error" maddeleri yer alır (ekrandan, 01:55:00).

### 6.5 Ward yöntemi

Tahtada üç küme $C_1$, $C_2$, $C_3$ çizildi. Bir kümedeki noktalar birbirine yakınsa bu iyidir, çünkü noktalar birbirine benzer. Küme içindeki noktalar birbirinden uzaklaştıkça küme algısı bozulur; bu uzaklık bir hata olarak görülebilir. Bir kümenin hatası, noktalarının uzaklıklarının kareleri toplamıyla ölçülür:

$$SSE = \sum_{i=1}^{n} d_i^2$$

Ward yöntemi şunu sorar: $C_1$, $C_2$ ile birleştirilirse toplam SSE ne kadar artar? $C_1$, $C_3$ ile birleştirilirse ne kadar artar? Önce $C_1$ ile $C_2$ tek küme yapılıp SSE hesaplanır (diyelim $X$ birim), sonra $C_1$ ile $C_3$ için aynı işlem yapılır (diyelim $Y$ birim). Hatayı daha çok artıran birleşme, kümelerin birbirine daha uzak (daha az benzer) olduğunu gösterir.

**Soru (hoca):** Hata çok artıyorsa kümeler birbirine yakın mıdır, uzak mı? **Cevap (öğrenci):** Uzaktır.

> **Ders sonrası not:** Hoca SSE'yi birkaç kez "hataların kare kök toplamı" diye ifade etti; doğrusu hata kareleri toplamıdır (sum of squared errors): uzaklıkların karesi alınıp toplanır, kök alınmaz.

> **Hocanın vurgusu:** Ward yöntemi diğerlerine göre daha esnek ve genellenebilir bir çözümdür; bu yüzden algoritmalarda çoğunlukla Ward yöntemi kullanılır.

Ward yöntemi gürültüye ve aykırı değerlere de daha dayanıklıdır. Bunun nedeni, hesaba yalnız bir iki noktanın değil, kümelerdeki çok sayıda noktanın katılmasıdır; tek bir gürültü noktası her şeyi değiştiremez.

> **Ek bilgi (derste anlatılmadı):** Slayttaki Ward yöntemi maddelerine göre (slayt küçük resmi, tam okunmuyor) yöntem küresel (globular) kümelere yatkındır ve k-means'in hiyerarşik karşılığı sayılır; bu yüzden k-means'in başlangıç merkezlerini bulmak için de kullanılabilir. Bu, Bölüm 4.3'teki "örneklem üzerinde hiyerarşik kümeleme" önerisiyle de örtüşür.

## 7. Hiyerarşik Kümelemenin Sorunları

Slayttaki başlık "Hierarchical Clustering: Problems and Limitations"tır (ekrandan, 01:45:00):

- Computational complexity in time and space
- Once a decision is made to combine two clusters, it cannot be undone
- No objective function is directly minimized
- Different schemes have problems with one or more of the following: Sensitivity to noise and outliers; Difficulty handling different sized clusters and convex shapes; Breaking large clusters

**Soru (hoca):** Hiyerarşik kümelemenin karmaşıklığı k-means'ten fazla mı, az mı? **Cevap (öğrenci):** Hiyerarşik daha yavaştır. Hoca onayladı: hiyerarşik kümeleme hem hesaplama hem bellek açısından çok daha yavaş ve daha az verimlidir. Yakınlık matrisi her noktanın her noktaya uzaklığını tutar ve bu, nokta sayısının karesi kadar yer demektir. Bu matris her hiyerarşi adımında güncellenir; ilk adım en maliyetlisidir ve maliyet azalarak devam eder. Veri sayısı ve boyut sayısı arttıkça ciddi bir yavaşlık ortaya çıkar.

> **Ek bilgi (derste anlatılmadı):** Basit agglomerative kümelemede yakınlık matrisi $O(N^2)$ bellek ister; her adımda en küçük değeri arayıp matrisi güncellemek toplamda büyük olasılıkla $O(N^3)$ zaman alır. Bazı bağlantı türlerinde daha verimli algoritmalar bulunur. K-means'in bir iterasyonu ise nokta sayısı, $k$ ve boyutla doğrusal orantılıdır.

İkinci önemli sorun, iki küme bir kez birleştirildikten sonra bu kararın geri alınamamasıdır. Üst seviyedeki bütün birleşmeler bu birleşmenin üzerine kurulur. Alt seviyelerde yapılan optimal olmayan bir birleştirme sonradan düzeltilemeyebilir.

Ayrıca hiyerarşik kümeleme doğrudan bir amaç fonksiyonunu en aza indirmez; yalnız her hiyerarşi adımında uzaklıkları en aza indirir. Aykırı değerler ve gürültü şekli etkiler. Farklı sayıda ve şekilde kümeler olduğunda sorun çıkabilir; çok elemanlı kümeleri bölmeye daha meyillidir. Son olarak dendrogramın hangi noktadan kesildiğinde optimal bir kümeleme elde edileceğine karar vermek zordur; bunun için sezgisel (heuristic) yaklaşımlar gerekir.

## 8. DBSCAN: Yoğunluk Temelli Kümeleme

### 8.1 Neden DBSCAN?

**Soru (hoca):** Hiyerarşik kümeleme ve k-means dışbükey (konveks) yapıları kümeleyebilir mi? Hoca evet dedi ve içbükey (konkav) yapıları kümeleyip kümeleyemediklerini sordu. Tahtada üç küme çizildi: ortada yuvarlak bir siyah küme, onu kısmen saran uzun ve kıvrık bir mavi küme ve bir kırmızı küme (ekrandan, 01:50:00). Beklenen, her şeklin ayrı bir küme olmasıdır.

**Soru (hoca):** K-means $k = 3$ ile ne yapar? **Cevap (öğrenci):** Bu şekilde ayırmaz; daha yuvarlak biçimde ayırır, uzun ve kıvrık şekilleri algılayamaz. Hoca onayladı: k-means dışbükey biçimde böler. Kullandığı Öklid uzaklığı her merkez etrafında çember ya da elips biçimli bir bölge oluşturur; bu yüzden içbükey yapıları kümeleyemez. Hiyerarşik kümeleme de aynı sorunu yaşar.

> **Ders sonrası not:** Hoca önce "konveks, iç bükey" dedi, sonra kendini düzeltti: konveks dışbükey, konkav içbükeydir.

DBSCAN'in temel amacı bu soruna çözüm üretmektir. DBSCAN yoğunluk temelli bir algoritmadır ve içbükey ya da dışbükey her türlü şekilde çalışır.

### 8.2 Parametreler: Eps ve MinPts

Slayttaki tanımlar (ekrandan, 01:55:00):

- DBSCAN is a Density-Based Clustering algorithm
- Reminder: In density based clustering we partition points into dense regions separated by not-so-dense regions.
- Important Questions: How do we measure density? What is a dense region?
- Density at point p: number of points within a circle of radius Eps
- Dense Region: A circle of radius Eps that contains at least MinPts points

K-means'te $k$ gerekirken DBSCAN'de iki parametre gerekir. Birincisi Eps'tir: bir noktadan başlayan çemberin yarıçapı. İkincisi MinPts'tir: bu yarıçap içinde bulunması gereken en az nokta sayısı. Tahtada "Eps → çember yarıçapı" ve "min pts # = 4" yazıldı (ekrandan, 02:05:00). Bir çember çizildiğinde içine düşen nokta sayısı, o bölgenin yoğunluğunu belirler.

### 8.3 Çekirdek, sınır ve gürültü noktaları

DBSCAN her noktayı üç türden birine ayırır:

- Çekirdek nokta (core point): Eps yarıçaplı çemberin içinde MinPts kadar ya da daha fazla nokta varsa.
- Sınır noktası (border point): kendisi çekirdek nokta değildir (çemberine MinPts'ten az nokta düşer), ama bir çekirdek noktanın çemberinin içindedir.
- Gürültü noktası (noise point): ne çekirdek ne de sınır noktasıdır.

Hocanın anlattığı slayt örneğinde MinPts = 4 ve Eps = 1 alındı. Çekirdek noktanın çemberine (kendisiyle birlikte) 5 nokta düşer. Sınır noktasının çemberine MinPts'ten az nokta düşer, ama nokta bir çekirdek noktanın çemberindedir. Gürültü noktasının çemberine de az nokta düşer ve hiçbir çekirdek noktanın çemberinde değildir.

<!-- BELİRSİZ: Çekirdek/sınır/gürültü örnek slaytı ile orijinal noktalar ve nokta türleri slaytı karelere denk gelmedi; MinPts = 4, Eps = 1 değerleri altyazıdan alındı. -->

Orijinal noktalar bu iki parametreye göre sınıflandırıldığında çekirdek noktalar yoğun bölgelerde, sınır noktaları (slaytta mavi) bunların komşuluğunda, gürültü noktaları (slaytta kırmızı) ise dağınık biçimde kalır. Gürültü noktaları kümelemeye dahil edilmez.

### 8.4 Yoğunluk bağlantılılık

Slayttaki tanımlar (ekrandan, 02:00:00):

- Density edge: We place an edge between two core points q and p if they are within distance Eps.
- Density-connected: A point p is density-connected to a point q if there is a path of edges from p to q.

Yani Eps uzaklığındaki iki çekirdek nokta arasına bir kenar konur. Slayttaki ikinci şekilde $p$'den $o$ üzerinden $q$'ya bir kenar yolu vardır; bu yüzden $p$ ve $q$ yoğunluk bağlantılıdır ve aynı kümeye aittir.

### 8.5 Algoritma

1. Bütün noktalar çekirdek, sınır ve gürültü olarak belirlenir.
2. Gürültü noktaları çıkarılır.
3. Henüz kümesi olmayan bir çekirdek nokta seçilir; bu noktadan erişilebilen bütün çekirdek noktalar aynı kümeye atanır.
4. Erişilebilecek çekirdek nokta kalmayınca, kümesi olmayan bir sonraki çekirdek noktadan yeni bir kümeye başlanır.
5. Bütün çekirdek noktalar kümelenince sınır noktalar en yakın çekirdek noktanın kümesine atanır.

Slayttaki örnekte (yeşil çekirdek noktalar) bu işlem sonunda 6 küme oluştu. Uzaktaki çekirdek noktalar arasında mesafe olduğu için birbirlerine erişemezler ve ayrı kümelerde kalırlar.

### 8.6 Eps ve MinPts nasıl seçilir?

**Soru (hoca):** Eps ve MinPts değerleri neye göre belirlenmeli? **Cevap (öğrenci):** MinPts bir hiperparametre gibi görünüyor; Eps ise verinin yoğunluğuna göre seçilebilir. Hoca, Eps'in yoğunluğa göre şekillendiğini onayladı.

**Soru (hoca):** Veri çok yoğunken Eps çok büyük seçilirse ne olur? Tahtada çok sayıda nokta içeren bir öbek çizildi (ekrandan, 02:10:00). Cevap: her nokta her noktaya erişir ve sonuçta tek bir küme oluşur. Demek ki veri çok yoğunsa Eps küçük olmalıdır; Eps küçük olursa öbek içinde birkaç ayrı küme ortaya çıkabilir.

**Soru (hoca):** Eps ne zaman büyük olmalıdır? **Cevap (öğrenci):** Veri ayrıkken. Hoca onayladı: yoğunluk çok düşükse ve Eps küçük kalırsa her nokta ayrı bir küme olur. Eps biraz büyütülürse bazı noktalar bir kümede toplanır, uzaktaki noktalar gürültü olarak kalır. MinPts ile Eps arasında da birbirini dengeleyen bir ilişki vardır.

Sezgisel bir yöntem olarak her noktanın $k$. en yakın komşusuna (örneğin 4. komşusuna; $k$ MinPts gibi düşünülür) uzaklığı hesaplanır ve bu uzaklıklar sıralanır. Yoğun bölgelerdeki noktaların 4. komşusuna uzaklığı çok küçüktür. Gürültü noktalarının $k$. komşusuna uzaklığı ise büyüktür, ama bu tür noktaların sayısı azdır. Sıralı uzaklıklar çizildiğinde eğri önce düşük ve yavaş artar, belli bir noktada dramatik biçimde yükselir. Hocanın gösterdiği grafikte yaklaşık 2700. noktadan 3000. noktaya kadar olanlar gürültüdür; yükselişin başladığı 7 ile 10 arası bir uzaklık, Eps için uygun bir adaydır. Bu aralıkta kesilirse çekirdek noktalar birbirine bağlanır, gürültü noktaları ayrılır.

<!-- BELİRSİZ: k-uzaklık grafiği karelere denk gelmedi; 2700–3000 nokta ve 7–10 aralığı altyazıdan alındı. -->

**Soru (öğrenci):** Bu grafik MinPts = 4 alınarak mı çizildi? **Cevap:** Evet; farklı MinPts değerleri için de ayrı grafikler çizilebilir. **Soru (öğrenci):** Farklı MinPts değerleri arasında nasıl karar verilir? **Cevap:** Yoğunlukla ilişkili olarak, kırılmanın ne kadar belirgin olduğuna bakılır. Örneğin 3, 4 ve 5 için grafikler çizilir; 4 için daha net bir kırılım varsa 4 daha uygun bir seçenektir. Bu sezgisel yöntem her zaman en iyisini garanti etmez, ama çoğu durumda yeterli bir fikir verir.

### 8.7 DBSCAN'in iyi çalışmadığı durumlar

K-means ve hiyerarşik kümelemeyle mümkün olmayan içbükey yapılar DBSCAN'de kolayca bulunur; gürültü de bir sorun değildir. Ancak DBSCAN, Eps ve MinPts'i bütün veri için aynı aldığından yoğunlukları farklı bölgeler içeren veride iyi çalışmaz.

Slayttaki başlık "When DBSCAN Does NOT Work Well"dir (ekrandan, 02:15:00). Orijinal noktalarda seyrek bir dikey öbek, küçük yoğun bir kırmızı öbek ve içinde üç yoğun alt öbek bulunan büyük bir öbek vardır. MinPts = 4, Eps = 9,75 ile büyük öbek ve alt öbekleri birlikte tek küme gibi görünür; MinPts = 4, Eps = 9,92 ile ise seyrek bölgeler dağılır ve yalnız yoğun alt öbekler ayrı kümeler olarak kalır. Slayttaki maddeler:

- Sensitive to Parameters
- Varying densities
- High-dimensional data

Hoca, bütün algoritmaların ödünleşimleri olduğunu, uygun olanın probleme ve veri setine göre seçilmesi ve gerekirse algoritmaların karşılaştırılarak test edilmesi gerektiğini söyledi.

## 9. K-Means İçin Küme Sayısı Seçimi: Dirsek Yöntemi

Eps seçiminde kullanılan görsel yönteme benzer bir yöntem k-means'te $k$ seçimi için de kullanılır: dirsek (elbow) yöntemi.

Tahtada dağılmış noktalar ve bunların farklı $k$ değerleri için kümelenmesi çizildi (ekrandan, 02:20:00). Her $k$ için hata kareleri toplamı hesaplanır; tahtada $SSE = \sum d_i$, $i \in C_i$ diye yazıldı (uzaklıklar kare olarak alınır):

$$SSE = \sum_{i=1}^{k} \sum_{x \in C_i} d(x, c_i)^2$$

- $k = 1$: bütün noktalar tek kümededir; aradaki bütün boşluklar hataya eklenir ve SSE çok yüksektir.
- $k = 2$: **Soru (hoca):** SSE artar mı, azalır mı? Cevap: azalır, hem de dramatik biçimde, çünkü büyük boşluklardan gelen hata ortadan kalkar.
- $k = 3$, $k = 4$, $k = 5$: SSE azalmaya devam eder, ama giderek daha az azalır.
- $k = N$: her nokta ayrı kümedir ve SSE sıfır olur. Hata hiç kalmaz, ama kümelemenin anlamı da kalmaz.

Demek ki SSE'nin sıfır olması istenmez; eğri ortada bir yerde kesilmelidir. SSE–$k$ grafiğinde eğri önce hızla düşer, sonra yataylaşır. Hızlı düşüşün bitip eğrinin yatayda azalarak devam etmeye başladığı nokta, koldaki dirseğe benzediği için dirsek noktası diye adlandırılır ve uygun $k$ adayıdır. Bazen bir, bazen iki aday nokta görülebilir.

Hoca dirsek yöntemiyle aynı şeyi hesaplayan ama daha karmaşık başka bir yaklaşım daha olduğunu, şimdilik dirsek yönteminin yeterli olduğunu söyledi.

<!-- BELİRSİZ: Hoca bu ikinci yöntemin adını vermedi; altyazıda ve karelerde geçmiyor. -->

## Örnek Sorular

### Soru 1: Kaç küme var?

(ekrandan, 00:20:00) Slaytta iki gruba ayrılmış gibi duran 20 nokta gösterilir ve "How many clusters?" diye sorulur.

> **Derste verilen cevap:** Tek doğru cevap yoktur. 2 (iki büyük öbek), 4 ya da 6 (öbeklerin alt grupları) kümeden söz edilebilir; her nokta ayrı sayılırsa 20 de denebilir. Küme sayısı, küme tanımına ve kullanım amacına bağlıdır.

### Soru 2: Kümelemenin amaç fonksiyonları

(derste sözlü, 00:19:01) Kümeleme hangi iki şeyi optimize eder?

> **Derste verilen cevap:** Küme içi uzaklıkları en aza indirir (küme içi benzerliği artırır) ve kümeler arası uzaklıkları en büyük yapar.

### Soru 3: Tek boyutlu k-means

(derste sözlü, 00:37:00) Noktalar 2, 3, 4, 10, 11, 12, 20, 25, 30; $k = 2$; başlangıç merkezleri 2 ve 4. Son kümeleri ve merkezleri bulun.

> **Derste verilen cevap:** Merkezler sırasıyla (2,5; 16), (3; 18), (4,75; 19,6), (7; 25) olur ve beşinci iterasyonda değişmez. Son kümeler {2, 3, 4, 10, 11, 12} (merkez 7) ve {20, 25, 30} (merkez 25). Derste 1., 2. ve son iterasyon söylendi; 3. ve 4. iterasyon python ile hesaplandı (Bölüm 3.4).

### Soru 4: K-means başlangıç merkezi sorunu

(derste sözlü, 00:46:30) Aynı veride farklı başlangıç merkezlerinin farklı (optimal olmayan) kümelemelere götürmesi nasıl önlenebilir?

> **Derste verilen cevap:** Algoritmayı çok kez çalıştırıp uygun sonucu seçmek ya da sonuçların ortalamasını almak; merkezleri birbirinden uzak seçmek; bir örneklem üzerinde hiyerarşik kümeleme yapıp merkezlerini kullanmak; $k$'dan fazla merkez seçip birbirine en uzak $k$ tanesini almak; son işleme; bisecting k-means.

### Soru 5: Hangi küme daha yakın?

(ekrandan, 01:35:00) Tahtada üç küme $C_1$, $C_2$, $C_3$ çizilidir. $C_1$, $C_2$'ye mi $C_3$'e mi daha yakındır ve bu neye göre karar verilir?

> **Derste verilen cevap:** Karar, kullanılan kümeler arası uzaklık ölçütüne bağlıdır: minimum (en yakın noktalar), maksimum (en uzak noktalar), grup ortalaması, merkezler arası uzaklık ya da Ward yöntemi. Minimum ölçütü büyük ve sınırları yakın kümelerde ve ayrık değerler varken yanıltıcı olabilir.

### Soru 6: Hiyerarşik kümeleme mi k-means mi daha verimli?

(derste sözlü, 01:45:11) Hesaplama karmaşıklığı açısından hangisi daha verimlidir?

> **Derste verilen cevap:** K-means. Hiyerarşik kümeleme hem zaman hem bellek açısından çok daha yavaştır, çünkü bütün nokta çiftlerinin uzaklığını tutan yakınlık matrisini saklar ve her adımda günceller.

### Soru 7: K-means ve içbükey şekiller

(ekrandan, 01:50:00; sözlü 01:51:17) İçbükey (konkav) biçimli üç küme varken $k = 3$ ile k-means ne yapar?

> **Derste verilen cevap:** Şekilleri doğru ayıramaz; Öklid uzaklığı merkez etrafında çember ya da elips biçimli bölgeler oluşturduğundan veriyi dışbükey parçalara böler. İçbükey şekiller için DBSCAN gibi yoğunluk temelli bir yöntem gerekir.

### Soru 8: DBSCAN'de Eps seçimi

(derste sözlü, 02:06:06) Veri çok yoğunken Eps çok büyük seçilirse ne olur? Eps ne zaman büyük seçilmelidir?

> **Derste verilen cevap:** Yoğun veride Eps büyükse her nokta her noktaya erişir ve tek küme oluşur; bu yüzden yoğun veride Eps küçük olmalıdır. Seyrek (ayrık) veride Eps büyütülmelidir; aksi halde her nokta ayrı küme ya da gürültü olur. Sezgisel seçim için $k$. en yakın komşu uzaklıkları sıralanır ve ani yükselişin başladığı değer Eps adayı olur.

### Soru 9: Dirsek yöntemi

(ekrandan, 02:20:00; sözlü 02:17:53) $k$ 1'den 2'ye çıkınca SSE artar mı, azalır mı? $k = N$ olursa SSE ne olur? Uygun $k$ nasıl seçilir?

> **Derste verilen cevap:** SSE dramatik biçimde azalır; $k$ arttıkça azalmaya devam eder ve $k = N$'de sıfır olur, ama bu durumda kümelemenin anlamı kalmaz. Uygun $k$, SSE eğrisinin hızlı düşüşten yataya geçtiği dirsek noktasıdır.

## Dersin Toparlaması

Bu derste gözetimsiz öğrenmenin temel aracı olan kümeleme ele alındı. Kümelemenin amacı küme içi uzaklığı en aza, kümeler arası uzaklığı en büyüğe çekmektir; ama küme kavramı doğası gereği belirsizdir ve sonuç küme tanımına bağlıdır. Bölmeli kümelemenin temsilcisi k-means; $k$ ve uzaklık ölçütüyle çalışan, atama ve merkez güncellemeyi yakınsayana kadar tekrarlayan basit bir algoritmadır. Başlangıç merkezlerine ve $k$ seçimine duyarlıdır. Başlangıç sorunu için çoklu çalıştırma, uzak merkez seçimi, örneklem üzerinde hiyerarşik kümeleme ve bisecting k-means, $k$ seçimi için de dirsek yöntemi tartışıldı.

Hiyerarşik kümeleme yakınlık matrisiyle en yakın kümeleri adım adım birleştirir ve sonucu dendrogramla gösterir. Kümeler arası uzaklık min, max, grup ortalaması, merkezler arası uzaklık ya da en sık kullanılan Ward yöntemiyle ölçülür. Yöntem pahalıdır ve birleştirme kararları geri alınamaz. Bu iki yöntemin içbükey şekilleri bulamaması sorununa yoğunluk temelli DBSCAN çözüm getirir. DBSCAN Eps ve MinPts ile çekirdek, sınır ve gürültü noktalarını ayırır, yoğunluk bağlantılı noktaları aynı kümede toplar. Ancak parametrelere duyarlıdır ve farklı yoğunluklarda ya da yüksek boyutta zorlanır. Hoca, bundan sonraki derslerde zaman kalırsa boosting ve bagging yöntemlerine değinileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
