# Ders 3 Çalışma Özeti

## Genel Konular

- Bu derste konu anlatımı yoktur. Gruplar ve tek başına çalışan öğrenciler dönem projelerinin yazılım kalite ve test sunumlarını yapar.
  - Sunumların çoğu aynı iskeleti izler: test edilen yazılımın tanıtımı, yazılım gereksinim spesifikasyonu (SRS), test planı (strateji, doğrulama yöntemleri, tamamlanma kriterleri, test edilecek modüller), birim, bütünleme (entegrasyon) ve sistem testleri, varsa performans ve yük testleri, test sonuç raporu.
  - Hoca her sunumda en az bir birim testinin geliştirme ortamında çalıştırılarak gösterilmesini ister; performans testi yapıldıysa hangi araçla ve nasıl yapıldığını sorar.
- 1. grup: geçici dosya yükleme servisi (Go arka uç, HTML/CSS/JavaScript arayüz, Redis önbellek).
  - Dosya yüklenince 8 haneli bir kod üretilir; dosya bu kodla 1 dakika içinde indirilebilir, sonra silinir.
  - Test planı (ekrandan, 00:35:00): açık kutu kapsamında birim, entegrasyon ve regresyon testleri; onaylama testi kapsamında uçtan uca (E2E) test; son olarak performans testi.
  - Birim test modülleri (ekrandan, 00:35:00): rastgele belirli uzunlukta rakam dizisi üretme, önbelleğe veri yazma, önbellekten veri getirme, sınırlı ömürlü veri yazma, yapılandırma dosyası doğrulama. Entegrasyon test modülleri: önbellek servisine bağlanma; önbellek servisine yazma, okuma, silme; işletim sistemine dosya yazma ve dosya okuma.
  - Regresyon testi: önceki sürümde kabul edilen çalıştırılabilir dosyalar ve 10 MB'tan büyük dosyalar yeni sürümde reddedildiği için bütün testler yeniden koşulmuştur.
  - Testler Go'nun yerleşik `testing` kütüphanesiyle yazılmıştır; adı `Test` ile başlayan fonksiyonlar test olarak tanınır.
  - Yük testi Apache Benchmark (`ab`) ile yapılmıştır: 100 eş zamanlı istemciyle 10.000 istek 0,419 saniyede tamamlanmıştır (ekrandan, 00:45:00).
- 2. grup: WebRTC tabanlı görüntülü arama asistanı (yönetici, çalışan ve müşteri rolleri; görüşme istatistiklerinin yöneticiye raporlanması).
  - Kullanım senaryosunda ana akış ve alternatif akışlar ayrılmıştır (KVKK açık rıza onaylanmazsa görüşme başlamaz; bağlantı koparsa yeniden bağlanılır).
  - Doğrulama yöntemleri: inceleme, gösterim (yöntem), test ve analiz. Hatalar üç derecede sınıflanmıştır: sistemi doğrudan etkileyen, işlevi etkileyen ve görsel hatalar. Hata bildirim formu ve hata yaşam döngüsü (bildirildi, değerlendirmede, atandı, kapatıldı) tanımlanmıştır.
  - Test durumları gereksinim tabanlı yaklaşımla ve kara kutu yöntemiyle yazılmış; pozitif ve negatif test durumları oluşturulmuş; eşdeğer girdili gereksiz test durumlarından kaçınılmış; test durumları ile gereksinimler arasında çift yönlü izlenebilirlik kurulmuştur (ekrandan, 01:00:00).
  - Arka uç birim testleri xUnit ve Moq ile (C#/.NET, `dotnet test` ile beş test), ön uç testleri Jest ve Karma ile yapılmıştır.
- 3. grup: açık kaynak bir çevrim içi eğitim sitesi (Next.js ön uç, NestJS arka uç).
  - Birim testleri Jest ile, entegrasyon ve sistem testleri Jest ile birlikte Supertest kütüphanesiyle; arayüz testi Python ve Selenium ile; ön uç performansı Lighthouse ve GTmetrix ile; arka uç yük testi Apache JMeter ile yapılmıştır.
  - Birim testlerinde dönen verinin içeriği, entegrasyon/sistem testlerinde dönen HTTP durum kodu (200, 400, 403 vb.) kontrol edilmiştir.
  - Selenium testi (ekrandan, 01:25:00): sayfanın arka plan rengi okunur, karanlık mod düğmesine tıklanır, yeni rengin beklenen renk olduğu `assert` ile doğrulanır.
  - JMeter ile 10, 50, 100, 400 ve 800 eş zamanlı kullanıcı denenmiş; kullanıcı arttıkça ortalama yanıt süresi ve hata oranı artmış, Apdex puanı düşmüştür.
- 4. sunum (tek kişi): kütüphane yönetim sistemi (Java Spring Boot).
  - Yazar, kitap, kategori, yayıncı ve kullanıcı modülleri için JUnit ile 26 birim testi yazılmıştır. Sistem testi raporda planlanmış ama kod olarak yazılmamıştır; tarayıcının performans aracıyla basit ölçümler yapılmıştır.
- 5. grup: açık kaynak bir öğrenci ders kayıt yönetimi uygulaması (Java Spring Boot).
  - Birim testleri JUnit ve Mockito ile; kod kapsamı ve kalite metrikleri SonarQube ile ölçülmüştür. Kullanıcı, iş akışı ve arayüz testleri elle yapılmıştır.
  - SonarQube dosya bazında satır kapsamını ve koşul (dal) kapsamını gösterir; güvenilirlik (reliability) puanını bulunan hataların önemine göre A'dan aşağı doğru verir.
- 6. grup: çevrim içi tarif defteri (Angular).
  - Davranış güdümlü geliştirme (BDD) yaklaşımı ve gri kutu testi (hem saydam hem kara kutu) uygulanmıştır. Birim testleri Angular'ın test altyapısıyla (Karma ve Jasmine, `ng test`) yazılmıştır.
  - Kritik ve ölümcül hatalar testi durdurur; büyük, orta ve küçük hatalarda test akışı sürer. Kullanıcı testinde iki işlevsel hata bulunmuştur (tarif silinememesi; kaydetmeden verinin silinmesi).
- 7. sunum (tek kişi): depo stok yönetimi (C#).
  - Gereksinimler, kullanıcı testi ve birim testi kodu slaytta gösterilmiş; performans testi işletim sisteminin kaynak izleme aracıyla yapılmıştır.
- 8. grup: kalori ve besin değerine göre yemek önerisi yapan diyet planlama uygulaması.
  - Yalnız elle arayüz testi yapılmıştır; menü planlamada dışlanan malzemeye göre öneri verilmesi gerekirken uygulamanın hata verdiği bulunmuştur. Birim ve sistem testi yoktur.
- 9. grup (iki kişi): Unreal Engine 5 Blueprint ile yazılmış açık dünya oyunu.
  - Birim testi (can yenileme fonksiyonu), entegrasyon testi (saldırı animasyonu, veri tablosundan nesne çekme, düşman ganimetlerinin envantere eklenmesi), sistem testi (FPS'nin 30'un üzerinde kalması). Testler motorun Session Frontend otomasyon aracıyla koşulmuştur.
- 10. sunum (tek kişi): bir iş zekâsı aracının test planı (Vue ön uç).
  - Fonksiyon testinde her fonksiyon uygun, uygunsuz ve sınır (edge case) verilerle çalıştırılır; performans testinde sahte veri büyütülür; erişim kontrolü testinde normal kullanıcının yönetici içeriğini görememesi denetlenir (ekrandan, 02:45:00). Bileşen testleri için Vue'nun test kütüphanesi denenmiştir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Test sonucu bir tabloyla raporlanmalıdır.
  - Hoca ilk gruba sonuç raporunun yalnız ekran çıktılarından oluşmaması, hangi tür testlerin yapıldığını ve kaç hata çıktığını gösteren bir sonuç tablosu da içermesi gerektiğini söyler.
- Birim testi çalıştırılarak gösterilmelidir; slaytta kod göstermek yetmez.
  - Her gruptan bir birim testi örneğinin çalıştırılması istenir; birim ve sistem testi olmayan gruplara bu eksik ayrıca sorulur.
- Performans testi için kullanılan araç ve ortam açıkça belirtilmelidir.
  - Hoca performans tablosundaki sonuçların hangi araçla elde edildiğini sorar. JMeter gibi açık kaynak araçları, araç kullanmayan arkadaşları da görsün diye özellikle çalıştırtır.
- Kod kapsamı (coverage) ve güvenilirlik (reliability) teoride görülen kavramlardır.
  - Hoca SonarQube kullanan öğrenciden coverage kavramını arkadaşlarına anlatmasını ister ve güvenilirliğin programın hata oranıyla, sonuçlarına ne kadar güvenilebileceğiyle ilgili olduğunu belirtir.
- Kullanıcı testi bağımsız kişilerle yapılmalıdır.
  - Oyun projesinde hoca, oyunun grup dışından birine oynatılarak test edilmesinin daha iyi olacağını söyler. Elle yapılan arayüz testinde de testin otomatikleştirilip otomatikleştirilmediğini sorar.

## Kısa Tekrar Notları

- Test planı: strateji, doğrulama yöntemleri (inceleme, gösterim, test, analiz), tamamlanma kriterleri, test edilecek modüller, test ortamı, sorumluluklar, takvim ve risk yönetimi.
- Tamamlanma kriterleri: planlanan yazılım, sistem ve kabul testleri yapılmış; bütün test durumları başarıyla sonuçlanmış; bulunan 1., 2. ve 3. derece hataların tamamı çözülmüş; bütün test faaliyetleri raporlanmış olmalıdır.
- Hata derecelendirme: sistemi doğrudan etkileyen (1.), işlevi etkileyen (2.) ve görsel (3.) hatalar.
- Gereksinim tabanlı test: her test durumu bir gereksinime bağlanır; çift yönlü izlenebilirlikle başarısız bir testin hangi gereksinimi karşılamadığı hemen görülür.
- Pozitif test beklenen girdilerle, negatif test kabul edilmeyen girdilerle yazılımın davranışını sınar.
- Regresyon testi: değişiklikten sonra eski testlerin yeniden koşulması.
- Satır kapsamı ile koşul kapsamı farklıdır: bir `if` satırı çalışmış olsa bile yalnız `true` dalı denenmişse koşul kapsamı eksiktir.
- Yük testi araçları: Apache Benchmark (istek sayısı `-n`, eş zamanlılık `-c`), Apache JMeter (iş parçacığı sayısı, artış süresi, test süresi; HTML rapor, Apdex).
- Araçlar: Go `testing`, xUnit/Moq, JUnit/Mockito, Jest/Supertest, Karma/Jasmine, Selenium, Lighthouse/GTmetrix, SonarQube, Unreal Session Frontend.

## Detaylı Açıklamalar

- Birim, entegrasyon ve sistem testi ayrımı sunumlarda somut örneklerle görülür. İlk grubun rastgele kod üreten fonksiyon testi bir birim testidir: test ortamı yalnız uygulama sunucusudur, dışarıdan gelen istekten bağımsızdır; teste uzunluk verilir (örneğin 16) ve çıktının o uzunlukta bir rakam dizisi olması beklenir. İşletim sistemine dosya yazma ve okuma testinde test alanı uygulama sunucusu ile işletim sistemidir, bu yüzden entegrasyon testidir (ekrandan, 00:40:00). Uçtan uca testte yerel bir dosya okunur, çalışan sunucunun yükleme uç noktasına çok parçalı form olarak gönderilir, yanıt 200 ise gövdedeki 8 haneli kod okunur; test uygulamanın içini bilmeden yalnız uç noktayı kullanır.
- Üçüncü grup birim testlerinde dönen nesnenin içeriğini, entegrasyon ve sistem testlerinde ise dönen durum kodunu kontrol eder. Örneğin normal kullanıcı rolüyle kurs oluşturma isteği yetki hatası döndürmelidir. Silme testinde önce yeni bir kayıt oluşturulup sonra o kayıt silinir; böylece veritabanındaki gerçek veri kaybolmaz ve oturum açma, kullanıcı ve kurs modülleri birlikte sınanmış olur (ekrandan, 01:20:00).
- JMeter sonuçları kullanıcı sayısı arttıkça sistemin nasıl bozulduğunu gösterir: 10 kullanıcıda Apdex yaklaşık 0,977 ve ortalama yanıt yaklaşık 364 ms, hata yok; 100 kullanıcıda Apdex yaklaşık 0,3 ve ortalama yaklaşık 1700 ms; 400 kullanıcıda yaklaşık %8, 800 kullanıcıda yaklaşık %60 hata oranı ve yaklaşık 15 saniyelik ortalama yanıt. Apdex, yanıt sürelerinden kullanıcı memnuniyetini özetleyen açık bir standarttır.
- SonarQube gösteriminde bir denetleyici sınıfın satır kapsamı %97'dir. Coverage, kodun ne kadarının testlerle çalıştırıldığını ölçer; çalışan satır kapsanmış sayılır, ama bir satırda birden fazla koşul varsa her koşulun hem doğru hem yanlış durumu denenmeden %100 kapsama ulaşılmaz. Aynı araç iki önemli (major) hata bulduğu için güvenilirlik puanını C'ye düşürmüştür.
- Oyun projesindeki 3 numaralı test durumu (ekrandan, 02:40:00) iyi bir test durumu şablonudur: test kimliği, test tipi (entegrasyon), amaç (düşmanın doğru ganimetleri düşürmesi ve bunların envantere eklenmesi), başarı kriterleri, başarısızlık kriterleri (yanlış ganimet, hiç ganimet düşmemesi, envantere eklenmeme) ve test prosedürü.

<!-- BELİRSİZ: Apache Benchmark çıktısında (ekrandan, 00:45:00) bütün 10.000 yanıt "Non-2xx" olarak görünüyor; derste bu konuşulmadı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
