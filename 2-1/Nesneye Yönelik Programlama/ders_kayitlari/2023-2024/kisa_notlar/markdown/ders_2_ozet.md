# Ders 2 Çalışma Özeti

## Genel Konular

- Primitif enum (sınırlı değer kümesi)
  - Bir değişkenin yalnız önceden belirlenmiş birkaç değeri alması gerektiğinde enum kullanılır. Slayttaki örnek pizza boyutlarıdır: small, medium, large, extra large (ekrandan, 00:15:00).
  - Bu değerleri `1, 2, 3, 4` gibi tamsayılarla ya da `S, M, L, X` gibi karakterlerle kodlamak hataya açıktır. Örneğin tamsayının varsayılan değeri 0 olduğundan, ilk değer verilmeyen bir boyut geçersiz bir değer taşır.
  - Tanım kendi Java dosyasında yapılır: `public enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE; }`. Kullanım: `Size s = Size.MEDIUM;` (ekrandan, 00:20:00).
  - Arka planda `Size` adında bir sınıf tanımlanmış ve bu sınıftan yalnız dört statik örnek oluşturulabileceği zorlanmış olur. `Size.Medium`, `MEDIUM` ya da `M` yazmak derleme hatası verir. Değerler büyük harfle yazılır ve her zaman enum tipinin adıyla birlikte kullanılır.
- Enum sınıfları
  - Enum aslında bir sınıf tanımıdır. Her enum üyesi o sınıfın bir örneğidir ve tanımlananlar dışında başka üye olamaz.
  - Enum'un üye alanları, metotları ve kurucuları olabilir. Farkı: kurucusu `private` olmalıdır.
  - Örnek değerlerin listesi (`NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);`) enum gövdesinin ilk satırı olmak zorundadır. Parantez içindeki değerler kurucuya giden parametrelerdir (ekrandan, 00:25:00).
- Tarife örneği: `Tariff`, `Subscription`, `Person`
  - `Tariff` enum'u kota, hız ve ücret alanlarını tutar. Bir kişi doğrudan tarifeye değil, bir aboneliğe (`Subscription`) bağlanır. Abonelik başlangıç tarihi gibi ayrıntılar ayrı bir varlık olduğu için ayrı bir sınıfla modellenir (ekrandan, 00:30:00).
  - `Person.subscribeTo(Tariff)` metodu, verilen tarifeyle yeni bir `Subscription` nesnesi oluşturur. Bu, hazır bir nesneyi atayan setter yerine, üye alanın kurucusunu çağırmaya yetecek bilgiyi alıp nesneyi metot içinde kuran bir yöntemdir.
  - `Subscription` kurucusunda `begin = new Date();` çalışır. `java.util.Date` varsayılan kurucusu, kodun çalıştığı anın tarih ve saatini tutar (ekrandan, 00:40:00).
  - Bir tarifenin ücreti `setFee` ile artırıldığında, o tarifeye bağlı bütün aboneler değişikliği hemen görür. Çünkü hepsi aynı statik örneğe bağlıdır.
  - Enum'un sağladığı yarar: üst yönetimin belirlediği tarifeler dışında yeni bir tarife kimse tarafından tanımlanamaz. Kurallar ve sınırlar kodla zorlanır, hata olasılığı azalır.
- `toString` metoduna ilk bakış
  - Bir sınıfta `toString()` yazılırsa, o sınıfın nesnesi `println` içine yalnız adıyla verildiğinde bu metot otomatik çağrılır. Daha önce kullanılan `introduceSelf` metodunun yerini alır.
- Çokluk (multiplicity) soru-cevabı
  - Sınıf şemasındaki `1` çoklukları yalnız ilişkinin o ucundaki nesne sayısını söyler. Her abonelik tek bir tarifeye bağlıdır, ama farklı abonelikler aynı tarifeye bağlanabilir. Çokluk, nesnelerin aynı ya da farklı olduğunu söylemez.
- Kalıtım (inheritance)
  - Gerçek dünyada çocuk genetik özellikleri ebeveyninden alır. Nesneye yönelikte kalıtım, var olan bir sınıftan yeni sınıf oluşturma yoludur ve sınıf düzeyinde bir ilişkidir (ekrandan, 00:10:00).
  - UML gösterimi: alt sınıftan üst sınıfa giden düz çizgi ve içi boş üçgen ok ucu. Okun yönüne dikkat edilir (ekrandan, 01:05:00).
  - Adlar: A için parent class, super class, base class; B için child class, sub class, derived class. Türkçede genelde üst sınıf ve alt sınıf denir.
  - Üst sınıfın bütün alanları ve metotları alt sınıfa geçer, ama alt sınıf miras aldığı `private` üyelere doğrudan erişemez.
  - `protected` üyeler alt sınıflardan erişilebilir, diğer sınıflara kapalıdır. Derste ve sınavda `protected` kullanmak gerekmez; aşırı kullanılmamalıdır.
- Kalıtımın kuralları
  - Alt sınıf üst sınıftan gelen bir üyeyi reddedemez. Miras alınan metotların gövdesi değiştirilebilir; buna overriding (geçersiz kılma) denir. `final` metotlar ve `private` metotlar override edilemez. Alanlar override edilmez.
  - Alt sınıfa yeni alanlar ve metotlar eklenebilir.
  - Alt sınıftan da alt sınıf türetilebilir. Oluşan ağaç yapısına kalıtım hiyerarşisi denir. Slayt örneği: `Person` altında `Student`, `Employee`, `Retired`; `Employee` altında `Director`, `PartTime` (ekrandan, 01:15:00).
  - Hiyerarşi çok derin yapılmamalıdır. Kök sınıftaki bir değişiklik bütün alt kuşaklara yayılır (kırılgan üst sınıf sorunu). Hocaya göre beş altı seviye kabul edilebilir, yedi ve üstü sorun çıkarır.
- Kalıtımın etkileri
  - Genelleme-özelleme ilişkisi: çocuk, ebeveynin özelleşmiş ve daha yetenekli hâlidir; ebeveyn, çocuklarının genelleşmiş hâlidir.
  - Yerine geçebilirlik: ebeveyn beklenen her yerde çocuk kullanılabilir. Bu yüzden kalıtıma IS-A ilişkisi de denir. Örnekler: `Car` altında `StationWagon`, `Racing`, `Jeep`; `Printer` altında `DotMatrix`, `Laser`, `InkJet` (ekrandan, 01:20:00).
- Kalıtımın yanlış kullanımı
  - Kalıtım sınıf düzeyinde ve çalışma sırasında değiştirilemeyen ağır bir ilişkidir. Yalnız açık bir genelleme-özelleme ya da IS-A ilişkisi varsa kullanılır; yoksa association, aggregation, composition gibi nesne düzeyindeki ilişkiler tercih edilir.
  - Renkli düğme örneği: gri `GUI Button`'dan `Red`, `Yellow`, `Purple` alt sınıfları türetmek yanlıştır. Değişen yalnız renk olduğu için `RGB` sınıfı (`red, green, blue : int`) oluşturulur ve düğmeye `color : RGB` alanıyla bire bir bağlanır (ekrandan, 01:30:00).
  - Hasta-doktor örneği: `Doctor`'ı `Patient`'tan türetmek, tedavi kayıtlarının doktora da geçmesine yol açar. Doğru model: ortak bilgiler (`name, TCID, cellNr, birth`) bir `Person` üst sınıfına taşınır; `Doctor` (`diplomaNr`) ve `Patient` (`treatments : Treatment[]`) ondan türetilir (ekrandan, 01:35:00).
- Çok biçimlilik (polymorphism)
  - Tipi `Person` olan bir dizide `Student`, `Employee`, `Retired` nesneleri bulunabilir. Her nesnenin `introduceSelf` metodu çağrıldığında, her nesne en özelleşmiş biçimiyle davranır. Hangi metodun çalışacağına çalışma zamanında karar verilir (ekrandan, 01:45:00).
  - Override edilmiş bir metodun üst sınıftaki hâline `super` referansıyla erişilir.
- `super` ile kurucu ve metot çağrısı (uygulama)
  - Örnek: `Person` (`name`), ondan türeyen `Employee` (`salary`), ondan türeyen `Manager` (`bonus`) ve `main` metodunu içeren `Company` (ekrandan, 02:05:00).
  - Alt sınıf, üst sınıfın `private` alanına atama yapamaz. Çözüm alanı `protected` yapmak ya da üst sınıfa setter eklemek değil, üst sınıfın kurucusunu `super(name)` ile çağırmaktır. Bu çağrı alt sınıf kurucusunun ilk satırı olmalıdır ve yalnız bir kez yapılabilir.
  - `Manager.getSalary()` içinde yalnız `getSalary()` yazmak metodun kendini sonsuz çağırmasına ve `StackOverflowError`'a yol açar. Doğrusu `return super.getSalary() + bonus;` (ekrandan, 02:20:00 ve 02:55:00).
  - `Employee[]` dizisine konan yönetici, `getSalary` çağrıldığında maaşına primini ekleyerek döndürür: 8000 + 2500 = 10500 (ekrandan, 02:35:00).
  - `Employee` tipindeki dizi referansıyla `setBonus` çağrılamaz. Yöneticiye prim ya ayrı bir `Manager` referansıyla verilir ya da primi de alan aşırı yüklenmiş (overloaded) bir kurucu yazılır.
- `final` sınıf, `Object` sınıfı ve `toString`
  - `final` olarak işaretlenen bir sınıftan alt sınıf türetilemez; derleyici "cannot subclass the final class" hatası verir.
  - `java.lang.Object` bütün sınıfların örtük üst sınıfıdır. Sanal makine nesneleri yönetebilmek için bu sınıfa ihtiyaç duyar.
  - `toString` override edilmezse çıktı `paket.SinifAdi@onaltilik_sayi` biçimindedir (örneğin `week07b.Manager@1c4af82c`) (ekrandan, 02:45:00). `toString` override edildiğinde ad ve maaş yazılır.
  - `Employee`'de `toString` içinde `getSalary()` çağrıldığı için, `toString`'i override etmeyen `Manager` bu metodu miras alır ve yine primli maaşını gösterir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Enum değer listesi ilk satırdır
  - Enum içinde örnek tanımları en başta gelmek zorundadır; diğer üyelerin sırası serbesttir.
- Kişiyi tarifeye doğrudan bağlamamak
  - Abonelik, kendi bilgileri (başlangıç tarihi, ek paketler) olan ayrı bir varlıktır; ayrı bir sınıfla modellenir.
- Çokluk yalnız sayı söyler
  - `1` çokluğu, ilişkinin ucundaki nesnelerin aynı ya da farklı olduğunu söylemez. Hoca bu noktanın çok önemli olduğunu belirtti.
- Kalıtım reddedilemez
  - Hoca, inheritance'ın Türkçesinin "miras" değil "kalıtım" olmasını şöyle açıkladı: bir kişi gözlerinin rengini ebeveyninden alır ve bunu reddedemez, ama renkli lensle görünüşünü değiştirebilir (override). Miras kalan bir eşya ise reddedilip bağışlanabilir.
- Kalıtımı az ve dikkatli kullanmak
  - Deneyimli tasarımcılar kalıtımı yalnız açık bir IS-A ilişkisi varsa seçer. "Değişen neyse onu modelle" kuralı uygulanır.
  - Gereksinim metni sonuna kadar okunmadan kalıtım kurulmamalıdır (hasta-doktor örneği).
- `protected` kullanmamak
  - Bir üst sınıf, ileride türetilecek alt sınıfları bilmemelidir. Alanları sırf alt sınıflar için `protected` yapmak yanlıştır; `super` ile kurucu çağrılır.
- `super(...)` ilk satırdır
  - Sınav sorusunda alt sınıfın kurucusu gösterilmese bile, üst sınıfın parametreli kurucusu varsa alt sınıfa uygun bir kurucu yazılıp parametre `super(...)` ile aktarılmalıdır. Hoca bunu "gizli bilgi" olarak nitelendirdi.
- Overriding ve overloading karıştırılmamalı
  - Overloading her sınıfta yapılabilir; overriding ise kalıtım hiyerarşisi gerektirir.
- Tip dönüştürme (typecasting)
  - İleride öğrenilecek, ama yalnız birkaç özel durumda kullanılacak; derste tercih edilmeyecek.
- Tasarım kalıpları
  - Kalıtımın doğru kullanımı her tasarım kalıbının parçasıdır. Hoca, yazılım geliştirme mesleği için tasarım kalıplarının çalışılmasını önerdi.

## Kısa Tekrar Notları

- Enum: sınırlı değer kümesi; her değer sınıfın bir statik örneğidir.
- Enum kurucusu `private`; değer listesi enum gövdesinin ilk satırıdır.
- Enum'un alanları, metotları, getter'ları olabilir.
- `toString()` yazılırsa `println(nesne)` onu otomatik çağırır.
- Çokluk sayı söyler, nesnelerin aynı ya da farklı olduğunu söylemez.
- Kalıtım: sınıf düzeyinde, tek yönlü; UML'de içi boş üçgen ok alt sınıftan üst sınıfa.
- Alt sınıf üst sınıfın `private` üyelerine doğrudan erişemez.
- Override: gövde değişir, imza değişmez; `final` ve `private` metotlar override edilemez.
- Hiyerarşiyi derin yapma (kırılgan üst sınıf sorunu).
- Kalıtım = genelleme-özelleme = IS-A; çocuk ebeveynin yerine geçebilir.
- Değişen yalnız bir özellikse kalıtım değil, ayrı sınıf ve ilişki kullan (renkli düğme, `RGB`).
- Ortak bilgiyi ortak bir üst sınıfa taşı (Person, Doctor, Patient).
- Polymorphism: üst sınıf tipindeki referansla en özelleşmiş metot çalışır, karar çalışma zamanındadır.
- `super(...)`: alt sınıf kurucusunun ilk satırı, yalnız bir kez.
- `super.metot()`: override edilen metodun üst sınıftaki hâli; yazılmazsa sonsuz özyineleme ve `StackOverflowError`.
- Üst sınıf tipindeki dizi referansıyla alt sınıfa özgü metot çağrılamaz.
- `final class` türetilemez.
- `Object` bütün sınıfların örtük üst sınıfıdır; `toString` varsayılanı `paket.Sinif@hash`.

## Detaylı Açıklamalar

- Primitif enum ve enum sınıfı
  - Bir değişkenin yalnız belli değerleri almasını sağlamak için tamsayı ya da karakter kodlaması kullanmak, değişkende yanlış bir değerin (0 ya da `m` gibi) kalmasına izin verir. Enum bu hatayı derleme zamanına taşır: tanımlı değerler dışında bir şey yazılırsa kod derlenmez.
  - Nesneye yönelik dillerde enum, tam bir sınıftır. Slayttaki tarife enum'u (ekrandan, 00:25:00):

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

  - Değerler kota (GB), hız (Mbit/s) ve aylık ücret (TL) sırasıyla verilir. `NETFREE` kotasızdır (kota alanı 0), hızı 4, ücreti 60'tır. `NET4` 4 GB kotalı, 8 hızlı ve 30 ücretlidir. `NET6` 6 GB, 8 ve 40'tır. Derste çalıştırılan sürümde ayrıca `setFee` ve `toString` metotları vardı.
  - UML şemasında `«enum» Tariff` kutusu, `Subscription` ile `Tariff` arasında `1`-`1` yönlü ilişki, `Person` ile `Subscription` arasında `1`-`1` yönlü ilişki gösterilir (ekrandan, 00:30:00).
- Abonelik sınıfı
  - Derste çalıştırılan `Subscription` sınıfı (ekrandan, 00:40:00):

```java
package week07;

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

  - Test programında iki kişi `NET4` tarifesine abone edildi, ücret önce 35'e sonra 40'a çıkarıldı, üçüncü bir kişi `NETFREE` tarifesine abone edildi. Çıktıda `NET4` abonelerinin ücreti 35 ve sonra 40, `NETFREE` abonesinin kotası 0, hızı 4, ücreti 60 olarak görüldü. Bütün başlangıç tarihleri aynı saniyedir, çünkü program bir saniyeden kısa sürede biter (ekrandan, 02:25:00). <!-- BELİRSİZ: Test sınıfının ve Person sınıfının tam kodu karelerde okunmadı; akış altyazıdan ve konsol çıktısından kuruldu. -->
- Kalıtımın mekanizması ve etkileri
  - Önceki ilişkiler (association, aggregation, composition) tek tek nesneler arasındaydı; örneğin bir galeriye araba eklenip çıkarılabiliyordu. Kalıtım ise bir kez tanımlandığında bütün sınıfı etkiler.
  - Alt sınıf üst sınıfın yapabildiği her şeyi yapabilir ve fazlasını yapar. Bu yüzden üst sınıf beklenen her yere alt sınıf nesnesi verilebilir. İstasyon vagonu yük taşımada, yarış arabası hızda, cip arazide daha iyidir, ama hepsi birer arabadır. Nokta vuruşlu, lazer ve mürekkep püskürtmeli yazıcıların hepsi aynı belgeyi basabilir, sonuçları farklıdır.
  - Bir cip nesnesi sonradan istasyon vagonuna dönüştürülemez. Yapılabilecek olan, cipin durum bilgisinden yeni bir istasyon vagonu nesnesi oluşturmaktır; bu iki nesne bellekte ayrı yerlerdedir. Kalıtımın "ağır" bir ilişki olmasının nedeni budur.
- Kurucularda `super`
  - Derste yazılan `Employee` kurucusu üst sınıfın kurucusunu çağırır:

```java
public class Employee extends Person {
    private int salary;
    public Employee( String name, int salary ) {
        super( name );
        this.salary = salary;
    }
    public int getSalary() { return salary; }
    public void setSalary( int salary ) { this.salary = salary; }
}
```

  - `super(name)` satırı ikinci sıraya alınırsa Eclipse "Constructor call must be the first statement in a constructor" hatası verir.
  - `Manager`, `super` ile yalnız doğrudan ebeveyni olan `Employee`'nin kurucusuna erişir (ekrandan, 02:55:00):

```java
public class Manager extends Employee {
    private int bonus;
    public Manager( String name, int salary ) {
        super( name, salary );
    }
    public Manager( String name, int salary, int bonus ) {
        super( name, salary );
        this.bonus = bonus;
    }
    public void setBonus( int bonus ) { this.bonus = bonus; }
    public int getSalary( ) {
        return super.getSalary() + bonus;
    }
}
```

- Çok biçimli dizi
  - `Company.main` içinde `Employee[] staff = new Employee[3];` dizisine önce maaşı 8000, primi 2500 olan bir yönetici, sonra maaşları 7500 ve 7000 olan iki çalışan konur. `for (Employee author : staff)` döngüsüyle her elemanın adı ve `getSalary()` sonucu yazdırılır. Çıktı: yönetici 10500, çalışanlar 7500 ve 7000 (ekrandan, 02:35:00). Bu sonuç derleyiciyle çalıştırılarak doğrulandı.
  - For-each döngüsü klasik `for (int i = 0; i < staff.length; i++)` döngüsüyle aynı işi yapar.
- `toString` ve `Object`
  - `toString` override edilmeden `System.out.println(author)` yazıldığında paket ve sınıf adı, `@` ve onaltılık bir sayı basılır. Aynı nesne iki ayrı referansla (`staff[0]` ve `boss`) yazdırıldığında aynı sayı görülür; bu hata ayıklamada işe yarar (ekrandan, 02:45:00).
  - `Person`'da `return name;`, `Employee`'de `return getName() + " " + getSalary();` biçiminde `toString` yazıldığında çıktı yine ad ve maaş olur, yönetici 10500 görünür (ekrandan, 02:50:00). `Employee`'deki sürüm `super.toString() + " " + getSalary()` olarak da yazılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
