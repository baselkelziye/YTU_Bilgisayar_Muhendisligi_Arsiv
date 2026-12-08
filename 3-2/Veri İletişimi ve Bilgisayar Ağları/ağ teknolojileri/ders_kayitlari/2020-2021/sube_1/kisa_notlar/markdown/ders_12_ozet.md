# Ders 12 Çalışma Özeti: UDP, RPC, RTP ve TCP Protokolleri

## Genel Konular

- İnternetin transport katmanı protokollerine genel bakış
  - Transport katmanının teorik tasarım ölçütlerinden sonra bu derste pratikteki karşılıklarına geçilir. Konu sırası slayttan: Introduction to UDP, Remote Procedure Call, Real-Time Transport (ekrandan, 00:05:00).
  - Connectionless tarafta UDP ve onun üzerine kurulu RTP vardır. Connection-oriented tarafta TCP vardır.
- UDP (User Datagram Protocol)
  - Slayttaki tanım: "UDP is a shim over IP; header has ports (TSAPs), length and checksum" (ekrandan, 00:10:00). IP'nin üstünde çok ince bir katmandır.
  - Başlık 32 bitlik iki satırdır, toplam 8 byte: Source port (16 bit), Destination port (16 bit), UDP length (16 bit), UDP checksum (16 bit) (ekrandan, 00:10:00).
  - Port, transport service access point'in (TSAP) TCP/IP'deki adıdır. 16 bit olduğu için 0 ile 65535 arasında değer alır. Port, hosttaki bir prosesi iletişim uç noktasıyla ilişkilendirir.
  - UDP length başlık ve verinin toplam boyutudur. En küçük değeri 8'dir (yalnız başlık), üst sınırı 16 bitle belirlenir.
  - Checksum, IP header checksum'u gibi 1'e tümleyen (one's complement) aritmetikle hesaplanır. Alıcı checksum alanını da hesaba katar ve sonucun sıfıra denk gelmesini bekler. Veri doğruluğu önemli değilse checksum hesaplanmayıp 0 bırakılabilir.
  - IP başlığındaki protokol alanında 17 değeri UDP'yi gösterir.
  - Sıra numarası yoktur, oturum (session) mantığı yoktur, UDP fragmentation yapmaz. Bir datagramın alt katmanın tek seferde taşıyabildiği frame boyutuna sığması idealdir; UDP üstündeki protokollerin çoğu datagramın tek parça geldiğini varsayar.
  - Flow control, congestion control ve hata durumunda yeniden gönderme yoktur. Gerekirse bunları UDP üstündeki protokol (ör. RTP, RPC) kendisi gerçekler.
  - Tek soru, tek cevap gerektiren işler için uygundur. En net örnek DNS'tir: bir adın IP adresi sorulur, cevap alınır, iş biter.
- RPC (Remote Procedure Call)
  - Slayttaki tanım: RPC, uygulamaları ağ üzerinden alışılmış prosedür çağrısı soyutlamasıyla bağlar. Stub'lar parametreleri ve sonuçları bir mesaja paketler. "UDP with retransmissions is a low-latency transport" (ekrandan, 00:20:00).
  - Nesne yönelimli dillerde aynı kavrama RMI (Remote Method Invocation) denir; aralarında mantık farkı yoktur.
  - Bir fonksiyon çağrısı tek seferde argüman gönderip tek seferde sonuç almaktır. Bu yüzden connectionless UDP yapısına birebir oturur.
  - Programcı soket, connect, send, receive ayrıntılarıyla uğraşmaz. İstemci ve sunucu tarafındaki stub'lar parametreleri ağda taşınabilir biçime çevirir ve gelen parametreleri yerel fonksiyona aktarır. Programcı yalnız arayüz şablonunu (fonksiyon adı, parametreleri, dönüş tipi) yazar; istemci ve sunucu kodu bundan üretilir.
  - Zorluklar: C'deki pointer karşı tarafta anlamsızdır, çünkü yerel bir adrestir. Gösterdiği bölgenin kendisi gönderilmelidir. Pointer'ın sınırı da bilinmez; diziler boyutuyla birlikte gönderilir. Amaç yerel veri görüntüsünü uzak sistemde yeniden kurmaktır.
  - Ne kadar az veri taşınırsa uzaktan çağrı o kadar verimli olur. Paket kaybına karşı yeniden gönderme kullanıcıya görünmeden yapılmalıdır. RPC genelde güvenilir ve hızlı ağlarda kullanılır.
- RTP (Real-Time Transport Protocol)
  - Kendisi bir transport protokolüdür ama UDP üzerine kurulur. Kernel'da değil, kullanıcı alanında (user space) bir kütüphane olarak çalışır. Çoklu ortam uygulamasının verisi RTP payload'una çevrilir, önüne RTP header eklenir ve UDP ile gönderilir.
  - Canlı video konferans ve isteğe bağlı (on demand) video akışı gibi uygulamalarda kullanılır. Ağ düzgünken paketler arka arkaya akar; RTP'nin katkısı kayıp, gecikme ve hata olduğunda ortaya çıkar.
  - Başlık alanları (ekrandan, 00:30:00): Ver., P, X, CC, M, Payload type, Sequence number; Timestamp; Synchronization source identifier; isteğe bağlı Contributing source identifier'lar.
  - Version: sürüm farklarının yorumlanması için. P (padding): paketin 32 bitin katına tamamlanıp tamamlanmadığı. X: extension header var mı. CC: katkıda bulunan kaynak sayısı. M (marker): anlamı uygulamaya ve payload type'a bağlıdır (ör. videoda bir key frame başlangıcı).
  - Sequence number 16 bittir. Stream içindeki parçanın sırasını verir. Synchronization source identifier paketin hangi kaynağa ve stream'e ait olduğunu belirtir. Contributing source identifier'lar karıştırılmış (mix) stream'lerdeki diğer kaynakları gösterir.
  - Timestamp senkronizasyon ve jitter gözlemi için kullanılır.
  - RTCP (RTP Control Protocol) yönetim işleri için kardeş protokoldür. Akışı başlatma, kesinti ve jitter durumunda müdahale gibi kontrol mesajları içerikle aynı yoldan (in-band) gider.
- Jitter ve alıcı tamponu
  - Jitter, gecikmenin ortalama değerinden sapmasıdır.
  - Slayt örneği (ekrandan, 00:40:00): paketler kaynaktan sabit hızla çıkar, tampona değişken hızla gelir, tampondan yine sabit hızla alınıp oynatılır. 8 numaralı paketin ağ gecikmesi tamponun karşılayabileceğinden büyük olduğu için 7'den sonra oynatmada boşluk (gap in playback) oluşur.
  - Tampon sonsuz değildir; zaman açısından da sınırı vardır. Canlı yayında bir frame'in geçerlilik süresi iki frame arası kadardır.
  - Düşük jitter'da gecikmeler bir değer etrafında toplanır, küçük tampon yeter. Yüksek jitter'da gecikmeler geniş dağılır. Alıcı timestamp ve geliş zamanıyla jitter'ı gözlemleyip tamponu ayarlar; paket kaçırılırsa timestamp ve sequence number ile yeniden senkronize olur.
- TCP servis modeli ve portlar
  - TCP, güvenilmeyen IP üzerinde güvenilir bir byte stream sağlar; "the workhorse of the Internet" (ekrandan, 00:50:00).
  - 0-1023 arası portlar well-known portlardır; listesi IANA'dadır.
  - Slayttaki tablo (ekrandan, 00:50:00): 20, 21 FTP (dosya aktarımı); 22 SSH (uzaktan giriş, Telnet'in yerine); 25 SMTP (e-posta); 80 HTTP (web); 110 POP-3 ve 143 IMAP (uzaktan e-posta erişimi); 443 HTTPS (SSL/TLS üzerinden HTTP); 543 RTSP (medya oynatıcı kontrolü); 631 IPP (yazıcı paylaşımı).
  - FTP'nin iki portu vardır: biri kontrol, biri veri. Kontrol bilgisi out-of-band gider.
  - TCP byte çözünürlüğünde bir stream oluşturur. Gönderici 4 ayrı 512 byte'lık segment yollasa bile alıcı uygulama bunları tek 2048 byte'lık parça olarak da byte byte da okuyabilir.
- TCP segment başlığı (ekrandan, 00:55:00)
  - Source port, Destination port; Sequence number; Acknowledgement number; TCP header length, bayraklar (CWR, ECE, URG, ACK, PSH, RST, SYN, FIN), Window size; Checksum, Urgent pointer; Options (0 veya daha fazla 32 bitlik kelime); Data (isteğe bağlı).
  - TCP header length 4 bittir; değer 4 ile çarpılarak byte cinsinden uzunluk bulunur, çünkü başlık 32 bit sınırına oturtulmuştur.
  - Window size 16 bittir ve teorideki sliding window'un pratik karşılığıdır: alıcının ne kadar veri alabileceğini söyler.
  - CWR ve ECE congestion ile ilgilidir. URG ve urgent pointer acil veriyi gösterir; PSH verinin tamponda bekletilmeden uygulamaya verilmesini ister. ACK, segmentte acknowledgement bulunup bulunmadığını gösterir. RST sorunlu bağlantıyı sıfırlar. SYN (synchronize) bağlantı isteği, FIN (finish) bağlantı sonlandırma içindir.
  - TCP başlığı her zaman vardır, ama arkasında veri olmayabilir (ör. bağlantı kurma mesajları).
- TCP bağlantı kurma ve sonlandırma
  - Three-way handshake ile iki taraf başlangıç sıra numaralarını değiş tokuş eder. İstemci SEQ = x gönderir, sunucu ACK = x + 1 ile döner; sunucunun SEQ = y değeri istemci tarafından ACK = y + 1 ile onaylanır. Gerçekte beklenen bir sonraki numara gönderilir.
  - İki taraf aynı anda bağlantı açarsa (simultaneous open) 6 değil 4 mesaj yeter.
  - Bağlantı full duplex'tir ama TCP onu iki ayrı simplex gibi düşünür; her yön ayrı ayrı FIN ve ACK ile kapatılır.
  - Kontrol paketleri de kaybolabilir. Bu yüzden FIN WAIT 1, FIN WAIT 2 gibi bekleme durumları ve TIME WAIT (tüm paketlerin ağdan silinmesini bekleme) vardır.
- TCP durum makinesi
  - Slayttaki 11 durum (ekrandan, 01:10:00): CLOSED, LISTEN, SYN RCVD, SYN SENT, ESTABLISHED, FIN WAIT 1, FIN WAIT 2, TIME WAIT, CLOSING, CLOSE WAIT, LAST ACK.
  - Diyagramda düz çizgi istemcinin, kesikli çizgi sunucunun normal yoludur; açık renkli çizgiler olağan dışı olaylardır. Geçişler "neden/eylem" biçiminde etiketlenir (ekrandan, 01:20:00).
- TCP sliding window ve flow control (ekrandan, 01:25:00)
  - Alıcı tamponu 4 KB'tır. 2K SEQ=0 gelir, ACK=2048 WIN=2048 döner. 2K SEQ=2048 gelir, tampon dolar, ACK=4096 WIN=0 döner ve gönderici bloklanır. Uygulama 2K okuyunca ACK=4096 WIN=2048 gider. Gönderici 1K SEQ=4096 yollar.
  - ACK + WIN göndericinin sınırıdır. TCP'de acknowledgement'lar byte cinsindendir.
  - Window 0 iken gönderici window probe ve urgent veri gönderebilir; pencere açıldı mesajı kaybolursa kilitlenme böyle önlenir.
- Silly window syndrome ve delayed acknowledgement
  - Uygulama tek byte okuyup alıcı hemen 1 byte'lık pencere duyurursa 20 byte IP + 20 byte TCP başlığıyla tek byte'lık yer bildirilmiş olur. Verim çok düşer.
  - Çözüm, pencere güncellemesini bir süre geciktirmektir (delayed acknowledgement): en az anlamlı bir miktar yer açılınca bildirilir.
- TCP zamanlayıcı yönetimi (ekrandan, 01:30:00)
  - LAN'da RTT küçük ve düzenlidir (mikrosaniye ölçeği, dar dağılım). İnternette RTT büyük ve değişkendir (milisaniye ölçeği, geniş dağılım).
  - TCP retransmit zamanlayıcısını segment RTT'lerinden kestirir; ortalamayı ve sapmayı izler. Timeout, ortalama artı 4 kere sapma olarak ayarlanır. Ortalama, üstel ağırlıklı hareketli ortalama (EWMA) ile güncellenir.
- TCP congestion control
  - Congestion control'ün temelleri (denge noktası, fairness eğrisi, additive/multiplicative artış ve azalma) önceki derste anlatıldı. TCP additive increase, multiplicative decrease (AIMD) kullanır.
  - TCP Tahoe ve TCP Reno'nun grafikleri testere dişi biçimindedir; derste ikisinin farkı, düşüşte pencerenin nereye indiği üzerinden kısaca anıldı. Ayrıntılar slaytlara bırakıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- UDP'nin protokol numarası 17'dir.
  - IP başlığındaki protokol alanında 17 görülürse paket UDP taşıyor demektir.
- UDP'de flow control, congestion control ve yeniden gönderme yoktur.
  - Bu ihtiyaçlar varsa UDP üstündeki protokolde (RTP, RPC) gerçeklenir. UDP yine de DNS ve RPC gibi tek soru-tek cevap işleri için biçilmiş kaftandır.
- RTCP'deki "TCP", Transmission Control Protocol değildir.
  - RTCP, real-time transport'un kontrol protokolüdür. Sorularda kafa karıştırabilir.
- RTP header'ında sequence number ve timestamp en önemli alanlardır.
  - UDP connectionless olduğu için sıra ve bütünlük ancak bu alanlarla kurulur.
- TCP byte stream'dir; çözünürlük byte'tır.
  - Uygulama karşıdan gelen veriden tek byte bile okuyabilir. Acknowledgement'lar da byte cinsindendir.
- TCP başlığındaki sequence ve acknowledgement number çok önemlidir.
  - Sıra, alınan ve beklenen veri bunlarla takip edilir.
- Pratikte beklenen bir sonraki numara onaylanır.
  - Three-way handshake'te x için x + 1 döner. Teorideki "son alınanı onaylama" ile pratik arasındaki farktır.
- Kontrol paketleri istisna değildir.
  - FIN, ACK ve pencere güncellemesi de kaybolabilir; bekleme durumları ve window probe bu yüzden vardır.
- Kapanmış bir bağlantıya ait paket bir süre sonra hâlâ gelebilir.
  - Bu bekleme süresi saldırılar için bir zaman penceresi de açar. SYN isteklerini sürekli gönderme ya da bağlantı açıp boş bekleme, sunucunun kaynaklarını tüketmeye yönelik saldırılardır.

## Kısa Tekrar Notları

- UDP başlığı 8 byte: source port, destination port, length, checksum (her biri 16 bit).
- Port 16 bit: 0-65535. Well-known portlar 0-1023.
- UDP protokol numarası 17. Checksum 1'e tümleyen; istenirse 0 bırakılır.
- UDP: sıra numarası yok, fragmentation yok, flow/congestion control yok, yeniden gönderme yok.
- DNS ve RPC, UDP'nin tipik kullanımıdır.
- RPC ve RMI aynı fikir; stub'lar parametre ve sonuçları paketler. Pointer aktarımı sorunludur.
- RTP: UDP üzerinde, user space'te kütüphane; sequence number (16 bit), timestamp, SSRC, CSRC.
- RTCP: RTP'nin kontrol protokolü, in-band.
- Jitter: gecikmenin ortalamadan sapması. Alıcı tamponu jitter'ı emer; çok geciken paket oynatmada boşluk yaratır.
- TCP: güvenilir byte stream. Port tablosu: FTP 20/21, SSH 22, SMTP 25, HTTP 80, POP-3 110, IMAP 143, HTTPS 443, RTSP 543, IPP 631.
- TCP header length × 4 = byte cinsinden başlık uzunluğu.
- Bayraklar: CWR, ECE, URG, ACK, PSH, RST, SYN, FIN.
- Handshake: SEQ = x, ACK = x + 1; SEQ = y, ACK = y + 1. Simultaneous open 4 mesaj.
- Kapatma her yön için ayrı FIN/ACK. 11 durum, TIME WAIT paketlerin ölmesini bekler.
- Sliding window: ACK + WIN göndericinin sınırı. WIN = 0 iken window probe gönderilebilir.
- Silly window syndrome: tek byte için 40 byte başlık; çözüm delayed acknowledgement.
- Timeout = ortalama RTT + 4 × sapma; ortalama EWMA ile güncellenir.
- TCP congestion control: AIMD; Tahoe ve Reno.

## Detaylı Açıklamalar

- UDP'nin yeri ve sınırları
  - UDP, IP'nin sunduğu connectionless hizmetin üstüne yalnız port bilgisi, uzunluk ve checksum ekler. Port, transport katmanının ağ katmanından gelen veriyi hangi prosese vereceğini ve bir prosesten geleni nereye göndereceğini belirlemesini sağlar. Sıra numarası olmadığı için gelen datagramlar birbiriyle ilişkilendirilemez; her datagram kendi başına bir birimdir. IP parçalama ve birleştirme yapsa da UDP için ideal olan, datagramın data link katmanının bir seferde taşıyabildiği boyuta sığmasıdır. UDP üstüne kurulan protokollerin çoğu parçalanmış datagramlarla uğraşmaz.
  - Bu sadelik bir eksiklik değil, bir tercih. Tek hamlelik işlerde (DNS sorgusu gibi) bağlantı kurmanın maliyeti gereksizdir. Bir fonksiyon çağrısı da aynı yapıdadır: argümanlar bir kerede gider, sonuç bir kerede döner. Bu yüzden RPC de UDP'ye uygundur.
- RPC'nin soyutlaması
  - RPC'de programcının ağ programlamasının ayrıntılarında boğulmaması, kendi problemine odaklanması amaçlanır. Slayttaki şemada (ekrandan, 00:20:00) istemci CPU'sunda Client ve Client stub, sunucu CPU'sunda Server stub ve Server vardır. Adımlar: (1) istemci, client stub'ı çağırır; (2) stub mesajı işletim sistemine verir; (3) mesaj ağ üzerinden gider; (4) sunucunun işletim sistemi mesajı server stub'a verir; (5) server stub sunucu prosedürünü çağırır. Stub'lar RPC/RMI paketinde hazır gelir.
  - Pointer ve sınırı belli olmayan bellek bölgeleri, uzak çağrının en zor yanıdır. Taşınan veri arttıkça iletim süresi hesaplamadan kazanılanı yer. Kayıplar kullanıcıya görünmeden yeniden gönderimle telafi edilir. Tekrar çalıştırılmasında sakınca olmayan bir işte istek, cevap gelene kadar beklemeden tekrar tekrar gönderilebilir; bunun mantıklı olup olmadığı tartışmaya açıktır.
- RTP ve jitter
  - RTP, UDP'nin kayıp, sıra ve zamanlama eksiklerini çoklu ortam uygulamaları için hazır bir kütüphanede toplar. Birden fazla kaynaktan gelen ses ve görüntü stream'leri tek bir UDP akışına çevrilir; hangi kaynağa ait olduğu SSRC ile, stream içindeki yeri sequence number ile, zamanlaması timestamp ile belirlenir. Kaynakla alıcı arasındaki zaman kayması büyürse timestamp yeniden başlama noktasını bulmayı sağlar.
  - Kaynak, işlemci, bellek ya da disk sorunu yoksa paketleri eşit aralıklarla üretir (ör. saniyede 25 ya da 30 frame). Ağ her pakete farklı gecikme uygular. Paketler geldikleri anda oynatılsaydı görüntüde duraksama, seste bozulma olurdu; ayrıca kodekler veriyi belli sırada çözmek zorundadır. Alıcı tamponu paketleri bir süre bekletir ve sabit hızla oynatır. Kayıtlı içerik izlenirken tampon uzun tutulabilir; canlı yayında ise geç gelen frame'in değeri kalmaz. Tamponun derinliği jitter'a göre ayarlanır.
- TCP'nin byte stream modeli
  - TCP, birbirinden uzak iki uygulama arasında, sanki aynı sistemdeymiş gibi byte çözünürlüğünde bir akış kurar. Dosyaya karakter, satır ya da tampon tampon erişme esnekliği ağ üzerinden de sağlanır. Segment sınırları uygulama için anlam taşımaz; dört 512 byte'lık segment alıcıda tek bir 2048 byte'lık bütün olarak birleşir.
- Urgent ve push
  - Örnek: uzak bir terminalde binlerce dosyalı bir dizinde `ls -l` çalıştırılır ve liste akarken Ctrl-C'ye basılır. Ctrl-C'nin, karşıdan gelen akışın önüne geçip hemen işlenmesi gerekir. Bunun için URG biti set edilir ve urgent pointer acil veriyi gösterir.
  - Gönderici ve alıcı tarafındaki tamponlar gecikme yaratır. PSH bayrağı verinin tamponda bekletilmeden karşı tarafta hemen uygulamaya verilmesini ister.
  - Urgent, farklı işletim sistemlerinde farklı yorumlandığı için günümüzde kullanılması önerilmez. Push yerine pek çok API TCP_NODELAY gibi seçenekler sunar.
- Bağlantı sonlandırma ve TIME WAIT
  - Bir taraf FIN gönderince FIN WAIT 1'e girer. Karşı taraf onaylayıp kendi FIN'ini gönderir. Son ACK ile mantıksal olarak bağlantı kapanır. Ancak büyük ağlarda en son çıkan paket en son gelmeyebilir; bu yüzden TIME WAIT durumunda bir süre daha beklenir. Bu sürede gelen paketler için ACK üretilmez. Bekleme bir zaman aşımıyla sınırlıdır.
- Sliding window örneğinin devamı
  - Gönderici 1K'yı SEQ = 4096 ile yolladıktan sonra veri tamponun başına dairesel olarak yerleşir. Alıcının sonraki cevabı ACK = 4096 + 1024 = 5120 ve WIN = 1024 olur: baştaki 1K ve sondaki 2K dolu, ortadaki 1K boştur.
  - Data link katmanındaki sliding window tek bir bağlantı (single hop) üzerindeydi. TCP'de aynı mekanizma uçtan uca (multi hop) transport seviyesinde uygulanır.
- Ders sonrası notlar
  - Hoca alıcı tamponunu "4 kilobit" diye okudu; slayttaki birim byte'tır, yani tampon 4 KB'tır (4096 byte), ACK değerleri de byte sayar.
  - Hoca Microsoft Remote Desktop'ın portunu "33.80 gibi bir şey" diye andı; bu servisin portu büyük olasılıkla 3389'dur.
  - Hoca silly window örneğinde verimi "80'de 1" diye verdi. 1 byte'lık pencere duyurusu 40 byte, ardından gelen 1 byte'lık veri segmenti 41 byte tutar; toplam 81 byte'ta 1 byte faydalı veri taşınır, yani verim yaklaşık 1/81'dir.

<!-- BELİRSİZ: Hocanın "TCP Tahoe ile Reno'nun farkı" anlatımı altyazıda karışık; hangisinin her seferinde sıfıra indiği net değil. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
