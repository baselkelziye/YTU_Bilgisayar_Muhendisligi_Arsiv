# Ders 5 Çalışma Özeti

## Genel Konular

- Dönem projesi sunumlarının yapısı
  - Bu kayıt, öğrenci gruplarının dönem projelerini (bilgi sistemi geliştirme) sunduğu ve değerlendirildiği bir oturumdur. Her grup önce analiz ve tasarım belgelerini (proje alan tanımı, kabul ve kısıtlar, iş zaman çizelgesi, ekip organizasyonu, risk tablosu, isteklerin modellenmesi, nesneye dayalı tasarım) anlatmış, ardından çalışan yazılımı, istenen bir işlevin kodunu ve en az bir birim testini göstermiştir.
  - Sunulan sistemler üç alan etrafında toplanmıştır: poliklinik bilgi sistemi (randevu, muayene, reçete/rapor, veznede ödeme ve sigorta indirimi), el sanatları kurs merkezi sistemi (kurs paketleri, öğretmen ataması, kursiyer kaydı, hafta içi/hafta sonu fiyatlandırma) ve OSGB (ortak sağlık ve güvenlik birimi) etkinlik takip sistemi (yürütücü firmadan randevu, işyeri hekimi ve iş güvenliği uzmanı ataması, ücretlendirme ve raporlama).
- Kabul ve kısıtlar
  - Kabuller sistemin dayandığı varsayımlardır: başlangıçta tanımlı klinik ya da kurs havuzu, her klinikte en az bir doktor, her randevunun 30 dakikalık bloklarla verilmesi, ödemenin yalnız nakit ya da kredi kartıyla yapılması, bir pakette en az iki kurs ve en çok 20 kişi olması gibi (ekrandan, 00:30:00).
  - Kısıtlar proje ekibini sınırlayan koşullardır: bütçe, takvim, insan gücü, kullanılacak dil ve teknoloji, kapsam dışı bırakılan işlevler (ör. muhasebe işlemleri), kalite standartları.
- Risk tablosu
  - Her risk için olasılık, gerçekleşirse projeye etkisi, risk türü (proje, yönetim, teknoloji) ve azaltma (önlem) stratejisi yazılır. Bazı gruplar her risk için ayrı bir "risk bilgi kartı" hazırlamıştır.
  - Örnek riskler ve önlemleri: veri kaybı ya da bozulması (düzenli yedekleme, kurtarma planı, şifreleme), SQL enjeksiyonu (hazır deyim, *prepared statement*), aynı doktora aynı saatte iki randevu verilmesi (onaydan önce çakışma denetimi), geçmiş tarihe randevu alınması (geçmiş günlerin seçilemez gösterilmesi), ekipten birinin ayrılması, kütüphanelerin güncel olmaması, gereksinimlerin yanlış anlaşılması.
- İş zaman çizelgesi ve ekip organizasyonu
  - Gantt diyagramında proje alan tanımı, kabul ve kısıtlar ile risk tablosu başta paralel yürütülür; ardından kullanım diyagramı ve senaryoları, sınıf diyagramı, sıralama/etkinlik/durum diyagramları, arayüz tasarımı, kodlama, birim testleri ve raporlama gelir (ekrandan, 01:20:00).
  - Ekip rolleri: proje yöneticisi, analiz ve modelleme uzmanı, tasarım uzmanı, kodlama ve sınama uzmanı, raporlama ve dokümantasyon sorumlusu, test lideri, kalite kontrol uzmanı.
- İsteklerin modellenmesi
  - Kullanım senaryosu metni şu alanlardan oluşur: kullanım senaryosu adı, birincil aktör, ilgililer ve beklentileri, ön koşullar, son koşullar, ana senaryo (numaralı adımlar) ve alternatif akışlar (ör. "5.1", "2.a" gibi ana adıma bağlı numaralar) (ekrandan, 01:00:00).
  - Kullanım durumu diyagramında aktörler, kullanım durumları ve `<<include>>`/`<<extend>>` ilişkileri gösterilir (ekrandan, 02:55:00).
  - İzlenebilirlik tablosu, her gereksinimin (randevu alma, hasta kaydı, muayene, ödeme, sigorta sorgulama vb.) hangi aktörleri ya da sınıfları ilgilendirdiğini işaretler.
- Nesneye dayalı tasarım
  - Sınıf diyagramı: kalıtım (Çalışan sınıfından Doktor, Sistem Yöneticisi, Görevli, Kayıt Görevlisi ve Veznedar türer), çokluklar (bir rezervasyonun 0..1 muayenesi olur, bir hastanın 0..* rezervasyonu olur, bir kliniğe 0..* doktor bağlıdır) ve kompozisyon ilişkileri (ekrandan, 02:35:00).
  - Sıralama diyagramı: kayıt görevlisinin giriş yapıp hasta kaydı oluşturması gibi bir senaryoda nesneler arası mesajlar ve dönüşler (ekrandan, 01:05:00).
  - Etkinlik diyagramı: başlangıç düğümü, karar (koşul) düğümleri, paralel akış ve birleşme, bitiş düğümü (ekrandan, 03:35:00).
  - Durum diyagramı: bir nesnenin ya da sürecin durumları ve geçişleri; ör. doktor muayenesi ya da muayene ücretinin "ödenmedi, işlemde, ödendi, iptal" durumları (ekrandan, 01:45:00).
- Veritabanı tasarımı
  - Sınıflar tablolara birincil anahtar (PK) ve yabancı anahtar (FK) ile eşlenir (ekrandan, 00:40:00). ER diyagramında birincil anahtar altı çizili gösterilir, bire-çok ilişkide tam katılım (*total participation*) belirtilebilir.
  - İş kuralları veritabanında tetikleyici (*trigger*) ve fonksiyonlarla uygulanabilir: pakette en az iki kurs denetimi, hafta sonu fiyatının birim fiyatın 1,5 katı olması, pakete en çok 20 kişi kaydı. Ara tablolarda `ON DELETE CASCADE` ile ilişkili satırlar otomatik silinir.
- Birim testleri
  - JUnit ile her testten önce bağlantı açan `@BeforeEach`, her testten sonra kapatan `@AfterEach` yöntemleri; `assertNotNull`, `assertFalse(connection.isClosed())` gibi denetimler (ekrandan, 01:30:00).
  - Testlerin asıl veritabanını bozmaması için eklenen kayıtlar test sonunda silinir ya da değişiklik geri alınır; veritabanı olmadan sahte veri (*mock data*) ile test yapılabilir.
  - Örnek test fikirleri: eksiksiz hasta girişinde 1, eksik girişte 0 dönmesi; kimlik numarasının 11 hane olması ve şifre alanının boş olmaması; sigorta indiriminin doğru fiyatı vermesi; yanlış kullanıcı adı ya da şifreyle girişin reddedilmesi; REST uç noktaları için ekleme, getirme, güncelleme ve en sonda silme.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sınıf diyagramındaki eksikler
  - Sınıflar arası ilişkilerin türü (ilişkilendirme, kalıtım, kompozisyon) ve çoklukları (bire bir, bire çok) mutlaka yazılmalıdır.
  - Nitelik ve yöntemlerin görünürlüğü UML gösterimiyle (`+` public, `-` private) belirtilmelidir.
- Tasarım ile gerçekleştirme arasındaki fark
  - Diyagramlarda olup yazılımda gerçekleştirilmeyen işlevlerin neler olduğu sorulmuştur. Tasarımda tanımlanan kısıtların yalnız veritabanında kalması, uygulama katmanına aktarılmaması bir eksiklik olarak görülmüştür.
- Kodun ve testin gösterilmesi
  - Her grup çalışan programın yanında belirli bir işlevin (randevu alma, ödeme, rapor üretme, PDF yazdırma vb.) koddaki yerini ve en az bir birim testini çalıştırarak göstermelidir.
- Arayüz önerisi
  - Farklı kullanıcı türleri için tek bir giriş ekranı yerine her türe ayrı giriş akışı daha kullanışlı olabilir.

## Kısa Tekrar Notları

- Kabul: projenin dayandığı varsayım. Kısıt: projeyi sınırlayan koşul (bütçe, süre, kaynak, teknoloji, kapsam).
- Risk tablosu sütunları: risk, olasılık, etki, tür, önlem stratejisi.
- Kullanım senaryosu alanları: birincil aktör, ilgililer ve beklentileri, ön koşul, son koşul, ana senaryo, alternatif akış.
- `<<include>>`: temel kullanım durumu, dahil edilen davranışı her zaman çalıştırır. `<<extend>>`: genişleten davranış yalnız belirli bir koşulda eklenir.
- Sınıf diyagramında ilişki türü, çokluk ve görünürlük yazılmadan diyagram eksik sayılır.
- Durum diyagramı nesnenin durumlarını, etkinlik diyagramı iş akışını, sıralama diyagramı nesneler arası mesajların zaman sırasını gösterir.
- Birim testleri birbirinden bağımsız olmalı ve test verisini temizlemelidir (`@BeforeEach`, `@AfterEach`).
- SQL enjeksiyonuna karşı hazır deyim (*prepared statement*) kullanılır.

## Detaylı Açıklamalar

- Kullanım senaryosu örneği (ekrandan, 01:00:00): "Hastanın Randevu Kaydı" senaryosunda birincil aktör kayıt görevlisidir. Hasta istediği doktordan, poliklinikten ve saatte randevu almayı; kayıt görevlisi istenen uygunlukta randevu oluşturmayı bekler. Ön koşullar hastanın sistemde kayıtlı olması ve istenen polikliniğin bulunmasıdır; son koşul randevunun başarıyla tamamlanmasıdır. Ana senaryoda görevli hastanın kaydını sorgular, hasta polikliniği iletir, görevli o poliklinikteki doktorları söyler ve hasta birini seçer, hasta tarihi iletir, görevli randevuyu oluşturur. Alternatif akışlarda kayıt yoksa hasta önce kaydedilir (1.1), poliklinik hastanede yoksa randevu alınamaz (3.1), istenen tarih ve saat doluysa hastadan farklı tarih ya da doktor seçmesi istenir (5.1-5.3).
- Sınıf diyagramı örneği (ekrandan, 02:35:00): Rezervasyon sınıfı doktor, hasta ve tarih niteliklerini taşır; bir rezervasyon en çok bir muayeneye (0..1) bağlanır, çünkü hasta gelmezse muayene oluşmaz. Hasta sınıfı boy, kilo ve sigara kullanımı niteliklerini; KişiselBilgiler sınıfı kimlik numarası, ad, soyad ve telefonu tutar. Çalışan sınıfı kişisel bilgiler ve şifreyi içerir ve beş çalışan türünün üst sınıfıdır. Doktor ile Klinik arasında bir kliniğe birden çok doktor bağlanan ilişki vardır; Klinik sınıfı ad ve muayene ücretini tutar.
- Veritabanına dönük sınıf diyagramı örneği (ekrandan, 00:40:00): Hasta (Hasta_id PK, Sigorta_id FK), Doktor (Doktor_id PK, Poliklinik_id FK), KrediKarti (Hasta_id FK), Muayene_randevu (Hasta_id, Doktor_id, Muayene_id FK), Muayene (teşhis, reçete, rapor, sevk; Odeme_id FK) ve Odeme (isCreditCard, isOdendi) tabloları ilişki adlarıyla ("sahiptir", "muayene olur", "muayene eder", "için ödenir") bağlanmıştır.
- Sıralama diyagramı örneği (ekrandan, 01:05:00): Kayıt görevlisi `Login(userName, Password)` mesajıyla bilgi sistemine giriş yapar ve "Login Succesful" dönüşünü alır; `registerPatient()` ile hasta modülüne başvurur; hasta modülü `addNewPatient(name, surname, ...)` ile hasta kaydı nesnesine iletir, kayıt veritabanına yazılır ve dönüşler sırayla görevliye ulaşır.
- `<<include>>` ve `<<extend>>` kullanımı (ekrandan, 02:55:00): Bir grubun diyagramında maliyet hesaplama kurs eklemeyi `<<extend>>` ile genişletiyordu; sunan öğrenci kurs eklemenin her zaman maliyet hesaplamayı içerdiğini, bu yüzden ilişkinin ters yönde ve `<<include>>` olması gerektiğini kendisi belirtmiştir. Ödeme kullanım durumunu nakit ve kredi kartı seçenekleri `<<extend>>` ile genişletir.
- Birim testi ve test verisi: Veritabanı testleri gerçek kayıtları değiştirir. Bu yüzden gruplar ya eklenen kaydı aynı testte silmiş ya da test sonrası çalışan yöntemlerle eski hale dönmüştür. Ara tablolarda kademeli silme olan bir grup, ana kaydı silince ara tablodaki satırın da silindiğini, ara tabloya sonradan yapılan silme işleminin 0 satır etkilediğini doğrulayarak kademeli silmeyi test etmiştir.
- Mimari çeşitliliği: Projeler Java (Swing/JFrame) ile PostgreSQL, Unity oyun motoru ile PostgreSQL, C# Windows Forms ile PostgreSQL ve Node.js/Express arka uç, Angular ön uç ile MongoDB gibi farklı mimarilerle yazılmıştır. Rapor üreten bir sistem, her kayıt için veritabanına yeniden gitmemek amacıyla önbellekten (*cache*) okuma yapıp sonucu CSV dosyasına aktarmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
