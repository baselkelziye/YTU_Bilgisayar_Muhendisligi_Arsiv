# Ders 5 Genişletilmiş Notu: Activity Yaşam Döngüsü, UI Durumunun Korunması ve Android Studio'ya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Giriş: Değişen Bilgisayar Mühendisliği ve Kodlamaya Geçiş
- 2. Activity Kavramı
- 3. Manifest'te Activity Tanımı ve Intent Filter
- 4. Activity Yaşam Döngüsü
- 5. Yaşam Döngüsü Metotları Tek Tek
- 6. Activity Durumu, Bellekten Atılma ve Arka Plan Servisleri
- 7. UI Durumunun Korunması
- 8. Sayaç Örneği: onSaveInstanceState ve onRestoreInstanceState
- 9. Layout XML ve EditText Öznitelikleri
- 10. Android Studio'ya Giriş
- 11. Login Ekranı Alıştırması ve Uygulama Soruları

## 1. Giriş: Değişen Bilgisayar Mühendisliği ve Kodlamaya Geçiş

Dersin ilk dört haftasında mobil dünyayla ilgili kavramlar ve terimler ele alınmıştı. Hoca bu konuları her yıl anlatmasının nedenini, öğrencilere programlamanın ötesinde bir vizyon kazandırmak, mobil dünyada hangi farklı işlerin yapıldığını göstermek olarak açıkladı. Bu başlıklardan kendine araştırma konusu çıkaran öğrencinin sektöre çıktığında fark yaratma şansı artar.

Hoca bilgisayar mühendisliğinden beklenenlerin değiştiğini şöyle örnekledi: 2000 yılında mezun olan bir mühendis PHP ve HTML ile kod yazarak iyi gelir elde edebiliyordu. 2010'larda çok basit bir mobil uygulama yazanlar ciddi gelir elde edebiliyordu. 2000'de makine öğrenmesi yeni yeni duyulan bir kavramdı; bugün makine öğrenmesi, veri madenciliği ve yapay zekâ konusunda belli bir birikimi olmayan mühendis bir yere kadar ilerleyebiliyor. Elektrik mühendisliğinde yenilenebilir enerji ve elektrikli araçlar gibi yeni konular açıldığı gibi, bilgisayar mühendisliğinde her yıl yeni bir alan açılıyor.

> **Hocanın vurgusu:** Bugünün popüler konusundan çok, önümüzdeki 5-10 yılda popüler olmaya aday konuları seçip kariyerinizi bu alt dallarda planlarsanız hem daha yüksek ücret hem daha yüksek pozisyon şansınız olur.

Bu haftadan itibaren kodlamaya geçildi. Plan şöyleydi: önce slaytlarla başlamak, ardından Android Studio'yu açıp temel yeteneklerini göstermek, telefon ekranını bilgisayara yansıtmak ve öğrencilerden ilk activity'yi kodlamalarını istemek. Dersin ilk bölümü slaytlarla, ikinci bölümü birlikte kod yazarak geçecek.

## 2. Activity Kavramı

Önceki hafta programlamada kullanılacak bileşenler genel olarak tanıtılmıştı; bu hafta ikinci bölümle (chapter) ayrıntılara girildi. Android'de en önemli bileşen activity'dir ve uygulamaya giriş noktasıdır.

Bir activity'ye farklı noktalardan ulaşılabilir. Yalnız uygulamayı açıp o activity'ye gelmek zorunda değilsiniz; uygulamanın içindeki activity'lere başka activity'ler üzerinden de erişebilirsiniz. Örneğin bir uygulamadan mail göndermek istediğinizde uygulama sizi bu işi yapabilen başka bir uygulamanın activity'sine yönlendirir. Bu yüzden her activity, kendi içinde belli yetenekleri barındıran bir bileşen, uygulamanın en küçük parçası, bir "atom parçası" gibi düşünülebilir.

### 2.1 Non-deterministik gezinme

Mobilde activity'ler arasındaki gezinme yolu her seferinde farklıdır, yani non-deterministiktir. Masaüstünde kullanıcı genelde belli rotalar üzerinden ilerler ve aynı uygulama içinde kalır; bir uygulamadan diğerine atlamak pek söz konusu olmaz. Mobilde ise uygulamalar arasında veri taşınır, bir iş başka bir uygulamaya paslanır ve o iş bittikten sonra kalınan uygulamaya geri dönülür. Activity'lerin yaşam döngüsünün bu kadar önemli olmasının nedeni budur.

### 2.2 Fragment

Birçok uygulama birden fazla ekrandan oluşur. Hatta günümüzde tek bir activity yetmediği için bir activity ikiye bölünür ve fragment kavramı kullanılır. Böylece birbirinden bağımsız iki iş aynı activity içinde yönetilebilir. Örnek: bir fragment'ta e-postalar listelenir, diğer fragment'ta listede tıklanan e-posta görüntülenir. Hocanın benzetmesiyle, activity bir process ise fragment bir thread'dir.

### 2.3 Main activity ve layout

Slayttaki ifade (ekrandan, 00:25:00): "Typically, one activity in an app is specified as the main activity, which is the first screen to appear when the user launches the app." C'de bir `main` fonksiyonu olması gerektiği gibi, ön yüzü olan bir uygulamanın da bir giriş activity'si vardır; uygulamayı açtığınızda varsayılan olarak buradan başlarsınız. Sonra uygulamanın diğer yeteneklerine, tasarladığınız ekrandaki butonlar ve widget'lar üzerinden erişirsiniz.

Bir activity yarattığınızda, yani bir ekran tasarladığınızda, onun karşısında mutlaka bir layout olmalıdır. Java ya da Kotlin ile yazdığınız activity kodunun karşısında bir XML tasarımı bulunur; bu tasarım layout editörüyle yapılır.

## 3. Manifest'te Activity Tanımı ve Intent Filter

Her activity manifest'te tanımlanmak zorundadır. Slayttaki "Configuring the manifest" örneği (ekrandan, 00:25:00): "For your app to be able to use activities, you must declare the activities".

```xml
<manifest ... >
  <application ... >
    <activity android:name=".ExampleActivity" />
    ...
  </application ... >
  ...
</manifest >
```

`manifest` etiketinin içinde `application` etiketi, onun içinde de `ExampleActivity` adlı activity tanımlanır. Activity'nin altına intent'lerle ilgili tanımlar ve activity'nin sahip olması gereken özellikler yazılabilir.

### 3.1 Intent filter

Slayttaki ifade: "Intent filters are a very powerful feature of the Android platform. They provide the ability to launch an activity based not only on an explicit request, but also an implicit one." Intent filter ile bir activity'nin yapabildiği iş tanımlanır. Slayttaki örnekte `ExampleActivity` gönderme (`SEND`) işini yapabilmektedir:

```xml
<activity android:name=".ExampleActivity" android:icon="@drawable/app_icon">
  <intent-filter>
    <action android:name="android.intent.action.SEND" />
    <category android:name="android.intent.category.DEFAULT" />
    ...
```

<!-- BELİRSİZ: Slayttaki örneğin devamı (ör. data/mimeType satırı ve kapanış etiketleri) karede görünmüyor. -->

Bir activity'nin altına birden fazla eylem tanımlanabilir. Örneğin hem fotoğraf görüntüleyebilen hem de bir bilgiyi gönderebilen bir activity tasarlanabilir. Ama genelde bir activity'nin onlarca görevi olmaz; bir, iki, bilemediniz üç görevi olur. Intent filter altında aktarılacak verinin kategorisi ve türü belirtilebilir, activity'ye bir ikon tanımlanabilir. Hoca bu derste ayrıntıya girmeden yalnız manifest içinde bu tür tanımların yapıldığını belirtmekle yetindi.

## 4. Activity Yaşam Döngüsü

Activity yaratıldıktan sonra kapatılana kadar belli süreçlerden geçer. Altı temel state (callback) vardır: `onCreate`, `onStart`, `onResume`, `onPause`, `onStop` ve `onDestroy`. Bunlara ek olarak `onResume`'a biraz benzeyen `onRestart` vardır.

Slayttaki "Activity-Lifecycle Concepts" diyagramı (ekrandan, 00:30:00) metin olarak şöyledir:

```text
Activity launched
  -> onCreate() -> onStart() -> onResume() -> Activity running

Activity running
  --"Another activity comes into the foreground"--> onPause()

onPause()
  --"User returns to the activity"--> onResume()
  --"The activity is no longer visible"--> onStop()

onStop()
  --"User navigates to the activity"--> onRestart() -> onStart()
  --"The activity is finishing or being destroyed by the system"--> onDestroy()
       -> Activity shut down

onPause() / onStop()
  --"Apps with higher priority need memory"--> App process killed
App process killed
  --"User navigates to the activity"--> onCreate()
```

`onCreate` ile yaşam döngüsü başlar; ilk tanımlamalar ve ilk değer atamaları burada yapılır. Activity'nin fiziksel olarak var olduğu nokta `onStart`'tır: activity bellekte bir process gibi yer edinmeye başlar ve görünür hale gelir.

### 4.1 onPause ve onStop ne zaman çalışır?

Ön plandaki activity birkaç sebeple arka plana ya da kısmen görünür bir konuma geçer. Kısmen görünür konuma geçmesi `onPause`'un çalışması, tamamen görünmez olması `onStop`'un çalışması demektir.

**Soru:** Hangi durumlarda `onPause`, hangi durumlarda `onStop` çalışır? Bir öğrenci, son uygulamalar (multitask) penceresinden uygulamayı kapatınca `onStop`, home tuşuna basınca `onPause` çalıştığını söyledi. **Cevap:** Hoca burada karışıklık olduğunu belirtip düzeltti: home tuşuna basınca activity görünmez olduğu için `onStop` çalışır. Back tuşuna basınca ya da bütün activity'lerin görüldüğü ekrandan uygulama kapatılınca `onDestroy` çalışır. `onPause` ise activity'nin "partially visible" olduğu durumdur: telefon çağrısı geldiğinde, çağrı kesme (interrupt) önceliği olduğu için öne çıkar ve uygulamanız arka planda kalır ama hâlâ görünebilir. Yukarıdan gelen bir bildirim ya da öne çıkan bir dialog kutusu da aynı etkiyi yapar; arkadaki activity hâlâ kısmen görünür olduğundan `onPause`'a geçer.

### 4.2 onPause ile onStop neden ayrılmış?

**Soru:** İkisinde de activity arka plana geçiyor; bu ayrım neden yapılmış? Bir öğrenci birinde görüntülemenin sürdüğünü söyledi; bir başka öğrenci düşük pil uyarısı gibi bir uyarı kutusunu örnek verdi. Bir diğer öğrenci şu cevabı verdi: `onPause` yakın zamanda geri dönüleceğini, `onStop` uzun süre dönülmeyeceğini gösterir ve sistem uygulamayı buna göre yönetir. **Cevap:** Hoca genel prensibin bu olduğunu onayladı. `onPause`'da kullanıcı genelde çok kısa sürede uygulamaya döner (telefon konuşmasının uzun sürmesi istisnai bir durumdur). Düşük pil modunda uyarı kutusuna tıklayıp uygulamaya dönmek çok hızlıdır. `onStop`'ta ise ne zaman dönüleceği belli değildir.

Bu fark Android'in kaynak yönetimine yansır. Kaynak tükenirse `onStop`'taki bir activity, servislerden sonra ilk feda edilecek bileşenlerden biridir. `onPause`'taki bir activity ise en son feda edilecek activity'lerdendir, çünkü geri dönülme olasılığı çok yüksektir. `onStop`'taki activity tamamen kaynaklardan temizlenmez; tekrar dönülebilecek bir noktada asılı kalır.

Home ile back arasındaki fark kullanıcı deneyimiyle ilgilidir. Home tuşunda kullanıcı ana ekrana gidip bir şeye bakıp kaldığı yerden devam edebilir, bu olasılık yüksektir. Back tuşuna (bazı telefonlarda fiziksel, bazılarında sanal) bastığınızda ise "bu activity ile işim bitti" demiş olursunuz.

### 4.3 Back tuşu ve son uygulamalar listesi

**Soru:** Back tuşuna basınca uygulama son uygulamalar listesinde görünmeye devam ediyor. Uygulama tamamen destroy oluyor mu, kaldığı yerden devam etme ihtimali yok mu? Bir öğrenci, uygulamanın stop moduna girip geçmişte yalnız veri olarak durduğunu, böylece daha hızlı açıldığını öne sürdü; sohbetten yazan bir öğrenci de listenin uygulamanın son ekranının görüntüsünü gösterdiğini yazdı. **Cevap:** Hoca uygulamanın kapanmasıyla activity'nin kapanması arasındaki farka dikkat çekti. Back tuşuna bastığınızda o activity'den bir önceki activity'ye dönersiniz; ayrıldığınız activity tamamen destroy olur. Listede gördüğünüz, geri döndüğünüz önceki activity'dir. Uygulamanın içindeki bütün activity'leri silmek ise listedeki uygulamayı kaydırarak (swipe) yapılır. Yani uygulama genelinden söz etmek ile uygulamanın içindeki tek bir ekrandan (activity) söz etmek farklıdır; burada konuşulan tek bir ekrandır.

Özetle bir activity, örneğin e-posta listeleyen activity, şu yolu izler: oluşur, parametreleri ayarlanır, kullanıcı tıkladığında açılır; telefon gelince arka plana düşer (`onPause`), sonra kaldığı yerden devam eder; home tuşuna basılırsa `onStop`'a, back tuşuna basılırsa `onDestroy`'a geçer.

### 4.4 onDestroy başka hangi durumlarda çalışır?

Hoca bu soruyu sınıfa sordu ve öğrencilerle birlikte şu liste kuruldu:

- Pilin bitmesi: işletim sistemi pil bitmeden önce o andaki activity'lerin state'lerini kaydeder.
- Uygulamanın crash etmesi: hiçbir işletim sisteminde uygulamalar her zaman kusursuz çalışmaz.
- Ekranın döndürülmesi (dikeyden yataya, yataydan dikeye): buna device configuration change denir. Activity destroy edilir ve yeniden yaratılır. Bu yüzden her ekran yönü için ayrı bir layout tasarlamak, yeni activity yaratılırken vakit kaybını önler.
- Cihazda yeterli RAM kalmaması.
- Uygulamanın kaldırılması ve çalışan uygulamalar listesinden bilinçli olarak kaldırılması.
- Uygulamanın güncellenmesi.
- Ayarlardan "durmaya zorla" denmesi ya da bir RAM yönetim uygulamasıyla temizlenmesi.

Bunlara ek olarak programcı `finish()` metodunu çağırarak activity'yi belli şartlarda kendisi destroy edebilir ("şöyle olursa activity finish").

> **Ders sonrası not:** Hoca pil bitmesi ve crash durumlarında da `onDestroy`'un çalıştığını söyledi. Android belgelerine göre büyük olasılıkla sistem process'i öldürdüğünde ya da uygulama çöktüğünde `onDestroy`'un çağrılması garanti değildir; bu yüzden kalıcı olması gereken veriler `onPause`/`onStop` aşamasında kaydedilmelidir.

### 4.5 Uygulamanın bütün activity'lerini koddan kapatmak

**Soru:** Uygulamanın içindeki bir butonla, işletim sisteminin "hepsini kapat" komutundaki gibi uygulamayı hiç açılmamış gibi tamamen kapatmak mümkün mü? **Cevap:** Hoca tam emin olmadığını belirterek şunu söyledi: bildiği kadarıyla bu hak işletim sistemi düzeyinde verilir; uygulama içinde activity bazında kapatma yapılabilir, ama bir activity üzerinden bütün activity'leri kapatmak için işletim sistemi düzeyine çıkmak gerekir. Bir öğrenci root haklarıyla bunun yapılabileceğini ekledi; hoca bu durumda bütün sistem üzerinde kontrol olduğu için işletim sistemi düzeyindeki komutların da çalıştırılabileceğini onayladı.

### 4.6 Bu metotlar neden ayrı ayrı tasarlanmış?

**Soru:** Bu metotların ayrı ayrı tasarlanmasının sebebi ne? Bir öğrenci, güvenlik nedeniyle eski bir activity'ye back tuşuyla erişilmemesi gerekiyorsa onu destroy etmenin gerekebileceğini söyledi; bir başkası kaynak yönetimini daha iyi yapmak dedi. Bir diğeri metotların birbirine bağlı olduğunu (ör. `onStop`'tan sonra `onCreate` ya da `onRestart` gelebileceğini), bu yüzden değişikliklerin kaydedilmesi gerektiğini söyledi. **Cevap:** Hoca en kritik noktanın, kullanıcının yaptığı bütün değişiklikleri ya da activity'nin o anki state'ini kaydetmek olduğunu söyledi. Kaydetme yerleri:

- SharedPreferences yapısı,
- internal memory ve external memory,
- dosya,
- veritabanı,
- ağ üzerinden bir sunucu,
- ya da bunların kademeli kullanımı.

Ayrıca `onSaveInstanceState` ile çok basit veriler geçici olarak saklanabilir.

İkinci kullanım, bir tür debugger gibi bu state'lerdeki son durumu izlemektir. Her state'e log yazılabilir: `Log.d` (debug), `Log.w` (warning), `Log.e` (error) gibi. Her state'teki gelişme loglanırsa activity'nin durumları takip edilebilir ve olağanüstü bir durum yakalanabilir.

## 5. Yaşam Döngüsü Metotları Tek Tek

### 5.1 onCreate

Slayt (ekrandan, 00:45:00): "This callback fires when the system first creates the activity. Happen only once for the entire life of the activity." Slaytta ilgili kavramlar olarak ViewModel ve `Bundle savedInstanceState` listelenir. Slayttaki ekran görüntüsündeki kod:

```java
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
}
```

Bir activity yaratırken hazır sınıflardan biri (burada `AppCompatActivity`) extend edilir ve activity bir pakete konur. `onCreate` ilk yazılan metottur. Önce üst sınıfın `onCreate`'i çağrılır ve ona `savedInstanceState` gönderilir; bu hiç değişmez. `onCreate`'e her zaman bir `Bundle` nesnesi olarak `savedInstanceState` gelir, çünkü activity yeniden yaratıldığında en son kaldığı konumu bu nesne üzerinden koruyabilir.

`setContentView` activity'yi ilgili layout ile ilişkilendirir. Bu ilişki activity adıyla bağlantılı olarak otomatik yaratılır; değiştirmezseniz `MainActivity` için `activity_main` adlı bir layout oluşur. `setContentView(R.layout.activity_main)` ile "bu senin arayüzün" demiş olursunuz. Bu hiç değişmeyen, her zaman `onCreate`'te yapılan standart bir işlemdir; hocanın deyişiyle `onCreate` ile activity'ye kıyafetini giydirirsiniz.

`R` altındaki bütün bileşenlere nokta ile erişilir: yalnız layout'lara değil, drawable'lara ve resource altındaki bütün bileşenlere de bu şekilde erişilecek.

### 5.2 onStart

`onStart` ile activity gerçekten vücut bulur ve kullanıcıyla etkileşime girebileceği noktaya ulaşır; artık görünür hale gelmiştir. Slayttaki örnekte `onStart` içinde `System.out.println` ile activity'nin başladığı yazdırılır. Bu tür mesajlarla activity'nin hangi modlara geçtiği izlenebilir; bir modda takılı kalırsa o mesaj görülmez.

### 5.3 onResume

Slayt (ekrandan, 01:05:00): "When the activity enters the Resumed state, it comes to the foreground, and then the system invokes the onResume() callback. This is the state in which the app interacts with the user. The app stays in this state until something happens to take focus away from the app." Bu noktada activity yeniden ayağa kalkar ve kullanıcıyla iletişim yeniden kurulur. Slayttaki kod örneğinde `onResume` içinde, cihazın SDK sürümü kontrol edilip (`Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP`) durum çubuğu rengi ayarlanır. Hoca, `onPause`'dan geri dönülebileceği düşünülerek `onStart`'ta yapılan bazı başlangıç ayarlarının `onResume`'a da taşınması gerekebileceğini belirtti.

### 5.4 onPause

Activity artık ön planda (foreground) değildir. Özellikle sistemin ürettiği ve broadcast receiver'ların izlediği kesmelerde, örneğin pilin tükendiğine dair bir bilginin ya da operatörden gelen bir mesajın ekranın önüne yerleşmesinde `onPause` çalışır.

**Soru:** `onPause`'a geçildiğinde bir programcı olarak neyden sorumlusunuz? Bir öğrenci, uygulama arka planda GPS, internet gibi pil ve kaynak tüketen işler yapıyorsa bunların da durdurulması gerektiğini söyledi. **Cevap:** Hoca onayladı: işletim sistemi bunları otomatik olarak serbest bırakmaz (release etmez); sorumluluk programcıdadır. `onPause` ya da `onStop`'ta gerekli release'ler yapılmazsa uygulama kaynak kullanmaya ve pil tüketmeye devam eder, bu da kullanıcıda memnuniyetsizlik doğurur. Bazı uygulamaların ön planda olmadığı halde arkada çok enerji tüketmesinin sebebi bu tür tasarım problemleri olabilir.

> **Hocanın vurgusu:** Bu çok önemli bir nokta; `onPause` metodunun görevlerinden biri, kaynaklara yönelik önlemlerin sizin tarafınızdan alınmasıdır.

### 5.5 onStop

Slayt (ekrandan, 01:10:00):

- "When your activity is no longer visible to the user, it has entered the Stopped state, and the system invokes the onStop() callback."
- "The system may also call onStop() when the activity has finished running, and is about to be terminated."
- "In the onStop() method, the app should release or adjust resources that are not needed while the app is not visible to the user."
- "You should also use onStop() to perform relatively CPU-intensive shutdown operations."

Activity sonlanırken doğrudan `onDestroy`'a geçmez; önce `onStop`'a uğrar. Bu yüzden activity'nin bitişiyle ilgili yapılması gereken bir iş varsa `onStop`'ta yazılmalıdır. Arka planda kaldığı sürece işe yaramayacak kaynak erişimleri de burada durdurulmalıdır.

**Soru:** "Relatively CPU-intensive shutdown operations" ile ne kastediliyor olabilir? Bir öğrenci CPU'yu ve bataryayı yoğun kullanan, çok işlem yapan uygulamaların `onStop`'ta durdurulması gerektiğini söyledi. **Cevap:** Hoca bunu şöyle bağladı: kapanış sırasında yapılacak iş sayısı fazlaysa bu işleri `onStop`'ta halledip sonra `onDestroy`'a geçmek daha akıllıcadır. Bütün yük kapanma anındaki `onDestroy`'a yüklenirse orada yaşanacak bir sıkıntıda bilginin kaybolma olasılığı artar. Verinin bir yere yazılması ya da bir yere gönderilmesi gerekiyorsa bu `onStop`'ta yapılmalıdır.

### 5.6 onDestroy

`onDestroy` activity sonlanırken ya da bir konfigürasyon değişimi sırasında çağrılır. Hocaya göre bu metot ağırlıklı olarak sistem düzeyindeki aksiyonlar sonucu ani kapanmalarda alınacak hızlı önlemleri içerir.

> **Hocanın vurgusu:** `onDestroy` plansız kapanmalar, `onStop` planlı kapanmalar için kullanılmalıdır.

**Soru:** Planlı ve plansız kapanmaya örnek verir misiniz? Son uygulamalardan bir uygulamayı aniden kaydırıp kapatmak planlı mı, plansız mı? **Cevap:** Hoca bu ayrımın kendi tabiri olduğunu söyledi. Pilin bitmesi ve uygulamanın crash etmesi plansız kapanmadır. Bir activity'den başka bir activity'ye geçerken o activity'yi bilerek, isteyerek terk edersiniz; bu planlı bir kapanmadır. Uygulamayı elle tamamen kapatmak da planlı sayılabilir; bu durumda zaten `onStop` üzerinden `onDestroy`'a gidilir. Kısacası `onDestroy` kontrolü zor, acil durumlarda bilgi kaybını en aza indirmek için; `onStop` ise kapanmadan önce yapılması gereken işler (değiştirilen bilgileri bir yere yazmak gibi) için kullanılır.

## 6. Activity Durumu, Bellekten Atılma ve Arka Plan Servisleri

Slayttaki "Activity state and ejection from memory" tablosu (ekrandan, 01:15:00):

| Öldürülme olasılığı (Likelihood of being killed) | Process durumu | Activity durumu |
|---|---|---|
| Least | Foreground (having or about to get focus) | Created, Started, Resumed |
| More | Background (lost focus) | Paused |
| Most | Background (not visible) | Stopped |
|  | Empty | Destroyed |

Created, started ya da resumed durumundaki activity'nin öldürülme olasılığı çok düşüktür, çünkü kullanıcıyla süren bir etkileşim vardır ya da bu etkileşim her an gerçekleşebilir; activity ön plandadır. Paused durumunda activity arka plandadır ama hâlâ görünürdür; ihtiyaç durumunda öldürülme olasılığı bir tık artar. Stopped durumunda arka planda ve görünmezdir. Destroyed durumunda bütün bilgiler ortadan kalkmıştır ve process'e ait bir state kalmamıştır.

### 6.1 Arka planda çalışmaya devam eden işler

**Soru:** Bazı uygulamalar kapatılsa bile belli aralıklarla arka planda GPS kullanmaya devam ediyor. Bu, activity'nin destroy edilmemesinden mi kaynaklanıyor, yoksa başka bir katmanda mı gerçekleşiyor? **Cevap:** Arka planda çalışan servis türü bir yapı kullanılıyorsa activity aslında destroy edilir, ama servis çalışmaya devam eder. İkinci seçenek, activity'ye bind edilmiş bir servistir; activity kapanınca servis de kapanır. Bu yüzden servisin bir activity'ye bağlanıp bağlanmadığı önemlidir. Sürekli çalışıp konum bilgisi toplamak ve kaydetmek isteniyorsa servis, uygulama açılışında bir tuşa basılarak arka planda çalışır hale getirilir. Uygulamadan kapatmadan çıkıldıysa GPS bir noktaya kadar veri toplamaya devam eder; sonra kaynak sıkıntısı gibi sebeplerle işletim sistemi servisi otomatik kapatabilir. Servisler, activity'lerden önce ilk feda edilen bileşenlerdir.

**Soru:** Uygulamaların sürekli bildirim göndermesi, farklı bir katmanda sürekli veri alışverişi olduğunu mu gösteriyor? **Cevap:** Uygulamalar izlemek istedikleri değişimlere (pil seviyesinin düşmesi, cihazın fişe takılması, şarj moduna geçmesi gibi) kayıt (register) olur. Bu kayıt sayesinde uygulama kapalı olsa bile, örneğin bir SMS geldiğinde, bu bilgi arka planda alınıp işlenebilir. Bu, işletim sistemi düzeyinde kontrol edilen bir süreçtir.

## 7. UI Durumunun Korunması

Ekrandaki (UI) bilgilerin saklanması ve geri yüklenmesi gerekir. Activity'den tamamen ayrılınan durumlar slaytta şöyle sayılır (ekrandan, 01:25:00, slaytın üst kısmı "...completing some sort of 'finishing' activity (which is backed by Activity.finish())" ifadesiyle biter):

- back tuşuyla çıkmak,
- son uygulamalar (recents) ekranından activity'yi temizlemek,
- ayarlar ekranından uygulamayı kapatmak,
- kodda `Activity.finish()` metodunu çağırmak.

Bu adımlardan biri gerçekleştiğinde arayüzdeki bilgilerin kaydedilmesi gerekir. Hocanın örneği: bir oyunda 800 puandasınız ve ekranı döndürüyorsunuz. Döndürdüğünüz anda puanı kaybedersiniz. Kaybetmemek için ekran döndüğü anda puanı kaydetmeniz gerekir; bu da `Bundle` nesnesi üzerinde, saved instance state ile yapılır.

### 7.1 Üç seçenek: ViewModel, saved instance state, persistent storage

Slayttaki "Options for preserving UI state" tablosu (ekrandan, 01:25:00):

| | ViewModel | Saved instance state | Persistent storage |
|---|---|---|---|
| Storage location | in memory | serialized to disk | on disk or network |
| Survives configuration change | Yes | Yes | Yes |
| Survives system-initiated process death | No | Yes | Yes |
| Survives user complete activity dismissal/onFinish() | No | No | Yes |
| Data limitations | complex objects are fine, but space is limited by available memory | only for primitive types and simple, small objects such as String | only limited by disk space or cost / time of retrieval from the network resource |
| Read/write time | quick (memory access only) | slow (requires serialization/deserialization and disk access) | slow (requires disk access or network transaction) |

Hoca tabloyu şöyle yorumladı. ViewModel bilgiyi o anda bellekte tutar ve başka bir yere saklamaz. Saved instance state'te Bundle nesnesi serileştirilerek kalıcı belleğe yazılır. Persistent storage ise veriyi bilerek, isteyerek sakladığınız alandır.

Konfigürasyon değişiminde bilgileriniz ViewModel'de ise bellekte saklanabilir. Ama process sistem tarafından ortadan kaldırılırsa ViewModel'deki bilgiler korunamaz; bu durumda bilgiyi mutlaka Bundle ile saklayıp geri döndürmeniz gerekir. Activity'nin kullanıcı tarafından tamamen kapatılması durumunda ise bilgileri programcının kendisi (kalıcı depolamada) saklamalıdır.

Veri sınırları açısından ViewModel karmaşık nesneleri saklayabilir ama belli bir miktara kadar; her bilgiyi saklayabileceğine güvenilemez. Bundle ise tam tersine çok basit tipleri (integer, float, string gibi) saklar. Persistent storage'da alan yeterince büyük olduğu için resim gibi nesneler de saklanabilir. ViewModel bellekten okunduğu için çok hızlıdır; saved instance state ikincil belleğe erişim gerektirdiği için belli bir süre alır; persistent storage, özellikle ağ üzerinden yapılırsa daha da uzun sürebilir.

**Soru:** Buradaki ViewModel'in tasarım kalıplarında gördüğümüz modelle bir ilgisi var mı? **Cevap:** Hoca ilgisi olmadığını, burada arayüzde kullanılan EditText gibi yapılardan söz edildiğini söyledi.

> **Ders sonrası not:** Hoca ViewModel'in tasarım kalıplarıyla ilgisi olmadığını söyledi. Doğrusu büyük olasılıkla şudur: tablodaki ViewModel, Android Architecture Components'teki `ViewModel` sınıfıdır ve MVVM (Model-View-ViewModel) mimari kalıbının parçasıdır; UI ile ilgili veriyi konfigürasyon değişimlerinde bellekte tutar.

## 8. Sayaç Örneği: onSaveInstanceState ve onRestoreInstanceState

Slayttaki kod ve emülatör görüntüsü (ekrandan, 01:30:00). Emülatördeki uygulamanın adı `AndroidSaveRestoreInstance`'tır; ekranda "Username" ve "Phone number" ipuçlu iki EditText, bir sayaç (`0`) ve "COUNT UP" butonu vardır.

```java
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button button;
    TextView textView;
    int counter;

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
}
```

**Soru:** Bu kod ne yapıyor? Bir öğrenci, telefon numarası girilince sayının arttığını tahmin etti; hoca bunun öyle olmadığını söyledi. Sohbetten bir öğrenci butona basıldıkça sayacın arttığını, bir diğeri sayacın ekrana yazdırıldığını yazdı. **Cevap:** Doğru: butona her basıldığında sayaç bir artar ve ekrana yazılır.

Hoca kodu adım adım şöyle açıkladı:

- `MainActivity` içinde üç metot vardır: `onCreate`, `onSaveInstanceState` ve `onRestoreInstanceState`.
- `setContentView` activity'ye kıyafetini giydirir.
- Hemen ardından gelen `if (savedInstanceState != null)` bloğu, daha önce kaydedilmiş mesajı ve sayacı alır: Bundle varsa ve içi doluysa `getString` ile içine konan mesaj alınıp Toast ile gösterilir, `getInt` ile sayacın değeri alınıp `counter` değişkenine yazılır.
- Bundle'daki bilgi iki yolla alınabilir: `onRestoreInstanceState`'i yazıp sistemin onu otomatik çağırmasını beklemek ya da `onCreate` içinde null kontrolü yapmak. İkisini birden yapmak gerekmez.
- Mutlaka yazılması gereken metot `onSaveInstanceState`'tir; crash ya da konfigürasyon değişimi durumunda bilgilerin garanti altına alınması için ilgili değerler burada saklanır. Burada `putString` ile mesaj, `putInt` ile sayaç yazılır.
- `onRestoreInstanceState`'te `getInt` ile Bundle'dan değer alınıp değişkene yazılır ve bir Toast mesajı gösterilir.

### 8.1 findViewById

**Soru:** `button = findViewById(R.id.button);` ne yapıyor? **Cevap (öğrenci):** Arayüzde oluşturulan butonu burada tanımlanan butona bağlıyor. Hoca bunun basit ama çok önemli bir nokta olduğunu vurguladı: XML dosyasında verilen isimler Java tarafındaki değişkenlerle bu şekilde ilişkilendirilir. XML'de bileşenin id'si `button` ise `R.id.button` alınır ve Java'daki `button` değişkeni artık onu temsil eder. Aynısı `TextView` için de geçerlidir. Önce ilişkilendirme yapılır, sonra Bundle'da bir değer varsa TextView o değerle set edilir. Örneğin sayaç 15'e gelmişken uygulama crash olursa, tekrar açıldığında sayım kaldığı yerden devam eder.

Bir öğrencinin sorusu üzerine `R` yeniden açıklandı: `R`, sistem tarafından üretilen (generate edilen) ve bütün bileşenlerin, resource dosyalarının id'lerini sayısal olarak tutan bir dosyadır. Bu id'ler sayesinde koddaki değişkenler kaynaklarla ilişkilendirilir. `findViewById` ile XML'deki butonun id'si Java'daki butonla eşleştikten sonra yapılan bütün değişiklikler ekrana otomatik yansır.

### 8.2 Anonim sınıf ve onClick

**Soru:** `button.setOnClickListener` ne yapıyor ve burada kullanılan sınıf türüne ne denir? **Cevap:** Butona tıklanması durumunda yapılacak aksiyonu belirtir. `new View.OnClickListener() {...}` bir anonim sınıftır (bir öğrenci doğru cevabı verdi). Anonim olmasının sebebi bir daha kullanılmayacak olmasıdır; sınıfın içinde `onClick` metodu implemente edilir. Butona görev atamanın bir başka yolu, XML dosyasında bileşenin `android:onClick` özelliğine ilgili metodun adını yazmaktır. Birinde Java içinde, diğerinde XML'de tanımlama yapılır; ikisi de kullanılabilir. `onClick` her seferinde değeri alır, bir artırır ve tekrar set eder.

### 8.3 Parametre adları ve import

**Soru:** Bu metotlardaki Bundle parametresinin adı önemli mi? **Cevap:** Hayır. Parametreye `savedInstanceState` de diyebilirsiniz, `A` da; önemli olan nesnenin tipinin `Bundle` olmasıdır. Metotların adları önemlidir, parametre adı önemsizdir. Nitekim `onSaveInstanceState`'e aktarılan parametrenin adı (`outState`) farklıdır. Yine de `savedInstanceState` adı ortak bir alışkanlık olarak kullanılır.

**Soru:** `Button`, `TextView`, `Toast` için ayrı ayrı import yazmak yerine `android.widget.*` yazmanın sakıncası nedir? **Cevap (öğrenci):** Widget'ın içindeki her şey, kullanmadıklarımız da import edilir. Hoca bunun genelde önemsenmeyen ama kodun ve paketin şişmesine yol açan bir nokta olduğunu, kullanılmayacak kısımları import etmenin doğru olmadığını söyledi.

## 9. Layout XML ve EditText Öznitelikleri

Hoca `MainActivity` ile ilişkili `activity_main` XML'ini gösterdi. Yukarıdaki TextView ve Button'a ek olarak EditText'ler vardır. EditText düzenlenebilir metin, TextView ise bilginin yalnız pasif olarak gösterildiği görünümdür.

- Kritik olan bileşenlere id verilmesidir. Id verirken `@+id/isim` yazılır; `@+id/` tanımlama anlamına gelir.
- Yalnız `@` kullanılırsa referans vermek anlamına gelir; geçen hafta `@string/...` ile string XML'deki bir isme referans verilmişti.
- `layout_width`, `layout_height`, `textSize` gibi öznitelikler UI bileşenlerinin özellikleridir.

**Soru:** `hint` neyi söyler? **Cevap (öğrenci):** EditText'in içinde yazan, kullanıcı yazmaya başlayınca kaybolan ifadedir. Kullanıcıya, yanına ek bir etiket koymadan, oraya hangi bilginin yazılacağını gösterir (ör. kullanıcı adı, telefon).

**Soru:** `inputType="phone"` ne yapar? **Cevap (öğrenci):** Girişin telefona özgü olduğunu belirtir; uygun biçimde girilmesini sağlar ve metin girilmesini engeller. Hoca ekledi: e-posta, parola, telefon gibi belli tipteki bilgileri alırken EditText'e özel bir `inputType` verilerek otomatik kontrol yapılabilir; uygun girilmezse sistem hata üretir, böylece ayrıca kontrol kodu yazmak gerekmez.

**Soru:** Kendi giriş tiplerimizi oluşturabilir miyiz? Örneğin Türkiye için +90, Amerika için +1 ile başlayan farklı telefon biçimlerini destekleyen bir tip? **Cevap:** Hoca XML içinde yeni bir input type ekleme imkânı olduğunu sanmadığını, ama bu tür kontrollerin kod tarafında yazılabileceğini söyledi.

## 10. Android Studio'ya Giriş

Aradan sonra slaytlar bırakılıp Android Studio açıldı. Bir sonraki başlık olan "Interacting with other apps" (bir uygulamanın başka uygulamalarla ve uygulama içi activity'lerin birbirleriyle haberleşmesi) sonraki haftaya bırakıldı. Hoca önce önceki yıllardan bir öğrencinin hazırladığı, çok sayıda activity içeren bir projeyi açtı.

Hoca Android Studio'nun yavaş açılmasının nedenini de açıkladı. **Soru:** Bu yavaşlık dosya bütünlüğünü korumak için mi? **Cevap:** Yalnız bunun için değil; açılan projenin derlenebilmesi için Gradle sürümünün uyumlu olup olmadığı, gerekli API'lerin yüklü olup olmadığı gibi sürüm kontrolleri yapılır. Ayrıca açılışta yalnız kod ekranı değil, debugger ve analyzer araçları da aynı anda etkinleşir.

Ekran donduğunda bir öğrenci, telefonun sürekli log gönderdiği için bağlantıyı yavaşlatabileceğini, telefonun çıkarılmasını önerdi. Telefon ekranını bilgisayara yansıtmak için hoca Vysor (V-Y-S-O-R) uygulamasını önerdi.

### 10.1 Yeni proje

New Project dendiğinde telefon ve tablet, Wear OS, Android TV, Automotive ve Android Things seçenekleri çıkar. Telefon ve tablet şablonları:

- Basic Activity: artı (+) ile işlem yapmak için bir buton içerir.
- Bottom Navigation Activity: activity'yi alttaki sekmelerle getirir.
- Empty Activity: genelde bu seçilir.
- Fullscreen Activity: üzerinde çok işlem yapılmayacak büyük bir görseli göstermek için. <!-- BELİRSİZ: altyazıda "Shared Screen Activity" geçiyor; Fullscreen Activity olduğu tahmin edildi. -->
- Google reklamları ve haritalar için hazır activity'ler.
- Login Activity: eskiden yoktu, artık var.
- Navigation'ı doğrudan ekleyen activity'ler.

Empty Activity seçildikten sonra "Configure Your Project" ekranında (ekrandan, 02:00:00) şu alanlar doldurulur: Name (uygulama adı), Package name, Save location, Language (Java/Kotlin) ve Minimum SDK. Paket adı için `tr.edu.yildiz...` gibi bir yapı tercih edilebilir. Minimum SDK, uygulamanın en az hangi cihazlarda çalışacağını belirler ve doğrudan manifest'e yazılır. Seçim değiştikçe yaklaşık kaç cihaza erişilebileceği görülür. Karede API 26 (Android 8.0 Oreo) seçiliyken "Your app will run on approximately 60.8% of devices" yazar. Hocanın sözlü verdiği diğer oranlar: Android 10 seçilirse cihazların %8'i, 9 seçilirse %40'ı (hocaya göre hâlâ düşük), 8.1'de %53'ü (tatminkâr), 8'de %60'ı, 7'de %73'ü, 6'da %85'i. Bu oranlar, hâlâ çok eski API'leri kullanan ciddi sayıda cihaz olduğunu gösterir. Derste API 26 seçildi. "Use legacy android.support libraries" seçeneği isteğe bağlıdır.

Proje için ayrı bir klasör yaratılması gerekir; hoca varsayılan olarak masaüstünü seçtiği için oradaki başka dosyaları da projede gördü. Kendine özel bir klasör yaratılsa başka dosya görünmezdi. Projede hazır olarak bir activity ve varsayılan kütüphaneler gelir.

### 10.2 Manifest

Proje yapısında `manifests` klasörünün içinde manifest dosyası bulunur. İçinde:

- uygulamanın kullandığı izinler (`uses-permission`; karede konum izinleri görünür, ekrandan, 02:05:00),
- `application` altında uygulamanın ikonu (`mipmap` içine konan ikonla uygulama telefonda anlamlı görünür) ve uygulamanın adı; yani ana ekranda görünen uygulama bilgileri,
- bütün activity'ler.

> **Hocanın vurgusu:** Bütün activity'leri manifest'e koymanız gerekiyor. Bir activity'niz mutlaka main activity olmak zorunda; adının "Main" olması gerekmez ama action'ı `MAIN` olmak zorunda. `LAUNCHER` kategorisi bunun ana activity olduğunu belirler, onu da mutlaka koymalısınız.

Diğer activity'lerin altında yapabildikleri işleri bildiren intent'ler vardır (karede `SEND` ve `SENDTO` eylemleri görünür).

**Soru:** Android manifest dışında projeye ait başka bir manifest var mı? Klasörün adı "manifests" diye çoğul. **Cevap:** Hoca bugüne kadar hep tek bir manifest dosyasıyla karşılaştığını, projeye özel ayrı bir manifest tanımlanıp tanımlanamayacağını bilmediğini söyledi. Android için temel olarak tek bir manifest tanımlanır ve onu tanımlamak zorunludur.

### 10.3 Java kaynakları

`java` klasöründe yazılan activity'ler görünür. `MainActivity` bir activity türünden türetilir. Önce kullanılacak UI bileşenleri ve değişkenler tanımlanır, sonra `onCreate` gelir, ardından programcının kendi metotları. Hoca örnek projedeki `defineVariables` metoduna dikkat çekti: bu metot, layout'taki `username` ile koddaki `username` değişkenini ilişkilendirir; yani daha önce anlatılan `findViewById` ilişkilendirmesini toplu yapar.

### 10.4 Layout editörü ve palette

`res/layout` altında `activity_main.xml` açılır. Üç görünüm vardır: Design, Code ve ikisini birlikte gösteren Split (ekrandan, 02:10:00).

Layout türleri:

- ConstraintLayout: bileşenler birbirine göre konumlandırılır; material design'a daha yakın bir tasarım verir ve farklı boyuttaki cihazlara geçişte işe yarar.
- LinearLayout: yatay (horizontal) ya da dikey (vertical) hizalama; çok sık kullanılır.
- FrameLayout: iç içe çerçeveler.
- TableLayout: bileşenleri tablo hücrelerine yerleştirme.

Layout'lar UI bileşenlerinin belli bir hizada durmasını sağladığı için önemlidir.

Palette'teki bileşenler (palet burada renk paleti değil, UI bileşenlerini saklayan bir yapıdır):

- Text: TextView ve farklı EditText türleri (düz metin, parola, e-posta, saat, tarih). Sürükleyip bırakılabilir, sonra kodda değiştirilebilir. Örnek projede EditText için `hint` olarak "kullanıcı adı", `inputType` olarak `textPersonName` verilmiştir.
- Buttons: normal Button, ImageButton (daha düzgün bir görünüm için), CheckBox, RadioGroup, Switch, FloatingActionButton (arka plandaki görselden bağımsız olarak öne yerleştirilen artı butonu).
- Widgets: SeekBar (müzik sesi ya da renk ayarı için sağa sola kaydırma), ProgressBar (yükleme durumunu yuvarlak ya da yatay çubukla gösterme), RatingBar (üç, üç buçuk, dört yıldız gibi puanlama), resim, web sayfası ya da video gösteren view'lar, SearchView (uygulama içinde arama), CalendarView.
- Containers: ayrı bir konu; derste ağırlıklı olarak RecyclerView kullanılacak. RecyclerView şehir, yemek ya da menü listesi gibi bilgileri ekranda öğe öğe gösterir; tasarımı kendiniz yapabilir ya da hazır tasarım kullanabilirsiniz.
- Ayrıca bar'lar, ScrollView ve Spinner (ör. doğum tarihi girişi için; CalendarView da kullanılabilir).

**Soru:** ImageButton kullanıldığında farklı dil seçenekleri için görseli komple değiştirmek mi gerekir? Üzerinde butonun yazısı olur mu? **Cevap:** ImageButton'a istediğiniz bir resim eklenir ve resmin boyutu kadar bir buton oluşur. Yazıyı siz yazmazsanız olmayabilir; butonun ne iş yaptığını yazmak ya da yalnız resim koymak size kalmış. Ama yalnız resim olursa okuyan biri butonun ne yaptığını anlamayabilir.

**Soru:** Bu bileşenlere ek olarak internetten bulunan özel (custom) paketler nasıl kullanılır? **Cevap:** Import edilmeleri gerekir. Hoca kendisinin kullanmadığını, ama bir sakıncasını söyleyebileceğini belirtti: bileşenin her cihazdaki görünümü istediğiniz standartta olmayabilir. Kütüphane kullanılıyorsa gerçekten onay almış olmasına dikkat edilmelidir. Derste buradaki bileşenlerden fazlası beklenmez, ama kendini geliştirmek için ek kütüphane kullanmak isteyenlere kapalı değildir; yeter ki emek kendilerine ait olsun.

### 10.5 Kaynaklar ve R

- `res/drawable`: uygulamada yer alması istenen resimler eklenir. XML formatında da, PNG/JPEG formatında da eklenebilir; farklı çözünürlükler için ikonlar konabilir.
- `mipmap`: farklı çözünürlükler için ikonlar; ikonlar çözünürlüğüne uygun telefonlara dağıtılır.
- `values/strings.xml`: `app_name` gibi uygulamadaki bütün metinler buradan yönetilir (örnek projede uygulama adı "mobil programlama" olarak tanımlıdır).
- `colors.xml`: renk tanımları buradan yönetilir.
- Daha önce söz edilen generated yapı içinde `R` dosyası saklanır.

**Soru:** Uygulama içinde dil değişikliği yapınca veriler nasıl alınacak, `strings.xml` mi kullanılmalı? **Cevap:** Kullanıcıya dil değişikliğinin yapılacağı bir ayarlar ekranı sunulur. Değişiklik yapıldığında kod arka planda otomatik olarak Türkçeye başvuran noktalarda artık İngilizceye başvurmalıdır. Hoca bunu birkaç ders sonra örnek olarak göstereceklerini söyledi.

### 10.6 New menüsü ve araçlar

Proje üzerinden New menüsüyle şunlar eklenebilir: Kotlin/Java dosyası ya da sınıfı, C++ dosyası, yeni activity (kod yazarken yeni bir activity gerekirse), fragment'lar, farklı klasörler, Custom View (kendi UI bileşenini tasarlayıp ekleme; üçüncü parti kütüphaneler ayrı), arka planda çalışacak servis kodu, layout XML, uygulama widget'ları, otomotiv, medya servisleri ve mesajlaşma servisleriyle ilgili bileşenler. Tools menüsündeki AVD Manager ile Android Virtual Device tanımlanır (Create Virtual Device).

Hoca layout'u sürükle bırak yerine XML'i yazarak tasarlamayı önerdi: LinearLayout, GridLayout, TableLayout yapılarını öğrenmek, XML'deki özniteliklerin ne olduğuna bakmak ve bileşenleri iç içe yazarak tasarım yapmak. ConstraintLayout güzel olur ama başta uğraştırabileceği için onunla başlamamak önerildi. Uygulamanın çalışıp çalışmadığını görmek için log mesajları yazdırılabilir.

## 11. Login Ekranı Alıştırması ve Uygulama Soruları

### 11.1 Alıştırmanın tanımı

Hoca öğrencilerden derste bir login ekranı tasarlamalarını istedi:

- Kullanıcı adı olarak e-posta alınacak; buna uygun bir EditText oluşturulacak ve hint olarak örnek bir e-posta adresi (`example@example.com` gibi) yazılacak.
- Parola için ayrı bir EditText olacak.
- Bir Login butonu ve bir Sign Up butonu olacak. Sonraki adımda sign up için ayrı bir ekran tasarlanacak.
- Her kullanıcı için `drawable`'a farklı bir resim eklenecek; giriş yapan kişi kendi resmini görebilmeli.
- Kullanıcıların ad ve soyadı da saklanacak.
- Üç hatalı denemeden sonra Login butonu (Sign Up değil) devre dışı bırakılacak; dördüncü denemeye kapalı olacak.

**Soru:** Kullanıcı adları ve parolalar nerede saklanacak? Öğrenciler SharedPreferences, SQL tarzı yerel bir veritabanı ve dosya önerdi; hoca hepsinin olabileceğini söyledi. Bir öğrenci liste oluşturmayı önerdi. **Cevap:** En kolayı bir `ArrayList` kullanmaktır. Bir sınıf yaratılır; içinde kullanıcı adı ve parola bilgisi, getter ve setter'lar olur. Hoca bunun gerçekçi bir çözüm olmadığını, bir ısınma turu olduğunu belirtti. Model-View-Controller konuşulurken verinin saklandığı kısma model denmişti; bunun için bir sınıfa ihtiyaç vardır. Activity başladığında liste, bu sınıftan oluşturulan nesnelerle statik olarak kodun içine gömülür. İlerleyen haftalarda dosya işlemleri anlatılınca kullanıcı adı ve parolalar dosyadan çekilip eşleşme kontrol edilecek; daha sonra veritabanına ve Firebase'e geçilecek. Sign up kısmında yeni bir kişi eklemek için yine getter/setter kullanılarak modele (person, people, student, adı ne verilirse) yeni kayıt ekleyen bir activity ekranı tasarlanacak.

### 11.2 Ekranda gösterilen örnek kod

Hoca, önceki yıllardan bir öğrenci projesindeki login activity'sini gösterdi (ekrandan, 02:40:00):

```java
public class MainActivity extends AppCompatActivity {

    EditText username ;
    EditText password ;
    TextView textMessage;
    Button buton_sign;
    ArrayList<Person> persons;
    Integer attempt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        defineVariables();
        defineListeners();
    }

    private void cleanTextBoxes(){
        username.setText("");
        password.setText("");
    }

    private boolean checkPerson(){
        for(Person aPerson : persons){
            if( username.getText().toString().equals(aPerson.getUserName())
                    && password.getText().toString().equals((aPerson.getPassword())))
                return true;
        }
        return false;
    }

    public void defineVariables(){
        attempt=0;
        persons = Person.getPersonsList();
        username = (EditText) findViewById(R.id.username);
        password = (EditText) findViewById(R.id.password);
        buton_sign = (Button) findViewById(R.id.button_sign);
        textMessage = (TextView) findViewById(R.id.textMessage);
        ...
```

Hoca kodu şöyle anlattı: username ve password bileşenleri tanımlanır ve `findViewById` ile ilişkilendirilir. Layout dosyasında iki EditText, bir Login butonu ve bir Sign Up butonu bulunmalıdır. Örnekte bir `Person` sınıfı yaratılmış ve kullanıcı adı, parola, fotoğraf id'si kullanılmıştır. Aynı sınıfta bir metotla kişiler eklenir ve kişilerin resimleri de buraya konur; bu seçeneklerden biridir, farklı yaklaşımlar da uygulanabilir. Getter ve setter'ları Android Studio otomatik oluşturabilir.

Kullanıcıyı bilgilendirmenin en kolay yolu Toast mesajıdır: `Toast.makeText(...)` ile içine parametreler gönderilir, ardından `show()` ile ekrana yazdırılır. Böylece çok sayıda hatalı deneme yapıldığı belli bir süre ekranda gösterilir. Gösterilen projede öğrenci, hatalı denemelerden sonra `finish()` çağırarak activity'yi kapatmayı tercih etmişti; derste istenen ise Login butonunun devre dışı bırakılmasıdır.

**Soru:** Hazır Login Activity şablonunu kullanabilir miyiz? **Cevap:** Hoca tercih etmediğini, özellikle daha önce hiç yapmamış olanların bu basit işi kendilerinin yazmasını istediğini söyledi; hazır şablon dört beş önceden doldurulmuş sınıf getirir. İlerleyen zamanlarda hazır bileşenler çok daha fazla kullanılacak.

### 11.3 Ders sonundaki uygulama soruları

**Soru:** Paket adı rakamla başlayamıyor; farklı bir şey verebilir miyiz? **Cevap:** Evet, doğru; paket adı rakamla başlayamaz, bunun yerine ad ve soyad kullanılabilir. Paket adı sonradan da değiştirilebilir (yeniden adlandırırken "apply to all" seçilerek).

**Soru:** Login'e basınca kullanıcının bilgileri farklı bir pencerede mi gelecek? **Cevap:** Önce kullanıcı adı ve parolanın doğru olup olmadığı kontrol edilir. Doğruysa bir sonraki pencerede kullanıcı adı ve kişinin resmi gösterilecek; bu kısım bir sonraki haftanın konusudur.

**Soru:** Kullanıcılar yerelde mi kaydedilecek, uygulama kapanınca silinecek mi? **Cevap:** Kapanınca silinecek; uygulama her çalıştığında liste yeniden yaratılacak. Dosya işlemleri henüz anlatılmadığı için ilk etapta böyle başlanıyor.

**Soru:** Cihazı bağlarken adb ile ilgili bir hata alıyorum. **Cevap:** adb sürecini öldürdükten (kill) sonra Android Studio'yu yeniden başlatıp tekrar denemek önerildi; öğrenci bu şekilde sorunun çözüldüğünü bildirdi.

**Soru:** SharedPreferences'a kaydettiğim veriyi ikinci sayfaya nasıl göndereceğim? **Cevap:** Intent üzerinden: `putExtra` ile veri intent'in içine konur, diğer sayfada `getExtra` ile gelen intent'ten bilgi alınıp TextView'a yazılır.

**Soru:** İçinde CardView olan bir RecyclerView'u popup olarak göstermek istiyorum ama boş geliyor. **Cevap:** RecyclerView'daki öğeler ayrı bir layout (ör. CardView yapısında) olarak tasarlanır ve her öğe bu layout'tan inflate edilir. Böylece öğe istenen düzende (LinearLayout ya da CardView) gösterilir. Hoca bunu bir kâğıda çizim yapmaya benzetti: sola bir TextView, altına bir başka TextView, yanına iki TextView yüksekliğinde bir fotoğraf yerleştirdiğinizi düşünün; yapılacak tek şey bunu XML olarak kodlamaktır.

**Soru:** Her sayfada her butona basıldığında intent ile veri göndermek uzun bir programda sıkıntılı değil mi? **Cevap:** Taşınan veri miktarına bağlıdır. Burada büyük veriler değil, ilkel tipteki veriler taşınıyor. Daha büyük veriyle çalışılacaksa ilgili sayfaya geçildiğinde o sayfa bilgiyi merkezi bir noktadan (dosya, SQLite ya da ağ) indirmelidir; her şeyin intent ile sayfadan sayfaya taşınması beklenmez.

**Soru:** Farklı sayfalar için yeni activity mi oluşturalım, fragment mı? **Cevap:** Fragment biraz daha karışıktır; önce activity'ler arası haberleşme çözülsün, fragment'a sonra bakılacak.

**Soru:** Cihaz bağlıyken "Run app" ile "Apply Changes and Restart Activity" arasındaki fark ne? **Cevap:** "Run app" her şeyi yeniden derleyip Gradle sürecini baştan yapmak demektir. Diğer seçenek, tek bir activity'de yapılan değişikliği derleyip kontrol etmenizi sağlar.

Hoca bir sonraki derse hazırlık için intent konusunun incelenmesini istedi: explicit intent nedir, iki activity arasında veri nasıl taşınır, implicit intent ile bir görev havuza gönderildiğinde ona hangi uygulamalar talip olabilir, bir uygulamanın bir göreve talip olması için ne yapılması gerekir. Örnek: haritada bir yer görmek istediğinizde Google Maps, Yandex gibi uygulamalar seçenek olarak gelir; kendi harita uygulamanızın da bu seçenekler arasında çıkması için hangi ayarların yapılması gerektiğine bakılmalıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:28:51): Hangi durumlarda `onPause`, hangi durumlarda `onStop` çalışır?

> **Çözüm (derste verildi):** Activity kısmen görünür kaldığında (gelen telefon çağrısı, bildirim, dialog kutusu, düşük pil uyarısı) `onPause` çalışır. Activity tamamen görünmez olduğunda, örneğin home tuşuna basıldığında, `onStop` çalışır. Back tuşu ya da son uygulamalar listesinden kapatma ise `onDestroy`'a götürür.

**Soru 2** (derste sözlü, 00:30:52): `onPause` ile `onStop` neden ayrı tasarlanmıştır?

> **Çözüm (derste verildi):** `onPause`'ta kullanıcının kısa sürede geri dönmesi beklenir, `onStop`'ta dönüş zamanı belli değildir. Android kaynak yönetimini buna göre yapar: kaynak sıkışınca `onStop`'taki activity servislerden sonra ilk feda edilenlerdendir, `onPause`'taki activity ise en son feda edilenlerdendir.

**Soru 3** (derste sözlü, 00:38:23): Back tuşu dışında hangi durumlarda `onDestroy` çalışır?

> **Çözüm (derste verildi):** Son uygulamalar listesinden kaydırarak kapatma, ayarlardan zorla durdurma, uygulamayı kaldırma ya da güncelleme, ekranı döndürme (konfigürasyon değişimi), RAM yetersizliği, pilin bitmesi, crash ve programcının `finish()` çağırması derste sayıldı. Ders sonrası not: büyük olasılıkla process'in sistemce öldürülmesi ve crash durumlarında `onDestroy`'un çağrılması garanti değildir.

**Soru 4** (ekrandan, 01:10:00): `onStop` slaytındaki "You should also use onStop() to perform relatively CPU-intensive shutdown operations" ifadesi neyi kastediyor?

> **Çözüm (derste verildi):** Kapanışta yapılacak iş çoksa (veriyi bir yere yazmak, bilgiyi bir yere göndermek) bu işler `onStop`'ta yapılmalı, sonra `onDestroy`'a geçilmelidir. Bütün yük `onDestroy`'a bırakılırsa bir sorun çıktığında bilgi kaybı olasılığı artar.

**Soru 5** (ekrandan, 01:30:00): Bölüm 8'deki sayaç kodu ne yapar? `MainActivity` içinde kaç metot vardır?

> **Çözüm (derste verildi):** Butona her basıldığında TextView'daki sayı bir artırılıp yeniden yazılır. Üç metot vardır: `onCreate`, `onSaveInstanceState`, `onRestoreInstanceState`. `onSaveInstanceState` sayacı ve bir mesajı Bundle'a yazar; activity yeniden yaratıldığında `onCreate` içindeki null kontrolü ya da `onRestoreInstanceState` ile sayaç geri yüklenir.

**Soru 6** (derste sözlü, 01:31:17): `button.setOnClickListener(new View.OnClickListener() {...})` içinde kullanılan sınıf türüne ne denir, neden kullanılır?

> **Çözüm (derste verildi):** Anonim sınıf. Bir daha kullanılmayacağı için ad verilmeden yaratılır ve içinde `onClick` implemente edilir. Alternatif olarak XML'de `android:onClick` özelliğine metot adı yazılabilir.

**Soru 7** (derste sözlü, 01:35:43): `android.widget.*` biçiminde toplu import yapmanın sakıncası nedir?

> **Çözüm (derste verildi):** Paketteki kullanılmayan bütün sınıflar da import edilir; bu, kodun ve paketin gereksiz yere şişmesine yol açar.

**Soru 8** (derste sözlü, 01:37:03): Layout XML'de `@+id/isim` ile yalnız `@` kullanmak arasındaki fark nedir? `hint` ve `inputType="phone"` ne işe yarar?

> **Çözüm (derste verildi):** `@+id/` yeni bir id tanımlar; `@` var olan bir kaynağa (ör. `@string/...`) referans verir. `hint`, kullanıcı yazmaya başlayınca kaybolan yol gösterici metindir. `inputType="phone"` girişin telefon numarası biçiminde olmasını sağlar ve metin girişini engeller; uygun olmayan giriş için sistem hata üretir.

**Soru 9** (derste sözlü, 02:23:57): Login ekranındaki kullanıcı adı ve parolalar nerede saklanabilir?

> **Çözüm (derste verildi):** SharedPreferences, yerel bir SQL veritabanı ya da dosya kullanılabilir. Başlangıç için en kolayı, kullanıcı adı, parola ve resim id'si içeren bir model sınıfından oluşturulan nesneleri bir `ArrayList`'e statik olarak eklemektir.

## Dersin Toparlaması

Bu derste Android'in temel bileşeni olan activity ayrıntılı olarak ele alındı. Activity'nin uygulamaya giriş noktası olduğu, manifest'te tanımlanması gerektiği ve intent filter ile hangi işleri yapabildiğini bildirdiği görüldü. Yaşam döngüsündeki altı temel callback (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`) ve `onRestart`, hangi kullanıcı eylemlerinin hangi duruma götürdüğü (bildirim ve çağrı `onPause`, home `onStop`, back ve döndürme `onDestroy`) ve bu durumların Android'in bellekten atma önceliğini nasıl belirlediği tartışıldı. Programcının bu callback'lerde kaynakları serbest bırakmak, durumu kaydetmek ve log tutmakla sorumlu olduğu vurgulandı. UI durumunu korumak için ViewModel, saved instance state ve persistent storage karşılaştırıldı; sayaç örneğiyle Bundle üzerinden kaydetme ve geri yükleme kod düzeyinde incelendi.

İkinci bölümde Android Studio'da proje oluşturma, minimum SDK seçimi, manifest, kaynak klasörleri, `R` sınıfı, layout editörü ve palette tanıtıldı. Ders, model sınıfı ve `ArrayList` ile kullanıcıları tutan bir login ekranı alıştırmasıyla bitti. Bir sonraki derste intent'ler (explicit ve implicit), activity'ler arası geçiş ve veri taşıma işlenecek; login ekranından kullanıcı bilgilerini gösteren ikinci ekrana geçiş bu konuyla kurulacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
