# Ders 8 Çalışma Özeti

## Genel Konular

- Enum (numaralandırma) kavramı
  - Bazı değişkenler yalnız sınırlı bir değer kümesinden değer almalıdır: pizza boyu (küçük, orta, büyük, çok büyük), tişört bedeni gibi.
  - Bu değerleri `1, 2, 3, 4` gibi tamsayılarla ya da `S, M, L, X` gibi karakterlerle kodlamak hataya açıktır; değişkene `0` ya da `m` gibi yanlış bir değer kolayca atanabilir (ekrandan, 00:05:00).
  - Enum, arayüz (interface) gibi özel bir sınıf türüdür; tanımlanırken `class` anahtar sözcüğü yazılmaz, `enum` yazılır.
- İlkel (primitive) enum
  - Gövdede yalnız izin verilen değerler yazılır: `public enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE; }` (ekrandan, 00:05:00).
  - Kullanım: `Size s = Size.MEDIUM;` Enum adı, nokta ve değerin adı yazılır.
  - Aslında `Size` adlı bir sınıf tanımlanmış ve bu sınıftan yalnız dört statik örnek oluşturulabileceği zorunlu kılınmıştır. `Size.Medium`, `MEDIUM` ya da `M` yazılamaz.
  - Yapıcı, alan ve metot görünmese de enum yine bir sınıftır; bu en basit biçimidir.
- Normal (sınıf gibi yazılan) enum
  - Enum'un her üyesi o sınıfın bir örneğidir (nesnesidir); tanımlı olanlardan başka üye olamaz.
  - Enum da normal sınıflar gibi alan, metot ve yapıcı içerebilir; enum yapıcısı `private` olmalıdır (ekrandan, 00:15:00).
  - Sabitlerin listesi enum gövdesinin ilk satırı olmak zorundadır.
  - Örnek: `Tariff` enum'u, `NETFREE(0,4,60)`, `NET4(4,8,30)`, `NET6(6,8,40)` sabitleriyle; her sabit yapıcıya üç argüman (kota, hız, ücret) geçirilerek oluşturulan bir nesnedir.
- Enum'un UML gösterimi
  - Soyut sınıfta `abstract`, arayüzde `interface` yazıldığı gibi enum'da sınıf adının yanında `enum` yazılır; sınıf adı, alanlar ve metotlar bölümleri yine vardır, ek olarak izin verilen nesneler en başta listelenir.
  - Örnekte bir kişinin bir aboneliği, bir aboneliğin de bir tarifesi vardır (sahiplik ilişkisi).
- Enum'un oyun durumunda kullanımı (Craps örneği)
  - `private enum Status { CONTINUE, WON, LOST };` ile oyun durumu üç değerle sınırlanır (ekrandan, 00:25:00).
  - `switch` ile ilk zarın toplamına göre durum belirlenir, `while (gameStatus == Status.CONTINUE)` döngüsü oyun bitene kadar zar atar.
- `values()` ve `EnumSet.range`
  - `Book.values()` enum'un bütün sabitleri üzerinde dolaşmayı sağlar (ekrandan, 00:30:00).
  - `java.util.EnumSet` sınıfının `range(ilk, son)` metodu iki sabit arasındaki (ikisi dahil) sabitleri verir.
- Vize öncesi örnek kodlar
  - `Tariff`, `Person`, `Subscription` ve `Test` sınıflarının Eclipse'te gösterimi.
  - `Shape` arayüzü, onu uygulayan `Point`, `Point`'ten türeyen `Circle` ve `Circle`'dan türeyen `Cylinder` ile kalıtım ve çok biçimlilik.

## Hocanın Özellikle Vurguladığı Kısımlar

- Enum ne zaman kullanılır?
  - Bir değişkene yalnız belirli, sınırlı değerlerin atanabileceğinden eminsek enum kullanılır.
- Enum bir sınıftır
  - Normal enum'da yapıcı, alanlar, getter metotları bulunur; fark, nesnelerin (izin verilen değerlerin) sınıfın başında yapıcı çağrılarak tanımlanmasıdır.
  - `Tariff.NET4` yazmak, bu referansın gösterdiği nesneyi verir; nesne olduğu için `getQuota()` gibi metotları çağrılabilir.
- Shape, Point, Circle, Cylinder örneği
  - Hoca bu örneğin arayüz ile normal sınıf farkını ve çok biçimliliği anlamak için çok önemli olduğunu, mutlaka çalışılmasını söyledi.
  - `Shape` tipindeki bir dizinin hücreleri `Point`, `Circle` ve `Cylinder` nesnelerini gösterebilir; döngüde her nesne için o nesnenin sınıfındaki (ya da miras aldığı) metot çalışır.
- Kodların denenmesi
  - Slaytlardaki ve paylaşılan bütün kodlar, sınıflar ve metotları Eclipse ya da başka bir editörde denenmeli ve rahatça anlaşılır hale gelmelidir.

## Kısa Tekrar Notları

- Enum: sınırlı değer kümesi için özel sınıf; `class` yerine `enum` yazılır.
- İlkel enum yalnız değer listesi içerir: `enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE; }`.
- Enum sabitleri o enum sınıfının statik örnekleridir; yeni örnek oluşturulamaz.
- Normal enum'da sabitler ilk satırdadır, yapıcı `private`'tır, alan ve metot olabilir.
- `Tariff.NET4` gibi erişim, önceden oluşturulmuş nesnenin referansını verir.
- UML'de enum sınıfı `enum` etiketiyle gösterilir.
- `Enum.values()` tüm sabitleri, `EnumSet.range(a, b)` aradaki sabitleri sırayla verir.
- Arayüzdeki metotlar zaten soyuttur; `abstract` yazılmaz, gövde yazılmaz. Arayüz `implements` ile uygulanır, `extends` ile değil.
- Kalıtım zinciri: `Point implements Shape`, `Circle extends Point`, `Cylinder extends Circle`; dolayısıyla üç nesnenin de tipi aynı zamanda `Shape`'tir.
- `Circle` yalnız `area()` metodunu geçersiz kılar, `volume()` metodunu `Point`'ten miras alır; `Cylinder` ikisini de geçersiz kılar.

## Detaylı Açıklamalar

Enum, bir değişkenin alabileceği değerlerin önceden ve kesin olarak bilindiği durumlar içindir. Slayttaki pizza örneğinde boylar tamsayıyla ya da harfle kodlanabilir, ama bu durumda değişkene anlamsız bir değer atamak çok kolaydır. Enum ile `Size` adlı bir tip tanımlanır ve bu tipteki bir değişken yalnız `SMALL`, `MEDIUM`, `LARGE`, `EXTRA_LARGE` değerlerinden birini alabilir (ekrandan, 00:05:00):

```java
public enum Size {
    SMALL, MEDIUM, LARGE, EXTRA_LARGE;
}

Size s = Size.MEDIUM;
```

Bu "ilkel" kullanımda gövdede yapıcı, alan, metot ya da `main` görünmez; yalnız değerler yazılır. Ama arka planda `Size` bir sınıftır ve bu dört değer o sınıfın dört statik örneğidir.

Normal enum'da sınıfın bütün parçaları görünür. `Tariff` örneğinde her sabit, yapıcıya kota, hız ve ücret geçirilerek oluşturulmuş bir nesnedir (ekrandan, 00:15:00):

```java
package nyp08;
public enum Tariff {
    NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);   // ilk satır olmak zorunda
    private int quota, speed, fee;
    private Tariff( int quota, int speed, int fee ) {
        this.quota = quota; this.speed = speed; this.fee = fee;
    }
    public int getQuota() { return quota; }
    public int getSpeed() { return speed; }
    public int getFee() { return fee; }
}
```

`Tariff.NETFREE` yazıldığında kotası 0, hızı 4, ücreti 60 olan nesne elde edilir. Test sınıfında `Tariff tariff4 = Tariff.NET4;` ile bir yerel değişkene bu nesnenin referansı atanır, sonra iki `Person` nesnesi oluşturulup `subscribeTo` metoduyla biri `tariff4`'e, diğeri `Tariff.NETFREE`'ye abone edilir ve ikisi de yazdırılır (ekrandan, 00:20:00). `Subscription` sınıfı bir `Tariff` alanı ve `java.util.Date` tipinde başlangıç tarihi tutar; `toString` metodu `java.lang.Object`'in `toString` metodunu geçersiz kılar (ekrandan, 00:35:00).

Craps oyunu örneğinde enum bir sınıfın içinde `private enum Status { CONTINUE, WON, LOST };` olarak tanımlanır. İlk atışta toplam 7 ya da 11 ise oyuncu kazanır, 2, 3 ya da 12 ise kaybeder; diğer toplamlarda bu toplam "point" olur ve oyun `CONTINUE` durumuyla sürer. Döngüde point tekrar gelirse kazanılır, önce 7 gelirse kaybedilir (ekrandan, 00:25:00).

`Book` örneğinde enum'un altı sabiti kitap adı ve telif yılıyla oluşturulur. `for (Book book : Book.values())` bütün sabitleri, `for (Book book : EnumSet.range(Book.JHTP, Book.CPPHTP))` ise ilk dört sabiti dolaşır (ekrandan, 00:30:00).

Son bölümde vize için faydalı bir örnek incelendi. `Shape` arayüzü `area()`, `volume()` ve `getName()` metotlarını tanımlar. `Point` bu arayüzü uygular, `x` ve `y` alanlarını `protected` tanımlar, `area()` ve `volume()` için `0.0` döndürür. `Circle`, `Point`'i genişletip `radius` alanını ekler ve alanı $\pi r^2$ ile hesaplayan `area()` metodunu geçersiz kılar. `Cylinder`, `Circle`'ı genişletip yükseklik ekler, hem `area()` hem `volume()` metodunu geçersiz kılar. Test sınıfında üç nesne `Shape[]` dizisine konur ve döngüde her biri için ad, alan ve hacim yazdırılır; her çağrıda nesnenin gerçek sınıfındaki metot çalışır. Bu, çok biçimliliğin (polymorphism) temel örneğidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
