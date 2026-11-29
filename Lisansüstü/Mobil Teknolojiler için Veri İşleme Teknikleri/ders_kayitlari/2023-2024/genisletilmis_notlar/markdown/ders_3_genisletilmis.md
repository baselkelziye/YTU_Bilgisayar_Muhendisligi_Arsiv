# Ders 3 Genişletilmiş Notu: Öğrenci Sunumları: GAN, İnsan Aktivitesi Tanıma ve Sensör Tabanlı Sürekli Kimlik Doğrulama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Sunum 1: Üretici çekişmeli ağlar (GAN), uygulamaları ve zorlukları
- 3. Sunum 2: Akıllı telefon ve giyilebilir sensörlerle derin öğrenme tabanlı insan aktivitesi tanıma
- 4. Sunum 3a: Davranışsal biyometriyle sensör tabanlı sürekli kimlik doğrulama (tasarım, hareket ve yürüyüş)
- 5. Sunum 3b: Sürekli kimlik doğrulama (başarım ölçütleri, dokunma, ses ve çok modlu doğrulama)
- 6. Hocanın genel değerlendirmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu ders Zoom üzerinden öğrenci makale sunumlarıyla yapıldı. Her öğrenci ya da öğrenci grubu bir derleme (survey) makalesini yaklaşık 20 dakikada sundu. Her sunumdan sonra önce diğer öğrencilere soru hakkı verildi, sonra hoca kendi sorularını sordu ve sunumun içeriğiyle ilgili yorum yaptı. Üç konu işlendi: GAN'lar, derin öğrenmeyle insan aktivitesi tanıma ve akıllı telefonlarda davranışsal biyometriyle sürekli kimlik doğrulama. Son konuyu iki öğrenci aynı makale üzerinden bölüşerek sundu.

## 2. Sunum 1: Üretici çekişmeli ağlar (GAN), uygulamaları ve zorlukları

### 2.1 Neden üretici modeller?

Sunum, GAN'ların uygulamalarını ve zorluklarını ele alan bir derleme makalesine dayanıyordu. Derin sinir ağları birçok alanda büyük başarı elde etmiştir, ama denetimli makine öğrenmesi ve derin öğrenme modelleri karar verebilmek için büyük ve etiketli veri kümelerine ihtiyaç duyar. Tıbbi teşhis, hata tespiti gibi özel alanlarda etiketli veri bulmak ciddi bir sorundur. Bu durum araştırmacıları denetimsiz öğrenmeye yöneltir: model verinin yapısını öğrenmeye ve ondan yararlı bilgi çıkarmaya çalışır.

Slayttaki giriş maddeleri şunlardı (ekrandan, 00:15:00):

- Verinin yapısını öğrenip ona benzer veriler üretebilmek amaçlanmıştır.
- Generative modeller yüksek boyutlu olasılık dağılımlarıyla eğitilebilmektedir.
- Ayrıca reinforcement öğrenmede, semi-supervised öğrenmede vb. de kullanılabilirler.
- Genel olarak generative modeller şu üç prensipten herhangi biri üzerinde çalışır: inference approximation, maximum likelihood, Markov chains.

Üretici modeller hem denetimsiz öğrenmenin olanaklarını artırır hem de sentetik veri üretiminde çok başarılı sonuçlar verir. İlk kullanımları yapay görüntü üretmeye yönelikti: tıbbi görüntülemede hastalık teşhisi, görüntüye alt yazı ekleme, görüntüyü bulanıklaştırma ve bulanıklığı giderme, sentezleme. Sunan öğrenci, yapının yalnız görüntüyle sınırlı olmadığını vurguladı. Neyin üretileceği eğitim kümesine bağlıdır; eğitim kümesi ses ya da metin de olabilir. Yine de uygulamaların ağırlığı görüntü üzerindedir.

### 2.2 Temel yapı

En temel GAN şemasında gürültü (noise) verisi üreticiye (generator) girer, üretici bundan bir örnek üretir. Ayırt edici (discriminator) ise bu örneklerin gerçek mi sahte (fake) mi olduğunu ayırmaya çalışır.

> **Ek bilgi (derste anlatılmadı):** GAN'da üretici ile ayırt edici bir minimax oyunu oynar: ayırt edici gerçek ile üretilmiş örnekleri ayırma başarısını en büyüklemeye, üretici ise ayırt ediciyi yanıltmaya çalışır. Özgün formülasyon $\min_G \max_D \; \mathbb{E}_{x}[\log D(x)] + \mathbb{E}_{z}[\log(1 - D(G(z)))]$ biçimindedir.

### 2.3 GAN varyantları

Slaytta "Başlangıç" başlığı altında şu yapılar listelendi (ekrandan, 00:20:00): CGAN, 3DGAN, Age-GAN, DiscoGAN, SRGAN, StackGAN, CycleGAN.

- **CGAN (koşullu GAN):** Temel GAN yapısına koşul eklenir: üretime bir sınıf etiketi verilebilir. Örneğin birçok sınıftan oluşan büyük bir görüntü veri setinde yalnız penguen sınıfından bir görüntü üretilmesi istenebilir; bunun için etiket ya da gürültü belirtilerek üretim yapılır.
- **3DGAN:** İki boyutlu görüntülerin vektör uzaylarını birleştirerek üç boyutlu bir yapı oluşturmayı amaçlar.
- **Age-GAN:** Yaşlandırılmış yüz görüntüsü üretmek, yani bu konuda sentetik veri oluşturmak için geliştirilmiştir.
- **DiscoGAN:** Modele birbirine benzer olduğu belirtilen iki görüntü gösterilir. Sonra ilgisiz bir görüntü verildiğinde, ona karşılık gelen ve modele hiç gösterilmemiş bir görüntü üretir.
- **SRGAN:** Adını süper çözünürlükten (super resolution) alır. Düşük çözünürlüklü bir görüntüyü daha yüksek bir çözünürlüğe büyütmek (upscale) için kullanılır.
- **StackGAN:** Arka planda iki yapı çalışır: ilki görüntüyü düşük çözünürlükte üretir, ikincisi onu büyüterek yüksek çözünürlüğe taşır. Sunan öğrenci burada, Nvidia'nın gösterdiği ve kabataslak bir çizimi çok gerçekçi bir görüntüye dönüştüren bir yapıdan da söz etti.
- **CycleGAN:** Siyah-beyaz görüntüleri renkliye çevirmek ya da bir görüntüyü başka bir uzaya dönüştürmek için kullanılır.

> **Ders sonrası not:** Nvidia'nın kabataslak çizimi gerçekçi manzaraya dönüştüren aracı büyük olasılıkla GauGAN (SPADE) adlı yapıdır. StackGAN ise metinden görüntü üreten, düşük ve yüksek çözünürlüklü iki aşamadan oluşan bir yapıdır. Sunumda iki yapı aynı yerde anıldı.

Tarihsel gelişimde GAN'ın ilk olarak 2014'te ortaya çıktığı, ardından etikete özgü (label-specific) yapıların geldiği ve sunumdaki zaman çizelgesinin son yapılarından birinin SAGAN olduğu belirtildi. Deepfake de GAN mimarisiyle, görüntü üretilerek yapılır.

### 2.4 Uygulama alanları

**Klinik tanı.** Sunumun başında tıbbi alanda etiketli veri sorununa değinilmişti; GAN'lar bu alanda çok kullanılır. Tıbbi görüntülerdeki özelliklerin kaybolmaması için görüntülerin düzeltilmesinde ve gürültünün giderilmesinde, EKG sinyallerinde anomali tespitinde kullanılabilir (hangisinin yapılacağı eğitim verisine bağlıdır). Parmak damarı haritalama üzerine bir çalışmada damarların haritasını çıkarmanın zor olduğu, damar genişliği ve yapısının kişiden kişiye çok değiştiği, bu yüzden üretilen damar modellerinin gerçek damarlarla örtüştürülmeye çalışıldığı anlatıldı. Son örnek ultrason görüntü çözünürlüğünü artırmaktı: normal ultrason cihazları yüksek çözünürlüklüdür, ama özellikle kırsal bölgelerde kullanılan taşınabilir ultrason cihazlarının çözünürlüğü düşüktür ve yöntem bunun için uygulanır.

Slayttaki şekil iki parçadan oluşuyordu (ekrandan, 00:25:00):

- (a) CGAN mimarisi: Tek kanallı görüntü (1 channel images) Conv, ReLU, BN ve Deconv katmanlarından oluşan üretici modele (Generator model) girer. Üretilen görüntü $G(z, y)$ ("Generation") ile gerçek görüntü $x$ ("Ground-truth"), ayırt edici modele (Discriminator model) verilir; ayırt edici her girdiyi "Generation" ya da "Ground-truth" olarak sınıflandırır.
- (b) Şekil alt yazısına göre: (a) Gauss gürültüsüyle bozulmuş görüntü, (b) CGAN ile onarılmış görüntü, (c) bozulmamış son görüntü.

Sunan öğrenci, modelin başarısını değerlendirirken hem ayırt edicinin başarısını (hata oranını) hem de üreticinin başarısını birlikte, bir toplam olarak düşünmek gerektiğini söyledi; birinin doğru, diğerinin yanlış çalışması sonucu bambaşka bir noktaya götürür. Alt şekilde özgün görüntüye gürültü eklenmiş, CGAN modelinin bu gürültüyü düzeltmesi istenmiştir. Onarılmış görüntü (b) ile özgün görüntü (c) karşılaştırıldığında verinin büyük ölçüde temiz biçimde geri kazanıldığı görülür.

> **Ders sonrası not:** Sunumda bu görüntüler MR görüntüsü olarak anıldı. Slayttaki üst şekilde göğüs röntgeni, alt şekilde ise göğüs BT kesitine benzeyen görüntüler var; görüntüler büyük olasılıkla MR değil.

**İzinsiz giriş tespiti.** Web siteleri ya da ağlara izinsiz girişlere karşı saldırıları engellemek ve önlem üretmek için kullanılır. Bir çalışmada cross-site scripting (XSS) saldırısına karşı GAN ile Monte Carlo algoritması birleştirilerek saldırıyı önceden tahmin etmeye çalışan bir algoritma geliştirilmiştir.

**Görüntüden metne ve metinden görüntüye.** En popüler uygulamalardan biridir. Metin ve görsel dikkat (attention) birleştirilerek GAN mimarisiyle bir yapı kurulmuş ve verilen metne uygun görüntüler üretilebilmiştir. Sunumdaki örnekte, metinde tarif edilen bir kuş üretiliyordu; böyle bir kuş gerçekte hiç olmayabilir. <!-- BELİRSİZ: 00:26:12-00:26:45 arasında metinden görüntü üretiminde başarılı olan yapının ve "doğal attention" diye geçen mimarinin adı altyazıda bozuk. -->

**Yüz görüntüsü sentezi.** Görüntü işlemeyle uğraşanlar için çok değerli bir alandır. Görüntüler çok küçük ya da yüzler çok bulanık olabilir; bu durumda göz, ağız ya da mimik tespiti zorlaşır. Yüksek çözünürlüklü veri toplamak yerine, onu ve hatta farklı mimiklerle çeşitlemelerini üretebilen yapılar geliştirilmiştir. Verilen fotoğrafın eskizini oluşturmak da bu grupta yer alır. Örnekte üst satır özgün görüntüler, alt satır GAN'ın ürettiği görüntülerdi; üretilen görüntüler mimik bakımından farklılaşırken yakınlaştırıldığında daha yüksek çözünürlüklü görünüyordu.

Sunumda uygulama alanlarına göre yayın sayılarını gösteren bir grafik de verildi; en çok yayın klinik tanı alanındaydı (12 yayın). Diğer alanlar arasında bulanıklık giderme, doğal dil işleme, metinden metne dönüşüm, hata tespiti ve insan yüzünü canlandıran animasyon üretimi vardı.

### 2.5 Değerlendirme metrikleri

Slayttaki metrikler şunlardı (ekrandan, 00:30:00):

- 1-Nearest Neighbour Classifier (LOO)
- Inception Score (IS)
- Mode Score (MS)
- Frechet Inception Distance (FID)
- Maximum Mean Discrepancy (MMD)
- Multi-scale structural similarity for image quality (MS-SSIM)
- Wasserstein critic

Bu metriklerin hepsi aynı anda kullanılmaz; bazıları eksiktir, bazıları eskide kalmıştır. Inception Score için önce bir olasılık dağılımı oluşturulur, bu da önceden eğitilmiş bir Inception ağına verilerek bir skor elde edilir. Mode Score, Inception Score'un eksiklerini gidermek için ortaya çıkmıştır; sunumda bazı sınıflarda skorun "çakılabildiği" ve bunu çözmek için farklı yöntemler önerildiği söylendi. FID ve Wasserstein critic hem üretilen verinin gerçeğe uzaklığını hesaplar hem de bu çakılma durumuna karşı önlem sağlar. Sunan öğrenci, GAN'ların en büyük zorluklarından birinin bu olduğunu söyledi: yapı kurulduktan sonra değerlendirme metrikleriyle doğru sonuç üretildiğinden emin olmak gerekir; klasik mimarilerdeki aşırı öğrenme (overfitting) sorununa benzer bir rol oynar.

> **Ek bilgi (derste anlatılmadı):** Sunumda "mod çakılması" diye anılan durum literatürde mode collapse olarak bilinir: üretici, verinin tüm çeşitliliğini değil yalnız birkaç "mod"unu üretmeye başlar. Mode Score bir metriktir; mode collapse ise eğitimde ortaya çıkan bir sorundur ve Mode Score gibi metrikler bu sorunu yakalamak için kullanılır. FID, gerçek ve üretilmiş görüntülerin Inception öznitelik dağılımlarının ortalama ve kovaryansları arasındaki Fréchet uzaklığıdır; düşük değer daha iyidir.

### 2.6 Veri setleri tablosu

Derlemedeki bir tabloda görevler, uygulamalar ve kullanılan veri setleri eşleştirilmişti (ekrandan, 00:35:00). Seçilmiş satırlar:

| Görev | Uygulamalar | Veri setleri |
|---|---|---|
| Image dehazing | Trafik izleme, güvenlik izleme | RESIDE, O-Haze |
| Face photo - sketch synthesis | Dijital eğlence, kolluk | CUFS, CUFSF |
| Person re-identification | Gözetim sistemleri | VIPeR, CUHK03, Market-1501 |
| Text generation | Diyalog sistemleri, makine çevirisi, şiir yazma, bot uygulamaları | COCO, Chinese poetry |
| Video prediction | Otonom sürüş, robotik planlama, nesne takibi | Moving MNIST, BAIR, KTH, UCF101 |
| Semantic segmentation | Otonom sürüş, tıbbi teşhis, robotik sistemler | PASCAL VOC 2012, CamVid, CelebA |
| Fault diagnosis | Endüstriyel makine izleme, risk analizi, klinik teşhis | Induction motor signal vibration |
| ECG analysis | Kardiyovasküler hastalıklar | MIT-BIH Database |

Sunan öğrenci, bir alanda çalışmak isteyenlerin buradaki veri setini alıp aynı çalışmayı deneyebileceğini ya da farklı bir veri setiyle kendi uygulamasını yapabileceğini söyledi (örneğin robotik planlama için BAIR veri seti).

### 2.7 Soru-cevap ve hocanın yorumları

**Soru (hoca):** Okuduğun makalede ya da araştırmanda, GAN'ları farklı alanlara uygulamanın dışında araştırmacıların uğraştığı bir problem gördün mü? Örneğin Mode Score ile ilgili sorunlar önemli problemlerden biridir. Uygulama dışında iyileştirilmeye çalışılan bir problem söyleyebilir misin?

**Cevap:** Araştırmacılar farklı yapıları birleştirmeye çalışıyor, örneğin GAN mimarisine bir CNN ağı eklemek. Ama çıktılar birbiriyle uyuşmuyor; tekrar tekrar düzenleme gerekiyor. Bu hem hesaplama yükü yaratıyor hem de modelin karmaşıklığını artırıyor. Birleştirmede optimizasyon problemleri yaşanıyor.

Hoca bunu şöyle özetledi: GAN'ın uygulandığı alana uyarlanması en önemli problem gibi görünüyor; araştırmaların çoğu GAN'ı daha önce uygulanmamış bir alana uygulayıp o alandaki veri artırma ya da yetersiz veri sorununu çözmeye yöneliyor. Sunan öğrenci de iyileştirilen her yapının yeni bir adla, hazır bir ürün gibi yayımlandığını ekledi; örneğin CGAN temel yapıya bir etiketleme mekanizması eklemişti. Birleştirme aşamaları zor olduğu için araştırmacılar hazır modeli doğrudan yayımlıyor.

Hoca sunumla ilgili iki içerik yorumu yaptı. Birincisi, sunum çok fazla yazıdan oluşuyordu ve makaleye fazla bağlı kalmıştı. İkincisi, bir sonuç bölümü bekliyordu: genelde neler eksik, neler yapılabilir, geleceğe yönelik ya da yapılanları yorumlayan bir kısım.

> **Hocanın vurgusu:** Bir derleme sunumunda yalnız bilgi aktarmak yetmez; sonunda bir bağlam ve çıkarım kurulmalı, neyin eksik olduğu ve neler yapılabileceği yorumlanmalıdır.

## 3. Sunum 2: Akıllı telefon ve giyilebilir sensörlerle derin öğrenme tabanlı insan aktivitesi tanıma

### 3.1 HAR nedir?

Akıllı telefon ve giyilebilir sensörlerle insan aktivitelerini tanıma son yıllarda büyük ilgi görmüş, derin öğrenmenin gelişmesiyle de kolaylaşmıştır. Slayttaki tanım (ekrandan, 00:40:00): İnsan Aktivitesi Tanıma (HAR), video, ses ve sensör verileri gibi çeşitli kaynaklardan insan aktivitelerini doğru bir şekilde tanıyabilen ve sınıflandırabilen algoritmaların ve sistemlerin geliştirilmesine odaklanan bir çalışma alanıdır.

Kullanılan sensörler ikiye ayrılır:

- **Fiziksel sensörler:** IMU, GPS, mikrofon, kamera.
- **Fizyolojik sensörler:** ECG, EMG.

Uygulama alanları genelde sağlık, spor ve yaşam ile insan-bilgisayar etkileşimidir (human-computer interface). Sunan öğrencinin ilginç bulduğu bir örnek, oyun oynarken göz hareketlerini izleyerek oyunun kontrol edilmesini sağlayan bir sistemdi. Kullanılan derin öğrenme yaklaşımlarından en yaygınları CNN, RNN ve hibrit yaklaşımlardır; LSTM de çok kullanılır. Tasarımdaki en büyük zorluk veri toplamadır; bunu modelleme ve en sonda dağıtım (deployment) izler.

### 3.2 Uygulama alanları

- **Sağlık:** Hasta hareketlerini izleme ve tedavi süreçlerini iyileştirme, fizik tedavi ve rehabilitasyon takibi.
- **Spor ve performans izleme:** Sporcuların antrenman performansını analiz etme, egzersiz etkinliğini değerlendirme.
- **Güvenlik:** Kamera ve sensörlerle belirli aktiviteleri tanıma, örneğin hırsızlık ya da tehlikeli durum tespiti.
- **Endüstriyel uygulamalar:** İşçi performansını ve güvenliğini izleme, tehlikeli koşulları tespit edip önlem alma.
- **Ortam destekli yaşam (ambient assisted living):** Yaşlı bakımı ve engelli bireylerin takibinde düşme tespiti, acil durum algılama.
- **Akıllı ev:** Ev otomasyonu, örneğin koridordan geçerken yanan ve boşa yanmayan aydınlatma, ısıtma, evdeki kişilerin günlük aktivitelerini izleme.
- **Ulaşım:** Sürücü davranışlarını izleme, trafik güvenliği, toplu taşımada yolcu durumunu izleme.
- **Eğitim ve araştırma:** Öğrenci katılımı ve öğrenme süreçlerini değerlendirme, psikolojik araştırmalarda davranış inceleme.

### 3.3 Tasarım zorlukları

Slayttaki şemaya göre HAR'ın arkasındaki zorlaştırıcı etkenler şunlardır (ekrandan, 00:45:00):

- Number of activities (aktivite sayısı)
- Type of activities (aktivite türü)
- Similar postures (benzer duruşlar)
- Complex sub-activities (karmaşık alt aktiviteler)
- Data collection environment (veri toplama ortamı)

Bir HAR sistemi tasarlarken önce kaç aktivitenin tanınacağına, sonra aktivitelerin türüne karar verilir. Aynı slayttaki ikinci şema aktivite türlerini şöyle ayırıyordu:

| Tür | Örnekler |
|---|---|
| Statik aktiviteler | Standing, sitting, sleeping |
| Dinamik aktiviteler | Running, walking |
| Duruş geçişli aktiviteler: statikten statiğe | Sitting to standing |
| Duruş geçişli aktiviteler: statikten dinamiğe | Sitting to walking |
| Duruş geçişli aktiviteler: dinamikten statiğe | Walking to standing |
| Duruş geçişli aktiviteler: dinamikten dinamiğe | Walking to running |

Bir aktivite seçilip veri toplanmaya başlandığında, tespit sırasında karışmaması için ona benzeyen duruşlar da belirlenmelidir. Aktivitenin alt aktiviteleri düşünülmelidir. Veri toplama ortamı da önemlidir: incelenen çalışmalarda veri çoğunlukla laboratuvarda toplanmıştır; açık ortamda araştırmaya ihtiyaç vardır.

### 3.4 Veri toplama ve ön işleme

Veri toplama aşamasında önce aktivite seçilir, sonra sensör seçimi yapılır: tek sensör mü birden çok sensör mü kullanılacağı ve sensörlerin vücudun hangi bölgelerine yerleştirileceği önemlidir. Ardından veri toplama ve etiketleme gelir. Toplanan veri bir ön işleme aşamasından geçer:

- **Veri temizleme:** İlgisiz ya da gürültülü verilerin çıkarılması ve verideki hataların düzeltilmesi. Amaç, derin öğrenme modelini doğru ve güvenilir veriyle eğitmektir.
- **Öznitelik çıkarma:** Yapılacak işle en ilgili özniteliklerin seçilmesi. Bu hem veri boyutunu azaltır hem de modelin başarımını artırır. Zaman alanı analizinde sensör verisinin genliği, varyansı ve zaman içindeki dağılımı; frekans alanı analizinde frekans, spektral yoğunluk ve spektral güç yoğunluğu kullanılır.
- **Normalleştirme:** Verilerin standart bir aralığa ölçeklenmesi. Böylece tüm öznitelikler aynı ölçekte olur ve hiçbir öznitelik eğitime baskın çıkmaz.

Sunumda HAR veri setlerini karşılaştıran bir tablo da gösterildi: hangi sensör verilerinin kullanıldığı, kaç aktivitenin tanındığı ve sensörlerin vücutta nereye yerleştirildiği. Hoca daha sonra bu tablolarda 50 Hz, 100 Hz gibi örnekleme frekanslarının da verildiğine dikkat çekti.

### 3.5 Derin öğrenme modelleri ve değerlendirme

Derin öğrenme teknikleri, yapay sinir ağlarıyla sensör verisinden öznitelikleri kendileri öğrenip çıkararak aktiviteleri sınıflandırır. Sunumda en çok kullanılan üç model ele alındı:

- **CNN:** Sensör verisinin uzamsal ve zamansal özniteliklerini dikkate alır. Yürüme, koşma, bisiklete binme gibi aktiviteleri sınıflandırmada yüksek doğruluğa ulaşmıştır.
- **RNN:** Yalnız zamansal öznitelikleri dikkate alır. Diş fırçalama, yemek pişirme gibi hareketleri tanımada daha çok kullanılmıştır.
- **LSTM:** Sensör verisindeki uzun vadeli bağımlılıkları dikkate alır. Spor yapma, dans etme gibi uzun hareket dizilerinden oluşan aktivitelerde yüksek doğruluk elde etmiştir.

Modeller doğruluk (accuracy), kesinlik (precision), duyarlılık (recall) ve F1 skoru ile karşılaştırılır. Sunumdaki örnekte UCI HAR veri setinde en yüksek doğruluk bir CNN-BiLSTM modeline aitti; ikinci örnek PAMAP2 veri setiydi. <!-- BELİRSİZ: Sunumdaki karşılaştırma tablolarının değerleri kareye girmedi; doğruluk oranları nota alınmadı. -->

### 3.6 Gelecekteki çalışmalar

Slayttaki iki madde şunlardı (ekrandan, 00:50:00):

- **Açık hava aktiviteleri:** Aktiviteler denekler tarafından çoğunlukla kontrollü ve laboratuvar ortamlarında gerçekleştirilir. Açık hava etkinlikleri kontrollü ortamdan farklı olabileceği için gerçek zamanlı uygulama bir zorluktur.
- **Sınıf dengesizliği:** Kaza, denetimsiz düşme gibi acil ve beklenmedik olaylar seyrek görülür ve deneklere yaptırılması zordur. Bu olaylar için veri seti açığı vardır.

### 3.7 Soru-cevap ve hocanın yorumları

**Soru (bir öğrenci):** Araştırma boyunca bu alanda transfer öğrenmeyle yapılmış çalışmalara rastladınız mı?

**Cevap:** Rastlandı, ama ayrıntısına girilmedi.

**Soru (hoca):** UCI veri setinde kaç hareket vardı ve bunlar nelerdi?

**Cevap:** 6 hareket tanınmaya çalışılıyordu ve 6'sında da başarılı olunmuştu. Hareketlerin adları hatırlanmadı. Yalnız telefon kullanılıyor, ivmeölçer ve jiroskopla tanıma yapılıyordu.

**Soru (hoca):** Basit hareketleri algılamada başarı oranı daha yüksektir. Derleme karmaşık hareketler konusunda bir şey söylüyor muydu? Sunumda spor, dans, bulaşık yıkama, diş fırçalama gibi aktivitelerden söz edildi; bunlarla ilgili daha derin yorumlar var mıydı?

**Cevap:** Vardı, ama konu bir derleme olduğu için ayrıntıya girilmedi.

Hoca, sunumun konuya bir giriş niteliği taşıdığını, hiç bilmeyen birine neler yapıldığı, neler kullanıldığı ve hangi parametrelere dikkat etmek gerektiği konusunda fikir verdiğini söyledi. Eksik olarak yorumlamayı gördü: tablolarda 50 Hz, 100 Hz gibi frekans değerleri ve kullanılan cihazlar vardı; başarıyı etkileyen etkenlerin neler olduğu yorumlanmalıydı.

> **Hocanın vurgusu:** Tablodaki değerleri (örnekleme frekansı, cihaz, sensör yerleşimi) yalnız göstermek yetmez; bunların başarıyı nasıl etkilediği yorumlanmalı ve çevredeki başka çalışmalara da bakılmalıdır.

## 4. Sunum 3a: Davranışsal biyometriyle sensör tabanlı sürekli kimlik doğrulama (tasarım, hareket ve yürüyüş)

Üçüncü konu "Sensor-based Continuous Authentication of Smartphones' Users Using Behavioral Biometrics: A Contemporary Survey" adlı derleme makalesiydi (ekrandan, 01:15:00). Fikir, kişinin cep telefonunu kullanma davranışını bir biyometri olarak kullanıp onu sürekli doğrulamaktır. İlk sunucu giriş, sürekli kimlik doğrulama tasarımı, hareket tabanlı ve yürüyüş tabanlı doğrulama bölümlerini anlattı.

### 4.1 Giriş ve motivasyon

Depolama ve hesaplama kaynaklarının gelişmesiyle telefonlarda tutulan bilginin değeri artmıştır. Bulut ve uç (edge) hesaplama servislerinin erişilebilir olması, mobil cihazlardaki veri akışını daha önemli hale getirmiştir. Kişinin davranış örüntülerinin onu doğrulamak için kullanılabileceğinin anlaşılmasıyla birlikte, bu üç etkenin birleşimi sürekli kimlik doğrulamayı kayda değer bir konu yapmıştır.

Makale klasik (conventional) ve biyometrik yaklaşımları şöyle karşılaştırır (ekrandan, 01:15:00):

| | Klasik yaklaşımlar | Biyometrik yaklaşım |
|---|---|---|
| Tür | Bilgi tabanlı (knowledge-based) | Fizyolojik biyometri tabanlı |
| Dayanak | Kullanıcının bildiği şey: sayısal parola, PIN, grafik dizi, resim hareketi | Fizyolojik biyometri: yüz, parmak izi, göz çevresi (periocular), iris |
| Artılar | Basitlik, uygulama kolaylığı, kullanıcı kabulü | Daha yüksek doğruluk, daha kullanışlı doğrulama süreci, daha yüksek kullanıcı kabulü |
| Eksiler | Sık sık yeniden girme zahmeti, saldırılar (shoulder surfing, smudge attack), karmaşık kombinasyonları ezberleme, tüm uygulamalar için eşit güvenlik gereksinimi varsayımı | Kullanıcının süreci bilmesi gerekir |

Omuz üstünden izleme (shoulder surfing), birinin arkadan geçerken kullanıcının ekranda ne yaptığını görmesidir. Smudge saldırısı, ekrandaki parmak izlerinden desenin ya da parolanın çıkarılmasına dayanır. Bilgi tabanlı yaklaşımın bir başka zayıflığı, önem düzeyi farklı tüm uygulamaların tek bir parolayla korunmasıdır: parola bir kez ele geçirilince farklı önem düzeyindeki bütün uygulamalara erişilir. Fizyolojik biyometrinin eksisi, kullanıcının parmağını dayaması ya da gözünü cihaza yöneltmesi gerektiğini bilmesidir.

Davranışsal biyometrinin gerekçesi şudur: iki klasik yaklaşım da kullanıcıyı doğrulayabilir, ama süreklilik ve şeffaflık açısından eksiktir. Süreklilik, kişinin sürekli doğrulanmasıdır; şeffaflık (transparency) ise doğrulamanın kullanıcı fark etmeden, arka planda yapılmasıdır. Davranışsal biyometriye örnekler: tuş vuruşu dinamiği (keystroke dynamics), dokunma biçimi, kol hareketleri, ses. Bu yaklaşım etkili bir doğrulama sisteminin gereksinimlerini daha yüksek ölçüde karşılar ve kişi ortamda yokken cihaza erişilmesini zorlaştırır.

Makalenin katkısı: yaklaşık 140 makale incelenmiş, alt başlıklar (hareket, yürüyüş, tuş vuruşu, dokunma, ses gibi) altında gruplanmış ve tablolarla özetlenmiştir; yöntemlerin açık noktaları belirlenmiş ve ileriye yönelik öneriler sunulmuştur. İlgili diğer derlemeler tek bir modaliteye odaklananlar ve çok modlu doğrulamayı ele alanlar olarak ikiye ayrılır.

### 4.2 Sürekli kimlik doğrulama tasarımı

Makale sürekli doğrulamada davranışsal ve çok modlu biyometrileri ele alır. Fizyolojik biyometrilerin bu sınıflandırmada yer almamasının nedeni, onlarda süreklilik olmamasıdır.

Slayttaki genel akış şemasında (ekrandan, 01:20:00) veri edinme (davranışsal biyometri, fizyolojik biyometri, kullanıcı profili ölçütleri, çok modlu biyometri) iki kola ayrılır:

```text
Kullanıcı kaydı (User Enrollment):
  Veri edinme -> Öznitelik çıkarma -> Seçilmiş ya da birleştirilmiş öznitelikler
  -> Kullanıcı kayıt profili (yerel depo, bulut servisi ya da yerel sistemde saklanır)

Kullanıcı doğrulama (User Verification):
  Veri edinme -> Öznitelik çıkarma -> Doğrulama algoritması (kayıt profiliyle)
  -> Kullanıcı onayı (gerçek kullanıcı / sahte kullanıcı) -> veri edinmeye geri dönüş
```

Aynı slayttaki tablo iki aşamanın alt türlerini şöyle özetliyordu:

| | Şablon tabanlı kayıt | Model tabanlı kayıt |
|---|---|---|
| İşleyiş | Kullanıcı, ileride karşılaştırmak için şablon oluşturacak birkaç örnek verir | Doğrulama modeli, girdinin gerçek kullanıcıya ait olup olmadığına karar verir |
| Başarım | Nitelikli şablon = daha iyi başarım | Nitelikli öznitelikler = daha iyi başarım |
| Süreç | Şablon oluşturulduktan sonra kullanıcı, benzerlik eşiğini geçince benzerlik tabanlı bir teknikle doğrulanır | Veri toplanır, ön işlenir, öznitelik çıkarma ve seçmeden geçer, modellenir |
| Kaygılar | Güvenlik ve gizlilik | Veri boyutu, eğitim süresi, model boyutu, saldırılara dayanıklılık |

İlk sunucu şablon tabanlı kaydı, eski telefonlarda parmak izi tanımlanırken ekrandaki şeklin parça parça doldurulmasına benzetti: bir şablon vardır, eksik kalırsa süreç baştan başlar. Şablon tabanlı yöntemde yeni bir oturum açılmak istendiğinde toplanan verilerle yeni veri bir benzerlik fonksiyonuna sokulur, sonuç bir eşiğin üstündeyse kullanıcı doğrulanır. Model tabanlı yöntemde şablon yoktur; bir makine öğrenmesi modeli vardır ve modelin ürettiği olasılığa göre kişinin gerçek kullanıcı olup olmadığına karar verilir.

Doğrulama da ikiye ayrılır:

- **Giriş anında (at the point of entry):** İlk temas anındaki doğrulama. Genelde benzerlik tabanlı teknikler kullanılır.
- **Oturum boyunca sürekli (continuously through the usage session):** Olasılık tabanlı teknikler kullanılır. Doğrulamanın sıklığı dikkatle seçilmelidir.

Slayttaki sıklık formülü (ekrandan, 01:20:00):

$$f_{req} = \frac{1}{t_o}, \qquad t_o = t_d + t_p + t_c$$

İkinci sunucu bu üç süreyi veri toplama, veriyi işleme ve sınıflandırma süreleri olarak açıkladı. Çok yüksek sıklıkta doğrulama yapmak ayrı bir sorun, çok düşük sıklıkta yapmak başka bir sorun doğurur. Modelin genelleme yeteneği burada da önemlidir.

### 4.3 Davranışsal biyometri ve akıllı telefon yetenekleri

Yazarlara göre eskiden uygulamalara girişte doğrulamaya gerek yoktu, çünkü uygulamalar gelişmiş değildi ve gizli bilgi tutmuyordu. Uygulamaların içeriği zenginleştikçe erişimin sınırlanması gerekmiş, cihazın donanım ve yazılım özellikleriyle biyometrik özellikler bir araya gelmiştir. Slayttaki tablo (ekrandan, 01:25:00):

| Başlık | Durum | Öneri / açık nokta |
|---|---|---|
| İşletim sistemiyle ilgili geliştirme araçları | İncelenen sistemlerin çoğu, çeşitli geliştirme araçlarına erişim kolaylığı nedeniyle Android tabanlı platformlarda gerçekleştirilmiştir | Çalışan işletim sisteminin davranışsal biyometrinin elde edilmesi ve analizine etkisini incelemek, çalışmanın kapsamı dışında kalan ilginç bir gelecek yönüdür |
| Makine öğrenmesi tabanlı doğrulama | Akıllı telefonların hesaplama ve bellek gücü model çıkarımına (inference) izin verir | Kayıt aşaması zorlayıcı olabilir ve sunucu tarafında eğitim gerektirebilir; verimli bir uygulama donanımdan ve yazılımdan bağımsız çalışmayı hesaba katmalıdır |
| Hazır (built-in) yöntemler | Çoğunlukla giriş anı düzeyindedir; sürekli örtük doğrulama hâlâ gelişmektedir (örneğin Avrupa Birliği'nde FAR = %0,01 standardı) | Mevcut yöntemleri bu standart düzeyine çıkarmak |

> **Ders sonrası not:** Sunumda bu değer sözlü olarak "%001" diye okundu; slayttaki değer %0,01'dir.

### 4.4 Hareket tabanlı doğrulama

Hareket tabanlı doğrulama havaya yazılan imzalar, el sallama, serbest biçimli hareketler ve telefonu alma (picking-up) hareketi gibi davranışları kapsar. Slayttaki maddeler (ekrandan, 01:30:00):

- **Önceki yöntem, havaya yazılan imzalar:** Giriş anı doğrulaması olarak çalışır; gizli, şeffaf ya da sürekli doğrulama sunamaz. Havaya imza atıldığı için çevredekiler görebilir.
- **Akıllı telefonla hareket tabanlı imza:** Omuz üstünden izlemeyi önler. Ama kullanıcı girdisi ve katılımı gerektirir (doğrulama gerektiğinde), sürekli ve şeffaf doğrulama sunamaz ve kullanıcının kullandığı imzayı ezberlemesi gerekir.
- **Açık sorunlar:** Güç tüketimi; hesaplama ve bellek yükü; saldırılar (havaya yazılan imza ve hareketleri gözleyip yeniden üretme, sensör tabanlı yan kanal çıkarım saldırıları).

Slayttaki Tablo II, hareket tabanlı kullanıcı doğrulamaya ilişkin çalışmaları modaliteleri, sensörleri, yöntemleri, kullanıcı sayıları ve başarımlarıyla özetliyordu. Okunabilen seçilmiş satırlar:

| Modalite | Sensörler | Yöntem | Kullanıcı | EER | FAR | FRR | Doğruluk | Doğrulama süresi |
|---|---|---|---|---|---|---|---|---|
| Motion gesture | Ac | SVM | 8 | – | %3,67 | – | %92,83 | – |
| Motion & keystroke | Ac, Gy, Pr | SVM | 100 | %1,25 | var | var | %99,13 | – |
| Shaking motion | Ac, Gy | DTW-LSTM | 150 | – | %0,1 | – | %96,87 | – |
| Free motion | Ac, Gy | SVM | 100 | %8,33 | – | – | – | 5 s |
| Free motion | Ac, Gy, Ma | LSTM | 84 | %0,09 | %0,96 | %8,08 | %97,52 | 0,5 s |
| Eye movement | Ca | SVM | 20 | %10,61 | var | var | %88,73 | 10 s |
| Eye movement | Ca | SRC | 30 | %6,9 | var | var | %93,1 | 130 s |

Kısaltmalar (tablo altından): Ac ivmeölçer, Gy jiroskop, Ma manyetometre, Pr basınç, Ca kamera, SVM destek vektör makinesi, DTW dinamik zaman bükme, LSTM uzun kısa süreli bellek, SRC seyrek temsil sınıflandırması. "–" değerin verilmediğini, "var" ölçütün çalışmada kullanıldığını ama değerin bu tabloya sayı olarak yazılmadığını gösterir.

İlk sunucu, doğruluk değerlerinin %97 ile %99 arasında gezinmesine rağmen hâlâ eksiklikler bulunduğunu belirtti. Sensör tabanlı yan kanal saldırısını, saldırganın sensörün iletişim kanalından sızarak bilgi elde etmesi olarak açıkladı.

### 4.5 Yürüyüş (gait) tabanlı doğrulama

Yürüyüş tabanlı doğrulamada önceleri çoğunlukla bilgisayarla görme yaklaşımı (kamera ve sensör birlikte) kullanılmış, sonra yalnız sensörlere geçilmiştir. Yalnız sensör kullanılsa bile hem yerde hem kişide sensör gerektiren, birden çok noktaya dayanan düzenekler vardır. Doğruluk bazı çalışmalarda düşük, bazılarında yüksektir; EER değerleri ise oldukça yüksektir ve düşürülmesi önerilir.

Genel yaklaşım şu adımlardan oluşur:

- Verinin elde edilmesi ve ön işlenmesi.
- Yürüme hareketinin tespiti: yürüme döngüsünü (cycle) bularak ya da makine öğrenmesiyle.
- Analiz: zaman aralıkları, frekanslar ya da ikisi birlikte.

Açık noktalar: kamera kaldırılmış olsa da görsel bilgi gerekebilir; sensörün konumuna göre okunan değer değişir; kullanıcı yürürken doğrulanabilir ama dururken doğrulanamaz (alternatiflere uyum sorunu); modeli eğitirken kullanılan yürüyüş verisi ile doğrulama anındaki yürüyüş biçimi farklı olabildiği için doğruluk düşer (kullanılabilirlik sorunu). Yürüyüş tabanlı doğrulamanın tek başına yeterince güçlü olmadığı belirtildi.

### 4.6 Soru-cevap

**Soru (hoca):** Sürekli doğrulama için biyometrik özellikleri kullanabildiğimizi söylüyoruz. Makalede telefonun elde tutuluşu ya da yazı karakteriyle ilgili bir şey var mı? Kişiyi tanırken telefonun nasıl tutulduğu ve hangi sensörlerden veri alındığına dair bir bilgi var mı? Ne kadar frekansta veri toplandığı, hangi sensör kullanılırsa başarının arttığı gibi yorumlar yapılmış mı?

**Cevap:** Jiroskop ve ivmeölçer kullanıldığı belirtiliyor. Ama hangi sensörün başarıyı artırdığına dair yazılı bir başarı ifadesi görülmedi.

**Soru (hoca):** Sunumda adı geçen, bilinen ama çok aşina olunmayan üç metriğin neyi ölçtüğünü neden vermedin?

**Cevap:** Equal Error Rate (EER), iki hata oranının birbirine ne kadar yakın olduğunu ifade eder.

## 5. Sunum 3b: Sürekli kimlik doğrulama (başarım ölçütleri, dokunma, ses ve çok modlu doğrulama)

İkinci sunucu aynı makaleye kendi araştırmasından eklemeler yaparak devam etti.

### 5.1 Geleneksel yöntemlerin zayıflıkları ve sürekli doğrulamanın tanımı

Kimlik doğrulama üç temel kategoride ele alındı: bilgi tabanlı (parola girilir), fizyolojik (göz, yüz, parmak izi taranır) ve sürekli doğrulama tabanlı. Sürekli doğrulama, geleneksel yöntemlerin açıklarını kapatmak için ortaya çıkmıştır. Slayttaki maddeler (ekrandan, 01:40:00):

| Bilgi tabanlı | Fizyolojik tabanlı |
|---|---|
| Hatırlanabilirlik ve hatırlamaya dayalı doğrulama sorunları | Çoğunlukla donanıma bağımlı |
| Kullanılabilirlik ile güvenliği dengelemede zorluk | Sahte kullanıcı saldırıları ve siber suç sorunları hâlâ var |
| Giriş anından sonra denetim yok | Biyometrik yakalama sürecini bilme gerekliliği |
| | Giriş anından sonra denetim yok |

Donanıma bağımlılık, örneğin parmak izinin ya da yüzün tanınmasının donanımın hassasiyetine göre uzun sürebilmesidir. Asıl nokta, iki yöntemde de giriş anından (point of entry) sonra bir denetim mekanizmasının olmamasıdır. Sürekli doğrulama buradan doğar: kullanıcı doğrulandıktan sonra sistem onu tekrar tekrar doğrulamaya, gerçekten o kişi mi yoksa sahte bir kullanıcı mı olduğunu anlamaya çalışır.

Literatürde sürekli doğrulama biyometri tabanlı, davranış tabanlı ya da bağlam (context) tabanlı olarak sağlanabilir. Sistem kullanıcıyı bu bilgilere dayanarak sürekli tanımaya, tanıdıktan sonra sistemde tutmaya, başka biriyse bu anomaliyi tespit etmeye çalışır. Amaç hem güvenliği hem kullanılabilirliği öne çıkarmaktır. Sunucuya göre sürekli doğrulama bugün daha çok bilgi tabanlı ya da fizyolojik doğrulamaya ek, destekleyici bir süreç olarak kullanılıyor. Literatürde transparent, implicit ya da non-intrusive (kullanıcının müdahalesi olmadan) doğrulama adlarıyla da geçer.

### 5.2 Kayıt ve doğrulama aşamaları

Kayıt (enroll) aşamasında önce bir veri akışı gerekir: herhangi bir sensörden gelen davranışsal veri alınır, işlenir, öznitelikler çıkarılır ve bir şablon üretilip saklanır. Kayıt, şablon tabanlı ya da model tabanlı yapılır. Kayıttan sonra kullanıcının sürekli doğrulanması gerekir (user verification). Doğrulama sonunda bir karar verilmelidir: kullanıcı ya gerçek kullanıcıdır (legitimate user) ya da sahte kimlikle erişmeye çalışan biridir (impostor).

Model tabanlı kayıtta en önemli zorluklar şunlardır: ne kadar veri toplanacağı, model ne kadar sürede eğitilebileceği, modelin boyutu ve sistemin dış saldırılara ne kadar açık olduğu.

Doğrulama türleri slaytta şöyle verildi (ekrandan, 01:45:00):

- **Benzerlik tabanlı:** Girdi verisinin belirli bir kullanıcı için saklanan şablona benzerliğini ölçer. Benzerlik önceden belirlenmiş bir eşiğin üstündeyse biyometrik veri doğrulanır. Eşiğin üstü gerçek kullanıcıyla (genuine / legitimate), altı sahte kullanıcıyla (impostor) eşleştirilir.
- **Olasılık tabanlı:** Model tabanlı kayıtta kullanılır; doğrulama modeli, girdi verisine göre geçerli bir kullanıcıya erişim izni verme olasılığını değerlendirir. Süreç şablon tabanlı algoritmalara benzer, ama karar için önceden eğitilmiş (pre-trained) bir model kullanılır.

Sunucuya göre bugün olasılık tabanlı yaklaşım daha popülerdir. Doğrulama süresi de önemli bir parametredir: çok kısa ya da çok uzun olabilir; çok uzun sürerse kullanıcı sıkılır. Makale bu dengeyi korumak için doğrulama süresini veri toplama, veri işleme ve sınıflandırma sürelerinin toplamı olarak ele alır; bu süre azaldıkça doğrulama sıklığı artar, uzadıkça azalır (bkz. 4.2'deki formül).

### 5.3 Başarım ölçütleri

Sürekli doğrulama sistemi kullanıcıyı sürekli gerçek ya da sahte olarak etiketlediği için başarımının ölçülmesi gerekir:

- **FAR (false accept rate):** Sahte kimlikli bir kişinin sisteme kabul edilme oranı.
- **FRR (false reject rate):** Gerçek kullanıcının sistem tarafından yanlışlıkla reddedilme oranı.
- **EER (equal error rate):** FAR ile FRR'nin birbirine eşit olduğu noktadaki hata oranı.

Sürekli doğrulama sonuçta bir sınıflandırma yapar; bu yüzden sahte kullanıcıyı ne kadar doğru reddettiğini ve gerçek kullanıcıyı ne kadar doğru kabul ettiğini gösteren duyarlılık, özgüllük ve doğruluk gibi sınıflandırma ölçütleri de kullanılır.

> **Ek bilgi (derste anlatılmadı):** Karar eşiği yükseltildikçe FAR düşer, FRR artar; eşik düşürüldükçe tersi olur. EER, iki eğrinin kesiştiği eşikteki ortak hata oranıdır; tek bir sayıyla sistemleri karşılaştırmayı sağlar ve düşük EER daha iyi bir sistemi gösterir.

### 5.4 Dokunma hareketi tabanlı doğrulama

Sunucu modaliteleri dokunma hareketi tabanlı, ses tabanlı ve çok modlu olmak üzere üç başlıkta ele aldı. Slayttaki dokunma hareketi maddeleri (ekrandan, 01:50:00):

- Kullanıcının dokunmatik ekran gibi dokunmaya duyarlı bir yüzeyle dokunma, kaydırma, iki parmakla yakınlaştırma ya da döndürme gibi etkileşimlerine dayanır.
- Kullanışlı ve düşük maliyetlidir.
- Tuş vuruşu dinamiğinden farkı girdi türüdür.
- Öznitelikler: swipes, flicks, slides, handwriting.
- Dokunma hareketi öznitelikleri k-en yakın komşu (k-NN) sınıflandırıcısıyla %99 doğruluk ve en düşük %0,03 EER ile doğrulama sağlamıştır.
- Akıllı telefon işletim sistemleri dokunma hareketlerinden ivmeölçer okumaları, basınç, yerçekimi, hız ve zamana bağlı ölçümler gibi çok sayıda öznitelik üretir.
- Antal ve arkadaşları kaydırma öznitelik uzayını dokunma süresi, yörünge uzunluğu, ivme, ortalama hız, basınç, dokunma alanı ve yerçekimi okumalarıyla genişletmiştir.
- 40 kullanıcının verisiyle birden çok sınıflandırıcı denenmiş, Random Forest %0,004 EER göstermiştir. Cihazın hareketi ve konumu kullanıcıları ayırt etmede çok önemlidir.

Sunucu ayrıca şunları anlattı: en sık kullanılan model Random Forest'tır. Bir çalışmada dokunma hareketinden kullanıcının cinsiyeti de tahmin edilmeye çalışılmış; kaydırma yönü özniteliği kullanılarak yaklaşık %70 düzeyinde bir doğrulama kurulabildiği ve cinsiyetin de tahmin edilebildiği bildirilmiştir. Dokunma tabanlı sistemlerde uygulama bağımlılığı öne çıkar: davranış uygulama kullanılırken alınır, bu yüzden bağlam farkındalığı (context-aware) önemlidir; uygulamaya özgü bağlama ne kadar hâkim olunursa doğrulama o kadar iyi olur ve doğruluk belirgin biçimde artar. Bu sistemlerin zorluğu, uygulama dışına çıkıldığında öznitelik çıkarmanın güçleşmesidir. Özet tablosunda doğruluklar %98-99'a kadar çıkıyordu; k-NN uygulanan çalışmanın doğrulama süresi yaklaşık bir saniyeydi. Sunucuya göre doğrulama süresinin raporlanması önemlidir, çünkü kullanıcıyı sisteme ikna etmede bu süre belirleyicidir.

### 5.5 Ses tabanlı doğrulama

Ses tabanlı yöntem sesin tonu, rezonansı ve duygusal duruma göre değişen ses tonu gibi özelliklere dayanır. İki yaklaşım vardır: metne bağımlı (text-dependent) ve metinden bağımsız (text-independent). Metne bağımlı yaklaşımda sürekli doğrulama yoktur; sürekli doğrulama metinden bağımsız yaklaşımla ortaya çıkmıştır. Öznitelikler sesin ritmi, kaynağı ve rezonans nitelikleridir. Konuşma düzeyinde (conversation level) ise konuşma metne çevrilip cümle ve kelimelerden öznitelik çıkarılabilir.

Slayttaki maddeler (ekrandan, 01:55:00):

- Reynolds'ın çalışması, spektral özniteliklerin yüksek nitelikli, basit ve ayırt edici bir öznitelik uzayı sunduğunu, ayırt edici ve gürültüye karşı dayanıklı olduğunu göstermiştir.
- Birçok ses tabanlı yöntem bu modalitenin kullanıcı doğrulamada geçerli olduğunu göstermiştir.
- SVM ve Gauss karışım modelleri gibi ses / konuşmacı tanıma modelleri erişim denetimi, kişiselleştirme ve adli soruşturma gibi uygulamalarda kullanılmıştır.
- Alan, işlemlerin sesli iletişimle yapıldığı çevrimiçi bankacılığı da kapsayacak şekilde genişlemiştir.
- Ses tabanlı yöntemler sesi mikrofonla yakalar; çalışmaları ayıran, veri ön işleme ve makine öğrenmesi algoritmalarıdır.
- Zhang ve arkadaşları çapraz korelasyon yöntemiyle %99,34 doğruluk elde etmiştir; Kim ve arkadaşları ile Johnson ve arkadaşları benzer EER ve TPR değerlerine ulaşmıştır (farklı örneklem büyüklükleriyle).
- Wang ve arkadaşları PCA ile destek vektör makinesini kullanarak %5,4 EER ve %93,5 genel doğruluk elde etmiştir.

Çapraz korelasyon (cross-correlation), sesten çıkarılan sinyaller arasındaki benzerliği ölçer; sinyaller arasında kayma olsa bile bu kaymayı tolere edebilir. PCA, öznitelik sayısı arttığında boyut azaltmak için kullanılmıştır. Mobil bankacılıkta kullanıcının gerçek bir müşteri temsilcisi yerine bir yapay zekâ ile konuşup yönlendirildiği sistemler bu alanın örnekleridir.

Ses tabanlı sistemlerin zorlukları diğer modalitelerden fazladır: ortamın gürültüsü, kişinin fiziksel ya da duygusal durumunun ses tonunu değiştirmesi ve güvenlik açıklarına yatkınlık kabul edilebilirliği zorlaştırır. Bu yüzden dokunma tabanlı yönteme göre daha az çalışma vardır. <!-- BELİRSİZ: Ses tabanlı çalışmaların özet tablosu kareye girmedi; altyazıda en kısa doğrulama süresinin "2.5" ve çalışmanın 21 kullanıcıyla yapıldığı geçiyor, birimi ve değeri doğrulanamadı. -->

### 5.6 Çok modlu (multimodal) doğrulama

Veri toplamak zordur ve tek bir modalite bazen yeterli bilgi sağlamaz. Bu yüzden modaliteler birleştirilir. Makalede üç birleştirme yolu özetlenmiştir:

- Öznitelik düzeyinde füzyon.
- Topluluk (ensemble) modelleri: bir grup veri modellenir, bu modelin üzerine başka bir model beslenir.
- Karar düzeyinde füzyon.

Burada en önemli konu verinin kalitesidir: birçok modalite birleşeceği için her birinin kendi kalite standardını sağlaması ve kirli veriye izin verilmemesi gerekir. Yürüyüş ve ses modalitelerini birleştiren bir çalışmada doğrulama başarımının yükseldiği ve hata oranının tek tek modalitelere göre düştüğü bildirilmiştir. Mobil ve giyilebilir cihazlardan gelen sensör verilerini işleyen başka bir çalışma da anlatıldı. <!-- BELİRSİZ: 01:59:31-01:59:53 arasında bu çalışmanın model türü ("SMM tabanlı") ve önerilen yöntemin adı ("Ritcom") altyazıda bozuk. -->

Slayttaki maddeler (ekrandan, 02:00:00):

- Gofman ve arkadaşları, girdi verisi kalitesi ve eğitim verisi kıtlığını ele alarak mobil doğrulamayı iyileştirmek için yüz ve ses biyometrisini birlikte kullanmayı önermiştir. Yüz tanıma için Fisherface, ses tanıma için gizli Markov modelleri ve doğrusal ayırtaç analizi kullanılmıştır. Örnek kalitesine göre ağırlıklandırma yöntemi hata oranlarını düşürmüştür.
- Morris ve arkadaşları kişisel dijital asistan cihazları için ses, yüz ve imza modalitelerini birleştirmeyi önermiş ve sistem başarımında belirgin iyileşme elde etmiştir; ancak metne bağımlı bir ses doğrulama yaklaşımı benimsemiştir.
- Kayacık ve arkadaşları, kullanıcı davranışını ve çevresini analiz ederek sınıflandırıcılarla doğrulamayı iyileştiren veri güdümlü bir yaklaşım önermiştir. Yöntem veri toplamak için 122 saniyeden, sahte kullanıcıyı tespit etmek için 717 saniyeden fazla süre almış, ama %99,4 doğrulama doğruluğuna ulaşmıştır.
- Başka çalışmalar birden çok biyometriyi, kullanıcı davranış profilini ve Wi-Fi trafiğini birleştirmiştir: yüz/ses, diş görüntüsü/ses, yüz/ses/imza, dokunma/bakış, uygulama/Bluetooth/Wi-Fi.

Yüz ile sesin birleştirilmesinde amaç, sesin gürültü gibi zayıflıklarını yüz bilgisiyle dengelemektir. Uygulama kullanımı, Bluetooth ve Wi-Fi'ye bağlanma sıklıkları gibi davranışlar da öznitelik olarak kullanılmıştır. Çok modlu sistemler yüksek başarım sağlar, ama hibrit oldukları için zorluklar da büyür: veri birkaç modaliteden geldiği için hesaplama ve kaynak ihtiyacı artar ve bunu optimize eden sistemler gerekir; her modalitenin verisi kendi kalite standardını sağlamalıdır; bir modaliteye uygun model diğerine uygun olmayabileceğinden hibrit sistemleri eğitmek zordur. Sunucu, %100'e kadar doğruluk bildiren çalışmalar bulunduğunu, bunun ne kadar gerçekçi olduğunun tartışılması gerektiğini söyledi. Tüm modalitelerde derin öğrenme yaklaşımlarının az, makine öğrenmesi temelli yaklaşımların ağırlıkta olduğunu gözlemledi.

### 5.7 Kabul edilebilir bir sürekli doğrulama sisteminin özellikleri ve gelecek yönler

İkinci sunucunun kendi çıkarımları şunlardı:

- Çevreye uyarlanabilir (adaptive) olmalı.
- Çok faktörlü olmalı: yalnız davranışsal değil, biyometrik ya da bağlam tabanlı bilgiyle desteklenmeli.
- Gerçek ve sahte kullanıcı ayrımına ek olarak risk analizi yapılmalı.
- Şeffaf olmalı: kullanıcı hangi verilerinin kullanıldığını bilmeli, sistem bunu bildirmeli.
- Dış saldırılara karşı çok dayanıklı olmalı; kullanıcıyı ikna etmenin en önemli yolu budur.

Gelecek yönler slaytta şöyle verildi (ekrandan, 02:05:00):

- Derin öğrenme yaklaşımlarının sayısı artırılabilir.
- Transfer öğrenme çalışmaları artırılabilir. Yalnız bir çalışma bulunmuştur: 48 kullanıcı ve 48000 veri noktasıyla eğitilen temel model, 5 kullanıcılık bir küme için ön eğitimli model olarak kullanılmıştır. Model başarımı +%9,76 artmıştır.

Sunucu bu çalışmanın aynı alan ve aynı kaynaktan gelen, yalnız kullanıcıları farklı iki küme kullandığını; transfer öğrenmenin özellikle veri azlığına çözüm olarak düşünülebileceğini, çünkü sürekli doğrulamada veri toplamanın çok zor olduğunu söyledi. <!-- BELİRSİZ: Altyazıda bu çalışmada bir "Bayes model" geliştirildiği geçiyor; slaytta model türü yazmıyor. -->

## 6. Hocanın genel değerlendirmesi

Hoca, sunumların genel olarak derlemeye sadık kalmaya çalıştığını ve derlemenin içeriğinden yararlandığını söyledi. Derlemenin dışına biraz daha taşınması, kişinin kendi sunum biçimini kullanması ve ek bilgilerle konuyu genişletmesi faydalı olurdu. Öte yandan herkesin ilgili konuda neler yapıldığı ve hangi araştırmaların hangi aşamada olduğu konusunda fikir sahibi olduğunu gördü. Ayrıntıya inme konusunda eksikler vardı; bu ayrıntılara bakmanın hem kişinin kendi çalışmasına yol açabileceğini hem de başkalarından duyulan konuların yeni fikirler doğurabileceğini belirtti.

> **Hocanın vurgusu:** Sürekli kimlik doğrulama sunumunda verilen başarı oranları bazı noktalarda çok yüksekti ve hoca bunlara şüpheyle yaklaştığını söyledi. Sahte kullanıcı tespiti ya da kişinin sürekli takip edildiği bir senaryoda, bu kadar kısa sürede bu kadar başarılı değerler üretilebilmesi için çalışmalara ayrıntılı bakmak gerekir; hoca o güne kadar bu kadar başarılı bir uygulama görmediğini belirtti.

## Örnek Sorular

Aşağıdaki sorular derste sözlü olarak soruldu.

**Soru 1** (derste sözlü, 00:33:04): GAN'larla ilgili araştırmalarda, GAN'ları farklı alanlara uygulamanın dışında araştırmacıların gidermeye ya da iyileştirmeye çalıştığı bir problem söyleyiniz.

> **Derste verilen cevap:** Farklı yapıları (örneğin GAN ile CNN) birleştirirken çıktıların uyuşmaması, buna bağlı hesaplama yükü, model karmaşıklığı ve optimizasyon problemleri. Hoca, Mode Score ile ilgili sorunların önemli problemlerden biri olduğunu hatırlattı ve araştırmaların çoğunun GAN'ı yeni bir alana uyarlamaya yöneldiğini söyledi.

> **Çözüm (derste verilmedi):** Literatürde sık anılan temel GAN problemleri büyük olasılıkla şunlardır: mode collapse (üreticinin yalnız birkaç tür örnek üretmesi), eğitimin kararsızlığı ve yakınsama güçlüğü (üretici ile ayırt edici arasındaki dengenin bozulması), kaybolan gradyan (ayırt edici çok güçlü olduğunda üreticiye anlamlı gradyan gitmemesi) ve üretilen örneklerin nesnel olarak değerlendirilmesinin zorluğu (IS, FID gibi metriklerin sınırlılıkları). Wasserstein GAN gibi varyantlar bu sorunlara çözüm olarak önerilmiştir.

**Soru 2** (derste sözlü, 00:50:21): İnsan aktivitesi tanıma alanında transfer öğrenmeyle yapılmış çalışmalar var mı?

> **Derste verilen cevap:** Var, ama sunumda ayrıntısına girilmedi.

**Soru 3** (derste sözlü, 00:51:45): UCI HAR veri setinde kaç hareket tanınmaya çalışılıyordu ve bu hareketler nelerdi?

> **Derste verilen cevap:** 6 hareket; yalnız telefondaki ivmeölçer ve jiroskop kullanılıyordu. Hareketlerin adları derste verilmedi.

> **Çözüm (derste verilmedi):** UCI HAR veri setindeki 6 aktivite büyük olasılıkla şunlardır: yürüme, merdiven çıkma, merdiven inme, oturma, ayakta durma ve uzanma. Bu aktivitelerin üçü dinamik, üçü statiktir; duruş geçişleri bu temel sürümde ayrı sınıf değildir.

**Soru 4** (derste sözlü, 00:52:36): Basit hareketleri algılamada başarı oranları daha yüksektir. Karmaşık aktiviteler (spor yapmak, dans etmek, bulaşık yıkamak, diş fırçalamak) konusunda derleme ne söylüyor?

> **Derste verilen cevap:** Derlemede bu konuda yorumlar vardı, ama sunum genel bakış niteliğinde olduğu için ayrıntıya girilmedi.

**Soru 5** (derste sözlü, 00:53:54): HAR veri setleri tablolarında verilen 50 Hz, 100 Hz gibi örnekleme frekansları ve kullanılan cihazlar başarıyı nasıl etkiler?

> **Derste verilen cevap:** Bu soru hocanın yorumu olarak soruldu; sunumda yanıtlanmadı. Hoca bu etkenlerin yorumlanmasını beklediğini söyledi.

> **Çözüm (derste verilmedi):** Örnekleme frekansı yükseldikçe hızlı hareketlerdeki ayrıntılar daha iyi yakalanır, ama veri miktarı, işlem yükü ve enerji tüketimi artar. İnsan hareketlerinin büyük kısmı düşük frekanslı olduğu için 50 Hz civarı çoğu aktivite için büyük olasılıkla yeterlidir. Cihaz ve sensör yerleşimi (cep, bilek, bel) sinyalin biçimini değiştirir; eğitimde ve kullanımda farklı yerleşim başarıyı düşürür.

**Soru 6** (derste sözlü, 01:33:34): Sürekli kimlik doğrulama için biyometrik özellikler kullanılabiliyor. Telefonun elde tutuluşu, hangi sensörlerden veri alındığı, hangi frekansta veri toplandığı ve hangi sensörün başarıyı artırdığı konusunda makalede bir bilgi var mı?

> **Derste verilen cevap:** Jiroskop ve ivmeölçer kullanıldığı belirtiliyor; hangi sensörün başarıyı artırdığına dair bir ifade görülmedi.

**Soru 7** (derste sözlü, 01:34:50): Sunumda geçen doğrulama metrikleri neyi ölçer?

> **Derste verilen cevap:** EER, iki hata oranının birbirine ne kadar yakın olduğunu ifade eder. İkinci sunumda FAR ve FRR de tanımlandı.

> **Çözüm (derste verilmedi):** FAR = sahte kullanıcı denemelerinden kabul edilenlerin oranı; FRR = gerçek kullanıcı denemelerinden reddedilenlerin oranı; EER = karar eşiği değiştirilirken FAR ile FRR'nin eşitlendiği noktadaki hata oranı. EER ne kadar düşükse sistem o kadar iyidir.

## Dersin Toparlaması

Bu derste mobil veri işlemeyle bağlantılı üç derleme makalesi öğrenci sunumlarıyla incelendi. İlk sunumda GAN'ların üretici-ayırt edici yapısı, CGAN'dan CycleGAN'a uzanan varyantları, klinik tanıdan metinden görüntü üretimine kadar uygulamaları ve IS, FID, Wasserstein critic gibi değerlendirme metrikleri ele alındı. İkinci sunumda akıllı telefon ve giyilebilir sensörlerle insan aktivitesi tanımanın sensör türleri, aktivite sınıflandırması (statik, dinamik, geçişli), veri toplama ve ön işleme adımları, CNN, RNN ve LSTM modelleri ile açık ortam verisi ve sınıf dengesizliği gibi açık sorunları anlatıldı. Üçüncü konuda akıllı telefon kullanıcılarının davranışsal biyometriyle sürekli doğrulanması; kayıt ve doğrulama aşamaları, doğrulama sıklığı, FAR, FRR ve EER ölçütleri ile hareket, yürüyüş, dokunma, ses ve çok modlu doğrulama yaklaşımları üzerinden işlendi.

Hocanın sunumlar boyunca altını çizdiği ortak nokta, bir derlemenin yalnız aktarılmaması, yorumlanması gerektiğiydi: tablolardaki frekans, cihaz ve sensör gibi etkenlerin başarıya etkisi tartışılmalı, sonunda eksikler ve gelecek yönler ortaya konmalı ve raporlanan çok yüksek başarı oranları eleştirel bir gözle değerlendirilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
