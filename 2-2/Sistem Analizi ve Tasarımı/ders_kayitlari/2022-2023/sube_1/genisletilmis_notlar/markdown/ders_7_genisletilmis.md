# Ders 7 Genişletilmiş Notu: Gereksinim Analizi Tekrarı, Veri Modelleme (ERD ve Sınıf Diyagramı), HIPO, Çıktı ve Girdi Tasarımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Analiz aşamasının tekrarı: gereksinimler ve paydaşlar
- 2. Bilgi toplama teknikleri ve model oluşturma
- 3. Sistem gereksinimlerinin modellenmesi
- 4. Veri varlıkları, nesneler ve ER diyagramı
- 5. Sınıf diyagramı
- 6. Tasarım aşaması: ön tasarım tekrarı ve HIPO diyagramları
- 7. Ayrıntılı tasarım: çıktı tasarımı
- 8. Girdi tasarımı ve kodlama
- Dersin Toparlaması

## 1. Analiz aşamasının tekrarı: gereksinimler ve paydaşlar

Ders üç hedefle başlar: sistem analizi ve tasarımında yapısal yaklaşımla yapılanları toparlamak, analiz ve tasarım aşamalarında çizilen sınıf diyagramları üzerinde durmak ve tasarımın ön tasarım ile ayrıntılı tasarım aşamalarını bir araya getirmek. İlk yarıda hoca, Satzinger, Jackson ve Burd'ün *Systems Analysis and Design in a Changing World* (2. baskı) kitabının gereksinim analiziyle ilgili 4. ve 5. bölüm slaytlarını özet olarak geçer. Bu konular önceki haftalarda işlendiği için ders bir tekrar ve farklı bir bakış açısı niteliğindedir.

<!-- BELİRSİZ: Altyazıda yazar adları "Satzinger Jackson Bird" diye geçiyor; slayt altbilgisinde "Satzinger, Jackson, & Burd" yazıyor (ekrandan, 00:10:00). -->

### 1.1 Analiz aşamasının yeri

Sistem gereksinimlerinin araştırılması analiz aşamasının başında yapılır. Yaşam döngüsündeki etkinlikler proje planlama, analiz, tasarım, gerçekleştirme (sonunda test) ve destek olarak sıralanır. Analiz, planlamadan sonraki ilk adımdır; amacı sistemin fonksiyonel ve teknik gereksinimlerini ortaya koymaktır. Analizin akışı üç adımdır: önce bilgi toplanır, sonra bu bilgi modellenir, sonra bir SRS (analiz) belgesi hâline getirilir. İş süreçlerinde yeniden düzenleme yapılacaksa bu düzenlemeler de gereksinimlerde tanımlanır.

### 1.2 Analiz aşamasının etkinlikleri ve anahtar sorular

Slayttaki tablo (Figure 4-2) her etkinliği bir anahtar soruyla eşler (ekrandan, 00:10:00):

| Analiz etkinliği | Anahtar soru |
|---|---|
| Bilgi toplama | Sistemin ne yapması gerektiğini tanımlamak için gereken bütün bilgiye (ve kavrayışa) sahip miyiz? |
| Sistem gereksinimlerini tanımlama | Sistemin (ayrıntılı olarak) ne yapmasına ihtiyacımız var? |
| Gereksinimleri önceliklendirme | Sistemin yapması gereken en önemli şeyler nelerdir? |
| Fizibilite ve keşif için prototip | Önerilen teknolojinin gerekeni yapabildiğini kanıtladık mı? Kullanıcıların yeni teknolojinin potansiyelini tam anlaması için prototip kurduk mu? |
| Alternatifleri üretme ve değerlendirme | Sistemi oluşturmanın en iyi yolu nedir? |
| Önerileri yönetimle gözden geçirme | Önerdiğimiz sistemi tasarlamaya ve gerçekleştirmeye devam etmeli miyiz? |

Hoca önceliklendirmenin nedenini şöyle açıklar: gereksinimler önceliklendirilir ki yazılım geliştirmeye en önemli işlerden başlanabilsin. Fizibilite için prototip oluşturulur, sonra alternatifler üretilip sistemi kurmanın en iyi yolu aranır.

### 1.3 Fonksiyonel ve teknik gereksinimler

Sistem gereksinimleri iki gruba ayrılır:

- **Fonksiyonel gereksinimler:** sistemin yapacağı işle ilgilidir: sistemdeki etkinlikler, süreçler, işletme fonksiyonları. Analiz modellerinde gösterilir. Örneğin bir muhasebe yazılımında muhasebe işleminin nasıl yapılacağını anlatan gereksinimler fonksiyoneldir.
- **Teknik gereksinimler:** sistemin çalışma ortamıyla ve performans hedefleriyle ilgili tanımlardır. Bunlara fonksiyonel olmayan gereksinimler (non-functional requirements) de denir.

Hoca, gereksinim analizinin daha sonra yazılım mühendisliği dersinde de görüleceğini belirtir.

### 1.4 Paydaşlar

Paydaşlar üç ana gruptur: kullanıcılar, müşteriler ve teknik kişiler. Teknik kişiler yazılım geliştiriciler ve geliştirmeye destek veren ağ, veri tabanı ve işletim sistemi uzmanlarıdır. Hepsi birlikte çalışan bir ekip olarak görülür.

Öğrenci bilgi sistemi örneğinde kullanıcı türleri şöyle eşleşir:

- İş kullanıcıları: sistemi günlük işinde kullanan öğrenci işleri personeli.
- Dış kullanıcılar: öğrenciler.
- Yönetim ve üst yönetim (executive) kullanıcıları: bölüm yönetimi; öğretim üyelerinin kullanımı da bu çerçevede düşünülür.
- Bilgi kullanıcıları: dışarıdan sisteme bakıp bilgi alan (örneğin ders programlarına bakan) ya da sistemdeki sonuçlardan istatistiksel çıkarım yapan kişiler.
- Teknik paydaşlar: teknik desteği ve yazılım geliştirme desteğini sağlayanlar.

## 2. Bilgi toplama teknikleri ve model oluşturma

### 2.1 Bilgi toplama kaynakları

Analiz aşamasının amacı iş fonksiyonlarını anlamak ve gereksinimleri geliştirmektir. Bilgi, kullanıcıların işi nasıl yaptığını gözlemleyerek (yerinde inceleme) ya da onlarla görüşerek toplanır. Hoca bunu "Information Gathering and Model Building" şemasıyla gösterir (ekrandan, 00:15:00):

| Bilgi toplama yöntemi | Anlaşılan şey | Sonuç |
|---|---|---|
| Anket dağıtma | Yeni sistemin kısıtları | Yeni sistem için gereksinimleri ve modelleri geliştirme |
| Kullanıcılarla görüşme | Yeni sistemin süreçleri | (aynı) |
| Var olan belgeleri inceleme | Yeni sistemin fonksiyonları | (aynı) |
| İş süreçlerini gözlemleme | | |
| Satıcı firmaların çözümlerini araştırma | | |

Şemada beş yöntem soldadır; oklar ortadaki üç "anlama" kutusuna, üç kutu da sağdaki "gereksinimleri ve modelleri geliştirme" kutusuna bağlanır. Tablo bu yapıyı metne döker; soldaki yöntemlerle ortadaki kutular arasında bire bir eşleme yoktur.

Hoca yöntemleri şöyle açıklar:

- Sistem hakkında genel bilgi toplamak için önce anket doldurtmak istenebilir.
- Hedef sistem hakkında iyi bilgi verebileceği düşünülen kişilerle görüşme yapılır.
- Var olan belgeler incelenir: öğrenci işleri örneğinde yönetmelikler, kavramlar ve formlar.
- İş süreçleri birkaç gün yerinde incelenir: öğrenci bürosunda ve bölümlerde işlerin nasıl yürüdüğü gözlemlenir.
- Başka firmaların çözümleri incelenir.

Bu bilgiler toplandıktan sonra yeni sistemin kısıtları, süreçleri ve fonksiyonları anlaşılır. Yeni sistemde işlerin hangi sırayla yürüyeceğini bilmeden veri akış diyagramı ya da use case diyagramı çizilemez. Her işin ayrıntıda nasıl yapıldığı da anlaşılmalıdır. Ancak bundan sonra gereksinimler ve yeni sistemin prototipi geliştirilebilir, SRS belgesi oluşturulabilir.

### 2.2 Görüşmede sorulacak sorular

Hoca görüşme sorularını üç grupta toplar:

1. **Hangi işler yapılıyor ve hangi sırayla?** Uç kullanıcılara ne yaptıkları ve aynı işi başka kimlerin yaptığı sorulur.
2. **Bu işlemler nasıl yapılıyor?** Hangi adımlar izleniyor? Kullanıcılardan işlerini sözlü anlatmak yerine arka arkaya bloklarla iş akış diyagramı çizmeleri istenir. Analist bunları veri akış diyagramına ya da use case diyagramına dönüştürür.
3. **Bu işlemler için hangi bilgi gerekiyor?** Hangi bilgi kullanılıyor, hangi formlar ve raporlar oluşturuluyor? Bu cevaplar veri tabanının analizi ve tasarımı için bilgi sağlar.

Formlar incelenirken her formun nasıl doldurulduğu, amacı ve içerdiği bilgi görülmelidir; böylece veri tabanına aktarılacak veri ve sistemin girdileri belirlenir. Hangi iş süreci hakkında kiminle görüşüleceğine kurumun yöneticisiyle birlikte karar verilir.

### 2.3 Görüşme hazırlığı ve gözlem

Zamanı iyi kullanmak için görüşmeden önce bir kontrol listesi hazırlanır:

- Görüşmenin amacı belirlendi mi?
- Doğru kullanıcı saptandı mı, kiminle görüşülecek?
- Katılacak proje ekip üyeleri belirlendi mi?
- Soru listesi oluşturuldu mu (açık uçlu ve kapalı uçlu sorular)?
- İlgili belgeler (örneğin kurumun görev tanımları) yanımızda mı?

Görüşmede zamanında gitmek ve not tutmak gerekir. Görüşmeden sonra bilgi anlaşılır ve modellere aktarılır; bu, diyagram çizmek ya da prototip hazırlamak demektir. Slayta göre görüşme iş fonksiyonlarını ve kurallarını anlamanın en etkili yoludur, ama zaman ve kaynak ister ve birkaç oturum gerektirebilir (ekrandan, 00:20:00).

Gözlem (observation) görüşmeden farklı olarak yerinde incelemedir. Örneğin bir hastane bilgi sistemi kurulurken hastanın nereye gidip hangi işlemleri yaptığı takip edilir ve iş süreçlerinin ayrıntıları yerinde incelenir. Kitapta bundan sonra etkinlik (activity) diyagramları gelir, ama hoca bunları bu dersin kapsamına almadığını söyler.

## 3. Sistem gereksinimlerinin modellenmesi

### 3.1 Bölümün hedefleri

İkinci slayt dosyası 5. bölümdür: "Modeling System Requirements: Events and Things". Burada, veri tabanına hazırlık olarak, gereksinimler çerçevesinde hangi olaylar ve hangi kavramlar hakkında bilgi tutulacağı belirlenir. Slayttaki hedefler (ekrandan, 00:25:00):

- Bilgi sistemi modelleri oluşturmanın nedenlerini açıklamak.
- Üç model türünü tanımlamak ve analiz ile tasarımda kullanılan bazı modelleri listelemek.
- Olayların sistem gereksinimlerini tanımlamada nasıl kullanılacağını açıklamak.
- Sistemin tepki verdiği olayları belirlemek ve analiz etmek.

Hoca ayrıca varlıklar ile nesneler arasındaki farkların, ER diyagramının ve sınıf diyagramının bu bölümde görüleceğini söyler. Önceki derslerde kavramsal sınıf diyagramı ile tasarım sınıf diyagramının nasıl çizildiği görülmüştü.

### 3.2 Neden model kuruyoruz?

Model, analistin bilgi sistemi gereksinimlerini tanımlamak için kullandığı yapıdır ve sistemi farklı yönlerden görmeyi sağlar. Model kurmanın nedenleri:

- Basitten karmaşığa giderek karmaşıklığı azaltmak ve ayrıntıları kademeli olarak yerleştirmek.
- Ekip üyelerinin birbiriyle daha kolay iletişim kurması. Örneğin veri akış diyagramı ve ER diyagramı üzerinden veri tabanı uzmanları ile yazılım uzmanları daha kolay anlaşır.
- Kullanıcılarla daha iyi anlaşmak; bunun için örneğin bir prototip modeli kullanılabilir.

### 3.3 Model türleri

- **Matematiksel modeller:** bir işin nasıl yapılacağını anlatan basit formüller.
- **Tanımsal (descriptive) modeller:** örneğin use case belge tanımları.
- **Grafik modeller:** örneğin use case diyagramları.

Analiz aşamasında mantıksal (kavramsal) modeller, tasarım aşamasında fiziksel modeller kurulur. Analizde çizilen kavramsal sınıf diyagramı buna bir örnektir.

### 3.4 Olaylar

Modelde sistemdeki olaylar ve bunların sırası görülebilmelidir. Hocanın örneğinde bir satış/muhasebe işleminde müşteri adres bilgisini verir, ödemeyi yapar, fatura alır; bu olayların hangi sırayla gerçekleştiği modelde izlenebilmelidir. Hoca olay tablosunun ayrıntısına girmez. Ekranda gösterilen dış olay kontrol listesi şöyledir (ekrandan, 00:30:00):

- Dış etken bir işlem (transaction) sonucunda bir şey istiyor.
- Dış etken bir bilgi istiyor.
- Değişen bir verinin güncellenmesi gerekiyor.
- Yönetim bir bilgi istiyor.

### 3.5 "Şeylerin" bulunması

Modellemede kullanılan "şeyler" arasında kişiler, kurumsal birimler, kullanılan araçlar, lokasyonlar ve benzeri kavramlar vardır. Bunları bulmak için kullanıcının anlattığı işlerde geçen bütün isimler seçilir. Sonra her isim bilgi ihtiyacına göre sınıflandırılır: bu bilgiye ne kadar ihtiyaç var, nerede kullanılacak, bir senaryoda ya da işlemde geçecek mi? Böylece isim listesi azaltılır. Varlıklar belirlendikten sonra aralarındaki ilişkiler ve her varlığın nitelikleri belirlenir.

Hoca bunu dönem projelerine bağlar: ele alınan projede hangi kişilerin ve varlıkların hakkında bilgi tutulacağına bakılarak ilk taslak model oluşturulur. Örneğin müşteri hakkında müşteri numarası, adı, soyadı ve telefonu tutulacağı tanımlanabilir.

## 4. Veri varlıkları, nesneler ve ER diyagramı

### 4.1 Veri varlıkları ve nesneler

**Veri varlıkları:** geleneksel bilgi sistemi yaklaşımında, sistemin hakkında veri saklaması gereken şeylerdir. Sistemde geçen isimlerden saklanacak olanlar seçilir. Bunlar varlık-ilişki (entity-relationship) diyagramıyla modellenir ve genellikle ilişkisel veri tabanı geliştirmede kullanılır.

**Nesneler:** sistemde işi yapan ve bilgi saklayan şeylerdir; davranışları ve nitelikleri vardır. Slayttaki tanımlar (ekrandan, 00:35:00):

- **Sınıf:** şeyin türü.
- **Nesne:** belirli bir şey.
- **Metot:** nesnenin davranışı.

Bir nesne hangi sınıfa ait olduğuna ve hangi metotlarla işlem gördüğüne göre tanımlanır.

### 4.2 Geleneksel ve nesneye yönelik yaklaşım

Geleneksel yaklaşımda işlemler (süreç 1, süreç 2, süreç 3) ve veri varlıkları ayrı tutulur; aralarında iş akışı (veri akışı) olur. Nesneye yönelik yaklaşımda nesneler, nesnelerin nitelikleri ve nesnelerde gerçekleşecek işlemler (metotlar) aynı sınıfta tutulur. İşlemleri tetiklemek için mesajlar kullanılır.

<!-- BELİRSİZ: Geleneksel ve nesneye yönelik yaklaşımı karşılaştıran şeklin karesi yok; anlatım altyazıdan alındı (00:35:10-00:36:23). -->

### 4.3 Basit ERD ve kardinalite

Hoca analiz aşamasında veri analizine müşteri-sipariş örneğiyle girer. Bir müşteri çok sayıda sipariş verebilir. Daha kesin gösterimde: her siparişin karşısında mutlaka bir müşteri vardır; bir müşteri sıfır, bir ya da çok sipariş vermiş olabilir. Kardinalite (sayısal ilişki) işaretleri ilişkinin sayısal tarafını ve zorunluluğunu gösterir:

| Çizgi ucundaki işaret | Anlamı |
|---|---|
| Daire + kaz ayağı | Sıfır ya da çok (isteğe bağlı) |
| Daire + tek çizgi | Sıfır ya da bir (isteğe bağlı) |
| Tek çizgi + kaz ayağı | Bir ya da çok (zorunlu) |
| Dik çizgi (tek ya da çift) | Tam bir (zorunlu) |

Zorunlu işaret, o tarafta mutlaka bir ilişki olması gerektiğini gösterir.

<!-- BELİRSİZ: Kardinalite işaretleri slaytının (Figure 5-23) yalnız küçük önizlemesi görünüyor; işaret biçimleri kitaptaki standart gösterime ve altyazıya göre yazıldı (00:37:33-00:38:16). -->

### 4.4 Genişletilmiş ERD

Ekrandaki genişletilmiş ERD (Figure 5-24) üç varlıktan oluşur (ekrandan, 00:40:00):

| Varlık | Nitelikler (`*` tanımlayıcı/anahtar) |
|---|---|
| Customer (Müşteri) | Cust number*, Name, Bill address, Home phone, Office phone |
| Order (Sipariş) | Order ID*, Order date, Amount |
| Order Item (Sipariş Kalemi) | Item ID*, Quantity, Price |

İlişkiler:

- Customer — Order: müşteri tarafında tek çizgi (tam bir müşteri), sipariş tarafında daire ve kaz ayağı (sıfır ya da çok sipariş).
- Order — Order Item: sipariş tarafında tek çizgi (tam bir sipariş), kalem tarafında çizgi ve kaz ayağı (bir ya da çok kalem).

Hoca okunuşu gündelik bir örnekle açıklar: kasadan geçip fatura alıp ödeme yapıyorsanız en az bir kalem mal almışsınızdır, ama çok sayıda kalem de almış olabilirsiniz. Bir sipariş varsa mutlaka en az bir sipariş kalemi vardır. Müşteri ise hiç sipariş vermemiş olabilir ya da çok sayıda vermiş olabilir.

> **Hocanın vurgusu:** ER diyagramının nasıl okunacağını bilmek gerekir. Bu konu veri tabanı dersinde ayrıntılı görülecek, ama dönem projesi yapılırken de bu bilgi kullanılacaktır.

### 4.5 Farklı ERD gösterimleri

ER diyagramı yalnız bu biçimde gösterilmez. Chen gösteriminde müşteri ile sipariş arasına bir eşkenar dörtgen konur ve içine ilişkinin fiili yazılır (ilişki ne yapmak üzere kurulmuştur); sipariş ile sipariş kalemi arasında da aynı şekilde bir eşkenar dörtgen olur. Başka bir gösterimde fiil, ilişki çizgisinin üzerine yazılır. Tek bir doğru gösterim yoktur; ekip üyeleri hangisiyle daha kolay anlaşıyorsa o kullanılabilir.

### 4.6 Örnek verilerle model: müşteriler, siparişler ve kalemler

Bir sonraki slaytta (Figure 5-25) aynı model örnek verilerle gösterilir. Üç müşteri vardır: biri iki sipariş vermiştir ve her siparişte aldığı kalemler gösterilir; biri henüz hiç sipariş vermemiştir; biri bir sipariş vermiştir. Hoca siparişi belirleyen en önemli bilginin tarih olduğunu ekler: bir mağazaya günde birkaç kez gidilebileceği için siparişin tarihi ve saati tutulmalıdır.

<!-- BELİRSİZ: Figure 5-25'in yalnız küçük önizlemesi görünüyor; örnek verilerin ayrıntısı (kalem sayıları) okunamadı. -->

## 5. Sınıf diyagramı

### 5.1 Genelleştirme ve bütün-parça hiyerarşileri

Sınıf diyagramlarında daha önce görülen iki hiyerarşi tekrar edilir:

- **Genelleştirme (generalization):** üst sınıf alt sınıfları kapsar. Örnek: motorlu araçlar kamyon, araba ve traktör olarak özelleşir.
- **Bütün-parça (aggregation):** bir bütün, parçalarından oluşur. Örnek: bilgisayar ve bilgisayarın alt elemanları. Parçalar başka bir bütünde de kullanılabilir; bu yüzden ilişki aggregation olarak gösterilir.

### 5.2 Sınıf simgesi

Sınıf simgesi üç bölmelidir: sınıfın adı, sınıfın nitelikleri (örneğin ad, adres, telefon; yani sınıf hakkında bilgi tutulacak kolonlar) ve sınıfa uygulanacak işlemler (metotlar).

### 5.3 Banka hesabı sistemi sınıf diyagramı

Ekrandaki örnek (Figure 5-33) şöyledir (ekrandan, 00:45:00):

| Sınıf | Nitelikler | Metotlar |
|---|---|---|
| Customer | name, address, phone | (yok) |
| Account | accountNumber, balance, dateOpened | makeDeposit, makeWithdrawal |
| SavingsAccount | interestRate | calculateInterest |
| CheckingAccount | checkStyle, minimumBalance | (yok) |

İlişkiler:

- Customer ile Account arasında ilişki: Customer tarafında `1`, Account tarafında `0..*`. Yani bir müşterinin sıfır ya da çok hesabı olabilir, her hesap tek bir müşteriye aittir.
- SavingsAccount ve CheckingAccount, Account'tan genelleştirme okuyla (içi boş üçgen) türetilir; Account'un nitelik ve metotlarını devralır, kendi niteliklerini ekler. Account adı slaytta italik yazılmıştır.

> **Ek bilgi (derste anlatılmadı):** UML'de sınıf adının italik yazılması genellikle soyut sınıfı (doğrudan nesnesi oluşturulmayan sınıfı) gösterir. Bu örnekte hesaplar yalnız tasarruf ya da vadesiz hesap olarak oluşturuluyorsa Account soyut bir üst sınıftır.

İşlemler de diyagrama yazıldığı ve diyagram son hâline geldiği için, bu artık kavramsal sınıf diyagramı değil, (tasarım) sınıf diyagramı olarak tanımlanabilir. Hoca buraya kadar olan kısmın önceki haftalara farklı bir bakış açısı getirdiğini söyler ve kısa bir ara verir.

## 6. Tasarım aşaması: ön tasarım tekrarı ve HIPO diyagramları

### 6.1 Ön tasarım ve ayrıntılı tasarım

Aradan sonra bir önceki hafta başlanan tasarım aşamasına dönülür. Ön tasarımda iki iş paralel yürür: donanım tarafında altyapının siparişi verilir ve kurulumu yapılır; yazılım tarafında modüllerin ayrıntılı tanımı yapılır. Ön tasarımdan sonra ayrıntılı tasarımda bütün elemanlar tek tek tanımlanır.

Sistem tasarımının genel aşamaları:

- **Ön (genel) tasarım:** sistem ve veri yapılarının tanımı, modüllere ayırma, altyapının oluşturulması ve kurulması. Yazılım tarafında hangi modüllerin olacağı; altyapı tarafında hangi yeni donanım ve yazılıma ihtiyaç olduğu, envanterde var olanların nasıl kullanılacağı ve kurulumun nasıl yapılacağı belirlenir.
- **Ayrıntılı tasarım:** her modülün ayrıntılı tanımı ile dosyalar, ekran görüntüleri ve raporlar ayrı ayrı tanımlanır. Alt başlıkları girdi tasarımı, çıktı tasarımı, veri tabanı tasarımı, ara birim tasarımı ve işlem tasarımıdır. Oluşturulan işlemlerle kalite açısından denetim de yapılır.

### 6.2 Altyapının belirlenmesi

Sistemin altyapısı belirlenirken var olan donanım belirlenir, iş yükleri tahmin edilir, donanım ve yazılım değerlendirilir, alım aşaması yürütülür. Var olan sistemle önerilen sistemin iş yükleri karşılaştırılarak kullanılacak altyapı elemanları belirlenir. Yazılım için de var olan yazılım ve yeni alınacak yazılımın hangi özelliklerde olması gerektiği incelenir, satın alınacak firma seçilir. Ekrandaki kitap şekli (Şekil 8.2, Bilgisayar Donanımı ve Yazılım Alımı Adımları) bu akışı verir (ekrandan, 01:05:00):

```text
Var olan bilgisayar donanım ve yazılım envanterini belirleme
        |
        v
İşyüklerinin tahmini
        |                      |
        v                      v
Donanımı değerlendirme   Yazılımı değerlendirme
        |                      |
        v                      v
Satıcı firmayı belirleme
        |
        v
Finansal satın alma türünü belirleme
```

Sistem mimarisinde yapı diyagramı daha önce görülmüştü; hoca daha ayrıntılı bir yapı diyagramı örneğini sonraya bırakır.

### 6.3 HIPO: hiyerarşik girdi-işlem-çıktı

Genel tasarım hiyerarşik girdi-işlem-çıktı (Hierarchical Input Process Output, HIPO) yapısıyla da gösterilebilir. HIPO üç kademeden oluşur:

1. **Hiyerarşi diyagramı (görsel içerik tablosu):** yalnız modüllerin hiyerarşisini gösterir. Yapı diyagramı bundan biraz daha geneldir, çünkü modüllerin döngü ve IF yapıları içinde nasıl çağrıldığını da gösterir.
2. **Genel IPO diyagramı:** sistemin girdilerini, işlemlerini ve çıktılarını gösterir.
3. **Ayrıntılı IPO diyagramı:** tek bir işlemin hangi dosya ve tablolardan girdi aldığını, hangi dosya, rapor ve ekranlara bilgi gönderdiğini gösterir.

Bu kademelenme, veri akış diyagramlarında seviye seviye ayrıntı verilmesine benzer.

**Hiyerarşi diyagramı örneği (envanter sistemi):** "Envanter güncelleme ve raporlama" modülü iki alt modüle ayrılır: envanter güncelleme ve raporlama. Envanter güncelleme 4 alt modüle, raporlama 2 alt modüle ayrılır. Aynı yapı şemayla gösterilebileceği gibi, numaralandırarak ve seviyelere göre içeriden yazarak da gösterilebilir. Hedef, modül hiyerarşisi tablosunu oluşturmaktır.

<!-- BELİRSİZ: Hiyerarşi diyagramındaki alt modüllerin adları ekranda gösterildi, ama o anın karesi yok (01:07:42-01:08:28). -->

**Genel IPO örneği (envanter yazılımı):**

| Girdi | İşlem | Çıktı |
|---|---|---|
| Eski envanter dosyası, işlem kayıtları | Veri girişini sağlama, işlem tipini (yanlış işlemleri) denetleme, işlemlerin düzeltilmesi, günlük envanter raporunun oluşturulması | Yeni (güncellenmiş) envanter dosyası, günlük envanter raporu, özet rapor |

<!-- BELİRSİZ: Genel IPO diyagramının karesi yok; içerik altyazıdan alındı (01:08:46-01:09:32), kutuların tam adları doğrulanamadı. -->

**Ayrıntılı IPO örneği** (Şekil 8.6, Ayrıntılı IPO Örneği; ekrandan, 01:10:00). Bu işlem 2.1 numaralı işlemden gelir ve 2.3 numaralı işleme geçer:

| Girdi | İşlem | Çıktı |
|---|---|---|
| İşlem dosyası | Bölüm numarasına göre işlemleri sıralama | Bölüm numarasına göre sıralanmış işlem dosyası |
| | İşlem tipini doğrulama (sıralanmış dosyayı kullanır) | |
| Bölüm numara dosyası | Bölüm numarasını doğrulama | |
| | Geçersiz işlemlerin dosya çıktısını oluşturma | Geçersiz işlemlerin listesi |

## 7. Ayrıntılı tasarım: çıktı tasarımı

Ayrıntılı tasarımda çıktı tasarımı, girdi tasarımı, veri tabanı tasarımı, program tasarımı ve ara birim tasarımı yapılır. Hoca bu derste önce yalnız çıktı tasarımını işlemeyi planlar.

Çıktı, bilgi sisteminin kullanıcılara verdiği bilgidir. Sistem analistleri en faydalı çıktıyı elde etmek için kullanıcılarla birlikte bir ön çalışma yapar. Etkin bir çıktının hedefleri:

- **Amaca uygunluk:** belirlenen amaca hizmet etmesi.
- **Anlamlılık:** kullanıcı için bir anlamının olması.
- **Uygun miktar:** çıktının kaç kopya üretileceğinin belirlenmesi.
- **Uygun dağıtım:** çıktının hangi kullanıcılara dağıtılacağının belirlenmesi.
- **Çıktı ortamının seçimi.**

Çıktılar kullanıcının kolay inceleyeceği hâle getirilmelidir. Sıralama alfabetik ya da kronolojik olabilir; çıktıya kabul edilebilir sınırlar eklenebilir; grafik çıktıysa grafiğin tipi belirtilmelidir. Renkler de önemlidir: stokta seviyesi düşmüş bir ürün kırmızıyla gösterilebilir, bütçe değerlerinde kırmızı görünen yer bir sorun olduğunu gösterir. Renkler sayılara göre ayarlanabilir.

Grafik türü gösterilecek bilgiye göre seçilir:

- Paylaşım oranını göstermek için pasta (pie) grafik.
- Birden fazla grubu kıyaslamak için çubuk grafik.

Bu seçimler tasarım aşamasında kullanıcıyla birlikte verilir.

## 8. Girdi tasarımı ve kodlama

Zaman yettiği için girdi tasarımı da işlenir.

### 8.1 GIGO ve girdi tasarımının amaçları

Girilen verinin kalitesi, çıktı olarak elde edilen bilginin kalitesini belirler. Bilgi işlemede "hatalı veri girerseniz hatalı çıktı alırsınız" (Garbage In, Garbage Out, GIGO) kuralı geçerlidir (ekrandan, 01:15:00).

> **Hocanın vurgusu:** Hatalı veri girişinde yalnız kullanıcı suçlanamaz. Kullanıcı hatalı bilgi giriyorsa bu tasarımcının kabahatidir, çünkü kullanıcı düzgün ekranlar ve düzgün açıklamalarla yönlendirilmemiştir.

İyi tasarlanan girdiler şu amaçları sağlamalıdır (ekrandan, 01:15:00):

- **Etkinlik:** form ve ekran görüntülerinin bilgi sisteminde belli bir amacının olması; gerekli bilginin alınabilmesi.
- **Doğruluk:** sistem analizinde tanımlanan bütün işlemleri yerine getirmesi; hatalı bilgiyi baştan yakalayıp belirtmesi.
- **Kullanım kolaylığı:** bilgi girişinin kullanıcının fazla zamanını almaması ve ergonomik olması.
- **Uyumluluk:** bir formdan diğerine ya da bir ekran görüntüsünden diğerine geçişte düzenin değişmemesi. Farklı formlarda farklı yapılar olursa veri girenler uyum sağlayamaz ve hata yapar.
- **Basitlik:** gereksiz ayrıntıya yer verilmemesi, karmaşık ve zor öğrenilen olmaması.
- **Çekicilik:** ekran ve form yapılarının güzel görünmesi.

### 8.2 Kodlama

Tasarım aşamasında karar verilmesi gereken kavramlardan biri kodlamadır. Burada kodlama program koduyla karıştırılmamalıdır: bilgisayar ortamında bilgileri daha rahat tutmak ve onlara daha kolay ulaşmak için kullanılan sembollerdir. Kodlama gereksinim analizinden itibaren göz önünde bulundurulmalı, tasarım aşamasında kesinleştirilmelidir (ekrandan, 01:20:00).

Kodlamanın nedeni sınıflandırmadır. Açıklama ya da serbest metin girilirse veri sınıflanamaz: bir adı herkes farklı yazar, cinsiyet farklı kelimelerle ya da karakterlerle yazılabilir. Tek harf ya da sayı gibi kısaltmalar verilirse sınıflama mümkün olur. Hocanın örneği eğitim durumudur: ilkokul 1, ortaokul 2, lise 3, üniversite 4, sonrası 5.

<!-- BELİRSİZ: Eğitim durumu kodlamasının ilk değeri altyazıda bozuk ("Hukukuz bir ortaokul 2"); "ilkokul 1" olarak yorumlandı (01:17:50-01:18:10). -->

Eskiden iyi ekran yapıları olmadığı için bu kodlar veri girenlere ezberletilirdi. Bugün ekranda metin olarak gösterilen seçenek (örneğin açılır menüde eğitim durumu) arka planda veri tabanına 1, 2, 3 gibi kodlarla kaydedilebilir. İyi bir form ve bilgi giriş ekranı tasarımıyla etkin giriş böyle sağlanır.

İyi bir kodlamada dikkat edilecekler (ekrandan, 01:20:00):

1. Kodlama mümkün olduğunca kısa olmalıdır. Bilgiler çok kısa tanımlarla ifade edilemiyorsa anlamlı bölümlerinden "-", "/" ya da "." ile ayrılarak kolay okunur ve girilir hâle getirilebilir.
2. Kodlama kolay değişmeyecek şekilde olmalıdır; koda başlamadan önce kesin olarak karar verilmiş olmalıdır.
3. Tekrarlanmamalı, tekil (unique) olmalıdır.
4. Birbiriyle karıştırılabilecek sembollerden kaçınılmalıdır: örneğin büyük "I" harfi ile "1" ya da büyük "Z" harfi ile "2".

> **Hocanın vurgusu:** Kodlamada en önemli kural kodun tekrarlanmaması, tekil olmasıdır.

Hoca uluslararası ICD hastalık kodlamasını örnek verir: hastalığın uzun ve karmaşık adı yazılırsa hiçbir sınıflama yapılamaz; kodla girildiğinde analiz yapmak mümkün hâle gelir.

Sayısal kodlarda 1, 2, 3, 4, 5 diye ardışık gitmek yerine, ileride araya yeni kodlar eklenebilmesi için 1, 5, 10 gibi aralıklı değerler kullanmak daha uygundur. Elle doldurulan formlar varsa bunların da kolay doldurulmasına ve kolay kullanılmasına önem verilmelidir.

### 8.3 Ekran tasarımı

Ekran tasarımı için artık ayrı uzmanlık alanları vardır, ama bütün işi yazılım ekibi üstleniyorsa şu noktalara dikkat edilmelidir:

- Ekranda gereksiz bilgi bulunmamalı; kolay kullanım ve basitlik önemlidir.
- Ekran görünümleri bilgi toplama formlarıyla uyumlu olmalıdır.
- İmleç ve fare rahat hareket edebilmelidir.
- Zemin ve yazı (kalem) rengi doğru belirlenmelidir; çok parlak renkler gözü yorduğu için kullanılmamalıdır.

Hocanın verdiği zemin/yazı rengi örnekleri:

| Okunabilirlik | Yazı / zemin |
|---|---|
| En kolay okunanlar | Sarı üzerine siyah, beyaz üzerine yeşil, beyaz üzerine mavi, mavi üzerine beyaz |
| En zor okunanlar | Yeşil üzerine kırmızı, kırmızı üzerine mavi |

Girdide etkin kodlamaya, etkin ve verimli veri girişine, doğruluğa ve geçerliliğe dikkat edilir. Ekranda bir program oluşturulduğunda girilen veri, doğrudan veri tabanına aktarılmadan önce bir kontrol mekanizmasıyla denetlenmelidir.

## Dersin Toparlaması

Dersin ilk yarısı analiz aşamasının toparlanmasıdır: gereksinimlerin anket, görüşme, belge inceleme, gözlem ve satıcı çözümlerinin araştırılmasıyla toplanması, fonksiyonel ve teknik gereksinim ayrımı, paydaşlar ve bu bilgilerin modellere aktarılması. Modelleme tarafında olaylar ve "şeyler" belirlenir; saklanacak şeyler geleneksel yaklaşımda veri varlığı olarak ER diyagramıyla, nesneye yönelik yaklaşımda nitelik ve metot taşıyan sınıflar olarak sınıf diyagramıyla gösterilir. Müşteri-sipariş-kalem ERD'si kardinalitenin nasıl okunacağını, banka hesabı diyagramı ise genelleştirmenin sınıf diyagramındaki gösterimini örnekler.

İkinci yarıda tasarım aşamasına geçilir. Ön tasarımda modüller ve altyapı belirlenir; modül yapısı HIPO ile hiyerarşi diyagramı, genel IPO ve ayrıntılı IPO kademeleriyle gösterilir. Ayrıntılı tasarımın alt başlıklarından çıktı tasarımı (amaca uygunluk, anlamlılık, miktar, dağıtım, grafik ve renk seçimi) ile girdi tasarımı (GIGO, girdi amaçları, kodlama kuralları, ekran ve renk tasarımı) işlenir. Hoca bir sonraki derste veri tabanı tasarımına geçileceğini söyler.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
