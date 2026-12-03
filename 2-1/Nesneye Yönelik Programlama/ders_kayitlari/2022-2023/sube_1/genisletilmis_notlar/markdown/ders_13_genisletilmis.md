# Ders 13 Genişletilmiş Notu: İç Sınıflar, Çok İş Parçacıklı Programlama ve Swing ile GUI'ye Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İç Sınıflar (Inner Classes)
- 2. Private İç Sınıf: Person ve Employee
- 3. Public İç Sınıf
- 4. Private İç Sınıfı Dış Sınıfın Metoduyla Kullanmak
- 5. Çok İş Parçacıklı Programlamaya Giriş
- 6. Runnable Arayüzü ve Thread Sınıfı: SoccerFan Örneği
- 7. İş Parçacığı Havuzları: Executor, ExecutorService, Executors
- 8. run() Metodu ve İstisnalar
- 9. Senkronizasyon: Banka Hesabı Örneği
- 10. Swing ile Grafik Kullanıcı Arayüzüne Giriş
- Örnek Sorular

## 1. İç Sınıflar (Inner Classes)

Ders, bir önceki hafta başlanan iç sınıflar konusuyla açıldı. Dersin planı iç sınıfları bitirmek, ardından çok iş parçacıklı programlamaya (multithreading) geçmek ve zaman kalırsa grafik kullanıcı arayüzüne (GUI) giriş yapmaktı.

Hoca, şimdiye kadar görülen sınıfların "sıradan" sınıflar olduğunu, yani bir Java dosyasında yalnız bir sınıf bulunduğunu hatırlattı. Bu derste bir sınıfın içinde başka bir sınıf tanımlanabileceği öğrenilir. Bu durumda iç içe (nested) sınıflar oluşur: bir dış sınıf (outer class) ve onun içinde bir iç sınıf (inner class).

Slayttaki özet şöyledir (ekrandan, 00:05:00):

- Bir sınıfın içinde başka bir sınıf yazılabilir. İç sınıf, dış sınıfın içinde kodlanır.
- Bir iç sınıf:
  - Dış sınıfın private olanlar dahil bütün üyelerine erişebilir.
  - Private tanımlanırsa aynı paketteki diğer sınıflardan gizlenebilir.
  - GUI programlamada sıkça isimsiz iç sınıf (anonymous inner class) biçiminde kullanılır. "Anonymous" isimsiz demektir.
- İç sınıfta statik metot tanımlanamaz.
- Örnek: `Person` ve `Employee` sınıfları.

> **Ders sonrası not:** Slayttaki "iç sınıfta statik metot tanımlanamaz" kuralı Java 16 öncesi sürümler için geçerlidir. Java 16 ve sonrasında iç sınıflar statik üye içerebilir; bu, OpenJDK 25 ile denenerek doğrulandı.

İç sınıf, sıradan bir sınıfın bütün özelliklerine sahiptir: kendi alanları (global member fields), kendi yapıcısı ve kendi metotları olur. İç sınıf `private` ya da `public` tanımlanabilir. Private tanımlanırsa yalnız dış sınıf onu görür. Public tanımlanırsa dış sınıfın dışındaki sınıflar da onu görebilir.

## 2. Private İç Sınıf: Person ve Employee

İlk örnekte `Person` dış sınıftır, `Employee` ise onun içindeki private iç sınıftır (ekrandan, 00:10:00):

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
        kisi = new Person("Osman Pamukoğlu");
        staff[0] = kisi.new Employee( 10000 );
        kisi = new Person("Nihat Genç");
        staff[1] = kisi.new Employee( 7500 );
        kisi = new Person("Barış Müstecaplıoğlu");
        staff[2] = kisi.new Employee( 6000 );
        for( Employee eleman: staff )
            System.out.println( eleman );
    }
}
```

### 2.1 Kodun adım adım okunuşu

`Person` sınıfının tek alanı `String` tipindeki `name`'dir ve tek parametreli bir yapıcısı vardır. İç sınıf `Employee`'nin kendi `salary` alanı, yapıcısı, getter/setter metotları ve bir `toString` metodu vardır.

`main` metodunda:

- `Employee[] staff = new Employee[3];` ile tipi `Employee` olan üç elemanlı bir dizi oluşturulur ve referansı `staff` yerel değişkenine atanır. Hoca bunun önceki derslerdeki person-employee örneğinin devamı olduğunu hatırlattı.
- `Person kisi;` ile `Person` tipinde bir değişken tanımlanır.
- `kisi = new Person("Osman Pamukoğlu");` ile ilk kişi nesnesi oluşturulur.
- `staff[0] = kisi.new Employee(10000);` ile iç sınıfın bir nesnesi oluşturulur. İç sınıfa dış sınıf erişebildiği için, dış sınıfın bir nesnesi (`kisi`) üzerinden iç sınıfın yapıcısı çağrılır. Oluşan nesnenin referansı dizinin ilk hücresine yazılır.
- Sonra `kisi` değişkenine yeni bir `Person` nesnesi atanır. Artık `kisi` ikinci kişiyi gösterir. Bu referansla ikinci `Employee` nesnesi oluşturulup dizinin ikinci hücresine yazılır. Aynı işlem üçüncü kişi için tekrarlanır.
- Sonunda `for (Employee eleman : staff)` döngüsü dizideki her nesneyi yazdırır.

Dizideki birinci `Employee` nesnesi birinci kişi nesnesiyle, ikincisi ikinci kişiyle, üçüncüsü üçüncü kişiyle oluşturulmuştur. Her iç sınıf nesnesi, oluşturulduğu dış sınıf nesnesine bağlı kalır.

### 2.2 İç sınıftan dış sınıfın alanına erişim

Hoca özellikle `toString` metoduna dikkat çekti. İç sınıfın `toString` metodu `return name + " " + salary;` döndürür. Buradaki `name`, dış sınıfın private alanıdır. İç sınıf, dış sınıfın alanlarına ve metotlarına sorunsuzca erişebilir. Böylece hem iç sınıfın nasıl tanımlandığı hem de iç nesneden dış nesneye nasıl erişildiği görülmüş olur.

Kod ders sonrası OpenJDK ile çalıştırıldı ve şu çıktıyı verdi:

```text
Osman Pamukoğlu 10000
Nihat Genç 7500
Barış Müstecaplıoğlu 6000
```

### 2.3 Private iç sınıfın gizliliği

İç sınıf private tanımlandığı için gizlidir. Aynı paketteki diğer sınıflar bile iç sınıfın metotlarına erişemez. Erişim yalnız dış sınıf üzerinden olur: önce dış sınıfın bir nesnesi oluşturulur, sonra bu nesne üzerinden iç sınıfın nesnesi oluşturulur.

## 3. Public İç Sınıf

İkinci örnekte tek fark iç sınıfın `public` tanımlanmasıdır (ekrandan, 01:15:00):

```java
package nyp13b;

public class Person {
    private String name;
    public Person( String name ) { this.name = name; }

    public class Employee {
        private int salary;
        public Employee( int salary ) { this.salary = salary; }
        public int getSalary() { return salary; }
        public void setSalary(int salary) { this.salary = salary; }
        public String toString( ) { return name + " " + salary; }
    }
}
```

İç sınıf yine dış sınıfın `name` alanına sorunsuz erişir; bu, private iç sınıfta görülenle aynıdır.

Public iç sınıfın getirdiği fark, iç sınıfın metotlarına yalnız dış sınıftan değil başka sınıflardan da erişilebilmesidir. Hoca bunu `TestInnerClassDirectly` adlı ayrı bir sınıfla gösterdi. Bu sınıfın `main` metodunda yine üç elemanlı bir `Employee` dizisi oluşturulur, `Person` tipinde bir değişken tanımlanır ve her kişi için iç sınıf nesnesi dış sınıf nesnesi üzerinden oluşturulur. Ama bu kez kod `Person` sınıfının dışında, ayrı bir Java dosyasındadır. Bunun için dışarıdaki sınıfın iç sınıfı import etmesi gerekir.

<!-- BELİRSİZ: TestInnerClassDirectly sınıfının slayttaki kodu ve import satırı karelerde görünmüyor; anlatım altyazıdan alındı. -->

Private iç sınıfta bu yapılamaz; private iç sınıfa yalnız dış sınıfın içinden erişilir.

> **Ek bilgi (derste anlatılmadı):** Dışarıdaki bir sınıfta public iç sınıfın tipi `Person.Employee` biçiminde yazılabilir ya da `import paket.Person.Employee;` ile içe aktarılıp yalnız `Employee` diye kullanılabilir. Nesne oluşturma yine `kisi.new Employee(...)` biçimindedir; çünkü iç sınıf nesnesi bir dış sınıf nesnesine bağlıdır.

## 4. Private İç Sınıfı Dış Sınıfın Metoduyla Kullanmak

Hoca şu soruyu sordu: İç sınıf private kalsın, ama başka bir sınıftan da iç sınıfın nesnesi oluşturulabilsin istiyorsak ne yaparız?

Çözüm, dış sınıfa iç sınıfın nesnesini oluşturmaktan sorumlu public bir metot eklemektir (ekrandan, 00:20:00). Slayttaki açıklama: "Bu örnek, private bir iç sınıfa başka herhangi bir sınıftan nasıl erişileceğini gösterir: dış sınıfın public bir metodunu kullanarak. Bu sırada iç nesneye dış nesneden erişmemiz gerekir."

```java
package nyp13c;
public class Person {
    private String name;
    private Employee employee;
    public Person(String name) { this.name = name; }
    public void enlist( int salary ) {
        employee = new Employee( salary ); }
    public String toString( ) {
        String mesaj = name;
        if( employee != null )
            mesaj += " " + employee.getSalary( );
        return mesaj;
    }
    @SuppressWarnings("unused")
    private class Employee {
        private int salary;
        public Employee( int salary ) { this.salary = salary; }
        public int getSalary() { return salary; }
        public void setSalary(int salary) { this.salary = salary; }
    }
}
```

`Person` sınıfına tipi `Employee` olan `employee` alanı eklenmiştir. `enlist` metodu her çağrıldığında iç sınıfın bir nesnesini oluşturur ve bu alana atar.

Dışarıdaki üçüncü sınıf şöyledir (ekrandan, 00:25:00):

```java
package nyp13c;
public class TestInnerClassViaOuterClass {
    public static void main(String[] args) {
        Person[] staff = new Person[3];
        staff[0] = new Person( "Polat Alemdar" );
        staff[0].enlist( 10000 );
        staff[1] = new Person( "Memati Baş" );
        staff[1].enlist( 7000 );
        staff[2] = new Person( "Abdülhey Çoban" );
        staff[2].enlist( 5000 );
        for( Person insan: staff )
            System.out.println( insan );
    }
}
```

Bu kez dizi `Person` tipindedir. Her kişi nesnesi oluşturulup dizinin bir hücresine konduktan sonra o nesne için `enlist` çağrılır. `enlist`, iç sınıfın bir nesnesini oluşturup kişinin `employee` alanına atar. Böylece dizinin her hücresinde yalnız bir `Person` nesnesi değil, onun içinde bir `Employee` nesnesi de bulunur.

Bu sınıfta `Employee` iç sınıfı hiç kullanılmaz; yalnız `Person` kullanılır. Ama `Person`'un metotları çağrıldıkça arka planda private iç sınıf da kullanılmış olur. Dışarıdaki sınıf bunu bilmez; yalnız `Person` sınıfının public metotlarından haberdardır.

Sonda `for` döngüsü her kişiyi yazdırır. `toString` metodu, kişinin bir `Employee` nesnesi varsa (`employee != null`) maaşı da yerel `mesaj` değişkenine ekler ve bu değişkeni döndürür. Kod OpenJDK ile çalıştırıldı; her satırda kişinin adı ve sırasıyla 10000, 7000, 5000 maaşları yazıldı.

Slaytın altında şu not vardır (ekrandan, 00:25:00): İç sınıf nesnesinden dış sınıf nesnesine `OuterClassName.this` ile referans alınabilir; bu örnekte `Employee` iç sınıfından `Person.this` kullanılabilir. Ama iç sınıf nesnesi dış nesnenin private metotlarını bile zaten kullanabildiği için bu tür erişime nadiren gerek duyulur.

### 4.1 Üç kullanım biçiminin özeti

Hoca gösterdiklerini üç maddede topladı:

- Private iç sınıf: Nesnesi yalnız dış sınıfın içinde oluşturulabilir.
- Public iç sınıf: Nesnesi aynı dış sınıfta ya da başka bir sınıfta oluşturulabilir. Başka bir sınıfta oluşturmak için iç sınıf import edilir. Public olduğu için üçüncü sınıf onun yapıcısına ve public metotlarına erişir.
- Private iç sınıfı dışarıdan dolaylı kullanmak: Dış sınıfa `enlist` gibi bir metot yazılır ve iç sınıfın nesnesi o metotta oluşturulur. Üçüncü sınıf iç sınıfı hiç kullanmaz, hep dış sınıfı kullanır. Dış sınıfın metotları çağrıldıkça arka planda iç sınıfın nesnesi oluşturulur ve metotları kullanılır.

**Soru:** Bir önceki slaytta iç sınıf private olduğu için `Employee` dizisi oluşturamıyoruz, yalnız `Person` dizisi oluşturuyoruz, değil mi? **Cevap:** Evet. Üçüncü sınıf `Employee` adında bir sınıf olduğunu bilmez, çünkü o private tanımlanmıştır; varlığından haberi yoktur. Bu yüzden orada bir kişi nesnesi üzerinden `new Employee` yazılamaz. İç sınıfın nesnesi isteniyorsa onu oluşturan public bir metot yazılır. Kodu yazan bildiği için `enlist` çağrıldığında arka planda bir `Employee` nesnesinin oluştuğunu bilir. Yani üç kişi nesnesiyle birlikte üç de çalışan nesnesi oluşmuştur.

> **Hocanın vurgusu:** İç sınıflar çok önemlidir. Sınavda iç sınıf örnekleriyle karşılaşacaksınız.

## 5. Çok İş Parçacıklı Programlamaya Giriş

### 5.1 Neden çok iş parçacığı?

Günümüz donanımlarında bilgisayarda birden fazla çekirdek (CPU) vardır ve her biri komut yürütmekten sorumludur. Hoca, bir `main` metodunun çalıştırılabilir bir süreç olduğunu söyledi. Örneğin `java TestInnerClassViaOuterClass` komutu verildiğinde JVM kodu makine koduna çevirip CPU'ya verir ve CPU onu ilk satırdan son satıra kadar yürütür.

Hocanın anlatımına göre her süreç bir CPU'da çalışır. Dört CPU varsa aynı anda dört ayrı süreç çalışabilir. Ama tek bir süreç varsa dört CPU olsa bile bu süreç tek CPU'da çalışır, diğer üçü boşta kalır.

Çok iş parçacıklı programlamada amaç, kodu birden fazla CPU tarafından aynı anda çalıştırılabilecek biçimde yazmaktır. Bunun için kod tek iş parçacıklı (single-thread) değil çok iş parçacıklı (multi-thread) yazılır. Şimdiye kadarki örnekler tek iş parçacıklıdır: tek bir yürütme akışı vardır ve tek CPU'da çalışır. Aynı kod çok iş parçacıklı yazılırsa birden fazla çekirdekte aynı anda çalışabilir. Böylece çok çekirdekli bilgisayarlardan yararlanılır.

### 5.2 Derlemeden yürütmeye

Kod yazıldıktan sonra Java derleyicisi `.java` dosyasını `.class` dosyasına çevirir. JVM bu `.class` dosyasını fiziksel belleğe getirir ve işletim sistemi bu sürece `new` durumunu verir.

### 5.3 İş parçacığı durumları

Slayttaki durum diyagramı bir iş parçacığının olası durumlarını ve geçişlerini gösterir (ekrandan, 00:40:00). Diyagram metin olarak:

| Kaynak durum | Geçişi tetikleyen | Hedef durum |
|---|---|---|
| (başlangıç) | `new` | `new` |
| `new` | `start` | `runnable` |
| `runnable` | zamanlayıcı (scheduler) | `running` |
| `running` | `yield`, zaman dilimi (time slice) dolması | `runnable` |
| `running` | IO, `sleep`, `wait`, `join` | `blocked` |
| `blocked` | `notify`, `notifyAll`, IO tamamlanması, uyku süresinin dolması, `join` tamamlanması | `runnable` |
| `running` | bitiş (terminate) | `dead` |

Hoca durumları şöyle anlattı:

- İşletim sistemi CPU'da çalışmayı bekleyen süreçleri bir zamanlama algoritmasıyla sıraya koyar. `new` durumu `runnable` durumuna geçer; bu, sürecin yürütülmek üzere zamanlandığı anlamına gelir.
- Başka süreçler de `runnable` durumda bekler. CPU boşaldığında zamanlayıcı bu kuyruktan bir süreci alır ve CPU'ya verir; CPU onu yürütmeye başlar.
- Belli bir süre sonra (hoca örnek olarak beş saniye dedi) işletim sistemi süreci CPU'dan alıp yeniden `runnable` durumuna koyar. İşletim sistemi tek bir sürecin bütün CPU zamanını almasını istemez; zaman paylaşımı yapar.
- Süreç kullanıcıdan girdi bekliyorsa ya da dosyadan bilgi okuyorsa işletim sistemi onu `blocked` durumuna alır. İşlem bitince yeniden `runnable` durumuna koyar ki tekrar CPU zamanı alabilsin.
- Sürecin bütün satırları CPU'da yürütülünce işletim sistemi ona `dead` durumunu verir.

Bu beş durum, süreçlerin durumunu izlemek için kullanılır.

## 6. Runnable Arayüzü ve Thread Sınıfı: SoccerFan Örneği

### 6.1 SoccerFan sınıfı

Sıradan bir `SoccerFan` sınıfı çok iş parçacıklı çalışacak biçimde yazılır. Bunun için sınıf `Runnable` arayüzünü uygular (ekrandan, 00:45:00):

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

Slayttaki ilk adım şudur: "Görevin kodunu `Runnable` arayüzünü uygulayan bir sınıfın `run` metoduna koyun."

Sınıfın bazı alanları `final` ve `public`, bazıları `private`'tır. İki parametreli yapıcı takım adını ve tezahürat cümlesini alır, alanları ilklendirir.

Hoca, arayüzlerin çocuk sınıfların uygulaması gereken metotlar içeren bir üst yapı olduğunu hatırlattı. `Runnable` arayüzünde `run` metodu olduğu için onu uygulayan sınıfta `run` metodu zorunludur. `run` metoduna her iş parçacığının yürüteceği kod yazılır.

`run` metodunda bir `Random` nesnesi oluşturulur. `try` bloğundaki klasik `for` döngüsü `STEPS` (10) kez döner. Her adımda ekrana takım adı ve tezahürat yazılır, sonra `Thread` sınıfının statik `sleep` metodu çağrılır. Hoca, `Math` sınıfındaki statik metotlar gibi `Thread` sınıfının da statik bir `sleep` metodu olduğunu söyledi. `sleep`, iş parçacığının bir sonraki tura geçmeden önce bekleyeceği süreyi alır.

> **Ders sonrası not:** Hoca `sleep` parametresinin saniye cinsinden olduğunu söyledi; doğrusu milisaniyedir. `generator.nextInt(DELAY)` ile `DELAY = 1000` en fazla 999 milisaniye, yani yaklaşık bir saniyelik rastgele bir bekleme verir.

`Thread.sleep` çağrıldığında iş parçacığı o anda CPU'da çalışıyorsa işletim sistemi onu `blocked` durumuna alır. CPU boşalır ve başka bir süreç için kullanılabilir. Uyku süresi dolunca işletim sistemi iş parçacığını `runnable` kuyruğuna koyar, sırası gelince zamanlayıcı onu yeniden CPU'da çalıştırır.

`Thread` sınıfının bu metodu kontrol edilen (checked) bir istisna fırlatabildiği için `try-catch` bloğu zorunludur. `catch` bloğunda iş parçacığıyla ilgili `InterruptedException` yakalanır ve hata hakkında bilgi yazılır.

### 6.2 Match sınıfı

`SoccerFan` sınıfını kullanan `Match` sınıfı şöyledir (ekrandan, 00:50:00):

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

Slayttaki adımlar: (2) kendi sınıfınızın bir nesnesini oluşturun, (3) bu `Runnable` nesneden bir `Thread` nesnesi oluşturun, (4) iş parçacığını `Thread.start` ile başlatın.

Önce tipi `Thread` olan bir yerel değişken tanımlanır. Sonra `Thread` sınıfının nesnesi oluşturulurken yapıcısına az önce yazılan çok iş parçacıklı sınıfın bir nesnesi verilir. `Runnable` arayüzünü uygulayan her sınıfın nesnesi `Thread` yapıcısına parametre olarak verilebilir. `start` metodu çağrıldığında `start`, `SoccerFan` sınıfının `run` metodunu çağırır.

Kodda dört iş parçacığı vardır ve her biri için `start` çağrılır. Dört çekirdekli bir CPU'da her iş parçacığı ayrı bir çekirdekte çalışabilir. `SoccerFan` `Runnable` uygulamasaydı bu kod örneğin bir `main` metoduna yazılacak ve yalnız bir çekirdekte çalışacaktı.

> **Hocanın vurgusu:** Çok iş parçacıklı kod yazarken kullanılacak yapı budur: `Runnable` uygulayan sınıfın nesnesi `Thread` yapıcısına verilir, `start` çağrılır ve JVM o sınıfın `run` metodunu yürütür. `run` içine ne yazıldıysa `start` çağrıldığında o çalışır.

## 7. İş Parçacığı Havuzları: Executor, ExecutorService, Executors

Önceki örnekte her iş parçacığı için ayrı ayrı `Thread` nesnesi oluşturup `start` çağırmak gerekiyordu. Java SDK, `java.util` altındaki `concurrent` paketiyle bunu kolaylaştıran sınıflar sunar.

Slayttaki gerekçe (ekrandan, 00:55:00):

- Az sayıda görevi ayrı iş parçacıklarında çalıştırmak kabul edilebilir.
- Ama tipik bir CPU'daki gerçek işlem birimi sayısı azdır ve bir iş parçacığı oluşturmanın da işlem maliyeti vardır.
- Bu yüzden çok sayıda görev çalıştırılacaksa bunun yerine bir iş parçacığı havuzu (thread pool) kullanılmalıdır.
- Java bu amaçla aşağıdaki arayüzleri ve sınıfları sunar.

Slayttaki UML diyagramı (`java.util.concurrent` paketi) metin olarak:

- `«interface» Executor`
  - `+ execute(object : Runnable)`
- `«interface» ExecutorService` (`Executor` arayüzünden türer; diyagramda içi boş üçgen okla `Executor`'a bağlı)
  - `+ shutdown() : void`
  - `+ shutdownNow() : List<Runnable>`
  - `+ isShutdown() : boolean`
  - `+ isTerminated() : boolean`
- `Executors` (sınıf; metotları "static methods" notuyla işaretli, kesikli okla `ExecutorService`'e bağlı)
  - `+ newFixedThreadPool(nThreads : int) : ExecutorService`
  - `+ newCachedThreadPool() : ExecutorService`

Hocanın açıklamaları:

- `Executors` sınıfı bir iş parçacığı havuzu verir. Ya istenen sayıda iş parçacığı (örneğin bir sınıfın dört iş parçacığıyla çalışması isteniyorsa dört) belirtilir ya da iş parçacıkları gerektikçe dinamik olarak oluşturulur.
- `ExecutorService`'in `shutdown` metodu havuzu kapatır ama var olan iş parçacıklarının tamamlanmasına izin verir. `shutdownNow` iş parçacıklarının bitmesini beklemeden havuzu hemen kapatır. `isShutdown` havuzun sonlanıp sonlanmadığını denetler.
- `Executor` arayüzü, `Runnable` arayüzünü uygulayan nesneleri çalıştırmayı sağlar. `ExecutorService` `Executor`'dan türediği için `execute` metodunu da devralır.

> **Ders sonrası not:** Hoca `shutdown`'ın iş parçacıklarının düzgün bitip bitmediğini denetleyip sonra havuzu kapattığını, `isShutdown`'ın da havuzdaki iş parçacıklarının bitip bitmediğini denetlediğini söyledi. Doğrusu: `shutdown()` yeni görev kabulünü durdurur ve verilmiş görevlerin bitmesine izin verir, ama bitmelerini beklemeden hemen döner; beklemek için `awaitTermination` kullanılır. `isShutdown()` yalnız `shutdown` çağrılıp çağrılmadığını, `isTerminated()` ise kapatmadan sonra bütün görevlerin bitip bitmediğini söyler.

### 7.1 MatchWithPool

Önceki örnek havuzla şöyle yazılır (ekrandan, 01:10:00). Slayttaki notlar: `SoccerFan` sınıfı değişmez; farklı boyutlarda sabit bir havuz kullanmayı deneyin.

```java
package nyp14a;
import java.util.concurrent.*;
public class MatchWithPool {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newCachedThreadPool( );
        pool.execute( new SoccerFan("G.S.", "Rulez!") );
        pool.execute( new SoccerFan("G.S.", "is the champ!") );
        pool.execute( new SoccerFan("F.B.", "is no.1!") );
        pool.execute( new SoccerFan("F.B.", "is the best!") );
        pool.shutdown( );
    }
}
```

`Executors.newCachedThreadPool()` ile dinamik bir havuz oluşturulur. Bu statik bir metot olduğu için `Executors` sınıfının nesnesini oluşturmaya gerek yoktur. Dönen nesnenin tipi `ExecutorService`'tir, çünkü `Runnable` nesneleri onun metotlarıyla çalıştırılacaktır. Referans `pool` yerel değişkenine atanır.

`execute` metodu bir `Runnable` nesnesi alır ve onu hemen başlatır. Önceden `Thread` nesnesi oluşturup açıkça `start` çağırmak gerekiyordu; şimdi `execute` hem `Thread` nesnesini oluşturur hem de bizim yerimize `start` çağırır. Dört `Runnable` nesnesi için havuz dört iş parçacığı oluşturur. Sonda `shutdown` çağrılır.

Hocaya göre `Executors` ve `ExecutorService` çok iş parçacıklı programlamada yazılması gereken kod miktarını azaltır.

Kod ders sonrası OpenJDK ile, gecikme kısaltılarak çalıştırıldı. Her tezahürat 10 kez yazıldı ve satırlar iş parçacıkları arasında karışık sırayla geldi; sıranın her çalıştırmada değişmesi beklenir.

## 8. run() Metodu ve İstisnalar

`run` metodunun imzası değiştirilemez; sonuna `throws Exception` eklenemez. Bu yüzden çok iş parçacıklı programlamada `run` içinde bir istisnanın yakalanması gerekiyorsa `try-catch` bloğu `run` metodunun içine konur.

Hoca istisna yönetimi konusunu hatırlattı: Bir hata metot içinde yakalanmak istenmiyorsa metodun imzasının sonuna `throws` eklenip istisna metottan dışarı atılabilir. O durumda `try-catch` bloğu, metodun çağrıldığı yere konur. Çok iş parçacıklı programlamada bu yapılamaz; `run` metodunun imzası değiştirilemediği için istisna `run` içinde yakalanmalıdır.

## 9. Senkronizasyon: Banka Hesabı Örneği

Hoca senkronizasyonu bir örnekle anlattı: önce örneğin anlaşılmasını, sonra senkronizasyon sorununun nedenini.

### 9.1 Sınıflar

Programda dört sınıf vardır:

- `Account`: Private `double balance` alanı, tek parametreli yapıcısı, bir getter'ı ve bakiyeyi güncelleyen `withdraw` ile `deposit` metotları vardır. `withdraw` önce bakiyeyi yerel bir değişkene alır, sonra kısa süre bekleyen bir `possibleDelay` metodu çağırır, sonra bakiyeyi verilen miktar kadar azaltır. `deposit` aynı işi ekleme ile yapar.
- `AccountDepositer` ve `AccountWithdrawer`: Çok iş parçacıklı olmaları için `Runnable` uygularlar.

<!-- BELİRSİZ: Account sınıfının senkronize olmayan ilk sürümü ve possibleDelay metodunun gövdesi karelerde görünmüyor; altyazıda bekleme süresi bozuk ("five minutes a second") geçiyor. -->

`AccountDepositer` ve `AccountWithdrawer` sınıflarının kodu (ekrandan, 01:20:00):

```java
package nyp14b;
public class AccountDepositer implements Runnable {
    private Account account;
    private double amount;
    public AccountDepositer(Account account, double amount) {
        this.account = account; this.amount = amount;
    }
    public void run() {
        account.deposit(amount);
    }
}

package nyp14b;
public class AccountWithdrawer implements Runnable {
    private Account account;
    private double amount;
    public AccountWithdrawer(Account account, double amount) {
        this.account = account; this.amount = amount;
    }
    public void run() {
        account.withdraw(amount);
    }
}
```

Her iki sınıfın iki alanı (`account` ve `amount`) ve iki parametreli bir yapıcısı vardır. `run` metodu zorunludur. Yatıran sınıf `run` içinde hesabın `deposit` metodunu, çeken sınıf `withdraw` metodunu çağırır. Hesap nesnesinin referansı bu nesneler oluşturulurken yapıcıya verilir. Böylece `deposit` çağrıldığında gerçek hesap nesnesinin `deposit` metodu çalışır.

### 9.2 BankSimulation

`BankSimulation` sınıfının `main` metodunda hocanın anlatımına göre şunlar yapılır:

- Bakiyesi sıfır olan bir `Account` nesnesi oluşturulur ve başlangıç bakiyesi (0) ekrana yazılır.
- `Executors.newCachedThreadPool()` ile bir havuz alınır; dönen `ExecutorService` nesnesi yerel değişkene atanır.
- 100 kez dönen bir `for` döngüsünde 100 ayrı `AccountDepositer` görevi `execute` ile çalıştırılır. Her biri aynı hesap nesnesini alır ve 1 dolar yatırır.
- İkinci bir döngüde 50 ayrı `AccountWithdrawer` görevi çalıştırılır; her biri aynı hesaptan 1 dolar çeker.
- Sonra `shutdown` çağrılır ve havuzun sonlanıp sonlanmadığı denetlenir; sonlandıysa bakiye yazılır.

<!-- BELİRSİZ: BankSimulation sınıfının slayttaki tam kodu karelerde görünmüyor; yapı altyazıdan kuruldu. -->

Yani tek bir hesap nesnesi, 100 yatırma iş parçacığı ve 50 çekme iş parçacığı vardır. Hepsi aynı nesneye erişir.

### 9.3 Sorun: yarış durumu

Slayttaki soru: "İki iş parçacığı aynı anda bir `BankAccount`'tan para çekmeye çalışırsa ne olabilir?" Slayttaki not: Her iş parçacığının yerel değişkenlerinin ve parametrelerinin kendi kopyası vardır, ama alanlar (fields) iş parçacıkları arasında paylaşılır (ekrandan, 01:25:00).

Slayttaki senaryo adım adım:

- Verilen: Hesap bakiyesi 1000 dolar. Birinci çekme iş parçacığı (slaytta "alice") `acct.withdraw(100)`, ikinci çekme iş parçacığı ("bob") `acct.withdraw(50)` çağırır.
- Birinci iş parçacığı `int curBal = getBalance();` satırını yürütür ve kendi `curBal` kopyasına 1000 yazar.
- Aynı anda ikinci iş parçacığı da aynı satırı yürütür; onun `curBal` kopyası da 1000 olur.
- Birinci iş parçacığı `balance = curBal - amt;` ile bakiyeyi $1000 - 100 = 900$ yapar. Onun açısından hesapta 900 dolar vardır.
- İkinci iş parçacığı da kendi kopyasıyla $1000 - 50 = 950$ hesaplar ve bakiyeyi 950 yapar.
- Sonuç: Hesapta 950 dolar kalır. Oysa iki çekimden sonra doğru bakiye $1000 - 100 - 50 = 850$ olmalıydı (ara adım eklendi).

Hoca bunu şöyle özetledi: Aynı metodu aynı anda çalıştıran iki iş parçacığı programın tutarsız bir görünümünü oluşturdu; biri hesapta 950, diğeri 900 olduğunu düşünüyor. Çok iş parçacıklı bir programda bu istenmez; bütün iş parçacıkları nesnelerin alanlarının durumu üzerinde anlaşmalıdır. Buna senkronizasyon denir.

### 9.4 Çözüm: synchronized

Slayttaki açıklama: "Böyle bir yarışı nasıl önleriz? Yarışa yol açabilecek metotları belirleyip `synchronized` anahtar kelimesiyle işaretleriz. Senkronize bir metodu yalnız bir iş parçacığı yürütebilir, diğerleri bekler." (ekrandan, 01:30:00)

```java
package nyp14c;
public class Account {
    private double balance;
    public Account(double balance) { this.balance = balance; }
    public synchronized void withdraw( double amt ) {
        double curBal = getBalance();
        possibleDelay( );
        balance = curBal - amt;
    }
    public synchronized void deposit( double amt ) {
        double curBal = getBalance();
        possibleDelay( );
        balance = curBal + amt;
    }
    public double getBalance() { return balance; }
    public void possibleDelay( ) { /*same as the previous one */ }
}
```

`synchronized` anahtar kelimesi, nesnenin alanlarının korunması gereken metotların tanımına eklenir. `withdraw` metodu senkronize olunca birinci iş parçacığı metodu yürütürken ikincisi, birincisi metodu tamamen bitirene kadar bekler. Böylece alanlar korunur ve senkronize metodu aynı anda yalnız bir iş parçacığı yürütür.

Hoca ayrıca `Vector` ve `Hashtable` gibi veri yapılarının senkronize, yani iş parçacığı açısından güvenli (thread-safe) olduğunu söyledi. Bu yapılar kullanılırsa senkronizasyonu yapının kendisi sağlar, programcının ayrıca sağlaması gerekmez.

Ders sonrası deneme: Örnek, `possibleDelay` için kısa bir `Thread.sleep` ile OpenJDK'de çalıştırıldı. `synchronized` olmadan son bakiye beklenen $100 - 50 = 50$ yerine 2 çıktı; `synchronized` ile 50 çıktı. Senkronizasyonsuz sonucun her çalıştırmada değişmesi beklenir. Bu deneme derste yapılmadı.

> **Hocanın vurgusu:** Bir sınıfı çok iş parçacıklı yapmak, `Runnable` arayüzünü uygulayarak `Runnable` nesnesi oluşturmak, `ExecutorService` ve `Executors` kullanmak ve senkronizasyon final sınavında karşınıza çıkacak. Gösterilen çok iş parçacıklı örnekleri tamamen anladığınızdan ve ders sayfasındaki kodları çalıştığınızdan emin olun.

## 10. Swing ile Grafik Kullanıcı Arayüzüne Giriş

Dersin kalan kısmında hoca, basit çerçevelerin (frame) ve panellerin nasıl kullanıldığını göstererek temel bir fikir vermek istedi. Hocaya göre GUI, Swing ya da başka web tabanlı Java teknolojileriyle yazılabilir; derste Swing öğretilir.

### 10.1 Swing ve MVC

Java'da GUI için farklı çatılar (framework) vardır; bunlardan biri Swing'dir. Swing, model-görünüm-denetleyici (Model View Controller, MVC) tasarım kalıbını kullanır. Tasarım kalıbı, programları yazarken izlenen bir yapıdır ve farklı tasarım kalıpları vardır. MVC'de:

- Model sınıfı ham bilgiyi tutar.
- Görünüm (view) sınıfı bu verinin farklı gösterimlerinden sorumludur.
- Denetleyici (controller) sınıfları kullanıcı ile yazılım arasındaki etkileşimi sağlar.

Swing ile kod yazarken ilk iş boş bir çerçeve oluşturmaktır. Sonra bu çerçevenin üzerine bir panel getirilir.

### 10.2 SimpleWindow

Slayttaki açıklama: `javax.swing.JFrame` sınıfı temel bir pencereyi temsil eder; kendi pencerelerinizi bu sınıftan kalıtımla oluşturursunuz (ekrandan, 01:35:00).

```java
package oop08;
import javax.swing.*;
@SuppressWarnings("serial")
public class SimpleWindow extends JFrame {
    public static final int DEFAULT_WIDTH = 300;
    public static final int DEFAULT_HEIGHT = 200;
    public SimpleWindow( ) {
        setSize( DEFAULT_WIDTH, DEFAULT_HEIGHT );
    }
    public static void main(String[] args) {
        SimpleWindow window = new SimpleWindow( );
        window.setTitle("A Simple Window");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
    }
}
```

Sınıf `JFrame`'den türer. Çerçevenin genişliği ve yüksekliği sabit olarak tanımlanır ve yapıcıda `setSize` ile ayarlanır. `main` metodunda pencere nesnesi oluşturulur, başlık verilir ve `setVisible(true)` ile görünür yapılır. `EXIT_ON_CLOSE` ayarı sayesinde pencerenin X düğmesine basılınca program sonlanır. Hoca kodu Eclipse'te çalıştırıp program çalışırken kırmızı durdurma düğmesinin yandığını, X'e basınca programın durduğunu gösterdi.

> **Ders sonrası not:** Hoca `JFrame` için "abstract sınıf" dedi. `JFrame` (ve aşağıdaki `JPanel`) somut sınıflardır; doğrudan `new JFrame()` ile nesneleri oluşturulabilir. Derste yapılan, bu sınıflardan kalıtım alıp metotlarını ezmektir.

### 10.3 SizedWindowWithIcon

İkinci örnekte pencereye bir simge eklenir ve pencerenin boyutu ekranla orantılı yapılır (ekrandan, 01:40:00):

```java
package oop08;
import java.awt.*;
import javax.swing.*;

@SuppressWarnings("serial")
public class SizedWindowWithIcon extends JFrame {

    public SizedWindowWithIcon( ) {
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;

        setSize(screenWidth / 2, screenHeight / 2);

        setLocation(screenSize.width / 4, screenSize.height / 4);

        Image img = kit.getImage("icon.jpg");

        setIconImage(img);

        setTitle("A Sized Window With Icon");
    }

    public static void main(String[] args) {
        SizedWindowWithIcon window = new SizedWindowWithIcon( );
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
    }
}
```

<!-- BELİRSİZ: Karede ikinci import satırı daraltılmış görünüyor (import java.awt.*; ve devamı); javax.swing.* satırı JFrame kullanımından çıkarıldı. -->

Yapıcıda ekran boyutu sistemden alınır. Bunun için `Toolkit` sınıfının statik `getDefaultToolkit` metodu çağrılır; dönen nesneden tipi `Dimension` olan ekran boyutu alınır, ondan da yükseklik ve genişlik okunur. Pencere boyutu ekranın yarısı olarak ayarlanır ve pencere ekranın dörtte biri kadar içeriye konumlanır. Aynı `Toolkit` nesnesinin `getImage` metoduyla dosya sisteminden bir görüntü alınır ve `setIconImage` ile pencereye simge olarak konur. `setTitle`, `setIconImage`, `setLocation`, `setSize` metotlarının hepsi `JFrame`'den gelir; sınıf `JFrame`'den türediği için bunlara erişilebilir. Hoca kodu çalıştırıp pencerenin ekranla orantılı boyutta, başlıklı ve simgeli açıldığını gösterdi.

> **Ders sonrası not:** Hoca `Toolkit` sınıfının Swing çatısında olduğunu söyledi. `Toolkit` (ve `Dimension`, `Image`, `EventQueue`) `java.awt` paketindedir; karedeki `import java.awt.*;` satırı da bunu gösterir.

### 10.4 Çerçeve ve panel: NotHelloWorld

Üçüncü örnek çerçeve ile panelin birlikte kullanımını gösterir. Çerçeve sınıfı (ekrandan, 01:45:00):

```java
package oop08;
import javax.swing.*;

@SuppressWarnings("serial")
public class NotHelloWorldFrame extends JFrame {
    public NotHelloWorldFrame(){
        setTitle("NotHelloWorld");
        setSize(300, 200);
        NotHelloWorldPanel panel = new NotHelloWorldPanel();
        add(panel);
    }
}
```

Hocaya göre öğrenilecek ilk şey çerçeve, ikincisi paneldir. Çerçeve tek başına boş bir alandır; içine bir şey yazmak için bir panel nesnesi gerekir. Panel nesnesi oluşturulur ve `JFrame`'in `add` metoduyla çerçeveye eklenir. Panel genellikle çerçevenin yapıcısında eklenir.

Panel sınıfı (ekrandan, 01:50:00):

```java
package oop08;
import javax.swing.*;
import java.awt.*;
//A component that displays a message.
@SuppressWarnings("serial")
public class NotHelloWorldPanel extends JPanel {
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawString("Not a Hello, World program", 60, 80);
    }
}
```

<!-- BELİRSİZ: Karede import satırları daraltılmış; Graphics kullanımı için java.awt importu gerektiğinden eklendi. Karede drawString satırı hocanın gösterim için yoruma aldığı hâliyle görünüyor; 01:45:00 karesinde çalışan pencerede "Not a Hello, World program" yazısı görünüyor. -->

Panel sınıfı `JPanel`'den türer. `JPanel`'in `paintComponent` metodu panele bir şey yazmaktan ya da çizmekten sorumludur. Metotta önce üst sınıfın `paintComponent` metodu çağrılır, sonra `drawString` ile ekrana bir metin yazılır. Program çalıştırıldığında önce çerçeve oluşur, çerçevenin içinde panel nesnesi oluşur ve `paintComponent` otomatik çalışarak "Not a Hello, World program" yazısını panele çizer.

**Soru:** Panele verdiğimiz `g` parametresi tam olarak nedir? **Cevap:** Bu, `JPanel`'in kullandığı iç nesnelerden biridir. Bir `JPanel` nesnesi oluşturulduğunda arka planda bir `Graphics` nesnesi oluşur ve panel ekrana bir şey yazmak için bu nesneyi kullanır. Programcı bu nesneyi izlemekle ya da `paintComponent`'i çağırmakla sorumlu değildir; hangi parametreyle çağrılacağını `JPanel` bizim adımıza belirler. Bizim işimiz yalnız `paintComponent` metodunun içini doldurmaktır.

Hoca bunu `drawString` satırını yoruma alıp programı yeniden çalıştırarak gösterdi: Panel yine çerçeveye eklendi ama içi boş kaldı (ekrandan, 01:50:00). `paintComponent` ezilmese de panel eklenir; çünkü `JPanel` ve `JFrame` metotlarının hepsi varsayılan biçimde zaten uygulanmıştır. Programcı bu metotları, arayüzde görünmesini istediği şeylerle ezer (override). `paintComponent` ezilip içine metin yazdırılınca o metin görünmeyen panelin içinde görünür hâle gelir.

### 10.5 İsimsiz Runnable ve EventQueue.invokeLater

Hoca son olarak programın çalıştırılış biçimini gösterdi. `NotHelloWorld` sınıfının `main` metodunda çerçeveyi oluşturan kod bir `Runnable` nesnesinin `run` metoduna konmuştur. Hoca önce bu nesneyi isimli bir değişkene taşıdı (ekrandan, 01:55:00):

```java
package oop08;

import java.awt.*;
import javax.swing.*;
public class NotHelloWorld {
    public static void main(String[] args) {

        Runnable x =  new Runnable() {
            public void run() {
                NotHelloWorldFrame frame = new NotHelloWorldFrame();
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        };

        EventQueue.invokeLater( x );
    }
}
```

<!-- BELİRSİZ: Karede EventQueue.invokeLater( satırı yazılmakta ve parantez içi boş; x argümanı ve EventQueue için java.awt importu anlatıma göre tamamlandı. -->

Asıl kodda ise bu nesneye isim verilmez; `new Runnable() { ... }` ifadesinin tamamı doğrudan `invokeLater` çağrısının içine konur. Aynı kalıp `UIElements07_FileDialog` örneğinde görülür (ekrandan, 02:00:00):

```java
public static void main(String[] args) {
    EventQueue.invokeLater(new Runnable() {
        public void run() {
            UIElements07_FileDialog frame = new UIElements07_FileDialog();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }
    });
}
```

Hoca bunu iş parçacıklarıyla ilişkilendirdi: İş parçacıklarının kullanımını kolaylaştırmak için `ExecutorService` kullanılmıştı. Kullanıcı arayüzünde de Swing'in sunduğu `EventQueue` sınıfının `invokeLater` metodu vardır. `execute` gibi bu metoda da `Runnable` nesneleri verilir. Burada yapılan, arayüzdeki çerçeveyi bir iş parçacığı olarak çalıştırmaktır. Ayrı bir sınıf oluşturup ona `Runnable` arayüzünü uygulatmak yerine kod isimsiz bir `Runnable` nesnesine dönüştürülür. Bu iş parçacığı başka yerde kullanılmayacağı için ona isim vermeye gerek yoktur. Hocaya göre kullanıcı arayüzünde çok iş parçacıklı çalışmak için genel kullanım biçimi budur. Bu, bölüm 1'deki slaytta geçen "isimsiz iç sınıf" kullanımının bir örneğidir.

> **Ek bilgi (derste anlatılmadı):** Swing bileşenleri iş parçacığı açısından güvenli değildir; bu yüzden arayüzü oluşturan ve değiştiren kodun olay dağıtım iş parçacığında (Event Dispatch Thread) çalışması önerilir. `EventQueue.invokeLater`, verilen `Runnable`'ı bu iş parçacığında, sırası gelince çalıştırır.

### 10.6 Diğer arayüz öğeleri

Çerçeve ve panelden sonra düğme, metin kutusu gibi diğer arayüz öğeleri gelir. Hoca `UIElements07_FileDialog` örneğini çalıştırarak düğmeleri, bir metin kutusunu, dosya sisteminden dosya seçmeyi ve kaydetmeyi gösterdi. Panelin içine konan her şey panelin öğesi olur. Bu öğelerden gelen olayların (event) nasıl dinleneceğine dair kodlar `oop11` klasöründeki örneklerdedir. Hoca öğrencilerden bu kodları çalıştırıp anlamalarını istedi.

Karedeki `UIElements07_FileDialog` yapıcısının görünen kısmı (ekrandan, 02:00:00):

```java
public class UIElements07_FileDialog extends JFrame {
    private static final long serialVersionUID = 1L;
    public static final int DEFAULT_WIDTH = 400;
    public static final int DEFAULT_HEIGHT = 200;
    private JPanel panel, altPanel;
    private JFileChooser fileDialog;
    ...
    public UIElements07_FileDialog() {
        setTitle("FileDialogTest");
        setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(screenSize.width/10, screenSize.height/10);
        panel = new JPanel();
        panel.setLayout( new BorderLayout() );
        final JLabel isim = new JLabel("Bir dosya açınız.");
        panel.add(isim, BorderLayout.NORTH);
        ...
    }
}
```

<!-- BELİRSİZ: Karede JLabel metni bozuk kodlamayla ("açýnýz") görünüyor; "açınız" olarak düzeltildi. Yapıcının devamı karede görünmüyor. -->

`SizedWindowWithIcon`, `NotHelloWorldFrame`, `NotHelloWorldPanel` ve `NotHelloWorld` kodları ders sonrası OpenJDK ile hatasız derlendi; ekransız ortamda pencere açılamadığı için çalıştırılamadı. Derste hepsi Eclipse'te çalıştırıldı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:39): Private iç sınıf örneğinde dışarıdaki sınıfta neden `Employee` dizisi değil `Person` dizisi kullanılıyor?

> **Cevap (derste verildi):** `Employee` private tanımlandığı için dışarıdaki sınıf onun varlığını bilmez; `kisi.new Employee(...)` yazamaz. İç sınıf nesnesi, dış sınıfın public `enlist` metodu içinde oluşturulur. Dışarıdaki sınıf yalnız `Person` ve onun public metotlarını kullanır; üç `Person` nesnesiyle birlikte arka planda üç `Employee` nesnesi de oluşur.

**Soru 2** (ekrandan, 01:10:00): `MatchWithPool` örneğinde `newCachedThreadPool` yerine farklı boyutlarda sabit bir havuz (`newFixedThreadPool`) kullanmayı deneyin.

> **Çözüm (derste verilmedi):** `ExecutorService pool = Executors.newFixedThreadPool(n);` yazılır. `n = 4` ya da daha büyükse dört görev aynı anda başlar, çıktı satırları karışık gelir. `n = 1` ise havuzda tek iş parçacığı olduğu için görevler sırayla çalışır: önce "G.S. Rulez!" 10 kez, sonra "G.S. is the champ!" 10 kez, ardından diğerleri. `n = 2` ise ilk iki görev aynı anda çalışır, biri bitince sıradaki görev başlar. Her durumda her tezahürat toplam 10 kez yazılır.

**Soru 3** (ekrandan, 01:25:00): Bakiyesi 1000 olan bir hesaptan iki iş parçacığı aynı anda biri 100, diğeri 50 çekmeye çalışırsa ne olabilir?

> **Cevap (derste verildi):** İki iş parçacığı da `getBalance()` ile 1000 okuyabilir. Biri bakiyeyi $1000 - 100 = 900$, diğeri $1000 - 50 = 950$ yazar ve son yazan kazanır; bakiye doğru değer olan 850 yerine 900 ya da 950 kalır. Önlemek için `withdraw` ve `deposit` metotları `synchronized` yapılır; böylece metodu aynı nesnede aynı anda tek bir iş parçacığı yürütür.

**Soru 4** (derste sözlü, 01:47:34): `paintComponent` metoduna verilen `g` parametresi nedir?

> **Cevap (derste verildi):** `JPanel`'in arka planda oluşturup ekrana çizim için kullandığı `Graphics` nesnesidir. `paintComponent`'i hangi parametreyle çağıracağını Swing belirler; programcı yalnız metodun içini doldurur.

## Dersin Toparlaması

Ders üç konuyu kapsadı. İlk olarak iç sınıfların üç kullanım biçimi görüldü: private iç sınıfın nesnesini yalnız dış sınıf içinde oluşturmak, public iç sınıfı başka bir sınıftan import edip kullanmak ve private iç sınıfı dış sınıfın `enlist` gibi public bir metoduyla dışarıya gizli biçimde kullandırmak. Her durumda iç sınıf nesnesi bir dış sınıf nesnesine bağlıdır ve dış sınıfın private alanlarına erişebilir.

Ardından çok iş parçacıklı programlamaya geçildi. İş parçacığı durumları (`new`, `runnable`, `running`, `blocked`, `dead`), `Runnable` arayüzü ile `run` metodu, `Thread` nesnesi ve `start`, `java.util.concurrent` paketindeki `Executor`, `ExecutorService` ve `Executors` ile havuz kullanımı, `run` içinde istisnaların yakalanması zorunluluğu ve paylaşılan alanlarda yarış durumunu önleyen `synchronized` anahtar kelimesi işlendi. Son bölümde Swing ile GUI'ye giriş yapıldı: `JFrame` ile pencere, `JPanel` ve `paintComponent` ile içerik, `Toolkit` ile ekran boyutu ve simge, ve çerçeveyi isimsiz bir `Runnable` içinde `EventQueue.invokeLater` ile başlatma kalıbı gösterildi. Diğer arayüz öğeleri ve olay dinleme için `oop11` örnek kodlarının çalışılması önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
