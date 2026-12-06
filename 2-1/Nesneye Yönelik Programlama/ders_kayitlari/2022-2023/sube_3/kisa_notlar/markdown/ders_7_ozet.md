# Ders 7 Çalışma Özeti

## Genel Konular

- Hata kaynakları ve exception kavramı
  - Slayttaki hata kaynakları: JVM'deki hatalar (bugs in JVM), kullanıcının yanlış girdisi, bizim yazdığımız hatalı kod ve programcının kontrol edemediği durumlar ("Acts of God": internet trafiğinin her yönü, dosya erişim hakları vb.). Slayt bunları kontrol edemesek de farkında olmamız ve ele almamız gerektiğini söyler (ekrandan, 00:15:00).
  - Örnekler: tamsayı beklenirken metin girilmesi, ilklendirilmemiş dizi, dizinin boyutundan fazla eleman koymaya çalışmak, yığın taşması, sıfıra bölme, internet bağlantısı ya da ağ kısıtları.
  - C'de 10 elemanlı dizinin 11. elemanına yazmak yetkisiz bellek erişimi yüzünden programı sonlandırabilir. Java'da bu durum bir exception olarak yakalanıp programın akışı yönlendirilebilir (örneğin dizi büyütülüp eleman eklenebilir).
  - Hata olabilecek bir yer, hatanın mutlaka oluşacağı anlamına gelmez; ama oluşursa diye hata rutinleri yazılmalıdır. Exception handling, `true/false` döndürmek ya da ekrana mesaj basmak gibi elle yapılan kontrollerin daha düzenli halidir.
- Java'da exception sınıf hiyerarşisi (ekrandan, 00:45:00)
  - Kökte `Throwable` vardır. Ondan `Error` ve `Exception` türer. `Exception`'dan da `IOException` ve `RuntimeException` türer.
  - Diyagramdaki notlar: `Error` unchecked, `RuntimeException` unchecked, `IOException` checked.
  - `java.lang.Error`: makul bir uygulamanın yakalamaya çalışmaması gereken ciddi sorunlar; JVM iç hataları, `java.lang.UnsupportedClassVersionError` (kod farklı Eclipse/IDE ya da Java sürümleri arasında taşındığında çıkabilir) (ekrandan, 00:20:00).
  - `java.lang.RuntimeException`: çoğunlukla bizim hatalı kodumuzdan kaynaklanır; `NullPointerException` (ilklendirilmemiş nesneyi kullanmak), `IndexOutOfBoundsException` (dizide olmayan bir elemana erişmek) (ekrandan, 00:20:00).
  - `IOException` (`java.io` paketinde): dosyadan okuma/yazma, internetten gelen verinin biçimi ya da hiç gelmemesi gibi giriş-çıkış durumlarında oluşur.
- `try`-`catch` blokları (ekrandan, 00:25:00)
  - Hata çıkarma ihtimali olan kod (tek satır olmak zorunda değil, bir blok olabilir) `try` içine yazılır. Hata çıkmazsa blok hiç yokmuş gibi çalışır.
  - Hata çıkarsa ilgili `catch` bloğuna geçilir, sonra program kaldığı yerden devam eder. `try`-`catch` yoksa program o noktada sonlanır.
  - Birden fazla `catch` bloğu yazılabilir; her exception türü için ayrı davranış tanımlanır.
- `catch` içinde ne yapılır? (ekrandan, 00:35:00)
  - Slayt: hatayı `e.printStackTrace()` ile bildirmek ve hatayı loglamak.
  - Hoca, yığın izinin (stack trace) son kullanıcıya gösterilmesini önermedi: bu bilgi geliştirici içindir. Kullanıcıya anlayacağı dilde, işlemin ne olduğunu söyleyen bir mesaj verilmelidir.
- `finally` bloğu ve "clean exit" (ekrandan, 00:35:00)
  - Ciddi bir hatada kaynaklar `finally` bloğunda serbest bırakılıp temiz çıkış yapılabilir.
  - `finally` bloğu exception fırlatılsa da fırlatılmasa da çalışır.
  - `try` bloğu ile `finally` bloğunun kapsamları farklıdır; `try` içinde tanımlanan geçici değişkenlere `finally`'den erişilemez.
  - Tipik kullanım: dosyayı açmak, okumak, işlemek; sonunda dosyayı ya da `Scanner`'ı kapatmak.
- `throws` ve `throw`
  - Bir metot checked exception üretebiliyorsa prototipinden sonra `throws` anahtar sözcüğü ve exception türü yazılır.
  - "Throwing an exception: If something terrible may happen during your code, you can throw an exception" (ekrandan, 00:40:00). Programın kendi mantığına göre hatalı bir durum (örneğin 18 yaşından küçük birinin listede olması) `throw new ...` ile bildirilir.
- Kendi exception sınıfını yazmak
  - Checked bir exception isteniyorsa `IOException`'dan, unchecked isteniyorsa `RuntimeException`'dan kalıtımla türetilir.
  - Bu, bir metodun `throws IOException` demesinden farklıdır: burada yeni bir exception türü tanımlanır.
- `nyp09` paketi: `ImpossibleInfo`, `Person`, `TestExceptions` (ekrandan, 00:50:00, 00:55:00, 01:05:00, 01:10:00)
  - `ImpossibleInfo extends IOException`; kurucusu aldığı mesajı `super(errorMessage)` ile üst sınıfa verir; sınıfın üstünde `@SuppressWarnings("serial")` vardır.
  - `Person` kurucusu adı doğrudan atamak yerine `setName(name)` çağırır ve `throws ImpossibleInfo` der.
  - `setName`: ad 5 karakterden kısaysa `throw new ImpossibleInfo("İsim çok kısa: " + isim)`.
  - `setAge`: `age < 0 || age > 150` ise `throw new ImpossibleInfo("Impossible age: " + age)`.
  - `TestExceptions.main`: `Scanner` ile ad ve yaş okunur, `Person` oluşturulur ve yazdırılır; `catch (ImpossibleInfo e)` ve `finally { in.close(); }` vardır.
- `toString` metodu
  - `Person`'da `toString()` ad ve yaşı döndürür. Silindiğinde `System.out.println(insan)` çıktısı `nyp09.Person@2f4d3709` gibi sınıf adı ve bir kimlik değeri olur (ekrandan, 01:10:00).
  - Her sınıf `Object`'ten türediği için `toString()` aslında `Object`'teki metodu override eder.
- JUnit ile birim testi (unit testing)
  - Bir sınıfın her metodunun (birimin) istenen işi yapıp yapmadığını kontrol eden test senaryoları (test case) yazılır.
  - JUnit 3: test sınıfı `TestCase`'den türetilir, sınıf adı `Test` ile başlar, test metotlarının adı `test` ile başlar; `setUp()` hazırlık metodudur; `Assert` sınıfındaki metotlarla (eşit mi, doğru mu, farklı mı, boş mu) karşılaştırma yapılır; birden çok test sınıfı `TestAll` içinde `suite()` metoduyla birlikte çalıştırılır.
  - JUnit 4.x: v3 ile geriye uyumluluğu korur ve annotation desteği ekler. Test sınıflarının `TestCase`'den türemesi ve metot adlarının `test` ile başlaması gerekmez; `@Test` yeterlidir (ekrandan, 01:25:00). `@Before` hazırlık için kullanılır; exception desteği de 4'te gelmiştir.
- Fowler'ın video kiralama örneği (`unitTestingByFowler` paketi) (ekrandan, 01:30:00, 01:35:00)
  - Sınıflar: `Customer`, `Movie`, `Rental`; test sınıfları `TestCustomer` ve `TestAll`.
  - `TestCustomer extends TestCase`; `setUp()` içinde bir müşteri ve dört film (`Movie.REGULAR`, `Movie.CHILDRENS`, `Movie.NEW_RELEASE` türlerinde) oluşturulur.
  - `testGetName`: `getName()` sonucu beklenen adla `assertEquals` ile karşılaştırılır. `testStatementWhenEmpty` ve diğer testler `statement()` metodunun döndürdüğü metni beklenen metinle karşılaştırır.
  - Testlerden biri yanlışsa JUnit arayüzünde kırmızı şerit çıkar ve başarısız olan `assert` gösterilir; hepsi geçerse şerit yeşil olur.
- Manuel testin dezavantajları (ekrandan, 01:40:00)
  - Test kodu incelemesi zor, uzun bir fonksiyon olur; neyi test ettiğimizi unutabiliriz.
  - Uzun ve ayrıntılı bir çıktı metninde "Problem" gibi bir ifadeyi elle aramak gerekebilir.
  - Ekrana yazdırarak ya da debug ile yapılan testler insan hatasına açıktır, tekrarlanması zordur, hangi testin yapıldığı kayıt altında değildir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Son kullanıcıya teknik hata mesajı gösterilmemeli
  - Bankacılık uygulamasında "NullPointerException" ya da "session timeout" görmek kullanıcıya hiçbir şey söylemez. Kullanıcı işleminin gerçekleşip gerçekleşmediğini merak eder.
  - Doğrusu: "İşleminiz gerçekleştirilememiştir, hesabınızdan para aktarımı yapılmamıştır, bir süre sonra tekrar deneyiniz" gibi bilgilendirici bir mesaj. Yığın izi geliştirici içindir; hangi sınıfın hangi satırında hata çıktığını gösterir.
- Loglama
  - Hatalar (ve aslında programın bütün akışı) loglanmalıdır. Loglar geliştiricinin hatayı bulup güncelleme çıkarmasını sağlar; güvenlik, büyük veri ve yapay zeka için de önemlidir.
- Veri doğrulama kendi exception'larımızla yapılmalı
  - Yaş alanında negatif ya da 150'den büyük değer gibi imkansız veriler gerçek veri setlerinde görülebilir (yanlış doğum yılı seçilmesi gibi). Bunu kontrol etmek programcının görevidir; böyle bir hazır exception yoktur, kendimiz yazarız.
- Constructor içinde setter çağırmak
  - `this.name = name` yerine `setName(name)` çağrılırsa kurallar tek yerde kontrol edilir; setter exception fırlatırsa nesne oluşturulmaz.
- Unit test, test edilen değeri insanın önceden hesaplamasına dayanır
  - Beklenen sonuç (`assertEquals`'ın ilk argümanı) programcı tarafından hesaplanıp yazılır; metodun ürettiği sonuçla karşılaştırılır.

## Kısa Tekrar Notları

- `Throwable` → `Error` (unchecked), `Exception` → `IOException` (checked), `RuntimeException` (unchecked).
- `Error`: uygulamanın yakalamaya çalışmaması gereken ciddi sorunlar. `RuntimeException`: çoğunlukla kendi hatalı kodumuz.
- `try`: hata çıkarabilecek blok; `catch`: hata türüne göre davranış; birden fazla `catch` olabilir.
- `finally`: her durumda çalışır; kaynak serbest bırakma ve temiz çıkış için kullanılır; `try` içindeki yerel değişkenleri göremez.
- `throws`: metot imzasında üretebileceği checked exception'ı bildirir. `throw new X(...)`: exception fırlatır.
- Kendi checked exception'ı: `class X extends IOException { X(String m) { super(m); } }`.
- `e.printStackTrace()` geliştirici içindir; kullanıcıya anlaşılır mesaj verilir.
- `toString()` yoksa nesne `paket.Sınıf@kimlik` biçiminde yazdırılır.
- JUnit 3: `extends TestCase`, `setUp()`, `testXxx()`, `assertEquals(beklenen, gerçek)`, `TestAll.suite()`.
- JUnit 4: `@Before`, `@Test`; kalıtım ve `test` ön eki gerekmez.
- Kırmızı şerit: en az bir test başarısız; yeşil şerit: hepsi başarılı.

## Detaylı Açıklamalar

- Exception neden gerekli?
  - Programın akışı JVM'den, kullanıcıdan, hatalı koddan ya da ağ ve dosya erişimi gibi dış etkenlerden bozulabilir. C'de bu tür durumlar `if`-`else` kontrolleri ve ekrana yazılan mesajlarla ele alınırken Java'da exception mekanizması bunu daha düzenli hale getirir. Bir hata durumunda programı sonlandırmak bir seçenektir; ama exception yakalanarak alternatif bir strateji (değişkene varsayılan değer atamak, diziyi büyütmek, kullanıcıyı bilgilendirmek) de uygulanabilir.
- Checked ve unchecked ayrımı (derste öğrenci sorusu üzerine açıklandı)
  - `Error` üretildiğinde programcının yapabileceği bir şey yoktur, bu yüzden unchecked'tır. `RuntimeException`'lar programcının hatasından doğar; önceden bir kontrol mekanizması kurmak zordur, bu yüzden unchecked sayılır. `IOException`'lar ise girdi-çıktı kaynaklıdır ve oluşma olasılıkları yüksektir; programcı bunları zaten kontrol eder (örneğin yaş yerine harf girilmesi), bu yüzden checked'tır.
  - > **Ek bilgi (derste anlatılmadı):** Java'da `RuntimeException` ve alt sınıfları dışındaki bütün `Exception` alt sınıfları checked'tır (yalnız `IOException` değil). Derleyici, checked exception üretebilen bir çağrının ya `try`-`catch` ile yakalanmasını ya da metot imzasında `throws` ile bildirilmesini zorunlu tutar.
- `try`-`catch`-`finally` akışı
  - Kod şablonu (ekrandan, 00:25:00):

    ```java
    try {
        /* error-prone methods */;
    }
    catch( AnException e ) {
        /* Dealing with error */
    }
    ```

  - `try` başarılı olursa `catch` atlanır. Hata olursa uygun `catch` çalışır. Her iki durumda da sonra `finally` çalışır. Dosya örneğinde dosya bulunamazsa `FileNotFoundException`, verilerle çalışırken `NullPointerException` yakalanabilir; sonunda dosya `finally` içinde kapatılır.
- `ImpossibleInfo` ve `Person` kodu (ekrandan, 00:50:00, 00:55:00, 01:05:00)

  ```java
  package nyp09;
  import java.io.IOException;
  /* @home: Check the needed additions
   * if we had extended this exception
   * from java.lang.RuntimeException
   */
  @SuppressWarnings("serial")
  public class ImpossibleInfo extends IOException {
      public ImpossibleInfo( String errorMessage ) {
          super( errorMessage );
      }
  }
  ```

  <!-- BELİRSİZ: ImpossibleInfo kurucusunun satırı karede ipucu kutusuyla kısmen örtülü; super(errorMessage) çağrısı hocanın anlatımından tamamlandı. -->

  ```java
  package nyp09;

  public class Person {
      private String name;
      private int age;

      public Person( String name ) throws ImpossibleInfo {
          setName(name);
          //this.name = name;
      }
      public String getName( ) { return name; }
      public int getAge( ) { return age; }
      public String toString() {
          return getName() + " " + getAge( );
      }
      public void setName( String isim ) throws ImpossibleInfo {
          if( isim.length() < 5 )
              throw new ImpossibleInfo("İsim çok kısa: " + isim );
          this.name = isim;
      }
      public void setAge( int age ) throws ImpossibleInfo {
          if( age < 0 || age > 150 )
              throw new ImpossibleInfo( "Impossible age: " + age );
          this.age = age;
      }
  }
  ```

  - `throw` çalıştığında metodun geri kalanı (atama satırı) çalışmaz; bu yüzden `else` yazmaya gerek yoktur.
- `TestExceptions` çalıştırmaları (ekrandan, 01:00:00, 01:05:00, 01:10:00)
  - Kısa bir ad girildiğinde `Person` kurucusu exception fırlatır; `catch` bloğu `e.printStackTrace()` ile mesajı ve hangi sınıfın hangi satırından gelindiğini yazar, ya da `System.out.println(e.toString())` ile yalnız `paket.Sınıf: mesaj` biçimindeki satırı yazar.
  - Geçerli ad ve 150'den büyük yaş girildiğinde `setAge` exception fırlatır. Geçerli değerlerde `toString()` sayesinde ad ve yaş yazdırılır.
  - Kodlar tek dosyada birleştirilip `java` ile çalıştırıldı (ajan tarafından): `abc` girdisi `ImpossibleInfo: İsim çok kısa: abc`, `156` yaşı `ImpossibleInfo: Impossible age: 156`, geçerli girdiler `<ad> 123` çıktısını verdi. Pakette çalıştırıldığında sınıf adının önünde `nyp09.` yer alır.
- JUnit örneği
  - `TestCustomer` sınıfında müşteri ve film nesneleri `setUp()` içinde hazırlanır, her test metodu bir metodun sonucunu programcının önceden hesapladığı beklenen değerle karşılaştırır. `TestAll` sınıfında `public static Test suite()` metodu bir `TestSuite` oluşturup test sınıflarını ekler ve döndürür. Hoca testlerden birindeki beklenen değeri bilerek değiştirmişti; ilk çalıştırmada bir test kırmızı oldu, düzeltilince bütün testler yeşil geçti.
  - Unit testlerde karşılaştırılan çıktı yalnız metin değil; tamsayı, dizi, koleksiyon ya da başka bir nesne olabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
