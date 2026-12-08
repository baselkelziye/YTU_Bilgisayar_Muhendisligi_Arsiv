# Ders 6 Genişletilmiş Notu: Intent'ler, Aktiviteler Arası Geçiş ve Sonuç Alma; Login ve Menü Kodlarının İncelenmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Intent bileşeni ve iki temel türü
- 2. Intent oluşturma, veri ve ek bilgi ekleme
- 3. Intent'i karşılayacak uygulamayı doğrulama ve uygulama seçici
- 4. Aktiviteden sonuç alma: startActivityForResult ve onActivityResult
- 5. Başka uygulamaların sizin aktivitenizi başlatması: intent-filter
- 6. Gelen intent'i karşılama ve sonuç döndürme
- 7. Login ekranı kodunun incelenmesi
- 8. Menü aktivitesi ve sign up ekranı alıştırması
- 9. Uygulama çalışması sırasında gelen sorular
- 10. Tek onClick ile olay yönetimi ve switch-case uyarısı
- 11. Galeriden dosya alıp e-posta ile gönderme örneği
- 12. MIME tipleri ve intent aksiyonları

## 1. Intent bileşeni ve iki temel türü

Önceki derslerde aktiviteler arası ve uygulamalar arası geçiş gerektiği söylenmişti: bir butona tıklandığında yeni bir ekrana geçmek ve bu sırada bilgi taşımak için bir bileşene ihtiyaç vardır. Bu bileşen **intent**'tir. Intent, bir aktiviteden başka bir aktiviteye geçiş sırasındaki bu görevi üstlenir.

Intent ile iki şey yapılabilir. Birincisi, gitmek istediğiniz aktiviteyi doğrudan belirtmek. İkincisi, yapmak istediğiniz işi belirtip sistemde bu işi yapabilecek aktiviteler varsa sistemin bunları size listelemesini sağlamak. Bu yüzden intent hem kendi uygulamanızın aktiviteleri arasında gezmenizi sağlar hem de bir işi, o işi yapabilen başka bir uygulamaya devretmenizi sağlar.

Temel ayrım iki intent türüdür (ileride başka türler de eklenecektir):

- **Explicit intent (açık intent):** İşi yapacak aktivitenin adı ya da ait olduğu paket adı doğrudan verilir. Bulunduğunuz aktiviteden hedef aktiviteye geçiş sağlanır ve hedef nettir.
- **Implicit intent (örtük intent):** Yapılmak istenen işin ne olduğu tanımlı iş tipleriyle (aksiyonlarla) belirtilir ve bu işi yapabilecek uygulamalar sistemden istenir.

Slayttaki şemada (ekrandan, 00:10:00) implicit intent'in örnekleri olarak harita/coğrafi konum gösterme, bir numarayı arama ve bir web sitesini açma; explicit intent'in örnekleri olarak aktivite başlatma, arka plan servisi başlatma ve broadcast receiver başlatma verilmiştir.

Örneğin uygulamanızda bir numara var ve "ara" butonuna bastınız. Arama işini sizin uygulamanız yapmaz; telefonda bu iş için ayrılmış bir uygulama yapar. Implicit intent ile bu isteğinizi işletim sistemine iletirsiniz, işletim sistemi bunu yapabilecek uygulamaları listeler, siz de aralarından seçersiniz. Bir web adresi gösterilecekse de yüklü tarayıcılar (Chrome, Safari, Firefox gibi) listelenir.

Sonuçta implicit intent sistem seviyesine kadar çıkar, explicit intent ise uygulama içinde kalır. Uygulama içinde kalmak performans açısından daha iyidir.

> **Hocanın vurgusu:** Doğrudan bir hedefiniz varsa hedefi mutlaka explicit intent ile göstermelisiniz ki sistem seviyesine çıkıp tekrar aşağı inmek gerekmesin.

> **Ders sonrası not:** Hoca bu noktada önce "doğrudan bir hedefiniz varsa implicit intent tanımlamalısınız" dedi, hemen ardından "explicit intent ile hedefi göstermelisiniz" diye düzeltti. Doğrusu ikincisidir: hedef belliyse explicit intent kullanılır.

### 1.1 Intent'in alanları

Explicit intent'te genelde hedefin **component name** alanının set edilmesi beklenir. Bu, paket adı üzerinden ya da doğrudan sınıf adı verilerek yapılır; böylece hangi sınıfı, hangi aktivite ekranını çağırdığınızı bildirmiş olursunuz. Implicit intent'te ise component name alanının doldurulması gerekmez, tam tersine boş bırakılması gerekir. Yalnızca hangi aksiyonun alınacağı intent'e eklenir.

## 2. Intent oluşturma, veri ve ek bilgi ekleme

### 2.1 Aksiyon ve veri

Bir numarayı aramak için yeni bir intent yaratılır ve constructor'ına ilgili aksiyon ile bu aksiyona ait veri verilir. Veri genelde **URI** (Uniform Resource Identifier) üzerinden, parse edilecek şekilde aktarılır; parse edilen bilgi intent'e belirli bir formatta geçer. Böylece farklı gösterimlerin karmaşıklık yaratması önlenir. Harita örneğinde bir adres bilgisi `ACTION_VIEW` aksiyonuyla, web sayfası örneğinde bir web adresi URI'si yine constructor ile intent'e verilir. Aynı şey constructor yerine `setAction`, `setData` gibi metotlarla da yapılabilir.

### 2.2 E-posta intent'i ve putExtra

Slayttaki e-posta örneği şöyledir (ekrandan, 00:15:00):

```java
Intent emailIntent = new Intent(Intent.ACTION_SEND);
// The intent does not have a URI, so declare the "text/plain" MIME type
emailIntent.setType(HTTP.PLAIN_TEXT_TYPE);
emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[] {"jon@example.com"}); // recipients
emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Email subject");
emailIntent.putExtra(Intent.EXTRA_TEXT, "Email message text");
emailIntent.putExtra(Intent.EXTRA_STREAM, Uri.parse("content://path/to/email/attachment"));
// You can also attach multiple items by passing an ArrayList of Uris
```

Burada aksiyon `ACTION_SEND`'dir; yani bilgi gönderebilen uygulamalarla ilgilendiğinizi söylersiniz. Bu uygulamalar bu yeteneklerini kendi Android manifestlerinde intent filter olarak bildirdikleri için işletim sistemi hangilerinin bu işi yapabileceğini bilir ve isteğiniz geldiğinde onları listeler. `setType` ile gönderilen bilginin tipi belirlenir.

E-postayı gönderecek uygulamanın ihtiyaç duyduğu bilgiler de ona aktarılmalıdır. Örneğin alıcı bilgisini vermezseniz uygulama açıldığında "to" alanı boş kalır; konu vermezseniz konu alanı boş kalır. Bu bilgiler **`putExtra`** metoduyla eklenir. Her aksiyon için tanımlanmış sabitler vardır (`EXTRA_EMAIL`, `EXTRA_SUBJECT`, `EXTRA_TEXT`, `EXTRA_STREAM`); bu sabit adlarına ilgili değerler verilir. Kısacası bilgiyi taşımak için intent'e, intent'in içine bilgi yerleştirmek için `putExtra`'ya ihtiyaç vardır.

> **Hocanın vurgusu:** Intent'in çok fazla ayrıntısı var ve ihtiyaç duydukça öğrenilecek. Önemli olan intent bileşenini kullanabilmek; içindeki `setComponent`, `setType`, `putExtra`, `setData`, `setAction` gibi metotların varlığını ve ne iş yaptığını bilmek yeterli.

### 2.3 Takvime etkinlik ekleme

Aynı slayttaki ikinci örnek, uygulamadaki bir işi takvime eklemektir (ekrandan, 00:15:00):

```java
Intent calendarIntent = new Intent(Intent.ACTION_INSERT, Events.CONTENT_URI);
Calendar beginTime = Calendar.getInstance();
beginTime.set(2012, 0, 19, 7, 30);
Calendar endTime = Calendar.getInstance();
endTime.set(2012, 0, 19, 10, 30);
calendarIntent.putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, beginTime.getTimeInMillis());
calendarIntent.putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endTime.getTimeInMillis());
calendarIntent.putExtra(Events.TITLE, "Ninja class");
calendarIntent.putExtra(Events.EVENT_LOCATION, "Secret dojo");
```

Intent'in "insert" yeteneği olması gerektiği söylenir. Sistemde birden fazla takvim uygulaması olabilir; hangisini kullanıyorsanız onu seçerek eklersiniz. `Calendar` tipinde nesneler yaratılıp özellikleri set edilir ve takvime eklenecek bilgiler yine `putExtra` ile intent'e konur. Intent daha sonra `startActivity` ile karşıdaki aktiviteye gönderilir.

> **Ek bilgi (derste anlatılmadı):** Java'nın `Calendar` sınıfında aylar 0'dan başlar; bu yüzden `set(2012, 0, 19, 7, 30)` 19 Ocak 2012, saat 07:30'u gösterir.

### 2.4 Soru-cevap: birden fazla öğe göndermek ve URI

**Soru:** Slaytta birden fazla öğe (multiple items) aktarılabildiği söyleniyor; bu nasıl oluyor?

**Cevap:** Birden fazla öğeden kastedilen, örneğin tek bir kişi adı yerine birden fazla kişinin adını karşı tarafa aktarmaktır. Bunun için `ArrayList` yapısı kullanılır: tek bir URI yerine URI'lerden oluşan bir `ArrayList` oluşturulup gönderilir. JSON nesnelerinde tek bir değer göndermek ile dizi göndermek arasındaki fark gibidir.

**Soru:** `Uri.parse("content://...")` gibi ifadeler tam olarak ne yapıyor?

**Cevap:** Web adreslerinde nasıl her sayfayı tek olarak temsil eden bir URL varsa, burada da her bilgi (telefon, e-posta, dosya) için bir Uniform Resource Identifier tanımlanır. Böylece bilginin tekliği sağlanır ve bilgi belli bir formatta karşı tarafa taşınır.

## 3. Intent'i karşılayacak uygulamayı doğrulama ve uygulama seçici

### 3.1 Karşılayan uygulama var mı?

Bir intent'in mutlaka bir karşılayanı olmalıdır. Arama yapmak ya da harita göstermek istediğinizde bunu yapacak bir uygulama yoksa (yerleşik uygulamalar çok olduğu için bugün düşük bir ihtimal) uygulamanız hata verir. Bunun kontrolü package manager üzerinden yapılır: oluşturduğunuz intent'e cevap verebilecek aktiviteler sorgulanır (`queryIntentActivities`) ve dönen listenin boyutu sıfırdan büyük değilse uygun uygulama yok demektir. Bu durumda kullanıcı bilgilendirilmelidir.

> **Hocanın vurgusu:** Bu kontrolü yapmak önemli; yapmazsanız hata mesajıyla karşılaşırsınız.

Kontrolden sonra intent `startActivity` ile gönderilir ve çağrılan aktivite başlatılır. Harita örneğinde değer sıfırdan büyükse `startActivity(mapIntent)` çağrılır. Bu bir implicit intent olduğu için karşınıza seçenekler çıkar; slayttaki örnekte Chrome ve Firefox listelenmiştir.

### 3.2 Varsayılan seçim ve chooser

Hiçbir şey yapmazsanız işletim sisteminin varsayılan "Just once / Always" seçimi çıkar. "Just once" seçilirse her seferinde bu ekran yeniden gelir. "Always" seçilirse kullanıcı sonraki seferlerde de seçtiği uygulamayla (ör. hep Chrome) karşılaşır. Her seferinde seçim ekranı çıksın istiyorsanız bir **chooser** oluşturmanız gerekir; chooser istediğiniz gibi tasarlanabilir. Slayttaki kod (ekrandan, 00:25:00):

```java
Intent intent = new Intent(Intent.ACTION_SEND);
...
// Always use string resources for UI text.
// This says something like "Share this photo with"
String title = getResources().getString(R.string.chooser_title);
// Create intent to show chooser
Intent chooser = Intent.createChooser(intent, title);

// Verify the intent will resolve to at least one activity
if (intent.resolveActivity(getPackageManager()) != null) {
    startActivity(chooser);
}
```

Slayttaki açıklamaya göre chooser kullanıcıyı her seferinde uygulama seçmeye zorlar; kullanıcı bu aksiyon için varsayılan uygulama seçemez.

### 3.3 Soru-cevap: belirli bir uygulamaya yönlendirmek ve listeyi filtrelemek

**Soru:** Telefonda birden fazla web görüntüleyici olabilir. Geliştirici olarak, örneğin bir sayfa bir tarayıcıda hata verdiği için, kullanıcıyı özellikle belirli bir tarayıcıya yönlendirebilir miyiz?

**Cevap:** Hocanın bildiği kadarıyla implicit intent sistem seviyesinde işlendiği ve bunu işletim sistemi yönettiği için, o uygulamaya doğrudan gidecek bir explicit intent imkânınız yoksa doğrudan oraya yönlendirme şansınız yok. Ancak kendi yazdığınız başka bir uygulamanın paket ve aktivite adını biliyorsanız, sistem seviyesine çıkmadan explicit intent ile oraya gidebilirsiniz.

**Soru:** Kendi chooser'ımızı oluşturabiliyorsak listedeki öğeleri filtreleyebilir miyiz; örneğin bir tarayıcıyı göstermemek gibi?

**Cevap:** Hoca, package manager bu intent'e cevap vermeye aday olan ve manifestine intent filter koymuş bütün uygulamaları listelediği için bildiği kadarıyla bunu filtreleme şansı olmadığını, bunun işletim sistemince yapılması gerekeceğini söyledi; yeni sürümlerde bir değişiklik olup olmadığına tekrar bakacağını ekledi.

> **Ders sonrası not:** Hoca iki soruda da "bildiği kadarıyla" böyle bir imkân olmadığını söyledi. Android'de implicit bir intent'e `setPackage(...)` ile paket adı verilerek intent büyük olasılıkla yalnız o paketteki uygulamaya yönlendirilebilir. Ayrıca Android 7.0 (API 24) ve sonrasında `Intent.createChooser` ile oluşturulan seçiciye `Intent.EXTRA_EXCLUDE_COMPONENTS` verilerek bazı bileşenler büyük olasılıkla listeden çıkarılabilir.

## 4. Aktiviteden sonuç alma: startActivityForResult ve onActivityResult

### 4.1 İki yol

Çağrılan aktiviteye gitmenin iki yolu vardır. Birincisi oraya gidip bir bilgi alarak geri dönmek, ikincisi oraya gidip orada kalmak ya da geri bilgi döndürmemek. Aktiviteden bir bilgi alınması gerekiyorsa aktivite **`startActivityForResult`** ile başlatılır. Oraya yalnız bilgi gönderiliyor ve geri bilgi beklenmiyorsa **`startActivity`** yeterlidir.

Hoca, AndroidX ile birlikte `startActivityForResult` metoduna alternatif olarak önerilen yeni bir API geldiğini belirtti (aktiviteler için AndroidX Activity 1.2.0-alpha02, fragment'lar için 1.3.0 sürümüyle). Eski API'lerde `startActivityForResult` desteklenir, yenilerde de desteklenir; ama `startActivityForResult` ve `onActivityResult` API'lerinin yerini, işi daha düzenli organize eden yeni API'ler almıştır.

> **Ek bilgi (derste anlatılmadı):** Bu yeni yapı "Activity Result API" olarak bilinir; `registerForActivityResult(...)` ile bir sözleşme (contract) ve geri çağırma kaydedilir, dönen `ActivityResultLauncher` nesnesinin `launch(...)` metodu ile diğer aktivite başlatılır. Sonuç, ayrı bir `onActivityResult` metodu yerine kayıt sırasında verilen geri çağırmaya gelir.

### 4.2 Rehberden kişi seçme örneği

Senaryo şudur: kendi uygulamanızdan rehbere gidip bir kişinin bilgisini almak istiyorsunuz; örneğin bir sosyal medya uygulamasında rehberdeki bir kişinin bilgisini bir arkadaşınıza göndermek ya da bir SMS'i uygulamanız içinden iletmek. Bu durumlarda (resim, kişi, SMS gibi herhangi bir içerik alınacaksa) `startActivityForResult` başlatılır. Bu örnekte aksiyon, öncekilerden farklı olarak `ACTION_PICK`'tir. Slayttaki kod (ekrandan, 00:30:00):

```java
static final int PICK_CONTACT_REQUEST = 1;  // The request code
...
private void pickContact() {
    Intent pickContactIntent = new Intent(Intent.ACTION_PICK, Uri.parse("content://contacts"));
    pickContactIntent.setType(Phone.CONTENT_TYPE); // Show user only contacts w/ phone numbers
    startActivityForResult(pickContactIntent, PICK_CONTACT_REQUEST);
}
```

Böyle bir istekle başlattığınızda çağrıyı yaptığınız aktiviteye mutlaka geri döneceğiniz anlaşılır. O halde bu aktivitede mutlaka **`onActivityResult`** metodu bulunmalıdır; geri döndüğünüzde aktiviteniz yeniden create ve start olduğunda bu metodun çalışması gerekir ki size döndürülen bilgiyi alabilesiniz. Metoda istek kodu (request code), sonuç kodu (result code) ve diğer aktiviteden dönen bir intent gelir.

### 4.3 Request code ile result code farkı

Hoca, slayttaki bilgilere bakarak iki kod arasındaki farkı sordu. Bir öğrenci, request kodun isteğe verilen kod numarası, result kodun ise istekten gelen cevabın kodu olduğunu söyledi; hoca cevabı onaylayıp şöyle açtı:

- **Request code:** Karşı taraftan birden fazla istekte bulunulabilir. Bu istekleri birbirinden ayırt etmek için request code kullanılır; birden fazla kod varsa hangisinin geri döndüğü ya da ikisi birden döndüyse sırayla işlenmesi bu kodla kontrol edilir.
- **Result code:** Yapılan isteğin karşı tarafta gerçekleştirilip gerçekleştirilmediğini söyler. `RESULT_OK`, `RESULT_CANCELED` gibi tanımlı karşılıkları vardır. `RESULT_OK` ise iş yapılır; iptal edildiyse kullanıcı bilgilendirilir (örneğin hiç SMS bulunamadı, kayıtlı numara yok, istenen türde resim seçilemedi gibi).

Rehber örneğinde sonuç `RESULT_OK` ise kişi isteğinin karşılığında dönen numara bir **cursor** üzerinden alınır. Daha önce content provider ve content resolver kullanılırken cursor kullanıldığı söylenmişti. Slayttaki kodun devamı (ekrandan, 00:35:00):

```java
Cursor cursor = getContentResolver()
        .query(contactUri, projection, null, null, null);
cursor.moveToFirst();

// Retrieve the phone number from the NUMBER column
int column = cursor.getColumnIndex(Phone.NUMBER);
String number = cursor.getString(column);

// Do something with the phone number...
```

Slayttaki yorumda `query()` metodunun uygulamanın UI thread'ini bloklamamak için ayrı bir thread'de çağrılması gerektiği, örneğin basit tutulduğu için bunun yapılmadığı yazmaktadır.

## 5. Başka uygulamaların sizin aktivitenizi başlatması: intent-filter

Şimdiye kadar başka uygulamaların yeteneklerini kullandık: haritalar, sürücü (drive), galeri vb. Ama sizin uygulamanızın da bu yetenekleri olabilir; örneğin bir e-posta istemcisi yazdıysanız uygulamanız e-posta gönderebilir. Bu yeteneğin diğer uygulamalarca bilinmesi ve bir chooser ya da listeleme yapıldığında görünmesi için ilgili aktivitenin yeteneği manifestte **intent filter** olarak aktivitenin içine yazılmalıdır. Böylece işletim sistemine "bu uygulamada şöyle bir aktivitem var; ben de e-posta gönderebilirim, resim görüntüleyebilirim, harita bilgisi gösterebilirim, girilen web adresini gösterebilirim" demiş olursunuz. Anlık mesaj gönderen sosyal medya uygulamaları gibi bir uygulama yazdıysanız bu yeteneği mutlaka tanımlamalısınız. Slayttaki örnek (ekrandan, 00:35:00):

```xml
<activity android:name="ShareActivity">
    <intent-filter>
        <action android:name="android.intent.action.SEND"/>
        <category android:name="android.intent.category.DEFAULT"/>
        <data android:mimeType="text/plain"/>
        <data android:mimeType="image/*"/>
    </intent-filter>
</activity>
```

Bu filtre şunu söyler: "Ben gönderme (SEND) yapabilirim; metin de gönderebilirim, resim de." İkinci `data` satırı yazılmasaydı yalnız metin gönderebileceğiniz bildirilmiş olurdu; resim gönderilmesi istendiğinde uygulamanız listede yer almazdı.

**Soru:** Uygulamamıza web bağlantısı açabilme yeteneği ekledik diyelim. Bazı uygulamalar yalnız kendi sitelerine ait bağlantılara tıklanınca açılıyor, başka bağlantıları açmıyor. Bu nasıl yapılır?

**Cevap:** Hoca bunun action düzeyinde yapıldığını düşünmediğini, intent filter'da data düzeyinde kısıtlama yapılabileceğini söyledi: action bazında değil, kullanılacak data ve kategori bazında filtreleme yapılabilir. Belirli bir web adresinin intent filter içine nasıl yerleştirildiğini bilmediğini, ama bununla ilgili mutlaka bir ayar yapılabileceğini ekledi.

> **Ek bilgi (derste anlatılmadı):** Belirli bir siteye ait bağlantıları açmak için `intent-filter` içinde `ACTION_VIEW`, `DEFAULT` ve `BROWSABLE` kategorileri ile `<data android:scheme="https" android:host="..."/>` gibi şema ve alan adı kısıtı yazılır. Bu yapıya "deep link", alan adı doğrulamasıyla yapılanına "Android App Links" denir.

## 6. Gelen intent'i karşılama ve sonuç döndürme

Bir intent oluşturulup karşı tarafa gönderildikten sonra karşı tarafın da bu intent'i alabilmesi gerekir. Örneğin bir butona bastınız ve kendi aktivitenize explicit intent ile bir şey gönderdiniz. Bunu almanın yolu, `setContentView`'dan hemen sonra `getIntent()` ile gelen intent'i ve içindeki veriyi alan bir kod yazmaktır. Sonra verinin içeriğine bakılır (resim mi, metin mi) ve buna göre hangi aksiyonun alınacağı kodlanır. Slayttaki kod (ekrandan, 00:40:00):

```java
@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    setContentView(R.layout.main);

    // Get the intent that started this activity
    Intent intent = getIntent();
    Uri data = intent.getData();

    // Figure out what to do based on the intent type
    if (intent.getType().indexOf("image/") != -1) {
        // Handle intents with image data ...
    } else if (intent.getType().equals("text/plain")) {
        // Handle intents with text ...
    }
}
```

> **Hocanın vurgusu:** Bu karşılama kodunu yazmazsanız size bir intent geldiğinde hiçbir aksiyon oluşmaz; aktiviteniz yalnızca o anda kodladığınız işi yapar ve gelen intent yok sayılır (discard edilir). Buna dikkat etmek gerekir.

Aynı slaytın sağ tarafında sonuç döndürme kodu vardır (ekrandan, 00:40:00):

```java
// Create intent to deliver some kind of result data
Intent result = new Intent("com.example.RESULT_ACTION", Uri.parse("content://result_uri"));
setResult(Activity.RESULT_OK, result);
finish();
```

Bir sonuç intent'i oluşturulur, içine bir URI konur, `setResult` ile `RESULT_OK` ve bu intent verilir ve aktivite bitirilerek intent geri gönderilir. Slayttaki nota göre aktivitenin `startActivity` ile mi `startActivityForResult` ile mi başlatıldığını kontrol etmeye gerek yoktur: sonuç beklenebilecekse `setResult` çağrılır; çağıran `startActivityForResult` kullandıysa sistem sonucu ona iletir, aksi halde sonuç yok sayılır.

### 6.1 Bölümün özeti ve explicit intent'e tekrar bakış

Buraya kadar implicit ve explicit intent konuşuldu; sonuç dönmesi gerekiyorsa `startActivityForResult`, gerekmiyorsa `startActivity` çağrılarak intent'in aktarılması gerektiği, aksiyon örnekleri, intent'lerin karşılanması gerektiği ve değer döndürülüyorsa `onActivityResult`'ın tanımlanması gerektiği anlatıldı.

**Soru:** Implicit intent'i anladım ama explicit intent havada kaldı; tekrar anlatır mısınız?

**Cevap:** Login ekranından giriş yaptıktan sonra ilk gelecek ekrana (ör. menü ekranı) geçmek istiyorsunuz. Giriş başarılıysa intent ile `startActivity` çağırıp o ekrana ulaşırsınız ve intent'e o aktivitenin sınıf adını yazarsınız. Yani doğrudan erişeceğiniz aktivitenin adını söylersiniz; uygulama içinde ekranlar arası geçiş bu şekilde yapılır. Explicit, doğrudan bildirmek demektir. Implicit intent'te ise gidilecek belli bir aktivite yoktur, yapılacak bir aksiyon vardır: "benim aksiyonum bu; işletim sisteminde bunu yapabilecek biri var mı?" Büyük uygulamalarda uygulama içinde de implicit intent tanımlandığı olur, ama sık rastlanan bir durum değildir.

## 7. Login ekranı kodunun incelenmesi

Aradan sonra hoca, önceki derste istenen login ekranının bir örnek çözümünü Android Studio'da gösterdi.

### 7.1 onCreate, veri modeli ve findViewById

`MainActivity` `AppCompatActivity`'den türetildikten sonra `onCreate` metodu mutlaka yazılır; ona bir `Bundle` nesnesi gelir (bunlar varsayılan olarak gelir). `setContentView` ile koda "kıyafet giydirilir", yani layout belirtilir ve aktivitenin ekran görüntüsü oluşur. Ardından `defineVariables()` ve `defineListeners()` metotları çağrılır (ekrandan, 01:00:00).

`defineVariables` içinde önce yaratılan veri modelinden kişilerin bilgileri çekilir. Veri şimdilik kalıcı olarak saklanmadığı için geçici olarak tutulur: `Person.getPersonsList()` bir `ArrayList` döndürür ve bu listeye tek tek kişiler eklenir; her kişi için kullanıcı adı, parola ve bir resim. Bu veri modelinin yazılması gerekir. Sonra layout'taki bileşenler koddaki değişkenlerle `findViewById` ile ilişkilendirilir; iki adın aynı olması zorunlu değildir ama genelde aynı kullanılır. Bu örnekte iki `EditText`, bir `Button` ve bir `TextView` olmak üzere dört arayüz bileşeni bağlanır (ekrandan, 01:00:00):

```java
public void defineVariables(){
    attempt=0;
    persons = Person.getPersonsList();
    username = (EditText) findViewById(R.id.username);
    password = (EditText) findViewById(R.id.password);
    buton_sign = (Button) findViewById(R.id.buton_sign);
    textMessage = (TextView) findViewById(R.id.textMessage);
}
```

Tasarım tarafında bir ana ekran, iki `EditText` ve bir `Button` vardır; linear layout'lar ve bir `CardView` yapısıyla oluşturulmuştur.

### 7.2 Listener ve onClick

Listener'lar oluşabilecek aksiyonları dinler: tıklama, kaydırma (swipe), seçme gibi. Her arayüz bileşeninin farklı aksiyonları vardır. Butonun tıklanmasında ne yapılacağı `setOnClickListener` ile tanımlanır; bu kısım bir daha kullanılmayacağı için anonim bir sınıf olarak yazılmıştır.

Hoca kodun ne yaptığını sınıfa sordu. Bir öğrenci şöyle açıkladı: `checkPerson` ile girilen veriler kontrol ediliyor; uygun kullanıcı varsa (true dönerse) intent ile diğer aktiviteye geçiliyor; yanlışsa uyarı oluşturulup deneme sayısı artırılıyor ve deneme sayısı 3 ya da daha büyükse uyarı mesajı gösteriliyor. Kodun tamamı (ekrandan, 01:05:00 ve 01:15:00):

```java
private boolean checkPerson(){
    for(Person aPerson : persons){
        if( username.getText().toString().equals(aPerson.getUserName())
                && password.getText().toString().equals((aPerson.getPassword())))
            return true;
    }
    return false;
}

public void defineListeners(){
    buton_sign.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent;
            if(checkPerson()) {
                intent = new Intent(v.getContext(), MenuActivity.class);
                intent.putExtra("userId", username.getText().toString());
                cleanTextBoxes();
                startActivity(intent);
            }
            else {
                cleanTextBoxes();
                attempt +=1;
                textMessage.setText("Kullanıcı Adı/Parola Hatalı");
                if(attempt >= 3){
                    Toast.makeText(MainActivity.this, "3 defa hatalı giriş yapıldı uygulama sonland...",
                            Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        }
    });
}
```

<!-- BELİRSİZ: Toast metninin sonu ekranda kesik görünüyor; altyazıya göre "Uygulama sonlandırılıyor" anlamında. -->

Hoca adım adım şunları ekledi. `checkPerson` listedeki bütün elemanların kullanıcı adı ve parolasını tek tek kontrol eder; herhangi birinde eşleşme olursa `true`, hiçbirinde olmazsa `false` döner. `true` dönerse giriş başarılıdır ve intent nesnesi oluşturulur. Constructor'a o anki context verilir; bulunulan aktivite ve fragment birer context'tir. Bu bir **explicit intent** kullanımıdır: sonraki aktivitenin adı yazılır, yazım kuralına göre `.class` eklenir; bu "intent'im buraya gidecek" demektir. `putExtra` ile kullanıcı adı (`userId`) eklenir; böylece yeni ekranda "Hoş geldiniz X" denebilir. Ardından metin kutuları temizlenir (zorunlu değil) ve `startActivity` çağrılır. Başarısız girişte kutular temizlenir, deneme sayısı artırılır, hata mesajı `setText` ile gösterilir; üç hatalı girişte kısa süreli bir Toast gösterilir ve `finish()` ile aktivite yok edilir. Ödevde istenen ise bu durumda login butonunun devre dışı bırakılmasıydı.

Hoca, her yıl yaptığı ankette öğrencilerin bu kısımların hızlı geçildiğini belirttiğini, bu yüzden kod üzerinde daha fazla durduğunu söyledi.

### 7.3 Soru-cevaplar

**Soru:** `startActivity` çalıştığında bulunduğumuz aktivite doğrudan yok mu edilir (destroy)?

**Cevap:** Hayır, yok edilmez; durdurulmuş (stop) duruma geçer.

**Soru:** Kişi listesini statik olarak diğer yerlere veriyoruz. Statik kullanımın güvenli olmadığını okudum; listeyi başka bir yolla, örneğin `putExtra` ile intent içinde göndermek mümkün mü?

**Cevap:** Buradaki örnek tamamen başlangıç amaçlıdır. Bilgiler dosyaya yazılıp okunabilir; `Serializable` biçimde ya da ondan daha verimli olan `Parcelable` ile yazılabilir ve bunlara şimdiden başlanabilir. Amaç, bilgileri geçici olarak saklayan bir yapı kurup yapılan işi göstermektir. Önceki soruda konuşulduğu gibi birden fazla öğe URI `ArrayList`'i ile taşınabilir; aynı mantıkla böyle bir şey yapılabilir. Ama ileride veriler bellekte değil ikincil bellekte, veritabanında ya da shared preferences'ta saklanacaktır.

**Soru:** Ben arayüzde linear layout yerine constraint layout kullandım. Bu tür farklılıklar ilerleyen aşamalarda sorun çıkarır mı?

**Cevap:** Hayır. Gösterilen kodlar bazen farklı öğrencilerin, bazen hocanın kendi kodlarıdır ve hiçbiri tasarım açısından zorunluluk değildir; örneğin burada işler `onCreate` içine açık açık yazılmak yerine metotlara bölünmüştür. Önemli olan istenen davranışları gerçekleyebilmektir (örneğin aktiviteyi sonlandırmak yerine login butonunu devre dışı bırakmak). Görsel olarak image button, normal buton ya da kendi tasarladığınız buton kullanılabilir.

### 7.4 setOnClickListener yerine android:onClick

Hoca, `setOnClickListener` yerine ne kullanılabileceğini sordu. Bir öğrenci doğrudan butona eklenebileceğini söyledi. Hoca bunu layout XML'inde gösterdi: butonun tanımına `android:onClick` yazılıp çağrılacak metodun adı verilirse Java tarafında `setOnClickListener` kodunu yazmaya gerek kalmaz; tıklamada yapılacak iş doğrudan layout üzerinden belirtilmiş olur.

**Soru:** Bu iki yöntemden hangisi tasarım açısından daha uygundur?

**Cevap:** İkisi de kullanılır. Layout tarafına koymak biraz daha az kod karmaşıklığı yaratır. Ama MVC ya da MVVM gibi mimari modeller düşünüldüğünde kod içinde `setOnClickListener` kullanmak daha iyi olabilir.

### 7.5 Login butonunu devre dışı bırakmak

Hoca, login butonunun nasıl devre dışı bırakılacağını sordu. Öğrencilerden iki cevap geldi:

- `setVisibility` ile görünürlüğü değiştirmek (`View.VISIBLE` / `View.INVISIBLE` sabitleri).
- `setEnabled(false)` ile butonu pasifleştirmek.

Hoca ikinci bir alternatif olarak butonu tıklanabilir/tıklanamaz (`setClickable`) yapma seçeneğini de gösterdi ve bunun daha çok kullanılan yapı olduğunu söyledi.

### 7.6 Toast ve context

Toast mesajı kullanıcıya kısa süreli bir bilgilendirme yapmak içindir. `makeText` ile mesaj yaratılır: hangi context'te olduğu, mesajın ne olduğu ve ne kadar süre görüneceği belirtilir. Görüntülenmesi için mutlaka `show()` çağrılmalıdır.

**Soru:** Intent'te `v.getContext()`, Toast'ta `MainActivity.this` kullanıldı. Bir farkı var mı?

**Cevap:** Toast'ın etkili olacağı context `MainActivity`'dir; Toast kodu `onClick`'in içinde olsa da context olarak dıştaki aktivite verilir. `v.getContext()` ise içeride yaratılan (anonim) sınıfın içindeki view üzerinden alınır. Hoca, `getApplicationContext` yazılırsa `MainActivity` ile ilişki kurulmayacağı için hata alınacağını, bu yüzden doğrudan `MainActivity.this` yazdığını söyledi.

> **Ders sonrası not:** Hoca `getApplicationContext()` ile hata alınacağını söyledi. Anonim iç sınıf içinden `getApplicationContext()` çağrısı dıştaki aktivitenin metodu olarak çalışır ve Toast uygulama context'i ile de gösterilebilir; yani bu kullanım büyük olasılıkla hata vermez. Anonim sınıf içinde yalnız `this` yazmak ise listener nesnesini gösterdiği için hata verir; bu yüzden `MainActivity.this` yazılır.

## 8. Menü aktivitesi ve sign up ekranı alıştırması

### 8.1 Menü aktivitesi

Giriş yapıldıktan sonra bir menü ekranı gelir; ekranda kullanıcı listesi, e-posta gönderme, not ekleme, sensör listesi gibi önceki yıllarda yapılmış aksiyonlar bulunur. `MenuActivity`'de yine layout ile ilişki kurulur, ImageButton'lar ve geçerli kullanıcı adını tutan bir `String` tanımlanır. `getIntent().getStringExtra("userId")` ile login ekranından gelen kullanıcı adı alınır ve bir "Hoşgeldin" Toast'u gösterilir; burada `this`, bulunulan context'i ifade eder (ekrandan, 01:20:00).

```java
public class MenuActivity extends AppCompatActivity implements View.OnClickListener{
    private ImageButton sensors,users,notes,settings,logout,email,location,download;
    private String currentUserName;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        currentUserName = getIntent().getStringExtra("userId");
        defineVariables();
        defineListeners();
        Toast.makeText(this, "Hosgeldin " + currentUserName , Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onClick(View v) {
        Intent intent;
        switch (v.getId()) {
            case R.id.users:
                intent = new Intent(v.getContext(),RecylerViewActivity.class);
                intent.putExtra("userId",currentUserName);
                startActivity(intent);
                break;

            case R.id.sensors:
                intent = new Intent(v.getContext(),SensorsActivity.class);
                startActivity(intent);
                break;

            case R.id.notes:
                intent = new Intent(v.getContext(),NotepadActivity.class);
                intent.putExtra("userId",currentUserName);
                startActivity(intent);
                break;
            case R.id.settings:
                intent = new Intent(v.getContext(), UserSettingsActivity.class);
                intent.putExtra("userId",currentUserName);
                startActivity(intent);
                break;
            case R.id.email:
                intent = new Intent(v.getContext(),MailActivity.class);
                startActivity(intent);
                break;
            ...
        }
    }
}
```

(Kod ekrandan, 01:20:00 ve 01:25:00; devamı ekranda görünmüyor.)

Her butonun `setOnClickListener`'ı tanımlanmış ve dinleme moduna alınmıştır. Hangi view'a tıklandıysa ilgili explicit intent ile ilgili aktiviteye yönlendirilir: kullanıcı listesine tıklanırsa `RecylerViewActivity`, sensörlere tıklanırsa `SensorsActivity`, notlara tıklanırsa `NotepadActivity` çağrılır. Kullanıcıyla ilgili bir iş yapılacaksa intent'e o anki kullanıcı adı eklenir, değilse eklenmez. Böylece menü sayfasından yeni aktivitelere geçiş sağlanır.

Hoca bu menü tasarımının çok güzel olmadığını, daha minimalist yapılabileceğini, örneğin küçük bir ikonun yanına işin adının yazılabileceğini belirtti.

### 8.2 Sign up ekranı alıştırması

Derste kodlama alıştırması olarak bir sign up (kayıt) ekranı istendi. Ana ekranda sign in seçilirse giriş işlemi başlar, sign up seçilirse kullanıcı kayıt ekranına gider ve kendi bilgilerini sisteme girer. Ekranda şu alanlar olacaktır:

- Name (ad)
- Surname (soyad)
- Email (kullanıcı adı olarak kullanılacak)
- Phone number (telefon numarası)
- Birthday (doğum tarihi)
- Password ve re-enter password (parola ve parola tekrarı)
- İşlemi başlatan bir sign up butonu

Buna göre tasarlanan `Person` sınıfına ad, soyad, e-posta, telefon, doğum tarihi ve parola alanları eklenmeli, getter ve setter'ları tanımlanmalıdır.

Hoca, bu ekranda arayüz bileşenleri oluşturulurken neye dikkat edileceğini sordu. Öğrencilerin ve hocanın cevapları:

- Alanın tipine uygun bileşen seçilmeli: doğum tarihi için bir tarih seçici (date picker); e-posta için e-posta tipinde, telefon için telefon tipinde bir `EditText`.
- Sign up'a basıldığında girilen iki parola aynı mı diye kontrol edilmeli.
- Kullanıcının daha önce kaydı olup olmadığı kontrol edilmeli.
- Değerlerin girilip girilmediği kontrol edilmeli; bazı alanlar zorunlu, bazıları isteğe bağlı yapılabilir.
- Parola bir hash fonksiyonundan geçirilerek saklanmalı.

Veri şimdilik veri modelinde saklanır; ileride dosyaya yazılacaktır. Bunun için `Serializable` arayüzünün, mümkünse `Parcelable`'ın uygulanması beklenir; böylece veri nesne biçiminde dosyada saklanabilir.

**Soru:** Verileri doğrudan bir veritabanında tutmaya başladım; sorun olur mu?

**Cevap:** Sakıncası yok.

**Soru:** Veriler Firebase gibi çevrimiçi bir yerde saklanabilir mi?

**Cevap:** İlk etapta ya yerelde dosyada ya da yerel veritabanında saklanmalı. İleride yerelde tutulan bilgilerin Firebase'e gönderilmesi istenebilir. Bir öğrenci girişleri Firebase'e yazdığını söyleyince hoca Firebase tarafını silmek zorunda olmadığını, ama verilerin yerelde de saklanması gerektiğini söyledi.

**Soru:** Menüdeki farklı yerlere gidiş için gösterilen `onClick` yapısının daha optimize bir hali var mı?

**Cevap:** Başlangıç için bu yapı kullanılıyor. Menünün ileride RecyclerView yapısında olması farklı bir tasarıma götürebilir; şu an basit bir yaklaşım tercih ediliyor.

Ardından gelecek aşama tarif edildi: sign in'den sonra açılacak ekranda "soru ekle", "soruları listele" gibi aksiyonlar olacak. Soru ekleme ekranında soru metni, şıklar ve doğru cevap girilecek, "ekle" butonuyla soru kaydedilecek; bir sınav hazırlama ekranı gibi.

## 9. Uygulama çalışması sırasında gelen sorular

Öğrenciler kodlarken birkaç soru geldi.

### 9.1 Uygulamaya özgü tema

**Soru:** Uygulamayı hem telefonda hem emülatörde deniyorum. Telefon koyu temada olduğu için uygulama istemediğim renklere dönüşüyor. Uygulama içinde açık tema kullanmak istiyorum; bunu nereden yönetebilirim?

**Cevap:** Uygulamanın üst menü çubuğu gibi ana renkleri `colorPrimary`, `colorPrimaryDark` gibi değerlerle bir XML dosyasında tanımlıdır ve oradan değiştirilebilir. Temanın kendisi için ise manifestte `application` etiketine `android:theme` yazılır: `@style/Theme.AppCompat` biçiminde bir ifade koyu temayı, sonuna `.Light` eklenmiş hali (`@style/Theme.AppCompat.Light`) açık temayı seçer. Bu ayar tüm uygulama için `application` etiketinde ya da tek bir aktivite için `activity` etiketinde yapılabilir.

### 9.2 Parolayı hash'lemek yerine ROT13

**Soru:** Hash için çok farklı algoritmalar var; hash yerine ROT13 gibi bir şey kullanabilir miyiz? (Öğrenci "her harfi 13 kaydıran" yöntemi kastediyor.)

**Cevap:** Hoca, hash'lemenin parolayı tek yönlü (one-way) saklamak olduğunu teyit etti ve hash fonksiyonu kullanmanın güzel bir örnek olduğunu, bu yüzden hash fonksiyonu tercih edilmesini istediğini söyledi.

> **Ders sonrası not:** Hoca ROT13 için "teknik olarak bir farkı yok" dedi. Doğrusu: ROT13 tek yönlü değildir; aynı işlem tekrar uygulanınca metin geri elde edilir, anahtarı da yoktur. Bu yüzden parola saklamak için uygun değildir. Parolalar tek yönlü bir hash fonksiyonuyla (tercihen tuzlanmış ve yavaş bir parola hash'i ile) saklanmalıdır.

### 9.3 Bir sign up uygulamasından örnekler

Bir öğrenci kendi sign up ekranında yaptıklarını anlattı: telefon alanında boşlukları otomatik ekleyen bir biçimlendirici ve rakam sınırı, e-posta için bir düzenli ifade (regex), ad ve soyadda en az iki harf sınırı, eksik olarak doğum tarihi için date picker. Hoca parolaya da en az belirli sayıda karakter şartı konabileceğini söyledi; öğrenci bunu da regex ile yapabileceğini belirtti. Sign up başarılı olunca "kullanıcı oluşturuldu" Toast'u gösterilip `finish()` ile giriş ekranına dönülüyor; ayrıca bir iptal butonu var. Kullanıcı bilgileri bir kullanıcı sınıfında, statik olmayan bir listede tutuluyor.

### 9.4 Kodu otomatik biçimlendirme

**Soru:** Android Studio'da yazılan kodu (boşluklar, girintiler) otomatik biçimlendiren bir kısayol var mı?

**Cevap:** Ctrl + Alt + L.

## 10. Tek onClick ile olay yönetimi ve switch-case uyarısı

### 10.1 Aktivitenin View.OnClickListener'ı uygulaması

Hoca menü koduna geri dönerek daha önce sonra konuşuruz dediği noktayı açtı. Listener'lar için ayrı anonim sınıflar atamak yerine aktivitenin kendisi `View.OnClickListener` arayüzünü uygular (`implements View.OnClickListener`). Bu sayede tek bir `onClick` metodu tanımlanır. Aktivitedeki bütün butonlar için tanımlanan `setOnClickListener`'lar bu metoda gelir; metot, view'dan gelen ID'yi alarak hangi butona (users, sensors, notes, ...) basıldığını `switch-case` ile tespit eder ve o butonun yapacağı işi ilgili `case` altında yapar. Bu tasarım birden fazla kod tekrarını önler. Bunun için aktivitenin `View.OnClickListener` arayüzünü uygulaması gerekir.

### 10.2 switch-case'te kaynak ID uyarısı

**Soru:** `switch-case` yapısında `case R.id.users` gibi ID'ler kullanınca Android Studio uyarı veriyor, `if-else` kullanınca vermiyor. Neden?

Hoca önce nedenini yorumlayamadığını söyledi. Bir öğrenci, `R.id` her yerde sabit olduğu için ID'leri statik import ile (`users`, `sensors`, `notes` olarak) kullanmamızı istiyor olabileceğini tahmin etti; ekrandaki hızlı düzeltme önerileri arasında gerçekten "Add static import" seçeneği vardı. Hoca, `break` kullanılmadığında sonraki case'lere de düşme olasılığı bulunduğu için doğrudan kaynak ID'lerine erişmenin sorunlu olabileceği uyarısı olabileceğini düşündü. Başka bir öğrenci `default` eklenince uyarının gittiğini söyledi; denendiğinde gitmediği görüldü.

> **Ders sonrası not:** Uyarının gerçek nedeni ekranda okunmaktadır (ekrandan, 02:35:00): "Resource IDs will be non-final in Android Gradle Plugin version 5.0, avoid using them in switch case statements". Hızlı düzeltme menüsünde `@SuppressLint("NonConstantResourceId")` ekleme önerisi de görünür. Yani uyarı `break` ya da import ile ilgili değildir: Java'da `case` etiketleri derleme zamanı sabiti olmalıdır ve kaynak ID'leri ileride `final` olmayacağı için `switch-case` içinde kullanılmamaları önerilir. `if-else` zincirinde sabit şartı olmadığı için uyarı çıkmaz.

### 10.3 Bütün aktivite tıklanabilir mi olur?

**Soru:** Aktivite `OnClickListener`'ı uyguladığına göre bütün aktivite dokunulabilir hale gelmez mi? Bir butona tıklamasak da, ekranın herhangi bir yerine dokununca `onClick` çalışmaz mı? Örneğin `default` kısmına bir işlem koysaydık boş bir yere dokunduğumuzda o çalışır mıydı?

**Cevap:** Hayır. `setOnClickListener` yalnız tanımlanan bileşenler (buradaki butonlar) için çağrılmıştır; aktivitenin her noktası için değil. Açılan pencerede yalnız bu arayüz bileşenleri tıklamaya karşı görev yapar; bu yalnız Android'de değil Java'da da böyledir. View'dan gelebilecek bileşenlerin ID'leri tanımlıdır (users, sensors, notes, settings ...); boş alanın bir ID'si ve tanımlı bir aksiyonu yoktur, bu yüzden oraya tıklayınca `onClick` çalışmaz. `default`'a ancak listener'ı bağlanmış ama `switch` içinde karşılığı yazılmamış bir bileşen düşerdi. Her tıklamanın arka planda işlenmesi gerekseydi bu uygulanabilir (feasible) olmazdı.

## 11. Galeriden dosya alıp e-posta ile gönderme örneği

Hoca, bugünkü konuların başka bir kullanımını `MailActivity` üzerinden gösterdi. Ekranda alıcı, konu, mesaj alanları ve bir "ek" (attachment) butonu vardır. Öğrencilerin daha sonra tasarlayacağı soru ekranı da bunun farklı bir halidir: soru, cevap şıkları, doğru cevap ve soruya eklenecek bir resim.

### 11.1 Değişkenler ve onActivityResult

Aktivitedeki alanlar ve istek kodu şöyledir (ekrandan, 02:45:00):

```java
public class MailActivity extends AppCompatActivity {

    EditText sentAddress;
    EditText header;
    EditText body;
    Button button_sent, attachment;
    TextView txtAttachment;
    Uri URI = null;
    private static final int PICK_FROM_GALLERY = 101;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mail);
        defineVariables();
        defineListeners();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FROM_GALLERY && resultCode == RESULT_OK) {
            URI = data.getData();
            txtAttachment.setText(URI.getLastPathSegment());
            txtAttachment.setVisibility(View.VISIBLE);
        }
    }
    ...
}
```

Galeriye gidildikten sonra bir resim dönme olasılığı olduğu için aktivitede `onActivityResult` tanımlanır; parametreleri istek kodu, sonuç kodu ve intent'tir. Önce gelen istek kodu galeriden resim alma isteği mi ve sonuç `RESULT_OK` mi diye bakılır. Öyleyse gelen veri `getData()` ile alınıp URI'ye atanır. URI, resim ya da PDF gibi her nesnenin bir tanımlayıcıyla temsil edilmesini sağlar ve dönen nesnenin daha sonra işlenmesine imkân verir. Sonraki iki satır yalnız dönen resmin bilgisini ekrana yazmak içindir ve olmayabilir.

### 11.2 Ek butonu ve gönder butonu

Listener'lar şöyledir (ekrandan, 02:50:00):

```java
public void defineListeners() {
    button_sent.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/html");

            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{sentAddress.getText().toString()});
            intent.putExtra(Intent.EXTRA_SUBJECT, header.getText().toString());
            intent.putExtra(Intent.EXTRA_TEXT, body.getText().toString());

            if (URI != null) {
                intent.putExtra(Intent.EXTRA_STREAM, URI);
            }

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(Intent.createChooser(intent, "Send Email"));
            }
        }
    });

    attachment.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            intent.putExtra("return-data", true);
            startActivityForResult(Intent.createChooser(intent, "Complete action using"), PICK_FROM_GALLERY);
        }
    });
}
```

<!-- BELİRSİZ: startActivityForResult satırının sonu ekranda kesik; altyazı ve onActivityResult koduna göre istek kodu PICK_FROM_GALLERY. -->

**Ek butonu:** Anonim bir sınıfla `onClick` tanımlanır. Bir intent yaratılır ve `image/*` ile tüm resim biçimlerinin hedef olduğu söylenir (yalnız JPEG ve PNG de denebilirdi). Aksiyon `ACTION_GET_CONTENT`'tir; yani intent'in amacı oradaki içeriği almaktır. Eklenen ek bilgi çok kritik değildir. Bir ek eklenecekse galeriye gidilir ve bilgi geri getirilmelidir ki e-posta gönderilirken e-posta istemcisine aktarılabilsin; bu yüzden `startActivityForResult` çağrılır ve intent ile istek kodu verilir.

**Gönder butonu:** Aksiyon `ACTION_SEND`'dir; "topladığım bilgileri benim adıma bir e-posta istemcisi göndersin" denir. Alıcı `EXTRA_EMAIL`'e, konu `EXTRA_SUBJECT`'e, içerik `EXTRA_TEXT`'e eklenir. URI `null` değilse ekten gelen bir veri var demektir ve o da `EXTRA_STREAM` ile intent'e eklenir. Son olarak `resolveActivity` ile `null`'dan farklı bir sonuç olup olmadığı kontrol edilir; böylece bu implicit intent'e kimlerin cevap verebileceği öğrenilmiş olur.

Emülatörde hem Gmail uygulaması hem "Save to Drive" seçeneği listelenmiştir: biri e-posta gönderebilir, diğeri veriyi buluta yükleyebilir ve ikisi de `ACTION_SEND` yeteneğini tanımladığı için özel bir ayar yapılmadıkça listede çıkar. E-posta uygulaması seçildiğinde girilen bilgiler ilgili alanlara yerleşir ve gönder'e basıldığında e-posta gönderilir.

### 11.3 Soru ekleme ekranı tarifi

Bu ekranın benzeri olarak bir soru ekranı tasarlanacaktır: soru metni, cevap şıkları, bir "doğru cevap" alanı (A, B, C, D, E seçeneklerinden açılır bir menüyle seçilebilir) ve soruyla ilgili resim ya da PDF gibi bir dosya ekleme seçeneği. Kaydet'e basıldığında soru arka planda bir soru havuzuna kaydedilir.

**Soru:** Doğru şıkkı vermemiz sistemde nasıl bir işe yarayacak?

**Cevap:** Bir soru tanımlama uygulaması yaptığınızı düşünün. Uygulama ilerledikçe, örneğin bu sorular Firebase'e aktarıldığında, başka bir uygulama yaratılan soruları kendi tarafına çekebilecek. Bu uygulama buluta veriyi sağlayan bir soru hazırlama uygulaması olacak; başka uygulamalar bu soru havuzundan faydalanacak.

**Soru:** Bir menü tanımlayıp menüden soru ekleme kısmına mı geçilecek?

**Cevap:** Evet, bir sonraki adımda bir menü tanımlanacak; içinde "soru ekle", "soruları listele" ve konuyla ilgili olmayan başka aksiyonlar da olacak. Ama ilk etapta soru havuzunu oluşturacak aktivitenin tanımlanması bekleniyor.

**Soru:** Sorular standart çoktan seçmeli mi olacak, yoksa doğru-yanlış gibi farklı tipler de desteklenmeli mi?

**Cevap:** İlk etapta farklı tipler beklenmiyor.

## 12. MIME tipleri ve intent aksiyonları

### 12.1 MIME

Hoca MIME kısaltmasının ne olduğunu sordu. MIME, **Multipurpose Internet Mail Extensions**'ın kısaltmasıdır ve e-posta ile gönderilecek verilerin tanımlanması için kullanılır. Genelde tip ve alt tip (type/subtype) biçimindedir: `text/plain`, `image/png`, `image/*`. `*/*` tüm veri biçimlerini temsil eder. `intent.setType(...)` denildiğinde intent'in hangi veri tipleriyle ilgilendiği karşı tarafa söylenmiş olur.

E-posta kodunda `text/html` yazılmıştır; hoca bunun aslında çok doğru olmadığını, ek butonundaki kullanımın örnek alınması gerektiğini söyledi. Galeride `image/*` ile JPEG, PNG ya da telefona özgü bir biçim fark etmeksizin farklı kaynaklardan gelen bütün resim türleri hedeflenir ve görülür. `image/jpeg` denseydi yalnız JPEG'lerle ilgilenildiği söylenmiş olur ve yalnız onlar görüntülenirdi. Başka biçimler de vardır: `audio/...`, `video/mp4`, `video/*` gibi. `setType` ile intent'in erişmek istediği içerik tipi ve karşı tarafın bunu destekleyip desteklemediği takip edilebilir.

### 12.2 Intent aksiyonlarının listesi

**Soru:** Intent'lerin kullandığı aksiyonlarla ilgili araştırabileceğimiz bir dokümantasyon var mı?

**Cevap:** "Android intent actions" diye aratılırsa intent'lerin kullanabileceği bütün aksiyonlara ulaşılabilir; liste çok uzun olduğu için derste paylaşılmadı ama göz atmak ne yapılabileceği konusunda fikir verir. Örneğin `ACTION_SEND`'in altında `EXTRA_EMAIL`, `EXTRA_SUBJECT` gibi ek alanlar görülebilir. Kodda `Intent.` yazıldığında bütün aksiyonlar listelenir: `ACTION_SCREEN_ON`, `ACTION_ANSWER`, `ACTION_ALL_APPS`, `ACTION_AIRPLANE_MODE_CHANGED` gibi; ayrıca daha ayrıntılı olan flag'ler vardır. Seçilen aksiyona özgü ek alanlar ayrıca getirilmez; hepsi Intent sınıfında listelenir ve aralarından seçilir.

Örneğin `ACTION_AIRPLANE_MODE_CHANGED` ile telefonda uçak modu değiştiğinde bunun takip edilmesi gerektiği söylenir. Bu tür aksiyonlar explicit ya da implicit intent kapsamında değildir; ileride anlatılacak **broadcast receiver**'larla ilgilidir.

**Soru:** Yani intent tek başına bir listener görevi görebiliyor mu?

**Cevap:** Tek başına görmez; bir yere kayıt (register) olmanız gerekir. O intent yayınlandığında onu takip edip yakalarsınız. Cihaz durumları bir tür yayın gibi duyurulur ve bu şekilde yakalanabilir; ama bu tam olarak böyle değildir ve broadcast receiver konusunda ayrıntılı anlatılacaktır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:31:22): `onActivityResult(int requestCode, int resultCode, Intent data)` metoduna gelen request code ile result code arasındaki fark nedir?

> **Çözüm (derste verildi):** Request code, isteği başlatırken (`startActivityForResult(intent, REQUEST_CODE)`) verilen ve birden fazla isteği birbirinden ayırt etmeye yarayan koddur. Result code, isteğin karşı tarafta gerçekleşip gerçekleşmediğini bildirir (`RESULT_OK`, `RESULT_CANCELED`).

**Soru 2** (derste sözlü, 01:02:06; kod ekrandan, 01:05:00): Login ekranındaki butonun `onClick` metodu ne yapıyor?

> **Çözüm (derste verildi):** `checkPerson()` girilen kullanıcı adı ve parolayı listedeki kişilerle karşılaştırır. Eşleşme varsa `MenuActivity`'ye explicit intent oluşturulur, `putExtra("userId", ...)` ile kullanıcı adı eklenir, kutular temizlenir ve `startActivity` çağrılır. Eşleşme yoksa kutular temizlenir, deneme sayısı bir artırılır, hata mesajı gösterilir; deneme sayısı 3 ve üstündeyse Toast gösterilip `finish()` çağrılır.

**Soru 3** (derste sözlü, 01:12:51): `setOnClickListener` yerine bir butonun tıklama davranışı başka nasıl tanımlanabilir?

> **Çözüm (derste verildi):** Layout XML'inde butona `android:onClick="metotAdi"` yazılarak; bu durumda Java tarafında `setOnClickListener` kodu yazmaya gerek kalmaz.

**Soru 4** (derste sözlü, 01:14:41): Üç hatalı girişten sonra login butonu nasıl devre dışı bırakılır?

> **Çözüm (derste verildi):** `setEnabled(false)`, `setClickable(false)` ya da `setVisibility(View.INVISIBLE)` ile. Hoca, tıklanabilirliği kapatmanın daha çok kullanılan yol olduğunu söyledi.

**Soru 5** (derste sözlü, 01:23:49 ve 01:24:44): Sign up ekranında arayüz bileşenleri seçilirken ve sign up butonuna basıldığında nelere dikkat edilmelidir?

> **Çözüm (derste verildi):** Alan tipine uygun bileşen (doğum tarihi için date picker, e-posta ve telefon için uygun tipte `EditText`); iki parolanın aynı olup olmadığı; kullanıcının daha önce kayıtlı olup olmadığı; zorunlu alanların doldurulup doldurulmadığı. Ayrıca parola hash fonksiyonundan geçirilerek saklanmalıdır.

**Soru 6** (derste sözlü, 02:49:20): MIME nedir?

> **Çözüm (derste verildi):** Multipurpose Internet Mail Extensions; e-posta ile gönderilecek verilerin tipini tanımlar. `tip/alt_tip` biçimindedir (`text/plain`, `image/png`, `image/*`, `*/*`). Android'de `intent.setType(...)` ile intent'in ilgilendiği veri tipi bildirilir.

## Dersin Toparlaması

Bu derste aktiviteler ve uygulamalar arası geçişin temel aracı olan intent ele alındı. Hedefi doğrudan belirten explicit intent ile yalnız yapılacak işi belirtip uygun uygulamayı sisteme bulduran implicit intent arasındaki fark, intent'e aksiyon, URI ve `putExtra` ile bilgi ekleme, cevap verecek uygulamanın `resolveActivity` ile kontrolü, chooser kullanımı, sonuç beklenen durumlarda `startActivityForResult` ile `onActivityResult` ikilisi, karşı tarafta `getIntent` ile karşılama ve `setResult` ile sonuç döndürme, kendi uygulamanın yeteneklerini `intent-filter` ile duyurma ve MIME tipleri anlatıldı. Ardından login ve menü kodları üzerinden bu kavramların uygulaması gösterildi; tek `onClick` ile olay yönetimi ve galeriden ek alıp e-posta gönderme örneği incelendi.

Bir sonraki derste ListView, ScrollView, GridView ve RecyclerView gibi, birbirine benzeyen öğeleri tek sayfada kaydırılabilir bir kapsayıcıda gösteren yapılar ve bu öğeler üzerinde tıklama ya da kaydırma ile aksiyon alma konuşulacak. Onun ardından verilerin iç ve dış depolamaya, shared preferences ve dosyalara yazılması ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
