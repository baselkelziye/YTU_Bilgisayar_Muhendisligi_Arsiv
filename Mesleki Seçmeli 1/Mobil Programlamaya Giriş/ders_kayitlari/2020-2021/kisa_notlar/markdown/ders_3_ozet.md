# Ders 3 Çalışma Özeti: Mobil Uygulama Geliştirme Teknikleri, Programlama Dilleri ve Android Mimarisi

## Genel Konular

- Mobil uygulama geliştirme teknikleri (tekrar)
  - Tahtadaki liste (ekrandan, 00:05:00): Native Development, Cross-Platform Tools Development, Hybrid App Development, Mobile Web Development, Progressive Web App Development.
  - Literatürde genelde üç temel yaklaşım geçer: native, hybrid ve mobil web. Derste bunlara cross-platform ve progressive web app ayrı başlık olarak eklenir.
  - Native: Google ve Apple'ın kendi SDK'larıyla geliştirilen uygulamalar. iOS'ta Swift ve Objective-C; Android'de Kotlin, Java, C ve C++. Android'de SDK'ya ek olarak alt seviye geliştirme ve C kütüphaneleri için NDK (Native Development Kit) vardır.
  - Cross-platform araçları: Flutter, Xamarin, Ionic, React Native, PhoneGap, Titanium/Appcelerator. Son dönemin öne çıkanları React Native ve Flutter.
  - Cross-platform iki kümeye ayrılır: web teknolojisi (JavaScript, HTML, CSS) kullananlar (React Native gibi) ve kullanmayanlar (Flutter ile Dart, Xamarin ile C#).
  - Hybrid uygulama: web teknolojisiyle yazılan kod bir container içinde paketlenir, markete native gibi yüklenir ve WebKit üzerinde çalışır. Bazı cross-platform araçları hybrid uygulama üretir; iki yaklaşım bu noktada birbirine geçer.
  - Mobil web: masaüstü web geliştirmeden farkı responsive tasarımdır. HTML5 ile sayfa her cihazın formuna uyar. Kurulum gerekmez, ama internet bağlantısı olmadan çalışmaz.
  - Progressive Web App: HTML, CSS ve JavaScript ile yazılıp tarayıcıdan kullanılan uygulamalar. Hedef, farklı tarayıcılarda (Chrome, Firefox, Safari, Internet Explorer) aynı görüntüyü ve aynı tepkiyi veren, standartlara uygun web uygulamasıdır.
  - Unity, oyun geliştirmede kodu her iki platforma üretebildiği için cross-platform'a yakın sayılır.

- Geliştirme tekniklerinin karşılaştırma tablosu
  - Tahtadaki tablo (ekrandan, 01:00:00), sütunlar Native App, Mobile Web App, Cross-platform:
    - Quality of UX: Excellent; Very Good; Very Good (Not as good as native apps).
    - Quality of Apps: High; Medium; Medium to Low.
    - Potential Users: Limited to a particular mobile platform; Maximum, including smartphones, tablets, and feature phones; Large as it reaches to users of different platforms.
    - App Development Cost: High; Low; Medium to Low.
    - Security of Apps: Excellent; Depends on browser security; Not good (Better than 5 years ago).
    - Supportability: Complex; Simple; Medium to Complex.
    - Ease of Updating: Complex; Simple; Medium to Complex.
    - Time-to-Market: Native High; Mobile Web Medium; Cross-platform Short. <!-- BELİRSİZ: bu satır karelerde görünmüyor; değerler altyazıdan (00:59:42-01:01:35) kuruldu. -->
  - Quality of UX kullanım deneyimidir; Quality of Apps ise batarya tüketimi, kaynak kullanımı ve donanım yeteneklerini kullanma düzeyidir.
  - Supportability: işletim sistemi sürümleri değiştikçe uygulamanın yeni kütüphanelere, yeni güvenlik özelliklerine ve izinlerin manifest yerine çalışma anında alınması gibi değişikliklere uyarlanmasıdır.
  - Ease of Updating: yeni sürüm hazırlama. Native'de paket yeniden oluşturulur; mobil webde sayfadaki değişiklik bütün cihazlara hemen yansır.
  - Time-to-Market: uygulamanın markete yüklenme süresi değil, kullanıcıya ulaşma süresidir.

- Bir cross-platform framework'ün gereksinimleri
  - Tahtadaki liste (ekrandan, 01:20:00): Mobile programming language, Multiple mobile platform support, Rich user interface, Security, Power consumption, Accessing built-in features, Back-end communication. Sözlü olarak buna open source eklendi (01:20:20).
  - Built-in features: sensör, kamera, karanlık mod gibi native'de erişilen bütün yetenekler; donanım farklılıklarını gözetmek bunun alt başlığıdır.
  - Back-end communication: verinin telefonda önce saklanıp sonra sunucuya aktarılması; kesintide verinin kaybolmaması; gönderim zamanının (gece, şarja takılıyken, Wi-Fi ya da baz istasyonu) planlanması.
  - Front-end geliştirici kullanıcıdan gelen istekleri ve kullanıcıya gösterilen veriyi yönetir; back-end geliştirici veriyi işleyen kodu ve sunucu bağlantısını yazar.

- Cross-platform uygulama geliştirmenin genel mimarisi (ekrandan, 01:25:00)
  - Yukarıdan aşağı: Applications developed using web technologies; Cross Platform Framework (Plug-ins, JavaScript API, UI Components); Operating Systems (Android API, iOS API, ...); Hardware Abstraction Layer; Hardware.
  - Framework'ün gücü, alttaki Android ve iOS API'lerinden ne kadarını desteklediğine bağlıdır. Araya giren katman kodu büyütür ve enerji tüketimini artırabilir.

- Mobil programlama dilleri
  - JavaScript: mobil uygulama geliştirmede en yaygın dil; cross-platform araçlarının ve mobil webin dili. Framework kullanımı standart, güvenlik ve hazır yapı sağlar.
  - Java: bytecode ve sanal makine ile platformdan bağımsız; hem derlenen hem yorumlanan dil. Garbage collector boşta nesne bırakmaz ama kaynak tüketimini artırır.
  - Kotlin: Google'ın Java'nın hantallığını gidermek için öne çıkardığı, daha sade sözdizimli dil; Android'de artık tercih edilmesi gereken dil.
  - C/C++: düşük seviye ve yüksek performanslı; Android'de kütüphane yapılıp Java ya da Kotlin'den çağrılır.
  - C#: Xamarin ile kullanılır, Windows'un mobilden çekilmesiyle önemi azaldı.
  - Python: veri işleme, web ve masaüstünde güçlü; mobilde performans sağlamadığı için yaygın değil. Kivy adlı bir cross-platform framework'ü vardır.
  - Swift: Objective-C'nin öğrenme zorluğunu ve uzun kodunu gidermek için çıktı; güvenlik tarafında da katkı sağladı. iOS geliştirmek için Xcode ve macOS gerekir.
  - HTML5: Flash Player'ın yerini aldı; video, ses, animasyon, WebSocket, geolocation, WebRTC, Web Messaging, Web Storage, Web SQL Database gibi yetenekleri standartlaştırdı.
  - Dart (Flutter), Go, Ruby, Rust gibi diller de anıldı.

- Mobil uygulama kategorileri
  - Oyunlar (online/offline, multiplayer, artırılmış gerçeklik, hyper casual), sosyal medya, finans/bankacılık, productivity/business, eğitim, sağlık, donanım kullanan uygulamalar (su terazisi, pusula), akıllı ev, food and drink, shopping, entertainment, haberler, navigasyon, spor, hava durumu.
  - Kategori bilgisi fizibilite için ve markete koyarken hedef kitleyi seçmek için gerekir. Google Play tek kategori, App Store birincil ve ikincil kategori seçtirir.
  - Hedef bölge önemlidir: ülkelerin tercih ettiği kategoriler ve uygulamalar farklıdır; dil yerelleştirmesini Android destekler.
  - Gelir modelleri: abonelik ve reklam geliri.

- Android işletim sistemi mimarisi (ekrandan, 02:30:00)
  - System Apps: Dialer, Email, Calendar, Camera, ...
  - Java API Framework: Content Provider, View System ve Manager'lar (Activity, Location, Package, Notification, Telephony, Window).
  - Native C/C++ Libraries (Webkit, OpenMAX AL, Libc, Media Framework, OpenGL ES, ...) ve aynı seviyede Android Runtime (ART ve Core Libraries).
  - Hardware Abstraction Layer (HAL): Audio, Bluetooth, Camera, Sensors, ...
  - Linux Kernel: Drivers ve Power Management.
  - ART eskiden Dalvik Virtual Machine idi; Dalvik, Java sanal makinesinin sadeleştirilmiş hâliydi.
  - Ahead-of-Time (AOT) ve Just-in-Time (JIT) derleme kavramları ve Android App Bundle.

## Hocanın Özellikle Vurguladığı Kısımlar

- Cross-platform performansta native'in hep bir tık gerisindedir
  - Kod bir dönüştürücüden geçer; derleyici benzetmesiyle, dönüştürücü ne kadar iyi olursa olsun doğrudan alt seviyede yazılan kod daha hızlıdır. Kod daha uzun, enerji tüketimi daha yüksek olabilir.
  - Ama fark kullanıcıya yansımıyorsa (10 ms ile 15 ms gibi) native'e gerek kalmayabilir.
- Web tabanlı yaklaşımlarda güvenlik tarayıcıya bağlıdır
  - Mobil web ve WebKit üzerinde çalışan hybrid uygulamalar saldırıya bir tık daha açıktır; native SDK ile güvenlik daha iyi korunur.
- Time-to-Market ifadesi yanıltıcıdır
  - Kastedilen markete yükleme süresi değil, kullanıcıya ulaşma süresidir. Cross-platform hem hızlı geliştirilir hem de markette hemen bulunur; bir web sayfasının fark edilmesi zaman alır.
- Uygulamada veri yönetimi
  - Toplanan veri telefonda saklanmalı, kesinti olursa aktarım kaldığı yerden sürmelidir. Sepet örneğinde olduğu gibi kullanıcının yaptığı işin korunması memnuniyeti artırır.
- Kotlin
  - Android'de yeni uygulamalarda artık Kotlin tercih edilmelidir.
- AOT ve JIT
  - Hoca bu iki kavramın çok önemli olduğunu ve iki farklı yaklaşımı temsil ettiğini söyledi.

## Kısa Tekrar Notları

- Beş teknik: native, cross-platform, hybrid, mobil web, progressive web app.
- Native: en iyi UX, en iyi donanım kullanımı ve güvenlik; ama her platform için ayrı geliştirme ve yüksek maliyet.
- Cross-platform: "write once, run anywhere"; React Native ve Flutter UI'da native'e çok yaklaştı; bazı donanım özelliklerini destekleyemeyebilir.
- Hybrid: container içinde paketlenmiş web kodu, WebKit üzerinde çalışır.
- Mobil web: responsive tasarım, kurulum yok, en geniş kullanıcı kitlesi, internet şart.
- PWA: tarayıcılar arası tutarlı görünüm ve tepki hedefler.
- Tablo kriterleri: UX kalitesi, uygulama kalitesi, potansiyel kullanıcı, maliyet, güvenlik, supportability, güncelleme kolaylığı, time-to-market.
- Cross-platform framework gereksinimleri: dil, çoklu platform desteği, zengin UI, güvenlik, güç tüketimi, yerleşik özelliklere erişim, back-end iletişimi, açık kaynak.
- En yaygın mobil dil JavaScript; Android'de Kotlin, iOS'ta Swift öne çıkıyor.
- Android katmanları: System Apps, Java API Framework, Native C/C++ Libraries + Android Runtime, HAL, Linux Kernel.
- ART, Dalvik VM'in yerini aldı; JIT çalıştırma anında, AOT yükleme anında derler.

## Detaylı Açıklamalar

- Cross-platform ile hybrid ilişkisi
  - Web teknolojisi kullanan bir cross-platform aracıyla yazılan kod telefona bir paket olarak yüklenir ve WebKit üzerinden çalışır. Mobil webden farkı, bir container'ın uygulamayı paketleyip markete native gibi koymasıdır. Bu yüzden hybrid geliştirme çoğu zaman cross-platform araçlarıyla yapılır ve karşılaştırma tablosunda ayrı sütun olarak yer almaz.
  - Web teknolojisi kullanmayan cross-platform araçları da vardır: Flutter Dart dilini, Xamarin C# dilini kullanır. Bu dilleri bilen geliştirici bulmak gerektiği için maliyet, web teknolojisi kullanan araçlara göre biraz daha yüksektir.

- Karşılaştırma tablosunun gerekçeleri
  - Uygulama kalitesinde cross-platform için "Medium to Low" yazılmasının nedeni araçların çeşitliliğidir. React Native ve Flutter gibi yeni araçlar iyi sonuç verirken PhoneGap gibi eski araçlarda kullanıcı daha çok "uygulama yapılabiliyor mu" sorusuyla ilgilenir, performans geri planda kalır.
  - Potansiyel kullanıcıda mobil web en geniştir; akıllı telefon gerekmez, feature phone (KaiOS gibi) bile yeter. Cross-platform da bugün yalnız iki büyük platform kaldığı için çok geniş kitleye ulaşır.
  - Güvenlikte cross-platform "Not good" yazıldı, ama son yıllarda araçların bu konuya önem verdiği için beş yıl öncesine göre daha iyidir.

- Cross-platform framework mimarisi
  - Web teknolojileriyle yazılan uygulama en üstte durur. Altındaki framework katmanı plug-in'ler, JavaScript API ve UI bileşenlerinden oluşur ve framework'ün kalbidir. Bu katman alttaki Android API ve iOS API ile ilişki kurar. Framework ne kadar çok yeni API'yi destekler ve kodu iyi dönüştürürse o kadar güçlüdür. Hangi platforma öncelik verildiyse o platformda daha optimize kod üretilir.

- Uygulama verisinin sunucuya aktarımı
  - Büyük veriler toplu gönderilmek yerine telefonda işlenip gönderilmelidir. Uygulamalar gönderimi gece (yedekleme örneği) ya da telefon şarja takılıyken yapmayı seçebilir. Verinin gerçek zamanlı gitmesi gerekip gerekmediği analiz edilir; buna göre Wi-Fi ya da mobil şebeke seçeneği kullanıcıya sunulabilir.
  - Çok sayıda görsel içeren listelerde verinin bir anda değil, kullanıcı kaydırdıkça parça parça çekilmesi gerekir; eskiden ListView ile yapılan bu iş RecyclerView ile yapılır.

- Java, Kotlin ve diğer diller
  - Java önce bytecode'a derlenir, sonra sanal makinede yorumlanır; bu yüzden hem derlenen hem yorumlanan dildir ve taşınabilirdir. Garbage collector bellekte sahipsiz nesne bırakmaz, ama arka planda sürekli çalıştığı için yavaşlığa ve kaynak tüketimine yol açar.
  - Kotlin daha sade sözdizimiyle daha az kodla geliştirme sağlar; bir öğrenme süreci gerektirir.
  - Python'ın bugünkü yükselişi, veri işleme kütüphanelerinin zenginliği (pandas, scikit-learn), kolay kodlanması ve veri biliminin yaygınlaşmasından gelir; mobil tarafta ise öne çıkmıyor.

- Android mimarisinde derleme
  - Hocanın ders sonundaki kısa açıklamasına göre Android önce JIT kullanıyordu: uygulama her açıldığında derleniyordu, bu performansı düşürüyordu. AOT ile uygulama yüklenirken derlenir ve hemen çalışır, ama derlenmiş kod daha çok yer kaplar. Bugün ikisinin ortası bir çözüm kullanılır.
  - Eski APK'lar bütün diller ve ekran boyutları için dosyaları aynı pakette taşıyordu. Android App Bundle ile cihaza yalnız onun ihtiyaç duyduğu dosyalar aktarılır; örneğin 50 MB yerine 10 MB.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
