# Ders 2 Çalışma Özeti

## Genel Konular

- Java'nın çalışma modeli (önceki dersin tekrarı)
  - Kaynak kod derleyiciye (`javac`) verilir; derleyici `.class` uzantılı derlenmiş kod (bayt kodu) üretir.
  - Java Sanal Makinesi (JVM, `java`) bir yorumlayıcıdır: derlenmiş kodu alır, işlemcinin çalıştırabileceği biçime çevirir ve çalıştırır. Yorumlanan dillerde derleyici ve yorumlayıcı ayrı programlardır.
  - Derste Java'nın standart sürümü (Standard Edition JDK) yeterlidir. Kod yazmak için Eclipse önerilir; NetBeans, IntelliJ gibi editörler de kullanılabilir. UML şemaları için açık kaynak Violet UML aracı anıldı.
- Nesne ve kapsülleme (ekrandan, 00:15:00)
  - Nesne, programın temel öğesidir ve bir gerçek dünya varlığını temsil eder. İçinde öznitelikler (veri) ve görevler (metotlar) bulunur.
  - Araba örneği: kapı sayısı, depodaki yakıt miktarı, plaka, renk, model, üretim yılı veri; hızlanma, yavaşlama, çalıştırma, durdurma, satma metottur.
  - Kapsülleme (encapsulation): nesnenin verisi ile metotları birbirinden ayrılamaz; veriye metotlar üzerinden erişilir.
- Sınıf (ekrandan, 00:20:00)
  - Sınıf, nesneleri tanımlayan bir kalıptır (şablon). Program sınıflar olarak yazılır, asıl işi nesneler yapar. Benzetmeler: arabanın kâğıt üzerindeki taslağı sınıf, üretilen araba nesnedir; sınıf kurabiye kalıbı, nesneler kurabiyedir.
  - Java'da `class` anahtar sözcüğü küçük harfle yazılır, ardından sınıf adı gelir; bütün alanlar ve metotlar süslü parantezlerin içine yazılır.
  - Java'nın hazır kütüphanelerinde birçok sınıf vardır; programcı kendi sınıfını yazabilir ya da hazır sınıfları kullanıp genişletebilir.
- İlkel ve ilkel olmayan öznitelikler (ekrandan, 00:25:00)
  - İlkel (primitive): tek bir bilgi birimi; tam sayı, gerçel sayı, mantıksal değer (`int`, `float`, `double`, `boolean`).
  - İlkel olmayan: başka sınıflardan nesneler. Bir sınıf da bir özniteliğin türü olabilir.
- Terminoloji
  - Veri = üye alan (member field) = alan = öznitelik. Bir nesnenin bütün özniteliklerinin o andaki değerleri o nesnenin durumudur (state).
  - Görev = eylem = fonksiyon = metot = üye metot (member method). Üyeler = üye alanlar + üye metotlar.
  - Sınıf = tür (type). `C` sınıfından yaratılan nesneye "`C`'nin örneği (instance)" denir.
- UML gösterimi ve şema türleri (ekrandan, 00:30:00)
  - Sınıf şemasında sınıf, içine adı yazılmış dikdörtgendir. Nesne de dikdörtgenle gösterilir ama içine `nesneAdı : SınıfAdı` yazılır (ör. `kitt : Car`).
  - UML sınıf şemaları sınıfları ve aralarındaki ilişkileri gösterir. UML etkileşim şemaları iki türdür: sıralama (sequence) ve işbirliği (collaboration) şemaları; derste sıralama şemaları kullanılır.
- Her nesne ayrı bir bireydir
  - Aynı sınıftan yaratılan nesnelerin öznitelik türleri aynı, değerleri (durumları) farklıdır. Durumları aynı olsa bile bellekte ayrı yerlerde dururlar ve ayrı kimlikleri vardır.
  - Durumları farklı olduğu için aynı türden iki nesne aynı mesaja (aynı metot çağrısına) farklı yanıt verebilir; parametreler de sonucu değiştirebilir.
- Nesneye mesaj gönderme ve üye erişimi (ekrandan, 00:40:00)
  - Bir nesnenin metodunu çağırmak o nesneye mesaj göndermektir. Örnek: `client` nesnesi (türü `Person`) `kitt` nesnesinin (türü `Car`) `getPlate()` metodunu çağırır, plaka bir `String` olarak döner.
  - Üye alana iki amaçla erişilir: değerini değiştirmek (setting) ya da okumak (getting). Üye metoda bir iş yaptırmak için, gerekirse parametreyle erişilir. Nesnenin temel işlevine ait metotlar da olabilir.
- Paketler (ekrandan, 00:45:00)
  - Sınıflar ortak amaçlarına göre paketlerde toplanır. Farklı paketlerde aynı adlı sınıflar çakışmadan bulunabilir (`java.io.File`, `com.fileWizard.File`).
  - Dosya yolu paket hiyerarşisini yansıtmalıdır: `com.fileWizard.File` → `com\fileWizard\File.java`.
  - `import package1.ClassA;` tek sınıfı, `import package1.*;` paketteki bütün sınıfları alır; iç paket (`package2`) bu yıldızlı içe aktarmaya dahil değildir, ayrıca `import package1.package2.*;` yazılmalıdır.
- Görünürlük kuralları ve bilgi gizleme (ekrandan, 00:55:00 ve 01:00:00)
  - Bir nesne kendi bütün üyelerine ve aynı sınıftan nesnelerin bütün üyelerine erişebilir. Bazı üyeler farklı türden nesnelerden gizlenebilir.
  - Bilgi gizleme ilkesi: nesnenin iç işleyişine ait üyeler gizlenir; başka bir nesneyi kullanmak için onun iç ayrıntılarını bilmek gerekmez. Benzetmeler: televizyonu kumandanın açma, ses ve kanal tuşlarıyla kullanmak; arkadaşa borç verirken maaşı ya da kart şifresini söylememek.
  - Erişim belirleyiciler: `public` (kısıtlama yok, UML'de `+`), `private` (farklı türden nesneler erişemez, UML'de `-`). Ayrıca `protected` (`#`, kalıtımla ilgili) ve paket erişimi (`~`, Java'da varsayılan) var; bunlar sonra işlenecek.
  - UML sınıf şeması üç bölümdür: sınıf adı, üye alanlar (`- ad : Tür`), üye metotlar (`+ metot(param : Tür) : DönüşTürü`).
- Erişim metotları ve kod örneği
  - Üye alanlar `private`, gerekli erişim metotları `public` tanımlanır. Setter değeri değiştirir, getter okur; adlandırma `getMember`, `setMember` biçimindedir (ekrandan, 01:15:00).
- `static` ve `final` üyeler (ekrandan, 01:20:00 ve 01:25:00)
  - `static` üye alan: aynı sınıfın bütün nesneleri ortak bir alanı paylaşır; değer değişince bütün nesneler için değişir. Erişim `SınıfAdı.üyeAdı` ile yapılır. Örnek: her otomobilin 4 tekerleği vardır.
  - `static` üye metot: bütün nesneler için aynı davranış. Statik metot içinde yalnız statik üyeler kullanılabilir; çağrı `SınıfAdı.metot()` biçimindedir.
  - `final` üye alan: değeri bir kez atanır (genelde nesne yaratılırken) ve değişmez. Örnekler: öğrenci numarası, plaka, şasi numarası.
  - `final` üye metot: alt sınıflarca geçersiz kılınamaz (override); kalıtımda işlenecek.
  - Bir üye hem `final` hem `static` olabilir. `final` "yalnız bir kez", `static` "ortak kullanım" demektir. UML'de `aMember : Type {final,static}` biçiminde gösterilir.
- Kurucu ve sonlandırıcı metotlar (ekrandan, 01:35:00)
  - Kurucu (constructor), nesne yaratılırken açıkça çağrılır ve üye alanlara ilk değer atamak için kullanılır. Adı sınıf adıyla aynıdır, dönüş türü yazılmaz; `new SınıfAdı(...)` ile çağrılır ve yaratılan nesnenin referansı bir değişkene atanır.
  - Sınıfta kurucu yazılmazsa derleyici parametresiz bir varsayılan kurucu ekler. Aynı sınıfta farklı parametreli birden çok kurucu olabilir; aynı adlı, farklı parametreli metotlara aşırı yükleme (overloading) denir.
  - `finalize` metodu JVM tarafından örtük olarak çalıştırılır; parametre almaz, değer döndürmez. Java'da bellek yönetimi çoğunlukla programcıya kalmadığı için derste ayrıca işlenmeyecek.
- Nesne yaratmanın iki yolu (ekrandan, 01:40:00)
  - Üye alan olarak: `private Car kitt;` alanına bir metot içinde `kitt = new Car();` atanır; değişken bütün sınıfta kullanılabilir.
  - Geçici (yerel) değişken olarak: `Car kitt = new Car();` yalnız o metodun içinde geçerlidir.
  - Sıralama şemasında `new` mesajı nesnenin yaşam çizgisine gelen bir okla, dönüş kesikli okla gösterilir.
- `this` anahtar sözcüğü
  - Parametre ya da yerel değişken üye alanla aynı addaysa `this.ad` üye alanı belirtir (`this.plate = plate;`). Aynı adlı yerel değişken yoksa `this` yazmak gerekmez.
- `main` metodu ve tam örnek (ekrandan, 01:55:00)
  - `main`, programın denetim akışını içerir: `public static void main(String[] args)`. `public`tir, çünkü dışarıdan erişilir; `static`tir, çünkü nesne yaratılmadan çağrılabilmelidir; değer döndürmez.
  - `Car` sınıfı: `private String plate`, `Car(String plateNr)` kurucusu, `getPlate`, `setPlate`, `introduceSelf` ve `main`. `main` içinde `new Car("34 RA 440")` ile nesne yaratılır ve `introduceSelf()` çağrılır; konsola `My plate: 34 RA 440` yazılır.
  - `System.out.println` konsola yazar; `+` iki `String`i birleştirir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Üye alanlar her zaman `private` tanımlanmalı
  - Alanlar `public` olursa başka nesneler değerlerini doğrudan değiştirebilir; sınıf ve nesne sayısı arttıkça program planlanandan farklı davranabilir.
  - Her üye alan için setter ve getter yazılması istendi; hoca bu kurala derste yazılan bütün kodlarda uyulmasını bekliyor.
- Bilgi gizleme ilkesi tam uygulanamaz ama uyuldukça iş kolaylaşır
  - Bir sınıfın kodundaki değişiklik ona bağlı başka sınıfları da etkiler; ilkeye ne kadar uyulursa değişiklikten etkilenen sınıf sayısı o kadar azalır.
- `static` ile `final` karıştırılmamalı
  - `static` ortak kullanım, `final` yalnız bir kez atanma demektir; bir üye ikisi birden olabilir.
- `main` metodunun imzası ezberlenmeli
  - `public static void main(String[] args)` çok sık kullanılacağı için doğru yazılmalı.
- Önce sınıf şeması, sonra kod
  - Slayttaki öneri: önce sınıf şemasını çiz, sonra şemayı koda eşle (ekrandan, 01:55:00).

## Kısa Tekrar Notları

- Kaynak kod → `javac` → `.class` (bayt kodu) → JVM (`java`) → çalıştırma.
- Nesne = veri + metotlar; kapsülleme bunların ayrılamamasıdır.
- Sınıf = kalıp = tür; nesne = örnek (instance).
- Durum = bir nesnenin bütün üye alanlarının o andaki değerleri.
- İlkel alanlar: `int`, `double`, `boolean`...; ilkel olmayan alanlar: başka sınıfların nesneleri.
- UML: `+` public, `-` private, `#` protected, `~` paket.
- Paket içe aktarma: `import p1.*;` iç paketi kapsamaz, `import p1.p2.*;` gerekir.
- Mesaj göndermek = başka bir nesnenin metodunu çağırmak.
- Alan `private`, erişim metotları `public`; adlar `getX`, `setX`.
- `static`: bütün nesnelerce paylaşılır, `SınıfAdı.üye` ile erişilir. `final`: bir kez atanır; `final` metot override edilemez.
- Kurucu: sınıfla aynı ad, dönüş türü yok, `new` ile çağrılır; yazılmazsa parametresiz varsayılan kurucu eklenir.
- Aşırı yükleme: aynı ad, farklı parametre listesi.
- `this.alan`: aynı adlı yerel değişkenle üye alanı ayırır.
- `main`: `public static void main(String[] args)`.

## Detaylı Açıklamalar

- Nesne ve sınıf ilişkisi
  - Nesneye yönelik tasarımda önce problemdeki gerçek dünya varlıkları belirlenir. Her varlık için iki soru sorulur: hakkında hangi bilgiler tutulacak (üye alanlar) ve hangi eylemleri yapabilir ya da üzerinde hangi eylemler yapılabilir (üye metotlar)? Bu bilgiler ve eylemler sınıfta tanımlanır. Sınıf bir kalıptır; program çalışırken bu kalıptan istenen sayıda nesne yaratılır. Her nesnenin kendine ait bir durumu vardır ve bellekte ayrı bir yerde durur. Bu yüzden iki araba nesnesinin rengi, plakası gibi değerleri farklı olabilir ve aynı metot çağrısına farklı yanıt verebilirler.
- Bilgi gizleme ve erişim belirleyiciler
  - Bir nesne dışarıya yalnız işe yarayan metotlarını gösterir; iç ayrıntılar `private` ile gizlenir. Televizyon kumandası örneğinde kullanıcı yalnız tuşları görür, cihazın içindeki işleyişi bilmesi gerekmez. Kodda da üye alanlar `private` yapılır; dışarıdan okumak ya da değiştirmek gerekiyorsa `public` getter/setter metotları yazılır. UML sınıf şemasında bu durum alanların önündeki `-`, metotların önündeki `+` işaretiyle gösterilir.
  - Slayttaki genel sınıf şeması (ekrandan, 01:00:00):

    ```text
    ClassName
    ------------------------------------------------
    - aPrivateField : TypeOfField
    ------------------------------------------------
    + aPublicVoidMethod( )
    + aPublicMethod( ) : ReturnType
    + aMethodWithOneParameter( param1 : Param1Type )
    + manyParameteredMethod( param1 : P1Type, param2 : P2Type )
    ```

- Paketler ve içe aktarma
  - Slayttaki örnekte `package1` içinde `ClassA`, `ClassB` ve iç paket `package2` vardır; `package2` içinde `ClassC` bulunur. Paketler klasördür; `import package1.*;` yalnız `package1` klasöründeki sınıfları alır, `package2` başka bir klasör olduğu için onun sınıfları gelmez. `ClassC`'yi kullanmak için `import package1.package2.*;` (ya da tek sınıf için tam adı) yazılmalıdır. Aynı adlı sınıflar ayrı paketlerde bulunabilir; kodda hangisinin kullanıldığı tam konumuyla belirtilir.
- `static` ve `final` ayrımı
  - `static` bir alan nesneye değil sınıfa aittir; bütün nesneler aynı değeri paylaşır ve biri değiştirince herkes için değişir. Erişim nesne üzerinden değil `SınıfAdı.alanAdı` ile yapılır. `final` bir alan ise her nesnede yalnız bir kez değer alır, sonra değişmez: plaka ya da şasi numarası gibi. Bir alan hem `static` hem `final` olabilir.
- Kurucu, `this` ve `main` içeren tam örnek (ekrandan, 01:55:00)

  ```text
  Car
  ------------------------------
  - plate : String
  ------------------------------
  + Car( plateNr : String )
  + getPlate( ) : String
  + setPlate( String )
  + introduceSelf( )
  + main( String[] )
  ```

  ```java
  package nyp01a;
  public class Car {
      private String plate;
      public Car( String plateNr ) {
          plate = plateNr;
      }
      public String getPlate() {
          return plate;
      }
      public void setPlate(String plate) {
          this.plate = plate;
      }
      public void introduceSelf( ) {
          System.out.println( "My plate: " + getPlate() );
      }
      public static void main( String[] args ) {
          Car aCar;
          aCar = new Car( "34 RA 440" );
          aCar.introduceSelf( );
      }
  }
  ```

  - Kurucu `plateNr` parametresini `plate` alanına atar; adlar farklı olduğu için `this` gerekmez. `setPlate` metodunda parametre ile alan aynı adda (`plate`) olduğu için `this.plate` yazılır. `main` önce `Car` türünde bir değişken tanımlar, sonra kurucuyu çağırarak nesneyi yaratır, referansı değişkene atar ve `introduceSelf()` metodunu çağırır. Çıktı:

    ```text
    My plate: 34 RA 440
    ```

  - Bu kod ajan tarafından OpenJDK 25 ile (`java` tek dosya başlatıcısıyla; sistemde ayrı `javac` yoktu) derlenip çalıştırıldı ve yukarıdaki çıktıyı verdi.
- Ders sonrası notlar
  - Hoca `finalize` metodunun, `final` anahtar sözcüğü kullanılan metot olduğunu ve kod bitince çalıştığını söyledi. Doğrusu: `finalize`, `final` anahtar sözcüğüyle ilgili değildir; slaytta da yazdığı gibi JVM bir nesneyi yok etmeden önce (çöp toplama sırasında) örtük olarak çağırır. Ayrıca büyük olasılıkla Java 9'dan beri kullanımdan kaldırılmış (deprecated) durumdadır.
  - Hoca `out`'un `System`'in bir alt sınıfı ve `println`'in statik bir metot olduğunu söyledi. Doğrusu: `out`, `System` sınıfının `PrintStream` türünde statik bir alanıdır; `println` bu nesnenin statik olmayan bir metodudur. Statik olan, `out` alanına `System.out` biçiminde sınıf adıyla erişilmesidir.
  - Hoca kurucuların `public` olması gerektiğini söyledi. Doğrusu: kurucular `private`, `protected` ya da paket erişimli de olabilir; derste kullanılan örneklerde `public` yazılır.
  - Hoca `this` için "global değişken" dedi. Doğrusu: `this.ad`, o anki nesnenin üye alanını (örnek alanını) belirtir; Java'da global değişken yoktur. Varsayılan kurucuyu ekleyen de JVM değil derleyicidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
