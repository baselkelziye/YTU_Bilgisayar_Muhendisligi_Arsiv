# Ders 5 Genişletilmiş Notu: Ağlar Arası Bağlantı (Internetworking)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Internetworking'e giriş
- 2. Ağlar nasıl farklılaşır
- 3. Ağlar nasıl bağlanır
- 4. Tünelleme
- 5. Ağlar arası yönlendirme
- 6. Paket parçalama
- 7. İnternette ağ katmanı ve RFC 1958 tasarım ilkeleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Internetworking'e giriş

Ders, ağ katmanının son büyük başlığı olan internetworking (ağlar arası bağlantı) ile başlar. Slayttaki tanıma göre internetworking, birden çok ve birbirinden farklı ağı tek, daha büyük bir ağ gibi birleştirmektir (ekrandan, 00:10:00). Konu slaytta beş başlıkta toplanır:

- Ağlar nasıl farklılaşır (how networks differ)
- Ağlar nasıl bağlanabilir (how networks can be connected)
- Tünelleme (tunneling)
- Ağlar arası yönlendirme (internetwork routing)
- Paket parçalama (packet fragmentation)

Bu soruya neden ihtiyaç olduğu önceki derslerle bağlanır. Link state ve distance vector gibi yönlendirme algoritmaları konuşulurken hep tek bir ağın içinde çalışan bir yapı düşünülmüştü. Paketin birbirinden farklı ağlardan geçerek hedefe ulaşması gerektiğinde bu işin nasıl yürüyeceği ayrıca ele alınmalıdır. Örneğin Wi-Fi gibi kablosuz bir ağdaki bir cihazın kablolu bir ağdaki cihaza ulaşması, iki farklı yapının arasında bir geçiş gerektirir.

<!-- BELİRSİZ: 00:13-00:19 arasında ses çok bozuk; hocanın ağların neden birleştirildiğine ve VPN kullanımına dair giriş açıklamaları altyazıdan anlaşılmıyor. -->

## 2. Ağlar nasıl farklılaşır

Slaytın ana cümlesi şudur: farklar büyük olabilir ve bu durum internetworking'i zorlaştırır. Slayttaki tablo (ekrandan, 00:20:00):

| Özellik | Olasılıklar |
|---|---|
| Sunulan servis (service offered) | Bağlantısız ya da bağlantı yönelimli |
| Adresleme | Farklı boyutlar, düz (flat) ya da hiyerarşik |
| Yayın (broadcasting) | Var ya da yok (multicast da) |
| Paket boyutu | Her ağın kendi üst sınırı var |
| Sıralama (ordering) | Sıralı ya da sırasız teslim |
| Servis kalitesi (QoS) | Var ya da yok; çok farklı türleri var |
| Güvenilirlik | Farklı kayıp düzeyleri |
| Güvenlik | Gizlilik kuralları, şifreleme vb. |
| Parametreler | Farklı zaman aşımları, akış tanımları vb. |
| Ücretlendirme (accounting) | Bağlantı süresine, pakete, bayta göre ya da hiç |

Hoca tablodaki maddeleri tek tek yorumladı:

- **Adresleme:** Bir ağın adresleme biçimi diğerinde anlamsız olabilir. Bir cihazı karşı ağda adresleyebilmek başlı başına bir sorundur.
- **Servis türü:** Ethernet'te herhangi bir bağlantı yapısı yoktur; bağlantısız çalışır. Bağlantı yönelimli bir ağda ise iletişim önce kurulan bir bağlantı üzerinden yürür. Bağlantısız bir ağdan gelen paketlerin bağlantı yönelimli bir ağdan geçerken bir bağlantıya oturtulması gerekir.
- **Paket boyutu:** Bir ağın taşıyabileceğinden büyük bir paket diğer ağa geldiğinde paket parçalanmalıdır. Bu, dersin son konusudur.
- **Servis kalitesi:** Bir ağ en iyi çaba (best effort) ile, hocanın deyişiyle "olursa olur, olmazsa olmaz" mantığıyla çalışırken diğer ağ servis garantisi verebilir. Bu iki ağ birleştirildiğinde uçtan uca garanti sağlamak zorlaşır.
- **Güvenlik:** Ağ güvenlik sağlamasa bile haberleşmenin üst katmanında şifreleme kullanılarak güvenlik elde edilebilir.
- **Parametreler ve diğerleri:** Zaman aşımı gibi başka parametreler de ağdan ağa değişir. Bütün bunlar iki ağı bağlarken düşünülmesi ve çözülmesi gereken potansiyel sorunlardır.

<!-- BELİRSİZ: 00:21:33 civarında hocanın paket boyutu için verdiği sayısal örnek ("8 ... baytlık paket") altyazıda anlaşılmıyor; 00:24:01-00:24:17 arasında ses verisi taşıyan iki ağ örneği de net değil. -->

## 3. Ağlar nasıl bağlanır

### 3.1 Bağlantı cihazları

Bu sorunlara rağmen iki ağı bağlamanın bir yolu, iki ağ arasında geçişi sağlayacak özel bir cihaz kullanmaktır. Hocanın örneğinde, WiMAX ile Ethernet arasında geçiş yapılacaksa bu iki teknolojiye özel bir geçiş cihazı gerekir; bu cihaz örneğin iki taraftaki paket boyutu farkını da kontrol eder.

Bridge ve switch gibi cihazlar bağlantı katmanında, yani çerçeveler üzerinde çalışır. Örneğin farklı hızlardaki Ethernet bağlantıları arasında geçiş sağlayabilirler. Farklı teknolojideki ağları birleştirmek için ise ağ katmanında çalışan router kullanılır.

### 3.2 Ortak ağ katmanı: IP

Slaytın başlığı "ortak bir ağ katmanına, IP'ye dayalı internetworking"dir (ekrandan, 00:25:00). Şekil şu yapıyı gösterir:

```text
Kaynak --(802.11)-- Router --(MPLS)-- Router --(Ethernet)-- Hedef

Üst şekil:
- 802.11 ağında tek bir paket gider.
- İlk router'da paket bir sanal devreye (VC) eşlenir ("Packet mapped to a VC here").
- MPLS ağında paket sanal devre üzerinden taşınır.
- Ethernet ağında paket iki küçük paket olarak görünür.

Alt şekil (katmanlar):
- Kaynak: taşıma katmanından gelen veri -> IP -> 802.11 çerçevesi [802.11 | IP | ...]
- 1. router: [802.11 | IP] çerçevesini açar, IP paketini çıkarır, [MPLS | IP] olarak gönderir
- 2. router: [MPLS | IP] çerçevesini açar, IP paketini çıkarır, [Eth | IP] olarak gönderir
- Hedef: [Eth | IP] -> IP -> taşıma katmanı
- "Common protocol (IP) carried all the way": IP baştan sona ortak protokoldür.
```

Hoca şekli soldan sağa anlattı. Sol taraftaki 802.11 bağlantısız bir servis sağlar. Ortadaki MPLS (Multiprotocol Label Switching), ayrıntısı ileride konuşulacak olan ve bağlantı yönelimli çalışan bir teknolojidir. Sağ taraftaki Ethernet yine bağlantısızdır. Paketin hedefe varana kadar karşılaşacağı sorunlardan biri, 802.11'den MPLS'e geçerken pakete uygun dönüşümün yapılması, MPLS'ten Ethernet'e geçerken de yeniden bir geçiş yapılmasıdır.

Bir diğer sorun paket boyutudur. 802.11'de kullanılan paket boyutu Ethernet'tekinden daha büyüktür. Bu yüzden Ethernet'in en büyük paket boyutundan daha fazla bilgi içeren bir çerçeve geldiğinde paketin parçalanması gerekir; şekilde Ethernet tarafındaki iki küçük paket bunu gösterir.

Çözümün özü, problemi katmanlara bölmektir. Alt şekilde görüldüğü gibi IP router'a 802.11 çerçevesi geldiğinde router çerçeveyi açar, içindeki IP paketini alır ve onu MPLS yapısına uygun biçimde gönderir. Öbür uçtaki router da aynı işi MPLS'ten Ethernet'e doğru yapar.

> **Ek bilgi (derste anlatılmadı):** Bir bağlantı katmanının tek çerçevede taşıyabileceği en büyük ağ katmanı paketi boyutuna MTU (Maximum Transmission Unit) denir. Ethernet için bu değer büyük olasılıkla 1500 bayttır.

### 3.3 IP'nin tek protokol haline gelmesi ve sınırları

Bugün internette IP tek protokol gibi görünse de başlangıçta durum böyle değildi. IPX, AppleTalk, SNA gibi başka ağ katmanı protokolleri de vardı; zamanla IP baskın hale geldi.

IP'nin kendi içinde de sorun vardır. IPv6 uzun zamandır gündemde olmasına rağmen son yirmi küsur yılda geçiş bir türlü tamamlanamadı. Bunun nedenlerinden biri, ikisi de IP olmasına rağmen IPv4 ile IPv6'nın doğrudan birlikte çalışamamasıdır. En basit örnek adrestir: bir IPv4 paketinde IPv6 adresini yazabileceğiniz bir alan yoktur. Farklı protokoller arasında çeviri yaparak bu işi çözmeye çalışmak, her geçiş noktasında ayrı ve karmaşık yazılımlar gerektirir. Bunun yerine tünelleme kullanılır.

## 4. Tünelleme

### 4.1 Problem

Slaytta tünelleme "iki ağı ortadaki bir ağ üzerinden bağlar; paketler ortadaki ağ boyunca kapsüllenir" diye tanımlanır (ekrandan, 00:40:00). Tipik senaryo şudur: bir kurumun farklı lokasyonlarda (farklı şehirlerde) aynı özelliklere sahip ağları vardır ve bunlar ya özel bir hatla ya da internet, yani bir ISP üzerinden birbirine bağlanır. Aradaki ağ tamamen farklı bir yapıda olabilir.

Slayttaki örnekte Paris ve Londra'daki iki ofis IPv6 kullanır. Aradaki ağ ise IPv4'tür. Bir IPv6 paketinin bu IPv4 ağı üzerinden doğrudan Londra'ya gitme şansı yoktur, çünkü aradaki ağ IPv6 adresini anlayamaz.

### 4.2 Çözüm

Paris tarafı Londra'yı aradaki ağ üzerinden adreslemeye çalışmaz. Onun yerine aradaki bütün geçişlerden kendini yalıtır. Amaç, Paris'ten çıkan IPv6 paketinin aradaki farklı ağlardan geçtikten sonra Londra'daki router'a ulaşması ve orada yeniden ilk baştaki IPv6 paketi olarak kullanılabilmesidir.

Slayttaki şekil (ekrandan, 00:40:00):

```text
Paris --(IPv6)-- Router ====== tünel (IPv4 ağı) ====== Router --(IPv6)-- London

Paket yolu:
[IPv6 paketi] -> [IPv4 | IPv6 paketi] -> [IPv6 paketi]
```

Adımlar şöyledir:

- Paris'teki bilgisayar IPv6 paketini oluşturur ve kendi ağındaki router'a gönderir.
- Router, IPv6 paketinin kaynak ya da hedef adresine hiç dokunmadan onu bir IPv4 paketinin içine koyar. Dış IPv4 başlığındaki hedef, Londra router'ının IPv4 arayüzüdür.
- Aradaki IPv4 ağı bu paketi sıradan bir IPv4 paketi gibi iletir.
- Londra'daki router paketi alır, dış IPv4 başlığını çıkarır ve içindeki IPv6 paketini kendi ağına verir.

Hoca bu yapının daha önce konuşulan overlay ağlara bir anlamda benzediğini belirtti. Tünelleme yalnız IPv6 paketini IPv4 üzerinden taşımak için kullanılmaz; tersi de ya da bambaşka protokoller de aynı mantıkla taşınabilir.

### 4.3 Tünelleme ve VPN

Tünelleme farklı bir amaçla da kullanılabilir. Bir kullanıcı, örnekteki gibi Londra'daki bir bilgisayara tünel açıp trafiğini onun üzerinden çıkarabilir: gönderdiği paketler kapsüllenir, tünelin öbür ucunda açılır ve oradan iletilir. Bu işin üstüne bir de şifreleme konursa bağlantı iyice gizli hale gelir. Ortaya çıkan yapı, bugün bol miktarda kullanılan VPN'dir (Virtual Private Network).

## 5. Ağlar arası yönlendirme

### 5.1 Sorun

Bir paket kaynaktan çıkıp farklı ağlardan geçerek hedefine kadar varmalıdır. Bunun için paketin geçtiği her ağın içinde yönlendirilmesi gerekir. Ama bu ağların hepsi birbirinden farklıdır:

- Distance vector de link state de olsa maliyet (cost) kullanılır. Maliyetin anlamı ağdan ağa değişir: gecikme olabilir, para olabilir, atlama sayısı olabilir. Dolayısıyla geçilen her ağda yönlendirme mantığı farklı olabilir.
- Ağlar farklı işletmeciler tarafından işletilir. Hocanın örneğinde cep telefonundan internete çıkan bir kullanıcı bir mobil operatörün ağını kullanırken bağlandığı karşı taraf başka bir operatörün ağında olabilir. Bu işletmeciler kendi ağlarının iç bilgilerini, örneğin atlama sayısını, birbirleriyle paylaşmak istemez.

### 5.2 İki seviyeli yönlendirme

Bu yüzden yönlendirme iki seviyeye ayrılır:

- **Ağ içi (intradomain) yönlendirme:** Her ağın kendi içinde bir yönlendirme protokolü olmalıdır. Buna Interior Gateway Protocol (IGP) denir. Her ağ kendi içinde istediği yönlendirme protokolünü kullanmakta serbesttir.
- **Ağlar arası (interdomain) yönlendirme:** İnternet gibi birden çok ağın birbirine bağlandığı bir yapıda ağlar arasındaki geçişi sağlamak için Exterior Gateway Protocol (EGP) kullanılır. Bütün ağların birlikte çalışabilmesi için bu protokolün ortak olması gerekir. Günümüz internetinde bunun için BGP (Border Gateway Protocol) kullanılır.

İnternetteki bu bağımsız ağların her birine otonom sistem (autonomous system, AS) denir. Hoca kaynaklarda bu terimle karşılaşıldığında şaşırılmaması gerektiğini söyledi.

> **Ders sonrası not:** Hoca bu kısmı anlatırken önce iki terimi karıştırdığını fark edip düzeltti (00:44:54). Doğru eşleşme şudur: ağ içi (intradomain) yönlendirme Interior Gateway Protocol, ağlar arası (interdomain) yönlendirme Exterior Gateway Protocol ile yapılır. Altyazıda ağlar arası kısım da "intradomain" diye geçiyor; doğrusu "interdomain"dir.

## 6. Paket parçalama

### 6.1 Sorun

Slaytın ana cümlesi şudur: ağların paket boyutu sınırları birçok nedenle farklıdır; büyük paketler parçalanarak (fragmentation) ve yeniden birleştirilerek (reassembly) gönderilir (ekrandan, 00:45:00). Paket kaynağından çıktıktan sonra, kendi ağındaki çerçeve boyutundan daha küçük çerçeve boyutuna sahip bir ağa gelebilir. Bu durumda paket tek bir çerçeveye sığmaz ve parçalanmalıdır. IP paketleri ise başlıkta görüleceği gibi 65.535 bayta kadar büyüyebilir.

> **Ek bilgi (derste anlatılmadı):** 65.535 değeri, IPv4 başlığındaki 16 bitlik toplam uzunluk alanının alabileceği en büyük değerdir ($2^{16} - 1$). Bu sınır başlık dahil bütün paket içindir.

### 6.2 Şeffaf (transparent) parçalama

Slaytın üst kısmı (ekrandan, 00:45:00):

```text
Packet -> [Network 1: G1 parçalar -> G2 birleştirir] -> Packet
       -> [Network 2: G3 parçalar -> G4 birleştirir] -> Packet

"Transparent - packets fragmented / reassembled in each network"
```

Paket, kendi boyutunu taşıyamayan bir ağa girdiğinde (örnekte Network 1), girişteki G1 onu parçalar. Parçalar ağın içinden geçer ve çıkıştaki G2 tarafından yeniden birleştirilir. Böylece paket ağdan çıkmadan bütünleşir ve sonraki ağa tek paket olarak aktarılır. Parçalamanın gerektiği her ağda (örnekte Network 2'de G3 ve G4) aynı işlem tekrarlanır. Paket sonraki ağların gözünde hiç parçalanmamış gibidir; yöntemin adı buradan gelir.

### 6.3 Şeffaf olmayan (non-transparent) parçalama

Slaytın alt kısmı (ekrandan, 00:45:00):

```text
Packet -> [Network 1: G1 parçalar -> G2] -> parçalar
       -> [Network 2: G3 -> G4] -> parçalar ... hedef birleştirir

"Non-transparent - fragments are reassembled at destination"
```

Bu yöntemde paket bir kez parçalandıktan sonra hayatına parçalar halinde devam eder. Network 1'de G1 paketi parçalar, ama ağdan çıkarken parçalar birleştirilmez. Bu parçalar başka bir ağa geldiğinde gerekirse yeniden bölünüp daha da küçülebilir. Birleştirme yalnız hedefte yapılır.

### 6.4 İki yöntemin karşılaştırılması

Şeffaf yöntemin sorunları:

- G1 paketi parçalara ayırdığında G2 bütün parçaları takip etmek zorundadır. Hocanın örneğinde G1 paketi yedi parçaya böler (slaytta G1'in yanında yedi küçük kutu görülür). G2'ye bu yedi parçadan üçü geldiyse G2 bu üç parçayı tutmalı, eksik parçaları takip etmeli ve tamamlanınca birleştirmelidir. Bu, G2'ye ek yük bindirir.
- Daha önemli bir sorun daha vardır. Şekle bakınca ağın tek girişi ve tek çıkışı varmış gibi düşünülür, ama gerçekte böyle değildir. Parçalama yapıldığı andan itibaren bütün parçalar aynı rotadan gitmek zorundadır: G1'in parçaladığını G2 birleştirecekse bütün parçalar G2'den çıkmalıdır, ağın başka bir çıkışından geçip başka bir yere gidemez. Bu, yönlendirmeyi epey kısıtlar.

Şeffaf olmayan yöntemin en önemli artısı, aradaki birleştirme ve parçalama noktalarından kurtulmaktır. IP bu yöntemi kullanır: IP başlığında "do not fragment" (parçalama) biti ve offset alanı vardır. Bir paket bölüneceği zaman bu alanlar uygun şekilde doldurulur ve parçalar uç noktada (hedefte) birleştirilir.

> **Hocanın vurgusu:** IP başlığındaki "do not fragment" biti ve offset alanı ile parçalama, sınavlarda zaman zaman sorulan bir konudur.

İki yöntemin ortak bir sorunu da vardır. Her parçalamada her parçaya ayrı bir başlık eklenir. Bu yüzden göndermek istenen bilgiyi iletmek için gerçekte gönderilmesi gereken toplam veri artar ve hat verimliliği (utilization) düşer.

### 6.5 Path MTU discovery

Hoca, parçalamadan kaçınmak için "parayı bastırıp son teknolojiyi alıp her şeyi artırmak" yerine daha mantıklı bir yaklaşım olduğunu anlattı. Kaynaktan hedefe giden yolda farklı ağlar vardır ve her birinin MTU'su (maximum transmission unit) farklı olabilir. Amaç, yol üzerinde parçalamaya uğramadan gönderilebilecek en büyük boyutu bir yol keşfi (path discovery) ile bulmak ve paketleri bu MTU ile göndermektir. Bugün IP ağlarında da bu şekilde çalışılır:

- Kaynak, parçalanmasına izin verilmeyen bir paket oluşturur.
- Yol üzerindeki bir router bu paket boyutunu kabul edemiyorsa paketi düşürür (drop) ve kaynağa bir hata (uyarı) mesajı döndürür.
- Kaynak paket boyutunu buna göre ayarlayıp yeniden gönderir.

Derste anlatılan örnek (altyazıdan, 00:59:05):

- Kaynak 1400 baytlık paketle başlar.
- Bir router 1200 bayttan büyüğünü iletemeyeceğini bildirir; paket düşürülür, kaynak 1200 baytlık paket gönderir.
- Sonraki bir router 900 bayttan büyüğünü iletemeyeceğini bildirir; kaynak boyutu 900 bayta düşürür ve paket böyle iletilir.

<!-- BELİRSİZ: Path MTU discovery slaytının karesi yok; sayılar altyazıdan alındı ve ders kitabındaki şekille uyumlu görünüyor. -->

Bu yapı başlangıçta biraz gecikme yaratsa da parçalamadan kaçınmayı sağlar.

## 7. İnternette ağ katmanı ve RFC 1958 tasarım ilkeleri

### 7.1 Sonraki konular

Ardından "internette ağ katmanı" bölümüne geçildi. Slayttaki başlıklar (ekrandan, 01:00:00):

- IP Version 4
- IP adresleri
- IP Version 6
- İnternet kontrol protokolleri
- Label switching ve MPLS
- OSPF: bir Interior Gateway Routing Protocol
- BGP: Exterior Gateway Routing Protocol
- Internet multicasting ve Mobile IP (slaytta soluk renkte)

### 7.2 RFC 1958

Bu konulara geçmeden önce internetin tasarım ve gerçekleme stratejisini anlamak için hoca RFC 1958'in okunmasını önerdi. Belge, ortaya bir protokol konduğunda o protokolün sahip olması gereken özellikleri, yani tasarım ilkelerini anlatır. Derste anlatılan ilkeler şunlardır:

- **Çalıştığından emin ol:** Tam olarak çalışmayan, test edilip onaylanmamış bir şeyi standart olarak kesinleştirme.
- **Basit tut:** Her şey olabildiğince basit tutulmalıdır. Hoca burada Occam'ın usturası (Occam's razor) ilkesini hatırlattı: elinizde birden fazla çözüm varsa basit olanı seçmek esastır. Protokole özellik eklerken de "bunu da birleştireyim, şu özelliği de ekleyeyim" diye uğraşmamak gerekir.
- **Tek yol:** Aynı işi yapmanın birden fazla yolunun olması belaya davetiye çıkarmaktır.
- **Modüler ol:** Katmanlar olmalı ve katmanların birbirine verdiği ya da aldığı servisler çok temiz tanımlanmalıdır. Böylece bir katmanı çıkarıp yerine başkasını koyarak devam edebilirsiniz. Hoca bu ilkenin bugünkü sistemlerde yüzde yüz geçerli olmadığını da belirtti: TCP/IP'nin yeterince modüler olup olmadığı tartışılır, ICMP'nin hangi katmanda olduğu sorusuna da net cevap vermek zordur.
- **Çeşitliliği bekle:** Her yerde her şeyin aynı olmasını bekleyemezsiniz. Farklı durumlar, farklı iletim teknikleri ve farklı uygulamalar olacaktır; tasarım bunlarla başa çıkabilmelidir.
- **Ölçeklenebilir ol.**
- **Gönderirken sıkı, alırken toleranslı ol:** Bilgi gönderirken her zaman kurala uygun gönderilmelidir. Ama alınan bilginin kurala uygun olacağını düşünmek büyük hatadır.

> **Ek bilgi (derste anlatılmadı):** Occam'ın usturası, büyük olasılıkla 14. yüzyılda yaşamış Ockhamlı William'a atfedilen "gereksiz varsayımlardan kaçın" ilkesidir. Son ilke ağ dünyasında Postel'in sağlamlık ilkesi (robustness principle) olarak da bilinir.

Hoca son ilkeyi gerçek bir örnekle açıkladı. Bir IoT akıllı ev uygulamasında bir gateway, REST API üzerinden gelen istekleri işleyip merkezdeki bir veritabanına yazıyordu. Sistem sürekli çöküyordu ve nedeni anlaşılamıyordu. İnceleme sonunda REST API uç noktalarının çoğunun gelen isteklerdeki parametrelerin her durumda doğru olacağını varsaydığı ve hiçbirini kontrol etmediği görüldü. En ufak yanlış ya da farklı bir parametre sistemi çökertiyordu. Temel kural şudur: her zaman düzgün gönderin, ama size her zaman düzgün geleceğini beklemeyin. Çünkü bir hata, bir sürüm farkı ya da kötü niyet her zaman olabilir.

> **Hocanın vurgusu:** RFC 1958 okunmalıdır; tasarım ilkelerinin ayrıntıları ve bir protokolün nasıl düşünülmesi gerektiği konusunda fikir verir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:20:49): Ethernet'in herhangi bir bağlantı (connection) yapısı var mı?

> **Cevap (derste verildi):** Yok. Ethernet bağlantısız çalışır. Bağlantı yönelimli bir ağdan geçerken paketlerin bir bağlantı üzerinden taşınması gerekir.

**Soru 2** (derste sözlü, 00:28:42): Slayttaki örnekte 802.11 ve MPLS nasıl bir servis sağlar?

> **Cevap (derste verildi):** 802.11 bağlantısız (connectionless) bir servis sağlar. MPLS ise bağlantı yönelimlidir; paket ilk router'da bir sanal devreye eşlenir (ekrandan, 00:25:00).

**Soru 3** (derste sözlü, 00:30:19): Bir çerçeve, geçeceği ağın en büyük paket boyutundan daha fazla bilgi içeriyorsa ne yapılmalıdır?

> **Cevap (derste verildi):** Paket parçalanmalıdır (fragmentation).

**Soru 4** (derste sözlü, 00:37:15): Paris ve Londra ofisleri IPv6 kullanıyor, aradaki ağ IPv4. IPv6 paketi Paris'ten Londra'ya neden doğrudan gidemez, ne yapılır?

> **Cevap (derste verildi):** Aradaki IPv4 ağı IPv6 adresini taşıyamaz; IPv4 paketinde IPv6 adresi için alan yoktur. Çözüm tünellemedir: Paris router'ı IPv6 paketini Londra router'ının adresine giden bir IPv4 paketine kapsüller, Londra router'ı dış başlığı çıkarıp IPv6 paketini teslim eder.

**Soru 5** (derste sözlü, 00:55:58): Parçalama yöntemlerinin ortak sıkıntısı nedir?

> **Cevap (derste verildi):** Her parçaya ayrı başlık eklendiği için gönderilmesi gereken toplam veri artar ve hat verimliliği düşer.

## Dersin Toparlaması

Bu derste farklı ağların tek büyük bir ağ gibi birleştirilmesi incelendi. Ağlar servis türü, adresleme, paket boyutu, servis kalitesi, güvenlik gibi pek çok özellikte farklılaşır. Bu farklar ortak bir ağ katmanı (IP) ile aşılır: her router gelen çerçeveden IP paketini çıkarır ve sonraki ağın çerçevesine koyar. IPv4 ile IPv6 gibi doğrudan birlikte çalışamayan protokoller tünellemeyle bağlanır; tünele şifreleme eklenince VPN elde edilir. Yönlendirme ağ içi (IGP) ve ağlar arası (EGP, internette BGP) olmak üzere iki seviyeye ayrılır. Paket boyutu farkları şeffaf ya da şeffaf olmayan parçalamayla çözülür; IP ikincisini kullanır, ama en iyisi path MTU discovery ile parçalamadan hiç kaçınmaktır.

Dersin sonunda internetin ağ katmanına giriş yapıldı ve RFC 1958'deki tasarım ilkeleri anlatıldı. Sonraki derste IPv4'ten başlanarak IP adresleri, IPv6, internet kontrol protokolleri, MPLS, OSPF ve BGP ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
