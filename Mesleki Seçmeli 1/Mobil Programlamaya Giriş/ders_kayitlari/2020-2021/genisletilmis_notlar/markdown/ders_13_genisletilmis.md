# Ders 13 Genişletilmiş Notu: Android'de Arka Plan İşleri, Servisler ve Bildirimler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Arka plan işi nedir
- 2. İş parçacıkları: Thread, Handler ve ExecutorService
- 3. Yaygın arka plan yapılarına genel bakış
- 4. Android sürümleriyle gelen arka plan kısıtları
- 5. App Standby Buckets
- 6. Arka plan işlerinin kategorileri ve doğru çözümün seçimi
- 7. WorkManager ve foreground service
- 8. AlarmManager ve Service bileşeni
- 9. AsyncTask
- 10. IntentService, DownloadManager ve karar şeması
- 11. Enerji yönetimi, wake lock ve ekranı açık tutma
- 12. Bildirimler
- Örnek Sorular
- Dersin Toparlaması

## 1. Arka plan işi nedir

Bu haftanın konusu Android'de arka plan işlerinin (background task) yönetimidir. Dersin ikinci yarısında bildirimlere (notification) geçilir.

Hoca derse "arka plan işi dediğimizde aklınıza ne geliyor?" sorusuyla başlar. Bir öğrenci örnek verir: bir web servisine yedekleme yapmak, arka planda dosya indirmek ya da konumu bir web servisine göndermek. Bunlar kullanıcının birebir etkileşimde bulunmadığı işlerdir. Hoca örneklerin ötesinde biçimsel bir tanım ister ve özellikleri şöyle toplar:

- Kullanıcıyla etkileşimde olmayan, bir arayüze bağlı olmayan işlerdir.
- Genelde uzun sürerler. Milisaniyelerin ötesinde, saniyeler mertebesinde süren işlerdir.
- Kullanıcıyla etkileşimi olan bir aktivite tarafından başlatılmamışlardır.

Slayttaki ifadeyle her Android uygulamasının bir ana iş parçacığı (main thread) vardır. Bu iş parçacığı arayüzün ölçülmesi ve çizilmesi dahil arayüzü yönetir, kullanıcı etkileşimlerini koordine eder ve yaşam döngüsü olaylarını alır. Bitmap çözme, diske erişme ya da ağ isteği yapma gibi uzun süren hesaplama ve işlemler ayrı bir arka plan iş parçacığında yapılmalıdır. Genel kural olarak birkaç milisaniyeden uzun süren her şey bir arka plan iş parçacığına devredilmelidir (ekrandan, 00:35:00).

Bir sonraki slayttaki tanıma göre Android'de arka plan işleme (background processing), işlerin UI Thread olarak da bilinen ana iş parçacığından farklı iş parçacıklarında yürütülmesidir. Ana iş parçacığı görünümlerin oluşturulduğu (inflate edildiği) ve kullanıcının uygulamayla etkileştiği yerdir (ekrandan, 00:40:00).

Uzun işler ana iş parçacığında yapılırsa sorun, kullanıcının gördüğü ekranın donması ve bloklanmasıdır. Bu yüzden uzun işler başka yollarla yürütülür.

## 2. İş parçacıkları: Thread, Handler ve ExecutorService

Hoca bir senaryo verir: kullanıcı uygulamanız üzerinden bir dosya indirmek ya da ikincil bellekten bir dosya açmak istiyor. Android'in bunun için çözümü nedir?

**Soru:** Bir öğrenci emin olmadan "servisler olabilir mi?" diye sorar. **Cevap:** Hoca servislerin ağırlıklı olarak daha uzun sürecek ve kullanıcı arayüzünden bağımsız yapılar olduğunu söyler. Bir uygulama tarafından başlatılabilirler, ama iş yeterince uzun sürmeyecekse bir servis atamak doğru bir yaklaşım değildir. Daha kısa süren ama main thread'i bloklayacak bir iş için ek bir thread başlatılır.

Ana iş parçacığından ayrı yeni bir thread oluşturularak indirme işi ona verilebilir. İndirme yalnız bir örnektir. Giriş (login) sırasında sunucuya gidip kimlik doğrulama (authentication) ve yetkilendirme (authorization) onayı almak da yeri geldiğinde uzun süren bir iş sayılır. Thread yapısı Java'da bulunan, süreçleri alt parçalara ayırarak işleri asenkron yürütmeyi sağlayan ve birbirinden bağımsız yürüyebilen işleri farklı iş parçacıklarında çalıştırmak için ortaya konmuş bir yapıdır.

Hoca Android'in thread'e ek olarak başka hangi yapıları sunduğunu sorar. Bir öğrenci broadcast'leri önerir. Hoca broadcast'lerin de arka plan işi sayıldığını, ama onlara biraz sonra geleceklerini söyler. Başka bir öğrenci Handler'ı hatırlatır.

- **Handler:** Android tarafında tek bir thread'i yönetmek için kullanılır. Ana iş parçacığından ayrı tek bir iş yapılacaksa, örneğin bir veri tabanına bağlanıp bir sorgu çalıştırıp sonucunu almak gibi, Handler "biçilmiş kaftan"dır.
- **ExecutorService:** Birden fazla thread yönetmek için kullanılır. Bir thread pool oluşturur ve havuzdaki iş parçacıklarıyla ilişkiyi yönetir. Handler'dan önemli farkı, birden çok thread'i yönetmenin yanında bu thread'ler hakkında genel bilgi de vermesidir: thread'in ne kadar çalıştığı, ne kadar beklediği gibi. Böylece havuzdaki iş parçacıkları daha ayrıntılı yönetilebilir.

**Soru:** Java'da da Executor vardı, bu ondan farklı bir şey mi? **Cevap:** Java'daki yapının aynısıdır, Android'e özgü bir yapı değildir.

Handler ve ExecutorService Android tarafında kullanılabilecek en temel yapılardır. Amaç UI thread'i olabildiğince rahat bırakıp işleri delege etmektir.

## 3. Yaygın arka plan yapılarına genel bakış

Hoca yaygın arka plan işlerini sıralar:

- **Manifest'e kayıtlı broadcast receiver:** Sistemsel bir koşul oluştuğunda onu yakalamak için manifest'te bir bildirim yapılır. Koşul yakalanınca arka planda `onReceive` metodu çalışır. Bu tipik bir arka plan işidir.
- **JobScheduler ve WorkManager:** Kesin bir zamanı olmayan ama tahmini bir aralığı olan işler içindir. Örneğin bir güncellemenin gece yapılması istenir, ama tam saat ikide yapılması hedeflenmez. JobScheduler biraz daha eski API'lerle kullanılan yapıdır, WorkManager ise JobScheduler ile de uyumlu çalışan yapıdır.
- **AlarmManager:** Belirlenen saatlerde bir kez ya da saatlik, günlük, haftalık tekrar edecek şekilde iş çalıştırır.

Ders boyunca WorkManager ön plana çıkarılır. AlarmManager daha katıdır: belirlenen dakika ve saniyede çalışması gerektiği için kaynak tüketimi daha yüksektir. WorkManager ise bu konuda daha esnek davranabilir.

Arka plan işlemenin amaçları şunlardır: arayüz bloklanmasından olabildiğince kaçınmak (özellikle giriş-çıkış ve ağ işlerinde kullanıcı etkileşimini kesintiye uğratmamak), işleri delege ederek kaynakları verimli kullanmak ve performansı artırmak. Uygulamalarda görülen "Application Not Responding" hatalarının ve ekranın donmasının en önemli sebebi kısa sürmeyen işlerin main thread içinde yapılmasıdır. Hoca, broadcast receiver anlatılırken söylenenleri hatırlatır: `onReceive` metoduna, sensörlerin `onSensorChanged` ve `onAccuracyChanged` metotlarına uzun süren işler konmamalıdır.

## 4. Android sürümleriyle gelen arka plan kısıtları

Önde açık bir uygulamayı kapatınca kaynak tüketimi biter. Ama arka plana atılan her iş arka planda çalışmaya devam eder ve geliştiricinin onu unutma ihtimali vardır. Slayttaki ilk zorluk şudur: arka plan işleri RAM ve pil gibi sınırlı cihaz kaynaklarını tüketir ve doğru yönetilmezse kullanıcı deneyimi kötüleşir (ekrandan, 00:45:00).

Android 6.0'dan önce kullanıcıya ve programcıya inanılmaz bir özgürlük tanınıyordu. İstenen iş arka plana atılıyor ve arka planda sınırsız çalışabiliyordu. Bu RAM ve pil tüketimini çok olumsuz etkiliyordu. Android cihazlar daha büyük piller kullanmasına rağmen kullanıcıların pili çok kısa sürede bitiyor, aynı anda açık uygulamalar yüzünden bazı uygulamalar ANR hatası veriyordu. Android 6.0 ile birlikte çeşitli modlar ve önceliklendirme havuzları tanımlanarak kaynakların verimli kullanılması için mimari değişikliklere gidildi.

Slayttaki sürüm özeti şöyledir (ekrandan, 00:45:00):

- **Android 6.0 (API 23):** Doze modu ve app standby geldi. Doze modu ekran kapalıyken ve cihaz hareketsizken uygulama davranışını kısıtlar. App standby kullanılmayan uygulamaları ağ erişimi, işleri ve senkronizasyonları kısıtlanan özel bir duruma alır.
- **Android 7.0 (API 24):** Örtük (implicit) broadcast'ler sınırlandı ve Doze-on-the-Go geldi.
- **Android 8.0 (API 26):** Arka planda konum alma gibi arka plan davranışları daha da sınırlandı ve önbellekteki wakelock'lar bırakıldı.
- **Android 9 (API 28):** App Standby Buckets geldi. Uygulamaların kaynak istekleri kullanım örüntülerine göre dinamik olarak önceliklendirilir.

### 4.1 Doze modu

Hoca Doze modunu sınıfa sorar. Bir öğrenci yazılımsal bir çözüm olduğunu hatırlar. Başka bir öğrenci, telefon ekranı kapalı bırakıldıktan bir süre sonra arka plan işlemlerinin çoğunun durdurulduğunu söyler. Hoca bunu doğrular ve bir örnek ister. Örnek olarak anlık mesajlaşma uygulamasını verir: uygulamayı kapatıp ekranı söndürdüğünüzde mesaj gelirse yine haber verilir. Bir öğrenci bunun için Firebase Cloud Messaging (FCM) kullanıldığını hatırlatır. Hoca push notification'ın ayrı tartışılması gereken bir yapı olduğunu söyler ve asıl anlatmak istediği noktaya geçer.

Telefon kapalıyken belli bir saatte güncelleme yapılacaksa bunu arka planda takip eden bir şeyler olmalıdır. Broadcast receiver'lar da takip edilir. Bunların hepsi arka planda belli sıklıklarla kontrol edilir. Uygulamadaki verinin belli periyotlarla sunucuya aktarılması ya da bulutta güncellenen bir dosyanın telefona yansıtılması gibi senkronizasyonların sıklığı yüksek olursa telefon enerjiyi çabuk tüketir. Android şunu der: telefonu kullanmıyorsanız ve ekran kapalıysa, cihazın hareketsiz olduğunu tespit edip arka plandaki konum güncellemelerinin sıklığını azaltırım. Böylece yer değiştirmiyorken ya da telefonu kullanmıyorken bilgi akışı kesik kesik olur. Hocanın kabaca verdiği örnekte normalde saniyede bir olan güncelleme yarım dakikada ya da dakikada bire iner.

Android 7 ile gelen Doze-on-the-Go hareketleri de izler: araçla mı gidiyorsunuz, yürüyor musunuz. Araçla seyahat eden telefon hareketsiz bir konumda değildir. Ama telefon ekran kapalıyken kullanılmadığını, yalnızca hareket halinde olunduğunu algılayabilirse arka plan servislerinde yine tasarruf yapar.

## 5. App Standby Buckets

Android 9 ile yeni bir bakış açısı gelir: telefondaki uygulamaların kullanım karakteristiklerine göre önceliklendirilmesi. Beş kategori oluşturulur. Kategoriler, uygulamaların ne sıklıkla ve ne kadar yakın zamanda kullanıldığına bakılarak oluşturulur.

Slayttaki maddeler şunlardır (ekrandan, 00:50:00):

- Sistem her uygulamayı dinamik olarak bir öncelik kovasına atar ve gerektikçe yeniden atar.
- Sistem, her uygulamanın kullanılma olasılığını makine öğrenmesiyle belirleyen önyüklü bir uygulamaya dayanabilir ve uygulamaları uygun kovalara atar.
- Bu sistem uygulaması cihazda yoksa sistem uygulamaları ne kadar yakın zamanda kullanıldıklarına göre sıralar.
- Daha aktif uygulamalar daha yüksek öncelik veren kovalara atanır ve daha çok sistem kaynağı alır.
- Kova özellikle uygulamanın işlerinin ne sıklıkla çalışacağını, uygulamanın alarmları ne sıklıkla tetikleyebileceğini ve yüksek öncelikli Firebase Cloud Messaging mesajlarını ne sıklıkla alabileceğini belirler.

Uygulamalar zaman içinde kova değiştirebilir, çünkü kullanım alışkanlıkları ve sıklıkları değişir. Bir uygulama bir kovaya girince hep orada kalmaz, kova belli aralıklarla güncellenir.

Hoca yapının amacını sorar. **Soru:** Bu yapının amacı nedir? Bir öğrenci, daha sık kullanılan uygulamalara daha fazla öncelik vererek kullanıcının günlük telefon kullanımını rahatlatmak olduğunu söyler. **Cevap:** Hoca kritik noktanın "öncelik" ile kastedilen şey olduğunu vurgular: önceliği yüksek olan uygulama daha fazla kaynak alır. Bütün mantık budur.

**Soru:** Kaynaktan kasıt yalnız servisler ve arka plan işlemleri mi, yoksa RAM'de daha geniş alan, depolamada kolaylık gibi şeyler de dahil mi? **Cevap:** RAM de dahildir. Yalnız arka plan işleri için değil, uygulamanın ihtiyaç duyacağı kaynaklar açısından da önemlidir. Bir uygulamaya ne kadar uzun süre verilirse bellek, CPU ve pil açısından o kadar çok kaynak tüketir. Yine de yapı ağırlıklı olarak arka plan işlerinde önceliklendirme yapmak için tasarlanmıştır.

Slayttaki not şöyledir: her üretici, aktif olmayan uygulamaların kovalara nasıl atanacağına dair kendi ölçütlerini koyabilir. Uygulamanın hangi kovaya atanacağını etkilemeye çalışılmamalı, onun yerine uygulamanın hangi kovada olursa olsun iyi davranması sağlanmalıdır. Uygulama şu anda hangi kovada olduğunu `UsageStatsManager.getAppStandbyBucket()` çağrısıyla öğrenebilir (ekrandan, 00:55:00).

> **Hocanın vurgusu:** Kovalardaki uygulamalar ön plana çekilmeye çalışılmamalıdır, Android bunu özellikle uyarır. Sistem kovaları kendi yönetir, her üreticinin cihazına göre farklı bir algoritmayla çalışır ve yapı dinamiktir.

### 5.1 Active

Şu anda kullanılan ya da çok yakın zamanda kullanılmış uygulamalar active kovasındadır. Slayttaki örneklere göre bir uygulama şu durumlarda active kovasındadır (ekrandan, 00:55:00):

- Uygulama bir activity başlatmıştır.
- Uygulama bir foreground service çalıştırıyordur.
- Uygulamanın, ön plandaki bir uygulamanın kullandığı bir content provider ile ilişkili bir sync adapter'ı vardır.
- Kullanıcı uygulamanın bir bildirimine tıklamıştır.

Active kovasındaki uygulamanın işlerine, alarmlarına ve FCM mesajlarına sistem hiçbir kısıtlama koymaz.

> **Hocanın vurgusu:** Uygulamanın bir launcher activity'si olması çok önemlidir. Launcher yoksa uygulama hiçbir zaman active kovaya giremez. Bazı uygulamalar launcher olmadan çalışabilir, ama geliştirdiğiniz uygulamanın active kovada olmasını istiyorsanız mutlaka bir launcher olmalıdır.

Foreground service'e örnek bir müzik uygulamasıdır. Uygulama arka plana atılsa da bildirim çubuğundaki bir bar üzerinden kontrol edilebilir. O anda kullanıcıyla doğrudan etkileşim ya da bir ekran tasarımı yoktur, kontrol bildirim çubuğundan yapılır.

### 5.2 Working set

Şu anda aktif olmayan ama gün içinde belli aralıklarla ziyaret edilen uygulamalardır. Hoca "working set" ifadesinin "şu anda kullanımda olan" diye çevrilemeyeceğini, burada sıklığın önemli olduğunu vurgular. Sosyal medya uygulamalarına gün içinde düzenli olarak girip çıkıldığı için bunlar working set'tedir. Diyet yapanların öğünlerde ya da su içtiklerinde kayıt yaptığı diyet uygulaması da sürekli açık olmayan ama gün içinde aktif olan bir uygulamadır. Bu gruptaki uygulamaların arka plan işlerine hafif bir kısıtlama getirilir.

### 5.3 Frequent

Slayttaki tanıma göre bir uygulama düzenli olarak ama her gün olmayacak şekilde kullanılıyorsa frequent kovasındadır. Slayttaki örnek, kullanıcının spor salonunda çalıştırdığı antrenman takip uygulamasıdır. Bu kovadaki uygulamaların iş çalıştırma ve alarm tetikleme yeteneğine daha güçlü kısıtlamalar konur ve yüksek öncelikli FCM mesajlarına bir üst sınır getirilir (ekrandan, 01:00:00). Hoca örneği açar: haftada 3-4 kez antrenman yapıp o andaki değerlerinizi kaydettiğiniz uygulama. Bu uygulamanın canı istediğinde arka planda bir işi hemen yapamaması için daha sert önlemler alınır. Hoca working set ile frequent arasındaki farkı şöyle özetler: gün içinde çok kullanılanlar working set, gün aşırı ya da günde bir kez kullanılanlar frequent.

**Soru (hocanın kendi sorduğu):** Telefonda çok fazla uygulama yoksa ve kaynaklar boştaysa bu sınırlamalar önemli mi? **Cevap:** Çok sorun olmaz, ama bütün işin vardığı nokta pil tüketimidir. Pil tüketimi ne kadar iyi yönetilirse kullanıcı memnuniyeti o kadar yüksek olur. Bütün bu önlemler birinci hedefte pili az tüketmek için alınır. Asıl hedef RAM'i az kullanmak değildir, ama kaynaklar az kullanılınca pil de doğal olarak az kullanılmış olur. Kovaların ne tür engellemeleri olduğu ve wake lock gibi özellikler için "power management restrictions" sayfasına bakılabilir.

### 5.4 Rare ve never

Çok ender kullanılan uygulamalar rare kovasındadır: yalnız seyahatte kullanılan otel rezervasyonu ya da gezi önerisi uygulamaları gibi, senede birkaç kez açılan uygulamalar. Bunların arka plan işlerine çok daha sert ve radikal kısıtlamalar getirilir. Çalıştırmak istedikleri işler işletim sistemi tarafından çeşitli kurallara bağlanır, kurallar sağlanmazsa arka planda çalışmaları engellenir. İndirilip kurulmuş ama hiç açılmamış (ya da bir kez açılıp bir daha uğranmamış) uygulamalar ise never kovasındadır. Kurulum sırasında belli arka plan yetenekleri verilmiş olsa bile Android bu uygulamalara çok az kaynak verir.

**Soru:** Bu kovalar sistem uygulamaları için de geçerli mi, örneğin işletim sistemiyle hazır gelen Google uygulamaları? **Cevap:** Hoca Android'in bu konuda özel bir ifadesine rastlamadığını, bir uygulama olarak bunların da dahil olması gerektiğini söyler. Ama kendi avantajına olduğu için Google'ın bir ayrıcalık yapıp yapmadığı konusunda soru işareti olduğunu belirtir. Bazı tarayıcıların çeşitli servisleri kapatılmazsa başka tarayıcılara göre çok daha fazla kaynak tükettiğini örnek verir ve şirketlerin kendi servislerine bu kısıtlamaları uygulamamayı seçmiş olabileceğini düşündüğünü, ama bu konuda bilgisi olmadığını ekler.

## 6. Arka plan işlerinin kategorileri ve doğru çözümün seçimi

Doze modu ve App Standby Buckets, sistemin otomatik olarak sağladığı ve geliştiricinin özel bir çalışma yapmadan faydalandığı özelliklerdir. Ama arka plan işlerini kendi içinde de kategorize etmek gerekir, çünkü Android bu kategorizasyona göre farklı seçenekler sunar: "bu soruya cevabın şuysa benim sunduğum şu seçeneği tercih etmelisin, bu daha verimli."

Arka plan işleri temelde üç kategoriye ayrılır:

- **Immediate:** hemen yapılması gerekenler.
- **Exact:** belirlenmiş kesin bir zamanda yapılması gerekenler.
- **Deferred:** belirli bir anda olmasa da belli bir süre içinde tamamlanması gereken, uygun bir zamanda çalıştırılabilecek, ertelenebilir işler.

**Soru:** Kesin bir zamanda çalışacak işler için hangi yapı kullanılır? Bir öğrenci broadcast'i önerir. **Cevap:** Broadcast tam karşılık değildir. Exact time'dan söz edilirken bir zaman kastedilir, bir olayın tetiklenmesi değil. Broadcast receiver olay tetiklenmesiyle çalışır: telefonu açıp kapatmak ya da şarja takmak gibi olay güdümlü durumları takip eder. Gece saat 2'de yapılacak bir iş ya da sabah 7'de çalacak bir alarm için tek karşılık AlarmManager'dır. Bu işler bir kez ya da birden fazla kez gerçekleşebilir.

Hemen çalışması gereken, yani anında arka planda başlatılacak ve UI thread'den ayrılması gereken uzun bir iş için iki seçenek vardır: WorkManager ve foreground service. Foreground service denince ilk akla gelen müzik uygulamasıdır. Uygulama açıkken activity üzerinden kullanılabilir, ama müzik başlatıldıktan sonra uygulama arka planda çalışmaya devam eder ve kullanıcı müdahale etmeden şarkıdan şarkıya, sırayla ya da karışık sırayla çalar.

Slayttaki "Choosing the Right Solution for Your Work" soruları şunlardır (ekrandan, 01:05:00):

- **Uygulamanın başlama ve bitiş zamanı üzerinde kesin kontrolü olması gerekiyor mu?** Örneğin bir müzik uygulaması kullanıcı çalmayı başlattığında müziği başlatmalı ve kullanıcı durdurana kadar çalmaya devam etmelidir. Buna karşılık log'ları periyodik olarak yükleyen bir uygulama yüklemenin tam ne zaman olduğunu önemsemez.
- **İş gerektiğinde kesilebilir mi?** Çok büyük bir dosya yükleyen bir uygulamada yükleme kesilirse bütün iş kaybolabilir ve yüklemenin baştan başlaması gerekir. Böyle bir durumda sistemin işi mümkünse kesmemesi istenir. Buna karşılık küçük log dosyalarını periyodik olarak yükleyen bir uygulamada herhangi bir yüklemenin kesilmesi sorun olmaz.
- **İş ertelenebilir mi, yoksa hemen mi yapılmalı?** Kullanıcı bir butona tıkladığında ağdan veri getirmek gerekiyorsa iş hemen yapılmalıdır. Ama log'ları sunucuya yüklemek, uygulamanın performansını ya da kullanıcı beklentilerini etkilemeden ertelenebilir.

Hoca kesilme sorusunu açar: çok büyük dosyalarla çalışırken kesinti olursa, hele Wi-Fi yerine mobil veri hattından indiriliyorsa, gigabaytlar boşu boşuna kullanılmış olur ve dosya tamamlanmadan iş iptal olur. Ertelenebilirlik için örnek: kullanıcının butona basarak istediği veri indirmesi anında yapılmalıdır, ama gece yedeklemesinin kesin bir saatte olmasına gerek yoktur, telefon şarjdayken gecenin herhangi bir anında yapılabilir.

Slayttaki diğer sorular da önemlidir:

- **İş cihaz koşullarıyla ilişkili mi?** Örneğin cihazın güç kaynağına bağlı olup olmaması bir koşul mudur? Bir yükleme yalnız Wi-Fi'ye bağlıyken ya da telefon kesintisiz bir güç kaynağına bağlıyken yapılacaksa bu koşulların sistem seviyesinde kontrol edilmesi gerekebilir.
- **İş hassas kullanıcı verisi toplamayı içeriyor mu?** Özellikle konum bilgisi kullanılırken bu önemlidir. Hocanın örneği navigasyon uygulamasıdır: araçla seyahat ederken sesli komutları takip edersiniz ve ekran boşu boşuna pil tüketmesin diye uygulamayı arka plana alırsınız. Müzik uygulamasında olduğu gibi bir foreground service ile arka planda hem konum takip edilir hem de bir dönemece gelince "sağa dön, 500 metre sonra sola dön, şeridini koru" gibi yönergeler verilmeye devam edilir. Bu tür bir uygulama geliştiriliyorsa foreground service uygundur.

## 7. WorkManager ve foreground service

Aradan sonra hoca WorkManager'dan devam eder. WorkManager özellikle ertelenebilir işler için ya da cihazın belirli koşulları sağladığı durumlar için (güç bağlantısı, ağ bağlantısının oluşması gibi) kullanılabilecek en yeni API'lerden biridir. JobScheduler ile uyumlu çalışır ve onun yeni sürümü gibi düşünülebilir. WorkManager yalnız belli koşullar oluşunca işi çalıştırmakla kalmaz, foreground service olarak da belli işlerin çalışmasından sorumlu olabilir.

Foreground service'ler belirli bir arayüz üzerinden kullanıcıyla iletişimdedir: bildirim alanı (notification tray), açılır diyalog kutusu ya da sesli komutlar üzerinden. Kullanıcının başlattığı bir işin kesintisiz tamamlanması önemliyse foreground service kullanılmalıdır. Müzik dinleme bunu gösterir: kesinti kullanıcıyı çok olumsuz etkiler, kaynak yüzünden kapatılması hoş olmaz.

Slayttaki maddeler şunlardır (ekrandan, 01:30:00):

- Hemen çalışması ve tamamlanana kadar yürümesi gereken, kullanıcının başlattığı işler için foreground service kullanılır. Foreground service, sisteme uygulamanın önemli bir şey yaptığını ve öldürülmemesi gerektiğini söyler.
- Foreground service'ler bildirim alanında kapatılamayan (non-dismissible) bir bildirimle kullanıcıya görünür.
- Foreground service'ler, uygulamanın işin ne zaman durup başlayacağı üzerinde kesin kontrolü olması gerektiğinde en uygundur.
- Örnek: müzik uygulaması.

> **Hocanın vurgusu:** Foreground service'ler arka plan işleri içinde en öncelikli, en korunan ve genelde sistem tarafından ortadan kaldırılma olasılığı çok düşük olan işlerdir.

**Soru:** Müzik uygulamasına ek olarak foreground service'e başka örnek? Bir öğrenci torrent ya da indirme uygulamalarını önerir, indirmenin kopmaması ve dosyanın bozulmaması için. **Cevap:** Hoca bunun tartışılır olduğunu söyler. Söylenen sebepten dolayı foreground service uygundur, ama her indirmeye müdahil olmak ve onu yönetmek gerekmez. Android bu iş için DownloadManager adlı ayrı bir yapı önerir.

**Soru:** Başka bir öğrenci sesli ya da görüntülü konuşma uygulamalarını önerir, çünkü bu işlemin kesintisiz ve belli bir servis kalitesinde olması gerekir. **Cevap:** Hoca doğrular. Konuşmaya devam ederken aktif ekran kapatılsa bile arka planda hizmet sürer, yönetim bildirim çubuğundan yapılabilir. Son dönemde yaygınlaşan video konferans uygulamaları için de aynısı geçerlidir.

## 8. AlarmManager ve Service bileşeni

### 8.1 AlarmManager

AlarmManager belirli zamanlarda çalışacak işleri yönetir. WorkManager sistem kaynaklarını yönetme konusunda AlarmManager'a göre daha verimli olduğu için, belli bir zamanda çalışması gerekmeyen bütün işlerin WorkManager'a verilmesi gerektiği slaytta bir kez daha vurgulanır.

### 8.2 Service bileşeninin yeri

Service, dönemin başında anlatılan dört temel bileşenden biridir. İlk başlarda daha yaygın kullanılıyordu. Arka plan işleri farklı önceliklendirmelere tabi tutuldukça ve alternatif çözümler çıktıkça service en son başvurulması tercih edilen bileşenlerden biri oldu, çünkü arka planda kesintisiz çalışır. En önemli özelliği kullanıcı arayüzünün olmaması ve genelde bir uygulama içinden tetiklenerek kullanıcıyla uzun süre etkileşim olmadan çalışmasıdır.

Slayttaki tanıma göre service, arka planda uzun süren işlemler yapabilen ve kullanıcı arayüzü sağlamayan bir uygulama bileşenidir. Başka bir uygulama bileşeni bir servisi başlatabilir ve kullanıcı başka bir uygulamaya geçse bile servis arka planda çalışmaya devam eder. Ayrıca bir bileşen servise bağlanarak (bind) onunla etkileşebilir, hatta süreçler arası iletişim (IPC) yapabilir. Örneğin bir servis ağ işlemlerini yürütebilir, müzik çalabilir, dosya G/Ç yapabilir ya da bir content provider ile etkileşebilir, bunların hepsini arka planda yapar (ekrandan, 01:35:00).

### 8.3 Aktivite takibi örneği

Servisin en güzel örneklerinden biri, kişinin hareketlerini arka planda takip ederek gün içindeki sağlık bilgilerini ya da ne kadar hareket ettiğini saklamak ve kullanıcıya sunmaktır. Bunun için GPS, ivmeölçer, jiroskop ve manyetometre gibi sensörler kullanılır. Bir arayüze ihtiyaç yoktur, çünkü hareket takibi kullanıcı etkileşimi gerektirmez.

Android'de de iOS'ta da bu tür uygulamalar artık işletim sistemiyle varsayılan olarak geliyor. Uygulama kapatılınca takibin durması beklenir, ama bu uygulamalar telefon açıldığı anda bazı arka plan servislerini başlatır. Kullanıcı uygulamaya girince dün, bir hafta önce ya da bir yıl önce ne kadar yürüdüğünü otomatik olarak görür. Ancak kullanıcı servisi bilinçli olarak kapatır ve "beni artık takip etme, boşuna enerji tüketme" derse yapı arka planda çalışmaz. Bu yüzden arka plan izinlerinin uygulama bazında verilip verilmemesi önemlidir. Hoca, aktivite takip eden uygulamaların genelde GPS'i çok sık kullanmadığını, konum bilgisini başka uygulamalardan almayı tercih edebildiğini ekler.

### 8.4 Servisin başlatılması

Servisi başlatmanın iki yolu vardır:

- Uygulamanın içinden tetikleyerek servisi çalıştırmak.
- Uygulamaya özel yaratılan servisin telefon açıldığı anda tetiklenmesi. Cihaz boot edince gelen `BOOT_COMPLETED` yayınına abone olunursa (publish-subscribe mantığı), servis buna göre çalışır. Hoca, servisin `onReceive` içinden doğrudan çağrılabileceğini daha önce söylediklerini hatırlatır.

Servisler ağ işlemlerini, G/Ç işlemlerini ve content provider işlerini yönetebilir. Ama genelde uzun sürecek işler servise verilir. Daha kısa işler için önceki bölümde anlatılan yapılar tercih edilir.

### 8.5 Foreground ve background servisler, bind ve unbind

Servisler temelde foreground ve background olarak ikiye ayrılır. Foreground servisler sesli bir uygulama, müzik ya da radyo uygulaması gibi işleri yönetmek için kullanılır. Background servisler yalnız aktivite takibi için değil, bilgilerin yönetimi için de kullanılır, örneğin belli bilgilerin belli saatlerde yedeklenmesi.

Servisin uygulamayla ilişki kurabilmesi için `bindService` metodunun çalıştırılması gerekir. Ayrıntılar Android geliştirici sayfasında bulunabilir.

> **Hocanın vurgusu:** Servisleri unbind etmeyi unutmamak gerekir. Tetiklenen bir servisin biteceği zaman belirlenmezse ya sistem ihtiyaç duyduğunda onu öldürür, ya da servis arka planda pili çok çabuk bitirdiği için kullanıcılar bir süre sonra o uygulamadan vazgeçer.

### 8.6 Service mi thread mi

Slayttaki karşılaştırma şöyledir (ekrandan, 01:40:00):

- Service, kullanıcı uygulamanızla etkileşimde değilken bile arka planda çalışabilen bir bileşendir. Bu yüzden yalnız buna ihtiyaç varsa bir servis oluşturulmalıdır.
- Ana iş parçacığı dışında bir iş yapılması gerekiyor ama bu yalnız kullanıcı uygulamayla etkileşimdeyken olacaksa servis yerine yeni bir thread oluşturulmalıdır.
- Örneğin yalnız activity çalışırken müzik çalınacaksa thread `onCreate()` içinde oluşturulabilir, `onStart()` içinde başlatılabilir ve `onStop()` içinde durdurulabilir. Geleneksel `Thread` sınıfı yerine `AsyncTask` ya da `HandlerThread` kullanmak da düşünülebilir.

Hoca bunu şöyle yorumlar: kullanıcıyla hiçbir etkileşim olmayacaksa servis, kullanıcının ana iş parçacığı dışında yapılmasını istediği ama aksamaması gereken bir iş varsa thread.

### 8.7 Servis yaşam döngüsü ve durdurma

Servisler iki şekilde başlatılabilir: `onStartCommand` üzerinden (`startService` ile) ya da `onBind` üzerinden (`bindService` ile). Activity yaşam döngüsünde `onCreate` ve `onDestroy` görülmüştü. Burada da `startService` ve `bindService` metotlarına göre servisin yaşam döngüsünün hangi adımlardan geçtiği görülür. İki tarafın yaşam süresi farklıdır:

- `startService` ile başlatılan (unbound) servis tek bir noktadan başlatılır. Servis kendisi ya da onu başlatan istemci tarafından durdurulabilir.
- `bindService` ile bağlanan (bound) serviste servise bağlı farklı istemciler olabilir ve bu yapıların hepsi servisin durdurulmasından sorumlu olabilir. Servisi bir noktadan tetiklemiş olmasanız da başka bir noktadan durdurabilirsiniz.

Servis, ilgili intent geçirilerek `startService` ya da `startForegroundService` metotlarıyla bir activity'den ya da başka uygulama bileşenlerinden başlatılır. Intent yalnız activity çağırmak için kullanılmaz: daha önce `startActivity` ve `startActivityForResult` vardı, burada da `startService` vardır.

Slayttaki "Stopping a Service" maddeleri şunlardır (ekrandan, 01:45:00): başlatılmış bir servis kendi yaşam döngüsünü yönetmelidir. Sistem, bellek kazanması gerekmedikçe servisi durdurmaz ya da yok etmez ve servis `onStartCommand()` döndükten sonra da çalışmaya devam eder. Servis kendini `stopSelf()` çağırarak durdurmalıdır ya da başka bir bileşen `stopService()` çağırarak onu durdurabilir. Bitiş zamanını geliştirici belirler.

Servis, herhangi bir activity gibi manifest'te tanımlanmalıdır: `application` etiketinin içinde, activity'ler nasıl yazılıyorsa `service` etiketi yazılarak.

## 9. AsyncTask

Hoca API 30 ile birlikte kullanımdan kalkan ama o zamana kadar kullanılan, kısa süreli işler için kullanıcıya işin gidişatını da gösteren bir yapıyı sorar. Bir öğrenci Handler'ı önerir. Hoca cevabın AsyncTask olduğunu söyler.

AsyncTask (asynchronous task), UI thread'den bağımsız asenkron işler yaptırmayı ve bu işlerin ilerlemesini izlemeyi sağlar. Örneğin bir indirmenin ya da yüklemenin yüzde kaçının tamamlandığı, listedeki öğelerin kaç tanesinin indirildiği gibi bilgileri alıp kullanıcıya bir diyalog kutusuyla gösterebilirsiniz. Arka plan işlerini yönetirken sonucunu main thread'de kullanıcıya bildirmek gereken işler AsyncTask ile yapılır. AsyncTask, arka plan ile main thread arasında bir köprü kurar.

> **Ders sonrası not:** Hoca soruyu sorarken AsyncTask'ın API 30 ile "ortadan kalktığını" söyledi, ardından da "deprecate oldu" dedi. Doğrusu ikincisidir: AsyncTask API 30 (Android 11) ile kullanımdan kaldırılmak üzere işaretlendi (deprecated), API'den silinmedi.

AsyncTask Android 11'e kadar kullanıldı. Hoca dersin başında da söylediği gibi bu tür değişikliklerin her ana sürümde olabileceğini hatırlatır. Cihazların büyük kısmı (hocanın tahminiyle yüzde 80-85) henüz Android 11 kullanmadığı için AsyncTask hâlâ ciddi bir alternatiftir, bu yüzden kısaca anlatılır.

**Soru:** Yerine ne geldi, şu an ne kullanılıyor? **Cevap:** Android artık bu işin `java.util.concurrent` standart kütüphanesi üzerinden yapılmasını öneriyor. Bu noktada Executor, ThreadPoolExecutor ve FutureTask gibi yapılar sunuluyor.

AsyncTask'ın metotları:

- `onPreExecute`: AsyncTask çalışmadan önce yapılması gereken işler burada tanımlanır, activity'deki `onCreate` gibi.
- `doInBackground`: işin yapıldığı yer.
- `onProgressUpdate`: iş yapılırken ne kadarının tamamlandığı bilgisinin güncellenip görsel hale dönüştürüldüğü ve arayüze aktarıldığı kısım.
- `onPostExecute`: arka plan işlemi tamamlandıktan sonra arayüzde yapılacak değişiklik ve güncellemeler.

Slayttaki örnekte indir butonuna basılınca "please wait, it's downloading" mesajı çıkar ve indirme ilerledikçe bir ilerleme çubuğuyla gösterilir. Ardından küçük bir kod örneği gösterilir: AsyncTask sınıfından türetilen bir örnek sınıf oluşturulur ve `execute` çağrısına indirilecek kaynak verilir. `onPreExecute` kodlanır. `doInBackground` içinde URL ile bağlantı kurulur, indirme yapılır ve resim için gerekli çözme (decode) işlemleri tamamlanır. `onPostExecute` içinde indirilen resim ilgili yere yerleştirilerek işlem tamamlanır. <!-- BELİRSİZ: AsyncTask kod örneğinin (01:47:49-01:48:47) karesi yok; kodun kendisi ekrandan aktarılamadı, yalnız anlatım verildi. -->

Hoca karşılaştırmayı özetler: AsyncTask genelde birkaç saniye sürecek işler için kullanılıyordu, arayüzde değişiklik görülebiliyordu, main thread üzerinden yönetiliyordu ve bir kez çalışacak şekilde programlanıyordu. Slayttaki ifadeyle AsyncTask main thread'den oluşturulur ve çalıştırılır, bir AsyncTask örneği yalnız bir kez çalıştırılabilir (ekrandan, 01:50:00). Servisler ise tam tersine kullanıcıdan görsel olarak bağımsızdır ve çok daha uzun süreli işler içindir. Servisler background ve foreground olarak ikiye ayrılır. Foreground servisler kullanıcıya hâlâ belli bir görünürlüğü olan işleri temsil eder ve her zaman en yüksek öncelikle çalışan arka plan işleridir, çünkü kullanıcı hâlâ bir eylemin içindedir. Kesintiye uğramaları kullanıcı deneyimini düşürür, bu yüzden Android onları öldürmeyi tercih etmez.

Aynı karşılaştırma slaytının "Services" kısmında, service'in görev çok uzun olmadığında en iyi şekilde kullanıldığı, çünkü main thread üzerinde çalıştığı yazar. Servis herhangi bir thread'den oluşturulup çalıştırılabilir. Önemli bir görev yürütülecekse ForegroundService kullanılabilir. ForegroundService bildirim kullanır ve Android sistemi onu öldürmez (ekrandan, 01:50:00).

> **Ders sonrası not:** Hoca servisleri "çok daha uzun süreli işler için" diye anlatırken slayt servisin main thread'de çalıştığını söylüyor. İkisi birlikte şöyle anlaşılmalı: bir Service kendi başına ayrı bir iş parçacığı oluşturmaz, varsayılan olarak uygulamanın main thread'inde çalışır. Servis içinde uzun bir iş yapılacaksa bu iş servis içinde açılan ayrı bir thread'e verilmelidir.

### 9.1 Uygulama kapatılınca ne olur

**Soru:** AsyncTask ya da bir foreground service çalışırken uygulama sonlandırılırsa ne olur? Örneğin AsyncTask ile bir indirme ya da veri tabanı işlemi yapılıyorsa hangisini kullanmak daha mantıklıdır? **Cevap:** Bağlı olduğu uygulama öldürülürse o da öldürülür, işlem gerçekleşmez, çünkü main thread'e bağlıdır. Main thread'deki işlem sonlandırılınca, oluşturulan ek thread de activity'ye bağlı olduğu için sonlanır.

**Soru:** Bunu güvenceye almanın bir yolu yok mu, dosyaların bozulmasını istemiyorum. **Cevap:** Hoca müzik örneğini verir: müzik dinlerken foreground service çalışır. Uygulamayı açıp listede gezinirken uygulamayı kaldırırsanız foreground service'in çalışmaya devam etmesini beklemek pek mümkün değildir, müzik de durur.

Öğrenci, çalarken bir yandan da indiren bir müzik akış uygulamasını örnek verir: indirme yarıda kesilirse dosya bozulmaz mı? Hoca orada iki ayrı iş olduğunu söyler: müzik dinlemek ve uygulamaya bir dosya indirmek. Akış (streaming) sırasında parça telefona iner ve indikçe dinlenir. Bu, video içerik paylaşım uygulamaları için de geçerlidir. İndirme kesilirse izlenen ya da dinlenen şeye devam etme şansı da yoktur. Akışta içerik bir yerde kalıcı olarak saklanmaz, bu yüzden dosyanın bozulup bozulmaması konusu yoktur. Öğrenci, bazı uygulamaların bir kez dinlenen parçayı saklayıp tekrar dinlerken internet kullanmadığını hatırlatır. Hoca bunun içerik paylaşan uygulamaların stratejisine bağlı olduğunu söyler. İçerik sağlayıcılar içeriğin dağıtılmaması için önlemler alır: dosyayı bir yerde saklayıp tekrar dinlemeye izin verebilir, ama kullanıcının dosyaya erişmesini ve onu kullanmasını kısıtlar.

**Soru:** Uygulamayı sonlandırınca `onDestroy` çalışıyor ve önlem orada alınabiliyor. Servislerde buna benzer bir şey var mı? **Cevap:** Hoca servisin kendi içinde bir şeyler yapılabileceğini, ama servis bir activity'ye bağlanarak çağrıldıysa yapılacak bir şey olmadığını söyler. Servis içinde kapanma noktasına gelindiğinde çalışacak kod yazılabilir, ama activity yaşam döngüsü gibi bir yapı yoktur. Ayrıca `onDestroy`'da da bir garanti yoktur: orada yalnız kısa süreli, çok basit işler yapılabilir. Örneğin indirme sürüyorsa "indirmeyi tamamlayıp kapatayım" denemez, 10 saniyelik bir iş yapılamayabilir. Konunun ayrıntısı ders dışına bırakılır.

> **Ders sonrası not:** Hoca bir yerde serviste "OnDestroy gibi bir yapı yok" dedi. Doğrusu büyük olasılıkla şu: `Service` sınıfının da bir `onDestroy()` geri çağrısı vardır ve servis durdurulurken çağrılır. Hocanın kastettiği büyük olasılıkla, servisin activity'deki gibi kapsamlı bir yaşam döngüsü olmadığı ve süreç sistem tarafından öldürülürse `onDestroy()`'un çalışmasının garanti olmadığıdır.

## 10. IntentService, DownloadManager ve karar şeması

### 10.1 IntentService

IntentService, worker thread'lerde tanımlanan işleri gerçekleştirmeyi sağlar. Burada bir kuyruk mantığı vardır: işler paralel çalışmak yerine belirli bir kuyruktan çekilerek sırayla yürütülür. Böylece işleri belli bir sırayla çalıştırma, yani bir önceliklendirme imkânı elde edilir.

Slayttaki maddeler şunlardır (ekrandan, 01:55:00):

- IntentService istenen bütün işleri bir kuyrukta saklar ve onları worker thread'de sırayla yürütür. Kuyrukta iş kalmayınca kendini durdurur.
- İşleri paralel çalıştıramaz, bir işi kuyruğundan çektikten sonra yürütür.

> **Ders sonrası not:** Hoca worker thread'lerin bir havuzda (pool) yer aldığını söyledi. Slayttaki tanıma göre IntentService işleri tek bir worker thread'de sırayla yürütür, paralel çalışan bir thread havuzu yoktur.

> **Ek bilgi (derste anlatılmadı):** IntentService de büyük olasılıkla AsyncTask gibi API 30 ile deprecated oldu. Android belgeleri bunun yerine WorkManager ya da JobIntentService kullanılmasını önerir.

### 10.2 DownloadManager

DownloadManager, dosya indirme işi olduğunda kullanılması önerilen yapıdır. Kesinti olduğunda kaldığı yerden devam etmesi ve sistemin ilk feda edeceği işler arasında olmaması için sunulur. Bu yüzden büyük dosyaların ağ üzerinden DownloadManager ile indirilmesi önerilir. Böylece kesintilerin önlenme şansı ortaya çıkar.

JobScheduler, WorkManager'dan önce kullanılan yapıdır. Hâlâ aktif olarak kullanılır, ama daha çok WorkManager tercih edilir.

### 10.3 Karar şeması

Konunun sonunda gösterilen akış şeması hangi durumda hangi yapının kullanılacağını özetler (ekrandan, 02:00:00):

```text
Uzun süren HTTP indirmesi mi?
  Evet -> DownloadManager
  Hayır -> İş ertelenebilir mi?
    Hayır -> Foreground service
    Evet  -> Sistem koşullarıyla mı tetikleniyor?
      Evet  -> WorkManager
      Hayır -> Kesin bir zamanda mı çalışacak?
        Evet  -> AlarmManager
        Hayır -> WorkManager
```

Hoca şemayı şöyle anlatır: uzun süreli bir indirme varsa DownloadManager. Ertelenemeyen, anında gerçekleşmesi gereken bir iş varsa foreground service. Telefonun şarja takılması, ağa bağlanması, yeniden açılması gibi sistem koşulları oluştuğunda yapılacak iş için WorkManager. Belli bir zamanda yapılacak iş için AlarmManager kullanılır. İleriye dönük görev atama işi `PendingIntent` ile yapılır. Bu koşulların hiçbiri yoksa ama iş ertelenebilirse ve herhangi uygun bir zamanda yapılabilirse yine WorkManager kullanılır. Yani WorkManager yalnız sistem olaylarına bağlı işler için değildir: kesin zaman yerine esneklik varsa WorkManager kullanılır.

## 11. Enerji yönetimi, wake lock ve ekranı açık tutma

İkinci aradan sonra hoca arka plan işlerine dair birkaç ek konuya değinir. Bu kısımda ekran paylaşılmaz.

Asıl dert pil tüketimini en aza indirmektir. Bunun yolu Android cihazı olabildiğince uykuda tutmaktır: telefon ne kadar az kullanılırsa pil o kadar az tükenir. Ama telefonların kullanım süresi sürekli artıyor. Yeni pil teknolojileri geliştiriliyor, ama belirgin bir sıçrama henüz yok, hâlâ bir-iki günlük bantta kalınıyor. Bir dönem bir yüzü renkli, diğer yüzü e-kitap okuyucusuna benzer ekranlı telefonlar denendi, ama kullanıcılar ekran konforundan vazgeçmek istemiyor. Ekran ne kadar kaliteli olursa kullanıcılar o kadar etkileniyor ve çözünürlükler artıyor.

Donanımsal çözümler de vardır. Ekranların fiziksel ve kimyasal yapısı değişti, OLED ekranlar kullanılıyor. Panel bazlı yerine piksel bazlı aydınlatma sayesinde son dönemde yaygınlaşan karanlık mod (dark mode) enerji tasarrufu sağlıyor. Doze'dan kovalara, karanlık moda kadar pek çok enerji tasarrufu çözümü var ve her geçen gün yenisi çıkıyor.

Bu yüzden cihazı kullanılmadığı anlarda olabildiğince uykuda tutmak en büyük hedeflerden biridir: önce ekranı olabildiğince kapalı tutmak, sonra işlemciyi olabildiğince uyku modunda tutmak. Daha önce anlatılan çözümler hatırlatılır: CPU'lar çok güçlü hale geldiği için basit işleri yaptırmak üzere daha düşük frekansta çalışan, daha az enerji tüketen yardımcı işlemciler (co-processor) cihaza konuyor. Ana CPU uyurken yardımcı işlemci basit işleri yönetiyor. Bir diğer çözüm de frekansı dinamik voltaj ölçekleme (dynamic voltage scaling) ile değiştiren donanımlardır.

### 11.1 Wake lock

CPU'yu uyutmak arka plan işlerinin de durması demektir. Hoca arka plan işlerini kesintisiz sürdürmek için cihazın hangi modunun etkinleştirilmesi gerektiğini sorar. Sınıftan cevap gelmeyince "wake lock" der. Bir öğrenci adını duyduğunu, ama bilgisi olmadığını söyler.

Wake lock, arka plandaki işlerin kesintisiz ilerlemesi için önemlidir. Android manifest'te `uses-permission` ile izni alınmalıdır. Wake lock ile CPU'nun ayakta tutulacağı süreler, yani wake lock'ın ne zaman açılıp kapanacağı iyi belirlenmelidir. Wake lock "cihazı uyanık tut" (keep the device awake) ilkesini benimser. Ama wake lock'ı etkinleştirmek enerjiyi ve kaynakları oldukça yoğun kullanmak demektir. Bu pek istenmez ve olabildiğince kaçınılması beklenir. Alternatifleri şunlardır:

- HTTP indirmelerini wake lock yerine DownloadManager ile yönetmek.
- Uzak bir sunucuyla veri senkronizasyonu için sync adapter kullanmak.
- Arka plan işleri için JobScheduler ve Firebase Cloud Messaging yapılarını kullanmak.

Wake lock'ın kendi içinde farklı seviyeleri vardır. Bu seviyelere bağlı olarak iş süresince wake lock tanımlanır ve iş bitince bırakılır (release). Böylece cihaz yalnız o iş boyunca uyanık kalır.

### 11.2 Ekranı açık tutmak

Hoca hangi uygulamalarda ekranın kapanmasının istenmediğini sorar ve kendisi cevaplar: video içerik izlerken, film ya da dizi izlerken, oyun oynarken. Kullanıcı bir yere gidip gelse de ekranın kapanmaması ve tekrar tekrar açmak zorunda kalınmaması istenir.

Bunun için `FLAG_KEEP_SCREEN_ON` bayrağı etkinleştirilir. İki yolu vardır:

- XML düzen dosyasında `android:keepScreenOn="true"` yazmak.
- Kodda ilgili pencereye `addFlags` ile bu bayrağı eklemek. Böylece ihtiyaç duyulduğu sürece ekran açık kalır.

Bu yaklaşımlar wake lock yerine kullanılırsa ek izin sorunu çıkmaz (wake lock için izin gerekir) ve kaynak tüketimi daha kontrollü olur. Ama yalnız ekranı açık tutmak hedef olmayabilir. Ekranın açık olması gerekmiyor da CPU'nun açık kalması gerekiyorsa wake lock kullanılmalıdır.

Hoca bu kısmın genel kültür için anlatıldığını, ezberlemeyi gerektirmediğini, ama her yıl yeni özellikler çıktığı için kulakta kalmasında fayda olduğunu söyler.

### 11.3 En çok enerji tüketen birimler

Hoca Android'deki enerji tasarrufu çözümlerinin değerli olduğunu ve her API seviyesinde farklı çözümler olduğunu hatırlatır. Broadcast receiver'larda bazı sistem olaylarının artık takip edilmediğini, bunun hem güvenlik hem de enerji tüketimi açısından yapıldığını söylediklerini hatırlatır.

**Soru:** Android cihazda en fazla enerji tüketen birimler nelerdir? Bir öğrenci kendi deneyimine göre kamerayı söyler. **Cevap:** Hoca ondan önce gelen bir birim olduğunu söyler: ekran. Birinci sırada ekran vardır. İkinci sırada başta GPS ve LTE olmak üzere ağ bağlantıları gelir. Kamera da doğrudur: özellikle video çekiminde enerjiyi dramatik şekilde tüketebilir ve en çok enerji tüketen sensörlerden biridir. CPU diğerlerine göre görece daha az tüketir.

Bugün yazılım seviyesinde ekranı karanlık modda çalıştırmak bile ciddi tasarruf sağladığı için pek çok uygulama bu seçenekle geliyor. Programcı olarak kullanıcılara bu tür özellikler sunarak uygulamanızın en çok enerji tüketenler arasında başta yer almamasını sağlayabilirsiniz.

> **Hocanın vurgusu:** Uygulama geliştirenler uygulamalarının kaynak tüketimini çok iyi analiz etmelidir: yalnız enerji değil, kapladığı yer de. Bunun için application bundle kullanılmalı, her bileşen her telefona yüklenmemelidir. Bellek kullanımı da çok önemlidir. Arka planda sürekli iş yapan uygulamalar çok daha iyi planlanmalıdır. Kısa süreli kullanılan uygulamalarda çok sorun yoktur, ama ekranı uzun süre kullanan uygulamalar ve arka plan servisleri akıllıca tasarlanmalıdır.

## 12. Bildirimler

Bildirimler, telefonun kullanıcıya bilgi vermek için belki de en yoğun kullandığı bilgilendirme bileşenidir.

Slayttaki genel bakışa göre bildirim, Android'in uygulamanın arayüzü dışında gösterdiği ve kullanıcıya hatırlatma, başkalarından gelen iletişim ya da uygulamadan zamanlı başka bilgiler sunan bir mesajdır. Kullanıcı bildirime dokunarak uygulamayı açabilir ya da bildirimden doğrudan bir eylem yapabilir (ekrandan, 02:25:00).

### 12.1 Diğer bilgilendirme bileşenleri

Hoca bildirimler dışındaki bilgilendirme bileşenlerini sorar. Sınıftan gelen ve hocanın eklediği cevaplar şunlardır:

- Toast mesajları.
- Alert dialog'lar ve dialog box'lar.
- Donanımsal olarak titreşim ve ses. Sesin tipine bağlı olarak istenen yapılandırmada, kullanıcının tanıyacağı bir ses ya da şarkı çalınabilir.
- Bildirim ışığı. Her telefonda yoktur, ama uzaktan, farklı renklerle gelen mesajın hangi uygulamaya ait olduğunu bile söyleyebilen bir bildirim biçimidir.
- Bir öğrenci sesli mesajı da önerir.

Bildirim bunların içinde en çok çeşitliliği olanıdır.

### 12.2 Bildirimin görünüm biçimleri

Bildirimler farklı biçimlerde karşımıza çıkar:

- **Heads-up bildirimi:** ön plandaki uygulamanın önünde beliren bildirim. Slayttaki örnekte yanıtla (reply) ve arşivle (archive) butonları vardır (ekrandan, 02:25:00).
- **Bildirim çekmecesi (notification drawer):** bildirimlerin listelendiği alan.
- **Durum çubuğu ikonları:** bağlantı olup olmadığı, bağlantı tipi (LTE, 3G, 2G), pil durumu, saat, e-posta ya da mesaj gelip gelmediği gibi ikonik gösterimler.
- **Kilit ekranı:** izin verilirse bildirimler kilit ekranında da görünür. İkonlar bildirim çubuğunda arka arkaya sıralanınca kaybolabildiği için kilit ekranında bildirim gösterme seçeneğinden faydalanmak gerekir.

Kilit ekranı için farklı görünürlük seçenekleri vardır. Herkesin her ayrıntıyı görmemesi için örneğin yalnız hangi uygulamadan mesaj geldiği gösterilebilir. Slayttaki seçenekler şunlardır (ekrandan, 02:30:00):

- `VISIBILITY_PUBLIC`: bildirimin tüm içeriğini gösterir.
- `VISIBILITY_SECRET`: kilit ekranında bildirimin hiçbir kısmını göstermez.
- `VISIBILITY_PRIVATE`: bildirimin ikonu ve içerik başlığı gibi temel bilgileri gösterir, tam içeriği gizler.

### 12.3 Uygulama ikon rozeti (badge)

Hoca rozetin nasıl çalıştığını ve özelliğini sorar, cevap gelmeyince kendisi anlatır. Slayttaki tanıma göre Android 8.0 (API 26) ve üstü çalışan cihazlarda, destekleyen launcher'larda uygulama ikonları yeni bildirimleri ilgili ikon üzerinde renkli bir "rozet" (notification dot) ile gösterir (ekrandan, 02:30:00). Rozet yeni bir bildirim geldiğinde ilgili ikonun üzerinde oluşur. Hocanın bildiği kadarıyla bu fikri önce iOS gelen ya da okunmamış mesaj sayısını göstererek ortaya attı, sonra Android farklı bir biçimde uyguladı. Rozet doğrudan dikkat çeker: uygulamalara bakarken yeni bir şey gelip gelmediği, okunmamış bir şey kalıp kalmadığı anlaşılır.

### 12.4 Bildirimin öğeleri, gruplama ve kanallar

Bir bildirimin temel öğeleri şunlardır: hangi uygulamaya ait olduğunu gösteren küçük bir ikon, mesajın ne zaman geldiği bilgisi, isteğe bağlı ikinci bir ikon (örneğin ilgili kişinin fotoğrafı), bir başlık ve bir metin. Bunlar slaytta gösterilen temel metotlarla ayarlanarak bir bildirim oluşturulur. Genişletilebilir (expandable) bildirimler de tasarlanabilir. Android belli bir API'den itibaren gruplama imkânı da verir: örneğin e-postada aynı kişiye ait e-postalar bir arada toplanabilir.

Bildirim kanalları (notification channel) ve bunların önem (importance) düzeyleri vardır. Mesaj trafiğinin ve push bildirimlerinin çok arttığı bir dönemden geçiliyor. Pek çok şirket, bankacılık uygulamaları dahil, artık SMS yerine kendi uygulamaları üzerinden bilgilendirme yapıyor. Android bu konuda bazı kısıtlar da getirdi.

> **Hocanın vurgusu:** Üretilecek mesajların önem düzeyini belirleyerek kullanıcıyı çok rahatsız etmemek gerekir. Bu konuda programcının özel bir görevi vardır: çok kritik mesajlar acil (urgent) düzeyde, diğerleri daha düşük düzeylerde tanımlanmalıdır.

Bildirim ayarlarını geliştirici yapılandırabilir, ama kullanıcı da bunları değiştirebilir. Slaytta geriye dönük uyumluluk ve sürümlerle neyin eklendiği listelenir. Hocanın öne çıkardıkları şunlardır:

- Kullanıcının çekmecedeki bir bildirimi erteleme (snooze) seçeneği Android 8 (API 26) ile geldi.
- Kanallara özel ayar yapılabilir ve farklı kanallardan bildirim üretilebilir. Bu, bildirimleri gruplama imkânı verir. Bunların hepsi Android 8 ile kullanıma açıldı.
- Android 8.1 (API 27) ile uygulamalar saniyede birden fazla bildirim sesi çıkaramaz. Bir uygulama bir saniyede birden çok bildirim gönderirse hepsi beklendiği gibi görünür, ama saniyede yalnız ilk bildirim ses çıkarır (ekrandan, 02:50:00). Hoca bunu şöyle açıklar: arka arkaya mesaj gelince sesler üst üste biniyordu, artık arka arkaya gelen mesajlar anlamsız sesler çıkarmıyor.

### 12.5 Foreground service bildirimi

Bir foreground service çalışıyorsa bildirim çekmecesinde genelde onun ikonu görülür: bir müzik uygulaması çalışıyorsa ya da bir indirme varsa, özellikle foreground servislerin kullanıcı tarafından fark edilebileceği bir ikon kullanılır. Slayttaki ifadeyle uygulama bir foreground service çalıştırırken bildirim zorunludur. Foreground service, arka planda çalışan, uzun ömürlü ve kullanıcının fark ettiği bir `Service`'tir (medya oynatıcı gibi). Bu bildirim diğer bildirimler gibi kapatılamaz. Bildirimi kaldırmak için servisin durdurulması ya da "foreground" durumundan çıkarılması gerekir (ekrandan, 02:50:00).

### 12.6 Bildirim oluşturma

Bildirim özelliklerini kullanabilmek için slaytta gösterilen bağımlılık eklenmelidir (ekrandan, 02:50:00):

```text
dependencies {
    implementation "com.android.support:support-compat:28.0.0"
}
```

Bildirim çok basit biçimde `NotificationCompat` ile üretilir. İlgili kanal kimliği (channel ID) üzerinden, önceki bölümde sayılan metotlar çağrılarak ikon, başlık, metin ve öncelik ayarlanır. Bu, bir bildirim üretmek için yeterlidir.

Sonra `PendingIntent` ve onun bildirimdeki karşılığına geçilir. Daha sonra çalışması istenen eylem bir `PendingIntent` ile yapılandırılır ve bildirime `setContentIntent` ile eklenir. Böylece intent ile bildirim arasındaki ilişki kurulur: bildirim üretildiğinde kullanıcı ona dokunarak ilgili eylemin gerçekleşmesini sağlar. Bildirim kanalları `NotificationManager` üzerinden oluşturulur. Hoca, tek bir bildirim üreten bir uygulamada buna gerek olmayabileceğini, ama çok sayıda bildirim üreten bir uygulama tasarlanıyorsa kanalların ve önem düzeylerinin yönetilmesi gerektiğini söyler.

Bildirime buton da eklenebilir. Örneğin yukarıdan düşen bir e-posta bildirimi (heads-up olarak da gelebilir) üzerinde "reply" denince doğrudan ilgili activity'ye yönlendirilebilir. Slayttaki buton ekleme kodunun görünen kısmı şöyledir (ekrandan, 02:55:00):

```java
        .setContentTitle("My notification")
        .setContentText("Hello World!")
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .setContentIntent(pendingIntent)
        .addAction(R.drawable.ic_snooze, getString(R.string.snooze),
                snoozePendingIntent);
```

Bu kodla üretilen bildirimde başlık ve metnin altında "SNOOZE" adlı tek bir eylem butonu görünür. Builder'ın başlangıç satırı karede görünmüyor.

Son olarak doğrudan yanıt (direct reply) ve ilerleme çubuğu (progress bar) özelliklerinden söz edilir. Slaytta doğrudan yanıt için gösterilen kodun görünen kısmı şöyledir (ekrandan, 02:55:00):

```java
// Key for the string that's delivered in the action's intent.
private static final String KEY_TEXT_REPLY = "key_text_reply";

String replyLabel = getResources().getString(R.string.reply_label);
RemoteInput remoteInput = new RemoteInput.Builder(KEY_TEXT_REPLY)
        .setLabel(replyLabel)
        .build();

// Build a PendingIntent for the reply action to trigger.
PendingIntent replyPendingIntent =
        PendingIntent.getBroadcast(getApplicationContext(),
                conversation.getConversationId(),
                getMessageReplyIntent(conversation.getConversationId()),
                PendingIntent.FLAG_UPDATE_CURRENT);
```

Bu iki parça kod derlenmedi, çünkü Android ortamı gerektiren eksik parçalardır. Doğrudan yanıt ve ilerleme çubuğu kısmı derste ayrıntılı anlatılmadı.

## Örnek Sorular

Bu dersteki sorular hocanın sınıfa sözlü olarak sorduğu sorulardır.

**1.** (derste sözlü, 00:30:18) Android'de arka plan işi dediğimizde ne anlıyoruz? Örneklerin ötesinde biçimsel özellikleri nelerdir?

> **Çözüm:** Kullanıcıyla etkileşimde olmayan ve bir arayüze bağlı olmayan, genelde milisaniyelerin ötesinde süren ve kullanıcıyla etkileşimli bir aktivite tarafından başlatılmamış işlerdir. Örnekler: web servisine yedekleme, arka planda dosya indirme, konumu bir sunucuya gönderme.

**2.** (derste sözlü, 00:36:20) Handler tek bir thread'i yönetir. Birden fazla thread'i yönetmek için hangi yapı kullanılır? Handler'dan farkı nedir?

> **Çözüm:** ExecutorService. Bir thread pool oluşturup birden çok iş parçacığını yönetir ve iş parçacıklarının ne kadar çalıştığı, ne kadar beklediği gibi bilgileri de verir. Handler tek bir işin (örneğin tek bir veri tabanı sorgusu) ana iş parçacığı dışında yapılması için uygundur.

**3.** (derste sözlü, 00:50:15) App Standby Buckets yapısının amacı nedir?

> **Çözüm:** Uygulamaları kullanım sıklığına ve yakınlığına göre önceliklendirip daha çok kullanılanlara daha çok kaynak (iş çalıştırma, alarm, yüksek öncelikli FCM mesajı, RAM, CPU) vermek. Asıl hedef pil tüketimini en aza indirmektir.

**4.** (derste sözlü, 01:05:31) Kesin bir zamanda çalışacak arka plan işleri için hangi yapı kullanılır? Broadcast receiver neden uygun değildir?

> **Çözüm:** AlarmManager. Broadcast receiver olay güdümlüdür (telefonun açılıp kapanması, şarja takılması gibi), belirli bir saate bağlı değildir.

**5.** (derste sözlü, 01:27:54) Müzik uygulamasına ek olarak foreground service olarak çalıştırılabilecek bir uygulama örneği veriniz.

> **Çözüm:** Sesli ya da görüntülü görüşme ve video konferans uygulamaları, navigasyon uygulaması. İndirme uygulamaları da önerildi, ama indirmeler için Android'in önerdiği yapı DownloadManager'dır.

**6.** (derste sözlü, 01:39:18) API 30'a kadar kullanılan, kısa süreli işleri yapıp ilerlemeyi kullanıcıya gösteren ve API 30 ile deprecated olan yapı hangisidir? Yerine ne önerilir?

> **Çözüm:** AsyncTask. Yerine `java.util.concurrent` paketindeki Executor, ThreadPoolExecutor ve FutureTask gibi yapılar önerilir.

**7.** (derste sözlü, 02:14:16) CPU uyurken arka plan işlerini kesintisiz sürdürmek için hangi yapı kullanılır? Ne zaman ondan kaçınılmalıdır?

> **Çözüm:** Wake lock. Manifest'te izin gerektirir ve kaynakları yoğun kullanır. İndirmeler için DownloadManager, senkronizasyon için sync adapter, arka plan işleri için JobScheduler ve FCM, yalnız ekranın açık kalması gerekiyorsa `FLAG_KEEP_SCREEN_ON` tercih edilmelidir.

**8.** (derste sözlü, 02:21:18) Android cihazda en fazla enerji tüketen birimler nelerdir?

> **Çözüm:** Birinci sırada ekran, ardından başta GPS ve LTE olmak üzere ağ bağlantıları ve kamera (özellikle video çekimi). CPU görece daha az tüketir.

**9.** (derste sözlü, 02:25:19) Bildirimler dışında telefonun kullanıcıyı bilgilendirmek için kullandığı bileşenler nelerdir?

> **Çözüm:** Toast mesajları, alert dialog ve dialog box'lar, titreşim ve ses, bildirim ışığı (her telefonda yok).

## Dersin Toparlaması

Bu derste Android'de arka plan işlerinin neden ve nasıl yönetildiği anlatıldı. Ana iş parçacığı arayüzden sorumlu olduğu için uzun işler Handler, ExecutorService ya da uygun bir Android yapısıyla arka plana verilir. Android 6.0'dan itibaren Doze, Doze-on-the-Go, arka plan sınırları ve App Standby Buckets ile arka plan özgürlüğü pil tasarrufu için giderek kısıtlandı. Geliştiricinin işi, yapılacak işin kesin zamanlı mı, ertelenebilir mi, kesilebilir mi, koşula bağlı mı olduğunu sorgulayıp doğru yapıyı seçmektir: kesin zaman için AlarmManager, ertelenemez işler için foreground service, koşula bağlı ya da ertelenebilir işler için WorkManager, uzun indirmeler için DownloadManager. Service bileşeni, AsyncTask (artık deprecated) ve IntentService bu tablonun eski ya da özel durumlarıdır. Wake lock pahalı olduğu için son çaredir.

Dersin son kısmında bildirimlere geçildi: bildirimin görünüm biçimleri, kilit ekranı görünürlüğü, ikon rozetleri, kanallar ve önem düzeyleri, Android 8 ve 8.1 ile gelen değişiklikler, `NotificationCompat` ile bildirim oluşturma, `PendingIntent` ile eylem bağlama ve bildirime buton ekleme. Doğrudan yanıt ve ilerleme çubuğu kısmı ile bildirimlerin geri kalanı bir sonraki haftaya bırakıldı. Ardından konum tabanlı servislere ve haritalara geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
