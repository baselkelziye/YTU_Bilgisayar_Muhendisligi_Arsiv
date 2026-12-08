# Ders 6 Genişletilmiş Notu: Bilgi Sistemleri Arası İlişkiler, Kurumsal Uygulamalar, Tedarik Zinciri ve Müşteri İlişkileri Yönetimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin planı
- 2. İşletmelerde bilgi sistemi tipleri: piramidin tekrarı
- 3. İşlemsel bilgi sistemleri ve işletme birimlerindeki uygulamaları
- 4. Yönetim bilgi sistemleri: TPS'lerden MIS'e bilgi aktarımı
- 5. Karar destek sistemleri ve üst yönetim bilgi sistemleri
- 6. Temel işletme fonksiyonları ve birimler arası süreçler
- 7. Bilgi sistemleri arasındaki ilişkiler
- 8. Kurumsal uygulama mimarisi
- 9. Tedarik zinciri ve iş birlikçi ticaret
- 10. Müşteri ilişkileri yönetimi ve bilgi yönetim sistemleri
- 11. Kurumsal yazılımlar ve iş süreçleri
- 12. Tedarik zinciri yönetim sistemleri
- 13. Müşteri ilişkileri yönetim sistemleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin planı

Ders iki parçadan oluşur. İlk parçada önceki derste anlatılan konu, yani işletmelerde hangi tipte bilgi sisteminin hangi seviyede ve hangi birimde kullanıldığı, örneklerle tekrar edilir. Hoca bu tekrarı, öğrencilerin kendi proje konularını işletmedeki yapılanmaya göre değerlendirebilmesi için yaptığını söyler. İkinci parçada tedarik zinciri yönetimi (supply chain management, SCM) nedir ve hangi adımlardan oluşur sorusu ele alınır; ardından kurumsal kaynak planlamaya (enterprise resource planning, ERP) uzanan gelişim, yazılım paketlerindeki değişim ve MRP'den ERP'ye geçiş konuşulur. Dersin sonunda müşteri ilişkileri yönetimi (CRM) yazılımlarının içeriğine geçilir.

Slaytlar iki kaynaktan gelir: dersin kendi Türkçe slaytları ve "Essentials of Management Information Systems" ders kitabının 2. bölüm (Information Systems in the Enterprise) ile 10. bölüm (Enterprise Applications and Business Process Integration) slaytları (ekrandan, 00:45:00 ve 01:45:00).

## 2. İşletmelerde bilgi sistemi tipleri: piramidin tekrarı

Hoca dersi "İşletmelerde Bilgi Sistemi Tipleri" piramidiyle açar (ekrandan, 00:15:00). Piramidin sağ tarafında aşağıdan yukarıya bilgi sistemi tipleri, sol tarafında yönetim seviyeleri, alt kısmında ise fonksiyonel alanlar vardır:

- Sağ taraf: Transaction Processing Systems (TPS), Management Information Systems (MIS) ve Decision-Support Systems (DSS), Executive Support Systems (ESS).
- Sol taraf: Operational Level Systems, Management Level Systems, Strategic Level Systems.
- Fonksiyonel alanlar: Sales and Marketing, Manufacturing and Production, Finance and Accounting, Human Resources.

Piramitte her seviye için örnek uygulamalar yazılıdır:

- İşlemsel seviye: Order Processing (sipariş işleme), Material Movement Control (malzeme hareket kontrolü), Payroll ve Accounts Payable (bordro ve borç hesapları), Employee Recordkeeping (çalışan kayıtları).
- Yönetim seviyesi: Sales Management, Sales Region Analysis, Inventory Control, Production Scheduling, Annual Budgeting, Profitability Analysis, Relocation Cost Control, Contract Cost Analysis.
- Stratejik seviye: 5 Year Sales Trend Forecasting, 5 Year Operating Plan, Profit Planning, Personnel Planning.

Hoca bu örnekleri birim birim tekrar eder. Satış-pazarlamada günlük siparişlerin işlenmesi bir TPS örneğidir; orta yönetim kademesinde satış yönetimi MIS yapısındadır; karar verebilmek için bölge satış analizlerinin yapılması ise karar destek sistemi niteliğindedir. Üretim biriminde ham madde girişlerinin ve teminin kontrolü, yani malzeme hareket kontrolü, en temel TPS işlemidir; envanter kontrolü MIS çerçevesindedir; üretim takviminin, iş sırasının ve üretim modellerinin belirlenmesi karar destek sistemine girer. Finans-muhasebede bordronun hazırlanması, muhasebe defterinin tutulması ve ödemelerin gerçekleştirilmesi TPS'tir; yıllık bütçenin çıkarılması MIS'tir; karlılık analizleri, yatırım planlamasındaki karar modelleri ve hatta uzman sistem uygulamaları karar destek sistemi yapısına girer. İnsan kaynaklarında çalışan kayıtlarının takibi TPS'tir; farklı birimlerdeki toplam ve yıllık çalışan bilgisinin oluşturulması ve maaş artışlarının işlenmesi MIS'tir; maliyet analizi ve tahminler karar destek sistemi içinde görülür.

## 3. İşlemsel bilgi sistemleri ve işletme birimlerindeki uygulamaları

### 3.1 TPS örneği: bordro sistemi

Hoca işlemsel bilgi sisteminin yapısını tek tek açmayacağını, yalnız örnek üzerinde duracağını söyler. Ekrandaki bordro sistemi örneğinde (ekrandan, 00:20:00) çeşitli departmanlardan gelen çalışan verisi bordro sistemine girer. Sistem bordro ana dosyasıyla (payroll master file) karşılıklı çalışır ve şu çıktıları üretir: genel muhasebeye ücret ve maaş bilgisi, yönetim raporları, resmî kurumlara gidecek belgeler ve çalışan ödemeleri. Ayrıca kazançlarla ilgili çevrim içi sorgulama yapılabilir.

Bordro ana dosyasındaki veri alanları ekranda şöyle listelenir:

- Çalışan: numara, ad, adres, departman, meslek, ücret oranı, izin süresi, brüt ücret, yılbaşından bu yana kazanç.
- Kesintiler: federal gelir vergisi, eyalet vergisi, sosyal güvenlik kesintisi (FICA), diğer.

Hoca, öğrencilerin veri tabanı ve diğer derslerde bu tür uygulamaları zaten yaptığını hatırlatır. Burada önemli olan, verinin ne olduğu, yönetime hangi raporların gideceği ve hangi sorguların yapılacağıdır. TPS'in yapısı oldukça basittir: veri tabanından bilgi alınır, gerekli işlemler yapılır ve işletmedeki farklı birimlere raporlar gönderilir.

### 3.2 İşletme birimlerinde TPS uygulamaları

Piramidin alt katmanında, farklı birimlerde hangi TPS uygulamalarının çalıştığı bir tabloyla gösterilir (ekrandan, 00:25:00):

| Birim | Sistemin temel işlevleri | Başlıca uygulama sistemleri |
|---|---|---|
| Satış/pazarlama | Müşteri servisi, satış yönetimi, promosyon takibi, fiyat değişiklikleri, bayi iletişimi | Satış sipariş bilgi sistemi, satış komisyon sistemi, satış destek sistemi |
| Üretim | Üretim takvimi, satın alma, sevkiyat/teslim alma, operasyonlar | Makine kontrol sistemleri, satın alma sipariş sistemleri, kalite kontrol sistemleri |
| Finans/muhasebe | Genel muhasebe, faturalama, maliyet muhasebesi | Genel muhasebe, bordro, alacak/borç hesapları, fon yönetim sistemleri |
| İnsan kaynakları | Personel kayıtları, yan haklar, ücretlendirme, çalışan ilişkileri, eğitim | Çalışan kayıtları, yan hak sistemleri, çalışan yetenek envanteri |
| Diğer (ör. üniversite) | Kabul, not kayıtları, ders kayıtları, mezun kayıtları | Kayıt sistemi, öğrenci transkript sistemi, müfredat kontrol sistemleri, mezun bağışçı sistemi |

Hoca anlatırken tablodaki satırları açar: satış-pazarlamada müşteri servisi, satış yönetimi, promosyon izleme ve fiyat değişiklikleri; üretimde üretim takviminin oluşturulması, üretim için ham madde alımı, üretimden çıkan ürünlerin gönderilmesi, kalite kontrol ve üretim makinelerinin kontrolü; finans-muhasebede genel muhasebe, faturalama, maliyet muhasebesi, bordro, ödemeler ve fon yönetimi; insan kaynaklarında personel kayıtlarının tutulması, personel-yetenek ilişkisinin kurulması, alınan eğitimlerin izlenmesi, çalışan verimliliği ve yetenek envanterleri.

> **Hocanın vurgusu:** Projede hazırlanan uygulamanın hangi bilgi sistemi tipinde olduğu açıkça belirtilmelidir. Örneğin karar modelleri ya da yapay zekâ uygulamaları kullanılıyorsa, kurulan sistem bir karar destek sistemi olarak tanımlanabilir.

## 4. Yönetim bilgi sistemleri: TPS'lerden MIS'e bilgi aktarımı

Hoca MIS'i şöyle tanımlar: yönetim bilgi sistemleri tek bir departmanın değil, birden fazla departmanın gerçekleştirdiği işlemleri bünyesinde barındıran uygulamalardır. MIS, farklı dikey birimlerde, yani işletmenin farklı departmanlarında çalışan TPS'lerden gelen bilgiyi bütünleştirir.

"İşletme TPS'lerinden MIS'e Bilgi Aktarma" şeması bunu gösterir (ekrandan, 00:30:00):

```text
Sipariş dosyası        <-> Sipariş işleme sistemi           --> Satış verisi
Üretim ana dosyası     <-> Malzeme kaynak planlama sistemi  --> Birim ürün maliyet verisi
                                                             --> Ürün değişim verisi
Muhasebe dosyaları     <-> Genel muhasebe sistemi           --> Harcama verisi

MIS dosyaları (yukarıdaki dört veri) --> MIS --> Raporlar --> Yöneticiler
```

Sipariş işleme sistemi satış-pazarlama biriminin TPS'idir. Malzeme kaynak planlama (MRP) sistemi üretim biriminde, farklı ürünlerin üretimi için gerekli ham maddeleri ve ham madde alım planlarını yönetir. Hoca burada tarihsel bir bilgi verir: işletmelerde ilk bilgi sistemleri muhasebe sistemleriydi; çok eski yıllarda bilgi işlem departmanlarının muhasebe birimine bağlı olduğu da görülürdü. İkinci yaygın erken uygulama grubu üretimdeki MRP uygulamaları, yani malzeme kaynak planlaması ve malzeme ihtiyaç planlamasıydı. ERP'ler de bu MRP'lerden doğmuş sistemlerdir.

Bu üç TPS'ten çıkan sonuçlar MIS dosyalarında kurum çapında satış verisi, birim ürün maliyet verisi, ürün değişim verisi ve harcama verisi olarak tutulur. MIS bu veri tabanlarını birlikte kullanarak yöneticilere bütün birimlerle ilgili kıyaslamalı ve çapraz sorgulamalı raporlar verir.

### 4.1 MIS rapor örneği

Bu yapıdan çıkan bir rapor örneği, şirketteki ürünlere ve satış bölgelerine göre satışların değerlendirilmesidir. Raporda her ürün için hangi bölgede ne kadar satış yapıldığı, planlanan satışların ne olduğu ve planlanan ile gerçekleşen değer arasındaki fark yer alır. Bu rapor üç farklı TPS'ten gelen verinin MIS'te birlikte işlenmesiyle elde edilir. Sonuçlar daha sonra bir karar destek sistemiyle sonraki yılların ürün planlamasında kullanılabilir.

<!-- BELİRSİZ: MIS rapor slaytının sayısal değerleri okunmadı; altyazıda yalnız raporun sütunları anlatılıyor. -->

## 5. Karar destek sistemleri ve üst yönetim bilgi sistemleri

### 5.1 Karar destek sistemleri

Karar destek sistemleri yine yönetim seviyesinde kullanılır ve veri analizlerini, karar modellerini gerçekleştirir. Hoca DSS'in girdi açısından çok değişken bir sistem grubu olduğunu söyler: bir Excel dosyasından ya da tek bir tablodan yola çıkarak da karar modeli geliştirilebilir, çok büyük veri tabanı uygulamalarından da. İşlemler simülasyonlar, analizler ve etkileşimli sorgulamalardır. Önceki derste verilen örnekte çevrim içi sorgular ve analitik modeller farklı veri tabanlarından bilgi alarak kararı oluşturuyor ve karar uzmanlarının sorularına cevap veriyordu; örnek, üretimden çıkan ürünlerin dağıtımına karar veren bir modeldi.

### 5.2 Üst yönetim bilgi sistemleri

Hoca üst yönetim bilgi sistemleri ile karar destek sistemleri arasında çok ince bir geçiş olduğunu söyler. ESS, DSS'ten de bilgi alır. Üst kademedeki yöneticinin kendisinin kullanacağı bir sistemdir; bütün birimlerle ilişkili veriyi, hem DSS'ten hem MIS'ten aldığı veriyi toplayıp üst yöneticinin kolayca kullanabileceği ve doğrudan sorgulama yapabileceği bir ortama dönüştürür.

"ÜBS Örnek" şemasında (ekrandan, 00:35:00) ortada iki veri kümesi vardır:

- İç veri: TPS/MIS verisi, finansal veri, ofis sistemleri, modelleme/analiz.
- Dış veri: Dow Jones, internet haber akışları, Standard & Poor's.

Bu veri kümesine bağlı üç ESS iş istasyonunun her biri menüler, grafikler, iletişim ve yerel işlem imkânı sunar. Hoca, ESS'in yalnız yönetilen kurumla ilgili veriyi değil, finans veri tabanları ve uluslararası standartlarla ilişkili veri tabanları gibi dış kaynakları da kullandığını ve üst yöneticinin kolay kullanımı için grafik arayüz gerektiğini vurgular.

## 6. Temel işletme fonksiyonları ve birimler arası süreçler

### 6.1 Fonksiyonlara göre sistemler

Önceki derste üzerinde durulan temel işletme fonksiyonları tekrar edilir. Satış-pazarlama sistemleri müşterilerin belirlenmesine, ürün ve hizmetlerin geliştirilmesine, ürünlerin tanıtılmasına ve satışın canlandırılmasına, satışın gerçekleştirilmesine ve sürekli müşteri desteğine hizmet eder. Bu sistemlerin işlemsel seviyedeki örneği sipariş işlemedir. Üretimde makine kontrolü, üretim planlama ve üretim yerlerine karar verme gibi sistemler sırasıyla işlemsel, yönetim ve stratejik seviyededir. Daha önce üretim birimiyle ilgili bir envanter kontrol sistemi örneği de görülmüştü. Finans-muhasebe uygulamaları da üç seviyede ayrılır.

İnsan kaynaklarında işlevler şunlardır: potansiyel çalışanların belirlenmesi (işe alım), çalışan kayıtlarının tutulması, saklanması ve sorgulanması, çalışanların yeteneklerinin ve iş performanslarının izlenmesi, eğitimlerin belirlenmesi, ücret planlaması ve kariyer gelişiminin desteklenmesi. Seviyelere göre örnek tablo (ekrandan, 00:40:00):

| Sistem | Açıklama | Organizasyonel seviye |
|---|---|---|
| Training and development (eğitim ve gelişim) | Çalışanların eğitimini, yeteneklerini ve performansını izler | İşlemsel |
| Compensation analysis (ücret analizi) | Ücretleri, maaşları ve yan hakları izler | Yönetim |
| Human resources planning (insan kaynakları planlaması) | Uzun vadeli iş gücü ihtiyaçlarını planlar | Stratejik |

Hoca yönetim seviyesindeki ilişkilendirmeyi örnekler: ücretler ve yetenekler hem izlenir hem kontrol edilir; satış birimindeki satış verimliliği ya da üretim birimindeki üretim sayısı, her çalışanın bulunduğu birimin verimliliğiyle ilişkilendirilir. Uzun vadede hangi yetenekte kişiye ihtiyaç olduğu ise stratejik seviyedeki planlamadır.

### 6.2 Birimler arası bir süreç: sipariş tamamlama

Yönetim bilgi sistemleri farklı işletme işlemlerini birleştirir. Sipariş tamamlama süreci satış, muhasebe ve üretim birimlerine yayılır. Satış-pazarlama siparişi alır ve iletir; muhasebe kredi kontrolünü yapar; kredi kontrolünden sonra ürün üretim biriminden alınıp gönderilir; muhasebe faturayı hazırlayıp müşteriye gönderir. Böylece üç birimin her birine iş düşer ve her birinde işlem gerçekleşir.

## 7. Bilgi sistemleri arasındaki ilişkiler

Hoca bu konunun sistem analizinde çok karşılaşılan bir soru olduğunu söyler: işletmedeki bilgi sistemleri arasında hangi iletişim ve nasıl bir hiyerarşi vardır? Kitaptaki "Interrelationships among systems" şeması (ekrandan, 00:45:00) şöyledir:

```text
                 ESS
              ^       ^
             /         \
          MIS  ------>  DSS
             ^         ^
              \       /
                 TPS
```

- TPS hem MIS'e hem DSS'e bilgi gönderir.
- MIS ve DSS, ESS'e bilgi gönderir.
- MIS ayrıca DSS'e bilgi gönderir.

Yani farklı TPS'lerden gelen bilgi MIS'te bütünleştirilip birbiriyle ilişkilendirilir, raporlara ya da dosyalara aktarılır. Bu bilgi karar destek sistemine gönderilip karar verme amacıyla kullanılır ve karar modellerinin süzgecinden geçerek yönetim seviyesine ulaşır. Hoca, sistem analizi dersindeki şemada ofis otomasyon sistemlerinin de bulunduğunu ve bunlardan da doğrudan DSS'e ya da MIS'e bilgi gittiğini hatırlatır.

> **Ders sonrası not:** Ekrandaki şemada DSS kutusu "Management Systems (DSS)" diye etiketlenmiştir; kitabın özgün şemasında bu kutu büyük olasılıkla "Decision-Support Systems (DSS)" olarak geçer. Hoca da kutuyu karar destek sistemi olarak anlatır.

## 8. Kurumsal uygulama mimarisi

### 8.1 Dikey birimlerden kurumsal uygulamalara

Hoca "dikey boyut" ile işletmedeki farklı departmanlarda (satış-pazarlama, üretim, finans) gerçekleştirilen işlemleri kastettiğini açıklar. Şimdiye kadar bu birimlere özgü uygulamalar tek tek görüldü. Kurumsal uygulama mimarisinde (Enterprise Application Architecture) ise tek bir dikey birime hizmet eden değil, satış-pazarlama, üretim, finans ve insan kaynaklarının hepsini ilgilendiren uygulamalar vardır (ekrandan, 00:50:00).

Şekilde piramidin içinde kurumsal sistemler ve süreçler yer alır; buna yatay bir halka ile dikey bir halka eklenmiştir:

- Tedarik zinciri yönetim sistemleri (Supply Chain Management Systems): sol tarafta, tedarikçiler ve iş ortaklarıyla (Suppliers, Business Partners) ilişkilidir. Ham madde alınan firmalardan ya da perakende firmaları için toptan ürün alınan firmalardan başlayarak bütün birimlerle ilişkilendirilir; daha çok satış-pazarlama ve üretim birimini temel alır.
- Müşteri ilişkileri yönetim sistemleri (Customer Relationship Management Systems): sağ tarafta, müşteriler ve dağıtıcılarla (Customers, Distributors) ilişkilidir. Daha çok müşterilerle ve dağıtım kanallarıyla ilgilidir, ama örneğin çalışanların komisyon hesaplaması gibi insan kaynaklarıyla ilgili işlemleri de kapsar.
- Bilgi yönetim sistemleri (Knowledge Management Systems): üst yönetimden alt yönetime doğru çizilen dikey halkadır. Üst yönetimde gerçekleşen işlemler, kurumsal sistemler ve süreçler hakkında kurumsal hafıza ve bilgi birikimi oluşturur.

Hoca bu uygulamaların bütün birimlerdeki işlemleri "bir potada erittiğini" söyler. Kurumsal uygulamalar bu şekilde kurumsal sistemler, SCM, CRM ve KMS olarak tanımlanabilir; insan kaynakları sistemleri de bazen ayrı bir alt sistem olarak eklenir.

### 8.2 Geleneksel yapı ile kurumsal yapı

Geleneksel yapıda üretim, finans-muhasebe, satış-pazarlama ve insan kaynakları sistemleri ayrı ayrı çalışır; birimler kendi işlerini yürütür, sonra raporları birleştiren uygulamalar geliştirilir. Kurumsal yapıda ise bütün kurumun kaynaklarını planlayan ERP yazılımları oluşturuldu. Hoca, öğrencilerin seçtikleri konularda piyasadaki uygulamalara baktıklarında birçok yazılım firmasının ERP ürünü olduğunu göreceklerini belirtir. ERP'de tek bir organizasyon için anahtar iş süreçlerinde tek bir bilgi sistemi bütün yapı hakkında işlem yapar; birçok iş süreci modellenir ve otomasyonla birlikte çalışır.

"Enterprise systems" şeması (ekrandan, 00:55:00) bu yapıyı gösterir:

```text
              Üretim                 Finans ve muhasebe
                   \                   /
Tedarikçiler <-|-> [ Kurumsal sistem:              ] <-|-> Müşteriler
 (kurum sınırı)    [ iş süreçleri,                 ]   (kurum sınırı)
                   [ kurum çapında iş süreçleri    ]
                   /                   \
       İnsan kaynakları           Satış ve pazarlama
```

Ortadaki kurumsal sistem kurum seviyesindeki bütün iş süreçlerini tanımlar ve yürütür; finans-muhasebe, satış-pazarlama, insan kaynakları ve üretim birimlerinin hepsine hizmet eder. Ayrıca kurum sınırlarının dışındaki tedarikçiler ve müşterilerle de iletişim halindedir. Bu kurumsal sistemin içinde müşteri ilişkileri yönetimi ve tedarik zinciri yönetimi gibi modüller vardır.

> **Hocanın vurgusu:** Geleneksel yapıda her birimin işlemleri ayrı düşünülse de kurumsal mimaride hepsi bir arada gerçekleşir; ama bir arada gerçekleşseler de her dikey birimin işlemleri alt modüllerde yürür. Projede istenen de her dikey serviste gerçekleşen işletme işlemlerinin bu yapıda nereye konacağını ve nasıl çalışacağını göstermektir.

### 8.3 İnsan kaynaklarında yeni kurumsal uygulamalar

Hoca insan kaynaklarıyla ilgili çok sayıda yeni kurumsal uygulama çıktığını söyler: iyi çalışan seçimi, iyi ekip oluşturma, yetenek bilgisi ve yetenek planlaması, kariyer planlaması, bunlarla ilgili arşiv verisinin tutulması ve hangi tür eleman alımının uygun olacağına dair uygulamalar.

## 9. Tedarik zinciri ve iş birlikçi ticaret

### 9.1 Tanımlar

Hoca üç kavramı ayırır:

- Tedarik zinciri yönetim sistemi: üretimin ve üretilen ya da toptan/perakende şirketlerde elde bulunan ürünün en iyi şekilde dağıtılması için tedarikçiler ile firma arasındaki bilgi akışını otomatikleştiren ve en iyi hale getiren sistemdir.
- Tedarik zinciri yönetimi: bir ürünün satın alınması, oluşturulması ve gönderilmesiyle ilgili bütün aktivitelerin birbirine en iyi şekilde bağlanmasıdır.
- Tedarik zinciri: ürünlerin üretimi ve dağıtımındaki iş süreçleri ve organizasyonlar ağıdır.

İlk hedef tedarikçilerden uygun ham maddeyi alıp en iyi üretimi gerçekleştirmektir. Ama tedarik zincirinin tamamına bakıldığında ürünün iş kanallarına dağıtımı ve müşteriye iletimi, yani dağıtım zinciri de bu yapıya eklenmiş olur.

### 9.2 Bir tedarik zinciri

"A supply chain" şeması (ekrandan, 01:00:00):

```text
Tier 3 tedarikçiler --> Tier 2 tedarikçiler --> Tier 1 tedarikçi
     --> Üretici --> Dağıtıcı --> Perakendeci --> Müşteri

İleri yönde akan bilgi : kapasite, envanter seviyesi, teslim takvimi, ödeme koşulları
Geri yönde akan bilgi  : siparişler, iade istekleri, onarım ve servis istekleri, ödemeler
Upstream   : tedarikçi tarafı (Tier 3'ten Tier 1'e)
Downstream : üreticiden müşteriye uzanan taraf
```

Hoca katmanlı tedarikçi yapısını açıklar: firmanın doğrudan ilişkide olduğu tedarikçiler vardır, ama onların da ürün aldığı yerler vardır; büyük ham madde firmaları da küçük tedarikçilerden ürün alır. Alınan ham maddeyle ilgili bir problem çıktığında kaç katman geri gidileceği ve kimin sorumlu olacağı işletmelerin uygulamalarında farklılık gösterir. Bu yüzden şemada tedarikçiler katman katman gösterilmiştir.

Üretim tarafında kapasite, ham madde envanter seviyesi, dağıtım iş listesi ve bunlarla ilişkili ödemeler vardır. Firmadan çıkan ürün dağıtım kanallarına, toptancılara ve oradan müşteriye gider. Müşteriden ise sipariş, geri gönderme, bakım ve tamir istekleri, servis istekleri ve ödemeler gelir. Upstream, firmaya gelecek ham maddenin ya da satılacak ürünün tedarik kanallarından katman katman gelişidir. Downstream, firmanın ürettiği ürünün toptancı ve dağıtım kanalı üzerinden müşteriye ulaşmasıdır; müşteriden gelen geri dönüşler (yeni sipariş, iade, bakım isteği) de bu katmanları aşarak firmaya gelir. Bu akışın bütününe tedarik zinciri denir ve akışın içinde farklı uygulamalar bulunur.

### 9.3 Bilgi sistemlerinin tedarik zincirine katkısı

Hoca "Bu tedarik zinciri ne fayda sağlar?" diye sorar ve ekrandaki maddeleri açıklar (ekrandan, 01:05:00). Bilgi sistemleri tedarik zinciri katılımcılarına şunlarda yardım eder:

- Neyin, ne zaman üretileceğine, depolanacağına ve taşınacağına karar vermek.
- Siparişleri hızlı iletmek.
- Siparişlerin durumunu izlemek.
- Envanteri kontrol etmek ve izlemek.
- Envanter, taşıma ve depolama maliyetlerini azaltmak.
- Sevkiyatları takip etmek.
- Üretimi gerçek müşteri talebine göre planlamak.
- Ürün tasarımındaki değişiklikleri hızlı iletmek.

### 9.4 İş birlikçi ticaret

Kurumsal uygulamalarda farklı birimler ve iş ortakları arasında iş birliği kurulur. "Collaborative commerce" şemasında (ekrandan, 01:10:00) ortada firmanın extranet'i ya da özel ağı bulunur ve beş taraf bu ağ üzerinden bilgi alışverişi yapar:

- Müşteriler: siparişlerini verir, ürün değişiklik isteklerini iletir ve cevap alır.
- Satış ve pazarlama: pazarlama koordinasyonunu sağlar.
- Üretim: malzeme listelerini (bills of material) alır, talep tahminlerini oluşturur, sipariş durumunu izler.
- Mühendisler: tasarım belgelerini alır, farklı tasarım modelleri oluşturur.
- Tedarikçiler: stok yenileme ve fiyat listeleri bilgisini alır.

Aradan sonra hoca bu şekli toparlar: ticari ortaklarla iş birliği varsa, iş birlikçi ticaret ürün tasarımı ve geliştirmesini, servis ve desteği, tedarik zinciri koordinasyonunu ve lojistiği, satış desteği ve eğitimini, kanal yönetimini sağlar.

## 10. Müşteri ilişkileri yönetimi ve bilgi yönetim sistemleri

### 10.1 Müşteri ilişkileri yönetimi

Hoca kurumsal uygulamaların ikinci önemli yapısı olarak CRM'i tanıtır (ekrandan, 01:35:00). CRM sistemleri:

- Bütün müşteri etkileşimlerini izler.
- Geliri, karlılığı, müşteri memnuniyetini ve müşteriyi elde tutmayı en iyi hale getirmek için veriyi analiz eder.

CRM, satış, pazarlama ve müşteri servisinin hepsini kapsayan bir yelpazede çalışır. Satış tarafında telefonla satış, web satışı, saha satışları ve toptan satışlarla ilgili veri; pazarlama tarafında kampanya verisi, içerik ve veri analizi; müşteri servisi tarafında çağrı merkezi verisi ve web üzerinden gelen veri bulunur. Amaç müşterileri belirli gruplara ayırmak, her gruba uygun mesajı göndermek ve müşteriyle bütünleşik bir yapı kurmaktır: uçtan uca müşteri bakımı, uzun vadeli müşteri ilişkileri ve en iyi müşterilerin tanımlanması.

<!-- BELİRSİZ: CRM şemasındaki (Figure 2-18) alt başlıkların tam listesi karelerde okunmadı; liste altyazıdan kuruldu. -->

CRM'in önemli alt uygulamalarından biri kaçan müşterilerin izlenmesi ve hangi müşterinin ayrılma tehlikesi taşıdığının tahminidir. Hoca CRM'i en çok kullanan iş alanlarının hem kazancın büyük hem rekabetin yoğun olduğu alanlar olduğunu söyler: bankacılık, telekomünikasyon şirketleri ve özellikle sayıları arttıkça özel hastaneler. Bu uygulamaların günlük hayatta müşteri olarak bize de yansıdığını belirtir.

### 10.2 Bilgi yönetim sistemleri

Bilgi yönetim sistemleri (ekrandan, 01:40:00):

- İş süreçlerini ve yönetim kararlarını desteklemek için firmadaki ilgili bilgi ve deneyimi toplar.
- Belgeleri ve diğer dijital bilgi nesnelerini yönetir ve dağıtır.

Bilgi yönetim sistemlerinin rolleri bilginin edinilmesi, saklanması, dağıtılması ve gerekli alanlarda uygulanmasıdır.

### 10.3 Uluslararası organizasyonlar

Hoca kısaca uluslararası organizasyonlara değinir: çok uluslu ve şubeli firmalarda bilgi sistemleri şirketin şubelerini de göz önünde bulundurmak zorundadır; bu yüzden bilgi yönetim sistemlerinin önemi artar. Uluslararası bilgi sistemlerinde işlemler, kurumun iç yapısındaki işlemler, çok uluslu işlemler ve çok uluslu şirketlerin şubelerinin işlemleri olarak farklılaşır. Ekranda bir sonraki slaytın başlığında işletmelerin uluslararası örgütlenmesinin dört biçimi listelenir: yurt içi ihracatçı (domestic exporter), çok uluslu (multinational), franchise veren (franchiser) ve ulus ötesi (transnational) (ekrandan, 01:40:00).

<!-- BELİRSİZ: Bu bölümde 01:40:27 ile 01:41:52 arasında altyazı yok; anlatımın bir kısmı eksik olabilir. -->

## 11. Kurumsal yazılımlar ve iş süreçleri

### 11.1 Kurumsal yazılım

Hoca kurumsal uygulamaları daha geniş açmak için 10. bölüm slaytlarına geçer (ekrandan, 01:45:00). Bu bölümde kurumsal sistemlerde hangi iş yapılarının bulunduğu, SCM ve CRM'in daha geniş çerçevede hangi yazılımlara ihtiyaç duyduğu, kurumsal uygulamaların hangi platformlarda çalıştığı ve farklı işletmelere uyarlanırken nelerle karşılaşıldığı ele alınacaktır. Ekrandaki "Management Challenges" slaytında iki başlık vardır: kurumun duvarlarının ötesini düşünmek ve kurumsal uygulamalardan değer elde etmek.

Kurumsal yazılım (enterprise software), işletmedeki dikey birimleri bütünleştirir. Her birimden veriyi toplayıp iş süreçlerinde ve birden çok işlevde kullanılır hale getiren yazılım modülleri birbiriyle bütünleşik çalışır.

Kurumsal sistem mimarisi şeklinde ortada merkezi bir veri tabanı vardır ve bütün birimler bu veri tabanıyla iş birliği içinde çalışır. Hoca birimlere göre veri tabanında tutulanları sayar:

- İnsan kaynakları: çalışılan saatler, her işin maliyeti, iş yetenekleri.
- Üretim: kullanılan ham maddeler, ürün listeleri, gönderim bilgileri, üretim kapasitesi, ham madde satın alma işlemleri.
- Satış ve pazarlama: siparişler, satış tahminleri, iade istekleri, fiyat değişiklikleri.
- Finans ve muhasebe: nakit bilgileri, muhasebe kayıtları, müşteri kredileri.

Bu sistemler veri tabanından veri alarak işlem yapar ve işlem sonucunu tekrar arşivde saklar.

<!-- BELİRSİZ: Kurumsal sistem mimarisi şeklinin (Figure 10-4) karesi okunmadı; liste altyazıdan kuruldu. -->

### 11.2 İş analizi ve süreç haritası

Kurumsal sistemlerde bir uygulama gerçekleştirilmeden önce iş analizi (business analysis) yapılır ve iş akışı oluşturulur. Bir tablo gibi düşünülürse, hangi aşamada hangi çalışanın uygulamanın gerçekleşmesi için hangi işi yaptığı belirlenir; bu, bir blok diyagram ya da süreç akış diyagramı şeklinde kurulur. Kurumsal sistem oluşturulurken her dikey birimdeki her çalışanın işi düşünülerek iş akışı çıkarılır ve en iyi çalışma modelleri bulunmaya çalışılır.

Ekrandaki örnek "yeni ekipman temini için süreç haritası"dır (ekrandan, 01:50:00). Haritada üç rol vardır: bakım mühendisi, malzeme yöneticisi ve varlık muhasebecisi. Adımlar kabaca şu sıradadır:

```text
1. İhtiyaç değişikliğini incele ve işle            (bakım mühendisi)
2. Malzemeyi seç ve talep oluştur                  (bakım mühendisi)
3. Satın alma siparişi oluştur                     (malzeme yöneticisi)
4. Varlık numarasını satın alma siparişine gir     (malzeme yöneticisi)
5. Otomatik varlık arşivleme                       (varlık muhasebecisi)
6. Malları teslim al: seri numarası ver, ekipmanı oluştur (malzeme yöneticisi)
7. Seri numaralı malları depodan çek               (bakım mühendisi)
8. Ekipman ile varlık kaydını eşzamanla            (varlık muhasebecisi)
9. Ekipmanı kur ve bakımını yap                    (bakım mühendisi)
```

Haritanın iki yanında her adımın iş faydaları ve değer potansiyelleri (yüzdesel iyileşme tahminleri) yazılıdır; bunlar derste ayrıca okunmadı.

### 11.3 Kurumsal sistemlerin faydaları

Hoca kurumsal sistemlerin faydalarını dört açıdan sayar:

- Firma yapısı ve organizasyon: tek bir organizasyon yapısı üzerinden hareket edilir.
- Yönetim: firma boyutunda bilgi tabanlı yönetim süreçleri oluşur.
- Teknoloji: birleştirilmiş platformlar kullanılır.
- İşletme: daha etkin işlemler ve müşteri yönelimli iş süreçleri ortaya çıkar.

## 12. Tedarik zinciri yönetim sistemleri

### 12.1 Tedarik zinciri süreçleri

Kurumsal uygulamaları desteklemek için tedarik zinciri yönetimi, müşteri ilişkileri yönetimi ve bilgi yönetim sistemleri alt başlıkları oluşturulmuştu. Hoca önce SCM'deki alt süreçleri izler (ekrandan, 01:55:00):

- Plan: toplam talebi ve toplam arzı dengeleyerek bir eylem planı geliştirir. Bu eylem bir gönderim, dağıtım ya da tedarik olabilir.
- Source: belirli bir ürün ya da hizmeti oluşturmak için gereken mal ve hizmetleri temin eden süreçlerdir; hangi kaynakların gerektiği belirlenir ve bunlar elde edilir.
- Make: bir ürünü, planlanan ya da gerçek talebi karşılayacak şekilde bitmiş duruma getiren süreçlerdir.
- Deliver: bitmiş ürünü ya da hizmeti planlanan ya da gerçek talebi karşılamak üzere gönderilecek hale getirip gönderir.
- Return: ürünlerin geri verilmesini sağlayan süreçlerdir.

### 12.2 Anahtar SCM süreçleri ve alt başlıkları

"Key supply chain management processes" şeması her sürecin alt işlerini gösterir (ekrandan, 02:00:00):

| Süreç | Alt işler |
|---|---|
| Plan | Kaynakları ihtiyaçlarla dengele; tedarik zinciri planını işletmenin finansal planıyla uyumlu hale getir |
| Source | Tedarikçileri belirle; teslimatları planla; envanteri yönet |
| Make | Üretimi planla; kalite ve performansı değerlendir; süreçteki işi yönet |
| Deliver | Taşıyıcıları seç; sevkiyat rotalarını belirle; depoları yönet; müşterileri faturala |
| Return | İadeleri onayla; iadeleri planla; iadeleri teslim al; iade kredisi ver |

Hoca her adımı açar. Plan aşamasında talebe göre tedarik zinciri planı yapılır, ama bu plan işletmenin finansal planı göz önünde bulundurularak geliştirilmelidir. Source aşamasında temin edilecekler tanımlanır, teslim edilecekler listelenir ve envanter yönetilir: "bu üründen elimizde var mı?" sorusu yanıtlanarak kaynaklar belirlenir. Make aşamasında üretim listesi yapılır, kalite ve performans değerlendirilir ve süreçteki iş yönetilir. Hoca make adımının yalnız elle tutulur bir eşyanın üretimi olmadığını, bir müşteri hizmeti, bir telekomünikasyon şirketinin yaptığı bir iş ya da bir ürün geliştirme de olabileceğini vurgular.

Deliver aşamasında gönderim rotalarının oluşturulması çok önemli bir iş maddesidir; hoca karar destek sistemleri anlatılırken gönderim rotalarına karar verme örneğinin görüldüğünü hatırlatır. Taşıyıcı, yani dağıtımı yapacak taşıma firması seçilir ve rotalar oluşturulur. Ürünler genellikle doğrudan üretimden müşteriye gitmez, arada depolarda bekler; bu yüzden depoların yönetimi de deliver adımındadır. Müşteriye ürünle birlikte satış bilgisi evrakı ve fatura gider. Return adımında geri dönüşlerin listesi alınır, kredi işleri yapılır ve iade bedeli ödenir.

### 12.3 Lojistik ve tam zamanında üretim

Lojistik, bir ürünün ya da hizmetin taşınmasını etkileyecek bütün faktörlerin planlanması ve kontrolüdür (ekrandan, 02:05:00). SCM'de hem üretim için ham maddenin hem de müşteriye gönderilecek ürünlerin gönderimi lojistik kapsamındadır.

Tam zamanında (just-in-time) yaklaşımı envanteri en aza indirmeyi ve böylece depo maliyetini azaltmayı hedefler; ihtiyaç duyulan ya da biten malzemenin kısa sürede gönderilmesini sağlar. Hoca buradaki ödünleşimi açıklar: envanterde fazla mal tutulursa gönderim hızlı yapılabilir, ama bu kez malların bozulmadan durması ve onlara yer bulunması açısından envanterde tutma maliyeti ortaya çıkar.

Üretimden sonra elde tutma stratejisinin ne olacağı, tam zamanında mı yoksa başka bir yaklaşım mı izleneceği işletmecilik açısından incelenir ve her kurumda farklı olabilir. Örneğin yiyecek sektöründe tedarik zinciri modeli tekstil sektöründekinden farklı uygulanabilir; buna kurum kendisi karar verir.

> **Ders sonrası not:** Hoca burada just-in-time ile birlikte "ball whip" diye duyulan bir kavram anar; bu büyük olasılıkla kırbaç etkisidir (bullwhip effect). Kırbaç etkisi bir tedarik modeli değil, talep bilgisinin zincir boyunca bozularak tedarikçiye doğru giderek büyümesiyle oluşan bir sorundur.

### 12.4 Tedarik zinciri yönetimi uygulamaları

Ekrandaki tanımlar (ekrandan, 02:10:00):

- Tedarik zinciri planlama sistemleri: firmanın bir ürün için talep tahmini üretmesini, kaynak temini ve üretim planları geliştirmesini sağlar.
- Talep planlaması: bir işletmenin bütün müşteri taleplerini karşılamak için ne kadar ürün üretmesi gerektiğini belirler.

Tedarik zinciri yürütme sistemleri (supply chain execution systems) ise ürünlerin doğru yerlere en etkin şekilde dağıtılması için dağıtım merkezlerine ve depolara akışını yönetir. Hoca, sektöre göre ürünün dağıtım kanallarında nasıl kalacağının değiştiğini söyler. Tedarik zinciri stratejileri de işlevsel (functional) ürünler ve yenilikçi (innovative) ürünler için farklı olabilir; yani ürünün ve firmanın özelliğine göre farklı bir tedarik zinciri stratejisi düşünülür.

> **Ek bilgi (derste anlatılmadı):** İşlevsel ürünler talebi tahmin edilebilir, yaşam döngüsü uzun ürünlerdir; bunlarda genellikle maliyeti düşüren verimli bir zincir tercih edilir. Yenilikçi ürünlerde talep belirsizdir ve yaşam döngüsü kısadır; bunlarda talebe hızlı cevap veren esnek bir zincir öne çıkar.

### 12.5 İnternet ve tedarik zinciri

Web uygulamaları ve internetin kullanımıyla SCM'de birçok değişiklik oldu. Gönderim, envanter, üretim planlama ve sipariş işleme süreçlerinde müşteriler, tedarikçiler, dağıtım firmaları ve toptancılar arasındaki bütün işlemler internet uygulamalarıyla değişti.

### 12.6 Push ve pull tedarik zinciri modelleri

"Push versus pull-based supply chain models" şeması (ekrandan, 02:15:00):

```text
Push modeli:
  Tedarikçi        <- Üretici              -> Dağıtıcı                -> Perakendeci          -> Müşteri
  tahmine göre      tahmine dayalı           tahmine dayalı            tahmine dayalı          raftakini
  tedarik           üretim                   envanter                  stok                    satın alır

Pull modeli:
  Tedarikçi        <- Üretici              <- Dağıtıcı                <- Perakendeci          <- Müşteri
  siparişe göre     siparişe göre            depoyu otomatik           stoğu otomatik          sipariş
  tedarik           üretim                   yeniler                   yeniler                 verir
```

Push modelinde üretici firma hem talep tahminini yapar hem de dağıtıcıya ne kadar ürün göndereceğini ve envanterde ne kadar ürün bulunacağını tahmin eder. Üretim birimi tedarikçiden ne kadar mal isteyeceğini üretime dayalı tahminlerle belirler; dağıtıcıya tahmine dayalı envanter gönderilir, toptancı da tahminlere göre stok yapar. Müşteri rafta bulduğunu inceleyerek satın alır.

Pull modelinde müşteri raftakine bakmaz; ürün listesini kontrol edip sipariş verir. Sipariş toptancıya, oradan dağıtıcıya geçer; talepler zincir boyunca ilerler ve üretici firma üretimi buna göre yapar.

> **Hocanın vurgusu:** Bu iki modelden biri her zaman tercih edilmez. Hangi modelin kullanılacağı satılan ürüne ve işletmenin durumuna göre verilen bir karardır.

### 12.7 SCM'nin faydaları ve yeni modeller

Tedarik zinciri yönetim sistemleri müşteriye cevap verme hızını ve müşteri servislerini iyileştirir, maliyetleri düşürür ve nakit kullanımını etkiler. SCM'de süreçler arasında farklılıklar olabileceği için kullanılan yazılımlarda da farklılık olabilir. Günümüzde depo kullanımını azaltan, satılacak ürünü şubeler arasında birbirine gönderen tedarik zinciri yönetimleri de görülür.

<!-- BELİRSİZ: Hoca "nakit kullanımı daha azalıyor" diyor gibi duyuluyor; kitaptaki fayda büyük olasılıkla "nakit kullanımının iyileşmesi"dir. -->

## 13. Müşteri ilişkileri yönetim sistemleri

### 13.1 CRM yazılımının modülleri

Hoca CRM yazılımlarındaki farklılıklara geçer ve CRM yazılımında bulunan modülleri sayar:

- Satış: hesap yönetimi, sipariş yönetimi, satış planlaması, saha satışları, satış analitikleri.
- Pazarlama: kampanya yönetimi, promosyon yönetimi, etkinlik yönetimi, pazar planlaması, pazarlama işlemleri, pazarlama analitikleri.
- Servis: hizmet dağıtımı, müşteri memnuniyeti yönetimi, iade yönetimi, servis planlaması, çağrı merkezi planlaması.

Satış, pazarlama ve servis analitikleri, bu üç alanda sayısal analizler ve istatistikler yapmak anlamına gelir.

<!-- BELİRSİZ: "Muhasebe yönetimi" diye duyulan madde büyük olasılıkla hesap yönetimidir (account management); CRM modül şemasının karesi okunmadı. -->

Bu sırada ekranda açık kalan bir slaytta CRM uygulamalarına üç örnek tanım yer alır (ekrandan, 02:25:00); hoca bu slaytı sözlü olarak açmadı:

- Çapraz satış (cross-selling): müşterilere tamamlayıcı ürünlerin pazarlanması.
- Üst satış (up-selling): yeni ya da mevcut müşterilere daha yüksek değerli ürün veya hizmetlerin pazarlanması.
- Paketleme (bundling): bir ürün kombinasyonunun daha düşük fiyata paket olarak satıldığı çapraz satış.

### 13.2 Churn

Churn, yani müşterinin kaçması, CRM'in önemli uygulama alanlarından biridir. Ekrandaki tanım (ekrandan, 02:30:00): kaçan müşteri oranı (churn rate), bir şirketten ürün ya da hizmet almayı veya kullanmayı bırakan müşterilerin sayısının ölçüsüdür. Burada en çok çalışılan konu kaçma ihtimali olan müşterilerin yakalanması ve onlara pazarlama ve reklam açısından uygulamalar yapılmasıdır. Hoca bunun veri madenciliği ve istatistiksel analiz türündeki bitirme projelerinde ve yüksek lisans tezlerinde sık çalışılan, analitik uygulamalara yol açan bir alan olduğunu söyler.

### 13.3 Operasyonel ve analitik CRM

Operasyonel CRM, müşteriyle günlük işlemlerin yürütülmesidir: satış gücü otomasyonu, çağrı merkezi ve müşteri destek servisi, pazarlama otomasyonu gibi müşteriyle doğrudan temas eden uygulamalar (ekrandan, 02:30:00). Müşteriyle satış işlemlerini gerçekleştirmek için yapılan gerçek zamanlı bütün destek işlemleri bu kavrama girer.

Analitik CRM ise işletme performansını geliştirmek üzere müşteri verisinin analiz edilmesine dayanan uygulamalardır. Örneğin yeni bir ürün geliştirmeye karar verildiğinde mevcut ürünlerin ve benzer ürünlerin satışları, bu ürünleri alan müşteriler ve onların farklı istekleri analiz edilir. Anketler yapılır, satış verisi ve mevcut müşteri profili incelenir ve şirketin kazancını ve performansını artıracak yeni kararlar alınır. Hoca analitik CRM'in altyapısının, müşteri ilişkileri yönetimi ile veri ambarı ve veri tabanı yapısının, sonraki derslerde veri madenciliği ve istatistikle birleştirilerek inceleneceğini söyler.

> **Ek bilgi (derste anlatılmadı):** Analitik CRM uygulamaları genellikle operasyonel CRM'in ve diğer kaynakların topladığı verinin bir veri ambarında birleştirilmesiyle çalışır. Müşteri segmentasyonu, müşteri yaşam boyu değeri ve kaçma olasılığı tahmini bu analizlerin tipik örnekleridir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:43:41; ekrandan, 00:45:00): İşletmelerdeki bilgi sistemleri (TPS, MIS, DSS, ESS) arasında hangi iletişim vardır, nasıl bir hiyerarşi vardır?

> **Cevap (derste verildi):** TPS hem MIS'e hem DSS'e bilgi gönderir. MIS ayrıca DSS'e bilgi gönderir. MIS ve DSS, ESS'e bilgi gönderir. Farklı TPS'lerden gelen bilgi MIS'te bütünleştirilip raporlara ya da dosyalara aktarılır, DSS'te karar modellerinden geçirilir ve üst yönetime ulaşır. Sistem analizindeki şemada ofis otomasyon sistemleri de MIS'e ve DSS'e bilgi gönderir.

**Soru 2** (derste sözlü, 01:03:05; ekrandan, 01:05:00): Bilgi sistemleriyle desteklenen bir tedarik zinciri, zincirin katılımcılarına ne fayda sağlar?

> **Cevap (derste verildi):** Neyin, ne zaman üretileceğine, depolanacağına ve taşınacağına karar vermeyi; siparişleri hızlı iletmeyi; sipariş durumunu izlemeyi; envanteri kontrol etmeyi ve izlemeyi; envanter, taşıma ve depolama maliyetlerini azaltmayı; sevkiyatları takip etmeyi; üretimi gerçek müşteri talebine göre planlamayı ve ürün tasarımındaki değişiklikleri hızlı iletmeyi sağlar.

## Dersin Toparlaması

Ders, işletmelerdeki bilgi sistemi piramidinin tekrarıyla başladı. TPS'ler günlük işlemleri yürütür, MIS farklı birimlerin TPS'lerinden gelen veriyi bütünleştirip yönetime rapor üretir, DSS bu veriyi karar modellerinden geçirir, ESS de iç ve dış veriyi üst yöneticiye sunar. Bu akış, bilgi sistemleri arasındaki ilişkiyi tanımlar. Ardından tek birime hizmet eden sistemlerden bütün birimleri bir arada işleyen kurumsal uygulamalara geçildi: ERP gibi kurumsal sistemler merkezi bir veri tabanı üzerinden bütün birimlere, tedarikçilere ve müşterilere hizmet eder; SCM tedarikçi tarafını, CRM müşteri tarafını, KMS ise kurumsal bilgi birikimini yönetir.

Dersin ikinci yarısında tedarik zinciri ayrıntılı ele alındı: katmanlı tedarikçilerden müşteriye uzanan zincir, upstream ve downstream akışlar, Plan-Source-Make-Deliver-Return süreçleri, lojistik ve tam zamanında yaklaşım, planlama ve yürütme sistemleri, push ve pull modelleri. Son olarak CRM yazılımının satış, pazarlama ve servis modülleri, churn kavramı ile operasyonel ve analitik CRM tanıtıldı. Hoca, analitik CRM'in altyapısının, yani veri ambarı ve veri tabanı yapısının sonraki derslerde veri madenciliği ve istatistikle birlikte inceleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
