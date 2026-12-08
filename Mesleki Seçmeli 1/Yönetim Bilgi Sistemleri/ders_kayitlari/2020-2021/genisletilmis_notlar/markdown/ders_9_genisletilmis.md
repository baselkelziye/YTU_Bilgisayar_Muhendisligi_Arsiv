# Ders 9 Genişletilmiş Notu: Müşteri İlişkileri Yönetimi (CRM), Analitik CRM ve Kurumsal Bütünleşme Eğilimleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kurumsal uygulamalar içinde CRM'nin yeri
- 2. CRM, PRM ve temas noktası
- 3. Müşteri verisinin kaynakları
- 4. Çapraz satış, üst satış ve paketleme
- 5. CRM yazılımının yetenekleri
- 6. Operasyonel ve analitik CRM
- 7. Kaçan müşteri oranı (churn)
- 8. Müşteri sadakati yönetimi ve pazar bölümlendirme
- 9. Analitik CRM veri ambarı
- 10. CRM'nin faydaları, zorlukları ve metrikleri
- 11. Kurumsal bütünleşme eğilimleri: servis platformu, BPM ve kurumsal portal
- 12. Kurumsal sistem mimarisi ve kurumsal sistemlerin faydaları
- 13. Tedarik zinciri yönetimi tekrarı ve push/pull modelleri
- 14. Ders sonu tekrar: CRM kavramları
- Örnek Sorular
- Dersin Toparlaması

## 1. Kurumsal uygulamalar içinde CRM'nin yeri

Dersin konusu, Laudon ve Laudon'un *Essentials of Management Information Systems* kitabının 10. bölümü olan "Enterprise Applications and Business Process Integration" (kurumsal uygulamalar ve iş süreçlerinin bütünleştirilmesi) bölümündeki müşteri ilişkileri yönetimidir (ekrandan, 00:55:00). Hoca CRM'yi ERP sistemlerinin önemli alt başlıklarından, alt uygulamalarından biri olarak tanıtır.

Önceki derslerde tedarik zinciri yönetimi (SCM) daha ayrıntılı işlenmişti: tedarik zincirinde hangi alt işlemlerin olduğu, sürecin nasıl ilerlediği, farklı süreç modellerinin nasıl kurulabileceği ve depo yönetiminin nasıl yapıldığı. CRM'nin ise o zaman yalnızca ne olduğu üzerinde durulmuştu. Bu derste CRM ayrıntılı olarak ele alınır.

Hoca dersin girişinde, işletmelerdeki kurumsal uygulamaların nasıl gruplandığını da hatırlatır. İşletmelerde muhasebe-finans, insan kaynakları, satış-pazarlama ve üretim gibi dikey (fonksiyonel) birimler vardır. Bunların üstünde tedarik zinciri yönetimi (satın alma, üretim, depo-stok), müşteri ilişkileri yönetimi ve karar destek uygulamaları gibi birimler arası uygulamalar bulunur. Bu uygulamaların her biri pek çok alt modülden oluşur. Örneğin insan kaynakları tek başına çok geniş bir alandır; performans yönetimi, eğitim yönetimi, işe alım yönetimi, bordro yönetimi, izin yönetimi gibi alt modüllere ayrılır. Depo-stok yönetimi de tedarik zinciri yönetiminin önemli bir alt başlığıdır ve genellikle üretim, toptan alım ya da talep yönetimi gibi bir başka tedarik zinciri modülüyle birlikte çalışır.

> **Hocanın vurgusu:** Bu dersin amacı işletme yönetimini ve işletme yönetiminde kullanılan bilgi sistemi uygulamalarını tanımaktır. Kurumsal uygulamalar "çevreye bakıp gördüğümüz" tekil uygulama alanları (bir eczane ya da kütüphane sistemi gibi) değil, işletmelerin genel süreçleri için hazırlanmış ve yazılım firmalarınca piyasada satılan bilgi sistemleridir.

## 2. CRM, PRM ve temas noktası

### 2.1 CRM ve PRM

Müşteri ilişkileri yönetimi (Customer Relationship Management, CRM) uygulamaları, müşteriyle gerçekleştirilen işlemlere bütünleşik olarak hizmet vermek ve bu konuda fayda sağlamak için kullanılan bilgi sistemleridir. Slayttaki tanıma göre CRM, firmaların müşteri varlıklarından (customer assets) en yüksek faydayı elde etmesine yardım eder (ekrandan, 00:55:00).

Aynı yaklaşım firmalar ve firmaların iş ortakları arasındaki ilişkilere uygulandığında iş ortağı ilişkileri yönetimi (Partner Relationship Management, PRM) ortaya çıkar. Slayttaki tanım: PRM, firmanın satış ortaklarıyla ilişkilerinin müşteri verisi ve analitik araçlar kullanılarak otomatikleştirilmesidir (ekrandan, 00:55:00).

Hoca çalışanlarla ilişkilerin yönetimini de bu aileye ekler: özellikle satış temsilcileriyle ilişkilerin yönetimi (ERM). Satış temsilcilerinin komisyonları ya da bölgelere göre paylaştırılması gibi uygulamalar bu alana girer.

> **Ek bilgi (derste anlatılmadı):** ERM kısaltması kaynakta büyük olasılıkla "Employee Relationship Management" (çalışan ilişkileri yönetimi) olarak geçer. Bu modüller satış gücü yönetimi, hedef belirleme ve çalışanlara bilgi sağlama gibi işleri kapsar.

Hoca CRM uygulamalarını iki farklı türde görür: analitik uygulamalar ve günlük işlemlerin yürütülmesiyle ilgili uygulamalar. Bu ayrım 6. bölümde ayrıntılı ele alınır.

### 2.2 Temas noktası (touchpoint)

Touchpoint, firmanın müşteriyle hangi noktada bir araya geldiğini anlatır: telefonla satış, e-postayla satış, servis birimi, posta ya da satış noktası. Hoca günümüzde en yaygın görünen temas noktasının web üzerinden, internetten satış olduğunu söyler. Burada sorulan soru, satın almanın nereden olduğudur; çünkü müşteri verisi de oradan gelecektir.

## 3. Müşteri verisinin kaynakları

Hocanın temel ilkesi şudur: müşteri verisi, satış nereden oluyorsa oradan gelir. Müşteriler doğrudan posta ile yapılan kampanyalara yanıt verebilir, web sitelerinden iletişime geçebilir, mağaza ve şubelerden alışveriş yapabilir ya da çağrı merkezlerinde bir görevliyle konuşarak satın alabilir. Satışlar farklı kanallardan gerçekleştiği için satış verisi de müşteri verisi de farklı kanallardan gelir.

Slaytta müşteri verisinin gelebileceği şirket içi kaynaklar şöyle sıralanır (ekrandan, 01:00:00):

- Reklam ve pazarlama faaliyetleri (Advertising and marketing activities)
- Satış ve satın alma verisi (Sales and purchase data): müşteri daha önce bir ürün aldıysa firmada müşteri kaydı oluşur.
- Hesap verisi (Account data): hoca bunu muhasebe verisi olarak açıklar.
- Servis ve destek kayıtları (Service and support records)
- Eski sistemlerin verisi (Legacy data): şirketteki diğer uygulamaların verisi.

Şirket dışındaki kaynaklardan da müşteri verisi toplanabilir. Bunlardan biri demografik veridir: hangi bölgede hangi tür insanların daha fazla olduğu, hangi tür insanların hangi ürünleri daha çok kullandığı. Hoca bunların veri madenciliği çalışmalarında da örnek olarak görülen uygulamalar olduğunu belirtir. Diğeri, doğrudan pazarlama kampanyalarından elde edilen müşteri listeleridir.

## 4. Çapraz satış, üst satış ve paketleme

CRM uygulamalarının önemli bir işi, mevcut ve yeni müşterilere ek ürünlerin pazarlanmasıdır. Hoca üç kavramı ayırır:

- **Cross-selling (çapraz satış):** müşteriye aldığı ürünün tamamlayıcısı olan ürünleri önermek. Burada aldığı ürünü tamamlayıcı olarak nelerin düşünülebileceği belirlenir.
- **Up-selling (üst satış):** müşterinin aldığı ya da baktığı ürünün bir üst, daha değerli, daha pahalı versiyonunu teklif etmek.
- **Bundling (paketleme):** müşterinin satın aldığı ürünleri tamamlayıcı bir kombinasyon hâlinde, paket olarak daha düşük fiyata sunmak.

CRM sistemi bu birleştirmelerin yapılmasını ve bunlara ait reklam ve pazarlama faaliyetlerinin yürütülmesini sağlar.

## 5. CRM yazılımının yetenekleri

Kitabın 10-8 numaralı şekli, CRM yazılımlarının neler yapabildiğini gösterir (ekrandan, 01:05:00). En üstte müşteri verisi (Customer Data) bulunur. Altında üç ürün grubu ya da üç alt yetenek vardır: satış, pazarlama ve servis. Şekildeki kutular şunlardır:

| Satış (Sales) | Pazarlama (Marketing) | Servis (Service) |
|---|---|---|
| Account Management | Campaign Management | Service Delivery |
| Lead Management | Channel Promotions Management | Customer Satisfaction Management |
| Order Management | Events Management | Returns Management |
| Sales Planning | Market Planning | Service Planning |
| Field Sales | Marketing Operations | Call Center & Help Desk |
| Sales Analytics | Marketing Analytics | Service Analytics |

Hoca kutuları sırayla açıklar:

- **Satış tarafı:** hesap yönetimi, sipariş yönetimi (bir müşterinin verdiği siparişin takip edilmesi), satış planlama, alan satışları ve satış analitiği. Satış analitiği, belli bir zaman diliminde hangi gruptaki müşteriye ne kadar ürün satıldığı, hangi tür satıştan ne kadar gelir elde edildiği, hangi ürünün hangi renginin daha çok satıldığı gibi soruları yanıtlar.
- **Pazarlama tarafı:** kampanya yönetimi, kanal promosyon yönetimi, düzenlenecek pazarlama etkinliklerinin yönetimi, pazar planlaması, pazarlama işlemleri ve pazarlama analitiği. Pazarlama analitiği en basit hâliyle hangi tarihler arasında ne kadar reklam harcaması yapıldığını ve reklam/pazarlama giderleri ile satışlar arasındaki ilişkiyi inceler; yıl içinde hangi kampanyaların yapıldığını, önceki yıllardaki kampanyaların geri dönüşünü ve kampanya reklamlarına yapılan harcamaları da kapsar.
- **Servis-destek tarafı:** servis hizmetlerinin dağıtımı, müşteri memnuniyeti yönetimi, geri dönüşlerin (iadelerin) yönetimi, destek servis hizmetlerinin planlanması, çağrı merkezi ve yardım masası, servis analitiği. Servis analitiği çağrı merkezi hizmetlerini, müşteri memnuniyetini ve geçmişte geri dönüşlerin nasıl olduğunu inceler.

> **Ders sonrası not:** Hoca "Account Management" kutusunu "muhasebe yönetimi, satışın muhasebe tarafı" diye açıkladı. CRM bağlamında bu kutu, müşteri hesaplarının (account: müşteri firma ya da kişi) bilgisinin ve ilişki geçmişinin yönetimini anlatır. Hoca "Lead Management" (potansiyel müşteri adaylarının yönetimi) ve "Events Management" kutularını ayrıca adlandırmadı.

Hoca günümüzde müşteri ilişkileri ve satış yönetimi çok önem kazandığı için analitiğin çok daha spesifik ve müşteriye özgü hâle geldiğini söyler. Bu analizler yalnızca basit istatistiksel uygulamalar değildir; veri madenciliği kapsamında "kıymetli veriye ulaşma" işidir. Satış, pazarlama ve servis-destek analitiğini birleştiren uygulamalar da firmaya çok fayda sağlar.

## 6. Operasyonel ve analitik CRM

CRM yetenekleri şemasında satışın, pazarlamanın ve servis-desteğin her birinin sonunda bir analitik kutusu vardır. Hoca buradan iki CRM türüne geçer: operasyonel (operational) CRM ve analitik (analytical) CRM. Analitik kutuların dışındaki elemanlar operasyonel CRM'ye aittir.

### 6.1 Operasyonel CRM

Slayttaki tanım: operasyonel CRM, müşteriyle yüz yüze olan (customer-facing) uygulamalardır; satış gücü otomasyonu, çağrı merkezi ve müşteri servis desteği, pazarlama otomasyonu gibi (ekrandan, 01:10:00). Bu uygulamalar satış, servis ve pazarlama işlerinin daha hızlı ve daha doğru yapılması için geliştirilir. Kısaca operasyonel CRM, günlük satışları ve pazarlama taktiklerini gerçekleştirmemizi sağlar.

### 6.2 Analitik CRM

Analitik CRM'nin hedefi işletme performansını geliştirmektir. Satışlardan ve pazarlama uygulamalarından bilgi sağlar, müşteri verisini mümkün olduğu kadar farklı yönleriyle analiz eder ve yeni kararlarımızda bize yol gösterecek daha değerli bilgiyi elde etmemizi sağlar. Analitik CRM geçmişe dayanır: geçmişteki uygulamalardan elde edilen veriyi yeni kararlar için analiz edilebilecek şekilde kullanır.

> **Hocanın vurgusu:** Operasyonel CRM günlük işleri yürütür; analitik CRM bu günlük işlerden (satıştan, pazarlamadan, destek hizmetlerinden) toplanan veriyi analiz ederek kararlarda kullanır. Hoca bu ayrımı dersin sonunda yeniden sorar.

## 7. Kaçan müşteri oranı (churn)

CRM'de çok geçen bir kavram churn'dür. Churn rate (kaçan müşteri oranı), slayttaki tanımıyla bir firmanın ürün ya da hizmetlerini kullanmayı veya satın almayı bırakan müşterilerin sayısının ölçümüdür (ekrandan, 01:10:00). Yani belli bir şirketin müşterisiyken artık o şirketten satın alma yapmayan, hizmet almayan, bütün işlemlerini durduran müşteriler sayılır.

Churn çalışmaları özellikle rekabetin ve müşteri ilişkilerinin çok yoğun olduğu alanlarda önemlidir; hoca bankaları, hastaneleri ve telekom şirketlerini örnek verir. Bu çalışmaları yapabilmek için önce kaçan müşterilerin bulunması, sonra toplamda bu kaçış oranının ne kadar olduğunun, yani var olan müşterilerin ne kadarının kaçtığının belirlenmesi gerekir.

> **Hocanın vurgusu:** Churn rate, şirketin CRM uygulamaları için bir başarı ya da başarısızlık ölçüsüdür. Hem işletme ve endüstri mühendisliği hem de bilgisayar mühendisliği alanında bu konuda veri madenciliği uygulaması olarak yapılan çok sayıda çalışma vardır.

## 8. Müşteri sadakati yönetimi ve pazar bölümlendirme

### 8.1 Müşteri sadakati yönetimi süreci

İşimiz müşteri ilişkilerini yönetmek olduğuna göre müşteri sadakatini takip etmek de önemli uygulamalardan biridir. Kitabın 10-9 numaralı şekli bu süreci gösterir (ekrandan, 01:35:00):

```text
Servis isteğini al (Receive service request)
  -> Müşteri bilgisini al (Obtain customer information)  [müşteri veritabanından]
  -> Müşteri bilgisi var mı? (Customer information available)
       Hayır -> En uygun temsilciye yönlendir (Route to best agent)
                -> Servis sorununu çöz (Resolve service issue)
       Evet  -> Müşteriyi puanla (Score customer)
                -> Yüksek değerli ve sadık mı? (High value and loyalty?)
                     Evet  -> Özel teklif ve hizmet sun (Provide special offers and service)
                     Hayır -> En uygun temsilciye yönlendir -> Servis sorununu çöz
```

Hoca süreci şöyle anlatır: bir servis isteği geldiğinde müşteri bilgisi müşteri veritabanından alınır; veritabanında müşteri bilgisi olup olmadığına bakılır. Müşteri puanlanır ve bu değerin sadakat için yeterli olup olmadığı belirlenir. Müşteriyi sürekli müşteri yapmaya yönelik işlemlere mi geçileceğine, yoksa ilişkinin devamını sağlayacak işlemlere mi geçileceğine bu puanlamaya göre karar verilir. Müşteri sadakatinin ölçülmesi ve buna göre pazarlama ve müşteri ilişkileri taktiklerinin belirlenmesi CRM'nin önemli kavramlarındandır.

### 8.2 Pazar bölümlendirme (market segmentation)

Segmentasyon da veri madenciliği uygulamalarından biridir. Pazarı daha küçük parçalara bölmek, alt gruplar oluşturmak ve buna göre pazarlama çabalarını daha hedefli ve etkin yapmak anlamına gelir. Genel bir pazarlama taktiği yerine müşteriler ve dolayısıyla satış pazarı alt gruplara ayrılır. Slayttaki tanıma göre heterojen bir pazar, birbirine daha benzer özellikteki (daha homojen) alt gruplara bölünür; böylece her gruba daha uygun satış taktikleri geliştirilir (ekrandan, 01:20:00).

## 9. Analitik CRM veri ambarı

Analitik CRM, CRM'nin hangi alt grubunda olursa olsun (satış analitiği, pazarlama analitiği, destek hizmetleri analitiği) aynı yapıya dayanır: bir veri ambarı. Hoca günümüzde bunun yerine ya da yanında büyük veri uygulamalarıyla yapılan çalışmalar da olduğunu söyler. Amaç, günlük işlerin yürütülmesinin dışında satış taktiklerini ve servis hizmetleriyle ilgili kararları oluşturabilmek için kıymetli veriye ulaşmaktır.

Kitabın 10-10 numaralı şekli bu yapıyı gösterir (ekrandan, 01:40:00):

```text
MÜŞTERİ VERİSİ (Customer data)
  Kanallar (Channels): Call center, Web site, Wireless, Field sales,
                       Direct mail, E-mail, Retail store, Partner
  Diğer kaynaklar (Other Sources): Legacy systems, Demographic data,
                       Third party data, Marketing campaign data
        |
        v
  MÜŞTERİ VERİ AMBARI (Customer Data Warehouse)  <->  OLAP, Data mining,
        |                                              Other data analysis tools
        v
  ÇIKTILAR: Profitable customers, Market segments,
            Customer profiles, Churn rates
```

Şeklin sol tarafı müşteri veri ambarına gelen verinin kaynaklarıdır:

- **Kanallar** operasyonel CRM'den gelir: çağrı merkezi, web sitesi, kablosuz, alan satışları, doğrudan posta, e-posta, perakende mağaza, iş ortakları. CRM sistemi bu operasyonel uygulamaları hem yürütür hem de çıktılarını müşteri veri ambarına aktarır.
- **Diğer kaynaklar** operasyonel CRM'nin dışından gelir: şirket içindeki diğer uygulamalar (muhasebe gibi eski sistemler), şirket dışından demografik veri (örneğin Türkiye'ye satış yapan bir firma için hangi bölgede hangi tip insanların ve ihtiyaçların olduğu), üçüncü taraf veri (diğer firmaların ya da ürünü sattığımız paydaşların bilgileri) ve pazarlama kampanyası verisi.

Bu veriler müşteri veri ambarına özetlenerek ve tarih bilgisi eklenerek aktarılır. Ambar; bütün satış ve pazarlama kanallarından gelen özet verinin her an hızlı, etkin ve ulaşılabilir olarak tutulduğu yapıdır. Ambardaki veri üzerinde OLAP (online analytical processing) uygulamaları, veri madenciliği uygulamaları ve diğer istatistiksel analiz araçlarıyla işlemler yapılır.

Çıktılar şunlardır: hangi müşterilerin daha karlı olduğu, pazar segmentleri (müşteri ve pazar verisinin daha küçük dilimlere ayrılarak incelenmesi), müşteri profilleri ve kaçış (churn) oranları. Hoca bunların ana maddeler olduğunu, analitik CRM uygulamalarında daha pek çok bilginin elde edilebileceğini ekler.

> **Hocanın vurgusu:** Dersin sonunda hoca bu şekli "önemli olan şekil" olarak yeniden gösterir: tüm kanallardan gelen müşteri verisi ve diğer kaynaklar günlük uygulamalardan veri ambarına aktarılır, üzerinde OLAP ve veri madenciliği çalışır, sonuçlar kaçış oranları, kazançlı müşteriler, pazar segmentleri ve müşteri profilleri olarak çıkar. Bu tür veri şirket için kıymetli veridir.

Slaytta, firmaların müşteri verisini analiz ederek odaklanabileceği konular da sıralanır (ekrandan, 01:45:00):

- Karlılık düzeyleri (Profitability levels)
- Birden çok ürünün sayısı, türü ya da kullanımı (Numbers, types, or usage of multiple products): hangi tipteki ürünlerin satıldığı ve ürünlerin birbiriyle nasıl kullanıldığı.
- Ürün fiyatlandırması (Product pricing)
- Beklenen toplam gelir (Total revenue anticipated)
- Yeni bir ürün edinme olasılığı (Likelihood of acquiring a new product)

## 10. CRM'nin faydaları, zorlukları ve metrikleri

### 10.1 Faydalar

Hoca CRM uygulamalarının beklenen faydalarını şöyle sıralar: müşteri memnuniyetini artırmak; pazarlama maliyetlerini azaltmak ve daha etkin pazarlama yapmak; müşteriden bilgiyi daha az maliyetle toplamak. Slayttaki üçüncü madde müşteri kazanma ve elde tutma maliyetlerinin düşmesidir (lower costs for customer acquisition and retention).

### 10.2 Zorluklar

Slaytta CRM sistemlerinin zorlukları olarak küresel çalışan kuruluşlarda maliyetlerin daha yüksek olması ve CRM sistemlerindeki yüksek başarısızlık oranı verilir. Hoca bu oranın eski bir kaynaktan geldiği için yüksek göründüğünü, son yıllarda CRM sistemleri üzerine çok çalışma yapıldığını ve hatalı çalışma oranının çok düştüğünü söyler; slayttaki değerin dikkate alınmamasını ister. <!-- BELİRSİZ: Slayt yalnız küçük resim olarak göründü; orada oran "55% to 75%" ve nedenler maliyet aşımı, bütünleştirme güçlükleri ve kullanıcıların sistemi kabul etmemesi olarak okunuyor. Hoca değeri sesli söylemedi. -->

### 10.3 Metrikler

Bir CRM sisteminin iyi çalıştığı sayısal olarak hangi ölçütlerle anlaşılır? Slaytlarda iki grup metrik vardır (ekrandan, 01:30:00 ve 01:50:00):

- Lead başına maliyet (Cost per lead)
- Satış başına maliyet (Cost per sale)
- Tekrar eden müşteri sayısı (Number of repeat customers)
- Churn'ün azalması (Reduction of churn)
- Müşteri memnuniyeti (Customer satisfaction)
- Problem ya da şikâyetlerin sayısı veya yüzdesi (Number or percentage of problems/complaints)
- Lead üretme oranı (Lead generation rate)
- Lead dönüşüm oranı (Lead conversion rate)
- Satış kapama oranı (Sales closing rate)

Hoca bunları şöyle yorumlar: churn'ün azalması bir ölçüttür; tekrar eden müşteri sayısı ve satışların maliyeti önemlidir. Müşteri memnuniyeti doğrudan sayılarak değil, dolaylı yoldan ölçülür: anketlerle ya da sadık müşteri sayısındaki artış gibi göstergelerle. Problemlerin yüzdesi ya da sayısı, müşteriden gelen şikâyetler ya da övgüler önemlidir. Tamamlanmış ve tamamlanmamış satışların sayısı da bir ölçüt olabilir. Bir uygulama hayata geçirildikten sonra bu ölçütlerin üzerinden geçerek sistemin başarılı olup olmadığı belirlenir.

Hoca son olarak bir müşterinin firmayla ne kadar süre çalışmaya devam ettiğinin de önemli olduğunu söyler. Slayt listesinde bu kavram müşteri yaşam boyu değeri (Customer Lifetime Value, CLTV) olarak yer alır. <!-- BELİRSİZ: CLTV slaytı yalnız küçük resimde göründü; hoca kavramın adını söylemedi. -->

> **Ek bilgi (derste anlatılmadı):** Kitaptaki tanıma göre CLTV, belirli bir müşterinin ürettiği gelir ile o müşteriyi kazanma ve ona hizmet verme giderleri arasındaki farktan, müşteri ilişkisi süresince yapılan promosyon pazarlamasının maliyeti düşülerek bugünkü paraya çevrilmiş değerdir. Yani müşteri ne kadar uzun süre kalırsa bu değer genellikle o kadar büyür.

## 11. Kurumsal bütünleşme eğilimleri: servis platformu, BPM ve kurumsal portal

### 11.1 Kurumsal uygulamaların alt işlemleri

Hoca, kurumsal uygulamalarda hangi alt işlemlerin bulunduğunu hatırlatır. Slayta göre büyük yazılım firmaları şu alanlar için web tabanlı yazılım geliştirmiştir: müşteri ilişkileri yönetimi, tedarik zinciri yönetimi, karar desteği ve kurumsal portallar (ekrandan, 01:55:00).

- CRM, müşteriyle ilgili satışların, pazarlama taktiklerinin ve servis hizmetlerinin yönetilmesini sağlar.
- Tedarik zinciri yönetimi, tedarik zincirinin baştan sona izlenebilmesini ve sürecin yönetilebilmesini sağlar.
- Karar destek uygulamaları, yöneticilerin karar verebilmesi için yapılan işlemlerdir. Bu kararlarda hem analitik CRM'nin hem de tedarik zinciri yönetiminin analitik sonuçları ve bunların karşılaştırılması önemlidir.
- Kurumsal portallar, işletmedeki temel altyapıyı sağlar.

### 11.2 Servis platformları

İşletmedeki dikey birimler (insan kaynakları, satış-pazarlama, muhasebe, üretim) temel işletme fonksiyonlarıdır. Servis platformu, bu temel fonksiyonların uygulamalarını hem kendi içlerinde hem şirket bünyesinde birleştirir ve müşteriler, çalışanlar, yöneticiler ve iş ortaklarının hepsine kesintisiz hizmet verir (ekrandan, 01:55:00).

### 11.3 İş süreçleri yönetimi (BPM)

Slayttaki tanım: iş süreçleri yönetimi (Business Process Management), kurumun iş süreçlerini, bu süreçleri kurumsal bilgi sistemlerinin temel yapı taşları olarak kullanacak şekilde yeniden düzenleme metodolojisidir (ekrandan, 01:55:00).

Hoca bir kurumdaki iş süreçlerinin her kurumda aynı yürümeyebileceğini, farklı iş birimlerinde farklı yapıların kurulabileceğini söyler. Önemli olan, kurumda hangi metodolojinin uygulandığını ve iş süreçleri yönetiminin nasıl gerçekleştiğini blok diyagramlarla belirlemek ve hangi tür işletmeye hangi süreç yapısının uygun olduğuna karar vermektir. Bunun hangi modellerle ve hangi kriterlerle yapıldığı işletme yönetimi biliminin konusudur.

Yazılımcı açısından önemli olan, iş süreci yönetimi hangi yolla izlenecekse ona uygun yazılımların geliştirilmesi ve süreçlerin blok diyagramlarla izlenebilmesidir. Bu diyagramlara göre ya şirkete hangi hazır yazılımın uygun olduğuna karar verilir ya da yeni bir sistem kurulacaksa onun sistem analizi yapılır. Bunun için işletme süreçlerinin yakından bilinmesi gerekir.

### 11.4 Kurumsal portallar

Slayttaki tanım: kurumsal portal, kurumun bilgi ve servislerine erişim için tek giriş noktası sağlayan web arayüzüdür (ekrandan, 02:00:00). Son yıllarda bu yapı genellikle web uygulamalarıyla kurulur ve bütün uygulamaların üzerine oturduğu temel katmandır.

Hoca bir sipariş işlemini örnek verir. Altta CRM, tedarik zinciri yönetimi, ERP ve insan kaynakları gibi sistemler vardır. Müşterinin siparişi vermesinden faturanın hazırlanmasına kadar geçen süreçte, müşterinin yaptığı işlemlerin alttaki uygulamalarla bütünleşik yürümesini sağlayan bir ara katman çalışır. <!-- BELİRSİZ: Sipariş süreci şeklinin karesi yok; adımlar yalnız altyazıdan anlaşıldı. -->

## 12. Kurumsal sistem mimarisi ve kurumsal sistemlerin faydaları

### 12.1 Merkezi veri tabanı

Hoca CRM'den sonra işletmelerdeki bütün alt uygulamaların üzerinden yeniden geçer. Kurumsal sistem mimarisinde merkezde bir veri tabanı bulunur. Satış-pazarlama, finans-muhasebe, insan kaynakları ve üretim birimlerinde gerçekleşen uygulamalar bu merkezi veri tabanında birbiriyle ilişkili bir yapı oluşturur. Bütün uygulamalar aynı veri tabanına veri yazar, veri tabanından da bütün birimlere bilgi gönderilir. <!-- BELİRSİZ: Bu şeklin karesi yok; birimlerin veri örnekleri altyazıdan alındı. -->

- **Satış-pazarlama:** siparişler, satış tahminleri, geri verme (iade) istekleri, fiyat değişiklikleri merkezi veri tabanına aktarılır; buradaki değişiklikler yeniden satış-pazarlama birimine döner.
- **Üretim:** kullanılan ham maddeler, üretim planları, teslim ve gönderme tarihleri, üretim kapasiteleri ve ham madde alımları.
- **İnsan kaynakları:** çalışma saatleri, yetenekler, maliyetler.
- **Finans-muhasebe:** nakit akışı, muhasebe kayıtları, müşteri kredileri, finans kaynakları.

Bir iş süreci tek bir birimde gerçekleşmez. Önceki derslerde de görüldüğü gibi, örneğin yeni bir cihaz alınacağı zaman iş adımları ve bu adımlardan sorumlu kişiler birimden birime değişir; iş akışı çıkarılır ve hangi uygulamanın hangi adımla ilgili olduğu belirlenir.

### 12.2 Kurumsal sistemlerin faydaları

Slayt kurumsal sistemlerin faydalarını şöyle verir (ekrandan, 02:05:00):

- Firma yapısı ve organizasyon: tek bir organizasyon (One Organization). Kurumun yapısı tek bir organizasyon yapısı olarak görülür.
- Yönetim: firma genelinde bilgiye dayalı yönetim süreçleri (Firmwide Knowledge-Based Management Processes).

Hoca bunlara bütünleşik bir platformda çalışan teknolojiyi ve müşteriye yönelik iş süreci yapısını ekler. Kurumsal sistemler daha etkin uygulama sağlar, ama kurumda değişikliğe de yol açar.

## 13. Tedarik zinciri yönetimi tekrarı ve push/pull modelleri

### 13.1 Tedarik zinciri süreçleri ve lojistik

Tedarik zinciri süreçleri: planla, kaynakları sağla, ürünü üret, dağıtımı yap ve geri dönüş (iade) varsa onu al. Planlama her adımda geçerlidir: kaynakların elde edilmesi, üretimin yapılması, dağıtımın yapılması ve ürün müşteriye gönderildikten sonra geri dönüşün planlanması.

Lojistik, tedarik zinciri işlemleriyle ilişkili bir kavramdır: üretimden servise kadar hem taşıma hem de destek hizmetlerinin planlanması ve kontrolü. Hoca bu alanda da çok sayıda uygulama olduğunu söyler.

Tedarik zinciri yönetiminin yöntemleri de tekrar edilir: tedarik zincirini nasıl kuracağımız ve katmanlarını nasıl planlayacağımız. Tek bir tedarikçi görürüz ama onun arkasında da kendi tedarikçileri vardır. Zincirin ucunda müşteri vardır, ama biz üreticiysek müşteriye ulaşana kadar arada dağıtım şirketi ve toptancı bulunur. Tedarik zinciri planlaması, talep planlaması ve tedarik zincirinin gerçek işlem kısmı tedarik zinciri yönetimi uygulamalarını oluşturur. Stratejiler yaratıcı (yenilikçi) ürünler ve günlük işleri gören fonksiyonel ürünler için farklılaşır.

CRM'de metrikler üzerinde durulduğu gibi, tedarik zinciri yönetiminde de performansın ölçülmesi üzerinde durmak gerekir. Hoca bunu bir araştırma sorusu olarak bırakır (bkz. Örnek Sorular).

### 13.2 Push ve pull tabanlı modeller

Tedarik zinciri modeli, müşteriye daha etkin cevap verebilmek için müşterinin, şirketin ve ürünün yapısına göre seçilir. Kitabın 10-6 numaralı şekli iki modeli karşılaştırır (ekrandan, 02:10:00):

| Halka | Push tabanlı model | Pull tabanlı model |
|---|---|---|
| Tedarikçiler (Suppliers) | Tahmine göre tedarik | Siparişe göre tedarik |
| Üretici (Manufacturer) | Tahmine dayalı üretim | Siparişe göre üretim |
| Dağıtıcı (Distributor) | Tahmine dayalı envanter | Depoyu otomatik yenileme |
| Perakendeci (Retailer) | Tahmine dayalı stok | Stoku otomatik yenileme |
| Müşteri (Customer) | Raftakini satın alır | Sipariş verir |

Push modelinde oklar üreticiden müşteriye doğrudur: üretici, örneğin analitik CRM'den aldığı veriye göre üretim yapar, ürünü dağıtıcıya verir, dağıtıcı toptancıya ya da perakendeciye verir ve ürünler raflara "itilir". Pull modelinde oklar müşteriden geriye doğrudur: müşteriden bir sipariş gelir, bu sipariş toptancı tarafından dağıtıcıya, oradan üreticiye aktarılır ve ürün o sipariş için üretilir; gerekirse üretici de tedarikçilerden malzeme alır.

Hoca çok fazla satılmayan yeni bir araba için pull modelinin uygulandığını söyler; değerli ürünlerde talepler müşteriden toplanır, sonra üretilip gönderilir. Bu yüzden bu tür ürünlerin tedarik süresi uzayabilir. Buna karşılık bir mont satışı push modeliyle, araba satışı pull modeliyle ilerleyebilir.

### 13.3 Tedarik zinciri yönetiminin faydaları ve yazılımcının rolü

Tedarik zinciri yönetimi maliyeti azaltır, nakit kullanımında fayda sağlar ve müşteri hizmetlerine daha iyi cevap verir. Hoca bu alanda işe yenilik getirmenin önemine dikkat çeker.

> **Hocanın vurgusu:** Yazılımcıların işi iyi bilmesi gerekir. İşletmelerde, tedarik zinciri içinde, depo yönetiminde çalışanların hayal edemeyeceği ama yazılımla gerçekleştirilebilecek şeyleri öneren yeni yazılım paketlerine ihtiyaç vardır. Yazılımdaki yeniliklerle nelerin yapılabileceğini hayal edemeyen müşterilere yeni yazılım paketleri sunabilmek bu işin asıl zorluğudur.

## 14. Ders sonu tekrar: CRM kavramları

Hoca dersin sonunda CRM konusunu kısaca tekrar eder:

- CRM ile PRM farkı: PRM iş ortakları arasındaki ilişkilerin yönetimidir. PRM gibi bir de çalışanlarla, özellikle satış temsilcileriyle ilişkilerin yönetimi (ERM) vardır.
- Touchpoint: müşterinin firmayla hangi noktada etkileşim kurduğudur (telefon, e-posta vb.).
- Müşteri verisi nereden gelir: satış nereden oluyorsa oradan; çağrı merkezindeki satış temsilcisinden, mağazalardan, şubelerden, web sitesinden, doğrudan kampanyalardan, pazarlama ve reklam faaliyetlerinden, satış verisinden, muhasebe verisinden (ekrandan, 02:15:00).
- CRM yazılımının yetenekleri ile operasyonel ve analitik CRM ayrımı (ayrıntısı Örnek Sorular bölümünde).
- Müşteri sadakati süreci ve analitik CRM veri ambarı şekli (ekrandan, 02:20:00 ve 02:25:00).

## Örnek Sorular

**Soru 1** (derste sözlü, 02:16:19): Analitik CRM nedir?

Hoca bu soruyu bir öğrenciye yöneltir. Öğrenci önce hatırlayamaz; hoca "analitik ne demek, tahmin yürüt" diyerek yönlendirir. Öğrenci bilgi toplanması, bu bilgilerin sınıflandırılması ve kullanılması gibi şeyler olabileceğini söyler. Hoca, CRM'de hangi veri kullanıldığını (müşteri verisi) ve bu verinin hangi uygulamalardan geldiğini sorarak cevabı tamamlar.

> **Cevap (derste verildi):** CRM'de satış, pazarlama ve servis hizmetleri vardır ve bunların her birinin sonunda bir analitik modül bulunur. Analitik CRM; müşteri satışlarından, pazarlama uygulamalarından ve destek hizmetlerinden toplanan verinin analiz edilmesi, yani müşteri verisinin toplanması ve önemli kararlarda kullanılmasıdır.

**Soru 2** (derste sözlü, 01:51:55): Kurumsal uygulamalarda hangi alt işlemler vardır?

Hoca bu soruyu daha önce kendisinin de sorduğunu belirterek konuyu yeniden ele alır.

> **Cevap (derste verildi):** Büyük yazılım firmalarının web tabanlı yazılım geliştirdiği dört alan: müşteri ilişkileri yönetimi (müşteriyle ilgili satış, pazarlama taktikleri ve servis hizmetlerinin yönetimi), tedarik zinciri yönetimi (tedarik zincirinin baştan sona izlenmesi ve yönetimi), karar destek uygulamaları (yöneticilerin karar vermesi için; analitik CRM ve SCM sonuçlarının karşılaştırılması) ve kurumsal portallar (kurumun temel altyapısı ve bilgi ve servislerine tek giriş noktası). Bunlara servis platformları ve iş süreçleri yönetimi eklenir.

**Soru 3** (derste sözlü, 02:08:46): Tedarik zinciri performansının ölçülmesi için hangi ölçütler kullanılabilir?

Hoca CRM metriklerinden yola çıkarak bu soruyu bir sonraki derse kadar araştırılmak üzere bırakır; cevabı bu derste verilmez.

> **Çözüm (derste verilmedi):** Tedarik zinciri performansı genellikle şu tür ölçütlerle izlenir: siparişin zamanında ve eksiksiz teslim oranı, sipariş karşılama (sipariş-teslim) süresi, stok devir hızı ve elde tutulan stok günü, stoksuz kalma oranı, tahmin doğruluğu, nakitten nakde döngü süresi, toplam tedarik zinciri maliyeti ve iade oranı. Bu ölçütler büyük olasılıkla tedarik zincirinin planla, kaynak sağla, üret, dağıt ve iade süreçlerinin her biri için ayrı ayrı tanımlanır.

## Dersin Toparlaması

Bu derste müşteri ilişkileri yönetimi ayrıntılı olarak işlendi. CRM, müşteriyle yapılan bütün işlemlere bütünleşik hizmet veren bir kurumsal uygulamadır; PRM aynı yaklaşımı iş ortaklarına, ERM ise çalışanlara uygular. Müşteri verisi satışın gerçekleştiği her temas noktasından, şirket içi kayıtlardan ve dış kaynaklardan gelir. CRM yazılımı satış, pazarlama ve servis olmak üzere üç yetenek grubuna ayrılır ve her grubun sonunda bir analitik modül vardır. Bu yapı, günlük işleri yürüten operasyonel CRM ile veri ambarı, OLAP ve veri madenciliğiyle karar bilgisi üreten analitik CRM ayrımına götürür. Analitik CRM'nin başlıca çıktıları karlı müşteriler, pazar segmentleri, müşteri profilleri ve churn oranlarıdır; churn aynı zamanda CRM'nin başarı ölçüsüdür. Sadakat yönetimi süreci ve CRM metrikleri, sistemin başarısının nasıl izleneceğini gösterir.

Dersin ikinci kısmında kurumsal bütünleşme eğilimleri (servis platformları, iş süreçleri yönetimi, kurumsal portallar), merkezi veri tabanına dayalı kurumsal sistem mimarisi ve tedarik zinciri yönetimi yeniden ele alındı. Push ve pull modelleri ürünün yapısına göre seçilen iki tedarik zinciri yaklaşımıdır. Tedarik zinciri performansının hangi ölçütlerle izleneceği bir sonraki dersin konusu olarak bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
