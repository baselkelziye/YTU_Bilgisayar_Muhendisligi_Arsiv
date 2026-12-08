# Ders 9 Çalışma Özeti: Android'de Veri Saklama (Dosya, SharedPreferences, Parcelable/Serializable) ve Sensörlere Giriş

## Genel Konular

- Android'de veri saklama seçenekleri (ekrandan, 00:20:00 ve 00:25:00)
  - Uygulamaya özel depolama (app-specific storage): dahili bellekte `getFilesDir()` (kalıcı) ve `getCacheDir()` (geçici), harici bellekte `getExternalFilesDir()` ve `getExternalCacheDir()`. Uygulama kaldırılınca bu dosyalar silinir.
  - Paylaşılan depolama (shared storage): resim, ses, video gibi medya dosyalarına `MediaStore` API ile, PDF ve indirilen belgeler gibi diğer dosyalara Storage Access Framework ile erişilir. Android 11 ile makine öğrenmesi veri kümelerinin uygulamalar arasında ortak kullanılması için BlobStoreManager API geldi.
  - Tercihler (preferences): ayar gibi basit, ilkel veriler anahtar-değer olarak saklanır.
  - Veritabanı: ilişkili (yapısal) veri dahili bellekte SQLite ile saklanır; üstündeki Room kütüphanesi erişimi kolaylaştırır.
  - Bunlara ek olarak Firebase gibi bulut tarafında saklama seçeneği vardır.
  - Seçimi belirleyen sorular: ne kadar alan gerekiyor, veri ne kadar gizli, veri paylaşılabilir mi. Paylaşılacak içerik shared storage'a, gizli veri dahili belleğe (tercihler, veritabanı, dosya), büyük ama kritik olmayan veri (ör. oyun) harici belleğe konur.

- İzinler ve Android 10/11 değişiklikleri
  - Harici bellek için temel izinler `READ_EXTERNAL_STORAGE` ve `WRITE_EXTERNAL_STORAGE`'dır. Android 11 ile üçüncü bir izin, `MANAGE_EXTERNAL_STORAGE` eklendi.
  - Kapsamlı depolama (scoped storage): bütün harici belleğe okuma-yazma vermek yerine belirli alanlara erişim açılır.
  - Android 10 ile dahili bellekteki verilerin şifrelenerek saklanması geldi. İkisi birlikte güvenliği artırdı.

- Dahili ve harici bellek farkı (ekrandan, 00:30:00)
  - Dahili bellek her zaman erişilebilir, dosyalar yalnız uygulamaya açıktır, uygulama kaldırılınca silinir.
  - Harici bellek her zaman erişilebilir değildir: telefon bilgisayara USB depolama olarak bağlanınca harici bellekteki uygulamalar engellenir ve kapatılır, SD kart çıkarılabilir. Dosyalar herkes tarafından okunabilir.
  - Harici bellek fiziksel bir SD kart olmak zorunda değildir; dahili bellek içinde de harici alan yaratılabilir. Bu durumda birden fazla harici "volume" olur, bunlara 0, 1, 2 diye sırayla erişilir.
  - Manifest'te `android:installLocation` ile uygulamanın harici belleğe kurulması önerilebilir (`preferExternal`, `auto`); son kararı kullanıcı verir. Harici belleğe "kurulan" uygulamada aslında APK oraya konur, uygulamaya özel dosyalar yine dahili bellekte durur.

- Dosya okuma-yazma (ekrandan, 00:35:00)
  - Yazma: `File` nesnesiyle ya da doğrudan `context.openFileOutput(dosyaAdı, ...)` ile `FileOutputStream` açılır; `write`, `flush`, `close` metotları kullanılır.
  - Okuma: `FileInputStream` → `InputStreamReader` → `BufferedReader`; satırlar `null` gelene kadar okunup `StringBuilder` ile birleştirilir.
  - Dosya işlemleri `try-catch` içinde yapılır; dosya yoksa ya da açılamıyorsa program çökmez.
  - Önbellek işlemleri: `File.createTempFile(...)`, `new File(context.getCacheDir(), dosyaAdı)`, `cacheFile.delete()`, `context.deleteFile(ad)`, `context.fileList()`.
  - Yazmadan önce yer kontrolü: `StorageManager.getAllocatableBytes(...)` ile ayrılabilir alan alınır, gerekenden büyükse yazılır (ekrandan, 00:40:00).
  - Harici bellekte yazma ya da okuma öncesi `Environment.getExternalStorageState()` ile durumun `MEDIA_MOUNTED` ya da `MEDIA_MOUNTED_READ_ONLY` olduğu kontrol edilir.
  - Genel (public) resim klasörü `Environment.getExternalStoragePublicDirectory(DIRECTORY_PICTURES)` ile, uygulamaya özel resim klasörü `context.getExternalFilesDir(DIRECTORY_PICTURES)` ile alınır (ekrandan, 00:45:00).

- SharedPreferences (ekrandan, 01:05:00)
  - Basit verileri anahtar-değer olarak XML dosyasında saklayan API. Dosyayla uğraşmadan, hash mantığıyla hızlı erişim sağlar; oturumlar arasında ve cihaz yeniden başlasa da kalıcıdır.
  - `getSharedPreferences(ad, MODE_PRIVATE)`: ad vererek istenen sayıda tercih dosyası açılır. `getPreferences(MODE_PRIVATE)`: yalnız o aktiviteye ait tek dosya.
  - Yazma: `SharedPreferences.Editor editor = pref.edit(); editor.putInt(anahtar, değer); editor.commit();` (ya da `apply()`).
  - Okuma: `pref.getInt(anahtar, varsayılanDeğer)`; anahtar yoksa varsayılan değer döner. `contains` ve `getAll` metotları da vardır.
  - `onSaveInstanceState` ile farkı: o yalnız ekran döndürmede aktivite yok edilip yeniden yaratılırken veriyi `Bundle` ile taşır, oturumlar arası kalıcılık sağlamaz.

- Uygulamalar arası veri gönderme ve alma (ekrandan, 01:10:00 ve 01:15:00)
  - Metin: `ACTION_SEND`, `EXTRA_TEXT`, `setType("text/plain")`; `Intent.createChooser(...)` ile uygun uygulamalar listelenir.
  - İkili içerik: `EXTRA_STREAM` ile bir resim URI'si, `setType("image/jpeg")`. Birden çok URI için `ACTION_SEND_MULTIPLE` ve `putParcelableArrayListExtra`, tür `image/*`.
  - Alan aktivite manifest'te uygun `intent-filter`'ları tanımlar; `onCreate`'te `getIntent()`, `getAction()`, `getType()` ile gelen isteği ayırıp `handleSendText`, `handleSendImage`, `handleSendMultipleImages` gibi metotlara yönlendirir.

- Serializable ve Parcelable (ekrandan, 01:20:00 ve 01:25:00)
  - Nesneleri hem intent ile taşırken paketlemek hem de dosyaya yazmak için kullanılır.
  - Serializable standart Java arayüzüdür: uygulaması basittir, daha çok çöp üretir, daha yavaştır; parçalama-birleştirme (marshal/unmarshal) işini JVM'e bırakır.
  - Parcelable Android SDK arayüzüdür: özel kod yazılır (`Parcel` alan yapıcı, `CREATOR`, `writeToParcel`, `describeContents`), daha az çöp üretir, daha hızlıdır.
  - Hız farkı az sayıda nesnede küçüktür; nesne sayısı arttıkça Parcelable'ın avantajı büyür.
  - Gönderme `putExtra` / `putParcelableArrayListExtra`, alma `getIntent().getParcelableExtra(anahtar)`.
  - Serializable nesne `ObjectOutputStream.writeObject` + `flush` + `close` ile dosyaya yazılır, `ObjectInputStream.readObject` ile okunur.

- Uygulama örnekleri (ekrandan, 01:30:00, 02:20:00, 02:25:00)
  - Kullanıcı ayarları ekranı: kullanıcı adına göre açılan SharedPreferences dosyasından boy, kilo, yaş, cinsiyet ve gece modu okunup SeekBar, RadioButton ve Switch'lere yazılır; "Güncelle" butonuyla editor'e konup `commit` edilir.
  - Not defteri ekranı: kullanıcıya özel dosyadan metin `FileInputStream` ile okunur; "Kaydet" ile `openFileOutput` + `write` + `close` yapılır ve Toast gösterilir.

- Sensörlere giriş (ekrandan, 02:30:00, 02:35:00, 02:45:00, 02:50:00)
  - Telefonda ivme ölçer, jiroskop, ışık, yakınlık, basınç, sıcaklık, manyetometre gibi fiziksel sensörler vardır. Kamera, mikrofon, Wi-Fi paketleri, takvim ve SMS bilgileri de geniş anlamda sensör verisidir.
  - Donanımsal sensör fiziksel olayı elektriksel sinyale çevirir. Yazılımsal sensör donanımsal sensörlerin verisinden değer hesaplar (ör. doğrusal ivme, yönelim).
  - Android sensör çerçevesinin dört yapısı: `SensorManager`, `Sensor`, `SensorEvent`, `SensorEventListener`.
  - `getSensorList(Sensor.TYPE_ALL)` cihazdaki sensörleri listeler; `getDefaultSensor(...)` ile varlık kontrol edilir; `getResolution`, `getMaximumRange`, `getPower`, üretici ve sürüm bilgisi alınabilir.
  - `onSensorChanged(SensorEvent)`: değerler `event.values[]` içindedir (ışıkta yalnız `[0]`, ivme ölçerde x, y, z için `[0]`, `[1]`, `[2]`). `onAccuracyChanged`: hassasiyet değişince çağrılır.
  - `registerListener` (dinleme sıklığıyla birlikte) `onResume`'da, `unregisterListener` `onPause`'da yapılır.
  - Raporlama modları: sürekli (continuous), değişimde (on-change), tek seferlik (one-shot).

## Hocanın Özellikle Vurguladığı Kısımlar

- Açılan her dosya, işi bitince kapatılmalıdır; aksi halde ciddi performans düşüşü olur.
- Dosya işlemlerinde `try-catch` zorunlu gibi düşünülmelidir; yoksa program çöker.
- Geçici dosyalar `getCacheDir()` ile yaratılmalıdır. Önbellek dosyaları ancak yer daraldığında sistemce temizlenir; düzenli temizlik yazılımcının sorumluluğudur.
- Yazmadan önce boş alanı kontrol etmek, gerçek kullanıcılarda "uygulama durup dururken kapandı" şikayetlerini önler.
- Harici bellekte tek bir alan olduğunu varsaymayın; birden fazla volume olabilir.
- `commit` eşzamanlı (senkron), `apply` eşzamansız (asenkron) yazar. Veri hemen başka bir nesne ya da aktivite tarafından kullanılacaksa `commit`; aciliyet yoksa `apply` tercih edilir.
- Parcelable ile Serializable arasındaki hız farkı "her zaman" değildir; az nesnede fark küçüktür.
- Sensör dinleyicisi uygulamadan çıkınca kendiliğinden kaldırılmaz; `onPause`/`onStop`'ta `unregisterListener` çağrılmalıdır.
- Uygulama bir sensöre mutlaka ihtiyaç duyuyorsa manifest'te `uses-feature` ile `required="true"` yazılmalıdır.

## Kısa Tekrar Notları

- Dört saklama türü: uygulamaya özel depolama, paylaşılan depolama, tercihler, veritabanı. Ek olarak bulut.
- `getFilesDir`/`getCacheDir` dahili, `getExternalFilesDir`/`getExternalCacheDir` harici; hepsi uygulama kaldırılınca silinir.
- Medya → `MediaStore`; belgeler → Storage Access Framework; veri kümeleri → BlobStoreManager (Android 11).
- Harici bellek kontrolü: `Environment.getExternalStorageState()` == `MEDIA_MOUNTED`.
- SharedPreferences: `edit()` → `putX` → `commit()`/`apply()`; okuma `getX(anahtar, varsayılan)`.
- `getSharedPreferences`: çok dosya, ad gerekir. `getPreferences`: aktiviteye ait tek dosya.
- Parcelable: `Parcel` yapıcı + `CREATOR` + `writeToParcel` + `describeContents`.
- Serializable: yalnız `implements Serializable`; `ObjectOutputStream`/`ObjectInputStream`.
- `TYPE_ACCELEROMETER` yerçekimini içerir, `TYPE_LINEAR_ACCELERATION` içermez. Masadaki telefon: ilki bir eksende yaklaşık 9,81, diğerleri 0; ikincisi 0, 0, 0. Serbest düşen telefonda ivme ölçer yaklaşık 0 gösterir.
- İvme ölçer m/s², jiroskop rad/s, ışık lx, manyetik alan μT, sıcaklık °C birimindedir.

## Detaylı Açıklamalar

- **Önbellek ve kalıcı dizin ayrımı.** İnternetten indirilip işlendikten sonra işe yaramayan büyük bir dosya `getFilesDir()` altına değil `getCacheDir()` altına yazılmalıdır. Önbellek dizini, yer daraldığında sistemin ilk sildiği ve yazılımcının toptan temizleyebileceği yerdir; normal dizinde ise dosyaları tek tek kontrol etmek gerekir. Bir öğrencinin sorusu üzerine hoca, sistemin önbelleği çöp toplayıcı kadar sık değil, ancak belleğin belli bir oranı dolduğunda temizlediğini, bu yüzden temizliğin yazılımcıya kaldığını açıkladı.

- **Harici belleğin tuzakları.** Telefon bilgisayara USB depolama olarak bağlandığında harici bellek "sabit disk" moduna geçer ve oradaki çalışan uygulamalar sistem tarafından kapatılır. Bu yüzden sık kullanılan uygulamayı harici belleğe koymak hesaba katılmamış sorunlar doğurabilir; güvenlik söz konusuysa dahili bellek önerilir. Ayrıca dahili bellek içinde yaratılmış harici alan ile SD karttaki alan iki ayrı volume olarak görünür.
  > **Ders sonrası not:** Hoca volume listesinin `getExternalFilesDir` ile döndüğünü söyledi; tüm volume'ları dizi olarak döndüren metot `getExternalFilesDirs()` (çoğul) metodudur.

- **`MANAGE_EXTERNAL_STORAGE` ve kapsamlı depolama.** Hoca, eski `READ/WRITE_EXTERNAL_STORAGE` izinlerinin genel bir erişim verdiğini, Android 10-11 ile gelen yapılarla erişimin daha ince yönetilebildiğini anlattı.
  > **Ders sonrası not:** Hoca `MANAGE_EXTERNAL_STORAGE` iznini "dosya bazında erişim ayarı" olarak tanıttı. Bu izin aslında dosya yöneticisi gibi uygulamalara geniş "tüm dosyalara erişim" verir; belirli alanlara sınırlı erişimi sağlayan yapı kapsamlı depolamadır (scoped storage).

- **`commit` ile `apply`.** Bir öğrenci `apply`'ı "geçici alana yazma", `commit`'i "kalıcıya geçirme" diye tanımladı; hoca asıl farkın zamanlama olduğunu belirtti. `commit` veriyi hemen ve senkron yazar; `apply` önce belleğe yazar, kalıcı belleğe işletim sistemi uygun gördüğünde asenkron aktarır. Büyük veriyi senkron yazmak ilgili thread'i bekletir; `apply` bu sorunu yaşatmaz.

- **Parcelable örneği.** `Details` sınıfında ad, yaş ve telefon alanları vardır. Parcelable hale getirmek için: `Parcel in` alan korumalı yapıcı (`in.readString()` ile alanları okur), `CREATOR` nesnesi (`createFromParcel` ve `newArray` metotlarıyla), `writeToParcel` (alanları aynı sırayla `dest.writeString(...)` ile yazar) ve `describeContents` (0 döner) yazılır. Gönderen aktivite nesneyi `putExtra` ile, alan aktivite `getParcelableExtra` ile alır. Böylece her alanı ayrı `putExtra` ile taşımak gerekmez.

- **İvme ölçer sorusu.** Masada duran telefonda yerçekimini içeren ivme ölçer bir eksende yaklaşık 9,81 m/s², diğer eksenlerde 0 gösterir; doğrusal ivme sensörü 0, 0, 0 gösterir. Doğrusal ivme genelde ayrı donanım olarak değil, ivme ölçer verisinden yerçekimi çıkarılarak yazılımla hesaplanır. Serbest düşen telefon yerçekimiyle birlikte hareket ettiği için ivme ölçer o eksende yaklaşık 0 gösterir; düşme algılama bu sıfıra yaklaşmayı kullanır.

- **Yönelim sensörü.** Ekranın yatay/dikey dönmesi yönelim (orientation) bilgisiyle algılanır; bu yazılımsal bir sensördür.
  > **Ders sonrası not:** Hoca yönelim sensörünün jiroskop ve ivme ölçerden yararlandığını söyledi; ekrandaki tabloda `TYPE_ORIENTATION` için yerçekimi sensörü ile jeomanyetik alan sensörünün `getRotationMatrix()` ile birlikte kullanıldığı yazıyor (ekrandan, 02:35:00).

- **Context nedir?** Bir öğrencinin sorusu üzerine hoca, context'in işletim sistemine "hangi uygulama ya da hangi aktivite için istekte bulunduğunuzu" bildiren bilgi olduğunu anlattı. Aktiviteye özel işlerde aktivite context'i, genel işlerde uygulama context'i verilir. Öğrencinin "bir nevi yazılımsal konumumuz" benzetmesini hoca kabaca doğru buldu.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
