# Ders 1 Genişletilmiş Notu: Bilgisayarla Görmeye Giriş, Görüntü İşleme Adımları ve Uygulama Alanları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı ve Konu Akışı
- 2. Bilgisayarla Görme Sisteminin Bileşenleri
- 3. Dijital Görüntü: Örnekleme ve Nicemleme
- 4. Görüntü İşlemenin Adımları
- 5. Parlaklık Dönüşümü ve Gamma Düzeltmesi
- 6. Histogram ve Kontrast
- 7. Bilgisayarla Görmenin Uygulama Alanları
- 8. Nesne Tanımanın Tarihçesi: SIFT, HOG, Pascal VOC ve ImageNet
- 9. Nesne Tespiti, Görüntü Altyazılama ve CNN
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Amacı ve Konu Akışı

Bilgisayarla görme dersinin amacı, kamerayla alınmış görüntüler üzerinden insan gözünün çalıştığı gibi nesneleri algılayabilen, tanıyabilen, tanıdığı nesneleri belli bir sınıfa dahil edebilen, hatta görüntüyü bölütleyebilen (segmentasyon) algoritmaları çalışmaktır. Hoca bu işin yalnız gözle değil, gözle birlikte beynin yaptığı bir iş olduğunu vurguladı: sonuçta hedef, bir bilgisayara ya da makineye görme duyusunu kazandırmaktır. Bu, bir doktorun tıbbi bir işarete bakarak verdiği karardan insansız (otonom) araçlara kadar her alanda karşımıza çıkar.

Ders iki bölüme ayrılır. İlk bölümde klasik görüntü işleme konuları işlenir; hocaya göre görüntü işlemenin temellerini bilmeden doğrudan derin öğrenmeye girmenin eksik tarafları vardır. İkinci bölümde derin öğrenme yöntemleri anlatılır. Uygulamalar Python ile yapılır; hoca ders sırasında verdiği kod parçalarını öğrencilerin de Colab ya da kendi bilgisayarlarında denemesini ister.

Ders tanıtım belgesindeki haftalık plana göre işlenecek konular şunlardır (ekrandan, 00:25:00):

- Bilgisayarla görmeye giriş (Introduction to Computer Vision).
- Python NumPy kütüphanesine giriş; görüntü oluşumu (image formation) ve görüntü dosyası biçimleri.
- Görüntüyü anlama (image understanding), parlaklık dönüşümü (intensity transformation), uzamsal filtreleme (spatial filtering) ve gürültü azaltma (noise reduction).
- Uzamsal filtrelerle görüntü keskinleştirme (image sharpening); görüntünün birinci türevi (gradyan) ve ikinci türevi (Laplace operatörü). Hoca bu türev operatörlerinin görüntü üzerinde filtre olarak kullanıldığında ne tür etkileri olduğunun hem teorik hem pratik olarak görüleceğini söyledi.
- Global eşikleme (global thresholding), bağlantılı bileşen etiketleme (connected component labeling), matematiksel morfoloji, doğru ve çember bulmak için Hough dönüşümü, integro-diferansiyel operatör (dairesel yapıların bulunmasında kullanılan ve başka alanlara da uyarlanabilen bir operatör).
- 2B dönüşümler (öteleme gibi), sınır takibi (boundary following), bölge özellikleri (region properties).
- İlgi noktası bulma (interest point detection): Harris köşe dedektörü, HOG öznitelikleri; SIFT gibi operatörlerle öznitelik çıkarma.
- Evrişimli sinir ağları (CNN), derin sinir ağları ve max pooling.
- Aktivasyon fonksiyonları, tam bağlantılı katman (fully connected layer) ve softmax.
- Derin öğrenmede optimizasyon, düzenlileştirme (regularization), dropout, veri artırma (data augmentation) ve transfer öğrenme.
- Proje sunumları: proje, CVPR konferansı bildirilerinden ilgi alanına giren birinin okunması, anlatılması ve mümkünse basit bir benzerinin gerçeklenmesidir.

Hoca, ilgi noktası bulma gibi tekniklerin artık "geleneksel" yöntemler olarak kaldığını, onların yerine öznitelik çıkarma işinin evrişimli sinir ağlarınca yapıldığını ve bu ağların neden bu kadar başarılı olduğunun analiz edileceğini söyledi. Hazır çerçevelerde (framework) bulunan katmanların hangisinin nasıl çalıştığı, ne işe yaradığı ve neden kullanıldığı da derste tartışılacaktır.

Ders kaynakları olarak iki kitap verildi (ekrandan, 00:20:00): Gonzalez ve Woods'un *Digital Image Processing* kitabı (ayrıntılı anlatımı nedeniyle temel kaynak) ve Szeliski'nin *Computer Vision: Algorithms and Applications* kitabı. Hoca üçüncü büyük kaynağın internet olduğunu ekledi.

> **Hocanın vurgusu:** Temel görüntü işleme yöntemlerini bilerek ilerlemek, ileride "burada da şu yöntem işe yarar" diyebileceğiniz çözümler için çok faydalıdır.

## 2. Bilgisayarla Görme Sisteminin Bileşenleri

Hoca ilk slaytta "biz ne görüyoruz, bilgisayar ne görüyor" karşılaştırmasıyla başladı: biz gri seviyeli bir görüntü görürken bilgisayar, her pikseli 8 bitle kodlanmış ve dolayısıyla 0 ile 255 arasında değer alan bir sayı matrisi görür. Görüntü biçimlerinin ikili (binary), gri seviyeli (grayscale), gerçek renkli (true color) ve indeksli renkli (indexed color) gibi çeşitleri vardır; bunlar ilerleyen haftalarda ayrıca anlatılacaktır.

Bir bilgisayarla görme sisteminin bileşenleri şunlardır (ekrandan, 01:20:00):

- Aydınlatma (lighting): sahneyi aydınlatan ışık kaynağı.
- Sahne (scene): görüntülenen nesneler. Işık nesnelerin üzerine düşer, nesneleri aydınlatır ve yansıyan ışık kameraya ulaşır.
- Kamera: yansıyan ışığı alarak görüntüyü oluşturur; bu bir durağan görüntü ya da video olabilir.
- Bilgisayar: görüntü buraya aktarılır ve sahnenin yorumlanması (scene interpretation), değerlendirilmesi tümüyle bilgisayar ortamında yapılır.

## 3. Dijital Görüntü: Örnekleme ve Nicemleme

Hoca bu kısmın elektronik geçmişi olanlar için daha tanıdık olacağını söyleyerek iki temel işlemi anlattı.

**Örnekleme (sampling):** Bir görüntünün kaç satır ve kaç sütundan, yani kaç pikselden oluştuğudur. Kamera 2B uzayı düzenli bir ızgara (regular grid) üzerinde örnekler; kameranın çözünürlüğü ne kadar yüksekse ızgaradaki kare sayısı o kadar çok olur. Izgara sıklaştıkça oluşan görüntü daha az mozaikli hale gelir, yani görüntü kalitesi artar.

**Nicemleme (quantization):** Alınan her örneğin kaç bitle kodlanacağıdır (piksel başına renk derinliği). Sınırlı bir platformda çalışılır: 8 bitle kodlanacaksa $2^8 = 256$ seçenek vardır ve bütün aydınlık seviyeleri bu 256 değere bölünmek zorundadır. Örneklenen parlaklık değeri, mevcut sınırlı parlaklık değerlerinden hangisine en yakınsa onunla ifade edilir; buna nicemleme denir.

Sonuçta görüntü, $i$ satır ve $j$ sütun indeksleriyle gösterilen bir matristir. Matrisin sol üst köşesi $(0,0)$ kabul edilir ve her gözdeki sayı o pikselin parlaklık değerini temsil eder. Çözünürlük ve bit sayısı görüntü kalitesini belirleyen iki önemli parametredir.

## 4. Görüntü İşlemenin Adımları

Hoca görüntü işleme adımlarını şemadaki sırayla, soldan başlayıp sağa doğru dönerek anlattı (ekrandan, 01:25:00). Şemadaki bütün kutular ortadaki bir bilgi tabanıyla (knowledge base) çift yönlü etkileşim içindedir:

```text
Image Acquisition -> Image Enhancement -> Color Image Processing
  -> Image Restoration -> Image Compression
  -> Image Segmentation -> Representation & Description
  -> Classification & Recognition
(her adım ortadaki Knowledge Base ile etkileşir)
```

### 4.1 Görüntü edinme (image acquisition)

Görüntüyü kendiniz topluyorsanız ortamı da siz hazırlarsınız. Hoca bunu bir işaret dili tanıma projesinden örnekle anlattı: işaret dilinde her kelimenin bir hareket karşılığı vardır ve bu hareketler bir derinlik kamerasıyla (Kinect) videoya kaydedilmiştir. Arka plandan işareti yapan kişinin kameraya uzaklığına kadar her şey baştan kurgulanmak zorundadır. Kişinin bütün bedeni mi çerçeveye girecek, yoksa yalnız üst uzuvlar mı yeterli? Kinect iskelet sistemini görmeye ihtiyaç duyduğundan çekimin bütün bedeni alacak şekilde kurgulanması gerekmiştir. Kısacası sahnenin aydınlığı ve nesneye uzaklık gibi konular üzerinde önceden düşünülmelidir.

### 4.2 Görüntü iyileştirme (image enhancement)

Görüntüyü kendiniz ışıklandırarak alıyorsanız ideal koşulları sağlayabilirsiniz, ama gerçek hayat böyle ideal koşullar sunmaz. Modeli eğitmek için verilen ya da test için gelen görüntülerin önce iyileştirilmesi gerekebilir: gürültü azaltma (noise reduction) ve parlaklık değerlerinin düzeltilmesi gibi.

### 4.3 Renkli görüntü işleme

Renkli bir görüntüyle mi yoksa gri seviyeli bir görüntüyle mi çalışıldığına bakılır. Renkli görüntülerde her renk kanalı (RGB) üzerinde işlem yapılabilir. Renkli görüntüler HSV, CIELAB gibi farklı renk uzaylarında saklanabilir ve bu uzaylar arasında dönüşüm gerekebilir. Hoca renkli görüntü işlemenin çok zengin bir alan olduğunu söyledi.

<!-- BELİRSİZ: altyazıda "HSV, CLAP" geçiyor; büyük olasılıkla CIELAB (Lab) renk uzayı kastedildi. -->

### 4.4 Görüntü onarma (image restoration)

Örneğin eski yazılarda dökülmeler olabilir ve elde edilen görüntünün onarılması (restore edilmesi) gerekir. Bu bir tür iyileştirmeye benzer ama ondan farklılaşan, ilginç problemler ve çözümler içerir.

### 4.5 Görüntü sıkıştırma (image compression)

Alınan görüntü bir yerde depolanacaktır; ham olarak ya da sıkıştırılarak saklanabilir ve burada bir karar verilmesi gerekir. Hoca bu kararı histopatoloji görüntüleriyle örnekledi: bir patoloji camı 40 kat büyütmeyle tarandığında elde edilen tam slayt görüntüsünün (whole slide image) boyutu yaklaşık 38 GB olur. Tıbbi görüntülerde sıkıştırma kullanılmaz; bu kadar büyük bir görüntüyü işlemek için de görüntü ilgi bölgelerine (ROI, region of interest) ayrılır ya da yamalara (patch) bölünür. Öte yandan eğlence amaçlı çekilen fotoğraflarda sıkıştırma yaygındır, çünkü sıkıştırılmış görüntü ile ham görüntü arasındaki farkların çoğu insan gözünün algılayamayacağı ayrıntılardır.

> **Ders sonrası not:** Hoca görüntüde yapılan bütün sıkıştırma işlemlerinin kayıplı olduğunu ve görüntü kalitesinin geri dönüşsüz kaybedildiğini söyledi. Doğrusu, kayıpsız (lossless) görüntü sıkıştırma yöntemleri de vardır (ör. PNG). Tıbbi görüntülerde kaçınılan şey büyük olasılıkla kayıplı sıkıştırmadır.

### 4.6 Bölütleme, betimleme ve tanıma

Şemanın sağ tarafında görüntü bölütleme (segmentation), temsil ve betimleme (representation and description) ile sınıflandırma ve tanıma (classification and recognition) yer alır. Hoca ihtiyaca göre devreye giren üç görevi şöyle ayırdı:

- **Sınıflandırma (classification):** Görüntünün bütünü için karar verilir. Örneğin hepsi akciğer görüntüsü olan bir veri kümesinde görüntünün hastalıklı olup olmadığı.
- **Nesne tespiti (object detection):** Görüntüdeki hastalıklı bölgenin bulunup bir sınırlayıcı kutuyla (bounding box) işaretlenmesi.
- **Bölütleme (segmentation):** İlgili bölgenin kutuyla değil, piksel bazında işaretlenmesi.

## 5. Parlaklık Dönüşümü ve Gamma Düzeltmesi

İyileştirme başlığı altında görüntüdeki problemi algılayıp ona çözüm üretmek gerekir. Hoca örnek olarak çok aydınlık, "patlamış" bir hava fotoğrafını gösterdi: ışık miktarı fazla olduğundan özellikle arka taraftaki ayrıntılar iyi görünmüyordu. Böyle bir görüntüye parlaklık dönüşümü (intensity transformation) uygulanabilir. Gamma parametresi 3, 4 ya da 5 seçilerek görüntü gittikçe koyulaştırılır; böylece arka plandaki aşırı aydınlık bölgedeki ayrıntılar seçilebilir hale gelir.

Gamma düzeltmesi son derece basit bir eğri ailesiyle yapılır (ekrandan, 01:35:00). Slayttaki şekil, $s = c\,r^{\gamma}$ denkleminin $c = 1$ için çeşitli $\gamma$ değerleriyle çizimidir; bütün eğriler gösterilen aralığa ölçeklenmiştir. Yatay eksen giriş parlaklığı $r$ (input intensity level), dikey eksen çıkış parlaklığı $s$ (output intensity level) olup ikisi de $0$ ile $L-1$ arasındadır. Şekildeki eğriler $\gamma = 0{,}04;\ 0{,}10;\ 0{,}20;\ 0{,}40;\ 0{,}67;\ 1;\ 1{,}5;\ 2{,}5;\ 5{,}0;\ 10{,}0;\ 25{,}0$ değerleri içindir.

Eğri şöyle okunur: girişteki parlaklık değeri eğriyle kesiştirilir ve kesişimin çıkış ekseninde nereye düştüğüne bakılır. Ortadaki $\gamma = 1$ eğrisi birim (identity) dönüşümdür; giriş neyse çıkış da odur.

Hoca $\gamma = 5$ için örnek verdi. Giriş olarak $L/2$, yani $0$-$255$ aralığının tam ortasındaki gri ton alınır. Bu değer $\gamma = 5$ eğrisiyle kesiştirildiğinde çıkış $L/2$'ye değil, sıfıra çok yakın bir noktaya düşer. Sıfır siyahı gösterdiğinden bu dönüşüm görüntüde koyulaşma etkisi yapar. Benzer şekilde $\gamma < 1$ olan eğriler (ör. $0{,}67$, $0{,}40$) $L/2$'yi beyaza doğru taşır, yani görüntüyü aydınlatır. Gamma eğrileri ihtiyaca göre aşırı aydınlık bir görüntüyü koyulaştırmak ya da çok koyu bir görüntüyü açmak için kullanılır.

Bu örneğin sayısal karşılığı (ara adım eklendi): normalize edilmiş biçimde

$$s = (L-1)\left(\frac{r}{L-1}\right)^{\gamma}$$

yazılırsa, $L = 256$ ve orta gri $r = 127{,}5$ için:

- $\gamma = 5$: $s = 255 \cdot 0{,}5^{5} = 255 \cdot 0{,}03125 \approx 7{,}97$ (siyaha çok yakın).
- $\gamma = 1$: $s = 127{,}5$ (değişmez).
- $\gamma = 0{,}4$: $s = 255 \cdot 0{,}5^{0{,}4} \approx 193{,}25$ (beyaza doğru).

Bu değerler python ile hesaplanmıştır.

> **Ders sonrası not:** Hoca anlatırken bir yerde koyulaştıran eğrileri "gamma eşit birin altında kalan", aydınlatan eğrileri "gamma 1'in üstünde kalan, yani 0,65, 0,40 gibi değerler alan" diye andı. Doğrusu slayttaki gibidir: koyulaştıran eğriler $\gamma > 1$, aydınlatan eğriler $\gamma < 1$ olanlardır. Hoca ayrıca "sıfır siyahı, $L/2$ ya da 255 beyazı gösteriyor" dedi; beyaz $L/2$ değil $L-1$ (8 bitte 255) değeridir.

Hoca gamma düzeltmesinin ilerleyen haftalarda uygulamalı olarak yapılacağını söyledi.

## 6. Histogram ve Kontrast

İyileştirmede kullanılabilecek bir diğer yöntem kontrast iyileştirmedir (contrast enhancement). Hoca kontrast kavramını histogram üzerinden yorumladı. Örnek görüntü, büyütülmüş bir polen görüntüsüdür (ekrandan, 01:40:00).

**Histogram:** Görüntüdeki bütün parlaklık değerleri yatay eksene dizilir; eksen 0 (siyah) ile başlar, 255 (beyaz) ile biter. Her çubuk o parlaklık değerinin görüntüde kullanılma sıklığını (frekansını) gösterir.

Slayttaki dört görüntü ve histogramları şöyledir:

| Görüntü | Histogramın görünümü | Yorum |
|---|---|---|
| Karanlık (dark) | Sola, sıfıra yakın bölgeye yığılmış | Beyaz bölgede hiç piksel yok |
| Aydınlık (bright) | Sağa yığılmış | Siyaha yakın bölgede piksel yok; beyaza çalan, patlamış görüntü |
| Düşük kontrastlı (low-contrast) | Ortada dar bir aralıkta | Hiç tam siyah ve hiç tam beyaz yok |
| Yüksek kontrastlı (high-contrast) | Bütün aralığa yayılmış | Hem siyah hem beyaz piksel var; ayrıntılar seçilir |

Düşük kontrastlı görüntü, yalnız dar bir aralıktaki parlaklık değerlerini kullandığı için düşük kaliteli bir görüntüdür. Bunu iyileştirmek için dar bölgeye sıkışmış parlaklık değerlerinin bütün aralığa açılması gerekir; iyileştirme yöntemleriyle görüntü yüksek kontrastlı hale getirilebilir. İdeal olan, görüntünün içinde hem siyah hem beyaz piksellerin bulunması, yani aralığın düzgün kullanılmasıdır. Hoca bunu polen görüntüsü üzerinden gösterdi: yüksek kontrastlı görüntüde polenlerin üzerindeki "susamlı ekmek" gibi noktalar seçilirken düşük kontrastlı görüntüde bu ayrıntılar görülemez.

## 7. Bilgisayarla Görmenin Uygulama Alanları

Hoca birkaç uygulama alanını sıraladı ve bunlarla sınırlı olmadığını vurguladı.

### 7.1 Akıllı belge tanıma

Tarayıcıdan geçirilmiş, üzerinde standart bir form bulunan bir kağıt düşünülsün. Taranan belge OCR (Optical Character Recognition) algoritmasından geçirilir ve görüntüden metne dönüşüm yapılır; böylece harflerin ve rakamların ASCII kodlarına ulaşılır ve belge bir resim olmaktan çıkıp metin haline gelir. Bu metin analiz edilerek hangi bölümlerde tarih, hangi bölümlerde sayı olduğu bulunur. Formda "order date", "date shipped" gibi bilinen başlıklar varsa bu başlıklar aranıp altındaki tarih bilgisi çıkarılır, biçimi çözümlenir ve bilgisayarın anlayacağı hale getirilerek bir işlemde kullanılır. Buna akıllı belge tanıma (intelligent document recognition) denir. Rutin işleri elle yapılmaktan çıkarıp hızlı ve doğru biçimde bilgisayara yaptıran robotik süreç otomasyonu da bu amaçla kullanılır.

### 7.2 Biyometrik tanıma

Parmak izi, iris, yüz, ses, el şekli, imza ve el yazısı üzerinden kişileri ayırt etme ve tanıma işlemleri biyometrik tanımadır. Hoca parmak iziyle iki farklı uygulamayı karşılaştırdı (ekrandan, 01:45:00):

| | Kimliklendirme (identification) | Kimlik doğrulama (authentication) |
|---|---|---|
| Soru | "Ben kimim?" (Who am I?) | "Söylediğim kişiyim" (I am who I say I am) |
| Girdi | Yalnız parmak izi | Ad/kimlik (Name/ID) ve parmak izi |
| Eşleştirme | 1'e N, veri tabanındaki bütün izlerle | 1'e 1, yalnız o kişinin kayıtlı iziyle |
| Çıktı | Kimlik (ID) | Evet/Hayır |

Kimliklendirmeye örnek, bir olay yerinden toplanan parmak izinin kayıtlı parmak izleri veri tabanıyla karşılaştırılarak sahibinin bulunmaya çalışılmasıdır: bir iz $N$ izle karşılaştırılır. Kimlik doğrulama ise güvenlik amacıyla kullanılır; örneğin bir iş yerine parmak iziyle giriş yapılıp giriş-çıkış saatlerinin tutulması. Burada kişi önce kim olduğunu söyler, sistem onun önceden kaydedilmiş iziyle birebir karşılaştırma yapar; işlem daha kısa sürer ve sonuç hızlı döner.

Parmak izi kullanmanın kimlik kartına göre avantajı, kart başkasına verilip onun yerine okutulabilirken biyometrik tanımlayıcının kişinin üzerinde taşıdığı benzersiz bir özellik olması ve başkasınca kullanılamamasıdır. Bu yüzden daha güvenlidir; birinin başkasının yerine oy kullanmasını engellemek için parmak iziyle oylama yapılması da buna örnektir.

### 7.3 Hava fotoğrafları ve trafik izleme

Hava fotoğrafları coğrafi bilgi sistemlerinde, kent güvenliğinde ve kentteki yapılaşmanın takibinde kullanılır; görüntüler arasındaki değişimlere bakılarak binalarda değişiklik olup olmadığı yorumlanabilir. Trafik kameraları araçları takip etmek, hız tespiti yapmak ve aracın şeridinde gidip gitmediğini kontrol etmek için yaygın olarak kullanılır (ekrandan, 01:50:00). Her kameranın başına bir insan oturtup gözle takip etmek çok yorucu olduğundan bu işler bilgisayar yardımıyla yapılır.

### 7.4 Spor ve derinlik kameraları

Sporda oyuncuların performansını ölçmek için topla ne kadar temas ettikleri, topa ne kadar sahip oldukları ve saha içindeki hareketleri görüntüden izlenebilir. Örneğin antrenmanda penaltı atışlarında kalecinin hangi durumlarda topu yakalayabildiği analiz edilerek oyuncunun başarısını artıracak teknikler önerilebilir. Microsoft Kinect gibi derinlik kameraları da bu alanda bir örnektir; sonrasında yeni kameralar da geliştirilmiştir.

### 7.5 Yüz bulma, yüz tanıma ve yüz ifadesi tanıma

Yüz bulma (face detection) eski bir uygulamadır ve artık fotoğraf makinelerinde bile vardır. Yüz bulma, yüz tanıma (face recognition) ve yüz ifadesi tanıma (facial expression recognition) ayrı problemlerdir. Yüz tanıma oldukça başarılıdır ama insanlar saç şekli, gözlük, sakal ve bıyık gibi etkenlerle görünüşlerini hızla değiştirebildiği için zorlayıcı unsurlar vardır; sistemlerin başarısı artsa da herkesi yakalayamazlar.

Yüz ifadesi tanımada nötr duruş dışında farklı duyguların insan yüzünden anlaşılması hedeflenir. Mutlu, şaşkın ve kızgın gibi üç-dört ifade görece kolay ayrılır; korkmuş, bezgin ya da tiksinmiş gibi ifadeler ise birbirine çok benzer. Örneğin tiksinme ifadesi kişiden kişiye farklılık gösterebilir ve üzüntüye ya da bezginliğe çok benzeyebilir. Hoca görüntüye ses bilgisinin eklenmesinin başarıyı artırabileceğini düşündüğünü söyledi.

<!-- BELİRSİZ: hoca "nötr dışında yedi farklı duygu" dedi; slayttaki ifade listesi karelerde görülmedi. -->

### 7.6 El duruşu ve el hareketi tanıma

El duruşu (hand posture) ve el hareketi (hand gesture) tanıma, işaret dili tanımada kullanılır (ekrandan, 01:55:00). İşitme engelli bireylerin kullandığı işaret dili her ülkede farklıdır. İşaret dilinde her kelimenin bir hareket karşılığı vardır; örneğin "üşümek", eller titriyormuş gibi bir hareketle anlatılır. Özel adlar gibi bazı kelimeler ise harf heceleme (fingerspelling) ile anlatılır; A'dan Z'ye her harfin bir el şekli vardır. Bazı harfler şekle kolay ilişkilendirilemez, ama Türk işaret dilinde harfler büyük ölçüde şekillerine benzer; örneğin B harfi iki yuvarlakla gösterilir.

Bu teknikler akıllı insan-bilgisayar arayüzlerine (smart human-computer user interfaces) dönüşebilir: araya bir bilgisayar yerleştirilerek işitme engelli bir bireyin karşısındakiyle iletişimi kolaylaştırılır, hareketler sese ya da yazıya çevrilir. İşitme engelli bireyler hastane ya da mahkeme gibi yerlerde çevirmene ihtiyaç duyar; bu işi bir cep telefonunun yapması hayatlarını çok kolaylaştırır. Yazarak anlaşmak iletişimi çok yavaşlattığı için tercih edilmez.

### 7.7 İnsan aktivitesi tanıma

Kentlerde ve parklarda yerleştirilmiş kameralar üzerinden insanların aktiviteleri takip edilebilir ve anormal davranış olup olmadığı izlenebilir. Yapılan aktiviteyi anlayan yazılımlar üzerinde çalışılmaktadır.

### 7.8 Tıbbi uygulamalar

Tıbbi alanda doğrudan fotoğraftan cilt kanseri teşhisine ve mamografi görüntülerinde meme kanseri tespitine yönelik sistemler geliştirilmiştir (ekrandan, 02:00:00). Hoca bu alandaki veri kaynaklarına da değindi:

- **grand-challenge.org:** Yarışmalara ait veriler yayımlanır ve bu verilerin büyük çoğunluğu (hocanın ifadesiyle yaklaşık %90'ı) sağlık alanındandır. Sağlıkta veriye ulaşmak kolay olmadığından bu yarışma verileri bir kapıdır; küçük çaplı veriler üzerinde kavram kanıtlama (proof of concept) çalışmaları yapılıp yapılabilirlik görülebilir.
- **İnme veri seti:** Teknofest 2021 yarışması için beyin BT görüntülerinde inme tespiti amacıyla bine yakın örnekten oluşan bir veri toplanmış, bir BT kesitinde inme bölgesinin piksel bazında bölütlenmesi istenmiştir. Lezyonları radyologlar işaretlemiştir. Bu veri seti Sağlık Bakanlığı'nın açık veri portalında yayımlanmıştır ve tez ya da yayın gibi çalışmalarda kullanılabilir.
- **Abdominal görüntüler:** 2022 yarışmasında karın bölgesi kesitlerinde apandisit, pankreatit, böbrek taşı gibi yedi farklı hastalık için hastalıklı bölgenin sınırlayıcı kutuyla işaretlenmesi istenmiştir; bu verinin de aynı portalda paylaşılacağı söylendi.
- **Dijital patoloji:** Melanom (bir cilt kanseri türü) patoloji görüntüleri üzerinden kanser evresinin tahmini gibi problemler. Bir patoloğun tek hasta için rapor yazması yaklaşık 60-90 dakika sürebilir; dijital tarayıcılarla 40 kat büyütülmüş görüntülerin kaydedilip yardımcı araçlarla değerlendirilmesiyle bu süre 15-20 dakikaya inebilir. Dijital ortama taşınmış görüntüler farklı şehir ya da ülkelerdeki uzmanların ortak değerlendirme yapmasına da olanak verir.

<!-- BELİRSİZ: altyazıda 2022 yarışmasının görüntüleri için "MR görüntüleriydi galiba" deniyor; görüntü türü kesin değil. -->

Bölütleme gibi işler eğiticili öğrenme (supervised learning), yani etiketli veri gerektirir. Hoca sağlık alanında bilgisayar destekli tanı (computer-aided diagnosis) sistemlerinin henüz az yapıldığını, bunun önemli sebebinin veriye erişim olduğunu söyledi.

> **Hocanın vurgusu:** Herhangi bir işe girmeden önce elinizde sağlam, işaretlenmiş, kaliteli bir veri olup olmadığına bakın; yoksa çok zorlanırsınız. Verinin hazırlanması tek başına bir yıl sürebilir.

## 8. Nesne Tanımanın Tarihçesi: SIFT, HOG, Pascal VOC ve ImageNet

### 8.1 Geleneksel öznitelikler

Bilgisayarla görmede ilk zamanlardaki geleneksel çözümlerde SIFT gibi yöntemler kullanılıyordu. Bu yöntemler görüntü döndürülse ya da farklı açılardan bakılsa da tanımada kullanılabilecek öznitelikler çıkarmayı hedefler, ama çok yavaştır. Artık bu yöntemlere ihtiyaç duymadan evrişimli sinir ağlarıyla aynı işler hızlıca yapılabilmektedir.

HOG (Histogram of Oriented Gradients) öznitelikleri, görüntüdeki yayaları tespit etmek (pedestrian detection) amacıyla 2005 yılında CVPR'da yayımlanan bir çalışmada kullanılmıştır. Hoca bu özniteliklerin artık elle çıkarılmasına gerek kalmasa da yöntemdeki bazı fikirlerin başka noktalarda işe yarayabileceğini, bu yüzden ilerleyen haftalarda HOG'un ne olduğunu, ne işe yaradığını ve nasıl çıkarıldığını yaklaşık 20 dakika anlatacağını söyledi.

> **Ders sonrası not:** Hoca SIFT'in açılımını "Shift-Invariant Feature Transform" diye söyledi; doğrusu Scale-Invariant Feature Transform (ölçekten bağımsız öznitelik dönüşümü). Ayrıca 2005 tarihli HOG çalışmasını "neredeyse bundan 10 sene önce" diye andı; ders tarihine göre büyük olasılıkla yaklaşık 18 yıl önce yapılmıştır.

### 8.2 Pascal VOC yarışması

Derin öğrenmeye geçişte ilk önemli yarışmalardan biri, 2006-2012 yılları arasında düzenlenen Pascal Visual Object Challenge'dır (ekrandan, 02:05:00). Her sınıf için belli sayıda örnek verilerek 20 nesne sınıfı için bir tanıma sistemi geliştirilmesi istenmiştir. Slayttaki 20 sınıf şunlardır: uçak, bisiklet, kuş, tekne, şişe, otobüs, araba, kedi, sandalye, inek, yemek masası, köpek, at, motosiklet, insan, saksı bitkisi, koyun, kanepe, tren, TV/monitör.

Hocanın anlattığına göre 2012 yıllarında ortalama hassasiyet (average precision) yüzde kırklar seviyesinde kalmış, en iyi tanınan sınıf (büyük olasılıkla uçak) yaklaşık %65 başarıya ulaşmıştır.

<!-- BELİRSİZ: başarı grafiğinin olduğu slayt karelerde görülmedi; değerler altyazıdan alındı. -->

### 8.3 ImageNet yarışması

ImageNet Large Scale Visual Recognition Challenge (ILSVRC), görüntü sınıflandırma yarışmasıdır. Pascal'daki 20 sınıf yerine 1000 farklı nesne sınıfı vardır ve neredeyse her sınıf için binden fazla örnek toplanmıştır. Yarışma 2010'dan 2015'e kadar her yıl düzenlenmiştir.

Değerlendirme şöyle yapılır: örneğin bir görüntüde davul (steel drum) vardır ve etiketleyenler doğru etiketi (ground truth) "steel drum" olarak belirlemiştir.

- **Top-1:** Tek tahmin hakkı vardır; tahmin doğru etiketle örtüşürse doğru sayılır.
- **Top-5:** Beş tahmin yapılır; doğru etiket bu beşin içindeyse doğru sayılır. Beş tahminin hiçbiri "steel drum" değilse sınıflama başarısızdır.

Hata oranlarının yıllara göre gelişimi:

- 2012'de AlexNet mimarisiyle (Krizhevsky ve arkadaşları) ilk derin öğrenme uygulaması ortaya çıktı ve yaklaşık %25 olan hata oranını yaklaşık %16'ya düşürdü.
- Sonraki yıllarda VGGNet, GoogLeNet ve ResNet kullanan gruplar geldi.
- 2015'te ResNet'i geliştiren grup hata oranını %3,57'ye düşürdü ve yarışma bu noktada sonlandırıldı.

> **Ek bilgi (derste anlatılmadı):** ImageNet tarihçesinde verilen hata oranları genellikle top-5 hata oranıdır. %3,57 değeri, ImageNet görevinde insan performansı için verilen yaklaşık %5'lik tahminin altındadır.

## 9. Nesne Tespiti, Görüntü Altyazılama ve CNN

### 9.1 Görüntü altyazılama

Görüntü altyazılamada (image captioning) görüntüde tespit edilen nesneler bir başlık ya da cümleyle ifade edilir, yani görüntü metne dönüştürülür (ekrandan, 02:10:00). Slayttaki örnekte her sınırlayıcı kutu ayrı bir cümleyle betimlenmiştir: "a man on a skateboard", "man riding a bicycle", "orange cone on the ground", "two people riding a skateboard", "red helmet on the man", "skateboard on the ground", "white shirt with red and white stripes", "orange and white cone", "trees are behind the people".

### 9.2 Evrişimli sinir ağları

Derin öğrenmede geliştirilen evrişimli sinir ağlarında konvolüsyon katmanı, ReLU katmanı ve pooling işlemi art arda uygulanarak karmaşık özniteliklerin tespiti mümkün hale gelmiştir. Bu karmaşık öznitelikler insan gözünün ya da düşüncesinin türetemeyeceği öznitelikler olduğu için daha başarılı sonuçlar üretilmiştir. AlexNet mimarisi giriş için örnek olarak anılmış, ayrıntılar ilerleyen haftalara bırakılmıştır.

Hoca son olarak günlük hayattan bir örnek verdi: bir bankacılık uygulamasında telefon kamerası yüzün etrafında döndürülerek yüz tanıma yapılmaktadır. Bu tür uygulamaların hepsi ticarileşmiş bilgisayarla görme uygulamalarıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:44:34; ekrandan, 01:45:00): Parmak izi ile kimliklendirme (fingerprint identification) ve kimlik doğrulama (fingerprint authentication) arasındaki fark nedir?

> **Cevap (derste verildi):** Kimliklendirmede kişinin kim olduğu bilinmez; alınan parmak izi veri tabanındaki bütün izlerle karşılaştırılır (1'e N) ve eşleşen kimlik döndürülür ("Ben kimim?"). Kimlik doğrulamada kişi önce kim olduğunu (ad ya da kimlik) söyler; alınan iz yalnız o kişinin kayıtlı iziyle karşılaştırılır (1'e 1) ve sonuç evet/hayır olur ("Söylediğim kişiyim"). Derste bir öğrenci farkı doğru açıkladı; hoca ikinci söylenenin identification, birincinin authentication olduğunu belirtti.

**Soru 2** (derste sözlü, 01:47:02): Bir iş yerine girişte kimlik kartı yerine parmak izi kullanmanın avantajı nedir?

> **Cevap (derste verildi):** Bir öğrenci kopyalanmasının daha zor olduğunu söyledi. Hoca asıl avantajın şu olduğunu açıkladı: kart başkasına verilip onun yerine okutulabilir, ama biyometrik tanımlayıcı kişinin üzerinde taşıdığı benzersiz bir özelliktir ve başkası onun yerine kullanamaz. Bu yüzden daha güvenlidir; parmak iziyle oylama da birinin başkasının yerine oy kullanmasını engellemek için yapılır.

## Dersin Toparlaması

Bu ilk derste bilgisayarla görmenin amacı (makineye görme duyusu kazandırmak) ve dönem boyunca izlenecek yol tanıtıldı: önce klasik görüntü işleme (parlaklık dönüşümü, filtreleme, türev operatörleri, eşikleme, morfoloji, Hough dönüşümü, ilgi noktaları), ardından derin öğrenme (CNN, aktivasyonlar, düzenlileştirme, transfer öğrenme). Bir bilgisayarla görme sisteminin bileşenleri, dijital görüntünün örnekleme ve nicemleme ile nasıl oluştuğu ve görüntü işleme adımlarının bilgi tabanı etrafındaki akışı anlatıldı. Gamma düzeltmesi ve histogram örnekleriyle iyileştirmenin ne demek olduğu sezgisel olarak gösterildi; sınıflandırma, tespit ve bölütleme arasındaki fark netleştirildi.

Dersin ikinci yarısında belge tanımadan biyometriye, trafik izlemeden işaret dili ve tıbbi görüntü analizine kadar uygulama alanları örneklendi; sağlık alanındaki açık veri kaynakları ve etiketli verinin önemi vurgulandı. Son olarak SIFT ve HOG gibi geleneksel özniteliklerden Pascal VOC ve ImageNet yarışmaları üzerinden AlexNet ve ResNet'e uzanan gelişim özetlendi. Sonraki derste Python ve NumPy'a giriş ile görüntü oluşumu ve dosya biçimleri işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
