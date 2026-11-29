# Ders 14 Genişletilmiş Notu: Öğrenci Makale Sunumları: ScaleNet, Eigenlanes, Şerit Tabanlı Yol Planı Tahmini, FlexiViT, Vox2Cortex, LOLNeRF, ProtoSeg, İkili Normalleştirme ve Dynamic Sparse R-CNN

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Ölçek Tahmini: ScaleNet
- 3. Veri Güdümlü Şerit Tanımlayıcıları: Eigenlanes
- 4. Otonom Araçlar İçin Şerit Tabanlı Yol Planı Tahmini
- 5. Esnek Yama Boyutlu Görüntü Dönüştürücüsü: FlexiViT
- 6. MR Görüntülerinden Kortikal Yüzey Çıkarımı: Vox2Cortex
- 7. Tek Görünümden NeRF Öğrenme: LOLNeRF
- 8. Anlamsal Bölütlemeye Prototip Bakışı: ProtoSeg
- 9. Stil Artırma ve İkili Normalleştirme ile Çapraz Modalite Tıbbi Görüntü Bölütleme
- 10. Dynamic Sparse R-CNN
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Dönemin son dersi, önceki iki dersin devamı olarak tamamen öğrenci makale sunumlarına ayrıldı. Bu derste dokuz sunum yapıldı. Sunumların çoğu CVPR 2022 ve 2023'te yayımlanmış makaleleri anlatıyordu. Her sunumun ardından hoca kısa bir değerlendirme yaptı ve bazı sunumlara sorular sordu. Aşağıda her sunumun teknik içeriği, sunumdaki sırayla ve adsız olarak verilmiştir. Sunumlardaki iddialar sunanların makaleden aktardıklarıdır; doğrulanamayan yerler ayrıca işaretlenmiştir.

## 2. Ölçek Tahmini: ScaleNet

### 2.1 Problem

İlk sunum "ScaleNet: A Shallow Architecture for Scale Estimation" makalesini anlattı. Aynı sahnenin farklı uzaklıklardan ve açılardan çekilmiş iki görüntüsünde ilgi noktalarını (interest point) eşleştirmek isteriz; amaç olabildiğince çok doğru eşleşme bulmaktır. İki görüntü arasındaki ölçek farkı bu eşleşmeyi zorlaştırır. ScaleNet bu ölçek farkını, diğer çalışmalardan farklı olarak bir olasılık dağılımı biçiminde kestirir. Bunun için genişletilmiş (dilated) evrişimler ve çapraz korelasyon katmanları kullanır.

Ölçek tahmini birçok alanda gereklidir: bir kameranın konumunu, uzaklığını ve derinliğini kestirmek; otonom araçlarda uzaktaki küçük görünen insanla yakındaki insanın aynı sınıftan olduğunu anlamak; farklı pozlardan alınan görüntüleri birleştirerek 3B yeniden oluşturma (3D reconstruction) yapmak.

### 2.2 Uzamsal piramit eşleme

Sunum, ScaleNet'in dayandığı temel konularla başladı. İlki uzamsal piramit eşlemedir (spatial pyramid matching). İki farklı görüntünün öznitelik histogramı aynı çıkabilir; çünkü histogram yalnız hangi öznitelikten kaç tane olduğunu sayar, nerede olduğunu kaybeder. Örneğin daire, elmas ve artı biçimli özniteliklerden iki görüntüde de aynı sayıda varsa tek histogram onları ayırt edemez. Görüntü önce dört parçaya bölünüp her parça için ayrı histogram alınırsa, örneğin dairelerin sol üstte çok, sağ altta az olduğu görülür. Bölme daha derin düzeylerde sürdürülebilir. Böylece küçük parçaların histogramları karşılaştırılarak iki görüntünün farklı olduğu anlaşılır. Buradaki "uzamsal" (spatial) fikri ScaleNet'te de kullanılacaktır.

### 2.3 SIFT

Sunumdaki yöntemlerin hepsi SIFT'e (Scale Invariant Feature Transform) dayanır. SIFT, CNN'lerden önceki geleneksel yöntemlerden biridir ve David Lowe tarafından 1999'da önerilmiştir. Üç ana kavramı vardır: ilgi noktası (interest point ya da keypoint), dedektör ve tanımlayıcı (descriptor). Dedektör noktaların yerini bulur, tanımlayıcı ise karşılaştırmada kullanılır.

İyi bir ilgi noktasının özellikleri şunlardır (ekrandan, 00:10:00):

- Yerel alan içinde zengin içeriği olmalı; renk, parlaklık gibi özelliklerle tekil olmalıdır. Birbirine benzeyen düz bir arka plan bu açıdan uygun değildir.
- Görüntünün dönmesinden ve ölçeğinden etkilenmemelidir.
- Işıktan etkilenmemelidir.
- Belirli bir imzası (signature) olmalıdır; imza, noktanın çevresinden çıkarılan dağılım deseni gibi düşünülebilir.

Sunumda yalnız kenar kullanmanın neden yetmediği de anlatıldı: kenar boyunca renk dağılımı değişse de aynı dağılım başka kenarlarda da vardır, bu yüzden ölçek değişince ayırt edici olmaz. Köşeler kenarlardan daha çok kullanılır. SIFT ölçek, dönme ve kısmi örtüşme (clutter) sorunlarını çözer. Örneğin bir DVD kapağının üzerine başka nesneler gelse bile eşleşme bulunabilmelidir; sunumda bu, gözün bir kısmı kapansa da göz bebeğinin çemberinin bulunabilmesine benzetildi.

SIFT bunu Laplacian of Gaussian yaklaşıklığıyla yapar. Görüntü giderek bulanıklaştırılır; yakınlaşmak bir anlamda bulanıklaşmak gibidir. Komşu bulanıklık düzeylerinin Gauss farkları alınır ve bu farkların uç noktaları aranır. En az değişen, yani yakınlaşıp uzaklaşınca bile belirgin kalan noktalar "blob" olarak bulunur. Sunumda uç noktaların 3×3'lük bir ızgara gezdirilerek bulunduğu söylendi. Her ölçekte bulunan noktalar birleştirilir; noktaların büyüklüğü ve yeri, görüntünün ne kadar yakından ya da uzaktan çekildiğine göre hangi noktaların eşleme için kullanılacağını gösterir.

> **Ders sonrası not:** SIFT'te bir noktanın uç nokta sayılması için büyük olasılıkla aynı ölçekteki 8 komşusuyla ve bir alt ve bir üst ölçekteki 9'ar komşusuyla, yani 3×3×3'lük bir komşulukta toplam 26 noktayla karşılaştırılır; sunumdaki "3×3'lük ızgara" ifadesi bunun yalnız tek ölçekteki kısmıdır.

İki görüntüde eşleşen noktaların ölçeklerinin oranı önemlidir. Örneğin oran 1/3 çıktıysa, bir görüntüye 3 kat yakınlaşıldığında diğeri elde edilir. Oran bulunduktan sonra ölçek etkisi geri alınarak karşılaştırma yapılır. Tanımlayıcı oluşturulurken gradyanların büyüklükleri ve yönleri histogramlara konur. Tanımlayıcılar L2 uzaklığıyla, normalize edilmiş korelasyonla ya da histogram kesişimiyle karşılaştırılabilir.

SIFT'in sorunu bakış açısıdır (viewpoint). İki boyutlu düzlemde dönme ve ölçek değişikliklerinde başarılıdır, ama üç boyutlu bakış açısı değişince, yani nesnenin arkasına doğru dolaşınca eşleşmeler kaybolur (ekrandan, 00:15:00). Ekrandaki örnekte bakış açısı değişmediğinde çok sayıda eşleşme varken 30° değişimde azalır, 90° değişimde neredeyse hiç kalmaz. Bu yüzden SIFT yalnız küçük bakış açısı değişikliklerinde başarılıdır ve derinlik içeren işlemlerde yetersizdir.

### 2.4 Çok ölçekli görüntü piramidi ve evrişimli kayan pencere

CNN'ler sabit boyutlu bir giriş (örneğin 224×224) alır, bir güven puanı (confidence score) ve sınırlayıcı kutu (bounding box) verir. Görüntüde farklı boyutlarda nesneler varsa görüntüyü nereden böleceğimiz görüntüye göre değişir; statik bir bölme kuralı yoktur. Çözümlerden biri görüntü piramidi ile kayan pencerenin birlikte kullanılmasıdır. Görüntü farklı ölçeklere getirilir ve her ölçekte bir pencere gezdirilir. Uzak bir insan için güven puanı düşükken görüntüye yakınlaşıldıkça puan artar; yakınlaşınca büyük nesneler, uzaktayken küçük nesneler bulunur. Ancak her ölçek ve her pencere konumu için ağı (AlexNet, VGG vb.) ayrı çalıştırmak çok maliyetlidir.

Bu maliyetten kaçınmak için son katmanlarda öznitelik vektörü yerine evrişim doğrudan öznitelik haritasına uygulanır. Normalde sabit giriş boyutu yüzünden daha büyük bir görüntü verilemez; evrişimli yapıda ise daha büyük görüntü verildiğinde çıktı tek bir değer yerine bir harita olur. Sunumdaki örnekte çıktı 2×2'lik bir haritadır: sol üstteki değer görüntünün sol üst penceresine, diğerleri öteki pencerelere karşılık gelir. Böylece görüntü tek kez gezilerek dört pencere konumunun sonucu birden elde edilir. Ayrıca pencereler örtüştüğü için ortadaki bölge normalde tekrar tekrar hesaplanırken bu yöntemde bir kez hesaplanır.

### 2.5 İlgili çalışmalar ve ScaleNet mimarisi

Sunumda listelenen ilgili çalışmalar şunlardır (ekrandan, 00:20:00): ASIFT (Affine SIFT; görüntü üzerinde afin dönüşümler uygular, örneğin görüntüyü eğerek alt tarafı yakın, üst tarafı uzak gösterir), MODS (kolay eşleşen görüntüleri tespit edip onlara afin dönüşüm uygulamayarak işlemi azaltır), çok ölçekli yöntemler, AffNet ve sahneye özgü (arka plan, ışık vb.) yöntemler.

ScaleNet yine görüntü piramidi fikrini kullanır, ama görüntü üzerinde dönmek ve bütün ölçekleri gezmek yerine atrous uzamsal piramit havuzlama (atrous spatial pyramid pooling) uygular. Genişletilmiş evrişim sunumda 2, 3 ve 4 oranlarıyla uygulandı. Aralıklı örnekleme, görüntünün farklı büyüklükteki bölgelerinden örnek almaya, yani yakınlaşmaya benzer bir etki verir. Ardından öz korelasyon (self-correlation; her görüntünün kendi içinde) ve çapraz korelasyon (cross-correlation; iki görüntü arasında) uygulanır. Sonunda bir olasılık hesabı yapılır ve bir görüntünün diğerine göre hangi ölçekte olduğunun olasılık haritası çıkarılır.

Olasılık hesabı sunumda Kullback-Leibler ıraksaması ile anlatıldı. Sunumdaki benzetmede gerçek bir para ile sahte bir paranın olasılık dağılımları oranlanır ve bu orandan birinin diğerine ne kadar benzediği bulunur; aynı mantık ölçek dağılımına uygulanır.

> **Ek bilgi (derste anlatılmadı):** Kullback-Leibler ıraksaması iki olasılık dağılımı arasındaki farkı ölçer: $D_{KL}(P\|Q)=\sum_i P(i)\log\frac{P(i)}{Q(i)}$. Yani dağılımların oranının logaritmasının $P$'ye göre beklenen değeridir; iki dağılım aynıysa sıfırdır ve simetrik değildir.

Eğitim verisi için iki yol kullanılır. Sentetik çiftlerde bir görüntüye bozma ve perspektif değişimi uygulanarak yapay olarak ölçeklenmiş görüntü üretilir. Gerçek çiftleri elle bulmak zor olduğu için MegaDepth veri kümesinde anahtar noktalar belirlenir ve en az %10 örtüşen görüntü çiftleri ölçeklenmiş çiftler olarak alınır.

### 2.6 Sonuçlar

ScaleNet tek başına bir eşleme yöntemi değildir; SIFT, SuperPoint, R2D2, D2-Net ve Key.Net gibi yöntemlerin önüne eklenen bir ölçek katmanıdır. Bu yöntemler kendi işlemlerinden önce ScaleNet'in verdiği ölçek dağılımını kullanınca eşleşme sayıları artar. 3B yeniden oluşturmada eşleşme artar, ama daha uzun izler (track length) nedeniyle hata da biraz artar. Bakış açısı deneylerinde veriler kolay ve zor ölçek olarak ayrılmış; zor ölçek durumlarında kazanç daha büyüktür, SIFT'te ise belirgin bir iyileşme görülmemiştir. Son olarak, perspektif nedeniyle görüntünün her yerinde aynı ölçeğin olmadığı durumlar (örneğin yüzün yakın ve uzak tarafındaki gözler) için yalnız görüntünün kendi içindeki korelasyonu kullanan yerel bir sürüm de önerilmiştir.

> **Hocanın vurgusu:** SIFT ve piramit yapıları önceki dönemlerde klasik yöntemler altında çokça işleniyordu; CNN'lerle birlikte bunlar geri plana itilmişti. Bunları kullanan bir CVPR bildirisini görmek hocaya da ilginç geldi.

## 3. Veri Güdümlü Şerit Tanımlayıcıları: Eigenlanes

### 3.1 Amaç

İkinci sunum CVPR 2022'de yayımlanan "Eigenlanes: Data-Driven Lane Descriptors for Structurally Diverse Lanes" makalesini anlattı. Şerit tespitinde ilk çalışmalar geleneksel yöntemlerle yapılmış, ama bulut yoğunluğu gibi koşullar bile sonucu etkilediği için başarılı olunamamıştır. Ardından CNN ve anlamsal bölütleme tabanlı çözümler gelmiş; bunlar yerel çalıştığı için her koşulda sonuç verememiştir. Line-CNN ve LaneATT gibi çalışmalar da virajlı ve az görünen şeritlerde başarısız kalmıştır. Eigenlanes, virajlı, az görünen ve karmaşık yollarda başarılı olmayı amaçlar.

Makalenin üç katkısı vardır: eigenlane uzayı, bu uzayı kullanan SIIC-Net ağı ve literatürdeki veri kümelerini yeterince karmaşık bulmadıkları için ürettikleri yeni bir veri kümesi (SDLane).

### 3.2 Eigenlane uzayı

Şeritler iki boyutlu düzlemde dikey olarak örneklenir ve her şerit yalnız $x$ koordinatlarıyla modellenir. $N$ örnekli bir şerit çizgisi $\mathbf{x}=[x_1,x_2,\dots,x_N]^T$, $L$ şerit çizgisini içeren şerit matrisi ise $\mathbf{A}=[\mathbf{x}_1,\mathbf{x}_2,\dots,\mathbf{x}_L]$ olarak verilir (ekrandan, 00:30:00). Bu matrise tekil değer ayrışımı (Singular Value Decomposition) uygulanır:

$$\mathbf{A}=\mathbf{U}\boldsymbol{\Sigma}\mathbf{V}^T$$

- $\mathbf{U}=[\mathbf{u}_1,\dots,\mathbf{u}_N]$: $N$ boyutlu sol tekil vektörler. Şeritlerin temel biçim özelliklerini taşır.
- $\mathbf{V}=[\mathbf{v}_1,\dots,\mathbf{v}_L]$: $L$ boyutlu sağ tekil vektörler.
- $\boldsymbol{\Sigma}$: $N\times L$ boyutlu köşegen tekil değer matrisi.

Sunumda SVD, veriyi daha az öznitelikle temsil etmeye yarayan bir veri indirgeme aracı olarak tanımlandı. Tekil değerler sıfıra yaklaştıkça ilgili bileşenlerin baskınlığı azalır; bu bileşenler atılarak veri küçültülür. Kaç bileşenin tutulacağı en iyi rank kestirimiyle belirlenir. İlk $M$ sol tekil vektöre eigenlane denir ve her şerit bunların doğrusal birleşimiyle yaklaşık olarak temsil edilir.

Sunumdaki $M=4$ örneğinde ilk eigenlane ($\mathbf{u}_1$, tekil değeri en büyük olan) düz bir çizgidir; bu, sürücünün en sık gördüğü şeridin düz olmasıyla uyumludur. $\mathbf{u}_2$ ve $\mathbf{u}_3$ giderek daha kıvrımlı, $\mathbf{u}_4$ ise S biçimindedir. Sağa yatık ve eğimi yüksek bir şerit bu dört bileşenin doğrusal birleşimiyle elde edilebilir. Kümeleme ile üretilen şerit adaylarına bakıldığında, CULane gibi çoğunlukla düz şeritlerden oluşan bir veri kümesi az sayıda kıvrımlı aday üretirken, SDLane çok daha çeşitli ve karmaşık adaylar üretir.

### 3.3 SIIC-Net

SIIC-Net üç modülden oluşur:

- Kodlayıcı-kod çözücü: ResNet-50 ile yükseklik, genişlik ve kanal boyutlarına sahip bir öznitelik haritası çıkarır; bu harita sıkıştırılarak daha küçük bir harita elde edilir.
- Öz şerit tanıma (Self-lane Identification, SI): her şerit adayı için üç çıktı verir: şerit olup olmama olasılığı, şeridin bitiş noktası ve şeridi tamamlamak için gereken ofset. En güvenilir şerit seçilir; bu işlem $T$ aday için tekrarlanır (sunumda varsayılan $T=10$).
- Şeritler arası korelasyon (Inter-lane Correlation, IC): bir şeridin diğer şeritlerle ilişkisini temsil eder. Örneğin iki boyutlu görüntüde şeritler ufuk noktasında birleşir; bu yapısal kısıtlar nedeniyle şeritler birbiriyle ilişkilidir. IC modülü şerit çiftleri arasında ilişki puanını tahmin eder (ekrandan, 00:35:00):

$$\mathbf{R}=\phi_1(Y_a)\times\phi_2(Y_a)^T$$

Burada $X_a$ seçilen $T$ adayın öznitelikleri, $Y_a$ bunlardan elde edilen vektörlerdir; $\mathbf{R}$, $T\times T$ boyutlu korelasyon matrisidir. En iyi şerit kümesi, bir graf optimizasyon tekniği olan maksimum ağırlıklı küme seçimi (Maximum Weight Clique Selection, MWCS) ile seçilir.

### 3.4 Deneyler

Üç veri kümesi kullanılmıştır: TuSimple (düz ve virajlı şeritler), CULane (büyük ama çoğunlukla düz şeritler) ve SDLane (yüksek virajlı, karmaşık yollar; makalenin ürettiği veri kümesi). Başarı ölçütleri:

- Kesinlik (precision): şerit olarak tahmin edilenler arasında gerçekten şerit olanların oranı.
- Duyarlılık (recall): bütün gerçek şeritler arasında doğru tahmin edilenlerin oranı.
- F-ölçüsü: ikisini birleştiren ölçüt.

TuSimple'da yanlış pozitif oranı en düşük yöntem Eigenlanes olmuş, ama gözden kaçırma oranı en yüksek de odur. Sunumdaki yoruma göre eigenlane uzayından üretilen adaylar, az görünen ve kameraya uzak şerit adaylarını bastırdığı için bu şeritler kaçırılmaktadır. CULane'de ResNet-18 ve ResNet-50 omurgalı iki sürüm genelde ilk iki sırayı almış; karanlık ve şeritsiz yollarda iyi, ancak virajlı yollarda en düşük başarıyı vermiştir. Sunumdaki yoruma göre bunun nedeni CULane'de virajlı yolları temsil eden eigenlane'lerin az olmasıdır. SDLane'de ise karmaşık yollara rağmen gerçeğe (ground truth) çok yakın sonuçlar elde edilmiş, LaneATT'nin gölgeli görüntülerde hiç şerit bulamadığı örnekler gösterilmiştir.

## 4. Otonom Araçlar İçin Şerit Tabanlı Yol Planı Tahmini

### 4.1 Hareket tahmini problemi

Üçüncü sunum, CVPR 2022'de yayımlanan şerit tabanlı bir yol planı (yörünge) tahmini makalesini anlattı. Sunan, makalenin görüntü işlemeden biraz farklı bir alanda kaldığını, ama farklı bir bakış açısı katacağını belirtti.

Otonom bir araç kendi yolunu planlamak için çevredeki diğer araçların nasıl hareket edeceğini tahmin etmelidir. Geleneksel yöntemlerde bir aracın hızını ya da şeridini koruyacağı gibi varsayımlar yapılır ve hareketine parabol gibi eğriler uydurulur. Son yıllarda veri toplamanın kolaylaşmasıyla CNN ve graf sinir ağı (GNN) tabanlı yöntemler ağırlık kazanmıştır.

Sunumda kullanılan veri kümesi Argo AI firmasının topladığı Argoverse veri kümesidir. Veriyi toplayan araçlarda yedi çevre (ring) kamerası, iki LiDAR ve ön stereo kameralar vardır; araçlar şehirlerde dolaşarak diğer araçların konumlarını kaydetmiştir. Hareket tahmini veri kümesinde 250 bin senaryo, 763 saatlik kayıt ve araç, yaya, bisikletli gibi 10 nesne sınıfı vardır.

<!-- BELİRSİZ: Senaryo süresi altyazıda "Bu saniye boyunca kaydedilmiş" diye bozuk geçiyor; geçmiş ve gelecek süreleri (sunumda "geçmiş 3 saniyeye bakarak") büyük olasılıkla Argoverse sürümüne göre farklıdır ve kareden doğrulanamadı. -->

### 4.2 Neden şerit bilgisi?

Makale, ağa yalnız araçların geçmiş yörüngelerini değil şerit bilgisini de vermeyi önerir. Gerekçeler (ekrandan, 00:45:00):

- Her şerit segmenti açıkça ayrıntılı bir yol planı temsil eder; araçlar çoğunlukla şeritleri izler.
- Şeritlerin yerini bilmek, modelin şerit segmentleri ile araçlar arasındaki etkileşimi yakalamasını sağlar.
- Şerit segmentlerine dayalı planlar araçlar arasında paylaşılabilir; örneğin üç şeritte on araç varsa araçlar şeritlere dağılır.

### 4.3 İlgili çalışmalar

Çevre temsili için iki yol vardır. Birincisinde çevre kuş bakışı bir görüntü olarak CNN'e verilir. Bu iyi sonuç vermemiştir; örneğin aynı yolu izleyen ve aralarında mesafe olan iki aracın ilişkisi görüntüde zor algılanır. İkincisinde yollar birbirine bağlı graflar olarak verilir; bu ilişkiler çok daha açık görülür ve daha doğru sonuç verir.

Odaklanma mekanizmasında kendi aracının çevresine odaklanmak için öz dikkat, diğer araçlara ve yollara odaklanmak için çapraz dikkat kullanılır. Sunumdaki görselleştirmede aynı şeritte giden araç koyu, diğer şeritlerdeki araçlar griye yakın gösterilir; sağa dönen bir senaryoda en sağ şeride yüksek dikkat puanı verilir. Çoklu çıktılar konusunda araç sağa, sola dönebilir ya da düz gidebilir; bu çok kipli (multimodal) çıktılar örtük ya da açık biçimde modellenebilir. İncelenen makale bunları açıkça modeller.

### 4.4 Yöntem

Yöntemin genel akışı ekrandaki şemada verilmiştir (ekrandan, 00:50:00):

```text
Gerçek dünya (araçlar ve şeritler)
  -> Durum temsili: harita alt grafları (şerit merkez çizgisi segmentleri)
                    ajan alt grafları (hedef ajan, çevredeki ajanlar)
  -> Şekil kodlayıcı (xK): harita ve ajan öznitelikleri
  -> Etkileşim kodlayıcı (xN): sigma(QK^T / sqrt(d_k)) V biçiminde dikkat
  -> Harita ve ajan gömmeleri
  -> Sınıflandırma başlığı (sınıflandırma puanı) ve regresyon başlığı (yörünge regresyonu)
  -> NMS -> yörüngeler
```

Çevre temsilinde hem yol segmentleri hem araç yörüngeleri vektörlerle tutulur. Ortak bileşenler başlangıç konumu, bitiş konumu, yön (heading) açısı ve vektör uzunluğudur. Yol segmentlerinde ayrıca yol tipi (ana yol, yan yol), araç yörüngelerinde araç tipi (araba, bisiklet, yaya) ve kaydedilme zamanı bulunur.

Şekil kodlayıcı, incelenen yola bağlanan diğer segmentlerin özniteliklerini çok katmanlı algılayıcıdan (MLP) geçirir, ardından maksimum havuzlama uygular, yeniden MLP'den geçirir ve öznitelik birleştirme (concatenation) ile o segmente ait özniteliği çıkarır. Küresel etkileşim modellemesinde softmax tabanlı dikkat kullanılır: öz dikkat yalnız bileşenin kendisiyle ilgili öznitelikleri, çapraz dikkat ise diğer bileşenlerle ilişkiyi kullanır. Bu bilgiler hem yollar hem ajanlar için gömmeler oluşturur.

Kayıp fonksiyonu üç kaybın ağırlıklı toplamıdır. Bir araç için birden çok senaryo (altı farklı yol planı) üretildiği için çoklu çıktı içeren bir kayıp terimi de kullanılır. En sonda üretilen çok sayıda yörüngeden, eşik değerleriyle en yüksek olasılıklı 6 tanesi seçilir; diğerleri elenir. Sunumda bu adım "Non Minimum Suppression" diye anıldı.

> **Ders sonrası not:** Sunumda "Non Minimum Suppression" dendi; doğrusu Non-Maximum Suppression (en büyük olmayanı bastırma), yani en yüksek puanlı aday tutulup ona çok yakın adayların elenmesidir.

### 4.5 Sonuçlar

Kavşaktan geçme, yol ayrımı, sollama, şeritten çıkma ve hızlanma senaryolarında tahmin edilen yörüngeler gösterilmiştir (ekrandan, 00:55:00). Üst sırada hedef ajan, çevredeki ajanlar, tahmin edilen yörüngeler ve gerçek yörünge; alt sırada dikkat puanları görülür. Başarı, altı tahminin gerçek yörüngeye olan ortalama uzaklığıyla ölçülür. Makale yazıldığında en iyi sonucu verdiğini iddia etmiş, ama sunana göre daha sonraki çalışmaların gerisinde kalmıştır.

> **Ek bilgi (derste anlatılmadı):** Çok kipli yörünge tahmininde yaygın ölçütler büyük olasılıkla minADE ve minFDE'dir: $K$ tahmin arasından gerçeğe en yakın olanın sırasıyla ortalama ve son nokta uzaklığı alınır. Burada $K=6$'dır.

> **Hocanın vurgusu:** Çözülmeye çalışılan problem ve onu ortaya koyuş biçimi değişik ve ilginç.

## 5. Esnek Yama Boyutlu Görüntü Dönüştürücüsü: FlexiViT

### 5.1 Görüntü dönüştürücüsü (ViT)

Dördüncü sunum FlexiViT makalesini anlattı. Önce ViT özetlendi. 2017'de dikkat (attention) mimarisiyle ortaya çıkan dönüştürücülerin ilk amacı, kelimenin cümledeki anlamına göre bağlama dayalı kelime gömmeleri üretmekti; BERT gibi modeller bunun üzerine geldi. ViT aynı fikri görüntüye uygular (ekrandan, 01:15:00):

1. Görüntü belirlenen yama boyutunda yamalara bölünür (kelimelerin belirteçlere ayrılması gibi).
2. Yamalar düzleştirilip doğrusal izdüşümle yama gömmelerine çevrilir.
3. Öğrenilebilir ek bir sınıf ([class], CLS) gömmesi eklenir; BERT'teki CLS belirteci gibi, ince ayardan sonra sınıflandırma için kullanılır.
4. Yamaların nereden geldiğini hatırlamak için konum gömmeleri eklenir ve dizi dönüştürücü kodlayıcıdan geçirilir.

Evrişimde pencereler örtüşerek ilerlerken ViT'teki yamalar örtüşmez. Görüntünün yama boyutuna göre düz hale getirilmesine yamalama (patchification) denir.

### 5.2 Yama boyutu ödünleşimi

Orijinal ViT makalesinde 32, 16 ve 14 yama boyutları kullanılmış, sonraki modeller çoğunlukla 16 ile ilerlemiştir. Yama boyutu küçüldükçe belirteç sayısı artar: doğruluk yükselir, ama hesaplama gücü ve çıkarım (deployment) süresi artar. Model hangi yama boyutuyla önceden eğitildiyse en iyi sonucu genelde o boyutta verir; ince ayarda başka boyut seçilebilse de başarı düşer. FlexiViT bu bağımlılığı kaldırmayı, yani yeniden ön eğitim yapmadan farklı yama boyutlarında orijinal ViT'lerin doğruluğuna ulaşmayı amaçlar. Sunumda doğruluk kadar çıkarım süresine de odaklanıldığı vurgulandı.

### 5.3 Yöntem

Yöntemin özü basittir: eğitim sırasında her yığın (batch) için yama boyutu 48 ile 8 arasındaki değerlerden rastgele seçilir ve yamalama bu boyuta göre yapılır. Sunumda giriş görüntüsü 240×240 olarak anıldı. Bu durumda belirteç sayısı yama boyutuna göre şöyle değişir (ara adım eklendi): 48 için $(240/48)^2=25$, 16 için $(240/16)^2=225$, 8 için $(240/8)^2=900$ belirteç. Çok büyük ya da çok küçük yama seçmek mantıklı değildir; ikisinin de dezavantajları vardır.

### 5.4 Sonuçlar

ImageNet-1k'da DeiT III tabanlı üç FlexiViT modeli (L, B, S) değerlendirilmiştir (ekrandan, 01:20:00). Sağ üstteki grafikte yatay eksen TPUv3'te görüntü başına çıkarım süresi (ms/img, logaritmik), dikey eksen ImageNet-1k doğrulama doğruluğudur (%). FlexiViT modelleri yama boyutu değiştikçe bir eğri boyunca hareket eder; DeiT III, ResNet50 ve EfficientNetV2 tekil noktalar olarak gösterilir. Slayttaki notta FlexiViT'in 1000 epok eğitildiği, 600, 300 ve 90 epokluk koşuların gölgeli eğrilerle gösterildiği ve uzun eğitimin daha çok kısa dizi (büyük yama) ayarına yaradığı belirtilir.

Sağ alttaki grafikte yatay eksen çıkarım sırasındaki yama boyutudur (/48'den /8'e). ViT-B/16 en yüksek doğruluğu yalnız 16 civarında, ViT-B/30 ise 30 civarında verir; boyut uzaklaştıkça doğrulukları hızla düşer. FlexiViT-B ise bütün boyutlarda daha düz bir eğri izler. Sol alttaki çubuk grafikler FlexiViT-B'yi ViT-B/30 ve ViT-B/16 ile aşağı akış görevlerinde karşılaştırır: SUN397 sınıflandırma (top-1), UViM ile MSCOCO panoptik bölütleme (PQ), OWL-ViT ile LVIS nesne tespiti (AP), LiT ile MSCOCO görüntü-metin erişimi (R@1) ve Segmenter ile Cityscapes anlamsal bölütleme (mIoU). Çubukların altındaki /30 ve /16 yama boyutlarını gösterir. FlexiViT çoğunda sabit modellerle başa baş, bazılarında daha iyidir.

**Soru:** Grafikte L, B ve S arasındaki fark nedir? **Cevap:** Large, Base ve Small model boyutlarıdır.

**Soru:** Büyük grafikte eksenler neyi gösteriyor? Neden FlexiViT bir eğri, diğerleri tek nokta olarak çizilmiş? **Cevap:** Yatay eksen çıkarım süresi, dikey eksen doğruluktur. Sunan önce emin olamadı; hoca, yamalama boyutu değiştikçe çıkarım hızının değişmesiyle ilgili olabileceğini, diğer modellerde tek model ve tek sonuç bulunduğunu belirtti. Sunan da eğrinin farklı yama boyutlarıyla alınan sonuçlardan oluştuğunu, diğerlerinde yama boyutu sabit olduğu için tek nokta kaldığını söyledi.

## 6. MR Görüntülerinden Kortikal Yüzey Çıkarımı: Vox2Cortex

### 6.1 Amaç

Beşinci sunum "Vox2Cortex: 3D MRI Taramalarından Geometrik Derin Sinir Ağlarıyla Hızlı ve Net Kortikal Yüzey Rekonstrüksiyonu" makalesini anlattı (ekrandan, 01:25:00). Amaç, beyin MR görüntülerinde korteks yüzeylerini daha hızlı ve net elde etmektir. Bu iş için FSL ve FreeSurfer gibi ön işleme programları vardır, ama çok uzun sürer ve ciddi kaynak gerektirir; FreeSurfer'da tek bir görüntünün kortikal yüzeyi saatler sürer. Ayrıca bütün görüntülerin aynı boyut ve çözünürlüğe getirilmesi gerekir.

Makalenin katkıları: yeni bir ağ, farklı çözünürlükteki görüntülerle çalışabilme ve beyaz madde (white matter, WM) ile pial yüzeyler arasındaki bilgiyi birlikte kullanma. FreeSurfer bu yüzeyleri ayrı ayrı çıkarıp sonra birleştirirken Vox2Cortex ikisini birlikte çıkarır ve bu yüzden daha hızlıdır.

### 6.2 İlgili yöntemler

- Voksel tabanlı yöntemler: CNN ile 3B kortikal yüzey elde edilir, ama sonuç çok buruşuk olur.
- Derin örtük (implicit) temsiller: her pikselin bir temsili oluşturulur ve tam bağlı katmanlarla netleştirilir; her pikselin karşılığını hesaplamak işlemi uzatır.
- Ağ (mesh) tabanlı yöntemler: önce görüntünün bir yüzeyi oluşturulur, sonra geometrik bir ağda işlenir; kıvrımları daha iyi yakalar.

### 6.3 Mimari

Mimari iki koldan oluşur (ekrandan, 01:30:00):

- CNN kolu: 3B MR girişi U-Net benzeri bir kodlayıcı-kod çözücüden geçirilir ve bölütleme çıktısı üretilir. Lejanttaki katmanlar: 3×3×3 adım 1 evrişim, 2×2×2 adım 2 evrişim, üç doğrusal (trilinear) üst örnekleme, BatchNorm3d + ReLU, 1×1×1 adım 1 evrişim, 2×2×2 adım 2 ters evrişim. Kod çözücüde derin denetim (deep supervision) vardır.
- GNN kolu: sol/sağ pial ve sol/sağ WM olmak üzere dört şablon ağdan başlar. Graf evrişim blokları (BatchNorm1d + ReLU) ile ağ adım adım deforme edilir. Her adımda CNN'in farklı katmanlarından alınan öznitelikler (örneğin f4-f7, f3-f8, f2-f9, f1-f9) köşelerde üç doğrusal enterpolasyonla örneklenip birleştirilir (öznitelik değişimi). Adım 1, 2, 3'ten sonra 4. adımda nihai yüzey ağları elde edilir.

Beynin dört parçaya ayrılması her parçanın ayrı işlenmesini ve daha yüksek doğruluk elde edilmesini sağlar. Öznitelikler artık (residual) biçimde tekrar kullanıldığı için her adımda görüntü daha netleşir.

### 6.4 Kayıp fonksiyonu ve ağırlıklı Chamfer kaybı

Dört çıktı olduğu için kayıp birden çok bileşenden oluşur: voksel kaybı, ağ kaybı, eğrilik ağırlıklı ve standart Chamfer kayıpları. Standart Chamfer kaybı iki yüzey arasındaki eşleşen noktaların uzaklık karesine bakar. Ağırlıklı Chamfer kaybı ise noktanın komşularının eğriliğini de hesaba katar; böylece kıvrımlar daha keskin yakalanır, ama bazen eğrilik nedeniyle bazı bölgeler kaçırılabilir. Sunumdaki şekilde beyaz yüzey FreeSurfer'ın uzun işlemle elde ettiği referans, yeşil ağırlıklı Chamfer, mavi standart Chamfer sonucudur.

> **Ek bilgi (derste anlatılmadı):** İki nokta kümesi $P$ ve $Q$ arasındaki Chamfer uzaklığı büyük olasılıkla $\sum_{p\in P}\min_{q\in Q}\|p-q\|^2+\sum_{q\in Q}\min_{p\in P}\|p-q\|^2$ biçimindedir. Eğrilik ağırlıklı sürümde her terim, ilgili noktadaki yüzey eğriliğine bağlı bir ağırlıkla çarpılır.

### 6.5 Deneyler

ADNI ve OASIS veri kümeleri kullanılmış; FreeSurfer ile adil karşılaştırma için bütün görüntüler aynı boyuta getirilmiştir. Ayrıca 120 MR görüntülük bir test-tekrar test veri kümesiyle tutarlılık ölçülmüştür. Karşılaştırmada U-Net tabanlı yöntemler de vardır; sol ve sağ pial ve WM yüzeylerinde Vox2Cortex daha başarılıdır. Tutarlılık tablosu (ekrandan, 01:35:00):

| Yöntem | ASSD (mm) | HD (mm) | > 1 mm | > 2 mm | Çıkarım süresi |
|---|---|---|---|---|---|
| Vox2Cortex | 0,228 ± 0,048 | 0,478 ± 0,101 | %0,80 | %0,06 | 18,0 s |
| Vox2Cortex* | 0,225 ± 0,049 | 0,471 ± 0,103 | %0,77 | %0,06 | 2,1 s |
| DeepCSR | 0,357 ± 0,284 | 0,739 ± 0,595 | %5,82 | %2,23 | 445,7 s |
| FreeSurfer | 0,291 ± 0,133 | 0,605 ± 0,279 | %2,87 | %0,67 | > 4 saat |

Tablodan, 4 saatin 18 saniyeye oranının en az 800 kat hızlanma anlamına geldiği görülür (ara adım eklendi: $4\times3600/18=800$). Kortikal kalınlık haritalarında Vox2Cortex genel olarak iyi sonuç verir; bazı köşe bölgeleri FreeSurfer'ın yakalayıp Vox2Cortex'in kaçırdığı yerlerdir ve makale bu hata payını kabul eder.

### 6.6 Sınırlılıklar

Yöntem, yüzeydeki bir kırıklığı ya da hasarı sonda birleştirip düzleştirebilir. Gerçekte bir kıvrımda hasar varsa bunun olduğu gibi gösterilmesi gerekir; yöntem hasarı yokmuş gibi gösterebilir. Beyinde tümör gibi farklı bir yapı varsa bu da düzleştirilebilir. Bu yüzden makale, yöntemin sınıflandırma ya da tanı için değil, görüntüleme ve yorumlama için kullanılmasını önerir.

> **Hocanın vurgusu:** Bu tür çalışmalarda hekimlerle bir arada olmak ve onların neye odaklandığına bakmak, problemleri ortaya koyarken çok önemlidir.

## 7. Tek Görünümden NeRF Öğrenme: LOLNeRF

### 7.1 Amaç

Altıncı sunum LOLNeRF (Learn from One Look) makalesini anlattı. Bilgisayarla görmede 3B yapı elde etmek için genelde bir nesnenin farklı açılardan çok sayıda görüntüsü gerekir. Bu çalışma, bir nesne sınıfının yalnız tek görünümlü görüntüleriyle bir üretici model eğitmenin, yaklaşık kamera konumları verildiği sürece denetimsiz olarak NeRF modelleri öğrenmeye yettiğini gösterir. Tek görüntüyle eğitildiğinde derinlik ve hacim bilgisi eksik kalır; gözlük ve saç gibi ayrıntılar zorlaşır. Makalenin katkıları: tek görünümlü görüntülerden nesne kategorilerinin 3B yeniden oluşturulmasını öğrenme, eğitim karmaşıklığının görüntü çözünürlüğünden bağımsız olması ve çok görünümlü denetime gerek kalmaması.

### 7.2 İlgili çalışmalar

3B biçimlenebilir modeller (3D Morphable Models, 3DMM), şekil uzayı oluşturmada klasik yaklaşımlardır ve genellikle parametreli 3B örgü (mesh) temsillerine odaklanır; bu alanda özellikle insan yüzleri üzerine çok çalışma yapılmıştır (ekrandan, 01:45:00). Örgü temsilleri saç gibi ayrıntıları iyi üretemediği için yeni görünüm sentezi gibi uygulamaları sınırlar. 3DMM'in amacı yüz görüntülerini analiz etmek, yüz ifadelerini taklit etmek, yüzleri dönüştürmek ve yüz özelliklerini çıkarmak için temel bir model sunmaktır. Ekrandaki karşılaştırmada π-GAN ve başka bir yöntem ile önerilen yöntem yan yana gösterilir; önerilen model tek bir görünümden, derinlik haritasına kodlanamayan gözlük gibi topolojik olarak karmaşık ayrıntılar dahil makul derecede kaba bir geometri yakalar. Sinirsel örtük temsiller (neural implicit representations) de 3B nesne ve yüzeylerin temsilinde kullanılır; geleneksel yöntemler nokta bulutu ya da ağ tabanlı biçimler kullanır.

### 7.3 Yöntem

NeRF (neural radiance fields) bir ışın boyunca örneklenen noktalardaki yoğunluk ve renkten, klasik hacimsel işleme ile piksel rengini hesaplar. LOLNeRF'te ön plan ve arka plan için ayrı NeRF'ler vardır ve her görüntü için bir gizli kod (latent code) tablosu öğrenilir. Hacimsel işleme çıktısı RGB kaybıyla, ön plan maskesi ise bir görüntü bölütleyicisinin verdiği alfa değeriyle denetlenir. Sunumda ön plan-arka plan ayrımının her zaman açıkça denetlenmesinin gerekmediği, örneğin 360 derecelik kamera dağılımı ve düz arka plan renginde bu ayrımın kendiliğinden öğrenildiği (SRN Cars veri kümesinde olduğu gibi) belirtildi.

Kamera hizalaması için 2B yüz işaret noktaları kullanılır. Sunumda MediaPipe Face Mesh ile çıkarılan beş işaret noktası gösterildi; bu noktaların konumları, en küçük kareler optimizasyonuyla kanonik 3B işaret noktalarının izdüşümleriyle hizalanarak kamera parametreleri kestirilir. Hacimsel işleme her piksel için ışını tanımlayan kamera parametrelerini gerektirdiği için bu adım şarttır. Sert yüzey (hard surface) kaybı, yeterince görüntü ve dokulu yüzey olmadığında yoğunluğun boş alandan katı alana keskin geçmesini teşvik eder.

### 7.4 Sonuçlar

Model farklı veri kümelerinde (FFHQ, CelebA-HQ, AFHQ, SRN Cars) eğitilmiş, tek görüntüden yeni görünümler sentezlenerek görüntü yeniden oluşturma deneyleriyle değerlendirilmiştir. π-GAN çıktılarında bozulmalar görülürken LOLNeRF daha net sonuçlar vermiştir. Sunumda yazarların paylaştığı, tek görüntüden üretilen dönen 3B sonuç videoları da gösterildi.

**Soru (hocanın yorumu):** Gösterilen sonuçlarda dönme açısı çok az; diğer nesnelerde biraz daha fazla. İlginç bir çalışma.

## 8. Anlamsal Bölütlemeye Prototip Bakışı: ProtoSeg

### 8.1 Çalışmanın çerçevesi

Yedinci sunum CVPR 2022'de yayımlanan "Rethinking Semantic Segmentation: A Prototype View" (kısa adıyla ProtoSeg) makalesini anlattı. Yazarlar kodlarını GitHub'da paylaşmıştır. Sunana göre makale konuya yarı teknik, yarı kuramsal yaklaşır: anlamsal bölütlemedeki fiilî standarttan nasıl uzaklaşılabileceğini ve probleme nasıl farklı bakılabileceğini sorar.

Kullanılan terimler:

- Anlamsal bölütleme: arka plan ile ön plandaki nesneleri ayırıp her pikseli bir maskeyle belirtme.
- Prototip öğrenme: bir örneği en yakın prototipe atayarak doğrudan sınıflandırma; sunumda en bilinen örnek olarak k-NN verildi.
- Metrik öğrenme: sunumda denetimsiz öğrenme, yani kümeleme ile ilişkilendirildi ve örnek olarak k-means verildi.

> **Ek bilgi (derste anlatılmadı):** Metrik öğrenme genelde, aynı sınıftan örnekleri yakın, farklı sınıftan örnekleri uzak tutan bir uzaklık ya da gömme uzayı öğrenmek anlamında kullanılır ve çoğunlukla etiketli veriyle yapılır. Kümeleme ile ilişkisi, öğrenilen uzayda benzer örneklerin bir araya toplanmasıdır.

### 8.2 Mevcut durum analizi

Yazarlar mevcut bölütleme yöntemlerini iki başlıkta toplar (ekrandan, 02:10:00):

- (a) FCN ya da dikkat ağıyla yoğun öznitelikler çıkarılır ve her piksel parametrik bir softmax ile sınıflandırılır.
- (b) Dönüştürücülerle gelen yaklaşımda, dikkat ağının çıkardığı yoğun öznitelikler öğrenilebilir sorgu vektörleriyle karşılaştırılarak maske üretilir; sorgu vektörleri bir tür küme merkezi gibi davranır.

İki yaklaşım da yazarlarca "anlamsal bölütleme modelleriyle parametrik prototip öğrenme" olarak adlandırılır: her ikisinde de sınıf başına öğrenilebilir bir ağırlık vektörü (prototip) vardır. Yazarlar dört araştırma sorusu sorar: iki yaklaşım arasındaki ilişki nedir; sorgu vektörleri iyi öznitelikler veriyorsa bu daha da iyileştirilebilir mi; öğrenilebilir parametrik prototip öğrenmenin sınırları nelerdir; bu sınırlar nasıl aşılabilir?

### 8.3 Önerilen yöntem

Eğitimde ağ (FCN ya da dikkat ağı) yine piksel öznitelikleri üretir, ama bunun ardından bir kümeleme adımı eklenir. Benzer piksel öznitelikleri aynı kümeye toplanır ve her sınıf için prototipler elde edilir. Testte test görüntüsü ağdan geçirilip öznitelikleri çıkarıldıktan sonra öznitelikler doğrudan sınıflandırılmaz; araya konan katmanda en benzer prototip seçilir ve piksel sınıfı buna göre belirlenir. Sunana göre işin kaba kısmı bilinen yöntemlerle, ince ayar kısmı ise prototipler üzerinden yapılır ve böylece nesne sınırlarındaki hatalar azalır.

Yöntemin adı "öğrenilemeyen prototip tabanlı parametrik olmayan anlamsal bölütleme"dir. "Öğrenilemeyen" denmesinin nedeni, kümeleme adımında herhangi bir parametrenin öğrenilmemesi ve sınıf verisine ihtiyaç duyulmamasıdır.

### 8.4 Deney düzeni

Öneri dört bölütleme modeliyle karşılaştırılır: FCN, Microsoft'un önerdiği HRNet, Swin ve SegFormer. Başarım ortalama kesişim/birleşim (mean Intersection over Union, mIoU) ile ölçülür. Deneyler 32 GB belleğe sahip 8 adet Tesla V100 GPU ile yapılmıştır. Veri kümeleri (ekrandan, 02:15:00):

- ADE20K: 150 eşya/nesne kategorisini kapsayan büyük ölçekli bir sahne ayrıştırma veri kümesi; eğitim/doğrulama/test için 20k/2k/3k görüntü.
- Cityscapes: eğitim/doğrulama/test için 2.975/500/1.524 olmak üzere 5000 açıklamalı kentsel sahne görüntüsü; sürücü, bisiklet ve trafik ışığı gibi 19 kategori.
- COCO-Stuff: COCO'dan alınan, eğitim ve test için 9.000 ve 1.000 olmak üzere 10.000 görüntü; 80 nesne, 91 eşya ve 1 etiketsiz olmak üzere 172 kategori.

Üç veri kümesi ve dört model için $3\times4=12$ karşılaştırma yapılır. Sunan deneyleri kendi donanımında yinelemeye çalışmış, ama eğitim çok yavaş ilerlediği ve yazarlar eğitilmiş model paylaşmadığı için sonuç alamamıştır.

### 8.5 Sonuçlar

Önerilen yöntem bütün veri kümesi ve omurga birleşimlerinde mevcut başarımın üstüne çıkmıştır; mIoU artışı en az 0,6, en çok 1,5 puandır. Yazarların iddiası en iyi bölütleme algoritmasını önermek değil, mevcut modelleri iyileştiren bir eklenti (plugin) sunmaktır. Görsel örneklerde ADE20K'da konteynerler, yatak üzerindeki yastıklar ve ev bölümleri; Cityscapes'te kaldırım ve yayalar; COCO-Stuff'ta gökyüzü, sörf tahtalı bir insan, yemek, zebralar, trenin körük bölgesi ve uçak kanadının alt kısmı daha iyi bölütlenmiştir. Sunanın değerlendirmesine göre yöntem, kümeleme gibi işe yaramayacağı düşünülen bir yöntemin ince ayar için nasıl kullanılabileceğini gösteren yol gösterici bir çalışmadır. Makalede 143 kaynak vardır.

**Soru:** Kümeleme epey iyileştirme sağlamış. Yazarlar kullandıkları donanımla bu ince ayarı ne kadar sürede yaptıklarını, zaman açısından bir karşılaştırma yapmışlar mı? **Cevap:** Hayır, makalede zaman karmaşıklığına dair bir ayrıntı yok.

> **Hocanın vurgusu:** Bu kazancı sağlamak için ne kadar bedel ödendiği de görülmek istenir; zaman maliyetinin de raporlanması iyi olurdu.

## 9. Stil Artırma ve İkili Normalleştirme ile Çapraz Modalite Tıbbi Görüntü Bölütleme

### 9.1 Amaç

Sekizinci sunum "Generalizable Cross-modality Medical Image Segmentation via Style Augmentation and Dual Normalization" (stil artırma ve ikili normalleştirme ile genellenebilir çapraz modalite tıbbi görüntü bölütleme) makalesini anlattı. Biyomedikal görüntü bölütleme, hekimlere yardımcı olma açısından giderek önem kazanmaktadır. Sorulan soru şudur: kaynak alanda MR görüntüleriyle eğitilen bir model, hedef alandaki BT görüntülerini doğrudan bölütleyebilir mi?

Eğitim ve test verileri arasındaki dağılım kayması (distribution shift), eğitilmiş bölütleme modellerinde ciddi başarım düşüşüne yol açar. Kaymanın nedenleri farklı edinim parametreleri, farklı görüntüleme yöntemleri ve farklı modaliteler olabilir. Bu soruna karşı en yaygın yaklaşım denetimsiz alan uyarlamasıdır (unsupervised domain adaptation, UDA): yeterli etiketli veri içeren bir alandan öğrenilen bilgiyle, etiketi yetersiz hedef alanda başarımı artıran bir transfer öğrenme türü. Ancak UDA eğitimde hedef alan verisine ihtiyaç duyar. Makale daha zor bir problem olan alan genellemesini (domain generalization, DG) ele alır: hedef alan hiç görülmeden genelleme.

Makalenin önerisi (ekrandan, 02:30:00): tek bir kaynak alanda (örneğin MR) eğitilen ve yeniden eğitim olmadan görülmemiş hedef alanda (örneğin BT) çalışabilen genellenebilir bir çapraz modalite bölütleme yöntemi. Yazarlar tıbbi görüntülerde modalite tutarsızlığının genellikle gri ton dağılımı tutarsızlığından kaynaklandığını öne sürer ve kaynak alanı rastgele farklı stillere genişleten bir modül önerir.

### 9.2 Veri kümeleri

BraTS (beyin tümörü bölütleme) 2018 veri kümesi, her hasta için farklı MR dizileri içerir: doğal T1, kontrastlı T1 (T1CE), T2 ve FLAIR. Bunlara ek olarak kalp (cardiac) MR ve BT ile karın organları (abdominal multi-organ) MR ve BT veri kümeleri kullanılmıştır. X-ray, BT ve MR görüntüleri genellikle gri tonludur. T2 ağırlıklı MR'da tümör bölgesi çevresinden daha parlak, T1'de ise tersine daha koyudur.

### 9.3 Yöntem

Yöntemin üç bileşeni vardır:

- Bezier eğrisiyle stil artırma: gri ton eşleme fonksiyonu olarak Bezier eğrileri kullanılır. 45 derecelik doğrusal eğri görüntüyü değiştirmez. Monoton artan farklı eğriler kaynağa benzer (source-similar) görüntüler, ters yönlü eğriler ise kaynağa benzemeyen (source-dissimilar) görüntüler üretir; ters eğri görüntünün tonlarını tersine çevirir.
- İkili normalleştirme: kaynağa benzer ve benzemeyen görüntü grupları için iki ayrı toplu normalleştirme (BN) katmanı kullanılır. Böylece model iki dağılımı birden öğrenir ve her BN'nin kestirdiği istatistikler o grubun stil bilgisi olarak saklanır.
- Stil tabanlı yol seçimi: testte hedef görüntünün stil bilgisine en yakın normalleştirme yolu otomatik seçilir.

### 9.4 Sonuçlar

BraTS'ta farklı yöntemlerin karşılaştırması (ekrandan, 02:35:00; Dice için yüksek, Hausdorff uzaklığı için düşük değer iyidir):

| Yöntem | T2→Flair | T2→T1 | T2→T1CE | Ort. Dice | Ort. HD (mm) |
|---|---|---|---|---|---|
| Uyarlamasız | 70,01 | 5,58 | 9,33 | 28,31 | 42,35 |
| DeepAll | 77,44 | 13,65 | 14,42 | 35,17 | 26,29 |
| IBN-Net | 76,56 | 5,41 | 6,77 | 29,58 | 39,96 |
| DSON | 75,69 | 5,75 | 9,90 | 30,45 | 31,73 |
| MLDG | 71,23 | 5,47 | 8,83 | 28,51 | 40,89 |
| DoFE | 74,91 | 5,72 | 9,31 | 29,98 | 40,08 |
| Fed-DG | 75,77 | 5,82 | 9,51 | 30,37 | 39,85 |
| Önerilen | 75,87 | 49,36 | 38,09 | 54,44 | 19,05 |

Kaynak T2 iken önerilen yöntemin ortalama Dice değeri $(75{,}87+49{,}36+38{,}09)/3=54{,}44$'tür (ara adım eklendi); yalnız FLAIR hedefinde DeepAll daha iyidir. Kaynak T1CE iken önerilen yöntemin ortalama Dice değeri 57,98'dir; T2 hedefinde 63,00 ile karşılaştırılan yöntemlerin (en çok 19,26) çok üstündedir, FLAIR hedefinde ise IBN-Net (50,23) daha iyidir. Kalp ve karın organlarında MR ile eğitilip BT ile test edilen deneylerde de önerilen yöntem iyi sonuç vermiş, bölütleme çıktıları gerçeğe yakın çıkmıştır. Ek analizlerde stil tabanlı yol seçiminin ve veri artırmanın etkinliği ayrıca gösterilmiştir.

> **Ders sonrası not:** Sunumda karşılaştırılan yöntemlerden biri "Dipol" ya da "DeepLaw" diye geçiyor; tablodaki adı DeepAll'dur.

**Soru:** Kullanılan omurga yazarların kendi mimarisi mi? **Cevap:** Sunanın kendi denemesinde kullandığı kod başka bir kaynaktan alınmıştı; orijinal veri kümesine erişim izni alınamadığı için farklılaştırılmış bir alt kümeyle denendi ve test sonucu alınamadı.

Hoca, benzer bir deneme için açık erişimli bir veri kümesi önerdi: Teknofest 2021 yarışmasında kullanılan, tıkayıcı ve kanayıcı inme bölgelerinin bölütlendiği beyin BT veri kümesi, Sağlık Bakanlığı'nın açık veri portalında herkesin kullanımına açıktır.

## 10. Dynamic Sparse R-CNN

### 10.1 R-CNN ailesi

Son sunum Dynamic Sparse R-CNN makalesini anlattı. Önce R-CNN ailesi hız açısından karşılaştırıldı (ekrandan, 02:45:00):

- R-CNN: bölge önerisi ve nesne tespiti iki aşamalı yapılır; hem maliyetli hem çok yavaştır.
- Fast R-CNN ve Faster R-CNN: Faster R-CNN bölge önerilerini öznitelik haritası üzerinde bir bölge önerisi ağıyla (RPN) üretir ve ayrı bir tespit başlığı kullanır; R-CNN'den çok daha hızlıdır.
- Mask R-CNN: Faster R-CNN'e dayanır ve onun hız özelliklerini devralır; nesne maskelerini de tahmin ettiği için daha çok hesaplama gerektirir ve biraz daha yavaştır.
- Sparse R-CNN: bütün bölgeleri işlemek yerine $N$ öğrenilmiş öneri kutusuyla önemli bölgelere odaklanır; hesaplama maliyeti düşer.
- Dynamic Sparse R-CNN: Sparse R-CNN üzerine kuruludur ve önemli bölgeleri daha fazla dikkate alır.

> **Ders sonrası not:** Sunumda Dynamic Sparse R-CNN'in 2017'de önerildiği söylendi; makale büyük olasılıkla CVPR 2023'te yayımlanmıştır (Sparse R-CNN'in kendisi 2021 tarihlidir). Sunumda "Average Prediction" denen ölçüt de Average Precision (ortalama kesinlik, AP) olmalıdır.

### 10.2 Dinamik etiket atama

Sparse R-CNN, eğitimde önerileri gerçek nesnelerle eşleştirmek için Macar algoritmasını kullanır. Bu algoritma, önerilen bölgeler ile gerçek nesneler arasındaki benzerlik ya da uzaklık ölçülerini içeren bir maliyet matrisi üzerinde çalışır ve birebir eşleştirme yapar. Makaleye göre bu eşleştirme her zaman en iyisi değildir; bu yüzden dinamik etiket atama (Dynamic Label Assignment, DLA) önerilir. Sunumda anlatılan biçimiyle: önce öneriler üretilir ve her birine bir başlangıç etiketi atanır; öneriler ile gerçek nesneler arasındaki maliyet matrisi oluşturulur; her öneri, mevcut maliyetin en düşük olduğu gerçek nesneyle ilişkilendirilir; maliyetler güncellenip adımlar yinelenir. Böylece eşleştirme daha esnek ve tutarlı olur.

<!-- BELİRSİZ: DLA'nın ayrıntısı sunumda yinelemeli yeniden atama olarak anlatıldı; makaledeki asıl mekanizma (örneğin aşamalara göre artan birden çoğa eşleştirme) karelerden doğrulanamadı. -->

### 10.3 Dinamik öneri üretimi ve merdiven yapısı

Sparse R-CNN'de öğrenilen öneri kutuları ve öznitelikleri çıkarımda bütün görüntüler için sabittir. Dinamik öneri üretimi (Dynamic Proposal Generation, DPG) bunları görüntüye göre değiştirir (ekrandan, 02:50:00):

```text
(a) Dinamik öneri üretimi
  FPN düzeyleri P2, P3, P4, P5
    -> Uzman ağırlığı üretim ağı -> uzman ağırlıkları
  Öneri uzmanı 1..4  x  uzman ağırlıkları -> Toplam -> Nihai öneriler
  Nihai öneriler + FPN öznitelikleri -> Dinamik başlık (aşama 1) -> Tahminler

(b) Merdiven yapısı
  P2 -> DWConv -> Concat(P3) -> DWConv -> Concat(P4) -> DWConv -> Concat(P5)
     -> Interpolation -> Sum -> FC1 -> ReLU -> FC2 -> Softmax -> 4 uzman ağırlığı
```

Sunumda merdiven yapısı, farklı ölçek ve en-boy oranlarındaki öznitelik haritalarının üretilip birleştirilmesi olarak anlatıldı: bazı haritalar dikdörtgen, bazıları kare biçimli bölgeleri temsil eder; birleştirilen haritalar öneri üreticisiyle görüntü koordinatlarındaki öneri kutularına çevrilir. Böylece farklı boyut ve oranlardaki nesneler daha iyi yakalanır.

### 10.4 Deneyler

Deneyler COCO 2017 veri kümesinde yapılmıştır: 118 bin eğitim ve 5 bin test/doğrulama görüntüsü, 80 nesne sınıfı. Değerlendirme ölçütü COCO AP'dir. ResNet omurgasıyla A100 GPU'larda eğitim 37 saat sürmüştür. Aynı epok sayısında Dynamic Sparse R-CNN, sunuma göre Sparse R-CNN'den yaklaşık 2, Faster R-CNN'den yaklaşık 7 AP puanı yüksektir.

Ekrandaki grafiklerde (ekrandan, 02:55:00) iterasyon sayısına göre AP eğrisinde Dynamic Sparse R-CNN baştan sona Sparse R-CNN'in üstündedir. Aşama başına karşılaştırma:

| Aşama | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Sparse R-CNN (AP) | 14,6 | 30,8 | 40,0 | 43,7 | 44,8 | 45,0 |
| Dynamic Sparse R-CNN (AP) | 18,7 | 39,8 | 44,8 | 46,4 | 46,9 | 47,2 |

Son aşamadaki fark $47{,}2-45{,}0=2{,}2$ AP puanıdır (ara adım eklendi); sunumdaki "yaklaşık %2" ifadesiyle uyumludur. Makalenin önerdiği gelecek çalışmalar: eğitim süresi Sparse R-CNN'in 27 saatine karşı 37 saat olduğu için optimize edilmeli; parametre sayısı ve bellek maliyeti azaltılmalı; üç bileşenli tasarım fikri dönüştürücü tabanlı dedektörlerde de denenmelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:21:17): FlexiViT sonuç grafiğinde yatay ve dikey eksenler neyi gösteriyor? FlexiViT neden bir eğri, diğer modeller neden tek nokta olarak çizilmiş?

> **Cevap:** Yatay eksen TPUv3'te görüntü başına çıkarım süresi (ms/img), dikey eksen ImageNet-1k doğruluğudur (ekrandan, 01:20:00). FlexiViT tek bir modelle farklı yama boyutlarında çalışabildiği için her yama boyutu farklı bir hız-doğruluk noktası verir ve bunlar bir eğri oluşturur. Diğer modellerde yama boyutu ya da mimari sabit olduğu için tek bir sonuç vardır.

**Soru 2** (derste sözlü, 01:23:43): FlexiViT çubuk grafiklerinin yatay eksenindeki /30 ve /16 ne anlama gelir?

> **Cevap:** Yama boyutlarıdır: ViT-B/30 ve ViT-B/16 sırasıyla 30 ve 16 piksellik yamalarla eğitilmiş modellerdir. Grafikler FlexiViT-B'yi bu iki boyutta sınıflandırma, panoptik bölütleme, tespit, görüntü-metin erişimi ve anlamsal bölütleme görevlerinde karşılaştırır.

**Soru 3** (derste sözlü, 01:38:23): Vox2Cortex'te problem hangi açıdan ele alınmış; kortikal kalınlığın ölçülmesi ya da tahmini üzerine mi?

> **Cevap:** Evet; amaç MR görüntülerinden kortikal yüzeyleri (pial ve beyaz madde) hızlı çıkarmak ve buradan kortikal kalınlığı doğru elde etmektir.

**Soru 4** (derste sözlü, 02:23:02): ProtoSeg'de kümeleme ile sağlanan iyileştirmenin zaman maliyeti raporlanmış mı?

> **Cevap:** Makalede zaman karmaşıklığına dair bir karşılaştırma yoktur. Hoca, kazancın bedelini görmek için bunun da verilmesinin iyi olacağını belirtti.

## Dersin Toparlaması

Bu derste dokuz makale sunumu ile dönem tamamlandı. Sunumlar bilgisayarla görmenin farklı alanlarını kapsadı. Öznitelik eşleme tarafında SIFT, uzamsal piramit eşleme ve görüntü piramidi gibi klasik fikirlerin ScaleNet'te derin bir ölçek tahmini katmanına dönüştüğü görüldü. Şerit tespitinde SVD ile şeritlerin düşük boyutlu bir temsille ifade edilmesi (Eigenlanes), hareket tahmininde ise şeritlerin graf olarak temsil edilip dikkat mekanizmasıyla işlenmesi anlatıldı. Dönüştürücü tarafında FlexiViT, rastgele yama boyutuyla eğitilen tek bir modelin farklı hız-doğruluk noktalarında çalışabildiğini gösterdi.

Üç boyutlu yapı ve tıbbi görüntüleme sunumlarında Vox2Cortex CNN ile GNN'i birleştirerek kortikal yüzeyleri saniyeler içinde çıkardı; LOLNeRF tek görünümlü görüntülerden NeRF öğrendi; ikili normalleştirme yöntemi gri ton stil artırmasıyla MR'dan BT'ye genelleme sağladı. Bölütleme ve tespitte ProtoSeg parametrik olmayan prototiplerle mevcut modelleri iyileştirdi, Dynamic Sparse R-CNN ise dinamik etiket atama ve dinamik öneri üretimiyle Sparse R-CNN'den yüksek AP elde etti. Hocanın yorumları, problemi doğru tanımlamanın, alan uzmanlarıyla çalışmanın ve elde edilen kazancın hesaplama bedelini de raporlamanın önemini öne çıkardı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
