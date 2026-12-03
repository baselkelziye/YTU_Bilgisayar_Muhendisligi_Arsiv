# Ders 12 Genişletilmiş Notu: İstisna Yönetimi, Tür Dönüşümü ve Dosyalarla Çalışma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri yapılarının kısa tekrarı
- 2. İstisna yönetimi: amaç ve sınıf ağacı
- 3. try-catch-finally yapısı
- 4. İlk örnek: dosyadan şekil okuma
- 5. Kendi istisna sınıfımızı yazmak ve istisna fırlatmak
- 6. Person ve ImpossibleInfo örneği
- 7. Tür dönüşümü (typecasting)
- 8. Market rafı örneği: instanceof ve Calendar
- 9. Dosyalarla çalışma: istisnalar ve dosya yönetimi
- 10. Akışlarla I/O işlemleri
- 11. Serileştirme: Arkadas örneği
- 12. Bağlı listeyi serileştirmek
- Örnek Sorular
- Dersin Toparlaması

## 1. Veri yapılarının kısa tekrarı

Ders, slaytlar İngilizce olmak üzere çevrim içi olarak işlendi. Hoca konuya girmeden önce önceki derste tamamlanan veri yapılarını hatırlattı. Dönemin başında veri nesnelerinin dizilerde nasıl düzenlenebileceği gösterilmiş, ardından `LinkedList` ve `ArrayList` veri yapıları örneklerle anlatılmıştı.

`Vector`, `ArrayList` ile tamamen aynı işlevleri sunar; tek farkı iş parçacığı güvenli (thread-safe) olmasıdır. Bu nedenle çok iş parçacıklı bir programda `ArrayList` yerine `Vector` kullanılmalıdır. Aynı ilişki `HashMap` ile `Hashtable` arasında da vardır: `Hashtable` aynı fonksiyonlara sahiptir ama iş parçacığı güvenlidir; çok iş parçacıklı programda `HashMap` yerine `Hashtable` kullanılır. `HashMap` için derste örnek verilmiş, `Hashtable` için verilmemişti.

Hoca bu dersin konularını istisna yönetimi, tür dönüşümü ve dosyalarla çalışma olarak sıraladı; iç sınıflar, çok iş parçacıklı programlama ve grafik kullanıcı arayüzlerinin sonraki derse kaldığını söyledi.

## 2. İstisna yönetimi: amaç ve sınıf ağacı

### 2.1 Neden istisna yönetimi?

Program çalışırken hatalar oluşabilir. Bunlar kullanıcıdan, dosya sisteminden ya da üzerinde çalışılan dosyadan, bellekten kaynaklanabilir. İstenen şey, böyle bir hata olduğunda programın tamamen durmamasıdır. Hata ele alınır: kullanıcıya bir bildirim gösterilir ya da programın çalışmayı sürdürmesi için önleyici bir işlem yapılır. İstisna yönetiminin kullanılma nedeni budur.

### 2.2 İstisna sınıfları ve kalıtım ağacı

Veri yapısı sınıfları gibi istisna sınıfları da Java'nın çekirdek kütüphanesinde hazır bulunur. Her istisna türü Java'da bir sınıfla modellenir. Slayttaki ağaç (ekrandan, 00:25:00) metin olarak şöyledir:

```text
Throwable
├── Error                 (unchecked)
└── Exception
    ├── IOException       (checked)
    └── RuntimeException  (unchecked)
```

<!-- BELİRSİZ: Hoca Throwable için "interface, so class, abstract class" diye kararsız ifade kullandı; Java'da Throwable somut bir sınıftır. -->

Diyagramdaki bazı sınıflar "checked", bazıları "unchecked" etiketlidir:

- **Denetlenen (checked) istisna:** Bu türden bir istisna fırlatabilen kod mutlaka `try-catch` bloğu içine alınmalıdır (ya da aşağıda görüleceği gibi `throws` ile çağırana bırakılmalıdır).
- **Denetlenmeyen (unchecked) istisna:** Kodu `try-catch` içine almak zorunlu değildir. Ama alınırsa, hata oluştuğunda program çalışmaya devam edebilir.

### 2.3 Üç önemli istisna grubu

Hoca her istisna sınıfının belirli bir hata türünden sorumlu olduğunu belirterek üç grubu açıkladı:

- **`java.lang.Error`:** Programın dışında oluşan hatalardan sorumludur. Bunlar Java Sanal Makinesi ya da çalışılan ortamla ilgili olabilir. Programımızla ilgili değildir ama programın çalışmasını etkileyebilir. Genellikle bu hatalar ele alınmaz; kapsamımızın dışındadır.
- **`java.lang.RuntimeException`:** Denetlenmeyen istisnadır. Ele alınması zorunlu değildir ama ele alınırsa programın çalışmayı sürdürmesine yardım eder. Örnekler: bir bölmede paydanın sıfır olması, `null` olan bir referans üzerinden metot çağırmak (`NullPointerException`), dizide bulunmayan bir indise erişmek (indeks sınır dışı hatası).
- **Denetlenen istisna (`IOException` grubu):** Giriş/çıkışla ilgili bir hata söz konusu olduğunda kod `try-catch` içine alınmalıdır. Bu istisna mutlaka ele alınmalıdır.

## 3. try-catch-finally yapısı

### 3.1 try ve catch

`try` bloğuna hata üretebilecek kod yazılır. Bu kodda ilgili türde bir hata oluşursa hata, istisna sınıfı tarafından yakalanır ve `catch` bloğu çalışır. `catch` bloğuna yazılan kod, programın tamamen durmasını önlemek için çalıştırılır. Slayttaki genel yapı (ekrandan, 00:30:00):

```java
try {
    /* error-prone methods */;
}
catch( AnException e ) {
    /* Dealing with error */
}
```

### 3.2 Hatayı çağırana bırakmak: throws

Programcı denetlenen bir istisnayı hatanın oluştuğu metotta ele almamayı seçebilir. Ancak birinin sonunda onu ele alması gerekir; bu kişi o metodu çağıran yerdir. Bu durumda metodun tanımına `throws` ve istisna sınıfının adı eklenir (ekrandan, 00:30:00):

```java
aMethod(...) throws AnException {
    /* error-prone methods */
}
```

Böylece `aMethod`'u çağıran metot, çağrıyı `try-catch` içine almak zorunda kalır.

### 3.3 Birden çok catch

Bir kod parçası birden fazla türde hata üretebilir; örneğin hem çalışma zamanı istisnası hem de I/O istisnası. Bu nedenle bir `try` bloğunun ardından birden çok `catch` gelebilir. Hata oluşunca ona karşılık gelen istisna sınıfı onu yakalar ve yalnız o `catch` bloğu çalışır. Ardından Java Sanal Makinesi `try-catch` yapısından sonraki kodu çalıştırmaya devam eder.

### 3.4 finally

`try-catch` yapısının son bölümü `finally` olabilir. `try` bloğunda hata oluşsa da oluşmasa da `finally` bloğu çalışır. Hata yoksa `try` bittikten sonra, hata varsa ilgili `catch` bloğu çalıştıktan hemen sonra `finally` çalışır.

Hoca `finally` için temiz çıkış örneğini verdi: klavyeden girdi almak için bir `Scanner` nesnesi oluşturulur ve iş bitince kapatılır, çünkü klavye ile bellek arasındaki kanalın sürekli açık kalması istenmez. Bağlantı kapatma gibi işler, her durumda çalışacağı için `finally` bloğuna konur.

### 3.5 printStackTrace

Her istisna sınıfında `printStackTrace()` adlı bir metot vardır. Hoca bunu `toString` ya da `System.out.println` gibi bir yazdırma metodu olarak tanıttı: hatayla ilgili bilinmesi gereken her şeyi konsola yazar. `catch` bloklarında kullanıcıyı bilgilendirmek için çağrılabilir.

## 4. İlk örnek: dosyadan şekil okuma

Slayttaki örnek (ekrandan, 00:35:00):

```java
public class ExceptionExample01 {
    MyScreenRenderer graphics;
    MyCADfile myFile;
    //Other methods of this class are omitted
    public void parseMyCADfile( String fileName ) {
        try {
            graphics = new MyScreenRenderer();
            myFile = openFile( fileName );
            MyFigure figs[ ] = myFile.readFromFile( );
            drawFigures( figs );
            myFile.close();
        }
        catch( IOException e ) {
            System.out.println("An IO exception has occurred"+
                " while opening or reading from file:"+
                e.toString( ) );
            e.printStackTrace( );
            System.exit(1); //Multithreaded, allows finally to be run
        }
        finally {
            graphics.releaseSources();
        }
    }
}
```

Sınıfın iki alanı sınıf türündedir (karmaşık türler): `MyScreenRenderer` ve `MyCADfile`. `try` bloğunda bir `MyScreenRenderer` nesnesi oluşturulur, `openFile` ile `MyCADfile` türünde bir dosya elde edilir, dosyadan şekiller okunur, `drawFigures` ile çizilir ve dosya kapatılır. `openFile` ve `drawFigures` sınıfın burada gösterilmeyen diğer metotlarıdır. Dosya erişimi bir I/O işlemi olduğundan denetlenen istisna söz konusudur ve `try-catch` zorunludur; yakalanan tür `IOException`'dır. `catch` bloğu yalnız konsola mesaj yazmakla kalmaz, `printStackTrace()` ile hatanın ayrıntılarını da yazar ve ardından programdan çıkar.

> **Ders sonrası not:** Hoca, `catch` içinde `System.exit(1)` çağrılsa da `finally` bloğunun ne olursa olsun çalışacağını söyledi; slayttaki yorum da bu yönde. Doğrusu: `System.exit()` JVM'i sonlandırır ve `finally` bloğu çalışmaz. `catch` içinde `System.exit(1)`, `finally` içinde bir yazdırma olan küçük bir program JDK 25 ile çalıştırıldı; `finally` satırı yazdırılmadı.

## 5. Kendi istisna sınıfımızı yazmak ve istisna fırlatmak

### 5.1 Kendi istisna sınıfı

Java Yazılım Geliştirme Kiti hazır istisna sınıfları sağlar, ama kendi istisna sınıfımızı da yazabiliriz. Hocanın örneğindeki `MyFileFormatException` var olan `IOException` sınıfını genişletir ve böylece onun bütün metotlarını miras alır.

Kendi istisna sınıfımızda iki yapıcı yazılır: parametresiz bir yapıcı ve tek parametreli (mesaj alan) bir yapıcı. Her ikisinde de üst sınıfın, yani `IOException`'ın yapıcısı `super` ile çağrılmalıdır. Tek parametreli yapıcıda `super(mesaj)`, parametresiz yapıcıda `super()` kullanılır. İstisna oluşturulurken yapılması gereken başka bir iş varsa o da yapıcıya yazılır.

<!-- BELİRSİZ: MyFileFormatException sınıfının kodunun bulunduğu slayt karelerde görünmüyor; yapı altyazıdan aktarıldı. -->

### 5.2 İstisna fırlatmak: throw

Bazen istisnayı metodun içinde değil, metodun çağrıldığı yerde ele almak isteriz. Ayrıca her istisna bir hata olmak zorunda değildir: belirli, beklenmeyen bir durumda programcı kendisi istisna fırlatmak isteyebilir. Slayttaki örnek (ekrandan, 00:40:00):

```java
public class AProgram {
    public void processFile ( ) throws MyFileFormatException{
        some_statements();
        if( an_unexpected_situation )
            throw new MyFileFormatException("... happened");
    }
}
```

Burada istisnayı fırlatan programcının kendisidir. Metot bu istisnayı içeride ele almadığı için tanımına `throws MyFileFormatException` eklenmiştir.

## 6. Person ve ImpossibleInfo örneği

### 6.1 ImpossibleInfo istisna sınıfı

Örnekte önce `ImpossibleInfo` adlı bir istisna sınıfı tanımlanır. Bu sınıf `IOException`'ı genişletir. `IOException` denetlenen bir istisna olduğundan onu genişleten `ImpossibleInfo` da denetlenen istisna olur. Tek parametreli bir yapıcısı vardır ve yapıcının ilk satırı `super(...)` çağrısıdır. `IOException` `java.io` paketinde olduğu için içe aktarılması (`import`) gerekir.

Sınıfın üzerinde bir not (annotation) bulunur: `@SuppressWarnings("serial")`. Hoca bunun uyarıları bastırmak için kullanıldığını açıkladı. Bu not olmazsa derleyici, sınıf için seri numarası tutan bir alan (`serialVersionUID`) aradığı için her derlemede uyarı verir; bu bir hata değildir. Uyarı görülmek istenmiyorsa bu not eklenir.

> **Ek bilgi (derste anlatılmadı):** `Throwable` sınıfı `Serializable` arayüzünü gerçeklediği için her istisna sınıfı serileştirilebilir sayılır; `serialVersionUID` uyarısı bu yüzden istisna sınıflarında da çıkar. Bu uyarıyı büyük olasılıkla Eclipse gibi geliştirme ortamları varsayılan olarak gösterir; komut satırı derleyicisi `javac` ise yalnız `-Xlint:serial` seçeneğiyle gösterir.

### 6.2 Person sınıfı

Daha önce görülen `Person` sınıfı bu örnek için düzenlendi (ekrandan, 00:45:00):

```java
package nyp10;
public class Person {
    private String name;
    private int age;

    public Person( String name ) { this.name = name; }
    public String getName( ) { return name; }
    public int getAge( ) { return age; }
    public String toString() {
        return getName ...
    }
    public void setAge( int age ) throws ImpossibleInfo {
        if( age < 0 || age > 150 )
            throw new ImpossibleInfo("Impossible age: "+age);
        this.age = age;
    }
}
```

<!-- BELİRSİZ: toString metodunun dönüş ifadesinin devamı karede bir araç çubuğunun altında kalıyor; yalnız "return getName" kısmı okunuyor. -->

Sınıfın iki alanı (`name`, `age`), bir yapıcısı, bu alanlar için get metotları, `toString` ve `setAge` metotları vardır. `setAge` bir kontrol yapar: geçirilen yaş 0'dan küçükse ya da 150'den büyükse bu imkânsız bir değerdir; koşul doğru olur ve `ImpossibleInfo` istisnası fırlatılır. Bu istisna denetlenen bir istisnadır ve normalde `try-catch` içine alınması gerekir. Ama hoca bunu `setAge` içinde ele almak istemedi; `setAge`'in çağrıldığı yerde ele alınmasını istedi. Bu yüzden metodun tanımının sonuna `throws ImpossibleInfo` eklendi. Bununla Java Sanal Makinesi'ne "bu metotta bir istisna fırlatılabilir ama burada ele alınmayacak; `setAge`'in çağrıldığı yerde ele alınacak" denmiş olur.

### 6.3 TestExceptions sınıfı

Test sınıfının adı `TestExceptions`'tır ve bir `main` metodu vardır. Akış şöyledir:

- Bir `Scanner` nesnesi oluşturulur ve `Scanner` türündeki yerel değişkene atanır.
- Kullanıcıdan bir ad istenir ve `String` türündeki bir yerel değişkene atanır.
- Bu adla yeni bir `Person` nesnesi oluşturulur (örnekteki değişken adı `insan`).
- `try` bloğunda kullanıcıdan yaş istenir, girilen değer `setAge`'e geçirilir ve ardından kişinin bilgileri yazdırılır.
- `setAge` denetlenen bir istisna fırlatabildiği için çağrı `try` içindedir. Yaş 0'dan küçük ya da 150'den büyükse `ImpossibleInfo` fırlatılır, `catch` bloğu çalışır.
- `finally` bloğunda temiz çıkış için oluşturulan `Scanner` nesnesi kapatılır.

<!-- BELİRSİZ: TestExceptions sınıfının slaytı karelerde görünmüyor; akış altyazıdan aktarıldı. -->

Ajan tarafından `TestExceptions`, `ImpossibleInfo` ve `Person` yukarıdaki anlatıma göre tamamlanıp JDK 25 ile derlendi ve çalıştırıldı: yaş olarak 25 girilince kişinin bilgisi, 200 girilince `Impossible age: 200` mesajı yazdırıldı.

> **Hocanın vurgusu:** `try-catch` bloğu ve istisna yönetimi çok önemli kavramlardır ve final sınavında kesinlikle karşınıza çıkacaktır. Web sitesine yüklenen kodlara bakın ve yeterince `try-catch` örneği gördüğünüzden emin olun.

## 7. Tür dönüşümü (typecasting)

Kalıtım konusunda görülen kural hatırlatıldı (ekrandan, 00:50:00): alt sınıfın bir örneği, üst sınıfın bir örneğinin beklendiği her yerde kullanılabilir. Böylece alt sınıf nesneleri üst sınıf türündeki değişkenlerle izlenebilir.

- Bu, tür güvenli bir işlemdir ve otomatik yapılır: özel bir nesne bilgi kaybetmeden daha genel bir nesneye dönüştürülebilir.
- Ters yöndeki dönüşüm risklidir; bu yüzden elle yapılır.
- Java terminolojisinde bir nesnenin türünü dönüştürmeye "type casting" (tür dönüşümü) denir.
- Elle dönüşüm şu kurallara göre yapılabilir: arayüzden nesnenin sınıfına, üst sınıftan alt sınıfa.
- Ancak bu güvensiz bir işlemdir; bu nedenle önceden bir kontrol yapılmalıdır.

## 8. Market rafı örneği: instanceof ve Calendar

### 8.1 Sınıf yapısı

Daha önce görülen market rafı örneği kullanıldı. Raftaki ürünler bir bağlı listede tutulur. UML yapısı altyazıdan şöyle aktarılabilir:

- `Item`: arayüz.
- `Food`: `Item`'ı gerçekleyen sınıf; son kullanma tarihi (`expireDate`) alanı ve `isExpired()` metodu vardır.
- `Electronics`: `Item`'ı gerçekleyen sınıf.
- `MarketShelf`: `LinkedList<Item>` türünde bir alan tutar; ürün ekleme, ürünün var olup olmadığını denetleme ve süresi geçmiş ürünleri yazdırma metotları vardır.

`MarketShelf` sınıfında `items` alanı `LinkedList<Item>` türündedir; listeye yalnız `Item` türünde nesneler konabilir. Hoca yapıcının amacını hatırlattı: alanlar yapıcıda oluşturulur ve ilklenir. Yapıcıda bir `LinkedList` nesnesi oluşturulup bu alana atanır.

- `doesExist(item)`: listede bir for-each döngüsü yapar; listedeki ürün parametreyle gelen ürüne eşitse `true`, değilse sonunda `false` döndürür.
- `addItem(item)`: önce `doesExist` ile ürünün listede olup olmadığına bakar. Varsa `false` döndürür; yoksa ürünü listeye ekler ve `true` döndürür.

### 8.2 printExpiredItems ve instanceof

Listede hem `Food` hem `Electronics` nesneleri vardır; ikisi de `Item` türündedir, çünkü UML'de `Item` her ikisinin de üst türüdür. Aynı yapıda iki tür birden bulunduğunda bir nesnenin gerçekte `Food` mu `Electronics` mi olduğunu ayırt etmenin bir yolu gerekir. Bunun için Java'nın `instanceof` anahtar sözcüğü kullanılır. Hoca bunu `super`, `this`, `throw` ve `throws` gibi Java'nın kendi terimlerinden biri olarak tanıttı. Kod (ekrandan, 00:55:00):

```java
public void printExpiredItems( ) {
    boolean hasExpiredItem = false;
    System.out.println("Expired item(s): ");
    for( Item item : items ) {
        if( item instanceof Food )
            if( ((Food)item).isExpired() ) {
                hasExpiredItem = true;
                System.out.println(item);
            }
    }
    if( hasExpiredItem == false )
        System.out.println("All items are fresh!");
}
```

`instanceof`, üst sınıf türündeki bir değişkenin gösterdiği nesnenin `Food` türünde olup olmadığını denetler. Nesne `Food` ise, o noktadan sonra onu üst sınıf değişkeniyle değil `Food` türüyle izlemek için tür dönüşümü yapılır: `(Food)item`. Böylece `Food` sınıfına ait `isExpired()` metodu çağrılabilir. `isExpired()` doğru dönerse `hasExpiredItem` `true` yapılır ve ürünün bilgisi yazdırılır. Listede hiç `Food` yoksa ya da hiçbirinin süresi geçmemişse `hasExpiredItem` `false` kalır ve sonunda "All items are fresh!" yazılır.

Kontrol yapılmadan dönüşüm denenirse sorun çıkar, çünkü `item` değişkeni hem `Food` hem `Electronics` nesnelerini gösterebilir. Bir `Electronics` nesnesini `Food` türüne dönüştürmeye çalışmak tür dönüşümü hatasına yol açar.

> **Hocanın vurgusu:** Tür dönüşümünden önce nesnenin türü mutlaka kontrol edilmelidir (`instanceof`). Aksi halde tür dönüşümü hatası alınır.

> **Ek bilgi (derste anlatılmadı):** Bu hatanın Java'daki adı `ClassCastException`'dır ve bir `RuntimeException` olduğu için denetlenmeyen bir istisnadır. Ajanın denemesinde `Electronics` nesnesini `(Food)` ile dönüştürmek bu istisnayı verdi.

### 8.3 main metodu ve Calendar sınıfı

Örneğin `main` metodu (ekrandan, 01:00:00):

```java
public static void main( String[] args ) {
    MarketShelf shelf = new MarketShelf();
    Calendar cal = Calendar.getInstance();
    cal.add(Calendar.DAY_OF_MONTH,1);
    Date future = cal.getTime();
    cal.set(Calendar.YEAR, 2010);
    cal.set(Calendar.MONTH, 0); //0: January
    cal.set(Calendar.DATE, 13);
    Date past = cal.getTime();
    shelf.addItem( new Food(past) );
    shelf.addItem( new Food(future) );
    shelf.addItem( new Electronics() );
    shelf.checkForExpiration();
}
```

Hoca `Calendar` sınıfını iyi bilinmesi gereken önemli bir sınıf olarak tanıttı. `Calendar` tarih nesneleri elde etmeye yarar. `getInstance()` metodu bir takvim nesnesi verir; üzerinde değişiklik yapılmazsa bu nesne bugünün bilgisini taşır. Önce takvime bir ekleme yapılır ve `getTime()` ile `Date` türünde `future` nesnesi alınır. Sonra aynı takvim nesnesinde yıl, ay ve gün güncellenir ve `getTime()` ile ikinci bir `Date` nesnesi, `past`, alınır; bu nesnenin yılı 2010'dur. Rafa geçmiş tarihli bir yiyecek, gelecek tarihli bir yiyecek ve bir elektronik ürün eklenir. Kontrol yapıldığında yalnız geçmiş tarihli yiyecek süresi geçmiş olarak listelenir; gelecek tarihli yiyecek sorunsuzdur, elektronik ürün `Food` olmadığı için hiç değerlendirilmez.

> **Ders sonrası not:** Hoca `cal.add(Calendar.DAY_OF_MONTH, 1)` için "ayın günü 1 olacak" dedi. Doğrusu: `add` gün değerini 1'e ayarlamaz, tarihe bir gün ekler; `future` yarının tarihidir (gün değerini 1 yapmak için `set` kullanılırdı). Ayrıca slayttaki `main` `shelf.checkForExpiration()` çağırıyor, oysa gösterilen metot `printExpiredItems()`; büyük olasılıkla slaytta bir ad uyuşmazlığı var. Ajan kodu `printExpiredItems()` çağrısıyla derleyip çalıştırdı; çıktıda "Expired item(s):" başlığının altında yalnız 13 Ocak 2010 tarihli yiyecek listelendi.

### 8.4 Food sınıfı ve isExpired

`Food` sınıfı (ekrandan, 01:05:00):

```java
package nyp11;
import java.util.Date;
public class Food implements Item {
    private Date expireDate;

    public Food(Date expireDate) {
        this.expireDate = expireDate;
    }
    public Date getExpireDate() ...
    public boolean isExpired( ) {
        Date today = new Date();
        if( expireDate.before(today) )
            return true;
        else return false;
    }
    public String toString() {
        return "A food expiring at " + expireDate;
    }
}
```

<!-- BELİRSİZ: getExpireDate metodunun gövdesi karede bir araç çubuğunun altında kalıyor; altyazıya göre alanı döndüren bir get metodudur. -->

`Food`, `Item` arayüzünü gerçekler; `Date` türünde tek bir alanı, bu alanı ilkleyen tek parametreli bir yapıcısı ve bir get metodu vardır. `isExpired()` önce `new Date()` ile bugünün tarihini oluşturur. Yapıcıya geçirilen son kullanma tarihi bugünden önceyse (`before`) `true`, yani süresi geçmiş; değilse `false` döner. Geçmiş tarihli yiyecek için sonuç `true`, gelecek tarihli için `false` olur.

Hoca konuyu şöyle bağladı: tür dönüşümü, alt sınıf nesnelerini üst sınıf türündeki veri yapılarında tutmak için etkili ve kullanışlı bir özelliktir; ama her dönüşümden önce nesnenin beklenen türde olup olmadığı denetlenmelidir.

## 9. Dosyalarla çalışma: istisnalar ve dosya yönetimi

### 9.1 İki işlem grubu

Dosyalarla çalışırken iki tür işlem vardır (ekrandan, 01:20:00):

- **Dosya yönetimi:** Dosya sisteminde dosya ve klasör oluşturma, silme, yeniden adlandırma gibi işlemler.
- **I/O (giriş/çıkış) işlemleri:** Dosyaya veri yazma ya da dosyadan veri okuma.

Slayta göre I/O işlemleri yalnız dosyalarla değil TCP soketleri, web sayfaları, konsol gibi farklı kaynaklarla da yapılır. Bu yüzden I/O işlemleri dosya işlemlerinden ayrılmış ve bütün bu kaynaklar için aynı biçimde kodlanır. Bu yaklaşım nesneye yönelik paradigmayla uyumludur, ama yan etki olarak karmaşıklığı artırır.

### 9.2 İlgili istisnalar

Dosyalarla ilgili istisna sınıfları denetlenen istisnalardır; dosya işlemi yapan kod `try-catch` içine alınmalıdır. Slayttaki liste (ekrandan, 01:20:00):

- `java.io.IOException`: genel olarak I/O istisnalarını temsil eder.
- `java.io.EOFException` (`IOException`'ı genişletir): dosyanın ya da akışın sonuna beklenmedik biçimde ulaşıldığını belirtir.
- `java.io.FileNotFoundException` (`IOException`'ı genişletir): istenen dosyanın verilen yolda bulunamadığını belirtir.
- `java.lang.SecurityException` (`java.lang.RuntimeException`'ı genişletir): istenen işlemin güvenlik kısıtları nedeniyle yapılamadığını belirtir.

> **Ders sonrası not:** Hoca dosyalarla ilgili bütün istisnaların denetlenen istisna olduğunu söyledi; ancak aynı listedeki `SecurityException` slaytta da görüldüğü gibi `RuntimeException`'ı genişletir, yani denetlenmeyen bir istisnadır.

### 9.3 File sınıfı ve yol

Dosya yönetimi sınıflarından biri `File` sınıfıdır. `File` sınıfının yapıcısı çağrılarak bir `File` nesnesi oluşturulur. Hoca bunun önemli bir ayrıntısını vurguladı: `File` nesnesi oluşturmak, dosya sisteminde gerçekten bir dosya oluşturmak anlamına gelmez.

Nesne oluşturulurken dosyaya bir ad, gerekirse bir yol verilir. Yol verilmezse Java Sanal Makinesi dosyayı programın çalıştığı klasörde ele alır. Yol tam (mutlak) ya da göreli olabilir. Göreli yol, uygulamanın çalıştırıldığı konuma göre yorumlanır. Klasörler arasındaki ayırıcı işletim sistemine göre değişir; Windows'ta ve Unix'te farklı ayırıcılar kullanıldığı için çalışılan işletim sistemine dikkat edilmelidir. Yol ve dosya adını birlikte alan bir yapıcı da vardır.

> **Ek bilgi (derste anlatılmadı):** Windows'ta ayırıcı `\` (Java dizgesinde `"\\"` olarak yazılır), Unix'te `/` karakteridir. Taşınabilir kod için `File.separator` sabiti kullanılabilir.

### 9.4 File sınıfının metotları

Slayttaki `java.io.File` metotları (ekrandan, 01:25:00):

- `boolean exists()`: dosyanın var olup olmadığını söyler.
- `boolean isFile()`: bu `File` nesnesi bir dosyayı temsil ediyorsa `true`, bir klasörü temsil ediyorsa `false` döndürür.
- `File getParentFile()`: dosyanın ya da klasörün bulunduğu dizini döndürür.
- `String getCanonicalPath() throws IOException`: dosya adı dahil tam yolu döndürür.
- `boolean canRead()`: uygulama bu dosyadan okuyabilir mi?
- `boolean canWrite()`: uygulama bu dosyaya yazabilir mi?
- `boolean createNewFile()`: dosyayı gerçekten oluşturur.
- `boolean mkdir()`: klasörü gerçekten oluşturur.
- `boolean mkdirs()`: klasörü, gerekli bütün üst klasörlerle birlikte oluşturur.
- `boolean renameTo(File newName)`: dosyayı yeniden adlandırır.
- `boolean delete()`: dosyayı siler.

`boolean` dönen metotlar işlem başarılıysa `true` döndürür. Slaytta bu metotların ezberlenmesinin gerekmediği de yazıyor. Hoca `mkdirs` için şunu açıkladı: verilen yoldaki ara klasörler yoksa, metot bunları da kullanıcı adına oluşturur.

## 10. Akışlarla I/O işlemleri

### 10.1 İkili ve metin verisi, erişim türleri

`java.io` paketindeki I/O sınıfları ya ikili (binary) biçimde ya da metin biçiminde veri okur ve yazar:

- İkili biçimde I/O hızlı ve verimlidir ama insan tarafından okunamaz.
- Metin biçiminde I/O daha çok zaman alır ama insan tarafından okunabilir.

Dosyalara sıralı ya da rastgele erişim yapılabilir. Sıralı erişimde dosya ilk satırından başlayarak okunur; rastgele erişimde dosyanın belirli konumlarına doğrudan gidilir.

İkili dosyalar için `InputStream` ve `OutputStream` sınıfları, metin dosyaları için `Reader` ve `Writer` sınıfları kullanılır. Akış (stream) sınıfları daha hızlı olduğu için derste onların örnekleri gösterildi; hoca `Reader` ve `Writer` sınıflarının da aynı biçimde kullanılabileceğini söyledi.

### 10.2 Akışları zincirleme

Java, farklı I/O sınıflarını birlikte kullanır; hoca buna "zincirleme" dedi. Bir dosyadan nesne okumak için `FileInputStream` ile `ObjectInputStream`, bir dosyaya nesne yazmak için `ObjectOutputStream` ile `FileOutputStream` zincirlenir.

Slayttaki çizim (ekrandan, 01:30:00) iki akışı gösterir:

- Üstte: kaynak (Source) → akış (Stream) → program. Kaynak dosyadaki nesneler akış boyunca programa taşınır.
- Altta: program → akış (Stream) → hedef (Sink). Programdaki nesneler akış boyunca hedef dosyaya taşınır.

Okurken `FileInputStream` kaynak dosyadaki verinin tamamını alır, bayta çevirir ve `ObjectInputStream`'e verir. `ObjectInputStream` bir nesneyi oluşturmak için gereken bütün baytlar gelene kadar bekler, nesneyi kurar ve `readObject()` metoduyla programa verir. Program bu nesneyi bildiği türe dönüştürür. Hocanın örneğinde dosyaya `Integer` türünde bir nesne yazıldığı bilindiği için okunan nesne `Integer` türüne dönüştürülür; dosyaya ne yazıldığını yazan bildiği için bu dönüşüm güvenlidir.

Yazarken nesne `ObjectOutputStream`'e verilir, o da onu `FileOutputStream`'e iletir; `FileOutputStream` nesneyi dosyaya yazar. Örnekte `ObjectOutputStream` nesnesinin `writeObject` metoduna bir `Integer` nesnesi geçirilir.

### 10.3 Serileştirme ve ters serileştirme

- Bir nesneyi dosyaya yazmaya **serileştirme (serialization)** denir.
- Dosyadan okuyup nesneye dönüştürmeye **ters serileştirme (deserialization)** denir.

Serileştirme için nesnenin serileştirilebilir olması gerekir: nesnenin ait olduğu sınıf `java.io.Serializable` arayüzünü gerçeklemelidir.

## 11. Serileştirme: Arkadas örneği

### 11.1 Arkadas sınıfı

Slayttaki kayıt sınıfı (ekrandan, 01:35:00):

```java
public class Arkadas implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String isim, telefon, ePosta;
    public Arkadas( String name ) { this.isim = name; }
    public String getIsim( ) { return isim; }
    public String getTelefon( ) { return telefon; }
    public void setTelefon( String telefon ) {
        this.telefon = telefon;    }
    public String getEPosta( ) { return ePosta; }
    public void setEPosta( String posta ) { ePosta = posta; }
    public String toString( ) {
        return isim + " - " + telefon + " - " + ePosta;
    }
}
```

`Arkadas` sınıfı `java.io.Serializable` arayüzünü gerçeklediği için nesneleri dosyaya yazılabilir. Bu bildirim olmasaydı `Arkadas` nesneleri dosyaya yazılamazdı.

Sınıfta `private static final long` türünde bir `serialVersionUID` vardır. Hoca, serileştirilebilir her sınıfta bu alanın bulunması gerektiğini, yoksa derlemede uyarı alınacağını söyledi. Bunun nedeni şudur: nesneleri dosyaya yazılan bir sınıfın zamanla farklı sürümleri olabilir. Farklı sürümlerden nesneler dosyaya yazıldığında bunları ayırt etmenin bir yolu gerekir. Sınıf her güncellendiğinde `serialVersionUID` de güncellenir ve bu değer nesneyle birlikte dosyaya yazılır.

`serialVersionUID` tanımlanmadıysa uyarıyı bastırmak için sınıfın üzerine `@SuppressWarnings("serial")` notu yazılır; bu, "seri sürüm numaram olmadığını biliyorum, sorun değil" demektir ve derleyici uyarı vermez.

### 11.2 ArkadasOlustur: dizideki nesneleri dosyaya yazmak

Programın ilk kısmı (ekrandan, 01:45:00):

```java
import java.util.*;
import java.io.*;
public class ArkadasOlustur {
    public static void main(String[] args) {
        Integer arkadasSayisi;
        Arkadas[ ] arkadaslar;
        Scanner giris = new Scanner( System.in );
        System.out.println("Bu program arkadaşlarınızın iletişim " +
                " bilgilerini diskteki bir dosyaya kaydeder.");
        System.out.print("Kaç arkadaşınızın bilgisini gireceksiniz? ");
        arkadasSayisi = giris.nextInt( );
        giris.nextLine( );
        arkadaslar = new Arkadas[arkadasSayisi];
        for( int i = 0; i < arkadasSayisi; i++ ) {
            System.out.print((i+1)+". arkadaşınızın ismi nedir? ");
            arkadaslar[i] = new Arkadas( giris.nextLine() );
            System.out.print("Bu arkadaşınızın telefonu nedir? ");
            arkadaslar[i].setTelefon( giris.nextLine() );
            System.out.print("Bu arkadaşınızın e-posta adresi nedir? ");
            arkadaslar[i].setEPosta( giris.nextLine() );
        }
```

Hoca adımları şöyle açıkladı. Önce dosyaya yazılacak nesne sayısını tutacak `arkadasSayisi` tanımlanır. Sonra türü `Arkadas` olan bir dizi tanımlanır; bu noktada dizi henüz oluşturulmamıştır. `Scanner` nesnesi oluşturulur ve kullanıcıdan kaç arkadaş gireceği sorulur. `new Arkadas[arkadasSayisi]` ile dizi oluşturulur. Hoca burada şuna dikkat çekti: dizi oluşturulmuştur ama içindeki `Arkadas` nesneleri henüz oluşturulmamıştır. Döngünün her turunda kullanıcıdan ad alınır, bu adla bir `Arkadas` nesnesi oluşturulup dizinin ilgili hücresine atanır, ardından telefon ve e-posta sorulup nesne güncellenir.

Dosyaya yazma kısmı `try` bloğundadır. `FileOutputStream` ile `ObjectOutputStream` zincirlenir ve bir `ObjectOutputStream` nesnesi oluşturulur. Dosyaya yazılan ilk nesne, yazılacak arkadaş sayısını tutan `Integer` nesnesidir. Ardından bir for-each döngüsüyle dizideki her `Arkadas` nesnesi tek tek dosyaya yazılır ve dosya kapatılır. Sonuçta dosyada önce bir `Integer`, sonra o sayıda `Arkadas` nesnesi bulunur. Bellekteki nesnelerin dosya sistemindeki bir dosyaya konması serileştirmedir.

<!-- BELİRSİZ: Dosyaya yazma kısmının (try bloğu) slaytı karelerde görünmüyor; akış altyazıdan aktarıldı. -->

### 11.3 ArkadasGoster: dosyadan okumak

Ters serileştirme kodu (ekrandan, 01:50:00):

```java
import java.io.*;

public class ArkadasGoster {
  public static void main( String[] args ) {
    String dosyaAdi = "arkadaslar.dat";
    try {
      ObjectInputStream okuyucu = new ObjectInputStream(
                    new FileInputStream( dosyaAdi ) );
      Integer kayitSayisi = (Integer)okuyucu.readObject();
      for( int i = 0; i < kayitSayisi; i++ ) {
          Arkadas arkadas = (Arkadas) okuyucu.readObject();
          System.out.println(arkadas);
      }
      okuyucu.close();
    }
```

Bu kez dosyadan okunacağı için `FileInputStream` ile `ObjectInputStream` zincirlenir. İlk okunan nesne `Integer` türüne dönüştürülür; dosyadaki ilk nesnenin `Integer` olduğu güvenle bilinir, çünkü dosyayı yazan da okuyan da aynı programcıdır. Sonra döngüde kalan nesneler okunur ve `Arkadas` türüne dönüştürülür, çünkü `Integer`'dan sonraki her nesnenin `Arkadas` olduğu bilinmektedir. Her arkadaşın bilgisi yazdırılır, ardından `ObjectInputStream` kapatılır.

Bu bir dosya işlemi olduğu için iki `catch` bloğu vardır: `ClassNotFoundException` ve `IOException`. Hoca `ClassNotFoundException`'ı tür dönüşümüyle, `IOException`'ı dosyadan veri okumayla ilişkilendirdi.

> **Ders sonrası not:** Hoca önce `ClassNotFoundException` için "dosya yoksa", sonra "tür dönüşümüyle ilgili" dedi. Doğrusu: `readObject()`, okunan nesnenin sınıfı programda bulunamazsa `ClassNotFoundException` fırlatır. Hatalı tür dönüşümünde `ClassCastException` oluşur, dosyanın bulunamaması da `FileNotFoundException` (bir `IOException`) ile bildirilir.

## 12. Bağlı listeyi serileştirmek

Aynı örneğin bağlı liste sürümünde dosyaya kaç nesne yazılacağını ayrıca kaydetmek gerekmez. Bağlı listenin kendisi bir nesnedir; liste dosyaya yazıldığında içindeki bütün nesneler de yazılır.

> **Hocanın vurgusu:** Bir bağlı liste dosyaya yazılacaksa listedeki her nesne serileştirilebilir olmalıdır; aksi halde hata alınır.

Yeni `ArkadasOlustur` sınıfının `main` metodunda önce yalnız `Arkadas` nesneleri tutacak bir `LinkedList` oluşturulup `arkadaslar` değişkenine atanır. `Scanner` ile arkadaş sayısı sorulur ve aynı döngü çalışır; ama bu kez nesneler diziye değil, `add` metoduyla bağlı listeye eklenir. Sonra yazma kısmı (ekrandan, 01:55:00):

```java
try {
    String dosyaAdi = "arkadaslarAlt.dat";
    ObjectOutputStream yazici = new ObjectOutputStream(
        new FileOutputStream( dosyaAdi ) );
    yazici.writeObject( arkadaslar );
    yazici.close();
    System.out.println("Girilen bilgiler " + dosyaAdi +
        " adlı dosyaya başarıyla kaydedildi.");
}
catch( IOException e ) {
    System.out.println("Dosyaya kayıt işlemi sırasında"+
        " bir hata oluştu.");
    e.printStackTrace();
}
```

Yine `FileOutputStream` ve `ObjectOutputStream` zincirlenir ve `yazici` adında bir nesne oluşturulur. Tek yapılan, `writeObject` ile bütün bağlı listeyi yazmaktır; Java Sanal Makinesi yalnız listeyi değil içindeki bütün nesneleri de dosyaya yazar. Ardından `close` çağrılır.

Ters serileştirmede `FileInputStream` ve `ObjectInputStream` zincirlenir, `readObject` ile bağlı liste nesnesi okunur ve yalnız `Arkadas` nesneleri tutan `LinkedList` türüne dönüştürülüp bir değişkene atanır. Artık bütün liste ve içindeki `Arkadas` nesneleri bellektedir; for-each döngüsüyle her arkadaşın bilgisi yazdırılır ve giriş akışı kapatılır. Burada da iki `catch` vardır: `ClassNotFoundException` ve `IOException`.

<!-- BELİRSİZ: Bağlı listeyi okuyan programın slaytı karelerde görünmüyor; akış altyazıdan aktarıldı. -->

Ajan, `Arkadas` sınıfını hem dizi (önce `Integer`, sonra nesneler) hem bağlı liste sürümüyle iki kayıtlık küçük bir veriyle JDK 25'te derleyip çalıştırdı; iki sürümde de okunan kayıtlar yazılanlarla aynı çıktı.

## Örnek Sorular

### Soru 1 (ekrandan, 01:40:00)

Bir öğrencinin sorusu üzerine ekranda şu çoktan seçmeli soru gösterildi:

Which one of the following means 'zero or more' multiplicity in UML? (UML'de hangisi "sıfır ya da daha çok" çokluk anlamına gelir?)

- A: `0->*`
- B: `0..*`
- C: `*..0`
- D: `*->0`
- E: `*`

<!-- BELİRSİZ: C şıkkının bir karakteri karede imlecin altında kalıyor; altyazıdaki anlatıma göre "*..0" biçimindedir. -->

**Ekranda gösterilen cevap:** E (`*`).

**Soru:** C şıkkındaki `..0` gösterimi neden yanlış? **Cevap:** Hoca, bir aralığın sonunda sıfır olmasının anlamsız olduğunu, C'nin yanıltıcı bir seçenek olarak konduğunu söyledi. Sona 1, 2, 3 gibi bir tamsayı konsaydı "sıfırdan 1'e, 2'ye kadar nesne olabilir" anlamına gelirdi.

**Soru:** Bazı kaynaklarda `0..*` da "zero or more" olarak geçiyor; B de doğru olamaz mı? **Cevap:** Hoca, derste kullanılan gösterimde "zero or more" için `*` kullanıldığını, başka kaynaklarda farklı bir gösterimin geçmesinin onu bu derste doğru yapmadığını söyledi.

> **Ders sonrası not:** UML belirtiminde `*` gösterimi `0..*` ile eşdeğerdir; ikisi de "sıfır ya da daha çok" anlamına gelir. Bu nedenle standart UML'e göre B şıkkı da doğru kabul edilebilir. A, C ve D UML çokluk gösterimi değildir.

## Dersin Toparlaması

Bu derste önce istisna yönetimi işlendi: istisna sınıflarının `Throwable`'dan başlayan ağacı, denetlenen ve denetlenmeyen istisnalar, `try-catch-finally` yapısı, `throws` ile hatayı çağırana bırakmak, `throw` ile istisna fırlatmak ve `IOException`'ı genişleterek kendi istisna sınıfımızı yazmak. `Person` sınıfındaki `setAge` örneği bunların hepsini bir arada gösterdi. Ardından tür dönüşümü anlatıldı: alt sınıftan üst sınıfa dönüşüm otomatik ve güvenlidir; ters yönde ise önce `instanceof` ile kontrol edip sonra elle dönüştürmek gerekir. Market rafı örneği bunu `Food` ve `Electronics` nesnelerini aynı listede tutarak ve `Calendar`/`Date` sınıflarıyla son kullanma tarihini denetleyerek gösterdi.

Son bölümde dosyalarla çalışma işlendi: dosya yönetimi ile I/O işlemlerinin ayrımı, `File` sınıfının metotları, ikili ve metin akışları, `ObjectOutputStream`/`FileOutputStream` ve `ObjectInputStream`/`FileInputStream` zincirleri, `Serializable` arayüzü ve `serialVersionUID`. `Arkadas` örneğinde nesneler önce bir dizi ve başta yazılan bir sayıyla, sonra bütün bir bağlı listeyle dosyaya yazılıp geri okundu. Bir sonraki derste iç sınıflar, çok iş parçacıklı programlama ve Swing ile grafik kullanıcı arayüzleri ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
