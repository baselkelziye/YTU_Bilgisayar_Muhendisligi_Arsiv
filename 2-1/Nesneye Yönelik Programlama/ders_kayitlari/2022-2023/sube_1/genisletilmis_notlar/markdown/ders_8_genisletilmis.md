# Ders 8 Genişletilmiş Notu: Enum Sınıfları ve Vize Öncesi Örnek Kodlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Enum Kavramı: Sınırlı Değer Kümesi
- 2. İlkel (Primitive) Enum
- 3. Normal Enum: Sınıf Olarak Enum
- 4. Enum'un UML Gösterimi ve Kullanımı: Tariff Örneği
- 5. Sınıf İçinde İlkel Enum: Craps Oyunu
- 6. Alan ve Yapıcı İçeren Enum: Book Örneği, values() ve EnumSet.range
- 7. Eclipse'te Tariff, Person ve Subscription Kodları
- 8. Vize Öncesi Örnek: Shape Arayüzü, Point, Circle, Cylinder
- Örnek Sorular

## 1. Enum Kavramı: Sınırlı Değer Kümesi

Dersin konusu numaralandırma (enumeration, kısaca enum) sınıflarıdır. Hoca, daha önce özel bir sınıf türü olarak arayüzü (interface) gördüklerini, enum'un da benzer biçimde özel bir sınıf olduğunu söyleyerek başladı.

Bir sınıfın veri üyesi olarak kullanılan bir değişkenin bazen yalnız belirli değerleri alması istenir. Bu durumda değişkenin "sınırlı bir değer kümesi" tuttuğu söylenir. Slayttaki örneklerde (ekrandan, 00:05:00):

- Pizza dört boyda satılabilir: küçük, orta, büyük, çok büyük.
- Benzer biçimde bir tişörtün bedeni küçük, orta ya da büyük olabilir.

Bu boylar elbette `1, 2, 3, 4` tamsayılarıyla ya da `S, M, L, X` karakterleriyle kodlanabilir. Ama bu yaklaşım hataya açıktır: değişkene `0` ya da `m` gibi yanlış bir değer atamak çok kolaydır. Bir değişkenin izin verilen değerleri belli bir aralıkla sınırlıysa enum tipi kullanılır.

Hoca enum'un iki biçimde kullanılabileceğini belirtti: "ilkel" (primitive) enum ve sınıf olarak yazılan "normal" enum.

## 2. İlkel (Primitive) Enum

İlkel enum'da gövdede yalnız izin verilen değerler yazılır. Slayttaki örnek `Size.java` dosyasıdır (ekrandan, 00:05:00):

```java
public enum Size {
    SMALL, MEDIUM, LARGE, EXTRA_LARGE;
}
```

Kodda kullanımı:

```java
Size s = Size.MEDIUM;
```

Burada `Size` bir tip olarak kullanılır. Bu tipte bir yerel değişken tanımlandığında, değeri olarak yalnız enum'da listelenen değerlerden biri seçilebilir. Değer almak için enum'un adı, nokta ve değerin adı yazılır; `Size.MEDIUM` bu değeri döndürür.

Hoca bunun aslında "en basit sınıf" olduğunu vurguladı: yapıcı, veri üyesi bölümü, üye metotlar ya da `main` metodu görünmez, yalnız değişkenin alabileceği değerler yazılır. Slayttaki açıklamaya göre aslında `Size` adlı bir sınıf tanımlanmış ve bu sınıfın yalnız dört statik örneğinin oluşturulabileceği zorunlu kılınmıştır. Bu yüzden `Size s = Size.Medium`, `MEDIUM` ya da `M` gibi yazımlar geçersizdir (ekrandan, 00:05:00). Hoca ayrıca böyle bir enum'un başka bir sınıfın içinde de tanımlanabileceğini söyledi.

## 3. Normal Enum: Sınıf Olarak Enum

İkinci kullanım biçiminde enum, alanları, yapıcısı ve metotlarıyla tam bir sınıf gibi yazılır. Slayttaki kurallar şunlardır (ekrandan, 00:15:00):

- Öğrenilen ilkel enum da aslında bir sınıf tanımıdır.
- Enum'un her üyesi o sınıfın bir örneğidir (instance).
- Önceden tanımlananlar dışında enum'un başka üyesi olamaz.
- Bir enum tipi, diğer normal sınıflar gibi üye alanlara, metotlara ve yapıcılara sahip olabilir.
- Enum sınıfının yapıcısı `private` olmalıdır.

Slayttaki örnek (ekrandan, 00:15:00):

```java
package nyp08;
public enum Tariff {
    NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);
    private int quota, speed, fee;
    private Tariff( int quota, int speed, int fee ) {
        this.quota = quota; this.speed = speed; this.fee = fee;
    }
    public int getQuota() { return quota; }
    public int getSpeed() { return speed; }
    public int getFee() { return fee; }
}
```

Slaytta sabitlerin bulunduğu satır kırmızı çerçeveyle işaretlenmiş ve yanına "Bu, kodun ilk satırı olmak zorunda!" notu yazılmıştır. Arayüzde olduğu gibi burada da `class` anahtar sözcüğü yoktur; yalnız `public enum Tariff` yazılır.

Hoca, süslü parantezlerin içinde bir sınıfta beklenen her şeyin bulunduğunu anlattı: veri üyeleri (kota, hız, ücret), yapıcı ve getter metotları. Bu yüzden enum bir sınıftır; arayüz gibi özel bir sınıftır. Normal sınıftan tek temel farkı, bu enum sınıfının alabileceği değerlerin baştan atanmasıdır.

Bu değerlerin her biri bir nesnedir. Her birine farklı bir ad verilmiş olsa da aslında her satırda enum sınıfının yapıcısı üç argümanla çağrılır. Böylece `NETFREE`, `NET4` ve `NET6` üç ayrı nesne olur; `Tariff` sınıfının tutabileceği olası değerler bunlardır. Örneğin `Tariff.NETFREE` yazıldığında kotası 0, hızı 4, ücreti 60 olan nesne elde edilir. Bu nesne `Tariff` sınıfının bir nesnesi olduğu için `getQuota()`, `getSpeed()`, `getFee()` gibi getter metotları da çağrılabilir.

> **Ek bilgi (derste anlatılmadı):** Java'da enum yapıcısına erişim belirleyicisi yazılmasa da yapıcı örtük olarak `private` kabul edilir; `public` ya da `protected` yazmak derleme hatası verir. Bu yüzden enum dışından `new Tariff(...)` ile yeni bir sabit oluşturulamaz.

## 4. Enum'un UML Gösterimi ve Kullanımı: Tariff Örneği

### 4.1 UML gösterimi

Hoca enum sınıfının UML sınıf diyagramında nasıl gösterildiğini anlattı. Soyut sınıfta `abstract`, arayüzde `interface` yazıldığı gibi enum sınıfında da `enum` yazılır. Normal UML sınıf gösteriminde olduğu gibi üç bölüm vardır: sınıf adı, veri üyeleri bölümü ve üye metotlar bölümü (yapıcı ve getter metotları burada görülür). Enum'a özgü fark, sınıfın alabileceği değerlerin en başta yazılmasıdır. Diyagramda `Tariff` sınıfının üç nesne değeri vardır; her biri için parantez içindeki sayılar yapıcıya geçirilen parametrelerdir ve sabit adı oluşturulan nesnenin referansıdır.

<!-- BELİRSİZ: UML diyagramının bulunduğu slayt (yaklaşık 00:17:09-00:19:21) karelerde yok; aşağıdaki ilişki açıklaması yalnız altyazıdan alındı. -->

Diyagramdaki ilişkiler altyazıya göre şöyledir:

| Sınıf | İlişki | Sınıf | Açıklama |
|---|---|---|---|
| Person | 1 - 1 | Subscription | Bir kişinin bir aboneliği vardır |
| Subscription | 1 - 1 | Tariff (enum) | Bir aboneliğin bir tarifesi vardır |

Hoca enum bir sınıf olduğu için nesneler arası bütün ilişki türlerinin burada da geçerli olduğunu, bu örnekte bir sahiplik ilişkisi bulunduğunu söyledi.

### 4.2 Test sınıfında kullanım

Slayttaki test kodu (ekrandan, 00:20:00; örnek kişi adları genel adlarla değiştirildi):

```java
public class Test {
    public static void main(String[] args) {
        Tariff tariff4 = Tariff.NET4;
        Person kisi1 = new Person("Kişi Bir");
        kisi1.subscribeTo(tariff4);
        Person kisi2 = new Person("Kişi İki");
        kisi2.subscribeTo(Tariff.NETFREE);
        System.out.println(kisi1);
        System.out.println(kisi2);
    }
}
```

Adım adım:

- `Tariff tariff4 = Tariff.NET4;` satırı `Tariff`'in `NET4` nesnesini verir; bu nesnenin referansı `tariff4` yerel değişkenine atanır.
- Yeni bir `Person` nesnesi oluşturulur ve bellek adresi (referansı) bir değişkene atanır.
- Bu değişkenle kişinin `subscribeTo` metodu çağrılır. Metot `Tariff` tipinde bir nesne alır; burada `NET4` nesnesini gösteren `tariff4` referansı geçirilir.
- İkinci kişi oluşturulur ve `subscribeTo` ile doğrudan `Tariff.NETFREE` nesnesine abone edilir.
- Son olarak iki kişi nesnesi yazdırılır.

## 5. Sınıf İçinde İlkel Enum: Craps Oyunu

Bu örnek, bir sınıfın içinde tanımlanan ilkel enum'u gösterir. Slayttaki kod (ekrandan, 00:25:00):

```java
import java.util.Random;

public class Craps
{
   // create random number generator for use in method rollDice
   private static final Random randomNumbers = new Random();

   // enumeration with constants that represent the game status
   private enum Status { CONTINUE, WON, LOST };

   // constants that represent common rolls of the dice
   private static final int SNAKE_EYES = 2;
   private static final int TREY = 3;
   private static final int SEVEN = 7;
   private static final int YO_LEVEN = 11;
   private static final int BOX_CARS = 12;

   // plays one game of craps
   public static void main( String[] args )
   {
      int myPoint = 0; // point if no win or loss on first roll
      Status gameStatus; // can contain CONTINUE, WON or LOST

      int sumOfDice = rollDice(); // first roll of the dice

      // determine game status and point based on first roll
      switch ( sumOfDice )
      {
         case SEVEN: // win with 7 on first roll
         case YO_LEVEN: // win with 11 on first roll
            gameStatus = Status.WON;
            break;
         case SNAKE_EYES: // lose with 2 on first roll
         case TREY: // lose with 3 on first roll
         case BOX_CARS: // lose with 12 on first roll
            gameStatus = Status.LOST;
            break;
         default: // did not win or lose, so remember point
            gameStatus = Status.CONTINUE; // game is not over
            myPoint = sumOfDice; // remember the point
            System.out.printf( "Point is %d\n", myPoint );
            break; // optional at end of switch
      } // end switch

      // while game is not complete
      while ( gameStatus == Status.CONTINUE ) // not WON or LOST
      {
         sumOfDice = rollDice(); // roll dice again

         // determine game status
         if ( sumOfDice == myPoint ) // win by making point
            gameStatus = Status.WON;
         else
            if ( sumOfDice == SEVEN ) // lose by rolling 7 before point
               gameStatus = Status.LOST;
      } // end while

      // display won or lost message
      if ( gameStatus == Status.WON )
         System.out.println( "Player wins" );
      else
         System.out.println( "Player loses" );
   } // end main

   // roll dice, calculate sum and display results
   public static int rollDice()
   {
      // pick random die values
      int die1 = 1 + randomNumbers.nextInt( 6 ); // first die roll
      int die2 = 1 + randomNumbers.nextInt( 6 ); // second die roll

      int sum = die1 + die2; // sum of die values

      // display results of this roll
      System.out.printf( "Player rolled %d + %d = %d\n",
         die1, die2, sum );

      return sum; // return sum of dice
   } // end method rollDice
} // end class Craps
```

Hoca, `private enum Status` yazıldıktan hemen sonra süslü parantezin açılıp kapandığını, normalde bir sınıfta veri üyeleri, yapıcılar ve metotlar beklenirken burada yalnız bu enum değişkenine atanabilecek değerlerin bulunduğunu belirtti: `CONTINUE`, `WON`, `LOST`.

`main` metodunda tipi `Status` olan `gameStatus` değişkeni tanımlanır. Sonra dış sınıfın `rollDice` metodu çağrılır; bu metot iki zarın toplamını tamsayı olarak döndürür. Toplama göre `switch` içindeki ilgili `case` çalışır ve `gameStatus` üç değerden birine ayarlanır. `while` döngüsünün koşulu `gameStatus == Status.CONTINUE` kontrolüdür; değer `switch`'in bir dalında atanmıştır, döngüde de güncellenir.

> **Ders sonrası not:** Hoca ilk atış için kabaca "toplam 11 ise kazanır, değilse kaybeder, hiçbiri değilse devam eder" dedi. Ekrandaki koda göre doğrusu şudur: ilk atışta toplam 7 ya da 11 ise kazanılır; 2, 3 ya da 12 ise kaybedilir; diğer toplamlarda bu toplam "point" olarak saklanır ve durum `CONTINUE` olur. Döngüde point tekrar gelirse kazanılır, point'ten önce 7 gelirse kaybedilir.

Slayttaki örnek çıktılardan ikisi (ekrandan, 00:25:00):

```text
Player rolled 5 + 6 = 11
Player wins
```

```text
Player rolled 2 + 6 = 8
Point is 8
Player rolled 5 + 1 = 6
Player rolled 2 + 1 = 3
Player rolled 1 + 6 = 7
Player loses
```

Kod OpenJDK ile derlenip çalıştırıldı; çıktılar rastgele olduğu için her çalıştırmada farklıdır, ama biçim ve kurallar slayttakiyle aynıdır.

Hocanın özeti şudur: bir enum tipine yalnız belirli, sınırlı değerlerin atanabileceğinden eminsek enum kullanırız.

## 6. Alan ve Yapıcı İçeren Enum: Book Örneği, values() ve EnumSet.range

Bu kez daha karmaşık, normal bir enum sınıfı incelendi. Slayttaki iki dosya (ekrandan, 00:30:00):

```java
// Fig. 8.10: Book.java
// Declaring an enum type with constructor and explicit instance fields
// and accessors for these fields

public enum Book
{
   // declare constants of enum type
   JHTP( "Java How to Program", "2012" ),
   CHTP( "C How to Program", "2007" ),
   IW3HTP( "Internet & World Wide Web How to Program", "2008" ),
   CPPHTP( "C++ How to Program", "2012" ),
   VBHTP( "Visual Basic 2010 How to Program", "2011" ),
   CSHARPHTP( "Visual C# 2010 How to Program", "2011" );

   // instance fields
   private final String title; // book title
   private final String copyrightYear; // copyright year

   // enum constructor
   Book( String bookTitle, String year )
   {
      title = bookTitle;
      copyrightYear = year;
   } // end enum Book constructor

   // accessor for field title
   public String getTitle()
   {
      return title;
   } // end method getTitle

   // accessor for field copyrightYear
   public String getCopyrightYear()
   {
      return copyrightYear;
   } // end method getCopyrightYear
} // end enum Book
```

```java
// Fig. 8.11: EnumTest.java
// Testing enum type Book.
import java.util.EnumSet;

public class EnumTest
{
   public static void main( String[] args )
   {
      System.out.println( "All books:\n" );

      // print all books in enum Book
      for ( Book book : Book.values() )
         System.out.printf( "%-10s%-45s%s\n", book,
             book.getTitle(), book.getCopyrightYear() );

      System.out.println( "\nDisplay a range of enum constants:\n" );

      // print first four books
      for ( Book book : EnumSet.range( Book.JHTP, Book.CPPHTP ) )
         System.out.printf( "%-10s%-45s%s\n", book,
             book.getTitle(), book.getCopyrightYear() );
   } // end main
} // end class EnumTest
```

Hoca yine `enum`'dan sonra `class` yazılmadığını hatırlattı. Bir sınıfta görülmesi beklenen her şey vardır: veri üyeleri (`title`, `copyrightYear`), iki parametreli yapıcı ve getter metotları. Bunlara ek olarak enum'un alabileceği sınırlı değerler, yani altı nesne en başta tanımlanır. Her nesne için yapıcı çağrılır ve değerler geçirilir.

`EnumTest` sınıfında iki for-each döngüsü vardır:

- Birincisi `Book.values()` üzerinde döner. Enum tiplerinde bu çağrı, sınıfa atanmış bütün değerler (altı nesne) üzerinde sırayla dolaşmayı sağlar. Döngü gövdesinde nesnenin `getTitle()` ve `getCopyrightYear()` metotları çağrılıp ekrana yazılır.
- İkincisi `EnumSet` sınıfını kullanır; bu yüzden `java.util.EnumSet` içe aktarılır. Hoca, daha önce görülen `Math`, `String` ve `Random` gibi bu sınıfın da bilinmesi gereken metotları olduğunu söyledi. `range` metodu ilk ve son sabit verilerek bu ikisi arasındaki bütün nesneleri alır. `EnumSet.range(Book.JHTP, Book.CPPHTP)` ilk dört kitabı verir; döngü bunları sırayla `book` yerel değişkenine atar ve gövdeyi çalıştırır.

Slayttaki çıktı (ekrandan, 00:30:00); kod derlenip çalıştırıldığında aynı çıktı elde edildi:

```text
All books:

JHTP      Java How to Program                          2012
CHTP      C How to Program                             2007
IW3HTP    Internet & World Wide Web How to Program     2008
CPPHTP    C++ How to Program                           2012
VBHTP     Visual Basic 2010 How to Program             2011
CSHARPHTP Visual C# 2010 How to Program                2011

Display a range of enum constants:

JHTP      Java How to Program                          2012
CHTP      C How to Program                             2007
IW3HTP    Internet & World Wide Web How to Program     2008
CPPHTP    C++ How to Program                           2012
```

## 7. Eclipse'te Tariff, Person ve Subscription Kodları

Hoca daha sonra Eclipse'e geçip `nyp08` paketindeki `Person`, `Subscription`, `Tariff` ve `Test` dosyalarını gösterdi.

`Person` sınıfında iki veri üyesi, bir yapıcı, bir getter metodu, bir `toString` metodu ve `subscribeTo` metodu vardır. `subscribeTo` metodu bir `Tariff` nesnesinin referansını alır; bu referansla yeni bir `Subscription` nesnesi oluşturulur ve kişinin alanına atanır.

<!-- BELİRSİZ: Person.java kodu karelerde görünmüyor; yapısı yalnız altyazıdan anlatıldı. -->

`Subscription` sınıfı (ekrandan, 00:35:00):

```java
package nyp08;

import java.util.*;

public class Subscription {
    private Tariff tariff;
    private Date begin;

    public Subscription(Tariff tariff) {
        this.tariff = tariff;
        begin = new Date();
    }

    public String toString() {
        return "Tariff: " + tariff.toString() + ", begin: " + begin;
    }
}
```

Abonelik bir `Tariff` nesnesi kullanır; bu yüzden tipi `Tariff` olan bir alan tanımlanır. Başlangıç alanı `Date` tipindedir, bu yüzden `java.util.Date` sınıfı gerekir. Hoca sınıfın tam adını yazmamak için `import java.util.*;` kullandığını, yıldızın `java.util` altındaki her şeyin dahil edileceği anlamına geldiğini açıkladı. `toString` metodu `java.lang.Object`'in `toString` metodunu geçersiz kılar, bazı metinleri birleştirip sonucu döndürür.

Eclipse'teki `Tariff` enum'u slayttakiyle aynı yapıdadır: alanlar, yapıcı, getter ve setter metotları ve en başta nesne biçiminde yazılmış üç sınırlı değer. `Tariff.` yazıldığında editör enum'un alabileceği bütün seçenekleri gösterir. Test metodunda `NET4` nesnesi bir yerel değişkene atanır, bir kişi bu tarifeye abone edilir, ardından bu tarife nesnesinin ücreti bir setter ile değiştirilir. İkinci kişi `NETFREE` tarifesine abone edilir ve iki kişi yazdırılır. `println` ile kişi nesnesi yazdırılınca `java.lang.Object`'in `toString` metodunu geçersiz kılan `toString` metodu çağrılır.

Konsoldaki çıktının biçimi (ekrandan, 00:35:00; kişi adları ve tarih genel ifadeyle değiştirildi):

```text
<Kişi Bir>, Tariff: Quota: 4, speed: 8, fee: 35, begin: <tarih>
<Kişi İki>, Tariff: Quota: 0, speed: 4, fee: 60, begin: <tarih>
```

Birinci satırda `NET4` tarifesinin ücreti 30 değil 35 görünür; bu, test kodunda ücretin setter ile değiştirilmesinin sonucudur.

<!-- BELİRSİZ: Eclipse'teki Tariff.java (setter ve "Quota: ..., speed: ..., fee: ..." biçiminde toString) ve Test.java'nın tam kodu karelerde görünmüyor; setter adı ve geçirilen değer altyazıdan net değil, 35 değeri konsol çıktısından çıkarıldı. -->

> **Ek bilgi (derste anlatılmadı):** Enum sabitleri programda tek örnek olarak bulunur. Bu yüzden bir enum sabitinin alanı setter ile değiştirilirse (örneğin `NET4`'ün ücreti), o sabiti kullanan bütün kod yeni değeri görür. Enum alanlarının genellikle `final` tanımlanması bu yüzden önerilir; `Book` örneğinde alanlar `final`'dır.

Hoca enum konusunun zor olmadığını, ilkel enum ile normal enum arasındaki farkın anlaşılmasının önemli olduğunu söyleyerek bu bölümü kapattı.

## 8. Vize Öncesi Örnek: Shape Arayüzü, Point, Circle, Cylinder

Hoca enum ile konu anlatımını bitirdi ve vize için faydalı olabilecek örnek kodlara geçti. Örnek `interfaceExample` paketindedir ve `Shape`, `Point`, `Circle`, `Cylinder`, `Test` dosyalarından oluşur.

### 8.1 Shape arayüzü

```java
package interfaceExample;

public interface Shape {
   public double area();
   public double volume();
   public String getName();
}
```

(ekrandan, 00:40:00)

Arayüzde de `enum`'da olduğu gibi `class` anahtar sözcüğü yoktur. Hoca arayüzün amacını hatırlattı: arayüzdeki bütün metotlar zaten soyuttur. Bir sınıfa birden fazla "bakış açısı" kazandırmak istenirse her biri farklı bir bakış açısı sağlayan birden çok arayüz tanımlanabilir; bunların hepsini uygulayan (implements) bir sınıf bütün bu bakış açılarına sahip olur.

Arayüzdeki metotların hepsi soyut olduğu için `abstract` anahtar sözcüğü eklenmez, metot gövdesi de yazılmaz: süslü parantez açılıp kapatılmaz, yalnız metot imzası yazılır.

### 8.2 Point sınıfı

`Point` normal bir sınıftır ve `Shape` arayüzünü uygular. Hoca arayüzlerle `extends` değil yalnız `implements` kullanıldığını hatırlattı. `Point`'in iki alanı (`x` ve `y`) `protected` tanımlanmıştır; iki parametreli bir yapıcısı, getter ve setter metotları, ayrıca `area()`, `volume()` ve `getName()` metotları vardır. Dosyanın görünen kısmı (ekrandan, 00:55:00):

```java
    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public double area() {
        return 0.0;
    }

    public double volume() {
        return 0.0;
    }

    public String getName() {
        return "Point";
    }
}
```

> **Ders sonrası not:** Hoca önce `protected` alanlara alt sınıfın doğrudan erişemeyeceğini söyledi, hemen ardından düzeltti: alanlar `private` olsaydı erişemezdi; `protected` oldukları için `Point`'i genişleten alt sınıflar `x` ve `y`'ye doğrudan erişebilir. Doğrusu ikinci söylenendir (`protected` üyelere aynı paketteki sınıflar da erişebilir).

### 8.3 Circle sınıfı

`Circle`, `Point`'i genişletir; bu normal sınıflarla yapılan kalıtımdır. Hoca kalıtımın normal sınıflarla, soyut sınıflarla ve arayüzlerle yapılabileceğini hatırlattı. Görünen kod (ekrandan, 00:45:00):

```java
package interfaceExample;

public class Circle extends Point{

    protected double radius;

    public Circle() {
        //no code necessary
    }

    public Circle(double r, int x, int y) {
        this.x = x;
        this.y = y;
        this.radius = r;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double area() {
        // ...
```

`Point`'ten gelen `x` ve `y` alanlarına ek olarak `Circle`'ın kendine ait `radius` alanı vardır. Üç parametreli yapıcı, iki parametreyi üst sınıftan miras alınan `x` ve `y`'ye, birini `radius`'a atar; bu, `Circle` `Point`'i genişlettiği için üst sınıfın bütün veri üyelerini miras almasıyla mümkündür.

Önemli metot `area()`'dır. Hoca daire alanının $\pi r^2$ olduğunu, $r$'nin yarıçap olduğunu söyledi.

<!-- BELİRSİZ: Circle.area() gövdesi karede görünmüyor (satır 25'te kesiliyor); formül altyazıdan alındı. -->

`Point` nesnesi üzerinde `area()` çağrılırsa `Point`'in metodu çalışır. `Circle` ise `area()` metodunu geçersiz kılar (override), ama `volume()` metodunu geçersiz kılmaz; onu `Point`'ten olduğu gibi miras alır.

### 8.4 Cylinder sınıfı

`Cylinder`, `Circle`'ı genişletir; yine normal sınıflarla kalıtımdır. `Circle`'ın sahip olduklarına ek olarak yükseklik (height) alanı vardır. Böylece `Cylinder`, `x` ve `y` koordinatlarını (`Circle`'ın `Point`'ten miras aldığı) ve yarıçapı üst sınıfı `Circle`'dan miras alır. Getter ve setter metotlarının yanında hem `area()` hem `volume()` geçersiz kılınır: silindirin alanını ve hacmini hesaplayan formüller bu metotlardadır.

<!-- BELİRSİZ: Cylinder.java kodu ve alan/hacim formülleri karelerde görünmüyor. -->

> **Ek bilgi (derste anlatılmadı):** Yarıçapı $r$, yüksekliği $h$ olan silindirin hacmi $\pi r^2 h$, toplam yüzey alanı $2\pi r^2 + 2\pi r h$ ile hesaplanır. Derste gösterilen kodun büyük olasılıkla bu formülleri kullandığı düşünülebilir, ama kod karede görünmediği için doğrulanamadı.

### 8.5 Test sınıfı ve çok biçimlilik

Test sınıfının görünen kısmı (ekrandan, 00:50:00):

```java
package interfaceExample;

public class Test {

    /**
     * @param args
     */
    public static void main(String[] args) {

        Point point = new Point(4, 5);

        Circle circle = new Circle(3.5, 4, 5);

        Cylinder cylinder = new Cylinder(5, 3.5, 4, 5);

        Shape arrayOfShapes [];

        arrayOfShapes = new Shape[3];

        arrayOfShapes[0] = point;
        arrayOfShapes[1] = circle;
        arrayOfShapes[2] = cylinder;

        String output = "";
        // ...
```

Hoca adımları şöyle anlattı:

- Önce bir `Point` nesnesi oluşturulur, referansı yerel değişkene atanır; nesnenin alanları yalnız `x` ve `y`'dir.
- Sonra bir `Circle`, ardından bir `Cylinder` nesnesi oluşturulur ve referansları ilgili tipteki yerel değişkenlere atanır.
- `Cylinder`, `Circle`'ı genişlettiği için silindir yalnız silindir değil, aynı zamanda bir dairedir. `Circle`, `Point`'i genişlettiği için daire aynı zamanda bir noktadır. `Point`, `Shape`'i uyguladığı için noktanın tipi aynı zamanda `Shape`'tir. Dolayısıyla daire ve silindirin de tipi `Shape`'tir. Üç nesnenin ortak noktası hepsinin `Shape` tipinde olmasıdır.
- Üç elemanlı bir `Shape` dizisi oluşturulur. Bu noktada hücreler boştur; hiçbir nesneyi göstermezler, her hücre `null` tutar.
- 20-22. satırlarda nokta, daire ve silindir nesnelerinin referansları sırayla dizinin hücrelerine atanır. Artık dizinin tipi `Shape`'tir, ama gösterdiği nesnelerden biri nokta, biri daire, biri silindirdir.
- Klasik bir for döngüsü sayacı sıfırdan dizinin uzunluğuna kadar artırır; gövdede hücredeki nesnenin adı (`getName()`), alanı (`area()`) ve hacmi (`volume()`) alınıp birleştirilir ve yazdırılır.

<!-- BELİRSİZ: Test.java'nın döngü ve çıktı kısmı (satır 25 sonrası) ile Cylinder yapıcısının parametre sırası karelerde görünmüyor; Cylinder(5, 3.5, 4, 5) çağrısındaki ilk değerin yükseklik olduğu büyük olasılıkla doğrudur ama doğrulanamadı. -->

Döngünün yinelemeleri:

- Birinci yinelemede `Point` nesnesiyle karşılaşılır; `area()` ve `volume()` çağrıları `Point`'teki metotları çalıştırır ve ikisi de sıfır döndürür.
- İkinci yinelemede `Circle` nesnesi gelir. `area()` çağrısı `Point`'in `area()` metodunu geçersiz kılan `Circle.area()` metodunu çalıştırır. `Circle`'da `volume()` yoktur; peki nasıl çağrılabilir? `Circle`, `Point`'i genişlettiği için `Point`'in bütün metotları artık `Circle`'ın da metotlarıdır; bu yüzden `Point`'ten miras alınan `volume()` çalışır.
- Üçüncü yinelemede `Cylinder` nesnesi gelir. `getName()`, `area()` ve `volume()` çağrılır; bu sınıfta metotların hepsi uygulanmış olup üst sınıfın `area()` ve `volume()` metotlarını geçersiz kılar.

> **Hocanın vurgusu:** Bu örnek, arayüz ile normal sınıf arasındaki farkı ayırt etmeye ve çok biçimlilik (polymorphism) kavramını anlamaya yardım eder; çok önemlidir ve mutlaka çalışılmalıdır. Slaytlardaki ve paylaşılan bütün kodlar, sınıflar ve metotlarıyla birlikte Eclipse ya da başka bir editörde denenmelidir.

Nokta ve daire kısmı için kodun görünen bölümleri tamamlanarak OpenJDK ile denendi (tamamlayan ajan; daire alanı $\pi r^2$ alınarak): `Point(4, 5)` için alan ve hacim `0.0`, `Circle(3.5, 4, 5)` için alan $\pi \cdot 3.5^2 \approx 38.48$, hacim `Point`'ten miras alındığı için `0.0` çıkar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:42:07-00:42:24): `Shape` arayüzündeki metotlar için süslü parantez açıp bir gövde yazmak gerekir mi? `abstract` anahtar sözcüğü eklenmeli mi?

> **Çözüm:** Hocanın cevabı: hayır. Arayüzdeki bütün metotlar soyut metotlardır; soyut metodun gövdesi yazılmaz ve `abstract` sözcüğünü eklemeye gerek yoktur, yalnız metot imzası yazılır.

**Soru 2** (derste sözlü, 00:54:42-00:55:14): `Circle` sınıfında `volume()` metodu yoktur. `Shape` dizisindeki bir `Circle` nesnesi için `volume()` nasıl çağrılabilir ve hangi metot çalışır?

> **Çözüm:** Hocanın cevabı: `Circle`, `Point`'i genişlettiği için `Point`'in bütün metotları `Circle`'ın da metotlarıdır. `volume()` çağrısında `Point`'ten miras alınan metot çalışır ve `0.0` döner. `area()` ise `Circle`'da geçersiz kılındığı için `Circle.area()` çalışır.

## Dersin Toparlaması

Bu derste enum sınıfları işlendi. Enum, bir değişkenin yalnız önceden belirlenmiş, sınırlı değerleri alabilmesini sağlayan özel bir sınıftır. İlkel biçiminde gövdede yalnız değerler yazılır; normal biçiminde enum alanlar, `private` bir yapıcı ve metotlar içerir, sabitler ise ilk satırda yapıcı çağrılarak oluşturulan nesnelerdir. Enum'un UML'de `enum` etiketiyle gösterildiği, `values()` ile bütün sabitlerin, `EnumSet.range` ile bir aralığın dolaşılabildiği görüldü. `Tariff`, `Craps` ve `Book` örnekleri bu kullanımları somutlaştırdı.

Dersin son bölümünde `Shape` arayüzü ve `Point`, `Circle`, `Cylinder` kalıtım zinciriyle arayüz uygulama, metot geçersiz kılma ve `Shape` tipinde bir dizi üzerinden çok biçimlilik tekrar edildi. Hoca birinci vizeye kadar olan konuların enum ile tamamlandığını, sonraki konunun generic sınıflar olacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
