# Ders 7 Çalışma Özeti: İnternet Kontrol Protokolleri (ICMP, ARP, DHCP), MPLS, OSPF, BGP, IP Multicast ve Mobil IP

## Genel Konular

- IP'nin yardımcı kontrol protokolleri
  - IPv4 hâlâ fiilî (de facto) standart olduğu için ağ katmanının kalan konuları IPv4 üzerinden işlenir.
  - IP tek başına çalışmaz; kontrol ve yönetim (control and management) için yanında üç protokol öne çıkar: ICMP, ARP ve DHCP (ekrandan, 00:05:00).
- ICMP (Internet Control Message Protocol)
  - Bir hosttaki IP katmanının başka bir hosttaki ya da routerdaki IP katmanıyla yatay olarak kontrol amaçlı mesajlaşmasını sağlar. ICMP mesajları normal IP paketleri içinde taşınır; üst ve alt katmanı etkilemez.
  - Başlıca mesaj türleri slayttaki tabloda verilir (ekrandan, 00:20:00):

    | Mesaj türü | Açıklama |
    |---|---|
    | Destination unreachable | Paket teslim edilemedi |
    | Time exceeded | TTL alanı 0'a ulaştı |
    | Parameter problem | Geçersiz başlık alanı |
    | Source quench | Choke (boğma) paketi |
    | Redirect | Routera "coğrafyayı" öğretir |
    | Echo ve Echo reply | Makinenin ayakta olup olmadığını denetler |
    | Timestamp request/reply | Echo gibi, ama zaman damgalı |
    | Router advertisement/solicitation | Yakındaki routeri bulur |

  - Echo/echo reply günlük hayatta `ping` ile kullanılır; dönüş süresi (round trip time) ölçülür. Timestamp request/reply gecikme ölçümünü doğrudan ağ katmanına bırakır.
  - Traceroute, time exceeded mesajını kullanır: TTL 1, 2, 3, ... diye artırılarak gönderilen paketler sırayla her hop'ta ölür ve her router geri mesaj döndürdüğü için yol üzerindeki bütün routerlar bulunur.
  - Destination unreachable, hedefe ulaşılamadığında ya da "Do Not Fragment" biti set edilmiş bir paketin parçalanması gerektiğinde gelir.
- ARP (Address Resolution Protocol)
  - Ağ katmanı hosta IP adresiyle erişir, ama yerel ağda teslim fiziksel adresle (Ethernet'te MAC adresi) yapılır. ARP, IP adresine karşılık gelen MAC adresini bulan yardımcı protokoldür. ARP olmasaydı eşleşmelerin elle yazılması gerekirdi.
  - Sorgu, bütün bitleri 1 olan yayın (broadcast) MAC adresine (FF:FF:FF:FF:FF:FF) gönderilir; adresin sahibi doğrudan sorana cevap verir.
  - Hostlar ARP tablosu tutar, kayıtların bir yaşam süresi (TTL) vardır.
  - Router yayınları bir LAN'dan diğerine geçirmez; iki taraftaki adresleri ayrı ayrı öğrenir. Proxy ARP'de bir host, başka bir hostun adına ARP sorgularına cevap verir.
- DHCP (Dynamic Host Configuration Protocol)
  - Bir hostun IP ağına katılması için IP adresi, ağ maskesi (prefix), ağ geçidi (gateway) adresi ve bir, tercihen iki DNS sunucu adresi gerekir.
  - Büyük ve dinamik ağlarda bu bilgiler elle verilemez; DHCP bunu otomatikleştirir. Öncülü BOOTP'dir.
  - Adres belirli bir süre için kiralanır (lease); süre bitmeden yenilenmezse geri alınır.
- Etiket anahtarlama ve MPLS
  - MPLS (Multi-Protocol Label Switching), paketleri önceden kurulmuş yollar boyunca etikete göre iletir; ISP'ler QoS için kullanabilir.
  - MPLS başlığı PPP ile IP başlığı arasına girer; 32 bittir: 20 bit etiket, 3 bit QoS, 1 bit S, 8 bit TTL (ekrandan, 00:50:00).
  - Etiket, MPLS ağına girişte (label edge router) IP adresine göre eklenir, çıkışta kaldırılır; içerideki routerlar (label switch router) yalnız etikete bakar (ekrandan, 00:55:00).
- OSPF (Open Shortest Path First)
  - Link state yönlendirmenin TCP/IP'deki standart, açık iç yönlendirme (interior routing) protokolü uygulamasıdır.
  - Ağı ağırlıklı kenarlı bir graf olarak modeller; LAN'lar tek düğümdür, yayın LAN'ı iyi bağlı bir düğüm olarak modellenir (ekrandan, 01:10:00).
  - Büyük bir otonom sistemi, bir omurga (backbone, alan 0) alanına bağlı alanlara böler (ekrandan, 01:15:00).
  - Her router Dijkstra algoritmasıyla en kısa yolları hesaplar.
- BGP (Border Gateway Protocol)
  - Birbirine bağlı otonom sistemler arasında yol hesaplayan dış yönlendirme (exterior routing) protokolüdür; asıl görevi ağların politika kısıtlarına uymaktır (ekrandan, 01:20:00).
  - Mesajlar ön ek (prefix), AS yolu (AS path) ve sonraki hop IP'sini (next hop) taşır; AS yolu döngüleri saptamak içindir (ekrandan, 01:25:00).
- İnternet multicast
  - Grup adresleri D sınıfındadır; grup üyeliğini IGMP yönetir. Yollar PIM gibi protokollerle hesaplanır: yoğun (dense) modda budamalı RPF, seyrek (sparse) modda çekirdek tabanlı ağaçlar (ekrandan, 01:30:00).
  - IP multicast, veri merkezi ya da kablolu TV ağı gibi tek bir ağın içi dışında pek kullanılmaz.
- Mobil IP
  - Hareketli host, sabit IP'sine ev ajanı (home agent) aracılığıyla erişilebilir. Yabancı ağda yabancı ajan (foreign agent) ona geçici bir care-of adresi verir; ev ajanı paketleri bu adrese tüneller (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- ICMP ile IGMP karıştırılmamalı
  - Adları yalnız bir harfle (C/G) ayrılır, ama işlevleri tamamen farklıdır: ICMP IP katmanının kontrol mesajlarını taşır, IGMP multicast grup üyeliğini yönetir.
- Source quench "yangına benzin dökmek" gibidir
  - Tıkanmış bir ağda kaynağa geri choke paketi göndermek ağa ek trafik bindirir ve tıkanıklığı artırabilir.
- ARP katmanlı yapıyı kısmen ihlal eder
  - Ağ katmanı, alt katmanın adresini (MAC) bilmek zorunda kalır; ARP olmadan yerel ağdaki iki host arasında IP trafiği mümkün değildir.
- ARP kayıtlarının yaşam süresi olmalı
  - Hostlar kapanıp açılabilir, ağ kartı değişebilir. Eski MAC adresi tabloda kalırsa host, kayıt elle silinene kadar erişilemez olur.
- BGP'deki kısıtlar teknik değil yönetimseldir
  - İç yönlendirmede ölçüt gecikme, bant genişliği, paket kaybı gibi teknik değerlerdir. BGP'de ise ticari, siyasi ve rekabete dayalı kurallar belirleyicidir.
- MPLS, datagram ağı üzerinde devre benzeri bir yapı kurar
  - Sanal devrede devre kimliğine göre iletim yapıldığı gibi, MPLS ağı içinde yalnız etikete göre hızlı iletim yapılır.
- Slaytlar yalnız özettir
  - Slaytta az şey yazsa da derste çok ayrıntı anlatılır; ek ayrıntılar ders kitabındadır (Tanenbaum ve Wetherall).

## Kısa Tekrar Notları

- IP'nin üç yardımcı protokolü: ICMP (hata/kontrol), ARP (IP → MAC), DHCP (otomatik yapılandırma).
- `ping` → echo/echo reply; `traceroute` → artan TTL + time exceeded.
- DF biti set edilmiş ve parçalanması gereken paket → destination unreachable.
- Redirect: router, hosta bu hedef için daha uygun bir router olduğunu bildirir.
- Router advertisement/solicitation: host yerel ağdan çıkış routerini bulur.
- ARP sorgusu MAC yayın adresine (48 bitin hepsi 1) gider; cevap doğrudan sorana döner. Sorgu, soranın MAC adresini de taşıdığı için karşı taraf onu ayrıca sormaz.
- Proxy ARP: bir host başka bir host adına ARP cevabı verir (mobil IP'de ev ajanı).
- DHCP'nin verdikleri: IP adresi, maske/prefix, gateway, DNS sunucuları; adres bir kira (lease) süresiyle verilir.
- MPLS etiketi 32 bit: 20 etiket + 3 QoS + 1 S + 8 TTL; $2^{20}$ farklı etiket, $2^3 = 8$ QoS sınıfı (0–7).
- OSPF = link state yönlendirmenin standart uygulaması; alan 0 omurgadır; Dijkstra kullanılır.
- OSPF mesajları: Hello, Link State Update, Link State Ack, Database Description, Link State Request.
- BGP = otonom sistemler arası, politika tabanlı yönlendirme; AS yolu ile döngü tespiti.
- BGP ilişki türleri: transit (başkası için taşınan trafik), customer, peer (eşdeğer ağlar).
- Multicast: D sınıfı adresler, IGMP üyelik, dense → RPF + budama, sparse → çekirdek tabanlı ağaç.
- Mobil IP: home agent, foreign agent, care-of adresi, tünelleme; IPv6 bu karmaşıklığı büyük ölçüde ortadan kaldırır.

## Detaylı Açıklamalar

- ICMP ve zaman ölçümü
  - Yönlendirmede yolun tıkalı ya da açık olduğu gecikmeye bakılarak anlaşılır. Bir paketin karşı ağ katmanına gidip geri dönmesine kadar geçen süre round trip time'dır; gidiş ve dönüş eşit olmayabilir, ama kolaylık için tek yön süresi yarısı kabul edilir. Bu ölçüm uygulama katmanında da yapılabilir, ama sonuç yine ağ katmanına aktarılmak zorunda olduğundan ölçümün doğrudan ağ katmanında, ICMP timestamp request/reply ile yapılmasına karar verilmiştir.
  - Yalnız karşı tarafın ayakta olup olmadığı merak ediliyorsa echo/echo reply yeterlidir. Ölçülen, aradaki hop sayısından bağımsız olarak toplam dönüş süresidir.
- Parameter problem ve başlık sağlaması
  - IP başlık sağlaması (header checksum) güçlü bir hata denetimi değildir. Bazı çok bitli hatalar fark edilmeyebilir; sağlama doğru çıkıp başlıktaki bir alan geçersiz bir değer taşırsa parameter problem mesajı döner.
- Redirect ve router keşfi
  - Redirect'te router paketi yine iletir, ama kendi yönlendirme tablosuna göre aynı ağda daha uygun bir router olduğunu bildiği için paketi ilk gönderen hosta "bundan sonra bu hedefe şu router üzerinden gönder" mesajı yollar. Bu bir optimizasyondur.
  - Router advertisement/solicitation, DHCP'nin olmadığı daha ilkel bir durumda IP ayarlarını bilen ama yerel ağdan nasıl çıkacağını bilmeyen hostun, kontrollü bir yayınla yerel ağdaki routeri bulmasını sağlar. Router olan host cevap verir.
- ARP örneği (ekrandan, 00:30:00)
  - Solda CS ağı (192.32.65.0/24): Host 1 (IP1 = 192.32.65.7, E1), Host 2 (IP2 = 192.32.65.5, E2), routerin bu taraftaki arayüzü E3 (192.32.65.1). Sağda EE ağı (192.32.63.0/24): Host 3 (IP3 = 192.32.63.3, E5), Host 4 (IP4 = 192.32.63.8, E6), routerin arayüzü E4 (192.32.63.1).
  - Host 1, Host 2'nin IP'sini bilir ama MAC adresini bilmez. Yayın adresine bir ARP sorgusu gönderir; her host "bu IP benim mi" diye bakar, değilse atar. Host 2 cevap verir. Sorgu Host 1'in MAC adresini içerdiği için Host 2 onu da öğrenir; yayını duyan diğer hostlar da bu bilgileri tablolarına yazabilir.
  - Çerçeve tablosu (pembe sütun ARP ile bulunan hedef Ethernet adresi):

    | Çerçeve | Kaynak IP | Kaynak Eth. | Hedef IP | Hedef Eth. |
    |---|---|---|---|---|
    | Host 1 → 2, CS ağında | IP1 | E1 | IP2 | E2 |
    | Host 1 → 4, CS ağında | IP1 | E1 | IP4 | E3 |
    | Host 1 → 4, EE ağında | IP1 | E4 | IP4 | E6 |

  - Router iki LAN'ı ağ katmanında birleştirir; yayın ise veri bağlantı katmanında (MAC alt katmanı) olduğu için router onu karşıya geçirmez. Router her iki taraftaki yayınları dinleyerek adresleri öğrenir; bilmediği bir IP için ilgili tarafta kendisi ARP yayını yapar ve cevap gelene kadar paket routerda bekler.
- DHCP ayrıntıları
  - DHCP arka planda kuralları belirlenmiş bir veritabanıdır. Host, ağa katılırken bildiği tek adresle (MAC) bir yayın (discover/request) yapar. Sunucu, hosta belirli bir adres mi verileceğine yoksa bir havuzdan (pool) adres mi seçileceğine karar verir; maske, gateway ve DNS adreslerini paketleyip gönderir. İstenirse hostun alan adı da verilebilir; host adı ve alan adı birlikte tam nitelikli alan adını (FQDN) oluşturur (ör. `www` host adı, `yildiz.edu.tr` alan adı).
  - Sunucu aynı ağda değilse istek bir relay ile iletilir. Kira süresi bitmeden host adresi yeniden ister; isterse aynı adresle devam eder. Kira bilgileri veritabanında tutulduğundan sunucunun çökmesi sorun çıkarır; bu yüzden birincil-ikincil (failover) yapı kurulur.
- MPLS'in mantığı
  - IP yönlendirmesinde her paket için hedef adrese bakılır, en uzun ön ek eşleşmesi (longest prefix match) yapılır, adresler toplanır (aggregation) ve gerektiğinde yeniden ayrılır. Amerika'dan Avrupa'ya giden trafik için hangi ülkeye gittiği yol boyunca önemsizdir; MPLS bu toplanmış grupları bir üst seviyede tek demet yapar ("demetlerin demeti").
  - Etiket bir yoğunlaşma noktasında eklenir, sonra paket yol boyunca yalnız etiketteki değere göre anahtarlanır. Tek hoplu bağlantıda etiketlemenin anlamı yoktur; birden fazla hop olmalı ve yoldaki her router MPLS'i anlamalıdır. Bir etiketin önüne başka bir etiket daha eklenebilir.
- OSPF graf modeli (ekrandan, 01:10:00)
  - Gerçek ağdaki R1–R5 routerları birer düğümdür. LAN içindeki host sayısı önemsizdir, LAN tek düğüme indirgenir; LAN'a ulaşıldıktan sonra teslim ARP ile yapılır. R3, R4 ve R5'i birbirine bağlayan yayın LAN'ı (LAN 3) bir ağ (mesh) yerine herkesin bağlandığı tek bir düğüm olarak modellenir.
  - Otonom sistemlerin kendi içindeki yönlendirme iç (interior), aralarındaki yönlendirme dış (exterior) yönlendirmedir.
- OSPF alanları (ekrandan, 01:15:00)
  - Bir otonom sistem alan 0 (omurga), alan 1 ve alan 2 (stub) gibi alanlara bölünür. Omurgada alternatif yolların olması için birden fazla router bulunur; omurga alanlar arasında trafiği taşıyan otoyollara benzer. Router türleri: iç router (internal), alan sınır routerı (area border), omurga routerı (backbone), AS sınır routerı (AS border).
- BGP politika örnekleri (ekrandan, 01:20:00)
  - Eğitim ağı üzerinden ticari trafik geçirilmez; bir ticari servis sağlayıcı, ulusal akademik ağın çıkışı daha iyi diye kendi trafiğini oradan gönderemez.
  - Sorunlu iki ülkenin trafiği aynı yoldan geçirilmez; daha ucuz ya da daha iyi performanslı ağ seçilir; Apple'ın iki sitesi arasındaki trafik Google üzerinden geçirilmez.
  - Hocanın benzetmesi: İstanbul'dan Amerika'ya bir Hollanda havayolu şirketiyle uçarken Amsterdam'a inip devam etmek bir transit geçiştir. Başkası için taşınan trafikten para alınır (yurt dışında roaming gibi); eşdeğer (peer) ağlar ise benzer hacimde trafik taşıdıkları için karşılıklı yarar sağlar, ödeme olmayabilir.
  - Yeni bir otonom sistem eklenince bilgisi BGP routerdan bağlı diğer BGP routerlara adım adım yayılır. Her BGP router hangi BGP routerlara bağlı olduğunu bildiği için Bellman-Ford'daki sorunlar yaşanmadan tablolar güncellenir, ama hesap politika kurallarına göre yapılır.
- BGP mesaj yayılımı (ekrandan, 01:25:00)
  - C ön eki için AS3'teki R3a, AS2'deki R2c'ye "C, AS3, R3a" duyurur; AS2 bunu AS1'e "C, AS2,AS3, R2a" diye iletir; AS1 içinde A'ya "C, AS2,AS3, R1a" ulaşır. Alt yol da aynı biçimde R3b, R2b ve R1b üzerinden B'ye ulaşır.
  - Bir router gelen mesajın AS yolunda kendi otonom sistemini görürse bir kapalı döngü var demektir ve mesajı yaymaz.
- Multicast neden tek ağla sınırlı
  - İnternetin tamamında multicast yapmak mümkün değildir; grup sınırlarının belirlenmesi gerekir. Grupları elle kurmak yönetilemez, bu yüzden IGMP grupları dinamik olarak kurar, günceller ve kaldırır.
  - Grupta çok host varsa (dense) ters yol iletimi (RPF) kullanılır; az host varsa (sparse) hostlardan geçen bir iskelet (core) kurulur ve diğer hostlar veriyi en yakın noktada bu çekirdeğe aktarır.
  - D sınıfı adresler, classful ya da classless çalışılsın, her zaman multicast içindir ve normal host adresi olarak kullanılamaz.
  - Hocanın örneği: ticari ortaklık yapmış iki servis sağlayıcının fiziksel ağları ayrıdır (biri doğrudan fiber, diğeri bir yere kadar fiber, sonra koaksiyel). İki ağ arasında multicast geçişi olmadığı için IPTV kutusu yalnız tek ağın kendi altyapısında çalışır.
- Mobil IP adımları (ekrandan, 01:35:00)
  - Ev ajanı mobil hostun IP ve MAC adresini tutar; host evdeyken bir şey yapmaz.
  - 1: Mobil host yabancı ağa gelince yabancı ajan, ev ajanıyla doğrulama yapıp ona care-of adresi verir ve bu adresi ev ajanına kaydeder.
  - 2: Gönderici, hostun hareket ettiğini bilmeden paketi ev adresine yollar.
  - 3: Ev ajanı, proxy ARP ile hostun adresini üstlendiği için paketi alır ve care-of adresine tüneller.
  - 4: Mobil host cevabı doğrudan göndericiye yollar.
  - 5: Gönderici artık paketleri doğrudan care-of adresine tüneller.
  - IPv4'te host yeni ağda eski adresini koruyamaz; IPv6'ya tam geçilseydi bu karmaşık yapıya gerek kalmayacaktı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
