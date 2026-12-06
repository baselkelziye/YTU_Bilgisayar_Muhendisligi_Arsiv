# Ders 5 Genişletilmiş Notu: Kalıtım (Inheritance), Overriding ve Polimorfizm: Person–Employee–Manager Örneği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kalıtım İlişkisine Giriş
- 2. Override ve Alt Sınıflara Yeni Üye Ekleme
- 3. Kalıtım Hiyerarşisi ve Genelleştirme–Özelleştirme
- 4. Kalıtımın Yanlış Kullanımı
- 5. Kalıtım İlişkisinin Değerlendirilmesi ve Tasarım Kalıpları
- 6. Polimorfizm ve Overriding
- 7. nyp05b Örneği: UML Diyagramını Okumak
- 8. nyp05b Örneği: Kod
- 9. toString ile Dinamik Bağlama
- Örnek Sorular

## 1. Kalıtım İlişkisine Giriş

Önceki haftalarda nesneler arasındaki ilişkilerden association (ilişkilendirme), dependency (bağımlılık), aggregation ve composition görülmüştü. Bu derste son ilişki türü olan kalıtım (inheritance) işlendi. Slaytlar "BLM2012 Nesneye Yönelik Programlama Hafta 5" başlığını taşır (ekrandan, 00:15:00).

Hoca kalıtımı gerçek dünyadan bir benzetmeyle açtı: insan, ebeveynlerinden aldığı genler sayesinde onların bazı özelliklerini taşır; buna kalıtım denir. Nesneye yönelik programlamada da benzer biçimde bir parent (üst) sınıf ve bir child (alt) sınıf vardır. Child sınıf, parent sınıfın özelliklerini içinde barındırabilecek düzeydeyse, iki sınıf arasında kalıtım ilişkisi kurmak mantıklıdır.

### 1.1 Terimler ve UML gösterimi

Kalıtım UML'de alt sınıftan üst sınıfa doğru çizilen, ucu üçgen olan bir okla gösterilir. A ile B arasındaki ilişkide okun gösterdiği A parent, B ise child sınıftır. Bu yüzden okun yönü önemlidir: okun ucundaki sınıf parent olmalıdır.

Literatürde parent yerine super (superclass), child yerine sub (subclass) da kullanılır. Bazı kaynaklar alt sınıf için "türetilmiş sınıf" der. Derste genellikle parent–child terimleri kullanıldı.

> **Ders sonrası not:** Hoca kalıtım okunu "içi dolu ok" diye tarif etti. UML'de genelleştirme (kalıtım) oku içi boş üçgen uçludur; dersteki slaytlarda da üçgenler içi boş çizilmiştir (ekrandan, 00:20:00).

Kalıtımda attribute ve metotların gizlilik seviyesi de önem kazanır. Hoca burada `private` ve `protected` seviyelerinin rol oynadığını, örneklerini ileride göreceklerini belirtti.

## 2. Override ve Alt Sınıflara Yeni Üye Ekleme

Slayttaki maddeler şunlardır (ekrandan, 00:15:00):

- Override
  - Final methods cannot be overridden.
- New members can be added to sub classes.

Override (geçersiz kılma), daha çok metotlar için kullanılan bir kavramdır: üst sınıftaki bir metot alt sınıfta aynı adla ve aynı parametre dizisiyle yeniden tanımlanabilir. Örneğin üst sınıfta bir `B` metodu varsa, alt sınıfta aynı imzalı `B` metodu yazılıp farklı işler yapacak biçimde kurgulanabilir. Buna overriding denir.

Daha önce `final` anahtar sözcüğü konuşulurken bu konuya değinilmişti: üst sınıfta `final` olarak tanımlanan bir metot alt sınıfta override edilemez.

Slaytın ikinci maddesine göre alt sınıflar yalnız üst sınıftan gelenlerle yetinmez; onlara yeni attribute ve metotlar da eklenebilir.

## 3. Kalıtım Hiyerarşisi ve Genelleştirme–Özelleştirme

### 3.1 Person ağacı

Slayttaki diyagram şu hiyerarşiyi gösterir (ekrandan, 00:20:00):

```text
Person
├── Student
├── Employee
│   ├── Director
│   └── PartTime
└── Retired
```

Slaytta bu madde "Inheritance hierarchy / Inheritance tree" olarak geçer.

Hoca diyagramı şöyle yorumladı. Bir kişinin (insanın, bireyin) herkeste ortak olan özellikleri vardır: adı, soyadı, doğum tarihi, medeni durumu, kimlik numarası, belki üzerine kayıtlı mülkler. Herkeste ortak olan attribute ve metotlar üst sınıfta, yani `Person`'da toplanmalıdır.

Aşağıya inildikçe sınıflar özelleşir:

- `Student`: öğrenci numarası, aldığı dersler, geçtiği dersler, not ortalaması gibi her insanda bulunmayan alanlar ve öğrenciye özgü metotlar.
- `Employee`: insanın bütün özelliklerine ek olarak sigorta numarası, o ay kaç gün çalıştığı, kaç gün raporlu ya da izinli olduğu ve buna göre yapılacak maaş hesabı, terfi bilgisi gibi alanlar.
- `Retired`: kaç yıl çalışıp emekli olduğu, en son çalıştığı kurum, hangi meslekten emekli olduğu, emekli maaşı gibi alanlar.

Hoca bu alanların UML diyagramında yazmadığını, konunun gözde canlanması için kendisinin örneklediğini özellikle belirtti.

Kalıtım ilişkisi mantık götürdüğü yere kadar ağaç biçiminde sürer. `Employee`'den `Director` (yönetici) ve `PartTime` (yarı zamanlı çalışan) türetilmiştir. Öğrenci için de üniversite öğrencisi, ilkokul öğrencisi, yabancı uyruklu öğrenci gibi alt sınıflar türetilebilir. Yönetici de, tam zamanlı da, yarı zamanlı da olsa hepsi şirketin çalışanıdır, çalışanın özelliklerini ve metotlarını taşır. Bunlara ek olarak yarı zamanlı çalışanın tuttuğu bilgiler ve yapabildiği işler yöneticininkinden farklıdır.

### 3.2 Kalıtımın avantajı

Örneğin yarı zamanlı bir çalışanın adı tutulmak isteniyor. Bu bilgiyi `PartTime` sınıfında tekrar tutmaya gerek yoktur; `Employee`'de tutulabilir. `Employee` de `Person`'dan türediği için ad aslında en üstte, bir kez tutulur. Üst sınıflarda yapılan işlerin alt sınıflarda tekrar yazılmasına gerek kalmaz.

### 3.3 Biyolojik kalıtımla fark

Biyolojik kalıtımda iki ebeveyn vardır ve çaprazlama (crossover) söz konusudur; çocuk ebeveynlerden birinin bütün özelliklerini almaz. Burada ise tek bir parent vardır ve alt sınıf onun bütün özelliklerini kalıtımla alır. Hoca bunu, sanki yalnız anneden ya da yalnız babadan türeyip onun bütün özelliklerini taşımak gibi düşünmeyi önerdi.

### 3.4 Genelleştirme ve özelleştirme

En kaba tabirle bu ilişkiye genelleştirme–özelleştirme (generalization–specialization) ilişkisi denir. Ağaçta yukarıdan aşağıya inerken özelleşme, aşağıdan yukarıya çıkarken genelleşme vardır. Kalıtım için en sık kullanılan ifade budur.

Hoca iki örnek daha verdi: <!-- BELİRSİZ: Bu örneklerin slaytı karelerde yok; içerik yalnız altyazıdan alındı. -->

- Araba: bütün arabalarda ortak attribute ve metotlar `Araba` sınıfında tutulur. Ondan station wagon (arkası daha büyük bagajlı araçlar), yarış arabası ve SUV (slaytta marka adıyla yazılmış; yerden yüksek araçlar) türetilir.
- Yazıcı: nokta vuruşlu, mürekkepli ve lazer yazıcıların her birinin kendine ait özellikleri vardır (birinin kartuşu, birinin toneri olur, yazma hızları farklıdır).

Ne zaman türetmeli? Türetilen alt sınıfların kendilerine ait ek attribute ve metotları varsa. Yoksa, yani alt sınıflar yalnız ayrı birer sınıf adı olarak kalacaksa, üst sınıfın attribute ve metotlarını kullanmak yeter. Böyle bir durumda kalıtım kullanılıp kullanılmaması gerektiği düşünülmeli; belki ilişki association ile ifade edilmeli ve bu kadar çok sınıf tanımlanmamalıdır.

Özetle: üst sınıfta genelleştirilebilir bilgiler, alt sınıflara indikçe o sınıfa özgü bilgiler bulunur.

## 4. Kalıtımın Yanlış Kullanımı

### 4.1 GUI butonu ve renkler

Slaytın başlığı "Misuse of Inheritance"tır (ekrandan, 00:25:00). Solda yanlış model ("incorrect use of inheritance"): `GUI Button` sınıfından `Red`, `Yellow` ve `Purple` alt sınıfları türetilmiştir. Sağda doğru model ("correct modeling"):

| Sınıf | Attribute |
|---|---|
| `GUI Button` | `- color : RGB` |
| `RGB` | `- red, green, blue : int` |

İki sınıf arasında `GUI Button` → `RGB` yönünde `1`—`1` çokluklu bir association vardır.

Bir GUI butonunun eylemleri (action), üzerine gelindiğinde gösterilecek yazı gibi buton olmaya özgü özellikleri vardır. Butonları kırmızı, sarı, mor diye alt sınıflara ayırmak hiç mantıklı değildir; renk kalıtımla gelen bir şey değil, butonun bir attribute'udur. Renk bir sınıf olarak modellenecekse ayrı bir `RGB` sınıfı oluşturulur ve butonla association kurulur. Hoca bunu kalıtımın en yanlış kullanım örneklerinden biri olarak gösterdi.

### 4.2 Hasta ve doktor

<!-- BELİRSİZ: Bu örneğin slaytı karelerde yok; sınıf adları ve çizim altyazıdan alındı. -->

Slaytta bir hasta ve bir doktor sınıfı vardır ve doktor hastadan türetilmiş gibi çizilmiştir. Hoca bunun sınavlarda ve ödevlerde çok sık yapılan bir hata olduğunu söyledi: öğrenciler iki sınıfın arasına ok koyunca bunun kalıtım olduğunu sanıyor, ama ok doğru konmalıdır.

Doktor hastadan türetilirse hastanın bütün attribute'larını kendi içinde barındırmak zorunda kalır. Oysa doktor hasta olmak zorunda değildir. Hasta da doktor da aslında insandır. Bu yüzden bir `İnsan` sınıfı olur; hastanın ve doktorun ek özellikleri varsa onlar kendi sınıflarında tutulur. Hasta ile doktor arasındaki ilişki ise association ile gösterilir. Slayttaki bir sembol kalıtımı, diğeri association'ı gösterir.

## 5. Kalıtım İlişkisinin Değerlendirilmesi ve Tasarım Kalıpları

Slayttaki "Evaluation of inheritance relationship" maddeleri şunlardır (ekrandan, 00:30:00):

- Inheritance is a class-level relationship that cannot be changed during runtime.
- Experienced object oriented modelers choose inheritance only if there is a clear gen-spec. relationship. Otherwise, association, composition or aggregation (object-level relationships) is used.
- Correct use of inheritance is an important part of every design pattern, a subject that must be studied by people who want to be software professionals after complete study of object orientation.

Hoca maddeleri şöyle açıkladı. Kalıtım sınıf düzeyinde bir ilişkidir; program çalışırken (runtime) bu ilişkiye müdahale edip onu değiştirmek mümkün değildir. Deneyimli nesneye yönelik programcılar ancak açıkça görülen, kolayca anlaşılan bir genelleştirme–özelleştirme varsa kalıtımı kullanır; yoksa association, composition, aggregation ya da dependency gibi ilişkileri tercih eder. "Kişiden çalışan" ya da "kişiden öğrenci" türetmek gibi durumlarda bu ayrım kendiliğinden anlaşılır. Hoca bu ayrımın derste örnekler yapıldıkça daha iyi oturacağını söyledi.

Tasarım kalıpları (design patterns), "dörtlü çete" (Gang of Four) olarak bilinen yazarların ortaya koyduğu hazır tasarım çözümleridir. Bir programa tasarım oturtmak isteyen kişi bu kalıplardan birini kullanabilir ve ihtiyacını büyük ölçüde karşılayabilir. Özellikle tasarım kalıplarıyla çalışılacaksa kalıtımın doğru kullanımı çok önemlidir. Tasarım kalıpları bu derste işlenmeyecek bir konudur; ancak hoca nesneye yönelik yazılım geliştirecek olanlara bu kalıpları mutlaka incelemelerini tavsiye etti.

## 6. Polimorfizm ve Overriding

Slaytın başlığı "POLYMORPHISM and OVERRIDING"dir. Sol diyagramda `Person` sınıfında `+ introduceSelf() : String` metodu vardır. Ondan türeyen `Student`, `Employee` ve `Retired` sınıflarının her birinde de `+ introduceSelf() : String` yer alır. Diyagramın altında kırmızıyla `super` yazılıdır (ekrandan, 00:35:00).

Alt sınıf, üst sınıftaki `introduceSelf()` ile aynı ada ve aynı parametre dizisine sahip bir metot tanımlayabilir. Tanımlamazsa üst sınıfın metodu kalıtımla kullanılır: `introduceSelf()` çağrıldığında doğrudan üst sınıftaki çalışır. Tanımlarsa metodun içinde yapılan iş değişebilir. Bir kişi kendini tanıtırken "Merhaba, benim adım şu" der. Öğrenci "Merhaba, benim adım şu, şu okulda öğrenciyim" der. Çalışan çalıştığı şirketi, emekli de kaç yıl hangi kurumda çalıştığını ekleyebilir.

Bir sınıf (örneğin `Employee`) bu metodu tanımlamasa da `Person`'un `introduceSelf()`'ini kalıtım sayesinde kullanabilir. Metot aynı işi yapacaksa yeniden tanımlamaya gerek yoktur; kalıtımın amacı da budur. Farklı iş yapacaksa yeniden tanımlanır. Derste alt sınıflarda aynı metodun bu şekilde farklı davranmasına polimorfizm (çok biçimlilik) dendi.

> **Ek bilgi (derste anlatılmadı):** Override, polimorfizmi mümkün kılan mekanizmadır. Polimorfizmin asıl anlamı, üst sınıf tipindeki bir değişken üzerinden yapılan çağrının, çalışma zamanında nesnenin gerçek sınıfına göre farklı metoda bağlanmasıdır (dinamik bağlama). Bölüm 9'daki `toString` denemesi bunun bir örneğidir.

Üst sınıfın attribute, kurucu ve metotları kullanılacaksa bu `super` ile yapılır. Hoca önceki derslerde IDE'nin ürettiği kurucularda `super` satırlarını sildiğini, bu derste `super`'i de kullanacaklarını söyledi.

## 7. nyp05b Örneği: UML Diyagramını Okumak

Slaytın sağındaki diyagram (ekrandan, 00:35:00):

| Sınıf | Attribute | Metotlar | İlişki |
|---|---|---|---|
| `Person` | `- name : String` | `+ Person( String )`, `+ getName( ) : String` | — |
| `Employee` | `- salary : int` | `+ Employee( name: String, salary: int )`, `+ getSalary( ) : int`, `+ setSalary( int )` | `Person`'dan türer |
| `Manager` | `- bonus : int` | `+ Manager( name: String, salary: int )`, `+ setBonus( int )`, `+ getSalary( ) : int` | `Employee`'den türer |
| `Company` | — | `+ main( String[] )` | `Employee` ve `Manager`'a dependency (kesikli ok) |

### 7.1 Person

`Person`'un `String` tipinde bir `name` attribute'u vardır. Kurucusu yalnız adı alır. Yalnız `getName` vardır, setter yazılmamıştır.

Hoca burada sınav sorularının nasıl kurulduğuna dair bir uyarı yaptı. Sınavda "Person sınıfı oluşturun, `String` tipinde `name` olsun, kurucu yalnız adı alsın, yalnız getter yazın" gibi madde madde söylenmez; bir hikaye anlatılır. Örneğin "bir kişi oluşturulurken adı belirlenir ve daha sonra değiştirilmesine izin verilmez" denirse bu "setter koyma" demektir. "Kişinin adı gerektiğinde öğrenilebilmelidir" denirse bu "getter yaz" demektir. Hangi metotların tanımlanıp hangilerinin tanımlanmayacağı anlatımın akışından çıkarılmalıdır.

### 7.2 Employee

`Employee`, `Person`'dan kalıtımla türetilmiştir. Kendine ait `int` tipinde `salary` attribute'u vardır. Kurucusu hem üst sınıftan gelen `name`'i hem de `salary`'yi parametre olarak alır.

Bu kez tersinden, UML'den hikayeye gidildi: `setSalary` olduğuna göre kişinin maaşı değişebilir. Başlangıçta belli bir değerde olan maaş, zamlarla sonradan değişebilir. `getSalary` ise maaşın ne kadar olduğunun öğrenilmek istendiğini gösterir.

### 7.3 Manager

`Manager`, `Employee`'den türetilmiştir. Kendine özgü yalnız `bonus` attribute'u vardır; üst sınıflardaki `salary` ve `name` de kalıtım ilişkisi sayesinde bu sınıfta bulunur. Kurucusu, `Person`'dan gelen adı ve `Employee`'den gelen maaşı alır.

Hoca diyagramdan bir çıkarım yaptı: `bonus` set edilebiliyor ama getter'ı yok. Kurucuda da kullanılmıyor. `bonus` `private` olduğu için başka sınıflar ona erişemez. Değeri bir yerde dışarı yansımazsa onu set etmenin anlamı olmaz. Demek ki bonus büyük olasılıkla `getSalary`'nin içinde maaşa ekleniyordur. `Manager`'da `getSalary`'nin yeniden yazılmış olması da bunu destekler. Kodda bunun doğru olduğu görüldü (Bölüm 8.3).

### 7.4 Company

`Company` dördüncü sınıftır ve yalnız `main` metodu vardır. `Employee` ve `Manager` ile dependency ilişkisi vardır. Hoca diyagramda gösterilmese de `Person` ile de bir ilişki kurulabileceğini söyledi.

## 8. nyp05b Örneği: Kod

Hoca kodu baştan yazmadı; Eclipse'te hazır kodun üzerinden geçti. Gerekirse sonraki hafta kodun baştan birlikte yazılabileceğini de söyledi.

### 8.1 Person

`Person` UML'e bakılarak yazılmıştır: `String` tipinde `name`, yalnız adı alan bir kurucu ve bir getter. Hoca sonradan göstermek için bir `toString` metodu eklediğini, şimdilik onun yokmuş gibi düşünülmesini söyledi. <!-- BELİRSİZ: Person.java'nın kodunu gösteren kare yok; yapısı altyazıdan ve UML'den, toString metni ise 00:55:00 karesindeki çıktıdan alındı. -->

```java
public class Person {
    private String name;

    public Person( String name ) {
        this.name = name;
    }

    public String getName( ) {
        return name;
    }

    public String toString() {
        return "Merhaba ben bir insanım. Adım: " + name;
    }
}
```

### 8.2 Employee ve extends

UML'de kalıtım okla gösterilir. Java'da ise `extends` anahtar sözcüğüyle yazılır: `Employee`, `Person`'dan extend edilir. Bu yazılmazsa üst sınıftan gelen attribute ve metotlar kullanılamaz; yazıldıktan sonra kullanılabilir hale gelir.

`Employee.java` (ekrandan, 00:40:00):

```java
package nyp05b;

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

    /*public String toString() {
        return "Merhaba ben bir çalışanım. Adım: " + getName() + ". Maaşım: " + getSalary();
    }*/
}
```

Kurucu iki parametre alır ve ikisini de set etmelidir. `super( name )` satırında `super` ilk kez kullanılır: alınan `name`, süper sınıfın (parent'ın) kurucusuna verilir ve üst sınıfın `name`'ine yerleşir. `salary` ise `this.salary = salary;` ile set edilir.

`super`'e tek bir argüman verilebileceği sanılmamalıdır. Üst sınıfın kurucusu ad, kimlik numarası, doğum tarihi gibi birden fazla parametre alsaydı, hepsi `super(...)` içine virgülle ayrılarak verilebilirdi. `super` anahtar sözcüğü farklı yerlerde kullanılır; önemli kullanım alanlarından biri kalıtımdır.

### 8.3 Manager ve super.getSalary()

`Manager.java` (ekrandan, 00:45:00):

```java
package nyp05b;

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

    public Manager( String name, int salary, int bonus ) {
        super( name, salary );
        this.bonus = bonus;
    }
    ...
}
```

Hoca burada bir yanılgıya dikkat çekti: `public class Manager extends Employee extends Person` gibi bir yazıma gerek yoktur. `Employee` zaten `Person`'dan türetildiği için `Manager` doğrudan `Employee`'den türetilebilir ve `Employee`'nin kalıtımla aldığı üyeleri de kullanabilir.

Kurucu `name` ve `salary` alır ve ikisi `super(name, salary)` ile virgülle ayrılarak üst sınıfa verilir. Hoca, `salary`'nin hemen üstteki sınıfın, `name`'in ise iki üstteki sınıfın attribute'u olduğunu vurguladı. Ayrıca kurucuda `bonus = 0;` yapılır. Bonus parametre olarak alınmasa da kurucuda set edildiği için aslında üç değeri de set eden bir kurucu vardır.

> **Ders sonrası not:** Hoca `super`'in "yukarı doğru gidebildiği yere kadar gidip alanı nerede bulursa onu kullandığını" söyledi. Daha doğrusu: `super(name, salary)` yalnız bir üstteki `Employee` kurucusunu çağırır; `Employee` kurucusu da `super(name)` ile `Person` kurucusunu çağırır. Böylece `name` zincirleme olarak `Person`'a ulaşır. `name` `Person`'da `private` olduğu için alt sınıflar ona doğrudan değil `getName()` ile erişir.

`getSalary()` metodunda dikkat edilecek önemli bir nokta vardır: `Manager`'da `salary` diye bir attribute yoktur. Metot, `super.getSalary()` ile bir üst sınıfın (`Employee`) `getSalary` metodunu çağırır ve sonuca `bonus`'u ekler. Hoca sözlü bir örnek verdi: maaş 10.000 lira ve bonus 2.000 lira ise metot 12.000 döndürür. Yani `super` yalnız kurucuda attribute'ları set ederken değil, metot çağırırken de kullanılır.

> **Hocanın vurgusu:** `super` ile hem üst sınıfın kurucusu hem de üst sınıfın metotları çağrılabilir; bu kullanıma dikkat edilmelidir.

Hoca ayrıca üst sınıfta `final` tanımlanmış üyelerin alt sınıfta `super` ile kullanılamayacağını söyledi.

> **Ders sonrası not:** `final` bir metot alt sınıfta override edilemez, ancak kalıtımla gelir; alt sınıfta doğrudan ya da `super.metot()` ile çağrılabilir. Engellenen şey yeniden tanımlamadır, çağırmak değildir.

Dosyanın sonunda UML'de olmayan, bonusu da parametre olarak alan ikinci bir kurucu vardı. Hoca UML'de bulunmadığı için olmasının da olmamasının da sorun olmadığını söyleyip bu kurucuyu yorum satırına aldı ve Eclipse'te bir bloğun nasıl yoruma alındığını gösterdi.

### 8.4 Company ve ana program

`Company.java` (ekrandan, 00:50:00; örnek verilerdeki adlar genel adlarla değiştirildi):

```java
package nyp05b;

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
            //System.out.println(author);
        }
    }
}
```

Program akışı `main`'den başlar. Her elemanı `Employee` olan, `staff` adlı üç elemanlı bir dizi tanımlanır. `Manager` tipinde bir `boss` nesnesi adı ve maaşıyla oluşturulur, sonra bonusu 2500 olarak set edilir. Hoca, yorumdaki ikinci kurucuyla aynı işin `new Manager(..., 8000, 2500)` biçiminde tek satırda da yapılabileceğini söyledi.

Ardından `boss` dizinin ilk elemanına konur. Burada dizinin tipi `Employee`, içine konan nesnenin tipi `Manager`'dır. Hoca bunu bir `int` dizisine başka tipte bir değer koymaya benzetti: iki tip birbirinden farklıdır. Ama `Manager`, `Employee`'nin özelleşmiş hali olduğu için `Employee` dizisine konabilir. Daha özel bir nesne, daha genel tipte bir diziye sorunsuz yerleştirilir. Böylece dizinin 0. elemanında bir `Manager`, 1. ve 2. elemanlarında ise `Employee` nesneleri bulunur.

Dizideki bir elemanın hangi sınıftan olduğu `instanceof` ile kontrol edilir. For-each döngüsünde her eleman `author` değişkenine atanır. `author instanceof Manager` doğruysa başına `***` yazılır, sonra adı ve maaşı yazdırılır.

Çıktı (ekrandaki çıktının adları değiştirilmiş hali; kod `Person` sınıfıyla birlikte `java` ile çalıştırılarak kontrol edildi):

```text
***Ali 10500
Ayşe 7500
Can 7000
```

Yöneticinin maaşı 8000 olarak verilmişti; ekranda 10500 görünür. Çünkü `author.getSalary()` çağrısı, `author` değişkeninin tipi `Employee` olsa da `Manager`'ın override ettiği `getSalary()`'yi çalıştırır: $8000 + 2500 = 10500$.

## 9. toString ile Dinamik Bağlama

### 9.1 toString metodu

Hoca daha sonra `Person`, `Employee` ve `Manager`'daki `toString` metotlarını açtı. `toString`, geriye `String` döndüren özel bir metottur ve override edilen bir metottur. Bir nesne doğrudan `System.out.println(nesne)` ile yazdırıldığında, sınıfta `toString` varsa onun döndürdüğü metin ekrana yazılır. Yani `println(nesne)` ile `println(nesne.toString())` arasında fark yoktur.

> **Ek bilgi (derste anlatılmadı):** `toString`, Java'da bütün sınıfların örtük üst sınıfı olan `Object` sınıfında tanımlıdır. Bir sınıfta yazılan `toString`, aslında `Object`'teki metodu override eder; hiçbir sınıfta yazılmazsa `Object`'in sınıf adı ve karma (hash) değerinden oluşan varsayılan metni kullanılır.

Üç sınıfın `toString` metinleri:

- `Person`: "Merhaba ben bir insanım. Adım: ..." (yalnız `name` attribute'u olduğu için yalnız adı söyler).
- `Employee`: "Merhaba ben bir çalışanım. Adım: ... . Maaşım: ..." (maaşı da ekler; ekrandan, 00:40:00).
- `Manager`: "Merhaba ben bir yöneticiyim. Adım: ... . Bonusla beraber maaşım: ..." (ekrandan, 00:55:00, çıktıdan). <!-- BELİRSİZ: Manager'ın toString kodu karelerde görünmüyor; metin konsol çıktısından alındı. -->

### 9.2 Diziyi Person tipine çekmek

Hoca kod üzerinde oynayarak diziyi en genel tip olan `Person`'a çekti. Dizinin üçüncü elemanı artık bir `Person` nesnesidir (onun kurucusu maaş almaz). Döngüde nesnenin türüne göre önek yazdırıldı ve nesnenin kendisi `println` ile basıldı (ekrandan, 00:55:00; adlar değiştirildi):

```java
Person[] staff = new Person[3];
Manager boss = new Manager( "Ali", 8000 );
boss.setBonus( 2500 );
staff[0] = boss;
staff[1] = new Employee( "Ayşe", 7500 );
staff[2] = new Person( "Can" );
for( Person author : staff ) {
    if( author instanceof Manager )
        System.out.print("[Man] ");
    else if( author instanceof Employee )
        System.out.print("[Emp] ");
    System.out.println(author);
}
```

O anda `Employee`'nin `toString`'i yoruma alınmış durumdaydı. Çıktı (ekrandan, 00:55:00; aynı kodla çalıştırılarak kontrol edildi):

```text
[Man] Merhaba ben bir yöneticiyim. Adım: Ali. Bonusla beraber maaşım: 10500
[Emp] Merhaba ben bir insanım. Adım: Ayşe
Merhaba ben bir insanım. Adım: Can
```

Hoca sonucu şöyle yorumladı: `author` değişkeninin tipi `Person`'dır ve `Person`'un `toString`'i çağrılıyor gibi görünür. Ancak ilk eleman için `Person`'unki değil, iki alt sınıf aşağıdaki `Manager`'ın `toString`'i çalışır. Nesnenin gerçekte hangi sınıftan olduğu ayrıca `instanceof` ile kontrol edilip ona göre farklı işler de yaptırılabilir.

### 9.3 toString'i olmayan alt sınıflar

Ardından hangi sınıfta `toString` bulunduğu değiştirilerek denendi:

- `Manager`'ın `toString`'i yoksa, `Manager` nesnesi bir üst sınıfın `toString`'ini kullanır; çünkü metot kalıtımla gelmiştir.
- `Manager`'ın `toString`'i olup `Employee`'ninki yoksa, `Employee` nesnesi kendi üst sınıfı `Person`'un `toString`'ini kullanır. Yukarıdaki çıktıda `[Emp]` öneki nesnenin çalışan olduğunu gösterir, ama yazdırılan metin `Person`'unkidir.
- `toString` yalnız en üst sınıfta tanımlıysa ve alt sınıfların hiçbirinde yoksa, bütün nesneler aynı `toString`'i kullanır.

### 9.4 Öğrenci sorusu: üst sınıfın metnine ekleme yapmak

**Soru:** Ana sınıftaki bir metodun, örneğin `toString`'in "Merhaba ben bir insanım" cümlesini alt sınıfta sıfırdan yazmak yerine, bu cümleye ek bir şey eklemek mümkün mü?

**Cevap:** Evet. Alt sınıfın `toString`'inde `super.toString()` çağrılıp sonucuna devamı eklenir. Hoca bunu `Employee`'de denedi: çıktıda çalışan nesnesi önce `Person`'un metniyle "Merhaba ben bir insanım. Adım: ..." dedi, ardından `Employee`'nin eklediği kısım geldi. Hoca, "adım şu" kısmı zaten üst sınıftan geldiği için alt sınıfın eklediği metinden adı çıkarıp yalnız "maaşım şu" gibi bir ek bırakmanın daha düzgün olacağını söyledi. Aynı şeyin `Manager`'da da yapılabileceğini belirtti. <!-- BELİRSİZ: Bu denemenin kodu karelerde görünmüyor; super.toString() + ... biçimindeki dönüş ifadesinin tam metni okunamadı. -->

Biçim olarak şuna benzer:

```java
public String toString() {
    return super.toString() + ". Maaşım: " + getSalary();
}
```

## Örnek Sorular

**Soru 1** (derste sözlü, 00:34:21): UML diyagramına göre `Employee` sınıfının kaç attribute'u vardır?

> **Çözüm:** 2. Biri kendi tanımladığı `salary`, diğeri `Person`'dan kalıtımla gelen `name`. Bu yüzden `Employee`'nin kurucusu hem `name`'i hem `salary`'yi parametre olarak alır.

**Soru 2** (derste sözlü, 00:44:10): `Manager`'ın `getSalary()` metodu `return super.getSalary() + bonus;` biçimindedir. Maaşı 10.000 lira, bonusu 2.000 lira olan bir yönetici için metot ne döndürür?

> **Çözüm:** `super.getSalary()`, `Employee`'nin `getSalary()`'sini çağırır ve 10.000 döndürür; buna bonus eklenir: $10000 + 2000 = 12000$. Ekrandaki programda ise maaş 8000, bonus 2500 olduğu için çıktıda 10500 görülür (ekrandan, 00:50:00).

**Soru 3** (ekrandan, 00:55:00): `Person[]` tipindeki diziye sırasıyla bir `Manager`, bir `Employee` ve bir `Person` nesnesi konmuştur. `Person` ve `Manager`'da `toString` tanımlı, `Employee`'de tanımlı değildir. Bölüm 9.2'deki döngü ne yazdırır?

> **Çözüm:** Her eleman için nesnenin gerçek sınıfındaki ya da yoksa en yakın üst sınıfındaki `toString` çalışır. Yönetici için `Manager`'ınki ("Merhaba ben bir yöneticiyim... Bonusla beraber maaşım: 10500"), çalışan için `Employee`'de olmadığından `Person`'unki, kişi için `Person`'unki çalışır. Önekler `instanceof` sırasına göre `[Man] `, `[Emp] ` ve boştur. Çıktı Bölüm 9.2'dekidir.

**Soru 4** (derste sözlü, 00:55:39): Alt sınıftaki `toString`, üst sınıfın döndürdüğü metne ekleme yapabilir mi?

> **Çözüm:** Evet, `return super.toString() + ...;` biçiminde üst sınıfın sonucu alınıp devamı eklenir (Bölüm 9.4).

## Dersin Toparlaması

Bu derste nesneler arası ilişkilerin sonuncusu olan kalıtım işlendi. Kalıtım, alt sınıfın üst sınıfın bütün attribute ve metotlarını aldığı, sınıf düzeyinde ve çalışma zamanında değiştirilemeyen bir genelleştirme–özelleştirme ilişkisidir. Alt sınıf ancak kendine özgü ek üyeleri varsa türetilmelidir. Renk gibi bir özelliği alt sınıflara bölmek ya da "doktor bir hastadır" demek kalıtımın yanlış kullanımına örnektir; böyle durumlarda association gibi nesne düzeyindeki ilişkiler seçilir. Override, alt sınıfın üst sınıftaki bir metodu aynı imzayla yeniden tanımlamasıdır ve `final` metotlar için yapılamaz.

`nyp05b` örneğinde Java'da kalıtımın `extends` ile yazıldığı, `super(...)` ile üst sınıf kurucusunun, `super.metot()` ile üst sınıf metodunun çağrıldığı görüldü. Genel tipte bir diziye (`Employee[]`, `Person[]`) alt sınıf nesneleri konabildiği, `instanceof` ile gerçek tipin kontrol edilebildiği ve çağrılan metodun nesnenin gerçek sınıfına göre seçildiği gösterildi. Hoca ilişkilerin oturtulduğunu, sonraki derslerde farklı konulara ve bu ilişkileri birlikte kullanan daha kapsamlı örneklere geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
