# Ders 1 Genişletilmiş Notu: Dönem Projesi Test Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yapısı ve hocanın beklentileri
- 2. Kütüphane yönetim sistemi: SRS, test türleri ve JUnit birim testleri
- 3. Bankacılık uygulaması: hata yönetimi, test verisi ve sonuç raporu
- 4. Çarpım tablosu öğretme programı: kalite incelemesi ve NetBeans Profiler
- 5. Mobil günlük uygulaması: fonksiyonel ve arayüz testleri
- 6. Depo takip yönetim sistemi: SRS, test kapsamı ve tamamlama kriterleri
- 7. Splash sözdizimi renklendiricisi: XCTest, performans ve test kapsamı
- 8. Unity mobil oyunu: Edit Mode testleri ve kullanılabilirlik testleri
- 9. Raporlamanın önemi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yapısı ve hocanın beklentileri

Bu derste konu anlatımı yapılmaz. Dönem boyunca hazırlanan yazılım test projeleri sunulur. Her grup ya da tek başına çalışan öğrenci, seçtiği bir yazılımı test etmiş ve süreci belgelerle raporlamıştır. Beklenen belgeler şunlardır:

- Yazılım gereksinim spesifikasyonu (SRS): yazılımın amacı, kullanıcı rolleri, fonksiyonel ve fonksiyonel olmayan gereksinimler, kullanım durumları.
- Test planı: test kapsamı, test türleri, test ortamı, araçlar, takvim, risk ve hata yönetimi, test tamamlama kriterleri.
- Test tasarımı: test durumları (test case) ve senaryolar.
- Test sonuç raporu: yapılan testlerin sonuçları, bulunan hatalar ve istatistikler.

Hoca sunumlarda belli soruları tekrar tekrar sorar: gereksinim analizi nasıl yapıldı, test verisi nasıl seçildi, birim testi geliştirme ortamında çalışıyor mu, performans testi hangi araçla yapıldı, test kapsamı nedir, sonuç raporunda bir sonuç tablosu var mı. Raporda test açıklamalarının yazılı olması yeterli sayılmaz; hoca test kodunu görmek ve en az bir testin çalıştırıldığını izlemek ister. Bir iki örnek görmek yeterlidir; amaç sunanın testlere hâkim olup olmadığını anlamaktır.

## 2. Kütüphane yönetim sistemi: SRS, test türleri ve JUnit birim testleri

### 2.1 Yazılım ve gereksinimler

İlk grup, bir kitaptan alınan Java ile yazılmış bir kütüphane yönetim sistemini test eder. Sistemde dört tür kullanıcı vardır: yönetici (admin), kütüphaneci (librarian), memur (clerk) ve kitap ödünç alan (borrower). Yönetici memur ve kütüphaneci ekler; memur ve kütüphaneci ödünç alma işlemlerini yürütür; kütüphaneci ayrıca kitap ekleme gibi işlemleri yapar. Memur, kütüphaneciye benzer ama daha az yetkilidir: kitap ekleyemez, ama ödünç alanların ödemelerini alabilir ve borçlarını görebilir.

Sınıf diyagramında Borrower, Person, Book ve Staff ana sınıflardır; Loan (ödünç) ve HoldRequest (ayırma isteği) sınıfları bunları birbirine bağlar. Sistemin ana özellikleri kitap yönetimi, arama ve göz atma, ödünç işlemleri, ayırma isteği ve gecikme cezası hesabıdır.

Gereksinimler roller bazında yazılmıştır: ödünç alan için giriş, kitap arama, ayırma isteği, ödünç geçmişini görme; kütüphaneci için bunlara ek olarak kitap yenileme ve kitap ekleme. Toplam 75 gereksinim vardır. Grup, her kütüphane sisteminde beklenebilecek ama bu sistemde bulunmayan özellikleri (grafik kullanıcı arayüzü gibi) de yazarak gereksinim sayısını 76'ya çıkarmıştır.

### 2.2 Kullanım durumu spesifikasyonu

Her önemli gereksinim bir kullanım durumu tablosuyla açıklanmıştır. Ekranda gösterilen tablolar (ekrandan, 00:10:00):

| Alan | REQ-42 | REQ-43 |
|---|---|---|
| Use Case Name | Search a Book | Place a Book on Hold |
| Trigger | User chooses the option to search for a book. | User chooses to place a hold on a book for a borrower. |
| Precondition | Clerk or Librarian is logged into the system. | Clerk or Librarian is logged into the system. |
| Basic Path | 1. Clerk enters search criteria (title, subject, author of the book). 2. User hits enter the input and system starts the search. 3. System displays a list of books matching the criteria. 4. System shows detailed information about the book. | 1. User searches for the book and selects it. 2. User enters the borrower's information. 3. System records the hold request and puts the borrower in a queue. |
| Alternative Paths | None. | 1. Book does not exist and system returns to the menu. 2. User not found, and system returns to the menu. |
| Postcondition | The system displays the list of books that match the search criteria. | The system has successfully recorded the hold request, the borrower is placed in the queue for the book. |

Sunumda "Place a Book on Hold" örneği şöyle anlatılır: kullanıcı işlemi tetikler, giriş yapmış olmalıdır, kitabı arar ve ayırmaya koyar; kitap ya da kullanıcı bulunamazsa işlem iptal olur; son koşulda istek kaydedilmiştir. Yaklaşık on böyle tablo vardır. Fonksiyonel olmayan gereksinimler arasında performans ve güvenlik yer alır.

### 2.3 Test planı ve test türleri

Grup dört belge hazırlamıştır: SRS, test planı, test tasarımı (testlerin bulunduğu belge) ve test sonuç raporu. Test ortamı Windows 10 ve JDK 8'dir. Planda dört test türü tanımlanmıştır (ekrandan, 00:15:00):

- Birim testi (Unit Testing): proje kodlarının beklenen sonuçları üretmesini sağlamak.
- Fonksiyonel test (Functional Testing): ödünç alan, kütüphaneci, memur ve yönetici gereksinimlerinin hepsinin beklendiği gibi çalışması.
- Kullanılabilirlik testi (Usability Testing): bu dört rol için arayüzü ve kullanıcı deneyimini değerlendirmek.
- Entegrasyon testi (Integration Testing): modüllerin (ödünç alan, kütüphaneci, memur, yönetici) birbiriyle sorunsuz etkileşmesi.

Risk ve sorunlar bölümünde iki madde vardır: kullanıcı adları ve parolalar veri tabanında şifrelenmeden saklanır; uygulama yalnız Java 8 ile çalışır, daha yeni sürümlerle çalışmaz. Test hedefleri her rol için ayrı yazılmıştır; örneğin kitap aramanın başlık, yazar ve konuya göre doğru sonuç vermesi hedeflenir. Planda kabul ölçütleri (her özellik için açık başarı ölçütleri) ve bir Gantt diyagramıyla takvim de vardır.

### 2.4 Fonksiyonel test

Fonksiyonel testler uygulama adım adım çalıştırılarak elle yapılmıştır; test verisi grubun kendi girdiği sistematik verilerdir. Örneğin yönetici olarak memur ya da kütüphaneci ekleme testinde yönetici parolası girilir, sonra kütüphanecinin adı, adresi, telefonu ve maaşı girilir. Farklı girdiler denendiğinde adres alanına yalnız sayı yazılabildiği ve geçersiz telefon numarasının kabul edildiği görülmüştür. Parola ve kimliklerin kullanıcı tarafından değil sistem tarafından üretilmesi de bir hata (güvenlik sorunu) olarak not edilmiştir. Bu bulgulara rağmen ekleme işlevi çalıştığı için test "geçti" sayılmış, bulgular not olarak yazılmıştır.

Diğer fonksiyonel testler kütüphanedeki tüm kitapları görme, bir kitabın ödünç alınma ve iade geçmişini görme, yeni kitap eklemedir. Her test durumunda test adımları ve ön koşullar (örneğin geçmişi görmek için önce kitap ekleyip ödünç vermek) yazılmıştır. Kullanılabilirlik bulguları arasında kullanıcı eklerken Türkçe karakterlerin yerine simgelerin kaydedilmesi ve memur ile kütüphaneci menülerindeki karmaşık, bölünmemiş listeler vardır (ekrandan, 00:20:00).

### 2.5 Birim testleri

Birim testleri JUnit ile yazılmıştır. Rapordaki test durumu biçimi (ekrandan, 00:20:00):

```text
1. Test Case: Verify New Book Not Issued
   Test Case ID: 1
   Title: Test Book Initially Not Issued
   Description: Ensure that a newly created book is not issued by default.
   Test Data: Newly created Book object with an issued status of false.
   Preconditions: The Book class must be correctly implemented. The setUp method
                  initializes the Book object with ID 1, title "Book1",
                  subject "Subject1", and author "Author" with an issued status of false.
   Test Steps:
     1. Create a new Book instance using the setUp method.
     2. Retrieve the issued status of the new book.
   Expected Results: The issued status should be false, indicating the book is not issued.
   Postconditions: None.
```

İkinci test durumu "Verify Setting Issued Status" adını taşır ve kitabın ödünç durumunu true yapma işlevini sınar.

**Soru:** Test verisini nasıl seçtiniz? **Cevap:** Örneğin kitap eklenecekse kitaba genel bir ad verildi; kitabın oluşturulup modülün kitabı doğru ekleyip eklemediği test edildi.

Kodda BookTest sınıfında `setUp` kısmında bir kitap oluşturulur. Kitabın ödünç verilip verilmediğini tutan bir belirteç vardır; bu belirteci değiştiren fonksiyon çağrıldıktan sonra değerin beklenen olup olmadığı denetlenir. Başlık değiştirildiğinde yeni başlığın gerçekten atanıp atanmadığı, yazar için de aynısı test edilir. "Place Book on Hold" ve ödünç verme metotları için bir ödünç alan oluşturulup kitap ona verilir ve ödünç durumunun değişip değişmediğine bakılır. BorrowerTest sınıfında kurucunun nesneyi doğru oluşturup oluşturmadığı ve ödünç alana kitap eklendiğinde kitap listesinin güncellenip güncellenmediği test edilir. Çalıştırılan beş testin hepsi geçmiştir.

### 2.6 Sonuç raporu

Sonuç raporunda birim ve entegrasyon testleri, kullanılabilirlik testi ve fonksiyonel testler bölümleri vardır (ekrandan, 00:25:00). Grup, programın gereksinimlerin hepsini karşıladığını, karşılamayanların zaten kendilerinin eklediği gereksinimler olduğunu söyler; bu yüzden ayrı bir sonuç tablosu hazırlamamıştır.

> **Hocanın vurgusu:** Sonuç raporunda bir sonuç tablosu oluşturulur ve orada istatistik verilir. Her şey geçmiş olsa bile kaç test yapıldığı, kaçının geçtiği tabloyla gösterilmelidir.

## 3. Bankacılık uygulaması: hata yönetimi, test verisi ve sonuç raporu

### 3.1 Yazılım ve gereksinimler

İkinci grup, daha önce geliştirilmiş bir Java masaüstü bankacılık uygulamasını test eder. Kullanıcı kayıt olur, giriş yapar, bir IBAN'a para gönderir, hesabındaki parayla fatura öder, yatırım hesabı, döviz hesabı ve altın hesabı açar, mevcut hesaplarını ve türlerini görür, eski ve yeni parolasını girerek parolasını değiştirir. Yönetici panelinde kayıt olmak isteyen kullanıcılar onaylanır, reddedilir ya da silinir; müşteri listesi görülür. Yaklaşık 100 gereksinim yazılmıştır.

Fonksiyonel olmayan gereksinimler şunlardır:

- Performans: büyük kullanıcı kitlesi ve veri tabanı üzerinde hızlı ve etkili çalışma.
- Güvenlik: kullanıcı bilgileri ve parolalar güvenli saklanmalı, yönetici paneline yalnız yetkililer erişmeli.
- Kullanılabilirlik: kullanıcılar işlemlerini rahatça yapabilmeli.
- Ölçeklenebilirlik: sistem büyüdüğünde ya da yeni işlevler eklendiğinde yavaşlamamalı. Sunan öğrenci, çalışma karmaşıklığı yüksek bir yazılımın büyütüldüğünde çok yavaşlayabileceğini, ölçeklenebilirliğin bunu ifade ettiğini söyler.

### 3.2 Kalite hedefleri ve hata yönetimi

Belgedeki kalite hedefleri ve hata yönetimi (ekrandan, 00:30:00):

- Kalite hedefleri: kullanıcı gereksinimlerinin karşılandığından emin olmak; uygulamadaki hataları araştırıp yayınlanmadan önce düzeltmek; kullanıcı memnuniyetini artırmak; ürün yayınlandıktan sonra çıkabilecek hatalara engel olmak.
- 1. derece hatalar (ACİL): sistemin genel çalışmasını doğrudan etkileyen kritik hatalar; raporda ACİL etiketiyle bildirilir.
- 2. derece hatalar (ÖNEMLİ): sistemin genel çalışmasını etkilemeyen ama işlevsel olarak bazı kısımların çalışmasını engelleyen hatalar; ÖNEMLİ etiketiyle bildirilir.
- 3. derece hatalar (HATA): sistemin çalışmasını engellemeyen, görsel yönden ortaya çıkan hatalar; HATA etiketiyle bildirilir.

Belgede ayrıca entegrasyon (sistemin diğer sistemlerle uyumlu olması, veri aktarımının güvenli yapılması) ve ölçeklenebilirlik maddeleri ile derste işlenen risk yönetimi bölümü vardır.

### 3.3 Test planı

Test planında test kapsamı, tasarımı, araçlar, test verisinin oluşturulması, test ortamı ve birim testi hazırlığı yer alır. Kapsamdaki modüller giriş ve kayıt, müşteri işlemleri, banka hesabı, parola değiştirme ve belirlemedir. Araçlar Java, JUnit, XAMPP ve MySQL'dir. Birim testinde modüllerin birbirinden bağımsız sınanması amaçlanmıştır.

Test verisi oluşturulurken kullanıcıların gerçekten girebileceği verilere uygun bir veri kümesi hazırlanmalı ve uç noktalar da dikkate alınmalıdır. Sistem testinde performans, yük ve güvenlik testleri yapılmıştır. Kullanıcı testinde dört senaryo vardır:

- Kullanıcının parolasını değiştirmesi.
- Kayıt olup giriş yaptıktan sonra döviz hesabı açabilmesi.
- Giriş yaptıktan sonra hesabındaki parayla fatura ödeyebilmesi.
- Veri tabanı bağlantısı yokken giriş denendiğinde sistemin hata vermesi.

Kayıt sırasında kişisel verilerin korunması onayı verildikten sonra programın simge durumuna küçülmesi ve kaydı tamamlamak için yeniden açılması gerekmesi bir hata olarak bulunmuştur. İşlevi engellemediği için aciliyeti olmayan bir hata sayılmıştır.

### 3.4 Birim testleri

Birim testleri NetBeans'te JUnit ile yazılmıştır (ekrandan, 00:35:00). Örnekler:

- Giriş başarısızlığı testi: geçersiz kullanıcı adı ve parolayla giriş fonksiyonu çağrılır, sonucun false olduğu `assertFalse(result)` ile doğrulanır. Geçerli bilgilerle giriş için `assertTrue(result)` kullanılır.
- Müşteri ekleme testi: ad, kimlik numarası, telefon gibi bilgilerle müşteri eklenir; sonra kimlik numarasıyla ad sorgulanır, sonucun boş olmadığı `assertNotNull` ile, eklenen adla aynı olduğu `assertEquals` ile doğrulanır.
- Müşteri silme testi: müşteri eklenip silinir; sonra aynı kimlik numarasıyla sorgulandığında boş veri dönmesi beklenir.
- Müşteri güncelleme testi: bilgiler değiştirilir, aynı kimlik numarasıyla sorgulanan adın yeni ad olduğu `assertEquals` ile denetlenir.
- Hesap ekleme ve silme testleri Boolean dönüş değeriyle; borç ödeme modülü çağrıldıktan sonra borcun sıfırlandığı denetlenir.

Hocanın sorusu üzerine performans testi de anlatılır: çok sayıda kullanıcı eklenmiş ama performans etkilenmemiştir. Ancak yüzlerce, binlerce kullanıcı elle eklenemediği için tam bir yük testi yapılamamıştır; web uygulamalarını otomatikleştiren araçlar bulunmuş ama Java masaüstü uygulaması için uygun bir araç bulunamamıştır. Bunun yerine hesap açıp silerek performansın nasıl etkilendiği gözlenmiştir.

Testler çalıştırıldığında hepsi geçer. Grup, sistem analizi sırasında test yapılmadığı için doğru çalıştığı düşünülen yazılımda iki modülde sorun bulunduğunu, bunun dersin katkısı olduğunu belirtir.

### 3.5 Sonuç raporu

Sonuç raporunda bir tablo vardır; yazılımın kullanıcı testi, birim testi ve performans testinde %89 oranında başarılı olduğu belirtilmiştir. Kullanıcı testindeki dört senaryodan birinde (simge durumuna küçülme) hata bulunmuş, üçünde hata yoktur; birim testlerinde üç hata bulunmuş; performans testinde hata bulunmamıştır.

> **Ders sonrası not:** Sunumda %89 oranının hangi test sayılarından hesaplandığı açıklanmadı. Kullanıcı testinde 4 senaryodan 3'ü başarılıdır (%75); toplam oranı kontrol etmek için birim testlerinin toplam sayısı gerekir, bu sayı derste verilmedi.

## 4. Çarpım tablosu öğretme programı: kalite incelemesi ve NetBeans Profiler

### 4.1 Rapor yapısı ve gereksinimler

Üçüncü sunumu tek başına çalışan bir öğrenci yapar. Test edilen yazılım, çocuklara çarpım tablosunu teknolojiyle öğretmeyi amaçlayan bir Java masaüstü programıdır. Öğrenci, kendi yazdığı bir program yerine başkasının yazdığı bir programı seçtiğini, başka bir kodu incelemenin daha öğretici olduğunu söyler; hoca bu seçimi olumlu bulur.

Raporun bölümleri: giriş, problem tanımı (neden böyle bir programa ihtiyaç var), hedef kitle (öğrenciler, veliler, öğretmenler), gereksinim analizi, donanım gereksinimleri, kodun sınıf ve metot düzeyinde incelenmesi, kullanılan kütüphaneler, kalite perspektifinden değerlendirme, test planı ve stratejisi, test senaryoları, birim, performans ve arayüz testi sonuçları, öneriler.

Gereksinim analizinde önce kullanıcı görüşmelerinden kaba bir liste çıkarılmış (örneğin velilerin alıştırma skorlarını grafik olarak görebilmesi, kaydolana kimlik verilmesi), sonra her ekran için ayrıntılı gereksinimler yazılmıştır. Ekrandaki örnek (ekrandan, 00:45:00):

```text
1.4) Çocuk Paneli
  1.4.1) Alıştırmalarım
    1. Sol üstte "hoşgeldiniz, <çocuk adı>" yazdır.
    2. Alıştırmaların listesini, aralıklarını ve soru sayılarını gösteren alıştırma listeleme ekranı.
    3. Alıştırma seç
    4. Seçilen alıştırma için alıştırma başlat
    5. Alıştırma soru paneline yönlendirme yap
  1.4.2) Soru paneli
    1. Panel açıldığı andan itibaren bir sayaç başlat
    2. Her soru açıldığından itibaren ileri tuşuna basana kadarki aralığı kaydet
    3. Tüm test bitene kadar geçen süreyi kaydet
    4. Sorunun cevabını aldığımız girdi bölmesi
    5. İlk sorudan itibaren soruları ileri tuşuna basılarak ilerlet
    6. Sorular bitince çocuk paneline dönüş yap
  1.4.3) Alıştırma skorum
    1. Alıştırmalarım kısmında seçilen alıştırmanın sonuçlarını doğru/yanlış sayılarını,
       çözme süresini ve alınan puanı gösteren bir kısım.
```

Hoca burada fonksiyonel olmayan gereksinimleri sorar. Öğrencinin cevabı: güvenlik ile ilgili gereksinimler ve donanım gereksinimi. Programın düşük donanımlı bilgisayarlarda da çalışması istendiği için NetBeans Profiler ölçümlerine dayanarak 2 GB RAM'in yeterli olacağı tahmin edilmiştir.

### 4.2 Kalite perspektifinden değerlendirme

Öğrenci kodu kalite açısından şöyle değerlendirir:

- Kod hiçbir yazılım standardına uyma kaygısı olmadan doğrudan yazılmıştır; en büyük eksik bir kodlama standardına uyulmamasıdır, JavaDoc gibi standartlar kullanılabilirdi.
- Yine de yazar, ileride kendisinin anlayabileceği biçimde temiz yazmaya çalışmış, yeterli açıklama satırları koymuştur.
- Değişken ve metot adlandırması çok kötüdür.
- Kod yapısı anlaşılır ama daha iyi olabilirdi.
- İstisna yakalama (exception handling) hiç kullanılmamıştır; Java'da bu oldukça önemlidir.
- Veri yapıları kullanılmış ama daha etkin çözümler seçilebilirdi.

Eklenmesi gereken kütüphaneler de listelenmiştir: grafik oluşturmak için bir grafik kütüphanesi, test yazmak için JUnit, loglama için Log4J ve dosya sıkıştırma gibi işler için yardımcı kütüphaneler.

### 4.3 Test planı ve birim testleri

Testin amacı uygulamanın doğruluğunu, güvenliğini ve kullanılabilirliğini sağlamaktır: veli ve çocuk giriş ekranlarının doğruluğu, ödev tanımlama ve çözüm süreçleri, çözülen alıştırmaların raporlanmasının doğruluğu. Test senaryoları arasında kullanıcı adı ve parola doğrulaması ve raporlama süreci vardır. Test ortamı öğrencinin bilgisayarı, NetBeans ve JUnit'tir.

Birim testlerinde önce bir veli (Parent) eklenir, sonra ona bağlı bir çocuk (Child) eklenir; çocuk veliye bağlı olduğu için veli eklenmeden çocuk eklenemez. Sonra çocuğa alıştırmalar (Exercise) eklenir ve beklenen değer ile fonksiyonun döndürdüğü değer karşılaştırılır. Ekrandaki iki test (ekrandan, 00:50:00), test verisindeki adlar genel adlarla değiştirilerek:

```java
@Test
public void testGenerateUniqueExerciseNumber() {
    Exercise x2 = new Exercise("Alistirma", 1, 10, 5, 10, 3, 1);
    Exercise x1 = new Exercise("Alistirma1", 5, 10, 5, 10, 1, 1);
    Parent p1 = new Parent("<veli adı>", "1", "a", 1);
    p1.setSonID();
    Child c1 = new Child("<çocuk adı>", "a", p1.getSonID());
    p1.addChild(c1);
    p1.addExercise(c1, x2);
    p1.addExercise(c1, x1);
    Child tmp = p1.findChild(1);
    int size = tmp.getExercises().size();
    assertEquals(tmp.getExercises().get(size-1).getIdExercise(), 2);
}

@Test
public void testRemoveChild() {
    Parent p1 = new Parent("<veli adı>", "1", "a", 1);
    p1.setSonID();
    Child c1 = new Child("<çocuk adı>", "a", p1.getSonID());
    p1.addChild(c1);
    Child tmp = p1.removeChild(1);
    assertEquals(tmp.getID(), c1.getID());
}
```

İlk test, aynı çocuğa iki alıştırma eklendiğinde son alıştırmanın kimliğinin 2 olmasını, yani alıştırma numaralarının benzersiz ve sıralı üretilmesini denetler. İkinci test, silinen çocuğun eklenen çocuk olduğunu doğrular. On iki testin hepsi geçmiştir ("All 12 tests passed").

> **Ek bilgi (derste anlatılmadı):** JUnit'te `assertEquals` metodunun parametre sırası `assertEquals(expected, actual)` biçimindedir. Ekrandaki testte sıra ters yazılmıştır; test sonucu değişmez ama test başarısız olduğunda hata mesajında "beklenen" ve "gerçek" değerler yer değiştirmiş görünür.

### 4.4 Performans ve arayüz testi

Performans testi NetBeans Profiler ile yapılmıştır. Öğrenci aracı bu ders için araştırarak bulmuştur. Profiler çalışırken her kullanıcı hareketinden sonra grafikler dalgalanır; CPU kullanımı, bellek kullanımı, çöp toplama (garbage collection) ve iş parçacığı (thread) sayısı ayrı grafiklerde izlenir. Yük oluşturmak için çok sayıda çocuk eklenmiştir. Sonuçlar:

- CPU: en yoğun anda en çok yaklaşık %15; genellikle %3-3,5 civarı; ortalama yaklaşık %2,5.
- Bellek: başlangıçta ayrılan bellek ve en kötü durumdaki kullanım ölçülmüştür. <!-- BELİRSİZ: altyazıda "117 GB ilk tahsis" ve "%97" geçiyor; birim büyük olasılıkla MB, karede doğrulanamadı -->
- İş parçacığı: 13.

Arayüz testinde geçişler, formlar ve girişler doğru çalışır, ama iki önemli kullanılabilirlik sorunu vardır. Veli panelinden çocuk paneline geçmek için geri tuşu yoktur; uygulamayı kapatıp yeniden açmak gerekir. Uyumluluk açısından program duyarlı (responsive) değildir; pencere büyütülüp küçültüldüğünde arayüz düzgün ölçeklenmez. Öneriler bölümünde tasarımın daha akıcı ve sezgisel hale getirilmesi, JavaDoc kullanılması, kodun daha temiz yazılması ve geliştirmenin bir yazılım sürecine bağlı yürütülmesi önerilmiştir. Raporun sonuç bölümü (ekrandan, 00:55:00) yapılanları listeler: problem tanıtımı, hedef kitle analizi, ayrıntılı gereksinim analizi, sınıfların incelenmesi, kalite standartlarına uygunluk analizi, test planı, JUnit birim testleri, NetBeans Profiler ile performans testi, kullanılabilirlik, görünüm ve işlevsellik açısından arayüz testi ve iyileştirme önerileri.

## 5. Mobil günlük uygulaması: fonksiyonel ve arayüz testleri

Dördüncü sunumda bir mobil günlük (diary) uygulaması test edilmiştir. Kullanıcı takvimden gün seçip o gün yaptıklarını yazabilir, fotoğraf ekleyebilir, girişlerini görüntüleyip düzenleyebilir. Hoca önce gereksinim analizini sorar; öğrenci gereksinim analizi yazmadığını, yalnız test planı yaptığını söyler. Hoca, seçilen yazılımın gereksinim analizi yoksa bunun yazılması gerektiğini hatırlatır.

Test yöntemleri fonksiyonel test, kullanıcı arayüzü testi, performans testi ve uyumluluk testidir; test ortamı bir mobil emülatördür. Test edilen işlevler:

- Kullanıcı e-posta ve parolayla kayıt olabilmeli, aynı bilgilerle giriş yapabilmeli.
- Seçtiği tarihe günlük girişi yapabilmeli ve giriş doğru kaydedilmeli.
- Girişlerini düzenleyebilmeli ve silebilmeli.
- Takvimden bir tarih seçince o günün girişini görebilmeli.
- Fotoğraf ekleyip sonra görüntüleyebilmeli.
- Çıkış yapabilmeli.

Test raporunda bulunan sorunlar ve öneriler (ekrandan, 01:00:00):

- Fotoğraf eklendikten sonra onay mesajı gösterilmez; kullanıcı doğrudan ana ekrana yönlendirilir. Öneri: işlemin başarıyla kaydedildiğine dair bir onay mesajı gösterilmesi.
- Ana ekrandaki takvimde hangi günlerde giriş yapıldığını gösteren bir işaret yoktur. Öneri: takvimde giriş yapılan günlerin görsel olarak işaretlenmesi.
- Uygulamadan çıkış seçeneği düzgün çalışmaz. Öneri: kolayca çıkış yapılabilmesi için bir çıkış düğmesi eklenmesi.

Öğrenci birim testlerini o anda çalıştırıp gösteremez; hoca birim testlerin nasıl çalıştığını görmek istediğini söyler.

## 6. Depo takip yönetim sistemi: SRS, test kapsamı ve tamamlama kriterleri

### 6.1 SRS

Beşinci sunumda C# ile yazılmış bir depo takip yönetim sistemi test edilmiştir. SRS'in içindekiler (ekrandan, 01:05:00):

```text
1. Giriş: 1.1 Amaç, 1.2 Kapsam, 1.3 Referanslar, 1.4 Genel Bakış
2. Genel Açıklama: 2.1 Ürün İşlevleri, 2.2 Kullanıcı Özellikleri,
   2.3 Genel Sınırlamalar, 2.4 Varsayımlar ve Bağımlılıklar
3. Özel Gereksinimler: 3.1 Dış Arabirim Gereksinimleri (3.1.1 Kullanıcı Arayüzleri),
   3.2 İşlevsel Olmayan Gereksinimler (3.2.1 Performans, 3.2.2 Güvenilirlik, 3.2.3 Güvenlik),
   3.3 Tasarım Kısıtlamaları, 3.4 Mantıksal Veritabanı Gereksinimleri
4. Analiz Modelleri: 4.1 Aktivite Diyagramları, 4.2 Use-Case Diyagramı
```

Belgenin başında hangi sürümde ne yapıldığını gösteren bir revizyon geçmişi vardır. SRS, üretici firmaların depo takibini kontrol altında tutması ve sistemin tüm dış davranışlarının ve gereksinimlerinin tanımlanması için hazırlanmıştır. Üç kullanıcı rolü vardır: depo personeli (ürün giriş-çıkışı, malzeme düzenleme, rapor oluşturma), mağaza yetkilisi (yalnız depodan ürün çıkışı) ve işletme sahibi (tüm modüllere erişim). Sisteme girişte önce kullanıcı rolü seçilir, sonra kullanıcı bilgileriyle role uygun arayüze geçilir. İşlevsel olmayan gereksinimler performans (sorgu ve raporlamanın kısa sürede yapılması), güvenilirlik (depo raporlarının kontrolü) ve güvenliktir (farklı roller için farklı arayüz girişleri).

### 6.2 Test planı

Test planında giriş, kapsam, test faaliyetleri, test stratejisi ve test edilecek öğeler vardır. Projede birim ve kullanıcı testleri yapılmıştır; ana modüller stok yönetimi, depo yönetimi ve raporlamadır.

**Soru:** Test edilecek öğeler ne anlama geliyor, test kapsamı (test coverage) mı? **Cevap:** Evet, test kapsamıdır.

Test edilecek öğeler (ekrandan, 01:10:00): ürün modülünde ürün ekleme ve silme; stok modülünde depodaki ürün listesinden ürün girişi, ürün güncelleme ve ürün silme; raporlama bölümünde ürün ve stok raporlama işlemleri.

Hata raporlama (ekrandan, 01:10:00):

- 1. derece hatalar: sistemin çalışmasını etkileyen hatalardır; çözümü ivedilikle yapılmalıdır.
- 2. derece hatalar: sistemin çalışmasını aksatmayan fakat gereksinimleri karşılayan işlemleri aksatan hatalardır.
- 3. derece hatalar: gereksinimler dışında kalan, modül arayüz hatalarıdır.

Test aşamasında karşılaşılan hataların raporu ilgili birime iletilir.

**Soru:** Test tamamlama kriteri olarak neler yazdın? **Cevap:** Belgede dört tamamlama kriteri vardır:

- Planlanmış olan yazılım, sistem ve kabul testi faaliyetleri gerçekleştirilmiş olmalı.
- Gerçekleştirilen tüm test seviyelerinde test durumlarının ve senaryoların tamamı başarıyla sonuçlanmış olmalı.
- Test sonuçlarındaki hataların çözümleri sağlanmış olmalı.
- Test faaliyetleri raporlanmış olmalı.

Öğrenci önce tamamlama kriteri yazmadığını düşünür; hoca kriterlerin belgede yazılı olduğunu gösterir. Birim testlerinde ürün kodu, ürün adı, miktar ve durum alanlarının girilip girilmediği ve ürünün stokta olup olmadığı denetlenir. Hoca testin rapordan değil çalıştırılarak gösterilmesini ister; kodun eski bir .NET sürümünde yazılmış olması nedeniyle çalıştırma gösterilemez. Hoca ayrıca gereksinim analizinin bu ders için yazılması gerektiğini, başka bir çalışmadan hazır alınmasının yeterli olmadığını belirtir.

## 7. Splash sözdizimi renklendiricisi: XCTest, performans ve test kapsamı

### 7.1 Yazılım

Altıncı sunumda Swift ile yazılmış açık kaynak Splash kütüphanesi test edilmiştir. Splash bir sözdizimi renklendiricisidir (syntax highlighter): Swift kodunu belirteçlere (token) ayırır, her belirtecin türünü (anahtar kelime, tanımlayıcı, sayı, yorum, string vb.) belirler ve türüne göre renklendirir. Çıktıyı HTML olarak ya da görüntü (JPEG) olarak verir. IDE'lerde kodun okunabilirliğini artıran özelliğin bağımsız bir modül olarak gerçeklenmiş halidir.

Ortaya çıkış nedeni şöyle anlatılır: Apple ekosisteminde uzun yıllar Objective-C kullanıldıktan sonra Swift dili çıktı. Yeni bir dilin topluluğu oluşturulurken web sitelerinde dokümanlar ve eğitim yazıları gerekir; bu yazılardaki kod parçalarının siyah düz metin yerine renklendirilmiş paylaşılması daha okunur ve anlaşılırdır. Hedef kullanıcılar, eğitim içeriği hazırlayan geliştiricilerdir.

SRS'den gösterilen bölümler (ekrandan, 01:25:00):

- Fonksiyonel gereksinimler: kullanıcı Splash'e terminalden girdi verebilmeli; tercih ettiği çıktı türünü seçebilmeli; Splash girdiyi belirteçlerine (tanımlayıcılar, anahtar kelimeler, sayılar vb.) ayırabilmeli; belirteçlerden görüntü çıktısı oluşturabilmeli.
- Splash paketi bir kütüphane olarak sözdizimi renklendirme özelliği sağlar; Swift Package Manager ile projeye eklenir ve `import Splash` ile kullanılır.
- Performans gereksinimi: ayrıştırıcı girdinin çoğunlukla 100 satırdan kısa olmasını bekler; blog yazılarındaki kodlar bu uzunlukta olduğundan aşırı hız gerekmez. Görüntü üretimi bellek ve kaynak açısından pahalıdır; tek ekrana sığmayan kodlarla kullanılmamalıdır.
- Güvenlik gereksinimi: Splash MIT lisanslı özgür yazılımdır; ancak girdi olarak verilen kodun telif kısıtları olabilir ve paylaşımdan kullanıcı sorumludur.
- Yazılım kalite özellikleri: Splash, her kullanım senaryosunda yüksek optimize ve doğru olmaktan (profesyonel IDE'lerdeki gibi) çok, yaygın kullanım için (çoğunlukla 100 satırdan kısa kod parçaları) esnek, hızlı ve hafif olacak biçimde tasarlanmıştır.

Taşınabilirlik sınırlıdır: Swift Windows'ta tam çalışmaz, Linux'u kısmen destekler, tam doğru çalışma için macOS gerekir. Öğrenci ayrıca makinenin bayt sırasına (little endian / big endian) göre sorun çıkabileceğini söyler. <!-- BELİRSİZ: endian ile ilgili cümle altyazıda bozuk; tam iddia anlaşılamadı -->

### 7.2 Birim, bütünsel ve performans testleri

Testler Xcode'da XCTest ile yazılmıştır. Her belirteç türü için ayrı birim testi vardır: tek satırlı yorum (iki eğik çizgiden sonrası yorumdur, C ailesindeki gibi), çok satırlı yorum, string literal, ondalık sayı, tam sayı, struct bildirimi vb. Her testte bir kod parçası verilir ve beklenen belirteç dizisiyle karşılaştırılır. Ekrandaki örnek (ekrandan, 01:30:00):

```swift
func testStringLiteral() {
    let tokens = highlighter.highlight("let greeting = \"Hello, World!\"")

    XCTAssertEqual(
        tokens,
        [
            .token("let", .keyword),
            .whitespace(" "),
            .plainText("greeting"),
            .whitespace(" "),
            .plainText("="),
            .whitespace(" "),
            .token("\"Hello,", .string),
            .whitespace(" "),
            .token("World!\"", .string)
        ]
    )
}
```

Bu testte `let` anahtar kelime, `greeting` ve `=` düz metin, tırnak içindeki ifade string olarak beklenir; string içindeki boşluk ayrı bir boşluk belirteci olarak ayrılır. Çok satırlı yorum testinde de yorumun içindeki satır sonları ayrı boşluk belirteçleri olarak görülür.

Birim testlerinden sonra belirteçlerin bir arada kullanımı (örneğin bir fonksiyonun içinde değişken tanımlanması) için birbirlerini kötü etkileyip etkilemediklerini sınayan bütünsel testler yazılmıştır. Testlerin çoğu geçer; bulunan sorun, yorum içindeki boşlukların gerçekten ayrı boşluk belirteci olarak ayrılmasıdır. Öğrenciye göre bir yorum bütün olarak tek belirteç sayılmalıdır; bu hem doğruluk hem performans açısından bir kusurdur, ama boşluk görünmediği için çıktıda fark edilmez.

Performans testi XCTest'in `self.measure` bloğuyla yapılır: bloğun içine konan kod yaklaşık 10 kez çalıştırılır ve ortalama süre verilir. Xcode ile birlikte çalışan Instruments aracı (profiler) ile CPU, bellek ve iş parçacığı kullanımı izlenir. Yaklaşık 6000 satırlık bir Swift kodu verildiğinde 5000 satır ortalama 5 saniyede işlenmiş, CPU kullanımı %95-98'e çıkmıştır. Öğrenci, sözdizimi renklendiricilerin normalde doğrusal zamanlı olması gerektiğini, bu yazılımın ise büyük olasılıkla daha kötü (öğrencinin tahminiyle üstel) davrandığını söyler.

> **Ek bilgi (derste anlatılmadı):** Satır sayısı iki katına çıktığında sürenin yaklaşık iki katına mı yoksa çok daha fazlasına mı çıktığı farklı girdi boyutlarıyla ölçülürse algoritmanın büyüme hızı deneysel olarak kestirilebilir. Tek bir büyük girdiyle yapılan ölçüm, yalnız o boyuttaki süreyi verir.

**Soru:** Bu yazılımın bütün özelliklerini mi test ediyorsun, belli bölümlerini mi; testin kapsamı nedir? **Cevap:** Bütün özellikler test edilmemiştir; dile yeni eklenen bazı özellikler ve belirteçler testlere eklenmemiştir.

## 8. Unity mobil oyunu: Edit Mode testleri ve kullanılabilirlik testleri

### 8.1 Yazılım

Yedinci sunumda Unity ile yazılmış labirent tipi bir mobil oyun test edilmiştir. Her bölümde bir labirent vardır; oyuncu etrafa dağılmış altınları toplayıp bölümden kaçmaya çalışır, bu sırada canavarlar onu kovalar. Oyuncu ekrandaki dokunmatik joystick ile yönetilir; ekranın üstünde o anki skor, en yüksek skor ve toplanan altın sayısı görünür. Oyun Android için geliştirilmiştir, ama Unity'nin yapısı sayesinde küçük değişikliklerle PC'de de çalışır. Süre ve bütçe kısıtı nedeniyle ücretsiz varlıklar kullanılmış, planlanan bazı özellikler eklenmemiştir; bu da oyunu daha basit ve erişilebilir yapmıştır. Veri tabanı ve metin girişi olmadığı için güvenlik açısından önemli bir endişe görülmemiştir.

### 8.2 Test planı

Testlerin amacı oyunun ana mantığını (altın toplayıp bölümden çıkmayı sağlayan kodlar) ve arayüzü test etmektir. Test ortamı Unity Editor'dür (PC üzerinde çalışır ve oynanış simülatörü sağlar); bazı testler bir Android telefonda da yapılmıştır (ekrandan, 01:40:00). Fonksiyonel testlerde çoğunlukla `Assert.AreEqual()` ve `Assert.IsTrue()` kullanılmıştır.

Arayüz testleri oyunu oynayarak yapılmıştır:

- Arayüz düzeni testi: arayüzün kullanıcı dostu olup olmadığı, düğmelerin yerleşimi.
- Giriş yöntemi testi: joystick'in kullanımı incelenmiş; joystick kaldırılıp PC'de klavyeyle de oynanabildiği görülmüştür. Bu, kodun küçük değişikliklerle başka platformlarda çalışabildiğini gösterir.
- Ekran yönü testi: telefondaki sürüm ile Unity Editor'deki sürüm karşılaştırılmış; telefonda düğmelerin ve yazıların daha küçük göründüğü, çok küçük ekranlarda kullanımın zorlaşabileceği görülmüştür.
- Performans: ayrı bir ölçüm aracı ya da metrik kullanılmamıştır, bu yüzden test tam doğru olmayabilir; oyun az kaynak kullanır (1 GB'ın üzerine çıkmaz) ve girdilere anında tepki verir.
- Öğrenilebilirlik testi: oyunu hiç bilmeyen bir kişiye hiçbir bilgi verilmeden oyun oynatılmış; ilk bölümde birkaç kez öldükten sonra oyunu kolayca çözmüş, arayüzü basit bulmuştur.

**Soru:** Bir sonuç raporun var mı? **Cevap:** Ayrı bir sonuç raporu yoktur; test planı belgesinde testlerin sonuçları da açıklanmıştır, belge plan ve sonucu birlikte içerir.

### 8.3 Edit Mode birim testleri

Unity'de iki tür test vardır: Edit Mode testleri (bilinen birim testleri gibi, oyun çalıştırılmadan) ve Play Mode testleri (oyun çalışırken). Testler C# ile yazılır ve `[Test]` özniteliğiyle işaretlenir. Ekrandaki testler (ekrandan, 01:45:00):

```csharp
[Test]
public void SetScoreTest()
{
    //Assign
    var gameManager = new GameManager();
    //Act
    gameManager.SetScore(0);
    gameManager.SetScore(gameManager.score + 10);
    //Assert
    Assert.AreEqual(10, gameManager.score);
}

[Test]
public void EnemyDeadTest()
{
    var enemy = new Enemy();
    var gameManager = new GameManager();

    gameManager.SetScore(0);
    gameManager.EnemyDead(enemy);

    Assert.AreEqual(200, gameManager.score);
}

[Test]
public void CoinCollectedTest()
{
    var coin = new CoinObject();
    var gameManager = new GameManager();

    gameManager.SetScore(0);
    gameManager.CoinCollected(coin);

    Assert.AreEqual(10, gameManager.score);
}
```

Test planındaki açıklamaya göre (ekrandan, 01:40:00) `SetScore()` testi skoru +10 günceller ve `Assert.AreEqual()` ile skorun istenen değere eşit olduğunu doğrular; `EnemyDead()` testi düşman yok edildiğinde skorun +200 güncellendiğini doğrular. Diğer testler bölümü sıfırlayan fonksiyonu, oyuncunun canını sıfırlayan fonksiyonu, oyuncu açık kapıdan girince bölümün bitmesini ve hız iksiri (speed potion) toplanınca oyuncunun durumunun değişmesini sınar.

Testler Unity'nin Test Runner penceresinden çalıştırılır. Bazı birim testleri başarısız olur, ama oyun oynanırken bu fonksiyonlar sorunsuz çalışır. Öğrenci nedenin büyük olasılıkla nesnelerin birbiriyle iletişimini sağlayan GameManager sınıfına nesnelerin (örneğin altın nesnesi) bağlanma biçimi olduğunu tahmin eder. Unity'ye özgü bazı motor fonksiyonları doğrudan çağrılamadığı için birim testiyle sınanamamış, yalnız oynanış testiyle denetlenmiştir.

> **Ek bilgi (derste anlatılmadı):** Edit Mode testlerinde sahne ve motor döngüsü çalışmadığı için `new` ile oluşturulan ve motorun bağladığı alanlara (sahne nesneleri, Inspector'dan atanan referanslar) bağımlı sınıflar beklenmedik biçimde davranabilir. Bu tür bağımlılıkları olan kodlar genellikle Play Mode testleriyle ya da bağımlılıkların sahte nesnelerle (mock) değiştirilmesiyle sınanır.

## 9. Raporlamanın önemi

Hoca, raporu olmayan bir sunumda öğrenciden yaptıklarını sözlü olarak bir sonuç raporu gibi toparlamasını ister: hangi testler yapıldı, hangi araçlar kullanıldı, hangi hatalar bulundu, test kapsamı neydi. Ekrandaki kodu göstermek bunun yerini tutmaz.

> **Hocanın vurgusu:** Çalışma hayatında da yaptığınız işler çok iyi olabilir, ama bu işleri raporlamanız gerekir. Bir işi ne kadar iyi yaparsanız yapın, hangi algoritmayı ne kadar iyi kullanırsanız kullanın, yaptığınız işi düzgün biçimde raporlamanız ve yaptığınız farkın farkında olmanız gerekir. Bu yüzden raporlamayı önemsemeniz gerekir.

Bu vurgu dersin genel çizgisiyle uyumludur: test sürecinin çıktısı yalnız geçen ya da kalan testler değil, test planı, test durumları ve sonuç raporundan oluşan belgelerdir. Bulunan hataların derecelendirilmesi, test kapsamının ve tamamlama kriterlerinin yazılması ve sonuçların istatistikle özetlenmesi, testin yapıldığını başkalarına gösterebilmenin yoludur.

## Örnek Sorular

Bu derste ayrı bir soru çözümü yoktur. Aşağıdaki sorular hocanın sunumlar sırasında sözlü sorduğu sorulardır; cevaplar sunum yapan öğrencilerin verdiği cevaplardır.

1. (derste sözlü, 00:19:55) Birim testlerde test verisini nasıl seçtiniz?

   > **Cevap (derste verilen):** Örneğin kitap eklenecekse kitaba genel bir ad verildi ve modülün kitabı doğru oluşturup ekleyip eklemediği denetlendi. Bankacılık grubunun planında da test verisinin kullanıcıların girebileceği verilere uygun olması ve uç noktaların dikkate alınması gerektiği yazılıdır (00:31:44).

2. (derste sözlü, 00:25:02) Test sonuç raporunda bir sonuç tablosu oluşturdunuz mu?

   > **Cevap (derste verilen):** Grup tablo oluşturmamıştır; hoca sonuç raporunda bir sonuç tablosu ve istatistik verilmesi gerektiğini hatırlatır.

3. (derste sözlü, 00:36:41) Fonksiyonel testlerin yanında performansla ilgili bir test yaptınız mı?

   > **Cevap (derste verilen):** Çok sayıda kullanıcı ve hesap elle eklenerek performansın etkilenip etkilenmediği gözlendi; Java masaüstü uygulaması için uygun bir yük testi otomasyon aracı bulunamadığı için binlerce kullanıcıyla test yapılamadı.

4. (derste sözlü, 00:44:43) Fonksiyonel olmayan gereksinimler nelerdir?

   > **Cevap (derste verilen):** Güvenlikle ilgili gereksinimler ve donanım gereksinimi (programın düşük donanımlı bilgisayarlarda çalışması, profiler ölçümüne göre 2 GB RAM'in yeterli olması).

5. (derste sözlü, 01:08:43) Test tamamlama kriteri olarak neler yazdın?

   > **Cevap (derste verilen):** Planlanan yazılım, sistem ve kabul testi faaliyetlerinin gerçekleştirilmiş olması; tüm test seviyelerinde test durumlarının ve senaryoların başarıyla sonuçlanması; test sonuçlarındaki hataların çözülmesi; test faaliyetlerinin raporlanması.

6. (derste sözlü, 01:09:48) Test planındaki "test edilecek öğeler" neyi ifade eder?

   > **Cevap (derste verilen):** Test kapsamını (test coverage), yani sistemin hangi modüllerinin ve işlemlerinin test edileceğini.

7. (derste sözlü, 01:30:32) Performans testini hangi araçla yaptın?

   > **Cevap (derste verilen):** Xcode'un XCTest modülündeki `self.measure` bloğuyla (kod yaklaşık 10 kez çalıştırılıp ortalama süre alınır) ve Xcode Instruments ile (CPU, bellek ve iş parçacığı kullanımı).

8. (derste sözlü, 01:32:05) Yazılımın bütün özelliklerini mi test ediyorsun, belli bölümlerini mi? Testin kapsamı nedir?

   > **Cevap (derste verilen):** Bütün özellikler test edilmemiştir; dile yeni eklenen bazı özellikler ve belirteçler test kapsamı dışında kalmıştır.

## Dersin Toparlaması

Bu derste yedi proje sunumu üzerinden bir yazılım test sürecinin uçtan uca nasıl belgelendiği görüldü. Sunumlar SRS ile başlar: kullanıcı rolleri, fonksiyonel ve fonksiyonel olmayan gereksinimler ve kullanım durumu tabloları test durumlarının kaynağıdır. Test planı test türlerini (birim, entegrasyon, fonksiyonel, kullanılabilirlik, performans, uyumluluk, kullanıcı testi), test ortamını ve araçları, test kapsamını, hata derecelendirmesini ve test tamamlama kriterlerini tanımlar. Test gerçeklemede JUnit, XCTest ve Unity Test Framework gibi araçlarla birim testleri yazılır; performans NetBeans Profiler ya da Xcode Instruments gibi profil araçlarıyla ölçülür; kullanılabilirlik ve uyumluluk çoğunlukla elle, uygulama kullanılarak denetlenir.

Hocanın sunumlar boyunca sorduğu sorular bir test projesinde nelerin eksiksiz olması gerektiğini özetler: gereksinim analizinin bu çalışma için yapılması, test verisinin gerçekçi ve uç değerleri kapsayacak biçimde seçilmesi, birim testlerinin gerçekten çalıştırılabilir olması, performans testinin hangi araçla ve nasıl yapıldığının açıklanması, test kapsamının ve sınırlarının yazılması ve sonuçların bir tablo ve istatistikle raporlanması. Yapılan işin düzgün raporlanması, testin kendisi kadar önemlidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
