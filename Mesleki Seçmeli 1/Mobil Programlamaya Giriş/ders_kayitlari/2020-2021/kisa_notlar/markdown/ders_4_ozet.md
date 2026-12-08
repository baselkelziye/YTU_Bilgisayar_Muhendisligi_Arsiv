# Ders 4 Çalışma Özeti: Android Geliştirme Ortamı, MVC/MVVM Tasarım Desenleri ve Uygulama Bileşenleri

## Genel Konular

- JIT ve AOT derleme (geçen dersin tekrarı)
  - JIT (just-in-time): uygulama her başlatıldığında, kullanılmadan hemen önce derlenir; her açılışta bekleme olur.
  - AOT (ahead-of-time): uygulama kurulurken bir kez derlenir; sonraki açılışlarda yeniden derleme gerekmez, zaman kazanılır.
  - AOT'un eksileri: platformda değişiklik olduğunda önceden derlenmiş kodla uyumsuzluk çıkabilir, derlenmiş kod diskte yer kaplar.
  - Android bu ikisinin birleşimini kullanır. Dalvik sanal makinesinin yerini Android Runtime (ART) almıştır.
- Android ile geliştirme yapılabilecek cihaz türleri (ekrandan, 00:30:00)
  - Telefon ve tablet, akıllı saat, akıllı TV, Android Auto (araçlar), Android Things (IoT cihazları).
  - Android Studio'da proje açılırken hedef ortam seçilir. Her hedefin arayüz önerileri ve arka plandaki kütüphaneleri farklıdır.
- Native Android geliştirme için gereken yazılım ve donanım (ekrandan, 00:35:00)
  - Yazılım: JDK, JRE, Android SDK, Android NDK (isteğe bağlı), Android Studio IDE.
  - Test ortamı: emülatör ve/veya Android işletim sistemli bir telefon ya da başka bir cihaz.
  - Donanım: PC, masaüstü ya da dizüstü; macOS, Linux veya Windows. Her işletim sisteminin ayrı gereksinimleri vardır.
  - NDK yalnız alt seviye (C/C++) geliştirme için gerekir.
  - Android Studio, IntelliJ IDEA altyapısı üzerine kurulmuş bir IDE'dir.
- Fizibilite
  - Uygulamanın native, cross-platform ya da mobil web olmasına göre geliştirme ortamı ve çalışacağı ortam belirlenir.
  - En düşük API seviyesindeki telefonların donanımı uygulamanın performans ihtiyacını karşılamalıdır.
  - Girişimcilik açısından donanım, yazılım ve personel maliyeti, pazar ve geri dönüş de hesaplanmalıdır.
- Arayüz geliştirme
  - Arayüz önce mockup araçlarıyla tasarlanabilir.
  - Android Studio'daki Layout Editor ile buton, metin alanı, spinner gibi bileşenler sürüklenip yerleştirilebilir; XML'i elle yazmak zorunlu değildir.
  - Tarih almak gibi işler için picker ve spinner gibi uygun bileşenler araştırılmalıdır.
- Tasarım desenleri: MVC ve MVVM
  - Tasarım deseni: uygulamanın belli kurallara ve standartlara uygun geliştirilmesini, test edilebilirliğini, okunabilirliğini ve bakımını kolaylaştıran kurallar bütünüdür.
  - Mobil tarafta öne çıkan iki desen: MVC (Model-View-Controller) ve MVVM (Model-View-ViewModel).
  - MVC: Model veriyi yönetir, View veriyi kullanıcıya gösterir (presentation logic), Controller ikisi arasındaki işlemlerden sorumludur (business logic).
  - MVVM: View ile ViewModel arasında çift yönlü data binding vardır; Model tarafı business logic ve veriyi taşır.
- Android uygulamasının temelleri
  - Diller: Kotlin, Java, C++ (ekrandan, 01:40:00).
  - Kod ve kaynak dosyaları APK adlı arşiv dosyasında (Android Package) birleştirilir.
  - Yeni dağıtım biçimi: Android App Bundle.
  - Her uygulama kendi sandbox'ında, ayrı bir süreç olarak çalışır.
  - Dört temel bileşen: Activity, Service, Broadcast Receiver, Content Provider. Bunlara ek olarak Intent, AndroidManifest dosyası ve uygulama kaynakları vardır.
- Device configuration changes, izinler ve runtime izin istekleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Native uygulama geliştirme ile Android uygulaması geliştirme aynı şey değildir
  - Android uygulaması cross-platform araçlarla da geliştirilebilir. Bu derste kod tarafında native geliştirme ve Java kullanılır.
  - Dersin amacı dili öğretmek değil, Android'in özelliklerini bir aracı dil üzerinden kullanmaktır.
- Layout Editor'deki görünüm ile telefon ya da emülatördeki görünüm aynı olmayabilir
  - Bu yüzden XML koduna müdahale edebilmek ve sözdizimini bilmek gerekir. Ezber yerine neyin ne olduğunu bilmek önemlidir.
- Veriyi işleyen kısım ile veriyi sunan kısım mutlaka birbirinden ayrılmalıdır
  - Hangi tasarım deseni seçilirse seçilsin bu ayrım kodun yeniden kullanımını ve bakımını kolaylaştırır.
- MVVM, MVC'den daha yeni diye her zaman daha iyi değildir
  - Verinin çok sık değiştiği uygulamalar ve single page application'lar için MVVM, diğer uygulamalar için MVC tercih edilir.
- Device configuration change sonrası veri kaybı
  - Ekran döndürüldüğünde ya da dil değiştiğinde activity yeniden oluşur. Ekrandaki bilgiler `onSaveInstanceState()` ile saklanmazsa kaybolur.
- Fizibilite çalışması
  - Uygulama yalnız belli telefonlarda çalışıp diğerlerinde çalışmazsa ve kullanıcıya bu söylenmezse geliştiricinin itibarı zarar görür.
- R.java elle değiştirilmemelidir
  - Android Studio tarafından otomatik üretilir; değiştirmek yapıyı bozabilir.

## Kısa Tekrar Notları

- JIT: her açılışta derleme. AOT: kurulumda bir kez derleme, daha hızlı açılış, daha çok disk.
- ART, Dalvik'in yerini aldı ve JIT ile AOT'u birlikte kullanır.
- Hedef cihazlar: telefon/tablet, saat, TV, Auto, Things.
- Gerekenler: JDK, JRE, Android SDK, NDK (isteğe bağlı), Android Studio, emülatör veya cihaz.
- MVC: Model = veri, View = sunum, Controller = business logic. Giriş noktası Controller'dır.
- MVVM: View, ViewModel, Model. Giriş noktası View'dur. View ile ViewModel arasında data binding vardır.
- MVC'de View'un Controller'a referansı yoktur. MVVM'de View'un ViewModel'e referansı vardır.
- MVVM: ayrı birim testi kolay, bakım ve bileşen yeniden kullanımı kolay; karmaşık data binding'lerde hata ayıklama zorlaşır.
- APK: kod + kaynak dosyalarından oluşan arşiv. App Bundle: cihaza yalnız ona uygun dosyalar gönderilir, boyut küçülür.
- Kaynak dosyaları: layout XML'leri, strings.xml, colors.xml, drawable/mipmap görselleri, ses ve video dosyaları.
- Activity: kullanıcıyla etkileşimin giriş noktası olan tek ekran.
- Service: arayüzü olmayan, arka planda uzun süren işler. Bellek yetmezse ilk feda edilenlerdendir.
- Broadcast Receiver: sistemin ya da uygulamaların yayınladığı olaylara (şarj, Wi-Fi, uçak modu) tepki verir.
- Content Provider: uygulamalar arası veri paylaşımı (rehber, galeri, mesajlar), izinlerle.
- Intent: bileşenleri etkinleştiren asenkron mesaj. Explicit: hedef activity verilir. Implicit: yapılacak iş beyan edilir, sistem uygun uygulamaları sunar.
- AndroidManifest.xml: bileşenlerin tanımı, izinler, `uses-feature`, `uses-sdk`, `intent-filter`.
- İzinler: normal izinler manifestte, dangerous izinler çalışma anında istenir.

## Detaylı Açıklamalar

- **JIT, AOT ve ART.** JIT derlemede uygulama her başlatıldığında derlenir ve kullanıcı bu süreyi bekler. AOT derlemede derleme kurulum sırasında bir kez yapılır, böylece her açılışta zaman kazanılır. Buna karşılık platform güncellendiğinde önceden derlenmiş kodla uyumsuzluk çıkabilir ve derlenmiş kod diskte ek yer kaplar. Google, Android için ikisini birleştiren bir yapı kullanır: Dalvik sanal makinesinin yerine gelen Android Runtime (ART) ortamında Java ya da Kotlin ile yazılan kod bir sanal işlemci üzerinde çalışır ve oradan makine koduna dönüştürülür.

- **Geliştirme ortamı ve donanım gereksinimleri.** Android Studio kurulduğunda telefon ve tablet, akıllı saat, akıllı TV, Android Auto ve Android Things gibi seçenekler gelir. Her seçenek farklı arayüz önerileri ve kütüphanelerle gelir, bu yüzden proje açılırken hedef ortam baştan belirlenmelidir. Native geliştirme için JDK, JRE, Android SDK ve Android Studio gerekir. NDK yalnız C/C++ ile alt seviye geliştirme yapılacaksa kurulur. Test için emülatör ya da Android'li gerçek bir cihaz kullanılır. Hoca, Android Studio için en az 4 GB RAM (tavsiye edilen 8 GB) ve yaklaşık 4 GB disk alanından söz etti; geliştirmenin yapılacağı makinenin özellikleri de bağlayıcıdır.
  - Fizibilite: uygulamanın native mi, cross-platform mu, mobil web mi olacağı; en düşük API seviyesi; o seviyedeki telefonların donanımının yeterli olup olmadığı önceden incelenmelidir. Girişimcilik açısından ekipman, yazılım ve personel maliyeti ile potansiyel müşteri ve yıllık satış tahmini de yapılmalıdır.

- **Tasarım desenlerinin amacı.** Tasarım desenleri yalnız mobil uygulamalar için değil, her türlü uygulama için geçerlidir. Verinin, arayüzün ve veriyi işleyen mekanizmanın birbirinden ayrılması sayesinde arayüzdeki bir değişiklik bütün kodun yeniden yazılmasını gerektirmez, arka plandaki bir değişiklik de arayüze dokunmayı gerektirmez. Böylece kod daha hızlı geliştirilir, hatalar daha çabuk çözülür ve uygulama çalışırken küçük müdahalelerle güncellenebilir.

- **MVC deseni.** Kullanıcı View ile etkileşir, View bunu Controller'a bildirir (ekrandan, 00:45:00). Bütün aksiyonlar Controller'a aktarılır, Controller'daki değişiklikler Model'e yansıtılır. <!-- BELİRSİZ: MVC diyagramının geri kalan adımları karelerde görünmüyor; altyazıda bu kısım bozuk. -->
  - Model: verinin saklandığı ve yönetildiği kısımdır. Veri saklamak için yazılan sınıflar ve onlardan oluşturulan nesneler Model'e girer.
  - View: verinin kullanıcıya gösterildiği kısımdır (presentation logic).
  - Controller: ön yüz ile arka plandaki veri arasında yapılması gereken işlemlerden sorumludur (business logic).

- **MVVM deseni.** Diyagram şöyledir (ekrandan, 01:05:00):

  ```text
  View  <-- Data Binding -->  ViewModel  ------>  Model
                                         <- - - -
  [Presentation ve Presentation Logic]   [Business Logic ve Data]
  ```

  Controller'ın yerini ViewModel almıştır. Sunulan veri ile o veriyi sunarken yapılan işlemler birbirine yaklaştırılmıştır. Bir öğrencinin belirttiği gibi veri ViewModel üzerinden iki yönde daha hızlı akar. Bu yüzden MVVM verinin sık değiştiği uygulamalarda ve single page application'larda daha başarılıdır. Birim testleri MVVM'de daha kontrollü yapılır, MVC'de daha çok çaba ister.

- **MVC ile MVVM farkları** (ekrandan, 01:10:00 ve 01:15:00):

  | | MVC | MVVM |
  |---|---|---|
  | Giriş noktası | Controller | View |
  | Bire-çok ilişki | Controller ile View arasında | View ile ViewModel arasında |
  | Referans | View'un Controller'a referansı yoktur | View'un ViewModel'e referansı vardır |
  | Zorluk | Modelin okunması, değiştirilmesi, birim testi ve yeniden kullanımı zordur | Karmaşık data binding'lerde hata ayıklama zorlaşır |
  | Kolaylık | Model bileşeni kullanıcıdan ayrı test edilebilir | Ayrı birim testi kolaydır, kod olay güdümlüdür |

  MVVM'in avantajları: bakımı ve testi kolaydır, bileşenleri yeniden kullanmak kolaydır. View ile ViewModel arasındaki sıkı bağlantı, uygulama karmaşıklaştığında ya da yapı doğru kurulmadığında yönetilebilirliği zorlaştırır. Hoca, MVC'de bir döngü olduğunu, MVVM'de ise iletişimin tek bir hat üzerinden yürüdüğünü ve döngünün işi yavaşlattığını söyledi. MVP deseni bu dersin kapsamı dışında bırakıldı.

- **APK ve Android App Bundle.** Java/Kotlin ile yazılan kaynak kod ve programlama dili dışındaki bütün kaynak dosyaları (layout XML'leri, dil çevirilerinin tutulduğu strings.xml, renkler, ikonlar, görseller, ses ve video dosyaları) APK adlı arşivde birleşir. APK'da hangi cihaza kurulursa kurulsun bütün cihaz seçeneklerine ait dosyalar yüklendiği için dosya şişer. App Bundle'da geliştirici bütün cihazlar için bir dosya havuzu hazırlar; uygulama marketten indirilirken cihazın marka ve modeli incelenir ve yalnız o cihaza uygun dosyalar (örneğin yüksek ya da düşük çözünürlüklü görseller) gönderilir. Böylece boyut küçülür ve kullanıcı memnuniyeti artar.
  - APK'da AndroidManifest.xml, layout dosyaları ve strings.xml yer alır. R.java her kaynak bileşenine bir ID verir ve Java kodu ile kaynak dosyaları arasındaki bağlantıyı bu ID'ler üzerinden kurar.

- **Sandbox.** Her uygulama ayrı bir süreç olarak, sanki ayrı bir sanal makinede çalışıyormuş gibi diğerlerinden izole çalışır. Geliştirici bağlantı kurmadıkça A uygulamasının B uygulamasıyla ortak bir yetkisi olmaz. Böylece zararlı bir uygulamanın diğerlerini etkileme ihtimali en aza iner.

- **Farklı cihazlara uyum.** Android'deki en büyük zorluk cihaz çeşitliliğidir. Farklı ekran boyutları için uyumlu layout'lar ve farklı çözünürlükler için medya dosyaları sağlanması beklenir.

- **Activity.** Her görünür ekran bir activity'dir. Bir e-posta uygulamasında giriş ekranı, menü ekranı, e-postaların listelendiği ekran ve e-posta yazma ekranı ayrı activity'lerdir. Bankacılık uygulamasında hesap detayı, EFT ve havale ekranları; havalimanı uygulamasında gelen ve giden uçuşların ekranları da örnektir. Bir giriş sayfasındaki bütün alanlar tek bir activity'ye aittir. Bir activity, fragment'lar ile alt parçalara bölünebilir; hoca bunu süreç ile iş parçacığı (thread) ilişkisine benzetti. Android Studio proje açarken boş activity, harita activity'si, reklam activity'si gibi hazır şablonlar sunar. Ders boyunca en çok uğraşılacak bileşen activity'dir.

- **Service.** Arka planda çalışan, arayüzü olmayan ve uzun süren işler (dosya indirme, müzik çalma) içindir (ekrandan, 02:00:00). Kısa süren arka plan işleri için WorkManager, JobScheduler gibi başka bileşenler vardır. Service'in en büyük dezavantajı, sistem RAM'e ihtiyaç duyduğunda ilk feda edilen yapılardan biri olmasıdır.

- **Broadcast Receiver.** Sistem ile uygulamalar arasındaki ve uygulamaların kendi aralarındaki iletişimi izler. Şarjın belli bir seviyenin altına düşmesi, şarja takılma, Wi-Fi'a bağlanma, uçak moduna geçme gibi durum değişikliklerini işletim sistemi yayınlar; bu bilgiye kayıtlı uygulamalar tanımladıkları aksiyonu çalıştırır. Örneğin bir veri aktarımı yalnız Wi-Fi'a bağlanınca başlatılabilir. Hoca bunu PC'deki kesme (interrupt) mekanizmasına benzetti.

- **Content Provider.** Uygulamalar arasında veri aktarımını ve paylaşımını yönetir (ekrandan, 02:15:00). Paylaşılan veri dosya sisteminde, SQLite veritabanında, web'de ya da başka bir kalıcı depoda olabilir. Gerekli izni olan her uygulama content provider'ı sorgulayabilir. Rehber, galeri ve mesajlar bu yolla paylaşılır.

- **Intent.** Activity, service ve broadcast receiver, intent adı verilen asenkron bir mesajla etkinleştirilir (ekrandan, 02:20:00). Intent yapılacak aksiyonu (görüntüle, gönder) ve üzerinde çalışılacak verinin URI'sini taşıyabilir. Örneğin il ve ilçe seçildikten sonra bir sonraki sayfada o bölgedeki eczanelerin listelenmesi için seçimler intent ile aktarılır.
  - Explicit intent: gidilecek activity doğrudan belirtilir.
  - Implicit intent: yapılmak istenen iş beyan edilir, sistem bunu yapabilecek uygulamaları listeler (URL için tarayıcılar, e-posta için e-posta istemcileri).

- **AndroidManifest.xml.** Uygulamanın ayarları, bileşen tanımları ve izinleri buradadır; manifest yoksa teknik olarak uygulama da yoktur. En dışta `manifest`, içinde `application` ve onun içinde `activity` etiketleri bulunur. `uses-feature` ile donanım gereksinimi (örneğin kamera) belirtilir; donanımı yetersiz telefonlar uygulamayı markette görmeyebilir. `uses-sdk` ile en düşük ve hedeflenen API seviyesi verilir. `intent-filter` ile activity'nin hangi işleri yapabildiği beyan edilir (ekrandan, 02:25:00):

  ```xml
  <manifest ... >
      <application ... >
          <activity android:name="com.example.project.ComposeEmailActivity">
              <intent-filter>
                  <action android:name="android.intent.action.SEND" />
                  <data android:type="*/*" />
                  <category android:name="android.intent.category.DEFAULT" />
              </intent-filter>
          </activity>
      </application>
  </manifest>
  ```

- **XML ve JSON.** XML, iki bilgisayarın belirlenen kurallara göre veri alışverişi yapmasını sağlayan bir biçimdir (örneğin bir API'den trafik verisi almak). Daha sonra gelen JSON daha az yer kaplar, sözdizimi daha basittir ve dizi biçimindeki veriyi taşımayı kolaylaştırır; ama bu, JSON'un XML'den kesin üstün olduğu anlamına gelmez. Android'de manifest ve layout'ların XML ile yazılması, yapıyı kurallar çerçevesinde ifade etmeyi kolaylaştırır.

- **Uygulama kaynakları.** Resimler, ham (raw) ses dosyaları, arayüz XML'leri, string tanımları ve animasyon dosyaları statik içeriktir. Proje ağacında kod `src/`, kaynaklar `res/` altındadır; farklı çözünürlükteki ikonlar `mipmap`, renkler `values/colors.xml` altında tutulur; `gen/` klasörü R.java'yı içerir. strings.xml'deki bir tanım C'deki `#define` gibi çalışır: metin tek yerde değiştirilir, bütün uygulamaya yansır. XML'de bileşenler `@string/...` ve `@drawable/...` ile kaynaklara başvurur, örneğin `android:text="@string/submit"`, `android:src="@drawable/myimage"` (ekrandan, 02:35:00).

- **Device configuration changes.** Ekran yönü, klavye kullanılabilirliği, dil ya da çoklu pencere modu çalışma anında değişebilir (ekrandan, 02:35:00). Böyle bir değişiklikte activity kaybedilir; edit text'teki yazı ya da bir oyun skoru gibi bilgiler `onSaveInstanceState()` ile saklanmazsa kaybolur. Farklı yönler için farklı layout tanımlamak da görünümü iyileştirir.

- **İzinler.** Normal izinler manifestte tanımlanır ve kurulumda verilir. Android 6.0 (API 23) ve üstünde, uygulamanın targetSdkVersion değeri 23 ya da üstüyse dangerous izinler çalışma anında kullanıcıya sorulur (ekrandan, 02:40:00). Bir öğrencinin aktardığına göre kullanıcı izni birkaç kez reddedince "bir daha sorma" seçeneği çıkar; bu seçilirse uygulama izni bir daha isteyemez ve kullanıcıyı sistem ayarlarına yönlendirmesi gerekir.
  - Ders sonrası not: Hoca normal izinlerin "derleme sırasında" alındığını söyledi; doğrusu bu izinler uygulama kurulurken verilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
