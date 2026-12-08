# Ders 9 Genişletilmiş Notu: Android'de Veri Saklama (Dosya, SharedPreferences, Parcelable/Serializable) ve Sensörlere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Android'de Veri Saklama Seçenekleri
- 2. İzinler, Kapsamlı Depolama ve Güvenlik
- 3. Dahili ve Harici Bellek
- 4. Dosya Okuma ve Yazma
- 5. Önbellek Dosyaları ve Dizin İşlemleri
- 6. Alan Kontrolü ve Harici Bellekte Dosya Saklama
- 7. Paylaşılan Depolama ve Yeni API'ler
- 8. SharedPreferences
- 9. Uygulamalar Arası Veri Gönderme ve Alma
- 10. Serializable ve Parcelable
- 11. Android Studio Örnekleri: Ayarlar ve Not Defteri
- 12. Sensörlere Giriş
- 13. Context Kavramı
- Örnek Sorular
- Dersin Toparlaması

## 1. Android'de Veri Saklama Seçenekleri

Ders, Android programlamada çok önemli bir yeri olan veri saklama konusunun tamamlanmasıyla başladı. Önceki derste bir kısmı hızlıca görülen slaytların üzerinden tekrar geçildi, ardından dosya yönetimi, SharedPreferences, nesne aktarımı ve son olarak sensörler anlatıldı.

Android'de dört temel veri saklama yöntemi vardır:

- **Uygulamaya özel depolama (app-specific storage):** Uygulamaya ait bilgiler iki yerde saklanabilir: dahili bellek ve harici bellek.
- **Paylaşılan depolama (shared storage):** Video, fotoğraf, ses ve diğer belge türleri burada saklanır. Bunlar için farklı API'ler ve çerçeveler (framework) vardır.
- **Tercihler (preferences):** Kişisel ayarlar, uygulama ayarları, oyun ayarları gibi basit, ilkel (primitive) veriler anahtar-değer (key-value) biçiminde SharedPreferences yapısında saklanır. Hem SharedPreferences API'si hem de Preferences API'si vardır ve ikisi birbirinden farklıdır.
- **Veritabanı:** Yapısal, birbiriyle ilişkili veri dahili bellekte saklanan bir veritabanında tutulur. En alt katmanda SQLite vardır; bir üst katmanda Room kütüphanesi SQLite'a erişimi ve bilgi alışverişini kolaylaştırır.

Bunlara ek olarak Firebase'den, genelleştirirsek ağ (sunucu) tarafında saklamadan söz edilebilir. Yani veri hem yerelde hem de ağ üzerinde, bulutta saklanabilir. Firebase, Google'ın sunduğu, çok karmaşık olmayan bir yapıdır: veriler bulutta saklanır, uygulamanın yükü azalır ve cihazda veri silinse bile veri bulutta korunmuş olur.

Hangi yöntemin seçileceğini birkaç soru belirler: ne kadar alana ihtiyaç var, verinin güvenlik seviyesi ne olmalı, veri özel mi, ne tür bir veri saklanacak. Örneğin paylaşılabilir bir içerik söz konusuysa shared storage kullanılır. Çok gizli bir veri söz konusuysa dahili bellekte tercihler, veritabanı ya da dosya yapısı kullanılır. Oyun gibi kritik bilgi taşımayan ama büyük boyutlu uygulamalar ise harici bellekte saklanır.

### 1.1 Saklama türleri tablosu

Ekrandaki tablo türleri şöyle özetliyor (ekrandan, 00:20:00):

| Tür | İçerik | Erişim yöntemi | Gereken izin | Diğer uygulamalar erişebilir mi? | Kaldırılınca silinir mi? |
|---|---|---|---|---|---|
| Uygulamaya özel dosyalar | Yalnız uygulamanın kullandığı dosyalar | Dahili: `getFilesDir()`, `getCacheDir()`; harici: `getExternalFilesDir()`, `getExternalCacheDir()` | Dahili için hiç gerekmez; Android 4.4 (API 19) ve üstünde harici için de gerekmez | Dahili dizindeyse hayır, harici dizindeyse evet | Evet |
| Medya | Paylaşılabilir resim, ses, video | `MediaStore` API | Android 10 (API 29) ve üstünde başka uygulamaların dosyalarına erişirken `READ_EXTERNAL_STORAGE` ya da `WRITE_EXTERNAL_STORAGE`; Android 9 ve altında bütün dosyalar için izin gerekir | Evet, diğer uygulamanın `READ_EXTERNAL_STORAGE` izni olmalı | Hayır |
| Belgeler ve diğer dosyalar | İndirilen dosyalar dahil diğer paylaşılabilir içerik | Storage Access Framework | Yok | Evet, sistem dosya seçicisiyle | Hayır |
| Uygulama tercihleri | Anahtar-değer çiftleri | Jetpack Preferences kütüphanesi | Yok | Hayır | Evet |
| Veritabanı | Yapısal veri | Room kalıcılık kütüphanesi | Yok | Hayır | Evet |

Dahili bellekte iki tür dizin yaratılabilir: `getFilesDir()` kalıcı bilgiler, `getCacheDir()` geçici bilgiler içindir. Harici bellekteki karşılıkları `getExternalFilesDir()` ve `getExternalCacheDir()`'dır. Uygulamaya özel dosyalar uygulama kaldırıldığında otomatik olarak silinir; bunu unutmamak gerekir. Paylaşılan depolama da ikiye ayrılır: paylaşılabilir medya dosyalarına `MediaStore` API ile, ağdan indirilen PDF gibi diğer dosyalara Storage Access Framework ile erişilir.

## 2. İzinler, Kapsamlı Depolama ve Güvenlik

Harici bellek için temelde iki izin vardır: `READ_EXTERNAL_STORAGE` ve `WRITE_EXTERNAL_STORAGE`. Hoca öğrencilere buna eklenen üçüncü iznin ne olduğunu sordu; cevap `MANAGE_EXTERNAL_STORAGE` idi. Bu izin developer.android.com'da görülebilir.

Hocanın anlatımına göre o zamana kadar okuma ve yazma izinleri, uygulamaların dosyalarına genel bir erişim yapısı sunuyordu. Android 10 ve 11 ile birlikte iki yenilik geldi:

- **Kapsamlı depolama (scoped storage):** Bütün harici belleğe okuma-yazma izni vermek yerine belirli bölgelere erişim açılır, harici bellekteki izinler daha ince yönetilir.
- **Dahili bellekte şifreleme:** Android 10 ile dahili bellekteki bütün veriler şifrelenerek saklanır.

Bu iki özellik birleşince Android tarafında güvenlik bir adım daha iyi yönetilebilir ve daha güvenli hale geldi.

> **Ders sonrası not:** Hoca `MANAGE_EXTERNAL_STORAGE` iznini "dosya bazında erişim hakkı ayarı yapma imkanı" olarak tanıttı. Bu izin aslında dosya yöneticisi, yedekleme gibi uygulamalara harici bellekte geniş bir "tüm dosyalara erişim" hakkı verir. Belirli alanlarla sınırlı, daha ince erişimi sağlayan yapı kapsamlı depolamadır.

Anahtar-değer biçimindeki veriler için SharedPreferences kullanılır. Bu yapıyla dosyaya doğrudan uğraşmadan daha hızlı okuma-yazma yapılır. SharedPreferences dosyaları da uygulama kaldırılınca silinir ve korunaklı bir alandadır; diğer uygulamalar erişemez. Tek bir dosya ya da birden fazla SharedPreferences dosyası yaratılabilir. İlişkisel veri SQLite'ta, çoğunlukla Room kütüphanesiyle saklanır; bu da güvenli bölgededir.

## 3. Dahili ve Harici Bellek

### 3.1 Temel farklar

Ekrandaki karşılaştırma şöyledir (ekrandan, 00:30:00):

- **Dahili bellek:**
  - Her zaman erişilebilir.
  - Buraya kaydedilen dosyalara yalnız uygulama erişebilir.
  - Uygulama kaldırılınca sistem uygulamanın dahili bellekteki bütün dosyalarını siler.
  - Ne kullanıcının ne de diğer uygulamaların dosyalara erişmemesi isteniyorsa en iyi yer burasıdır.
- **Harici bellek:**
  - Her zaman erişilebilir değildir; kullanıcı onu USB depolama olarak bağlayabilir, bazen cihazdan çıkarabilir.
  - Herkes tarafından okunabilir (world-readable); kaydedilen dosyalar denetim dışında okunabilir.
  - Uygulama kaldırılınca sistem dosyaları yalnız `getExternalFilesDir()` ile alınan dizine kaydedilmişse siler.
  - Erişim kısıtlaması gerekmeyen, diğer uygulamalarla paylaşılacak ya da kullanıcının bilgisayardan erişeceği dosyalar için en iyi yerdir.

Hoca harici belleğin korunaksız bir bölge olduğunu vurguladı. Telefon USB depolama olarak etkinleştirildiğinde, o sırada harici bellekte yüklü ve çalışan bir uygulama varsa bu uygulama engellenir ve kapatılır. Telefon artık bir sabit disk moduna geçmiştir. Bu yüzden sık kullanılan bir uygulamayı harici belleğe yüklemek hesaba katılmamış sıkıntılar yaratabilir. Güvenlik söz konusuysa ve çoğu durumda uygulamaların dahili belleğe yüklenmesi tavsiye edilir.

### 3.2 Kurulum yeri

Uygulamalar varsayılan olarak dahili belleğe kurulur; manifest'te `android:installLocation` özniteliğiyle uygulamanın harici belleğe kurulmasına izin verilebilir (ekrandan, 00:30:00). Hedef doğrudan harici bellek gösterilebilir (`preferExternal`) ya da `auto` denip seçim kullanıcıya bırakılabilir. Ancak yazılımcı harici belleği önerse bile kullanıcı sonradan yerini değiştirebilir ya da dahili belleği seçebilir; yazılımcının bunu değiştirme şansı yoktur. Kullanıcılar bu seçeneği özellikle APK boyutu çok büyük olduğunda ve harici bellekleri dahili bellekten büyük olduğunda takdir eder.

Hoca küçük bir ayrıntı daha verdi: harici belleğe "kurulduğu" düşünülen bir uygulamada aslında APK dosyası harici belleğe yerleştirilir. Belki herkese açık dizinler de oraya konur, ama uygulamaya özel diğer bütün dosyalar yine dahili bellektedir.

### 3.3 Harici bellek her zaman tek değildir

Harici bellek sürekli erişilebilir değildir; yalnız fiziksel olarak takılı olduğu ve SD kartta sorun olmadığı sürece erişilebilir. Hocanın vurguladığı önemli bir nokta şudur: dahili bellek kendi üzerinde de harici alan yaratabilir. Yani harici bellek fiziksel olarak SD kart olmak zorunda değildir. Bazı üreticiler, özellikle SD kart takılamayan telefonlarda, dahili belleğin bir kısmını harici alan olarak ayırır; böylece fiziksel olarak dahili olan bellek hem dahili hem harici kullanılır.

Bu, sabit disklerde bölümler (volume) yaratmaya benzer. Dahili bellekte bir harici alan yaratılmışsa hem bu alan hem de SD karttaki alan iki farklı volume olarak erişilebilir. Tek bir harici bellek olduğunu düşünmek doğru değildir; yönetim buna göre yapılmalıdır. Volume'lara 0, 1, 2, 3 diye sırayla erişilir: üç tane varsa üçü, iki tane varsa ikisi döner.

> **Ders sonrası not:** Hoca volume'ların context üzerinden `getExternalFilesDir` ile döndüğünü söyledi. Bütün volume'ları dizi olarak döndüren metot `getExternalFilesDirs()` (çoğul) metodudur; tekil `getExternalFilesDir()` yalnız birincil volume'u verir.

Uygulama kaldırıldığında dahili bellekteki dosyalar silinir. Harici bellekte de silinmesini istediğiniz dosyalar varsa, bunları `getExternalFilesDir()` ile yaratılan dizine koymak gerekir; böylece uygulama kaldırıldığında sistem bu dizini de siler.

### 3.4 Diğer noktalar

- Uygulamaların verilerini başka uygulamalarla paylaşmak için content provider yapısı vardır (ekrandan, 00:25:00). Bu yapı özellikle rehber ve SMS uygulamalarında kullanılır; ayrıntısına ileriki derslerde bakılacağı söylendi.
- Dosyalar birer akış (stream) olduğundan, işi biten her dosya C'de olduğu gibi kapatılmalıdır; yoksa ciddi performans düşüşü yaşanabilir.
- Emülatörde ya da bağlı fiziksel cihazda dosyalara erişmek için Android Studio'nun Device File Explorer özelliği kullanılır. Bu sayede telefon içindeki klasörlerde gezilip telefonda üretilen bir dosya bilgisayara alınabilir.
- SharedPreferences ilkel veri tiplerini saklar: boolean, float, int, long. String teknik olarak ilkel değil, nesne olarak oluşturulur; ama çok sık kullanıldığı için o da saklanabilir. Bilgiler XML dosyasında anahtar-değer biçiminde tutulur.

## 4. Dosya Okuma ve Yazma

Dosya yaratmanın iki yolu vardır. Birincisinde `getFilesDir()` kullanılarak bir `File` nesnesi üzerinden dosya yaratılır. İkincisinde dosya adı verilip context üzerinden `openFileOutput` metodu çağrılır ve doğrudan dosyaya erişilir. Her iki durumda da bir `FileOutputStream` elde edilir; Java'da olduğu gibi işler çıktı ve girdi akışları üzerinden yürür.

Akışın önemli metotları:

- `write`: veriyi yazar.
- `close`: akışı kapatır.
- `flush`: belleğe (tampona) yazılmış bilginin o anda ikincil belleğe, yani depolamaya yazılmasını sağlar. `flush` çağrılmazsa aktarım asenkron olur; işletim sistemi uygun olduğu zaman tampondaki bilgiyi alıp ikincil belleğe yazar. `flush` çağrıldığında veri o anda senkron biçimde kaydedilir.

Hoca `try-catch` mekanizmasının önemini bir kez daha hatırlattı. Dosya işlemlerinde dosyanın olmaması ya da açılamaması gibi durumlar çok sık karşılaşılan durumlardır. Teknik olarak zorunlu olmasa da `try-catch` uygulanmazsa program böyle bir durumda çöker.

Okuma tarafında önce okunacak dosyanın adı verilerek bir `FileInputStream` yaratılır. Sonra bir `InputStreamReader` ile hangi biçimde (karakter kodlaması) okunacağı belirlenir. Ardından `BufferedReader` ile satır satır, `null` gelene kadar okunur ve satırlar `StringBuilder` ile birleştirilir. Ekrandaki kod şöyledir (ekrandan, 00:35:00; kodun üst satırları karede kesik):

```java
// ... InputStreamReader inputStreamReader =
        new InputStreamReader(fis, StandardCharsets.UTF_8);
StringBuilder stringBuilder = new StringBuilder();
try (BufferedReader reader = new BufferedReader(inputStreamReader)) {
    String line = reader.readLine();
    while (line != null) {
        stringBuilder.append(line).append('\n');
        line = reader.readLine();
    }
} catch (IOException e) {
    // Error occurred when opening raw file for reading.
} finally {
    String contents = stringBuilder.toString();
}
```

Hoca slaytların sonunda Parcelable ve Serializable arayüzlerinin konuşulacağını, bunların nesneleri bütün halinde ikili (binary) biçimde dosyaya kaydetmek için değerli olduğunu söyledi. Genelde dosyalar ikili ve metin olmak üzere iki biçimde saklanır; Android'in yeni desteklemeye başladığı, temel biçimi değiştirmeyen ama tür olarak yönetilebilir başka dosya türleri de vardır.

## 5. Önbellek Dosyaları ve Dizin İşlemleri

Sonradan silinmesi sorun yaratmayacak ve kalıcı olması gerekmeyen dosyalar mutlaka `getCacheDir()` ile yaratılan dizinde saklanmalıdır. Örneğin uygulama internetten yüksek boyutlu bir dosya indirdi ve içindeki bilgiyi işledikten sonra o dosyadan kurtulmak gerekiyorsa, dosyayı `getFilesDir()` ile değil `getCacheDir()` ile yaratmak çok daha sağlıklıdır. Bellek dolduğunda ilk silinecek alan önbellek dizinleridir; yazılımcının periyodik olarak temizleyebileceği alan da önbellek dizinidir. Normal bir dizinde ise dosyaları tek tek kontrol etmek gerekir.

**Soru:** İşletim sistemi önbellek dizinini ne zaman temizliyor?
**Cevap:** Özellikle yer yetmediğinde temizliyor. Bunu çöp toplayıcı (garbage collector) kadar sık çalışan bir yapı olarak düşünmemek gerekir; ikincil bellek, yani dahili depolama belli bir oranı doldurduğunda bu işlem gerçekleşir.

**Soru:** Telefon kapatılıp açıldığında önbellek temizleniyor mu?
**Cevap:** Hoca bu konuda özel bir bilgisi olmadığını, bakması gerektiğini söyledi.

Hoca biraz sonra slayttaki notla bu sorunun cevabını tamamladı: önbellek dizinindeki dosyalar yer sıkışmadıkça temizlenmez ve temizlikten asıl sorumlu yazılımcıdır. Bilgisayarda tarayıcının önbelleğini temizlemek ya da "30 günde bir temizle" gibi otomatik bir ayar kurmak gibi, uygulamada da bu alanın düzenli temizlenmesi gerekir.

Ekrandaki önbellek işlemleri şunlardır (ekrandan, 00:35:00):

```java
File.createTempFile(filename, null, context.getCacheDir());
File cacheFile = new File(context.getCacheDir(), filename);
cacheFile.delete();
context.deleteFile(cacheFileName);
Array<String> files = context.fileList();
```

Önbellek dosyası iki yolla silinir: dosyanın kendisi üzerinden `delete()` ile ya da context üzerinden dosya adını `deleteFile` metoduna parametre olarak vererek. Bulunulan context'teki dosyalar `fileList()` ile listelenir. İç içe (nested) dizin yaratmak için önce `getFilesDir()` ile bir dizin alınır, sonra bu dizin yeni yaratılacak dosyanın yapıcısına verilerek dosyanın o dizinin altında yaratılması sağlanır. `getFilesDir()` ve `getCacheDir()` metotlarının birer `File` nesnesi döndürdüğünü ve dönen değerin buna göre değerlendirilmesi gerektiğini hoca ayrıca belirtti.

## 6. Alan Kontrolü ve Harici Bellekte Dosya Saklama

### 6.1 Yazmadan önce alan kontrolü

Uygulamanın çalıştığı telefonun belleğinin ne kadar olduğu ve kullanıcının hangi sınırlarda kullandığı bilinmediği için, yazma işleminden önce depolamanın doluluğunu kontrol etmek gerekir. Uygulama context'i üzerinden `StorageManager` alınır, o andaki ayrılabilir alan bilgisi alınır ve gerekli boyuttan büyükse yazmaya devam edilir. Ekrandaki kod (ekrandan, 00:40:00):

```java
// App needs 10 MB within internal storage.
private static final long NUM_BYTES_NEEDED_FOR_MY_APP = 1024 * 1024 * 10L;

StorageManager storageManager =
        getApplicationContext().getSystemService(StorageManager.class);
UUID appSpecificInternalDirUuid = storageManager.getUuidForPath(getFilesDir());
long availableBytes =
        storageManager.getAllocatableBytes(appSpecificInternalDirUuid);
if (availableBytes >= NUM_BYTES_NEEDED_FOR_MY_APP) {
    storageManager.allocateBytes(
            appSpecificInternalDirUuid, NUM_BYTES_NEEDED_FOR_MY_APP);
} else {
    Intent storageIntent = new Intent();
    storageIntent.setAction(ACTION_MANAGE_STORAGE);
    // Display prompt to user, requesting that they choose files to remove.
}
```

Burada $1024 \times 1024 \times 10 = 10\,485\,760$ bayt, yani 10 MB gerekir. Aynı slaytta `StorageStatsManager.getFreeBytes()` ve `getTotalBytes()` metotları da yer alıyor.

> **Hocanın vurgusu:** Bu kontroller ilk geliştirme aşamasında pek dikkate alınmaz, ama uygulama gerçek kullanıcılarla buluştuğunda "uygulamam durup dururken kapandı" gibi olumsuz geri bildirimler gelebilir. Muhtemelen o kişi depolama sınırında kullanıyordur ve kontrol yapılmadığı için sorun çıkmıştır. Bu kontrolleri uygulamanın bir parçası yapmak değerlidir.

Slayttaki not ise alanı önceden kontrol etmenin zorunlu olmadığını, doğrudan yazmayı deneyip `IOException` yakalamanın da bir yol olduğunu söylüyor; örneğin PNG'yi JPEG'e çevirerek kaydederken dosyanın boyutu önceden bilinmez (ekrandan, 00:45:00). Belleğin o andaki durumunu döndüren `getFreeSpace()` ve `getTotalSpace()` metotları da vardır.

### 6.2 Harici bellekte genel ve özel dosyalar

Harici belleğe dosya kaydederken iki tür dosyadan söz edilir: genel (public) ve özel (private) dosyalar. İndirilen resim, video gibi dosyalar genel dosyalar altında düşünülür. Harici belleğe yazmak için `WRITE_EXTERNAL_STORAGE`, okumak için `READ_EXTERNAL_STORAGE` izni alınmış olmalıdır. Yeni API'ler için uygulama geliştirenlerin Android 11 ile gelen `MANAGE_EXTERNAL_STORAGE` yapısını da dikkate alması gerekir; amaç kullanıcıya daha izole, güvenliği artırılmış depolama alanları ve dosya erişimi sunmaktır.

Harici belleğe yazmadan ya da okumadan önce oranın erişilebilir olduğu kontrol edilmelidir. Bunun için `Environment` sınıfı üzerinden harici belleğin durum (state) bilgisi alınır ve `MEDIA_MOUNTED` (yazılabilir) ya da `MEDIA_MOUNTED_READ_ONLY` (salt okunur) olup olmadığına bakılır. Bu kontrol yapılmazsa SD kart o anda çıkarılmışsa sorun çıkar.

Hoca ekrandaki iki kodun farkını sordu (ekrandan, 00:45:00):

```java
public File getPublicAlbumStorageDir(String albumName) {
    // Get the directory for the user's public pictures directory.
    File file = new File(Environment.getExternalStoragePublicDirectory(
            Environment.DIRECTORY_PICTURES), albumName);
    if (!file.mkdirs()) {
        Log.e(LOG_TAG, "Directory not created");
    }
    return file;
}

public File getPrivateAlbumStorageDir(Context context, String albumName) {
    // Get the directory for the app's private pictures directory.
    File file = new File(context.getExternalFilesDir(
            Environment.DIRECTORY_PICTURES), albumName);
    if (!file.mkdirs()) {
        Log.e(LOG_TAG, "Directory not created");
    }
    return file;
}
```

**Soru:** Bu iki kod arasındaki fark nedir?
**Cevap (bir öğrenci, hocanın düzeltmesiyle):** Birincisinde harici belleğin herkese açık ana resim klasörü alınır. İkincisinde uygulamaya ait bir alanda özel olarak yaratılan klasör kullanılır. Birinci yol her uygulamaya açık resimler saklamak içindir; ikincisi yalnız o uygulamaya özel bir dizin yapısı yaratır ve uygulama silinince bu özel alan da otomatik olarak kaldırılır.

Hoca bu kodların developer.android.com'da bulunduğunu, beş dakikada rahatça anlaşılabileceğini, önemli olanın Android'deki temel noktaları konuşmak olduğunu söyledi.

Slayttaki ikinci not, uygulama kaldırıldığında sistemin dahili bellekteki bütün dosyaları ve `getExternalFilesDir()` ile harici belleğe kaydedilen bütün dosyaları sildiğini; `getCacheDir()` ile yaratılan önbellek dosyalarının ise düzenli olarak elle silinmesi gerektiğini söylüyor (ekrandan, 00:45:00).

## 7. Paylaşılan Depolama ve Yeni API'ler

Paylaşılan depolamada iki tür içerik vardır: medya içerikleri ile dosyalar ve diğer belge türleri (PDF, kitap biçimleri gibi). `MediaStore` API medya içeriklerine, Storage Access Framework diğer dosya türlerine erişimi mümkün kılar.

Android 11 ile yeni bir özellik geldi. Veri kümesi (dataset) kullanımının, makine öğrenmesi ve yapay zekâ uygulamalarının yaygınlaşmasıyla, bir uygulamanın karar verebilmesi ve öğrenebilmesi için gereken verilere erişimini sağlayan BlobStoreManager API ortaya kondu. Bu API ile telefona yüklenmiş bir veri kümesine farklı uygulamalar ortak bir noktadan erişebilir. Böylece önemli bir ihtiyaç karşılanmış ve standartlaşma sağlanmış olur. Özetle paylaşılan depolamada üç kol vardır: medya içerikleri, PDF ve kitap gibi diğer dosyalar ve makine öğrenmesine hizmet eden veri kümeleri.

## 8. SharedPreferences

### 8.1 Temel yapı

SharedPreferences, basit tipteki verileri anahtar-değer mantığıyla saklamak için sunulmuş bir API'dir. İki şekilde dosya yaratılabilir:

- `getPreferences`: yalnız o aktiviteye ait tek bir SharedPreferences dosyası yaratır. Yalnız mod bilgisi verilir, dosya adı gerekmez.
- `getSharedPreferences`: iki bilgi alır, context ve yaratılacak dosyanın adı. Bu yolla istenen sayıda, farklı türde SharedPreferences dosyası oluşturulabilir.

Mod olarak `MODE_PRIVATE` seçilmesi istenir.

SharedPreferences kalıcı veri saklama yöntemidir; veriyi oturumlar arasında, cihaz yeniden başlasa da kullanabilmek için ortaya atılmıştır. Örneğin bir ayar ekranında yapılan kayıt başka bir aktivitede kullanılabilir. Dosyanın karmaşık yapısıyla uğraşmak yerine hash mantığında olduğu gibi anahtarla erişilir; bu da okuma performansını artırır.

`onSaveInstanceState` ile karşılaştırıldığında: orada oturumlar arası veri taşıma yoktur. Yalnız cihaz döndürüldüğünde aktivite `onDestroy` olup yeniden `onCreate` ile başlatıldığında, `Bundle` nesnesinde duran bilgi tekrar kullanılabilir.

### 8.2 Okuma ve yazma

Ekrandaki kodlar şöyledir (ekrandan, 01:05:00):

```java
Context context = getActivity();
SharedPreferences sharedPref = context.getSharedPreferences(
        getString(R.string.preference_file_key), Context.MODE_PRIVATE);

SharedPreferences sharedPref = getActivity().getPreferences(Context.MODE_PRIVATE);

// yazma
SharedPreferences sharedPref = getActivity().getPreferences(Context.MODE_PRIVATE);
SharedPreferences.Editor editor = sharedPref.edit();
editor.putInt(getString(R.string.saved_high_score_key), newHighScore);
editor.commit();   // ya da apply()

// okuma
SharedPreferences sharedPref = getActivity().getPreferences(Context.MODE_PRIVATE);
int defaultValue = getResources().getInteger(R.integer.saved_high_score_default_key);
int highScore = sharedPref.getInt(getString(R.string.saved_high_score_key), defaultValue);
```

Düzenleme yapabilmek için SharedPreferences nesnesinin `edit()` metodu çağrılarak bir `Editor` yaratılır. Yazma `putInt`, `putFloat` gibi, okuma `getInt` gibi metotlarla yapılır.

### 8.3 commit ile apply farkı

Hoca `commit` ile `apply` arasındaki farkı sordu.

**Soru:** `commit` ile `apply` arasındaki fark nedir?
**Cevap:** Bir öğrenci `apply`'ın değişikliği geçici bölgeye aktardığını, `commit`'in ise bütün değişiklikleri geçici bölgeden kalıcı bölgeye geçirdiğini söyledi. Hoca asıl farkın "anında yapmak ile belli bir süre sonra yapmak" arasında olduğunu belirtip ipucu verdi; doğru terim senkron ve asenkron idi. `commit`, veriyi birincil bellekte bekletmeden doğrudan ve senkron yazar. `apply` ise veriyi o andaki uygunluğa bağlı olarak önce belleğe yazar, sonra ikincil belleğe aktarır; yani asenkron çalışır.

Ne zaman hangisi? Veri hemen başka bir nesne ya da aktivite tarafından kullanılacaksa `commit` gerekir. Aciliyet yoksa, o anda daha kritik işler varsa ve yazmanın işletim sisteminin uygun gördüğü bir zamanda yapılması yeterliyse `apply` çağrılır. Yazılacak veri büyüdükçe işi senkron yapmak ilgili process ya da thread'in, hizmet bekleyen diğer process veya thread'leri bekletmesine yol açar; `apply` anında yazmak zorunda olmadığı için bu sıkıntıyı yaratmaz.

> **Ek bilgi (derste anlatılmadı):** `commit()` yazmanın başarılı olup olmadığını `boolean` olarak döndürür; `apply()` bir şey döndürmez. Bu yüzden sonucu kontrol etmek gereken durumlarda `commit()` kullanılır.

### 8.4 Varsayılan değerle okuma

Hoca ekrandaki son iki satırın ne yaptığını sordu.

**Soru:** `defaultValue` ve `highScore` satırları ne yapıyor?
**Cevap:** Bir öğrenci kayıtlı en yüksek skorun alınmaya çalışıldığını, bulunamazsa önceden atanmış varsayılan değerin döndüğünü söyledi. Hoca bunu doğruladı: aranan anahtar SharedPreferences'ta yoksa hata dönmesin diye bir varsayılan değer verilir. Birinci satır bu varsayılan değeri sabitlerin bulunduğu kaynak (resources) dosyasından getirir. İkinci satırda `getInt` ile değer okunmaya çalışılır; ilk parametre değerin okunacağı anahtar, ikinci parametre değer okunamazsa atanacak varsayılan değerdir.

Kritik olmayan ama hatırlanması faydalı başka metotlar da vardır: `contains` ile bir anahtarın var olup olmadığı kontrol edilir, `getAll` ile bütün değerler alınır, almak istenen değerin tipine göre diğer `getX` metotları kullanılır.

## 9. Uygulamalar Arası Veri Gönderme ve Alma

### 9.1 Basit veri gönderme

Veri aktarırken intent kullanılır: önce veriyle hangi aksiyonun yapılması istendiği belirlenir, sonra bilgi intent'e yerleştirilir. Ekrandaki örnekler (ekrandan, 01:10:00):

```java
// Metin gönderme
Intent sendIntent = new Intent();
sendIntent.setAction(Intent.ACTION_SEND);
sendIntent.putExtra(Intent.EXTRA_TEXT, "This is my text to send.");
sendIntent.setType("text/plain");
startActivity(sendIntent);

// Seçici ile metin gönderme
startActivity(Intent.createChooser(sendIntent, getResources().getText(R.string.send_to)));

// İkili içerik (resim) gönderme
Intent shareIntent = new Intent();
shareIntent.setAction(Intent.ACTION_SEND);
shareIntent.putExtra(Intent.EXTRA_STREAM, uriToImage);
shareIntent.setType("image/jpeg");
startActivity(Intent.createChooser(shareIntent, getResources().getText(R.string.send_to)));
```

İlk örnekte doğrudan bir metin yerleştirilmiş, verinin tipi `setType` ile `text/plain` olarak atanmıştır. İkinci örnekte `createChooser` eklenmiştir; bu, veriyi işleyebilecek uygulamaları seçenek olarak getirir. İkili içerik göndermek, örneğin resim göndermek için tanımlanmış bir URI nesnesi eklenir ve bunun JPEG olduğu belirtilir. Bunlar kullanımı kolaylaştıran hazır yapılardır; kendi özel nesneler de intent'e yüklenip gönderilebilir (bkz. Bölüm 10).

Birden fazla URI gönderilecekse URI tipinde bir `ArrayList` yaratılır, gönderilecek URI'ler bu listeye eklenir ve `putParcelableArrayListExtra` metoduyla karşı tarafa gönderilir. Tip `image/*` olarak verilir; yıldız bütün resim türlerini kapsar. Bu resimleri gönderebilecek uygulamalar, örneğin e-posta uygulamaları, seçenek olarak karşımıza çıkar.

### 9.2 Gelen veriyi karşılama

Gönderilen bilgiyi alan aktivitenin de bu bilgileri karşılaması gerekir. Ekrandaki örnekte (ekrandan, 01:15:00) `MyActivity` manifest'te üç `intent-filter` tanımlar:

- `android.intent.action.SEND`, kategori `DEFAULT`, MIME tipi `image/*`: tek resim alabilir.
- `android.intent.action.SEND`, kategori `DEFAULT`, MIME tipi `text/plain`: düz metin alabilir.
- `android.intent.action.SEND_MULTIPLE`, kategori `DEFAULT`, MIME tipi `image/*`: birden fazla resmi birlikte alabilir.

Java tarafında önce gelen intent karşılanır: `getIntent()` ile intent, `getAction()` ile aksiyon, `getType()` ile tip alınır. Ardından bir karşılaştırma yapılır. Neden? Çünkü bu aktivite birden fazla aksiyonu birden fazla tip için yapabileceğini söylüyor ve isteğin hangi uygulamadan, ne amaçla geldiği bilinmiyor.

```java
void onCreate (Bundle savedInstanceState) {
    ...
    // Get intent, action and MIME type
    Intent intent = getIntent();
    String action = intent.getAction();
    String type = intent.getType();

    if (Intent.ACTION_SEND.equals(action) && type != null) {
        if ("text/plain".equals(type)) {
            handleSendText(intent); // Handle text being sent
        } else if (type.startsWith("image/")) {
            handleSendImage(intent); // Handle single image being sent
        }
    } else if (Intent.ACTION_SEND_MULTIPLE.equals(action) && type != null) {
        if (type.startsWith("image/")) {
            handleSendMultipleImages(intent); // Handle multiple images being sent
        }
    } else {
        // Handle other intents, such as being started from the home screen
    }
    ...
}
```

`handleSendText` metin için `getStringExtra(Intent.EXTRA_TEXT)`, `handleSendImage` tek resim için `getParcelableExtra(Intent.EXTRA_STREAM)`, `handleSendMultipleImages` ise `getParcelableArrayListExtra(Intent.EXTRA_STREAM)` kullanır. Manifest'te "yapabilirim" denen her aksiyon için mutlaka onu karşılayacak bir metot tanımlanmış olmalıdır. Slayttaki uyarı, gelen veriyi dikkatle kontrol etmeyi hatırlatır: başka bir uygulamanın ne göndereceği bilinemez; yanlış MIME tipi gelebilir ya da resim çok büyük olabilir; ikili veri ana (UI) thread yerine ayrı bir thread'de işlenmelidir.

## 10. Serializable ve Parcelable

### 10.1 Karşılaştırma

Hoca bu arayüzleri karşılaştırabilecek birinin olup olmadığını sordu.

**Soru:** Serializable ve Parcelable ne için kullanılır, farkları nedir?
**Cevap:** Bir öğrenci bunların nesneleri dosyaya kaydetmek için kullanıldığını, Serializable'ın Java'nın, Parcelable'ın Android'in arayüzü olduğunu ve Parcelable'ın Android için optimize edildiğinden daha iyi performans verdiğini söyledi. Hoca söylenenlerin çoğunun doğru olduğunu, ama bir düzeltme gerektiğini belirtti: bu arayüzler yalnız dosyaya yazmak için değil, nesneleri intent üzerinden taşırken paketlemek için de kullanılır.

İki arayüzün özellikleri:

- **Serializable:** Standart Java arayüzüdür. Basittir, daha fazla çöp (garbage) üretir, biraz daha yavaş çalışır.
- **Parcelable:** Android SDK'nın sunduğu yapıdır. Uygulaması biraz daha karmaşıktır, daha az çöp üretir, daha hızlıdır ve özel kod yazılması beklenir.

İnternette pek çok karşılaştırma bulunabilir, ama "Serializable yavaştır, Parcelable hızlıdır" diye kesin bir genelleme yoktur; testler birkaç özel durum için yapılmıştır. Görülen şudur: Serializable, parçaların bir araya getirilmesi ve parçalara ayrılması (marshal ve unmarshal) işinin bütün sorumluluğunu JVM'e bırakır. Parcelable'da ise parseller yazılımcı tarafından özel olarak oluşturulur; bu özelleştirme işi hızlandıran önemli bir avantajdır.

> **Hocanın vurgusu:** Ne kadar çok nesne yazılırsa Parcelable'ın performans farkı o kadar artar. Birkaç nesne gönderilecek ya da kaydedilecekse aradaki fark büyük değildir. Nesne sayısı arttıkça fark açılır ve Parcelable belirgin avantaj sağlar.

Serializable da özelleştirilebilir, ama basit olduğu ve işi kolaylaştırdığı için genelde olduğu gibi kullanılır. Çok büyük ya da çok sayıda nesne yazılmayacaksa Serializable iş görür; taşınan verinin boyutu ve sayısı arttıkça kendi parselini oluşturup Parcelable ile uygulamak daha akıllıca olur. İkisi de intent nesnesiyle veri aktarmak için kullanılır; Serializable daha çok dosyaya yazmak için kullanılır, Parcelable da bir alternatif olarak karşımıza çıkar.

> **Ek bilgi (derste anlatılmadı):** Android belgeleri `Parcel`'in genel amaçlı bir serileştirme mekanizması olmadığını, platform sürümleri arasında biçimi değişebileceği için kalıcı depolamaya yazılmaması gerektiğini belirtir. Bu yüzden dosyaya kalıcı kayıt için genelde Serializable (ya da JSON, veritabanı) tercih edilir; Parcelable asıl olarak süreçler ve bileşenler arası aktarım içindir.

### 10.2 Parcelable uygulama örneği

Örnekte `Details` adında sıradan bir sınıf vardır: ad, yaş ve telefon numarası alanları, getter ve setter'lar ve bir yapıcı. Parcelable'a özel hiçbir şey yoktur, standart bir Java kodudur. Parcelable tarafında ise kod şu adımlarla özelleştirilir (ekrandan, 01:20:00):

1. Sınıf `Parcelable` arayüzünü uygular (`implements Parcelable`).
2. `Parcel` tipinde nesne alan bir yapıcı yazılır; alanlar buradan okunur.
3. Bir `CREATOR` yaratılır; nesnenin hangi sınıfa ait olduğu bilgisi verilir. Bu genelleştirilebilir, ama sınıfa özel yapmak performansı daha da artırır. `createFromParcel` parselden nesneyi oluşturur (her seferinde yapıcıya başvurur), `newArray` ise `Details` tipinde dizi oluşturur.
4. `writeToParcel` metodu uygulanır; `dest.writeString(...)` ile bütün öznitelikler yazılır.
5. `describeContents` metodu yazılır.

```java
package ...; // slayttaki paket adı burada kısaltıldı

import android.os.Parcel;
import android.os.Parcelable;

public class Details implements Parcelable {

    private String name;
    private String age;
    private String phone;

    public Details(String name, String age, String phone) {
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    protected Details(Parcel in) {
        name = in.readString();
        age = in.readString();
        phone = in.readString();
    }

    public static final Creator<Details> CREATOR = new Creator<Details>() {
        @Override
        public Details createFromParcel(Parcel in) {
            return new Details(in);
        }

        @Override
        public Details[] newArray(int size) {
            return new Details[size];
        }
    };

    public String getName() { return name; }
    public String getAge() { return age; }
    public String getPhone() { return phone; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(age);
        dest.writeString(phone);
    }
}
```

Getter'lar karede alt alta, ayrı satırlarda yazılıydı; burada yer kazanmak için tek satıra alındı. Hoca bu yapı için "karmaşık deniyor ama çok da zor değil" dedi; Serializable'da bunların hiçbiri yoktur.

### 10.3 Parcelable nesneyi aktivitelere aktarma

Bir butona basıldığında ekrandaki bilgiler alınır, gerekli Toast mesajları üretilir. Ardından `Details` tipinde bir değişken tanımlanır ve `intent.putExtra("information", details)` ile intent'e konur. `putParcelableExtra` benzeri kullanımlar ya da `putParcelableArrayListExtra` da çağrılabilir. Karşı taraf yine `getIntent()` ile `getParcelableExtra("information")` metodunu çağırır, hangi parselin açılacağını anahtarla belirtir ve gelen bilgiyi `Details` tipindeki bir değişkene (örnekte `student`) aktarır. Sonra bu nesne üzerinden aktivitedeki alanlar doldurulur.

Böylece bir aktiviteden diğerine her alanı tek tek `putExtra` ile koymak yerine bir nesne ya da nesne listesi tek seferde aktarılır. Hoca bunun, dönemin başında `Person` sınıfı yaratıldığında sorulan "bunu aktiviteler arasında nasıl aktaracağız" sorusunun cevabı olduğunu belirtti.

### 10.4 Serializable nesneyi dosyaya kaydetme

Android tarafında Serializable için yalnız `Serializable` arayüzünü uygulamak yeterlidir; diğer kısımlarda özel bir fark yoktur. Ekrandaki örnek (ekrandan, 01:25:00; sağa taşan satırların sonu karede kesik):

```java
public class SerializationDemo extends Activity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        Person person = new Person();
        person.setName("...");
        person.setAddress("...");
        person.setNumber("...");

        //save the object
        saveObject(person);

        // Get the Object
        Person person1 = (Person) loadSerializedObject(new File("/sdcard/save_o..."));
        System.out.println("Name : " + person1.getName());
    }

    public void saveObject(Person p) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStre...);
            oos.writeObject(p); // write the class as an 'object'
            oos.flush();        // flush the stream to insure all of the information
            oos.close();        // close the stream
        } catch (Exception ex) {
            Log.v("Serialization Save Error : ", ex.getMessage());
            ex.printStackTrace();
        }
    }

    public Object loadSerializedObject(File f) {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(...));
            Object o = ois.readObject();
            return o;
        } catch (Exception ex) {
            Log.v("Serialization Read Error : ", ex.getMessage());
            ex.printStackTrace();
        }
        return null;
    }
}
```

Önce `Person` tipinde bir nesne yaratılır ve değerleri atanır. Sonra temelde iki metot çağrılır. Kaydeden metotta bir `ObjectOutputStream` yaratılır (içine `FileOutputStream` verilir); `writeObject` denince nesne otomatik olarak ikili dosyaya yazılır. Daha önce anlatılan `flush` metodu bütün bilginin o anda senkron olarak dosyaya yazılmasını sağlar. Okumada `ObjectInputStream` kullanılır. Burada adımlar iç içe yazılmıştır; önceki örneklerde önce `FileInputStream`, sonra `ObjectInputStream` ayrı ayrı tanımlanıyordu. `readObject` ile okunan bilgi `Person` nesnesine aktarılır. Örnekte okunacak yer doğrudan bir dosya yoluyla verilmiş; bu context üzerinden de yapılabilir. Son olarak sonuç `System.out.println` ile komut satırına basılır. Örnekteki kişi bilgileri slayttaki örnek verilerdir; burada "..." ile gösterildi.

Hoca her iki yapının da sıkça kullanıldığını, nesne yazma ve okuma sırasında faydalanılacak yapılar olduğunu vurguladı.

## 11. Android Studio Örnekleri: Ayarlar ve Not Defteri

### 11.1 Kullanıcı ayarları ekranı (SharedPreferences)

Hoca Android Studio'da hazır bir projeden `UserSettingsActivity` sınıfını gösterdi (ekrandan, 01:30:00). Emülatör açılmadığı için ekranın kendisi dersin sonraki bölümünde, telefona bağlanarak gösterildi (ekrandan, 02:20:00).

`onCreate` içinde önce önceki aktiviteden intent ile gelen kullanıcı adı okunur; örneğin kullanıcı "ABC" adıyla giriş yaptıysa bu bilgi `currentUserName` değişkenine alınır. Sonra `findViewById` ile değişkenler tanımlanır. Ardından `getSharedPreferences` adlı yardımcı metot çağrılır:

```java
public void getSharedPreferences(){
    context = getApplicationContext();
    pref = context.getSharedPreferences(currentUserName, context.MODE_PRIVATE);
    editor = pref.edit();

    //Getting values from shared preferences
    String height = pref.getString("height", "0");
    String weight = pref.getString("weight", "0");
    String age = pref.getString("age", "0");
    String sex = pref.getString("sex", "none");
    Boolean nightMode = pref.getBoolean("mode", false);

    /*Setting values*/
    username.setText("Kullanıcı Adı : " + currentUserName);
    //sex
    if(sex.equals("man"))
        man.setChecked(true);
    if(sex.equals("woman"))
        woman.setChecked(true);
    //day mode
    mode.setChecked(nightMode);
    if(nightMode)
        mode.setText("Gece Modu Aktif");
    else
        mode.setText("Gündüz Modu Aktif");
    //height,weight,age
    heightText.setText(height);
    height_seekBar.setProgress(Integer.valueOf(height));
    weightText.setText(weight);
    weight_seekBar.setProgress(Integer.valueOf(weight));
    ageText.setText(age);
    age_seekBar.setProgress(Integer.valueOf(age));
}
```

Önemli nokta, SharedPreferences dosyasının kullanıcı adıyla açılmasıdır: her kullanıcının ayarları ayrı bir dosyada durur. Dosya açıldıktan sonra düzenleme moduna geçirilir ve bir editor tanımlanır. Boy, kilo, yaş, cinsiyet ve uygulamanın gece modu bilgisi SharedPreferences'tan okunur ve ekrandaki farklı UI bileşenlerine yazılır. SeekBar'lar `setProgress` ile ayarlanır.

Dinleyiciler (listener) de kurulur:

```java
public void setListeners(){
    /*Setting listeners*/
    height_seekBar.setOnSeekBarChangeListener(this);
    weight_seekBar.setOnSeekBarChangeListener(this);
    age_seekBar.setOnSeekBarChangeListener(this);

    update.setOnClickListener((v) -> {
        editor.putString("height", heightText.getText().toString());
        editor.putString("weight", weightText.getText().toString());
        editor.putString("age", ageText.getText().toString());
        if(man.isChecked())
            editor.putString("sex", "man");
        if(woman.isChecked())
            editor.putString("sex", "woman");
        editor.putBoolean("mode", mode.isChecked());
        // ... (karede kesik)
    });
}
```

"Güncelle" butonuna basıldığında ekrandaki bilgiler alınıp editor'e eklenir ve sonunda editor `commit` ile SharedPreferences'a yazılır. Hoca "aslında bu kadar basit" dedi.

Ekranın XML tarafında TextView, RadioGroup, RadioButton, SeekBar ve Button gibi farklı UI bileşenleri vardır ve hepsi bir ScrollView içindedir (ekrandan, 02:20:00). Ekranda kullanıcı adı, cinsiyet (Erkek/Kadın), boy, kilo ve yaş SeekBar'ları, "Uygulama Modu" anahtarı ve "GÜNCELLE" butonu görünür. Hoca canlı olarak şunu gösterdi: değerler değiştirilip "Güncelle"ye basılmadan geri çıkılırsa ekrana yeniden girildiğinde değerler 0, 0, 0 gelir. Değerler değiştirilip "Güncelle"ye basıldıktan sonra yeniden girildiğinde değerler SharedPreferences'tan olması gerektiği gibi gelir.

Mod anahtarının değişimi `setOnCheckedChangeListener` ile takip edilir; bu bir compound button'dur. SeekBar'lar için her biri için ayrı anonim sınıf (butonlarda olduğu gibi) yaratmak yerine aktivite `SeekBar.OnSeekBarChangeListener` arayüzünü uygular ve `onProgressChanged` metodu yazılır. Üç farklı SeekBar olduğu için metoda hangi SeekBar'ın geldiğine bakılır ve ilgili değer güncellenir. `setListeners` bölümünde her SeekBar için `setOnSeekBarChangeListener` çağrılır ki ekrandaki değişiklikler takip edilebilsin.

Hoca, mümkünse ve uygun bir yapı varsa ekranlarda farklı UI bileşenleri kullanılmasını önerdi.

### 11.2 Not defteri ekranı (dosya)

İkinci örnek, bir not defteri gibi düşünülebilecek "Notlarım" ekranıdır (ekrandan, 02:25:00). Bir şey yazılıp "Kaydet"e basılır, ekrandan çıkılır; tekrar girildiğinde dosyaya kaydedilmiş değer geri gelir.

Kod tarafında yine kullanıcının adı `getIntent()` ile alınır. Sonra `openFileInput` ile kullanıcıya ait dosya için bir `FileInputStream` açılır; dosya adı olarak kullanıcı adı kullanılır, çünkü her kişinin ayrı bir dosyası vardır. Ardından `InputStreamReader`, `BufferedReader` ve `StringBuilder` tanımlanır ve slayttaki örnekte olduğu gibi okuma yapılır. Okunan bilgi `setText` ile ekrana yazılır. Bütün bunlar `onCreate` çalıştığında yapılır.

```java
// onCreate içinden (karenin üst kısmı kesik)
    BufferedReader br = new BufferedReader(isr);
    String str;
    StringBuilder buf = new StringBuilder();
    while ((str = br.readLine()) != null) {
        buf.append(str + "\n");
    }
    fis.close();
    noteField.setText(buf.toString());
}catch (Exception e){
    e.printStackTrace();
}

public void saveNoteIntoStorage(){
    try{
        FileOutputStream fos = openFileOutput(currentUsername, Context.MODE_PRIVATE);
        fos.write(noteField.getText().toString().getBytes());
        fos.close();
        Toast.makeText(NotepadActivity.this, "Not Kaydedildi", Toast.LENGTH_SHORT).show();
    }catch (Exception e){
        e.printStackTrace();
    }
}
```

Kaydetme `saveNoteIntoStorage` metodundadır: `currentUsername` ile ilişkili bir çıktı akışı açılır, not alanındaki (EditText) metin alınıp `getBytes()` ile bayta çevrilerek yazılır, akış kapatılır ve "Not Kaydedildi" Toast mesajı gösterilir. Hoca, yapılan işlemlerin sonunda kullanıcıyı bilgilendiren mesajlar üretmenin önemli olduğunu belirtti. Üstteki silme (çöp kutusu) butonu hem ekrandaki metni temizler hem de boş metni dosyaya kaydeder; yalnız ekranı temizleyip dosyaya kaydetmemek de bir seçenek olabilirdi, ama bu örnekte böyle tercih edilmiştir. "Kaydet" butonu da aynı `saveNoteIntoStorage` metodunu çağırır.

Hoca, soruların saklanması gibi daha karmaşık verilerde buna ek olarak Serializable ya da Parcelable da tercih edilebileceğini, farklı uygulamaların mümkün olduğunu söyledi.

## 12. Sensörlere Giriş

### 12.1 Sensör türleri

Veriyi saklamak kadar veriyi toplamak da önemlidir. İnsanın beş duyusu olduğu gibi, telefonun da ortamla ilgili karar verebilmek için ortamdan ve telefondaki farklı kaynaklardan bilgi toplaması gerekir. Hoca telefondaki sensörleri sordu; sıcaklık, yakınlık ve ışık sensörlerini kendisi saydı, öğrenciler basınç sensörünü ekledi. Hoca listeyi ivme ölçer, jiroskop ve yakınlık (proximity) sensörüyle tamamladı.

Android sensör çerçevesi, cihazdaki sensörlerin listesini, aralıklarını (range) ve ne sıklıkla veri toplayabileceklerini paylaşır. Ekrandaki genel bakış slaytına göre çerçeve şunları sağlar (ekrandan, 02:30:00):

1. Cihazda hangi sensörlerin bulunduğunu belirlemek.
2. Bir sensörün en yüksek aralık, üretici, güç gereksinimi ve çözünürlük gibi yeteneklerini belirlemek.
3. Ham sensör verisini almak ve verinin en düşük alınma hızını belirlemek.
4. Sensör değişikliklerini izleyen dinleyicileri kaydetmek ve kaydını silmek.

Fiziksel sensörlere ek olarak kamera, mikrofon, Wi-Fi üzerinden gelen paket bilgileri, takvimdeki bilgiler ve SMS bilgileri de teknik olarak birer sensör bilgisidir. Bunlar fiziksel sensör olmadığından daha çok sanal sensör olarak adlandırılır.

### 12.2 Donanımsal ve yazılımsal sensör

Android iki tip sensör sunar: donanımsal (hardware) ve yazılımsal (software). Hoca farkı sordu ve kendisi cevapladı: donanımsal sensörde donanım parçası üzerinde gerçekleşen fiziksel olay elektriksel sinyale dönüştürülüp aktarılır. Yazılımsal sensör ise donanımsal sensörlerin bilgilerini kullanarak sayısal değer üreten bir yazılımdır.

**Soru:** Telefonun konum bilgisini vermesi yazılımsal sensör mü sayılır?
**Cevap:** Konum bilgisinin farklı kaynakları vardır. GPS ve GLONASS uydularla haberleşerek konum sağlar; bu durumda sensörler donanım olarak çalışır. Ama konum yalnız uydulardan alınmaz; erişim noktaları (access point) ve baz istasyonlarından toplanan veriler de konum verisi olarak sunulur. Bunların hepsi genelde donanımsal sensör olarak geçer, yazılımsal sensör olarak adlandırılmaz.

**Soru:** Yazılımsal sensöre örnek verilebilir mi?
**Cevap:** Hoca sırası geldiğini söyleyip tabloya geçti.

### 12.3 Sensör tablosu

Ekrandaki tablo şöyledir (ekrandan, 02:35:00):

| Sensör | Tür | Açıklama | Yaygın kullanım |
|---|---|---|---|
| `TYPE_ACCELEROMETER` | Donanım | Üç eksende (x, y, z) cihaza uygulanan ivme kuvveti, m/s², yerçekimi dahil | Hareket algılama (sallama, eğme) |
| `TYPE_AMBIENT_TEMPERATURE` | Donanım | Ortam sıcaklığı, °C | Hava sıcaklığını izleme |
| `TYPE_GRAVITY` | Yazılım ya da donanım | Üç eksende yerçekimi kuvveti, m/s² | Hareket algılama |
| `TYPE_GYROSCOPE` | Donanım | Üç eksen etrafında dönme hızı, rad/s | Dönme algılama |
| `TYPE_LIGHT` | Donanım | Ortam ışık düzeyi, lx | Ekran parlaklığını ayarlama |
| `TYPE_LINEAR_ACCELERATION` | Yazılım ya da donanım | Üç eksende ivme kuvveti, m/s², yerçekimi hariç | Tek eksende ivmeyi izleme |
| `TYPE_MAGNETIC_FIELD` | Donanım | Üç eksende jeomanyetik alan, μT | Pusula |
| `TYPE_ORIENTATION` | Yazılım | Üç eksen etrafındaki dönme derecesi; yerçekimi ve jeomanyetik alan sensörleriyle `getRotationMatrix()` kullanılarak hesaplanabilir | Cihaz konumunu belirleme |
| `TYPE_PRESSURE` | Donanım | Ortam hava basıncı, hPa ya da mbar | Basınç değişimini izleme |
| `TYPE_PROXIMITY` | Donanım | Bir nesnenin ekrana uzaklığı, cm | Görüşme sırasında telefonun konumu |
| `TYPE_RELATIVE_HUMIDITY` | Donanım | Bağıl nem, % | Çiğ noktası, nem izleme |
| `TYPE_ROTATION_VECTOR` | Yazılım ya da donanım | Dönme vektörünün üç bileşeni | Hareket ve dönme algılama |

### 12.4 Doğrusal ivme neden yazılımsal?

Hoca doğrusal ivmenin (`TYPE_LINEAR_ACCELERATION`) neden genellikle yazılımsal uygulandığını sordu ve açıkladı: ivme ölçer zaten telefonda donanımsal sensör olarak vardır. Standart bir ivme ölçer değerlerini verirken yerçekimi ivmesini de hesaba katar. Buna ek olarak bir donanım sensörü daha koyup doğrusal ivme olarak çalıştırmak anlamlı değildir. Yapılan şey, normal ivme ölçerin verisinden yerçekimi ivmesini yazılımla arındırmak ve yerçekiminden bağımsız bir ivme değeri döndürmektir. Bu yüzden telefonda genelde ayrı bir donanım sensörü bulunmaz.

### 12.5 Masadaki ve düşen telefon

Hoca bir düşünce sorusu sordu: yukarıdan aşağıya bırakılan bir telefonun ivme ölçeri ne ölçer? Önce iki tür ivme ölçeri ayırmak için masadaki telefonu tartışmaya açtı.

**Soru:** Masada duran telefonda üç eksenin değerleri ne olur?
**Cevap:** Yerçekimi ivmesi dahilse bir eksen yaklaşık 9,81, diğer eksenler 0 gösterir. Yerçekimi dahil değilse hepsi 0 olur. Yani `TYPE_ACCELEROMETER` 9,81, 0, 0 gösterirken `TYPE_LINEAR_ACCELERATION` 0, 0, 0 gösterir.

**Soru:** Yerçekimini işin içine katan `TYPE_ACCELEROMETER` ile ölçülürse, yukarıdan aşağıya düşen telefonun düşüş eksenindeki ivmesi ne olur?
**Cevap:** Bir öğrenci 9,81 gösterileceğini söyledi; hoca bunun doğru olmadığını belirtti. Düşen telefon yerçekimiyle birlikte hareket ettiği için ivme ölçer o eksende 0 gösterir. Bu sayede o eksendeki ivme sıfıra yaklaştığında telefonun düştüğü anlaşılabilir.

> **Ek bilgi (derste anlatılmadı):** İvme ölçer aslında kütleçekimi dışındaki kuvvetlerden doğan "özgül kuvveti" ölçer. Masadaki telefonu masa yukarı doğru iter, bu yüzden yaklaşık $9{,}81\ \text{m/s}^2$ okunur. Serbest düşüşte bu tepki kuvveti olmadığından okuma sıfıra yaklaşır.

Bu, günlük hayatta telefonun ve kişinin hareketlerini anlamak için çok sık kullanılır: kişi yürüyor mu, arabayla mı gidiyor, düştü mü. Örneğin iOS'un bu konuda iddiaları vardır: kullanıcının başına bir şey geldiğini, sahte bir düşmeyi gerçek bir düşmeden ayırabildiğini söyler. Bunun arka planında başka işler de vardır, ama önce ivme ölçer ve jiroskoptan veri toplamak gerekir.

### 12.6 İvme ölçer ile jiroskop ve birimler

**Soru:** İvme ölçer ile jiroskop arasındaki fark nedir?
**Cevap:** İvme ölçer bir eksen doğrultusundaki hareketin ivmesini ölçer, birimi m/s²'dir. Jiroskop bir eksen etrafındaki dönme hızını ölçer, birimi rad/s'dir.

Diğer birimler: sıcaklık sensörü Celsius, ışık sensörü lüks, manyetometre (mikro)tesla, basınç sensörü bar ya da paskal cinsinden değer üretir; ekrandaki tabloda basınç hPa ya da mbar olarak yazılıdır (ekrandan, 02:35:00).

**Soru:** Telefon yatay konuma çevrildiğinde bunu algılamak için jiroskop mu kullanılıyor?
**Cevap:** Daha çok yönelim (orientation) sensörü kullanılır. Bu, fiziksel sensörlerden yararlanarak bilgi üreten yazılımsal bir sensördür. Böylece telefonun yatay mı dikey mi olduğu anlaşılıp ekran düzeni buna göre ayarlanır.

> **Ders sonrası not:** Hoca yönelim sensörünün jiroskop ve ivme ölçerden yararlandığını söyledi. Ekrandaki tabloda `TYPE_ORIENTATION` için yerçekimi sensörü ile jeomanyetik alan sensörünün `getRotationMatrix()` metoduyla birlikte kullanıldığı yazıyor (ekrandan, 02:35:00).

Yakınlık sensörü mesafeyi santimetre olarak ya da kabaca "uzak/yakın" diye verebilir; son dönem sensörler daha ayrıntılı bilgi verir. Telefon konuşma sırasında kulağa götürüldüğünde yakınlık sensörü bunu anlayıp ekranı kapatır; hem enerji tasarrufu sağlanır hem de yanlışlıkla tuşa basılması önlenir.

### 12.7 Android'de sensör yönetimi

Android tarafında dört temel yapı vardır:

- `SensorManager`: sensör hizmetine erişim sağlar.
- `Sensor`: istenen sensörü tanımlar.
- `SensorEvent`: gerçekleşen olayları ve gelen bilgiyi taşır.
- `SensorEventListener`: sensör tarafında bir değişiklik olduğunda bunu yakalamak için hazırda bekleyen dinleyicidir.

Konum yöneticisinde (location manager) olduğu gibi önce `SensorManager` kullanılarak bir nesne oluşturulur ve sistem hizmetinden sensör hizmeti istenir. Cihazdaki sensörleri anlamanın yolu `getSensorList` metodudur. `Sensor.TYPE_ALL` verilirse bütün sensörler döner; `TYPE_MAGNETIC_FIELD`, `TYPE_AMBIENT_TEMPERATURE`, `TYPE_ACCELEROMETER` gibi belirli bir tip verilirse o tipteki sensörler döner. Liste dönmesinin nedeni, bazı cihazlarda aynı tipten birden fazla sensör olabilmesidir.

`getResolution`, `getMaximumRange`, `getPower` gibi metotlarla sensörün özellikleri, hangi üreticiye ait olduğu ve sürümü öğrenilebilir; bazı uygulamalarda bu bilgilere ihtiyaç duyulur. Örnekte `SensorManager` üzerinden yerçekimi sensörünün olup olmadığına, varsa üreticisine (Google mı) ve sürümüne bakılıyor. Hemen altında ivme ölçerin olup olmadığı kontrol ediliyor. Uygulama sensörle ilgili bir iş yapıyorsa ve sensör yoksa gerekli önlemler burada alınmalıdır.

İki kritik metot vardır:

- `onSensorChanged(SensorEvent event)`: sensörde değer üretildikçe değerleri aktarır. Değer, `SensorEvent` nesnesinin `values` dizisinden alınır. Işık sensörünün tek değeri olduğu için `values[0]` okunur; ivme ölçerin üç ekseni olduğu için `values[0]`, `values[1]`, `values[2]` x, y, z eksenlerini verir.
- `onAccuracyChanged(Sensor sensor, int accuracy)`: sensörün okuma hassasiyetinde değişiklik olduğunda çağrılır; sensörde bir bozulma olduğunu tespit etmekte faydalı olabilir.

Bir sensörü dinlemek için mutlaka kaydetmek (register) ve ne sıklıkla dinlenmek istendiğini belirtmek gerekir. Örneğin ivme ölçer ve jiroskop saniyede 100-200 kez değer üretebilir ve bunların sık dinlenmesi kritiktir; ışık sensörü ise saniyede bir dinlense de büyük sorun olmaz. Bazı sensörler istenen sıklık bilgisini kullanır; bazıları bunu almaz, yalnız değişiklik olduğunda bildirim yapar.

Ekrandaki örnek (ekrandan, 02:45:00):

```java
public class SensorActivity extends Activity implements SensorEventListener {
    private SensorManager sensorManager;
    private Sensor mLight;

    @Override
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        mLight = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Do something here if sensor accuracy changes.
    }

    @Override
    public final void onSensorChanged(SensorEvent event) {
        // The light sensor returns a single value.
        // Many sensors return 3 values, one for each axis.
        float lux = event.values[0];
        // Do something with this sensor value.
    }

    @Override
    protected void onResume() {
        super.onResume();
        sensorManager.registerListener(this, mLight, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }
}
```

> **Hocanın vurgusu:** Uygulamadan çıkıldı diye sensör dinleyicisinin kaydı kendiliğinden silinmez. Aktivitenin durumu değişiyor, `onPause` ya da `onStop`'a düşülüyorsa gereksiz kaynak tüketmemek için `SensorManager` üzerinden `unregisterListener` çağrılmalıdır.

Uygulama bir sensöre mutlaka ihtiyaç duyuyorsa, daha önce kamerada olduğu gibi manifest'te `uses-feature` ile tanımlanmalı ve `required` özelliği `true` yapılmalıdır. Böylece o sensörü (ör. ivme ölçeri) olmayan telefonlar uygulamayı görmez. `false` yapılırsa bunun bir özellik olduğu ama zorunlu olmadığı, uygulamanın bazı özellikleri eksik olsa da hizmet vermeye devam edebileceği belirtilmiş olur.

> **Ek bilgi (derste anlatılmadı):** `uses-feature` ile `required="true"` bildiren uygulamaların uyumsuz cihazlarda görünmemesini sağlayan filtreleme Google Play mağazası tarafında yapılır; uygulama başka yollarla kurulursa Android bunu kurulum sırasında engellemez.

### 12.8 Raporlama modları

Sensörlerin örnekleme frekansı ve veri aktarma modları vardır; ayrıntıları Android 9 ile biraz değişmiştir. Ekrandaki slayt üç modu verir (ekrandan, 02:50:00):

- **Sürekli (continuous):** Olaylar, `batch` fonksiyonuna verilen `sampling_period_ns` parametresiyle belirlenen sabit hızda üretilir. Örnek: ivme ölçer ve jiroskop.
- **Değişimde (on-change):** Olaylar yalnız ölçülen değer değiştiğinde üretilir. Örnek: adım sayar, yakınlık ve kalp atış hızı sensörleri.
- **Tek seferlik (one-shot):** Bir olay algılandığında sensör kendini devre dışı bırakır ve HAL üzerinden tek bir olay gönderir. Bu sensörlere bazen tetik (trigger) sensörü denir.

Hoca bu ayrıntıların sonraki derslerde konuşulacağını, bu derste sensörlerden okuma yapabilecek noktaya kabaca gelindiğini söyledi.

## 13. Context Kavramı

Dersin sonunda bir öğrenci context'in tam olarak ne olduğunu sordu: bazı fonksiyonlara aktivite veriliyor, bazı yerlerde `getContext()` çağırmak gerekiyor.

**Soru:** Context nesnesi tam olarak nedir?
**Cevap:** İki temel noktada bulunulabilir: aktivite ve uygulamanın kendisi. Aktiviteye özel bir iş yapılacaksa, yani aktivitenin içinde kalınacaksa aktivitenin context'i kullanılır. Genel olarak ise uygulama context'inde kalmak ve yapılacak işleri Android işletim sistemine bu context'le iletmek doğru olandır. Context üzerinden işletim sistemine aktivitenin hangi yeteneklere sahip olduğu, neye izin verileceği, nerelere erişebileceği ve hangi aktivite için iş yapılması gerektiği bildirilir: "Ben şu uygulama için bir talepte bulunuyorum" ya da "şu aktivite için şu işlemin takip edilmesini bekliyorum". İşletim sistemi karar verirken hangi uygulamada ya da aktivitede olunduğunu bilmek zorunda olduğu için, sistemdeki ilgili sınıfların metotlarına uygulama ya da aktivite context'i verilmelidir.

Öğrenci bunu "bir nevi yazılımsal konumumuz" diye özetledi; hoca kabaca öyle denebileceğini söyledi. Hoca ekledi: bu bilgi olmazsa işletim sistemi, örneğin manifest'te tanımlanan bir intent filter'ın aktiviteye mi uygulamaya mı ait olduğunu, uygulamanın kaç intent filter'ı olduğunu, gelen talebin ne olduğunu, hangi context'ten geldiğini ve cevabın nereye döneceğini bilemez; bunların hepsi context üzerinden taşınır.

## Örnek Sorular

Aşağıdaki sorular, dersin ortasında birlikte cevaplanan ara sınav sorularıdır (ekrandan, 02:10:00 ve 02:15:00; diğerleri derste sözlü okundu).

**Soru 1** (ekrandan, 02:10:00): Akıllı telefonlar üzerinde güvenlik çözümü olarak kabul edilebilecek 5 madde yazınız.

> **Çözüm:** Ekrandaki doğru cevap: yüz tanıma, parmak izi tanıma, ekran şifresi, dahili bellekte (internal storage) dosyaların saklanması, her işlemin (process) ayrı sanal makine üzerinde çalıştırılması. Derste uygulama izinlerinin yönetimi ve ekran kilidi de geçerli seçenekler olarak sayıldı.

**Soru 2** (ekrandan, 02:10:00): Aşağıdaki cihazları mobil teknolojileri kullanma oranına göre fazladan aza doğru sıralayınız: 1. Masaüstü bilgisayar, 2. Sunucu bilgisayar, 3. Telefon, 4. Araba, 5. Televizyon, 6. Tablet.

> **Çözüm:** Ekrandaki cevap 3, 6, 5, 4, 1, 2; yani telefon, tablet, televizyon, araba, masaüstü bilgisayar, sunucu bilgisayar. Hoca tek bir doğru cevap olmadığını, farklı sıralamaların kabul edilebileceğini; ama sunucunun en sonda, telefon ve tabletin en başta olması gerektiğini söyledi.

**Soru 3** (derste sözlü, 02:09:12): Mobil web yaklaşımı ile geliştirilen bir uygulamanın güvenliği .......... güvenliğine bağlıdır.

> **Çözüm:** Kullanılan web tarayıcısının (browser) güvenliğine. Yalnız "web" yazmak yeterli değildir. "Android WebView" kısmen doğru sayıldı. "Arka plandaki web servisinin güvenliği" cevabı kabul edilmedi.

**Soru 4** (derste sözlü, 02:10:30): Mobil uygulamaların test süreçlerinde gerçek bir cihaz temin edilemediğinde Android için .......... , iOS için .......... kullanılır.

> **Çözüm:** Android için emülatör, iOS için simülatör.

**Soru 5** (derste sözlü, 02:10:54): Android işletim sisteminin kararlı en son sürümü hangisidir?

> **Çözüm:** Derste verilen cevap Android 11'dir (ders tarihindeki durum).

**Soru 6** (derste sözlü, 02:11:33): Android işletim sistemi temel olarak Android Application Package (APK) paket yapısını kullanır; ancak .......... sayesinde son yıllarda farklı cihazlar için sadeleşmiş paketler üretilebilmektedir.

> **Çözüm:** Android Application Bundle (AAB). <!-- BELİRSİZ: Sorudaki boşluğun hangi kelimede olduğu altyazıdan net değil; hoca cümleyi tamamlanmış haliyle okudu. -->

**Soru 7** (derste sözlü, 02:11:50): Android SDK yardımıyla toplam 6 farklı platform için uygulama geliştirilebilir. Bunlar nelerdir?

> **Çözüm:** Telefon ve tablet, akıllı saat (giyilebilir), akıllı televizyon, araba, Chrome OS ve IoT (Things). Bir öğrenci Android Studio'da 5 kategori gördüğünü söyleyince hoca developer.android.com'u açıp gösterdi: sitede saat, araba, televizyon, Chrome OS ve IoT ayrı listeleniyor; telefon ve tablet bunlara eklenince toplam 6 olur.

**Soru 8** (derste sözlü, 02:13:47): Android telefonu üzerinde bir uygulamayı test etmek için öncelikle .......... etkinleştirmek gerekir.

> **Çözüm:** Geliştirici modunu (developer mode).

**Soru 9** (ekrandan, 02:15:00): Android işletim sisteminde her işlem (process) kendi .......... çalışır. Bu sayede ilgili uygulamanın kodu diğer uygulamalardan izole bir şekilde çalışır.

> **Çözüm:** Sanal makinesinde.

**Soru 10** (ekrandan, 02:15:00): Android uygulaması geliştirmek için .......... adet temel bileşen kullanılabilir.

> **Çözüm:** 4: Activity, Service, Content Provider ve Broadcast Receiver.

**Soru 11** (ekrandan, 02:15:00): Aşağıdaki temel bileşenlerden hangisi Intent yardımı ile çağrılamaz? A: Service, B: Activity, C: Broadcast Receiver, D: Content Provider, E: Hiçbiri.

> **Çözüm:** D, Content Provider.

**Soru 12** (ekrandan, 02:15:00): Bir uygulamanın yeteneklerini tanımlamak için .......... anahtar sözcüğü (XML tag'i) kullanılır.

> **Çözüm:** `intent-filter`.

**Soru 13** (ekrandan, 02:15:00): Kaynak kimlik (Resource ID) bilgilerini saklamak için Android işletim sistemi .......... dosyasını üretir.

> **Çözüm:** `R.java`.

**Soru 14** (derste sözlü, 02:14:55): .......... metodu çağrıldığında aktivite görünür hale gelir.

> **Çözüm:** `onStart`. Bir öğrenci cümlenin anlamına itiraz etti: "aktivite görünür hale geldiğinde `onStart` çağrılır" demenin daha doğru olacağını, `startActivity`'yi de düşündüğünü söyledi. Hoca `startActivity`'nin bir aktiviteden diğerine geçişi başlattığını, görünür olmayla doğrudan ilişkili olmadığını belirtti; itirazın kaynağına göre ayrıca bakılabileceğini söyledi.

**Soru 15** (derste sözlü, 02:17:16): Bildirim geldiğinde o anda kullanılan uygulamaya ait aktivite aşağıdaki metotlardan hangisini çağırır?

> **Çözüm:** `onPause`. Bildirim gelir ve uygulama arka planda görünmeye devam eder; bu yüzden `onPause` çağrılır.

**Soru 16** (derste sözlü, 02:17:32): XML dosyasında tanımlanan yeni bir değişkenin isminin önünde .......... karakterleri yer almalıdır.

> **Çözüm:** `@+id/`.

**Soru 17** (derste sözlü, 02:17:42): Bir restoranda menüye her hafta değişik yemekler eklenmektedir. Bu restoranın mobil uygulamasında yemekleri listelemek için .......... yapısı kullanmak uygun olacaktır. Bu yapıyı gerçekleyebilmek ve veriyi aktarabilmek için programcının mutlaka yeni bir .......... yazması gerekecektir.

> **Çözüm:** RecyclerView; adapter.

**Soru 18** (derste sözlü, 02:18:02): Android işletim sisteminde alt seviye kodlama yapabilmek için temel geliştirme araçlarına ek olarak .......... yüklenmesi gerekir.

> **Çözüm:** Android NDK.

**Soru 19** (derste sözlü, 02:18:12): Bir anlık mesajlaşma uygulamasında bir arkadaşa rehberden bir kişinin telefon numarası gönderilmek istenirse ilgili Intent .......... metodu üzerinden aktarılmalıdır.

> **Çözüm:** `startActivityForResult`.

**Soru 20** (derste sözlü, 02:18:26): Aşağıdakilerden hangisi intent objesinin taşıdığı bir aksiyon olamaz? `ACTION_SET_ALARM`, `ACTION_IMAGE_CAPTURE`, `ACTION_PICK`, `ACTION_VIEW`, hiçbiri.

> **Çözüm:** Hiçbiri; dördü de geçerli intent aksiyonudur.

## Dersin Toparlaması

Bu derste Android'de verinin nerede ve nasıl saklanacağı bütün olarak ele alındı. Uygulamaya özel depolama (dahili ve harici; kalıcı ve önbellek dizinleri), paylaşılan depolama (`MediaStore`, Storage Access Framework, BlobStoreManager), tercihler ve veritabanı karşılaştırıldı. Dahili belleğin her zaman erişilebilir ve özel, harici belleğin ise çıkarılabilir, herkese açık ve birden fazla volume'dan oluşabilen bir alan olduğu vurgulandı. Dosya akışlarıyla okuma-yazma, `flush` ve `close`'un önemi, `try-catch`, yazmadan önce alan kontrolü ve harici bellek durum kontrolü kod üzerinden gösterildi. SharedPreferences'ın anahtar-değer yapısı, `getPreferences`/`getSharedPreferences` farkı ve `commit`/`apply` farkı işlendi. Intent ile uygulamalar arası metin ve resim gönderme ve alma, ardından nesneleri taşımak ve kaydetmek için Serializable ve Parcelable anlatıldı. İki Android Studio örneği (kullanıcıya özel ayarlar ekranı ve not defteri) bu yapıları bir arada gösterdi.

Son bölümde veriyi toplama tarafına, sensörlere geçildi. Donanımsal ve yazılımsal sensör ayrımı, yerçekimini içeren ve içermeyen ivme ölçerin masadaki ve serbest düşen telefonda ne göstereceği, sensör birimleri, `SensorManager` ile sensör listeleme, `onSensorChanged`/`onAccuracyChanged`, dinleyiciyi kaydetme ve kaydını silme ile raporlama modları tanıtıldı. Hoca sensörlerin ayrıntılarına (örnekleme sıklığı ve raporlama modlarının ayrıntıları) sonraki derslerde dönüleceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
