# Ders 3 Genişletilmiş Notu: Dönem Projesi Test Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yapısı ve hocanın beklentileri
- 2. Geçici dosya yükleme servisi: Go testleri, regresyon ve Apache Benchmark
- 3. Görüntülü arama asistanı: test planı, hata yönetimi ve izlenebilirlik
- 4. Açık kaynak eğitim sitesi: Jest, Supertest, Selenium ve JMeter
- 5. Kütüphane yönetim sistemi: JUnit ile birim testleri
- 6. Öğrenci ders kayıt uygulaması: SonarQube, kapsam ve güvenilirlik
- 7. Çevrim içi tarif defteri: BDD, gri kutu ve hata önceliği
- 8. Depo stok yönetimi ve diyet planlama uygulaması
- 9. Unreal Engine oyunu: oyun yazılımında birim, entegrasyon ve sistem testi
- 10. İş zekâsı aracı için test planı
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yapısı ve hocanın beklentileri

Bu derste konu anlatımı yapılmaz. Gruplar ve tek başına çalışan öğrenciler dönem boyunca hazırladıkları yazılım kalite ve test projelerini sunar. Toplam on sunum yapılır. Sunumların çoğu benzer bir iskeleti izler:

- Test edilen yazılımın tanıtımı ve canlı gösterimi.
- Yazılım gereksinim spesifikasyonu (SRS): amaç, kapsam, ürün perspektifi, kullanıcı özellikleri, fonksiyonel ve fonksiyonel olmayan gereksinimler, kullanım senaryoları.
- Test planı: test stratejisi, doğrulama yöntemleri, testlerin tamamlanma kriterleri, test edilecek modüller, test ortamı, sorumluluklar, takvim, risk yönetimi.
- Test gerçekleme: birim, entegrasyon (bütünleme) ve sistem testleri; varsa performans, yük, uyumluluk ve güvenlik testleri.
- Test sonuç raporu.

Hoca sunumlar sırasında hep aynı soruları sorar: testleri hangi araçla yaptınız, birim testi nasıl çalıştırdınız, performans testinin sonuçlarını hangi araçtan aldınız. Slaytta test kodunu göstermek yeterli sayılmaz; her gruptan en az bir birim testinin geliştirme ortamında ya da terminalde çalıştırılması istenir. Hoca "bir tane örnek görmem yeterli" diyerek her test türünden tek bir çalıştırma görmek ister.

## 2. Geçici dosya yükleme servisi: Go testleri, regresyon ve Apache Benchmark

### 2.1 Yazılım ve gereksinimler

İlk grup, bir eğitim platformunda kullanılan geçici dosya yükleme servisini test eder. Kullanıcı arayüzden bir dosya seçip yükler, sistem 8 haneli bir kod üretir. Bu kod 1 dakika geçerlidir; kodu giren kişi dosyayı bu süre içinde indirebilir, süre dolunca dosya silinir. Arka uç Go diliyle, arayüz HTML, CSS ve JavaScript ile yazılmıştır; dosyalar Redis önbelleğinde tutulur. Uygulama tarayıcıda çalıştığı için işletim sisteminden bağımsızdır.

SRS'de (ekrandan, 00:30:00) fonksiyonel gereksinimler şunlardır: kullanıcı sisteme kaydolabilmeli, kullanıcı doğrulaması doğru yapılmalı, yüklenen dosya veri tabanına aktarılmalı, her dosya için uygun 8 haneli kod oluşturulmalı, bu kodu giren herkes ilgili dosyayı çekebilmeli, belirlenen süre dolunca dosya silinmeli. Kullanım senaryosu diyagramında (ekrandan, 00:35:00) istemci aktörü "Upload File" ve "Get File" kullanım durumlarına bağlıdır; ikisi de "Filesystem Operation" durumunu `<<include>>` ilişkisiyle içerir.

### 2.2 Test planı

Test planı (ekrandan, 00:35:00) şöyle özetlenir:

- Test stratejisi: açık kutu testleri kapsamında birim, entegrasyon ve regresyon testleri; onaylama testi kapsamında uçtan uca (E2E) test; son olarak performans testi.
- Doğrulama yöntemleri: inceleme (ekranların görsel incelenmesi), yöntem (zorunlu alanlar doldurulup işlemin tamamlanması), test (senaryolar üzerinde test) ve analiz (sonuçların beklenenle karşılaştırılıp raporlanması).
- Tamamlanma kriterleri: yazılım, sistem ve kabul testleri yapılmış; planlanan bütün senaryolar başarıyla sonuçlanmış; ortaya çıkan hataların tamamı çözülmüş olmalıdır.
- Birim test modülleri: rastgele belirli uzunlukta rakam dizisi üretme, önbelleğe veri yazma, önbellekten veri getirme, önbelleğe sınırlı ömürlü veri yazma, yapılandırma dosyası doğrulama.
- Entegrasyon test modülleri: önbellek servisine bağlanma; önbellek servisine yazma, okuma ve silme; işletim sistemine dosya yazma; işletim sisteminden dosya okuma.

Regresyon testi için şu durum anlatılır: ilk sürümde çalıştırılabilir dosyalar ve 10 MB'tan büyük dosyalar kabul ediliyordu. Bunlar sorun çıkardığı için yeni sürümde reddedilmeye başlandı; bu değişiklikten sonra bütün testler yeniden koşuldu. Regresyon testinin özü budur: bir değişiklik yapıldığında eski işlevlerin bozulmadığını görmek için önceki testler tekrar çalıştırılır.

### 2.3 Birim ve entegrasyon testleri

Testler Go'nun yerleşik `testing` kütüphanesiyle yazılmıştır. Go'da adı `Test` ile başlayan fonksiyon test olarak tanınır; `go test` komutu bütün testleri çalıştırır ve her testin geçip geçmediğini ve süresini yazar. Grup toplam 15 test yazdığını söyler.

Rastgele kod üretme testi bir birim testidir. Test alanı (test domain) yalnız uygulama sunucusudur; test dışarıdan gelen istekten bağımsızdır ve tek bir fonksiyonu çağırır. Teste bir uzunluk verilir (örneğin 16) ve çıktının tam o uzunlukta, 0-9 rakamlarından oluşan bir dizi olması beklenir; aksi durumda hata mesajı yazılır. Önbellek testlerinde verinin ömrü dolduktan sonra okunmaması gerektiği sınanır: ömür 1 dakika ya da test için birkaç saniye verilir, beklenir ve verinin artık gelmediği doğrulanır.

İşletim sistemiyle dosya yazma ve okuma testleri entegrasyon testidir, çünkü test alanı uygulama sunucusu ile işletim sistemidir. Slayttaki test durumu tablosu (ekrandan, 00:40:00):

| Alan | Açıklama |
|---|---|
| Test | OS Dosya Okuma |
| Test Türü | Entegrasyon Test |
| Test Domain | Uygulama Sunucusu, İşletim Sistemi |
| Test Adı | `TestReadFile` |
| Test Açıklama | `ReadFile` fonksiyonunun dosya okuma işleminin doğru bir şekilde yapıldığını test etmek |
| Test Amacı | Dosya okuma işleminin doğru bir şekilde yapılıp yapılmadığını kontrol etmek |
| Test Adımlar | Çalışma dizininin yolu, dosya varlığının kontrol edilmesi, dosyanın okunması |
| Test Girdileri | Dosya yolu, dosya adı |
| Test Çıktıları | Dosya varlığının kontrol edilmesi, dosyanın okunması |
| Test Ortamı | Mac M1 Pro - 16GB RAM - 512 SSD – go-testing built-in library |
| Hata Yönetimi | Servis metodunun hata döndürmesi durumunda test çıkış yapar ve onay dönmez |

Yanındaki sıra diyagramında uygulama işletim sistemine `ReadFile` çağrısı yapar, işletim sistemi dosyayı okur ve dosya içeriğini ya da hatayı döndürür. Terminal çıktısında `TestWriteFile` ve `TestReadFile` testlerinin ikisi de `PASS` olarak görünür.

### 2.4 Uçtan uca (sistem) testi

Uçtan uca test, uygulamanın içini bilmeden yalnız dış uç noktayı kullanır: "Bir dosya verdiğimde yükleyebiliyor muyum, yüklediğim dosyayı geri alabiliyor muyum?" Test adımları:

- Yerel bir dosya okunur ve bir arabelleğe (buffer) dönüştürülür.
- Bu arabellekle çok parçalı (multipart) bir form oluşturulur ve çalışan sunucunun yükleme uç noktasına HTTP POST isteği gönderilir.
- Yanıt durumu başarılıysa yanıt gövdesi okunur, bir yapıya dönüştürülür ve içindeki 8 haneli kod alınır.
- Durum başarılı değilse test hata verir; başarılıysa kod ekrana yazılır.

### 2.5 Yük testi: Apache Benchmark

Hoca performans ya da yük testi yapılıp yapılmadığını sorunca grup Apache Benchmark (`ab`) aracını gösterir. Komut (ekrandan, 00:45:00):

```text
ab -n 10000 -c 100 -T "multipart/form-data" -p test.txt http://node1:9090/api/v1/upload
```

Burada `-n` toplam istek sayısını, `-c` eş zamanlı istemci sayısını verir. Yani 100 kişi aynı anda gelip toplam 10.000 kez `test.txt` dosyasını yüklemeye çalışır. Çıktıdaki değerler (ekrandan, 00:45:00):

- Time taken for tests: 0.419 seconds
- Complete requests: 10000, Failed requests: 0
- Non-2xx responses: 10000
- Total transferred: 2240000 bytes, Total body sent: 1580000
- Requests per second: 23847.45 [#/sec] (mean)
- Time per request: 4.193 ms (mean); 0.042 ms (mean, across all concurrent requests)

Değerler birbirini tutar (python ile kontrol edildi): saniyedeki istek $10000 / 0{,}419 \approx 23866$ (araç süreyi daha hassas ölçtüğü için 23847 yazar); istek başına ortalama süre $100 \times 0{,}419 / 10000 = 4{,}19$ ms; bütün eş zamanlı istekler üzerinden $0{,}419 / 10000 \approx 0{,}042$ ms. Sunumda gönderilen toplam veri yaklaşık 1,5 MB gövde ve başlıklarla birlikte 2,2 MB civarı diye özetlenir.

> **Ders sonrası not:** Çıktıda 10.000 yanıtın tamamı "Non-2xx" olarak görünür. Bu, isteklerin büyük olasılıkla başarılı bir yükleme yanıtı (200) almadığını, sunucunun hata koduyla hızlıca döndüğünü gösterir. `ab -p` dosya içeriğini olduğu gibi gövde olarak gönderir, geçerli bir multipart sınırı (boundary) oluşturmaz. Bu yüzden 0,419 saniyelik süre büyük olasılıkla gerçek dosya yükleme performansını değil, hata yanıtı üretme hızını ölçmektedir. Yük testinde başarılı yanıt sayısı da mutlaka kontrol edilmelidir.

### 2.6 Hocanın sonuç raporu yorumu

Grup sonuç raporunda her testin açıklamasını ve ekran çıktılarını vermiştir. Hoca bunun yanında, planlanan testlerin özetini veren bir sonuç tablosu önerir: hangi tür testler yapıldı, kaç test koşuldu, kaç hata çıktı.

> **Hocanın vurgusu:** Sonuç raporu yalnız ekran çıktılarından oluşmamalı; yapılan test türlerini ve bulunan hata sayılarını gösteren bir tablo da içermelidir.

## 3. Görüntülü arama asistanı: test planı, hata yönetimi ve izlenebilirlik

### 3.1 Yazılım ve gereksinimler

İkinci grup, uzaktan çalışan şirketler için WebRTC tabanlı bir görüntülü arama asistanını test eder. Müşteri ile çalışan (müşteri temsilcisi) görüntülü görüşür; görüşme boyunca belirli aralıklarla kameranın açık olup olmadığı, yüzün görünüp görünmediği gibi istatistikler toplanır ve yöneticiye raporlanır. Üç kullanıcı rolü vardır: yönetici, çalışan ve müşteri.

Kullanım senaryosu ana ve alternatif akışlarla yazılmıştır:

- Ön koşul: müşteri şirketten destek talep eder.
- Ana akış: müşteri temsilcisi müşteriye özel bir görüşme tanımlar; bağlantı müşteriye SMS ya da e-postayla iletilir; müşteri bağlantıya tıklar ve KVKK açık rıza metnini kabul edince görüşmeye katılır; temsilci görüşmeyi sonlandırır; görüşme istatistikleri veri tabanına kaydedilir.
- Alternatif akışlar: açık rıza metni kabul edilmezse görüşme başlamaz; müşterinin bağlantısı koparsa yeniden bağlanmayı deneyebilir.
- Son koşul: görüşmenin istatistikleri kaydedilmiştir.

Fonksiyonel olmayan gereksinimler performans (sistem her zaman hizmete hazır olmalı, birden çok eş zamanlı görüşmeyi desteklemeli, arayüz yanıt süresi düşük olmalı), güvenilirlik (veri tabanı yedeklenebilmeli, değişiklikler anlık güncellenmeli), güvenlik (müşterinin ad, e-posta, telefon gibi bilgileri üçüncü kişilerle paylaşılmamalı), sürdürülebilirlik ve kullanılabilirlik (tutarlı ve kullanıcı dostu arayüz, geri gitme seçeneği) başlıkları altında toplanır.

### 3.2 Test planı

Test planında açık kutu testi yazılımın iç yapısına yönelik test, kara kutu testi iç yapıya bakmadan fonksiyonel gereksinimleri farklı girdi kombinasyonlarıyla sınayan test olarak tanımlanır. Konfigürasyon yönetimi de tanımlanır: bir yapılandırma öğesinin fiziksel ve işlevsel özelliklerini belirleyip belgelemek, değişiklikleri denetlemek, uygulama durumunu raporlamak ve gereksinimlere uygunluğunu doğrulamak için kullanılan teknik ve yönetsel yöntemler.

Dört modül belirlenmiştir: yönetici (admin), kimlik doğrulama, kullanıcı ve toplantı. Doğrulama dört aşamada yapılır:

- İnceleme: arayüzde gerekli alanların ve işlev düğmelerinin bulunup bulunmadığı kontrol edilir.
- Yöntem (gösterim): alanlara girdi verilip düğmeye basılınca arka uçtan doğru çıktının gelip gelmediğine bakılır.
- Test: çeşitli girdi kombinasyonları denenir.
- Analiz: sonuçlar raporlanır ve değerlendirilir.

Testlerin tamamlanma kriteri (ekrandan, 00:55:00): planlanmış yazılım, sistem ve kabul test faaliyetleri yapılmış; bütün test seviyelerindeki test durumları ve senaryoları başarıyla sonuçlanmış; ortaya çıkan 1., 2. ve 3. derece hataların tamamı çözülmüş; bütün seviyelerdeki test faaliyetleri raporlanmış olmalıdır.

### 3.3 Hata derecelendirme ve hata bildirim formu

Hatalar üç dereceye ayrılır:

- Birinci derece: sistemi doğrudan etkileyen hatalar.
- İkinci derece: sistemi doğrudan etkilemese de işlevsel yönden bazı fonksiyonları etkileyen hatalar.
- Üçüncü derece: çoğunlukla görsel hatalar.

Bulunan hataları kayıt altında tutmak için bir hata bildirim formu hazırlanmıştır. Formda hatanın adı, türü, tespit tarihi gibi bilgiler bulunur. Hatanın durumu yaşam döngüsü boyunca güncellenir: bildirildi, değerlendirmede, atandı; düzeltme doğrulanınca kapatıldı. Her test sonucu, test edilen programın sürümüyle birlikte sonuç raporuna yazılmıştır. Risk yönetim planında her riskin tanımı, etkisi, önlem stratejisi ve sorumlusu belirlenmiştir; örneğin gereksinimlerin belirlenmesi gecikirse test faaliyetleri de gecikir, bunu önlemek için müşteriyle iletişim sık tutulur.

### 3.4 Test durumlarının belirlenmesi ve izlenebilirlik

Test durumları belirlenirken şu ilkeler izlenmiştir (ekrandan, 01:00:00):

- Gereksinim tabanlı test yaklaşımı ve kara kutu test yöntemi kullanılmıştır.
- İşlevsel ve görsel ihtiyaçların doğrulanması gözetilmiştir.
- Eşdeğer girdi kullanan, aynı davranışla sonuçlanan farklı test durumları oluşturulmamaya çalışılmıştır.
- Beklenen veri girişlerini içeren pozitif test durumları yazılmıştır.
- Kabul edilmeyen veri girişlerinde yazılımın nasıl davranması gerektiğini sınayan negatif test durumları yazılmıştır.

Her test durumu ile ilgili gereksinim arasında çift yönlü izlenebilirlik kurulmuştur; test durumlarının koşulmasıyla ortaya çıkan sonuçlar arasında da çift yönlü izlenebilirlik vardır. Böylece başarısız bir test durumunun hangi gereksinimi karşılamadığı kolayca görülür.

> **Ek bilgi (derste anlatılmadı):** "Eşdeğer girdili test durumlarından kaçınmak" denklik sınıfı (equivalence partitioning) fikrine dayanır. Aynı sınıftaki girdilerin yazılımda aynı davranışı tetiklediği varsayılır; bu yüzden her sınıftan bir temsilci yeterlidir ve test sayısı gereksiz yere artmaz.

Kullanıcı testlerinden örnekler: gereksinim FR01'e karşılık gelen test durumunda kullanıcı e-posta ya da kullanıcı adı ve şifreyle oturum açar, giriş düğmesine bastıktan sonra başarı mesajını görür. İkinci test durumunda çalışan, kendisine atanmış bir görüşmeyi düzenler (tarih ya da katılımcı değiştirir) ve kaydedince işlem başarılı mesajını görür. Bir başka test durumunda çalışan yeni bir müşteri kaydı oluşturur.

### 3.5 Araçlar ve çalıştırma

Arka uç birim testleri için xUnit, ön uç birim testleri için Jest, kullanıcı arayüzü testi için Karma kullanılmıştır. Arka uç testleri C#/.NET ile yazılmış ve `dotnet test` komutuyla çalıştırılmıştır. Yönetici servisinin testlerinde (ekrandan, 01:05:00) `[Fact]` özniteliğiyle işaretli test metotları vardır; `Create_Should_ReturnAdmin_WithValidParams` testinde önce bir yönetici listesi hazırlanır (Arrange adımı), veri tabanı kümesi ve bağlamı Moq ile taklit edilir (`Mock<DbSet<Admin>>`, `Mock<AppDbContext>`). Bir başka test aynı kullanıcı adı varsa yönetici oluşturmanın hata fırlatmasını bekler. Kimlik doğrulama testleri doğru kullanıcı ve şifreyle girişi, yanlış kullanıcıyı ve hatalı parolayı sınar. Toplam beş arka uç testinin hepsi geçmiştir. Ön uçta ana sayfa bileşenindeki silme işlemi test edilmiştir.

Hoca performans testi tablosundaki sonuçların hangi araçla alındığını sorar; grup bir kısmını tarayıcının ölçüm araçlarıyla yaptığını ama aracı şu an gösteremediğini söyler. Hoca bunu not alır.

## 4. Açık kaynak eğitim sitesi: Jest, Supertest, Selenium ve JMeter

### 4.1 Yazılım ve test araçları

Üçüncü grup, ücretsiz kursların izlendiği açık kaynak bir eğitim sitesini test eder. Ön uç Next.js ile sunucu taraflı oluşturma (server side rendering) kullanılarak, arka uç Node.js üzerinde NestJS ile yazılmıştır. Kullanıcı rolleri öğrenci, öğretmen ve yöneticidir; bir kurs bölümlerden (section), bölüm videolardan oluşur. Testler sitenin ilk sürümünün arka ucu üzerinde yapılmıştır.

Kullanılan araçlar:

- Birim testleri: Jest.
- Entegrasyon ve sistem testleri: Jest ile birlikte Supertest.
- Arayüz testi: Python ve Selenium.
- Ön uç performansı: Chrome'daki Lighthouse ve GTmetrix.
- Arka uç yük testi: Apache JMeter.
- Uyumluluk: farklı tarayıcılarda çalışma.
- Güvenlik: kimlik doğrulama; normal kullanıcının yönetici ya da eğitmen yetkisi alamaması.

> **Ders sonrası not:** Sunumda Jest ile Supertest'in "aynı kütüphane, Supertest Jest'in alt kütüphanesi" olduğu söylenir. Supertest büyük olasılıkla ayrı bir HTTP test kütüphanesidir; Jest'e bağlı değildir, ama sık sık Jest'le birlikte kullanılır.

### 4.2 Test tasarımı

Test tasarımı slaytı (ekrandan, 01:20:00) şu kararları verir:

- Önce birim testleri yazılmıştır. Her modül için ayrı birim test dosyası oluşturulmuş, sistemin en küçük birimleri yani servis fonksiyonları test edilmiştir.
- Birim testlerinde genellikle CRUD işlemleri ve kimlik doğrulama servisi sınanmıştır. Test verisi veri tabanı tasarımına uygun hazırlanmış; tasarıma uymayan veriyle kayıt oluşturulunca hata dönüp dönmediği de test edilmiştir. Silme testinde veri tabanındaki gerçek bilgiyi kaybetmemek için önce yeni bir kayıt oluşturulmuş, sonra bu kayıt silinmiştir. Bu testlerde amaç dönen cevabın içeriğini ve doğruluğunu incelemektir.
- Entegrasyon testleri sistem testleriyle birlikte ele alınmıştır, çünkü bazı modüllerin test edilebilmesi için diğer modüllerin zaten çalışıyor olması gerekir. Aynı uçtan uca test dosyalarında hem birbirine bağımlı modüllerin hem de bütün sistemin birlikte çalışması sınanmıştır. Bu testlerde amaç sistemden dönen durum kodunu incelemektir.
- Her modülü merkezi bir test dosyasında toplamak yerine her modül için ayrı test dosyası açılmıştır.

Modül bazında: kimlik doğrulama modülünde giriş ve kayıt fonksiyonları, kullanıcı modülünde 8 fonksiyon, bölüm modülünde 7 fonksiyon (5'i yalnız bu modüle ait olduğu için birim testiyle), video modülünde 4 fonksiyon test edilmiştir. Birlikte çalışan fonksiyonlar entegrasyon ve sistem testlerinde, geri kalanlar birim testlerinde değerlendirilmiştir. Bölüm ve video arasındaki ilişki (her video bir bölüme, her bölüm bir kursa aittir) entegrasyon testleriyle sınanmıştır.

Çalıştırma gösteriminde normal kullanıcı rolüyle kurs oluşturma isteği yetki hatasıyla reddedilir. Silme testinde önce sisteme giriş yapılır, bir kurs oluşturulur, sonra silinir; böylece kimlik doğrulama, kullanıcı ve kurs modülleri birlikte sınanır.

> **Ders sonrası not:** Sunumda 403 kodu "unauthorized" diye açıklanır. 403 büyük olasılıkla kastedilen anlamda "Forbidden" (yetki yok, erişim yasak) demektir; "Unauthorized" 401 kodudur ve kimliği doğrulanmamış istek için kullanılır. Yönetici olmayan kullanıcının kurs oluşturamaması için 403 doğru koddur.

### 4.3 Selenium ile arayüz testi

Arayüz testinde sitenin sağ üstündeki karanlık mod düğmesinin çalışıp çalışmadığı sınanır. Python kodu (ekrandan, 01:25:00):

```python
def test_theme_color(options: webdriver.ChromeOptions, service: ChromiumService, url: str) -> None:
    driver = webdriver.Chrome(options=options, service=service)
    driver.get(url)

    body = driver.find_element(By.CSS_SELECTOR, "body")
    first_theme = body.get_attribute("style")

    if first_theme.find("rgb(255, 255, 255)") != -1:
        final_theme = "rgb(33, 33, 33)"
    else:
        final_theme = "rgb(255, 255, 255)"
    print("Background color before switch: ", first_theme)

    button = driver.find_element(By.CSS_SELECTOR, "input[name='darkModeChecker']")
    button.click()

    body = driver.find_element(By.CSS_SELECTOR, "body")
    last_theme = body.get_attribute("style")
    print("Background color after switch: ", last_theme)

    assert last_theme.find(final_theme) != -1
    print("test_theme_color passed")
    driver.close()
```

Test mantığı: sayfa yüklenir, `body` öğesinin stilinden ilk arka plan rengi okunur. İlk tema açık (beyaz, `rgb(255, 255, 255)`) ise beklenen son tema koyu (`rgb(33, 33, 33)`), değilse tersidir. Düğmeye tıklandıktan sonra yeni renk okunur ve beklenen renkle `assert` ile karşılaştırılır. Çıktıda renk beyazdan `rgb(33, 33, 33)`'e geçmiş ve test geçmiştir.

### 4.4 Performans testi: Lighthouse ve JMeter

Ön uç performansı düşük çıkmıştır; sebep sitedeki çok sayıda küçük resim ve video gibi büyük içeriklerdir. Sayfanın etkileşimli hale gelmesi yaklaşık 6,8 saniye sürmüş, betikler ana iş parçacığını uzun süre bloklamıştır.

Arka uç için JMeter ile kurs sayfası 10, 50, 100, 400 ve 800 eş zamanlı kullanıcıyla istenmiştir. Sunumda verilen sonuçlar:

| Eş zamanlı kullanıcı | Apdex | Ortalama yanıt | Hata |
|---|---|---|---|
| 10 | yaklaşık 0,977 | yaklaşık 364 ms | yok |
| 50 | biraz düşmüş | yaklaşık 700 ms | yok |
| 100 | yaklaşık 0,3 | yaklaşık 1700 ms (en çok 10 s) | birkaç istek |
| 400 | <!-- BELİRSİZ: değer söylenmedi --> | yaklaşık 6700 ms | yaklaşık %8 |
| 800 | kullanılamaz düzeyde | yaklaşık 15000 ms | yaklaşık %60 |

Grup Apdex'i web sitelerinin performansını değerlendirmek için kullanılan açık bir standart olarak tanıtır: yanıt sürelerine bakarak kullanıcının siteden ne kadar memnun kalacağını söyler. 10 kullanıcıda "mükemmel", 50 kullanıcıda daha düşük, 100 ve üzerinde "kabul edilemez" düzeydedir.

> **Ek bilgi (derste anlatılmadı):** Apdex puanı $\text{Apdex} = \dfrac{S + T/2}{N}$ ile hesaplanır. $S$ yanıt süresi eşik değerin ($T_h$) altında kalan "memnun" istek sayısı, $T$ eşiğin 4 katına kadar olan "tolere eden" istek sayısı, $N$ toplam istektir. JMeter HTML raporunda varsayılan eşikler büyük olasılıkla 500 ms ve 1500 ms'dir. Puan 0 ile 1 arasındadır; 1'e yakın olması iyidir.

JMeter'da test grafik arayüzle tanımlanır ve JMX dosyasına kaydedilir. Gösterilen örnekte iş parçacığı (kullanıcı) sayısı, artış süresi (ramp-up) ve test süresi (30 saniye) ayarlanır; test komut satırından çalıştırılıp HTML rapor üretilir. Raporda yanıt sürelerinin zamana göre değişimi, verim (throughput) ve gecikme grafikleri bulunur (ekrandan, 01:35:00).

> **Hocanın vurgusu:** Hoca JMeter'ın özellikle çalıştırılarak gösterilmesini istediğini, çünkü performans ya da sistem testinde araç kullanmayan grupların da bu açık kaynak araçları görmesini istediğini söyler.

## 5. Kütüphane yönetim sistemi: JUnit ile birim testleri

Dördüncü sunum tek kişiliktir. Kitapların, yazarların, yayıncıların ve kategorilerin yönetildiği bir web uygulaması Java Spring Boot ile yazılmıştır; kitaplar eklenip düzenlenip silinebilir, veriler CSV olarak indirilebilir. Beş modül vardır: yazar, kitap, kategori, yayıncı ve kullanıcı.

Doğrulama inceleme (inspection), gösterim (demonstration), test ve analiz adımlarıyla yapılır. Tamamlanma kriterleri önceki gruplarınkine benzer: yazılım, sistem ve kabul testleri yapılmış, bütün test durumları başarılı, 1., 2. ve 3. derece hatalar çözülmüş ve süreç raporlanmış olmalıdır. Hata dereceleri bu projeye uyarlanır: birinci derece sistemin genel çalışmasını doğrudan etkiler, ikinci derece doğrudan etkilemez ama bazı işlevleri engeller, üçüncü derece yalnız görseldir.

JUnit ile 26 birim testi yazılmıştır; gösterimde "tüm kitapları bulma" testi çalıştırılır ve geçer. Hoca sistem testinin yapılıp yapılmadığını sorar; sistem testi yalnız raporda planlanmış, kod olarak yazılmamıştır. Tarayıcının performans sekmesiyle yapılan ölçümlerde işlemlerin çoğu bir saniyenin altında kalmış, yalnız betik çalıştırma kısmı iki saniyeyi geçmiştir. Hoca ayrıca gereksinim analizindeki her gereksinimin hangi test durumuyla karşılandığının karşılaştırıldığını ve bunun testler ayrı ayrı çalıştırılarak yapıldığını doğrular.

## 6. Öğrenci ders kayıt uygulaması: SonarQube, kapsam ve güvenilirlik

### 6.1 Yazılım ve test planı

Beşinci grup, açık kaynaklı bir öğrenci ders kayıt yönetimi uygulamasını test eder. Uygulama Java Spring Boot ile yazılmış basit bir CRUD uygulamasıdır: öğrenci ekleme, silme, düzenleme, öğrenciyi bir derse kaydetme, giriş ve çıkış. Hoca kodun açık olup olmadığını sorar; grup açık kaynaklı bir proje bulduklarını söyler.

Birim testleri JUnit ve Mockito ile yazılmıştır; öğrenci ve ders kaydı gibi sınıflar birim kabul edilip içindeki fonksiyonlar test edilmiştir. Kullanıcı testleri, iş akışı testleri (senaryolar üzerinden isteklerin doğru karşılanıp karşılanmadığı) ve arayüz testleri elle yapılmıştır. Test takvimi bir zaman çizelgesiyle verilmiştir: bileşen, sistem, kullanıcı, arayüz ve iş akışı testleri (ekrandan, 01:50:00).

### 6.2 SonarQube ile kod kapsamı

Testler çalıştırıldıktan sonra kapsam (coverage) sonuçları SonarQube'a yüklenir. SonarQube dosya bazında kapsamı gösterir; örneğin öğrenci denetleyici sınıfının kapsamı %97'dir. Hoca öğrenciden coverage kavramını arkadaşlarına anlatmasını ister. Öğrencinin açıklaması:

- Coverage, kodun ne kadarının testlerle çalıştırıldığını, yani testlerin kodu ne ölçüde kapsadığını gösterir.
- Bir satır çalıştırıldıysa o satır kapsanmış sayılır.
- Ama bir satırda koşul varsa, örneğin bir `if`, hem `true` hem `false` durumunun denenmesi gerekir. Yalnız `true` durumu test edilmişse SonarQube o satırda koşullardan yalnız birinin kapsandığını belirtir.
- Aynı satırda birden fazla durum oluşabildiği için %100 kapsama ulaşmak bunların hepsinin test edilmesini gerektirir.

Kapsanan satırlar yeşille gösterilir; araç genel kod ve yeni kod için ayrı yüzdeler verir.

> **Ek bilgi (derste anlatılmadı):** Bu açıklama satır (statement) kapsamı ile dal/koşul (branch/condition) kapsamı arasındaki farktır. Dal kapsamı her karar noktasının bütün çıkışlarının en az bir kez çalışmasını ister ve satır kapsamından daha güçlü bir ölçüttür: %100 dal kapsamı %100 satır kapsamını içerir, tersi geçerli değildir.

### 6.3 Güvenilirlik ve diğer metrikler

SonarQube ayrıca güvenilirlik (reliability) ve sürdürülebilirlik (maintainability) gibi metrikler verir. Bu projede iki hata bulunmuş, bunlar önemli (major) düzeyde olduğu için güvenilirlik puanı C'ye düşmüştür (A en yüksek, sonra B, C diye gider). Kod küçük olduğu için sürdürülebilirlik puanı yüksektir.

Hoca güvenilirliği şöyle özetler: güvenilirlik programın hata oranıyla, sonuçlarına ne kadar güvenilebileceğiyle ilgili bir özelliktir. Grup ayrıca Firefox'un profil araçlarıyla sayfa açılma ve ağdan veri getirme sürelerinin ölçülebileceğini gösterir.

## 7. Çevrim içi tarif defteri: BDD, gri kutu ve hata önceliği

### 7.1 Yazılım ve gereksinimler

Altıncı grup, kullanıcının tariflerini ve alışveriş listesini çevrim içi tuttuğu bir tarif defteri uygulamasını test eder (Angular, TypeScript, Bootstrap). Üç kullanım senaryosu vardır:

- Sisteme giriş: kullanıcı e-posta ve şifreyle kaydolur, sonra giriş yapar; kişisel bir defter olduğu için tarifler yalnız sahibine görünür. E-posta sistemde yoksa "e-posta bulunamadı", şifre yanlışsa "yanlış şifre" hatası verilir.
- Tarif ekleme ve silme: ad, malzemeler, görsel adresi ve tanımla tarif eklenir; tarif silinebilir.
- Alışveriş listesine ürün ekleme ve silme: ürün adı ve adediyle eklenir; liste temizlenebilir.

Fonksiyonel olmayan gereksinimler ölçeklenebilirlik, doğruluk, güvenlik (yetkisiz kişinin giriş yapamaması), hata bulma kolaylığı, etkinlik, kullanılabilirlik, esneklik ve taşınabilirlik başlıklarıyla verilir.

### 7.2 Test planı

Test edilen özellikler birim testi ve kullanıcı testidir. Birim testi kodu oluşturan birimlerin kullanıma hazır olduğunu, kullanıcı testi ürünün görevlerini ne ölçüde yerine getirdiğini gösterir. Sistem testi, bütünleme testi, performans, veri tabanı ilişkisi, kullanılabilirlik ve güvenilirlik testleri bilerek kapsam dışında bırakılmıştır. Proje kapsamında yalnız hataların tespiti yapılmış, çözümleri yapılmamıştır.

- Yaklaşım: davranış güdümlü geliştirme (Behavior Driven Development, BDD). Ürün sahibi ve geliştiriciler toplantıyla gereklilikleri belirler; bu gereklilikler hem kullanıcı testinde hem kod yazarken kullanılır.
- Test türü: gri kutu testi, yani hem saydam kutu hem kara kutu bakışı.
- Geçme/kalma kriteri: hata çözülmeyeceği için belirlenmemiştir; belirlenseydi ölümcül hatalar kalma kriteri olurdu.
- Hata önceliği: kritik ve ölümcül hatalarda test durdurulup rapor yazılır; büyük, orta ve küçük hatalarda test akışı sürer.

Grubun sorumluluk dağılımı slaytında (ekrandan, 02:10:00) birim testini, projenin kodunu yazmış olan kişinin üstlendiği, çünkü birim testi için koda hâkim olmanın gerektiği belirtilir; diğer roller için derste öğrenilen konuların ve dersin yardımcı kaynağı olan "Software Quality Engineering" kitabının faydalı olduğu yazılır.

### 7.3 Bulunan hatalar ve kara kutu testleri

Kullanıcı testinde iki işlevsel hata bulunmuştur:

- Tarif silinemiyor ve düzenlenemiyor: yönet düğmesine basıldığında silme seçeneğinin çıkması gerekirken çıkmıyor.
- Kaydetmeden veri siliniyor: bir veri seçilip silindiğinde, "kaydet" denmeden sayfa yeniden açıldığında verinin silinmiş olduğu görülüyor.

Kara kutu testlerinde hatalı girişte hatanın e-postada mı şifrede mi olduğunu bildiren uyarı, doğru bilgilerle başarılı giriş, yeni kullanıcı oluşturup giriş yapma, tarif ekleme ve alışveriş listesinde ürün güncelleme ve silme sınanmış; bunlar doğru çalışmıştır. Birim testleri Angular'ın yerleşik test altyapısıyla, Karma ve Jasmine kullanılarak yazılmıştır: `ng test` komutu her bileşenin ve servisin `spec` dosyasındaki testleri çalıştırır ve hangi testlerin başarısız olduğunu tarayıcıda gösterir. Hoca grubun kullanıcı testinde derste belirtilen formatı kullandığını olumlu bulur.

## 8. Depo stok yönetimi ve diyet planlama uygulaması

### 8.1 Depo stok yönetimi

Yedinci sunum tek kişiliktir: C# ile yazılmış bir depo stok yönetim sistemi. Ürün girişleri veri tabanında tutulur, giriş tarihleriyle son kullanma tarihi gibi kısıtlar izlenir, gerektiğinde rapor alınır. Hoca öğrenciden programı uzun uzun anlatmak yerine gereksinimleri ve bunlara göre test faaliyetlerini anlatmasını, kullanıcı testini "test sistematiğiyle" açıklamasını ister. Birim testi kodu slaytta gösterilir ama çalıştırılamaz. Performans testi işletim sisteminin kaynak izleme aracıyla, programın belirli bir sürede ne kadar bellek ve kaynak kullandığına bakılarak yapılmıştır.

### 8.2 Diyet planlama uygulaması

Sekizinci grup, kullanıcının girdiği kalori, protein, karbonhidrat ve yağ değerlerine ve diyet türüne (örneğin vegan, laktozsuz) göre yemek öneren bir uygulamayı test eder. Test stratejisi kullanım senaryoları üzerinden kurulmuştur (ekrandan, 02:30:00): kayıt ve giriş, yemek planlama, yemek organizasyonu, beslenme bilgisi takibi, tarif arama ve tavsiye. Test edilen üç ana özellik malzemeye göre arama, besin değerine göre öneri ve menü planlamadır. Menü planlamada kalori, diyet türü ve dışlanan malzeme girildiğinde öneri verilmesi gerekirken uygulamanın hata verdiği bulunmuştur.

Hoca grubun yalnız elle arayüz testi yaptığını, birim ve sistem testinin olmadığını tespit eder ve testin bir araçla otomatikleştirilip otomatikleştirilmediğini, yoksa girdilerin elle mi seçildiğini sorar; girdiler elle seçilmiştir.

## 9. Unreal Engine oyunu: oyun yazılımında birim, entegrasyon ve sistem testi

Dokuzuncu grup (iki kişi), Unreal Engine 5'in Blueprint görsel programlama modeliyle yazılmış açık dünya tarzı bir oyunu test eder. Oyunda savaş, büyü ve envanter gibi alt sistemler vardır; testler bu alt sistemlerin kendi içlerindeki ve birbirleriyle etkileşimleri üzerinedir. Yaklaşık 50 fonksiyonel gereksinim yazılmıştır; örneğin sistem, kullanıcının topladığı eşyaları görüntüleyip onlarla etkileşime geçebileceği bir envanter içermelidir. Fonksiyonel olmayan gereksinimlerden en önemlileri performans (beklenen kare hızı), güvenilirlik (oyunu kilitleyecek kod bulunmaması) ve desteklenebilirliktir (bakım kolaylığı).

Oyun yazılımında sistem oyuncu etkileşimiyle çalıştığı için testler oyuncu etkileşimine yönlendirilmiştir:

- Birim testi: en küçük birim olan fonksiyonlar, örneğin oyuncunun canını yenileyen fonksiyon.
- Entegrasyon testi: oyuncu saldırınca ilgili animasyonun oynatılması; nesnelerin saklandığı veri tablolarından verilerin doğru çekilmesi; düşman ganimetlerinin envantere eklenmesi.
- Sistem testi: ekran yenileme hızı (FPS). 30'un üzerindeki FPS değerleri ekranda titreme yaratmadığı için geçerli sayılır.

Test sonucu tahmini gereksinimlere göre yapılır: gereksinimi tam karşılayan test başarılı, kısmen ya da hiç karşılamayan başarısız sayılır. Örnek test durumu (ekrandan, 02:40:00):

| Alan | Açıklama |
|---|---|
| Test ID | Test3 |
| Test Tipi | Entegrasyon |
| Amacı | Kullanıcının bir düşmanı öldürmesi sonucunda düşmanın doğru ganimetleri düşürmesi ve kullanıcının düşen bu ganimetleri envanterine ekleyebilmesiyle ilgili kontrol. |
| Başarı kriterleri | Düşmanın düşürmesi gereken ganimetleri düşürmesi ve kullanıcının bu ganimetleri envanterine doğru bir şekilde ekleyebilmesi. |
| Başarısızlık kriterleri | Düşmanın düşürmemesi gereken bir ganimet düşürmesi, ganimet düşürmesi gerekirken hiç ganimet düşürmemesi veya düşen ganimetlerin kullanıcının envanterine eklenmemesi. |
| Test Prosedürü | Belirtilen test ortamında öncelikle düşmanın bulundurduğu ganimetler kayıt altına alınır ve sonrasında düşman öldürülür. Düşman öldürüldükten sonra düşen ganimetlerle kaydedilen ganimetler kontrol edilir. Eğer test bu aşamayı geçiyorsa bir sonraki aşamada ganimetlerin kullanıcı tarafından toplanması sağlanır ve kullanıcının envanteriyle kaydedilen ganimetler kıyaslanır. |

Testler motorun Session Frontend otomasyon aracıyla koşulmuştur; gösterilen test yaklaşık 0,7 saniyede başarıyla tamamlanır ve bütün testler başarılı çıkar. Performans sistem testinde çok sayıda dinamik nesne içeren bir arazide FPS sayacı 35 civarında görünür ve test geçer.

Hoca oyunun grup dışından birine oynatılıp oynatılmadığını sorar; oynatılmamıştır. Hoca böyle bir testin daha iyi olacağını söyler. Bu, kullanıcı testinin geliştiricilerden bağımsız kişilerle yapılmasının değerine işaret eder.

## 10. İş zekâsı aracı için test planı

Son sunum tek kişiliktir: bir iş zekâsı (business intelligence) aracı için test planı. Proje yazılmış ama testlere yeterince zaman kalmamıştır. Test planında (ekrandan, 02:45:00) şu başlıklar vardır:

- Fonksiyon testi: her fonksiyon uygun, uygunsuz ve sınır (edge case) verilerle çalıştırılır. Uygun ve sınır verilerde beklenen sonuç, uygunsuz veride hata mesajı ya da hata işleme oluşmalıdır. Tamamlanma kriteri bütün testlerin koşulmasıdır.
- Performans testi: sahte (mock) veri dosyaları büyütülerek sistem zorlanır. Araç çok sayıda eş zamanlı kullanıcıya göre değil, 8-9 tablonun birleştirildiği (join) ağır sorgulara göre sınanmalıdır. Tamamlanma kriteri bütün isteklerin başarıyla tamamlanmasıdır.
- Güvenlik ve erişim kontrolü testi: normal kullanıcının yöneticiye ayrılmış içeriği görememesi, yöneticinin bütün içeriği görebilmesi; her kullanıcının erişim ve izinlerinin farklı rollerle denenmesi.

Ön uç Vue ile yazıldığı için Vue'nun bileşen test kütüphanesi denenmiş; bir bileşenin tanımlı olup olmadığı ve verilen mesajın bileşenin HTML'inde görünüp görünmediği test edilmiştir. Uçtan uca testler için Cypress'e bakılmış, ancak kullanılan kütüphanelerin test kütüphanesiyle çakışması çözülemediği için ilerlenememiştir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:34:40): Gereksinim raporunda işlevsel ve işlevsel olmayan gereksinimleri nasıl oluşturdunuz?

> **Derste verilen cevap:** Proje büyük ölçüde hazır olduğu için önce kullanıcının dosyayı rahatça yükleyip geri çekebilmesi ve 1 dakikalık süre sınırı gibi işlevsel konular ele alınmış, işlevsel olmayan gereksinimlerde güvenlik ve veri tabanı gibi konular dikkate alınmıştır.

**Soru 2** (derste sözlü, 00:35:51): Test planında hangi testlerde hangi ortamları kullandınız? Go ile yazılmış yazılımın birim testini neyle yaptınız?

> **Derste verilen cevap:** Go'nun yerleşik `testing` kütüphanesi kullanılmıştır; bu kütüphane her testin ne kadar sürede çalıştığını ve çıktısını gösterir. Arayüz HTML, CSS ve JavaScript ile yazılmıştır.

**Soru 3** (derste sözlü, 00:43:04): Sistem testlerinizden performans ya da yük testi gibi bir şey yaptınız mı?

> **Derste verilen cevap:** Apache Benchmark ile 100 eş zamanlı istemciden toplam 10.000 yükleme isteği gönderilmiş ve süre ölçülmüştür (bkz. Bölüm 2.5 ve oradaki ders sonrası not).

**Soru 4** (derste sözlü, 01:56:24): Coverage kavramını arkadaşlarına anlatır mısın?

> **Derste verilen cevap:** Coverage kodun ne kadarının testlerle çalıştırıldığını gösterir. Çalıştırılan satır kapsanmış sayılır; ama koşullu bir satırda `if`'in hem `true` hem `false` durumu denenmelidir. Yalnız biri denenmişse araç o satırda koşulların yalnız birinin kapsandığını belirtir. %100 kapsama için bütün durumların test edilmesi gerekir.

**Soru 5** (derste sözlü, 01:58:11): SonarQube'un bulduğu hataya göre güvenilirlik (reliability) puanı nasıl belirlenir?

> **Derste verilen cevap:** Araç güvenilirliği A'dan başlayıp B, C diye derecelendirir. Bu projede iki önemli (major) hata bulunduğu için puan C'ye düşmüştür. Hoca güvenilirliğin programın hata oranıyla, sonuçlarına ne kadar güvenilebileceğiyle ilgili olduğunu ekler.

**Soru 6** (derste sözlü, 02:34:02): Arayüz testini bir sistemden yardım alarak otomatikleştirdiniz mi, yoksa girdileri kendiniz mi seçtiniz?

> **Derste verilen cevap:** Girdiler elle seçilmiştir; test otomatikleştirilmemiştir. Bu grubun birim ve sistem testi de yoktur.

**Soru 7** (derste sözlü, 02:41:13): Oyunu genel olarak test etmek için grup dışından birine oynattınız mı?

> **Derste verilen cevap:** Oynatılmamıştır. Hoca böyle bir kullanıcı testinin daha iyi olacağını söyler.

## Dersin Toparlaması

Bu derste on proje sunumu üzerinden yazılım test sürecinin uçtan uca nasıl uygulandığı görülür. Sunumlarda tekrar eden yapı dersin test sürecine bakışını özetler: önce gereksinimler (SRS) yazılır; test planında strateji, doğrulama yöntemleri (inceleme, gösterim, test, analiz), tamamlanma kriterleri, hata dereceleri ve modüller belirlenir; ardından birim, entegrasyon ve sistem testleri koşulur, performans ve yük testleriyle sistemin sınırları ölçülür ve sonuçlar raporlanır. Gereksinim tabanlı test ve çift yönlü izlenebilirlik, başarısız bir testin hangi gereksinimi karşılamadığını görmeyi sağlar.

Hocanın soruları dersin pratik beklentilerini gösterir: test kodu slaytta kalmamalı, çalıştırılmalıdır; performans sonuçlarının hangi araçla alındığı belli olmalıdır; sonuçlar tabloyla özetlenmelidir; kullanıcı testi bağımsız kişilerle yapılmalıdır. Kod kapsamı (satır ve koşul kapsamı) ile güvenilirlik metrikleri, teoride görülen kavramların SonarQube gibi araçlarda nasıl ölçüldüğünü gösterir. Go `testing`, xUnit, JUnit, Jest, Supertest, Karma/Jasmine, Selenium, Apache Benchmark, JMeter, Lighthouse ve SonarQube gibi araçlar farklı test düzeyleri için somut örnekler sunar.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
