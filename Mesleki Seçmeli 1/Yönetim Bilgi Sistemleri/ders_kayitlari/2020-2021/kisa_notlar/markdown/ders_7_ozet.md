# Ders 7 Çalışma Özeti: Kurumsal Uygulama Mimarisi, Tedarik Zinciri Süreçleri ve Ara Sınav Öncesi Genel Tekrar

## Genel Konular

- Kurumsal uygulama mimarisi (Enterprise application architecture)
  - Piramit şeklinde gösterilen yapıda dikey dilimler fonksiyonel alanlardır: satış ve pazarlama, üretim, finans ve muhasebe, insan kaynakları (ekrandan, 00:05:00).
  - Bu dikey alanları yatay olarak saran iki elips vardır: solda tedarik zinciri yönetim sistemleri (SCM), sağda müşteri ilişkileri yönetim sistemleri (CRM). SCM tedarikçi ve iş ortaklarına, CRM müşteri ve dağıtıcılara bağlanır.
  - Dikey eksende ortadaki elips kurumsal sistemleri (Enterprise Systems) ve bilgi yönetim sistemlerini (Knowledge Management Systems, KMS) kapsar; bunlar alt, orta ve üst yönetim kademeleri arasında bilgi aktarımını sağlar.
  - Hoca bu şekle insan kaynakları (HR) sistemlerinin de ayrı bir parça olarak eklenebileceğini söyledi; ERP uygulamalarında HR da diğer modüllerle bütünleşiktir.
- Geleneksel yapı ile kurumsal sistemlerin farkı
  - Geleneksel yapıda her fonksiyonel alanın (üretim, finans, satış-pazarlama, insan kaynakları) ayrı bir bilgi sistemi vardır; iş süreçleri gerektikçe birbirinden bilgi alır ama sistemler ayrıdır (ekrandan, 00:10:00).
  - Kurumsal sistemlerde (ERP) ortada tek bir kurumsal sistem vardır ve bütün birimler buradan bilgi alır, buraya bilgi gönderir. Sistem kurum sınırı dışındaki tedarikçi ve müşterilerle iletişimi de kurar.
- ERP (Enterprise Resource Planning)
  - Bütün anahtar iş süreçlerinin iletişimini ve bütünleşmesini kurum seviyesinde sağlayan bilgi sistemidir; birçok iş sürecini modelleyip otomatikleştirir.
  - Genel ERP yazılımları olduğu gibi alana özgü (ör. tekstil gibi belirli üretim alanları için) ERP yazılımları da vardır.
  - Bir kurum hazır bir ERP'yi alıp kendine uyarlayabilir, kendine özgü bir ERP geliştirebilir ya da kendi alanına özgü hazırlanmış bir ERP'yi alıp daha kolay uyarlayabilir.
- Kurumsal yazılım (Enterprise Software) ve merkezi veri tabanı
  - Finans, muhasebe, insan kaynakları, üretim ve satış-pazarlama için bütün iş süreçlerinde kullanılacak veriyi sağlayan bütünleşik yazılım modülleri setidir.
  - Merkezde bir veri tabanı (Centralized Database) bulunur; her birim buraya veri gönderir ve buradan veri alır (ekrandan, 00:45:00).
- Kurumsal sistemlerin faydaları
  - Firma yapısı ve organizasyon: tek bir organizasyon yapısı.
  - Yönetim: firma bazında bilgi tabanlı yönetim süreçleri (alt, orta ve üst kademe).
  - Teknoloji: birimlere ayrı ayrı programlar yerine birleştirilmiş tek bir platform.
  - İşletmecilik: daha etkin işlemler ve müşteri yönelimli iş süreçleri.
- Tedarik zinciri (Supply Chain), tedarik zinciri yönetimi ve SCM sistemi
  - Tedarik zinciri: ürünlerin üretimi ve dağıtımı için kurumlar ve iş süreçlerinden oluşan ağ (ekrandan, 00:15:00).
  - Tedarik zinciri yönetimi: bir ürünün satın alınması, yapılması ve taşınmasındaki aktivitelerin birbirine sıkıca bağlanması.
  - SCM sistemi: üretim ve teslimatı en iyi hale getirmek için firma ile tedarikçiler arasındaki bilgi akışını otomatikleştiren sistem.
- Tedarik zincirinde akışlar: upstream ve downstream
  - Zincir: 3., 2. ve 1. kademe tedarikçiler → tedarikçi → üretici → dağıtıcı → perakendeci → müşteri (ekrandan, 00:20:00).
  - Soldan sağa doğru kapasite, envanter seviyesi, teslimat programı ve ödeme koşulları bilgisi akar; sağdan sola doğru siparişler, iade istekleri, tamir ve servis istekleri ve ödemeler akar.
  - Tedarikçi ve alt tedarikçilerden gelen kısım upstream (yukarı akış), ürün elde edildikten sonra dağıtım ve müşteri tarafı downstream (aşağı akış) olarak adlandırıldı.
- Bilgi sistemlerinin tedarik zinciri paydaşlarına sağladıkları
  - Ne kadar, ne zaman üretileceği, depolanacağı ve taşınacağına karar verme; siparişleri hızlı aktarma ve izleme; envanteri izleme ve yönetme; envanter, ulaşım ve depolama maliyetlerini azaltma; gönderileri izleme; gerçek müşteri talebine dayalı üretim planlama; tasarım değişikliklerini hızlı aktarma.
- İş birliğine dayalı ticaret (Collaborative commerce)
  - Firmanın extranet ya da özel ağı merkezde olmak üzere mühendisler (tasarım belgeleri), üretim (malzeme listeleri, talep tahminleri, sipariş durumu), satış-pazarlama (pazarlama koordinasyonu), müşteriler (siparişler, ürün değişiklik istekleri) ve tedarikçiler (stok yenileme, fiyat listeleri) iş birliği yapar (ekrandan, 00:25:00).
  - Ürün tasarımı ve geliştirme, servis ve destek, tedarik zinciri koordinasyonu, lojistik, satış desteği ve pazarlama kanallarının yönetiminde görülür.
- Müşteri ilişkileri yönetimi (CRM)
  - Var olan ve potansiyel müşterilerle ilişkiyi yönetir; hem işletmecilik hem teknoloji disiplinidir; satış, pazarlama ve servisteki bütün müşteri etkileşimlerini bilgi sistemleriyle koordine eder (ekrandan, 00:30:00).
  - Satış (telefon, web, alan, perakende satış), pazarlama (kampanya verisi, içerik, veri analizi) ve müşteri servisi (çağrı merkezi, web self-servis, alan servisi, kablosuz veri) bileşenleri vardır (ekrandan, 00:35:00).
  - Hedefler: müşterilerin birleşik görünümü, müşterilere tutarlı mesaj, uçtan uca müşteri bakımı, uzun vadeli müşteri ilişkileri, en iyi müşterilerin belirlenmesi.
- Bilgi yönetim sistemleri (KMS)
  - İş süreçlerini ve yönetim kararlarını desteklemek için firmadaki ilgili bilgi ve deneyimi toplar; belgeleri ve diğer dijital bilgi nesnelerini yönetir ve dağıtır (ekrandan, 00:40:00).
  - Rolü: bilgiyi toplamak, saklamak, dağıtmak ve karar alma ile planlamada uygulamak. Üst yönetimin kararlarını aşağıya, alt kademedeki bilgi birikimini yukarıya taşır.
- Tedarik zinciri süreçleri: Plan, Source, Make, Deliver, Return
  - Plan: kaynaklarla gereksinimleri dengelemek, tedarik zinciri planını işletmenin finansal planıyla uyumlu hale getirmek.
  - Source (kaynak elde et): tedarikçileri belirlemek, teslimatları planlamak, envanteri yönetmek.
  - Make (yap): üretimi planlamak, kalite ve performansı değerlendirmek, süreçteki işi yönetmek.
  - Deliver (dağıt): taşıyıcı seçmek, gönderilerin rotasını belirlemek, depoları yönetmek, müşterilere fatura kesmek.
  - Return (iade): iadeleri onaylamak, planlamak, almak ve iade kredisini (para iadesini) vermek (ekrandan, 01:20:00).
- Lojistik
  - Bir ürünün ya da hizmetin ulaştırılmasını etkileyen bütün faktörlerin planlanması ve kontrolüdür; yalnız araç ve güzergah seçimi değildir. Hizmet sektöründe de hizmetin ulaştırılması ve bunun altyapısı lojistiğe girer.
- Just-in-Time ve Bullwhip etkisi
  - Just-in-Time: parçaların tam ihtiyaç anında gelmesi ve bitmiş ürünlerin montaj hattından çıkar çıkmaz gönderilmesiyle envanteri en aza indiren planlama sistemi (ekrandan, 01:25:00).
  - Bullwhip etkisi: bir ürünün talep bilgisinin tedarik zincirinde bir halkadan diğerine geçerken bozulması (ekrandan, 01:25:00).
- Tedarik zinciri uygulamaları ve stratejileri
  - Tedarik zinciri planlama sistemleri talep tahmini üretir ve kaynak elde etme ile üretim planlarını geliştirir; talep planlaması bütün müşteri taleplerini karşılamak için ne kadar ürün yapılacağını belirler (ekrandan, 01:30:00).
  - İşlevsel (fonksiyonel) ürünlerde kâr marjı düşük ve talep tahmini kolaydır; yenilikçi (inovatif) ürünlerde kâr marjı yüksek ama talep tahmini zordur.
  - Push-based modelde üretim, envanter ve toptancı stoku tahminlere dayanır, müşteri ürünü rafta hazır bulur. Pull-based modelde müşterinin siparişi zinciri geriye doğru çeker; üretim ve ham madde alımı siparişe göre yapılır.
  - Faydalar: müşteriye hizmet ve yanıt vermede iyileşme, nakit kullanımında iyileşme, maliyette azalma.
- Ara sınav öncesi genel tekrar
  - Sistem kavramı, sistem karakteristikleri, sistem sınırı ve otomasyon sınırı, sistemsel düşünme, sistem analistinin bilgi ve becerileri, bilgi sistemi tipleri (TPS, MIS, DSS, EIS/ESS), fonksiyonel alanlara göre bilgi sistemleri ve kurumsal uygulamalar özetlendi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kurumsal sistemlerin temel farkı bütünleşmedir
  - Geleneksel yapıda her birimin ayrı sistemi vardı; ERP'de ortadaki tek sistem ve merkezi veri tabanı bütün birimlere hizmet verir. Hoca bunu ERP'nin bugün bütün firmalarda kullanılmasının nedeni olarak anlattı.
- Tedarik zinciri, yönetimi ve sistemi ayrı tanımlardır
  - Hoca üç tanımı ("tedarik zinciri nedir, tedarik zinciri yönetimi nedir, tedarik zinciri yönetim sistemi nedir") ayrı ayrı sorarak tekrar etti.
- Plan aşamasında iki denge vardır
  - Taleplerle kaynakların dengelenmesi ve tedarik zinciri planının işletmenin finans planıyla örtüştürülmesi.
- Make aşamasında kalite ve performans değerlendirmesi en önemli işlerdendir
  - Üretilen ürünlerin kalitesi ve üretim yapanların performansı bu aşamada izlenir.
- CRM hem işletmecilik hem teknoloji bilgisi ister
  - İşletmecilik tarafında satış, pazarlama, müşteri ilişkileri kavramları; teknoloji tarafında veri tabanı yönetimi, büyük veri, veri madenciliği ve yapay zeka uygulamaları gerekir.
- Dersin amacı işletmeyi anlamaktır
  - Hoca bu dersi, ileride yazılım geliştirilecek kurumların iç birimlerini ve oradaki işlemleri anlamak için açtığını; bilgi sistemi tipleri piramidi ve bu piramide benzer örnekler üretmenin bu yüzden önemli olduğunu söyledi.
- Tedarik zinciri modeli duruma göre seçilir
  - Push ya da pull yaklaşımlarından biri her zaman doğru değildir; iş alanına, ürüne ve ortama göre karar verilir.

## Kısa Tekrar Notları

- Kurumsal uygulama mimarisi: fonksiyonel alanlar (dikey) + SCM, CRM (yatay elips) + kurumsal sistemler ve KMS (dikey elips).
- ERP: anahtar iş süreçlerini kurum seviyesinde bütünleştiren, merkezi veri tabanlı bilgi sistemi.
- Kurumsal yazılım: finans, muhasebe, İK, üretim, satış-pazarlama için bütünleşik modüller seti.
- Merkezi veri tabanına giren veriler: finans (eldeki nakit, alacak hesapları, müşteri kredisi, gelir), İK (çalışılan saat, iş gücü maliyeti, iş becerileri), üretim (malzemeler, üretim programı, sevk tarihleri, kapasite, satın almalar), satış (siparişler, satış tahminleri, iade istekleri, fiyat değişiklikleri).
- Kurumsal sistemlerin faydaları dört başlıkta: organizasyon, yönetim, teknoloji, işletmecilik.
- Tedarik zinciri = kurumlar ve iş süreçleri ağı; tedarik zinciri yönetimi = satın al, yap, taşı aktivitelerinin bağlanması; SCM sistemi = firma ile tedarikçi arasındaki bilgi akışının otomasyonu.
- Upstream: tedarikçiler ve alt kademeler; downstream: dağıtım ve müşteri tarafı.
- Tedarik zinciri süreçleri: Plan, Source, Make, Deliver, Return.
- Lojistik: ürün ya da hizmetin ulaştırılmasını etkileyen bütün faktörlerin planlanması ve kontrolü.
- Just-in-Time: envanteri en aza indirmek için zamanında teslim.
- Bullwhip etkisi: talep bilgisinin zincir boyunca bozulması.
- Push: tahmine dayalı üretim; pull: siparişe dayalı üretim.
- İşlevsel ürün: düşük marj, kolay tahmin; yenilikçi ürün: yüksek marj, zor tahmin.
- CRM: satış, pazarlama, müşteri servisi; KMS: bilgiyi topla, sakla, dağıt, uygula.

## Detaylı Açıklamalar

- Kurumsal uygulama mimarisi şeklinde (ekrandan, 00:05:00) piramidin tabanında dört fonksiyonel alan yer alır. Piramidi yatay olarak kesen büyük elipsin solunda tedarik zinciri yönetim sistemleri, sağında müşteri ilişkileri yönetim sistemleri bulunur. Sol üstteki "Suppliers, Business Partners" SCM'ye, sağ üstteki "Customers, Distributors" CRM'ye ok ile bağlıdır. Ortadaki dikey elipste "Enterprise Systems" ve "Knowledge Management Systems" yer alır; elipslerin içinde birimler arasında çift yönlü "Processes" okları vardır. Hoca bu yapının, dikey boyutları uçtan uca, birinin bıraktığı yerden diğerinin başladığı şekilde birlikte çalıştırdığını anlattı. Kurumsal sistemler kurumun kuralları, yazışmaları ve temel işlemleri gibi iç yapıya ait süreç tanımlarını taşır; KMS ise günlük işlemlerde oluşan bilgiyi arşivleyip karar alma aşamasında kullanılabilir hale getirir.
- Geleneksel yapıyı gösteren şekilde (ekrandan, 00:10:00) üstte iş fonksiyonları (üretim, finans ve muhasebe, satış ve pazarlama, insan kaynakları), altta her birine ait ayrı bilgi sistemleri vardır; her ikisi "Business processes" oklarıyla bağlıdır. Solda kurum sınırının dışında tedarikçiler (Vendors), sağda müşteriler (Customers) durur. Kurumsal sistemlerde ise bu ayrı sistemlerin yerini ortadaki tek kurumsal sistem alır; CRM ve SCM gibi destek yazılımları da bu sisteme bağlanır.
- Merkezi veri tabanı şeklinde (ekrandan, 00:45:00) dört birim ortadaki veri tabanına çift yönlü oklarla bağlıdır. Hoca, her birimin gönderdiği bilginin diğer birimlerle de paylaşıldığını, böylece birimlerin aynı veriyi kullandığını vurguladı. Bu şekil, dersin başındaki mimarinin veri tabanı ve işlemler eklenmiş biçimidir.
- Tedarik zinciri şeklinde (ekrandan, 00:20:00) solda 3. kademe tedarikçilerden (küçük ham madde üreticileri) 2. kademeye, oradan 1. kademe tedarikçiye giden bir ağaç vardır. Firma görünürde tek bir tedarikçiyle çalışır ama o tedarikçinin de katmanları vardır. Bir öğrencinin sorusu üzerine hoca, bu şeklin genel bir akış olduğunu, üretim firması ile başka tipte bir firmada zincirin farklı olacağını belirtti.
- Tedarik zinciri süreçleri şeklinde (ekrandan, 01:20:00) Plan oku bütün süreci kapsayacak şekilde üstte durur. Source, Make ve Deliver soldan sağa sıralanır; Return oku ters yöne, Deliver'dan geriye doğru gider. Hoca Deliver aşamasında taşıyıcının dış firma mı yoksa firmanın kendi taşımacılığı mı olacağına, hangi güzergahın kullanılacağına ve gönderime kadar ürünün tutulacağı deponun yönetimine karar verildiğini anlattı. Return aşamasında iade kararı verildiğinde paranın geri ödenmesi de bu sürecin parçasıdır.
- Just-in-Time yaklaşımında amaç depo maliyetini ve envanteri en aza indirmektir: tedarik edilen ham madde tam zamanında üretime girer, üretilen ürün toplama alanında mümkün olduğunca az bekletilip bir sonraki aşamaya geçer. Hoca, tedarik zincirinin şekline karar verirken talep bilgisinin bir aşamadan diğerine nasıl aktarılacağının önemli olduğunu söyledi; bullwhip etkisi bu aktarımdaki bozulmayı anlatır. <!-- BELİRSİZ: Hoca bullwhip etkisini ayrıca açıklamadı; altyazıda "valvip/bavip etkisi" diye geçiyor, tanım ekrandan alındı. -->
- Push-based modelde üretici, önceki yılların, dönemlerin ve diğer bölgelerin satışlarına göre tahmin yapar; envanter ve toptancı stoku bu tahminlere göre oluşturulur ve müşteri ürünü rafta hazır bulur. Pull-based modelde müşteri sipariş verir, sipariş bilgisi stok ve depo üzerinden üreticiye gider, üretici de siparişe göre ham madde alır. Hoca bu iki model dışında da (ör. şubeler arası aktarma) tedarik zinciri modelleri uygulandığını söyledi.
- Genel tekrar bölümünde sistem tanımı hatırlatıldı: girdi, çıktı, ortam ve bileşenlerden oluşan, birbiriyle ilişkili elemanların bir hedefe yönelik bir araya gelmesi. Sistem sınırı ve otomasyon sınırı şekli (ekrandan, 02:00:00) en dışta sistemi çevreleyen ortamı, içinde sistemin elle yürüyen kısmını, onun da içinde otomatikleştirilmiş kısmını gösterir. Hoca bunu üniversite örneğiyle açıkladı: üniversitenin çevresi ortamdır, üniversite sistemdir, öğrenci ve personel bilgi sistemleri otomasyon kısmıdır.
- Sistem analistinin teknik bilginin yanında işletmecilik bilgisine (kurum yapısı, iş tipleri, aktörler, strateji, kurum kültürü) ve insan ilişkileri becerilerine sahip olması gerekir. En önemli kişiler arası beceri açık ve etkin iletişimdir; analist insanların nasıl düşündüğünü, öğrendiğini, değişime nasıl tepki verdiğini, nasıl iletişim kurduğunu ve nasıl çalıştığını anlamalıdır. Görüşme yapma, dinleme, gözlem, yazılı ve sözlü sunum ve ekip çalışması da gerekli becerilerdir (ekrandan, 02:05:00).
- Bilgi sistemi tipleri piramidinde (ekrandan, 02:10:00) TPS günlük ve rutin işlemleri daha hızlı ve doğru yapar (ör. bordro sistemi); MIS farklı TPS'lerden gelen veriyle orta yönetime rapor üretir (ör. satış yönetimi); DSS analitik modellerle karar desteği verir (ör. satış bölge analizi) ve veri boyutu bir Excel tablosundan büyük veriye kadar uzanabilir; EIS/ESS üst yönetime iç ve dış veriyle grafik ağırlıklı destek sağlar (ör. 5 yıllık satış trend tahmini). Hoca DSS'den çıkan bilginin üst yönetim bilgi sistemine aktarılabildiğini de belirtti. Birimler tek başına çalışmaz; ör. sipariş doldurma işleminde satış, muhasebe ve üretim arasında bilgi geçişi olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
