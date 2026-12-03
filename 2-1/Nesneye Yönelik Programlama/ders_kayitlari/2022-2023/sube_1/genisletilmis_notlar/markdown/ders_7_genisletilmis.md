# Ders 7 Genişletilmiş Notu: Kalıtım, Çok Biçimlilik, Soyut Sınıflar ve Arayüzler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kalıtımın Nesneler Arası İlişkiler İçindeki Yeri
- 2. Kalıtımın UML Gösterimi, Terimler ve Erişim
- 3. Kalıtım Kuralları ve Overriding
- 4. Genelleme-Özelleştirme ve IS-A İlişkisi
- 5. Çok Biçimlilik ve super Anahtar Sözcüğü
- 6. Normal Sınıflarla Kalıtım: Person, Employee, Manager, Company
- 7. Overloading ile Overriding Farkı
- 8. Kalıtımın Doğru Kullanımı: Hasta ve Doktor Örneği
- 9. Kozmik Üst Sınıf java.lang.Object
- 10. Soyut Sınıflar
- 11. Elmas Kalıtım Sorunu
- 12. Soyut Sınıf Örneği: Item, Toy, Clothing, Child, Kindergarten
- 13. Arayüzler
- 14. Arayüz Örneği: Ticari ve Kişisel Taşıtlar
- 15. Arayüz mü, Soyut Sınıf mı?
- Örnek Sorular

## 1. Kalıtımın Nesneler Arası İlişkiler İçindeki Yeri

Önceki dersin sonunda başlanması planlanan kalıtım (inheritance) konusu bu derse bırakılmıştı. Kalıtım, nesneler arası ilişkilerin sonuncusudur. Şimdiye kadar association, aggregation ve composition ilişkileri görüldü. Hoca bunların hepsinin sahiplik (ownership) temelli olduğunu hatırlattı: aggregation association'ın biraz daha güçlü bir biçimi, composition ise ondan da güçlü bir biçimidir; ama özünde üçünde de bir nesne başka bir sınıfın nesnesine sahiptir.

Kalıtım bunlardan farklıdır. Kalıtımda bir sınıfın nesneleri, başka bir sınıfın özelliklerini, yani üye metotlarını ve veri üye alanlarını devralır. Kalıtım üç yolla kurulabilir:

- normal (concrete) sınıflarla,
- soyut (abstract) sınıflarla,
- arayüzlerle (interface).

Derste bu sırayla ilerlenir.

## 2. Kalıtımın UML Gösterimi, Terimler ve Erişim

UML'de `A` ve `B` sınıfları varsa ve `B`, `A`'dan türüyorsa, `B`'den `A`'ya içi boş üçgen uçlu düz bir ok çizilir. Ok her zaman ebeveyn sınıfı gösterir. Bu gösterim "B, A'dan kalıtır" diye okunur: `B`'nin nesneleri `A`'nın özelliklerini devralır.

Terimler kaynaktan kaynağa değişir:

- Ebeveyn sınıf: parent class, super class (üst sınıf), base class (temel sınıf).
- Çocuk sınıf: child class, subclass (alt sınıf), derived class (türetilmiş sınıf).

Kalıtım ilişkisi kurulunca ebeveynin bütün üye alanları ve metotları çocuğa geçer. Çocuk sınıfın kendi metotları ve alanları olur; ek olarak ebeveynin metotlarını ve alanlarını da taşır. Ancak çocuk, ebeveynin `private` tanımlanmış üyelerine doğrudan erişemez. Ebeveynin alanları `private` ise çocuk da bu verilere ebeveynin `public` metotlarıyla ulaşmak zorundadır.

Çocuğun ebeveyn alanlarına doğrudan erişmesi isteniyorsa başka bir erişim belirleyicisi kullanılır: `protected`. Daha önce adı geçen ama ayrıntısına girilmeyen bu belirleyici, `public` ve `private` gibi bir erişim belirleyicisidir ve alt sınıfların ebeveynin `protected` alanlarına erişmesine izin verir.

> **Ek bilgi (derste anlatılmadı):** Java'da `protected` üyelere aynı paketteki sınıflar da erişebilir; yani `protected` yalnız alt sınıflara açık değildir, paket erişimini de kapsar.

## 3. Kalıtım Kuralları ve Overriding

Slayttaki kalıtım ağacında `Person` sınıfından `Student`, `Employee` ve `Retired` türer; `Employee`'den de `Director` ve `PartTime` türer (ekrandan, 00:20:00). Bu ağaç üzerinden kurallar şöyle sıralandı:

- Alt sınıf, üst sınıftan gelen bir üyeyi reddedemez. `Person`'da bulunan bir metot için `Student`'ta "bu metodu kullanmayacağım" denemez; metot varsayılan olarak devralınır.
- Devralınan metotların gövdesi alt sınıfta değiştirilebilir. Buna overriding (geçersiz kılma, ezme) denir.
- `final` tanımlanan metotlar override edilemez. Bir metodun hiçbir alt sınıfta değiştirilmesi istenmiyorsa üst sınıfta `final` tanımlanır.
- Alt sınıflara yeni üyeler eklenebilir.
- Bir alt sınıf, başka sınıfların ebeveyni olabilir. Böylece oluşan yapıya kalıtım hiyerarşisi ya da kalıtım ağacı denir.

Slaytta ayrıca bir uyarı yer alır: ağaç çok derin yapılmamalıdır. Derin ağaç kırılgan üst sınıf (fragile super class) sorununa yol açar; en üstteki sınıf değişince bu değişiklik bütün alt sınıfları etkiler. Slayttaki benzetmeyle, kökü çürük bir ağaç rüzgârla kolayca devrilir.

Overriding'e örnek olarak `Person` sınıfında `introduceSelf` metodu olduğu düşünülür. `Student` sınıfında da aynı adlı ve aynı imzalı bir `introduceSelf` yazılırsa bu metot `Person`'ınkini override eder. `Student` sınıfından oluşturulan bir nesnenin `introduceSelf` metodu çağrıldığında çocuk sınıftaki sürüm çalışır.

Hoca burada daha önce görülen overloading terimini de hatırlattı: overloading, aynı sınıfta aynı adlı ama imzası farklı metotlar olması durumudur. Overriding ise ebeveyndeki bir metodun çocukta aynı ad ve aynı imzayla yeniden yazılmasıdır.

## 4. Genelleme-Özelleştirme ve IS-A İlişkisi

Kalıtım ağacında yukarı çıkıldıkça genelleme (generalization) görülür: kökteki sınıf olabildiğince geneldir. Yapraklara inildikçe özelleştirme (specialization) görülür: yapraktaki sınıfların belirli bir amaç için özelleşmiş metotları olur. Bu yüzden kalıtıma genelleme-özelleştirme ilişkisi de denir. Slayttaki ifadeyle çocuk, ebeveyninin daha özel ve daha yetenekli bir sürümüdür; ebeveyn de çocuklarının daha az yetenekli, genelleştirilmiş sürümüdür (ekrandan, 00:25:00).

Ebeveyn ile çocuk arasındaki ilişki bir IS-A ("bir ... dır") ilişkisidir. Sahiplik ilişkilerinde bir nesne öbürüne sahipti; kalıtımda ise çocuk sınıfın nesnesi aynı zamanda ebeveyn sınıfın nesnesidir. Slayttaki örnekler:

- `Car` → `StationWagon`, `Racing`, `Jeep`
- `Printer` → `DotMatrix`, `Laser`, `InkJet`

`StationWagon` sınıfından bir nesne oluşturulursa bu nesnenin tipi olarak hem `StationWagon` hem `Car` kullanılabilir. `DotMatrix` nesnesi hem bir `DotMatrix` hem bir `Printer` nesnesidir. Buna yerine koyulabilirlik (substitutability) denir: ebeveyn beklenen her yerde çocuk kullanılabilir.

### 4.1 Yanlış kalıtım tasarımı: renkli düğmeler

Slayttaki ilk tasarımda kırmızı ve sarı düğme sınıfları bir GUI düğmesi sınıfından türetilmiştir. Tasarımın yanlış olduğunu anlamak için IS-A sorusu sorulur: "Kırmızı bir GUI düğmesi midir? Sarı bir GUI düğmesi midir?" Bu soru anlamlı değilse kalıtım ilişkisi yanlıştır.

İkinci tasarımda bir GUI düğmesi sınıfı ve bir "regular GUI button" sınıfı vardır. Birinci sınıfın veri üye alanlarında ikinci sınıf geçer; yani her GUI düğmesi nesnesi bir "regular GUI button" nesnesine sahiptir ve renk gibi özellikler bu nesnede tutulur. Bir sınıfın üye alanında öbür sınıf geçiyorsa bu bir sahiplik ilişkisidir; bu durumda kalıtım yerine sahiplik ilişkisi kurmak daha anlamlıdır.

<!-- BELİRSİZ: Renkli düğme tasarımlarının slaytı karelerde görünmedi; sınıf adları ve alanları altyazıdan aktarıldı. -->

Kalıtım sınıf düzeyinde bir ilişkidir ve çalışma zamanında değiştirilemez. Deneyimli nesneye yönelik modelleyiciler kalıtımı yalnız gerçekten bir genelleme-özelleştirme ilişkisi varsa seçer; yoksa association, composition ya da aggregation kullanılır.

## 5. Çok Biçimlilik ve super Anahtar Sözcüğü

Kalıtım ilişkisiyle elde edilen en önemli şey çok biçimliliktir (polymorphism). Hoca Türkçe karşılığı olarak "çeşitlilik" sözcüğünü kullandı.

Slayttaki örnekte `Person` sınıfının `+ introduceSelf() : String` metodu vardır; `Student`, `Employee` ve `Retired` sınıfları `Person`'dan türer ve her biri `introduceSelf()` metodunu override eder (ekrandan, 00:30:00).

Ebeveyn sınıf, çocuk sınıfların nesnelerinin tipi olarak kullanılabildiği için şu yapılabilir: dört sınıfın her birinden birer nesne oluşturulur ve dördünün de tipi `Person` olarak kullanılır. Bu nesneler `Person` tipinde bir diziye konur ve bir `for` döngüsünde her birinin `introduceSelf()` metodu çağrılır.

- `Person` sınıfından oluşturulan nesne için `Person`'daki `introduceSelf()` çalışır.
- `Student` nesnesi için `Student`'taki sürüm çalışır.
- `Employee` ve `Retired` nesneleri için de kendi sürümleri çalışır.

Bütün nesnelerin tipi `Person` olduğu hâlde her biri farklı davranır. Aynı tipteki nesnelerin aynı metot için çalışma zamanında farklı davranış göstermesine çok biçimlilik denir. Slayttaki ifadeyle, doğru `introduceSelf` sürümü çalışma zamanında seçilir.

### 5.1 Ebeveynin sürümüne erişmek: super

Slayttaki son soru şudur: override edilmiş bir metodun üst sınıfta kodlanmış önceki sürümüne erişmek gerekirse ne yapılır? Örneğin `Student` sınıfının başka bir metodu içinde, `Student`'ın değil `Person`'ın `introduceSelf()` metodu çağrılmak istenebilir. Doğrudan `introduceSelf()` yazılırsa JVM çocuk sınıftaki sürümü çağırır.

Bunun için `super` anahtar sözcüğü kullanılır. Daha önce görülen `this`, geçerli nesnenin üye alanlarına ve metotlarına erişmek için kullanılıyordu. `super.introduceSelf()` yazıldığında ise ebeveynin metoduna erişilir; `super` ile ebeveynin veri üye alanlarına da erişilebilir.

## 6. Normal Sınıflarla Kalıtım: Person, Employee, Manager, Company

### 6.1 UML diyagramı

Slayttaki UML sınıf diyagramı (ekrandan, 00:35:00) şöyledir:

| Sınıf | Üye alanlar | Metotlar |
|---|---|---|
| `Person` | `- name : String` | `+ Person( String )`, `+ getName( ) : String` |
| `Employee` (Person'dan türer) | `- salary : int` | `+ Employee( name: String, salary: int )`, `+ getSalary( ) : int`, `+ setSalary( int )` |
| `Manager` (Employee'den türer) | `- bonus : int` | `+ Manager( name: String, salary: int )`, `+ setBonus( int )`, `+ getSalary( ) : int` |
| `Company` | — | `+ main( String[] )` |

`Company`'den `Employee`'ye ve `Manager`'a kesikli oklar (bağımlılık) çizilidir; `Company`, bu sınıfların nesnelerini yönetmek için kullanılan `main` metodunu taşır.

Hocanın diyagramı okuma biçimi şudur. `Person`'da bir alan, bir yapıcı ve bir getter vardır. `Employee`, `Person`'dan türer; kendi alanı `salary`'dir, ama `name` alanı diyagramda görünmese de devralındığı için `Employee`'de de vardır. Aynı biçimde `getName()` metodu `Employee`'de yazılı olmasa da devralınmıştır. `Manager` kendi alanı `bonus`'a ek olarak `salary` ve (dolaylı olarak) `name` alanlarını, `getSalary` ve `setSalary` metotlarını devralır. `Manager`, `getSalary` metodunu override eder.

### 6.2 Person ve Employee sınıflarının kodu

Slayttaki kod (ekrandan, 00:40:00):

```java
package nyp05;
public class Person {
        private String name;
        public Person( String name ) { this.name = name; }
        public String getName( ) { return name; }
}
```

```java
package nyp05;
public class Employee extends Person {
        private int salary;
        public Employee( String name, int salary ) {
                super( name );
                this.salary = salary;
        }
        public int getSalary( ) { return salary; }
        public void setSalary( int salary ) { this.salary = salary; }
}
```

Burada ilk kez `extends` anahtar sözcüğü görülür. Çocuk sınıfın tanımında `extends` ve ardından ebeveyn sınıfın adı yazılır: `Employee extends Person`. Kalıtım kullanılan her çocuk sınıfın tanımında bu sözcük bulunmak zorundadır.

`Employee` yapıcısının ilk satırı `super( name );` çağrısıdır. Slaytta bu satır kutu içine alınmış ve "super'in önemli rolüne dikkat" notu düşülmüştür. Yapıcı çağırırken `super`'den sonra parantez açılır ve argümanlar ebeveynin yapıcısına geçirilir. Böylece bir `Employee` nesnesi oluşturulurken ebeveynin yapıcısı da çalışır. Yapıcının görevi bütün veri üye alanlarını ilklendirmektir: `super(name)` ebeveynden gelen `name` alanını ilklendirir, sonraki satır da geçerli sınıfın `salary` alanına değer atar.

### 6.3 Manager sınıfı

`Manager` sınıfı `Employee`'den türer (`Manager extends Employee`) ve `int` tipinde `bonus` alanı vardır. Hoca, `Manager`'ın yalnız ebeveynini, yani `Employee`'yi bildiğini vurguladı: `Manager`, `Person`'ı bilmez; `Employee` de yalnız `Person`'ı bilir. `Manager`, `Employee` ile `Person`'ın özelliklerinin hepsini taşır, ama kendi bakış açısından yalnız `Employee`'yi genişletir. Bu yüzden `Manager`'ın yapıcısı, ebeveyni `Employee`'nin iki parametreli yapıcısını çağırır; böylece ebeveynden gelen alanlar ilklendirilir, ardından geçerli sınıfın alanları ilklendirilir.

`Manager`'da `bonus` için bir setter ve `getSalary` metodu vardır. `Employee`'de zaten bir `getSalary` vardı; `Manager` bu metodu override eder. Bir `Manager` nesnesinin `getSalary()` metodu çağrılınca `Manager`'daki sürüm çalışır. Bu sürüm `super.getSalary()` ile ebeveynin metodunu çağırır ve sonuca sınıfın kendi alanı `bonus`'u ekler.

Aşağıdaki kod, karelerde `Manager` slaytı görünmediği için UML ve hocanın anlatımından kurulmuştur:

```java
package nyp05;
public class Manager extends Employee {
        private int bonus;
        public Manager( String name, int salary ) {
                super( name, salary );
                bonus = 0;
        }
        public void setBonus( int bonus ) { this.bonus = bonus; }
        public int getSalary( ) { return super.getSalary( ) + bonus; }
}
```

<!-- BELİRSİZ: Manager slaytı karelerde yok; yapıcının ikinci satırı (bonus başlangıç değeri) doğrulanamadı. -->

> **Hocanın vurgusu:** `super` yalnız bir kez kullanılabilir; `super.super` diye bir kullanım yoktur. Buna dikkat edilmelidir.

### 6.4 Company sınıfı ve çalışma

Slayttaki `Company` kodu (ekrandan, 00:45:00):

```java
package nyp05;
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

Adım adım:

1. `new Employee[3]` üç hücreli bir dizi oluşturur ve adresi `Employee[]` tipindeki `staff` değişkenine atanır. Dizi ilk oluşturulduğunda hücreler boştur, yani `null` değerindedir.
2. IS-A ilişkisi olduğu için `Employee` dizisine yalnız `Employee` değil `Manager` nesneleri de konabilir.
3. `new Manager("Manager", 8000)` ile bir `Manager` nesnesi oluşturulur; ilk argüman ad, ikincisi maaştır. Hoca önce ikinci argümanı bonus diye okudu, sonra düzeltip maaş olduğunu söyledi. Adres `Manager` tipindeki `boss` değişkenine atanır.
4. `boss.setBonus(2500)` ile bu nesnenin bonusu ayarlanır.
5. `staff[0] = boss;` ile dizinin ilk hücresi bu `Manager` nesnesini gösterir. Nesne bir `Manager` olsa da tipi olarak `Employee` kullanılabildiği için bu atama geçerlidir.
6. İki `Employee` nesnesi oluşturulur ve ikinci ve üçüncü hücrelere atanır.
7. for-each döngüsü her turda dizinin bir hücresini yerel `author` değişkenine atar ve döngü gövdesini çalıştırır; gövdede `getName()` ve `getSalary()` çağrılır.

Hem `Manager` hem `Employee` sınıfında `getSalary` olduğu için birinci hücrede `Manager.getSalary()`, diğer hücrelerde `Employee.getSalary()` çalışır. Aynı tipteki nesnelerin farklı davranması, yani çok biçimlilik budur. Ajanın kodu derleyip çalıştırdığı çıktı:

```text
Manager 10500
Employee1 7500
Employee2 7000
```

İlk satırda 8000 + 2500 = 10500 yazılır.

### 6.5 Sıralama diyagramı

Hoca `main` metodunun sıralama diyagramını da gösterdi. Yalnız `main` metodu olan Java programları çalıştırılabilir; JVM `Company` sınıfı çalıştırılınca `main` metodunu çağırır. Diyagramdaki sıra şöyledir: `Employee` tipinde 3 boyutlu dizi oluşturulur; bir `Manager` nesnesi oluşturulur; bonus değeri ayarlanır; nesne dizinin ilk hücresine atanır; sonra iki `Employee` nesnesi oluşturulup ikinci ve üçüncü hücrelere atanır; son olarak for-each döngüsü içinde `getName` ve `getSalary` çağrılır.

İki gösterim ayrıca hatırlanmalıdır:

- Bir nesnenin dizi hücresine atanması diyagramda ayrı bir sözdizimiyle gösterilir.
- Döngü içinde birçok kez çağrılan metotların önüne yıldız (`*`) işareti konur.

<!-- BELİRSİZ: Sıralama diyagramı karelerde görünmedi; dizi hücresine atamanın tam gösterimi doğrulanamadı. -->

## 7. Overloading ile Overriding Farkı

Slayttaki karşılaştırma (ekrandan, 00:50:00):

- **Override:** devralınan metodun gövdesini değiştirmek. Overriding kalıtımla yakından ilgilidir; yalnız kalıtım ilişkisiyle yapılabilir.
- **Overload:** aynı adlı ama farklı parametreli birden çok metoda sahip olmak. Overloading kalıtımla ilgili değildir.
- Overriding örneği: `Manager` sınıfındaki `getSalary` metodu.
- Overloading örneği: `Manager` sınıfına aşağıdaki yapıcı eklenirse sınıfın iki yapıcısı olur.

```java
public Manager( String name, int salary, int bonus ) {
        super( name, salary );
        this.bonus = bonus;
}
```

Slaytta bir de şu not vardır: "Üst sınıfın private metotları alt sınıflarda override edilebilir; ancak çocuk sınıf, metodun özgün sürümüne `super` dahil hiçbir yolla erişemez."

> **Ders sonrası not:** Slayttaki bu ifade tam doğru değildir. Java'da `private` metotlar devralınmaz ve override edilemez; alt sınıfta aynı imzayla yazılan metot, ilgisiz yeni bir metottur (bu yüzden üzerine `@Override` yazılırsa derleme hatası verir). Slaytın asıl söylemek istediği, alt sınıfın aynı adlı bir metot tanımlayabileceği ama ebeveynin `private` sürümüne erişemeyeceğidir.

## 8. Kalıtımın Doğru Kullanımı: Hasta ve Doktor Örneği

Hoca önce yanlış, sonra doğru kalıtım kullanımını gösterdi. Problem şudur:

- Hastaların adları, kimlik numaraları, doğum tarihleri ve cep telefonu numaraları tutulmalıdır.
- Kimlik numarası, doğum tarihi ve telefon bilgisi doktorlar için de tutulmalıdır.
- Doktorların ayrıca diploma numaraları tutulmalıdır.
- Bir hastaya uygulanan tedavilerin kayıtları da tutulmalıdır.

Metinden bir genelleme-özelleştirme ilişkisi olduğu anlaşılır: bazı sınıfların ek (özel) gereksinimleri vardır, bazılarının yoktur.

**Yanlış tasarım:** `Doctor` sınıfı `Patient`'tan türetilmiş, bir `Patient`'ın da birden çok `Treatment`'ı vardır. Hasta ile tedavi arasındaki ilişki doğrudur, çünkü bir hastanın sıfır ya da daha çok tedavisi olabilir. Ama kalıtım ilişkisi yanlıştır: bir doktor bir hasta değildir.

**Doğru tasarım:** `Doctor` ve `Patient` ikisi de `Person`'dan türer. Doktor bir kişidir, hasta da bir kişidir; IS-A ilişkisi geçerlidir. Ad, kimlik numarası, telefon ve doğum tarihi `Person`'da tutulur; çocuk sınıflar bu alanları devralır. Bir hastanın sıfır ya da daha çok tedavisi olur; hoca bu ilişkinin composition olduğunu ve doğru kurulduğunu söyledi.

<!-- BELİRSİZ: Hasta-doktor UML slaytları karelerde görünmedi; sınıf ve alan adları altyazıdan aktarıldı. -->

> **Hocanın vurgusu:** UML diyagramında kalıtım görüldüğünde çocuk ile ebeveyn arasında IS-A ilişkisi olup olmadığı sorulmalıdır; yoksa kalıtım yanlıştır.

## 9. Kozmik Üst Sınıf java.lang.Object

Slayttaki bilgiler (ekrandan, 00:55:00):

- Java'da `java.lang.Object` sınıfı bütün sınıfların örtük (implicit) üst sınıfıdır. Sınıfların `Object`'ten türediği açıkça yazılmaz, ama JVM bunu bilir.
- Bu sınıfın bazı metotları kendi amaçlarımız için override edilebilir. Örnek: `public String toString()`. Bu metot nesnenin, bir insanın kolayca okuyabileceği bir metin gösterimini döndürür.
- Önceki derslerde `Car` nesneleri hakkında bilgi yazmak için kendi `introduceSelf()` metodumuz kullanılmıştı. Bunun yerine `toString()` override edilip aynı içerik oraya yazılabilirdi.
- `toString` override etmenin avantajı, nesnenin doğrudan yazdırılabilmesidir.

> **Ek bilgi (derste anlatılmadı):** `System.out.println(nesne)` çağrısı nesnenin `toString()` metodunu kendiliğinden çağırır. `toString` override edilmemişse `Object`'teki sürüm çalışır ve sınıf adı ile bir karma (hash) değerinden oluşan, `Car@1b6d3586` gibi bir metin yazılır.

## 10. Soyut Sınıflar

Aradan sonra kalıtımın ikinci yolu olan soyut sınıflara geçildi.

### 10.1 Neden soyut sınıf?

Kalıtım bir genelleme-özelleştirme ilişkisidir: üst sınıflar genel, alt sınıflar özeldir. Üst sınıfın bazı metotları o kadar geneldir ki hiçbir zaman doğrudan kullanılmaz. Bu durumda "bu metotların gövdesini neden yazalım?" sorusu ortaya çıkar.

Slayttaki örnekte soyut `PrintDriver` üst sınıfının `+ initSpooler()` ve `+ print( Document ) : {abstract}` metotları vardır; `PCL6Driver` ve `PSDriver` alt sınıfları `+ print( Document )` metodunu tanımlar (ekrandan, 01:10:00). Slayttaki açıklama şöyledir:

- Üst sınıfta yazdırma kuyruğunun (spooler) nasıl başlatılacağı bilinir, ama yazdırma sürecinin ayrıntıları bilinmez; yalnız bir yazıcının belge yazdırabildiği bilinir.
- Bu yüzden `PrintDriver` nesnelerinin bize bir yararı yoktur. Hocanın ifadesiyle, bir `PrintDriver` nesnesi oluşturup `print` metodunu çağırmanın anlamlı olduğu bir durum yoktur.
- Yine de `PrintDriver` sınıfı, spooler başlatma metodunu kodlama yükünü alt sınıfları yazanların üzerinden alır.
- Yazdırma sürecinin ayrıntıları alt sınıflarda kodlanır.
- Bu tasarım, PCL6, PS ve gelecekte çıkacak başka türdeki yazıcıların aynı bilgisayara kurulmasına izin verir; hepsine `PrintDriver` sınıfının temsil ettiği tek tip bir yolla erişilir.

### 10.2 Soyut sınıfın kuralları

Slayttaki kurallar (ekrandan, 01:00:00) ve hocanın açıklamaları:

- Soyut sınıf temel sınıf olarak kullanılır ve normal alt sınıfları için bir şablondur. Bu yüzden soyut sınıflara template (şablon) sınıf da denir: alt sınıflara hangi metotlara sahip olmaları gerektiğini söyler.
- Şimdiye kadar yazılan normal sınıflara somut (concrete) sınıf denir.
- Soyut sınıf `abstract` anahtar sözcüğüyle belirtilir.
- Soyut sınıftan nesne oluşturmak yasaktır.
- Soyut sınıfın somut alt sınıflarından nesne oluşturulabilir.
- Soyut sınıfların da somut sınıflar gibi üye alanları olabilir.
- Soyut sınıfların hem somut hem soyut metotları olabilir. Bir metoda ne yazılacağı biliniyorsa normal metot olarak yazılır; bilinmiyorsa soyut tanımlanır.
- Soyut metot yalnız tanım ve `abstract` sözcüğünden oluşur, gövdesi yoktur.
- Devralınan soyut metotların gövdeleri somut alt sınıflarda tanımlanmalıdır; aksi hâlde o alt sınıflar da soyut tanımlanmalıdır.

Hoca, bir metodun soyut tanımlanmasının alt sınıflara "aynı adlı bir metoda sahip olmalısınız" demek olduğunu vurguladı. Örnekte `print` soyut olduğu için iki alt sınıfın da `print` metodu olmak zorundadır. Bu metot bir yandan alt sınıflara bu zorunluluğu bildirir, bir yandan da gövdesiz kalır.

UML'de bir sınıf soyut tanımlanınca adının üstüne `«abstract»` yazılır; sınıfın geri kalanı aynıdır. Soyut metot ise sonuna `{abstract}` eklenerek gösterilir.

### 10.3 Soyut sınıfın kodu

Slayttaki kod (ekrandan, 01:15:00):

```java
public abstract class PrintDriver {
    public void initSpooler( ) {
       /* necessary codes*/
    }
    public abstract void print( Document doc );
}
```

```java
public class PCL6Driver extends PrintDriver {
    public void print(Document doc) {
       //necessary code is inserted here
    }
}
```

- `abstract` sözcüğü sınıf tanımında `class` sözcüğünden önce yazılır.
- `initSpooler` normal bir metottur; bu yüzden süslü parantezler içinde gövdesi vardır.
- `print` soyut metottur: `abstract` sözcüğü metot tanımında, dönüş tipinin (burada `void`) hemen önünde yer alır. Gövdesi yoktur, süslü parantez de yoktur; satır `;` ile biter.
- `PCL6Driver` normal bir sınıftır ve `extends` ile soyut sınıftan türer; kalıtımın geri kalanı normal sınıflardaki gibidir. Soyut sınıftan türediği için soyut tanımlı her metodu kendi gövdesinde tanımlamak zorundadır. `print` metodunu override eder ve normal bir metot olduğu için gövdesi vardır.

## 11. Elmas Kalıtım Sorunu

Kalıtım kurulurken dikkat edilmesi gereken bir durum elmas kalıtım sorunudur (diamond inheritance problem). Örnekte `Person` ebeveyndir; `Student` ve `Employee` `Person`'dan türer. `Person`'ın `introduceSelf` metodu vardır; `Student` ve `Employee` de bu metodu override eder.

Bir çocuk sınıfın iki ebeveyni olsun istendiğini, yani bazı özellikleri `Student`'tan bazılarını `Employee`'den devralan bir sınıf yazılmak istendiğini düşünelim. Buna izin verilseydi ve bu sınıfta `super.introduceSelf()` çağrılsaydı, iki üst sınıfın ikisinde de `introduceSelf` olduğu için JVM hangi üst sınıfın metodunu çalıştıracağını bilemezdi.

Bu yüzden kalıtımda bir sınıfın yalnız bir ebeveyni olabilir. Hocanın ifadesiyle Java, C# ve benzeri nesneye yönelik dillerde çoklu kalıtıma izin verilmez; bunun yerine arayüzler kullanılır.

> **Ders sonrası not:** Hoca "herhangi bir nesneye yönelik programlama dilinde" çoklu kalıtıma izin verilmediğini söyledi. Bu Java ve C# için doğrudur; ancak C++ ve Python gibi bazı nesneye yönelik diller sınıflar arasında çoklu kalıtıma büyük olasılıkla izin verir ve elmas sorununu kendi kurallarıyla çözer.

## 12. Soyut Sınıf Örneği: Item, Toy, Clothing, Child, Kindergarten

### 12.1 Problem ve UML

Slayttaki problem (ekrandan, 01:20:00): çocuklar için ürünler düşünülür. Her ürün her çocuğa uygun değildir:

- Oyuncakların alt yaş sınırı vardır ve genellikle yıl olarak ölçülür.
- Giysilerin hem alt hem üst yaş sınırı vardır ve genellikle ay olarak ölçülür.

"Bu durumu nasıl modellemeliyiz?" sorusunun cevabı olan diyagram:

| Sınıf | Üye alanlar | Metotlar |
|---|---|---|
| `«Abstract» Item` | `- barcode, description : String` | `+ Item( barcode, description : String )`, `+ getBarcode( ) : String`, `+ getDescription( ) : String`, `+ isSuitable( aChild: Child ) : boolean {abstract}` |
| `Toy` (Item'dan türer) | `- minAgeLimit : int` | — |
| `Clothing` (Item'dan türer) | `- minMonthLimit, maxMonthLimit : int` | — |
| `Child` | `- name : final String`, `- ageInMonths : int` | — |
| `KinderGarten` | — | `+ addChild( Child ) : boolean`, `+ findOldestChild( ) : Child` |

İlişkiler:

- `Item` → `Child`: kesikli ok (bağımlılık).
- `KinderGarten` → `Child`: düz ok, `KinderGarten` tarafında `1`, `Child` tarafında `*` çokluğu.

Hoca diyagramı kod yazmadan önce şöyle okudu. `Item` soyut bir sınıftır; iki `String` alanı, iki parametreli bir yapıcısı, iki getter'ı ve `boolean` döndüren soyut `isSuitable` metodu vardır. `Toy` ve `Clothing` bu sınıftan türer; "oyuncak bir üründür", "giysi bir üründür" cümleleri anlamlı olduğu için bu kusursuz bir kalıtım ilişkisidir. Üst sınıf soyut olduğu ve soyut bir metodu bulunduğu için iki alt sınıfın da `isSuitable` metodu olmak zorundadır.

`Item` ile `Child` arasında bağımlılık vardır, çünkü `Child` sınıfı `Item`'ın veri üye alanlarında değil, metot kısmında (burada `isSuitable` metodunun parametresinde) geçer. Veri üye alanlarında geçseydi bu bir sahiplik ilişkisine dönüşürdü. Bir anaokulunda sıfır ya da daha çok çocuk olabilir; kodda da bir oyuncağın ya da giysinin bir çocuğa uygun olup olmadığı bulunacaktır.

### 12.2 Item sınıfı

`Item` sınıfı `abstract` anahtar sözcüğüyle tanımlanır. `barcode` ve `description` alanları `String` tipindedir; iki parametreli bir yapıcısı ve iki getter metodu vardır. Soyut sınıf olduğu için hem normal metotları hem de soyut `isSuitable` metodu vardır; soyut metodun gövdesi yoktur.

<!-- BELİRSİZ: Item sınıfının kod slaytı karelerde görünmedi; yapı UML'den ve altyazıdan aktarıldı. -->

### 12.3 Clothing sınıfı

Slayttaki kod (ekrandan, 01:25:00):

```java
package nyp06;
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

`Clothing` normal bir sınıftır ve soyut `Item`'dan türer. İki alanı ve dört parametreli bir yapıcısı vardır. Yapıcının ilk satırı üst sınıfın `Item(barcode, description)` yapıcısını çağırır; ardından kendi alanlarına değer atanır. Hoca, yapıcının amacının her zaman üye alanları ilklendirmek olduğunu tekrar hatırlattı.

`isSuitable` metodu, soyut sınıfta soyut tanımlandığı için burada bulunmak zorundadır. Metot çocuğun aylık yaşını `Child` sınıfının `getAgeInMonths()` metoduyla alır; bu yaş alt sınırdan küçük değilse ve üst sınırdan büyük değilse `true`, değilse `false` döndürür. Yani metot, bu giysinin bu çocuğa uygun olup olmadığını denetler.

> **Ders sonrası not:** Hoca anlatırken "alt sınıra eşit ya da büyük ve üst sınırdan küçük" dedi ve sınırlardan "bu oyuncak için" diye söz etti. Slayttaki kodda üst sınır karşılaştırması `<=` olduğu için üst sınır da dahildir; bu sınırlar oyuncağın değil giysinin sınırlarıdır.

### 12.4 Toy sınıfı

`Toy` da `Item`'dan türeyen normal bir sınıftır. Tek alanı `minAgeLimit`'tir ve üç parametreli bir yapıcısı vardır: yapıcının ilk satırı ebeveynin yapıcısını çağırır, ikinci satırı kendi alanını ilklendirir. `isSuitable` metodunda çocuğun aylık yaşı 12'ye bölünerek yıl olarak yaşı bulunur ve alt yaş sınırıyla karşılaştırılır; sınırdan küçük değilse `true`, değilse `false` döner.

<!-- BELİRSİZ: Toy sınıfının kod slaytı karelerde görünmedi; karşılaştırma işlecinin (>= ya da >) tam biçimi doğrulanamadı. Hoca "sınırdan büyükse" dedi. -->

### 12.5 Child sınıfı

`Child` sınıfında iki alan vardır: `ageInMonths` ve `name`. İki parametreli bir yapıcı, `name` ve `ageInMonths` için getter'lar ve `ageInMonths` için bir setter bulunur. UML'de `name` alanı `final String` olarak görünür; yani ad, nesne oluşturulduktan sonra değiştirilemez.

### 12.6 Kindergarten sınıfı

Eclipse'te gösterilen kod (ekrandan, 01:30:00):

```java
package nyp06;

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

    public Child findOldestChild( ) {
        Child oldest = children[0];
        for( int i=1; i<childCount; i++ )
            // ... (karede devamı görünmüyor)
    }
}
```

- Veri üye alanlarında `Child` tipinde bir dizi tanımlanır ama henüz oluşturulmaz. `childCount`, anaokulundaki çocuk sayısını izler.
- Yapıcı, parametre olarak gelen sayı kadar elemanlı diziyi oluşturur, adresini `children` değişkenine atar ve çocuk sayısını sıfırlar.
- `addChild` bir `Child` nesnesine referans alır. Önce çocuk sayısının dizi boyutuna eşit olup olmadığına bakılır; eşitse anaokulunda yer yoktur ve `false` döner. Gelen referans `null` ise, yani nesne yoksa yine `false` döner. `findChild` aynı adlı bir çocuk bulursa (sonuç `null` değilse) çocuk zaten anaokuludadır ve yine `false` döner. Bu durumların hiçbiri yoksa referans dizinin `childCount` indisli hücresine konur, sayaç bir artırılır ve `true` döner.
- `findChild` sıfırdan çocuk sayısına kadar klasik bir `for` döngüsüyle diziyi gezer, aranan adı her nesnenin `getName()` sonucuyla karşılaştırır; eşleşirse o çocuğun referansını, bulamazsa `null` döndürür.
- `findOldestChild` gibi başka metotlar da vardır; hoca örneğin en küçük çocuğu bulan bir `findYoungestChild` metodunun da yazılabileceğini, bunun ara sınav için iyi bir alıştırma olacağını söyledi.
- `getCapacity`, dizinin uzunluğunu döndürerek anaokulunun kapasitesini verir. `setCapacity`, kapasite büyütülmek istendiğinde ilkinden büyük yeni bir dizi oluşturur ve eski dizideki bütün nesneleri yeni diziye taşır.
- `removeChild` metodu da vardır; galeri örneğindeki `removeCar` gibi denenebilir.

<!-- BELİRSİZ: findOldestChild metodunun karşılaştırma satırından sonrası, getCapacity, setCapacity ve removeChild metotlarının kodu karelerde okunamadı. -->

Hoca, bu sınıfın önceki derslerdeki galeri (`Gallery`) örneğine benzediğini vurguladı: orada da `addCar`, `searchCar` (nesneyle ve plakayla arama) ve `removeCar` metotları vardı.

> **Hocanın vurgusu:** Sınavda bu türden sorular beklenmelidir: bir nesne dizisi oluşturmak, diziye yeni nesneler eklemek, bu nesneleri bulmak vb. Bu kodların hepsi ara sınavdan önce çalışılmalıdır.

### 12.7 Deneme programı

Eclipse'teki `Main` sınıfı (ekrandan, 01:35:00) bir çocuk, bir oyuncak ve bir giysi oluşturur, sonra `if-else` yapılarıyla metotları dener. Karedeki örnek adlar burada genel adlarla değiştirilmiştir:

```java
Child cocuk = new Child("Cocuk A", 5);          // 5 aylık
Toy lego = new Toy("123456", "Lego ...", 4);    // 4 yaş
Clothing pinny = new Clothing("86978945", "mama önlüğü", 0, 24); // 0-24 ay
if( lego.isSuitable(cocuk) )
    System.out.println("Deneme 1 hatalı");
else
    System.out.println("Deneme 1 tamam");
if( pinny.isSuitable(cocuk) )
    System.out.println("Deneme 2 tamam");
else
    System.out.println("Deneme 2 hatalı");
Kindergarten yuva = new Kindergarten(2);
if( yuva.addChild(cocuk) )
    System.out.println("Deneme 3 tamam");
else
    System.out.println("Deneme 3 hatalı");
if( yuva.findChild("COCUK A") == cocuk )
    System.out.println("Deneme 4 tamam");
else
    System.out.println("Deneme 4 hatalı");
if( yuva.findChild("Baska Cocuk") == null )
    System.out.println("Deneme 5 tamam");
else
    System.out.println("Deneme 5 hatalı");
// ... (devamı karede görünmüyor)
```

Hoca, `main` metodunda bu farklı `if-else` ifadeleriyle anaokulu sınıfının bütün metotlarının denenebileceğini söyledi ve sınavda "bu program çalıştırılırsa ekrana ne yazar?" türünden sorular sorabileceğini belirtti. Bu kısmın çözümü aşağıda Örnek Sorular bölümündedir.

## 13. Arayüzler

### 13.1 Neden arayüz?

Kalıtımda çoklu kalıtım olmadığı, yani birden çok üst sınıf olamayacağı görüldü. Ama bir alt sınıfın farklı sınıfların bakış açılarına (points of view) sahip olması gereken durumlar vardır. Bu durumlarda soyut sınıflar yerine arayüzler kullanılır.

Slayttaki örnekte (ekrandan, 01:40:00) bir `Person` sınıfının hem müşteri, hem tedarikçi, hem de arkadaş olarak bazı özelliklere sahip olması istenir. Kişinin bu özelliklerin hepsini aynı anda devralması için `Customer`, `Supplier` ve `Friend` soyut sınıf değil arayüz olarak tanımlanır.

Slayttaki bilgiler:

- Arayüzler, üyesi (alanı) olmayan soyut sınıflar gibi düşünülebilir. İstenirse yalnız `public final static` üye alanları eklenebilir.
- Arayüz, adlandırılmış bir metot topluluğudur.

Slayttaki UML ve kod:

- `«interface» Customer`: `+ buy( Good, int )`
- `«interface» Supplier`: `+ sell( Good, int )`
- `«interface» Friend`: `+ keep( Secret )`
- `Person`, üç arayüze kesikli çizgili oklarla bağlıdır.

```java
public interface Customer {
    public void buy( Good aGood, int quantity );
}
public interface Supplier {
    public void sell( Good aGood, int quantity );
}
public interface Friend {
    public void keep( Secret aSecret );
}
public class Person implements Customer,
                Supplier, Friend {
    public void buy( Good aGood, int quantity ) {
        //related code
    }
    public void sell (Good aGood, int quantity ) {
        // related code
    }
    public void keep( Secret aSecret ) {
        // related code
    }
}
```

### 13.2 Arayüzün özellikleri ve kuralları

- Arayüzde bütün metotlar soyuttur; normal metot yoktur, dolayısıyla hiçbir metodun gövdesi yoktur.
- Bütün metotlar zaten soyut olduğu için arayüzlerde `abstract` sözcüğü kullanılmaz. Sınıf tanımında `abstract` yerine `interface` sözcüğü yazılır.
- Arayüzü genişleten sınıf `extends` değil `implements` sözcüğünü kullanır. `Person implements Customer, Supplier, Friend` satırında birden çok üst tür görülür: normal bir sınıf birden çok arayüz uygulayabilir.
- Arayüzü uygulayan normal sınıf, arayüzlerdeki bütün soyut metotların gövdelerini yazmak zorundadır. Örnekte `Person`, `buy`, `sell` ve `keep` metotlarını içermek zorundadır.
- Arayüzde normal üye alanlar tanımlanamaz; yalnız `public final static` alanlar olabilir.
- Arayüzde yalnız `public` metotlar olabilir; `protected` ya da `private` metot olamaz.
- Arayüzlerin normal metotları ve yapıcıları olamaz.
- Soyut sınıftan olduğu gibi arayüzden de nesne oluşturulamaz.

Arayüzler varlıkların sorumluluklarını gruplamak için kullanılır: örnekte müşteri, tedarikçi ve arkadaş sorumlulukları metotlar olarak ayrı arayüzlerde toplanmıştır. Bir nesneye birden çok görünüş (multiple views) verilmek istendiğinde de arayüz kullanılır: `Person` sınıfından üretilen nesnelerin bir müşteri görünüşü, bir tedarikçi görünüşü ve bir arkadaş görünüşü olur. Normal ya da soyut sınıflarla çoklu kalıtım yapılamaz; arayüzlerle bir sınıf birden çok üst türü uygulayabilir.

> **Ek bilgi (derste anlatılmadı):** Java 8 ile arayüzlere `default` ve `static` gövdeli metotlar, Java 9 ile de `private` metotlar eklenebilir hâle gelmiştir. Dersteki kurallar arayüzlerin klasik (Java 7 ve öncesi) biçimini anlatır; sınavda dersteki kurallar esas alınmalıdır.

## 14. Arayüz Örneği: Ticari ve Kişisel Taşıtlar

### 14.1 UML

Örnekte iki arayüz vardır: `CommercialVehicle` (ticari taşıt) ve `PersonalVehicle` (kişisel taşıt). Araba ve motosiklet hem kişisel hem ticari taşıt olabileceği için `Car` ve `Motorcycle` iki arayüzü de uygular; `Bus` yalnız `CommercialVehicle` arayüzünü uygular.

Arayüz uygulama ilişkisinin UML gösteriminde düz ok yerine kesikli çizgili ok kullanılır; okun yönü yine üst türü, yani arayüzü gösterir.

<!-- BELİRSİZ: Taşıt örneğinin UML slaytı ve iki arayüzün kod slaytı karelerde görünmedi; metot adları altyazıdan ve Car sınıfının kodundan çıkarıldı. -->

### 14.2 Arayüzlerin kodu

Arayüz tanımında `class` ve `abstract` sözcükleri kullanılmaz, yalnız `interface` yazılır: `public interface CommercialVehicle`. Hoca soyut sınıfla farkı şöyle vurguladı: soyut sınıfta `class` sözcüğü korunur (`public abstract class ...`), arayüzde ise ne `class` ne `abstract` yazılır.

Hocanın anlatımına göre `CommercialVehicle` arayüzünde iki metot vardır; `PersonalVehicle` arayüzünde de `getPlate` ve `calculateTax` metotları vardır. Bu metotlarda `abstract` sözcüğü yoktur ve gövdeleri yoktur. `Car` sınıfının koduna bakılarak `CommercialVehicle`'ın metotlarından birinin `calculateAmortizedTax` olduğu anlaşılır.

### 14.3 Car sınıfı

Slayttaki kod (ekrandan, 01:45:00):

```java
package nyp07;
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

- `Car` normal bir sınıftır ve iki arayüzü `implements` ile uygular.
- Üç üye alanı (`plate`, `modelYear`, `engineVolume`) ve hepsini ilklendiren üç parametreli bir yapıcısı vardır.
- `calculateTax`, `PersonalVehicle` arayüzünden gelir; `Car` bu arayüzü uyguladığı için bu metodu içermek zorundadır. Kişisel taşıt vergisi, motor hacmi ile temel verginin çarpımıdır.
- `calculateAmortizedTax`, `CommercialVehicle` arayüzünden gelir. Ticari taşıtta vergi, amortisman olarak her yıl için %10 azalır. Aracın yaşı 10'dan küçükse vergi `baseTax * engineVolume * (1 - age*0.10)`, değilse `baseTax * engineVolume * 0.10` olur.
- `getPlate`, `getModelYear` ve `getEngineVolume` alanların getter metotlarıdır.

> **Hocanın vurgusu:** Arayüz kullanırken `implements` yerine `extends`, soyut sınıf kullanırken `extends` yerine `implements` yazmak gibi karışıklıklar sınavda puan kaybettirir. Kalıtımı iyi anladığınızı düşünseniz bile bu yüzden gereksiz yere puan kaybedersiniz; Java sözdiziminin bu ayrıntısı iyi bilinmelidir.

### 14.4 Bus sınıfı

`Bus` yalnız `CommercialVehicle` arayüzünü uygular. Kendi yapıcısı ve üye alanları vardır, `calculateAmortizedTax` metodunu tanımlar. Bu metotta otobüsün tonajına göre farklı bir tonaj oranı vardır; tonaj oranı ile yaş oranına göre amortismanlı vergi hesabı değişir.

<!-- BELİRSİZ: Bus sınıfının kodu karelerde görünmedi; tonaj ve yaş oranlarının değerleri aktarılamadı. -->

Hoca, böyle bir soruda verginin nasıl hesaplanacağının ayrıntılarının metinle verileceğini, öğrencinin bu metni izleyerek kendi kodunu yazabileceğini söyledi. Asıl fikir şudur: sınıfınız bir arayüzü uyguluyorsa arayüzdeki metotla aynı adlı bir metodu olmalıdır.

> **Hocanın vurgusu:** Bir arayüzü uygulayan normal sınıfta, örneğin `calculateAmortizedTax` metodu yoksa bu, arayüzlerin nasıl kullanılacağının bilinmediğini gösterir ve puan kaybettirir.

### 14.5 Deneme sınıfı

Eclipse'te gösterilen `TaxCalculationExample` sınıfının (ekrandan, 01:55:00) başındaki yorum, sınıf kodunun eksik olduğunu ve generic listeler ile map'lere geçileceği için dizilerle daha fazla uğraşmaya gerek olmadığını söyler. `main` metodunda şunlar yapılır:

- `new Bus(..., 2010, 1.6)` ile bir otobüs ve `new Car(..., 2015, 1.8)` ile bir araba oluşturulur.
- Arabanın `calculateTax(1000)` ve `calculateAmortizedTax(1000, 2017)` sonuçları yazdırılır.
- `CommercialVehicle myCar = new Car(..., 2014, 1.6);` ile bir araba, arayüz tipinde bir değişkene atanır ve `myCar.calculateAmortizedTax(1000, 2017)` sonucu yazdırılır.
- `VehicleRegistrationSystem` nesnesi oluşturup araba kaydeden satırlar yorum içine alınmıştır.

Bu kısmın sayısal sonuçları Örnek Sorular bölümünde çözülmüştür. Son çağrı, bir `Car` nesnesinin uyguladığı arayüzün tipiyle de kullanılabildiğini gösterir; yalnız o durumda yalnız arayüzde tanımlı metotlar çağrılabilir.

### 14.6 VehicleRegistrationSystem sınıfı

Slayttaki açıklamaya göre (ekrandan, 01:50:00) bir araba, otobüs ya da motosiklet nesnesinin kişisel ya da ticari taşıt olarak kaydı bir kap (container) nesnede saklanır:

| Üye alanlar | Metotlar |
|---|---|
| `- commercialVehicles[ ] : CommercialVehicle` | `+ registerCommercialVehicle( CommercialVehicle ) : boolean` |
| `- personalVehicles[ ] : PersonalVehicle` | `+ registerPersonalVehicle( PersonalVehicle ) : boolean` |
| | `+ searchCommercialVehicle( plate : String ) : CommercialVehicle` |
| | `+ searchPersonalVehicle( plate : String ) : PersonalVehicle` |
| | `+ unregisterCommercialVehicle( plate : String ) : boolean` |
| | `+ unregisterPersonalVehicle( plate : String ) : boolean` |

Slaytta "Mantık nasıl olmalı? Bunu nasıl gerçekleştirmeliyiz?" sorusu sorulur. Hoca bu sınıfın galeri örneği gibi anlaşılabileceğini söyledi: ticari ve kişisel taşıt dizileri, taşıt ekleme (kayıt), plakaya göre arama ve kayıt silme metotları vardır. Paylaşılan kodda arama ve kayıt kodları bulunur; kayıt silme ve plaka yerine nesneyle arama kodlarının öğrenci tarafından eklenmesi önerildi.

### 14.7 Arayüzler arasında kalıtım

Arayüzler başka bir arayüzden de kalıtabilir. Örneğin `CommercialVehicle` ve `PersonalVehicle` arayüzleri başka bir arayüzden türeyebilir. Bu durumda bir arayüz başka bir arayüzü `extends` ile genişletir.

> **Ek bilgi (derste anlatılmadı):** Ekranda görünen proje listesinde `nyp07` paketinde bir `Vehicle.java` dosyası da vardır; ortak `getPlate` gibi metotlar böyle bir üst arayüzde toplanabilir (örneğin `interface PersonalVehicle extends Vehicle`). Bu dosyanın içeriği derste gösterilmedi.

## 15. Arayüz mü, Soyut Sınıf mı?

Hoca dersi şu karşılaştırmayla bağladı:

- **Çoklu görünüş:** Java ve benzeri diller çoklu kalıtımı desteklemez; her sınıf yalnız bir sınıfı genişletir. Bir nesneye birden çok görünüş verilmek isteniyorsa arayüz kullanılır.
- **Varsayılan gövde:** Üst sınıfta çok sayıda metot varsa soyut sınıf daha yararlıdır, çünkü bu metotların bazılarına üst sınıfta varsayılan bir gerçekleme (default implementation) verilebilir. Arayüzde üst türde metot gerçeklenemez.
- **Değişen temel sınıf:** Temel sınıf sürekli değişiyorsa arayüzler sorun çıkarabilir. Arayüze yeni bir metot eklemek, onu uygulayan bütün sınıfların değiştirilmesini gerektirir. Soyut sınıfa ise gövdeli normal bir metot eklenebilir; alt sınıflar yalnız soyut metotları gerçeklemek zorunda olduğu için değişiklik gerekmez, yalnız yeni metodu gerçekten kullanacak sınıflar değiştirilir.
- **İlişkinin anlamı:** Soyut sınıf ve kalıtımla "A bir B'dir" (IS-A) denir. Arayüzle "A şunu yapabilir" (is capable of) denir: kişi müşteri olabilir, tedarikçi olabilir, arkadaş olabilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): `Person` ve ondan türeyen `Student`, `Employee`, `Retired` sınıflarının hepsi `introduceSelf()` metodunu override ediyor. `Person` tipinde bir dizide bu dört sınıfın nesneleri karışık olarak bulunuyor. Dizinin bütün elemanları için `introduceSelf()` çalıştırılırsa ne olur? Override edilmiş bir metodun üst sınıftaki önceki sürümüne erişmek gerekirse ne yapılmalıdır?

> **Çözüm (derste verildi):** Her nesne için, nesnenin gerçek sınıfındaki `introduceSelf()` sürümü çalışma zamanında seçilip çalıştırılır; bu mekanizmaya çok biçimlilik denir. Üst sınıftaki sürüme `super.introduceSelf()` ile erişilir.

**Soru 2** (ekrandan, 00:45:00): Bölüm 6.4'teki `Company.main` metodu çalıştırılırsa ne yazılır? Slaytta ayrıca "for döngüsünün sözdizimini fark ettiniz mi?" diye sorulur.

> **Çözüm:** Döngü bir for-each döngüsüdür (`for( Employee author : staff )`): her turda dizinin sıradaki hücresi `author` değişkenine atanır. İlk hücredeki `Manager` için override edilmiş `getSalary()` çalışır. Çıktı:
>
> ```text
> Manager 10500
> Employee1 7500
> Employee2 7000
> ```
>
> (Çıktı ajanın derleyip çalıştırmasıyla doğrulandı; `Manager` yapıcısının gövdesi kareden doğrulanamadığı için `bonus` başlangıç değeri 0 kabul edildi, `setBonus(2500)` çağrısı bu değeri zaten değiştirir.)

**Soru 3** (ekrandan, 01:20:00): Oyuncakların yalnız alt yaş sınırı (yıl), giysilerin alt ve üst yaş sınırı (ay) vardır. Her ürün her çocuğa uygun değildir. Bu durum nasıl modellenmelidir?

> **Çözüm (derste verildi):** Soyut bir `Item` sınıfı (`barcode`, `description`, soyut `isSuitable(Child) : boolean`) tanımlanır; `Toy` (`minAgeLimit`) ve `Clothing` (`minMonthLimit`, `maxMonthLimit`) bu sınıftan türer ve `isSuitable` metodunu kendi kuralına göre gerçekler. `Item`, `Child`'a bağımlıdır; bir `KinderGarten` birden çok `Child` içerir. Ayrıntılar Bölüm 12'dedir.

**Soru 4** (derste sözlü, 01:35:10; kod ekrandan, 01:35:00): Bölüm 12.7'deki deneme programı çalıştırılırsa ekrana ne yazar? (Hoca, sınavda bu türden bir soru sorulabileceğini söyledi.)

> **Çözüm (derste verilmedi):** 5 aylık çocuk için `Toy.isSuitable`: 5 / 12 = 0 (tam sayı bölmesi) ve 0, 4'ten küçük olduğu için `false` döner, `else` kolu çalışır. Giysinin sınırları 0-24 ay olduğundan `true` döner. Kapasitesi 2 olan anaokuluna çocuk eklenebilir. `findChild`, `equalsIgnoreCase` kullandığı için büyük harfle yazılan adla da aynı nesneyi bulur. Kayıtlı olmayan bir ad için `null` döner. Görünen kısmın çıktısı:
>
> ```text
> Deneme 1 tamam
> Deneme 2 tamam
> Deneme 3 tamam
> Deneme 4 tamam
> Deneme 5 tamam
> ```
>
> Sonuç, ilgili sınıflar karedeki ve slayttaki koda göre yazılıp derlenerek ve çalıştırılarak doğrulandı (`Toy.isSuitable` için `>=` karşılaştırması kabul edildi). Programın devamı karede görünmediği için çözülmedi.

**Soru 5** (ekrandan, 01:55:00): `Car` sınıfıyla 2015 model ve 1.8 motor hacimli bir araba için `calculateTax(1000)` ve `calculateAmortizedTax(1000, 2017)`, 2014 model ve 1.6 motor hacimli, `CommercialVehicle` tipli bir değişkene atanmış araba için `calculateAmortizedTax(1000, 2017)` ne döndürür?

> **Çözüm (derste verilmedi):**
>
> - `calculateTax(1000)` = 1000 × 1.8 = 1800.0
> - İlk araba için yaş = 2017 − 2015 = 2; 2 < 10 olduğundan 1000 × 1.8 × (1 − 0.2) = 1440.0
> - İkinci araba için yaş = 2017 − 2014 = 3; 1000 × 1.6 × (1 − 0.3) = 1120.0
>
> Ajanın derleyip çalıştırdığı programın çıktısı da `1800.0`, `1440.0`, `1120.0` oldu.

**Soru 6** (ekrandan, 01:50:00): `VehicleRegistrationSystem` sınıfının mantığı nasıl olmalı, nasıl gerçekleştirilmelidir? (Hoca, kayıt silme ve plaka yerine nesneyle arama metotlarının eklenmesini alıştırma olarak önerdi.)

> **Çözüm (derste verilmedi):** Yalnız hocanın tarif ettiği yapı: sınıf iki dizi ve her dizi için birer sayaç tutar; kayıt metodu dizi doluysa, nesne `null` ise ya da aynı plakalı taşıt varsa `false` döndürür, değilse taşıtı ekler. Arama, dizide `getPlate()` sonucunu aranan plakayla karşılaştırır. Kayıt silme, bulunan elemanı son elemanla yer değiştirip sayacı bir azaltarak yapılabilir. Bu tasarım `Kindergarten` sınıfındaki `addChild` ve `findChild` mantığının aynısıdır.

## Dersin Toparlaması

Bu derste nesneler arası ilişkilerin sonuncusu olan kalıtım üç biçimiyle işlendi. Normal sınıflarla kalıtımda çocuk sınıf `extends` ile ebeveynin üyelerini devralır, ebeveynin yapıcısını `super(...)` ile çağırır, metotlarını override edebilir ve ebeveynin sürümüne `super.metot()` ile erişir. Çocuk ebeveyn tipinde de kullanılabildiği için (IS-A, yerine koyulabilirlik) ebeveyn tipli bir dizide farklı sınıflardan nesneler tutulabilir ve aynı çağrı her nesnede farklı davranır: çok biçimlilik budur. Kalıtımın doğru kurulup kurulmadığı IS-A sorusuyla denetlenir.

Soyut sınıflar, gövdesi yazılamayacak kadar genel metotları olan üst sınıflar için şablon görevi görür; nesneleri oluşturulamaz ve soyut metotlar somut alt sınıflarda gerçeklenmek zorundadır. Elmas sorunu yüzünden Java'da tek ebeveyn olabildiği için bir nesneye birden çok görünüş vermek gerektiğinde arayüzler kullanılır: bütün metotları soyut ve `public` olan, `implements` ile uygulanan ve bir sınıfın birden çok kez uygulayabildiği yapılar. Soyut sınıf varsayılan gövde sağlayıp değişime karşı daha esnek kalırken, arayüz "şunu yapabilir" türünden yetenekleri ifade eder. Hoca bir sonraki derste slayttaki "Special Topics: primitive enumerations" konusundan devam edeceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
