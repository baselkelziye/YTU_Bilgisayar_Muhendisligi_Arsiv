# Ders 5 Genişletilmiş Notu: İşletme Fonksiyonlarına Göre Bilgi Sistemi Tipleri ve Kurumsal Uygulamalara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin amacı: işletmelerdeki bilgi sistemlerini ayrıntılandırmak
- 2. İşletmelerde bilgi sistemi tipleri piramidi
- 3. İşlemsel bilgi sistemleri (TPS)
- 4. Yönetim bilgi sistemleri (MIS)
- 5. Karar destek sistemleri (DSS)
- 6. Üst yönetim bilgi sistemleri (ESS/EIS)
- 7. Temel işletmecilik fonksiyonları ve bilgi sistemleri
- 8. Birimler arası iş süreçleri
- 9. Uygun bir kurumsal uygulama örneği seçmek
- 10. Kurumsal uygulamalara giriş: ERP, SCM, CRM, KMS
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin amacı: işletmelerdeki bilgi sistemlerini ayrıntılandırmak

Ders, önceki derste kısaca anlatılan "işletmelerdeki bilgi sistemi uygulamaları" konusunun genişletilerek tekrarıdır. Hoca, işletmelerde hangi birimlerin bulunduğunu ve kurumsal (enterprise) sistemlerin hangi alt başlıklardan oluştuğunu tek tek açmak istediğini söyler. Amaç, bir işletmenin alt birimlerinden birinde çalışan bir bilgi sistemini önce fizibilite açısından inceleyebilmek, sonra o alanda kurulacak sistemi tasarlayabilmektir. Bunun için önce bilgi sistemi tiplerinin piramidi açılır, sonra her fonksiyonel alanda hangi seviyede hangi sistemin kullanıldığı örneklenir.

## 2. İşletmelerde bilgi sistemi tipleri piramidi

Ders, daha önce sistem analizi dersinde de görülen ve MIS tanımında kullanılan piramitle başlar (ekrandan, 00:15:00). Bu derste piramidin içi açılarak ilerlenir.

### 2.1 Piramidin üç ekseni

Piramidin **sağ tarafında** bilgi sistemi tipleri aşağıdan yukarıya dizilir:

- Transaction Processing Systems (TPS): işlemsel bilgi sistemleri
- Management Information Systems (MIS): yönetim bilgi sistemleri
- Decision-Support Systems (DSS): karar destek sistemleri
- Executive Support Systems (ESS): üst yönetim bilgi sistemleri

Piramidin **sol tarafında** işletmedeki yönetim seviyeleri vardır: işlemsel seviye (Operational Level Systems), yönetim seviyesi (Management Level Systems) ve stratejik seviye (Strategic Level Systems). Piramidin **dikey dilimleri** ise işletmenin fonksiyonel alanlarıdır: satış ve pazarlama (Sales and Marketing), üretim (Manufacturing and Production), finans ve muhasebe (Finance and Accounting), insan kaynakları (Human Resources).

Hoca, dikey birimlerin adlarının her işletmede böyle olmak zorunda olmadığını vurgular. Bunlar temel işlemleri temsil eder; bazı işletmelerde daha az, bazılarında daha fazla birim olabilir, ek birimler de bulunabilir. Sağ ve sol taraf birbiriyle çakışır: sağdaki bilgi sistemi tipini soldaki yönetim kademesi kullanır.

Hoca burada önceki derste anlatılan bir dönüşümü de hatırlatır: son yıllarda işletmelerde **düzleşme** görülmektedir, yani ara yönetim kademeleri azalmaktadır.

### 2.2 Piramitteki örnekler

Karede piramidin katmanlarına bağlı örnekler şöyledir (ekrandan, 00:15:00):

| Seviye | Satış ve pazarlama | Üretim | Finans ve muhasebe | İnsan kaynakları |
|---|---|---|---|---|
| İşlemsel (TPS) | Order Processing (sipariş işleme) | Material Movement Control (malzeme hareket kontrolü) | Payroll, Accounts Payable (bordro, borç hesapları) | Employee Recordkeeping (çalışan kayıtları) |
| Yönetim (MIS, DSS) | Sales Management, Sales Region Analysis | Inventory Control, Production Scheduling | Annual Budgeting, Profitability Analysis | Relocation Cost Control, Contract Cost Analysis |
| Stratejik (ESS) | 5 Year Sales Trend Forecasting | 5 Year Operating Plan | Profit Planning | Personnel Planning |

Hoca örnekleri şöyle okur:

- **Satış ve pazarlama:** işlemsel seviyede günlük, kısa vadeli işlemler yapılır; bu alanda en alt seviyedeki işlem sipariş işlemedir. Yönetim seviyesinde satış yönetimi (MIS uygulaması) ve bölgelere göre satış analizi, satış tahmini (DSS uygulaması) vardır. Stratejik seviyede 5 yıllık satış trendleri tahmin edilir.
- **Üretim:** en altta malzeme hareketleri, orta seviyede envanter kontrolü, üstte 5 yıllık faaliyet ve üretim planı kararları.
- **Finans ve muhasebe:** temelde bordro ve muhasebe kayıtlarının tutulması; orta seviyede MIS olarak yıllık bütçe işlemleri, DSS olarak kârlılık ve kazanç analizleri.
- **İnsan kaynakları:** temelde çalışan kayıtlarının tutulması; yönetim seviyesinde yeniden yapılanmada çalışanların yer değiştirmesi için maliyet kontrolü (MIS), yeni çalışan yatırımları için maliyet analizi (DSS); stratejik seviyede uzun dönemli personel planlaması.

> **Ders sonrası not:** Hoca insan kaynaklarındaki DSS örneğini "yeni çalışan yatırımları için maliyet analizi" diye açıkladı; slayttaki ifade "Contract Cost Analysis" (sözleşme maliyet analizi) şeklindedir.

## 3. İşlemsel bilgi sistemleri (TPS)

### 3.1 Tanım ve özellikler

İşlemsel bilgi sistemleri, kurumun işlemsel seviyesinde kullanılan temel işletmecilik sistemleridir. Özellikleri girdi, işlem, çıktı ve kullanıcı başlıklarıyla verilir:

- Girdi: kurumda gerçekleşen işlemler ve olaylar.
- İşlem: sıralama, listeleme, güncelleme.
- Çıktı: ayrıntılı raporlar, listeler ve özetler.
- Kullanıcı: alt seviyedeki işlemsel personel ve bunların yöneticileri (amirler).

Alt seviyedeki örnekler piramitteki gibidir: satış-pazarlamada sipariş işleme, üretimde malzeme hareket kontrolü, finans-muhasebede muhasebe kayıtlarının tutulması, insan kaynaklarında çalışan kayıtlarının tutulması.

### 3.2 Bordro sistemi örneği

Hoca TPS'yi bir bordro sistemi üzerinden gösterir. Bordro sistemine gelen bilgiler işlenir ve güncellenen kayıtlar bir veri tabanına aktarılır. Buradan çalışan verisi alınır. Sistemin çıktıları (şemanın sağ tarafı) şunlardır:

- Genel ücretler ve diğer giderlerle ilgili bilgilerin ilgili birimlere gönderilmesi
- Yönetime giden raporlar
- Çalışanların kontrolü
- İstenildiğinde çevrim içi (online) sorgular

<!-- BELİRSİZ: Bordro şemasının ayrıntılı kutu adları karede okunamadı (bu anın karesi yok); liste altyazıdan kuruldu. -->

Hoca bu tür sistemlerin, programlama dersleri gibi temel derslerde yazılan, tek bir işlevi olan uygulamalara benzediğini söyler.

### 3.3 İşletme birimlerinde TPS uygulamaları

Piramitte her birim için yalnız bir örnek verilmişti. Bir sonraki slaytta tablo genişletilir. Her sütunda üstte sistemin temel işlevleri (Major functions of system), altta bu işlevler için hazırlanmış başlıca uygulamalar (Major application systems) yer alır (ekrandan, 00:25:00):

| Alan | Temel işlevler | Başlıca uygulama sistemleri |
|---|---|---|
| Satış/pazarlama | Customer service, Sales management, Promotion tracking, Price changes, Dealer communications | Sales order information system, Sales commission system, Sales support system |
| Üretim | Scheduling, Purchasing, Shipping/receiving, Operations | Machine control systems, Purchase order systems, Quality control systems |
| Finans/muhasebe | General ledger, Billing, Cost accounting | General ledger, Payroll, Accounts receivable/payable, Funds management systems |
| İnsan kaynakları | Personnel records, Benefits, Compensation, Labor relations, Training | Employee records, Benefit systems, Employee skills inventory |
| Diğer (ör. üniversite) | Admissions, Grade records, Course records, Alumni records | Registration system, Student transcript system, Curriculum class control systems, Alumni benefactor system |

Hocanın açıklamaları:

- **Satış-pazarlama:** temel işlemler fiyat değişikliklerinin oluşturulması, promosyon izleme, müşteri hizmetleriyle satış yönetiminin ilişkilendirilmesi gibi işlemlerdir. Bu işlemler için hazırlanan TPS'ler satış sipariş bilgi sistemi, satışlardan elde edilen komisyonu hesaplayan sistem ve satış destek sistemidir.
- **Üretim:** makinelerin kontrol sistemleri, ham madde satın alma sipariş sistemleri, kalite kontrol sistemleri. İşlemler üretimde kullanılan ham maddelerin listelenmesi, satın alınması, ulaştırılması ve üretilenin gönderilmesidir.
- **Finans-muhasebe:** faturalama, genel muhasebe, maliyet muhasebesi; uygulamalar genel muhasebe uygulamaları ve fon yönetim sistemleridir.
- **İnsan kaynakları:** personel kayıtlarının tutulması, personelin yeteneklerle ilişkilendirilmesi, personele aldırılacak eğitimin oluşturulması; uygulamalar çalışan kayıt sistemi ve hangi çalışanın hangi yeteneklere sahip olduğunu tutan çalışan yetenek envanteridir.
- **Diğer tipler:** üniversite gibi kurumlarda ders kayıtları, notların kaydedilmesi ve saklanması, giriş (kabul) işlemleri yapılır; bunlar için kayıt sistemi, öğrenci transkript sistemi, ders tanımları ve kontrol sistemi gibi sistemler vardır.

Tablonun üst kısmı birimlerde yapılan işlemleri, alt kısmı bu işlemler için yazılmış işlemsel bilgi sistemi örneklerini gösterir. Hepsi alt kademe yönetim seviyesinde yürür.

## 4. Yönetim bilgi sistemleri (MIS)

### 4.1 Özellikler

Yönetim bilgi sistemi, işletmenin yönetim seviyesine hizmet eden, kurumun işlemsel bilgi sistemlerinden çıkan şirket verisine erişimi ve rapor alınmasını sağlayan bilgi sistemidir.

- Girdi: TPS'den gelen özet işlem verisi; yüksek hacimli, günlük işleyen veri; karar aşaması için basit modeller.
- İşlem: rutin raporlama, basit modelleme, düşük düzeyde analiz.
- Çıktı: özet ve ayrıntılı raporlar.
- Kullanıcı: orta kademe yöneticiler.

Hoca, TPS'den veri alan tek sistemin MIS olmadığını, karar destek sistemlerinin de TPS verisini kullandığını belirtir. DSS bir MIS içinde de çalışabilir; ama daha geniş modellemeler yapıp yalnız karar vericilere destek olmak amacıyla da kullanılır. Farkı görmek için hoca bu noktada DSS özelliklerine de geçer (bkz. Bölüm 5).

### 4.2 TPS'lerden MIS'e bilgi aktarma

Slayttaki şema (ekrandan, 00:40:00) iki sütundan oluşur:

```text
Transaction Processing Systems          Management Information Systems

Order file        <-> Order processing system      -->  Sales data            \
Production master <-> Materials resource planning  -->  Unit product cost data  \
  file                system                       -->  Product change data      --> MIS --> Reports --> Managers
Accounting files  <-> General ledger system        -->  Expense data           /
                                                        (MIS FILES)
```

Soldaki üç TPS (sipariş işleme sistemi, malzeme kaynak planlama sistemi, genel muhasebe sistemi) her biri ayrı bir veri tabanıyla çalışır: sipariş dosyası, üretim ana dosyası, muhasebe dosyaları. Bunların her biri ayrı bir işlemsel bilgi sistemidir. Yönetim bilgi sistemi için bu sistemlerden veri parçaları MIS veri altyapısına aktarılır: satış verisi, birim ürün maliyet verisi, ürün değişim verisi ve gider verisi. MIS yazılımı bu verileri işler ve üretim, satış, harcama ve elde edilen kârla ilgili raporları, karar almaları ve planlama yapmaları için yöneticilere gönderir.

Hoca, sistem analizi dersinde de sorulan, bilgi sistemlerinin birbiriyle ilişkisini gösteren daireli şekli hatırlatır: en altta TPS vardır (sistem analizinde iş sistemleri de bu katmandaydı); TPS'den hem karar destek sistemine hem yönetim bilgi sistemine bilgi akar; bu ikisinden de üst yönetim bilgi sistemine veri aktarılır.

### 4.3 Örnek MIS raporu

Hoca bir MIS raporunun nasıl oluştuğunu müşteri, ürün ve satış bölgeleri üzerinden anlatır. Rapor üretim, satış ve muhasebe birimlerinin verisini birlikte kullanır ve şu alanları içerir:

- Ürün kodu
- Ürün tanımı
- Satış bölgesi
- Gerçekleşen satışlar
- Planlanan satışlar
- Gerçekleşen ile planlanan arasındaki fark

<!-- BELİRSİZ: Rapor tablosunun sayısal değerleri bu anın karesi olmadığı için alınamadı; yalnız sütunlar altyazıdan verildi. -->

Buradaki ana fikir: TPS'lerin her biri bir dikey birimde çalışırken, MIS üç birimden gelen bilgiyi kullanıp raporlayan bir uygulamadır.

## 5. Karar destek sistemleri (DSS)

### 5.1 Özellikler

Slayt (ekrandan, 00:35:00):

- Serve management level with data analysis for making decisions: karar almak için veri analizi yaparak yönetim seviyesine hizmet eder.
- Input: Low-volume data or massive databases, analytic models, and data analysis tools.
- Processing: Interactive, simulations, analysis.
- Output: Special reports, decision analyses, responses to queries.
- Users: Professionals, staff managers.

Hoca bunu şöyle açar: hedef karar vericilerin karar almasını sağlayacak analizleri yapmaktır. Girdi perspektifi çok geniştir: bir Excel dosyası da olabilir, büyük bir veri tabanı ya da büyük veri de. Analitik modeller dışarıdan eklenir ("şu analitik modele göre çalıştır" denir); veri analizi için SPSS'teki gibi araçlar ve simülasyon araçları kullanılabilir. İşlemler etkileşimli işlemler, simülasyonlar ve analizlerdir; karar analizinde en çok kullanılanlar what-if (ya şöyle olursa) analizleri ve karar modelleridir. Kullanıcılar karar verme aşamasında çalışan uzmanlar ve danışmanlardır; orta kademe yöneticiler de kullanabilir.

### 5.2 Gemi yolculuk analizi örneği

Hoca DSS'e bir yolculuk (güzergâh) analizi örneği verir. Ürün gönderilirken izlenecek yolu belirlemek için analitik modeller kullanılır:

- Kısıtlar: gönderimi yapacak gemilerin hız ve kapasite bilgisi, liman mesafeleri.
- Maliyet bilgileri: yakıt harcaması, daha önceki maliyet bilgileri, liman ücretleri.
- Model seçimi: simülasyon mu yapılacak, yoksa kârlılık analizleri mi, karar verilecek.
- Sonuç: gönderim için bir güzergâh kararı.

Sistem tek yönlü değildir: kullanıcı soru gönderir, sistem cevap verir; yani sorguların gidip cevapların geldiği etkileşimli bir ortamdır. Bu sistemleri genellikle orta düzey yöneticiler ve onların danışmanı olan uzmanlar kullanır.

<!-- BELİRSİZ: Gemi analizi şemasının karesi yok; örnek altyazıdan kuruldu. -->

## 6. Üst yönetim bilgi sistemleri (ESS/EIS)

### 6.1 Özellikler

Executive support system (ESS) ya da executive information system (EIS), Türkçede üst yönetim bilgi sistemi (ÜBS) diye anılır. Kurumun stratejik seviyesindeki yöneticilere hizmet eder ve üst kademe yöneticiye bir hesaplama ve iletişim ortamı sağlar.

- Girdi: iç ve dış veri. Üst yönetici yalnız kurum verisini değil, finans bilgileri gibi kurum dışındaki veri tabanlarını da kullanır; sistem bunları kullanıma hazır hale getirir.
- İşlem: grafikler, simülasyonlar, etkileşimli soru-cevap.
- Çıktı: projeksiyonlar ve sorgulara cevaplar. Projeksiyon, mevcut ya da arşiv verisini kullanarak gelecek hakkında tahmin yürütmek demektir; çıktılar yönlendiricidir.
- Kullanıcı: yalnız üst yöneticiler. Bu yüzden uygulamaların üst yöneticilere hazır kullanım sunması istenir.

### 6.2 ÜBS örneği

Slayttaki şemada ortada bir veri bloğu ve ona bağlı üç ESS iş istasyonu vardır (ekrandan, 00:50:00):

| Internal Data (iç veri) | External Data (dış veri) |
|---|---|
| TPS/MIS data | Dow Jones |
| Financial data | Internet news feeds |
| Office systems | Standard & Poor's |
| Modeling/analysis | |

Her ESS iş istasyonunda (ESS Workstation) şunlar bulunur: menüler (Menus), grafikler (Graphics), iletişim (Communications), yerel işlem (Local processing).

Hoca iç veriyi TPS'den gelip MIS'te işlenen veri, finansal veri ve modelleme/analiz verisi olarak açıklar. Dış veri olarak uluslararası endeksleri, internetteki haber kaynaklarını ve "standartları" sayar: bir strateji oluşturulacaksa o alanla ilgili standartların da göz önünde bulundurulması gerekir. Üst yöneticinin kullandığı istasyonun grafik, menü ve iletişim birimleri olan, aynı zamanda yerel işlem yapabilen bir çalışma ortamı olması önerilir. Kısaltma olarak ESS, EIS ya da ÜBS kullanılabilir.

> **Ders sonrası not:** Hoca dış veri bloğundaki "Standard & Poor's" maddesini "standartlar" diye yorumladı ve iç-dış veriyi bir yerde "çıktılar" diye andı. Şemada bunlar sisteme giren dış veri kaynaklarıdır; Standard & Poor's büyük olasılıkla bir finansal derecelendirme ve borsa endeksi kuruluşu olarak Dow Jones gibi piyasa verisi örneğidir.

## 7. Temel işletmecilik fonksiyonları ve bilgi sistemleri

Bilgi sistemi tiplerinden sonra hoca temel işletmecilik fonksiyonlarına (Major Business Functions) geçer: satış-pazarlama, üretim, finans-muhasebe ve insan kaynakları. Her birinde işlemsel, orta ve stratejik seviyede hangi sistemlerin kullanıldığını örnekler.

### 7.1 Satış ve pazarlama sistemleri

Slayt (ekrandan, 00:55:00):

- Help identify customers: müşterilerin tanımlanmasına yardım eder, işlem yapılan müşterileri kaydeder.
- Develop products and services: kurumun ürün ve hizmetlerini geliştirir.
- Promote products and services: ürün ve hizmetlerin tanıtımını (promosyonunu) yapar.
- Sell products and services: satış yapar.
- Provide ongoing customer support: mevcut müşterilere sürekli destek sağlar.

Bu alanın bilgi sistemi karşılığı en çok müşteri ilişkileri yönetimi (Customer Relationship Management, CRM) adıyla bilinir. Hoca, CRM'yi destekleyen altyapıda teknik olarak veri madenciliği, veri tabanı ve büyük veri uygulamalarının çok yer tuttuğunu belirtir. Bu alanda yazılım şirketlerinin geliştirdiği çok sayıda hazır program vardır; bir kuruma danışmanlık yapan biri gibi bu programların olanakları ve maliyetleri incelenip fizibilite yapılmalıdır.

Satış-pazarlama sistem tablosu (ekrandan, 01:15:00):

| System | Description | Organizational Level |
|---|---|---|
| Order processing | Enter, process, and track orders | Operational |
| Pricing analysis | Determine prices for products and services | Management |
| Sales trend forecasting | Prepare 5-year sales forecasts | Strategic |

Hoca, fiyat analizinin yalnız üretim maliyetine göre değil, arşiv verisine, geçmiş satış bilgilerine ve bölgelere göre karar veren bir sistem olduğunu söyler. Satış trend tahmininde hem karar destek hem yönetim bilgi sistemi kullanılabilir; 5 yıllık satış tahmini stratejik seviyededir.

### 7.2 Üretim sistemleri

Slayt (ekrandan, 01:20:00):

- Planning, development, production of products and services: ürün ve hizmetlerin planlanması, geliştirilmesi ve üretimi.
- Planning, development, maintenance of production facilities: üretim tesislerinin planlanması, geliştirilmesi ve bakımı.
- Acquisition, storage, availability of materials: malzemenin temini, depolanması ve bulunabilirliğinin takibi.
- Scheduling materials, facilities, labor: malzeme, tesis ve iş gücünün çizelgelenmesi.
- Controlling the flow of production: üretim akışının (üretim süreçlerinin) kontrolü.

Üretimdeki seviyeler:

- İşlemsel seviye: makine kontrolü; üretimde kullanılan cihaz ve makinelerin hareketlerinin kontrolü ve sürekli çalışabilirliğinin sağlanması.
- Yönetim seviyesi: üretim planlama; hangi üründen ne zaman kaç tane üretileceğine karar verilmesi.
- Stratejik seviye: yeni olanaklar ve yeni üretim lokasyonları (tesisler) hakkında karar verilmesi.

<!-- BELİRSİZ: Üretim sistem tablosunun karesi yok; seviyeler altyazıdan verildi. -->

Üretim biriminde işlemsel bilgi sistemi, yönetim bilgi sistemi ve stratejik seviyede üst yönetim bilgi sistemi bulunur; ayrıca hem ÜBS'ye hem MIS'e yardımcı karar destek sistemleri de vardır.

**Envanter kontrol sistemi örneği:** üretim biriminde çalışan bu sistem çevrim içi sorgulara cevap verir. Her envanter birimi için birim kodu, tanımı, eldeki miktar ve sipariş bilgisi tutulur; yönetime bunların raporları gönderilir. Böylece yalnız üretim değil, üretilen maddelerden elde ne kadar olduğu da görülebilir.

### 7.3 Finans ve muhasebe sistemleri

Finans-muhasebe sistemleri firmanın finansal değerlendirmelerini yapar: nakit akışı gibi finansal varlıkların yönetimi, yeni finansal yaklaşımlara karar verilmesi, finansal kayıtların tutulması ve bakımı.

- İşlemsel seviye: muhasebe kayıtlarının tutulması.
- Yönetim seviyesi: kısa dönemli bütçe hazırlanması.
- Stratejik seviye: uzun vadeli kâr planlaması.

> **Ders sonrası not:** Hoca finansal varlıkları sayarken "nakit akışı, stokları" dedi. Bu slaydın karesi yok; kaynak kitaptaki ifade büyük olasılıkla "cash, stocks, bonds" biçimindedir ve buradaki "stocks" envanter değil, hisse senetleri anlamındadır.

### 7.4 İnsan kaynakları sistemleri

İnsan kaynaklarında yapılan işler: potansiyel çalışanların kaydedilmesi, çalışan kayıtlarının bakımı, çalışanların yeteneklerinin izlenmesi, iş performanslarının ve eğitim bilgilerinin kaydedilmesi. Daha üst seviyede kariyer geliştirme ve planlaması da bu sistemlerle takip edilebilir.

- İşlemsel seviye: eğitim ve geliştirme sistemleri; çalışanların eğitimlerinin, yeteneklerinin ve performanslarının izlenmesi ve güncellenmesi.
- Yönetim seviyesi: ücretlerin ve çalışanın getirdiği katma değerin izlenmesi ve kıyaslanması.
- Stratejik seviye: uzun dönemli insan kaynakları planlaması. Hoca bu planlamada bazen yapay zekâ ve karar destek uygulamalarının da kullanılabileceğini söyler.

İnsan kaynakları sisteminde çalışan bilgileri temel olarak tutulur. Sistem farklı departmanlara (ör. bordroya) bilgi gönderir, yönetime raporlar üretir, çalışanlar hakkında istendiğinde sorgulama yapılmasını sağlar ve üst ile orta yönetime insan kaynakları planlamasıyla ilgili yorumlar sunar.

## 8. Birimler arası iş süreçleri

Gerçek uygulamaların çoğunda birden fazla dikey birim etkileşir; günlük hayatta, alışverişte ya da kurumlarda karşılaşılan sistemlerin hedefi de budur. Örneğin satış, pazarlama ve üretim arasında birçok uygulamada geçişlilik vardır.

Hoca bunu **siparişin gerçekleştirilmesi** süreciyle örnekler:

1. Satış birimi: sipariş oluşturulur ve sipariş girişi yapılır.
2. Muhasebe birimi: müşterinin kredisi kontrol edilir; kredi uygunsa sipariş onaylanır ve bilgi üretim birimine aktarılır.
3. Üretim birimi: ürün toplanır ve gönderilir.

Böylece üç farklı dikey birim birlikte çalışarak tek bir işlemi tamamlar. Yönetim bilgi sistemlerinde hedef, işletmede herhangi bir işlem yapılırken farklı birimlerin aynı veri tabanını kullanarak işlemi sonuçlandırmasıdır.

## 9. Uygun bir kurumsal uygulama örneği seçmek

Hoca, bilgi sistemi örneği seçerken yapılan tipik hataları kavramsal olarak açıklar:

- Kütüphane bilgi sistemi gibi örnekler, TPS tablosunda "diğer tipler" (ör. üniversite) grubuna düşer. Dersin odağı ise işletmelerdeki fonksiyonel birimlerdir (satış-pazarlama, üretim, finans-muhasebe, insan kaynakları).
- Sistem analizi dersindeki gibi "etrafınıza bakıp bir sistem seçmek" yerine, işletmelerde gerçekleşen temel işlemlerden biri seçilmeli ve önce o konudaki hazır programlar incelenmelidir.
- Proje yönetim sistemi de işletmelerde kullanılır (ör. bir AR-GE grubunda ya da yazılım geliştirme biriminde), ama temel dikey birimlerin işlevlerini öğrenmek açısından bu birimlerden bir uygulama seçmek daha uygundur.
- Temel (TPS) işlemler yerine yönetim bilgi sistemi tarzında, ERP içindeki alt başlıklara karşılık gelen bir uygulama seçilmelidir.
- Bir alanın tamamı (ör. bütün insan kaynakları) çok geniştir; bir alt modül seçilmelidir. İlk akla gelen genel alt modüller yerine, o alandaki yazılımlar ve birimlerde gerçekten yapılan işler incelenerek daha özgül modüller belirlenmelidir.
- Depo yönetim sistemi gibi bir konuda önce hangi dikey birimle (ör. CRM ile mi) ilişkili olduğu belirlenmeli; sonra depo yönetimiyle ilişkili diğer sistemler de çerçeveye alınarak gerçek hayattaki sistemlerle ilişkilendirilmelidir.
- Fizibilite analizinde seçilen alanda iki ya da üç farklı yazılım şirketinin geliştirdiği yazılımlar değerlendirilmelidir.

## 10. Kurumsal uygulamalara giriş: ERP, SCM, CRM, KMS

### 10.1 Kurumsal uygulama mimarisi

Son slayt grubunda (Enterprise Application Architecture) dikey birimlerin birbiriyle ilişkilendirildiği ve birbirinden bilgi aldığı kurumsal uygulamaların yapısı görülür. Mimarinin bileşenleri:

- Kurumsal sistemler (Enterprise Systems): kurumun bütün işleyişiyle ilişkili çekirdek yapı.
- Tedarik zinciri yönetimi (Supply Chain Management, SCM): tedarik, üretim ve bunlarla ilişkili mali işlemler.
- Müşteri ilişkileri yönetimi (Customer Relationship Management, CRM): satışlardaki primlerin hesaplanmasında insan kaynaklarıyla birlikte çalışmak gibi, bütün dikey birimleri içine alan uygulamalar.
- Bilgi yönetim sistemleri (Knowledge Management Systems, KMS).

Bu uygulamalar müşterileri, dağıtıcıları, tedarikçileri (toptancıları) ve iş ilişkisi içinde olunan diğer firmaları da ilgilendirir; işletmedeki bütün fonksiyonel alanlar bu uygulamaların içinde yer alır.

<!-- BELİRSİZ: Kurumsal uygulama mimarisi şemasının karesi yok; bileşenler altyazıdan verildi. -->

> **Ders sonrası not:** Hoca bir yerde SCM için "satış zinciri" dedi; doğrusu tedarik zinciridir. Hoca da ilerleyen kısımda "tedarik zinciri yönetimi" ifadesini kullandı.

### 10.2 Geleneksel sistemler ve ERP

Geleneksel yapıda dikey sistemlerde uygulamalar tek tek gerçekleşir: hangi iş yapılacaksa onunla ilgili bir bilgi sistemi kurulur. Bu sistemler diğer uygulamalardan bilgi alsa da ayrı ayrı çalışır.

Kurumsal kaynak planlama (Enterprise Resource Planning, ERP) yapısında ise tek bir bilgi sistemi, organizasyondaki dikey grupların iş süreçlerini modeller ve daha otomatik hale getirir. Ortada iş süreçlerini kurumsal seviyede tanımlayan bir kurumsal sistem vardır; üretim, finans, insan kaynakları ve satış-pazarlama bu sisteme bilgi gönderir ve ondan bilgi alır. Satın alma yapılan şirketler (tedarikçiler) ve müşteri şirketler de iki yönlü bilgi alışverişi yapar; yani işlemler kurum sınırlarının dışında da sürer.

### 10.3 SCM ve CRM'ye kısa bakış

**Tedarik zinciri yönetimi**, firma ile tedarikçiler arasında üretimi ve dağıtımı optimize etmek için bilgi akışını sağlar. Satın alma, gerçekleştirme, taşıma (hareket) ve üretim işlemlerini kapsar ve kurumun bütün birimleri arasında iş birliği kurar. İlerleyen konularda tedarik zinciri süreci, tedarik zinciri yönetiminin ticaretle ilişkisi, diğer birimlerle ilişkilendirme ve gerçek zamanlı iş birliklerinin nasıl kurulduğu ele alınacaktır.

**Müşteri ilişkileri yönetimi** tek bir dikey birimde değil, bütün birimlerle ilişkili çalışır. Potansiyel müşterilerin kim olduğu, teknoloji ve ticaret boyutu, müşteri hareketlerinin satış-pazarlamayla nasıl koordine edileceği, bütün müşteri hareketlerinin izlenmesi ve analizi, müşteri memnuniyeti, müşteri kaybı (kaçışı) ve kazanımı gibi konuları içerir.

> **Ders sonrası not:** Hoca CRM'nin "insan kaynakları içinde tek bir dikey boyutta değil" çalıştığını söyledi; bağlam satış-pazarlama olduğu için bu büyük olasılıkla dil sürçmesidir. Ana fikir, CRM'nin tek bir birime bağlı kalmayıp bütün birimlerle ilişkili olmasıdır.

Bilgi yönetim sistemlerinde ise kurumsal bilginin nasıl toplandığı, yönetildiği ve faydaya dönüştürülerek geri çağrıldığı ele alınacaktır. Ayrıca tek ülkede değil, birden çok ülkede faaliyet gösteren küresel şirketlerin yapılanması bir Zara örneği üzerinden incelenecektir.

> **Ek bilgi (derste anlatılmadı):** ERP sistemleri genellikle finans, insan kaynakları, üretim, satın alma ve satış gibi modüllerden oluşur ve bu modüller ortak bir veri tabanını paylaşır. Bu yüzden ERP'de bir birimde girilen veri (ör. bir sipariş) diğer birimlerde ayrıca girilmeden kullanılabilir; Bölüm 8'deki sipariş süreci bunun tipik örneğidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:31:15): Yönetim bilgi sistemlerinin özellikleri nelerdir?

> **Cevap (derste verildi):** Yönetim seviyesine hizmet eder ve işlemsel sistemlerden çıkan şirket verisine erişim ve rapor sağlar. Girdisi TPS'den gelen özet ve yüksek hacimli işlem verisi ile basit modellerdir; işlemleri rutin raporlama, basit modelleme ve düşük düzeyde analizdir; çıktısı özet ve ayrıntılı raporlardır; kullanıcıları orta kademe yöneticilerdir.

**Soru 2** (derste sözlü, 00:43:07): Karar destek sistemlerinde hangi özellikler vardır?

> **Cevap (derste verildi):** Karar almak için veri analizi yaparak yönetim seviyesindeki karar vericilere hizmet eder. Girdisi düşük hacimli veri ya da büyük veri tabanları, analitik modeller ve veri analiz araçlarıdır; işlemleri etkileşimli işlemler, simülasyonlar ve karar analizleridir (ör. what-if); çıktısı özel raporlar, karar analizleri ve sorgulara cevaplardır; kullanıcıları uzmanlar, danışmanlar ve orta kademe yöneticilerdir.

**Soru 3** (derste sözlü, 01:20:20): Üretim biriminde alt, orta ve stratejik seviyede hangi işlemler gerçekleşir?

> **Cevap (derste verildi):** Alt seviyede makine kontrolü (cihaz ve makinelerin hareketlerinin kontrolü, sürekli çalışabilirliğin sağlanması), orta seviyede üretim planlama (hangi üründen ne zaman kaç tane üretileceği), stratejik seviyede yeni olanak ve üretim lokasyonu kararları.

## Dersin Toparlaması

Bu derste bilgi sistemi tipleri piramidi açılarak işletmenin her fonksiyonel alanında hangi yönetim seviyesinde hangi bilgi sisteminin kullanıldığı ayrıntılandırıldı. TPS günlük işlemleri tek işlevli uygulamalarla yürütür; MIS ayrı TPS'lerin verisini birleştirip orta yöneticiye rapor sunar; DSS geniş bir veri yelpazesi ve analitik modellerle karar analizi yapar; ESS iç ve dış veriyi birleştirip üst yönetime projeksiyon sağlar. Satış-pazarlama, üretim, finans-muhasebe ve insan kaynakları alanlarının her biri için işlemsel, yönetim ve stratejik seviye örnekleri verildi; sipariş süreci örneğinde birden fazla birimin aynı veri üzerinde birlikte çalıştığı gösterildi.

Dersin sonunda kurumsal uygulama mimarisine giriş yapıldı: geleneksel, birbirinden ayrı dikey sistemlerin yerine ERP gibi tek bir kurumsal sistemin iş süreçlerini modellediği yapı ve SCM, CRM, bilgi yönetim sistemleri tanıtıldı. Bir sonraki konu bu kurumsal uygulamaların, özellikle tedarik zinciri yönetimi ve müşteri ilişkileri yönetiminin ayrıntıları ve küresel şirket örnekleri olacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
