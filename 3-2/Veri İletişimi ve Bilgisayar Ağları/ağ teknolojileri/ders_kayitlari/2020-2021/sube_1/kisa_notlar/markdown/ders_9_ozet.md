# Ders 9 Çalışma Özeti: Taşıma Katmanına Giriş: Servisler, Soket Primitifleri ve Bağlantı Kurma

## Genel Konular

- Taşıma (transport) katmanının yeri ve bölümün planı
  - Bölüm 6'nın başlıkları: taşıma servisi, taşıma protokollerinin öğeleri, tıkanıklık kontrolü, UDP, TCP; isteğe bağlı olarak performans konuları ve gecikmeye dayanıklı ağlar (Delay-Tolerant Networking) (ekrandan, 00:05:00).
  - Katman yığını: fiziksel, bağlantı (link), ağ (network), taşıma, uygulama. Bu yapı TCP/IP mantığına yakındır. OSI'deki oturum (session) ve sunum (presentation) katmanlarının görevlerinin bir kısmı TCP/IP'de taşıma katmanında, bir kısmı uygulama katmanında yapılır.
  - Tıkanıklık kontrolü üç katmanda birden yapılabilir: bağlantı katmanında akış kontrolü biçiminde, ağ katmanında ve asıl olarak taşıma katmanında.
- Üst katmanlara sağlanan servisler
  - Taşıma katmanı, güvenilir olmayan ağ katmanının üzerine güvenilirlik ekler (ekrandan, 00:10:00).
  - Uygulamalara bağlantısız (örn. UDP) ve bağlantı yönelimli (örn. TCP) servis sunar.
  - Host içinde taşıma varlığı (transport entity) bulunur. Ağ katmanıyla arasında ağ adresi, uygulama katmanıyla arasında taşıma adresi vardır. İki taşıma varlığı arasında taşınan birim TPDU'dur (Transport Protocol Data Unit).
  - Bir hostta tek ağ adresinin üstünde birden fazla taşıma adresi olabilir: bu, taşıma katmanındaki çoğullamadır (multiplexing/demultiplexing).
- Taşıma varlığının gerçekleştirilmesi
  - İşletim sistemi çekirdeğine gömülü olabilir ya da kullanıcı alanındaki kütüphanelerle yazılabilir.
  - Veri merkezlerinde gecikmeyi azaltmak için bu işler ağ kartına, gömülü yazılıma ya da FPGA gibi donanıma aktarılabilir (offload).
- Segment, paket, çerçeve ve mesaj
  - Taşıma katmanı segmentleri paketlerin, paketler de çerçevelerin içinde gönderir (ekrandan, 00:25:00).
  - Çerçeve başlığı + paket başlığı + segment başlığı + segment yükü iç içedir (matruşka benzetmesi).
  - Uygulamaların değiş tokuş ettiği bütün "mesaj"dır. Mesaj istenen büyüklükte olabilir; segmente, pakete ve çerçeveye inerken parçalara bölünür.
- Basit bağlantı yönelimli servis primitifleri
  - İstemci: CONNECT, SEND, RECEIVE, DISCONNECT. Sunucu: LISTEN, RECEIVE, SEND, DISCONNECT (ekrandan, 00:30:00).
  - LISTEN ve RECEIVE segment göndermez, beklemedir. CONNECT bağlantı isteği (CONNECTION REQ.), SEND veri (DATA), DISCONNECT bağlantı kesme isteği (DISCONNECTION REQ.) gönderir.
  - İstemci ve sunucu rolleri bağlantıya göredir; bir host bir bağlantıda istemci, başka bir bağlantıda sunucu olabilir.
- Basit bağlantı yönelimli servisin durum diyagramı
  - Durumlar: IDLE, PASSIVE ESTABLISHMENT PENDING, ACTIVE ESTABLISHMENT PENDING, ESTABLISHED, PASSIVE DISCONNECT PENDING, ACTIVE DISCONNECT PENDING (ekrandan, 00:35:00).
  - Düz çizgiler (sağ) istemcinin, kesikli çizgiler (sol) sunucunun durum dizisidir. İtalik geçişler segment gelişinden kaynaklanır.
  - Bu diyagram TCP'yi yansıtmaz, çok basitleştirilmiştir.
- Berkeley soketleri
  - Unix'te TCP ile başlayan, çok yaygın primitifler. Soket, taşıma uç noktasıdır. Basit kümeye SOCKET, BIND ve ACCEPT eklenir (ekrandan, 00:40:00).
  - Port numaraları 0-1023 arası iyi bilinen (well-known) portlardır; kullanımı işletim sisteminin en yetkili kullanıcısına bırakılmıştır. Web'in şifresiz iyi bilinen portu 80'dir.
- Soket örneği: İnternet dosya sunucusu
  - İstemci: `gethostbyname`, `socket`, `connect`, `write`, `read` döngüsü (ekrandan, 00:50:00 ve 00:55:00).
  - Sunucu: `INADDR_ANY`, `htonl`/`htons`, `socket`, `setsockopt`, `bind`, `listen(s, QUEUE_SIZE)` (ekrandan, 01:00:00).
- Taşıma protokollerinin öğeleri
  - Adresleme, bağlantı kurma, bağlantı sonlandırma, hata kontrolü ve akış kontrolü, çoğullama, çökme kurtarma (crash recovery).
  - Bağlantısız taşıma protokolleri basittir; bu bölüm bağlantı yönelimli protokoller üzerinden ilerler.
- Adresleme: TSAP ve NSAP
  - TSAP (Transport Service Access Point) taşıma, NSAP (Network Service Access Point) ağ erişim noktasıdır (ekrandan, 01:05:00).
  - TCP/UDP'de TSAP'ler porttur ve 16 bitle ifade edilir.
  - Taşıma katmanından yalnız kaynak ve hedef hostta geçilir; aradaki düğümler paketi ağ katmanının üstüne çıkarmaz.
- Bağlantı kurma
  - Asıl sorun: paketler kaybolabilir, bozulabilir, gecikebilir ve çoğalabilir (duplicate). Eski ya da çift paket yeni sayılmamalıdır (ekrandan, 01:10:00).
  - Kayıp ve bozulma için ARQ ve sağlama toplamı (checksum) kullanılır.
  - Çözüm: sıra numaraları MSL'nin (Maximum Segment Lifetime) iki katı, $2T = 240$ s içinde yeniden kullanılmaz; bağlantı üç yönlü el sıkışmayla (three-way handshake) kurulur.
  - Üç yönlü el sıkışma: `CR (seq = x)`, `ACK (seq = y, ACK = x)`, `DATA (seq = x, ACK = y)` (ekrandan, 01:20:00).
  - Eski çift CR ve eski çift DATA senaryolarında yanlış ACK değeri sayesinde bağlantı reddedilir (REJECT) (ekrandan, 01:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Taşıma katmanının varlık nedeni
  - Ağ katmanı (özellikle datagram modelinde) paket kaybı, çoğalma, sırasızlık ve bozulma yaşatır. Taşıma katmanı bunu üst katmana güvenilir hâle getirir.
  - Servis sağlayıcılar maliyet ve sorumluluk nedeniyle ağ katmanını genelde güvenilmez datagram servisi olarak işletir. Bu yüzden uç hostlarda tam özellikli bir taşıma katmanı gerekir.
  - Ağ katmanı güvenilir ve QoS destekli olsa bile, aynı ağ adresinde birden fazla uygulamayı ayırt etmek (çoğullama) için taşıma katmanı yine gerekir.
- Port ve apartman benzetmesi
  - Apartmanın numarası ağ adresidir, dairelerin numaraları taşıma adresidir (port). Süreçlerin süreç kimliği olduğu gibi ağda haberleşen süreçlerin de taşıma adresi olmalıdır.
- Sunucu taşıma protokolü açısından pasiftir
  - Bağlantıyı her zaman istemci başlatır. Gelişmiş protokollerde sunucu bağlantıyı kesebilir ama bağlantı başlatamaz.
- Bağlantı yönelimli çalışmada durum bilgisi şarttır
  - Alttaki ağ "vahşi batı" gibi olduğu için hangi durumda olunduğu, hangi girdilerin kabul edilebileceği ve sonraki durum takip edilmelidir.
- ACCEPT primitifi
  - Taşıma katmanındaki çoğullamayı pratikte kullanılabilir kılan primitif ACCEPT'tir. Socket, bind ve accept önemlidir.
- Soketleri düzgün kapatmak
  - Bir sürecin aynı anda açabileceği tanımlayıcı (descriptor) sayısının üst sınırı vardır; kapatılmayan soketler bu sınırı tüketir ve süreç yeni bağlantı kabul edemez.
- Gecikme ve çift paket en sıkıntılı durumlardır
  - Kayıp paket fark edilir; bozuk paket sağlama toplamıyla anlaşılır. Gecikmenin üst sınırı bilinmez, bu yüzden bir zaman sınırı konur ve aşılırsa paket kayıp sayılır. Çift paket ise durum geçişini ikinci kez tetiklememelidir.

## Kısa Tekrar Notları

- Taşıma katmanı = ağ katmanının üstüne güvenilirlik + uygulama bazında çoğullama.
- Bağlantısız örnek UDP, bağlantı yönelimli örnek TCP.
- TPDU: iki taşıma varlığı arasında taşınan birim; TCP/IP'de segment.
- İç içe yapı: çerçeve ⊃ paket ⊃ segment ⊃ yük; uygulamada birim mesajdır.
- Basit primitifler: LISTEN, CONNECT, SEND, RECEIVE, DISCONNECT. LISTEN ve RECEIVE segment göndermez.
- Berkeley soketleri: SOCKET, BIND, LISTEN, ACCEPT, CONNECT, SEND, RECEIVE, CLOSE.
- LISTEN'in kuyruk boyutu (backlog): ACCEPT sürerken gelen istekler kuyrukta bekler; kuyruk doluysa istek reddedilir.
- `INADDR_ANY`: sunucu bütün arayüzlerden gelen bağlantıyı kabul eder.
- İyi bilinen portlar 0-1023; HTTP için 80.
- TSAP = port (TCP/UDP'de 16 bit); NSAP = ağ erişim noktası.
- Taşıma protokolü öğeleri: adresleme, bağlantı kurma/sonlandırma, hata ve akış kontrolü, çoğullama, çökme kurtarma.
- MSL = 2 dakika; sıra numaraları 2·MSL = 240 s içinde yeniden kullanılmaz.
- Üç yönlü el sıkışmada iki taraf da kendi taze sıra numarasını (x ve y) verir.
- Eski çift CR'ye gelen ACK reddedilir; eski çift DATA'nın ACK alanı yanlış olduğu için reddedilir.

## Detaylı Açıklamalar

- **Taşıma katmanı neden var?** Ağ katmanında, özellikle datagram modelinde, paketler kaybolabilir, çoğalabilir, farklı yollardan farklı gecikmelerle gidebilir, bozulabilir ve sırasız gelebilir. Atlama (hop) sayısı arttıkça bu sorunların olasılığı artar. Taşıma katmanı bu güvenilmez yapıyı üst katmana güvenilir gösterir. Servis sağlayıcılar güvenilirlik ve QoS gibi özelliklerin maliyetini ve sorumluluğunu üstlenmek istemediğinden ağ katmanını basit, güvenilmez datagram olarak işletir. Bu yüzden bütün özellikler uç hostlardaki taşıma katmanında sağlanır. Ağ katmanı bağlantı yönelimli ve QoS destekli olsa bile, aynı ağ adresindeki birden çok uygulamayı ayırmak için en azından basit bir çoğullama yapan taşıma katmanı gerekir.
- **Taşıma adresi ve port:** Host bir işletim sistemidir; içinde ağ katmanına karşılık gelen bir süreç ve onun ağ adresi vardır. Ağda haberleşen her süreç aynı ağ adresini paylaşır ama taşıma adresiyle ayırt edilir. Resmî OSI belgelerinde buna taşıma adresi (TSAP), TCP/IP'de ve genel kullanımda port denir. Port adı, gemilerin yanaştığı iskeleden esinlenmiş gibi düşünülebilir.
- **Socket, bind ve accept:** SOCKET yeni bir iletişim uç noktası oluşturur. Soket, bir dosyaya erişmek için kullanılan dosya işaretçisine benzer bir veri yapısıdır; adı duvardaki prizden gelir. BIND, sokete yerel adresi (adres ailesi, dinlenecek arayüz ve port) bağlar ve sunucu tarafında gereklidir. LISTEN bağlantı kabul etmeye hazır olunduğunu duyurur ve kuyruk boyutunu verir. ACCEPT gelen bağlantıyı pasif olarak kurar. Hoca bunu telefon santralindeki iç hat aktarımına benzetti: dışarıdan tek numara (port 80) aranır, santral çağrıyı iç hatta aktarır, dış numara başka arayanlar için yine açıktır.
  - **Ders sonrası not:** Hoca, ACCEPT'in 80'e gelen isteği arka tarafta örneğin 10740 numaralı başka bir porta aktardığını söyledi. TCP'de büyük olasılıkla doğru anlatım şudur: ACCEPT yeni bir soket tanımlayıcısı döndürür ama yerel port 80 olarak kalır; bağlantılar (kaynak IP, kaynak port, hedef IP, hedef port) dörtlüsüyle ayırt edilir. Bu yüzden aynı porta aynı anda çok sayıda bağlantı olabilir.
- **Soket örneği:** İstemci kodu `gethostbyname(argv[1])` ile sunucunun IP adresini alır, `socket(PF_INET, SOCK_STREAM, IPPROTO_TCP)` ile soket açar, `sockaddr_in` yapısını doldurur (`AF_INET`, adres, `htons(SERVER_PORT)`) ve `connect` ile bağlanır. Sonra `write(s, argv[2], strlen(argv[2])+1)` ile dosya adını gönderir ve `read` döngüsüyle gelen veriyi `write(1, buf, bytes)` ile standart çıktıya yazar; `bytes <= 0` olunca çıkar. `PF` protokol ailesi, `AF` adres ailesidir; `PF_UNIX` gibi başka aileler de vardır ama soket kavramı değişmez. Dosyaya, terminale ya da sokete yazmak için aynı `write` kullanılır; her biri bir tanımlayıcıdır (0 standart girdi, 1 standart çıktı). Sunucu kodu `htonl(INADDR_ANY)` ile bütün arayüzleri, `htons(SERVER_PORT)` ile portu belirler, `setsockopt(... SO_REUSEADDR ...)` çağırır, `bind` ve `listen(s, QUEUE_SIZE)` yapar. Kapatma için dosyada da sokette de `close` kullanılır.
- **TSAP örneği:** Host 2'de iki sunucu vardır (örneğin biri DNS, biri SSH) ve TSAP 1522 ile TSAP 1836'ya bağlıdır. Host 1'deki uygulama TSAP 1208'den çıkar, kendi NSAP'ini kullanır, Host 2'ye gider ve orada 1522'ye yönlendirilir. Arada kaç atlama olursa olsun, ara düğümler paketi ağ katmanının üstüne çıkarmaz; taşıma katmanından yalnız kaynakta ve hedefte geçilir. Port uzunluğu protokole bağlıdır: TCP ve UDP'de 16 bittir.
- **Bağlantı kurmanın sorunları:** Gecikmenin üst sınırı bilinmediği için bir süre sınırı konur ve süreyi aşan paket kayıp kabul edilir; böylece gecikme daha kolay çözülen kayıp durumuna indirgenir. Çift paket, durum makinesinde aynı geçişin ikinci kez yapılmasına yol açmamalıdır; bunun için gelen paketlerin kaydı tutulmalıdır. Paketleri sıraya koymak için sıra numaraları gerekir. Ağ katmanındaki yaşam süresi (TTL) önce saniye olarak tanımlanmış, sonra atlama sayısına çevrilmiştir. Taşıma katmanında MSL 2 dakikadır ve sıra numaraları $2 \times 120 = 240$ s içinde yeniden kullanılmaz. Bu değer o dönemin altyapısına göre konmuş muhafazakâr bir mühendislik sınırıdır; günümüzde uzun kalır ama bütün internet için değiştirmek kolay değildir. Kendi veri merkezinizde bu değeri düşürebilirsiniz.
- **Üç yönlü el sıkışma:** Host 1 (istemci) `CR (seq = x)` gönderir. Host 2 (sunucu) `ACK (seq = y, ACK = x)` ile hem kendi sıra numarasını verir hem x'i onaylar. Host 1 `DATA (seq = x, ACK = y)` ile y'yi onaylar. Böylece iki taraf da taze sıra numaralarını paylaşır; buna senkronizasyon denir ve TCP'de SYN olarak geçer. Alıcı, sıra numarası +1 olan segmentin hemen arkadan, +3 olanın iki sonrasından geldiğini anlayıp boşlukları doldurur.
- **Garip durumlar:** (a) Gecikmiş eski bir CR Host 2'ye ulaşır, Host 2 `ACK (seq = y, ACK = x)` gönderir. Host 1'in bekleyen bir bağlantı isteği olmadığı için `REJECT (ACK = y)` gönderir. (b) Ayrıca eski bir `DATA (seq = x, ACK = z)` da gelir. Host 2 bunu kabul etmez, çünkü ACK alanı y değil z'dir ve el sıkışmanın üçüncü adımı olamaz. Bu kararların hepsi sıra ve ACK alanlarına dayandığı için sıra numaralarının 2·MSL boyunca yeniden kullanılmaması önemlidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
