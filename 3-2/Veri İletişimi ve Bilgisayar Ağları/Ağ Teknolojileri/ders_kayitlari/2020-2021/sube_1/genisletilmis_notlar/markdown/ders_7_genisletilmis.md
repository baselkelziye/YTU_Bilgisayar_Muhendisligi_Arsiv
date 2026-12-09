# Ders 7 Genişletilmiş Notu: İnternet Kontrol Protokolleri (ICMP, ARP, DHCP), MPLS, OSPF, BGP, IP Multicast ve Mobil IP

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. IP'nin yardımcı kontrol protokolleri
- 2. ICMP: Internet Control Message Protocol
- 3. ARP: Address Resolution Protocol
- 4. DHCP: Dynamic Host Configuration Protocol
- 5. Etiket anahtarlama ve MPLS
- 6. OSPF: iç yönlendirme protokolü
- 7. BGP: dış yönlendirme protokolü
- 8. İnternet multicast ve IGMP
- 9. Mobil IP
- Örnek Sorular

Ders, iki öğretim üyesinin birlikte yürüttüğü bir oturumdur; anlatım iki ses arasında karşılıklı ilerler. Kullanılan slaytlar Tanenbaum ve Wetherall'ın *Computer Networks* (5. baskı) kitabının ağ katmanı bölümünün son slaytlarıdır.

## 1. IP'nin yardımcı kontrol protokolleri

Bir önceki derste IPv6'nın yapısına bakılmıştı. Buna rağmen günümüzde yoğun olarak IPv4 kullanılmaktadır; IPv4 bugün için fiilî (de facto) standarttır. Bu yüzden ağ katmanının kalan konuları çoğu noktada IPv4 üzerinden anlatılır.

IP bir ağ katmanı protokolüdür. Ağ katmanı bir yandan alt katmandan doğrudan servis almayı bekler, öte yandan başka hostlardaki kendi seviyesindeki ağ katmanlarıyla haberleşip onların durumunu öğrenmek ister. Bu yüzden IP'nin yanında kontrol ve yönetim (control and management) amaçlı ek protokoller bulunur. Sık karşılaşılan üç tanesi slaytta şöyle özetlenir (ekrandan, 00:05:00):

- **ICMP**, IP'nin hata bilgisi döndüren yardımcısıdır; zorunludur ve traceroute gibi birçok yerde kullanılır.
- **ARP**, yerel bir IP adresinin Ethernet adresini bulur; herhangi bir IP paketini göndermek için gereken "yapıştırıcıdır". Host bir adresi sorar, adresin sahibi cevap verir.
- **DHCP**, bir hosta yerel IP adresi atar; hostu otomatik yapılandırarak başlatır. Host sunucuya istek gönderir, sunucu bir kira (lease) verir.

## 2. ICMP: Internet Control Message Protocol

ICMP, bir hosttaki IP (ağ) katmanının başka bir hosttaki IP katmanıyla yatay olarak, kontrol amaçlı mesajlaşmasını sağlar. Bu mesajlaşmanın üst ya da alt katmana etkisi yoktur; doğrudan IP katmanının yönetimsel işleriyle ilgilidir. ICMP mesajları normal IP paketlerinden farksız biçimde IP içinde taşınır. Paket açıldığında ağ katmanı, hem adresinden hem de yerine getirilmesi gereken görev açısından mesajın kendisine geldiğini anlar ve kendisi cevap verir.

### 2.1 ICMP mesaj türleri

Slayttaki tablo başlıca ICMP mesaj türlerini verir (ekrandan, 00:20:00):

| Mesaj türü | Açıklama |
|---|---|
| Destination unreachable | Paket teslim edilemedi |
| Time exceeded | Time to live alanı 0'a ulaştı |
| Parameter problem | Geçersiz başlık alanı |
| Source quench | Choke (boğma) paketi |
| Redirect | Routera "coğrafyayı" öğretir |
| Echo and Echo reply | Makinenin ayakta olup olmadığını denetler |
| Timestamp request/reply | Echo ile aynı, ama zaman damgalı |
| Router advertisement/solicitation | Yakındaki bir routeri bulur |

### 2.2 Zaman ölçümü: timestamp ve echo

Yönlendirme konusunda, Amerika kıtasının ortadan ikiye bölündüğü ve doğu ile batı arasında iki alternatif yolun bulunduğu örnek hatırlatılır. Orada bir yol tıkanınca trafik diğerine, o tıkanınca tekrar ilkine geçiyor ve bir "ping pong" etkisi oluşabiliyordu. Yolun tıkandığı ya da açıldığı gecikmelere bakılarak anlaşılıyordu.

Bir paketin karşı taraftaki ağ katmanına gitmesi ve geri dönüşün gelmesine kadar geçen süre **round trip time** (gidiş-dönüş süresi) olarak adlandırılır. Gidiş ve dönüş yönleri her zaman eşit değildir, ama işi kolaylaştırmak için tek yönün bu sürenin yarısı olduğu kabul edilir. Bu ölçüm için uygulama katmanında bir program yazılabilir, ama elde edilen sonuç yine ağ katmanına aktarılmak zorundadır. Bu yüzden ölçümün ağ katmanının kendi işi olduğuna karar verilmiş ve ICMP'ye **timestamp request/reply** mesajları konmuştur.

Her zaman zaman bilgisine gerek olmaz; bazen yalnız karşı tarafın ayakta ve çalışır olup olmadığı test edilmek istenir. Bunun için **echo / echo reply** kullanılır. Bu mesajlar günlük hayatta uygulama seviyesinde `ping` komutuyla kullanılır: echo'nun geri dönüş süresi, aradaki hop sayısından bağımsız olarak ölçülür ve bir hosta ne kadar sürede erişildiği görülür.

### 2.3 Time exceeded ve traceroute

Tablonun üstteki beş satırı paketle ya da trafikle ilgili sorunları bildirir. **Time exceeded**, TTL alanı sıfıra ulaştığında gönderilir. Traceroute bu mesajı kullanır:

- İlk adımda TTL 1 yapılarak paket gönderilir. Paket ilk hop'ta ölür ve o router kaynağa "paket burada öldü" diye time exceeded mesajı döndürür.
- Sonra TTL 2 yapılır; paket ikinci hop'a kadar gider ve oradan mesaj gelir.
- TTL adım adım artırılarak hedefe varılana kadar devam edilir; böylece yol üzerinde uğranan bütün routerlar bulunur.

### 2.4 Destination unreachable

**Destination unreachable**, bir router hedefi bulamadığında ya da hedefe ulaşamadığında gönderilir. Parçalama (fragmentation) konusuyla da ilgilidir: kaynaktan hedefe "Do Not Fragment" biti set edilmiş bir paket gönderilebilir. Yol üzerindeki bir ağ paketi parçalamadan taşıyamıyorsa kaynağa destination unreachable kontrol mesajı gelir.

> **Ek bilgi (derste anlatılmadı):** Bu davranış, büyük olasılıkla, yol boyunca geçebilecek en büyük paket boyunu (path MTU) bulmak için de kullanılır: kaynak DF bitli paketler gönderir ve "parçalama gerekli" kodlu destination unreachable mesajı aldıkça paket boyunu küçültür.

### 2.5 Parameter problem

IP başlık sağlaması (header checksum) çok güvenilir, garantili bir denetim değildir; tek bitlik hataları yakalamaya yönelik basit bir sağlamadır. Bazı iki ya da üç bitlik hatalar, öyle denk gelebilir ki sağlama doğru çıkar, ama başlıktaki bir alan olmaması gereken, yanlış bir değer taşır. Bu durumda **parameter problem** mesajı gönderilir.

### 2.6 Source quench

**Source quench**, bir taraf gelen paketleri işleyemiyorsa ya da bir yerde tıkanıklık varsa bunu kaynağa geri bildiren choke paketidir. Akış kontrolü (flow control) bir üst katmanda, taşıma katmanında ayrıca ele alınacaktır.

**Soru:** Bu mesajı kullanmak aslında yangına benzin dökmek gibi değil mi? **Cevap:** Kesinlikle. Trafik tıkalıyken, İstanbul'da iki köprünün de aynı yönde tıkalı olduğunu düşünün; tıkanıklığı bildirmek için gönderilen paket de o tıkanıklığa eklenir. Belki hiç kaynağa varamayacak bir paket için ek kontrol trafiği üretilmiş olur; bu da tıkanıklığı daha da artırır.

### 2.7 Redirect

Router, paketi gideceği yöne gönderebilir. Ancak kendi yönlendirme tablosuna baktığında, o paketin daha uygun ve hızlı biçimde yönlendirilmesini sağlayacak başka bir router olduğunu biliyorsa paketi yine iletir, ama paketi ilk gönderen hosta bir **redirect** mesajı yollar: "Bundan sonra bu yöne göndereceğin paketleri şu router üzerinden gönder." Bu bir optimizasyondur.

### 2.8 Router advertisement / solicitation

Yeni açılmış bir host düşünülür. DHCP gibi bir şeyin olmadığı, daha ilkel bir durumda host kendi IP yapılandırmasını biliyor, ama bulunduğu yerel ağdan nasıl çıkacağını bilmiyordur. Ağ katmanının buna bir çözüm bulması gerekir: bağlı olunan yerel ağda router görevini üstlenen ağ katmanlarını tespit etmek. Bu bir kontrollü yayın, hatta bir yerde multicast olarak düşünülebilecek bir problemdir. ICMP seviyesinde bu paketi alan ve router olan bir host gönderene cevap verir. Cevabı alan host artık ağdan dışarı çıkmak için kullanması gereken router adresini öğrenmiş olur.

ICMP mesajları bu tablodakilerle sınırlı değildir. Bütün mesaj türleri, taşıma katmanındaki iyi bilinen port numaraları gibi, IANA tarafından tanımlanır ve yayımlanır.

## 3. ARP: Address Resolution Protocol

### 3.1 Neden gerekli

ARP'de katmanlar arası yalıtımın ve katmanlı yapının biraz ihlal edildiği bir durum vardır. Bir hosta ağ seviyesinde ağ adresiyle (IP adresiyle) erişilir, ama bu erişim gerçekte alt katmandaki fiziksel adreslerle sağlanır. Örneğin Ethernet üzerinden bağlı 192.32.63.8 adresli hosta erişmek için alt seviyede kullanılacak adres IP adresi değil, o IP adresine karşılık gelen MAC adresidir.

Dolayısıyla ağ katmanı, yerel ağda erişmek istediği hostların yalnız IP adresini bilerek işini bitiremez; bu adreslere karşılık gelen MAC adreslerini de bilmesi gerekir. ARP bu konuda yardım eden bir yardımcı (helper) protokoldür. ARP olmasaydı yerel ağdaki iki host arasında IP trafiği kurmanın tek yolu, her IP'nin MAC adresini tek tek elle yazmak olurdu. ARP ortaya atılmadan önce gerçekten bu yöntem uygulanmıştır.

> **Hocanın vurgusu:** ARP olmazsa bir yerel ağda bulunan iki host arasında IP trafiğini gerçekleştirme şansı yoktur.

### 3.2 Örnek ağ

Slayttaki örnek ağ (ekrandan, 00:30:00):

- Solda **CS ağı** (bilgisayar bilimleri), 192.32.65.0/24:
  - Host 1: IP1 = 192.32.65.7, Ethernet adresi E1
  - Host 2: IP2 = 192.32.65.5, Ethernet adresi E2
  - Routerin bu taraftaki arayüzü: E3, 192.32.65.1
- Sağda **EE ağı** (elektrik mühendisliği), 192.32.63.0/24:
  - Host 3: IP3 = 192.32.63.3, Ethernet adresi E5
  - Host 4: IP4 = 192.32.63.8, Ethernet adresi E6
  - Routerin bu taraftaki arayüzü: E4, 192.32.63.1
- Her iki tarafta hostlar bir Ethernet anahtarına (switch) bağlıdır; iki anahtar arasında router vardır.

E1, E2 ve aynı anahtara bağlı routerin E3 arayüzü bir yerel ağ oluşturur. Bunlar yayın (broadcast) mantığıyla, ek bir özelliğe gerek duymadan MAC adresleriyle IP adresleri arasında dönüşüm yapabilir.

### 3.3 ARP sorgusu ve cevabı

Host 1, Host 2'ye erişecektir. Host 2'nin IP adresini bilir, ama MAC adresini bilmez. Bu durumda MAC seviyesinde bir çerçevenin bütün hostlara gitmesini sağlayan yayın adresini kullanır. MAC adresleri 12 onaltılık haneden (48 bit) oluşur; bütün bitler 1 olduğunda adres 12 tane F'den oluşur (FF:FF:FF:FF:FF:FF). Bu adrese gönderilen çerçeve bütün hostlara gider.

Hostlar gelen ARP sorgusuna bakar ve "192.32.65.5 benim adresim mi?" diye kontrol eder. Değilse ilgilenmez, çerçeveyi atar. Normalde bu adres yalnız bir hostta olmalıdır, çünkü ağ adreslerinin tekil olması gerekir. Adresin sahibi olan host "evet, bu benim adresim" der ve sorguyu gönderen Host 1'e doğrudan cevap verir.

Host 2'nin, cevap vermek için Host 1'in MAC adresini ayrıca bulmasına gerek yoktur: Host 1 sorguyu yaparken kendi MAC adresini sorgu çerçevesinin içine yerleştirmiştir; Host 2 bunu gelen mesajdan öğrenir. Sorgu bir yayın olduğu için ağdaki diğer düğümler de bu bilgiyi alıp ileride kullanmak üzere kenara koyabilir; benzer şekilde Host 2'nin cevabından da Host 2'nin MAC adresini öğrenebilirler. Böylece hostlar, kendilerine gelen ya da gelmeyen sorgular ve bunların cevaplarıyla kendilerinde bir **ARP tablosu** oluşturur.

Slayttaki tablo, gönderilen çerçevelerin adreslerini gösterir; pembe sütun ARP ile bulunan hedef Ethernet adresidir (ekrandan, 00:30:00):

| Çerçeve | Kaynak IP | Kaynak Eth. | Hedef IP | Hedef Eth. |
|---|---|---|---|---|
| Host 1 → 2, CS ağında | IP1 | E1 | IP2 | E2 |
| Host 1 → 4, CS ağında | IP1 | E1 | IP4 | E3 |
| Host 1 → 4, EE ağında | IP1 | E4 | IP4 | E6 |

Tablodan görüldüğü gibi Host 1'den Host 4'e giden paketin IP adresleri baştan sona aynı kalır, ama Ethernet adresleri her yerel ağda değişir: CS ağında çerçeve routerin E3 arayüzüne, EE ağında ise router tarafından E6'ya gönderilir.

### 3.4 ARP kayıtlarının yaşam süresi

ARP tablosundaki kayıtların bir yaşam süresi olmalıdır. Bunun birkaç sebebi vardır:

- Hostlar sunucu gibi 7/24 kesintisiz çalışmak zorunda değildir; kapanıp açılabilir, bir an vardır, bir an yoktur.
- Hosttaki ağ kartı (bu örnekte Ethernet kartı) bir donanım parçasıdır ve bozulabilir. MAC adresleri dünya çapında tekildir; standartlar gereği üreticiler iki farklı kartın aynı MAC adresine sahip olmamasını garanti eder. Host 2'nin kartı değişirse yeni kartın MAC adresi farklı olur. Diğer hostların ARP tablolarında eski MAC adresi kalırsa, bir yönetici bu kayıtları elle silmedikçe Host 2'ye ağda erişilemez.

Bu yüzden tablodaki kayıtlara bir yaşam süresi (time to live) verilir.

### 3.5 Routerin özel durumu

Router iki farklı yerel ağa bağlıdır ve bu ağları ağ seviyesinde birleştirir. ARP yayını ise ağ katmanının altında, veri bağlantı katmanında (Ethernet olduğu için MAC alt katmanında) gerçekleşir. Router bu yayın trafiğini bir taraftan diğerine aktarmaz; yani E1, E2, E3 tarafındaki MAC adresi bilgisi E4, E5, E6 tarafına gitmez.

Router ise her iki taraftaki yayınları dinleyerek oradaki adresleri öğrenebilir. Böylece ağ katmanında bir taraftan diğerine geçiş yaparken IP adreslerinden MAC adreslerine şeffaf biçimde geçebilir. O ana kadar öğrenmediği yeni bir IP adresi gelirse router, adres hangi taraftaysa o tarafta ARP yayını yapar; yayının cevabı gelene kadar paket routerda bekler.

### 3.6 Proxy ARP

Bazı durumlarda bir hostun, gerçek sahibi olmadığı bir adres için ARP sorgularına cevap vermesi, o adresi sahiplenmesi ve o adrese gönderilen paketleri alması istenir. Bu durumda host, adresin gerçek sahibi olan hostun vekili gibi, onun yerine davranır. Buna **proxy ARP** denir. Ayrıntısı dersin sonunda mobil IP'de görülür: ev ajanı (home agent) proxy ARP ile hareketli hostun yerine cevap verir.

## 4. DHCP: Dynamic Host Configuration Protocol

DHCP için ayrı bir slayt yoktur; konu sözlü anlatılır.

### 4.1 Bir hostun ağa katılması için gerekenler

Bir IP ağına dahil olmak için IP adresi tek başına yetmez. Gerekenler:

- Hostun kendi IP adresi.
- Ağ maskesi (netmask) ya da ön eki (prefix). Classful ya da classless çalışılsın, bir ön ek ve ona karşılık gelen bir maske vardır.
- Ağ geçidi (gateway): dışarı çıkışı sağlayacak router adresi.
- DNS sunucu adresleri: en az bir, tercihen iki tane. İnternette isimler üzerinden dolaşılır; bu isimlerin IP karşılıkları bir alan adı sunucusuna (DNS) sorularak öğrenilir.

Bu bilgiler olmadan bir hostun IP ağına dahil olması mümkün değildir.

### 4.2 Elle yapılandırma ve otomasyon

Küçük ya da çok değişmeyen statik ağlarda bu bilgiler yapılandırma dosyalarına sabit olarak yazılabilir; Unix'te bunun için standart dosyalar vardır.

> **Ders sonrası not:** Hoca bu bilgilerin örneğin `/etc` altındaki `hosts` dosyasında yer aldığını söyledi. `/etc/hosts` büyük olasılıkla yalnız isim-IP eşleşmelerini tutar; arayüz adresi, maske ve gateway dağıtıma göre farklı ağ yapılandırma dosyalarında, DNS sunucuları ise genelde `/etc/resolv.conf` içinde bulunur.

Ama hostların dinamik olarak katılıp ayrıldığı, kapanıp açıldığı kampüs, hatta metropol ölçeğindeki büyük ağlarda bunu elle yapmak mümkün değildir: hem insan gücü yetmez hem de oluşacak hatalar önlenemez. Bu işin, kuralları belirlenerek otomatikleştirilmesi gerekir. Bu amaçla geliştirilen protokol DHCP'dir.

DHCP'nin bir öncülü vardır: **BOOTP** (boot protokolü). İşletim sistemi açılırken, yani boot sırasında ağ parametrelerinin edinilmesi gerekir; BOOTP bu amaçla tasarlanmıştır, ama bazı kısıtları ve eksikleri vardır ve her senaryoda düzgün çalışmaz. Bugün endüstri standardı olarak yerleşmiş protokol DHCP'dir.

### 4.3 DHCP'nin çalışması

DHCP arka planda aslında bir veritabanıdır: dosyalarla tutulan, sınırları, kısıtları ve kuralları belirlenmiş bir veritabanı. Ağa katılmak isteyen host, sahip olduğu tek temel adresle, yani veri bağlantı katmanındaki MAC adresiyle ağda özel bir yayın yapar (DHCP discover/request). İstek DHCP sunucusuna ulaşınca sunucu kendi tablolarını kontrol eder:

- Bu hosta belirli (sabit) bir adres mi verilecek, yoksa bir havuzdan (pool) rastgele bir adres mi?
- Maske (prefix), gateway adresi ve DNS sunucu adres(ler)i belirlenir.
- Bunlar paketlenip hosta gönderilir.

Bu bilgiyi kendisi saklayamayan ya da yönetimsel olarak kolay yönetilmek istenen hostlara, host adının yanında DNS açısından ait olduğu alan adı da verilebilir. Host adı ve alan adı birlikte **tam nitelikli alan adını** (Fully Qualified Domain Name, FQDN) oluşturur. Örneğin `www.yildiz.edu.tr` adında `yildiz.edu.tr` alan adı, `www` host adıdır.

Hostla DHCP sunucusu normal şartlarda aynı ağda olmalı, birbirine doğrudan erişebilmelidir. Arada başka ağlar varsa istek bir **relay** (aktarıcı) ile iletilmelidir. Büyük kurumlarda merkezi DHCP sunucuları bulunur ve istekler relay ile bunlara ulaştırılır.

### 4.4 Kira süresi ve yedeklilik

DHCP'nin atadığı adresin geri alınabilmesi gerekir. Bu yüzden adres bir **kira süresi** (lease) ile verilir. Kira bitmeden host o IP'yi yeniden istemelidir; isterse aynı adresle devam eder. Kira ve adres bilgileri bir veritabanında saklandığı için DHCP sunucusu kapanıp açıldığında ya da başına bir şey geldiğinde ağda karışıklık çıkar. Bu yüzden DHCP sunucuları genellikle bir birincil, bir ikincil olacak şekilde, yedekli (failover) çalıştırılır.

## 5. Etiket anahtarlama ve MPLS

### 5.1 Neden etiket anahtarlama

IP'de yönlendirme kararı verebilmek için her paketin hedef adresine bakmak gerekir. En uzun ön ek eşleşmesi (longest prefix match) ile adresler toplanır (aggregation), gidilen yerde gerektiğinde yeniden ayrılır; daha önce görülen Oxford ve Cambridge örneğindeki gibi.

Şöyle düşünülür: Amerika'dan çıkan trafik Avrupa'ya gidiyor. Avrupa'ya varana kadar paketin İngiltere'ye mi, Almanya'ya mı, Fransa'ya mı, İspanya'ya mı, Portekiz'e mi gideceğinin hiçbir önemi yoktur. IP seviyesinde toplama yapılsa bile toplanan gruplar yine ayrı ayrı gruplar olarak kalır. Oysa trafik zaten Amerika'dan Avrupa'ya aktarılmaktadır. Bunları bir üst seviyede tek bir demet yapmak, yani "demetlerin demetini" oluşturmak ve en kolay biçimde hızlıca göndermek için geliştirilen yapı **MPLS**'tir (Multi-Protocol Label Switching). Hocanın benzetmesi çiçek demetleridir: saplar önce küçük demetlere, sonra bu demetler tek bir büyük demete bağlanır.

### 5.2 MPLS başlığı

Slayttaki tanım: MPLS paketleri önceden kurulmuş yollar boyunca gönderir; ISP'ler bunu QoS için kullanabilir. Yol, IP katmanının altındaki bir etiketle belirtilir (ekrandan, 00:50:00).

Başlık sırası şöyledir:

```text
| PPP | MPLS | IP | TCP | Kullanıcı verisi | CRC |
```

MPLS başlığı 32 bittir:

```text
|      Label (20)      | QoS (3) | S (1) | TTL (8) |
```

- 20 bit gerçek etiket değeridir; $2^{20} = 1\,048\,576$ farklı etiket kullanılabilir.
- 3 bit servis kalitesi (QoS) alanıdır; $2^3 = 8$ sınıf, 0 ile 7 arası.
- 8 bit TTL alanıdır.
- 1 bit (S) özel amaçlıdır.
- Toplam: $20 + 3 + 1 + 8 = 32$ bit.

Bir etiketin önüne bir etiket daha eklenebilir; etiket sayısında bir sınır yoktur.

> **Ek bilgi (derste anlatılmadı):** S biti büyük olasılıkla "bottom of stack" bitidir: etiketler üst üste yığın olarak eklendiğinde, yığındaki son (en alttaki) etikette 1 yapılır.

### 5.3 Etiketin eklenmesi ve kaldırılması

Slayttaki ikinci tanım: etiket, MPLS ağına (örneğin bir ISP'ye) girerken IP adresine göre eklenir ve ağdan çıkarken kaldırılır; MPLS ağının içinde iletim yalnız etikete göre yapılır (ekrandan, 00:55:00).

Şekildeki akış:

```text
IP paketi --> [Label edge router: etiket ekle] --> Label|IP
          --> [Label switch router: yalnız etikete göre anahtarla] --> ...
          --> [Çıkış routerı: etiketi kaldır] --> IP paketi (sonraki ağa)
```

Böylece her paket için ayrı ayrı IP tablosuna girip arama yapmak, en uzun ön ek eşleşmesi yapmak, toplamak gibi işlerle uğraşmaya gerek kalmaz. Paketler bir yoğunlaşma noktasına gelir, orada ilgili etiketlerle etiketlenir ve sonra yol boyunca etikete göre gider. Doğrudan tek hoplu bir bağlantı varsa bunun anlamı yoktur: paket bir etiketin içine konup öbür taraftan çıkarıldığında yine açılmak zorundadır. Ama aradaki topoloji birden fazla hop'tan oluşuyorsa aktarım tamamen etiketteki değer üzerinden sürer. Bunun için yoldaki her routerın MPLS'i anlayıp işleyebilmesi gerekir; bunlara **label switch router** denir.

Bu yapı sanal devrelere benzer: sanal devrede devre bir kez kurulduktan sonra gelen paket yalnız sanal devre kimliğine göre aktarılır, başka hiçbir şeye bakılmaz ve iletim çok hızlıdır. MPLS de datagram ağlarında böyle bir yapı kurarak yönlendirme kararını en hızlı biçimde verir ve paketleri bir grup halinde hedefe aktarır.

> **Hocanın vurgusu:** Mantık basit ve düz görünür, ama ayrıntıları karışıktır. Önemli olan kavramdır: normal bir datagram ağı üzerinde anahtarlama yaparak aslında bir devre oluşturulabilmektedir. Slaytlar yalnız özettir; ek ayrıntılar kitaptadır.

## 6. OSPF: iç yönlendirme protokolü

### 6.1 Link state yönlendirmenin uygulaması

Link state yönlendirme, ortaya atıldığı dönemde akademik bir çalışma olarak önerilmiş bir yapıdır. Bunun TCP/IP kapsamında uygulanmış, hayata geçirilmiş haline **OSPF** (Open Shortest Path First) denir. Adındaki "open", açık kaynaktaki "open" ile aynı anlamdadır: uygulaması herkese açıktır ve herkes tarafından uygulanabilir. Link state yönlendirme dağıtık biçimde en kısa yolu bulmaya çalışır; OSPF de TCP/IP içinde standart iç yönlendirme (interior routing) protokolü olarak kabul edilmiştir.

Otonom sistemlerin kendi içinde kullandıkları yönlendirme iç (interior) yönlendirmedir. Otonom sistemler organizasyonel, kurumsal, siyasi, ticari nedenlerle ya da ülke ve kıta sınırlarına göre bir araya gelip bir bütün oluşturur; bunlar arasındaki yönlendirme için dış (exterior) yönlendirme protokolleri kullanılır.

### 6.2 Ağın graf olarak modellenmesi

Slayt: OSPF tek bir ağ (örneğin bir ISP) için yol hesaplar ve ağı ağırlıklı kenarlı bir graf olarak modeller (ekrandan, 01:10:00). Bu şeklin benzeri link state yönlendirme anlatılırken de görülmüştü.

Üstte gerçek ağ vardır: LAN 1 ve LAN 2 sırasıyla R1 ve R2'ye bağlıdır; R1, R2 ve R3 birbirine bağlıdır; R3, R4 ve R5 bir yayın LAN'ı olan LAN 3 üzerinden birbirine bağlıdır; LAN 4, R5'e bağlıdır. Altta bunun grafı vardır. Karedeki kenar ağırlıkları (okun yönüne göre):

| Kenar | Ağırlık |
|---|---|
| R1 → LAN 1 | 1 |
| R2 → LAN 2 | 1 |
| R1 ↔ R3 (iki yön) | 5, 5 |
| R1 ↔ R2 (iki yön) | 4, 4 |
| R2 → R3 / R3 → R2 | 7 / 8 |
| R3 → LAN 3 / LAN 3 → R3 | 3 / 0 |
| R4 → LAN 3 / LAN 3 → R4 | 3 / 0 |
| R5 → LAN 3 / LAN 3 → R5 | 4 / 0 |
| R5 → LAN 4 | 5 |

<!-- BELİRSİZ: R2–R3 arasındaki 7 ve 8 ağırlıklarının hangi yöne ait olduğu karede okların küçüklüğü nedeniyle kesin okunamadı. -->

Burada bazı yerlerde birden çok şey tek düğüme indirgenir. R1–R5'in birer düğüm olması zaten anlamlıdır. Bir LAN içinde birden fazla host barındırsa da hostların sayısı önemsizdir; LAN tek bir düğüm olarak ifade edilir. Çünkü ARP örneğinde görüldüğü gibi LAN'a ulaşıldıktan sonra paket yerelde ARP ile teslim edilir: ya doğrudan MAC adresiyle gönderilir ya da statik olarak yazılmış (ya da DHCP ile öğrenilmiş) gateway router üzerinden dışarı çıkılır. Yerel ağ seviyesinde dinamik bir yönlendirmeye gerek yoktur.

Slayttaki not, R3, R4 ve R5'i birbirine bağlayan yayın LAN'ının (LAN 3) her birini diğerlerine bağlayan bir ağ (mesh) olarak modellenebileceğini, ama bunun yerine diğer düğümlerin bağlandığı tek bir düğüm (LAN 3) olarak modellendiğini söyler. Şekilde de "yayın LAN'ı iyi bağlı bir düğüm olarak modellenir" yazar.

### 6.3 Alanlar ve omurga

Slayt: OSPF büyük bir ağı (otonom sistemi) bir omurga alanına bağlı alanlara böler; bu ölçeklenmeye yardım eder ve alan sınırlarından yalnız özetler geçer (ekrandan, 01:15:00).

Şekildeki bir otonom sistem üç alana ayrılmıştır: **Area 0 (backbone)**, **Area 1** ve **Area 2 (stub)**. Router türleri:

- **Internal router:** tamamen bir alanın içinde bulunan router (şekilde Area 1'in içinde).
- **Area border router:** bir alanı omurgaya bağlayan router.
- **Backbone router:** omurga alanındaki router.
- **AS border router:** otonom sistemi dışarıya bağlayan router.

Omurga sıfırıncı alanda açıkça görülür. Omurga olabilmesi için alternatif yollar bulunmalı, yani birden fazla router içermelidir. Bir alanın içinde de router olabilir (internal router). Omurgadaki routerlar ise bir alandan diğerine trafik aktarmak içindir; bir nevi alternatifli otoyollar gibi düşünülmelidir.

### 6.4 OSPF mesajları

OSPF bir link state yönlendirme protokolüdür. Link state yönlendirmede genel isimlerle anlatılan mesajların OSPF'teki karşılıkları şunlardır:

- Hello
- Link State Update
- Link State Ack
- Database Description
- Link State Request

Bütün routerlar dağıtık biçimde Dijkstra'nın algoritmasını kullanarak topoloji üzerinde en kısa yolları hesaplar.

## 7. BGP: dış yönlendirme protokolü

### 7.1 Sınır kapısı benzetmesi

**BGP** (Border Gateway Protocol) bir sınır kapısı gibi düşünülebilir. Bir kurumsal yapıdan başka bir kurumsal yapıya, bir otonom ağdan başka bir otonom ağa geçilir. İki yapı farklı otonom ağlar olarak sınıflandırıldıysa aralarında bir sınır ağ geçidi protokolü olmalıdır. Sınır kapısında neyin geçip neyin geçemeyeceği, neye nasıl davranılacağı söylenir; BGP de böyle bir yapı kurmayı sağlar.

Slayt: BGP birbirine bağlı otonom ağlar arasında yol hesaplar; asıl rolü ağların politika kısıtlarına uymaktır (ekrandan, 01:20:00). Slayttaki not, farklı ağların farklı uygulama ve hedefleri olduğu için tercih edilen yolların bağlantılara iliştirilmiş tek bir ağırlık sayısına indirgenemeyeceğini belirtir.

### 7.2 Politika kısıtları

Slayttaki örnek kısıtlar ve derste verilen açıklamalar:

- **Eğitim ağında ticari trafik yok.** Eğitim ağı üzerinden ticari trafik akıtılamaz; bu bir kuraldır. Bir adım ötesi: ulusal akademik ağın yurt dışı çıkışı daha iyi diye bir ticari servis sağlayıcı kendi trafiğini oradan dışarı gönderemez, çünkü onun trafiğinde ticari trafik de vardır.
- **Pentagon'dan başlayan bir yola Irak'ı koyma.** Tamamen siyasi bir kısıttır: birbiriyle sorunu olan iki ülkenin trafiği aynı yol üzerinden gönderilmez.
- **Daha ucuz ağı seç.** Dışarı çıkarken daha ucuz ağ seçilir.
- **Daha iyi performanslı ağı seç.**
- **Apple'dan Google'a, oradan Apple'a gitme.** Apple'ın iki sitesi arasındaki trafik Google üzerinden, Google'ın iki sitesi arasındaki trafik Apple üzerinden geçirilmez.

> **Hocanın vurgusu:** Buradaki kısıtlar teknik değil, yönetimseldir. İç yönlendirmede paket kaybı düşük, güvenilirliği yüksek, bant genişliği (bit/s) yüksek, gecikmesi düşük yol aranır; bunların hepsi tekniktir. BGP'de ise işin içinde para, siyaset ya da rekabet vardır. BGP bu kuralların verilebilmesine ve trafiğin bu kurallara göre akıtılmasına imkân tanır.

### 7.3 Transit, customer ve peer

Bir sonraki slaytta AS1'den AS4'e kadar dört otonom sistem tanımlanmıştır.

<!-- BELİRSİZ: Bu slaytın (AS1–AS4 ilişkileri) karesi yok; şeklin ayrıntıları aktarılamadı, yalnız sözlü anlatım yazıldı. -->

Hocanın benzetmesi: İstanbul'dan Amerika'ya bir Hollanda havayolu şirketiyle uçulduğunda, İstanbul'dan kalkan uçak Amsterdam'a iner, orada yolcu alır ve Amerika'ya devam eder. Burada bir **transit** geçiş vardır: hedef o otonom sistem değildir, ama trafik o otonom sistem üzerinden aktarılmak zorundadır. **Customer** ilişkisinde hedef doğrudan o otonom sistemdir. **Peer** ilişkisinde ise birbirine eşdeğer yapılar vardır.

BGP'de kuralların temel yaklaşımı, trafiğin transit mi yoksa birbirine denk iki yapı arasındaki trafik mi olduğudur:

- Başkası için trafik taşıyan, taşıdığı trafikten para alır. Yurt dışında cep telefonuyla roaming üzerinden bağlanıldığında, kendi operatörün o ülkedeki ağla yaptığı anlaşmaya göre gidilen yerdeki ağa da konuşma için ödeme yapılır.
- Eşdeğer (peer) yapılar karşılıklı olarak benzer hacimde trafik aktardıkları için birbirlerine yarar sağlar; aralarında ödeme olmayabilir ya da daha ucuz, farklı bir düzenleme olabilir.

Bunların hepsi teknikle değil, yönetimle ilgili kurallardır. BGP protokolünün kendisinde çok karmaşık bir şey yoktur. Ağa yeni bir otonom sistem eklendiğinde bilgisi, eklendiği BGP routerdan itibaren bağlı olduğu diğer BGP routerlara adım adım aktarılır ve herkes onun ağa girdiğini öğrenir. Her BGP router hangi BGP routerlara bağlı olduğunu bildiği için, daha önce Bellman-Ford'da görülen sorunlar olmadan tablolarını günceller ve hesaplarını yapar; ama bu hesapları belirlenen özel kurallara göre yapar.

> **Ek bilgi (derste anlatılmadı):** Bellman-Ford tabanlı uzaklık vektörü yönlendirmede görülen sorun büyük olasılıkla "sonsuza sayma" (count-to-infinity) sorunudur. BGP her yolun bütün AS dizisini taşıdığı için (path vector) bir routerın kendisinden geçen yolu tanıyıp reddetmesi kolaydır.

### 7.4 Mesajların yayılımı ve döngüler

Slayt: BGP mesajları politikaya uygun yollar boyunca yayar; mesaj ön eki (prefix), döngüleri saptamak için AS yolunu (AS path) ve yerel ağ üzerinden göndermek için sonraki hop IP'sini (next hop) içerir (ekrandan, 01:25:00).

Şekilde üç otonom sistem (AS1, AS2, AS3) ve uçlarda A, B, C ağları vardır. C ön eki için duyurular sağdan sola yayılır:

- Üst yol: AS3'teki R3a, "C, AS3, R3a" duyurur; AS2 bunu "C, AS2,AS3, R2a" olarak iletir; AS1 içinde A'ya "C, AS2,AS3, R1a" ulaşır.
- Alt yol: aynı biçimde "C, AS3, R3b", "C, AS2,AS3, R2b" ve "C, AS2,AS3, R1b" duyuruları B'ye ulaşır.
- Paketler bu duyuruların tersi yönünde, A ve B'den C'ye doğru akar.

Yayılımın amacı aynı zamanda döngüleri kırmaktır. Kapalı döngülerin (closed loop) oluşması istenmez, çünkü döngüye giren paketler hiçbir yere gidemez. Bunun için mesajda yolun, yani geçilen otonom sistemlerin belirtilmesi gerekir. Bir router, gelen mesajın hangi otonom sistemlerden geçtiğine baktığında kendisini o listede görürse orada bir döngü vardır ve mesajı yaymaz.

## 8. İnternet multicast ve IGMP

### 8.1 D sınıfı adresler ve sınırlar

IP konusunda D sınıfından söz edilmişti. Slaytı tersten okumak gerekir; en alttaki cümle şöyledir: IP multicast, tek bir ağın içi (örneğin bir veri merkezi ya da kablolu TV ağı) dışında yaygın olarak kullanılmaz (ekrandan, 01:30:00).

Multicast'in çalışabilmesi için belirli şartların sağlanması, sınırların konmuş olması gerekir. İnternetin tamamında multicast yapmak mümkün değildir; yayın (broadcast), yani her şeyin herkese aynı anda gitmesi zaten imkânsızdır. O halde kısıtlar olmalıdır.

### 8.2 IGMP

Kısıtları kurmanın yolu bir multicast grubu tanımlamaktır: bir mesajın kimlere, hangi hostlar tarafından alınacağının belirlenmesi. Başlangıçta bu elle yapılabilir, ama yönetilebilir değildir; otomatik olması gerekir. Bu amaçla ortaya atılan protokol **IGMP**'dir (Internet Group Management Protocol). Amacı, IP ile konuşan hostları bir multicast grubu oluşturmak için dinamik olarak bir araya getirmek, grubu güncellemek ya da ortadan kaldırmaktır. Slayta göre grup üyeliğini routerlarda çalışan IGMP yönetir.

> **Hocanın vurgusu:** ICMP ile IGMP sürekli birbiriyle karıştırılan iki protokoldür, çünkü birinde C, birinde G vardır. Ama birbirlerinden dünya kadar farklıdırlar.

### 8.3 Dense ve sparse mod

Slayt: yollar PIM gibi protokollerle hesaplanır; yoğun (dense) mod budamalı RPF kullanır, seyrek (sparse) mod çekirdek tabanlı ağaçlar kullanır. Genel yönlendirme konusunda görülen iki yaklaşım hatırlatılır:

- **Grupta çok host varsa (dense):** ters yol iletimi (reverse path forwarding) yapılır. Çıkış noktasından varış noktalarına kadar ilerlenir ve nerelerden geçildiği kaydedilir. Geri dönüşte herkes ilerisinde ne olduğunu ve oraya nasıl gelindiğini bildiği için yolları öğrenmiş olur. Multicast olduğu için bütün hostlar grupta değildir, ama büyük kısmının grupta olduğu kabul edilir.
- **Grupta az host varsa (sparse):** çekirdek tabanlı (core-based) bir ağaç kurulur. Az sayıdaki hostun kesişimini sağlayacak, aralarından geçen bir iskelet (çekirdek) oluşturulur; diğer hostlar multicast edilecek veriyi en yakın noktada bu çekirdeğe aktarır.

Bu iki yaklaşımın ötesinde bir şey yoktur.

İnternet multicast'i D sınıfı adresleri kullanır. Günümüzde classless çalışılsa da orijinal classful yapıda bir D sınıfı vardı; classful ya da classless fark etmeksizin bu sınıf her zaman multicast için kullanılır. Bu adresler internette yönlendirilebilir, erişilebilir host adresi olarak kullanılamaz.

### 8.4 Tek ağ örneği

Hoca "tek bir ağ" vurgusunu bir örnekle açıklar. İki servis sağlayıcı ticari bir anlaşma yapmıştır; son kullanıcı açısından hangisinin altyapısı kullanılırsa kullanılsın aynı servis alınıyor gibi görünür. Ama sağlayıcılardan birinin IPTV kutusu yalnız o sağlayıcının kendi altyapısının bulunduğu yerlerde kullanılabilir; ortak sağlayıcının altyapısı üzerinden hizmet verilen yerlerde kullanılamaz. Çünkü ortada iki farklı servis sağlayıcı, iki farklı ağ vardır ve aralarında multicast geçişi yoktur. Bunlar ticari ortaklık yapmış iki kurumdur, ama fiziksel yapıları bağımsızdır: biri doğrudan fiber kullanır, diğerinde fiber bir yere kadar gider, çoğu yerde koaksiyel kablo kullanılır. Slayttaki "tek bir ağ içinde" ifadesi bu yüzden anlamlıdır: tek ağda multicast rahatlıkla kullanılır, farklı ağlar söz konusuysa internet multicast'ini kullanmak ya mümkün değildir ya da çok zordur.

## 9. Mobil IP

Slayt: hareketli hostlara sabit IP'leri üzerinden bir ev ajanı (home agent) aracılığıyla erişilebilir; ev ajanı paketleri mobil hosta ulaştırmak için tüneller, cevap sonraki paketler için yolu iyileştirebilir; routerlarda ya da sabit hostlarda değişiklik gerekmez (ekrandan, 01:35:00). Slayttaki not, bunun daha önce görülen "hareketli hostlar için yönlendirme" konusunun tekrarı olduğunu ve o konunun mobil IP protokolü üzerine modellendiğini belirtir.

Anlatılan yapı IPv4'e göredir. IPv6'da buradaki pek çok şeyin değişmesi öngörülür, ama hâlâ IPv4 kullanıldığı için bunun üzerinden gidilir.

### 9.1 Ev ajanı

Bir host bir konumda durur, oradaki ağa bağlıdır ve oradan servis alır. Bu hostun özelliği hareketli (mobile) olmasıdır. Servis aldığı konumda ona hizmet veren **ev ajanı** (home agent) adlı bir servis vardır. Basitleştirilerek anlatılırsa ev ajanının tek işi, mobil hostun IP adresini ve MAC adresini kendisinde tutmaktır; arka plandaki uygulama ise ciddi bir uygulamadır ve basit sanılmamalıdır. Mobil host ev ajanının bulunduğu ağdaysa, çalışıyor ve ağa bağlıysa ev ajanı hiçbir şey yapmaz; gelen giden paketler doğrudan mobil hosta gelir ve ondan gider.

### 9.2 Care-of adresi ve yabancı ajan

Mobil host bir yakadan öbür yakaya, şekilde sağdan sola götürülür. IPv4 kapsamında hostun yeni yerde eski ağdaki adresin aynısına sahip olması mümkün değildir; farklı bir adres gerekir. Bu geçici adrese **care-of adresi** denir; mobil hostu yeni ağda erişilebilir kılmak için verilir. Bu adresi, ev ajanı gibi çalışan ama görevi care-of adresi vermek ve mobil hostların ağa katılıp ağda hareket etmesini sağlamak olan **yabancı ajan** (foreign agent) verir.

### 9.3 Adım adım işleyiş

Slayttaki şekilde gönderici (sender) sol üstte, ev ajanı sağda (ev adresinde), mobil host sol altta (care-of adresinde) bulunur:

1. **Care-of adresini kaydet:** Mobil host yabancı ajana "ben buyum, senin yetki bölgendeyim, bana bir adres ver; asıl ev adresim şu, bağlı olduğum ev ajanı bu" der. Yabancı ajan bu bilgiyi ev ajanıyla doğrular; hostun iddia ettiği host olduğu onaylanınca ona yeni bir IP adresi verir. Care-of adresini verirken bu bilgiyi ev ajanına da aktarır.
2. **Ev adresine gönder:** Gönderici, hostun hareket ettiğini bilmez, bilmek zorunda da değildir. Hostun ev ajanının bulunduğu ağdaki gerçek adresini bilir ve paketi oraya yollar.
3. **Care-of adresine tünelle:** Ev ajanı, daha önce sözü edilen proxy ARP ile mobil hostun adresini üzerine almıştır; almamış olsaydı paket, host orada olmadığı için hedefine hiç ulaşamazdı. Ev ajanı paketi mobil host adına alır ve care-of adresine gönderir. Gönderici farkında olmadan, hostun gerçek adresine gönderdiğini düşünürken aslında hareketli olan yeni adrese göndermiş olur.
4. **Göndericiye cevap:** Mobil host gelen pakete doğrudan cevap verebilir, çünkü paketin kaynak adresi doğrudan göndericidir.
5. **Care-of adresine tünelle:** Bunun üzerine gönderici, mobil hosta şimdilik yeni bir adresten erişmesi, ev adresini kullanmaması gerektiğini öğrenir. Bundan sonra ev ajanı üzerinden aktarım yerine paketleri doğrudan care-of adresine gönderebilir.

Bu karmaşık yapı çalışır. Ama tamamen IPv6'ya geçilmiş olsaydı bu kadar karmaşık bir yapıya gerek kalmayacaktı: ev adresi ve care-of adresi meseleleri kendiliğinden çözülmüş olacak, mobil host nerede olursa olsun hep aynı adresten değişiklik olmadan erişilebilir olacaktı.

Bu konuyla ağ katmanı tamamlanır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:59): Bir paketin karşı taraftaki ağ katmanına gidip geri dönüşü gelene kadar geçen süreye ne denir? Tek yön süresi nasıl kabul edilir?

> **Çözüm:** Round trip time (gidiş-dönüş süresi) denir. Gidiş ve dönüş her zaman eşit olmasa da kolaylık için tek yön süresi bunun yarısı kabul edilir. Ölçüm ağ katmanında ICMP timestamp request/reply (ya da echo/echo reply) ile yapılır.

**Soru 2** (derste sözlü, 00:32:33): ARP sorgusuna cevap veren Host 2'nin, Host 1'e cevap göndermek için ayrıca Host 1'in MAC adresini bulmasına gerek var mı?

> **Çözüm:** Hayır. Host 1, sorguyu yaparken kendi MAC adresini sorgu çerçevesinin içine yerleştirir; Host 2 bunu gelen mesajdan öğrenir. Yayını duyan diğer hostlar da bu eşleşmeyi tablolarına alabilir.

**Soru 3** (derste sözlü, 00:36:25): Router, ARP yayınlarını bir LAN'dan diğerine aktarmıyorsa iki taraftaki MAC adreslerini nasıl bilebilir?

> **Çözüm:** Router her iki taraftaki yayınları dinleyerek o taraftaki adresleri öğrenir. Bilmediği bir IP adresi gelirse ilgili tarafta kendisi ARP yayını yapar ve cevap gelene kadar paketi bekletir.

**Soru 4** (derste sözlü, 00:22:58): ICMP source quench (choke paketi) kullanmanın sakıncası nedir?

> **Çözüm:** Tıkanmış bir ağda kaynağa geri ek kontrol paketi göndermek trafiği artırır; hiç kaynağa ulaşamayabilecek paketler için ek trafik üretilir. Bu yüzden "yangına benzin dökmek" gibidir.

**Soru 5** (derste sözlü, 01:27:47): Multicast gruplarının elle değil, otomatik olarak kurulup yönetilmesi için hangi protokol kullanılır?

> **Çözüm:** IGMP (Internet Group Management Protocol). ICMP ile karıştırılmamalıdır; ICMP IP'nin kontrol mesajlarını taşır.

**Soru 6** (derste sözlü, 01:35:48 ve 01:37:47): Mobil IP'de mobil hosta care-of adresini kim verir ve ev ajanı bu adresi nereden öğrenir?

> **Çözüm:** Care-of adresini yabancı ajan (foreign agent) verir. Yabancı ajan hostu kaydederken bu adresi ev ajanına da aktarır; ev ajanı göndericiden gelen paketleri bu adrese tüneller.

## Dersin Toparlaması

Bu derste ağ katmanı tamamlandı. Önce IP'nin tek başına çalışmadığı, yanında ICMP, ARP ve DHCP gibi kontrol protokollerine ihtiyaç duyduğu görüldü. ICMP; ping, traceroute, parçalama sorunları, geçersiz başlıklar, tıkanıklık bildirimi, redirect ve router keşfi için IP katmanları arasında kontrol mesajları taşır. ARP, ağ katmanı adresini yerel ağdaki fiziksel adrese çevirir ve kayıtları yaşam süresiyle bir tabloda tutar; proxy ARP ile bir host başka bir hostun adına cevap verebilir. DHCP ise bir hostun ağa katılması için gereken adres, maske, gateway ve DNS bilgilerini kira süreli olarak otomatik dağıtır.

Ardından ölçekli yönlendirme yapıları ele alındı. MPLS, datagram ağı üzerinde etiketlerle sanal devre benzeri hızlı bir iletim kurar. OSPF, link state yönlendirmenin otonom sistem içindeki standart uygulamasıdır; ağı graf olarak modeller ve omurgaya bağlı alanlara böler. BGP ise otonom sistemler arasında teknik değil, ticari ve siyasi politika kurallarına göre yol seçer ve AS yolu ile döngüleri önler. Son olarak multicast'in D sınıfı adresler ve IGMP ile neden yalnız tek bir ağ içinde pratik olduğu ve IPv4'te mobil hostların ev ajanı, yabancı ajan ve care-of adresiyle nasıl erişilebilir kılındığı anlatıldı; IPv6'nın bu karmaşıklığı büyük ölçüde ortadan kaldıracağı vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
