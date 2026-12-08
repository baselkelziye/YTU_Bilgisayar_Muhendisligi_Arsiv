# Ders 11 Çalışma Özeti: Geniş Alan ve Erişim Teknolojileri Sunumları: WiMAX, GSM, ISDN, X.25, Frame Relay, Kablo TV, ADSL ve ATM

## Genel Konular

- Dersin yapısı
  - Bu derste konular grup sunumlarıyla işlendi. Sırasıyla WiMAX, GSM, ISDN, X.25, Frame Relay, Kablo TV (CATV), ADSL ve ATM anlatıldı.
  - Hepsi, veri iletişiminde fiziksel ve veri bağı katmanına yakın çalışan geniş alan ağı (WAN) ve erişim teknolojileridir.
- WiMAX (Worldwide Interoperability for Microwave Access, IEEE 802.16)
  - Metropol alan ağı (MAN) gibi geniş alanlar için geliştirilmiş kablosuz erişim teknolojisidir. xDSL'e kablosuz bir alternatif olarak tasarlanmıştır.
  - Uzun bir direğe yerleştirilen verici anten ve küçük alıcılardan oluşan bir yapıdır.
  - Standartta iki katman tanımlıdır: fiziksel katman ve veri bağı (MAC) katmanı. Bağlantı yönelimlidir (connection oriented); iletişimden önce bağlantı kurulur.
  - Kapsama başta 15 km çapında hedeflenmiş, standartlaşınca 4-5 km'ye sabitlenmiştir. Wi-Fi'nin menzili 30-100 m'dir.
  - Tipleri (ekrandan, 00:15:00): sabit WiMAX (802.16d) ve mobil WiMAX (802.16e). Mobil WiMAX, 802.16d'de olmayan taşınabilirliği ve tam mobiliteyi amaçlar.
  - Fiziksel katmanda OFDM, çoklu erişimde OFDMA kullanılır. OFDM'de bir zaman aralığında tek kullanıcıya izin verilir; OFDMA'da aynı zaman aralığında farklı kullanıcılara daha düşük hızla hizmet verilir.
  - Çalışma bantları 2.3, 2.5 ve 3.4-3.8 GHz civarıdır; mobil WiMAX 3.3 GHz'de de çalışabilir. <!-- BELİRSİZ: altyazıda "2.3, 2.5, 3.4 ve 3.8 bantlarında" deniyor; birim ve aralık slaytta görülmedi. -->
- GSM (Global System for Mobile Communication)
  - 1980'lerde Avrupa'daki uyumsuz mobil sistemlerin yerine ortak bir standart ihtiyacından doğmuştur.
  - Üç alt sistem: radyo, çekirdek (core) ve yönetim (management). Ağ hiyerarşiktir: MSC'lere (Mobile Switching Center) bağlı yönetim bölgeleri ve onların içindeki konum bölgeleri (location area).
  - Kullanıcı ile donanım açıkça ayrılır; her ikisinin de benzersiz tanımlayıcısı vardır: SIM, IMEI, IMSI, MSISDN, MSRN ve LAI.
  - Hizmetler: taşıyıcı (bearer) servisler, tele servisler ve ek (supplementary) servisler.
  - Radyo kanalının karakteristiği ve çoklu erişim yöntemleri (FDMA, TDMA) anlatıldı.
- ISDN (Integrated Services Digital Network)
  - Ses, veri ve görüntüyü aynı sayısal ağ üzerinden taşır. Uçtan uca sayısal iletim, modemle analog-sayısal dönüşüm gereğini ortadan kaldırma fikrinden doğmuştur.
  - Arayüzler: BRI (2B+D), PRI (23B+D ya da 30B+D), dar bant (N-ISDN) ve geniş bant (B-ISDN).
  - Hizmetler: taşıyıcı, tele ve ek servisler.
- X.25
  - ITU-T (eski adıyla CCITT) tarafından 1970'lerde tasarlanmış, kamuya açık paket anahtarlamalı ağlar için bağlantı yönelimli bir arayüz protokolüdür.
  - Üç katman: fiziksel (X.21), çerçeve (HDLC tabanlı) ve paket katmanı. OSI'nin ilk üç katmanına karşılık gelir.
  - Sanal devre hizmetleri: sanal çağrı (virtual call) ve kalıcı sanal devre (PVC).
- Frame Relay
  - 1990'ların başında X.25'in eksiklerini gidermek için geliştirilmiş, sanal devre tabanlı bir WAN teknolojisidir.
  - Yalnız fiziksel ve veri bağı katmanında çalışır, hata tespiti yapar ama hata ya da akış kontrolü yapmaz.
  - Router (DTE), erişim hattı (access link), Frame Relay anahtarı, LMI, DLCI ve sanal devreler (PVC, SVC) temel kavramlardır.
- Kablo TV (CATV, Community Antenna Television)
  - Yayın kalitesinin kötü olduğu yerlere kablo üzerinden yüksek kaliteli televizyon yayını taşımak için doğmuştur.
  - Yapı: televizyon kanalı, uydu, headend (ana dağıtım birimi), contribution network, distribution network (core, access, home media) ve evdeki cihazlar.
  - Kablo elemanları: trunk amplifier, line extender, splitter, tap, drop cable, hibrit fiber-koaksiyel (HFC).
- ADSL (Asymmetric Digital Subscriber Line)
  - DSL ailesinin (ADSL, HDSL, VDSL, SDSL) asimetrik üyesidir: indirme hızı yükleme hızından büyüktür.
  - Telefon hattının 4 kHz'in üstündeki bant genişliğini kullanır. Modülasyon olarak CAP ve DMT vardır.
  - DMT kanal planı, gürültünün etkisi, DSLAM, ADSL Lite ve ADSL2/2+ anlatıldı.
- ATM (Asynchronous Transfer Mode, eş zamansız aktarım modu)
  - Veriyi 53 baytlık sabit boyutlu hücrelere bölüp hızlı ileten, bağlantı yönelimli bir tekniktir. Özellikle ses ve video için tasarlanmıştır.
  - Hücre başlığı alanları (GFC, VPI, VCI, PTI, CLP, HEC), UNI ve NNI arayüzleri, sanal yol ve sanal kanal, anahtarlama ve ATM referans modeli anlatıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunulan bütün teknolojiler dersin içeriğidir.
  - Hoca, diğer grupların sunumlarının da dikkatle dinlenmesini istedi. Bir grubun anlatamadığı kısımlar da (örneğin GSM'in eksik kalan bölümleri) konu kapsamında sayılır.
- Teknolojiler birbirine bağlı bir gelişim çizgisi oluşturur.
  - X.25'in eksikleri Frame Relay'i, sanal devre fikri Frame Relay ve ATM'i, sayısal hat ihtiyacı ISDN ve DSL'i doğurmuştur. Her teknoloji hangi problemi çözdüğüyle birlikte öğrenilmelidir.

## Kısa Tekrar Notları

- WiMAX = IEEE 802.16; sabit 802.16d, mobil 802.16e; fiziksel katmanda OFDM, çoklu erişimde OFDMA; bağlantı yönelimli.
- WiMAX - Wi-Fi: Wi-Fi daha hızlı ama ~100 m menzilli; WiMAX ~20 km'ye kadar hizmet verir ve QoS yönetimi daha iyidir.
- GSM tanımlayıcıları: IMSI = MCC (3 hane) + MNC (2 hane) + MSIN (en çok 10 hane) (ekrandan, 00:25:00). Örnek: MCC 234 (Birleşik Krallık), MNC 15 (Vodafone).
- GSM hizmetleri: bearer (300-9600 bit/s veri, 13 kbit/s ses), tele (acil çağrı, SMS, faks), supplementary (çağrı bekletme, yönlendirme, konferans).
- TDMA: her mobil istasyona yalnız bir zaman dilimi süresince frekans verilir; verici ve alıcı arasında çerçeve senkronizasyonu gerekir (ekrandan, 00:30:00).
- ISDN BRI: 2 × 64 + 16 = 144 kbit/s; PRI (23B): 23 × 64 + 64 = 1536 kbit/s, + 8 kbit/s = 1.544 Mbit/s.
- B-ISDN: 2 Mbit/s - 1 Gbit/s, ATM ile çalışır; 1.544 Mbit/s'ten hızlı bağlantı geniş bant sayılır (ekrandan, 00:40:00).
- ISDN hizmetleri: bearer (OSI 1-3), tele (OSI 4-7), supplementary.
- X.25: DTE, DCE, PSE; çerçeve: Flag | Address | Control | Data | FCS | Flag (ekrandan, 00:50:00); 4096 mantıksal kanal = 16 grup × 256 kanal.
- Frame Relay: hata tespiti var, hata/akış kontrolü yok; bozuk çerçeve atılır; non-broadcast multi-access; DLCI genelde 10 bit.
- CATV: headend sistemin beynidir; HFC'de fiber omurga, eve yakın kısımda koaksiyel kablo.
- ADSL DMT: ~1 MHz bant, 256 kanal × 4 kHz; kanal 0 ses, 1-5 boş, 6-30 upstream, 31-255 downstream.
- ATM hücresi: 53 bayt = 5 bayt başlık + 48 bayt yük; yaygın hızlar 155 ve 622 Mbit/s.
- ATM anahtarlama: çıkış kanalı, giriş portu numarası ile hücrenin VPI ve VCI değerlerine göre seçilir (ekrandan, 01:45:00).

## Detaylı Açıklamalar

### WiMAX

WiMAX, ev internetinde kullanılan xDSL'e kablosuz bir alternatif olarak tasarlanmıştır. Amaç, evdeki interneti araçtayken de kullanabilmektir. Bir verici anten uzun bir direğin ucuna yerleştirilir, kullanıcılar küçük alıcılarla bu sinyali alır. Standart fiziksel katman ile veri bağı katmanını tanımlar. Mesh modu da tanımlanmış ama ekonomik nedenlerle uygulamaya geçmemiştir.

Sabit WiMAX (802.16d), omurga şebeke olarak kullanılmasının yanında bakır kablonun olmadığı ya da kablo döşemenin ekonomik olmadığı yerlerde ses ve geniş bant hizmeti verir. DSL ve kablo modemle rekabet eder. Mobil WiMAX (802.16e), 802.16d'nin özelliklerine taşınabilirlik ve tam mobiliteyi ekler (ekrandan, 00:15:00). Yürürken ya da telefonla erişime olanak verir.

Avantajlar: kablo döşeme gerektirmediği için maliyet ve zaman tasarrufu, yüksek bant genişliği, kullanıcıya göre dinamik bant genişliği ayırma (aynı anda bir okula, hastaneye, iş yerine ve eve hizmet), noktadan noktaya ve noktadan çok noktaya mimari desteği, OFDM ile çok yollu yayılıma dayanıklılık, OFDMA ile binlerce kullanıcıyı ağa alabilme, VLAN desteği ve baz istasyonu ile kullanıcı arasında anahtar tabanlı doğrulama. <!-- BELİRSİZ: güvenlik protokolünün adı altyazıda "A'yı kullanıyor" diye bozulmuş; slaytta görülmedi. -->

Dezavantajlar: çok sayıda kullanıcı aynı anda bağlanınca kalite ve hız düşer. İstasyona yakın kullanıcı ile uzaktaki kullanıcı aynı hızı alamaz (sunumda biri 1 Mbit/s, diğeri 70 Mbit/s örneği verildi). Fiber kadar hızlı değildir. Yağmur, fırtına, mikrodalga fırın ve telsiz telefonlar bağlantıyı etkiler. İstasyonun enerji tüketimi yüksektir. Aynı ortamda birden fazla kablosuz ağ parazit yaratabilir.

Karşılaştırma tablolarında hız arttıkça mobilitenin ve menzilin azaldığı görüldü. WiMAX bu eksende ortadadır. Menzil olarak GSM ~30 km, WiMAX ~20 km, Wi-Fi ~100 m verildi. Kanal başına kullanıcı sayısında WiMAX çok sayıda, GSM 2-8, Wi-Fi 1 kullanıcı olarak gösterildi.

### GSM

GSM'de her ekipmanın ve her kullanıcının benzersiz bir tanımlayıcısı vardır (kimlik numarasına benzetildi):

- SIM: ekipman hareketliliği ile abone hareketliliğini birbirinden ayırır.
- IMEI: cihazın uluslararası benzersiz kimliğidir. Üretici verir, operatör kaydeder. Hiyerarşik ve dört bölümlüdür. İlk bölüm GSM Association'a başvurularak alınır, sondaki yedek (spare) bölüm isteğe bağlıdır.
- IMSI: hücresel ağdaki her kullanıcıyı tanımlar. MCC (3 hane, uluslararası standart), MNC (2 hane, ülke içinde ağı tanımlar) ve MSIN'den (en çok 10 hane) oluşur (ekrandan, 00:25:00).
- MSISDN: operatörün aboneye verdiği numaradır, yani telefon numarası. Ülke kodu (Türkiye için 90), ulusal hedef kodu ve abone numarasından oluşur.
- MSRN: geçici, konuma bağlı numaradır. VLR kendi alanındaki mobil istasyona atar. Yapısı MSISDN ile aynıdır.
- LAI (Location Area Identity): hiyerarşik ve uluslararası benzersizdir. Üç bölümlüdür, konum alanı kodu ikili sayıdır.

Radyo kanalı için ideal (boş uzay) koşulda alınan güç, iletilen güç, iki antenin kazancı ve dalga boyunun karesiyle doğru, $(4\pi d)^2$ ile ters orantılı verildi: $P_R = P_T\,G_T\,G_R\left(\frac{\lambda}{4\pi d}\right)^2$. Şehir içinde binalar, ağaçlar ve yansıtıcı yüzeyler devreye girer. Bu etkiler bir kanal kazancında toplanır: mesafeye bağlı kazanç, gölgeleme (shadowing) kazancı ve çok yollu sönümleme (multipath fading) kazancı. <!-- BELİRSİZ: formül slaytta görülmedi; altyazıdaki sözlü anlatımdan Friis biçiminde yazıldı. -->

Çoklu erişimde en çok kullanılan iki yöntem anlatıldı. FDMA'da kullanıcılara aralarında koruma bantları olan farklı frekanslarda eş zamanlı hizmet verilir. Her kullanıcı için ayrı frekans birimi gerektiği için baz istasyonunda donanım yükü büyüktür. TDMA'da her mobil istasyona yalnız bir zaman dilimi boyunca frekans verilir. Bu, verici ile alıcı arasında çerçeve senkronizasyonu gerektirir. Çoğu durumda bütün bant tek istasyona verilmez; bant alt bantlara bölünür ve her alt bantta TDMA uygulanır (ekrandan, 00:30:00).

### ISDN

BRI'da iki B kanalı (her biri 64 kbit/s) ve bir D kanalı (16 kbit/s) vardır. B kanalları bağımsız kullanılabilir (biri TCP/IP, diğeri faks) ya da birleştirilip 128 kbit/s elde edilir. Toplam 144 kbit/s'tir; sistemin kendi işleyişi için 48 kbit/s daha gerekir. Ev ve küçük işletmeler içindir. PRI'da ülkeye göre 23 ya da 30 B kanalı ve 64 kbit/s'lik bir D kanalı vardır. 23B için 1.536 Mbit/s, ek 8 kbit/s ile 1.544 Mbit/s bulunur. Dar bant ISDN 64 kbit/s devre anahtarlamayla ses taşır. Geniş bant ISDN 2 Mbit/s-1 Gbit/s hızındadır, ATM ile çalışır ve genelde fiber kullanır (ekrandan, 00:40:00).

ISDN hizmetleri: taşıyıcı servisler veriyi değiştirmeden iletir (OSI 1-3; devre, paket, çerçeve ya da hücre anahtarlamalı ağlarla). Tele servislerde ağ verinin içeriğini işleyebilir (OSI 4-7; telefon, teletext, telefaks, videotext, teleks, telekonferans). Ek servisler (ödemeli arama, çağrı bekletme, mesaj işleme) bu ikisini tamamlar. ISDN ilkeleri ITU standartlarına dayanır; yeni hizmetler 64 kbit/s anahtarlamalı sayısal bağlantılarla uyumlu olacak şekilde tasarlanır; katmanlı protokol yapısı kullanılır. Avantajları sayısal hizmet sayesinde az hata, hızlı bağlantı ve yüksek bant genişliğidir. Dezavantajı özel sayısal hizmet gerektirmesi ve maliyetidir.

### X.25

X.25 ağı kullanıcı ekipmanlarının bağlandığı düğümlerden oluşur. DTE (Data Terminal Equipment) kullanıcı ucudur, DCE (Data Circuit-terminating Equipment) taşıyıcı tarafıdır, PSE (packet switching equipment) paketlerin yönlendirilmesini düzenler. X.25, IPv4'ten de eski ilk paket anahtarlamalı protokollerdendir. 1980'lerin ortasına kadar yaygın kullanıldı, sonra yerini IP'ye bıraktı.

Fiziksel katmanda DTE ile DCE arasındaki bağlantı için genelde X.21 kullanılır. Çerçeve katmanı verinin çerçeveler halinde güvenilir iletiminden, hata ve akış kontrolünden sorumludur ve HDLC tabanlıdır (ekrandan, 00:50:00). Çerçeve: 8 bitlik flag, adres, kontrol, veri, hata tespiti için FCS ve kapanış flag'i. Paket katmanı DTE'ler arasındaki uçtan uca iletişimi, sanal devrelerle adreslemeyi, bağlantının kurulup koparılmasını ve tek fiziksel bağlantı üzerinde birden fazla mantıksal arayüzü yönetir.

Sanal çağrı, çağrı kurma ve temizleme prosedürüyle ihtiyaç olduğunda dinamik kurulur. Kalıcı sanal devrede kurma ve temizleme gerekmez, uçlar arasında sürekli özel bağlantı gibi davranır.

X.25'in karakteristikleri: tek fiziksel hat üzerinde 4096 mantıksal kanal (16 grup × 256); farklı hızlar arasında dönüşüm (1200 ve 2400 bit/s ile gelen veriler ara bellekte bekletilip 9600 bit/s'lik alıcıya iletilir); iletim prosedürü dönüşümü (temel prosedürlü bir cihazdan gelen veri ağ içinde standart X.25 prosedürüne, alıcıda yine temel prosedüre çevrilir) (ekrandan, 00:55:00).

### Frame Relay

X.25'in eksikleri: 64 kbit/s veri hızı, 1970'lerin hatalı ortamı için tasarlanmış yoğun hata ve akış kontrolü ve kendi ağ katmanı yüzünden IP gibi ağ katmanlı sistemlerle çalışırken ek yük. Kiralık T1/T3 hatlarında ise her bağlantı için ayrı hat gerekir ve sabit hız patlamalı (bursty) veriye uymaz. Frame Relay yüksek hızlıdır, patlamalı veriye izin verir, ucuzdur, yalnız fiziksel ve veri bağı katmanında çalışır. Hata tespit eder ama yeniden iletim yapmaz; bozuk çerçeveyi atar.

Router'lar DTE'dir ve erişim hattıyla servis sağlayıcının Frame Relay bulutundaki anahtarlara bağlanır. Router ile anahtar arasındaki LMI üzerinden router diğer router'ların adreslerini ve canlı olup olmadıklarını öğrenir, ağdaki yoğunluğu sorgular. Paket Frame Relay çerçevesine sarılır: başta ve sonda flag, başlıkta DLCI ve tıkanıklık bilgileri, sonda FCS. DLCI genelde 10 bittir. Ağ non-broadcast multi-access yapıdadır ve kolay ölçeklenir (ekrandan, 01:05:00). Sanal devreler PVC (veri olsun olmasın açık kalır, maliyeti yüksektir) ve SVC (ihtiyaçta kurulur, iletişim bitince kapanır) olarak ikiye ayrılır.

### Kablo TV

Yayın kalitesinin 15-40 mil uzaklıktaki bölgelerde kötü olması kablo TV'yi doğurdu. İlk CATV 1940'ların başında ABD'de kuruldu (ekrandan, 01:10:00). Bir televizyon satıcısı tepeye büyük bir anten koyup sinyali kabloyla evlere dağıtmıştır. Bugün kanal yayını uyduya, uydudan çoklu sistem operatörlerinin headend'ine, oradan kullanıcıya ya da küçük operatörlere gider.

Headend sinyali alır, güçlendirir, kodlar, modüle/demodüle eder ve yetkisiz erişime karşı yeniden kodlayıp dağıtır; sistemin beynidir. Contribution network, içerik kaynaklarını headend'e bağlar. Distribution network core (mahallelere), access (evlere) ve home media (evdeki cihazlar) kısımlarından oluşur. Önce fiber, sonra access node üzerinden koaksiyel kablo kullanılır. Dağıtım kutuları internet, RF splitter/amplifier'lar TV sinyali taşır (ekrandan, 01:15:00). Trunk amplifier koaksiyelde zayıflayan sinyali güçlendirir, line extender büyük mahallelerde aynı işi yapar, splitter sinyali böler, tap binadaki her kullanıcıya giriş sağlar, drop cable son kullanıcıya ulaşan kablodur. HFC hem fiber hem koaksiyel içerir ve TV ile internet birlikte taşınabilir.

### ADSL

DSL, geleneksel modemlerin hız sınırına ulaşmasıyla geliştirildi. Modemli yapıda sayısal veri analoğa, sonra tekrar sayısala çevrilir ve bu darboğaz yaratır. DSL veriyi çevirmeden sayısal taşır. Mevcut telefon altyapısını kullanır, simetrik ve asimetrik iletimi destekler. ADSL'de indirme bandı yükleme bandından geniştir (örnek: 1024/256 kbit/s) (ekrandan, 01:25:00). Çevirmeli modemler 4 kHz'lik ses bandını kullanırken ADSL üstündeki bandı da kullanır. Hız mesafe, kablo tipi ve kalınlığına bağlıdır.

DMT, QAM ile FDM'i birleştirir. ~1 MHz bant 256 adet 4 kHz'lik kanala bölünür. Kanal 0 ses, kanal 1-5 koruma boşluğu, kanal 6-30 upstream (24 veri + 1 kontrol, ~1.44 Mbit/s; gürültüyle 500 kbit/s altına inebilir), kanal 31-255 downstream (~13.4 Mbit/s; gürültüyle 8 Mbit/s altına inebilir) içindir. SNR 6 dB'ye kadar çok kötü, 6-10 dB arası sorunlu bağlantı verir; üstünde düzelir. Sistem her kanala kaç bit yükleneceğini gürültüye göre ayarlar.

Abone tarafında splitter alçak geçiren süzgeçle sesi, yüksek geçiren süzgeçle veriyi ayırır. Telefon şirketi tarafında DSLAM, ADSL modeme benzer işi görür; veriyi paketleyip internete (ISP sunucusuna) gönderir (ekrandan, 01:30:00). ADSL Lite, splitter kurulumu ve yeni kablolama maliyetini kaldırır; modem doğrudan telefon prizine takılır, ayırma sağlayıcı tarafında yapılır. ADSL2 ve ADSL2+ daha yüksek indirme hızı sağlar. Sunumda ADSL2'nin bir ekiyle upstream bandının üst sınırının 138 kHz'den 276 kHz'e çıkarıldığı ve ~3 Mbit/s upstream elde edildiği söylendi. <!-- BELİRSİZ: ekin adı altyazıda "AGG" diye bozuk; büyük olasılıkla Annex M. -->

### ATM

ATM veriyi 53 baytlık hücrelere böler (ekrandan, 01:35:00). Bağlantı yönelimlidir: bir taraf kurulum paketi gönderir, ATM anahtarları sanal devreyi kurar, sonra hücreler aynı yolu sırayla izler. Yüksek hız nedeniyle hata kontrolü en azdadır ve kullanıcıya bırakılmıştır. Değişken bit hızlarını destekler. Hücre 5 bayt başlık ve 48 bayt yükten oluşur. 48 bayt bir uzlaşmadır: yük büyürse paketleme gecikmesi artar, küçülürse başlık oranı artar. Bir taraf 32, diğer taraf 64 bayt istemiş, ortası seçilmiştir.

ATM ağı anahtarlar ve uç sistemlerden oluşur. Anahtar ile uç sistem arasındaki arayüz UNI, iki anahtar arasındaki NNI'dır; özel ve kamu ağları için ayrı türleri vardır. Başlık alanları: GFC (yerel akış kontrolü, genelde 0; NNI'da yoktur), VPI (sanal yol tanımlayıcı), VCI (sanal kanal tanımlayıcı), PTI (kullanıcı verisi 0, kontrol 1), CLP (tıkanıklıkta atılma önceliği; CLP 0 daha önceliklidir) ve HEC (başlığın ilk 4 baytı üzerinden CRC ile hata kontrolü). Sanal yol, sanal kanalların bir demetidir; VPI/VCI değerleri yereldir ve her anahtarda değişir. Anahtar, çıkış kanalını giriş portu ile hücrenin VPI ve VCI değerlerine göre seçer (ekrandan, 01:45:00).

ATM referans modeli OSI'nin alt iki katmanına karşılık gelir. Kontrol düzlemi sinyalleşmeden, kullanıcı düzlemi veri aktarımından, yönetim düzlemi (katman yönetimi ve düzlem yönetimi) koordinasyondan sorumludur. AAL veriyi 48 baytlık yüklere böler, ATM katmanı VPI/VCI ile hücreleri tek fiziksel bağlantıda çoğullar, fiziksel katman hücreleri bit akışına çevirir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
