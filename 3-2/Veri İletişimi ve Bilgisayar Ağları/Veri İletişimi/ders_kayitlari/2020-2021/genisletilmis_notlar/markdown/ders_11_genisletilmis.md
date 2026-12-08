# Ders 11 Genişletilmiş Notu: Geniş Alan ve Erişim Teknolojileri Sunumları: WiMAX, GSM, ISDN, X.25, Frame Relay, Kablo TV, ADSL ve ATM

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. WiMAX
- 3. GSM
- 4. ISDN
- 5. X.25
- 6. Frame Relay
- 7. Kablo TV (CATV)
- 8. ADSL
- 9. ATM
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu derste konuları öğrenci grupları anlattı. Her konu için birkaç grup hazırlık yapmıştı; anlatacak grup rastgele seçildi ya da gönüllü grup anlattı. Konular sırasıyla WiMAX, GSM, ISDN, X.25, Frame Relay, Kablo TV, ADSL ve ATM oldu. Hepsi geniş alan ağı (WAN) ve erişim teknolojileridir: bir kullanıcıyı ya da bir kurumu uzak bir ağa bağlamanın farklı yollarıdır. Bir kısmı kablosuzdur (WiMAX, GSM), bir kısmı telefon hattını kullanır (ISDN, ADSL), bir kısmı paket ya da hücre anahtarlamalı veri ağlarıdır (X.25, Frame Relay, ATM), biri de televizyon dağıtım altyapısıdır (CATV).

> **Hocanın vurgusu:** Sunulan bütün konular dersin içeriğidir. Diğer grupların anlattıkları da dikkatle dinlenmeli; bir grubun anlatamadığı kısımlar da konu kapsamındadır.

## 2. WiMAX

### 2.1 Tanım ve amaç

WiMAX (Worldwide Interoperability for Microwave Access), metropol alan ağı gibi geniş alanlar için geliştirilmiş kablosuz erişim teknolojilerinin en yaygınıdır (ekrandan, 00:10:00). Bir IEEE standardıdır ve teknik adı 802.16'dır.

Sistemin işleyişi basittir: uzun bir direğin ucuna bir verici anten yerleştirilir, kullanıcılar küçük alıcılarla bu sinyali alır. Evlerde kullandığımız xDSL teknolojileri (örneğin ADSL) bakır ya da fiber kablo üzerinden internet erişimi sağlar. WiMAX ise çok geniş bir alanda internet erişimi sağlamayı hedefler ve xDSL'e kablosuz bir alternatif olarak tasarlanmıştır. Sunumdaki benzetmeyle: evde internete nasıl rahatça bağlanıyorsak, arabaya bindiğimizde de aynı interneti kullanabilmek isteriz.

WiMAX standardında iki katman tanımlanır: fiziksel katman ve veri bağı (MAC) katmanı. Mesh modu da tanımlanmıştır, ama ekonomik nedenlerle hiç uygulamaya geçmemiştir. WiMAX bağlantı yönelimli (connection oriented) bir protokoldür; iletişimden önce bağlantı kurulur.

Başlangıçta 15 km çapında bir alanda etkili olması beklenmiş, standartlaştırılınca 4-5 km'lik alanlara sabitlenmiştir. Karşılaştırma için Wi-Fi 30-100 m mesafede erişim sağlar.

### 2.2 Sabit ve mobil WiMAX

WiMAX mimarisi iki model üzerine kuruludur: sabit (fixed) WiMAX ve taşınabilir (mobile) WiMAX. İkisinin ortak özelliği çok yollu yayılıma (multipath) dayanıklılıktır. Bunu sağlayan hava arayüzleridir:

- Dik frekans bölmeli çoğullama (OFDM): tek bir zaman aralığında yalnız bir kullanıcıya izin verir.
- Dik frekans bölmeli çoklu erişim (OFDMA): aynı zaman aralığında, daha düşük veri hızıyla, farklı kullanıcılara hizmet verir.

İki tip ortak spektrum bantlarında çalışır: 2.3, 2.5 ve 3.4-3.8 civarı. Mobil WiMAX'in farkı 3.3'te de çalışabilmesidir. <!-- BELİRSİZ: altyazıda "2.3, 2.5, 3.4 ve 3.8 bantlarında" deniyor; birim (GHz) ve aralık slaytta görülmedi. -->

Slayttaki tanımlar (ekrandan, 00:15:00):

- Sabit WiMAX (802.16d): omurga şebeke olarak kullanılmasının yanı sıra, bakır kablonun olmadığı ya da kablo döşemenin ekonomik olmadığı yerlerde ses ve geniş bant hizmeti vermek veya DSL ve kablo modem gibi geniş bant teknolojileriyle rekabet etmek için geliştirilmiş, sabit ve göçebe uygulamaları destekleyen kablosuz geniş bant standardıdır.
- Mobil WiMAX (802.16e): ses ve geniş bant hizmeti vermek amacıyla, 802.16d'nin temel özellikleri arasında olmayan taşınabilirliği ve tam mobiliteyi amaçlayan mobil kablosuz geniş bant standardıdır.

Mobil WiMAX diğer bütün özelliklerini sabit WiMAX'ten alır; farkı yürürken, örneğin telefonla, erişimi mümkün kılmasıdır. Sunumda mobil WiMAX'in sonraki birçok revizyonun temelini oluşturduğu da söylendi.

### 2.3 Avantajlar

- Kablosuz olduğu için kablo döşeme gerekmez; bu maliyet ve zamandan büyük tasarruf sağlar.
- Yüksek bant genişliği sunar (sunumda 70 Mbit/s civarı bir değer söylendi).
- Kullanıcıya göre bant genişliğini dinamik ayarlar. Aynı anda bir okula, hastaneye, iş yerine ve eve; aynı anda ses, video görüşmesi ve veri trafiğine hizmet verebilir.
- Esnek mimari: noktadan noktaya (point-to-point) ve noktadan çok noktaya (point-to-multipoint) yapıları destekler.
- Fiziksel katmanda OFDM kullanır. Sunumda bunun dalga girişimini engellediği, yani dalgaların üst üste binip birbirini yok etme ihtimalini ortadan kaldırdığı anlatıldı.
- Çoklu erişimde OFDMA kullanır. Kullanıcı başına düşen hız düşse de ağın kapasitesi çok artar; binlerce kullanıcı bağlanabilir.
- Güvenlik: VLAN desteği vardır; baz istasyonu ile kullanıcı arasında bir anahtar oluşturularak ikinci bir doğrulama aşaması sağlanır. <!-- BELİRSİZ: kullanılan güvenlik protokolünün adı altyazıda "A'yı kullanıyor" diye bozulmuş; slaytta görülmedi. -->
- Kablolu ağlara göre maliyeti düşüktür; sunumda kurulumun yaklaşık 20 bin dolara yapılabildiği söylendi.

> **Ek bilgi (derste anlatılmadı):** OFDM'in asıl kazancı, veriyi birbirine dik çok sayıda dar alt taşıyıcıya bölerek her alt taşıyıcıdaki sembol süresini uzatmasıdır. Böylece çok yollu yayılımın yarattığı semboller arası girişim (ISI) azalır. Bu yüzden "girişimi tamamen yok eder" demek yerine "çok yollu yayılıma dayanıklıdır" demek daha doğrudur.

### 2.4 Dezavantajlar

- Binlerce kullanıcı desteklenir ama hepsi aynı anda yüklenince bağlantı kalitesi ve veri hızı çok düşer.
- İstasyonun dibindeki kullanıcı ile uzaktaki kullanıcı aynı hızı alamaz. Sunumda 40 km uzaktaki kullanıcının 1 Mbit/s, yakındakinin 70 Mbit/s alabildiği örneği verildi.
- Kablolu ağlara, özellikle fibere göre yavaştır.
- Çevre koşullarından etkilenir: yağmurlu ve fırtınalı hava, evdeki mikrodalga fırınlar ve telsiz telefonlar bağlantı kalitesini düşürebilir.
- Bir WiMAX istasyonunu ayakta tutmak çok enerji ister.
- WiMAX'in olduğu bir ortamda birden fazla kablosuz ağ kullanılırsa parazit oluşup paketler bozulabilir.

### 2.5 Diğer teknolojilerle karşılaştırma

WiMAX ile Wi-Fi karşılaştırıldığında, veri hızı sütununa göre Wi-Fi daha hızlıdır. Buna karşılık WiMAX'in servis kalitesi yönetimi (QoS management) daha iyidir; bu yüzden daha güvenilir bir iletişim sunar. Menzilde Wi-Fi yaklaşık 100 m'de etkiliyken WiMAX 20 km'ye kadar hizmet verebilir.

Genel karşılaştırma tablosunda hız arttıkça mobilitenin (menzilin) azaldığı görüldü. WiMAX bu eksende orta bir noktadadır; mobilitesi yüksektir, ama ondan daha hızlı teknolojiler de vardır. Uçta GSM yer alır. Ayrıntılı tabloda menzil GSM için 30 km'ye kadar, WiMAX için 20 km, Wi-Fi için yaklaşık 100 m'dir. Kanal başına kullanıcı sayısında WiMAX çok sayıda kullanıcıya aynı anda hizmet verirken GSM'de bu sayı 2-8, Wi-Fi'de 1'dir.

## 3. GSM

### 3.1 Tarihçe ve yapı

GSM (Global System for Mobile Communication), günümüz mobil iletişim sistemlerinin en yaygınlarından biridir. 1980'lerin başında Avrupa ülkelerinde birbirinden farklı ve uyumsuz sistemler vardı. Avrupa Birliği fikrinin yaygınlaşmasıyla kullanışlı ve birbiriyle uyumlu bir sistem gerektiği ortaya kondu ve GSM doğdu. Sunumdaki tabloya göre 2017 itibarıyla yaklaşık 5 milyar GSM kullanıcısı vardı.

GSM ağı üç başlıkta incelenir: radyo, çekirdek (core) ve yönetim (management). Bu alt sistemler birbiriyle senkron çalışır ve GSM'in ana yapısını oluşturur.

GSM ağları hiyerarşiktir. Ağ, her biri bir MSC'ye (Mobile Switching Center) atanmış yönetim bölgelerinden oluşur. Her yönetim bölgesi de konum bölgeleri (location area) içerir.

### 3.2 Adresleme ve tanımlayıcılar

GSM kullanıcı ile donanım arasında açık bir ayrım yapar. Her ekipmanın ve her kullanıcının benzersiz bir tanımlayıcısı vardır; sunumda bu, kimlik numarasına benzetildi.

- **SIM:** ekipman hareketliliği ile abone hareketliliğini birbirinden ayırmayı sağlar. Normal SIM'in yanında daha küçük nano SIM ve yeni çıkan e-SIM biçimleri vardır.
- **IMEI:** cihazın uluslararası benzersiz kimliğidir. Ekipman üreticisi tarafından verilir, ağ operatörü tarafından kaydedilir. Hiyerarşik bir adrestir ve dört bölümden oluşur. İlk bölüm, uluslararası bir kuruluş olan GSM Association'a başvurularak alınır. Sondaki yedek (spare) bölüm isteğe bağlıdır.
- **IMSI:** hücresel ağdaki her kullanıcıyı benzersiz tanımlayan sayıdır. Her kayıtlı kullanıcının SIM'inde, geçerli bir IMEI ile birlikte saklanır. Bölümleri (ekrandan, 00:25:00):
  - MCC (Mobile Country Code): 3 hane, uluslararası standarttır.
  - MNC (Mobile Network Code): 2 hane, ülke içinde mobil ağı tanımlar.
  - MSIN (Mobile Subscriber Identification Number): en çok 10 hane, abonenin ağ içindeki numarasıdır.
- **MSISDN:** operatörün aboneyi tanımlamak ve doğrulamak için atadığı numaradır; telefon numarası olarak düşünülebilir. Üç bölümlüdür: ülke kodu (Türkiye için 90), ulusal hedef kodu (sunumda bir Türk operatörü için 530 örneği verildi) ve abone numarası.
- **MSRN:** geçici ve konuma bağlı bir telefon numarası gibidir. Yerel olarak sorumlu VLR, kendi alanındaki mobil istasyona bu numarayı verir. Yapısı MSISDN ile aynıdır.
- **LAI (Location Area Identity):** hiyerarşik ve uluslararası benzersizdir. Uluslararası standart bir kısım ile operatöre bağlı bir kısımdan oluşur. Üç bölümlüdür; konum alanı kodu kısmı ondalık değil ikili sayılardan oluşur.

IMSI örneği slayttaki şekilden (ekrandan, 00:25:00):

```text
2 3 4 | 1 5 | 0 8 2 9 4 3 5 1 0 9
 MCC   MNC   MSIN
Ülke kodu 234: Birleşik Krallık
Operatör kodu 15: Vodafone
SIM ID (MCC + MNC): 23415
```

### 3.3 GSM hizmetleri

GSM hizmetleri üç kategoriye ayrılır:

- **Taşıyıcı (bearer) servisler:** farklı ağ arayüzleri arasında bilgi aktarımını ve kullanıcıya gerekli kapasiteyi sağlar. Devre ya da paket anahtarlamalı olarak 300-9600 bit/s veri, ses için 13 kbit/s hız sağlar.
- **Tele servisler:** PLMN (public land mobile network) dışındaki ağ arayüzleriyle daha karmaşık hizmetler sağlar. Örneğin PLMN içindeki bir aboneyi bir sunucuya ya da faksa bağlar. Üç haneli acil numaralar için altyapı sağlar. 160 karaktere kadar SMS ve kodlanmış mesaj iletimini destekler.
- **Ek (supplementary) servisler:** çağrı bekletme, çağrı yönlendirme, yurt dışında hattın sınırlandırılması, ücretlendirme bilgisi ve konferans görüşmesi gibi hizmetler.

> **Ders sonrası not:** Sunumda SMS için "160 byte'a kadar" dendi; doğrusu büyük olasılıkla 160 karakterdir (7 bitlik alfabeyle 140 bayt).

### 3.4 Mobil radyo kanalının karakteristiği

İdeal koşullarda, yani boş uzayda (örneğin yerden bir uyduya gönderilen sinyal için), alınan sinyal gücü şöyle verildi: alınan güç, iletilen güç ile iki antenin kazancının ve dalga boyunun karesinin çarpımıyla doğru, $4\pi$ ile mesafenin çarpımının karesiyle ters orantılıdır:

$$P_R = P_T \, G_T \, G_R \left(\frac{\lambda}{4\pi d}\right)^2$$

<!-- BELİRSİZ: formül slaytta görülmedi; sözlü anlatımdaki "dalga boyu ... dört pi ... mesafenin karesi" ifadesinden Friis biçiminde yazıldı. -->

Burada anten kazançları, her yöne eşit ışıma yapan izotropik antene göre tanımlanır.

> **Ders sonrası not:** Sunumda kazançların "desibel cinsinden" olduğu söylendi. Yukarıdaki çarpımsal formülde kazançlar doğrusal (oran) olarak kullanılır; desibel kullanılırsa terimler büyük olasılıkla çarpılmaz, toplanır.

Şehir içinde binalar, ağaçlar ve yansıtıcı yüzeyler başka etkiler yaratır. Bunlar tek bir kanal kazancı katsayısında toplanır. Katsayının üç bileşeni vardır:

- Mesafeye bağlı kazanç (distance dependent gain).
- Gölgeleme kazancı (shadowing gain): engellerin yol açtığı, sinyalin yavaş dalgalanmasını gösterir.
- Çok yollu sönümleme kazancı (multipath fading gain): yansımalar yüzünden antene farklı zamanlarda ve farklı açılardan gelen sinyallerin etkisini gösterir.

### 3.5 Çoklu erişim: FDMA ve TDMA

Çoğullama (multiplexing) GSM'de çoklu erişim olarak uygulanır. Dört kadar yöntem vardır; en çok kullanılan ikisi anlatıldı.

**FDMA (frekans bölmeli çoklu erişim):** kullanıcılara farklı frekanslarda, eş zamanlı hizmet verilir; frekanslar arasında koruma bantları bırakılır. Baz istasyonunda her kullanıcı için ayrı bir frekans birimi gerektiğinden istasyona çok yük biner. Donanım basit olsa da çok miktarda donanım gerekir.

**TDMA (zaman bölmeli çoklu erişim):** sayısal mobil radyo sistemlerinde kullanılır. Mobil istasyonlara döngüsel olarak, yalnız bir zaman dilimi süresince özel kullanım için bir frekans verilir. Bu, verici ile alıcı arasında çerçeve senkronizasyonu gerektirir. Çoğu durumda bir zaman diliminde bütün sistem bant genişliği tek istasyona verilmez; sistem frekans aralığı alt bantlara bölünür ve her alt bantta TDMA uygulanır (ekrandan, 00:30:00). Slayttaki şekilde dört zaman dilimi (time slot 1-4) ve "iletim aralığı N·T saniye" gösterildi.

GSM sunumunun bundan sonraki bölümleri derste anlatılamadı.

## 4. ISDN

### 4.1 Motivasyon ve tanım

Eskiden bir ev bilgisayarını internet servis sağlayıcısına bağlamak için modem (modülatör-demodülatör) gerekiyordu. Yol boyunca sayısal sinyaller analoğa, sonra tekrar sayısala dönüştürülüyordu. "Bir uçtaki sayısal bilgi, bu dönüşümler olmadan, aynı biçimde diğer uca ulaşsa ne olur?" sorusu ISDN'in gelişmesine yol açan temel fikirlerden biriydi.

ISDN (Integrated Services Digital Network, bütünleştirilmiş sayısal hizmetler ağı), verinin sayısal bir ortamda aynı ağ üzerinden iletilmesini sağlayan haberleşme ağıdır. Analog hatlardan farklı olarak sayısal ve temiz bir ses kanalı sağlar ve aynı anda veri iletimine de olanak verir. Veri, ses ve görüntü aynı ağdan iletilir.

### 4.2 ISDN arayüzleri

Arayüzler dört grupta incelendi: BRI, PRI, dar bant ISDN ve geniş bant ISDN.

**BRI (Basic Rate Interface):** iki veri taşıma kanalı (B kanalı) ve bir sinyal kanalı (D kanalı) içerir. B kanalı en çok 64 kbit/s, D kanalı en çok 16 kbit/s hızdadır. B kanalları bağımsız kullanılabilir; örneğin biri TCP/IP bağlantısı için, diğeri faks için. İstenirse birleştirilip 128 kbit/s'lik tek bir boru elde edilir. Hesap:

- Verilen: 2 B kanalı × 64 kbit/s, 1 D kanalı × 16 kbit/s.
- İşlem: $2 \times 64 + 16 = 144$ kbit/s.
- Sistem kendi işleyişi için ayrıca 48 kbit/s ister; toplam hat hızı $144 + 48 = 192$ kbit/s olur (ara adım eklendi).

BRI genelde küçük kuruluşlarda ve ev kullanıcılarında yerel ihtiyaçlar için kullanılır.

**PRI (Primary Rate Interface):** ülkeye göre 23 ya da 30 B kanalı ve bir D kanalı içerir. BRI'dan farklı olarak D kanalı da 64 kbit/s'tir. 23 B kanallı PRI için:

- İşlem: $23 \times 64 + 64 = 1536$ kbit/s $= 1.536$ Mbit/s.
- Sistem kendi çalışması için 8 kbit/s daha ister: $1536 + 8 = 1544$ kbit/s $= 1.544$ Mbit/s.

PRI daha çok kurumlar arasında ve servis sağlayıcılarda kullanılır.

**Dar bant ISDN (N-ISDN):** ilkel bir telefon şebekesi gibi düşünülebilir. Ses bilgisini dar bir bantta taşır, yani analog ses verisini sayısala dönüştürür. 64 kbit/s devre anahtarlama kullanır. Ses diğer verilere göre daha az bant genişliği istediği için bu yapı ses için uygundur.

**Geniş bant ISDN (B-ISDN)** (ekrandan, 00:40:00):

- Sıkça duyduğumuz geniş bant kavramı bu arayüzden gelir.
- Sıradan telefon kablolarının yanı sıra başka ortamlar üzerinden de veri akışı sağlar.
- Hızı yaklaşık 2 Mbit/s ile 1 Gbit/s arasındadır; asenkron aktarım modunda (ATM) çalışır ve genellikle fiber optik kablo kullanılır.
- 1.544 Mbit/s'ten hızlı bağlantılara geniş bant bağlantı denebilir.

Sunumda B-ISDN'de merkezi bir kaynaktan sınırsız sayıda kullanıcıya dağıtılan sürekli bir bilgi akışı (yayın tipi hizmet) olduğu, kullanıcının bu akışı dinleyebildiği ama kontrol edemediği de anlatıldı.

### 4.3 ISDN hizmetleri

ISDN kullanıcılara tamamen bütünleşik sayısal hizmet sunar. Hizmetler üç kategoriye ayrılır:

- **Taşıyıcı (bearer) servisler:** veriyi içeriğini değiştirmeden iletir; ağ yalnız taşıyıcıdır. OSI'nin ilk üç katmanına karşılık gelir. Devre, paket, çerçeve ya da hücre anahtarlamalı ağlarla sağlanabilir.
- **Tele servisler:** ağ verinin içeriğini değiştirebilir ve işleyebilir. OSI'nin 4-7. katmanlarına karşılık gelir. Karmaşık kullanıcı ihtiyaçları için tasarlanmıştır; kullanıcının ayrıntıları bilmesi gerekmez. Telefon, teletext, telefaks, videotext, teleks ve telekonferans bu gruptadır.
- **Ek (supplementary) servisler:** taşıyıcı ve tele servislere tamamlayıcı işlevler ekler. Ödemeli görüşme (reverse charging), çağrı bekletme (call waiting) ve mesaj işleme (message handling) örnektir.

GSM'deki hizmet sınıflandırmasının da aynı üç başlıkla yapıldığına dikkat edin.

### 4.4 ISDN ilkeleri, avantaj ve dezavantajlar

- ISDN ilkeleri Uluslararası Telekomünikasyon Birliği'nin (ITU) standartlarına dayanır.
- Aynı ağda sesli ve sesli olmayan çeşitli uygulamaları destekler.
- Sınırlı sayıda bağlantı türü ve çok amaçlı kullanıcı-ağ arayüzü düzenlemeleriyle bir dizi hizmet sunar.
- Anahtarlamalı ve anahtarlamasız bağlantıları içeren uygulamaları destekler.
- Yeni hizmetler mümkün olduğunca 64 kbit/s'lik anahtarlamalı sayısal bağlantılarla uyumlu olacak şekilde düzenlenir.
- OSI'de olduğu gibi erişimi tanımlamak için katmanlı protokol yapısı kullanılır.

Avantajlar: hizmet sayısal olduğu için hata olasılığı daha azdır, bağlantı daha hızlı, bant genişliği daha yüksektir; ses, veri ve video tek bir ISDN hattından gönderilebilir. Dezavantaj: özel sayısal hizmetler gerektirir ve daha maliyetlidir.

## 5. X.25

### 5.1 Tanım ve tarihçe

X.25, paket anahtarlamalı haberleşme için bağlantı yönelimli bir servis tipidir; aslında bir arayüz tanımlamak için yapılmıştır. ITU-T çalışma grubu tarafından, kamuya açık paket anahtarlama servisleri için herkesin kullanabileceği bir arayüz olarak tasarlanmıştır. Zaman paylaşımlı (time sharing) bağlantılar için tasarlanmıştır; yani aynı anda birden çok bilgisayar bağlantı kurarken kaynakların verimli dağıtılması amaçlanmıştır.

X.25 ağı, kullanıcı ekipmanlarının bağlandığı düğümlerden oluşur:

- **DTE (Data Terminal Equipment):** kullanıcı ucundaki cihaz.
- **DCE (Data Circuit-terminating Equipment):** taşıyıcı (ağ) tarafındaki cihaz.
- **PSE (packet switching equipment):** paketlerin nasıl yönlendirileceğini düzenler. X.25'in asıl görevi de paketlerin yönlendirilmesini düzenlemektir.

Tarihçe: 1970'lerde, adı önce CCITT olan ITU-T grubu, kaynakların düzenli dağıtılması sorununu çözmek için X serisi standartlarını tasarlamak üzere bir araya geldi. X.25 ilk paket anahtarlamalı haberleşme protokollerinden biridir; IPv4'ten bile eskidir. 1980'lerin ortasına kadar çok kullanıldı, halka açık hale getirildi ve masrafları düşürdüğü için popüler oldu. Sonra yerini internet protokolüne bıraktı, ama hâlâ kullanıldığı yerler vardır.

### 5.2 Katmanlar

X.25'in üç katmanı vardır: fiziksel, çerçeve (frame) ve paket katmanı. Bunlar OSI'nin fiziksel, veri bağı ve ağ katmanlarıyla aynı mantıktadır. Sunumda X.25 modelinin OSI'nin daha ilkel bir versiyonu gibi görülebileceği söylendi.

**Fiziksel katman:** DTE (kullanıcı ucu) ile DCE (taşıyıcı) arasında fiziksel bağlantı kurulur. Verinin kablo yoluyla taşınması için donanımsal altyapı bu katmanda sağlanır. Bağlantı için genelde X.21 standardı tercih edilir.

**Çerçeve katmanı** (ekrandan, 00:50:00): fiziksel katman üzerinden verinin DTE'den ağa (DCE'ye) çerçeveler dizisi halinde güvenilir iletiminden ve DTE ile DCE arasında hatasız iletişimden sorumludur. HDLC (High Level Data Link Control) protokolünün bir uygulamasıdır. Çerçeve biçimi:

```text
| Flag | Address | Control | Data | FCS | Flag |
```

Flag'ler 8 bitlik sabit bir dizidir. FCS (Frame Check Sequence) hata tespiti bölümüdür. Adres ve kontrol alanları başlığı oluşturur, ortada verinin kendisi bulunur. Hata ve akış kontrolü bu katmanda yapılır.

**Paket katmanı:** iki ya da daha fazla DTE arasındaki uçtan uca iletişimi yönetir. Çerçeve katmanındaki kontrollere ek olarak burada da akış ve hata kontrolü yapılır. Sanal devreler yardımıyla ağdaki uç düğümler (DTE'ler) arasında paketlerin adreslenmesini ve iletilmesini tanımlar. Paket iletildikten sonra bağlantının koparılması da bu katmanda olur. Gerektiğinde tek bir fiziksel bağlantı üzerinden eş zamanlı birden fazla mantıksal arayüz bu katmanda oluşturulur.

### 5.3 Sanal devre hizmeti

Sanal devreler, iki ağ arasında doğrudan ve özel bir bağlantı gibi davranan, ama aslında paket anahtarlamalı ağdaki trafik gereksinimlerini karşılamak için gerektiğinde belirli devrelerin ayrıldığı mantıksal devre gruplarıdır. Böylece iki ağ cihazı özel bir fiziksel bağlantıya sahipmiş gibi iletişim kurar. X.25, Frame Relay ve ATM bağlantıları sanal devre özelliği taşır.

X.25 iki tür sanal devreyi destekler:

- **Sanal çağrı (virtual call):** çağrı kurma ve çağrı temizleme prosedürüyle dinamik olarak oluşturulur. İhtiyaç olduğunda kurulur, çağrı tamamlanınca parçalanır.
- **Kalıcı sanal devre (PVC):** sabit, ağa atanmış bir sanal devre gibi çalışır. Veri aktarımı sanal çağrıdaki gibidir, ama çağrı kurma ya da temizleme gerekmez. Nadiren parçalanır; bu yüzden uç noktalar arasında özel bir bağlantı sağlar.

### 5.4 X.25'in karakteristik özellikleri

**1. Tek fiziksel hat üzerinde birden fazla mantıksal kanal.** X.25'te 4096 mantıksal kanal bulunabilir. Bu kanallar 16 kanal grubuna bölünmüştür ve her grupta 256 kanal vardır: $16 \times 256 = 4096$.

**2. Farklı hızlar arasında dönüşüm.** Sunumdaki örnekte alıcının hızı 9600 bit/s'tir. Gönderen cihazlar 1200 ve 2400 bit/s ile geldiği için doğrudan senkron olamazlar ve farklı zamanlarda ulaşırlar. Veriler geçici olarak ara bellekte tutulur. Hat müsait ve uygun zaman geldiğinde, alıcının hızı olan 9600 bit/s ile, üç farklı mantıksal kanaldan gönderilir. Böylece senkronizasyon sorunu yaşanmaz. Bu özellik birinci özelliğe, yani birden fazla mantıksal kanal olmasına dayanır.

**3. İletim prosedürü dönüşümü** (ekrandan, 00:55:00). İletim kontrol prosedürü, temel prosedür (basic procedure) ile X.25 prosedürü arasında bir dönüşüm işleviyle değiştirilebilir. Bu yöntemle farklı iletim kontrolüne sahip cihazlar paket anahtarlamalı birime bağlanabilir. Slayttaki akış:

```text
klavye --(temel prosedür)--> [dönüşüm] --(standart X.25 prosedürü)--> [dönüşüm] --(temel prosedür)--> bilgisayar
```

Örnekte bir klavyeden temel prosedürle veri gelir. X.25 veriyi almak için temel prosedüre geçer, aldıktan sonra kendi standart prosedürüne döner ve ağ içinde iletir. Alıcı cihaz da temel prosedür kullandığı için çıkışta tekrar temel prosedüre geçilir. Başka bir cihaz başka bir prosedür kullanıyorsa X.25 o prosedüre geçer. Böylece X.25 ile doğrudan uyumlu olmayan birçok cihaz başarıyla haberleşir.

## 6. Frame Relay

### 6.1 Neden Frame Relay?

Frame Relay, 1990'ların başında geliştirilen, sanal devre tasarımlı bir geniş alan ağıdır. Onu anlamak için önceki ağların eksiklerine bakmak gerekir.

X.25'in eksikleri:

- Veri hızı 64 kbit/s'tir; 1990'larda çok daha yüksek hızlara ihtiyaç vardı.
- 1970'lerde iletim ortamında veri kaybı çok yüksek olduğu için yoğun akış ve hata kontrolü yapılıyordu. Bu da gönderim hızını düşürüyordu.
- Kendi ağ katmanı olduğu için, internet gibi kendi ağ katmanı olan sistemlerle birlikte çalıştığında ağ paketleri birbirinin içinde taşınmak zorunda kalıyordu. Bu da sistemin yükünü artırıyordu.

Sonra T1 ve T3 hatları kiralanarak kurumlar kendi geniş alan ağlarını kurmaya çalıştı. Bunun eksikleri:

- Her bağlantı için ayrı bir hat kurmak gerekir; ortak hat yoktur. Maliyet artar.
- Patlamalı veri (bursty data), yani farklı zamanlarda farklı yoğunlukta veri, desteklenmez. T1/T3 yalnız sabit bir veri hızı için uygundur.

Frame Relay bu eksiklerden doğdu:

- Yüksek hızda çalışır; bu yüzden T1 ve T3 yerine tercih edilebilir.
- Patlamalı veriye izin verir.
- Maliyeti düşüktür.
- Yalnız veri bağı ve fiziksel katmanda çalışır. Kendi ağ katmanı olmadığından, internet gibi ağ katmanlı sistemler için bir omurga olarak kullanılabilir.
- Veri bağı katmanında hata tespiti yapar, ama hata ya da akış kontrolü yapmaz. Bozulan veriyi tekrar göndermez, sistem içinde yok eder.

Sunumdaki örnek: iki farklı şirket aynı Frame Relay ağını kullanabilir. A ve B bir şirketin, C ve D diğer şirketin ağları olsun. Frame Relay verileri birbirinden soyutlayarak karışmalarını engeller.

Sonuç olarak Frame Relay, güvenilir iletim ortamı olan ve akış ya da hata kontrolü üst katmanlarda yapılan sistemlerde hızlı veri iletimi için geliştirilmiştir.

### 6.2 Yapı: DTE, erişim hattı, anahtarlar ve LMI

Ekrandaki şekilde dört ağ, her biri kendi router'ı üzerinden Frame Relay bulutuna bağlıydı.

- Router'lar DTE (Data Terminal Equipment) görevini üstlenir; verinin çıktığı ya da son olarak ulaştığı noktadır.
- Router'ın Frame Relay ağına bağlandığı hatta erişim hattı (access link) denir.
- Frame Relay ağı bir servis sağlayıcıdan satın alınan bir bulut olabilir; servis sağlayıcı ağının içindedir.
- Her erişim hattı bir anahtarda (Frame Relay switch) sonlanır. Anahtarlar hattı sonlandırır ve Frame Relay servislerini sunar.
- Router ile anahtar arasında LMI (Local Management Interface) üzerinden sürekli bir haberleşme vardır. Router bununla diğer router'ların adreslerini öğrenir, karşı tarafların canlı olup olmadığını izler ve Frame Relay ağındaki yoğunluğu ara ara sorgular.

> **Ders sonrası not:** Sunumda anahtarların da "DTE görevinde" olduğu söylendi; doğrusu büyük olasılıkla Frame Relay anahtarlarının DCE olmasıdır (router DTE, sağlayıcının anahtarı DCE). LMI'ın açılımı sunumda "link management interface" diye geçti; yaygın açılımı büyük olasılıkla Local Management Interface'dir.

### 6.3 Kapsülleme ve çerçeve

Router'dan çıkan bir paketin başka bir ağa gitmesi için Frame Relay çerçevesine sarılması (kapsüllenmesi) gerekir. Kapsüllenen çerçevede orijinal veri, başlık ve sonluk (trailer) bulunur. Çerçevenin başında ve sonunda flag'ler vardır.

- **Başlık:** DLCI (Data Link Connection Identifier) alanı vardır. Router gideceği yeri ve oraya giden yolu bu alana yazar. Başlıkta ayrıca hat tıkanırsa yapılması gerekenlerle ilgili bilgiler bulunur.
- **Sonluk:** FCS (Frame Check Sequence). Router veri üzerinde belirli matematiksel işlemler yapar ve sonucu sonluğa ekler. Alan taraf aynı işlemi tekrarlar ve sonucu sonlukla karşılaştırır; uyuşursa veriyi kabul eder.

> **Ders sonrası not:** Sunumda FCS uyuşmazsa alıcının mesaj gönderip aynı veriyi tekrar istediği söylendi. Bu, aynı sunumdaki "Frame Relay hata kontrolü yapmaz, bozuk veriyi tekrar göndermez" ifadesiyle çelişir. Frame Relay'de doğrusu büyük olasılıkla şudur: FCS hatalı çerçeve atılır; yeniden iletim gerekiyorsa bunu üst katman protokolleri yapar.

Bir verinin yolu: router DLCI bilgisini ekleyip çerçeveyi anahtara gönderir. DLCI genelde 10 bittir. Anahtar DLCI'yı alınca, router'larla önceden konuştuğu için hedefi bilir ve çerçeveyi yönlendirir. Anahtarlarda hata kontrolü yapılmaz; bütün kontrol router'larda yapılır.

> **Ders sonrası not:** Sunumda DLCI'nın "her router için benzersiz" olduğu söylendi. DLCI değerleri büyük olasılıkla yalnız yerel anlamlıdır (local significance): bir erişim hattı üzerindeki sanal devreyi tanımlar ve farklı hatlarda aynı değer kullanılabilir.

### 6.4 Non-broadcast multi-access ve ölçeklenebilirlik

- **Non-broadcast:** bir router aynı anda bütün router'lara ya da birden fazla router'a veri gönderemez; bir seferde tek bir router'a gönderir.
- **Multi-access:** aynı anda olmasa da bir router ağdaki bütün router'lara ve onların arkasındaki sistemlere ulaşabilir.
- **Kolay ölçeklenebilirlik:** noktadan noktaya bir yapıda yeni bir ağ eklemek için sistemdeki ağ sayısı kadar yeni hat çekmek gerekir; bu çok maliyetlidir. Frame Relay'de yeni ağ Frame Relay bulutuna bağlanarak sisteme katılır. Slayttaki şekilde Frame Relay bulutundaki anahtarlara bağlı router'lar 1111, 0010, 1011, 1010, 1110 gibi adreslerle gösterildi (ekrandan, 01:05:00).

> **Ders sonrası not:** Sunumda tam bağlantılı noktadan noktaya yapıdaki maliyetin "faktöriyel olarak" arttığı söylendi. $n$ ağı tam bağlamak için $\frac{n(n-1)}{2}$ hat gerekir; artış faktöriyel değil, karesel (büyük olasılıkla anlatılmak istenen hızlı artıştır).

### 6.5 Sanal devreler: PVC ve SVC

Bir çerçeve Frame Relay ağına girdiğinde hangi anahtara gideceğini tam bilmeyebilir; ağda onlarca, yüzlerce anahtar olabilir ve giriş anahtarı ile hedef anahtar arasında doğrudan fiziksel bağlantı olmayabilir. Bu durumda iki nokta arasında tamamen mantıksal bir sanal yol (virtual path) kurulur. Bu yolun bilgisi DLCI ile tanımlanır ve hangi anahtarlar üzerinden hedefe gidileceğini belirtir.

- **PVC (Permanent Virtual Circuit):** kalıcı, statik yapıdadır. İçinden veri aksa da akmasa da açık kalır; bu yüzden maliyeti yüksektir. Düzenli olarak aynı yolları kullanması gereken trafik için uygundur.
- **SVC (Switched Virtual Circuit):** anahtarlar arasında ilerlerken doğru yolu bularak yolları açar; veri hedefe ulaşınca yollar tekrar kapanır.

## 7. Kablo TV (CATV)

### 7.1 Tanım ve doğuşu

Kablo TV (Cable TV ya da Community Antenna TV), yayın sinyallerini alan, sayısal ve analog yayın yapan radyo ve televizyonlara yüksek görüntü ve ses kalitesi sunan bir sistemdir. Karasal yayınların en büyük sorunu, verici ile 15-40 mil arasındaki bölgelerde yayın kalitesinin çok kötü olmasıydı. Kablo TV'ye ihtiyaç buradan doğdu.

Sunumda anlatılan doğuş hikâyesi: 1940'larda ABD'de bir televizyon satıcısı, dükkânında iyi görüntü veren televizyonların müşterilerin evinde görüntü vermediğini fark eder. Bir dağın tepesine büyük bir anten koyar ve o antenden kablo yoluyla sattığı televizyonlara yayın iletir. Müşteriler de bu yayını almak için televizyon almaya başlar. İlk CATV 1940'ların başında kurulmuştur (ekrandan, 01:10:00); slaytta topluluk anteninin kasabanın sokaklarına kablolarla dağıtıldığı bir harita gösterildi.

> **Ek bilgi (derste anlatılmadı):** Slaytta "Mahonna City" yazan yer, kablo TV'nin ilk örneklerinden birinin kurulduğu ABD'nin Pennsylvania eyaletindeki Mahanoy City kasabası olmalıdır.

### 7.2 Çalışma adımları ve blok diyagram

- Televizyon kanalı yayınını iletişim uydusuna gönderir.
- Uydu yayını çoklu sistem operatörlerine (multi-system operator) iletir.
- Operatörün headend'inde çeşitli işlemler yapılır; yayın bireysel kullanıcıya ya da yayını yeniden dağıtacak küçük işletmelere gönderilir.

Blok diyagramda çeşitli kaynaklardan alınan yayınlar modüle edilip ağda birleştirilir. Taşınma sırasında yükselteçler ve kaybı dengeleyen ekolayzırlar kullanılır. Yayın dağıtım merkezlerine, oradan ana (trunk) hatlar üzerinden evlere gider.

### 7.3 Bileşenler

**Headend (ana dağıtım birimi):** sistemin beynidir; asıl işlerin yapıldığı yerdir. Sinyalleri uydu sisteminden alır, güçlendirir ve işledikten sonra dağıtır. Alırken sinyali kodlar (encoding), dağıtırken başka bir yerden yetkisiz erişim olmasın diye tekrar kodlar. Modülasyon ve demodülasyon işlemlerini yapar.

**Contribution network:** headend'i içerik kaynaklarına bağlayan ağdır. Televizyon yayınları, kamu yayınları ve her türlü medya kanalından içerik alınır. İçinde üç yapı vardır: medyanın kaynaktan kablo sistemine aktarılmasını sağlayan bağlantı türleri, headend'de kullanılan program transferleri ve elde edilen içerik için beslemeler.

**Distribution network:** üç kısımdır.

- Core network: televizyon yayınını mahallelere bağlar.
- Access network: evleri dağıtım sistemine bağlar.
- Home media network: evdeki cihazların oluşturduğu ağdır.

Dağıtımda önce fiber kablo kullanılır, sonra access node üzerinden koaksiyel kabloyla evlere ulaşılır. Kablo TV ile birlikte internet bağlantısı da verilebilir. Ekrandaki CATV dağıtım sistemi şeklinde (ekrandan, 01:15:00) internet tarafı dağıtım kutuları (distribution box) üzerinden, TV sinyali RF splitter/amplifier'lar üzerinden evlere taşınıyordu.

**Kablo yapısı:** en içte veriyi taşıyan bakır tel, onun çevresinde plastik yalıtım, onun çevresinde koruyucu kılıf vardır. Kılıfın ve iletkenin türüne, sarım sayısına göre kablonun kalitesi ve özellikleri değişir.

**Diğer elemanlar:**

- Trunk amplifier: koaksiyel kablodan geçerken zayıflayan sinyali güçlendirir.
- Line extender amplifier: daha büyük mahallelerde aynı işi yapar.
- Splitter: bir sinyali birden fazla yere böler.
- Tap: sinyal bir binaya geldiğinde binadaki her kullanıcının alabilmesi için birden fazla çıkış sağlar.
- Drop cable: son kullanıcının evine ulaşan kablodur.
- Hibrit fiber-koaksiyel (HFC): hem fiber hem koaksiyel kabloyu içerir. İnternet ve kablo TV gibi birçok bağlantı aynı anda sağlanabilir. Yayın ana merkezden fiberle gelir, eve yakın kısımda koaksiyele çevrilir; yani kaynaktan itibaren koaksiyelle gelmek zorunda değildir.

### 7.4 Teknolojiler ve hizmetler

Kablo TV teknolojileri: analog video, sayısal video, içerik koruması ve kablo modemler. Analog videoda görüntü, yatay ve dikey çizgiler gibi bileşen fonksiyonlarına ayrılır; bunun için Fourier dönüşümü kullanılır, sonra fonksiyonlar birleştirilerek görüntü elde edilir. <!-- BELİRSİZ: analog videonun Fourier ile oluşturulması sunumda kısaca ve belirsiz anlatıldı; ayrıntı slaytta görülmedi. --> Kablo TV hizmetleri televizyon programcılığı, izle-öde, reklam ve veri servisleri gibi alanlarda kullanılır.

## 8. ADSL

### 8.1 DSL teknolojisi

DSL teknolojisi, geleneksel modemlerin ulaşabileceği hız sınırına gelinmesiyle geliştirildi. DSL geniş bantlı bir erişim teknolojisidir; bükümlü çift telefon telleri üzerinden çift yönlü (full duplex) yüksek hızda veri ve ses iletimi sağlar. Kullanımı 1997'nin ikinci yarısında başladı.

Geleneksel telefon servisi (POTS) yalnız ses taşımaz; modemler aracılığıyla veri iletimine de izin verir. Modem bilgisayardan gelen sayısal sinyali analoğa, telefon hattından gelen analog sinyali sayısala çevirir. Telefon şirketleri de veriyi analog olarak taşır ve karşı modemde yeniden sayısala çevrilir. Bütün bu dönüşümler bant genişliğinde darboğaz yaratır. DSL'de bilgisayardan gelen sayısal veri çevrilmeden, sayısal olarak hatta iletilir ve öyle alınır. Gereksiz dönüşümler olmadığı için bant genişliği artar.

DSL'in avantajları:

- Hâlihazırda var olan telefon altyapısıyla kullanılabilir.
- Simetrik ve asimetrik veri aktarımı mümkündür.
- Mevcut ve yeni yöntemler DSL sistemine uygulanabilir.
- Altyapı yatırımı gerektirmediği için maliyet avantajı vardır.

DSL bir üst kümedir; altında ADSL, HDSL, VDSL ve SDSL gibi teknolojiler vardır.

### 8.2 ADSL'in asimetrisi ve bant kullanımı

ADSL'de downstream (indirme) hızı upstream (yükleme) hızından yüksektir (örneğin 1024/256 kbit/s); bu yüzden asimetrik diye adlandırılır (ekrandan, 01:25:00). Son kullanıcı yüklemeyi indirme kadar kullanmadığı için bant genişliği indirme yönüne daha çok ayrılmıştır.

Çevirmeli (dial-up) modemler telefon hattının yalnız 4 kHz'lik ses bandını kullanır. ADSL sayısal veri aktarımı yaptığı için geri kalan bant genişliğini de kullanır. Sunumdaki diyagramda çevirmeli modemlerin kullandığı kırmızı bölge ses bandıydı, ADSL'de yeşil ve mavi bölgeler (upstream ve downstream) de devreye giriyordu.

ADSL'de hız birkaç etkene bağlıdır. Yüksek frekansta iletim yapıldığı için mesafe arttıkça güç kaybı nedeniyle hız düşer. Kablonun tipi ve kalınlığı da etkilidir.

### 8.3 Modülasyon: CAP ve DMT

Telefon sinyalleri ile internet sinyalleri aynı hatta üst üste bindirilir. Bunun nasıl yapılacağını, hangi frekansların nasıl bölüneceğini modülasyon yöntemi belirler. İki tip vardır: CAP (carrierless amplitude and phase) ve DMT (discrete multitone).

**DMT (Discrete Multitone Technique)** QAM ile FDM'i birleştirir ve ADSL için standart haline gelmiştir. Çok taşıyıcılı bir modülasyon yöntemidir: büyük bir veri, tek bir geniş frekans yerine birçok düşük frekanslı parçaya bölünüp paralel gönderilir. Sistem bant genişliğinin nasıl bölüneceğine kendisi karar verir. Bunun için hızlı Fourier dönüşümü formülleri kullanılır.

DMT kanal planı:

| Kanal | Kullanım |
|---|---|
| 0 | Ses (telefon) |
| 1-5 | Kullanılmaz; ses ile veri arasında koruma boşluğu |
| 6-30 | Upstream: 24 veri kanalı + 1 kontrol kanalı |
| 31-255 | Downstream: veri ve kontrol |

Yaklaşık 1 MHz'lik bant 256 kanala bölünür ve her kanal 4 kHz genişliğindedir: $256 \times 4\ \text{kHz} = 1024\ \text{kHz} \approx 1\ \text{MHz}$.

Upstream için yaklaşık 1.4 Mbit/s bant genişliği elde edilir. DMT gürültüden çok etkilenir; bazı taşıyıcılar kullanılamaz hale geldiği için bu değer 500 kbit/s'in altına düşebilir. Downstream'e en büyük pay verilmiştir, çünkü müşteriler en yoğun downstream'i kullanır. 31-255 arasındaki kanallar yaklaşık 13 Mbit/s sağlar; gürültü nedeniyle bu da 8 Mbit/s'in altına iner.

> **Ek bilgi (derste anlatılmadı):** Upstream ve downstream değerleri, büyük olasılıkla her kanalda 15 bit/Hz varsayımıyla hesaplanır: upstream $24 \times 4000 \times 15 = 1.44$ Mbit/s, downstream $224 \times 4000 \times 15 \approx 13.4$ Mbit/s (31-255 arasındaki 225 kanalın biri kontrol kanalı sayılırsa). Sunumdaki "yaklaşık 1.4" ve "yaklaşık 13" değerleri bununla uyumludur.

Gürültü ve sinyal-gürültü oranı (SNR) için sunumda şu sınırlar verildi: 6 dB'ye kadar çok kötü bir senkronizasyon olur; 6-10 dB arası bağlantıda büyük sorun yaşanır; bunun üstünde bağlantı düzelmeye başlar. Yüksek frekanslar gürültüden daha çok etkilenir. Sistem her kanalda kaç bit taşınacağını buna göre otomatik ayarlar.

### 8.4 ADSL modem, splitter ve DSLAM

Abone tarafında yerel döngü (local loop) ses ve veri kanallarına ayrılır. ADSL modem veriyi demodüle ederek downstream ve upstream kanallarına ayırır.

Telefon şirketi tarafında ADSL modem yerine benzer bir işlev gören DSLAM adlı bir cihaz kullanılır. Bu cihaz veriyi paketler ve internete (ISP sunucusuna) gönderir (ekrandan, 01:30:00). Slayttaki şekilde yerel döngüden gelen sinyal bir splitter'a girer: alçak geçiren süzgeç sesi telefon ağına, yüksek geçiren süzgeç veriyi DSLAM'e verir; DSLAM'den paketlenmiş veri internete gider.

Sunumda ITU standartlarının adları ve her standardın downstream/upstream hızları da bir tabloyla gösterildi. <!-- BELİRSİZ: standart tablosunun değerleri slaytta görülmedi. -->

### 8.5 ADSL Lite, ADSL2 ve ADSL2+

Splitter kurulumu ve veri hattı için yeni kablolama aboneler için pahalı ve pratik değildi. ADSL Lite bu yüzden geliştirildi: ADSL Lite modem doğrudan telefon prizine takılır, ayırma işlemi sağlayıcı tarafında yapılır.

ADSL2 ve ADSL2+, ADSL üzerine yapılan geliştirmelerdir ve daha yüksek indirme hızı sağlar. ADSL2 aynı bant genişliğini kullanır, ama indirmede daha yüksek hız için gelişmiş işaret işleme teknikleri kullanır. Sunumda ADSL2'nin bir ekiyle upstream frekans bandının üst sınırının 138 kHz'den 276 kHz'e taşındığı ve böylece 3 Mbit/s'e kadar upstream hız elde edilebildiği söylendi. <!-- BELİRSİZ: ekin adı altyazıda "AGG" diye bozuk; büyük olasılıkla Annex M. -->

## 9. ATM

### 9.1 ATM nedir?

ATM (Asynchronous Transfer Mode, eş zamansız aktarım modu), veriyi sabit büyüklükteki hücrelere bölerek hızlı ileten bir ağ tekniğidir (ekrandan, 01:35:00). Hücreler 53 bayttır. Birçok veri türünde (veri, ses, video, TV sinyalleri) kullanılır, ama özellikle ses ve video için tasarlanmıştır. Bağlantı temellidir, hücre aktarım tekniğini kullanır ve bağlantıları ATM anahtarları denetler.

Özellikler:

- Yüksek hızda veri aktarımı mümkündür; en sık kullanılan hızlar 155 Mbit/s ve 622 Mbit/s'tir.
- Yüksek hız nedeniyle hata kontrolü en az düzeydedir; hata kontrolü kullanıcının sorumluluğuna bırakılmıştır.
- Koaksiyel ve fiber kablolarla kullanımı yaygındır; var olan birçok sistemle uyumludur.
- Veri iletimi esnektir, değişken bit hızlarını destekler; iletişim hızı kullanıcıya göre belirlenebilir.
- Veri küçük paketlerle gönderildiği için ağ kaynakları en iyi şekilde kullanılır.
- ATM yalnız bilgi aktarımı sırasında kaynak kullanır, bütün ağı meşgul etmez.

### 9.2 Bağlantı kurulumu ve hücre yapısı

ATM'de önce bağlantı kurulmalıdır. Taraflardan biri bir kurulum paketi gönderir. ATM anahtarları bu paketten gerekli bilgiyi alır ve sanal devreyi kurar. Sonra taraflar veri göndermeye başlar. Veri 53 baytlık hücrelerle gider; hücrenin içinde bağlantının kimliği vardır. ATM anahtarları bu kimliğe göre hücrenin yönünü belirler. Aynı bağlantıdaki hücreler aynı yolu, aynı sırayla izler.

Hücre yapısı:

```text
| Başlık: 5 bayt | Yük (payload): 48 bayt |   toplam 53 bayt
```

**Neden 48 bayt?** Yük büyütülürse paketleme gecikmesi artar; küçültülürse başlığın toplam içindeki oranı artar ve verim düşer. Bu etkenler dikkate alınarak bir uzlaşmaya varılmıştır: bir taraf 32, diğer taraf (ABD ve Japonya) 64 bayt istemiş, ikisinin ortası seçilmiştir: $\frac{32 + 64}{2} = 48$. <!-- BELİRSİZ: 32 bayt isteyen taraf altyazıda "Arka" diye bozuk; büyük olasılıkla Avrupa. -->

### 9.3 ATM cihazları ve arayüzleri

Bir ATM ağı, ATM anahtarları ve ATM uç sistemlerinden oluşur. ATM anahtarı ağ içinde hücre iletimini sağlar: önceki cihazdan gelen hücreyi alır ve bir sonraki anahtara ya da bir uç sisteme iletir. Uç sistemler hoparlör, mikrofon ya da router gibi cihazlardır.

ATM anahtarları iki tip arayüz destekler:

- **UNI (User-Network Interface):** bir anahtar ile bir uç sistem arasındaki arayüz.
- **NNI (Network-Network Interface):** iki anahtar arasındaki arayüz.

ATM ağları özel (private, genelde şirket ağları) ve kamu (public) olarak ikiye ayrılır. Bir uç sistem başka bir ATM ağı da olabilir. Örnek şekilde iki anahtar arası NNI, anahtar ile uç sistem arası UNI olarak gösterildi; özel ağ ile kamu ağı arasındaki arayüz kamu UNI, iki kamu ağı arasındaki arayüz ise ayrı bir adla anıldı. <!-- BELİRSİZ: şekil slaytta görülmedi; iki kamu ağı arasındaki arayüzün adı altyazıda "b, b ücür" diye bozuk, büyük olasılıkla B-ICI. -->

### 9.4 Hücre başlığı

Başlık, UNI ya da NNI yapısında olabilir. UNI, özel ATM ağlarında uç noktalar ile anahtarlar arasındaki haberleşmeyi; NNI, anahtarlar arasındaki haberleşmeyi sağlar. Başlığın temel görevi, hücrenin aynı fiziksel kanal üzerindeki hangi sanal kanala ait olduğunu belirleyip uygun yönlendirmeyi yapmaktır. İki yapı arasındaki fark: GFC alanı NNI'da bulunmaz; NNI'da o yer VPI'ya ayrılır.

Başlık alanları:

- **GFC (Generic Flow Control):** ATM arayüzünü kullanan çok sayıda istasyon için yerel işlevler içerir. Genelde kullanılmaz ve varsayılan değeri 0'dır.
- **VPI (Virtual Path Identifier, sanal yol tanımlayıcı):** hücrenin birçok anahtar arasından hedefine giderken bir sonraki durağını belirler. VCI'ya göre daha yüksek önceliklidir.
- **VCI (Virtual Channel Identifier, sanal kanal tanımlayıcı):** adreslemenin bir bölümünü içerir. Aynı kanaldaki hücrelerin VCI'ları aynıdır.
- **PTI (Payload Type Identifier):** ilk bitine bakılarak hücrenin kullanıcı verisi mi kontrol verisi mi taşıdığı anlaşılır; kullanıcı verisinde 0, kontrolde 1'dir.
- **CLP (Cell Loss Priority):** ağda kalabalık ya da tıkanıklık olduğunda hücrenin atılıp atılmayacağını belirler. CLP = 0 olan hücre CLP = 1 olandan önceliklidir; önce CLP = 1 olanlar atılır.
- **HEC (Header Error Control):** yalnız başlığın ilk 4 baytı üzerinden hesaplanan bir sağlama değeridir. CRC (döngüsel artıklık denetimi) kullanılır ve hatalar düzeltilebilir.

> **Ek bilgi (derste anlatılmadı):** Alan uzunlukları UNI başlığında GFC 4, VPI 8, VCI 16, PTI 3, CLP 1 ve HEC 8 bittir (toplam 40 bit = 5 bayt). NNI'da GFC'nin 4 biti VPI'ya eklenir ve VPI 12 bit olur. HEC tek bitlik hataları düzeltebilir, çok bitlik hataları tespit eder.

### 9.5 Sanal yollar, sanal kanallar ve iletim yolu

ATM'de iki çeşit bağlantı vardır: sanal yollar ve sanal kanallar. Sanal kanal, VPI ve VCI kombinasyonuyla tanımlanır. Sanal yol, sanal kanalların bir demetidir. VCI ve VPI değerleri bir bağlantıda yerel anlamlıdır ve her anahtarda değişir. İletim yolu (transmission path), sanal kanalları ve sanal yolları taşıyan fiziksel ortamdır. Hücre dizileri kullanıcıdan çıkıp ağda hareket eder ya da ağdan kullanıcıya döner; iletim çift yönlüdür. Bant genişliği arttıkça birim zamanda geçen hücre sayısı artar; bant genişliğine uyum böyle sağlanır.

### 9.6 ATM anahtarlama

ATM anahtarlamanın temel fikri, mantıksal bir kanaldan anahtara giren bilginin yol üzerindeki bir sonraki noktaya iletilmesi için başka bir ATM kanalına yönlendirilmesidir. Bir anahtardan genelde çok sayıda mantıksal ATM kanalı çıktığı için yönlendirmeden önce ilgili çıkış kanalı seçilmelidir. Bu seçim giriş portunun numarasına ve hücrenin VPI, VCI değerlerine göre yapılır (ekrandan, 01:45:00).

### 9.7 ATM referans modeli

ATM referans modeli OSI'nin en alttaki iki katmanıyla, yani veri bağı ve fiziksel katmanla ilişkilidir. Model düzlemlere ve katmanlara ayrılır:

- **Kontrol düzlemi:** sinyal oluşturma ve bağlantı yönetimi isteklerinden sorumludur.
- **Kullanıcı düzlemi:** veri aktarımını yönetir.
- **Yönetim düzlemi:** iki bileşenden oluşur. Katman yönetimi (layer management) kaynak ve protokol sorunlarını tespit eder. Düzlem yönetimi (plane management) bütün sistemin işlevsel yönetiminden ve koordinasyonundan sorumludur.

Katmanlar:

- **AAL (ATM Adaptation Layer):** üst katman verisini ayırıp 48 baytlık hücre yüklerine yerleştirir.
- **ATM katmanı:** sanal kanalların tek bir fiziksel bağlantıyı eş zamanlı paylaşmasından sorumludur. Bunu hücre başlığındaki VPI ve VCI bilgileriyle yapar.
- **Fiziksel katman:** hücreleri bit akışına dönüştürür, fiziksel ortamda bitlerin iletimini ve alınmasını denetler, hücre sınırlarını izler ve hücreleri ortama uygun çerçevelere paketler.

### 9.8 ATM'in avantajları

- Donanım anahtarlamayla yüksek performans.
- Ağ kaynaklarının büyük oranda kullanımı ve patlamalı trafik için bant genişliği sağlama.
- Farklı bant genişliği ihtiyacı olan çeşitli trafik türlerini tek bir ağ üzerinden taşıma.
- Ortak LAN ve WAN mimarisi: ATM bir bütün olarak, bir masaüstü sisteminden diğerine kadar kullanılabilir.
- Uluslararası standartlara uyum, çok üreticili yapılarda birlikte çalışma imkânı.

## Örnek Sorular

Bu derste hoca hazırladığı ek soruları sormadı. Aşağıdaki sorular sunumlar sırasında sözlü olarak soruldu ve sunumda cevaplandı.

**Soru 1** (derste sözlü, 00:38:13): ISDN BRI'da iki B kanalı ve bir D kanalı vardır. B kanalları 64 kbit/s, D kanalı 16 kbit/s'tir. Toplam veri iletim kapasitesi nedir? B kanalları birleştirilirse kaç kbit/s elde edilir?

> **Çözüm (derste verildi):** B kanalları birleştirilirse $2 \times 64 = 128$ kbit/s. Toplam $2 \times 64 + 16 = 144$ kbit/s. Sistemin kendi işleyişi için ayrıca 48 kbit/s gerekir; hat hızı $144 + 48 = 192$ kbit/s olur (son toplama ara adım olarak eklendi).

**Soru 2** (derste sözlü, 00:38:58): 23 B kanallı bir ISDN PRI'ın toplam hızı nedir?

> **Çözüm (derste verildi):** PRI'da D kanalı da 64 kbit/s'tir. $23 \times 64 + 64 = 1536$ kbit/s $= 1.536$ Mbit/s. Sistemin çalışması için 8 kbit/s eklenir: $1.544$ Mbit/s.

**Soru 3** (derste sözlü, 00:57:28): X.25'in eksiklikleri nelerdir? Neden yeni ağların (Frame Relay) geliştirilmesine ihtiyaç duyulmuştur?

> **Çözüm (derste verildi):** X.25'in veri hızı 64 kbit/s ile sınırlıdır. 1970'lerin hatalı ortamı için tasarlanmış yoğun hata ve akış kontrolü hızı düşürür. Kendi ağ katmanı olduğu için IP gibi ağ katmanlı sistemlerle birlikte çalışırken ek yük getirir. Kiralık T1/T3 hatları da her bağlantı için ayrı hat ister ve patlamalı veriye uymaz. Frame Relay yüksek hız, patlamalı veri desteği, düşük maliyet ve yalnız fiziksel ile veri bağı katmanında çalışma özellikleriyle bu eksikleri giderir.

**Soru 4** (derste sözlü, 01:37:36): ATM çok hızlı bir teknolojidir. O halde hücre yükü neden 48 bayttır, daha büyük olamaz mıydı?

> **Çözüm (derste verildi):** Yük büyürse hücrenin paketleme gecikmesi artar; küçülürse başlığın toplam içindeki oranı artar. Bu iki etken dengelenmiştir: bir taraf 32, ABD ve Japonya 64 bayt istemiş, ortası olan $\frac{32+64}{2} = 48$ bayt seçilmiştir. 5 baytlık başlıkla hücre 53 bayttır.

**Soru 5** (derste sözlü, 00:25:07): IMSI'nin bölümleri nelerdir? 23415 ile başlayan bir IMSI'de bu bölümler neyi gösterir?

> **Çözüm (derste verildi, ekrandan 00:25:00):** IMSI = MCC (3 hane) + MNC (2 hane) + MSIN (en çok 10 hane). 234 ülke kodudur (Birleşik Krallık), 15 operatör kodudur (Vodafone); kalan hane dizisi abonenin MSIN'idir.

## Dersin Toparlaması

Bu derste sekiz erişim ve geniş alan teknolojisi öğrenci sunumlarıyla incelendi. WiMAX ve GSM kablosuz erişimi temsil eder: WiMAX geniş bir alanda xDSL'e kablosuz alternatif olarak OFDM/OFDMA ile yüksek kapasite sunar; GSM ise hiyerarşik yapısı, benzersiz tanımlayıcıları (SIM, IMEI, IMSI, MSISDN, MSRN, LAI) ve FDMA/TDMA çoklu erişimiyle mobil iletişimin temelidir. ISDN ve ADSL telefon hattını sayısal iletime açar: ISDN B ve D kanallarıyla sabit hızlı sayısal hizmet verir, ADSL ise DMT ile hattın ses bandı üstündeki frekanslarını asimetrik biçimde kullanır.

X.25, Frame Relay ve ATM aynı gelişim çizgisinin halkalarıdır. X.25 güvenilmez hatlar için yoğun hata kontrolü yapan üç katmanlı bir paket ağıdır. Frame Relay, hatlar güvenilir hale gelince hata ve akış kontrolünü üst katmanlara bırakıp yalnız veri bağı katmanında hızlı çerçeve aktarımı yapar. ATM ise 53 baytlık sabit hücreler, VPI/VCI ile sanal yol ve kanallar ve donanım anahtarlamasıyla ses, video ve veriyi aynı ağda taşır. Üçünde de ortak kavram sanal devredir. Kablo TV ise headend, fiber-koaksiyel dağıtım ve HFC ile hem yayın hem internet erişimi için kullanılan bir dağıtım altyapısı olarak incelendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
