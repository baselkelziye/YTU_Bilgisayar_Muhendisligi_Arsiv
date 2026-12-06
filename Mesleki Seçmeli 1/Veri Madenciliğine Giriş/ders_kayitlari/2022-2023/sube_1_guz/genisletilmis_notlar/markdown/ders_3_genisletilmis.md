# Ders 3 Genişletilmiş Notu: Yoğunluk Tabanlı Kümeleme (DBSCAN) ve Kümeleme Değerlendirmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Kümeleme Yöntemleri
- 2. Yoğunluk Tabanlı Kümeleme
- 3. DBSCAN Algoritması
- 4. DBSCAN'in Güçlü ve Zayıf Yanları
- 5. Eps ve MinPts Parametrelerinin Belirlenmesi
- 6. DBSCAN Sayısal Örneği
- 7. Grafik Tabanlı Kümeleme
- 8. Kümeleme Kalitesinin Değerlendirilmesi
- 9. Küme Sayısının Belirlenmesi
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Kümeleme Yöntemleri

Ders, kümelemeye başlanan önceki dersin kısa bir tekrarıyla açıldı. Kümeleme yöntemleri dört gruba ayrılmıştı; şimdiye kadar ilk ikisi görülmüştü.

**Bölümleme tabanlı (partition-based) yöntemler.** Bu grupta k-means ve k-medoids görüldü. k-means'te $K$, kaç küme olacağını belirleyen bir parametredir. Hoca bunu k-NN'deki $K$'ye benzetti: ikisi de kullanıcının verdiği bir parametredir. $K$ verildikten sonra rastgele merkezler seçilir. Bu merkezlerin elimizdeki örneklerden biri olması gerekmez. Sonra her noktanın merkezlere uzaklığı hesaplanır ve nokta en yakın merkezin kümesine atanır. Ardından her kümenin merkezi yeniden hesaplanır, noktaların yeni merkezlere uzaklıkları tekrar değerlendirilir ve küme üyelikleri güncellenir. k-means'te küme merkezine **centroid** denir. k-medoids de aynı gruptan bir bölümleme yöntemidir.

**Hiyerarşik kümeleme.** Aşağıdan yukarı (bottom-up) ya da yukarıdan aşağı (top-down) yaklaşımlarla, kümeler arası uzaklığın dört farklı tanımına göre kümelerin nasıl birleştiği görülmüştü.

Bu derste üçüncü grup olan **yoğunluk tabanlı (density-based) kümeleme** işlendi.

## 2. Yoğunluk Tabanlı Kümeleme

### 2.1 Uzaklığa dayalı yöntemlerin sorunu

Bölümleme tabanlı yöntemlerde her şey uzaklığa bağlıdır. Hoca kamerada çizerek şu durumu anlattı: iç içe geçmiş, girintili çıkıntılı (konkav) iki küme olsun ve ikisi de çok yoğun olsun. Bir kümenin ucundaki noktalar, aslında ait oldukları yoğun bölgeye değil, uzaklık olarak daha yakın olan öbür kümenin merkezine atanır. Yani bu yöntemlerde kümeleme tamamen merkeze uzaklığa bakılarak yapılır.

### 2.2 Yoğunluk fikri

Yoğunluk tabanlı kümeleme de bir biçimde uzaklığa bakar, ama asıl istediği kümelerin içinin yoğun olmasıdır. Birbirine yakın, yoğun bir bölge oluşturan örnekler bir küme oluşturmalıdır. Slayttaki tanıma göre kümeleme yoğunluğa (yerel bir küme ölçütüne), örneğin yoğunlukça bağlı (density-connected) noktalara dayanır (ekrandan, 00:05:00). Slayttaki temel özellikler:

- Keyfi şekilli kümeleri bulur (discover clusters of arbitrary shape).
- Gürültüyle başa çıkar (handle noise).
- Tek geçişte çalışır (one scan).
- Sonlanma koşulu olarak yoğunluk parametrelerine ihtiyaç duyar.

Hoca bunun da parametre isteyen bir yöntem olduğunu vurguladı. k-means ve k-medoids'te küme sayısını kullanıcı veriyordu. Yoğunluk tabanlı kümelemede iki parametre vardır: belirlenen yarıçap içinde en az kaç nokta olması gerektiği ve yarıçapın kendisi.

## 3. DBSCAN Algoritması

DBSCAN (Density-Based Spatial Clustering of Applications with Noise) eski bir algoritmadır. Ama daha hızlı çalışan, daha optimize edilmiş birçok varyantı bugün de çok kullanılır. Slayttaki tanıma göre algoritma yeterince yoğun bölgeleri büyüterek kümelere dönüştürür, gürültülü uzamsal veritabanlarında keyfi şekilli kümeleri bulur ve bir kümeyi yoğunlukça bağlı noktaların maksimal kümesi olarak tanımlar (ekrandan, 00:10:00).

### 3.1 Yoğunluk ve nokta türleri

Slayttaki tanımlar (ekrandan, 00:10:00):

- **Yoğunluk:** belirli bir yarıçap (Eps) içindeki nokta sayısı.
- **Çekirdek nokta (core point):** Eps içinde belirli bir sayıdan (MinPts) fazla noktası olan nokta. Bunlar kümenin iç kısmındaki noktalardır.
- **Sınır noktası (border point):** Eps içinde MinPts'ten az noktası vardır, ama bir çekirdek noktanın komşuluğundadır.
- **Gürültü noktası (noise point):** çekirdek ya da sınır noktası olmayan her nokta.

> **Ders sonrası not:** Slaytta "more than" (fazla) yazıyor, ama derste yapılan sayımlar "en az MinPts" (eşit ya da fazla) ölçütüyle yapıldı. Hocanın sayısal örneğinde de "eşit ya da daha fazla" dendi. Bu notta derste kullanılan "en az" ölçütü esas alındı.

Hoca önce kendi çizimiyle anlattı. Noktalar olsun, bir $R$ yarıçapı (Eps) ve MinPts = 5 belirlensin. Bir noktanın etrafına $R$ yarıçaplı bir daire çizilir. Bu dairenin içinde en az 5 nokta varsa o nokta çekirdek noktadır. Başka bir noktanın dairesinde yalnız bir iki nokta varsa o nokta çekirdek değildir. Ama bu nokta başka bir çekirdek noktanın dairesinin içinde kalıyorsa sınır noktasıdır. Ne çekirdek ne sınır olan noktaya gürültü noktası denir.

### 3.2 Slayttaki nokta türleri örneği

Slayttaki şekilde Eps = 1 ve MinPts = 4 verilmiştir (ekrandan, 00:15:00).

- Çekirdek nokta olarak işaretlenen noktanın 1 yarıçaplı dairesinde kendisiyle birlikte 5 nokta vardır. 5, 4'ten büyük olduğu için çekirdektir.
- Sınır noktası olarak işaretlenen noktanın dairesinde kendisiyle birlikte 3 nokta vardır; 4'ü sağlamadığı için çekirdek değildir. Ama çekirdek noktanın dairesinin içinde kaldığı için sınır noktasıdır.
- Gürültü noktası olarak işaretlenen noktanın dairesinde kendisinden başka yalnız 2 nokta vardır, çekirdek değildir. Çevresindeki noktalar da çekirdek değildir, bu yüzden hiçbir çekirdeğin dairesine girmez. Sınır noktası da olamaz, gürültüdür.

### 3.3 Etiketlenmiş veri örneği

Sonraki slaytta mavi renkli özgün noktalar Eps = 10 ile çekirdek (yeşil), sınır (mavi) ve gürültü (kırmızı) diye etiketlenmişti. Hoca, verideki $x$ ve $y$ koordinatlarının aralığını bilmediğimizi, Eps'in veriye göre seçildiğini belirtti. Kırmızılar hiçbir çekirdeğin alanına girmeyen noktalardır. Böylece yoğunluğa göre noktalar üç gruba ayrılmış olur.
<!-- BELİRSİZ: bu slaytın karesi yok; renkler ve Eps = 10 altyazıdan alındı. -->

### 3.4 Algoritmanın adımları

1. Her nokta, Eps yarıçaplı dairesinin merkezinde olacak şekilde, dairedeki nokta sayısı sayılarak etiketlenir. Sayı eşikten büyükse çekirdek; çekirdek değil ama başka bir çekirdeğin alanındaysa sınır; ikisi de değilse gürültü.
2. Gürültü noktaları elenir. Bunlar hiçbir kümeye katılmaz.
3. Bir çekirdek noktadan başlanır. Onun Eps yarıçapı içindeki çekirdek noktalar kümeye eklenir. Örneğin 5 nokta varken bir tane eklenince küme 6 nokta olur. Sonra bu 6 noktanın Eps komşuluğundaki çekirdekler eklenir. Küme böyle büyütülür.
4. Daha fazla çekirdek eklenemiyorsa sınır noktalarına bakılır. Bir sınır noktası kümedeki bir noktaya Eps'ten daha yakınsa kümeye eklenir.
5. Küme daha fazla büyümüyorsa durulur. Kümeye girmemiş başka bir çekirdek noktadan yeni bir küme başlatılır ve aynı işlem tekrarlanır.

Slayttaki "Eps mesafesindeki bütün çekirdek noktalar arasına bir kenar koy" ifadesini hoca anlaşılması zor buldu. Anlamı şudur: birbirinin Eps komşuluğunda olan çekirdek noktalar bir kenarla birleştirilir; birleştirilecek çekirdek kalmayınca sınır noktaları, Eps içinde oldukları çekirdeğin kümesine eklenir. Hoca bu algoritmanın görsel anlatımı için StatQuest videolarını önerdi.

Slayttaki örnek şekil üzerinde anlatım: ilk olarak bir noktadan başlanır, onun çapındaki noktalar kümeye eklenir, sonra onların yakınındaki çekirdekler, sonra onların yakınındakiler eklenir ve küme büyür. Sınır noktaları da yakınsa eklenir. Kırmızı küme daha fazla büyüyemeyince algoritma rastgele başka bir noktaya gider ve diğer kümeleri aynı biçimde bulur. Hiçbir kümeye katılmayan noktalar gürültü olarak kalır.

**Soru:** Rastgele başlangıç noktası çekirdek noktalardan mı seçiliyor?

**Cevap:** Evet. Gürültü noktası seçilseydi küme büyütülemezdi, çünkü o noktanın komşu sayısı zaten MinPts'ten küçüktür; oradan devam etme şansı yoktur.

### 3.5 Küme sayısı

Şimdiye kadarki algoritmalarda küme sayısını biz söylüyorduk ("bunu 3 kümeye ayır", "5 kümeye ayır"). DBSCAN'de küme sayısı kendiliğinden oluşur; algoritma çalıştıktan sonra kaç küme olduğunu bize kendisi verir.

## 4. DBSCAN'in Güçlü ve Zayıf Yanları

### 4.1 İyi çalıştığı durum

Slayttaki örnekte (ekrandan, 00:20:00) özgün noktalar harf benzeri, birbirinin içine girmiş şekiller oluşturur ve aralarında dağınık gürültü vardır. DBSCAN bu şekilleri ayrı kümeler (kırmızı, mavi, yeşil, sarı, turkuaz vb.) olarak bulmuş, dağınık noktaları gürültü bırakmıştır. Slayttaki iki madde:

- Gürültüye dayanıklıdır (resistant to noise).
- Farklı şekil ve boyuttaki kümeleri bulabilir.

Hoca, aynı veriye k-means uygulansaydı gürültü noktalarının gürültü olduğunun anlaşılmayacağını, hepsinin bir kümeye atanacağını söyledi. Veri yoğunluklara göre kümelenmişse DBSCAN gürültüye karşı oldukça dayanıklıdır ve girintili çıkıntılı şekilleri bulabilir. Hızlandırılmış varyantları bütün noktaların üzerinden bir kez geçerek hesaplama yapar; bu yüzden tek geçişli (one-pass) bir algoritma olarak anılır.

### 4.2 İyi çalışmadığı durum

Kümelerin yoğunlukları çok farklıysa DBSCAN zorlanır. Slayttaki örnekte bir küme çok yoğun, biri az yoğun, biri orta yoğunluktadır. Tek bir Eps ve tek bir MinPts değeriyle çalıştırıldığında bir parametre çiftinde yoğun bölge ve ara bölge ayrı kümeler olarak bulunur, başka bir parametre çiftinde farklı kümeler birleşir. Veride yoğunluklar çok farklıysa tek parametre çifti hepsini kapsayamaz.
<!-- BELİRSİZ: bu slaytın karesi yok; renklerle anlatılan sonuçlar altyazıdan ayrıntısıyla çıkarılamadı. -->

## 5. Eps ve MinPts Parametrelerinin Belirlenmesi

Slayttaki fikir (ekrandan, 00:30:00):

- Bir kümedeki noktaların $k$. en yakın komşuları kabaca aynı uzaklıktadır.
- Gürültü noktalarının $k$. en yakın komşusu daha uzaktadır.
- Bu yüzden her noktanın $k$. en yakın komşusuna uzaklığı sıralanıp çizilir.
- $k$-uzaklık değerindeki keskin değişim, Eps için uygun bir değere karşılık gelir.
- Bu uzaklık Eps, $k$ değeri de MinPts olarak alınır.

Slayttaki grafikte yatay eksende yaklaşık 3000 nokta, 4. en yakın komşu uzaklığına göre sıralanmıştır; dikey eksen 4. en yakın komşu uzaklığıdır (0-50). Hoca grafiği şöyle okudu: yaklaşık 500 noktanın 4. en yakın komşu uzaklığı 4 civarında, 1500 noktanınki 5 civarındadır. Yaklaşık 2700 noktaya kadar uzaklık 10 civarına kadar yavaşça artar, sonra birden çok hızlı yükselir. Bu, o noktaya kadar noktaların yoğun bir kümenin içinde olduğu anlamına gelir. Uzaklık bu değeri geçtikten sonra çok az sayıda nokta kalır; bunlar yoğunluğa uymayan noktalardır. Dolayısıyla Eps için 10 civarında, biraz daha aşağıdan bir değer seçilebilir.

MinPts'i bulmak için parametrenin değişebileceği aralıkta farklı $k$ değerleri denenir: örneğin 5., 10., 15. ve 20. en yakın komşuya uzaklık grafikleri (ya da slayttaki gibi 3., 4., 5., 6., 7. en yakın komşu) çizilir. Hangisinde kırılma belirginse o $k$ MinPts olarak seçilir.

## 6. DBSCAN Sayısal Örneği

### 6.1 Verilen

Örnekte MinPts = 3 ve Eps = 1,5 alınmıştır. Uzaklık ölçüsü Öklid uzaklığıdır. Derste adı geçen noktalar (1,1), (1,2), (2,1), (2,2), (3,2), (4,1) ve (5,1)'dir.
<!-- BELİRSİZ: örnek slaytının karesi yok; noktalar altyazıdan alındı. Altyazıya göre veri kümesinde 8 nokta var ("diğer 7 noktayla uzaklıkları"), sekizinci nokta anlaşılamadı. Aşağıdaki sonuçlar sekizinci noktanın bu noktaların 1,5 yarıçapı dışında olduğu varsayımıyla tutarlıdır. -->

Slaytta her nokta için diğer bütün noktalara olan Öklid uzaklıkları tablo halinde verilmiştir. Komşu sayısına noktanın kendisi dahil edilmez (derste "kendisi hariç" diye sayıldı).

### 6.2 Çözüm

**(1,1) noktası.** Kendisine uzaklık 0'dır. (1,2) ile uzaklık 1, (2,1) ile 1, (2,2) ile $\sqrt{2} \approx 1{,}41$'dir; hepsi 1,5'ten küçüktür. (3,2) ile uzaklık $\sqrt{5} \approx 2{,}24$'tür ve kalan noktalar da 1,5'ten uzaktır. Eps içinde kendisi hariç 3 nokta vardır: (1,2), (2,1), (2,2). $3 \ge 3$ olduğu için (1,1) çekirdek noktadır.

**(1,2) noktası.** (1,1) ile 1, (2,2) ile 1, (2,1) ile $\sqrt{2}$. Yine kendisi hariç 3 nokta Eps içindedir; çekirdek noktadır.

**(2,1), (2,2), (3,2) noktaları.** Hoca bu noktaların hepsinin Eps içindeki komşu sayısının 3'e eşit ya da daha fazla olduğunu, bu yüzden çekirdek olduklarını söyledi. Kontrol (ara adım eklendi):

- (2,1): (1,1) ve (2,2) ile 1, (1,2) ve (3,2) ile $\sqrt{2}$; 4 komşu.
- (2,2): (1,2), (2,1), (3,2) ile 1, (1,1) ile $\sqrt{2}$; 4 komşu.
- (3,2): (2,2) ile 1, (2,1) ve (4,1) ile $\sqrt{2}$; 3 komşu.

**(4,1) noktası.** Diğer noktaların çoğuna uzaklığı 1,5'ten büyüktür. Yalnız (3,2) ile $\sqrt{2}$ ve (5,1) ile 1 uzaklıktadır. Kendisi hariç 2 nokta vardır, 3 olması gerekiyordu; çekirdek değildir. Ama (3,2) çekirdek noktasının Eps komşuluğunda olduğu için **sınır noktasıdır**.

**(5,1) noktası.** Eps içinde yalnız (4,1) vardır; tek komşu, çekirdek değildir. (4,1) çekirdek olmadığı için (5,1) hiçbir çekirdeğin alanında değildir; bir çekirdeğin alanında olsaydı tablodaki uzaklık değeri 1,5'ten küçük olurdu. Bu yüzden **gürültü noktasıdır**.

**Sonuç:** (1,1), (1,2), (2,1), (2,2), (3,2) çekirdek; (4,1) sınır; (5,1) gürültü. Komşu sayıları python ile kontrol edildi.

### 6.3 Sıralama ve normalizasyon

Hoca örnekten iki ders çıkardı. Birincisi, boyut sayısı azsa ve noktalar bir eksene göre sıralanmışsa bir noktadan sonra uzaklıklara bakmaya gerek kalmaz: bir nokta zaten uzaksa ondan daha ileridekiler daha da uzak olacaktır. Hızlı DBSCAN algoritmaları bu tür optimizasyonlar yapar.

İkincisi normalizasyondur. Kümeleme yapılırken özellikler mutlaka normalize edilmelidir. Bir özellik 0-100 aralığında, diğeri 100.000-1.000.000 aralığındaysa uzaklık hesabını çok farklı etkiler.

> **Hocanın vurgusu:** Kümeleme yapıyorsak, DBSCAN dahil, özellikleri mutlaka normalize etmeliyiz.

## 7. Grafik Tabanlı Kümeleme

Hoca bu bölümü mantığıyla anlattı; formülasyonun çok önemli olmadığını, formüller yerine farklı ölçüler de kullanılabileceğini söyledi.

### 7.1 Fikir

Grafik tabanlı bir kümeleme yöntemi "dinamik modelleme" kullanır. İki şeye bakar: bir kümenin içindeki elemanlar birbirine çok benzesin (öz-benzerlik, self-similarity) ve kümeler arasındaki fark olabildiğince büyük olsun. Bu ölçütü kümeler oluştukça dinamik olarak değerlendirir.

> **Ek bilgi (derste anlatılmadı):** k-NN grafiği ve dinamik modellemeyle hiyerarşik birleştirme yapan bu yöntem literatürde büyük olasılıkla CHAMELEON adıyla bilinir. Yöntem iki küme arasındaki göreli iç bağlantıyı (relative interconnectivity) ve göreli yakınlığı (relative closeness) birlikte kullanır.

### 7.2 k-NN seyrek grafiği

Yöntem önce bir k-NN seyrek grafiği (k-NN sparse graph) kurar. Hoca bunu çizerek anlattı. 1-NN grafiğinde her nokta yalnız en yakın komşusuyla birleştirilir; aralarda yalnız birer kenar olur. 2-NN grafiğinde her nokta en yakın iki komşusuyla birleştirilir, 3-NN'de üç komşusuyla. Böylece grafik artımlı olarak büyür ve başlangıçta 3-NN ya da 4-NN'lik küçük grafikler oluşur. Slayttaki tanıma göre $p$ ve $q$ düğümleri, $q$ $p$'nin ilk $k$ en yakın komşusu arasındaysa bağlıdır.

### 7.3 Bölme ve birleştirme

Sonra grafik kenarlara göre küçük alt grafiklere bölünür. Her alt grafiğin ortalaması alınır ve birbirine yakın olanlar tekrar birleştirilir. Slayttaki örnekte büyük bir grafikten üç farklı küme oluşmuştur. Yöntem aslında hiyerarşiktir: 1-NN, 2-NN diye adım adım birleştirildiği için kümelerin önceki adımlarda birbirine nasıl bağlı olduğu görülebilir.

### 7.4 Mevcut birleştirme şemalarının sınırları

Slaytta iki örnek vardır (ekrandan, 00:35:00):

- Yalnız yakınlığa bakan (closeness) şemalar, birbirine çok yakın duran iki yoğun küme olan (a) ve (b)'yi birleştirir.
- Yalnız ortalama bağlantıya bakan (average connectivity) şemalar, seyrek ve dağınık iki küme olan (c) ve (d)'yi birleştirir.

Hoca ayrıca slaytlarda küme içi bağlantının ve kümeler arası bağlantının (interconnectivity) nasıl ölçüldüğünün gösterildiğini, ama bunların ayrıntısını geçtiğini söyledi.

## 8. Kümeleme Kalitesinin Değerlendirilmesi

Her derste bir yöntem görüldükten sonra o yöntemin ne kadar iyi çalıştığının hangi ölçülerle değerlendirileceğine bakılıyor. Kümelemede de bir kümeleme bulunduktan sonra bu kümelemenin kalitesi ölçülmelidir.

### 8.1 Üç tür ölçü

Slayttaki tanımlar (ekrandan, 00:40:00):

- **Dış (external):** gözetimlidir, veriye içkin olmayan ölçütler kullanır. Kümeleme, önceden bilinen ya da bir uzmanın belirlediği bilgiyle (gerçek etiketlerle) bir kalite ölçüsü kullanılarak karşılaştırılır.
- **İç (internal):** gözetimsizdir, ölçütler verinin kendisinden çıkarılır. Kümelerin birbirinden ne kadar iyi ayrıldığına ve ne kadar kompakt olduklarına bakılır.
- **Göreli (relative):** farklı kümeleme sonuçları, genellikle aynı algoritmanın farklı parametre ayarlarıyla elde edilenler, doğrudan karşılaştırılır.

Hoca dış değerlendirmeyi şöyle anlattı: kümeler oluşturulduktan sonra (önce değil) bir uzman kümelerin içinden örnekler seçip etiketler, sonra etiketlediği örneklerin gerçekten aynı kümede olup olmadığına bakılır. Bu çok yapılan bir şey değildir.

> **Hocanın vurgusu:** Elimizde etiketler olsaydı kümeleme yapmazdık, baştan sınıflandırma yapardık. Bu yüzden dış değerlendirme pek kullanılmaz.

İç değerlendirmede etiket yoktur; kümelerin birbirinden ne kadar uzak olduğu sayısal olarak değerlendirilir. Göreli değerlendirmede ise örneğin k-means'teki küme sayısı ya da DBSCAN'deki MinPts ve Eps gibi parametreler değiştirilir. Her ayarda kümelerin birbirine uzaklığı ve küme içi elemanların birbirine uzaklığı ölçülür ve en iyi parametre ayarı bulunmaya çalışılır. Hoca göreli değerlendirmenin içinde de aslında iç ölçütler bulunduğunu, çünkü bunda da gözetimli bir şey olmadığını belirtti. Her iki durumda da istenen şudur: kümeler birbirinden ne kadar uzaksa ve her kümenin elemanları birbirine ne kadar yakınsa o kadar iyi.

### 8.2 Uyum ve ayrılık

- **Uyum (cohesion):** bir kümenin içindeki elemanların birbirine ne kadar yakın olduğu.
- **Ayrılık (separation):** bir kümenin diğer kümelerden ne kadar iyi ayrıldığı.

Uyum, kare hatalar toplamı (SSE, sum of squared error) ile ölçülür. Her $C_i$ kümesi için kümenin elemanlarının küme merkezine $m_i$ uzaklığının karesi alınıp toplanır:

$$\text{SSE} = \sum_i \sum_{x \in C_i} (x - m_i)^2$$

Kümeler kompaktsa SSE küçük çıkar; istenen de budur. Ayrılık, kümeler arası kareler toplamı (BSS, between-cluster sum of squares) ile ölçülür. Her küme merkezinin genel merkeze $m$ uzaklığının karesi, kümedeki eleman sayısıyla ağırlıklandırılarak toplanır:

$$\text{BSS} = \sum_i |C_i| \, (m - m_i)^2$$

BSS'nin büyük çıkması istenir. Slaytta ayrıca $\text{BSS} + \text{SSE} = \text{sabit}$ yazılıdır (ekrandan, 00:45:00).
<!-- BELİRSİZ: formül slaytının karesi yok; formüller hocanın anlatımına ve 00:45:00 karesindeki örnekle tutarlı standart biçime göre yazıldı. -->

### 8.3 Uyum ve ayrılık örneği

Bu örnek karede açıkça görülüyor (ekrandan, 00:45:00).

**Verilen:** Tek boyutta dört nokta: 1, 2, 4, 5. Genel merkez $m = 3$.

**$K = 1$ küme.** Bütün noktalar tek kümededir, merkez 3'tür.

$$\text{SSE} = (1-3)^2 + (2-3)^2 + (4-3)^2 + (5-3)^2 = 4 + 1 + 1 + 4 = 10$$

$$\text{BSS} = 4 \times (3-3)^2 = 0$$

Tek küme olduğu için kümeler arası uzaklıktan söz edilemez, BSS sıfırdır. Toplam $10 + 0 = 10$.

**$K = 2$ küme.** 1 ve 2 birinci kümede ($m_1 = 1{,}5$), 4 ve 5 ikinci kümede ($m_2 = 4{,}5$).

$$\text{SSE} = (1-1{,}5)^2 + (2-1{,}5)^2 + (4-4{,}5)^2 + (5-4{,}5)^2 = 4 \times 0{,}25 = 1$$

$$\text{BSS} = 2 \times (3-1{,}5)^2 + 2 \times (4{,}5-3)^2 = 2 \times 2{,}25 + 2 \times 2{,}25 = 9$$

Toplam $1 + 9 = 10$. İki küme kullanınca SSE düşmüştür; zaten düşük olması istenir. Hesaplar python ile kontrol edildi.

Hoca iki durumda da toplamın 10 çıktığını, bu yüzden sayısal olarak bir fark yok gibi göründüğünü söyledi. Örneğin simetrik seçildiğini, örneğin 4,2'de bir nokta daha olsaydı iki kümeli çözümün çok daha iyi çıkacağını ekledi.

> **Ders sonrası not:** Hoca toplamların eşit çıkmasını "fark yok gibi" diye yorumladı. Ama slaytta da yazdığı gibi $\text{BSS} + \text{SSE}$ her zaman sabittir (verinin toplam kareler toplamına eşittir); bu yüzden toplam her $K$ için aynı çıkar ve karşılaştırma için kullanılmaz. Karşılaştırma SSE ve BSS'nin kendisiyle yapılır: $K = 2$'de SSE 10'dan 1'e düşmüş, BSS 0'dan 9'a çıkmıştır. Bu ölçülere göre iki kümeli çözüm daha iyidir.

### 8.4 Yakınlık grafiğiyle uyum ve ayrılık

Uyum ve ayrılık yakınlık grafiği (proximity graph) ile de hesaplanabilir. Uyumda bir kümedeki her elemanın diğer her elemanla uzaklığı bulunur; tek bir kümenin uyumu bu uzaklıkların toplamıdır. Ayrılıkta her elemanın başka kümelerdeki elemanlarla uzaklıklarına bakılır ve bunlar toplanır. Bu yöntem SSE yaklaşımına göre daha uzun süren, daha yavaş bir yöntemdir.

### 8.5 Siluet katsayısı

Siluet katsayısı (silhouette coefficient) çok kullanılan bir ölçüdür. Uyum ve ayrılığı tek bir formülde birleştirir; tek tek noktalar için, kümeler için ve bütün kümeleme için hesaplanabilir. Slayttaki tanım (ekrandan, 00:50:00), tek bir nokta $i$ için:

- $a$ = $i$'nin kendi kümesindeki noktalara ortalama uzaklığı.
- $b$ = $i$'nin başka bir kümedeki noktalara ortalama uzaklıklarının en küçüğü.
- Siluet katsayısı:

$$s = 1 - \frac{a}{b} \quad (a < b \text{ ise}), \qquad s = \frac{b}{a} - 1 \quad (a \ge b \text{ ise, olağan durum değil})$$

- Genellikle 0 ile 1 arasındadır; 1'e ne kadar yakınsa o kadar iyidir.

Hoca $a$'yı uyumun, $b$'yi ayrılığın yerine geçen büyüklük olarak anlattı: $a$ hesaplanırken her elemanın uzaklığı alınıp toplanır ve ortalaması alınır; $b$'de kümeler arası uzaklıklar kullanılır. Küme içi uzaklığın $b$'den küçük çıkması beklendiği için $a/b$ kullanılır. Katsayının 1'e yakın olması $a$'nın olabildiğince küçük, $b$'nin olabildiğince büyük olması demektir; bu iyi bir kümelemedir. Katsayı küçük çıkarsa küme içi benzerlik yüksek değil, kümeler de yeterince farklı değil yorumu yapılabilir; bu kümeleme yönteminden olduğu kadar verinin kendisinden de kaynaklanabilir.

> **Ders sonrası not:** Hoca bir yerde formülü "1 bölü a eksi b" diye söyledi; doğrusu $s = 1 - a/b$'dir. Ayrıca $a \ge b$ olduğunda $s = b/a - 1$ negatif ya da sıfır olur; yani katsayı $-1$ ile $1$ arasında değişebilir, "0 ile 1 arası" yalnız olağan durum içindir.

### 8.6 Benzerlik matrisi ve korelasyon

Kümeleme korelasyonla da değerlendirilebilir. İki $n \times n$ matris kurulur; satırlarda ve sütunlarda aynı noktalar (A'dan Z'ye) yer alır:

- **Yakınlık matrisi (proximity matrix):** her nokta çiftinin birbirine uzaklığı.
- **İnsidans matrisi (incidence matrix):** iki nokta aynı kümedeyse 1, farklı kümelerdeyse 0.

Sonra bu iki matrisin korelasyonu hesaplanır. Hoca slayttaki örnekte korelasyonun eksiye yakın, yaklaşık $-0{,}5$ gibi çıktığını ve buradaki kümelerin pek iyi olmadığını söyledi.
<!-- BELİRSİZ: korelasyon değerlerinin göründüğü slaytın karesi yok; "-0,5 gibi" altyazıdan alındı. -->

> **Ders sonrası not:** Hoca bir yerde farklı kümelerdeki çiftler için "iki yapıyorum" dedi; insidans matrisinde bu değer 0'dır. Hoca sonraki anlatımında da 1 ve 0 diye açıkladı. Yakınlık matrisi uzaklık içerdiği için iyi bir kümelemede korelasyonun negatif çıkması beklenir (büyük olasılıkla bu yüzden eksi değer görülür).

Asıl göstermek istediği görsel doğrulamaydı. 100 noktalık bir veride noktalar kümelere göre sıralanıp benzerlik matrisi renklendirilir. İyi kümelenmiş veride köşegen üzerinde üç belirgin blok görülür: her blok bir kümedir ve bir kümenin noktaları başka bir kümeye taşmaz. Rastgele veride ise kümeler bu kadar keskin değildir (slayttaki ifade: "Clusters in random data are not so crisp"); bloklar daha dağınıktır, aralarda boşluklar vardır (ekrandan, 00:55:00). Bu, bazı noktaların aslında başka bir kümeye ait olabileceğini ama diğer noktalara daha yakın oldukları için yanlış gruba düştüğünü gösterir.

Hoca gerçek dünyada bu kadar temiz kümelerin pek çıkmadığını, genelde dağınık noktalarla karşılaşıldığını söyledi. Ayrıca gerçek veri iki boyutlu değil çok boyutludur; iki boyutlu saçılım grafiğine bakıp "ne güzel kümelemiş" deme imkânımız yoktur. Bu matrisler, kümelemenin veriyi ne kadar iyi böldüğü hakkında en azından yorum yapma şansı verir. Bir sonraki slaytta DBSCAN ile, önceki örneğe benzer bir veride oluşan kümelerin benzerlik matrisi gösterildi; bazı noktaların kendi kümesinin ortasında kalırken bazılarının diğer kümelere doğru kaydığı görülüyordu.

## 9. Küme Sayısının Belirlenmesi

En popüler algoritmalardan k-means ve k-medoids'te kaç küme olacağı parametre olarak verilmek zorundadır. Ama doğru sayının 1, 2, 5 ya da 6 olduğunu bilmeyiz. Bazen işin analizini yapacak kişi, örneğin müşteri segmentasyonu yapan bir pazarlamacı, baştan 3 ya da 4 kümeye ihtiyacı olduğunu söyleyebilir. Söylese bile hangi $K$'de kümelerin daha iyi ayrıldığını bilmek isteriz.

### 9.1 SSE ile

$K$ değiştirilir ($K = 1, 2, 5, 10, \dots$) ve her biri için SSE'ye bakılır. SSE küme içi elemanların uzaklığını ölçtüğü için elemanlar birbirine benzedikçe küçülür. Tek küme yapıldığında en büyük değer çıkar; iki kümede biraz düşer, beş kümede daha da düşer. Slayttaki örnekte 5 ile 10 arasında hâlâ belirgin bir fark vardır, ama 10 kümeden sonra SSE pek değişmez. Grafikteki bu kırılmadan sonra daha fazla bölmek küme içi benzerliği artırmaz. Bu yüzden bu veri için 10, küme içi benzerliğin en fazla ve SSE'nin en düşük olduğu nokta olarak seçilebilir.
<!-- BELİRSİZ: SSE ve siluet grafiklerinin karesi yok; değerler altyazıdan alındı. -->

Hoca, küme sayısı seçildikten sonra her kümenin içindeki örneklere bakılarak kümelerin yorumlanması gerektiğini vurguladı. Örneğin arazi verisiyle çalışılıyorsa bir kümeye tarım alanları, birine sulak alanlar, birine orman alanları düştüğü görülebilir; bazı kümelerin iki farklı alan türünü birleştirdiği de anlaşılabilir.
<!-- BELİRSİZ: altyazıda örneğin veri türü bozuk yazılmış ("eylül müşterilerle"); büyük olasılıkla uydu ya da arazi verisi kastedildi. -->

### 9.2 Siluet katsayısı ile

SSE yalnız küme içi uzaklığı içerir. Siluet katsayısında ise $b$ üzerinden kümeler arası ayrılık da hesaba girer. $K$ değiştirilerek siluet katsayısı çizilir ve olabildiğince 1'e yakın olması istenir. Slayttaki örnekte katsayı 10 kümede en yüksek çıkmış, sonra düşmeye başlamıştır. Hoca bunu, kümeler bölündükçe kümeler arası uzaklığın ($b$) büyük olasılıkla azalmasıyla açıkladı. Bu veri için de 10 küme en iyi ayar olarak görünür.

Bu bölümle kümeleme konusu tamamlandı. Aykırı değer tespiti (outlier detection) konusunun sonraki derslerde anlatılacağı söylendi.

## Örnek Sorular

**Soru 1** (derste sözlü ve slaytta, 00:30:26; slayt karesi yok). MinPts = 3 ve Eps = 1,5 için, Öklid uzaklığı kullanarak (1,1), (1,2), (2,1), (2,2), (3,2), (4,1), (5,1) noktalarının her birinin çekirdek, sınır ya da gürültü noktası olup olmadığını bulun.
<!-- BELİRSİZ: veri kümesinin sekizinci noktası altyazıdan anlaşılamadı. -->

> **Çözüm (derste verildi):** Komşu sayıları (kendisi hariç, uzaklık $\le 1{,}5$): (1,1): 3, (1,2): 3, (2,1): 4, (2,2): 4, (3,2): 3, (4,1): 2, (5,1): 1. İlk beş nokta çekirdektir. (4,1) çekirdek değildir ama (3,2) çekirdeğinin komşuluğundadır ($\sqrt{2} \approx 1{,}41$), sınır noktasıdır. (5,1)'in tek komşusu (4,1) çekirdek olmadığı için gürültüdür. Ayrıntılı çözüm Bölüm 6'dadır.

**Soru 2** (ekrandan, 00:45:00). Tek boyutta 1, 2, 4, 5 noktaları veriliyor. $K = 1$ (merkez 3) ve $K = 2$ ($m_1 = 1{,}5$, $m_2 = 4{,}5$) için SSE ve BSS'yi hesaplayın.

> **Çözüm (derste verildi):** $K = 1$: $\text{SSE} = 10$, $\text{BSS} = 0$, toplam 10. $K = 2$: $\text{SSE} = 1$, $\text{BSS} = 9$, toplam 10. Toplam her zaman sabittir; SSE'nin düşmesi ve BSS'nin artması iki kümeli çözümün daha iyi olduğunu gösterir.

**Soru 3** (derste sözlü, 00:46:55). Örnekte iki durumun toplamı da 10 çıktı. Hangi kümeleme daha iyidir: bir küme mi, iki küme mi?

> **Çözüm:** Hoca sorunun ardından örneğin simetrik olduğunu ve fazladan bir nokta olsaydı iki kümeli çözümün açıkça daha iyi çıkacağını söyledi. Ders sonrası not olarak: $\text{BSS} + \text{SSE}$ her zaman sabit olduğu için toplam karşılaştırma ölçüsü değildir; SSE 10'dan 1'e düştüğü için iki küme daha iyidir.

## Dersin Toparlaması

Bu derste kümeleme yöntemlerinin üçüncü grubu olan yoğunluk tabanlı kümeleme DBSCAN üzerinden işlendi. DBSCAN, Eps yarıçapı ve MinPts parametreleriyle noktaları çekirdek, sınır ve gürültü olarak ayırır; gürültüyü atar, çekirdek noktaları birbirine bağlayarak kümeleri büyütür ve sınır noktalarını yakın oldukları kümeye ekler. Keyfi şekilli kümeleri bulabilmesi, gürültüye dayanıklı olması ve küme sayısını kendisinin belirlemesi güçlü yanları; farklı yoğunluklardaki kümeleri tek parametre çiftiyle ayıramaması zayıf yanıdır. Parametreler $k$. en yakın komşu uzaklık grafiğindeki kırılmadan seçilir. Ardından k-NN grafiğine dayanan, hiyerarşik bir grafik tabanlı kümeleme yönteminin mantığı kısaca anlatıldı.

Dersin ikinci yarısında kümeleme kalitesinin dış, iç ve göreli ölçülerle nasıl değerlendirileceği görüldü. Uyum SSE ile, ayrılık BSS ile ölçülür; siluet katsayısı ikisini tek ölçüde birleştirir; benzerlik matrisi ve korelasyon da kümelemenin görsel ve sayısal doğrulanmasını sağlar. Son olarak küme sayısının SSE ve siluet katsayısı grafiklerinden nasıl seçileceği anlatıldı. Kümeleme konusu böylece tamamlandı; sıradaki konu aykırı değer tespitidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
