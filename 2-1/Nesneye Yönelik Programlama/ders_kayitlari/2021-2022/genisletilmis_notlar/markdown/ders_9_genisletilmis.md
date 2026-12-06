# Ders 9 Genişletilmiş Notu: Nesne Akışlarıyla Dosya İşlemleri, İç Sınıflar ve Çoklu İş Parçacığına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dosya işlemlerinin tekrarı: istisnalar ve File sınıfı
- 2. Akışlarla nesne serileştirme
- 3. Akışın sonunu anlama sorunu
- 4. Nesneleri veri yapısıyla birlikte kaydetmek
- 5. İç sınıflar: tanım ve özellikler
- 6. Private iç sınıf örneği
- 7. İç sınıfı public yapmak ve import
- 8. Dış sınıfta iç sınıf türünden üye alan
- 9. İç sınıftan dış sınıf nesnesine erişim: DisSinif.this
- 10. Multitasking ve multithreading
- 11. Thread yaşam döngüsü
- 12. Thread nasıl beklemeli?
- 13. Bir görevi thread olarak çalıştırmanın adımları
- 14. Taraftar örneği ve süre ölçümü
- 15. Thread havuzları
- 16. Havuzla taraftar örneği ve havuz boyutu deneyleri
- 17. Havuzda farklı sınıflardan görevler
- Örnek Sorular

## 1. Dosya işlemlerinin tekrarı: istisnalar ve File sınıfı

Ders, önceki derste başlanan giriş/çıkış (input/output) konusunun hızlı bir tekrarıyla açılır. Bütün dosya işlemleri bir `try` bloğu içinde yapılır ve `catch` içinde dört istisna ele alınmalıdır. Bunlardan ilk üçünün temeli `IOException`'dır. `EOFException` ve `FileNotFoundException` `IOException`'dan kalıtımla türetildiği için `catch` içinde yalnız `IOException`'ı yakalamak aslında yeterlidir. Ama genel bir "G/Ç hatası oldu" demek yerine sorunun ne olduğunu daha belirgin bildirmek istiyorsak bu iki istisna ayrıca yakalanabilir. Dördüncü istisna, erişmeye çalıştığımız dosya ya da akış için erişim hakkımız yoksa oluşur ve unchecked bir istisnadır; yakalanması zorunlu değildir. <!-- BELİRSİZ: dördüncü istisnanın adı altyazıda geçmiyor ve bu slaytın karesi yok; büyük olasılıkla SecurityException -->

Dosya işlemleri iki gruba ayrılır: dosya yönetimi (file management) ve gerçek giriş/çıkış işlemleri. Hoca dosya yönetimi üzerinde çok durmadı. Bilinmesi gereken temel nokta şudur: `File` sınıfı hem dosyaları hem klasörleri temsil eder. Ayrıca bir `File` nesnesi oluşturmak, o yolda gerçekten bir dosya ya da dizin olduğu ya da onun oluşturulduğu anlamına gelmez. `File` nesnesi yalnız bir işaretçidir.

`File` nesnesi üç kurucuyla oluşturulabilir:

- Tam ya da göreceli (relative) yolu veren tek bir `String`.
- İki `String`: birincisi dosya ya da dizinin bulunduğu yol, ikincisi kendi adı.
- Bulunacağı klasörü bir `File` nesnesi, adını `String` olarak alan sürüm.

Slayttaki temel metotlar şunlardır (ekrandan, 00:10:00):

| Metot | Görevi |
|---|---|
| `boolean exists()` | Dosya ya da klasör var mı? |
| `boolean isFile()` | Nesne bir dosyayı temsil ediyorsa `true`, klasörü temsil ediyorsa `false` |
| `File getParentFile()` | Dosyanın ya da klasörün bulunduğu dizini döndürür |
| `String getCanonicalPath() throws IOException` | Dosya adı dahil tam yolu döndürür |
| `boolean canRead()`, `boolean canWrite()` | Uygulama bu dosyadan okuyabilir mi, yazabilir mi? |
| `boolean createNewFile()` | Dosyayı gerçekten oluşturur (sıfır baytlık); yalnız dosyalar için |
| `boolean mkdir()` | Klasörü oluşturur; yalnız klasörler için |
| `boolean mkdirs()` | Klasörü gerekli bütün üst klasörlerle birlikte oluşturur |
| `boolean renameTo(File newName)` | Dosyanın adını değiştirir |
| `boolean delete()` | Dosyayı siler |

`boolean` dönen metotlar işlem başarılıysa `true` döndürür. `getParentFile()` ile elde edilen `File` nesnesi, üçüncü kurucunun ilk parametresi olarak kullanılabilir. `mkdir()`, oluşturulacak dizinin üst dizinleri yoksa başarısız olur; üst dizinleri de oluşturmak için `mkdirs()` kullanılır. Slaytta da belirtildiği gibi bu metotların hepsini ezberlemek gerekmez.

> **Ek bilgi (derste anlatılmadı):** Hoca, `createNewFile()` metodu bir klasör adı taşıyan `File` nesnesinde çağrılırsa istisna oluşacağını düşündüğünü söyledi. Belgelere göre bu metot yalnız aynı adda bir dosya yoksa dosyayı oluşturur ve sonucu `boolean` olarak döndürür; o adda bir klasör varsa büyük olasılıkla istisna fırlatmaz, `false` döndürür.

## 2. Akışlarla nesne serileştirme

Java'da giriş/çıkış akışlar (stream) üzerinden yapılır. İkili (binary) ve metin (text) biçimleri, rastgele (random) ve sıralı (sequential) erişim gibi bütün modlar Java'da şu ya da bu şekilde desteklenir. Derste özellikle ikili modda, bütün nesnelerin diske yazılması ve diskten okunması anlatılır. Hocaya göre diğer modlar bu temelin üzerine herhangi bir Java kitabından kolayca öğrenilebilir.

Bütün nesneleri bir akışa, onun üzerinden de bir dosyaya yazmak için byte'lara çevirme işlemine **serialization** (serileştirme) denir. Tersine, bir kaynaktan byte'ları okuyup onlardan nesneleri yeniden oluşturmaya **deserialization** denir.

Serileştirme için en temel akış nesnesi `FileOutputStream`'dir, ama yetenekleri azdır. Bütün nesneleri kaydetmek için bu `FileOutputStream` nesnesi `ObjectOutputStream` kurucusuna verilir; `ObjectOutputStream` doğrudan nesne yazmamızı sağlar. Bir akışı başka bir akışın kurucusuna vermeye **chaining** (zincirleme) denir.

Burada önemli bir kural vardır: serileştirilerek diske yazılacak sınıflar `java.io.Serializable` arayüzünü gerçeklediğini belirtmek zorundadır. Bu arayüzün hiçbir metodu yoktur; yalnız işaretlemeye yönelik bir **marker** arayüzdür. Bir sınıfın sonuna `implements java.io.Serializable` yazılınca bu sınıfın nesneleri serileştirilebilir olur.

Bir nesnenin sorunsuz biçimde diske aktarılabilmesi için üye alanlarının da serileştirilebilir olması gerekir. Kaynak koduna erişilemediği için `Serializable` yapılamayan türden üye alanlar sınıf kodunda `transient` anahtar kelimesiyle işaretlenir.

Serileştirilen nesnelere sürüm de verilebilir. Yazılımın yaşam döngüsü boyunca aynı adlı veri sınıfının farklı sürümleri olabilir; okuyan ve yazan programın hangi sürümdeki nesnelerle çalışabileceğine karar vermek için sürümleme kullanılır. Bunun için `serialVersionUID` adlı bir üye alan vardır. Derste karmaşık sürümleme yapılmayacağı için bu alana bir değer verilip geçilir. Alan `long` türünde olduğu için değerin sonuna büyük harfle `L` yazılır.

Kişi (`Contact`) nesnelerini tek tek kaydeden önceki sürümün kodu şöyledir (ekrandan, 00:15:00):

```java
try {
    String fileName = "contacts.dat";
    ObjectOutputStream writer = new ObjectOutputStream(
            new FileOutputStream( fileName ) );
    writer.writeObject( contactCount );
    for( Contact aContact : contacts )
        writer.writeObject( aContact );
    writer.close();
    System.out.println("The information you have entered has "
            + "been successfully saved in file " + fileName);
}
catch( IOException e ) {
    System.out.println("An exception has occured during "
            + "writing to file.");
    e.printStackTrace();
}
```

Dosya adı göreceli yol olarak verildiği için dosya projenin bulunduğu dizinde oluşur. Dosyada kaç nesne olduğu bilgisini saklamak için önce kişi sayısı (`contactCount`) yazılır, sonra kişiler tek tek yazılır. `contactCount` bir `Integer` nesnesidir, çünkü `writeObject` yalnız nesneler için geçerlidir, ilkel türler için geçerli değildir.

Dosyadan geri okumak için `FileInputStream` oluşturulup `ObjectInputStream`'e verilir. `ObjectInputStream`'in `readObject` metodu `Object` türünden nesne döndürür; bunu kaydettiğimiz türe cast etmek gerekir. Normalde önce `instanceof` ile tür denetimi yapılıp sonra çevrilmelidir. Ama dosyaya hangi türde nesne yazdığımızı biliyorsak doğrudan çevirebiliriz. Bu durumda gelen uyarı `@SuppressWarnings("unchecked")` açıklamasıyla (annotation) kapatılabilir.

Okumada önce nesne sayısı okunur ve `Integer`'a cast edilir, çünkü yazarken önce sayı yazılmıştı. Sonra o kadar kez `readObject` çağrılıp sonuç `Contact`'a çevrilir ve ekrana yazılır; sonunda akış kapatılır. `catch` içinde `IOException`'a ek olarak `ClassNotFoundException` da yakalanmalıdır. Sebebi şudur: akışa keyfi bir sınıftan, belki o anki projede import edilmemiş sınıflardan nesneler kaydedilmiş olabilir. Bunlar `Object` olarak alınsa bile Java sanal makinesinin bu nesnelerin sınıfını bulamama ihtimali vardır.

## 3. Akışın sonunu anlama sorunu

Akla şöyle bir soru gelebilir: C'deki örneklerde dosyanın sonuna gelene kadar okuyan döngüler yazılıyordu, Java'da bu yapılamaz mı? Hocanın cevabı: maalesef yapılamaz. Hoca bu konuyu yıllar önce ayrıntılı incelediğini, sorunun gerçekten kütüphanedeki hatalar ve eksiklerden kaynaklandığını gördüğünü anlattı.

Sorun şudur: bir akışın sonuna ulaşılıp ulaşılmadığını test etmenin güvenli ve etkin bir yolu yoktur. Bu yüzden slayttaki gibi bir döngü kurulamaz (ekrandan, 00:20:00):

```java
try {
    ObjectInputStream reader = new ObjectInputStream(
            new FileInputStream( fileName ) );
    Contact aContact = (Contact) reader.readObject();
    while(reader.hasNext()) {          // çalışmaz
        System.out.println(aContact);
        aContact = (Contact) reader.readObject();
    }
    reader.close();
}
```

Slayttaki notta "Does not work! Removed in JDK8." yazar. Hoca, eskiden JDK'da yanlış çalışan bir `hasNext` metodu olduğunu ve düzeltilmek yerine JDK 8'de kaldırıldığını söyledi.

> **Ders sonrası not:** `java.io.ObjectInputStream` sınıfının belgelerinde büyük olasılıkla hiçbir sürümde `hasNext` metodu yer almadı; `hasNext` `Scanner` ve `Iterator` gibi sınıflarda bulunur. Derste anlatılan asıl sonuç değişmez: nesne akışında dosya sonunu önceden sınayan güvenilir bir metot yoktur.

Başka seçenekler de denenmiştir. `ObjectInputStream`'in akıştan daha kaç byte gelebileceğini döndüren `available()` metodu vardır, ama hatalı çalıştığı anlaşılmıştır. `readObject` dosya sonunda `null` döndürseydi sona gelindiği anlaşılabilirdi; ancak dosya sonunda `null` dönmez, istisna oluşur (Java 25 ile denendi: ikinci `readObject` çağrısında `EOFException` fırlatıldı).

O zaman bu istisnayı yakalayıp akışı oradan yönetsek? Hocanın cevabı kesindir: `catch` bloğunun amacı bu değildir ve olmamalıdır. `catch` program akışını düzenleme yeri değildir; bir sorun olduğunu bildirmek ve sorun kritikse programdan güvenli biçimde çıkmak için kullanılır. İçine akışı yöneten `for`, `while`, `if` yapıları koymak için değildir.

Bu yüzden iki yol kalır:

- Önce kaydedilecek nesne sayısını, sonra nesneleri yazmak (önceki sürüm).
- Çok daha iyisi: nesneleri içinde bulundukları veri yapısıyla birlikte kaydetmek.

## 4. Nesneleri veri yapısıyla birlikte kaydetmek

Kişi nesneleri bir dizide tutuluyorsa bütün dizi kaydedilebilir, çünkü dizi de Java'da bir nesne olarak ele alınır. Önceki derslerde görülen liste ya da map yapılarında tutuluyorsa bu yapı kaydedilir. Nesneler zaten bir yapıda değilse önce bir listeye eklenir, sonra kaydedilir. Yazarken tek bir `writeObject` çağrısına veri yapısı verilir; yüklerken de tek bir `readObject` çağrısıyla veri yapısı, içindeki bütün nesnelerle birlikte geri yüklenir.

> **Hocanın vurgusu:** A sınıfından B sınıfına bir ilişki (sahiplik, parça-bütün vb.) varsa yalnız A'nın `Serializable`'ı gerçeklemesi yetmez; B'nin de gerçeklemesi gerekir.

Yeni sürümde hoca diziyi bırakır, çünkü dizilerle uğraşmak zahmetlidir. `Contact` türünden bir `LinkedList` tanımlanır, kullanıcıdan bilgileri alınan her kişi `add` ile listeye eklenir ve liste tek çağrıyla yazılır (ekrandan, 00:30:00):

```java
try {
    String fileName = "contacts.dat";
    ObjectOutputStream yazici = new ObjectOutputStream(
            new FileOutputStream( fileName ) );
    yazici.writeObject( contacts );
    yazici.close();
    ...
}
```

Okuyan programda dönen nesne aslında `Contact` türünden nesneler tutan bir `LinkedList`'tir; ona cast edilip aynı türden bir referansa atanır ve içindeki bütün nesneler yazdırılır (ekrandan, 00:25:00):

```java
package nyp12b;
import java.io.*;
import java.util.*;
public class ShowContacts {
@SuppressWarnings("unchecked")
    public static void main( String[] args ) {
        String fileName = "contacts.dat";
        try {
            ObjectInputStream reader = new ObjectInputStream(
                    new FileInputStream( fileName ) );
            LinkedList<Contact> contacts =
                    (LinkedList<Contact>) reader.readObject();
            for( Contact aContact : contacts ) {
                System.out.println(aContact);
            }
            reader.close();
        }
        ...
```

Burada da `catch` içinde standart işlemler (`IOException` ve `ClassNotFoundException`) yapılır. `Contact` sınıfı için bilinmesi gereken iki şey `Serializable` arayüzünün gerçeklenmesi ve `serialVersionUID`'ye değer verilmesidir; bunun dışında basit bir sınıftır.

Derste önce bilerek bir hata oluşturuldu: dosyada önceki haftanın biçimi (önce sayı, sonra nesneler) duruyordu. Yeni okuma programı çalıştırılınca `ClassCastException` oluştu: `Integer` sınıfından bir nesne `LinkedList`'e çevrilemiyordu. Beklenen de buydu, çünkü dosyadaki ilk nesne kişi sayısıydı. Sonra yeni biçimde üç kişi girilerek dosya yeniden oluşturuldu ve okuma programı bilgileri sorunsuz yazdı. Proje dizininde `contacts.dat` dosyasının yeni tarihle oluştuğu da gösterildi.

> **Ek bilgi (derste anlatılmadı):** Satır satır metin okuma ve yazma için `FileReader`/`BufferedReader` ve `FileWriter` gibi sınıflar kullanılır; hoca bunları proje ödevinde yapılandırma dosyası okuyup yazmak gibi işler için kaynaklardan incelemeyi önerdi. Bu sınıflar da aynı zincirleme mantığıyla birbirine bağlanır.

## 5. İç sınıflar: tanım ve özellikler

Bir sınıfın içinde bir sınıf tanımlanırsa bu bir **iç sınıf** (inner class) olur. Burada aynı Java dosyasında art arda birden fazla sınıf tanımlamaktan söz edilmez; bir sınıfın bloğunun içinde yeni bir sınıf kodlamaktan söz edilir. İçteki sınıfa inner class, onu içeren sınıfa outer class denir.

Slayttaki özellikler (ekrandan, 00:35:00):

- İç sınıf, dış sınıfın private olanlar dahil bütün üyelerine erişebilir.
- Private tanımlanırsa aynı paketteki diğer sınıflardan gizlenebilir.
- Çok iş parçacıklı (multithreaded) programlamada ve GUI programlamada anonim (adsız) iç sınıflar biçiminde sık kullanılır.
- İç sınıfta static metot tanımlanamaz.

Birinci özellik önemlidir. Normalde veri gizleme ilkesine uymak için üye alanlar private tanımlanır ve erişim public metotlarla yapılır. Bazen private üyelere doğrudan erişmek istenen istisnai durumlar olabilir; o zaman iç sınıf işe yarar. Ama hocaya göre iç sınıfların asıl kullanım yeri bu değildir.

İkinci kullanım şudur: bir sınıfın kaynak kodunu yalnız tek bir sınıfa açıp diğer bütün sınıflardan kapatmak istiyorsak sınıfı private tanımlamak işe yaramaz. Bu özel sınıfı, onu kullanacak sınıfın içinde bir iç sınıf olarak tanımlarsak sorun çözülür.

Üçüncü kullanım, GUI programları ve paralel çalışan kodlar yazarken kullanılan anonim iç sınıflardır; bunlar ilerideki konularda görülecektir. Önce sıradan bir iç sınıfın nasıl tanımlandığı ve çalıştığı görülür.

İç sınıfta static metot tanımlanamamasının gerekçesini hoca şöyle açıkladı: iç sınıf dış sınıfa bağlıdır ve dış sınıfın bir üyesi gibi davranır. Static ise sınıf üzerinden erişilen ortak üye demektir. Normal bir üye gibi davranması gereken bir sınıfa ortak kullanıma yönelik static metot eklenemez. Static üye alan ise eklenebilir; bunu ilerleyen bölümde denediler.

## 6. Private iç sınıf örneği

Örnek, insan (`Person`) ve çalışan (`Employee`) sınıfları üzerinden verilir. İç sınıfların UML sınıf diyagramında gösterilmesi için üzerinde uzlaşılmış pratik bir yöntem olmadığından örnek kod üzerinden gösterilir (ekrandan, 00:40:00; örnek kişi adları burada genel adlarla değiştirildi):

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
        kisi = new Person("Ali Kaya");
        staff[0] = kisi.new Employee( 10000 );
        kisi = new Person("Ayşe Demir");
        staff[1] = kisi.new Employee( 7500 );
        kisi = new Person("Mehmet Yılmaz");
        staff[2] = kisi.new Employee( 6000 );
        for( Employee eleman: staff )
            System.out.println( eleman );
    }
}
```

`Person` sınıfında bir ad alanı vardır, ad kurucuda atanır. Kullanılmayan üye alan uyarısı `@SuppressWarnings("unused")` ile kapatılmıştır. `Person`'ın gövdesi kapanmadan içinde `private class Employee` tanımlanır. `Employee`'nin ücret alanı, ücreti alıp atayan public kurucusu, getter ve setter metotları ve `toString` metodu vardır. Çalışan aynı zamanda bir insandır; burada kalıtım değil iç sınıf kullanılmıştır.

`toString` içindeki `name`, aslında `Person`'ın private üyesidir. Bunda bir terslik yoktur: bir sınıfın normal metotları kendi private alanlarına erişebilir; `Employee` de `Person`'ın bir tür üyesi olduğundan `Person`'ın private üyelerine doğrudan erişebilir.

Önceki örneklerde çalışan nesnesi oluşturulur oluşturulmaz diziye ekleniyordu. Şimdi `Employee` iç sınıfı her durumda bir `Person`'a bağlı olduğu için tek başına oluşturulamaz; mutlaka dış sınıf türünden bir nesne referansına ihtiyaç vardır. Önce bir `Person` nesnesi oluşturulur, sonra `kisi.new Employee(10000)` yazılarak o kişi üzerinden çalışan nesnesi oluşturulur. Sonra `for` döngüsünde iç sınıf türünden bir değişkenle dizi dolaşılır. Çıktı (ekrandan, 00:45:00; Java 25 ile çalıştırıldı, adlar değiştirilmiş hâliyle):

```text
Ali Kaya 10000
Ayşe Demir 7500
Mehmet Yılmaz 6000
```

Bu işlem yalnız `Person` sınıfının `main` metodu içinde yapılabilir. `main` kesilip başka bir sınıfa taşınırsa yapılamaz, çünkü `Employee` aslında `Person`'ın private bir üyesidir.

## 7. İç sınıfı public yapmak ve import

Hoca bunu göstermek için `MainProgram` adlı yeni bir sınıf oluşturdu ve `Person.main` gövdesini oraya kopyaladı. `Employee` hata verdi: ilgili import eklense bile hata açıklaması "`Person` sınıfındaki `Employee` görünür değil" diyordu, çünkü iç sınıf private tanımlanmıştı. Amaç da buydu: `Employee` kullanılsın ama dışarıya açık olmasın.

`main`'in başka bir sınıfta çalışabilmesi için iç sınıf `public class Employee` olarak tanımlandı; hata kalktı ve kaynak koduna başka sınıflardan erişilebildi (ekrandan, 00:45:00 ve 00:50:00). Yine de iç sınıf nesnesi yalnız `new Employee(...)` ya da `Person.new Employee(...)` biçiminde, yani sınıf referansı üzerinden oluşturulamaz; mutlaka dış sınıf türünden bir nesne referansı (`kisi.new Employee(...)`) gerekir. Bu bir kısıtlamadır.

> **Hocanın vurgusu:** İç sınıfı kullanan sınıfta, iç sınıfı içeren sınıfla aynı pakette olsa bile `import nyp13b.Person.Employee;` gibi bir import verilmelidir. Bu import kaldırılınca `Employee` türü görülemez hatası alınır. Eclipse importu otomatik eklediği için gözden kaçabilir.

> **Ders sonrası not:** Import, iç sınıfı kısa adıyla (`Employee`) kullanmak için gereklidir. Aynı pakette import yazmadan iç sınıf tam adıyla, `Person.Employee` biçiminde de kullanılabilir.

İç sınıfta static üyeler de denendi. `public static void metot()` eklenince derleyici, static metodun yalnız static bir sınıfta ya da en üst düzey (top level) türde tanımlanabileceğini söyleyen bir hata verdi. `final` metot için sorun yoktu; hoca bunun anlamlı olması için iç sınıftan kalıtımla yeni bir iç sınıf türetmek gerektiğini, buna genelde ihtiyaç olmadığını söyledi. `public final static int FIELD = 5;` alanı ise hatasız tanımlandı ve dış sınıfın `main` metodundan `Employee.FIELD` biçiminde erişilip 5 değeri yazdırıldı. Static alanın tanımlanabilip static metodun tanımlanamamasının nedenini hoca kesin olarak hatırlamadığını söyledi.

> **Ders sonrası not:** Derste kullanılan geliştirme ortamı Java SE 15 ile çalışıyordu (ekrandan, 00:45:00). İç sınıflarda static metot yasağı büyük olasılıkla Java 16 ile kaldırıldı; iç sınıfında static metot bulunan küçük bir örnek Java 25 ile hatasız derlenip çalıştı. Eski sürümlerde ise yalnız derleme zamanı sabiti olan `static final` alanlara izin veriliyordu.

İki paket (13A ve 13B) karşılaştırıldığında tek önemli fark, `main` metodunun `Person`'dan kesilip başka bir sınıfa (`TestInnerClassDirectly`) taşınması ve iç sınıfın public yapılmasıdır.

## 8. Dış sınıfta iç sınıf türünden üye alan

Sıradaki kullanımda iç sınıf private kalır, ama dış sınıfa iç sınıf türünden bir üye alan eklenir (ekrandan, 00:55:00):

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

Slayttaki açıklamaya göre bu örnek, private bir iç sınıfa başka bir sınıftan dış sınıfın public bir metodu üzerinden erişmeyi gösterir; bu arada iç nesneye dış nesne üzerinden erişilir. Kişi işe alınmadıysa `employee` alanı `null` olur; işe alındıysa bir `Employee` nesnesiyle ilklendirilmiştir. `enlist` (askere almak, burada işe almak) metodu, kişiyi belirli bir ücretle işe almak için `employee` alanına yeni bir `Employee` nesnesi atar. `toString` önce mesaja adı koyar; `employee` `null` değilse kişi işe alınmış demektir ve ücreti de ekler. `Employee`'nin kaynak kodu değişmemiştir ve hâlâ private'tır.

İki önceki örnekte `Employee` private olduğu için örnek kod başka bir sınıfın `main` metodunda çalışmamıştı. Şimdi iç sınıf private kalsa da başka bir sınıftan çalıştırılabilir, çünkü iç sınıfa doğrudan erişmek gerekmez; iş dış sınıfın bir metodu üzerinden yapılır. Bunun için iç sınıf türünden bir üye alan dış sınıfa konmalıdır.

Test sınıfında dizi bu kez `Person` türündendir ve bazı kişiler işe alınmamış olabilir. Ek bir dış sınıf referansına gerek yoktur; doğrudan `Person` nesneleri üzerinden çalışılır. Derste ikinci kişi işe alınmayınca maaşsız listelendi. Sonra işten çıkarmayı modellemek için `Person`'a şu metot eklendi:

```java
public void fire() {
    employee = null;
}
```

Test kodu (ekrandan, 01:00:00; örnek adlar genel adlarla değiştirildi):

```java
package nyp13c;
public class TestInnerClassViaOuterClass {
    public static void main(String[] args) {
        Person[] staff = new Person[3];
        staff[0] = new Person( "Kişi A" );
        staff[0].enlist( 10000 );
        staff[1] = new Person( "Kişi B" );
        staff[1].enlist( 7000 );
        staff[1].fire();
        staff[2] = new Person( "Kişi C" );
        staff[2].enlist( 5000 );
        for( Person insan: staff )
            System.out.println( insan );
    }
}
```

Çıktı (ekrandan, 01:00:00; Java 25 ile çalıştırılarak aynı sonuç alındı):

```text
Kişi A 10000
Kişi B
Kişi C 5000
```

İşten çıkarılan kişinin maaşı yazılmadı. Hocaya göre bu kullanım en rahat olanıdır ve çeşitli iş mantıklarını daha doğru modellemeyi sağlar; kalıtımla yapılan çözüme iyi bir alternatiftir. `Employee` başlı başına da kullanılmak istenirse public yapılabilir.

Dezavantajı, UML sınıf şemalarında göstermenin standart bir yolunun olmamasıdır. Hoca burada yaratıcılığın kullanılabileceğini söyleyip bir UML aracında `Person` ile `Employee` arasında stereotipli bir ilişki ya da not çizerek denedi. Son örnekte ilişki doğrudan üye alan sahipliğidir; `Person` tarafında 0..1 çokluğu ile kişinin çalışıyor ya da çalışmıyor olabileceği, `Employee` tarafında da bunun `Person` içinde tanımlanmış bir iç sınıf olduğunu belirten bir notla gösterim yeterli olabilir. <!-- BELİRSİZ: derste çizilen UML gösteriminin kesin hâli karelerde görünmüyor -->

## 9. İç sınıftan dış sınıf nesnesine erişim: DisSinif.this

İç sınıfın kodunda yalnız `this` yazılırsa bu, `Employee` türünden bir işaretçidir: o anda `toString` metodu çağrılan iç sınıf nesnesini gösterir. Eclipse'in kod tamamlama listesinde de `Object`'ten gelenlere ek olarak yalnız `Employee`'nin metotları ve alanları (ör. `setSalary`) görünür, `Person`'ınkiler görünmez.

Bu `Employee` nesnesinin ilişkili olduğu `Person` nesnesinin `this` işaretçisine ulaşmak için **dış sınıfın adı nokta this** yazılır; örnekte `Person.this`. Bu yazıldığında kod tamamlama listesinde `Person`'ın metotları (ör. `enlist`) görünür. Bunlar static metotlar değil, iç nesnenin ilişkili olduğu `Person` nesnesinin normal metotları ve alanlarıdır; private olanlar dahil.

Slayttaki özet (ekrandan, 01:05:00): dış sınıf nesnesine iç sınıf nesnesinden `OuterClassName.this` ile ulaşılır; bu örnekte `Employee` iç sınıfından `Person.this` kullanılabilir. Ancak bu tür erişime nadiren gerek duyulur, çünkü iç sınıf nesnesi dış sınıf nesnesinin private metotlarını bile zaten kullanabilir.

## 10. Multitasking ve multithreading

Aradan sonra çoklu iş parçacığı (multithreading) konusuna geçilir. Birbiriyle ilişkili ama farklı iki kavram vardır (ekrandan, 01:25:00).

**Multitasking**, bir bilgisayarda aynı anda birden fazla programın çalışabilmesidir. Uzun zamandır mikroişlemciler birden fazla çekirdek içerir ve her çekirdek kendi içinde bir mikroişlemci gibidir; bir mikroişlemcideki bütün kaynaklar ve devreler her çekirdekte bulunur. Bu yüzden bilgisayarların aynı anda birden fazla iş yapabilme yeteneği çok ilerlemiştir.

Tek çekirdekli işlemcilerde çalışma biçimi şöyleydi: kısa bir süre bir programın, sonra kısa bir süre başka bir programın gereği yapılırdı; sistemde çalışan bütün uygulamalar sırayla birazar yürütülürdü. Geçişler çok hızlı yapıldığından sanki aynı anda birden fazla iş yürüyor gibi görünürdü, ama aslında bilgisayar bütün kaynaklarını her an tek bir sürece yönlendiriyordu. Artık çok çekirdekli bilgisayarlar gerçekten aynı anda birden fazla iş yapabilir. Hoca kendi bilgisayarında o an sunum programı, geliştirme ortamı, UML aracı, toplantı uygulaması, web tarayıcısı ve işletim sisteminin eşitleme, antivirüs gibi süreçlerinin birlikte çalıştığını örnek verdi. Çekirdek sayısı ve kaynaklar yettiği sürece bunlar gerçekten paralel yürür; yetmediğinde birazar sırayla çalıştırılır.

Bir mikroişlemci kendi içinde aritmetik, mantık ve program akışını yürütme gibi alt işlem birimlerine sahiptir ve bu birimler bir boru hattı (pipeline) gibi çalışır. Bir işlem birkaç makine komutuna bölündüğünden, boru hattının bir aşamasından geçen işlemin arkasında boşalan aşamalara yeni işlemler alınabilir. Boru hattını mümkün olduğunca dolu tutmak da başarımı artırır. Bu ayrıntılar bilgisayar donanımı derslerinde görülür; bu derste konuya yazılım açısından bakılır.

**Multithreading**: elimizde karmaşık ve uzun sürecek bir hesaplama varsa ve bunun alt işlem adımları arasında çok fazla bağımlılık yoksa, bilgisayarın bu işleri birlikte yapmasını sağlayabiliriz. Programımızı aynı anda birden fazla iş yapacak şekilde tasarlayıp kodlarsak başarım artar.

Ancak problemi on parçaya bölmek on kat hızlanma demek değildir:

- Paralel yürüyen parçalar arasında bazı noktalarda eş güdüm gerekir. Birinin çıktısı diğerinin girdisi olabilir; o çıktı üretilmeden diğer parça belli bir noktadan sonra ilerleyemez ve bekler.
- Ayrı bir thread oluşturmanın ve başlatmanın da sisteme getirdiği ek bir yük vardır.

Bu nedenlerle iki thread'e bölünen bir iş iki kat değil, belki bir buçuk kat hızlanır. Slaytta da belirtildiği gibi bu giriş anlatılırken önemli basitleştirmeler yapılmıştır.

## 11. Thread yaşam döngüsü

Paralel yürüyecek her işe **thread** denir. Hoca Türkçe karşılık olarak "iplik"i uygun bulmadığını, "görevcik" denebileceğini söyledi; derste thread terimi kullanılır.

Slayttaki durum diyagramı metin olarak şöyledir (ekrandan, 01:30:00):

| Geçiş | Kaynak durum | Hedef durum |
|---|---|---|
| `new` (nesne oluşturma) | - | new |
| `start` | new | runnable |
| scheduler (zamanlayıcı seçer) | runnable | running |
| `yield`, time slice (zaman dilimi doldu) | running | runnable |
| IO, `sleep`, `wait`, `join` | running | blocked |
| `notify`, `notifyAll`, IO complete, sleep expired, join complete | blocked | runnable |
| terminate | running | dead |

Bir thread `new` ile oluşturulduğunda yalnız bellekte oluşmuştur, çalışmaya başlamamıştır. `start` ile başlatılınca da hemen koşmaya başlamaz, çalışabilir (runnable) hâlde bekler. Arka planda işletim sisteminin bir zamanlayıcı (scheduler) süreci çalışır ve hangi sürecin ne zaman, ne kadar çalışacağına tamamen o karar verir. Java sanal makinesi scheduler'a yalnız "çalışabilir thread'lerim var" diyebilir, fazlasını yapamaz; çünkü arka planda çok sayıda başka uygulama ve işletim sistemi süreci vardır. Scheduler uygun bir zamanda bu thread'lerden birini alıp koşturur ve thread running durumuna geçer.

Running durumundaki thread için scheduler genelde belirli bir zaman dilimi (time slice) ayırır. Süre dolunca thread'i durdurur, çalışabilir thread'lerin bulunduğu havuza geri koyar ve havuzdan başka bir thread çeker; bu, programımızın başka bir thread'i de olabilir, bambaşka bir uygulamanınki de. Programcı da bir thread içinde "bu kadar hesaplama yeter, sırayı başkasına vereyim" diyebilir; buna `yield` denir. Her iki durumda thread runnable'a döner.

Thread uzun sürebilecek ve dış etkenlere bağlı bir iş yapmak zorundaysa, örneğin bir G/Ç işlemi yapacaksa, başka bir thread'in işini bitirmesini bekleyecekse (`wait`), başka bir thread'in akışına katılacaksa (`join`) ya da belirli bir süre bekleyecekse (`sleep`; oyun programlarında sık gerekir), sistem kaynaklarını boşuna işgal etmemesi için blocked durumuna geçer. Uyku süresi dolunca, `join` başarılı olunca, G/Ç bitince ya da `notify` metotlarıyla haber verilince thread doğrudan koşmaya başlamaz; scheduler onu "sıranın sonuna" yani runnable durumuna alır ve sırası gelince tekrar running yapar. Thread'in bütün kodu yürütülünce ya da dışarıdan bir sonlandırma sinyali gelince thread biter (dead).

> **Hocanın vurgusu:** Bir thread başlatıldığı anda hemen çalışmaya başlayacak diye bir kural yoktur. Başlama sırasını tamamen scheduler belirler. Beş thread başlatıldığında bunların hangi sırayla başlayıp biteceği konusunda hiçbir öngörüde bulunulamaz; sıra rastlantısal gibi değişir.

Arka planda aslında deterministik bir süreç vardır, ama parametreleri o kadar çok ve değişkendir ki rastgele gibi görünür. O anda bilgisayara bir güncelleme isteği gelebilir, bir bulut eşitleme uygulaması başka bir bilgisayardaki dosya değişikliğini fark edip indirmeye başlayabilir. Bu yüzden thread'lerin başlama ve bitme sırası hakkında öngörüde bulunulamaz.

## 12. Thread nasıl beklemeli?

Bir thread işine bir engel yüzünden devam edemiyorsa engel kalkana kadar beklemelidir: ağdan bir byte, başka bir thread'in sonlanması ya da kullanıcıdan bir girdi bekleniyor olabilir. Bu sırada **meşgul bekleme** (busy waiting) yapılmamalıdır; örneğin 10 bin ya da bir milyon kez boş `for` döngüsü çalıştırmak. Bunun iki sakıncası vardır:

- Bu sırada sistem kaynakları boşa harcanır.
- Süre bilgisayara göre değişir. Bir bilgisayarda bir saniye beklemek için bir milyon tur gerekirken başka birinde beş yüz bin tur, eski bir bilgisayarda belki yüz tur yetebilir. Yüz ile milyon arasındaki fark yüzünden program farklı bilgisayarlarda doğru çalışmaz.

Bunun yerine `sleep` gibi bir komutla "şu kadar milisaniye bekle" denmelidir. Bin milisaniye bekle denince bekleme tam bin milisaniye olmayabilir; 1002, 1003, 1010 olabilir. Çok iş parçacıklı bir ortamda işin doğasındaki belirsizlik yüzünden bu kadar hassas hesaplar yapılamaz.

Uyuyan bir thread'in uyanamama riski de vardır. Hoca, derste ve projelerde uyanamayan bir thread görmediğini ama bunun bir olasılık olduğunu söyledi. Bu durum `java.lang` paketindeki checked bir istisna olan `InterruptedException` ile modellenmiştir. Bu yüzden `sleep` çağrılan her yerde `InterruptedException` yakalanmalıdır.

## 13. Bir görevi thread olarak çalıştırmanın adımları

Java kodunda yapılacaklar şunlardır (ekrandan, 01:40:00 ve 01:45:00):

1. Paralel çalışacak kod, `Runnable` arayüzünü gerçekleyen (implement eden) bir sınıfın `run` metoduna yazılır. `Runnable`'da tanımlı tek metot `run`'dır.
2. Bu sınıftan bir ya da daha fazla nesne oluşturulur.
3. Bu nesne kurucu parametresi olarak verilerek bir `Thread` nesnesi oluşturulur.
4. `Thread` nesnesinin `start` metodu çağrılır. `run` metodu çağrılmaz; çağrılırsa kod çok iş parçacıklı çalışmaz.

Akla şu gelebilir: zaten bir `Thread` sınıfı varken neden ayrı bir `Runnable` sınıfı yazılsın, paralel çalışacak sınıf doğrudan `Thread`'den kalıtımla türetilemez mi? Türetilebilir. Ama Java'da çoklu kalıtım olmadığından tek kalıtım hakkı harcanır. Paralel çalışacak sınıfın iş mantığı ya da sistemin hangi katmanında (kullanıcı arayüzü, veri tabanı, iş mantığı) yer aldığı nedeniyle başka bir sınıftan türetilmesi gerekebilir. Bu yüzden arayüz gerçeklemek tercih edilir.

> **Hocanın vurgusu:** `run` metodunun imzası değiştirilemez, çünkü `Runnable` arayüzü Java sınıf kütüphanesiyle gelir ve kaynak kodu değiştirilemez. `run` parametre almaz. Görevin anlamlı bir iş yapması için gereken bilgiler kurucu ve `start`'tan önce çağrılan setter metotlar üzerinden verilmelidir.

## 14. Taraftar örneği ve süre ölçümü

### 14.1 Senaryo ve SoccerFan sınıfı

Hoca, "biraz komik" ama anlatılan her şeyi uygulamaya koyan bir örnek seçti: futbol maçı izleyen taraftarlar. Her taraftar 0 ile 1000 milisaniye arasında rastgele bir sürede heyecanlanıp takımı için tezahürat yapar; her aralık farklıdır. 10 tezahürattan sonra susar. Rastgele sayı üretmek için `java.util.Random` sınıfı kullanılır (ekrandan, 01:40:00):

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

Tezahürat sayısı ve en uzun bekleme süresi bütün taraftarlar için aynı olduğundan `public final static` tanımlanır. Farklı taraftarların farklı sayıda ya da farklı sıklıkta tezahürat etmesi istenseydi bunlar normal üye alan yapılıp kurucuyla verilirdi. Kurucu, takım adını ve tezahürat metnini alır. `run` içinde önce bir `Random` nesnesi oluşturulur. `nextInt(n)` metodu 0 ile n arasında bir tam sayı üretir. Döngüde önce tezahürat yazılır, sonra `Thread` sınıfının static `sleep` metoduyla rastgele süre beklenir. `sleep` checked bir istisna olan `InterruptedException` fırlatabileceği için kod `try` içine alınır ve `catch`'te `printStackTrace` çağrılır.

> **Ek bilgi (derste anlatılmadı):** `Random.nextInt(n)` 0 dahil, n hariç bir değer üretir; yani burada bekleme süresi 0 ile 999 milisaniye arasındadır.

### 14.2 Match sınıfı ve rastgele sıra

Diğer işlemler `Match` sınıfının `main` metodunda yapılır (ekrandan, 01:45:00):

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

Slayttaki numaralı oklar adımları gösterir: `new SoccerFan(...)` ikinci adım (kendi sınıfının nesnesi), `new Thread(...)` üçüncü adım, `aThread.start()` dördüncü adımdır.

Biri 6., biri 8. satırda tanımlanan taraftarların ilk tezahüratlarının kod sırasıyla geleceği düşünülebilir; her taraftar ilk tezahüratını çalışır çalışmaz yapar, sonra bekler. Buna rağmen dört taraftarın çalışma sırası kodlanan sırada olmayacaktır. Hoca, ilk tanımlanan taraftarın ilk tezahüratı yapma olasılığının dörtte bir (yüzde 25) olduğunu söyledi.

Program çalıştırıldığında dört taraftar 10'ar kez tezahürat yaptığından 40 satır çıktı beklenir; çıktı kopyalanıp bir belgeye yapıştırılarak 40 satır olduğu doğrulandı. Program çalışırken geliştirme ortamındaki kırmızı "sonlandır" düğmesi etkindi; `main`'de başka thread kalmayınca program bitti. İki çalıştırmanın çıktısı yan yana konunca sıranın farklı olduğu görüldü (ekrandan, 01:50:00): birinde ilk satırlar "G.S. Rulez!", "G.S. is the champ!", "F.B. is no.1!", "F.B. is the best!" iken diğerinde "G.S. is the champ!", "F.B. is no.1!", "G.S. Rulez!", "F.B. is the best!" idi. Sonraki denemelerde sıra yine kod sırasına benzedi; demek ki bir eğilim olabilir ama garanti yoktur.

> **Hocanın vurgusu:** En zor hatalar, sistemin her zaman yapmadığı hatalardır. Çıktının hep aynı sırada olmasını beklerken arada bir farklı çıkarsa bunun kaynağını bulmak çok uğraştırır. Thread'lerin hangi sırada başlayacağının garantisi yoktur.

### 14.3 run() ile start() farkı ve süre ölçümü

Tezahürat aralıkları rastgele olsa da çıktıların hızlı hızlı akmasının sebebi çok iş parçacıklı çalışmadır. Hoca `start()` çağrılarını `run()` ile değiştirdi (ekrandan, 01:55:00). Bu durumda paralellik olmaz: önce birinci taraftar bütün tezahüratlarını yapar, sonra ikinci, sonra üçüncü ve dördüncü. Program çok daha uzun sürer.

Süreyi ölçmek için `main`'in başına `long start = System.currentTimeMillis();` eklendi ve sonunda `System.currentTimeMillis() - start` yazdırıldı. `System` sınıfının static `currentTimeMillis` metodu, geçmişte sabit bir an olan 1 Ocak 1970 saat 00.00'dan metodun çalıştığı ana kadar geçen toplam milisaniyeyi `long` olarak döndürür. Programın başında ve sonunda çağrılıp fark alınınca programın kaç milisaniye sürdüğü bulunur.

Sıralı (`run()`) çalıştırma iki denemede 18406 ve 18307 milisaniye, yani yaklaşık 18 saniye sürdü (ekrandan, 02:40:00). Bu beklenen bir değerdir: 40 tezahüratın her birinden sonra ortalama yaklaşık yarım saniye beklenir (ara adım eklendi).

`start()`'a dönülünce program yalnız 7 milisaniye sürdü diye yazdı. Sebep şudur: 14. satırda son thread başlatıldıktan sonra `main` hemen 15. satıra geçti ve thread'ler paralel çalışırken süreyi hesapladı. Doğru ölçüm için bütün thread'lerin bitmesini beklemek gerekir; bunun yolu thread havuzlarıyla görülecektir. Bu yüzden hoca süreyi elle kronometreyle ölçtü: yaklaşık 6055, 7000 ve 6250 milisaniye (ortalama 6435). Dört süreç paralel çalıştırıldı, süreç 4 kat değil yaklaşık 3 kat hızlandı (18356 / 6435 yaklaşık 2,85). Bu, hızlanma çarpanının thread sayısı kadar olmadığına bir örnektir.

### 14.4 Aynı referansla birden fazla thread

Ders sonunda hoca örneğin başka sürümlerine de baktı. `Match`'te tek bir `aThread` referansı her seferinde yeni bir `Thread` nesnesine atanıp başlatılıyordu. Bunun bir sakıncası yoktur: her satırda `new` yeniden çalıştığı için bellekte ayrı ayrı thread nesneleri oluşur, biri ötekinin üzerine yazılmaz ve hepsi ayrı ayrı çalışır. Başka bir sürümde (`MatchWithoutTempThread`) referans hiç kullanılmadan `new Thread(new SoccerFan(...)).start();` yazılır; oluşturulan nesne bir işaretçiye atanmadan hemen başlatılır. İki sürüm arasında işlevsel bir fark yoktur.

## 15. Thread havuzları

Bir aradan sonra bir öğrenci thread'ler arası geçişin nasıl olduğunu sordu (Örnek Sorular bölümüne bakın). Ardından thread havuzlarına geçildi (ekrandan, 02:20:00).

Az sayıda görevi ayrı thread'lerde yürütmek kolayca yapılabilir. Ama tipik bir mikroişlemcide gerçekten paralel iş yürütebilen birim sayısı sınırlıdır. Bilgisayarda 8 çekirdek olduğunu, ya da bir sunucu anakartında 16'şar çekirdekli 4 işlemci, yani 64 çekirdek olduğunu düşünelim. 65. görev geldiğinde artık gerçek paralellik olmaz; görevler birazar sırayla çalıştırılır. Üstelik işletim sisteminin kendi süreçleri de vardır. Bu yüzden her görev için ayrı bir thread açmak çok yararlı değildir. Bunun yerine sistemden belirli boyutta bir havuz istenir ve görevler bu havuza yüklenir. Böylece sistemin bütün kaynakları ayrılmamış olur ve scheduler'ın diğer süreçler için eli rahatlar.

Örneğin problem 64 ya da 100 paralel işe bölünebilse bile sistem kaynaklarının dörtte birini kullanmak istiyorsak, 64 çekirdekli sunucuda 16 thread'lik bir havuz yeter. Zaten 16 thread ile 16 kat hızlanılmayacağı da bilinir: her algoritmanın bir kesim (cut-off) noktası vardır; sistem kaynakları sınırsız olsa bile o noktadan sonra paralel iş sayısını artırmak hızı artırmaz. Bu nokta belirlenebiliyorsa o boyutta bir havuz istemek sistemin genel başarımı için yararlıdır.

Havuzun bir yararı daha vardır: havuzdaki thread'ler bitti mi, bitmedi mi diye sorulabilir, bitmeleri beklenebilir ya da zorla bitirilebilir. Böylece önceki bölümde yapılamayan süre ölçümü yapılabilir.

Java bu mantığı `java.util.concurrent` paketiyle verir. Slayttaki UML sınıf şeması metin olarak (ekrandan, 02:20:00):

| Tür | Üyeler | İlişki |
|---|---|---|
| `«interface» Executor` | `+ execute(object : Runnable)` | - |
| `«interface» ExecutorService` | `+ shutdown() : void`, `+ shutdownNow() : List<Runnable>`, `+ isShutdown() : boolean`, `+ isTerminated() : boolean` | `Executor`'dan kalıtım |
| `Executors` | `+ newFixedThreadPool(nThreads : int) : ExecutorService`, `+ newCachedThreadPool() : ExecutorService` | `ExecutorService`'e kesikli okla bağımlı; iki metot için "static methods" notu |

- `execute`: parametre olarak bir `Runnable` nesnesi alır ve çalıştırmaya başlar. `SoccerFan` `Runnable`'ı gerçeklediği için bir `SoccerFan` nesnesi verilebilir.
- `shutdown`: havuzun kapanması için sinyal gönderir. Havuz, içindeki görevler bitince kendiliğinden kapanmaz; çünkü Java'da bir havuzun, kapatılana kadar bellekte kalıp sonradan yeni görevler alabilmesi istenmiştir. Bu yüzden başka iş kalmadıysa havuz kapatılmalıdır. Havuzda çalışan görev yoksa hemen kapanır; varsa onların bitmesini bekler, sonra kapanır.
- `shutdownNow`: havuzu hemen kapatır ve henüz işi bitmemiş görevleri bir liste olarak döndürür; bunlar sonra tek tek ya da başka bir havuzda çalıştırılabilir.
- `isShutdown`: kapatma sinyali gelmişse (yani `shutdown` çağrılmışsa) `true` döner. Havuz bekleyen görevleri bitirirken de `true` döner.
- `isTerminated`: havuz gerçekten tamamen kapandıysa `true` döner. Süre ölçümü bu metot `true` döndürünce yapılacaktır.

Havuz doğrudan kurucuyla değil dolaylı olarak `Executors` sınıfının iki static metodundan biriyle elde edilir:

- `newFixedThreadPool(int nThreads)`: aynı anda en fazla kaç thread çalışabileceği sabit olan bir havuz verir (5, 6, 10 vb.).
- `newCachedThreadPool()`: havuz boyutunun önemli olmadığı, boyutu Java sanal makinesinin dinamik ayarladığı bir havuz verir.

İkisi de static metottur. Hoca, her satırın yanına `{static}` yazmak yerine UML not gösterimiyle iki metodun static olduğunu belirtmenin şemayı daha derli toplu yaptığını söyledi.

> **Ders sonrası not:** Hoca, `Executors` sınıfının `ExecutorService` arayüzünü gerçeklediğini söyledi. Doğrusu: `Executors`, yalnız static fabrika metotları olan bir yardımcı sınıftır ve bu arayüzü kendisi gerçeklemez. Metotların döndürdüğü nesneler `ExecutorService`'i gerçekleyen bir sınıftandır (büyük olasılıkla `ThreadPoolExecutor`). Slayttaki şemada da `Executors` ile `ExecutorService` arasındaki ilişki gerçekleme değil, kesikli okla gösterilen bağımlılıktır.

## 16. Havuzla taraftar örneği ve havuz boyutu deneyleri

### 16.1 SoccerFan değişmeden havuza geçiş

Slayttaki yönergeler (ekrandan, 02:25:00): önceki örnek havuzda çalışacak biçimde değiştirilir, `SoccerFan` sınıfı değiştirilmez, farklı boyutlarda sabit havuzlar denenir.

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

Artık görevler `Thread` üzerinden değil havuz (executor) üzerinden çalıştırılır. `SoccerFan` yalnız paralel yürüyecek iş mantığını içerdiği için değişmez; yalnız yürütme mekanizmasıyla ilgili olan `main` değişir. Hocaya göre bu, hem tasarımın iyi yapıldığını hem de Java'nın çok iş parçacıklı altyapısının iyi tasarlandığını gösterir. Tek tek ya da havuzla çalışma düzenini değiştirmek için iş mantığı sınıfını da değiştirmek gerekseydi tasarımda bir terslik olurdu.

`shutdown` çağrılmazsa taraftarlar işini bitirdikten sonra havuz kendiliğinden kapanmaz; teoride ona yeni görevler verilebilir. Ama `main`'de başka iş kalmadığı için havuzun görevler bitince kapanması istenir. Havuz, aradaki bütün görevler bitmeden kapanmaz. Çalıştırınca yine 40 satır çıktı üretildi; elle ölçülen süre yaklaşık 6900 milisaniyeydi.

### 16.2 isTerminated ile süre ölçümü

Bütün görevlerin bitişini ölçmek için `main` şöyle değiştirildi (ekrandan, 02:35:00 ve 02:45:00):

```java
public static void main(String[] args) {
    long begin = System.currentTimeMillis();
    ExecutorService pool = Executors.newCachedThreadPool();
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
```

`shutdown`'dan sonra ekrana "Shutdown initiated" yazılır, sonra `while(!pool.isTerminated());` satırında havuz sonlanmadığı sürece boş döngüde beklenir. Bu bir meşgul beklemedir; hoca burada bundan kaçılamadığını, programın bitişini beklemenin en rahat yolunun bu olduğunu söyledi. Yalnız `main` thread'i meşgul bekler, diğer thread'ler işlerini yapar. Havuz kapanınca "Shutdown complete" ve geçen süre yazılır. Çıktıda "Shutdown initiated" satırı tezahüratların arasında, en başlarda görünür, çünkü havuz hemen kapanmaz.

> **Ek bilgi (derste anlatılmadı):** Meşgul beklemeden kaçınmak için `ExecutorService`'in `awaitTermination(süre, birim)` metodu kullanılabilir; bu metot havuz kapanana ya da süre dolana kadar çağıran thread'i bloke eder.

### 16.3 Ölçüm sonuçları

Hoca ölçümleri bir hesap tablosuna yazıp ortalamalarını aldı (ekrandan, 02:40:00). Değerler milisaniyedir; ortalamalar python ile yeniden hesaplandı.

| Çalıştırma biçimi | Ölçümler (ms) | Ortalama (ms) |
|---|---|---|
| `run()` ile sıralı | 18406, 18307 | yaklaşık 18357 |
| `start()` ile thread'ler (elle kronometre) | 6055, 7000, 6250 | 6435 |
| `newCachedThreadPool()` | 6900 (elle), 5943, 4741, 6005 | yaklaşık 5897 |
| `newFixedThreadPool(4)` | 6795, 5849, 6982 | 6542 |
| 4'ten büyük sabit havuz | 4427, 5050, 5648, 5673 | yaklaşık 5200 |
| `newFixedThreadPool(2)` | 11313, 10928, 11334 | yaklaşık 11192 |
| `newFixedThreadPool(3)` | yaklaşık 8000, 7828 | tabloda yok |

<!-- BELİRSİZ: "4'ten büyük" sabit havuzun boyutu altyazıda ve karelerde okunmuyor -->

Değerlendirme:

- Önbellekli havuz (cached) elle tutulan thread süresinden biraz iyi görünür (yaklaşık 5900'e karşı 6435), ama hoca işin içinde rastgelelik olduğu için bundan emin olunamayacağını söyledi. Daha sağlıklı karşılaştırma için tezahürat süresi sabit bir sayıya çekilmeli ya da her sürüm örneğin onar kez çalıştırılmalıdır.
- 4 boyutlu sabit havuz bütün görevleri aynı anda alabildiği için ortalama yaklaşık 6500 ms çıktı. Havuz 4'ten büyük yapılınca fark olmaması beklenirken ortalama yaklaşık 5200 ms'ye indi; hoca bunun güçlü bir olasılık olduğunu ama çok önemli olmadığını söyledi.
- Havuz 2'ye düşürülünce dört görevden aynı anda en fazla ikisi çalışır. Hoca sürenin yaklaşık iki katına (6000'lerden 12000'lere) çıkmasını bekledi; ölçülen ortalama yaklaşık 11192 ms oldu. 3 boyutlu havuzda ise 6000 ile 11000 arasında, yaklaşık 8000'li değerler beklendi ve 8000 ile 7828 ms ölçüldü. Sonuç tahmin edilen biçimde ölçeklendi.

## 17. Havuzda farklı sınıflardan görevler

Bir havuzda illa aynı türden thread'ler olması gerekmez. Hoca taraftarlara bir hakem ekledi: hakem de 0 ile 1000 milisaniye arasında aralarla "sakin olun" gibi bir uyarı yapsın. Önce çalışma mantığı `SoccerFan`'a çok benzediği için takım tutmayan, yalnız tezahürat metni olan bir `Refree` sınıfı `SoccerFan`'dan kalıtımla türetildi; üst sınıf kurucusuna yalnız tezahürat metni, takım adı olarak `null` gönderildi. Havuz önbellekli yapıldı ve en az 5 thread olduğu için yaklaşık 7000 ms beklendi; yaklaşık 6800 ms ölçüldü. Hakemin satırları takım adının yerinde `null` ve ardından boşluk olduğu için farklı hizalandı.

Ardından `SoccerFan`'dan kopyalanarak, ama kalıtım kullanılmadan, ayrı bir `RefreeV2` sınıfı yazıldı; takım adı yoktur, yalnız tezahürat metni vardır. Bu noktada `SoccerFan` ile `RefreeV2` arasında tek ortak nokta ikisinin de `Runnable` arayüzünü gerçeklemesidir; kodları benzese de tamamen farklı sınıflardır. Havuza `pool.execute( new RefreeV2("Play fair!") );` satırı eklendi (ekrandan, 02:45:00). Program sorunsuz çalıştı; hakemin uyarıları tezahüratların arasına karıştı ve bütün görevler bitince havuz kapandı. Böylece farklı sınıflardan olan görevlerin aynı havuzda yer alabileceği gösterildi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:50:17): İç sınıf örneğinde `main` içindeki `Person kisi` değişkeni gibi bir `Person` referansı dış sınıfta üye alan olarak tanımlansa, iç sınıftan buna erişilebilir mi?

> **Çözüm (derste verildi):** Evet. Hoca örnek olarak dış sınıfa `private Person mom, dad;` gibi alanlar ekledi ve iç sınıfın `toString` metodunda `return "my mom is " + mom.toString();` benzeri bir ifadeyle bu alanı kullandı; derleme hatası çıkmadı. İç sınıf dış sınıfın private alanları dahil bütün üyelerine erişebildiği için dış sınıfta tanımlı bir `Person` referansına da erişebilir.

**Soru 2** (derste sözlü, 02:10:35): Çok iş parçacıklı çalışmada işlemci bir thread'in kodunu bir noktada kesip başka bir thread'e geçiyorsa, sonra kestiği noktaya nasıl geri döner?

> **Çözüm (derste verildi):** Her thread'in kodu makine komutlarına ayrılmıştır ve thread'in o kodda hangi komutta kaldığını gösteren bir kod işaretçisi (program sayacı) vardır. Scheduler bir thread'i etkinleştirmeye karar verdiğinde, o thread'in kodunun bellekteki yerinde işaretçi nerede kaldıysa oradan devam edilir. O anda işlemcinin yürüttüğü bağlamın (context) başka bir thread'e taşınması gerekir; thread'ler arası geçişin ek yükü buradan gelir. Öğrencinin "bu durumda bellek çok mu dolar" sorusuna hoca, haklı olabileceğini ama dört thread aynı kodu çalıştırdığı için arka planda büyük olasılıkla kodu ortak kullanıp yalnız ayrı kod işaretçileri tutan optimizasyonlar yapıldığını düşündüğünü söyledi. Hoca bu konunun donanım, işletim sistemi ve Java sanal makinesi düzeyindeki ayrıntılarına girmedi.

**Soru 3** (ekrandan, 00:15:00): Slayttaki kişi kaydetme kodunun altında "HW: Do not use an array" (ödev: dizi kullanma) notu vardır. Kişileri dizi yerine bir koleksiyonda tutup dosyaya kaydeden ve geri okuyan kodu yazın.

> **Çözüm (derste verildi):** Bölüm 4'teki çözüm: kişiler bir `LinkedList<Contact>` içine `add` ile eklenir, liste tek bir `writeObject(contacts)` çağrısıyla yazılır, okurken `(LinkedList<Contact>) reader.readObject()` ile geri alınıp `for` döngüsüyle yazdırılır. Okumada `IOException` ve `ClassNotFoundException` yakalanır; `Contact` sınıfı `Serializable`'ı gerçeklemelidir.

**Soru 4** (ekrandan, 02:25:00): Taraftar örneğini havuzda çalışacak biçimde değiştirin (`SoccerFan` sınıfı değişmeyecek) ve farklı boyutlarda sabit havuzlar deneyin.

> **Çözüm (derste verildi):** Bölüm 16'daki `MatchWithPool` sınıfı: `Executors.newFixedThreadPool(n)` ile havuz alınır, dört taraftar `execute` ile verilir, `shutdown` çağrılır ve `isTerminated()` ile bitiş beklenerek süre ölçülür. Dört görev için n = 4 ile yaklaşık 6500 ms, n = 3 ile yaklaşık 8000 ms, n = 2 ile yaklaşık 11000 ms ölçüldü. n, görev sayısından küçükse aynı anda en fazla n görev çalıştığı için süre uzar.

## Dersin Toparlaması

Ders, nesne akışlarıyla dosya işlemlerinin tamamlanmasıyla başladı. `File` sınıfının dosya yönetimi metotları, `ObjectOutputStream`/`ObjectInputStream` zincirleriyle serileştirme, `Serializable`, `transient` ve `serialVersionUID` kuralları tekrar edildi. Java'da nesne akışında dosya sonunu güvenle sınamanın yolu olmadığı, istisnayı yakalayarak akış yönetmenin yanlış olduğu ve en iyi çözümün nesneleri içinde bulundukları koleksiyonla tek nesne olarak kaydetmek olduğu gösterildi. Ardından iç sınıflar işlendi: dış sınıfın private üyelerine erişim, private iç sınıfla bir sınıfı yalnız tek bir sınıfa açma, iç sınıf nesnesinin dış sınıf nesnesi üzerinden oluşturulması, iç sınıfı public yapıp import etme, dış sınıfa iç sınıf türünden alan koyarak private iç sınıfı public metotlarla kullanma ve `DisSinif.this`.

Dersin son bölümünde çoklu iş parçacığına girildi. Multitasking ile multithreading ayrıldı, thread yaşam döngüsü ve scheduler'ın belirleyici rolü, meşgul beklemenin sakıncaları ve `sleep`/`InterruptedException` anlatıldı. `Runnable` + `Thread` + `start` adımları taraftar örneğiyle uygulandı. `run()` ile sıralı, `start()` ile paralel çalıştırma arasındaki süre farkı (yaklaşık 18 saniyeye karşı 6-7 saniye) ölçüldü. Son olarak `java.util.concurrent` paketindeki thread havuzları tanıtıldı ve farklı havuz boyutlarının süreye etkisi denendi. Bir sonraki derste yarış durumu (race condition), bundan korunma yolları ve thread güvenliği (thread safety) konularının işleneceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
