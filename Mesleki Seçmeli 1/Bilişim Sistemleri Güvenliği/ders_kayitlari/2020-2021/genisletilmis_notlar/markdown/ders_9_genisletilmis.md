# Ders 9 Genişletilmiş Notu: Ağ Güvenliğine Giriş: Katmanlı Mimari, Ethernet ve ARP, IP, TCP/UDP ve DNS

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Web Güvenliğinden Ağ Güvenliğine
- 2. İnternet, Paket, Host ve Router
- 3. Ağ Protokolleri: Sözdizimi ve Anlam
- 4. Katmanlı Mimari ve Beş Katmanlı Model
- 5. Kapsülleme ve Paket Adları
- 6. Ethernet
- 7. ARP ve Ortadaki Adam Saldırısı
- 8. IP Adresleri ve IPv4 Başlığı
- 9. IP Güvenliği: Sahte Kaynak Adres
- 10. BGP Örneği: Pakistan ve YouTube
- 11. Taşıma Katmanı ve Port Numaraları
- 12. UDP
- 13. TCP
- 14. TCP'ye Yönelik Tehditlere İlk Bakış
- 15. DNS
- Örnek Sorular

## 1. Web Güvenliğinden Ağ Güvenliğine

Önceki haftalarda web güvenliği işlenmişti: önce tehdit modeli kurulmuş, daha önce öğrenilen kavramlarla benzerlikler gösterilmiş, sonra saldırılar ve önlemler incelenmişti. Web güvenliği başlığında kalan konulardan biri oturum yönetimidir (session management). Hoca bu konuya geçmeden önce ağ güvenliğine bir giriş yapmak istediğini söyledi, çünkü web'e özgü tehditleri görmüş olsak da web güvenliğini ağ güvenliğinden tamamen ayırmak mümkün değildir.

Bu ders, her konuda olduğu gibi bir giriş dersidir: kavramlar hızlıca tanıtılır, ayrıntılar sonraki derste işlenir. Burada geçen konuların çoğu ağ teknolojileri derslerinde daha derin görülür. Bu derste ise yalnız güvenliği ilgilendiren kısımlar aktarılır; güvenlik açısından özel önemi olan yerler daha ayrıntılı anlatılır.

## 2. İnternet, Paket, Host ve Router

### 2.1 internet ve Internet

Hoca küçük harfle yazılan "internet" ile büyük harfle yazılan "Internet"in farkına dikkat çekti. İkisi de "internetworking", yani ağlar arası ağ demektir: küçük ağlar birbirine bağlanıp haberleştirilir. Bu bağlama herhangi bir ağ protokolüyle yapılıyorsa genel anlamda küçük harfli internetworking'den söz edilir. Ağlar özellikle TCP/IP protokol takımındaki yapılarla haberleşiyorsa büyük harfli Internet'ten söz edilir. Dersin geri kalanında "internet" denince TCP/IP kullanılan ağlar arası haberleşme kastedilir.

### 2.2 Best-effort teslim

Slaytta Internet, "bağlı hostlar arasında paketlerin best-effort teslimini sağlayan küresel ağ" olarak tanımlanır (ekrandan, 00:10:00). Best-effort, elinden gelenin en iyisini yapmak demektir; yani garanti yoktur:

- Paketler kaybolabilir.
- Paketler gecikebilir.
- Paketler farklı yollardan gidebilir.
- Paketler çoğullanıp birden fazla kopya hâlinde gidebilir.

Bunlar yalnız normal çalışma için değil, bir kısmı güvenlik açısından da sorunlu senaryolar doğurur.

### 2.3 Paket, host ve router

Temel haberleşme birimi pakettir. Slayttaki tanımla paket yapılandırılmış bir bayt dizisidir: ağın kullandığı üst bilgiyi taşıyan başlık (header) ve taşınacak kullanıcı verisi olan yük (payload) (ekrandan, 00:10:00). Burada "paket" terimi genel anlamda kullanılır; ayrıntısı 5. bölümde gelir.

İnternetteki her sisteme host denir, çünkü üzerinde bir uygulamaya ev sahipliği yapar. Her hostun benzersiz bir IP adresi vardır. Slayttaki şemada bir uçta 141.212.120.7 adresli bir dizüstü bilgisayar, öbür uçta Google'ın DNS sunucusu 8.8.8.8 vardır. Aradaki mavi daireler router'lardır: onlar da birer hosttur ama görevleri paketleri kaynaktan hedefe taşımaktır. Router'lar paketi alır, başlıktaki hedef adrese bakar ve paketi hedefe doğru bir atlama ileri gönderir. Bir hosttan öbürüne her geçişe atlama (hop) denir; şemadaki yeşil oklara göre bu yolda 4 hop vardır.

## 3. Ağ Protokolleri: Sözdizimi ve Anlam

Ağdaki hostların ortak bir dille anlaşabilmesi için, TCP/IP ya da başka bir protokol olsun, iki şeyin tanımlı olması gerekir (ekrandan, 00:15:00):

- **Sözdizimi (syntax):** iletişimin nasıl yapılandırıldığı; mesajların biçimi ve sırası. Başlıkta hangi ofsette hangi alan var, alan ne uzunlukta; gönderen de alan da bunu bilmelidir.
- **Anlam (semantics):** iletişimin ne anlama geldiği; mesaj gönderilince, alınınca ya da bir zamanlayıcı dolunca ne yapılacağı, hangi varsayımların yapılabileceği. Örneğin bir bitlik bir alanı gönderen 1 yaptığında alıcının paketi nasıl yorumlayacağı tanımlı olmalıdır.

Her iki tarafın üzerinde anlaştığı bu kurallar bütününe protokol denir. Slayttaki örnek başlıkta 0. bayttan başlayan 16 bitlik Source Port, 2. bayttan başlayan 16 bitlik Destination Port, 4. bayttan başlayan Length ve 6. bayttan başlayan Checksum alanları vardır; toplam 8 bayttır.

> **Ders sonrası not:** Hoca bu başlığı "IP header'ından bir parça" diye tanıttı; ekrandaki alanlar (Source Port, Destination Port, Length, Checksum, toplam 8 bayt) UDP başlığına aittir. Aynı şekil 12. bölümdeki UDP slaytında da yer alır (ekrandan, 01:00:00).

## 4. Katmanlı Mimari ve Beş Katmanlı Model

### 4.1 Neden katman?

Ağ protokolleri katmanlıdır. Hoca bunun bu derste öğrenilen görev ayrılığı (separation of duty) ve bölmelendirme (compartmentalization) ilkelerinin bir uygulaması olduğunu hatırlattı: birbiriyle ilişkili görevler gruplanır ve öbür gruplardan yalıtılır. Her katman yalnız kendi görevini ve sunması gereken hizmetleri içerir. Alttaki katman üsttekine hizmet verir ve onun nasıl çalıştığıyla ilgilenmez; üstteki de alttakinden hizmet alır ve onun iç işleyişiyle ilgilenmez. Bu yüzden katmanlar arası hizmet alışverişinin de sözdizimi ve anlamıyla tanımlanması gerekir; yalnız başlıktaki alanların değil, katmanlar arası arayüzün de bir protokolü vardır.

### 4.2 Beş katman

TCP/IP'de standart OSI referans modelindeki 7 katmandan daha az katman vardır. OSI de sonradan bu 5 katmanlı modeli standartları arasına almıştır. Slayttaki tanımlar (ekrandan, 00:20:00):

| Katman | Görevi |
|---|---|
| Application | Uygulamaların nasıl haberleştiğini tanımlar; örneğin HTTP, tarayıcının web sunucusuna nasıl istek gönderdiğini tanımlar. |
| Transport | İstemcinin belirli bir servise (ör. 80. porttaki web sunucusu) bağlantı kurmasını sağlar; güvenilir iletişim sunar. |
| Network | Paket yönlendirmeden sorumludur; yolda çok sayıda hop varken paketin son hedefe nasıl ulaşacağı. |
| Data Link | Paketin bir sonraki hop'a nasıl gideceği; fiziksel bir bağlantıyla bağlı iki düğüm arasında çerçeve aktarımı. |
| Physical | Bitlerin elektrik, ışık ya da radyo sinyaline nasıl çevrileceği. |

Hoca anlatımında şunları ekledi:

- Fiziksel katman bitlerin elektrik sinyaliyle mi, ışıkla mı, radyo sinyaliyle mi gönderileceğini ve kayıplarla nasıl başa çıkılacağını içerir.
- Veri bağlantı katmanı doğrudan bağlı iki nokta arasındaki bağlantıyı (link) ve aktarımı tanımlar.
- Ağ katmanı paketlerin birden fazla atlamayla kaynaktan hedefe gönderilmesini sağlar.
- Taşıma katmanı, ağ katmanındaki çok atlamalı yapıyı üst katmanlardan gizler; arada sanki bu iş için ayrılmış düz bir bağlantı varmış gibi gösterir. Hoca buna oturum (session) dedi. Ayrıca aynı bağlantının birden fazla amaçla kullanılmasını sağlar: bir hostta hem web sunucusu hem de uzaktan terminal bağlantısı için SSH sunucusu olabilir. Bu bir çoğullama/çözme (multiplexing/demultiplexing) görevidir.

### 4.3 Web güvenliği neden alt katmanlara bağlıdır?

Derste daha çok ağ, taşıma ve uygulama katmanları üzerinde durulur. Web güvenliği uygulama katmanındadır. Uygulama katmanı taşıma katmanından, taşıma katmanı da ağ katmanından hizmet alır. Öyleyse uygulamanın güvenliği açısından taşıma ve ağ katmanlarının sağladığı güvenlik ve içerdiği zafiyetler de önem kazanır. Ağ güvenliğini bir kenara bırakamamamızın nedeni budur.

### 4.4 Eksik iki katmanın bedeli

7 katmanlı OSI modelinde taşıma katmanının üstünde session, onun üstünde presentation katmanı, en üstte application katmanı vardır. TCP/IP'de bu iki katman yoktur ve yapmaları gereken işlerin çoğu uygulama katmanında yapılır. Hoca bunun ek bir sorun getirdiğini vurguladı: bu işler standartlaştırılamaz. Kâğıt üzerinde kurallar yazılsa da her programcı ve mühendis bunları farklı uygular; aynı işin n tane farklı gerçekleştirimi ortaya çıkar ve her birinde farklı güvenlik tehditleri bulunabilir. Yine de kabul edilen ve uygulanan yapı 5 katmanlıdır.

> **Ders sonrası not:** Hoca bir yerde "hem session layer'ın hem de application layer'ın yapması gereken işler" dedi; bağlama göre kastedilen session ve presentation katmanlarının işleridir.

### 4.5 Dar bel (narrow waist)

IP bu yapının tam merkezindedir. Hoca bunu bir bele benzetti: üstte çok sayıda uygulama vardır ve bunlar daralarak IP'ye gelir; altta da çok sayıda haberleşme biçimi vardır ve bunlar IP'den aşağı genişler. Alt tarafta bağlantı ve fiziksel katman örnekleri olarak hücresel haberleşme, Wi-Fi ve Ethernet; ortam olarak radyo (RF), bakır ve fiber sayıldı. IP'nin üstünde taşıma katmanı vardır: TCP kullanan SSH, FTP, SMTP, NNTP, HTTP gibi uygulamalar ve UDP kullanan DNS. UDP'nin biraz değiştirilmiş bir biçimi olan gerçek zamanlı akış protokolleri de video yayınında kullanılır (YouTube, Netflix gibi içerik sağlayıcılar). Ama göbekte ağ katmanı, yani IP vardır.

## 5. Kapsülleme ve Paket Adları

### 5.1 Matruşka gibi iç içe paketler

Katmanlı yapıda alt katman üst katmana hizmet verdiği için paketler iç içe geçer; hoca bunu Rus matruşka bebeklerine benzetti. Slayttaki tanım şöyledir (ekrandan, 00:25:00): N1 protokolü alt katmandaki N2 protokolünün hizmetini kullanabilir; N1'in P1 paketi, N2'nin P2 paketinin içine kapsüllenir; P2'nin yükü P1'dir; P2'nin kontrol bilgisi P1'inkinden türetilir.

Şekildeki örnek:

```text
P2 = [ IP Header | Payload = P1 ]
P1 = [ TCP Header | HTTP Request ]
```

Uygulamadan gelen HTTP isteği taşıma katmanında TCP başlığıyla sarılır. Bu, ağ katmanına (IP'ye) verilir ve önüne bir IP başlığı eklenir. Aynı mantıkla veri bağlantı katmanından çıkarken, örneğin Ethernet kullanılıyorsa, bir Ethernet başlığı eklenir. Böylece bir katmana paket geldiğinde başlığına bakılarak ne yapılması gerektiğine hemen karar verilir.

### 5.2 Mesaj, segment, paket, frame

Standart ağ terminolojisinde her katmandaki birimin ayrı bir adı vardır:

- **Mesaj:** uygulamanın karşı taraftaki uygulamaya aktaracağı veri.
- **Segment:** mesajın taşıma katmanında işlenip ağ katmanına verilen parçaları.
- **Paket:** segmentin ağ katmanında işlenip veri bağlantı katmanına verilen parçaları.
- **Frame (çerçeve):** veri bağlantı katmanından fiziksel katmana geçip elektrik, ışık ya da radyo sinyaliyle aktarılacak hâli.

TCP/IP literatüründe bunların hepsine genel olarak "paket" denir. Paketin gerçekte segment mi, mesaj mı, frame mi olduğu, hangi katmanlar arası haberleşmenin konuşulduğu bağlamından anlaşılır. Pek çok dokümantasyonda yalnız "paket" görülmesinin nedeni budur.

## 6. Ethernet

### 6.1 Ethernet Type II çerçevesi

Yerel ağda da, bir şehir ya da kampüs ölçeğindeki metro ağda da en çok kullanılan veri bağlantı katmanı protokolü ve buna bağlı fiziksel aktarım biçimi Ethernet'tir. Slaytta "en yaygın bağlantı katmanı protokolü; yerel hostlara paket göndermeyi sağlar" denir (ekrandan, 00:30:00). Günümüzde standartlarda Ethernet Type II olarak belirlenen çerçeve yapısı kullanılır:

| Alan | Örnek değer (slayttan) | Boyut |
|---|---|---|
| Destination MAC Address | 80 00 20 7A 3F 3E | 6 bayt |
| Source MAC Address | 80 00 20 20 3A AE | 6 bayt |
| EtherType | 08 00 | 2 bayt |
| Data (Payload: IP, ARP vb.) | | 46-1500 bayt |
| CRC Checksum | 00 20 20 3A | 4 bayt |

İlk üç alan 14 baytlık MAC başlığını oluşturur. EtherType, yükte hangi üçüncü katman protokolünün taşındığını gösteren 2 baytlık bir göstergedir; değerleri standartlarla belirlenmiştir:

- 0x0800: IPv4
- 0x0806: ARP
- 0x86DD: IPv6

En sondaki 4 baytlık CRC, çerçevenin karşı tarafa bitleri değişmeden, bütünlüğü bozulmadan gittiğini kontrol etmeyi sağlayan matematiksel bir yapıdır; hoca bunu çerçevenin bir özetinin çıkarılmasına benzetti. Slayttaki öbür bilgiler: ikinci katmanda paketlere frame denir; MAC adresleri 6 bayttır ve evrensel olarak benzersizdir.

### 6.2 En küçük ve en büyük çerçeve

Hoca çerçeve boyunu şöyle hesapladı (önce yanlışlıkla 28 dedi, sonra 18 diye düzeltti):

- Başlık ve CRC: $14 + 4 = 18$ bayt.
- En küçük çerçeve: en küçük veri 46 bayt olduğundan $18 + 46 = 64$ bayt.
- En büyük çerçeve: en büyük veri 1500 bayt olduğundan $1500 + 18 = 1518$ bayt.

Yani Ethernet Type II kullanılıyorsa en az 64, en çok 1518 baytlık çerçeve gönderilebilir; slayttaki "64 to 1518 bytes" ifadesi de bunu gösterir.

### 6.3 MAC adreslerinin benzersizliği

MAC adresleri bütün dünya açısından benzersiz olmalıdır; dünyada milyarlarca MAC adresi varsa bunların hiçbir ikisi eşit olmamalıdır. Yerel ağdan dışarı çıkıldığında arada router'lar olduğu için MAC adresinin geçerliliği o bölgeyle sınırlı kalır; yine de aynı yerel ağda aynı MAC adresinden iki tane olmamalıdır.

### 6.4 Yayın Ethernet'i ve sorunları

Ethernet aslında yayın (broadcast) mantığı üzerine kurulmuştu. Televizyon ya da uydu anteni kablosu gibi kalın bir koaksiyel kablo vardır; bütün hostlar buna bağlıdır ve birinin gönderdiğini herkes duyar. Çerçeveyi yalnız MAC adresi uyan alır; öbürleri çerçeve kendilerine ulaşmış olsa da onu atar, almamış gibi davranır.

Hoca bunu herkesin aynı ortamda, örneğin bu çevrimiçi derste, birbirini dinlemeden aynı anda konuşmaya kalkmasına benzetti. Bu yöntemin iki büyük sorunu vardır:

- **Performans:** büyük bir gürültü oluşur, kimse kimseyi anlamaz, sürekli tekrar gerekir; birim zamanda aktarılan veri düşer.
- **Mahremiyet:** böyle bir ortamda ikili özel konuşmalar herkes tarafından duyulabilir, çok rahat dinlenebilir.

Bu sorunlar yüzünden yayın Ethernet'i günümüzde neredeyse hiç kullanılmaz.

### 6.5 Anahtarlanmış Ethernet

Onun yerine anahtarlanmış (switched) Ethernet kullanılır. Ortada anahtarlama yapan bir cihaz (switch) vardır ve her hostun bağlantısı için ayrı bir fiziksel port bulunur; boydan boya giden tek bir kablo yoktur. Mantıksal olarak bakıldığında yapı, çoğullayıcılar (multiplexer) ve aradaki bellek ve arabelleklerden (buffer) oluşur.

Switch akıllı bir cihazdır: hangi portunda hangi MAC adresinin olduğunu gelip giden çerçevelerden öğrenir. Yeni bir çerçeve gelince hedef adresine bakar ve çerçeveyi yalnız o hostu gördüğü porta iletir. Bazen yayın gerekir; bunun için bütün bitleri 1 olan özel bir MAC adresi kullanılır ve çerçeve bütün portlara gönderilir. Bunun dışında haberleşme yalnız iki port arasında olur; aynı cihaz üzerinden aynı anda n tane haberleşme geçse de bunlar birbirinden yalıtılmıştır.

Switch daha önce hiç haberleşmediği bir MAC adresine çerçeve gelirse onu bütün portlara göndermek zorundadır; yalnız bir porttaki host cevap verir ve switch bu MAC adresinin o portta olduğunu öğrenir. Bu yapı daha fazla kablo, arabelleği ve işlemcisi olan daha akıllı bir cihaz gerektirir; ama performansı daha yüksektir ve daha iyi mahremiyet sunar. Hoca bunun tek başına yeterli olmadığını, üzerine başka önlemler de alınması gerektiğini ekledi.

### 6.6 ifconfig örneği

Slaytta Linux'ta `ifconfig` komutunun çıktısı gösterildi (ekrandan, 00:35:00; Unix'te de benzer bir çıktı alınır). Kullanıcı ve makine adı dışındaki satırlar:

```text
ens160: flags=4163<UP,BROADCAST,RUNNING,MULTICAST>  mtu 1500
        inet 10.216.2.64  netmask 255.255.192.0  broadcast 10.216.63.255
        inet6 fe80::250:56ff:fe86:b203  prefixlen 64  scopeid 0x20<link>
        ether 00:50:56:86:b2:03  txqueuelen 1000  (Ethernet)
        RX packets 1404151714  bytes 1784388363701 (1.7 TB)
        RX errors 0  dropped 73  overruns 0  frame 0
        TX packets 1155689210  bytes 6010503085464 (6.0 TB)
        TX errors 0  dropped 0 overruns 0  carrier 0  collisions 0
```

Hocanın okuması:

- `ens160` bir Ethernet bağlantısıdır.
- `mtu 1500` (Maximum Transmission Unit), az önce görülen 46-1500 baytlık veri sınırının üst ucudur.
- IPv4 ve IPv6 adresleri ve alt satırda 48 bitlik Ethernet (MAC) adresi vardır.
- Gönderim için 1000 çerçevelik bir kuyruk vardır.
- Yaklaşık 1,4 milyar paket alınmış (1,7 TB), yaklaşık 1,16 milyar paket gönderilmiştir (6,0 TB). Geçersiz sayılıp atılan (dropped) paket sayısı 73'tür.

Ethernet özellikle yerel ağda çok güvenilirdir; neredeyse hiç paket kaybı olmaz. Ama metro ya da geniş alan Ethernet uygulamalarında ve kablosuz ortamlarda durum değişir.

Hoca alınan ve gönderilen arasındaki asimetriye de dikkat çekti: gönderilen bayt miktarı alınandan yaklaşık 3-4 kat fazladır ($6{,}0 / 1{,}7 \approx 3{,}4$). Bunu, alınan paketlerin büyük çoğunluğunun onay (acknowledgement) paketleri olmasıyla açıkladı; onayın ne olduğu TCP bölümünde görülür.

### 6.7 İki problem: MAC adresini bulmak ve yönlendirme

Hem yerel ağ hem de router'lar arası atlamalar açısından iki problem vardır:

- **Yerelde:** Bir hosta IP üzerinden erişmek isteriz, ama paketi yerel ağda IP adresiyle değil MAC adresiyle göndermemiz gerekir. IP adresini bildiğimiz hostun MAC adresini öğrenmemiz lazımdır.
- **İnternette:** Router'lar paketi gitmesi gereken yöne gönderir; buna neye göre ve nasıl karar verecekleri çözülmelidir. Bunun için yönlendirme (routing) protokolleri ve algoritmaları çalışır.

Yereldeki problemin çözümü ARP'dir.

## 7. ARP ve Ortadaki Adam Saldırısı

### 7.1 ARP nasıl çalışır?

ARP (Address Resolution Protocol) basittir. IP adresi bilinen ama MAC adresi bilinmeyen bir host için yayın yapılır: "IP adresi şu olan host bana cevap versin." Yayın, bütün hostların alacağı biçimde, yani hedef MAC adresi bütün bitleri 1 olan yayın adresine ayarlanarak yapılır. Buna yalnız ilgili IP adresine sahip olan host cevap verir; olması gereken budur ve ARP'nin çalışma mantığı bundan ibarettir.

ARP paketi de Ethernet Type II çerçevesinin içine yerleştirilir: hedef adres, kaynak adres, tür alanında ARP değeri, ardından ARP isteği (request) ya da cevabı (reply). ARP paketi kısa olduğu için en küçük çerçeve boyunu tamamlamak üzere araya değeri 0 olan dolgu (padding) baytları konur.

> **Ders sonrası not:** Altyazıda ARP'nin tür değeri "8060" olarak geçiyor; doğrusu slayttaki gibi 0x0806'dır (ekrandan, 00:30:00). Bu büyük olasılıkla konuşma ya da altyazı kaynaklı bir sürçmedir.

### 7.2 ARP'nin zafiyeti

Hoca ayrıntısına sonraki derste girileceğini söyleyerek bir fikir verdi. Ağ büyükse yayının yayılması da, normal bir çerçevenin hedefine gitmesi de zaman alır. Tek bir merkezi switch bütün bağlantıları kaldıramadığı için switch'ler ağaç yapısında seviyelendirilir; üst seviyeden alta inerken zaman kaybedilir. Bu yüzden ağın merkezine yakın bir hostun yayını alması ile uçtaki bir hostun alması arasında zaman farkı vardır.

Ağın ortasında bir yere yerleşmiş kötü niyetli bir saldırgan yayını erkenden görür. Sorgulanan IP adresi kendisinin olmadığı hâlde, sanki kendisininmiş gibi kendi MAC adresiyle cevap verir. Daha uzaktaki gerçek host yayını alınca doğru ve geçerli cevabı gönderir, ama sorgulayan çoktan cevap aldığı için bu ikinci cevabı yok sayar. Böylece saldırgan araya yerleşmiş olur.

Artık A'dan B'ye doğrudan haberleşme yerine E (evil, saldırgan) üzerinden haberleşme olur. A, B'ye gönderdiğini sanırken E alır; E onu kopyalayabilir, değiştirebilir, belki hiç göndermemeye karar verebilir, ya da bir şekilde B'ye iletir. Buna ortadaki adam saldırısı (man in the middle, MitM) denir ve ARP'nin en önemli sorunlarından biridir.

Slayttaki özet (ekrandan, 00:40:00):

- Yerel ağdaki her host ARP isteği ve cevabı gönderebilir: her host yerel ağdaki başka bir host olduğunu iddia edebilir. Buna ARP spoofing denir.
- Bu, herhangi bir X hostunun başka iki host A ve B arasındaki IP trafiğini kendi üzerinden geçirmesini sağlar (MitM):
  - $N_A$ adresinin saldırganın MAC adresi $M_X$'te olduğunu iddia et.
  - $N_B$ adresinin de $M_X$'te olduğunu iddia et.
  - $N_A$'ya gelen trafiği $M_A$'ya, $N_B$'ye geleni $M_B$'ye yeniden gönder.

## 8. IP Adresleri ve IPv4 Başlığı

### 8.1 IPv4 ve IPv6 adresleri

İnternet tarafında IPv4 adresleri 32 bit, IPv6 adresleri 128 bittir. IPv4 adresi bayt bayt yazılır ve baytlar noktayla ayrılır. IPv6 adresi çift bayt (16 bitlik word) gruplar hâlinde yazılır ve gruplar iki nokta üst üsteyle ayrılır. IPv6 adreslerini yazmak ve söylemek her anlamda daha zordur.

Bu yüzden IPv6 adresleri kısaltılır: art arda gelen sıfır grupları yan yana iki tane iki nokta üst üste (`::`) ile gösterilir. Ancak bu yalnız bir kez yapılabilir. Örneğin toplam beş sıfır grubunu kısaltmak için `::` iki farklı yerde kullanılsaydı, sıfırların 2+3 mü, 3+2 mi, 1+4 mü bölündüğü bilinemezdi.

Derste gösterilen örnek adreste `::`, açıldığında B grubu ile 53 grubu arasındaki üç sıfır grubunun yerini tutar.

<!-- BELİRSİZ: Örnek IPv6 adresi altyazıda "26, 20, 0, E, 0, 0 B :: 53" diye okunuyor; büyük olasılıkla 2620:0:e00:b::53. İlgili slayt karelerde yok. -->

### 8.2 IPv4 başlığı

Slaytta IPv4 başlığı gösterildi (ekrandan, 00:45:00). Slayttaki iki ifade: başlık router'lara ve hostlara paketle ne yapacaklarını söyler; bütün değerleri gönderen host doldurur.

| Bayt ofseti | Alanlar |
|---|---|
| 0 | Version (4 bit), IHL (4 bit), Type of Service (8 bit), Total Length (16 bit) |
| 4 | Identification (16 bit), IP Flags (x, D, M), Fragment Offset |
| 8 | Time To Live (8 bit), Protocol (8 bit), Header Checksum (16 bit) |
| 12 | Source Address (32 bit) |
| 16 | Destination Address (32 bit) |
| 20 | IP Option (değişken uzunlukta, isteğe bağlı, yaygın değil) |

Hocanın alan alan anlatımı:

- **Version:** IP sürümü (IPv4 için 4).
- **IHL (Header Length):** IP başlığının uzunluğu.
- **Type of Service:** tamamen hizmet kalitesiyle (quality of service) ilgili alan.
- **Total Length:** toplam uzunluk.
- **Identification ve Fragment Offset:** Paketler parçalara bölünüp gönderilebilir. Taşıma katmanından gelen bir segment tek pakete sığmazsa birden fazla paket oluşturulur. Bu paketlerin hepsinin Identification değeri aynı, Fragment Offset değerleri farklı olmalıdır.
- **TTL (Time To Live):** Best-effort, paket tabanlı bir ağda bir paket ağda sonsuza kadar dolaşabilir; hoca bunun şaka değil gerçek olduğunu söyledi. Bu yüzden paketin ağdaki ömrü sınırlanır. En kolay yol hop sayısıdır: 8 bitlik alan örneğin 255 ile başlatılır, her hop'ta bir azalır; sıfıra indiğinde paket hedefe ulaşmamışsa ağdan atılır.
- **Protocol:** Yükte hangi protokolün taşındığını gösterir. 8 bit olduğu için 256 farklı protokol değeri olabilir.
- **Header Checksum:** IP best-effort'tur ve yalnız teslimatla ilgilenir; bu yüzden checksum yalnız başlığı kapsar, uygulamanın gönderdiği yükü kapsamaz.
- **Source Address ve Destination Address:** 32'şer bit.
- **IP Options:** yönlendirme, güvenlik ve izleme (trace) ile ilgili seçenekler tanımlıdır. Yönlendirme seçenekleri çok az, güvenlik seçenekleri neredeyse hiç kullanılmaz; tanımlandığı biçimde kullanılmak yerine başka çözümler üretilmiştir.

> **Ders sonrası not:** Hoca Protocol alanı için "IP, UDP, TCP, ARP taşıyabilir" dedi. ARP IP içinde taşınmaz; Ethernet çerçevesinde EtherType 0x0806 ile doğrudan taşınır (6.1 bölümündeki tablo). IP'nin Protocol alanı TCP, UDP gibi IP üstündeki protokolleri gösterir.

### 8.3 IHL ve ilk bayt

Standart IP başlığı, seçenekler olmadan, 20 bayttır. IHL alanı 4 bittir ve her birim 4 bayta (32 bit) karşılık gelir:

- IHL = 1 ise 4 bayt,
- IHL = 5 ise $5 \times 4 = 20$ bayt,
- IHL = 8 ise $8 \times 4 = 32$ bayt.

Öyleyse standart uzunluktaki bir IPv4 başlığında Version alanında 4, IHL alanında 5 görmek normaldir. Bir ağ protokol çözümleyicisiyle bakıldığında ilk bayt onaltılık olarak 0x45 çıkar.

## 9. IP Güvenliği: Sahte Kaynak Adres

### 9.1 Yönlendirme yalnız hedef adrese göre yapılır

Baştaki soruya, yani internette paketin neye göre yönlendirildiğine dönülürse: yönlendirme algoritmalarının ayrıntısı bu dersin konusu değildir, ama hepsi hedef adrese göre çalışır, kesinlikle kaynak adrese göre çalışmaz. Router kendisine gelen IP paketinin kaynak adresini kontrol etmez, bir onay mekanizmasından geçirmez; yalnız hedef adrese bakıp paketi nereye göndereceğine karar verir.

Kaynak ve hedef adresi gönderen yerleştirir. Normalde kaynak adres gönderenin adresi olmalıdır; ama ikinci, üçüncü, dördüncü hop'taki bir router'ın bu adresin gerçekten paketi yola çıkaran hostun adresi olup olmadığını anlamasının yolu yoktur. Protokol böyle tasarlanmamıştır. Kaynak adres yalnız hedef için önemlidir: hedef, cevabı nereye göndereceğini oradan öğrenir. Checksum alanını da gönderen kurar.

### 9.2 Sıradan kullanıcı da paket üretebilir

Sorun şudur: IP paketinin yapısı bellidir, bütün alanların açık ve net tanımı vardır; Ethernet çerçevesinin yapısı da bellidir. Biri, elinde hiçbir hazır araç olmasa bile, biraz uğraşarak C'de ilgili struct'ları oluşturup arka arkaya getirebilir: IP başlığı + yükten bir paket kurar, önüne ve arkasına Ethernet başlığını ve CRC'yi koyar, sonra bunu olduğu gibi Ethernet kartına verir.

Normal bir kullanıcının, hiçbir yetkiye ihtiyaç duymadan Ethernet kartına okuma-yazma erişimi vardır, çünkü herhangi bir uygulamayla ağa erişir; ağ kartına erişim yalnız özel yetkili sistem kullanıcılarına ayrılmış değildir. Yani sistemde hiçbir yetkisi olmayan sıradan bir kullanıcı bile ağa istediği paketi çıkarabilir.

Üstelik Libnet gibi işi çok kolaylaştıran bir kütüphane vardır: Ethernet çerçevesinden içindeki IP yapısına, istenirse TCP yapısına kadar paketi en ince ayrıntısıyla biçimlendirmeyi sağlar. Kütüphane olmasa da yapılabilirdi, ama varlığı işi çok kolaylaştırır. Böylece kendi bilgisayarının IP adresinden bağımsız olarak, herhangi bir adresten gönderilmiş gibi görünen IP paketleri üretilebilir. Hoca bunu çok ciddi bir güvenlik açığı olarak niteledi.

Slayttaki özet (ekrandan, 00:50:00):

- İstemcinin doğru kaynak IP'yi yazacağına güvenilir.
  - Alt seviye ağ soketleriyle bunu aşmak kolaydır.
  - Libnet: keyfî IP başlıklarıyla ham paket biçimlendirmeye yarayan bir kütüphanedir.
- Kendi makinesine sahip olan herkes keyfî kaynak IP'li paket gönderebilir:
  - Servis engelleme (Denial of Service) saldırıları,
  - Anonim bulaşma (tek paket yetiyorsa).

### 9.3 Sonuçları

Bu ne işe yarar? Servis engelleme saldırılarına. Tek bir IP'niz olduğunu düşünürken, kendi bilgisayarınızdan milyon farklı IP'den geliyormuş gibi paket çıkarabilirsiniz. Tek bir paketle bir sisteme bulaşmak mümkünse bu anonim olarak yapılabilir; birden fazla paket gerekiyorsa iş daha zordur. Önceki derslerde görülen, bilgisayarın ele geçirilmesi durumu bunu daha da kötüleştirir: sizin bilgisayarınızdan, siz göndermediğiniz hâlde, başka hostlara kötü niyetli trafik üretilebilir.

### 9.4 IP'nin yaptığı ve yapmadığı

IP'nin yaptıkları:

- Hedef IP adresine göre yönlendirme (routing),
- Parçalama ve yeniden birleştirme (fragmentation, reassembly),
- TTL'e göre hata bildirimi: paketin TTL'i sıfıra ulaşınca bildirim.

Bunun dışında hiçbir şey yapmaz:

- Paketlerin sırasıyla ilgilenmez.
- Kaybolan paketin yeniden gönderilmesiyle ilgilenmez.
- Başlık dışında checksum yapmaz.
- Paketi alan host, gönderene herhangi bir onay mesajı göndermez; bağlantı diye bir şey yoktur.
- Güvenlikle ilgili bir şey yoktur.

Hoca işin komik tarafının, IP seçeneklerinde güvenlikle ilgili seçenekler olmasına rağmen bunların hiçbir zaman gerçekleştirilmemiş olması olduğunu söyledi; ayrıntılarıyla hiç çalışılmamış, havada kalmışlardır. Bunun yerine IPsec (Secure IP) protokolü oluşturulmuştur. Ama her şey IPsec ile gitmez, pek çok şey düz IP ile gider. IP yalnız paket alıp paket verir diye düşünülebilir.

## 10. BGP Örneği: Pakistan ve YouTube

Hoca nelerin ters gidebileceğini gösteren çarpıcı bir örnek anlattı (ekrandan, 00:55:00). Slayttaki bilgiler:

- 24 Şubat 2008'de Pakistan Telekom (AS 17557), YouTube'a (AS 36561) atanmış ağın küçük bir parçasını duyurmaya (advertise) başladı.
- PCCW (AS 3491), Pakistan Telekom'un 208.65.153.0/24 için yaptığı duyuruyu doğrulamadı.
- YouTube erişilemez oldu.

Hocanın anlatımı: Pakistan Telekom, ülkedeki kullanıcıların YouTube'a erişmesini engellemek istedi. Bunun için YouTube sunucularına giden yönlendirmeyi Pakistan'daki bir sunucuya çevirmeyi ve kullanıcılara "buraya erişiminiz yoktur" gibi bir sayfa göstermeyi planladı. Ülkeler arası IP ağı sınır geçidi (border gateway) protokolleri üzerinden, en üst seviye yönlendirme olarak düşünülebilecek BGP ile işler. Pakistan bu yönlendirmeyi BGP router'ı üzerinden yayınladı.

Dünya çapında hizmet veren uluslararası servis sağlayıcılardan PCCW'nin (hocanın deyişiyle Hong Kong, Tayvan bölgesinde çalışan bir sağlayıcı) BGP router'larına bu duyuru gelince, o günkü BGP'de böyle bir kontrol mekanizması olmadığı için duyuru kabul edildi ve öbürlerine aktarıldı. Bir anda bütün dünyada yayıldı. Hocanın açıklamasına göre sorun, Pakistan'ın duyuruyu yaparken IP adresiyle birlikte kullanılan maske bilgisini yanlış girmesiydi: duyuru yalnız Pakistan'ı değil bütün dünyayı etkiledi. Bütün dünyadaki BGP router'ları YouTube sunucularını Pakistan'daki o alakasız sunucuda sandı; YouTube adres olarak vardı ama fiilen tamamen erişilemezdi.

Hoca bunun bir kullanıcı hatası olarak da değerlendirilebileceğini, ama protokolün kendisinde böyle bir kullanıcı hatasına karşı bile bir önlem olmadığını vurguladı. Sonrasında BGP'de bu tür hataları önlemek için güncellemeler yapılmış, protokol daha dayanıklı hâle getirilmiştir.

> **Ek bilgi (derste anlatılmadı):** Router'lar bir hedef için birden fazla eşleşen yol varsa en uzun önek eşleşmesini (longest prefix match), yani en dar ve en özel öneki seçer. Slayttaki 208.65.153.0/24 duyurusu YouTube'un kendi duyurduğu daha geniş bloktan daha özel olduğu için, büyük olasılıkla dünya genelindeki router'lar bu yolu tercih etti; olayın küresel etki yaratmasının teknik nedeni budur.

## 11. Taşıma Katmanı ve Port Numaraları

### 11.1 Katmanların görev özeti

Bağlantı ve fiziksel katman bir sonraki hop'a gitmekle, ağ katmanı birden fazla hop atlayarak hedefe gitmekle ilgilenir. Üstte taşıma katmanı vardır. Taşıma katmanı hem hangi servise erişileceğini belirler hem de bayt tabanlı bir erişim sağlar: gönderen alıcıya bir bayt gönderebilir, alıcı gönderenden bir bayt alabilir; arkada 20 hop mu 5 hop mu atlandığı fark etmez. İstenirse 100 ya da 1000 bayt birden alınabilir. Yani yerel diskteki bir dosyayı bayt bayt okuyup blok blok yazar gibi, aynı şey ağ üzerinden yapılabilir. En üstte uygulamalar vardır.

### 11.2 Port numaraları

TCP'nin (UDP için de aynı şey geçerli) hangi uygulamayla konuşulacağını belirleyebilmesi için ek bir tanımlayıcıya ihtiyaç vardır. Hoca bunu çoğullayıcı (multiplexer) entegrelerine benzetti: 8'den 1'e bir çoğullayıcıda seçim için 3 bitlik seçme hatları kodlanır. Burada bu seçim port numarasıyla yapılır: ilgili hosttaki işletim sisteminde hangi uygulamayla konuşulacağını gösterir. Port numarası, bir bakıma uygulamanın ağ tarafındaki process ID'si gibidir.

Çok bilinen ve çok kullanılan portlar:

| Port | Servis |
|---|---|
| 80 | HTTP |
| 443 | HTTPS |
| 25 | SMTP |
| 67 | DHCP (Dynamic Host Configuration Protocol) |
| 22 | SSH (Secure Shell) |
| 23 | Telnet |

Bu portları bilmek gerekir; çünkü bir servisin portu duyurulmazsa ya da bilinen bir port kullanılmazsa o servise erişilemez. Host'a ağ katmanında erişilir, ama taşıma katmanında servise erişilemez.

## 12. UDP

Alınıp verilen paketler arasında bir akış, bütünlük ve süreklilik istenmiyorsa, her paketin bağımsız olması isteniyorsa (bazı uygulamalar için bu çok işe yarar) UDP (User Datagram Protocol) kullanılır. UDP istek-cevap (request-response) yapısındadır: her alınıp verilen veri tek bir pakette sınırlıdır, ikinci bir paket yoktur. UDP de arkada IP ile gönderilir.

Slaytta UDP, aslında IP'nin etrafına sarılmış bir taşıma katmanı protokolü olarak tanımlanır; uygulamaya göre trafiği ayırmak için port ekler (ekrandan, 01:00:00). Başlık 8 bayttır:

| Bayt ofseti | Alanlar |
|---|---|
| 0 | Source Port (16 bit), Destination Port (16 bit) |
| 4 | Length (16 bit), Checksum (16 bit) |

Slayttaki ek notlar: Checksum, bütün UDP segmentini ve IP başlığının parçalarından oluşan sözde başlığı (pseudo header) kapsar; tam tanım RFC 768'dedir. Length 16 bit olduğu için en çok $2^{16} - 1 = 65535$ olabilir.

UDP'nin hızından ve yalınlığından yararlanmak ama aynı zamanda paket kaybını fark etmek isteyen bir uygulama, bunu kendi içine koymak zorundadır. Hoca gerçek zamanlı akış protokolünü buna örnek verdi: ekranda gösterilecek videonun ya da çalınacak sesin yayınında UDP kullanılırken eşzamanlama ve paket kaybının çözümü için uygulama içinde sıra numarası (sequence number) ve zaman damgası (timestamp) kullanılır. Ama bunu taşıma katmanı değil uygulama yapar; her uygulamanın bu tür işleri kendisi yapmasının sakıncaları daha önce (4.4) konuşulmuştu.

> **Ek bilgi (derste anlatılmadı):** UDP üzerinde sıra numarası ve zaman damgası taşıyan protokol RTP'dir (Real-time Transport Protocol); RTSP (Real Time Streaming Protocol) ise akışın oynat/duraklat gibi denetimi için kullanılır. Derste geçen "real time streaming protocol" ifadesiyle büyük olasılıkla bu protokol ailesi kastedilmiştir.

## 13. TCP

### 13.1 Bağlantı tabanlı, güvenilir akış

Bazı uygulamalar doğal olarak güvenilirlik ister. Örneğin dosya aktarımında uzaktaki dosya hangi durumdaysa yerele de aynı durumda gelmelidir; 100 bayt, hatta 1 bit eksik olsa bile sorun vardır. Bunun için öbür taşıma katmanı protokolü TCP (Transmission Control Protocol) kullanılır.

TCP'de bağlantı (connection) mantığı vardır. Hoca bunu telefon görüşmesine benzetti: numara çevrilir, karşı tarafta telefon çalar, açılır, konuşulur, sonra görüşme bitirilir. Aynı şekilde iki hosttaki iki uygulama haberleşmeye başlamadan önce bağlantı kurar ve haberleşme bitince bağlantıyı sonlandırır. Bununla birlikte güvenilir ve sıralı bir akış oluşur: veriler çıktıkları sırayla ve eksiksiz karşıya gider.

TCP ayrıca tıkanıklığa (congestion) göre kendini ayarlar. Hoca bunu trafikte bazen tıkanıp bazen hızlanmaya benzetti; paket kaybını en aza indiren ve hızla telafi eden mekanizmalar vardır. Bu kısım tamamen ağ teknolojileriyle ilgili olduğu için derste incelenmedi. Özetle IP paketlerinin kaybolması, sırasının bozulması, çoğullanması ve gecikmeli varması sorunlarının hepsine TCP bir çözüm sağlar; bunun bedeli performanstır.

Bunun için TCP:

- Neyin gelip neyin gelmediğini kontrol edebilmek için sıra numarası kullanmalıdır.
- Onay vermelidir: "5 numarayı aldım, 6'yı bekliyorum; 6'yı aldım, 7'yi bekliyorum" gibi.

Çift yönlü haberleşme, birbirine ters yönde iki tek yönlü haberleşmeyle gerçekleşir; hoca bunun neredeyse bütün ağ protokollerinde standart kural olduğunu söyledi.

### 13.2 TCP başlığı

Slayttaki TCP başlığı (ekrandan, 01:05:00). Standart TCP başlığı da standart IPv4 başlığı gibi 20 bayttır.

| Bayt ofseti | Alanlar |
|---|---|
| 0 | Source Port (16 bit), Destination Port (16 bit) |
| 4 | Sequence Number (32 bit) |
| 8 | Acknowledgment Number (32 bit) |
| 12 | Offset, Reserved, TCP Flags (C E U A P R S F), Window (16 bit) |
| 16 | Checksum (16 bit), Urgent Pointer (16 bit) |
| 20 | TCP Options (değişken uzunlukta, isteğe bağlı) |

- **Window:** 16 bitlik bir değerdir. O anda cevap ya da onay almadan arka arkaya ne kadar veri gönderilebileceğini, dolayısıyla gelen bir onayın kaç segmenti birden onaylayacağını gösterir.
- **Checksum:** yine bir checksum alanı vardır.
- **Urgent Pointer:** Aynı yükün içinde birbiriyle ilişkili ama farklı veriler bir araya geldiyse ve bunlardan biri öbürlerinden önce işlenmeliyse bunu gösterir. Hocanın örneği: ekranda uzun bir listeleme kayarken durdurmak için Ctrl+C'ye basılır. Ctrl+C, listeleme bittikten sonra karşıya giderse hiçbir işe yaramaz; amaç onu yarıda kesmektir. Bu yüzden Ctrl+C'nin öbür verilerden önce gönderilebilmesi gerekir; urgent pointer'ın amacı budur.

### 13.3 Onay mekanizması: adım adım örnek

Kural bütün ağ protokollerinde aynıdır: alıcı beklediği bir sonraki sıra numarasını gönderir. TCP'de sıra numaraları bayt cinsindendir.

**Durum 1:**

- Gönderen 3 bayt gönderir: 401, 402, 403.
- Alıcı bunları doğru aldıysa 404'ü bekler ve ACK 404 ile cevap verir.

**Durum 2 (ikisi de ulaşır):**

- Gönderen iki segmenti ayrı ayrı gönderir: 404'ten başlayan 4 baytlık (404-407) ve 408'den başlayan 3 baytlık (408-410).
- İkisi de düzgün ulaşırsa alıcı 411'i bekler ve ACK 411 döner.

**Durum 3 (ilk segment kaybolur):**

- 408-410 ulaşır, ama 404'ten başlayan 4 baytlık segment kaybolur.
- Alıcı ACK 404 döner: "404'ten itibaren bekliyorum."
- Gönderen 404'ten itibaren 4 bayt yolladığını bilir ve onu yeniden gönderir.
- Bu segment gelip yerine oturur. Alıcının elinde 408, 409, 410 zaten olduğu için onları yeniden istemesine gerek yoktur; ACK 411 döner.

Hoca bu durumda yalnız kaybolan kısmın yeniden istendiğini, bunun go-back-N ve seçici yeniden gönderim (selective repeat) yaklaşımlarından selective repeat'e karşılık geldiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Klasik TCP onayları birikimlidir (cumulative): ACK numarası "bu numaraya kadar her şeyi aldım" anlamına gelir ve hangi kısımların ayrıca alındığını söylemez. Alıcının yalnız eksik aralığı bildirmesi için SACK (Selective Acknowledgment) seçeneği tanımlanmıştır.

### 13.4 Bağlantı kurma: üçlü el sıkışma

TCP konuşulacaksa başlangıçta mutlaka bir bağlantı kurulmalıdır. Bağlantı üç mesajla kurulur ve her zaman istemci başlatır:

1. İstemci sunucuya "eşzamanlanalım" isteğini (SYN) ve kendi sıra numarasını gönderir: seq = 100.
2. Sunucu kabul ederse, 100'ü aldığı için 101'i beklediğini söyler: ack = 101. Kendi sıra numarasını da gönderir: seq = 200 (SYN-ACK).
3. İstemci 200'ü ve 101'i görür: sunucuya 100 ulaşmış ve 101 bekleniyor; sunucunun numarası 200'müş. O hâlde ack = 201 ("200'ü aldım, 201'i bekliyorum") ve seq = 101 ("sen de benden 101'i bekliyordun") gönderir (ACK).

Başlangıç numaraları rastgeledir, ama bir kez başladıktan sonra sıralı ilerler. Bu üç mesajın karşılıklı aktarılmasıyla, yani üçlü el sıkışmayla (three-way handshake) bağlantı kurulur; sonrasında alışveriş sıra numaralarına göre sürer.

### 13.5 Bağlantıyı kapatma

Bağlantıyı bitirirken dört mesaj kullanılır. Nedeni basittir: çift yönlü haberleşme, birbirine zıt yönde iki tek yönlü haberleşmedir. A'dan B'ye giden de B'den A'ya giden de ayrı ayrı sonlandırılmalıdır (ekrandan, 01:10:00).

Slayttaki kurallar:

- Sonlandırmak isteyen taraf FIN bayrağı set edilmiş bir paket gönderir; bu paket geçerli sıra numarasıyla ACK bayrağı da taşımalıdır.
- FIN paketini alan taraf bunu ACK ile onaylar.
- FIN, sıra numarasından bir bayt "harcar".
- Sonunda öbür taraf da FIN bayraklı bir paket gönderir ve oturum sona erer.

Slayttaki akış:

```text
Initiator                                  Receiver
Established Connection                     Established Connection
active close, FIN_WAIT_1  --- FIN --->     CLOSE WAIT (passive close)
FIN_WAIT_2                <--- ACK ---
TIME WAIT                 <--- FIN ---     LAST_ACK
Closed                    --- ACK --->     closed
```

Hoca diyagramdaki bekleme durumlarına (CLOSE_WAIT, FIN_WAIT_1, FIN_WAIT_2, TIME_WAIT) dikkat çekti. Ağa "şunu gönder" denince paket hemen karşıya gitmez; hop hop atlayarak gider, belki kaybolur, belki gecikir. En kötü durumları bile olabildiğince telafi etmek için bir zaman aşımı (timeout) mekanizması gerekir.

### 13.6 Reset (RST)

Hoca, gecikmeler ya da bir yerdeki tıkanmanın açılması gibi nedenlerle bir bağlantıya yönelik sıra dışı (beklenmedik) bir paket gelirse bağlantının sıfırlanıp koparıldığını, cevap olarak da reset gönderildiğini anlattı. Reset karşı tarafa şunu söyler: "Bu paket anlamsız, sıraya uygun değil; bende böyle bir bağlantı açık durmuyor, sende de açık durmasın." Öyleyse bir hosttaki bir uygulamanın bağlantısı için başlıkta reset biti set edilmiş bir paket gönderilirse o bağlantı sonlandırılır; reset'in görevi budur.

> **Ders sonrası not:** Pencere içinde kalan ama sırası bozuk (out-of-order) segmentler TCP'de bağlantıyı koparmaz; 13.3'teki örnekte olduğu gibi arabelleğe alınır. RST büyük olasılıkla daha çok hiçbir bağlantıya ait olmayan ya da geçersiz bir segment geldiğinde gönderilir. Derste vurgulanan nokta, geçerli görünen bir RST'nin bağlantıyı sonlandırdığıdır.

## 14. TCP'ye Yönelik Tehditlere İlk Bakış

Hoca bu iki mekanizma (bağlantı kurma ve reset) üzerine ayrıntıya girmeden, saldırı modelleri ve zafiyet noktaları hakkında bir fikir oluşsun diye genel bilgi verdi; amaç nereden tehdit altında olunduğunu, yani tehdit modelini anlamaktır.

### 14.1 Sahte bağlantı kurmak

IP adreslerinin sahte kullanılabildiği öğrenildi (9. bölüm). Acaba bir istemci gibi görünerek bir sunucuya bağlantı isteğinde bulunulabilir mi?

- Birinci mesajı göndermekte sorun yoktur: kaynak IP'ye istemcinin adresi yazılır, sunucunun adresi zaten bilinir.
- Zor olan, sunucudan gelecek sıra numarasını tahmin etmektir. Sunucunun SYN-ACK cevabı gerçek istemciye gideceği için saldırgan onu görmez; üçüncü mesajda doğru ack değerini yazabilmek için bu numarayı tahmin etmesi gerekir.
- Sunucunun ürettiği sıra numarası rastgelelik açısından düzgün dağılımlıysa (uniform distribution), tek tahminde tutturma şansı $1/2^{32}$'dir; çok düşük bir olasılıktır.

Öyleyse odaklanılması gereken soru şudur: sıra numarasının üretilmesinde bir sorun var mı, onu tahmin edebilmek için bir şey yapılabilir mi?

### 14.2 Sahte reset göndermek

Aynı mantıkla bir bağlantıya sahte reset gönderilebilir mi? Evet, ama port numaraları ve sıra numarası bilinmelidir. Burada durum bağlantı kurmaya göre saldırganın lehinedir, çünkü haberleşme sürmektedir ve o sırada henüz onaylanmamış pek çok paket olabilir. Sıra numaraları bayt cinsindendir (404'ten 4 bayt, 408'den 3 bayt örneğinde olduğu gibi); kabul görebilecek geniş bir aralık vardır. Bu aralık pencere boyutu kadardır. Pencere 16 bit olduğundan en kötü durumda 65535 numara kabul edilebilir; hoca ortalamada 32 bin civarı olabileceğini söyledi. Böylece $2^{32}$'lik alan daha küçük parçalara bölünerek denenebilir. Servislerin port numaraları da bilindiği için (80, 443, 25, 67 gibi) reset saldırısının şansı daha yüksektir. Hoca bunun can sıkıcı bir durum olduğunu ve ayrıca inceleneceğini söyledi.

## 15. DNS

### 15.1 İnternetin rehberi

İnternetin çalışması için en çok kullanılan ama en çok göz ardı edilen servis DNS'tir (Domain Name Service). Hoca bunu telefon rehberine benzetti: akıllı telefonlardan önce cebe konan küçük telefon defterleri olurdu, çoğu zaman onlar bile kullanılmaz, gün içinde konuşulan herkesin numarası ezbere bilinirdi. Telefonlarla birlikte her şey rehber üzerinden döner olmuştur. İnternette de aynısı geçerlidir: erişilen sunucuların ve servislerin IP adreslerini değil adlarını biliriz.

### 15.2 Hiyerarşi ve yetki devri

Slaytta uygulama katmanı protokollerinin (ve insanların) hostlara genellikle ad ile (ör. google.com) başvurduğu, DNS'in ise yetkisi devredilebilen (delegatable), hiyerarşik bir isim alanı olduğu yazar (ekrandan, 01:15:00). Şekildeki ağaç:

```text
root
├── org
├── net
├── edu
│   ├── wisc
│   ├── ucb
│   ├── stanford
│   │   ├── cs
│   │   │   └── www
│   │   └── ee
│   ├── cmu
│   └── mit
├── com
├── uk
└── ca
```

En tepede sanal bir kök (root) vardır; altında alan adları, onların altında alt alan adları, ağaç yapısında seviye seviye iner. En altta Stanford'un bilgisayar bilimleri bölümünün web sunucusu (www.cs.stanford.edu) vardır. Hiyerarşide görev ve yetkinin devri söz konusudur: root'tan edu'ya, edu'dan stanford için Stanford'a, Stanford'dan cs için CS'e yetki devredilmiştir.

### 15.3 DNS kayıtları ve sorgu

Bu yetkiler DNS kaydı (DNS record) denen özel kayıtlarla ifade edilir. Aslında bir veritabanıdır, ama metin tabanlıdır; SQL gibi özel sorgulara gerek yoktur, yapı çok daha basittir.

Unix ve Linux'ta bir name server'a soru göndermek için `dig` ya da `nslookup` komutları kullanılır. Derste bob.ucsd.edu sorgulandı: yanına kayıt türü yazılmadığı için varsayılan olarak adres karşılığı istenir ve cevap 132.239.80.176 gelir. Cevapta ayrıca bu kaydın ns0, ns1, ns2 name server'larında olduğu, bu sunucuların kayıt için yetkili (authoritative) bilgiye sahip olduğu belirtilir. Yani bob.ucsd.edu'nun varlığının doğrulanması, adresinin tutulması ve sorgulara cevap verilmesi yetkisi bu sunuculara devredilmiştir.

<!-- BELİRSİZ: dig örneğinin alan adı ve adresi altyazıdan ("Bob UCS'de Edu", "132 239 80 176") alındı; ilgili slayt karelerde yok. -->

### 15.4 Kök sunucular

Kök name server'lar dünyanın pek çok yerine yayılmıştır ama büyük çoğunluğu ABD'dedir; Japonya'da, İngiltere'de ve birkaç başka yerde de vardır. Hoca, yanlış hatırlamıyorsa 13 sunucudan 8 ya da 9'unun ABD'de olduğunu söyledi. Adları A'dan M'ye alfabetik sıradadır. Her birinin hem IPv4 hem IPv6 adresi vardır; bu adresler bir kez verilmiştir ve değişmez.

### 15.5 Önbellekleme ve TTL

DNS çok yük kaldırması gereken bir sistemdir, çünkü internette erişilen her servis için bir şekilde DNS'e başvurulur. Bu yüzden çok güçlü bir önbellekleme (caching) mekanizması vardır: olumlu cevaplar da olumsuz cevaplar da önbelleğe alınır. Her önbelleklenmiş cevabın önbellekte kalma süresi vardır; paketin ağdaki ömrü gibi buna da TTL denir ve saniye cinsindendir. Örneğin olumsuz cevapların 86400 saniye, yani bir gün kalması istenebilir. Bu rahat ve mantıklı görünür ama bazen can sıkıcı sonuçlar doğurur; hoca olumsuz cevapların önbelleklenmesinin olumlu cevaplarınkinden daha çok baş ağrıtan senaryolara yol açabileceğini ve bunların sonraki derste görüleceğini söyledi.

### 15.6 DNS neden UDP üzerinden çalışır?

Slaytta DNS isteklerinin UDP üzerinden gönderildiği yazar (ekrandan, 01:20:00). Bir öğrenci sohbetten, boyut belli bir sınırı geçerse DNS'in TCP üzerinden çalışıp çalışmadığını sormuştu; hoca cevabı burada verdi (bkz. Örnek Sorular). DNS sorguları TCP üzerinden yapılabilir, ama bu performansı öldürür; günümüzde neredeyse hiç uygulanmaz:

- UDP ile: bir sorgu + bir cevap = 2 paket; verim yüzde yüzdür.
- TCP ile: önce bağlantı kurmak için 3 paket, sonra istek ve cevap için 2 paket (toplam 5), sonra bağlantıyı kapatmak için 4 paket daha (toplam 9).

Verim $2/9 \approx \%22$'ye, hocanın deyişiyle neredeyse yüzde yirmiye iner; bir sorunun cevabı için fazladan 7 paket üretilmiş olur. Günde milyarlarca DNS sorgusu yapılır ve internet trafiğinin çok büyük bölümünde DNS sorguları öne çıkar. Bu yüzden DNS'i UDP üzerinden çalıştırmak en mantıklı çözümdür.

Ama UDP'nin baştaki kısıtı geçerlidir: soru da cevap da tek bir UDP paketine sığmak zorundadır.

### 15.7 Yükseltme (amplification) saldırısı

Bir başka sorun daha vardır. Hoca DNSSEC'in yaygın kullanılmamasının bir nedenini şöyle anlattı: yaklaşık 30 baytlık bir sorgu gönderilir, ama kriptografik anahtarlar ve başka bilgiler içerdiği için 3-4 KB'lık bir cevap gelir. Bu, gönderilenin yüz katından fazlasıdır ($3000/30 = 100$, $4000/30 \approx 133$). Buna yükseltme saldırısı (amplification attack) denir ve bir sunucuya yük bindirmek için mükemmel bir servis engelleme aracıdır.

Bir de sorgunun bir başkasının adresiyle, yani sahte kaynak adresle DNS sunucusuna gönderildiğini düşünün. DNS sunucusu cevabı o kişiye gönderir ve kurban birden çılgın uzunlukta DNS paketleriyle uğraşmak zorunda kalır. Paketleri atabilir, ama bant genişliği çoktan tükenmiştir. Bu yüzden DNS her zaman zafiyeti yüksek bir konudur ve DNS'te TCP kullanılması tercih edilmez.

### 15.8 DNS paketi

Slayttaki DNS başlığı 12 bayttır (ekrandan, 01:20:00):

| Bayt ofseti | Alanlar |
|---|---|
| 0 | Identification (16 bit), QR, Opcode, DNS Flags (AA TC RD RA Z AD CD), RCode |
| 4 | Total Questions, Total Answers |
| 8 | Total Authority Resource Records, Total Additional Resource Records |

Slayttaki notlar:

- Dört bölüm vardır: sorular (questions), cevaplar (answers), yetki (authority) ve ek kayıtlar (additional records).
- Query ID 16 bitlik rastgele bir değerdir ve cevabı sorguya bağlar.

Hoca ek kayıtların sorgu yapanın işini kolaylaştırmak için olduğunu, orijinal adlarının "glue record" olduğunu anlattı: "Bunu bununla kullanırsan diye ucuna şunu da yapıştırıyorum; bir adım sonrası için sorgu yapmadan faydalanabilirsin."

> **Ek bilgi (derste anlatılmadı):** Standartta bölümün adı "additional" bölümüdür; glue kaydı, bir alt alanın name server adı o alanın içindeyse döngüyü kırmak için verilen adres kaydıdır ve genellikle bu bölümde taşınır. Yani glue, additional bölümünde gelen kayıtların özel ve önemli bir türüdür.

### 15.9 Örnek DNS alışverişi

Derste gösterilen istekte www.unixwiz.net adresi sorgulanır. Sorgu c.gtld-servers.net'e, yani hedef IP adresi o sunucu olacak şekilde gönderilir. Sorguda "cevap sende değilse benim için özyineleme (recursion) yap" denir: bir üst seviyede bildiğin name server'lara sor, olmazsa kök name server'lara kadar git.

Karşı taraf "senin için özyineleme yapmıyorum" (recursion unavailable) der. Bu, özyinelemenin genel olarak kapatılmış olmasından ya da sorguyu yapan kaynak adres için kapatılmış olmasından olabilir. Ama sunucu, elindeki kayıtlara göre iki yetki (authority) kaydı gönderir: unixwiz.net'ten sorumlu iki name server'ın adları. Ayrıca bu sunucuların o an geçerli olduğunu düşündüğü adresleri de elindedir ve onları da gönderir; böylece bir sorgu adımı atlanmış olur.

Dikkat edilmesi gereken nokta, bütün bunların yetkili olmayan (non-authoritative) olarak gönderilmesidir. Aynı cevap yetkili (authoritative) olarak da gönderilebilirdi; o zaman daha fazla sorguya gerek kalmadan değerler doğrudan kullanılabilirdi.

<!-- BELİRSİZ: Alan adları altyazıda "unixvis.net" diye geçiyor; büyük olasılıkla www.unixwiz.net ve name server'lar linux.unixwiz.net ile cs.unixwiz.net. İlgili slayt karelerde yok. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00; derste sözlü, 00:28:57): Ethernet Type II çerçevesinde MAC başlığı 14 bayt, CRC 4 bayt, veri 46-1500 bayttır. En küçük ve en büyük çerçeve boyu nedir?

> **Çözüm (derste verildi):** Ek alanlar $14 + 4 = 18$ bayttır. En küçük çerçeve $18 + 46 = 64$ bayt, en büyük çerçeve $18 + 1500 = 1518$ bayttır.

**Soru 2** (derste sözlü, 00:39:13): ARP paketi kısa olduğu için en küçük çerçeve boyuna ulaşmak üzere araya ne yerleştirilir?

> **Çözüm (derste verildi):** Değeri 0 olan dolgu (padding) baytları yerleştirilir.

**Soru 3** (derste sözlü, 00:42:53): IPv6 adresinde art arda sıfır gruplarını kısaltan `::` neden yalnız bir kez kullanılabilir?

> **Çözüm (derste verildi):** İki yerde kullanılırsa toplam sıfır gruplarının nasıl bölündüğü belirsiz kalır. Örneğin beş sıfır grubu 2+3, 3+2 ya da 1+4 biçiminde bölünmüş olabilir ve adres tek anlamlı açılamaz.

**Soru 4** (derste sözlü, 00:45:57): Standart uzunluktaki bir IPv4 başlığı bir ağ protokol çözümleyicisiyle incelenirse ilk baytın değeri ne çıkar?

> **Çözüm (derste verildi):** Version = 4, IHL = 5 (5 × 4 = 20 bayt). İlk bayt onaltılık 0x45 olur.

**Soru 5** (derste sözlü, 01:06:24): Gönderen 404'ten başlayan 4 baytlık ve 408'den başlayan 3 baytlık iki segment gönderiyor. a) İkisi de ulaşırsa alıcı hangi ACK'yi döner? b) Yalnız 408-410 ulaşırsa?

> **Çözüm (derste verildi):** a) ACK 411 (408, 409, 410 alındı, 411 bekleniyor). b) ACK 404; gönderen 404'ten itibaren 4 baytı yeniden gönderir, alıcının elinde 408-410 zaten olduğu için ardından ACK 411 döner.

**Soru 6** (derste sözlü, 01:07:58): Üçlü el sıkışmada istemci seq = 100 ile SYN gönderiyor, sunucunun sıra numarası 200. Sunucunun ve istemcinin gönderdiği ack değerleri nedir?

> **Çözüm (derste verildi):** Sunucu: seq = 200, ack = 101. İstemci: seq = 101, ack = 201.

**Soru 7** (derste sözlü, 01:12:06): Sahte IP ile bir sunucuya TCP bağlantısı kurmaya çalışan saldırganı zorlayan nedir? Sıra numarası düzgün rastgele üretiliyorsa tek tahminde tutturma olasılığı nedir?

> **Çözüm (derste verildi):** Zor olan sunucunun sıra numarasını tahmin etmektir; olasılık $1/2^{32}$'dir. Bu yüzden zafiyet sıra numarası üretiminde aranır.

**Soru 8** (öğrenci sorusu, sohbetten, 00:30:08; cevap 01:19:19): DNS, boyut belli bir sınırı geçerse TCP üzerinden çalışmaz mı? DNS'i TCP ile çalıştırmanın maliyeti nedir?

> **Çözüm (derste verildi):** DNS TCP üzerinden de çalıştırılabilir ama maliyeti yüksektir. UDP ile 2 paket yeterken TCP ile 3 (bağlantı kurma) + 2 (istek-cevap) + 4 (kapatma) = 9 paket gerekir; verim $2/9 \approx \%22$'ye düşer, fazladan 7 paket üretilir. Milyarlarca sorgu düşünüldüğünde DNS'in UDP üzerinde çalışması en mantıklısıdır.

**Soru 9** (derste sözlü, 01:21:29): 30 baytlık bir DNS sorgusuna 3-4 KB'lık cevap geliyorsa yükseltme oranı kabaca kaçtır?

> **Çözüm (derste verildi):** $3000/30 = 100$ ile $4000/30 \approx 133$ arası; yani yüz katından fazladır.

## Dersin Toparlaması

Bu derste ağ tarafına giriş yapıldı. Önce protokollerin yapısı (sözdizimi ve anlam), katmanların birbiriyle ilişkisi ve kapsülleme görüldü. Sonra fiziksel ve veri bağlantı katmanından (Ethernet, switch, ARP) ağ katmanına (IPv4/IPv6, IPv4 başlığı, yönlendirme, BGP), oradan taşıma katmanına (portlar, UDP, TCP'nin onay mekanizması, el sıkışma, kapatma, reset) ve uygulama katmanında DNS'e kadar temel noktalar gözden geçirildi. Her katmanda olası zafiyet noktalarına dair ipuçları verildi: ARP cevaplarının doğrulanmaması ve ortadaki adam saldırısı, IP'de kaynak adresin denetlenmemesi ve sahte paketler, BGP duyurularının doğrulanmaması, TCP sıra numaralarının tahmini ve sahte reset, DNS'te UDP kısıtı, önbellekleme ve yükseltme saldırısı.

Hoca bu kavramların iyice sindirilmesini istedi. Sonraki derste bu zafiyetlerin ayrıntısına girilecek: saldırıların nasıl yapıldığı, zafiyetlerin saldırıya nasıl dönüştürüldüğü ve bunlara karşı nasıl önlem alındığı işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
