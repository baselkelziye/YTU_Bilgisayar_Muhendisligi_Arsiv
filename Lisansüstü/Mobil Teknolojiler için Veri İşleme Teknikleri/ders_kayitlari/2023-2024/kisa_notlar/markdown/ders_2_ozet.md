# Ders 2 Çalışma Özeti

## Genel Konular

- Mobil uygulama kategorileri ve kullanım istatistikleri (ekrandan, 00:10:00 ve 00:15:00)
  - Etkin uygulamaların payına göre ilk sıralar: Games %21,53, Business %10,11, Education %8,67, Lifestyle %8,62, Utilities %6,24, Entertainment %5,72. Listenin sonunda Medical %1,93, Reference %1,93, News %1,81 vardır.
  - Oyun alanı hem en kalabalık hem de en çok gelir getiren alandır; girişimlerin önemli bir bölümü bu alandadır ve Unity öne çıkan geliştirme ortamıdır.
  - Ocak 2021 verisine göre mobil cihazda günde ortalama 4 saat 10 dakika geçiriliyor. Bu sürenin %44'ü sosyal medya ve iletişim, %26'sı video ve eğlence, %9'u oyun, %21'i diğer uygulamalarda geçiyor. İlk iki kalem birlikte yaklaşık %70 eder.
  - Uygulama geliştirmeden önce hangi alana hitap edileceği belirlenmelidir. Bu karar marketteki tanıtımı, anahtar kelimeleri ve uygulamanın hangi ülkede tutacağını etkiler. Teknik olarak iyi bir uygulama tek başına yetmez; pazar analizi de gerekir.
- Sosyal medya verisi ve çoklu öznitelik uzayı
  - YouTube, Twitter ve Instagram ilk amaçlarının ötesine geçti (YouTube bir tür televizyon kanalı, Instagram ürün reklamı, Twitter kişisel gazetecilik gibi).
  - Bu platformların içerikleri üzerinde doğal dil işleme ve görüntü/video işleme ile çok sayıda araştırma yapılıyor. Örnek: kişinin tweet'lerinden intihar riskini önceden tespit etmeye çalışan bir çalışma.
  - Çoklu öznitelik uzayı (multi-feature space): Tahmin yalnız doğrudan ölçülen özniteliklerle değil, dolaylı etkileyen bilgilerle de yapılır.
    - Döviz/borsa tahmininde teknik göstergelerin (destek, direnç, kırılım noktaları) yanında demeçler ve haber içerikleri de kullanılabilir.
    - Trafik akış hızı tahmininde hız verisinin yanında meteoroloji, kaza, yol bakım çalışması ve etkinlik (maç, konser, miting) bilgileri de kullanılabilir.
- Mobil dünyanın temel sorunları (ekrandan, 00:20:00)
  - Device Fragmentation: Çok sayıda cihaz, farklı ekran çözünürlükleri ve boyutları, farklı batarya özellikleri. Arayüzün her cihazda düzgün görünmesi zorlaşır. Android'in Material Design yaklaşımı ve responsive tasarım bu sorunu büyük ölçüde azalttı.
  - Operating System Fragmentation: Mobil işletim sistemleri arasındaki farklar. Windows Mobile ve BlackBerry döneminde bu daha büyük bir sorundu; bugün iki ana işletim sistemi kaldığı için daha durağan bir ortam var.
- Mobil web, responsive tasarım ve HTML5
  - Responsive Design: Sayfanın tablet, telefon ya da bilgisayar ekranına göre kendini yeniden yerleştirmesi. Mobil web uygulaması geliştirmek, temelde web uygulaması geliştirmekle aynıdır.
  - HTML5, JavaScript ile birlikte istemci tarafının yeteneklerini artırdı. Sunucuda yapılan birçok iş standartlaştı ve tarayıcıya taşındı.
  - HTML5 özellikle multimedya kullanımını kolaylaştırdı ve kaynak tüketen, yavaş açılan Flash teknolojisinin yerini aldı.
- Mobil uygulama geliştirme tekniklerinin tekrarı
  - Native: Platformun nesneye dayalı dilleriyle yazılır; cihazın kamera, sensör gibi yeteneklerini en iyi kullanan ve en yüksek performanslı yoldur.
  - Web tabanlı: HTML, CSS ve JavaScript ile yazılır.
  - Hibrit: Web teknolojileriyle yazılan uygulama native bir konteyner içine konur; böylece markete yüklenebilir. Çok yaygın değildir.
  - Cross-platform: Tek kod tabanından iki platforma birden uygulama üretilir. Bugün React Native ve Flutter öne çıkıyor.
  - Seçim uygulamanın ihtiyacına göre yapılır: Cihaz donanımı yoğun kullanılmayacaksa ve performans kaygısı yoksa native şart değildir.
- Cross-platform araçların avantajları (ekrandan, 00:30:00)
  - Reduction of required skills: Ortak programlama dilleri sayesinde geliştiriciden beklenen beceri azalır.
  - Reduction of coding: Kaynak kod bir kez yazılır ve her desteklenen işletim sistemi için derlenir.
  - Reduction of development time and long term maintenance costs: Tek noktadan yönetim, iki ayrı native kod tabanına göre bakım maliyetini düşürür.
  - Decrement of API knowledge: Her işletim sisteminin API'lerini değil, yalnız seçilen aracın API'lerini bilmek yeter.
  - Greater ease of development: Her işletim sistemi için ayrı native uygulama yazmaya göre daha kolaydır.
  - Increment of market share: İlgili iş modeli için pazar payını ve yatırım getirisini (ROI) artırır.
- Cross-platform araçların dezavantajları ve seçim ölçütleri
  - Daha büyük kod boyutu, daha fazla enerji tüketimi, sensör ve kamera gibi alt seviye yeteneklerin native kadar iyi kullanılamaması.
  - Seçim ölçütleri: desteklenen işletim sistemi sayısı (artık belirleyici değil), lisans, programlama dili (ekibin yatkın olduğu dil), native API'lere erişim düzeyi, IDE desteği.
- Cross-platform araçlar listesi (ekrandan, 00:35:00)
  - Slayttaki liste: Xamarin, PhoneGap, React Native, Sencha Touch, Flutter, Ionic, Native Script, Appcelerator Titanium, Apache Cordova, Unity 3D, Qt, 5App.
  - Slayttaki kullanım grafiği (katılımcı yüzdesi): React Native %42, Flutter %30, Cordova %29, Ionic %28, Xamarin %26, Unity %12, PhoneGap %11, NativeScript %11, Apache Flex %5, Dojo %4.
  - React Native (Facebook desteği) ve Flutter (Google desteği) liderliğini koruyacak gibi görünüyor. PhoneGap ve Cordova gibi eski araçların kullanımı azaldı. Xamarin C# ile geliştirme yapılan bir ortamdır.
- Mobil güvenlik araştırma konuları
  - Replay saldırısı: Kullanıcının kaydedilmiş sesinin başka bir cihazdan çalınarak sesli kimlik doğrulamanın aşılması. Tespit için cihaz hoparlöründen çıkan sesle insan sesinin frekans aralığı farkları ve gürültü (noise) özellikleri incelenir.
  - Canlılık tespiti (liveness): Yüz tanımada kameraya tutulan fotoğrafla canlı kişiyi ayırt etmek. Biyometrik kimlik tanıma (biometric identification) kritik bir alandır.
  - Sürekli kimlik doğrulama (continuous authentication): İvmeölçer, jiroskop ve manyetometre verisi ile klavye kullanım biçimi belirli pencerelerle (15, 20, 30 saniye) analiz edilip kullanıcının telefonun sahibi olup olmadığı doğrulanır. Bankacılık uygulamalarında kullanılıyor.
- Sensörler: tanım ve türler (ekrandan, 00:50:00 ve 01:00:00)
  - Sensör, çevremizde gerçekleşen fiziksel değişimi çıktı olarak üretebilen cihazdır. Akıllı telefonu, IoT cihazlarını ve çevresel zeka sistemlerini "akıllı" yapan şey çevreyi algılamalarıdır.
  - Slayttaki sensör türleri: Vision and Imaging, Temperature, Radiation, Proximity, Pressure, Position, Photoelectric, Particle, Motion, Metal, Level, Leak, Humidity, Gas and Chemical, Force, Flow, Flaw, Flame, Electrical, Contact, Non-Contact.
  - Slaytta 72 maddelik ayrıntılı bir sensör listesi vardır; örneğin araba sensörleri (CAN veriyolundan gelen devir, yakıt seviyesi, lastik basıncı) otonom araçlar için vazgeçilmezdir.
  - Telefona harici olarak takılabilen sensörler: termal kamera, balık gözü lens, kan şekeri ölçen sağlık kitleri.
  - Kritik sistemlerde (uçaklar, sensör ağları) aynı sensörden en az iki tane konur, verileri birbiriyle doğrulanır ve biri bozulursa diğeriyle devam edilir. Sensör arızası motor arızasından çok daha sık görülür.
- Otonom araç sensörleri ve sensör füzyonu
  - Radar, LIDAR, kamera, ultrasonik sensör (yakın mesafe, park) ve GPS kullanılır.
  - LIDAR nesnenin varlığını ve mesafesini (derinlik) verir. Kamera ise renk ve doku bilgisiyle nesnenin ne olduğunu (insan, hayvan, araba, motosiklet) söyler. İkisi birlikte karar üretir.
  - Mümkün olan en az sensörle iş çözülmek istenir, ama bazen birden fazla sensör gerekir. Pahalı ve enerji tüketen sensörler (GPS, kamera) yerine birden fazla ucuz sensör tercih edilebilir: ulaşım aracı tespitinde GPS yerine ivmeölçer, manyetometre ve jiroskop kullanılarak %90'ın üzerinde başarıya ulaşılabildiği aktarıldı.
- Telefon sensörleri tek tek
  - Proximity (yakınlık) sensörü: Kızılötesi ışınla telefonun kulağa yaklaştığını anlar; ekranı kapatır. Amaç enerji tasarrufu ve yanlışlıkla tuşa basmayı önlemektir. Telefonlarda genelde yakın/uzak biçiminde ayrık (discrete) değer üretir.
  - Arabalardaki park sensörleri daha hassas ve uzun menzilli ölçüm için ultrasoniktir. Binalardaki hareket algılayıcılar pasif kızılötesi (PIR) sensördür.
  - Light (ışık) sensörü: Ortam ışığını ölçer, ekran parlaklığını ayarlar; hem göz konforu hem enerji tasarrufu sağlar. Birimi lüks (lümen de anıldı). Bazı üst düzey telefonlar beyaz, kırmızı, yeşil ve maviyi ayrı ölçebilir (ekrandan, 01:20:00).
  - Barometre: Atmosfer basıncını ölçer (birimi bar ya da pascal). Cihazın deniz seviyesinden yüksekliğini bulup GPS doğruluğunu artırmak için kullanılır (ekrandan, 01:25:00). Kapalı alanda kat değişimini anlamak için de kullanılabilir; dronelarda GPS'in yükseklik verisini doğrulamak için kritiktir. Telefonlarda artık az görülür.
  - Manyetometre: Dünya'nın manyetik alanına göre yön verir, dijital pusulanın temelidir (ekrandan, 01:30:00). Birimi mikrotesla. Ortamdaki metal yoğunluğundan etkilenir; bu yüzden metro gibi araçların tespitinde ivmeölçer ve jiroskopa önemli katkı sağlar. Anahtar gibi metal eşyalar gürültü oluşturur.
  - İvmeölçer: Genelde 3 eksenli (X, Y, Z), birimi m/s². Varsayılan ivmeölçer yerçekimini de içeren değer üretir; lineer ivmeölçer yerçekimini çıkarır. Bir gövde ve bu gövdeye bağlı ama hareket edebilen bir kütleden oluşur (ekrandan, 01:35:00).
  - Jiroskop: Belirli eksen etrafındaki dönme hızını ölçer, birimi rad/s.
  - Termometre ve nem ölçer: Telefonlarda sıcaklık sensörü daha çok cihazın ve bataryanın iç sıcaklığını izlemek içindir. Nem ölçer telefonlarda artık pek yoktur.
  - Parmak izi okuyucu, pedometre, kalp atış hızı ölçer (bazı telefonlarda kamera yanında, ekrandan 01:45:00), radyasyon ölçer, mikrofon ve kamera.
  - Mikrofon ve kamera en değerli sensörlerdir ama gizlilik ve güvenlik riski taşır; sensör verisinin manipüle edilebilmesi önemli bir saldırı alanıdır.
- Donanımsal, yazılımsal ve sanal sensörler
  - Hardware sensör: Fiziksel bir parçadır (ivmeölçer, sıcaklık, jiroskop, ışık).
  - Software sensör: Donanımsal sensörlerin değerlerini kullanarak çıktı üretir. Örnekler: orientation (ivmeölçer, manyetik alan ve jiroskop verisi), lineer ivmeölçer (yerçekimi çıkarılmış), pedometre.
  - Virtual (sanal) sensör: Sensör verilerinden yeni, üst düzey bir bilgi üretir. Örnekler: yüz görüntüsünden duygu durumu (mutlu, üzgün, kızgın, nötr), sıcaklık, nem, basınç ve rüzgardan "yağmurlu/karlı/parçalı bulutlu" hava durumu bilgisi.
  - Wi-Fi ve baz istasyonu sinyal gücü (RSSI, Received Signal Strength Indicator) de sensör verisi olarak kullanılabilir: mesafe tahmini, konuşma için uygun bölge bilgisi, kapsama haritası (crowdsensing ile).
- Enerji tüketimi (ekrandan, 02:00:00 ve 02:10:00)
  - Sensörler arasında açık ara en çok GPS tüketir (dört senaryoda da yaklaşık %45-55). Hareket sensörleri arasında manyetometre görece yüksektir. Orientation sensörünün tüketimi, diğer sensörlerin verisini işlediği için yüksektir.
  - Askıda (suspended) durumda toplam güç 68,6 mW, en büyük pay GSM'dir. Arka ışık kapalı boşta (idle) durumda toplam 268,8 mW, en büyük pay grafiktir.
  - Ekran parlaklığı: Güç, parlaklık düzeyiyle önce yavaş, orta seviyeden sonra hızla (yaklaşık karesel) artar (ekrandan, 02:15:00).
  - OLED gibi her pikselin kendi diyotla aydınlatıldığı ekranlarda siyah pikseller kapatılır; koyu temalar bu yüzden enerji kazandırır.
  - Dinamik yenileme hızı ve adaptif Wi-Fi taraması (kullanım alışkanlığına göre sorgulama sıklığını değiştirmek) enerji tasarrufu sağlar.
  - Günlük kullanım senaryoları (Suspend, Casual, Regular, Business, PMD) ve pil ömrü tablosu (ekrandan, 02:20:00) aşağıda Detaylı Açıklamalar'dadır.
- Sağlık ve spor uygulamaları
  - Akıllı saatler oksijen satürasyonu ve kalp ritmi düzensizliği gibi anormallikleri tespit edebiliyor. Asıl hedef bu verilerin birleştirilerek kapsamlı tanıya dönüştürülmesi; bunun için doktorlarla ortak çalışma gerekir.
  - Kestirimci bakım (predictive maintenance): Arızayı olmadan önce öngörmek. Endüstride titreşim verisiyle anomali tespiti; sağlıkta kalp krizi, düşme ya da araçta uyuklama riskinin önceden tespiti.
  - Spor biliminde kas yorgunluğu ölçümleri ve tenis vuruşunun saat sensörleriyle değerlendirilmesi.
- Konum yetenekleri (ekrandan, 02:25:00)
  - GPS: 20-50 m hassasiyet; 2D konum için 3, 3D konum için 4 uydu; kapalı alanda çalışmaz ve bataryayı çok tüketir.
  - Diğer yöntemler: baz istasyonu üçgenlemesi, Wi-Fi ağı üçgenlemesi, kapalı alan konumlandırma, RFID, NFC.
  - Kapalı alan konumlandırma: ivmeölçer ve jiroskopla göreceli konum, Wi-Fi erişim noktalarından alınan sinyaller ve Bluetooth Low Energy kullanan beacon'lar. Beacon'lar kullanıcı bir şey yapmadan konum verir ama kurulum maliyetlidir; QR kod daha ucuz bir alternatiftir ama kullanıcının işlem yapmasını gerektirir.

## Hocanın Özellikle Vurguladığı Kısımlar

- İvmeölçerin hangi değeri gösterdiğini bilmek
  - Masada duran telefonda varsayılan ivmeölçer bir eksende yaklaşık 9,81 m/s², diğer eksenlerde yaklaşık 0 gösterir. Bu değerden belirgin sapma (örneğin 8,8) kalibrasyon sorunudur.
  - Serbest düşen telefonda varsayılan ivmeölçer bütün eksenlerde 0 gösterir. Lineer ivmeölçerde tersi olur: masada 0, düşerken 9,81.
  - Hangi ivmeölçerin kullanıldığı bilinmezse yanlış sonuç çıkarılır.
- Çoklu öznitelik uzayı
  - Daha önce hesaba katılmamış ya da katılması zor öznitelik uzaylarını ilişkilendirmek tahmin başarısını çoğu zaman ciddi ölçüde artırır. Tez ve araştırmalarda bu bakış açısı önerildi.
- En az sensör, en düşük maliyet ve enerji
  - Mümkün olduğunca düşük maliyetli ve az enerji harcayan sensörler kullanılmalıdır. GPS ve kamera pahalıdır; hareket sensörleri çoğu zaman GPS'in verdiği bilgiyi daha ucuza verir.
- Hırsız-polis oyunu
  - Güvenlikte her savunmaya karşı yeni bir saldırı çıkar (gürültü ekleyip çıkararak replay tespitini atlatmak gibi). Sensör verisinin manipülasyonu, ileride uçak, otonom araç ve fabrika gibi büyük sistemlere yönelik önemli bir saldırı türü olacaktır.
- Adaptif yaklaşım
  - Mobil enerji tasarrufu çözümlerinin çoğu adaptif yaklaşımdan geçer. Sabit periyotlu işlerle verim elde etmek zordur.
- Tespit etmeden önce öngörmek
  - Kestirimci bakımda amaç arızayı ya da riski olmadan önce tahmin etmektir.

## Kısa Tekrar Notları

- En çok uygulama oyun kategorisinde (%21,53); en çok zaman sosyal medya (%44) ve video/eğlence (%26) uygulamalarında geçiyor.
- İki temel sorun: Device Fragmentation ve Operating System Fragmentation.
- Responsive Design: sayfa ekran boyutuna göre kendini yerleştirir. HTML5 + JavaScript istemciyi güçlendirdi, Flash'ın yerini aldı.
- Cross-platform: daha az beceri, daha az kod, düşük bakım maliyeti, daha az API bilgisi; buna karşılık büyük kod, yüksek enerji, zayıf donanım erişimi.
- Öne çıkan cross-platform araçları: React Native ve Flutter.
- Sensör: fiziksel değişimi çıktıya dönüştüren cihaz.
- Birimler: ışık lüks, barometre bar/pascal, manyetometre mikrotesla, ivmeölçer m/s², jiroskop rad/s.
- Masadaki telefon: varsayılan ivmeölçer 9,81; serbest düşüşte 0. Lineer ivmeölçerde tersi.
- Manyetometre metal yoğunluğundan etkilenir; ulaşım aracı tespitine katkı verir.
- Hardware sensör fiziksel; software sensör diğer sensörlerden hesaplar (orientation, lineer ivmeölçer, pedometre); virtual sensör üst düzey bilgi üretir (duygu, hava durumu).
- RSSI: sinyal gücü göstergesi; mesafe ve kapsama haritası için kullanılır.
- En çok enerji tüketen sensör GPS; telefonda ekran parlaklığı orta seviyeden sonra tüketimi hızla artırır.
- GPS: 20-50 m hassasiyet, 2D için 3, 3D için 4 uydu, kapalı alanda çalışmaz. Kapalı alanda Wi-Fi ve BLE beacon kullanılır.

## Detaylı Açıklamalar

- Mobil uygulama pazarında başarı yalnız teknik kaliteye bağlı değildir. Ders, çocuk gelişimine yönelik oyun tabanlı bir uygulama örneğiyle, uygulamanın kabul görmesinin uzun sürebildiğini anlattı: okullarla ve doktorlarla görüşmek, uygulamaya yönlendiren bilgi siteleri hazırlamak gibi pazarlama adımları da gerekiyor. Uygulamanın kategorisi, anahtar kelimeleri ve hedef ülkesi baştan düşünülmelidir; bir uygulama bir ülkede tutup başka bir ülkede tutmayabilir.

- Çoklu öznitelik uzayı fikri, tahmin problemlerinde yalnız doğrudan ölçülen değişkenlerle yetinmemek demektir. Döviz kuru ya da borsa tahmininde klasik teknik analiz (trend, destek-direnç, kırılım) kullanılır; ama bazı ülkelerde fiyatları demeçler ve kararlar da belirler. Bu yüzden haber ve sosyal medya metinlerinin analizi ek bir öznitelik uzayı olur. Trafik akış hızı tahmininde de hız verisine meteoroloji, kaza, yol bakım çalışması ve etkinlik bilgileri eklenebilir. Hocaya göre bu tür ek öznitelik uzaylarını bulup ilişkilendirmek başarıyı çoğu zaman olumlu yönde etkiler.

- Cross-platform araçlar, tek kod tabanından birden fazla işletim sistemi için uygulama üretir. Hoca kod azalmasını Python ile C arasındaki farka benzetti: Python'da birkaç satırda yazılan bir iş C'de çok daha uzun sürer; cross-platform araçlarda da tek kod iki platforma hizmet eder. Bedeli performanstır: daha büyük kod, daha fazla enerji tüketimi ve sensör, kamera gibi alt seviye yeteneklere native kadar iyi erişememe. Araç seçerken lisans, dil, native API erişimi ve IDE desteği değerlendirilmelidir.
  <!-- BELİRSİZ: Hoca React Native ve Flutter'ın cross-platform uygulamaların ne kadarını oluşturduğuna dair bir oran söyledi; altyazıda "4T3" diye bozuk geçiyor. -->

- Replay saldırısında kullanıcının kaydedilmiş sesi bir cihazdan çalınarak sesli kimlik doğrulama aşılmaya çalışılır. Derste ilk ipucu olarak, hoparlörden çıkan sesin frekans aralığının insanın kendi sesinden farklı olduğu söylendi. Bir öğrenci, örnekleme frekansı yüksek bir cihazla kayıpsız kaydedilmiş sesin bu yöntemi atlatabileceğini belirtti; hoca bunu doğru buldu ve ikinci bir araştırma yönü olarak doğal konuşmadaki gürültüyle cihazın dijital olarak ürettiği gürültü arasındaki farkı anlattı. Saldırgan da gürültü ekleyip çıkararak bu tespiti atlatmaya çalışabilir.

- Sürekli kimlik doğrulamada amaç, uygulamaya bir açıktan girilmiş olsa bile kullanım biçimi farklı olan kişiyi tespit etmektir. Zorluk şudur: Telefon sahibinin verisi vardır ama telefonu ele geçirebilecek yüzlerce farklı kişinin verisi yoktur. Bu yüzden klasik gözetimli (supervised) sınıflandırma kurulamaz; yarı gözetimli ya da gözetimsiz anomali tespiti yöntemleri gerekir.

- İvmeölçer örneği dersin en ayrıntılı tartışmasıdır. Varsayılan ivmeölçer, yerçekimini de içeren değeri verir. Düz bir zemindeki telefonda bir eksen yaklaşık 9,81 m/s², diğerleri yaklaşık 0 gösterir; hocanın bir deneyde gördüğü 8,8 gibi bir değer kalibrasyon sorununa işaret eder. Telefon 10. kattan düşerken (sürtünme ihmal edildiğinde) varsayılan ivmeölçer bütün eksenlerde 0 gösterir, çünkü telefon yerçekimiyle birlikte serbest düşer. Lineer ivmeölçer ise yerçekimini çıkardığı için masada 0, serbest düşüşte 9,81 gösterir. Lineer ivmeölçer donanım olarak bulunabilir ya da genel ivmeölçerden yerçekimini yazılımla çıkaran bir software sensör olabilir.

- Sensör türleri ve birimleri özet tablosu (altyazı ve karelerden):

  | Sensör | Ölçtüğü | Birim | Türü |
  |---|---|---|---|
  | Proximity | Nesneye yakınlık (telefonda genelde yakın/uzak) | ayrık değer ya da cm | Donanım (kızılötesi) |
  | Light | Ortam ışığı | lüks | Donanım |
  | Barometre | Atmosfer basıncı | bar / pascal | Donanım |
  | Manyetometre | Manyetik alan | mikrotesla | Donanım |
  | İvmeölçer | İvme (yerçekimi dahil) | m/s² | Donanım |
  | Lineer ivmeölçer | Yerçekimsiz ivme | m/s² | Donanım ya da yazılım |
  | Jiroskop | Dönme hızı | rad/s | Donanım |
  | Orientation | Cihazın yönü (dikey/yatay) | - | Yazılım |
  | Pedometre | Adım sayısı | adım | Yazılım |

- Enerji tüketimi tarafında ilk grafik (ekrandan, 02:00:00), dört senaryoda (Stationary Indoor, Moving Indoor, Stationary Outdoor, Moving Outdoor) sensörlerin güç payını gösterir: GPS her senaryoda yaklaşık %45-55 ile açık ara öndedir; manyetik alan sensörü yaklaşık %12-13 ile hareket sensörleri içinde en yükseğidir; orientation hareket halinde yükselir. İkinci slayttaki iki grafik (ekrandan, 02:10:00): askıda durumda toplam 68,6 mW ve en büyük pay GSM (yaklaşık 30 mW); arka ışık kapalı boşta durumda toplam 268,8 mW ve en büyük pay grafik (yaklaşık 83 mW).

- Günlük enerji kullanımı tablosu (ekrandan, 02:20:00), güç payları toplamın yüzdesi olarak:

  | Senaryo | GSM | CPU | RAM | Graphics | LCD | Backlight | Rest | Pil ömrü (saat) |
  |---|---|---|---|---|---|---|---|---|
  | Suspend | 45 | 19 | 4 | 13 | 1 | 0 | 19 | 49 |
  | Casual | 47 | 16 | 4 | 12 | 2 | 3 | 16 | 40 |
  | Regular | 44 | 14 | 4 | 14 | 4 | 7 | 13 | 27 |
  | Business | 51 | 11 | 3 | 11 | 4 | 11 | 10 | 21 |
  | PMD | 31 | 19 | 5 | 17 | 6 | 6 | 14 | 29 |

  - Hoca, senaryolar arasında GSM ve CPU paylarının birbirine yakın olduğunu, asıl farkı arka ışığın (backlight) yarattığını söyledi. Tabloda Suspend ile Business arasındaki pil ömrü oranı $49/21 \approx 2{,}33$'tür (python ile hesaplandı); hocanın "iki kat" farkı buna karşılık gelir.

- Konum tarafında GPS dış mekânda ilk tercihtir. Kapalı alanda Wi-Fi erişim noktalarının sinyalleri, ivmeölçer ve jiroskopla göreceli konum ve Bluetooth Low Energy kullanan beacon'lar kullanılır. Beacon'lar marketlerde hangi bölümde ne kadar kalındığını, restoranlarda hangi masadan sipariş geldiğini kullanıcı bir şey yapmadan belirleyebilir; QR kod ucuzdur ama kullanıcının kodu taratması gerekir.
  > **Ders sonrası not:** Hoca GPS'te konumun en az 3 uydudan gelen sinyal gücüne bağlı olarak belirlendiğini söyledi. GPS büyük olasılıkla sinyal gücünü değil, sinyallerin uydudan alıcıya ulaşma süresine dayanan uzaklık ölçümlerini kullanır (trilaterasyon). Slayttaki bilgiye göre de 3 uydu yalnız 2D konum verir; 3D konum için 4 uydu gerekir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
