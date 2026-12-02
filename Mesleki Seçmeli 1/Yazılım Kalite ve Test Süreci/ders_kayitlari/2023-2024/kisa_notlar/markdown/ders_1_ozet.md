# Ders 1 Çalışma Özeti

## Genel Konular

- Bu derste konu anlatımı yoktur. Gruplar ve tek başına çalışan öğrenciler dönem projelerinin yazılım test sunumlarını yapar.
  - Sunumlar ortak bir iskeleti izler: test edilen yazılımın tanıtımı, yazılım gereksinim spesifikasyonu (SRS), test planı, test tasarımı (test durumları), test gerçekleme (birim, entegrasyon, fonksiyonel, kullanılabilirlik, performans testleri) ve test sonuç raporu.
  - Hoca her sunumda birim testlerinden en az birinin geliştirme ortamında çalıştırılmasını, test verisinin nasıl seçildiğini, performans testinin hangi araçla yapıldığını ve testin kapsamını sorar.
- 1. grup: kütüphane yönetim sistemi (Java, JDK 8, JUnit).
  - Sistemde yönetici (admin), kütüphaneci, memur (clerk) ve ödünç alan (borrower) rolleri vardır; ana sınıflar Borrower, Person, Book, Staff ile bunları bağlayan Loan ve HoldRequest sınıflarıdır.
  - Kullanım durumu spesifikasyonu tablosu (ekrandan, 00:10:00): Use Case Name, Trigger, Precondition, Basic Path, Alternative Paths, Postcondition satırları. Örnek: "Place a Book on Hold" durumunda ön koşul memur ya da kütüphanecinin sisteme giriş yapmış olmasıdır; temel akış kitabı arama ve seçme, ödünç alan bilgisini girme, isteğin kaydedilip ödünç alanın kuyruğa konmasıdır; alternatif akışlar kitabın ya da kullanıcının bulunamaması ve menüye dönülmesidir.
  - Mevcut 75 gereksinime, sistemde eksik görülen özellikler (grafik arayüz gibi) eklenerek 76 gereksinim tanımlanmıştır.
  - Test türleri (ekrandan, 00:15:00): birim testi (kodun beklenen sonucu üretmesi), fonksiyonel test (gereksinimlerin karşılanması), kullanılabilirlik testi (arayüz ve kullanıcı deneyimi), entegrasyon testi (modüllerin birlikte sorunsuz çalışması). Riskler: kullanıcı adları ve parolaların veri tabanında şifrelenmeden tutulması, uygulamanın yalnız Java 8 ile çalışması.
  - Test durumu şablonu (ekrandan, 00:20:00): Test Case ID, Title, Description, Test Data, Preconditions, Test Steps, Expected Results, Postconditions.
  - Fonksiyonel testte farklı girdilerle adres alanına sayı yazılabildiği, geçersiz telefon numarasının kabul edildiği, parola ve kimliklerin sistem tarafından otomatik üretilmesinin güvenlik sorunu olduğu, Türkçe karakterlerin sorun çıkardığı bulunmuştur.
- 2. grup: bankacılık masaüstü uygulaması (Java, NetBeans, JUnit, MySQL).
  - Kayıt, giriş, IBAN'a para transferi, fatura ödeme, döviz ve altın hesabı açma, parola değiştirme ve yönetici paneli modülleri vardır; yaklaşık 100 gereksinim yazılmıştır.
  - Fonksiyonel olmayan gereksinimler: performans, güvenlik, kullanılabilirlik, ölçeklenebilirlik. Kalite hedefleri ve üç dereceli hata yönetimi tanımlanmıştır (ekrandan, 00:30:00).
  - Test verisinde kullanıcıların girebileceği gerçekçi verilere ve uç noktalara dikkat edilmiştir.
  - Birim testleri müşteri ekleme, silme, güncelleme, hesap açma/silme, borç sorgulama ve giriş fonksiyonları için `assertEquals`, `assertTrue`, `assertFalse`, `assertNotNull` ile yazılmıştır (ekrandan, 00:35:00).
  - Sistem testinde performans, yük ve güvenlik testi; kullanıcı testinde dört senaryo (parola değiştirme, kayıt sonrası döviz hesabı açma, fatura ödeme, veri tabanı bağlantısı yokken girişin hata vermesi) uygulanmıştır. Sonuç raporunda başarı oranı %89 olarak verilmiştir.
- 3. sunum (tek kişi): çocuklara çarpım tablosu öğreten Java masaüstü programı.
  - Gereksinim analizi, kodun sınıf ve metot düzeyinde incelenmesi, kalite perspektifinden değerlendirme (adlandırma, istisna yakalama, kodlama standardı, JavaDoc), test planı ve stratejisi, JUnit birim testleri, NetBeans Profiler ile performans testi ve arayüz testi yapılmıştır.
  - Tüm birim testleri (12 test) geçmiştir (ekrandan, 00:50:00). Arayüz testinde geri tuşunun olmaması ve pencerenin yeniden boyutlandırmaya uyum sağlamaması (duyarlı olmama) kullanılabilirlik hatası olarak bulunmuştur.
- 4. sunum (tek kişi): mobil günlük (diary) uygulaması, mobil emülatörde test.
  - Fonksiyonel, arayüz, performans ve uyumluluk testleri yapılmıştır. Bulunan sorunlar (ekrandan, 01:00:00): fotoğraf eklendikten sonra onay mesajı gösterilmemesi, takvimde giriş yapılan günlerin işaretlenmemesi, çıkış işlevinin düzgün çalışmaması.
- 5. sunum: depo takip yönetim sistemi (C#).
  - SRS içeriği (ekrandan, 01:05:00): giriş (amaç, kapsam, referanslar), genel açıklama (ürün işlevleri, kullanıcı özellikleri, kısıtlar, varsayımlar), özel gereksinimler (dış arabirim, işlevsel olmayan gereksinimler: performans, güvenilirlik, güvenlik), analiz modelleri (aktivite ve kullanım durumu diyagramları).
  - Test planında test edilecek öğeler (test kapsamı), üç dereceli hata raporlama (ekrandan, 01:10:00) ve dört test tamamlama kriteri yer alır.
- 6. sunum (tek kişi): Swift ile yazılmış Splash sözdizimi renklendirici (syntax highlighter) kütüphanesi.
  - Swift kodunu belirteçlere (token) ayırıp türüne göre renklendirir ve HTML ya da görüntü çıktısı üretir. Esnek, hızlı ve hafif olması tam doğruluktan ve yüksek performanstan önce tutulmuştur (ekrandan, 01:25:00).
  - XCTest ile her belirteç türü için birim testi (yorum, çok satırlı yorum, string, ondalık sayı vb.), birlikte kullanımlar için bütünsel test ve `self.measure` ile performans testi yazılmıştır (ekrandan, 01:30:00). Yaklaşık 6000 satırlık girdide CPU kullanımı %95'in üzerine çıkmıştır.
- 7. sunum: Unity ile yazılmış labirent tipi mobil oyun (C#).
  - Unity Test Framework'te Edit Mode ve Play Mode olmak üzere iki test türü vardır; puan, düşman öldürme, altın toplama, hız iksiri gibi fonksiyonlar Edit Mode birim testleriyle sınanmıştır (ekrandan, 01:45:00).
  - Arayüz, giriş yöntemi (dokunmatik joystick ve klavye), ekran yönü, öğrenilebilirlik (oyunu hiç bilmeyen birine oynatma) testleri yapılmıştır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yapılan işin raporlanması
  - Hoca, iş hayatında da yapılan işin ne kadar iyi olursa olsun düzgün raporlanması gerektiğini, yapılan farkın farkında olunması ve bunun yazıyla gösterilmesi gerektiğini vurgular. Raporu olmayan bir sunumda yapılanları sözlü olarak "şu testleri yaptım, şu hataları buldum" diye özetlemeyi ister.
- Test sonuç raporu
  - Sonuç raporunda bir sonuç tablosu ve istatistik (kaç test, kaçı geçti, kaç hata bulundu) verilmesi beklenir; yalnız "her şey çalıştı" demek yeterli değildir.
- Birim testinin çalıştırılarak gösterilmesi
  - Rapordaki test açıklamaları yeterli sayılmaz; testin kodunun gösterilmesi ve geliştirme ortamında çalıştırılması istenir.
- Test tamamlama kriteri ve test kapsamı
  - Test planında testin ne zaman tamamlanmış sayılacağı ve yazılımın hangi bölümlerinin test edildiği (test coverage) açıkça yazılmalıdır.
- Gereksinim analizinin bu çalışma için yapılması
  - Hoca, test edilen yazılımın gereksinim analizinin bu proje kapsamında yazılmasını bekler; test durumları gereksinimlerden türetilir.

## Kısa Tekrar Notları

- Test proje belgeleri: SRS, test planı, test tasarımı (test durumları), test sonuç raporu.
- Kullanım durumu tablosu: ad, tetikleyici, ön koşul, temel akış, alternatif akışlar, son koşul.
- Test durumu: kimlik, başlık, açıklama, test verisi, ön koşul, adımlar, beklenen sonuç, son koşul.
- Test türleri: birim, entegrasyon, fonksiyonel (sistem), kullanılabilirlik, performans/yük, güvenlik, uyumluluk, kullanıcı (kabul) testi.
- Hata derecelendirme: 1. derece (sistemi doğrudan etkileyen, acil), 2. derece (işlevin bir kısmını engelleyen, önemli), 3. derece (görsel/arayüz hatası).
- Test verisi seçilirken gerçekçi girdiler ve uç noktalar (sınır değerler) birlikte düşünülür.
- Performans testi araçları: NetBeans Profiler, Xcode Instruments, XCTest `self.measure`; ölçülenler CPU, bellek, çöp toplama, iş parçacığı sayısı, ortalama süre.
- Test tamamlama kriterleri: planlanan test faaliyetlerinin yapılması, test durumlarının başarıyla sonuçlanması, bulunan hataların çözülmesi, faaliyetlerin raporlanması.
- Raporlama, testin kendisi kadar önemlidir.

## Detaylı Açıklamalar

- Kullanım durumu spesifikasyonu ve test durumu
  - Kütüphane sisteminin SRS'inde her gereksinim bir kullanım durumu tablosuyla açıklanmıştır. "Search a Book" durumunda tetikleyici kullanıcının kitap arama seçeneğini seçmesi, ön koşul memur ya da kütüphanecinin giriş yapmış olması, temel akış arama ölçütünün (başlık, konu, yazar) girilmesi, sistemin aramayı başlatması, eşleşen kitapları listelemesi ve ayrıntıyı göstermesidir; son koşul eşleşen kitap listesinin gösterilmesidir (ekrandan, 00:10:00). Bu tablolar fonksiyonel test durumlarının kaynağıdır: her temel ve alternatif akış bir test durumuna dönüşebilir.
  - Birim test durumu örneği (ekrandan, 00:20:00): "Verify New Book Not Issued" testinde ön koşul olarak `setUp` metodu bir Book nesnesini ödünç verilmemiş (issued = false) durumda oluşturur; adımlar nesneyi oluşturmak ve ödünç durumunu okumaktır; beklenen sonuç durumun false olmasıdır. İkinci test durumu durumu true yapıp doğrular. Test verisi olarak genel adlar (örneğin "Book1", "Subject1") kullanılmıştır.
- Birim testi kodu yapısı
  - JUnit testlerinde `@Test` ile işaretli metotlar bir nesne oluşturur, metodu çağırır ve sonucu `assertEquals`, `assertTrue`, `assertFalse`, `assertNotNull` ile beklenen değerle karşılaştırır. Bankacılık uygulamasında geçersiz kullanıcı adı ve parolayla giriş fonksiyonunun false döndürmesi `assertFalse` ile, eklenen müşterinin kimlik numarasıyla sorgulandığında aynı adın dönmesi `assertEquals` ile doğrulanmıştır (ekrandan, 00:35:00). Silinen müşteri sorgulandığında boş veri dönmesi beklenir.
  - Çarpım tablosu programında önce bir ebeveyn, ona bağlı bir çocuk ve alıştırmalar eklenir; çocuk ebeveyne bağlı olduğu için ebeveyn eklenmeden çocuk eklenemez. Beklenen değer ile fonksiyonun döndürdüğü değer `assertEquals(expected, actual)` ile karşılaştırılır (ekrandan, 00:50:00).
  - Unity testinde Arrange-Act-Assert düzeni görülür (ekrandan, 01:45:00): puan 0'a ayarlanır, 10 eklenir, `Assert.AreEqual(10, gameManager.score)` ile doğrulanır; düşman öldürüldüğünde puanın 200, altın toplandığında 10 olması beklenir.
- Hata yönetimi
  - Bankacılık grubunun hata sınıflaması (ekrandan, 00:30:00): 1. derece hatalar (ACİL) sistemin genel çalışmasını doğrudan etkileyen kritik hatalardır; 2. derece hatalar (ÖNEMLİ) genel çalışmayı etkilemeyen ama işlevsel olarak bazı kısımların çalışmasını engelleyen hatalardır; 3. derece hatalar (HATA) çalışmayı engellemeyen, görsel yönden ortaya çıkan hatalardır. Depo sistemi grubu da benzer üç dereceli sınıflama yapmıştır (ekrandan, 01:10:00).
- Performans testi
  - Çarpım tablosu programında NetBeans Profiler ile CPU, bellek, çöp toplama ve iş parçacığı sayısı izlenmiştir. Yük altında CPU kullanımı en çok yaklaşık %15, ortalama %2,5 civarında ölçülmüş; 13 iş parçacığı kullanılmıştır. <!-- BELİRSİZ: bellek değeri altyazıda "117 GB" olarak geçiyor; büyük olasılıkla MB, karede doğrulanamadı -->
  - Splash kütüphanesinde XCTest'in `self.measure` bloğu içine konan kod yaklaşık 10 kez çalıştırılıp ortalama süre verilir; Xcode Instruments ile CPU, bellek ve iş parçacığı kullanımı görülür. Yaklaşık 5000 satır ortalama 5 saniyede işlenmiş, CPU %95-98'e çıkmıştır. Sunumu yapan öğrenci sözdizimi renklendiricinin doğrusal karmaşıklıkta olması gerekirken algoritmanın büyük olasılıkla doğrusaldan kötü (öğrenciye göre üstel) davrandığını söyler.
  - Kütüphane yazılımının hedefi kısa kod parçaları (blog yazıları) olduğundan, performans gereksinimi bu kullanım bağlamına göre değerlendirilir: SRS'de girdinin çoğunlukla 100 satırdan kısa olacağı varsayılmıştır (ekrandan, 01:25:00).
- Test kapsamı
  - Hoca, Splash sunumunda yazılımın bütün özelliklerinin mi yoksa belli bölümlerinin mi test edildiğini sorar. Cevap, dile yeni eklenen bazı belirteç türlerinin testlere girmediğidir; bu, test kapsamının raporda açıkça belirtilmesi gereken bir sınırıdır.
- Kullanılabilirlik ve uyumluluk testi
  - Oyun projesinde oyunu hiç bilmeyen bir kişiye bilgi verilmeden oynatılarak öğrenilebilirlik ölçülmüştür. Ekran yönü testinde masaüstü düzenleyicideki görünümle telefondaki görünüm karşılaştırılmış, küçük ekranlarda düğme ve yazıların küçük kaldığı görülmüştür.
  - Unity'nin bazı motor fonksiyonları doğrudan çağrılamadığı için birim testiyle sınanamamış, oynanış testiyle denetlenmiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
