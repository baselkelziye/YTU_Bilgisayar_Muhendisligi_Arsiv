# Ders 11 Genişletilmiş Notu: Ağ Saldırılarının Tekrarı ve Ağ Savunması (Ingress Filtering, Firewall, IDS, VPN)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Ağ Protokollerinde Güvenlik
- 2. Ağın Kötü Niyetli Olduğunu Varsaymak
- 3. DoS ve DDoS Saldırılarının Tekrarı
- 4. Sahte IP'ye Karşı Ingress Filtering
- 5. Client Puzzle
- 6. Ağ Savunması: Servisler ve Firewall
- 7. Network Address Translation (NAT)
- 8. Saldırı Tespit Sistemleri (IDS)
- 9. Virtual Private Network (VPN) ve Sıfır Güven
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Ağ Protokollerinde Güvenlik

Ders, önceki haftada işlenen ağ saldırılarının ve son olarak ele alınan dağıtık servis engelleme (Distributed Denial of Service, DDoS) saldırısının kısa bir tekrarıyla başlar. Ardından konuyla ilgili birkaç ayrıntıya, özellikle de savunma tarafına geçilir.

### 1.1 On-path ve off-path saldırgan

Saldırgan iki konumda olabilir. Trafiğin doğrudan aktığı yol üzerindeyse ona **on-path saldırgan** denir. Yolun üzerinde değilse **off-path saldırgan** denir. Off-path saldırgan trafiği izlemek, engellemek ya da değiştirmek için bir ara adıma ihtiyaç duyar. Bunun iki yolu vardır:

- Derste daha önce görülen saldırı tiplerinden birini kullanarak trafiğin aktığı yoldaki bir sistemin kontrolünü ele geçirmek.
- ARP ya da BGP örneklerindeki gibi kötü niyetli paketler göndererek trafiği kendi üzerinden geçecek şekilde yönlendirmek.

İkinci durumda saldırı aslında bir **ortadaki adam (Man in the Middle, MITM)** saldırısına dönüşür: off-path saldırgan on-path hale gelir.

### 1.2 Güvenliğin üç unsuru açısından protokoller

Hoca, "No security guarantees" başlıklı slaytta (ekrandan, 00:05:00) en çok kullanılan protokolleri güvenliğin üç temel unsuruna göre değerlendirir. Slayttaki metin şöyledir:

- **Confidentiality:** Ethernet, IP, UDP ve TCP hiçbir gizlilik sağlamaz; bütün trafik açık metindir (cleartext). On-path saldırgan her şeyi yapabilir. ARP ve BGP saldırıları off-path saldırganın on-path olmasına ve bağlantıları MITM ile ele geçirmesine izin verir.
- **Integrity:** Saldırganın trafiği değiştirmediğine dair garanti yoktur. Ethernet, IP ve UDP sahte (spoofed) paketlere karşı korumasızdır. TCP kaynak kimliği için zayıf bir garanti sağlar.
- **Availability:** Saldırganlar RST paketi enjekte etmeyi deneyebilir.

Fiziksel ve veri bağı katmanındaki Ethernet, ağ katmanındaki IP ve taşıma katmanındaki UDP ya da TCP gizlilik açısından hiçbir şey sağlamaz. Trafik herkesin okuyup anlayabileceği biçimde gider, kriptografi kullanılmaz. Bu yüzden on-path saldırgan trafiği izleyebilir, engelleyebilir, değiştirebilir ve olmayan trafik üretebilir.

Bütünlük açısından bu protokollerde saldırganın trafiği değiştirmediğini garanti eden bir özellik yoktur; kaynak adresin sahte olmasına karşı da bir koruma yoktur. TCP'de 3 yollu el sıkışmada (3-way handshake) birinci paketi gönderenle, ikinci pakete cevap olarak üçüncü paketi gönderenin aynı taraf olup olmadığı sıra numaralarından anlaşılmaya çalışılır. Hoca bunu "kim kimdir"i anlamaya yönelik çok basit bir özellik olarak niteler.

Süreklilik açısından da sorun vardır: mevcut bir TCP bağlantısı, araya reset (RST) paketi gönderilerek sonlandırılabilir. Bunun için port numarasını ve sıra numarasını tahmin etmek yeterlidir; belirli şartlarda bu tahmin çok kolaylaşır.

Sonuç olarak ağ protokolleri, tanımlandıkları ve gerçekleştirildikleri halleriyle gizlilik, bütünlük ve süreklilik (confidentiality, integrity, availability) açısından ne bizi ne de kendilerini koruyacak bir şey içermez. Hoca bunu çok ciddi bir sorun olarak niteler.

## 2. Ağın Kötü Niyetli Olduğunu Varsaymak

### 2.1 Çözüm: her zaman TLS

"Assume network is malicious" slaytında (ekrandan, 00:10:00) temel ilke şudur: ağ her zaman size karşıdır. Kurumsal ağ da internet de olsa her türlü saldırıyla karşılaşma ihtimali vardır. Slayttaki çözüm: büyük ölçekli dinlemeye (ör. istihbarat kurumları) karşı herhangi bir koruma ya da verinin on-path saldırgan tarafından değiştirilmediğine dair bir garanti isteniyorsa her zaman TLS kullanılmalıdır.

Alınıp verilen bilgi mahremse ve dinlenmesi ya da değiştirilmesi istenmiyorsa taşıma katmanında kriptografiden, yani **Transport Layer Security (TLS)** protokolünden yararlanılmalıdır. Kriptografi kullanmak gizliliğin yanında paketlerin değiştirilmediğini de belirli bir noktaya kadar garanti eder. Paket bozuldu mu, değiştirildi mi, yeniden ya da fazladan mı üretildi gibi sorulara da belirli bir noktaya kadar cevap sağlar.

### 2.2 TLS yalnız hassas içerik için değildir

Slayttaki not: HTTPS ve TLS yalnız hassas materyal için değildir; web sitelerine kötü niyetli JavaScript ya da zararlı yazılım enjekte edilen saldırılar olmuştur (ekrandan, 00:10:00). Hoca bunu şöyle açıklar: yalnız bizim için önemli dosyaların ya da bilgilerin TLS ile şifreli alınıp verilmesi tek başına yeterli değildir. Bunları sunan servisteki diğer bileşenlerin de TLS ile sunulması gerekir. Bir web sayfasının bir kısmı HTTPS, diğer kısmı HTTP ile sunuluyorsa sorun çıkar.

Hoca bu noktada cookie bayraklarını hatırlatır:

- Cookie'lerin yerel JavaScript tarafından okunmaması, değiştirilmemesi ve kopyalanmaması isteniyorsa cookie **`HttpOnly`** olarak tanımlanır.
- Kullanıcının, erişmek istediği siteye çok benzeyen başka bir siteye yönlendirilip cookie'lerinin oraya gönderildiği saldırılarda cookie'lerin elden gitmemesi için cookie **`Secure`** olarak tanımlanır.

> **Ek bilgi (derste anlatılmadı):** `Secure` bayrağı taşıyan bir cookie tarayıcı tarafından yalnız HTTPS bağlantısı üzerinden gönderilir; böylece açık HTTP trafiğini dinleyen ya da yönlendiren bir saldırgan cookie'yi göremez.

### 2.3 Kendi protokolünü yazmamak

Bir öğrencinin aklına şu gelebilir: madem bugün kullandığımız protokollerin hepsinde güvenliğin üç unsuru açısından ciddi açıklar var, kendi güvenli ağ protokolümü yazayım. Hoca bunun teoride doğru olduğunu, ama pratikte bir protokolün olgunlaşmasının, sorunlarının ortaya çıkarılıp çözüm yöntemlerinin oluşturulmasının çok uzun sürdüğünü söyler. Bu olgunluğa ulaşmak için protokolün yoğun biçimde kullanılması gerekir. Bir uygulama için geliştirilen özel bir protokol, geliştiricinin analizine göre çok güvenli görünebilir. Başkaları farklı bir gözle ve farklı analizlerle baktığında ise o protokolde pek çok açık ortaya çıkabilir.

> **Hocanın vurgusu:** Temel kural, mevcut, güvenliği test edilmiş ve onaylanmış protokollerden şaşmamak ve bunları uygulamanın içeriğine ve özelliğine göre kullanmaktır.

## 3. DoS ve DDoS Saldırılarının Tekrarı

### 3.1 Tanım ve iki tip

**Servis engelleme (Denial of Service, DoS)** saldırısı, bir servisin, bir ağın ya da bir kurumun çok yoğun ağ trafiğiyle gerçek isteklere cevap veremez hale getirilmesidir. Anahtar nokta asimetridir: saldırgan çok az efor harcar, basit paketler ve mesajlar kullanır. Bu isteklerin karşılığında sunucu (kurban) tarafında yapılması gereken işlem ise ciddi işlemci gücü gerektirebilir ve ortaya çıkan veri çok fazla bant genişliği kullanabilir. Bu istekler arka arkaya, kesintisiz gönderildiğinde hedef fiilen devre dışı kalır.

İki tip vardır:

- **Hata (bug) tipi:** Protokoldeki asimetriden yararlanır. İstek göndermek kolaydır ama cevap üretmek işlemci gerektirir ya da cevap istekten büyüktür; sunucunun durum bilgisi tutması da bu tipe girer.
- **Sel (flood) tipi:** Sunucunun cevap veremeyeceği kadar çok sayıda istek üretilir.

DoS fırsatı her katmanda vardır: link, ağ, taşıma ve uygulama katmanı.

### 3.2 SYN flood

"SYN Floods" slaytındaki şemada (ekrandan, 00:15:00) saldırgan bir botu yönetir. Bot hedefe sahte kaynak adresli SYN paketleri (Spoofed SYN Packet) gönderir. Hedef her biri için SYN-ACK cevabı yollar, ama bu cevaplar var olmayan ya da habersiz adreslere gider (şemada soru işaretleri) ve üçüncü paket hiç gelmez.

Sunucu el sıkışmadaki istemci bilgisini sakladığı ve bunun için ayrılan yer sınırlı olduğu için bir süre sonra yeni bağlantı saklayamaz hale gelir. Saldırgan bir botnet üzerinden sahte bağlantı istekleri gönderdiğinde gerçek isteklere cevap verilemez: dışarıdan bakıldığında sunucu çalışmaktadır, ama bağlantı kurulamaz. Sorun kaynakların, özellikle bellek ve tampon (buffer) alanının kısıtlı olmasıdır.

Neyin yapılmaması gerektiği önceki derste görülmüştü: zaman aşımını (timeout) kısaltmak ya da kuyruk uzunluğunu artırmak çözüm değildir. Çözüm, üç paket değiş tokuşu yapılıp gerçek bir bağlantı kurulana kadar bağlantının ara aşamalarıyla ilgili bilginin sunucu tarafında tutulmamasıdır. Bunun için cookie mantığından (SYN cookie) yararlanılır.

### 3.3 Amplification (kuvvetlendirme) saldırıları

Kuvvetlendirme saldırısında istekler çok kısa, cevaplar çok uzundur. Hocanın örneğinde istek en fazla 30-40 bayttır; buna karşılık 3000-4000 bayt, bazen 30-40 bin bayt ya da daha büyük cevaplar üretilebilir.

> **Ders sonrası not:** Hoca bu oranı bir yerde "10 katı", bir yerde "60-70-80 katı" diye andı. Verdiği sayılarla oran 3000/30 = 4000/40 = 100 kat, 30-40 bin bayt için ise yaklaşık 1000 kattır.

Saldırı şöyle işler: botnet, kaynak adresi hedef kurban olan sorguları açık DNS sunucularına gönderir. Açık DNS sunucuları cevabı kaynak adrese, yani kurbana yollar. Kurban hiç istemediği DNS cevaplarıyla boğulur. 30 baytlık bir isteğe 3000-4000 baytlık cevap gelir ve bunlardan binlerce, on binlerce, yüz binlercesi aynı anda gönderilir. DNS böylece bir UDP kuvvetlendiricisi (amplifier) olarak kullanılabilir. NTP'de de `monlist` sorgusu, sorgu yapmış IP adreslerinin uzun bir listesini döndürdüğü için aynı amaçla kullanılır.

Yapılması gerekenler:

- Bir DNS sunucusu internette herkese hizmet verecek şekilde açık yapılandırılmamalıdır.
- NTP sunucusu `monlist` gibi çok trafik üreten sorgulara yalnız yönetimsel adreslerden geldiğinde cevap vermelidir. Ancak kaynak adresler sahte olabileceği için bu da sorunludur; hocaya göre hiç cevap vermemek neredeyse daha iyidir.

Bu konuda her yıl yapılan incelemelerde, 2019-2020 itibarıyla DNS ve NTP açısından yapılandırması yanlış ya da eksik, herkesin kullanabileceği yüz binlerce sunucu bulunduğu görülür. Bunlar ciddi saldırılarda kullanılabilecek UDP kuvvetlendiricileridir.

Hoca önceki derste incelenen olayları hatırlatır: 2013 ve 2014 saldırıları; 2013 saldırısında yalnız üç ağın sahte IP kullanımına izin vermesi, yani bir yanlış yapılandırma; memcached ile ilgili saldırılar. <!-- BELİRSİZ: Altyazıda "2016'daki Wall Street Journal saldırısı" memcached ile birlikte anılıyor; olayın adı ve yılı altyazıdan net çıkmıyor. -->

2018'de memcached üzerinden yapılan saldırılarda trafik 1,7 terabit/saniyeye kadar çıkmıştır. Bunun nedeni, gelen isteğe göre üretilen cevabın boyutunun 1'e 50 bin oranına varmasıdır.

### 3.4 Mirai

Mirai, yaklaşık 200 bin IoT cihazının ele geçirildiği, sel tipinde çok büyük bir saldırıydı. Önceki derste Mirai'nin yapısı anlatılmıştı: önce cihazları sorgular, hangi cihazı ele geçirdiğinin kaydını tutar, cihazın tipine göre o cihazı kontrol altına alacak paketi gönderir ve sonra komut yollayarak cihazı saldırının parçası yapar.

"What made Mirai Successful?" slaytına göre (ekrandan, 00:20:00) Mirai şaşırtıcı derecede kötü yazılmış bir zararlı yazılımdır ve yeni ya da karmaşık bir teknik kullanmaz. Slaytın sağındaki bulutta Mirai'nin türediği önceki botnetler sayılır: Lizkebab, BASHLITE, Qbot, Torlus, Gafgyt, LizardStresser. Mirai'nin başarılı olmasının üç nedeni:

- IoT güvenlik çıtası çok düşüktür.
- Saldırının basitliği, zararlı yazılımın farklı türden (heterojen) donanımları ele geçirmesini sağladı.
- Durumsuz (stateless) tarama, önceki sürümlere göre bir ilerlemeydi.

Hoca bunları şöyle açar. Saldırganlar hangi cihazda fabrika çıkışında hangi şifrelerin kullanıldığını toplamış ve bunları deniyorlardı. Cihazlar zaten kendilerini tanıtmaya meraklıdır: bağlantı kurulduğunda kamera kamera olduğunu, yazıcı yazıcı olduğunu söyler. IoT cihazlarında şifreler basittir ve bilinir, özel tedbir alınmaz. Saldırının tasarımı basittir, bu yüzden yönetmesi de kolaydır. Tarama "önce şunu taradım, sonra bunu yaptım" biçiminde durum tutarak yapılmaz; cihazın tipi anlaşıldıktan sonra doğrudan kütüphanedeki şifreler gönderilir. Girmeyi başardığı anda cihaz kaydedilir ve cihaz kendisini rapor etmeye başlar. Yani "bu mu?" denecek kadar basit bir yapı, çok etkili ve büyük bir saldırıda kullanılabilmiştir.

Mirai'nin hedeflerinden biri bir güvenlik blogu (KrebsOnSecurity) idi. Saldırının amacı, saldırganların nasıl çalıştığına dair bilgilerin o blogda açıklanmasını engellemekti.

> **Ders sonrası not:** Önceki derste Mirai ile yaklaşık 600 bin cihazın ele geçirildiğinden söz edilmişti; bu derste hoca 200 bin dedi. Büyük olasılıkla fark, sayının ölçüldüğü zamana bağlıdır (bir andaki etkin bot sayısı ile en yüksek toplam sayı).

### 3.5 Project Shield ve gerçek adreslerden saldırı

Bu tür saldırılara karşı Google'ın **Project Shield** hizmeti önceki derste konuşulmuştu. Project Shield sahte IP adreslerini etkili biçimde devre dışı bırakır: bağlantı kurulmadıkça istekleri arkadaki gerçek web sitesine iletmez. Bunun karşı hamlesi, saldırının gerçek adreslerden yapılmasıdır. Adresler gerçek olduğunda ise savunma o adresleri engelleyebilir ya da onlara trafik sınırlaması getirebilir. Hoca bunun bütün web siteleri için geçerli bir sorun olduğunu söyler, çünkü web sitelerinde çok basit bir isteğe çok büyük cevap üreten uygulamalar ya da içerikler sık bulunur.

Hoca ayrıca 1,35 terabit/saniyelik GitHub saldırısını hatırlatır: bir sayfaya gömülen JavaScript ile başka bir sunucuyla bağlantı kurulması, o sunucunun bir JavaScript dosyası enjekte etmesi ve bunun sonucunda çok yoğun trafik oluşması.

> **Ders sonrası not:** Büyük olasılıkla burada iki ayrı olay birleşmiştir. GitHub'a yönelik 2018'deki 1,35 Tbps saldırı memcached kuvvetlendirmesiyle yapılmıştır; enjekte edilen JavaScript ile ziyaretçilerin tarayıcılarının GitHub'a trafik göndermesi ise 2015'teki ayrı bir saldırıdır. <!-- BELİRSİZ: Altyazıda "Imageflat.js" olarak geçen dosya adı doğrulanamadı. -->

## 4. Sahte IP'ye Karşı Ingress Filtering

### 4.1 Tanım

Sahte IP adresi kullanımını engellemenin yolu **ingress filtering**'dir. Bir servis sağlayıcıdan (ISP) dışarı çıkan trafikte sahte IP kullanılıp kullanılmadığı ISP tarafından tespit edilir; kullanılmışsa o paketler ISP sınırlarının dışına çıkarılmaz.

Hocanın örneği: Türkiye'deki bir servis sağlayıcı kendi iç ağında kullanıcılarının hangi IP adreslerini kullandığını çok iyi bilmek zorundadır, çünkü adres dağıtımını kendisi yapar. Bunların dışında bir kaynak adresle dışarı çıkmak isteyen bir paket varsa ISP onu dışarı çıkarmamalıdır.

### 4.2 Neden yaygın değil?

"Ingress Filtering" slaytı (ekrandan, 00:25:00) sorunu şöyle özetler:

- Bütün ISP'lerin bunu yapması gerekir; küresel koordinasyon ister.
- Ağların %10'u uygulamazsa savunma kalmaz.
- ISP'nin bunu uygulamak için bir teşviki yoktur; sorun ISP'yi etkilemez.
- 2017 itibarıyla (CAIDA): otonom sistemlerin %33'ü sahteciliğe izin veriyor; duyurulan IP adres alanının %23'ü sahteciliğe izin veriyor.
- 2013'teki 300 Gbps'lik saldırı, saldırı trafiğini yalnız 3 ağdan göndermiştir.

Hoca bunu şöyle açar: Türkiye'de bile birçok ISP vardır; bütün ülkelerdeki bütün ISP'ler hesaba katıldığında bunların yüzde 10'u bile kurala uymazsa olay biter. ISP'leri bunu yapmaya zorlayan bir yasal uygulama yoktur ("yapmazsan lisansını geri alırız" gibi). ISP için bu bir yüktür: kendisinden çıkan bütün kaynak adresleri kontrol etmek ve kendisine ait olmayanları durdurmak işlem gücü gerektirir ve yapmak istemeyeceği bir yatırımdır.

İnternette her ağ bağımsız bir otonom sistemdir (autonomous system) ve her birinin bir numarası vardır. 2017 araştırmalarına göre otonom sistemlerin yaklaşık üçte biri sahte IP'ye izin verir. Kullanımdaki IP adres alanı üzerinden ağlara bakıldığında da oran %23'tür; yani dörtte bir ile üçte bir arasında bir sahtecilik izni vardır. Hoca bunu felaket olarak niteler.

## 5. Client Puzzle

Önceki derste anlatılan **client puzzle** yönteminde istemci yavaşlatılmaya çalışılır. İstemciye işlemci yoğun ya da bellek yoğun bir soru sorulur. İstemci bunu hesaplarken zaman kaybeder ve arka arkaya göndereceği istekler arasında gecikme oluşur.

Yöntemin kötü yanı: gerçekten meşru trafik üreten istemciler de bu hesaplamalar yüzünden enerji kaybeder (pille çalışan cihazların ömrü kısalır) ya da saldırgan olmadıkları halde hızlı trafik üretemez.

## 6. Ağ Savunması: Servisler ve Firewall

### 6.1 Kurulumla açılan servisler

Bir sistem kurulduğunda standart kurulumun sonucunda üzerinde pek çok yerel servis çalışmaya başlar. Örneğin HTTPS üzerinden bir web sunucusu 443 numaralı portta, uzaktan erişim için SSH 22 numaralı portta çalışmaya başlar. Sorulması gerekenler:

- Bu servisleri kullanmak istiyor muyuz?
- Bunları internete açmak istiyor muyuz?
- Açacaksak standart portlardan mı açmak istiyoruz? Kendi özel kullanımımız ya da özelleştirilmiş bir uygulama içinse ve herkese doğrudan hizmet vermeyecekse portu değiştirmek düşünülebilir.

Bir üst seviye çözücüye giderek özyinelemeli (recursive) sorgulama yapan DNS çözücü servislerinin UDP kuvvetlendirmesinde ne kadar etkili olduğu ve bu saldırının temelini oluşturduğu görülmüştü. Bu servislerdeki yapılandırma sorunları giderilmelidir.

Windows dosya paylaşımı ilk günlerden beri sürekli hata içermesi ve saldırıya açık olmasıyla bilinir. Yerel ağda olunduğu için güvenli sanılır ve çoğu zaman bilgisayarlara erişirken şifre konmaz. Bir saldırgan, örneğin daha önce görülen bir buffer overflow saldırısıyla bir sisteme girdiğinde, o sistemin bulunduğu yerel ağda bir bilgisayardan diğerine kolayca yayılabilir.

### 6.2 Firewall'un temel yapısı

"Firewalls" slaytı (ekrandan, 00:30:00): yerel ağ (LAN) internetten ayrılır ve yalnız bazı trafiğin geçmesine izin verilir. Bazen kurallar router üzerindedir, bazen ayrı bir cihaz kullanılır. Slayttaki şemada yerel ağdaki bilgisayarlar bir router'a bağlıdır, router internete çıkar ve firewall router'a bağlı ayrı bir cihaz olarak gösterilir.

Hoca firewall'un yazılım ya da donanım olabileceğini ekler. Temel kural şudur: dışarıdan gelen her türlü trafik bir kurallar dizisinden geçirilir ve buna göre izin var ya da yok kararı verilir.

Filtreleme şu bilgilere göre yapılır:

- Kaynak (source) IP adresi
- Hedef (destination) IP adresi
- Protokol numarası (TCP ya da UDP)
- Kaynak port numarası
- Hedef port numarası

Beş bilgi olduğu için buna **five-tuple** (beşli) denir. Her türlü kural tabanlı filtreleme bunlar üzerinden yazılabilir. Hocanın verdiği örnek kural: "TCP 445 portuna gelen bütün içeri yönlü (inbound) paketleri at (drop)". Dışarıdan içeriye gelen ve 445 portuna giden bütün paketler çöpe atılır.

### 6.3 Stateful filtreleme

Yalnız dışarıdan içeriye gelen trafik için filtre yazıldığında bir sorun çıkar: dışarı giden bağlantıların dönüş paketleri de bu portlar üzerinden gelebilir. Bu durumda içeriden başlayan bir trafiğin dışarıdan dönüşü bloklanır ve bağlantı devam edemez. Bunun önüne geçmek için **stateful (durum bilgili) filtreleme** yapılır.

Hoca bunun için port numarası aralıklarını hatırlatır:

- **1-1023:** Sistem tarafından kullanılan, herkesçe bilinen servis portları (HTTP 80, SSH 22, HTTPS 443).
- **1024-49151:** Kullanıcıların uygulamalarına açık, daha az bilinen portlar (kayıtlı portlar). Bunların bir şekilde duyurulması gerekir.
- **Geçici (ephemeral), dinamik ya da özel portlar:** Bağlantıların çoğullanması için kullanılır. Bağlantı örneğin 80'den kabul edilir, ama sunucunun 80'den dinlemeye devam edebilmesi için bağlantı arka tarafta başka bir porta aktarılır.

> **Ek bilgi (derste anlatılmadı):** IANA'nın tanımına göre geçici (dinamik/özel) port aralığı 49152-65535'tir; işletim sistemleri bu aralığı farklı ayarlayabilir.

Port değiştirme örneği: SSH 22 numaralı portta çalışır ve bunu herkes bilir. SSH'yi yalnız siz kullanacaksanız ve herkes erişip bir şey çalıştırmayacaksa, SSH portunu 22'den alıp kullanıcı kayıtlı port aralığında örneğin 4444, 7777 ya da 2345 gibi bir porta koyabilirsiniz.

Stateful firewall içeriden dışarıya giden her paketi inceler. O paketteki hedef portun dönüşte kaynak port olacağını bildiği için dönüş paketini içeri girecek şekilde kabul eder.

### 6.4 Host seviyesinde firewall: iptables

Firewall ağ seviyesinde çalıştırılabildiği gibi host seviyesinde de çalıştırılabilir. Linux'ta bunun için `iptables` komutu vardır; bir firewall uygulamasının yönetim arayüzüdür. Hoca slayttaki örnek kuralları şöyle okur:

- Bağlantılar izlenir (connection tracking); "established" ve "related" durumundaki, yani dışarı gidip geri dönen bağlantılara izin verilir (eylem: accept).
- Dışarıdan gelen (input), protokolü TCP ve hedef portu 22 olan paketlere de izin verilir; yani SSH bağlantılarına izin verilir.

<!-- BELİRSİZ: iptables kurallarının tam sözdizimi ekranda gösterildi ama karelerde yok; kurallar yalnız hocanın anlatımından aktarıldı. -->

### 6.5 Uygulama seviyesinde filtreleme

Filtreleme uygulama seviyesinde de yapılabilir:

- **E-posta:** E-postayla virüs gönderilebilir. SMTP protokolü dinlenir; gelen e-posta doğrudan kullanıcıya iletilmek yerine önce çözülür, bütün parçaları virüs taramasından geçirilir, sorun yoksa kullanıcıya aktarılır.
- **SQL injection:** HTTP POST isteklerinin içinde eşittir işareti, `or 1=1` gibi bir ifade, tek tırnak ya da noktalı virgül olup olmadığına ve bunların özel bir kalıpla arka arkaya gelip gelmediğine bakılır.

### 6.6 Dışarı giden trafik

Kurumlar genelde içeri gelen trafiği kontrol etmek ve yasaklamakla o kadar meşguldür ki dışarı giden trafikle çoğu zaman ilgilenmezler. Oysa dışarı giden trafik de en az içeri gelen kadar önemlidir. Örnekler:

- Kötü niyetli web sitelerine erişimin engellenmesi.
- Kurum içinden dışarıya bilgi sızdırılmasının önlenmesi.
- BitTorrent gibi çok bant genişliği harcayan uygulamaların engellenmesi.

## 7. Network Address Translation (NAT)

"Network Address Translation (NAT)" slaytına göre (ekrandan, 00:35:00) NAT iki farklı adres uzayı arasında eşleme yapar ve çoğu ev router'ı hem NAT hem de firewall'dur.

Router'ın internet tarafındaki adresler herkesçe bilinir, ortak kullanılır ve tekil (unique) olmak zorundadır. İç taraftaki özel (private) adresler ise farklı ağlarda aynı olabilir; evdeki ADSL router'larını düşünün, örneğin 192.168.1.1 bunlardan biridir. Bu iş için üç alt ağ ayrılmıştır (A, B ve C sınıfı). Slayttaki özel alt ağlar:

- 10.0.0.0 - 10.255.255.255
- 172.16.0.0 - 172.31.255.255
- 192.168.0.0 - 192.168.255.255

Slayttaki şemada yerel ağda (özel IP adresleri 192.168.X.X) 192.168.100.3, 192.168.100.4 ve 192.168.100.5 adresli üç bilgisayar vardır. Bunlar varsayılan ağ geçidi (default gateway) 192.168.1.1 olan Router/NAT cihazına bağlıdır. Cihazın internet tarafındaki genel (public) IP adresi 145.12.131.7'dir.

NAT'ta içerideki hangi adresin dışarıya nasıl dönüştürüldüğünün listesi bir arama tablosunda (lookup table) tutulur. Böylece iç yapı dışarıya doğrudan açılmamış (expose edilmemiş) olur. Hoca NAT'ın iyi ve sıkıntılı taraflarının olduğunu, ayrıntısının ağ derslerinde görüldüğünü belirtir.

## 8. Saldırı Tespit Sistemleri (IDS)

### 8.1 Çalışma mantığı

**Intrusion detection system (IDS)**, yani izinsiz girişi algılayan sistemler, cihazları ve yazılımları izler, gelen istekleri ve paketleri inceler. Buna bağlı olarak ya kurallar çerçevesinde ya da normalden sapmaya göre alarm üretir. Alarm, daha sonra ayrıntılı analiz yapılabilmesi için **Security Information and Event Management (SIEM)** denen özel bir sisteme aktarılır.

İki yaklaşım vardır:

- **İmza tabanlı tespit (signature detection):** Virüs taramasında olduğu gibi, trafiğin içinde belirli ifadelerin bulunup bulunmadığına bakılır.
- **Anomali tabanlı tespit:** Normal davranış öğrenilir; bunun dışına çıkan, ondan farklı olan durumlara tepki verilir ve alarm üretilir. Burada yapay zekâ işin içine girer; genelde makine öğrenmesi ya da derin öğrenmeden yararlanılır.

### 8.2 Açık kaynak IDS'ler ve Snort kuralı

Günümüzde üç açık kaynak IDS öne çıkar; ücretli ürünlerin çoğu da bunların üzerine kurulur:

- **Snort** (ilk çıkan)
- **Zeek**
- **Suricata**

Hocanın okuduğu örnek Snort kuralı şöyledir: protokol ICMP, kaynak adres 192.168.1.10 ve kaynak port herhangi biri; iç ağdaki hedef adres ve hedef port herhangi biri. Bu koşul gerçekleştiğinde "ICMP Attempt Attack" mesajıyla bir uyarı üretilir, çünkü eylem (action) `alert` olarak verilmiştir. Eylem olarak `block` da yazılabilirdi.

<!-- BELİRSİZ: Snort kuralının tam metni ekranda gösterildi ama karelerde yok; kural hocanın sözlü okumasından aktarıldı. -->

> **Ek bilgi (derste anlatılmadı):** Snort kuralları genel olarak `eylem protokol kaynak_ip kaynak_port -> hedef_ip hedef_port (seçenekler)` biçimindedir; uyarı mesajı seçenekler kısmındaki `msg` alanında verilir.

## 9. Virtual Private Network (VPN) ve Sıfır Güven

### 9.1 VPN

Ağın her an her türlü saldırıya açık olduğu bir ortamda, uzaktan çalışan biri ofisine nasıl bağlanacak ya da bir kurum iki farklı konumdaki bilgisayarlarını birbirine nasıl bağlayacak? Bunun temel yöntemi **Virtual Private Network (VPN)**'dir.

"Virtual Private Networks (VPNs)" slaytı (ekrandan, 00:40:00):

- Problem: TLS kullanmayan protokoller için açık internet üzerinde güvenli iletişim nasıl sağlanır?
- VPN'ler, trafiğin şifrelendiği sahte (sanal) bir ortak ağ oluşturur.
- İki geniş tip vardır: uzaktaki bir istemcinin (ör. dizüstü bilgisayarıyla seyahat eden biri) kurum ağına bağlanması ve iki uzak ağın internet üzerinden birbirine bağlanması.

Hoca bunu kiralık hat oluşturuyormuş gibi, herkese açık internet üzerinde bir **overlay network** kurmak ve burada kriptografiden yararlanmak olarak anlatır. Uzaktan erişimde çalışan, ofis ortamına herhangi bir yerden, hareket halindeyken bile erişir. Diğer tipte iki konum birbirine güvenli biçimde bağlanır.

VPN protokolleri arasında PPTP, L2TP, IPsec ve OpenVPN vardır. Günümüzde en çok kullanılan ikisi IPsec ve OpenVPN'dir:

- **IPsec:** Internet Engineering Task Force (IETF) tarafından ortaya konmuş bir güvenlik protokolüdür; IP protokolünün kendisini kullanarak verinin güvenli taşınmasını sağlar.
- **OpenVPN:** Benzer amaçla açık kaynak olarak geliştirilmiş bir yapıdır.

Hoca örnek olarak bir Cisco VPN istemcisinin arayüzünü gösterdi. <!-- BELİRSİZ: Altyazıda istemcinin adı "NuConnect" olarak geçiyor; büyük olasılıkla Cisco AnyConnect, karelerde yok. -->

### 9.2 Sıfır güven (zero trust)

Son dönemde bulut platformları yaygınlaştıkça yeni bir yaklaşım öne çıkmıştır. İntranette de her türlü saldırı olabilir, bu yüzden intraneti de korumak için uğraşmak gerekir. Bulut ortamında ise aslında bir intranet yoktur, çünkü intranet bir servis sağlayıcının altyapısı kullanılarak sanal olarak oluşturulur.

Bu durumda intranet ile internet ayrımı tamamen ortadan kalkar ve bütün servisler olduğu gibi internet üzerinden kullanıcıya sunulur. Kavram değişir: ağı korumak yerine uygulamalar korunur. Buna **zero trust security** denir: kimseye güvenilmez. İnternet zaten güvenilmezdir, intranet de güvenilmezdir; uygulamaya her durumda internet üzerinden erişilir. Bu yüzden uygulamanın güvenliği her halükârda sağlanmak zorundadır.

> **Hocanın vurgusu:** Sıfır güven yaklaşımında önemli olan uygulamadır; ağ değil uygulama korunur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:10:41): Kullanıcı, erişmek istediği siteye çok benzeyen başka bir siteye yönlendirilip cookie'leri oraya gönderiliyorsa, cookie'lerin elden gitmemesi için cookie'ler ne olarak belirtilmelidir?

> **Cevap (derste verildi):** `Secure` olarak. Yerel JavaScript'in cookie'yi okuyup değiştirmesini engellemek için ise `HttpOnly` kullanılır.

**Soru 2** (ekrandan, 00:20:00): Mirai'yi başarılı kılan neydi?

> **Cevap (derste verildi):** Mirai yeni ya da karmaşık bir teknik kullanmaz. Başarısının nedenleri: IoT güvenlik çıtasının çok düşük olması (bilinen fabrika şifreleri, özel tedbir olmaması), saldırının basitliği sayesinde farklı türden donanımların ele geçirilebilmesi ve durumsuz taramanın önceki sürümlere göre bir ilerleme olması.

**Soru 3** (derste sözlü, 00:26:42): Client puzzle yönteminin kötü tarafı nedir?

> **Cevap (derste verildi):** Saldırgan olmayan, gerçekten trafik üreten istemciler de hesaplama yüzünden enerji kaybeder, pil ömürleri kısalır ya da hızlı trafik üretemez.

## Dersin Toparlaması

Bu derste önce ağ saldırıları tekrar edildi. Ethernet, IP, UDP ve TCP gizlilik, bütünlük ve süreklilik için hiçbir garanti vermez; on-path saldırgan her şeyi yapabilir, off-path saldırgan ARP ve BGP ile on-path hale gelebilir. Bu yüzden ağ her zaman kötü niyetli kabul edilir ve TLS kullanılır; yeni bir güvenlik protokolü yazmak yerine test edilmiş protokoller tercih edilir. DoS tarafında SYN flood ve SYN cookie, DNS, NTP ve memcached ile kuvvetlendirme, Mirai'nin basit ama etkili yapısı, Project Shield ve client puzzle hatırlatıldı. Sahte IP'nin kaynağında engellenmesi için ingress filtering anlatıldı; yöntemin etkisi küresel koordinasyon gerektirmesi ve ISP'lerin teşviksizliği yüzünden sınırlı kalmaktadır.

Savunma tarafında gereksiz servislerin kapatılması, firewall'un beşli kurallarla çalışması, stateful filtreleme ve port aralıkları, iptables, uygulama seviyesinde filtreleme ve dışarı giden trafiğin denetimi, NAT ve özel adres aralıkları, imza ve anomali tabanlı IDS'ler ile SIEM, VPN türleri ve protokolleri ve son olarak bulut çağının sıfır güven yaklaşımı ele alındı. Hoca bu dersle ağ güvenliği konusunun tamamlandığını, mobil güvenliğin ayrı bir derste işlendiği için bu derste ele alınmadığını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
