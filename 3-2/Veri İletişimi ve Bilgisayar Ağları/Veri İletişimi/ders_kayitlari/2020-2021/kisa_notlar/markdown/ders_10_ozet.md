# Ders 10 Çalışma Özeti: IEEE 802.11 Kablosuz Ağlar, DCF, Kanal Kullanımı ve Güvenlik

## Genel Konular

- IEEE 802.11 (Wi-Fi) ve kablosuz iletişimin temel özellikleri
  - Slaytta sayılan kavramlar: RF, kızılötesi (infrared), sabit (static) ve hareketli (mobile, nomadic) kullanım, dolaşım (roaming), taşıyıcı (carrier) ve görüş hattı dışında yayılım (Non-Line-of-Sight Propagation, NLSP) (ekrandan, 00:25:00).
  - Kablosuz ortamda fiziksel bir kablo yoktur; veri, alıcı ve verici antenler arasında hava üzerinden gider.
  - Mobilite: cihaz hareket ederken bağlantının sürmesi. Ev modemi kapsama alanında dolaşmak ya da cep telefonunun gün içinde farklı baz istasyonlarına bağlanması örnek verildi.
  - Roaming: yalnız yurt dışında operatör değiştirmek değildir; farklı baz istasyonları (base station) arasında geçiş yapmak da roaming'dir. Kullanıcı geçişi çoğu zaman fark etmez.
  - Veri, bir taşıyıcı sinyalin üzerine bindirilerek gönderilir.
  - Kızılötesinde verici ve alıcının birbirine bakması gerekir. 802.11'de görüş hattı gerekmez; telefon modemi görmeden de iletişim kurabilir.
  - Antenden uzaklaştıkça sinyal zayıflar; bu yüzden bağlantı göstergesindeki çubuk sayısı mesafeye göre değişir.
- Ethernet'in devamı olarak 802.11 ve CSMA/CA
  - Üst katmanlar Ethernet'e (802.3) çok benzer; fark fiziksel katmandadır (ekrandan, 00:30:00).
  - Ethernet'te CSMA/CD (çarpışma tespiti) kullanılır, çünkü çarpışma bir hat içinde olur ve tespit edilebilir.
  - Kablosuzda çarpışmanın nerede olduğu bilinemez, bu yüzden CSMA/CA (Collision Avoidance, çarpışmadan kaçınma) kullanılır: zamanlama mekanizmaları ve sezgisel yaklaşımlarla çarpışma olasılığı azaltılır ama sıfırlanamaz.
  - Antenler genelde half-duplex'tir: aynı anten zamanın bir diliminde verici, bir diliminde alıcıdır. Bu yüzden gönderirken çarpışmayı dinlemek mümkün değildir.
  - Fading (sönümlenme): kablolu ortamdaki attenuation'ın kablosuzdaki karşılığı. Sinyal mesafenin karesiyle ters orantılı azalır (ekrandan, 00:30:00). Hava koşulları ve gürültü de sinyali bozar.
- 802.11 ortam erişim denetimi (MAC): DCF ve PCF
  - DCF (Distributed Coordination Function): zorunlu MAC yöntemi, CSMA/CA kullanır.
  - PCF (Point Coordination Function): isteğe bağlı (optional), polling (yoklama) mekanizmasıyla çalışır.
- DCF temel erişim yöntemi (ekrandan, 00:50:00)
  - İstasyon hattın boş olup olmadığını dinler.
  - Hat DIFS (DCF Inter-Frame Space) süresi boyunca boşsa iletim moduna geçer.
  - Hat meşgulse, iletim bitene kadar kendi iletimini erteler ve back-off süresi kadar bekler.
  - Back-off sayacı geriye doğru azalır; sıfıra inince iletim yapılır.
  - Zaman, slotlara bölünür; böylece bir istasyonun sürekli baskın olması engellenir.
  - Alıcı, veriyi aldıktan sonra SIFS (Short Inter-Frame Space) kadar bekleyip ACK gönderir. SIFS < DIFS'tir.
  - Çarpışma olursa EIFS (Extended Inter-Frame Space) kadar beklenir.
- Çekişme penceresi (contention window, CW) ve back-off
  - Başlangıçta CW = 31; istasyon 0 ile 31 arasında rastgele bir back-off (BO) değeri seçip geriye sayar.
  - Hat meşgul olunca sayaç durur, kalan değer saklanır; hat yeniden DIFS kadar boş kalınca sayım kaldığı yerden sürer.
  - İletim yapan istasyon bir sonraki sefer yeni bir rastgele değer seçer.
  - Çarpışmada CW büyütülür (31'den 63'e); sonraki çarpışmalarda aralık ikiye katlanarak büyür (0-127, 0-255, ... 1023'e kadar).
  - Bağlantı katmanı bütün denemelere rağmen gönderemezse yapabileceği en uç şey üst katmanları haberdar etmektir.
- RTS/CTS, gizli düğüm (hidden node) ve açıkta kalan düğüm (exposed node)
  - RTS (Request To Send) ve CTS (Clear To Send) kontrol çerçeveleri sıkça kullanılır.
  - Gizli düğüm: A ve C birbirini duyamaz, B ikisini de duyar. İkisi aynı anda B'ye gönderirse B'de çarpışma olur, ama A ve C bunu bilmez.
  - Açıkta kalan düğüm: B'nin A'ya gönderdiğini duyan C, hattı meşgul sanıp D'ye göndermeyi erteler; oysa C-D iletişimi B-A iletişimini bozmayacaktı.
- Servis alanları
  - BSA/BSS (Basic Service Area): kablosuz bağlı birkaç düğümden oluşan temel yapı.
  - ESA/ESS (Extended Service Area): birden fazla temel servis alanının kablolu ya da kablosuz bağlantılarla birleşmesi.
  - Kablosuz ağın her yeri kablosuz değildir; modemden ya da baz istasyonundan sonrası çoğunlukla kablodur.
- Kanal kullanımı (ekrandan, 01:40:00)
  - 2.4000-2.4835 GHz bandı, merkez frekansları 5 MHz aralıklı 13-14 kanala bölünür; her kanalın genişliği 22 MHz'dir.
  - Kanal 1: 2.412 GHz, kanal 13: 2.472 GHz, kanal 14: 2.484 GHz.
  - Kanallar birbiriyle örtüşür; örtüşmeyen kanallar 1, 6 ve 11'dir.
  - Yayılmış spektrum: DSSS (Direct-Sequence) ve FHSS (Frequency-Hopping).
- Protokollerin hız ve menzil karşılaştırması (ekrandan, 01:45:00)
  - 802.11b ve g 2.4 GHz'de, 802.11a 5 GHz'de, 802.11n 2.4 ya da 5 GHz'de, 802.11ac 5 GHz'de çalışır.
  - Veri hızı arttıkça menzil azalır.
  - WPAN (802.15), WLAN (802.11), WMAN (802.16), WWAN (802.16e/802.20) sıralaması.
- Bluetooth ve Zigbee (ekrandan, 01:50:00)
  - Bluetooth: IEEE 802.15.1; 1994'te Ericsson geliştirdi; Bluetooth SIG geliştiriyor; 2.45 GHz (2.402-2.480 GHz); frekans atlamalı yayılmış spektrum; 79 kanal; 10-100 m; 24 Mbps.
  - Piconet (birden fazla Bluetooth cihazı) ve scatternet (piconetlerin birleşimi).
  - Zigbee: IEEE 802.15.4; düşük hız, düşük maliyetli sensörler ve IoT için.
  - HomeRF ve HiperLAN artık pek kullanılmıyor.
- Kablosuz ağ tehditleri (ekrandan, 02:00:00)
  - Dinleme (eavesdropping), yetkisiz erişim (intruder: mesaj gönderme, alma, değiştirme, sahteleme), ele geçirilme (compromised), kimlik doğrulama (credential, intrusion detection), girişim ve jamming (hizmet engelleme saldırısı, DoS) ve fiziksel tehditler.
- Kablosuz ağ güvenliği (ekrandan, 02:05:00)
  - WEP: yalnız veriyi şifreler, başlığı şifrelemez; RC4 kullanır; anahtarı çok zayıftır.
  - WPA: 2003 sonrası; TKIP ile kimlik doğrulama. 2008'den sonra TKIP güvenilmez sayılır.
  - WPA2: şifrelemede AES, kimlik doğrulamada EAP.
- LAN teknolojilerinin karşılaştırması (ekrandan, 02:15:00)
  - 802.3 Ethernet, 802.4 Token Bus, 802.5 Token Ring, FDDI ve WLAN'ın güçlü ve zayıf yönleri tabloda listelendi.

## Hocanın Özellikle Vurguladığı Kısımlar

- SIFS'in DIFS'ten kısa olmasının nedeni
  - Hoca bunu soru olarak sordu: ACK'nın gönderim önceliği normal veri gönderiminden yüksek olsun diye.
  - SIFS, DIFS'e eşit ya da uzun olsaydı başka bir istasyon ACK gönderilmeden hattı alabilirdi; herkes veri gönderir ama ACK'lar gidemezdi.
- Kablosuzda çarpışma tespiti yapılamaz
  - Antenler half-duplex olduğu ve ortam bir hat değil 360 derecelik bir hacim olduğu için çarpışma gönderirken anlaşılamaz; bu yüzden CSMA/CA kullanılır.
- Çarpışma her zaman mümkündür
  - CSMA/CA çarpışma olasılığını azaltır ama ortadan kaldırmaz. İki istasyonun back-off sayacı aynı anda sıfıra inerse çarpışırlar.
- Kanal mantığı
  - Hoca "bu kanal mantığını lütfen bilin" dedi. 2.4 GHz'te örtüşmeyen 3 kanal vardır (1, 6, 11).
- Kablosuz ağ dinlenebilir
  - Kablosuz veri yönsüz yayıldığı için isteyen herkes dinleyebilir; korunmanın yolu şifrelemedir. WEP ve TKIP kullanan ayarlar değiştirilmelidir.
- Saldırı yalnız dinleme ya da değiştirme değildir
  - Verinin karşıya ulaşmasını engellemek (jamming, DoS) de bir saldırıdır.

## Kısa Tekrar Notları

- 802.11: Wi-Fi standardı; görüş hattı gerekmez (NLSP), mobiliteyi ve roaming'i destekler.
- Roaming: farklı baz istasyonları ya da erişim noktaları arasında geçiş.
- Ethernet: CSMA/CD; Wi-Fi: CSMA/CA.
- Half-duplex anten nedeniyle kablosuzda çarpışma tespiti yapılamaz.
- Fading: sinyal mesafenin karesiyle ters orantılı azalır.
- DCF zorunlu (CSMA/CA); PCF isteğe bağlı (polling).
- Hat DIFS boyunca boşsa gönder; meşgulse ertele, back-off say, sıfırda gönder.
- ACK öncesi bekleme SIFS; SIFS < DIFS (ACK önceliği).
- Çarpışma sonrası bekleme EIFS.
- CW başta 31 (0-31 arası rastgele BO); çarpışmada 63'e büyür, sonra katlanarak 1023'e kadar.
- Hat meşgul olunca sayaç donar, sonra kaldığı yerden devam eder; gönderen istasyon yeni rastgele değer seçer.
- Gizli düğüm: birbirini duymayan iki istasyon ortak alıcıda çarpışır.
- Açıkta kalan düğüm: gereksiz yere hattı meşgul sanıp iletimi ertelemek.
- BSA: temel servis alanı; ESA: birden fazla BSA'nın birleşimi.
- 2.4 GHz: 13-14 kanal, 5 MHz aralık, 22 MHz genişlik, örtüşmeyen 1-6-11.
- DSSS ve FHSS yayılmış spektrum yöntemleri.
- Bluetooth 802.15.1, Zigbee 802.15.4.
- WEP (RC4, yalnız veri şifreli) zayıf; WPA (TKIP) 2008'den sonra güvensiz; WPA2 (AES + EAP) daha güvenli.

## Detaylı Açıklamalar

- Kablosuz iletişim ve mobilite
  - Wi-Fi, kablolu iletişimde kullanılana çok benzer protokollerle çalışır; fark, ortamda fiziksel bir kablo olmaması ve verinin antenler arasında hava üzerinden taşınmasıdır. Mobil, sabitlenmemiş ve yönü ya da konumu değişebilen demektir. Hoca bunu evde modemin kapsama alanında odadan odaya dolaşmakla ve cep telefonunun şehir içinde ilerlerken baz istasyonu değiştirmesiyle anlattı. Bir metrobüs yolculuğunda telefon birkaç kez baz istasyonu değiştirir; geçiş anında bağlantı bir iki saniye kopabilir, bir mesaj gecikmeli gelebilir, ama kullanıcı genelde bunu fark etmez. Farklı baz istasyonları arasındaki bu geçişe roaming denir.
  - Kızılötesi uzaktan kumandada verici ve alıcının birbirine bakması gerekir. 802.11'de ise telefon modemi görmese de iletişim kurabilir; GSM'de de çoğu kullanıcı hangi baz istasyonuna bağlı olduğunu bilmez. Buna görüş hattı dışında yayılım (NLSP) denir. Kablolu hatta uzun mesafede sinyal nasıl zayıflıyorsa (attenuation), kablosuzda da antenden uzaklaştıkça sinyal zayıflar; bağlantı göstergesindeki çubukların azalması bunu gösterir.
- CSMA/CD'den CSMA/CA'ya
  - Ethernet'te (802.3) çarpışma hat içinde olduğu için tespit edilebiliyor ve bunun için ayrı bir sinyal bile gönderilebiliyordu. Kablosuzda çarpışmanın fiziksel olarak nerede olacağı bilinemez. Ayrıca maliyet nedeniyle genelde tek anten kullanılır ve anten half-duplex çalışır: zamanın bir diliminde verici, bir diliminde alıcıdır. Bu yüzden gönderirken çarpışmayı dinlemek mümkün değildir. Çözüm, çarpışmadan kaçınmaya (collision avoidance) dayalı yöntemlerdir: zamanlama mekanizmaları ve hattın boş olma ihtimalini sezen yaklaşımlar. Hoca, mesajlaşma ya da video izleme gibi işler için bu yaklaşımın yeterli olduğunu, gecikmeye dayanıksız kritik işler için çift antenli ya da farklı kanallarda çalışan daha pahalı çözümler gerekebileceğini söyledi.
  - Fading, sinyalin mesafenin karesiyle ters orantılı zayıflamasıdır: 1 metrede 4 birim alınan sinyal 2 metrede 1 birime düşer. Mesafenin yanında hava koşulları (ör. yıldırım) gibi fiziksel etkenler de gürültüye ve bozulmaya yol açar.
- DCF'nin çalışması
  - Her istasyon önce hattın boş olup olmadığını dinler. Hat boşsa hemen göndermez, DIFS süresi kadar daha bekler; çünkü kablosuz ortamda dinlendiği anda hat boş görünse de gecikmeli gelen sinyaller olabilir. Hat DIFS boyunca boş kalırsa istasyon iletim moduna geçer. Hat meşgulse istasyon gönderimini erteler ve hat boşalınca back-off süresi kadar bekler. Hoca örnek verdi: hat 3 ms sonra boşalacak, ama istasyonun back-off süresi 500 ms ise istasyon hattı boşaldıktan 497 ms sonra kontrol eder. Bu bekleme süreleri rastgele seçildiği için birden çok istasyon arasında bir rastgelelik doğar ve hepsinin aynı anda göndermesi engellenir. Back-off sayacı sıfıra inince istasyon gönderir.
  - Zaman slotlara bölünür. Bir antene dört cihaz bağlıysa ve hepsi aynı yoğunlukta göndermek isterse her biri zamanın ancak dörtte birini kullanabilir; ama yükler farklı olduğundan (biri kısa bir mesaj, biri büyük bir dosya) slotlama yoğunluğa göre işler.
  - Alıcı, mesajı aldıktan sonra SIFS kadar bekleyip ACK gönderir. SIFS, DIFS'ten kısadır; böylece ACK, yeni bir veri gönderiminden önce hatta çıkar. Çarpışma olursa istasyonlar EIFS kadar bekler: çarpışmanın temizlenmesinin tek yolu herkesin susmasıdır. Hoca bunu aynı anda konuşmaya başlayan 30 kişinin birbirini anlayamaması ve herkesin susup sonra tek tek konuşmasıyla anlattı.
- Zaman çizelgeleri (ekrandan, 00:55:00 ve 01:20:00)
  - Gönderici DIFS bekler ve veriyi gönderir; alıcı veriyi aldıktan sonra SIFS bekler ve ACK gönderir; ardından diğer istasyonlar DIFS bekleyip çekişmeye (contention) başlar. Diğer istasyonların bekleme süresi verinin başından ACK'nın bitişine ve DIFS'e kadar uzanır.
  - İkinci çizelgede ortam DIFS'ten uzun süre boşsa hemen erişim yapılabildiği, meşgul ortamda erişimin ertelendiği (defer access), sonra DIFS (ve daha kısa PIFS, SIFS) aralıklarından sonra çekişme penceresinin başladığı gösterildi. Pencere içinde istasyon bir slot seçer ve ortam boş kaldıkça back-off'u azaltır; sıfıra inince sıradaki çerçeveyi gönderir.
- Üç istasyonlu back-off örneği (ekrandan, 01:25:00)
  - İstasyon 3 önce DIFS bekleyip gönderir. Diğerleri DIFS bekleyip 0-31 arasında rastgele BO seçer: istasyon 1 BO = 10, istasyon 2 BO = 19, istasyon 3 BO = 25. İstasyon 1 önce sıfıra iner ve gönderir; bu sırada istasyon 2'nin sayacı 9'da, istasyon 3'ünki 15'te donar.
  - Sonraki turda istasyon 1 yeni değer seçer (BO = 9), istasyon 2 9'dan devam eder. İkisi aynı anda sıfıra iner ve çarpışır. İstasyon 3 bu sırada 6'da kalmıştır.
  - Çarpışan istasyonlar CW'yi 63'e çıkarır ve 0-63 arasından seçer (istasyon 1 BO = 52, istasyon 2 BO = 43). İstasyon 3 5'ten sayıp sıfıra iner ve gönderir; istasyon 1 46'da, istasyon 2 37'de kalır.
- RTS/CTS, gizli ve açıkta kalan düğüm
  - RTS ve CTS, polling yapılan durumlarda "göndermek istiyorum" ve "gönderebilirsin" anlamına gelen iki kontrol çerçevesidir.
  - Gizli düğümde A ile C birbirinin kapsama alanında değildir; B ikisini de kapsar. A hattı boş görüp DIFS bekleyerek B'ye gönderir, C de aynısını yapar; B'de çarpışma olur ve ikisi de karşı tarafın gönderdiğinden habersizdir. Kablolu ağlarda hat ortak olduğu için böyle bir sorun yoktur.
  - Açıkta kalan düğümde A-B-C-D sırayla yalnız komşularını kapsar. B, A'ya göndermeye başlayınca bunu duyan C hattı meşgul sanıp D'ye göndermeyi erteler; oysa A, C'yi; D de B'yi duymadığı için iki iletişim aynı anda yapılabilirdi.
- Servis alanları
  - Temel servis alanı, kablosuz bağlı birkaç düğümün oluşturduğu yapıdır (ekrandan, 01:35:00). Genişletilmiş servis alanı, birden fazla temel servis alanının kablolu ya da kablosuz bağlantılarla birleşmesidir. Evdeki kablosuz ağ ile bir başkasının evindeki ağın arka planda konuşabilmesi bu sayede olur. Kablosuz bağlantı çoğu zaman yalnız modeme ya da baz istasyonuna kadardır; sonrası kablodur ve oradaki sorunlar da kablosuz iletişimi etkiler (ör. modem IP verir ama internet yoktur).
- Kanallar ve yayılmış spektrum
  - 2.4 GHz bandında merkez frekanslar 5 MHz arayla dizilir, her kanal 22 MHz genişliktedir, bu yüzden kanallar örtüşür. 14. kanal yalnız 12 ve 13 ile örtüşür; hoca bunun daha çok Japonya'da kullanıldığını bildiğini söyledi. DSSS'te iletişim seçilen bir kanal üzerinden sürer; FHSS'te o an daha az yüklü kanal seçilebilir, ardışık çerçeveler farklı kanallardan gidebilir ve alıcı bütün kanalları dinler. Modemin kullandığı kanal arayüzden ayarlanabilir; bazı kanallar bazı ülkelerde yasal değildir.
  - Hız-menzil grafiğinde 802.16 en yüksek hızdadır; 802.11a/g 54 Mbps, 802.11b 11 Mbps; Bluetooth ve HomeRF düşük hız ve kısa menzildedir; 2G en düşük hızdadır. Veri hızı arttıkça menzil azalır.
- Bluetooth ve Zigbee
  - Bluetooth, eski telefonlarda internet yokken cihazlar arası mesajlaşma için bile kullanılmıştır. Piconet ve scatternet bu dönemin Bluetooth ağlarıdır ve artık kullanılmaz. Bugün akıllı saat ve kablosuz kulaklık gibi cihazlarda yaygındır; düşük maliyetli antenler nedeniyle görüntü aktarımı gibi işlerde yavaştır. Zigbee, belirli aralıklarla çok az veri gönderen sensörler (ör. otoparkta yerin dolu ya da boş olduğunu bildiren sensör) için kullanılır.
- Tehditler ve güvenlik
  - Kablosuz veri yönsüz yayıldığından ortamdaki herkes onu alır; kablolu ağı dinlemek için ise fiziksel müdahale gerekir. Yetkisiz bir kişi hatta mesaj gönderebilir, mesajları okuyup değiştirebilir ya da sahte mesaj üretebilir. Önlem olarak kimlik bilgileri ve anahtarlar, saldırı tespiti ve belirli aralıklarla değişen dinamik anahtarlar konuşuldu. Jamming, bütün sinyallerin üzerine çok güçlü bir sinyal bindirerek iletişimi engeller ve DoS saldırısıdır.
  - WEP yalnız veri kısmını şifreler; başlıkta hedef adres olduğu için başlık şifrelenmez ve RC4'ün zayıf anahtarı nedeniyle kolay kırılır. WPA, TKIP ile çalışır; TKIP'nin 2008'den sonra güvenilmez olduğu bilinir. WPA2, AES ve EAP kullanır; kimlik bilgileri oturum boyunca yenilenerek yakalanması zorlaştırılır.
- LAN teknolojilerinin karşılaştırması (ekrandan, 02:15:00)
  - Ethernet basit ve yaygındır ama deterministik değildir ve öncelik mekanizması yoktur; token tabanlı yapılarda bant genişliği garanti edilir, Token Ring'de rezervasyon da yapılabilir; FDDI fiber altyapıyla yüksek hız ve mesafe sağlar; WLAN mobiliteyi getirir ama mesafesi sınırlı, hızı kabloluya göre düşük ve güvenliği daha zayıftır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
