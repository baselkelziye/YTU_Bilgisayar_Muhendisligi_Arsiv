# Ders 12 Genişletilmiş Notu: Android Sensör Framework'ü, Sensör Raporlama Modları ve Broadcast Receiver'lar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sensörlere Genel Bakış
- 2. Sensör Framework'ü
- 3. Sensörleri Listeleme, Seçme ve Özelliklerini Okuma
- 4. Sensör Olaylarını Dinlemek: onSensorChanged ve onAccuracyChanged
- 5. Raporlama Modları
- 6. Kayıt, Kayıt Silme ve Manifest'te Donanım Gereksinimi
- 7. Hareket, Pozisyon ve Çevresel Sensörler
- 8. Sensör Kavramının Genişletilmesi: Soru-Cevaplar
- 9. Android Studio'da Sensör Kodu İncelemesi
- 10. Uygulama: Sensör Listesi, Eğim ve Yakınlık
- 11. Broadcast Receiver'lar
- 12. Receiver Tanımlamanın İki Yolu
- 13. Broadcast Göndermek
- 14. Receiver Üzerinden Servis Başlatma ve Örnek Senaryolar
- 15. İzinlerle Broadcast'i Kısıtlamak
- 16. AlarmManager ve PendingIntent Alıştırması
- 17. Sticky Broadcast'ler ve Sürüm Değişiklikleri
- 18. Broadcast Receiver Alternatifleri ve Son Sorular

## 1. Sensörlere Genel Bakış

Dersin ilk bölümü bir önceki hafta giriş yapılan sensör konusunun devamıdır; ikinci bölüm broadcast receiver'lara ayrıldı. Hoca, insanın beş duyusuna benzer biçimde akıllı telefon ve akıllı saatteki sensörlerin artık bu cihazların "gözü kulağı" olduğunu söyledi. Bugünkü sensörlerle bazı ölçümler insandan daha hassas yapılabiliyor: düşme tespiti, adım hesabı ya da sıcaklık ölçümü için cihazlardaki küçük sensörler oldukça yeterli. Yine de kendi sınıfındaki büyük, profesyonel ivmeölçer ya da jiroskoplar daha ayrıntılı ölçüm yapar; ama bu ayrıntı çoğu uygulamada gerekmez.

Programlama açısından ilk bilinmesi gereken, cihazda hangi sensörlerin bulunduğudur. Aynı program farklı cihazlarda çalıştırıldığında farklı sensörlerle karşılaşılır. Her sensörün ölçebildiği aralık (range), çözünürlüğü (resolution) ve harcadığı güç farklıdır. Bu yüzden özellikle arka planda sık değer okunan sensörlerde program her telefonun özelliklerini gözeterek yazılmalıdır.

Daha önce sayılan sensörler hatırlatıldı: ivmeölçer, jiroskop, ışık sensörü, doğrusal ivmeölçer, manyetometre, basınç, nem ve sıcaklık sensörü. Sensörler donanımsal ya da yazılımsal olabilir. Yazılımsal sensörler donanım sensörlerinden alınan değerlerle hesaplanır. Örneğin doğrusal ivmeölçer cihazda yazılımsal olarak bulunuyorsa, değeri kabaca normal ivmeölçerden alınan değerden yerçekimi ivmesinin çıkarılmasıyla elde edilir.

## 2. Sensör Framework'ü

Ön yüzde çalışan bir uygulama da arka planda çalışan bir servis de sensör değerlerini sensör framework'ü üzerinden okur. Framework'ün dört temel parçası vardır (ekrandan, 00:15:00):

- **SensorManager:** Sensörlere erişmek ve onları listelemek, sensör olay dinleyicilerini kaydetmek ve kaydını silmek, oryantasyon bilgisi almak için metotlar sunar. Ayrıca sensör doğruluğunu bildirmek, veri toplama hızını ayarlamak ve sensörleri kalibre etmek için sabitler içerir.
- **Sensor:** Bir sensörün yeteneklerini öğrenmeye yarayan metotları içeren sınıftır.
- **SensorEvent:** Sensör veri ürettiğinde oluşan nesnedir. Ham sensör verisini, olayı üreten sensörün tipini, verinin doğruluğunu ve olayın zaman damgasını taşır. Her sensör farklı türde olay üretir.
- **SensorEventListener:** Olay güdümlü programlamadaki dinleyicilerin karşılığıdır. Sensör değeri değiştiğinde ya da ölçüm doğruluğu değiştiğinde çağrılan iki geri çağırma metodu tanımlar. Bu dinleyici mutlaka etkinleştirilmelidir.

## 3. Sensörleri Listeleme, Seçme ve Özelliklerini Okuma

İlk adım bir `SensorManager` nesnesi oluşturmaktır. Bu nesneye sensör servisinden hizmet alınacağı `getSystemService(Context.SENSOR_SERVICE)` ile söylenir. Ardından cihazdaki sensörleri listelemek için `getSensorList` çağrılır: `Sensor.TYPE_ALL` tüm sensörleri, `Sensor.TYPE_ACCELEROMETER` ya da manyetometre tipi gibi bir değer yalnız o tipteki sensörleri döndürür.

Bir cihazda aynı tipten birden fazla sensör olabilir. Bunun nedenleri arasında daha çok ve daha az enerji harcayan sensörlerin birlikte bulunması ya da biri bozulduğunda diğerinin devreye girmesi sayılabilir. İhtiyaç duyulan sensörün cihazda olup olmadığı `getDefaultSensor(tip) != null` kontrolüyle sınanmalı, sensör varsa ve yoksa ne yapılacağı ayrı ayrı tanımlanmalıdır.

Sensörün özellikleri `getResolution()`, `getMaximumRange()`, `getPower()`, `getVendor()` ve `getVersion()` gibi metotlarla okunur. Böylece sensörün ne kadar enerji harcadığı, hangi aralıkta ölçüm yaptığı ve çözünürlüğü takip edilebilir.

### 3.1 Örnekleme frekansı

Farklı sensörler farklı sıklıkta veri toplar. İvmeölçer ve jiroskop gibi hareket sensörleri saniyede 200 kereye kadar veri toplayabilir; ama ne kadar sık toplanırsa o kadar çok enerji harcandığı için bu hız düşürülebilir. Işık sensörü gibi sensörler ise saniyede bir, bazen iki saniyede bir değer üretir; bunlarda saniyede 200 ölçümün anlamı yoktur.

Bir sensörün saniyedeki veri toplama hızına frekans denir. Örnek:

- Verilen: 50 Hz.
- İşlem: bir saniye 1000 ms olduğuna göre ölçümler arası süre $1000 / 50$ ms'dir.
- Sonuç: yaklaşık 20 ms'de bir ölçüm.

### 3.2 Belirli bir sensörü seçmek

Slayttaki kod, önceki kodun devamı gibi düşünülebilir (ekrandan, 00:20:00). Önce yerçekimi sensörü var mı diye bakılır. Birden fazla yerçekimi sensörü varsa üreticisi "Google LLC" olan ve sürümü 3 olan aranır. Hiç uygun sensör bulunmazsa ivmeölçere düşülür; o da yoksa oyunun oynanamayacağı söylenir.

```java
private SensorManager sensorManager;
private Sensor mSensor;
...
sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
mSensor = null;

if (sensorManager.getDefaultSensor(Sensor.TYPE_GRAVITY) != null){
    List<Sensor> gravSensors = sensorManager.getSensorList(Sensor.TYPE_GRAVITY);
    for(int i=0; i<gravSensors.size(); i++) {
        if ((gravSensors.get(i).getVendor().contains("Google LLC")) &&
           (gravSensors.get(i).getVersion() == 3)){
            // Use the version 3 gravity sensor.
            mSensor = gravSensors.get(i);
        }
    }
}
if (mSensor == null){
    // Use the accelerometer.
    if (sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) != null){
        mSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
    } else{
        // Sorry, there are no accelerometers on your device.
        // You can't play this game.
    }
}
```

Bunun nedeni bazı sensörlerin diğerlerinden daha yüksek çözünürlüklü olması ve daha sık veri toplayabilmesidir. Uygulama böyle bir sensöre ihtiyaç duyuyorsa telefonda bu özellikte sensör olup olmadığını kontrol etmek faydalıdır.

## 4. Sensör Olaylarını Dinlemek: onSensorChanged ve onAccuracyChanged

`SensorEventListener` arayüzünün iki önemli metodu vardır: `onAccuracyChanged` ve `onSensorChanged`. Kritik olan `onSensorChanged`'dir; her değişimde `SensorEvent` üzerinden yeni değer programa alınır.

Slayttaki örnek bir ışık sensörünü dinler (ekrandan, 00:25:00):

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
    ...
}
```

İvmeölçer, seçilen frekansa bağlı olarak saniyede belli sayıda veri üretir ve `event.values[0]`, `values[1]`, `values[2]` üzerinden x, y ve z eksenlerinin değerleri alınır. Işık sensörü tek değer ürettiği için yalnız `values[0]` okunur. Aynı anda birden fazla sensör okunuyorsa (örneğin ışık ve ivmeölçer) `onSensorChanged` içinde verinin hangi sensörden geldiği kontrol edilmelidir; kaç sensör kaydedildiyse her biri ayrı ayrı denetlenir.

## 5. Raporlama Modları

Sensörlerin veri üretme biçimleri farklıdır: sürekli veri üretenler, değer değiştiğinde veri üretenler ve bir olay tetiklendiğinde veri üretenler. Slayt bunları Android 9 başlığı altında üç mod olarak veriyor (ekrandan, 00:30:00):

- **Continuous:** Olaylar, `batch` fonksiyonuna verilen `sampling_period_ns` parametresiyle belirlenen sabit hızda üretilir. İvmeölçer ve jiroskop bu moddadır. Frekans, verilen parametreyle sık ya da daha seyrek seçilebilir.
- **On-change:** Olay yalnız ölçülen değer değiştiğinde üretilir. Adım sayar, yakınlık ve kalp ritmi sensörleri bu moddadır.
- **One-shot:** Bir olay algılanınca sensör kendini devre dışı bırakır ve HAL üzerinden tek bir olay gönderir. Bu sensörlere bazen tetikleyici (trigger) sensör denir.

### 5.1 On-change örnekleri

Adım sayar yürüdükçe değeri paylaşır. Kullanıcı durduğunda her 10 saniyede bir "değer 0" bilgisi göndermez; yürüyüş ya da durma pozisyonuna geçişte, yani değer değiştiğinde yeniden bilgi verir. Yakınlık sensörünün iki farklı türü vardır: biri santimetre cinsinden değer döndürür, diğeri yalnız "yakın" ve "uzak" olmak üzere iki değer döndürür. Telefon uzaktaysa ve uzak kalıyorsa olay üretilmez; telefon kulağa götürülüp yaklaştırıldığında ya da kulaktan uzaklaştırıldığında olay tetiklenir.

### 5.2 One-shot ve significant motion

One-shot mod özellikle insan aktivitesi tanımada (human activity recognition) kullanılır. Çok kullanılan örnek significant motion sensörüdür. On-change'de değerin değişmesi söz konusuyken one-shot'ta kullanıcının bağlamı değişir: oturuyorken ayağa kalkmak, yürümeye başlamak, arabaya binmek, trene binmek. Böyle bir durum değişimi olduğunda sensör devreye girer ve Android framework'ünün aktivite tanıma servisi örneğin "şu an araçla yolculuk ediyorsunuz" bilgisini uygulamaya aktarır; geliştiricinin ivmeölçer ve jiroskop verisini kendisinin incelemesine gerek kalmaz. Olay yakalandıktan sonra sensör kendini kapatır ve sürekli dinleme döngüsünde kalmaz.

Slayttaki kod, significant motion sensörünün nasıl istendiğini gösteriyor (ekrandan, 00:35:00):

```java
private SensorManager sensorManager;
private Sensor sensor;
private TriggerEventListener triggerEventListener;
...
sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
sensor = sensorManager.getDefaultSensor(Sensor.TYPE_SIGNIFICANT_MOTION);

triggerEventListener = new TriggerEventListener() {
    @Override
    public void onTrigger(TriggerEvent event) {
        // Do work
    }
};

sensorManager.requestTriggerSensor(triggerEventListener, mSensor);
```

> **Ders sonrası not:** Slayttaki son satırda `mSensor` kullanılmış, oysa yukarıda tanımlanan değişken `sensor`'dür. Kod tek başına derlenecekse büyük olasılıkla `requestTriggerSensor(triggerEventListener, sensor)` yazılmalıdır.

### 5.3 Callback içinde uzun iş yapmamak

`onTrigger` ve `onSensorChanged` basit işler için tasarlanmıştır. Özellikle sürekli veri akan (continuous) sensörlerde uzun süren işler bu metotların içinde yapılmamalıdır. Bunun için `goAsync` ya da `JobScheduler` gibi arka plan görevleri, ya da ayrı bir thread kullanılmalıdır.

> **Hocanın vurgusu:** Uzun sürecek bir iş varsa `onSensorChanged` ya da `onTrigger` gibi metotların içinde yapmamalısınız; size sunulan arka plan seçeneklerinden biriyle ilerlemelisiniz.

Hoca, farklı sensör tiplerinin hangi fiziksel sensörlere ihtiyaç duyduğunu ve raporlama modlarını gösteren bir tablonun ayrıntısına girmedi; developer.android.com adresine yönlendirdi.

## 6. Kayıt, Kayıt Silme ve Manifest'te Donanım Gereksinimi

### 6.1 Register ve unregister

Sensörün kullanılabilmesi için kaydedilmesi (register) gerekir. Kaydedilen sensör, activity kullanılmıyorken gerekli değilse kaydı silinmelidir (unregister). Hocanın örnekleri:

- Bir oyunda top, telefonu hareket ettirerek oynatılıyor; ivmeölçer ve jiroskop bilgisine ihtiyaç var. Oyun duraklatıldığı anda sensörlerin arka planda çalışmasına gerek yoktur, `SensorManager` üzerinden kayıt silinmelidir.
- Ortam ışığına göre koyu ya da açık temaya geçen bir uygulama ışığı izliyor. Uygulamadan çıkıldığında arka planda ışığı izlemeye gerek kalmaz; kayıt mutlaka silinmelidir.
- Bir servis kullanıcının sağlık değerlerini ya da hareketlerini izliyor olabilir. Servis arka planda çalıştığı için gerekli durumlarda servis unbind edilerek ilgili sensör durdurulmalıdır.

### 6.2 Manifest'te donanım gereksinimi

Google Play filtresi daha önce de görülmüştü. Uygulama bir sensör ya da kamera gibi bir donanıma kesin ihtiyaç duyuyorsa bu manifest'te tanımlanır ve `required` değeri `true` yapılır. Böylece bu özelliğe sahip olmayan telefonlarda uygulama Google Play'de hiç görünmez. Değer `false` yapılırsa ihtiyaç bildirilmiş olur ama "yoksa da programım çalışır" denmiş olur; bu durumda program sensörü olan ve olmayan cihazlar için iki ayrı yol izlemelidir. <!-- BELİRSİZ: altyazıda "required true default yaparsanız" geçiyor; bağlamdan false durumu anlatıldığı anlaşılıyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu tanım manifest'te `<uses-feature android:name="android.hardware.sensor.accelerometer" android:required="true" />` biçiminde yapılır. `required="false"` verildiğinde, özelliğin varlığı çalışma anında `PackageManager.hasSystemFeature(...)` ile ya da sensör için `getDefaultSensor(...) != null` ile denetlenir.

## 7. Hareket, Pozisyon ve Çevresel Sensörler

### 7.1 Hareket sensörleri

İvmeölçer ve jiroskop hareket sensörleridir. Tüm hareket sensörleri her `SensorEvent` için çok boyutlu bir değer dizisi döndürür. `TYPE_ACCELEROMETER` için (ekrandan, 00:35:00):

| Veri | Açıklama | Birim |
|---|---|---|
| `values[0]` | x ekseni boyunca ivme kuvveti (yerçekimi dahil) | m/s² |
| `values[1]` | y ekseni boyunca ivme kuvveti (yerçekimi dahil) | m/s² |
| `values[2]` | z ekseni boyunca ivme kuvveti (yerçekimi dahil) | m/s² |

Jiroskop belli bir eksen etrafındaki açısal hızı verir; birimi radyan/saniyedir. Yani x, y ve z eksenleri etrafında ne kadar hızlı dönüldüğünü ölçer. Jiroskop özellikle düşme ve aktivite tanımada ivmeölçerin başarısını artırır; yürüme, koşma gibi üç eksende gerçekleşen ve ayrıntılı analiz gerektiren hareketlerde ivmeölçerle birlikte, hatta dünyanın manyetik alanını hesaba katmak için manyetometreyle birlikte kullanılır. Manyetometre pusulanın temel sensörüdür.

### 7.2 Pozisyon sensörleri ve eğim sorusu

Pozisyon sensörleri cihazın dünya referans çerçevesindeki fiziksel konumunu belirlemeye yarar (ekrandan, 00:40:00). Yakınlık sensörü (`TYPE_PROXIMITY`) cihazın bir nesneye uzaklığını `values[0]` içinde santimetre cinsinden verir. Telefonun dik mi, yatay mı, eğik mi durduğu da belirlenebilir. Slaytta oryantasyonun üç açısı tanımlanıyor:

- **Azimut** (-z ekseni etrafında dönme): cihazın pusula yönüyle manyetik kuzey arasındaki açı. Üst kenar kuzeye bakıyorsa 0°, güneye 180°, doğuya 90°, batıya 270°.
- **Pitch** (x ekseni etrafında dönme): ekrana paralel düzlem ile yere paralel düzlem arasındaki açı. Aralık -180° ile 180° arası.
- **Roll** (y ekseni etrafında dönme): ekrana dik düzlem ile yere dik düzlem arasındaki açı. Aralık -90° ile 90° arası.

Hoca burada sınıfa bir soru sordu: su terazisi kullanmadan, telefonla bir yüzeyin eğimli olup olmadığı anlaşılabilir mi? Öğrencilerden oryantasyon sensörü, jiroskop ve IMU (inertial measurement unit) cevapları geldi. Hoca IMU'nun ivmeölçer ve jiroskop gibi eylemsizlik sensörlerine verilen genel ad olduğunu söyledi. Oryantasyon sensörü (`TYPE_ORIENTATION`) yazılımsal bir sensördür ve kullanımdan kaldırılmıştır (deprecated); bilgisini ivmeölçer, jiroskop ve manyetometrenin birleşiminden alarak yatay ve dikey yöndeki konumu verir.

Kaba bir ölçüm için ise ivmeölçer yeterlidir. Düz bir yüzeye konan telefonda bir eksende yaklaşık 9,81 m/s², diğer iki eksende yaklaşık 0 ölçülür. Telefon eğimli bir yere konursa bu değer eksenlere dağılır. Dolayısıyla eksenlerden birinin 9,81 civarında, diğerlerinin 0 civarında olup olmadığını kontrol etmek yüzeyin kabaca düz olup olmadığını gösterir. Bu iş için jiroskop bilgisine ihtiyaç yoktur. Daha hassas ölçüm yapan su terazisi uygulamaları Play Store'da bulunur; açıklamalarında hangi sensörleri kullandıkları yazar.

> **Hocanın vurgusu:** Basit bir kontrolle eksenlerden birinin 9,81 civarında, diğerlerinin 0 civarında olması yüzeyin kabaca eğimli olup olmadığı konusunda fikir verir.

### 7.3 Çevresel sensörler

Çevresel sensörler genellikle tek eksende değer üretir: ortam sıcaklığı, ışık (cihazın o anda ne kadar ışık aldığı; örneğin cepte olup olmadığı), basınç, nem ve bazen cihaz sıcaklığı. Bu sensörlerin hepsi her cihazda yoktur; özellikle basınç ve nem sensörü her cihazda bulunmaz. Cihaz sıcaklığını ölçen sensörlere artık pek rastlanmıyor; ortam sıcaklığı sensörü de zaman zaman konulmuyor, çünkü telefon ısındığında ortam sıcaklığından çok farklı bir değer üretmesine yol açabiliyor.

### 7.4 Kalibre olan ve olmayan sensörler

Sensör değerleri, 3 eksenden veri üreten sensörlerde `values[0..2]`, daha fazla değer üretenlerde `values[0..5]` gibi indekslerle okunur. Slayttaki tablo bazı örnekleri veriyor (ekrandan, 00:45:00):

| Sensör | Değerler | Birim |
|---|---|---|
| `TYPE_GAME_ROTATION_VECTOR` | x, y, z boyunca dönme vektörü bileşeni ($x \sin(\theta/2)$ vb.) | birimsiz |
| `TYPE_GEOMAGNETIC_ROTATION_VECTOR` | x, y, z boyunca dönme vektörü bileşeni | birimsiz |
| `TYPE_MAGNETIC_FIELD` | x, y, z boyunca jeomanyetik alan şiddeti | μT |
| `TYPE_MAGNETIC_FIELD_UNCALIBRATED` | `values[0..2]`: kalibrasyonsuz alan şiddeti; `values[3..5]`: eksen başına demir sapması tahmini | μT |
| `TYPE_ORIENTATION` | azimut, pitch, roll | derece |
| `TYPE_PROXIMITY` | nesneye uzaklık | cm |

Kalibre olmayan sensörler herhangi bir kalibrasyondan geçmeden donanımın ürettiği değeri paylaşır; kalibre olanlar belli bir gürültü denetimi yapıp değeri ona göre üretir. Cihazın ürettiği verinin hatalı olduğu düşünülürse kalibre olmayan veri alınıp kendi ön işlemeden geçirilebilir.

## 8. Sensör Kavramının Genişletilmesi: Soru-Cevaplar

**Soru:** GSM baz istasyonlarına bağlanırken de bir sensör mü kullanılıyor, uygulama içinden bu veriler nasıl alınır?
**Cevap:** Çevremizi algılamamızı sağlayan, bize veri üreten tüm donanımlar aslında sensör görevi görür. İlk akla gelen GPS'tir; uydulardan gelen veriyle konumdan hıza kadar bilgi sağlar. GPS aslında ABD uydularının oluşturduğu sistemin adıdır; Rusya'daki karşılığı GLONASS, Çin'deki BeiDou'dur, Hindistan'ın da böyle bir sistemi vardır. Bunlardan gelen koordinatlar da sensör verisidir. Wi-Fi'dan gelen, kameradan üretilen, GSM şebekesi üzerinden aktarılan veri paketleri, sesli ve görüntülü konuşmaların içerikleri de birer sensör verisi işlevi görür; ama doğrudan fiziksel sensör olarak adlandırılmazlar. Bir telefonda hangi sensörler var diye sorulduğunda kamera, mikrofon, GPS (ya da GLONASS vb.), Wi-Fi, Bluetooth modülü sayılabilir. Wi-Fi üzerinden gelen ağ paketleri de sensör verisidir; çünkü bu paketler incelenerek bir saldırı olup olmadığı anlaşılabilir. LTE üzerinden gönderilen paketler de böyledir. Mesajlar ve takvim olayları ise sanal sensör olarak adlandırılır: takvimde toplantı varsa telefonun kendini otomatik sessize alması kullanışlı bir örnektir.

**Soru:** E-postalar da sensör sayılır mı?
**Cevap:** Evet, dolaylı bir sensör verisi sayılabilir. Örneğin "kampanya puanlarınızı harcamak için son 5 gün" diye bir mesaj geldiğinde, uygulama mesajın içeriğini okuyup son gün kullanıcıya bir uyarı gösterirse bir sensör verisi kullanmış olur. Mesajın istenmeyen (spam) olup olmadığını anlamaya çalışan uygulamalar da gelen kutusunu rahatlatır. Veri kaynağı olan her nokta sanal sensör verisi olarak düşünülebilir.

Hoca, akıllı saatlerdeki sensörlere de değindi: kalp ritmi, ek aparatla şeker ölçümü, kandaki oksijen seviyesi. Kandaki oksijen ölçümü pandemi döneminde önemli bir satış avantajı oldu. Telefon ve saatlere ek kitler bağlanarak ortamdaki oksijen ya da karbondioksit seviyesi ölçülebilir, IoT cihazlarıyla haberleşilip "havanın temizlenmesi gerekiyor" uyarısı alınabilir. Hocaya göre telefonun kendi sensörleri dışında IoT cihazlarından gelen ölçümlerin entegre edilip API'ler üzerinden paylaşılması önümüzdeki yıllarda daha değerli hale gelecek.

**Soru:** Telefondaki donanım sensörlerini kullanarak farklı anlamlar çıkaran kendi yazılımsal sensörümüzü yazabilir miyiz?
**Cevap:** Yapılabilir ama sistem seviyesinde tanımlamak kolay değildir. Kendi uygulamanız için yapabilirsiniz; başkalarına servis etmek ise daha fazla yük getireceği için pek uygulanabilir olmaz. Örneğin Google'ın hareket API'sini kullanmadan, ivmeölçer, manyetometre ve jiroskop üzerinden hareket ya da daha karmaşık aktivite tanıma yapılabilir: kişi araçla mı yolculuk ediyor, dans mı ediyor, egzersiz mi yapıyor; mekik mi, şınav mı, squat mı yaptı? Squat hareketini telefondan anlamak kolay değildir ama saatten anlaşılabilir. Hangi sporun ne kadar yapıldığı da kaydedilebilir. Böylece uygulamaya özel bir sanal sensör üretilmiş olur.

## 9. Android Studio'da Sensör Kodu İncelemesi

Aradan sonra hoca Android Studio'da hazır bir sensör uygulamasını gösterdi. Bu kod öğrencilerin yapacağı uygulamadan farklıdır ama genel yapıyı görmek için incelendi.

### 9.1 Sınıf yapısı ve onCreate

`SensorsActivity` her zamanki gibi bir activity'den türetilir ve bu kez `SensorEventListener` arayüzünü uygular. Arayüzü uygulamak `onSensorChanged` ve `onAccuracyChanged` metotlarının tanımlanmasını gerektirir; `onAccuracyChanged`'in içi boş bırakılabilir. `onCreate` içinde (ekrandan, 01:15:00):

```java
mySensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
lightSensor = mySensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
accSensor = mySensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

mList = mySensorManager.getSensorList(Sensor.TYPE_ALL);

setTimer(5000);
setListViewAdapter(3);
```

Sensör servisi çağrılır, ilgilenilen sensörler (ışık ve ivmeölçer) seçilir, `TYPE_ALL` ile cihazdaki sensörlerin listesi alınır. Öğrencilerin uygulamasında ışık yerine ivmeölçer ve yakınlık sensörü kullanılacak.

### 9.2 Geri sayım zamanlayıcısı

```java
public void setTimer(int time_ms){
    myTimer = new CountDownTimer(time_ms, 1000) {
        public void onTick(long millisUntilFinished) {
            control.setText("Eğer hareket algılanmazsa uygulama " + millisUntilFinished / 1000 + " saniye sonra sonlanacak");
        }
        public void onFinish() {
            Toast.makeText(SensorsActivity.this, "Uygulama Sonlandırılıyor", Toast.LENGTH_SHORT).show();
            control.setText("Bitti");
            myExit();
        }
    }.start();
}
```

(ekrandan, 01:15:00)

### 9.3 onResume, onPause ve sensör gecikme sabitleri

```java
@Override
protected void onPause() {
    // Be sure to unregister the sensor when the activity pauses.
    super.onPause();
    mySensorManager.unregisterListener(this);
    myTimer.cancel();
}
protected void onResume() {
    // Register a listener for the sensor.
    super.onResume();
    mySensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_FASTEST);
    mySensorManager.registerListener(this, accSensor, SensorManager.SENSOR_DELAY_NORMAL);
}
```

(ekrandan, 01:30:00)

İki sensör dinlendiği için iki kayıt yapılır. Gecikme seçenekleri `SENSOR_DELAY_FASTEST`, `SENSOR_DELAY_GAME`, `SENSOR_DELAY_NORMAL` ve `SENSOR_DELAY_UI`'dır; sensörün hangi sıklıkla veri toplayacağını belirler. Işık sensörü için en hızlısı seçilmiştir: ışık sensörünün sağlayabileceği en kısa aralık neyse o kullanılır.

### 9.4 onSensorChanged ve changeLightMode

```java
@Override
public void onSensorChanged(SensorEvent event) {
    if (event.sensor.getType() == Sensor.TYPE_LIGHT) {
        Log.i("lux degeri : ", valueOf(event.values[0]));
        float lux = event.values[0];
        changeLightMode(lux);
    }
    if(event.sensor.getType() == Sensor.TYPE_ACCELEROMETER){
        float currentAcc = event.values[0];
        if(Math.abs(currentAcc - prevAccValue)>0.5) {
            myTimer.cancel();
            setTimer(5000);
        }
        prevAccValue = currentAcc;
    }
}
public void changeLightMode(float lux){
    if( (int)lux/25 != (int)prevLux/25 ) {
        if (lux < 25) {
            //Very Dark Ambiance
            setListViewAdapter(0);
            rootLayout.setBackgroundColor(Color.BLACK);
            control.setTextColor(Color.WHITE);
        } else if (lux < 50) {
            //Dark Ambiance
            setListViewAdapter(1);
            rootLayout.setBackgroundColor(Color.DKGRAY);
            control.setTextColor(Color.parseColor("#e1eefa"));
        } else if (lux < 75) {
            //Daylight Ambiance
            setListViewAdapter(2);
            rootLayout.setBackgroundColor(Color.LTGRAY);
            ...
```

(ekrandan, 01:30:00; son dalın devamı karede görünmüyor)

Gelen olayın tipine bakılır. Tip ışıksa tek değer okunur ve tema değiştirme metodu çağrılır. Lüks değeri 25'in altındaysa ortam çok karanlık sayılır ve göz yorulmasın diye arka plan siyah yapılır; biraz daha aydınlıksa koyu gri, daha aydınlıksa açık gri, 75'in üzerindeyse beyaz yapılır. Tema yalnız lüks değeri 25'lik bir dilimden diğerine geçtiğinde değişir.

Tip ivmeölçerse x eksenindeki değer okunur; öğrencilerin örneğinde `values[1]` ve `values[2]` de okunacaktır. Bu kodun amacı telefonun aktif kullanılıp kullanılmadığını anlamaktır. Telefon sabit dururken değerler arasında pek fark olmaz. Telefon ele alındığında değer değişir (fark 0,5'i aşar) ve 5 saniyelik geri sayım baştan başlar. 5 saniye boyunca hareket algılanmazsa uygulama kapanır.

<!-- BELİRSİZ: Hoca bu noktada "bu yaklaşımı kullanarak arka planda uzun sürecek işlerinizi onSensorChanged'in içerisinde gerçekleştirebilirsiniz" gibi bir cümle kuruyor; altyazı bozuk ve önceki uyarıyla çelişiyor. Kodda zamanlayıcı yeniden başlatılıyor, ayrı bir arka plan görevi yok. -->

> **Hocanın vurgusu:** `onResume`'da kaydediyorsanız `onPause`'da, `onCreate`'te kaydediyorsanız `onDestroy`'da kaydı silmeniz beklenir. Kayıt ve kayıt silme yaşam döngüsünde karşılıklı iki metotta yapılmalıdır ki çalışma sağlıklı olsun.

## 10. Uygulama: Sensör Listesi, Eğim ve Yakınlık

Hoca derste yapılacak küçük bir uygulama verdi; üç adımı vardır:

1. Telefondaki sensörlerin listesini çıkarıp ekrana yazdırmak.
2. Telefon bir yere konduğunda ölçüm yapıp yüzey eğimliyse "eğimli", değilse "düz" bilgisini ekrana (örneğin toast ile) yazdırmak. Bunun için ölçümlere bakarak bir eşik belirlenir.
3. Yakınlık sensöründen değer almak. Telefon yüze ya da kulağa yaklaştırıldıkça bazı cihazlarda santimetre cinsinden, bazılarında yakın/uzak (near/far) olmak üzere iki değer üretilir.

Adımlar ayrı activity'lerde ya da aynı activity'de yapılabilir; örneğin liste bir activity'de, diğer ikisi başka bir activity'de.

### 10.1 Emülatördeki sensör listesi

Bir öğrenci emülatörde (Pixel 4 XL profili) 18 sensör gördü. Listede 3 eksenli ivmeölçer, jiroskop, manyetik alan sensörü, oryantasyon, ortam sıcaklığı, yakınlık, ışık, basınç, nem, menteşe (hinge) sensörü, game rotation vector, geomagnetic rotation vector, yerçekimi, doğrusal ivme ve rotation vector sensörleri vardı. Hoca emülatörün genelde gerçek telefonlardaki sensörleri taklit ettiğini, ama asıl amacın gerçek telefonda hangi sensörlerin olduğunu görmek olduğunu söyledi; Android telefonu olanların uygulamayı kendi telefonlarında çalıştırmasını istedi.

Gerçek telefonda çalıştıran bir öğrencinin listesinde ivmeölçer, kalibre olmayan sürümler, jiroskop, wake-up sensörler, yerçekimi, rotation vector, significant motion, yakınlık, dokunma sensörü gibi kayıtlar vardı. Hoca listede aynı tipten iki tane görünen sensörler olup olmadığına baktı: adım dedektörü (step detector) ve adım sayar (step counter) ikişer taneydi. Bu, bölüm 3'teki "aynı tipten birden fazla sensör olabilir" bilgisinin somut örneğidir.

### 10.2 Eşik ve referans yüzey

Eğim ölçümünü yapan bir öğrenci değerin tam sıfır değil, çok küçük bir sapma gösterdiğini söyledi. Hoca ivmeölçer ve benzeri sensörlerin ölçüm yaparken her zaman küsuratlı değerler ürettiğini, bu yüzden düz olduğuna güvenilen bir referans yüzeye ihtiyaç olduğunu belirtti. Telefonun kamera çıkıntısı ya da kılıfı da telefonun tam düz durmasını engelleyebilir. Çözüm: düz ve eğimli yüzeyler arasındaki farkı gözleyip eşiği biraz daha yüksek tutmak; böylece hafif sapmalar "düz" sayılır.

### 10.3 Bir öğrencinin çözümü

Gösterim yapan öğrencinin çözümünde her sensör değeri değiştiğinde x ve y değerleri ekrana yazdırılıyor, ikisi de sıfıra denk geliyorsa yüzeyin eğimsiz olduğu kabul ediliyordu. Sensör listesi `getSensorList(Sensor.TYPE_ALL)` ile alınıp bir `BaseAdapter` ile basit bir metin listesi olarak gösteriliyordu. Hoca yalnız metin gösterildiği ve sensör sayısı az olduğu için RecyclerView yerine bu yapının mantıklı olduğunu söyledi.

**Soru (hocadan):** x ve y'nin yanında z de sıfırsa ne olur?
**Cevap:** Üç eksen birden sıfırsa telefon yerçekiminin hissedilmediği bir durumdadır, yani büyük olasılıkla serbest düşüştedir; öğrenci çok hızlı hareket eden bir asansörü de örnek verdi. Hoca z'yi de kontrol etmenin gerekebileceğini ama bu alıştırma için çok önemli olmadığını söyledi.

## 11. Broadcast Receiver'lar

Broadcast receiver, Android işletim sisteminde uygulamaların birbirleriyle publish-subscribe mantığıyla haberleşmesini sağlayan yapıdır. Uygulama izlemek istediği olayı belirtir; bu olay sisteme ya da başka bir uygulamaya ait olabilir. Olay gerçekleştiğinde sistem bilgiyi uygulamaya aktarır, uygulama da o olaya özel aksiyonu alır. Örneğin telefon şarja takıldığında yerelde saklanan bilgilerin Firebase'e yazılması bu yapıyla yapılabilir; yazma sürerken ilerleme çubuğu göstermek de iyi olur. Broadcast'leri izlemek bir arka plan işidir: Android arka planda gerçekleşen olayları tespit edip mesaj yollar, bu mesajlara kayıtlı uygulamalar da onları alır.

Broadcast mesajlarının üç kaynağı vardır:

- Diğer uygulamalardaki değişiklikler,
- Sistemin kendisindeki değişiklikler,
- Uygulamanın kendi içindeki değişiklikler (bir activity'nin diğerlerini bilgilendirmesi).

Bunlar iki ana başlıkta toplanır: **system broadcast** (sistemin ürettiği) ve **custom broadcast** (başka uygulamaların ya da uygulamanın kendi içinde ürettiği).

### 11.1 Sistem broadcast'leri

Android 11 ile yeniden düzenlenen bir sistem broadcast listesi vardır; developer.android.com'da hangi olayların izlenebileceği görülebilir. Bazı olaylar eskiden taşıdıkları bilgiyi artık taşımaz: ağ değiştiğinde eskiden bağlanılan Wi-Fi'ın SSID'si gibi özel bilgiler paylaşılırken artık güvenlik gereği paylaşılmıyor. Sistemde 200'ün üzerinde broadcast vardır; slaytta 219 farklı sistem broadcast'i olduğu yazıyor ve başlıcaları listeleniyor (ekrandan, 02:05:00):

1. `BATTERY_CHANGED`
2. `BATTERY_LOW`
3. `BOOT_COMPLETED` (`android.intent.action.BOOT_COMPLETED`)
4. `ACTION_POWER_CONNECTED`
5. `AIRPLANE_MODE`
6. `SCREEN_OFF`
7. `SCREEN_ON`
8. `SMS_RECEIVED` (`android.provider.Telephony.SMS_RECEIVED`)

Yani pil değişimi ve düşük pil, cihazın yeniden başlatılması, güç kaynağına bağlanması, uçak moduna geçmesi, ekranın açılıp kapanması, SMS gelmesi gibi temel aksiyonlar izlenebilir.

## 12. Receiver Tanımlamanın İki Yolu

### 12.1 Manifest-declared receiver

İlk yol, receiver'ı Android manifest'e `<receiver>` etiketiyle eklemektir. Ne izleneceği `<intent-filter>` ile belirtilir. Slayttaki örnekte cihaz yeniden başlama işlemini tamamladığında (`BOOT_COMPLETED`) haberdar olunmak istendiği manifest'e yazılıyor. Birden fazla aksiyon izlenebilir; bunlardan biri gerçekleştiğinde `MyBroadcastReceiver` tetiklenir. `MyBroadcastReceiver`, `BroadcastReceiver`'dan türetilir ve `onReceive(Context context, Intent intent)` metodu vardır. Intent ile gelen bir bilgi varsa işlenir; yoksa, örneğin cihaz açıldığında yapılması gereken iş neyse `onReceive` içinde yapılır. Slayttaki örnek `onReceive` gelen aksiyonu ve URI'yi bir `StringBuilder` ile birleştirip log'a yazıyor ve uzun bir toast ile gösteriyor (ekrandan, 02:10:00).

Sensörlerde olduğu gibi `onReceive` içine uzun sürecek işler yazılmamalıdır. Android, receiver çalıştığında hemen yapılması gerekeni yapıp sistem kaynaklarını boşaltmayı bekler; uzun bir iş atanırsa iş tamamlanmadan sonlandırılabileceği uyarısını yapar.

### 12.2 Context-registered receiver

İkinci yol, receiver'ı uygulama çalışırken belli bir context içinde kaydetmektir (ekrandan, 02:10:00):

```java
BroadcastReceiver br = new MyBroadcastReceiver();

IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
    filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED);
    this.registerReceiver(br, filter);
```

Önce bir broadcast receiver oluşturulur. Sonra manifest'te `<intent-filter>` etiketiyle yapılanın karşılığı olan bir `IntentFilter` nesnesi tanımlanır ve izlenecek aksiyonlar eklenir. En sonda receiver, uygulama ya da activity çalışırken `registerReceiver` ile kaydedilir. Artık izlenmeyecekse `unregisterReceiver(android.content.BroadcastReceiver)` ile kaydı silinir.

Slayttaki açıklamaya göre context ile kaydedilen receiver'lar, kaydedildikleri context geçerli olduğu sürece broadcast alır: activity context'inde kaydedilirse activity yok edilene kadar, application context'inde kaydedilirse uygulama çalıştığı sürece.

### 12.3 İkisinin farkı

Manifest'te tanımlanan izleme, uygulama arka planda çalışmıyorken de sürer: bir aksiyon olduğunda uygulama ayağa kalkar ve yapılması gereken işi tamamlar; bu, activity'den ve context'ten bağımsızdır. Context ile kaydedilen receiver ise yalnız uygulama ya da ilgili activity çalışırken izleme yapar; seçilen context (uygulamanın geneli ya da o anki activity) içinde bir değişiklik yakalanırsa iş yapılır. Context-registered receiver'lar daha kontrollü bir izleme sağlar; manifest-declared receiver'lar ise kullanıcı uyurken ya da uygulama kapalıyken gerçekleşen bir aksiyonu yakalamayı sağlar.

> **Hocanın vurgusu:** Sensörlerde olduğu gibi register ve unregister `onCreate`/`onDestroy`, `onResume`/`onPause` şeklinde ikili ilişki kurularak yapılmalı; hangisinde kaydedildiyse karşılığında kaydı silinmelidir.

### 12.4 Pending intent ve goAsync

Hoca sınıfa pending intent'in ne olduğunu sordu. Bir öğrenci, gerçekleştirilmesi için istek başlatılmış ama henüz tamamlanmamış task ya da intent'ler olduğunu söyledi; hoca bunu doğru buldu. Ne zaman kullanıldığı sorusuna hoca broadcast receiver'ları örnek verdi: receiver'larda ileriye dönük bir aksiyon tanımlanır, yani sistemde bir şey gerçekleştiğinde işin yapılması istenir. İş daha sonra yapılacaksa ve uzun sürecekse, slayttaki kod parçasında `onReceive` içinde `goAsync()` çağrılarak bir `PendingResult` alınıyor, bir asenkron görev oluşturulup daha sonra yapılacak iş bu göreve atanıyor.

> **Ders sonrası not:** Hoca `goAsync()` örneğini pending intent başlığı altında anlattı. `goAsync()` bir `BroadcastReceiver.PendingResult` döndürür; bu, `PendingIntent` sınıfından farklıdır. `PendingResult`, receiver'ın işini `onReceive` döndükten sonra arka planda bitirmesine izin verir; `PendingIntent` ise bir intent'in başka bir bileşen (ör. `AlarmManager`) tarafından ileride çalıştırılmasını sağlar. İkinci kullanım bölüm 16'daki alıştırmada görülür.

## 13. Broadcast Göndermek

Sistem kendi adına mesaj üretir; ama uygulamanın da diğer uygulamaları bilgilendirmesi gerekebilir. Örneğin bir indirme tamamlandığında bunu, uygulamayı izleyen başka bir uygulamayla paylaşmak istenebilir. Broadcast göndermenin üç yolu vardır (ekrandan, 02:15:00):

- **`sendOrderedBroadcast`:** Broadcast'i receiver'lara tek tek gönderir. Her receiver sırası gelince çalışır; sonucu bir sonrakine aktarabilir ya da yayını tamamen durdurabilir. Sıra, eşleşen intent-filter'ın `android:priority` özniteliğiyle belirlenir; aynı önceliktekiler rastgele sırayla çalışır. Mesajın kademeli olarak bir receiver'dan geçip işlendikten sonra diğerine ulaşması isteniyorsa bu kullanılır.
- **`sendBroadcast`:** Broadcast'i tüm receiver'lara belirsiz sırayla gönderir; buna normal broadcast denir. Daha verimlidir ama receiver'lar birbirinin sonucunu okuyamaz, veriyi aktaramaz ya da yayını durduramaz. Şimdiye kadar konuşulan yöntem budur.
- **`LocalBroadcastManager.sendBroadcast`:** Broadcast'i yalnız gönderenle aynı uygulamadaki receiver'lara gönderir. Uygulamalar arası gönderim gerekmiyorsa yerel broadcast kullanılmalıdır; süreçler arası iletişim gerekmediği için çok daha verimlidir ve başka uygulamaların bu broadcast'leri alması ya da göndermesiyle ilgili güvenlik sorunları ortadan kalkar.

Hoca yerel broadcast'in mantığını şöyle açıkladı: `sendBroadcast` mesajı sistem seviyesine kadar çıkarır ve bu bir yük getirir. Mesajı üreten activity de onu izleyen activity de aynı uygulamadaysa mesajı sistem seviyesine çıkarmaya gerek yoktur. Sistem seviyesine çıkan mesaj başka mesajlarla aynı kuyrukta ya da havuzda bekleyeceği için yavaşlık ve fazladan kaynak tüketimi olabilir. `LocalBroadcastManager` ile mesaj uygulama içinde kalır.

### 13.1 Bir broadcast nasıl gönderilir

Bir intent oluşturulur, hangi aksiyonun gönderileceği ve neyin aktarılacağı söylenir, ardından `sendBroadcast` çağrılır (ekrandan, 02:20:00):

```java
Intent intent = new Intent();
intent.setAction("com.example.broadcast.MY_NOTIFICATION");
intent.putExtra("data","Notice me senpai!");
sendBroadcast(intent);
```

Daha önce intent'ler `startActivity` ve `startActivityForResult` ile kullanılıyordu; şimdi aynı intent yapısı `sendBroadcast` ile uygulamanın paylaşması gereken bir bilgiyi izleyenlere ulaştırmak için kullanılıyor. Slayttaki nota göre intent'ler hem broadcast göndermek hem activity başlatmak için kullanılsa da bu iki işlem birbirinden tamamen bağımsızdır: broadcast receiver'lar activity başlatmak için kullanılan intent'leri göremez; broadcast edilen bir intent de activity bulamaz ya da başlatamaz.

## 14. Receiver Üzerinden Servis Başlatma ve Örnek Senaryolar

Receiver'lar üzerinden servis başlatılabilir. Telefonun şarj edildiği bilgisi geldiğinde yükleme ya da indirme yapan bir servis devreye alınabilir; telefon belli bir doluluğa ulaştığında arka planda kullanıcının aktivitelerini izleyen bir servis başlatılabilir. Slayttaki örnekte önce `RECEIVE_BOOT_COMPLETED` izni isteniyor, sonra manifest'te tanımlanan receiver cihaz yeniden başlatılıp açılış tamamlandığında arka planda sürekli çalışacak servisi başlatıyor. Bilgisayar açıldığında belli servislerin devreye girmesi gibi, telefon açıldığında devreye girmesi istenen bir servis bu yolla yapılandırılabilir.

### 14.1 Gelen aramayı yakalamak

Bir telefon geldiğinde bunu anlamak için de receiver kullanılır. Aksiyon sabitleri genelde `Intent` sınıfından, bazen `TelephonyManager` üzerinden gelir. Slayttaki örnek (ekrandan, 02:40:00):

```java
public class MyPhoneReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String state = extras.getString(TelephonyManager.EXTRA_STATE);
            Log.w("MY_DEBUG_TAG", state);
            if (state.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                String phoneNumber = extras
                        .getString(TelephonyManager.EXTRA_INCOMING_NUMBER);
                Log.w("MY_DEBUG_TAG", phoneNumber);
            }
        }
    }
}
```

Manifest'te `android.permission.READ_PHONE_STATE` izni istenir ve `MyPhoneReceiver`, `android.intent.action.PHONE_STATE` aksiyonu için bir `<intent-filter>` ile tanımlanır. Hocanın verdiği kullanım örnekleri: arka planda telefon görüşmesini kaydetmek isteyen bir yapı; ya da bir SMS geldiğinde ("bilinmeyen bir numara sizi şu saatte aradı" gibi) mesajı okuyup numarayı rehberde sorgulamak ve mesajın içeriğini numaranın sahibinin adıyla zenginleştirmek. `SMS_RECEIVED` izlenerek bu çok basit bir uygulamayla yapılabilir.

## 15. İzinlerle Broadcast'i Kısıtlamak

Slaytta gönderme ve alma tarafında izin kullanımı gösteriliyor (ekrandan, 02:25:00):

Gönderirken:

```java
sendBroadcast(new Intent("com.example.NOTIFY"),
              Manifest.permission.SEND_SMS);
```

```xml
<uses-permission android:name="android.permission.SEND_SMS"/>
```

Alırken (manifest):

```xml
<receiver android:name=".MyBroadcastReceiver"
          android:permission="android.permission.SEND_SMS">
    <intent-filter>
        <action android:name="android.intent.action.AIRPLANE_MODE"/>
    </intent-filter>
</receiver>
```

Alırken (context):

```java
IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
registerReceiver(receiver, filter, Manifest.permission.SEND_SMS, null );
```

Hoca bu kısmın ne anlattığını sordu. Bir öğrenci, intent filter'a uçak modunun eklenmesinin uçak modu açıkken broadcast'in boşuna çalışmaması için olabileceğini, SMS alabilmek için de bu receiver'a özel izin tanımlandığını düşündüğünü söyledi. Hoca ilk kısmın doğru olmadığını belirtti: uçak modu değişikliğini izlemek için ekstra bir izin gerekmez. Önemli olan `SEND_SMS` kısmıdır. Bir telefondan SMS göndermek ya da kişisel bir bilgiye erişmek için izin gerekir. Gönderen broadcast'i izinle gönderir, alan da izinle alırsa ve izin manifest'te tanımlandıysa gönderme ve alma sağlıklı yürür; izin yoksa iletişim gerçekleşmez. Bu, güvenlik seviyesini artırır; aksi halde başka uygulamalar talep ettiğinde cihazın birçok aksiyonuna ve bilgisine doğrudan erişebilirdi. İzin talebinde receiver'ın içine Android izni yazılır, manifest'e de `uses-permission` mutlaka eklenir.

**Soru:** Birden fazla izin gerekirse ne yapılır? Intent filter'ın kullanım şekli nedir?
**Cevap:** Üstteki `<receiver>` bölümü manifest-declared tanımdır: "uçak modu değiştiğinde haberdar olmak istiyorum, bu aksiyonu izleyen receiver'ın adı `MyBroadcastReceiver`, ayrıca `SEND_SMS` iznine ihtiyacım var" denmektedir. Birden fazla aksiyon intent filter'ın içine alt alta yazıldığı gibi, birden fazla izin de receiver'ın içine alt alta yazılır. <!-- BELİRSİZ: hoca izinlerin "receiver'ın içine alt alta" yazılacağını söyledi; receiver etiketinin android:permission özniteliği tek değer alır, bu yüzden ifadenin tam ne kastettiği altyazıdan net değil. -->

## 16. AlarmManager ve PendingIntent Alıştırması

Slayttaki basit alıştırmada ekranda bir sayı girme alanı ve "Start Counter" düğmesi var. Düğmeye basılınca girilen değer kadar saniye sonra bir iş yapılması beklenir. Koddaki `startAlert` metodu önce `EditText`'ten değeri okur, sonra `MyBroadcastReceiver`'a gönderilecek bir intent ve bundan bir `PendingIntent` oluşturur, ardından bir `AlarmManager` alır. `AlarmManager`, girilen sayı çarpı bir saniye sonra (ör. 10 saniye sonra) devreye girer ve `PendingIntent` üzerinden ilgili receiver'ı çalıştırır; metot sonunda "Alarm set in ... seconds" toast'u gösterilir (ekrandan, 02:30:00). <!-- BELİRSİZ: startAlert metodunun gövdesi karelerde görünmüyor; yalnız sonundaki toast satırı görünüyor. Akış altyazıdan aktarıldı. -->

Receiver tarafı (ekrandan, 02:30:00):

```java
package de.vogella.android.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Vibrator;
import android.widget.Toast;

public class MyBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context, "Don't panik but your time is up!!!!.",
                Toast.LENGTH_LONG).show();
        // Vibrate the mobile phone
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        vibrator.vibrate(2000);
    }
}
```

Süre dolunca receiver ekrana bir mesaj yazar, sonra telefonu 2 saniye titreştirir.

Manifest tarafında (ekrandan, 02:30:00):

- Titreşim yapılacağı için `android.permission.VIBRATE` izni alınır (`minSdkVersion` 15).
- `.AlarmActivity` activity'si `MAIN` aksiyonu ve `LAUNCHER` kategorisiyle tanımlanır.
- `<receiver android:name="MyBroadcastReceiver">` herhangi bir aksiyon belirtilmeden tanımlanır.

Receiver'a aksiyon verilmemesinin nedeni, burada hiçbir sistem olayının izlenmemesidir. Düğmeye basıldığında zamanlayıcı kurulur; süre dolunca `AlarmManager` `PendingIntent`'i çalıştırır, `MyBroadcastReceiver` bu intent'i `onReceive`'in intent parametresiyle alır ve işi yapar. Böylece sistem olayı izlemeden, uygulamaya özel bir sayaç bittikten sonra yapılacak işin pending intent üzerinden nasıl atanacağı gösterilmiş olur. Bu iş bir kez gerçekleşir.

## 17. Sticky Broadcast'ler ve Sürüm Değişiklikleri

Hoca sticky (yapışkan) intent'lerin farklı bir yapı sunduğunu söyledi. Onun anlatımına göre normalde bir olay izlendiğinde olay gerçekleşince kayıt silinir ve iş biter; her gerçekleştiğinde yakalanmak isteniyorsa sticky intent tanımlanır. Slayttaki örnekte pil değişikliğini izlemek için bir `IntentFilter` tanımlanıyor, ilgili context ile kaydediliyor, sonra pilin durumuna (şarj ediliyor mu, dolu mu) bakılıyor. Böylece telefon her USB'ye ya da prize takıldığında, yani her şarj başlangıcında bu durum yakalanabiliyor.

> **Ders sonrası not:** Hocanın anlatımı sticky broadcast'in temel özelliğini tam vermiyor. Sticky broadcast'te sistem son yayınlanan intent'i saklar; `ACTION_BATTERY_CHANGED` gibi yapışkan bir aksiyon için `registerReceiver(null, filter)` çağrısı, receiver vermeden bile son pil durumunu içeren intent'i hemen döndürür. Uygulamaların kendi sticky broadcast'lerini göndermesi (`sendStickyBroadcast`) büyük olasılıkla API 21'den beri kullanımdan kaldırılmıştır.

Slaytta ayrıca Android 7, 8 ve 9'dan itibaren geçerli değişiklikler listeleniyor. Örneğin Android 9'dan itibaren `NETWORK_STATE_CHANGED_ACTION` ile Wi-Fi üzerinden daha az bilgi yayınlanıyor, SSID gibi bilgiler paylaşılmıyor. Android, broadcast'lerin manifest'te tanımlanması yerine sistem olaylarının dinamik olarak kaydedilmesini öne çıkarıyor; bazı sistem olaylarını manifest'e koymak güvenlik açıkları yaratabildiği için her yeni API seviyesinde bazı broadcast'lerin dinamik kaydı önerilmeye başlandı. Bunlar statik olarak tanımlanırsa hata mesajı alınır ve izlenemez. Listesi developer.android.com'da bulunur.

## 18. Broadcast Receiver Alternatifleri ve Son Sorular

Slaytta iki alternatif veriliyor (ekrandan, 02:35:00):

- **LocalBroadcastManager:** Yalnız uygulama içindeki broadcast'ler için geçerlidir; activity'ler arası paylaşımlar bu yolla yönetilir ve kaynak tüketimi açısından tercih edilmelidir.
- **Bir işi zamanlamak (JobScheduler):** Bir iş, alınan bir sinyale ya da tetikleyiciye göre çalıştırılabilir; dinlenen broadcast'in yerini bir iş alabilir. `JobScheduler` işin biteceğini garanti eder ama ne zaman çalışacağına zaman ve koşullar gibi sistem etkenlerine bakarak karar verir. İş oluştururken `onStartJob` metodu yazılır; bu metot ana thread'de çalıştığı için işini sınırlı sürede bitirmelidir, karmaşık mantık gerekiyorsa bir arka plan görevi başlatılmalıdır. Metodun dönüş değeri boolean'dır: `true` bazı işlerin hâlâ sürdüğünü, `false` işin bittiğini belirtir.

**Soru:** JobScheduler, WorkManager'dan farklı bir şey mi?
**Cevap:** Biraz farklı. Temel mantıkları birbirine benzese de bu yapılar Android 5-6 sonrasında yavaş yavaş ortaya çıktı. Hoca, sonraki konuda arka plan görevlerini anlatırken bu yapıların ne zaman kullanılacağını, artı ve eksilerini karşılaştıracaklarını söyledi: bazen işin ne zaman yapılacağına Android karar verir ve kesin bir zaman verilmez; bazen iş tam belirli bir saatte yapılmak istenir; bazen tamamen servis olarak çalışması istenir; bazen de uygulama içinde arayüzün donmaması için asenkron görevler (async task) kullanılır. `JobScheduler` özellikle daha sonra gerçekleştirilecek işlerin takibini yapar; işler atanıp zamanlandıktan sonra zamanı gelince arka planda çalışır.

Hoca broadcast receiver'ları şöyle özetledi: sistem ve uygulama seviyesindeki değişiklikleri izlemek üzerine kurulu, publish-subscribe mantığıyla gerçeklenmiş yapılardır. Mutlaka `onReceive` metoduna ihtiyaç duyarlar. Manifest'te tanımlanabilirler; Android izin veriyorsa uygulama çalışmıyorken de izleme yapılır. Context ile de kaydedilebilirler; o zaman yalnız belirlenen activity ya da application context'i içinde izleme yapılır.

**Soru:** Pending intent ya da sticky intent ile başlatılan bir broadcast işlemi varken uygulama son uygulamalar listesinden kapatılırsa broadcast'ler çalışmaya devam eder mi?
**Cevap:** Uygulama kapanırken kayıt zaten siliniyor; nasıl kaydedildiyse öyle silinir. Bu yüzden context-registered receiver kullanmak daha anlamlıdır: `onPause`, `onStop` ya da `onDestroy` içinde `unregisterReceiver` çağrıldığında, uygulama kapanırken izlemeyi bırakmak istendiği söylenmiş olur. Manifest-declared receiver biraz eski usul kaldı.

**Soru:** Uygulama kapandığında bile çalışmaya devam ediyorsa bu, arka plan işlemleri için bir yöntem olabilir mi?
**Cevap:** Servis örneği üzerinden düşünülebilir: servis çalıştırıldıktan sonra uygulama kapatılsa da servis arka planda çalışmaya devam edebilir. Servis unbind ya da stop edildiğinde, kapanırken kaydettiği receiver'ın kaydını silebilir ve izlemeyi bitirebilir. Activity'nin kapanması, uygulamanın kapanması ve servisin kapanması birbirinden farklı şeylerdir.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:35:44)

Su terazisi kullanmadan, telefonla bir yüzeyin eğimli olup olmadığı anlaşılabilir mi? Hangi sensör kullanılır?

> **Çözüm (derste verildi):** Oryantasyon sensörü yazılımsaldır ve kullanımdan kaldırılmıştır. Kaba bir ölçüm için ivmeölçer yeterlidir: düz yüzeyde bir eksen yaklaşık 9,81 m/s², diğer iki eksen yaklaşık 0 gösterir. Eğimli yüzeyde yerçekimi ivmesi eksenlere dağılır. Jiroskop bu iş için gerekli değildir.

### Soru 2 (derste sözlü, 00:19:10)

50 Hz örnekleme frekansındaki bir sensör kaç milisaniyede bir veri toplar?

> **Çözüm (derste verildi):** Saniyede 50 ölçüm yapılır; $1000 / 50 = 20$, yani yaklaşık 20 ms'de bir ölçüm.

### Soru 3 (derste sözlü, 01:02:14)

Üç adımlı bir uygulama yazın: (1) telefondaki sensörleri listeleyip ekrana yazdırın; (2) telefon bir yüzeye konduğunda yüzeyin eğimli mi düz mü olduğunu ekrana (ör. toast ile) yazdırın; (3) yakınlık sensöründen değer okuyun (cm ya da yakın/uzak).

> **Çözüm (derste verilmedi):** Aşağıdaki iskelet derste yazılmadı; ajan tarafından hazırlandı ve derlenmedi (Android projesi gerektirir).
>
> - Liste: `sensorManager.getSensorList(Sensor.TYPE_ALL)` ile alınan her `Sensor` için `getName()` bir listeye eklenir ve `ListView` ile gösterilir (derste bir öğrenci `BaseAdapter` kullandı).
> - Eğim: `TYPE_ACCELEROMETER` ve `TYPE_PROXIMITY` için `onResume`'da `registerListener`, `onPause`'da `unregisterListener` çağrılır. `onSensorChanged` içinde ivmeölçer için $|x| < e$, $|y| < e$ ve $|z - 9{,}81| < e$ ise (telefon ekranı yukarı bakacak şekilde yatırılmışsa) "düz", değilse "eğimli" yazılır; $e$ eşiği düz bir referans yüzeyde gözlenen sapmaya göre biraz daha büyük seçilir.
> - Yakınlık: `event.values[0]` okunur; bazı cihazlarda cm, bazılarında yalnız iki değer (yakın/uzak) gelir. Değer, `sensor.getMaximumRange()` ile karşılaştırılarak "uzak" (en büyük değere eşit) ya da "yakın" diye de yazdırılabilir.

### Soru 4 (derste sözlü, 02:42:43)

İvmeölçerin x ve y değerleri sıfırken z de sıfır ölçülürse ne anlaşılır?

> **Çözüm (derste verildi):** Üç eksen birden sıfırsa telefon yerçekimini hissetmiyordur; büyük olasılıkla serbest düşüştedir (ya da çok hızlı aşağı inen bir asansördedir). Bu yüzden eğim kontrolünde z ekseni de denetlenebilir.

### Soru 5 (derste sözlü, 02:11:05)

Pending intent nedir, ne zaman kullanılır?

> **Çözüm (derste verildi):** Gerçekleştirilmesi için istek başlatılmış ama henüz tamamlanmamış bir intent'tir. Broadcast receiver'larda ileriye dönük bir aksiyon tanımlarken, yani iş daha sonra yapılacaksa kullanılır. Derste `AlarmManager` alıştırmasında girilen süre dolunca `MyBroadcastReceiver`'ı tetiklemek için kullanıldı (bkz. bölüm 12.4'teki ders sonrası not).

### Soru 6 (ekrandan, 02:25:00)

"Sending with permissions" ve "Receiving with permissions" başlıklı koddaki `SEND_SMS` izni ve `AIRPLANE_MODE` aksiyonu ne anlatıyor?

> **Çözüm (derste verildi):** Receiver uçak modu değişikliğini izliyor; bu aksiyon için ekstra izin gerekmez. `SEND_SMS` izni, broadcast'in yalnız bu izne sahip taraflarca gönderilip alınmasını sağlar: gönderen `sendBroadcast(intent, Manifest.permission.SEND_SMS)` ile gönderir, alan `android:permission` özniteliğiyle ya da `registerReceiver(receiver, filter, Manifest.permission.SEND_SMS, null)` ile alır, izin manifest'te `uses-permission` ile bildirilir. İzin yoksa iletişim gerçekleşmez; bu da güvenliği artırır.

### Soru 7 (derste sözlü, 02:38:19)

Telefon şarja takıldığı anda uygulamanın "telefon şarj oluyor" diye bir toast mesajı göstermesini sağlayın.

> **Çözüm (derste verilmedi):** Ajan tarafından hazırlanan iskelet, derlenmedi. Bir `BroadcastReceiver` yazılır; `onReceive` içinde `Toast.makeText(context, "Telefon şarj oluyor", Toast.LENGTH_SHORT).show()` çağrılır. Activity'nin `onResume`'unda `IntentFilter filter = new IntentFilter(Intent.ACTION_POWER_CONNECTED); registerReceiver(receiver, filter);`, `onPause`'unda `unregisterReceiver(receiver);` çağrılır. Uygulama kapalıyken de yakalanması isteniyorsa receiver manifest'te `ACTION_POWER_CONNECTED` aksiyonuyla tanımlanabilir; ancak Android 8'den itibaren bu aksiyon büyük olasılıkla manifest ile kaydedilemeyen (implicit) broadcast'ler arasındadır, bu yüzden context ile kayıt tercih edilmelidir.

## Dersin Toparlaması

Dersin ilk yarısında Android sensör framework'ü tamamlandı. `SensorManager` ile sensörlerin bulunması ve özelliklerinin okunması, `SensorEventListener` ile değerlerin `onSensorChanged` içinde `event.values` dizisinden alınması, örnekleme hızının `SENSOR_DELAY_*` sabitleriyle seçilmesi ve kayıt/kayıt silme işinin yaşam döngüsünde çift olarak yapılması görüldü. Continuous, on-change ve one-shot raporlama modları; hareket, pozisyon ve çevresel sensörler; kalibre olan ve olmayan sensörler ele alındı. Eğim örneğiyle ivmeölçerin tek başına kaba bir su terazisi olarak kullanılabileceği gösterildi; Android Studio'daki örnek kodda ışık ve ivmeölçer sensörleri birlikte dinlendi.

İkinci yarıda broadcast receiver'lar işlendi: publish-subscribe mantığı, sistem ve custom broadcast'ler, manifest-declared ve context-registered receiver'lar, sıralı/normal/yerel broadcast gönderme, izinlerle kısıtlama, receiver'dan servis başlatma, `AlarmManager` ile `PendingIntent` kullanımı, sticky broadcast'ler ve `LocalBroadcastManager` ile `JobScheduler` alternatifleri. Hoca, bir sonraki konuda arka plan görevlerini (background task), bildirimleri ve ardından konum tabanlı servisleri işleyeceklerini, `JobScheduler`, `WorkManager` ve servislerin ne zaman tercih edileceğini orada karşılaştıracaklarını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
