# Ders 13 Çalışma Özeti

## Genel Konular

- Bu ders öğrenci proje sunumlarının ikinci oturumudur. Her öğrenci veri madenciliğiyle ilgili bir makaleyi yaklaşık 15 dakikada tanıttı; bazıları makaledeki yöntemi kendi kurduğu küçük bir uygulamayla denedi. Oturumda sekiz sunum yapıldı; hoca sunumlardan sonra yöntem ve değerlendirme üzerine sorular sordu ve öneriler verdi.
- Ayrık dizilerde anomali tespiti
  - Diziler ikiye ayrılır: sürekli diziler (ayrık zamanlı, zamana bağlı, periyodik örneklenen; örneğin aylık satış miktarı) ve ayrık diziler (sıralı ama periyodik olmayan; örneğin bir yazıdaki kelimeler) (ekrandan, 00:05:00).
  - Örnek: bir kullanıcının bir sitede sırayla yaptığı işlemler; normal kullanıcılar farklı işlemler yaparken anormal kullanıcı sürekli giriş ekranına gidip şifre dener.
  - Uygulama alanları: işletim sistemi çağrıları ve kullanıcı komutları (virüs ya da kötü niyetli uzak kullanıcı), DNA dizileri (mutasyon, kanser gibi hastalıklar), uçak, uzay aracı ve araç sensörleri (arıza, kaza), çevrim içi bankacılık (alışveriş davranışında düzensizlik), web sitelerinde tıklama dizileri.
  - Üç yaklaşım vardır: diziye dayalı, bitişik alt diziye dayalı ve kalıp (örüntü) frekansına dayalı tespit.
  - Diziye dayalı tespit: test dizisi bir dizi veritabanıyla karşılaştırılır; yarı gözetimli ya da gözetimsiz yapılabilir; kNN, kümeleme ve nLCS kullanılır (ekrandan, 00:10:00).
  - nLCS (normalleştirilmiş en uzun ortak alt dizi, longest common subsequence): iki dizinin en uzun ortak alt dizisinin uzunluğu, iki dizi uzunluğunun çarpımının kareköküne bölünür; aynı diziler için 1, farklılaştıkça 0'a yaklaşır.
  - Bitişik alt diziye dayalı tespit: uzun bir dizinin bir parçası dizinin geri kalanıyla karşılaştırılır (örneğin bin işlemin 3-4 tanesinin anormal olması). Örnek teknik CDM (sıkıştırma tabanlı benzerlik ölçüsü): $CDM(w_i, t') = \dfrac{C(w_i, t')}{C(w_i) + C(t')}$ (ekrandan, 00:15:00).
  - Kalıp frekansına dayalı tespit: bir sorgu kalıbının test dizisinde kaç kez geçtiği dizi uzunluğuna bölünür; eğitim dizilerindeki ortalama frekansla farkının mutlak değeri anomali skorudur; eşik deneyle seçilir.
- Belirsiz sensör verisinde yörünge (trajectory) madenciliği
  - Akıllı şehirlerde IoT cihazlarından gelen konum verisinin madenciliği. Tek bir sensörün verisi deterministtir, ama bir anda bütün sensörlerden gelen veri belirsizdir (bir kişiyi beş sensör algılarken biri algılamayabilir).
  - Önceki çalışmalar belirsiz veriden deterministik yörüngeler çıkarmaya çalışırken bu çalışma olasılıksal yörüngeler çıkarır.
  - Yöntem iki aşamalıdır: olasılıksal olayların çıkarılması, sonra yörünge madenciliği. Hatalı veriler temizlenir ve dört örüntü aranır: birliktelik (birlikte hareket eden nesneler), ortak yol (en çok kullanılan yörüngeler), grup (grup hareket eğilimleri) ve rutin (örneğin hafta içi evden işe gidip gelme) (ekrandan, 00:25:00).
  - Belirsiz dünya modelinde bir gözlem (zaman, kaynak, konum, olasılık) demetiyle gösterilir. Her olayın gerçekleşme ve gerçekleşmeme olasılığı birlikte ele alınarak olası bütün dünyalar çıkarılır; destek eşiğinin üstündeki, yüksek olasılıklı sık yörüngeler "ilginç yörünge"dir.
  - Olay sayısı arttıkça yörünge sayısı üstel artar; hesap dinamik programlamayla, eşiğin altındaki adaylar elenerek yapılır.
  - Apriori benzetmesi: yedi alışveriş fişi, eşik 0,3; tekli ürün destekleri hesaplanıp eşiğin altındakiler elenir, sonra çiftler oluşturulur (ekrandan, 00:30:00). Fark: yörüngede olaylar bağımsız kabul edildiği için olasılıklar çarpılır.
  - Deneyde RFID kartlarla 3 saniyede bir konum alınmış; eşik 0,05 iken yaklaşık %90 recall ve %60 precision elde edilmiş. Eşik düştükçe, kaynak sayısı ve yörünge uzunluğu arttıkça çalışma süresi ve bulunan yörünge sayısı artar.
- K-means için entropi tabanlı başlangıç ve en uygun küme sayısının belirlenmesi
  - K-means'in iki zayıflığı: küme sayısının önceden verilmesi ve başarının rastgele seçilen başlangıç merkezlerine bağlı olması (yakınsama hızı ve iterasyon sayısı etkilenir).
  - En uygun küme sayısı algoritması: $K = 2, \dots, c$ için PC, CE, SC ve S küme geçerlik indeksleri hesaplanır; PC için en büyük, CE, S ve SC için en küçük değeri veren K bulunur; hangi K en çok indekste seçildiyse $K_{optimal}$ odur (ekrandan, 00:45:00).
  - Entropi tabanlı başlangıç: Shannon entropisine dayalı amaç fonksiyonu en büyüklenir; her veri noktasının entropisi hesaplanır, azalan sırada bir listeye konur, listenin başındaki nokta merkez seçilir; seçilen merkezlerin birbirinden en az bir TH eşiği kadar uzak olması istenir. TH çok küçükse merkezler birbirine yakın olur, çok büyükse veriye iyi dağılmaz; makalede deneyle belirlenmiş.
  - Sonuç: sekiz başlangıç yöntemine göre iterasyon sayısı ve hesaplama süresi genelde daha az (ekrandan, 00:50:00; 00:55:00).
- Derin öğrenmeyle nesne tespiti (derleme makalesi)
  - Üç kategori: nesnellik tespiti (OD, kategoriden bağımsız nesne olabilecek bütün bölgeler), belirgin nesne tespiti (SOD, insan algısına benzer biçimde göze çarpan nesne) ve kategoriye özgü nesne tespiti (COD, nesneyi bulup sınıfını da vermek).
  - CNN: evrişim katmanları (ilk katmanlar kenar, köşe gibi alt düzey; derin katmanlar şekil ve nesne gibi üst düzey özellikler), aktivasyon, havuzlama (max/average pooling, boyut azaltma), tam bağlı katmanlar ve dropout.
  - Mimariler: AlexNet (2012, 5 evrişim + 3 tam bağlı katman, dropout), VGGNet (2014, VGG16 ve VGG19), GoogLeNet (Inception: aynı katmanda farklı boyutlu filtreler; 22 katman, 50'den fazla evrişim katmanı, AlexNet'ten 12 kat az parametre, yaklaşık 5M) (ekrandan, 01:20:00), ResNet (2015, artık bağlantılarla kaybolan gradyan sorununu aşar).
  - OD yaklaşımları: bölge birleştirme, pencere skorlama, kutu regresyonu. SOD: aşağıdan yukarı (gözetimsiz, kontrast tabanlı) ve yukarıdan aşağı (gözetimli). COD: nesne önerisi tabanlı (R-CNN) ve regresyon tabanlı (YOLO, SSD; tek ağ, gerçek zamanlı) (ekrandan, 01:25:00).
  - Metrikler: IoU (Jaccard indeksi), precision-recall eğrisi, F-ölçüsü, MAE, AP ve mAP. SOD karşılaştırmasında en iyi model DHSNet; FCN yapısındaki modeller çok daha hızlı (ekrandan, 01:30:00).
- Havadan alınan radyo işaretlerinin derin öğrenmeyle sınıflandırılması
  - Modülasyon sınıflandırması için sentetik veri, gerçekçi kanal bozulmalarıyla (frekans kayması, sembol zamanlama kayması, çok yollu sönümleme, AWGN) üretilmiş; ayrıca iki USRP cihazıyla havadan veri toplanmış (ekrandan, 01:50:00).
  - Temel yöntem: yüksek dereceli momentler ve gradyan artırmalı ağaç sınıflandırıcısı; boyut indirgeme karmaşıklığı düşürür ama başarımı düşürür.
  - Derin modeller: kategorik çapraz entropi kaybı ve geri yayılım (Adam) (ekrandan, 01:45:00); VGG tabanlı CNN ve ResNet. ResNet en iyi sonucu verdi; modülasyon derecesi arttıkça başarım düşer.
- IoT sistemlerinde aykırı veri tespiti (özyinelemeli PCA)
  - Var olan yöntemler: çoğunluk oylaması (DFD, komşu düğümler arası öklid uzaklığı), sınıflandırıcılar (SVM) ve PCA (ekrandan, 02:00:00).
  - PCA tabanlı tespit: kovaryans matrisinin özayrışımıyla temel bileşenler bulunur, artık vektörün normunun karesi SPE skorudur.
  - Önerilen yöntem küme ağacı topolojisinde çalışır: sensör düğümleri yalnız veri örnekler, işlemleri küme başı yapar, sonuç IoT veri merkezine gider. Ortalama ve varyans unutma faktörüyle özyinelemeli güncellenir; SPE skoru $[\mu - \xi_\alpha \sigma, \mu + \xi_\alpha \sigma]$ aralığı ($\xi_\alpha = 3$) dışındaysa aykırıdır (ekrandan, 02:05:00).
  - Aykırılığın kaynağı olan düğüm, her düğümün SPE katkısı oranlanarak bulunur. Küme sayısı azaldıkça yanlış pozitif oranı düşer (ekrandan, 02:10:00).
- Kronik böbrek hastalığı aşamalarının veri madenciliğiyle tahmini
  - Aşamalar eGFR formülüyle belirlenir (ekrandan, 02:35:00); olasılıksal sinir ağı (PNN), radyal tabanlı fonksiyon ağı (RBF), SVM ve çok katmanlı algılayıcı (MLP) karşılaştırılmış. PNN %96,7 ile en iyi, MLP en hızlı ama başarımı düşük (ekrandan, 02:45:00).
  - Kendi uygulama: açık bir veri kümesinde (400 örnek, 2 sınıf) eksik veri doldurma, standartlaştırma, dört öznitelik seçme yöntemi (ki-kare, karar ağacı, rastgele orman, PCA) ve beş sınıflandırıcı; %70 eğitim, %15 doğrulama, %15 test (ekrandan, 02:50:00).
- Suç tespiti ve suçlu kimliği belirleme
  - Haber kaynaklarından oluşturulan veritabanı (5038 örnek, 35 öznitelik); k-means ile suç kümeleme ve harita üzerinde gösterim, kNN ile benzer suçlardan kimlik belirleme, WEKA ile doğrulama (ekrandan, 02:55:00).
  - k-means örneğinde iki merkez (yıl, suç sayısı) başlangıçta C1(2002, 233) ve C2(2009, 376); ilk iterasyondan sonra C1(2004,17; 246,16) ve C2(2007,57; 508,71) (ekrandan, 03:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Karşılaştırmanın adil olması
  - Entropi tabanlı başlangıç yönteminde ön işlem süresinin de toplam hesaplama süresine katılması gerekir; yoksa yalnız çalışmanın bir parçası ölçülmüş olur.
- Önce var olanı uygulamak
  - Makaledeki yöntemi geliştirmeye çalışmadan önce olduğu gibi uygulamak ve söylendiği gibi çalışıp çalışmadığını görmek gerekir; uygulama sırasında görülen boşluklar iyileştirme fikri verir.
- Test kümesinin büyüklüğü
  - Skorlar %100'e yaklaştığında yöntemler arasındaki farkı görmek için test oranı %15 yerine örneğin %20 ya da daha fazla alınabilir.
- Uygulamanın amacı
  - Suç verisinde hangi bölgede hangi suçun daha ağırlıklı işlendiğini bulmak, önleme açısından daha anlamlı bir hedef olabilir.

## Kısa Tekrar Notları

- Ayrık dizi anomali tespiti: diziye dayalı (kNN, kümeleme, nLCS), bitişik alt diziye dayalı (CDM), kalıp frekansına dayalı.
- nLCS: $\dfrac{|LCS(S_i, S_j)|}{\sqrt{|S_i|\,|S_j|}}$; 1 aynı, 0'a yakın farklı.
- CDM örneğinde normal parça için yaklaşık 0,5, anormal parça için 0,128 bulundu; 0,5'ten 0'a yaklaşan değer anomaliye işaret eder.
- Belirsiz yörünge madenciliği: olasılıksal olaylar, olası dünyalar, destek eşiği, dinamik programlama.
- K-means: küme sayısı geçerlik indeksleriyle (PC, CE, SC, S) çoğunluk oyu; başlangıç merkezleri entropi sırasına ve TH eşiğine göre.
- Nesne tespiti: OD, SOD, COD; R-CNN (iki aşamalı), YOLO/SSD (tek aşamalı, regresyon tabanlı); IoU, AP, mAP.
- ResNet: artık bağlantı ($F(x) + x$) kaybolan gradyanı azaltır.
- Radyo işareti sınıflandırma: gerçekçi kanal bozulmaları, CNN ve ResNet; modülasyon derecesi arttıkça başarım düşer.
- IoT aykırı değer: özyinelemeli PCA, SPE skoru, $\mu \pm 3\sigma$ eşiği, unutma faktörü $\beta = 1/t$.
- Böbrek hastalığı: eGFR ile aşama etiketleme; PNN en doğru, MLP en hızlı.
- Suç verisi: k-means ile kümeleme, kNN ile kimlik belirleme.

## Detaylı Açıklamalar

- **Ayrık dizilerde anomali tespiti.** Ayrık dizide sıra önemlidir ama elemanlar zamanda periyodik örneklenmez. Diziye dayalı yaklaşımda test dizisi normal ve anormal dizilerden oluşan bir kümeyle karşılaştırılır; hangisine daha çok benziyorsa o sınıfa atanır. Benzerlik için nLCS kullanılabilir: iki dizi aynıysa en uzun ortak alt dizi her ikisinin uzunluğuna eşittir ve oran 1 olur. Bitişik alt diziye dayalı yaklaşım tek bir uzun dizi içinde kısa anormal parçaları arar; bu yüzden dizinin uzun olması gerekir (örneğin kredi kartı sahtekârlığında binlerce işlem içinde birkaç anormal işlem).
- **CDM örneği (ekrandan, 00:15:00).** Sunumda sıkıştırma fonksiyonu $C$ yerine basitçe ortalama alındı. Uzunluğu 1000 olan $A$ dizisinin ilk 996 elemanı 1 ve 2'den (ortalama 1,5), son 4 elemanı 10 ve 11'den (ortalama 10,5) oluşur; bütün dizinin ortalaması $(996 \cdot 1{,}5 + 4 \cdot 10{,}5)/1000 = 1{,}536$. Normal bir parça $X = [1,2,1,2]$ için $1{,}536 / (1{,}5 + 1{,}536) \approx 0{,}506$; anormal parça $Y = [10,11,10,11]$ için $1{,}536 / (10{,}5 + 1{,}5) = 0{,}128$. Parça dizinin geri kalanına benziyorsa oran yaklaşık $\bar{x}/(\bar{x}+\bar{x}) = 1/2$ olur; 0'a yaklaşan oran anomaliyi gösterir. Hangi değerden sonra anormal sayılacağı bir eşikle belirlenir.
  - Ders sonrası not: slaytta normal parçanın sonucu 0,505 yazıyor; $1{,}536/3{,}036 = 0{,}50593$ olduğundan yuvarlanmış değer 0,506'dır.
- **Yörünge madenciliği.** Her yörüngedeki olayın gerçekleşme olasılığı (örneğin 0,4) ve gerçekleşmeme olasılığı (0,6) birlikte ele alınır; bütün yörüngeler birleştirilince belirsiz modelde olabilecek bütün dünyalar ortaya çıkar. Apriori'de olduğu gibi destek eşiğinin altındaki adaylar her adımda elenir; aday kalmayınca algoritma durur. Apriori örneğinde (yedi fiş) tekli ürün destekleri ekmek, süt ve bebek bezi için $6/7 \approx 0{,}857$, bira için $4/7 \approx 0{,}571$, kola için $3/7 \approx 0{,}429$'dur; çiftlerde (ekmek, kola) $2/7 \approx 0{,}286$ ve (bira, kola) $1/7 \approx 0{,}143$ eşik 0,3'ün altında kalır.
- **Entropi tabanlı K-means başlangıcı.** Görüntü verisinde her noktanın RGB yoğunluk değerlerinden bir entropi hesaplanır. Algoritma $n_{seed}=0$ ile başlar, entropileri azalan sırada listeler, listenin başındaki noktayı merkez alır, $n_{seed}$'i artırır; $n_{seed}$ küme sayısına eşit olunca durur. Yeni aday daha önce seçilmiş merkezlere TH'den yakınsa atlanır. <!-- BELİRSİZ: Entropi formülünün tam biçimi ve sözde kodun adımları ekranda vardı ama karesi yok; altyazıdan ancak genel hatlarıyla çıkarılabildi. --> Sunumu yapan öğrenci, makalenin yalnız iterasyon sayısı ve süreyle değerlendirme yapmasını, kümelerin doğruluğunu (etiketlerle karşılaştırma) göstermemesini eleştirdi.
- **Nesne tespitinde değerlendirme.** IoU, gerçek kutu ile tahmin kutusunun kesişim alanının birleşim alanına oranıdır. COD karşılaştırmalarında IoU eşiğini aşan kutular doğru pozitif, aşmayanlar yanlış pozitif sayılır; sınıf bazında AP, sınıfların ortalaması mAP'tir. Derin öğrenme kullanan OD yöntemleri klasik yöntemlere göre en az %5, en fazla %13 daha iyi sonuç vermiş; regresyon tabanlı yöntemler (SSD, YOLOv2) hem doğruluk hem hızda öne çıkmış.
- **IoT'de özyinelemeli PCA.** Veri matrisinin satırları fiziksel değişkenler ($M$), sütunları örneklerdir ($N$). Başlatma aşamasında veri ortalaması çıkarılıp standart sapmaya bölünerek normalleştirilir ve SPE skorları hesaplanır. Özyineleme aşamasında ortalama ve varyans $\mu_i(t) = (1-\beta)\mu_i(t-1) + \beta x_i(t)$ ve $\sigma_i^2(t) = (1-\beta)\sigma_i^2(t-1) + \beta (x_i(t) - \mu_i(t))^2$ ile güncellenir (ekrandan, 02:05:00). Aykırı değer bulunmazsa özvektörler, özdeğerler ve standart sapmalar güncellenip yeni veriyle devam edilir; bulunursa hangi düğümden geldiğini bulan ikinci algoritma çalışır. Sürekli aykırı değer üreten bir düğüm pil bitmesi ya da güç sorunu gibi bir arızaya işaret edebilir.
- **Kronik böbrek hastalığı.** eGFR formülü $186 \times (\text{kreatinin}/88{,}4)^{-1{,}154} \times \text{yaş}^{-0{,}203} \times (0{,}742 \text{ kadınsa}) \times (1{,}210 \text{ siyahsa})$ biçimindedir (ekrandan, 02:35:00). Aşamalar: 1: 90 ve üstü, 2: 60-89, 3A: 45-59, 3B: 30-44, 4: 15-29, 5: 15'in altı. Formül cinsiyet bilgisi istediği için cinsiyet sütunu olmayan veri kümesinde aşama etiketi üretilemedi ve iki sınıflı sınıflandırmayla yetinildi. Makaledeki en önemli öznitelikler serum kreatinin (%100), kan üre (%38,5), albümin (%22), yaş (%20), hemoglobin (%10) ve hipertansiyondur (%9) (ekrandan, 02:45:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
