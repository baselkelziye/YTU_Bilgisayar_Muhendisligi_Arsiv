# Ders 9 Genişletilmiş Notu: Taşıma Katmanına Giriş: Servisler, Soket Primitifleri ve Bağlantı Kurma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Derste iki öğretim üyesi birlikte anlatıyor. İkinci konuşmacının konuşmalarının önemli bir kısmı altyazıya geçmemiş (örneğin 00:09:27-00:10:47, 00:11:04-00:12:59, 00:40:13-00:41:44, 00:42:28-00:44:38, 00:49:38-00:51:25 arası boş). Bu aralıklardaki anlatım nota alınamadı. -->

## İçindekiler

- 1. Bölümün planı ve taşıma katmanının yeri
- 2. Üst katmanlara sağlanan servisler
- 3. Segment, paket, çerçeve ve mesaj
- 4. Basit bağlantı yönelimli servisin primitifleri
- 5. Durum diyagramı
- 6. Berkeley soketleri
- 7. Soket örneği: İnternet dosya sunucusu
- 8. Taşıma protokollerinin öğeleri
- 9. Adresleme: TSAP ve NSAP
- 10. Bağlantı kurma
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölümün planı ve taşıma katmanının yeri

Bu dersle birlikte taşıma katmanına (transport layer) geçilir. Dersin ana hedefi ağ (network) katmanı ve taşıma katmanıdır. Taşıma katmanı tamamlandıktan sonra uygulama katmanından örnek uygulamalara bakılacaktır.

Bölüm 6'nın kapak slaydındaki başlıklar şunlardır (ekrandan, 00:05:00):

- Transport Service (taşıma servisi)
- Elements of Transport Protocols (taşıma protokollerinin öğeleri)
- Congestion Control (tıkanıklık kontrolü)
- Internet Protocols – UDP
- Internet Protocols – TCP
- Performance Issues (gri, isteğe bağlı)
- Delay-Tolerant Networking (gri, isteğe bağlı)

Ağ katmanında yapıldığı gibi önce protokolden, yani TCP/IP yapısından bağımsız bir teorik kısım işlenir: taşıma katmanında hangi servisler olmalı, bu katmanda çalışan protokollerin hangi özellikleri olmalı. Tıkanıklık kontrolü ağ katmanında incelenmişti. O zaman da söylendiği gibi tıkanıklık kontrolü üç katmanda birden yapılabilir: veri bağlantı katmanında bir tür akış kontrolü (flow control) biçiminde, ağ katmanında ve asıl olarak taşıma katmanında. Bu bölümde taşıma katmanındaki durumu görülecek, sonra genel olarak anlatılanlar TCP/IP özelinde UDP ve TCP üzerinde incelenecektir. Gecikmeye daha toleranslı ağ yapıları (Delay-Tolerant Network) da ele alınabilir.

Katman yığınında en altta fiziksel katman, onun üstünde bağlantı katmanı, sonra ağ katmanı, onun üstünde taşıma katmanı vardır. Slayttaki yapı TCP/IP mantığına daha yakındır. OSI referans modelinde taşıma katmanı ile uygulama arasında iki katman daha vardır: oturum (session) ve sunum (presentation). Pratikte OSI modeli pek görülmez, en çok TCP/IP ile karşılaşılır. TCP/IP'de oturum ve sunum katmanlarına tanımlanmış görevlerin bir kısmı taşıma katmanında, bir kısmı uygulama katmanının içinde yapılır.

## 2. Üst katmanlara sağlanan servisler

Slayt başlığı "Services Provided to the Upper Layers (1)": "Transport layer adds reliability to the network layer" ve "Offers connectionless (e.g., UDP) and connection-oriented (e.g, TCP) service to applications" (ekrandan, 00:10:00).

### 2.1 Güvenilirlik

Taşıma katmanının Türkçe adı "taşıma katmanı"dır ve en önemli özelliği ağ katmanına güvenilirlik eklemesidir. Ağ katmanı işlenirken hep aynı şeye vurgu yapılmıştı: özellikle datagram modeli kullanılıyorsa datagramlar kaybolabilir, çoğalabilir (duplicate), farklı yollardan ve farklı gecikmelerle gidebilir, bozulabilir, sırasız gelebilir. Akla gelebilecek her kötü durum oluşabilir. Ağın topolojik genişliği, yani atlama (hop) sayısı arttıkça bu sorunlarla karşılaşma olasılığı artar. Taşıma katmanı tam bu noktada, ağ katmanındaki güvenilmez özellikleri güvenilir hâle dönüştürmek için konmuş bir katmandır.

Taşıma katmanının üste sağladığı servisler yine iki temel türdendir: bağlantısız (connectionless) ve bağlantı yönelimli (connection-oriented). Ağ katmanındaki servis türü ile taşıma katmanındaki servis türü çaprazlandığında dört kombinasyon çıkar. Bunlardan ikisi düz yoldur (aynı türün aynı türle devam etmesi); diğer ikisinde türler çaprazlanmıştır ve aradaki farkın taşıma katmanında karşılanması gerekir.

<!-- BELİRSİZ: Dört kombinasyonun ayrıntısı ikinci konuşmacı tarafından anlatılmış, altyazıya geçmemiş (00:09:27-00:12:59). -->

### 2.2 Servis sağlayıcılar ve taşıma katmanı

Servis sağlayıcılar, taşıma katmanının sağladığı servis kalitesi (QoS), güvenilirlik gibi ek özelliklerin altına girmek istemez; çünkü bu özellikler maliyet, yatırım ve sorumluluk getirir. Bunun yerine ağ katmanı seviyesinde kalır ve en kolayı olan güvenilmez datagram servisi verir.

Ağ katmanında da bağlantı yönelimli çalışılabildiği ve QoS'un nasıl sağlanabileceği görülmüştü. Hem güvenilir, hem kaliteyi sağlayan, hem servisleri birbirinden ayırt edebilen bir ağ katmanı çalıştırılsaydı taşıma katmanına pek ihtiyaç yokmuş gibi düşünülebilirdi. Ama yine de kritik bir şey kalır: aynı ağ adresinde birden fazla uygulama çalışacaksa uygulama bazında çoğullama ve ayrıştırma (multiplexing/demultiplexing) gerekir. Ağ katmanında buna doğrudan denk düşen bir özellik yoktur. Böyle bir durumda üstüne yalnız basit çoğullama yapan bir taşıma katmanı yerleştirmek yeterli olurdu.

Pratikte ise servis sağlayıcıların işlettiği ağ katmanları güvenilmezdir ve temelde datagram modeline dayanır. Bu yüzden uç noktalarda, yani hostlarda, bütün özelliklere sahip taşıma katmanları çalıştırmak gerekir. Olayın temelinde yatan budur.

### 2.3 Taşıma varlığı, TPDU ve taşıma adresi

Slayttaki şekilde Host 1 ve Host 2 vardır (ekrandan, 00:10:00). Her hostta yukarıda uygulama (ya da oturum) katmanı, ortada taşıma varlığı (transport entity), altta ağ katmanı bulunur. Uygulama ile taşıma arasındaki sınır "application/transport interface", taşıma ile ağ arasındaki sınır "transport/network interface" olarak gösterilmiştir. Ağ katmanıyla bağlantı noktasında ağ adresi (network address), uygulama katmanıyla bağlantı noktasında taşıma adresi (transport address) vardır. İki taşıma varlığı arasında taşıma protokolüyle gönderilen birim TPDU'dur.

TPDU (Transport Protocol Data Unit), iki taşıma katmanı arasında taşınan veriye verilen genel addır; taşıma seviyesindeki yüktür (payload). TCP/IP'de buna segment denir.

Şekilde iki tarafın da ağ katmanında tek bir bağlantı noktası vardır. Sol hostta taşıma varlığının üstünde bir taşıma adresi, sağ hostta ise üç taşıma adresi gösterilmiştir. Bu, az önce söylenen çoğullamaya karşılık gelir.

Bunu anlamanın en kolay yolu apartman benzetmesidir. Bir apartmanın tek bir numarası vardır ama içindeki dairelerin ayrı daire numaraları vardır; örneğin 16 numaralı apartmanın 9 ve 12 numaralı daireleri aynı apartmandadır. Bilgisayar tarafında host aslında bir işletim sistemidir. İçinde ağ katmanına denk düşen bir süreç çalışır ve bu sürecin ağda yer almasını sağlayan bir ağ adresi vardır. İşletim sistemi altında birden fazla süreç çalışabilir. Bu süreçler başka hostlardaki süreçlerle haberleşiyorsa hepsi aynı ağ adresini paylaşır ama birbirinden ayırt edilmelidir. Süreçleri ayırt etmek için süreç kimliği (process ID) kullanıldığı gibi, taşıma katmanında da onları ayırt eden özel kimlikler olmalıdır. Buna taşıma adresi denir. OSI gibi resmî belgelerde "transport address" geçer; TCP/IP jargonunda ve genel kullanımda ise port numarası denir. Port adını, gemilerin yanaştığı bir iskeleden esinlenilmiş gibi düşünebilirsiniz: her geminin yanaştığı bir nokta vardır.

### 2.4 Taşıma varlığı nerede çalışır?

Örneğin UDP gerçekleştiriliyorsa UDP'ye denk düşen bir taşıma varlığı, yani bir süreç vardır. Bu, işletim sistemi çekirdeğine (kernel) gömülü olarak gerçekleştirilmiş olabilir ya da kullanıcı alanındaki (user space) kütüphanelerle yazılmış olabilir. TCP de bir taşıma varlığıdır; kendi kurallarına göre gelen ve giden paketleri anlamlandırır ve farklı hostlardaki uygulamalar arasındaki veri akışını sağlar. Yani taşıma katmanının içinde birden fazla taşıma varlığı olabilir.

Performans nedeniyle bu işler donanıma da taşınabilir. Özellikle veri merkezlerinde hızlar çok yükseldiği için fiziksel, ağ ve taşıma katmanında yaşanacak gecikmeyi en aza indirmek adına, işletim sistemi seviyesinde yazılımla yapılan işler gömülü yazılıma ya da doğrudan FPGA gibi programlanabilir donanıma aktarılır ve ağ kartının üzerinde çalıştırılır. Buna offload denir. Her şeyin bir bedeli ve gerekliliği vardır.

## 3. Segment, paket, çerçeve ve mesaj

Slayt başlığı "Services Provided to the Upper Layers (2)": "Transport layer sends segments in packets (in frames)" (ekrandan, 00:25:00). Şekil şöyledir:

```text
| Frame header | Packet header | Segment header | Segment payload |
               |<------------- Packet payload ------------------->|  (segment)
|<-------------------- Frame payload ---------------------------->|  (paket)
```

Taşıma seviyesinde iki taşıma katmanının alıp verdiği veri bütününe segment denir. Segmentin kendisini tanımlayan, taşıma katmanının segmenti işlemesini sağlayan bilgiler başlıktadır (header). Başlığın dışındaki kısım, kullanıcının, yani uygulamanın karşı tarafa aktarılan verisidir; bu da yüktür (payload).

Yapı Rus matruşka bebeğine benzer: bebeğin içinden bebek çıkar. En dışta çerçeve (frame) vardır ve çerçevenin bir başlığı vardır. Onun içine paket gömülüdür; paketin de başlığı vardır. Paketin içinde segment vardır; segmentin de başlığı vardır.

En üstte, dersin başındaki genel kavramlarda söylendiği gibi, uygulamaların aralarında değiş tokuş ettiği veri bütününe mesaj (message) denir. Mesaj sınırsız büyüklükte varsayılır; başı ve sonu vardır ama bir kilobayt, bir gigabayt ya da bir terabayt olabilir. Segmente, pakete ya da çerçeveye indirgenirken mesaj parçalara bölünür. Uygulama seviyesinde bir gigabaytlık bir veri aktarılacak olsa bile, taşıma seviyesinde bu veri taşıma protokolüne uygun, o da ağ protokolüne ve fiziksel katmana uygun büyüklüklerde parçalara bölünmelidir.

## 4. Basit bağlantı yönelimli servisin primitifleri

Slayt başlığı "Transport Service Primitives (1)": basit bağlantı yönelimli bir servis için uygulamaların veri taşımak üzere çağırabileceği primitifler (ekrandan, 00:30:00):

- İstemci çağrıları: CONNECT, SEND, RECEIVE, DISCONNECT
- Sunucu çağrıları: LISTEN, RECEIVE, SEND, DISCONNECT

| Primitif | Gönderilen segment | Anlamı |
|---|---|---|
| LISTEN | (yok) | Bir süreç bağlanmaya çalışana kadar bekle (block) |
| CONNECT | CONNECTION REQ. | Bağlantı kurmayı aktif olarak dene |
| SEND | DATA | Bilgi gönder |
| RECEIVE | (yok) | Bir DATA paketi gelene kadar bekle |
| DISCONNECT | DISCONNECTION REQ. | Bu taraf bağlantıyı bırakmak istiyor |

En genel hâl bağlantı yönelimli olandır; bağlantısız olan daha basit olduğu için bu kadar ayrıntıya ihtiyaç duymaz.

Haberleşme çift yönlü bile olsa, onu yönetebilmek için bir taraf istemci (client), diğer taraf sunucu (server) olarak görülür. Ama bu roller birbirini dışlamaz (mutually exclusive değildir): bir bağlantıda istemci olan host başka bir bağlantıda sunucu olabilir, ya da tersi.

Primitifler, taşıma protokollerinin çalışabilmesi, tetiklenmesi ve bir durumdan başka bir duruma geçebilmesi için gereken çağrılardır.

- İstemci tarafında CONNECT vardır: bağlantı isteği oluşturur, çünkü istemci talep eden taraftır. SEND gönderir, RECEIVE alır ve doğal olarak DISCONNECT vardır. Bağlantı yönelimli çalışmanın temeli şudur: önce bağlantı kurulur, sonra veri alışverişi yapılır, sonra bağlantı sonlandırılır. CONNECT açılan parantez, DISCONNECT kapanan parantez gibi düşünülürse, aradaki alışveriş SEND ve RECEIVE ile sıralı yapılır.
- Sunucu tarafı doğal olarak dinleme konumunda olmalıdır: LISTEN. Dinleyip uygun bulduğu isteği kabul ediyorsa RECEIVE ve SEND içermelidir. Bağlantıyı başlatanın kapatacağı diye bir kural yoktur; bağlantıyı kabul eden taraf da kapatabilir. Bu yüzden DISCONNECT sunucu tarafında da vardır.

Tabloya göre LISTEN primitifinde gönderilen bir segment yoktur, çünkü LISTEN bir segmentin gelmesini bekler. RECEIVE'de de gönderilen segment yoktur; karşı tarafın bir segment göndermesini bekler ki alabilsin. CONNECT ile giden segmentte bağlantı isteği (connection request), SEND ile giden segmentte uygulamadan gelen mesajın verisi, DISCONNECT ile giden segmentte bağlantı kesme isteği bulunur. Bağlantı kesme tek taraflı (asimetrik) ya da çift taraflı (simetrik) olabilir.

<!-- BELİRSİZ: Bağlantı kesmenin iki türünü ikinci konuşmacı anlatmış; açıklama altyazıya geçmemiş (00:28:54-00:29:57). -->

## 5. Durum diyagramı

Slayt başlığı "Transport Service Primitives (2)": basit bir bağlantı yönelimli servis için durum diyagramı (ekrandan, 00:35:00). Diyagramdaki geçişler metin olarak:

```text
İstemci (düz çizgiler, sağ taraf):
  IDLE --[Connect primitive executed]--> ACTIVE ESTABLISHMENT PENDING
  ACTIVE ESTABLISHMENT PENDING --[Connection accepted TPDU received]--> ESTABLISHED
  ESTABLISHED --[Disconnect primitive executed]--> ACTIVE DISCONNECT PENDING
  ACTIVE DISCONNECT PENDING --[Disconnection request TPDU received]--> IDLE

Sunucu (kesikli çizgiler, sol taraf):
  IDLE --[Connection request TPDU received]--> PASSIVE ESTABLISHMENT PENDING
  PASSIVE ESTABLISHMENT PENDING --[Connect primitive executed]--> ESTABLISHED
  ESTABLISHED --[Disconnection request TPDU received]--> PASSIVE DISCONNECT PENDING
  PASSIVE DISCONNECT PENDING --[Disconnect primitive executed]--> IDLE
```

Slayttaki açıklamalar: düz çizgiler (sağ) istemcinin durum dizisini, kesikli çizgiler (sol) sunucunun durum dizisini gösterir; italik yazılmış geçişler segment gelişinden kaynaklanır.

Bu diyagram kesinlikle TCP'yi yansıtmaz, çok basitleştirilmiştir. Ama en önemli nokta "durum diyagramı" olmasıdır. Durumlar vardır ve bir durumdan diğerine geçilir. O anda hangi durumda olunduğuna göre hangi girdilerin kabul edilebileceği ve sonraki hangi duruma geçilebileceği bellidir. Bunların hepsinin kaydı (çetelesi) tutulmalıdır. Çünkü alttaki ağ katmanı en basit hâliyle, datagram olarak, yani güvenilmez çalıştırılır. Bu kelimenin tam anlamıyla "vahşi batı"dır: paketler kaybolur, sırasız gelir, her türlü sıkıntı yaşanabilir. Bu kaosa bir düzen oturtmak için taşıma seviyesinde bağlantı yönelimli çalışılıyorsa mutlaka durumlardan söz etmek gerekir.

Şekilde dikdörtgen kutular durumlardır. Şekil ortadaki ESTABLISHED durumundan katlanıyormuş gibi düşünülebilir: yukarıdaki IDLE ile aşağıdaki IDLE örtüşür. Soldaki "passive establishment pending" bağlantının kurulmasını, "passive disconnect pending" ise sonlanmasını pasif olarak beklemektir. Sağdakiler aynı şeyleri aktif olarak bekler. Sağ taraf kalın çizgiyle çizilmiş ve "active" yazar, çünkü istemcinin bilinçli olarak başlattığı eylemlerdir. Sol taraf kesikli çizgilerle çizilmiştir, çünkü orası sunucu tarafıdır ve sunucu istemcinin ne zaman bağlantı başlatacağını bilmez; bu her an olabilir.

Sunucu akılda daha yönetici ya da olaya hâkim bir konumda gibi canlanabilir. Ama taşıma protokolleri açısından sunucu pasif bir görev üstlenir, çünkü bağlantıyı başlatan ve isteği gönderen istemcidir. Bu diyagramda bağlantıyı yalnız istemci kesebiliyor gibi görünür, çünkü "Disconnect primitive executed" sağ tarafta düz çizgiyle verilmiştir. Gerçek hayattaki daha karmaşık taşıma protokollerinde sunucu da bağlantıyı kesebilir.

> **Hocanın vurgusu:** Gelişmiş protokollerde sunucu mevcut bağlantıyı kesebilir ama bağlantı başlatamaz. Bağlantı her zaman istemci tarafından başlatılır.

## 6. Berkeley soketleri

Slayt başlığı "Berkeley Sockets": Unix'te TCP ile başlayan, çok yaygın kullanılan primitifler; taşıma uç noktası olarak "soket" kavramı; basit kümeye ek olarak SOCKET, BIND ve ACCEPT (ekrandan, 00:40:00).

| Primitif | Anlamı |
|---|---|
| SOCKET | Yeni bir iletişim uç noktası oluştur |
| BIND | Bir sokete yerel adres bağla |
| LISTEN | Bağlantı kabul etmeye hazır olunduğunu duyur; kuyruk boyutunu ver |
| ACCEPT | Gelen bir bağlantıyı pasif olarak kur |
| CONNECT | Bağlantı kurmayı aktif olarak dene |
| SEND | Bağlantı üzerinden veri gönder |
| RECEIVE | Bağlantıdan veri al |
| CLOSE | Bağlantıyı bırak |

### 6.1 Soket ve dosya işaretçisi benzetmesi

Soketi akılda canlandırmak için dosya işaretçisi (file pointer) benzetmesi kullanıldı. Bir dosyaya erişmek için bir dosya işaretçisine ihtiyaç vardır. Soket de taşıma adresini, yani taşıma uç noktasını tarif eden bir veri yapısıdır. Adı duvardaki prizden (socket) gelir: elektrik fişi prize takılıp cihaz çalıştırıldığı gibi, ağa da bir soketle bağlanılıyormuş gibi düşünülmüştür.

Benzetme şöyle sürer: dosya işaretçisinin hangi dosyayı gösterdiğini belirlemek için dosya `fopen` ile yazma, okuma ya da ekleme kipinde açılır ve sonuç dosya işaretçisine atanır; sonraki okuma ve yazmalar bu işaretçi üzerinden yapılır. Soketin de kiminle konuşacağını tarif edebilmek için BIND gerekir; BIND bu parametreleri içerir.

### 6.2 İyi bilinen portlar

Herkesçe bilindiği varsayılan ve özel görev atanmış portlar (well-known ports) 0 ile 1023 arasındadır. Bu port adreslerinin kullanımı işletim sistemindeki en yetkili kullanıcıya bırakılmıştır. Örneğin web servisinin şifresiz, düz metin (plain text) çalışan iyi bilinen portu 80'dir.

### 6.3 ACCEPT ve çoğullama

Google'a bağlandığınızı düşünün. Sizin IP adresinizden ve rastgele bir port numaranızdan Google'ın IP adresine ve 80 numaralı portuna bağlantı yapılır. Hoca şu akıl yürütmeyi kurdu: herhangi bir uç noktaya, yani bir taşıma adresine, herhangi bir anda yalnız bir bağlantı yapılabilir. Google aynı anda on binlerce, hatta milyonlarca kişiye hizmet verir. Eğer bir uç noktaya tek bağlantı yapılabilseydi ve o da alttaki tek bir ağ adresine bağlı olsaydı, n kişiye aynı anda hizmet vermek için n tane ağ adresi gerekirdi; başlanan noktaya, yani çoğullamanın anlamsız olduğu duruma geri dönülürdü.

Pratik çözüm ACCEPT'ten geçer. Hocanın anlatımına göre ACCEPT, 80'e gelen isteği alır ve kendi içindeki bir çoğullama tablosundan geçirerek arka tarafta örneğin 10740'a yönlendirir; siz Google'ın 80'iyle konuştuğunuzu sanırken aslında oradaki 10740 ile konuşursunuz. Bu, telefon santralına benzer: dışarıdaki numarayı ararsınız, santral sizi bir iç hatta aktarır; bu sırada santralın dış numarası başkaları tarafından da aranabilir ve bağlantı kurulabilir. Burada bu aktarma otomatiktir.

> **Ders sonrası not:** Hoca ACCEPT'in bağlantıyı başka bir port numarasına (örnekte 10740) aktardığını söyledi. TCP'de büyük olasılıkla doğru anlatım şudur: ACCEPT bağlantı için yeni bir soket tanımlayıcısı döndürür ama sunucunun yerel portu 80 olarak kalır; bağlantılar (kaynak IP, kaynak port, hedef IP, hedef port) dörtlüsüyle ayırt edildiği için aynı porta aynı anda çok sayıda bağlantı kurulabilir. "Bir uç noktaya aynı anda tek bağlantı" kısıtı da bu nedenle büyük olasılıkla geçerli değildir. Hocanın benzetmesindeki ana fikir, yani ACCEPT'in tek dinleyen soketten bağlantı başına ayrı bir uç nokta üretmesi, doğrudur.

> **Hocanın vurgusu:** Taşıma katmanındaki çoğullama özelliğinin pratikte kullanılabilmesini sağlayan primitif ACCEPT'tir. Bu tabloda önemli olanlar SOCKET, BIND ve ACCEPT'tir; diğerleri basit taşıma protokolünde zaten konuşulmuştu.

### 6.4 Senkron ve asenkron gönderme

Gönderme iki biçimde yapılabilir. Birinde, karşı taraftan alındığına dair onay gelene kadar süreç bloklanır (senkron). Diğerinde veri çekirdeğe teslim edilir, çekirdek gönderir ya da veri geldiğinde süreci uyarır (asenkron). Bunun ayrıntısı uygulama örneklerinde görülecektir.

<!-- BELİRSİZ: Senkron/asenkron anlatımının başı ikinci konuşmacıya ait ve altyazıya geçmemiş (00:47:41-00:48:42); hangi primitifin hangi kipte çalıştığı altyazıdan net değil. -->

## 7. Soket örneği: İnternet dosya sunucusu

Slaytlardaki örnek, istemcinin sunucudan bir dosya isteyip içeriğini ekrana yazdığı basit bir dosya sunucusudur. Kodlar slayttaki parçalardır; tam program değildir ve derlenmedi.

### 7.1 İstemci kodu

"Socket Example – Internet File Server (1)", Client code (ekrandan, 00:50:00):

```c
. . .
if (argc != 3) fatal("Usage: client server-name file-name");
h = gethostbyname(argv[1]);                 /* Get server's IP address */
if (!h) fatal("gethostbyname failed");

s = socket(PF_INET, SOCK_STREAM, IPPROTO_TCP);   /* Make a socket */
if (s <0) fatal("socket");
memset(&channel, 0, sizeof(channel));
channel.sin_family= AF_INET;
memcpy(&channel.sin_addr.s_addr, h->h_addr, h->h_length);
channel.sin_port= htons(SERVER_PORT);

c = connect(s, (struct sockaddr *) &channel, sizeof(channel));  /* Try to connect */
if (c < 0) fatal("connect failed");
. . .
```

Yukarıdaki `PF` protokol ailesi (protocol family), `AF` adres ailesidir (address family). Bundan şu anlaşılır: birden fazla taşıma varlığı olabilir, çekirdeğe gömülü ya da kütüphane olarak. Örneğin başka bir protokol ailesi `PF_UNIX`'tir. Orada da soket primitifi kullanılır; kavramlar değişmez, yalnız taşıma katmanında Unix'e özel protokol yapısıyla haberleşileceği söylenir. Buradaki `PF_INET` ise internetworking'e, yani TCP/IP'ye karşılık gelir.

"Socket Example – Internet File Server (2)", Client code (cont.) (ekrandan, 00:55:00):

```c
. . .
write(s, argv[2], strlen(argv[2])+1);   /* Write data (equivalent to send) */

while (1) {                             /* Loop reading (equivalent to receive) */
    bytes = read(s, buf, BUF_SIZE);     /* until no more data; */
    if (bytes <= 0) exit(0);            /* exit implicitly calls close */
    write(1, buf, bytes);
}
}
```

Gönderme için `write` kullanılır. Dosyaya yazarken de, terminale yazarken de, sokete yazarken de `write` kullanılır; bir şey değişmez. Okuma da benzer şekilde `read` ile yapılır. Örnekte istemci karşı tarafın gönderdiğini soketten okur ve `bytes` değişkenine okunan bayt sayısı atanır. `bytes` sıfıra eşit ya da küçükse ya bir hata olmuştur ya da veri bitmiştir ve program çıkar. Düzgün okunduysa `write(1, buf, bytes)` ile yazar. Bunların her biri birer tanımlayıcıdır (descriptor): 0 standart girdi, 1 standart çıktıdır. Yani okunan veri 1 numaralı tanımlayıcıya, standart çıktıya yazılır; o anda terminalse terminale, başka bir yere yönlendirilmişse oraya gider.

### 7.2 Sunucu kodu

"Socket Example – Internet File Server (3)", Server code (ekrandan, 01:00:00):

```c
. . .
memset(&channel, 0, sizeof(channel));
channel.sin_family = AF_INET;
channel.sin_addr.s_addr = htonl(INADDR_ANY);
channel.sin_port = htons(SERVER_PORT);

s = socket(AF_INET, SOCK_STREAM, IPPROTO_TCP);   /* Make a socket */
if (s < 0) fatal("socket failed");
setsockopt(s, SOL_SOCKET, SO_REUSEADDR, (char *) &on, sizeof(on));

b = bind(s, (struct sockaddr *) &channel, sizeof(channel));  /* Assign address */
if (b < 0) fatal("bind failed");

l = listen(s, QUEUE_SIZE);        /* Prepare for incoming connections */
if (l < 0) fatal("listen failed");
. . .
```

Sunucu tarafında BIND görülür. Daha önce özellikle konuşulduğu gibi BIND sunucu için gereklidir: sunucunun hangi adresten ve hangi porttan gelecek istekleri dinleyeceğini belirler. Yukarıda `INADDR_ANY` kullanılmıştır: `in_addr` internet adres biçimidir, "any" ise bağlantının herhangi bir adresten gelebileceğini söyler. İstenseydi yalnız belirli bir adresten gelen bağlantılar kabul edilebilirdi; burada bütün adreslerden gelen bağlantılar kabul edilir. `htonl` ve `htons` (host to network long/short) da kullanılmıştır.

BIND soketi yukarıda doldurulan yapıyla ilişkilendirir: adres ailesini, hangi arayüzden (ya da hepsinden) dinleneceğini ve hangi porttan dinleneceğini. Ardından LISTEN ile dinlemeye başlanır.

> **Ek bilgi (derste anlatılmadı):** `htonl` ve `htons`, sayıları hostun bayt sırasından ağ bayt sırasına (big-endian) çevirir; `l` 32 bitlik, `s` 16 bitlik değerler içindir. Port 16 bit olduğu için `htons`, IPv4 adresi 32 bit olduğu için `htonl` kullanılır.

### 7.3 LISTEN ve kuyruk boyutu (backlog)

LISTEN'deki kuyruk boyutu şunun içindir: dinleme sırasında bir istek gelir ve bu isteğin yönlendirilmesi gerekir. LISTEN'den sonraki mantıklı primitif ACCEPT'tir; istek kara listedeki bir adres gibi kabul edilmeyecek bir yerden gelmiyorsa sonraki aşama ACCEPT'tir. Ama ACCEPT yapılırken başka istekler de gelebilir. O sırada gelen isteklerin kaybolmaması, kaçırılmaması gerekir. Öngörülen trafik miktarına, yani ne yoğunlukta istek geleceğine göre LISTEN'e bir kuyruk yapısı oluşturması söylenir. Böylece o anda gelen istek yönlendirilirken diğer istekler kuyruğa alınabilir. Buna backlog denir: geriye doğru kaç kayıt tutulacağı. `QUEUE_SIZE` bunu gösterir. Kuyrukta yer yoksa gelen istek reddedilir.

### 7.4 Kapatma ve tanımlayıcı sınırı

Sunucu kodunun devamında gönderilen dosya yazılır ve sonunda `close` kullanılır. Yerel bir dosyayı kapatmak ile soketi kapatmak arasında hiçbir fark yoktur: hem dosya hem soket `close` ile kapatılır.

<!-- BELİRSİZ: Sunucu kodunun devamı (accept, dosya okuma ve close satırları) olan slayt karelerde yok; altyazıda "close F de close S" geçiyor ve "o time out da epey uzun bir time out" deniyor (01:00:58-01:01:01). Hangi zaman aşımından söz edildiği altyazıdan net değil. -->

Açılan soket iş bitince düzgün bir şekilde kapatılmalıdır. Bütün işletim sistemlerinde bir sürecin aynı anda açabileceği tanımlayıcı sayısının (dosya, soket ya da başka bir giriş/çıkış cihazı fark etmez) bir üst sınırı vardır. Kapatılmayan her soket bu sınırdan yer. Sınır bir noktada tükenir ve süreç artık hiç soket açamaz, bağlantı kabul edemez.

## 8. Taşıma protokollerinin öğeleri

Bu kısımda yine protokolden bağımsız genel kavramlar görülür, sonra bunların TCP ve UDP'deki karşılıklarına bakılır. Görülecek kavramlar:

- Adresleme
- Bağlantının kurulması (connection establishment)
- Bağlantının sonlandırılması (connection release)
- Hata kontrolü ve akış kontrolü
- Çoğullama (multiplexing)
- Olası en kötü durum: çökme kurtarma (crash recovery)

Taşıma katmanının çökmesi, sürecin kontrolsüz biçimde sonlanması, sürecin çalıştığı hostun yeniden başlaması gibi durumlardır. Çökme kurtarma, durum bilgisi yokken (durum bilgisine dayalı bir yapıda) mevcut yapının içinde yeniden yer alabilmektir.

Taşıma protokollerinde bağlantı yönelimli olanların karmaşıklığı daha fazladır. Bağlantısız taşıma protokolleri neredeyse hiçbir şey yapmaz: ağdan datagram olarak ne geliyorsa olduğu gibi yukarıya, yukarıdan ne geliyorsa olduğu gibi aşağıya iletir. Bağlantı kurma ve sonlandırma gibi araştırılması gereken ya da bugüne kadar üzerinde çok çalışılmış kısımları yoktur. Bu yüzden bu bölümde daha öğretici olduğu için ağırlıklı olarak bağlantı yönelimli protokoller üzerinden gidilir.

## 9. Adresleme: TSAP ve NSAP

Slayt başlığı "Addressing" (ekrandan, 01:05:00):

- Taşıma katmanı TSAP'ler ekler.
- Tek bir ağ (IP) adresine sahip bir hostta birden çok istemci ve sunucu çalışabilir.
- TSAP'ler TCP/UDP için portlardır.

NSAP, Network Service Access Point (ağ servisi erişim noktası); TSAP, Transport Service Access Point (taşıma servisi erişim noktası) demektir. İşletim sisteminin altında bir uygulama olmalı ve bu uygulama bir süreç olmalıdır. Sürecin zaten bir kimliği vardır. Bu süreç ağ üzerinden veri alıp vermek istiyorsa taşıma katmanıyla muhatap olmalıdır. O zaman süreç olarak bir kimliği olduğu gibi taşıma katmanı açısından da benzersiz bir kimliği olmalıdır. Buna TSAP denir.

Slayttaki şekil:

```text
Host 1                                Host 2
Uygulama katmanı:  Application        Server 1        Server 2
                   process (TSAP 1208)  (TSAP 1522)     (TSAP 1836)
Taşıma katmanı:    Transport connection: TSAP 1208 <-> TSAP 1522
Ağ katmanı:        NSAP                 NSAP
Veri bağlantı ve fiziksel katmanlar üzerinden iki host bağlanır.
```

Sağdaki hostta iki sunucu uygulaması vardır. Slaytta Server 1 ve Server 2 denmiştir; daha iyi canlanması için biri DNS sunucusu, diğeri SSH sunucusu olsun. Biri 1522 numaralı TSAP'te, diğeri 1836 numaralı TSAP'te çalışır. Soldaki uygulama 1208'den çıkar, kendi hostunun NSAP adresini de alır ve onunla karşı hosta gider. Orada 1522'ye yönlendirilir.

Arada ne kadar mesafe ve kaç atlama olursa olsun fiziksel, veri bağlantı ve ağ katmanlarından geçilerek ilerlenir. Ama Host 1'de ve Host 2'de taşıma katmanından geçiş vardır; bunların dışında topolojideki diğer düğümlerden geçerken paket hiçbir zaman ağ katmanının üstüne çıkmaz, çünkü ara düğümler atlama atlama (hop by hop) iletir. Taşıma katmanı geçişi yalnız kaynak ve hedef taraftadır.

TSAP'ler TCP ve UDP'de port olarak geçer ve bu protokollerde 16 bitle ifade edilir. Başka bir protokolde 8 bit ya da 32 bit olabilir; bu tamamen protokolün tanımına bağlıdır. Ama genel olarak bir taşıma protokolü taşıma seviyesinde adresleme ve buna bağlı olarak çoğullama/ayrıştırma sağlamak zorundadır.

## 10. Bağlantı kurma

### 10.1 Asıl sorun

Slayt başlığı "Connection Establishment (1)" (ekrandan, 01:10:00):

- Asıl sorun: paketler kaybolabilir (lost), bozulabilir (corrupted), gecikebilir (delayed) ve çoğalabilir (duplicated) olsa bile güvenilirliği sağlamak.
- Eski ya da çift bir paketi yeni sayma.
- (Kayıp/bozulma için ARQ ve sağlama toplamı kullan.)
- Yaklaşım: sıra numaralarını MSL'nin (Maximum Segment Lifetime) iki katı süre içinde, $2T = 240$ s, yeniden kullanma.
- Yaklaşım: bağlantı kurmak için üç yönlü el sıkışma.

Ağ katmanı güvenilmezdir. Bu dört durumdan asıl sıkıntılı olanlar gecikme ve çoğalmadır. Paket kaybolduysa hedefine gitmemiştir; karşı taraf paketin gelmediğini anlayabilir ama yanlış karar vermez. Paket bozulup hedefine gittiyse bu çok iyi bir durumdur, çünkü paketin bozulduğu fark edilir ve paket işlenmez.

Gecikmede ise şu sorun vardır: gecikmenin üst sınırı bilinmez. Ne kadar beklenirse gecikme sayılacaktır? Bir saniye daha beklenseydi ve paket o sırada gelseydi gecikme olmayacaktı. Ama saniyeler ya da milisaniyeler eklene eklene nereye kadar gidilecek, bilinmez. Bu yüzden bir yere bir üst sınır konur ve o sınır içinde gelmeyen paket kayıp kabul edilir. Böylece gecikme, daha kolay değerlendirilen ve çözülen bir senaryoya, yani kayba indirgenmiş olur.

Çift paket de ciddi bir sıkıntıdır. Paketin daha önce gelip gelmediğinin kaydı tutulmalıdır, çünkü bir durum yapısı vardır. Bir paket geldi ve durum değişikliğine yol açtı. Aynı paketten bir daha geldi ama durum zaten değişmişti. Geri alıp aynı geçişi tekrar mı yapmalı, yoksa bu paketin daha önce işlendiğini fark edip bir daha işlememeli mi? Tabii ki ikincisi. Bu yüzden bir paket tekrar geldiğinde bunun fark edilmesini sağlayan yöntemler gerekir.

Slayttaki iki mavi madde bunu net söyler: kayıp ya da bozulma varsa otomatik tekrar isteği (ARQ, Automatic Repeat reQuest) yapılır. ARQ veri iletişimi dersinde ayrıntılı görülmüştü (seçici tekrar, go-back-N gibi türleri vardır). Ama gecikme ya da çift paket varsa, gelmiş ve işlenmiş ya da zamanı geçmiş bir paket yeni bir paket gibi değerlendirilmemelidir.

### 10.2 Sıra numaraları ve MSL

Paketlerin taşıma seviyesinde sıralanabilmesi için önce sıra numaraları (sequence number) gerekir. Ağ katmanında bir paketin ağda en fazla ne kadar yaşayacağını belirleyen yaşam süresi (TTL, time to live) anlatılmıştı. TTL başlangıçta saniye cinsinden bir değer olarak tanımlanmış, sonra kolaylık için atlama sayısına dönüştürülmüştür. Buna bağlı olarak taşıma katmanında bir en uzun segment ömrü (MSL, Maximum Segment Lifetime) vardır.

Slaytta MSL iki dakika verilmiştir; iki katı 240 saniye, yani dört dakikadır:

$$2 \times \text{MSL} = 2 \times 120\ \text{s} = 240\ \text{s} = 4\ \text{dk}$$

İki dakika, tasarım yapıldığı dönemde o günün altyapısı, paket kaybı, gecikme ve tekrar gelme gibi şeyler öngörülerek ortaya atılmış bir mühendislik değeridir. Slayt notunda da MSL'nin 2 dakikasının muhafazakâr ve günümüzde büyük olasılıkla fazla yüksek bir mühendislik sınırı olduğu, iki katının ise ne paketin ne de o paketin onayının hâlâ ağda bulunamayacağını garanti etmek için kullanıldığı yazar (ekrandan, 01:15:00). Günümüzde fiber optik gibi altyapılar çok daha güvenilirdir, hata olasılıkları çok düşüktür ve hızlar çok yüksektir. Bu yüzden iki dakika gereksiz uzun gelebilir. Ama endüstri standardı olarak kabul edilmiştir ve herkesin dahil olduğu internet için bir değeri değiştirmek kolay değildir. Bunu kendi veri merkezinizde değiştirebilirsiniz: orada örneğin 100 gigabitlik fiber bağlantılar, $10^{-20}$ civarında hata olasılıkları ve sayısı belli atlamalar vardır; bu değer kontrollü biçimde azaltılabilir. Ama genel internette MSL 2 dakika, iki katı 4 dakikadır.

MSL'nin iki katı süre içinde sıra numaraları tekrar kullanılmaz. Bu süre içinde aynı sıra numarası tekrar kullanılırsa gelen segmentin eski mi yeni mi olduğunu ayırt etme şansı kalmaz. Böylece araya zaman cinsinden bir tampon (buffer) konmuş olur.

<!-- BELİRSİZ: "Connection Establishment (2)" slaydında (sıra numaralarının yasak bölgesini gösteren şekil) anlatım kısa ve slaydın karesi yok (01:16:59-01:17:24). -->

İkinci yöntem, yukarıdaki sorunlarla başa çıkmayı sağlayan üç yönlü el sıkışmadır (three-way handshake).

### 10.3 Üç yönlü el sıkışma

Slayt başlığı "Connection Establishment (3)": ilk paket için üç yönlü el sıkışma kullanılır; çünkü önceki bağlantıdan kalan bir durum yoktur, iki host da taze sıra numaraları verir; CR = Connect Request (ekrandan, 01:20:00).

```text
Host 1 (istemci)                           Host 2 (sunucu)
   |---- CR (seq = x) ---------------------->|
   |<--- ACK (seq = y, ACK = x) -------------|
   |---- DATA (seq = x, ACK = y) ----------->|
   (zaman aşağı doğru akar)
```

Slayt notu: ilk paket için, sıra numarasının daha önce alınıp alınmadığına bakarak çift olup olmadığı, bağlantılar arasında durum hatırlanmadan anlaşılamaz ve bu istenmez; bunun yerine üç yönlü el sıkışma kullanılır. İki hostun da taze sıra numarası (x ve y) vermesi kilit noktadır.

Burada Host 1 istemci, Host 2 sunucu görevindedir. İki tarafın sıra numaraları karşılıklı olarak değiş tokuş edilir. Buna senkronizasyon denir; TCP'de bu işlem için kullanılan kısaltma SYN'dir.

Sıra numaraları şu yüzden önemlidir: Host 2 kendisine gelen paketleri taşıma katmanında sıraya sokmalıdır. Bir sonraki adımda gelen paketin sıra numarası bir öncekinden büyük olmalıdır. +1 geliyorsa hemen arkasındakidir, +3 geliyorsa iki sonrasıdır. Bunlar biriktirilir, aradaki boşluklar belirlenir ve doldurulur. IP'de parçalama (fragmentation) anlatılırken büyük bir veri bayt bazında parçalara bölünüp sonra birleştiriliyordu; sıra numaraları bunu sağlar. El sıkışmayla Host 2 istemcinin, Host 1 de sunucunun sıra numarasını öğrenir: biri "benimki x", diğeri "seninki x'miş, benimki de y" der ve anlaşırlar. Bu el sıkışma üç aşamada yapıldığı için adı üç yönlü el sıkışmadır. Üç adımdan sonra veri akışı devam eder.

### 10.4 Üç yönlü el sıkışmanın koruduğu garip durumlar

Slayt başlığı "Connection Establishment (4)": üç yönlü el sıkışma garip durumlara karşı korur (ekrandan, 01:25:00):

- a) Çift CR. Sahte (spurious) ACK bağlantı kurdurmaz.
- b) Çift CR ve DATA. Aynısı, üstelik DATA reddedilir (yanlış ACK).

```text
a) Host 1                                   Host 2
      ... eski çift: CR (seq = x) ----------->|
   X <-- ACK (seq = y, ACK = x) --------------|
      |-- REJECT (ACK = y) ------------------>|

b) Host 1                                   Host 2
      ... eski çift: CR (seq = x) ----------->|
   X <-- ACK (seq = y, ACK = x) --------------|
      ... eski çift: DATA (seq = x, ACK = z) ->X
      |-- REJECT (ACK = y) ------------------>|
```

**Senaryo a:** Host 1 ve Host 2 daha önce el sıkışmış ve haberleşmişti. Ağdaki topolojinin bir azizliği yüzünden eski bir bağlantı isteği paketi ciddi bir gecikmeyle Host 2'ye gelir. Host 2 bağlantı isteğini ve `seq = x`'i görür ve sorgulamadan hemen kendi sıra numarası y ile x'i onaylayan ACK gönderir. Host 1'in o anda aktif olarak gönderdiği bir istek var mı? Yok; istek epey süre sonra gelmiştir. O zaman Host 1 kibarca REJECT der: "Bana böyle bir şey gönderdin ama benden sana gitmiş ve cevabını bekleyen bir bağlantı isteği yok."

**Senaryo b:** Daha abartılı durumda ağda veri paketleri de vardır. Yukarıdaki senaryonun arasına eski bir veri paketi girer: Host 1 henüz REJECT'i göndermeden Host 1'den Host 2'ye `seq = x, ACK = z` olan bir DATA paketi gelir. Host 2'nin bunu kabul etme şansı yoktur, çünkü ACK alanı yanlıştır (y olmalıydı). Ayrıca üç yönlü el sıkışma tamamlanmamıştır. En kötü ihtimalle bu veri paketi el sıkışmanın üçüncü paketi olabilirdi, ama ACK alanındaki değer yanlış olduğu için o da olamaz.

Bu senaryolarda karar ACK ve sıra numarası alanlarının değerleri üzerinden verilir. İlk maddede söylenen 2·MSL'lik zamansal tamponun, yani eski sıra numaralarının bu süre içinde tekrar kullanılmamasının önemi buradan gelir: bu kural, alanlardaki değerlerin yeni değerler olduğunu zamansal olarak garanti eder. Böylece Host 1 ve Host 2 bu değerleri güvenle değerlendirip eski paketleri düzgün biçimde reddedebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:07): Uygulamaların kendi aralarında değiş tokuş ettiği veri bütününe ne ad verilir? Taşıma, ağ ve bağlantı katmanlarındaki karşılıkları nelerdir?

> **Cevap (derste verildi):** Mesaj (message). Taşıma katmanında segment, ağ katmanında paket, bağlantı katmanında çerçeve (frame) denir. Mesaj istenen büyüklükte olabilir; alt katmanlara inerken parçalara bölünür.

**Soru 2** (derste sözlü, 00:19:48): Resmî belgelerde "taşıma adresi" diye geçen kavrama TCP/IP'de ve genel kullanımda ne ad verilir?

> **Cevap (derste verildi):** Port (port numarası). OSI terminolojisinde TSAP'tir; TCP ve UDP'de 16 bittir.

**Soru 3** (derste sözlü, 00:45:49): Bir uç noktaya aynı anda yalnız bir bağlantı yapılabilseydi, bir sunucu aynı anda n kişiye hizmet vermek için ne yapmak zorunda kalırdı? Pratikte bu nasıl çözülür?

> **Cevap (derste verildi):** n tane ağ adresi gerekirdi ve taşıma katmanındaki çoğullamanın anlamı kalmazdı. Pratikte ACCEPT primitifi gelen her bağlantı için ayrı bir uç nokta oluşturur (hoca bunu telefon santralinin iç hat aktarımına benzetti). Ayrıntı için bölüm 6.3'teki ders sonrası nota bakın.

**Soru 4** (derste sözlü, 00:35:36): Gelişmiş taşıma protokollerinde sunucu bağlantıyı kesebilir mi, bağlantı başlatabilir mi?

> **Cevap (derste verildi):** Sunucu mevcut bağlantıyı kesebilir ama bağlantı başlatamaz. Bağlantıyı her zaman istemci başlatır.

**Soru 5** (derste sözlü, 01:10:04): Gecikmenin üst sınırını biliyor muyuz? Bilmiyorsak geciken paket nasıl ele alınır?

> **Cevap (derste verildi):** Bilmiyoruz. Bir üst sınır konur; o süre içinde gelmeyen paket kayıp kabul edilir. Böylece gecikme, ARQ ile çözülebilen kayıp durumuna indirgenir.

**Soru 6** (derste sözlü, 01:16:02): MSL 2 dakika ise sıra numaraları ne kadar süre yeniden kullanılmaz? Neden?

> **Cevap (derste verildi):** $2 \times 120 = 240$ saniye (4 dakika). Bu süre içinde aynı sıra numarası tekrar kullanılırsa gelen segmentin eski mi yeni mi olduğu ayırt edilemez.

**Soru 7** (ekrandan, 01:25:00; derste sözlü, 01:22:44): Senaryo b'de eski bir CR'ye Host 2 `ACK (seq = y, ACK = x)` ile cevap verdikten sonra Host 2'ye eski bir `DATA (seq = x, ACK = z)` gelir. Host 2 bu paketi kabul edebilir mi?

> **Cevap (derste verildi):** Hayır. ACK alanı y olmalıydı ama z'dir, bu yüzden paket el sıkışmanın üçüncü adımı olamaz; ayrıca el sıkışma tamamlanmamıştır. Host 1 de bekleyen bir isteği olmadığı için `REJECT (ACK = y)` gönderir.

**Soru 8** (derste sözlü, 01:20:04): Sıra numaralarının üç adımda karşılıklı değiş tokuş edildiği bu yönteme ne ad verilir?

> **Cevap (derste verildi):** Üç yönlü el sıkışma (three-way handshake). TCP'de sıra numaralarının bu senkronizasyonuna SYN denir.

## Dersin Toparlaması

Bu derste taşıma katmanına giriş yapıldı. Taşıma katmanı, servis sağlayıcıların genelde güvenilmez datagram olarak işlettiği ağ katmanının üstüne uç hostlarda güvenilirlik ekler ve aynı ağ adresindeki uygulamaları port (TSAP) ile ayırt ederek çoğullama sağlar. Taşıma varlığı çekirdekte, kütüphanede ya da donanımda (offload) çalışabilir. Segment, paket ve çerçeve iç içe geçer; uygulama seviyesindeki birim mesajdır. Basit bağlantı yönelimli servisin primitifleri (LISTEN, CONNECT, SEND, RECEIVE, DISCONNECT) ve durum diyagramı üzerinden istemcinin aktif, sunucunun pasif rolü anlatıldı. Berkeley soketlerinde SOCKET, BIND ve ACCEPT öne çıkarıldı ve basit bir dosya sunucusunun istemci ve sunucu kodu incelendi.

Sonra taşıma protokollerinin öğelerine geçildi: adresleme, bağlantı kurma ve sonlandırma, hata ve akış kontrolü, çoğullama, çökme kurtarma. Bağlantı kurmada asıl sorunun gecikmiş ve çift paketler olduğu, bunun sıra numaralarını 2·MSL (240 s) boyunca yeniden kullanmamak ve üç yönlü el sıkışmayla çözüldüğü gösterildi. Derse bağlantı sonlandırma ve diğer öğelerle devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
