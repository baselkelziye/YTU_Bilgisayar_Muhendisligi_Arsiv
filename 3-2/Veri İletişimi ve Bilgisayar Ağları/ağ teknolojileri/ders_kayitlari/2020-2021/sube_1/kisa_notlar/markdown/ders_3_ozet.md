# Ders 3 Çalışma Özeti: Ağ Katmanında Tıkanıklık Kontrolü (Congestion Control)

## Genel Konular

- Tıkanıklık (congestion) kavramı
  - Trafik sıkışıklığı benzetmesi: Yollara planlanan kapasitenin üstünde araç çıkınca hız düşer, gecikme artar, sonunda hareket durur. Bilgisayar ağında da aynısı olur.
  - Ağ katmanının görevi paketi topoloji içinde kaynaktan hedefe taşımaktır. Planlı bir topolojinin tasarımda belirlenmiş bir paket aktarım kapasitesi vardır; bu kapasite aşılınca paketler aktarılamaz, en kötü durumda hiçbir şey ilerlemez.
  - Tıkanıklık yalnız ağ katmanının sorunu değildir: link, network ve transport katmanlarının hepsinde önlem gerekir. Slayta göre tıkanıklığı ele almak network ve transport katmanlarının ortak sorumluluğudur; bu derste network tarafına bakılır (ekrandan, 00:15:00).
  - Link katmanı noktadan noktaya, network ve transport katmanları uçtan uca çalışır.

- Proaktif (preventive) ve reaktif yaklaşımlar
  - Proaktif: Tıkanıklık oluşmadan önce planlama ve önlem. Ağın kapasitesinin örneğin %70-80'inde kalınır; kalan %20-30'luk dilim boşta kalır.
  - Reaktif: Tıkanıklık oluştuktan sonra çözüm. Kapasite daha iyi kullanılır, ama aynı anda çok uygulamanın tepe trafiği üst üste binince tıkanıklık oluşur ve hızla müdahale gerekir.
  - Uygulamalar kaynak ayırırken en yüksek (tepe) trafiklerini beyan eder; tepe trafiği sürekli üretilmediği için ayrılan kapasitenin bir kısmı atıl kalır.
  - Ev interneti ve telefon servisleri ortalama yoğunluğa göre tasarlanır; doğal afet gibi herkesin aynı anda aradığı durumlarda sistem kilitlenir.

- Goodput ve tıkanıklık eğrisi (ekrandan, 00:30:00)
  - Throughput: sistemden geçen iş miktarı. Goodput: hedefe zamanında ulaşan yararlı paket miktarı.
  - Yatay eksen: sunulan yük (offered load, paket/s). Dikey eksen: goodput (paket/s). Kesikli çizgi ağın kapasitesidir.
  - Ideal: Kapasiteye kadar doğrusal artış, sonra kapasitede sabit kalma. Kayıp, hata ve yeniden gönderimler yüzünden gerçekte mümkün değildir.
  - Desirable response: Bir yere kadar doğrusal, sonra asimptotik olarak kapasiteye yaklaşan eğri. Tıkanıklık kontrolünün hedefi budur.
  - Congestion collapse: Önlem alınmazsa goodput düşer ve ağ çöker.
  - Onset of congestion (tıkanıklığın başlangıcı): Eğrilerin ayrıldığı bölge; kontrol bu bölgede yapılmalıdır.
  - Gecikmeden dolayı gönderici paketi kayıp sanıp yeniden yollar; paket aslında hâlâ yoldadır. Sonuç ağdaki paket sayısının artmasıdır.

- Yaklaşımların zaman ölçeği (ekrandan, 00:35:00)
  - Yavaştan (preventative) hızlıya (reactive): Network provisioning, traffic-aware routing, admission control, traffic throttling, load shedding.
  - Sola gidildikçe yöntem yavaş, sağa gidildikçe hızlı tepki verir.

- Network provisioning (ağın planlanması)
  - Giriş hatlarının toplam kapasitesinin çıkış hatlarınca karşılanabilmesi gerekir. Bu düzgün yapılmazsa ağ ömrü boyunca ciddi tıkanıklıklar yaşar; düzgün yapmanın bedeli maliyettir.
  - Layer 3 switch örneği: 48 adet 1 Gbit/s giriş portu (toplam 48 Gbit/s), 4 adet 10 Gbit/s uplink (en fazla 40 Gbit/s). Aradaki 8 Gbit/s'lik fark ancak bir süre bufferlanabilir. Uplinklerin bir kısmı kullanılırsa (10, 20, 30 Gbit/s) durum daha da kötüleşir.
  - Mühendislik işi, uygulamaların kaçının aynı anda, ne kadar süre tepe trafiği üreteceğini hesaplayıp maliyet ile tıkanıklık riskini birlikte optimize etmektir.

- Traffic-aware routing (ekrandan, 00:45:00)
  - Rotalar yalnız topolojiye göre değil trafiğe göre seçilir. Örnek: Batı ve doğu yarısı iki hatla bağlı (CF ve EI). CF yüklüyse batıdan doğuya trafik EI'ye alınır.
  - Sorun salınım (oscillation): Trafik EI'ye geçince EI dolar, tekrar CF'ye geçilir; sürekli rota güncellemesi, Dijkstra hesabı ve işlem yükü oluşur. Salınımın periyodu kısaysa (dakikalar) ciddi sorundur.
  - Alternatif: Bir yön için CF, diğer yön için EI. Ama iki hattın gecikmesi farklıysa gidiş ve dönüş süresi farklı olur; yolun gecikmesini simetrik varsayan üst katman yanlış hesaplar ve gereksiz yeniden gönderim olabilir.

- Admission control (ekrandan, 00:50:00)
  - Yeni trafik yükü ancak ağın yeterli kapasitesi varsa kabul edilir. Örneğin uygulamanın karakteristiğine göre saniyede en fazla belli sayıda paket kabul edilir.
  - Sanal devre (virtual circuit) gerektirir: Kapasiteyi bilmek için yol önceden bilinmelidir. Tıkanık düğümlerden kaçan bir A-B yolu seçilebilir.
  - Datagram (connectionless) ağda her paket farklı yoldan gidebildiği için uygulanması neredeyse imkânsızdır.

- Traffic throttling ve ECN (ekrandan, 00:55:00)
  - Tıkanan router, trafiği kaynağa doğru, paketlerin gidiş yönünün tersine yavaşlatmalıdır.
  - İleri yön (forward): Tıkanan router paketi işaretler (ECN, Explicit Congestion Notification), alıcı host bunu görüp kaynağa yavaşla sinyali döner. Uçtan uca bir çözümdür.
  - Geri yön (backward): Tıkanan router, geriye giden paketlere işaret koyar; önceki router yavaşlar ve kendinden öncekine iletir, böylece kaynağa kadar adım adım (hop-by-hop) gelir.
  - Ayrı paket gönderilmez; başlıkta bu iş için ayrılmış bit set edilir (piggybacking). Ayrı paket tıkanık ağa yeni yük bindirirdi.
  - Throttling için routerda buffer gerekir; bellek sınırlıdır.

- Load shedding (ekrandan, 01:05:00 ve 01:10:00)
  - Diğer yöntemler yetmezse router paketleri düşürür (gelmemiş sayar).
  - Choke paketi ("boğuluyorum" mesajı) tıkanık routerdan geriye gönderilir.
  - Link-by-link (hop-by-hop): Choke'u alan her router hemen yükü azaltır; rahatlama hızlıdır.
  - End-to-end: Choke kaynağa kadar gider, kaynak gönderim hızını düşürür; etkisi geç görülür ama tıkanıklığın asıl sebebini (fazla trafik üreten kaynak) hedefler.
  - Hangi paket düşürülür? Wine (şarap, eskisi makbul): Yeni gelenler düşürülür, dosya aktarımı için uygundur. Milk (süt, tazesi makbul): Eskiler düşürülür, video/canlı akış için uygundur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mühendislikte trade-off
  - Tıkanıklığı hiç yaşatmamak kapasiteyi boşa harcamak demektir; kapasiteyi tam kullanmak tıkanıklığı göze almak demektir. Arada ince bir denge vardır.
- Network provisioning mühendisliğin işidir
  - Kabloyu takmak herkesin işidir; eşzamanlı trafiği hesaplayıp maliyet ve tıkanıklık riskini birlikte optimize etmek mühendisin işidir.
- Tıkanıklığın temel sebebi
  - Bir uygulamanın öngörülenden fazla trafik üretmesidir. Kalıcı çözüm kaynağı yavaşlatmaktır; bu yüzden uzun vadede uçtan uca çözümler daha etkilidir.
- Sinyal için ayrı paket gönderilmez
  - ECN ya da benzeri bilgiler mevcut paketlerin başlığındaki özel bitlerle taşınır (piggybacking).
- Admission control ve throttling ilişkisi
  - Sanal devrede admission control ile trafik zaten baştan sınırlandığı için throttling'e gerek kalmamalıdır. Throttling datagram ağlarında rahatça uygulanır.

## Kısa Tekrar Notları

- Tıkanıklık: Sunulan yükün ağ kapasitesini aşması; kayıp, gecikme ve yeniden gönderim üretir.
- Goodput: Zamanında hedefe ulaşan yararlı paket miktarı.
- Eğriler: ideal, desirable response, congestion collapse; kontrol "onset of congestion" bölgesinde.
- Sıra (yavaş, önleyici → hızlı, tepkisel): provisioning, traffic-aware routing, admission control, traffic throttling, load shedding.
- Traffic-aware routing'in riski salınımdır.
- Admission control sanal devre ister; datagramda uygun değildir.
- ECN: Forward işaret uçtan uca, backward işaret hop-by-hop.
- Choke paketi: Tıkanık routerın geriye gönderdiği "boğuluyorum" mesajı.
- Link-by-link hızlı rahatlatır; end-to-end yavaş ama sebebi hedefler.
- Wine: yeniyi at (dosya aktarımı). Milk: eskiyi at (video).
- Admission control hem proaktif hem reaktif kullanılabilir; throttling ve load shedding ancak tıkanıklık varken uygulanır.

## Detaylı Açıklamalar

- Neden tıkanıklık olur?
  - Her uygulamanın trafiği zamanla dalgalanır. Çok sayıda uygulamanın tepe noktaları aynı anda örtüşünce toplam istek ağın aktarım kapasitesini aşar. Connection-oriented iletişimde onay zamanında gelmeyince gönderici paketi yeniden yollar; paket aslında yolda yavaş ilerliyordur. Bu yeniden gönderimler ağdaki paket sayısını daha da artırır ve kısır döngü oluşur. Eğrideki ideal davranış bu yüzden elde edilemez; anlık sıçramalar ağı denge noktasından çıkarır.
- Proaktif ve reaktif yöntemlerin konumu
  - Slayttaki eksende network provisioning en solda (en yavaş, önleyici), load shedding en sağdadır (en hızlı, tepkisel). Sağa gidildikçe müdahale sertleşir, çünkü congestion collapse'a yaklaşılmaktadır. Hoca, trafiğin "tıkalı ama akıyor" hâlinin tamamen durmaktan iyi olduğunu vurguladı. Çoğu zaman bu yöntemlerden birkaçı birlikte kullanılır.
- Traffic-aware routing'de salınım
  - Ağ, IS-IS ya da shortest path first gibi dağıtık bir link-state yönlendirme çalıştırıyorsa her rota değişikliği iki yarıdaki bütün routerlara güncelleme yayar ve her router Dijkstra'yı yeniden çalıştırır. CF ve EI arasında eşik aşıldıkça trafik ping-pong gibi gidip gelir; bu kare dalgaya benzer bir salınımdır. Routerların işlem gücü yönlendirme hesabına gider, aktarım performansı düşer.
- Admission control'ün konumu
  - Normalde uygulanmayıp tıkanıklık fark edilince devreye sokulursa reaktiftir; tıkanıklık olsun olmasın her uygulamaya baştan uygulanırsa proaktiftir. Eksenin ortasında durmasının nedeni budur.
- ECN ve piggybacking
  - Router, tıkanıklığı haber vermek için yeni paket üretmez; zaten o yöne giden paketin başlığındaki ayrılmış biti 1 yapar. "Piggyback" birinin sırtına binerek ilerlemek demektir. Bu bitler protokol başlıkları incelenirken ayrıca görülecektir.
- Load shedding'de hangi paketin atılacağı
  - Video izlerken sahnenin bir anı bozulsa da görüntü son kareden devam eder (analog yayındaki parazit benzetmesi); eski paketleri atmak sorun değildir (milk). Dosya aktarımında ise dosya aynı sırada ve eksiksiz aktarılmalıdır; eski paketler atılırsa zaten tekrar istenecekleri için durum kötüleşir, bu yüzden yeni paketler atılır (wine). Bu kararın uygulamanın türüne göre verilmesi gerekir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
