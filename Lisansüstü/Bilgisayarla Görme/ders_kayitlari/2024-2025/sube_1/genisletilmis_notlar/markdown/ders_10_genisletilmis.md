# Ders 10 Genişletilmiş Notu: Proje Sunumları III: Diş Segmentasyonu, Federe Kanıtsal Aktif Öğrenme, TokenCompose, Sanal Giysi Deneme, Yarı/Öz Denetimli Öğrenme ve FedHEAL

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Teeth-SEG: 2B Görüntülerde Çok Sınıflı Diş Segmentasyonu
- 3. Federated Evidential Active Learning (FEAL)
- 4. TokenCompose: Token Düzeyinde Denetimle Metinden Görüntüye Diffusion
- 5. Texture-Preserving Diffusion: Sanal Giysi Deneme
- 6. Tıbbi Görüntü Sınıflandırmada Yarı Denetimli ve Öz Denetimli Öğrenme
- 7. FedHEAL: Alan Çarpıklığı Altında Adil Federe Öğrenme
- 8. Örnek Sorular
- 9. Dersin Toparlaması

## 1. Dersin Biçimi

Bu ders, dönem projesi sunumlarının son haftasıydı ve çevrim içi (Zoom) yapıldı. Her öğrenci güncel bir bilgisayarla görme makalesini (çoğunlukla CVPR) seçti, makaleyi neden seçtiğini açıkladı, yöntemi ve deney sonuçlarını anlattı, ardından makaleyle ilgili kendi yaptığı uygulamayı gösterdi. Hoca sunumların arasında ve sonunda sorular sorarak yöntemlerin ayrıntılarını ve öğrencilerin deneylerinin ne kadar anlamlı olduğunu tartıştı. Bu sorular aşağıda ilgili bölümlerde "Soru / Cevap" biçiminde verilmiştir. Derste altı sunum yapıldı; konuların üçü tıbbi görüntüleme, ikisi diffusion tabanlı görüntü üretimi, ikisi federe öğrenme ile ilgiliydi.

## 2. Teeth-SEG: 2B Görüntülerde Çok Sınıflı Diş Segmentasyonu

### 2.1 Problem ve Motivasyon

İlk sunumun konusu "Teeth-SEG: An Efficient Instance Segmentation Framework for Orthodontic Treatment based on Multi-Scale Aggregation and Anthropic Prior Knowledge" makalesiydi (ekrandan, 00:15:00). Öğrenci makaleyi Vision Transformer tabanlı modellerde deneyim kazanmak için seçtiğini söyledi.

Malokluzyon, çocukluk döneminde çevresel etkilerle diş hizasının bozulmasıdır ve ortodontik tedaviyle düzeltilir. Tedavi için tıbbi görüntüleme gerekir ve bu genellikle 3B görüntülerle yapılır. Mevcut yapay zekâ modellerinin çoğu da 3B görüntüler üzerinde çalışır. Ancak 3B görüntü almak 2B görüntüye göre daha maliyetlidir. Teeth-SEG bu yüzden 2B görüntüler üzerinde çalışacak biçimde önerilmiştir.

Önceki yöntemlerin çoğu dişi yalnız arka plandan (ağız içinin geri kalanından) ayırır, yani "diş / diş değil" ikili segmentasyonu yapar. Teeth-SEG ise her dişin hangi sınıfa (hangi numaralı dişe) ait olduğunu da bulur.

### 2.2 IO150K Veri Kümesi

Çalışma kapsamında IO150K adlı bir veri kümesi oluşturulmuştur. Slayta göre üç parçadan oluşur (ekrandan, 00:25:00):

- Challenge80K: 3D Teeth Scan Segmentation and Labeling Challenge 2023'ten alınan 1800 adet 3B taramadan oluşturulmuş 80 bin görsel.
- Plaster70K: ortodontik tedavi öncesi, sırası ve sonrasında hazırlanmış 940 alçı modelden elde edilen 70 bin görüntü.
- RGB0.8K: ortodontik tedavi öncesinde çekilen 800 standart RGB ağız içi fotoğrafı.

Veriler hem insan hem makine desteğiyle etiketlenmiştir: klinikte dört ortodontist görüntüleri tek tek etiketlemiş, iş gücü maliyetini azaltmak için bilgisayar destekli segmentasyon da kullanılmıştır. 3B taramalar 2B görüntülere çevrilmiştir.

### 2.3 Mimari

Girdi görüntüsü $H \times W \times C$ boyutludur ($H$ yükseklik, $W$ genişlik, $C$ kanal sayısı). Görüntü Vision Transformer tabanlı bir CLIP encoder'a verilir ve tokenlar çıkarılır. Bu tokenlar görüntünün piksel bilgisinin sıralanmış hâlini taşır. Bunların yanında ön plan/arka plan (diş / diş değil) bilgisini taşıyan tokenlar ve dişin kimliğini (hangi sınıfa ait olduğunu, ör. azı dişi ya da ön diş) taşıyan tokenlar da üretilir. Tokenlar transformer katmanlarında dikkat mekanizmasıyla skorlanır.

Ardından farklı yollarla (doğrusal upscaler, çok başlı cross gating ve interpolasyon) öznitelik çıkarılır ve bunlar MSA (çok ölçekli birleştirme) bloğunda toplanır. Görüntüler upscaling ile yüksek çözünürlüğe çıkarılır. Bu aşamada tokenlar önce olduğu gibi, sonra insan uzmanların etiketleme bilgisi (dişlerin birbirinden ayrılması bilgisi; büyük olasılıkla makale başlığındaki "anthropic prior knowledge") eklenerek nokta çarpımı ile birleştirilir ve her diş sınıfına göre sınıflandırma yapılır. <!-- BELİRSİZ: Öznitelik çıkarma yollarının adları altyazıda bozuk geçiyor ("Dinear Upscaler, Multi-Hit Cross Gating"); bu anın karesi yok. -->

### 2.4 İlgili Çalışmalar

Slaytta şu çalışmalar listelendi (ekrandan, 00:20:00):

- Mask MCNet: Monte Carlo Convolutional Network (MCCNet) ile Mask R-CNN'i birleştirerek her diş nesnesini konumlandırır ve kutu içindeki tüm diş noktalarını segmentler.
- Graf konvolüsyonel ağ (GCN) tabanlı çerçeveler: 3B dental model segmentasyonu için ayırt edici geometrik özelliklerin öğrenilmesini geliştirir.
- TSegNet: dental model segmentasyonunu iki aşamaya ayırır: sağlam diş merkezi tahmini ve her dişin hassas segmentasyonu.
- DArch: dental arkın tahmin edilmesini ve bu tahminin diş merkezi önerilerinde kullanılmasını önerir.

Bu çalışmalar 3B görüntüler üzerindedir ve genelde dişleri ayrı sınıflar olarak segmentlemez.

### 2.5 Sonuçlar

Teeth-SEG; DeepLab, Segmenter, SegFormer ve Swin Transformer gibi yöntemlerle karşılaştırılmıştır. BEiT ve ViT-Adapter de eğitim başarısını artırmaya yönelik yöntemler olarak karşılaştırmaya katılmıştır. Karşılaştırılan yöntemler 30 epoch eğitilmiş ve her dişin IoU (Intersection over Union) skoru ile bunların ortalaması tabloda verilmiştir. Diğer yöntemler genelde %80 civarında ortalama IoU verirken Teeth-SEG 5 epoch eğitimle bile yaklaşık %91 ortalama IoU elde etmiştir.

**Soru:** Tabloda T1'den T16'ya kadar 16 sınıf var, ama ağızda 32 diş var. Numaralandırmanın mantığı nedir?

**Cevap:** Üst çene ve alt çene ayrı ele alınmıştır; aynı numara iki çenede kullanılır, yani $16 \times 2 = 32$. Bazı insanlarda 32 yerine 28 diş bulunur; bu yüzden bazı sınıflar (ör. T8 ve T16) tabloda boş (NaN) görünür, büyük olasılıkla veride o diş yoktur. Ön dişin numarası T1'dir. Veri kümesi üç farklı kaynağın birleşimi olduğu için bazı görüntülerde yalnız alt çene bulunur.

### 2.6 Öğrencinin Uygulaması: SegFormer ile Diş Segmentasyonu

Öğrencinin kendi çalışmasının başlığı "Multi-Class Tooth Segmentation on Panoramic X-rays Using SegFormer" idi (ekrandan, 00:15:00). Kaggle'da bulduğu bir veri kümesini, her diş için ayrı etiketlenmiş maskeler içerdiği için seçti; çoğu veri kümesinde maskeler yalnız "diş / arka plan" biçimindedir. Maskeler RGB formattaydı ve kategori kimlikleriyle birlikte verilmişti; toplam 598 görüntü ve maskesi vardı. Bu veri kümesinde 32 dişin her biri ayrı sınıftı.

SegFormer görüntüyü küçük parçalara (patch) ayırır, adım adım çözünürlüğü düşürerek öznitelik haritaları çıkarır ve bunlardan maskeleri elde eder. Veri %80 eğitim ve %10 test olarak ayrıldı (kalan %10 büyük olasılıkla doğrulama), model 20 epoch eğitildi ve doğrulamada ortalama IoU izlendi. Sonuçlar:

- Doğrulama: doğruluk 0.94, IoU 0.55.
- Test: doğruluk 0.94, IoU 0.54.

<!-- BELİRSİZ: Eğitim kaybının adı altyazıda "eküresi" diye bozuk geçiyor; hangi kayıp fonksiyonunun kullanıldığı anlaşılmıyor. -->

**Soru:** 0.94 doğruluğu, IoU'su belli bir eşiğin üstünde olan tahminleri doğru kabul ederek mi hesapladın? Eşik kaçtı?

**Cevap:** Evet; eşik 0.5 seçildi.

**Soru:** Sınıf karışıklık matrisi (class confusion matrix) üretebilir misin? Böylece modelin en çok hangi dişlerde hata yaptığı görülür.

**Cevap:** Karışıklık matrisi üretilmedi. Bu veri kümesinde 16 değil 32 sınıf vardı.

## 3. Federated Evidential Active Learning (FEAL)

### 3.1 Tıbbi Veride İki Temel Problem

İkinci sunum "Tıbbi Görüntüleme Verilerinde Federated Evidential Active Learning Yönteminin Değerlendirilmesi" başlığını taşıyordu (ekrandan, 00:30:00). Tıbbi verilerde iki temel problem vardır:

- Tıbbi görüntüler etik ve yasal düzenlemeler nedeniyle kurumlar arasında serbestçe paylaşılamaz; farklı sağlık merkezlerindeki veriler bir araya toplanamaz.
- Etiketli veri azdır ve elle etiketleme pahalıdır, çünkü etiketlemeyi uzmanların yapması gerekir.

Federe öğrenme (Federated Learning, FL) medikal verinin gizliliğini korur ama yalnız birinci problemi çözer; etiketli veri azlığını çözmez. Bunun için federe aktif öğrenme (Federated Active Learning, FAL) ortaya çıkmıştır.

### 3.2 Federe Öğrenme ve FedAvg

FL'de veriler bir merkeze toplanmaz; uç cihazlarda eğitilen modellerin ağırlıkları sunucuda birleştirilir. En popüler birleştirme yöntemi Federated Averaging'dir (FedAvg). Akış şöyledir:

- Sunucu güncel global modeli istemcilere gönderir.
- İstemciler kendi yerel verileriyle belirlenen sayıda epoch eğitim yapar.
- Ağırlıklar sunucuya gönderilir; sunucu ağırlıkları ortalayarak yeni global modeli oluşturur.
- Bu döngü istenen iletişim turu (communication round) sayısı kadar tekrarlanır.

Yarı denetimli federe öğrenme ise az sayıda etiketli veriden yararlanır: modelin yüksek güvenle tahmin ettiği etiketsiz verilere pseudo-label verilir ve bu veriler tekrar eğitime katılır. FL'den farkı, etiketsiz verilerin de etiket atanarak kullanılmasıdır.

### 3.3 Federe Aktif Öğrenme (FAL)

Slayttaki tanım: FL ortamına aktif öğrenme stratejileri katarak her istemcinin kendi verisinde belirsizlik tabanlı örnek seçimi yapmasını sağlayan ve etiketleme maliyetini en aza indiren iteratif bir yöntem (ekrandan, 00:35:00). Özellikleri: ham veri asla paylaşılmaz (gizlilik), her kurum kendi veri dağılımına göre belirsizlik hesaplar (heterojen uyum), adımlar yeterli performansa ulaşılana kadar tekrarlanır (iteratif seçim). Ana adımlar:

1. Küçük bir etiketli başlangıç setiyle global model eğitilir.
2. Uç cihazlar etiketsiz veriye belirsizlik skoru atar.
3. En yüksek belirsizlik taşıyan örnekler etiketlenmek üzere seçilir.
4. Etiketlenen verilerle lokal ve global modeller güncellenir.
5. Performans hedefi elde edilene kadar 2-4. adımlar tekrarlanır.

Örneğin 1000 veri içinden en bilgilendirici 50 tanesi seçilip yalnız bunlar etiketletilir; böylece daha hızlı ve düşük maliyetle eğitim yapılır. Ancak mevcut FAL yöntemleri seçim yaparken veri dağılımının homojen olduğunu varsayar. Gerçekte istemcilerin verileri farklı dağılımlardan gelir (alan kayması, domain shift) ve bu varsayım bozulur.

### 3.4 FEAL Yöntemi

FEAL, heterojen dağılımlı FL ortamında hem veri belirsizliğini hem model belirsizliğini ayrıştırarak en faydalı örnekleri seçmeyi amaçlar. Bileşenleri:

- **Kanıtsal modelleme (evidential modeling):** Her istemcideki sınıflandırıcının son katman logitleri doğrudan kullanılmaz, Dirichlet dağılımının parametrelerine dönüştürülür. Bu dönüşüm, modelin her sınıfa ne kadar güvendiğini ölçen bir "kanıt" (evidence) skoru üretir.
- **Belirsizlik ayrıştırma:** Aleatorik (veri kaynaklı) ve epistemik (model kaynaklı) belirsizlik ayrı ayrı hesaplanır.
- **Kalibre edilmiş kanıtsal örnekleme (calibrated evidential sampling):** Global modelin ve her istemcinin lokal modelinin aleatorik belirsizlik skorları birlikte değerlendirilir. Epistemik belirsizlik yalnız global ölçekte hesaplanır ve "model nerede daha çok öğrenmeye ihtiyaç duyuyor?" sorusuna cevap verir.
- **Çeşitlilik gevşetmesi (diversity relaxation):** Seçilen örneklerin birbirine çok benzememesi, çeşitliliğin korunması sağlanır.
- **Kanıtsal model öğrenme:** Normal çapraz entropi kaybına bir kanıt düzenleme (evidence regularization) terimi eklenir. Bu terim gereksiz aşırı güveni engeller ve belirsizliği daha doğru temsil eden parametrelerin öğrenilmesini sağlar.

İteratif süreç: sunucu global modeli istemcilere gönderir; istemciler etiketsiz verideki her örnek için kanıtsal modelleme yaparak aleatorik ve epistemik skorları hesaplar; kalibre edilmiş kanıtsal örnekleme ile toplam belirsizliği en yüksek ve birbirinden yeterince farklı örnekler seçilir; uzmanlar bunları etiketler; lokal modeller normal ve kanıtsal kayıplarla güncellenir; güncellenen modeller sunucuya gönderilip FedAvg gibi bir yöntemle birleştirilir. İstenen doğruluğa ulaşılana kadar devam edilir.

> **Ek bilgi (derste anlatılmadı):** Kanıtsal derin öğrenmede $K$ sınıf için her sınıfa negatif olmayan bir kanıt $e_k$ üretilir ve Dirichlet parametreleri $\alpha_k = e_k + 1$ olarak alınır. Toplam $S = \sum_k \alpha_k$ büyüdükçe model daha emin olur; $K/S$ oranı genel bir belirsizlik ölçüsü olarak kullanılır. Bu yapı, tek bir softmax olasılığından farklı olarak "verinin kendisi belirsiz" ile "model bu bölgeyi yeterince görmedi" durumlarını ayırmaya imkân verir.

### 3.5 Veri Kümeleri

Beş veri kümesi kullanılmıştır; ilk ikisi sınıflandırma, diğer üçü segmentasyon içindir (ekrandan, 00:40:00):

- Fed-ISIC: cilt lezyonu sınıflandırma (dört kaynağın birleşimi).
- Fed-Camelyon: histopatoloji patch sınıflandırma (meme kanseri; beş kaynak).
- Fed-Polyp: endoskopik polip segmentasyonu (dört merkez).
- Fed-Prostate: prostat MRI segmentasyonu (altı kaynak).
- Fed-Fundus: retinal fundus segmentasyonu (dört merkez; iki farklı bölge segmentlenir).

Farklı merkezlerden gelen verilerin birleştirilmesinin amacı gerçek dünyayı, yani farklı görüntüleme tekniklerine sahip farklı hastaneleri simüle etmektir.

### 3.6 Deney Sonuçları

FEAL, diğer FAL yöntemleriyle (Entropy, TOD, Gradnorm, CoreSet, BADGE, LoGo, KAFAL) karşılaştırılmıştır. Tablodaki G, L, E grupları belirsizliğin yalnız global modelden, yalnız lokal modelden ya da ikisinin birlikte kullanılmasıyla tahmin edildiği durumlardır (ekrandan, 00:45:00). Fed-ISIC'te FEAL hem diğer FAL yöntemlerini hem de tamamen etiketli eğitimi geçmiştir; bazı yöntemlerde 3. turdan sonra düşüş görülmüştür, bu büyük olasılıkla alan kaymasının etkisidir. Fed-Camelyon'da tamamen etiketli eğitimi geçememiş ama diğer FAL yöntemlerinin hepsinden iyi sonuç vermiştir.

Segmentasyon tablosu Dice ve HD95 ölçütleriyle verilmiştir. 5. turda (R5) FEAL'in değerleri (ekrandan, 00:45:00):

| Veri kümesi | Full (tamamen etiketli) | FEAL, R5 |
|---|---|---|
| Fed-Polyp (%) | 78.18 | 80.18 |
| Fed-Prostate (%) | 88.02 | 87.42 |
| Fed-Fundus (%) | 94.32 / 85.70 (90.01) | 94.89 / 86.27 (90.58) |

Fed-Polyp'te FEAL tamamen etiketli eğitimi yaklaşık 2 puan geçmiş, Fed-Prostate'te 0.6 puan geride kalmıştır. Tüm verinin etiketli olmasının çok zor olduğu düşünülürse bu fark kabul edilebilir. Fed-Fundus'ta iki bölgenin skoru da tam etiketlinin üstündedir.

**Soru:** Grafikteki üstteki çizgi için "supervised" dedin; ama diğer yöntemler de zaten supervised değil mi?

**Cevap:** Kastedilen, tüm verinin etiketli olduğu durumdur ("Full"). "Supervised" ifadesi yanlış olmuş.

**Soru:** Bu sonuçlara verinin yüzde kaçı etiketliyken ulaşılıyor?

**Cevap:** Yüzdelik bir oran değil. Eğitime başlamak için sunucuda küçük bir etiketli küme yeterlidir; örneğin 10.000 veride 100 etiketli örnek. Sonra bir bütçe belirlenir; örneğin her turda istemcilerden en belirsiz 50 örnek seçilir, uzmanlara etiketletilir ve eğitime katılır. Kedi-köpek veri kümesi örneğinde model bir örneği %50 kedi, %50 köpek tahmin ediyorsa o örnek etiketletilir; böylece model iki sınıf arasındaki farkı öğrenir.

> **Hocanın vurgusu:** Kritik olan, zor olan (ve muhtemelen farklı olan) örnekleri etiketletmektir.

### 3.7 Öğrencinin Uygulaması

Öğrenci Fed-ISIC veri kümesinde FedAvg ile eğitim yaptı. İletişim turu ve epoch sayısı kendi bilgisayarında çalıştırdığı için düşük tutuldu ve sonuçlar çok iyi çıkmadı. 3. ve 4. istemcide sonuçlar belirgin şekilde düşüktü. Dört kaynaktan bir ya da ikisi bu iki istemciye dağılmıştı; nedeni büyük olasılıkla alan kaymasıdır, yani farklı görüntüleme tekniği ya da farklı sınıf dağılımı.

Ayrıca FedPerl (yarı denetimli federe öğrenme) ile cilt lezyonu sınıflandırması denendi. Bir istemcide %52, diğerlerinde %69-%72 civarında sonuçlar alındı. Bu sonuç FAL'den iyi görünebilir, ama FedPerl her istemcide verinin %20'sinin etiketli olmasını gerektirir. 200.000 görüntülük bir veri kümesinde bu $0.2 \times 200.000 = 40.000$ etiketli görüntü demektir ve tıbbi veride pek mümkün değildir.

**Soru:** Tüm verinin etiketli olduğu durumun ("Full") sonucu ne kadardı?

**Cevap:** Yaklaşık %68. Makaledeki ölçüt büyük olasılıkla dengeli çok sınıflı doğruluktu (balanced multi-class accuracy); öğrenci ise düz doğruluk hesaplamıştı ve eğitim uzun sürdüğü için tekrar hesaplayamadı. İki istemci dışında %68'e ulaşıldı.

> **Hocanın vurgusu:** Sonuçların karşılaştırılabilir olması için aynı ölçütün (makaledeki gibi) hesaplanması gerekir.

## 4. TokenCompose: Token Düzeyinde Denetimle Metinden Görüntüye Diffusion

### 4.1 Diffusion Modelleri ve Problem

Üçüncü sunumun konusu "TokenCompose: Text-to-Image Diffusion with Token-level Supervision" makalesiydi. Metinden görüntü üreten diffusion modelleri, kullanıcının verdiği doğal dil istemi (prompt) yönlendirmesiyle tamamen gürültülü bir görüntüden başlayıp gürültüyü adım adım temizleyerek gerçekçi bir görüntüye ulaşır. Örneğin "bahçede bir corgi" istemi için model gürültüden başlayıp istemle tutarlı bir köpek görüntüsü üretir.

Bu modeller yüksek kaliteli, foto-gerçekçi görüntüler üretse de birden fazla nesne içeren karmaşık istemlerde tutarlı ve doğru sahneler üretemez. Bunun bir nedeni, istemin gerçek dünyada nadiren birlikte görülen nesneler içermesidir. TokenCompose, istemdeki her ismin görüntüde kendi bölgesiyle eşleşmesini sağlayarak bu tutarlılığı artırır. Ek veri etiketlemesi gerektirmez, mevcut Stable Diffusion modeline eklenir ve foto-gerçekçiliği bozmadan çoklu nesne üretimini iyileştirir.

### 4.2 Mimarinin Genel Yapısı

Slayttaki genel yapı iki kısımdan oluşur (ekrandan, 00:55:00):

1. **Grounded segmentasyon üretimi:** Eğitim istemi (ör. "a donut and cup of coffee sitting on a table in a restaurant, a backpack with a book laying on top next to them") bir PoS (sözcük türü) etiketleyicisine verilir ve isimler çıkarılır: donut, cup, coffee, table, restaurant, backpack, book. Görüntü ve bu isimler Grounded SAM'e verilir; her isim için bir ikili segmentasyon maskesi otomatik olarak üretilir.
2. **Token düzeyinde denetim:** Metin kodlayıcı istemi gömme vektörüne çevirir. Gürültülü görüntü denoising U-Net'ten geçer. U-Net içindeki çapraz dikkat (cross-attention) haritaları her token için ayrı ayrı alınır ve ilgili ikili segmentasyon maskesiyle (kırpılıp küçültülerek) karşılaştırılır. Eğitim hedefi $\lambda \mathcal{L}_{token} + \gamma \mathcal{L}_{pixel}$ terimlerini içerir.

Metin kodlayıcı, PoS etiketleyici ve Grounded SAM dondurulmuştur; yalnız U-Net eğitilir.

U-Net, tam evrişimli ağ (fully convolutional network) yapısına dayanan ve her pikseli sınıflandırarak segmentasyon yapan bir ağdır. TokenCompose içinde U-Net görüntünün gürültüsünü temizler, görseli metne göre şekillendirir ve çapraz dikkat katmanlarıyla her kelimenin görseldeki karşılığını bulmaya yardım eder.

### 4.3 MultiGen Benchmark'ı

MultiGen, bir görüntüde birden fazla nesne kategorisinin doğru ve gerçekçi oluşturulup oluşturulmadığını test eden bir değerlendirmedir. Veri kümesinden rastgele beş nesne kategorisi seçilir ve "A photo of A, B, C, D and E" biçiminde bir istem kurulur. İstem metinden görüntüye modele verilir; üretilen görüntüde açık kelime dağarcıklı bir dedektörle bu kategorilerden kaç tanesinin bulunduğu sayılır. Süreç her veri kümesi için bin farklı istemle tekrarlanır. Sunumdaki örnekte kategoriler arasında kedi (iki kez), sandalye, araba ve pizza vardı; üretilen görüntüde kediler ve araba bulunuyordu ama pizza yoktu, yani bir kategori eksik üretilmişti.

### 4.4 Segmentasyon Haritaları ve Grounded SAM

Segmentasyon haritaları, istemdeki her isim için görüntüde karşılık gelen bölgeyi gösteren ikili maskelerdir. Model her kelimeyi görselde doğru yere yerleştirmeyi bu haritalar sayesinde öğrenir.

Makaledeki örnekte "a cake next to a keyboard" ve "a cat sitting on a backpack" istemleri kullanılmıştır. Stable Diffusion 1.4'ün kek için oluşturduğu dikkat haritasında klavye de görünür; klavye haritasında da kek görünür, yani nesneler birbirinden ayrılmamıştır. Kedi-sırt çantası örneğinde de durum benzerdir. TokenCompose'un haritalarında ise kek bölgesi açık (beyaz), geri kalanı siyahtır ve sınırlar daha nettir; kedi ve sırt çantası da birbirinden ayrılmıştır.

Grounded SAM iki güçlü modelin birleşimidir:

- Grounding DINO: metin tabanlı nesne algılama; kullanıcının verdiği metin açıklamasına göre nesneyi bulup bir kutuyla işaretler.
- SAM (Segment Anything Model): bu kutu içindeki nesnenin piksel düzeyindeki maskesini çıkarır, nesne sınırlarını hassas biçimde belirler.

### 4.5 Kayıp Fonksiyonları

Eğitimde üç kayıp kullanılır: klasik diffusion kaybı olan LDM (latent diffusion model) gürültü tahmin kaybı, token düzeyindeki $\mathcal{L}_{token}$ ve piksel düzeyindeki $\mathcal{L}_{pixel}$. Slayttaki tanımlar şöyledir (ekrandan, 01:05:00):

$$\mathcal{L}_{token} = \left(1 - \frac{\sum_{u \in \mathcal{B}} \mathcal{A}_u}{\sum_{u} \mathcal{A}_u}\right)^2$$

$$\mathcal{L}_{pixel}: \quad \mathcal{M}_u \log \mathcal{A}_u + (1 - \mathcal{M}_u)\log(1 - \mathcal{A}_u)$$

Burada $\mathcal{A}_u$ çapraz dikkat haritasında $u$ konumundaki aktivasyon, $\mathcal{M}_u$ ikili segmentasyon maskesinin o konumdaki değeri, $\mathcal{B}$ maskenin nesneye ait bölgesidir. Slayttaki örnekte istem "a small dog standing on a green bench with four people" ve token "dog" idi: "dog" için çapraz dikkat haritası ikili maske ile piksel piksel çarpılır, maskenin içine düşen aktivasyonların toplamı tüm aktivasyonların toplamına bölünür.

- $\mathcal{L}_{token}$, istemdeki her ismin dikkatini görüntüde ona karşılık gelen bölgeye yöneltir. Örneğin "dog" kelimesi yalnız köpeğin olduğu bölgelere dikkat etmelidir. Böylece çok nesneli sahnelerde nesneler eksiksiz ve doğru yerleştirilir.
- $\mathcal{L}_{pixel}$, $\mathcal{L}_{token}$'ı tamamlar. $\mathcal{L}_{token}$ dikkati doğru bölgeye yönlendirse de dikkat nesnenin yalnız küçük bir kısmına yoğunlaşabilir ve model o kısmın bütün nesneyi temsil ettiğini sanabilir. $\mathcal{L}_{pixel}$ her pikselin nesnenin içinde mi dışında mı olduğunu denetler ve dikkat haritasının nesnenin şekline tam oturmasını sağlar.

Öğrencinin özetiyle: $\mathcal{L}_{token}$ dikkatin yönünü, $\mathcal{L}_{pixel}$ dikkatin yayılımını öğretir. İkisi birlikte kullanıldığında kek, klavye gibi nesnelerin sınırları dikkat haritasında doğru biçimde belirir.

> **Ders sonrası not:** Slayttaki $\mathcal{L}_{pixel}$ ifadesi eksi işareti olmadan yazılmıştır. İkili çapraz entropi kaybı olarak en aza indirilebilmesi için büyük olasılıkla ifadenin başına eksi işareti gelir ve kayıp pikseller üzerinden toplanır ya da ortalanır.

### 4.6 Stable Diffusion

Stable Diffusion metinden görsel üreten, derin öğrenme tabanlı bir diffusion modelidir. Gerçekçi istemlerde ("bir kedi ve köpek birlikte oturuyor") başarılıdır, ama fantastik ya da soyut istemlerde ("bir kedi ve köpek birlikte kitap okuyor / uçuyor") zorlanır ve nesneleri eksik üretir. Üç bileşenden oluşur (ekrandan, 01:10:00):

1. **Metin kodlayıcı (text encoder):** Genellikle CLIP gibi bir model kullanılır; kullanıcının yazdığı metni sayısal ve anlamlı bir vektöre çevirir. Ne üretileceğini bu vektör belirler.
2. **Latent uzayda diffusion:** Görsel doğrudan yüksek boyutlu pikseller üzerinde değil, sıkıştırılmış (latent) temsiller üzerinde üretilir. Bu temsil görselin önemli bilgilerini taşır ve modelin çok daha hızlı, verimli çalışmasını sağlar.
3. **Geri diffusion (reverse diffusion process):** Önce rastgele bir gürültü görseli üretilir; bu gürültü öğrenilmiş adımlarla yavaş yavaş anlamlı bir görüntüye dönüştürülür.

### 4.7 Stable Diffusion ile TokenCompose'un Karşılaştırması

Makaledeki altı istemde iki modelin çıktısı karşılaştırıldı (ekrandan, 01:15:00):

| İstem | Stable Diffusion | SD + TokenCompose |
|---|---|---|
| Yıldızlı bir gecede sakuralar püskürten bir volkanın denize patlaması | Volkan var; sakura ve yıldızlı gece zayıf | Sakura renkleri ve gece atmosferi daha belirgin |
| Samanyolu'nda file binen bir astronot, yanında kitaplar ve pizzalarla birlikte | Pizza yok; astronot ve fil ayrı yerlerde | Astronot file biniyor, pizza ve kitaplar var |
| Okyanusun önünde bir tuvalet, etrafında çimenler ve karahindibalar büyüyor | Tuvalet sahneye oturmamış; karahindibalar belirsiz | Tüm nesneler var, metinle tam eşleşme |
| Bir çölde, önünde bir kaktüs olan küçük bir taşın yanında duran bir kardan adam | Kar ve kum karışmış, kardan adam yapıştırılmış gibi, kaktüs gerçekçi değil | Kardan adam, kum ve kaktüs net |
| Fenerler ve güllerle dolu rüya gibi bir odada org çalan bir inek | İnek yok; fenerler ve güller var | İnek org çalıyor, fenerler ve güller var |
| Tropikal bir ormandan geçen bir trenin fotoğrafı; birkaç penguen kayan yıldızlarla oynuyor | Tren ve orman var; penguen ve yıldız yok | Tren, orman, penguenler ve kayan yıldızlar var |

Öğrencinin karşılaştırma özeti:

- Metin-görsel tutarlılığı: SD genelde zayıf; TokenCompose ile her kelimeye karşılık gelen bir bölge oluşur.
- Çoklu nesne: SD başarısız; TokenCompose her token için segmentasyon kullandığından başarılı.
- Ek eğitim: SD için gerekmez; TokenCompose segmentasyon maskeleriyle ek eğitim ister.
- Çıkarım hızı: ikisi de hızlı; TokenCompose'un ek yükü yalnız eğitim aşamasındadır.
- Foto-gerçekçilik ve kompozisyon: SD ortalama; TokenCompose daha gerçekçi ve anlamlı kompozisyonlar üretir.

Sonuç olarak SD basit sahnelerde yeterlidir ama karmaşık ve fantastik istemlerde başarısı düşer.

### 4.8 Öğrencinin Uygulaması

Öğrenci Stable Diffusion 1.5'i kendi denemesinde çalıştırdı. "A dog sitting on a wooden bench in a park" isteminde köpeği parkta ahşap bankta oturur hâlde üretti; istemden "ahşap" kelimesi çıkarıldığında bank da tam çizilmedi. Makaledeki istemleri de denedi: org çalan inek isteminde yine inek yerine insana benzeyen bir figür çıktı, fenerler ise daha iyi üretildi. Fil-astronot ve fenerli oda görüntüleri makaledeki SD sonuçlarından daha netti; öğrenciye göre bunun nedeni makalenin SD 1.4, kendisinin SD 1.5 kullanmasıdır.

## 5. Texture-Preserving Diffusion: Sanal Giysi Deneme

### 5.1 Sanal Deneme (Virtual Try-On) Problemi

Dördüncü sunumun konusu "Texture-Preserving Diffusion Models for High-Fidelity Virtual Try-On" makalesiydi. E-ticarette giyim alışverişinde müşteriler beden tutmayabilir diye birden fazla beden sipariş edip uymayanı iade eder; bu ciddi bir maliyettir. Sanal deneme, kişinin görüntüsü üzerine verilen bir giysiyi (ya da gözlük gibi bir aksesuarı) giydirerek bu problemi azaltmayı amaçlar. Makale giysiye odaklanır.

Slayttaki klasik try-on boru hattı (ekrandan, 01:25:00):

- Segmentation: kişi ve giysi arka plandan ayrılır.
- Pose Estimation: kişinin postürü çıkarılır.
- Overlay: giysinin postürde hangi noktalara giydirileceği belirlenir.
- Warping: giysi kişinin postürüne uyacak şekilde esnetilir, bükülür.
- Try-on Network: kurgulanan ağ giysiyi kişinin üzerine giydirir.

Problem: Giysi bükülürken dokusu bozulur. Örneğin bazı modeller giysi üzerindeki gül ya da kurdele gibi desenleri kaybeder.

### 5.2 Önerilen Yöntem: TPD

Geleneksel try-on yöntemleri üç parçadan oluşur: giysi için bir encoder, cross-attention mekanizması ve görüntü üreten bir U-Net. Warping ve ayrı cross-attention yüksek hesaplama maliyeti getirir. TPD bu yüzden warping kullanmaz (warping-free), ayrı cross-attention da kullanmaz; doku aktarımını U-Net'in kendi self-attention katmanlarına bırakır. Giysi bölgesinin maskesi ayrıca tahmin edilir (decoupled mask prediction); makalenin en çok vurguladığı kısım bu maskeleme ve maske artırmadır (mask augmentation).

Slayttaki şemaya göre (ekrandan, 01:30:00):

- **Eğitim:** Orijinal kişi görüntüsü $S$ ve rastgele artırılmış maske $c_m$ ile başlanır. $c_m$, orijinal giysi alanı $M_s$ ile sınırlayıcı kutu $b_s$ arasında interpolasyonla elde edilir. Artırılmış maske $c_m$, maskelenmiş kişi görüntüsü $c_m \odot S$, poz haritası $c_p$ ve yoğun poz (dense pose) $c_d$ denoising U-Net'e yardımcı girdi olarak verilir. Referans giysi $C$ bu girdilerin her biriyle uzamsal boyutta birleştirilir (concatenation) ve self-attention'ın bağlamı olarak kullanılır.
- **Çıkarım:** İki aşamalıdır. Birinci aşamada yeni giysi $C^*$ için kişi üzerindeki giysi alanı $m_0^{s1}$ tahmin edilir. $m_0^{s1}$ ile $M_s$ eleman eleman çarpılarak $c_m^{s2}$ elde edilir. İkinci aşamada $c_m^{s2}$ doğru bir inpainting maskesi olarak kullanılır ve diffusion modeli yüksek doğruluklu try-on görüntüsünü üretir.

Öğrenci diffusion modelini bir "akıllı terzi" gibi düşünmeyi önerdi: model kişinin görüntüsüne, giysiye ve maskelenmiş bölgeye bakarak maskeli bölgeyi giysiyle "boyar" (inpainting); kolun hangi renkte, çizginin ve dokunun nasıl olacağına karar verir. U-Net'in encoder kısmı boyutu küçültürken öznitelikleri çıkarır, decoder kısmı karşılıklı bağlantılarla bunları birleştirip yeni görüntüyü oluşturur. Öğrenciye göre makale poz tahmini, segmentasyon ve maskeleme yöntemlerini yüzeysel anlatmıştır; hangi maskeleme yönteminin kullanıldığı açıkça belirtilmemiştir.

### 5.3 Ölçütler ve Sonuçlar

- **FID (Fréchet Inception Distance):** Üretilen görüntülerin gerçekliğini ve çeşitliliğini ölçen bir uzaklıktır; sıfıra yakın (küçük) olması iyidir.
- **SSIM:** Yapısal benzerlik; 1'e yakın olması iyidir.
- **LPIPS (Learned Perceptual Image Patch Similarity):** Algısal fark; düşük olması iyidir.

Karşılaştırılan yöntemler arasında HR-VITON, Paint by Example ve büyük olasılıkla LaDI-VTON gibi modeller vardı; veri kümesi VITON-HD idi. VITON-HD'de kişilerin görüntüleri ve beyaz arka plan üzerinde giysi görüntüleri bulunur. Öğrenciye göre TPD diğer modellerin zorlandığı desenli giysilerde bile dokuyu kaybetmeden başarılı sonuç verir ve SSIM yaklaşık %90 düzeyindedir.

Makaledeki ablasyon çalışmasında self-attention tabanlı doku aktarımı, kanal boyutunda eşleme (channel dim transfer; kişi ve giysi görüntülerinin boyut farkını gidermek için) ve maske artırma kaldırılınca sonuçların nasıl değiştiği incelenmiştir. Öğrenciye göre her bileşenin çıkarılması başarıyı ciddi biçimde düşürmüş, en büyük düşüş maskeleme kaldırıldığında görülmüştür. <!-- BELİRSİZ: Ablasyon tablosundaki sayılar altyazıda bozuk geçiyor ("98.4.07", "27'ye kadar gerilemiş") ve bu anın karesi yok; değerler doğrulanamadı. -->

> **Ders sonrası not:** Öğrenci ölçütleri anlatırken bir yerde FID için "1'e yakın olması beklenir" demiş gibi duyuluyor; bu ifade SSIM içindir. FID küçük olmalıdır. Ayrıca kendi sonucunu "FID yaklaşık %29" diye verdi; FID bir uzaklık olduğundan yüzde birimi taşımaz.

### 5.4 Öğrencinin Uygulaması: SPADE Generator

Öğrenci makalenin kodunu çalıştıramadığını, try-on projelerinde ticari nedenlerle kodun eksik paylaşıldığını gözlemlediğini söyledi. Bunun yerine SPADE generator'ı denedi. Öğrenci bunu "akıllı ressam" diye niteledi. SPADE, pix2pixHD'yi temel alan bir üreticidir. Slayttaki şemada (ekrandan, 01:35:00) SPADE ResBlk bloğu sırasıyla SPADE, ReLU, 3x3 Conv, SPADE, ReLU, 3x3 Conv katmanlarından ve bir artık (residual) bağlantıdan oluşur; üretici, gürültüden başlayıp ardışık SPADE ResBlk blokları ve her blokta segmentasyon haritasının ilgili ölçekteki kopyasıyla çözünürlüğü artırarak görüntü üretir.

Klasik normalizasyon pikseli çevresine göre genelleştirir ve bu sırada kenar ve köşe bilgisi kaybolabilir. SPADE bloklarında normalizasyondan sonra uygulanan ölçek ve kaydırma parametreleri köşe, kenar, renk ve doku bilgisini korur. Öğrenci HR-VITON veri kümesiyle kişinin ve giysinin özniteliklerini çıkararak deneme yaptı. Sonuç başarısız oldu: FID yaklaşık 29 çıktı (makaledeki değer öğrenciye göre 8 civarındaydı). Parametreleri değiştirdikçe ya postürde ya giysi dokusunda kayma oluyordu; öğrenci poz ağırlığını yüksek tuttuğu için model giysiyi postüre uygun yerleştirdi ama giysinin dokusunu yok saydı.

> **Ek bilgi (derste anlatılmadı):** SPADE (Spatially-Adaptive Denormalization) normalizasyondan sonra her konum için ayrı ölçek $\gamma(x,y)$ ve kaydırma $\beta(x,y)$ uygular. Bu parametreler segmentasyon haritasından küçük bir evrişimli ağla üretilir. Böylece klasik normalizasyonun silebileceği anlamsal yerleşim bilgisi her katmana yeniden verilir.

Hoca try-on konusunun çok ticari ve çok aranan bir alan olduğunu belirtti.

## 6. Tıbbi Görüntü Sınıflandırmada Yarı Denetimli ve Öz Denetimli Öğrenme

### 6.1 Amaç

Beşinci sunum, sınırlı etiketli veriyle tıbbi görüntü sınıflandırmada yarı denetimli (semi-supervised) ve öz denetimli (self-supervised) öğrenmeyi karşılaştıran bir derleme makalesini ele aldı. Makaleyi diğer derlemelerden ayıran yanı, yalnız literatür taramasıyla kalmayıp yöntemleri sistematik bir deneysel kurguyla karşılaştırmasıdır. İki amacı vardır:

- Sınırlı etiketli veriyle çalışan tıbbi görüntü sınıflandırma sistemlerinde yarı denetimli ve öz denetimli öğrenmeyi karşılaştırmak ve performanslarını değerlendirmek. Tıbbi görüntüler bol ama etiketlemesi pahalıdır.
- Gerçekçi, kaynak kısıtlı bir senaryo kurarak algoritmaların klinik veri kümelerinde uygulanabilirliğini test etmek.

### 6.2 Öğrenme Türleri

- **Denetimli öğrenme:** Tüm veri etiketlidir; model etiketli veriyle eğitilir.
- **Yarı denetimli öğrenme:** Az sayıda etiketli veri ve çok sayıda etiketsiz veri vardır; model etiketsiz örneklere de etiket tahmin ederek öğrenir.
- **Öz denetimli öğrenme:** Etiketsiz veriyle, modelin kendine ürettiği ön görevler (pretext task) üzerinden ön eğitim yapılır; sonra az sayıda etiketle ince ayar ve hiperparametre ayarı yapılır. Öğrencinin örneğinde model, MR dokusu görüntülerini kendi öğrendiği temsille gruplara ayırır ve kanserli dokuların bir grupta toplanması beklenir (öğrencinin ifadesiyle varsayımsal bir örnek).

### 6.3 Deneysel Kurgu

Çalışmada 16 yöntem ele alınır, 13'ü üzerinde ilerlenir. Bu 13 yöntem 4 veri kümesinde değerlendirilmiş, toplamda 20.000 GPU saatinden fazla hesaplama yapılmıştır. Adil karşılaştırma için tek tip donanım ve veri kümesine göre sabit bir zaman bütçesi kullanılmıştır (ekrandan, 02:00:00):

- Donanım: NVIDIA A100 GPU.
- Süre: veri kümesine göre 25-100 saat.
- TissueMNIST: 8 sınıf, 28x28 (böbrek korteks hücreleri).
- PathMNIST: 9 sınıf, 28x28 (doku kanser histolojisi).
- TMED-2: 4 sınıf, 112x112 (ekokardiyogram).
- AIROGS: 2 sınıf (dengesiz), 384x384 (retina fundus).

Tüm veri kümelerinde sınırlı etiketli ve geniş etiketsiz veri senaryosu uygulanmıştır. Örneğin TissueMNIST'te etiketli eğitim ve doğrulama kümeleri 400'er örnek, etiketsiz eğitim kümesi 165.066 örnektir; TMED-2'de etiketli eğitim kümesi 1660, etiketsiz küme 353.500 örnektir (ekrandan, 02:00:00).

Makale, daha önceki bir çalışmaya (Oliver ve arkadaşları) dayanır. O çalışma yarı ve öz denetimli yöntemlerin değerlendirilmesinde doğrulama kümesinin gerçekçi olmayan biçimde büyük tutulduğuna (etiketli eğitim kümesinden kat kat büyük) dikkat çekmişti. Etiketli verinin az olduğu bir senaryoda büyük etiketli doğrulama kümesi bulunması çelişkilidir. Bu makale, doğrulama kümesini gerçekçi boyutta tutarak adil bir kurgu oluşturmayı hedefler.

Modeller ResNet-18, ResNet-50 ve WideResNet-28 üzerinde değerlendirilmiştir. ResNet-18 daha az katmanlı, ResNet-50 50 katmanlı ve daha çok parametreli bir ağdır. Önce 16 yöntem aynı sınırlarla eğitilmiş, en iyi 6 yöntem ayrıca daha yüksek çözünürlüklü AIROGS üzerinde ResNet-18 ve ResNet-50 ile test edilmiştir. Hiperparametre ayarında Adam optimizer ve kosinüs öğrenme oranı zamanlaması gibi seçenekler kullanılmıştır.

### 6.4 Sonuçlar

Slayttaki Tablo 3, her yöntemin yalnız etiketli veriyle elde edilen en iyi koşuya göre dengeli doğrulukta (balanced accuracy) sağladığı kazancı gösterir (ekrandan, 02:05:00). İtalik yazılanlar öz denetimli, düz yazılanlar yarı denetimli yöntemlerdir.

| Yöntem | Path | Tissue | TMED | AIROGS | Medyan | En kötü |
|---|---|---|---|---|---|---|
| MixMatch | 12.4 | 3.7 | -0.2 | 5.7 | 4.7 | -0.2 |
| MOCO (öz) | 7.9 | 4.4 | -18.8 | n/a | 4.4 | -18.8 |
| SwAV (öz) | 8.4 | 4.3 | -10.1 | n/a | 4.3 | -10.1 |
| SimCLR (öz) | 11.0 | 5.9 | -7.8 | 1.6 | 3.8 | -7.8 |
| BYOL (öz) | 12.1 | 6.2 | -6.0 | 0.9 | 3.5 | -6.0 |
| BarlowTw (öz) | 11.2 | 2.2 | -1.9 | n/a | 2.2 | -1.9 |
| SimSiam (öz) | 1.9 | 2.1 | -11.6 | n/a | 1.9 | -11.6 |
| FlexMatch | 11.1 | 4.5 | -1.1 | -4.2 | 1.7 | -4.2 |
| DINO (öz) | 12.6 | 6.5 | -3.4 | -3.8 | 1.6 | -3.8 |
| FixMatch | 9.3 | 2.9 | 0.2 | -4.5 | 1.6 | -4.5 |
| CoMatch | 14.1 | 0.2 | -3.0 | n/a | 0.2 | -3.0 |
| MeanTeacher | -1.6 | -1.9 | -1.2 | n/a | -1.6 | -1.9 |
| PseudoLabel | 0.6 | -1.4 | -4.4 | -3.2 | -2.3 | -4.4 |
| Referans değer | 69.8 | 33.9 | 94.9 | 71.5 | | |

Slayttaki genel bulgular:

- MixMatch en kararlı ve başarılı yarı denetimli yöntemdir (özellikle TissueMNIST, PathMNIST ve AIROGS'ta). En yüksek medyan kazancı verir ve en iyi etiketli-yalnız koşudan belirgin şekilde (1 puandan fazla) kötü olmayan tek yöntemdir.
- SimCLR, BYOL, DINO güçlü temsil öğrenir ama sınıflandırıcıya duyarlıdır.
- TMED-2'de gürültülü etiketsiz veri nedeniyle tüm yöntemlerin katkısı düşüktür.
- FlexMatch ve FixMatch parametrelere çok duyarlıdır ve kararsızlık eğilimi gösterir.

> **Ders sonrası not:** Öğrenci veri kümelerini anlatırken AIROGS'u 4 sınıflı ultrason/ekokardiyogram veri kümesi gibi andı. Slayta göre 4 sınıflı ekokardiyogram veri kümesi TMED-2'dir; AIROGS 2 sınıflı (dengesiz) retina fundus veri kümesidir.

**Soru:** MixMatch'in yapısal özelliklerini biraz daha açabilir misin? En iyi model olarak öne çıktığını söyledin; içindeki yapı neydi?

**Cevap:** MixMatch yarı denetimli bir yöntemdir. Etiketsiz veri için pseudo-label üretir ve bunu yaparken yumuşak (soft) etiketleme kullanır. FixMatch ise tahminini doğrudan (sert) etiket olarak atayıp onun üzerinden öğrenir. Öğrenci ayrıntıyı tam hatırlamadığını belirtti.

> **Hocanın vurgusu:** Etiketsiz veriye pseudo-label'ın nasıl üretildiği kısmı daha ayrıntılı anlatılmalıydı. Sağlık alanında veri etiketletmek çok maliyetlidir ve uzmanlar bu işten kaçınır; bu yüzden az etiketle çalışan çözümler çok faydalıdır.

> **Ek bilgi (derste anlatılmadı):** MixMatch, etiketsiz her örneğe birkaç farklı veri artırma uygular, modelin bu kopyalar üzerindeki tahminlerini ortalar ve ortalamayı sıcaklıkla keskinleştirerek (sharpening) yumuşak bir pseudo-label elde eder. Ardından etiketli ve etiketsiz örnekler MixUp ile karıştırılır; etiketli kısım için çapraz entropi, etiketsiz kısım için tahmin ile pseudo-label arasındaki kare hata kaybı kullanılır. FixMatch ise zayıf artırılmış görüntüde yüksek güvenli tahmini sert etikete çevirir ve aynı görüntünün güçlü artırılmış hâlinde bu etiketi tahmin etmeyi öğretir.

### 6.5 Öğrencinin Uygulaması

Makalenin GitHub'daki kodu öğrencinin bilgisayarında kurulamadı. Bunun yerine Colab'de MixMatch ve FixMatch'i ayrı ayrı denedi. Öğrenciye göre MixMatch etiketli ve etiketsiz veriyi karıştırıp yumuşak etiketlerle eğiten ve aşırı öğrenmeyi (overfitting) engellemeyi amaçlayan bir yöntemdir; FixMatch zayıf dönüşümlerle güvenli tahmin almaya çalışır. Görüntülere iki tür dönüşüm uyguladı: güçlü dönüşümde yatay çevirme (horizontal flip) ve döndürme (rotation), zayıf dönüşümde yalnız gri tonlamaya çevirme (grayscale). Eğitim sınırlı epoch ve sürede yapıldı; amaç optimize etmek değil yöntemi deneyimlemekti.

## 7. FedHEAL: Alan Çarpıklığı Altında Adil Federe Öğrenme

### 7.1 Federe Öğrenmenin Çalışma Biçimi

Son sunum, "Fair Federated Learning under Domain Skew with Local Consistency and Domain Diversity" makalesini ele aldı (öğrencinin Türkçe çevirisiyle "yerel tutarlılık ve alan çeşitliliğiyle, alan çarpıklığı altında adil birleşik öğrenme"). Önerilen yöntemin adı FedHEAL'dir.

Federe öğrenmede veriler merkezi bir sunucuya toplanmadan, kullanıcı cihazları gibi dağınık ortamlarda model eğitilir. Her cihaz kendi verisiyle modeli yerel olarak eğitir, veri sunucuyla paylaşılmaz; yalnız model güncellemeleri gönderilir. Böylece veri gizliliği korunur ve bant genişliğinden tasarruf edilir. Sunucudaki model mimarisi istemcilere gönderilmeden önce kısa bir ön eğitimden geçirilebilir ya da hiç eğitilmeden gönderilebilir. İstemciler belirli sayıda epoch eğitip parametreleri sunucuya yollar; sunucu bunları belirli kurallarla birleştirip yeni global modeli istemcilere geri gönderir. Döngünün sonunda global modelin tüm veri kümelerinde iyi çalışması beklenir.

### 7.2 Alan Çarpıklığının Yol Açtığı Sorunlar

İstemci verileri farklı alanlardan (domain) gelince alan çarpıklığı (domain skew) oluşur. Bu durum model güncellemelerinde tutarsızlığa, birleştirmede önyargıya ve performans adaletsizliğine yol açar; düşük performanslı istemcilerin global model üzerindeki etkisi giderek azalır. Örneğin bir lokal model bir parametreyi artırmak isterken diğeri aynı parametreyi azaltmak ister; global model ya birini seçer ya da ortalamalarını alır ve bu tüm başarıyı etkiler. Makale bunu iki başlıkta toplar (ekrandan, 02:15:00):

- **Parametre güncelleme çatışması:** İstemciler arasındaki veri farklılıkları parametre güncelleme yönlerinde ve öneminde tutarsızlıklara yol açar. Önemli parametreler daha az önemli olanlar tarafından bastırılır ve düşük performanslı istemciler ciddi performans kaybına uğrar.
- **Model birleştirme önyargısı:** Mevcut FL yöntemleri ağırlıkları adil olmayan biçimde dağıtır ve alan çeşitliliğini göz ardı eder. Örneğin 1000 örnekli istemciye 1000 birim, 100 örnekli istemciye 100 birim ağırlık verilir; oysa 100 örnekli istemcinin verisi daha değerli olabilir. Bu da modelin bazı alanlara önyargılı biçimde yakınsamasına ve farklı alanlarda tutarsız performansa yol açar.

### 7.3 Parametre Güncelleme Tutarlılığı (PUC)

Makale yerel eğitim sürecinde yeni bir gözlem ortaya koyar: parametre güncelleme tutarlılığı (Parameter Update Consistency, PUC). Dört farklı alandan örneklenmiş veriyle çalışan istemcilerde ResNet-10 ile yapılan eğitimlerde, birçok parametrenin ardışık eğitim turlarında tutarlı yönlerde güncellendiği görülmüştür. Slayttaki grafiklere göre hem tüm 100 turda hem son 10 turda parametrelerin büyük bölümü %90'ın üzerinde tutarlılığa sahiptir (ekrandan, 02:20:00).

Şekilde kırmızı, mavi ve yeşil üç istemcidir. Kırmızı istemci bir parametreyi her turda hep aynı yönde (sürekli artırma ya da sürekli azaltma) güncelliyorsa bu güncelleme tutarlıdır ve önemli sayılır. Mavi istemci önce artırıp sonra azaltıyorsa, yani turlar boyunca sık yön değiştiriyorsa, onun bu parametredeki güncellemesi önemsiz sayılır. Önemsiz parametrelerin güncellemeleri sıfırlanır ve birleştirmeye katılmaz; böylece önemli güncellemelerin önemsizler tarafından sönümlenmesi engellenir.

**Soru:** Burada önemli ya da önemsiz parametre istemciye göre mi değişiyor? Yani kırmızının tutarlı dediği esas alınıyor, mavi ve yeşilden gelenler dikkate alınmıyor, doğru mu?

**Cevap:** Evet. Birleştirme aşamasında o parametre için kırmızının güncellemesi önemli, diğerlerininki önemsiz kabul edilir.

Makaledeki bir tabloda Digits veri kümesi (0-9 arası 10 sınıf, 4 alan) üzerinde FedAvg'ın FedHEAL eklenmeden ve eklendikten sonraki başarısı verilmiştir; FedHEAL ile standart sapma düşer ve doğruluk artar.

### 7.4 Momentum Temelli Ağırlık Güncelleme

İkinci problem (birleştirme önyargısı) için hedef, global model ile her yerel model arasındaki uzaklıkların varyansını en aza indirmektir; böylece global model her istemciye eşit uzaklıkta kalır ve alan önyargısı azalır. Ancak bu optimizasyon büyük model parametreleri ve çok sayıda istemci nedeniyle pahalıdır, çünkü her adımda tüm uzaklıkları hesaplamak gerekir. Bu yüzden hedefe yaklaşık olarak ulaşan basit bir yöntem önerilir: momentum temelli ağırlık güncelleme stratejisi.

Temel fikir: Daha büyük parametre değişikliği gönderen istemciye daha yüksek ağırlık verilir. Bir istemciden büyük bir değişiklik geliyorsa, global model o istemciye yeterince yakın değildir; bu yüzden ona daha çok yaklaşmalıdır. Böylece daha önce ihmal edilen alanlara da yaklaşılır ve global model tüm istemcilere eşit uzaklıkta, daha merkezi bir noktaya taşınır. Öğrenciye göre makalede bu kısım çoğunlukla sözel anlatılmış, görselleştirme ve tablo azdır.

Öğrenci makaleden ve koddan çıkardığıyla kendi hazırladığı bir görselleştirmeyi anlattı. Yatay eksen, aynı parametre için istemcilerden gelen güncelleme değerlerini gösterir. Yeşil istemci global modele daha yakındır ve $-3$'lük bir güncelleme gönderir; kırmızı istemci aynı adımda $+50$'lik bir güncelleme gönderir. İki güncelleme de tutarlıysa büyük değişikliğe (kırmızıya) daha fazla ağırlık verilir ve global model ona doğru daha çok kayar. Kırmızı bir turda eksi, bir turda artı değer gönderiyorsa tutarsız sayılır, önemsiz kabul edilir ve momentum temelli ağırlıklandırma aşamasına hiç gelmez. Öğrenci görselleştirmenin kendi yorumu olduğunu ve küçük hatalar içerebileceğini belirtti.

**Soru:** İstemcilerdeki örnek sayısı ya da örneklerin sınıflara dağılımı baştan biliniyor ve dengeye getiriliyor mu? Güncelleme sırasında örnek sayısı da dikkate alınarak istemciler ağırlıklandırılıyor mu?

**Cevap:** Yaygın FL yöntemlerinde ağırlıklar veri sayısına göre atanır. FedHEAL buna karşı çıkar: az sayıda örnekle çalışan bir istemcinin verisi az ama çok değerli olabilir. Çok bilinen genel bir veri bol miktarda toplanabilir, ama değerli ve kısıtlı veri daha küçük bir kümeden gelir. Bu yüzden örnek sayısına bakılmadığı iddia edilir.

> **Ek bilgi (derste anlatılmadı):** FedAvg'da global parametre $w = \sum_k \frac{n_k}{n} w_k$ biçiminde, yani istemcilerin örnek sayısı $n_k$ ile orantılı ağırlıklarla hesaplanır. Bu, çok verili alanların global modele baskın gelmesine yol açar. FedHEAL bu orantılı ağırlıklandırma yerine istemcinin yaptığı değişikliğin büyüklüğünü kullanarak alanlar arası adaleti artırmaya çalışır.

### 7.5 Öğrencinin Denemeleri

Öğrenci, örnek sayısının etkisini merak ederek kendi küçük veri kümesini oluşturdu. Digits deneyinde 10 sınıf (0-9 rakamları) ve dört alan vardır: MNIST (siyah-beyaz el yazısı), USPS (daha bulanık el yazısı), SVHN (ev numarası plakalarındaki rakamlar) ve SYN (rastgele resimlerin üzerine dijital olarak yazılmış rakamlar). Hepsi 32x32 görüntülerden oluşur ve eşit sayıda örnek içerir. Öğrenci MNIST'i çıkarıp yerine beş kişinin el yazısıyla oluşturduğu yaklaşık 200 görüntülük bir veri kümesi koydu. Yerel model ilk aşamalarda %90 civarı doğruluk verse de (her istemci 10 epoch kendi kendine eğitiyordu) global modelde bu alanın doğruluğu %13 civarında kaldı. Öğrenciye göre bu, yöntemin veri boyutundan etkilendiğini gösteriyordu.

**Soru:** Örnek sayısı ne kadardı? Her sınıf için mi 200?

**Cevap:** Toplam 200 görüntü.

> **Hocanın vurgusu:** Sıfırdan dokuza 10 sınıf varsa 200 görüntü, sınıf başına en fazla yaklaşık $200 / 10 = 20$ görüntü demektir. Bu kadar az örnekle yapılan bir deney anlamlı değildir; örnek sayısı mutlaka artırılmalıdır.

Öğrenci bu denemeyi anlamlı bulmadığı için slayta koymadığını söyledi.

Makaledeki karşılaştırma tablosunda FedHEAL, FedAvg, FedProx, Scaffold, MOON, FedDyn, FedProc ve FedProto gibi temel yöntemlere eklenmiş ve AFL, q-FFL gibi diğer adalet yöntemleriyle karşılaştırılmıştır (ekrandan, 02:30:00). Digits'te bazı satırlar:

| Yöntem | MNIST | USPS | SVHN | SYN | AVG | STD |
|---|---|---|---|---|---|---|
| FedAvg | 89.84 | 93.25 | 79.54 | 41.35 | 76.00 | 23.82 |
| FedAvg + FedHEAL | 90.27 | 95.69 | 79.94 | 46.45 | 78.09 | 22.08 |
| FedProto | 89.99 | 92.90 | 81.09 | 40.93 | 76.23 | 24.06 |
| FedProto + FedHEAL | 88.49 | 94.62 | 81.39 | 48.46 | 78.24 | 20.58 |

AVG, dört alanın doğruluk ortalaması; STD bu dört değerin örneklem standart sapmasıdır. Örneğin FedAvg satırı için ortalama $(89.84 + 93.25 + 79.54 + 41.35)/4 = 76.00$'dır (ara adım eklendi). Office-Caltech'te FedAvg ortalaması 58.35 (STD 11.13) iken FedHEAL ile 64.85 (STD 3.80) olmuştur. FedHEAL neredeyse tüm satırlarda ortalamayı artırıp standart sapmayı düşürür; çünkü yalnız sunucu tarafındaki birleştirme adımında çalışır ve mevcut yöntemlere kolayca eklenebilir.

Öğrenci ayrıca merkezi eğitimle karşılaştırma yaptı: aynı dört veri kümesi ve aynı ResNet-10 mimarisiyle yalnız 3 epoch merkezi eğitim yaklaşık %94 ortalama doğruluk ve yaklaşık 3.01 standart sapma verdi. FL'de ise MNIST'te %90 civarı başarıya karşın SYN'de %46 civarı doğruluk görülür. Öğrencinin yorumu: FedHEAL gelişmiş bir FL yöntemi olsa da sorunları tam çözdüğü söylenemez; bunun için merkezi eğitime yakın sonuç vermesi gerekir. Merkezi eğitimin mümkün olduğu yerde FL kullanmak mantıklı değildir; veri gizliliğinin önemli olduğu yerde tercih edilir ve geliştirilmeye açıktır.

> **Hocanın vurgusu:** Tüm veriyle eğitilen model her zaman daha başarılıdır. Ancak verinin merkezden dışarı çıkarılamaması, özellikle kişisel verilerin korunması mevzuatı nedeniyle hastanelerin bu konudaki hassasiyeti yüzünden, federe öğrenme mecburiyetten kullanılan bir çözümdür.

**Soru:** Karşılaştırmada kaç istemciyle çalışıldı? İstemci sayısı arttıkça durum nasıl değişiyor gibi analizler de yapılmalı değil mi?

**Cevap:** Tabloda her veri kümesinden 5 istemci, toplam 20 istemci vardır. Öğrenci kendi bilgisayarında aynı kurguyla yaklaşık aynı sonuçlara ulaştı. MNIST'teki istemci sayısını azaltmak, SYN'deki istemci sayısını artırmak gibi denemeler yaptı ama belirgin bir değişiklik görmedi.

> **Hocanın vurgusu:** İstemci sayısı arttıkça başarının düşeceği açıktır; ne kadarlık bir düşüşe yol açtığı araştırılmaya değer bir konudur.

## 8. Örnek Sorular

Bu derste ekranda soru gösterilmedi; aşağıdaki sorular hocanın sunumlar sırasında sözlü olarak sorduğu sorulardır.

**Soru 1** (derste sözlü, 00:22:54): Diş segmentasyonu tablosunda T1-T16 arası 16 sınıf varken ağızda 32 diş vardır. Numaralandırmanın mantığı nedir?

> **Cevap (derste verildi):** Üst ve alt çene ayrı ele alınır, aynı numara iki çenede kullanılır: $16 \times 2 = 32$. Eksik dişi olan bireyler nedeniyle bazı sınıflar veride hiç bulunmayabilir.

**Soru 2** (derste sözlü, 00:27:54): Segmentasyonda 0.94 doğruluk nasıl hesaplandı?

> **Cevap (derste verildi):** IoU'su 0.5 eşiğinin üstünde olan tahminler doğru kabul edilerek.

**Soru 3** (derste sözlü, 00:44:03): Federe aktif öğrenmede sonuçlara verinin yüzde kaçı etiketliyken ulaşılıyor?

> **Cevap (derste verildi):** Sabit bir yüzde yoktur. Küçük bir etiketli başlangıç kümesi (ör. 10.000 veride 100) ve tur başına bir etiketleme bütçesi (ör. en belirsiz 50 örnek) kullanılır. Etiketletilen örnekler modelin en emin olmadığı, zor örneklerdir.

**Soru 4** (derste sözlü, 02:04:22): MixMatch'in yapısı nedir; neden en iyi yöntem olarak öne çıkmıştır?

> **Cevap (derste kısmen verildi):** Öğrenci MixMatch'in etiketsiz veri için yumuşak pseudo-label ürettiğini söyledi. Yöntemin ayrıntısı derste verilmedi; bkz. 6.4'teki ek bilgi bloğu. Makaledeki tabloya göre MixMatch en yüksek medyan kazancı (4.7) veren ve hiçbir veri kümesinde 1 puandan fazla kötüleşmeyen (en kötü -0.2) tek yöntemdir.

**Soru 5** (derste sözlü, 02:20:34): FedHEAL'de bir parametrenin önemli ya da önemsiz olması istemciye göre mi değişir?

> **Cevap (derste verildi):** Evet. Bir parametre için, ardışık turlarda tutarlı yönde güncelleme gönderen istemcinin güncellemesi önemli; sık yön değiştirenlerinki önemsiz sayılır ve birleştirmede sıfırlanır.

**Soru 6** (derste sözlü, 02:33:04): On sınıflı bir rakam veri kümesinde toplam 200 görüntü varsa sınıf başına kaç örnek düşer ve bu deney anlamlı mıdır?

> **Cevap (derste verildi):** Sınıf başına en fazla yaklaşık $200/10 = 20$ örnek düşer. Bu kadar az örnekle yapılan deney anlamlı değildir; örnek sayısı artırılmalıdır.

**Soru 7** (derste sözlü, 02:38:24): Federe öğrenme karşılaştırmasında kaç istemci kullanıldı ve istemci sayısının etkisi incelenmeli midir?

> **Cevap (derste verildi):** Her veri kümesinden 5, toplam 20 istemci. Hocaya göre istemci sayısı arttıkça başarının düşmesi beklenir; düşüşün ne kadar olduğu ayrıca incelenmelidir.

## 9. Dersin Toparlaması

Bu derste altı makale sunumu yapıldı. Tıbbi görüntüleme tarafında 2B görüntülerden çok sınıflı diş segmentasyonu (Teeth-SEG), etiket azlığı ve veri gizliliği problemlerini birlikte ele alan federe kanıtsal aktif öğrenme (FEAL) ve sınırlı etiketli tıbbi veride yarı ve öz denetimli yöntemlerin gerçekçi karşılaştırması incelendi. Üretken modeller tarafında Stable Diffusion'ın çok nesneli istemlerdeki zayıflığını çapraz dikkat haritalarını segmentasyon maskeleriyle hizalayarak gideren TokenCompose ve warping kullanmadan, self-attention ile giysi dokusunu koruyan TPD anlatıldı. Son olarak alan çarpıklığı altında federe öğrenmeyi daha adil hâle getirmek için parametre güncelleme tutarlılığı ve momentum temelli ağırlıklandırma kullanan FedHEAL ele alındı.

Hocanın sorularında öne çıkan ortak tema, deneylerin anlamlı ve karşılaştırılabilir kurulmasıydı: aynı ölçütün kullanılması, yeterli örnek sayısı, sınıf karışıklık matrisi gibi ayrıntılı analizler ve istemci sayısı gibi parametrelerin etkisinin incelenmesi. Sağlık verisinde etiketleme maliyeti ve veri paylaşımı kısıtı, bu dersteki yöntemlerin çoğunun çıkış noktasıydı. Hoca sunulan CVPR konularının yüksek lisans ve doktora tezleri için yol gösterici olabileceğini belirterek dönemi kapattı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
