# Ders 3 Çalışma Özeti

## Genel Konular

- Ders öğrenci makale sunumlarıyla işlendi
  - Üç konu sunuldu: üretici çekişmeli ağlar (GAN) üzerine bir derleme, akıllı telefon ve giyilebilir sensörlerle derin öğrenme tabanlı insan aktivitesi tanıma (HAR) ve akıllı telefon kullanıcılarının davranışsal biyometriyle sensör tabanlı sürekli kimlik doğrulaması. Son konuyu iki öğrenci aynı makale üzerinden birlikte sundu.
  - Her sunumdan sonra hoca sorular sordu ve derleme sunumunun nasıl olması gerektiğine dair yorumlar yaptı.
- Üretici modeller ve GAN
  - Denetimli öğrenme büyük, etiketli veri ister. Tıbbi teşhis, hata tespiti gibi alanlarda etiketli veri bulmak zordur. Bu durum denetimsiz öğrenmeye ve verinin yapısını öğrenip ona benzer veri üreten üretici (generative) modellere yöneltir.
  - Slayta göre üretici modeller yüksek boyutlu olasılık dağılımlarıyla eğitilebilir, pekiştirmeli ve yarı denetimli öğrenmede de kullanılabilir. Üç prensipten biri üzerinde çalışırlar: inference approximation, maximum likelihood, Markov chains (ekrandan, 00:15:00).
  - Temel yapı: gürültüden (noise) örnek üreten bir üretici (generator) ve örneğin gerçek mi sahte mi olduğunu ayırt etmeye çalışan bir ayırt edici (discriminator).
  - Slayttaki erken varyantlar: CGAN, 3DGAN, Age-GAN, DiscoGAN, SRGAN, StackGAN, CycleGAN (ekrandan, 00:20:00).
  - Uygulamalar: klinik tanı (gürültülü tıbbi görüntüyü onarma, EKG anomalisi, parmak damarı haritalama, taşınabilir ultrason görüntüsünün çözünürlüğünü artırma), izinsiz giriş tespiti, metinden görüntüye ve görüntüden metne dönüşüm, yüz sentezi.
  - Değerlendirme metrikleri: 1-Nearest Neighbour Classifier (LOO), Inception Score (IS), Mode Score (MS), Frechet Inception Distance (FID), Maximum Mean Discrepancy (MMD), çok ölçekli yapısal benzerlik (MS-SSIM), Wasserstein critic (ekrandan, 00:30:00).
- İnsan aktivitesi tanıma (HAR)
  - Tanım: video, ses ve sensör verisi gibi kaynaklardan insan aktivitelerini tanıyıp sınıflandıran algoritma ve sistemlerin geliştirildiği çalışma alanı (ekrandan, 00:40:00).
  - Sensörler fiziksel (IMU, GPS, mikrofon, kamera) ve fizyolojik (ECG, EMG) olarak ikiye ayrılır.
  - Uygulama alanları: sağlık ve rehabilitasyon, spor ve performans izleme, güvenlik, endüstri, ortam destekli yaşam (yaşlı bakımı, düşme tespiti), akıllı ev, ulaşım, eğitim ve araştırma.
  - Tasarım zorlukları: aktivite sayısı, aktivite türü, benzer duruşlar, karmaşık alt aktiviteler, veri toplama ortamı (ekrandan, 00:45:00).
  - Aktivite türleri: statik (ayakta durma, oturma, uyuma), dinamik (koşma, yürüme) ve duruş geçişli aktiviteler (statikten statiğe, statikten dinamiğe, dinamikten statiğe, dinamikten dinamiğe).
  - İş akışı: aktivite seçimi, sensör seçimi ve yerleşimi, veri toplama ve etiketleme, ön işleme (veri temizleme, öznitelik çıkarma, normalleştirme), derin öğrenme modeli, değerlendirme.
  - Modeller: CNN (uzamsal ve zamansal öznitelikler; yürüme, koşma, bisiklet), RNN (zamansal öznitelikler; diş fırçalama, yemek pişirme), LSTM (uzun vadeli bağımlılıklar; spor, dans). Ölçütler: doğruluk, kesinlik, duyarlılık (recall), F1.
- Davranışsal biyometriyle sürekli kimlik doğrulama
  - Klasik yaklaşımlar: bilgi tabanlı (PIN, parola, desen) ve fizyolojik biyometri tabanlı (yüz, parmak izi, göz çevresi, iris). İkisi de yalnız giriş anında (point of entry) doğrular, sonrasını denetlemez.
  - Sürekli kimlik doğrulama, kullanıcıyı oturum boyunca arka planda (transparent, implicit, non-intrusive) davranışından tanımaya çalışır.
  - Tasarım iki aşamadan oluşur: kullanıcı kaydı (enrollment: şablon tabanlı ya da model tabanlı) ve kullanıcı doğrulama (verification: benzerlik tabanlı ya da olasılık tabanlı).
  - Doğrulama sıklığı: $f_{req} = 1/t_o$, $t_o = t_d + t_p + t_c$ (ekrandan, 01:20:00).
  - Başarım ölçütleri: FAR, FRR, EER.
  - Modaliteler: hareket tabanlı, yürüyüş (gait) tabanlı, dokunma hareketi (touch gesture) tabanlı, ses tabanlı ve çok modlu (multimodal) doğrulama.

## Hocanın Özellikle Vurguladığı Kısımlar

- GAN'larda uygulama dışındaki araştırma problemleri
  - Hoca, GAN'ların yalnız yeni alanlara uygulanmasının ötesinde araştırmacıların hangi temel problemlerle uğraştığını sordu. Mode Score ile ilgili sorunları önemli problemlerden biri olarak andı.
- Derleme sunumunda yorum ve sonuç beklenir
  - Bir derleme okunurken yalnız başlıklar aktarılmamalıdır. Verilen tablolardaki örnekleme frekansı (50 Hz, 100 Hz gibi) ve kullanılan cihazlar gibi etkenlerin başarıyı nasıl etkilediği yorumlanmalıdır.
  - Sunum bir sonuç bölümüyle bağlanmalıdır: neler eksik, neler yapılabilir, geleceğe yönelik çıkarımlar neler.
  - Derlemeye sadık kalmanın ötesine geçip başka çalışmalardan da bilgi eklemek ve konunun ayrıntısına inmek önerildi.
- Basit ve karmaşık aktiviteler
  - Basit hareketleri tanımada başarı oranları daha yüksektir. Hoca, karmaşık aktiviteler (spor, dans, bulaşık yıkama, diş fırçalama) için derlemenin ne söylediğini sordu.
- Çok yüksek başarı oranlarına şüpheyle bakmak
  - Hoca, sürekli kimlik doğrulama çalışmalarında raporlanan çok yüksek başarı oranlarına şüpheyle yaklaştığını söyledi. Sahte kullanıcı tespitinde (imposter detection), kısa sürede bu kadar yüksek başarı elde edildiğini o güne kadar görmediğini belirtti; bu çalışmaların ayrıntısına bakmak gerekir.

## Kısa Tekrar Notları

- GAN = üretici + ayırt edici. Üretici gerçeğe benzer örnek üretmeye, ayırt edici gerçek ile sahteyi ayırmaya çalışır.
- CGAN (koşullu GAN): üretime sınıf etiketi verilerek istenen sınıftan örnek üretilir.
- SRGAN: süper çözünürlük. CycleGAN: bir görüntü uzayından diğerine dönüşüm (siyah-beyazdan renkliye gibi). DiscoGAN: alanlar arası ilişki öğrenme. 3DGAN: 2B'den 3B yapı. Age-GAN: yaşlandırılmış yüz üretimi.
- GAN metrikleri: IS, MS, FID, MMD, MS-SSIM, Wasserstein critic, 1-NN (LOO).
- HAR sensörleri: fiziksel (IMU, GPS, mikrofon, kamera), fizyolojik (ECG, EMG).
- Aktivite türleri: statik, dinamik, duruş geçişli (4 geçiş türü).
- Ön işleme: temizleme, öznitelik çıkarma (zaman ve frekans alanı), normalleştirme.
- CNN uzamsal ve zamansal, RNN zamansal, LSTM uzun vadeli bağımlılık.
- HAR'da açık konular: kontrollü laboratuvar dışında açık ortam verisi; düşme, kaza gibi nadir olaylarda sınıf dengesizliği.
- Sürekli doğrulama: kayıt (şablon / model tabanlı) + doğrulama (benzerlik / olasılık tabanlı).
- Benzerlik tabanlı: eşik üstü gerçek kullanıcı (genuine / legitimate), eşik altı sahte kullanıcı (impostor).
- FAR: sahte kullanıcıyı kabul etme oranı. FRR: gerçek kullanıcıyı reddetme oranı. EER: FAR ile FRR'nin eşit olduğu hata oranı.
- Doğrulama periyodu veri toplama, işleme ve sınıflandırma sürelerinin toplamıdır; sıklık bunun tersidir.
- Dokunma hareketi tabanlı doğrulamada en sık model Random Forest, slayttaki en yüksek sonuç k-NN ile %99 doğruluk ve %0,03 EER.
- Ses tabanlı sürekli doğrulama metinden bağımsız (text-independent) yaklaşımla yapılır.
- Çok modlu birleştirme: öznitelik düzeyinde füzyon, topluluk (ensemble) modelleri, karar düzeyinde füzyon.

## Detaylı Açıklamalar

- **Neden üretici modeller?** Derin sinir ağları birçok alanda başarılıdır, ama etiketli veri elde etmek zordur. Üretici modeller hem denetimsiz öğrenmenin olanaklarını artırır hem de sentetik veri üretimiyle veri artırmaya (data augmentation) imkân verir. İlk kullanımlar görüntü üretimine yönelikti: hastalık teşhisi, görüntüye alt yazı ekleme, bulanıklaştırma ve bulanıklık giderme, sentez. Eğitim kümesi ses ya da metin de olabileceği için yapı görüntüyle sınırlı değildir, ama uygulamaların ağırlığı görüntü üzerindedir.
- **GAN varyantları:** CGAN'da üretime bir sınıf etiketi eklenir. Örneğin birçok sınıftan oluşan bir veri setinde yalnız penguen sınıfından görüntü üretilmesi istenebilir. 3DGAN 2B görüntülerin vektör uzaylarını birleştirerek 3B yapı oluşturur. DiscoGAN'da birbirine benzer olduğu belirtilen görüntü çiftlerinden ilişki öğrenilir; sonra verilen yeni bir görüntüye karşılık gelen, hiç gösterilmemiş bir görüntü üretilir. SRGAN düşük çözünürlüklü bir görüntüyü yüksek çözünürlüğe taşır. Listede ardından gelen yapı (StackGAN) önce düşük çözünürlüklü bir görüntü üretip sonra onu yüksek çözünürlüğe büyüten iki aşamalı bir yapı olarak anlatıldı. CycleGAN siyah-beyaz görüntüyü renkliye çevirmek gibi uzaylar arası dönüşüm için kullanılır. Tarihsel olarak GAN 2014'te ortaya çıktı; sunumdaki zaman çizelgesinin son yapılarından biri SAGAN'dı. Deepfake de GAN mimarisiyle yapılır. <!-- BELİRSİZ: 00:20:10 civarında Nvidia'nın gösterdiği, kabataslak çizimi gerçekçi görüntüye dönüştüren yapı anlatıldı; altyazıda yapının adı bozuk. -->
- **Klinik tanı örneği (ekrandan, 00:25:00):** Slayttaki şekilde tek kanallı görüntüyü alan, Conv / ReLU / BN / Deconv katmanlarından oluşan bir üretici model ve üretilen görüntü $G(z, y)$ ile gerçek görüntüyü (ground truth) ayırt etmeye çalışan bir ayırt edici model gösterildi. Alt kısımda Gauss gürültüsüyle bozulmuş görüntü (a), CGAN ile onarılmış görüntü (b) ve bozulmamış özgün görüntü (c) yan yana verildi. (b) ile (c) karşılaştırıldığında gürültünün büyük ölçüde temizlendiği görülür. Sunan öğrenci, modelin başarısını hem üreticinin hem ayırt edicinin başarısının bir bileşimi olarak düşünmek gerektiğini, birinin iyi diğerinin kötü çalışmasının sonucu bambaşka bir yere götüreceğini belirtti.
- **Diğer uygulamalar:** İzinsiz giriş tespitinde XSS (cross-site scripting) saldırılarına karşı GAN ile Monte Carlo yöntemini birleştiren ve saldırıyı önceden tahmin etmeye çalışan bir çalışma anlatıldı. Metinden görüntü üretiminde metin ve görsel dikkat (attention) birleştirilerek, verilen metne uygun ama gerçekte var olmayabilecek bir kuş görüntüsü üretilebildiği gösterildi. Yüz sentezinde küçük ya da bulanık yüz görüntülerinden yüksek çözünürlüklü, farklı mimikli yüzler üretilebilir; fotoğraftan eskiz üretimi de bu gruptadır. Slayttaki tabloda görev, uygulama ve veri seti eşleşmeleri verildi; örneğin video tahmini (otonom sürüş, robotik planlama, nesne takibi) için Moving MNIST, BAIR, KTH, UCF101; ECG analizi için MIT-BIH veri tabanı (ekrandan, 00:35:00).
- **GAN değerlendirmesi:** Inception Score, önceden eğitilmiş bir Inception ağından alınan olasılıklarla bir skor üretir. Mode Score, Inception Score'un eksiklerini gidermek için önerilmiştir. Sunumda bazı sınıflarda skorun "çakılabildiği" söylendi. FID ve Wasserstein critic, üretilen verinin gerçek veriye uzaklığını ölçer. Doğru değerlendirme, GAN'ların en büyük zorluklarından biri olarak sunuldu.
- **HAR'da öznitelik çıkarma:** Zaman alanında genlik, varyans ve zaman içindeki dağılım; frekans alanında frekans, spektral yoğunluk ve spektral güç yoğunluğu kullanılır. Normalleştirme, hiçbir özniteliğin büyüklüğü yüzünden eğitime baskın çıkmaması için yapılır. Sunulan derlemede UCI HAR veri setinde en yüksek doğruluk bir CNN-BiLSTM modeline aitti; PAMAP2 veri seti de örnek verildi. UCI HAR'da yalnız telefondaki ivmeölçer ve jiroskopla 6 aktivite tanınıyordu.
- **Kayıt (enrollment):** Şablon tabanlı kayıtta kullanıcı birkaç örnek verir ve ileride karşılaştırmak için şablon oluşturulur; şablon ne kadar nitelikliyse başarım o kadar iyidir; doğrulama benzerlik eşiğiyle yapılır; güvenlik ve gizlilik kaygıları vardır. Model tabanlı kayıtta veri toplanır, ön işlenir, öznitelik çıkarma ve seçmeden geçer ve bir model kurulur; öznitelikler ne kadar nitelikliyse başarım o kadar iyidir; veri boyutu, eğitim süresi, model boyutu ve saldırılara dayanıklılık kaygıları vardır (ekrandan, 01:20:00).
- **Doğrulama (verification):** Giriş anında (at the point of entry) ya da oturum boyunca sürekli (continuously through the usage session) yapılabilir. Sürekli doğrulamada sıklık dikkatle seçilmelidir: çok sık doğrulama ayrı bir sorun, çok seyrek doğrulama başka bir sorun doğurur. Doğrulama periyodu $t_o = t_d + t_p + t_c$ (veri toplama, işleme ve sınıflandırma süreleri), sıklık $f_{req} = 1/t_o$'dır.
- **Akıllı telefon yetenekleri (ekrandan, 01:25:00):** İncelenen sistemlerin çoğu geliştirme araçlarına erişimin kolaylığı nedeniyle Android üzerinde gerçekleştirilmiştir. Telefonların hesaplama ve bellek gücü model çıkarımına (inference) yeter, ama kayıt aşaması sunucu tarafında eğitim gerektirebilir. Telefonlardaki hazır yöntemler çoğunlukla giriş anı düzeyindedir. Slayta göre sürekli örtük doğrulamanın ulaşması gereken standarda örnek, Avrupa Birliği'nde FAR = %0,01'dir.
- **Hareket ve yürüyüş tabanlı doğrulama:** Önceki yöntem havaya imza atmaktır (air-written signature). Bu yöntem giriş anı doğrulaması olarak çalışır, gizli, şeffaf ve sürekli değildir. Telefonla hareket tabanlı imza omuz üstünden izlemeyi (shoulder surfing) önler, ama kullanıcı katılımı ve ezber gerektirir. Açık sorunlar: güç tüketimi, hesaplama ve bellek yükü, saldırılar (hareketi gözleyip taklit etme, sensör tabanlı yan kanal çıkarım saldırıları) (ekrandan, 01:30:00). Yürüyüş tabanlı doğrulamada eskiden kamera ile bilgisayarla görme kullanılırken sonra yalnız sensörlere geçilmiştir. Yürüme döngüsü (cycle) ile ya da makine öğrenmesiyle tespit edilir; analiz zaman aralıkları, frekanslar ya da ikisi birlikte kullanılarak yapılır. Sorunlar: sensör konumuna göre değişen okumalar, kullanıcı dururken doğrulama yapılamaması, eğitimdeki ve kullanım anındaki yürüyüş biçiminin farklı olmasıyla düşen doğruluk ve yüksek EER değerleri.
- **Dokunma, ses ve çok modlu doğrulama:** Dokunma tabanlı yöntem; dokunma, kaydırma, iki parmakla yakınlaştırma gibi etkileşimlere dayanır; tuş vuruşu dinamiğinden farkı girdi türüdür. Antal ve arkadaşları kaydırma öznitelik uzayını dokunma süresi, yörünge uzunluğu, ivme, ortalama hız, basınç, dokunma alanı ve yerçekimi okumalarıyla genişletmiş; 40 kullanıcıyla Random Forest ile %0,004 EER bildirmiştir (ekrandan, 01:50:00). Ses tabanlı yöntemde spektral öznitelikler ayırt edicidir (Reynolds); SVM ve Gauss karışım modelleri erişim denetimi, kişiselleştirme ve adli uygulamalarda kullanılmıştır; Zhang ve arkadaşları çapraz korelasyonla %99,34 doğruluk, Wang ve arkadaşları PCA ile SVM kullanarak %5,4 EER ve %93,5 doğruluk elde etmiştir (ekrandan, 01:55:00). Çok modlu örneklerde yüz/ses, diş görüntüsü/ses, yüz/ses/imza, dokunma/bakış ve uygulama/Bluetooth/Wi-Fi birleşimleri vardır (ekrandan, 02:00:00).
- **İyi bir sürekli doğrulama sistemi ve gelecek:** İkinci sunucunun çıkarımına göre sistem çevreye uyarlanabilir olmalı, çok faktörlü olmalı (davranışsal yanında biyometrik ya da bağlam bilgisiyle desteklenmeli), risk analizi içermeli, hangi verilerin kullanıldığını kullanıcıya şeffaf biçimde bildirmeli ve dış saldırılara dayanıklı olmalıdır. Gelecek yönler: derin öğrenme yaklaşımlarının sayısı artırılabilir; transfer öğrenme çalışmaları artırılabilir. Bulunan tek çalışmada 48 kullanıcı ve 48000 veri noktasıyla eğitilen temel model, 5 kullanıcılık bir küme için ön eğitim olarak kullanılmış ve başarımı +%9,76 artırmıştır (ekrandan, 02:05:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
