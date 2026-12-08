# Ders 9 Çalışma Özeti: Ağ Güvenliğine Giriş: Katmanlı Mimari, Ethernet ve ARP, IP, TCP/UDP ve DNS

## Genel Konular

- Web güvenliğinden ağ güvenliğine geçiş
  - Oturum yönetimine (session management) geçmeden önce ağ güvenliğine giriş yapılır; çünkü web güvenliği uygulama katmanındadır ve uygulama katmanı alttaki taşıma ve ağ katmanlarından hizmet alır.
  - Alt katmanların zafiyetleri doğrudan uygulamanın güvenliğini etkiler. Bu ders kavramları tanıtır; saldırıların ayrıntısı sonraki derste işlenir.
- İnternet ve temel kavramlar
  - Küçük harfli "internet", herhangi bir protokolle ağların birbirine bağlanmasıdır (internetworking). Büyük harfli "Internet", ağların TCP/IP protokol takımıyla bağlandığı yapıdır.
  - Internet, bağlı hostlar arasında paketleri **best-effort** (elinden gelenin en iyisi) iletir: paketler kaybolabilir, gecikebilir, farklı yollardan gidebilir, çoğullanabilir (ekrandan, 00:10:00).
  - Paket = başlık (header, ağın kullandığı üst bilgi) + yük (payload, taşınan kullanıcı verisi). Her hostun bir IP adresi vardır. Router'lar paketi hedef adrese göre bir sonraki atlamaya (hop) gönderir.
- Ağ protokolleri: sözdizimi ve anlam
  - Sözdizimi (syntax): başlıkta hangi ofsette hangi alanın olduğu, alanın uzunluğu, mesajların biçimi ve sırası.
  - Anlam (semantics): alanın ne anlama geldiği, mesaj alınca/gönderilince ya da zamanlayıcı dolunca ne yapılacağı.
  - Örnek olarak 8 baytlık bir başlık gösterilir: Source Port (16 bit), Destination Port (16 bit), Length, Checksum (ekrandan, 00:15:00).
- Katmanlı mimari (5 katmanlı model)
  - Physical: bitlerin elektrik, ışık ya da radyo sinyaline çevrilmesi.
  - Data Link: doğrudan bağlı iki düğüm arasında çerçeve (frame) aktarımı, yani bir sonraki hop'a gitme.
  - Network: çok sayıda hop üzerinden paketin hedefe yönlendirilmesi.
  - Transport: arada atlamalar yokmuş gibi uçtan uca bir akış (stream) sunar; port numaralarıyla çoğullama/çözme (multiplexing/demultiplexing) yapar.
  - Application: uygulamanın kendisi (ör. HTTP) (ekrandan, 00:20:00).
  - Katmanlama, derste daha önce görülen görev ayrılığı (separation of duty) ve bölmelendirme (compartmentalization) ilkesinin bir uygulamasıdır.
  - 7 katmanlı OSI modelindeki session ve presentation katmanlarının işleri TCP/IP'de uygulama katmanına kalır; bu standartlaşmayı zorlaştırır ve her uygulamada farklı zafiyetlere yol açabilir.
  - "Dar bel" (narrow waist): üstte çok sayıda uygulama, altta çok sayıda bağlantı teknolojisi (hücresel, Wi-Fi, Ethernet; bakır, fiber, radyo) vardır; ortada tek protokol olarak IP durur.
- Kapsülleme (encapsulation)
  - Üst katmanın paketi, alt katmanın paketinin yüküne konur: HTTP isteği TCP başlığıyla, o da IP başlığıyla, o da Ethernet başlığıyla sarılır (matruşka benzetmesi) (ekrandan, 00:25:00).
  - Katmanlara göre adlar: mesaj (uygulama), segment (taşıma), paket (ağ), frame (veri bağlantı). TCP/IP literatüründe hepsine genelce "paket" denir; hangisi kastedildiği bağlamdan anlaşılır.
- Ethernet
  - En yaygın bağlantı katmanı protokolü; günümüzde Ethernet Type II çerçevesi kullanılır (ekrandan, 00:30:00).
  - Çerçeve: hedef MAC (6 bayt), kaynak MAC (6 bayt), EtherType (2 bayt) = 14 baytlık MAC başlığı; veri 46-1500 bayt; CRC checksum 4 bayt. Çerçeve boyu 64-1518 bayt.
  - EtherType değerleri: 0x0800 IPv4, 0x0806 ARP, 0x86DD IPv6.
  - MAC adresleri evrensel olarak benzersiz olmalıdır; en azından aynı yerel ağda tekrar edemez.
  - Yayın (broadcast) Ethernet'i: herkes aynı kabloya bağlıdır, her çerçeveyi herkes duyar, yalnız MAC adresi uyan alır. Sorunları: çakışma nedeniyle düşük performans ve mahremiyetin olmaması (dinlenebilirlik).
  - Anahtarlanmış (switched) Ethernet: switch hangi portta hangi MAC'in olduğunu trafikten öğrenir ve çerçeveyi yalnız ilgili porta iletir. Tanımadığı hedef ya da bütün bitleri 1 olan yayın adresi için çerçeveyi bütün portlara gönderir.
  - `ifconfig` çıktısı örneği: mtu 1500, IPv4 ve IPv6 adresi, 48 bitlik Ethernet adresi, txqueuelen 1000, RX/TX paket ve bayt sayıları, düşürülen paketler (ekrandan, 00:35:00).
- ARP (Address Resolution Protocol)
  - Yerel ağda IP adresi bilinen hostun MAC adresini bulmak için yayın yapılır: "IP adresi şu olan cevap versin." Yalnız o IP'ye sahip host cevap vermelidir.
  - ARP paketi Ethernet Type II çerçevesine konur; minimum çerçeve boyunu tamamlamak için değeri 0 olan dolgu (padding) baytları eklenir.
  - ARP güvenliği: yerel ağdaki her host ARP isteği ve cevabı gönderebilir, yani başka bir host olduğunu iddia edebilir (ARP spoofing). Saldırgan A ve B arasındaki trafiği kendi üzerinden geçirir: ortadaki adam (MitM) (ekrandan, 00:40:00).
  - Büyük ağlarda yayının yayılması zaman alır; merkeze yakın bir saldırgan gerçek hosttan önce cevap verebilir. Sorgulayan ilk cevabı kabul eder, sonra gelen gerçek cevabı yok sayar.
- IP adresleme ve IPv4 başlığı
  - IPv4 32 bit, bayt bayt ve noktayla yazılır. IPv6 128 bit, 16 bitlik gruplar hâlinde ve iki nokta üst üsteyle yazılır.
  - IPv6'da art arda gelen sıfır grupları `::` ile kısaltılır; bu yalnız bir kez yapılabilir, yoksa kaç grubun nerede kısaltıldığı belirsiz kalır.
  - IPv4 başlığı alanları: Version, IHL, Type of Service, Total Length, Identification, Flags, Fragment Offset, TTL, Protocol, Header Checksum, Source Address, Destination Address, seçenekler (ekrandan, 00:45:00). Bütün değerleri gönderen host doldurur.
  - Parçalama (fragmentation): bir segment tek pakete sığmazsa aynı Identification değerli, farklı Fragment Offset'li paketlere bölünür.
  - TTL (8 bit): her hop'ta bir azalır, sıfıra inen paket ağdan atılır; paketin ağda sonsuza kadar dolaşmasını önler.
  - Protocol alanı (8 bit) yükte hangi protokolün taşındığını gösterir. Header Checksum yalnız başlığı korur, yükü değil.
  - IHL 4 bayt birimiyle sayar; standart başlık 20 bayt olduğu için IHL = 5 ve başlığın ilk baytı 0x45'tir.
  - IP seçeneklerinde güvenlik seçenekleri tanımlıdır ama neredeyse hiç kullanılmaz; bunun yerine IPsec geliştirilmiştir.
- IP güvenliği
  - Yönlendirme yalnız hedef adrese göre yapılır; router'lar kaynak adresi doğrulamaz. İstemciye doğru kaynak IP'yi yazacağı konusunda güvenilir.
  - Ethernet kartına sıradan kullanıcı da erişebildiği için, başlıkları kendisi oluşturan biri (ya da Libnet gibi bir kütüphane) herhangi bir kaynak IP ile paket gönderebilir (ekrandan, 00:50:00).
  - Sonuçları: servis engelleme (DoS) saldırıları ve tek paketle yapılabiliyorsa anonim bulaşma (infection).
  - IP yalnız yönlendirme, parçalama/birleştirme ve TTL'e dayalı hata bildirimi yapar; sıralama, yeniden gönderim, yük checksum'u, onay ve güvenlik sağlamaz.
- BGP olayı: Pakistan Telekom ve YouTube (2008)
  - Pakistan Telekom, ülkede YouTube'u engellemek için YouTube adres bloğunun bir parçasını (208.65.153.0/24) kendi sunucusuna yönlendiren bir BGP duyurusu yaptı. PCCW bu duyuruyu doğrulamadan iletti, duyuru bütün dünyaya yayıldı ve YouTube erişilemez oldu (ekrandan, 00:55:00).
  - Ders, protokolün böyle bir kullanıcı hatasına karşı bile önlem içermediğini vurgular; BGP sonradan güçlendirilmiştir.
- Taşıma katmanı ve portlar
  - Port numarası, hosttaki hangi uygulamayla konuşulacağını belirler; "ağdaki process ID" gibi düşünülebilir.
  - Bilinen portlar: 80 HTTP, 443 HTTPS, 25 SMTP, 67 DHCP, 22 SSH, 23 Telnet. Servis bilinen bir portta değilse ağ katmanında erişilse bile taşıma katmanında erişilemez.
- UDP
  - Bağlantısız, istek-cevap yapısında; her veri tek pakette ve paketler birbirinden bağımsızdır. Başlık 8 bayt: Source Port, Destination Port, Length (16 bit, en çok 65535), Checksum (ekrandan, 01:00:00).
  - Hızdan yararlanıp kaybı da fark etmek isteyen uygulama, sıra numarası ve zaman damgasını kendisi ekler (gerçek zamanlı akış/video protokolleri).
- TCP
  - Bağlantı tabanlıdır (telefon görüşmesi benzetmesi), güvenilir ve sıralı bir bayt akışı sağlar, tıkanıklığa göre kendini ayarlar.
  - Başlık 20 bayt: portlar, Sequence Number, Acknowledgment Number, Offset, bayraklar (C E U A P R S F), Window (16 bit), Checksum, Urgent Pointer (ekrandan, 01:05:00).
  - Window: onay beklemeden gönderilebilecek veri miktarı. Urgent pointer: Ctrl+C gibi verinin öbür veriden önce işlenmesi.
  - Onaylar bayt tabanlıdır; alıcı beklediği bir sonraki sıra numarasını gönderir. 401-403 alınınca ACK 404; 404 (4 bayt) ve 408 (3 bayt) alınınca ACK 411.
  - Üçlü el sıkışma: SYN (seq=100), SYN-ACK (seq=200, ack=101), ACK (seq=101, ack=201). Bağlantıyı her zaman istemci başlatır.
  - Kapatma dört mesajla yapılır (FIN, ACK, FIN, ACK), çünkü çift yönlü iletişim iki ayrı tek yönlü akıştır; FIN_WAIT, CLOSE_WAIT, TIME_WAIT gibi bekleme durumları gecikme ve kayıplara karşı zaman aşımı içindir (ekrandan, 01:10:00).
  - RST (reset) biti bağlantıyı sonlandırır.
- TCP'ye yönelik tehdit fikirleri
  - Sahte IP ile bağlantı kurmak için sunucunun sıra numarasını tahmin etmek gerekir; sıra numarası düzgün rastgele ise şans $1/2^{32}$'dir. Zafiyet sıra numarası üretiminde aranır.
  - Sahte RST göndermek için port numaraları ve pencere içinde kalan bir sıra numarası yeterlidir; pencere 16 bit olduğundan kabul edilebilir aralık geniştir ve servis portları bilindiği için saldırı kolaylaşır.
- DNS (Domain Name Service)
  - İsimleri IP adreslerine çevirir; telefon rehberi benzetmesi. Hiyerarşik ve yetki devredilebilir (delegatable) bir isim alanıdır: root, edu, stanford, cs, www (ekrandan, 01:15:00).
  - Kayıtlar metin tabanlı bir veritabanıdır. `dig` ya da `nslookup` ile sorgu yapılır; cevap yetkili (authoritative) name server'ları da gösterir.
  - 13 kök (root) name server vardır, A'dan M'ye adlandırılır, IPv4 ve IPv6 adresleri sabittir.
  - Yük çok olduğu için olumlu ve olumsuz cevaplar önbelleğe alınır; önbellekte kalma süresi saniye cinsinden TTL'dir (ör. 86400 s = 1 gün). Olumsuz cevapların önbelleklenmesi daha çok sorun doğurabilir.
  - DNS paketi UDP üzerinden gider; 12 baytlık başlıkta 16 bitlik rastgele Query ID cevabı sorguya bağlar. Dört bölüm: questions, answers, authority, additional records (ekrandan, 01:20:00).
  - Özyinelemeli (recursive) sorgu istenebilir; sunucu reddedebilir ve cevap yerine yetkili sunucu adlarını ve bunların adreslerini (additional/glue kayıtları) gönderebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Web güvenliği ağ güvenliğinden ayrılamaz
  - Uygulama katmanı taşıma ve ağ katmanlarına dayandığı için bu katmanların zafiyetleri uygulamaya taşınır.
- IP'de kaynak adres doğrulanmaz
  - Router'lar yalnız hedef adrese bakar; sıradan bir kullanıcı bile sahte kaynak IP'li paket üretebilir. Bu DoS saldırılarının temelidir.
- ARP ile ortadaki adam
  - ARP cevaplarının doğrulanmaması, yerel ağdaki herhangi bir hostun trafiği kendi üzerinden geçirmesine izin verir.
- Protokoller kullanıcı hatasına bile dayanıklı değildi
  - Pakistan-YouTube olayında tek bir yanlış BGP duyurusu YouTube'u dünya çapında erişilemez yaptı.
- DNS neden UDP üzerinden çalışır
  - UDP ile bir sorgu bir cevap, toplam 2 paket. TCP ile 3 (el sıkışma) + 2 + 4 (kapatma) = 9 paket; verim 2/9, yaklaşık yüzde 22'ye düşer. Günde milyarlarca sorgu olduğu için UDP tercih edilir.
  - Bedeli: soru ve cevap tek UDP paketine sığmalıdır. Küçük sorguya büyük cevap (ör. DNSSEC'te 30 bayta 3-4 KB) gelmesi, sahte kaynak adresle birleşince yükseltme (amplification) saldırısına yol açar.
- Sıra numaralarının tahmin edilebilirliği
  - TCP bağlantı kurma ve RST saldırılarında kilit nokta sıra numarasıdır; sonraki derste ayrıntılı işlenecektir.

## Kısa Tekrar Notları

- Internet best-effort'tur: kayıp, gecikme, sıra bozulması ve çoğullanma olabilir.
- 5 katman: Physical, Data Link, Network, Transport, Application. IP "dar bel"dir.
- Mesaj, segment, paket, frame; TCP/IP'de hepsine "paket" denir.
- Ethernet Type II: 14 bayt başlık + 46-1500 bayt veri + 4 bayt CRC = 64-1518 bayt.
- EtherType: 0x0800 IPv4, 0x0806 ARP, 0x86DD IPv6.
- ARP: IP'den MAC bulma; doğrulama yok, ARP spoofing ile MitM mümkün.
- IPv4 başlığı 20 bayt, ilk bayt 0x45; TTL her hop'ta 1 azalır.
- Router kaynak IP'yi denetlemez; sahte kaynak IP kolaydır (Libnet).
- UDP: bağlantısız, 8 bayt başlık. TCP: bağlantılı, güvenilir, 20 bayt başlık.
- TCP ACK = beklenen bir sonraki bayt numarası. El sıkışma 3, kapatma 4 mesaj.
- Sıra numarası tahmini şansı $1/2^{32}$; RST saldırısında pencere sayesinde aralık genişler.
- DNS: hiyerarşik, devredilebilir; UDP üzerinde; Query ID 16 bit; olumlu ve olumsuz önbellekleme, TTL.
- DNS'i TCP ile yapmak verimi 2/9'a düşürür; büyük cevaplar yükseltme saldırısına açıktır.

## Detaylı Açıklamalar

- **Neden ağ güvenliği?** Web güvenliği uygulama katmanında yer alır. Katmanlı yapıda her katman alttakinden hizmet alır ve onun nasıl çalıştığıyla ilgilenmez. Bu, görev ayrılığı açısından iyidir, ama güvenlik açısından üst katmanın güvenliği alt katmanların güvenliğinden bağımsız düşünülemez. Bu yüzden oturum yönetiminin web tarafına geçmeden önce ağ katmanlarının sağladığı ve sağlamadığı güvenceler incelenir.

- **Kapsülleme ve adlandırma:** HTTP isteği TCP'ye verilir, TCP başlığı eklenir; bu segment IP'ye verilir, IP başlığı eklenir; paket Ethernet'e verilir, Ethernet başlığı ve CRC eklenir. Her katman gelen paketin başlığına bakarak ne yapacağına karar verir. Klasik ağ terminolojisinde bunlar sırayla mesaj, segment, paket ve frame adını alır; TCP/IP dokümantasyonunda hepsine "paket" denir.

- **Ethernet çerçeve boyu:** MAC başlığı 6 + 6 + 2 = 14 bayt, sonda 4 baytlık CRC vardır; toplam ek 18 bayttır. En küçük veri 46 bayt olduğundan en küçük çerçeve 18 + 46 = 64 bayt, en büyük veri 1500 bayt olduğundan en büyük çerçeve 1500 + 18 = 1518 bayttır (ekrandan, 00:30:00). Kısa ARP paketleri bu yüzden sıfır dolgu baytlarıyla 64 bayta tamamlanır.

- **Yayın ve anahtarlanmış Ethernet:** Kalın bir koaksiyel kabloya herkesin bağlı olduğu yayın Ethernet'i, herkesin aynı anda konuştuğu bir odaya benzer: gürültü yüzünden tekrarlar gerekir, birim zamanda aktarılan veri düşer ve ikili konuşmalar herkes tarafından duyulur. Anahtarlanmış Ethernet'te her hostun switch'te ayrı bir portu vardır; switch arabellek ve işlemciyle çalışan akıllı bir cihazdır ve MAC-port eşleşmesini trafikten öğrenir. Bu yapı daha çok kablo ve daha pahalı cihaz ister ama performansı ve mahremiyeti artırır. Mahremiyet için tek başına yeterli değildir.

- **ifconfig örneği:** Arayüzde mtu 1500, IPv4/IPv6 adresleri ve 48 bitlik MAC adresi görülür. RX yaklaşık 1,4 milyar paket (1,7 TB), TX yaklaşık 1,16 milyar paket (6,0 TB), alımda 73 düşürülmüş paket vardır (ekrandan, 00:35:00). Hoca bayt cinsinden aradaki yaklaşık 3-4 katlık asimetriyi, alınan paketlerin çoğunun onay (acknowledgement) paketi olmasına bağlar. Yerel ağda Ethernet paket kaybı açısından çok güvenilirdir; metro/geniş alan ya da kablosuz uygulamalarda durum değişir.

- **ARP ve ortadaki adam:** IP adresi bilinip MAC adresi bilinmeyen host için bütün bitleri 1 olan MAC adresine yayın yapılır. Ağ büyüdükçe switch'ler ağaç yapısında seviyelendirilir ve yayının uçlara ulaşması zaman alır. Merkeze yakın bir saldırgan, sorgulanan IP kendisinin olmadığı hâlde kendi MAC adresiyle daha önce cevap verir; sorgulayan ilk cevabı alıp gerçek cevabı yok sayar. Böylece A'dan B'ye giden trafik E (saldırgan) üzerinden geçer; E trafiği kopyalayabilir, değiştirebilir ya da hiç iletmeyebilir.

- **IPv6 kısaltması:** Art arda sıfır grupları yalnız bir kez `::` ile kısaltılır. İki yerde kullanılsaydı, örneğin toplam beş sıfır grubunun 2+3 mü, 3+2 mi, 1+4 mü bölündüğü bilinemezdi. Derste gösterilen adreste `::` üç sıfır grubunun yerini tutar. <!-- BELİRSİZ: Örnek IPv6 adresi altyazıdan "2620:0:e00:b::53" gibi okunuyor; ilgili slayt karelerde yok. -->

- **IPv4 başlığı ve sahte kaynak adres:** Başlıktaki bütün değerleri gönderen host doldurur. Router'lar yalnız hedef adrese bakar; kaynak adres yalnız hedef için, cevabı nereye göndereceğini bilmek için önemlidir. Yapılar açıkça tanımlı olduğundan biri C'de struct'larla IP ve Ethernet başlıklarını kendisi oluşturup ağ kartına verebilir; Libnet bu işi kolaylaştırır. Ele geçirilmiş bir bilgisayardan, sahibi göndermediği hâlde farklı kaynak adreslerle kötü niyetli trafik üretilebilir.

- **TCP onay örneği:** Gönderen 401, 402, 403 numaralı baytları gönderir; alıcı ACK 404 döner. Sonra 404'ten başlayan 4 baytlık ve 408'den başlayan 3 baytlık iki segment gönderilir; ikisi de ulaşırsa ACK 411 döner. 404'teki segment kaybolursa alıcı ACK 404 döner; gönderen yalnız o segmenti yeniden yollar, alıcı elindeki 408-410 ile birleştirip ACK 411 döner. Hoca bunu seçici yeniden gönderime (selective repeat) benzetir.

- **Üçlü el sıkışma:** İstemci SYN ile kendi sıra numarasını (100) gönderir. Sunucu 100'ü aldığı için 101'i beklediğini (ack=101) ve kendi sıra numarasını (seq=200) bildirir. İstemci 200'ü aldığı için ack=201 ve seq=101 gönderir. Başlangıç numaraları rastgeledir, sonra sıralı ilerler.

- **DNS örnek sorgusu:** `www.unixwiz.net` adresi bir gTLD sunucusuna (c.gtld-servers.net) özyineleme isteğiyle sorulur. Sunucu özyineleme yapmadığını (recursion unavailable) bildirir, ama unixwiz.net'ten sorumlu iki name server'ın adını authority bölümünde, bilinen adreslerini additional bölümünde gönderir; böylece bir sorgu adımı atlanır. Bu cevaplar yetkili olmayan (non-authoritative) olarak işaretlidir; yetkili gelseydi doğrudan kullanılabilirdi. <!-- BELİRSİZ: Alan adları altyazıdan ("unixvis") tahmin edildi; ilgili slayt karelerde yok. -->

- **Ders sonrası not:** Hoca 00:15:34'te ekrandaki 8 baytlık başlığı "IP header'ından bir parça" diye tanıttı; alanlar (Source Port, Destination Port, Length, Checksum) UDP başlığına aittir (aynı şekil 01:00:00'daki UDP slaytında da var).
- **Ders sonrası not:** Altyazıda ARP'nin EtherType değeri "8060" diye geçiyor; doğrusu 0x0806'dır (ekrandan, 00:30:00).
- **Ders sonrası not:** Hoca IP Protocol alanının ARP de taşıyabileceğini söyledi; ARP IP içinde taşınmaz, doğrudan Ethernet çerçevesinde (EtherType 0x0806) taşınır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
