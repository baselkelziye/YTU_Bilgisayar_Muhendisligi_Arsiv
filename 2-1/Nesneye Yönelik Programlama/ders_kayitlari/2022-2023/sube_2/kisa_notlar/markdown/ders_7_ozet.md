# Ders 7 Çalışma Özeti

## Genel Konular

- Soyut sınıflar (abstract classes)
  - Soyut sınıf, kalıtımda temel sınıf olarak kullanılmak üzere tasarlanan ve alt sınıfları için bir şablon (template) görevi gören sınıftır. Şimdiye kadar yazılan sıradan sınıflara somut (concrete) sınıf denir (ekrandan, 00:15:00).
  - Soyut sınıftan nesne oluşturmak (instantiate etmek) yasaktır; ancak onun somut alt sınıflarından nesne oluşturulabilir.
  - Soyut sınıfın da üye alanları, normal üye metotları ve hatta kurucuları olabilir. Kurucular doğrudan çağrılamaz ama alt sınıfların kurucularından `super(...)` ile çağrılır.
  - Kalıtım hiyerarşisinde yukarı çıkıldıkça sınıflar genelleşir; bir noktadan sonra o kadar genel olurlar ki nesnelerinin oluşturulmasına gerek kalmaz.
  - Sezgi: "sevgi", "nefret", "zekâ" gibi soyut kavramlar gösterilemez, yalnız etkileri görülür. Sevgiyi gösteremezsiniz ama âşık bir insanı gösterebilirsiniz. Aynı şekilde soyut sınıftan nesne yaratılamaz, somut alt sınıfından yaratılır.
- Soyut metotlar (abstract methods)
  - Soyut metot, "yapılması gereken bir iş var ama ayrıntıları henüz belli değil" demektir. Gövdesi yoktur, yalnız imzası ve `abstract` anahtar kelimesi vardır; ayrıntıları alt sınıflar sağlar.
  - Bir sınıfta soyut metot varsa sınıf da soyut olmak zorundadır. Tersi gerekmez: soyut bir sınıfın hiç soyut metodu olmayabilir.
  - Somut alt sınıf, devraldığı bütün soyut metotların gövdesini yazmak zorundadır; yazmazsa derleme hatası alınır ya da alt sınıf da soyut yapılmalıdır.
  - Yazımı: görünürlük belirtecinden sonra, dönüş türünden önce `abstract` yazılır; imza süslü parantez açılmadan doğrudan noktalı virgülle biter: `public abstract boolean isSuitable( Child aChild );`
- UML gösterimi
  - Soyut sınıf: sınıf adının üstüne stereotip karakterleri arasında `«abstract»` yazılır.
  - Soyut metot: `final` metotlarda olduğu gibi, metot imzasının sonuna süslü parantez içinde `{abstract}` yazılır.
- Yazıcı sürücüsü örneği (ekrandan, 00:25:00)
  - Soyut `PrintDriver` sınıfında `+ initSpooler()` (normal metot) ve `+ print( Document ) : {abstract}` vardır; `PCL6Driver` ve `PSDriver` alt sınıfları `print(Document)` metodunun gövdesini yazar.
  - Spooler'ı başlatma işi her iki yazıcı dili (PCL ve PostScript) için aynıdır, bu yüzden üst sınıfta bir kez kodlanır. Belgenin nasıl basılacağı ise dile göre değişir ve üst sınıfta bilinemez.
  - `print` içinde sürücü türüne göre `switch-case` yazmak yerine çok biçimlilik kullanılmalıdır. Yeni bir yazıcı standardı gelirse yalnızca yeni bir alt sınıf eklenir.
- Çoklu kalıtım (multiple inheritance) ve elmas problemi (ekrandan, 00:30:00)
  - Bir alt sınıfın birden fazla üst sınıfı olabilmesine çoklu kalıtım denir. Örnek: `Student` ve `Employee` sınıflarından `AssistantStudent` türetmek.
  - Her iki sınıf da `Person` sınıfından türemiş ve `toString` metodunu yeniden tanımlamışsa, `AssistantStudent` hangi `toString` sürümünü devralacaktır? Bu belirsizliğe elmas kalıtım problemi (diamond inheritance problem) denir.
  - Diller farklı kurallar koyabilir (ilk yazılan üst sınıftan al, son yazılandan al, ya da metodu yeniden tanımlamayı zorunlu kıl; C++ son kuralı kullanır).
  - Çoklu kalıtımın getirdiği karmaşıklık faydasından ağır bastığı için Java ve C# çoklu kalıtımı desteklemez; bunun yerine arayüzler kullanılır.
- Soyut sınıf tasarımı ve kodlaması: anaokulu eşyaları örneği (ekrandan, 00:35:00)
  - Oyuncaklar (`Toy`) için alt yaş sınırı yıl cinsindendir; giysiler (`Clothing`) için hem alt hem üst sınır vardır ve ay cinsindendir.
  - Ortak üyeler (`barcode`, `description`, getter'lar) soyut `Item` sınıfına konur; uygunluk kontrolü `isSuitable(Child) : boolean {abstract}` olarak tanımlanır.
  - `Toy` ve `Clothing` aynı işi yapar ama farklı biçimde: oyuncak yalnız alt sınırı, giysi aralığı kontrol eder.
- Arayüzler (interfaces)
  - Arayüz, üye alanı olmayan ve bütün metotları soyut olan bir soyut sınıf gibi düşünülebilir; isimlendirilmiş bir metot topluluğudur (ekrandan, 01:25:00).
  - Arayüzler, farklı türdeki nesnelerin oynayabileceği farklı rolleri ve sorumlulukları temsil eder. Bir kişi müşteri, tedarikçi ve arkadaş olabilir; bir şirket müşteri ve tedarikçi olabilir ama arkadaş olamaz.
  - Bir sınıf `implements` ile birden fazla arayüzü gerçekleyebilir; bir arayüz de birçok sınıf tarafından gerçeklenebilir.
  - Arayüz gerçekleme kalıtımdan daha hafif bir ilişkidir: yalnız imzalar devralınır, kod devralınmaz; bu yüzden çoklu kalıtımın belirsizliği ve yükü yoktur.
  - UML'de ok ucu kalıtımdaki gibi içi boş üçgen, ok gövdesi bağımlılıktaki gibi kesikli çizgidir.
- Arayüz kuralları (ekrandan, 01:30:00)
  - Sınıf, gerçeklediği arayüzlerin bütün metotlarının gövdesini yazmalıdır (yazmazsa sınıf soyut yapılmalıdır).
  - Arayüzde normal üye alanı tanımlanamaz; yalnız `public final static` üye alanlar olabilir.
  - Arayüzde yalnız `public` metotlar tanımlanabilir.
  - Arayüzün kurucusu olamaz.
  - Bir sınıf birden fazla arayüzü gerçekleyebilir.
  - Adlandırma geleneği: arayüz adı büyük `I` ile başlar (`ICustomer`, `ISupplier`, `IFriend`). Zorunlu değildir.
  - Kalıtım ve arayüz gerçekleme birlikte kullanılabilir: önce `extends` ve üst sınıf, sonra `implements` ve arayüzler yazılır.
- Arayüz tasarımı ve kodlaması: taşıt vergisi örneği (ekrandan, 01:35:00)
  - Ticari ve şahsi araçların vergilendirmesi farklıdır. Motosiklet, araba ve otobüs ticari olabilir; yalnız motosiklet ve araba şahsi olabilir. Yalnız ticari araçların vergisi amortismanlı hesaplanır. Araç türüne göre hesaplama da çok farklıdır.
  - Çözüm: `CommercialVehicle` (`getPlate()`, `calculateAmortizedTax(baseTax, currentYear)`) ve `PersonalVehicle` (`getPlate()`, `calculateTax(baseTax)`) arayüzleri; `Car` ve `Motorcycle` ikisini de, `Bus` yalnız `CommercialVehicle`'ı gerçekler.
  - `VehicleRegistrationSystem` sınıfı ticari ve şahsi araçları iki ayrı arayüz türünden dizide tutar.
- Arayüzler arası kalıtım
  - Bir arayüz başka bir arayüzden `extends` ile türeyebilir. Ortak `getPlate()` metodu `Vehicle` arayüzüne taşınır, `CommercialVehicle` ve `PersonalVehicle` ondan türer (ekrandan, 02:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Tür koduna göre `switch-case` yazıyorsanız çok biçimlilik kullanmalısınız
  - Bir metodun içinde nesnenin türünü belirten bir tamsayı koduna göre dallanma yazıyorsanız, bu, alt sınıflar ve çok biçimlilik kullanmanız gerektiğinin işaretidir.
- Soyut türden referans tanımlamak serbest, nesne oluşturmak yasak
  - `Item anItem = new Toy(...);` geçerlidir; `new Item(...)` ise "Cannot instantiate the type Item" derleme hatası verir. Üst sınıf beklenen her yerde alt sınıf nesnesi kullanılabilir.
- Birim tutarlılığı ve bölme yerine çarpma
  - Oyuncak sınırı yıl, çocuğun yaşı ay cinsindendir; karşılaştırmadan önce yıl 12 ile çarpılmalıdır. Bölme kesirli sonuç üretebildiği için riskli, çarpma her zaman tam sayı verdiği için daha güvenlidir.
- Arayüz mü kalıtım mı: sınıflandırma ölçütü sayısına bakın
  - Problemde birden fazla sınıflandırma (kırılım) varsa (ticari/şahsi ve araba/motosiklet/otobüs gibi) arayüz kullanın; tek sınıflandırma varsa tek bir kalıtım hiyerarşisi yeterlidir, en üst sınıf probleme göre soyut olabilir.
- Kalıtım ağır bir ilişkidir
  - Kalıtım yalnız IS-A ilişkisi kesin olduğunda ve çok biçimliliğin faydası görüldüğünde kullanılmalıdır; çoklu kalıtımın işe yarayacağı yerlerde birden fazla arayüz gerçeklenir.
- Gerçekleme beyanı zorunludur
  - Sınıf bir arayüzün bütün metotlarına sahip olsa bile, `implements` ile bunu beyan etmemişse nesnesi o arayüz türünden referansa atanamaz (uyumsuz tür hatası: `Car`'dan `CommercialVehicle`'a dönüştürülemez).
- Arayüz referansı erişimi kısıtlar
  - Nesne bir arayüz türünden referansa atandığında bu referans üzerinden yalnız o arayüzde tanımlı metotlar (ve `Object` sınıfının metotları) kullanılabilir. Aynı nesneyi gösteren iki farklı arayüz referansının `hashCode` değeri aynıdır, ama her biri yalnız kendi arayüzünün metotlarını çağırabilir.
- İş mantığından çok arayüz kurallarına odaklanın
  - Vergi formüllerinin doğruluğu önemli değildir; önemli olan arayüzlerin nasıl tanımlandığı, nasıl gerçeklendiği ve farklı arayüzlerin gereksinimlerinin nasıl ayrıştığıdır.

## Kısa Tekrar Notları

- `abstract class`: nesnesi oluşturulamaz, alt sınıflara şablondur; alanı, normal metodu ve kurucusu olabilir.
- `abstract` metot: gövdesiz, noktalı virgülle biter; somut alt sınıf gövdesini yazmak zorundadır.
- Soyut metot içeren sınıf soyut olmalıdır; soyut sınıfın soyut metodu olması gerekmez.
- UML: `«abstract»` stereotipi, metot sonunda `{abstract}`; arayüz için `«interface»`.
- Çoklu kalıtım elmas problemine yol açar; Java ve C# desteklemez.
- Arayüz: yalnız `public` metot imzaları ve `public final static` sabitler; kurucu yok.
- `class A extends B implements C, D`: önce `extends`, sonra `implements`.
- Arayüz gerçekleme ok gösterimi: kesikli çizgi + içi boş üçgen.
- Arayüz referansı yalnız arayüzün metotlarına erişim verir; arayüzdeki sabite `ArayuzAdi.sabit` biçiminde erişilir.
- Birden fazla sınıflandırma ölçütü varsa arayüz, tek ölçüt varsa kalıtım.
- Arayüzler birbirinden `extends` ile türeyebilir.

## Detaylı Açıklamalar

- **Soyut sınıfın neden gerektiği.** Kalıtım genelleme-özelleştirme ilişkisidir: çocuk sınıf ebeveynin özelleşmiş hâlidir, ebeveyn çocuğun genelleşmiş hâlidir. Genelleşmiş bir sınıf "soyut" olarak da düşünülebilir. Ağacın köküne doğru sınıflar o kadar genelleşir ki onlardan nesne üretmenin anlamı kalmaz; yalnız ortak üyeleri bir kez kodlamak ve çok biçimlilikten yararlanmak için var olurlar. Hoca soyut metodu bir babanın çocuğuna "ödevini yap" demesine benzetti: yapılacak iş bellidir, ama çocuk ödeve bildiği sorulardan başlayabilir ya da sırayla gidebilir; nasıl yapılacağı ona kalmıştır.

- **Yazıcı sürücüsü örneği.** Bir yazıcı şirketi sürücü yazılımı yazmaktadır. Piyasada iki yazıcı dili vardır: Adobe'nin standardı PostScript (PS) ve PCL; ikisinin de farklı sürümleri vardır. Her işletim sisteminde bir yazdırma kuyruğu (spooler) süreci bulunur; belge önce bu sürece gönderilir, süreç de yazıcıyla bağlantı kurup belgeyi bastırır. Spooler'ı başlatmak PCL ve PS için aynıdır; bu kodu her alt sınıfa kopyalamak, değişiklikte her yerde düzeltme gerektireceği için kötü bir çözümdür. Bu yüzden `PrintDriver` üst sınıfına `initSpooler()` konur. İşletim sistemi `PrintDriver` türünden bir liste tutar; bir bilgisayara farklı türde birden fazla yazıcı bağlanabilir ve çok biçimlilik sayesinde her yazıcının doğru `print` sürümü çalışır. Belgenin nasıl basılacağı üst sınıfta bilinemediği için `print(Document)` soyut tanımlanır:

  ```java
  public abstract class PrintDriver {
      public void initSpooler() { /* ortak kod */ }
      public abstract void print( Document aDocument );
  }
  ```

  `PCL6Driver extends PrintDriver` yazıldığında, devraldığı `print` metodunun gövdesini yazmazsa derleme hatası alınır.

- **Elmas problemi.** Üniversite yazılımında `Student` ve `Employee` sınıfları vardır. Müşteri "asistan öğrenci" türünü ister: kütüphane ya da spor salonu gibi birimlerde saat ücretiyle çalışan öğrenciler. İlk akla gelen `AssistantStudent`'ı iki sınıftan birden türetmektir. Ama `Student` ve `Employee` zaten `Person`'dan türemiştir ve ikisi de `toString`'i kendi bilgilerini ekleyecek biçimde yeniden tanımlamıştır. `public class AssistantStudent extends Student, Employee` yazılabilseydi, `toString` yeniden tanımlanmadığında hangi üst sınıfınkinin devralınacağı belirsiz kalırdı. Hoca bunu Türkçedeki "attığın taş ürküttüğün kurbağaya değmez" sözüyle özetledi: çoklu kalıtımın karmaşıklığı ve yan etkileri faydasından ağır basar.

- **Anaokulu örneğinin kodu (ekrandan, 00:45:00 – 01:05:00).** `Child` sınıfında `name : String {final}` ve `ageInMonths : int` vardır; ad `final` olduğu için yalnız yaşın setter'ı vardır. Küçük çocuklar da olabileceği için yaş ay cinsindendir. `Item` sınıfı:

  ```java
  public abstract class Item {
      private final String barcode;
      private String description;

      public Item( String barcode, String description ) {
          this.barcode = barcode;
          this.description = description;
      }
      public String getBarcode() { return barcode; }
      public String getDescription() { return description; }
      public abstract boolean isSuitable( Child aChild );
  }
  ```

  `final` alan kurucuda ilklendirilmezse derleme hatası verir. Eclipse'in ürettiği kurucudaki `super();` çağrısı (`Object` sınıfının kurucusu) gereksiz olduğu için silindi. `Toy` (ekrandan, 01:00:00):

  ```java
  public class Toy extends Item {
      private int minAgeLimit;   // yıl

      public Toy( String barcode, String description, int minAgeLimit ) {
          super(barcode, description);
          this.minAgeLimit = minAgeLimit;
      }
      public boolean isSuitable( Child aChild ) {
          if( aChild.getAgeInMonths() >= minAgeLimit*12 )
              return true;
          return false;
      }
  }
  ```

  `Toy extends Item` yazılır yazılmaz iki hata çıkar: üst sınıf kurucusu çağrılmamıştır ve soyut metot gerçeklenmemiştir. `Clothing` sınıfında `minMonthLimit` ve `maxMonthLimit` vardır; `isSuitable`, çocuğun ay cinsinden yaşı iki sınır arasındaysa (sınırlar dahil) `true` döndürür.

  > Ders sonrası not: Hoca karşılaştırmayı önce `minAgeLimit*12 >= aChild.getAgeInMonths()` biçiminde yazdı ve ilk çalıştırmada "Test 1 FAIL" çıktı (ekrandan, 01:00:00). Yönü düzeltince iki test de başarılı oldu. Yukarıdaki kod düzeltilmiş hâlidir.

- **Test kodu (ekrandan, 01:05:00).** 5 aylık bir çocuk, 4 yaş ve üstü için "Lego Star Wars" oyuncağı ve 0-24 ay arası için "mama önlüğü" giysisi oluşturulur. Birim dönüşümü yapılmasaydı 4 < 5 olduğu için oyuncak uygun sayılırdı; oysa 5 ay 4 yıldan büyük değildir. Beklenen: oyuncak uygun değil (Test 1), önlük uygun (Test 2). Ardından soyut türden bir referansa somut nesne atanır: `Item anItem = new Toy("123445", "Işın kılıcı", 10);` ve uygun olmaması beklenir (Test 3). Aynı referans `anItem = new Clothing("869112233", "Krampon", ...)` ile yeniden kullanılır (Test 4). Konsol çıktısı (ekrandan, 01:50:00): `Test 1 successful`, `Test 2 successful`, `Işın kılıcı`, `Test 3 sucessful`, `Test 4 sucessful`. <!-- BELİRSİZ: Krampon nesnesinin ay sınırları karelerde görünmüyor; altyazıda "6 yaş ve üstü, 12 x 6 = 72" deniyor, üst sınır anlaşılmıyor. -->

- **Arayüz örneği: müşteri, tedarikçi, arkadaş (ekrandan, 01:25:00).**

  ```java
  public interface Customer { public void buy( Good aGood, int quantity ); }
  public interface Supplier { public void sell( Good aGood, int quantity ); }
  public interface Friend   { public void keep( Secret aSecret ); }

  public class Person implements Customer, Supplier, Friend {
      public void buy( Good aGood, int quantity ) { /* related code */ }
      public void sell( Good aGood, int quantity ) { /* related code */ }
      public void keep( Secret aSecret ) { /* related code */ }
  }
  ```

  Arayüzdeki metotlarda `abstract` anahtar kelimesi yazılmaz ama mantık soyut metotla aynıdır. Hoca diyagrama `Company` sınıfını da çizdi: yalnız `Customer` ve `Supplier`'ı gerçekler. Arayüzler bir nesneye farklı görünümler verir ve bir nesnenin nasıl kullanılabileceğine kısıt koyarak ek bir tutarlılık denetimi sağlar.

- **Taşıt vergisi problemini kalıtımla çözme denemeleri (ekrandan, 01:40:00 ve 01:45:00).** Kurallar hocanın gerçek dünyadan sadeleştirerek uydurduğu kurallardır. Amortisman: kullanılan her şey zamanla yıpranır, değeri düşer; ticari bir arabanın değeri her yıl %10 düşürülebilir, böylece her yıl %10 daha az vergi ödenir, ama ödenecek en az vergi %10'dur. Araba motor hacmine, otobüs ağırlığına göre vergilendirilir.
  - Deneme 1, çoklu kalıtım: `Car` ve `Motorcycle` hem `CommercialVehicle` hem `PersonalVehicle`'dan, `Bus` yalnız `CommercialVehicle`'dan türer. Java'da yapılamaz.
  - Deneme 2, sahiplik: `Motorcycle` ve `Car` sınıflarında `0..1` çokluklu bir `CommercialVehicle` ve bir `PersonalVehicle` üyesi, `Bus`'ta yalnız `CommercialVehicle` üyesi. İki üye de `null` kalırsa araç vergilendirilemez; bu ciddi bir hataya yol açar. Ayrıca motor hacmi (`engineVolume : double`) ve model yılı (`modelYear : int`) arabanın özelliği olduğu hâlde amortisman hesabında gerekir; `calculateAmortizedTax(Car)` yazılırsa motosiklet dışarıda kalır. Bunu çözmek için bir de `Vehicle` üst sınıfı eklemek gerekir ve tasarım her adımda daha karmaşık hâle gelir.
  - Arayüzlü çözümde yalnız beş ilişki vardır (Motorcycle→2, Car→2, Bus→1); hoca bu tasarımı "Spartan" (sade) diye niteledi.

- **Arayüzlü çözümün kodu (ekrandan, 01:55:00 – 02:05:00 ve 02:25:00).** `CommercialVehicle` arayüzünde bir sabit vardır; arayüze yalnız `public final static` alan konabildiği için bu mümkündür (VioletUML arayüze alan çizmeye izin vermez):

  ```java
  public interface CommercialVehicle {
      public final static int yearLimit = 10;
      public double calculateAmortizedTax( double baseTax, int currentYear );
  }
  ```

  `Car implements CommercialVehicle, PersonalVehicle` yazılıp gövde boş bırakılınca derleyici `calculateAmortizedTax`, `getPlate` ve `calculateTax` metotlarının gerçeklenmesi gerektiğini söyler. İki arayüzde aynı imzalı `getPlate()` olması sorun değildir, çünkü arayüzlerde yalnız imza vardır.

  ```java
  public double calculateTax( double baseTax ) {
      return baseTax * engineVolume;
  }
  public double calculateAmortizedTax( double baseTax, int currentYear ) {
      //Tax can be reduced %10 for each year as amortization
      //%10 = 0.1 = ((double)1/CommercialVehicle.yearLimit)
      int age = currentYear - modelYear;
      if( age < CommercialVehicle.yearLimit )
          return baseTax * engineVolume * (1-age*((double)1/CommercialVehicle.yearLimit));
      return baseTax * engineVolume * ((double)1/CommercialVehicle.yearLimit);
  }
  ```

  Örnek: taban vergi 1000 lira, motor hacmi 1.2 litre ise şahsi vergi $1000 \times 1.2 = 1200$ liradır. Arayüzdeki sabite, sınıfın statik alanına erişir gibi `CommercialVehicle.yearLimit` ile erişilir. Yeni arabada katsayı 1'dir; her yıl 0.1 düşer; yaş sınıra ulaşınca katsayı $1/10$ olur.

  > Ders sonrası not: Hoca yaş sınıra ulaşınca "yalnız %1 ödenir" dedi; koddaki katsayı `(double)1/yearLimit` = 0.1, yani %10'dur ve derste önce söylenen "en az %10 vergi" kuralıyla uyumludur.

  `Bus` yalnız `CommercialVehicle`'ı gerçekler; tonaja göre katsayı: 1 tondan hafifse 1.0, 5 tondan hafifse 1.2, 10 tondan hafifse 1.4, değilse 1.6. Yaş katsayısı `(currentYear - modelYear) * 0.05`, en çok 2.0 ile sınırlıdır; sonuç `baseTax * ratioTonnage * ratioAge`.

  > Ders sonrası not: Hoca otobüs hesabında bir iş mantığı hatası olabileceğini kendisi söyledi. Gerçekten de bu formülle yeni bir otobüsün (yaş 0) vergisi 0 çıkar ve vergi yaşla birlikte artar; amortisman mantığının tersidir. Ayrıca `yearLimit` sabiti yalnız `Car` tarafından kullanıldığı için hoca bu alanın arayüzden `Car` ve `Bus` sınıflarına taşınmasının daha iyi olabileceğini belirtti.

- **Neden arayüz?** Normal vergi ile amortismanlı vergi arasında yalnız basit bir katsayı farkı olsaydı (örneğin amortismanlı vergi normalin yarısı), tek bir metoda "ticari mi" parametresi verip hepsini hesaplatmak yeterdi. Ama hesaplamaların iç mantığı çok farklı olduğu için metotlar ayrı arayüzlerde tanımlanır: arabanın şahsi vergisini hesaplamak için nesne `PersonalVehicle` türünden referansa, ticari vergisi için `CommercialVehicle` türünden referansa verilir. Slayttaki not (ekrandan, 02:15:00): vergi hesapları farklı araçlar için benzer (parametrelenebilir) olsaydı arayüz yerine iki soyut temel sınıf; ticari ve şahsi hesap benzer olsaydı tek soyut temel sınıf ve uygun parametreler daha iyi olurdu.

- **Kayıt sistemi (ekrandan, 02:10:00).** `VehicleRegistrationSystem` sınıfında `commercialVehicles[] : CommercialVehicle` ve `personalVehicles[] : PersonalVehicle` dizileri ile `registerCommercialVehicle`, `registerPersonalVehicle`, `searchCommercialVehicle(plate)`, `searchPersonalVehicle(plate)`, `unregisterCommercialVehicle(plate)`, `unregisterPersonalVehicle(plate)` metotları vardır. Şahsi dizide otobüs bulunamaz. Bir araç aynı anda hem ticari hem şahsi olmamalıdır: şahsi kayıtlı araba ticari yapılacaksa önce şahsi kaydı silinir, sonra ticari olarak kaydedilir. Hurdaya çıkan otobüsün yalnız kaydı silinir.

- **Arayüz referanslarıyla deneyler.** `CommercialVehicle myCar = new Car(...)` geçerlidir, çünkü `Car` bu arayüzü gerçekler. `Car` sınıfından `CommercialVehicle` beyanı kaldırılınca aynı satır "cannot convert from Car to CommercialVehicle" hatası verir; metotların sınıfta bulunması yetmez, beyan da gerekir. `Car`'a yalnız ona özgü boş bir `exclusiveToCars()` metodu eklendiğinde, bu metot `Car` türünden referansla çağrılabilir ama `CommercialVehicle` türünden referansla çağrılamaz; o referansta yalnız `calculateAmortizedTax`, `getPlate` ve `Object` metotları görünür. Aynı nesne hem `CommercialVehicle cm` hem `PersonalVehicle pv` referansına atanıp `hashCode` değerleri yazdırıldığında iki değer aynı çıkar (ekrandan, 02:25:00), ama `cm` yalnız `calculateAmortizedTax`, `pv` yalnız `calculateTax` çağırabilir. Başka yöne erişim tür dönüşümüyle (typecasting) olur; sonraki haftaların konusudur.

- **Arayüzler arası kalıtım kodu.** Yeni `Vehicle` arayüzüne `getPlate()` taşınır; iki arayüzden silininceki derleme hataları `public interface CommercialVehicle extends Vehicle` ve `public interface PersonalVehicle extends Vehicle` yazılınca kaybolur. Bir sınıf bir arayüzü yalnız gerçekleyebilir, ama bir arayüz başka bir arayüzden türeyebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
