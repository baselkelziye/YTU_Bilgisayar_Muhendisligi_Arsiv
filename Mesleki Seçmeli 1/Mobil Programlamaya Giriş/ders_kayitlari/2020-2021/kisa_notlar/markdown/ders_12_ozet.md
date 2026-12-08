# Ders 12 Çalışma Özeti: Android Sensör Framework'ü, Sensör Raporlama Modları ve Broadcast Receiver'lar

## Genel Konular

- Sensörlerin mobil cihazdaki yeri
  - Akıllı telefon ve akıllı saatteki sensörler bu cihazların "gözü kulağı" sayılır. Düşme tespiti, adım sayma, sıcaklık ölçümü gibi işlerde küçük boyutlarına rağmen yeterlidir; laboratuvar tipi daha büyük ivmeölçer ve jiroskoplar kadar ayrıntılı ölçüm yapmayabilirler.
  - Farklı cihazlarda farklı sensörler bulunur. Her sensörün ölçüm aralığı (range), çözünürlüğü (resolution) ve harcadığı güç farklıdır; özellikle arka planda sık okunan sensörlerde bu fark gözetilmelidir.
  - Sensörler donanımsal ya da yazılımsal olabilir. Yazılımsal sensörler (ör. doğrusal ivmeölçer, yerçekimi sensörü) donanım sensörlerinin değerlerinden hesaplanır; doğrusal ivme kabaca ivmeölçer değerinden yerçekimi ivmesinin çıkarılmasıyla elde edilir.
- Sensör framework'ünün dört bileşeni (ekrandan, 00:15:00)
  - `SensorManager`: sensörlere erişim, listeleme, listener kaydı ve kaydın silinmesi, oryantasyon bilgisi; doğruluk bildirimi, veri toplama hızı ve kalibrasyon sabitleri.
  - `Sensor`: bir sensörün yeteneklerini öğrenmeye yarayan metotlar.
  - `SensorEvent`: ham sensör verisi, olayı üreten sensörün tipi, verinin doğruluğu ve zaman damgası.
  - `SensorEventListener`: değer değiştiğinde ya da doğruluk değiştiğinde çağrılan iki geri çağırma metodu.
- Sensörleri bulma ve seçme
  - `getSystemService(Context.SENSOR_SERVICE)` ile `SensorManager` alınır; `getSensorList(Sensor.TYPE_ALL)` tüm sensörleri, `getSensorList(Sensor.TYPE_GRAVITY)` gibi çağrılar belli tipteki sensörleri listeler.
  - Bir cihazda aynı tipte birden fazla sensör olabilir (farklı enerji tüketimi, yedeklilik). `getDefaultSensor(...) != null` kontrolüyle sensörün varlığı sınanır.
  - `getResolution()`, `getMaximumRange()`, `getPower()`, `getVendor()`, `getVersion()` ile sensör özellikleri okunur. Slayttaki örnekte üreticisi "Google LLC" ve sürümü 3 olan yerçekimi sensörü aranıyor, yoksa ivmeölçere düşülüyor (ekrandan, 00:20:00).
- Örnekleme frekansı
  - İvmeölçer ve jiroskop gibi hareket sensörleri saniyede 200 kereye kadar veri üretebilir; ışık sensörü gibi sensörler saniyede bir ya da iki saniyede bir değer üretir.
  - 50 Hz, saniyede 50 ölçüm, yani yaklaşık 20 ms'de bir ölçüm demektir.
  - `registerListener` çağrısında `SENSOR_DELAY_FASTEST`, `SENSOR_DELAY_GAME`, `SENSOR_DELAY_NORMAL`, `SENSOR_DELAY_UI` seçenekleriyle hız belirlenir.
- `onSensorChanged()` ve `onAccuracyChanged()` (ekrandan, 00:25:00)
  - Asıl iş `onSensorChanged(SensorEvent event)` içinde yapılır. Işık sensörü tek değer döndürür (`event.values[0]`, lüks); çoğu sensör her eksen için bir değer döndürür (`values[0]`, `values[1]`, `values[2]`).
  - Birden fazla sensör aynı listener'a kayıtlıysa `event.sensor.getType()` ile hangi sensörden veri geldiği kontrol edilir.
- Raporlama modları (Android 9 slaydı, ekrandan, 00:30:00)
  - Continuous: seçilen örnekleme periyoduna göre sabit hızda olay üretilir (ivmeölçer, jiroskop).
  - On-change: yalnız ölçülen değer değişince olay üretilir (adım sayar, yakınlık, kalp ritmi).
  - One-shot (trigger): olay algılanınca sensör kendini kapatır ve tek bir olay gönderir. `TYPE_SIGNIFICANT_MOTION` bu tiptedir; `TriggerEventListener.onTrigger()` ile karşılanır, `requestTriggerSensor()` ile istenir (ekrandan, 00:35:00).
- Sensör kaydının yönetimi
  - Sensör kullanılmadan önce kaydedilmeli (register), gereksiz olduğu anda kaydı silinmeli (unregister). Örnek: topu telefonu eğerek oynatılan bir oyun duraklatılınca ivmeölçer kaydı silinmeli.
  - Kayıt ve silme yaşam döngüsünde çift olarak yapılır: `onResume` / `onPause` ya da `onCreate` / `onDestroy`.
  - Arka plan servisinde sensör dinleniyorsa servis unbind ya da stop edilirken sensör de durdurulur.
- Manifest'te donanım gereksinimi
  - Uygulama bir sensöre ya da kameraya kesin ihtiyaç duyuyorsa manifest'te bu özellik `required="true"` ile bildirilir; bu özelliğe sahip olmayan telefonlarda uygulama Google Play'de görünmez. `false` verilirse uygulama sensör olan ve olmayan cihazlar için iki ayrı yol izlemelidir.
- Sensör grupları
  - Hareket sensörleri: ivmeölçer (eksen başına yerçekimi dahil ivme, m/s²), jiroskop (eksen etrafındaki açısal hız, rad/s).
  - Pozisyon sensörleri: yakınlık sensörü (`values[0]`, cm), manyetometre, oryantasyon (azimut, pitch, roll) (ekrandan, 00:40:00).
  - Çevresel sensörler: ortam sıcaklığı, ışık, basınç, nem, cihaz sıcaklığı; genelde tek değer üretir, her cihazda bulunmaz.
  - Kalibre olmayan sensörler (ör. `TYPE_MAGNETIC_FIELD_UNCALIBRATED`) ham değere ek olarak eksen başına sapma tahmini verir; 6 değer döndürür (ekrandan, 00:45:00).
- Sensör kavramının genişletilmesi
  - GPS (ABD), GLONASS (Rusya), BeiDou (Çin) gibi uydu konumlama sistemleri, kamera, mikrofon, Wi-Fi, Bluetooth ve hücresel ağ modülleri de sensör verisi üretir.
  - Mesajlar, e-postalar ve takvim olayları "sanal sensör" sayılabilir; ör. takvimde toplantı varken telefonun kendini sessize alması.
- Derste incelenen sensör kodu (ekrandan, 01:10:00, 01:30:00)
  - `SensorsActivity`, `SensorEventListener` arayüzünü uygular; ışık ve ivmeölçer sensörlerini dinler.
  - Işık değeri 25'lik dilimlerle değerlendirilir: 25 lüksün altı siyah arka plan, 50'nin altı koyu gri, 75'in altı açık gri, daha fazlası beyaz.
  - İvmeölçerin x değeri bir öncekinden 0,5'ten fazla değişirse 5 saniyelik geri sayım sıfırlanır; 5 saniye hareket olmazsa uygulama kapanır.
- Broadcast receiver'lar
  - Uygulamaların publish-subscribe mantığıyla haberleşmesini sağlar. Uygulama izlemek istediği olayı bildirir, sistem olay olunca uygulamayı haberdar eder.
  - Kaynaklar: sistem, diğer uygulamalar ve uygulamanın kendi içi. Ana ayrım: sistem broadcast'leri ve custom broadcast'ler.
  - Sistemde 200'ün üzerinde broadcast vardır (slaytta 219); başlıcaları `BATTERY_CHANGED`, `BATTERY_LOW`, `BOOT_COMPLETED`, `ACTION_POWER_CONNECTED`, `AIRPLANE_MODE`, `SCREEN_OFF`, `SCREEN_ON`, `SMS_RECEIVED` (ekrandan, 02:05:00).
- Receiver tanımlamanın iki yolu
  - Manifest-declared: manifest'te `<receiver>` ve `<intent-filter>` ile tanımlanır; uygulama çalışmıyorken de olay yakalanabilir.
  - Context-registered: çalışma anında `registerReceiver(br, filter)` ile kaydedilir, `unregisterReceiver` ile silinir. Activity context'inde activity yok edilene kadar, application context'inde uygulama çalıştığı sürece broadcast alınır (ekrandan, 02:10:00).
  - `onReceive(Context, Intent)` içinde uzun iş yapılmaz; uzun iş için `goAsync()` ya da arka plan görevleri kullanılır.
- Broadcast gönderme (ekrandan, 02:15:00, 02:20:00)
  - `sendOrderedBroadcast`: receiver'lara sırayla gider; her receiver sonucu sonrakine aktarabilir ya da yayını durdurabilir.
  - `sendBroadcast`: tüm receiver'lara belirsiz sırayla gider (normal broadcast).
  - `LocalBroadcastManager.sendBroadcast`: yalnız aynı uygulama içindeki receiver'lara gider; sistem seviyesine çıkmadığı için daha hızlı ve güvenlidir.
  - Gönderme: `Intent` oluşturulur, `setAction` ve `putExtra` ile doldurulur, `sendBroadcast(intent)` çağrılır.
- İzinli broadcast (ekrandan, 02:25:00)
  - Gönderen `sendBroadcast(intent, Manifest.permission.SEND_SMS)` ile, alan `android:permission` özniteliği ya da `registerReceiver(..., permission, null)` ile izin şartı koyar; izin manifest'te `uses-permission` ile bildirilir.
- Receiver'dan servis başlatma ve örnekler
  - `BOOT_COMPLETED` yakalanınca arka plan servisi başlatılabilir; şarja takılınca yükleme/indirme servisi devreye alınabilir.
  - Gelen arama için `PHONE_STATE` dinlenir, `TelephonyManager` sabitleriyle durum ve numara okunur (ekrandan, 02:40:00).
- AlarmManager + PendingIntent alıştırması (ekrandan, 02:30:00)
  - Kullanıcının girdiği saniye kadar sonra `AlarmManager`, `PendingIntent` üzerinden `MyBroadcastReceiver`'ı tetikler; receiver bir toast gösterir ve telefonu 2 saniye titreştirir. Manifest'te `VIBRATE` izni ve aksiyonsuz bir `<receiver>` tanımı vardır.
- Sticky broadcast ve sürüm değişiklikleri
  - Batarya durumu gibi yapışkan broadcast'ler kayıt anında son durumu verir; örnekte batarya durumuna bakılarak şarj olup olmadığı anlaşılır.
  - Yeni Android sürümleri bazı sistem olaylarının manifest'te tanımlanmasını kısıtlar ve dinamik (context) kaydı önerir; Wi-Fi SSID gibi bilgiler artık broadcast ile paylaşılmaz.
- Broadcast receiver alternatifleri (ekrandan, 02:35:00)
  - `LocalBroadcastManager` (uygulama içi) ve `JobScheduler` (sistem koşullarına göre işin ne zaman çalışacağına karar veren zamanlayıcı; `onStartJob` ana thread'de çalışır).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kayıt ve kayıt silme
  - Sensör ve receiver kaydı yaşam döngüsünde karşılıklı metotlarda yapılmalı: `onResume`'da kaydedilen `onPause`'da, `onCreate`'te kaydedilen `onDestroy`'da silinmeli. Gereksiz çalışan sensör pil tüketir.
- Uzun işler callback içine yazılmaz
  - `onSensorChanged`, `onTrigger` ve `onReceive` kısa işler için tasarlanmıştır. Uzun işler `goAsync`, `JobScheduler` ya da başka bir arka plan seçeneğiyle yapılmalı; aksi halde sistem işi yarıda kesebilir.
- Sensörün varlığını kontrol etmek
  - Program farklı cihazlarda farklı sensörlerle karşılaşır; ihtiyaç duyulan sensör `getDefaultSensor(...) != null` ile kontrol edilip yoksa ne yapılacağı tanımlanmalı.
- Eğim tespiti için basit yöntem
  - Düz yüzeydeki telefonda ivmeölçerin bir ekseni yaklaşık 9,81 m/s², diğer ikisi yaklaşık 0 gösterir; eğik yüzeyde değer eksenlere dağılır. Jiroskop bu iş için gerekli değildir.
- Context-registered receiver tercih edilmeli
  - Manifest-declared receiver eski usul kalmıştır; Android güvenlik gerekçesiyle dinamik kaydı öne çıkarıyor. Uygulama kapanırken `unregisterReceiver` çağrılarak takip bitirilir.
- Uygulama içi mesajlar için LocalBroadcastManager
  - Gönderen ve alan aynı uygulamadaysa sistem seviyesine çıkmak gereksiz yük ve gecikme getirir.

## Kısa Tekrar Notları

- Framework: `SensorManager`, `Sensor`, `SensorEvent`, `SensorEventListener`.
- `getSensorList(Sensor.TYPE_ALL)` tüm sensörleri listeler; `getDefaultSensor(tip)` yoksa `null` döner.
- Frekans: 50 Hz, yaklaşık 20 ms'de bir ölçüm. Hız `SENSOR_DELAY_*` sabitleriyle seçilir.
- `values[0..2]`: x, y, z. Işık sensörü yalnız `values[0]` (lüks), yakınlık `values[0]` (cm ya da yakın/uzak).
- Raporlama modları: continuous, on-change, one-shot (trigger, significant motion).
- Jiroskop: eksen etrafındaki açısal hız (rad/s). İvmeölçer: m/s², yerçekimi dahil.
- Oryantasyon sensörü yazılımsaldır ve kullanımdan kalkmıştır.
- Broadcast: publish-subscribe. Sistem ve custom broadcast.
- Manifest-declared: uygulama kapalıyken de çalışır. Context-registered: context geçerli olduğu sürece.
- `sendOrderedBroadcast` sıralı, `sendBroadcast` sırasız, `LocalBroadcastManager` uygulama içi.
- İzinli gönderme/alma ile broadcast'e erişim sınırlanır.
- `AlarmManager` + `PendingIntent` ile ileri bir zamanda receiver tetiklenir.
- Alternatifler: `LocalBroadcastManager`, `JobScheduler`.

## Detaylı Açıklamalar

- Sensör framework'ü ile çalışmanın tipik akışı şöyledir: activity ya da servis `SensorEventListener` arayüzünü uygular, `onCreate` içinde `SensorManager` alınır ve kullanılacak sensörler `getDefaultSensor` ile seçilir, `onResume` içinde `registerListener` ile kayıt yapılır, `onPause` içinde `unregisterListener` ile kayıt silinir. Değerler `onSensorChanged(SensorEvent event)` içinde `event.values` dizisinden okunur. Birden fazla sensör aynı listener'a bağlıysa `event.sensor.getType()` ile ayrım yapılır. `onAccuracyChanged` boş bırakılabilir ama arayüz gereği tanımlanmalıdır.
- Raporlama modları sensörün ne zaman olay ürettiğini belirler. Continuous sensörler sürekli akış üretir; bu yüzden callback içine ağır iş konmamalıdır. On-change sensörlerde değişiklik yoksa olay yoktur: adım sayar duran kullanıcı için her 10 saniyede "0 adım" bildirmez, yakınlık sensörü telefon kulağa yaklaşıp uzaklaştıkça olay üretir. One-shot sensörler ise değer değişiminden çok bağlam değişimini yakalar (oturan kişinin yürümeye başlaması, araca binmesi); olay yakalanınca sensör kendini kapatır. Android'in aktivite tanıma API'si de bu tetikleyici sensörler üzerinden kullanıcıya "şu an araçta" gibi bilgiler sunar.
- Derste incelenen `SensorsActivity` iki sensörü birlikte kullanır. Işık sensörü `SENSOR_DELAY_FASTEST`, ivmeölçer `SENSOR_DELAY_NORMAL` ile kaydedilir. `changeLightMode(lux)` yalnız lüks değeri 25'lik bir dilimden diğerine geçtiğinde (`(int)lux/25 != (int)prevLux/25`) tema değiştirir. İvmeölçer kısmı telefonun aktif kullanılıp kullanılmadığını anlamaya çalışır: x eksenindeki değişim 0,5'i aşarsa geri sayım yeniden başlar, telefon 5 saniye hareketsiz kalırsa uygulama "sonlandırılıyor" mesajıyla kapanır.
- Broadcast receiver'larda manifest ile tanımlama "uygulama kapalıyken bile haber ver" anlamına gelir; context ile kayıt ise yalnız ilgili activity ya da uygulama yaşarken çalışır ve daha kontrollüdür. Gönderme tarafında sıralı yayın bir receiver'ın mesajı işleyip sonrakine aktarmasını sağlar; normal yayın herkese aynı anda gider; yerel yayın uygulama dışına çıkmaz. Receiver içinden servis başlatmak, örneğin cihaz açılınca (`BOOT_COMPLETED`) sürekli çalışacak bir servisi devreye almak ya da şarja takılınca yerelde biriken veriyi ağa göndermek için kullanılır.
- `AlarmManager` alıştırmasında kullanıcı bir sayı girip "Start Counter" düğmesine basar. `startAlert` metodu sayıyı okur, `MyBroadcastReceiver`'a yönelik bir `Intent` ve bundan bir `PendingIntent` oluşturur, `AlarmManager`'a "şu kadar saniye sonra bu PendingIntent'i çalıştır" der. Süre dolunca receiver'ın `onReceive` metodu "Don't panik but your time is up!!!!." toast'unu gösterir ve `Vibrator` ile telefonu 2000 ms titreştirir. Burada bir sistem olayı izlenmez; receiver doğrudan uygulamanın kendi zamanlayıcısıyla tetiklenir. <!-- BELİRSİZ: startAlert metodunun tam kodu karelerde yalnız sonu ("Alarm set in ... seconds" toast'u) görünüyor; ayrıntılar altyazıdan aktarıldı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
