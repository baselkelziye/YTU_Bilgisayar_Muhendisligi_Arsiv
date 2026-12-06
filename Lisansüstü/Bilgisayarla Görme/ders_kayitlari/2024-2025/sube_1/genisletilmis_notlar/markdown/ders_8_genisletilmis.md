# Ders 8 Genişletilmiş Notu: Proje Sunumları I: Gerçek Zamanlı Tespit, Segmentasyon, OOD Tespiti, Görüntü Dinamikleri, Pozlama Düzeltme, Veri Artırma, 3B Poz ve FreeU

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi: Makale Tabanlı Proje Sunumları
- 2. RT-DETR: Gerçek Zamanlı DETR ile Nesne Tespiti
- 3. EfficientSAM ve Segmentasyon Modellerinin Karşılaştırılması
- 4. Test Zamanında Doğrusal Yöntemlerle Dağılım Dışı Veri Tespiti
- 5. Üretken Görüntü Dinamikleri
- 6. CoTF: Gerçek Zamanlı Pozlama Düzeltme
- 7. DiffuseMix: Diffusion Modelleriyle Etiket Koruyan Veri Artırma
- 8. HoT: Verimli 3B İnsan Pozu Tahmini için Kum Saati Tokenizer
- 9. FreeU ile U-Net Tabanlı Tıbbi Segmentasyon
- 10. Örnek Sorular
- 11. Dersin Toparlaması

## 1. Dersin Biçimi: Makale Tabanlı Proje Sunumları

Bu ders, dönem projesi sunumlarının ilk haftasıydı. Her öğrenci güncel bir bilgisayarla görme makalesini (çoğunlukla CVPR 2024) seçti, makalenin yöntemini anlattı ve makaleyle ilgili kendi yaptığı bir uygulamayı sundu. Hoca öğrencilerden sunuma "bu makaleyi neden seçtiniz?" sorusuna cevap vererek başlamalarını ve yaptıkları uygulamayı mutlaka ayrıca belirtmelerini istedi. Her sunumdan sonra hoca ve sınıf soru sordu. Bu sorular, aşağıda ilgili bölümlerde "Soru / Cevap" biçiminde verilmiştir.

## 2. RT-DETR: Gerçek Zamanlı DETR ile Nesne Tespiti

### 2.1 Problem: Hız ile NMS Arasındaki Gerilim

Gerçek zamanlı nesne tespiti; nesne takibi, video gözetimi ve otonom sürüş gibi alanlarda kritik öneme sahiptir. Slayttaki giriş şu dört tespiti yapıyordu (ekrandan, 00:25:00):

- YOLO hızlıdır ama NMS kullandığı için gecikmelere ve karmaşık ayarlara neden olur.
- DETR mimarileri NMS'ten kurtulsa da gerçek zamanlı kullanıma uygun değildir.
- Yeni hedef: DETR modellerini gerçek zamanlı senaryolara uyarlamak.
- RT-DETR bu hedef doğrultusunda geliştirilen ilk modeldir.

Önceki DETR türevleri de ele alındı (ekrandan, 00:15:00): Deformable DETR daha verimli bir attention yapısı sunar; DAB-DETR attention'a nesne konumu önbilgisi verir; DN-DETR, DINO ve Co-DETR eğitim kararlılığına odaklanır. Ancak bu modellerin çoğu çıkarım (inference) süresi ya da CPU/gömülü sistemde çalıştırma açısından uygun değildir; bazıları yalnız belirli GPU'larda verimli çalışır. Bu yüzden hız konusunda YOLO'yu geçemezler.

> **Ek bilgi (derste anlatılmadı):** NMS (Non-Maximum Suppression), aynı nesne için üretilmiş, birbiriyle çok örtüşen kutulardan en yüksek skorlu olanı tutup diğerlerini eleyen bir son işleme adımıdır. Eşik değeri (IoU eşiği) elle ayarlanır ve kutu sayısı arttıkça süresi uzar. DETR ise kutuları bir küme olarak doğrudan tahmin edip Macar algoritmasıyla (bipartite matching) etiketlerle eşleştirdiği için NMS'e ihtiyaç duymaz.

### 2.2 Genel Yapı

RT-DETR'in temel bileşenleri slaytta şöyle sıralandı (ekrandan, 00:20:00):

- Backbone (CNN)
- Verimli hibrit encoder (Efficient Hybrid Encoder)
- Belirsizlik-minimal sorgu seçimi (Uncertainty-minimal Query Selection)
- Decoder

Hedef, özellik çıkarımını hızlandırırken doğruluğu korumaktır.

Backbone olarak bir CNN (ResNet) kullanılır ve son üç katmandan üç farklı ölçekte öznitelik haritası alınır: S5 20x20, S4 40x40 ve S3 80x80. Buradaki kritik tasarım kararı şudur: Yalnız en küçük harita olan S5 self-attention yapısına (şekilde AIFI) verilir; S4 ve S3 self-attention'a girmez. Self-attention'ın maliyeti token sayısıyla hızla büyüdüğü için, attention'ı yalnız 20x20'lik haritada yapmak süreci belirgin şekilde hızlandırır ve gerçek zamanlı kullanımı mümkün kılar.

### 2.3 Ölçekler Arası Füzyon (CCFF)

Self-attention'dan çıkan 20x20'lik öznitelik (şekilde F5), CNN'den gelen 40x40 ve 80x80'lik özniteliklerle füzyon bloklarında birleştirilir. Önce yukarıdan aşağıya bir yol izlenir:

1. 20x20'lik self-attention çıktısı bilinear interpolasyonla büyütülür (up-sampling).
2. 40x40'lık CNN çıktısıyla birleştirilir (concatenate).
3. Konvolüsyon blokları ve bir RepBlock uygulanır; 40x40'lık yeni öznitelik elde edilir.
4. Aynı işlem 80x80 için tekrarlanır.

Ardından tersi yönde down-sampling yapılarak öznitelik tekrar 40x40 ve 20x20'ye indirilir. Böylece çözünürlükler arasında bilgi aktarımı sağlanır. Amaç, düşük çözünürlükteki anlamsal bilgi ile yüksek çözünürlükteki piksel düzeyindeki doğruluğu birbirine paylaştırmaktır. Sunumu yapan öğrenci RepBlock'un ayrıntısını bilmediğini belirtti.

### 2.4 Sorgu Seçimi

Decoder'a verilen sorguların (query) seçimi de iyileştirilmiştir. Yöntemler şöyle karşılaştırıldı:

- **Özgün DETR:** Sorgular statik, öğrenilebilir vektörlerdir; eğitim sırasında öğrenilir.
- **Deformable DETR:** Encoder çıktısındaki her piksel için sınıf tahmini yapılır, en iyi 300 tanesi sorgu olarak seçilir.
- **DINO:** Sınıf yerine en iyi kutular (bounding box) seçilir.
- **RT-DETR:** İkisi birlikte kullanılır; hem sınıf olasılığı hem kutu güveni (IoU) dikkate alınır.

Öğrencinin anlattığı örnekte encoder çıktısındaki bir piksel için "kuş" ve "kedi" olasılıkları vardır. Deformable DETR'de ground truth'a göre doğru sınıfa 1, diğerlerine 0 yazılır, bipartite matching ve çapraz entropi kaybıyla en iyi sorgular seçilir. RT-DETR'de ise hedef değer 1.00 yerine kutunun IoU'su da hesaba katılarak örneğin 0.77 olarak yazılır ve kayıp buna göre hesaplanır. Böylece seçilen sorguların hem sınıf hem konum bakımından güvenilirliği artar. Seçilen sorgular decoder'a verilir ve sınıf ile kutu tahminleri üretilir.

### 2.5 Sonuçlar ve Öğrencinin Uygulaması

COCO veri seti üzerindeki karşılaştırmada gecikme (latency) ile ortalama hassasiyet (AP) grafiği gösterildi. Farklı ResNet backbone'ları denenmiş, en iyi sonuç ResNet-101 backbone'lu sürümde elde edilmiştir. RT-DETR, YOLOv8'e göre daha düşük gecikmeyle daha yüksek doğruluk sunmaktadır. Öğrenci, COCO'nun çok yoğun ve karmaşık sahneler içerdiğini, bu yüzden yaklaşık %54-55'lik AP'yi iyi bir oran bulduğunu söyledi.

Kendi uygulamasında öğrenci COCO'nun tamamı yerine yaklaşık 20 basit görüntü seçti ve SVM ile kayan pencere (sliding window) gibi klasik yöntemlerle nesne tespiti yaptı. Bir görüntüde elmaların bir kısmını tespit edebildi, başka bir görüntüde edemedi. Gerçek zamanlı denemede portakal, şeklinden dolayı elma olarak algılanabildi.

**Soru:** NMS ve DETR'in açılımı nedir? **Cevap:** DETR, DEtection TRansformer; NMS, YOLO gibi yöntemlerde çakışan kutuları elemek için kullanılan Non-Maximum Suppression adımıdır.

> **Hocanın vurgusu:** Sunumda NMS ve DETR gibi kısaltmaların açık hâli hiçbir yerde yazılmamış; bilindiği varsayılsa bile kısaltmaların açılımını söylemek gerekir.

**Soru:** Kendi uygulamanda neden derin öğrenme yerine öznitelik çıkarımı ve makine öğrenmesi kullandın? **Cevap:** Öğrenci temel yöntemleri denemek istediğini, YOLO'yu da kullanabileceğini ama denemediğini söyledi. Hoca, artık makine öğrenmesi yöntemleri yerine derin öğrenmeye doğru kayıldığını belirtti.

## 3. EfficientSAM ve Segmentasyon Modellerinin Karşılaştırılması

### 3.1 Makalenin Katkısı

Segment Anything Model (SAM) çok iyi segmentasyon yapan bir modeldir ama büyük ve yavaştır; hızlı ya da mobil kullanıma uygun değildir. SAM'in görüntü encoder'ı (ViT-H) yaklaşık 632 milyon parametreye sahiptir. EfficientSAM (Meta AI, CVPR 2024), ViT-Tiny ve ViT-Small gibi çok daha hafif encoder'lar önerir. Öğrencinin aktarımına göre küçük model yaklaşık 30 kat daha hızlı olmayı vaat eder ve yaklaşık %50 daha az hesaplamayla benzer doğrulukta segmentasyon verir.

Eğitimde maskeleme tabanlı bir ön eğitim yaklaşımı kullanılır: Model görüntünün bazı kısımlarını gizleyerek öğrenir ve bu sayede daha az veriyle daha hızlı öğrenir.

### 3.2 Deneysel Kurgu

Sunumun içeriği slaytta yedi adım olarak verildi (ekrandan, 00:30:00): EfficientSAM makalesi ve katkısı, kullanılan modeller, veri seti ve deneysel kurgu, segmentasyon sonuçları (görsel karşılaştırmalar), metrik karşılaştırması (IoU grafiği), tartışma ve gözlemler, sonuç.

Karşılaştırılan modeller:

- EfficientSAM (ViT-Small)
- SAM
- DeepLabV3 (ResNet-50 backbone)
- Mask R-CNN

Veri olarak COCO 2017'nin yalnız doğrulama kümesi ve anotasyon dosyası kullanıldı. Farklı zorluk seviyelerinde ve farklı kategorilerde 5 görüntü seçildi (insan, yangın musluğu, kedi, at olarak etiketlenmiş ama lamaya benzeyen bir hayvan, köpek). Her görüntüye elle tek bir prompt noktası (piksel koordinatı) verildi ve karşılaştırmanın adil olması için her modele aynı görüntü ve aynı prompt verildi.

### 3.3 Segmentasyon Sonuçları

Her model için üç sütunlu bir çıktı üretildi: girdi görüntüsü, "Mask" ve "Segmentation" (ekrandan, 00:35:00). EfficientSAM birçok görüntüde iyi sonuç verdi. İki insanın bulunduğu görüntüde prompt yalnız birinin üzerine konduğu için diğeri bölütlenmedi. Yangın musluğu görüntüsünde prompt musluğun ortasındaki çembere konduğu için model yalnız o bölgeyi buldu.

DeepLabV3, eğitildiği sınıflar arasında bulunmayan iki kategoride hiç sonuç üretemedi. Ürettiği sonuçlarda başarılıydı; hatta prompt öndeki insana konmasına rağmen arkadaki insanı da bölütledi. Mask R-CNN de büyük ölçüde EfficientSAM'e yakın sonuç verdi; dördüncü görüntüde ise arka plandaki küçük hayvanı bölütledi (ekrandan, 00:40:00). Süre olarak DeepLabV3 ve Mask R-CNN yaklaşık 30 saniyede, SAM ise 3 dakikaya kadar varan sürede çalıştı.

**Soru:** Segmentation sütununda mavi alan ile kırmızı alan arasındaki fark nedir? Mask sütunu ground truth değil mi? **Cevap:** Öğrenci kırmızının modelin tahmin etmesini beklediği (anotasyondan gelen) alan, mavinin modelin maskelediği alan olduğunu söyledi. Hoca, "Mask" başlığının ground truth'u, "Segmentation" başlığının tahmini göstermesi gerektiğini, kırmızı alan Mask sütununda olmadığına göre burada bir tutarsızlık bulunduğunu ve kontrol edilmesi gerektiğini belirtti. Öğrenci başlıklandırmayı büyük olasılıkla yanlış yaptığını kabul etti.

### 3.4 IoU ile Metrik Karşılaştırması

Ölçüt olarak IoU (Intersection over Union) seçildi:

$$IoU = \frac{|A \cap B|}{|A \cup B|}$$

Burada $A$ gerçek maske, $B$ tahmin edilen maskedir. Makalede F1 skoru ve doğruluk (accuracy) da kullanılıyordu. Sonuçlara göre DeepLabV3 ve Mask R-CNN genelde en yüksek başarıyı verdi, özellikle insan ve köpek sınıflarında. EfficientSAM düşük kaynakla çalışmasına rağmen tatmin edici sonuç verdi. SAM bazı kategorilerde çok iyi olsa da tek prompt ile sınırlı kaldığı için bazı kategorilerde beklenen sonucu vermedi. İlk iki kategorideki büyük farkların nedeni prompt noktalarının seçimiydi: İlk görüntüde iki insan vardı; ikincide nesnenin birden fazla parçası vardı ve model yalnız prompt'un karşılık geldiği parçayı bölütledi. Öğrenci ayrıca makalenin ekibinin video segmentasyonu üzerine EfficientSAM 2 çalışmasını yayımladığını aktardı.

### 3.5 Prompt Tartışması

**Soru:** Prompt noktası Segment Anything modelinde kullanılıyor; Mask R-CNN bunu girdi olarak kullanıyor mu? **Cevap:** Kullanmıyor; doğrudan görüntü üzerinde çıktı üretiyor. Hoca, yine de Mask R-CNN'in tahmin çıktılarında noktanın bulunduğu bölgede düşük güvenle de olsa bir bölge bulunup bulunmadığına bakılarak karşılaştırmanın prompt'lu modellere yaklaştırılabileceğini önerdi.

**Soru (sohbetten):** Neden prompt noktası belirliyoruz? **Cevap:** Öğrenci, problemi zorlaştırmak için kutu ya da iki nokta yerine tek nokta seçtiğini söyledi. Hoca şöyle tamamladı: Nokta, kullanıcının işini kolaylaştırır ve o noktadaki doku (tekstür) özelliğinden giderek bölgedeki nesnenin bölütlenmesini sağlar. Model her şeyi bölütleyebilir ama kullanıcı "şu noktadaki dokuya bağlı nesneyi bölütle" der. Dikdörtgen çizmek işi segmentasyondan çok tespit kutusuna götürür; nokta koymak, nereyi bölütlemek istediğini işaretlemenin en pratik yoludur.

**Soru (bir öğrenci):** Milyonlarca görüntüde prompt noktasını elle vermek imkânsız; bu nasıl otomatikleştirilir? **Cevap:** Sunumu yapan öğrenci noktaları elle, piksel koordinatlarına göre belirlediğini, EfficientSAM makalesinde bu konuda bilgi bulmadığını söyledi. Derste kesin bir cevap verilmedi.

## 4. Test Zamanında Doğrusal Yöntemlerle Dağılım Dışı Veri Tespiti

### 4.1 Problem

Bir model iki sınıfla eğitilmiş olsa bile gerçek hayatta karşısına her zaman bu iki sınıftan biri gelmez. Başka bir sınıftan bir örnek geldiğinde modelin bunu bildiği sınıflardan birine atamasını engellemek gerekir. Bu, dağılım dışı (Out-of-Distribution, OOD) tespit problemidir. Sorun şudur: Modeller eğitim verisinden farklı verilerle karşılaştıklarında da çok güvenli tahminler yapar; güven skoru yüksek çıkar ve bu yüzden ayrıştırılamaz.

Eğitim verisinin geldiği dağılıma dağılım içi (in-distribution, ID) denir. OOD örnekleri elemek için bir skor fonksiyonu ve bir eşikten oluşan parçalı bir karar fonksiyonu kullanılır: Skor eşiğin bir tarafındaysa örnek ID kabul edilip sınıf ataması yapılır, diğer tarafındaysa OOD denilip atanan sınıf kabul edilmez. Burada incelenen çalışma, modeli yeniden eğitmeden, kullanım (test) anında uygulanan doğrusal yöntemler önerir (Test-Time Linear).

### 4.2 Yaygın OOD Skorları

Slaytta dört yöntem şöyle özetlendi (ekrandan, 00:50:00):

| Yöntem | Dayanak | Yorum |
|---|---|---|
| MSP | Maksimum softmax olasılığı | Düşük değer modelin emin olmadığını gösterir. |
| Energy | Helmholtz serbest enerjisi | Yüksek enerji değeri OOD olasılığını artırır. |
| KL Divergence | Dağılımların farkı | Tahmin edilen softmax dağılımı ile uniform dağılımın uzaklığı. |
| ODIN | MSP'yi iyileştirir | Girdi üzerine sıcaklık ölçekleme ve FGSM pertürbasyonu uygulanır. |

MSP, son katmandaki softmax olasılıklarından modelin ne kadar emin olduğunu ölçer. KL Divergence, softmax dağılımının uniform dağılıma ne kadar yakın olduğuna, yani modelin olasılığı sınıflara eşit mi dağıttığına (kararsız mı olduğuna) bakar. ODIN, MSP'nin üstüne girdiyi gradyanın tersi yönünde biraz oynatan küçük bir pertürbasyon ve sıcaklık (temperature) ile bir yumuşatma uygular.

> **Ek bilgi (derste anlatılmadı):** Enerji skoru, logitler $f_i(x)$ ve sıcaklık $T$ ile büyük olasılıkla $E(x) = -T \log \sum_i e^{f_i(x)/T}$ biçiminde tanımlanır. ID örneklerde logitler büyük olduğu için enerji düşük, OOD örneklerde yüksek çıkar. Sunumda bu skorun "üstel ve logaritmik bir fonksiyon" kullandığı söylenmişti; bu ifade bu tanıma karşılık gelir.

### 4.3 RTL

Önerilen RTL (Robust Test-time Linear) yöntemi, son katmandaki öznitelikleri kullanarak bir doğru denklemi (regresyon) kurar ve ham güven skorlarının ne kadar doğru olduğunu kalibre eder. Altyazıdaki açıklamaya göre model şu bileşenlerden oluşur:

- $S$: MSP, Energy gibi yöntemlerden gelen ham skor.
- $X$: öznitelik çıkarımından sonra gelen öznitelikler.
- $\beta$: regresyon modelinin parametreleri.
- $\delta$: hata payı.

<!-- BELİRSİZ: Slayttaki denklemin tam biçimi karelerde görünmedi; altyazıya göre ham skor S, öznitelik X, parametre β ve hata δ ile kurulan doğrusal bir model (büyük olasılıkla S = Xβ + δ). -->

$\beta$, hata payını en aza indirecek şekilde Sıradan En Küçük Kareler (OLS) yöntemiyle optimize edilir. Sonuçta başlangıçta iç içe geçmiş olan ID ve OOD skorları birbirinden uzaklaşır ve kararsızlık ortadan kalkar.

### 4.4 RTL++ ve Online RTL

RTL tüm örnekleri kullanır; bunların içinde hatalı örnekler de olabilir. RTL++ bu yüzden bir "altın örnek seçimi" uygular: Doğrusal regresyonun üstüne Lasso regresyonu kullanılır. Adımlar şöyledir: tüm öznitelikler aynı ölçeğe getirilir (normalizasyon), PCA gibi yöntemlerle boyut azaltılır, farklar hesaplanır ve güvenilirliklerine göre en güvenilir örnekler seçilir. Skorlara uymayan aykırı örnekler (outlier) çıkarılınca daha iyi bir model elde edilir. Bunun kapalı biçimli bir çözümü de vardır.

Ancak RTL ve RTL++ tüm veriyi baştan ister; gerçek zamanlı video gibi uygulamalarda bu mümkün değildir. Online RTL, kareler geldikçe veriyi batch'lere bölerek sıralı biçimde çalışır. Makaleye göre sonuçlar RTL'den yalnız %2-3 sapar.

### 4.5 Değerlendirme Ölçütleri ve Sonuçlar

Değerlendirmede ROC (Receiver Operating Characteristic) eğrisi, eğri altındaki alan (AUROC) ve FPR (False Positive Rate) kullanıldı. Köşegen, rastgele tahmini (%50) temsil eder. Slaytta Places veri seti için iki ROC grafiği vardı (ekrandan, 00:55:00): "MSP" ile "MSP + RTL" ve "energy" ile "energy + RTL". Başlıkta "RTL, OOD ve ID ayrımını güçlendirerek aynı TPR seviyesinde daha düşük FPR sağlar ve AUROC'u artırır." yazıyordu. MSP'de eğriler arasındaki aralık belirgin şekilde açılırken Energy'de artış daha küçüktü; yani RTL her zaman büyük artış sağlamaz.

Öğrenci, makaledeki gibi tek bir model ve veri setiyle yetinmeyip iki farklı eğitim veri seti ve her biri için üç farklı OOD test veri setiyle (CIFAR-10, Places365, DTD dokular vb.) yöntemin ne kadar sağlam (robust) olduğunu denedi; parametreler makaledekilerle aynı tutuldu. Önemli sayısal bulgular:

- CIFAR üzerinde ODIN tek başına %86 civarında skor verdi; RTL uygulanınca %77'ye, bir başka durumda %45'e kadar düştü. KL ise %41'den %51'e çıktı.
- ResNet + Places365'te Energy skoru %48'den %90'a çıktı, FPR 95'ten 57'ye indi.
- Bir başka denemede AUROC %92'den %95-96'ya çıkarken FPR %42'den %17'ye düştü; yani aynı doğruluğa daha düşük hata oranında ulaşıldı.
- Online RTL ile RTL çok yakın sonuç verdi (örneğin 95.8 ve 95.8); yaklaşık 24 skorun 20'si aynı, diğerleri %1-2 farklı çıktı.

Yöntemlerin karşılaştırma tablosu (ekrandan, 01:00:00):

| Yöntem | RTL Etkisi | RTL++ Etkisi | Yorum |
|---|---|---|---|
| ODIN | Belirgin kötüleşme | Belirgin kötüleşme | Ham skorlar iyiyken regresyon zarar veriyor |
| MSP | Nötr | Hafif iyileşme | RTL++ genelde toparlayabiliyor |
| Energy | Hafif iyileşme | İyileşme | Özellikle bazı veri setlerinde anlamlı artış sağlıyor |
| KL | Hafif iyileşme | Belirgin iyileşme | RTL++ belirgin şekilde iyileştiriyor |

Süre bakımından ODIN tüm veri setleri için yaklaşık 10 dakika sürdü, yani diğerlerinden yaklaşık 3 kat uzun; MSP, Energy ve KL 3,5-4 dakika arasında çalıştı. RTL'in eklediği süre yalnız birkaç saniyedir. Öğrencinin sonucu: Etki veri setine ve modele göre değişir, çünkü son katman öznitelikleri kullanılır ve bunlar modelin yapısına bağlıdır. Sınıflar arasında (pozitif ya da negatif) bir ilişki varsa RTL başarılı olur. Gerçek zamanlı işlerde Online RTL önerilir; gerçek zamanlı olmayan işlerde ODIN ve gözetimli RTL kullanmak daha anlamlıdır.

> **Hocanın vurgusu:** Hoca, dersin genelde tespit ve segmentasyona odaklandığını, verinin önce dağılım dışı olup olmadığını ayırma fikrinin çok ilginç olduğunu belirtti.

## 5. Üretken Görüntü Dinamikleri

### 5.1 Amaç ve Sezgi

Bu çalışma (Generative Image Dynamics, Google Research, CVPR 2024 en iyi makale ödülü), tek bir durağan görüntüden sahnedeki nesnelerin nasıl hareket edebileceğini tahmin edip video oluşturan bir sistem önerir. Bunun için görüntü uzayında hareketi temsil eden bir ön dağılım (prior) öğrenilir. Sezgi şudur: Bir insan bir ağaca baktığında onun rüzgârda nasıl sallanacağına dair kafasında bir öngörü oluşur. Model de benzer bir öngörüyü öğrenmeye çalışır.

### 5.2 Spektral Hacim

Fikir, videolardaki çok küçük titreşimleri frekans uzayında analiz eden bir doktora tezine dayanır (ekrandan, 01:05:00). Bir sahnenin videosundan gözlemlenen hareket analiz edilir: Her pikselin zaman içindeki konum değişimi frekans bileşenlerine ayrılır. Elde edilen yapıya spektral hacim (spectral volume) denir; zaman değişimi ile uzamsal konum bilgisini birlikte içerir ve tek görüntüden hareket tahmini için uygun bir temsildir. Slayttaki şekilde bir gül görüntüsü için 0.2 Hz, 0.4 Hz, ..., 3.0 Hz frekanslarında X ve Y katsayıları gösteriliyordu; bunlardan döngüsel video (looping video) ve etkileşimli dinamikler (interactive dynamics) üretiliyordu.

Bir pikselin zaman içindeki yer değiştirmesi doğrudan tahmin edilseydi bu, videonun uzunluğuna göre ölçeklenmek zorunda kalır ve zaman içinde tutarlılığı garanti etmezdi. Rüzgâr gibi doğal hareketler farklı genlik ve fazdaki birkaç frekansın birleşimidir. Bu nedenle her pikselin zaman serisine Fourier dönüşümü uygulanıp hareket frekans uzayında ifade edilir; bu, daha anlamlı ve daha tahmin edilebilir bir temsildir. Gerçek videolardan çıkarılan güç spektrumları düşük frekansların baskın olduğunu gösterir.

### 5.3 Frekans Normalizasyonu

Önceki çalışmalarda tüm frekans bileşenleri sabit bir aralığa (0 ile 1 arasına) ölçekleniyordu. Bu durumda yüksek frekanslı bileşenlerin enerjisi neredeyse sıfırlanıyor ve bilgi kaybı oluşuyordu. Bu çalışmada her frekans için ayrı ölçekleme katsayıları kullanılır; böylece hem düşük hem yüksek frekanslar temsil edilir. Slayttaki grafikte mavi sütunlar eski yöntemi, kırmızı sütunlar yeni yöntemi gösteriyordu; kırmızı sütunların daha yaygın ve yumuşak dağılımı normalizasyonun daha sağlıklı olduğunu gösterir.

### 5.4 Hareket Tahmini: Latent Diffusion

Spektral hacmi tahmin etmek için latent diffusion modeli (LDM) kullanılır. LDM bir görüntüye gürültü ekleyip bu gürültüyü adım adım temizleyerek veriyi yeniden oluşturmayı öğrenir. Encoder, görüntüyü gizli (latent) bir $z$ temsiline sıkıştırır; U-Net tabanlı diffusion süreci Gauss gürültüsünü adım adım kaldırır; decoder temsili tekrar görüntüye çevirir. Modelde ayrıca frekans attention'ı vardır: Farklı frekans bileşenlerine farklı ağırlık verilerek modelin özellikle düşük frekanslı, anlamlı hareket desenlerine odaklanması sağlanır.

### 5.5 Görüntü Oluşturma

Tahmin edilen spektral hacim $\mathcal{S}$ kullanılarak $t$ anındaki görüntü $\hat{I}_t$ oluşturulur (ekrandan, 01:10:00). Önce zaman alanında her piksel için 2B yer değiştirme vektörü ters Fourier dönüşümüyle çıkarılır:

$$\mathcal{F}(p) = FFT^{-1}(\mathcal{S}(p))$$

Ancak bu vektörlerle doğrudan görüntü oluşturmak yeterli değildir, çünkü birden fazla piksel aynı çıkış konumuna eşlenebilir ve çakışmalar oluşur. Bu nedenle derin görüntü tabanlı bir render yöntemi kullanılır: Kareler arası tamamlamada "feature pyramid softmax splatting" stratejisi uygulanır. Çakışan pikseller softmax ağırlıklarıyla birleştirilir; öznitelik piramidi farklı çözünürlük seviyelerinde hem ayrıntıyı hem genel yapıyı korur. Şekilde $I_0$ öznitelik çıkarıcıdan geçer, $\mathcal{F}_t$ hareket alanına göre softmax splatting yapılır ve sentez ağı $\hat{I}_t$'yi üretir.

Eğitim verisi araştırmacıların internetten topladığı ve kendilerinin çektiği yaklaşık 3.015 videodan oluşur; büyük kısmı eğitim, kalanı test için kullanılmıştır. <!-- BELİRSİZ: Altyazıda bölünme oranı "%90 eğitim, %13 test" diye geçiyor; oranlar toplamı tutmuyor, test kısmı büyük olasılıkla %10. -->

### 5.6 Değerlendirme Ölçütleri ve Sonuçlar

- **FID (Fréchet Inception Distance):** Gerçek ve üretilen görüntülerden çıkarılan özniteliklerin dağılımlarını karşılaştırır. Düşük FID daha gerçekçi üretim demektir.
- **KID (Kernel Inception Distance):** FID'ye benzer ama örnek sayısından daha az etkilenir; küçük veri setlerinde daha güvenilirdir.
- **FVD (Fréchet Video Distance):** Zaman boyutunu da hesaba katan bir video ölçütüdür.

Nicel değerlendirmede videonun kalitesi ve zaman içindeki tutarlılığı farklı kaydırmalı pencere boyutlarında ölçüldü; oluşturulan videoların zaman geçtikçe kalite düşüşüne uğramadan sabit kalması beklenir (ekrandan, 01:15:00). Kayan pencere FID ve DT-FVD grafiklerinde DMVFN, MCVD, Stochastic I2V ve LFDM gibi yöntemlerde kare indeksi (0'dan 120'ye) arttıkça değerler yükselirken önerilen yöntemin değerleri en altta ve neredeyse sabit kaldı. Nitel karşılaştırmada, örneğin mum alevlerinde, önerilen yöntem hareketi referans videoyla uyumlu yakalarken diğer yöntemlerde görüntüye gürültü karıştı ve doğal olmayan titreşimler oluştu.

Ablasyon çalışmalarında yalnız girdi görüntüsünü tekrar eden videolar FVD yaklaşık 237 ile kötü sonuç verdi. Frekans bandı sayısı 4, 8, 16 ve 24 olarak denendi; en iyi sonuç 16 bantla alındı, 24'e çıkınca FVD biraz kötüleşti. Yöntemin sınırı: Çok hızlı (yüksek frekanslı), doğal olmayan hareketlerde çalışmaz.

**Soru:** Kare indeksi arttıkça başarı düşüyor mu; diğer yöntemlerde düşüşün nedeni daha fazla kare üretme çabası mı? **Cevap:** Öğrenci, önerilen yöntemde düşüş olmadığını; diğer yöntemlerin Fourier tabanlı temsil, LDM ve spektral hacim kullanmadığını ve frekansları dinamik değil sabit bir aralıkta tuttuğunu, bu yüzden kare indeksi arttıkça kalitenin kaybolduğunu söyledi.

### 5.7 Öğrencinin Uygulaması

Öğrenci makaledeki iki modeli eğitti: Birincisi U-Net tabanlı hareket tahmin modeli (öğrendiği parametreler genlik, frekans ve faz), ikincisi U-Net'ten gelen kareleri alıp çakışmaları gidererek video üreten çerçeve sentezi modeli. Model 300 epoch eğitildi; donanım sınırı nedeniyle batch boyutu 1 tutuldu. Özgün veri setinin tamamı paylaşılmadığı için yaklaşık 30 videoyla çalıştı. Çerçeve sentezi modelinin değerlendirmesinde üç ölçüt tanıtıldı:

- **PSNR (Peak Signal-to-Noise Ratio):** İki görüntü arasındaki farkı piksel düzeyinde ölçer; yüksek değer daha kaliteli demektir.
- **SSIM (Structural Similarity Index):** İnsan gözüne benzer şekilde yapısal benzerliği değerlendirir; 1'e ne kadar yakınsa görüntüler o kadar benzerdir.
- **LPIPS (Learned Perceptual Image Patch Similarity):** Derin öğrenmeyle öğrenilmiş algısal benzerlik; düşük değer daha iyidir.

Canlı gösteride bir görüntü verilip spektrum görselleri, sentezlenmiş optik akış ve çarpıtılmış (warped) kareler gösterildi (ekrandan, 01:20:00). Bir de gerçek kareler ile model tahmininin yan yana konduğu video tahmini gösterildi.

**Soru:** Çalışma iki şekilde mi yapılabiliyor: görüntüyü hareketlendirmek ve video karesi vermek? **Cevap:** Normalde yöntem tek görüntüden çalışır; videolar yalnız test ve gösterim için kondu. Hoca, eğitimde her 10 karede bir karenin etiketlendiğini hatırlattı; öğrenci veri seti oluşturulurken videoya ihtiyaç olduğunu, eğitimde önce U-Net'in, sonra U-Net çıktılarıyla sentez modelinin eğitildiğini doğruladı.

## 6. CoTF: Gerçek Zamanlı Pozlama Düzeltme

### 6.1 Pozlama Düzeltme Nedir?

Pozlama düzeltme (exposure correction), fotoğraf ya da görüntüdeki kontrast ve parlaklığı ayarlayarak ışık miktarını daha dengeli hâle getirmeyi hedefler. Histogram üzerinden bakıldığında düzeltilmiş görüntüde piksel değerleri daha dengeli yayılır.

- **Az pozlanmış (under-exposed) görüntü:** Standarda göre karanlık pikseller daha karanlıktır; histogram karanlık bölgede yoğunlaşır, parlak piksel neredeyse yoktur.
- **Aşırı pozlanmış (over-exposed) görüntü:** Parlak piksel sayısı çok fazladır, karanlık piksel azdır; örnekte dağ eteğini gökyüzünden ayırt etmek bile zorlaşır.
- **Standart pozlama:** Histogram çok daha dengeli yayılır.

Literatürde histogram eşitleme ve gama düzeltme gibi geleneksel yöntemler popülerdir; bu yöntemler derste de görülmüştü.

### 6.2 Mevcut Yöntemlerin Eksiklikleri

Makale yüksek çözünürlüklü görüntülerde, yoğun piksel bazlı dönüşümlerin hesaplama maliyetini düşürerek gerçek zamanlı çalışabilen bir yöntem önerir. Çözünürlük ile işlem sayısı (FLOPs) grafiğinde SID (Learning to See in the Dark) yönteminin maliyeti çözünürlükle çok hızlı artarken 3D Lookup Table (3D LUT) yöntemi çok daha ucuzdur. Ancak 3D LUT yalnız global dönüşüm yapar; çok parlak ya da gölgeli yerel bölgelerde yetersiz kalır. Ayrıca düzgün (uniform) örneklemeyle yapılan alt örnekleme renk bilgisi kaybına yol açar.

Çözüm iki fikre dayanır:

- Uniform yerine adaptif örnekleme: Renk geçişlerinin yoğun olduğu (yüksek frekanslı) bölgeler daha sık, gökyüzü ve gölge gibi düz (düşük frekanslı) bölgeler daha seyrek örneklenir.
- Global ve piksel bazlı dönüşümlerin birleştirilmesi: Hem genel kontrast ve parlaklık hem yerel bölgeler düzeltilir.

### 6.3 CoTF Mimarisi

CoTF (Collaborative Transformations Framework) iki koldan gelen çıktıları füzyonla birleştirir; hem az hem aşırı pozlanmış görüntülerde düşük hesaplama maliyetiyle iyi sonuç vermeyi amaçlar.

**Küresel (global) dönüşüm kolu** (ekrandan, 01:45:00): Amaç görüntünün genel renk, parlaklık ve kontrastını düzeltmektir. Girdi adaptif alt örneklemeden geçirilip düşük çözünürlüklü $I_{glo}^{lr}$ elde edilir, 5 katmanlı bir CNN'e verilir. CNN üç temel 3D LUT'un ağırlıklarını ($w_1, w_2, w_3$) üretir ve bunlar birleştirilir (Basis LUTs Fusion). Ardından özgün çözünürlükteki girdi üzerinde arama ve interpolasyon (Lookup and Interpolation) yapılarak yüksek çözünürlüklü global çıktı elde edilir. Adaptif alt örnekleme sayesinde elde edilen 3D LUT'lar daha verimli ve kaliteli olur.

**Piksel bazlı dönüşüm kolu:** Amaç gölge ve aşırı parlak bölgeler gibi yerel hataları gidermektir; global dönüşümün eksik kaldığı yerler bu koldan düzeltilir. Bu kolda adaptif değil bilinear alt örnekleme kullanılır. Düşük çözünürlüklü görüntü hafif bir encoder-decoder yapısına verilir; encoder öznitelik haritası çıkarır, decoder yerel olarak iyileştirilmiş düşük çözünürlüklü bir sonuç üretir.

**Füzyon:** Global koldan gelen yüksek çözünürlüklü çıktı max pooling ile piksel bazlı kolun boyutuna indirilir, iki kol arasında bir öznitelik haritası çıkarılır ve RAM modülüyle füzyon yapılarak çıkış elde edilir. Makale, yöntemin yerel olarak iyileştirilmiş görüntüleri gerçek zamanlı üretebildiğini ve state-of-the-art yöntemlerden daha iyi PSNR ve SSIM verdiğini öne sürer. Gelecek çalışma olarak video uygulamaları ve mobil cihazlar gibi düşük donanımlı sistemler belirtilmiştir.

### 6.4 Öğrencinin Deneyleri

Öğrenci CoTF'i geleneksel yöntemlerle karşılaştırdı. Makaledeki üç veri setinden biri olan MSEC kullanıldı: Bir ground truth görüntü, bir az pozlanmış ve bir aşırı pozlanmış görüntü. Ölçütler PSNR (orijinal ile çıktı arasındaki piksel bazlı hata; yüksek daha iyi) ve SSIM (yapısal benzerlik, parlaklık ve kontrast; insan algısına daha yakın) idi.

Az pozlanmış görüntü için sonuçlar:

| Yöntem | PSNR | SSIM |
|---|---|---|
| CoTF | 23.76 | 0.87 |
| Histogram eşitleme | 17.83 | CoTF'ten yüksek (değer altyazıda net değil) |
| Gama düzeltme ($\gamma = 0.82$) | 22.65 | yaklaşık 0.82 |
| Adaptif gama düzeltmesi | 24.06 dB | 0.8298 |

Adaptif gama satırının değerleri ekrandaki terminal çıktısından alınmıştır (ekrandan, 01:50:00). <!-- BELİRSİZ: Histogram eşitlemenin SSIM değeri altyazıda verilmiyor; öğrenci yalnız CoTF'ten yüksek olduğunu söyledi. -->

Histogram eşitleme, kontrastı düzenleyip piksel değerlerini histogramda daha eşit bir aralığa yayar. Gama düzeltmede $\gamma = 0.82$ değeri piksellerin ortalama parlaklığına bakılarak ve deneme yanılmayla bulundu. Gama sabiti 1'den küçük alınınca görüntü aydınlanır, 1'den büyük alınınca koyulaşır; az pozlanmış görüntü parlaklaştırılacağı için 1'den küçük değer seçildi. Adaptif gama düzeltmesinin amacı geleneksel gama düzeltmesini yerel bölgelere göre optimize etmektir: Görüntü bölgelere ayrılır, her bölge için ayrı gama katsayısı hesaplanır. CoTF yerel düzeltme vaat ettiği için klasik yöntemler arasında ona en yakın olanın adaptif gama olduğu düşünüldü. Adaptif gama sonrası histogram daha yaygın hâle geldi ve karanlık piksel yoğunluğu sorunu giderildi.

Öğrencinin yorumu: Az pozlanmış görüntüde CoTF iyi sonuç verdi ama geleneksel yöntemlerden çok fark koyamadı; PSNR ve SSIM birlikte düşünülünce yine de iyi çalıştığı söylenebilir. Aşırı pozlanmış görüntüde tüm yöntemler daha düşük sonuç verdi; CoTF diğerlerinden iyi olsa da PSNR'ın 20'nin altında kalması makaledeki sonuçlarla uyuşmadı.

> **Ders sonrası not:** Sunumda PSNR'ın "0.20 ile 0.30 arasında" olduğu görüntülerin iyi sayılabileceği söylendi. PSNR desibel (dB) cinsinden ölçülür; kastedilen büyük olasılıkla 20-30 dB aralığıdır. Nitekim tablodaki değerler de bu aralıktadır.

**Soru:** Az ya da aşırı pozlanmış görüntülerin normal ışıklandırmadaki hâli de var mı? **Cevap:** Evet; veri setinde ortadaki görüntü ground truth, solundaki az pozlanmış, sağındaki aşırı pozlanmış hâlidir ve skorlar ortadaki görüntüyle karşılaştırılarak hesaplandı. Hoca şöyle özetledi: Önemli soru "referansın ne?" sorusudur. İdeal koşullarda alınmış bir görüntü vardır; bu görüntü sentetik olarak az ya da aşırı pozlanmış hâle dönüştürülerek veri seti üretilir ve yöntemin ideal görüntüyü ne kadar başarıyla yakaladığı ölçülür. Öğrenci kendi çektiği bir görüntüyü de denediğini ama doğru pozlamadan emin olamadığı için ground truth olarak kullanamayacağını, bu yüzden hazır veri setini tercih ettiğini söyledi.

## 7. DiffuseMix: Diffusion Modelleriyle Etiket Koruyan Veri Artırma

<!-- BELİRSİZ: Bu sunumun altyazısı (yaklaşık 01:56-02:16) büyük ölçüde bozuk ve tekrar eden halüsinasyon satırlarından oluşuyor. Bölüm, okunabilen cümlelerden ve slayt karelerinden kuruldu; sonuç tablolarındaki doğruluk değerleri okunamadı. -->

### 7.1 Veri Artırma ve Sorun

Veri artırma (data augmentation), eğitim veri setinin hem boyutunu hem çeşitliliğini yapay olarak artırmaktır. Çevirme (flip), döndürme, bulanıklaştırma gibi dönüşümler uygulanarak modelin genelleme yeteneği güçlendirilir ve aşırı öğrenme (overfitting) azaltılır. Genelleme ve dayanıklılık (robustness), güvenilir yapay zekâ sistemleri için önemlidir. Ancak geleneksel artırma yöntemleri basit piksel düzeyinde işlemlerdir; mevcut karıştırma (mix-up) teknikleri ise görüntünün önemli öznitelik ya da bölgelerini atlayıp etiket belirsizliğine yol açabilir. DiffuseMix, görüntünün anlamını (semantiğini) daha iyi koruyan bir artırma önerir; özellikle ince taneli (fine-grained) sınıflandırma ve az veri durumları için tasarlanmıştır.

### 7.2 Yöntemin Bileşenleri

Slaytta yöntemin bileşenleri şöyle özetlendi (ekrandan, 02:05:00):

- **Görüntü üretimi:** Göreve özgü koşullu prompt'larla yönlendirilen diffusion modelleri, özgün veri dağılımını yakından izleyen, yüksek kaliteli ve çeşitli görüntüler üretir.
- **Hibrit görüntü oluşturma:** Özgün ve üretilen görüntüler birleştirilerek anlamsal içeriği ve kritik öznitelikleri koruyan hibrit örnekler oluşturulur; etiket belirsizliği ve öznitelik kaybı azalır.
- **Fraktal harmanlama:** Hibrit görüntülere fraktal yapılar eklenir; görsel karmaşıklık ve yapısal zenginlik artar, bu da özellikle adversarial saldırılara karşı dayanıklılığı yükseltir.
- **Anlam koruyan artırma:** Artırılmış veride göreve ilişkin anlamlı içerik korunur; çeşitlilik artarken ana öznitelikler bozulmaz.

### 7.3 Mimari

Mimari üç adımdan oluşur (ekrandan, 02:10:00):

1. **Prompt'lu üretim:** Girdi görüntüsü $I$ ve prompt kümesinden $\mathcal{P} = \{$Snowy, Mosaic, Sunset, Watercolor art, ..., Autumn$\}$ rastgele seçilen bir prompt, üretici modüle (diffusion modeli) verilir ve üretilmiş görüntü $\hat{I}$ elde edilir. Prompt'lar görüntünün özünü değiştirmeden ona üslup ve görsel zenginlik katar.
2. **Maskeyle birleştirme:** Maske kümesinden $\mathcal{M}$ (yatay ya da dikey yarım maskeler) bir ikili maske $M_u$ seçilir. Girdi ve üretilen görüntü bu maskeyle yan yana birleştirilir ve hibrit görüntü $H$ elde edilir.
3. **Fraktal harmanlama:** Fraktal görüntü kümesinden $\mathcal{F}$ rastgele bir fraktal $F_v$ seçilir ve hibrit görüntüyle $\lambda$ katsayısıyla harmanlanarak son artırılmış görüntü $A$ elde edilir.

Şemadaki piksel bazlı çarpma ($\otimes$) ve toplama ($\oplus$) işlemlerine göre bu adımlar şöyle yazılabilir:

$$H = M_u \odot I + (1 - M_u) \odot \hat{I}$$

$$A = (1 - \lambda)\, H + \lambda\, F_v$$

<!-- BELİRSİZ: Şemada hangi maskenin girdi görüntüsüyle, hangisinin üretilen görüntüyle çarpıldığı tam seçilemiyor; maskenin rolü iki görüntü arasında yer değiştirebilir, formülün yapısı aynı kalır. -->

### 7.4 Sonuçlar

Öğrencinin aktardığına göre yöntem Tiny ImageNet ve CIFAR gibi veri setlerinde, Vanilla ve diğer karıştırma yöntemleriyle yapılan karşılaştırmalarda en iyi doğruluğu verdi. Sonuç slaytında şunlar yazıyordu (ekrandan, 02:15:00): Yöntem özgün ve üretilen görüntüleri diffusion modelleriyle yenilikçi biçimde birleştirerek veri çeşitliliğini artırır; görüntü parçalarını birleştirerek ana anlamı korur ve etiket belirsizliğini önler; kendine benzer (self-similar) fraktallar yapısal çeşitliliği artırıp dayanıklılığı iyileştirir; genel ve ince taneli sınıflandırma, adversarial dayanıklılık ve az veri senaryolarında mevcut yöntemleri geçer. Öğrenci ayrıca kendi uygulamasında bir görüntüden birkaç artırılmış görüntü ürettiğini ve bir karışıklık matrisi gösterdiğini aktardı; gelecekte yöntemi başka bir veri setine uygulamayı ve sınıflandırma için başka bir CNN denemeyi planladığını söyledi.

Hoca şöyle özetledi: Bu çalışma yalnız görsel olarak yeni bir görüntü üretmekle kalmıyor, bunu eğitim veri setini genişletmek için kullanıyor; "etiket koruyan" (label preserving) denmesinin nedeni, etiketli verinin etiket bilgisinin kaybolmamasıdır.

## 8. HoT: Verimli 3B İnsan Pozu Tahmini için Kum Saati Tokenizer

### 8.1 Problem

İnsan pozu tahmininde son yıllarda video tabanlı poz transformer'ları kullanılmaya başlanmıştır ve en yüksek doğruluklar bu modellerle elde edilir. Ancak maliyetleri çok yüksektir, çünkü attention işleminin karmaşıklığı kare sayısının karesiyle orantılıdır. Uzun video dizilerinde eğitim uzun sürer; bu hem kaynak açısından sürdürülemez hem gerçek zamanlı kullanımda sorun yaratır.

### 8.2 Kum Saati Fikri

Normalde transformer'da girdi poz token'ları işlenir ve çıktı poz token'ları ile aynı sayıda token'a sahiptir (şekildeki VPT). HoT (Hourglass Tokenizer) ise iki aşamalı bir çerçeve önerir (ekrandan, 02:20:00):

- Token budama (pruning)
- Token geri kazanımı (recovery)

Önce token'lar budanır ve az sayıda temsilci token ile transformer katmanlarında işlem yapılır; ardından eksik bilgiler geri getirilerek tam dizi üretilir. Bu yapı kum saatine benzediği için bu adı almıştır ve gereksiz işlem yükünü azaltır.

### 8.3 Mimari Ayrıntılar

Model görüntü değil 2B poz dizisi alır ve her kare için 3B poz üretir. Girdi $F \times J \times 2$ boyutludur: $F$ kare sayısı, $J$ eklem (joint) sayısı, 2 ise 2B koordinatlardır. Poz gömme (pose embedding) ile $F \times J \times C$ boyutlu öznitelik elde edilir; $C$ öznitelik boyutudur. İlk katmanlarda literatürdeki standart transformer blokları vardır; makalenin katkısı bu bloklara budama ve geri kazanım modüllerini eklemektir.

**Budama:** $F$ kare sayısı çok daha küçük bir $f$ değerine indirilir. Önce uzamsal ortalama havuzlama (spatial average pooling) uygulanır, ardından yoğunluk tepeleri tabanlı bir kümeleme kullanılır: Her token için yerel yoğunluk hesaplanır (komşulara yakın token'larda yüksek, uzak olanlarda sıfıra yakın), daha yüksek yoğunluklu token'lara olan minimum uzaklık bulunur (en yoğun token için maksimum uzaklık atanır) ve bu iki değer çarpılarak bir skor elde edilir. Skoru en yüksek token'lar küme merkezi olarak seçilir ve sonraki katmanlarda yalnız bunlar kullanılır.

> **Ek bilgi (derste anlatılmadı):** Burada kullanılan kümeleme büyük olasılıkla DPC-kNN'dir (k en yakın komşuya dayalı yoğunluk tepeleri kümelemesi). Bu yöntemde küme merkezleri hem yerel yoğunluğu yüksek hem de daha yoğun noktalardan uzak olan noktalardır; iki ölçütün çarpımı bu iki koşulu birlikte ödüllendirir.

**Geri kazanım:** Sorgu, anahtar ve değer (query, key, value) içeren bir attention modülü kullanılır. Sorgular sıfırla başlatılan öğrenilebilir token'lardır; eğitimle öğrenilir. Sonunda bir regresyon kafası ile 3B poz elde edilir.

**İki çalışma modu:** Sequence-to-sequence modunda hem budama hem attention ile geri kazanım yapılır ve tüm karelerin pozu üretilir. Sequence-to-frame modunda yalnız budama yapılır, geri kazanım kaldırılır ve yalnız merkez karenin pozu belirlenir.

### 8.4 Sonuçlar

Karşılaştırmada iki ölçüt kullanıldı: FLOPs (giga düzeyinde kayan nokta işlemi sayısı) ve MPJPE (Mean Per Joint Position Error, her eklemin konum hatasının ortalaması; düşük daha iyi). Slayttaki tablo (ekrandan, 02:25:00):

| Yöntem | Param (M) | FLOPs (G) | MPJPE |
|---|---|---|---|
| MixSTE (*) | 33.78 | 277.25 | 40.9 |
| HoT w. MixSTE (*) | 35.00 | 167.52 (%39.6 azalma) | 41.0 |
| MixSTE (†) | 33.78 | 277.25 | 40.7 |
| TPC w. MixSTE (†) | 33.78 | 161.73 (%41.7 azalma) | 40.4 |
| MotionBERT (*) | 16.00 | 131.09 | 39.8 |
| HoT w. MotionBERT (*) | 16.35 | 63.21 (%51.8 azalma) | 39.8 |
| MotionBERT (†) | 16.00 | 131.09 | 39.5 |
| TPC w. MotionBERT (†) | 16.00 | 61.04 (%53.4 azalma) | 39.2 |

Yüzde azalmalar FLOPs değerlerinden hesaplanınca tablodakilerle aynı çıkar (örneğin $(277.25 - 167.52)/277.25 \approx 0.396$). İşlem yükü %40-50 civarında azalırken hata neredeyse değişmez, bazı durumlarda iyileşir bile. Öğrencinin aktardığına göre (*) satırları sequence-to-sequence, (†) satırları sequence-to-frame denemeleridir; sequence-to-frame'de geri kazanım modülü olmadığı için kazanç farklıdır.

<!-- BELİRSİZ: (*) ve (†) işaretlerinin anlamı slaytta görünmüyor; atama öğrencinin anlatımına dayanıyor. -->

Öğrenci yazarların kullandığı Human3.6M veri setiyle MixSTE'yi denedi: HoT olmadan MPJPE 40.85 (yazarlar 40.9 bulmuş), HoT ile 41 çıktı. Süre 10 dakikadan 6.5 dakikaya indi.

> **Ders sonrası not:** Öğrenci bu süre kazancını %36 olarak verdi; $(10 - 6.5)/10 = 0.35$ olduğu için doğru oran %35'tir.

Uygulamada internetten alınan bir videodan HRNet ile 2B pozlar çıkarıldı, COCO eklem biçimine (hangi eklemin hangi sırada olacağı) dönüştürüldü, ardından HoT eklenmiş modele verilerek 3B poz elde edildi.

**Soru:** Kişi yan döndüğünde bazı eklemler kapanıyor, örtüşme (oklüzyon) oluyor; model bunları da ayırt edebiliyor mu? **Cevap:** Öğrenci, modelin çok büyük bir veri setiyle eğitildiği için bu sorunu iyi çözdüğünü, piyasadaki işaretçili (marker) sistemlerin 8 ya da 16 kamera kullanmasına rağmen bazen hata verebildiğini, burada ise tek videodan 2B'den 3B'ye geçildiğini söyledi. Hoca bunun eğitilen modelin kalitesiyle ilgili olabileceğini ekledi.

**Soru:** Yazarların kodunu doğrudan mı çalıştırdın, kendin bir ekleme yaptın mı? **Cevap:** Öğrenci yazarların kodunu ve verdikleri HRNet backbone'unu kullandığını, kendisinin bir ekleme yapamadığını söyledi.

## 9. FreeU ile U-Net Tabanlı Tıbbi Segmentasyon

### 9.1 Tıbbi Segmentasyon ve U-Net

Segmentasyon, özellikle tıbbi görüntülerde tümör ve anormal dokuların belirlenmesinde kritik rol oynar. Tıbbi görüntülerin gri seviyeli olup düşük kontrast içermesi ve etiketli verinin sınırlı olması eğitimi zorlaştırır. U-Net bu alanda yaygın kullanılan bir mimaridir: Sol taraftaki encoder max pooling işlemleriyle çözünürlüğü azaltarak ayrıntıları işler; ortada bottleneck bulunur; sağ taraftaki decoder çözünürlüğü geri kazanır. Encoder'daki ayrıntılar skip connection'larla decoder'a iletilir. Mimari adını şeklinin U harfine benzemesinden alır.

### 9.2 FreeU'nun Katkısı

FreeU, U-Net'in decoder tarafına iki ölçek parametresi ekler. Sunumda bunlar "gamma high" ve "gamma low" olarak anıldı: Biri bottleneck'ten gelen (omurga) öznitelikleri, diğeri decoder katmanına geçen skip connection özniteliklerini ağırlıklandırır. Amaç, çıktı ve segmentasyon kalitesini iyileştirmektir.

> **Ek bilgi (derste anlatılmadı):** FreeU (CVPR 2024) büyük olasılıkla ilk olarak diffusion modellerindeki U-Net'ler için, eğitim gerektirmeyen bir iyileştirme olarak önerilmiştir. Omurga özniteliklerini bir $b$ katsayısıyla güçlendirir, skip özniteliklerinin düşük frekanslı kısmını bir $s$ katsayısıyla zayıflatır. Bu yüzden yönteme ait bir veri seti yoktur ve tıbbi segmentasyona uygulanması sunumdaki gibi bir uyarlamadır.

### 9.3 Deney

Deneysel kurulum slayttan şöyle okundu (ekrandan, 02:35:00):

- Veri: 2.146 tıbbi görüntü içeren Brain Tumor Segmentation veri seti (Kaggle); görüntüler 640x640 çözünürlüğünde normalize edilmiş gri seviyeli MRI kesitleri.
- Bölünme: %70 eğitim, %20 doğrulama, %10 test.
- Optimizasyon: Adam, başlangıç öğrenme oranı 0.001.
- Kayıp: Binary Cross Entropy ile Dice Loss ağırlıklı toplamı. BCE görüntünün tamamı üzerinden, Dice kaybı daha çok ayrıntı ve kenarlar üzerinden hesap yaptığı için ikisi birlikte kullanıldı.
- Eğitim: 15 epoch; iki model aynı parametre ve görüntülerle eğitildi, böylece gama parametrelerinin etkisi izole edildi.

> **Ders sonrası not:** Öğrenme oranı sözlü olarak 0,01 diye söylendi; slaytta başlangıç öğrenme oranı 0.001 yazıyor.

Sonuç görsellerinde dört sütun vardı: orijinal girdi, gerçek maske (ground truth), U-Net tahmini ve FreeU tahmini; her tahminin üstünde Dice ve IoU değerleri yazıyordu (ekrandan, 02:40:00). FreeU çıktıları U-Net'e göre daha derli toplu ve gerçek maskeye daha yakındı. En alttaki örnekte ise çok küçük bir tümör bölgesi vardı; U-Net dağınık ve yanlış bölgeler buldu, FreeU hiç çıktı vermedi. Bu, iki modelin de çok küçük bölgeleri bölütlemede başarısız olduğunu gösterdi.

Model ayrıntıları: U-Net yaklaşık 31 milyon parametreye sahipti (bottleneck yaklaşık 9 milyon). Öğrenci U-Net için 15 epoch'luk eğitimin yaklaşık 3,5 saat, FreeU'lu modelde ise yaklaşık 420 saniye (6-7 dakika) sürdüğünü ve bunu FreeU'da birleştirme sırasında ağırlıklandırma yapıldığı için işlem sayısının azalmasına bağladığını söyledi. Gama değerleri 0 ile 1 arasında denendi; 0.7 ve üzerindeki değerlerin segmentasyon başarısını artırdığı görüldü, 1'den büyük değerlerin de denenebileceği belirtildi.

> **Ders sonrası not:** FreeU yalnız ölçek katsayıları eklediği için parametre ve işlem sayısını büyük olasılıkla belirgin biçimde değiştirmez; sunumdaki yaklaşık 30 katlık eğitim süresi farkı yalnız gama parametreleriyle açıklanamaz ve büyük olasılıkla deney ortamındaki başka bir farktan kaynaklanır.

### 9.4 Hocanın Eleştirisi: Kutu Maskesi Segmentasyon İçin Yetersiz

**Soru:** İkinci sütundaki maskeler bir bölgeyi işaret eden en küçük sınırlayıcı kutu, yani tespit maskesi; ama yapılan iş segmentasyon. Bu maskeler bu iş için yetersiz olmaz mı? **Cevap:** Öğrenci maskeleri anotasyon dosyasından kodla oluşturduğunu, veri setini seçerken bunu fark etmediğini kabul etti. Hoca, segmentasyonda bir bölgenin ince sınırlarının bulunmaya çalışıldığını, bu yüzden bu veri setinin uygun olmadığını, FreeU'ya özgü bir uygulama örneği aramaya gerek olmadığını ve amaca uygun, piksel düzeyinde etiketli başka bir tıbbi veri setinin bulunabileceğini belirtti; uygulamanın yeniden yapılmasını önerdi.

## 10. Örnek Sorular

**Soru 1** (derste sözlü, 00:24:49): Sunumda geçen NMS ve DETR kısaltmalarının açılımı nedir ve ne işe yararlar?

> **Cevap (derste verildi):** DETR, DEtection TRansformer, yani transformer tabanlı nesne tespit mimarisidir. NMS, Non-Maximum Suppression'dır; YOLO gibi yöntemlerde aynı nesne için üretilen çakışan kutuları elemek için kullanılır.

**Soru 2** (derste sözlü, 00:25:33): Bir nesne tespit uygulamasında derin öğrenme yerine öznitelik çıkarımı ve klasik makine öğrenmesi (SVM + kayan pencere) kullanmanın gerekçesi nedir?

> **Cevap (derste verildi):** Öğrenci temel yöntemleri denediğini söyledi. Hoca, alanın artık klasik makine öğrenmesi yöntemlerinden derin öğrenmeye kaydığını vurguladı.

**Soru 3** (derste sözlü, 00:35:20): Segmentasyon sonuç görselinde "Mask" ve "Segmentation" sütunları ne göstermelidir? Segmentation sütunundaki kırmızı alan Mask sütununda yoksa bu neyi gösterir?

> **Cevap (derste verildi):** "Mask" ground truth'u, "Segmentation" modelin tahminini göstermelidir. Kırmızı alan ground truth'ta yoksa ya görselleştirmede başlık ya da renk ataması tutarsızdır ya da kırmızı fazladan bulunmuş alandır; kontrol edilmelidir.

**Soru 4** (derste sözlü, 00:42:15): Prompt noktası Segment Anything modelinde girdi olarak kullanılıyor. Mask R-CNN bunu kullanmıyorsa, prompt'lu ve prompt'suz modelleri nasıl daha adil karşılaştırabiliriz?

> **Cevap (derste verildi):** Mask R-CNN prompt almaz, doğrudan görüntü üzerinde çıktı üretir. Karşılaştırmayı yaklaştırmak için Mask R-CNN'in tahmin çıktılarında prompt noktasının bulunduğu bölgede, düşük güvenle de olsa bir bölge bulunup bulunmadığına bakılabilir.

**Soru 5** (derste sözlü, 00:43:18): Segmentasyonda neden bir prompt noktası belirleriz?

> **Cevap (derste verildi):** Nokta, kullanıcının hangi nesneyi bölütlemek istediğini en pratik şekilde işaretlemesini sağlar; model o noktadaki doku özelliğinden giderek bölgedeki nesneyi bölütler. Dikdörtgen çizmek işi tespit kutusuna yaklaştırır.

**Soru 6** (derste sözlü, 00:45:52): Milyonlarca görüntülük bir veri setinde prompt noktalarını elle vermek imkânsızdır; bu nasıl otomatikleştirilebilir?

> **Cevap:** Derste kesin bir cevap verilmedi; sunumu yapan öğrenci makalede bu konuda bilgi bulunmadığını söyledi.

**Soru 7** (derste sözlü, 01:13:59): Üretken görüntü dinamikleri sunumundaki kayan pencere FID grafiğinde kare indeksi arttıkça diğer yöntemlerin başarısı neden düşüyor?

> **Cevap (derste verildi):** Diğer yöntemler daha fazla kare üretmeye çalışırken frekansları dinamik değil sabit bir aralıkta tutar ve spektral hacim gibi bir frekans temsili kullanmaz; bu yüzden kare sayısı arttıkça kalite kaybolur. Önerilen yöntemde değerler neredeyse sabit kalır.

**Soru 8** (derste sözlü, 01:22:24): Üretken görüntü dinamikleri yöntemi bir görüntüyü mü hareketlendirir, yoksa video karesi mi ister? Eğitimde video neden gerekir?

> **Cevap (derste verildi):** Çıkarımda tek bir görüntü yeterlidir. Eğitim veri seti ise videolardan oluşturulur (videolardan belirli aralıklarla kareler alınarak hareket bilgisi çıkarılır); önce U-Net hareket modeli, sonra onun çıktılarıyla sentez modeli eğitilir.

**Soru 9** (derste sözlü, 01:53:23): Pozlama düzeltme deneyinde az pozlanmış bir görüntünün normal ışıklandırmadaki hâli de var mı; değerlendirmede referans nedir?

> **Cevap (derste verildi):** Evet. İdeal koşullarda alınmış görüntü referanstır (ground truth). Bu görüntü sentetik olarak az ve aşırı pozlanmış hâle dönüştürülerek veri seti üretilir; yöntemin ideal görüntüyü ne kadar yakaladığı PSNR ve SSIM ile ölçülür.

**Soru 10** (derste sözlü, 02:28:02): 3B poz tahmininde kişi yan döndüğünde eklemler kapanıyor (oklüzyon); model bunları ayırt edebiliyor mu?

> **Cevap (derste verildi):** Öğrenciye göre model büyük bir veri setiyle eğitildiği için bunu büyük ölçüde çözüyor; tek videodan 2B'den 3B'ye geçebiliyor. Hoca bunun eğitilen modelin kalitesine bağlı olduğunu belirtti.

**Soru 11** (derste sözlü, 02:37:01): Bir tümör segmentasyon veri setinde gerçek maskeler dikdörtgen kutular hâlindeyse bu veri seti segmentasyon için uygun mudur?

> **Cevap (derste verildi):** Değildir. Kutu maskesi tespit etiketidir; segmentasyon bölgenin ince sınırlarını bulmayı hedefler. Piksel düzeyinde etiketli bir veri seti kullanılmalıdır.

## 11. Dersin Toparlaması

Bu derste sekiz proje sunumuyla bilgisayarla görmenin farklı alanlarından güncel yöntemler incelendi. Nesne tespitinde RT-DETR, self-attention'ı yalnız en küçük ölçekte yaparak ve IoU farkında sorgu seçimiyle DETR'i gerçek zamanlı hâle getirdi. Segmentasyonda EfficientSAM'in prompt tabanlı yaklaşımı Mask R-CNN ve DeepLabV3 ile IoU üzerinden karşılaştırıldı. Prompt noktasının anlamı ve "Mask/Segmentation" başlıklarının doğru kullanımı tartışıldı. Dağılım dışı veri tespitinde MSP, Energy, KL ve ODIN skorları ile bunların üzerine kurulan RTL, RTL++ ve Online RTL kalibrasyonu ele alındı. Üretken görüntü dinamiklerinde hareketin frekans uzayında spektral hacimle temsil edilip latent diffusion ve softmax splatting ile videoya çevrildiği görüldü.

İkinci bölümde pozlama düzeltmede CoTF'in global (3D LUT) ve piksel bazlı dönüşümleri birleştirmesi klasik histogram eşitleme ve gama düzeltmeyle karşılaştırıldı. DiffuseMix'in diffusion ile üretilmiş görüntüleri maske ve fraktallarla birleştiren etiket koruyan veri artırması, HoT'un token budama ve geri kazanımla 3B poz tahminindeki işlem yükünü %40-50 azaltması ve FreeU'nun U-Net'e eklediği ölçek parametreleri anlatıldı. Hocanın sorularında öne çıkan ortak ilkeler şunlardı: Kısaltmaların açılımı söylenmeli, değerlendirmede referans (ground truth) açıkça tanımlanmalı ve görev için uygun etiket türü (segmentasyon için piksel düzeyinde maske) kullanılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
