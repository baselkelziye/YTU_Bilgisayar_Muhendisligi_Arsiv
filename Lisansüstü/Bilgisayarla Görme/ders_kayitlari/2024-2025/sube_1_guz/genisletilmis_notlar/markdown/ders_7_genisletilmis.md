# Ders 7 Genişletilmiş Notu: Makale ve Proje Sunumları: Derin Ağ Görselleştirme, Transformer Açıklanabilirliği, ConvNeXt ve ViperGPT

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Metin İşleyen Derin Ağların Görselleştirilmesi
- 3. Transformer Modellerde Karar Sürecinin Açıklanması
- 4. Kararsız 3B Akışların Doku Tabanlı Görselleştirilmesi
- 5. Proje: Manim ile Sinir Ağı Eğitiminin Görselleştirilmesi
- 6. ConvNeXt: 2020'ler için bir ConvNet
- 7. ViperGPT: Python Kodu Üreterek Görsel Muhakeme
- 8. Talaşlı Üretimde Maliyet Tahmini için Açıklanabilir Yapay Zekâ
- 9. Derin Görselleştirmeyle Sinir Ağlarını Anlamak
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders, öğrencilerin seçtikleri makaleleri ya da kendi projelerini sunduğu bir oturumdur. Yedi sunum yapıldı. Sunumların çoğu aynı soruya farklı açılardan bakar: derin bir ağın içinde ne olup bittiğini nasıl görünür kılarız? Metin ağları için etkileşimli görselleştirme, Transformer'larda dikkat haritalarına dayalı açıklama, Grad-CAM ile maliyet tahmininin açıklanması ve evrişim ağlarının katmanlarını canlı izleme bu temanın örnekleridir. Bunların yanında modern bir evrişim mimarisi (ConvNeXt), dil modeliyle kod üreterek görsel soru cevaplayan bir sistem (ViperGPT) ve 3B akış görselleştirmesi sunuldu. Hoca bazı sunumlardan sonra çalışmanın ne hakkında olduğunu netleştiren sorular sordu; bu sorular ilgili bölümlerde ve "Örnek Sorular" bölümünde verilmiştir.

## 2. Metin İşleyen Derin Ağların Görselleştirilmesi

<!-- BELİRSİZ: Sistemin adı altyazıda "TNMVis", "TNLVS", "TNM-Wiz", "TNVis" gibi farklı biçimlerde geçiyor; karelerde adı görünmüyor. Bu notta TNNVis diye anılıyor. -->

### 2.1 Sorun ve arka plan

Derin sinir ağları çoğu zaman bir kara kutu gibi çalışır: girdiyi verir, çıktıyı alırız, ama aradaki katmanlarda neyin neye tepki verdiğini göremeyiz. Sunulan sistem, metin işleyen ağlar için bu sorunu hafifletmeyi amaçlar.

Önce iki temel yapı hatırlatıldı. Tam bağlı (fully connected) ağda her katman kendinden sonraki katmana tam bağlıdır; her düğüm bir önceki katmandaki bütün düğümlerle bağlantılıdır (ekrandan, 00:05:00). Metin işlerken giriş katmanına kelimeler ya da karakterler gömme olarak verilir, son katmandan karar çıkar; sunulan makalede bu karar bir etikettir. Metin için CNN'de ise filtreler ve öznitelik haritaları metindeki yerel örüntüleri yakalar, ardından max pooling ile özetlenir ve tam bağlı katmanlara geçilir. Bu yaklaşım belirli konumlardaki n-gram benzeri yapıları yakaladığı için metin analizinde etkilidir.

Makaledeki örnek görev kelime türü etiketlemedir (part-of-speech tagging, POS). Kelime karakter gömmelerine dönüştürülerek girilir; evrişim, max pooling ve tam bağlı katmanlardan geçer; çıkışta kelimenin isim mi, fiil mi vb. olduğu sınıflandırılır. Toplam 27 etiket vardır.

Daha önceki görselleştirme çalışmaları iki gruba ayrıldı:

- Bir düğümü ya da filtreyi neyin tetiklediğini renk haritalarıyla gösteren çalışmalar; metinde hangi kelime ya da karakterin hangi aktivasyonu güçlü biçimde devreye soktuğu görülebilir.
- Nokta tabanlı (yüksek boyutlu temsil vektörlerini ya da nöronları 2-3 boyutlu noktalara indirgeme) ve ağ tabanlı (düğüm-bağlantı diyagramlarıyla katmanları ve bağlantıları gösterme) görselleştirmeler. Ağ tabanlı yaklaşımlar ölçek büyüdükçe ciddi karmaşaya yol açar.

### 2.2 Sistemin temel işlevleri

Sistem hem bir düğüm-bağlantı diyagramını hem de bir matris gösterimini birlikte kullanarak ağın yapısını ve aktivasyon değerlerini gösterir. Kullanıcı katmanları, nöronları, filtreleri ve kenarları renklendirerek inceleyebilir, eşikleyebilir ve sadeleştirebilir. Slayttaki beş temel işlev şunlardır (ekrandan, 00:10:00):

- **Renklendirme (coloring):** aktivasyon değeri pozitifse kırmızı, negatifse mavi gösterilir.
- **Eşikleme (thresholding):** belirli aralık dışındaki düğüm ve kenarlar gizlenerek görsel kalabalık azaltılır.
- **İnceleme (inspection):** seçilen tek bir düğümün gelen ve giden bağlantıları vurgulanır; bağlantıların ağırlığı ve toplam aktivasyona katkısı görülür.
- **İçgörü sorgusu (insight query):** metinde hangi karakterlerin ya da kelimelerin belirli bir düğümü etkinleştirdiği geri izlenir (özellikle CNN'de). Örneğin bir düğümün belirli harflere ya da hecelere duyarlı olduğu keşfedilebilir.
- **İpucu kutuları (tooltips):** fareyle bir kenarın ya da düğümün üstüne gelince ağırlık, bias ve aktivasyon değerleri anlık gösterilir.

### 2.3 Modlar

- **Girdi modu:** tek bir girdi (örneğin bir kelime) verilir ve katmanların nasıl etkinleştiği anlık izlenir.
- **Animasyon modu:** bir girdi kümesi tanımlanır (örneğin yüz kelime ya da yüz isim). Sistem bunları sırayla vererek aktivasyonların zaman içinde nasıl değiştiğini gösterir; böylece ağın benzer girdilere tutarlı tepki verip vermediği görülür.
- **Karşılaştırma modu:** iki farklı aktivasyon deseni yan yana getirilir. Örneğin isim ve fiil gruplarının hangi katmanda daha çok ayrıştığı renk farklarından görülür.

### 2.4 Ölçeklenebilirlik

Büyük ağlarda görselleştirme zorlaşır; sistem bunun için ek araçlar sunar:

- **Kümeleme:** evrişim katmanında benzer öznitelik haritaları k-means ile gruplanır.
- **Sıkıştırma:** benzer aktivasyon gösteren satırlar birleştirilir; sıkıştırılmış bir satır açılınca içindeki satırlar görülür.
- **Düğüm ve katman özetleme:** tam bağlı katmanlarda benzer aktivasyonlu düğümler birleştirilir. İstenirse bütün katman tek satıra indirilir; içindeki nöronlar küçük bloklarla kodlanır ve hangi kısımların gerçekten etkin olduğu görülür.

### 2.5 Kullanım senaryoları

Makalede üç senaryo gösterildi:

1. **Tam bağlı POS modeli:** gizli katmanlardaki ağırlıkların çoğu negatiftir. Yazarlar bunu, modelin kelimenin ne olduğunu seçmekten çok ne olmadığını elediği, yani eleme temelli bir davranış gösterdiği biçiminde yorumlar.
2. **İsim-fiil karşılaştırması:** bir CNN POS modeline isim ve fiil örnekleri ayrı ayrı verilip karşılaştırma modunda incelenir. En belirgin fark max pooling katmanında oluşur; son katmanda bu ikiliyi ayırmak için az sayıda düğüm yeterlidir.
3. **Büyük CNN POS modeli:** 1200 öznitelik haritalı ve iki büyük tam bağlı katmanlı bir modelde öznitelik haritalarının çoğunun sıfır aktivasyon verdiği görülür. Bu da modelin gereğinden büyük olabileceği, gereksiz parametre içerdiği fikrine götürür (ekrandan, 00:15:00). Şekilde 12 kümeli öznitelik haritası desenleri ve açılmış ilk iki küme gösterilir.

Sonuç olarak sistem, düğüm-bağlantı ve matris tabanlı iki görselleştirmeyi etkileşimlerle birleştirerek ağı daha şeffaf hale getirir. Gelecek çalışma olarak tekrarlayan ağlara (RNN, LSTM, GRU) genişletilmesi planlanmaktadır.

## 3. Transformer Modellerde Karar Sürecinin Açıklanması

### 3.1 Transformer'lar görüntüde nasıl kullanılır?

Sunum planı şöyleydi: Transformer'ların resim girdileriyle nasıl uygulandığı, dikkat mekanizması, karar süreçlerinin önemi, makaledeki diğer yöntemler, önerilen yöntem ve deneysel sonuçlar (ekrandan, 00:20:00).

Transformer'lar yalnız doğal dil işlemede değil, bilgisayarla görmede de yaygındır. NLP'de cümle tokenlara ayrılır, her token sabit uzunlukta bir vektöre (gömme) dönüştürülür, bu vektörler dikkat mekanizmasına ve ardından sinir ağı katmanlarına gönderilir. Görüntüde aynı mantıkla resim parçalara (patch) bölünür, her parça tek boyutlu bir vektöre dönüştürülüp gömme olarak kullanılır.

Bir Transformer mimarisinde birden çok dikkat aşaması vardır ve her biri bir matristir. Dilde bu matris bir kelimenin cümledeki diğer kelimelerle ilişkisini gösterir; görmede ise resmin hangi bölgelerinin karar sürecinde daha önemli rol oynadığını gösterebilir. Dikkat matrisleri sorgu (query), anahtar (key) ve değer (value) matrislerinin çarpımıyla hesaplanır. Dikkat mekanizması ve ağırlıkların paralel hesaplanabilmesi, Transformer'ların bu kadar yaygınlaşmasının başlıca nedenleridir.

Dikkat matrisleri modelin neye önem verdiğini zaten ifade ettiği için, karar sürecini açıklamak için doğrudan bu matrislerden yararlanılabilir. Karar süreçlerini anlamak, modelde hata ayıklamak ve daha iyi ince ayar (fine-tuning) yapmak için önemlidir.

### 3.2 Ham dikkat (raw attention)

Ham dikkat yalnızca bir dikkat haritasına ya da bir katmandaki dikkat haritalarının ortalamasına dayanır (ekrandan, 00:25:00). Önce çok başlı dikkatteki (multi-head attention) başların ortalaması alınır, ardından her pikseli temsil eden değerlerin ortalaması kullanılır. En basit yöntemdir. Slayttaki kısıtlar:

- Derin katmanlardaki anlamsal bilgiyi göz ardı eder. Modelin ortalarına ve sonuna doğru gelen dikkat haritaları, ileri beslemeli katmanlardan geçmiş olduğu için daha anlamsal bilgi taşır; basit ortalama bunu kaybeder.
- Sınıfa özgü değildir. Gradyan ya da ilgililik skoru hesaplanmadığı için, bir resimde hem kedi hem köpek varsa ikisinin önemli piksellerini ayrı ayrı gösteremez.
- Dikkat değerlerinin basit ortalamasını aldığı için önemli sinyalleri bulanıklaştırabilir.

### 3.3 Rollout

Rollout yöntemi de gradyan kullanmaz. Yine önce başların ortalaması alınır, ama sonra katmanların dikkat matrisleri ortalanmak yerine birbiriyle matris çarpımıyla birleştirilir. Avantajı hızlı hesaplanmasıdır. Dezavantajı, matrisler çarpılırken oluşan negatif ve pozitif katkıları ayırt edememesidir.

### 3.4 Katman bazlı ilgililik yayılımı (LRP)

LRP modelin sonundaki çıktı ilgililiğini geriye doğru yayarak, resimdeki piksellerin hangi kısımlarının daha önemli olduğunu gösterir. Sunumda bu yöntemin de sınıfa özgü olmadığı ve negatif-pozitif katkıları ayıramadığı söylendi. Standart LRP yalnız pozitif ağırlıklı ilgililiğe sahip elemanları dikkate alacak biçimde tasarlanmıştır; Transformer mimarilerinde ise negatif katkılar da bulunduğu için bunları ayırt edemez.

### 3.5 Önerilen yöntem

Öğrenci makaleyi ekrana açarak önerilen yöntemin özelleştirmelerini gösterdi (ekrandan, 00:30:00). Transformer'larda iki öznitelik tensörünü birbirine karıştıran iki işlem vardır: atlamalı bağlantılar (skip connections) ve matris çarpımları (örneğin dikkat modüllerinde). Bu işlemlerde ilgililik iki girdi tensörüne de yayılmalıdır. İki tensör $u$ ve $v$ için ilgililikler

$$R_j^{u^{(n)}} = \mathcal{G}(u, v, R^{(n-1)}), \qquad R_k^{v^{(n)}} = \mathcal{G}(v, u, R^{(n-1)})$$

biçiminde hesaplanır ve hem pozitif hem negatif değerler üretir. Matris çarpımında korunumun bozulması ve atlamalı bağlantıların sayısal sorunlarını gidermek için yöntem şu normalleştirmeyi uygular:

$$\bar{R}_j^{u^{(n)}} = R_j^{u^{(n)}} \frac{\left|\sum_j R_j^{u^{(n)}}\right|}{\left|\sum_j R_j^{u^{(n)}}\right| + \left|\sum_k R_k^{v^{(n)}}\right|} \cdot \frac{\sum_i R_i^{(n-1)}}{\sum_j R_j^{u^{(n)}}}$$

$$\bar{R}_k^{v^{(n)}} = R_k^{v^{(n)}} \frac{\left|\sum_k R_k^{v^{(n)}}\right|}{\left|\sum_j R_j^{u^{(n)}}\right| + \left|\sum_k R_k^{v^{(n)}}\right|} \cdot \frac{\sum_i R_i^{(n-1)}}{\sum_k R_k^{v^{(n)}}}$$

Korunum kuralı ve başlangıç ilgililiğiyle her $n$ katmanı için $\sum_i R_i^{(n)} = 1$ elde edilir. Başlangıçta $R^{(0)}$, hedef sınıfı gösteren one-hot vektördür; bu da yöntemi sınıfa özgü yapar. Sunum süre dolduğu için deneysel sonuçlara geçilmeden kapandı.

> **Ek bilgi (derste anlatılmadı):** Ekrandaki formüller ve "non parametric relevance propagation" başlığı, büyük olasılıkla Chefer, Gur ve Wolf'un 2021 tarihli "Transformer Interpretability Beyond Attention Visualization" makalesine aittir. Bu yöntemde ilgililik haritaları dikkat gradyanlarıyla ağırlıklandırılıp katmanlar boyunca birleştirilir.

## 4. Kararsız 3B Akışların Doku Tabanlı Görselleştirilmesi

### 4.1 Sorun

Sunulan makale, gerçek zamanlı adveksiyon ve hacimsel aydınlatma ile kararsız (zamanla değişen) 3B akışların doku tabanlı görselleştirilmesi üzerinedir. 3B akış görselleştirmesinde iki temel zorluk vardır:

- **Hesaplama karmaşıklığı:** 3B ızgara üzerindeki hesaplamalar çok yüksek işlem gücü ister. Gerçek zamanlı görselleştirme için GPU tabanlı hızlandırma gibi verimli yöntemler gerekir.
- **Görsel algı sorunları:** temel emisyon-absorpsiyon modeliyle üretilen görselde parçacık izleri örtüşür; hangi izin önde, hangisinin arkada olduğu anlaşılmaz, görsel karmaşa oluşur.

### 4.2 Çözüm bileşenleri

Slayttaki görselleştirme teknikleri şunlardır (ekrandan, 00:35:00):

1. **Doku adveksiyonu:** 3B mantıksal belleğin 2B fiziksel belleğe haritalanması, gerçek zamanlı animasyon imkânı, GPU tabanlı hızlı hesaplama. Haritalama ortadaki bir arama tablosuyla (lookup table) yapılır: solda 3B mantıksal bellek, sağda 2B fiziksel bellek bulunur.
2. **Aydınlatma yöntemleri:** gradyan tabanlı aydınlatma, çizgi tabanlı aydınlatma, gerçek zamanlı hacim görüntüleme. Karşılaştırma şeklinde (a) temel emisyon-absorpsiyon, (b) gradyan tabanlı, (c) çizgi tabanlı aydınlatma görülür; aydınlatmalı görüntülerde akış yapısı ve çizgiler belirginleşir.
3. **Algı odaklı görselleştirme:** sıcak-soğuk gölgelendirme, hale (halo) efektleri ve derinlik ipuçları 3B akışın daha iyi algılanmasını sağlar. Özellik tabanlı yaklaşımda akışın önemli bölgeleri vurgulanır, ilgi çekmeyen bölgelerde görsel karmaşa azaltılır.

### 4.3 Avantajlar, örnekler ve sınırlar

Avantajlar üç başlıkta toplandı: büyük veri setlerinde bile etkileşimli kare hızları (performans), aydınlatma teknikleriyle iyileşen derinlik algısı (görsel kalite), kararlı ve kararsız akışlar için çalışma ve çoklu görselleştirme stilleri (esneklik). Örnek görsellerde bir tüp içindeki akışta yüksek ve düşük hızlı bölgeler farklı renklerle, bir akış veri setinde ve tornado veri setinde girdap çekirdeği ve çevresi farklı biçimlerde vurgulanmıştır. Otomotivde aerodinamik hız alanlarının görselleştirilmesi gerçek bir uygulama örneği olarak verildi.

Sınırlar: kesit yönünü değiştirmek yavaştır, kararsız akışlarda performans düşer, çok büyük veri setlerinde bellek erişimi sistemi yavaşlatabilir. Gelecek çalışmalar olarak GPU kümeleriyle paralel hesaplama, zamana bağlı büyük verilerin daha iyi yönetimi ve akış çizgisi gösteriminin iyileştirilmesi anılmıştır. <!-- BELİRSİZ: "İstitleme yönü" büyük olasılıkla kesit (slicing) yönü; "diz gelişimi" büyük olasılıkla disk/bellek erişimi -->

**Soru:** Bu makale ne hakkında; fiziksel bir akış gibi mi, örneğin akışkanlar fiziği gibi alanlarda kullanılabilir mi? <!-- BELİRSİZ: sorunun ikinci kısmı altyazıda bozuk ("Kraljana fizikçimi") --> **Cevap:** Öğrenci, yöntemin genel olarak hareketin söz konusu olduğu görsellerde, farklı parçacıkların hız gibi özelliklerini renklerle ayırt etmek için kullanıldığını söyledi.

**Soru:** Burada parçacıklar mı olması gerekiyor? **Cevap:** Öğrencinin gördüğü bütün örneklerde farklı parçacıkların özellikleri farklı renklerle vurgulanarak ayrıştırılıyor. Çizgi tabanlı aydınlatma çizgileri belirginleştirir, gradyan tabanlı aydınlatma parçacıkları birbirinden ayırır; sonuç renk gibi niteliklerle gösterilir.

> **Ek bilgi (derste anlatılmadı):** Bu başlıklı makale büyük olasılıkla Weiskopf, Schafhitzel ve Ertl'in IEEE TVCG'de 2007'de yayımlanan çalışmasıdır. Doku adveksiyonu, bir doku içindeki desenin hız alanı boyunca her karede ilerletilmesiyle akışın yoğun bir görüntüsünü üretir.

## 5. Proje: Manim ile Sinir Ağı Eğitiminin Görselleştirilmesi

Bu sunumda bir öğrenci kendi projesini anlattı. Python ve matematiksel animasyon kütüphanesi Manim kullanıldı. Veri seti olarak MNIST seçildi: elle yazılmış rakamlardan oluşan, $28 \times 28$ piksellik görüntüler.

### 5.1 İleri yayılım

İleri yayılımın matematiksel ifadesi "girdi çarpı ağırlık artı bias" biçimindedir ($z = w a + b$). Ağın yapısı şöyledir (ekrandan, 00:45:00):

$$784 \rightarrow 1024 \rightarrow 512 \rightarrow 256 \rightarrow 10$$

Girişte $28 \times 28 = 784$ nöron vardır, çünkü her piksel bir giriştir. Üç gizli katman sırasıyla 1024, 512 ve 256 nörondan oluşur. Çıkışta 10 rakam için 10 nöron vardır. Animasyonda tek bir çıktının hesaplanması gösterildi.

### 5.2 Geri yayılım

Geri yayılım animasyonunda model "7" girdisini tanımaya çalışır ama başta onu "1" sanar (ekranda "Wrong prediction!"). Geri yayılımla parametreler güncellendikçe "1" olasılığı düşer; birkaç güncellemeden sonra model "7" der ve sonraki güncellemelerde "7" olasılığı artar.

### 5.3 Gradyan inişi ve momentum

Gradyan inişi, bir kayıp yüzeyi üzerinde yuvarlanan bir topla gösterildi. Yüzey üç boyutlu bir uzayda tanımlandı: iki eksen parametreleri, üçüncü boyut kaybı temsil eder; yüzeyin sürekli olması için komşu değerlerin birbirinden kopuk olmaması gerekir. Top yüksek bir kayıp noktasından başlar ve en düşük noktaya doğru ilerleyerek minimumu bulur.

Ardından aynı animasyon önce momentumsuz, sonra momentumlu gösterildi. Momentumsuz topun hareketi koruma eğilimi yoktur; momentumlu top hareketini sürdürür ve bu sayede eyer noktalarından kaçabilir. Adım büyüklüğü değiştikçe topun hareketi de çok değişir. Son animasyonda topun seçebileceği farklı yollar (en iyi yol ve alternatifleri) gösterildi.

**Soru:** Optimizasyonu mu simüle ediyorsunuz? **Cevap:** Doğrudan gradyan inişi gösteriliyor.

**Soru:** Bu yüzey neyin yüzeyi; sizin kullandığınız ağın mı? **Cevap:** Yüzey kaybı temsil ediyor, ancak verilen rastgele değerlerle oluşturulmuş bir uzay; bir modelin gerçek değerleri henüz aktarılamadı.

**Soru:** Momentum miktarı gibi parametreler değişince ne oluyor? **Cevap:** Adım değiştikçe topun hareketi çok fazla değişiyor.

> **Ders sonrası not:** Sunumda MNIST'in 1994'ten beri var olduğu söylendi; MNIST büyük olasılıkla 1998'de yayımlanmıştır (daha eski NIST verilerinden türetilmiştir).

## 6. ConvNeXt: 2020'ler için bir ConvNet

### 6.1 Tarihsel arka plan

Slayttaki özet şöyledir (ekrandan, 00:50:00):

- **Derin öğrenmenin evrimi:** 2010'lu yıllar derin öğrenmenin hızla ilerlediği dönemdir; temel itici güç evrişimsel sinir ağlarıdır (ConvNet).
- **AlexNet ve ImageNet:** 2012'de AlexNet'in tanıtılması görsel tanımada "ImageNet anı" denen yeni bir çağı başlattı. ConvNet'ler yüz, nesne ve yaya gibi sınırlı kategorilerden çıkıp geniş çaplı görsel tanımanın temel yapı taşı oldu.
- **Vision Transformers (ViT):** 2020'de tanıtıldı ve görüntü sınıflandırmada büyük değişim yarattı. Ancak ViT'de ConvNet'lerdeki öteleme eşdeğerliliği gibi yerleşik önyargılar yoktur; bu nedenle nesne algılama gibi görevlerde zorlanır.
- **Swin Transformer:** hiyerarşik Transformer'lar, ConvNet'lerdeki kaydırmalı pencere gibi stratejileri yeniden kullanarak ViT'nin bu sorunlarını çözdü.

### 6.2 Modernleştirme yolu

ConvNeXt'in başlangıç noktası standart bir ResNet'tir. Amaç, ViT'nin tasarım özelliklerini benimseyerek ResNet'i güncellemek, ama dikkat mekanizması gibi karmaşık bileşenler kullanmamaktır. Öğrenci dikkat mekanizmasını, girdinin farklı kısımlarına dinamik olarak önem ağırlığı atayan ve bir öğenin diğer bütün öğelerle ilişkisini kuran sistem olarak tanımladı.

Modernleştirme adımları:

- **Makro tasarım:** aşamaların derinlik ve genişlik oranlarının ayarlanması.
- **ResNeXt tarzı yapı:** gruplandırılmış evrişim (grouped convolution).
- **Ters darboğaz (inverted bottleneck).**
- **Büyük çekirdek boyutu:** 7×7 gibi büyük çekirdekler, Transformer'daki küresel dikkate benzer bir etki sağlar.

### 6.3 Deneyler

ConvNeXt'in farklı boyutlarda varyantları vardır (T, S, B, L, XL); öğrenci bunu YOLOv8'in S, M gibi boyutlarına benzetti. ImageNet-1K ve ImageNet-22K deneylerinde %87,8 doğrulukla en üstte yer aldığı, daha az karmaşık bir tasarımla yüksek doğruluk ve hızlı çalışma sağladığı söylendi. Nesne algılama ve bölütlemede Mask R-CNN ve Cascade Mask R-CNN çerçeveleriyle denendi; AP box ve AP mask metriklerinde Swin Transformer'ı birçok durumda geride bıraktı.

ConvNet ve Transformer öğelerini birleştiren hibrit modeller de vardır, ancak ConvNeXt saf bir evrişim ağı olmasıyla onlardan ayrışır.

### 6.4 Sonuçlar

Slayttaki sonuçlar (ekrandan, 00:55:00):

- ConvNet'lerin basitliği korunarak Vision Transformer'larla rekabet edilebileceği gösterildi.
- Swin Transformer gibi karmaşık bileşenlere ihtiyaç duymadan daha basit bir yapıyla güçlü sonuçlar elde edildi.
- Evrişimsel yöntemlere dayalı güçlü tasarımlar görsel tanımada hâlâ önemli bir yere sahiptir.

**Soru:** Bu, ConvNeXt'in tanıtıldığı makale mi? **Cevap:** Evet; ConvNeXt'in tanıtıldığı ve diğer modellerle karşılaştırıldığı makale.

## 7. ViperGPT: Python Kodu Üreterek Görsel Muhakeme

### 7.1 Yaklaşım

Geleneksel görme-dil modellerinde bir model yapısı kurulur, eğitilir ve çıktı alınır; içerideki alt adımlar görülemez. ViperGPT farklı bir yol izler. Metin sorgusu, kod üretebilen büyük bir dil modeline (OpenAI Codex gibi) verilir ve model bir Python kodu üretir. Bu kod, daha önceden hazırlanmış görme modüllerinin (GLIP, MiDaS, X-VLM, BLIP-2 vb.) fonksiyonlarını ve metotlarını çağırır. Kod çalıştırılınca sorguda istenen görme görevi gerçekleşmiş olur. Yani dil modeli, hazır görme kütüphanelerini kullanarak her sorgu için küçük bir "görme programı" yazar.

Öğrencinin aktardığına göre yazarlar önce kütüphanelerin kodunun tamamını dil modeline vermeyi denemiş, ancak token sınırına takıldıkları için yalnız arayüzü (hangi metodun hangi girdiyi alıp hangi çıktıyı verdiği) vermişlerdir.

### 7.2 Video örneği

Sistem videoda da çalışır: kareler ayrılır ve aynı arayüz metotlarıyla işlenir. Ekrandaki örnek (ekrandan, 01:00:00):

Sorgu: "What did the boy do after he dropped the sparkles on the floor?"

Üretilen kod:

```python
def execute_command(video, question, possible_answers):
    video_segment = VideoSegment(video)
    drop_detected = False
    for i, frame in enumerate(video_segment.frame_iterator()):
        if frame.exists("boy") and frame.exists("sparkles") and \
                frame.simple_query("is the boy dropping the sparkles?") == "yes":
            drop_detected = True
            break
    if drop_detected:
        index_frame = i + 1
    else:
        index_frame = video_segment.num_frames // 2
    frame_of_interest = ImagePatch(video_segment, index_frame)
    boys = frame_of_interest.find("boy")
    if len(boys) == 0:
        boys = [frame_of_interest]
    boy = boys[0]
    caption = boy.simple_query("What is this?")
    info = {
        "Caption of frame after dropping the sparkles": caption,
    }
    answer = select_answer(info, question, possible_answers)
    return answer
```

Yürütmede düşürme olayı 25. karede bulunur, ilgilenilen kare 26 olur. Bu karede çocuk kırpılır, açıklaması "a child running with fire in his hands" çıkar ve seçeneklerden cevap "pick it up" seçilir.

### 7.3 Değerlendirme

Dört görev kullanıldı:

- **Görsel temellendirme (visual grounding):** bir görseldeki nesnelerin ya da alanların metinsel bir açıklamaya uygun biçimde belirlenmesi. Örneğin "yeşil elmayı işaretle" denince modelin o elmayı işaretlemesi beklenir.
- **Bileşimsel görüntü soru-cevap:** görüntüdeki nesneler, ilişkiler ve özellikler hakkında çok adımlı soruların doğru cevaplanması.
- **Dış bilgiye dayalı görüntü soru-cevap:** doğru yanıt için görselin ötesinde bir bilgi kaynağı (internet ya da dil modelinin eğitildiği bilgi) gerekir; arada dil modeli bulunduğu için bu mümkündür.
- **Videoda nedensel ve zamansal muhakeme:** videodaki olayların neden-sonuç ilişkilerinin ve zaman içindeki sıralamasının anlaşılması.

Geleneksel modellerle karşılaştırmada bir görevde 51,9 ile en yüksek doğruluğa ulaştığı, diğer karşılaştırmalarda da daha yüksek doğruluk elde ettiği söylendi. <!-- BELİRSİZ: 51,9 değerinin hangi göreve ait olduğu altyazıdan anlaşılmıyor; ilgili tablonun karesi yok -->

### 7.4 Avantajlar ve sınırlar

Avantajlar:

- Her adım açık bir Python kodu olduğu için adım adım izlenebilir ve hata ayıklanabilir; videoda her kareye girildiği ve her karede yapılan işlem görülür.
- Modülerdir: bir kütüphaneyi değiştirmek ya da yeni modül eklemek, dil modeline yeni modülün arayüzünü tanıtmakla yapılabilir.
- Eğitim gerektirmez; kullanılan kütüphanelerin sınırları içinde farklı görevlere uygulanabilir.

Sınırlar: kodun üretilip çalıştırılması uzun sürebildiği için gerçek zamanlı uygulamalarda yavaştır; dil modeli çok karmaşık programlar üretemeyebilir. Çalışma GPT-3 dönemi modelleriyle yapıldığı için daha yeni modellerle kapsamın genişlediği söylendi.

**Soru:** Buradaki olay biraz açıklanabilirlik mi oluyor? **Cevap:** Öğrenci, doğrudan bir görme modeli eğitip çıktı almak yerine kod üretmenin farklı bir yaklaşım olduğunu, modüler yapı ve her adımın görülebilmesi sayesinde bir hata olduğunda adımların tek tek çalıştırılabildiğini söyledi.

## 8. Talaşlı Üretimde Maliyet Tahmini için Açıklanabilir Yapay Zekâ

### 8.1 Sorun ve amaç

Son yıllarda derin öğrenmeye dayalı üretim maliyeti tahmin modelleri geliştirilmiştir. Ancak bunlar kara kutu gibi çalışır: maliyeti doğru tahmin etseler de maliyeti artıran ya da azaltan özellikleri kullanıcıya söyleyemezler. Sunulan çalışma, 3B derin öğrenme modelleriyle maliyet tahmini yapıp sonuçları görselleştirerek açıklanabilirlik sağlamayı amaçlar. Çalışma üç aşamadan oluşur: veri toplama ve ön işleme, 3B derin öğrenmeyle maliyet tahmini, tahminlerin açıklanması ve görselleştirilmesi.

### 8.2 Veri ve ön işleme

1006 parça toplanmış ve 34 kategoriye ayrılmıştır. Her parça için 3B CAD geometrisi, malzeme ve maliyet bilgisi vardır. Yapay zekâ ham CAD modellerini doğrudan anlayamadığı için iki aşamalı dönüşüm yapılır:

1. **Mesh dönüşümü:** CAD modelinin yüzeyleri üçgenlerle temsil edilen basit bir modele çevrilir.
2. **Nokta bulutu ya da voksel:** kullanılacak mimariye göre, nokta bulutunda her üçgen yüzeyin kütle merkezi bir nokta olarak alınır; vokselde mesh 3B ızgaraya bölünür ve her bölge küçük bir küple (voksel) temsil edilir. Voksel temsil, modelin hacimsel bilgisini de taşır.

Maliyet ve hacim değerleri geniş aralıklara yayıldığı için iki normalleştirme denenir: min-max ve logaritmik. Logaritmik normalleştirme dağılımı daha düzenli hale getirdiği için daha iyi sonuç verir. Malzeme bilgisi kategorik olduğu için one-hot vektörle verilir.

### 8.3 Deney tasarımı

Slayttaki deney bileşenleri (ekrandan, 01:10:00):

- 5 mevcut mimari: VoxNet, PointNet, Dering ve Tucker (2017), Williams vd. (2019), Ning vd. (2020); bunlara yazarların kendi mimarisi eklenince 6 mimari.
- 2 ön işleme: min-max normalleştirme, logaritmik normalleştirme.
- 3 kayıp fonksiyonu: MSE, MAE, MSLE.
- 3 girdi birleşimi: 3B CAD; 3B CAD + malzeme; 3B CAD + malzeme + hacim.

Bu da $6 \times 2 \times 3 \times 3 = 108$ model eder (ara adım eklendi). Kayıp fonksiyonları:

$$\text{MSE} = \frac{1}{N}\sum_{i=1}^{N}\left(y_i - \hat{y}_i\right)^2, \qquad \text{MAE} = \frac{1}{N}\sum_{i=1}^{N}\left|y_i - \hat{y}_i\right|$$

> **Ders sonrası not:** Slaytta MSLE, "MSE" etiketiyle ve $\frac{1}{N}\sum \log(1+y_i) - \log(1-\hat{y}_i)^2$ biçiminde yazılmıştı. Doğrusu $\text{MSLE} = \frac{1}{N}\sum_{i=1}^{N}\left(\log(1+y_i) - \log(1+\hat{y}_i)\right)^2$ biçimindedir: ikinci terimde de $1+\hat{y}_i$ vardır ve kare farkın tamamına uygulanır.

Eğitim ayarları: Adam optimizasyonu, öğrenme oranı 0,0001, batch boyutu 16, en fazla 1000 epoch; aşırı uyuma karşı erken durdurma. Veri %80 eğitim, %20 test olarak bölünür.

### 8.4 Önerilen model

Voksel girdisi (girdi 1) 3×3×3 filtreli beş evrişim katmanından geçer. Elde edilen öznitelikler malzeme bilgisi (girdi 2) ve hacim bilgisiyle (girdi 3) birleştirilip tam bağlı katmanlara verilir. Ağırlıklar Xavier yöntemiyle başlatılır, bias 0'dır. Aktivasyon fonksiyonu Leaky ReLU'dur ve $\alpha = 0{,}1$ seçildiği için negatif değerler de işleme girer. Çıktı tahmini maliyettir. <!-- BELİRSİZ: beş gizli katman söyleniyor ama boyut olarak yalnız dört sayı (2300, 150, 20, 16) duyuluyor; karesi yok -->

### 8.5 3B Grad-CAM ile açıklama

Tahmin edilen maliyet geri yayılımla hedef katmandaki her öznitelik haritasına iletilir ve her haritanın gradyanları alınır. Gradyanların ortalaması o haritanın maliyete etkisini gösteren ağırlıktır. Ardından öznitelik haritaları bu ağırlıklarla çarpılıp toplanarak 3B Grad-CAM haritası oluşturulur. Bu harita öznitelik haritasıyla aynı boyuttadır; kullanıcıya girdi üzerinde göstermek için interpolasyonla girdi boyutuna büyütülür (5'lik boyuttan 32'lik boyuta).

> **Ek bilgi (derste anlatılmadı):** Grad-CAM'in standart biçimi şöyledir: $\alpha_k = \frac{1}{Z}\sum_{i,j,l} \frac{\partial y}{\partial A^k_{ijl}}$ ve $L = \mathrm{ReLU}\left(\sum_k \alpha_k A^k\right)$. Burada $A^k$, $k$. öznitelik haritası, $y$ modelin çıktısı, $Z$ haritadaki eleman sayısıdır.

### 8.6 Sonuçlar

Performans iki ölçütle değerlendirildi: kök ortalama kare hata (RMSE) ve ortalama mutlak yüzde hata (MAPE). Her mimari için 108 model arasındaki en iyi sonuçlara göre önerilen model MAPE'de en iyi, RMSE'de en iyi ikincidir; ancak diğer mimariye göre yaklaşık 20 kat daha az parametre kullanır ve 6,7 saatlik eğitim süresini yaklaşık 20 dakikaya indirir. Korelasyon değerlerinde de (1'e en yakın olan en iyi) önceki beş mimariden daha iyidir.

Girdi birleşiminin etkisi (ekrandan, 01:15:00):

| Girdi | RMSE | MAPE (%) |
|---|---|---|
| Voksel | 10644,07 | 42,76 |
| Malzeme + hacim | 5287,54 | 48,07 |
| Voksel + hacim | 9249,08 | 41,12 |
| Voksel + malzeme | 1925,68 | 21,33 |
| Voksel + malzeme + hacim | 1290,41 | 8,76 |

Malzeme bilgisi voksele eklendiğinde MAPE %42,76'dan %21,33'e iner; bu yaklaşık %50'lik göreli bir iyileşmedir. Hacim bilgisi eklendiğinde ise yalnız %41,12'ye iner, yani malzeme bilgisi hacim bilgisinden çok daha etkilidir. Üçü birlikte en iyi sonucu verir.

> **Ders sonrası not:** Sunumda voksel + hacim için %41,2 ve "%3'lük" bir düşüş söylendi. Karedeki değer %41,12'dir; düşüş $42{,}76 - 41{,}12 = 1{,}64$ puan, göreli olarak yaklaşık %3,8'dir.

Normalleştirmede logaritmik yöntem özellikle MAPE'de daha faydalı, kayıp fonksiyonlarında ise mutlak hataya dayalı kayıp (MAE) önerilen modelde daha başarılı bulunmuştur.

### 8.7 İşleme özelliklerinin açıklanması

Grad-CAM haritalarında 1. ve 2. evrişim katmanları parçanın kenar ve yüzeylerini, yani genel kısımlarını; 3. ve 4. katmanlar ise daha karmaşık ve maliyetli kısımlarını vurgular. Örneğin bir dişlide dişler, bir milde delikler daha kırmızı (maliyetli) görünür. Basamak, kanal (slot) ve delik gibi maliyet artıran özelliklerin ayrıca girdi olarak verilmesine gerek yoktur; model bunları ek girdi olmadan algılar.

Zorluk parametreleri de denenmiştir. İşleme derinliği arttıkça tahmin edilen maliyet artar (başlangıç tahmini 1,06 dolar). Köşe yuvarlama yarıçapı küçüldükçe maliyet artar; bir örnekte tahmin 1,47 dolardan 1,54 dolara çıkmıştır. Sonuç olarak sistem tasarımcılara maliyeti hangi tasarım özelliklerinin artırdığını görsel olarak gösterir, çevrim içi üretim platformlarında gerçek zamanlı maliyet tahmini ve tasarım geri bildirimi sunar ve modelin kararlarını açıklayarak güvenilirliği artırır.

## 9. Derin Görselleştirmeyle Sinir Ağlarını Anlamak

### 9.1 Önceki yaklaşımlar

Sunulan çalışma 2015 tarihli "Understanding Neural Networks Through Deep Visualization" makalesidir. Daha önceki çalışmalar iki gruba ayrılır:

- **Veri seti merkezli (dataset-centric):** eğitilmiş ağın yanında bir veri setine de ihtiyaç duyar. Örnek olarak Zeiler ve Fergus'un 2013 tarihli dekonvolüsyon yöntemi verildi: normal evrişimin tersine yürüyerek aktivasyonlardan girdi görüntüsüne geri ulaşmayı hedefler. Makale bu yöntemin yazılımını da kullanır.
- **Ağ merkezli (network-centric):** yalnız ağı kullanarak aktivasyonları görselleştirir. 2009'daki bir çalışmada üretilen sentetik görüntülerin gerçekçi olmadığı, anlamsız görüntüler oluştuğu belirtilir.

### 9.2 Katkılar ve araç

Makalenin iki katkısı vardır: bir girdi için bütün katmanları ve her katmandaki birimleri canlı olarak gösteren bir yazılım aracı, ve ağ merkezli görselleri anlamlı hale getiren düzenlileştirilmiş optimizasyon.

Araçta girdi bir görüntü ya da canlı kamera görüntüsü olabilir. Gösterilen örnekte AlexNet benzeri bir ağ kullanılmıştır: beş evrişim ve üç tam bağlı katman. conv5 katmanı seçildiğinde 256 kanalın her biri 13×13 boyutundadır (ekrandan, 01:30:00); 256 kanal $16 \times 16$'lık bir ızgarada gösterilir. Seçilen bir birim için veri setinde onu en çok etkinleştiren dokuz görüntü ve gradyan çıkışıyla üretilmiş (düzenlileştirilmiş) görüntü görülebilir. Araçta aktivasyon, gradyan, en iyi uyarıcı girdi gibi modlar ve geri yayılım için gradyan, Zeiler-Fergus dekonvolüsyonu ve güdümlü geri yayılım seçenekleri bulunur.

### 9.3 Yüzlere tepki veren birim

Makaledeki şekle göre (ekrandan, 01:25:00) ImageNet ile eğitilmiş ağın conv5 katmanındaki 151. kanalın 13×13 aktivasyonları, yüz sınıfı içermeyen ama yüzlü çok görüntü içeren bir veri setinde insan ve hayvan yüzlerine tepki verir. Bu tepki ölçek, poz, ışık ve bağlam değişimlerine dayanıklıdır; kullanıcı web kamerası önünde sahneyi değiştirerek ya da durağan görüntüler yükleyerek bunu görebilir. Yani sınıflandırıcının çıktısında yüz sınıfı olmamasına rağmen ara katman yüzleri öğrenmiştir. Öğrenci komşu bir birimin (152) köpek yüzü ve çiçeklere duyarlı olduğunu da aktardı.

### 9.4 Düzenlileştirilmiş optimizasyon

Ağ merkezli görselleştirmede bir birimin aktivasyonunu en büyütecek görüntü aranır. Ceza terimi (düzenlileştirici) eklenerek gereksiz pikseller bastırılır ve daha anlamlı görüntüler elde edilir. Dört düzenlileştirme anlatıldı:

- **L2 bozunumu:** çok yüksek değerli pikselleri cezalandırır.
- **Gauss bulanıklaştırma:** girdiye bulanıklaştırma uygulayarak yüksek frekanslı bileşenleri yumuşatır.
- **Küçük normlu pikselleri kırpma:** çok küçük değerli pikseller görüntüyü bozmasın diye sıfırlanır.
- **Küçük katkılı pikselleri kırpma:** bir piksel çıkarıldığında aktivasyon çok az değişiyorsa, yani katkısı küçükse o piksel de çıkarılır.

Her katmanın görselleri incelendiğinde ilk katmanlarda basit desenler görülür; evrişimler ilerledikçe desenler adım adım karmaşıklaşır. Evrişimin son katmanı olan beşinci katmandan sonra tam bağlı katmanlara geçilir ve burada karmaşıklıkta ciddi bir sıçrama gözlenir; sekizinci katmanda nesneler görsel olarak ayırt edilebilir hale gelir. Düzenlileştirme parametrelerini karşılaştıran şekilde sol sütun düzenlileştirmesiz görüntüdür, sağa gidildikçe parametre artar. Parametreler abartılırsa görüntü bir noktadan sonra bozulur ve anlamsızlaşır; bu yüzden uygun kombinasyonların denenerek bulunması gerekir.

Sunumun sonunda öğrenci aracı kendi bilgisayarında çalıştırdı: girdi bir köpekbalığı görüntüsüydü; evrişim katmanları arasında ilerlendikçe birimlerin aktivasyonları görüldü ve son katmanlarda köpekbalığının şekli belirginleşti.

> **Ek bilgi (derste anlatılmadı):** Düzenlileştirilmiş optimizasyon $x^{*} = \arg\max_x \left(a_i(x) - R_\theta(x)\right)$ biçiminde yazılır; $a_i(x)$ seçilen birimin aktivasyonu, $R_\theta$ düzenlileştiricidir. Pratikte her gradyan çıkışı adımından sonra bulanıklaştırma ve kırpma gibi işlemler uygulanır. Makale büyük olasılıkla Yosinski ve arkadaşlarının çalışmasıdır.

## Örnek Sorular

1. (derste sözlü, 00:39:46) 3B akış görselleştirme makalesi ne hakkındadır; fiziksel akışlar dışında da kullanılabilir mi? <!-- BELİRSİZ: sorunun ikinci kısmı altyazıda bozuk -->
   > **Cevap (derste verilen):** Makale kararsız 3B akışların GPU tabanlı doku adveksiyonu ve hacimsel aydınlatmayla gerçek zamanlı görselleştirilmesi üzerinedir. Öğrenciye göre yöntem, hareket içeren görsellerde farklı parçacıkların hız gibi özelliklerini renk ve aydınlatmayla ayırt etmek için kullanılır.

2. (derste sözlü, 00:45:40) Gradyan inişi animasyonundaki yüzey neyin yüzeyidir?
   > **Cevap (derste verilen):** Yüzey kayıp fonksiyonunu temsil eder; iki eksen parametreler, düşey eksen kayıptır. Sunulan animasyonda yüzey rastgele değerlerle üretilmişti, gerçek bir ağın kaybından gelmiyordu.

3. (derste sözlü, 01:05:07) ViperGPT'deki asıl kazanım açıklanabilirlik midir?
   > **Cevap (derste verilen):** Sistem her sorgu için açık bir Python kodu ürettiği için her adım görülebilir ve tek tek çalıştırılabilir; buna modülerlik ve eğitim gerektirmeme avantajları da eklenir.

## Dersin Toparlaması

Bu oturumdaki sunumlar, derin ağların karar süreçlerini görünür kılmanın farklı yollarını gösterdi. Metin ağlarında etkileşimli düğüm-bağlantı görselleştirmesi, büyük modellerdeki gereksiz öznitelik haritalarını ortaya çıkardı. Transformer'larda ham dikkat ve rollout gibi basit yöntemlerin sınıfa özgü olmadığı ve negatif katkıları ayıramadığı, ilgililiği atlamalı bağlantılar ve matris çarpımları boyunca normalleştirerek yayan yöntemin bu sorunları hedeflediği anlatıldı. Grad-CAM'in 3B voksel modellerine uygulanması, maliyet tahmininde hangi geometrik özelliklerin maliyeti artırdığını gösterdi. Derin görselleştirme çalışması ise ara katman birimlerinin, çıktıda karşılığı olmayan kavramları (yüzler gibi) öğrenebildiğini ve düzenlileştirilmiş optimizasyonla anlamlı görsellerin üretilebileceğini gösterdi.

Mimari tarafında ConvNeXt, dikkat kullanmadan, Transformer tasarım kararlarıyla modernleştirilmiş saf bir evrişim ağının Swin Transformer ile yarışabildiğini; ViperGPT ise bir dil modelinin hazır görme modüllerini kod yazarak birleştirip eğitimsiz ve yorumlanabilir bir görsel muhakeme sistemi kurabildiğini gösterdi. 3B akış görselleştirmesi ve Manim projesi de görselleştirmenin hem bilimsel veride hem de öğrenme süreçlerinin anlatımında nasıl kullanılabileceğine örnek oldu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
