# Ders 4 Genişletilmiş Notu: Proje Sunumları: Dikkat Dağıtıcıya Duyarlı Nesne Takibi, Pan-Sharpening, Mr. DETR, Veri Seti Damıtma ve Molmo

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Sunum 1: Görsel Nesne Takibinde Dikkat Dağıtıcıya Duyarlı Bellek (DAM4SAM)
- 3. Sunum 2: Pan-Sharpening için Uyarlanabilir Dikdörtgen Konvolüsyon (ARConv)
- 4. Sunum 3: Mr. DETR, Detection Transformer için Çok Yollu Eğitim
- 5. Sunum 4: Karmaşık Sahnelerde Veri Seti Damıtma (EDF)
- 6. Sunum 5: Molmo ve PixMo, Açık Görsel-Dil Modeli
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders, öğrencilerin dönem projelerini sunduğu bir oturumdur. Her öğrenci bir CVPR bildirisini seçti, bildiriyi kimlerin yaptığını ve konuyu neden seçtiğini anlatarak başladı, yöntemi açıkladı, yöntemi kendi ortamında yeniden çalıştırdı ve çoğu durumda küçük bir değişiklik ya da ek karşılaştırma yaptı. Beş sunum yapıldı. Her sunumun sonunda hoca, öğrencinin makaleye kendi katkısının ne olduğunu, hangi veri setinin kullanıldığını ve sonuçların makaledeki sonuçlarla neden farklı çıktığını sordu.

> **Hocanın vurgusu:** Soruların amacı kimseyi sıkıştırmak değil, konunun daha net anlaşılmasıdır. Projede yalnız hazır modeli çalıştırmak ile yöntemi değiştirip karşılaştırmalı sonuç üretmek arasındaki fark önemlidir.

## 2. Sunum 1: Görsel Nesne Takibinde Dikkat Dağıtıcıya Duyarlı Bellek (DAM4SAM)

İncelenen bildiri: "A Distractor-Aware Memory for Visual Object Tracking with SAM2" (DAM4SAM). Bildiri Ljubljana Üniversitesi'nden iki araştırmacının çalışmasıdır.

### 2.1 Görsel nesne takibi ve zorlukları

Görsel nesne takibinde (Visual Object Tracking, VOT) amaç, ilk karede tanımlanan bir hedefin video boyunca her karede konumunun belirlenmesidir. Girdi, video ile ilk karedeki sınırlayıcı kutudur. Çıktı, sonraki tüm karelerde hedefin konumudur; bu konum bir kutu (bbox) ya da bir maske olabilir (ekrandan, 00:10:00).

Slaytta sayılan zorluklar (ekrandan, 00:10:00):

- Şekil değişimi (deformation): hedef hareket ettikçe biçimi değişir. Sunumu yapan kişi, konuşurken kendi duruşunun da sürekli değiştiğini örnek verdi.
- Kapanma (occlusion): hedef ekrandan çıkabilir ya da önüne başka bir nesne geçebilir.
- Hızlı hareket ve ölçek değişimi: kamera yakınlaşıp uzaklaşabilir (zoom in, zoom out).
- Distractor, yani benzer görünümlü nesneler: en önemli zorluk budur. Örnek: masada yan yana iki benzer şişe vardır ve şişeler birbirinin önüne geçer. Bu anlarda takibin diğer şişeye kaymaması gerekir.

### 2.2 Temel model: SAM2 ve belleği

Bildirinin temel aldığı model SAM2'dir (Segment Anything Model 2, Meta). SAM2 kodlayıcı-çözücü yapısında, bellek tabanlı bir modeldir. Yalnız kutu çizip kutuyu izlemez, kutunun içindeki nesnenin maskesini de üretir.

SAM2'nin belleği sabit boyutludur ve boyutu baştan parametre olarak verilir. Slayttaki çizimde (ekrandan, 00:15:00) bellek, sabit (FIXED) tutulan ilk kare ile $t-6, \dots, t-1$ karelerinden oluşan bir FIFO tamponudur. Her yeni karede "always update" kuralıyla son kare belleğe girer, en eski kare çıkar. Memory attention katmanı, güncel kareyi işlerken bellekteki bu kareleri kullanır. Bu sayede model, nesnenin en son görünümünü sürekli hafızasında tutar ve distractor durumlarında diğer modellere göre başarılıdır.

Sorun da buradan doğar. Hedef ile ona çok benzeyen bir nesne (sunumdaki örnekte iki ikiz kardeş) iç içe girdiğinde model bazı karelerde yanlış maske üretir. Bellek koşulsuz güncellendiği için bu yanlış maskeler belleğe yazılır, bellek hatalı bilgiyle kirlenir ve hata birikir. Sonunda izleyici, görünümü aynı ama istenenden farklı bir nesneyi takip etmeye başlar.

### 2.3 DAM4SAM'in çözümü

Slaydın alt başlığı yaklaşımı özetler: modeli yeniden eğitmeden, yalnız bellek yönetimini değiştirmek (ekrandan, 00:15:00). Bellek iki tampona ayrılır:

- DRM FIFO (distractor resolving memory): başında ilk kare sabit (FIXED) olarak durur. Geri kalan yuvalara zaman damgası olmadan, yalnız belirli koşulları sağlayan kareler yazılır. Bunlar görüntüde benzer nesnelerin (alt maskelerin) bulunduğu ama hedefin yine de doğru bulunduğu karelerdir. Sonraki karelerde model bu öğretici örneklere bakarak hedefi ayırt eder.
- RAM FIFO (recent appearance memory): $t-2\Delta$, $t-\Delta$, $t-1$ gibi son görünümleri tutar.

Her iki tampona yazımı "memory management" bloğu denetler. Herhangi bir eğitim yoktur. Sunumu yapan kişi, SAMURAI gibi başka SAM2 tabanlı izleyicilerin de iyileştirmeyi büyük ölçüde bellek yönetimi tarafında yaptığını gözlediğini söyledi.

DRM'e yazım için beş koşul anlatıldı (sözlü):

- Tahmin edilen maske boş olmamalıdır. Maske yoksa DRM güncellenmez.
- İki DRM güncellemesi arasında en az 5 kare geçmiş olmalıdır.
- Distractor sinyali olmalıdır: model bir alt maske üretmeli ve bu alt maske ana maskeden yeterince ayrışmalıdır; eşik sabit 0.7'dir.
- Takip güvenilir olmalıdır: tahmin edilen IoU skoru 0.8'den büyük olmalıdır.
- Maske alanı, son 10 karenin medyan maske alanından en fazla yaklaşık %20 (artı ya da eksi) sapmalıdır. Nesne hareket ettikçe alan değişebilir, bu tolerans bunu karşılar.

Beş koşulun hepsi sağlanırsa kare DRM'e yazılır, biri bile sağlanmazsa yazılmaz.

### 2.4 DiDi veri seti ve metrikler

Distractor olaylarının yoğun olduğu bir veri setine ihtiyaç vardır, ama mevcut takip benchmarklarında distractor olayları nadirdir. Bu yüzden yazarlar, mevcut veri setlerinden distractor içeren sekansları toplayarak DiDi (Distractor-Distilled) adında bir değerlendirme seti oluşturdu (ekrandan, 00:20:00):

| Alt küme | Sekans | Özellik |
|---|---|---|
| GOT-10k | 4 | Kısa süreli, genel nesne takibi |
| LaSOT | 86 | Uzun süreli takip; ölçek/görünüm değişimi, occlusion |
| UTB180 | 56 | Su altı videoları; bulanık ve düşük görünürlük |
| VOT2020 | 7 | Uzun süreli kayıp ve hedefi yeniden bulma |
| VOT2022 | 27 | Kısa, yoğun distractor ve hızlı hedef değişimi |
| Toplam | 180 | |

Toplam $4+86+56+7+27 = 180$ sekanstır.

Değerlendirmede üç metrik birlikte kullanılır (ekrandan, 00:20:00):

- Quality: tüm karelerde ortalama IoU.
- Accuracy: yalnız IoU > 0 olan karelerde ortalama IoU. Yani modelin bir tahmin üretebildiği karelerde tahminin ne kadar iyi olduğu.
- Robustness: IoU > 0 olan karelerin oranı. Hedefi yalnız bulmak değil, video boyunca kaybetmeden izleyebilmek bunu belirler.

Makaledeki sonuçlarda DAM4SAM, SAM2'ye göre Quality ve Accuracy'de yakın değerler verirken asıl iyileşmeyi Robustness'ta (yaklaşık 0.94) sağlar. Bellek tabanlı bir başka model olan SAMURAI da iyi sonuç verir.

### 2.5 Öğrencinin eklentisi: AC-DAM4SAM

Öğrenci, DRM yazma kuralını iki yönden zayıf buldu. Birincisi, hedef kısa süreli de olsa başka renkteki benzer bir nesneyle (örneğin mavi ve kırmızı iki araba) karışırsa DRM'e yanlış kare yazılabilir. İkincisi, 0.7 ve 0.8 gibi sabit eşikler videodan videoya uygun olmayabilir. Buna karşı iki koruma mekanizması eklendi (ekrandan, 00:25:00).

**Görünüm tutarlılığı kapısı (ACG):**

- Hedefin ilk karedeki HSV histogramı $h_{init}$ alınır. HSV, hem rengi hem parlaklığı temsil eder.
- Bir EMA şablonu $h_t^{ema}$ tutulur ($\alpha = 0.05$). Şablon yalnız yüksek güvenli karelerde güncellenir; bu, nesnenin görünümünün zamanla değişebilmesine izin verir.
- Her karede mevcut histogram $h_t^{cur}$ hesaplanır ve Bhattacharyya katsayısıyla benzerlik bulunur:

$$s_t = \max\big(BC(h_t^{cur}, h_t^{ema}),\ BC(h_t^{cur}, h_{init})\big)$$

- $s_t \ge \tau_{app} = 0.55$ ise DRM yazımına izin verilir. Benzerlik düşükse ($s_t < 0.55$) ve bu art arda 3 kez olursa DRM yazımı tamamen kapatılır.

**Uyarlanabilir IoU eşikleri (AIT):**

- Son 30 karenin tahmin edilen IoU (pIoU) değerleri sıralanır ve 40. yüzdelik alınır: $\tau_t^{pIoU} = \max(P_{40}, 0.70)$. Eşik en az 0.70 olur.
- Son 30 karenin alt-maske IoU değerlerinin 60. yüzdeliği alınır: $\tau_t^{maskIoU} = \min(P_{60}, 0.80)$. Eşik en fazla 0.80 olur.
- Sekans başında yeterli veri yokken özgün sabit eşiklere dönülür.

Güncellenmiş DRM yazım koşulları: $pIoU_t \ge \tau_t^{pIoU}$, alt-maske $IoU_t \ge \tau_t^{maskIoU}$ ve $s_t \ge 0.55$. Herhangi biri sağlanmazsa DRM'e yazılmaz. Bellek yapısı (RAM ve DRM) aynı kalır; değişen yalnız DRM yazma kuralıdır.

<!-- BELİRSİZ: ACG kısaltmasının açılımı karede kısmen kesik görünüyor ("...m Tutarlılığı Kapısı"); "Görünüm Tutarlılığı Kapısı" olarak okundu. -->

### 2.6 Deneyler ve sonuçlar

Karşılaştırılan dört yöntem: DAM4SAM, AC-DAM4SAM, SAMURAI ve Cutie. İlk üçü SAM2 tabanlıdır; SAMURAI hareket bilgisini kullanan (motion-aware) bir yaklaşımdır. Cutie farklı mimarili, daha güncel bir segmentasyon tabanlı izleyicidir.

Genel performansta Quality ve Accuracy'de SAM2 tabanlı üç yöntem birbirine yakındır, SAMURAI biraz önde, Cutie belirgin biçimde geridedir. Robustness yaklaşık 0.8 dolayında kaldı. Öğrenci 180 sekansı defalarca baştan çalıştırmasına rağmen makaledeki yaklaşık 0.94 Robustness değerine ulaşamadığını ve sebebini bulamadığını söyledi.

Alt kümelere göre sonuçlar ve başarı eğrileri (ekrandan, 00:30:00):

- GOT-10k: yöntemler arasında belirgin fark yok (Cutie hariç).
- LaSOT ve UTB180: hedef ekrandan kaybolmadan sürekli hareket ettiği için SAMURAI'nin hareket modeli avantajlıdır.
- VOT2020: AC-DAM4SAM en iyisidir, özellikle Robustness'ta. Bu alt kümede uzaktaki bir nesne bir süre (örneğin bir şemsiyenin altında) tamamen kaybolup sonra yeniden görünür; uzun soluklu kayıpların olduğu bu durumda eklenen kapı işe yarar.
- VOT2022: kısa süreli ama yoğun distractor içerir; özgün DAM4SAM üç metrikte de en iyidir.

Başarı eğrisi her IoU eşiğinde başarılı kare oranını gösterir. Eğri lejantlarındaki değerler (ekrandan, 00:30:00): VOT2020'de DAM4SAM 0.64, AC-DAM4SAM 0.69, SAMURAI 0.58, Cutie 0.42; VOT2022'de sırasıyla 0.28, 0.26, 0.24, 0.12.

Hız: SAM2 tabanlı yöntemler öğrencinin bilgisayarında yaklaşık 3.7 ile 4 FPS arasında çalıştı; ek işlem yapan sürümler biraz daha yavaştı. Cutie sabit 480 piksellik çözünürlükte genellikle 15 FPS'in üstünde (çoğunlukla 20-25 FPS) çalıştı, ama ortalama başarısı yaklaşık 0.65'ten 0.50'ye düştü. Öğrenci, 180 sekansın SAM2 tabanlı üç modelde yaklaşık 5 gün, Cutie'de yaklaşık bir saat sürdüğünü söyledi. Ortalama sıralama (mean ranking) grafiğinde AC-DAM4SAM özgün yöntemle yarışır düzeydedir, VOT2020'de açıkça öndedir.

Bulgular: DiDi, yoğun distractor içerdiği için bellek yönetimli modellere uygun, Cutie'nin işine gelmeyen bir veri setidir. Hız tek başına yeterli değildir; başarı hızla doğru orantılı gelmez.

Öğrenci ayrıca bir web arayüzü (DAM4SAM Studio) hazırlamıştı: ilk karede kutu seçilir, yöntem çalıştırılır, hangi karenin DRM'e hangisinin FIFO'ya girdiği izlenir (ekrandan, 00:35:00). Demo oturum sırasında tamamlanamadığı için sonuçları gösterilemedi.

## 3. Sunum 2: Pan-Sharpening için Uyarlanabilir Dikdörtgen Konvolüsyon (ARConv)

İncelenen bildiri: "Adaptive Rectangular Convolution for Remote Sensing Pansharpening" (Çin'deki University of Electronic Science and Technology of China kaynaklı). Öğrenci modelin başına kendi tasarladığı grup tabanlı bir yaklaşım ekledi.

### 3.1 Multispektral ve pankromatik görüntü

Multispektral görüntüleme (MSI), standart kameralara göre spektral açıdan daha ayrıntılı veri yakalar. Multispektral algılayıcılar ışığı birkaç banda böler; bu bantlar kızılötesi ve morötesi gibi insan gözünün görmediği dalga boylarını da içerebilir. RGB'de 3 bant varken multispektral görüntüde 4-10 bant olabilir. Bunun bedeli olarak, fiziksel kısıtlar yüzünden uzamsal çözünürlük düşüktür (ekrandan, 00:40:00).

Pankromatik görüntü bunun tersidir: tek kanallıdır ama uzamsal çözünürlüğü çok yüksektir. Pan-sharpening, iki görüntünün iyi yanlarını tek bir görüntüde, yani hem spektral olarak zengin hem uzamsal olarak keskin bir görüntüde birleştirmektir.

### 3.2 Literatür

- PanNet: PAN ve MS görüntülerini yüksek geçiren filtreden geçirip modeli öyle eğitir. Pan-sharpening'in en büyük güçlüklerinden biri keskin kenarların yeniden oluşturulmasıdır; bu çalışma buna odaklanır.
- FusionNet (detail injection based deep convolutional network): veriyi doğrudan vermek yerine pankromatik ve multispektral görüntülerin farkını ağa verir; diğer CNN çözümlerine göre daha az iterasyonda yakınsar.
- CANConv: sıradan konvolüsyonda ağırlıklar kanal bazında öğrenilir; burada segmentasyon yapılarak aynı kanalda farklı bölgeler (ağaçlık, çöl, deniz) için farklı ağırlıklar öğrenilir.

### 3.3 ARConv'un fikri ve uygulanışı

ARConv, her piksel için uygulanacak konvolüsyon çekirdeğinin yüksekliğini ve genişliğini kendisi öğrenir. Normalde $3\times3$, $5\times5$ gibi sabit çekirdekler kullanılırken burada bir piksel için $3\times5$, bir başkası için başka bir boyut olabilir. Gerekçe: görüntüde farklı ölçekte nesneler vardır; arabalar çok küçük, binalar çok büyüktür.

Her piksele farklı boyutlu konvolüsyon uygulamak GPU'nun çalışma biçimine uygun değildir. Bu yüzden şu yol izlenir:

- Sabit sayıda örnekleme noktasından oluşan bir ızgara kullanılır (örnekte $5\times3$).
- Bu ızgara, her pikselin öğrendiği yükseklik ve genişliğe göre yayılır; noktalar piksel merkezlerine denk gelmediği için değerleri bilineer interpolasyonla hesaplanır.
- Her piksel, o pikselde öğrenilen boyutlarla konvolüsyon yapıldığında görülecek bölgeyi temsil eden $5\times3$'lük bir blokla yer değiştirir. Böylece görüntü boyutu 15 katına çıkar.
- Bu büyütülmüş harita üzerinde çekirdek boyutu ve stride'ı $5\times3$ olan sıradan bir konvolüsyon uygulanır.

Özgün çalışmada ARConv, U-Net'teki sıradan konvolüsyonların yerine konur.

### 3.4 Öğrencinin değişikliği: grup tabanlı öğrenme

Öğrenci, makaledeki öğrenilmiş yükseklik ve genişlik haritalarına bakarak bu değerlerin genellikle nesnelerin çevresinde ve nesnelerin şekline göre öğrenildiğini gözledi (örneğin bir binanın üst kısmı haritada olduğu gibi seçilebiliyordu). Buradan, pikselleri gruplayıp her grup için tek bir boyut öğrenme fikri çıktı.

Modelin başına bir Group Learner katmanı eklendi. Bu katman her piksel için bir offset, yani pikselin ait olduğu grubun merkezine uzaklığını öğrenir. Bu da yine piksel bazında bir öğrenmedir; boyutu küçültmek için bir pooling-unpooling stratejisi kuruldu. Buradaki güçlük, pooling uygulanan değerlerin öznitelik haritası değil uzunluk değerleri olmasıdır.

- Max Magnitude Pooling: varsayılan max pooling her kanal için ayrı ayrı maksimumu alır; burada tüm kanal birlikte ele alınarak pooling yapılır. Sonra grup offsetleri ve bunlara göre yükseklik ve genişlik değerleri öğrenilir.
- Normalized Bilinear Unpooling: öğrenilen değerleri özgün boyuta geri döndürür. Düz max unpooling iki nedenle uygun değildir: öğrenilen yükseklik ve genişlikte $2\times2$'lik katı bloklar oluşturur ve çok yüksek frekanslı sıçramalara yol açar.

**Sayısal örnek (ekrandan, 00:45:00):** Pooling sonrası $2\times2$ harita $\begin{bmatrix} a & b \\ b & b \end{bmatrix}$ ile öğrenilmiş yükseklikler $a = 2$, $b = 5$ olsun. Değerler $4\times4$'lük haritada kendi konumlarına yerleştirilir (diğer hücreler 0): $a$ sol üst köşede (0,0), $b$'ler (1,2), (2,1) ve (2,2) konumlarındadır. Bu harita bilineer çekirdekle

$$K = \begin{bmatrix} 0.25 & 0.5 & 0.25 \\ 0.5 & 1 & 0.5 \\ 0.25 & 0.5 & 0.25 \end{bmatrix}$$

konvolüsyona sokulur ve sonuç, her hücreye katkı veren ağırlıkların toplamına bölünerek normalize edilir.

- (1,1) hücresi: komşuları (0,0)'da $a$ (köşegen, ağırlık 0.25), (1,2) ve (2,1)'de $b$ (yan, ağırlık 0.5), (2,2)'de $b$ (köşegen, ağırlık 0.25). Değer $\frac{0.25\cdot 2 + 0.5\cdot 5 + 0.5\cdot 5 + 0.25\cdot 5}{0.25+0.5+0.5+0.25} = \frac{6.75}{1.5} = 4.5$ (ara adım eklendi).
- (0,1) hücresi: komşuları $a$ (yan, 0.5) ve (1,2)'deki $b$ (köşegen, 0.25). Değer $\frac{0.5\cdot 2 + 0.25\cdot 5}{0.75} = 3$ (ara adım eklendi).
- Yalnız $b$ komşusu olan hücreler $b = 5$ olur.

Sonuç haritası (python ile doğrulandı):

$$\begin{bmatrix} 2 & 3 & 5 & 5 \\ 3 & 4.5 & 5 & 5 \\ 5 & 5 & 5 & 5 \\ 5 & 5 & 5 & 5 \end{bmatrix}$$

Öğrencinin belirttiği gibi işaretli hücrede öğrenilen yükseklik 4.5 olur; max unpooling kullanılsaydı bu hücre $a$'nın bloğunda kaldığı için 2 olurdu. Normalize bilineer unpooling, kenarlardaki çekirdek boyutlarını yumuşatır.

> **Ders sonrası not:** Slayttaki hücre formülleri kısaltılmış yazılmış (örneğin $\frac{a+b}{0.5+0.25}$); doğru ifade ağırlıklı toplamdır, $\frac{0.5a+0.25b}{0.5+0.25}$. Sözlü verilen 4.5 sonucu ağırlıklı toplamla tutarlıdır.

Bu değişiklikten sonra mimari özgün çalışmadaki gibi devam eder.

### 3.5 Veri seti ve metrikler

Özgün çalışma üç veri seti kullanır; öğrenci zaman kısıtı ve bir veri setinin güvenilir olmayan bir paylaşım bağlantısıyla dağıtılması yüzünden yalnız QuickBird veri setini kullandı. QuickBird ticari bir uydudur; geniş alan görüntülerinden kesilmiş parçalar içerir. Açık alt kümede 1905 eğitim örneği vardır (özgün çalışmada yaklaşık 9000).

Pan-sharpening'de kullanılan metrikler:

- SAM (Spectral Angle Mapper): pikseldeki renk değerlerini bir vektör olarak ele alır ve vektörler arasındaki açıyı karşılaştırır. Görüntü %50 karartıldığında vektörün yalnız büyüklüğü değişir, açısı değişmez; bu yüzden parlaklık farkını algılamaz.
- ERGAS: ortalama spektral hatayı ölçer. Ortalamaya dayandığı için bozulmanın hangi kanalda olduğunu ayırt edemez; farklı kanallarda bozulmuş iki görüntüyü aynı değerlendirebilir.
- Q4 (Universal Image Quality Index, Q-index): hem uzamsal hem spektral kaliteyi ölçen daha genel bir metriktir (ekrandan, 00:50:00):

$$Q = \left(\frac{\sigma_{xy}}{\sigma_x\sigma_y}\right)\cdot\left(\frac{2\bar x\bar y}{\bar x^2+\bar y^2}\right)\cdot\left(\frac{2\sigma_x\sigma_y}{\sigma_x^2+\sigma_y^2}\right)$$

Üç çarpan sırasıyla korelasyonu (kenar, doku ve özniteliklerin hizalanması), parlaklık bozulmasını (ortalama) ve kontrast bozulmasını (varyans) modeller. Q4 sürümü ayrıca spektral bantlar arasındaki istatistiksel ilişkinin korunmasını da hesaba katar.

### 3.6 Sonuçlar

U-Net mimarisinde konvolüsyon katmanları beş farklı türle değiştirilerek karşılaştırıldı: öğrencinin grup tabanlı ARConv'u, ARConv, deformable konvolüsyon, multiscale konvolüsyon ve varsayılan konvolüsyon. Öğrenci sonuçlarının makaledekilerle uyuşmadığını belirtti.

- Spektral metriklerde (SAM, ERGAS) multiscale yapı en iyisidir. Öğrenciye göre sebep, multiscale konvolüsyonların yoğun konvolüsyon katmanlarından oluşmasıdır.
- Q4'te öğrencinin yöntemi birincidir. Spektral metriklerde daha kötü olup Q4'te en iyi çıkması, uzamsal yeniden oluşturmada (köşeler gibi keskin noktalarda) daha iyi olduğunu düşündürür.
- Yeniden oluşturulan görüntüler gözle ayırt edilemediği için ortalama mutlak hata haritası çizildi: grup tabanlı yöntem bina ve yol köşelerinde daha az hata yaptı; sıradan U-Net yol ortalarında küçük noktasal hatalar üretti.
- Öğrenilen yükseklik/genişlik haritalarında ARNet çok sayıda sivri, yüksek frekanslı değişim gösterirken grup tabanlı model daha yumuşak haritalar üretti; su bölgesinde bu açıkça görülür (ekrandan, 00:55:00).
- Grup merkezleri haritalandığında beklenenin aksine merkezler nesne merkezlerinde toplanmadı. Pek çok pikselin grup merkezi görüntünün dışına düştüğü ve kırpıldığı (clip) için en kalabalık gruplar görüntü köşelerinde toplandı. $512\times512$'lik bir görüntüde 262 bin ayrı yükseklik-genişlik değeri yerine 11.456 grup oluştu; öğrenilen değer sayısı belirgin biçimde azaldı. Daha derin bir katmanda grup merkezlerinin de nesne şekillerini (liman ve deniz sınırı) izlediği görüldü.

<!-- BELİRSİZ: Öğrencinin modelinin adı altyazıda "Garnet", slaytta "SARNet" olarak geçiyor; öğrenci slayttaki adı değiştirmeyi unuttuğunu söyledi. -->

Soru-cevap kısmında öğrenci, U-Net mimarisi aynı kaldığı için konvolüsyon türleri değişse de sonuçların birbirine çok yakın çıktığını söyledi. Özgün ARNet'in Q4 değeri makaledekinden kötü, spektral değerleri ise daha iyi çıktı. Öğrenciye göre sebep, verinin küçük bir alt kümesinin kullanılmasıdır: alt küme benzer renkler içerdiği için spektral bilgi iyi korundu, ama veri azlığı yüzünden model uzamsal yeniden oluşturmayı öğrenemedi.

## 4. Sunum 3: Mr. DETR, Detection Transformer için Çok Yollu Eğitim

İncelenen bildiri: "Mr. DETR: Instructive Multi-Route Training for Detection Transformers" (Hong Kong Üniversitesi, Visual AI Lab). Alan: nesne tespiti.

### 4.1 Nesne tespiti

Nesne tespiti, bir görüntüdeki nesneleri hem sınıflandırıp hem konumlandırarak bulma sürecidir. Genellikle sınırlayıcı kutular ve bunların üzerinde etiketler ile güven skorları kullanılır. Kullanım alanları: otonom sürüşte trafik ışığı, trafik levhası ve yaya tespiti; güvenlik ve gözetim sistemleri; tıbbi görüntüleme ve teşhis.

### 4.2 DETR'ın getirdiği

DETR'dan önceki geleneksel modeller çok aşamalı ve anchor tabanlıdır: görüntüye çok sayıda hazır kutu yerleştirilir ve her kutuda nesne olup olmadığı kontrol edilir. Bu çok fazla hesaplama ve çok sayıda aday kutu demektir. Ayrıca aynı nesne için birden fazla kutu üretildiğinden NMS (non-maximum suppression) gerekir: en yüksek skorlu kutu seçilir, diğerleri silinir.

DETR'da nesneler doğrudan küme olarak tahmin edilir. Her object query bir nesneyi temsil etmeyi öğrenir; yüzlerce anchor kutu yerine doğrudan nesne ve kutu tahmin edilir. Aynı nesne için çok sayıda kutu üretilmediği için NMS gerekmez. Eğitimde Hungarian eşleme ile her nesneye bir tahmin atanır. Sonuç, giriş görüntüsünden son tahmine giden tek bir uçtan uca (end-to-end), transformer tabanlı akıştır.

DETR akışı:

- Giriş görüntüsü bir CNN omurgadan geçirilir ve öznitelik haritaları (kenar, şekil, nesne özellikleri) çıkarılır.
- Transformer kodlayıcı, nesnelerin birbirine göre konumu ve global bağlam gibi ilişkileri öğrenir; bu, aynı nesneye ait piksellerin gruplanması gibi düşünülebilir.
- Çözücüye object query'ler verilir. Bunlar öğrenilebilir vektörlerdir; her biri bir nesneyi temsil etmeyi öğrenir.
- Tahmin başı (prediction head) her query için sınıfı ve kutuyu tahmin eder; Hungarian eşleme burada kullanılır.

### 4.3 DETR'ın dezavantajları

Slayttaki dört madde (ekrandan, 01:15:00):

- Yavaş yakınsama (convergence): modelin iyi sonuç vermeye başlaması, yani eğitimin kararlı hale gelmesi geleneksel modellere göre uzun sürer.
- Küçük nesneleri saptamada güçlük: küçük nesnelerden öznitelik çıkarımında daha az bilgi elde edilir.
- Uzun eğitim süreci: ilk DETR modelleri yüzlerce epoch ile eğitilir.
- Query optimizasyonunda zorluk: sınırlı denetim (supervision) yüzünden query öğrenimi kararsız olabilir.

### 4.4 One-to-one, one-to-many ve çok yollu eğitim

- One-to-one: her nesneye yalnız bir tahmin (query) eşlenir. Denetim sınırlı olduğu için yakınsama yavaşlar. Kayıp, eşleşen tahminlerin sınıflandırma ve kutu kayıplarının toplamıdır.
- One-to-many: bir nesne birden fazla tahminle eşlenebilir. Model daha hızlı öğrenir, ama aynı nesne için birden çok tahmin oluşabildiğinden yinelenen tahmin (duplicate prediction) sorunu çıkar ve ek filtreleme gerekir.
- Çok yollu (multi-route) eğitimde her yolun bir katsayısı olur ve bütün yolların kayıpları katsayılarla toplanarak tek bir kayıp elde edilir.

Mr. DETR iki yaklaşımın avantajını birleştirir: eğitim sırasında yardımcı one-to-many yolları eklenir, çıkarımda bu yollar atılır ve model one-to-one yapıya döner. Çoğu iyileştirme modeli ağırlaştırıp tahmin süresini uzatırken burada ek yollar yalnız eğitimde kullanıldığından çıkarım maliyeti artmaz.

### 4.5 Mr. DETR yapısı

One-to-one ve one-to-many görevleri tamamen aynı çözücüyü paylaşırsa çatışabilir: bir query bir görevde pozitif, ötekinde negatif olabilir ve öğrenme karışır. Mr. DETR'ın çözümü farklı görevleri farklı yollara öğretmektir (ekrandan, 01:20:00):

- route-2: ana tahmin yolu, klasik DETR akışı. One-to-one eşleme kullanır (o2o FFN) ve çıkarımda aktif kalan tek yoldur.
- route-1: one-to-many yolu. Ana yolu bozmaması için FFN aşamasında ayrılır (o2m FFN).
- route-3: one-to-many yolu; query'lere bir "o2m instruction" token eklenir ve Instructive Self-Attention ile işlenir. Yönlendirici yol gibi düşünülebilir. Self-attention ağırlıkları yollar arasında paylaşılır (share), instruction token işlem sonunda atılır (discard instruction).
- Cross-attention katmanı ortaktır; burada query'ler kodlayıcı çıktısıyla (görüntü öznitelikleriyle) etkileşir.

Self-attention, hangi özniteliğin hangisiyle ilişkili olduğuna bakar (örneğin masada oturan bir insanın görüntüsünde insan ve masa öznitelikleri arasındaki ilişki). Instructive self-attention ise instruction token'ları kullanarak object query'lerin öğrenme sürecini yönlendirir.

### 4.6 Deney ve sonuçlar

- Ortam: Google Colab, NVIDIA T4 GPU.
- Veri: COCO 2017 doğrulama kümesi (yaklaşık 5000 görüntü).
- Modeller: DETR-R50 (Mr. DETR çalışmasında yer almıyor, öğrenci akışı görmek için ekledi), Align-DETR ve Align-DETR üzerine Mr. DETR; hazır ağırlıklar kullanıldı; 12 ve 24 epoch'luk sürümler.
- Metrikler: AP (doğru nesne bulma ve doğru konumlandırma), AP50 (IoU %50 üzerindeyse başarılı), AP75 (daha katı, IoU %75), AP_S, AP_M, AP_L (küçük, orta, büyük nesnelerde başarı).

Öğrencinin sonuçları makaledekilerle neredeyse aynıdır; bunda hazır ağırlıkların etkisi büyüktür, Align-DETR'daki küçük fark GPU ve ortamdan kaynaklanabilir. DETR-R50'den sonraki modellere geçişte AP yaklaşık %10 artar; çok yollu eğitimle AP yaklaşık 1 puan daha artar. AP75 da çok yollu eğitimle iyileşir, yani kutular daha doğru konumlanır. Küçük nesne başarısı Align-DETR ile belirgin artar, çok yollu eğitim ve epoch artışıyla daha da iyileşir.

Görsel örneklerde (COCO 2017'den seçilmiş bir mutfak görüntüsü) Mr. DETR ile 12 epoch'luk modelin Align-DETR'ın kaçırdığı buzdolabını ve camdaki insanı bulduğu, güven skorlarının arttığı görüldü; Align-DETR bir nesneyi yanlışlıkla şişe olarak etiketlemişti. 24 epoch'luk model, 12 epoch'ta bulunamayan masayı buldu ve buzdolabının kutusunu daha iyi çizdi.

Genel yorum (ekrandan, 01:25:00): Mr. DETR, DETR eğitimini iyileştirir; daha iyi AP ve AP75, daha iyi konumlandırma ve sınıflandırma sağlar; ek çıkarım maliyeti yoktur; makale sonuçları ile deney sonuçları yakındır.

## 5. Sunum 4: Karmaşık Sahnelerde Veri Seti Damıtma (EDF)

İncelenen bildiri: karmaşık senaryolarda veri seti damıtma ve ayırt edici özniteliklerin vurgulanması (EDF, Emphasizing Discriminative Features). Toronto Üniversitesi'nde yürütülmüş, başka üniversitelerden de katılımcıların olduğu bir çalışma.

### 5.1 Veri seti damıtma

Veri seti damıtma, büyük eğitim veri setlerinin bilgi içeriğini çok daha küçük sentetik veri setlerine aktarmayı hedefleyen bir tekniktir (Wang vd., 2018) (ekrandan, 01:30:00). Sonra bu küçük sentetik kümeyle eğitilen modelin performansının gerçek kümeyle eğitilene ne kadar yaklaştığı ölçülür.

Kritik parametre IPC'dir (images per class): her sınıf için kaç sentetik görüntü üretileceği. 10 sınıflı bir veri setinde IPC = 1 seçilirse toplam 10, IPC = 50 seçilirse toplam 500 sentetik görüntü üretilir. Yani 50.000 gerçek görüntü 10 ya da 500 görüntüye damıtılır (ekrandan, 01:30:00).

### 5.2 Temel yöntemler

- Rastgele seçim (random): damıtma yapmadan gerçek veriden rastgele örnek seçer. Referans olarak kullanılan en temel yöntemdir.
- Gradyan eşleme: sentetik verinin, gerçek veriyle eğitilen modelin öğrenmesini (gradyanlarını) taklit etmesi hedeflenir; model ağırlıkları sanki gerçek veriyle eğitiliyormuş gibi güncellenir.
- Dağılım eşleme (DM): gerçek verinin katmanlarda oluşan öznitelik bilgilerini (doku, kenar) taklit ederek sentetik veri üretir. Gradyan hesabı olmadığı için daha hızlıdır ve yüksek IPC değerlerinde daha iyi sonuç verir.
- Yörünge eşleme (MTT): önceki yöntemler yalnız o anki adıma bakar. Burada önce gerçek veriyle eğitilmiş uzman modellerden bir tampon (buffer) oluşturulur. Sentetik veriyle eğitilen öğrenci model, uzmanın eğitim yörüngesine ne kadar yaklaştığına göre bir kayıp alır ve gradyanlar bu kayıpla geri yayılır.

### 5.3 EDF'nin önerisi

Önceki damıtma yöntemleri görüntüdeki bütün piksellere aynı önemi verir. EDF ise yalnız nesnenin bulunduğu bölgeye odaklanmayı önerir: uçak resminde gökyüzüne değil uçağa bakmak gibi. Bunun için iki modül vardır:

- Sınıflarda ortak olan gereksiz desenleri eleyen modül: örneğin uçak resimlerinin hepsinde mavi gökyüzü vardır. Her parametre için bir yörünge eşleme kaybı hesaplanır; kayıp küçükse bu, ortak ve ayırt edici olmayan bir desene karşılık gelir ve elenir. Geriye sınıfı ayırt eden kısımlar kalır.
- Ayırt edici bölgeleri güçlendiren modül: modelin görüntüyü neye bakarak tanıdığı (örneğin kedinin kafası, kulakları) Grad-CAM ısı haritasıyla bulunur ve bu bölgelerdeki gradyanlar güçlendirilir.

### 5.4 Comp-DD benchmark

Makale ayrıca nesnenin küçük olduğu karmaşık sahneler için bir benchmark önerir (ekrandan, 01:35:00):

- ImageNet-1K tabanlıdır ve sahne karmaşıklığına göre oluşturulmuştur.
- Grad-CAM aktivasyon haritalarıyla nesnenin görüntüde kapladığı alan ölçülmüş ve 8 ana kategoride zorluk seviyesine göre iki gruba ayrılmıştır (slayttaki örneklerde aktivasyon oranları %25.4 ve %30).
- Kolay küme: nesnenin belirgin ve merkezde olduğu sahneler.
- Zor küme: nesnenin küçük kaldığı ve arka planın gürültülü olduğu karmaşık sahneler.

Makale CIFAR-10, Tiny ImageNet, ImageNet ve kendi benchmark'ında deney yapmıştır. Benchmark'ın kolay ve zor kümeleri arasında yalnız yaklaşık %5 fark vardır; bu, yöntemin karmaşık sahnelerde de iyi çalıştığını gösterir. Makaledeki en yüksek sonuç IPC = 50'de yaklaşık %77'dir.

### 5.5 Öğrencinin deneyi

- Veri: CIFAR-10 (ImageNet çok büyük olduğu için).
- Model: 4 katmanlı ConvNet (CIFAR-10'a uygun olduğu düşünüldü).
- Yöntemler: rastgele seçim, DM, MTT; IPC 1 ve 50; türevlenebilir veri artırmalı ve artırmasız; 3 bağımsız çalıştırmanın ortalaması (makaledeki gibi).

IPC = 1 sonuçları:

- Veri artırma yokken rastgele seçim yüksek çıktı; çok küçük kümede şansa bağlı iyi bir örnek seçilebilir.
- Veri artırma eklenince rastgele seçimin başarısı düştü; damıtma yapılmadığı için türevlenebilir artırma piksel bilgisini bozar.
- Veri artırmalı durumda DM en yüksek; veri çeşitliliği arttıkça modelin alacağı bilgi artar.
- Makaledeki EDF sonuçları bunların hepsinden yüksektir.
- MTT düşük çıktı; makale 100 uzmanlık bir tampon kullanırken öğrenci yalnız 10 uzmanla çalışabildi.

IPC = 50'de de DM önde, MTT ikinci ama fark azaldı; makaledeki EDF yaklaşık %77 ile liderdir. Öğrencinin ürettiği sentetik görüntüler karmaşık görünse de binlerce görüntüdeki bilgiyi yoğunlaştırılmış biçimde tek görüntüye aktarır.

Öğrenci, 10 uzmanlık tamponun bile yaklaşık 23 saat sürdüğünü ve bu küçük tamponla EDF'nin hiç sonuç vermediğini söyledi. Hoca, mevcut haliyle sonuçların önerilen yöntemden belirgin biçimde uzak olduğunu, yöntemin biraz değiştirilerek sonuçların iyileştirilebileceğini söyledi.

## 6. Sunum 5: Molmo ve PixMo, Açık Görsel-Dil Modeli

İncelenen bildiri: "Molmo and PixMo: Open Weights and Open Data for State-of-the-Art Vision-Language Models". CVPR 2025'te Best Paper Honorable Mention alan bildirilerden biridir. Seçilme nedenlerinden biri tamamen açık bir sürüm sunmasıdır: literatüre açık bir veri seti (PixMo) kazandırır ve bununla eğitilen açık model, GPT-4o ve Claude gibi kapalı modellere yakın başarıya ulaşır.

### 6.1 PixMo veri seti

- Açıklama toplama: bir görsel için insanlardan uzun ve ayrıntılı yazılı açıklama almak zordur. Bunun yerine anotatörlerden görsel hakkında 60-80 saniye konuşmaları istendi; ses kayıtları daha sonra yapay zeka araçlarıyla metne çevrildi.
- AskModelAnything: modelin günlük kullanıma uygun, soru-cevap biçiminde doğal etkileşim kurabilmesi için ince ayarda kullanılan alt küme.
- Sentetik alt kümeler: örneğin Docs ve Clocks. Saat verisiyle eğitim, model diğer açık modelleri geçse de yalnız saat verisiyle özel eğitilmiş kapalı modelleri geçemez.
- Point (nokta) verisi: nesneler sınırlayıcı kutu yerine orta noktalarıyla işaretlenir. Bu etiketleme modelin sayma performansını belirgin biçimde artırır.

<!-- BELİRSİZ: Sentetik alt kümelerin adları altyazıda bozuk ("XmallDox, Sound, GloX, CapQ"); karede doğrulanmadı. -->

### 6.2 Molmo mimarisi

Dört temel bileşen (ekrandan, 01:50:00):

- Ön işleyici: görüntüyü örtüşmeli biçimde parçalara (karelere) böler.
- ViT görüntü kodlayıcı: renk, şekil gibi görsel özellikleri çıkarır.
- Çok başlı dikkat tabanlı bağlayıcı (connector): görsel bilgiyi LLM'in anlayacağı biçime çevirir.
- Yalnız çözücülü büyük dil modeli (LLM): nihai çıktıyı üretir.

Diğer tasarım kararları:

- Örtüşmeli kırpma: örtüşmesiz kırpmada bir marka adı üç ayrı parçaya bölünüp yarım yarım görünebilir; örtüşmeli kırpmada parçalar birbirinin sınırına girecek biçimde kesildiği için marka adının tamamı bir parçada görünür ve model bütüncül bağlamı okuyabilir. Tekrar eden bölgeler LLM'e tekrar tekrar verilmez.
- Verimli görüntü dizilimi: LLM'e önce bütüne ait düşük çözünürlüklü yamalar, ardından yüksek çözünürlüklü yamalar kitap okur gibi soldan sağa sıralı verilir.
- Attention pooling: yamalar üst üste yığılmak yerine dikkat mekanizmasıyla ortalanıp LLM'i yormayacak tek bir temsilci vektöre dönüştürülür.
- Dropout: ön eğitimde yalnız metin tokenlarına uygulanır; amaç LLM'in görüntüye bakmadan dil alışkanlıklarıyla kolaya kaçmasını önlemektir. İnce ayarda hedef kısa cevaplar olduğundan dropout uygulanmaz. Ablasyonlarda bu birleşim en iyi sonucu verdi.
- Stil etiketleri: akademik veri setlerinde cevaplar çok kısa ve doğal dilden uzaktır; bunlarla eğitilen model de kısa, tuhaf cevaplar verir. Modele göreve özgü bir stil etiketi verilir (örneğin akademik soru-cevap etiketi) ve model cevabı o biçimde verir.
- Değerlendirmede insan tercih testi (Elo) önemlidir. İlk sürümün Elo başarısı düşüktü; AskModelAnything verisiyle eğitilince belirgin arttı.

### 6.3 Ablasyon deneyleri

Ablasyon deneyleri, mimariden ya da veriden bir bileşen çıkarılarak her bileşenin modele etkisinin ölçüldüğü deneylerdir. Sunulan sonuçlar (ekrandan, 01:55:00):

- Görüntü kodlayıcı seçimi: CLIP ve SigLIP benzer sonuç verdi. En şaşırtıcısı, hiç metin görmemiş, yalnız görüntüyle eğitilmiş DINOv2 takıldığında bile Molmo'nun veri kalitesi sayesinde yüksek performans (75.6 skor) göstermesidir.
- Kırpma stratejisi: kırpmasız 46.7, örtüşmesiz kırpma 53.4, örtüşmeli kırpma 54.1.
- Uzunluk şartlandırması: eğitimde modele "şu uzunlukta cevap ver" ipucunu vermek başarıyı yaklaşık 53'ten 54'e çıkarır.
- Veri: milyarlarca gürültülü sentetik veriyle elde edilen başarıya, PixMo'nun çok daha az sayıda doğal insan verisiyle ulaşılmıştır. Çok fazla ama gürültülü verinin çok düşük başarıda kaldığı da denenmiştir. Sonuç: gürültüden arındırılmış az veri, gürültülü çok veriden iyidir.
- Point-then-count: model önce nesneleri işaretleyip sonra saydığında (düşünce zinciri gibi) sayma başarısı belirgin biçimde artar.

### 6.4 Öğrencinin deneyi

- Model: Moondream 2 (az parametreli, ince ayarı kolay, güncel bir VLM). En yeni Haziran 2025 sürümü ince ayarda kararlı olmadığı için Ağustos 2024 sürümü kullanıldı.
- İnce ayar: PixMo'nun Docs alt kümesinden yaklaşık 600 örnek, 5 epoch; donanım kısıtı yüzünden yalnız 8 transformer bloğunun ağırlıkları eğitime açıldı. Kayıp ilk yüz adımda sert düştü, sonra kararlı biçimde azaldı.
- Test: Molmo'yu PixMo'ya göre avantajlı kılmamak için akademik ChartQA veri seti seçildi; 20 grafiklik yerel bir test kümesinde Moondream temel, Moondream ince ayarlı ve Molmo-7B-D karşılaştırıldı (ekrandan, 02:00:00).

Sonuçlar (ekrandan, 02:00:00):

- Molmo-7B-D, kesin eşleşme (EM %0) ve kısa metin F1 (%2.1) skorlarında Moondream modellerinin gerisinde görünür.
- Sebep, makalenin stil etiketleri bölümünde anlatılan doğallık sorunudur: testte özel etiket kullanılmadığı için Molmo "3" demek yerine "Grafikteki nesne sayısı 3'tür" gibi doğal uzun cevaplar verir ve eski nesil metrikler doğru cevabı yanlış sayar.
- Daha esnek, insan değerlendirmesine yakın VQA skorunda (uzun cevabın içinde doğru kısa cevap geçiyor mu) Molmo %45 ile açık ara birincidir.
- Sayısal toleranslı metrikte (gerçek değer 100 iken 101 cevabını tamamen yanlış saymayan, grafik veri setlerinde yaygın metrik) ve ortalama hatada da Molmo çok öndedir; ortalama hatada yaklaşık 80 kat daha iyi sonuç verir. Bu, point verisinin sayısal görevlere katkısını gösterir.
- İnce ayar başarıyı artırdı ama beklenenden az; sebepler az veri, açılabilen katman sayısının azlığı ve üç modeli aynı anda GPU'da tutmanın getirdiği bellek sorunları.

Sonuç değerlendirmesi: PixMo organik verinin değerini gösterir; point verisi ve point-then-count sayma başarısını belirgin artırır. Değerlendirme metriği seçimi kritiktir: F1 bu görev için uygun değildir, VQA ya da sayısal toleranslı metrikler kullanılmalıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:35:55): Özgün DAM4SAM makalesinin yazarları VOT2022 veri setiyle deney yapmış mı?

Cevap (öğrenci): Evet, yazarlar bütün alt kümelerle deney yapmış, ama sonuçları alt kümelere ayırarak vermemiş, yalnız genel performans olarak raporlamış.

**Soru 2** (derste sözlü, 00:56:07 ve 00:57:51): Pan-sharpening çalışmasında geliştirilen modelin adı ve katkısı nedir? Sonuçlar neden makaledekinden farklı çıktı?

Cevap (öğrenci): Model, grup tabanlı uyarlanabilir dikdörtgen konvolüsyonun U-Net'teki sıradan konvolüsyonların yerine konmasıdır; Q4 metriğinde öne çıktı. Makaledeki veri setinin yalnız halka açık, daha küçük bir alt kümesi kullanıldığı için özgün ARNet'in sonuçları da makaledekinden farklı çıktı: spektral metrikler daha iyi, Q4 daha kötü. Hoca, makalenin daha büyük bir veriyle eğitildiğini not etti.

**Soru 3** (derste sözlü, 01:26:07 ve 01:26:31): Mr. DETR deneyi hangi veri setinde yapıldı ve mevcut modelleri çalıştırmanın ötesinde bir katkı var mı?

Cevap (öğrenci): COCO 2017 veri setinde yapıldı. Makalede Align-DETR vardı ama DETR-R50 yoktu; öğrenci DETR-R50 ile de karşılaştırma yaptı ve doğrulama sürecine odaklandı.

**Soru 4** (derste sözlü, 02:02:44): PixMo veri seti şu anda kamuya açık mı?

Cevap (öğrenci): Evet, açık. Öğrenci, makalede geçmeyen Moondream 2 modelini PixMo ile ince ayarladığını ve ChartQA üzerinde test ettiğini; PixMo'nun test bölümü yayımlanmadığı için yalnız eğitim ve değerlendirme bölümlerinin bulunduğunu söyledi.

## Dersin Toparlaması

Bu oturumda beş CVPR bildirisi öğrenci projeleri olarak sunuldu ve bilgisayarla görmenin farklı alt alanlarına değinildi. Görsel nesne takibinde bellek tabanlı modellerin benzer nesnelerle nasıl kirlenebildiği ve bunun yalnız bellek yönetimi değiştirilerek (eğitimsiz) nasıl azaltılabileceği görüldü. Uzaktan algılamada pan-sharpening problemi, piksel başına uyarlanabilir çekirdek boyutu fikri ve spektral ile uzamsal kaliteyi ayrı ayrı ölçen metrikler (SAM, ERGAS, Q4) ele alındı. Nesne tespitinde DETR'ın küme tahmini yaklaşımı, yavaş yakınsama sorunu ve bunu çıkarım maliyeti eklemeden çözen çok yollu eğitim anlatıldı. Veri seti damıtmada IPC kavramı, gradyan, dağılım ve yörünge eşleme yöntemleri ve karmaşık sahnelerde ayırt edici bölgeleri vurgulamanın önemi tartışıldı. Son olarak açık bir görsel-dil modelinin mimari kararları, ablasyon sonuçları ve değerlendirme metriği seçiminin sonuçları nasıl yanıltabileceği gösterildi.

Sunumların ortak dersi, bir makaleyi yeniden üretirken veri alt kümesi, donanım ve tampon boyutu gibi kısıtların sonuçları ciddi biçimde etkileyebileceği ve bir projenin değerinin, makaleye eklenen somut katkı ve dürüst karşılaştırmayla ölçüldüğüdür.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
