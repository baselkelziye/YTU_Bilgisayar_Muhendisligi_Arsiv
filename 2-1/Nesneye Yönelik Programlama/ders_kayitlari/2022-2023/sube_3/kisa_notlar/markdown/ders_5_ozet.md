# Ders 5 Çalışma Özeti

## Genel Konular

- Nesneler arası ilişkilerin sonuncusu: kalıtım (inheritance)
  - Önceki derslerde association, dependency, aggregation ve composition görülmüştü. Bu derste son ilişki türü olan kalıtım işlendi.
  - Gerçek hayattaki kalıtım benzetmesi: insan, ebeveynlerinden aldığı genlerle onların bazı özelliklerini taşır. Nesneye yönelik programlamada da bir parent (üst) sınıf ve ondan türeyen child (alt) sınıf vardır.
  - Alt sınıf, üst sınıfın özelliklerini (attribute ve metotlarını) içinde barındırabilecek düzeydeyse aralarında kalıtım ilişkisi kurmak mantıklıdır.
  - Terimler: parent / child, superclass / subclass; alt sınıf için "türetilmiş sınıf" da denir. Derste parent-child terimleri kullanıldı.
  - UML gösterimi: alt sınıftan üst sınıfa çizilen, ucu üçgen olan ok. Okun gösterdiği sınıf parent sınıftır, yani okun yönü önemlidir. Slaytlarda üçgen içi boş çizilmiştir (ekrandan, 00:20:00).
- Override ve alt sınıfa yeni üye ekleme
  - Slayt: "Override — Final methods cannot be overridden", "New members can be added to sub classes" (ekrandan, 00:15:00).
  - Override: üst sınıftaki bir metodu alt sınıfta aynı adla ve aynı parametre dizisiyle yeniden tanımlamaktır; alt sınıftaki sürüm farklı bir iş yapabilir.
  - Üst sınıfta `final` tanımlanan metot alt sınıfta override edilemez.
- Kalıtım hiyerarşisi / kalıtım ağacı
  - Örnek ağaç: `Person` → `Student`, `Employee`, `Retired`; `Employee` → `Director`, `PartTime` (ekrandan, 00:20:00).
  - Ortak attribute ve metotlar (ad, soyad, doğum tarihi, kimlik numarası gibi) üst sınıfta toplanır. Alt sınıflar yalnız kendilerine özgü olanları ekler: öğrenci için öğrenci numarası, aldığı dersler, not ortalaması; çalışan için sigorta numarası, çalıştığı gün sayısı, maaş hesabı; emekli için emekli olduğu kurum, emekli maaşı gibi. Hoca bu alanların diyagramda yazmadığını, canlandırmak için kendisinin örneklediğini belirtti.
  - Avantaj: bir bilgi (örneğin ad) bir kez üst sınıfta tutulur, alt sınıflarda tekrar tanımlanmaz.
  - Biyolojik kalıtımdan farkı: canlılarda iki ebeveyn ve çaprazlama vardır; burada tek bir parent vardır ve alt sınıf onun bütün özelliklerini alır.
- Genelleştirme ve özelleştirme (generalization / specialization)
  - Ağaçta yukarıdan aşağı inildikçe özelleşme, aşağıdan yukarı çıkıldıkça genelleşme vardır. Kalıtım için en çok bu ifade kullanılır.
  - Diğer örnekler: araba → station wagon, yarış arabası, SUV; yazıcı → nokta vuruşlu, mürekkepli, lazer yazıcı. <!-- BELİRSİZ: Bu örneklerin slaytı karelerde yok; yalnız altyazıdan alındı. -->
  - Alt sınıf ancak kendine özgü ek attribute ya da metotları varsa türetilmelidir. Yoksa üst sınıfı kullanmak yeterlidir ya da başka bir ilişki (örneğin association) düşünülmelidir.
- Kalıtımın yanlış kullanımı
  - GUI butonu örneği: `GUI Button`'dan `Red`, `Yellow`, `Purple` alt sınıfları türetmek yanlıştır ("incorrect use of inheritance"). Renk butonun bir attribute'udur. Doğru modelleme: `GUI Button` sınıfında `- color : RGB` alanı ve `RGB` sınıfı (`- red, green, blue : int`) ile `1`—`1` association (ekrandan, 00:25:00).
  - Hasta–doktor örneği: doktoru hastadan türetmek yanlıştır; doktor hasta olmak zorunda değildir. İkisi de insandır; ortak özellikler bir `İnsan` sınıfında toplanır, hasta ile doktor arasındaki ilişki association olarak kurulur. <!-- BELİRSİZ: Bu örneğin slaytı karelerde yok; sınıf adları altyazıdan alındı. -->
- Kalıtım ilişkisinin değerlendirilmesi (ekrandan, 00:30:00)
  - "Inheritance is a class-level relationship that cannot be changed during runtime."
  - "Experienced object oriented modelers choose inheritance only if there is a clear gen-spec. relationship. Otherwise, association, composition or aggregation (object-level relationships) is used."
  - "Correct use of inheritance is an important part of every design pattern, a subject that must be studied by people who want to be software professionals after complete study of object orientation."
  - Tasarım kalıpları (design patterns, "dörtlü çete" kitabı) bu derste işlenmeyecek; hoca nesneye yönelik yazılım geliştirecek olanlara mutlaka incelemelerini tavsiye etti.
- Polimorfizm ve overriding
  - Slayt: `Person` sınıfında `+ introduceSelf() : String`; `Student`, `Employee`, `Retired` sınıflarının her birinde de aynı imzalı `introduceSelf()` vardır; slaytta kırmızıyla `super` yazılıdır (ekrandan, 00:35:00).
  - Alt sınıf metodu tanımlamazsa üst sınıfın metodu kalıtımla kullanılır. Tanımlarsa kendi sürümü çalışır: kişi "Merhaba, adım şu" der, öğrenci buna okulunu, çalışan çalıştığı yeri ekler. Derste alt sınıflarda aynı metodun farklı davranmasına polimorfizm dendi.
  - Üst sınıfın kurucusuna, attribute'larına ve metotlarına erişmek için `super` anahtar sözcüğü kullanılır.
- `nyp05b` örneği: `Person`, `Employee`, `Manager`, `Company`
  - UML (ekrandan, 00:35:00): `Person` (`- name : String`, `+ Person(String)`, `+ getName() : String`); `Employee` `Person`'dan türer (`- salary : int`, `+ Employee(name: String, salary: int)`, `+ getSalary() : int`, `+ setSalary(int)`); `Manager` `Employee`'den türer (`- bonus : int`, `+ Manager(name: String, salary: int)`, `+ setBonus(int)`, `+ getSalary() : int`); `Company` (`+ main(String[])`) `Employee` ve `Manager`'a dependency ile bağlıdır.
  - UML'i okuma: `Person`'da yalnız getter olması adın sonradan değiştirilemeyeceğini, `Employee`'de setter olması maaşın değişebileceğini gösterir. Sınavda sınıflar madde madde değil bir hikaye olarak anlatılır; hangi metodun yazılıp hangisinin yazılmayacağı bu anlatımdan çıkarılmalıdır.
  - `Employee`'nin kaç attribute'u var? Cevap 2: kendi `salary` alanı ve kalıtımla gelen `name`.
  - Java'da kalıtım `extends` ile yazılır: `public class Employee extends Person`. `Manager extends Employee` yazmak yeterlidir; `Person`'un üyeleri zincirle gelir.
  - `Employee` kurucusu: `super(name); this.salary = salary;` (ekrandan, 00:40:00). `super(...)` içine virgülle birden fazla argüman verilebilir.
  - `Manager` kurucusu: `super(name, salary); bonus = 0;`. `getSalary()` override edilir: `return super.getSalary() + bonus;` (ekrandan, 00:45:00). Bonus private olduğu ve getter'ı olmadığı için maaşa eklenerek dışarı yansır.
  - `Company.main`: `Employee[] staff = new Employee[3];` dizisinin ilk elemanına `Manager` nesnesi konur. Daha özel bir nesne, daha genel tipte bir diziye yerleştirilebilir. For-each içinde `instanceof Manager` ile kontrol edilip yöneticilerin başına `***` yazılır (ekrandan, 00:50:00).
  - Çıktı: yöneticinin maaşı 8000 + 2500 bonus = 10500 olarak yazılır; çünkü çağrılan `getSalary()` `Manager`'ın override ettiği sürümdür.
- `toString` ve dinamik bağlama
  - `toString` override edildiğinde `System.out.println(nesne)` ile `System.out.println(nesne.toString())` aynı sonucu verir.
  - Dizi tipi `Person[]` yapılıp her elemanda `toString` çağrıldığında, değişken tipi `Person` olsa bile nesnenin gerçek sınıfının `toString`'i çalışır: yönetici "Merhaba ben bir yöneticiyim..." der (ekrandan, 00:55:00).
  - Bir sınıfın kendi `toString`'i yoksa en yakın üst sınıfınki kullanılır. `Employee`'nin `toString`'i kaldırılınca çalışan nesnesi `Person`'un mesajını yazdı.
  - Öğrenci sorusu: alt sınıfın `toString`'i üst sınıfın metnine ekleme yapabilir mi? Evet: `super.toString() + ...` ile üst sınıfın sonucu alınıp devamı eklenir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Okun yönü
  - Kalıtım okunun gösterdiği sınıf parent'tır. Ok rastgele konursa ilişki yanlış okunur.
- Kalıtım yalnız açık bir genelleştirme–özelleştirme varsa kullanılmalı
  - Hasta–doktor örneği sınav ve ödevlerde sık yapılan bir hatadır. Doktor hastadan türetilirse hastanın bütün attribute'larını taşımak zorunda kalır. Renk gibi bir özellik için alt sınıf türetmek de kalıtımın en yanlış kullanımlarındandır.
- UML'den kod çıkarmak
  - Getter/setter varlığı problem anlatımındaki kurallardan çıkarılır (adı değiştirilemez → setter yok; maaş değişebilir → setter var).
- `super` iki yerde kullanılır
  - Kurucuda üst sınıf kurucusunu çağırmak için (`super(name, salary)`) ve metotta üst sınıfın sürümünü çağırmak için (`super.getSalary()`).
- `extends Person` zinciri
  - `Manager extends Employee extends Person` gibi bir yazım gerekmez; `Employee` zaten `Person`'dan türediği için `Manager` onun üyelerini de alır.
- Genel tipte dizide özel nesne
  - `Employee[]` dizisine `Manager` konabilir. Hangi alt tipte olduğu `instanceof` ile kontrol edilebilir.
- Ders sonrası notlar
  - Hoca kalıtım okunun "içi dolu ok" olduğunu söyledi; UML'de genelleştirme oku içi boş üçgen uçludur ve slaytlarda da böyle çizilmiştir (ekrandan, 00:20:00).
  - Hoca üst sınıfta `final` tanımlanan üyelerin alt sınıfta `super` ile kullanılamayacağını söyledi. Doğrusu: `final` metot override edilemez, ama kalıtımla gelir ve `super.metot()` ile de çağrılabilir.
  - `Manager` kurucusundaki `super(name, salary)` doğrudan "iki üstteki" `name` alanına ulaşmaz; yalnız `Employee` kurucusunu çağırır, `Employee` kurucusu da `super(name)` ile `Person` kurucusunu çağırır. `name` `Person`'da `private` olduğu için alt sınıflar ona `getName()` ile erişir.

## Kısa Tekrar Notları

- Kalıtım: parent/super sınıf ↔ child/sub (türetilmiş) sınıf; UML'de alt sınıftan üst sınıfa üçgen uçlu ok.
- Override: aynı ad + aynı parametre dizisi, alt sınıfta yeniden tanım. `final` metot override edilemez.
- Alt sınıflara yeni üyeler eklenebilir; hiyerarşi bir ağaç oluşturur.
- Aşağı inince özelleşme, yukarı çıkınca genelleşme.
- Ek üye yoksa alt sınıf türetme; renk gibi özellikler attribute olur; "doktor bir hastadır" yanlıştır.
- Kalıtım sınıf düzeyindedir ve çalışma zamanında değiştirilemez; açık gen-spec yoksa association/aggregation/composition seçilir.
- Java: `class B extends A`; kurucuda `super(...)`, metotta `super.metot()`.
- `Manager.getSalary()` = `super.getSalary() + bonus` → 8000 + 2500 = 10500.
- Üst tipte değişken, alt tipte nesne: çalışan metot nesnenin gerçek sınıfınınkidir; sınıfta yoksa en yakın üst sınıfınki.
- `println(nesne)` ≡ `println(nesne.toString())`.
- `instanceof` ile nesnenin hangi alt sınıftan olduğu kontrol edilir.

## Detaylı Açıklamalar

- Kalıtımın amacı, ortak bilgiyi ve davranışı tek yerde toplamaktır. `Person` sınıfında tutulan ad bilgisi `Employee`'de ve onun alt sınıfı `Manager`'da tekrar tanımlanmaz. Alt sınıf yalnız kendine özgü olanı ekler (`Employee` için `salary`, `Manager` için `bonus`). Bu yüzden ağaçta aşağı inildikçe sınıflar daha özel, yukarı çıkıldıkça daha genel olur. Hoca bir alt sınıfın gerçekten ek üyeleri yoksa ayrı bir sınıf olarak türetilmemesi gerektiğini, ilişkinin belki association ile ifade edilmesi gerektiğini söyledi.

- Yanlış kullanım örnekleri bu ilkenin tersidir. `GUI Button`'dan `Red`, `Yellow`, `Purple` türetmek, butonun bir özelliğini (renk) sınıf hiyerarşisine taşımaktır. Doğru modelde `GUI Button` bir `color : RGB` alanı tutar ve `RGB` sınıfı (`red, green, blue : int`) ile `1`—`1` association kurulur (ekrandan, 00:25:00). Hasta–doktor örneğinde ise ok yalnız "bir ilişki var" diye konmuştur; oysa kalıtım "doktor bir hastadır" demek olur.

- `nyp05b` örneğinin kodu (ekrandan, 00:40:00 ve 00:45:00):

```java
public class Employee extends Person {
    private int salary;

    public Employee( String name, int salary ) {
        super( name );
        this.salary = salary;
    }

    public int getSalary( ) {
        return salary;
    }

    public void setSalary( int salary ) {
        this.salary = salary;
    }
}
```

```java
public class Manager extends Employee {
    private int bonus;

    public Manager( String name, int salary ) {
        super(name, salary);
        bonus = 0;
    }
    public void setBonus( int bonus ) {
        this.bonus = bonus;
    }

    public int getSalary( ) {
        return super.getSalary() + bonus;
    }
}
```

  `Manager`'da UML'de olmayan, bonusu da alan ikinci bir kurucu (`Manager(String name, int salary, int bonus)`) vardı; hoca bunu UML'de olmadığı için yoruma aldı (ekrandan, 00:45:00).

- Ana program, genel tipte bir dizide özel nesne tutmayı ve `instanceof` kontrolünü gösterir (ekrandan, 00:50:00; örnek adlar genel adlarla değiştirildi):

```java
public class Company {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        Manager boss = new Manager( "Ali", 8000 );
        boss.setBonus( 2500 );
        staff[0] = boss;
        staff[1] = new Employee( "Ayşe", 7500 );
        staff[2] = new Employee( "Can", 7000 );
        for( Employee author : staff ) {
            if( author instanceof Manager )
                System.out.print("***");
            System.out.println( author.getName() + " " + author.getSalary( ) );
        }
    }
}
```

  Çıktı (ekrandaki çıktıyla aynı; `Person` sınıfıyla birlikte `java` ile çalıştırılarak kontrol edildi):

```text
***Ali 10500
Ayşe 7500
Can 7000
```

- Ardından dizi `Person[]` yapıldı, üçüncü eleman `new Person(...)` oldu ve döngüde `[Man] ` / `[Emp] ` önekleriyle `System.out.println(author)` çağrıldı. `Person`'un `toString`'i "Merhaba ben bir insanım. Adım: ..." döndürür. `Manager`'ın `toString`'i "Merhaba ben bir yöneticiyim. Adım: ... Bonusla beraber maaşım: ..." döndürür. O anda `Employee`'nin `toString`'i yoruma alınmış olduğundan çalışan nesnesi `Person`'un metnini yazdı (ekrandan, 00:55:00). Değişkenin tipi `Person` olsa da çalışan metot nesnenin gerçek sınıfınınkidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
