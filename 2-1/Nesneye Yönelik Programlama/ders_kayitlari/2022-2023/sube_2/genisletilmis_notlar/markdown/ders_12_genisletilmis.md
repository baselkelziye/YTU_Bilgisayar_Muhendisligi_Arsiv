# Ders 12 Genişletilmiş Notu: İç Sınıflar ve Java'da Çok İş Parçacıklı Programlamaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İç sınıflar: tanım ve kurallar
- 2. İlk örnek: private iç sınıf ve dış sınıf içinde kullanım
- 3. Public iç sınıfa başka bir sınıftan erişim
- 4. Private iç sınıfa dış sınıfın metotlarıyla erişim
- 5. İç sınıftan dış nesneye referans: Person.this
- 6. Çok görevlilik, süreçler ve iş parçacıkları
- 7. İş parçacığının yaşam döngüsü
- 8. Bir görevi ayrı iş parçacığında çalıştırmanın dört adımı
- 9. Futbol taraftarı örneği
- 10. İş parçacığı havuzları
- Örnek Sorular
- Dersin Toparlaması

## 1. İç sınıflar: tanım ve kurallar

Dersin teorik kısmı İngilizce slaytlarla ve yanda açık tutulan Eclipse ile işlendi. İlk konu iç sınıflardı (inner classes): ne oldukları, ne işe yaradıkları ve onlarla neler yapılabileceği.

İç sınıf, başka bir sınıfın içinde kodlanan sınıftır; yani iç sınıf bir dış sınıfın (outer class) içinde yer alır. Hoca iç sınıfı dış sınıfın bir **üyesi** gibi düşünmeyi önerdi. Bir sınıf kendi `private` üyelerine erişebildiğine göre, dış sınıfın üyesi sayılan iç sınıfın da dış sınıfın `private` olanlar dahil bütün üyelerine erişebilmesi anlamlıdır.

İç sınıfla yapılabilenler:

- Dış sınıfın bütün üyelerine, `private` olanlar dahil, doğrudan erişmek.
- `private` tanımlanarak aynı paketteki diğer sınıflardan gizlenmek; tıpkı `private` bir üye gibi.
- Adsız olmak. İç sınıfın sınıf adı tamamen atlanabilir. Bu kullanım çok iş parçacıklı programlama ve grafik kullanıcı arayüzü programlamada görülür; derste ağırlıkla adlı iç sınıflarla çalışıldı ve adsız olanların çok iş parçacıklı örneklerde gösterileceği söylendi.

Hocanın aktardığı kısıt: iç sınıfta `static` metot tanımlanamaz, çünkü iç sınıf bir üye gibi her zaman dış sınıfın bir nesnesine bağlıdır. Hoca `static` alan tanımlanabileceğini ama `static` metot tanımlanamayacağını, bunu da kesin hatırlamadığını belirtti.

> **Ders sonrası not:** Hocanın söylediği kural Java 15 ve öncesi için geçerlidir; o sürümlerde iç sınıfta yalnız derleme zamanı sabiti olan `static final` alanlara izin verilirdi. Java 16'dan itibaren (kayıtlar/records ile gelen değişiklik) iç sınıflarda `static` metot ve alan tanımlanabilir. Bu durum JDK 25 ile küçük bir sınıf derlenip çalıştırılarak doğrulandı.

## 2. İlk örnek: private iç sınıf ve dış sınıf içinde kullanım

Önceki derslerde `Person` sınıfından kalıtımla `Employee`, ondan da `Manager` sınıfı türetilmişti. Hoca bunun normal ve doğru yol olduğunu, burada yalnız iç sınıfları göstermek için `Employee` sınıfını `Person` sınıfının içine yazdığını söyledi.

Slayttaki kod (ekrandan, 00:15:00; örnek kişi adları genel adlarla değiştirildi):

```java
package nyp13a;
public class Person {
    private String name;
    public Person( String name ) { this.name = name; }
    @SuppressWarnings("unused")
    private class Employee { //begin inner class
        private int salary;
        public Employee( int salary ) { this.salary = salary; }
        public int getSalary() { return salary; }
        public void setSalary(int salary) { this.salary = salary; }
        public String toString( ) { return name + " " + salary; }
    } //end inner class
    public static void main( String[] args ) {
        Employee[] staff = new Employee[3];
        Person kisi;
        kisi = new Person("Ali Yılmaz");
        staff[0] = kisi.new Employee( 10000 );
        kisi = new Person("Ayşe Kaya");
        staff[1] = kisi.new Employee( 7500 );
        kisi = new Person("Mehmet Demir");
        staff[2] = kisi.new Employee( 6000 );
        for( Employee eleman: staff )
            System.out.println( eleman );
    }
}
```

Kodun açıklaması:

- Her sınıf kendi adını taşıyan `.java` dosyasında olmalıdır; bu dosya `Person.java`'dır. `Person` sınıfının tek üye alanı `name`'dir ve kurucu onu ilk değerle doldurur.
- `class Employee` tanımı `Person` sınıfının küme parantezleri içindedir. İç sınıf `private` ya da `public` tanımlanabilir ve bu seçimin farklı etkileri vardır. `private` tanımlandığında `Employee` sınıfı `Person` dışındaki bütün sınıflardan gizlenir.
- İç sınıfın kurucusunda yeni ya da garip bir şey yoktur; sıradan bir sınıfın kurucusu gibidir.
- `toString` metodundaki `name`, dış sınıfın `private` alanıdır. İç sınıf ona hiçbir ek işlem yapmadan doğrudan erişir.
- `main` içinde önce bir `Person` nesnesi yaratmak zorunludur. İç sınıf dış sınıfın bir üyesi gibi olduğundan yalnız dış sınıf türünden bir referans üzerinden yaratılabilir: `nesneReferansı.new` ve ardından iç sınıfın kurucu çağrısı.
- `for-each` döngüsünde iç sınıf adı doğrudan yazılabilir, çünkü döngü dış sınıfın kapsamı içindedir.

Eclipse'te çalıştırıldığında çıktı (ekrandan, 00:25:00; adlar değiştirildi):

```text
Ali Yılmaz 10000
Ayşe Kaya 7500
Mehmet Demir 6000
```

### 2.1 "unused" uyarısı

Hoca `@SuppressWarnings` notunu kaldırınca Eclipse, iç sınıfın `getSalary` ve `setSalary` metotlarının hiç kullanılmadığı uyarısını verdi. Bu metotlar gerçekten kullanılmıyordu, çünkü `toString` içinde alanlar doğrudan yazılmıştı. `toString` içinde `salary` yerine `getSalary()` kullanılınca bir uyarı ortadan kalktı (ekrandan, 00:25:00).

Hoca ilginç bir noktaya dikkat çekti: aynı `Employee` sınıfı ayrı, sıradan bir sınıf olarak yazılsaydı kullanılmayan metotlar için uyarı gelmezdi. Açıklaması, iç sınıfın üyelerinin dolaylı olarak dış sınıfın üyesi sayılmasıdır; dış sınıfta hiç kullanılmayan bir `private` alan tanımlamak da benzer bir uyarı verir ("The value of the field Person.x is not used"). Hoca bu uyarıyı bastırmakta sakınca görmedi; bütün uyarıları bastırmak (`"all"`) yerine yalnız `"unused"` uyarısını bastırmanın daha uygun olduğunu söyledi.

Eclipse'in içerik yardımı da iç sınıf nesnesinin `getSalary` ve `setSalary` metotlarına erişilebildiğini, diğer metotların `Object` sınıfından geldiğini gösterdi.

İç sınıf `private` olduğundan aynı paketteki sınıflar dahil bütün sınıflardan gizlidir; bu yüzden `main` metodu başka bir yere yazılamaz, `Person` sınıfının içinde kalmalıdır.

## 3. Public iç sınıfa başka bir sınıftan erişim

İkinci sürümde (`nyp13b`) iç sınıf `public` tanımlandı; iç sınıfın geri kalan kodu öncekiyle aynıdır. `main` metodu ayrı bir sınıfa, `TestInnerClassDirectly` sınıfına taşındı (ekrandan, 00:30:00):

```java
package nyp13b;

//this import is absolutely necessary
import nyp13b.Person.Employee;

public class TestInnerClassDirectly {
    public static void main( String[] args ) {
        Employee[] staff = new Employee[3];
        Person kisi;
        kisi = new Person("Ali Yılmaz");
        staff[0] = kisi.new Employee( 10000 );
        kisi = new Person("Ayşe Kaya");
        staff[1] = kisi.new Employee( 7500 );
        kisi = new Person("Mehmet Demir");
        staff[2] = kisi.new Employee( 6000 );
        for( Employee eleman: staff )
            System.out.println( eleman );
    }
}
```

Slayttaki not: `import` yerine gereken her yerde `Person.Employee` yazılabilir.

Bu sınıf `Person` ile aynı pakette olduğu halde iç sınıfı elle içe aktarmak gerekir. Hoca bunu paketlerle ilişkilendirdi: bir paketin içinde başka bir paket varsa, yıldızlı içe aktarma alt paketleri otomatik içe aktarmaz; burada da benzer bir mantık vardır. Bir sınıfın `public` iç sınıfına erişmek için böyle bir `import` yazılır. `import` yazılmak istenmezse her `Employee` yerine `Person.Employee` yazmak gerekir; bu daha uzun olduğu için `import` tercih edildi.

`main` metodunda yine önce bir `Person` nesnesi yaratılır, `Employee` nesneleri ona bağlanarak iç sınıfın kurucusuyla yaratılır. Hoca Eclipse'in karşılaştırma aracıyla iki `Person` sürümünü ve iki `main` metodunu karşılaştırdı: tek fark iç sınıfın artık `public` olması (ve boşluk karakterleri) ile Türkçe karakterlerdi; iki `main` mantıksal olarak aynıydı. Çıktı da aynıdır (ekrandan, 00:35:00).

İç sınıf yeniden `private` yapılırsa, bu test sınıfındaki her `Employee` referansı derleme hatası verir. Böyle kullanım için iç sınıfın `public` olması gerekir. Bu sürümde iç sınıf kendi başına bir tür olarak kullanılır, ama her zaman dış sınıf türünden bir nesne referansıyla ilişkilendirilmek zorundadır.

## 4. Private iç sınıfa dış sınıfın metotlarıyla erişim

### 4.1 Fikir

`private` bir iç sınıfa başka bir sınıftan doğrudan erişilemez, ama dış sınıfın `public` metotları üzerinden dolaylı erişilebilir. Hoca bunu sıradan nesnelerle karşılaştırdı: bir nesnenin `private` alanlarına erişilemez, ama `public` getter ve setter metotları yazılırsa erişilebilir. İç sınıf için de durum aşağı yukarı aynıdır.

Bu örnekte amaç, çalışan ve çalışmayan kişileri aynı yapıda tutabilmektir. Bunun için dış sınıfa iç sınıf türünden bir üye alan eklenir.

### 4.2 Kod

Eclipse'teki `Person` sınıfı (ekrandan, 00:45:00; `delist` metodu derste eklendi, ekrandan, 00:50:00):

```java
package nyp13c;
public class Person {
    private String name;
    private Employee employee;
    public Person(String name) { this.name = name; }
    public void enlist( int salary ) {
        employee = new Employee( salary ); }
    public void delist( ) { employee = null; }   // derste eklendi
    public String toString( ) {
        String mesaj = name;
        if( employee != null )
            mesaj += " " + employee.getSalary( );
        return mesaj;
    }
//  @SuppressWarnings("unused")
    private class Employee {
        private int salary;
        public Employee( int salary ) { this.salary = salary; }
        public int getSalary() { return salary; }
        // ...
    }
}
```

<!-- BELİRSİZ: İç sınıfın getSalary'den sonraki satırları karede görünmüyor; altyazıya göre önceki örnekle aynı setSalary ve toString metotlarını içeriyor. -->

- Üye alanlar her zaman `private` tutulur; iç sınıf türünden `employee` alanı da öyledir.
- `enlist` (İngilizcede işe ya da askere almak, bir şirkete ya da orduya katılmak anlamında) metodu maaşı alır ve iç sınıfın kurucusuyla `employee` alanını doldurur. Bir kişiyi çalışan yapmak yalnız bu alanı doldurmaktır.
- `toString` önce adı yazar. Kişi çalışıyorsa, yani `employee` alanına bir nesne atanmışsa alan `null` değildir; bu durumda maaş da eklenir. Atanmamışsa alan `null`'dır ve yalnız ad yazılır.

Test sınıfı (ekrandan, 00:40:00; dizi türü artık dış sınıftır, örnek adlar değiştirildi):

```java
package nyp13c;
public class TestInnerClassViaOuterClass {
    public static void main(String[] args) {
        Person[] staff = new Person[3];
        staff[0] = new Person( "Ali Yılmaz" );
        staff[0].enlist( 10000 );
        staff[1] = new Person( "Ayşe Kaya" );
        staff[1].enlist( 7000 );
        staff[2] = new Person( "Mehmet Demir" );
        staff[2].enlist( 5000 );
        for( Person insan: staff )
            System.out.println( insan );
    }
}
```

Dizi artık dış sınıf türündendir, çünkü bir kişi çalışan da olabilir, çalışmayan da. `println` çağrısı `toString`'i çağırır; işe alınmış kişinin adı ve maaşı, alınmamışın yalnız adı yazılır.

Hoca ikinci kişinin `enlist` satırını yoruma aldı. Bu kişi yine listelendi, çünkü bir `Person`'dır, ama maaşı yoktu (ekrandan, 00:45:00):

```text
Ali Yılmaz 10000
Ayşe Kaya
Mehmet Demir 5000
```

Hoca bunu iç sınıfın en anlamlı ve yararlı kullanımı olarak niteledi: iç sınıfı `private` tanımlamak ve dış sınıfın bazı metotlarıyla dış dünyaya açmak.

### 4.3 Kalıtımlı tasarımla karşılaştırma

İç sınıf olmanın `Employee`'ye ne kazandırdığı sorusuna hoca kalıtımlı tasarımla karşılaştırarak cevap verdi. Kalıtımla bir `Employee` tanımlanırsa o nesne hep çalışan olarak kalır. Bu çalışanı işsiz ya da emekli yapmak için tamamen yeni bir nesne yaratıp durum bilgisini ona kopyalamak gerekir. Yeni tür üst sınıf türündeyse alt sınıfın fazladan bilgisi atılır; yeni tür bir alt sınıf türündeyse mevcut bilgiler kopyalanır, geri kalanı boş (`null`) kalır.

İç sınıf kullanıldığında ise bir kişi yalnız bir metot çalıştırılarak çalışan yapılabilir ya da çalışan olmaktan çıkarılabilir.

### 4.4 delist metodu

Kişiyi çalışan olmaktan çıkarmak için yeni bir metot eklendi. Hoca `resign` ya da `fire` gibi adları düşündükten sonra `delist` adını seçti. Parametre almaz, `employee` alanına `null` referans verir; kişi artık çalışan değildir.

`main` sonuna `staff[0].delist();` ve listeleme döngüsü tekrar eklendi. İlk listede kişi maaşıyla görünür, ikinci listede maaşsız görünür; yani ikinci turda artık çalışan değildir (ekrandan, 00:50:00; derste ilk turda ikinci kişinin `enlist` satırı yeniden açılmıştı):

```text
Ali Yılmaz 10000
Ayşe Kaya 7000
Mehmet Demir 5000
Ali Yılmaz 10000
Ayşe Kaya
Mehmet Demir 5000
```

<!-- BELİRSİZ: Altyazıda delist'in "star one" yani staff[1] için çağrıldığı geçiyor; ekrandaki ikinci listede de maaşsız görünen ikinci kişidir. Bu yüzden çağrı staff[1].delist() olarak anlaşılmalıdır. -->

> **Ders sonrası not:** Yukarıdaki iki listeli çıktı, ekrandaki kodla aynı yapıdaki bir sınıf JDK 25 ile çalıştırılarak doğrulandı (`staff[1].delist()` çağrısından sonra ikinci kişi maaşsız listelenir).

## 5. İç sınıftan dış nesneye referans: Person.this

Hoca son olarak iç sınıftan dış sınıf nesnesine nasıl referans alınacağını gösterdi; bunun için çok yararlı bir örnek düşünemediğini de belirtti. Önce iç sınıfın kurucusunda dış sınıfın `name` alanına bir yıldız ekledi (`name += "*"`); bu, iç sınıfın dış nesnenin alanını doğrudan değiştirebildiğini gösterdi.

Ardından `this` göstericisini hatırlattı: `Person` sınıfının kurucusunda ya da herhangi bir metodunda `this`, metodu çağrılan nesneyi gösterir. Aynı referans iç sınıfın bir metodundan da elde edilebilir: `Person.this` yazılır.

Gösterim için üç `hashCode` değeri yazdırıldı:

- `Person` kurucusunda `this.hashCode()`.
- `Employee` kurucusunda `Person.this.hashCode()`.
- `Employee` kurucusunda `this.hashCode()`.

Ayrı bir test sınıfında bir `Person` yaratılıp `enlist` çağrıldı. İlk iki değer aynı çıktı: ilki dış nesnenin kurucusunda, ikincisi iç sınıfın içinden `Person.this` ile alınan dış nesnenin değeridir. Üçüncü değer farklıdır, çünkü iç sınıf nesnesine aittir.

<!-- BELİRSİZ: Bu gösterimin tam kodu ve yazdırılan sayılar karelerde görünmüyor; yalnız altyazıdaki anlatıma dayanır. -->

> **Ek bilgi (derste anlatılmadı):** Derleyici her iç sınıf nesnesine, onu yaratan dış nesneye işaret eden gizli bir referans ekler. `kisi.new Employee(...)` yazımı bu referansın hangi dış nesne olacağını belirtir; `Person.this` de bu gizli referansa erişmenin yoludur.

## 6. Çok görevlilik, süreçler ve iş parçacıkları

Aradan sonra çok iş parçacıklı programlamaya (multithreading) kısa bir giriş yapıldı. Hoca konunun burada anlatılabilecek olandan çok daha geniş olduğunu söyledi.

Önce terimler ayrıldı (ekrandan, 01:10:00):

- **Çok görevlilik (multitasking):** Birden fazla programın aynı anda çalışabilmesi.
- Günümüz bilgisayarlarının işlemcileri büyük olasılıkla çok çekirdeklidir. Her çekirdek, işlemci mimarisine bağlı olarak bir ya da daha fazla görevi, yani süreci (process) yürütebilir.
- Bir süreç bazen paralel çalışabilen iş parçacıklarına, yani eş zamanlı yürüyen alt süreçlere bölünebilir.

### 6.1 Tek işlemcide çok görevlilik

Çok işlemcili sistemler geliştirilmeden önce de çok görevlilik vardı. Süreç, yapılmayı bekleyen yararlı bir iştir. Örnek olarak dosyaların yedeklendiği sırada aynı bilgisayarda faresinin hareket ettirilmesi, ya da bir ana bilgisayara bağlı birçok terminalden birinin tarihi göstermesi, diğerinin bir metin sayfası açması verildi.

Tek işlemcili ana bilgisayar bunu şöyle yapar: görev 1'den biraz yürütür, görev 2'ye geçer, ondan biraz yürütür, sonra görev 3'e geçer ve yeniden görev 1'e döner. Aslında her an yalnız tek bir iş yapılır, ama geçişler o kadar hızlıdır ki insanlar görevlerin paralel yürüdüğünü sanır. Bilgisayarda birden çok işlemci varsa gerçekten aynı anda birden çok iş yapılabilir.

Hoca tek bir merkezi işlem biriminin içinde bile tamsayı işlemleri, kayan noktalı işlemler ve mantık işlemleri gibi alt birimler olduğunu hatırlattı. Komut listesinde birbirinden bağımsız aritmetik, kayan nokta ve mantık komutları varsa bu alt birimler aynı anda çalışabilir. Akıllı bir derleyici kodun ilişkisiz kısımlarını ayırıp farklı alt birimlere dağıtarak çalışma zamanı başarımını artırabilir.

Bugün bir cep telefonunun işlemcisi bile en az dört çekirdeklidir; bu yüzden çok iş parçacıklılığın önemi sürekli artmaktadır.

### 6.2 Performans artışı çekirdek sayısıyla orantılı değildir

Dört çekirdek varsa ve bir iş dört parçaya bölünüp paralel çalıştırılırsa süre dörtte birine inmez. Bütün paralel algoritmalarda alt görevler bir noktada birbiriyle eşgüdüm kurmak zorundadır. Hocanın verdiği kaba örneğe göre ikinci çekirdek eklenince %100 değil yaklaşık %80 artış elde edilir; çekirdek sayısı arttıkça kazanç daha da düşer. Bu yüzden 100 çekirdekle 100 kat hızlanma değil, örneğin yaklaşık 7 kat hızlanma elde edilebilir; bu da yine çok iyidir.

<!-- BELİRSİZ: Üçüncü çekirdek için verilen sayı (altyazıda "2.5" ve "6 or 7 times") net değil; hocanın kaba bir örnek verdiği açık, sayıların tam hali anlaşılamıyor. -->

Slayttaki diğer gerekçe: bir süreç ya da iş parçacığı yaratmak da işlemciden yürütme zamanı alır. Hoca bunların basitleştirilmiş açıklamalar olduğunu, gerçek durumun daha karmaşık olduğunu vurguladı; slaytta da "Bu girişi yaparken önemli basitleştirmeler yaptım" notu vardır.

> **Ek bilgi (derste anlatılmadı):** Paralelleştirmeden elde edilebilecek hızlanmanın üst sınırı genellikle Amdahl yasasıyla anlatılır: programın paralelleştirilemeyen oranı $s$ ise $n$ çekirdekle hızlanma en çok $\frac{1}{s + (1-s)/n}$ olur ve $n$ ne kadar büyürse büyüsün $1/s$'yi geçemez.

## 7. İş parçacığının yaşam döngüsü

Program `main` metoduyla başlar; oradan birden çok iş parçacığı yaratılıp onlara kod atanabilir ve paralel çalıştırılabilir. Sanal makine, bilgisayarda kullanılabilir çekirdek sayısı kadar iş parçacığını aynı anda yürütebilir. Ancak çekirdeklerin bir kısmı başka işlerle meşguldür: işletim sisteminin çekirdeği, grafik arayüz süreci, arka planda çalışan virüs tarayıcısı, işletim sistemi güncellemesi, yazıcı süreci gibi. Bunların bir kısmı sürekli değil zaman zaman çalışır. Programcı iş parçacıklarıyla bütün bilgisayar sistemini kontrol etmez.

Slayttaki durum diyagramı (ekrandan, 01:20:00) metin olarak:

| Kaynak durum | Geçiş | Hedef durum |
|---|---|---|
| (başlangıç) | `new` | new |
| new | `start` | runnable |
| runnable | scheduler (zamanlayıcı seçer) | running |
| running | yield, time slice (zaman dilimi doldu) | runnable |
| running | IO, sleep, wait, join | blocked |
| blocked | notify, notifyAll, IO complete, sleep expired, join complete | runnable |
| running | terminate | dead |

Durumların derste anlatıldığı haliyle açıklaması:

- **new:** İş parçacığının kurucusu çağrılınca bu durumdadır; boşta bekler, hiçbir şey yapmaz.
- **runnable:** `start` çağrılınca iş parçacığı hemen çalışmaya başlamaz, yalnız çalıştırılabilir olur. Hangi iş parçacığının ya da işletim sisteminin hangi sürecinin ne zaman, ne kadar süre çalışacağına ana işletim sisteminin zamanlayıcısı (scheduler) karar verir.
- **running:** Zamanlayıcı iş parçacığını alıp yürütmeye başlayınca bu durumdadır. Hiçbir iş parçacığı sonsuza dek ya da bitene kadar kesintisiz çalışmaz; işletim sistemi bir zaman dilimi atar. Zaman dilimi dolunca iş parçacığı yeniden `runnable` olur ve sırasını bekler. Programcı, algoritmasına göre uygun bir an belirlerse `yield` ile diğer iş parçacıklarına gönüllü olarak yol verebilir; bu derste gösterilmedi.
- **blocked:** Çalışan iş parçacığı diskten okuma ya da diske yazma gibi bir G/Ç işlemine ihtiyaç duyarsa bu duruma geçer. G/Ç işlemleri bellek işlemlerinden çok yavaştır; iş parçacığı birkaç bayt beklerken değerli hesaplama zamanını boşa harcamamalıdır. G/Ç tamamlanana kadar `blocked` kalır, tamamlanınca kendiliğinden `runnable` durumuna konur ve zamanı gelince zamanlayıcı onu yeniden çalıştırır.
  - Hoca anlatırken önce G/Ç bekleyen iş parçacığının `runnable` durumuna döndüğünü söyledi, hemen ardından yanlış söylediğini belirtip düzeltti: G/Ç bekleyen iş parçacığı `blocked` durumuna geçer.
- **sleep:** Algoritma iş parçacığının uyumasını gerektirebilir. Uyuyan iş parçacığı `blocked` olur, süre dolunca yeniden `runnable` olur.
- **wait:** Başka iş parçacıklarının bir hesabı bitirmesi beklenecekse `wait` çağrılır; iş parçacığı yine `blocked` olur. Bekleme koşulları sağlanınca bekleyen iş parçacıkları `runnable` olur.
- **dead:** İş parçacığındaki bütün komutlar bitince sonlanır ve `dead` durumuna geçer. İstenirse iş parçacığı elle de sonlandırılabilir.

### 7.1 Meşgul bekleme yerine sleep

Hoca `sleep` için bilgisayar oyunlarından örnek verdi. Ekranda ok tuşlarıyla yönetilen bir karakter vardır; her tuş basışı işlenir ve karakter o yöne hareket ettirilir. Bu iş çok yavaş yapılırsa oyun oynanamaz hale gelir, çok hızlı yapılırsa grafikler akıcı görünmez. İki ardışık görüntü çizimi arasına bir gecikme eklemek gerekir.

Gecikme için örneğin bir milyona kadar saymak gibi boş işler yapılamaz. Yavaş bir bilgisayarda 10.000'e kadar saymak yeterliyken hızlı bir bilgisayarda bir milyona kadar saymak gerekebilir; bunu kesin bilmenin yolu yoktur ve arka plan süreçleri de bilgisayarı yavaşlatabilir. Bu yapılmaması gereken şeye **meşgul bekleme (busy waiting)** denir. Doğrusu belirli bir süre gerçekten beklemektir: `sleep` metodu iş parçacığını verilen milisaniye kadar bekletir.

Hocanın hatırlattığı iki nokta:

- Uyuyan iş parçacığı sistem kaynağı tüketmez; gerektiğinde uyutmak iyi bir şeydir.
- Uyuyan bir iş parçacığı bir hata ya da beklenmedik bir çökme yüzünden uyanamayabilir. Bu durumda `InterruptedException` oluşur. Bu kontrollü (checked) bir istisna olduğundan yakalanmak zorundadır.

> **Ders sonrası not:** Hoca `InterruptedException`'ı uyuyan iş parçacığının uyanamaması durumuyla açıkladı. Java belgelerine göre bu istisna, bekleyen ya da uyuyan bir iş parçacığı başka bir iş parçacığı tarafından `interrupt()` ile kesildiğinde fırlatılır. Kontrollü bir istisna olduğu ve yakalanması gerektiği bilgisi doğrudur.

## 8. Bir görevi ayrı iş parçacığında çalıştırmanın dört adımı

Slayttaki yöntem (ekrandan, 01:30:00):

1. Görevin kodunu `Runnable` arayüzünü gerçekleyen bir sınıfın `run` metoduna koy.
2. Sınıfından bir nesne yarat.
3. Bu `Runnable` nesneden bir `Thread` nesnesi yarat.
4. İş parçacığını `Thread.start` metoduyla başlat (`run` metodunu doğrudan çağırma).

Açıklama:

- `Runnable` arayüzünde tanımlı tek metot `public void run()`'dır. Paralel çalışması istenen kod bu metodu geçersiz kılarak (override) yazılır. İlk iki adım iş mantığı (business logic) kısmıdır.
- Son iki adım çok iş parçacıklılık altyapısı kısmıdır. `java.lang` paketindeki `Thread` sınıfı, sanal makinenin ana işletim sisteminin zamanlayıcısıyla etkileşmek için yapması gereken arka plan işlerini modeller. Bu sınıf kara kutu olarak kullanılabilir; iç ayrıntılarını bilmek gerekmez, bilinmesi gereken önceki durum diyagramıdır.
- `Thread` nesnesi kurucusunda bir `Runnable` nesne bekler; 2. adımda yaratılan nesne 3. adımdaki `Thread`'e verilir.
- `run` doğrudan çağrılırsa kod çok iş parçacıklı değil, tek iş parçacıklıymış gibi çalışır. Adımlar tam bu sırayla izlenmelidir.

### 8.1 Thread sınıfından kalıtım önerilmez

`Thread` sınıfından kalıtımla kendi sınıfını yazmak mümkündür ama önerilmez. Java'da yalnız tek kalıtım vardır; sınıf `Thread`'den türetilirse başka hiçbir sınıftan türetilemez. İş mantığı bir üst sınıftan kalıtım almayı gerektirebilir; tek kalıtım hakkını `Thread` için harcamamak gerekir. Bunun yerine `Runnable` arayüzünü gerçeklemek daha akıllıca bir seçimdir. Slayttaki ifadesiyle: "Aksi halde tek kalıtım hakkınızı boşa harcarsınız."

## 9. Futbol taraftarı örneği

### 9.1 Senaryo

Hocanın kendi deyişiyle biraz anlamsız ama daha iyisi olmayan bir örnek: maç izleyen birkaç kişi (ekrandan, 01:30:00).

- Her kişi heyecanlanınca tuttuğu takım için bağırır.
- Her kişinin 0–1000 ms içinde heyecanlanma olasılığı vardır; yani en fazla bir saniye içinde rastgele bir anda bağırır.
- Her kişi 10 kez bağırdıktan sonra yorulur.

Örnek Core Java kitabından alınmıştır; yazarları Amerikalı olduğu için sınıfın adı `SoccerFan`'dır. Hoca İngilizlerin ve Avrupalıların "football" dediğini, ABD'de ise "football" denince Amerikan futbolunun anlaşıldığını, bu yüzden "soccer" dendiğini açıkladı.

### 9.2 SoccerFan sınıfı (1. adım)

Slayttaki kod (ekrandan, 01:35:00):

```java
package nyp14a;
import java.util.Random;

public class SoccerFan implements Runnable {
    public final static int STEPS = 10;
    public final static int DELAY = 1000;
    private String teamName, shoutPhrase;

    public SoccerFan( String teamName, String shoutPhrase ) {
        this.teamName = teamName;
        this.shoutPhrase = shoutPhrase;
    }

    public void run() {
        Random generator = new Random();
        try {
            for( int i = 0; i < STEPS; i++ ) {
                System.out.println( teamName + " " + shoutPhrase );
                Thread.sleep( generator.nextInt(DELAY) );
            }
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
```

- Sınıf iş mantığı kodudur ve `Runnable` arayüzünü gerçekler. Takım adı ve tezahürat cümlesi sıradan üye alanlardır, kurucu bunları alır.
- Rastgele sayı için `java.util` paketindeki `Random` sınıfı kullanılır. Önce varsayılan kurucuyla bir `Random` nesnesi tanımlanıp ilk değer verilir. Sıfırdan belirli bir üst sınıra kadar rastgele tamsayı için o nesnenin `nextInt` metodu kullanılır. `nextDouble`, `nextFloat` gibi başka metotlar da vardır; örneğin parametresiz `nextDouble` 0.0 ile 0.9999... arasında değer verir. Parametre verilirse bu, rastgele sayının üst sınırı olur.
- Döngüde taraftar `STEPS` kez takım adı ve cümleyle bağırır, sonra en çok 1000 ms rastgele süre bekler.
- Bekleme için `Thread` sınıfının `sleep` metodu kullanılır. Bu statik bir metottur, bu yüzden doğrudan sınıf adıyla çağrılır: `Thread.sleep`. Uyuyan iş parçacığı uyanamayabileceği için `InterruptedException` yakalanır.

> **Ek bilgi (derste anlatılmadı):** `nextInt(DELAY)` çağrısı $0$ ile $DELAY-1$ arasında (üst sınır hariç) bir tamsayı döndürür; yani burada bekleme 0–999 ms arasındadır.

### 9.3 Match sınıfı (2.–4. adım)

Slayttaki kod (ekrandan, 01:40:00):

```java
package nyp14a;

public class Match {
    public static void main(String[] args) {
        Thread aThread;
        aThread = new Thread( new SoccerFan("G.S.", "Rulez!") );
        aThread.start( );
        aThread = new Thread( new SoccerFan("G.S.", "is the champ!") );
        aThread.start( );
        aThread = new Thread( new SoccerFan("F.B.", "is no.1!") );
        aThread.start( );
        aThread = new Thread( new SoccerFan("F.B.", "is the best!") );
        aThread.start( );
    }
}
```

- 2. adım: `new SoccerFan(...)` ile iş mantığı nesnesi yaratılır.
- 3. adım: Bu nesne doğrudan `Thread` sınıfının kurucusuna verilir. Böylece yaratılan iş mantığı nesnesini saran bir `Thread` referansı elde edilir.
- 4. adım: `Thread` nesnesinin `start` metodu çağrılır. Bu statik değil, sıradan bir metottur.
- İş mantığı nesnesi sayısı kadar `Thread` referansı gerekmez. Kurucu çağrısı her seferinde tamamen yeni bir nesne yarattığı için tek bir `aThread` referansı tekrar kullanılabilir. Adımlar ikinci, üçüncü ve dördüncü taraftar için tekrarlanır.

Çalıştırıldığında rastgele aralıklarla tezahüratlar yazılır ve program durur. Dört kişi, onar tezahürat: toplam 40 satır olmalıdır. Hoca çıktıyı bir metin düzenleyicisine yapıştırıp 40 satır olduğunu gösterdi. Her tezahürat ayrı satırdadır.

### 9.4 Süre ölçme denemesi

Kodun ne kadar sürede çalıştığını ölçmek için başa ve sona şu satırlar eklendi (ekrandan, 01:45:00):

```java
long begin = System.currentTimeMillis();
// ... iş parçacıkları başlatılır ...
long end = System.currentTimeMillis();
System.out.println("completed in " + (end-begin) + "ms.");
```

`System` sınıfının `public static` metodu `currentTimeMillis`, geçmişteki sabit bir andan (hocanın hatırladığı kadarıyla 1 Ocak 1970) bu komutun çalıştığı ana kadar geçen milisaniyeyi verir. Başta ve sonda alınan değerlerin farkı geçen süreyi verir.

Ancak bu ölçüm istenen sonucu vermedi: çıktının ilk satırında "completed in 4ms." yazdı ve tezahüratlar bundan sonra geldi (ekrandan, 01:45:00). Çünkü iş parçacıkları ana iş parçacığından ayrı yürür; dört milisaniyede yalnız bütün iş parçacıkları başlatılmış olur, sonra kendi başlarına çalışırlar. Hoca bunu yapmanın yolunun ileride öğrenileceğini söyledi.

### 9.5 start yerine run çağırmak

`start` yerine `run` çağrıldığında iş parçacıkları çok iş parçacıklı değil, sırayla çalışır: önce birinci taraftar bağırıp bitirir, sonra ikinci, sonra üçüncü, sonra dördüncü. Çalışma da belirgin biçimde yavaşlar.

Hoca derleme hatası vermeyen ama yanlış olan bir başka biçimi de gösterdi: hiç `Thread` kullanmadan `new SoccerFan(...).run()` gibi her nesnenin `run` metodunu yaratılır yaratılmaz çağırmak. Bu da tek iş parçacıklı çalışır.

> **Hocanın vurgusu:** `run` metodları doğrudan çalıştırılmamalıdır. Doğru yol, iş mantığının `Runnable` nesnesini bir `Thread` nesnesine verip `Thread`'in `start` metodunu çağırmaktır; bunu unutmayın.

### 9.6 İkinci bir Runnable: hakem

Taraftarlar dışında örneğin bir hakem ya da taraftarlara sakin olmalarını hatırlatan biri de olabilir. Bunun için ikinci bir `Runnable` sınıf yazıldı (Eclipse'te `Refree` adıyla). Bu sınıf da `Runnable` arayüzünü gerçekler, adım sayısı ve gecikme aynıdır, ama yalnız bir tezahürat cümlesi alır; takım adı parametresi kaldırıldı. `Match` sınıfına aynı biçimde eklendi (ekrandan, 01:50:00):

```java
aThread = new Thread( new Refree("Take it easy people.") );
aThread.start( );
```

Çalıştırıldığında zaman zaman "Take it easy people." satırı da görünür.

<!-- BELİRSİZ: Refree sınıfının tam kodu karelerde görünmüyor; altyazıya göre SoccerFan'dan teamName kaldırılarak yazıldı. -->

### 9.7 Çalışma sırası garanti değildir

Hoca önemli bir noktaya dikkat çekti: iş parçacıklarının çalışmaya başlama sırası hiçbir şekilde garanti değildir. Her iş parçacığı yaşamına `running` değil `runnable` durumunda başlar ve işletim sisteminin zamanlayıcısı birini seçer. İş parçacıkları kodda belli bir sırayla yaratılsa da gerçek çalışma sırası aynı değildir.

Taraftar önce bağırıp sonra beklediği için, her iş parçacığının ilk satırı başlama sırasını gösterir. Hoca programı birkaç kez çalıştırıp ilk satırları metin düzenleyicisinde yan yana koydu (ekrandan, 01:55:00): bir çalıştırmada üçüncü yaratılan nesne ilk seçilmişti, bir başkasında hakem ilk başlamıştı; her seferinde sıra kod sırasından farklıydı. Bir çalıştırmada sıra kod sırasıyla aynı olabilir, ama bu yalnız bir örnektir.

Hakem dahil beş iş parçacığı olduğu için ilk beş satırdan sonrası tamamen rastgeledir, çünkü bekleme süreleri rastgeledir. Bekleme süreleri eşit olsaydı bile zamanlayıcı ayrı bir rastgelelik katmanı ekler; zamanlayıcı her seferinde başka bir iş parçacığını seçebilir.

> **Hocanın vurgusu:** Çok iş parçacıklı problemleri düşünürken iş parçacıklarının yürütülme sırası hakkında hiçbir varsayım yapılamayacağını mutlaka akılda tutun. Bunun üzerinde kontrolünüz yoktur. `sleep`, `wait` gibi araçlar kullanılsa bile yüzde yüz garanti ve kontrol yoktur. Bu yüzden iş parçacıklarını birleştirmek (`join`) ve başka iş parçacıklarını beklemek gereklidir.

## 10. İş parçacığı havuzları

### 10.1 Neden havuz?

Önceki örneklerde dört-beş görev çalışıyordu. Çok iş parçacıklılığın asıl gücü, örneğin karmaşık bir bilimsel ya da mühendislik hesabında yüzlerce paralel görevi çalıştırmaktır. Ancak yeni bir iş parçacığı yaratmanın da bir ek yükü vardır; işlemciye, çok çekirdekli olsa bile, ek yük getirir. Er ya da geç kullanılabilir çekirdek sayısı aşılır. Bu ek yükü azaltmak için çok sayıda görev yürütülecekse bir iş parçacığı havuzu (thread pool) kullanmak daha iyidir.

Slayttaki maddeler (ekrandan, 02:15:00):

- Az sayıda görevi ayrı iş parçacıklarında çalıştırmak kabul edilebilir.
- Ama tipik bir işlemcideki gerçek işlem birimi sayısının oldukça az olduğu ve iş parçacığı yaratmanın da bir işlem maliyeti olduğu unutulmamalıdır.
- Bu yüzden çok sayıda görev yürütülecekse bunun yerine bir iş parçacığı havuzu kullanılmalıdır.
- Java bu amaçla aşağıdaki arayüzleri ve sınıfları sağlar.

### 10.2 java.util.concurrent paketindeki türler

Slayttaki UML sınıf diyagramı (ekrandan, 02:15:00), `java.util.concurrent` paketi içinde:

| Tür | Üyeler |
|---|---|
| `«interface» Executor` | `+ execute( object : Runnable )` |
| `«interface» ExecutorService` (`Executor`'dan kalıtım alır) | `+ shutdown( ) : void`, `+ shutdownNow( ) : List<Runnable>`, `+ isShutdown( ) : boolean`, `+ isTerminated( ) : boolean` |
| `Executors` | `+ newFixedThreadPool( nThreads : int ) : ExecutorService`, `+ newCachedThreadPool( ) : ExecutorService` (notta: statik metotlar) |

Diyagramda `Executors` sınıfından `ExecutorService` arayüzüne kesikli bir bağımlılık oku vardır.

Bu türler paket içe aktarıldıktan sonra kullanılabilir. Metotların derste anlatılan anlamları:

- `execute`: Bir `Runnable` nesne kabul eder; `Thread` sınıfındaki çalıştırma işine benzer. Artık `Thread` nesnelerini kendiniz yaratmak yerine `Runnable` nesneleri havuza verirsiniz, gerisini havuz halleder.
- `shutdown`: Havuza kapanmasını istediğinizi bildirir. Havuz hemen kapanmaz; o an havuzdaki görevlerin tamamlanmasına izin verir, yeni iş parçacığı kabul etmez ve kendisine verilen bütün görevler bitince kapanır. Güvenli kapanış için bu metot kullanılır.
- `shutdownNow`: Havuzu hemen kapatır; bitmemiş görevleri durdurur ve henüz bitmemiş `Runnable` nesneleri jenerik bir liste olarak döndürür. Böylece bunlar başka bir havuzda yürütülebilir ya da bilgisayarın kapatılması gerekiyorsa diske serileştirilip sonra kalanı çalıştırılabilir.
- `isShutdown`: Havuza kapanma sinyali gönderilip gönderilmediğini, yani daha önce `shutdown` çağrılıp çağrılmadığını söyler; çağrıldıysa `true`, aksi halde `false` döner.
- `isTerminated`: Havuzun o an gerçekten kapanmış olup olmadığını denetler; kapanmışsa `true`, değilse `false` döner.

İki temel havuz türü vardır:

- **Sabit boyutlu havuz** (`newFixedThreadPool(n)`): Sabit sayıda iş parçacığını yeniden kullanır.
- **Önbellekli (dinamik) havuz** (`newCachedThreadPool()`): Gerektikçe yeni iş parçacığı ekleyebilir; daha önce kullanılmış iş parçacıkları bitip boşa çıkmışsa onları yeniden kullanır.

> **Ders sonrası not:** Hoca `Executors` sınıfının `ExecutorService` arayüzünü gerçeklediğini söyledi. Slayttaki diyagramda da görüldüğü gibi `Executors` bu arayüzü gerçeklemez; havuz nesnelerini üretip `ExecutorService` türünden döndüren statik fabrika metotlarını içeren yardımcı bir sınıftır. Kodda da havuz `ExecutorService pool = Executors.newCachedThreadPool();` biçiminde elde edilir.

### 10.3 Örneğin havuzla çalıştırılması

`SoccerFan` sınıfının kaynak kodu hiç değiştirilmedi; yalnız `main` metodu değişti. Hoca bunu iyi bir şey olarak niteledi: iş mantığı değişmeden yalnız alttaki iş parçacığı altyapısı değiştirildi.

Eclipse'teki son hali (ekrandan, 02:25:00 ve 02:30:00):

```java
package nyp14a;
import java.util.concurrent.*;
public class MatchWithPool {
    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        ExecutorService pool = Executors.newCachedThreadPool();
        //ExecutorService pool = Executors.newFixedThreadPool(3);
        pool.execute( new SoccerFan("G.S.", "Rulez!") );
        pool.execute( new SoccerFan("G.S.", "is the champ!") );
        pool.execute( new SoccerFan("F.B.", "is no.1!") );
        pool.execute( new SoccerFan("F.B.", "is the best!") );
        pool.shutdown( );
        System.out.println("Shutdown initiated");
        while(!pool.isTerminated());
        System.out.println("Shutdown complete");
        long end = System.currentTimeMillis();
        System.out.println(end-begin);
    }
}
```

Deneyler sırasıyla:

- **Önbellekli havuz, `shutdown` ile:** Önbellekli havuzda hiçbir şeyi elle yönetmek gerekmez. Tezahüratlar önceki örnekler kadar hızlı yürüdü, bütün taraftarlar bitirdi ve program başarıyla sonlandı.
- **`shutdown` satırı yoruma alınınca:** Tezahüratlar bitti, yeni satır yazılmadı, ama Eclipse'teki durdurma düğmesi hâlâ etkindi; program çalışmaya devam ediyordu. Çünkü iş parçacığı havuzu hâlâ etkindir ve yeni görev bekler. Bu yüzden görevler havuza verildikten sonra `shutdown` çağrılmalıdır. `shutdown` hemen kapatmaz; görevlerin işini bitirmesine izin verip havuzu güvenle kapatır.
- **Yalnız başta ve sonda zaman alınınca:** Tezahüratlar tamamlandı, ama süre ilk satırda yaklaşık 8 ms olarak yazıldı (ekrandan, 02:25:00). Görevler havuza eklenip kapanma sinyali gönderildikten hemen sonra bitiş zamanı hesaplanmıştı; görevler ise arka planda hâlâ çalışıyordu.
- **`while(!pool.isTerminated());` eklenince:** Ana metot havuz gerçekten sonlanana kadar hiçbir şey yapmadan bekler. Önce "Shutdown initiated" yazılır, paralel iş parçacıkları çalışırken ana metot bekler, havuz sonlanınca gerçek süre yazılır. Ölçülen süreler yaklaşık 6,2 s, sonra 0,8 s olarak okunan bir değer ve 5,2 s oldu; bekleme süreleri tamamen rastgele olduğu için her çalıştırmada farklıdır. Genel olarak her şey 5–6 saniyede biter.

<!-- BELİRSİZ: İkinci çalıştırmada altyazıda "fast 0.8 seconds" geçiyor; 10 adımlık rastgele beklemeyle bu değer büyük olasılıkla yanlış duyulmuş (örneğin 5,8 s). -->

> **Ek bilgi (derste anlatılmadı):** `while(!pool.isTerminated());` döngüsü, dersin önceki bölümünde kaçınılması söylenen meşgul beklemenin bir örneğidir ve bir çekirdeği boşuna meşgul eder. Aynı iş `pool.awaitTermination(...)` metoduyla, iş parçacığı uyutularak yapılabilir.

### 10.4 Sabit boyutlu havuz denemeleri

Sabit boyutlu havuz için `Executors.newFixedThreadPool(iş_parçacığı_sayısı)` kullanıldı. Ölçülen süreler:

| Havuz | Ölçülen süreler (derste) |
|---|---|
| Önbellekli | yaklaşık 5–6 s |
| Sabit, 4 iş parçacığı | yaklaşık 5,58 s; 5,9 s |
| Sabit, 3 iş parçacığı | yaklaşık 9 s (ekranda 9005 ms); 7,7 s; 8,5 s |
| Sabit, 2 iş parçacığı | yaklaşık 10 s; 10 s'den biraz fazla; 9,2 s |

- Dört görev paralel çalıştığı için 4 iş parçacıklı sabit havuz, önbellekli havuzla yaklaşık aynı süreyi verdi.
- Boyut 3'e düşürülünce dört görev başlatılsa da yalnız üçü çalışmaya başlar. Dördüncüsü havuzun kuyruğunun sonuna konur; ilk üçünden biri bitince kalan görev yürütülür. İlk üç görev arasında başlama sırası yine rastgeledir. Çıktının son satırlarının hep aynı taraftara ait olması bu yüzdendir (ekrandan, 02:30:00). Bir çalıştırmada görevlerden biri tesadüfen erken bittiği için son görev daha erken başlamış ve süre 7,7 s olmuştu.
- Boyut 2'de süre daha da uzadı.

> **Ders sonrası not:** Aynı yapıdaki kod JDK 25 ile çalıştırıldı: önbellekli havuz yaklaşık 7,3 s, 4 iş parçacıklı havuz yaklaşık 5,0 s, 3 iş parçacıklı havuz yaklaşık 10,0 s, 2 iş parçacıklı havuz yaklaşık 12,5 s sürdü ve 40 tezahürat satırı yazıldı. Süreler rastgele beklemelere bağlıdır ama derste görülen eğilim (havuz görev sayısından küçüldükçe sürenin uzaması) aynıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:22:10): İç sınıfın üzerindeki `@SuppressWarnings("unused")` notu kaldırılırsa ne olur?

> **Çözüm:** Kod yine derlenir ve çalışır, ama Eclipse iç sınıfın hiç kullanılmayan `getSalary` ve `setSalary` metotları için "never used" uyarısı verir. Uyarı, metotlar kullanılınca (örneğin `toString` içinde `getSalary()` çağrılınca) kalkar ya da yalnız `"unused"` uyarısı bastırılarak gizlenir.

**Soru 2** (derste sözlü, 00:34:07): `nyp13b` örneğinde `public` olan iç sınıf `private` yapılırsa `TestInnerClassDirectly` sınıfında ne olur?

> **Çözüm:** `Employee` türüne yapılan her referans derleme hatası verir. Başka bir sınıftan iç sınıfı tür olarak kullanmak için iç sınıfın `public` olması (ve `import nyp13b.Person.Employee;` ya da `Person.Employee` yazımı) gerekir.

**Soru 3** (derste sözlü, 01:45:20): `Match` sınıfında `aThread.start()` yerine `run()` çağrılırsa ne olur?

> **Çözüm:** Program derlenir ve çalışır, ama iş parçacıkları paralel değil sırayla yürür: birinci taraftar 10 tezahüratını bitirir, sonra ikinci başlar, vb. Toplam süre de uzar. Çok iş parçacıklı çalışma için `start` çağrılmalıdır.

**Soru 4** (derste sözlü, 01:42:18): `Match` sınıfında `main`'in başında ve sonunda `System.currentTimeMillis()` alınırsa bütün tezahüratların süresi ölçülebilir mi?

> **Çözüm:** Hayır. `start` çağrıları iş parçacıklarını başlatıp hemen döner; iş parçacıkları ana iş parçacığından ayrı yürür. Ölçülen birkaç milisaniye yalnız başlatma süresidir. Havuzla çalışırken `shutdown` sonrasında `isTerminated()` ile beklenirse gerçek süre ölçülebilir.

**Soru 5** (derste sözlü, 02:21:52): `MatchWithPool` sınıfında `pool.shutdown()` satırı yoruma alınırsa ne olur?

> **Çözüm:** Bütün tezahüratlar yazılır, ama program sonlanmaz; havuz etkin kalır ve yeni görev bekler. Görevler havuza verildikten sonra `shutdown` çağrılmalıdır.

**Soru 6** (derste sözlü, 02:28:21): Dört görev `newFixedThreadPool(3)` ile oluşturulan havuza verilirse ne olur?

> **Çözüm:** Aynı anda yalnız üç görev çalışır; dördüncüsü kuyrukta bekler ve ilk üçünden biri bitince başlar. Toplam süre, 4 ya da daha büyük havuza göre uzar (derste yaklaşık 5–6 s yerine 8–9 s ölçüldü). Çıktının son satırları kuyrukta bekleyen göreve aittir.

## Dersin Toparlaması

Dersin ilk bölümünde iç sınıflar işlendi. İç sınıf dış sınıfın bir üyesi gibidir, dış sınıfın `private` üyelerine doğrudan erişir ve nesnesi yalnız bir dış nesne üzerinden `dış.new İç(...)` biçiminde yaratılır. `public` iç sınıf başka sınıflardan `import Dış.İç` ile tür olarak kullanılabilir; asıl yararlı kullanım ise iç sınıfı `private` tutup dış sınıfın `enlist`/`delist` gibi metotlarıyla açmaktır. Bu tasarım, kalıtımla kurulan "çalışan bir kişidir" yapısından farklı olarak bir nesnenin rolünü çalışma anında değiştirmeye izin verir. İç sınıftan dış nesneye `Dış.this` ile ulaşılır.

İkinci ve üçüncü bölümlerde çok iş parçacıklı programlamaya giriş yapıldı: çok görevlilik ve paralelliğin sınırları, iş parçacığının new–runnable–running–blocked–dead yaşam döngüsü, `Runnable` + `Thread` + `start` ile dört adımlı kullanım, `sleep` ve `InterruptedException`, yürütme sırasının garanti olmaması, son olarak `ExecutorService` ile önbellekli ve sabit boyutlu iş parçacığı havuzları. Derste yetişmeyen iş parçacığı eşzamanlama (synchronization) ve yarış durumu (race condition) konularının sonraki derste ele alınacağı söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
