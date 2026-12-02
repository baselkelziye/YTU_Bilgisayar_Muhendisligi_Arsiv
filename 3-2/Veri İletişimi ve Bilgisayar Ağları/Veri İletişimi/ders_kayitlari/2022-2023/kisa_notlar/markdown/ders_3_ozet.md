# Ders 3 Çalışma Özeti

## Genel Konular

- Ağlarda iki temel yapı: yayımlamalı ve anahtarlamalı
  - Yayımlamalı (broadcast) yapı paylaşılan bir iletim ortamına dayanır ve yerel alan ağlarında kullanılır. Ethernet, Token Ring, Token Bus ve 802.11 (Wi-Fi) bu gruptadır.
  - Anahtarlamalı (switched) yapıda veri, ağı oluşturan ara düğümler (node) üzerinden atlayarak bir uçtan diğerine iletilir. Birbirinden uzak sistemleri bağlamak için geniş alan ağlarında tercih edilir (ekrandan, 00:05:00).
  - Cihaz sayısı arttığında her cihazı birbirine bağlamak (mesh) pahalı ve verimsizdir; yıldız ya da yol (bus) topolojisinde ise cihaz başına kapasite düşer ve mesafe sınırı ortaya çıkar.
- Devre anahtarlama (circuit switching)
  - İletişim kuracak iki düğüm arasında, ara düğümler kullanılarak doğrudan bir hat (devre) kurulur. Örnek: eski telefon santrallerinde görevlinin atlama kablolarıyla hattı santralden santrale bağlaması.
  - Üç aşama: bağlantı kurulması, veri iletimi, bağlantının sonlandırılması. Sonlandırmada devreye dahil olan herkes bundan haberdar olmalı ve ayırdığı kapasiteyi boşaltmalıdır.
  - Bağlantı kurulurken yol seçimi bir kritere göre yapılır: istenen bant genişliği, gecikme, jitter gibi hizmet kalitesi (QoS) ölçütleri ve hatlarda kalan kapasite.
  - Dial-up, ISDN ve ADSL gibi hizmetlerde en azından yerel döngü (local loop) kısmında devre anahtarlama vardır.
- Uzay bölmeli (space division) devre anahtarlama
  - Telefon şebekeleri için tasarlanmış anahtarların genel adıdır; en yaygın türleri crossbar (çapraz çubuk) ve çok kademeli (multistage) anahtarlardır (ekrandan, 00:25:00).
  - Crossbar, N giriş hattını M çıkış hattına bağlar; her kesişim noktasında bir anahtarlama elemanı (transistör) vardır, toplam $N \times M$ eleman gerekir.
  - Tam kapasitede bile aynı anda en çok N eleman kullanılır; kullanım oranı $N/(N \times M)$ kadardır.
  - Çok kademeli anahtar, crossbar'ların kademeli bağlanmasıyla kurulur; eleman sayısını azaltır ve iki uç arasında alternatif yollar sağlar (ekrandan, 00:30:00).
- Zaman bölmeli (time division) anahtarlama
  - Hattın kullanım süresi slotlara bölünür ve slotlar kullanıcılara atanır.
  - Statik atamada söyleyecek bir şeyi olmayan kullanıcının slotu boşa gider; dinamik atamada slota adres bilgisi eklenmesi gerekir.
  - Time Slot Interchange (TSI) birimi, belleği olan basit bir cihazdır; slotları tamponlayıp sıralarını değiştirebilir.
- Melez anahtarlama
  - Zaman ve uzay aşamaları art arda kullanılarak düğüm sayısı ve gecikme azaltılır: TST, TSST, STTS (ekrandan, 00:35:00).
- Kontrol sinyalleşmesi
  - Devre anahtarlamalı ağlarda bağlantının kurulması, yönetilmesi ve sonlandırılması için kullanılır. Abone-santral, santraller arası ve santral-yönetim merkezi arasında yapılır (ekrandan, 00:40:00).
  - Görevleri: çevir, meşgul ve çalma seslerinin verilmesi; tuşlanan numaranın santrale aktarılması; bağlantının kurulamadığı ya da sonlandırıldığı bilgisinin iletilmesi; aranan telefonun çaldırılması; faturalama bilgisinin aktarılması; trunk hatlarının durumu hakkında rotalama ve bakım bilgisi; hata bulma bilgisi; özel amaçlı cihazların (uydu kanalı kullananlar) kontrolü.
  - Kanal içi (in-channel) sinyalleşme: kontrol sinyalleri veriyle aynı kanalda taşınır. Band içi (in-band) türünde ses bandıyla aynı frekanslar, band dışı (out-of-band) türünde aynı kanalın ayrı bir frekans aralığı kullanılır.
  - Ortak kanal (common channel) sinyalleşmesi: kontrol ayrı bir kanaldan taşınır; örnek ISDN'deki B ve D kanalları.
- Paket anahtarlama (packet switching)
  - Bilgisayar trafiği patlamalıdır (bursty); sabit bant ayıran devre anahtarlama bu trafiğe uygun değildir.
  - Ücretlendirme bağlantı süresine değil gönderilen veri miktarına göredir; trafik patlamalarına ek kapasite sağlanabilir; değişen durumlara uyarlanabilir (adaptive) (ekrandan, 00:45:00).
  - Fikir, merkezi hiyerarşik telefon ağının bir düğüm kaybında parçalanması sorunundan doğmuştur (Baran's Network, ARPANET): mesh'e yakın bağlantı ve dinamik yönlendirme.
- Datagram yaklaşımı
  - Posta sistemine benzer: paketin ulaşması için çaba gösterilir, ama paketlerin gönderildikleri sırada varacağının garantisi yoktur (ekrandan, 00:55:00).
  - Her paket ara düğümlerde o anki duruma göre farklı yoldan gidebilir; her düğümde güncel bir rota tablosu ve paket başında gönderen ile alıcı adresi gerekir.
  - TCP/IP'de IP katmanı paket anahtarlamalıdır; TCP sanal bağlantı kuran bağlantı yönelimli bir protokoldür, UDP (User Datagram Protocol) ise teslim garantisi vermez.
- Yönlendirme (routing) ve rota tabloları
  - Rotalama algoritmaları proaktif ya da reaktif olabilir; ölçüt maliyet, atlama sayısı, gecikme ya da bant genişliği olabilir. Proaktif yöntem bağlantı bilgilerini periyodik olarak toplayıp güncel tutar.
  - Classful adreslemede adres aralığı konum hakkında ipucu verir ama adres blokları verimli kullanılamaz; subnet mask ile bölme yapılınca rota tablosu büyür, bu yüzden adresler toplanır (aggregation).
- Zahiri devre (Virtual Circuit, VC)
  - Veri yine paketlerle iletilir, ama gönderici ile alıcı arasında bir kereye mahsus, altyapının o anki durumuna göre sanal bir devre kurulur ve bütün paketler aynı yolu izler (ekrandan, 01:00:00).
  - Anahtarlamalı (switched, SVC) ve sabit (permanent, PVC) olarak iki alt gruba ayrılır.
- Paket büyüklüğünün başarıma etkisi
  - Her pakette başlık (header) ve kullanıcı verisi vardır. Paketler küçüldükçe iletilen toplam bilginin büyük bir kısmı başlığa gider.
  <!-- BELİRSİZ: Bu bölümün grafiği (X-A-B-Y yolu üzerinde farklı paket boyları) kareler arasında yok; ayrıntılar altyazıdan alındı. -->
- Devre ve paket anahtarlamanın karşılaştırılması (ekrandan, 01:05:00)
  - Bağlantı kurulumu, rota belirleme, adres bilgisi, sıralı iletim ve değişen ağ durumlarına uyum başlıklarıyla karşılaştırıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Anahtarlama, veri iletişimi dersinin (ikinci katmana kadar) asıl kapsamında değildir
  - Ağ katmanı ve üstü ayrı bir derste işlenir; burada katmanlar arası bağlantıları oturtmak için genel hatlarıyla ele alındı.
- Crossbar'ın asıl sorunu maliyet ve boşa harcanan eleman sayısıdır
  - $N \times M$ eleman bulundurulur ama herhangi bir anda en çok N tanesi kullanılır; M büyüdükçe yatırımın çoğu atıl kalır.
- Statik zaman bölmeli atamanın dezavantajı
  - Yalnız bir kullanıcının verisi varsa, iki slot kullanmak için arada diğer kullanıcıların boş slotlarını beklemek zorundadır.
- Devre anahtarlamada bir düğüm bozulursa devre kopar
  - Paket anahtarlamada yalnız o düğümün tamponundaki paketler kaybolur, sonraki paketler başka yollardan gider.
- Virtual circuit kavramını bilmek yeterli
  - SVC ve PVC ayrıntıları ileriki ağ teknolojileri dersine bırakıldı.

## Kısa Tekrar Notları

- Yayımlamalı yapı: paylaşılan ortam, LAN. Anahtarlamalı yapı: ara düğümler, WAN.
- Devre anahtarlama aşamaları: kurulum, iletim, sonlandırma.
- Crossbar eleman sayısı $N \times M$; aktif kullanım oranı $N/(N \times M)$.
- 15x15 örneği: tek crossbar $15 \times 15 = 225$ eleman, çok kademeli yapı $3 \cdot 5 \cdot 2 + 2 \cdot 3 \cdot 3 + 3 \cdot 2 \cdot 5 = 78$ eleman (slayt ve hoca 255 dedi, doğrusu 225).
- Çok kademeli yapılarda istatistiksel olarak elemanların yaklaşık %25'i kullanılır.
- TSI: tamponla slot sırasını değiştiren cihaz. Melez yapılar: TST, TSST, STTS.
- Sinyalleşme türleri: kanal içi (band içi, band dışı) ve ortak kanal (ISDN B/D kanalları).
- Paket anahtarlama: veri miktarına göre ücret, patlamalı trafiğe uygun, uyarlanabilir.
- Datagram: her paket bağımsız yönlenir, sıra garantisi yok, her pakette adres gerekir.
- Virtual circuit: paketler önceden belirlenen tek bir sanal yoldan gider; SVC ve PVC.
- Küçük paket: başlık yükü oranı artar.
- Karşılaştırma: devre anahtarlamada kurulum gecikmesi var ama sonra sabit gecikme, adres gerekmez, sıra korunur; paket anahtarlamada ilk paket hemen gider, jitter oluşur, adres gerekir, sıra bozulabilir (TCP alıcı tamponda sıralar), ağ değişikliklerine uyum daha iyidir.

## Detaylı Açıklamalar

- Anahtarlama neden gerekli?
  - İki cihaz noktadan noktaya bağlanabilir. Cihaz sayısı arttıkça herkesi herkese bağlamak (mesh) maliyetlidir. Merkezi bir noktaya ya da ortak bir yola bağlamak ise cihaz başına kapasiteyi düşürür ve mesafeyi sınırlar. Anahtarlamalı ağ bu sorunu ara düğümlerle çözer: A'dan Z'ye giden veri, önce C'ye, sonra T'ye, X'e ve Z'ye atlayarak gidebilir.
- Devre anahtarlama örneği (ekrandan, 00:20:00)
  - Slayttaki bulut, bir servis sağlayıcının iç ağını temsil eder. Bağlantılar: A-1, 1-2, 1-3, 2-4, 2-5, 3-4, 3-6, 4-6, 5-6, 5-B, 6-C. A'dan B'ye 1-2-5, 1-3-4-2-5 ya da 1-3-6-5 gibi farklı yollarla gidilebilir.
  - Her düğüme birden çok abone bağlıdır. Abonelerin trafiği yukarı doğru (uplink) daha yüksek kapasiteli trunk hatlarla taşınır ve bu hatlar TDM ya da FDM gibi çoğullama teknikleriyle paylaşılır.
  - Yol seçimi, gelen trafiğin istediği bant genişliği (ör. 1 Mbit) ve gecikme/jitter sınırları ile hatlarda daha önce kurulmuş bağlantılardan kalan kapasiteye bakılarak yapılır. Bir hattın kalan kapasitesi yetmiyorsa başka hat denenir.
  - Telefon benzetmesi: ahizeyi kaldırıp çevir sesini alırsınız, numarayı çevirirsiniz, bu sırada anahtarlama yapılır, karşı taraf çalar ve kabul ederse veri (ses) iletimi başlar. Ayrılan kapasitenin yalnız bir kısmını kullansanız da devre sizindir.
- Crossbar ve çok kademeli anahtar
  - Crossbar'ı N satır ve M sütundan oluşan bir ızgara gibi düşünün; her kesişimde bir anahtar vardır. Bütün girişler aynı anda aktif olsa bile en çok N bağlantı kurulur.
  - Çok kademeli yapıda 15 giriş üç tane beşli gruba bölünür. Birinci kademede üç tane $5 \times 2$, ortada iki tane $3 \times 3$, son kademede üç tane $2 \times 5$ crossbar kullanılır: $30 + 18 + 30 = 78$ eleman (ekrandan, 00:30:00). Aradaki elemanlardan biri bozulsa bile alternatif yol kaldığı için anahtarlama sürebilir.
  - Melez yapılar, örneğin bin girişli büyük anahtarlarda eleman sayısını tek tür çoğullamaya göre çok daha fazla düşürür.
- Zaman bölmeli anahtarlama ve TSI
  - Saf TDM'de A, B, C, D'den gelen bilgi geldiği sırayla hatta çıkar. Sıranın değişmesi gerekirse (ör. C ve D öne geçecekse) TSI, A ve B'yi tampona alır, önce C ve D'yi, sonra A ve B'yi çıkarır.
- Kontrol sinyalleşmesi
  - Santral-yönetim merkezi sinyalleşmesi genelde hat kapasitesi, cihaz durumu ve performans gibi telemetri bilgilerini taşır. Trunk hatlarının, üzerinden konuşma geçmese bile çalışıp çalışmadığı sinyalleşmeyle denetlenir.
  - Band dışı sinyalleşme, ses iletimi yokken de kontrol bilgisi gönderebilir; band içinde ise kontrol bilgisinin gitmesi için ses kanalının kullanılması gerekir. Ortak kanal sinyalleşmesinde her kanalın özel bir görevi olduğundan bağlantı kurma ve kontrol işleri hızlanır.
- Paket anahtarlamanın doğuşu
  - Telefon ağı hiyerarşiktir (orijinalinde beş seviye): mahalle santrali bir üst santrale, o bir üstüne bağlanır. Bu yapı yerel yıldızlardan oluştuğu için üst seviyedeki bir santralin bozulması ağı en az iki parçaya böler. 1960'larda bu sorunu çözmek için Baran'ın fikrine dayanan, cihazları mesh'e yakın bağlayan ve yönlendirmeyi dinamik yapan bir yaklaşım ortaya çıktı; ARPANET ve internet bu fikirle gelişti.
  - Paket anahtarlamada yönlendirme kararı paket düğüme ulaştığında, dinamik olarak verilir. Bir yöndeki hat çalışmıyorsa ya da orada tıkanıklık (congestion) varsa paket başka yöne yollanabilir.
- Datagram adının kaynağı
  - Posta, telefon, telgraf (telegram) hizmetlerine benzetme yapılır: telgrafta yazı, burada veri gönderilir; bu yüzden datagram denir. Telgraf farklı şehirler üzerinden gidebildiği gibi datagramlar da o anki duruma göre farklı yollardan gidebilir.
- Rota tablosu ve adres toplama
  - Yönlendirici, her bağlantısının gecikme gibi bilgilerini periyodik olarak güncel tutar ve rota tablosunda saklar. Her adres için ayrı kayıt tutmak çok büyük bellek ister; bu yüzden adresler toplanır. Benzetme: bir köye giderken önce ilin, sonra ilçenin yolunu sorarsınız; yüzlerce adres tek bir kayıtta tutulabilir.
- Karşılaştırmanın ayrıntısı
  - Devre anahtarlamada iletimden önce bağlantı kurulumu beklenir, sonra ek gecikme olmaz. Paket anahtarlamada ilk paket hemen gider, ama her paket ayrı yönlendirildiği için varış zamanları değişir; paket gecikmesindeki bu değişime jitter denir.
  - Devre anahtarlamada kaynak ve hedef belli olduğu için adres gerekmez; paket anahtarlamada her pakette adres gerekir. Devre anahtarlamada ilk çıkan paket ilk varır; paket anahtarlamada sıra bozulabilir ve TCP alıcı tarafta tamponla paketleri sıralayıp uygulama katmanına verir.
  - Bir düğüm bozulduğunda devre kopar ve yeniden kurulmalıdır ("iki nokta arasındaki ip kopar"); paket anahtarlamada o düğümdeki paketler kaybolur ama sonrakiler başka yoldan gider ("sıraya dizilmiş çocuklardan biri ayrılınca topu başkası üzerinden atmak").

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
