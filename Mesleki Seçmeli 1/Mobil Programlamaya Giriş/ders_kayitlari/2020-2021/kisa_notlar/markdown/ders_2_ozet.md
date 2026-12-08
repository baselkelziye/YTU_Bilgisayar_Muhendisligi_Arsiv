# Ders 2 Çalışma Özeti: Mobil İşletim Sistemleri ve Uygulama Geliştirme Yaklaşımları

## Genel Konular

- Mobile computing tanımı ve üç alt alanı
  - Tahtadaki tanım (ekrandan, 00:10:00): "Mobile computing is a technology that allows transmission of data, voice and video via a computer or any other wireless enabled device without having to be connected to a fixed physical link." Mobiliteyi sağlayan, cihazın sabit fiziksel bağlantı olmadan haberleşebilmesidir.
  - Mobile communication: NFC, Bluetooth, Bluetooth Low Energy, Wi-Fi ve GSM operasyonları; bunların altında hücresel ağ (cellular network) ve bugün süren 5G çalışmaları. Fiziksel bağlantı olmadığı için uzaydan görüntü aktarımı da (uydu haberleşmesi mantığıyla) bu başlıkta değerlendirilebilir.
  - Mobile hardware: ARM tabanlı işlemci ve mikrodenetleyiciler, bellek, SD kart, kapasitif ve rezistif dokunmatik ekranlar, katlanabilir ekranlar, akıllı saatlerde küçültülmüş ve az enerji harcayan donanım. Batarya kritik olsa da doğrudan bilgisayar mühendisliğinin alanı değildir.
  - Mobile software: işletim sistemleri, enerji yönetimi mekanizmaları (Android Doze), uygulamalar ve uygulama geliştirme teknikleri.

- ARM ve RISC mimarisi
  - İşlemcilerde iki temel komut seti yaklaşımı vardır: RISC (Reduced Instruction Set Computer) ve CISC (Complex Instruction Set Computer).
  - ARM ailesi RISC kullanır; daha basit komutlarla daha az enerji harcar. Mobilde Intel ailesine göre baskın olmasının nedeni budur. Bazı hesaplama açısından karmaşık işlerde CISC'e göre performansı bir miktar düşüktür.

- Donanım ve yazılım tarafında enerji tasarrufu
  - Yardımcı işlemci (co-processor): Apple telefonlarında ana işlemcinin yanında sensör verisini işleyen ayrı bir işlemci vardır. Sensörler saniyede çok sayıda örnek ürettiği için bu iş ana işlemcide kalsaydı ana işlemci hiç uyuyamazdı. Az enerji harcayan yardımcı işlemci sensör verisini toplar, ana işlemci uyuyabilir.
  - Çok çekirdekli mobil işlemcilerde çekirdeklerin bir kısmı az iş gerektiren durumlarda kapalı tutularak enerji korunur.
  - Android Doze: telefonun hareketsiz ve kullanılmadığı anları tespit eden, arka plan işlerinin (örneğin mesajlaşma uygulamasının sunucu sorgulama sıklığı) sıklığını azaltan yazılımsal mekanizma. Daha gelişmiş, makine öğrenmesi tabanlı yaklaşımlar da vardır.

- İşletim sistemi türleri ve mobil işletim sisteminin farkları
  - İşletim sistemi, üzerinde çalıştığı donanımın kaynaklarını yöneten temel yazılımdır. Türleri: desktop, server, real-time, mobile, embedded (giyilebilirler, örneğin Tizen) ve robotlar için ROS.
  - Her cihaz grubu için ayrı işletim sistemi tasarlanır: PC işletim sistemindeki gereksiz özellikler mobile taşınmamalı, mobilde gereken yetenekler (enerji yönetimi) eklenmelidir. PC işletim sistemi telefonda çalışsaydı pil saatler içinde tükenirdi.
  - Temel görevler ortaktır: process management, memory management, dosya sistemi, device driver yönetimi, networking, security.
  - Mobil işletim sistemine özgü gereksinimler: enerji ve genel kaynak kısıtı; çok sayıda sensörden yüksek frekansla gelen verinin (kesmelerin) verimli işlenmesi; kablosuz bağlantılar (hücresel veri, Wi-Fi) arasında otomatik ve akıllı geçiş; sürekli çevrimiçi kalma; aynı anda birden fazla kullanıcının desteklenmemesi (misafir modu gibi özel durumlar dışında).

- Mobil işletim sistemleri listesi (ekrandan, 00:55:00)
  - Tahtaya yazılanlar: iOS, Android, Symbian, Windows Phone, BlackBerry OS, KaiOS, Tizen, Bada, Kali Linux, Harmony, Sailfish, Ubuntu Touch. Hâlâ yaşayanlar işaretlendi: iOS, Android, KaiOS, Tizen, Harmony, Sailfish, Ubuntu Touch.
  - Pazar payı (hocanın verdiği yaklaşık değerler): Android yaklaşık %75, iOS yaklaşık %25, KaiOS %1'in altında. Pratikte iki işletim sistemi kalmıştır. Alternatiflerin çoğu Linux çekirdeğini kullanır ve topluluk projesi olarak yaşar.
  - Tarihçe: telefonlardaki ilk mobil işletim sistemi Nokia'nın kullandığı Symbian'dır (2000'lerin başı). Avuç içi bilgisayarlar için Palm OS da anılır. İlk akıllı telefon 2007'de iOS ile, ardından Google'ın Android'iyle geldi.

- iOS ve Android karşılaştırması
  - Lisans: iOS kapalı kaynak (proprietary), Android açık kaynaktır. iOS topluluk desteği almadan kendi kaynaklarıyla geliştirilir; bu güvenlikte avantaj sağlar.
  - Cihaz çeşitliliği: iOS'ta düşük, Android'de çok yüksektir. Apple donanımı da kendisi ürettiği için yazılım-donanım uyumu en üst düzeydedir. Android'de üreticiler kendi ROM'larını hazırlamak zorundadır; Android pil tüketiminde iOS ile yarışmak için daha büyük batarya kullanır.
  - Güncellemeler: iOS'ta planlı ve eski cihazlara da gelir; Android'de bir ay, beş ay sonra gelebilir ya da hiç gelmeyebilir. Bu, eski sürümde kalan cihazlarda güvenlik sorunu yaratır.
  - Uygulama yükleme: Android'de market dışı uygulama (izin verilirse) yüklenebilir; iOS'ta uygulama ya App Store'dan ya da geliştirici modundaki bir Mac aracılığıyla yüklenir. iOS'ta yayın denetimi sıkı, gereksiz (junk) uygulama az; Android de son dönemde temizliğe gitti.
  - Jailbreak (iOS) ve root (Android): tüm kaynaklara erişim sağlar, performans artabilir; ama garanti ve güvenlik kaybedilir.
  - Programlama dilleri: iOS'ta Swift ve Objective-C (Swift 2014'ten beri); Android'de Java ve Kotlin, alt seviye için NDK ile C/C++.
  - Bellek: iOS cihazlarda yalnız dahili bellek vardır, genişletilemez. Android'de internal ve external (SD kart) bellek vardır; hassas veri internal bellekte tutulmalıdır.
  - Custom ROM: Android üreticileri kendi ana ekranı, klavyesi gibi özellikleri ekler; iOS'ta yoktur.
  - ADB ile komut satırından test, mobile device management (MDM) ile kurumların cihazı kısıtlayabilmesi, telefonu USB depolama gibi kullanma Android'de daha kolaydır. iOS arka plan işlerini enerji için sınırlar.
  - Geliştirme: iOS için Apple cihazı gerekir ve iOS simülatör sunar; Android emülatör sunar.

- Simülasyon ve emülasyon (ekrandan, 01:25:00)
  - Simülasyon: başka bir sisteme benzer davranan ama tamamen farklı biçimde gerçeklenen sistem; temel davranışı verir ama sistemin bütün kurallarına uymayabilir.
  - Emülasyon: başka bir sistem gibi birebir davranan ve emüle edilen sistemin bütün kurallarına uyan sistem.
  - Emülatör: makine seviyesi/assembly dillerle yazılır, hata ayıklamaya daha uygundur, complete re-implementation. Simülatör: yüksek seviye dillerle yazılır, hata ayıklama için zayıftır, partial re-implementation.
  - Emülatör donanımı taklit ettiği için yavaştır ve çok kaynak tüketir; buna karşılık sensör senaryoları dahil gerçeğe yakın test sağlar.

- Mobil güvenlik
  - Telefona erişim: parmak izi, Face ID, PIN (4 haneden 6 haneye çıktı), desen (pattern), bazı firmalarda ses tanıma.
  - Çok adımlı kimlik doğrulama: SMS ya da banka uygulamasıyla gelen tek kullanımlık şifreler; Level of Assurance (LoA 1-4) seviyeleri ve SIM kart üzerinde yapılan kimlik doğrulama.
  - Uygulama seviyesinde uçtan uca şifreleme (anlık mesajlaşma uygulamaları): uygulamanın içindeki verinin korunmasından geliştirici sorumludur.
  - İşletim sistemi seviyesinde: bootloader kilidi, izin sistemi. Rehber, kamera, galeri, mesajlar gibi kaynaklar için izin gerekir. Android'de izin manifest'te ve izin türüne göre çalışma anında (runtime) istenir; kullanıcı "bu seferlik" ya da "her zaman" izin verebilir.
  - Güvenli ve standart kod için framework kullanılmalıdır (PHP'de Laravel, iOS'ta Cocoa Touch). IDE geliştirme ortamı sağlar, framework kütüphane ve API düzeyinde destek verir.

- Mobil uygulama geliştirme yaklaşımları (ekrandan, 02:10:00)
  - Native development, cross-platform tools development, hybrid app development, mobile web development, progressive web app development.
  - Native: işletim sistemi üreticisinin SDK'sı (iOS SDK, Android SDK) ile geliştirme. Donanıma ve UI bileşenlerine doğrudan erişim, en iyi kullanıcı deneyimi, en iyi enerji verimliliği ve kod boyutu. Dezavantaj: her platform için ayrı uzman ve ayrı kod.
  - Cross-platform: "write once, run anywhere". Günümüzün öne çıkanları Flutter (Dart) ve React Native (JavaScript). Diğerleri: Xamarin (C#), Ionic, PhoneGap. Bu araçların çoğu JavaScript, HTML, CSS kullanır. Seçim ölçütleri: hangi işletim sistemlerini desteklediği, üretilen kodun verimliliği, native bileşenleri ne kadar desteklediği. Oyun ve düşük seviye iş için hâlâ native tercih edilir.
  - Hybrid: web teknolojileriyle yazılan uygulama bir container'a alınıp markete konacak biçimde paketlenir (Cordova gibi araçlarla), ama WebView/WebKit üzerinde çalışır. React Native ise web view kullanmaz, native bileşenlere dönüştürür.
  - Mobile web ve progressive web app: temel mantık responsive tasarım ve HTML5 özellikleri; güvenlik kullanılan tarayıcıya bağlıdır; hızlı geliştirme ve her cihazdan erişim sağlar.

## Hocanın Özellikle Vurguladığı Kısımlar

- ARM'ın mobilde baskın olmasının nedeni RISC komut seti ve düşük enerji tüketimidir.
- Mobil işletim sistemi masaüstü işletim sisteminden enerji kısıtı, sensör verisinin yoğunluğu, kablosuz bağlantı yönetimi ve tek kullanıcılı yapıyla ayrılır.
- Emülatör ile simülatör arasındaki fark (hocanın her yıl sorduğu soru): emülatör donanımı birebir taklit eder, simülatör yalnız fikir verir. Hoca uçuş simülatörü ve İstanbul trafiği simülasyonu benzetmelerini kullandı.
- Hoca testlerin mümkünse gerçek telefonda yapılmasını, emülatörün telefon yoksa kullanılmasını önerdi.
- Uygulama geliştirirken izinler çok dikkatli yönetilmelidir; izinlerin sayısı ve çeşidi artıyor.
- Uygulama mutlaka bir framework ile geliştirilmelidir.
- Android için Java mı Kotlin mi sorusunda hocanın önerisi Kotlin'dir.
- Native development bilmek önemlidir; ama React Native ve Flutter artık native ile ciddi biçimde yarışır.

## Kısa Tekrar Notları

- Mobile computing = sabit fiziksel bağlantı olmadan veri, ses, video aktarımı; alt alanlar: communication, hardware, software.
- ARM = RISC = düşük enerji; CISC = karmaşık komut seti.
- Apple yardımcı işlemcisi sensör verisi için; Android Doze hareketsiz telefonda arka plan işlerini azaltır.
- İşletim sistemi türleri: desktop, server, real-time, mobile, embedded, ROS.
- Yaşayan mobil işletim sistemleri: iOS, Android, KaiOS, Tizen, Harmony, Sailfish, Ubuntu Touch; pazar Android ~%75, iOS ~%25.
- İlk telefon işletim sistemi Symbian; ilk akıllı telefon 2007, iOS.
- iOS: kapalı kaynak, az cihaz, düzenli güncelleme, Swift/Objective-C, genişletilemeyen bellek, jailbreak. Android: açık kaynak, çok cihaz, düzensiz güncelleme, Java/Kotlin/NDK, SD kart, custom ROM, root.
- Emülatör: makine seviyesi dil, debugging'e uygun, complete re-implementation, yavaş. Simülatör: yüksek seviye dil, debugging'e zayıf, partial re-implementation.
- Erişim güvenliği: parmak izi, Face ID, PIN, desen, ses tanıma; LoA seviyeleri; izinler manifest ve runtime.
- Beş geliştirme yaklaşımı: native, cross-platform, hybrid, mobile web, PWA.
- Flutter → Dart, React Native → JavaScript, Xamarin → C#.

## Detaylı Açıklamalar

- Mobile computing'in üç alt alanı araştırma alanı seçmek için de bir haritadır. Communication tarafında NFC, Bluetooth, BLE ve Wi-Fi gibi kısa menzilli teknolojiler bir grup oluşturur; hücresel ağ ve 5G çalışmaları ise ayrı ve bugün çok aktif bir alandır. Hardware tarafında işlemci ailesi en temel konudur: ARM ailesi RISC komut setiyle daha basit komutlar kullanır ve daha az enerji harcar; karşılığında karmaşık hesaplamalarda CISC'e göre performansı biraz düşüktür. Software tarafı işletim sistemlerini, enerji yönetimi mekanizmalarını ve uygulama geliştirme tekniklerini kapsar.

- Enerji tasarrufu hem donanımda hem yazılımda çözülür. Donanımda Apple'ın yardımcı işlemcisi, sensörlerden yüksek frekansla gelen veriyi ana işlemciye yük olmadan toplar; ana işlemci özellikle telefon kullanılmazken uyuyabilir. Çok çekirdekli işlemcilerde bazı çekirdekler hafif işlerde kapalı tutulur. Yazılımda Android Doze, telefonun hareketsiz kaldığını tespit edip arka plan görevlerini seyrekleştirir.

- Mobil işletim sistemleri çoğunlukla sıfırdan yazılmaz; var olan çekirdekler sadeleştirilir. Android Linux çekirdeğini kullanır, iOS Unix tabanlı Darwin üzerine kuruludur. Hocaya göre ileride IoT cihazları için de aynı yol izlenecek, var olan işletim sistemlerinin sadeleştirilmiş halleri kullanılacaktır.

- iOS ve Android farklarının çoğu iki şirketin stratejisinden doğar. Apple donanımı ve yazılımı birlikte ürettiği, cihaz çeşitliliği az olduğu için optimizasyon, güncelleme ve güvenlik avantajı elde eder; karşılığında geliştiriciyi kısıtlar (arka plan işleri, yayın denetimi, emülatör yerine simülatör, geliştirme için Apple cihazı şartı). Android ise geliştiriciye geniş erişim, market dışı yükleme, ADB, custom ROM ve MDM gibi esneklikler verir; karşılığında cihaz çeşitliliği yüzünden güncelleme ve güvenlik sorunları yaşar. Hoca bunu kıyafet benzetmesiyle anlattı: herkese uyacak tek bir kıyafet dikilemez; iOS el işçiliği, Android ise genel kalıplara göre üretilen fason üretim gibidir.

- Simülatör ile emülatör farkı test stratejisini belirler. Emülatör donanımı birebir taklit eder, bu yüzden yazması zordur, düşük seviye dillerle yazılır, yavaş çalışır ama hata ayıklamaya uygundur ve sensör senaryoları dahil gerçeğe yakın test verir. Simülatör yalnız genel davranışı canlandırır; bellek sıkışıklığı, performans gibi gerçek donanım etkilerini göstermez. Apple, gerçek donanımdan farklı bir deneyimin kullanıcı deneyimini bozmasını istemediği için emülatör yazmaz, yalnız simülatör sunar. Bir öğrencinin "emülatör sanal makinedir" önerisine hoca, ikisinin de yazılım olduğunu, sanal cihaz demenin tam doğru olmadığını söyledi.

- Güvenliğin iki boyutu vardır: telefona erişim ve verinin korunması. Erişimde biyometrik yöntemler (parmak izi, Face ID), PIN ve desen kullanılır. Verinin korunmasında işletim sistemi izin sistemini gittikçe sıkılaştırır; Android'de izinler manifest dosyasına yazılır, birçok izin türü için ayrıca kod içinde çalışma anında kullanıcıdan istenir. Uygulamanın kendi verisinin (örneğin mesajlaşma uygulamalarında uçtan uca şifreleme) korunmasından geliştirici sorumludur. Framework kullanmak, standart ve güvenlik açığı az kod yazmayı kolaylaştırır.

- Uygulama geliştirme yaklaşımları bir ödünleşimdir. Native geliştirme en iyi performans, enerji verimliliği ve kullanıcı deneyimini verir ama iki platform için iki uzman ve iki kod tabanı ister. Cross-platform araçlar ilk çıktıklarında çok sayıda platformu desteklemeye çalıştıkları için UI ve UX bakımından zayıftı; bugün React Native ve Flutter native UI bileşenleri üretebildiği için native ile yarışır. Hybrid uygulamalar web kodunu markete konacak paket içinde WebView'da çalıştırır; React Native ve Ionic gibi araçlar bu ihtiyacı karşıladığı için hybrid yaklaşım bugün daha az kullanılır. Mobile web ve PWA'da her şey tarayıcı üzerinden yürür; hız ve her cihazdan erişim avantajı vardır, güvenlik tarayıcıya bağlıdır. Hoca, uygulamanın yalnız kullanılan bölümünün indirildiği Android instant app yaklaşımının yeni bir yön olduğunu da belirtti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
