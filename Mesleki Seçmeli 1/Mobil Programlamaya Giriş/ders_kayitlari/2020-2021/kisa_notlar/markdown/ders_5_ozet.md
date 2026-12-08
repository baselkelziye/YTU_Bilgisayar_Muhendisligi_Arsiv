# Ders 5 Çalışma Özeti: Activity Yaşam Döngüsü, UI Durumunun Korunması ve Android Studio'ya Giriş

## Genel Konular

- Mobil dünyada bilgisayar mühendisliğinin değişen alanları
  - 2000'lerde PHP ve HTML ile kod yazmak, 2010'larda basit bir mobil uygulama yazmak ciddi kazanç sağlayabiliyordu. Bugün makine öğrenmesi, veri madenciliği ve yapay zekâ konusunda belli bir birikim bekleniyor.
  - Meslek her yıl yeni bir alan açıyor. Önümüzdeki 5-10 yılda popüler olmaya aday alanlarda kariyer planlamak uzun vadede avantaj sağlar.

- Activity kavramı (ekrandan, 00:25:00)
  - Activity, Android'de uygulamaya giriş noktası olan en önemli bileşendir. Bir uygulamanın "atom parçası" gibi düşünülebilir: her activity belli yetenekleri barındırır.
  - Bir activity'ye yalnız uygulamayı açarak değil, başka activity'ler, hatta başka uygulamalar üzerinden de ulaşılabilir. Örnek: bir uygulama mail göndermek istediğinde, bu işi yapabilen başka bir uygulamanın activity'sine yönlendirir.
  - Mobilde activity'ler arası gezinme non-deterministiktir. Masaüstünde kullanıcı genelde tek uygulama içinde belli rotalarda ilerler; mobilde ise bir iş başka uygulamaya paslanır, sonra kalınan yere dönülür.
  - Fragment: bir activity ikiye bölünerek birbirinden bağımsız iki iş aynı activity içinde yönetilir. Örnek: bir fragment'ta e-posta listesi, diğerinde seçilen e-postanın içeriği. Benzetme: activity bir process ise fragment bir thread'dir.
  - Her uygulamanın bir main activity'si vardır; C'deki `main` fonksiyonu gibi uygulama açıldığında varsayılan olarak buradan başlanır. Slayttaki ifade: "Typically, one activity in an app is specified as the main activity, which is the first screen to appear when the user launches the app."
  - Her activity'nin karşısında bir layout (XML) olmalıdır; Java ya da Kotlin kodu bir tarafta, XML tasarımı öbür taraftadır.

- Manifest'te activity tanımı ve intent filter (ekrandan, 00:25:00)
  - Her activity manifest'te `<application>` etiketinin içinde tanımlanmak zorundadır:

    ```xml
    <manifest ... >
      <application ... >
        <activity android:name=".ExampleActivity" />
        ...
      </application ... >
      ...
    </manifest >
    ```

  - Intent filter, bir activity'nin hangi işi yapabildiğini tanımlar. Slayttaki ifade: intent filter'lar bir activity'nin yalnız explicit değil implicit istekle de başlatılabilmesini sağlar.
  - Slayttaki örnek activity `android:icon="@drawable/app_icon"` ile bir ikon alır ve `<intent-filter>` içinde `android.intent.action.SEND` eylemi ile `android.intent.category.DEFAULT` kategorisini bildirir. <!-- BELİRSİZ: örneğin devamı (data/mimeType satırı) karede görünmüyor. -->
  - Bir activity birden fazla eylem tanımlayabilir (ör. hem fotoğraf görüntüleyip hem bilgi gönderebilen bir activity). Genelde bir activity'nin bir, iki, en fazla üç görevi olur.
  - Intent filter altında verinin kategorisi ve türü belirtilebilir.

- Activity yaşam döngüsü (ekrandan, 00:30:00)
  - Altı temel callback: `onCreate()`, `onStart()`, `onResume()`, `onPause()`, `onStop()`, `onDestroy()`. Bunlara ek olarak `onRestart()` vardır.
  - Slayttaki diyagram (metin olarak):

    ```text
    Activity launched -> onCreate() -> onStart() -> onResume() -> Activity running
    Activity running --(başka activity ön plana gelir)--> onPause()
    onPause() --(kullanıcı activity'ye döner)--> onResume()
    onPause() --(activity artık görünmez)--> onStop()
    onStop() --(kullanıcı activity'ye geri gider)--> onRestart() -> onStart()
    onStop() --(activity bitiyor ya da sistem yok ediyor)--> onDestroy() -> Activity shut down
    onPause()/onStop() --(daha öncelikli uygulamalar bellek ister)--> App process killed
    App process killed --(kullanıcı activity'ye gider)--> onCreate()
    ```

  - `onCreate`: ilk tanımlamalar ve ilk değer atamaları yapılır (ekrandan, 00:45:00). Slayta göre bu callback activity'nin bütün ömründe yalnız bir kez çalışır; parametre olarak `Bundle savedInstanceState` gelir. `super.onCreate(savedInstanceState)` ardından `setContentView(R.layout.activity_main)` ile activity layout'la ilişkilendirilir ("activity'nin kıyafetini giydirmek").
  - `onStart`: activity bellekte bir process gibi yer edinir ve görünür hale gelir.
  - `onResume`: activity ön plandadır ve kullanıcıyla etkileşimdedir (ekrandan, 01:05:00). `onPause`'dan geri dönüşte `onStart`'taki bazı ayarların `onResume`'da da yapılması gerekebilir.
  - `onPause`: activity kısmen görünür durumdadır. Telefon çağrısı, bildirim, düşük pil uyarısı ya da dialog kutusu öne geldiğinde çalışır.
  - `onStop`: activity tamamen görünmez olduğunda çalışır (ör. home tuşu).
  - `onDestroy`: activity sonlanırken ya da konfigürasyon değişiminde (ekran döndürme) çağrılır.

- onPause ile onStop farkı
  - `onPause`'da kullanıcının kısa sürede geri dönmesi beklenir; `onStop`'ta ne zaman dönüleceği belli değildir.
  - Kaynak sıkıntısında `onStop`'taki activity servislerden sonra ilk feda edilenlerdendir; `onPause`'taki activity en son feda edilenlerdendir.
  - Activity durumu ve bellekten atılma olasılığı tablosu (ekrandan, 01:15:00):

    | Öldürülme olasılığı | Process durumu | Activity durumu |
    |---|---|---|
    | En az | Foreground (having or about to get focus) | Created, Started, Resumed |
    | Daha fazla | Background (lost focus) | Paused |
    | En fazla | Background (not visible) | Stopped |
    |  | Empty | Destroyed |

- onDestroy'un çalıştığı durumlar (derste toplanan liste)
  - Back tuşuyla activity'den çıkmak, son uygulamalar listesinden uygulamayı kaydırıp kapatmak, ayarlardan zorla durdurmak, uygulamayı kaldırmak ya da güncellemek, ekranı döndürmek (device configuration change), RAM yetersizliği, pilin bitmesi, crash.
  - Programcı `finish()` metodunu çağırarak activity'yi kendisi sonlandırabilir.

- Callback'lerde programcının sorumlulukları
  - Kullanıcının yaptığı değişiklikler ve activity'nin o anki durumu kaydedilmelidir. Kaydetme yerleri: SharedPreferences, internal/external memory, dosya, veritabanı ya da ağ üzerinden sunucu.
  - GPS, internet, sensör gibi pil ve kaynak tüketen erişimler `onPause`/`onStop`'ta serbest bırakılmalıdır. İşletim sistemi bunları otomatik bırakmaz.
  - `onStop` slaytı (ekrandan, 01:10:00): "the app should release or adjust resources that are not needed while the app is not visible to the user" ve "You should also use onStop() to perform relatively CPU-intensive shutdown operations."
  - Kapanışta yapılacak iş çoksa (veri yazma, bilgi gönderme) bu iş `onStop`'ta yapılmalıdır. Hocanın ayrımı: `onStop` planlı kapanmalar, `onDestroy` plansız kapanmalarda hızlı önlem içindir.
  - Her state'e `Log.d`, `Log.w`, `Log.e` gibi log mesajları yazmak, activity'nin hangi durumda takıldığını izlemeye yarar.

- UI durumunun korunması (ekrandan, 01:25:00)
  - Örnek: oyunda 800 puandayken ekran döndürülürse puan kaybolur; bunu önlemek için durum `Bundle` ile kaydedilir.
  - Üç seçenek: ViewModel, saved instance state, persistent storage.

    | Özellik | ViewModel | Saved instance state | Persistent storage |
    |---|---|---|---|
    | Saklama yeri | bellekte | diske serileştirilmiş | diskte ya da ağda |
    | Konfigürasyon değişimine dayanır | Evet | Evet | Evet |
    | Sistemin başlattığı process ölümüne dayanır | Hayır | Evet | Evet |
    | Kullanıcının activity'yi tamamen kapatmasına / onFinish'e dayanır | Hayır | Hayır | Evet |
    | Veri sınırı | karmaşık nesneler olur, ama bellekle sınırlı | yalnız ilkel tipler ve String gibi küçük nesneler | disk alanı ya da ağdan alma süresi/maliyeti |
    | Okuma/yazma süresi | hızlı (yalnız bellek) | yavaş (serileştirme ve disk erişimi) | yavaş (disk ya da ağ erişimi) |

- onSaveInstanceState / onRestoreInstanceState kod örneği (ekrandan, 01:30:00)
  - Sayaç uygulaması: butona basıldıkça sayaç artar ve TextView'a yazılır; durum `Bundle` ile korunur.

    ```java
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            String message = savedInstanceState.getString("message");
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
            counter = savedInstanceState.getInt("counter", 0);
        }

        button = findViewById(R.id.button);
        textView = findViewById(R.id.textView);
        textView.setText(String.valueOf(counter));

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter = Integer.valueOf(textView.getText().toString()) + 1;
                textView.setText(String.valueOf(counter));
            }
        });
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("message", "This is a saved message");
        outState.putInt("counter", counter);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Toast.makeText(getApplicationContext(), "onRestoreInstanceState",
                Toast.LENGTH_SHORT).show();
        counter = savedInstanceState.getInt("counter", 0);
    }
    ```

  - Bundle'dan veri iki yolla alınır: `onCreate` içinde `savedInstanceState != null` kontrolüyle ya da sistemin otomatik çağırdığı `onRestoreInstanceState` ile. İkisini birden yazmak gerekmez. Mutlaka yazılması gereken `onSaveInstanceState`'tir.
  - `findViewById(R.id.button)`: XML'deki bileşeni Java'daki değişkenle ilişkilendirir.
  - `new View.OnClickListener() {...}` bir anonim sınıftır; bir daha kullanılmayacağı için anonim yaratılır. Alternatif: XML'de `android:onClick` özelliğine metot adını yazmak.
  - Callback parametresinin adı (`savedInstanceState`, `outState`) önemsizdir; tipi `Bundle` olmalıdır. Metot adları ise önemlidir.
  - `import android.widget.*` gibi toplu import, kullanılmayan sınıfları da ekleyerek paketi şişirir.

- Layout XML öznitelikleri
  - `@+id/isim` yeni bir id tanımlar; `@` tek başına var olan bir kaynağa referans verir (ör. `@string/...`).
  - `layout_width`, `layout_height`, `textSize`: UI bileşeni özellikleri.
  - `hint`: EditText içinde, kullanıcı yazmaya başlayınca kaybolan yol gösterici metin.
  - `inputType`: `phone`, e-posta, parola, tarih gibi tiplerle girişin otomatik denetlenmesini sağlar; ek kontrol kodu yazma ihtiyacını azaltır.

- Android Studio'ya giriş
  - Yeni proje: New Project ekranında Basic Activity, Bottom Navigation Activity, Empty Activity, Fullscreen Activity <!-- BELİRSİZ: altyazıda "Shared Screen Activity" geçiyor; Fullscreen Activity olduğu tahmin edildi. -->, Google reklam ve harita activity'leri, Login Activity ve navigation içeren activity'ler gibi şablonlar vardır. Genelde Empty Activity seçilir.
  - Proje ayarları: uygulama adı, paket adı (ör. `tr.edu.yildiz...` biçimi; paket adı rakamla başlayamaz), kayıt yeri, dil (Java/Kotlin), minimum SDK. Minimum SDK manifest'e yazılır.
  - Minimum SDK ve kapsanan cihaz oranı: karede API 26 (Android 8.0 Oreo) için yaklaşık %60,8 (ekrandan, 02:00:00). Hocanın sözlü verdiği diğer oranlar: Android 10 ~%8, 9 ~%40, 8.1 ~%53, 7 ~%73, 6 ~%85. Derste API 26 seçildi.
  - Manifest: izinler (`uses-permission`), uygulama ikonu (`mipmap`), uygulama adı ve activity listesi. Bir activity'nin action'ı `MAIN` ve category'si `LAUNCHER` olmalıdır; adının "Main" olması gerekmez.
  - `res/drawable`: uygulamadaki resimler (XML, PNG, JPEG). `mipmap`: farklı çözünürlükler için ikonlar. `values/strings.xml`: uygulamadaki bütün metinler (ör. `app_name`); `colors.xml`: renkler.
  - `R`: sistemin ürettiği, bütün kaynakların id'lerini tutan sınıf; `R.layout...`, `R.drawable...`, `R.id...` ile erişilir.
  - Layout editörü: Design, Code ve Split görünümleri. Layout türleri: ConstraintLayout, LinearLayout (yatay/dikey), FrameLayout, TableLayout, GridLayout. Başlangıçta LinearLayout ile XML'i elle yazmak önerildi.
  - Palette: TextView, EditText türleri (düz metin, parola, e-posta, tarih), Button, ImageButton, CheckBox, RadioGroup, Switch, FloatingActionButton; widget'lar: SeekBar, ProgressBar, RatingBar, WebView/VideoView/ImageView, SearchView, CalendarView; container'lar: RecyclerView, ScrollView, Spinner.
  - New menüsü: Kotlin/Java sınıfı, C++ dosyası, activity, fragment, Custom View, servis, layout XML, widget ekleme. Tools menüsünde AVD Manager ile sanal cihaz tanımlanır.
  - Telefon ekranını bilgisayara yansıtmak için Vysor uygulaması kullanılabilir.

- Derste verilen login ekranı alıştırması
  - E-posta biçiminde kullanıcı adı (hint örneği `example@example.com`) ve parola için iki EditText, bir Login ve bir Sign Up butonu.
  - Kullanıcılar bir model sınıfında (ad, soyad, kullanıcı adı, parola, resim id; getter/setter) tutulur ve bir `ArrayList` içine statik olarak eklenir. Her kullanıcı için `drawable`'a ayrı resim konur.
  - Üç hatalı denemeden sonra Login butonu devre dışı bırakılır; kullanıcı Toast mesajıyla bilgilendirilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Activity'nin yaşam döngüsü yönetimi mobil programlamanın kritik noktasıdır, çünkü activity'ler arası geçiş non-deterministiktir.
- onPause ve onStop'ta kaynak bırakmak programcının sorumluluğudur; işletim sistemi bunu yapmaz. Bırakılmazsa uygulama arka planda pil tüketir ve kullanıcı memnuniyetsizliği doğar.
- Kapanışta yapılacak ağır işler `onDestroy`'a bırakılmamalı, `onStop`'ta yapılmalıdır; aksi halde bilgi kaybı olasılığı artar.
- Ekran döndürülünce activity yok edilip yeniden yaratılır; UI durumu `onSaveInstanceState` ile korunmalıdır.
- `findViewById` ile XML-Java ilişkilendirmesi basit ama temel bir adımdır.
- Başlangıçta hazır şablon (ör. hazır Login Activity) yerine bileşenleri elle yazmak öğrenme için tercih edilmeli.
- Harici kütüphaneler kullanılabilir, ama onaylı ve güvenilir olmalarına dikkat edilmeli; görünümleri her cihazda standart olmayabilir.

## Kısa Tekrar Notları

- Activity: uygulamanın giriş noktası ve en küçük yetenek birimi; her activity'nin bir layout'u olur ve manifest'te tanımlanır.
- Fragment, bir activity içinde bağımsız iki işi yönetir (activity ~ process, fragment ~ thread).
- Yaşam döngüsü: onCreate → onStart → onResume → (çalışıyor) → onPause → onStop → onDestroy; onStop'tan dönüşte onRestart → onStart.
- onPause: kısmen görünür (çağrı, bildirim, dialog). onStop: görünmez (home). onDestroy: back, listeden kaydırma, döndürme, finish().
- Öldürülme olasılığı: Resumed/Started/Created en az, Paused daha fazla, Stopped en fazla.
- ViewModel bellekte tutar, sistem process'i öldürürse kaybolur; saved instance state diske serileştirilir, yalnız ilkel tip ve küçük nesneler; persistent storage her durumda kalır.
- Bundle verisi `onCreate` içinde null kontrolüyle ya da `onRestoreInstanceState` ile okunur; `onSaveInstanceState` mutlaka yazılır.
- `@+id/` tanım, `@` referans. `hint` yol gösterici metin, `inputType` giriş denetimi.
- Ana activity: action `MAIN`, category `LAUNCHER`.
- `R` sınıfı kaynak id'lerini tutar; `setContentView(R.layout.activity_main)` activity'yi layout'a bağlar.

## Detaylı Açıklamalar

- Activity ve yaşam döngüsü
  - Mobil bir uygulamada kullanıcı bir activity'den başka bir uygulamanın activity'sine geçip geri dönebilir; bu yüzden her activity'nin hangi durumda olduğu sistem tarafından callback'lerle bildirilir. `onCreate` activity ilk yaratıldığında bir kez çalışır ve layout bağlama, değişken ilklendirme işleri burada yapılır. `onStart` ile activity görünür olur, `onResume` ile kullanıcıyla etkileşime girer. Öne başka bir şey geldiğinde (gelen çağrı, düşük pil uyarısı, dialog) `onPause`, activity tamamen görünmez olduğunda (home tuşu) `onStop` çalışır. Back tuşu, son uygulamalar listesinden kaydırma, ayarlardan zorla durdurma, ekran döndürme ya da `finish()` çağrısı `onDestroy`'a götürür.
  - Bir öğrencinin sorusu üzerine ayrım netleştirildi: back tuşu yalnız o activity'yi yok eder ve bir önceki activity'ye döner; son uygulamalar listesinde görünen, geri dönülen activity'dir. Uygulamanın bütün activity'lerini kapatmak, listeden kaydırma ile işletim sistemi düzeyinde yapılır.
  - `onPause` ile `onStop`'un ayrı olmasının nedeni kaynak yönetimidir: `onPause`'ta hızlı geri dönüş beklendiğinden activity bellekte korunur; `onStop`'taki activity kaynak sıkışınca daha önce feda edilir.
  - > **Ders sonrası not:** Hoca pil bitmesi ve crash durumlarında da `onDestroy`'un çalıştığını söyledi. Android belgelerine göre büyük olasılıkla sistem process'i öldürdüğünde ya da uygulama çöktüğünde `onDestroy`'un çağrılması garanti değildir; kalıcı kaydetme işleri bu yüzden `onPause`/`onStop`'ta yapılmalıdır.

- Arka plan servisleri
  - Activity kapatılsa da bağımsız başlatılmış bir servis (ör. GPS ile konum toplayan) çalışmaya devam edebilir; activity'ye bind edilmiş servis ise activity kapanınca kapanır. Kaynak sıkışınca servisler, activity'lerden önce feda edilen bileşenlerdir.
  - Pil seviyesi, şarja takılma, SMS gelmesi gibi sistem olaylarına kayıt (register) olan uygulama, kapalı olsa bile bu olayları işletim sistemi düzeyinde alıp işleyebilir.

- UI durumunun korunması
  - UI durumunun kaydedilmesi gereken durumlar: back ile çıkma, son uygulamalar ekranından temizleme, ayarlar ekranından kapatma ve `finish()`. Konfigürasyon değişiminde ViewModel'deki veri korunur, ama sistemin başlattığı process ölümünde yalnız Bundle (saved instance state) ve kalıcı depolama veriyi korur.
  - > **Ders sonrası not:** Bir öğrenci ViewModel'in tasarım kalıplarındaki modelle ilgisini sordu; hoca ilgisi olmadığını ve EditText gibi UI yapılarından söz edildiğini söyledi. Doğrusu büyük olasılıkla şudur: ViewModel, Android Architecture Components'teki `ViewModel` sınıfıdır ve MVVM (Model-View-ViewModel) mimarisinin parçasıdır; UI verisini konfigürasyon değişimlerinde bellekte tutar.
  - Sayaç örneğinde `onSaveInstanceState` içinde `putString` ve `putInt` ile mesaj ve sayaç Bundle'a yazılır. Uygulama yeniden yaratıldığında `onCreate` içindeki null kontrolü ya da `onRestoreInstanceState` ile değer okunup TextView'a yazılır. Böylece sayaç 15'teyken ekran döndürülse ya da activity yeniden yaratılsa sayım kaldığı yerden sürer.

- Android Studio ve proje yapısı
  - Android Studio açılışta Gradle sürüm uyumu, yüklü API'ler gibi kontrolleri yaptığı ve debugger ile analiz araçlarını başlattığı için yavaş açılabilir. Proje için ayrı bir klasör oluşturmak önerilir.
  - Manifest uygulamanın ikonunu, adını, izinlerini ve bütün activity'lerini içerir. Intent filter'lar activity'nin yapabildiği işleri (ör. `SEND`) bildirir.
  - `strings.xml` metinleri merkezden yönetir; uygulama içinde dil değişikliği, bu kaynaklara başvuran kodun ayarlar ekranındaki seçime göre başka dile başvurmasıyla yapılır (ileriki bir derste örneklenecek).
  - RecyclerView öğeleri ayrı bir layout (ör. CardView içeren) olarak tasarlanır ve her öğe bu layout'tan inflate edilir.
  - Activity'ler arası veri `Intent` ile taşınır: `putExtra` ile konur, diğer activity'de `getExtra` ile alınır. Intent ile yalnız ilkel tipte küçük veriler taşınmalı; büyük veri merkezi bir kaynaktan (dosya, SQLite, ağ) okunmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
