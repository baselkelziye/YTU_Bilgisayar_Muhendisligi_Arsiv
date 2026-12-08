# Ders 2 Genişletilmiş Notu: VTYS Mimarisi, Veri Modelleri ve Varlık-Bağıntı Modeline Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. VTYS Nedir ve Neden Karmaşıktır?
- 2. Genel VT/VTYS Yapısı: Dört Dosya Tipi
- 3. Bazı Terimler: Uygulama Programı, Sorgu, Transaction
- 4. Veri Modeli ve Genel Veri Tabanı Tasarımı
- 5. Veri Modellerinin Kategorileri
- 6. Şema ve Durum: Üniversite Öğrenci-Ders Sistemi
- 7. Küçük Dünya: Varlıklar ve Bağıntılar
- 8. Bu Küçük Dünyada Neler Sorgulanabilir?
- 9. Güncellemeler, DDL ve DML
- 10. Veri Modellerinin Tarihçesi
- 11. Veri Tabanı Kullanıcıları
- 12. VTYS Dilleri ve Programlama Ortamları
- 13. Sistem Araçları (Utilities)
- 14. Niye VTYS? Dosya İşleme Niye Yetersiz?
- 15. VTYS'nin Avantajları ve Kullanılmadığı Durumlar
- 16. Basitleştirilmiş VT Ortamı ve Sorgunun İşlenmesi
- 17. Üç Şema Mimarisi ve Veri Bağımsızlığı
- 18. Merkezi ve İstemci-Sunucu Mimariler
- 19. VTYS'lerin Sınıflandırılması
- 20. Varlık-Bağıntı Modeline Giriş: Tasarım Süreci
- 21. ER Modelinin Temel Kavramları
- 22. ER Gösterimi: Nitelik Türleri ve Bağıntılar
- Örnek Sorular

## 1. VTYS Nedir ve Neden Karmaşıktır?

Ders, önceki haftanın giriş konularından devam etti. Hoca bu giriş konularının (yaklaşık kırk sayfa) ilk okumada biraz soyut ve "havada" kalacağını söyledi. Kavramsal tasarım ve ilişkisel model öğrenildikten sonra bu konulara geri dönüp bakmak gerekir. Hoca dönem sonunda bu konunun üzerinden bir kez daha geçmeyi de önerdi.

Veri tabanı yönetim sistemi (VTYS), veri tabanı sistemiyle ilgili her türlü işletimsel gereksinimi karşılamak için kullanılan **sistem seviyesinde, karmaşık ve merkezi** bir yazılımdır (ekrandan, 00:10:00). Slayttaki tanıma göre VTYS şu olanakları sağlar:

- VT'nin tanımlanması, gerçeklenmesi (oluşturulması), kullanımı ve paylaşımı
- Kontrollü veri tekrarı
- Sorgu işlemede verimli erişim yöntemleri
- Çok kullanıcılı hizmet, veri kurtarma ve yedekleme
- Farklı kullanıcı arayüzleri
- Üst seviyeli, karmaşık iş kısıtlamalarının tanımlanması, gerçeklenmesi ve sağlanması
- Güvenlik tanımlamaları ve bunların denetimi

Aynı slayta göre ne işletim sistemi ne de uygulama programları veri tabanına doğrudan erişebilir; erişim yalnız VTYS üzerinden olur.

Hoca VTYS'yi bir **servis sağlayıcı** olarak tanımladı: çok sayıda kullanıcıya eşzamanlı olarak ve güvenli bir ortamda hizmet verir. İstenen iş özünde basittir: veriyi saklamak ve ona hızlı erişmek. Bu işi zorlaştıran üç etken vardır:

- Aynı işi çok sayıda kişi aynı anda yapar.
- Veri, bilgisayar sisteminin arıza yapma olasılığı en yüksek parçası olan **diskte** saklanır. Disk mekanik bir cihazdır, döner ve ısınır. Hoca, güvenilirliği en düşük yerde binlerce insanın verisinin tutulduğunu vurguladı.
- Bütün işlemler veriyi diskten ana belleğe getirerek yapılır. Okuma ya da değiştirme bellekte olur, sonra değişiklik diske geri yazılır. Bu sırada veri iki kopya halinde bulunur ve tutarsız bir durum ortaya çıkabilir.

Hocaya göre sistemi tek başına kullanan biri için bile karmaşıklığın en önemli kaynağı disk ile ana bellek arasındaki bu gidiş gelişti. Bütün bunların denetimi sistem seviyesinde yazılım gerektirir. Bu yüzden endüstride kullanılan VTYS'ler düşük seviyeli, sistem programlama dilleriyle (en yaygın olarak C ile) yazılmıştır. Java ya da Python ile yazılmış VTYS'ler prototip olarak olabilir, ama endüstriyel ölçekte yoktur. Hoca işletim sistemlerinin, hatta Java'nın kendisinin de bu tür dillerle yazıldığını hatırlattı.

Dersin konusu sistem tasarımı ya da dağıtık veri tabanları değildir. Hoca bunların ileri çalışmalar için güzel hedefler olduğunu söyledi. Günümüzde NoSQL dağıtık veri tabanları ve MapReduce gibi veri işleme platformları ilgi çekiyor, ama bunlarda da çekirdek terk edilmiş değildir; esasların yaklaşık %70-80'i aynı kalır.

## 2. Genel VT/VTYS Yapısı: Dört Dosya Tipi

Slayttaki şekilde (ekrandan, 00:15:00) kullanıcılar VTYS'ye erişir, VTYS de altındaki dört tip dosyayı yönetir: veri sözlüğü, log dosyaları, indeks dosyaları ve veri dosyaları. Slayttaki tanımlar şöyledir: veri sözlüğü veri tabanı tanımlarının (metadata) saklandığı dosyalardır; indeks dosyaları fiziksel erişim dosyalarıdır; log dosyaları verinin doğruluğu ve kurtarılması amaçlı dosyalardır.

**Veri dosyaları.** Veri, VT sistemine özgü bir biçimde saklanır. Hoca bunu ileride "program-veri bağımsızlığı" (program-data independence) adıyla göreceğimizi söyledi. Veri sıkıştırılarak, belli bir düzende tutulur; açılıp okunabilen bir ASCII dosyası değildir.

**İndeks dosyaları.** İndeks duyulunca akla **hız** gelmelidir. İndeksler veri dosyalarına hızlı erişim sağlayan veri yapılarıdır ve kapladıkları alan veri dosyalarına göre çok küçüktür (hoca belki %1 ya da daha azını umduğunu söyledi). İçlerinde veri tekrarı (replication) vardır, yani verinin kopyalarını tutarlar, ama yalnız özetini, çekirdeğini. Hoca burada bir benzetme yaptı: ağacın bütün programı nasıl çekirdeğinde yazılıysa, veri dosyalarının çekirdeği de indeks dosyalarıdır; arama bu çekirdekten yola çıkarak çok hızlı yapılır.

Hoca indeks ve log dosyalarının "olmazsa olmaz" olduğunu, bunlar olmadan veri tabanı olamayacağını söyledi. Veri sözlüğü ise NoSQL veri tabanlarında olmasa da olur, hatta olmaması daha iyi olabilir. NoSQL veri tabanları şemasız, daha esnek bir ortamdır ve bazı noktalarda bu yüzden avantajlıdır.

**Log dosyaları.** Log denince akla önce **kurtarma** gelmelidir: verinin doğru saklanması, doğru erişilmesi ve gerektiğinde kurtarılması (data integrity). İkinci sırada güvenlik gelir: kimin hangi veriye eriştiği ve bazı anormallikler log dosyalarından tespit edilebilir.

> **Hocanın vurgusu:** Log dosyaları denince ilk sırada kurtarma ve verinin doğruluğu akla gelmelidir. Hoca, eski ders notlarında birkaç yıl boyunca ilk sıraya güvenliği yazdığını ve bunun yanlış olduğunu söyledi.

**Veri sözlüğü.** Bütün dosyaların, özellikle veri dosyalarının şema bilgilerini; dosyaların büyüklüğünü (kaç sayfadan oluştuğunu) ve niteliklerin değer dağılımları gibi istatistik bilgileri tutar. Bu istatistikler performansla ilgilidir: bir sorgunun çalıştırılması için veri dosyalarının belli bir düzende, belli bir sırayla açılması önceden planlanmalıdır. Planlama ve optimizasyon sistemin en karmaşık modülüdür ve ihtiyaç duyduğu istatistikler veri sözlüğündedir. Veri sözlüğüne data dictionary, metadata ya da üst veri de denir.

## 3. Bazı Terimler: Uygulama Programı, Sorgu, Transaction

**Uygulama programı**, veri tabanına dışarıdan erişen bir programdır. C++, Java, Python gibi genel amaçlı bir dilde yazılabileceği gibi daha düşük seviyede bir konsoldan ya da VTYS'nin kendi sağladığı ortamda da (stored procedure'lar, ör. PL/SQL) yazılabilir.

**Sorgu**, veri tabanından verinin alınmasıdır (retrieve). Hoca burada "taşıma" (move) değil "kopyalama" (copy) yapıldığını vurguladı: veri okunurken silinmez. Veri ana belleğe getirilir, orada okunur ya da değiştirilir, gerekiyorsa sonra diske yazılır.

**Transaction**, bildiğimiz bir programdır, ancak birden çok veri tabanı eylemi (sorgu ya da güncelleme) içeren program parçalarına bu ad verilir. Transaction'lar **ACID** kriterlerini sağlamalıdır: atomiklik (atomicity), tutarlılık (consistency), izolasyon (isolation) ve dayanıklılık (durability). Hoca bunların sistem gerçekleme konusu olduğunu ve başka bir derste ayrıntılı anlatıldığını söyledi.

## 4. Veri Modeli ve Genel Veri Tabanı Tasarımı

Veri modeli bu dersin asıl konusudur. Tasarlanacak "küçük dünya" bir şekilde makineye tanıtılmalıdır. Bunun aşamaları vardır. Önce tasarım kağıt üzerinde yapılır ve küçük dünya kısıtlanır, çünkü makine sınırlı kaynaklardan oluşur ve küçük dünyanın hepsi makineye taşınamaz. Sonra kağıttaki model makineye, ilişkisel model tabloları biçiminde aktarılır. Disk düzeyinde bakılırsa bu tablolar, VTYS'nin kendine özgü biçimde sakladığı dosyalardır.

Slayttaki tanım (ekrandan, 00:20:00) şöyledir: veri modeli, gerçek dünya verilerini kavramsal ve mantıksal seviyede düzenlemek için kullanılan *yapı ve kavramlar bütünü* olarak tanımlanır; bu sayede veriler arası ilişkiler ve veri tabanının uyacağı kısıtlamalar tanımlanabilir. Aynı slaytta kavramsal modeller "E-R modeli, (E)ER, UML", mantıksal modeller ise "ilişkisel model (RM), Object Model, Object-relational model, XML" olarak sıralanır.

Kavramsal tasarım için elimizdeki modeller ER ve UML'dir. UML (Unified Modeling Language), yazılım mühendisliğindeki modellemeyi ve veri tabanı modellemesini tek bir çatı altında toplamayı hedefler. Hocaya göre klasik veri tabanı kitaplarında ER'den vazgeçilmemiştir: ER ile bir veri tabanı kağıda çok iyi aktarılabilir. UML ile de yapılabilir, ama köklü (legacy) bir yöntemi bir anda değiştirmek kolay değildir ve buna tam bir ihtiyaç da yoktur. Derste sunumlarda ER kullanılır, UML gösterimi de verilir; ödev ve sınavlarda ise ER gösterimi esas alınır. ER'nin de kendi içinde farklı gösterimleri vardır (ör. Chen diyagramı); ders içinde dersin gösterimine bağlı kalınmalıdır.

Mantıksal tasarım aşamasında ilişkisel model tabloları kullanılır. Nesne modeli, nesne-ilişkisel model, XML ve son on yılda çeşitlenen NoSQL modelleri (doküman, anahtar-değer, çizge modelleri) de bu aşamada seçilebilecek modellerdir. Hepsinin amacı aynıdır: küçük dünyanın nasıl modelleneceği.

Genel veri tabanı tasarımının adımları slayta göre şunlardır (ekrandan, 00:20:00):

- Kavramsal tasarım
- Mantıksal düzenleme, varlık ve bağıntıların belirlenmesi
- Veri tipleri, değer aralığı, uzunluk belirlenmesi
- Veri bütünlüğü kısıtlamalarının belirlenmesi
- Fiziksel tasarım tercihleri
- Kullanıcıların belirlenmesi ve güvenlik ayarları

Bu süreç geri beslemelidir. Ancak kavramsal tasarım ve mantıksal düzenleme işin başı olduğundan, örneğin üç yıl sonra bunları değiştirmek çok zordur. Fiziksel tasarım tercihlerinde (bazen şu indeksi, bazen bu indeksi kullanmak gibi) geri besleme çok daha kolaydır.

> **Hocanın vurgusu:** İlk adım, yani ER diyagramları ve mantıksal düzenleme, mümkün olduğunca sağlam atılmalıdır ki sistem ileride başarılı olsun.

Kullanıcıların belirlenmesi ve güvenlik ayarları ise sistemin son kullanıcıya hizmete sunulmasıyla ilgili adımdır.

## 5. Veri Modellerinin Kategorileri

Slayttaki sınıflandırma (ekrandan, 00:25:00) üç kategoridir:

- **Kavramsal (high-level, semantic) veri modelleri (kavramsal modelleme):** Birçok kullanıcının veriyi algılama biçimine yakın kavramlar sağlar. Bunlara varlık tabanlı (entity-based) ya da nesne tabanlı (object-based) modeller de denir.
- **Uygulama (representational) veri modelleri (mantıksal modelleme):** Birçok ticari VTYS gerçeklemesinde kullanılır; örneğin ilişkisel veri modeli. Hoca bunu, modelin bilgisayarda nasıl temsil edileceği (represent) diye açıkladı.
- **Fiziksel (low-level, internal) veri modelleri (fiziksel modelleme):** Verinin bilgisayarda nasıl saklandığının ayrıntılarını tanımlar. Bunlar genellikle VTYS tasarım ve yönetim kılavuzlarında, sisteme özgü biçimde belirtilir.

Ders ilk iki katmanı kapsar, üçüncüyü kapsamaz. Hoca üçüncü katmanın sistemin ince ayarı olduğunu ve oldukça karmaşık olduğunu anlattı. Önceki dersteki örneğe göre büyük bir e-ticaret şirketinde temsili olarak 100 kadar veri tabanı yöneticisi çalışır. Bunun nedeni, iş yükünün ve kullanım karakteristiklerinin günlük ya da haftalık olarak, hatta anlık olarak değişebilmesidir. Sistemin donanım ve yazılım kaynakları buna göre ayarlanmalıdır: tampon (ana bellek) miktarından arka plandaki kurtarma protokollerine kadar. Bunun bir kısmını sistem otomatik yapar, ama bir yere kadar insan müdahalesi de gerekir. Bu yüzden sistem kurulup hizmete girdikten yıllar sonra da bakım, sürüp giden bir süreçtir.

## 6. Şema ve Durum: Üniversite Öğrenci-Ders Sistemi

Bir veri tabanının hangi tablolardan oluştuğu, bu tabloların adları ve içlerindeki nitelikler o veri tabanının tanımını (description) oluşturur. Bu tanım bir **şema** ile ifade edilir. Şemada veri tabanının yapısı (hangi tablolar), veri tipleri ve kısıtlamalar, tanımlanan fonksiyonlar, sekanslar ve trigger'lar bulunur. Laboratuvarda da bir şema altında kendi küçük dünyamızı tanımlayacağız.

Şema, bir **şema diyagramı** ile görsel olarak da gösterilebilir. Derste ilişkisel model şemaları şu gösterimle yazılacak: tablonun adı, parantez içinde nitelikleri; birincil anahtarın altı çizilir. Hoca yabancı anahtarın da ayrıca işaretleneceğini söyledi. Bu standart gösterim, veri tabanının en önemli özelliklerini kağıda ya da başka bir kullanıcıya aktarmayı sağlar. Şemanın her bir parçasına (bir tabloya ya da şema içindeki bir nesneye) şema yapısı (schema construct) denir.

**Veri tabanı durumu** (database state) ise belirli bir anda veri tabanında saklanan gerçek veridir (actual data stored in a database at a particular moment in time). Buna database instance, snapshot ya da occurrence da denir. Durum, tablolardaki kayıtların o anki halini en ayrıntısına kadar ifade eder.

Slayttaki Üniversite Öğrenci-Ders Sistemi örneğinde şema şöyledir (ekrandan, 00:30:00):

```text
STUDENT(Name, Student_number, Class, Major)
COURSE(Course_name, Course_number, Credit_hours, Department)
PREREQUISITE(Course_number, Prerequisite_number)
SECTION(Section_identifier, Course_number, Semester, Year, Instructor)
GRADE_REPORT(Student_number, Section_identifier, Grade)
```

Aynı slaytın sağ tarafında bu şemanın bir durumu verilmiştir (STUDENT tablosunun durumu slaytta yer almıyor). Tablolar ekrandan aktarılmıştır (ekrandan, 00:30:00):

COURSE:

| Course_name | Course_number | Credit_hours | Department |
|---|---|---|---|
| Intro to Computer Science | CS1310 | 4 | CS |
| Data Structures | CS3320 | 4 | CS |
| Discrete Mathematics | MATH2410 | 3 | MATH |
| Database | CS3380 | 3 | CS |

SECTION:

| Section_identifier | Course_number | Semester | Year | Instructor |
|---|---|---|---|---|
| 85 | MATH2410 | Fall | 04 | King |
| 92 | CS1310 | Fall | 04 | Anderson |
| 102 | CS3320 | Spring | 05 | Knuth |
| 112 | MATH2410 | Fall | 05 | Chang |
| 119 | CS1310 | Fall | 05 | Anderson |
| 135 | CS3380 | Fall | 05 | Stone |

GRADE_REPORT:

| Student_number | Section_identifier | Grade |
|---|---|---|
| 17 | 112 | B |
| 17 | 119 | C |
| 8 | 85 | A |
| 8 | 92 | A |
| 8 | 102 | B |
| 8 | 135 | A |

PREREQUISITE:

| Course_number | Prerequisite_number |
|---|---|
| CS3380 | CS3320 |
| CS3380 | MATH2410 |
| CS3320 | CS1310 |

Hoca önce bu sistemin ne olduğunu tartıştı: bir "öğrenci kayıt" sistemi değil, bir öğrenci-ders (ders takip) sistemidir. Öğrencinin hangi bölüme kayıt olduğu tutulsaydı ayrıca bir bölüm tablosu gerekirdi. Sistemde öğrencilerin ve derslerin bilgileri vardır; dersler şubelerde (section) açılır, derslerin ön koşulları vardır ve notlandırma tutulur.

SECTION tablosunu okurken hoca şunu gösterdi: 85 numaralı şube MATH2410 dersinin şubesidir, 2004 güzünde açılmıştır ve hocası King'dir. Hoca hakkında başka bir bilgi yoktur, ayrı bir hoca tablosu da yoktur; demek ki bu tasarımda hocanın ayrıntılı bilgileri gerekli görülmemiştir. Dersin bilgileri ise ayrıntılı olarak ayrı bir tabloda (COURSE) tutulmuştur. Bu manzara tasarımın sonucudur.

Tasarımın verimlilik, hız ve doğruluk ölçütleri vardır. Doğruluğun ayrı bir teorisi vardır: **normalizasyon**. Hoca normalizasyon teorisinin veri bütünlüğüne baktığını ve çok güzel bir teori olduğunu söyledi, ancak fazla teorik hale geldiği için son birkaç yıldır dersten çıkarıldığını, dersin daha pratik tutularak yalnız tasarımın yapıldığını belirtti. Yine de idealist öğrencilerin bunu mutlaka bilmesi gerektiğini ekledi.

Bu küçük dünyada arka planda pek çok iş döner. Örneğin bir öğrencinin bir derse kaydolabilmesi için o dersin ön koşullarını almış ve geçmiş olması gerekir; bu şartı arka planda bir fonksiyon sağlıyor olabilir. Hem verinin saklanması ve erişilmesi hem de kısıtlamaların sağlanması için arka planda sorgular ve fonksiyonlar çalışır; küçük dünya bunlarla yürür.

## 7. Küçük Dünya: Varlıklar ve Bağıntılar

Kavramsal modelde bu mini dünya bir üniversite ortamının küçük bir parçasıdır. İçindeki **varlıklar** küçük dünyayı oluşturan öznelerdir: öğrenciler, dersler, bölümler, hocalar. Bu özneler arasında bazı **fiiller** (eylemler) vardır ve bunlar bağıntılar olur:

- "Öğrenciler dersleri alır." İki özne arasına bir eylem konmuştur: dersi alma. Bu bir bağıntıdır.
- "Dersler bölümlerde açılır." Dersler ile bölümler arasında bir bağıntı vardır.
- "Öğrenci bu dersi bu hocadan aldı." Bu sefer bağıntıda üç varlık geçer.

Demek ki bağıntılar yalnız iki varlık arasında olmak zorunda değildir ve karmaşıklaşabilir. Hocaya göre varlık-bağıntı modeli genelde zevkli ve nettir: işin yaklaşık %80'i açıktır, %10-20'lik kısmı ise kritiktir. Her şey deterministik değildir; tasarım farklı biçimlerde yapılabilir ve bazı ince noktalarla daha başarılı bir tasarım yapılabilir. Bu da veri tabanının ilerideki performansını, yani küçük dünyanın makineye aktarılmasının başarısını mutlaka etkiler.

Gereksinimlerin toplanması ve analizi, yazılım mühendisliğiyle eşzamanlı yürüyen ayrı bir çalışma konusudur ve hakkında ayrı kitaplar vardır.

## 8. Bu Küçük Dünyada Neler Sorgulanabilir?

Hoca, önceki derste söylediği bir noktaya döndü: her şey sorgulansın diye kaydedilir. Bu yüzden küçük dünyada **neyin tutulduğunu** iyi anlamak ve **neyin sorgulanabileceğini** buna göre düşünmek gerekir.

Slayttaki örnek sorgular şunlardır (ekrandan, 00:45:00):

- Retrieve the transcript (bir öğrencinin not dökümü)
- List the names of students who took the section of the 'Database' course offered in fall 2008 and their grades in that section
- List the prerequisites of the 'Database' course

Hoca örneğin bir öğrencinin belirli bir dönemdeki ortalamasının bu veriden sorgulanabileceğini söyledi. Buna karşılık "bu öğrenci kaç bölümden ders aldı?" sorusu için hoca "bölüm bilgisi yok, sorgulanamaz" dedi ve bunu, bir küçük dünyada yalnız tutulan bilgilerin sorgulanabileceğine örnek gösterdi.

> **Ders sonrası not:** Hoca bu sorunun sorgulanamayacağını söyledi; ancak slayttaki COURSE tablosunda `Department` niteliği vardır. Bir öğrencinin aldığı şubeler SECTION üzerinden derslere, dersler de COURSE üzerinden bölümlere bağlanarak sayılabilir (örnek durumda 8 ve 17 numaralı öğrencilerin ikisi de CS ve MATH olmak üzere 2 bölümden ders almıştır; sqlite ile denendi). Öğrencinin kayıtlı olduğu bölüm ise STUDENT tablosundaki `Major` niteliğidir.

Daha zor bir sorgu olarak hoca şunu önerdi: "Bir dersin ön koşulunu C'den düşük notla alıp o dersi A ile geçen öğrenci sayısı nedir?" Bu sorunun amacı ön koşulun gerçekten etkili olup olmadığını anlamaktır: ön koşulu kötü geçip asıl dersi A ile geçenler çoksa, ön koşul çok önemli değildir yorumu yapılabilir. Arka planda bu öğrenciler sayılır (count).

Hoca bu tür sorguları şöyle sınıflandırdı:

- Tek tablo üzerinde işlem gerektiren, görece basit sorgular.
- Birden çok tablo üzerinde işlem gerektiren, yani birleştirme (join) içeren sorgular. Birleşen tablolar farklı olabileceği gibi aynı tablo da olabilir (öz-yinelemeli, recursive birleştirme).
- Küme fonksiyonları içeren sorgular (ör. "kaç öğrenci").
- Gruplama sorguları. Örneğin "her dersin kaç şubesi var?" sorusu SECTION tablosunda derse göre gruplayıp her grubu sayarak cevaplanır.

> **Hocanın vurgusu:** Sorgu cümlesindeki kelimelerden sorgunun tipini hissetmek gerekir. "Her dersin kaç şubesi var?" bir gruplama sorgusudur; birden fazla tablo işin içindeyse büyük olasılıkla join gerekir. Dersin amacı bu orta seviyedeki sorgulama mantığını ve SQL ile yazabilme becerisini kazandırmaktır.

Ardından hoca öğrencilerden sorgu önermelerini istedi (önerilen sorgular "Örnek Sorular" bölümünde). Dört tabloyu içeren bir sorgu için hoca şunu söyledi: mantıksal düşünme açısından çok zor değildir, ama SQL yazarken dört tablonun join'i kurgulanacak (yabancı anahtar ve birincil anahtar eşlemeleriyle), nitelikler doğru seçilecek, şartlar (yüklemler) SQL cümlesine eklenecek ve sonucun gerçekten istenen şeyi sağlayıp sağlamadığı kontrol edilecektir.

## 9. Güncellemeler, DDL ve DML

Veri tabanı **kalıcı** (sürekli bir ortamda, diskte saklanan) ama **statik olmayan** bir yapıdır: kullanıcı veriyi güncelleyebilir. Sistemin kendisi de istatistikler gibi kendi bilgilerini güncelleyebilir; arka planda bir trigger varsa o da otomatik değişiklik yapabilir.

Slayttaki güncelleme örnekleri şunlardır (ekrandan, 00:45:00):

- Change the class of 'Smith' to sophomore
- Create a new section for the 'Database' course for this semester
- Enter a grade of 'A' for 'Smith' in the 'Database' section of last semester

Hoca son maddeyi bir UPDATE komutu örneği, yeni şube açmayı ise bir INSERT örneği olarak açıkladı: yeni bir tablo tanımlanmıyor, tabloya yeni bir kayıt ekleniyor.

Şema, yani tasarım da değiştirilebilir, çünkü süreç geri beslemelidir. Örneğin yıllar sonra küçük dünyada lisansüstü programlar açılırsa bütün öğrencileri tek tabloda tutmak uygun olmayabilir ve öğrenci tablosu lisans ve yüksek lisans öğrencileri olarak ikiye bölünebilir. Bu bir şema değişikliğidir.

Buna göre veri tabanında iki tür ifade vardır ve SQL ikisini de sağlar:

- **Veri tanımlama (Data Definition Language, DDL):** create table, drop table, create schema gibi tablo ve şema oluşturma/değiştirme komutları.
- **Veri işleme (Data Manipulation Language, DML):** insert, update, delete ve select-from-where ile veri çekme (retrieve) sorguları.

## 10. Veri Modellerinin Tarihçesi

Hoca bu slaytı bir gün önce güncellediğini söyledi. Slayttaki bilgiler şöyledir (ekrandan, 00:50:00):

- Ağ modeli (Network Model) ve hiyerarşik model (Hierarchical Model): 1970'ler öncesinin daha ilkel modelleri.
- İlişkisel model (Relational Model): kayıtlar topluluğu (collection of records). 1970'te E.F. Codd (IBM) tarafından önerildi; ilk ticari sistem 1981-82'de çıktı. Ticari ürünler: DB2, ORACLE, MS SQL Server, SYBASE, INFORMIX. Açık kaynak gerçeklemeler: MySQL, PostgreSQL. SQL standartları: SQL-89 (SQL1), SQL-92 (SQL2), SQL-99, SQL3, SQL2006, SQL2008.
- Nesne yönelimli (OO) ve nesne-ilişkisel (OR) modeller: karmaşık, çok boyutlu verileri (CAD, dokümanlar, zamansal veri) destekler. OO, VTYS işlevlerini programlama dili ortamına eklemeye çalışır (ODM, OQL). OR, ilişkisel VTYS'yi genişletmeye çalışır; ilk adım SQL:1999'dur. Yeni kavramlar: kullanıcı tanımlı veri tipleri, kalıtım, nesne kimliği (obj-id).
- Hiyerarşik modeller (yeni nesil): XML, alt kayıtları olan kayıtlar topluluğu; bir değerler ağacı gibi.
- NoSQL veri tabanları: ilişkisel olmayan; doküman tabanlı, anahtar-değer çiftleri ya da çizge tabanlı olabilir.

İlişkisel model 1970'lerden bu yana yaklaşık 50 yıldır kullanılır ve bilgisayar dünyasının en köklü, en sağlam standartlarından biridir. Bu sürede programlama dillerinde ve donanımda birçok model gelip geçmiştir. Hoca bu dayanıklılığı modelin hem basit hem de sağlam (salabet, yani mukavemet, kuvvet) olmasına bağladı. SQL standardı birçok revizyon geçirmiştir; hoca 2016'da tanımlanmış bir SQL standardından da söz etti. MySQL, PostgreSQL, Oracle gibi sistemlerin hepsi ilişkisel model üzerine kuruludur.

Aradan sonra hoca nesne yönelimli modellere geçti. 1999-2000'lerden sonra nesne yönelimli programlama akımının veri tabanlarına yansıması iki yol açtı:

- **Nesne yönelimli (object-oriented) veri modelleri** programlama dillerinden doğmuştur. Amaç, veri tabanı mantığını nesne yönelimli programlama dili ortamına taşımaktır; Object Query Language ve nesne tanımlama/modelleme yaklaşımları buradan gelir. Hocaya göre bunlar pek tutmadı, ancak XML ve NoSQL veri tabanlarına bir adım oldular. NoSQL, kapsamlı ve esnek yapısıyla ilişkisel, nesne yönelimli ve nesne-ilişkisel modellerin hepsini bir çatı altında topluyor diye yorumlanabilir.
- **Nesne-ilişkisel (object-relational) modeller** ise ilişkisel modelden doğmuştur. Amaç ilişkisel modele nesne yönelimli kavramları katmaktır: kullanıcının kendine özgü, daha karmaşık veri tipleri tanımlayabilmesi, kalıtım (inheritance), nesne kimliği (object ID) ve bu tipler üzerinde prosedür yazabilme. Örneğin geometrik modeller; CAD, uzamsal (spatial) ve çoklu ortam veri tabanları bu sayede tanımlanıp kullanılabilir hale geldi. Tabanı ilişkisel model olduğu için bu yaklaşım daha çok kabul gördü. SQL:1999'dan itibaren bu kavramlar standarda eklenmeye başladı. Hoca PostgreSQL ve MySQL gibi sistemlerin artık saf ilişkisel değil, nesne-ilişkisel VTYS olarak anıldığını söyledi.

Bir sonraki akım **hiyerarşik modeller**dir; hoca bunu NoSQL'in ilk ayağa kalkışı, ilk tecrübeleri olarak niteledi. XML dokümanlarında veri iç içe, öz-yinelemeli biçimde tanımlanır. Bu modeller şema açısından çok esnektir ve ayrı bir katalog gerekmez: şema verinin kendisiyle birliktedir. Bir XML dokümanı açıldığında şema da orada görünür; ilişkisel bir veri tabanında ise şema başka bir yerde, metadata'da saklanır. XML'de sorgulama dosyanın içinde yapılır. Bunun kendine göre avantajları ve dezavantajları vardır. Hoca XML'in dönemin sonuna doğru bir hafta, indekslerin ise (fiziksel tasarım) son iki hafta işleneceğini söyledi.

## 11. Veri Tabanı Kullanıcıları

**Veri tabanı yöneticisi (admin, DBA)**, veri tabanının tasarımından işletimine kadar her şeyden sorumlu kişidir. Görevleri şunlardır:

- Erişim yetkilerinin tanımlanması: bu veri yığını üzerinde kim ne yapabilir?
- Sistemin ihtiyaç duyduğu donanım ve yazılım kaynaklarının belirlenmesi ve tedarik edilmesi. Güvenlik ve kurtarma için ek donanım gerekir; örneğin RAID (redundant array of independent/inexpensive disks) sistemleri hem performans hem güvenilirlik sağlayan disk ortamlarıdır. Hangi RAID seviyesinin ve hangi yedeklilik düzeyinin seçileceği güvenlik ve kurtarma açısından önemlidir.
- Hangi yazılım araçlarının kullanılacağına karar verilmesi.
- Veri tabanının kullanımını ve başarımını izleyip gerekli değişiklikleri yapmak.

Hoca bunun ayrı bir dünya, ayrı bir meslek olduğunu söyledi. Kritik veri söz konusu olduğundan bir sorun çıktığında hesap yöneticiden sorulur; sisteme hitap eden kişi sayısına göre 7/24 çalışması gerekebilir. Böyle birini yetiştirmek de ayrı bir yatırımdır.

**Veri tabanı tasarımcısı**, küçük dünyayı tasarlar: verinin her aşamada modellenmesinden ve gerçeklenmesinden sorumludur. Kullanıcılarla görüşür, gereksinim analizi yapar, veri tabanı üzerindeki işlemleri tanımlar. Hangi verinin saklanacağını ve bu veriye uygun yapıları belirler. Bu da kendi başına ayrı bir meslektir.

**Sistem analisti**, son kullanıcının gereksinim listelerini çıkarır; hoca bunu tasarımcının bir alt kolu, bir tür sistem tasarımcısı olarak düşünebileceğimizi söyledi.

Slayttaki devam listesi şöyledir (ekrandan, 01:15:00):

- **VT uygulama yazılımcısı (Application Programmer):** VT erişimi yapacak uygulamaları tasarlar ve gerçekleştirir.
- **Son kullanıcılar (End user):** VT'deki bilgilere sorgular ve raporlar aracılığıyla erişirler ya da veri tabanı içeriğini güncellerler. Uygulama programı kullanıcıları, SQL dili kullanıcıları ve rastgele (casual) kullanıcılar olabilirler.

Son kullanıcılar bilgisayara yakınlık bakımından çok farklı düzeylerde olabilir ve her yaş grubundan olabilir. Veri tabanı hayatın her alanına hizmet ettiği için her kullanıcı profiline uygun ortamlar sunmalıdır: görsel arayüzler, tarayıcı ya da konsol.

Hoca slayta ek olarak bir kullanıcı profili daha tanımladı: VTYS'nin kendisini yazan **sistem yazılımcıları**. Uygulama yazılımcılığı kendi içinde de dallanır (GUI yazanlar, web uygulaması geliştirenler); sistem yazılımcılığı ise ayrı bir kategoridir.

## 12. VTYS Dilleri ve Programlama Ortamları

VTYS iki tür dil sunar:

- **Veri tanımlama dili (DDL):** şemanın tanımlanması ve değiştirilmesi, fiziksel tasarımın yapılması (hangi indekslerin, hangi somut görünümlerin (materialized view) oluşturulacağı gibi). Bu daha çok yöneticiyi ilgilendirir. Hoca bir VTYS'nin yönetici dokümantasyonunun 500-600 sayfa olabildiğini, yöneticinin arka planda çok iş yapabildiğini söyledi.
- **Veri işleme dili (DML):** daha çok son kullanıcıya bakan sorgu ve güncelleme komutları.

VTYS ile programlama yolları şunlardır:

- **Komut konsolu:** VTYS kurulduğunda gelen, en az düzeyde iletişim sağlayan siyah-beyaz ekran. Buradan bağlantı (connection) açılıp kapatılabilir, birden çok bağlantı açılabilir, şema tanımlanabilir, sorgu gönderilebilir.
- **Gömülü SQL (embedded SQL):** SQL ifadelerinin genel amaçlı bir dilin içine gömülmesi; hoca Java ortamındaki bir örnekten söz etti. <!-- BELİRSİZ: altyazıda "Java ortamında SQLG" geçiyor; büyük olasılıkla SQLJ kastedildi, kare okunmadı -->
- **Prosedür çağrısı (API):** programlama dilinin kendi kütüphanesiyle (ör. JDBC) veri tabanına erişim.
- **VTYS'nin kendi prosedür dili:** stored procedure yazma ortamı; ör. Oracle'ın PL/SQL'i ve PostgreSQL'in PL/pgSQL'i. Laboratuvarda bunlarla ilgili çalışmalar yapılacaktır.
- **Kullanıcı dostu arayüzler ve IDE'ler** (integrated development environment): günümüzde oldukça kapsamlıdır; birini verimli kullanmayı öğrenmek bile zaman alır. Hepsi arka planda veri tabanına erişim ve prosedür yazma olanağı sağlar.

## 13. Sistem Araçları (Utilities)

Slayttaki liste şöyledir (ekrandan, 01:20:00):

- Dosyalarda saklanan verinin veri tabanına yüklenmesi; veri dönüştürme araçları dahil.
- Veri tabanının düzenli olarak teybe yedeklenmesi.
- Veri tabanı dosya yapılarının yeniden düzenlenmesi.
- Rapor üretme araçları.
- Performans izleme araçları.
- Sıralama, kullanıcı izleme, veri sıkıştırma gibi diğer işlevler.

**Toplu yükleme (bulk loading).** Veri, farklı ortamlardan toplanıp biçimi dönüştürülerek (kayıt biçimine getirilerek) otomatik olarak veri tabanına eklenebilir. `INSERT INTO ... VALUES ...` komutlarını konsoldan tek tek göndermek bir yoldur; bunları bir metin dosyasına yazıp dosyayı sistemin sırayla işlemesini sağlamak başka bir yoldur. Daha esnek olarak, veri bir Excel dokümanında olabilir; virgülle ayrılmış değerler (CSV) biçimine dönüştürülüp oradan kayıtlar oluşturulabilir. Hoca, laboratuvarda INSERT INTO kullanılacağını ama gerçek hayatta bunun işi hantallaştırdığını söyledi; dönüşüm kuralları tanımlanıp veri bulunduğu biçimden otomatik olarak yüklenmelidir.

**Yedekleme.** Slayttaki teyp (tape) ifadesinden hareketle hoca saklama hiyerarşisini hatırlattı: birincil saklama ana bellek, ikincil saklama disk, üçüncül (tertiary) saklama teyptir. Arka planda bir teyp ya da ayna (mirror) disk varsa, VTYS'nin kullanıcıdan habersiz, örneğin saat başı ya da günlük olarak yedek alması beklenir.

**Yeniden düzenleme.** Dosya yapılarının yeniden düzenlenmesi ve fiziksel tasarımın otomatik yapılması günümüzde akademik çalışma konularıdır: bunun ortama duyarlı (adaptif) biçimde ve yöneticiden bağımsız olarak, örneğin makine öğrenmesi ya da yapay zeka teknikleriyle yapılması.

**Raporlama.** Veri görsel ortamlarda grafik olarak sunulabilir. Örneğin son on yıldaki öğrenci ortalamalarının gidişatı bir sorguyla çekilip çubuk grafik olarak raporlanabilir; bunun arkasında yine veri tabanına erişim vardır.

**Performans izleme.** Son kullanıcıyı değil yöneticiyi ilgilendirir: son bir haftada ya da gün içindeki saatlere göre performansın nasıl gittiği izlenir. Yönetici buna bakıp bir darboğaz görürse, örneğin ana belleğin artırılması gerektiğine karar verebilir.

Bunların yanında sıralama, kullanıcı takibi ve verinin sıkıştırılarak yazılması gibi işler de saklama alanını verimli kullanmak için otomatik yapılmalıdır. Hoca bu listenin çok daha uzun olduğunu, burada yalnız genel bir fikir vermek için birkaç örneğin sayıldığını söyledi.

## 14. Niye VTYS? Dosya İşleme Niye Yetersiz?

VTYS olmasa bu iş dosya işlemeyle yapılabilir. O halde niye VTYS kullanıyoruz? Hoca bunun ezbere olmaması gerektiğini, ne zaman VTYS kullanılması ve ne zaman kullanılmaması gerektiği sorusunun kafada canlanması gerektiğini söyledi.

Slaytta (ekrandan, 01:25:00) 1997'de mezun olan öğrencilerin adlarını bulmanın iki yolu yan yana verilir. (a) Dosya sistemi modeliyle:

```java
public static List<String> getStudents1997() {
    List<String> result = new ArrayList<String>();
    FileReader rdr = new FileReader("students.txt");
    BufferedReader br = new BufferedReader(rdr);
    String line = br.readLine();
    while (line != null) {
        String[] vals = line.split("\t");
        String gradyear = vals[2];
        if (gradyear.equals("1997"))
            result.add(vals[1]);
        line = br.readLine();
    }
    return result;
}
```

(b) İlişkisel modelle:

```sql
select SName from STUDENT where GradYear = 1997
```

Slaytın yan notu: "Veri sorgulama kolaylığı."

Öğrencilerin sohbetten yazdığı yorumlar hocanın beğenisini aldı: "az ifadeyle çok iş yapılıyor", "indeksleme olmadığı için veri erişim hızı aşırı düşer" (hoca bunun dosya işleme tarafı için doğru olduğunu belirtti) ve "dosyadaki ani değişikliklerden sıkıntı olmaması" (hoca sistemin ani değişiklikleri daha iyi takip edeceğini söyledi).

Hoca Java kodunu şöyle açıkladı: `students.txt` dosyası açılır, `BufferedReader` ile satır satır okunur, her satır alanlarına (token) ayrılır, mezuniyet yılı alanı alınır; değer 1997 ise öğrencinin adı `result` listesine eklenir, sonra sonraki satıra geçilir. Bu programı yazan kişinin dosyanın biçimini ve mezuniyet yılının hangi alanda olduğunu bilmesi gerekir; yani katalog bilgisi programın içine gömülüdür. Program yalnız bu küçük dünyaya bakar.

> **Ders sonrası not:** Hoca mezuniyet yılının "ikinci token" olduğunu söyledi. Kodda `vals[2]` kullanılır; dizi sıfırdan başladığı için bu satırdaki üçüncü alandır. Öğrencinin adı ise `vals[1]`, yani ikinci alandır.

SQL sorgusunda ise mezuniyet yılının nerede olduğu bilgisi yoktur; sistem bu kodu işlerken bilgiyi katalogdan çeker. STUDENT tablosu, metin dosyasına göre daha sıkışık ve rastgele erişime (random access) olanak sağlayan bir dosyada saklanır. Arka planda GradYear üzerinde bir indeks varsa sistem onu kullanıp doğrudan ilgili satırlara erişir. Java kodunda ise indeks yoktur, metin dosyası sırayla okunur. Başka bir program bir B-ağacı indeksi oluşturmuş olsa bile, bu programın onu takip etmesi için içine sistem kodu gibi kod yazmak gerekirdi.

Özetle dosya işlemede (1) metadata'nın programın içinde olması programcıya ayrı bir yüktür ve (2) performans için hiçbir olanak yoktur.

**Soru:** VTYS'nin program ile verinin depolanma biçimini birbirinden ayırdığını söyleyebilir miyiz? Araya bir VTYS konunca verinin depolanma biçimi değişse bile program etkilenmez. **Cevap:** Evet. Dosya işleme örneğinde dosyanın biçimi ve metadata programın içindedir; VTYS'de bunlar programdan bağımsızdır. STUDENT tablosunun nerede, nasıl bir dosyada, hangi şemayla saklandığı VTYS'nin metadata'sında tutulur. Ayrıca sorgu o kadar basittir ki bilgisayar mühendisi olmayan biri de yazabilir. Derste bu seviye daha karmaşık SQL ifadelerine (orta seviyeye) çıkarılacaktır.

Slayttaki amaç cümlesi (ekrandan, 01:35:00) şöyledir: yavaş saklama ünitesinde saklanan, çok kişi tarafından erişilen büyük veri yığınlarında, veri kurtarma desteği ile gerçek zamanda hizmet vermek için VTYS'ye ihtiyacımız var. Hoca bu cümledeki her kelimenin sistemin karmaşıklığını ifade ettiğini söyledi:

- **Yavaş saklama ünitesi:** disk, ana belleğe göre yaklaşık 100 bin kat yavaştır. Hoca bunu somutlaştırmak için "4-5 saniye ile 24 saat arasındaki fark" benzetmesini kullandı.
- **Kurtarma desteği:** bir transaction çalışırken elektrik kesilirse ne olacağı kullanıcının değil sistemin derdidir.
- **Gerçek zamanda:** çevrim içi hizmet.

> **Ders sonrası not:** 24 saat 86.400 saniyedir; 4-5 saniye ile 24 saat arasındaki oran yaklaşık 17-22 bin kattır. 100 bin katlık farka karşılık gelen benzetme yaklaşık 1 saniye ile 1 gün arasıdır. Benzetmenin amacı farkın büyüklük mertebesini hissettirmektir.

Bu amaca hizmet eden maddeler slaytta şöyle sıralanır (ekrandan, 01:35:00):

- **Üst veri (metadata):** veri tabanında saklanan verinin tanımları ve diğer kısıtlamalar da saklanır; farklı küçük dünyalar aynı veri tabanında saklanabilir. Dosya sistemi uygulaması ise yalnız o uygulama için yazılmıştır.
- **Kayıt saklama ve erişimde:** "güçlü" veri yapıları ihtiyacı ve tampon kullanımı.
- **Program-veri bağımsızlığı ve program-operasyon bağımsızlığı.**
- **Verinin farklı görünümü (multiple views):** kullanıcılara veri tabanının yalnız kendilerini ilgilendiren belli bir görünümünün sunulması.
- **Paylaşım (sharing) ve çoklu hareket işleme (transaction processing) imkanı:** eşzamanlılık, veri kurtarma ve geri sarma, güvenlik ve yetkilendirme.

**Güçlü veri yapıları ve tampon.** Disk ile bellek arasındaki güçlü veri yapıları B-ağacı (B-tree), genişletilebilir karma (extendible hashing) gibi yapılardır ve son iki haftada işlenecektir. Tampon (buffer) kullanımı da kritiktir: veri yığınının hepsi ana belleğe sığmaz, bu yüzden erişilen kayıtlar ve dosyalarla ilgili bilgiler alınır. Ama erişim hep aynı yerlere olmaz; tampondaki bazı bilgilerin **kurban** seçilip çıkarılması gerekir. Kurban seçme algoritmaları işletim sistemlerinden de bilinir; tamponun verimli kullanılması için geleceğe dönük tahminler yaparak kurban seçilmelidir. İndeks yapıları ve tamponun verimli kullanımı sistem tasarımının iki kritik noktasıdır.

**Program-veri bağımsızlığı** metadata'ya bakar: veri dosyasının nasıl saklandığı (farklı biçimlerde, sıkıştırılmış olarak) ve üst verinin programdan bağımsız olması, programın içinde yer almaması. **Program-operasyon bağımsızlığı** ise veriye erişimde kullanılan prosedür ya da fonksiyonla ilgilidir: fonksiyonun içi değişebilir, ama adı ve parametreleri (imzası) değişmez. Bu, programlama dillerinden de beklenen bir yaklaşımdır: arayüz değişmediği sürece arayüzün içi daha iyi hale getirilebilir. VTYS'nin modüllerinin çoğu bu amaçla yazılır; verilen hizmet değişmez, ama kalitesi artar.

**Eşzamanlılık.** Hoca burada bilinmesi yeterli olan birkaç cümleyi şöyle özetledi: aynı veriyi birden çok kişi (yüzlerce, milyonlarca kişi) aynı anda **okuyabilir**; örneğin bir öğrencinin notu aynı anda okunabilir. Ama aynı kaydı birden çok kişi aynı anda **değiştiremez**; değiştirmeye kalkıldığında işlemlerin sıraya konması ve veri doğruluğu için tedbir alınması gerekir. Bunun için kilit mekanizmaları kullanılır. İşletim sistemlerindeki semafor ve monitörlerde olduğu gibi bir bölge kilitlenir ve oraya bir anda tek kişi girebilir; birden çok kişi girince orası "çorba olur" ve veri bütünlüğü kolayca bozulur. Veri tabanında semafor ve monitörlerden daha hafif kilitler ya da mandallar (latch) gibi yapılar kullanılır.

**Veri kurtarma.** Transaction'lar birden çok veri tabanı eylemi içerdiği için bir bütün olarak ele alınmalı, ortada kalmamalıdır. Ortada bir disk arızası ya da elektrik kesintisi olursa sistem yeniden açıldığında yarıda kalan hareketleri otomatik olarak geri sarmalı (rollback, abort), tamamlanmış hareketlerin ise doğruluğunu garanti etmelidir. Burada commit, rollback ve kurtarma (recovery) algoritmaları devreye girer.

Hocanın anlatımına göre program-veri bağımsızlığı slaytında iki yapı karşılaştırılır: dosya sisteminde veri tanımı (data description) her programın içindedir; VT sistem mimarisinde ise programlar, veri tanımı (metadata dosyaları) ve veri işleme (sorgunun çözümlendiği ve analiz edildiği kısım) ayrıdır ve bütün programlar ortak bir metadata'yı kullanır. Hoca bu yapının görüntü itibarıyla da daha derli toplu olduğunu söyledi. <!-- BELİRSİZ: bu slaytın karesi okunmadı; şeklin ayrıntıları altyazıdan aktarıldı -->

## 15. VTYS'nin Avantajları ve Kullanılmadığı Durumlar

Slayttaki avantajlar listesi (ekrandan, 01:40:00):

- Verilerin tekrarını önleme, yazılım geliştirme ve bakım işlemlerinde kolaylık
- Yedekleme ve kurtarma hizmetleri
- Değişik kullanıcı sınıfları için farklı arayüzler
- Veriler arasında karmaşık ilişkiler tanımlayabilme
- Veriler üzerinde bütünlük kısıtlamaları ile verilerin tutarlı olmasını sağlama
- Uygulama geliştirme zamanının kısalması
- Bilginin güncelliği: havayolları, otel ve araba kiralama gibi çevrim içi sistemlerde çok önemlidir
- Kullanımın yaygınlaştırılması
- Veri güvenliği, gizliliğinin sağlanması, erişimin yetkilendirilmesi
- Standartların uygulanması

Hoca bazı maddeleri açtı. Veri tekrarının önlenmesine en basit örnek, aynı veri tanımının birden çok programda tekrar edilmemesidir. Karmaşık bir küçük dünyadaki ilişkiler ER'de ya da ilişkisel modelde tanımlanabilir. Küçük dünyanın gerektirdiği bütünlük kısıtlamaları yabancı anahtarlarla, diğer kısıtlarla, trigger'larla ya da stored procedure'larla sisteme aktarılır. Bilginin güncelliği, rezervasyon gibi çevrim içi sistemlerde hem hız hem doğruluk açısından önemlidir. Standartlar açısından da aynı veri tabanı üzerinde C, C++, Java, Python gibi farklı dillerle ve farklı platformlardan işlem yapılabilir; herkes aynı veriyi kullanır.

**VTYS ne zaman kullanılmaz?** Avantajlar güzel görünse de bazı durumlarda VTYS çıkmaza girer:

- **Maliyet.** Tam kapsamlı ve tam destekli bir sistem yatırım gerektirir; kendi makinelerimizde genelde daha az kapsamlı sürümler (express sürümleri ya da ücretsiz sistemler) kullanırız, bazı modüller tam etkin olmayabilir. Donanım da gerekir.
- **Güvenlik, eşzamanlı erişim kontrolü, kurtarma ve bütünlük kısıtlarını sağlamanın getirdiği yük.** Sistemi tek başına ya da iki üç kişi kullanacaksa, ya da yalnız okuma yapılacaksa, arka planda otomatik çalışan eşzamanlılık ve kurtarma modülleri gereksiz yük olur.
- **Tamamen gereksiz olduğu durumlar:** veri tabanı ve uygulamaların basit, iyi tanımlanmış ve kolay kolay değişmez olduğu durumlar; eşzamanlı kullanımın olmadığı ortamlar.
- **Sistemin karşılayamayacağı gerçek zamanlı işlem gereksinimleri:** disk tabanlı değil, ana belleğe sığabilecek ve çok hızlı çalışması gereken sistemler.
- Hoca slayta ek olarak sorgulamanın yapılmadığı ya da kritik olmadığı, yalnız sıralı erişim yapılacak ortamları da saydı.

Hocaya göre bu senaryolarda durup düşünmek gerekir: VTYS sisteme yük getirir ve birlikte çalıştığı başka bir uygulamayı yavaşlatabilir; fayda sağlasın diye kurulan sistem performans açısından zarar verebilir.

VTYS'nin **yetersiz** olduğu durumlar da vardır: modelleme sınırlamaları yüzünden gerçek hayatın karmaşıklığının tam aktarılamaması ve VTYS'nin uygulamanın özel işlem gereksinimlerini destekleyememesi.

> **Hocanın vurgusu:** Bu slaytlardan "VTYS kullanmak her zaman avantajlıdır" sonucu çıkmamalıdır; ne zaman kullanılacağına ve ne zaman kullanılmayacağına bakmak gerekir.

## 16. Basitleştirilmiş VT Ortamı ve Sorgunun İşlenmesi

Basitleştirilmiş veri tabanı sistemi ortamı şekli (ekrandan, 01:45:00) şöyledir:

```text
Kullanıcılar / Programcılar
        |
        v
Database System
  Application Programs / Queries
        |
        v
  DBMS Software
    Software to Process Queries / Programs
        |
        v
    Software to Access Stored Data
        |                         |
        v                         v
  Stored Database Definition   Stored Database
  (Meta-Data)
```

Uygulama programları ve sorgular sisteme gelir, bir dizi karmaşık dönüşüm, çözümleme ve optimizasyondan sonra metadata ya da saklanan veri üzerinde işlem yapılır. İfade bir veri tanımlama ifadesiyse (ör. indeks oluşturma) metadata kısmı etkilenir; sorgu ya da güncellemeyse veri tabanı tablolarına gidilir.

Hoca bunun daha ayrıntılı hali olan VTYS bileşen modülleri şeklinde bir akışı izledi: <!-- BELİRSİZ: "Typical DBMS Component Modules" şeklinin karesi okunmadı; akış altyazıdan aktarıldı -->

1. Rastgele (casual) bir kullanıcı bir sorgu gönderir.
2. Sorgu derlenir: bir programın sözdizimi ve anlam analizi gibi, önce SQL cümlesinin grameri kontrol edilir (select-from-where ya da insert into table biçiminde mi?).
3. Sonra FROM'daki tabloların gerçekten katalogda olup olmadığı, tablolarda o niteliklerin bulunup bulunmadığı, istenen join'in yapılıp yapılamayacağı kontrol edilir. Hoca şekilde bu aşamadan kataloğa bir ok daha olması gerektiğini düşündüğünü söyledi.
4. Bu aşamalardan geçen sorgu için **optimizer** karar verir: tablolar hangi sırayla açılacak, kartezyen çarpımlar nasıl yapılacak, indeksler (veri yapıları) kullanılacak mı? Bu, sistemin en önemli dinamik noktasıdır; her VTYS bunu kendine göre gerçekleştirir ve kalitesi burada belirlenir. Optimizer kararlarını katalogdaki istatistik bilgilere göre verir.
5. Plana karar verildikten sonra **çalışma zamanı veri tabanı işlemcisi** (runtime database processor) diske erişir: tablolar açılır, taranır ya da indekslerle doğrudan erişilir.
6. Bu noktada **eşzamanlılık** ve **yedekleme/kurtarma alt sistemleri** devreye girer. Okumalar hızlıca geçebilir, ama yazmalarda "şu anda orada okuma var, yazamazsın" ya da tersine "orada yazma var, okuyamazsın" denmesi gerekir. Bunun için kilitler kullanılır ve log dosyalarına yazılır; veri tabanı bu loglar sayesinde kurtarılabilir.

Bu akışın her aşaması katalog bilgisine erişir.

> **Hocanın vurgusu:** Katalog dosyaları sistemin en "sıcak", en sık erişilen noktasıdır. Bu yüzden sistem performansı açısından ayrıca değerlendirilmelidir.

Hoca bu şekillerin ve açıklamalarının Ünal Yarımağan'ın kitabındaki işlevsel çizenek (Şekil 1-1) ve soyutlama düzeyleri (Şekil 1-2) şekillerinden geldiğini, kitaptaki açıklamaların da okunmaya değer olduğunu söyledi. Sistemin genel modülleri ve çalışma prensipleri üzerine internette de çok kaynak bulunur.

## 17. Üç Şema Mimarisi ve Veri Bağımsızlığı

Üç şema mimarisi şekli (ekrandan, 02:05:00) yukarıdan aşağıya şöyledir:

```text
End Users
  External Level:    External View ... External View
                     (External/Conceptual Mapping)
  Conceptual Level:  Conceptual Schema
                     (Conceptual/Internal Mapping)
  Internal Level:    Internal Schema
                     Stored Database
```

Slayttaki açıklamalar şöyledir:

- **Dış şemalar** (external schemas), dış seviyede çeşitli kullanıcı görünümlerini tanımlar; genelde kavramsal şemayla aynı veri modelini kullanır. Soru: veri nasıl kullanılıyor? (How data is used?)
- **Kavramsal şema** (conceptual schema), kavramsal seviyede bütün kullanıcı topluluğu için veri tabanının yapısını ve kısıtlarını tanımlar; kavramsal ya da uygulama veri modeli kullanır. Soru: içeride hangi veri var? (What data is inside?)
- **İç şema** (internal schema), iç seviyede fiziksel saklama yapılarını ve erişim yollarını (ör. indeksler) tanımlar; genelde fiziksel bir veri modeli kullanır. Soru: veri nasıl saklanıyor? (How data is stored?)
- İç VTYS seviyesinden çıkarılan veri, kullanıcının dış görünümüne uyacak biçimde yeniden biçimlendirilir (ör. bir SQL sorgusunun sonuçlarının bir web sayfasında gösterilmek üzere biçimlendirilmesi).
- Programlar bir dış şemaya başvurur ve VTYS tarafından çalıştırılmak üzere iç şemaya eşlenir.
- Mimari, program-veri bağımsızlığı ve verinin çoklu görünümlerinin desteklenmesi için önerilmiştir. Ticari VTYS ürünlerinde açıkça kullanılmaz, ama veri tabanı sisteminin organizasyonunu açıklamakta yararlı olmuştur.

Hoca iç seviyenin fiziksel tasarım, yani verinin nasıl saklanıp nasıl erişildiği olduğunu söyledi; bu "nasıl" kullanıcıyı pek ilgilendirmez, ama ne saklandığını ve neyin sorgulanacağını bilmek gerekir. Kavramsal seviyede ilişkisel model, doküman modeli, anahtar-değer modeli ya da XML modeli vardır; küçük dünyanın makinede nasıl temsil edildiği buradadır. Dış seviyede ise kullanıcılar vardır ve çok farklı kimseler olabilir: kimisi veriyi yalnız grafik ya da rapor olarak görür, kimisi konsolda sorgu yazar. Hoca bu katmanlı soyutlamayı ambalaja benzetti: alttan çekilen veri farklı ambalajlara konarak en sonunda örneğin web ortamında kullanıcıya sunulur. Yukarıdan aşağı yönde de web formundan ya da konsoldan gelen istek en altta veri tabanında, kendi çalışma biçimine göre işlenir.

Program-veri bağımsızlığı iki kısımda incelenir:

**Fiziksel veri bağımsızlığı** iç ve kavramsal seviyeler arasındadır: iç şemadaki değişikliklerden üst katmanlar etkilenmemelidir. Bu modüler bir tasarım özelliğidir. Örneğin bugün en yaygın indeks yapısı B-ağacıdır; yarın yeni bir yapı keşfedilip bütün sistemlerde o kullanılmaya başlansa bile, üstteki ilişkisel ya da XML modelleri değişmemelidir. <!-- BELİRSİZ: hocanın örnek verdiği yeni indeks yapısının adı altyazıda anlaşılmıyor ("DT'li") --> Hoca bunun bir örneğini şöyle verdi: aynı sorgu iki yıl sonra sistem tarafından daha hızlı cevaplanabilir, çünkü optimizasyona daha iyi teknikler eklenmiş, daha iyi indeksler daha verimli kullanılıyordur; ama sorgu aynıdır. Bu sorgu biçimi 10, 30 yıldır standarttır, arka plandaki sistem ise sürekli gelişir. Bu, fiziksel veri bağımsızlığının gerçekleştiğini gösterir.

**Mantıksal veri bağımsızlığı** kavramsal ve dış seviyeler arasındadır: ilişkisel modelde yapılan değişikliklerden dış görünümler etkilenmemelidir. Slayttaki örnekte iç şemada veri dosyaları ve indeks dosyaları, onun üzerinde ilişkisel tablolar (STUDENT, ENROLL, SECTION gibi), en üstte de dış görünümler vardır: dekanlığın küçük dünyayı görme biçimi iki fonksiyondan, öğrenci bilgilerinden ve öğrencinin aldığı derslerden ibarettir; fakülte idaresi (ders ekleme-çıkarma işleri için) ve öğrenci işleri (registrar) başka görünümler kullanır. Her kullanıcıya sorulsa küçük dünyayı farklı anlatır. <!-- BELİRSİZ: mantıksal veri bağımsızlığı slaytının karesi okunmadı; tablo adları ve görünüm adları altyazıdan aktarıldı -->

Slayttaki soru şudur: kavramsal şemayı değiştirip STUDENT tablosunu "current student" ve "alumni" (mezun) olarak ikiye bölersek dış şemaya ne olur? Cevap: dış şemadaki fonksiyonların adları ve kullanım biçimleri değişmez, ama içleri değişebilir. Eşleme (mapping) bu fonksiyonların içidir. Bağımsızlık bu şekilde sağlanır. Hoca bunun bir hedef olduğunu, gelişmiş VTYS'lerde büyük ölçüde gerçekleştiğini söyledi. Katmanlı yapı güvenlik açısından da daha sağlam bir zemin sağlar.

## 18. Merkezi ve İstemci-Sunucu Mimariler

Bu kez sistemin iç tasarım mimarisi değil, kullanım mimarisi ele alındı.

**Merkezi (centralized) VTYS** (ekrandan, 02:15:00): VTYS yazılımı, donanım, uygulama programları ve kullanıcı arayüzü yazılımı dahil her şeyi tek bir sistemde birleştirir. Kullanıcı uzak bir terminalden bağlanabilir, ama bütün işlemler merkezi yerde yapılır. Slayttaki fiziksel merkezi mimari şekli şöyledir:

```text
Terminaller (Display Monitor ... Display Monitor)
        | Network
Software:  Application Programs, Terminal Display Control,
           Text Editors, DBMS, Compilers, ...
Operating System
Hardware/Firmware: System Bus; CPU; Controller'lar;
                   Memory, Disk, I/O Devices (Printers, Tape Drives, ...)
```

Hoca bunu, bir makineye kurduğumuz veri tabanını aynı makinedeki konsoldan kullanmamıza benzetti. Gerçek hayatta ise tek bir merkeze çok sayıda kullanıcı bağlanmaya kalkar ve sistemin bağlantı (connection) kapasitesi bellidir; hoca temsili olarak 80-100 gibi sayılar verdi. Oysa aynı anda milyonlarca kişinin bağlantı açabilmesi gerekir. Bu kişilerin hepsinin sorgusu aynı anda işlenemez, ama bir işletim sisteminin aynı anda tarayıcıyı, e-posta programını ve kelime işlemciyi çalıştırması gibi, VTYS de çoklu programlama ortamında belki birkaç yüz isteğe aynı anda hizmet verip kaynakların (ana bellek, tablolara erişim) kullanımını zamanlamalıdır.

**İki katmanlı istemci-sunucu mimarisi**: yazıcı sunucusu ya da dosya sunucusu gibi bir veri tabanı sunucusuna birden çok istemci eşzamanlı olarak erişir. Burada da bağlantı sayısı sınırlıdır ve erişimle ilgili bir koordinasyon yoktur. Avantajı, bütün süreçlerin tek makinede olması yerine sunucunun bağımsız bir yerde olmasıdır. Yükün tamamen sunucuda olduğu (tightly coupled) ya da bir kısmının istemcilere aktarıldığı (loosely coupled) farklı yapılanmalar vardır.

**Üç katmanlı istemci-sunucu mimarisi**: en üstte GUI ya da web arayüzü (istemci), ortada uygulama sunucusu ya da web sunucusu (uygulamanın iş mantığının çalıştığı katman), en altta veri tabanı sunucusu bulunur. Bir katman, belki bir makine daha eklendiği halde bu yapının faydaları vardır. Hoca bunlardan bize bakan yönü şöyle açıkladı: VTYS'nin açabileceği bağlantı sayısı yüksek değildir (temsili olarak 100 ya da 500), ama sisteme aynı anda milyonlarca kişinin bağlanabilmesi gerekir. Orta katman ile veri tabanı katmanı arasındaki bağlantılar bu milyonlarca kullanıcı arasında zamanlanır. Bu, sınırlı bir kaynağın birden çok süreç arasında zamanlanması gibidir ve buna **bağlantı havuzu (connection pooling)** denir; tampon havuzunda (buffer pool) kurban seçilmesine benzer. Kullanıcının veri tabanına bağlantısı aslında sanaldır; koordinasyonu orta katman yapar. Böylece sınırlı sayıdaki bağlantıyla çok büyük sayıda kullanıcıya hizmet verilir ve sanki bir milyon kullanıcı aynı anda veri tabanını kullanıyormuş gibi olur.

## 19. VTYS'lerin Sınıflandırılması

Slayttaki sınıflandırma (ekrandan, 02:20:00):

- Kullanılan veri modeline göre: geleneksel (ilişkisel, ağ, hiyerarşik) ve yeni ortaya çıkan (nesne yönelimli, nesne-ilişkisel, XML).
- Diğer sınıflandırmalar: tek kullanıcılı (genelde kişisel bilgisayarlarda ya da gömülü VTYS'lerde) ve çok kullanıcılı (VTYS'lerin çoğu); merkezi (tek bilgisayar, tek veri tabanı) ve dağıtık (birden çok bilgisayar, birden çok veri tabanı).
- Homojen dağıtık VTYS, heterojen dağıtık VTYS, federe ya da çoklu veri tabanı sistemleri.
- Dağıtık veri tabanı sistemleri artık istemci-sunucu tabanlı sistemler olarak anılır, çünkü tamamen dağıtık bir ortamı değil, bir küme istemciyi destekleyen bir küme veri tabanı sunucusunu desteklerler.

Hoca saklanan verinin türüne göre de sınıflandırma yapılabileceğini söyledi: klasik veri tabanları ya da çoklu ortam veri tabanları. Örnekler: nesne-ilişkisel veri tabanları, uzamsal ve zaman-uzamsal (spatio-temporal) veri tabanları, çoklu ortam (video tutan) veri tabanları, metin tabanlı sorgulamanın yapıldığı bilgi erişimi (information retrieval) ve veri madenciliği uygulamaları.

## 20. Varlık-Bağıntı Modeline Giriş: Tasarım Süreci

Giriş sunumu bittikten sonra asıl konu olan varlık-bağıntı modellerine (ER, EER, UML) geçildi. Örnekler Ünal Yarımağan'ın kitabından, Elmasri ve Navathe'nin kitabından ve mantıksal tasarım üzerine 2011 basımlı bir kitaptan alınmıştır.

Sunumun planı şöyledir: VT tasarım sürecinin genel işleyişi; temel kavramlar (niteliklerin tanımlanması, anahtar, varlıklar, bağıntılar); zayıf varlık kümeleri; ER'nin küçük dünyayı tanımlamada neden tam yeterli olmadığı ve bu eksikliği gidermek için genişletilmiş ER (EER) ile genelleme, kümeleme ve kompozisyon kavramları; örnek bir şirket (COMPANY) veri tabanının tasarımının adım adım incelenmesi; EER ve UML'de veri modeli örnekleri.

**Tasarım süreci.** Küçük dünyayı tanımlamada iki paralel yol vardır. Önce gereksinimler toplanır ve analiz edilir; bu kendi içinde başka aşamalardan oluşur ve yazılım mühendisliği derslerinden bilinir. Bizi ilgilendiren yol veri gereksinimlerinden sonra gelen kavramsal tasarım (ER diyagramı), ardından ilişkisel model tasarımı (mantıksal tasarım) ve fiziksel tasarımdır. Buna paralel olarak işlevsel gereksinimlerden işlevsel analiz, uygulama programı tasarımı ve uygulama programlarının yazılması yürür. Kavramsal tasarımdan sonraki aşamalar VTYS'ye bağımlıdır; özellikle fiziksel tasarım tamamen o sisteme aittir (Oracle, PostgreSQL, SQL Server ya da bir NoSQL sistemi bunu farklı yapar). Kavramsal tasarım ise küçük dünyanın aktarılmasında ortak bir zemindir.

Slayttaki "VT Tasarım Prosesi" şekli (ekrandan, 02:30:00) iki parçadan oluşur. Soldaki akış şöyledir:

```text
Information Requirements:
  Determine requirements
Logical Design:
  Model -> [multiple views] -> Integrate views -> Transform to SQL tables
  Model -> [single view] -> Transform to SQL tables
  Transform to SQL tables -> Normalize
Physical Design:
  Select indexes -> [special requirements] -> Denormalize
  Select indexes -> [else] -> Implement
Implementation:
  Implement -> Monitor and detect changing requirements
  Monitor -> [else] -> Determine requirements (geri besleme)
  Monitor -> [defunct] -> son
```

Sağdaki "Database Life Cycle" kısmı şöyledir:

- Step I, Information Requirements (reality): Products, Salespersons, Customers, Orders.
- Step II, Logical design; Step II.a, Conceptual data modeling: perakende satış elemanı görünümü (customer N-orders-N product; customer N-served-by-1 salesperson; product N-sold-by-N salesperson).
- Step II.b, View integration: müşteri görünümü (customer 1-places-N order) ile satış elemanı görünümü bütünleştirilir. Bütünleşik şemada customer 1-places-N order, order N-for-N product, customer N-served-by-1 salesperson, salesperson 1-fills-out-N order bağıntıları yer alır.

Hoca gerçek hayatı yansıtmak için önce ürünler, satış elemanları, siparişler ve müşteriler gibi varlıkların belirlendiğini, sonra aralarında bağıntıların kurgulandığını anlattı. Daha kapsamlı tasarımlarda farklı görünümler (view) ortaya çıkabilir ve tasarım bu görünümlere göre yapılabilir. Derste bu seviyede bir görünüm bütünleştirme örneği yapılmamıştır. Örnekte müşteri görünümü yalnız müşteriler ve siparişlerden oluşur; satış elemanının müşteriyle değil siparişle bağıntısı vardır. Bu görünümler birleştirilirken ayrı bir bağlantı kurulmaz, birlikte düşünülerek küçük dünya tanımlanır.

Sürecin akışı şöyledir: gereksinimlerin toplanması, modellenmesi, farklı görünümlerin oluşturulması ve bütünleştirilmesi, SQL tablolarına (ilişkisel modele) dönüştürülmesi, ardından normalizasyon. Normalizasyon verinin doğruluğuyla ilgili, teori içeren bir konudur ve dersin işleyişinde yer almaz. Normalizasyonla veri bütünlüğü daha çok garanti edildikten sonra fiziksel tasarım (hangi indekslerin kullanılacağı) ve gerçekleme gelir. Fiziksel tasarımda özel gereksinimler varsa denormalizasyon yapılabilir: normalizasyonla doğruluk çok artırılmıştır; denormalizasyonla doğruluktan biraz ödün verilip performans artırılabilir. İkisi arasında bir ödünleşim (trade-off) vardır. Gerçeklemeden sonra da gereksinimlere geri beslemeler olur; aylar ve yıllar geçtikçe sistem daha iyi hale getirilebilir.

**Gereksinimlerin toplanması ve analizi** (requirements collection and analysis): veri tabanı tasarımcısı, veri gereksinimlerini anlamak ve belgelemek için müstakbel veri tabanı kullanıcılarıyla görüşmeler yapar. Hoca dersin ilk haftalarında bu tasarımcı rolünde olduğumuzu söyledi: kullanıcının ya da işi veren müşterinin bakış açısından düşünülecek, onun istekleri ("şunlar olacak, şu sorgular yapılacak") en verimli biçimde karşılanacaktır. Laboratuvarda da bu amaçla bir ürün ortaya çıkarılmaya çalışılacaktır. Çıktısı veri gereksinimleri (hangi veriye nasıl erişilecek) ve işlevsel gereksinimlerdir (hangi fonksiyonların açıkça ya da arka planda trigger'larla otomatik olarak çalışacağı).

**Kavramsal şema** veri gereksinimlerini açıklamalıdır: varlık tipleri, bağıntılar ve kısıtlamalar ayrıntılı açıklanmalı ve üst düzey veri modelinden gerçekleme veri modeline dönüşüm yapılmalıdır. Yani gerçek hayattaki gereksinim listesinin ifadeleri gerçekleme veri modeline taşınmalıdır. Ardından mantıksal tasarım ve fiziksel tasarım gelir.

**ER ve UML.** ER modelinde varlıklar, bağıntılar ve nitelikler vardır. ER'deki varlık UML'de bir nesneye (sınıfa) karşılık gelir. UML nesnesinin üç kısmı vardır: ad, nitelikler ve operasyonlar. Hoca bunu C++ ya da Java'daki sınıflara benzetti: bir sınıfın tuttuğu veri değişkenleri ve bu veriler üzerinde yapılacak işlemler vardır. UML'i veri tabanı için kullanacağımızdan operasyonlar olmayacak; yalnız ad ve nitelikler olacaktır. UML ek olarak verilecek, esas olarak ER kullanılacaktır.

## 21. ER Modelinin Temel Kavramları

Slayttaki tanımlar (ekrandan, 02:35:00) şöyledir:

- Var olan ve **diğerlerinden ayırt edilebilen** her nesneye **varlık** denir. Benzer varlıkların oluşturduğu kümeye **varlık kümesi** denir.
- Varlıkların **nitelikleri** vardır. Bu nitelikler ile varlıklar birbirinden ayırt edilir. Örnek: EMPLOYEE (İŞÇİ) varlık kümesi.
- Her niteliğin bir değer alanı, yani olurlu değerlerinin tümünü içeren bir küme (**domain**) vardır. Niteliğin tipi, değer aralığı ve biçimi bu kapsamdadır.
- İki ya da daha çok varlığın arasındaki "olayı" tanımlamaya yarayan kavrama **bağıntı** denir. Aynı türdeki benzer bağıntıların kümesine **bağıntı kümesi** denir. Örnek: ÖĞRENCİ DERSİ ALIYOR ise DERS ile ÖĞRENCİ arasında bir bağıntı vardır.

> **Hocanın vurgusu:** Varlık tanımında "diğerlerinden ayırt edilebilen" ifadesi önemlidir.

Bir işçi varlığının nitelikleri örneğin adı ve yaşıdır; nitelikler varlığı tanımlamaya olanak sağlayan değerlerdir.

**Domain** yalnız veri tipi değildir; veri tipiyle birlikte değer aralığını da içerir. Hoca örnek olarak bir işçinin yaş niteliğini aldı (yaş tutmanın aslında çok doğru olmadığını da not ederek): veri tipi tamsayı (integer) olsun, değer aralığı da 0-100 (ya da 0-150) olsun. Bu ikisi birlikte domaini oluşturur. Değer aralığı girilmezse domain yalnız veri tipiyle belirlenmiş olur; o zaman eksi değerler de kabul edilir, domain çok esnek kalır ve gerçek hayat tam yansıtılamaz. Gerçek hayatta yaş 0-100 arasında olduğuna göre bunun domaine aktarılması gerekir.

**Bağıntı kümesi.** "Öğrenci dersi alır" bağıntısında birçok öğrenci birçok ders alır. Bu, bir öğrenciyle bir ders arasındaki tek bir olay değil, birçok öğrenciyle birçok ders arasındaki olaylardır. Bu yüzden iki varlık kümesi arasında bir bağıntı kümesi ortaya çıkar.

## 22. ER Gösterimi: Nitelik Türleri ve Bağıntılar

Temel yapı taşları slaytında (ekrandan, 02:40:00) kullanılacak gösterim şöyledir:

- **Varlık kümesi:** dikdörtgen, içine varlık kümesinin adı yazılır.
- **Nitelik:** elips (yuvarlak), içine niteliğin adı yazılır.
- **Anahtar nitelik:** elips içindeki adın altı çizilir.
- **Çok değerli nitelik:** çift çizgili elips.
- **Birleşik (composite) nitelik:** alt niteliklere ayrılan elips.
- **Bağıntı:** eşkenar dörtgen.

Slayttaki ER parçaları şunlardır:

- DEPARTMENT varlık kümesi: Name (anahtar), Number (anahtar), Locations (çok değerli), Manager, Manager_start_date.
- PROJECT varlık kümesi: Name (anahtar), Number (anahtar), Location, Controlling_department.
- CAR varlık kümesi (Figure 3.7): Registration (anahtar, birleşik: State, Number), Vehicle_id (anahtar), Year, Model, Make, Color (çok değerli).
- ÖĞRENCİ ile DERS arasında R adlı bir bağıntı; iki taraf da N.

Kavramsal tasarımda varlık kümesinin kaç kayıttan oluştuğu, tablonun büyüklüğü gibi fiziksel nicelikler bizi ilgilendirmez; yalnız varlıklar ve bağıntılar kavramsal olarak tanımlanır. DEPARTMENT kümesindeki bütün bölümler aynı niteliklere sahiptir; zaten ortak oldukları için bu küme altında toplanmışlardır. Bu nitelikler bölümün adı, numarası, yöneticisi, yöneticinin başlangıç tarihi ve yerleridir.

**Anahtar.** Altı çizili nitelik, o niteliği biricik kılar: değeri kümedeki bütün varlıklar için farklıdır. CAR'daki Vehicle_id hiçbir zaman tekrar etmez, bu yüzden bir anahtardır. Registration da bir anahtardır, ama aynı zamanda birleşiktir: State ve Number niteliklerinden oluşur ve ancak ikisi birlikte bütün arabalar için farklıdır. Farklı eyaletlerde aynı numara olabilir; aynı eyalette de birçok araba olabilir. Yani State tek başına tekrar edebilir, Number da tek başına tekrar edebilir, ama ikisi birlikte tekrar edemez.

Anahtara niye ihtiyaç vardır? Olaya uzaktan bakıldığında bile varlıkları birbirinden ayırt edecek bir malzemeye ihtiyaç vardır. Hoca gerçek hayattan örnek verdi: herkesin bir okul numarası vardır ve bu numara kişiyi diğerlerinden ayırt eder; hepimizin sureti de farklıdır. Araba örneğinde de arabaları farklı kılacak bir niteliğe ihtiyaç vardır; sistem gerçeklemesinde de bu gereklidir.

Bir varlık kümesinde birden fazla biricik nitelik olabilir: CAR'da Registration ve Vehicle_id, DEPARTMENT'ta Name ve Number anahtardır. İlişkisel modele geçildiğinde bunlardan biri **birincil anahtar** (primary key) olarak seçilecek ve SQL tanımında tablonun birincil anahtarı olarak belirtilecektir. Seçim yapılırken nelere dikkat edileceği ileride anlatılacaktır; ER aşamasında birincil anahtar belirlenmez, yalnız anahtar özelliğindeki nitelikler işaretlenir.

**Çok değerli nitelik.** CAR'daki Color çift çizgilidir, yani çok değerlidir: bir arabanın birden çok rengi olabilir (bazı renkler birden çok rengin karışımıdır). Model ve Year ise tek değerlidir (single-valued). DEPARTMENT'taki Locations ise çok değerli niteliğe daha iyi bir örnektir: bir bölümün aynı şehirde ya da farklı şehirlerde birden çok yeri olabilir; örneğin taşınma sırasında bir bölüm iki yerde birden hizmet verebilir. Küçük dünyada böyle bir durum varsa bu nitelik çok değerli yapılır.

**Soru:** Model ile Year arasındaki fark nedir? (Hoca önce "2010 model araba" ifadesindeki gibi modelin yılı gösterip göstermediğini sordu.) **Cevap:** Bir öğrenci Year'ın aracın yılı (ör. 2004), Model'in ise Ford Mustang gibi bir ad olabileceğini söyledi. Hoca örnek durumlara bakarak Year'ın aracın fabrikadan çıkış yılı, Model'in ise bir metin (varchar) değer olduğunu söyledi; ilişkisel modelde varchar tipine karşılık gelir.

> **Ders sonrası not:** Slayttaki CAR şemasında nitelik sırası Registration(Number, State), Vehicle_id, Make, Model, Year, {Color} biçimindedir. Buna göre örneklerdeki "Ford Mustang", "Nissan Maxima" ve "Chrysler LeBaron" Make (marka-model adı) niteliğinin, "convertible" ve "4-door" ise Model niteliğinin değerleridir. Hoca derste "Nissan Maxima"yı da Model değerleri arasında okudu.

Slayttaki CAR varlık kümesinin üç örneği (ekrandan, 02:40:00):

```text
CAR1: ((ABC 123, TEXAS), TK629, Ford Mustang, convertible, 2004, {red, black})
CAR2: ((ABC 123, NEW YORK), WP9872, Nissan Maxima, 4-door, 2005, {blue})
CAR3: ((VSY 720, TEXAS), TD729, Chrysler LeBaron, 4-door, 2002, {white, blue})
```

Bu örneklerde registration hep farklıdır, yani iki nitelik birlikte farklıdır. CAR1 ile CAR2'de numara aynıdır (ABC 123) ama eyalet farklıdır; CAR1 ile CAR3'te eyalet aynıdır (TEXAS) ama numara farklıdır. Önemli olan ikisinin birlikte biricik olmasıdır. Color niteliği {red, black} gibi birden çok değer alabilir; çok değerli olmak bunu zorunlu kılmaz, olanak sağlar; bazen tek değer de olabilir ({blue}).

**Bağıntı.** ÖĞRENCİ ile DERS arasındaki bağıntıya slaytta "R" adı verilmiştir. Hoca bağıntıya küçük dünyayı ifade eden anlamlı bir ad verilmesi gerektiğini söyledi: "alır" ya da "kaydolur" gibi. Başka biri ya da yıllar sonra biz baktığımızda ad bir anlam ifade etmelidir; "R" bir şey ifade etmez.

> **Hocanın vurgusu:** Bağıntıların ve varlıkların isimlendirilmesi önemlidir.

Bu bağıntıda iki varlık kümesi yer aldığı için **ikili bağıntıdır** (derecesi 2). Bağıntının eleman sayısı (kardinalitesi) 1:1, 1:N, N:1 ya da N:N olabilir. Slaytın alt kısmındaki örnek şekilde (Figure 3.13, bir M:N bağıntısı) solda öğrenci örnekleri (e1, e2, e3, e4, ...), sağda ders örnekleri (p1, p2, p3, p4, ...), ortada bağıntı örnekleri (r1, ..., r7, ...) gösterilir. Hoca şekli şöyle okudu: e1, p1 dersini almıştır; e2 hem p1'i hem p4'ü almıştır; p3 ise e3 ve e4 tarafından alınmıştır. Öğrenci tarafından bakıldığında bir öğrenci birden çok ders alabilir; ders tarafından bakıldığında bir ders birden çok öğrenci tarafından alınabilir. İki taraftan da çoklu eleman olduğu için iki tarafa da N yazılmıştır. Farklı bir küçük dünyada bağıntı 1:1 ya da 1:N olabilir; bunların hangi durumlarda ortaya çıktığı ilerideki örneklerde görülecektir. <!-- BELİRSİZ: şekildeki bağıntı çizgilerinin tamamı karede net okunmuyor; eşlemeler hocanın anlatımından aktarıldı -->

## Örnek Sorular

Aşağıdaki soruların çözümlerinde slayttaki Üniversite Öğrenci-Ders Sistemi durumu (bkz. Bölüm 6) kullanılmıştır. SQL sorguları derste yazılmamıştır; sqlite ile bu durum üzerinde denenmiştir.

**Soru 1** (derste sözlü, 00:37:51): Bu küçük dünyada "bir öğrenci kaç bölümden ders aldı?" sorusu sorgulanabilir mi?

Hoca derste bölüm bilgisi olmadığı için sorgulanamayacağını söyledi.

> **Çözüm (derste verilmedi):** COURSE tablosunda `Department` niteliği bulunduğundan sorgulanabilir:
>
> ```sql
> SELECT G.Student_number, COUNT(DISTINCT C.Department)
> FROM GRADE_REPORT G
> JOIN SECTION S ON G.Section_identifier = S.Section_identifier
> JOIN COURSE C ON S.Course_number = C.Course_number
> GROUP BY G.Student_number;
> ```
>
> Sonuç: 8 numaralı öğrenci 2 bölümden (CS, MATH), 17 numaralı öğrenci de 2 bölümden (CS, MATH) ders almıştır.

**Soru 2** (derste sözlü, 00:38:57): Bir dersin ön koşulunu C'den düşük notla alıp o dersi A ile geçen öğrencilerin sayısı nedir?

Hoca bunu, ön koşulun gerçekten etkili olup olmadığını anlamaya yönelik, arka planda sayma (count) gerektiren zor bir sorgu örneği olarak verdi.

> **Çözüm (derste verilmedi):** "C'den düşük" notlar D ve F kabul edildi.
>
> ```sql
> SELECT COUNT(DISTINCT G1.Student_number)
> FROM GRADE_REPORT G1
> JOIN SECTION S1 ON G1.Section_identifier = S1.Section_identifier
> JOIN PREREQUISITE P ON S1.Course_number = P.Course_number
> JOIN SECTION S2 ON S2.Course_number = P.Prerequisite_number
> JOIN GRADE_REPORT G2 ON G2.Section_identifier = S2.Section_identifier
>                     AND G2.Student_number = G1.Student_number
> WHERE G1.Grade = 'A' AND G2.Grade IN ('D', 'F');
> ```
>
> Örnek durumda sonuç 0'dır. 8 numaralı öğrenci CS3380'i A ile geçmiştir, ama ön koşulları CS3320'den B, MATH2410'dan A almıştır.

**Soru 3** (derste sözlü, 00:40:25): Her dersin kaç şubesi var?

Hoca bunun bir gruplama sorgusu olduğunu söyledi: SECTION tablosunda derse göre gruplanır ve her gruptaki şubeler sayılır.

> **Çözüm (derste verilmedi):**
>
> ```sql
> SELECT Course_number, COUNT(*) AS sube_sayisi
> FROM SECTION
> GROUP BY Course_number;
> ```
>
> Sonuç: CS1310 için 2, CS3320 için 1, CS3380 için 1, MATH2410 için 2.

**Soru 4** (derste sözlü, 00:41:56): Bir öğrencinin önerisi: CS1310 kodlu dersi alıp A ile geçen öğrenciler kimlerdir?

> **Çözüm (derste verilmedi):**
>
> ```sql
> SELECT G.Student_number
> FROM GRADE_REPORT G
> JOIN SECTION S ON G.Section_identifier = S.Section_identifier
> WHERE S.Course_number = 'CS1310' AND G.Grade = 'A';
> ```
>
> Sonuç: 8 numaralı öğrenci (92 numaralı şubeden A almıştır).

**Soru 5** (derste sözlü, 00:42:22): Bir öğrencinin önerisi: bahar döneminde açılan derslerden kaçının ön koşulu var?

> **Çözüm (derste verilmedi):**
>
> ```sql
> SELECT COUNT(DISTINCT S.Course_number)
> FROM SECTION S
> JOIN PREREQUISITE P ON S.Course_number = P.Course_number
> WHERE S.Semester = 'Spring';
> ```
>
> Sonuç: 1. Baharda yalnız CS3320 açılmıştır ve ön koşulu CS1310'dur.

**Soru 6** (derste sözlü, 00:43:00): Hoca üç tabloyu içeren bir sorgu istedi. Bir öğrencinin önerisi: bahar dönemindeki "Intro to Computer Science" (bilgisayar bilimlerine giriş) dersinden A alan öğrenciler.

Hoca bunun için COURSE tablosundan başlayıp şubelere (SECTION), oradan notlara (GRADE_REPORT) gidileceğini, yani üç tablonun birlikte kullanılacağını söyledi.

> **Çözüm (derste verilmedi):**
>
> ```sql
> SELECT G.Student_number
> FROM COURSE C
> JOIN SECTION S ON C.Course_number = S.Course_number
> JOIN GRADE_REPORT G ON S.Section_identifier = G.Section_identifier
> WHERE C.Course_name = 'Intro to Computer Science'
>   AND S.Semester = 'Spring' AND G.Grade = 'A';
> ```
>
> Örnek durumda sonuç boştur, çünkü CS1310'un bahar şubesi yoktur (şubeleri 92 ve 119, ikisi de güz).

**Soru 7** (derste sözlü, 00:43:56): Hocanın dört tabloyu içeren sorgu önerisi: bahar yarıyılında ön koşulu olan derslerden kaç kişi B aldı?

Hoca, ön koşul için PREREQUISITE tablosunun, dersin adı için COURSE'un, bahar yarıyılı için SECTION'ın, notlar için GRADE_REPORT'un kullanılacağını ve B alanların sayılacağını söyledi. Mantıksal olarak çok zor değildir, ama dört tablonun join'i kurgulanmalıdır.

> **Çözüm (derste verilmedi):**
>
> ```sql
> SELECT COUNT(DISTINCT G.Student_number)
> FROM COURSE C
> JOIN SECTION S ON C.Course_number = S.Course_number
> JOIN GRADE_REPORT G ON S.Section_identifier = G.Section_identifier
> WHERE S.Semester = 'Spring' AND G.Grade = 'B'
>   AND C.Course_number IN (SELECT Course_number FROM PREREQUISITE);
> ```
>
> Sonuç: 1 (8 numaralı öğrenci, 102 numaralı CS3320 şubesinden B).

**Soru 8** (ekrandan, 01:25:00): "Niye VTYS? Dosya işleme niye yetersiz?" Slayttaki (a) Java kodu ile (b) SQL sorgusu arasındaki fark nedir?

Derste verilen cevap: SQL ile az ifadeyle çok iş yapılır. Dosya işlemede dosya biçimi ve metadata programın içindedir, indeks kullanılmaz ve dosya satır satır sırayla okunur; VTYS'de ise metadata katalogda, programdan bağımsızdır ve sistem uygun indeksleri kendisi kullanır (ayrıntı Bölüm 14'te).

**Soru 9** (derste sözlü, 02:44:35): CAR varlık kümesindeki Model ile Year nitelikleri arasındaki fark nedir?

Derste verilen cevap: Year aracın fabrikadan çıkış yılıdır (ör. 2004); Model ise metin (varchar) bir değerdir. Slayttaki örneklere göre ayrıntı için Bölüm 22'deki ders sonrası nota bakın.

## Dersin Toparlaması

Bu derste VTYS'nin neden sistem seviyesinde, karmaşık bir yazılım olduğu; dört dosya tipi (veri, indeks, log, veri sözlüğü); sorgu ve transaction kavramları; veri modelinin tanımı ve kategorileri; şema ile durum ayrımı ele alındı. Üniversite Öğrenci-Ders Sistemi örneği üzerinden bir küçük dünyada nelerin sorgulanabileceği, sorgu tiplerinin (tek tablo, join, küme fonksiyonu, gruplama) cümleden nasıl sezileceği ve DDL ile DML ayrımı tartışıldı. Ardından veri modellerinin tarihçesi, veri tabanı kullanıcıları, programlama ortamları ve sistem araçları, dosya işlemeye göre VTYS'nin üstünlükleri ve gereksiz olduğu durumlar, sorgunun sistem içindeki işlenme akışı, üç şema mimarisi ile fiziksel ve mantıksal veri bağımsızlığı, merkezi ve istemci-sunucu mimarileri ve VTYS sınıflandırması işlendi.

Dersin son bölümünde asıl konu olan varlık-bağıntı modeline giriş yapıldı: tasarım süreci ve veri tabanı yaşam döngüsü, varlık, nitelik, domain ve bağıntı kavramları, ER gösteriminde anahtar, birleşik ve çok değerli nitelikler ile N:N bir ikili bağıntı. Sonraki derslerde bağıntıların eleman sayıları (1:1, 1:N), zayıf varlıklar, EER kavramları ve örnek bir şirket veri tabanının tasarımı ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
