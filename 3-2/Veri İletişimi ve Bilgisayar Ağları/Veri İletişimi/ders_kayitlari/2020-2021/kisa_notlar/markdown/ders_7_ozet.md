# Ders 7 Çalışma Özeti: HDLC Çalışma Mekanizması, IEEE 802 Projesi ve Ethernet (Aloha, CSMA, CSMA/CD)

## Genel Konular

- HDLC'nin üç aşamalı çalışma mekanizması
  - HDLC'de üç çerçeve tipi vardır: I-frame veriyi taşır, S-frame denetim (akış ve hata kontrolü) bilgisini taşır, U-frame bağlantı kurma ve sonlandırma gibi işleyişe dair komutları taşır.
  - Mekanizma üç aşamalıdır: taraflardan biri bağlantıyı kurar; veri, akış ve hata kontrolü bilgisi iki uç arasında aktarılır; taraflardan biri bağlantıyı sonlandırır (ekrandan, 00:10:00).
  - Bağlantıyı başlatan tarafın onu sonlandırması gerekmez. Örneğin A bağlantıyı açıp 1000 paket gönderirken B de 1000 paket göndermeye başlarsa ve A önce bitirirse, bağlantıyı en son işi biten B kapatabilir.
  - Bağlantı kurma U-frame ile yapılır: A bir bağlantı isteği (SABM) gönderir, B kabul ederse UA ile cevap verir, kabul etmezse DM ile reddeder. Sonlandırmada A DISC gönderir, B UA ile onaylar.
- Noktadan noktaya (point-to-point) veri aktarımı ve piggybacking
  - Her I-frame'in denetim alanında 3 bitlik N(S) (gönderilen çerçevenin numarası) ve 3 bitlik N(R) (karşıdan beklenen sıradaki çerçevenin numarası) vardır. Numaralar 0-7 arasında döner, pencere boyutu 7'dir.
  - "I, 0, 1" gibi bir çerçeve "sana 0 numaralı çerçevemi gönderiyorum, senden 1 numaralıyı bekliyorum" anlamına gelir. N(R)=k demek, k-1'e kadar olan çerçeveler alındı demektir.
  - Gönderilen veri çerçevesinin içine onay (ACK) bilgisini koymaya piggybacking denir.
  - Gönderilecek verisi olmayan taraf onayı ayrı bir S-frame (RR, N(R)) ile gönderir (ekrandan, 00:15:00).
- Alıcının meşgul olması: RNR ve RR ile yoklama
  - Alıcı RNR (Receive Not Ready) ile "şu an müsait değilim" der. RNR'nin N(R) alanı yine onay taşır: "3'ü aldım, müsait olunca bana 4'ü gönder" (ekrandan, 00:25:00).
  - Gönderici veri göndermeyi keser ve belli aralıklarla RR, P=1 ile "hazır mısın?" diye sorar. Alıcı hazır olunca RR, 4, F ile cevap verir ve gönderici I, 4, 0 ile devam eder.
- Hata durumu: REJ ile Go-Back-N
  - A, 3, 4 ve 5 numaralı çerçeveleri gönderir, 4 yolda bozulur. B 5'i aldığında 4'ün kaybolduğunu anlar ve S-frame REJ, 4 gönderir.
  - Go-Back-N'de 4 ve sonrasındaki bütün çerçeveler yeniden gönderilir. Selective reject'te yalnız hatalı çerçeve istenir (ekrandan, 00:30:00).
- Çok noktalı (multipoint) yapı: poll ve select
  - Bir birincil (primary) istasyon ve birden çok ikincil (secondary) istasyon vardır. Akışı birincil yönetir. Adres alanına her zaman konuşulan ikincilin adresi yazılır.
  - Poll: birincil RR, P=1 gönderir ve "göndereceğin bir şey var mı?" diye sorar (ekrandan, 00:40:00).
  - İkincil verisini I-frame'lerle gönderir. Son olmayan çerçevelerde F=0, son çerçevede F=1 olur.
  - Birincil RNR, N(R)=2, P=0 ile 0 ve 1 numaralı çerçeveleri aldığını bildirir ve şu an veri almaya hazır olmadığını da söyler.
  - Select: birincil bir ikincile veri göndereceği zaman RNR, P=1 gönderir. İkincil RR ile "hazırım" der. Burada RNR "hazır değilim" anlamında değil, seçim anlamında kullanılır.
- Birleşik (combined) mod
  - Her iki taraf da istediği zaman birincil rolünü üstlenebilir. A, SABM (P=1) ile bağlantı ister, B UA (F=1) ile kabul eder. Bundan sonra P/F bitlerinin önemi kalmaz (ekrandan, 00:50:00).
  - A 0 ve 1 numaralı çerçeveleri gönderir. B piggybacking ile kendi çerçevelerini gönderirken N(R)=2 yazar. A'nın göndereceği veri kalmayınca RR, 3 ile onay verir.
- IEEE 802 projesi ve LAN'lar
  - Yerel ağ protokolleri genelde çok noktalı modda çalışır. Ethernet, Token Bus, Token Ring ve WLAN IEEE 802; FDDI/CDDI ise ANSI standardıdır (ekrandan, 01:15:00).
  - 802.3 Ethernet, 802.4 Token Bus, 802.5 Token Ring, 802.11 Wi-Fi (ekrandan, 01:20:00). Bluetooth ve ZigBee gibi kişisel alan ağı protokolleri ve WiMAX da 802 ailesindedir.
  - Bu protokollerin hepsi HDLC'yi temel alır, alanlarında küçük değişiklikler yapar.
  - 802 projesi, OSI'deki veri bağı katmanını MAC (Media Access Control) ve LLC (Logical Link Control) diye iki alt katmana böler. Amaç LAN protokolleri arasında uyumluluk ve çeviri sağlamaktır (ekrandan, 01:25:00).
- Ortam erişim yöntemleri ve LLC servisleri
  - MAC'te üç yaklaşım vardır: sabit (fixed) tabanlı, çekişme (contention) tabanlı ve jeton (token) tabanlı. Token yapısında yalnız jetonu elinde tutan istasyon iletim başlatabilir.
  - LLC üç servis sunar: onaysız bağlantısız (datagram, ör. uydu yayını), bağlantı yönelimli ve onaylı bağlantısız. <!-- BELİRSİZ: Servis adları altyazıda bozuk ("un-ACK connection" iki kez geçiyor); adlar standart LLC servislerine göre yazıldı, slayt karesi yok. -->
  - LLC PDU'sunda hedef servis erişim noktası (DSAP), kaynak servis erişim noktası, denetim alanı ve bilgi alanı bulunur.
- 802.3 Ethernet, Aloha ve Slotted Aloha
  - Ethernet 1972'de Xerox'ta başlar. Baseband (dijital, Manchester kodlama: 10Base5, 10Base2, 10BaseT) ve broadband (analog, faz kaydırmalı anahtarlama: 10Broad36) olarak iki gruba ayrılır (ekrandan, 01:30:00).
  - Aloha, Hawaii adaları arasında radyo ağıyla veri aktarmak için geliştirildi (1973). Hiçbir erişim denetimi yoktur, istasyonlar istediği an gönderir. Çarpışma (collision) çok olur ve kullanım oranı %18'dir.
  - Slotted Aloha zamanı dilimlere (slot) böler. Kullanım oranı %37'ye çıkar (ekrandan, 01:35:00). %100 olamamasının bir nedeni, istasyonların saatlerinin zamanla senkron kalamamasıdır.
- CSMA (Carrier Sense Multiple Access) çeşitleri
  - Amaç Slotted Aloha'yı iyileştirmektir. Temel fikir: göndermeden önce hattı dinle, boşsa gönder.
  - Derste nonpersistent, 1-persistent ve p-persistent CSMA anlatıldı (ekrandan, 01:45:00). Bekleyen istasyonların hat boşalır boşalmaz aynı anda göndermesi çarpışma üretir. Rastgele bekleme ve ikinci dinleme bu riski azaltır.
  - Rastgele bekleme süresi, birbirine en uzak iki istasyon arasındaki yayılma süresinin katları olarak seçilir.
- CSMA/CD (Collision Detection)
  - İstasyon kanalı dinler; kanal meşgulse tekrar dinler. Kanal boşsa gönderir ve gönderirken dinlemeyi sürdürür (ekrandan, 01:55:00).
  - Çarpışma algılanırsa jamming sinyali gönderilir, istasyon exponential binary back-off algoritmasının verdiği süre kadar bekler ve yeniden dener.
- Ethernet çerçeve yapısı ve sürümleri
  - Çerçeve alanları: Preamble 7 bayt (10101010, senkronizasyon için), SFD 1 bayt (10101011), hedef adres 2-6 bayt, kaynak adres 2-6 bayt, uzunluk 2 bayt, veri 46-1500 bayt, CRC 4 bayt (ekrandan, 02:10:00).
  - Fast Ethernet (802.3u, 802.3y): 10 Mbps'tan 100 Mbps'a. Gigabit Ethernet (802.3z, 802.3ab): Cat5/5e/6/7/8 kablolar, 100 Mbps'tan 1000 Mbps'a. İkisinde de auto negotiation vardır (ekrandan, 02:15:00).
  - 10 Gigabit Ethernet ve 100G Ethernet de 802.3 ailesindedir.
  - Metro Ethernet, Ethernet'i LAN dışına, kampüs, geniş alan ve metropolitan alan ağlarına taşır. Bazı protokollerde kablolar 80-90 km'ye kadar veri iletebilir.
  - Power over Ethernet (PoE), Ethernet kablosu üzerinden veriyle birlikte DC güç de taşır. IP kameralar, güvenlik kameraları ve alev dedektörleri gibi düşük güçlü cihazlarda kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- N(R) değerinin anlamı
  - "Senden k numaralı çerçeveyi bekliyorum" demek, k-1'e kadar olan bütün çerçeveleri aldım demektir. Hoca karışıklık olmasın diye bunu ders boyunca defalarca tekrarladı.
- Piggybacking
  - Veri çerçevesinin içinde onay da göndermek piggybacking'dir. Hoca bu tür bir yapı her görüldüğünde bu kavramın akla gelmesi gerektiğini söyledi.
- Gönderecek verisi olmayan taraf da onay göndermelidir
  - Onay gelmezse gönderici kayan pencereyi ilerletemez. Bu yüzden veri yoksa onay RR ile ayrı gönderilir.
- RNR'nin iki anlamı
  - Noktadan noktaya iletişimde RNR "şu an müsait değilim" demektir. Çok noktalı yapıda P=1 ile gönderilen RNR ise select anlamına gelir. RR, P=1 de poll anlamına gelir.
- Çok noktalı yapıda adres alanı
  - Hangi ikincille konuşuluyorsa onun adresi yazılır. İkincilin cevabında da yine ikincilin adresi yazılır, çünkü diğer taraf her zaman birincildir.
- Çarpışma (collision) ortak ortamın temel sorunudur
  - Çarpışma kullanım oranını düşürür. Çarpışma olunca onay da gelemez, bu yüzden çarpışmayı fark etmek bile zordur. Erişim yöntemlerinin hepsi çarpışmayı azaltmaya çalışır.
- Ethernet minimum çerçeve boyutu
  - Hoca bunu sınav sorusu biçiminde sordu. Hesapta uzunluk alanı her zaman 2 bayt alınmalıdır.

## Kısa Tekrar Notları

- HDLC: I-frame veri, S-frame denetim, U-frame bağlantı yönetimi taşır.
- Üç aşama: bağlantı kur (SABM/UA), veri aktar (I ve S çerçeveleri), bağlantıyı kapat (DISC/UA). Kuran tarafın kapatması gerekmez.
- I-frame'de N(S) gönderilen çerçevenin numarası, N(R) beklenen çerçevenin numarasıdır. 3 bit, pencere boyutu 7.
- Piggybacking: onayın veriyle birlikte gönderilmesi.
- RR: almaya hazırım; RNR: hazır değilim; REJ: şu çerçeveden itibaren yeniden gönder (Go-Back-N).
- Multipoint: RR, P=1 poll; RNR, P=1 select. Son veri çerçevesinde F=1.
- Combined modda iki taraf da birincil olabilir.
- IEEE 802: veri bağı katmanı = MAC + LLC. 802.3 Ethernet, 802.4 Token Bus, 802.5 Token Ring, 802.11 Wi-Fi.
- MAC yaklaşımları: sabit, çekişme ve jeton tabanlı.
- Aloha %18, Slotted Aloha %37 kullanım oranı.
- CSMA: önce dinle, boşsa gönder. Nonpersistent, 1-persistent, p-persistent.
- CSMA/CD: gönderirken dinle; çarpışmada jamming sinyali, sonra exponential binary back-off.
- Ethernet çerçevesi: 7 + 1 + (2-6) + (2-6) + 2 + (46-1500) + 4 bayt.
- Fast Ethernet 100 Mbps, Gigabit Ethernet 1000 Mbps, auto negotiation; Metro Ethernet; PoE.

## Detaylı Açıklamalar

- HDLC'de veri aktarımı örneği
  - A, I, 0, 0 ile 0 numaralı çerçevesini gönderir ve B'den 0'ı beklediğini söyler. B, I, 0, 1 ile kendi 0 numaralı çerçevesini gönderir ve A'nın 0'ını aldığını (1'i beklediğini) bildirir. Bu bir piggybacking örneğidir. A, I, 1, 1 ve I, 2, 1 ile cevap beklemeden iki çerçeve gönderir; kayan pencere buna izin verir. B, I, 1, 3 ile kendi 1 numaralı çerçevesini gönderir ve A'nın 0, 1, 2 numaralı çerçevelerini aldığını bildirir. A'nın gönderecek verisi kalmadığı için S-frame RR, 2 ile B'nin 0 ve 1'ini aldığını söyler (ekrandan, 00:15:00).
  - Derste bir öğrenci, B'nin gönderecek verisi olmasaydı ne olacağını sordu. Hoca, bu durumda B'nin I-frame göndermeyeceğini, yalnız S-frame RR, 1 ile onay vereceğini söyledi.
- Alıcı meşgulken akış
  - B, I, 3, 0 gönderir. A, S-frame RNR, 4, F=1 ile hem 3'ü aldığını hem de şu an müsait olmadığını söyler. B veri göndermeyi bırakır ve RR, 0, P=1 ile "hazır mısın?" diye sorar. A yine RNR, 4 der. Bu bekleme döngüsü birçok kez tekrar edebilir; müsait olmamanın nedeni çarpışma ya da yük olabilir. Sonunda A RR, 4, F=1 ile hazır olduğunu söyler, B de I, 4, 0 gönderir (ekrandan, 00:25:00).
- Çok noktalı yapıda yoklama
  - Birincil, ikincil A'ya RR, P=1 (N(R)=0) gönderir. A, F=0 ile 0 numaralı çerçevesini, F=1 ile son (1 numaralı) çerçevesini gönderir. Birincil RNR, N(R)=2, P=0 ile ikisini doğru aldığını bildirir (ekrandan, 00:40:00).
  - Öğrenci sorusu: F=1 ile son çerçeveyi gönderen A artık veri göndermeyecek mi? Hoca F=1'in yalnız o veri bütününün (ör. 17 çerçevelik bir PDF) bittiğini gösterdiğini söyledi. Sıkıştırılmış ya da şifrelenmiş veri, son çerçeve gelince açılabilir. Aynı bağlantıda başka bir veri (ör. 19 çerçevelik bir resim) gönderilebilir. Bağlantının kapatılması ayrıca U-frame ile yapılır.
  - Öğrenci sorusu: Bu yapı bir veri yolu (bus) mudur? Hoca evet dedi: birincilin gönderdiği sinyal hattın tamamına yayılır, her istasyon adres alanına bakıp çerçevenin kendisine ait olup olmadığını anlar. HDLC yalnız veri bağı katmanında (2. katman) çalışır, switch'li yapılar ise 802 tarafındadır.
- CSMA ailesinin mantığı
  - Saf Aloha'da kimse hattı dinlemeden gönderir, bu yüzden çarpışma çok olur. Slotted Aloha zamanı slotlara böler. Hoca, istasyon başına sabit slot verilmesi örneğinde (dört istasyon, saniyenin dört çeyreği) tek istasyon gönderirken hattın dörtte üçünün boş kaldığını söyledi.
  - CSMA'da hat önce dinlenir. Ancak hat boşaldığı anda bekleyen bütün istasyonlar aynı anda gönderirse yine çarpışma olur. Hoca bunu, karşılaşan iki kişinin aynı yöne kaçarak birbirine yol vermeye çalışmasına benzetti. Rastgele bekleme, istasyonların aynı anda çıkmasını önler. p-persistent yapıda bekledikten sonra hat yeniden dinlenir.
  - Hoca, çok sayıda çarpışmanın hattı tümden kullanılamaz yaptığını zincirleme trafik kazasına benzetti: kazayı temizleyecek araçlar bile trafiğe takılır.
  - Ders sonrası not: Hoca anlatırken çeşitleri karıştırdığını kendisi de söyledi. Standart tanımlar: 1-persistent'te hat boşaldığı an gönderilir (hep birlikte çıkma sorunu bu yöntemindir); nonpersistent'te hat meşgulse rastgele süre beklenip yeniden dinlenir; p-persistent'te hat boşken p olasılıkla gönderilir, aksi halde bir slot beklenip yeniden dinlenir.
  - Ders sonrası not: Slayttaki Slotted Aloha örneği istasyon başına sabit slot veriyor. Standart Slotted Aloha'da slotlar paylaşılır; her istasyon herhangi bir slotun başında gönderebilir. %18 ve %37, kanalın başarılı iletimle geçen en yüksek zaman oranlarıdır ($1/(2e)$ ve $1/e$).
- CSMA/CD akışı
  - Gönderici, kuyuya taş atıp sesini dinleyen biri gibi gönderirken kanalı dinler. Çarpışma algılanınca jamming sinyali hattı temizler. Diğer istasyonlar da dinlerken jamming sinyalini fark eder. Back-off algoritması çarpışan iki tarafa farklı bekleme süreleri üretir. Süre bitince istasyon yine dinleyerek yeniden dener (ekrandan, 01:55:00).
- Ethernet minimum çerçeve boyutu (derste sorulan soru)
  - Hoca slayttaki alanlara göre minimum çerçeve boyutunu 7 + 1 + 2 + 2 + 2 + 46 + 4 = 64 bayt diye topladı (ekrandan, 02:10:00).
  - Ders sonrası not: Hoca uzunluk alanının veri 255 baytı aşmıyorsa 1, aşıyorsa 2 bayt olduğunu söyledi. 802.3'te uzunluk alanı her zaman 2 bayttır; slayttaki "2-6 byte" adres alanlarına aittir. Günümüz Ethernet'inde adresler 6 bayttır ve standart minimum çerçeve 64 bayt, preamble ve SFD hariç 6 + 6 + 2 + 46 + 4 olarak sayılır.
- Slaytlardaki küçük hatalar
  - Hoca, çok noktalı yapı slaytlarında bazı alanlara "000" yazılmasının unutulduğunu derste söyledi.
  - Ders sonrası not: Birleşik mod slaytında ikinci I-frame'in açıklaması "A sends frame 0" diye yazılmış. Bu çerçeve N(S)=001 ve F=1 taşıdığı için A'nın 1 numaralı (son) çerçevesidir; hoca da anlatırken "birinci frame" dedi (ekrandan, 00:50:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
