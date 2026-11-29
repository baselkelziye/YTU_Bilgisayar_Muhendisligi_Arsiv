# Ders 6 Çalışma Özeti

## Genel Konular

- Yönetimsel güvenlik bölümünde güvenlik denetimi (Security Auditing)
  - Önceki derslerde BT güvenlik yönetimi ve risk değerlendirmesi, güvenlik kontrolleri, planlar ve prosedürler, fiziksel ve altyapı güvenliği ile insan kaynakları güvenliği işlenmişti. Bu ders yönetimsel bölümün beşinci başlığı olan güvenlik denetimini ele alır; sıradaki başlık hukuki ve etik yönlerdir (ekrandan, 00:40:00).
  - Hocanın çıkış noktası: yapı kurulup politikalar belirlendikten sonra sistem "teslim edilmiş" sayılamaz. Güvenlik 7/24 denetim ve kontrol gerektiren sürekli bir süreçtir.
  - Bölümün planı (ekrandan, 00:45:00): güvenlik denetim mimarisi (Security Auditing Architecture), güvenlik denetim izi (The Security Audit Trail), kayıt (loglama) işlevinin gerçeklenmesi (Implementing the Logging Function), denetim izi analizi (Audit Trail Analysis), güvenlik bilgi ve olay yönetimi (Security Information and Event Management, SIEM).
  - Ders, bağlantı sorunları nedeniyle uygulama seviyesinde loglama konusunda bitirildi; denetim izi analizi ve SIEM bu kayıtta işlenmedi.
- Temel kavramlar ve kaynak belgeler
  - Güvenlik denetimi (security audit): sistem kayıtlarının ve etkinliklerinin bağımsız olarak incelenmesidir. Amaç, güvenlik politikalarına ve prosedürlerine uyulup uyulmadığını, güvenlik ihlali ya da açığı olup olmadığını belirlemek ve politikalarda değişiklik ya da yeni önlem kararlarına destek olmaktır. Normal bilgisayar sisteminden bağımsız bir gözlem sistemidir.
  - Güvenlik denetim izi (security audit trail): sistem etkinliklerinin, sistemin davranışının ve çevresel/yapısal işlemlerin kronolojik olarak kaydedilmesidir.
  - Terimler RFC belgelerinden (Internet Security Glossary) alınabilir; mimari modeller ITU-T X.816 önerisinde, uygulama rehberleri ISO 27002'de, log örnekleri NIST SP 800-12'de, kayıtların saklanması RFC 2196'da (Site Security Handbook) bulunur. Bu belgeler açık erişimlidir.
    <!-- BELİRSİZ: Altyazıda "RFC 4449" geçiyor; Internet Security Glossary büyük olasılıkla RFC 4949'dur. -->
- Güvenlik denetimi ve alarm modeli (X.816) (ekrandan, 00:50:00)
  - Olay ayrıştırıcı (event discriminator): yazılıma gömülü mantık; sistem etkinliklerini izler, önceden belirlenen kurallara göre güvenlikle ilgili olayları yakalar. İki işlevi vardır: alarm üretmek (alarm processor'a) ve denetim mesajını kayda göndermek (audit recorder'a).
  - Denetim kaydedici (audit recorder): gelen mesajları uygun kayıt biçimine çevirip güvenlik denetim izine (veritabanı, disk) yazar. Alarm işleyiciden ve denetim analizcisinden gelen geri beslemeyle kayıt mekanizması güncellenebilir.
  - Alarm işleyici (alarm processor): alarm prosedürünü işletir, bir eylem (action) üretir (mesaj, siren, alarm vb.).
  - Güvenlik denetim izi (security audit trail): olaylara göre oluşturulmuş kayıtların tutulduğu depo.
  - Denetim analizcisi (audit analyzer): mekanizmanın kalbi; izdeki kayıtları belli örüntü ve etkinliklere göre analiz ederek normal ve anormal davranışı belirler; audit recorder'a yeni kayıt parametreleri, alarm işleyiciye alarm gönderir. IDS/IPS işini tetikleyen yapı olarak düşünülebilir. Kural tabanlı, yapay zekâ tabanlı ya da derin öğrenme tabanlı olabilir; ciddi bir akademik çalışma alanıdır.
  - Denetim arşivleyici (audit archiver): geçmiş kayıtları hukuki ve tarihsel amaçlarla arşive alır.
  - Denetim sağlayıcı (audit provider) ve denetim izi inceleyici (audit trail examiner): farklı sistemlerden gelen denetim verilerini inceleyip güvenlik raporları (security reports) üretir.
- Dağıtık denetim izi modeli (X.816) (ekrandan, 00:55:00)
  - Birden fazla sistemi olan büyük kurumlarda her sitenin güvenlik denetim izi bir denetim dağıtıcısı (audit dispatcher) ile belli aralıklarla merkezdeki denetim izi toplayıcısına (audit trail collector) gönderilir ve merkezi bir güvenlik denetim izinde birleştirilir.
- Common Criteria güvenlik denetimi sınıf ayrışımı (ekrandan, 01:00:00)
  - Veri üretimi (data generation): denetim verisi üretimi (audit data generation) ve kullanıcı kimliğiyle ilişkilendirme (user identity association). Denetlenecek olaylar ve en az bilgiler belirlenir.
  - Olay seçimi (event selection): seçici denetim (selective audit). Her etkinlik değil, başarısız giriş denemeleri, veri erişimi, diskte kopyalama/silme, politika ve yapılandırma dosyalarına erişim gibi belirli olaylar seçilir.
  - Olay depolama (event storage): korumalı denetim izi depolaması ve denetim verisinin erişilebilirlik güvencesi; olası veri kaybında eylem ve denetim verisi kaybının önlenmesi.
  - Otomatik yanıt (automatic response): güvenlik alarmları. Örnek: çok etkinlik gelen portun kapatılması, belli IP'lerden gelen paketlerin düşürülmesi, müdahale ekibine SMS/arama.
  - Denetim analizi (audit analysis): potansiyel ihlal analizi; profil tabanlı anomali tespiti, basit ve karmaşık saldırı sezgiselleri.
  - Denetim incelemesi (audit review): genel, kısıtlı ve seçilebilir denetim incelemesi.
- Olay tanımı ve olay yakalama
  - Her etkinliği kaydetmek pratik değildir; denetlenecek olaylar tanımlanır: nesnelere/disklere/harici aygıtlara erişim, nesne silme, kullanıcı haklarının kötüye kullanımı ya da değiştirilmesi, nesnelerin güvenlik özelliklerinin değiştirilmesi, politika atlatma girişimleri, kimlik ve yetki mekanizmalarının kullanımı, harici cihazlara/cihazlardan veri aktarımı.
  - Olay algılama için yazılıma ya da işletim sistemine kancalar (hook, capture point) konur; ya parametreyle loglama ya da etkinliği yakalayıp anomaliye göre eylem üreten yazılımlar kullanılır.
- Uygulama rehberleri (ISO 27002) (ekrandan, 01:10:00)
  - Denetim gereksinimleri uygun yönetimle kararlaştırılmalı; teknik denetim testlerinin kapsamı kararlaştırılıp kontrol edilmeli.
  - Denetim testleri yazılım ve veriye salt okunur erişimle sınırlı olmalı; salt okunur dışındaki erişim yalnız sistem dosyalarının yalıtılmış kopyalarında yapılmalı.
  - Özel ya da ek işlem gereksinimleri belirlenip kararlaştırılmalı; sistem erişilebilirliğini etkileyebilecek testler mesai dışında yapılmalı; tüm erişimler izlenip loglanarak bir referans izi oluşturulmalı.
- Ne toplanmalı (ekrandan, 01:15:00)
  - Denetim yazılımının kullanımı, sistemdeki güvenlik mekanizmaları, güvenlik algılama ve önleme mekanizmalarının kullandığı olaylar, sistem yönetimi ve işletimi, işletim sistemi erişimi, seçili uygulamalara erişim, uzaktan erişim.
  - X.816'daki denetlenebilir öğeler: bağlantı istekleri/onaylanan bağlantılar/bağlantı kesme istekleri/bağlantı istatistikleri; güvenlik servisi istekleri, mekanizma kullanımı, güvenlik alarmları; yönetim işlemleri ve bildirimleri; reddedilen erişimler, yetki ve özellik değişiklikleri, nesne oluşturma/silme/değiştirme, ayrıcalık kullanımı. Liste uygulamaya özgüdür.
  - ISO 27002 önerileri: oturum açma/kapama, cihaz kimliği ve konumu, ayrıcalık kullanımı, sistem yapılandırması değişiklikleri, ağ adresleri ve protokoller, kullanıcıların uygulamalardaki işlemleri (veritabanında ekleme, erişim, arama vb.).
- Denetim izi örnekleri (NIST SP 800-12) (ekrandan, 01:20:00)
  - (a) Kimlik doğrulama mesajlarını gösteren sistem logu, (b) e-posta teslim sisteminin uygulama düzeyi kaydı, (c) kullanıcıların çalıştırdığı komutların kronolojik listesi.
- Denetim izine fiziksel erişim
  - Log deposuna kartlı ya da biyometrik sistemle erişilebilir. Kaydedilecekler: tarih, saat, konum, kullanıcı erişim talepleri, kabul/ret edilen talepler, log ekleme/silme girişimleri, ihlal durumunda personele bildirim.
- Denetim izi verisinin korunması (RFC 2196) (ekrandan, 01:25:00)
  - Host üzerinde okuma/yazma dosyası: kolay, en az kaynak, anında erişim; ama saldırgana karşı savunmasız.
  - Bir kez yazılır/çok kez okunur aygıt: daha güvenli ama daha az kullanışlı; sürekli kayıt ortamı gerekir, erişim gecikebilir.
  - Yalnız yazılır aygıt (ör. satır yazıcı): kâğıt iz sağlar; büyük ya da ağlı sistemlerde ayrıntılı kayıt için pratik değil; kalıcı ve hemen erişilebilir log gerektiğinde yararlı.
  - Her durumda bütünlük ve gizlilik korunmalı: şifreleme, dijital imza, erişim kontrolü.
- Loglama işlevinin gerçeklenmesi
  - İlk adım başlangıç denetim verisinin yakalanmasıdır; loglama yeteneği işletim sistemine ve uygulamaya bağlıdır.
  - Windows olay logu (ekrandan, 01:30:00): olay, ilginç bir durumu tanımlayan varlıktır; sayısal kimlik kodu, özellik kümesi ve isteğe bağlı kullanıcı verisi içerir. Üç log türü: System (sistemle ilgili uygulamalar ve sürücüler), Application (kullanıcı seviyesi uygulamalar), Security (Windows LSA). Olay şeması XML biçimindedir. Olay kategorileri: hesap oturum açma, hesap yönetimi, dizin servisi erişimi, nesne erişimi, politika değişiklikleri, ayrıcalık kullanımı, oturum olayları.
  - UNIX syslog (ekrandan, 01:35:00): tüm UNIX/Linux türevlerinde genel amaçlı loglama mekanizması. Öğeleri: `syslog()` (sistem araçlarının ve uygulamaların kullandığı API), `logger` (sistem loguna tek satırlık kayıt ekleyen komut), `/etc/syslog.conf` (log olaylarının kaydını ve yönlendirmesini denetleyen yapılandırma dosyası), `syslogd` (log olaylarını alan/yönlendiren daemon).
  - Syslog temel servisleri: olay yakalama, depolama, yerel ya da uzak sunucuya iletme. Ek özellikler: filtreleme, log analizi, olaylara yanıt, alternatif mesaj biçimleri, log dosyasının şifrelenmesi, dosya yerine veritabanına kayıt, hız sınırlaması.
  - Syslog protokolü (ekrandan, 01:40:00): hostların IP üzerinden syslog sunucusuna olay bildirimi göndermesini sağlar; BSD UNIX/TCP/IP gerçeklemelerinde geliştirilmiştir. Mesaj: PRI (facility/severity kodu), Header (zaman damgası ve host adı/IP), Msg (program adı ve içerik). Dağıtık denetim için logların merkezde toplanmasını sağlar.
  - Syslog facility'leri: çekirdek, kullanıcı süreçleri, e-posta, sistem daemon'ları, yetkilendirme/giriş, yazıcı, FTP, NTP, saat daemon'ı vb.; ayrıca önem (severity) seviyeleri vardır.
- Uygulama seviyesinde loglama (ekrandan, 01:45:00)
  - Ayrıcalıklı uygulamalar güvenlik sorunu doğurur: sistem/kullanıcı seviyesi denetim verisiyle yakalanmayabilir ve bildirilen açıkların büyük kısmını oluşturur.
  - Sömürülen açıklar: girdi verisinde dinamik denetim eksikliği (form, giriş ekranı, SQL enjeksiyonu), uygulama mantığındaki hatalar (tampon taşması). Kontrol atlatılırsa saldırgan programın yetkileriyle sisteme erişir.
  - Denetim verisi toplamak için iki yaklaşım: araya girebilen kütüphaneler (interposable libraries; yeniden derleme gerektirmeden eklenir) ve dinamik ikili yeniden yazma (dynamic binary rewriting; yalnız slaytta).

## Hocanın Özellikle Vurguladığı Kısımlar

- Güvenlik anahtar teslim bir iş değildir
  - Yapı kurulduktan, politikalar ve insan kaynağı önlemleri alındıktan sonra da sistem 7/24 denetim altında tutulmalıdır; denetim bu yüzden ayrı bir başlıktır.
- Saldırganın ilk işi izlerini silmektir
  - Saldırgan sisteme girince bir eyleme geçmeden önce iki şey yapar: tekrar girebileceği mekanizmayı (arka kapı) kurar ve denetim/log kayıtlarındaki ilgili alanları değiştirerek ayak izlerini yok eder. Bu yüzden denetim kayıtları silinmeye ve değiştirilmeye karşı korunmalıdır (olay depolama aşaması).
- Her şey kaydedilmez
  - Kayıt sisteme yük ve maliyet getirir, ayrıca KVKK gibi hukuki kısıtlar doğurabilir; bu yüzden denetlenecek olaylar seçilir ve yönetimin onayı alınır.
- Denetim testleri canlı sistemde salt okunur olmalı
  - Yazma ya da değiştirme gerektiren testler canlı sistemi işlemez hale getirebilir; bunlar yalıtılmış kopyalarda yapılmalıdır.
- Denetim analizcisi mekanizmanın kalbidir
  - Kural tabanlı analiz bilinen örüntüleri yakalar; yapay zekâ/derin öğrenme tabanlı analiz sıfırıncı gün saldırılarını yakalayıp yeni kural üretmeye ya da statik kuralları güncellemeye yardım eder.

## Kısa Tekrar Notları

- Güvenlik denetimi: kayıtların bağımsız incelenmesi; politika uyumu, ihlal tespiti, karar desteği.
- Denetim izi: sistem etkinliklerinin kronolojik kaydı.
- X.816 modeli: event discriminator, audit recorder, alarm processor, security audit trail, audit analyzer, audit archiver, audit provider, audit trail examiner, security reports.
- Dağıtık model: her sitede audit dispatcher, merkezde audit trail collector.
- Common Criteria sınıfları: veri üretimi, olay seçimi, olay depolama, otomatik yanıt, denetim analizi, denetim incelemesi.
- ISO 27002: yönetimle anlaşma, salt okunur test, yalıtılmış kopya, mesai dışı test, tüm erişimin loglanması.
- Log saklama seçenekleri: host üzerinde dosya, bir kez yazılır aygıt, yalnız yazılır aygıt; bütünlük ve gizlilik için şifreleme, imza, erişim kontrolü.
- Windows: System, Application, Security (LSA) logları; XML olay şeması.
- Syslog öğeleri: `syslog()`, `logger`, `/etc/syslog.conf`, `syslogd`; mesaj = PRI + Header + Msg.
- Uygulama seviyesinde: interposable libraries ve dynamic binary rewriting.

## Detaylı Açıklamalar

- Denetim neden ayrı bir süreçtir? Güvenlik yönetimi risk analizi, plan ve politika, fiziksel güvenlik ve insan güvenliğiyle kurulur, ama saldırılar sürekli değişir. Denetim, sistemin normal davranışını izleyip anormal davranışı tespit eden, gerektiğinde alarm ve eylem üreten, sonuçlarıyla da politikaların güncellenmesini besleyen sürekli bir geri besleme döngüsüdür. Hocanın deyişiyle amaç önce algılamak (detect), sonra hızla eski hale dönebilmektir.
- X.816 modelinde akış şöyledir: olay ayrıştırıcı yakaladığı güvenlik olayını hem alarm olarak alarm işleyiciye hem denetim mesajı olarak denetim kaydediciye gönderir. Kaydedici bunu güvenlik denetim izine yazar. Denetim analizcisi izdeki kayıtları analiz eder; anormal durumda alarm işleyiciye alarm gönderir ve kaydediciyi yeni kayıt parametreleriyle günceller. Alarm işleyici eylem üretir. Arşivleyici izi arşive alır; denetim sağlayıcı ve iz inceleyici ise farklı kaynaklardan gelen verilerle güvenlik raporu çıkarır.
- Common Criteria ayrışımı, bir denetim mekanizması kurarken izlenecek adımları sıralar: önce hangi verinin üretileceği ve kullanıcıyla nasıl ilişkilendirileceği, sonra hangi olayların seçileceği, sonra bu kayıtların saldırgana karşı korunarak saklanması, ardından otomatik yanıtlar, analiz ve genel inceleme. Genel inceleme (audit review) yalnız güvenlik için değil, sistem yükü ve kullanım analizi için de yapılabilir.
- Log saklama tercihi bir ödünleşimdir: host üzerinde tutmak ucuz ve hızlıdır ama sistemde açık varsa saldırgan loglara da ulaşabilir. Silinemeyen (bir kez yazılır) ortam güvenlidir ama sürekli yeni ortam gerektirir ve büyüdükçe arama/analiz zorlaşır. Yazıcıya dökmek kalıcıdır ama büyük ağlarda israftır. Hangisi seçilirse seçilsin şifreleme, dijital imza ve erişim kontrolü ile bütünlük ve gizlilik sağlanmalıdır.
- Syslog, dağıtık denetim modelinin pratik karşılığıdır: her sunucudaki `syslogd`, olayları PRI, Header ve Msg alanlarından oluşan mesajlar halinde TCP ya da UDP üzerinden merkezi syslog sunucusuna gönderir; merkezde tüm sunucuların etkinliği birlikte analiz edilebilir.
- Uygulama seviyesinde loglama, işletim sistemi loglarının göremediği açıkları (SQL enjeksiyonu, tampon taşması gibi) izlemek için gereklidir. Uygulama dünyada pek çok kişi tarafından kullanıldığı için yalnız kendi topladığımız veri yetmeyebilir; uygulamayı yeniden derlemeden araya giren kütüphanelerle denetim verisi üretilebilir.

> **Ders sonrası not:** Hoca 01:21:43 civarında log örnekleri belgesi için "ITU'nun SP 800-12" dedi; SP 800-12 bir NIST belgesidir (An Introduction to Computer Security: The NIST Handbook), hoca da daha önce 01:19:55'te NIST olarak anmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
