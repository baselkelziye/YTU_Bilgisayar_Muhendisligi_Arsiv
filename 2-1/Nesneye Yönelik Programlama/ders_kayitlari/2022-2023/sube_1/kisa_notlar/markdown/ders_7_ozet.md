# Ders 7 Çalışma Özeti

## Genel Konular

- Kalıtım (inheritance) ilişkisinin yeri
  - Şimdiye kadar görülen association, aggregation ve composition ilişkilerinin hepsi sahiplik (ownership) temellidir: aggregation association'ın biraz daha güçlü, composition ise daha da güçlü biçimidir.
  - Kalıtım farklıdır: bir sınıf, başka bir sınıfın üye alanlarını ve metotlarını devralır. Kalıtım üç yolla kurulabilir: normal (concrete) sınıflarla, soyut (abstract) sınıflarla ve arayüzlerle (interface).
- Kalıtımın UML gösterimi ve terimler
  - `B`, `A`'dan türüyorsa UML'de içi boş üçgen uçlu düz ok `B`'den `A`'ya, yani ebeveyne doğru çizilir; "B, A'dan kalıtır" diye okunur.
  - Ebeveyn sınıf: parent, super class, base class. Çocuk sınıf: child, subclass, derived class.
  - Ebeveynin bütün üye alanları ve metotları çocuğa geçer. Ancak çocuk, ebeveynin `private` üyelerine doğrudan erişemez; bunlara ebeveynin `public` metotlarıyla ulaşır. Çocuğun doğrudan erişmesi istenen alanlar `protected` tanımlanır.
- Kalıtım kuralları (ekrandan, 00:20:00)
  - Alt sınıf, üst sınıftan gelen bir üyeyi reddedemez.
  - Devralınan metodun gövdesi alt sınıfta değiştirilebilir; buna overriding (geçersiz kılma) denir. `final` metotlar override edilemez.
  - Alt sınıfa yeni üyeler eklenebilir. Bir alt sınıf başka sınıfların ebeveyni olabilir; böylece kalıtım ağacı (hiyerarşisi) oluşur. Slayttaki ağaç: `Person` → `Student`, `Employee`, `Retired`; `Employee` → `Director`, `PartTime`.
  - Slayttaki uyarı: ağacı çok derin yapmayın; kırılgan üst sınıf (fragile super class) sorununa yol açar, en üstteki sınıftaki değişiklik bütün alt sınıfları etkiler.
- Genelleme-özelleştirme ve IS-A ilişkisi (ekrandan, 00:25:00)
  - Ağacın köküne çıkıldıkça genelleme, yapraklara inildikçe özelleştirme görülür. Çocuk, ebeveyninin daha özel ve daha yetenekli bir sürümüdür.
  - Yerine koyulabilirlik (substitutability): ebeveyn beklenen her yerde çocuk kullanılabilir. Bu yüzden kalıtıma IS-A ilişkisi denir. `StationWagon` bir `Car`'dır; `DotMatrix` bir `Printer`'dır; bu nesnelerin tipi olarak ebeveyn sınıf da kullanılabilir.
- Yanlış ve doğru kalıtım tasarımı
  - Kırmızı ve sarı düğme sınıflarının `GUIButton`'dan türetildiği tasarım yanlıştır: "kırmızı bir GUI düğmesi midir?" sorusu anlamlı değildir. Bir sınıfın üye alanında öbür sınıf geçiyorsa bu bir sahiplik ilişkisidir.
  - Kalıtım sınıf düzeyinde bir ilişkidir, çalışma zamanında değiştirilemez. Yalnız gerçek bir genelleme-özelleştirme varsa kullanılır; yoksa association, aggregation ya da composition tercih edilir.
  - Hasta-doktor örneği: `Doctor`'ın `Patient`'tan türetilmesi yanlıştır (doktor bir hasta değildir). Doğru tasarımda ad, kimlik numarası, doğum tarihi ve telefon `Person`'da tutulur; `Doctor` (diploma numarası) ve `Patient` `Person`'dan türer; bir hastanın sıfır ya da daha çok tedavisi (`Treatment`) olur.
- Çok biçimlilik (polymorphism) ve `super` (ekrandan, 00:30:00)
  - `Person` ve alt sınıfları `Student`, `Employee`, `Retired` her biri `introduceSelf()` metodunu override eder. `Person` tipinde bir diziye dört farklı sınıftan nesne konur ve döngüde `introduceSelf()` çağrılırsa her nesnenin kendi sınıfındaki sürüm çalışır. Tip aynı olduğu hâlde davranışın farklı olması çok biçimliliktir (Türkçesi: çeşitlilik).
  - Override edilmiş metodun ebeveyndeki sürümüne `super.introduceSelf()` ile erişilir. `this` geçerli nesnenin, `super` ebeveynin üyelerine erişir.
- Normal sınıflarla kalıtım örneği: Person-Employee-Manager-Company (ekrandan, 00:35:00 – 00:45:00)
  - UML: `Person` (`- name : String`, `+ Person(String)`, `+ getName() : String`); `Employee` (`- salary : int`, `+ Employee(name : String, salary : int)`, `+ getSalary() : int`, `+ setSalary(int)`); `Manager` (`- bonus : int`, `+ Manager(name : String, salary : int)`, `+ setBonus(int)`, `+ getSalary() : int`); `Company` (`+ main(String[])`), `Employee` ve `Manager`'a kesikli okla bağımlıdır.
  - Çocuk sınıf tanımında `extends` anahtar sözcüğü ve ebeveyn adı yazılır. Yapıcıda `super(name);` ile ebeveynin yapıcısı çağrılıp ebeveynden gelen alan ilklendirilir, sonra çocuğun kendi alanı ilklendirilir.
  - `Manager`, yalnız doğrudan ebeveyni olan `Employee`'yi bilir; yapıcısında `Employee`'nin iki parametreli yapıcısını çağırır. `getSalary()` metodunu override eder ve `super.getSalary()` sonucuna `bonus` ekler. `super.super` diye bir kullanım yoktur.
  - `Company.main`, `Employee[3]` dizisine bir `Manager` ve iki `Employee` koyar, for-each döngüsünde ad ve maaş yazar. Ajanın derleyip çalıştırdığı sonuç: `Manager 10500`, `Employee1 7500`, `Employee2 7000`.
  - Sıralama diyagramında dizi hücresine atama ayrıca gösterilir; döngü içinde tekrar tekrar çağrılan metotların önüne `*` işareti konur.
- Overloading ile overriding farkı (ekrandan, 00:50:00)
  - Overriding: devralınan metodun gövdesini aynı ad ve aynı imzayla değiştirmek; yalnız kalıtımla olur.
  - Overloading: aynı sınıfta aynı adlı ama farklı parametreli birden çok metot; kalıtımla ilgisi yoktur. Örnek: `Manager`'a `Manager(String name, int salary, int bonus)` yapıcısı eklenince sınıfın iki yapıcısı olur.
- Kozmik üst sınıf `java.lang.Object` (ekrandan, 00:55:00)
  - Java'da bütün sınıflar örtük olarak `java.lang.Object`'ten türer. `public String toString()` override edilerek nesnenin okunabilir metin gösterimi döndürülür; böylece nesne doğrudan yazdırılabilir. Önceki derslerdeki `introduceSelf()` yerine `toString()` kullanılabilirdi.
- Soyut sınıflar (ekrandan, 01:00:00 – 01:15:00)
  - Bazı üst sınıf metotları o kadar geneldir ki gövdelerine yazılacak anlamlı bir kod yoktur. Bu durumda sınıf `abstract` tanımlanır, böyle metotlar da gövdesiz `abstract` metot olur.
  - Soyut sınıf, alt sınıfları için bir şablondur (template class). Soyut sınıftan nesne oluşturulamaz; somut (concrete) alt sınıflarından oluşturulabilir. Soyut sınıfın üye alanları, hem somut hem soyut metotları olabilir.
  - Soyut metodu devralan somut alt sınıf o metodun gövdesini yazmak zorundadır; yazmazsa o da `abstract` tanımlanmalıdır.
  - UML'de sınıf adının üstüne `«abstract»`, soyut metodun sonuna `{abstract}` yazılır. Örnek: soyut `PrintDriver` (`+ initSpooler()`, `+ print(Document) : {abstract}`), alt sınıfları `PCL6Driver` ve `PSDriver` (`+ print(Document)`).
- Elmas (diamond) kalıtım sorunu
  - Bir sınıf hem `Student`'tan hem `Employee`'den türeyebilseydi ve ikisi de `introduceSelf()`'i override etseydi, `super.introduceSelf()` çağrısında JVM hangi ebeveynin metodunu çalıştıracağını bilemezdi. Bu yüzden Java ve C# gibi dillerde çoklu kalıtım yoktur; her sınıfın tek ebeveyni olur. Bunun yerine arayüzler kullanılır.
- Soyut sınıf örneği: Item-Toy-Clothing-Child-Kindergarten (ekrandan, 01:20:00 – 01:35:00)
  - Oyuncakların yalnız alt yaş sınırı (yıl), giysilerin alt ve üst sınırı (ay) vardır. Soyut `Item` (`barcode`, `description`, getter'lar, `isSuitable(aChild : Child) : boolean {abstract}`); `Toy` (`minAgeLimit`) ve `Clothing` (`minMonthLimit`, `maxMonthLimit`) `Item`'dan türer. `Item`, `Child`'a bağımlıdır (Child yalnız metot imzasında geçer). `KinderGarten` 1 — * `Child`.
  - `Clothing.isSuitable`: çocuğun aylık yaşı `minMonthLimit` ile `maxMonthLimit` arasındaysa (ikisi dahil) `true`. `Toy.isSuitable`: `getAgeInMonths() / 12` (yıl) `minAgeLimit`'ten küçük değilse `true`.
  - `Kindergarten`: `Child[] children` ve `childCount`; `addChild` dizi doluysa, çocuk `null` ise ya da aynı adlı çocuk zaten varsa `false` döndürür, değilse diziye ekler. `findChild`, adı `equalsIgnoreCase` ile karşılaştırır; bulamazsa `null` döndürür. Kapasite büyütme, en büyük çocuğu bulma ve çocuk silme metotları da vardır.
- Arayüzler (ekrandan, 01:40:00 – 01:55:00)
  - Bir nesnenin birden çok "bakış açısı" (görünüşü) olması gerektiğinde arayüz kullanılır. Örnek: `Person`, `Customer` (`buy(Good, int)`), `Supplier` (`sell(Good, int)`) ve `Friend` (`keep(Secret)`) arayüzlerini birlikte uygular.
  - Arayüz `interface` anahtar sözcüğüyle (`class` ve `abstract` olmadan) tanımlanır. Bütün metotları soyuttur ve gövdesizdir; `abstract` yazmaya gerek yoktur. Yalnız `public` metotlar ve `public final static` alanlar olabilir; yapıcı ve normal metot yoktur. Arayüzden nesne oluşturulamaz.
  - Arayüzü uygulayan sınıf `extends` değil `implements` yazar ve arayüzün bütün metotlarını gövdeli olarak tanımlamak zorundadır. Bir sınıf birden çok arayüz uygulayabilir. UML'de kesikli çizgi ve içi boş üçgen uçlu ok arayüze doğru çizilir.
  - Örnek: `CommercialVehicle` ve `PersonalVehicle` arayüzleri; `Car` ve `Motorcycle` ikisini de, `Bus` yalnız `CommercialVehicle`'ı uygular. `Car.calculateTax(baseTax)` = `baseTax * engineVolume`; `calculateAmortizedTax` vergiyi her yaş için %10 düşürür (yaş 10'dan küçükse `baseTax * engineVolume * (1 - age*0.10)`, değilse `baseTax * engineVolume * 0.10`).
  - `VehicleRegistrationSystem`, `CommercialVehicle[]` ve `PersonalVehicle[]` dizileri ile kayıt, plakaya göre arama ve kayıt silme metotlarını içerir.
  - Bir arayüz başka bir arayüzü `extends` ile genişletebilir.
- Arayüz mü soyut sınıf mı?
  - Çoklu kalıtım yoktur; bir nesneye birden çok görünüş verilecekse arayüz kullanılır.
  - Metot çoksa ve bazılarına varsayılan gövde verilebiliyorsa soyut sınıf daha yararlıdır. Arayüze yeni metot eklemek onu uygulayan bütün sınıfları değiştirmeyi gerektirir; soyut sınıfa ise gövdeli yeni bir metot eklenebilir.
  - Soyut sınıf ve kalıtımla "A bir B'dir" (IS-A), arayüzle "A şunu yapabilir" denir (örneğin kişi müşteri, tedarikçi ya da arkadaş olabilir).

## Hocanın Özellikle Vurguladığı Kısımlar

- `extends` ile `implements` karıştırılmamalı
  - Arayüz için `extends`, soyut sınıf için `implements` yazmak kalıtımı anlamış olsanız bile gereksiz puan kaybettirir. Java sözdizimine dikkat edilmeli.
- Arayüzü uygulayan sınıf arayüzün metodunu aynı adla tanımlamalı
  - Örneğin `CommercialVehicle`'ı uygulayan sınıfta `calculateAmortizedTax` yoksa bu, arayüzün nasıl kullanılacağının bilinmediğini gösterir. Vergi hesabı gibi ayrıntılar soruda metinle verilir; önemli olan yapının doğru kurulmasıdır.
- Nesne dizisiyle çalışan sınıflar
  - Galeri örneğindeki `addCar`, `searchCar`, `removeCar` ile `Kindergarten` örneğindeki `addChild`, `findChild` metotları arasındaki benzerlik görülmeli. Nesne dizisi oluşturma, nesne ekleme, arama ve "bu kod çalışınca ne yazar" türü sorular beklenmelidir.
- Kalıtımın doğruluğunu IS-A sorusuyla denetlemek
  - UML'de kalıtım görüldüğünde "çocuk, ebeveyn midir?" diye sorulmalı; anlamlı değilse tasarım yanlıştır (doktor bir hasta değildir).
- `super` kullanımı
  - Yapıcıda `super(...)` ebeveynin yapıcısını çağırır; metotta `super.metot()` ebeveynin sürümünü çağırır. `super.super` yoktur.

## Kısa Tekrar Notları

- Association, aggregation, composition: sahiplik ilişkileri. Kalıtım: IS-A ilişkisi.
- UML'de kalıtım: içi boş üçgen uçlu düz ok, ebeveyne doğru. Arayüz uygulama: aynı uç, kesikli çizgi.
- Çocuk, ebeveynin `private` üyelerine doğrudan erişemez; `protected` erişime izin verir.
- Overriding: aynı ad ve imza, alt sınıfta; `final` metot override edilemez. Overloading: aynı ad, farklı parametre.
- Çok biçimlilik: ebeveyn tipli değişkenler üzerinden çağrılan metot, çalışma zamanında nesnenin gerçek sınıfındaki sürümle çalışır.
- Bütün sınıflar örtük olarak `java.lang.Object`'ten türer; `toString()` override edilebilir.
- Soyut sınıf: `abstract class`, nesnesi oluşturulamaz, somut ve soyut metot içerebilir; soyut metot gövdesizdir ve somut alt sınıfta gövdesi yazılmalıdır.
- Java'da tek ebeveyn vardır (elmas sorunu); çoklu görünüş için arayüz kullanılır.
- Arayüz: `interface`, bütün metotlar soyut ve `public`, alan yalnız `public final static`, yapıcı yok; sınıf `implements` ile birden çok arayüz uygulayabilir.
- Soyut sınıf varsayılan gövde verebilir; arayüze metot eklemek bütün uygulayıcıları etkiler.

## Detaylı Açıklamalar

Bu derste nesneler arası ilişkilerin sonuncusu olan kalıtım işlendi. Önceki ilişkilerde bir nesne öbür sınıfın nesnesine sahipti; kalıtımda ise çocuk sınıf ebeveynin üye alanlarını ve metotlarını devralır ve ebeveyn tipinde de kullanılabilir. Bu "yerine koyulabilirlik" sayesinde, örneğin `Employee[] staff = new Employee[3];` dizisine hem `Employee` hem `Manager` nesneleri konabilir. Dizi ilk oluşturulduğunda hücreler `null` değerindedir; `staff[0] = boss;` gibi atamalarla hücreler nesneleri göstermeye başlar.

Person-Employee-Manager örneğinin kodu slayttan şöyledir (ekrandan, 00:40:00 ve 00:45:00). `Manager` sınıfının kodu bu derste ekranda görünen karelerde yoktur; aşağıdaki sürüm UML ile hocanın anlatımından kurulmuştur.

```java
public class Person {
    private String name;
    public Person( String name ) { this.name = name; }
    public String getName( ) { return name; }
}

public class Employee extends Person {
    private int salary;
    public Employee( String name, int salary ) {
        super( name );
        this.salary = salary;
    }
    public int getSalary( ) { return salary; }
    public void setSalary( int salary ) { this.salary = salary; }
}

public class Manager extends Employee {
    private int bonus;
    public Manager( String name, int salary ) {
        super( name, salary );
        bonus = 0;   // BELİRSİZ: yapıcının ikinci satırı karede görülmedi
    }
    public void setBonus( int bonus ) { this.bonus = bonus; }
    public int getSalary( ) { return super.getSalary( ) + bonus; }
}

public class Company {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        Manager boss = new Manager("Manager", 8000 );
        boss.setBonus( 2500 );
        staff[0] = boss;
        staff[1] = new Employee("Employee1", 7500 );
        staff[2] = new Employee("Employee2", 7000 );
        for( Employee author : staff )
            System.out.println( author.getName() + " " +
                author.getSalary( ) );
    }
}
```

<!-- BELİRSİZ: Manager yapıcısının gövdesi (bonus başlangıç değeri) ekranda görülmedi; hoca yalnız "ebeveyn yapıcısı çağrılır, sonra kendi alanı ilklendirilir" dedi. -->

Döngüde ilk hücre bir `Manager` olduğu için `Manager.getSalary()` çalışır ve 8000 + 2500 = 10500 yazılır; diğer iki hücrede `Employee.getSalary()` çalışır. Ajanın kodu derleyip çalıştırdığı çıktı:

```text
Manager 10500
Employee1 7500
Employee2 7000
```

Soyut sınıf örneğinde `Clothing` sınıfının kodu slayttan alınmıştır (ekrandan, 01:25:00):

```java
public class Clothing extends Item {
    private int minMonthLimit, maxMonthLimit;

    public Clothing(String barcode, String description,
                    int minMonthLimit, int maxMonthLimit ) {
        super(barcode, description);
        this.minMonthLimit = minMonthLimit;
        this.maxMonthLimit = maxMonthLimit;
    }
    public boolean isSuitable(Child aChild) {
        if( aChild.getAgeInMonths() >= minMonthLimit
                && aChild.getAgeInMonths() <= maxMonthLimit )
            return true;
        return false;
    }
}
```

> **Ders sonrası not:** Hoca anlatırken "maksimum aydan küçük" dedi; slayttaki kodda karşılaştırma `<=` olduğu için üst sınır dahildir.

`Kindergarten` sınıfının Eclipse'te gösterilen kısmı (ekrandan, 01:30:00):

```java
public class Kindergarten {
    private Child[] children;
    private int childCount;

    public Kindergarten( int maxChild ) {
        children = new Child[maxChild];
        childCount = 0;
    }
    public boolean addChild( Child aChild ) {
        if( childCount == children.length || aChild == null ||
                findChild(aChild.getName()) != null )
            return false;
        children[childCount]=aChild;
        childCount++;
        return true;
    }
    public Child findChild( String name ) {
        for( int i=0; i<childCount; i++ )
            if( children[i].getName().equalsIgnoreCase(name) )
                return children[i];
        return null;
    }
    // findOldestChild, getCapacity, setCapacity, removeChild ...
}
```

Arayüz örneğinde `Car` sınıfı iki arayüzü uygular (ekrandan, 01:45:00):

```java
public class Car implements CommercialVehicle, PersonalVehicle {
    private String plate;
    private int modelYear;
    private double engineVolume;
    public Car(String plate, int modelYear, double engineVolume) {
        this.plate = plate; this.modelYear = modelYear;
        this.engineVolume = engineVolume;
    }
    public double calculateTax( double baseTax ) {
        return baseTax * engineVolume;
    }
    public double calculateAmortizedTax( double baseTax, int currentYear ) {
        //Tax can be reduced %10 for each year as amortization
        int age = currentYear - modelYear;
        if( age < 10 )
            return baseTax * engineVolume * (1-age*0.10);
        return baseTax * engineVolume * 0.10;
    }
    public String getPlate() { return plate; }
    public int getModelYear() { return modelYear; }
    public double getEngineVolume() { return engineVolume; }
}
```

Derste gösterilen deneme sınıfında (ekrandan, 01:55:00) 2015 model, 1.8 motor hacimli bir araba için `calculateTax(1000)` ve `calculateAmortizedTax(1000, 2017)`, 2014 model 1.6 motor hacimli ve `CommercialVehicle` tipli bir değişkene atanmış bir araba için de `calculateAmortizedTax(1000, 2017)` çağrılır. Ajanın çalıştırdığı sonuçlar sırasıyla `1800.0`, `1440.0` (yaş 2, %20 indirim) ve `1120.0` (yaş 3, %30 indirim) olur. Son çağrı, bir `Car` nesnesinin arayüz tipinde bir değişkenle kullanılabildiğini gösterir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
