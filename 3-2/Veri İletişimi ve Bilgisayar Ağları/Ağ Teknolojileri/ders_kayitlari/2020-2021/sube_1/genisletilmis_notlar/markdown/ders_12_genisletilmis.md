# Ders 12 Genişletilmiş Notu: UDP, RPC, RTP ve TCP Protokolleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Teoriden Pratiğe: İnternetin Transport Protokolleri
- 2. UDP (User Datagram Protocol)
- 3. RPC (Remote Procedure Call)
- 4. RTP (Real-Time Transport Protocol)
- 5. Jitter ve Alıcı Tamponu
- 6. TCP'ye Giriş ve Servis Modeli
- 7. TCP Segment Başlığı
- 8. TCP Bağlantı Kurma: Three-Way Handshake
- 9. Bağlantı Sonlandırma ve TCP Durum Makinesi
- 10. TCP Sliding Window ve Flow Control
- 11. Silly Window Syndrome ve Delayed Acknowledgement
- 12. TCP Zamanlayıcı Yönetimi
- 13. TCP Congestion Control
- Örnek Sorular
- Dersin Toparlaması

## 1. Teoriden Pratiğe: İnternetin Transport Protokolleri

Bu ders, iki hocanın birlikte yürüttüğü ortak dersin transport katmanı bölümünün devamıdır. Önceki derste transport katmanının teorik tarafı, yani tasarım ölçütleri ve çalışma sırasında dikkat edilmesi gerekenler incelenmişti. Network katmanında yapıldığı gibi, şimdi bunların TCP/IP dünyasındaki pratik uygulamalarına bakılır.

TCP/IP'de transport katmanında iki aile vardır. Connectionless tarafta UDP ve onun üzerine kurulu real-time transport protokolü (RTP) bulunur. Connection-oriented tarafta TCP bulunur. Ağ katmanı (IP) zaten connectionless çalıştığı için, güvenilir connection-oriented hizmetin nasıl kurulduğu bu dersin asıl ilgi noktasıdır.

UDP bölümünün slaytı üç alt başlık sıralar (ekrandan, 00:05:00):

- Introduction to UDP
- Remote Procedure Call
- Real-Time Transport

## 2. UDP (User Datagram Protocol)

### 2.1 Başlık yapısı

Slayt UDP'yi şöyle tanımlar: "UDP (User Datagram Protocol) is a shim over IP. Header has ports (TSAPs), length and checksum." (ekrandan, 00:10:00). "Shim", iki şeyin arasına konan ince bir ara parça demektir; UDP de IP'nin üstüne çok az şey ekleyen ince bir katmandır. Başlıkta neredeyse hiçbir şey yoktur:

| Bitler 0-15 | Bitler 16-31 |
|---|---|
| Source port | Destination port |
| UDP length | UDP checksum |

(ekrandan, 00:10:00)

Source port ve destination port, önceki derste "transport service access point" (TSAP) diye konuşulan kavramın TCP jargonundaki adıdır. IP başlığında source ve destination IP adresi nasıl varsa, UDP başlığında da source ve destination port numarası vardır. Her ikisi de 16 bittir, yani 0 ile 65535 arasında değer alır. Port, "bu veri o hostta hangi prosesle ilişkili?" sorusunun cevabıdır. Her prosesin benzersiz bir kimliği vardır; bu kimlik, prosesin haberleşmek istediği port numarasıyla ilişkilendirilir. Böylece transport katmanı, network katmanından gelen veriyi hangi prosese yönlendireceğini ve bir prosesten geleni nereye göndereceğini bilir.

UDP length de 16 bittir ve başlıkla verinin toplam boyutunu verir. Başlık tek başına 8 byte olduğu için en küçük değeri 8'dir; üst sınırı 16 bitlik alanla belirlenir.

UDP checksum da 16 bittir. Hesabı IP header checksum'unun hesabıyla aynıdır: 1'e göre tümleyen (one's complement) aritmetikle yapılır. Alıcı tarafta checksum alanı da hesaba katılarak toplam alınır ve sonucun sıfıra denk gelmesi beklenir. Verinin doğruluğu uygulama için önemli değilse checksum hiç hesaplanmayıp 0 bırakılabilir. Slaytların devamında IP başlığıyla UDP başlığının birlikte checksum'a nasıl katıldığını gösteren bir hesap da vardır; derste yalnız anıldı.

> **Ek bilgi (derste anlatılmadı):** UDP checksum'u büyük olasılıkla yalnız UDP başlığı ve veriyi değil, IP başlığından alınan kaynak ve hedef adres, protokol numarası ve uzunluktan oluşan bir "pseudo header"ı da kapsar. Böylece yanlış hosta ya da yanlış protokole teslim edilmiş paketler de yakalanır.

> **Hocanın vurgusu:** UDP'nin protokol numarası 17'dir. IP başlığının protokol alanında 17 görülüyorsa o paket UDP transportu için kullanılıyor demektir. Bunu unutmayın.

### 2.2 Connectionless olmanın sonuçları

UDP connectionless bir transport protokolüdür. Bunun anlamı, oturum (session) mantığının olmamasıdır. Sıra numarası olmadığı için gidip gelen paketler birbiriyle ilişkilendirilemez. Aynı nedenle UDP fragmentation da yapmaz: bir UDP paketi karşı tarafa tek parça hâlinde gönderilir ve tek parça hâlinde alınır.

Burada "IP zaten parçalama ve birleştirme yapıyor" denebilir; bu doğrudur. Ancak performans ve kullanılabilirlik açısından ideal olan, bir UDP datagramının alttaki data link ve physical katmanın tek seferde taşıyabildiği en büyük frame boyutuna sığmasıdır. UDP üzerine kurulu üst seviye protokollerin çoğu datagramların parçalanması ve yeniden birleştirilmesiyle uğraşmaz; tek parça gönderilip tek parça alındıklarını varsayar. Bu, işin doğasındaki basitlikten gelir.

Transport katmanında hep flow control, congestion control ve hata durumunda yeniden gönderme (retransmission) yapılması gerektiği konuşulmuştu. UDP'de bunların hiçbiri yoktur. Bunlardan birine ya da birkaçına ihtiyaç varsa, UDP üzerine kurulan protokolü tasarlayan kişi bunu kendisi gerçeklemelidir. Real-time transport protokolleri ve RPC bunun örnekleridir.

### 2.3 UDP ne için kullanılır?

Bu eksikler UDP'yi işe yaramaz yapmaz. UDP, "bir soru sorup cevabını alacağım" türü işler için çok uygundur. En temiz örneği DNS'tir (Domain Name System): bir siteye bağlanmadan önce o sitenin adresi sorulur. Bir soru, bir cevap; fazlasına gerek yoktur. Bu tek hamlelik iş için UDP biçilmiş kaftandır ve zaten kullanılır.

Bu yapı bir fonksiyon çağrısına da benzer: bir işlem yapılır, cevabı alınır. Fonksiyon çağrısı normalde yerelde yapılır, ama uzaktaki bir sisteme de yapılabilir. Bir fonksiyonun döndürdüğü değer birden fazla parça hâlinde gelmez; argümanlar tek seferde aktarılır, fonksiyon işini yapar ve sonucu döndürür. Hem giden argümanlar hem dönen sonuç tek parça hâlinde alınıp verilebildiği için connectionless yapı buraya birebir oturur. Bu, bir sonraki konu olan RPC'ye geçişi sağlar.

## 3. RPC (Remote Procedure Call)

### 3.1 Tanım ve soyutlama

Slayt RPC'yi şöyle özetler (ekrandan, 00:20:00):

- RPC connects applications over the network with the familiar abstraction of procedure calls.
- Stubs package parameters/results into a message.
- UDP with retransmissions is a low-latency transport.

Klasik (prosedürel) programlama dillerinde bu kavrama remote procedure call (RPC), nesne yönelimli dillerde remote method invocation (RMI) denir. Aralarında hiçbir fark yoktur; yalnız programlama mantığına göre adları farklıdır.

Amaç, uzaktaki bir sistemde çalışan bir servisi çağırmaktır. Yerel fonksiyon çağrısının argümanları paketlenip ağ üzerinden uzaktaki sisteme gönderilmeli, orada çağrı yapılmalı ve sonuç ağ üzerinden geri alınmalıdır. Bunun bir yolu, kullanıcıya "ağ programlamasını da öğren, soketini kur, connect, send, receive çağrılarını kendin yap" demek olurdu. O zaman program yazan kişi bu ayrıntılarda boğulur; oradaki hataları çözmek ve performansla uğraşmak zorunda kalırdı. Oysa o anda kendi problemine odaklanması gerekir. RPC ve RMI bu noktada bir soyutlama sağlar.

### 3.2 Stub'lar ve çağrının adımları

İstemci ve sunucu tarafında "stub" denen kod parçaları vardır. Bunlar parametreleri ağ üzerinden aktarılmaya uygun biçime çevirir ve ağdan gelen parametreleri yerel metoda ya da fonksiyona aktarır. Stub'lar programcı tarafından yazılmaz; RPC/RMI paketinde hazır gelir. Kimin nereye çağrı yapacağı ve bunun nasıl gerçekleşeceği önceden belirlenmiştir. Programcı yalnız bir arayüz şablonu hazırlar: "şu fonksiyon şu parametreleri alır, şunu döndürür" gibi bir tanım dosyası yazılıp kenara konur, istemci ve sunucu kodları bundan oluşturulur.

Slayttaki şemada iki makine vardır (ekrandan, 00:20:00):

```text
Client CPU                                  Server CPU
  Client --(1)--> Client stub                 Server stub --(5)--> Server
                      |                            ^
                     (2)                          (4)
                      v                            |
              Operating system              Operating system
                      |                            ^
                      +----------(3) Network-------+
```

- 1. İstemci, client stub'ı sıradan bir yerel prosedür gibi çağırır.
- 2. Client stub parametreleri bir mesaja paketler ve işletim sistemine verir.
- 3. Mesaj ağ üzerinden sunucu makinesine gider.
- 4. Sunucunun işletim sistemi mesajı server stub'a verir.
- 5. Server stub parametreleri açar ve sunucu prosedürünü çağırır.

Sonuç aynı yolun tersinden geri döner.

### 3.3 Pointer sorunu ve verimlilik

İşin alt tarafı burada anlatıldığı kadar kolay değildir. C'nin en güzel yanlarından biri pointer'lardır; ama bir pointer'ı karşı tarafa parametre olarak göndermek sorundur, çünkü yerel bir adres gönderilmiş olur ve bu adres karşı tarafta hiçbir şey ifade etmez. Bunun için o adres bölgesindeki yapının olduğu gibi paketlenip önceden gönderilmesi gerekebilir. İkinci bir sorun, C'nin "programcı ne yaptığını bilir" mantığıyla tasarlanmış olmasıdır: bir pointer'ın gösterdiği bellek bölgesinin nerede bittiği bilinmez. Bu yüzden bir dizi geçirilirken yanında dizinin boyutu da geçirilir. Sonuç olarak RPC yapısının görevi, yerel veri görüntüsünü uzaktaki sistemde de oluşturmaktır.

Uzaktan çağrıda ne kadar az veri taşınırsa iş o kadar verimli olur. Veri sürekli karşıya taşınıp geri alınırsa iletimde geçen süre artar ve hesaplamayı uzak sistemde yapmanın bir anlamı kalmaz.

### 3.4 UDP ile yeniden gönderme

Slayttaki ikinci madde "UDP with retransmissions"dır. Ağa bağlı olarak paketler kaybolabilir ya da bozulabilir; ama "fonksiyonu çağırdım, sonucu gelmedi" diye bir durum kabul edilemez. Bu yüzden yeniden gönderme mekanizması devreye girmeli, çağrı kullanıcıya görünmeden (transparent) tekrarlanmalı ve sonuç alınmalıdır. RPC çoğunlukla güvenilir ve yüksek hızlı ağlarda kullanılır. Paket kaybının fazla, bağlantının sorunlu olduğu uzak bir sisteme RPC yapmak, bu sorunları baştan göze almak demektir.

TCP'de yeniden gönderim için acknowledgement beklenir ya da zaman aşımı (timeout) dolması beklenir. UDP üzerinde buna bile gerek olmayabilir; yapılan işe bağlıdır. Bir fonksiyonun tekrar tekrar çalıştırılmasında sakınca yoksa, cevap gelene kadar aynı istek hiç beklemeden sürekli yeniden gönderilebilir. Böylece kayıp anında beklenen süre en aza iner. Bunun ağ kaynakları açısından mantıklı olup olmadığı tartışmaya açıktır, ama yapılabilecek şeylerden biridir.

## 4. RTP (Real-Time Transport Protocol)

### 4.1 Hangi katman?

Hocalardan biri sınıfa RTP'nin hangi katmanda olduğunu sordu; bir öğrenci "transport olabilir mi?" diye cevap verdi. Cevap doğrudur: RTP de bir transport protokolüdür. İlginç olan, bunu UDP üzerinden sağlamasıdır; sanki bir protokol başka bir protokolün içindeymiş gibidir. Bu, data link katmanının içindeki MAC (medium access control) alt katmanına benzetilebilir: kendisi data link'tir, ama Ethernet gibi yayın (broadcast) yapan ağlarda farklı bir konuma gelir. RTP de kendisi bir transport protokolüdür ama UDP üzerine kuruludur.

Bu, UDP bölümünde söylenen şeyin birebir örneğidir. UDP'nin yapısından doğan kayıplara, yeniden gönderme ihtiyacına ve hatalara karşı önlem gerekiyorsa, bunu ya sistemi tasarlayan kişi uygulama seviyesinde yapar ya da ihtiyaç çok sayıda uygulamada ortaksa bu bir protokol olarak ortaya çıkar. Canlı video konferans ya da isteğe bağlı (on demand) video akışı gibi sürekli akış gerektiren işler bu türdendir ve RTP bunlardan biridir.

### 4.2 RTP bir kütüphanedir

Slaytın sol tarafındaki önemli ayrıntı şudur: RTP kernel'da değil, kullanıcı alanında (user space) bir kütüphane olarak bulunur. UDP ve TCP ise kernel'dadır. RTP bir yardımcı uygulama gibi düşünülebilir: normalde kendimizin yapmak zorunda kalacağı işleri hazır yapan, çağrılabilir bir kütüphanedir.

Çoklu ortam uygulamasından çıkan her şey, uygulamanın RTP kütüphanesindeki ilgili fonksiyonları çağırmasıyla bir RTP payload'una dönüştürülür. Önüne bir RTP header eklenir. Sonra paket soket arayüzü üzerinden UDP ile karşı tarafa gönderilir. Ağ düzgün çalışıyorsa paketler yeniden gönderme olmadan, kayıpsız, arka arkaya akarcasına gider. RTP'nin asıl katkısı hatalar, gecikmeler ve kayıplar olduğunda ortaya çıkar.

### 4.3 RTP başlığı

Slayttaki başlık şöyledir (ekrandan, 00:30:00):

| 32 bitlik satır | Alanlar |
|---|---|
| 1 | Ver., P, X, CC, M, Payload type, Sequence number |
| 2 | Timestamp |
| 3 | Synchronization source identifier |
| 4 ve sonrası (isteğe bağlı, kesikli çizgi) | Contributing source identifier |

Slaytın açıklaması: "RTP header contains fields to describe the type of media and synchronize it across multiple streams. RTCP sister protocol helps with management tasks." (ekrandan, 00:30:00)

Hocaya göre başlığın en önemli iki alanı sequence number ve timestamp'tir. UDP connectionless olduğu için oturum seviyesinde bir sıralama ya da bütünlük yoktur; her UDP datagramı kendi başına bir birimdir. Bunları ilişkilendirmek için sıra numarası gerekir. RTP başlığındaki sequence number 16 bittir, yani 65535'e kadar gider.

Diğer hoca bunu CC alanıyla birlikte düşünmek gerektiğini ekledi. RTP'nin yapmaya çalıştığı şey, birden fazla stream'i tek bir UDP stream'ine çevirmektir. Birden fazla stream, farklı kaynaklardan gelen çoklu ortam akışları demektir: bir yanda görüntü, bir yanda ses, bir yanda başka bir görüntü. Bu yüzden önce paketin hangi kaynaktan ve hangi stream'den geldiği bilinmelidir, çünkü bir kaynaktan birden fazla stream gelebilir. Sonra sequence number ile o stream içinde hangi parça olduğu bilinmelidir. Timestamp ise senkronizasyonu sağlar: kaynakla alıcı arasındaki zaman kayması çok büyürse alıcı bir yerde sıfırlama yapıp "buradan itibaren devam ediyorum" diyebilmelidir. Timestamp aynı zamanda jitter için de kullanılır.

Jitter, gecikmenin ortalama değerinden sapmasıdır; gecikmenin azalma ve artma yönünde oynamasıdır. Varyanstaki oynamalar doğrudan jitter olarak karşımıza çıkar.

Alanların tek tek anlamı:

- Version: Protokolün farklı sürümleri oluşursa iki tarafın birbirini doğru yorumlaması için sürüm numarası.
- P (padding): Paketin 4 byte'ın, yani 32 bitin katına tamamlanıp tamamlanmadığını söyler. Payload'da eksik varsa padding uygulanır; 32 bitin katı olmak iletim ve kontrol açısından avantaj sağlar.
- X (extension): Başlıkta ek bir extension header bulunup bulunmadığını gösterir.
- CC: İşe kaç kaynağın katıldığını, yani contributing source sayısını verir.
- M (marker): Anlamı payload type'a ve uygulamaya bağlıdır. Videoda bir frame'in başlangıcı, örneğin görüntünün yeniden kurulabildiği bir key frame olabilir; ses kaydında her saniyenin başı işaretlenebilir. Uygulamaya özgüdür.
- Sequence number, timestamp ve synchronization source identifier yukarıda anlatıldı.
- Contributing source identifier: Üretilen stream aslında karıştırılmış (mix) bir stream ise, karışıma katılan diğer kaynakları gösterir. Senkronizasyon, synchronization source identifier'a göre yapılır; diğer kaynaklar onun senkronuyla birlikte ilerler.

### 4.4 RTCP

> **Hocanın vurgusu:** RTCP'nin içindeki "TCP"nin Transmission Control Protocol ile hiçbir ilgisi yoktur. RTCP, real-time transport'un kontrol protokolüdür. Bu ad sonra sorularda kafa karıştırabilir.

RTCP'ye neden gerek vardır? Bir stream'i başlatmak, stream'de kesinti, gecikme ya da jitter olduğunda müdahale etmek için kaynakla hedef arasında kontrol mesajlaşması gerekir. Bu mesajlaşma doğal olarak içerikle aynı yapı üzerinde akar; yani dersin başında konuşulan in-band / out-of-band ayrımında burada in-band kontrol vardır. Kontrol, başlıktaki alanlar üzerinden sağlanır.

## 5. Jitter ve Alıcı Tamponu

### 5.1 Sabit hız, değişken hız

Quality of service konusunda constant rate, variable rate ve available rate trafikleri konuşulmuştu. Burada önemli olan işi constant rate ile variable rate arasında yönetebilmektir. Görüntü akışında ihtiyaç duyulan constant rate'tir: saniyede 25 ya da 30 frame denince frame'ler arasındaki aralık, yani bir periyot tanımlanmış olur. Bu sabit bir değerdir ve bozulmamalıdır.

Slayttaki örnek üç satırdan oluşur (ekrandan, 00:40:00):

- Packet departs source (constant rate): 1-8 numaralı paketler kaynaktan eşit aralıklarla çıkar.
- Packet arrives at buffer (variable rate): paketler tampona farklı gecikmelerle gelir.
- Packet removed from buffer (constant rate): paketler bir süre tamponda bekledikten (time in buffer) sonra yine eşit aralıklarla çıkarılıp oynatılır. 8 numaralı paket kesikli çerçeveyle gösterilir.

Slayttaki notlar: "Buffer at receiver is used to delay packets and absorb jitter so that streaming media is played out smoothly." ve "Packet 8's network delay is too large for buffer to help." Zaman ekseni 0-20 saniyedir.

Kaynakta işlemci gücü, bellek ya da disk G/Ç ile ilgili özel bir sorun yoksa, kaynak paketleri doğal olarak eşit zaman aralıklarıyla dışarı çıkarır. Ama ağ bu paketlere farklı gecikmeler uygular. Şekilde 1 numaralı paket, kaynaktan 2'nin çıktığı sırada tampona varır; 2 numaralı paket 4'ün çıktığı sırada varır; sonra 3, 4, 5 birbirine yakın gelir. Gecikmelerdeki bu farklar ve sonra aradaki farkın kapanması jitter'ı gösterir.

Paketler hedefe geldikleri anda oynatılsaydı, görüntüde duraksama ve bozulma, seste de garip durumlar oluşurdu. Diğer hoca bir de kodek kullanıldığını ekledi: veri bir kodlamadan (encoding) geçer ve bu kodlama belli bir sıra ve düzene göre çözülmelidir. Aksi hâlde internet üzerinden yapılan telefon konuşmalarındaki gibi cızırtılı sesler duyulur. Paketler bağımsız değerlendirilemez, çünkü akış hâlinde kodlanmıştır.

### 5.2 Tamponun sınırı: canlı yayın ve kayıtlı yayın

Hedef tarafında bir tampon mekanizması vardır. Tampon sonsuz boyutta değildir ve zaman açısından da bir üst sınırı, bir geçerliliği olmalıdır. Burada kayıtlı içerikle canlı içerik arasında fark vardır. Kayıtlı bir video ya da film izlenirken (playback) kaynak bekleyebilir, durabilir; veri tamponda istenildiği kadar tutulabilir. En kötü ihtimalle hizmet kalitesi düşer ve kullanıcı memnun kalmaz. Ama canlı yayında, örneğin birinin televizyonda açıklama yaptığı bir yayını izletirken, bir frame'in geçerliliği önceki ve sonraki frame arasındaki süre kadardır. Frame'leri on tane birikene kadar bekletip sonra oynatmanın anlamı yoktur; o sırada konuşmacı bambaşka bir şey anlatıyor olur.

Tampon her durumda gereklidir, ama boyutu (derinliği) duruma göre değişir. Tamponun var olma nedeni jitter'ı emmek, sönümlemektir; böylece hedef tarafta paketler eşit aralıklarla geliyormuş gibi düzgün oynatılır.

Slayttaki örnekte 8 numaralı paketin gecikmesi, tamponun zaman olarak emebileceği sınırın dışındadır. 1'den 7'ye kadar olan frame'ler kesintisiz oynarken 7'den 8'e geçişte bir boşluk oluşur; slayt buna "gap in playback" der. RTP oynatmadaki boşlukları yüzde yüz çözme iddiasında değildir, ama onları en aza indirmesi gerekir. Özetle: paketler kaynaktan constant rate ile çıkar, ağ yüzünden variable rate ile ulaşır, ama yeniden constant rate ile oynatılabilmeleri gerekir.

### 5.3 Yüksek ve düşük jitter

Sonraki slaytta yüksek ve düşük jitter için gecikme dağılımları karşılaştırılır. Her iki durumda da minimum gecikme neredeyse aynıdır. Düşük jitter'da gecikmeler büyük oranda belli bir noktada toplanır; ortalamadan sapma vardır (jitter'ı yaratan da bu sapmadır) ama fazla değildir, bu yüzden küçük bir tampon büyük olasılıkla yeter. Yüksek jitter'da ise dağılım çok geniştir; farklı gecikme değerleri için çok sayıda paket görülür ve bunları emmek kolay değildir.

<!-- BELİRSİZ: Yüksek ve düşük jitter karşılaştırma slaytının eksenleri ve değerleri karede yok; anlatım yalnız altyazıdan. -->

Bundan çıkan sonuç şudur: jitter ile baş etmek için alıcı, RTP başlığındaki timestamp bilgisini ve paketin kendisine gelme zamanını kullanarak jitter'ı gözlemlemeli ve tamponunu jitter'ın niteliğine göre ayarlamalıdır. Yine de tampon bir yere kadar ayarlanabilir; ondan sonra paketler kaçırılır (slaytta "miss"). Bu da yeniden senkronizasyon gerektirir. Yeniden senkronizasyonda RTP başlığındaki timestamp ve sequence number devreye girer ve akış bir noktadan yeniden başlatılır.

## 6. TCP'ye Giriş ve Servis Modeli

### 6.1 Güvenilmeyen ağ üzerinde güvenilir servis

TCP connection-oriented bir transport protokolüdür. Amacı, altta güvenilir olmayan (unreliable) bir ağ katmanı varken bunun üzerinde güvenilir bir servis sağlamaktır. İnternetworking yapısında birbirinden farklı özellikte ağlar birleştirilir; bunu olabildiğince esnek yapmak için IP katmanında güvenilirlik gibi şeylere fazla takılınmaz. Tasarımda bazen bir problemi üst katmanda çözmek daha makuldür. TCP/IP'de yapılan da budur: güvenilmeyen IP üzerinde güvenilir bir TCP servisi kurmak.

TCP bölümünün konu başlıkları slayttadır (ekrandan, 00:45:00):

- The TCP service model
- The TCP segment header
- TCP connection establishment
- TCP connection state modeling
- TCP sliding window
- TCP timer management
- TCP congestion control

Transport katmanında konuşulan durum diyagramı (istemci ve sunucu tarafında ne olunca hangi duruma geçildiği) TCP için de vardır. Flow control için sliding window kullanılır; sliding window yüzünden sistemde zamanlayıcılar da olmalıdır. Bu yüzden sliding window, timer yönetimi ve congestion control ayrı ayrı konuşulur.

### 6.2 Portlar ve soketler

Transport katmanında bir haberleşme adresine ihtiyaç vardır; bunun için port kullanılır. Portlar üzerinden haberleşmek için API'ler sağlanır; bu API'ler soketlerdir. $2^{16}$ tane port vardır. Bunların bir kısmı belli işler için ayrılmıştır: 0'dan 1023'e kadar olan 1024 port "well-known" portlardır. Hangi portun hangi servise atandığı IANA'nın listesinden (iana.org) görülebilir.

Slayttaki tablo (ekrandan, 00:50:00):

| Port | Protocol | Use |
|---|---|---|
| 20, 21 | FTP | File transfer |
| 22 | SSH | Remote login, replacement for Telnet |
| 25 | SMTP | Email |
| 80 | HTTP | World Wide Web |
| 110 | POP-3 | Remote email access |
| 143 | IMAP | Remote email access |
| 443 | HTTPS | Secure Web (HTTP over SSL/TLS) |
| 543 | RTSP | Media player control |
| 631 | IPP | Printer sharing |

Slaytın başlığı: "TCP provides applications with a reliable byte stream between processes; it is the workhorse of the Internet. Popular servers run on well-known ports." (ekrandan, 00:50:00)

Bu atamalar tarihsel süreçte ilerlemiş ve bir noktada karara bağlanmıştır. Bir servisin çok yaygın olması, well-known aralıkta olacağı anlamına gelmez; hoca örnek olarak Microsoft'un uzak masaüstü servisinin bu aralığın dışında, tuhaf bir portta çalıştığını söyledi. Yeni bir sunucu geliştirirken 1024'ün içinde olmak zorunda değilsiniz.

> **Ders sonrası not:** Hoca uzak masaüstü servisinin portunu "33.80 gibi bir şey" diye andı; Microsoft Remote Desktop (RDP) büyük olasılıkla 3389 numaralı portu kullanır.

Tablodaki bazı satırlar derste açıklandı:

- FTP'nin iki portu vardır: biri veri, biri kontrol. Kontrol bilgisi out-of-band gider. Kontrol kanalından bağlantı kurulur, oturum açılır, dizin listeleme gibi bir komut gönderilir; cevap veri kanalından gelir.
- SSH (secure shell), bir sisteme uzaktan bağlanıp komut çalıştırmak için kullanılır.
- SMTP (25) posta gönderme protokolüdür. POP-3 de posta erişimi içindir; ama tek posta erişim protokolü değildir, yanında IMAP vardır. Numaraları 110 ve 143'tür.
- HTTP 80'dir. Tarayıcıya yalnız alan adı yazılır, ama tarayıcı arka planda karşı makinenin 80 numaralı portunda çalışan web sunucusuyla konuşur. Bu port açıkça belirtilmez. Farklı bir portta çalışan bir servise bağlanırken adresin sonuna iki nokta ve port numarası yazılır (8080 gibi).
- HTTPS 443'tür. Adres "https" ile başlatıldığında port bilgisi bu şema üzerinden çözümlenir.
- RTSP, az önce konuşulan gerçek zamanlı akışların kontrolü içindir.
- IPP, ağ yeteneği olan bir yazıcıyı ya da bir bilgisayara bağlı yazıcıyı başkalarıyla paylaşmak için kullanılan protokoldür.

### 6.3 Byte stream

TCP'nin amacı kesintisiz, hatasız ve temiz bir byte stream oluşturmaktır. Hoca bunu dosya erişimine benzetti: bir dosyaya karakter karakter, satır satır ya da tampon tampon erişilebilir. En verimlisi tampon tampon erişmektir, ama uygulama gereği bazen karakter karakter erişmek gerekir. TCP'nin öngördüğü yapı, yerelde sahip olunan bu esnekliği, araya ağ katmanı girse bile birbirinden uzak sistemler arasında sağlamaktır. Performans açısından çok kötü olsa da TCP ile uzaktaki bir uygulamadan tek bir byte okunabilir. Bu, uzaktan yalnız bir byte geldiği anlamına gelmez; belki daha fazlası gelmiştir ama uygulama tamponda bekleyenden yalnız bir byte okur. Çözünürlük byte'tır.

Slayttaki örnekte dört segment vardır, her biri 512 byte gösterilmiştir. Boyutların eşit olmasının önemi yoktur; biri 500, biri 256, biri 1000 byte olabilirdi. Her segmentin bir IP başlığı ve bir TCP başlığı vardır. Hedefe ulaşınca A, B, C, D tek bir bütün olur ve uygulama bunu tek bir 2048 byte'lık parça olarak da, byte byte da okuyabilir.

> **Hocanın vurgusu:** TCP, birbirinden uzak uygulamalar arasında, sanki aynı sistemdeymiş gibi byte çözünürlüğünde bir stream oluşturur. Bunu hiçbir zaman unutmayın.

## 7. TCP Segment Başlığı

### 7.1 Alanlar

Slayttaki başlık (ekrandan, 00:55:00):

| 32 bitlik satır | Alanlar |
|---|---|
| 1 | Source port (16) / Destination port (16) |
| 2 | Sequence number |
| 3 | Acknowledgement number |
| 4 | TCP header length, kullanılmayan alan, CWR, ECE, URG, ACK, PSH, RST, SYN, FIN bayrakları, Window size |
| 5 | Checksum / Urgent pointer |
| 6 ve sonrası | Options (0 or more 32-bit words) |
| sonra | Data (optional) |

Slaytın açıklaması: "TCP header includes addressing (ports), sliding window (seq. / ack. number), flow control (window), error control (checksum) and more." (ekrandan, 00:55:00)

Başlık UDP'de olduğu gibi source port ve destination port ile başlar, çünkü X hostundaki hangi uygulamadan Y hostundaki hangi uygulamaya bilgi gideceği belirtilmelidir. Sonra sequence number ve acknowledgement number gelir. UDP'de bunlar yoktu; gerekirse üst protokolün koyması gerekiyordu, RTP bunun örneğiydi. TCP'de ise sıra numarası ve hangi segmente kadar alındığının onayı başlığın bir parçasıdır.

> **Hocanın vurgusu:** Sequence number ve acknowledgement number çok çok önemlidir. Sıra, neyin alındığı, neyin beklendiği ve hangi noktada olunduğu bu alanlarla takip edilir.

TCP header length 4 bittir. IP başlığında olduğu gibi buradaki değer 4 ile çarpılarak byte cinsinden uzunluk bulunur, çünkü TCP başlığı da 32 bitlik sınırlara, yani 4 byte'lık kelimelere oturtulmuştur.

Bayraklardan sonra 16 bitlik window size gelir. Önceki derste bir senaryo anlatılmıştı: A tarafı B'den 8 slot istiyor, B ise en fazla 4 slot verebileceğini söylüyordu. A bu 4'lük pencereyi 0, 1, 2, 3 diye dolduruyor, B tarafındaki uygulama veriyi çektikçe B'den A'ya onay gidiyor, A boşalan yerleri yeniden doldurabiliyordu. Orada bir kilitlenme (deadlock) senaryosu ve bunu önlemek için zamanlayıcı ihtiyacı da konuşulmuştu. Teoride görülen bu pencere yapısı pratikte window size alanı olarak karşımıza çıkar. Alıcı ile verici arasında akışın düzenlenmesidir: byte stream sağlanırken karşı tarafın alamayacağı kadar veri gönderilirse alıcı ezilir, çünkü o kadar tamponu olmayabilir.

Son olarak 16 bitlik bir checksum ve bir urgent pointer vardır.

### 7.2 Bayraklar

CWR ve ECE (congestion window reduced, explicit congestion notification) congestion ile ilgilidir ve o konuda ele alınır.

**URG ve urgent pointer.** Örnek: ağ üzerinden bir sisteme bağlı uzak bir terminal düşünün. İçinde binlerce dosya olan bir dizinde dosyaların adlarını, sahiplerini, son erişim zamanlarını ve boyutlarını listelemek için UNIX'te `ls -l` yazıyorsunuz. Liste ekranda durmadan akıyor. Bir yerde listenin uzun olduğuna karar veriyor ya da aradığınızı görüyor ve durdurmak istiyorsunuz: Ctrl-C'ye basıyorsunuz. Karşıdan size gelen akış bir bütündür; ama sizin Ctrl-C'nizin bu akıştan önce karşıya gidip işlenmesi ve sonucunun (akışı kesmesinin) gelmesi gerekir. Yerelde olsaydı bu işletim sistemine bir kesme ve sinyal olarak giderdi. Ağda bunu yapmanın yolu, paketin içinde URG bitinin set edilmesi ve urgent pointer'ın Ctrl-C verisini göstermesidir. Karşı taraf bu paketin diğerlerinden öncelikli olduğunu ve önce işlenmesi gerektiğini anlar; o an akış bütünlüğü önemli değildir. Buna bazen "expedited" de denir; kargo şirketlerinin öncelikli (expedited) gönderileri gibi.

**PSH (push).** Uygulamadan gelen veri her zaman hemen parçalanıp aşağı indirilmez; bir segmenti doldurmadığı sürece tamponda bekletilir. Alıcı tarafta da veri bir tampona girip belli bir miktara ulaşınca uygulamaya aktarılıyor olabilir. Bu gecikme yaratır. İş gerçekten acilse ve veri bir an önce uygulamaya verilmeliyse PSH bayrağı set edilerek gönderilir. Karşı taraftaki TCP bunu görünce paketi bekletmek yerine doğrudan uygulamaya verir. Uygulama "tamponda tutma, karşıya aktar" dediğinde bunun için ek bir veriye gerek kalmaz; PSH ile ifade edilir.

URG ve PSH aciliyeti halletmek için konmuş mekanizmalardır, ama ikisi de günümüzde doğrudan pek kullanılmaz. Urgent farklı cihazlarda ve işletim sistemlerinde farklı biçimde yorumlanır; kullanınca ne olacağı net değildir, bu yüzden kullanılmaması önerilir. Push yerine de pek çok API TCP_NODELAY gibi seçenekler sunar.

**ACK.** Segmentin içinde bir acknowledgement bulunup bulunmadığını söyler; sıfırsa pakette acknowledgement yoktur. Bir paket gelir ve ona karşılık bir cevap gönderilecektir; aynı paketle gelen verinin alındığı bilgisi de bunun içinde gönderilebilir (piggyback). ACK bunun için kullanılır.

**RST (reset).** Bir bağlantıda sorun ya da karşılıklı anlaşamama oluşmuşsa kullanılır. Nedeni aradaki bir router'ın gitmesi, makinelerden birinin kendini sıfırlaması ya da ilgili transport uç noktasının bağlantıyı kabul etmek istememesi olabilir. Reset bağlantıyı sıfırlamak için vardır.

**SYN ve FIN.** SYN "synchronize"dan, FIN "finish"ten gelir; bağlantı isteği göndermek ve bağlantıyı sonlandırmak için kullanılır.

### 7.3 Options ve veri

TCP başlığında bir options kısmı da vardır. Slayt bunu "0 or more 32-bit words" diye verir; hiç olmayabilir. Data da isteğe bağlıdır. Örneğin push yalnız bir bayrakla ifade edilebilir, ek veri gerekmez. Bağlantı kurulurken yalnız sıra numarasının gitmesi yeterlidir; bağlantı kurma ve sıfırlamada veri gitmez. Yani TCP başlığı mutlaka vardır, ama arkasında TCP verisi olmayabilir.

## 8. TCP Bağlantı Kurma: Three-Way Handshake

Three-way handshake'in gerçek hayattaki uygulamasında istemci sunucuya "gel aramızda senkronize olalım" der. Senkronizasyon, sıra numaralarının karşılıklı değiş tokuş edilmesidir. Hoca bunu bir örnekle anlattı: bir taraf "benim sıra numaram 5" der; öteki "tamam, anladım; benim sıra numaram da 7" der; ilk taraf "tamam, seninki 7" diye onaylar. Artık ilk taraf 6, 7, 8 diye gönderirken öteki 8, 9, 10 diye gönderir. Başlangıçta bu değerler düzgün değiş tokuş edildiyse her iki taraf da diğerinden gelecek paketlerin sırasını takip edebilir.

Teoriyle pratik arasındaki fark burada görülür. Teorik anlatımda en son onaylanan numara gönderiliyordu; gerçek hayatta ise beklenen numara gönderilir. İstemci sırasını $x$ olarak gönderir, sunucunun acknowledgement'ı $x+1$ olur. Sunucu sırasını $y$ olarak gönderir, istemci bunu $y+1$ ile onaylar; yani bir sonrakini.

Slaytın sol tarafı normal durumdur: bir taraf yalnız istemci, öteki yalnız sunucu gibi davranır. Sağ tarafta ise iki taraf aynı anda hem istemci hem sunucu gibi davranıp birbirine bağlantı açar (simultaneous open). Bu bir engel değildir. "Her bağlantı için three-way handshake gerekir, iki bağlantı için 6 mesaj lazım" denebilir; ama aynı zaman diliminde gerçekleştiği ve sıra numaraları ile acknowledgement'lar karşılıklı değiş tokuş edildiği için bu özel durum 4 mesajla çözülür. Ancak önce host 1 host 2'ye bağlantı kurar ve bu tamamlandıktan sonra host 2 host 1'e ayrı bir bağlantı kurarsa, ikinci bağlantı için bir three-way handshake daha gerekir ve toplam 6 mesaj olur.

Bağlantı kurmaya yönelik SYN saldırılarının ayrıntısı güvenlik dersine bırakıldı.

## 9. Bağlantı Sonlandırma ve TCP Durum Makinesi

### 9.1 Bağlantı nasıl kapatılır?

Hocalar slaytlarda bağlantı sonlandırma (connection release) slaytının bulunmadığını fark edip durum modeline geçmeden önce bunu sözlü olarak anlattı.

Bir bağlantı yapı olarak full duplex'tir: bir taraf gönderirken karşı taraf da gönderebilir. TCP gerçeklemesi bunu iki ayrı simplex gibi düşünür: A'dan B'ye bir simplex, B'den A'ya bir simplex. Bunlar birbirinden ayrı sonlandırılabilir. A artık B'ye veri göndermeyecekse bu yönü kapatır, ama B'den A'ya veri gelmeye devam edebilir.

Bir taraf bağlantıyı koparmak istediğini FIN paketiyle bildirir. FIN gönderen, karşı tarafın isteği aldığını ve kabul ettiğini bilmek için bir ACK bekler. Öteki yön için de karşı taraf bir FIN gönderirse buna da bir ACK gerekir.

> **Hocanın vurgusu:** Kontrol paketleri bir istisna değildir. Veri paketleri nasıl bozulabiliyor ve kaybolabiliyorsa FIN ve ACK paketleri de bozulabilir, kaybolabilir.

Bu yüzden FIN gönderen taraf ACK gelmesini belli bir süre beklemelidir. Durum makinesindeki FIN WAIT 1, FIN WAIT 2 gibi durumlar bu el sıkışma sırasında oluşan bekleme durumlarıdır. İstemci sunucuya FIN biti set edilmiş bir segment gönderince FIN WAIT 1'e girer ("işimi bitirdim"). Önceki derste konuşulduğu gibi karşı taraf da disconnect isteğini görünce kendi disconnect isteğini gönderir. Bir mesaj daha gerekir: "senden gelen disconnect isteğini de aldım, artık bağlantımızı kapatabiliriz."

### 9.2 TIME WAIT ve geç gelen paketler

Bunun ardından unutulmaması gereken bir şey vardır: ağda paketler hâlâ gelmeye devam edebilir. En son çıkan paketin en son geleceği kuralı yoktur; son çıkan paket ötekilerden önce gelebilir, daha önce çıkmış paketler sonra gelebilir. Bu, connectionless ve büyük ağlarda standart bir durumdur. Bir veri merkezinin içindeki ağda bunun olasılığı yok denecek kadar düşüktür, ama internetin coğrafi yapısı ve mesafeleri düşünüldüğünde karşılaşılabilir.

Bu yüzden durum tablosunda "Wait for all packets to die off" açıklaması vardır. Mantıksal olarak bağlantı kapanmış, iki taraf kapatmak için el sıkışmıştır. Ama ağdan kaynaklanan paketler akmaya devam edebilir; bunlar için ACK üretilmez, yalnız gelmeleri beklenir. Ağda bir felaket olup bu paketlerin hiç ulaşmaması da mümkün olduğundan bekleme sonsuz olamaz; bir zaman aşımına bağlıdır.

Bu zaman aşımı değerleri günümüzdeki standart TCP/IP gerçeklemelerinde hâlâ ilk zamanların ağ altyapısına, o zamanki bant genişliği ve gecikmelere göre belirlenmiş değerlerdir ve özellikle değiştirilmedikçe sunucularda öyle durur. Hoca örnek olarak bir bekleme süresinin 180 saniye olduğunu söyledi: mantıksal olarak kapanmış bir bağlantıya ait bir paket 3 dakika içinde gelebilir ve buna şaşırmamak gerekir.

> **Ders sonrası not:** TIME WAIT süresi büyük olasılıkla iki katı en uzun segment ömrü (2 × MSL) olarak tanımlanır ve işletim sistemine göre değişir (bazı sistemlerde 60 saniye, bazılarında birkaç dakika). Hocanın verdiği 180 saniye bir örnek değer olarak alınmalıdır.

Bu bekleme süreleri saldırılar için de kullanılabilir. Saldırının amacı bir servisi işlemez hâle getirmektir. Örneğin sürekli SYN göndererek bağlantı başlatmak (SYN saldırısı) bir süre sonra karşı tarafın açabileceği bağlantı sayısını bloklar. Bir başka yol, bağlantıyı kurup hiçbir şey göndermeden boş beklemektir: karşı taraf o hattan bilgi gelmediğini belli bir süre sonra anlayıp bağlantıyı kapatır, ama o süre boyunca kaynağı tüketilmiş olur. Kapanmış bir bağlantıya ait geç paketlerin bir süre kabul edilmesi de saldırganlara bir zaman penceresi tanır.

### 9.3 Durum tablosu

Basit transport protokolünde 4-5 durumlu bir durum makinesi üzerinden gidilmişti. TCP daha karmaşıktır ve 11 durumu vardır. Slayttaki tablo (ekrandan, 01:10:00):

| State | Description |
|---|---|
| CLOSED | No connection is active or pending |
| LISTEN | The server is waiting for an incoming call |
| SYN RCVD | A connection request has arrived; wait for ACK |
| SYN SENT | The application has started to open a connection |
| ESTABLISHED | The normal data transfer state |
| FIN WAIT 1 | The application has said it is finished |
| FIN WAIT 2 | The other side has agreed to release |
| TIME WAIT | Wait for all packets to die off |
| CLOSING | Both sides have tried to close simultaneously |
| CLOSE WAIT | The other side has initiated a release |
| LAST ACK | Wait for all packets to die off |

CLOSED en basit durumdur: ne aktif bir bağlantı vardır ne de gönderilmiş ya da alınması beklenen bir bağlantı isteği.

### 9.4 Durum diyagramı

Slayttaki diyagramın açıklamaları (ekrandan, 01:20:00): düz çizgi istemcinin normal yoludur, kesikli çizgi sunucunun normal yoludur, açık renkli çizgiler olağan dışı olaylardır, geçişler eğik çizgiyle ayrılmış "neden/eylem" biçiminde etiketlenir. Hoca, her şeyin siyah beyaz verilmesi yüzünden açık renkli çizgilerin zor ayırt edildiğini, diyagrama dikkatle bakmak gerektiğini söyledi.

Diyagramdaki geçişler (ekrandan, 01:20:00):

```text
Bağlantı kurma
  CLOSED      --CONNECT/SYN (3-way handshake 1. adım)--> SYN SENT      [istemci]
  CLOSED      --LISTEN/-->                               LISTEN        [sunucu]
  LISTEN      --SYN/SYN+ACK (2. adım)-->                 SYN RCVD      [sunucu]
  SYN SENT    --SYN+ACK/ACK (3. adım)-->                 ESTABLISHED   [istemci]
  SYN RCVD    --ACK/-->                                  ESTABLISHED   [sunucu]
  SYN SENT    --SYN/SYN+ACK (simultaneous open)-->       SYN RCVD
  LISTEN      --SEND/SYN-->                              SYN SENT
  SYN RCVD    --RST/-->                                  LISTEN
  LISTEN, SYN SENT --CLOSE/-->                           CLOSED

Aktif kapatma
  ESTABLISHED --CLOSE/FIN-->     FIN WAIT 1
  SYN RCVD    --CLOSE/FIN-->     FIN WAIT 1
  FIN WAIT 1  --ACK/-->          FIN WAIT 2
  FIN WAIT 1  --FIN/ACK-->       CLOSING
  FIN WAIT 1  --FIN+ACK/ACK-->   TIME WAIT
  FIN WAIT 2  --FIN/ACK-->       TIME WAIT
  CLOSING     --ACK/-->          TIME WAIT
  TIME WAIT   --(Timeout)/-->    CLOSED (başa dön)

Pasif kapatma
  ESTABLISHED --FIN/ACK-->       CLOSE WAIT
  CLOSE WAIT  --CLOSE/FIN-->     LAST ACK
  LAST ACK    --ACK/-->          CLOSED
```

Bağlantının kurulması için CLOSED'dan LISTEN'e, SYN SENT ya da SYN RCVD üzerinden ESTABLISHED'a geçilir; basit protokoldekine benzer durumlar vardır. Sonlandırma tarafında ise bir yanda FIN WAIT 1, FIN WAIT 2, CLOSING, TIME WAIT, öteki yanda CLOSE WAIT ve LAST ACK vardır; durumlar arasında epey geçiş bulunur. Yapı basit değildir, ama yerleşmiş, sorunları olabildiğince çözülmüş ve bugün kullanılan bir yapıdır.

## 10. TCP Sliding Window ve Flow Control

Önceki derste teorik olarak konuşulan sliding window burada birebir gerçek bir örnekle görülür. Orada 4 slot vardı; burada alıcının tamponu 4K boyutunda ve boştur. Slaytın sol tarafı: "TCP adds flow control to the sliding window as before. ACK + WIN is the sender's limit." (ekrandan, 01:25:00)

> **Ders sonrası not:** Hoca tamponu "4 kilobit" diye okudu; slayttaki birim byte'tır. Tampon 4 KB, yani 4096 byte'tır ve aşağıdaki bütün sıra ve onay numaraları byte sayar.

> **Hocanın vurgusu:** TCP/IP'de bütün acknowledgement'lar byte cinsindendir.

Örneğin adımları (ekrandan, 01:25:00):

- 1. Gönderici uygulama 2K yazar. Gönderici "2K, SEQ = 0" segmentini yollar. Alıcı tamponunun 2K'sı dolar.
- 2. 2K gönderildiğine göre byte indisleri 0'dan başlar, 2047'de biter. Alıcı 2048'i onaylar: "2048 ve sonrasını bekliyorum." Tamponun yarısı dolu olduğu için alabileceği en fazla veri 2048 byte'tır. Cevap: ACK = 2048, WIN = 2048.
- 3. Gönderici uygulama 2K daha yazar. Gönderici "2K, SEQ = 2048" segmentini yollar. Alıcının tamponu dolar (Full).
- 4. 2K'lık veri sorunsuz geldiği için alıcının beklediği bir sonraki byte 4096'dır. Tampon dolu olduğu için pencere 0'dır. Cevap: ACK = 4096, WIN = 0.
- 5. Gönderici bloklanır (sender is blocked): alıcı "bende senin için tampon kalmadı, gönderme" demiştir.
- 6. Alıcı tarafta uygulama 2K okur. Uygulama tek bir byte bile okuyabilirdi (bu, bir sonraki bölümdeki sorunlu duruma yol açar) ya da 4K'nın tamamını okuyabilirdi; örnekte 2K okur. Tamponun başındaki 2K boşalır, sondaki 2K dolu kalır.
- 7. Alıcı hemen göndericiye yazar. Beklediği byte değişmemiştir, ama pencere 0'dan 2048'e açılmıştır. Cevap: ACK = 4096, WIN = 2048. Yani "bana bir seferde 2048 byte gönderebilirsin."
- 8. Göndericinin elinde 2K'lık veri yoktur; belki yukarıdan bir push gelmiştir, "elindekini hemen gönder" denmiştir. Gönderici "1K, SEQ = 4096" yollar (sender may send up to 2K).
- 9. Bu 1K tamponun başına yerleşir, çünkü tampon dairesel (circular) kullanılır: sondan başa döner. Tamponun durumu: baştaki 1K dolu, ortadaki 1K boş, sondaki 2K dolu.

Bundan sonra alıcının göndereceği cevap derste sınıfa soruldu ve şöyle kuruldu (ara adım eklendi): yeni acknowledgement numarası $4096 + 1024 = 5120$ olur; pencere ise yalnız ortadaki boş 1K kadardır, yani WIN = 1024.

Böylece alt tarafta network katmanıyla birbirine bağlanmış, birbirinden uzak iki transport katmanı arasında flow control sağlanmış olur ve bu flow control sliding window ile sağlanır. Data link katmanındaki sliding window bir bağlantıya (single hop) aitti; burada aynı mekanizma çok atlamalı (multiple hop), uçtan uca transport seviyesinde gerçeklenir.

### 10.1 Pencere güncellemesi kaybolursa

Diğer hoca örnekteki bir riske dikkat çekti. Tampon boşalınca, uygulama 2K'yı okuduğunda, alıcı ACK = 4096 ile pencerenin açıldığını bildirir. Kontrol paketleri istisna olmadığı için bu paket de kaybolabilir; o zaman gönderici alıcının tamponunun boşaldığını hiçbir zaman öğrenemeyebilir.

Bunu çözmek için iki istisna konmuştur. Normalde alıcının tamponu doluyken göndericinin hiçbir şey göndermemesi beklenir. Ama:

- Gönderici bir **window probe** gönderebilir. Bu, alıcıya "sende yer var mı, pencereni bir daha söyler misin?" diye sormaktır. Gönderilmiş ama kaybolmuş bir pencere güncellemesi böylece yeniden alınabilir.
- Gönderici **urgent** veri gönderebilir.

## 11. Silly Window Syndrome ve Delayed Acknowledgement

Uygulamanın tek bir byte bile okuyabileceği daha önce birkaç kez söylendi. Önceki örnekle ilişkilendirerek düşünün: alıcının tamponu doludur ve uygulama yalnız bir byte okur. Bir byte'lık yer açılmıştır; alıcı göndericiye "bir byte gönderebilirsin" der ve pencereyi 1 byte olarak duyurur. IP başlığı 20 byte'tır, hiçbir seçenek yoksa TCP başlığı da 20 byte'tır. Yalnız bir byte'lık yer açıldığını anlatmak için 40 byte gönderilmiş olur. Karşı taraf da bir byte göndermek için yine 40 byte başlık kullanır. Hoca matematiksel verimi "80'de 1" diye özetledi; bu felaket kötü bir durumdur. Buna **silly window syndrome** denir: böyle küçük bir pencere boyutunu duyurmanın bir anlamı yoktur.

> **Ders sonrası not:** Tam hesapta 1 byte'lık pencere duyurusu 40 byte, ardından gelen veri segmenti $20 + 20 + 1 = 41$ byte'tır. Toplam 81 byte'ta 1 byte faydalı veri taşınır; verim yaklaşık $1/81 \approx 0{,}012$ olur. Hocanın "80'de 1" ifadesi bu oranın yuvarlanmışıdır.

Bu yüzden pencere değişikliğini bildiren paketler bir süre bekletilir, yani geciktirilir (delayed acknowledgement). Yer açılır açılmaz bildirilmez; amaç bu garip durumu ortadan kaldırmaktır. En azından bir başlık boyutu kadar yer açılması beklenir ki gönderilen bilgiyle taşınabilecek veri birebir olsun.

> **Ek bilgi (derste anlatılmadı):** Silly window syndrome'a karşı büyük olasılıkla alıcı tarafta Clark'ın çözümü (pencereyi ancak bir maksimum segment boyutu ya da tamponun yarısı kadar yer açılınca duyurmak), gönderici tarafta ise Nagle algoritması (küçük verileri biriktirip tek segmentte göndermek) kullanılır. TCP_NODELAY seçeneği Nagle algoritmasını kapatır.

## 12. TCP Zamanlayıcı Yönetimi

Slayt iki round-trip time (RTT) dağılımını karşılaştırır (ekrandan, 01:30:00):

- Sol grafik: "LAN case, small, regular RTT". Yatay eksen 0-50 mikrosaniyedir; dağılım 20 mikrosaniye civarında dar ve diktir, tepe olasılığı yaklaşık 0,27'dir. Zaman aşımı T, dağılımın hemen sağında yaklaşık 26 mikrosaniyededir.
- Sağ grafik: "Internet case, large, varied RTT". Yatay eksen 0-50 milisaniyedir; dağılım yaklaşık 5 ile 45 milisaniye arasına yayılmış, basık bir eğridir (tepe yaklaşık 0,04). İki aday zaman aşımı gösterilir: T1 yaklaşık 26, T2 yaklaşık 45 milisaniyede.

Slayttaki metin: "TCP estimates retransmit timer from segment RTTs. Tracks both average and variance (for Internet case). Timeout is set to average plus 4 x variance." (ekrandan, 01:30:00)

İki grafiğin farkı, farklı katmanlardan elde edilmiş RTT'ler olmalarıdır. Soldaki data link katmanına, yani tek bir bağlantıya aittir. Sağdaki transport katmanındaki RTT'dir: birbirinden farklı karakteristikte atlamalardan (yerel ağ, metropolitan ağ, geniş alan ağı, belki uydu) geçen bir bütünü ifade eder ve internete daha uygundur. Soldaki mikrosaniye ölçeğindedir ve daha dik, dar bir dağılımdır; RTP'de jitter'ı incelerken görülen düşük jitter grafiğine benzer. Sağdaki daha basık ama geniştir; varyans çok oynar.

TCP, gönderdiği bir segmentin acknowledgement'ını ne kadar beklemesi gerektiğini dinamik olarak hesaplar. Sabit bir değer yoktur, çünkü farklı yerlere gönderiyor olabilir. Bunun için ortalama ve varyansa bakar; zaman aşımını ortalama artı 4 kere varyans olarak ayarlar:

$$\text{Timeout} = \text{ortalama RTT} + 4 \times \text{sapma}$$

Ortalama, işletim sistemlerinden bilinen alfa değeriyle yapılan üstel ağırlıklı hareketli ortalama (EWMA, exponential weighted moving average) ile güncellenir: RTT'nin şimdiki kestirimine bir önceki kestirim ile yeni ölçümün $\alpha$ ve $1-\alpha$ ağırlıklarıyla katılmasıdır.

> **Ek bilgi (derste anlatılmadı):** Standart TCP'de (büyük olasılıkla RFC 6298) bu hesap şöyledir: $\text{SRTT} \leftarrow (1-\alpha)\,\text{SRTT} + \alpha\, R$, $\text{RTTVAR} \leftarrow (1-\beta)\,\text{RTTVAR} + \beta\,|\text{SRTT} - R|$, $\text{RTO} = \text{SRTT} + 4\,\text{RTTVAR}$; tipik değerler $\alpha = 1/8$, $\beta = 1/4$'tür. Buradaki "varyans" aslında ortalama mutlak sapmadır; karekök gerektirmediği için hızlı hesaplanır.

## 13. TCP Congestion Control

Congestion control slaytlarına (yaklaşık 7 slayt) derste ayrıntılı girilmedi; temelleri önceki derslerde anlatıldığı için öğrencilerin kendilerinin incelemesine bırakıldı. Daha önce denge (balans) noktası ve fairness eğrisi anlatılmıştı. Asıl önemli olan, artışın (increase) additive ya da multiplicative, azalışın (decrease) da additive ya da multiplicative yapılabilmesidir. TCP'de kullanılan yöntem additive increase, multiplicative decrease (AIMD) biçimindedir.

Slaytlardaki iki grafik TCP Tahoe ve TCP Reno'ya aittir. İkisi de testere dişi biçimindedir: pencere bir eşiğe (threshold) kadar büyür, sonra düşer. Hoca ikisi arasındaki temel farkın, her seferinde pencerenin nereye kadar indiği olduğunu söyledi.

<!-- BELİRSİZ: Altyazıda hangi grafiğin "her seferinde sıfıra indiği" net değil; congestion control slaytlarının karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** Büyük olasılıkla TCP Tahoe'da her kayıpta congestion window bir segmente (pratikte en alta) iner ve slow start yeniden başlar. TCP Reno'da üç kopya ACK ile fark edilen kayıpta pencere yarıya iner ve fast recovery ile oradan doğrusal artışa devam edilir; bu yüzden Reno'nun testere dişi en alta inmez.

Performans konuları (hızlı ağlar, hızlı segment işleme, long fat networks gibi) derste işlenmedi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:25:30): Real-time transport protocol (RTP) sizce hangi katmandadır?

> **Cevap (derste verildi):** Bir öğrenci "transport" diye cevap verdi ve hoca onayladı. RTP bir transport protokolüdür, ama UDP üzerine kurulur ve kullanıcı alanında bir kütüphane olarak çalışır.

**Soru 2** (derste sözlü, 00:31:36): Jitter nedir?

> **Cevap (derste verildi):** Gecikmenin ortalama değerinden sapmasıdır; gecikmenin azalma ve artma yönünde oynamasıdır. Varyanstaki oynamalar doğrudan jitter olarak görülür.

**Soru 3** (derste sözlü, 01:07:51): Three-way handshake'te istemci sırasını $x$, sunucu sırasını $y$ olarak gönderiyor. Her iki taraf acknowledgement alanında hangi değeri döndürür?

> **Cevap (derste verildi):** Sunucu $x+1$, istemci $y+1$ döndürür. Pratikte son alınan değil, beklenen bir sonraki numara gönderilir.

**Soru 4** (derste sözlü, 01:08:40): İki host birbirine aynı anda bağlantı açarsa (simultaneous open) kaç mesaj gerekir?

> **Cevap (derste verildi):** 6 değil 4 mesaj yeter, çünkü sıra numaraları ve acknowledgement'lar aynı zaman diliminde karşılıklı değiş tokuş edilir. Bağlantılar art arda kurulursa 6 mesaj gerekir.

**Soru 5** (ekrandan, 01:25:00; derste sözlü, 01:21:06 ve 01:23:06): 4 KB'lık alıcı tamponunda sliding window örneği. Gönderici "2K, SEQ = 0" yolluyor. (a) Alıcı hangi ACK ve WIN değerleriyle cevap verir? (b) İkinci "2K, SEQ = 2048"den sonra cevap nedir? (c) Uygulama 2K okuduktan sonra cevap nedir? (d) Gönderici sonra 1K yolluyor; sıra numarası nedir? (e) Bundan sonra alıcının cevabı ne olur?

> **Çözüm (derste verildi):** (a) Byte'lar 0-2047 alındı, beklenen 2048; tamponun yarısı boş: ACK = 2048, WIN = 2048. (b) Tampon doldu, beklenen 4096: ACK = 4096, WIN = 0; gönderici bloklanır. (c) Baştaki 2K boşaldı: ACK = 4096, WIN = 2048. (d) SEQ = 4096; veri dairesel tamponun başına yerleşir. (e) ACK = 4096 + 1024 = 5120, WIN = 1024 (baştaki 1K ve sondaki 2K dolu, ortadaki 1K boş).

**Soru 6** (derste sözlü, 01:26:58): Alıcının tamponu doluyken uygulama yalnız 1 byte okur ve alıcı hemen 1 byte'lık pencere duyurursa verim ne olur?

> **Cevap (derste verildi):** 20 byte IP ve 20 byte TCP başlığıyla 40 byte, yalnız 1 byte'lık yer açıldığını bildirmek için harcanır; karşı taraf da 1 byte göndermek için yine 40 byte başlık kullanır. Hoca verimi "80'de 1" diye verdi (tam hesapta 81 byte'ta 1 byte). Bu silly window syndrome'dur; çözüm pencere güncellemesini geciktirmektir.

## Dersin Toparlaması

Bu derste transport katmanının teorisinden İnternet'teki pratik protokollere geçildi. UDP, IP'nin üzerine yalnız port, uzunluk ve checksum ekleyen ince bir katmandır; sıra numarası, flow control, congestion control ve yeniden gönderme yoktur. Bu sadelik DNS gibi tek soru-tek cevap işlerine ve uzak fonksiyon çağrısına (RPC) çok uygundur. RPC'de stub'lar parametreleri paketler ve programcıyı ağ ayrıntılarından kurtarır, ama pointer gibi yerel adresler sorun yaratır. RTP, UDP'nin eksiklerini çoklu ortam için tamamlayan, kullanıcı alanında çalışan bir kütüphanedir; sequence number, timestamp ve kaynak kimlikleriyle birden fazla stream'i senkronize eder, RTCP ile kontrol edilir. Alıcı tamponu jitter'ı emerek sabit hızla oynatmayı sağlar, ama çok geciken paket oynatmada boşluk yaratır.

TCP ise güvenilmeyen IP üzerinde güvenilir, byte çözünürlüğünde bir stream kurar. Başlığındaki sequence ve acknowledgement numaraları sırayı, window size flow control'ü, checksum hata kontrolünü sağlar; bayraklar acil veri, push, reset, bağlantı kurma ve kapatma içindir. Bağlantı three-way handshake ile kurulur, her yön ayrı FIN/ACK ile kapatılır ve 11 durumlu bir durum makinesiyle yönetilir. Sliding window örneğinde ACK + WIN'in göndericinin sınırı olduğu, pencere güncellemesi kaybolursa window probe'un, küçük pencere duyurularına karşı da delayed acknowledgement'ın kullanıldığı görüldü. Zaman aşımı RTT ortalaması ve sapmasından dinamik olarak hesaplanır. Congestion control'de TCP'nin AIMD kullandığı ve Tahoe ile Reno'nun testere dişi davranışı anıldı; ayrıntılar slaytlara bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
