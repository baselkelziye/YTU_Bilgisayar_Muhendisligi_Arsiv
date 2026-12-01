# Ders 9 Genişletilmiş Notu: Ayrıntılı Tasarım Tekrarı ve Veri Tabanı Tasarımı: ER Diyagramı, Kardinalite, Sınıf Diyagramı ve Chen Notasyonu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tasarım aşamasının tekrarı
- 2. Ayrıntılı tasarım: çıktı ve girdi tasarımı
- 3. Veri saklama ortamı tasarımı ve kullanıcı ara birimi
- 4. Varlıklar, atribütler ve ilişkiler
- 5. Veri varlıkları ve nesneler
- 6. ER diyagramında kardinalite ve anahtarlar
- 7. Sınıf diyagramı tekrarı
- 8. Chen notasyonu ile ER diyagramı
- 9. Farklı ER gösterimleri ve özet
- Örnek Sorular
- Dersin Toparlaması

## 1. Tasarım aşamasının tekrarı

Ders, önceki haftalarda işlenen tasarım aşamasının kısa bir tekrarıyla başlar. Nesneye yönelik yaklaşım ve analiz ile tasarımda kullanılan diyagramlar daha önce görülmüştü. Tasarım iki kısımda ele alınır: genel tasarım ve ayrıntılı tasarım.

Genel tasarımda donanım altyapısı hazırlanır ve kurulur, yazılımın planı oluşturulur, yani hangi modüllerin olacağı belirlenir. Klasik (yapısal) yaklaşımda bunun için yapı diyagramı kullanılır. Nesneye yönelik tasarımda hangi nesnelerin hangi işlemlere gireceği bir ardışıl (sequence) diyagramla gösterilir ve tasarım için sınıf diyagramı oluşturulur. Sürekli saklanacak veri için de genel tasarım çerçevesinde ER diyagramı hazırlanır.

Ayrıntılı tasarımın kapsamı beş başlıktır: çıktı tasarımı, girdi tasarımı, veri tabanı tasarımı, program tasarımı ve ara birim tasarımı. Hoca önce bunlardan çıktı ve girdi tasarımını özetler, sonra dersin asıl konusu olan veri tabanı tasarımına geçer. Anlatım, ders kitabının Word belgesi ekrana yansıtılarak yapılır.

## 2. Ayrıntılı tasarım: çıktı ve girdi tasarımı

### 2.1 Çıktı tasarımının hedefleri

Yazılım oluşturulduktan sonra çıktılar elde edilir. Kitaptaki listeye göre çıktı tasarımında şu amaçlar göz önünde tutulur (ekrandan, 00:10:00):

- belirlenen amaca hizmet etme,
- kullanıcı için anlamlı olma,
- uygun miktarda olma,
- çıktıların hangi kullanıcılara dağıtılacağının doğru belirlenmesi,
- çıktının zamanında sağlanması (günlük, aylık, yıllık ya da koşula bağlı raporlar),
- doğru çıktı yönteminin (ortamının) seçilmesi.

Aynı sayfadaki Şekil 8.7 "Çıktı Tasarımında Amaçlar" bunu bir şema olarak verir: ortada "TASARIM" kutusu, çevresinde altı elips: "Amaca uygun olma", "Anlamlı olma", "Uygun sayıda olma", "Uygun dağıtımı sağlama", "Zamanında temin etme", "Etkin çıktı yöntemi" (ekrandan, 00:10:00). Hoca bunlara etkin çıktı yönetiminin belirlenmesini de ekler.

Çıktılardan bazı sorunlara çözüm getirmeleri de beklenir. Kolay izlenebilmeleri için alfabetik, kronolojik ya da maliyete göre sıralanabilmeleri gerekir. Kabul edilebilir sınırları göstermeleri gerekir: hocanın örneğinde bir tıbbi teşhis çıktısında ölçülen değerin yanında kabul edilen (normal) değer aralığı da verilir. Çıktı yazı ya da grafik olabilir; grafikse renkleri ve ölçeği ayarlanmalı, hangi rengin neyi belirteceği, hangi işaretlerin ve hangi grafik türlerinin kullanılacağı belirlenmelidir.

### 2.2 Girdi tasarımı ve kodlama

Girdi tasarımında bilgi girişinin nasıl bir ekrandan yapılacağı önemlidir. Hedefler etkinlik, doğruluk ve basitliktir. Kullanıcının rahat ve hata yapmadan veri girebilmesi için ekranlar düzgün ve basit hazırlanmalıdır.

Girdi tasarımının bir parçası da kodlamadır. Girdi bilgisinin sınıflamaya, sıralamaya ve hesaplamaya uygun olması için bilgi bir kodla tarif edilir. Örneğin hastalık bilgisi uzun uzun yazılırsa kayıtlar birbirine karışır, sınıflamak ve saymak zorlaşır; bu yüzden hastalıklar kodla belirtilir. Önceki derste eğitim düzeyi için de örnek verilmişti. İyi bir kodlamada kod değerleri anlamlı olmalı, kolay değişmemeli, tekrarlanmamalı, birbirine çok benzeyip karışıklığa yol açmamalı ve buna göre kodlama aralıkları belirlenmelidir.

### 2.3 Ekran tasarımı ve renk kullanımı

Bilgi giriş ekranlarının tasarımı ayrı bir uzmanlık konusudur, web tasarımında da önem kazanır; ama sistem analisti bunları takip edecek düzeyde bilmelidir. Kullanıcıyı yormayan ve hata yapmaya yöneltmeyen renkler seçilmelidir. Kitaptaki "Ekran Tasarımında Renk Kullanımı" paragrafına göre zemin ve kalem renklerinin doğru belirlenmesi bilgi girişini kolaylaştırır; fazla parlak ve koyu renklerden kaçınılmalı, önemli alanlar parlak hâle getirilmeli, zemin ve kalem rengi zıt renklerden seçilmelidir (ekrandan, 00:05:00). En kolay okunan beş renk grubu:

| Zemin | Kalem (yazı) |
|---|---|
| sarı | siyah |
| beyaz | yeşil |
| beyaz | mavi |
| mavi | beyaz |
| siyah | sarı |

En zor okunan gruplar ise yeşil üzerine kırmızı ve kırmızı üzerine mavidir (ekrandan, 00:05:00). Doğru veri giriş birimi tasarımı için etkin kodlama ve etkin, verimli bilgi girişi sağlanmalı; doğruluk ve geçerlilik (validation, verification) testleriyle kaliteye önem verilmelidir (ekrandan, 00:15:00).

## 3. Veri saklama ortamı tasarımı ve kullanıcı ara birimi

### 3.1 Veri saklama ortamı tasarımı

Veri tasarımı denince aslında veri tabanı tasarımı anlaşılır. Kitabın "8.2.3 Veri Saklama Ortamı Tasarımı" bölümüne göre veri tasarımı, veri yapısının tanımlanmasını konu alır. Veri yapısının tasarlanması sistem tasarımında ilk ele alınan ve en önemli görevdir; veri yapısının program yapısına etkisi ve işlemlerin karmaşıklığı nedeniyle veri tasarımı, sistem tasarımının kalitesini önemli ölçüde etkiler. Veri tasarımında ilk iş, gereksinim analizi ve spesifikasyonu aşamasında tanımlanmış veri varlıklarının (veri yapılarının) mantıksal gösterimlerinin seçilmesidir (ekrandan, 00:15:00).

Veri saklama ortamının tasarımında şu hedefler gözetilir (ekrandan, 00:15:00):

- verinin kullanıcı istediği anda kullanılabilir olması,
- doğru ve uyumlu olması, veri bütünlüğünün sağlanması,
- güncelleştirmenin etkin yapılabilmesi,
- bilgi geri çağırmanın amaca uygun ve etkin gerçekleştirilmesi.

Hoca veri bütünlüğünü şöyle açıklar: veri tabanında bir ekleme, silme ya da değişiklik yapıldığında bunun tutarlı biçimde kayıt altına alınmasıdır. Örneğin kayıt sırasında bir donanım arızası olursa veri tabanı yönetim sisteminin bütünlüğü korumaya yardım edecek yapıları olmalıdır; bugünkü veri tabanı yönetim sistemlerinin hemen hepsi bunu sağlar. Ayrıntısı veri tabanı dersinde görülecektir.


### 3.2 Kullanıcı ara birim tasarımı

Kullanıcı ara birimi, bilgi girişi ve işlemler sırasında kullanıcıya girilen bilginin doğru formda olup olmadığını, işlemin tamamlanıp tamamlanmadığını bildiren, "beklemeniz gerekiyor", "hata oluştu" gibi mesajlarla kullanıcıyla etkileşen ekranlardır. Bu ekranların hepsinin aynı yapıda olması uygundur. Hedefler etkinlik, kullanım kolaylığı, hataları azaltma, veri giriş hızını artırma, ergonomi ve kullanıcının alışkanlıklarına ve yapısına uygunluktur.

Kitapta sayılan ara birim problemlerinden bazıları (ekrandan, 00:20:00):

- bilginin düzensiz görünümde yığınlar şeklinde olması,
- kullanıcının yürütmesi gereken çeşitli görevler arasındaki geçişin uyumlu olmaması,
- ekrandaki komutlarda kullanılan terminolojinin karmaşık olması,
- sistemin verdiği hata mesajlarının açıklayıcı olmaması,
- el kitaplarının anlaşılmaz derecede karmaşık olması.

## 4. Varlıklar, atribütler ve ilişkiler

Bu noktadan sonra hoca, Satzinger, Jackson ve Burd'ün *Systems Analysis and Design in a Changing World* (2. baskı) kitabının 5. bölüm slaytlarına geçer ve veri tabanı yapısının nasıl kurulacağını anlatır.

### 4.1 Hangi varlıklar hakkında bilgi tutulacak?

Veri tabanında sürekli saklanacak veri, ER (varlık-ilişki) diyagramlarıyla modellenir. Bunun hazırlığı analiz sırasında başlar. Önce hangi varlıklar hakkında bilgi tutulacağı belirlenir, sonra bu varlıkların atribütleri, yani hangi bilgi parçalarına ihtiyaç duyulduğu çıkarılır. Bir öğrenci bilgi sisteminde hakkında sürekli bilgi tutulması gereken varlıklar öğrenciler, dersler, öğretim üyeleri ve bölümlerdir. Bu bilgilerin sürekli saklanması, her işlemin baştan farklı bilgilerle yapılmasını önler.

### 4.2 Şeylerin özellikleri: ilişki ve atribüt

Slaytta ("Characteristics of Things") iki kavram tanımlanır (ekrandan, 00:25:00, sol paneldeki slayt):

- **İlişki (relationship):** belirli şeyler arasında doğal olarak oluşan bağ. İki yönde vardır. Bir kardinalitesi (çokluğu) vardır. Birli (unary), ikili (binary), üçlü (ternary) ya da n'li olabilir.
- **Atribüt:** bir şey hakkındaki belirli tek bir bilgi parçası.

Öğrenci varlığı için numara, ad soyad ve bölüm mutlaka tutulacak atribütlerdir. İlişki ise bir varlığın diğer varlıkla nasıl bir bağı olduğunu gösterir. İlişkinin sayısal (bire bir, bire çok, çoka çok) ve zorunluluk/seçimlik yönleri vardır. Hoca, ER diyagramlarında üçlü ve n'li ilişkilerin hepsinin ikili ilişkilere dönüştürüldüğünü belirtir.

Slaytta varlıklar arasında doğal olarak oluşan ilişkilere bir örnek verilir: bir kişi (müşteri) bir sipariş verir; örneğin muhasebe departmanında çalışan bir kişi belirli bir siparişi vermiştir ve sipariş, sipariş kalemlerini içerir. <!-- BELİRSİZ: "Relationships Naturally Occur Between Things" (Figure 5-19) slaytının karesi yok; ayrıntılar altyazıdan. -->

### 4.3 Atribütler ve değerler

"Attributes and Values" (Figure 5-20) tablosu, varlığın atribütleri ile kayıtların aldığı değerleri ayırır (ekrandan, 00:25:00). Sol sütun "bütün müşterilerin sahip olduğu atribütleri", sağ taraf "her müşterinin her atribüt için bir değeri olduğunu" gösterir:

| Atribüt | Müşteri 1 | Müşteri 2 | Müşteri 3 |
|---|---|---|---|
| Customer ID | 101 | 102 | 103 |
| First name | John | Mary | Bill |
| Last name | Smith | Jones | Casper |
| Home phone | 555-9182 | 423-1298 | 874-1297 |
| Work phone | 555-3425 | 423-3419 | 874-8546 |

Burada "müşteri" bir varlıktır, sol sütundakiler varlığın atribütleridir, sağdaki değerler ise her atribütün farklı müşterilerde aldığı değerlerdir. Hoca, program yazarken de girilmesi zorunlu bilgilerin işaretlendiğini hatırlatır.

## 5. Veri varlıkları ve nesneler

Geleneksel bilgi sistemi yaklaşımında saklanacak şeylere veri varlıkları denir. Slayta göre veri varlıkları sistemin hakkında veri saklaması gereken şeylerdir, ER diyagramıyla modellenir ve genellikle ilişkisel veri tabanı geliştirmede kullanılır. ER, *Entity* ve *Relationship* sözcüklerinin baş harfleridir.

Nesneye yönelik yaklaşımda ise nesneler hem sistemdeki işi yapar hem de bilgiyi saklar; davranışları ve atribütleri vardır. Bir şeyin tipi sınıftır, belirli bir örneği nesnedir, metotlar nesnelerin davranışlarıdır. Hoca, slayttaki kısa tanımda yalnız sınıf, nesne ve metot geçse de nesnenin atribütleri de olduğunu ekler. Veri varlıklarında metot görülmez; yapılacak işlemler ayrı programlarla bağlanır.

"Data Entities Compared with Objects" (Figure 5-21) şekli bu farkı gösterir (ekrandan, 00:30:00):

- **Üst kısım (veri varlıkları işlemlerden ayrıdır):** girdi (input) ve çıktı (output) okları ayrı bir işlem kutusuna (process 1, process 2, process 3) bağlanır; işlem kutusu çift yönlü okla bir "Data entity" silindirine bağlıdır. Veri, işlemlerden geçer ve sonuçlar tekrar veri tabanına aktarılır; işlemler ayrı bir noktada oluşur.
- **Alt kısım (nesneler veriyi ve onu işleyen metotları tek birimde sarmalar):** "Object" kutusunun içinde "Data belonging to the object" ve "Methods that process the data" birlikte yer alır; nesneye giren ve çıkan oklar "message" olarak etiketlidir.

Nesne yapısındaki bu birliktelik sarmalama (encapsulation) kavramıdır. İşlemleri mesajlar tetikler; hangi mesajla hangi işlemin tetikleneceği görülebilir.

## 6. ER diyagramında kardinalite ve anahtarlar

### 6.1 Basit ER diyagramı

"Simple ERD" (Figure 5-22) slaytında iki varlık vardır: Customer ve Order (ekrandan, 00:55:00). Aralarındaki çizginin müşteri tarafında tek dik çizgi, sipariş tarafında daire ve kaz ayağı bulunur. Açıklamalar:

- "a Customer can place zero or more Orders": bir müşteri sıfır ya da çok sipariş verebilir.
- "an Order must be placed by exactly one Customer": bir sipariş tam olarak bir müşteri tarafından verilmiş olmalıdır.

Hoca bunu şöyle okur: bir müşteri çok sayıda sipariş verebilir, ama bir sipariş yalnız bir müşteriyle ilişkilendirilir, birden fazla müşteriyle ilişkilendirilmez; çünkü işlemi kimin yaptığı bellidir. Müşteriden siparişe "sıfır ya da çok", siparişten müşteriye "bir ve yalnız bir" ilişki vardır. Bir kişi müşteri kayıtlarında bulunduğu hâlde şimdiye kadar hiç sipariş vermemiş olabilir; bu yüzden sipariş tarafı seçimliktir. Buna karşılık bir sipariş verilmişse karşılığında mutlaka bir müşteri kaydı vardır.

### 6.2 Kardinalite sembolleri

Varlıklar arasındaki ilişki sayısal olarak bire bir (1:1), bire çok (1:N) ya da çoka çok (N:M) olabilir. Zorunluluk/seçimlik yönü de çizgi uçlarıyla gösterilir. "Cardinality Symbols of Relationships" (Figure 5-23) slaytındaki dört uç (ekrandan, 00:35:00):

| Çizgi ucu | Anlamı |
|---|---|
| tek dik çizgi (ilk çizginin sol ucu) | Exactly one (mandatory): tam olarak bir, zorunlu |
| daire + kaz ayağı (ilk çizginin sağ ucu) | Zero or more (optional): sıfır ya da çok, seçimlik |
| dik çizgi + kaz ayağı (ikinci çizginin sağ ucu) | One or more (mandatory): bir ya da çok, zorunlu |
| dik çizgi + daire (ikinci çizginin sol ucu) | Zero or one (optional): sıfır ya da bir, seçimlik |

Daire "sıfır olabilir" (seçimlik), dik çizgi "en az bir" (zorunlu), kaz ayağı "çok" anlamı taşır. Örneğin "sıfır ya da bir": hiç vermemiş olabilir, vermişse de bir tane vermiştir.

Hoca, ER diyagramlarının her zaman aynı notasyonla (gösterim şekliyle) çizilmediğini vurgular. Bu slaytlardaki gösterim zorunluluk/seçimliği de gösterecek biçimdedir; başka gösterimler de vardır, örneğin Chen gösterimi daha farklıdır ve ilişki araya bir eşkenar dörtgen yerleştirilerek ifade edilir. Hoca slaytları bitirdikten sonra Chen gösterimini ayrıca çizer (bkz. Bölüm 8).

### 6.3 Atribütleri gösterilmiş ER diyagramı

"Expanded ERD with Attributes Shown" (Figure 5-24) üç varlık içerir (ekrandan, 00:40:00):

| Varlık | Atribütler |
|---|---|
| Customer (Müşteri) | Cust number*, Name, Bill address, Home phone, Office phone |
| Order (Sipariş) | Order ID*, Order date, Amount |
| Order Item (Sipariş kalemi) | Item ID*, Quantity, Price |

Alt notta "*Indicates the identifier or key" yazar: yıldız, tanımlayıcıyı (anahtarı) gösterir. İlişkiler:

- Customer — Order: müşteri tarafında tek dik çizgi, sipariş tarafında daire ve kaz ayağı. Bir müşteri sıfır ya da çok sipariş verir; her sipariş tam bir müşteriye aittir.
- Order — Order Item: sipariş tarafında tek dik çizgi, kalem tarafında dik çizgi ve kaz ayağı. Her siparişte bir ya da çok kalem vardır.

Müşteri, sipariş ve sipariş kalemi ayrı tabloları gösterir. Sipariş kalemi, bir siparişte hangi maldan kaç tane alındığını ve her malın fiyatını ve miktarını tutar. Müşteri tablosundaki yıldızlı müşteri numarası zorunludur: girilen her müşteri kaydında bir müşteri numarası olmalıdır. Bu numara birincil anahtardır (esas anahtar), her müşteriye farklı verilir. Siparişte sipariş numarası, sipariş tarihi ve tutar bulunur; müşteri ile sipariş arasındaki ilişki nedeniyle siparişin hangi müşteri tarafından verildiği de bellidir, yani müşteri numarası siparişte yabancı anahtar (foreign key) olarak bulunur.

Sipariş ile sipariş kalemi arasındaki ilişkide sipariş kalemi tarafı "bir ya da çok"tur, çünkü kayıtlı bir sipariş varsa mutlaka en az bir sipariş kaydı (kalemi) olmalıdır. Müşteri tarafı ise "sıfır ya da çok"tur.

> **Ders sonrası not:** Hoca sipariş kalemini anlatırken bir yerde "sipariş numarası, sipariş tarihi ve toplam miktar" der; slaytta bu atribütler Order (Sipariş) varlığına aittir. Order Item varlığında Item ID, Quantity ve Price vardır (ekrandan, 00:40:00). Hocanın sözlü olarak söylediği "ürün adı, kodu" bilgisi de slaytta görünmez.

Birincil anahtarın iki temel özelliği vardır: boş olamaz ve tekrarlanamaz, yani aynı müşteri numarası başka bir kayıtta bir daha geçmez.

### 6.4 Örnek veriler: müşteriler, siparişler, sipariş kalemleri

"Customers, Orders, and Order Items" (Figure 5-25) slaytı aynı yapıyı örnek kayıtlarla gösterir: John, Mary ve Sarah adlı üç müşteri. John iki sipariş vermiştir; önce şubatta üç kalem, sonra 2 martta üç kalem mal almıştır. Müşterilerden biri üye olmuş ama henüz hiç sipariş vermemiştir. Bu örnek, bir müşterinin sıfır ya da çok siparişi, bir siparişin bir ya da çok kalemi olabildiğini somutlaştırır; sipariş bilgisinde tarih önemlidir. <!-- BELİRSİZ: Figure 5-25 slaytının karesi yok; hangi müşterinin hiç siparişi olmadığı ve tarihler altyazıdan tam çıkmıyor. -->

Hoca, öğrenciler henüz veri tabanı dersi almadığı için bu konuyu yavaş anlattığını, kavramların yerleşmesini ve projelerde kullanılmasını amaçladığını söyler.

## 7. Sınıf diyagramı tekrarı

### 7.1 Genelleştirme/özelleştirme hiyerarşisi

Sınıf diyagramı daha önce görülmüştü. Hoca bu bilgileri ER diyagramıyla karşılaştırmak için tekrar eder. Sınıf diyagramında genelleştirme hiyerarşileri ve bütün-parça (aggregation) yapıları vardır. Motorlu taşıtlar örneğinde ("A Generalization/Specialization Hierarchy for Motor Vehicles", Figure 5-29) motorlu taşıtın altında kamyon, araba ve traktör, arabanın altında da araba tipleri yer alır. Yukarıdan aşağıya bakıldığında özelleştirme, aşağıdan yukarıya bakıldığında genelleştirme görülür. <!-- BELİRSİZ: Figure 5-29 slaytının karesi yok; alt araba tiplerinin adları okunamadı. -->

### 7.2 Bütün-parça (aggregation) ilişkisi

"Aggregation or Whole-Part Relationships" (Figure 5-31) şeklinde (ekrandan, 00:45:00) en üstte Computer sınıfı vardır. Processor, MainMemory, DiskStorage, Keyboard ve Monitor sınıfları Computer'a, Computer tarafında içi boş eşkenar dörtgen uçlu çizgilerle bağlanır. Şekildeki not: "Processor, Main Memory, Keyboard, Disk Storage, and Monitor are parts of a computer" (işlemci, ana bellek, klavye, disk ve monitör bir bilgisayarın parçalarıdır). Hoca, içi dolu ve içi boş eşkenar dörtgenlerin farklı yapıları belirttiğini hatırlatır.

> **Ek bilgi (derste anlatılmadı):** UML'de içi boş eşkenar dörtgen gevşek bütün-parça ilişkisini (aggregation), içi dolu eşkenar dörtgen ise güçlü sahipliği (composition) gösterir. Composition'da parça bütünle birlikte yaratılır ve bütün silinince parça da silinir.

### 7.3 Sınıf sembolü

Sınıf sembolü üç bölmeden oluşur: sınıfın adı, atribütleri ve metotları. Slayttaki ("The Class Symbol for the Class Diagram", Figure 5-32) açıklamalara göre bir sınıfın bütün nesneleri her atribüt için bir değere sahiptir; metotlar ise sınıfın bütün nesnelerinin nasıl yapacağını bildiği işlerdir. Hoca, sınıf diyagramının ER diyagramına oldukça benzediğini söyler: ER diyagramında sınıflar yerine varlıklar, sınıflar arası ilişki yerine varlıklar arası ilişki gösterilir; mesajlar ve işlemler kullanılmaz. Her iki diyagramda da bire bir, bire çok gibi ilişki türleri belirtilir.

### 7.4 Banka hesabı sınıf diyagramı

"Bank Account System Class Diagram" (Figure 5-33) şeklinde (ekrandan, 00:50:00):

| Sınıf | Atribütler | Metotlar |
|---|---|---|
| Customer | name, address, phone | (yok) |
| Account | accountNumber, balance, dateOpened | makeDeposit, makeWithdrawal |
| SavingsAccount | interestRate | calculateInterest |
| CheckingAccount | checkStyle, minimumBalance | (yok) |

Customer ile Account arasındaki çizginin Customer ucunda "1", Account ucunda "0..*" yazar: bir müşterinin hiç hesabı olmayabilir (örneğin eski hesaplarından yalnız müşteri numarası kalmış olabilir) ya da çok hesabı olabilir. Account sınıfı hesap numarasını, hesaptaki güncel bakiyeyi ve hesabın açılış tarihini tutar; hesap üzerinde para yatırma ve para çekme işlemleri yapılır.

SavingsAccount ve CheckingAccount, Account'a içi boş büyük üçgen uçlu bir okla bağlıdır. Bu okun anlamı Örnek Sorular'daki ilk soruda tartışılır: alttaki sınıflardan yukarı bakıldığında genelleştirme, yukarıdan aşağı bakıldığında kalıtımdır. Hesap numarası, bakiye ve açılış tarihi alt sınıflarda yeniden yazılmaz; bu üç özelliğin iki alt sınıfta da bulunması kalıtımdır. Alt sınıflar yalnız kendilerine özgü olanları ekler: vadeli (tasarruf) hesabında faiz oranı ve faiz hesaplama metodu, çek hesabında çek tipi ve asgari bakiye. İkisi de birer hesaptır; ayrıntıdan yukarıya, genel sınıfa doğru gidildiğinde genelleştirme yapılır.

> **Ek bilgi (derste anlatılmadı):** Şekilde Account sınıf adı italik yazılmıştır. UML'de italik sınıf adı soyut (abstract) sınıfı gösterir: doğrudan nesnesi oluşturulmaz, yalnız alt sınıfları üzerinden kullanılır.

### 7.5 Kursa kayıt sınıf diyagramı

Son slayt ("Enrollment Class Diagram with Association Class", Figure 5-34) bir kursa kayıt örneğidir. Bir dersin birden çok grubu (şubesi) olabilir. Öğrenci ile ders grubu arasına bir ilişki sınıfı (kursa kayıt) eklenmiştir: belirli bir ders grubuna kaydolan her öğrenci için not durumu bu ara sınıfta tutulur ve kayıtla ilgili işlem bu sınıf üzerinde yapılır. İki taraftan bakıldığında da çokluk "sıfır ya da çok"tur: bir dersi seçen hiç öğrenci olmayabilir ya da çok öğrenci olabilir; bir öğrenci o dönem hiç ders seçmemiş olabilir ya da çok ders seçmiş olabilir. <!-- BELİRSİZ: Figure 5-34 slaytının karesi yok; sınıfların atribüt ve metot adları okunamadı. -->

## 8. Chen notasyonu ile ER diyagramı

Hoca, çokluya çoklu bir ilişkinin ER diyagramında nasıl gösterildiğini bir çizim tahtasında Chen notasyonuyla adım adım çizer.

### 8.1 Bire çok ilişkide fiil

İlk adımda iki dikdörtgen ve aralarında bir eşkenar dörtgen çizilir (ekrandan, 01:00:00). Eşkenar dörtgen ilişkinin fiilini gösterir. Bire çok bir ilişkide arada yalnız fiil bulunur: "müşteri sipariş verir" ilişkisinde bir müşteri çok sayıda sipariş verebilir; zorunluluk/seçimlik de gösterilirse müşteri tarafı sıfır da olabilir.

### 8.2 Çokluya çoklu ilişki ve ilişki tablosu

Sonra bir tarafa öğrenci, diğer tarafa dersler varlığı yazılır. Öğrenci ile dersler arasındaki ilişki çokluya çokludur: bir öğrenci çok sayıda ders alabilir, bir ders de çok sayıda öğrenci tarafından alınabilir. Bire çok bir ilişki olsaydı arada yalnız iki varlığın hangi fiille ilişkiye girdiğini gösteren bir fiil olurdu. Çokluya çoklu ilişkide ise ilişki bir tablo olmalıdır: arada bir ilişki tablosu bulunur ve bu tabloda notlar tutulur (devam, vize, final notu gibi). Hoca bu ilişki tablosuna "notlar" adını verir ve atribütlerini vize ve final olarak çizer (ekrandan, 01:05:00):

- öğrenci (dikdörtgen) — notlar (eşkenar dörtgen) — dersler (dikdörtgen)
- notlar ilişkisine bağlı elipsler: vize, final

Chen notasyonunda varlıklar dikdörtgen, ilişki fiili eşkenar dörtgenle gösterilir. İlişki çokluya çokluysa eşkenar dörtgen artık yalnız bir fiil değil, aradaki ilişki tablosudur. Bunun bir ilişki tablosu olduğu, eşkenar dörtgende yalnız bir ad değil, ona bağlı atribütler bulunmasından anlaşılır.

### 8.3 Varlıkların atribütleri ve anahtarlar

Son adımda varlıkların atribütleri de elipslerle eklenir. Tamamlanmış diyagram (ekrandan, 01:15:00; tahtanın üstünde "CHEN" başlığı vardır):

| Öğe | Şekil | Bağlı elipsler |
|---|---|---|
| öğrenci | dikdörtgen | NO (altı çizili), ADSOY, BÖLÜM (üstü çizili) |
| notlar | eşkenar dörtgen | vize, final |
| dersler | dikdörtgen | DKOD (altı çizili), DAD, BÖLÜM (üstü çizili) |

Bağlantılar: öğrenci — notlar — dersler.

Öğrenci varlığının birincil anahtarı numaradır ve altı çizili yazılır. Hoca, önceki kaz ayağı gösteriminde aynı şeyin yıldızla belirtildiğini hatırlatır. Dersler varlığında mutlaka bir ders kodu (DKOD, birincil anahtar) ve ders adı (DAD) bulunur; ayrıca ders başka bölümlere de verilse bile kayıtlı olduğu bir bölüm vardır.

Hem öğrencideki hem derslerdeki "bölüm" atribütü üstü çizili gösterilir. Hoca bunu şöyle açıklar: ayrı bir Bölüm varlığı vardır (bölüm kodu, bölüm adı, bölümün telefon numarası, bölüm başkanı gibi bilgilerle). Öğrenci ve ders tablolarındaki bölüm, bu varlığın anahtarıdır, yani yabancı anahtardır; başka bir varlıkla bağlantı sağlar.

> **Ek bilgi (derste anlatılmadı):** Klasik Chen notasyonunda yabancı anahtarlar genelde atribüt olarak çizilmez; varlıklar arasındaki bağ ilişki (eşkenar dörtgen) ile gösterilir ve yabancı anahtar tabloya dönüştürme aşamasında ortaya çıkar. Yabancı anahtarı üstü çizili göstermek bu derste kullanılan bir işarettir; başka kaynaklarda farklı işaretler görülebilir.

Notlar ilişki tablosu yalnız vize ve final alanlarından oluşmaz. Hangi numaralı öğrencinin hangi kodlu dersten aldığı vize ve final notu tutulduğu için tabloda öğrenci numarası ve ders kodu da yabancı anahtar olarak bulunur. Bu alanlar zaten öğrenci ve dersler arasındaki bağlantıyla gösterildiği için ayrıca elips olarak çizilmemiştir.

Hoca, Chen gösteriminin daha çok ilk öğrenme ve eğitim durumlarında kullanıldığını, pratikte pek kullanılmayabileceğini söyler. Ekranda paylaşılan slaytlardaki gösterimde ilişki tek çizgiyle gösterilmiş, ilişki tablosu da varlık tablosu da dikdörtgenle çizilmişti. Chen'de ise atribütler vurgulanmak için elipslerle gösterilir.

Primary key, foreign key, atribüt, varlık (entity), ilişki (relationship) ve ilişki tablosu (relation table) bu çizimde görülen kavramlardır.

**Soru:** Proje diyagramları (ER diyagramı) Chen modeliyle mi yapılmalı?
**Cevap:** Hayır; slaytlarda gösterilen diğer gösterimle de yapılabilir.

## 9. Farklı ER gösterimleri ve özet

Hoca slayttaki basit ERD'ye dönerek farklı gösterim seçeneklerini sayar (ekrandan, 01:20:00). Müşteri ile sipariş arasındaki ilişkide zorunluluk/seçimlik değerleri gösterilmeyebilir; çizginin bir tarafına 1, diğer tarafına N yazılarak bire N ilişki belirtilebilir. Çoka çok ilişki N ve M ile işaretlenebilir. Ya da çizginin üzerine "müşteri verir sipariş" gibi ilişkinin fiil adı yazılabilir. Veri tabanı yönetim sistemleri dersinde de farklı gösterimler görülecektir.

İki varlığın kayıtları arasındaki ilişki tipi sayısal olarak bire bir, bire N ya da N'ye M olur. İlişki çokluya çokluysa, bunu bire N ilişkilere indirgemek için araya bir ilişki tablosu yerleştirilmelidir.

> **Hocanın vurgusu:** Çokluya çoklu ilişkiyi bire N'e indirgemek için araya bir ilişki tablosu konmalıdır; bu akılda tutulmalıdır. Veri tabanı denince ilk akla gelmesi gereken birincil anahtar ve yabancı anahtardır ve bunlar uygulamalarda doğru yerleştirilmelidir.

Hoca, bu derste yalnız pratik bilgiler verdiğini, ilişkisel veri tabanlarının (ilişkisel modelin) asıl kurallarının, 12 kuralının, veri tabanı dersinde ayrıntılı görüleceğini belirtir.

> **Ek bilgi (derste anlatılmadı):** Hocanın andığı kurallar büyük olasılıkla E. F. Codd'un ilişkisel veri tabanı yönetim sistemleri için önerdiği kurallardır. Bunlar "12 kural" diye bilinir, ama 0'dan 12'ye numaralandıkları için aslında 13 maddedir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:49:22; ekrandan, 00:50:00): Banka hesabı sınıf diyagramında SavingsAccount ve CheckingAccount sınıflarını Account sınıfına bağlayan büyük (içi boş üçgen uçlu) ok neyi anlatır?

> **Çözüm:** Bir öğrenci "kalıtımı (inheritance) göstermiyor mu?" diye cevap verir. Hoca kalıtımı gösterdiğini, ama aşağıdan yukarı bakıldığı için buna genelleştirme dendiğini söyler. Yukarıdan aşağı bakıldığında Account'un özellikleri (accountNumber, balance, dateOpened) alt sınıflara aktarılır (kalıtım); alttaki iki özel hesap tipinden yukarı bakıldığında ikisi de bir "hesap" olarak genelleştirilir.

**Soru 2** (derste sözlü, 01:01:03): Öğrenci ile dersler varlıkları arasındaki ilişki bire çoklu mudur, çokluya çoklu mu?

> **Çözüm:** Çokluya çoklu. Bir öğrenci çok sayıda ders alabilir, bir ders de çok sayıda öğrenci tarafından alınabilir. Bu yüzden araya, vize ve final notlarını ve iki varlığın anahtarlarını (öğrenci numarası, ders kodu) içeren "notlar" ilişki tablosu konur.

**Soru 3** (derste sözlü, 01:10:22): Birincil anahtarın (primary key) özelliği nedir?

> **Çözüm:** Bir öğrenci "her varlıkta olması gerekir" der. Hoca tamamlar: her varlıkta mutlaka bir anahtar (numara) olmalı; bu değer her kayıtta farklı olmalı, yani tekrarlanmamalı ve boş olmamalıdır.

**Soru 4** (derste sözlü, 00:39:29; ekrandan, 00:40:00): Müşteri, Sipariş ve Sipariş kalemi ER diyagramındaki ilişkileri okuyunuz.

> **Çözüm:** Bir müşteri sıfır ya da çok sipariş verebilir (müşteri kayıtlı olup hiç sipariş vermemiş olabilir); her sipariş tam olarak bir müşteriye aittir. Her siparişte bir ya da çok sipariş kalemi vardır; kayıtlı bir siparişin en az bir kalemi olmalıdır. Her kalem tek bir siparişe aittir.

## Dersin Toparlaması

Ders, ayrıntılı tasarımın çıktı, girdi ve ara birim tasarımı başlıklarını kısaca tekrar ettikten sonra veri saklama ortamı (veri tabanı) tasarımına odaklandı. Veri tabanı tasarımının hedefleri (kullanılabilirlik, doğruluk ve bütünlük, etkin güncelleme ve geri çağırma) ortaya konduktan sonra varlık, atribüt ve ilişki kavramları tanımlandı; ilişkilerin kardinalitesi (1:1, 1:N, N:M) ve zorunluluk/seçimlik yönü kaz ayağı gösterimiyle müşteri, sipariş ve sipariş kalemi örneği üzerinde okundu. Birincil anahtarın boş olmaması ve tekrarlanmaması, yabancı anahtarın varlıklar arası bağı sağlaması vurgulandı. Veri varlıklarının işlemlerden ayrı olduğu, nesnelerin ise veriyle metotları sarmaladığı gösterildi; sınıf diyagramındaki genelleştirme, kalıtım, bütün-parça ilişkisi ve ilişki sınıfı ER diyagramıyla karşılaştırıldı.

Son bölümde Chen notasyonu çizilerek, çokluya çoklu öğrenci-ders ilişkisinin araya bir ilişki tablosu (notlar) konarak nasıl çözüldüğü ve bu tablonun iki varlığın anahtarlarını yabancı anahtar olarak taşıdığı gösterildi. ER diyagramının farklı gösterimleri olduğu ve projelerde bunlardan herhangi birinin kullanılabileceği belirtildi. İlişkisel modelin kuralları ayrıntılı olarak veri tabanı dersinde görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
