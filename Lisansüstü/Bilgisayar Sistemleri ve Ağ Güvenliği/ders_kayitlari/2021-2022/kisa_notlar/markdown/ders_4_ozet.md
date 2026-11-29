# Ders 4 Çalışma Özeti

## Genel Konular

- Yönetimsel güvenlik konuları içinde fiziksel ve altyapı güvenliği
  - Önceki iki derste BT güvenlik yönetimi, risk değerlendirmesi ve güvenlik kontrolleri/planları işlenmişti; bu ders aynı yönetimsel çerçevenin fiziksel boyutunu ele alır.
  - Dersin planı (ekrandan, 00:35:00): genel bakış, fiziksel güvenlik tehditleri, önleme ve etki azaltma önlemleri, fiziksel güvenlik ihlallerinden kurtarma, örnek kurumsal fiziksel güvenlik politikası, fiziksel ve mantıksal güvenliğin bütünleştirilmesi.
  - Hoca, BT sistem odalarının çoğu kurumda bodrum gibi bakımsız, rutubetli yerlere konduğunu ve fiziksel güvenliğin bilgisayarcılar tarafından en çok ihmal edilen konu olduğunu söyler.
- Üç güvenlik türü (ekrandan, 00:40:00)
  - Mantıksal (lojik) güvenlik: bilgisayardaki veriyi yazılım tabanlı ve iletişim tabanlı tehditlere karşı korur.
    - Önceki derslerde konuşulan tehditler ve karşı önlemler bu kapsamdadır.
  - Fiziksel güvenlik (altyapı güvenliği): veriyi barındıran bilgi sistemlerini ve bu sistemleri kullanan, işleten, bakımını yapan insanları korur.
    - Mantıksal güvenliği bozabilecek her türlü fiziksel erişimi ya da izinsiz girişi önlemelidir.
  - Tesis güvenliği (premises security; kurumsal ya da tesis güvenliği): bütün alan, tesis ya da binalardaki insanları ve varlıkları korur.
    - Genellikle yasalar, yönetmelikler ve sözleşme/güven yükümlülükleri gereği zorunludur.
    - Çevre güvenliği, erişim kontrolü, duman ve yangın algılama, yangın söndürme, bazı çevresel korumalar, gözetleme sistemleri, alarmlar ve güvenlik görevlileri sağlar.
- Fiziksel güvenliğin iki gereksinimi
  - Fiziksel altyapıyı zarar görmeye ve yok olmaya karşı korumak: donanım, fiziksel tesis, destek altyapısı (iletim hattı, elektrik, iklimlendirme) ve personel.
  - Fiziksel altyapının kötüye kullanılmasından doğacak zararı önlemek: vandallık, hırsızlık, bilginin kopyalanması, servislerin çalınması, yetkisiz giriş.
- Fiziksel güvenlik tehditlerinin üç grubu (ekrandan, 00:45:00)
  - Çevresel tehditler, teknik tehditler, insan kaynaklı tehditler.
- Çevresel tehditler
  - Doğal afetler: kasırga (tornado), büyük tropik fırtına (hurricane), deprem, buz fırtınası/tipi, yıldırım, sel. Her biri uyarı, tahliye ve süre açısından değerlendirilir (aşağıdaki tablo).
  - Fujita kasırga şiddet ölçeği (F0-F5) ve Saffir-Simpson hurricane ölçeği (kategori 1-5).
  - Uygun olmayan sıcaklık ve nem: bileşenlerin hasar görmeye başladığı sıcaklık eşikleri.
  - Yangın ve duman: yangın süresine göre ulaşılan sıcaklıklar, malzemelerin tutuşma/erime sıcaklıkları.
  - Su: kısa devre, sulu söndürme sistemleri, borular, donma, sel sonrası çamur.
  - Kimyasal, radyolojik ve biyolojik tehlikeler.
  - Toz ve canlı istilası (küf, mantar, böcek, kemirgen).
- Teknik tehditler
  - Elektrik sorunları: düşük gerilim, yüksek gerilim, güç hattındaki gürültü.
  - Elektromanyetik girişim (EMI).
- İnsan kaynaklı tehditler
  - Yetkisiz fiziksel erişim, ekipman/veri hırsızlığı (dinleme dahil), ekipman/veriye vandallık, kaynakların kötüye kullanımı.
- Önleme ve etki azaltma önlemleri
  - Bulut bilişim, iklimlendirme ve güç kaynağı, yangın alarmı ve söndürme, su hatlarının yönetimi ve kesici sensörler, toz ve haşere kontrolü, UPS, EMI kalkanlama, erişim kontrolü ve gözetleme.
- Fiziksel güvenlik ihlallerinden kurtarma
  - Kurtarmanın temel unsuru yedekliliktir (redundancy): saha dışı yedek, şifreli uzak yedek, sıcak saha (hot site); ekipman hasarı için felaketten kurtarma planı.
- Fiziksel ve mantıksal güvenliğin bütünleştirilmesi
  - FIPS 201 PIV (Personal Identity Verification) sistem modeli ve FM 3-19.30'daki korunan alan sınıfları.

## Hocanın Özellikle Vurguladığı Kısımlar

- Güvenlik bir bütündür
  - Bir BT sisteminin güvenliği; yazılım ve verinin mantıksal güvenliği, sistemin bulunduğu fiziksel yapının ve altyapının güvenliği ile sistemi kullanan, işleten ve bakımını yapan insanların güvenliğini birlikte kapsar.
  - Fiziksel olarak zarar görmüş bir sistemi mantıksal olarak işletmek mümkün değildir.
- Her tehdit için dört aşamalı yaklaşım
  - Tehdidi önlemek, tehdit gerçekleşirse etkisini azaltmak, gerçekleşen tehdidi ortadan kaldırmak ve sistemi yeniden çalışır hale getirmek. Bu yaklaşım hem fiziksel hem mantıksal güvenlikte ayrı ayrı uygulanır.
- Sistem odasında sulu yangın söndürme tehlikelidir
  - Küçük bir yangında bile suyun donanıma vereceği zarar yangının zararından büyük olabilir; sistem odasında gazlı ya da vakumlu söndürme tercih edilmelidir.
  - Suyun ana zararı elektriksel kısa devredir; açık soğutmalı kartlarda hava yalıtımlı noktalara su gelmesi donanımı kullanılamaz hale getirir.
- Personelin güvenliği de fiziksel güvenliktir
  - Gazlı söndürme sisteminin kazayla boşalması ya da kimyasal bulaşma operatörleri zehirleyebilir; bu da fiziksel tehdit olarak ele alınmalıdır.
- Toz en çok göz ardı edilen tehditlerden biridir
  - Fanlar ve dönen depolama ortamları en hassas parçalardır; toz soğutmayı ve iklimlendirme filtrelerini de bozar.
- İnsan kaynaklı tehditler en zor olanlardır
  - İnsan davranışı tahmin edilemez, önlemleri aşacak şekilde tasarlanabilir; tehdit içeriden (personel) ya da dışarıdan gelebilir.
- Buluta taşımak riski transfer etmektir
  - Risk yönetimindeki seçenekler (transfer etmek, azaltmak, kabullenmek) içinde bulut bilişim, fiziksel risklerin transferi olarak görülür.
- Yedeğin yeri
  - Yedek, asıl sistemle aynı yerde tutulursa hırsızlık, yangın ya da depremde ikisi birlikte kaybolur; ideal olan saha dışında, düzenli aralıklarla alınan yedektir.

## Kısa Tekrar Notları

- Mantıksal güvenlik: yazılım ve iletişim tabanlı tehditlere karşı veri koruması.
- Fiziksel (altyapı) güvenlik: bilgi sistemleri ve onları kullanan/işleten/bakımını yapan insanlar.
- Tesis güvenliği: tüm tesisteki insanlar ve varlıklar; yasal zorunluluk; çevre güvenliği, erişim kontrolü, yangın, gözetleme, alarm, görevli.
- Fiziksel tehditler: çevresel, teknik, insan kaynaklı.
- Doğal afet tablosu: tornado (uyarı var ama yer belirsiz, yerinde kal, kısa ama şiddetli), hurricane (önceden belirgin uyarı, tahliye gerekebilir, saatlerden birkaç güne), deprem (uyarı yok, tahliye edilemeyebilir, kısa ama artçı tehdidi), buz fırtınası/tipi (birkaç gün önceden uyarı, tahliye edilemeyebilir, birkaç gün sürebilir), yıldırım (sensörler dakikalar önce uyarabilir, tahliye gerekebilir, kısa ama tekrarlayabilir), sel (birkaç gün önceden uyarı, tahliye edilemeyebilir, saha uzun süre yalıtılmış kalabilir).
- Fujita ölçeği: F0 64-116 km/h ... F5 419-512 km/h.
- Hasar eşikleri: disket/manyetik bant 38 °C, optik ortam 49 °C, sabit disk 66 °C, bilgisayar donanımı 79 °C, kablo termoplastik yalıtımı 125 °C, kâğıt 177 °C.
- Yangın etkileri: odun 260 °C'de tutuşur, kurşun 326 °C, çinko 415 °C, alüminyum 625 °C, dökme demir 1220 °C, sert çelik 1410 °C'de erir; yalıtımsız çelik dosya dolabı 480 °C'de bükülür.
- Su: kısa devre, sulu söndürme, boru patlaması/donma, sel sonrası çamur.
- Teknik tehditler: düşük gerilim (hizmet kesintisi), yüksek gerilim (çipleri yakabilir), güç hattı gürültüsü, EMI.
- İnsan kaynaklı: yetkisiz fiziksel erişim, hırsızlık (dinleme dahil), vandallık, kaynakların kötüye kullanımı.
- Önlemler: bulut, iklimlendirme + UPS, yangın alarmı/söndürme + sigara yasağı, su hatlarına göre ekipman yeri + kesici sensör, temiz oda/toz kontrolü, haşere kontrolü, EMI kalkanlama, kilit, takip cihazı, izinsiz giriş sensörü, kamera.
- Kurtarma: yedeklilik, saha dışı yedek, şifreli uzak yedek, sıcak saha; ekipman için felaketten kurtarma.
- FIPS 201 PIV: kart çıkarma ve yönetim, PIV ön yüzü (kart, PIN, biyometrik okuyucu), fiziksel ve mantıksal erişim kontrolü (I&A + yetkilendirme).
- FM 3-19.30 alan sınıfları: kısıtlamasız, kontrollü, sınırlı, dışlama (exclusion).

## Detaylı Açıklamalar

Ders, önceki iki derste işlenen risk değerlendirmesi ve güvenlik kontrolleri planlamasının üzerine kurulur. Hoca güvenliği bir bütün olarak tanımlar: verinin ve yazılımın mantıksal güvenliği, sistemin içinde bulunduğu binanın ve altyapının fiziksel güvenliği ve sistemi kullanan, işleten, bakımını yapan insanların güvenliği birlikte düşünülmelidir. Her tehdit için önce önleme, sonra etki azaltma, ardından tehdidi giderme ve sistemi yeniden çalışır hale getirme adımları planlanır.

Mantıksal güvenlik, bilgisayardaki veriyi yazılım ve iletişim tabanlı tehditlere karşı korur. Fiziksel güvenlik (altyapı güvenliği) ise bilgi sistemlerini ve onları kullanan, işleten ve bakımını yapan kişileri korur; mantıksal güvenliği bozabilecek fiziksel erişimleri önlemek zorundadır. Tesis güvenliği daha geniştir: bütün bina ya da kampüsteki insanları ve varlıkları korur, çoğunlukla yasal ya da sözleşmesel bir zorunluluktur ve kamera, görevli, alarm, yangın algılama gibi araçlarla sağlanır (ekrandan, 00:40:00).

Fiziksel güvenliğin iki gereksinimi vardır. Birincisi, altyapının kendisini (donanım, tesis, elektrik ve iklimlendirme gibi destek altyapısı, personel) zarar görmeye karşı korumaktır. İkincisi, altyapının kötüye kullanımından doğacak zararı (vandallık, hırsızlık, bilginin kopyalanması, servis hırsızlığı, yetkisiz giriş) önlemektir.

Fiziksel tehditler çevresel, teknik ve insan kaynaklı olmak üzere üç gruba ayrılır (ekrandan, 00:45:00). Çevresel tehditlerin başında doğal afetler gelir. Slayttaki tablo afetleri uyarı, tahliye ve süre açısından karşılaştırır (ekrandan, 00:50:00). Tornado için bölgesel bir uyarı alınabilir ama yer belirtilemez, tahliye yerine yerinde kalınır, olay kısa ama şiddetlidir. Hurricane için belirgin bir ön uyarı vardır, tahliye gerekebilir ve olay saatlerden birkaç güne sürebilir. Depremin uyarısı yoktur, tahliye imkânı olmayabilir, ilk sarsıntı kısadır ama artçı tehdidi sürer. Buz fırtınası ve tipi genellikle birkaç gün önceden haber verilir, tahliye edilemeyebilir ve birkaç gün sürebilir. Yıldırımı sensörler dakikalar önceden sezebilir, tahliye gerekebilir, kısa sürer ama tekrarlayabilir. Selde birkaç gün önceden uyarı olabilir, tahliye edilemeyebilir ve saha uzun süre ulaşılamaz kalabilir; önlem olarak sistemin ve destek sistemlerinin sudan etkilenmeyecek bir yerde ve yalıtılmış kurulması önerilir.

Fujita ölçeği tornadoları rüzgâr hızına göre F0-F5 arasında sınıflar (ekrandan, 00:55:00). F0 hafif hasara (bacalar, kırık dallar, tabelalar), F5 inanılmaz hasara (sağlam evlerin yerinden sökülmesi, otomobil boyutunda cisimlerin savrulması) karşılık gelir. Saffir-Simpson ölçeği hurricane'leri kategori 1-5 arasında sınıflar; hoca kategori 5 için rüzgâr hızının yaklaşık 240 km/h'nin üzerinde ve fırtına kabarmasının yaklaşık 5 metre olduğunu, potansiyel etkinin felaket düzeyinde olduğunu söyler. <!-- BELİRSİZ: Saffir-Simpson tablosu karelerde görünmüyor; değerler yalnız altyazıdan. --> Hoca bu ölçeklerin önemini şöyle açıklar: bina konumu, yapısı ve tahliye planı bu tehditlere göre tasarlanmalıdır.

Sıcaklık eşikleri tablosu, uzun süre maruz kalınan ortam sıcaklığında hangi bileşenin hangi sıcaklıkta zarar görmeye başladığını gösterir (ekrandan, 01:00:00; kaynak: ABD Ulusal Yangından Korunma Birliği, NFPA). Yangın süresi uzadıkça sıcaklık artar; hoca bir saatlik yangında yaklaşık 900 °C'ye, 7-8 saatlik yangında 1200-1300 °C'ye çıkılabildiğini söyler. Malzemelerin tutuşma ve erime sıcaklıkları (ekrandan, 01:05:00) bina ve donanım malzemesinin seçiminde önemlidir: ahşap kullanılan, alüminyum doğramalı ya da lehimli kart içeren bir sistem odası, bir saatlik yangında tamamen kullanılamaz hale gelebilir.

Suyun ana zararı kısa devredir. Hoca, sistem odasında sulu söndürme sistemi kurmanın, küçük bir yangında bile yangından büyük zarar verebileceğini anlatır; gazlı ya da vakumlu söndürme önerir. Sistem odasının yakınından geçen borular eskiyerek delinebilir ya da soğukta donan suyun genleşmesiyle eklem yerlerinden patlayabilir. Selde suyun yanında geride kalan çamur, özellikle hareketli parçalara zarar verir.

Kimyasal, radyolojik ve biyolojik tehlikeler kasıtlı saldırıdan ya da kazayla boşalmadan doğabilir; havalandırma ya da açık pencerelerden, ışınım durumunda çevre duvarlarından girebilir; sel de biyolojik ya da kimyasal kirlilik getirebilir (ekrandan, 01:10:00). Hoca örnek olarak gazlı söndürme sisteminin kazayla boşalmasının operatörleri tehdit etmesini ve elektromanyetik ışınımın donanıma zararını verir. Toz çoğu zaman göz ardı edilir; dönen depolama ortamları ve fanlar en hassas parçalardır, toz havalandırmayı da tıkar. Yakındaki bir binanın kontrollü yıkımı, rüzgârın taşıdığı döküntü ve bina içindeki inşaat/tadilat toz kaynağıdır. Canlı istilası yüksek nemde küf ve mantarı, ahşap ve kâğıda saldıran böcekleri ve kısa devreye yol açan küçük hayvanları kapsar (ekrandan, 01:15:00).

Teknik tehditlerin merkezinde elektrik vardır (ekrandan, 01:45:00). Düşük gerilim (düşüşler, kısmi ve tam kesintiler) hizmeti keser; hoca aşırı yüklenmiş prizleri ve kötü tesisatı örnek verir, bu durum hem gerilim düşümüne hem yangın riskine yol açar. Yüksek gerilim (dalgalanma, arıza, yıldırım) çipleri yakabilir. Güç hatlarındaki gürültü cihazların çalışmasını bozabilir. Hoca bunu Faraday'ın indüksiyon yasasıyla açıklar: değişen manyetik alan iletkende gerilim indükler; bu gerilim cihaza zarar verebilir ya da iletim hattındaki bitlerin yanlış algılanmasına yol açabilir. Elektromanyetik girişim (EMI) güç hatları, motorlar, fanlar, ağır ekipman, cep telefonları, mikrodalga röle antenleri ve yakındaki radyo istasyonlarından kaynaklanır; boşlukta ve güç hatları üzerinden yayılır, çakışma, paket kaybı ve aralıklı hatalara neden olabilir.

İnsan kaynaklı tehditler daha az tahmin edilebilir, önlemleri aşmak için tasarlanabilir ve başa çıkılması daha zordur (ekrandan, 01:50:00). Bunlar yetkisiz fiziksel erişim (bilgi varlıkları genellikle kısıtlı alanlardadır ve bu erişim hırsızlık, vandallık ya da kötüye kullanıma yol açabilir), ekipman ya da veri hırsızlığı (dinleme ve hat dinleme bu gruptadır; içeriden biri ya da yetkisiz erişim kazanmış bir dışarıdan biri yapabilir), ekipman ya da veriye vandallık ve kaynakların kötüye kullanımıdır.

Önleme ve etki azaltma önlemleri (ekrandan, 01:55:00) bulut bilişimle başlar; hoca bunu risk transferi olarak yorumlar. Uygun olmayan sıcaklık ve neme karşı iklimlendirme ve güç kaynağı, yangın ve dumana karşı alarm, duman dedektörü ve sigara yasağı, suya karşı su hatlarının yönetimi, ekipmanın konumu ve suyu algılayınca elektriği kesen sensörler, diğer tehditlere karşı uygun teknik önlemler, toz girişinin sınırlandırılması ve haşere kontrolü önerilir. Teknik tehditlere karşı kritik cihazlara UPS konur, EMI'ye karşı kalkanlama (Faraday kafesi, hocanın örneğiyle duvarların kurşun levhayla kaplanması) yapılır. İnsan kaynaklı tehditlere karşı kilit mekanizmaları, hareketli donanıma takip cihazları, güç anahtarı kontrolü, izinsiz giriş sensörleri, alarmlar ve kesintisiz izlenen güvenlik kameraları kullanılır. <!-- BELİRSİZ: insan kaynaklı tehditlere karşı önlem slaytı karelerde görünmüyor; liste altyazıdan kuruldu. -->

Kurtarmanın en temel unsuru yedekliliktir (ekrandan, 02:00:00). Veri kaybına karşı bütün önemli veri saha dışında ve olabildiğince sık güncellenerek tutulmalıdır; toplu şifreli uzak yedek kullanılabilir; kritik durumlarda işletimi anında devralacak bir uzak sıcak saha kurulabilir. Fiziksel ekipman hasarından kurtarma, hasarın türüne ve temizliğe bağlıdır ve felaketten kurtarma uzmanları gerekebilir.

Son bölümde fiziksel ve mantıksal güvenliğin bütünleştirilmesi işlenir. FIPS 201 (kişisel kimlik doğrulama, PIV) modeli (ekrandan, 02:05:00) üç parçadan oluşur: PIV kart çıkarma ve yönetimi (kimlik profili ve kayıt, kart basma ve bakım, anahtar yönetimi, PKI dizini ve sertifika durum yanıtlayıcısı), PIV ön yüzü (kart okuyucu/yazıcı, PIV kart, PIN giriş cihazı, biyometrik okuyucu) ve erişim kontrolü. Erişim kontrolü fiziksel ve mantıksal olarak ikiye ayrılır; her ikisinde de tanımlama ve kimlik doğrulama (I&A) ile yetkilendirme adımları ve yetkilendirme verisi vardır, korunan kaynak fiziksel ya da mantıksal kaynaktır. Hoca bunu büyük bir market zinciri örneğiyle anlatır: merkezde kimlik ve yetkilendirme veritabanları, kenarlarda kartlı ve biyometrik girişler, kasalar, dizin hizmeti ve insan kaynakları veritabanı birbirine bağlıdır. Son olarak FM 3-19.30 korunan alanları dört sınıfa ayırır (ekrandan, 02:10:00): kısıtlamasız alan (güvenlik ilgisi yok), kontrollü alan (sınırlı ya da dışlama alanının çevresindeki, erişim ihtiyacı olan personele açık tampon bölge), sınırlı alan (güvenlik varlığına yakın, kontrolsüz hareket erişim sağlayabileceği için refakat ve iç kısıtlamalar uygulanan alan) ve dışlama alanı (güvenlik varlığını içeren, kontrolsüz hareketin doğrudan erişim sağladığı alan).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
