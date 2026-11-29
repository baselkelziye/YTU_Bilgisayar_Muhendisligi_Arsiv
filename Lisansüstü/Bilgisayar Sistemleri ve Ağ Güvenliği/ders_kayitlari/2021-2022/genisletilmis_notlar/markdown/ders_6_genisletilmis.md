# Ders 6 Genişletilmiş Notu: Güvenlik Denetimi (Security Auditing)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri: yönetimsel güvenlikten denetime
- 2. Bölümün planı ve kaynak belgeler
- 3. Temel kavramlar: güvenlik denetimi ve denetim izi
- 4. Güvenlik denetimi ve alarm modeli (X.816)
- 5. Dağıtık denetim izi modeli
- 6. Common Criteria güvenlik denetimi sınıf ayrışımı
- 7. Olay tanımı ve olay algılama
- 8. Uygulama rehberleri (ISO 27002)
- 9. Ne toplanmalı?
- 10. Denetim izi örnekleri ve fiziksel erişim
- 11. Denetim izi verisinin korunması
- 12. Loglama işlevinin gerçeklenmesi: Windows ve UNIX syslog
- 13. Uygulama seviyesinde loglama
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yeri: yönetimsel güvenlikten denetime

Hoca dersi, yaklaşık dört haftadır sürdürülen yönetimsel konular bölümünü hatırlatarak açar. Lisansüstü bir ders olduğu için erişim kontrolü, kötü amaçlı yazılımlar, virüsler, antivirüsler, IDS ve IPS gibi temel güvenlik konularının bilindiği varsayılmış, önce bir kurumun BT güvenliğinin nasıl yönetildiği, risklerin nasıl hesaplandığı, plan, prosedür ve politikaların nasıl belirlendiği anlatılmıştı.

Ardından fiziksel ve altyapı güvenliğine geçilmişti. Mantıksal (lojik) güvenliğin altındaki fiziksel altyapının güvenliği de doğrudan bilgisayar ve ağ güvenliğini etkiler: sistem odasından bir diskin çalınması, kablosuz ağın ele geçirilip verilerin sızdırılması, kabloların kesilmesi ya da tahrip edilmesi, sistemin bütünüyle çalınması. Verinin değiştirilmesi, silinmesi ya da bozulması ne kadar riskliyse, o veriyi barındıran disklerin ya da sistemin çalışamaz hale gelmesi de o kadar risklidir.

Bir önceki derste ise sistemi kullanan, işleten ve bakımını yapan insan kaynağının güvenliği işlenmişti. Hoca saldırıların büyük çoğunluğunun içeriden geldiğini, menfaat peşindeki, küskün ya da kızgın eski ve yeni çalışanlardan kaynaklandığını hatırlatır.

<!-- BELİRSİZ: Altyazıda "atakların 180'nin içeriden geldiği" yazıyor; hoca büyük olasılıkla "yüzde 80" demiştir. -->

Böylece yapı kurulmuş, değerlendirilmiş, plan politikaya dönüştürülmüş, fiziksel altyapı ve insan kaynağı için politikalar belirlenmiştir. Hocanın vurguladığı nokta şudur: bu, anahtar teslim yapılıp biten bir iş değildir.

> **Hocanın vurgusu:** "Yaptık, bitti, artık kimse bize saldıramaz" demek mümkün değildir. Sistem 7/24 denetim ve kontrol altında bulundurulmalıdır. Bu yüzden bu hafta güvenlik denetimi (security auditing) konusuna geçilir.

Slayttaki bölüm planında (ekrandan, 00:40:00) yönetimsel konular şöyle sıralanır: BT güvenlik yönetimi ve risk değerlendirmesi; BT güvenlik kontrolleri, planlar ve prosedürler; fiziksel ve altyapı güvenliği; insan kaynakları güvenliği; güvenlik denetimi (bu ders); hukuki ve etik yönler.

## 2. Bölümün planı ve kaynak belgeler

Bölümün planı (ekrandan, 00:45:00):

- Güvenlik denetim mimarisi (Security Auditing Architecture)
- Güvenlik denetim izi (The Security Audit Trail)
- Loglama işlevinin gerçeklenmesi (Implementing the Logging Function)
- Denetim izi analizi (Audit Trail Analysis)
- Güvenlik bilgi ve olay yönetimi (Security Information and Event Management)

Hoca her başlığın amacını kısaca açıklar. Denetim mimarileri anlatılırken RFC ve NIST belgelerine dayanılacaktır; bu belgeler uluslararası standart niteliğindedir ve denetim planlanırken ciddi ölçüde yol gösterir. Güvenlik denetim izleri (audit trail) konusunda, sistemin genel olarak denetlenmesinde normal ve anormal davranışı ayırt edebilmek için hangi noktaların özellikle izlenmesi gerektiği ele alınır. Denetim yalnız gözle inceleme değildir; tüm ya da belirli etkinliklerin kaydedilip uygun algoritmalarla analiz edilmesi, normal ve anormal davranışın tespit edilip gerekli tepkinin verilmesidir. Amaç önce algılamak (detect), sonra hızla iyileşip eski hale dönebilmektir.

Denetim izi analizleri özellikle sıfırıncı gün (zero-day) saldırılarını tespit etmeye, dinamik kurallar tanımlamaya ya da statik kurallar kullanılıyorsa bunları güncelleyip iyileştirmeye (refine) imkân verir. Bölüm güvenlik bilgi ve olay yönetimiyle biter.

Denetim izi analizi ve SIEM başlıkları bu kayıtta işlenmedi; ders bağlantı sorunları nedeniyle uygulama seviyesinde loglama konusunda bitirildi ve kalan kısım için slaytlara yönlendirme yapıldı.

## 3. Temel kavramlar: güvenlik denetimi ve denetim izi

Güvenlik denetimi terminolojisi RFC'de yayımlanan internet güvenliği sözlüğünden alınabilir.

<!-- BELİRSİZ: Altyazıda "RFC 4449" geçiyor; Internet Security Glossary büyük olasılıkla RFC 4949'dur. -->

**Güvenlik denetimi (security audit):** sistem kayıtlarının ve etkinliklerinin bağımsız olarak incelenmesidir. Bu inceleme üç amaçla yapılır:

- güvenlik politikalarına ve belirlenen güvenlik prosedürlerine uyulup uyulmadığını belirlemek,
- güvenlik açıkları ya da güvenlik ihlalleri (sızmalar) olup olmadığını belirlemek,
- sonuçta politikalarda değişiklik yapma ya da yeni önlemler alma kararlarına destek olmak.

Hoca bunun normal bilgisayar sisteminden bağımsız bir gözlem sistemi olduğunu vurgular.

**Güvenlik denetim izi (security audit trail):** sistem etkinliklerinin, sistemin davranışının ve buna bağlı çevresel ve yapısal işlemlerin kronolojik olarak kaydedilmesidir. Bu terimlerin ayrıntıları açık erişimli RFC belgelerinden indirilerek incelenebilir.

## 4. Güvenlik denetimi ve alarm modeli (X.816)

ITU-T'nin X.816 önerisindeki güvenlik denetimi ve alarm modeli slaytta şekil olarak verilir (ekrandan, 00:50:00). Şekildeki bağlantılar şöyledir:

```text
Event discriminator --Alarm--> Alarm processor --> Action
Event discriminator --Audit message--> Audit recorder
Alarm processor --> Audit recorder
Audit analyzer --> Audit recorder
Audit analyzer --Alarm--> Alarm processor
Audit recorder --Audit record--> Security audit trail
Security audit trail --> Audit analyzer
Security audit trail --> Audit provider --> Audit trail examiner
Security audit trail --> Audit archiver --> Archives
Audit trail examiner <--> Audit archiver
Audit trail examiner --> Security reports
```

### 4.1 Olay ayrıştırıcı (event discriminator)

Yazılım üzerine kurulmuş, yazılımın içine gömülü bir mantıktır. Sistemin tüm etkinliklerini izler ve bizim belirlediğimiz güvenlik parametrelerine göre güvenlikle ilgili olayları algılar. Önceden belirlenmiş kurallara göre güvenlik etkinliklerini topladıktan sonra iki temel işlevi vardır: birincisi bu etkinliklere bağlı olarak alarm üretmek, ikincisi bunları ileride analiz edilmek üzere kayda göndermektir.

### 4.2 Denetim kaydedici (audit recorder)

Algılanan her türlü olayı belli bir yapıya göre kaydedilebilir biçime çeviren modüldür ve bunları denetim izine (veritabanı ya da disk) kayıt (record) olarak yazar. Kaydedicinin iki besleme kaynağı vardır: denetim mesajlarını ayrıştırıcıdan alır; ayrıca alarm analizine göre yeni kayıtlar oluşturulması gerekiyorsa kaydedici güncellenebilir. Denetim analizi hem logdan sızmanın algılanmasında hem de kuralı tanımlanmamış bir anomalinin tespitinde kullanılır; analiz sonuçlarına göre kaydedicide değişiklik yapılıp kayıt mekanizması güncellenebilir.

### 4.3 Alarm işleyici (alarm processor)

Belirlenmiş güvenlik parametrelerine göre alarm prosedürünü işleten modüldür. Ürettiği şey bir eylemdir (action): alarmla ilgili bir mesaj gönderilebilir; fiziksel bir sızma, güvenlik kamerasıyla algılanan bir hırsızlık ya da yangın varsa siren ya da alarm çaldırılabilir. Eylem parametreleri, ayrıştırıcıdan gelen alarm prosedürlerine ve analizler sonucundaki alarm yapılarına göre belirlenir.

### 4.4 Güvenlik denetim izi ve denetim analizcisi

Güvenlik denetim izi, olaylara göre oluşturulmuş ve mesajlarla gelen kayıtların tutulduğu mekanizmadır.

Denetim analizcisi (audit analyzer) hocanın deyişiyle denetim mekanizmasının kalbidir. Denetim izine kaydedilmiş verileri analiz eder, belli örüntü (pattern) ve etkinliklere göre normal ve anormal davranışı belirler. Buna göre hem kaydediciye yeni kayıt parametrelerinin girilmesini sağlar hem de alarm mekanizmasının alarm prosedürlerini günceller. IDS ve IPS işini tetikleyen yapı olarak düşünülebilir. Analizci kural tabanlı olabilir, yapay zekâ tabanlı olabilir ya da güncel olarak tüm etkinliklere göre öğrenen derin öğrenme tabanlı olabilir. Hoca bu konuda ciddi akademik çalışmalar bulunabileceğini söyler.

### 4.5 Arşivleyici, sağlayıcı, inceleyici ve raporlar

Geçmiş denetim kayıtları hem hukuki gereklilikler hem de geçmişe dönük kayıt tutabilmek için saklanır; bu mekanizma denetim arşivleyicidir (audit archiver). Birden fazla sistemi olan bir kurumda ya da büyük bir devlet kuruluşunda farklı sistemlerden gelen denetim verilerini toplayıp genel politika belirlemek için denetim izi inceleyici (audit trail examiner) kullanılır; muhtelif denetim verileri incelenip güvenlik raporları çıkarılır. Hoca bunun standart bir model olduğunu, internetten de bulunabileceğini söyler.

## 5. Dağıtık denetim izi modeli

Yine X.816'dan alınan dağıtık denetim izi modeli (ekrandan, 00:55:00), birden fazla sistemi yöneten büyük kurumlar içindir. Tek bir denetim izi yerine birden fazla noktadan gelen denetim izleri ortak bir yerde toplanır ve merkezi olarak depolanır. Bilinen dağıtık yapılardaki gibi her sitede bir dağıtıcı (dispatcher) bulunur; kenardaki bu dağıtıcılar kayıtları belli periyotlarla merkeze gönderir.

```text
Security audit trail (site 1) --> Audit dispatcher --\
                                                      --> Audit trail collector --> Security audit trail (merkez)
Security audit trail (site 2) --> Audit dispatcher --/
```

## 6. Common Criteria güvenlik denetimi sınıf ayrışımı

Sonraki şekil (ekrandan, 01:00:00) güvenlik denetimi işlevlerinin adım adım ayrıştırılmış halidir. Hoca bunu kitapta da verilen akademik bir çalışma olarak tanıtır; şeklin başlığı "Common Criteria Security Audit Class Decomposition"dır. En üstte ana çatı olarak güvenlik denetimi (security audit) vardır.

| Sınıf | Alt bileşenler |
|---|---|
| Data generation (veri üretimi) | Audit data generation; User identity association |
| Event selection (olay seçimi) | Selective audit |
| Event storage (olay depolama) | Protected audit trail storage → Guarantees of audit data availability; Action in case of possible audit data loss → Prevention of audit data loss |
| Automatic response (otomatik yanıt) | Security alarms |
| Audit analysis (denetim analizi) | Potential violation analysis → Profile based anomaly detection; Simple attack heuristics → Complex attack heuristics |
| Audit review (denetim incelemesi) | Audit review; Restricted audit review; Selectable audit review |

### 6.1 Veri üretimi

Güvenlik denetimi yapabilmek için önce güvenlik kayıtlarının olması gerekir; ilk adım bu verinin oluşturulmasıdır. Bu adım denetimin seviyesini belirler, denetlenebilecek olayların tanınmasını ve kimliklendirilmesini, denetimle ilgili en az bilgilerin belirlenmesini sağlar. İki alt bileşeni vardır: denetim verisinin üretilmesi (hangi olaylara ait verilerin inceleneceğinin belirlenmesi) ve kullanıcı kimliğinin bu veriyle ilişkilendirilmesi.

### 6.2 Olay seçimi

Sistem çok sayıda etkinliği kaydeder, ama her normal kullanıcı davranışı ya da her etkinlik değil, belirli kurallara göre seçilen olaylar denetlenmelidir. Hocanın örnekleri: başarısız oturum açma denemeleri, verilere erişimler, disklerde kopyalama ve silme etkinlikleri, politikaların bulunduğu kural dosyalarına ulaşma çabaları, ağ yapılandırmalarına ya da işletim sisteminin ana klasörlerine erişim. Bunları seçmek henüz hepsini kaydetmek anlamına gelmez; kayıt mekanizmasının ayrıca kurulması gerekir.

### 6.3 Olay depolama

Seçilen olaylara göre kaydedilen verilerin saldırgan tarafından değiştirilmesini ya da onlara müdahale edilmesini engelleyecek mekanizmalar kurulmalıdır.

> **Hocanın vurgusu:** Saldırgan sisteme girdiğinde (initial access), herhangi bir eylemde bulunmadan önce iki şey yapar. Birincisi, daha sonra tekrar girebileceği mekanizmaları kurar. İkincisi, denetim kayıtlarındaki ve loglardaki ilgili alanları değiştirerek ayak izlerini yok eder. Denetim loglar üzerinden yapıldığına göre kayıtlar güvenli biçimde tutulmalı, silinmeye ve değiştirilmeye karşı önlemler bu aşamada alınmalıdır.

### 6.4 Otomatik yanıt

Belli saldırı örüntülerine göre otomatik yanıtlar belirlenmelidir. Hocanın örnekleri: bir porttan çok fazla etkinlik geliyorsa o portun kapatılması; belli IP'lerden trafik geliyorsa o paketlerin düşürülmesi (drop); diskteki belirli kayıtların silinmesiyle ilgili bir durum varsa gerekli eylemin alınması; müdahale ekiplerine SMS gönderilmesi ya da arama yapılması.

### 6.5 Denetim analizi

Güvenlik altına alınan tüm veriler analiz edilerek potansiyel ihlal analizi yapılır. İki yöntem vardır. Birincisi klasik, kural tabanlı yöntemdir: politikalara göre tanımlı kurallar vardır, denetim logları ve izleri içinde bu örüntüye uyan olaylar aranır ve eylem alınır. İkincisi daha karmaşıktır: yapay zekâ ya da derin öğrenme yöntemleriyle sisteme belli saldırı örüntüleri öğretildikten sonra veriler analiz edilir, yeni saldırılar tespit edilir ve bunlara göre kural belirlenir ya da yapı güncellenir. Hoca denetim analizinin nihai hedefinin bu olduğunu söyler.

### 6.6 Denetim incelemesi

Denetim kayıtlarının genel olarak gözden geçirilmesidir (review). Kayıtların doğrudan güvenlikle ilgili olmayan yönleri, örneğin sistem yüklerinin ve sistem kullanımının analizi ve güvenliği doğrudan ilgilendirmeyen politikaların belirlenmesi de bu kapsamdadır. Genel inceleme, kısıtlı denetim incelemesi ya da belli bir amaca yönelik (seçilebilir) inceleme olabilir. Hoca bu ayrışımın sistem denetiminin aşama aşama bölünmüş hali olarak daha düzenli bir yapı verdiğini söyler.

> **Ek bilgi (derste anlatılmadı):** Common Criteria (ISO/IEC 15408), bilgi teknolojisi ürünlerinin güvenlik değerlendirmesi için uluslararası bir standarttır; güvenlik denetimi gereksinimleri bu standartta FAU sınıfı altında tanımlanır. Şekildeki ayrışım büyük olasılıkla bu sınıfın ailelerini göstermektedir.

## 7. Olay tanımı ve olay algılama

### 7.1 Olay tanımı (event definition)

Denetim kayıtları tutulacaksa ya da sistemi denetleyecek mekanizma kurulacaksa önce olaylar tanımlanmalıdır. Her türlü etkinliği kayda almak uygulanabilir değildir ve pratik bir anlamı yoktur. Olay tanımı, sistemdeki tüm etkinlikler arasından denetim altına alınacak olayların belirlenmesidir. Hocanın saydığı genel kriterler:

- sistemdeki nesnelere, disklere ve harici aygıtlara erişim; bir donanımın ya da nesnenin silinmesi,
- kullanıcı haklarının ve yeteneklerinin kötüye kullanılması, değiştirilmesi ya da silinmesi,
- nesnelerin ya da disklerdeki verilerin güvenlik özelliklerini değiştirme çabaları,
- bir politikaya göre ya da üçüncü parti yazılımların yaptığı güvenlik politika analizleri sonucunda belirlenen olaylar: güvenlik politikalarını atlatmaya (bypass) yönelik çabalar, kimlik ve yetki mekanizmalarının kullanımı,
- operatör ya da kullanıcıların güvenlikle ilgili eylemleri,
- sistemden harici cihazlara ya da harici cihazlardan sisteme veri aktarımı.

### 7.2 Olay algılama

Olaylar seçildikten sonra her yapılan eylemi değil, şüpheli davranışın takılacağı kancalar (hook) belirlenmelidir ki denetim mekanizması çalışabilsin. Bu iki biçimde yapılabilir: belli parametreler tanımlayarak loglama yapmak ya da sistem etkinliklerini yakalayan, anomaliyi tespit edip eylem üreten yazılımlar kullanmak. Olay ya da denetim analiz yazılımlarının çıktılarına göre de yapılabilir. Amaç, sisteme etkisi az da olsa olan işlevleri belirleyip kayıt altına alabilmektir.

## 8. Uygulama rehberleri (ISO 27002)

Slayttaki uygulama rehberleri (ekrandan, 01:10:00) ISO 27002 (Code of Practice for Information Security Management) belgesinden özetlenmiştir:

- Agree on audit requirements with appropriate management (denetim gereksinimleri uygun yönetimle kararlaştırılmalı)
- Scope of technical audit tests should be agreed and controlled (teknik denetim testlerinin kapsamı kararlaştırılmalı ve kontrol edilmeli)
- Audit tests should be limited to read-only access to software and data (denetim testleri yazılım ve veriye salt okunur erişimle sınırlı olmalı)
- Access other than read-only should only be allowed for isolated copies of system files (salt okunur dışındaki erişime yalnız sistem dosyalarının yalıtılmış kopyalarında izin verilmeli)
- Requirements for special or additional processing should be identified and agreed (özel ya da ek işlem gereksinimleri belirlenmeli ve kararlaştırılmalı)
- Audit tests that could affect system availability should be run outside business hours (sistem erişilebilirliğini etkileyebilecek denetim testleri mesai dışında yapılmalı)
- All access should be monitored and logged to produce a reference trail (tüm erişimler izlenip loglanarak bir referans izi oluşturulmalı)

Hoca maddeleri şöyle açıklar. İlk adım, hangi etkinliklerin hangi hukuki ya da yönetimsel amaçlarla kayıt altına alınacağına ilişkin gereksinimlerin yönetimce onaylanmasıdır. Sonra denetimler teknik olarak test edilip kontrol edilir. Kayıt almak sisteme yük bindirir; ayrıca kayıt tutmak bazen hukuki bir zorunluluk, bazen de KVKK kapsamında bazı kısıtlamalara tabi olabilir. Bu konularda uzlaşılmalı ve testlerden sonra denetim mekanizmasının çalıştığı kontrol edilmelidir.

Testler ve kontroller işleyen sisteme yalnız okuma yönünde erişmelidir; sistem parametrelerine ya da yazılımlara yazmak, değiştirmek gerekmemelidir. Aksi halde sistemi işlemez hale getirme riski vardır. Yazma ya da değiştirme gerekiyorsa bu canlı sistemde değil, izole ortamlarda canlı sistemin kopyaları üzerinde yapılmalıdır. Ek donanım ya da ek işlem gerekiyorsa gereksinimler belirlenip yönetimin onayı alınmalıdır. Denetim mekanizması devreye alındığında sisteme getireceği yükler belirlenmeli, buna göre bazı etkinliklerin mesai dışında yapılması planlanıp test edilmelidir.

## 9. Ne toplanmalı?

Her şeyi kaydetmenin ayrıca maliyeti olduğu için neyin toplanacağı, kaydedileceği, izleneceği ve denetleneceği belirlenmelidir. Slayttaki liste (ekrandan, 01:15:00):

- Events related to the use of the auditing software (denetim yazılımının kullanımıyla ilgili olaylar)
- Events related to the security mechanisms on the system (sistemdeki güvenlik mekanizmalarıyla ilgili olaylar)
- Events that are collected for use by the various security detection and prevention mechanisms (çeşitli güvenlik algılama ve önleme mekanizmalarının kullanımı için toplanan olaylar)
- Events related to system management and operation (sistem yönetimi ve işletimiyle ilgili olaylar)
- Operating system access (işletim sistemi erişimi)
- Application access for selected applications (seçili uygulamalara erişim)
- Remote access (uzaktan erişim)

### 9.1 X.816'daki denetlenebilir öğeler

Hoca X.816'daki tablolardan güvenlikle ilgili seçilebilecek öğeleri sayar:

- Bağlantıyla ilgili: bağlantı istekleri, onaylanmış bağlantılar, bağlantı kesme istekleri, onaylanmış bağlantı kesmeleri, bağlantı istatistikleri.
- Güvenlik servisiyle ilgili: güvenlik servisi istekleri, güvenlik mekanizmalarının kullanımı, güvenlik alarmları.
- Yönetimle ilgili: yönetim işlemleri, yönetim bildirimleri.
- En azından: reddedilen erişimler, yetkiler, özellik değişiklikleri, nesne oluşturma, nesne silme, nesne değiştirme, ayrıcalık (privilege) kullanımı.

> **Hocanın vurgusu:** Bu liste tamamen uygulamaya özgüdür; kendi sisteminizde listeyi genişletebilir ya da daraltabilirsiniz.

### 9.2 ISO 27002'nin önerdiği denetim alanları

Loglarla ilgili anahtar olaylar: oturum açma ve kapama (logon/logoff) etkinlikleri, cihaz kimliği ve konumu, ayrıcalık kullanımı, sistem yapılandırmasında yapılan değişiklikler, ağ adresleri ve kullanılan protokoller. Ayrıca kullanıcıların uygulamalarda yaptığı her türlü işlem: oturum açma/kapama, veritabanı seçildiyse tabloya ekleme (insert), tabloya erişim, tabloda arama ya da belli kurallarla listeleme. Hoca bu iş için kılavuz olarak iki belge gösterir: ISO 27002 ve X.816.

## 10. Denetim izi örnekleri ve fiziksel erişim

### 10.1 NIST SP 800-12'den denetim izi örnekleri

Hoca örnek logların NIST SP 800-12 belgesinden (1995'te yayımlanan "An Introduction to Computer Security: The NIST Handbook") alındığını söyler. Şekil üç bölümden oluşur (ekrandan, 01:20:00).

(a) Kimlik doğrulama mesajlarını gösteren örnek sistem log dosyası (Linux sistemindeki bir örnek):

```text
Jan 27 17:14:04  host1  login: ROOT LOGIN console
Jan 27 17:15:04  host1  shutdown: reboot by root
Jan 27 17:18:38  host1  login: ROOT LOGIN console
Jan 27 17:19:37  host1  reboot: rebooted by root
Jan 28 09:46:53  host1  su: 'su root' succeeded for user1 on /dev/ttyp0
Jan 28 09:47:35  host1  shutdown: reboot by user1
Jan 28 09:53:24  host1  su: 'su root' succeeded for user1 on /dev/ttyp1
Feb 12 08:53:22  host1  su: 'su root' succeeded for user1 on /dev/ttyp1
Feb 17 08:57:50  host1  date: set by user1
Feb 17 13:22:52  host1  su: 'su root' succeeded for user1 on /dev/ttyp0
```

Hoca burada konsoldan root girişini, kapatma ve yeniden başlatmayı, `su` komutuyla root yetkisine geçişi gösterir.

(b) E-posta teslim sistemi için uygulama düzeyi denetim kaydı: kime, ne zaman, hangi yoldan e-posta geldiği ve gönderildiği.

```text
Apr 9 11:20:22  host1  AA06370:  from=<user2@host2>, size=3355, class=0
Apr 9 11:20:23  host1  AA06370:  to=<user1@host1>, delay=00:00:02,stat=Sent
Apr 9 11:59:51  host1  AA06436:  from=<user4@host3>, size=1424, class=0
Apr 9 11:59:52  host1  AA06436:  to=<user1@host1>, delay=00:00:02, stat=Sent
Apr 9 12:43:52  host1  AA06441:  from=<user2@host2>, size=2077, class=0
Apr 9 12:43:53  host1  AA06441:  to=<user1@host1>, delay=00:00:01, stat=Sent
```

(c) Kullanıcıların çalıştırdığı komutların kronolojik listesini gösteren kullanıcı logu:

```text
rcp      user1  ttyp0  0.02 secs Fri Apr 8 16:02
ls       user1  ttyp0  0.14 secs Fri Apr 8 16:01
clear    user1  ttyp0  0.05 secs Fri Apr 8 16:01
rpcinfo  user1  ttyp0  0.20 secs Fri Apr 8 16:01
nroff    user2  ttyp2  0.75 secs Fri Apr 8 16:00
sh       user2  ttyp2  0.02 secs Fri Apr 8 16:00
mv       user2  ttyp2  0.02 secs Fri Apr 8 16:00
sh       user2  ttyp2  0.03 secs Fri Apr 8 16:00
col      user2  ttyp2  0.09 secs Fri Apr 8 16:00
man      user2  ttyp2  0.14 secs Fri Apr 8 15:57
```

> **Ders sonrası not:** Hoca 01:21:43 civarında bu belge için "ITU'nun SP 800-12 dokümanı" dedi; SP 800-12 bir NIST belgesidir. Hoca da daha önce (01:19:55) belgeyi NIST olarak anmıştı.

### 10.2 Denetim izine fiziksel erişim

Loglara analiz ve inceleme (review) için erişilir. Logların depolandığı yapıya fiziksel erişim kartlı sistemle, biyometrik sistemle ya da belli bir alarma bağlı olarak sağlanabilir. Bu erişimle ilgili kaydedilecek konular:

- tarih, gün, saat ve konum,
- kullanıcının erişim talepleri,
- kabul edilen (onaylanan) ve reddedilen erişim talepleri,
- denetim loglarının fiziksel olarak eklenmesi, değiştirilmesi ya da silinmesi girişimleri,
- ihlal durumunda ilgili personele mesaj gönderilmesi.

## 11. Denetim izi verisinin korunması

Hoca RFC 2196 (Site Security Handbook) belgesinin denetim kayıtlarının depolanması için seçenekler sunduğunu söyler (ekrandan, 01:25:00):

| Seçenek | Özellikler |
|---|---|
| Read/write file on host (host üzerinde okuma/yazma dosyası) | Kolay, en az kaynak gerektirir, anında erişim; saldırgana karşı savunmasız |
| Write-once/read-many device (bir kez yazılır, çok kez okunur aygıt) | Daha güvenli ama daha az kullanışlı; sürekli kayıt ortamı tedariki gerekir; erişim gecikebilir, hemen erişilemeyebilir |
| Write-only device (yalnız yazılır aygıt) | Kâğıt iz sağlar; büyük ya da ağlı sistemlerde ayrıntılı denetim verisi yakalamak için pratik değil; kalıcı ve hemen erişilebilir log gerektiğinde yararlı |
| Must protect both integrity and confidentiality (bütünlük ve gizlilik birlikte korunmalı) | Şifreleme, dijital imza, erişim kontrolü |

Hocanın açıklamaları şöyledir. Kayıtları host üzerindeki sistemde tutmak ek yatırım gerektirmez, ama saldırganlara karşı daha kırılgandır; sistemde bir açık varsa loglara da ulaşılabilir. Silinemeyen aygıtlarda bir kez yazılır, defalarca okunur ama silinemez; bu daha güvenlidir, ama kayıtlar arttıkça sürekli yeni kayıt alanı eklemek gerekir ve medya büyüdükçe içinde arama, analiz ve özellikle anlık arama zorlaşır. Yalnız yazılır aygıtlarda, örneğin loglar bir satır yazıcıya dökülerek, silinebilecek bir medyaya kayıt yapılmamış olur; ama büyük ağ sistemlerinde kayıt sayısı çok fazla olacağı için ciddi bir israftır. Dördüncü yöntem, hem bütünlük hem gizlilik için kayıtları aynı ya da başka bir yerde şifreli ortamda tutmak; şifreleme, dijital imza ve erişim kontrolüyle korumaktır.

## 12. Loglama işlevinin gerçeklenmesi: Windows ve UNIX syslog

### 12.1 Genel ilke

Güvenlik denetimi etkinliğinin ilk adımı başlangıç denetim verisinin yakalanmasıdır. Bunun için yazılımlara (işletim sistemi yazılımı ya da üçüncü parti yazılımlar) kancalar ya da yakalama noktaları (capture point) tanımlanır ve olaylar depolanmaya başlanır. Loglama yeteneği, log yazılımlarının ve loglama yeteneği olan uygulama yazılımlarının yetenekleriyle sınırlıdır; işletim sistemine ve uygulamaya göre değişir, bu yüzden bu yetenekler göz önünde bulundurulmalıdır.

### 12.2 Windows olay logu

Slayttaki tanım (ekrandan, 01:30:00): olay (event), ilginç bir durumu tanımlayan bir varlıktır. İçeriği:

- sayısal bir kimlik kodu (numeric identification code),
- bir özellik kümesi (set of attributes),
- isteğe bağlı kullanıcı verisi (optional user-supplied data).

Üç tür olay logu vardır:

- System: sistemle ilgili uygulamalar ve sürücüler,
- Application: kullanıcı seviyesi uygulamalar,
- Security: Windows LSA (Local Security Authority).

Windows olay şemasının öğeleri arasında Windows Event Log tarafından belirlenen ikili veri (binary data), kanal bilgisi ve kullanıcı güvenlik kimliği (SID) vardır. Şema XML biçimindedir; ayrıntıları Microsoft belgelerinde bulunabilir. Hocanın gösterdiği Windows logu örneğinde şu alanlar yer alır: tür (audit), kaynak (security), kategori, olay kimliği (event ID), olayın tarihi ve saati, olayı üreten kullanıcı ve makine.

Windows olay kategorileri hocanın saydığı biçimiyle: hesap oturum açma (account logon) logları, hesap yönetimi logları, dizin servisi erişimi logları, nesne erişimi logları, politika değişiklikleri logları, ayrıcalık kullanımı logları ve oturum açma/kapama (logon) olayları.

### 12.3 UNIX syslog

Hoca en yaygın iki işletim sisteminden ikincisi olarak Linux'a geçer. Syslog, tüm UNIX/Linux türevlerinde bulunan genel amaçlı loglama mekanizmasıdır (ekrandan, 01:35:00). Öğeleri:

| Öğe | Görevi |
|---|---|
| `syslog()` | Birçok standart sistem aracının başvurduğu ve uygulama programlarının kullanabildiği API |
| `logger` | Sistem loguna tek satırlık kayıt eklemek için kullanılan komut |
| `/etc/syslog.conf` | Sistem log olaylarının kaydını ve yönlendirmesini denetleyen yapılandırma dosyası |
| `syslogd` | Log olaylarını alan ve yönlendiren daemon |

Hoca `logger` komutunun, kullanıcının kendi belirlediği politikaya göre log yazmak istediğinde kullanılabileceğini belirtir.

Syslog'un temel servisleri ilgili olayların yakalanması, depolanması ve mesajların yerel ya da merkezi makinelere belli protokollerle iletilmesidir. Ek olarak şu özellikler eklenebilir: filtreleme, log analizi, belli olaylara göre yanıt mekanizmaları, alternatif mesaj biçimleri, log dosyasının şifrelenmesi, logların dosya yerine veritabanına kaydedilmesi ve belli bir sınır (hız sınırı) konması.

### 12.4 Syslog protokolü

Slayttaki tanım (ekrandan, 01:40:00): syslog protokolü, hostların IP üzerinden syslog sunucularına olay bildirim mesajları göndermesini sağlayan bir taşıma mekanizmasıdır. Çok genel bir mesaj biçimi sunar ve süreçlerin, uygulamaların logladıkları olaylar için uygun kurallar kullanmasına izin verir. Yaygın sürümü, California Üniversitesi Berkeley Software Distribution (BSD) UNIX/TCP/IP gerçeklemelerinde geliştirilmiştir; OpenBSD ve Linux gibi sistemlerde de bulunur. Hoca bunun TCP ya da UDP üzerine geliştirilmiş bir alt protokol olduğunu söyler.

Neden gerekli olduğunu dersin başındaki dağıtık denetim modeline bağlar: sisteme bağlı tüm sunuculardaki etkinliklerin merkezi olarak analiz edilebilmesi için log verilerinin toplanması gerekir; syslog bu amaçla geliştirilmiş mesajlaşma protokolüdür.

BSD syslog biçimindeki mesajın bölümleri:

- PRI: facility/severity (kaynak/önem) kodu,
- Header: zaman damgası ve host adı ya da IP adresi,
- Msg: program adı ve içerik.

Mesaj bir TCP paketi olarak oluşturulup karşı taraftaki syslog sunucusuna gönderilir; bu alışverişi `syslogd` daemon'ı sağlar. Hocanın gösterdiği örnek mesajda tarih, sunucu adı, SSH daemon'ı ve "Accepted publickey for ... from <IP>" biçiminde bir anahtar kabul kaydı vardır; bu kayıt daemon tarafından merkezi sunucuya gönderilir.

<!-- BELİRSİZ: Örnek syslog mesajının slaytı karelerde yok; içerik altyazıdan alındı. -->

Son olarak syslog facility'leri ve önem (severity) seviyeleri gösterilir. Hocanın saydığı facility'ler: çekirdek (kernel), kullanıcı süreçleri, e-posta sistemleri, sistem daemon'ları, FTP daemon'ı, DNS daemon'ı, oturum açma etkinlikleri, yazıcı etkinlikleri, saat (clock) daemon'ı, NTP alt sistemi.

<!-- BELİRSİZ: Facility/severity tablosunun slaytı karelerde yok; severity seviyeleri altyazıda sayılmadı. -->

> **Ek bilgi (derste anlatılmadı):** Klasik BSD syslog (büyük olasılıkla RFC 3164'te tanımlanan biçim) varsayılan olarak UDP 514 portunu kullanır; PRI değeri facility × 8 + severity olarak hesaplanır ve mesajın başında köşeli parantez içinde (ör. `<34>`) yazılır. Severity seviyeleri 0 (emergency) ile 7 (debug) arasındadır.

## 13. Uygulama seviyesinde loglama

Slayttaki maddeler (ekrandan, 01:45:00):

- Privileged applications present security issues (ayrıcalıklı uygulamalar güvenlik sorunu doğurur)
  - May not be captured by system/user-level audit data (sistem/kullanıcı seviyesi denetim verisiyle yakalanmayabilir)
  - Constitute a large percentage of reported vulnerabilities (bildirilen açıkların büyük bir yüzdesini oluşturur)
- Vulnerabilities exploited (sömürülen açıklar)
  - Lack of dynamic checks on input data (girdi verisinde dinamik denetim eksikliği)
  - Errors in application logic (uygulama mantığındaki hatalar)
- May be necessary to capture behavior of application beyond its access to system services and file systems (uygulamanın davranışını sistem servislerine ve dosya sistemlerine erişiminin ötesinde yakalamak gerekebilir)
- Two approaches to collecting audit data (denetim verisi toplamak için iki yaklaşım)
  - Interposable libraries (araya girebilen kütüphaneler)
  - Dynamic binary rewriting (dinamik ikili yeniden yazma)

Hoca bir uygulamayı şöyle düşünmeyi önerir: uygulamanın arka planda erişebildiği bölgeler vardır; kullanıcı uygulamaya girdiğinde ancak uygulamanın izin verdiği kadarına ulaşır. Yani bazı güvenlik görevleri uygulamaya yüklenmiş olur. Uygulamada bir açık varsa, örneğin doldurulan bir formda ya da giriş ekranında SQL enjeksiyonu, ya da program mantığından kaynaklanan tampon taşması (buffer overflow), kontrol mekanizması atlatılabilir. Bu durumda saldırgan programın kendi yetkileriyle sisteme ulaşabilir hale gelir. Bu yüzden uygulamaların da denetlenmesi ve loglanması önemlidir.

Uygulamaları loglamanın bir zorluğu, aynı uygulamanın dünyada çok sayıda kişi tarafından kullanılmasıdır; uygulamayla ilgili güvenlik önlemleri için yalnız bizim topladığımız denetim verisi yeterli olmayabilir. Bu yüzden denetim için başka kütüphanelerden de yararlanmak gerekir. Araya girebilen kütüphaneler (interposable libraries), uygulamayı yeniden derlemeden doğrudan eklenebilen ve denetim verisi üreten kütüphanelerdir. Hoca mekanizmayı bir şekil üzerinden anlatmaya başlarken bağlantı koptuğu için konu burada kalmıştır.

<!-- BELİRSİZ: Araya girebilen kütüphane mekanizmasının şekli ve dinamik ikili yeniden yazma derste anlatılamadı; karelerde de yok. -->

> **Ek bilgi (derste anlatılmadı):** Araya girebilen kütüphane yaklaşımında, uygulamanın çağırdığı paylaşılan kütüphane fonksiyonlarıyla aynı adı taşıyan fonksiyonlar içeren bir kütüphane, dinamik bağlayıcı aracılığıyla (ör. Linux'ta `LD_PRELOAD`) önce yüklenir; çağrı önce bu fonksiyona gelir, denetim kaydı üretilir, sonra asıl fonksiyon çağrılır. Dinamik ikili yeniden yazmada ise büyük olasılıkla çalışan programın makine kodu çalışma sırasında değiştirilerek izleme kodu eklenir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:45:36): Güvenlik denetiminde sistem kayıtları ve etkinlikleri ne için bağımsız olarak incelenir?

> **Cevap (derste verildi):** Güvenlik politikalarına ve prosedürlerine uyulup uyulmadığını, güvenlik açıkları ya da ihlalleri olup olmadığını belirlemek ve politikalarda değişiklik ya da yeni önlem kararlarına destek olmak için.

**Soru 2** (derste sözlü, 01:00:01): Bir saldırgan sisteme ilk eriştiğinde, herhangi bir eylemde bulunmadan önce ne yapar? Bu durum denetim mekanizmasının hangi aşamasını ilgilendirir?

> **Cevap (derste verildi):** Daha sonra tekrar girebileceği mekanizmaları kurar ve denetim kayıtlarındaki, loglardaki ilgili alanları değiştirerek izlerini siler. Bu yüzden olay depolama aşamasında kayıtlar silinmeye ve değiştirilmeye karşı korunmalıdır.

**Soru 3** (derste sözlü, 01:14:11): Neyi toplamalı, neyi kaydetmeliyiz? Her şeyi kaydetmek neden doğru değildir?

> **Cevap (derste verildi):** Kayıt mekanizmasının ek maliyeti ve sisteme yükü vardır; ayrıca hukuki kısıtlar doğabilir. Toplanacaklar: denetim yazılımının kullanımı, sistemdeki güvenlik mekanizmaları, algılama ve önleme mekanizmalarının kullandığı olaylar, sistem yönetimi ve işletimi, işletim sistemi erişimi, seçili uygulamalara erişim, uzaktan erişim (ekrandan, 01:15:00).

**Soru 4** (derste sözlü, 01:24:20): Denetim kayıtları nasıl güvence altına alınabilir? Seçeneklerin üstün ve zayıf yanları nelerdir?

> **Cevap (derste verildi):** Host üzerinde dosya (kolay, ucuz, hızlı ama saldırgana açık), bir kez yazılır/çok kez okunur aygıt (güvenli ama sürekli ortam gerektirir, erişim gecikebilir), yalnız yazılır aygıt (kâğıt iz, büyük sistemlerde israf) ve her durumda şifreleme, dijital imza ve erişim kontrolüyle bütünlük ve gizliliğin korunması (ekrandan, 01:25:00).

## Dersin Toparlaması

Bu derste güvenliğin bir kez kurulup bırakılan bir yapı değil, sürekli denetlenmesi gereken bir süreç olduğu fikrinden yola çıkılarak güvenlik denetimi ele alındı. Önce temel tanımlar verildi, ardından X.816'nın güvenlik denetimi ve alarm modeli ile dağıtık denetim izi modeli bileşen bileşen incelendi. Common Criteria sınıf ayrışımı üzerinden bir denetim mekanizmasının veri üretiminden olay seçimine, korumalı depolamadan otomatik yanıta, analize ve incelemeye kadar adımları anlatıldı. ISO 27002'nin uygulama rehberleri, neyin toplanması gerektiği, NIST SP 800-12'deki denetim izi örnekleri ve RFC 2196'daki log saklama seçenekleri işlendi.

Loglama işlevinin gerçeklenmesinde Windows olay logu ve UNIX syslog (öğeleri, servisleri ve protokolü) anlatıldı; uygulama seviyesinde loglamanın gerekçesi ve araya girebilen kütüphaneler yaklaşımına girilirken ders bağlantı sorunları nedeniyle bitirildi. Denetim izi analizi ve güvenlik bilgi ve olay yönetimi (SIEM) başlıkları bu kayıtta işlenmedi; hoca kalan kısmın daha çok örneklerden oluştuğunu, slaytlara bakılmasını ve soruların sonraki derste konuşulacağını söyledi. Yönetimsel bölümün son başlığı hukuki ve etik yönlerdir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
