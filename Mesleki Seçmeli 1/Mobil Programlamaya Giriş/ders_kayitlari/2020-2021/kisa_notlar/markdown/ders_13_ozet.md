# Ders 13 Çalışma Özeti: Android'de Arka Plan İşleri, Servisler ve Bildirimler

## Genel Konular

- Arka plan işi (background task) kavramı
  - Arka plan işi kullanıcıyla doğrudan etkileşimde olmayan, bir arayüze bağlı olmayan, genelde milisaniyelerin ötesinde süren işlerdir. Örnekler: web servisine yedekleme, dosya indirme, konumu bir sunucuya gönderme.
  - Her Android uygulamasının tek bir ana iş parçacığı (main thread, UI thread) vardır. Arayüzü çizer, kullanıcı etkileşimlerini ve yaşam döngüsü olaylarını yürütür (ekrandan, 00:35:00).
  - Disk erişimi, bitmap çözme, ağ isteği gibi birkaç milisaniyeden uzun süren her iş ayrı bir arka plan iş parçacığına verilmelidir. Aksi halde arayüz donar ve ANR (Application Not Responding) hatası görülür.
  - Amaç UI thread'i rahat bırakmak, kaynakları verimli kullanmak ve kullanıcı deneyimini bozmamaktır. Bu yüzden broadcast receiver'ın `onReceive` ve sensörlerin `onSensorChanged` gibi metotlarına uzun iş konmaz.

- Temel iş parçacığı yönetim yapıları
  - Thread: Java'dan gelen, süreci alt parçalara bölüp işleri asenkron yürüten yapı.
  - Handler: tek bir iş parçacığını yönetir. Tek bir veri tabanı sorgusu gibi tek işler için uygundur.
  - ExecutorService: thread pool oluşturup birden çok iş parçacığını yönetir. İş parçacıklarının ne kadar çalıştığı, ne kadar beklediği gibi bilgileri de verir. Java'daki yapının aynısıdır, Android'e özgü değildir.

- Arka plan işlerinde yaygın Android yapıları
  - Manifest'e kayıtlı Broadcast Receiver: sistem olayı oluşunca arka planda `onReceive` çalışır. Olay güdümlüdür.
  - JobScheduler ve WorkManager: zamanı kesin olmayan, kabaca belli aralıklarla ya da koşullar oluşunca çalışacak işler. WorkManager, JobScheduler ile uyumlu, daha yeni ve önerilen API'dir.
  - AlarmManager: belirli saatte bir kez ya da saatlik/günlük/haftalık tekrar eden işler. Kesin zamana bağlı olduğu için kaynak tüketimi daha yüksektir.
  - Foreground service, DownloadManager, Service, AsyncTask, IntentService (aşağıda).

- Android sürümleriyle arka plan kısıtları (ekrandan, 00:45:00)
  - Android 6.0'dan önce arka planda sınırsız serbestlik vardı. RAM ve pil hızla tükeniyor, ANR hataları artıyordu.
  - Android 6.0 (API 23): Doze modu ve app standby. Ekran kapalı ve cihaz hareketsizken uygulama davranışı kısıtlanır. Kullanılmayan uygulamaların ağ erişimi, işleri ve senkronizasyonları sınırlanır.
  - Android 7.0 (API 24): örtük (implicit) broadcast'ler sınırlandı, Doze-on-the-Go geldi. Cihaz hareket halindeyken (örneğin araçta) ekran kapalıysa da tasarruf yapılır.
  - Android 8.0 (API 26): arka planda konum alma gibi davranışlar daha da sınırlandı, önbellekteki wakelock'lar bırakıldı.
  - Android 9 (API 28): App Standby Buckets. Uygulamanın kaynak istekleri kullanım örüntüsüne göre dinamik olarak önceliklendirilir.

- App Standby Buckets (öncelik kovaları)
  - Sistem her uygulamayı kullanım sıklığına ve yakınlığına göre bir kovaya atar ve gerektikçe yeniden atar. Bunun için makine öğrenmesi kullanan önyüklü bir uygulamaya dayanabilir (ekrandan, 00:50:00).
  - Kova; işlerin ne sıklıkla çalışacağını, alarmların ne sıklıkla tetiklenebileceğini ve yüksek öncelikli FCM mesajlarının ne sıklıkla alınabileceğini belirler.
  - Kovalar:
    - Active: şu an ya da çok yakın zamanda kullanılan uygulama. Activity başlatmış, foreground service çalıştıran, ön plandaki bir uygulamanın kullandığı content provider'a bağlı sync adapter'ı olan ya da bildirimine tıklanmış uygulama. Hiçbir kısıtlama yoktur (ekrandan, 00:55:00).
    - Working set: gün içinde düzenli kullanılan uygulama (sosyal medya, diyet uygulaması). Hafif kısıtlama.
    - Frequent: düzenli ama her gün olmayan kullanım (haftada 3-4 kez açılan spor takip uygulaması). İş ve alarm çalıştırmaya daha sert kısıt, yüksek öncelikli FCM mesajlarına sınır (ekrandan, 01:00:00).
    - Rare: ayda, yılda birkaç kez kullanılan uygulama (seyahat, otel uygulamaları). Çok sert kısıtlar.
    - Never: kurulmuş ama hiç açılmamış uygulama.
  - Uygulamanın kovası `UsageStatsManager.getAppStandbyBucket()` ile öğrenilir (ekrandan, 00:55:00).

- Arka plan işlerinin kategorileri ve doğru çözümün seçimi
  - Üç kategori: hemen yapılması gereken (immediate), kesin bir zamanda yapılması gereken (exact), ertelenebilir (deferred).
  - Seçimde sorulan sorular (ekrandan, 01:05:00): uygulamanın başlama ve bitiş zamanı üzerinde kesin kontrolü olmalı mı, iş kesilebilir mi, iş ertelenebilir mi yoksa hemen mi yapılmalı, cihaz koşullarına (güç, Wi-Fi) bağlı mı, hassas kullanıcı verisi (konum gibi) topluyor mu.
  - Exact zaman: AlarmManager. Immediate: WorkManager ya da foreground service. Ertelenebilir ve koşula bağlı: WorkManager.

- Foreground service
  - Kullanıcının başlattığı, hemen çalışması ve sonuna kadar kesintisiz tamamlanması gereken işler içindir. Sisteme uygulamanın önemli bir iş yaptığını ve öldürülmemesi gerektiğini söyler (ekrandan, 01:30:00).
  - Bildirim alanında kapatılamayan bir bildirimle kullanıcıya görünür. İşin başlama ve durma zamanı üzerinde kesin kontrol gerektiğinde en uygun yapıdır.
  - Örnekler: müzik uygulaması, navigasyon, sesli ve görüntülü görüşme, video konferans.
  - Arka plan işleri içinde en öncelikli ve sistem tarafından öldürülme olasılığı en düşük yapıdır.

- Service bileşeni
  - Arayüzü olmayan, arka planda uzun süren işler yapabilen uygulama bileşenidir. Kullanıcı başka uygulamaya geçse de çalışabilir. Ağ işlemi, müzik çalma, dosya G/Ç ve content provider işlemleri yapabilir (ekrandan, 01:35:00).
  - Örnek: GPS, ivmeölçer, jiroskop, manyetometre ile gün boyu hareket ve aktivite takibi.
  - Başlatma: uygulama içinden `startService()` / `startForegroundService()` ile ya da cihaz açılışında `BOOT_COMPLETED` yayınını yakalayan receiver'dan.
  - Started service kendi yaşam döngüsünü yönetir. `stopSelf()` ile kendini ya da başka bir bileşen `stopService()` ile onu durdurur (ekrandan, 01:45:00).
  - Bound service, `bindService()` ile bağlanan bileşenler bağlı kaldıkça yaşar. Birden çok istemci bağlanabilir, hepsi ayrılınca yok edilir. Unbind unutulmamalıdır.
  - Manifest'te `application` etiketi içinde `service` etiketiyle tanımlanır.

- Service mi thread mi (ekrandan, 01:40:00)
  - Kullanıcı uygulamayla etkileşimde değilken de çalışması gereken iş için service.
  - Yalnız kullanıcı uygulamayı kullanırken ana iş parçacığı dışında yapılacak iş için yeni bir thread.

- AsyncTask
  - UI thread'den bağımsız asenkron iş yapan ve ilerlemeyi arayüze aktaran yapıdır. API 30 (Android 11) ile deprecated oldu. Yerine `java.util.concurrent` (Executor, ThreadPoolExecutor, FutureTask) önerilir.
  - Metotları: `onPreExecute` (iş öncesi hazırlık), `doInBackground` (asıl iş), `onProgressUpdate` (ilerlemenin arayüze yansıtılması), `onPostExecute` (iş bitince arayüz güncellemesi).
  - Main thread'den oluşturulup çalıştırılır ve bir örneği yalnız bir kez çalıştırılabilir (ekrandan, 01:50:00).

- IntentService ve DownloadManager
  - IntentService gelen istekleri kuyrukta tutar ve bir worker thread'de sırayla çalıştırır. Paralel çalıştırmaz. Kuyruk boşalınca kendini durdurur (ekrandan, 01:55:00).
  - DownloadManager, özellikle büyük ve uzun süren HTTP indirmeleri için önerilen yapıdır. Kesintiye karşı daha dayanıklıdır.

- Karar şeması (ekrandan, 02:00:00)
  - Uzun HTTP indirmesi → DownloadManager. Ertelenemez iş → foreground service. Sistem koşuluyla tetiklenen iş → WorkManager. Kesin zamanda çalışacak iş → AlarmManager (+ PendingIntent). Hiçbiri değil ama ertelenebilir → WorkManager.

- Enerji yönetimi, wake lock ve ekranı açık tutma
  - Amaç cihazı olabildiğince uykuda tutmaktır: önce ekranı, sonra CPU'yu. Donanım tarafında OLED ekran (piksel bazlı aydınlatma, dark mode tasarrufu), düşük frekanslı yardımcı işlemciler ve dinamik voltaj ölçekleme kullanılır.
  - CPU uyurken arka plan işinin sürmesi için wake lock kullanılır. Manifest'te izin gerekir ve kaynak tüketimi yüksektir, mümkünse kaçınılır. Alternatifleri: DownloadManager, sync adapter, JobScheduler, Firebase Cloud Messaging.
  - Yalnız ekranın açık kalması gerekiyorsa (video, oyun) `FLAG_KEEP_SCREEN_ON` kullanılır: XML'de `android:keepScreenOn="true"` ya da kodda pencereye `addFlags` ile. Ek izin gerektirmez.
  - En çok enerji tüketen birimler: ekran, ağ bağlantıları (GPS, LTE) ve kamera (özellikle video). CPU görece daha az tüketir.

- Bildirimler (notifications)
  - Bildirim, uygulamanın arayüzü dışında kullanıcıya hatırlatma, başkasından mesaj ya da zamanlı bilgi göstermek için Android'in gösterdiği mesajdır. Kullanıcı ona dokunup uygulamayı açabilir ya da doğrudan bir eylem yapabilir (ekrandan, 02:25:00).
  - Diğer bilgilendirme yolları: Toast, AlertDialog / dialog box, titreşim ve ses, bildirim ışığı (her telefonda yok).
  - Görünüm biçimleri: heads-up bildirimi, bildirim çekmecesi (notification drawer), durum çubuğu ikonları, kilit ekranı, uygulama ikon rozeti (badge).
  - Kilit ekranı görünürlüğü: `VISIBILITY_PUBLIC` (tüm içerik), `VISIBILITY_SECRET` (hiçbir şey), `VISIBILITY_PRIVATE` (yalnız ikon ve başlık) (ekrandan, 02:30:00).
  - App icon badge (notification dot): Android 8.0 (API 26) ve üstünde destekleyen launcher'larda yeni bildirimi ikon üzerinde renkli noktayla gösterir.
  - Bildirim öğeleri: küçük ikon, uygulama adı, zaman, büyük ikon (ör. kişinin fotoğrafı), başlık ve metin. Genişletilebilir bildirimler ve gruplama vardır.
  - Notification channel'lar ve önem (importance) düzeyleri Android 8.0 ile geldi. Kullanıcı ayarları değiştirebilir. Kullanıcı çekmecedeki bildirimi erteleyebilir (snooze).
  - Android 8.1 (API 27) ile uygulama saniyede birden fazla bildirim sesi çalamaz. Foreground service çalışırken kapatılamayan bir bildirim zorunludur (ekrandan, 02:50:00).
  - Oluşturma: `support-compat` bağımlılığı eklenir, `NotificationCompat.Builder` ile kanal kimliği üzerinden ikon, başlık, metin ve öncelik verilir. Tıklama eylemi `PendingIntent` ile `setContentIntent`'e bağlanır. Kanallar `NotificationManager` ile oluşturulur. `addAction` ile buton, `RemoteInput` ile doğrudan yanıt (direct reply) eklenebilir (ekrandan, 02:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Main thread'e uzun iş koymamak
  - Arayüzün donması ve ANR hatalarının en önemli nedeni kısa sürmeyen işlerin main thread'de yapılmasıdır. Kullanıcı deneyimi için hangi arka plan yapısının seçileceğini bilmek gerekir.
- Kovaları manipüle etmemek
  - Kova ataması sistemin ve üreticinin işidir, dinamiktir. Geliştirici uygulamasını daha yüksek kovaya çekmeye çalışmamalı, her kovada iyi davranan bir uygulama yazmalıdır.
- Launcher activity önemi
  - Launcher activity'si olmayan uygulama hiçbir zaman active kovaya giremez.
- Bütün kısıtların asıl hedefi pil
  - RAM boş olsa bile kısıtlar uygulanır, çünkü asıl hedef enerji tüketimini en aza indirmektir.
- Kesin zaman gerektirmeyen her iş WorkManager'a
  - WorkManager kaynakları AlarmManager'dan daha verimli yönetir. Belirli saatte çalışmayacak işler WorkManager'a verilmelidir.
- Service son başvurulacak yapı
  - Alternatifler çıktıkça service en son tercih edilen bileşenlerden biri oldu. Kısa işler için başka yapılar kullanılmalıdır.
- Wake lock'tan kaçınmak
  - Wake lock yoğun kaynak tüketir ve izin ister. Önce DownloadManager, sync adapter, JobScheduler, FCM ya da `FLAG_KEEP_SCREEN_ON` gibi alternatifler düşünülmelidir.
- Bildirim önem düzeylerini doğru seçmek
  - Bildirim trafiği çok arttı. Yalnız gerçekten kritik mesajlar yüksek önemde gönderilmeli, kullanıcı rahatsız edilmemelidir.
- Kaynak tüketimini analiz etmek
  - Uygulama geliştirirken enerji, kapladığı yer (application bundle) ve bellek kullanımı iyi analiz edilmeli. Sürekli arka plan işi yapan uygulamalar özellikle iyi planlanmalıdır.

## Kısa Tekrar Notları

- Background task: kullanıcı etkileşimi yok, arayüz yok, uzun süren iş.
- Main thread = UI thread. Birkaç milisaniyeden uzun her iş arka plana.
- Handler: tek thread. ExecutorService: thread pool, çok thread.
- Doze (6.0), Doze-on-the-Go (7.0), arka plan sınırları (8.0), App Standby Buckets (9).
- Kovalar: Active, Working set, Frequent, Rare, Never. `UsageStatsManager.getAppStandbyBucket()`.
- Kategoriler: immediate, exact, deferred.
- Exact → AlarmManager. Ertelenemez → foreground service. Koşula bağlı ya da ertelenebilir → WorkManager. Uzun HTTP indirmesi → DownloadManager.
- Foreground service: kapatılamayan bildirim, en yüksek öncelik, öldürülmez.
- Service: arayüzsüz uzun iş. Started (`stopSelf`/`stopService`) ve bound (`bindService`, tüm istemciler ayrılınca biter). Manifest'te `service` etiketi.
- AsyncTask: `onPreExecute`, `doInBackground`, `onProgressUpdate`, `onPostExecute`. API 30'da deprecated, yerine `java.util.concurrent`.
- IntentService: kuyruk, tek worker thread, sıralı çalışma, kuyruk bitince durur.
- Wake lock: CPU'yu uyanık tutar, pahalı. `FLAG_KEEP_SCREEN_ON`: yalnız ekran.
- En çok enerji: ekran, ağ (GPS, LTE), kamera.
- Bildirim görünürlüğü: PUBLIC, SECRET, PRIVATE. Badge ve kanallar Android 8.0 ile.
- Bildirim: `NotificationCompat.Builder`, `setContentIntent(PendingIntent)`, `addAction`, `RemoteInput`.

## Detaylı Açıklamalar

- Android'de her uygulamanın tek bir ana iş parçacığı vardır ve bütün arayüz bileşenleri bu iş parçacığında çalışır. Dosya indirme, ikincil bellekten dosya açma ya da sunucudan kimlik doğrulama onayı bekleme gibi uzun işler bu iş parçacığında yapılırsa ekran donar. En basit çözüm yeni bir thread oluşturmaktır. Android ayrıca tek iş parçacığı için Handler, iş parçacığı havuzu için ExecutorService sunar. ExecutorService havuzdaki iş parçacıklarının çalışma ve bekleme süreleri gibi bilgileri de verdiği için çok sayıda asenkron işi yöneten uygulamalarda tercih edilir.

- Android 6.0'dan önce geliştiriciler istedikleri işi arka planda sınırsız çalıştırabiliyordu. Kullanıcı uygulamayı kapatsa bile arka plana atılan işler sürdüğü için pil kısa sürede bitiyor, aynı anda açık uygulamalar ANR hatalarına yol açıyordu. Android 6.0 ile gelen Doze modu, ekran kapalı ve cihaz hareketsizken arka plan etkinliklerinin sıklığını azaltır. Örneğin saniyede bir yapılan konum güncellemesi kabaca yarım dakikaya ya da dakikaya bire iner. Android 7.0'daki Doze-on-the-Go, cihaz araçta hareket halindeyken bile ekran kapalıysa tasarruf yapar. Android 9'daki App Standby Buckets ise uygulamaları kullanım karakteristiğine göre beş kovaya ayırır. Kova yükseldikçe uygulama daha çok kaynak alır. Bu, arka plan işlerinin yanı sıra RAM, CPU ve pil kullanımını da etkiler. Her üretici kendi ölçütlerini koyabilir.

- Doğru arka plan çözümünü seçmek için işin niteliği sorgulanır. Müzik uygulaması kullanıcı çalmayı başlattığında başlar ve kullanıcı durdurana kadar sürer, yani başlama ve bitiş üzerinde kesin kontrol gerekir. Log dosyalarını periyodik olarak yüklemek ise ne zaman yapıldığı önemsiz bir iştir. Çok büyük bir dosya yüklemesi kesilirse bütün iş boşa gider ve mobil veride gigabaytlar harcanmış olur. Kullanıcı bir butona basıp ağdan veri istediyse iş hemen yapılmalıdır, gece yedeklemesi ise telefon şarjdayken herhangi bir anda yapılabilir. Hassas veri toplayan işler için örnek navigasyondur: ekran kapalıyken bile konum takip edilip sesli yön tarifi verilir, bu yüzden foreground service uygundur.

- Service bileşeni arayüzsüz, uzun süreli işler içindir. Aktivite takip uygulamaları telefon açıldığında başlayan servislerle gün boyu adımları sensörlerden toplar. Kullanıcı uygulamayı açtığında dünkü, geçen haftaki ya da geçen yılki yürüyüş bilgisini görür. Kullanıcı servisi bilinçli olarak kapatmazsa bu takip sürer, bu yüzden arka plan izinlerini uygulama bazında vermek önemlidir. Servis `startService()` ile başlatılırsa kendi yaşam döngüsünü yönetir. `bindService()` ile bağlanırsa birden çok istemciye hizmet verebilir ve son istemci ayrılınca yok edilir.

- AsyncTask yıllarca birkaç saniyelik işler için kullanıldı: örneğin bir resim indirilirken "please wait, it's downloading" mesajı ve ilerleme çubuğu gösterilip iş bitince resim arayüze yerleştirilir. API 30 ile deprecated olsa da cihazların büyük kısmı henüz Android 11 kullanmadığı için hâlâ karşılaşılan bir yapıdır. Yeni kodda `java.util.concurrent` paketindeki yapılar önerilir. <!-- BELİRSİZ: derste gösterilen AsyncTask kod örneğinin (01:47:49-01:48:47) karesi yok; kod ekrandan aktarılamadı. -->

- Pil teknolojisinde belirgin bir sıçrama olmadığı için yazılım tarafındaki çözümler önemlidir. Wake lock CPU'yu arka plan işi süresince uyanık tutar. İş bitince bırakılmalıdır, farklı seviyeleri vardır. Ekranın açık kalması yeterliyse `FLAG_KEEP_SCREEN_ON` hem izin gerektirmez hem de kaynak açısından daha kontrollüdür.

- Bildirimler telefonun kullanıcıya bilgi vermek için en çok kullandığı ve en çeşitli bileşendir. Birçok şirket, bankalar dahil, artık SMS yerine kendi uygulamasının push bildirimini kullanıyor. Bu yüzden Android 8.0 ile notification channel'lar, önem düzeyleri, ertleme ve gruplama geldi. Android 8.1 ile arka arkaya gelen bildirimlerin seslerinin üst üste binmesi engellendi. Bildirim tıklandığında çalışacak eylem `PendingIntent` ile tanımlanır. Bildirime buton ve doğrudan yanıt alanı eklenebilir: örneğin yukarıdan düşen bir e-posta bildiriminde "reply" ile ilgili activity'ye gidilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
