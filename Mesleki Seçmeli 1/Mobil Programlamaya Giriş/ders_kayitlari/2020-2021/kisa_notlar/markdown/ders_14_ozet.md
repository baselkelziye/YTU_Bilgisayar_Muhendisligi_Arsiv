# Ders 14 Çalışma Özeti: Konum Tabanlı Servisler, Geofencing, Google Maps API ve Uygulama Yayınlama

## Genel Konular

- Konum bilgisinin kaynakları
  - Konum bilgisini kullanan uygulamaların sayısı yıllar içinde çok arttı: ebeveynin çocuğunu takip etmesi, navigasyon, akıllı saatler gibi kullanımlar. Bu yüzden telefonun konum bilgisini ne kadar iyi sağladığı önemlidir.
  - Fiziksel olarak üç kaynak vardır: uydu (GPS; ayrıca GLONASS, Hindistan'ın ve Çin'in BeiDou sistemi; hepsine genel olarak "GPS" denir), baz istasyonları ve Wi-Fi erişim noktaları.
  - Dördüncü, enerji harcamayan bir yol daha vardır: Başka bir uygulamanın kısa süre önce aldığı konum bilgisini kullanmak. Düşük güç ya da "no power" modunda istek yapan uygulama, kendi ölçüm yapmadan bu bilgiyi alır.
  - Şehirde baz istasyonu ve Wi-Fi kullanmak akıllıcadır, çünkü daha az enerji harcar. Uydu en uzak kaynaktır ve GPS kullanımı en çok enerjiyi tüketir.
  - Kırsalda baz istasyonu ve erişim noktası uzak olabilir. Konum bir nokta ve çevresinde bir çember olarak üretilir. Çember büyükse hassasiyet düşüktür. Küçük çember için GPS ya da yakında birden fazla baz istasyonu/erişim noktası gerekir. Sinyal güçlerine göre üçgenleme (triangulation) ile yaklaşık konum hesaplanır.

- Android'de konum erişim türleri (ekrandan, 00:20:00, 00:30:00)
  - **Ön plan konumu (foreground location):** Konum bir kez ya da belirli bir süre için gerekiyorsa kullanılır. Örnekler: navigasyonda adım adım yol tarifi, mesajlaşma uygulamasında anlık konum paylaşmak. Uygulamanın bir aktivitesi görünürken ya da uygulama bir ön plan servisi (foreground service) çalıştırırken geçerlidir.
  - Android 10 (API 29) ve üzerinde ön plan servisinin manifestte `android:foregroundServiceType="location"` ile tanımlanması gerekir (ekrandan, 00:25:00).
  - İki izin vardır: `ACCESS_COARSE_LOCATION` (kaba konum) ve `ACCESS_FINE_LOCATION` (hassas konum).
  - **Arka plan konumu (background location):** Konum sürekli paylaşılıyorsa ya da Geofencing API kullanılıyorsa gerekir. Örnekler: aile üyeleriyle sürekli konum paylaşımı, evden çıkınca cihazları kapatan IoT uygulaması. Android 10 ve üzerinde `ACCESS_BACKGROUND_LOCATION` izni manifestte bildirilmelidir. Daha eski sürümlerde ön plan izni verilince arka plan izni de otomatik gelirdi.
  - Bu ayrım Android 8 ile başladı, 9'da belirginleşti, 10 ve 11'de netleşti. Amaç enerji tüketimini azaltmak ve güvenlik açıklarını küçültmektir.

- Konum izinlerinin istenmesi
  - İzin artırımlı (incremental) istenir: önce ön plan izni, gerçekten gerekiyorsa ve geçerli bir sebep varsa sonra arka plan izni.
  - İzinler mümkünse çalışma zamanında (runtime) `checkSelfPermission` ile kontrol edilip istenir. Kullanıcı "While using the app", "Only this time" ve "Deny" seçeneklerini görür.
  - Yalnız o anki konumu göstermek için arka plan izni kesinlikle istenmemelidir.

- Fused Location Provider ile son bilinen konum (ekrandan, 00:35:00)
  - Eski `LocationManager` artık pek kullanılmıyor. Konum hizmeti uzun süredir Google Play Services üzerinden veriliyor. SDK'ya Google Play Services kurulmalıdır.
  - `onCreate` içinde `LocationServices.getFusedLocationProviderClient(this)` ile bir `FusedLocationProviderClient` alınır. `getLastLocation()` çağrılır, `addOnSuccessListener` ve `addOnFailureListener` yazılır.
  - `onSuccess` çalışsa bile `Location` nesnesi `null` gelebilir: konum ayarı kapalıysa (uçak modu, GPS kapalı), cihaz hiç konum kaydetmemişse (yeni ya da fabrika ayarlarına dönmüş cihaz), Google Play Services yeniden başlamış ve konum isteyen etkin bir istemci yoksa.
  - Son konum eski ya da hatalı olabilir. Konumun ne kadar yeni olduğu (zaman kontrolü) ve önceki konumlarla uyumlu olup olmadığı kontrol edilmelidir. Kısa sürede çok uzak bir noktaya sıçrayan konum hatalıdır.

- Pil optimizasyonu (ekrandan, 00:40:00)
  - Konum tabanlı servislerde birinci ölçüt doğru konum, ikincisi pil optimizasyonudur.
  - Arka planda konum toplama kısıtlanır: konum saatte yalnız birkaç kez hesaplanır ve iletilir.
  - Cihaz aynı sabit erişim noktasına bağlı kaldıkça Wi-Fi taraması seyrekleşir ve konum yeniden hesaplanmaz.
  - Geofence tepki süresi onlarca saniyeden yaklaşık iki dakikaya çıkar. Bu değişiklik bazı cihazlarda pil performansını 10 kata kadar iyileştirir.

- Pil tüketimini etkileyen üç parametre: doğruluk, sıklık, gecikme
  - **Doğruluk (accuracy):** `setPriority()` ile ayarlanır. Dört düzey vardır: `PRIORITY_HIGH_ACCURACY` (bütün kaynaklar, en çok enerji), `PRIORITY_BALANCED_POWER_ACCURACY` (GPS yerine mümkünse Wi-Fi ve baz istasyonu, en sık önerilen), `PRIORITY_LOW_POWER` (çoğunlukla baz istasyonu, yaklaşık şehir düzeyi), `PRIORITY_NO_POWER` (yalnız başka uygulamaların ürettiği konum, neredeyse sıfır enerji).
  - **Sıklık (frequency):** `setInterval()` uygulamanın konumu ne sıklıkla isteyeceğini, `setFastestInterval()` başka uygulamalar için hesaplanan konumun uygulamaya en hızlı hangi aralıkla iletilebileceğini belirler (ekrandan, 01:00:00). Değerler milisaniye cinsindendir. Saniyede birden sık istek pek mümkün değildir; saniyede bir istek bile hızlı araç navigasyonu gibi durumlar içindir.
  - **Gecikme (latency):** `setMaxWaitTime()` ile konumların uygulamaya daha seyrek, toplu olarak iletilmesi sağlanır. Bu, hem veri hem pil tasarrufu getirir.

- Konum kullanım senaryoları (ekrandan, 01:05:00)
  - Harita uygulaması: kullanıcı etkin olduğu için genelde yüksek doğruluk, şartlar uygunsa dengeli güç.
  - Hava durumu uygulaması: son bilinen konum yeterlidir, yüksek öncelik gereksizdir.
  - Ev, iş gibi bir yere yaklaşınca güncelleme: geofence giriş tetikleyicisiyle güncellemeyi başlatmak, çıkış tetikleyicisiyle durdurmak.
  - Kullanıcının etkinliğine göre güncelleme: Activity Recognition API ile bisiklet ya da araba kullanımı algılanınca güncellemeyi başlatmak, etkinlik bitince durdurmak.
  - Bir mağazanın yakınına gelince bildirim: geofencing için çok uygun senaryodur, `addGeofences(GeofencingRequest, PendingIntent)` kullanılır.
  - Konumu pasif izleyen uygulama: mümkünse `PRIORITY_NO_POWER`, olmazsa dengeli ya da düşük güç. Çocuk takibinde yüksek doğruluk telefonun şarjını gün bitmeden tüketebilir, denge kurulmalıdır.

- Konum isteği, ayarlar ve güncellemeler
  - `LocationRequest` nesnesine `setInterval`, `setFastestInterval`, `setMaxWaitTime`, `setPriority` ve süre sınırı (expiration) verilir. Süre dolunca istek kendiliğinden biter.
  - Mevcut ayarları kontrol etmek ya da değiştirmek için `LocationSettingsRequest.Builder` ile istek eklenir, `LocationServices` üzerinden ayarlar alınır. Başarılıysa `onSuccess`, sorun varsa `onFailure` çalışır.
  - Güncellemeler `fusedLocationClient.requestLocationUpdates(...)` ile başlar. Sistem sonucu bir `LocationCallback` nesnesinin `onLocationResult` metoduna gönderir. Sonuçta konumla birlikte yükseklik (altitude) ve hız bilgisi de bulunabilir.
  - `onResume` içinde güncellemeler başlatılır, `onPause` içinde `removeLocationUpdates` ile durdurulur.
  - Ekran döndürülünce aktivite yok edilir. Güncelleme isteği durumunu tutan `requestingLocationUpdates` değeri `onSaveInstanceState` içinde Bundle'a yazılır, `onCreate` içinde geri okunur (ekrandan, 01:15:00).

- Arka planda konuma erişim kontrol listesi (ekrandan, 01:20:00)
  - Manifestte kaba/hassas konum izinleri ve Android 10+ için arka plan konum izni gerçekten gerekli mi?
  - Kodda arka plan servisi, `JobIntentService`, `WorkManager`/`JobScheduler`, `AlarmManager` ya da widget'tan çağrılan PendingIntent gibi yapılar var mı? Bunlar yoksa arka plan izni istemenin anlamı yoktur.
  - Kullanıcıya arka plan konumunun ne için ve hangi şartlarda kullanılacağı açıklanmalıdır.

- Geofencing
  - Belirli bölgeler tanımlanır ve üç geçiş izlenir: bölgeye giriş (ENTER), bölgeden çıkış (EXIT), bölge içinde bir süre durma (DWELL).
  - Bölge merkez (enlem, boylam) ve yarıçapla tanımlanır. Uygulama başına yaklaşık 100 geofence tanımlanabilir. 10-20 metre gibi küçük yarıçaplar önerilmez; en az 100 metre gerekir, genelde 1-2 km, bazen 20-30 km kullanılır.
  - Geofence arka planda izlendiği için arka plan konum izni gerekir. `LocationServices.getGeofencingClient(this)` ile `GeofencingClient` alınır (ekrandan, 01:25:00).
  - Her geofence için anahtar, merkez, yarıçap, süre ve izlenecek geçiş türü verilir. `GeofencingRequest` builder ile oluşturulur ve bir başlangıç tetikleyicisi (initial trigger) seçilir.
  - Geçişler bir PendingIntent ve BroadcastReceiver ile yakalanır. `onReceive` içinde olay alınır, hata kontrol edilir, geçiş türü izlenen türle karşılaştırılır, sonra bildirim ya da başka bir eylem yapılır. Uzun iş gerekiyorsa ayrı bir arka plan görevi açılır.
  - Kullanıcı geofence'leri açıp kapatabilmeli ve kendisi tanımlayabilmelidir.

- Geofence'lerin yeniden kaydedilmesi (ekrandan, 01:30:00)
  - Sistem şu durumlarda geofence'leri kendisi geri yükler: Google Play Services güncellenmesi, kaynak kısıtı nedeniyle sistemce öldürülüp yeniden başlatılması, konum sürecinin çökmesi.
  - Uygulama şu durumlarda yeniden kaydetmelidir: cihaz yeniden başlatıldı (boot complete olayı dinlenir), uygulama kaldırılıp yeniden kuruldu, uygulama verisi silindi, Google Play Services verisi silindi, `GEOFENCE_NOT_AVAILABLE` uyarısı geldi (genelde ağ konum sağlayıcısı kapatıldığında).

- Google Maps API ile harita ekleme
  - Google Play Services SDK'si gerekir. Harita genelde bir Maps Activity ya da `MapFragment` ile eklenir.
  - Her uygulama için bir API anahtarı üretilir: Google Cloud Platform Console, proje seçimi, "APIs & Services > Credentials", "Create credentials > API key" (ekrandan, 01:55:00). Anahtar manifestte bir `meta-data` öğesiyle eklenir.
  - Debug sertifikası ve release sertifikası farklıdır. Uygulamayı Google Play'e koymak için release anahtarı gerekir.
  - Aktivite `OnMapReadyCallback` arayüzünü uygular ve `onMapReady(GoogleMap map)` metodunu doldurur. `findFragmentById` ile statik eklenen fragment bulunur, `getMapAsync(this)` çağrılır. Fragment dinamik olarak `FragmentTransaction` ile de eklenebilir (ekrandan, 02:00:00).
  - Harita yüklenirken sırasıyla: Google harita servislerine bağlanma, harita parçalarını indirme, ekranda gösterme, kamera ayarlarını uygulama, kullanıcı etkileşimini gösterme.

- Harita türleri ve ayarları
  - Dört tür: normal (yollar, insan yapımı yapılar, akarsular), hibrit (uydu fotoğrafı üzerinde yollar ve etiketler), uydu (yalnız fotoğraf), arazi (topografik). `setMapType` ile seçilir.
  - İç mekân haritaları varsayılan olarak açıktır; gerekmiyorsa `setIndoorEnabled(false)` ile kapatılır (ekrandan, 02:05:00). Trafik katmanı da ilgili metotla açılabilir.
  - Başlangıç durumu önemlidir: kameranın enlem/boylamı, yakınlaştırma, bakış açısı. Zoom kontrolleri ve kaydırma, yakınlaştırma, döndürme, eğme hareketleri açılıp kapatılabilir. Lite mode, API'nin bazı özelliklerini kısıtlayıp temel bir harita sunar.
  - Ayarlar XML'de statik ya da `GoogleMapOptions` ile programdan dinamik yapılabilir (ekrandan, 02:10:00). Hoca dinamik yapılandırmayı tercih ediyor.

- İşaretçiler (marker), kamera ve konum katmanı
  - İşaretçiler genelde `onMapReady` içinde eklenir. Tıklama için `OnMarkerClickListener` uygulanır ve `setOnMarkerClickListener` çağrılır. Sürüklenebilirlik `draggable(true)` ile verilir; tıklama ve sürükleme olayları izlenebilir.
  - Marker nesneleri `==` ile değil `equals` ile karşılaştırılmalıdır.
  - Kamera açıları: eğim (tilt) ve yön (bearing). Kuzey 0°, doğu 90°, güney 180°, batı 270° yöndür (ekrandan, 02:15:00).
  - Zoom seviyeleri: 1 dünya, 5 kıta, 10 şehir, 15 sokak, 20 bina. `setMinZoomPreference`/`setMaxZoomPreference` ile aralık sınırlanabilir.
  - `moveCamera` ve `animateCamera` ile kamera taşınır. `CameraPosition.Builder` ile hedef, zoom, tilt, bearing ayarlanıp `build()` çağrılır.
  - My Location katmanı `setMyLocationEnabled(true)` ile açılır. `onMyLocationClick` ve `onMyLocationButtonClick` geri çağrıları yazılabilir (ekrandan, 02:20:00).
  - Statik harita bitmap olarak indirilir ve üzerinde etkileşim yapılamaz. Dinamik haritada işaretçi ve kullanıcı etkileşimi vardır.

- Uygulamayı yayınlama
  - Debug modu ile release modu farklıdır. Release sürümü Google Play'e koyarken üretilir.
  - Adımlar: uygulamayı release için yapılandırmak, release sürümünü derleyip imzalamak, test etmek, kaynakları güncellemek, bağımlı sunucu ve servisleri hazırlamak (ekrandan, 02:35:00).
  - APK yerine Android App Bundle önerilir, çünkü farklı cihazlar için gereksiz dosyaları eler. Boyut sınırları vardır.
  - Uygulama ikonu, son kullanıcı lisans sözleşmesi (EULA), başlık, kısa ve uzun açıklama, ekran görüntüleri ve video hazırlanmalıdır. Hedef ülkeler için dil desteği ve doğru kategori/etiket seçimi önemlidir.
  - İmzalama: geliştirici uygulamayı yükleme anahtarı (upload key) ile imzalar, Google uygulamayı uygulama imzalama anahtarı (app signing key) ile yeniden imzalayıp kullanıcıya sunar (ekrandan, 02:40:00). Anahtar kaybedilmemelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Konum konusu çok önemli
  - Konum kullanan uygulama sayısı çok arttı ve konum bilgisinin kalitesi kullanıcıyı doğrudan etkiliyor.
- Gereksiz hassasiyet ve arka plan izni istenmemeli
  - Daha hassas konum daha çok enerji demektir. Hava durumu gibi şehir düzeyi yeterli olan uygulamada hassas konum izni gereksizdir.
  - Yalnız o anki konum için arka plan izni kesinlikle istenmemeli; önce ön plan, gerekirse sonra arka plan izni istenmeli.
- İzinler mümkünse çalışma zamanında alınmalı
  - Güvenlik açısından manifestte statik izin yerine runtime izni daha iyidir; kullanıcı "yalnız bu sefer" gibi seçeneklerle konumunu sürekli paylaşmaktan kurtulur.
- Arka plan güncellemeleri saatte yalnız birkaç kez gelir
  - Arka plan konumu istense bile Android 8 ve sonrası kısıtlamalar yüzünden güncellemeler beklenenden çok daha seyrek olabilir; bu gözden kaçırılmamalı.
- Son bilinen konuma körü körüne güvenilmemeli
  - Zaman ve tutarlılık kontrolü yapılmalı. Hoca, önceki yıllarda rota çizen ödevlerde konumun bir anda çok uzak bir noktaya sıçradığı örneği verdi.
- Geofence'leri yeniden kaydetme gereken durumlar
  - Hangi durumlarda sistemin geri yüklediği, hangi durumlarda uygulamanın yeniden kaydetmesi gerektiği bilinmeli.
- Konum güncellemeleri iş bitince durdurulmalı
  - `removeLocationUpdates` çağrılmazsa sürekli sorgu atılır ve pil tükenir.
- İmzalama anahtarı kaybedilmemeli
  - Kaybedilirse yeni anahtar süreci uzar ve uygulamanın güncellenmesi aksayabilir.

## Kısa Tekrar Notları

- Konum kaynakları: GPS (uydu), baz istasyonu, Wi-Fi; ayrıca başka uygulamanın son konumu (enerji harcamaz).
- GPS en hassas ve en çok enerji tüketen kaynaktır; şehirde Wi-Fi ve baz istasyonu daha verimlidir.
- İki erişim türü: ön plan (bir kez ya da sınırlı süre) ve arka plan (sürekli paylaşım, geofencing).
- İzinler: `ACCESS_COARSE_LOCATION`, `ACCESS_FINE_LOCATION`, Android 10+ için `ACCESS_BACKGROUND_LOCATION`.
- `FusedLocationProviderClient` + `getLastLocation()`; sonuç `null` olabilir.
- Pil üçlüsü: doğruluk (`setPriority`), sıklık (`setInterval`, `setFastestInterval`), gecikme (`setMaxWaitTime`).
- Öncelik düzeyleri: HIGH_ACCURACY, BALANCED_POWER_ACCURACY, LOW_POWER, NO_POWER.
- `requestLocationUpdates` → `LocationCallback.onLocationResult`; `onPause` içinde `removeLocationUpdates`.
- Döndürmede `requestingLocationUpdates` Bundle'da saklanır.
- Geofence: merkez + yarıçap (en az 100 m), uygulama başına yaklaşık 100 adet; ENTER, EXIT, DWELL geçişleri; PendingIntent + BroadcastReceiver.
- Yeniden başlatma, yeniden kurulum, veri silme ve `GEOFENCE_NOT_AVAILABLE` sonrası geofence'ler yeniden kaydedilir.
- Harita: API anahtarı, `OnMapReadyCallback`, `onMapReady`, `getMapAsync`.
- Harita türleri: normal, hibrit, uydu, arazi. Zoom: 1 dünya, 5 kıta, 10 şehir, 15 sokak, 20 bina.
- Kamera: tilt ve bearing; `moveCamera`, `animateCamera`, `CameraPosition.Builder`.
- Yayınlama: App Bundle, mağaza bilgileri, upload key ve app signing key.

## Detaylı Açıklamalar

- **Konum nasıl üretilir?** Telefon konumu uydu, baz istasyonu ve Wi-Fi erişim noktalarından elde eder. Uydu en uzak kaynaktır ve GPS alıcısı en çok enerjiyi harcar, ama en yüksek doğruluğu verir. Wi-Fi ve baz istasyonu yakın olduğu için daha az enerjiyle konum verir; şehirde bunlar yeterlidir. Konum bir nokta ve çevresinde bir belirsizlik çemberi olarak düşünülür. Çember ne kadar büyükse gerçek konum o kadar geniş bir alanın herhangi bir yerinde olabilir. Birden fazla baz istasyonu ya da erişim noktasının sinyal gücü kullanılarak yaklaşık konum hesaplanır. Bunlara ek olarak, başka bir uygulama birkaç saniye önce konum almışsa, düşük güç ya da "no power" modunda istek yapan uygulama o bilgiyi kullanır ve kendisi enerji harcamaz.

- **Ön plan ve arka plan erişimi.** Android eskiden bu ikisini ayırmıyordu. Enerji tüketimi ve kişinin sürekli izlenmesi kaygısıyla bugün iki ayrı izin vardır. Navigasyon ya da konum paylaşımı gibi işler ön plan konumuyla yapılır: aktivite görünürken ya da bir ön plan servisi kalıcı bir bildirimle çalışırken. Ön plan servisi Android 10'dan itibaren manifestte konum türüyle bildirilir:

```xml
<!-- Recommended for Android 9 (API level 28) and lower. -->
<!-- Required for Android 10 (API level 29) and higher. -->
<service
    android:name="MyNavigationService"
    android:foregroundServiceType="location" ... >
    <!-- Any inner elements would go here. -->
</service>

<manifest ... >
  <!-- To request foreground location access, declare one of these permissions. -->
  <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
  <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
</manifest>
```

(ekrandan, 00:25:00)

  Kaba konumda yaklaşık bir blok kadar hata olabilir. Navigasyonda bu, bir sokağı kaçırmak demektir; hava durumunda ise İstanbul'dan Antalya'ya geçişi yakalamak yeterlidir. Arka plan konumu, uygulama kapalıyken de konum üretmesi gereken işler içindir: çocuğun gün boyu takibi, evden çıkınca açık kalan ışığı ya da televizyonu hatırlatan IoT uygulaması, bir yere girince hatırlatıcı gösterme. Bu izin Android 10 ve üzerinde `ACCESS_BACKGROUND_LOCATION` ile bildirilir (ekrandan, 00:30:00).

- **Son bilinen konum.** Kod şu yapıdadır (ekrandan, 00:35:00):

```java
private FusedLocationProviderClient fusedLocationClient;

@Override
protected void onCreate(Bundle savedInstanceState) {
    // ...
    fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
}

fusedLocationClient.getLastLocation()
        .addOnSuccessListener(this, new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                // Got last known location. In some rare situations this can be null.
                if (location != null) {
                    // Logic to handle location object
                }
            }
        });
```

  `onSuccess` konuma erişim yolunun sorunsuz olduğunu söyler, ama konum değeri yine de `null` olabilir. Örneğin GPS donanımı sağlamdır, ama kapalıdır. Gelen konum ayrıca eski olabilir: öğleden sonra istenen konum, telefonda başka hiçbir uygulama konum üretmediği için dün geceden kalmış olabilir. Bu yüzden zaman ve tutarlılık kontrolü önerilir.

- **Arka plan güncellemelerinin sıklığı.** Dakikada bir konum istense bile arka planda saatte bir-dört güncelleme gelebilir. Aynı Wi-Fi ağına bağlı kalındıkça Android konumun değişmediğini varsayar ve yeniden hesaplamaz. Geofence kontrolleri de seyrekleşir; bölgeden çıkış bilgisi iki dakikaya kadar gecikebilir. Kontrol aralığı ne kadar açık olursa pil o kadar iyi kullanılır.

- **Sıklık ayarı.** Örneğin standart aralık 10 saniye ise ve uygulama bazı anlarda 5 saniyelik veriyi işleyebiliyorsa `setFastestInterval` 5 saniye yapılır. Böylece sistem uygun olduğunda başka uygulamalar için hesaplanmış konumu 5 saniyede bir verebilir. İşleme süresi istek aralığından uzunsa daha sık istemek anlamsızdır, çünkü yeni konum eskisi işlenmeden gelir.

- **Konum durumunu korumak.** Harita ekranı yan çevrilince aktivite yok edilir ve güncelleme isteği kaybolur. Bunu önlemek için durum Bundle'a yazılır (ekrandan, 01:15:00):

```java
@Override
protected void onSaveInstanceState(Bundle outState) {
    outState.putBoolean(REQUESTING_LOCATION_UPDATES_KEY,
            requestingLocationUpdates);
    // ...
    super.onSaveInstanceState(outState);
}

@Override
public void onCreate(Bundle savedInstanceState) {
    // ...
    updateValuesFromBundle(savedInstanceState);
}

private void updateValuesFromBundle(Bundle savedInstanceState) {
    if (savedInstanceState == null) {
        return;
    }

    // Update the value of requestingLocationUpdates from the Bundle.
    if (savedInstanceState.keySet().contains(REQUESTING_LOCATION_UPDATES_KEY)) {
        requestingLocationUpdates = savedInstanceState.getBoolean(
                REQUESTING_LOCATION_UPDATES_KEY);
    }

    // ...

    // Update UI to match restored state
    updateUI();
}
```

- **Geofencing.** Geofence, merkezi ve yarıçapı verilen dairesel bir bölgedir. Uygulama bölgeye giriş, çıkış ve bölge içinde durma olaylarından haberdar olur. Böylece hatırlatıcılar yalnız zamana değil yere de bağlanabilir: işe varınca yapılacak bir iş, eve dönünce alınacak bir şey ya da aranan bir ürünün stokta olduğu mağazanın yakınından geçince gelen bildirim. Geofencing istemcisi şöyle alınır (ekrandan, 01:25:00):

```java
private GeofencingClient geofencingClient;

@Override
public void onCreate(Bundle savedInstanceState) {
    // ...
    geofencingClient = LocationServices.getGeofencingClient(this);
}
```

  Geofence'leri eklerken başarının ve hatanın izlenmesi için `addOnSuccessListener` ve `addOnFailureListener` yazılmalıdır. Cihaz yeniden başlatılınca geofence'ler kaybolur. Bu yüzden açılış olayı bir BroadcastReceiver ile dinlenip geofence'ler yeniden kaydedilir.

- **Harita ekleme.** Harita XML'de statik bir fragment olarak ya da kodda dinamik olarak eklenir (ekrandan, 02:00:00):

```xml
<?xml version="1.0" encoding="utf-8"?>
<fragment xmlns:android="http://schemas.android.com/apk/res/android"
    android:name="com.google.android.gms.maps.MapFragment"
    android:id="@+id/map"
    android:layout_width="match_parent"
    android:layout_height="match_parent"/>
```

```java
public class MainActivity extends FragmentActivity
    implements OnMapReadyCallback {
  ...
}

MapFragment mapFragment = (MapFragment) getFragmentManager()
    .findFragmentById(R.id.map);
mapFragment.getMapAsync(this);

@Override
public void onMapReady(GoogleMap map) {
    map.addMarker(new MarkerOptions()
        .position(new LatLng(0, 0))
        .title("Marker"));
}
```

  Dinamik ekleme: `MapFragment.newInstance()` ile fragment oluşturulur, `getFragmentManager().beginTransaction()` ile alınan işlemde `add(R.id.my_container, mMapFragment)` ve `commit()` çağrılır.

- **Statik ve dinamik harita farkı.** Bir öğrencinin fiyatlandırma sayfasında gördüğü ayrım soruldu. Statik harita bölgenin bir fotoğrafı gibi bitmap olarak gelir; üzerinde işaretçi ya da etkileşim yapılamaz. İşaretçi ve kullanıcı etkileşimi isteniyorsa dinamik harita kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
