# Ders 1 Genişletilmiş Notu: Ağ Katmanına Giriş, Store-and-Forward, Datagram ve Sanal Devre

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kaynağı ve Yaklaşımı
- 2. Eski Yöntemleri Neden Öğreniyoruz?
- 3. Katmanlı Model ve Ağ Katmanının Görevi
- 4. Store-and-Forward ve Packet Switching
- 5. Connectionless ve Connection-Oriented Servise İlk Bakış
- 6. Topoloji, Router, Subnet ve ISP
- 7. Ağ Katmanı ve Ağ Uygulamaları Birer Süreçtir
- 8. Connectionless Servis: Datagramlar
- 9. Connection-Oriented Servis: Sanal Devreler
- 10. Datagram ve Sanal Devre Karşılaştırması
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kaynağı ve Yaklaşımı

Bu ders iki hocanın birlikte yürüttüğü ortak bir derstir; konuları dönüşümlü ve zaman zaman aynı ders içinde birlikte anlatırlar. Bu ilk derste de iki hoca aynı slaytlar üzerinden birbirinin anlatımını tamamladı.

Ders kitabı Andrew Tanenbaum'un (David Wetherall ile birlikte) *Computer Networks* kitabının 5. baskısıdır. Ders kitabın network layer (ağ katmanı) bölümünden başlar ve transport katmanı ile application katmanına doğru ilerler. Hocalar slaytların çok boş olduğunu, kitapta yaklaşık 15-20 sayfanın tek bir slayta sığdırıldığını, derste ise slaytların kendi yorumlarıyla ve ek bilgilerle anlatıldığını vurguladılar. Bu yüzden yalnız slaytlara güvenmek yeterli değildir. Kitabın 6. baskısının da çıktığı derste konuşuldu; örneğin 5. baskı hücresel ağlarda 3G'den söz ederken derste 4G ve 5G'ye de değinileceği söylendi.

Ağ katmanı kitabın 5. bölümüdür (Chapter 5). Bölümün açılış slaytında şu başlıklar sıralanır (ekrandan, 00:35:00):

- Design Issues
- Routing Algorithms
- Congestion Control
- Quality of Service
- Internetworking
- Network Layer of the Internet

Her konuda önce teorik taraf gözden geçirilir, ardından bu teorinin günümüzdeki pratik uygulamasına bakılır. Son başlığın "Network Layer of the Internet" olması bilinçlidir: Tarihsel gelişim içinde farklı üreticilerin ve akademik kurumların pek çok protokolü denendi. "Internetworking", bu farklı ağların birleştirilip bir arada çalıştırılması fikridir. Sonunda pratikte bugün küresel olarak kullandığımız TCP/IP protokol yapısı genel geçer standart oldu.

Terminoloji İngilizce kullanılır, slaytlar ve belgeler İngilizcedir, ama ders Türkçe anlatılır. Böylece terimler iki dilde birden öğrenilir.

## 2. Eski Yöntemleri Neden Öğreniyoruz?

Kitap ve ders, yöntemleri tarihsel gelişimlerine göre anlatır. Öğrencinin aklına "Bunlar zaten denenmiş, bitmiş, kenara kaldırılmış; neden öğreniyoruz?" sorusu gelebilir. Hocalara göre bu yanlış bir düşüncedir.

Kenara kaldırılmış yöntemler, her yeni teknoloji çıktığında genellikle ilk denenen şeyler olur. İki örnek verildi:

- **ALOHA ve RFID:** Çok eskiden kullanılıp kenara konan ALOHA, RFID ortaya çıkınca yeniden popüler oldu; ilk denenen yöntem o oldu.
- **Distance Vector Routing ve sensör ağları:** Normal bilgisayar ağlarında kenara konan Distance Vector Routing, sensör ağları ilk çıktığında "burada işe yarar mı?" diye yeniden gündeme geldi.

Yani "history repeats itself": Bu bilgiler eskimiş, çöp olmuş bilgiler değildir; bugün kullanılan pek çok algoritmanın, yöntemin ve tekniğin temelidir. Onları bilmek, diğerlerini anlamayı kolaylaştırır.

İkinci gerekçe mühendislik bakışıdır: Daha önce karşılaşılmamış bir problemde ve hazır bir çözüm yokken yapılacak en temel şey, geçmişte benzer durumlarda uygulanmış çözümlere bakmak ve bunların yeni probleme uygulanıp uygulanamayacağını değerlendirmektir. Hocalar, yalnız "İnternet şöyle çalışır, TCP/IP budur, adres böyledir, routing şöyledir" deseler konunun iki üç haftada hızlı bir "crash course" olarak bitebileceğini, ama asıl önemli tarafın bu tarihsel ve kavramsal birikim olduğunu söylediler.

> **Ders sonrası not:** Hoca ALOHA'nın "1960'larda" kullanıldığını söyledi; ALOHAnet büyük olasılıkla 1971'de devreye girmiştir. Vurgulanan fikir (eski bir yöntemin RFID ile yeniden gündeme gelmesi) değişmez.

## 3. Katmanlı Model ve Ağ Katmanının Görevi

### 3.1 Bilindiği kabul edilen konular

Ağ katmanının altında physical (fiziksel) ve link (bağlantı) katmanları vardır. Bu katmanlar veri haberleşmesi (datakom) dersinde anlatılır; bu derste onların bilindiği kabul edilir. Ayrıca:

- OSI referans modelinin ne olduğu ve 7 katmanı,
- TCP/IP referans modelinin 4 katmanı,
- katmanlı yapı, servis ve arayüz (interface) kavramları

bilinmelidir. Bu konularda eksiklik hissedenlerin kitabın 1. bölümünü (Chapter 1) gözden geçirmesi önerildi.

### 3.2 Beş katmanlı model

Kitap OSI'deki bazı katmanları atlar (omit eder) ve 5 katmanlı bir yapı kullanır. Transport katmanının üstündeki session ve presentation katmanları kaldırılmıştır. Hocalar bu katmanların biraz da politik nedenlerle modelde yer aldığını ve içlerinin pek dolu olmadığını söylediler. Slayttaki katman yığını (ekrandan, 00:40:00), yukarıdan aşağıya:

- Application
- Transport
- Network (vurgulu)
- Link
- Physical

Derste bu beş katmanın üstteki üçü (network, transport, application) anlatılacaktır.

### 3.3 Ağ katmanının amacı

Slayttaki tanım şudur: "Responsible for delivering packets between endpoints over multiple links" (ekrandan, 00:40:00). Yani ağ katmanı, paketleri birden fazla link üzerinden, uçtan uca (end-to-end) aktarmaktan ve teslim etmekten sorumludur.

Hocaya göre ağ katmanının görevi bu kadar basittir. Fark şuradadır:

- **Alt katman (link):** İki nokta arasında ve tek atlama (single hop) şeklinde iletim.
- **Ağ katmanı:** Uçtan uca, birden fazla atlama (multiple hop), birden fazla link üzerinden iletim.

Ağ katmanı, mevcut linklerle sağlanan bağlantıyı genişletir, yani topolojiyi büyütür. Bilginin daha uzak mesafeler arasında bir uç noktadan diğerine store-and-forward (sakla ve gönder) mantığıyla aktarılmasını sağlar.

## 4. Store-and-Forward ve Packet Switching

Ağ katmanının "Design Issues" başlığı altındaki konular (ekrandan, 00:45:00):

- Store-and-forward packet switching
- Connectionless service: datagrams
- Connection-oriented service: virtual circuits
- Comparison of virtual-circuits and datagrams

Hoca burada ciddi kavramlar olduğunu, bunların başta ezberlense bile kullanıldıkça doğal hale geleceğini söyledi.

### 4.1 Store-and-forward

Bir veriyi işleyebilmek için verinin bellekte olması gerekir. Ağdan gelen bir verinin o noktada ya da bir sonraki noktada kullanılabilmesi için önce yerel bellekte saklanması (store) gerekir. Hedef orası değilse, veri yine ağ üzerinden bir başka noktaya yönlendirilir (forward). Bu yapıya store-and-forward denir. Ağ açısından üzerinde işlem yapılan bu veri biriminin adı **paket**tir (packet).

### 4.2 Message switching ve packet switching

Bu ayrım da datakomda görülmüştür:

- **Message switching:** Elinizde bir bütün olarak bir mesaj var ve bunu A'dan D'ye, B ve C üzerinden aktarıyorsunuz. Mesajın tamamı önce A'dan B'ye, sonra tamamı B'den C'ye, sonra tamamı C'den D'ye gidiyorsa, yani mesaj bir bütün olarak adım adım ilerliyorsa bu message switching'dir.
- **Packet switching:** Mesajı ağ açısından anlamlı, daha küçük parçalara, yani paketlere bölüp aktarıyorsanız bu packet switching'dir.

Store-and-forward'ın önemli sonucu şudur: Bir router, paketin tamamı kendi buffer'ına gelip belleğe yazılmadan onu ileri göndermeye başlamaz. A'nın göndermeye başladığı paketin ilk 10 byte'ı B'ye geldiğinde B bunu C'ye aktarmaya başlamaz. Paket 100 byte ise 100 byte'ın, 1000 byte ise 1000 byte'ın tamamı B'ye gelir, paket tamamlanır, ondan sonra iletim devam eder.

> **Hocanın vurgusu:** Paketin tamamı alınıp belleğe yazılmadan ileri gönderilmez; store-and-forward'ın özü budur.

## 5. Connectionless ve Connection-Oriented Servise İlk Bakış

Hocalar bu ayrımın üzerinde çok duracaklarını söylediler. Analog ya da dijital, haberleşmenin en başından beri var olan soru şudur: Verilecek servis connectionless mı (bağlantısız) olacak, connection-oriented mı (bağlantı odaklı)?

Dijital haberleşmenin iyice yaygınlaştığı bugün neredeyse her şey connectionless servis üzerinden verilir, çünkü TCP/IP kullanılır. Ama bu, tek yolun ya da tek doğrunun connectionless olduğu, her senaryoda bunun kullanılacağı anlamına gelmez.

Akılda kalması için verilen benzetme:

- **Connectionless = mektup.** Bir gün posta kutunuzda bir zarf görürsünüz, açarsınız, bir arkadaşınızdan ya da ailenizden mektup geldiğine sevinirsiniz. Ama kimse size daha önceden "sana bir haber göndereceğim" diye bir uyarıda bulunmaz. Öncesinde bir kesme (interrupt) ya da uyarı yoktur.
- **Connection-oriented = telefon.** Birini ararsınız, telefonu çalar, karşı taraf telefonu açar, aranızda bir bağlantı kurulur ve onun üzerinden konuşursunuz. Karşı taraf arandığını bilir; telefonu rastgele kaldırmaz. "Acaba telefon mu geldi?" diye beş on dakikada bir ahizeyi kaldırıp kontrol etmez.

Bu ayrım her katman için ayrı değerlendirilir, çünkü her katmanın verdiği servis connectionless ya da connection-oriented olabilir:

- TCP/IP'nin ağ katmanı (IP) connectionless'tır.
- Bir üst katmana çıkıp TCP konuşulduğunda servis connection-oriented olur.
- Alt katmanda (data link) ise kullanılan teknolojiye bağlı olarak ikisinden biri olabilir.

TCP/IP'nin connectionless olmasının temel nedenlerinden biri, hata anında mümkün olduğunca çalışmaya devam edebilme (failover) ihtiyacıdır. İnternetin öncüsü ARPANET'in arkasındaki düşünce de buydu: bir saldırı ya da arıza durumunda iletişim hatlarının tümüyle çökmemesi.

## 6. Topoloji, Router, Subnet ve ISP

### 6.1 Slayttaki şema

Store-and-forward packet switching slaytında şu cümle yazar: "Hosts send packets into the network; packets are forwarded by routers" (ekrandan, 00:50:00). Şemadaki yapı:

- Solda Host H1 ve onun üzerinde çalışan Process P1 vardır.
- Ortada gri bir elips, "ISP's equipment" yani ISP'ye ait ekipmandır. İçinde A, B, C, D, E routerları vardır.
- Linkler: H1-A, A-B, A-C, B-D, C-D, C-E, D-E, E-F, F-H2.
- F routerı gri alanın dışında, LAN tarafındadır. Sağda H2 ve üzerinde çalışan P2 vardır.
- A ile C arasındaki hatta bir paket gösterilir.

Slaytın notunda routerların paketleri birer mesaj gibi ele aldığı, önce aldığı (sakladığı), sonra adreslemesine göre ilettiği belirtilir. Ayrıca paketi ağa gönderenin ve hedefte paketi alanın host üzerinde çalışan bir süreç olduğu yazılır.

### 6.2 ISP ve router

ISP (Internet Service Provider), Türkçede internet servis sağlayıcı olarak çevrilir.

Topolojide bir paketin hedef noktasına aktarılmasından sorumlu olan, ama paketin son noktası olmayan sistemlere **router** (yönlendirici) denir. "Route" kelime anlamıyla yol demektir; router bir anlamda "yol bulucu"dur. Kelimeyi yol üzerinden düşününce ne işe yaradığı da anlaşılır: Bir yoldan gelen paketin hangi yoldan devam etmesi gerektiğine karar veren yapıdır. Bu kararı bir algoritma, yani routerda çalışan bir program (süreç) verir.

Routerlar ve hostlar bir araya gelir, aralarında bağlantılar oluşur. Bu yapı düzleme indirgendiğinde bir **graf**a karşılık gelir; bu graf topolojidir. Routerlar bu topoloji içinde paketlerin son noktası değildir; paketlerin başlangıçtan gitmeleri gereken son noktaya doğru hareket etmesini sağlayan ara düğümlerdir.

### 6.3 Subnet kavramı

Ortadaki gri alan ISP'ye aittir. Buradaki yönlendiriciler ve aralarındaki hatlar birlikte **subnet** diye adlandırılır.

> **Hocanın vurgusu:** Buradaki "subnet", ileride TCP/IP'de konuşulacak "subnetting" ile karıştırılmamalıdır.

### 6.4 Hostların ağa bağlanma biçimi

Şemadaki ilginç noktalardan biri H1 ve H2'nin ISP'ye bağlanma şeklidir. H1, gri alanın içindeki A'ya bağlıdır; H2 ise gri alanın dışındaki F'ye bağlıdır. Bu şu demektir: Ağa bağlanırken bir parçası sizde olan bir cihaz (H2 örneğindeki gibi; örneğin evde kullanılan ADSL modem) kullanabileceğiniz gibi, H1'deki gibi yalnız bir metro ethernet ucu da kullanıyor olabilirsiniz.

### 6.5 Yönlendirme kararı ve metrikler

A'dan C'ye giden paket örneğinde C, paketin tamamını aldıktan sonra paketi alternatif linklerden hangisinden göndereceğine karar verir. Bu karar çeşitli metriklere göre verilir:

- hedefe yakınlık,
- hatların maliyeti,
- hatların doluluğu ya da bant genişliği (bandwidth) kapasitesi.

Tek bir ISP'nin kendi içinde maliyet büyük olasılıkla işin içine pek girmez. Maliyet şu durumda önem kazanır: İnternette farklı farklı ISP'ler vardır (hoca Türkiye'den birkaç servis sağlayıcıyı örnek verdi). İnternetin bir bütün olarak birbirine bağlı olabilmesi için bu ISP'lerin routerlarının da bir noktada birbirine bağlı olması gerekir. Bu bağlantı **IXP** (Internet Exchange Point) denen noktalarda yapılır. Orada farklı firmalara ait routerlar birbirine bağlanır; bir firma, başka bir firma üzerinden geçen paket için farklı bir ücret ödüyor olabilir. Bunun dışında şirket politikası ya da gizlilik nedeniyle bir paketin yönlendirilmesi gereken ya da yönlendirilmemesi gereken noktalar olabilir. Karar, bu ve benzeri kısıtlara göre verilir.

Evdeki duruma gelince seçim şansı yoktur: ADSL routerın veriyi nereye göndereceği bellidir. Oradaki en büyük karmaşa, port forwarding yapılıyorsa dışarıdan gelen paketin içeride nereye gönderileceğidir. Bu da aslında statik routing'dir; teknik olarak bir sorun yoktur.

## 7. Ağ Katmanı ve Ağ Uygulamaları Birer Süreçtir

Hoca, işletim sistemleri dersinin bilindiğini varsayarak şu noktanın altını çizdi: Ağ katmanının kendisi de ağ uygulamaları da birer **süreç**tir (process).

Ağ katmanı, yalnız çağrıldığında aktifleşip iş yapan fonksiyonlardan oluşmaz. Ağ katmanından o anda hiçbir servis istenmese bile, ağın ayakta kalabilmesi için routerlar arasında kendi iç düzenleriyle ilgili mesajlaşmaların sürmesi gerekir. Bu yüzden orada da süreçler ve bu süreçlerin içinde iş parçacıkları (thread) vardır. Bunlar paket alır, paket gönderir, özel kontrol bilgisi değiş tokuşu yapar. Yani her şey işletim sistemlerinde öğrenilen canlı program parçaları (process ve thread) üzerine kuruludur.

Uygulamalar da öyledir: web sunucusu, mail sunucusu, web istemcisi ya da bir sohbet istemcisi (örneğin WhatsApp) birer süreç, birer ağ uygulamasıdır.

**Host** kelimesi "ev sahipliği yapmak"tan gelir: İşletim sistemi bu tür ağ uygulamalarına ev sahipliği yapar. Host, üzerinde işletim sistemi yüklü olan, bir ağın aktif parçası olan ve bu ağ üzerinden başka uygulamalarla mesaj ve paket alışverişi yapabilen bilgisayar sistemidir.

## 8. Connectionless Servis: Datagramlar

### 8.1 Datagram kelimesi ve telgraf benzetmesi

"Datagram" kelimesinin kökeni **telegram**dır; telegram da telgraf mantığından gelir. Telgrafta Mors alfabesi kullanılır: A'dan Z'ye harfler nokta ve çizgilerin farklı kombinasyonlarıyla kodlanmıştır. Noktayı 0, çizgiyi 1 gibi düşünürsek bu, ikili kodun farklı bir biçimidir. Derste bunun bir tür Huffman kodu gibi olduğu da konuşuldu: Sık kullanılan harfler daha kısa, seyrek kullanılanlar daha uzun kodlanır. Hoca, Huffman'ın belki buradan esinlendiğini söyledi.

Asıl önemli nokta şudur: Telgrafta işlem cümle bazında yürür. Bir telgraf operatörü mesajı bir başka operatöre cümle cümle aktarır; her cümle "stop" ile biter (filmlerde "... stop, ... stop" diye duyulan budur). Diğer operatör de o cümleyi bir sonraki tarafa aktarır. Yani operatörler store-and-forward yapar. Bu kelime bazında da yapılabilirdi, ama o zaman kelimenin kaç kez geçtiği, cümlenin başı mı sonu mu olduğu gibi bir çerçeve (frame) yapısı kurmak gerekirdi. Bu yüzden cümle bazında çalışılır ve cümleler bir araya gelerek mesajı oluşturur.

Dikkat: Bu message switching değildir. Message switching'te mesajın (örneğin bir paragrafın) tamamı önce bir tarafa, sonra oradan tamamı öbür tarafa aktarılırdı. Telgrafta ise birim cümledir.

### 8.2 Datagram slaytı

Slaytta şunlar yazar (ekrandan, 01:00:00):

- "Packet is forwarded using destination address inside it"
- "Different packets may take different paths"

Slayt notuna göre bu model posta servisine benzer: her mektup ağ üzerinden diğerlerinden bağımsız gönderilir. Datagram, mutlak bir hedef adresi içeren pakettir; routerlar yalnız bu hedef adresini bir tabloda arayıp paketi göndereceği çıkış hattını bulur.

Şemada bütün paketler H1'deki P1 sürecinden H2'deki P2 sürecine gider. 1, 2 ve 3 numaralı paketler büyük olasılıkla aynı yolu, yani A-C-E-F yolunu izler. 4 numaralı paket ise farklı bir yoldan gider: A'dan B'ye, oradan D'ye. Bir sorun olmazsa D'den E'ye, E'den F'ye gider; ama D'den C'ye, C'den E'ye, oradan F'ye de gidebilir. Bu da seçenekler arasındadır. Bir katılımcı, paketin E'den D'ye, oradan A'ya geri dönebileceğini söyledi; hoca bunun espri olmadığını, bu tür yapılarda **döngü** (loop) oluşma ihtimalinin her zaman olduğunu ve önlenmesi gerektiğini belirtti. Bu konu ileride görülecektir.

Slayttaki yönlendirme tabloları (ekrandan, 01:00:00). Her tabloda hedef (Dest.) ve o hedef için kullanılacak çıkış hattı (Line) vardır; "–" hedefin routerın kendisi olduğunu gösterir:

| Hedef | A (başta) | A (sonra) | C | E |
|---|---|---|---|---|
| A | – | – | A | C |
| B | B | B | A | D |
| C | C | C | – | C |
| D | B | B | E | D |
| E | C | D | E | – |
| F | C | D | E | F |

<!-- BELİRSİZ: Tablo değerleri derste tek tek okunmadı; yalnız slayttan aktarıldı. -->

Tablodan yolu izleyelim (ara adım eklendi): Başta A'nın tablosunda F hedefi için çıkış C'dir; C'nin tablosunda F için çıkış E'dir; E'nin tablosunda F için çıkış F'dir. Böylece 1, 2, 3 numaralı paketler A-C-E-F yolunu izler. Sonradan A'nın tablosu değişir ve F hedefi için çıkış D olur; bu yüzden 4 numaralı paket A'dan başka bir yöne gider. Şemada 4 numaralı paket A ile B arasındaki hatta görünür.

> **Ders sonrası not:** Slayttaki "A (sonra)" sütunu E ve F için D'yi gösteriyor, ama A ile D arasında doğrudan link yoktur ve "Line" sütunu bir sonraki atlamayı göstermelidir. Kitaptaki şekilde bu iki satır büyük olasılıkla B'dir; 4 numaralı paketin A-B hattında görünmesi de bununla uyumludur. Bu satırlar derste açıklanmadı.

### 8.3 Farklı yolların avantajı ve dezavantajı

Her paket, hedefe giden alternatif yollar varsa bunlardan herhangi biri üzerinden gidebilir; hepsinin aynı yolu izleyeceği diye bir kural yoktur.

Bu bir yandan büyük bir avantajdır. Trafiği düşünün: İki nokta arasında tek bir yol varsa ve o yol tıkanırsa herkes beklemek zorundadır. Aynı iki nokta arasında ara sokaklar ve yan yollar varsa, tıkalı yoldan değil başka yollardan gidilir.

Ama dezavantajı da vardır. Paketler farklı yollardan gittiğine ve sonunda bir bütünü oluşturacaklarına göre (telgraftaki cümlelerin paragrafı oluşturması gibi), geliş sıraları önemlidir. İzlenen yolların açıklığına, tıkanıklığına ve diğer parametrelere bağlı olarak önce gelmesi gereken paket sonra, sonra gelmesi gereken paket önce gelebilir. Yani paketler **sırasız** (out of order) gelebilir. Bu durumda H2'deki P2 sürecinin paketleri bir şekilde sıraya koyması gerekir.

## 9. Connection-Oriented Servis: Sanal Devreler

### 9.1 Telefon santrali benzetmesi

Hocalardan biri eski filmlerden bir örnek verdi: Biri şehirlerarası telefon edeceği zaman telefonu kaldırır, santrale ulaşır ve operatörden bağlantı ister. İstanbul'daki kişi önce yerel telefon ofisine bağlanır; oradaki operatör onu bir üst seviyedeki ofise, oradaki operatör bir üst seviyeye bağlar. Telefon servisinde en fazla 5 seviye vardır. Sonunda Ankara'daki yerel ofise, oradan da aranan eve ulaşılır. Aranan kişiye "İstanbul'dan arayan var, görüşmek istiyor musunuz?" diye sorulur; kabul ederse bağlantı kurulur. Yani ortada bir **connection setup** (bağlantı kurulumu) vardır.

Ağdaki yapı da aynıdır. Datagramda P1'in gönderdiği paketler ağ içinde farklı sıralarla, farklı yerlerden gidip gelebiliyordu. Connection-oriented yapıda ise önce biriyle haberleşmek istediğimi söylerim; o kişiye ulaşırken adım adım hangi yolu izleyeceğimi belirleyip bir yol oluştururum. Bundan sonra bütün paketlerim bu yol üzerinden gider. Bu yolda bir arıza olursa yol devre dışı kalır ve alternatif bir yol yeniden kurulur.

### 9.2 Önceden planlamanın artısı ve eksisi

Bu yaklaşımın güzelliği, her paket için "bu nereden gidecek?" sorusunun olmamasıdır. Ayrıca bağlantı kurulurken, kanal üzerinden geçecek veri miktarı hakkında önceden bir fikir sahibi olunur. Her zaman tam doğru olmak zorunda değildir, ama örneğin "ses aktaracağım, bant genişliği gereksinimim şu kadar" denilerek bir planlama yapılabilir.

Kötü tarafı da vardır. Hoca bunu esprili bir örnekle anlattı: Herkes işini "acil" diye bildirir gibi, herkes bağlantı kurarken "bana 10 megabit lazım, bana 100 megabit lazım" deyip sonra saatlerce hiçbir şey göndermeyebilir. Böylece planlama içinde kullanılmayan, boşa harcanan bir bant genişliği oluşur ve bu, yeni bağlantıların kurulmasını engeller.

### 9.3 Devreden sanal devreye

Circuit, devre demektir. Devre, iki nokta arasındaki bağlantı ve o bağlantı üzerinden elektrik akımının akmasıyla oluşur. Eski telefon santrallerinde bu devreler **röle**lerle kurulurdu. Büyük semtlerde 5.000, 10.000, sonra 20.000 abone kapasiteli santraller vardı; 20.000 abonelik bir santralde 10.000 kişi aynı anda 10.000 kişiyle konuşabiliyordu. Santralin yakınından geçerken rölelerin çekip bırakma sesleri (bir arabanın sinyal sesi gibi, ama binlercesi aynı anda) duyulurdu. Sonra röleler, datakomda görülen elektronik anahtarlar ve çoklayıcılarla (multiplexer) yer değiştirdi.

**Sanal devrede** (virtual circuit) ise bu işi kod çalıştırarak yaparız. Her paketin başında hangi devreye ait olduğunu gösteren bir tanımlayıcı (identifier) vardır. Router bu değeri kullanarak paketi hangi çıkış kuyruğuna göndereceğine karar verir. Yine anahtarlama yapılmıştır, ama fiziksel olarak bir kabloyu bir deliğe sokarak ya da bir röleyi çekip bırakarak değil, tamamen yazılımla: Bir bilgi bütünü (paket), tanımlayıcısına göre bir giriş kuyruğundan bir çıkış kuyruğuna aktarılır. "Sanal" olmasının nedeni budur.

### 9.4 Sanal devre slaytı

Slaytta şunlar yazar (ekrandan, 01:05:00):

- "Packet is forwarded along a virtual circuit using tag inside it"
- "Virtual circuit (VC) is set up ahead of time"

Bu şemada A'ya iki host bağlıdır: H1 (Process P1) ve H3 (P3). İkisi de H2'deki P2 ile haberleşir. Slayttaki tablolar şöyledir; her satırda giriş hattı ve giriş etiketi (In: Line, Tag), çıkış hattı ve çıkış etiketi (Out) vardır:

| Router | Giriş hattı | Giriş etiketi | Çıkış hattı | Çıkış etiketi |
|---|---|---|---|---|
| A | H1 | 1 | C | 1 |
| A | H3 | 1 | C | 2 |
| C | A | 1 | E | 1 |
| C | A | 2 | E | 2 |
| E | C | 1 | F | 1 |
| E | C | 2 | F | 2 |

Tablodan okunan (ara adım eklendi): H1'den 1 etiketiyle gelen paketler A'dan C'ye 1 etiketiyle, C'den E'ye 1 etiketiyle, E'den F'ye 1 etiketiyle gider. H3 de A'ya 1 etiketiyle gelir; ama A-C hattında 1 etiketi zaten H1'in bağlantısına ayrıldığı için A bu bağlantıyı C'ye 2 etiketiyle gönderir. İki bağlantı aynı A-C-E-F yolunu izler, ama etiketleriyle birbirinden ayrılır.

Slayt notuna göre bu model telefon ağına benzer. Paketler tam adres değil, etiket taşır; etiketin yalnız bir link üzerinde tekil olması yeterlidir ve her routerda gelen etiket giden etikete yeniden yazılır. Sanal devre, bu etiket eşlemesi bütün yol boyunca kurularak oluşturulur; sonra paketler bu yol üzerinden gönderilir, hepsi aynı yolu izler ve sırayla varır.

> **Ek bilgi (derste anlatılmadı):** Etiketlerin her linkte yeniden yazılabilmesi, her routerın etiket alanını yalnız kendi hatları için yönetmesini sağlar; ağ genelinde tekil bir numara dağıtmaya gerek kalmaz. MPLS gibi teknolojiler bu etiket değiştirme fikrini büyük olasılıkla bugün de kullanır.

## 10. Datagram ve Sanal Devre Karşılaştırması

Hocalar bu konuları farklı örneklerle anlattıklarını, karşılaştırma tablosunun ise hepsini güzelce toparladığını söylediler. Slayttaki tablo (ekrandan, 01:10:00):

| Konu | Datagram ağı | Sanal devre ağı |
|---|---|---|
| Circuit setup (devre kurulumu) | Gerekmez | Gerekir |
| Addressing (adresleme) | Her pakette tam kaynak ve hedef adresi | Her pakette kısa bir VC numarası |
| State information (durum bilgisi) | Routerlar bağlantılar hakkında durum bilgisi tutmaz | Her VC, routerda bağlantı başına tablo alanı gerektirir |
| Routing (yönlendirme) | Her paket bağımsız yönlendirilir | Yol VC kurulurken seçilir; bütün paketler onu izler |
| Effect of router failures (router arızasının etkisi) | Çökme sırasında kaybolan paketler dışında yok | Arızalı routerdan geçen bütün VC'ler sonlanır |
| Quality of service (hizmet kalitesi) | Zor | Her VC için önceden yeterli kaynak ayrılabiliyorsa kolay |
| Congestion control (tıkanıklık kontrolü) | Zor | Her VC için önceden yeterli kaynak ayrılabiliyorsa kolay |

### 10.1 Devre kurulumu ve yönlendirme

Datagramda devre kurulumu gerekmez; paketler birbirinden bağımsız aktarılır ve her paket için karar yeniden verilir: Bu paket hangi bağlantı üzerinden ilerleyecek? (Burada cihazın birden fazla bağlantısı olduğu varsayılır.) Sanal devrede ise kurulum yapılmalıdır ki bütün paketler aynı yoldan aynı şekilde aktarılabilsin.

### 10.2 Adresleme

Mektup örneğine dönelim: Her mektubun üzerine gönderici ve alıcı yazılır. Datagram ağında da paketler bağımsız yönlendirildiği için her pakette göndericinin ve alıcının kim olduğu bilgisi olmak zorundadır; yoksa paketin hangi yöne gideceği bilinmez. Bunun bir bedeli vardır: Adres bilgisi kaç byte ise o kadar bilgiyi her pakete gömmek gerekir. Sanal devrede ise pakete yalnız bir etiket basılır; bu çok daha küçük bir bilgidir.

### 10.3 Durum bilgisi

Datagramda her paket bağımsız yönlendirildiği için router paketi bir çıkışa gönderdiği anda onu unutur; başka hiçbir şeyle ilgilenmez. Sanal devrede ise önceden bir devre kurulur. Bu devrenin ayakta durması için her routerda hangi yoldan gelenin hangi yola gideceğini gösteren bir bağlantı tablosu vardır; bir tür eşleme (linkleme) yapılır ve paketler tanımlayıcılarına göre bu tabloya uygun çıkış yollarına yönlendirilir. Demek ki bütün routerlarda giriş yollarıyla çıkış yollarının ilişkilendirildiği bir yapı vardır; yani durum (state) bilgisi tutulur.

### 10.4 Router arızasının etkisi

Bir router çöker ya da devre dışı kalırsa:

- **Datagramda:** O anda routerda bekleyen, çıkış yollarına gönderilmeyi bekleyen paketler kaybolur. Başka bir etkisi yoktur.
- **Sanal devrede:** O routerdan geçen sanal devrelerin bağlantısı kopar. Alternatif yol yoktur, bütün paketler aynı yol üzerinden gitmek zorundadır; bu yüzden sanal devre parçalanmış, otomatik olarak sonlanmış olur.

### 10.5 Hizmet kalitesi (QoS)

Hizmet kalitesi bir zamanlar biraz "keyfe keder" görünse de bugün inanılmaz önemlidir. Çünkü ağı artık yalnız e-posta yazışması ya da belge indirmek için kullanmıyoruz; sesli ve görüntülü görüşme yapıyoruz. Sesin ve görüntünün kalitesi, eşzamanlı gitmesi ve rahatsız etmeyecek bir gecikmeyle gitmesi önemlidir. Bunların hepsi birlikte değerlendirildiğinde **quality of service**, yani verilen servisin kalitesi denir.

Datagramda her paket diğerlerinden bağımsız, ayrı bir yoldan gidiyorsa bu kuralları işletip kaliteyi istenen sınırlar içinde tutmak çok zordur. Sanal devrede ise kurulum sırasında "bu bağlantı üzerinden ses ya da görüntü aktaracağız; kabul edebileceğimiz en fazla gecikme bu, sahip olmamız gereken en az bant genişliği bu" denilebilir. Servis sağlayıcı da "bunu veririm, karşılığında şu ücreti ödersin" der. Yani sanal devrede kaliteyi yönetmek daha kolaydır.

### 10.6 Tıkanıklık kontrolü

Congestion, tıkanıklık demektir. Tıkanıklığın oluşması ve oluştuğunda çözülmesi açısından iki yaklaşım farklıdır.

**Sanal devrede** tıkanıklık oluşma ihtimali çok düşüktür, yanlış bir planlama yapılmadıysa neredeyse yoktur. Çünkü kaynak, bildirilen trafik parametrelerine göre ayrılır. Servis sağlayıcı bu parametrelere uyulmasını zorlar: Bağlantı noktasındaki arayüzü filtreleyerek kullanıcıyı bu parametrelere sıkıştırabilir. Kullanıcı taahhüt ettiğinden fazla trafik göndermeye kalkarsa tıkanıklık kullanıcının kendi tarafında oluşur, yani paket dışarı çıkamaz; ağın geri kalanında bir şey olmaz. Alternatif olarak sağlayıcı fazla trafiğe izin verip karşılığında daha yüksek ücret de isteyebilir.

**Datagramda** ise tıkanıklık çok kolay oluşur. Hocanın deyimiyle burası "vahşi batı"dır: Her paket her yoldan gidebilir, herkesin paketi her yerden geçebilir. Paketlerin birbirine göre önceliği ya da sırası servis sağlayıcıların umurunda değildir, çünkü paketler birbirinden bağımsız işlenir. Bir kabul kontrolü (admission control) yoktur; bu yüzden kapasitenin üzerinde trafiğin bulunma ihtimali her zaman vardır ve kontrolü zordur.

Ama tıkanıklığı **çözmek** açısından tablo tersine döner. Datagram ağında tıkanıklığı çözmek çok kolaydır: Router yeniden başlatılır, paketler otomatik olarak kaybolur; ne girişte ne çıkışta bekleyen paket kalır. Sanal devrede ise tıkanıklık varsa çok ciddi bir sorun var demektir: Servis sağlayıcı taahhüdünün dışında bir hata yapıyordur ya da servisi alan taraf ağı taahhüt dışı kullanıyordur. Sanal devrede oluşan tıkanıklığı çözmek datagrama göre çok daha zordur.

### 10.7 Deadlock benzetmesi

Hocalar tıkanıklığı işletim sistemlerindeki deadlock konusuna benzetti. Deadlock için şunlar yapılabilir: oluşmasını önlemek (avoidance), oluşunca çözmeye çalışmak ya da "bana ne" deyip devam etmek. Tıkanıklıkta tümüyle "bana ne" denilemez. Ama tıkanıklığın oluşmasını engellemeye çalışmak da tıkanıklığa yol açabilecek şeylerden biridir; çünkü ek yük getirir ve kapasiteyi azaltır.

> **Ek bilgi (derste anlatılmadı):** Tıkanıklık kontrolü kitabın ağ katmanı bölümünde ayrı bir başlıktır (Congestion Control); bu derste yalnız datagram ile sanal devre karşılaştırması bağlamında değinildi. Ayrıntıları routing algoritmalarından sonra ele alınacaktır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:50:35): Store-and-forward şemasında A'dan gelen paketi tamamen alan C routerı, paketi hangi linkten göndereceğine nasıl karar verir?

> **Cevap:** Çeşitli metriklere göre: hedefe yakınlık, hatların maliyeti, hatların doluluğu ya da bant genişliği kapasitesi. ISP'ler arasında (IXP noktalarında) geçiş maliyeti, şirket politikası ve gizlilik gibi kısıtlar da karara girer.

**Soru 2** (derste sözlü, 00:58:05): Datagram şemasında 4 numaralı paket A-B-D üzerinden gidiyor. D'den sonra hangi yolları izleyebilir?

> **Cevap:** Bir sorun olmazsa D'den E'ye, E'den F'ye gider. D'den C'ye, C'den E'ye, oradan F'ye de gidebilir. Derste bir katılımcının belirttiği gibi E'den D'ye, oradan A'ya geri de dönebilir; yani döngü oluşabilir ve bunun önlenmesi gerekir.

**Soru 3** (derste sözlü, 01:07:12): Mektup örneğinden gidersek her mektubun üzerine ne yazarız? Bu, datagram ağında adreslemeye nasıl yansır?

> **Cevap:** Gönderici ve alıcı. Datagram ağında paketler bağımsız yönlendirildiği için her pakette tam kaynak ve hedef adresi bulunmalıdır. Sanal devrede ise pakete yalnız kısa bir VC etiketi basılır.

**Soru 4** (derste sözlü, 01:09:03): Bir router çöker ya da devre dışı kalırsa datagram ağında ve sanal devre ağında ne olur?

> **Cevap:** Datagramda yalnız o anda o routerda bekleyen paketler kaybolur. Sanal devrede o routerdan geçen bütün sanal devreler sonlanır, çünkü bütün paketler aynı yolu izlemek zorundadır ve alternatif yol yoktur; bağlantının yeniden kurulması gerekir.

## Dersin Toparlaması

Bu ilk derste ağ katmanının neden var olduğu ve temel tasarım kararları ele alındı. Ağ katmanı, link katmanının tek atlamalık iletimini birden fazla link ve router üzerinden uçtan uca iletime genişletir. Bunu store-and-forward packet switching ile yapar: Mesaj paketlere bölünür, her router paketi tamamen alıp saklar ve uygun çıkış hattına iletir. Ardından iki temel servis modeli incelendi. Connectionless (datagram) modelde her paket tam hedef adresi taşır ve bağımsız yönlendirilir; paketler farklı yollardan gidip sırasız gelebilir. Connection-oriented (sanal devre) modelde yol önceden kurulur, paketler kısa etiketlerle aynı yoldan gider ve routerlar bağlantı başına durum bilgisi tutar. Karşılaştırma tablosu bu iki modeli devre kurulumu, adresleme, durum bilgisi, yönlendirme, arıza etkisi, hizmet kalitesi ve tıkanıklık kontrolü açısından özetledi.

Bir sonraki konu, kendi içinde geniş bir başlık olan routing algoritmalarıdır. Bu derste değinilen döngü ihtimali, yönlendirme tablolarının değişmesi ve Distance Vector Routing gibi kavramlar orada ayrıntılı işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
