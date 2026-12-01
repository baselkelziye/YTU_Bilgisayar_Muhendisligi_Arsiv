# Ders 5 Çalışma Özeti

## Genel Konular

- Dönem projesinde beklenen sistem geliştirme belgeleri (ekrandan, 00:10:00 ve 00:15:00)
  - Proje bir bilgi sisteminin analizi, tasarımı ve gerçekleştirilmesidir; ekip içinde müşteri, proje yöneticisi, sistem analisti, uygulama geliştirici gibi roller paylaşılır.
  - Gerçek müşteri bulmak zor olduğu için ekipten biri müşteri rolünü üstlenir; gereksinimleri çevresindeki gerçek sistemlere ya da internetteki benzer sistemlere bakarak aktarır.
  - Müşteri ile geliştirici arasındaki toplantı diyalogları (toplantı raporları) yazılır, spesifikasyon çıkarılır, sistem geliştirme aşamalara (milestone) bölünür: her aşamada sistemin hangi duruma ulaşacağı ve hangi süre sonunda ulaşılacağı belirlenir.
  - Yapısal yaklaşımda belgeler: toplantı raporları, ekip yapısı ve organizasyon şeması, Gantt diyagramı, veri akış diyagramları (taslak, 1. düzey, 2. düzey), yapı diyagramları, ER diyagramı; gerçekleştirmede fiziksel veri tabanı ve kod, testte müşteri değerlendirmesi.
  - Nesneye yönelik yaklaşımda: veri akış diyagramlarının yerini hiyerarşik use case diyagramları, yapı diyagramlarının yerini sequence diyagramları alır; analizde kavramsal UML sınıf diyagramı, tasarımda tam sınıf diyagramı kullanılır.
  - Diyagramlar "resim gibi" çizilmez; başka biri okuyunca altında yatan anlamı çıkarabilmeli, kurallarına uygun olmalıdır.
  - Dış dünyadan veri alınması gereken ama öğrencinin erişemediği kısımlar (banka, POS cihazı, algılayıcı gibi) için veriyi sağlıyormuş gibi davranan sanal servisler geliştirilebilir.
- Bilgi sistemi geliştirme yaşam döngüsünün (SDLC) tekrarı (ekrandan, 00:20:00 ve 00:25:00)
  - Aşamalar: proje planlama, analiz, tasarım, gerçekleştirme (implementasyon), destek (bakım).
  - Aşamalar sıralı ilerlese de örtüşür: analiz sırasında ek planlama aktiviteleri, tasarım sırasında ek analiz aktiviteleri yapılabilir; geri dönüşler olur.
  - Süreç modelleri (waterfall, spiral, prototip, Agile içinde XP ve Scrum) aynı işleri yapar; farkları adımların birbirini nasıl izlediği, kuralları ve risk analizi içerip içermediğidir.
  - Prototip modeli: waterfall adımları uzun sürdüğü için analiz ve tasarımın kolay oluşturulan bir araçla modellenip müşteriyle birlikte denenmesi.
- Aşamaların içeriği
  - Planlama: problemi tanımlama, fizibilite, iş zaman listesi, ekibin görevlendirilmesi, projenin değerlendirilmesi.
  - Analiz (ekrandan, 00:25:00): temel hedef yeni sistemin işlevsel gereksinimlerini ve bilgi ihtiyaçlarını anlamak ve belgelemektir ("ne?" sorusu). Bilgi toplama (interview, okuma, gözlem), gereksinimleri raporlar ve diyagramlarla tanımlama, gereksinim keşfi için prototip, gereksinimleri önceliklendirme, alternatif çözümleri üretme ve değerlendirme, yönetimle gözden geçirme.
  - Tasarım: çözümün nasıl gerçekleştirileceği ("nasıl?" sorusu); kullanıcı arayüzleri, veri tabanı, tasarım ayrıntıları için prototip, sistem kontrolleri.
  - Gerçekleştirme: yazılım bileşenlerinin yapılıp birleştirilmesi, doğrulama ve test, veri dönüşümü (eski sistemdeki sürekli verinin yeni veri tabanına aktarılması), eğitim, belgeleme ve kurulum (kurulum ayrı adım da sayılabilir).
  - Destek: hata düzeltme, anlam zenginleştirme, güncelleme (upgrade) şeklinde bakım.
- Proje yönetimi (ekrandan, 00:30:00)
  - Proje yöneticisi ekibin işleyişinden birinci derecede sorumludur; proje yönetimi, planlanan sonuca önceden belirlenmiş takvim ve bütçe içinde ulaşmak için insanları organize etmek ve yönlendirmektir.
  - İyi yönetici plan yapmayı, planı uygulamayı, sorunları önceden görüp sapmalara göre uyarlamayı bilir.
  - Müşteri (client) projeyi finanse eden, gözetim komitesi projeyi gözden geçirip yönlendiren, kullanıcı sistemi kullanacak olan kişi ya da gruptur.
  - Ekip büyüklüğü aşamaya göre değişir: planlamada az kişi, gerçekleştirmede (kod ve veri tabanı) en fazla kişi çalışır.
- Problem tanımı ve bağlam diyagramı örneği: müşteri destek sistemi
  - Problem tanımı: nasıl bir sistem istendiği, işletmeye faydaları ve hedefleri (sürekli sipariş alabilme, sipariş gönderimini koordine etme, pazar talebini tahmin için arşiv verisinin bakımı gibi).
  - Bağlam (context) diyagramı sistemi ortada tek kutu olarak, ilişkili varlıkları (banka, müşteri, pazarlama, kredi bürosu, satış, yönetim, gönderim) çevresinde gösterir. <!-- BELİRSİZ: diyagramın kendisi o anın karesinde yok; varlıklar altyazıdan alındı. -->
- Fizibilite türleri (ekrandan, 00:35:00)
  - Ekonomik (maliyet-fayda analizi), organizasyonel ve kültürel (ör. düşük bilgisayar okuryazarlığı, iş kaybı korkusu), teknolojik (önerilen teknoloji gereksinimleri ve mevcut uzmanlık), takvim (sabit süre ya da teslim tarihine uyabilme), kaynak (ekip, bilgisayar kaynakları, destek personeli).
- Bilgi toplama ve SRS (ekrandan, 00:45:00)
  - Önce kurum yapısı ve organizasyon şeması incelenir, sonra görüşmeler planlanır.
  - Görüşme (interview) yapılandırılmış (sorular önceden hazırlanır, değerlendirmesi kolay) ya da yapılandırılmamış olabilir; ayrıntı gerekirse son kullanıcılar yerinde gözlemlenir (yerinde inceleme).
  - Soru sorarken cevaplayıcı şartlandırılmaz: "hangi tarayıcıyı kullanıyorsunuz?" diye sorulur, "şu tarayıcıyı mı kullanıyorsunuz?" diye sorulmaz.
  - Açık uçlu sorular: tamamlanması yavaş, araştırma derinliği yüksek, hazırlaması kolay, analizi zor. Kapalı uçlu sorular tam tersi; önceden çalışma gerektirir ama değerlendirmesi kolaydır.
  - Analiz sonucunda SRS (Software Requirements Specification) belgesi hazırlanır: müşteri ihtiyaçlarını açıklar, tasarımın temelini oluşturur ve ihtiyaçların karşılanıp karşılanmadığını gösterecek bir anlaşma metnidir.
- Analiz modelinin bileşenleri
  - Merkezde veri sözlüğü; veri ve nesne tanımı için ER diyagramı (nesneye yönelikte sınıf diyagramı), süreç tanımı için veri akış diyagramı (nesneye yönelikte use case diyagramı ve belgeleri, tasarımda sequence diyagramları), kontrol için durum geçiş diyagramları.
- Veri akış diyagramı (VAD) sembolleri (ekrandan, 00:50:00 ve 01:05:00)
  - Varlık: kare/dikdörtgen (örnek: Öğrenci).
  - Veri akışı: ok, üzerinde akan verinin adı (örnek: Yeni Öğrenci Bilgisi).
  - İşlem: köşeleri yuvarlatılmış dikdörtgen; üst kısımda numara, alt kısımda ad (örnek: 1.1 Yeni Öğrenci Kaydı).
  - Veri deposu: bir ucu açık dikdörtgen, solda kimlik (örnek: D1 Öğrenciler).
- VAD düzeyleri: hasta faturalama örneği (ekrandan, 01:10:00 ve 01:20:00)
  - Taslak (bağlam) VAD: bütün sistem tek işlem; veri deposu ayrıntısı yok. Varlıklar doktor, hasta, sigorta şirketi.
  - 1. düzey ayrıntılı VAD: sistemin bütün alt işlemleri numaralı olarak (1.0, 2.0, 3.0, 4.0), varlıkları taslakla aynı, veri depoları eklenmiş.
  - 2. düzey ayrıntılı VAD: 1. düzeydeki bir işlemin (2.0 Fatura Hazırlama) alt işlemleri (2.1, 2.2, 2.3).
- VAD kuralları (ekrandan, 01:15:00)
  - Bir işlemin en az bir girdisi ve bir çıktısı olur; girdi yeterli olmalıdır (maaş hesabı için yalnız çalışma saati yetmez, saat ücretini taşıyan çalışan verisi de gerekir).
  - Veri deposundan veri deposuna, varlıktan veri deposuna doğrudan akış olmaz; arada işlem olmalıdır.
  - Ok iki uçlu çizilmez; aynı veri iki işleme gidiyorsa bu belirtilerek gösterilir.
  - Bir işlemin çıktısı hiçbir işlemden geçmeden aynı işleme dönemez.
  - Ok üzerine işlem değil isim biçiminde veri yazılır: "Siparişi Doğrula" değil "Doğrulanmış Sipariş".
- Karar tabloları ve karar ağaçları (ekrandan, 01:30:00)
  - Karar tablosu durumları, kuralları ve kurallara karşılık gelen işlemleri gösterir; iç içe çok sayıda if yapısı olan karar süreçlerini doğru kurmaya yarar.
  - Sütun sayısı en fazla $2^{\text{durum sayısı}}$ olur; etkisiz sütunlar birleştirilirse daha az olabilir.
  - Karar ağacı aynı mantığı ağaç biçiminde verir; ikisi arasında işlev farkı yoktur, ekip hangisini kullanışlı buluyorsa onu seçer.
- Veri sözlüğü (ekrandan, 01:35:00)
  - VAD'de, işlem spesifikasyonlarında ve sözlükte geçen her verinin tanımlarından oluşur; bileşik veriler öğelerine göre, basit veriler anlamlarına göre tanımlanır.
  - Beş tür giriş: veri akışı, veri deposu, veri yapısı, veri elemanı ve işlem sözlük girişi.
  - Bazı platformlarda otomatik oluşturulur, bazılarında ayrı bir veri tabanı uygulamasına girilmesi gerekir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Diyagramlar kurallarına ve anlamına uygun çizilmeli
  - Bir başkası diyagramı okuyunca sistemin nasıl işlediğini anlayabilmelidir; görsel benzerlik yetmez.
- Belgeleme
  - Belgeleme olmazsa hiçbir şey yapılmamış sayılır; analistin hataları programcıya da yansır.
- Taslak ile 1. düzey VAD uyumlu olmalı
  - 1. düzeydeki varlıklar taslaktakilerle aynı olmalı; taslakta üç varlık varsa ayrıntılı diyagramda da üç varlık olur.
- Kitaptaki hatalı örnek
  - Hoca, ders kitabındaki bir kural tablosunda veri deposundan veri deposuna doğrudan akışın "doğru" örnek gibi çizildiğini, oysa arada bir işlem olması gerektiğini belirtti.
- Ok üzerine işlem adı yazılmaz
  - Okların üzerindeki etiket akan verinin adıdır (isim biçimi), eylem değildir.
- Kademe kademe ayrıntı
  - Bütün ayrıntıyı tek diyagramda vermek karmaşa yaratır; sistemler hiyerarşik olduğu için ayrıntı düzey düzey verilir (use case diyagramlarında da aynı mantık vardır).
- Sınırlar, kısıtlar ve kabuller
  - Bir sistem modellenirken (sınavda da) kapsamın sınırları, kısıtlar ve kabuller açıkça yazılmalıdır.

## Kısa Tekrar Notları

- SDLC: planlama, analiz ("ne?"), tasarım ("nasıl?"), gerçekleştirme, destek; aşamalar örtüşebilir.
- Analizin hedefi: yeni sistemin işlevsel gereksinimlerini ve bilgi ihtiyaçlarını anlamak ve belgelemek; çıktısı SRS.
- Fizibilite: ekonomik, organizasyonel/kültürel, teknolojik, takvim, kaynak.
- Açık uçlu soru: derin ama analizi zor; kapalı uçlu: hazırlığı zor ama analizi kolay; soru şartlandırmamalı.
- Yapısal ↔ nesneye yönelik: VAD ↔ use case; yapı diyagramı ↔ sequence; ER ↔ sınıf diyagramı.
- VAD sembolleri: varlık (kare), veri akışı (ok), işlem (yuvarlatılmış dikdörtgen, numaralı), veri deposu (açık dikdörtgen, D1...).
- VAD düzeyleri: taslak/bağlam (tek işlem) → 1. düzey (1.0, 2.0, ...) → 2. düzey (2.1, 2.2, ...).
- VAD kuralları: girdi ve çıktı zorunlu; depo→depo ve varlık→depo doğrudan yok; iki uçlu ok yok; kendine dönüş yok; ok etiketi isim biçiminde.
- Karar tablosu sütun sayısı en fazla $2^{n}$ ($n$ durum sayısı); karar ağacı eşdeğerdir.
- Veri sözlüğü beş giriş türü: veri akışı, veri deposu, veri yapısı, veri elemanı, işlem.

## Detaylı Açıklamalar

- Dönem projesi bağlamında hoca, analiz ve tasarım belgelerinin hangi yaklaşıma göre değiştiğini netleştirdi. Yapısal yaklaşımda analiz veri akış diyagramlarıyla (taslak, 1. düzey, 2. düzey), tasarım yapı diyagramları ve ER diyagramıyla yapılır. Nesneye yönelik yaklaşımda analizde hiyerarşik use case diyagramları ve kavramsal sınıf diyagramı, tasarımda tam sınıf diyagramı ve sequence diyagramları kullanılır. Konu önerisinde yalnız başlık değil, sistemin modülleri de belirtilmelidir; sonuçta bütün modülleriyle çalışan bir sistem beklenir.

- SDLC tekrarında hoca, aşamaların bir şekilde örtüştüğünü gösteren şekli kullandı (ekrandan, 00:20:00): proje planlama, analiz, tasarım ve gerçekleştirme kutuları basamaklı dizilir; her aşamanın yanında "ek planlama / ek analiz / ek tasarım aktiviteleri" vardır, aralardaki baklava işaretleri projenin büyük bileşenlerinin tamamlandığı noktaları gösterir, en sonda destek aşaması gelir. Böylece bir aşama "bittiğinde" bile önceki aşamaya ait işler sürebilir.

- Hasta faturalama örneğinin 1. düzey VAD'si karede şöyle okunur (ekrandan, 01:10:00):

  ```text
  Varlıklar : Doktor, Hasta, Sigorta Şirketi
  Depolar   : D1 Ücret Listeleri, D2 Hastalar, D3 Sigorta Şirketleri, D4 Muhasebe Kayıtları

  Doktor --Muayene Kaydı--> [1.0 Muayene Kaydı İnceleme ve Ücret Hesabı]
  [1.0] <--Ücret--> D1 Ücret Listeleri   (ok yönü için Ders sonrası nota bakın)
  [1.0] --Doğrulanmış Ücret--> [2.0 Fatura Hazırlama]
  Hasta --Sigorta Formu--> [2.0]
  D3 Sigorta Şirketleri --Sigorta Şirketi Adı ve Adresi--> [2.0]
  D2 Hastalar --Hasta Adresi--> [2.0]
  [2.0] --Hasta Faturası--> Hasta
  [2.0] --Sigorta Faturası--> Sigorta Şirketi
  Hasta --Hasta Ödeme--> [3.0 Hasta Ödemeleri İşleme] --Hasta Ödeme--> D4 Muhasebe Kayıtları
  Sigorta Şirketi --Sigorta Ödeme--> [4.0 Sigorta Ödemeleri İşleme] --Sigorta Ödeme--> D4 Muhasebe Kayıtları
  ```

  Hasta bilgilerinin önceden kaydedildiği varsayılır; diyagram yalnız fatura hazırlamak için yapılan son işlemleri gösterir. Aynı varlık (Hasta) diyagramda iki kez çizildiği için kutunun sağ alt köşesine eğik çizgi konmuştur (ekrandan, 01:25:00).

- 2.0 Fatura Hazırlama işleminin 2. düzey VAD'si (ekrandan, 01:20:00):

  ```text
  Hasta --Sigorta Formu--> [2.1 Hastanın Sigorta Durumunun İncelenmesi]
  [1.0] --Doğrulanmış Ücret--> [2.1]
  [2.1] --Sigorta ve Ücret Bilgisi--> [2.2 Listelenen Miktarla Faturayı Kıyaslama]
  D3 Sigorta Şirketleri --Sigorta Şirketi Adı ve Adresi--> [2.2]
  [2.2] --Sigorta Faturası--> Sigorta Şirketi
  [2.2] --Hastanın Ödemesi Gereken Tutar--> [2.3 Hastanın Ödemesi Gereken Tutarın Faturalanması]
  D2 Hastalar --Hasta Adresi--> [2.3]
  [2.3] --Hasta Faturası--> Hasta
  ```

- Burs karar tablosu (ekrandan, 01:30:00); E = evet, H = hayır:

  | Durum / İşlem | 1 | 2 | 3 | 4 | 5 |
  |---|---|---|---|---|---|
  | Disiplin cezası almış | E | H | H | H | H |
  | Not ortalaması > 70 | H | E | H | E | H |
  | Giriş puanı > giriş ortalaması | H | E | E | H | H |
  | Okul süresince tam burs |  | X |  |  |  |
  | 1 yıl yarım burs |  |  | X |  |  |
  | Okul süresince yarım burs |  |  |  | X |  |
  | Burs alamaz | X |  |  |  | X |

  Üç durum olduğu için en fazla $2^3 = 8$ sütun gerekir. Disiplin cezası alınmışsa diğer iki durumun önemi yoktur (hepsi "burs alamaz"); bu dört sütun tek sütunda birleşir ve tablo 5 sütuna iner (python ile 8 kombinasyon tek tek kontrol edildi).

- Veri sözlüğü, analiz edilen her varlığın ve her veri akışının tanımlandığı yerdir. Bir veri deposu girişinde o depoda hangi varlıkla ilgili hangi verilerin saklandığı, bir işlem girişinde işlemin hangi kaynak ve depolarla ilişkili olduğu yazılır.

> **Ders sonrası not:** Hoca karar ağacını anlatırken üçüncü sonucu "sadece bir yıl tam burs" diye söyledi (01:31:45); ekrandaki tabloda bu sonuç "1 yıl yarım burs" olarak yazılıdır. Ayrıca 1. düzey VAD'de D1 Ücret Listeleri ile 1.0 arasındaki okun yönü karede depoya doğrudur; hoca ücretin listeden okunması gerektiğini, bunun için bir ok daha olması gerektiğini söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
