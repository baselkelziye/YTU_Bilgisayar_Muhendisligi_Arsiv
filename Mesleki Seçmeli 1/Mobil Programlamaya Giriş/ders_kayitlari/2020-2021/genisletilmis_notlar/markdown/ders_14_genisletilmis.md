# Ders 14 Genişletilmiş Notu: Konum Tabanlı Servisler, Geofencing, Google Maps API ve Uygulama Yayınlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Konum Bilgisi Neden Önemli?
- 2. Konum Bilgisinin Kaynakları
- 3. Android'de Konum Erişim Türleri
- 4. Konum İzinlerini İstemek
- 5. Fused Location Provider ve Son Bilinen Konum
- 6. Pil Optimizasyonu
- 7. Doğruluk, Sıklık ve Gecikme
- 8. Konum Kullanım Senaryoları
- 9. Konum İsteği, Ayarlar ve Güncellemeler
- 10. Arka Planda Konuma Erişim
- 11. Geofencing
- 12. Geofence'leri Yeniden Kaydetmek
- 13. Google Maps API ile Harita Eklemek
- 14. Harita Türleri ve Başlangıç Ayarları
- 15. İşaretçiler, Kamera ve Konum Katmanı
- 16. Haritalarla İlgili Sorular: Önbellek, Ücretlendirme, Statik ve Dinamik Harita
- 17. Dersin İçeriği Üzerine Kısa Bir Değerlendirme
- 18. Uygulamayı Google Play'de Yayınlamak

## 1. Konum Bilgisi Neden Önemli?

Dönemin son dersinde konum tabanlı servisler (location-based services) ve haritalar işlendi. Hoca bu konunun çok önemli olduğunu, çünkü konum bilgisini kullanan uygulamaların sayısının yıllar içinde çok arttığını söyledi. Bugün neredeyse hiçbir yere telefonsuz ya da akıllı saatsiz gitmiyoruz. Ebeveynler çocuklarını telefon ve saatle takip ediyor. Araçla bir yerden bir yere giden insanların çoğu adresi aklında tutmuyor, hangi yollardan gittiğini hatırlamıyor, telefona güveniyor. Bu yüzden telefonun konum bilgisini ne kadar kaliteli sağladığı çok önemli.

## 2. Konum Bilgisinin Kaynakları

Hoca konuya bir soruyla girdi: Konum bilgisini kaç farklı yöntemle elde edebiliriz? Bir öğrenci sensörleri, baz istasyonlarını ve sensör olarak Wi-Fi, Bluetooth ve GPS'i saydı. Hoca kaynakları şöyle sıraladı:

- **Uydu (GPS):** En yüksek doğrulukla bilgi sağlayan kaynaktır. Global Positioning System ABD'nin sistemidir; Rusya'nın GLONASS'ı, Hindistan'ın ve Çin'in (BeiDou) sistemleri de vardır. Hepsine genel olarak "GPS" deriz: uydu üzerinden konum belirleme.
- **Baz istasyonları:** Telefonun iletişim kurduğu baz istasyonları üzerinden konum elde edilir.
- **Wi-Fi erişim noktaları:** Erişim noktalarının konumları bilindiği için bunlar üzerinden yüksek çözünürlükte bilgi alınabilir.
- **Başka uygulamanın aldığı konum:** Sizin uygulamanız o anda bir istek yaptı ve başka bir uygulama beş saniye önce konum almıştı. Uygulamanız düşük enerji modunda ya da "no power" modunda konum istiyorsa, bilgi bu fiziksel kaynaklardan değil, önceki uygulamanın aldığı sonuçtan gelir. O uygulama fiziksel kaynakları kullanmıştır, ama sizin uygulamanız ekstra enerji harcamamış olur.

Yani fiziksel olarak konumu elde ettiğimiz üç kaynak vardır: GPS, Wi-Fi ve baz istasyonu.

> **Ders sonrası not:** Hoca Wi-Fi erişim noktalarının "sabit bir IP'si olduğunu ve bu IP'lerin konumlarının belli olduğunu" söyledi. Wi-Fi ile konum belirleme büyük olasılıkla IP adresine değil, erişim noktalarının donanım adreslerini (BSSID) ve konumlarını tutan veritabanlarına ve ölçülen sinyal gücüne dayanır.

### 2.1 Şehirde ve kırsalda kaynak seçimi

Şehir yaşamında baz istasyonu ve Wi-Fi erişim noktalarını kullanmak akıllıcadır, çünkü daha az enerji tüketirler. Mesafe açısından Wi-Fi en yakın, baz istasyonu biraz daha uzak, uydu ise en uzak kaynaktır. GPS kullanımı oldukça yüksek enerji tüketir.

Kırsalda ise baz istasyonu ya da erişim noktası uzakta olabilir. Bu da konumun doğruluğunu ve hassasiyetini etkiler. Üretilen konumu bir nokta ve onun çevresinde bir çember olarak düşünebiliriz. Gerçek konumunuz bu çemberin içinde herhangi bir yerde olabilir. Çember büyükse hassasiyet düşüktür. Yüksek hassasiyetle doğru tahmin yapabilmek için çemberin küçük olması gerekir. Bunun için ya GPS'ten konum alınmalı ya da yakın bölgede birden fazla baz istasyonu veya erişim noktası bulunmalıdır. Bu durumda üçgenleme (triangulation) yaklaşımıyla, gelen sinyallerin kuvvetine bağlı bir hesap yapılır ve yaklaşık konum gönderilir.

> **Ek bilgi (derste anlatılmadı):** Sinyal gücünden mesafe tahmin edip birden fazla vericiye olan uzaklıklarla konum bulmaya teknik olarak trilaterasyon denir. Üçgenleme (triangulation) aslında açı ölçümüne dayanır, ama günlük kullanımda iki terim çoğu zaman birbirinin yerine kullanılır.

## 3. Android'de Konum Erişim Türleri

Donanım tarafında konumun nasıl üretildiğini gördükten sonra Android işletim sistemine dönüldü. Android iki tür konum erişimi sunar: ön plan konumu (foreground location) ve arka plan konumu (background location) (ekrandan, 00:20:00). Eskiden bu ayrım yoktu. Enerji tüketimi nedeniyle ikiye ayrıldı ve Android'in arka plan işlerini sınırlamaya dayalı bir stratejisi var.

Bu yüzden Android'den konum izni isterken artırımlı (incremental) bir yaklaşım izlenmelidir: önce ön plan izni istenir. Bu yetmiyorsa, ihtiyaç varsa ve geçerli bir sebep varsa arka plan izni istenir. Doğrudan arka plan izni istemek Android'in hiç istemediği bir durumdur, çünkü gereksiz enerji tüketimi ve kişinin sürekli izlenmesi söz konusudur.

### 3.1 Ön plan konumu

Ekrandaki tanıma göre, uygulamanın bir özelliği konum bilgisini yalnız bir kez ya da belirli bir süre için paylaşıyor veya alıyorsa, o özellik ön plan konum erişimi gerektirir (ekrandan, 00:20:00). Örnekler:

- Navigasyon uygulamasında adım adım yol tarifi. Bir yerden bir yere gidene kadar konum sağlanır. Uygulama kapatılınca artık konuma ihtiyaç yoktur.
- Mesajlaşma uygulamasında birine bulunduğunuz konumu göndermek. Bu anlık bir bilgi gönderimidir.

Sistem, uygulamanın şu durumlardan birinde konuma eriştiğinde onu ön plan konumu kullanıyor sayar:

- Uygulamaya ait bir aktivite görünürdür.
- Uygulama bir ön plan servisi (foreground service) çalıştırıyordur. Ön plan servisi çalışırken sistem kalıcı bir bildirim gösterir. Uygulama arka plana geçse de (örneğin kullanıcı Home tuşuna basınca ya da ekranı kapatınca) erişim sürer.

Bu ayrım Android 8 ile önümüze gelmeye başladı, 9'da belirginleşti, 10 ve 11'de çok net hâle geldi. Amaç hem daha az enerji tüketmek hem de güvenlik açıklarını azaltmaktır. Android 10 ile 11 arasında da farklar var: birinde zorunlu olan, diğerinde önerilen (recommended) durumdadır.

Android 10 (API 29) ve sonrasında ön plan servisinin tipi manifestte mutlaka bildirilmelidir. Ayrıca iki izinden biri bildirilir (ekrandan, 00:25:00):

```xml
<!-- Recommended for Android 9 (API level 28) and lower. -->
<!-- Required for Android 10 (API level 29) and higher. -->
<service
    android:name="MyNavigationService"
    android:foregroundServiceType="location" ... >
    <!-- Any inner elements would go here. -->
</service>
```

```xml
<manifest ... >
  <!-- To request foreground location access, declare one of these permissions. -->
  <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
  <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
</manifest>
```

### 3.2 Kaba konum ve hassas konum

`ACCESS_COARSE_LOCATION`, istenen konumun kabaca bir bilgi olduğunu söyler. `ACCESS_FINE_LOCATION` ise kesin (exact) bir bilgiye ihtiyaç olduğunu ve Android'den mümkünse elindeki en iyi seçeneği kullanmasının istendiğini belirtir. Bunlar arka planda işletim sistemi tarafından yönetilir. Kaba konum istendiğinde bir blok kadar hata yapma olasılığı vardır.

Navigasyonda bu istenmeyen bir durumdur: Belki bir sokak önce döneceksiniz, ama o hassasiyette bilgi gelmediği için sokağı kaçırırsınız. Bu yüzden navigasyonda hassas konum önemlidir.

Hava durumu uygulamasını düşünün. Nereye giderseniz oranın hava durumunu görmek istersiniz. İstanbul'dan Antalya'ya gittiğinizde, hatta İstanbul ile Kocaeli arasında geçtiğinizde bu değişimi yakalamak yeterlidir. Burada hassas konum talebine gerek yoktur; kaba konumla yetinilebilir.

"Daha iyisini her zaman isterim" demenin bir sakıncası var mı? Evet: daha çok enerji tüketmek gerekir. Gereksiz yere hassas bilgi istiyorsanız onun hesaplanması için daha çok enerji harcamayı göze almanız gerekir.

### 3.3 Arka plan konumu

Arka plan konumu iki durumda istenir: bir kişinin hareketinin sürekli izlenmesi gerekiyorsa ya da Geofencing API kullanılıyorsa (ekrandan, 00:30:00). Ekrandaki örnekler:

- Aile konum paylaşımı uygulamasında kullanıcının aile üyeleriyle konumunu sürekli paylaşması.
- Bir IoT uygulamasında kullanıcının ev cihazlarını, evden çıkınca kapanacak ve eve dönünce açılacak şekilde ayarlaması.

Sürekli izleme teknik olarak hoş bir şey değil. Ama ebeveynler, çocuklarının zarar görmemesi için son yıllarda saat ve telefonla takibi tercih ediyor. Çocuğun gün boyu konumu aktarılacağı için, uygulama kullanılırken değil, telefon kilitliyken de konum üretebilecek bir ayar gerekir. Bu ayar arka plan konumu üzerinden geçer.

Bir başka örnek: Evden ya da iş yerinden ayrılırken bir şeyi açık unutup unutmadığınızın otomatik kontrol edilmesi. Bugünkü evler yavaş yavaş buna doğru gidiyor. Bir IoT cihazı, siz evden uzaklaşıp belli bir mesafenin dışına çıkınca "ışık açık kaldı", "televizyonu açık unuttun" diye uyarır. Belli bir yeri terk ettiğinizde uyaran bu yapı da sürekli arka plan konum takibi gerektirir.

Geofencing burada devreye girer. Coğrafi çitler (geographical fence) tanımlarsınız; bunlar 100 metreden 1 km'ye, 5 km'ye, hatta daha büyüğe kadar değişebilir. Merkezini ve yarıçapını verdiğiniz bölgeye girip girmediğiniz, çıkıp çıkmadığınız ya da içeride kalıp kalmadığınız izlenebilir. Bunu hatırlatıcılarda da görürsünüz: Normalde bir iş için saat kurarsınız, ama artık bir bölgeye girdiğinizde hatırlatılacak bir not ekleyebilirsiniz. Yarın işe gidince sabah ilk yapmanız gereken bir şey ya da yanınıza almanız gereken bir şey varsa, saatten bağımsız olarak hatırlatılabilir. Bir bölgeden geçerken bir şey almanız gerekiyorsa "bu bölgeye girdiğim anda beni uyar" diyebilirsiniz. Böylece hatırlatıcılar yalnız zamana değil mekâna da bağlanır.

Android 10 ve sonrasında `ACCESS_BACKGROUND_LOCATION` izni manifeste mutlaka eklenmelidir. Daha eski sürümlerde uygulama ön plan konum iznini alınca arka plan iznini de otomatik alırdı (ekrandan, 00:30:00):

```xml
<manifest ... >
  <!-- Required only when requesting background location access on
       Android 10 (API level 29) and higher. -->
  <uses-permission android:name="android.permission.ACCESS_BACKGROUND_LOCATION" />
</manifest>
```

## 4. Konum İzinlerini İstemek

Hoca şunu özellikle vurguladı: Mümkünse bütün konum erişimlerini manifestte statik tanımlamak yerine çalışma zamanında (runtime) istemek güvenlik açısından önemlidir. Manifestte alınan izinlerde kullanıcı bir kez izin verince uygulama konumu her durumda sürekli kullanabilir. Artık uygulamalarda "Allow once", "Allow while using the app" gibi seçenekler var. Böylece kullanıcı konumunu başka bir uygulamayla sürekli paylaşmamış olur.

> **Hocanın vurgusu:** Bu ayarlar oldukça önemli. Konum erişimlerinizi mümkünse çalışma zamanında `checkSelfPermission` metodu üzerinden alın.

Daha önce arka plan konum izni ön plan izniyle birlikte doğrudan verilirdi; böyle bir ayar yoktu. Hem güvenlik hem pil tüketimi açısından ikisi birbirinden ayrıldı.

Çalışma zamanında konum istendiğinde kullanıcı üç seçenekli bir iletişim kutusu görür: "While using the app", "Only this time" ve "Deny". Hangi kutunun çıkacağı istenen konum erişim türüne bağlıdır.

Dikkat edilmesi gereken nokta sıradır: önce ön plan erişimi istenir, gerçekten gerekiyorsa sonra arka plan erişimi istenir. Örneğin geçtiğiniz bölgelerdeki benzin istasyonlarını ya da alışveriş merkezlerini görmek istiyorsanız arka planda takip gerekebilir. Ama yalnız o anki konumu (current location) görmek için arka plan erişimi kesinlikle istenmemelidir.

## 5. Fused Location Provider ve Son Bilinen Konum

Konum bilgisini nereden alacağız? Eskiden `LocationManager` vardı; artık pek kullanılmıyor. Uzun süredir bu hizmet Google Play Services üzerinden veriliyor. Bunun için Android Studio'da SDK içinden Google Play Services kurulmalıdır. Dosyalar yüklendikten sonra `FusedLocationProviderClient` sınıfıyla istenen konum bilgisi alınır.

Ekrandaki adımlar şunlardır: Google Play Services'i kurmak, uygulama izinlerini belirtmek, konum servisleri istemcisini oluşturmak ve son bilinen konumu almak (ekrandan, 00:35:00). Örnekte manifestte kaba konum izni tanımlanmıştır:

```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.google.android.gms.location.sample.basiclocationsample" >

  <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION"/>
</manifest>
```

`onCreate` içinde `FusedLocationProviderClient` türündeki değişkene `LocationServices.getFusedLocationProviderClient` ile atama yapılır. Hemen ardından bu değişken üzerinden `getLastLocation()` çağrılarak telefonda en son kaydedilmiş konum istenir. Bu konum başka bir uygulama tarafından üretilmiş de olabilir.

```java
private FusedLocationProviderClient fusedLocationClient;

// ..

@Override
protected void onCreate(Bundle savedInstanceState) {
    // ...

    fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
}
```

```java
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

Bilgi istendiğinde iki durum vardır: elinizde bilgi olabilir ya da olmayabilir. Bilgi varsa `onSuccess` çalışır ve işinizi yaparsınız. Çeşitli nedenlerle `addOnSuccessListener` yerine `addOnFailureListener` çalışabilir; onu da kodlamak gerekir.

### 5.1 Konum nesnesi neden null olabilir?

Hoca sordu: `onSuccess` çalıştı ama konum nesnesi boş, yani `null` döndü. Bunun sebebi ne olabilir? Bir öğrenci sensörde donanım arızası olabileceğini söyledi. Bir başka öğrenci telefonun çekmemesini önerdi. Hoca cevapları şöyle tamamladı: telefonun çekmemesi, konum özelliğinin bilinçli olarak kapatılması (uçak modu ya da GPS'in kapalı olması), Wi-Fi ya da baz istasyonuna bağlantı olmaması, uydu bağlantısı için fiziksel ya da hava şartlarının uygun olmaması.

Slayttaki durumlar da bunlardır:

- Cihazda konum kapalıysa `null` döner.
- Cihaz konumunu hiç kaydetmemişse. Bu yeni bir cihaz ya da fabrika ayarlarına döndürülmüş bir cihaz olabilir (ekrandan, 01:10:00).
- Cihazdaki Google Play Services yeniden başlamışsa ve servisler yeniden başladıktan sonra konum isteyen etkin bir Fused Location Provider istemcisi yoksa. Bunu önlemek için yeni bir istemci oluşturup konum güncellemelerini kendiniz isteyebilirsiniz (ekrandan, 01:10:00).

Hoca ayrıca, eski bir Fused Location Provider'ın bellekte asılı kalması ve içeriğinin dolmamış olması gibi sorunlardan da söz etti.

**Soru:** Konum `null` dönüyorsa `onSuccess` neyin başarısıdır? Sanki konum alınmış gibi oluyor ama değer boş geliyor. **Cevap:** `onSuccess` genellikle konum bilgisine erişimin mümkün olduğunu gösterir. Örneğin GPS'e erişimde sorun yoktur ama GPS kapalıdır. Donanım açısından sorun yok, ama yazılım açısından bilgi edinilemiyorsa `null` döner. Diğer durumda (`onFailure`) ise ilgili donanımla iletişim kurulamamıştır.

### 5.2 Son bilinen konuma ne kadar güvenilir?

`getLastLocation` ile alınan bilgi hatalı olabilir. En son gelen bilginin kesinlikle doğru olduğunu söyleyemeyiz. O andaki bir hesaplama hatası olabilir ya da bilgi eski olabilir: Saat ikide istediniz, ama uygulamalarınızın hiçbiri konum üretmediği için en son konum dün gece ya da sabah kalktığınızda üretilmiş olabilir.

Bu yüzden bazı kontroller yapmakta fayda var:

- Konumun ne kadar yeni olduğuna dair bir zaman kontrolü.
- Konumun daha önce, yakın zamanda üretilmiş konumlarla uyumlu olup olmadığı. Çok kısa sürede bambaşka bir yeri gösteriyorsa cihaz yanlış veri üretmiş demektir.

Bu kontroller zorunlu değil ama önerilir. Hoca önceki yıllarda verdikleri konum tabanlı ödevlerden bir örnek verdi: Öğrenciler, üniversitenin giriş kapısındayken konumun bir anda kampüsün ortasını gösterdiğini söylemişti. Rota çizdirilirken, noktalar ip gibi birbirine bağlanırken bir yerde çok ciddi bir zikzak çıkmış, çok uzak bir nokta gösterilmişti. Bu, verinin yanlış üretildiğinin açık bir işaretidir. Hızınız ve üretilen veriler bellidir. Aralarındaki ilişki kontrol edilip yazılımla düzeltilmeli ya da veriler bir ön işlemden geçirilmelidir.

## 6. Pil Optimizasyonu

Konum tabanlı servislerde birinci ölçüt doğru konum üretmek, ikincisi pil optimizasyonudur. Android 8'den itibaren arka plan işleri için yeni kurallar geldiği önceki hafta konuşulmuştu. 10 ve 11'deki arka plan konum ayrımı da bunu daha iyi yönetmek için bir düzenlemedir. Ekrandaki üç madde şunlardır (ekrandan, 00:40:00):

1. Arka planda konum toplama kısıtlanır (throttle); konum saatte yalnız birkaç kez hesaplanır ve iletilir.
2. Wi-Fi taramaları daha tutucudur; cihaz aynı sabit erişim noktasına bağlı kaldığı sürece konum güncellemeleri hesaplanmaz.
3. Geofencing tepki süresi onlarca saniyeden yaklaşık iki dakikaya çıkar. Bu değişiklik pil performansını belirgin biçimde, bazı cihazlarda 10 kata kadar iyileştirir.

Arka plan konumu istense bile bu kısıtlamalar yüzünden, kullanılan uygulamaya ve gerekçelere bağlı olarak saatte yalnız birkaç konum üretilebilir. Dakikada bir konum almak isteyebilirsiniz, ama pil durumu ve izinler nedeniyle bu saatte bir, iki, üç ya da dört konuma düşebilir. Bazen daha hızlı, bazen daha yavaş veri gelir. Bu hiçbir zaman gözden kaçırılmamalıdır.

GPS kullanılmayıp Wi-Fi ile idare edilen yerlerde Android, aynı Wi-Fi ağına bağlı kaldığınız sürece o konumdan pek ayrılmadığınızı anlar ve ekstra enerji harcamaz. Hem konumu almış olursunuz hem de oradan ayrılmadığınız sürece ek hesaplama yapılmaz.

Geofence tarafında, bir bölgeden çıkıp çıkmadığınız belirli aralıklarla kontrol edilir. Bu gecikme onlarca saniye mertebesindedir ve yaklaşık iki dakikaya kadar çıkabilir. Evden ayrıldığınızda çizgiyi geçtiğiniz anda değil, kontrol yapıldığında bilgi gelir. Kontroller ne kadar seyrek ve aralık ne kadar açık olursa pil performansı o kadar yükselir.

## 7. Doğruluk, Sıklık ve Gecikme

Pil tüketimini doğrudan etkileyen üç temel parametre vardır: istenen doğruluk (accuracy), konuma ne sıklıkla ihtiyaç duyulduğu (frequency) ve konumun ne gecikmeyle ulaşacağı (latency).

### 7.1 Doğruluk

Doğruluk ayarı `setPriority` ile yapılır ve dört kademe vardır:

- **Yüksek doğruluk (`PRIORITY_HIGH_ACCURACY`):** Bütün seçenekler devreye girer ve elde edilen bütün bilgilerle mümkün olan en yüksek hassasiyette konum üretilir. Doğal olarak en çok enerji tüketen seçenektir.
- **Dengeli güç (`PRIORITY_BALANCED_POWER_ACCURACY`):** GPS yerine mümkünse Wi-Fi ya da baz istasyonlarından gelen bilgi kullanılır ve güç tüketimi dengelenir. En sık kullanılan ve önerilen seçeneklerden biridir.
- **Düşük güç (`PRIORITY_LOW_POWER`):** Pil tüketimini en aza indirecek biçimde düzenlenmiştir. Telefon zaten baz istasyonuyla iletişimde olduğu için o sinyaller kullanılır. Doğruluğu çok yüksek değildir. Belgelerde kaba, şehir düzeyi denir; çoğu zaman bundan daha iyi sonuç verir ama garantisi yoktur. En kötü ihtimalle şehir düzeyinde bir hata payı olur. Günümüzde baz istasyonları sık yerleştirildiği için genelde daha doğru değer elde edilir.
- **Güç yok (`PRIORITY_NO_POWER`):** Uygulama tamamen başka uygulamaların ürettiği konuma bağlı çalışır. Başka uygulama konum üretmiyorsa bilgi gelmez; bu risk alınır. En son ne zaman bir değer üretildiyse onu kullanan bir yapı gibi düşünülebilir. Ama neredeyse hiç enerji tüketilmez.

### 7.2 Sıklık

Sıklık milisaniye cinsinden verilir, ama genelde saniye mertebesinde konum üretilir: 5000, 10000, 2000, 1000 gibi değerler kullanılır. Konum tabanlı işlerde saniyede birden fazla istek pek mümkün değildir. En yüksek sıklık saniyede bir istektir ve bu da çok yüksek bir taleptir; hızlı hareket eden araçlarda navigasyon gerektiğinde kullanılabilir.

Ekrandaki iki metot şunlardır (ekrandan, 01:00:00):

- `setInterval()`: Konumun uygulamanız için hangi aralıkla hesaplanacağını belirler.
- `setFastestInterval()`: Başka uygulamalar için hesaplanan konumun uygulamanıza hangi aralıkla iletilebileceğini belirler.

Hoca `setFastestInterval`'in mantığını işleme süresi üzerinden anlattı. Konumu aldıktan sonra işlemek için bir süreye ihtiyacınız vardır. İşleme süreniz istek aralığından uzunsa o sıklıkta veri almanın anlamı yoktur, çünkü yeni bilgi eskisi işlenmeden gelir. Ama bazı durumlarda veriyi çok hızlı işleyebilirsiniz. Daha hızlı bilgi alma şansı varsa bunu `setFastestInterval` ile tanımlayıp Android'den isteyebilirsiniz. Örneğin standart olarak 10 saniyede bir veri istiyorsunuz, ama belli anlarda 5 saniyede bir veriye ihtiyaç var. `setFastestInterval` 5 saniye yapılırsa işletim sistemi uygun olduğu dönemlerde 5 saniyede bir veri verebilir.

### 7.3 Gecikme

`setMaxWaitTime` ile gecikme ayarlanır. Bir istek sıklığınız, bir de konumun size iletilme süreniz vardır. Gecikmeyi biraz artırarak konumları daha sık hesaplatıp uygulamaya daha seyrek iletilmesini sağlayabilirsiniz; örneğin geofence tarafında çalışırken. Bu sayede hem veri hem pil tüketimi açısından avantaj sağlanır. Ekranda ayrıca geofence kullanırken nasıl güç tasarrufu yapılabileceği anlatılıyordu.

> **Ek bilgi (derste anlatılmadı):** `setMaxWaitTime` ile verilen süre `setInterval` değerinden büyükse, sistem konumları toplu (batch) hâlde biriktirip tek seferde teslim eder. Örneğin aralık birkaç saniye, bekleme süresi birkaç dakika ise konumlar birkaç dakikada bir liste olarak gelir; uygulama daha az uyandırılır.

## 8. Konum Kullanım Senaryoları

Ardından konum kullanım senaryoları (location use cases) üzerinden geçildi.

- **Harita uygulaması:** Kullanıcı bir etkinlik içindedir ve doğru konuma ihtiyaç duyar. Öncelik genellikle yüksek olmalıdır. Şartlar uygunsa dengeli güç de kullanılabilir.
- **Hava durumu uygulaması:** Son alınan konumu kullanmasında hiçbir sakınca yoktur. Önceliği yüksek tutmaya gerek yoktur.
- **Belirli bir yere yaklaşınca güncelleme istemek:** Kullanıcı işe, eve ya da başka bir yere belirli bir mesafedeyken güncelleme istenir. Ekrandaki öneri: geofencing'i Fused Location Provider güncellemeleriyle birlikte kullanmak; uygulama bir geofence giriş tetikleyicisi alınca güncellemeleri istemek, çıkış tetikleyicisi alınca kaldırmak. Böylece uygulama, kullanıcı tanımlı bölgeye girdiğinde daha ayrıntılı konum güncellemesi alır (ekrandan, 01:05:00).
- **Kullanıcının etkinliğine göre güncelleme başlatmak:** Yalnız kullanıcı araba ya da bisiklet kullanırken güncelleme istenir. Activity Recognition API, Fused Location Provider ile birlikte kullanılır: hedef etkinlik algılanınca güncelleme istenir, kullanıcı o etkinliği bırakınca kaldırılır (ekrandan, 01:05:00). Böylece etkinlik bitince sıklık azaltılabilir.
- **Coğrafi alanlara bağlı uzun süreli arka plan güncellemeleri:** Kullanıcı bir mağazanın yakınına geldiğinde bildirim almak ister. Ekranda bunun geofencing için mükemmel bir senaryo olduğu, neredeyse kesin olarak arka plan konumu gerektirdiği için `addGeofences(GeofencingRequest, PendingIntent)` metodunun kullanılması gerektiği yazıyordu (ekrandan, 01:05:00). Derste şu örnek verildi: Bir ayakkabı ya da tişört arıyorsunuz ve bedeninizi bulamadınız; internette de yok. Gezerken o markanın bir dükkânının yakında olduğu otomatik bulunur, mağazanın stoklarına erişilebiliyorsa ve ürün varsa "şurada bir mağaza var, aradığınız ürün stokta" diye bildirim gelir; arka sokakta, iki sokak ötedeki seçenek size sunulur.
- **Görünür bir uygulama bileşeni olmadan uzun süreli arka plan güncellemeleri:** Konumu pasif izleyen bir uygulamadır. Ekrana göre mümkünse `setPriority()` ile `PRIORITY_NO_POWER` kullanılmalı, çünkü neredeyse hiç pil harcamaz; bu mümkün değilse `PRIORITY_BALANCED_POWER_ACCURACY` ya da `PRIORITY_LOW_POWER` kullanılmalıdır (ekrandan, 01:05:00). Hoca bunu çocuk takibi örneğiyle bağladı: Sürekli takip için seçenek fazla değildir. Yüksek doğruluk kullanılırsa çok enerji harcanır ve belki çocuk eve dönmeden telefonun şarjı biter. Bu yüzden bir denge kurulmalıdır.

## 9. Konum İsteği, Ayarlar ve Güncellemeler

### 9.1 LocationRequest nesnesi

Bir `LocationRequest` nesnesi oluşturulurken az önce gösterilen metotlarla `setInterval`, `setMaxWaitTime` gibi değerler ayarlanır. Bunun ötesinde bir süre sınırı (expiration) da verilebilir. Süre verildiğinde istek, o sürenin sonunda artık konum istemez ve kendiliğinden konumla ilişkisini keser; televizyonu akşam belli bir saatte kapanacak şekilde kurmak gibi. Doğrudan başlatmanın yolu konum güncellemesi istemek, doğrudan sonlandırmanın yolu ise iş bitince güncellemeleri kaldırmaktır. Böylece sürekli sorgu atılmasının önüne geçilir.

> **Ders sonrası not:** Hoca süre sınırını önce "isteğin ne kadar sıklıkla güncelleneceğini belirlemek" diye tanıttı, sonra doğru biçimde açıkladı. Süre sınırı sıklığı değil, isteğin ne zaman sona ereceğini belirler; sıklık `setInterval` ile ayarlanır.

### 9.2 Konum ayarlarını kontrol etmek ve değiştirmek

Geçerli konum ayarlarıyla ilgili işlem yapmak için `LocationSettingsRequest.Builder` ile bir builder üretilir ve konum isteği oluşturulur. Ardından `LocationServices` üzerinden konum ayarları alınır. O anda bağlantı varsa `onSuccess` tarafında ayar bilgileri görüntülenebilir. Bağlantı yoksa ya da bir sorun varsa `onFailure` tarafına düşülür ve çeşitli çözümler üretmeniz beklenir.

Ayarları değiştirmek için önce bir `LocationRequest` nesnesi oluşturulur, sonra `LocationSettingsRequest.Builder` üzerinden bu şartlar sisteme verilir. Sistemde hazır bulunan ya da daha önce ayarlanmış şartlar kullanılmaya devam edilebilir; her seferinde yeniden ayarlamak gerekmez. Değiştirmek gerektiğinde yeni ayarlarla konum güncellemeleri bu ayarlara göre yapılır.

### 9.3 Konum güncellemelerini başlatmak ve durdurmak

Güncellemeleri başlatmak için `requestingLocationUpdates` adlı bir boolean değişken kullanılır. Bu değer true ise güncellemeler başlatılır. `startLocationUpdates` uygulamanın kendi yazdığı fonksiyonun adıdır; asıl sistem düzeyindeki çağrı `fusedLocationClient.requestLocationUpdates(...)` ile yapılır. Bu çağrıyla önceden oluşturulan konum isteği nesnesi sisteme gönderilir.

Sistem sonucu bir `LocationCallback` nesnesine iletir. Uygulama bu bilgiyi `onLocationResult` metodunda alır. Sonuçtan `getLocations()` ile konumlar alınır; konumla birlikte yükseklik (altitude) ve hız (velocity) gibi bilgiler de gelebilir. Dönen değer gerekirse haritaya gönderilir ya da bir hesaba sokulur.

`onResume` içinde güncellemeler başlatılır. `onPause` içinde, uygulama ön planda değilken konum gerekmediği için kendi yazdığımız `stopLocationUpdates` çağrılır. Bu metot sistem düzeyinde `fusedLocationClient.removeLocationUpdates(locationCallback)` çağırır. Böylece sisteme "bundan sonra konum istemiyorum, bu servisi benim adıma durdur" denir ve iş bitince güncellemeler de durmuş olur.

### 9.4 Aktivitenin durumunu kaydetmek

Dönemin başında görülen konuya dönüldü: cihazın yapılandırması değişince bilgiler Bundle nesnesinde saklanır. Konum güncellemesi isteğinin sonucu (true ya da false) `requestingLocationUpdates` değişkeninde tutulabilir. Haritayı dikeyden yataya çevirdiğinizde normalde aktivite yok edilir ve konum alma işi kaybolur. Telefonu yeniden çevirdiğinizde aktivitenin kaldığı yerden devam etmesi, yeni bir kurulum yapılmaması için bu değer kaydedilmelidir. Yeniden açılışta değer true ise kaldığınız yerden devam edersiniz. Böylece geçiş pürüzsüz olur (ekrandan, 01:15:00):

```java
@Override
protected void onSaveInstanceState(Bundle outState) {
    outState.putBoolean(REQUESTING_LOCATION_UPDATES_KEY,
            requestingLocationUpdates);
    // ...
    super.onSaveInstanceState(outState);
}
```

```java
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

## 10. Arka Planda Konuma Erişim

Arka planda konum gerekiyorsa öne çıkan noktalar bir kontrol listesiyle verildi (ekrandan, 01:20:00):

- Uygulamanın manifestinde `ACCESS_COARSE_LOCATION` ve `ACCESS_FINE_LOCATION` izinleri kontrol edilir; uygulamanın bu izinlere gerçekten ihtiyacı olduğu doğrulanır.
  - Uygulama Android 10 (API 29) ya da üzerini hedefliyorsa `ACCESS_BACKGROUND_LOCATION` izni de kontrol edilir ve bunu gerektiren bir özellik olduğu doğrulanır.
- Kodda Fused Location Provider API, Geofencing API ya da LocationManager API gibi konum API'lerinin şu yapılarda kullanılıp kullanılmadığına bakılır:
  - Arka plan servisleri
  - `JobIntentService` nesneleri
  - `WorkManager` ya da `JobScheduler` görevleri
  - `AlarmManager` işlemleri
  - Bir uygulama widget'ından çağrılan PendingIntent'ler
- Uygulama konuma erişen bir SDK ya da kütüphane kullanıyorsa bu erişim de uygulamaya sayılır.

Hoca, arka plan konum izni isteniyorsa uygulamada bir arka plan servisi, bir WorkManager, bir AlarmManager ya da bir PendingIntent bulunmasının beklendiğini söyledi. Bunlardan biri yoksa arka plan konum izni istemenin pek anlamı yoktur. İzin istenirken kullanıcıya konumun ne için ve hangi şartlarda kullanılacağı mutlaka açıklanmalıdır; kullanıcı izin isteğini gördüğünde neden arka plan konumuna erişildiğini okuyabilmelidir. Çalışma zamanında istemek tavsiye edilir.

### 10.1 PendingIntent hatırlatması

Hoca iki hafta önce konuşulan PendingIntent'i yeniden sordu: Hangi durumda önemlidir, hangi işi yapmamızı sağlar, normal intent'ten farkı nedir? Bir öğrenci, planlı işleri yapmak için kullanılan intent türü olduğunu söyledi.

Hoca cevabı onayladı ve genişletti: PendingIntent, gelecekteki planlı işler için kullanılan intent türüdür. Uygulamamız bir AlarmManager üzerinden ya da bir bildirim seçildiğinde/tıklandığında çalıştırıldığında, başka bir uygulamanın (sistemin) bizim adımıza, sanki bizim uygulamamızmış gibi ilgili işi yapmasını sağlar. Uygulamanız arka plana geçtiğinde ve yarattığınız görev o anda çalışmadığında, ileride bir AlarmManager ya da bildirim üzerinden tetiklenecek bir iş varsa (5 saat, 30 dakika ya da 5 dakika sonra ya da bir bildirim geldiğinde) bunun çalışması PendingIntent ile sağlanır.

### 10.2 Arka plan güncellemelerindeki sınır

Ekrandaki "limited updates to background location" kutusunun son cümlesi bir kez daha vurgulandı: Uygulama arka planda çalışıyorsa konum güncellemelerini saatte yalnız birkaç kez alabilir. Bu, Android 8 ve üzerindeki kısıtlamaların sonucudur.

> **Hocanın vurgusu:** Arka plan konumu isteseniz de güncellemeler düşündüğünüzden çok daha seyrek, saatte birkaç kez gerçekleşebilir. Bunu gözden kaçırmayın.

## 11. Geofencing

Ardından geofence kavramına geçildi. Amaç belirli bölgeler yaratıp bu bölgelere giriş, çıkış ve bölgedeki hareketleri izlemektir. Üç tür izleme vardır:

1. Bölgeye giriş (enter)
2. Bölgeden çıkış (exit)
3. Bölge içinde hareket ederken belirli bir noktada durma (dwell)

Sürekli hareket hâlindeyken bilgi üretilmez. Bölge içindeki bir durmanın yakalanabilmesi için dwell geçişinin tanımlanmış ve izleniyor olması gerekir.

### 11.1 Kaç geofence, ne büyüklükte?

Hoca, yanlış hatırlamıyorsa uygulama başına 100'e kadar geofence tanımlanabildiğini söyledi. Bu sayı kontrol edilebilir. Dünyanın her noktası için tanımlama yapılamaz, ama 100 hiç fena bir sayı değildir.

Geofence, merkezi ve yarıçapı verilen bir dairedir. Yarıçapın küçük olması istenmez: 10 ya da 20 metrelik tanımlar uygun değildir. En az 100 metrelik bir alan olmalıdır. Çok küçük bir alana sık girip çıkılırsa sık takip gerekir. Genelde 1 km, 2 km gibi daha büyük alanlar, bazen de şehir ölçeğinde 20-30 km tercih edilir.

### 11.2 İzinler ve istemci

Geofence varsa mutlaka arka planda takip vardır, çünkü uygulama sürekli açık olmayacaktır. Bu yüzden Android 10 ve üzerinde arka plan konum izni de alınmalıdır (ekrandan, 01:25:00):

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION"/>

<!-- Required if your app targets Android 10 (API level 29) or higher -->
<uses-permission android:name="android.permission.ACCESS_BACKGROUND_LOCATION"/>
```

`GeofencingClient` türünde bir nesne `LocationServices.getGeofencingClient` metoduyla alınır:

```java
private GeofencingClient geofencingClient;

@Override
public void onCreate(Bundle savedInstanceState) {
    // ...
    geofencingClient = LocationServices.getGeofencingClient(this);
}
```

### 11.3 Geofence oluşturmak ve eklemek

Geofence listesine farklı geofence'ler eklenebilir. Her biri için bir anahtar (kimlik), merkez noktası, yarıçap, ne kadar süre çalışacağı ve hangi geçişlerin (giriş, çıkış, bölge içinde durma) izleneceği verilir.

Sonra, konum isteğinde olduğu gibi bir builder üzerinden `GeofencingRequest` oluşturulur. Üretilen geofence'ler bu builder'a eklenir ve bir başlangıç tetikleyicisi (initial trigger) seçilir. Başlangıç tetikleyicisi bazen bölgeden çıkış, bazen bölgeye giriş olabilir; duruma göre değişir.

Bir arka plan işinde eylem gerçekleştiğinde bunun yakalanabilmesi için bir BroadcastReceiver ve PendingIntent kullanmak oldukça makuldür. Bir BroadcastReceiver yaratılır ve bir PendingIntent ile hangi mesajın izleneceği ve hangi eylemin alınacağı belirlenir. Geofence'ler `GeofencingClient`'a eklenirken eklenip eklenmediğini kontrol etmek için `addOnSuccessListener` ve `addOnFailureListener` mutlaka yazılmalıdır. Bunlar hazır bulunabilecek kod parçalarıdır.

### 11.4 Geçişleri işlemek

Geofence geçişleri BroadcastReceiver üzerinden işlenir. `onReceive` metodunda şu adımlar izlenir:

1. Gelen intent'ten geofencing olayı (`GeofencingEvent`) alınır.
2. Olayda bir hata olup olmadığı kontrol edilir.
3. Üretilen geofence olayının geçiş türüne bakılır.
4. Bu türün izlenen türle uyumlu olup olmadığı kontrol edilir.
5. Gerekirse bildirim üretilir, log yazılır ya da alınacak başka bir eylem yapılır.

Örnekte iş yükü az olduğu için bu işler `onReceive` içinde tamamlanmış. Daha uzun süren bir iş yapılacaksa, daha önce konuşulduğu gibi ayrı bir arka plan görevi yaratmak gerekir.

### 11.5 Geofence'leri durdurmak ve kullanıcıya bırakmak

Geofence'in takibini bir noktada durdurmak gerekebilir; sürekli takip istenen bir durum olmayabilir. Örneğin hafta sonları işe gitmiyorsanız ya da kişi bir süre evden uzakta kalacaksa, geofence'ler aç-kapa biçiminde kullanılabilmelidir. Kullanıcıya geofence'i kendisi üretme, çalıştırma ve durdurma imkânı verilmelidir. "Bir kez üretildi, program kurulduktan sonra çalıştı, program kaldırılana kadar devam etti" mantığı olmamalıdır.

## 12. Geofence'leri Yeniden Kaydetmek

Son slaytta hoca bir soru sordu: Geofence'leri ürettiniz, sonra aşağıdaki durumlar gerçekleşti. Hangi durumlarda geofence'leri yeniden oluşturmanız bekleniyor? Bir öğrenci, uygulamanın verisi temizlenmiş ya da silinmişse yeniden kayıt gerektiğini söyledi. Hoca bunun ikinci bölümdeki maddelere denk geldiğini belirtti.

Ekrandaki açıklamaya göre kayıtlı geofence'ler `com.google.android.gms` paketine ait `com.google.process.location` sürecinde tutulur (ekrandan, 01:30:00).

Sistem şu olaylardan sonra geofence'leri kendisi geri yükler; uygulamanın bir şey yapması gerekmez:

- Google Play Services güncellendi.
- Google Play Services, kaynak kısıtı nedeniyle sistem tarafından öldürüldü ve yeniden başlatıldı.
- Konum süreci çöktü.

Uygulama, geofence'ler hâlâ gerekiyorsa şu olaylardan sonra onları yeniden kaydetmelidir, çünkü sistem bu durumlarda geri yükleyemez:

- Cihaz yeniden başlatıldı. Uygulama cihazın açılış tamamlandı (boot complete) olayını dinlemeli ve gerekli geofence'leri yeniden kaydetmelidir.
- Uygulama kaldırılıp yeniden kuruldu.
- Uygulamanın verisi silindi.
- Google Play Services verisi silindi.
- Uygulama `GEOFENCE_NOT_AVAILABLE` uyarısı aldı. Bu genelde Android'in ağ konum sağlayıcısı (NLP) kapatıldıktan sonra olur.

Hoca bu slaytı, hangi noktalarda oluşabilecek aksaklıkların yönetilmesi gerektiğini gösteren önemli bir slayt olarak niteledi.

**Soru:** Yeniden kayıt işlemini BroadcastReceiver'lar aracılığıyla mı yapmamız gerekiyor? **Cevap:** BroadcastReceiver üzerinden yapmak zorunlu değil, ama bazı durumlarda uygundur. Örneğin yeniden başlatmanın BroadcastReceiver ile izlenmesi beklenir. Google Play Services verisinin silinmesi gibi durumları sürekli kendiniz kontrol edemeyeceğiniz için BroadcastReceiver ile yakalamak daha sağlıklıdır.

**Soru:** Uygulama verisi temizlendiğinde uygulama da durmaya zorlanıyor. Böyle bir durumda yeniden kaydı nasıl yapabilirim, yapabilir miyim? **Cevap:** Geofence'in çalıştığı uygulamanın verisinin temizlenmesi, uygulamanın yeniden başlatılması ya da cihazın yeniden başlatılması birbirine benzeyen durumlardır. Uygulama yeniden başladığında zaten yapılması gereken işleri çağıracaksınız; örneğin `onCreate` noktasındaki işler geofence'lerin yeniden kaydını da içermelidir. Ağ konum sağlayıcısıyla ilgili arka plan takibi söz konusuysa onu BroadcastReceiver üzerinden yapmanız beklenir.

## 13. Google Maps API ile Harita Eklemek

Aradan sonra yeni konuya, önceki konunun devamı olan haritalara geçildi. Hoca önce önceki bölümü toparladı: konumu nasıl alabileceğimiz, üzerinde ne tür değişiklikler yapabileceğimiz, bunun pil tüketimine etkisi, konum takibini nasıl başlatıp durduracağımız, hangi erişim türleri olduğu, bunların hangi durumlarda kullanılacağı ve sürümlerle ilişkileri. Şimdi bu bilgileri nerede ve nasıl göstereceğimiz konuşulacaktı. Bunun için Google Maps API'leri kullanılır ve yine Google Play Services SDK'sine ihtiyaç vardır. Haritalar uygulama içinde genelde bir Google Maps Activity ya da `MapFragment` olarak yer alır.

### 13.1 API anahtarı

Google Maps kullanılacaksa her uygulamaya özel bir API anahtarı üretilmesi beklenir. Anahtar uygulamaya özeldir ve sınırsız kullanımı önler. Eskiden üretilen bir `google_maps_api.xml` dosyası vardı. Hocanın gördüğü kadarıyla son sürümlerde işler XML yerine daha çok Google Cloud Platform konsolu üzerinden yürüyor. Aslında ikisinde de Google Cloud Platform kullanılıyor; "fast and easy way" denen yol yeni sürümlerde pek geçerli görünmüyor. Hoca bundan emin olmadığını, yaptığı araştırmanın bunu gösterdiğini söyledi.

Ekrandaki adımlar şunlardır (ekrandan, 01:55:00):

1. Google Cloud Platform Console'a gidilir.
2. Proje açılır listesinden API anahtarı eklenecek proje seçilir ya da oluşturulur.
3. Menü düğmesine tıklanır ve "APIs & Services > Credentials" seçilir.
4. Credentials sayfasında "Create credentials > API key" tıklanır. "API key created" penceresi yeni anahtarı gösterir.
5. "Close" tıklanır. Yeni anahtar Credentials sayfasında "API keys" altında listelenir. Üretimde kullanmadan önce anahtarın kısıtlanması (restrict) unutulmamalıdır.

Bu aslında hata ayıklama (debug) aşamasında yapılan bir iştir. Uygulamayla ilgili debug ve release anahtarları da vardır; onlar biraz farklıdır. Üretilen anahtar manifestte bir `meta-data` öğesi olarak eklenir: adına "geo API key" yazılır, değerine Google Cloud konsolundan kopyalanan anahtar yapıştırılır. API anahtarları tek bir uygulamaya özel üretilir; başka kaynaklardan kullanmak istenirse farklı ayarlar ve çözümler gerekir. Geliştirme aşamasında bu ayrıntıya girmeye gerek yoktur.

> **Ek bilgi (derste anlatılmadı):** Manifestteki öğe büyük olasılıkla `<meta-data android:name="com.google.android.geo.API_KEY" android:value="..."/>` biçimindedir ve `<application>` etiketinin içine yazılır.

### 13.2 Debug ve release sertifikası

Debug sertifikası ve release sertifikası kavramları uygulamayı çalıştırma aşamasında karşınıza çıkar. Uygulamayı Google Play Store'a koymak istiyorsanız bir release sertifikası almanız, bütün dünyada geçerli bir anahtar üretmeniz gerekir. Önce siz bir anahtar üretirsiniz, sonra Google bir anahtar üretir. Bunun sonucunda uygulama Google Play Store'a yüklenebilir hâle gelir.

### 13.3 Haritayı aktiviteye bağlamak

Haritanın `FragmentActivity` olarak yaratılmış bir harita aktivitesinde bir fragment üzerinden yer aldığını varsayalım. Aktivite `OnMapReadyCallback` arayüzünü uygulamalı ve bu arayüzün `onMapReady` metodunu yapılacak işe uygun biçimde doldurmalıdır. Haberleşme genelde `GoogleMap` türünde bir nesne üzerinden sağlanır ve bu nesne callback ile aktarılır. Nesne `onMapReady` ile alındıktan sonra harita üzerinde çeşitli eylemler yapılabilir: işaretçi eklemek, odaklanılan noktayı değiştirmek, yakınlaştırma seviyesini ayarlamak, bakış açısını değiştirmek gibi.

Ekrandaki kodun üst kısmında, işaretçi eklenip kameranın taşındığı bir örnek görülüyordu: Sidney için `LatLng sydney = new LatLng(-34, 151);` tanımlanıyor, `mMap.addMarker(new MarkerOptions().position(sydney).title("Marker in Sydney"));` ile işaretçi ekleniyor ve `mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney));` ile kamera taşınıyordu (ekrandan, 02:00:00).

Bundan önce `onCreate` tarafında haritanın eklenmesi gerekir. Harita statik ya da dinamik eklenebilir. Statik eklemede XML'de bir fragment tanımlanır (ekrandan, 02:00:00):

```xml
<?xml version="1.0" encoding="utf-8"?>
<fragment xmlns:android="http://schemas.android.com/apk/res/android"
    android:name="com.google.android.gms.maps.MapFragment"
    android:id="@+id/map"
    android:layout_width="match_parent"
    android:layout_height="match_parent"/>
```

Aktivite şöyle tanımlanır:

```java
public class MainActivity extends FragmentActivity
    implements OnMapReadyCallback {
  ...
}
```

`onCreate` içinde, daha önce görülen `findViewById` yerine burada `findFragmentById` ile statik eklenmiş harita bulunur ve `getMapAsync` ile ilişki kurulur:

```java
MapFragment mapFragment = (MapFragment) getFragmentManager()
    .findFragmentById(R.id.map);
mapFragment.getMapAsync(this);
```

Harita hazır olunca `onMapReady` çağrılır:

```java
@Override
public void onMapReady(GoogleMap map) {
    map.addMarker(new MarkerOptions()
        .position(new LatLng(0, 0))
        .title("Marker"));
}
```

Fragment statik tanımlanmak istenmiyorsa dinamik olarak da eklenebilir:

```java
mMapFragment = MapFragment.newInstance();
FragmentTransaction fragmentTransaction =
        getFragmentManager().beginTransaction();
fragmentTransaction.add(R.id.my_container, mMapFragment);
fragmentTransaction.commit();
```

Özetle gerekenler: bir aktivite, onun `OnMapReadyCallback` arayüzünü uygulaması, `onMapReady` içinde harita üzerindeki tanımlar ve eylemler, statik ya da dinamik eklenmiş bir harita fragment'ı.

### 13.4 Harita nesnesi ve yükleme süreci

Harita nesnesinde Google'ın kendi uygulamasında sunduğu bütün kişiselleştirilmiş içerikler bulunmaz; bazı simgeler tıklanabilir değildir. API'nin sağladığı bileşenler belirlenmiş kurallar çerçevesinde kullanılabilir. İki tür yapı vardır: `MapFragment` ve `MapView`. `MapFragment` az önce görüldü.

Bu nesneler kullanılırken bilgiler şu adımlarla aktarılır ve ekranda görüntülenir:

1. Google'ın harita servislerine bağlanılır.
2. Karşı taraftan harita parçaları indirilir.
3. Parçalar ekranda görselleştirilir.
4. Belli bir konuma odaklanmak ya da belli bir açıyla bakmak gibi ayarlar varsa, harita yüklenip görselleştirildikten sonra kamera konumlandırılır.
5. Haritaya eklenen düğmelerle haritadaki hareketler kullanıcıya gösterilir.

## 14. Harita Türleri ve Başlangıç Ayarları

### 14.1 Harita türleri

Hoca önce beş tür dedi, sonra biri "hiçbiri" anlamına geldiği için dört tür olduğunu belirtti:

- **Normal:** Yollar, insanların ürettiği yapılar ve akarsu gibi doğal öğeler görülür.
- **Hibrit:** Uydu fotoğrafı üzerine yerleştirilmiş yollar ve etiketler görülür.
- **Uydu:** Yalnız uydu fotoğrafı görülür; yollar ve insanların oluşturduğu etiketler görülmez.
- **Arazi (terrain):** Yükseltiler, dağ ve tepeler gibi topografik bilgi, belli yollar ve etiketlerle birlikte görülür.

Genelde normal tür kullanılır, ama özel uygulamalar diğerlerini tercih edebilir. `GoogleMap` nesnesindeki `setMapType` ile hangi haritanın indirileceği belirtilir.

### 14.2 İç mekân haritaları ve trafik

Yalnız dış alanların haritası değil, özellikle son beş yılda, çok bilinen ve kozmopolit şehirlerdeki birçok binanın iç haritaları da Google tarafından sağlanıyor. Büyük bir alışveriş merkezine girdiğinizde kat planlarına bile ulaşabilirsiniz. Bu ayrıntıyla ilgilenmiyorsanız `setIndoorEnabled(false)` ile iç mekân bilgilerinin yüklenmesi engellenebilir.

Ekrandaki maddeler şunlardır (ekrandan, 02:05:00):

- İç mekân haritaları `GoogleMap.setIndoorEnabled(false)` ile kapatılır. Varsayılan olarak açıktır. İç mekân haritaları aynı anda tek bir haritada gösterilir; varsayılan olarak bu uygulamaya eklenen ilk haritadır. Başka bir haritada göstermek için ilkinde kapatılıp ikincide `setIndoorEnabled(true)` çağrılır.
- Varsayılan kat seçici `GoogleMap.getUiSettings().setIndoorLevelPickerEnabled(false)` ile kapatılır.
- `OnIndoorStateChangeListener` arayüzü, yeni bir bina odağa geldiğinde ya da bir binada yeni bir kat etkinleştiğinde çağrılacak bir dinleyici kurmayı sağlar.
- `GoogleMap.getFocusedBuilding()` o anda odaktaki binayı verir. Ardından `IndoorBuilding.getActiveLevelIndex()` ile etkin kat bulunur. `IndoorBuilding` ve `IndoorLevel` nesneleri için başvuru belgelerine bakılabilir.

Google ayrıca trafik bilgisini ve buna ait katmanı paylaşır. İlgili metot çağrılarak bu katman açılabilir; trafik uygulamaları için önemli bir özelliktir.

### 14.3 Başlangıç durumu

Harita ilk açıldığında gerekli ayarları yapmak çok önemlidir. Bulunduğunuz konumla ilgili bir bilgiye erişmek istiyorsanız haritanın varsayılan olarak dünyanın başka bir noktasını göstermesi uygun olmaz; emülatör kullananlar bunu bilir. Harita belirli bir noktaya odaklanmalıdır: konumunuz alınıp oraya yakınlaştırılmalı ve yakınlaştırma seviyesinin ülke, dünya, şehir ya da sokak boyutunda olacağı belirlenmelidir.

Bu, yapılacak işe bağlıdır. Avrupa üzerine bir çalışma yapıyorsanız Avrupa'nın merkezine odaklanan bir açılış uygundur. Evinizin ya da bulunduğunuz çevrenin yakınında bir mağaza arıyorsanız kamerayı oraya odaklamak ve sokak seviyesinde ayarlamak uygundur.

Harita türü ve düğmelerin kullanıcı tarafından kullanılıp kullanılmayacağı da uygulamanın ihtiyacına göre seçilir. Örneğin üniversitenin ya da bölümün konumunu harita üzerinde gösteren bir uygulamada çok fazla yakınlaştırma, uzaklaştırma ya da sağa sola kaydırma gerekmez; yalnız yerin gösterilmesi yeterlidir. Ama oraya yol tarifi alınacaksa iş değişir. Bu yüzden Google bazı özellikleri sunmayan bir "lite mode" da sunar. Lite mode API'nin bazı özelliklerini kısıtlayarak haritanın temel özelliklerini kullanmayı sağlar ve harita kütüphanesinin bazı yüklerinden kurtarır.

Başlangıçta ayarlanabilen şeyler şunlardır:

- Harita türü.
- Kameranın başlangıç konumu: hangi enlem ve boylam, yakınlaştırma, bakış açısı.
- Zoom kontrolleri.
- Kaydırma (scroll), yakınlaştırma (zoom), döndürme (rotate) ve eğme (tilt) hareketlerinin açık ya da kapalı olması. Böylece kullanıcının haritayla etkileşimi belirlenir ve çok fazla eylem tanımlamadan ilerlenebilir.

### 14.4 Statik ve programdan yapılandırma

Bu ayarlar iki yolla yapılabilir. Birincisi harita fragment'ının XML tanımına doğrudan eklemektir; bu statik bir belirlemedir. Ekranda bu tanımın son satırları `map:uiTiltGestures="true"`, `map:uiZoomControls="false"` ve `map:uiZoomGestures="true"` olarak görülüyordu (ekrandan, 02:10:00).

İkincisi programdan yapılandırmadır. Hoca genelde dinamik yaklaşımı tercih ettiğini ve statikten olabildiğince uzak durmak gerektiğini söyledi; programdan yazılan kısımda ihtiyaç duyulduğunda değiştirilebilecek ayarlar belirlenebilir (ekrandan, 02:10:00):

```java
GoogleMapOptions options = new GoogleMapOptions();

options.mapType(GoogleMap.MAP_TYPE_SATELLITE)
    .compassEnabled(false)
    .rotateGesturesEnabled(false)
    .tiltGesturesEnabled(false);
```

`MapFragment` kullanılıyorsa fragment `MapFragment.newInstance(GoogleMapOptions options)` statik fabrika metoduyla oluşturulur ve bu ayarlar verilir.

Burada tanımlanan ayarlar sonradan değiştirilebilir mi? Elbette; bunlar yalnız ilk açılıştaki ayarlardır.

## 15. İşaretçiler, Kamera ve Konum Katmanı

### 15.1 İşaretçiler

Harita üzerine işaretçiler (marker) eklenir ve bunların çeşitleri vardır. İşaretçilerle birçok şey ifade edilebilir. Örneğin TripAdvisor'da bir yeri işaretleyip gezdiğiniz bölgeleri saklarsınız ve sonra başkasına tavsiye edersiniz. Favori mekânlarınızı kaydedip bir dahaki sefere onlara konum olarak doğrudan erişirsiniz. Bir seyahate çıkmadan yerleri işaretleyip kalacağınız otelden oralara araba ya da toplu taşımayla nasıl gidebileceğinizi planlarsınız.

İşaretçiye tıklandığında bir eylem yapılmasını istiyorsanız `OnMarkerClickListener` arayüzü de uygulanmalıdır. Böylece aktivite yalnız `OnMapReadyCallback`'i değil, işaretçilere yapılacak eylemleri de izler. İşaretçiler genelde `onMapReady` içinde eklenir ve tanımlanır; sonra `setOnMarkerClickListener` ile izlenir. Tıklanınca ne yapılacağı `onMarkerClick` içinde belirlenir. Örneğin bir işaretçinin kaç kez tıklandığı saklanarak insanların ilgisi ölçülebilir.

İşaretçinin sürüklenebilir (draggable) olması da önemlidir; bu özellik `draggable` true yapılarak verilir. Tıklama olaylarının yanında sürükleme olayları da izlenebilir. İşaretçi bir yerden başka bir yere taşınabilir ya da bir noktaya tıklanarak oraya bırakılabilir. Böylece harita üzerinde istenen yerler işaretlenir, "pin" atılır.

> **Hocanın vurgusu:** Marker nesneleriyle çalışırken karşılaştırma mutlaka `equals` ile yapılmalı, `==` kullanılmamalıdır.

### 15.2 Kamera açıları

Hayata üç boyutlu bir bakış açısıyla bakıyoruz; kamera da bu doğrultuda değerlendirilir. Ekrandaki "Camera and View" şeklinde kamera, harita düzlemi üzerindeki bir hedefe (target, LatLng) bakar (ekrandan, 02:15:00):

- **Eğim (tilt):** Kameranın, tam aşağıya bakan dik doğrultuyla (nadir, 0° tilt) yaptığı açıdır. Bakışın ne kadar dik, ne kadar yüzeye yakın olacağını belirler.
- **Yön (bearing):** Haritanın hangi yöne döndürüldüğünü belirler. Şekilde kuzey 0°, doğu 90°, güney 180°, batı 270° yön olarak gösterilir.
- Görüntü alanı (viewport), harita düzleminin ekranda görünen bölümüdür.

Normalde harita kuzey yukarıda, güney aşağıda olacak biçimde konumlanır. Farklı bir ihtiyaç varsa değiştirilebilir; örneğin ilk açılışta kamera o günkü rüzgâr yönüne bakacak şekilde ayarlanabilir.

### 15.3 Yakınlaştırma seviyeleri

Yakınlaştırma 2 üzeri L biçiminde ifade edilir. Altyazıya göre seviyeler şöyledir:

| Seviye | Yaklaşık görünüm |
|---|---|
| 1 | Dünya |
| 5 | Kıta ya da ülke |
| 10 | Şehir |
| 15 | Sokaklar |
| 20 | Binalar |

<!-- BELİRSİZ: Zoom seviyeleri tablosunun bulunduğu slayt karelerde yok; değerler altyazıdan alındı. -->

> **Ek bilgi (derste anlatılmadı):** Google haritalarında L seviyesinde dünyanın genişliği yaklaşık $256 \cdot 2^{L}$ dp'dir. Yani her seviye artışı ölçeği iki katına çıkarır; hocanın "2 üzeri L" ifadesi bu ilişkiyi anlatır.

Kullanıcıya yakınlaştırma düğmeleri verilebilir. Ama uygulamanın ilgi alanının dışına çıkılmasını engellemek için en küçük ve en büyük yakınlaştırma değerleri ayarlanıp kullanıcının o aralıkta kalması sağlanabilir. Aksi hâlde kullanıcı dünya seviyesine kadar çıkıp bina seviyesine kadar inebilir; bu uygulama için gerekli olmayabilir.

Ayrıca seviyeler arasında inip çıkmak, o verilerin telefona yüklenmesi demektir. Sokak seviyesine inince görülen alanın belli bir çevresindeki bilgi otomatik olarak telefona iner. Yukarı çıkınca yalnız o ayrıntı düzeyinde bilgi alınır. Örneğin şu an Japonya'ya bakarsanız Japonya'nın o ayrıntı düzeyindeki bilgisini alırsınız; oranın tüm bilgisini indirmek için ilgili alanlara yakınlaştırmanız gerekir. Bu da belli dosyaların indirilmesi demektir. Bazı şirketler harita bilgisini anlaşmalarla kendi taraflarında tutar.

### 15.4 Kamerayı hareket ettirmek

Bir alana doğrudan geçmek yerine yakınlaştırmayı belirli bir akışla göstermek için `animateCamera` ve `moveCamera` metotları kullanılır. Bu metotlar bir noktadan diğerine geçişi kolaylaştırır. Kamera pozisyonu bir builder (`CameraPosition.Builder`) üzerinden kurulur: hedef, yakınlaştırma seviyesi, eğim açısı ayarlanır ve `build()` ile kamera pozisyonu oluşturulur.

### 15.5 Konum katmanı (My Location layer)

`setMyLocationEnabled(true)` ile konum katmanı açılır ve ilgili düğme tanımlanarak birçok uygulamanın kullandığı bu özellik eklenir. Böylece harita açılırken kullanıcının konumu kullanılır. Düğmeye tıklanınca, örneğin sık güncelleme yapılmadıysa ve konum biraz geride kaldıysa, son konum hemen alınır. Bu çok basit bir kodla yapılabilir (ekrandan, 02:20:00):

```java
public void onMapReady(GoogleMap map) {
  mMap = map;
  // TODO: Before enabling the My Location layer, you must request
  // location permission from the user. This sample does not include
  // a request for location permission.
  mMap.setMyLocationEnabled(true);
  mMap.setOnMyLocationButtonClickListener(this);
  mMap.setOnMyLocationClickListener(this);
}

@Override
public void onMyLocationClick(@NonNull Location location) {
  Toast.makeText(this, "Current location:\n" + location, Toast.LENGTH_LONG).show();
}

@Override
public boolean onMyLocationButtonClick() {
  Toast.makeText(this, "MyLocation button clicked", Toast.LENGTH_SHORT).show();
  // Return false so that we don't consume the event and the default behavior still occurs
  // (the camera animates to the user's current position).
  return false;
}
```

Koddaki yoruma göre konum katmanını açmadan önce kullanıcıdan konum izni istenmelidir; örnek bu izin isteğini içermez. `onMyLocationButtonClick` false döndürürse olay tüketilmemiş olur ve varsayılan davranış (kameranın kullanıcının konumuna kayması) yine gerçekleşir.

## 16. Haritalarla İlgili Sorular: Önbellek, Ücretlendirme, Statik ve Dinamik Harita

**Soru:** Uygulamaya girip haritayı açtık, sonra kapattık. Tekrar açınca harita görselleri baştan mı indiriliyor? **Cevap:** Normalde baştan indirilmez. O konumdayken görseller zaten telefona aktarılmıştır. Konum değiştirdiyseniz yeni konumun bilgisi indirilir; yalnız o kısım indirilir.

**Soru:** Google Maps uygulaması da muhtemelen bu API'yi kullanıyor. Onun önbelleğe aldığı, daha önce indirdiği parçalar bizim uygulamamızda da kullanılıyor mu? **Cevap:** Hocanın bildiği kadarıyla, kendi uygulamanızdan Google Maps uygulamasına gitmiyorsanız onun indirdiği parçaları kullanamazsınız. Her uygulamanın kendi önbellek mekanizması vardır; Google Maps de kendi harita bilgilerini kendisi önbelleğe alır. Bunu bütün uygulamalara açtığını sanmıyor, çünkü o zaman kendi uygulamasının kullanımı azalırdı; ya ücretli yapar ya da hiç yapmaz. Başka bilgisi olan varsa paylaşabilir.

**Soru:** Google Maps'i kullanmanın abonelik gibi bir ücreti var mı? Bazı uygulamaların Yandex ya da Bing haritalarını kullandığını görüyorum. **Cevap:** Google Maps ile konum tabanlı bazı işler yapmak istediğinizde sizden kredi kartı bilgisi istenir ve kaydetmeniz beklenir. Sonra istek sayınıza bağlı olarak bu karttan ücret çekilebilir. Google Maps üzerinden iş yapıyorsanız mutlaka bir istek sınırınız vardır; sınırı geçince yeni istek yapamazsınız. Bu yüzden özel anlaşmalar yapılır. Bir öğrencinin sohbete gönderdiği fiyatlandırma sayfasına bakıldı: Belli bir istek sayısının altında kalındıysa ücret istenmiyor; bunun dışında günlük ya da aylık kotaya göre yeni bir plan sunuluyor, kabul edilirse belli bir ödemeyle devam ediliyor. Geliştirici modunda istekler az olacağı için uygulamaya ait bir API anahtarı istenmesinin sebebi de bu takiptir.

Sayfada 1000 istek için statik haritada 2 dolar, dinamik haritada 7 dolar ücretten söz ediliyordu. Bu ücretler genelde kullanıcıya yansıtılmak zorunda kalınabilir. İstekleri kendi uygulamanızdan yapmak yerine kullanıcıyı Google Maps uygulamasına yönlendirebilirsiniz. Ama işi uygulama içinde halletmek daha konforlu ve kullanıcı deneyimi daha yüksek olduğu için Bing ya da Yandex'ten hizmet alan uygulamalar da var. Dünyanın büyük bölümünde en iyi ayrıntıyı Google Maps veriyor; ama örneğin ABD'de Apple Maps biraz daha fazla ayrıntıya sahip. Dünyanın farklı bölgelerinde farklı harita uygulamaları öne çıkıyor.

<!-- BELİRSİZ: Fiyatlandırma sayfası karelerde görünmüyor; 2 ve 7 dolarlık değerler altyazıdan alındı. -->

> **Ders sonrası not:** Derste gösterilen 1000 istek başına 2 ve 7 dolarlık ücretler büyük olasılıkla web tabanlı Maps Static API ve Maps JavaScript API (dinamik harita) içindir. Android uygulamasında Maps SDK for Android ile harita yüklemek o dönemde büyük olasılıkla ücretsizdi; fiyatlar da zamanla değişir, güncel sayfadan kontrol edilmelidir.

**Soru:** Fiyatlandırma sayfasında statik harita ve dinamik harita diye iki kategori var. Şimdiye kadar gördüğümüz hangisi, farkları ne? **Cevap:** Bazı durumlarda harita bitmap olarak indirilir. Bitmap indirildiğinde harita üzerinde dinamik haritalardaki gibi etkin bir işaretleme yapılamaz. İşaretçi eklemek istiyorsanız dinamik harita kullanmanız gerekir; böylece kullanıcının yaptığı etkileşimler ve harita üzerindeki değişiklikler uygulamanız tarafından özelleştirilebilir. Statik haritada ise yalnız bilgi amaçlı sabit bir paylaşım yapılır; onu o bölgenin bir fotoğrafı gibi düşünebilirsiniz.

## 17. Dersin İçeriği Üzerine Kısa Bir Değerlendirme

Hoca, bu kadar çok ayrıntının kodlamasını ders süresinde göstermenin mümkün olmadığını, programlama pratiğinin daha çok öğrencinin kendi emeğine kaldığını söyledi. Yine de nerede ne olduğunu bilmenin işi hızlandırdığını, bu alana başlayacaklar için bilgilerin yeterli olduğunu düşünüyor.

Hoca öğrencilere, daha az konuyla daha çok kodlama mı yoksa geniş konu yelpazesi mi tercih ettiklerini sordu. Görüş bildiren öğrenciler mevcut çeşitlilikten memnun olduklarını, konuların ezberlenemeyeceğini, önemli olanın nasıl yapılacağına dair bir yaklaşım edinmek olduğunu ve ayrıntılar için geliştirici belgelerine bakılabileceğini söyledi.

Bir öğrenci View yapısının ve özel (custom) View yazmanın daha iyi öğrenilmesi gerektiğini belirtti. Hoca, görsellik açısından standart View'lar üzerinden gidildiğini ve buna vakit ayrılmadığını kabul etti. Mobil programlamada işlevselliğin yanında görselliğin, kullanıcı arayüzünün ve kullanıcı deneyiminin çok öne çıktığını, kullanıcıyı doğrudan etkilediğini söyledi. Ama View konusunun, Android programlayan birinin belli bir noktaya geldikten sonra derinleştiği bir alan olduğunu ekledi.

Bir başka öğrenci tasarım kalıplarının (design pattern) uygulanmasının daha iyi öğrenilmesi gerektiğini söyledi. Hoca, MVC dışında MVVM'in önemi vurgulandığı için onu da konuya aldığını, ama ayrıntılı işlenemediğini, yalnız farkındalık yaratıldığını belirtti. Kariyerine bu alanda devam edecekler için MVVM, MVC ve diğer tasarım kalıplarının yakından incelenmesini önerdi.

İlk haftalara fazla yer verildiği eleştirisine de cevap verdi: Mobil teknolojilerin ne olduğu, mobil teknoloji ve araştırma alanları, ne tür uygulamalar geliştirildiği, mobil işletim sistemleri ve aralarındaki farklar, dünyadaki gelişmeler konuşulmadan ilerlemek dersi yalnız programcı bakış açısına indirir. Amaç öğrencileri yalnız mobil programcı olarak değil, mobil teknolojiler ve dünyadaki uygulamalar hakkında bilgi sahibi, terminolojiye hâkim kişiler olarak yetiştirmektir.

## 18. Uygulamayı Google Play'de Yayınlamak

Son olarak uygulamaların yüklenme süreci kısaca anlatıldı.

### 18.1 Debug ve release

Debug modu ile release modu farklıdır. Uygulamayı kendi telefonunuzda çalıştırırken bir release sürümü yaratmazsınız. Release sürümü, uygulamayı Google Play Store'a koyacağınız zaman yaratılır. Bu noktada uygulamanın ödeme planları, hangi kısımların ücretli olacağı gibi ayrıntılar yapılandırılır; uygulamanın ne kadar tıklandığı gibi bütün bilgilere de buradan erişilir.

> **Ders sonrası not:** Hoca bu yapılandırmanın Google Cloud Platform üzerinden yapıldığını söyledi. Mağaza kaydı, ücretlendirme ve indirme istatistikleri büyük olasılıkla Google Play Console üzerinden yönetilir; Google Cloud Platform daha çok API anahtarları ve bulut servisleri içindir.

Ekrandaki hazırlık adımları şunlardır (ekrandan, 02:35:00):

- Uygulamayı release için yapılandırmak
- Uygulamanın release sürümünü derlemek ve imzalamak
- Release sürümünü test etmek
- Uygulama kaynaklarını release için güncellemek
- Uygulamanın bağlı olduğu uzak sunucuları ve servisleri hazırlamak

### 18.2 APK ve Android App Bundle

Bir APK dosyası oluşturmak gerekir; ama Android App Bundle farklı cihazlar için gereksiz dosyaları eleme imkânı sağladığı için avantajlıdır, bu yapıyı kullanmakta fayda vardır. Boyutla ilgili kısıtlar vardır ve bunlar zaman zaman güncellenir. App Bundle'ın avantajları düşük yer kaplaması, bölme (split) ve sürüm yönetiminde esnek çözümler üretmesidir.

### 18.3 Mağaza için hazırlık

Release hazırlanırken dikkat edilecek noktalar:

- Uygulama ikonu olmalıdır.
- Kullanıcıya sunulacak bir son kullanıcı lisans sözleşmesi (End User License Agreement) varsa hazırlanmalıdır.
- Uygulama yüklenirken başlık (title), kısa açıklama (short description) ve tam açıklama (full description) doldurulmalıdır.
- Mümkünse videolar, resimler ve çeşitli grafikler eklenmelidir. Özellikle ekran arayüzlerinden kesitler sunulmalıdır ki indirmek isteyenler fikir sahibi olsun.
- Hedeflenen ülkeler için dil çalışmaları yapılmalı, uygulama bu dilleri desteklemelidir. Bazı uygulamalar Güney Amerika ya da Uzak Doğu gibi bölgelerde çok ilgi görürken Avrupa ve Amerika'da görmeyebilir; bu özellikle oyunlarda belirgindir. Bazı şirketler tamamen yurt dışını hedefleyip oradaki alışkanlıkları izler.
- Uygulamanın kategorisi doğru seçilmelidir; oyunsa alt kategorisi de belirlenmelidir. Herkes anahtar kelimelerle arama yaptığı için doğru kategori ve doğru etiketler yazılmazsa kullanıcılar uygulamaya yeterince ulaşamaz.

Bunlar teknik bilgi gibi görünmeyebilir, ama önemlidir: Kullanıcı geri bildirimlerini değerlendirip güncelleme yapan uygulamaların daha çok tavsiye edildiği ve kullanıcı sayısının arttığı anket çalışmalarıyla görülmüştür.

### 18.4 Uygulamayı imzalamak

Ekrandaki imzalama adımları şunlardır (ekrandan, 02:40:00):

1. Bir yükleme anahtarı (upload key) ve anahtar deposu (keystore) üretmek
2. Uygulamayı yükleme anahtarıyla imzalamak
3. Google Play ile uygulama imzalamaya katılmak (opt in)
4. Uygulamayı Google Play'e yüklemek
5. Uygulamanın sürümünü hazırlayıp yayına almak

Ekrandaki şekil akışı şöyle gösterir:

```text
Geliştirici (upload key)
   -> yükleme anahtarıyla imzalanmış uygulama
   -> Google (app signing key)
   -> uygulama imzalama anahtarıyla imzalanmış uygulama
   -> Kullanıcı
```

Yani geliştirici uygulamayı yükleme anahtarıyla imzalayıp Google'a yükler. Google değerlendirme sonunda onay verirse uygulamayı özel bir anahtarla imzalar ve uygulama Google Play üzerinden sunulmaya hazır hâle gelir.

> **Hocanın vurgusu:** Bu anahtarı kaybetmemeniz çok önemli. Kaybederseniz yeni bir anahtar üretmek gerekir; bu süreci uzatır ve uygulamanızın güncellemesini bir süre aksatabilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:26): Bir mobil cihaz konum bilgisini kaç farklı yöntemle elde edebilir?

> **Cevap (derste verildi):** Fiziksel olarak üç kaynak vardır: uydu (GPS ve benzeri sistemler), baz istasyonları ve Wi-Fi erişim noktaları. Ayrıca başka bir uygulamanın kısa süre önce aldığı konum, düşük güç ya da "no power" modunda ekstra enerji harcamadan kullanılabilir.

**Soru 2** (derste sözlü, 00:34:19; ekrandan, 00:35:00): `getLastLocation()` çağrısında `onSuccess` çalıştı ama `Location` nesnesi `null` geldi. Bunun sebepleri neler olabilir?

> **Cevap (derste verildi):** Cihazda konum kapalı olabilir (uçak modu, GPS kapalı). Cihaz konumunu hiç kaydetmemiş olabilir (yeni ya da fabrika ayarlarına dönmüş cihaz). Google Play Services yeniden başlamış ve konum isteyen etkin bir Fused Location Provider istemcisi olmayabilir. Ayrıca Wi-Fi ya da baz istasyonu bağlantısı olmaması, uydu için fiziksel ya da hava şartlarının uygun olmaması da etkilidir.

**Soru 3** (derste sözlü, 01:18:32): PendingIntent hangi durumda önemlidir, hangi işi yapmamızı sağlar, normal intent'ten farkı nedir?

> **Cevap (derste verildi):** PendingIntent gelecekteki, planlı işler için kullanılır. Uygulama arka plandayken ya da çalışmıyorken AlarmManager, bildirim ya da geofence olayı gibi bir tetikleyici geldiğinde, sistemin uygulamamız adına, sanki bizim uygulamamızmış gibi ilgili işi yapmasını sağlar. Normal intent ise o anda doğrudan gönderilir.

**Soru 4** (ekrandan, 01:30:00): Geofence'leri kaydettiniz. Aşağıdaki durumlardan hangilerinde geofence'leri yeniden kaydetmeniz gerekir? (a) Google Play Services güncellendi, (b) cihaz yeniden başlatıldı, (c) konum süreci çöktü, (d) uygulamanın verisi silindi, (e) uygulama kaldırılıp yeniden kuruldu, (f) Google Play Services sistem tarafından öldürülüp yeniden başlatıldı, (g) Google Play Services verisi silindi, (h) `GEOFENCE_NOT_AVAILABLE` uyarısı geldi.

> **Cevap (derste verildi):** (b), (d), (e), (g) ve (h) durumlarında uygulama geofence'leri yeniden kaydetmelidir. (a), (c) ve (f) durumlarında sistem geofence'leri kendisi geri yükler.

**Soru 5** (derste sözlü, 02:24:05): Google Maps fiyatlandırmasında geçen statik harita ile dinamik harita arasındaki fark nedir?

> **Cevap (derste verildi):** Statik harita bitmap olarak, bölgenin bir fotoğrafı gibi indirilir; üzerinde işaretçi ya da kullanıcı etkileşimi yapılamaz. Dinamik haritada işaretçi eklenebilir ve kullanıcı etkileşimleri uygulama tarafından özelleştirilebilir.

## Dersin Toparlaması

Bu derste konum tabanlı servisler baştan sona işlendi. Konumun GPS, baz istasyonu ve Wi-Fi'dan nasıl üretildiği, bunların enerji ve doğruluk dengesi, Android'deki ön plan ve arka plan konum erişimi, ilgili izinler ve bunların çalışma zamanında artırımlı istenmesi anlatıldı. Fused Location Provider ile son bilinen konumun alınması, bu konumun neden `null` ya da hatalı olabileceği, konum isteklerinin doğruluk, sıklık ve gecikme parametreleriyle pil tüketimine göre ayarlanması, güncellemelerin başlatılıp durdurulması ve ekran dönünce durumun korunması görüldü. Geofencing ile bölge tanımlama, giriş/çıkış/durma olaylarını PendingIntent ve BroadcastReceiver ile yakalama ve geofence'lerin hangi durumlarda yeniden kaydedilmesi gerektiği üzerinde duruldu.

Dersin ikinci kısmında Google Maps API ile haritaların uygulamaya eklenmesi (API anahtarı, `OnMapReadyCallback`, statik ve dinamik fragment), harita türleri, iç mekân haritaları, başlangıç ayarları, işaretçiler, kamera açıları, yakınlaştırma seviyeleri ve konum katmanı işlendi. Son olarak uygulamanın release için hazırlanması, Android App Bundle, mağaza bilgileri ve Google Play ile uygulama imzalama süreci kısaca anlatıldı. Hoca, slaytların derste anlatılandan fazlasını içerdiğini ve ayrıntılar için geliştirici belgelerinin en kolay kaynak olduğunu belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
