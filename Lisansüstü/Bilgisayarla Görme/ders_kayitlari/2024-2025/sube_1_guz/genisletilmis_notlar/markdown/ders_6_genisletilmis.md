# Ders 6 Genişletilmiş Notu: Öğrenci Makale Sunumları: Highway Ağları, LSTM Görselleştirme ve CNN Açıklanabilirlik Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Highway Networks
- 3. RNN ve LSTM'lerin Görselleştirilmesi
- 4. CAM: Ayırt Edici Yerelleştirme için Derin Öznitelikler
- 5. Global Average Pooling Tartışması
- 6. DeepLIFT
- 7. Ablation-CAM
- 8. Yöntemlerin Matematiği Üzerine
- 9. TensorBoard ile Eğitimi İzleme
- 10. DP-SGD'de Gradyan Kırpma
- 11. Score-CAM
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders tamamen öğrencilerin makale sunumlarıyla geçti. Her sunuma yaklaşık on dakika ayrıldı. Sunumların çoğu derin ağların eğitilmesi ve özellikle CNN kararlarının açıklanması (explainability) üzerineydi. Hoca her sunumdan sonra makaleyi kendi ekranında açtı, şekil altyazılarını ve kritik paragrafları okudu, sunum yapan öğrenciye sorular sordu. Bu yüzden notta hem sunumların içeriği hem de hocanın makale üzerinden yaptığı açıklamalar yer alıyor.

## 2. Highway Networks

### 2.1 Problem

İlk sunum 2015 tarihli "Highway Networks" makalesiydi. Derin ağlardaki ilerlemenin önemli bir kısmı ağ derinliğinden gelmiştir; sunumda yalnız derinliği artırarak ImageNet başarımının belirgin biçimde yükseldiği hatırlatıldı. Ancak katman sayısı arttıkça optimizasyon zorlaşır: gradyan katmanlar boyunca geriye aktarılırken sönümlenir (vanishing gradient). Bu sorunu çözmek için daha önce yeni ağırlık başlatma yöntemleri (Glorot başlatması gibi) ya da eğitimi aşamalara bölme gibi yaklaşımlar denenmişti.

### 2.2 Geçit mekanizması

Makale, LSTM'deki öğrenilebilir geçit fikrini ileri beslemeli ağlara taşır. Geçitler hangi bilginin değişmeden ileriye aktarılacağını, hangisinin dönüştürüleceğini seçer; böylece bilginin katmanlarda zayıflamadan aktığı yollar, yani "bilgi otoyolları" (information highways) oluşur.

Sıradan bir katman $y = H(x, W_H)$ biçimindedir; $H$ genelde bir afin dönüşüm ve onu izleyen doğrusal olmayan bir aktivasyondur. Highway katmanında iki doğrusal olmayan dönüşüm daha tanımlanır (ekrandan, 00:25:00):

$$y = H(x, W_H)\cdot T(x, W_T) + x \cdot C(x, W_C)$$

Burada $T$ dönüşüm (transform) geçidi, $C$ taşıma (carry) geçididir. Makalede sadelik için $C = 1 - T$ alınır:

$$y = H(x, W_H)\cdot T(x, W_T) + x\cdot\big(1 - T(x, W_T)\big)$$

Sunumdaki anlatımla dönüşüm geçidi 0 ile 1 arasında bir değer verir: 0 ise girdi hiç dönüştürülmez, olduğu gibi taşınır; 1 ise tamamen dönüştürülür. Taşıma geçidi bu değerin tamamlayıcısıdır, iki geçit birbirini tamamlar ve katmanın çıktısı bu karışım oranıyla oluşur.

Dönüşüm geçidi $T(x) = \sigma(W_T^{T}x + b_T)$ olarak tanımlanır (ekrandan, 00:25:00). Bias $b_T$ negatif bir değerle (ör. $-1$, $-3$) başlatılır; böylece ağ eğitimin başında taşıma davranışına yönelir. Bu, LSTM'lerde kullanılan başlatma fikrine benzer.

Formülün çalışması için $x$, $y$, $H$ ve $T$'nin boyutları aynı olmalıdır. Boyut değiştirmek gerekiyorsa sıfır dolgu (zero padding), alt örnekleme ya da boyutu değiştiren sıradan bir katman kullanılabilir. Konvolüsyonel highway katmanlarında da aynı fikir, öznitelik haritalarının girdiyle aynı boyutta kalmasını sağlayan sıfır dolguyla uygulanır.

### 2.3 Optimizasyon deneyleri

Deneylerde 10, 20, 50 ve 100 katmanlı sıradan (plain, FitNet tarzı) ağlarla highway ağları MNIST üzerinde karşılaştırılmış. Highway ağlarında katman başına 50, sıradan ağlarda 71 birim kullanılmış (ekrandan, 00:15:00). Grafiklerde y ekseni logaritmik ölçekte ortalama çapraz entropi hatası, x ekseni epoch sayısıdır. 10 katmanda sıradan ağ biraz daha düşük hataya inerken, 20 ve daha fazla katmanda highway ağları açık biçimde daha iyidir; sıradan ağın hatası derinlik arttıkça yükselir, highway ağının hatası 100 katmanda bile düşük kalır. Sunumda ayrıca 19 katmanlı bir highway ağının belirgin biçimde daha başarılı olduğu, daha ince ve daha derin highway ağlarının çok daha az parametreyle kurulabildiği tablolarla gösterildi.

### 2.4 İç yapının görselleştirilmesi

Hoca bu kısımda makalenin ikinci şeklini açıp şekil altyazısını okudu (ekrandan, 00:20:00). Şekil, MNIST (üst satır) ve CIFAR-100 (alt satır) üzerinde eğitilmiş, 50 gizli katmanlı en iyi highway ağlarını gösterir. İlk gizli katman temsil boyutunu 50'ye çeviren sıradan bir katmandır; kalan 49 highway katmanının her biri y ekseninde bir satırdır ve her satır x ekseninde 50 bloktan oluşur.

**Soru:** Blok nedir? **Cevap:** Her blok bir gizli birim, yani bir nörondur.

Sütunlar şunları gösterir:

- 1. sütun: dönüşüm geçidi bias'ları (MNIST'te $-2$, CIFAR-100'de $-4$ ile başlatılmış).
- 2. sütun: 10.000 eğitim örneği üzerinden dönüşüm geçidinin ortalama çıktısı.
- 3. sütun: tek bir rastgele eğitim örneği için dönüşüm geçidi çıktıları.
- 4. sütun: aynı örnek için blok çıktıları.

Renk ilgili değeri gösterir. Hoca bias renk ölçeğinde değerlerin yaklaşık $-2,8$ ile $-6$ arasında olduğunu, renk geçişinin hangi yönde büyüklüğe karşılık geldiğini tartıştı. Sunumdaki yoruma göre geçit çıktılarının çoğu küçüktür; bu yüzden bilgi birçok katmanda değişmeden ilerler ve ağın sonuna kadar taşınabilir. Yazarların "otoyol" benzetmesi bu görüntüden gelir.

### 2.5 Neden işe yarıyor?

Hoca $T$ ve $C$'nin eklenmesinin neden böyle bir etki yarattığını sordu. Tartışmada varılan sonuç, ikinci terimin ($x\cdot C$) girişi doğrudan çıkışa bağlayan bir yol açtığıdır. Bu yol sayesinde hem ileri yönde bilgi hem geri yönde gradyan, katmanın doğrusal olmayan dönüşümünden geçmek zorunda kalmadan akabilir. Bir öğrenci bunun ResNet'e benzer bir fikir olduğunu, ancak atlamalı bağlantı yerine geçitli bir yapının katman içinde kurulduğunu belirtti; hoca makalenin 2015 tarihli olduğunu teyit etti.

Sonuç olarak highway ağları özel eğitim teknikleri gerektirmeden çok derin ağların eğitilmesini sağlar, daha az parametreyle geleneksel ağlardan daha iyi sonuç verir.

## 3. RNN ve LSTM'lerin Görselleştirilmesi

### 3.1 Amaç ve arka plan

İkinci sunum, tekrarlayan sinir ağlarının (RNN) ve LSTM'lerin yorumlanabilir bir test ortamında incelendiği, uzun vadeli bağımlılıkları nasıl yakaladıklarının görselleştirildiği 2016 tarihli bir makaleydi. Makale, gerçek dünya verisinde bu modellerin tahminlerini ve öğrendikleri temsilleri deneysel olarak inceleyen ilk çalışmalardan biri olarak sunuldu.

Sunumda önce RNN'in temel yapısı ve gradyanın zaman adımları boyunca sönümlenmesi hatırlatıldı; LSTM bu sorun nedeniyle ortaya çıkmıştır. LSTM, kapılarla kontrol edilen bir hücre durumu (cell state) üzerinden bilgiyi doğrudan aktarır. Kapılar sigmoid ve tanh fonksiyonlarıyla doğrusal olmayan bir temsil üretirken, hücre durumundaki bilgi toplama işlemiyle doğrusal olarak taşınır; gradyanın kaybolmamasını sağlayan budur (ekrandan, 00:30:00).

- **Unutma kapısı ($f_t$):** uzun vadeli hafızadaki hangi bilginin korunacağını, hangisinin unutulacağını belirler.
- **Girdi kapısı ($i_t$):** yeni bilginin uzun vadeli hafızaya nasıl ekleneceğini belirler.
- **Çıkış kapısı ($o_t$):** kısa vadeli hafızayı ($h_t$), yani bir sonraki zaman adımına hangi bilginin aktarılacağını kontrol eder.

### 3.2 Veri setleri ve modeller

İki veri seti kullanılmış: Tolstoy'un Savaş ve Barış romanı (WP) ve Linux çekirdek kodlarının birleştirilmesiyle oluşturulan veri seti (LK). Programlama dili içeriği nedeniyle LK daha fazla yapısal bağımlılık içerir. Karakter dağarcığı WP için 87, LK için 101'dir (ekrandan, 00:30:00).

LSTM, RNN ve GRU modelleri 1, 2 ve 3 katmanla, 64, 128, 256 ve 512 gizli durum boyutuyla eğitilmiş; başarım test seti çapraz entropi kaybıyla ölçülmüş. Ekrandaki tablonun bir kısmı (WP veri seti, ekrandan, 00:30:00):

| Boyut | LSTM-1 | LSTM-2 | LSTM-3 | RNN-1 | RNN-2 | RNN-3 | GRU-1 | GRU-2 | GRU-3 |
|---|---|---|---|---|---|---|---|---|---|
| 64 | 1.449 | 1.442 | 1.540 | 1.446 | 1.401 | 1.396 | 1.398 | 1.373 | 1.472 |
| 128 | 1.277 | 1.227 | 1.279 | 1.417 | 1.286 | 1.277 | 1.230 | 1.226 | 1.253 |
| 256 | 1.189 | 1.137 | 1.141 | 1.342 | 1.256 | 1.239 | 1.198 | 1.164 | 1.138 |
| 512 | 1.161 | 1.092 | 1.082 | - | - | - | 1.170 | 1.201 | 1.077 |

En iyi sonuçlar 2 ve 3 katmanlı LSTM ve GRU modelleriyle alınmıştır. Genel olarak iki ya da daha fazla katmanlı modeller daha iyidir; LSTM ve GRU uzun vadeli bağımlılıkları daha iyi yakaladığı için RNN'e göre belirgin bir üstünlük sağlar. Slaytta WP'de en iyi değerin 3 katmanlı, 512 boyutlu LSTM ile 1.082 olduğu yazıyordu; aynı tabloda 3 katmanlı 512 boyutlu GRU'nun değeri 1.077'dir.

> **Ders sonrası not:** Slayttaki "WP'de en iyi performans 3 katmanlı LSTM ile 1.082" ifadesi tablonun yalnız LSTM sütunları için doğrudur; tablodaki en küçük WP değeri 3 katmanlı, 512 boyutlu GRU'nun 1.077'sidir.

Tahminlerin t-SNE ile görselleştirilmesinde, karakterlere atanan olasılıklara göre LSTM ve GRU modelleri birbirine benzer tahminler yaparken RNN modelleri ayrı bir küme oluşturmuştur.

### 3.3 Yorumlanabilir hücreler

Hücre aktivasyonları incelendiğinde bazı hücrelerin açıkça anlaşılabilir görevler üstlendiği görülmüş:

- Bir hücre satır uzunluğu sayacı gibi çalışır. Yaklaşık 100. karakterden sonra aktivasyonu azalır; satır sonuna doğru bağlam kopmaya başlar.
- Bir hücre tırnak işaretlerinin içini izler. Tırnağın kapanmasını beklediği için 100 karakteri aşan bağımlılıkları da tutabilir.
- Bir hücre `if` ifadelerinin gövdesini izler; bu bölgelerde aktivasyonu yüksek kalır.
- Bazı hücrelerin davranışı ise kolayca açıklanamaz.

**Soru:** Mavi renk gradyanın gücünü mü gösteriyor? **Cevap:** Öğrenciye göre renk, bilginin bir sonraki adıma taşınmasıyla ilgili aktivasyonu gösterir; en belirgin örnek, satır sonuna doğru kademeli azalan aktivasyondur.

<!-- BELİRSİZ: Öğrenci renk ölçeğini "gradyan aktivasyonu / unutma kapısı aktivasyonu" diye anlattı; makaledeki şekillerde renklerin hücre aktivasyonunu ($\tanh(c)$) gösterdiği büyük olasılıkla doğrudur, karede doğrulanamadı. -->

### 3.4 Kapı doygunluğu grafikleri

Bu grafik oturumun en çok tartışılan şekli oldu (ekrandan, 00:35:00). Unutma, girdi ve çıkış kapıları için ayrı panellerde her daire bir kapıyı (bir hücrenin o kapısını) gösterir; yeşil birinci katman, mavi ikinci katman, kırmızı üçüncü katmandır. x ekseni kapının zamanın ne kadarında sağa doygun, y ekseni ne kadarında sola doygun olduğunu gösterir.

Hoca makaleden tanımı okudu: bir kapının aktivasyonu 0.1'den küçükse sola doygun (left saturated), 0.9'dan büyükse sağa doygun (right saturated) sayılır; her kapı için bu durumlarda geçen zamanın oranı hesaplanıp çizilir.

Slayttaki yorumlar:

- Unutma kapısında yüksek sol doygunluk, modelin bellekteki bilgiyi büyük ölçüde unutma eğiliminde olduğunu gösterir.
- Dikkat çekici bulgu, sağa doymuş unutma kapılarının sayısıdır. Bunlar değerlerini çok uzun süre hatırlayan hücrelere karşılık gelir. Yani hücrelerin çoğu yalnız ileri beslemeli değil, entegratör gibi çalışır.
- Girdi kapısında yüksek sol doygunluk, yeni bilginin belleğe eklenmesinin büyük ölçüde engellendiğini gösterir.
- Çıkış kapısında yüksek sol doygunluk, hücre belleğindeki bilginin o anda görünür yapılmadığını gösterir.
- Birinci katmanın kapıları orijine yakın kümelenir; katman arttıkça sağa doygun unutma kapıları artar, yani bağlam üst katmanlarda daha uzun korunur.

Hoca öğrenciden grafiği LSTM yapısı üzerinden, kapıların matematiğiyle anlatmasını beklediğini belirtti.

### 3.5 N-gram ile karşılaştırma ve hata analizi

Karakter başına doğru tahmin olasılıklarında LSTM özel karakterlerde (parantez, tırnak gibi yapısal öğeler) daha başarılıdır. 20-gram modelinin bağlamı en fazla 20 karakterdir; bu yüzden 20 karakterden daha uzakta açılmış bir süslü parantezin kapanışını yakalayamaz ve başarımı düşük bir değerde sabitlenir. LSTM ise uzak mesafelerde başarısını korur.

Hata analizinde hatalar kategorilere ayrılmıştır (ekrandan, 00:40:00):

- **n-gram hataları (1-gram'dan 5-gram'a):** son birkaç karaktere bakan bir n-gram modelinin düzeltebileceği hatalar.
- **Dinamik uzun bellek (up to 500 memory):** daha önce geçmiş bir dizinin tekrarında yapılan, o önceki geçişi hatırlayarak düzeltilebilecek hatalar.
- **Seyrek kelimeler:** eğitimde 3'ten az örneği olan kelimelerdeki hatalar.
- **Boşluk ya da tırnaktan sonra, yeni satırdan sonra:** yeni bir kelimenin ilk karakterindeki hatalar; bir kelimenin ilk harfini tahmin etmek geri kalanını tahmin etmekten zordur.
- **Noktalama hataları** ve kalan "boost" kategorisi.

Slayta göre toplam 330.000 test karakterinde 184.000 hata (yüzde 56) yapılmış; küçük modellerde ekstra 44.000 hatanın %81'i n-gram hatasıdır (ekrandan, 00:40:00). Bu, küçük modellerin yerel bağımlılıklardan bile yeterince yararlanamadığını gösterir. Modeller büyüdükçe n-gram hatalarının azalması, LSTM'lerin n-gram ile düzeltilebilecek kısa süreli bağımlılıkları da küçük boyutlarda tam modelleyemediğini gösterir.

<!-- BELİRSİZ: "184.000 hata (yüzde 56)" oranı 184/330 ≈ 0.558 ile tutarlı; ancak bu sayıların hangi modele ait olduğu karede tam okunamadı. -->

## 4. CAM: Ayırt Edici Yerelleştirme için Derin Öznitelikler

### 4.1 Makalenin konusu

Üçüncü sunum, 2016 tarihli "Learning Deep Features for Discriminative Localization" makalesiydi. Makale, sınıflandırma için eğitilmiş bir CNN'in nesne yerelleştirme yeteneğini ortaya çıkarmaya ve görselleştirmeye odaklanır (ekrandan, 00:50:00).

Bu bir zayıf denetimli nesne yerelleştirme problemidir.

**Soru:** Zayıf denetimli ne demek? **Cevap:** Model, nesnenin tam konum bilgisi olmadan, yani sınırlayıcı kutu (bounding box) anotasyonu olmadan, yalnız sınıf etiketi gibi sınırlı bir denetimle eğitilir; buna rağmen görüntüdeki nesnenin yerini bulabilir. Eksiklik eğitim verisindedir.

Örnek şekilde "diş fırçalama" sınıfı için fırçanın ve ağzın, "ağaç kesme" sınıfı için testerenin bulunduğu bölge vurgulanır (ekrandan, 00:50:00).

### 4.2 Yöntem

Makale Network in Network çalışmasından ve GoogLeNet'ten esinlenen bir mimari kullanır. Ağ büyük ölçüde konvolüsyon katmanlarından oluşur. Son konvolüsyon katmanından sonra Global Average Pooling (GAP) uygulanır, elde edilen vektör tek bir tam bağlantılı katmanla sınıf skorlarına bağlanır ve softmax uygulanır. Bu yapıdan elde edilen sınıf aktivasyon haritası (Class Activation Map), CNN'in o sınıfı tanırken kullandığı ayırt edici görüntü bölgelerini gösterir.

Sunumda öne çıkan avantajlar:

- Eğitimde sınırlayıcı kutu gerekmez; anotasyon maliyeti düşer.
- Ek tam bağlantılı katmanlar kaldırıldığı için parametre yükü azalır, daha basit mimariyle genelleme artar.
- Yerelleştirme tek bir ileri geçişle yapılır.
- GAP, nesnenin tamamını daha iyi kapsar (max pooling gibi tek bir en güçlü noktaya odaklanmaz).

**Soru:** Bounding box'a hangi aşamada ihtiyaç duyulmuyor, eğitimde mi? **Cevap:** Evet; eğitim sınıflandırma temellidir, veri yalnız sınıf etiketi taşır. Nesnenin yeri (ör. diş fırçası) bu teknikle sonradan bulunur.

Hoca makalenin özetinden şu cümleleri okuyup vurguladı: yöntem, çeşitli görevlere uygulanabilen genel ve yerelleştirilebilir bir derin temsil sunar; GAP'in basitliğine rağmen nesne yerelleştirmede tam denetimli yöntemlere yakın bir top-5 hataya ulaşılır; ağ, eğitilmediği görevlerde bile ayırt edici bölgeleri yerelleştirebilir. Hocanın yorumuyla model normal sınıflandırma için eğitilir ama o bilgi nesne yerelleştirmesi için kullanılır.

<!-- BELİRSİZ: Hocanın okuduğu top-5 hata değeri altyazıda "35%" diye geçiyor; makalenin özetinde değer büyük olasılıkla %37,1'dir. Karede bu kısım görünmedi. -->

Makalenin beşinci şeklinde GoogLeNet-GAP, VGG-GAP, AlexNet-GAP, GoogLeNet ve NIN ağlarının sınıf aktivasyon haritaları ile geri yayılım tabanlı (Backpro AlexNet, Backpro GoogLeNet) sınıfa özgü belirginlik haritaları karşılaştırılır; örneğin "French horn" görüntüsünde GoogLeNet-GAP 0.775, VGG-GAP 0.934 skorla doğru sınıfı verirken AlexNet-GAP "barbell" (0.060) demiştir (ekrandan, 01:00:00). Geri yayılım tabanlı haritalar çok daha dağınıktır.

Bir öğrenci CAM'in daha önce derste anlatılan Grad-CAM'in öncüsü olduğunu belirtti; GAP fikri Network in Network makalesinde önerilmiştir, bu makale CAM'i ekler, Grad-CAM de bunu izler.

> **Ek bilgi (derste anlatılmadı):** CAM'in formülü büyük olasılıkla şöyledir: son konvolüsyon katmanında $k$. kanalın $(x, y)$ konumundaki aktivasyonu $f_k(x,y)$ ise GAP çıktısı $F_k = \sum_{x,y} f_k(x,y)$, $c$ sınıfının skoru $S_c = \sum_k w_k^c F_k$ olur. Sınıf aktivasyon haritası $M_c(x,y) = \sum_k w_k^c f_k(x,y)$ olarak tanımlanır, böylece $S_c = \sum_{x,y} M_c(x,y)$ olur. Harita girdi boyutuna büyütülerek görüntünün üzerine bindirilir.

## 5. Global Average Pooling Tartışması

Hoca CAM'i anlamak için önce GAP'in anlaşılması gerektiğini söyledi ve Network in Network makalesinin ilgili bölümünü açıp okudu (ekrandan, 01:05:00 ve 01:10:00).

Geleneksel CNN'ler alt katmanlarda konvolüsyon yapar. Sınıflandırma için son konvolüsyon katmanının öznitelik haritaları vektörleştirilip tam bağlantılı katmanlara, ardından softmax lojistik regresyon katmanına verilir. Bu yapı konvolüsyon katmanlarını öznitelik çıkarıcı olarak kullanır ve sonucu geleneksel biçimde sınıflandırır. Ancak tam bağlantılı katmanlar aşırı öğrenmeye yatkındır; Hinton ve arkadaşlarının önerdiği dropout, eğitim sırasında bu katmanların aktivasyonlarının yarısını rastgele sıfırlayarak genellemeyi iyileştirir. Hoca burada tam bağlantılı katmanlarda dropout'un işe yaradığını bildiğimizi ve CNN'lerin son kısmının tam bağlantılı katmanlar olduğunu hatırlattı.

GAP önerisi şudur: son mlpconv katmanında sınıflandırma görevindeki her kategori için bir öznitelik haritası üretilir. Bu haritaların üzerine tam bağlantılı katman eklemek yerine her öznitelik haritasının ortalaması alınır ve elde edilen vektör doğrudan softmax katmanına verilir. Avantajları:

- Konvolüsyon yapısına daha uygundur; öznitelik haritaları ile kategoriler arasında birebir ilişki kurar, haritalar kategori güven haritaları (confidence maps) olarak yorumlanabilir.
- Optimize edilecek parametresi yoktur; bu katmanda aşırı öğrenme olmaz.
- Uzamsal bilgiyi toplayıp ortadan kaldırdığı için girdinin uzamsal kaymalarına karşı daha dayanıklıdır.
- Öznitelik haritalarını kavramların güven haritası olmaya zorlayan yapısal bir düzenleyici (structural regularizer) gibi görülebilir.

Hoca "average of each feature map" ifadesini sorguladı. İlk düşüncesi, bir kategoriye ait tüm eğitim görüntülerinin (ör. on diş fırçalama görüntüsünün) öznitelik haritalarının ortalamasının alındığıydı. Öğrenci ortalamanın her öznitelik haritasının kendi içinde alındığını söyledi. Hoca bunun üzerine bir öznitelik haritasının tek kanallı mı çok kanallı mı olduğunu, bir görüntünün ortalamasının satır boyunca mı sütun boyunca mı alındığını, yoksa max pooling gibi küçük bir pencerenin kaydırılıp pencere ortalamasının mı alındığını sordu. Bir kaynakta "öznitelik haritası iki boyutlu bir nöron matrisidir" tanımını okudu. Öğrenci bu ayrıntıya makalede vakıf olmadığını söyledi. Hoca bazı yöntemlerin ancak kodunu görünce tam anlaşılabildiğini belirtti.

> **Ek bilgi (derste anlatılmadı):** Son konvolüsyon katmanının çıktısı $H \times W \times K$ boyutlu bir tensördür; her $k$ kanalı $H \times W$ boyutlu iki boyutlu bir öznitelik haritasıdır. GAP her kanal için bu haritanın tüm konumlarının ortalamasını alır: $F_k = \frac{1}{HW}\sum_{x=1}^{H}\sum_{y=1}^{W} f_k(x,y)$. Sonuç $K$ boyutlu bir vektördür; ortalama kayan bir pencereyle değil, haritanın tamamı üzerinden ve her görüntü için ayrı ayrı alınır. Network in Network'te $K$ sınıf sayısına eşit seçildiğinden her kanal bir sınıfa karşılık gelir.

## 6. DeepLIFT

### 6.1 Motivasyon

Dördüncü sunum 2017 tarihli "DeepLIFT: Learning Important Features Through Propagating Activation Differences" makalesiydi. Yapay sinir ağları ve CNN'ler çok başarılı olsa da karmaşık yapıları nedeniyle kara kutu olarak görülür. Model yönetimi, düzenleme gereksinimleri ve şeffaflık kaygıları açıklanabilirlik yöntemlerini önemli kılar.

Mevcut yöntemlerin eksikleri:

- **Pertürbasyon tabanlı yöntemler:** girdiyi kademeli değiştirip çıktıdaki değişimi inceler. Basit ve anlaşılırdır ama hesaplama maliyeti yüksektir ve doygunluktan etkilenir.
- **Gradyan tabanlı yöntemler:** girdilerin duyarlılığını gradyanla ölçer. Ucuzdur ama gradyan sıfır olduğunda bilgi kaybolur.
- **Grad-CAM:** CNN'e özgüdür ve yine doygunluk sorunu taşır.

Doygunluk (saturation), modelin bir girdiye duyarlılığının azalmasıdır. Sigmoid fonksiyonu girdi çok büyükken 1'e, çok küçükken 0'a yaklaşır; bu bölgelerde türev sıfıra yakındır, öğrenme yavaşlar hatta durur. Böylece önemli bilgi taşıyan bir girdinin etkisi görünmez hale gelebilir.

### 6.2 Yöntem

DeepLIFT gradyan yerine aktivasyon farklarını kullanır. Model çıktısını bir referans duruma göre inceleyerek girdi değişkenlerinin önemini belirler (ekrandan, 01:30:00). Referans durum, girdinin model için nötr ya da varsayılan halidir ve kullanıcı tarafından seçilir; MNIST'te örneğin tüm piksellerin siyah olduğu arka plan görüntüsü kullanılabilir.

Adımlar:

- 1. Bir referans girdi tanımlanır.
- 2. Her nöronun mevcut aktivasyonu ile referans girdideki aktivasyonu arasındaki fark bulunur.
- 3. Bu farklar tek bir geri yayılımla girdi değişkenlerine kadar dağıtılır.
- 4. Tüm katmanlarda pozitif ve negatif katkılar ayrı ayrı hesaplanır.

Fark kullanıldığı için yerel gradyan sıfır olduğunda bile bilgi akışı sürer; doygunluk sorunu aşılır. Tek geri yayılım kullandığından hesaplama maliyeti düşüktür.

Hoca makaleyi açıp sordu. **Soru:** Yöntem aktivasyon farklarına mı bakıyor? **Cevap:** Evet; her nöronun mevcut aktivasyonu ile seçilen referanstaki aktivasyon arasındaki farkı alıp geri yayılımla girdilere dağıtıyor, her katmandaki pozitif ve negatif etkileri hesaplıyor.

### 6.3 Referans seçiminin önemi

CIFAR-10'da gemi sınıfı için iki referans karşılaştırılmış. Bulanıklaştırılmış arka plan referansı, "gemi olmayan" nötr bir durumu temsil eder; bu referansla geminin silueti net biçimde ortaya çıkar. Tamamen siyah referans ise hiç bilgi içermeyen bir durumu temsil eder ve çok gürültülü piksel skorları üretir. Yani yanlış referans katkı skorlarını yanıltıcı yapabilir; referans seçimi alan bilgisi gerektirir.

### 6.4 Uygulamalar

MNIST'te amaç, bir rakamı başka bir sınıfa dönüştürmek için hangi piksellerin önemli olduğunu bulmaktır (ekrandan, 01:35:00). Siyah arka plan referansıyla her pikselin katkısı hesaplanır; 8'i 3'e ya da 6'ya çevirmek için 8'i 3'ten (ya da 6'dan) ayıran en kritik pikseller silinir. Maskeleme sonrasında görüntü gerçekten 3 (ya da 6) olarak sınıflandırılır. Şekilde |grad| (Simonyan), guided backprop, gradient*input, integrated gradients ve DeepLIFT-RevealCancel yöntemleri "8 skoru" ve "3 skoru" için karşılaştırılır; gradyan tabanlı yöntemler daha gürültülü haritalar verirken DeepLIFT daha temiz sonuç verir.

Genom verisinde amaç DNA dizisindeki belirli motiflerin (GATA ve TAL) tespitidir. Referans olarak bu motifleri içermeyen bir DNA dizisi seçilmiş. Diğer yöntemler motiflerle ilgisiz yanlış bölgeleri vurgularken (yanlış pozitif) DeepLIFT her iki motifi daha iyi bulmuş; ek konvolüsyon ve tam bağlantılı katmanla gürültü daha da azalmıştır.

Sunumda, makine öğrenmesi modellerini açıklamak için yaygın kullanılan Python SHAP kütüphanesinin kaynakçasında DeepLIFT'in yer aldığı da belirtildi; bu tür yöntemler bir tahmini en çok etkileyen öznitelikleri göstermek için kullanılır.

## 7. Ablation-CAM

### 7.1 Motivasyon

Beşinci sunum 2020 tarihli "Ablation-CAM: Visual Explanations for Deep Convolutional Network via Gradient-free Localization" makalesiydi; derslerde daha önce anlatılan Grad-CAM'in devamı niteliğindedir. CNN'ler görüntü sınıflandırma, nesne tespiti, anlamsal bölütleme ve görüntü altyazılama gibi görevlerde çok başarılıdır ama karmaşık yapıları güven sorunu doğurur; bu özellikle sağlık ve güvenlik gibi alanlarda önemlidir.

Grad-CAM, modelin bir sınıf için hangi bölgelere odaklandığını gradyanlarla gösterir. Gradyan doygunluğu nedeniyle bazı önemli özellikler görselleştirmenin dışında kalabilir ve görselleştirme her zaman güvenilir olmayabilir. Ablation-CAM bu sorunları gidermek için önerilmiştir.

### 7.2 Yöntem

Amaç, bir sınıf tahmini için modelin görüntünün hangi bölgesine odaklandığını gösteren bir yerelleştirme haritası üretmektir. Mekanizma üç adımlıdır:

- 1. **Öznitelik haritalarını çıkarma ve sıfırlama:** her öznitelik haritası sırayla sıfırlanır (ablation) ve sınıf skoru yeniden hesaplanır.
- 2. **Katkı hesaplama:** haritanın sıfırlanmasının tahmin skorunu ne kadar düşürdüğü ölçülür; bu düşüş haritanın önemidir.
- 3. **Yerelleştirme haritası:** öznitelik haritalarının bu önemlerle ağırlıklı toplamı alınarak görselleştirme haritası oluşturulur.

Gradyan kullanılmadığı için doygunluktan etkilenmez, sınıflar arasında daha iyi ayrım yapar ve aktivasyonlar üzerinde çalıştığı için uzamsal bilgiyi korur. Guided backpropagation ile birleştirilen "Guided Ablation-CAM" piksel düzeyinde daha ince ayrıntı gösterir.

> **Ek bilgi (derste anlatılmadı):** Makaledeki ağırlık büyük olasılıkla göreli skor düşüşüdür: $w_k^c = \dfrac{y^c - y_k^c}{y^c}$. Burada $y^c$ orijinal sınıf skoru, $y_k^c$ ise $k$. öznitelik haritası sıfırlandığında elde edilen skordur. Harita $L^c = \mathrm{ReLU}\big(\sum_k w_k^c A_k\big)$ ile hesaplanır; Grad-CAM'deki gradyan ortalamasıyla bulunan ağırlığın yerini bu oran alır. $K$ harita için $K$ ek ileri geçiş gerekir.

### 7.3 Grad-CAM ile karşılaştırma

Sunumdaki tablo (ekrandan, 01:50:00):

| Özellik | Grad-CAM | Ablation-CAM |
|---|---|---|
| Gradyan kullanımı | Gradyanlara dayanır (geri yayılım gerektirir) | Gradyan kullanmaz, ablation analizi (özellik sıfırlama) yapar |
| Gradyan doygunluğu | Bazı önemli özellikler görselleştirme dışında kalabilir | Gradyan kullanmadığı için etkilenmez |
| Sınıf ayrımcılığı | Sınıflar arası ayrım genelde belirgin değil, farklı sınıflar için benzer haritalar çıkabilir | Daha belirgin ve sınıfa özel görselleştirme |
| Çoklu nesne algılama | Aynı sınıftan birden fazla nesneyi algılamakta zorlanır | Aynı sınıftan birden fazla nesneyi doğru algılar |

Makalede nesnel (faithfulness) ve öznel (insan güveni) değerlendirmeler yapılmış. Öznel değerlendirmede VGG-16'nın en yüksek F1 skorlu sınıflarından 250 görüntü için iki yöntemin haritaları, derin öğrenme bilgisi olmayan 10 kişiye gösterilmiş; kişiler hangi haritanın nesneyi daha iyi vurguladığını seçmiş ya da "aynı" demiştir (ekrandan, 01:55:00). Makalede verilen sayısal örnek: bir görüntüde 3 kişi Grad-CAM'i, 5 kişi Ablation-CAM'i seçmiş, 2 kişi "aynı" demişse normalleştirilmiş skorlar sırasıyla $3/10 = 0,3$, $5/10 = 0,5$ ve $2/10 = 0,2$ olur. Sunuma göre görüntülerin yaklaşık %50'sinde Ablation-CAM, %20'sinde Grad-CAM daha güvenilir bulunmuş, kalanında ikisi eşit görülmüş.

Kısıtlar: her öznitelik haritası için ayrı işlem gerektiğinden hesaplama maliyeti yüksektir; bazı model türlerinde avantajı sınırlıdır; softmax/sigmoid çıktılarında skor düşüşünü yorumlamak zorlaşabilir.

## 8. Yöntemlerin Matematiği Üzerine

Ablation-CAM sunumundan sonra hoca, sunumlarda yöntemlerin "özü"nün değil matematiğinin beklendiğini açıkladı. Bir yöntemi yalnız "Grad-CAM'e benzer ama gradyan kullanmıyor" diye öğrenmek genel kültür düzeyinde kalır; yüksek lisans ve doktora düzeyinde bir bilim insanı gibi öğrenmek gerekir.

> **Hocanın vurgusu:** Elimizde imgeler var ve bunlar matris: gri seviyede iki boyutlu, renkleri katarsak üç boyutlu. Bir yöntemi anlamak, bu matrislere hangi işlemlerin uygulandığını ve sonunda hangi matrislerin elde edildiğini anlatabilmek demektir. CAM varsa, GAP varsa altlarında yatan matematik bilinmelidir.

Hoca bazı makaleler için doğrudan makale üzerinden anlatmanın da daha verimli olabileceğini söyledi.

## 9. TensorBoard ile Eğitimi İzleme

Altıncı sunum bir makale değil, TensorBoard aracı üzerine bir uygulamaydı. TensorBoard, TensorFlow'un sağladığı bir görselleştirme aracıdır; eğitim sürecini izlemek, hiperparametreleri ayarlamak ve model başarımını değerlendirmek için kullanılır. Ek bir kütüphaneyle PyTorch'ta da kullanılabilir.

Kullanım adımları:

- 1. Kütüphane kurulur (`pip install tensorboard`) ve içe aktarılır.
- 2. Eğitim sırasında bilgiler bir log dizinine yazılır. Her hiperparametre bileşimi (ör. öğrenme oranı ve batch boyutu) için ayrı log dosyası oluşur.
- 3. TensorBoard komut satırından log dizini verilerek başlatılır; bir localhost adresi verir ve tarayıcıda açılır. Colab'de ise arayüz doğrudan defterin içine gömülü açılır.

Demoda bir CNN, 3 farklı öğrenme oranı ve 2 farklı batch boyutuyla toplam 6 kez, her biri 10 epoch eğitilmiş. Arayüzdeki sekmeler (ekrandan, 02:05:00):

- **Time Series ve Scalars:** epoch'a göre loss ve accuracy eğrileri.
- **Images:** girdi ve çıktı görüntüleri.
- **Graphs:** modelin katman yapısı; ör. ikinci konvolüsyon katmanının ağırlık ve bias'ı.
- **Distributions ve Histograms:** ağırlık, bias ve gradyan değerlerinin dağılımı ve zamana göre değişimi; ör. belirli bir batch boyutu ve öğrenme oranında birinci konvolüsyon katmanının bias dağılımı.
- **HParams:** tablo, paralel koordinat ve dağılım matrisi görünümleri. Tabloda hangi hiperparametre bileşiminin hangi doğruluğu verdiği sıralı görülür; demoda en yüksek doğruluk yaklaşık 0,9 olmuştur.

**Soru:** Görüntüyü çalışma sırasında mı görüyoruz, yoksa iş bittikten sonra loglardan mı? **Cevap:** İkisi de mümkündür; demoda eğitim bittikten sonra loglar okunmuştur.

**Soru:** Kodda log nerede yazılıyor; TensorBoard program çalışırken mi oluşturuyor, yoksa logdan mı okuyor? **Cevap:** PyTorch'ta bir `SummaryWriter` nesnesi oluşturulur. Eğitim döngüsünde `add_scalar` ile loss ve accuracy, benzer fonksiyonlarla görüntü, graf ve histogram bu nesneye eklenir; nesne bunları `runs/` dizini altında her öğrenme oranı ve batch boyutu bileşimi için ayrı log dosyasına yazar. TensorBoard daha sonra bu logları okur. Hocanın özetiyle iki ayrı iş vardır: kodda hangi değerlerin loglanacağına sen karar verirsin, TensorBoard da o logdan okuyup çizer.

## 10. DP-SGD'de Gradyan Kırpma

### 10.1 Gradyan kırpma

Yedinci sunum, diferansiyel gizlilikli stokastik gradyan inişi (DP-SGD) algoritmasında gradyan kırpmanın etkilerini inceleyen bir makaleydi. Gradyan kırpma, büyük gradyanların neden olduğu optimizasyon sorunlarını engellemek için kullanılır. Her veri örneği için hesaplanan gradyanın L2 normu bir eşik $C$ ile sınırlandırılır; norm eşiği aşarsa gradyan küçültülür. Böylece gradyan patlaması önlenir ve büyük gradyanların diğerleri üzerindeki etkisi azalır. Sunumdaki benzetmeyle kırpma, dağ yolunda kontrolden çıkmış bir aracı güvenli yola yönlendirmek gibidir.

> **Ek bilgi (derste anlatılmadı):** Örnek başına kırpma genelde $\mathrm{clip}(g) = g \cdot \min\left(1, \dfrac{C}{\lVert g \rVert_2}\right)$ biçiminde yazılır. DP-SGD güncellemesi büyük olasılıkla $\theta_{t+1} = \theta_t - \alpha\left(\frac{1}{B}\sum_i \mathrm{clip}(g_i) + \mathcal{N}(0, \sigma^2 C^2 I)\right)$ şeklindedir; $B$ batch boyutu, $\sigma$ gürültü çarpanıdır.

<!-- BELİRSİZ: Sunumdaki kırpma, kırpma yanlılığı, gürültü ekleme ve dağılım mesafesi formülleri slaytta gösterildi; ancak hazır karelerde yakalanmadı. Formüllerin sunumdaki biçimi doğrulanamadı. -->

### 10.2 DP-SGD

DP-SGD, standart SGD'nin gizlilik garantisi sağlamak için değiştirilmiş biçimidir. Diferansiyel gizlilik ilkesine göre herhangi bir bireyin verisinin modele etkisini sınırlayarak gizlilik ihlali riskini azaltır. Adımları:

- 1. **Gradyan kırpma:** her örneğin gradyanı $C$ ile sınırlandırılır.
- 2. **Gürültü ekleme:** gradyanlara Gauss gürültüsü eklenir; bu, tek bir verinin model güncellemesi üzerindeki etkisini maskeler.
- 3. **Model güncellemesi:** gürültü eklenmiş gradyanla, $\alpha$ öğrenme oranıyla parametreler güncellenir.

### 10.3 Kırpma yanlılığı ve çözümler

Kırpma, gradyanların optimizasyon yönünden sapmasına yol açabilir (clipping bias). Sunumdaki benzetmeyle hedefe düz bir yoldan gitmek yerine dairesel bir yol çizmek gibidir. Yanlılık özellikle normu büyük gradyanlarda, ilerlemenin kırpılmasıyla ortaya çıkar.

Önerilen çözümler:

- **Geometrik analiz:** gradyan dağılımı simetrik bir referans dağılımla karşılaştırılır. Dağılım simetrik olduğunda yanlılık azalır, çünkü dağılımın merkezine yakınlık optimizasyon yönünü korur.
- **Kırpma öncesi pertürbasyon:** kırpmadan önce gradyana Gauss gürültüsü eklemek dağılımı homojenleştirir, yanlılık ile varyans arasında denge kurar.
- **Dağılım mesafesi:** gerçek gradyan dağılımı ile simetrik referans dağılım arasındaki mesafe, iki dağılımın ortak (birleşik) dağılımları üzerinden tanımlanan bir mesafeyle ölçülür; bu mesafeyi azaltmak yanlılığı azaltır.

### 10.4 Deneyler

Deneyler iki veri setinde yapılmış (ekrandan, 02:15:00). MNIST'te iki konvolüsyon katmanı ve bir tam bağlantılı katmandan oluşan bir CNN, CIFAR-10'da ise 2×2 max pooling, ReLU ve %50 dropout kullanan daha derin bir CNN eğitilmiş. Stokastik gradyanlarla gerçek gradyan arasındaki kosinüs benzerliği histogramlarında, epoch 0'da benzerlikler geniş bir aralıkta asimetrik dağılır; epoch 10'da daha dar bir aralıkta simetrik bir dağılıma yaklaşır. Yani eğitim ilerledikçe gradyanlar düzenlileşir ve simetrikleşir. Sonuç olarak gradyan kırpma DP-SGD'nin temel bileşenidir; simetrik gradyan dağılımında yanlılık azalır ve yakınsama hızlanır.

Hoca bu makalenin teorik tarafı çok ağır bir makale olduğunu belirtti.

## 11. Score-CAM

### 11.1 Problem

Son sunum Score-CAM üzerineydi. CNN'ler sınıflandırma ve nesne tespitinde yüksek doğrulukla çalışır ama bir tahminde kullandıkları mantığı açıklayamaz; örneğin bir görüntüde tümör olduğunu söyleyip nedenini gösteremez.

Mevcut yöntemlerin sınırları:

- **Gradyan tabanlı yöntemler:** gürültülü haritalar üretir; ReLU ve sigmoid gibi aktivasyonlarda gradyan sıfıra yaklaşabilir (doygunluk); bir aktivasyon haritasına yüksek ağırlık atayıp çıktıya aslında az katkı veriyorsa yanıltıcı güven (false confidence) oluşturur. Makalenin ikinci şeklinde en yüksek ağırlıklı haritanın (0,035) hedef skorunu en az artıran harita olduğu gösterilir.
- **Pertürbasyon tabanlı yöntemler:** her bozulma için çıktı yeniden hesaplanır, maliyet yüksektir ve ek düzenleme gerekir.
- **CAM tabanlı yöntemler:** GAP gibi özel katmanlar gerektirir, mimariye bağımlıdır.

Aktivasyon haritaları CNN katmanlarının ürettiği, görüntüdeki belirli özellikleri gösteren temsillerdir; bir kedi görüntüsünde yüz, bıyık ya da kulak bölgelerini temsil edebilirler. Açıklanabilirlik şeffaflık, model başarımını iyileştirme ve veri seti yanlılıklarını bulma için önemlidir (ekrandan, 02:30:00). Örneğin veri setindeki tüm bisiklet görüntülerinde insan varsa model insanı bisikletle ilişkilendirebilir.

### 11.2 Yöntem

Score-CAM, aktivasyon haritalarını hedef sınıf üzerindeki etkilerine göre ağırlıklandıran gradyansız bir yöntemdir. Adımlar:

- 1. **Aktivasyon haritalarının çıkarılması:** CNN'in bir konvolüsyon katmanından aktivasyon haritaları alınır.
- 2. **Normalizasyon ve maskeleme:** haritalar girdi görüntüsü boyutuna ölçeklenir, 0-1 aralığına normalize edilir ve girdi görüntüsüyle çarpılarak maskeli girdiler oluşturulur.
- 3. **Hedef sınıfa etki:** her maskeli girdi modelden geçirilir, hedef sınıf skorundaki artış hesaplanır. Bu artış o haritanın katkısıdır.
- 4. **Ağırlıklandırma:** haritalar bu skorlarla ağırlıklandırılıp birleştirilir, nihai belirginlik (saliency) haritası elde edilir.

Sunumda softmax öncesi skorların sınıf ayrımını netleştiremediği, softmax sonrası normalizasyonla hedef sınıfa daha iyi odaklanıldığı gösterildi. Böylece kedi ve köpek bulunan bir görüntüde modelin her sınıfı neye göre ayırdığı görülebilir.

Önemli farklar: gradyansızdır (geri yayılım ve türev kullanmaz), yalnız hedef sınıf üzerindeki etkiyi ölçer, GAP gibi mimari kısıtları yoktur ve normalizasyon sayesinde daha temiz haritalar üretir.

### 11.3 Deneyler

Çoklu nesne deneyinde Grad-CAM genelde tek nesneye odaklanırken Grad-CAM++ birden fazla nesneyi gösterebilmiş, Score-CAM ise nesneleri daha net ayrıştırmıştır (ekrandan, 02:35:00).

Nicel değerlendirmede iki ölçüt kullanılmış. Average Drop, belirginlik haritasıyla maskelenmiş girdide hedef sınıf güveninin ne kadar düştüğünü ölçer; düşük olması iyidir. Average Increase, haritanın hedef sınıf bilgisini artırma yeteneğini ölçer; yüksek olması iyidir. Ekrandaki tablo (ekrandan, 02:35:00):

| Yöntem | Mask | RISE | GradCAM | GradCAM++ | ScoreCAM |
|---|---|---|---|---|---|
| Average Drop (%) | 63.5 | 47.0 | 47.8 | 45.5 | 31.5 |
| Average Increase (%) | 5.29 | 14.0 | 19.6 | 18.9 | 30.6 |

Score-CAM her iki ölçütte de en iyi sonucu vermiştir; örneğin Average Drop'ta Mask yöntemine göre $63,5 - 31,5 = 32$ puan daha düşüktür.

Diğer testler:

- **Deletion:** önemli pikseller silindikçe hedef skorun ne hızla düştüğü; hızlı düşüş daha doğru harita demektir.
- **Insertion:** önemli pikseller eklendikçe skorun ne hızla arttığı; hızlı artış daha etkili harita demektir.
- **Sanity check:** model parametreleri rastgeleleştirilince harita değişmelidir. Harita aynı kalıyorsa model yapısından bağımsızdır ve güvenilir değildir; parametre değişimine uygun biçimde değişiyorsa modelin gerçek karar mekanizmasını yansıtır.
- **Yanlış sınıflandırma analizi:** bir bisiklet görüntüsünün insan olarak sınıflandırılmasında haritanın bisikletin üzerindeki insana odaklandığı görülmüş. Eğitim boyunca haritalar başta geniş ve dağınıkken eğitim ilerledikçe hedef sınıfın kritik bölgelerine odaklanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:35): Highway ağlarının iç yapı görselleştirmesinde (Şekil 2) x ekseni, y ekseni ve renk neyi gösterir?

> **Cevap:** x ekseni blok yani gizli birim (her katmanda 50), y ekseni derinlik yani highway katmanı (49 katman), renk ise o sütunda gösterilen büyüklüktür: dönüşüm geçidi bias'ı, ortalama geçit çıktısı, tek örnek için geçit çıktısı ya da blok çıktısı (ekrandan, 00:20:00).

**Soru 2** (derste sözlü, 00:24:33): Highway katmanına $T$ ve $C$ geçitlerinin eklenmesi neden derin ağların eğitimini kolaylaştırır?

> **Cevap:** $y = H\cdot T + x\cdot(1-T)$ ifadesindeki ikinci terim girişi doğrudan çıkışa bağlar. $T$ küçük olduğunda katman girdiyi neredeyse aynen geçirir; böylece bilgi ileri yönde, gradyan geri yönde doğrusal olmayan dönüşüme takılmadan birçok katman boyunca akabilir.

**Soru 3** (derste sözlü, 00:42:34): LSTM kapıları için "left saturated" ve "right saturated" ne demektir?

> **Cevap:** Kapının aktivasyonu 0.1'den küçükse sola doygun, 0.9'dan büyükse sağa doygundur. Grafikte her kapının zamanın ne kadarında bu durumlarda kaldığı çizilir. Sağa doygun bir unutma kapısı bilgiyi uzun süre korur.

**Soru 4** (derste sözlü, 00:49:33): Zayıf denetimli nesne yerelleştirme ne demektir, CAM'de sınırlayıcı kutuya hangi aşamada ihtiyaç duyulmaz?

> **Cevap:** Model yalnız sınıf etiketleriyle eğitilir, eğitim verisinde konum anotasyonu yoktur; yerelleştirme eğitimden sonra sınıf aktivasyon haritasıyla yapılır. Sınırlayıcı kutuya eğitim aşamasında ihtiyaç duyulmaz.

**Soru 5** (derste sözlü, 01:07:15 ve 01:10:02): Global Average Pooling'de "her öznitelik haritasının ortalaması" neyin ortalamasıdır; ortalama sınıftaki tüm görüntüler üzerinden mi, haritanın satır/sütunları üzerinden mi, kayan bir pencereyle mi alınır?

> **Cevap (derste verilmedi):** Derste kesin cevaba varılmadı. Ortalama her görüntü için ayrı ayrı ve her kanalın $H \times W$ boyutlu haritasının tüm konumları üzerinden alınır: $F_k = \frac{1}{HW}\sum_{x,y} f_k(x,y)$. Kayan pencere yoktur; $H \times W \times K$ tensörü $K$ boyutlu bir vektöre indirgenir.

**Soru 6** (derste sözlü, 01:55:04): Ablation-CAM matematiksel olarak ne yapar; görüntü matrislerine hangi işlemler uygulanır?

> **Cevap (derste verilmedi):** Son konvolüsyon katmanının $K$ öznitelik haritası $A_k$ alınır. Her $k$ için $A_k$ sıfırlanıp sınıf skoru $y_k^c$ yeniden hesaplanır; ağırlık büyük olasılıkla $w_k^c = (y^c - y_k^c)/y^c$ olarak bulunur. Yerelleştirme haritası $\mathrm{ReLU}(\sum_k w_k^c A_k)$ olarak hesaplanır ve girdi boyutuna büyütülür.

**Soru 7** (ekrandan, 01:55:00): Ablation-CAM'in öznel değerlendirmesinde bir görüntü için 10 kişiden 3'ü Grad-CAM'i, 5'i Ablation-CAM'i seçmiş, 2'si "aynı" demişse normalleştirilmiş skorlar nedir?

> **Cevap:** Her seçenek kişi sayısının toplam kişi sayısına oranıdır: Grad-CAM $3/10 = 0,3$, Ablation-CAM $5/10 = 0,5$, "aynı" $2/10 = 0,2$. Skorların toplamı 1'dir.

**Soru 8** (derste sözlü, 02:06:58 ve 02:07:55): TensorBoard kullanırken loglar kodda nerede yazılır, TensorBoard değerleri nereden okur?

> **Cevap:** PyTorch'ta `SummaryWriter` nesnesi oluşturulur ve eğitim döngüsünde `add_scalar` gibi fonksiyonlarla değerler eklenir; nesne bunları `runs/` dizinindeki log dosyalarına yazar. TensorBoard bu log dosyalarını okuyarak çizer. Hangi değerlerin loglanacağına kodu yazan karar verir.

## Dersin Toparlaması

Bu oturumda derin ağların eğitilebilirliği ve açıklanabilirliği üzerine makaleler incelendi. Highway ağları geçitli bir taşıma yoluyla çok derin ağları eğitilebilir kıldı; LSTM görselleştirmesi, kapılı hücrelerin uzun vadeli bağımlılıkları nasıl tuttuğunu yorumlanabilir hücreler ve doygunluk istatistikleriyle gösterdi. Açıklanabilirlik tarafında CAM, GAP sayesinde yalnız sınıf etiketiyle yerelleştirme yapılabileceğini gösterdi; DeepLIFT gradyan yerine referansa göre aktivasyon farklarını yaydı; Ablation-CAM ve Score-CAM ise CAM ailesinde gradyanı bırakıp ağırlıkları doğrudan model skorundaki değişimden hesapladı. TensorBoard sunumu eğitim sürecinin nasıl izleneceğini, DP-SGD sunumu ise gizlilik için kullanılan gradyan kırpmanın optimizasyona etkisini anlattı.

Hocanın oturum boyunca öne çıkardığı ortak nokta, bu yöntemlerin matris işlemleri düzeyinde anlaşılması gerektiğiydi: hangi tensör alınıyor, hangi işlemle hangi ağırlıklar bulunuyor ve sonuç haritası nasıl oluşuyor. Kalan sunumların bir sonraki derste bu bakışla sürdürülmesi planlandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
