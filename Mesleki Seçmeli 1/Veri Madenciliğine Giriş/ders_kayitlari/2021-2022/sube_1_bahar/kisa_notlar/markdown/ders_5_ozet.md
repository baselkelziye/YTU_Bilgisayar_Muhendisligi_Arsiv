# Ders 5 Çalışma Özeti

## Genel Konular

- Kümeleme (cluster) analizine giriş
  - Kümeleme, gözetimsiz (unsupervised) öğrenmenin en önemli analiz türlerinden biridir. Gözetimsiz tarafta anomali tespiti ve özellik çıkarımı gibi yaklaşımlar da vardır.
  - Slayttaki tanım: bir gruptaki nesnelerin birbirine benzer (ilişkili), diğer gruplardaki nesnelerden ise farklı (ilişkisiz) olduğu nesne gruplarını bulmak (ekrandan, 00:15:00).
  - Kullanım alanları: pazar (müşteri) segmentasyonu, reklam için hedef kitle belirleme, biyolojide benzer genlerin ya da proteinlerin gruplanması, sosyal medya analizi.
- Kümelemenin iki amaç fonksiyonu
  - Küme içi uzaklıkları en aza indirmek (küme içi benzerliği artırmak).
  - Kümeler arası uzaklıkları en büyük yapmak (kümeleri birbirinden olabildiğince farklı kılmak).
  - Benzerlik ile uzaklık ters orantılıdır: uzaklık arttıkça benzerlik azalır.
- Küme kavramının belirsizliği
  - Slayttaki "How many clusters?" örneğinde 20 nokta 2, 4 ya da 6 küme olarak görülebilir; her nokta ayrı sayılırsa 20 küme de denebilir (ekrandan, 00:20:00).
  - Küme sayısı, neyi kümelemek istediğinize ve hangi uzaklığı "aynı küme" saydığınıza bağlıdır. Kümelemede kesinlik değil, gerçeğe yaklaşım vardır.
- Kümeleme algoritmalarının iki ana yaklaşımı (ekrandan, 00:25:00)
  - Bölmeli kümeleme (partitional clustering): her nokta yalnız bir kümeye aittir. K-means ve türevleri bu gruptadır. DBSCAN da yoğunluk temelli bir bölmeli yöntem olarak anılır.
  - Hiyerarşik kümeleme (hierarchical clustering): iç içe kümeler oluşur, bir nokta iç içe birden çok kümeye ait olabilir. Aşağıdan yukarı (agglomerative, bottom-up) ve yukarıdan aşağı (top-down, divisive) olmak üzere iki biçimi vardır.
- K-means algoritması
  - İki girdi gerekir: bir uzaklık ölçütü (Öklid, Manhattan, kosinüs vb.) ve küme sayısı $k$. $k$ algoritmaya dışarıdan parametre olarak verilir; kullanıcının bu sayıyı bildiği varsayılır.
  - Her nokta çok boyutlu bir vektördür (örneğin bir kişi için yaş, boy, başarı düzeyi gibi öznitelikler) (ekrandan, 00:30:00).
  - Adımlar: $k$ merkez (centroid) rastgele seçilir; her nokta en yakın merkezin kümesine atanır ($P_i \leftarrow \min d(x, C_j)$) (ekrandan, 00:35:00); merkezler kendi kümelerinin ortalamasına kaydırılır; atamalar değişmeyene (yakınsayana, convergence) kadar tekrarlanır.
  - Tek boyutlu örnek: 9 nokta (2, 3, 4, 10, 11, 12, 20, 25, 30), $k=2$, başlangıç merkezleri 2 ve 4. Merkezler beşinci iterasyonda 7 ve 25'te sabitlenir; altı nokta birinci, üç nokta ikinci kümede kalır.
- K-means'in sorunları (ekrandan, 00:40:00)
  - Başlangıç merkezleri nasıl seçilecek, $k$ nasıl seçilecek, aykırı değerler nasıl ele alınacak; kümelerin şekil, yoğunluk ve büyüklük farkları.
  - Başlangıç merkezlerinin önemi: aynı veride farklı başlangıçlar, optimal ya da optimal olmayan (suboptimal) sonuçlara götürebilir (ekrandan, 00:45:00 ve 00:50:00).
- Başlangıç merkezi sorununa çözümler
  - Algoritmayı çok kez çalıştırıp uygun sonucu seçmek ya da sonuçların ortalamasını kullanmak.
  - Merkezleri birbirinden olabildiğince uzak seçmek (öğrenci önerileri: birini rastgele seçip diğerlerini ona en uzak noktalardan seçmek; bir eksende en uç noktadan başlamak).
  - Bir örneklem üzerinde hiyerarşik kümeleme yapıp onun merkezlerini başlangıç olarak kullanmak.
  - $k$'dan fazla merkez seçip içlerinden birbirine en uzak olan $k$ tanesini almak.
  - Son işleme (post-processing): sonuca bakıp merkezleri elle yönlendirmek.
  - Bisecting k-means: $k$ yerine küme içi en büyük uzaklık için bir eşik verilir (tahtada "size ≤ 5") ve eşiği aşan kümeler bölünmeye devam eder (ekrandan, 00:55:00 ve 01:00:00).
- Hiyerarşik kümeleme
  - Slayt: hiyerarşik bir ağaç olarak düzenlenmiş iç içe kümeler üretir; birleşme ya da bölünme sırasını kaydeden ağaç benzeri bir diyagramla, dendrogramla gösterilebilir (ekrandan, 01:20:00).
  - $k$ verilmesi gerekmez. Agglomerative yöntemde her nokta başta ayrı bir kümedir; yakınlık (proximity) matrisinde en küçük uzaklıklı iki küme birleştirilir, matris güncellenir ve tek küme kalana kadar sürer.
  - Dendrogram farklı yüksekliklerden kesilerek farklı sayıda küme elde edilir.
- Kümeler arası uzaklık (bağlantı) ölçütleri
  - Minimum (en yakın iki nokta), maksimum (en uzak iki nokta), grup ortalaması (bütün nokta çiftlerinin ortalama ya da toplam uzaklığı), merkezler arası uzaklık ve Ward yöntemi (ekrandan, 01:40:00).
  - Ward yöntemi: iki küme birleştirildiğinde hata kareleri toplamının (SSE) ne kadar arttığına bakar. Artış büyükse kümeler uzaktır (benzerlik düşüktür).
- Hiyerarşik kümelemenin sorunları (ekrandan, 01:45:00)
  - Zaman ve bellek karmaşıklığı yüksektir; verilen bir birleştirme kararı geri alınamaz; doğrudan bir amaç fonksiyonu en aza indirilmez; gürültüye ve aykırı değerlere duyarlılık, farklı büyüklükteki kümeler ve büyük kümeleri bölme eğilimi; dendrogramın nereden kesileceğine karar vermek zordur.
- DBSCAN (yoğunluk temelli kümeleme)
  - K-means ve hiyerarşik kümeleme dışbükey (konveks) şekilleri bulabilir, içbükey (konkav) şekilleri bulamaz. DBSCAN bu soruna çözüm olarak yoğunluğa dayanır.
  - İki parametre: Eps (çember yarıçapı) ve MinPts (bu yarıçap içinde bulunması gereken en az nokta sayısı) (ekrandan, 01:55:00).
  - Noktalar üçe ayrılır: çekirdek (core) nokta, sınır (border) nokta ve gürültü (noise) noktası. Gürültü kümelemeye dahil edilmez.
  - Eps uzaklığındaki iki çekirdek nokta arasına kenar konur; aralarında kenarlardan oluşan bir yol olan noktalar yoğunluk bağlantılıdır (density-connected) ve aynı kümeye aittir (ekrandan, 02:00:00). Sınır noktalar en yakın çekirdek noktanın kümesine atanır.
  - Eps ve MinPts seçimi: her noktanın $k$. en yakın komşusuna uzaklığı sıralanır; eğrinin dramatik biçimde yükseldiği yer Eps için adaydır.
  - DBSCAN'in zayıf olduğu durumlar: parametrelere duyarlılık, değişen yoğunluklar ve yüksek boyutlu veri (ekrandan, 02:15:00).
- K-means için $k$ seçimi: dirsek (elbow) yöntemi
  - $k$ arttıkça SSE azalır; $k=N$ olduğunda SSE sıfırdır ama bu durumda kümelemenin anlamı kalmaz. Eğrinin hızlı düşüşten yataya geçtiği dirsek noktası uygun $k$ adayıdır (ekrandan, 02:20:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Küme tanımı muğlaktır
  - Aynı veri için 2, 4 ya da 6 küme demek doğru olabilir. Kümeleme sonucu, sizin küme tanımınıza ve kullanım amacınıza göre şekillenir.
- K-means'te başlangıç merkezlerinin seçimi sonucu değiştirir
  - Aynı noktalardan farklı başlangıçlarla optimal olmayan bir kümeleme elde edilebilir. Hoca bunu "ciddi bir problem" olarak niteledi.
- Bisecting k-means sorunu yalnız taşır
  - $k$'yı tahmin etme sorunu bu kez uzaklık eşiğini tahmin etme sorununa dönüşür. Yöntem küme içi yakınlığı garanti eder, kümeler arası uzaklığı garanti etmez ve tek elemanlı küçük kümeler oluşabilir.
- Hiyerarşik kümeleme k-means'ten çok daha yavaştır
  - Her noktanın her noktaya uzaklığını tutan yakınlık matrisi hem zaman hem bellek açısından pahalıdır; her hiyerarşi adımında güncellenir.
- Alt seviyede yapılan yanlış bir birleştirme sonradan düzeltilemez
  - Üst seviyedeki bütün birleşmeler bu birleşmenin üzerine kurulur.
- Ward yöntemi algoritmalarda en sık kullanılan bağlantı ölçütüdür
  - Daha esnek ve genellenebilirdir; birçok nokta hesaba katıldığı için gürültü ve aykırı değerlere daha dayanıklıdır.
- K-means ve hiyerarşik kümeleme konkav yapıları kümeleyemez
  - Öklid uzaklığı merkez etrafında çember (ya da elips) biçimli kümeler üretir. DBSCAN bu tür şekilleri kolayca bulur.
- Eps veri yoğunluğuna göre seçilir
  - Veri çok yoğunsa Eps küçük olmalıdır; büyük seçilirse her nokta her noktaya erişir ve tek küme oluşur. Veri seyrekse Eps büyütülmelidir; aksi halde her nokta ayrı küme ya da gürültü olur.

## Kısa Tekrar Notları

- Kümeleme gözetimsizdir; amaç küme içi uzaklığı en aza, kümeler arası uzaklığı en büyüğe çekmektir.
- Bölmeli kümelemede her nokta tek kümeye, hiyerarşik kümelemede iç içe birden çok kümeye aittir.
- K-means: $k$ ve uzaklık ölçütü gerekir; atama ve merkez güncelleme yakınsayana kadar tekrarlanır.
- 1B örnek (2, 3, 4, 10, 11, 12, 20, 25, 30; başlangıç 2 ve 4): merkezler 2,5/16 → 3/18 → 4,75/19,6 → 7/25 ve sabit.
- K-means sorunları: başlangıç merkezleri, $k$ seçimi, aykırı değerler, farklı şekil/yoğunluk/büyüklük.
- Başlangıç için: çok kez çalıştırma, birbirine uzak merkezler, örneklem üzerinde hiyerarşik kümeleme, fazla merkez seçip ayıklama, son işleme, bisecting k-means.
- Agglomerative: yakınlık matrisi, en küçük uzaklıklı iki kümeyi birleştir, matrisi güncelle, tek küme kalana kadar sürdür. Dendrogram kesilerek istenen sayıda küme alınır.
- Bağlantı ölçütleri: min, max, grup ortalaması, merkezler arası uzaklık, Ward (birleşmede SSE artışı).
- Hiyerarşik kümelemenin sorunları: yüksek zaman/bellek maliyeti, geri alınamayan birleşmeler, doğrudan amaç fonksiyonu yok, gürültü duyarlılığı, kesme noktası seçimi.
- DBSCAN: Eps ve MinPts; çekirdek, sınır, gürültü; yoğunluk bağlantılı noktalar aynı kümede; konkav şekilleri bulur; değişen yoğunlukta ve yüksek boyutta zayıftır.
- Eps seçimi: $k$. en yakın komşu uzaklıkları sıralanır, ani yükseliş noktası aday Eps'tir.
- Dirsek yöntemi: SSE–$k$ grafiğinde eğimin yataya döndüğü nokta uygun $k$ adayıdır.

## Detaylı Açıklamalar

- Kümeleme analizi, etiket olmadan verideki doğal grupları bulmaya çalışır. Gözetimsiz bir yöntem olduğu için küme sayısı hakkında standart ve kesin bir çıkarım her zaman yapılamaz. Slayttaki 20 noktalık örnekte bazıları 2, bazıları 6, hoca ise 4 küme görmeyi bekledi; üçü de savunulabilir. Bu belirsizlik, kümelemede neyin "yakın" sayılacağına karar vermenin kullanıcıya kaldığını gösterir. Bir kümelemenin iyi olması iki şeye bağlıdır: küme içindeki noktalar birbirine yakın olmalı, farklı kümeler ise birbirinden uzak olmalı.
- K-means'te her nokta, örneğin bir öğrenci için yaş ve boy gibi değerlerden oluşan çok boyutlu bir vektördür. Algoritma önce $k$ merkezi rastgele yerleştirir. Her noktanın her merkeze uzaklığı hesaplanır ve nokta en yakın merkezin kümesine atanır. İlk atamadan sonra merkezler kendi kümelerinin ortasında olmadığı için kümenin ortalamasına kaydırılır. Atama ve kaydırma, kümelerin üyeleri değişmeyene kadar sürer; bu duruma yakınsama denir.
- Tek boyutlu örnekte noktalar 2, 3, 4, 10, 11, 12, 20, 25 ve 30'dur; başlangıç merkezleri 2 ve 4'tür. İlk atamada 2 ve 3 birinci kümeye gider (3, iki merkeze eşit uzaklıktadır ve birinci kümeye atanır), geri kalanlar ikinci kümeye gider. Yeni merkezler 2,5 ve $112/7 = 16$ olur. İkinci turda 2, 3, 4 birinci kümede kalır, 10 artık 16'ya daha yakındır; merkezler 3 ve 18 olur. Üçüncü turda 10 birinci kümeye geçer (merkezler 4,75 ve 19,6), dördüncü turda 11 ve 12 de geçer (merkezler 7 ve 25). Beşinci turda hiçbir atama değişmez. Hesap python ile kontrol edildi.
  <!-- BELİRSİZ: Bu örneğin slaytı 5 dakikalık karelere denk gelmedi; değerler altyazıdan alındı ve python ile tutarlılığı doğrulandı. -->
- Başlangıç merkezlerinin önemi slaytta iki senaryoyla gösterildi. Birincisinde merkezler üç doğal kümeye dağılmış başlar ve iterasyonlar sonunda optimal üç küme bulunur. İkincisinde iki merkez üstteki büyük öbekte, biri aşağıdaki iki öbeğin arasında başlar; beşinci iterasyonda hareket durur ama üstteki öbek ikiye bölünmüş, alttaki iki öbek tek küme olmuştur. Bu, k-means'in yerel bir çözümde takılabileceğini gösterir.
- Bisecting k-means anlatımında hoca küme sayısı yerine "küme içi en büyük uzaklık 5'i geçmesin" gibi bir eşik verdi. Önce birbirine en uzak iki nokta başlangıç merkezi olarak alınır ve normal k-means ile iki küme bulunur. Sonra her küme içindeki en büyük uzaklık eşikle karşılaştırılır; eşiği aşan küme yeniden ikiye bölünür. Tahtadaki örnekte bu işlem 11 kümeyle sonlandı (ekrandan, 01:00:00). Bir öğrenci her nokta çiftinin uzaklığını hesaplamanın maliyetini sordu; hoca bunun yalnız bir kez yapıldığını, boyutlardaki uç değerlere bakan sezgisel yollarla kısaltılabileceğini söyledi.
- Agglomerative hiyerarşik kümelemede tahtada beş nokta ($P_1 \ldots P_5$) için köşegeni sıfır, simetrik bir yakınlık matrisi kuruldu (ekrandan, 01:25:00). Her adımda matristeki en küçük uzaklık bulunur, o iki küme birleştirilir ve birleşik küme yeni bir nokta (orta noktası) gibi ele alınarak matris bir boyut küçülür. Tahtadaki dendrogramda önce $P_2$ ile $P_3$, sonra $P_4$ ile $P_5$, sonra $P_1$ ile $\{P_2,P_3\}$ birleşti ve en sonda tek küme kaldı (ekrandan, 01:30:00). Dendrogram en altta kesilirse 5, bir üstte kesilirse 4 küme görülür.
- Kümeler arası uzaklık için en yakın iki nokta (minimum) kullanılırsa tek bir aykırı nokta karar değiştirebilir; en uzak iki nokta (maksimum) da benzer sorun taşır. Merkezler arası uzaklık ve bütün nokta çiftlerinin ortalaması diğer seçeneklerdir. Ward yöntemi, iki küme birleştirildiğinde toplam hata kareleri toplamının ne kadar arttığına bakar; artış küçükse kümeler benzerdir.
- DBSCAN'de bir noktanın Eps yarıçaplı çemberinde en az MinPts nokta varsa o nokta çekirdek noktadır. Kendisi çekirdek olmayan ama bir çekirdek noktanın çemberinde kalan nokta sınır noktadır. İkisi de olmayan nokta gürültüdür. Algoritma gürültüleri çıkarır, henüz kümesi olmayan bir çekirdek noktadan başlayıp erişebildiği bütün çekirdek noktaları aynı kümeye toplar, sonra kalan çekirdek noktalar için yeniden başlar. En sonda sınır noktalar en yakın çekirdek noktanın kümesine atanır.
- DBSCAN aynı Eps ve MinPts değerlerini bütün veri için kullandığından yoğunluğu farklı bölgeler içeren veride iyi çalışmaz. Slayttaki örnekte MinPts=4 iken Eps=9,75 ve Eps=9,92 çok farklı kümelemeler verir (ekrandan, 02:15:00).
- Dirsek yönteminde her $k$ için $SSE = \sum_i \sum_{x \in C_i} d(x, c_i)^2$ hesaplanır. $k=1$'de SSE çok yüksektir, $k=2$'de dramatik biçimde düşer, sonra azalan hızla düşmeye devam eder. Eğrinin yataylaştığı dirsek noktası uygun $k$ adayıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
