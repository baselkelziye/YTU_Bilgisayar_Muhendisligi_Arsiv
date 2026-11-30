# Ders 8 Çalışma Özeti

## Genel Konular

- Enum (numaralandırma) türleri
  - Enum, "enumeration" sözcüğünün kısaltmasıdır. Bir değişkenin yalnız sınırlı sayıda değer alması gerektiğinde kullanılır. Örnek: pizza boyları küçük, orta, büyük ve çok büyük olabilir; "T" diye bir boy olamaz (ekrandan, 00:15:00).
  - Bu boylar `1, 2, 3, 4` gibi tam sayılarla ya da `S, M, L, X` gibi karakterlerle kodlanabilir, ama bu hataya açık bir düzendir: bir değişkene `0` ya da küçük harfli `m` gibi yanlış bir değer kolayca atanabilir. Java büyük-küçük harfe duyarlı olduğu için `m` ile `M` farklıdır.
  - Basit (primitive) enum tanımı: `public enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE; }`. Kullanımı: `Size s = Size.MEDIUM;`. Geleneksel olarak enum değerleri tamamen büyük harfle yazılır.
  - `Size.Medium`, yalnız `MEDIUM` ya da `M` yazılamaz. Aslında `Size` adında bir sınıf tanımlanmış ve bu sınıfın yalnız dört statik örneği olabileceği zorunlu kılınmıştır.
- Enum sınıfları (nesne olarak enum)
  - Enum aslında bir sınıf tanımıdır; enum'un her üyesi o sınıfın bir örneğidir (nesnesidir). Tanımlananlar dışında başka üye olamaz (ekrandan, 00:20:00).
  - Enum'un da diğer sınıflar gibi üye alanları, metotları ve kurucuları olabilir.
  - İki kural vardır: kurucu `private` olmalıdır (derste görülen tek private kurucu durumu) ve örnek tanımları kodun ilk satırı olmalıdır.
  - Telekom tarifesi örneği: `NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40)`. Parantez içindeki değerler kota, hız ve ücret parametreli private kurucuya yapılan çağrılardır.
- Tarife, abonelik ve kişi örneği
  - Kişi ile tarife doğrudan ilişkilendirilmez; aradaki `Subscription` sınıfı tarifeyi ve başlangıç tarihini (`Date`) tutar.
  - `java.util.Date` adına rağmen tarih ile birlikte saat, dakika, saniye ve milisaniyeyi de tutar; varsayılan kurucuyla oluşturulduğunda oluşturulma anını gösterir.
  - Enum örneğine setter eklenip ücret değiştirildiğinde, o tarifeye abone olan herkes yeni ücreti görür; çünkü her tarifeden yalnız bir nesne vardır.
- İstisna yönetimi (exception handling)
  - İstisna, beklenmeyen bir olayın oluşmasıdır. Hata kaynakları: kullanıcının yanlış girdisi, programcının hatalı kodu (null pointer, index out of bounds, stack overflow), Java sanal makinesindeki hatalar ve kontrol edilemeyen dış etkenler (ağ trafiği, dosya erişim hakları).
  - Her sorunu çözmek zorunda değiliz; ama en azından kullanıcıyı bir şeylerin ters gittiğine ve olası nedenine dair bilgilendirip programı güvenli biçimde sonlandırmalıyız.
  - Hatalarla başa çıkma yolları: Boolean dönüş değerleri, GUI form bileşenlerinin hazır denetimleri ve istisna yönetimi.
- İstisna sınıf hiyerarşisi (ekrandan, 00:40:00)
  - Kökte `Throwable` vardır; alt sınıfları `Error` ve `Exception`'dır. `Exception`'ın alt sınıfları `IOException` ve `RuntimeException`'dır.
  - `Error` ve `RuntimeException` denetlenmeyen (unchecked), `IOException` denetlenen (checked) istisnadır.
  - Denetlenmeyen istisnayı yakalamak isteğe bağlıdır; denetlenen istisna oluşabileceği her yerde ele alınmak zorundadır.
  - `Error` ve `RuntimeException` `java.lang` paketindedir (import gerekmez); `IOException` `java.io` paketindedir.
  - `RuntimeException` çoğunlukla bizim hatalı kodumuzdan, `IOException` dosya ya da ağ işlemlerindeki sorunlardan kaynaklanır. Java komut satırını, dosyaları ve ağ paketlerini aynı biçimde girdi-çıktı kaynağı olarak görür.
- try-catch-finally
  - Hataya açık metotlar `try` bloğuna yazılır; `catch` bloğunun parametresi oluşabilecek istisnadır ve gövdesinde istisna ele alınır (ekrandan, 00:45:00).
  - Denetlenen bir istisna orada ele alınmak istenmezse metot imzasına `throws XxxException` eklenir; bu durumda metodu çağıran yer istisnayı ele almalıdır. "Eninde sonunda biri onu ele alacaktır."
  - Her `try` bloğu çalışma zamanında ek yük getirir; bu yüzden istisna üretebilecek ilgili deyimler tek bir büyük `try` bloğuna konur ve birden fazla `catch` bloğu yazılır.
  - `catch` bloğunda kullanıcı `e.printStackTrace()` ile bilgilendirilir ve hata kaydedilir (log).
  - `finally` bloğu istisna fırlatılsa da fırlatılmasa da çalışır; ayrılan sistem kaynakları burada serbest bırakılır ("temiz çıkış"). `try` ile `finally` bloklarının kapsamları farklıdır; `try` içinde tanımlanan geçici değişkenlere `finally` içinden erişilemez (ekrandan, 00:50:00).
- Kendi istisna sınıfını yazma
  - Denetlenen istisna için `IOException`'dan, denetlenmeyen istisna için `RuntimeException`'dan kalıtım yapılır.
  - `String` parametreli kurucu yazılır ve bu metin `super(...)` ile üst sınıf kurucusuna aktarılır. JDK 5 ve sonrasında varsayılan kurucu yazmak gerekmez.
  - İstisna `throw new ImpossibleInfo("...")` ile elle fırlatılır.
  - `@SuppressWarnings("serial")` bir annotation'dır; burada gereksiz "serial" uyarısını kapatmak için kullanılır (ekrandan, 01:05:00).
- JUnit ile birim testi (unit testing)
  - Şimdiye kadar main metodu olan bir sınıfta nesneler oluşturup çıktıları elle kontrol ettik; bu da birim testidir, ama değerlendirme otomatik değildir.
  - JUnit 3: test sınıfları `junit.framework.TestCase`'ten kalıtılır; sınıf ve metot adları `test` ile başlar; nesneler `setUp()` içinde oluşturulur; `setUp()` her test metodundan önce yeniden çalışır (ekrandan, 01:35:00).
  - `Assert` sınıfının statik metotları: `assertEquals(beklenen, sonuç)`, `assertNotEquals`, `assertTrue`, `assertFalse`, `assertNull`, `assertNotNull`.
  - Birden fazla test sınıfı `TestAll.suite()` metodu ile bir test takımında (suite) toplanabilir.
  - JUnit 4: `TestCase`'ten kalıtım ve `test` ön eki gerekmez; test metotları `@Test`, hazırlık metodu `@Before` ile işaretlenir. `@Test(expected=SomeException.class)` ile beklenen istisna testleri durdurmadan sınanabilir (ekrandan, 01:45:00).
- Film kiralama örneği (Martin Fowler, Refactoring kitabından)
  - `Customer` 1 — * `Rental` * — 1 `Movie` ilişkisi; `Customer.statement()` kira makbuzunu (string) üretir (ekrandan, 02:00:00).
  - Film türleri `Movie` sınıfında `public static final int` sabitleriyle tutulur: `REGULAR = 0`, `NEW_RELEASE = 1`, `CHILDRENS = 2` (ekrandan, 02:15:00).
  - `TestCustomer` ve `TestMovie` test sınıfları, `TestAll` ile birlikte çalıştırılır. Yeşil çubuk bütün testlerin geçtiğini, kırmızı çubuk hata olduğunu gösterir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Enum kurucusu private olmalı ve örnek tanımları ilk satırda olmalı
  - Böylece ilk satırda tanımlananlar dışında yeni bir değer oluşturulamaz.
- Kontrol edilemeyen her şeyi öngöremeyiz ama farkında olmalıyız
  - Asgari görev: kullanıcıya neyin ters gittiğini ve olası nedenini söylemek, sonra programı güvenli biçimde bitirmek.
- Doğrulama kodunu kurucuda da kullanın
  - Bir setter'a bütünlük (integrity) denetimi eklendiğinde kurucuya da bakılmalıdır; kurucu bu denetimi aşmanın bir yolu olmamalıdır. Kurucu içinden setter çağrılır ve kurucuya da `throws` eklenir.
- `finally` her zaman çalışır
  - Kaynak serbest bırakma (örneğin `Scanner`'ı kapatma) `finally` içine yazılmalıdır; aksi hâlde istisna oluşunca bu satır hiç çalışmaz.
- `catch` içinde en azından `printStackTrace()` ya da `toString()` kullanılmalı
  - Hoca hata ayrıntısının kullanıcıya gösterilmesini istiyor; iki yöntemden birinin mutlaka kullanılmasını önerdi.
- JUnit 4'te de test metotlarını `test` ile başlatmak iyi bir alışkanlıktır
  - Önceki sürümle geriye dönük uyumu korur.
- `switch-case` görüyorsanız kalıtım ve çok biçimlilik kullanmanız gerekir
  - Film türünü `int` sabitleriyle tutmak "primitive obsession" kod kokusudur; enum ya da soyut `Movie` sınıfı ve somut alt sınıfları daha iyi bir tasarımdır.

## Kısa Tekrar Notları

- `enum` = sınırlı sayıda değeri olan özel sınıf; her değer bir nesnedir.
- Enum kurucusu `private`, değer tanımları ilk satırda; değerler BÜYÜK_HARF.
- Enum'a alan, getter, (istenirse) setter ve `toString` eklenebilir; değer değişirse onu kullanan herkes etkilenir.
- `Throwable` → `Error` (unchecked), `Exception` → `IOException` (checked), `RuntimeException` (unchecked).
- Checked istisna: ya `try-catch` ile yakala ya da `throws` ile bildir.
- Tek büyük `try`, birden çok `catch`, en sonda `finally`.
- Kendi istisnan: `extends IOException` (checked) ya da `extends RuntimeException` (unchecked), `String` parametreli kurucu ve `super(mesaj)`.
- `throw new X("mesaj")` istisna fırlatır; `throws X` imzada bildirir.
- JUnit 3: `extends TestCase`, `setUp()`, `testXxx()`; JUnit 4: `@Before`, `@Test`, `@Test(expected=...)`.
- `setUp()` her test metodundan önce çalışır.
- `assertEquals` iki string arasındaki ilk farkı köşeli parantezle gösterir.

## Detaylı Açıklamalar

- Enum ve tarife örneği
  - `Tariff` enum'unda her örnek, kota (GB), hız (Mbps) ve ücret değerlerini private kurucuya verir (ekrandan, 00:20:00). Derste slayttaki koda bir de ücret setter'ı eklendi ve test kodunda bir tarifenin ücreti önce 35'e, sonra `Tariff.NET4.setFee(40)` ile 40'a çıkarıldı. Aynı `NET4` tarifesine abone olan iki kişinin ikisi de yeni ücreti gördü; `NETFREE`'ye abone olan kişi ise kota 0, hız 4, ücret 60 değerleriyle göründü (ekrandan, 00:30:00).
  - Konsol çıktısı (ekrandan, 00:30:00; kişi adları genel adlarla değiştirildi):

    ```text
    Kişi A, Tariff: Quota: 4, speed: 8, fee: 35, begin: Wed Apr 19 14:27:13 TRT 2023
    Kişi A, Tariff: Quota: 4, speed: 8, fee: 40, begin: Wed Apr 19 14:27:13 TRT 2023
    Kişi B, Tariff: Quota: 4, speed: 8, fee: 40, begin: Wed Apr 19 14:27:13 TRT 2023
    Kişi C, Tariff: Quota: 0, speed: 4, fee: 60, begin: Wed Apr 19 14:27:13 TRT 2023
    ```

  - Belirli bir müşteriye indirim yapmak istenirse en uygun yer `Subscription` sınıfıdır: oraya bir indirim oranı alanı eklenir ve ücret her zaman abonelik kaydı üzerinden hesaplanır. Hoca bunu alıştırma olarak bıraktı.
- try-catch-finally akışı: CAD dosyası örneği (ekrandan, 00:55:00)
  - `parseMyCADfile` metodunda grafik nesnesi oluşturulur, dosya açılır, şekiller okunur, çizilir ve dosya kapatılır. Dosya bozuk olabilir, eski bir sürüme ait olabilir ya da erişim hakkı olmayabilir; bu yüzden beş deyim tek bir `try` içine konmuştur.
  - `catch (IOException e)` içinde dosya adıyla birlikte bilgilendirici bir mesaj yazdırılır, `e.printStackTrace()` çağrılır ve `System.exit(1)` ile çıkılır. `finally` içinde kıt bir sistem kaynağı olan grafik nesnesi `graphics.releaseSources()` ile serbest bırakılır.
  - Hata olursa akış `catch` → `finally` → program sonu; hata olmazsa `try` sonu → `finally` → kodun devamı biçimindedir.
- `ImpossibleInfo` örneği
  - `ImpossibleInfo extends IOException` denetlenen bir istisnadır (ekrandan, 01:05:00). `Person.setAge` yaş negatifse ya da 150'den büyükse istisna fırlatır; `setName` ise ad 5 karakterden kısaysa "Name is too short" mesajıyla istisna fırlatır. İki metot da istisnayı kendisi ele almaz, `throws ImpossibleInfo` ile bildirir; kurucu `setName`'i çağırdığı için kurucu da `throws` bildirir.
  - `main` içinde ad ve yaş okuma, nesne oluşturma ve yazdırma tek bir `try` içindedir; `catch (ImpossibleInfo e)` içinde `e.printStackTrace()` çağrılır, `finally` içinde `"scanner closing"` yazdırılıp `in.close()` çalıştırılır (ekrandan, 01:15:00). Kısa bir ad girildiğinde istisna mesajı, yığın izi (`setName` → kurucu → `main`) ve "scanner closing" satırı görülür (ekrandan, 01:50:00).
- Film kiralama örneği ve testleri
  - `Rental` sınıfı filmi ve kiralama gün sayısını tutar; `getCharge()` ve `getBonus()` hesaplamayı gün sayısını vererek `Movie` sınıfına devreder (ekrandan, 02:20:00). Film türünü film, gün sayısını kira kaydı bilir.
  - Ücret kuralları (anlatımdan): normal filmde ilk 2 gün için 2 TL, sonraki her gün için 1,5 TL; yeni filmde günlük 3 TL; çocuk filminde 1,5 TL. Bonus: yeni film birden fazla gün kiralanırsa 2 puan, aksi hâlde 1 puan. <!-- BELİRSİZ: getCharge metodunun gövdesi karelerde görünmüyor; çocuk filmi kuralı anlatımda karışık söylendi, test çıktısındaki 1,5 TL değerinden alındı. -->
  - `TestCustomer` sınıfında `setUp()` müşteriyi ve dört filmi oluşturur ama ilişki kurmaz, çünkü her test farklı kira ilişkileri kurar (ekrandan, 02:05:00). Testler: `testGetName`, `testStatementWhenEmpty` (borç 0.0, puan 0), uzun ve kısa süreli kira testleri, `testNewReleaseRentalBonus` (ekrandan, 02:25:00).
  - `TestMovie` tek test metodunda dört assert kullanır: iki yeni filmin fiyat kodu eşit, çocuk filmi ile normal filmin fiyat kodu farklı olmalıdır (ekrandan, 02:30:00). JUnit bunu tek test olarak sayar.
  - Hoca normal film ücretini bilerek 2 yerine 3 yaptı: kırmızı çubuk çıktı ve `assertEquals` beklenen ile elde edilen makbuzun ayrıştığı yeri köşeli parantezle gösterdi (beklenen toplam 6.5, elde edilen 7.5). Hata düzeltilince yeşil çubuk geri geldi.
- Elle test etmenin sakıncaları (ekrandan, 02:35:00)
  - Test kodu uzun tek bir fonksiyon olur, neyin test edildiği unutulur, uzun çıktıda "Problem" metni elle aranır ve beklenen ile elde edilen arasındaki fark elle bulunur. Otomatik test aracı kodu modüler yapar, yeşil çubukla sonuç verir ve farkları vurgular.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
