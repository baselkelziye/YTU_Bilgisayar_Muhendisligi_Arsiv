# Ders 1 Çalışma Özeti: Ağ Katmanına Giriş, Store-and-Forward, Datagram ve Sanal Devre

## Genel Konular

- Dersin kapsamı ve kaynak kitap
  - Ders, Tanenbaum ve Wetherall'ın *Computer Networks* kitabının 5. baskısını izler. Network layer (5. bölüm) ile başlanır, transport ve application katmanlarına devam edilir.
  - Ağ katmanı bölümünün konu başlıkları: Design Issues, Routing Algorithms, Congestion Control, Quality of Service, Internetworking, Network Layer of the Internet (ekrandan, 00:35:00).
  - Önce bir konunun teorik tarafı, sonra günümüzdeki pratik uygulaması incelenir. Tarihsel süreçte pek çok protokol denenmiş, sonunda TCP/IP küresel standart olmuştur.
- Katmanlı model ve ağ katmanının yeri
  - Physical ve link katmanları veri haberleşmesi (datakom) dersinin konusudur; bu derste bilindiği kabul edilir.
  - OSI modelinin 7 katmanı ve TCP/IP modelinin 4 katmanı bilinmelidir. Kitap session ve presentation katmanlarını atlar ve 5 katmanlı bir model kullanır: Application, Transport, Network, Link, Physical (ekrandan, 00:40:00).
  - Ders bu modelin üstteki üç katmanını (network, transport, application) ele alır.
- Ağ katmanının görevi
  - Slayttaki tanım: "Responsible for delivering packets between endpoints over multiple links" (ekrandan, 00:40:00).
  - Link katmanı iki nokta arasında tek atlamalı (single hop) iletim yapar. Ağ katmanı ise uçtan uca (end-to-end), birden fazla link ve birden fazla atlama üzerinden iletim yapar; topolojiyi genişletir.
- Design Issues başlıkları (ekrandan, 00:45:00)
  - Store-and-forward packet switching
  - Connectionless service: datagrams
  - Connection-oriented service: virtual circuits
  - Comparison of virtual-circuits and datagrams
- Store-and-forward ve packet switching
  - Store: Bir veriyi işleyebilmek için önce yerel belleğe (buffer) almak gerekir. Forward: Hedef burası değilse veri ağ üzerinden bir sonraki noktaya yönlendirilir.
  - Message switching: Mesajın tamamı adım adım (A'dan B'ye, B'den C'ye...) bir bütün olarak aktarılır.
  - Packet switching: Mesaj daha küçük, ağ açısından anlamlı parçalara (paketlere) bölünerek aktarılır.
  - Bir router, paketin tamamı kendisine gelmeden onu ileri göndermeye başlamaz. Paketin ilk 10 byte'ı geldiğinde iletim başlamaz; paket (örneğin 100 ya da 1000 byte) tamamlanınca iletilir.
- Topoloji, ISP, router ve host
  - Slayttaki şema: Host H1 üzerindeki Process P1, ISP ekipmanı içindeki A, B, C, D, E routerları üzerinden, LAN'daki F routerına bağlı H2 üzerindeki P2'ye paket gönderir (ekrandan, 00:50:00).
  - Router (yönlendirici), paketin hedefe aktarılmasından sorumlu olan ama paketin son noktası olmayan sistemdir. "Route" yol demektir; router gelen paketin hangi yoldan devam edeceğine karar verir.
  - ISP'nin routerları ve aralarındaki hatlar "subnet" olarak adlandırılır. Bu kullanım, ileride görülecek IP subnetting ile karıştırılmamalıdır.
  - H1 ISP'ye ait A routerına bağlanırken H2 gri alanın dışındaki F routerına bağlanır. Yani ağa bağlanırken ISP'nin cihazını da kendi cihazınızı (ör. evdeki modem) da kullanabilirsiniz.
  - Host: Üzerinde işletim sistemi bulunan, ağın aktif parçası olan ve ağ uygulamalarına "ev sahipliği" yapan bilgisayar sistemi.
- Yönlendirme kararı ve metrikler
  - Router, paketin tamamını aldıktan sonra hangi linkten göndereceğine metriklere göre karar verir: hedefe yakınlık, hattın maliyeti, hattın doluluğu ve bant genişliği.
  - ISP'ler birbirine IXP (Internet Exchange Point) noktalarında bağlanır. Farklı firmaların routerları arasında geçişin fiyatı farklı olabilir; şirket politikası ve gizlilik de yönlendirmeyi kısıtlayabilir.
  - Evdeki ADSL router'ın yönlendirmesi statik routing'dir; seçim yapılmaz. Port forwarding de bu statik yönlendirmenin parçasıdır.
- Ağ katmanı ve uygulamalar birer süreçtir
  - Ağ katmanı yalnız çağrılınca çalışan fonksiyonlardan oluşmaz. Hizmet istenmese bile routerlar arası kontrol mesajlaşması için süreçler (process) ve iş parçacıkları (thread) çalışır.
  - Web sunucusu, mail sunucusu, web istemcisi, sohbet istemcisi gibi ağ uygulamaları da birer süreçtir.
- Connectionless servis ve datagramlar
  - Benzetme: connectionless servis mektuba, connection-oriented servis telefona benzer.
  - "Datagram" kelimesi telegram'dan gelir. Telgrafta mesaj cümle cümle ("stop" ile bitirilerek) operatörden operatöre aktarılır; bu bir store-and-forward işlemidir, message switching değildir.
  - Slayt: "Packet is forwarded using destination address inside it; Different packets may take different paths" (ekrandan, 01:00:00).
  - Örnekte 1, 2, 3 numaralı paketler A-C-E-F yolunu izlerken 4 numaralı paket A-B-D üzerinden gider. Paketler sırasız (out of order) gelebilir, alıcı süreç bunları sıraya koymalıdır. Döngü (loop) oluşma ihtimali de vardır.
- Connection-oriented servis ve sanal devreler (virtual circuits)
  - Önce bağlantı kurulur (connection setup), yol adım adım belirlenir ve bütün paketler bu yoldan gider. Yol bozulursa yeniden kurulur.
  - Slayt: "Packet is forwarded along a virtual circuit using tag inside it; Virtual circuit (VC) is set up ahead of time" (ekrandan, 01:05:00).
  - Fiziksel devre eski telefon santrallerinde rölelerle kurulurdu; sonra elektronik anahtarlar ve çoklayıcılar geldi. Sanal devrede anahtarlama yazılımla, paketin başındaki tanımlayıcıya (identifier/tag) göre giriş kuyruğundan çıkış kuyruğuna aktararak yapılır.
- Datagram ve sanal devre karşılaştırması (ekrandan, 01:10:00)
  - Devre kurulumu, adresleme, durum bilgisi, yönlendirme, router arızasının etkisi, hizmet kalitesi (QoS) ve tıkanıklık kontrolü açısından iki yaklaşım karşılaştırılır (tablo Detaylı Açıklamalar'da).

## Hocanın Özellikle Vurguladığı Kısımlar

- Connectionless ve connection-oriented ayrımı
  - Bu ayrımın üzerinde çok durulacağı söylendi. Bugün neredeyse her şey connectionless (TCP/IP) üzerinden verilir, ama bu tek doğru yol değildir.
  - Her katmanın servisi ayrı değerlendirilir: IP ağ katmanında connectionless'tır, üstteki TCP connection-oriented'dır, alttaki data link katmanı kullanılan teknolojiye göre ikisinden biri olabilir.
- Eski yöntemleri öğrenmenin değeri
  - Kenara konmuş yöntemler yeni teknolojilerle yeniden denenir: RFID çıkınca ALOHA, sensör ağları çıkınca Distance Vector Routing yeniden gündeme gelmiştir ("history repeats itself").
  - Mühendis, karşılaştığı yeni bir problemde önce geçmişte benzer durumlara uygulanmış çözümlere bakar. Bu yüzden konunun tarihçesi de önemlidir.
- Store-and-forward
  - Paket tamamen alınıp belleğe yazılmadan ileri gönderilmez. Kavramlar başta ezberlense de kullanıldıkça doğallaşacaktır.
- Paketlerin farklı yollardan gidebilmesi
  - Avantaj: Trafikte alternatif yollar olması gibi, tıkanan yoldan kaçılabilir.
  - Dezavantaj: Paketler sırasız gelebilir ve döngü oluşabilir; döngü ihtimali şaka değildir, önlenmesi gerekir.
- Hizmet kalitesi (QoS)
  - Ağ artık yalnız e-posta ve dosya indirme için değil, sesli ve görüntülü görüşme için de kullanılıyor; bu yüzden gecikme ve eşzamanlılık günümüzde çok önemlidir.
- Tıkanıklık
  - Datagram ağında tıkanıklık çok kolay oluşur ("vahşi batı"), ama çözmesi kolaydır. Sanal devrede tıkanıklık zor oluşur, oluşursa ciddi bir sorun vardır ve çözmesi daha zordur.

## Kısa Tekrar Notları

- Ders kitabı: Tanenbaum & Wetherall, *Computer Networks*, 5. baskı; ağ katmanı 5. bölüm.
- Kitap 5 katmanlı model kullanır; ders üstteki üç katmanı işler.
- Ağ katmanı: birden fazla link üzerinden uçtan uca paket teslimi.
- Store-and-forward: paket tamamen alınır, saklanır, sonra iletilir.
- Message switching: mesajın tamamı her adımda bir bütün olarak aktarılır. Packet switching: mesaj paketlere bölünür.
- Router: paketin son noktası olmayan, yönünü belirleyen ara sistem. Host: ağ uygulamalarını barındıran, işletim sistemi olan sistem.
- ISP routerları ve aralarındaki hatlar "subnet" diye anılır (IP subnetting ile karıştırma).
- Yönlendirme metrikleri: hedefe yakınlık, maliyet, doluluk, bant genişliği; ISP'ler arasında maliyet ve politika da girer. ISP'ler IXP'lerde buluşur.
- Datagram (connectionless, mektup): her pakette tam hedef adresi; her paket bağımsız yönlendirilir; farklı yollar, sırasız varış, döngü ihtimali.
- Sanal devre (connection-oriented, telefon): önceden kurulum; pakette kısa VC etiketi; routerlarda bağlantı başına tablo girdisi (durum bilgisi); bütün paketler aynı yoldan.
- Router çökerse: datagramda yalnız o anda routerdaki paketler kaybolur; sanal devrede o routerdan geçen bütün VC'ler sonlanır.
- QoS ve tıkanıklık kontrolü: datagramda zor; sanal devrede her VC için kaynak önceden ayrılabiliyorsa kolay.

## Detaylı Açıklamalar

- **Ağ katmanının yeri.** Kitabın kullandığı 5 katmanlı modelde (Application, Transport, Network, Link, Physical) ağ katmanı link katmanının hemen üstündedir (ekrandan, 00:40:00). Link katmanı yalnız doğrudan bağlı iki nokta arasında tek atlamalık iletim sağlar. Ağ katmanı bu linkleri birleştirerek, aradaki routerlar üzerinden atlaya atlaya, kaynaktan hedefe uçtan uca iletim sağlar. Bunu store-and-forward mantığıyla yapar: her ara düğüm paketi önce belleğine alır, sonra uygun çıkış hattına gönderir.

- **Message switching ile packet switching farkı.** A'dan D'ye B ve C üzerinden bir mesaj gönderildiğini düşünelim. Mesajın tamamı önce B'ye, sonra tamamı C'ye, sonra tamamı D'ye aktarılıyorsa bu message switching'dir. Mesaj küçük paketlere bölünüp gönderiliyorsa packet switching'dir. Her iki durumda da bir düğüm, iletim birimini (mesaj ya da paket) tamamen almadan ileri göndermez. Telgraf örneğinde operatörler mesajı cümle cümle aktarır; her cümle "stop" ile biter ve bir sonraki operatöre iletilir. Bu yüzden telgraf, mesajın tamamını bekleyen message switching değil, cümle bazında çalışan bir store-and-forward düzenidir.

- **Store-and-forward şeması (ekrandan, 00:50:00).** Slaytta "Hosts send packets into the network; packets are forwarded by routers" yazar. ISP ekipmanı gri bir elips içindedir ve A, B, C, D, E routerlarını içerir. Bağlantılar: H1-A, A-B, A-C, B-D, C-D, C-E, D-E, E-F, F-H2 (F, LAN tarafındadır). A'dan C'ye giden bir paket gösterilir: C paketi tamamen aldıktan sonra hangi çıkış linkinden göndereceğine karar verir. Slayt notunda, paketi ağa gönderenin ve hedefte alanın host üzerinde çalışan bir süreç olduğu belirtilir.

- **Datagram ağı ve yönlendirme tabloları (ekrandan, 01:00:00).** Her paket içindeki hedef adresine bakılarak yönlendirilir. Slayttaki tablolar (Dest. = hedef, Line = çıkış hattı; "–" hedefin router'ın kendisi olduğunu gösterir):

  | Hedef | A (başta) | A (sonra) | C | E |
  |---|---|---|---|---|
  | A | – | – | A | C |
  | B | B | B | A | D |
  | C | C | C | – | C |
  | D | B | B | E | D |
  | E | C | D | E | – |
  | F | C | D | E | F |

  A'nın tablosu başta E ve F hedefleri için C'yi gösterirken sonradan değişir. Bu yüzden ilk paketler (1, 2, 3) A-C-E-F yolunu izlerken 4 numaralı paket A-B-D yolundan gider. Ders sonrası not: Slayt "A (sonra)" sütununda E ve F için D yazıyor; A ile D arasında doğrudan link olmadığı için kitaptaki şekilde bu satırlar büyük olasılıkla B'dir. Derste bu yolun D'den sonra E ve F'ye devam edebileceği, D'den C'ye dönüp oradan E'ye gidebileceği ve hatta döngü oluşabileceği konuşuldu. <!-- BELİRSİZ: Tabloların değerleri derste tek tek okunmadı; yalnız slayttan aktarıldı. -->

- **Sanal devre ağı ve etiket tabloları (ekrandan, 01:05:00).** Bu örnekte H1 (P1) ve H3 (P3) A'ya bağlıdır; ikisi de H2'ye (P2) gönderir. Her paket tam adres yerine kısa bir etiket (tag) taşır ve etiket her routerda yeniden yazılır. Slayttaki tablolar (giriş hattı, giriş etiketi → çıkış hattı, çıkış etiketi):

  | Router | Giriş (hat, etiket) | Çıkış (hat, etiket) |
  |---|---|---|
  | A | H1, 1 | C, 1 |
  | A | H3, 1 | C, 2 |
  | C | A, 1 | E, 1 |
  | C | A, 2 | E, 2 |
  | E | C, 1 | F, 1 |
  | E | C, 2 | F, 2 |

  H1 ve H3 ikisi de A'ya 1 etiketiyle gelir; A'da çakışmayı önlemek için H3'ün bağlantısı C'ye 2 etiketiyle gönderilir. Etiket yalnız bir link üzerinde tekil olmalıdır. Slayt notuna göre bu model telefon ağına benzer.

- **Karşılaştırma tablosu (ekrandan, 01:10:00).**

  | Konu | Datagram ağı | Sanal devre ağı |
  |---|---|---|
  | Devre kurulumu | Gerekmez | Gerekir |
  | Adresleme | Her pakette tam kaynak ve hedef adresi | Her pakette kısa VC numarası |
  | Durum bilgisi | Routerlar bağlantılar hakkında durum tutmaz | Her VC için routerda bağlantı başına tablo alanı |
  | Yönlendirme | Her paket bağımsız yönlendirilir | Yol VC kurulurken seçilir, bütün paketler onu izler |
  | Router arızasının etkisi | Çökme sırasında kaybolan paketler dışında yok | Arızalı routerdan geçen bütün VC'ler sonlanır |
  | Hizmet kalitesi | Zor | Her VC'ye önceden yeterli kaynak ayrılabiliyorsa kolay |
  | Tıkanıklık kontrolü | Zor | Her VC'ye önceden yeterli kaynak ayrılabiliyorsa kolay |

  Hocanın yorumları: Datagramda her mektuba gönderici ve alıcı yazıldığı gibi her pakete adres konur; sanal devrede yalnız bir etiket basılır, bu da daha az bilgi demektir. Sanal devrede kurulumda bant genişliği ve gecikme gibi gereksinimler önceden istenebilir ve servis sağlayıcı bunları karşılığında ücretle garanti eder; ama ayrılıp kullanılmayan bant genişliği boşa gider ve yeni bağlantıların kurulmasını engelleyebilir. Datagram ağında kabul kontrolü (admission control) olmadığı için tıkanıklık kolayca oluşur, ama router yeniden başlatılınca kuyruktaki paketler kaybolur ve tıkanıklık hemen çözülür. Sanal devrede taahhüt edilen trafikten fazlası gönderilirse servis sağlayıcı bunu filtreler; tıkanıklık kullanıcının çıkışında kalır, ağın geri kalanı etkilenmez.

- **Tıkanıklık ve deadlock benzerliği.** İşletim sistemlerindeki deadlock gibi tıkanıklıkla da üç tavır mümkündür: oluşmasını önlemek, oluşunca çözmek ya da yok saymak. Tıkanıklığı önlemeye çalışmak ek yük getirir ve kapasiteyi azaltır; bu yüzden kendisi de tıkanıklığa yol açabilir.

- **Ders sonrası not:** Hoca ALOHA'nın "1960'larda kullanılıp kenara atıldığını" söyledi; ALOHAnet büyük olasılıkla 1971'de Hawaii Üniversitesi'nde devreye girmiştir. Fikir aynıdır: eski bir yöntem RFID ile yeniden gündeme gelmiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
