# Ders 1 Çalışma Özeti

## Genel Konular

- İletişim, telekomünikasyon ve veri iletişimi
  - İletişim (communication), bilginin karşı tarafa iletilmesi ve paylaşılmasıdır. Metin, ses, görüntü ya da video tabanlı olabilir; bilgisayar ortamında hepsinin temeli 0 ve 1 dizileridir.
  - "Tele" Yunanca "uzak" demektir. Telekomünikasyon, seslenme ve görme mesafesinin ötesindeki uzak mesafe iletişimidir (telefon, televizyon, faks, SMS).
  - Trafik tek yönlü olabilir ya da çift yönlü olabilir; çift yönlüde iki taraf aynı anda ya da sırayla konuşur.
  - İletim sayısal ya da analog olabilir. Sayısal iletimde bitler tek tek gönderilir.
- Protokol kavramı
  - Veri iletişimi için donanım (verici/transmitter ve alıcı/receiver) yetmez, iki tarafın ortak bir "dil"e, yani protokole ihtiyacı vardır.
  - Protokol hem donanımda hem yazılımda desteklenmelidir. Benzetme: konuşmada gırtlak donanım, söyleneni anlayıp ona göre davranmak yazılım kısmıdır.
  - Karşı taraf alınan sembolün ne anlama geldiğini bilmiyorsa, mesaj ulaşsa bile buna veri iletişimi denmez.
- İletişimin tarihsel gelişimi
  - Yazı, bilginin birikerek aktarılmasını sağlamıştır ("söz uçar, yazı kalır"). Sözlü aktarımda mesaj kulaktan kulağa bozulur; veri iletişimi gönderilenle alınanın birebir aynı olmasını garanti eden tekniklere bu yüzden ihtiyaç duyar.
  - Uzak mesafe iletişimin ilk teknikleri kablosuzdur (duman, davul, posta güvercini). Kablolu iletişim bakır kabloyla ve telgrafla yaygınlaşmış, telefon da büyük ölçüde telgraf hatları üzerinden gelişmiştir.
  - Güvercinin yolda başına bir şey gelebilmesi gibi ağdaki mesajlar da kaybolabilir; bu yüzden yeniden gönderme mekanizmaları gerekir.
- Veri iletişiminin olmazsa olmaz beş bileşeni (ekrandan, 00:35:00)
  - Message (mesaj): metin, ses, görüntü, video ya da ikili (binary) bir dosya olabilir.
  - Sender (gönderici) ve Receiver (alıcı): bu derste "terminal" (uç birim) olarak anılır; masaüstü bilgisayar simgesiyle çizilir ama telefon, akıllı saat, bulaşık makinesi de olabilir.
  - Medium (ortam): bakır kablo, fiber optik kablo ya da radyo sinyalleri.
  - Protocol (protokol): IEEE gibi standart kuruluşlarınca tanımlanan ortak kurallar.
- Veri iletişiminin özellikleri
  - Delivery (teslim): gönderilen mesaj karşı tarafa ulaşmalıdır; eksik ya da bozuk ulaşan mesaj teslim sayılmaz.
  - Accuracy (doğruluk): veri doğru içerikte, doğru formatta ve doğru sırada ulaşmalıdır.
  - Timeliness (zamanında iletim): veri, protokolün vaat ettiği kabul edilebilir süre içinde ulaşmalıdır.
- Bilgisayar ağlarının avantajları
  - Resource sharing (kaynak paylaşımı): bölümdeki tek yazıcıya bütün hocaların çıktı göndermesi, bulut GPU kullanmak.
  - Bilgi paylaşımı: verinin boyutundan ve tipinden bağımsız iletilmesi.
  - Load balancing/sharing (yük dengeleme): dağıtık sistemlerde talebin sunuculara dağıtılması.
  - Reliability (güvenilirlik): dijital mesajın ulaşma olasılığı fiziksel kargoya göre çok yüksektir.
  - Ekonomiklik ve uzaktaki kişilerle neredeyse gerçek zamanlı iletişim.
- Bilgisayar ağlarını değerlendirme ölçütleri (ekrandan, 01:10:00)
  - Performance: transmit time (gönderme süresi) ve response time (yanıt süresi).
  - QoS: circuit-switched (senkron) ağlarda bit rate, minimum error rate, transmission rate; packet-switched (asenkron) ağlarda maximum packet size, mean packet transfer rate, mean packet error rate, jitter, mean packet transmit delay.
  - Reliability/Availability: MTBF (Mean Time Between Failure), restoring time ve 5-9 kuralı ($\%99{,}999$).
  - Security, Scaleable (yeni bilgisayar katılımına açıklık), Adaptable (yazılım ve donanım uyumu).
- Standartlar
  - De jure: bir kurul ya da kuruluşun üyelerinin bir araya gelip belirlediği standart (ISO, ITU, IEEE, TSE).
  - De facto: bir firmanın ürününden yayılıp herkesin uymak zorunda kaldığı standart (QWERTY klavye dizilimi, VHS, PDF, gömlek düğmelerinin tarafı).
- Bilgisayar ağlarının sınıflandırılması (ekrandan, 01:20:00)
  - İlk bilgisayar ağı ARPANET'tir (1970'ler).
  - İletim tekniğine göre: broadcast (bir gönderen, N alıcı) ve peer-to-peer (P2P, bir gönderen, bir alıcı).
  - Boyuta göre: PAN (< 10 m), LAN (< 100-200 m), CAN (< 1-5 km), MAN, WAN. İnternet özelleşmiş bir WAN'dır.
- Topolojiler (ekrandan, 01:25:00)
  - Bus: tek ortak hat; erişimi yöneten primary ve ona uyan secondary cihazlar; iki cihaz aynı anda gönderirse collision (çarpışma) olur; hat koparsa ağ bölünür.
  - Star: her terminal tek bir aktif elemana (switch, hub) bağlıdır.
  - Tree: star topolojilerinin kademeli (cascade) bağlanması.
  - Ring: uçları birleştirilmiş bus; bir noktadan kopsa da veri öbür yönden gidebilir.
  - Mesh: her terminal diğer bütün terminallere bağlıdır; kablolama çok karmaşıktır ama bir bağlantının kopması iletişimi bozmaz.
  - Hybrid: farklı topolojilerin bir arada kullanılması; geçiş noktasındaki eleman iki topolojiyi de desteklemelidir.
- İletim modları
  - Simplex: tek yönlü (mouse, barkod okuyucu).
  - Half-duplex: iki yönlü ama aynı anda değil (telsiz); aynı anda konuşulursa çarpışma olur.
  - Duplex (full-duplex): iki taraf aynı anda gönderebilir (telefon).
- Adresleme modelleri (ekrandan, 01:40:00)
  - Broadcast (örnek: TV yayını): herkese gönderilir, dinlemeseniz de veri size ulaşır.
  - Multicast (örnek: canlı video yayını): yalnız abone olan, listeye eklenen adreslere gönderilir.
  - Anycast (örnek: DNS): bir adres grubundaki uygun alıcılara gönderim.
  - Unicast: tek bir alıcıya gönderim, mektup gibi.
- Veri akışı kavramları (ekrandan, 01:50:00)
  - Simetrik (iki yönde benzer yoğunluk, görüntülü görüşme) ve asimetrik (bir yön çok daha yoğun) iletim.
  - bps (bit per second) ve Bps (byte per second); önekler: kilo (k), Mega (M), Giga (G), Tera (T), Peta (P), Exa (E), Zetta (Z), Yotta (Y).
  - Throughput: karşı tarafa belli miktarda veri ulaştırmak için gerçekte ne kadar veri göndermek gerektiği.
  - Response time: gönderme, yolda geçen süre, karşı tarafın değerlendirmesi ve yanıtın dönmesi toplamı.
  - Jitter: tıkanıklık ve rotalama sorunları yüzünden gecikmenin ortalamadan sapması.
- OSI referans modeli (ekrandan, 02:05:00)
  - ISO tarafından geliştirilmiş (slaytta "ISO - 1984") de jure bir standarttır. Hiçbir ağ kartında birebir uygulanmaz, ideal bir kategorilendirme modelidir; ama katmanlarda anlatılan teknikler gerçek hayatta kullanılır.
  - Yedi katman: Application, Presentation, Session, Transport, Network, Data Link, Physical.
  - Gruplar: Application, Presentation, Session "user support"; Transport servis katmanı; Network, Data Link, Physical "network support" katmanlarıdır.
  - Encapsulation: her katman üstten aldığı veriye header ekler; Data Link katmanı ayrıca hata kontrolü için trailer ekler; Physical katman bitleri iletir; alıcı tarafta paketler matruşka gibi açılır.
  - Ara düğümlerde (hop) yalnız alt üç katman çalışır; üst katmanlar karşı uçla doğrudan konuşuyormuş gibi (peer-to-peer) davranır (ekrandan, 02:10:00).
- OSI katmanlarının görevleri
  - Physical: bit dizilerinin bir sonraki eşe elektromanyetik dalgalarla iletilmesi; genlik, frekans, faz gibi sinyal özellikleri; bağlantı başlangıç ve bitiş sinyalleri.
  - Data Link: mesajı frame'lere bölmek, sıralı göndermek, ACK ile hata ya da kayıp durumunda yeniden iletim, header ve trailer eklemek (başlangıç-bitiş noktaları; header'da gönderici adresi, alıcı adresi, sıra bilgisi), MAC adresi, akış kontrolü, hata kontrolü, senkron/asenkron çalışma. LAN'da LLC ve MAC alt katmanlarına ayrılır (IEEE 802). Gönderici ve alıcı aynı ağdadır (ekrandan, 02:20:00).
  - Network: paketlerin (package/datagram) kaynaktan hedefe doğru rotadan iletimi, mantıksal adresleme (IP), rotalama (router, routing tablosu), mantıksal-fiziksel adres dönüşümü, multiplexing; bağlantılı ya da bağlantısız anahtarlama (ekrandan, 02:30:00).
  - Transport: veriyi segmentlere bölen ilk katman; uygulamalar arası iletişim, port ve soket (servis erişim noktası), sıra numarasıyla yeniden birleştirme, bağlantılı ve bağlantısız servisler.
  - Session: süreklilik ve senkronizasyon, bağlantı tipinin (half-duplex, duplex) seçimi, parola ve oturum açma doğrulaması, alt oturumlar, checkpoint, graceful close (ekrandan, 02:35:00).
  - Presentation: farklı formatlar arası birlikte çalışabilirlik (interoperability), şifreleme/şifre çözme, sıkıştırma/açma.
  - Application: kullanıcı arayüzü sunan ağ uygulamaları (e-posta, dosya aktarımı, uzak masaüstü, tarayıcı, video).
- TCP/IP modeli ile karşılaştırma
  - Physical + Data Link → Network Access; Network → Internet; Transport → Transport; Session + Presentation + Application → Application katmanı.
  - Başka katmanlı modeller de vardır; modeller yalnız kategorilendirmede ayrılır, kullanılan algoritma ve protokoller aynıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ders bir terminoloji dersidir
  - Her derste onlarca yeni kavram geçer. Kavramın sözlük anlamı değil, kafada canlanan yöntem, algoritma ve teknik önemlidir. Sınavlardaki eksiklerin önemli bir kısmı kavramların iyi anlaşılmamasından kaynaklanır.
- Veri iletişiminin beş bileşeni
  - Message, sender, receiver, medium ve protocol her yıl sınavlarda sorulur.
  - Protokol yoksa, mesaj ulaşsa bile veri iletişimi olmaz.
- Multicast ile broadcast farkı ve anycast örnekleri
  - Hoca bu farkın ve "hangisi anycast'e örnektir" türü soruların sınavda mutlaka geldiğini söyledi.
- 5-9 kuralı yüksek görünse de bit bazında o kadar yüksek değildir
  - $\%99{,}999$ başarı, yaklaşık her 100.000 bitte bir hata demektir. Bir bitlik hata bile tüm paketin yeniden gönderilmesini gerektirebilir.
- Throughput kavramı ders boyunca kullanılacak
  - "Karşı tarafa 100 MB ulaştırmak için kaç MB göndermem lazım?" sorusu throughput'u tanımlar. Kablosuz kaynaktan uzaklaşınca hız değil, hata oranı yüzünden throughput düşer.
- OSI modeli ideal bir modeldir
  - Gerçekte uygulanan TCP/IP'dir; ama katmanlarda anlatılan teknikler gerçek tekniklerdir, OSI yalnızca onları kategorilendirir.

## Kısa Tekrar Notları

- Telekomünikasyon = uzak mesafe iletişimi; temeldeki veri her zaman 0 ve 1'dir.
- Beş bileşen: message, sender, receiver, medium, protocol.
- Üç özellik: delivery, accuracy, timeliness.
- Avantajlar: kaynak paylaşımı, bilgi paylaşımı, yük dengeleme, güvenilirlik.
- Değerlendirme: performans (transmit/response time), QoS, güvenilirlik (MTBF, restoring time, 5-9), güvenlik, ölçeklenebilirlik, uyarlanabilirlik.
- De jure = kurul kararı (ISO, ITU, IEEE); de facto = piyasadan yayılan (QWERTY, PDF).
- Boyut: PAN < 10 m, LAN < 100-200 m, CAN < 1-5 km, sonra MAN ve WAN.
- Topolojiler: bus, star, tree, ring, mesh, hybrid.
- İletim modları: simplex, half-duplex, duplex.
- Adresleme: broadcast (TV), multicast (canlı yayın), anycast (DNS), unicast (tek alıcı).
- bps küçük b = bit, Bps büyük B = byte; iletim bit, depolama byte ile ölçülür.
- Throughput, response time, jitter.
- OSI: 7 katman; DLL'de veri birimi frame, Network'te paket, Transport'ta segment.
- Encapsulation: her katman header ekler, Data Link ayrıca trailer ekler.
- TCP/IP: Network Access, Internet, Transport, Application.

## Detaylı Açıklamalar

- Veri iletişimi neden protokole dayanır
  - Bir mesajın karşı tarafa ulaşması tek başına yetmez. Hoca, dersi kimsenin bilmediği bir dilde anlatsaydı öğrencilerin derse bağlanıp hiçbir şey anlamayacağı örneğini verdi: ortam ve alıcı vardır ama ortak dil yoktur. Bilgisayar iletişiminde bu ortak dil protokoldür. Protokolün donanım tarafı sinyali üretip alabilmek, yazılım tarafı alınan sinyali yorumlayıp ona göre davranmaktır.
- 5-9 kuralının bit bazında anlamı
  - Güvenilir sayılan bir ağın gönderilen bitlerin $\%99{,}999$'unu doğru iletmesi beklenir. Hata oranı $10^{-5}$ olduğundan ortalama $1/10^{-5} = 100.000$ bitte bir hata olur. Bu 100 kilobit, yani $100.000/8 = 12.500$ bayt, kabaca 12,5 KB eder. Fotoğrafların megabayt, sıkıştırılmış dosyaların gigabayt boyutunda olduğu düşünülünce bu sık bir hatadır. Kullanıcı hatayı fark etmez, çünkü hatalı ya da kayıp veri saniyenin altında süreler içinde tekrar tekrar gönderilir.
  - Ders sonrası not: hoca hesabı "12 kilobayt" diye verdi, ardından "kabaca her 15 kilobaytta bir bitlik hata" dedi. Hesabın sonucu yaklaşık 12,5 KB'tır.
- Throughput ile hız arasındaki fark
  - 100 MB'lık veri 1 MB'lık parçalarla gönderilirken bazı parçalar bozuk ya da hiç ulaşmazsa yeniden gönderilir. Karşı tarafta sonunda yine 100 MB oluşur ama ağda örneğin 150 MB'lık trafik oluşmuş olur. Gönderilen ile alınan miktar birbirine yakınsa throughput yüksek, uzaksa düşüktür. Modemden uzaklaşınca ya da bodrum katta mobil sinyal zayıfken gönderme hızı aynıdır; sinyal zayıfladığı (attenuation) için hata ve yeniden iletim artar, throughput düşer.
- Neden iletimde bit, depolamada byte kullanılır
  - Bellekte (RAM, SSD, disk) adreslenebilen en küçük birim bayttır; tek bir bitin adresi yoktur. Bu yüzden boolean bile bir baytta tutulur ve dosya boyutları bayt ile ifade edilir. İletimde ise veri bit bit gönderilir, hatalar "7. bitte hata" diye bit düzeyinde konuşulur ve parite gibi kontroller bitlerdeki 1 sayısına bakar; bu yüzden iletim hızı bps ile ölçülür.
- Topolojilerde sayılar
  - Tree örneği: 50 portlu bir switch'in bir portuna ikinci bir switch bağlanırsa $49 + 50 = 99$ bilgisayarlık ağ kurulur.
  - Mesh örneği: 50 cihazlı bir mesh ağda her cihazdan 49 kablo çıkar. Ders sonrası not: hoca toplamı "50 x 49" diye verdi; her kablo iki cihaz arasında ortak olduğundan farklı kablo sayısı $50 \cdot 49 / 2 = 1225$'tir.
- OSI'de katmanlar arası akış
  - A'daki bir mesajlaşma uygulaması mesajı Application katmanından aşağı verir. Her katman kendi işini yapıp önüne header ekler, Data Link katmanı ayrıca sonuna trailer ekler, Physical katman bitleri ortama verir. B tarafında katmanlar header'ları sırayla açarak mesajı Application katmanına ulaştırır. A ile B farklı ağlardaysa veri santraller ve router'lar gibi ara düğümlerden (hop) geçer. Her hopta Physical, Data Link ve Network katmanları komşu düğümle konuşur; Transport ve üstündeki katmanlar ise doğrudan B ile konuşuyormuş gibi davranır.
  - Session katmanındaki checkpoint örneği: 300 GB'lık bir aktarım 147. GB'ta koparsa ve son checkpoint 145. GB'ta atılmışsa, bağlantı yeniden kurulduğunda yalnız 2 GB'lık kısım tekrar gönderilir.
  - Ders sonrası not: hoca OSI modelini önce IEEE'nin modeli diye andı, sonra ISO diye düzeltti. Slaytta da "ISO - 1984" yazıyor; OSI modeli ISO'nun standardıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
