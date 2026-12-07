# Ders 5 Genişletilmiş Notu: Öğrenci TÜBİTAK 1001 Proje Önerisi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi ve sunum değerlendirmesi
- 2. Sunum 1: GNSS'siz ortamda hava aracı için yapay zekâ destekli seyrüsefer
- 3. Sunum 2: Akıllı telefonlarla insan aktivitesi tanıma
- 4. Sunum 3: Sanal gerçeklik ortamında sesli komutlarla 3B obje üretimi
- 5. Sunum 4: Histopatolojik görüntülerde kanser tespiti ve sınıflandırma
- 6. Hocanın genel geri bildirimleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi ve sunum değerlendirmesi

Bu kayıt bir Zoom oturumudur. Derste konu anlatımı yapılmaz; gruplar dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 (Bilimsel ve Teknolojik Araştırma Projelerini Destekleme Programı) başvurusu biçiminde sunar. Slaytlar öğrencilerin ekran paylaşımından görünür; bir grubun sunum dosyasının adı "Bilimsel Araştırma ve Etik - Tübitak 1001 Proje Sunumu"dur (ekrandan, 01:00:00).

Hoca ilk sunum başladıktan kısa süre sonra, daha önceki derslerde sunum konusunda neyin önemli olduğunu anlattığını ve değerlendirmeyi bunlara göre yapacağını hatırlatır. Sunumu yapan kişinin kamerasını açması gerekir, çünkü mimikler, konuşma süresi, konuşma hızı ve konuşmanın akıcılığı sunumun parçasıdır.

> **Hocanın vurgusu:** Sunum yapan kişinin kamerası açık olmalı; mimikler, konuşma süresi, hız ve akıcılık da değerlendirilir.

Derste dört sunum yapılır. Sunumların ortak omurgası, bir araştırma önerisinin hangi bölümlerden oluştuğunu gösterir:

- Problem, motivasyon ve literatürdeki boşluk
- Özgün değer, amaç ve hedefler
- Araştırma soruları
- Yöntem (veri, model, doğrulama, metrikler)
- İş paketleri ve iş-zaman çizelgesi
- Risk yönetimi (risk ve B planı)
- Bütçe ve araştırma olanakları/ihtiyaçlar
- Beklenen çıktılar ve yaygın etki (bilimsel, ekonomik, toplumsal)
- Kaynakça

## 2. Sunum 1: GNSS'siz ortamda hava aracı için yapay zekâ destekli seyrüsefer

### 2.1 Problem ve amaç

Grup, hava araçları için yapay zekâ destekli bir seyrüsefer uygulamasını TÜBİTAK 1001 projesi olarak tasarlamıştır. Çıkış noktası şudur: GNSS (küresel uydu navigasyon sistemi) sivil ve askerî havacılıkta seyrüsefer için kilit bir bileşendir. GNSS sinyali karıştırma (jamming) ya da aldatma (spoofing) gibi bozucu durumlara maruz kaldığında uçuş operasyonu çok zorlaşır; grup bu konuda ölümlü kazalar bulunduğunu belirtir.

Amaç, GNSS'e bağlı kalmadan, iç ya da dış mekân fark etmeksizin hava aracının uçuşunu güvenli biçimde sürdürmesidir. Grup ayrıca sivil havacılıkta, güvenlik endişeleri yüzünden uçağın dinamiklerini doğrudan etkileyen yapay zekâ algoritmalarının kullanılamadığını; filtreleme yoluyla güvenilirliği artırarak bu alanda yapay zekâ kullanımının önünü açmak istediklerini söyler.

Yapay zekâ kısmının hedefi şudur: GNSS'siz ortamda hava aracı kendi konumunu bilemez. Önceden görüntülerden oluşan veri setleriyle eğitilen bir model, koordinatlarla ilişkili görüntüleri öğrenir. Uçuş sırasında kameradan gelen anlık görüntü, önceden öğrenilen görüntülerle eşleştirilerek aracın mutlak konumu kestirilir. GNSS kaybı olduğunda ivmeölçer ve jiroskop verileri de kullanılabilir; yapay zekâdan gelen bilgi bu sensör verileriyle füzyona sokularak aracın gerçek konumu bulunur.

### 2.2 İş paketleri ve yöntem

Proje yönetimi açısından iş, adım adım iş paketlerine bölünmüştür (ekrandan, 00:10:00):

1. Yapay zekâ algoritmalarının geliştirilmesi
2. Veri seti hazırlama (temizleme, gürültü ayıklama)
3. Toplanan verilerin incelenerek uygun seyrüsefer algoritmasının seçimi
4. Yapay zekâ algoritmasının optimizasyonu ve testleri
5. Simülasyon ortamının hazırlanması
6. Pilot testleri
7. Analiz

Üçüncü adımda veri incelenerek uygun filtre seçilecektir: bazı durumlarda doğrusal olmayan yapı nedeniyle genişletilmiş Kalman filtresi yerine unscented Kalman filtresi ya da tamamlayıcı (complementary) filtre daha uygun olabilir. Dördüncü adımda maliyet öne çıkar: yapay zekâ algoritmaları hesaplama açısından pahalıdır ve uçağa çok yüksek maliyetli bir donanım konamaz; bu yüzden en düşük maliyetli algoritmayı bulmak için optimizasyon yapılacaktır.

Gerçek testten önce simülasyonun doğruluğu doğrulanmalıdır. Simülasyon, geniş kütüphanesi ve uçak dinamiklerini iyi yansıtabilmesi nedeniyle MATLAB'ın uzantısı olan Simulink'te yapılacaktır. Sonuçlar tatmin ediciyse gerçek bir pilotla testler, ardından analiz gelir.

Slayttaki analiz yöntemleri (ekrandan, 00:20:00):

- Veri madenciliği: büyük veri setleri üzerinde yapısal ve algoritmik yöntemlerle analiz.
- Makine öğrenmesi algoritmaları: yapay zekâ destekli navigasyon algoritması için derin öğrenme, destek vektör makineleri ve karar ağaçları. Grup önce klasik makine öğrenmesini, yetersiz kalırsa çok katmanlı derin öğrenme yöntemlerini düşünür.
- Simülasyon: geliştirilen algoritmaların performansının simülasyon ortamında test edilmesi.

### 2.3 Model tercihi, etik ve çıktılar

Grup, güvenlik doğrudan yapay zekâ çıktısına bağlı olduğu için, CNN (evrişimli sinir ağı) ya da RNN yerine son dönemde yaygınlaşan GAN (Generative Adversarial Network, üretici çekişmeli ağ) kullanmayı düşündüğünü söyler. Gerekçeleri: GAN, X'ten Y'ye kestirim yaparken çift yönlü bir yapı sunar; ayrıca ayırıcının (discriminator) gördüğü veri ne kadar gerçekçiyse üreticinin (generator) ürettiği de o kadar gerçekçi olur. Grup, ayırıcı tarafında gerçekçi veriye ulaşmanın her zaman mümkün olmayabileceğini de not eder.

<!-- BELİRSİZ: Altyazıda "CNN, Communication Network veya RNA" geçer; büyük olasılıkla "CNN (Convolutional Neural Network) ya da RNN" kastedilmiştir. -->

Etik açısından grup, bilimsel ve mühendislik etiğine uygun bir konu seçtiğini, lisanslı yazılım kullanacağını ve gizlilik ile güvenliği önemsediğini belirtir. Başvuru formu, bütçe (program lisansları, uçta çalışacak GPU) ve PDF başvuru raporu hazırlanmıştır.

Beklenen çıktılar slaytta şöyle yazılır (ekrandan, 00:15:00): hava araçlarının yapay zekâ destekli navigasyon sistemlerinin geliştirilmesi ve optimizasyonu; bu sayede GNSS'siz ortamda rotanın daha hassas belirlenmesi; havacılık endüstrisine güvenlik ve verimlilik katkısı; yapay zekânın havacılıktaki uygulamalarını daha geniş bir perspektifte değerlendirme fırsatı.

Hoca sunumdan sonra yöntemin ve çıktının daha ayrıntılı anlatılmasını ister (Örnek Sorular bölümüne bakınız). Grup, hedefin baştan sona GNSS'siz bir uçuş olmadığını, GNSS'in ortam koşulları ya da karıştırma yüzünden geçici olarak kaybolduğu bölgede uçağın irtifa ve konum bilgisini koruyarak düşmemesini, sinyal geri gelene kadar tehlikeyi atlatmasını sağlamak olduğunu açıklar. Yükseklik kestirimi için derinlik kestirimi yapan derin öğrenme algoritmalarından da yararlanılabilir. Hoca sunumu ve açıklamaları beğendiğini söyler.

## 3. Sunum 2: Akıllı telefonlarla insan aktivitesi tanıma

### 3.1 Arka plan

İnsan aktivitesi tanıma, son on yılda yoğun çalışılan bir alandır; akıllı ev ve evde sağlık bakımı uygulamalarına imkân verdiği, spor alanında da yaygın kullanıldığı için dikkat çeker. Girdiler çevresel sensörlerden ya da giyilebilir sensörlerden gelir. Video sensörleri de kullanılır, ancak gizlilik sorunları nedeniyle ticari olarak pek tercih edilmez; bu proje yalnız giyilebilir sensörlere dayanır.

Literatürde ilk çalışmalar tek ivmeölçerle başlamış, sonra bileğe ya da göğse yerleştirilen birden fazla ivmeölçer kullanılmış, son çalışmalarda jiroskop eklenince daha başarılı sonuçlar alınmıştır. Akıllı telefonlarda bu iki sensör de bulunduğu için grup, projeyi akıllı telefonla yapmayı seçmiştir.

Aktiviteler üç gruba ayrılır:

- Kısa süreli aktiviteler (ör. oturmadan ayağa kalkma)
- Temel aktiviteler (yürüme, koşma, okuma gibi)
- Hareketle nesnenin etkileşimini anlamaya çalışan aktiviteler

Proje ikinci grubu, temel aktiviteleri tanımayı hedefler.

### 3.2 Araştırma soruları ve hedefler

Grubun sunduğu araştırma soruları, bir önerinin "temel sorular" bölümüne örnek oluşturur:

- Akıllı telefon sensörleriyle insan aktiviteleri etkili biçimde tanınabilir mi?
- Bu sensörlere dayanarak aktiviteleri en doğru tanımak için hangi makine öğrenmesi algoritmaları ve teknikleri en uygundur?
- Aktivite tanıma modellerinin performansı farklı telefon modelleri, işletim sistemleri ve sensör yapılandırmaları arasında nasıl değişir?
- Sensör gürültüsü ve değişkenliğinin tanıma doğruluğu üzerindeki etkisi hangi stratejilerle azaltılabilir?
- Derin öğrenme mimarileri ve tekrarlayan sinir ağları doğruluğu ve sağlamlığı artırabilir mi?
- Sensör verisinin toplanması ve analizinin gizlilik sonuçları nelerdir, gizliliği koruyan teknikler sisteme nasıl entegre edilir?

Hedefler: aktivite verisini toplamak ve tanımak, algoritma ve yöntemleri değerlendirmek, gerçek zamanlı tanıma için bir prototip geliştirmek ve test etmek, sonuçları analiz etmek, literatüre katkı için dokümantasyon ve kaynak sağlamak.

### 3.3 Yöntem

Yöntem slaytı (ekrandan, 00:30:00):

- Giriş ve proje hedefi: akıllı telefonlar aracılığıyla insan aktivitesini gerçek zamanlı tanıma ve sınıflandırma; makine öğrenmesi tekniklerini sensör verisine uygulama.
- Araştırma tasarımı: akıllı telefonların hızlandırıcı (ivmeölçer) ve jiroskop sensörleri insan hareketlerini ve aktivitelerini yakalar; sensörler hareket ve yönelim bilgisini saniyede 50 kez yakalayabilir.
- Veri toplama ve işleme: sürekli veri toplama; verilerin Butterworth filtresiyle işlenmesiyle gürültü azaltılır ve sinyal kalitesi artırılır. Grup bu yöntemi literatür taramasından öğrendiğini belirtir.

Makine öğrenmesi tarafında karar ağacı, SVM ve KNN kullanılacaktır; bu modeller literatürde veri setindeki karmaşık yapıları başarıyla analiz ettiği için seçilmiştir. İstatistiksel olarak modelin güvenilirliği K-katlı çapraz doğrulama ile test edilecek; doğruluk, duyarlılık (recall) ve F1 skoru gibi metriklerle modellerin etkinliği değerlendirilecektir. Beklenen katkı: sağlık izleme, spor bilimi ve kişisel güvenlik gibi alanlarda kullanılabilecek sağlam bir aktivite modeli.

> **Ek bilgi (derste anlatılmadı):** K-katlı çapraz doğrulamada veri K parçaya bölünür; her turda bir parça test, kalan K-1 parça eğitim için kullanılır ve K turun ortalama başarısı raporlanır. Bu, tek bir eğitim/test bölünmesine göre başarı tahminini daha güvenilir kılar. F1 skoru, kesinlik (precision) ve duyarlılığın (recall) harmonik ortalamasıdır.

### 3.4 İş paketleri

Grup temel işleri sıralar:

1. Literatür taraması ve araştırma: önceki çalışmalarda kullanılan yöntem ve algoritmaları analiz edip en iyisini bulmak.
2. Sensör kalibrasyonu ve doğrulama: doğru ve tutarlı ölçüm için telefon sensörlerini referans değerlerle karşılaştırarak kalibre etmek.
3. Veri toplama ve ön işleme: en az 20 kişiden, 20 farklı telefonla, belirli aktivite grupları için veri toplamak.
4. Veri artırma: veri setini desteklemek ve model sağlamlığını artırmak için sentetik veri üretmek.
5. Öznitelik çıkarma: farklı hareketleri ayırt edecek öznitelikleri bulmak.
6. Model geliştirme ve değerlendirme: farklı makine ve derin öğrenme yöntemleriyle en başarılı modeli bulmak.
7. Optimizasyon ve ince ayar: model boyutunu düşürmek, telefonda verimli çalışmasını sağlamak; enerji verimi için düşük güçlü sensör uyandırma mekanizmaları kullanmak.
8. Gizlilik ve etik: toplanan verilerin düzgün saklanması için danışmanlık.
9. Kullanıcı arayüzü tasarımı ve modelle entegrasyonu.
10. Test ve dağıtım, dokümantasyon ve raporlama.

### 3.5 Risk yönetimi, etki ve ihtiyaçlar

Riskler ve önlemler:

- Aktivitenin yanlış tanınması yanlış sonuç ve eylemlere yol açabilir: algoritmalar sürekli test edilip doğrulanmalı, gerçek zamanlı geri bildirimlerle model beslenmelidir.
- Sensör verisinin sürekli izlenmesi pil ömrünü önemli ölçüde azaltabilir: hesaplama ve güç gereksinimini en aza indirecek optimizasyon gerekir.
- Kişisel verinin toplanması ve saklanması gizlilik ihlaline yol açabilir: güçlü şifreleme ve veri koruma düzenlemelerine uyum hedeflenir.

Öngörülen etki slaytı (ekrandan, 00:35:00) üç başlık içerir:

- Toplumsal/kültürel etki: sağlık ve spor alanlarında aktivite takibiyle yaşam kalitesinin artırılması; eğitim materyalleriyle sağlık ve teknoloji bilincinin artırılması.
- Ekonomik etki: algoritmaların sağlık ve fitness uygulamaları gibi pazarlarda ticarileştirilmesi, global pazara açılma, yeni istihdam ve girişimciliğin teşviki.
- Ulusal güvenlik etkisi: giyilebilir cihazlar ve telefonlar üzerinden yapılan aktivite tanıma sistemlerinin siber güvenlik protokollerine katkısı; enerji tüketimini izleme yoluyla enerji güvenliğine katkı.

İhtiyaçlar: veri depolama için sunucu, farklı markalara ait telefonlar ve giyilebilir cihazlar, proje yürütücüleri için iki bilgisayar ve veri gizliliği konusunda danışmanlık. Hoca sunumu metotları ve analizleri net olduğu için çok beğendiğini, soru bulamadığını söyler.

## 4. Sunum 3: Sanal gerçeklik ortamında sesli komutlarla 3B obje üretimi

### 4.1 Motivasyon: eğitimde sanal gerçeklik

Giriş slaytı (ekrandan, 00:40:00) konuları sıralar: yapay zekâ ve sanal gerçeklik, eğitimde bunların kullanımı, sesli komutlar ve 3B objeler, daha verimli VR deneyimi, Unity.

Proje eğitim bilimiyle kesişir. Araştırma problemi şudur: VR ortamında sesli komutlarla anlık obje üretimi, eğitim süreçlerinin verimliliğini artırabilir mi? Grup bu problemi, eğitimde VR kullanımı üzerine literatürü inceleyerek bulmuştur. Eğitim teorilerinin ortak noktalarından biri çevreyle etkileşimdir; insanda derin öğrenme (pedagojik anlamda) için çevrenin dikkati minimum dağıtması ve problemle ilgili öğeler içermesi gerekir. Bu yüzden VR'nin eğitimde kullanımı araştırılmış; sürükleyicilik (immersiveness, deneyimin kişiyi ne kadar içine aldığı), etkileşebilirlik ve tepkisellik sayesinde VR'nin diğer bilgisayar destekli sistemlerden daha etkili olduğu görülmüştür.

Ancak literatür, teknik yetersizliklerin (sistemlerin okullara ulaştırılması ve kurulması, grafik yetersizliği, VR ortamında yeterince obje ve kütüphane bulunmaması) çekince yarattığını gösterir. Literatürde sesten doğrudan 3B obje (mesh) üreten bir yöntem bulunmadığı için grup, sesten görüntüye ve görüntüden objeye dönüşüm yöntemlerinin güçlü yanlarını birleştirerek sesten 3B objeye birkaç aşamada giden bir sistem önerir.

### 4.2 Sanal gerçeklik ve donanım

VR, gerçekçi bir ortamı simüle eden gelişmiş bir insan-bilgisayar arayüzüdür; veri giriş cihazları yer alır ve hareket takibi gerçekleşir (ekrandan, 00:45:00). Kullanıcı sanal dünyada hareket edebilir ve nesnelerle etkileşebilir; örnekler uçuş simülatörleri, ameliyat simülatörleri ve oyunlardır. Kullanıcı verisi gözlüklerden ya da el kontrol cihazlarından alınır. Hareket takibi için beş yöntem sayılır:

- Manyetik takip
- Optik takip
- İvmeölçer ve jiroskop ile takip
- Ultrasonik takip
- Hibrit takip (diğer dördünün birlikte kullanılması; daha verimlidir)

VR ortamının gerçekçi olması için bir fizik modeline (yerçekimi, nesne ağırlıkları vb.) dayanması gerekir. Grup Unity ile Blender'ı karşılaştırmış ve ekosistemi, geliştiricilere yönelik kütüphane ve arayüzleri daha zengin olduğu için Unity'yi seçmiştir. Kullanılacak kütüphaneler: XR Interaction (kullanıcının gözlük ve el kontrol cihazlarıyla etkileşimini sağlayan arayüz) ve OpenXR (farklı VR gözlüklerini tek bir standartta toplayan kütüphane).

Gözlük olarak Meta (Oculus) Quest 3 seçilmiştir. Gerekçeler: kablolu ve kablosuz akıcı bağlantı, 120 Hz yenileme hızı, yatayda 110 derece görüş açısı, baş ve el takibi.

> **Ders sonrası not:** Altyazıda dikey görüş açısı 92 derece olarak geçer; üreticinin verdiği değer büyük olasılıkla 96 derecedir.

### 4.3 Sesten metne ve metinden görsele

Sesi işlemek için wav2vec modeli seçilmiştir. Model ham sesi girdi olarak alır ve etiketlenmemiş veriyle öğrenerek bir gömmeye (embedding) çevirir. Seçilme nedeni, oluşan gömmenin yalnız metni değil sesteki duygu ve tonlamayı da taşıyacak olması, böylece daha zengin bir temsil elde edilmesidir.

<!-- BELİRSİZ: Altyazıda "Wow2Wack" geçer; slayt karesi yok, büyük olasılıkla wav2vec (2.0) kastedilmiştir. -->

Metinden görsel üretimi için AttnGAN kullanılır (ekrandan, 00:50:00). Slayttaki açıklama: AttnGAN metin açıklamalarını alarak ilgili görselleri üreten bir modeldir; detay odaklı dikkat mekanizmalarıyla metinle uyumlu görseller üretir; detaylı ve karmaşık görsel tasarımlar için uygundur; reklamcılık, sanat ve eğitimde özelleştirilmiş görsel üretimi için idealdir. Mimari şemasında (Xu vd., 2018) metin kodlayıcı (text encoder) kelime ve cümle öznitelikleri üretir; dikkat modelleri (attention models) üç aşamalı üreticiyi besler; 64×64×3, 128×128×3 ve 256×256×3 çözünürlükte görseller ve bunlara karşılık D0, D1, D2 ayırıcıları vardır; eğitimde görüntü kodlayıcıdan gelen yerel görüntü öznitelikleri ile kelime öznitelikleri DAMSM (Deep Attentional Multimodal Similarity Model) bileşenine verilir ve buradan gelen kayıp üreticiyi besler.

Sunucu, cümle düzeyinde ve kelime düzeyinde özniteliklere birlikte odaklanmanın önemini bir örnekle açıklar: "bu bir köpektir" cümlesinden görüntü üretilecekse köpeğin odak noktası olması gerekir; bunu dikkat mekanizması sağlar. Grubun seçtiği 3B yöntem tek bir görüntüden yeniden yapılandırma yapabildiği için, metinden tek bir görsel üretmek yeterlidir.

### 4.4 Önerilen yenilik: sesten doğrudan görsele

İki aşamalı yaklaşımda ses önce metne, sonra metin görsele dönüştürülür. Grup bu iki aşamayı teke indirmeyi önerir. Literatürde sesi kodlayıp bir kod çözücüyle doğrudan resme çeviren bir model bulunmuştur; grup ise kendi hibrit modelini önerir: wav2vec'in ürettiği ses gömmesi, araya metin sokulmadan doğrudan AttnGAN'ın kod çözücü/üretici kısmına verilir. Böylece duygu ve tonlama görsele yansıyabilir; grup bunun, duygu ve tonlamayı açıkça ifade etmekte güçlük çeken kişiler için de yararlı olabileceğini söyler.

### 4.5 Segmentasyon: EdgeSAM

Üretilen görselden 3B'ye dönüştürülecek nesnenin ayrılması için Meta'nın Segment Anything Model'inin (SAM) uç cihazlar için geliştirilmiş varyantı EdgeSAM kullanılacaktır. SAM'deki Vision Transformer tabanlı kodlayıcı, uç cihazlar için CNN tabanlı daha küçük bir kodlayıcıya dönüştürülmüştür. Bölütleme üç biçimde istenebilir:

- Kutu (bounding box) çizerek: kutu içindeki örnekler bölütlenir.
- Nokta ile: bölütlenmek istenen nesnenin üzerine bir ya da birkaç nokta konur.
- Metin ile: bir istem (prompt) yazılarak nesne bölütlenir; projede bu yol kullanılacaktır.

Sunucuya göre model iPhone 14 gibi bir cihazda yaklaşık 30 FPS, daha zayıf donanımlarda 15-20 FPS civarında çalışır.

### 4.6 Görüntüden 3B obje: LRM ve TripoSR

3B obje üretimi için iki çalışma incelenmiştir. LRM (Large Reconstruction Model) tek bir 2B görüntüyü girdi alıp 3B obje üretir. Slayttaki açıklama ve şema (ekrandan, 00:55:00):

- LRM, tek görüntüden NeRF rekonstrüksiyonu için transformer tabanlı bir kodlayıcı-kod çözücü çerçevesidir.
- Giriş görüntüsü (512×512×3) önceden eğitilmiş DINO görüş modeliyle (ViT, 12 katman, boyut 768) kodlanır; görüntü öznitelikleri (32×32)×768 boyutundadır.
- Öğrenilebilir konumsal gömmeler (3×32×32)×1024, görüntü-üçdüzlem (image-to-triplane) kod çözücüsünde (16 katman, boyut 1024) çapraz dikkat (cross-attention) ile görüntü özniteliklerine bağlanır; kamera öznitelikleri (boyut 20) modülasyonla eklenir; ardından öz dikkat (self-attention) ve MLP gelir.
- Üçdüzlem jetonları DeConv ile (3×64×64)×80 boyutunda bir üçdüzlem (triplane) temsiline çevrilir.
- Her 3B noktanın öznitelikleri (3×80) bir MLP'den (10 katman, boyut 64) geçirilerek renk (RGB) ve yoğunluk ($\sigma$) tahmin edilir; hacimsel işleme (volumetric rendering) ile yeni görüntü elde edilir. Bu son kısım NeRF'tir.

Sunucuya göre LRM 2023'te yayımlanmış olsa da içinde 2021 tarihli DINO'yu barındırır ve yavaştır. TripoSR, LRM'yi temel alır ama üçdüzlem NeRF modülünün kanal sayısını azaltarak ve kamera bilgisine ihtiyacı özel bir genelleştirme tekniğiyle ortadan kaldırarak büyük bir hızlanma sağlar: aynı A100 GPU üzerinde LRM'deki yaklaşık 5 saniyelik süre yaklaşık 0,5 saniyeye iner. Gerçek zamana yakın çalışma hedeflendiği için grup TripoSR'ı incelemeyi tercih eder.

<!-- BELİRSİZ: Sunucu TripoSR'da üçdüzlem kanal sayısının "40'a" düşürüldüğünü söyler; slayt karesi yok, değer doğrulanamadı. -->

Özetle önerilen zincir şudur: ses → wav2vec gömmesi → AttnGAN üreticisi ile görsel → EdgeSAM ile nesne bölütleme → TripoSR ile 3B obje → Unity'de VR ortamı.

## 5. Sunum 4: Histopatolojik görüntülerde kanser tespiti ve sınıflandırma

### 5.1 Giriş ve motivasyon

Histopatoloji kelimesi üç Yunanca kökten gelir: histo (doku), pato (hastalık) ve logos (bilim). Projenin amacı, dokuda kanser hücrelerinin erken tespitini otomatikleştirmek ve patologlara kolaylık sağlamaktır. Yakın zamanda yaygınlaşan yüksek çözünürlüklü tüm slayt görüntüleri (TSG, whole slide image) bu açıdan büyük kolaylık sağlar; grup, eski yöntemler yerine GPU desteğiyle derin öğrenme yöntemlerini kullanmayı amaçlar. Bu da yüksek işlem gücü gerektirir.

Erken teşhis, hem hasta ve yakınları için hem de uzman için büyük önem taşır. Teşhisin metastazdan, yani hastalığın dokular arası yayılımından önce yapılması gerekir; metastaz olduğunda hastalık lokal olmaktan çıkar.

> **Ders sonrası not:** Sunumda "2022 verilerine göre 28 milyon kişi kanserden hayatını kaybediyor" denir. Büyük olasılıkla doğrusu, 2022 için dünya genelinde yaklaşık 20 milyon yeni kanser vakası ve yaklaşık 9,7 milyon kanser kaynaklı ölümdür (GLOBOCAN 2022).

TSG'ler çok ayrıntı içerdikleri için teşhisi kolaylaştırır ve ayırt edici bioreseptörlerin tespitine imkân verir. Görüntülerde renk normalizasyonu ve boyut normalizasyonu da planlanır; bunun için paralel programlama yöntemleri kullanılacaktır.

### 5.2 Özgün değer

Patologlar görüntüleri ancak bir noktaya kadar inceleyebilir; insan faktörü hata yaratabilir, etiketli veride referans görüntüler tam oturmayabilir. Çözünürlük yükseldikçe süre sorunu ortaya çıkar ve sistemler güncellendikçe uzmanların da buna yetişmesi gerekir. Grup, yüksek çözünürlüklü verileri derin öğrenmenin güncel yöntemleriyle, gerekirse kendi mimarisini kurarak inceleyip insan hatasını en aza indirmeyi; sınıflandırma başarımını yeni mimariler ya da hiperparametre optimizasyonuyla artırmayı hedefler.

### 5.3 TSG'lerin yapay zekâ ile incelenmesi

Slayttaki tablo (ekrandan, 01:05:00), TSG'ler üzerinde uygulanabilecek bilgisayar destekli yöntemlerin dört kategoride değerlendirildiğini gösterir (Niazi, Parwani ve Gurcan 2019):

| Kategori | Açıklama |
|---|---|
| Eğitim | TSG'lerin standart ekipmanla kullanımı sağlık alanında eleman yetiştirmeyi kolaylaştırır; yapıların otomatik işaretlenmesiyle sınav dokümanı ve deneyim sunma dakikalar içinde yapılır. |
| Kalite güvencesi | Kanser tiplerindeki güncel yenilikler kolayca takip edilir, hastalık değerlendirme başarımı artar. |
| Teşhis alanı | Yüksek çözünürlüklü TSG'de uzmanın istenen bölgeye odaklanamaması bir dezavantajdır; yapay zekâ çoklu odak yaklaşımıyla bunu giderir. DeepFocus (Senaras vd. 2018) bulanık bölgelerdeki yapılara, farklı doku tiplerine, renk ve boyama farklarına karşı gürbüzdür; renk belirleyici olduğu için renk normalizasyonu yapan üretici modeller de yaygındır (Zhu vd. 2017). |
| Görüntü inceleme | Östrojen, progesteron, HER2/neu gibi bioreseptörlerin tespiti ve tıbbi değerlendirmede kullanımı kolaylaşır. |

Sunucu, söz konusu çözünürlüklerin 200 bine 50 bin piksel düzeyinde olduğunu, 4K ya da 8K'nın bunların yanında çok küçük kaldığını vurgular.

### 5.4 Literatür taraması

- Klasik makine öğrenmesinde denetimli ve denetimsiz yöntemler kullanılmıştır.
- Radyoloji görüntülerine kıyasla histopatolojik görüntülerin daha ayırt edici olduğu gösterilmiştir.
- Tek tek hücreler yerine hücre gruplarının tespitine yönelik çalışmalar vardır; bunlarda genellikle SVM kullanılır.
- Gri tonlama işlem kolaylığı sağlasa da renkli görüntü ayırt edici niteliklerin ortaya çıkmasını sağlar; çeşitli renk normalizasyonları kullanılır.
- 2017 sonrası GPU ile derin öğrenme yöntemleri yaygınlaşmıştır.
- Sıfırdan mimari kurmak yerine transfer öğrenme 2016'da önerilen yöntemler arasındadır; 2023'te bir çalışma birden fazla modelin hibrit biçimde sert oylama (hard voting) ile sınıflandırma yapmasını önermiştir.

Bir grup üyesi kendi kısmını İngilizce sunar. "Past Methods" slaytında (ekrandan, 01:10:00) derin öğrenmenin yapay sinir ağlarının gelişmiş bir biçimi olduğu, GPU'ların yaygınlaşmasıyla hesaplamaların kolaylaştığı, son on yıldaki çalışmalarda kanser hücresi tespitinde derin öğrenmenin SVM ve Random Forest gibi klasik algoritmaları geride bıraktığı yazılıdır. Yanındaki şema, eğitimde tüm slayt görüntüsünden normal ve tümör yamaları çıkarılıp derin öğrenme modelinin eğitildiğini; testte tüm slayt görüntüsünün üst üste gelen yamalara bölünüp modelden geçirildiğini ve bir tümör olasılık haritası üretildiğini gösterir.

Yöntem adımları (ekrandan, 01:25:00):

1. Yüksek çözünürlüklü histopatolojik veri setinin sağlanması
2. Derin öğrenmenin histopatolojik veri setlerindeki uygulamalarının incelenmesi
3. Derin öğrenme yöntemleri ve çerçevelerinin geliştirilmesi
4. Geliştirilen yöntem ve çerçevelerin histopatolojik veri setine uygulanması
5. Farklı sınıflandırıcıların sisteme entegrasyonu (transfer öğrenme)
6. Sınıflandırıcı sonuçlarının en iyi birleşimi ve mevcut çalışmalarla karşılaştırma

### 5.5 İş paketleri, bütçe ve riskler

Proje altı temel iş paketinden oluşur ve bir iş-zaman çizelgesiyle gösterilir. Bütçede en yüksek kalem bursiyer ücretleridir; proje ekibinin tamamı bursiyer olarak yazılmıştır.

- İP1 (ilk 2 ay): yüksek çözünürlüklü histopatolojik veri kümelerinin araştırılması ve kullanılabilir hâle getirilmesi; kamuya açık ulusal/uluslararası kaynaklar için gerekli izinlerin alınması; veri kümelerinin proje paydaşı uzmanlarca incelenip onaylanması; Grand Challenge ve Kaggle gibi kaynaklardan yararlanılması.
- İP2: güncel derin öğrenme modellerinin açık kaynak kodlarının incelenmesi, başarı ve performanslarının özetlenmesi.
- İP3: uzmanlarca onaylanmış daha küçük bir veri kümesi üzerinde kavram kanıtlama (proof of concept) modellerinin eğitimi, Python kütüphaneleri ve farklı hiperparametre denemeleri.
- İP4: kavram kanıtlama aşamasındaki başarılı modeller arasından seçim yapıp daha büyük veri kümeleriyle eğitim; ön işlemenin iyileştirilmesi; hiperparametre değişimlerinin etkisinin incelenmesi.
- İP5 (ekrandan, 01:15:00): "Farklı sınıflandırıcıların sisteme entegre edilmesi". Hedef: yaygın geleneksel ve güncel derin öğrenme modellerinin kodlanıp sisteme entegre edilmesi. İşler: EfficientNet, DenseNet ve ResNet gibi modellerin transfer öğrenme ile kodlanması; yeni yöntemlerle farklı varyasyonlar; hard voting ile birden fazla mimarinin birleşik kullanımı. Başarı ölçütü: çerçevenin ve modellerin sorunsuz çalışması, yeni geliştirmelerin başarıyla entegrasyonu, birleşik mimarinin çalıştırılması. Ara çıktılar: model mimarilerinin kod ve görselleri, test denemelerinde hatasız ve hızlı çalışma raporu. Gerekirse topluluk öğrenmesi (ensemble learning) ile birleştirme.
- İP6: çalışmaların değerlendirilmesi ve iyileştirilmesi, eksik görülen noktada geri dönebilmek için risk payı, raporlama ve eğitim dokümanları.

Risk tablosu bir beyin fırtınasıyla hazırlanmıştır:

- Veri kaybı: yedekleme.
- Veri kalitesi ve eksik veri: terabaytlık veriyi insan gözüyle denetlemek zor olduğu için bir denetim kodu yazılması.
- Aşırı uyum (overfitting): K-katlı doğrulama gibi yöntemlere dikkat.
- Uygun olmayan veri kümeleri: uzmanlarla sıkı çalışma, daha çok veri kümesi araştırma.
- Ekipte derin öğrenme veya kodlama eksikliği: ek eğitim ya da ekip içi eğitim.
- Zaman kısıtı: ek donanım kiralama (en fazla yaklaşık 1000 saatlik ek maliyet öngörülür); proje gizliliği açısından yerli kaynaklardan tedarik tercih edilir.
- Model başarısının istenen düzeyin altında kalması: İP6 kapsamında modelleme ve hiperparametre çalışmalarına ağırlık verilmesi.

### 5.6 Çıktılar ve yaygın etki

Projede yüksek kapasiteli bir iş istasyonu kullanılacaktır. Öngörülen akademik çıktılar: yöntem ve sonuçları anlatan bir kitap bölümü ve iki makale. Ekonomik, ticari ve sosyal çıktılar: otomatik sınıflandırmayla insan kaynaklı hataların önlenmesi, erken teşhisle tedavi ve ilaç masraflarının azalması, patent ya da faydalı model. Araştırmacı yetiştirme ve yeni projelere yönelik çıktılar: doktora ve tıpta uzmanlık öğrencileri için güncel teknolojilerin kullanımı, diğer tıbbi görüntüleme tekniklerine genişleme, teknoloji transfer ofisi aracılığıyla sanayi iş birliği, medikal uzmanlar için bir kullanıcı arayüzü. Çıktılar toplantı, web sayfası ve eğitimlerle paydaşlarla (proje katılımcıları, öğrenciler, öğretim üyeleri, medikal uzmanlar) paylaşılacaktır.

Yaygın etki slaytı (ekrandan, 01:20:00), toplumsal/kültürel etkiyi (12-18 ay) kalkınma planı maddeleriyle ilişkilendirir:

- Yaşam kalitesine katkı: 706.4 (bulaşıcı olmayan hastalıklara yönelik risk faktörlerinin azaltılması için kanser taramaları dahil çeşitlendirilmiş tarama programlarının yaygınlaştırılması, erken teşhis oranlarının artırılması), 707.1 (nadir hastalıkların erken teşhisi için tarama programları).
- Refah ve eğitim seviyesine katkı: 651 (kanıta dayalı süreçler ve dijital sağlık teknolojileriyle sağlık hizmeti), 688.2 (üniversitelerde yapay zekâ, robotik ve artırılmış gerçeklik gibi alanlarda araştırma ve eğitim amaçlı yazılım ve ekipmana erişim).
- Proje sonuçlarını uygulayacak kurumlar: üniversite, TÜBİTAK ve ilgili tıbbi hizmet veren kurumlar.

Ekonomik etki olarak klinik araştırmanın akademik yükseltme kriterlerine girmesi, kronik hastaların takibinde dijital destek, yükseköğretim programlarının yeni teknolojilere uyumu ve lisansüstü dereceli personel istihdamı; potansiyel sektörel uygulama alanı olarak aşı, ilaç ve tıbbi cihaz sayılır.

## 6. Hocanın genel geri bildirimleri

### 6.1 Slayt tasarımı

Hoca üçüncü ve dördüncü gruba aynı öneriyi verir: slaytlarda çok fazla metin vardır. Beklenen, her noktada yalnız ana fikri iki-üç ya da dört-beş kelimeyle yazmaktır. Slayt sunucuya yalnız yol gösterir, anlatması gereken noktaları hatırlatır; sunucu slaytı okumadan kendi cümleleriyle anlatmalıdır. Az metinli slayt kalabalık da görünmez.

> **Hocanın vurgusu:** Slaytlar çok özet olmalı; slaytı okumadan kendi cümlelerinizle anlatın, slayt yalnız hatırlatıcıdır.

### 6.2 Yöntemin spesifik olması

Dördüncü grubun yöntem bölümü için hoca, motivasyon ve amacın tek tek açıklanmasını beğendiğini, ancak çok fazla yöntemden bahsedildiğini söyler. Bu, bir yönden iyidir ama konuyu dağınık gösterir. Proje önerisi aşamasında kesin yöntemi yazmak tabii ki beklenemez; "hepsini deneyip en uygununu bulacağız" diye düşünülebilir. Yine de "şu yöntemi, şu veri setini kullanmayı hedefliyoruz" diye daha net ve spesifik olmak gerekir; örneğin bir iki model koymak yeterlidir.

> **Hocanın vurgusu:** Bir proje önerisinde bile yöntem net olmalı: "şu metot, şu veri seti". Her yerden her şeyi almak konuyu dağıtır.

Grup, derin öğrenmenin güncel ve hızlı değişen bir alan olduğunu, bugün sayılan EfficientNet ya da DenseNet gibi modellerden birinin birkaç yıl içinde SVM gibi bir referans yöntem hâline gelebileceğini; bu yüzden şimdilik genel bir ifade kullandıklarını söyler. Başka bir üye, transfer öğrenmeyi yalnız model başarısını karşılaştırmak için düşündüklerini, asıl odaklarının önce Transformer, sonra GAN olduğunu ve bunu teke indirmenin daha iyi olabileceğini ekler. Bir üye de sağlık alanında yüzde 0,01'lik bir iyileşmenin bile değerli olduğunu, bu yüzden tek modele bağlı kalmak istemediklerini belirtir.

Hoca, tek model üzerinde durmalarını istemediğini, transfer öğrenmenin çok genel bir kavram olduğunu açıklar: önceden eğitilmiş (pre-trained) bir model alınır ve ince ayar (fine-tuning) yapılır. İlerleyen aşamalarda yöntemin "şu metot, şu veri seti" düzeyinde netleşmesi gerekir.

> **Ek bilgi (derste anlatılmadı):** Transfer öğrenmede büyük bir veri setinde (ör. ImageNet) eğitilmiş bir ağın ağırlıkları başlangıç olarak alınır; son katmanlar hedef göreve göre değiştirilir ve ağın tamamı ya da bir kısmı küçük bir öğrenme oranıyla hedef veride yeniden eğitilir. Bu, hedef veri azken bile iyi öznitelikler kullanmayı sağlar. Bu yüzden "transfer öğrenme kullanılacak" demek, hangi ön eğitimli modelin ve hangi ince ayar stratejisinin seçildiğini söylemeden yeterince spesifik değildir.

### 6.3 Geri bildirimin amacı

Hoca sunumların genel olarak çok güzel olduğunu, verdiği küçük tavsiyelerin yalnız ileriki dönemlerdeki gelişime katkı için olduğunu söyler.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:42): GNSS'siz seyrüsefer projesinde yöntemi daha ayrıntılı ve spesifik açıklayınız.

> **Cevap (grubun sözlü cevabı):** GNSS normalde mutlak konum sağlar. GNSS kaybolduğunda mutlak konumu elde etmek için ek bir veri füzyonu gerekir: ivmeölçer ve jiroskop verileriyle göreceli bir konum kestirimi yapılır, buna önceden görüntülerle eğitilmiş yapay zekâ modelinin kamera görüntüsünü öğrenilmiş görüntülerle eşleştirerek verdiği konum bilgisi eklenir. İki kaynak birleştirilerek GNSS kaybı sırasında daha kesin bir konum elde edilir.

**Soru 2** (derste sözlü, 00:19:51): Projenin çıktısı (outcome) nedir, neden önemlidir?

> **Cevap (grubun sözlü cevabı):** Çıktı, GNSS olmadan, yalnız yapay zekâ kullanarak hava aracının konum ve irtifa bilgisinin bulunmasıdır. GNSS havacılıkta kritik bir bileşendir ve onsuz uçakların güvenli uçması ve haberleşmesi çok zordur. Amaç baştan sona GNSS'siz bir uçuş değil; GNSS'in karıştırma ya da ortam koşulları nedeniyle kaybolduğu bölgede uçağın irtifasını ve konumunu koruyarak sinyal geri gelene kadar güvenli kalmasıdır.

**Soru 3** (derste sözlü, 01:22:44): Histopatoloji projesinin yöntem bölümünde çok fazla yöntem sayılmıştır; daha spesifik olunması gerekmez mi?

> **Cevap (grubun ve hocanın sözlü cevapları):** Grup, alanın hızla değiştiğini, şimdilik genel bir ifade kullandıklarını, asıl odaklarının Transformer ve GAN olduğunu, transfer öğrenmeyi karşılaştırma amacıyla düşündüklerini söyler. Hoca, önerinin henüz başlangıç aşamasında olduğu için kesin yöntemin beklenemeyeceğini ama bir iki model ve belirli bir veri setiyle daha net olunması gerektiğini, transfer öğrenmenin (ön eğitimli model + ince ayar) tek başına spesifik bir seçim olmadığını belirtir.

## Dersin Toparlaması

Bu derste dört grup, TÜBİTAK 1001 biçiminde hazırladıkları araştırma önerilerini sundu: GNSS'siz ortamda hava aracı konumlama, akıllı telefonla aktivite tanıma, VR'de sesli komutla 3B obje üretimi ve histopatolojik görüntülerde kanser sınıflandırması. Sunumlar bir araştırma önerisinin bölümlerini somut örneklerle gösterdi: problem ve özgün değer, araştırma soruları, yöntem (veri, model, doğrulama, metrikler), iş paketleri, risk tablosu ve B planları, bütçe, çıktılar ve kalkınma planı maddeleriyle ilişkilendirilen yaygın etki.

Hocanın geri bildirimleri iki noktada toplandı: sunum tekniği (kamera açık, slaytta az metin, slaytı okumadan anlatma) ve yöntem bölümünün netliği (çok sayıda yöntemi saymak yerine hangi model ve hangi veri setiyle çalışılacağını belirtmek, çıktının neden önemli olduğunu göstermek). Yöntemi açık olan aktivite tanıma sunumu bu açıdan iyi bir örnek olarak öne çıktı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
