# Ders 11 Genişletilmiş Notu: Proje Önerisi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi: TÜBİTAK 1001 Formatında Proje Önerileri
- 2. Birinci Öneri: Düşük Işıklı Görüntülerin Derin Öğrenme ile İyileştirilmesi
- 3. İkinci Öneri: IoT Tabanlı Hava Temizleyici ve Verilerinin Analizi
- 4. Üçüncü Öneri: Geleneksel ve Veri Güdümlü Yol Planlamadan Hibrit Model
- 5. Dördüncü Öneri: Makine Öğrenmesi Destekli Risk Tabanlı Erişim Kontrolü
- 6. Hocanın Geri Bildirimlerinden Çıkan Genel İlkeler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi: TÜBİTAK 1001 Formatında Proje Önerileri

Bu derste yeni bir konu anlatılmadı. Öğrenci grupları, dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 (Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı) başvurusu gibi sundu. Her grubun sunumunda önerinin konusu, sorunun tanımı, literatür, özgün değer, yöntem, iş planı, risk yönetimi, yaygın etki ve bütçe gibi başvuru bölümleri yer aldı. Hoca her sunumdan sonra sorular sordu. Sorular, önerinin bir hakem karşısında ne kadar savunulabilir olduğunu ölçmeye yönelikti: özgün değer nerede, girdi ve çıktı ne, iddiaların dayanağı ne, riskler neden ortaya çıkar.

Hoca sunumları değerlendirirken yalnız içeriğe değil, önceki derslerde anlatılan sunum tekniklerine de (slayt düzeni, şekiller, tablolar, açık ve net anlatım) baktığını belirtti. Sözlü anlatımda bile muğlak ifadelerden ve "yuvarlak konuşmaktan" kaçınmak gerektiğini söyledi.

## 2. Birinci Öneri: Düşük Işıklı Görüntülerin Derin Öğrenme ile İyileştirilmesi

### 2.1 Sorun ve kullanım alanları

İlk grubun konusu karanlıkta çekilmiş görüntülerin derin öğrenme algoritmalarıyla aydınlatılmasıydı. Sunucu önce düşük ışıklı görüntünün nasıl oluştuğunu anlattı: kamera sensörü yetersiz ya da zayıf ışıkta ışığı iyi algılayamaz; ani parlaklık değişimleri ve ışık patlamaları da görüntü kalitesini düşürür. Bu görüntüler, görüntü işleme üzerinde çalışan bir model için düzgün veri sağlamaz ve öğrenmeyi başarısız kılar.

Slayttaki kullanım alanları tıbbi görüntüler, güvenlik ve askeri uygulamalardı (ekrandan, 00:10:00). Tıbbi görüntülerde (endoskopi, X-ray) karanlıkta kalan bir bölge tanıyı zorlaştırabilir. Güvenlik kameralarında karanlıkta çekilmiş görüntüden kişiyi belirlemek zordur. Askeri tarafta gece yapılan hedef işaretlemenin başarısı gündüze göre düşüktür. Günlük kullanımda ise yeni telefonlar flaş kullanmadan gece çekimini aydınlık ortamda çekilmiş gibi gösterebilmektedir.

Bu işin iki temel zorluğu vurgulandı. Birincisi renk uyumudur: aydınlatılan görüntüde aynı rengin tonları arasında uyumsuzluk oluşabilir. İkincisi görüntüde bozulmadır: özellikle arka planda belirgin bozukluklar çıkabilir.

### 2.2 Literatür: Retinex kuramı ve RetinexNet

Sunucu literatürdeki çalışmaları yıllarıyla sıraladı: Low-light CNN (2017), autoencoder kullanan Low-light Net (2017), Retinex kuramını kullanan RetinexNet (2018) ve görüntüyü yinelemeli olarak iyileştiren bir aydınlatma ağı (2020).

Retinex adı retina ve korteks kelimelerinden gelir. Kurama göre insanın görsel sistemi görüntüyü iki bileşene ayırır. **Aydınlatma** bileşeni ortam ışığının sahneyi nasıl aydınlattığını, **yansıma** bileşeni ise sahnedeki nesnelerin renk ve parlaklık özelliklerini ifade eder. Görsel sistem önce görüntünün farklı bölgelerinin parlaklıklarını karşılaştırarak aydınlatmayı tahmin eder, sonra bunu görüntüden çıkararak yansımayı tahmin eder. Aydınlatma bileşeni sahnenin ışığını gösterdiği için genellikle gri tonlu gösterilir.

RetinexNet üç aşamadan oluşur (ekrandan, 00:15:00):

- **Decomposition:** Biri normal ışıklı ($S_{normal}$), biri düşük ışıklı ($S_{low}$) görüntü alan iki Decom-Net vardır. Bunlar aslında aynı ağdır ve bazı katmanlarda ağırlık paylaşırlar (şekilde "Share weight"). Her biri görüntüden $R$ (yansıma) ve $I$ (aydınlatma) bileşenlerini çıkarır. Normal ve düşük ışıklı görüntülerde $R$ bileşenleri aynıdır, fark $I$ bileşenindedir; ağırlık paylaşımı bu ortak yapıdan yararlanmak içindir.
- **Adjustment:** Düşük ışıklı görüntünün $R_{low}$ bileşeni bir gürültü giderme işleminden geçerek $\hat{R}_{low}$ olur. $R_{low}$ ve $I_{low}$ ise Enhance-Net'e girer; bu ağ konvolüsyon ve ReLU katmanlarından oluşur ve atlamalı bağlantılar (skip connection) içerir, yani artık öğrenme (residual learning) yapar. Çıktısı $\hat{I}_{low}$ olur.
- **Reconstruction:** $\hat{R}_{low}$ ile $\hat{I}_{low}$ birleştirilerek aydınlatılmış görüntü $\hat{S}_{low}$ tahmin edilir.

> **Ders sonrası not:** Altyazıda gürültü giderme algoritmasının adı "GEM 3D" diye geçiyor; RetinexNet makalesinde yansıma bileşeni için kullanılan gürültü giderme yöntemi büyük olasılıkla BM3D'dir. Slayttaki şekilde yalnız "Denoising Operation" yazıyor.

Sunucu, sinyal-gürültü oranı temelli PSNR metriğinin yüksek olmasının iyi olduğunu ve bu model için 14,5 olduğunu söyledi.

### 2.3 Deep Lightening Network

İkinci model, özel operatörler içeren bir aydınlatma ağıydı. Düşük ışıklı görüntü önce iki konvolüsyondan geçirilir; elde edilen öz nitelikler sunumda "yeşil blok" diye adlandırıldı. Bu blok üç kola beslenir:

- İlk kolda bir LBP bloğuna girer. LBP (back projection) bloğu, Retinex kuramındaki aydınlatma bileşenini tahmin etmeye yönelik bir bloktur. Çıktısı "turuncu blok" olur.
- Yeşil ve turuncu bloklar özel bir öz nitelik birleştirme (feature aggregation) operatörüyle birleştirilip yeniden bir LBP bloğuna girer; çıktı "mavi blok" olur.
- Yeşil, turuncu ve mavi bloklar yine birleştirilip LBP'den geçirilir; çıktı "kırmızı blok" olur.

Sonunda dört blok birleştirilip bir konvolüsyon katmanına verilir, sonuç bir gama değeriyle çarpılır ve düşük ışıklı görüntüyle birleştirilerek normal ışıklı görüntü tahmin edilir. Gama çarpanı bir tür parlaklık ayarıdır: ideal değeri 1'dir, büyük olursa görüntü çok parlak, küçük olursa karanlık olur. Sunucuya göre bu modelin PSNR değeri 23,8'dir ve RetinexNet'ten daha başarılıdır.

> **Ders sonrası not:** Altyazıda model adı "Deep Lightning Network" diye geçiyor. Literatürdeki model büyük olasılıkla "Deep Lightening Network (DLN)"dir ve LBP kısaltması da "Lightening Back-Projection" anlamına gelir.

### 2.4 LLNet ve LLCNN

LLNet temelde basit bir autoencoder mimarisi kullanır. Eğitimde normal ışıkta çekilmiş görüntüler yapay olarak karartılır ve üzerine gürültü eklenir; model bu verilerle eğitilir. Aynı çalışmada önerilen ikinci yapıda işlem iki kısma ayrılır: aydınlatma kısmı yalnız karanlık görüntülerle, gürültü giderme kısmı yalnız gürültülü görüntülerle eğitilir; sonra ikisi üst üste konup karanlık ve gürültülü görüntülerle yeniden eğitilir. İki yapının performansı birbirine yakındır; bazı görüntülerde biri, bazılarında öteki öne geçer. Sunucu ortalama PSNR'nin yaklaşık 18 olduğunu ve DLN'yi geçemediğini söyledi.

LLCNN, alışılmış CNN mimarisine özel bir konvolüsyon modülü ekler (ekrandan, 00:20:00). Modülün yapısı şöyledir:

```text
Input
 ├─ Convolutional layer → ReLU → Convolutional layer
 └─ Convolutional layer
        (iki kol toplanır) → ReLU
 ├─ Convolutional layer → ReLU → Convolutional layer
 └─ (doğrudan bağlantı)
        (iki kol toplanır) → ReLU → Output
```

Bütün ağ ise "Low-light image → Convolutional layer → ReLU → Convolutional module → ... → Convolutional module → Convolutional layer → Output image" dizisidir. Sunucuya göre LLCNN'in PSNR değeri 29'dur ve anlatılan dört model içinde en başarılısıdır.

<!-- BELİRSİZ: PSNR değerleri (14,5; 23,8; 18; 29) altyazıdan alındı, slaytta görülmedi; aynı veri kümesinde ölçülüp ölçülmediği söylenmedi -->

### 2.5 Geleneksel yöntem: histogram eşitleme

Bu öğrenme tabanlı yöntemlerin yanında doğrusal ve doğrusal olmayan dönüşümler gibi geleneksel yöntemler de vardır. Grup bunlardan histogram eşitlemeyi seçti. Histogram eşitlemenin amacı görüntünün kontrastını artırmaktır. Slayttaki grafikte eşitleme öncesi histogramda pikseller belli bir aralıkta yoğunlaşmıştır ve kümülatif dağılım (CDF) S biçimlidir; eşitleme sonrası histogram tüm aralığa yayılmış, CDF doğrusala yakın hale gelmiştir (ekrandan, 00:25:00). Sonuç görüntü daha canlı ve kontrastı yüksektir. Ancak histogram eşitleme her zaman olumlu sonuç vermez; aşırı parlak ya da aşırı koyu bölgeler oluşturabilir.

### 2.6 Önerilen hibrit yöntem ve metrikler

Grubun önerisi geleneksel yöntemle yapay sinir ağını birlikte kullanmaktı. Karanlık görüntüye önce histogram eşitleme uygulanır. Histogram eşitlenmiş görüntü ile işlenmemiş orijinal görüntü, bu proje için tanımlanan bir **öz nitelik birleştirici operatöre** birlikte verilir. Bu operatör iki görüntünün her birini ayrı ayrı birden fazla konvolüsyon katmanından geçirerek öz nitelikleri çıkarır ve birleştirir. Çıkan öz nitelikler sonra CNN katmanlarına verilir ve iyileştirilmiş görüntü elde edilir.

Değerlendirme için üç metrik önerildi:

- **PSNR (tepe sinyal-gürültü oranı)** ve **SSIM (yapısal benzerlik indeksi)**: İkisi de ortalama karesel hatayla (MSE) ilişkilidir. MSE, piksel düzeyindeki farkların karelerinin ortalamasıdır. PSNR logaritmik bir ölçek kullanır; değeri ne kadar yüksekse orijinal ile işlenmiş görüntü arasındaki benzerlik ve kalite o kadar yüksektir. SSIM 0 ile 1 arasında değer alır, 1'e yaklaştıkça benzerlik artar; parlaklık, kontrast ve yapı bilgisini piksellerin kendileri ve aralarındaki ilişkiler üzerinden değerlendirir.
- **MOS (ortalama görüş puanı)**: Öznel bir ölçüttür. Çıktı görüntüleri bir kullanıcı grubuna gösterilir, her kullanıcı örneğin 1 ile 5 arasında puan verir ve puanların ortalaması alınır.

> **Ek bilgi (derste anlatılmadı):** 8 bitlik görüntüler için PSNR genellikle $\mathrm{PSNR} = 10 \log_{10} \left( \dfrac{255^2}{\mathrm{MSE}} \right)$ dB olarak tanımlanır; MSE küçüldükçe PSNR büyür. Hoca bu sunumda metrik formüllerinin slaytta verilmesi gerektiğini söyledi; formül bu nedenle hatırlatma olarak eklendi.

### 2.7 Hocanın soruları ve geri bildirimi

Hoca önerilen yöntemin şekline döndü ve histogram eşitlenmiş görüntünün "konvolüsyon katmanına" girdiğinin yazılmasını eleştirdi. Bir konvolüsyon katmanı ile bir CNN aynı şey değildir: görüntüye tek bir filtreyle iki boyutlu konvolüsyon da uygulanabilir. Kastedilen bir derin öğrenme ağıysa, şekilde ayrı bir CNN olarak çizilmesi gerekirdi.

Hoca ikinci olarak literatürün neden en gelişmiş yöntemden en basit yönteme doğru sıralandığını sordu. Grup, kendi önerisinde histogram eşitlemeyi kullandığı için onu en sona bırakıp akılda kalmasını istediğini söyledi. Hoca tarihsel ve basitlik sırasına göre bakıldığında histogram eşitlemenin önce gelmesinin daha doğal olduğunu belirtti.

Üçüncü olarak, anlatılan yöntemlerin her biri karanlık bölgeleri azaltmak için zaten ayrı ayrı kullanıldığına göre, önerinin yeniliğinin bunların hibrit kullanımı olup olmadığını sordu; grup bunu doğruladı: hem geleneksel hem öğrenme tabanlı yöntemin avantajını birlikte kullanmak. Grup ayrıca bu tür yöntemlerin göğüs X-ray görüntülerinden COVID tespiti gibi çalışmalarda da kullanıldığını ekledi. Hoca bunun bilindiğini, ancak bir 1001 önerisi bağlamında ne kadar yenilik ve özgün değer taşıdığının ayrıca düşünülmesi gerektiğini söyledi.

Hoca son olarak slaytlardaki eksikleri sıraladı: kullanılan metriklerin formülleri verilmeli, PSNR ve SSIM'in hangi değer aralığında iyi sayıldığı yorumlanmalı ve literatürdeki çalışmaların bu metriklerle hangi başarıları elde ettiği gösterilmelidir.

## 3. İkinci Öneri: IoT Tabanlı Hava Temizleyici ve Verilerinin Analizi

### 3.1 Amaç ve mimari

İkinci grubun önerisi, nesnelerin interneti (IoT) tabanlı bir hava temizleyici sistemi kurmak ve sistemden elde edilen verileri makine öğrenmesiyle analiz etmekti. Gerekçe olarak ofis, okul ve ev gibi kapalı ortamlarda toz, duman ve temizlik malzemelerindeki kimyasalların hava kalitesini düşürdüğü; pencere açarak havalandırmanın ise dışarıdaki karbonmonoksit, azot oksitleri ve karbondioksit gibi gazlara maruz bırakabileceği söylendi.

Slayttaki proje amacı şuydu: nesnelerin interneti tabanlı, uzaktan kontrol edilebilir monitör içeren, uydu üzerinden sisteme güncelleme yapılabilen, farklı cihazlarla güvenli iletişim kurabilen, sensörleri sayesinde veri toplayabilen ve toplanan verilerin analiz edildiği bir hava temizleyici sistemi oluşturmak (ekrandan, 00:30:00).

Mimaride hava temizleyici cihaz, ortamdaki hava kalitesi sensörleri, güvenlik servisi, OTA güncelleme servisi ve bulutta cihaz durumunu tutan bir hizmet bulunur. Proje adımları fiziksel cihazların kurulması, OTA ve güvenlik servisinin kurulması, izleme ekranı ve API Gateway kurulması ve son olarak sensör verilerinin makine öğrenmesiyle analizi olarak verildi.

### 3.2 Bileşenler

- **Sensörler:** Havadaki toz miktarını, karbondioksit seviyesini ve amonyak, azot oksitleri, alkol, sülfür, benzen, su buharı, duman gibi gazları ölçen sensörler. Toplanan veriler analiz için sisteme gönderilir.
- **Cihaz durumu hizmeti (device shadow):** Amazon'un bu hizmeti cihazın durumunu, cihaz o an bağlı olsun ya da olmasın, diğer uygulama ve hizmetlerin kullanabileceği biçimde bulutta tutar. Bağlantı kesildiğinde veriler saklanır, bağlantı gelince buluta aktarılıp güncellenir.
- **OTA (Over The Air) servisi:** Kablosuz güncelleme servisidir. Slaytta "bu servis sayesinde cihazlarla bağlantı olmasa bile şebeke, uydu yoluyla cihazların güncellenmesinin yapılabilmesi sağlanmaktadır" yazıyordu ve örnek olarak bir uydu alıcısının "Uydudan Güncelleme" ekranı gösterildi (ekrandan, 00:35:00). Güncelleme Wi-Fi, uydu ya da şebeke üzerinden yapılabilir. Yararı, sorunlu cihazı servise göndermek yerine uzaktan hızlıca güncelleyebilmektir; elektrikli otomobillerde de kullanılır.
- **Güvenlik servisi:** IoT cihazlarını denetleyen, kimliklerini doğrulayan, anomalileri tespit edip uyarı üreten, kötü amaçlı IP'lerden gelen trafiği ve ani trafik artışlarını izleyen, güvenlik açıklarını ve yetkisiz cihaz erişimini tespit eden bir sistem.
- **İzleme (monitoring) ekranı:** Kullanıcının cihaz verilerini herhangi bir cihaza bağlı kalmadan web arayüzünden izleyebilmesi; sunucu ve trafik kayıtlarının takibi.
- **API Gateway:** Slayttaki tanıma göre istemcilerden gelen isteklerle mikro servisler ve arka uç yazılımlar arasında bulunan bir yönetim aracıdır; istekleri uygun sunuculara iletir, arka plandaki yazılımların ve mikro servislerin yönetimini kolaylaştırır (ekrandan, 00:40:00). Bulut tabanlı dağıtık sistemde kimlik doğrulama ve yönlendirme için gereklidir.

### 3.3 Veri analizi

Toplanan verilerle örneğin hava kirliliğinin hangi saatlerde ya da aylarda arttığı bulunabilir; sistem bu dönemlerde daha güçlü çalıştırılıp diğer dönemlerde uyku moduna alınarak enerji tasarrufu sağlanabilir. Verilerin birbiriyle ilişkisi (örneğin kullanım süresi ile kullanıcıların yaş dağılımı) incelenebilir. Bunun için korelasyon, dağılım grafikleri ve standart sapma gibi klasik istatistik yöntemler; tahmin için de makine öğrenmesi yöntemleri önerildi.

### 3.4 Hocanın soruları ve geri bildirimi

Hoca önerinin özgün değerinin görünmediğini söyledi. Literatürde şimdiye kadar neler yapıldığı sunulmamış, eksik görülen nokta ve önerinin bu eksiğe katkısı anlatılmamıştı. Bu sunumun bir ders sunumu değil, bir 1001 başvurusu olarak düşünülmesi gerektiğini; özgün değere yer verilmeyen bir önerinin buna göre değerlendirileceğini belirtti.

İkinci eleştiri girdi-çıktı tasarımının olmamasıydı: projede hangi verilerin girdi olarak alınacağı ve ne çıktı üretileceği slaytta görsel olarak gösterilmeliydi. Hoca birçok şeyin slaytta muğlak kaldığını, bir hakemin karşısında bunların soruya yer bırakmayacak biçimde yazılmış olması gerektiğini söyledi.

## 4. Üçüncü Öneri: Geleneksel ve Veri Güdümlü Yol Planlamadan Hibrit Model

### 4.1 Problem ve proje özeti

Üçüncü grubun önerisi "Geleneksel Yol Planlama Algoritmalarının Veri Güdümlü Yol Planlama Algoritmaları ile Karşılaştırılarak Hibrit Bir Modelin Ortaya Çıkarılması" başlığını taşıyordu (ekrandan, 00:45:00). Slayttaki proje özeti şu maddelerden oluşuyordu (ekrandan, 00:50:00):

- Geleneksel yol planlama algoritması ve veri güdümlü yol planlama algoritmaları
- İki yaklaşım arasındaki performans farkları
- Veri güdümlü algoritmanın geleneksel yol planlama algoritması ile birleştirilerek doğruluk tahmininin iyileştirilmesi
- Karşılaştırma ve performans ölçümleri testleri

Sunucu A noktasından B noktasına gitme probleminin bilgisayar biliminin uzun süredir çalıştığı bir problem olduğunu anlattı. İlk çözümler Dijkstra ve A* gibi graf tabanlı yöntemlerdir. Durum uzayı büyük problemlerde bunların hesaplama maliyeti çok yükseldiği için örnekleme tabanlı yöntemlere geçilmiştir; ilk örneği RRT (1990'lar), sonra RRT* (2012 civarı, MIT) gelmiştir. Hesaplama gücünün artması, verilere ve sensörlere erişimin kolaylaşmasıyla veri güdümlü yöntemler de birçok konuda geleneksel yöntemlerin önüne geçmeye başlamıştır. Bugün ikisinin de artı ve eksileri vardır: veri güdümlü yöntemler daha önce karşılaşılmamış durumlarda esneklikleriyle, geleneksel yöntemler ise bilinen problemlerdeki sağlamlık ve güvenilirlikleriyle öne çıkar. Projenin fikri, iki yaklaşımı önce kendi içinde, sonra birbiriyle karşılaştırıp güçlü yönlerini birleştiren bir hibrit model önermektir.

### 4.2 Özgün değer ve maliyet fonksiyonu

Grup literatürde hem geleneksel hem veri güdümlü yöntemleri birleştiren hibrit modellerin zaten önerildiğini, bu çalışmaların iki noktada ayrıştığını gördüğünü söyledi: üzerinde çalışılan araç (robotlar, insansız hava araçları, fabrika içi insansız kara araçları, otonom arabalar) ve kullanılan maliyet fonksiyonu. Grup araç olarak otonom aracı seçti ve fizibilite açısından simülasyon ortamında çalışmaya karar verdi. Literatürdeki çalışmalar 3-4 bileşenli maliyet fonksiyonları kullanırken grup yedi bileşeni birleştiren bir maliyet fonksiyonu önerdi (ekrandan, 00:55:00):

$$C_{total} = \frac{\sum_{1}^{N} \left( w_T J_T + w_A J_A + w_J J_J + w_Y J_Y + w_{LC} J_{LC} + w_V J_V + w_D J_D \right)}{N}$$

Slayttaki bileşenler:

- $J_T$: zaman maliyeti
- $J_A$: ivme maliyeti
- $J_J$: sarsım maliyeti
- $J_Y$: savrulma oranı maliyeti
- $J_{LC}$: yol merkezine mesafe maliyeti
- $J_V$: hız farkı maliyeti
- $J_D$: engele yakınlık maliyeti

Slaytta tanımlanan değişkenler: $t_0$ başlangıç zamanı, $t_f$ bitiş zamanı, $a$ ivme, $\dot{a}$ sarsım (ivmenin türevi), $\psi$ savrulma oranı, $d$ yol merkezine mesafe, $v_{des}$ hedeflenen hız, $v_{tf}$ final hız, $d_{min}$ aracın bir engelle minimum mesafesi, $w_{dist}$ ağırlık parametresi. Sunucu bileşenleri zaman, yolcu konforu (ivme, sarsım, savrulma), otoyolda yol merkezine mesafe, planlanan hıza uyum ve engellerden uzak durma olarak gruplandırdı. Bileşenlerin ayrıntılı tanımlarının raporda verildiği söylendi.

Grup, projenin sona ulaşamaması durumunda da her ara çıktının anlamlı olmasını hedeflediğini belirtti: yöntemlerin kendi içinde karşılaştırılması ve maliyet fonksiyonuna en uygun olanların seçilmesi, bir programlama dilinde gerçeklenmesi, aracı planlanan yolda sürmek için literatürden PID yapısında bir kontrolcü alınması, simülasyon ortamının kurulması, yöntemlerin karşılaştırılması ve sonunda güçlü yönleri birleştiren hibrit modelin ortaya konması.

### 4.3 Geleneksel yol planlama algoritmaları

Geleneksel algoritmalar üç başlıkta toplandı:

- **Graf tabanlı algoritmalar:** Küçük ve engelsiz ortamlarda iyi çalışır, ancak büyük ve engelli ortamlarda performansları düşer, çünkü gidilen her nokta için maliyet hesabı yapan kaba kuvvete yakın bir arama yürütürler. En yaygın örnek A*'dır: bulunulan noktanın çevresindeki noktalar için, başlangıçtan o noktaya olan maliyet ile o noktadan hedefe olan uzaklık toplanarak bir maliyet fonksiyonu kurulur; graf bu şekilde genişletilir ve maliyeti en düşük yol planlanır.
- **Potansiyel alan tabanlı algoritmalar:** Hedef noktası çekici vektör, engeller itici vektör olarak alınır; ikisinin bileşke vektörü hesaplanarak güvenli bir yol izlenir.
- **Örnekleme tabanlı algoritmalar:** Ortamdan örnek noktalar alınır ve bu noktalar arasında geçişlerle hedefe ulaşılır. En yaygın örnek RRT*'dır: başlangıçtan itibaren rastgele noktalar seçilir ve ağaç hedefe doğru büyütülür. Gerçek zamanlı çalışır ve süre sonsuza giderken en iyi yolu bulduğu varsayılabilir; pratikte zaman ya da enerji sınırıyla çalıştırılır. Grup karşılaştırma için RRT* kullanmayı hedefledi.

### 4.4 Veri güdümlü yol planlama

Veri güdümlü olmak, algoritmanın çalışırken çevre sensörlerinden ya da internet tabanlı bilgilerden gelen verilerle karar vermesi demektir. Sunucunun örneği: hiçbir sensöre bakmadan otomobile "sağa git" demek veri güdümlü değildir; mesafe sensöründen önde duvar olduğunu anlayıp sağa gitmek veri güdümlüdür.

Veri güdümlü planlama iki başlıkta incelendi (ekrandan, 01:00:00):

- **Küresel rota planlama:** Rotayı planlarken çevredeki düğümlerden hangisine gidileceğinin hesaplandığı adımdır. Coğrafi bilgi sistemi ve araç sensörlerinden gelen verilerle düğümlere maliyet atanır; hesap dinamik programlama yaklaşımıyla elde edilmiş bir maliyet fonksiyonuyla yapılır. Slayttaki örnek maliyet fonksiyonu bir makaleden alınmıştı: $C(s, s_a) = \alpha_m \bar{m}_{s,s_a} + \alpha_d d_{s,s_a}$. Sunucunun açıklamasına göre katsayılardan biri yapay sinir ağıyla eğitilmiş modelin bulduğu ölçek katsayısıdır (dolaylı olarak sensör verisinin çıktısı); $\bar{m}$ eğime göre atanmış arazi geçiş zorluğudur (eğim yüksekse geçiş zor, maliyet yüksek). İncelenen makalede coğrafi bilgi sisteminden örneğin toprağın nemi alınıyor, yokuş aşağı senaryolarda düğüme gidip gitmemeye karar veren durum makineleri kullanılıyordu. Slayttaki şekilde kenarları ağırlıklı bir graf üzerinde küresel rotaya ait düğümler işaretlenmişti.
- **Yerel rota planlama:** Gidilmesine karar verilen düğüm ile bulunulan düğüm arasındaki en kısa yolun çizilmesidir. Örneğin S düğümünden A, B ve C'ye gitme maliyetleri hesaplanıp C'ye gidilmesine karar verildiyse, yerel planlama S'den C'ye olan yörüngeyi çizer. Literatürde bunun için bir yörünge planlama durum makinesi, ardından hareketi gerçekleyen doğrusal olmayan geri beslemeli bir kontrolcü kullanıldığı söylendi.

### 4.5 Gerçekleme dili, simülasyon ve iş planı

Gerçekleme dili için Python, C ve C++ karşılaştırıldı. Algoritma bir araçta, maliyeti düşük donanımda çalışacağı için donanıma yakın, yüksek performanslı kod yazılabilen bir dil gerekiyordu; bu açıdan C ve C++ öne çıktı. Grup çalışmasında aynı modüllerin ve fonksiyonların paylaşılacağı düşünülerek nesne tabanlı bir dil, hazır kütüphanelere ihtiyaç duyulacağı düşünülerek de kütüphanesi zengin bir dil istendi. Yüksek performans ve modüler yapı gerekçesiyle ilk aşamada bir dil seçildi. <!-- BELİRSİZ: seçilen dil altyazıda açıkça duyulmuyor; nesne tabanlılık ve kütüphane ölçütlerinde "Python ve C++" öne çıkıyor, simülasyon kısmında ROS'un C++ arayüzü vurgulanıyor; seçimin büyük olasılıkla C++ olduğu düşünülüyor -->

Simülasyon ortamı olarak ROS Gazebo seçildi (ekrandan, 01:05:00). Gerekçeler: ROS'un C++ arayüzüyle simülasyona hakim olmak, modüler yapısı sayesinde sensörleri kolayca ekleyip çıkararak test durumlarını genişletmek ve aynı test senaryosunu aynı koşullarda tekrar tekrar koşturarak performans testi yapabilmek.

İş planı 24 ay olarak verildi: algoritma seçimi (1-2 ay), seçilen geleneksel algoritmanın gerçeklenmesi, veri güdümlü algoritmanın gerçeklenmesi, bunun için sensör ve bulut tabanlı veri setinin hazırlanması, uygun yapay zeka modelinin kurulup eğitilmesi, hibrit algoritmanın sentezlenmesi, kontrolcünün literatürden alınması ve simülasyonda karşılaştırma.

### 4.6 Risk yönetimi ve yaygın etki

Slayttaki riskler ve sunumda söylenen B planları şunlardı (ekrandan, 01:15:00):

| Risk | Önerilen çözüm (sözlü) |
|---|---|
| Seçilen geleneksel yol planlama algoritmasının simülasyon ortamında gerçeklenememesi | Başka bir geleneksel algoritmanın seçilmesi |
| Veri güdümlü algoritmada coğrafi bilgi sistemi verilerinin bulunamaması | Modelin yalnız sensör verileriyle beslenmesi |
| İki algoritmayı gerçekleştirecek ortak kontrolcü yapısının kurulamaması | Geleneksel algoritmaya uygun kontrolcü kurulabilen bir veri güdümlü algoritmanın seçilmesi |
| Simülasyon ortamında test senaryosunun gerçeklenememesi | Gerçek dünya deneyleri (daha gerçekçi ama maliyeti ve riski yüksek olduğu için en kötü durumda) |

Yaygın etki olarak simülasyon testlerinin herkese açık sunumu, geliştirilen veri güdümlü algoritmanın tanıtımı ve projenin son aylarında Teknofest gibi yarışmalara katılan üniversite öğrencilerine yönelik bir çalıştay planlandı. Slayttaki çıktı tablosunda çalıştay sayesinde proje bilgi birikiminin öğrencilere aktarılacağı ve öğrencilerin araştırmayı pratiğe geçirmesinin hedeflendiği yazıyordu (ekrandan, 01:10:00).

### 4.7 Hocanın soruları ve geri bildirimi

Hoca önce önerilen aracın nasıl bir araç olacağını, fiziksel özelliklerini sordu. Grup simülasyon ortamının sunduğu standart bir araba modelini kullanacağını, araç modeli olarak genelde bisiklet modelinin (bicycle model) kullanıldığını, tekerlek ve dingil mesafesi gibi parametreler girildikten sonra modelin sonucu çok ayrıştırmayacağını düşündüğünü söyledi.

Ardından risk tablosundaki ilk riske döndü: seçilen algoritma neden simülasyonda gerçeklenemesin? Kodu mu yazılamayacak, başka bir neden mi var? Hoca "uyum sağlamaması" gibi genel bir cevabın yeterli olmadığını, nedenin somut olarak söylenmesi gerektiğini vurguladı. Her algoritma her dilde yazılabilir; örneğin Rosetta Code sitesinde birçok algoritmanın yüzlerce programlama dilinde gerçeklemesi bulunur. Başka bir grup üyesi riskin asıl kaynağını açıkladı: RRT*'ın informed RRT* gibi karmaşık türevlerinden biri seçilirse, girdilerin, çıktıların ve kontrolcüye aktarımın yazılması planlanan iki aylık sürede bitmeyebilir; bu durumda gerçeklemesi daha kolay bir geleneksel yönteme geçilecektir. Hoca bu sürenin kod yazma süresi mi yoksa algoritmanın hesaplama karmaşıklığından kaynaklanan çalışma süresi mi olduğunu sordu; grup kendi yazma süresini kastettiğini söyledi.

> **Hocanın vurgusu:** Risk yönetimi A planı, B planı demektir ve "kafadan yazılmaz". Her risk için neden ortaya çıkabileceği açıkça gerekçelendirilmelidir.

## 5. Dördüncü Öneri: Makine Öğrenmesi Destekli Risk Tabanlı Erişim Kontrolü

### 5.1 Konu ve özgün değer

Son grubun önerisi makine öğrenmesi destekli, risk tabanlı bir erişim kontrol ürünüydü. Slayttaki anahtar kavramlar yapay zeka, makine öğrenmesi, erişim yönetimi ve Zero Trust mimarisiydi (ekrandan, 01:20:00). Proje, siber güvenlikte yükselen Zero Trust (sıfır güven) yaklaşımının merkezindeki erişim kontrolüne yapay zekayı entegre etme fikrinden çıkmıştı. Amaç, kural setleriyle yönetilen risk tabanlı erişim kontrol ürünlerini bir adım ileri götürerek elle yapılan işlemleri ortadan kaldıran ve kendini sürekli güncelleyen bir makine öğrenmesi modelini merkeze almaktı.

Özgün değer olarak her çalışanın çalışma düzeninin öğrenilmesi ve anomalilerin sabit bir kurala göre değil, o çalışana özgü öğrenilmiş davranışa göre değerlendirilmesi gösterildi. Grup bunun COVID-19 sonrası yaygınlaşan hibrit çalışmada çalışanları sabit kurallarla kısıtlamadan güvenli çalışmalarını sağlayacağını, elle yapılan operasyonların kalkmasıyla da operasyonel maliyeti düşüreceğini savundu.

### 5.2 Amaçlar ve yöntem

Amaçlar: bilgi güvenliğini artırmak (doğru kullanıcının doğru kaynağa erişmesi, bilginin yanlış yerde kullanılmasının önlenmesi), erişim yönetimini otomatikleştirmek (kimlik doğrulama ve yetkilendirmenin otomatikleşmesi, insan hatasının azalması), kullanıcı deneyimini iyileştirmek ve sağlık, finans gibi düzenlenmiş sektörlerde veri güvenliği düzenlemelerine uyumu sağlamak. Hedefler arasında risklerin ve erişim izinlerinin otomatik belirlenmesi, izinlerin anlık değiştirilmesi ve izlenmesi vardı.

Slayttaki yöntem sekiz adımdan oluşuyordu (ekrandan, 01:25:00):

1. **Problem alanını belirleme:** Hangi alana (finans, sağlık, e-ticaret vb.) odaklanılacağının ve ürünün hangi verileri kullanacağının belirlenmesi; hangi verilerin toplanacağını ve hangi modellerin kurulacağını belirler.
2. **Veri toplama:** Müşteri profilleri, işlem geçmişi, sistem kayıtları, kullanıcı davranışları gibi kaynaklardan veri toplanması.
3. **Veri ön işleme:** Verilerin düzenli hale getirilmesi, eksik verilerin tamamlanması, aykırı verilerin düzeltilmesi ve gürültünün azaltılması.
4. **Model oluşturma:** Sınıflandırma, kümeleme, regresyon ya da derin öğrenme gibi türlerde model kurulması.
5. **Model eğitimi:** Eğitim verilerinin modelin doğru çalışmasını sağlayacak biçimde seçilmesi ve hazırlanması.
6. **Model testi ve doğrulama:** Modelin doğru çalışıp çalışmadığının ve gerçek dünya verileriyle başa çıkıp çıkamayacağının sınanması.
7. **Ürün geliştirme:** Modelin bir kullanıcı arayüzü ve diğer bileşenlerle ürüne entegre edilmesi.
8. **Ürün yayını ve bakım:** Ürünün yayınlanması, sürekli bakımı ve yeni verilerle modelin güncellenmesi.

### 5.3 Proje yönetimi

İş-zaman çizelgesi 27 ay olarak planlandı. Slayttaki tabloda iş paketleri, başarıya katkı oranları ve aylar şöyleydi (ekrandan, 01:30:00):

| İP | İş paketi | Önem (%) | Aylar |
|---|---|---|---|
| 1 | Verinin toplanması ve işlenebilir hale getirilmesi | 22 | 1-5 |
| 2 | Veri setinin incelenmesi ve eğitime hazır hale getirilmesi | 15 | 6-7 |
| 3 | Makine öğrenmesi için modelin oluşturulması | 13 | 8-10 |
| 4 | Oluşturulan öğrenme modelinin analizi | 12 | 10 |
| 5 | Oluşturulan öğrenme modelinin optimizasyonu | 11 | 10-15 |
| 6 | Modelin canlı ortamdaki veri ile analizi ve optimizasyonu | 17 | 16-24 |
| 7 | Ürünün canlı ortama entegrasyonu | 10 | 22-27 |

Oranların toplamı %100'dür. Grup en önemli kısmın veri toplama olduğunu, bu yüzden ona en yüksek oranı ve beş ay verdiğini söyledi. Üçüncü iş paketinin hedefi kullanıcıları risk seviyelerine göre doğru sınıflandıran bir model geliştirmek; dördüncüsünün modelin performansını değerlendirmek ve hiperparametre ayarı yapmak; beşincisinin modeli optimize etmekti. Başarı ölçütleri olarak doğruluk (accuracy), kesinlik (precision), duyarlılık (recall) ve F1 puanı verildi. Altıncı iş paketinde modelin gerçek verilerle test edileceği, beklenen sonuca ulaşılamazsa üçüncü ya da dördüncü pakete dönüleceği için dokuz aylık esnek bir süre bırakıldığı söylendi; test örnekleri olarak şüpheli davranışta erişimin kısıtlanması, düşük yetkili bir kullanıcının yüksek düzeyli veriye erişmeye çalışması gibi senaryoların sahte (mock) verilerle denenmesi anlatıldı.

### 5.4 Risk yönetimi

Slayttaki riskler yorumlanabilirlik eksikliği, eğitim verilerinde yanlılık, düşman (adversarial) saldırılar ve veri gizliliğiydi (ekrandan, 01:35:00). Önerilen önlemler:

- Yorumlanabilirlik için karar ağaçları ya da kural tabanlı sistemler gibi yorumlanabilir makine öğrenmesi tekniklerine öncelik vermek.
- Yanlılığı azaltmak için eğitim veri setini dengeli ve dikkatli düzenlemek.
- Saldırılara karşı giriş doğrulama ve anomali tespiti; aykırı değer tespiti ve model çıktısının beklenen kalıplardan saptığını yakalayan mekanizmalar.
- Veri gizliliği için şifreleme ve erişim kontrolleri; modelin hassas verilerden öğrenebilmesi için diferansiyel gizlilik gibi teknikler.

### 5.5 Etkiler ve bütçe

Grup projenin etkilerini ekonomik, ticari, sosyal ve bilimsel/akademik başlıklarda anlattı (ekrandan, 01:40:00): şirketlerin güvenlik risklerini ve finansal kayıplarını azaltma, yasal yaptırım ve itibar kaybını önleme, iş sürekliliğini artırma (ISO 27001 bilgi güvenliği yönetim sistemiyle ilişkili olarak), müşteri verilerinin güvenli saklanması, kullanıcıların çevrim içi işlemlere güveninin artması, bilgi güvenliği kültürünün gelişmesi ve makine öğrenmesi ile siber güvenlik alanlarında yeni araştırmalara kapı açma. Başvuru formundaki etki tablosu toplumsal/kültürel, ekonomik ve ulusal güvenlik etkisi başlıklarını içeriyordu (ekrandan, 01:45:00). Ulusal güvenlik açısından olumlu taraf yetkisiz erişim girişimlerinin tespiti, olumsuz taraf ise makine öğrenmesiyle erişim kararı vermenin önyargı, ayrımcılık ve yanlış pozitif/negatif riskleriydi.

Bütçe tablosunda TÜBİTAK'tan talep edilen katkı şöyleydi (ekrandan, 01:50:00):

| Kalem | Tutar (TL) |
|---|---|
| Makine ve teçhizat giderleri | 167.996 |
| Sarf giderleri | 360 |
| Hizmet alımları | 91.870,24 |
| Seyahat giderleri | 15.680 |
| Toplam | 275.906,24 |

Toplam: $167996 + 360 + 91870{,}24 + 15680 = 275906{,}24$ TL (python ile doğrulandı). Grup bulut sunucu seçeneğini de incelediğini, ancak döviz kuru nedeniyle maliyetin bütçeyi çok şişirdiğini görünce taşınabilir bilgisayar, bulut depolama ve bulut geliştirme ortamı seçeneğine geçtiğini anlattı.

### 5.6 Hocanın soruları ve geri bildirimi

Sunumun bir yerinde güvenlik önlemlerinin sorunların yalnız yüzde 20'sine karşılık geldiği, kalanın sosyal mühendislik ve insan hatasından kaynaklandığı söylenmişti. Hoca bu oranın bilimsel bir dayanağı olup olmadığını sordu ve cümlenin "inanır mısınız" diye başlamasının bilgiyi inandırıcılıktan uzaklaştırdığını, bir TÜBİTAK önerisinde bu tür bir üslubun hakem tarafından olumsuz karşılanacağını belirtti.

Hoca ardından risk yönetimi başlığında neyin riskinin yönetileceğine dair somut bir şey göremediğini ve yöntem bölümünde ayrıntıların eksik olduğunu söyledi: girdi ne, çıktı ne, makine öğrenmesi hangi veri üzerinde ve nasıl kullanılacak? Problem alanında sağlık yazıldığı için sağlık verisi (örneğin MR görüntüsü) verilirse ne olacağını sordu. Grup sağlık örneğinin müşteri profilini anlatmak için verildiğini açıkladı: bir bilişim çalışanı günün her saatinde bağlanıyor olabilir, bir sağlık çalışanı ise belirli saatlerde belirli bağlantılar kurar.

Hoca verinin türünü sordu. Grup sunuculara bağlanıldığında oluşan ve merkezi güvenlik izleme (SIEM) ürünlerine iletilen syslog kayıtlarını verdi. Hoca "yapısal veri" ile ne kastedildiğini tanımlamalarını istedi; grup bu kayıtların bağlantı zamanını, bağlanılan sunucuyu, kullanıcı adını ve kaynak IP adresini içerdiğini, çıktının da bu kayıtlara göre hesaplanan kullanıcı risk skoru olacağını söyledi.

> **Hocanın vurgusu:** En basit sınıflandırma problemini anlatan bir ders slaytında bile girdiler ve çıktılar vardır. Çıktı kategorik ise sınıflandırma, sayısal ise regresyon problemi olur. Bir öneride "şunlar girdidir (örneğin kullanıcı adı, bağlandığı şehir, IP adresi), çıktı da risk skorudur (riskli, az riskli ya da yüzde olarak)" diye açıkça yazmak gerekir.

Hoca beş ay boyunca toplanacak verinin niteliğinin hem slaytta hem raporda belirtilmesi gerektiğini söyledi. TÜBİTAK 1001'in amacının mevcut yöntemlerden daha özgün nitelikleri olan ve farklı başarı ölçütleriyle değerlendirilebilen bir ürün ya da çıktı ortaya koymak olduğunu hatırlattı. Bir mühendislik önerisinde verinin nereden geleceği ve modelin girdisi ile çıktısı somut olarak gösterilmezse, konu ne kadar güzel olursa olsun önerinin en önemli unsuru eksik kalır.

## 6. Hocanın Geri Bildirimlerinden Çıkan Genel İlkeler

Dört sunumdaki sorular bir araya getirildiğinde, iyi bir araştırma projesi önerisi için şu ilkeler öne çıkar:

- **Özgün değer literatürle kurulur.** Literatürde ne yapıldığı, hangi eksik görüldüğü ve önerinin bu eksiği nasıl kapattığı açıkça yazılmalıdır. Var olan yöntemlerin birleştirilmesi öneriliyorsa bunun neden yeni olduğu savunulmalıdır.
- **Girdi, çıktı ve veri kaynağı somut olmalıdır.** Özellikle makine öğrenmesi önerilerinde hangi verinin nereden toplanacağı, modelin girdisi ve çıktısı ve problemin türü (sınıflandırma ya da regresyon) belirtilmelidir. Girdi-çıktı tasarımı görsel olarak gösterilmelidir.
- **Metrikler formülüyle ve yorumuyla verilir.** Hangi değerin iyi sayıldığı ve literatürde hangi sonuçların elde edildiği karşılaştırma için sunulmalıdır.
- **Şekillerde terimler doğru kullanılır.** Örneğin bir CNN, "konvolüsyon katmanı" diye adlandırılmamalıdır.
- **Literatür mantıklı bir sırayla sunulur.** Basit ve eski yöntemden gelişmiş yönteme doğru sıralama okuyucunun takibini kolaylaştırır.
- **Riskler gerekçelendirilir.** Her riskin neden ortaya çıkabileceği ve B planı somut olarak yazılır.
- **İddialar kaynaklı ve tarafsız üslupla verilir.** Sayısal bir oran bilimsel bir kaynağa dayanmalı; "inanır mısınız" gibi ifadelerden kaçınılmalıdır.
- **Slayt hakemin sorusunu önceden cevaplamalıdır.** Muğlak ve yuvarlak ifadeler, hakem karşısında önerinin zayıf görünmesine yol açar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:58): Önerilen yöntemin şeklinde histogram eşitlenmiş görüntünün "konvolüsyon katmanına" girdiği yazılmış. Bu doğru bir ifade midir?

> **Cevap (derste verildi):** Hayır, yanıltıcıdır. Görüntüye tek bir filtreyle iki boyutlu konvolüsyon uygulamak da mümkündür ve bu bir konvolüsyon işlemidir. Kastedilen çok katmanlı bir derin öğrenme ağıysa, şekilde ayrı bir CNN olarak çizilmeli ve öyle adlandırılmalıdır.

**Soru 2** (derste sözlü, 00:26:19): Literatürdeki yöntemleri neden en gelişmişten en basite doğru sıraladınız?

> **Cevap (derste verildi):** Grup, kendi önerisinde kullandığı histogram eşitlemeyi akılda kalsın diye en sona bıraktığını söyledi. Hoca, tarihsel ve basitlik sırası düşünüldüğünde en basit yöntem olan histogram eşitlemenin önce anlatılmasının daha doğal olduğunu belirtti.

**Soru 3** (derste sözlü, 00:26:40): Anlatılan yöntemlerin her biri karanlık bölgeleri azaltmak için zaten ayrı ayrı kullanılıyor. Önerinizin yeniliği bunların hibrit kullanımı mı?

> **Cevap (derste verildi):** Evet; geleneksel yöntem ile öğrenme tabanlı yöntemin avantajlarını birlikte kullanmak. Hoca, bu tür birleşimlerin bilindiğini ve bir 1001 önerisinde ne kadar yenilik taşıdığının ayrıca tartışılması gerektiğini vurguladı.

**Soru 4** (derste sözlü, 00:28:01): Sunumda PSNR, SSIM ve MOS metriklerinden söz edildi. Bir öneride bu metrikler nasıl sunulmalıdır?

> **Cevap (derste verildi):** Metriklerin formülleri verilmeli, hangi değer aralığında iyi sayıldıkları yorumlanmalı (örneğin SSIM'in 1'e yaklaşması daha iyi benzerlik demektir) ve literatürdeki çalışmaların bu metriklerle elde ettiği sonuçlar karşılaştırma için gösterilmelidir.

**Soru 5** (derste sözlü, 00:42:25): IoT hava temizleyici önerisinde özgün değer nerede? Literatürde yapılmış çalışmalar neden sunulmadı?

> **Cevap (derste verildi):** Grup bu kısma yer vermediğini kabul etti. Hoca, bir 1001 önerisinde literatürde neler yapıldığının ve hangi eksiğin görüldüğünün gösterilmesi gerektiğini, özgün değere yer verilmeyen bir önerinin buna göre değerlendirileceğini söyledi. Ayrıca girdi verilerinin ve çıktının görsel bir girdi-çıktı tasarımıyla sunulması gerektiğini ekledi.

**Soru 6** (derste sözlü, 01:12:11): Risk tablosunda "seçilen geleneksel yol planlama algoritmasının simülasyon ortamında gerçeklenememesi" yazıyor. Bu risk neden ortaya çıkabilir?

> **Cevap (derste verildi):** "Uyum sağlamaması" gibi genel bir neden yeterli değildir; her algoritma her dilde yazılabilir. Grubun verdiği somut gerekçe şuydu: RRT*'ın informed RRT* gibi karmaşık bir türevi seçilirse girdi-çıktı arayüzlerinin ve kontrolcüye aktarımın yazılması planlanan iki ayda bitmeyebilir; bu durumda gerçeklemesi daha kolay bir geleneksel yönteme geçilir. Hoca bu tür bir gerekçenin risk tablosunda açıkça yazılması gerektiğini vurguladı.

**Soru 7** (derste sözlü, 01:10:34): Projede kullanılacak araç nasıl bir araç olacak, fiziksel özellikleri neler?

> **Cevap (derste verildi):** Grup simülasyon ortamının sunduğu standart bir araba modelini kullanacağını, araç dinamiği için genelde bisiklet modelinin kullanıldığını ve tekerlek-dingil mesafesi gibi parametrelerin sonucu çok değiştirmeyeceğini düşündüğünü söyledi.

**Soru 8** (derste sözlü, 01:42:27): Güvenlik önlemlerinin sorunların yüzde 20'sine karşılık geldiğini söylediniz. Bu oranın bilimsel bir dayanağı var mı?

> **Cevap (derste verildi):** Grup oranın kaynağını gösteremedi. Hoca, sayısal iddiaların bilimsel kaynağa dayanması gerektiğini ve "inanır mısınız" gibi bir girişin bilgiyi inandırıcılıktan uzaklaştırdığını belirtti.

**Soru 9** (derste sözlü, 01:51:48): Erişim kontrolü önerisinde makine öğrenmesi modelinin girdisi ve çıktısı ne olacak? "Yapısal veri" ile neyi kastediyorsunuz?

> **Cevap (derste verildi):** Girdi olarak sunuculara bağlanıldığında oluşan syslog kayıtları verildi: bağlantı zamanı, bağlanılan sunucu, kullanıcı adı, kaynak IP adresi. Çıktı kullanıcının risk skorudur. Hoca, çıktı kategorik (riskli, az riskli) ise problemin sınıflandırma, sayısal (yüzde risk) ise regresyon olacağını, bunların ve toplanacak verinin niteliğinin raporda açıkça yazılması gerektiğini söyledi.

## Dersin Toparlaması

Bu derste dört grup, TÜBİTAK 1001 formatında araştırma projesi önerisi sundu: düşük ışıklı görüntülerin histogram eşitleme ve CNN'i birleştiren hibrit bir yöntemle iyileştirilmesi, IoT tabanlı bir hava temizleyicinin verilerinin analizi, geleneksel ve veri güdümlü yol planlamayı yedi bileşenli bir maliyet fonksiyonuyla birleştiren hibrit model ve çalışan davranışını öğrenen risk tabanlı erişim kontrolü. Sunumlar, dönem boyunca anlatılan araştırma problemi, literatür taraması, yöntem, iş planı, risk yönetimi ve bütçe gibi kavramların bir proje önerisinde nasıl bir araya geldiğini gösterdi.

Hocanın soruları ortak bir noktada buluştu: bir öneri hakem karşısında savunulabilir olmalıdır. Bunun için özgün değer literatürle gösterilmeli, girdi ve çıktı somut olarak tanımlanmalı, metrikler formülü ve yorumuyla verilmeli, riskler gerekçelendirilmeli ve her iddia bir kaynağa dayanmalıdır. Şekillerde doğru terim kullanmak ve muğlak ifadelerden kaçınmak da önerinin inandırıcılığının parçasıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
