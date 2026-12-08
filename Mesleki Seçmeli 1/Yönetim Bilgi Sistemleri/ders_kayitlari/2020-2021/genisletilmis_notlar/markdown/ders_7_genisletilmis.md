# Ders 7 Genişletilmiş Notu: Kurumsal Uygulama Mimarisi, Tedarik Zinciri Süreçleri ve Ara Sınav Öncesi Genel Tekrar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin amacı ve kurumsal uygulama mimarisi
- 2. Geleneksel yapı, kurumsal sistemler ve ERP
- 3. Tedarik zinciri, tedarik zinciri yönetimi ve SCM sistemi
- 4. Bilgi sistemlerinin tedarik zincirine katkısı ve iş birliğine dayalı ticaret
- 5. Müşteri ilişkileri yönetimi (CRM)
- 6. Bilgi yönetim sistemleri (KMS) ve mimarinin tamamı
- 7. Kurumsal yazılım ve merkezi veri tabanı
- 8. Kurumsal sistemlerin faydaları
- 9. Tedarik zinciri süreçleri: Plan, Source, Make, Deliver, Return
- 10. Lojistik, Just-in-Time ve bullwhip etkisi
- 11. Tedarik zinciri uygulamaları, stratejileri ve modelleri
- 12. Ara sınav öncesi genel tekrar
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin amacı ve kurumsal uygulama mimarisi

Ders, önceki haftanın son konusu olan kurumsal uygulama mimarisinin yeniden ve daha ayrıntılı ele alınmasıyla başlar. Hoca önceki hafta bu konuyu, hangi başlıkların işleneceğini göstermek için hızlı geçtiğini söyler. Bu derste bakılacak sorular şunlardır: kurumsal uygulamaların yapısı nedir, işletmelere faydası nedir, eski geleneksel uygulamalardan farkı nedir ve günlük uygulamalarda nasıl kullanılır.

### 1.1 Piramit ve elipsler

Temel şekil, önceki derslerden bilinen bilgi sistemi piramididir (ekrandan, 00:05:00). Piramidin dikey dilimleri işletmelerde genel olarak görülen fonksiyonel alanlardır:

- Satış ve pazarlama (Sales and Marketing)
- Üretim (Manufacturing and Production)
- Finans ve muhasebe (Finance and Accounting)
- İnsan kaynakları (Human Resources)

Kurumsal uygulama mimarisinde bu dikey alanlar birbirinden bilgi alarak çalışır. Şeklin üzerine iki elips çizilmiştir:

- **Yatay elips:** solunda tedarik zinciri yönetim sistemleri (Supply Chain Management Systems), sağında müşteri ilişkileri yönetim sistemleri (Customer Relationship Management Systems) yer alır. Bu elips bütün dikey alanları çevreler. Sol üstteki "Suppliers, Business Partners" (tedarikçiler, iş ortakları) SCM'ye, sağ üstteki "Customers, Distributors" (müşteriler, dağıtıcılar) CRM'ye bağlıdır.
- **Dikey elips:** ortada, yukarıda kurumsal sistemler (Enterprise Systems), aşağıda bilgi yönetim sistemleri (Knowledge Management Systems) bulunur. Elipslerin içinde birimler arasında çift yönlü "Processes" okları vardır.

Hoca bilgi yönetim sistemlerini, alt, orta ve üst yönetim kademelerinin hepsinde bilgi aktarımını sağlayan; alttaki günlük işlemleri arşivleyip daha sonra karar alma aşamasında kullanılmasını sağlayan yapı olarak tanıtır. Kurumsal sistemler ise bütün kurumun altyapısında kurumla ilgili temel işlemleri, kurumun kurallarını, yazışmalarını ve sistem tanımını oluşturan elemanları taşır. Böylece SCM, CRM ve KMS uygulamaların birbiriyle ilişkilendirilerek yürütülmesini sağlar.

## 2. Geleneksel yapı, kurumsal sistemler ve ERP

### 2.1 Geleneksel yapı

Önceki hafta da gösterilen şekilde (ekrandan, 00:10:00) üstte iş fonksiyonları (Business Functions), altta bunlara ait bilgi sistemleri (Information Systems) vardır:

| İş fonksiyonu | Bilgi sistemi |
|---|---|
| Manufacturing and Production | Manufacturing and Production Systems |
| Finance and Accounting | Finance and Accounting Systems |
| Sales and Marketing | Sales and Marketing Systems |
| Human Resources | Human Resources Systems |

Her fonksiyon ile sistemi arasında "Business processes" okları vardır. Şeklin solunda kurum sınırının (Organizational Boundaries) dışında tedarikçiler (Vendors), sağında müşteriler (Customers) bulunur. Hoca bu yapıda her birimin bilgi sisteminin ayrı olduğunu, iş süreçleri çerçevesinde ayrı ayrı çalıştığını ve gerekirse birbirinden bilgi aldığını anlatır. Kurum sınırlarının dışında da satın alma yapılan kurumlarla ve müşteri kurumlarla ilişki vardır.

### 2.2 ERP

Bugün kurumlarda bunun yerine kurumsal sistemler, yani ERP (Enterprise Resource Planning) uygulamaları kullanılır. Birçok yazılım firması kurumlara genel ERP yazılımları hazırlar ve satar.

ERP, bütün anahtar iş süreçlerinin iletişimini ve bütünleşmesini kurum seviyesinde sağlayan bilgi sistemidir. Birçok iş sürecini modeller ve otomatik hale getirir. Genel ERP sistemlerinin yanında alana özgü ERP sistemleri de vardır; hoca tekstil alanında ve farklı üretim alanlarında kullanılan ERP yazılımlarını örnek verir.

Kurumsal sistemin yapısında ortada bir kurumsal sistem, yani bir ERP yazılımı vardır. Bu sistem kurumun iş süreçlerini tanımlar ve temel uygulamaları yürütür. CRM ve SCM gibi destek yazılımları bu sisteme bağlanır. Kurumsal sistem üretime, finans ve muhasebeye, insan kaynaklarına ve satış-pazarlamaya hizmet verir; kurum sınırının dışında da tedarikçilerle ve müşterilerle iletişimi kurar.

## 3. Tedarik zinciri, tedarik zinciri yönetimi ve SCM sistemi

### 3.1 Üç tanım

Hoca üç kavramı ayrı ayrı tanımlar (ekrandan, 00:15:00):

- **Supply Chain Management Systems (SCM):** "Automate flow of information between firm and suppliers to optimize production and delivery." Üretim ve teslimatı en iyi hale getirmek için firma ile tedarikçiler arasındaki bilgi akışını otomatikleştirir.
- **Supply Chain Management:** "Close linkage of activities involved in buying, making, moving a product." Bir ürünün satın alınması, yapılması ve taşınmasıyla ilgili aktivitelerin birbirine sıkıca bağlanmasıdır.
- **Supply Chain:** "Network of organizations and business processes for production and distribution of products." Ürünlerin üretimi ve dağıtımı için kurumlar ve iş süreçlerinden oluşan ağdır.

Hoca, SCM'nin yalnız üretimi değil üretimden sonraki dağıtım tarafını da modellediğini vurgular: üretimden sonraki depolama sistemi de SCM'nin içindedir. Tedarik zinciri yönetimini ham maddenin satın alınması, ürünün üretilmesi ve dağıtım için hareket ettirilmesini kapsayan aktivitelerin kapalı halkası olarak da tarif eder. Bu işleri otomatikleştiren bilgi sistemi SCM sistemidir.

### 3.2 Tedarik zinciri şekli

Tedarik zinciri şekli (ekrandan, 00:20:00) şöyledir:

```text
Tier 3 Suppliers -> Tier 2 Suppliers -> Tier 1 Suppliers
  -> Supplier <-> Manufacturer <-> Distributor <-> Retailer <-> Customer

Üst akış (soldan sağa):  Capacity, inventory level, delivery schedule, payment terms
Alt akış (sağdan sola):  Orders, return requests, repair & service requests, payments

Upstream:   tedarikçi kademeleri tarafı
Downstream: üreticiden sonra dağıtıcı, perakendeci ve müşteri tarafı
```

Hoca şekli şöyle okur. Firmanın üretim birimi kapasite ve envanter seviyesi bilgilerini üretir: depoda ne kadar ham madde var, kapasite nedir, envanter seviyesi nedir, dağıtım iş listesi nedir, ödemeler nelerdir. Bunlar soldan sağa giden bilgi akışındadır.

Yukarıda tedarikçiler vardır: firmanın üretim biriminin gerekli ham maddeleri aldığı kurumlar. Ham maddeyi doğrudan üreten farklı küçük firmalar vardır, bunlardan toplayan üstteki firmalar vardır; yani arada firmalar zinciri bulunur. Tedarikçinin alt tedarikçilerden aldığı ürün akışının modellenmesine **upstream** denir. Firma tarafından tek bir tedarikçi görülür ama onun da katmanları vardır.

Ürün elde edildikten sonra dağıtıcılar, toptancılar ve müşteriler gelir. Müşterinin siparişleri, iade istekleri, tamir-servis istekleri ve ödemeleri sağdan sola doğru akar; hoca bu tarafı **downstream** olarak anlatır. Soldan sağa doğru da tedarikçiye kapasite bildirilir (ne kadar ham madde isteniyor), envanter seviyesi kontrol edilir (hangi üründen ne kadar var); dağıtılmak üzere depoda bekleyen üretilmiş ürün de envanterin parçasıdır.

> **Ek bilgi (derste anlatılmadı):** Kaynak kitapta (Laudon) upstream genellikle firmanın tedarikçileri ve onların tedarikçileriyle ilişkili kısmı, downstream ise ürünü son müşteriye ulaştıran dağıtım tarafını anlatır. Şekildeki "Upstream" ve "Downstream" parantezleri de büyük olasılıkla bu ayrımı gösterir; altyazıda hoca downstream'i müşteriden geriye gelen bilgi akışı üzerinden açıklamıştır.

## 4. Bilgi sistemlerinin tedarik zincirine katkısı ve iş birliğine dayalı ticaret

### 4.1 Bilgi sistemleri paydaşlara ne sağlar

Hoca bilgi sistemi kullanımının tedarik zinciri ortaklarına sağladıklarını sıralar:

- Ne kadar, ne üretileceğine, depolanacağına ve taşınacağına; bunların ne zaman yapılacağına karar vermek.
- Siparişleri hızlı aktarmak ve siparişlerin durumunu izlemek.
- Envanteri kontrol etmek ve yönetmek.
- Envanter, ulaşım ve depolama maliyetlerini azaltmak. Neyin ne kadar lazım olduğu bilgisi iyi akarsa depoda yalnız gerekli ürünler saklanır ve depo maliyeti düşer; taşıma aracı ve güzergah önceden belirlendiği için ulaşım maliyeti de azalır.
- Gönderileri, yani yolda olanları izlemek.
- Gerçek müşteri taleplerine dayalı üretim planlaması yapmak.
- Ürün tasarımındaki değişiklikleri hızlıca aktarmak.

Hoca, maliyetler konusunda lojistiğin tedarik zinciriyle ilgili önemli bir konu olduğunu ve tanımına sonra geleceğini söyler (bkz. Bölüm 10).

### 4.2 İş birliğine dayalı ticaret (Collaborative commerce)

Tedarik zinciri yönetimiyle birlikte ticarette iş birliği de önem kazanır. İş birliğine dayalı ticaret, işin farklı birimlerle iş birliği halinde yapılmasıdır. Şekilde (ekrandan, 00:25:00) ortada firmanın extranet ya da özel ağı (Firm Extranet or Private Network) vardır ve beş taraf bu ağla çift yönlü bağlıdır:

| Taraf | Paylaştığı bilgi |
|---|---|
| Engineers (mühendisler) | Design documents (tasarım belgeleri) |
| Manufacturing (üretim) | Bills of material, demand forecasts, order status |
| Sales and Marketing | Marketing coordination |
| Customers (müşteriler) | Orders, product modification requests |
| Suppliers (tedarikçiler) | Replenishment, price schedules |

Hoca tabloyu şöyle açar: mühendisler tasarım belgelerini üretim birimiyle daha hızlı paylaşır; üretim birimi malzeme listelerini, talep tahminlerini ve sipariş durumlarını daha hızlı izler; satış-pazarlama pazarlamadaki koordinasyonu sağlar; müşteriler siparişlerini ve üründeki değişiklik isteklerini daha kolay iletir; tedarikçiler fiyat listelerini ve ürün aktarımlarını daha hızlı paylaşır.

> **Ders sonrası not:** Hoca üretim birimi için "ham maddelerin faturaları" dedi; slayttaki ifade "Bills of material", yani malzeme listesidir (bir ürünün hangi parça ve ham maddelerden oluştuğunu gösteren liste), fatura değildir.

Bu yapıda planlama, tahmin ve ürün aktarımı (stok yenileme) bir iş birliği çalışması olarak yürütülebilir. Paydaşlar talep tahminlerini, ürün geliştirme ve üretim planlarını, gönderimdeki koordinasyonu, deponun ve stokun durumunu birbirleriyle paylaşır.

İş birliği işletmelerde şu alanlarda görülür: ürün tasarımı ve geliştirme, servis ve destek, tedarik zincirinin koordinasyonu, lojistik, satış desteği ve satış eğitimleri, pazarlama kanallarının yönetimi.

## 5. Müşteri ilişkileri yönetimi (CRM)

### 5.1 Tedarik zincirinden CRM'e geçiş

Hoca, tedarik zincirinin bir ucunda CRM'in bulunduğunu ve ikisinin bir noktada birleştiğini söyler. Tedarik zinciri şeklinde üretimden sonra dağıtım kanallarına, toptancılara ve müşteriye doğru sağa gidildiğinde CRM'e doğru kayılır.

### 5.2 Tanım

CRM slaytında (ekrandan, 00:30:00) üç madde vardır:

- "Manages ways used to deal with existing and potential customers": var olan ve potansiyel müşterilerle ilişkiyi yönetir.
- "Both a business and technology discipline": hem işletmecilik hem teknoloji disiplinidir.
- "Uses information systems to coordinate all customer interaction processes in sales, marketing, and service": satış, pazarlama ve servisteki bütün müşteri etkileşim süreçlerini koordine etmek için bilgi sistemlerini kullanır.

Hoca CRM'in neden iki disiplin istediğini açıklar. İşletmecilik tarafında pazarlama, satış ve müşteri ilişkileri kavramlarını bilmek gerekir. Teknoloji tarafında ise CRM'in altında büyük veri kullanımı, veri saklama ve depolama, veri tabanı uygulamaları; talep tahmini oluşturmak ve müşterinin satın alma hareketlerini belirlemek için veri madenciliği ve yapay zeka uygulamaları; iyi bir veri tabanı yönetim sistemi bulunur.

CRM bütün müşteri hareketlerini izler. Müşteri memnuniyetini, müşteri kazancını en iyi hale getirmek ve müşterinin kaçma ihtimalini azaltmak için toplanan veriyi analiz eder. Pazarlama tarafını canlandırır; promosyonlar gibi pazarlama kullanımları uygulama alanlarının önemli bir kısmıdır.

### 5.3 CRM bileşenleri

CRM şeklinde (ekrandan, 00:35:00) üç dilim ve bir hedef listesi vardır:

| Dilim | İçerik |
|---|---|
| Sales | Telephone sales, Web sales, Field sales, Retail sales |
| Marketing | Campaign data, Content, Data analysis |
| Customer Service | Call center data, Web self-service data, Field service data, Wireless data |

Hedefler: Unified view of customers (müşterilerin birleşik görünümü), Consistent message to customers (müşterilere tutarlı mesaj), End-to-end customer care (uçtan uca müşteri bakımı), Long-term customer relationships (uzun vadeli müşteri ilişkileri), Identification of best customers (en iyi müşterilerin belirlenmesi).

Hoca satış tarafında eski satış türlerinin de (telefonla satış, alan satışları, toptan satış) web satışıyla birlikte hâlâ desteklendiğini; pazarlamada reklam kampanyaları ve sonraki reklam planlaması için veri analizi yapıldığını, potansiyel müşterilerin yakalandığını; müşteri servisinde müşterinin sonraki şikâyet ve isteklerinin çağrı merkezi, web ve alan servisleriyle toplandığını anlatır. Veri analizi ve veri madenciliği yapısının ilerideki derslerde ayrıntılı işleneceğini söyler.

## 6. Bilgi yönetim sistemleri (KMS) ve mimarinin tamamı

### 6.1 Mimariye geri dönüş

Hoca ilk şekle dönerek o ana kadar görülenleri toplar: SCM ve CRM, yatay elips içinde işlenmiştir. Satış-pazarlama, üretim, finans ve insan kaynakları dikey boyutlarının hepsini SCM ve CRM kullanır. SCM tarafında tedarikçiler ve iş ortakları, CRM tarafında müşteriler, dağıtıcılar ve dağıtım kanalları bu sistemlerden destek alır.

Hoca şekle insan kaynakları sistemlerini de ayrı bir parça olarak eklemeyi önerir, yani yapıya dört parça olarak da bakılabilir. İnsan kaynaklarında yalnız çalışanların takibi değil, uygun kişilerin işe alınması, ne tür insan talebi olduğunun ve çalışan ihtiyacının tahmini, yetenek geliştirme gibi yapay zekayla ilişkilendirilen birçok uygulama vardır. ERP uygulamalarında HR da başka modüllerle bütünleşiktir. Bu sistemler dikey boyutları uçtan uca, birinin bıraktığı yerden diğerinin başladığı şekilde birlikte çalıştırır.

Yukarıdan aşağıya uzanan dikey elipste kurumsal sistemler kurumun iç yapısıyla ilgili süreç tanımlarını yapar; KMS ise çeşitli uygulamalarla elde edilen bilginin karar almada kullanılmasını sağlar.

### 6.2 KMS tanımı ve rolü

KMS slaytı (ekrandan, 00:40:00):

- "Collect relevant knowledge and experience in firm to support business processes and management decisions": iş süreçlerini ve yönetim kararlarını desteklemek için firmadaki ilgili bilgi ve deneyimi toplar.
- "Manage and distribute documents and other digital knowledge objects": belgeleri ve diğer dijital bilgi nesnelerini yönetir ve dağıtır.

Hoca KMS'yi şöyle örnekler: üst yönetimde varılan kararları ve planlamaları alt yönetime aktarmak, alt yönetimdeki bilgi akışını üst yönetime göndermek ve kurum içinde birtakım standartları yerleştirmek bilgi yönetim sistemleriyle yapılır. KMS'nin rolü bilgiyi **toplamak, saklamak, dağıtmak ve uygulamak** (karar alma ve planlamada kullanmak) olarak özetlenir.

### 6.3 ERP'nin alt başlıkları

Bu noktada ERP'nin alt başlıkları şöyle toplanır: tedarik zinciri yönetimi (SCM), müşteri ilişkileri yönetimi (CRM), insan kaynakları (HR), kurumsal sistem (kurumdaki temel işleyişi oluşturan çekirdek) ve bütün yönetim kademeleri arasında karar ve planlamaların aşağıya, bilgi birikiminin yukarıya aktarılmasını sağlayan bilgi yönetim sistemi. Bunların hepsi ERP sistemlerinde bütünleşik çalışır.

Bir kurumun ERP'ye sahip olmasının üç yolu vardır:

- Hazır bir ERP yazılımını alıp kendi bünyesine uyarlamak.
- Kendine özgü bir ERP sistemi geliştirmek.
- Yazılım firmalarının kurumun faaliyet gösterdiği üretim alanına özgü hazırladığı ERP yazılımını alıp kendine daha kolay uyarlamak.

## 7. Kurumsal yazılım ve merkezi veri tabanı

Kurumsal yazılım (Enterprise Software), bütün iş süreçlerinde ve işletmedeki fonksiyonlarda kullanılacak veriyi sağlayan; finans, muhasebe, insan kaynakları, üretim ve satış-pazarlama için bütünleşik yazılım modülleri setidir. Böyle bir yazılımda merkezi bir veri tabanı vardır ve bu veri tabanı bütün birimlere bilgi aktarır.

Merkezi veri tabanı şekli (ekrandan, 00:45:00) şöyledir:

| Birim | Veri tabanına giden bilgiler |
|---|---|
| Finance & Accounting | Cash on hand, Accounts receivable, Customer credit, Revenue |
| Human Resources | Hours worked, Labor cost, Job skills |
| Manufacturing & Production | Materials, Production schedules, Shipment dates, Production capacity, Purchases |
| Sales & Marketing | Orders, Sales forecasts, Return requests, Price changes |

Hoca bu şekli "sizin biraz daha iyi anlayacağınız şekilde, daha teknik" bir bakış olarak sunar. Finans ve muhasebeden eldeki nakit, muhasebe kayıtları ve müşteri kredileri; insan kaynaklarından çalışma saatleri, iş gücü maliyetleri ve çalışanların işle ilgili yetenekleri; üretimden ham maddeler, üretim planları, ürünlerin gönderilme bilgileri, üretim kapasitesi ve ham madde satın alma bilgileri; satış-pazarlamadan siparişler, satış tahminleri, iade istekleri ve fiyat değişiklikleri veri tabanına gider. Bu bilgiler diğer birimlerle de paylaşılır.

> **Ders sonrası not:** Hoca finans birimi için "muhasebe kayıtları" dedi; slayttaki ifade "Accounts receivable", yani alacak hesaplarıdır.

Hoca bu şeklin, dersin başındaki mimarinin veri tabanı ve işlemler eklenmiş biçimi olduğunu belirtir.

## 8. Kurumsal sistemlerin faydaları

Hoca kurumsal sistemlerin faydalarını dört açıdan sıralar:

- **Firma yapısı ve organizasyon:** kurum açısından tek bir organizasyon yapısı vardır ve bilgi sistemi de bu tek yapıya hizmet eden ERP'dir.
- **Yönetim:** firma bazında bilgi tabanlı yönetim süreçleri oluşur; alt, orta ve üst kademe yönetimdeki işlemlerin hepsi firma bazında bilgiye dayanır.
- **Teknoloji:** satış-pazarlama, üretim ve insan kaynakları için ayrı ayrı programlar yerine birleştirilmiş bir platform bütün birimlere hizmet verir; farklı altyapılarla uğraşılmaz.
- **İşletmecilik:** işlemler daha etkin yürür ve daha iyi hizmet vermek için müşteri yönelimli iş süreçleri oluşur.

## 9. Tedarik zinciri süreçleri: Plan, Source, Make, Deliver, Return

Hoca tedarik zincirine kurumsal uygulamalar çerçevesinde daha geniş bakmak için önce tanımları tekrar sorar: tedarik zinciri nedir, tedarik zinciri yönetimi nedir, tedarik zinciri yönetim sistemi nedir. Tedarik zinciri, ürünlerin üretimi ve dağıtımı aşamasındaki iş süreçlerinin ve kurumsal yapının oluşturduğu ağdır. Sonra zincirde hangi işlemlerin olduğuna geçer.

### 9.1 Beş adım

Tedarik zinciri süreçleri beş iş adımından oluşur: planla, kaynağı elde et, yap, dağıt, geri dönüşleri gerçekleştir.

- **Plan:** taleplerle tedariki dengeleyerek bir tedarik hareketi geliştirmek. Hangi talepler var, bu talepler için nasıl bir tedarik yapılacak, talep ile tedarik nasıl dengelenecek sorularına göre planlama yapılır.
- **Source (kaynak elde et):** belirli bir ürün ya da hizmeti yaratmak için ihtiyaç duyulan ürün ve hizmetlerin elde edilmesi. Hoca bunun hizmet sektöründe hizmet üretimi de olabileceğini belirtir; ham maddenin alınması bu adımdadır.
- **Make (yap):** planlanan ya da gerçek talebi karşılamak için bir ürünün üretimine başlanmasından bitirilmesine kadar olan süreçler; örneğin üretim aşaması.
- **Deliver (dağıt):** slayttaki tanımla "Processes that provide finished goods and services to meet actual or planned demand", yani gerçek ya da planlanan talebi karşılamak için bitmiş ürün ve hizmetleri sağlayan süreçler (ekrandan, 01:15:00).
- **Return (iade):** "Processes associated with returning products or receiving returned products", yani ürünlerin iade edilmesi ya da iade edilen ürünlerin alınmasıyla ilgili süreçler (ekrandan, 01:15:00).

### 9.2 Süreç şekli

Süreç şekli (ekrandan, 01:20:00):

```text
Plan     (tüm süreci kapsayan üst ok)
         - Balance resources with requirements
         - Align supply chain plan with business financial plan

Source  ->  Make  ->  Deliver
Source:  Identify suppliers, Schedule deliveries, Manage inventory
Make:    Schedule production, Evaluate quality & performance, Manage work in process
Deliver: Select carriers, Route shipments, Manage warehouses, Invoice customers

Return  (Deliver'dan geriye doğru ok)
         Authorize returns, Schedule returns, Receive returns, Issue return credit
```

Hoca her kutuyu açar:

- **Plan:** iki denge kurulur. Birincisi kaynaklarla gereksinimlerin, yani taleplerle kaynakların dengelenmesidir. İkincisi, yapılan tedarik zinciri planının işletmenin finans planıyla örtüşmesidir; plan yapılırken bunun işletmenin finans planıyla uyumlu olup olmadığı her zaman göz önünde tutulur.
- **Source:** tedarikçiler belirlenir, teslimat iş listesi oluşturulur ve envanter (ham madde envanteri) yönetilir.
- **Make:** üretim iş listesi oluşturulur, kalite ve performans değerlendirilir, süreçteki iş yönetilir. Hoca bu aşamada üretilen ürünlerin kalitesinin ve üretim yapanların performansının izlenmesini en önemli işlerden biri olarak vurgular.
- **Deliver:** taşıyıcı seçilir (taşıma dış firmaya mı yaptırılacak, firmanın kendi taşımacılığı var mı), gönderilerin rotası (güzergahı) belirlenir, gönderilen yerlerdeki ya da gönderime kadar ürünün tutulduğu depolar yönetilir, müşterilere fatura ulaştırılır.
- **Return:** iadeler onaylanır, listelenir ve planlanır, iadeler alınır; iade kararı verildiğinde paranın geri ödenmesi (iade kredisi) işlemleri yapılır.

> **Ek bilgi (derste anlatılmadı):** Plan, Source, Make, Deliver, Return ayrımı, tedarik zinciri yönetiminde yaygın kullanılan SCOR (Supply Chain Operations Reference) modelinin temel süreçleridir. Kaynak kitaptaki şekil büyük olasılıkla bu modele dayanır.

## 10. Lojistik, Just-in-Time ve bullwhip etkisi

### 10.1 Lojistik

Tedarik zincirinde dağıtım işlemi vardır; ayrıca kaynakların üretime aktarılması ve üretilenlerin dağıtılması vardır. Lojistik bu noktada devreye girer: bir ürün ya da hizmetin ulaştırılmasını etkileyen bütün faktörlerin planlanması ve kontrolüdür. Hoca lojistiğin yalnız kamyon ya da ulaşım aracı ve güzergah belirlemek olmadığını, bunlarla ilgili bütün faktörlerin planlanması ve kontrolü olduğunu vurgular. Yalnız bu alanda hizmet veren firmalar vardır. Ürünlerin bozulmadan, ham maddenin zarar görmeden aktarılması; hizmet sektöründe de hizmetin yerine getirilmesi için taşıma işi ve bunun altyapısının kurulması lojistik alanına girer.

### 10.2 Just-in-Time

Slayttaki tanım (ekrandan, 01:25:00): "Scheduling system for minimizing inventory by having components arrive exactly at the time they are needed and finished goods shipped as soon as they leave the assembly line." Yani parçaların tam ihtiyaç duyuldukları anda gelmesini ve bitmiş ürünlerin montaj hattından çıkar çıkmaz gönderilmesini sağlayarak envanteri en aza indiren planlama sistemidir.

Hoca bunu şöyle açar: depo maliyetini azaltmak için üretim sonunda elde edilen ürünler ya da ham maddeler, toplama hattından gönderilmesi istenen yere çok kısa sürede aktarılır. Tedarikçiden üretime, üretimden dağıtıcıya, toptancıya ve müşteriye aktarımda tedarik edilen ham madde tam zamanında ürün haline getirilir ve müşteriye aktarılır; böylece envanter ve depo maliyeti en aza iner. Bir varlığın (ham madde ya da üretimden çıkan bir birim) toplama alanında mümkün olduğunca az tutulması hedeflenir.

### 10.3 Bullwhip etkisi

Slayttaki tanım (ekrandan, 01:25:00): "Distortion of information about demand for a product as it passes from one entity to the next across the supply chain." Yani bir ürünün talep bilgisinin tedarik zincirinde bir halkadan diğerine geçerken bozulmasıdır.

Hoca, tedarik zincirinde bir sonraki aşamaya geçiş için gerekli talep bilgisinin nasıl dağıtılacağının ve aktarılacağının, zincirin şekline karar vermede önemli olduğunu söyler. Bullwhip etkisi slaytının son sayfasındaki şekilde (ekrandan, 02:30:00) tedarik zinciri şeklinin altına her halka için bir dalgalanma grafiği çizilmiştir: müşteri tarafındaki küçük dalgalanma, perakendeci, dağıtıcı, üretici ve tedarikçi kademelerine doğru gittikçe büyür. <!-- BELİRSİZ: Hoca bu şekli derste ayrıca anlatmadı; altyazıda terim "valvip/bavip etkisi" olarak geçiyor. -->

> **Ek bilgi (derste anlatılmadı):** Bullwhip (kamçı) etkisinde her halka, aldığı siparişlere güvenlik payı ekleyerek kendi siparişini verir; böylece son müşterideki küçük talep değişimi zincirin başına doğru büyüyerek ulaşır ve gereksiz stok ya da stok yetersizliği oluşur. Talep ve stok bilgisinin bilgi sistemleriyle bütün halkalarla paylaşılması bu etkiyi azaltmanın temel yoludur.

## 11. Tedarik zinciri uygulamaları, stratejileri ve modelleri

### 11.1 Planlama ve talep planlama

Hoca tedarik zinciri yönetim uygulamalarına geçer. Kaynak kitaptaki slaytta (ekrandan, 01:30:00) iki tanım vardır:

- "Supply Chain Planning Systems: Enable a firm to generate demand forecasts for a product and to develop sourcing and manufacturing plans." Tedarik zinciri planlama sistemleri bir ürün için talep tahmini üretmeyi, kaynak elde etme ve üretim planları geliştirmeyi sağlar.
- "Demand Planning: Determining how much product a business needs to make to satisfy all its customers' demands." Talep planlaması, bütün müşteri taleplerini karşılamak için ne kadar ürün yapılması gerektiğinin belirlenmesidir.

Hoca talep tahmininin önemli bir karar olduğunu, üretim fazlası olmaması için ne kadar üretileceğinin bununla belirlendiğini söyler. Planla, kaynağı elde et, yap, dağıt ve geri dönüşleri topla adımlarının hepsinde talep tahmini ve talep planlaması önem taşır. Tedarik zinciri uygulamaları ayrıca dağıtım merkezlerinde dağıtımın ne kadar etkin yapılacağını ve ürünlerin bu merkezlerde ne kadar az bekleyeceğini de düzenler.

### 11.2 Ürün tipine göre strateji

Farklı ürünler için farklı tedarik zinciri stratejileri geliştirilir:

- **İşlevsel (fonksiyonel) ürünler:** kâr marjı daha düşüktür ve talep tahmini yapmak daha kolaydır.
- **Yenilikçi (inovatif) ürünler:** kâr marjı daha yüksektir ama talep miktarını tahmin etmek daha zordur.

### 11.3 Push-based ve pull-based modeller

Hoca internet kullanımının önemine değinerek, tedarik zinciri modeli kurulurken push-based ve pull-based yaklaşımların söz konusu olabileceğini anlatır.

- **Push-based (itme) model:** üretim tahminlere dayanır. Önceki yılların, dönemlerin ve diğer bölgelerin satışlarına göre ne kadar satış olabileceği tahmin edilip üretim planlanır. Envanter miktarı da toptancının stoku da bu tahminlere göre oluşturulur. Müşteri aradığı ürünü rafta hazır bulur, ama soldan sağa doğru müşterinin ne kadar satın alacağı tamamen üretici firmanın tahminine bağlıdır.
- **Pull-based (çekme) model:** müşteri istedikçe ürün zincirden çekilir, adı da buradan gelir. Müşteri sipariş verir, siparişe göre stok bilgisi gönderilir, depo üreticiyi bekler; üretici de bu siparişe göre ham madde alır.

> **Hocanın vurgusu:** İki modelden biri her zaman doğru değildir. Eskiden tek bir yaklaşım uygulanırken bugün iş alanına, ürüne ve ortamın durumuna göre karar verilen bir yapıda ilerlenir.

Bu iki modelin dışında da işletmelerde başka tedarik zinciri modelleri uygulanır; hoca şubeler arasında aktarmayı örnek verir.

### 11.4 Faydalar ve sonraki konular

Tedarik zinciri yönetiminin faydaları müşteriye hizmet ve cevap vermede gelişme, nakit kullanımında iyileşme ve maliyette azalmadır. İş süreçlerindeki farklılıklara göre başka iyileşmeler de olabilir.

Hoca CRM'in ayrıntılarına sınav sonrasında gireceğini söyler. Hem iş ortakları hem müşterilerle ilişki yönetiminin CRM ve PRM (iş ortağı ilişkileri yönetimi) olarak görülebileceğini; iş ortakları arasındaki kurumlar arası ilişkilerin de CRM'e benzer bir uygulamayla yürüdüğünü belirtir. İleride müşteri kaçışı (churn), işlemsel CRM ve analitik CRM gibi farklı CRM yapıları; özellikle veri ambarı, OLAP ve veri madenciliği kavramlarıyla analitik CRM'e geçiş işlenecektir.

## 12. Ara sınav öncesi genel tekrar

Dersin son bölümünde hoca dersin ana konularını özet slaytlarla tekrar eder.

### 12.1 Dersin konu haritası

Yönetim bilgi sistemleri dersi, sistem analizi dersinden hatırlatmalarla sistem kavramıyla başladı. Sonra bilgi sistemi ve bilgi sistemi tipleri, işletme ortamında bilgi sistemlerinin etkisi, işletme yönetim kademeleri, işletme organizasyonu ve temel işletmecilik fonksiyonları işlendi. Ardından kurumsal uygulamalar ve bütünleşik iş süreçleri; tedarik zinciri yönetimi, müşteri ilişkileri yönetimi, muhasebe-finans yönetimi, insan kaynakları ve satış-pazarlama uygulamaları geldi (ekrandan, 01:55:00). Bu derste kurumsal bilgi yönetimi (KMS) de görüldü. İleride kurumsal yapay zeka uygulamaları, kurumlarda karar verme süreçleri, karar destek sistemi örnekleri, veri madenciliği ve veri ambarı; işletme bilgi sistemlerinin planlanması, kurumsal strateji ve bilgi sistemlerinde proje yönetimi işlenecektir.

### 12.2 Sistem kavramı

Sistem, girdi, çıktı, ortam ve sistemi oluşturan bileşenlerden oluşan, birbiriyle ilişkili elemanların bir hedef doğrultusunda bir amacı gerçekleştirmek üzere bir araya gelmesidir. Biyolojik sistem, bilgisayar sistemi ve sosyal sistem örnektir. Bilgi sistemi, bilgi ihtiyacı için toplama, işleme ve saklama yapan, birbiriyle ilişkili elemanların toplamıdır; hedef, içinde çalıştığı sistemin işini daha hızlı ve daha doğru yapmaktır.

Sistemin karakteristikleri: sistem birbiriyle ilişkili alt sistemlerden oluşur, fonksiyonel bir bileşimi vardır, sistem sınırları ve otomasyon sınırları vardır. Alt sistemler bileşenlerden oluşur; bileşenler arasında iyi tanımlanmış ilişkiler vardır ve hepsi bir hedefi gerçekleştirmek için çalışır.

Sistem sınırı ve otomasyon sınırı şekli (ekrandan, 02:00:00) iç içe üç kutudur:

```text
Environment Surrounding the System          (sistemi çevreleyen ortam)
  [System boundary]
  Manual Part of the System                 (sistemin elle yürüyen kısmı)
    [Automation boundary]
    Automated Part of the System            (sistemin otomatik kısmı)
```

Hoca bunu üniversite örneğiyle açıklar: üniversitenin etrafındaki ortam sistemin çevresidir, üniversite sistemdir; öğrenci bilgi sistemi ve personel bilgi sistemi gibi uygulamalar üniversitedeki işlerin daha iyi çalışmasını sağlayan otomasyon kısmıdır. Bunlar bütünleşik olursa bütün sistem daha iyi çalışır.

Sistemsel düşünmede bir sistemi tanımlamak için alt sistemleri kapsamak, karakteristikleri ve fonksiyonları tanımlamak, sistem sınırlarını belirlemek, sistemin hangi girdileri alıp hangi çıktıları verdiğini ve alt sistemler arasındaki ilişkiyi ortaya koymak gerekir.

Hoca bir işletme örneği de hatırlatır: üretim sistemi envanter sistemiyle ve müşteri destek sistemiyle ilişkilidir. Müşteri destek sistemine bakıldığında müşteri bakım, sipariş giriş, sipariş doldurma ve ürün kataloğu alt sistemleri görülür; bunlar da envanter yönetim sistemi ve üretim sistemiyle ilişkilidir.

### 12.3 Bilgi sistemi tipleri ve sistem analisti

Bilgi sistemi tipleri: işlemsel bilgi sistemi (TPS), yönetim bilgi sistemi (MIS), üst yönetim bilgi sistemi (EIS; Laudon'un kitabında Executive Support System olarak da geçer) ve karar destek sistemi (DSS). DSS insan kararlarını destekler; DSS'den çıkan bilgi üst yönetim bilgi sistemine aktarılabilir.

Hangi bilgi sisteminin uygun olduğuna ve incelenen yapıda nasıl bir sistem kurulacağına sistem analisti karar verir. Analistin teknik bilgisinin yanında işletmecilik bilgisi olmalıdır: kurumun yapısı nedir, organizasyonlar nasıl yönetilir, kurumda hangi iş tipleri vardır, bu aktiviteleri yapan aktörler kimlerdir, bir organizasyon ne yapar ve başarılı olması ne demektir, strateji ve planlar nelerdir, kurum kültürü nedir.

Analist ayrıca insan ilişkileri bilgi ve becerisine sahip olmalıdır (ekrandan, 02:05:00):

- En önemli kişiler arası beceri: başkalarıyla açık ve etkin iletişim kurmak.
- Analist ekip üyeleri ve müşterilerle çalıştığı için insanların nasıl düşündüğünü, nasıl öğrendiğini, değişime nasıl tepki verdiğini, nasıl iletişim kurduğunu ve nasıl çalıştığını ("aktiviteler" ve "aktörler") anlamalıdır.
- Diğer alanlar: görüşme yapma, dinleme ve gözlem becerisi; iyi yazılı ve sözlü sunum; ekip içinde çalışabilme.

Hoca bilgi sistemlerinin artık tek başına bir bilgisayarcının geliştireceği bir yapı olmadığını vurgular.

### 12.4 İşletmelerde bilgi sistemi tipleri piramidi

> **Hocanın vurgusu:** Bu ders, ileride yazılım geliştirilecek kurumların iç birimlerini ve oralarda gerçekleşen işlemleri anlamak hedefiyle açılmıştır. Bu yüzden bilgi sistemi tipleri piramidi, üzerindeki örnekler ve bunlara benzer örnekleri geliştirmek üzerinde çok durulmuştur.

Piramitte (ekrandan, 02:10:00) fonksiyonel alanlar satış-pazarlama, üretim, finans-muhasebe ve insan kaynaklarıdır; seviyeler işlemsel, yönetim ve stratejik seviyedir. Örnekler:

| Seviye | Örnekler |
|---|---|
| Stratejik (ESS) | 5 Year Sales Trend Forecasting, 5 Year Operating Plan, Profit Planning, Personnel Planning |
| Yönetim (MIS, DSS) | Sales Management, Sales Region Analysis, Inventory Control, Production Scheduling, Annual Budgeting, Profitability Analysis, Relocation Cost Control, Contract Cost Analysis |
| İşlemsel (TPS) | Order Processing, Material Movement Control, Payroll / Accounts Payable, Employee Recordkeeping |

Hoca seviyeleri şöyle özetler:

- **TPS:** günlük uygulamaları daha doğru ve daha hızlı yapar; günlük işlemleri günlük veriyle çalıştırır. Bordro sistemi tek amaca hizmet eden bir TPS'tir: ilgili veriyi okur ve bir rapor hazırlar. Her işletme biriminde hangi temel uygulamaya hangi TPS'in cevap verdiği tek tek incelenmişti.
- **MIS:** yönetim seviyesine hizmet eder, şirket verisine erişerek raporlar sağlar. Farklı TPS'lerden gelen veriyi işler ve düzgün raporlar üretir; örneğin birden fazla birimle ilgili veriyi kullanıp raporlayan bir MIS raporu yöneticilere bakış açısı verir. Satış yönetimi bir MIS uygulamasıdır.
- **DSS:** orta yöneticilere ileriye dönük kararlarda yardım eder; veri analizi yaparak karar oluşturur, farklı verileri analitik modellerle işler ve sorgulara cevap verir. Veri perspektifi geniş bir Excel tablosundan büyük veri uygulamalarına kadar uzanabilir. Satış bölge analizi bir DSS uygulamasıdır.
- **EIS/ESS:** stratejik seviyede üst yöneticilere hizmet eder; grafik ağırlıklı işlemler yapar ve yalnız kurum içi değil dış veriyle de ilişkilidir. Beş yıllık satış trend tahmini bu seviyededir.

### 12.5 Fonksiyonel alanlar ve birimler arası süreçler

Temel işletmecilik fonksiyonları, işletmedeki işleri anlamak için tek tek tekrarlanmıştı. Satış-pazarlamada alt seviyeden üst seviyeye sipariş işleme, fiyat analizi ve satış trend tahmini gibi uygulamalar vardır. Üretim sistemleri üretim süreçlerinin planlanmasını, geliştirilmesini ve bakımını yapar; malzemelerin elde edilmesini, depolanmasını ve erişimini sağlar; bunun için malzeme listesi, ham madde listesi, işlemler ve yetenek tanımları yapar. Üretim sistemleri için gösterilen tablo (ekrandan, 02:15:00):

| System | Description | Organizational Level |
|---|---|---|
| Machine control | Control the actions of machines and equipment | Operational |
| Production planning | Decide when and how many products should be produced | Management |
| Facilities location | Decide where to locate new facilities | Strategic |

Finans-muhasebe ve insan kaynakları sistemlerinin de hangi seviyede hangi uygulamaları olduğu görülmüştü. Hoca, dikey birimlerin tek başına çalışmadığını, birçok birimin birleşerek bir işlemi gerçekleştirdiğini hatırlatır: sipariş doldurma işleminde satış, muhasebe ve üretim birimleri arasında bilgi geçişi olur.

### 12.6 Kurumsal uygulamalar ve tedarik zinciri tekrarı

Hoca, derse sonradan katılanlar için kurumsal uygulamaları da kısaca tekrar eder: kurumsal uygulama mimarisi, kurumsal sistemler, SCM, CRM ve KMS kurumsal uygulamaların temel taşlarıdır; insan kaynakları da bunlara eklenir. Geleneksel yapıda dikey boyutların sistemleri ayrıydı, ERP'de ise ortadaki sistemden bütün dikey boyutlar bilgi alır ve ona bilgi gönderir.

Tedarik zinciri şekli yeniden ele alınır (ekrandan, 02:20:00 ve 00:20:00): üstteki oklar tedarikçiden üretime, dağıtıcıya, toptancıya ve müşteriye giden akışı; alttaki oklar müşteriden üreticiye, hatta tedarikçiye doğru giden sipariş, talep, iade, tamir ve ödeme akışını gösterir. Ortadaki kısım firmanın içi (üretici), dışındaki kısım upstream tedarikçi firmalar zinciridir; görünen tedarikçinin de küçük üreticilerden ham madde alan katmanları vardır.

**Soru:** Bir öğrenci, bu şekildeki akışın bütün firmalarda geçerli olup olmadığını sordu. **Cevap:** Hoca, şeklin genel bir akışı gösterdiğini; firma bir üretim firmasıysa farklı, başka tipte bir firmaysa farklı olacağını, zincirin firmanın tipine göre değiştiğini söyledi.

Ardından bilgi sistemlerinin tedarik zinciri katılımcılarına sağladıkları, iş birliğine dayalı ticaret ve iş birliğine dayalı planlama-tahmin süreçleri, CRM'de gerçekleşen işlemler ve kazanımlar, KMS'nin bilgiyi toplayıp saklayıp dağıtması ve uygulaması, kurumsal yazılımın yapısı ve merkezi veri tabanı şekli (ekrandan, 02:25:00), kurumsal sistemlerin dört açıdan faydaları, Plan-Source-Make-Deliver-Return süreçleri, lojistik, Just-in-Time, bullwhip etkisi ve push-pull yaklaşımları tekrar edilir. Hoca, siparişin müşteri tarafından oluşturulup üretimin buna göre yapılması gibi farklı yöntemlerin sonraki yıllarda geliştirildiğini de ekler.

## Örnek Sorular

1. (derste sözlü, 00:10:31) ERP ne işe yarar?

   > **Cevap (derste verildi):** ERP, bütün anahtar iş süreçlerinin iletişimini ve bütünleşmesini kurum seviyesinde sağlayan bilgi sistemidir. Birçok iş sürecini modelleyip otomatikleştirir; ortadaki tek kurumsal sistem ve merkezi veri tabanı üzerinden üretim, finans-muhasebe, insan kaynakları ve satış-pazarlamaya hizmet verir, kurum dışında tedarikçi ve müşterilerle iletişimi kurar.

2. (derste sözlü, 01:09:15) Tedarik zinciri nedir? Tedarik zinciri yönetimi nedir? Tedarik zinciri yönetim sistemi nedir?

   > **Cevap (derste verildi):** Tedarik zinciri, ürünlerin üretimi ve dağıtımı için kurumlar ve iş süreçlerinden oluşan ağdır. Tedarik zinciri yönetimi, bir ürünün satın alınması, yapılması ve taşınmasındaki aktivitelerin birbirine sıkıca bağlanmasıdır. Tedarik zinciri yönetim sistemi, üretim ve teslimatı en iyi hale getirmek için firma ile tedarikçiler arasındaki bilgi akışını otomatikleştiren bilgi sistemidir.

3. (derste sözlü, 00:21:56) Bilgi sistemi kullanımı tedarik zinciri paydaşlarına ne sağlar?

   > **Cevap (derste verildi):** Ne, ne kadar ve ne zaman üretileceğine, depolanacağına ve taşınacağına karar vermeyi; siparişleri hızlı aktarmayı ve izlemeyi; envanteri izleyip yönetmeyi; envanter, ulaşım ve depolama maliyetlerini azaltmayı; gönderileri izlemeyi; gerçek müşteri talebine dayalı üretim planlamayı ve tasarım değişikliklerini hızlı aktarmayı sağlar.

4. (derste sözlü, 01:05:42) Kurumsal sistemlerin faydaları nelerdir?

   > **Cevap (derste verildi):** Organizasyon açısından tek bir organizasyon yapısı; yönetim açısından firma bazında bilgi tabanlı yönetim süreçleri; teknoloji açısından bütün birimlere hizmet veren birleştirilmiş tek platform; işletmecilik açısından daha etkin işlemler ve müşteri yönelimli iş süreçleri.

5. (derste sözlü, 01:10:02) Tedarik zinciri süreçlerinde hangi işlemler gerçekleşir?

   > **Cevap (derste verildi, ekrandan, 01:20:00):** Plan (kaynaklarla gereksinimleri dengeleme, planı finansal planla uyumlama), Source (tedarikçileri belirleme, teslimatları planlama, envanteri yönetme), Make (üretimi planlama, kalite ve performansı değerlendirme, süreçteki işi yönetme), Deliver (taşıyıcı seçme, gönderi rotası belirleme, depoları yönetme, fatura kesme), Return (iadeleri onaylama, planlama, alma ve iade kredisini verme).

6. (derste sözlü, 02:21:46) Bir öğrencinin sorusu: Tedarik zinciri şeklindeki akış bütün firmalarda geçerli midir?

   > **Cevap (derste verildi):** Hayır, şekil genel bir akıştır. Zincir firmanın tipine göre değişir; bir üretim firmasının zinciri ile başka tipte bir firmanın zinciri farklıdır.

## Dersin Toparlaması

Bu derste kurumsal uygulama mimarisi, piramit üzerindeki iki elipsle yeniden okundu: yatayda tedarik zinciri ve müşteri ilişkileri yönetimi, dikeyde kurumsal sistemler ve bilgi yönetim sistemleri; buna insan kaynakları sistemleri de eklendi. Geleneksel yapıda her birimin ayrı bir bilgi sistemi varken ERP'de ortadaki tek sistem ve merkezi veri tabanı bütün birimlere hizmet verir; bunun faydaları organizasyon, yönetim, teknoloji ve işletmecilik açısından toplandı. Tedarik zinciri, tedarik zinciri yönetimi ve SCM sistemi ayrı ayrı tanımlandı; upstream ve downstream akışlar, iş birliğine dayalı ticaret, CRM'in satış-pazarlama-servis bileşenleri ve KMS'nin topla-sakla-dağıt-uygula rolü işlendi. Tedarik zinciri süreçleri Plan, Source, Make, Deliver ve Return adımlarıyla, lojistik, Just-in-Time, bullwhip etkisi, ürün tipine göre strateji ve push-pull modelleriyle ayrıntılandırıldı.

Son bölümde dersin başından itibaren işlenen konular (sistem kavramı, sistem ve otomasyon sınırı, sistem analistinin becerileri, bilgi sistemi tipleri piramidi, fonksiyonel alan sistemleri ve kurumsal uygulamalar) özetlendi. Hoca, CRM'in ayrıntılarının (PRM, churn, işlemsel ve analitik CRM, veri ambarı, OLAP ve veri madenciliğiyle analitik CRM) ve karar destek, yapay zeka, proje yönetimi konularının sonraki derslerde işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
