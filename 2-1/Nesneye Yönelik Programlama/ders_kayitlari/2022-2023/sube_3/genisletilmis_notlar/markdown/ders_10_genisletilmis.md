# Ders 10 Genişletilmiş Notu: Typecasting, Dosya İşlemleri, Serileştirme ve Inner Class'lar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Typecasting ve Sınıf Hiyerarşisi
- 2. Typecasting Örneği: Market Rafı
- 3. Tarih Sınıfları ve Casting
- 4. Dosyalarla Çalışmaya Giriş
- 5. Dosya İşlemleriyle İlgili İstisnalar
- 6. File Management ve java.io.File Sınıfı
- 7. Akışlarla G/Ç: Binary–Text, Sıralı–Rastgele Erişim
- 8. Serileştirme ve transient
- 9. Annotation'lar
- 10. Kod Örneği: Kişileri Dosyaya Yazmak ve Okumak
- 11. Inner Class'lar
- Örnek Sorular

## 1. Typecasting ve Sınıf Hiyerarşisi

Ders, bir önceki haftadan kalan konularla başladı: typecasting kavramını toparlamak, dosya işlemleri ve inner class'lar. Typecasting şimdiye kadar birçok örnekte, özellikle üst sınıf (superclass) ile alt sınıf (subclass) arasında, farkında olmadan kullanıldı. İlkel türlerde (`int`, `double` gibi) yapılan cast'e benzer biçimde nesneler arasında da cast yapılabilir.

Slayttaki maddeler şunlardır (ekrandan, 00:10:00):

- An instance of a sub class can be used wherever an instance of its super class is expected.
  - Type-Safe Operation
- We can convert a specific object to a more general one without loosing any information.
- You can make a manual cast from one type to another, according to the following rules:
  - From the interface to the class of the object
  - From the super class to the sub class

Hoca ilk maddeyi bir çalışan hiyerarşisiyle açıkladı: `Employee` sınıfının altında mühendis, sekreter gibi alt sınıflar olsun. Bir sekreter nesnesini `Employee` türünden bir değişkenle tanımlayabiliriz. Şimdiye kadar kullanılan en temel typecasting budur ve bunlara tür güvenli (type-safe) işlemler denir.

Bu dönüşümde bilgi kaybı olmaz. Üst sınıflar daha az bilgi barındırır; alt sınıflarda bunlara ek bilgiler vardır. Alt sınıf nesnesini üst sınıf olarak görmek yalnız bakış açısını daraltır, nesneden bir şey eksiltmez.

Buna ek olarak programcı elle (manuel) cast da yapabilir: bir arayüzden o arayüzü gerçekleyen sınıfa ya da bir üst sınıftan alt sınıfa. Hoca burada "her şey her şeye cast olmaz" uyarısını yaptı; cast ancak bu hiyerarşi ilişkileri varsa anlamlıdır.

> **Ek bilgi (derste anlatılmadı):** Alt sınıftan üst sınıfa dönüşüme genellikle upcasting, üst sınıftan alt sınıfa dönüşüme downcasting denir. Downcasting derleme zamanında kabul edilse de nesnenin gerçek türü uymuyorsa çalışma zamanında `ClassCastException` fırlatılır. Bu yüzden önce `instanceof` ile tür sınanır.

## 2. Typecasting Örneği: Market Rafı

### 2.1 UML diyagramını okumak

Slayttaki diyagram şu öğelerden oluşur (ekrandan, 00:15:00):

| Öğe | Tür | Üyeler |
|---|---|---|
| `Item` | `«interface»` | (diyagramda üye yazılmamış) |
| `Food` | sınıf, `Item`'ı gerçekler | `- expireDate : Date`; `+ Food(expireDate : Date)`; `+ getExpireDate() : Date`; `+ isExpired() : boolean` |
| `Electronics` | sınıf, `Item`'ı gerçekler | (alanları ve metotları gizlenmiş) |
| `MarketShelf` | sınıf | `- items : LinkedList<Item>`; `+ addItem(Item) : boolean`; `+ doesExist(Item) : boolean`; `+ printExpiredItems()` |

İlişkiler ve notlar:

- `Food` ve `Electronics`'ten `Item`'a kesikli çizgili, içi boş üçgen uçlu oklar çizilmiştir (arayüz gerçekleme).
- `MarketShelf` ile `Item` arasında `MarketShelf` tarafında `1`, `Item` tarafında `*` çokluğu olan, `Item`'a yönelen bir association vardır.
- Not kutuları: `Electronics`'e bağlı "electronics do not expire"; `Item`'a bağlı "some methods excluding expiration operations".

Hoca önce arayüzün altını çizdi: arayüz UML'de bir sınıf gibi kutuyla gösterilse de bir sınıf değildir, kendi başına ayrı bir yapıdır. `Item` arayüzünden iki sınıf türetilmiştir: `Food` ve `Electronics`.

`Electronics` sınıfında ne alan ne metot görünür. Bu, onların olmadığı anlamına gelmez; daha önce bahsedilen bilgi gizleme (hidden information) kavramıyla diyagramda gösterilmemişlerdir. Diyagramdaki notlar, elektronik ürünlerin son kullanma tarihi olmadığını, bazı ürünlerin ise son kullanma tarihine göre işlem görmesi gerektiğini anlatır. Hoca bunu günlük hayattan açıkladı: bir bilgisayarın da amortisman açısından bir ömrü vardır ama arkasında son kullanma tarihi yazmaz; marketten alınan bir kekin arkasında ise yazar.

`Food` sınıfında `expireDate` alanı, bir kurucu, son kullanma tarihini döndüren bir getter ve ürünün süresinin dolup dolmadığını (muhtemelen tarih karşılaştırmasıyla) `boolean` olarak döndüren `isExpired()` metodu vardır.

`MarketShelf` (market rafı) içinde ürünler bağlı liste (`LinkedList<Item>`) olarak tutulur. Hoca, ilk haftalarda `LinkedList` ve `ArrayList` örnekleri yaptığını, bu yapıların aslında generic sınıflar olduğunu ve ilerleyen haftalarda generic tanımlar üzerinden ayrıntılı anlatılacağını belirtti. Rafa ürün eklenebilir (`addItem`), bir ürünün rafta olup olmadığı kontrol edilebilir (`doesExist`) ve süresi geçmiş ürünler ekrana yazdırılabilir (`printExpiredItems`). <!-- BELİRSİZ: Hoca ilişkiyi altyazıda "bire ... bir ilişki", "bir market rafında bir tane item bulunabilir" diye anlattı; diyagramda çokluk 1 – * olduğundan doğru okuma büyük olasılıkla "bir rafta birden çok ürün bulunur" biçimindedir. -->

### 2.2 printExpiredItems metodu

Slaytta arayüz ve sınıf tanımları verilmemiş, doğrudan typecasting'in yapıldığı metoda odaklanılmıştır (ekrandan, 00:15:00):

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

Akış şöyledir:

1. Raftaki her ürün `Item` türüyle dolaşılır. Bu ürünlerin bir kısmı `Food`, bir kısmı `Electronics`'tir.
2. `item instanceof Food` ile ürünün yiyecek olup olmadığına bakılır. Yiyecek değilse son kullanma tarihi ilgilendirmez, sonraki ürüne geçilir.
3. Yiyecekse `(Food)item` ile cast edilir. Hoca bunu C'de bir değeri `(int)` ile cast etmeye benzetti; fark, burada bir üst sınıf/arayüz ile alt sınıf ilişkisinin bilinmesidir.
4. Cast edilen nesnenin `isExpired()` metodu çağrılır; süresi geçmişse bayrak `true` yapılır ve ürün yazdırılır.
5. Hiç süresi geçmiş ürün yoksa "All items are fresh!" yazılır.

Ürün `Electronics`'e cast edilip `isExpired()` çağrılmak istenseydi, `Electronics`'te böyle bir metot olmadığı için derleyici hata verirdi.

Hoca alıştırma olarak şunu önerdi: `Item` arayüzünü soyut (abstract) bir sınıf olarak tanımlayın; bu durumda hangi metotların üst sınıfa taşınabileceğini ve tasarımın nasıl değişeceğini kendiniz kurgulayın.

## 3. Tarih Sınıfları ve Casting

Hoca, özellikle gelecek yıl alınacak veritabanı derslerinde tarih ve zamanın önem kazanacağını belirterek bir ek bilgi verdi: bilgisayar sistemlerinde tarih 1 Ocak 1970'ten başlar. O andan bu yana geçen milisaniye sayısı, sığdığı uygun bir sayı türünde saklanır. Sistemin zamanı istendiğinde bu değer bir fonksiyon ya da metottan geçirilerek yıl, ay, gün, saat, saniye gibi alt parçalara ayrılır.

Slaytta bir `Calendar` ve bir `Date` sınıfının birlikte kullanıldığı bir örnek vardı. `Date`'in tuttuğu bilgi (gün, ay, yıl gibi) ile `Calendar`'ın tuttuğu bilgi farklı olabilir; doğru metotlarla biri diğerine dönüştürülebilir ve bu da bir tür casting'dir. Hoca örneği çalıştırmadı, öğrencilerin kendilerinin denemesini istedi. <!-- BELİRSİZ: Calendar–Date örnek kodunun slaytı karelerde yok; kodu metne aktarılamadı. -->

`isExpired()` içinde yapılan iş de tarihle ilgilidir: yukarıda tanımlanan son kullanma tarihi, bugünün tarihini taşıyan yeni bir `Date` nesnesiyle karşılaştırılır. `Date` sınıfında bir tarihin diğerinden önce olup olmadığı `before` metoduyla sorgulanabilir.

Hoca ayrıca Java'da bazı sınıfların ya da kurucuların zamanla kullanımdan kalktığını (deprecated), IDE'nin bunları sarıyla işaretleyip uyarı verdiğini hatırlattı. İleriki sürümlerde kaldırılmayacak kurucuları bulup onlarla ilklendirme yapmak tavsiye edildi.

## 4. Dosyalarla Çalışmaya Giriş

Programlamaya giriş derslerinde dosya işlemleri yapılmıştı; Java'da da dosyadan okuma ve dosyaya yazma yapılır. Hoca bir uyarıyla başladı: büyük bir otomasyon sistemi, masaüstü, mobil ya da web uygulaması geliştirirken veriyi doğrudan dosyalarda tutmak her zaman verimli değildir. Bunu daha etkili yapmanın yolu veritabanı yönetim sistemleridir. O derste dosyaların ikincil bellekte (disklerde) nasıl organize edildiği, nasıl tutulduğu ve onlara nasıl erişildiği ile sorgulama dili SQL görülecektir.

Bu dersteki konu ise bir dosyaya ya da klasöre yazmaktır. Örneğin kendi uygulamanızın içinden "şu klasöre şöyle bir dosya ekleyelim" ya da "şu klasörün içine başka bir klasör ekleyelim" gibi bir dosyalama sistemi kurmak isteyebilirsiniz. Java bunun için gerekli arayüzleri (API'leri) sağlar.

## 5. Dosya İşlemleriyle İlgili İstisnalar

Konuya önce ilgili istisnalarla girildi. Slayttaki liste (ekrandan, 00:25:00):

- `java.io.IOException`: Represents I/O exceptions in general.
- `java.io.EOFException extends IOException`: Indicates that the end of file or stream has been reached unexpectedly.
- `java.io.FileNotFoundException extends IOException`: Indicates that the requested file cannot be found in the given path.
- `java.lang.SecurityException extends java.lang.RuntimeException`: Indicates that the requested operation cannot be executed due to security constraints.

`IOException`, dosyada okuma ya da yazmayla ilgili bir sorunla karşılaşıldığında karşımıza çıkan temel istisnadır ve diğerleri ondan türetilmiştir. Hoca, `IOException`'ın yalnız dosyalarla ilgili olmadığını, ağdan gelen veri gibi akışlarda ve bellek erişimlerinde de G/Ç sorunları olabileceğini hatırlattı.

- `EOFException`: Dosyadan 15 veri okumaya çalışıyorsunuz ama dosyada 14 ya da 12 veri var. Dosyanın sonuna ulaşmanıza rağmen okumaya devam ederseniz bu istisnayı alırsınız.
- `FileNotFoundException`: Açmak istediğiniz dosyanın adı sandığınız ad olmayabilir ya da dosya baktığınız yolda (klasörde) bulunmayabilir.
- `SecurityException`: Dosya ve klasörlerde farklı kullanıcı tipleri için farklı okuma/yazma erişim düzeyleri olabilir. Erişiminiz kısıtlıysa bu tür bir istisna üretilebilir.

Bu istisnaların önce anlatılmasının nedeni şudur: dosya işlemlerinde istisnayla karşılaşma ihtimali çok yüksektir. Bu yüzden kod mutlaka `try`–`catch` blokları içinde yazılmalıdır: `try` istisna çıkabilecek kodu kapsar, `catch` istisnanın nasıl ele alınacağını belirler, `finally` ise her durumda yapılması gerekenleri içerir.

> **Hocanın vurgusu:** Dosya işlemlerinde istisna olasılığı çok yüksektir; kodlarımızı muhakkak `try`–`catch` blokları içinde değerlendirmeliyiz.

## 6. File Management ve java.io.File Sınıfı

### 6.1 İki grup dosya işlemi

Slayta göre Java'da dosya işlemleri iki ana gruba ayrılır (ekrandan, 00:25:00):

- File management: dosya ve klasör oluşturma, yeniden adlandırma, silme gibi işlemler.
- I/O operations: dosyanın içine girip içindeki veriyi okuma ve değiştirme.

Hoca farkı bir örnekle açıkladı: `a.txt` adlı bir dosyanın adını `b.txt` yapmak, onu kopyalamak, iç içe on klasör oluşturmak ya da on klasörü bir yere kopyalamak file management'tır. Dosyanın içine girip içinde yazan bilgileri değiştirmek ise G/Ç işlemidir.

### 6.2 File sınıfının kurucuları ve yol ayırıcı

Bu işlemler için `java.io` paketindeki `File` sınıfı ve onunla ilişkili sınıfların metotları kullanılır. `File` sınıfının kurucusu dosya adını alır; bir `File` nesnesi o dosyanın adı (yolu) verilerek oluşturulur.

Slayttaki uyarıya göre dosya adı verilirken tam yol (full path) verilmesi beklenir: hangi diskten başlayarak hangi klasörlerin altına yerleşileceği yazılır. Ya da göreli bir yol verilebilir; örneğin ev (home) klasörü ya da masaüstü gibi bir ortam değişkenine (environment variable) göre başlayan yollar kullanılabilir.

Yol ayırıcı (path separator) Windows'ta ters eğik çizgi (`\`), Unix/Linux tarafında düz eğik çizgidir (`/`). Ters eğik çizgi Java dizgelerinde kaçış (escape) karakteri olduğundan, yol içinde kullanılırken iki kez yazılır (`\\`). Ayırıcının ne olduğunu bilmiyorsanız, `File` sınıfında statik olarak tanımlı `File.separator` ve `File.separatorChar` hazır değerleri kullanılabilir.

`File` sınıfının birden çok kurucusu vardır. Yolu ve adı ayrı ayrı alan bir kurucu da bulunur. Hoca bunun kullanım yerini şöyle örnekledi: bir `for` döngüsüyle aynı klasöre farklı adlarla 100 dosya yerleştirecekseniz, klasörü sabit tutup yalnız adı değiştirebilirsiniz. <!-- BELİRSİZ: Kurucu imzalarının yer aldığı slayt karelerde yok; yalnız altyazıdan alındı. -->

### 6.3 File sınıfının metotları

Slayttaki "Some methods of the class java.io.File" listesi (ekrandan, 00:30:00):

| Metot | Açıklama (slayttan) |
|---|---|
| `boolean exists()` | tells whether the file exists or not |
| `boolean isFile()` | returns true if this File object represents a file, false otherwise, i.e. this object represents a folder |
| `File getParentFile()` | Returns the directory where this file/folder resides |
| `String getCanonicalPath() throws IOException` | Returns the full path of the file/folder, including the file name |
| `boolean canRead()` | Can this application read form this file? |
| `boolean canWrite()` | Can this application write to this file? |
| `boolean createNewFile()` | Actually creates the file. Only for files! |
| `boolean mkdir()` | Actually creates the folder. Only for folders! |
| `boolean mkdirs()` | Actually creates the folder with all necessary parent folders. Only for folders! |
| `boolean renameTo(File newName)` | Renames the file |
| `boolean delete()` | Deletes the file |

Hoca bunları sırayla anlattı: erişilmek istenen şeyin var olup olmadığı, bir dosya mı yoksa klasör mü olduğu, bulunduğu üst klasör, tam yolu, okuma ve yazma izinleri sorgulanabilir; yeni dosya, yeni klasör ya da iç içe bir klasör dizisi oluşturulabilir; dosya yeniden adlandırılabilir ya da silinebilir.

### 6.4 Silme işlemlerinde kullanıcı onayı

Bu metotların hiçbiri "emin misiniz?" diye sormaz. Hoca örnek verdi: bir şirkette bütün çalışanların maaş ve özlük bilgilerinin tutulduğu bir dosya var ve "bu dosyayı sil" dediniz; metot hiçbir uyarı vermeden siler. Programcı olarak bu soruları kullanıcıya sizin sormanız gerekir: bir açılır pencereyle ya da komut satırında dosyanın adını göstererek onay istemek, çok önemli verilerde birkaç kez sormak gibi. Kullanıcılar Windows'ta sildikleri bir klasörü Ctrl-Z ile geri getirmeye alışkındır; sizin programınızda geri alma özelliği yoksa, silinen verinin bir daha erişilemeyeceği açıkça bildirilmelidir.

> **Hocanın vurgusu:** Dosya silme gibi geri dönüşü olmayan işlemlerde metotlar onay sormaz; onayı kullanıcıdan almak programcının sorumluluğudur.

## 7. Akışlarla G/Ç: Binary–Text, Sıralı–Rastgele Erişim

Slayttaki maddeler (ekrandan, 00:35:00):

- I/O OPERATIONS USING STREAMS
  - Any I/O source is represented as stream in Java
    - Files, memory, command prompt, network, etc.
  - Binary vs. Text format:
    - Binary I/O is fast and efficient, but it is not easily readable by humans.
    - Text I/O is the opposite.
  - Random vs. Sequential access:
    - Sequential access: All records are accessed from the beginning to the end
    - Random access: A particular record can be accessed directly.
    - Disk files are random access, but streams of data from a network are not.

### 7.1 Akış (stream)

Dosyalarla uğraşırken akış yapısı kullanılır; akış kabaca bir bayt dizisidir. Akışlar yalnız dosyalarda değil, belleğe veri yerleştirirken ya da ağdan akan veriyi izlerken de karşımıza çıkar. G/Ç işlemleri temelde akış olarak değerlendirilir ve birazdan görülecek serileştirme de bu yapıyla yapılır.

### 7.2 Binary ve text biçim

Dosya diske ikili (binary) ya da metin (text) biçiminde yazılabilir. Metin biçimindeki bir dosya açıldığında, insan olarak verinin nasıl tutulduğu doğrudan okunabilir. İkili biçimde ise yazdırılabilir karakterler görünse de araya yıldız, tilde, dikey çizgi gibi anlamsız görünen işaretler, yazdırılamayan (non-printable) karakterler ve satır sonları karışır; insanın okuması elverişli değildir. Buna karşılık ikili biçimde hem okuma hem yazma hızı çok yüksektir. Metin biçiminde veri hızı düşüktür ama okunabilirlik yüksektir. Hangisinin seçileceği ihtiyaca bağlıdır.

### 7.3 Sıralı ve rastgele erişim

Hoca bu kavramın bilgisayar bilimlerine giriş derslerinde de anlatıldığını hatırlattı. Sıralı erişimde (sequential access) bir veriye ulaşmak için ondan önceki bütün verilerden geçmek gerekir. Rastgele erişimde (random access) ise bellek ya da disk içindeki herhangi bir veriye, öncekilere uğramadan doğrudan ulaşılır. Bugünkü bilgisayar sistemleri genellikle rastgele erişimle çalışır (RAM, "random access memory").

Hoca sıralı erişimi kasetlerle canlandırdı: bir kasette 12 numaralı şarkıyı dinlemek için önce 11 şarkıyı dinlemek ya da ileri sarmak gerekir; ileri sarmak da sesi çalmadan manyetik bandı hızla dolamak demektir ve zaman alır. MP3 çalarlarda, telefonlarda ya da müzik uygulamalarında ise istenen şarkıya dokunulur ve doğrudan erişilir.

Günümüzdeki sabit diskler ve SSD'ler genellikle rastgele erişimlidir (manyetik bantlı, güvenlik amacıyla kullanılan sıralı ortamlar da vardır). Ağdan gelen veri ise sıralıdır: 10 GB'lık bir veri ağ üzerinden belli bir sırayla gelir; üçüncü gigabayttaki veriyi okumak için ilk ikisinin gelmiş olması gerekir.

Hoca örneklerde, dosyayı ikili biçimde nasıl yazıp nasıl okuyacağımız üzerinde duracağını, çünkü bu biçimin daha hızlı ve verimli olduğunu söyledi.

## 8. Serileştirme ve transient

### 8.1 Serileştirme

Bir sınıftan üretilmiş bir nesnenin tamamını diske ikili biçimde yazabilmek için o nesnenin serileştirilebilir olması gerekir. Bunun için sınıf `java.io` paketindeki `Serializable` arayüzünü gerçekler. Yazma işlemi `FileOutputStream` ve `ObjectOutputStream` nesneleri zincirleme (cascade) kullanılarak yapılır.

### 8.2 transient anahtar sözcüğü

Bir çalışanın bütün bilgilerini dosyaya yazdığınızı düşünün; 10 ya da 100 çalışan olabilir. Çalışanın 10 alanından 9'unu yazmak istiyor, maaş bilgisini ise güvenlik ya da başka nedenlerle dosyaya yazmak istemiyorsunuz. Dosyaya yazılmayan bir veriyi dosya okunduğunda da bulmak istemezsiniz. "Maaş alanını silsem mi, nerede tutsam?" diye düşünmemek için `transient` anahtar sözcüğü vardır.

Bir alan tanımlanırken `transient` kullanılırsa, nesne serileştirildiğinde o alan set edilmiş olsa bile diske yazılmaz; okunduğunda hiç değeri yokmuş gibi (`null` ya da sıfır gibi) döner. Hoca bunun özellikle güvenlik tarafında önemli olduğunu anlattı: dosyaya yazılan her şey, dosyayı ele geçiren biri tarafından alınıp götürülebilir. Veriyi çeşitli şifreleme teknikleriyle şifreleyerek de yazabilirsiniz, ama bazı verileri hiç yazmamak isteyebilirsiniz.

> **Ek bilgi (derste anlatılmadı):** Seri çözme (deserialization) sırasında `Serializable` sınıfın kurucusu ve alan ilklendiricileri çalışmaz; `transient` alanlar türlerinin varsayılan değerini alır: nesne başvuruları için `null`, sayısal türler için `0`, `boolean` için `false`. Ajanın denemesinde `transient int yas = 5;` olarak tanımlanan bir alan dosyadan okunduktan sonra `0` oldu.

## 9. Annotation'lar

Slaytta "About the lines beginning with @: These are special commands called annotations" maddesi vardır (ekrandan, 00:40:00). Annotation'lar `@` işaretiyle yazılır ve Java'nın belli bir sürümünden sonra çok sık kullanılır hale gelmiştir.

Annotation'lar meta seviyede bilgi içerir: bir sınıfa, bir alana, bir metoda ya da hepsine annotation tanımlanabilir. Temelde derleyiciye, IDE'ye ya da başka programlara bilgi aktarmak için kullanılan bir mekanizmadır. Örneğin IDE bir uyarının (warning) altını sarıyla çizer; uyarının farkında olduğunuzu ve artık gösterilmemesini istediğinizi bir annotation ile belirtebilirsiniz. Derste gösterilen kodda bunun örneği vardır (ekrandan, 01:20:00):

```java
@SuppressWarnings("all")
```

Hoca uyarıların da dikkate alınması gerektiğini vurguladı: uyarı bir hata (error) değildir ama örneğin "bu yapı sonraki sürümlerde kullanılmayacak, yerine yenisini kullan" diyor olabilir. Hata olduğunda ise mutlaka ilgilenmek gerekir.

Gelecek yıl veritabanı derslerinde Hibernate gibi araçlarla nesneleri veritabanı tablolarıyla eşleştirirken otuz-kırk farklı annotation görüleceği, bu dersin ilerleyen haftalarında da annotation'lı kod yazılacağı belirtildi.

## 10. Kod Örneği: Kişileri Dosyaya Yazmak ve Okumak

Örnek Eclipse'te gösterildi. Projede `Contact.java`, `CreateContacts.java` ve `ShowContacts.java` dosyaları vardır (ekrandan, 00:55:00).

### 10.1 Contact sınıfı

`Contact`, kişilerin bilgilerini tutan bir sınıftır ve dosyaya yazılabilmesi için `java.io.Serializable` arayüzünü gerçekler (ekrandan, 01:00:00):

```java
package nyp12a;

public class Contact implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String phone;
    private transient String eMail;

    public Contact( String name ) {
        this.name = name;
    }

    public String getName( ) {
        return name;
    }

    public String getPhone( ) {
        return phone;
    }

    public void setPhone( String telefon ) {
        // ... (karenin dışında kalıyor)
    }
    // ...
}
```

Karede görünen satırlar yukarıdakilerdir; `transient` sözcüğü dersin sonunda, e-posta alanına hoca tarafından eklenmiştir (başlangıçta alan `private String eMail;` idi). Sınıfın yalnız adı alan bir kurucusu, alanlar için getter ve setter metotları ve kişiyi belli bir biçimde yazdıran bir `toString()` metodu vardır. <!-- BELİRSİZ: setter gövdeleri ve toString() kodu karelerde görünmüyor; çıktıdan toString biçiminin "ad - telefon - e-posta" olduğu anlaşılıyor (ekrandan, 01:00:00). -->

`serialVersionUID` satırı sürüm uyumluluğu içindir: `Serializable` gerçeklenince derleyici bu alanın yazılması gerektiği konusunda uyarabilir. Buraya farklı sürüm değerleri yazılabilir.

### 10.2 CreateContacts: dosyaya yazma

`CreateContacts` sınıfında `main` metodu vardır (ekrandan, 00:45:00 ve 00:50:00):

```java
package nyp12a;

import java.util.*;
import java.io.*;

public class CreateContacts {
    public static void main(String[] args) {
        Scanner input = new Scanner( System.in );
        System.out.println("This program saves information of your contacts to a file on your drive.");
        System.out.print("How many contacts will you enter? ");
        Integer contactCount = input.nextInt( );
        Contact[] contacts = new Contact[contactCount];
        input.nextLine( );

        for( int i = 0; i < contactCount; i++ ) {
            System.out.print("What is the name of the contact #"+(i+1)+"? ");
            contacts[i] = new Contact( input.nextLine() );
            System.out.print("What is the phone number of this contact? ");
            contacts[i].setPhone( input.nextLine() );
            System.out.print("What is the e-mail address of this contact? ");
            contacts[i].setEMail( input.nextLine() );
        }

        try {
            String fileName = "contacts.dat";
            FileOutputStream fos = new FileOutputStream(fileName);
            ObjectOutputStream yazici = new ObjectOutputStream(fos);
            yazici.writeObject( contactCount );
            for( Contact aContact : contacts )
                yazici.writeObject( aContact );
            yazici.close();
            System.out.println("The information you have entered has been successfully saved in file " + fileName);
        } catch( IOException e ) {
            System.out.println("An exception has occured during writing to file.");
            e.printStackTrace();
        }
        input.close();
    }
}
```

Programın akışı:

1. `Scanner` sınıfından `input` adında bir nesne oluşturulur; komut satırından (klavyeden) bilgi almaya yarar.
2. Programın ne işe yaradığı yazılır ve kaç kişi girileceği sorulur. `nextInt()` ile okunan değer `contactCount` değişkenine atanır.
3. `Contact` türünde, kullanıcının girdiği sayı kadar elemanlı bir dizi oluşturulur.
4. `input.nextLine()` satırı için hoca, büyük olasılıkla Enter karakterlerini yakalamak için konduğunu söyledi.
5. Standart bir `for` döngüsüyle her kişi için ad sorulur, kurucu yalnız adla çağrılarak nesne oluşturulur ve dizinin ilgili gözüne yerleştirilir; ardından telefon ve e-posta okunup setter'larla atanır.
6. Döngüden çıkıldığında dizinin bütün elemanları dolmuş olur ve dosyaya yazma başlar.

> **Ek bilgi (derste anlatılmadı):** `nextInt()` yalnız sayıyı okur, satır sonu karakterini tamponda bırakır. Hemen ardından gelen ilk `nextLine()` bu boş satırı okuyacağı için, ad sorusunun boş geçilmemesi amacıyla araya bir `input.nextLine()` konur.

Yazma kısmı `try` bloğu içindedir, çünkü dosya işlemlerinde hata olasılığı yüksektir. Önce dosya adı belirlenir. Hoca dosya uzantısıyla ilgili bir not düştü: bir dosyanın uzantısının `.docx` olması onu Word dosyası yapmaz, onu Word dosyası yapan içindeki meta verisidir; bir PNG dosyasının uzantısını değiştirmek de onu başka türe çevirmez. Uzantı serbestçe seçilebilir; serileştirilmiş veri barındıran dosyalar genellikle `.dat` diye adlandırılır.

Ardından `FileOutputStream` oluşturulur ve bu nesne `ObjectOutputStream`'in kurucusuna verilir. Slayttaki kodda bu iki adım `new ObjectOutputStream(new FileOutputStream(fileName))` biçiminde tek satırdaydı (ekrandan, 00:45:00); hoca daha anlaşılır olması için kodu iki satıra ayırdı (ekrandan, 00:50:00). Sonuçta `yazici` adında, `ObjectOutputStream` türünde bir nesne elde edilir ve bu sınıfın özelleşmiş metotları kullanılır.

Yazma sırası önemlidir. Önce kişi sayısı (`contactCount`) `writeObject` ile yazılır, sonra `for-each` döngüsüyle her `Contact` nesnesi yazılır, en sonda `yazici` kapatılır ve başarı mesajı verilir. Veriyi istediğimiz biçimde yazabiliriz; ama okumayı da biz yapacağımız için hangi biçimde ve sırada yazdıysak o biçimde ve sırada okumamız gerekir.

> **Hocanın vurgusu:** Dosyaya hangi formatta ve sırayla yazdıysanız, okurken de o formatta ve sırayla okumalısınız.

Dosya adı tam yol olmadan verildiğinde dosya, projenin çalıştığı klasörde oluşturulur. Diskte başka bir yere yazmak için tam yol vermek gerekir. Her klasöre yazma yetkiniz olmayabilir, yönetici (supervisor) yetkisi gerekebilir. Ayrıca dosyayı açıp bir yerde kapattıktan sonra yeniden yazmaya çalışmak gibi farklı nedenlerle de hata çıkabilir.

### 10.3 Hata yönetimi: kullanıcı ve programcı için mesaj

Bu hatalardan biri oluşursa `catch` bloğu devreye girer. Ekrana "An exception has occured during writing to file." mesajı yazılır; bu mesaj kullanıcı için anlamlıdır. `e.printStackTrace()` ise programcı içindir: hatanın hangi sınıfın hangi satırında oluştuğunu, o satırın hangi nesnenin hangi metodunu çağırdığını adım adım izlenebilir biçimde gösterir.

Hoca burada "programcı bakışıyla değil, mühendis bakışıyla" bir öneride bulundu: hata çıktığında yalnızca ekrana "hatayla karşılaştım" yazmak yeterli değildir. Hata bildirilmeli, ama program akışı yeniden başa döndürülmeli; kullanıcıya "farklı bir dosya adıyla devam etmek ister misiniz?" ya da "bu klasöre kaydedemiyorum, şuraya kaydedeyim mi?" gibi akışı yönlendiren seçenekler sunulmalıdır.

`try` dışında, en sonda `Scanner` nesnesi `close()` ile kapatılır; bundan sonra artık okuma yapılamaz. Dosya açma ve oluşturma işlemleri ayrı bir blokta yapılıyorsa, kapatma işlemi `finally` bloğuna konabilir. Bir satırda hata alınırsa `catch`'e düşülür ve `try` içindeki sonraki satırlar çalışmaz; her durumda çalışması istenen kod `finally` bloğuna yerleştirilir.

### 10.4 Çalıştırma

Hoca ilk satırdaki `System.out.println`'i `System.err.println` yapıp konsolda kırmızı görünmesini sağladı (ekrandan, 00:55:00). Program çalıştırıldı: bir kişi girildi, ad ve telefon yazıldı ve bilgilerin `contacts.dat` dosyasına kaydedildiği mesajı alındı. Proje klasörü yenilendiğinde dosya aynı klasörde görüldü. Dosya açıldığında, serileştirilmiş olduğu için bazı kısımlar okunabiliyor, bazı kısımlar insan için anlam taşımıyordu.

### 10.5 ShowContacts: dosyadan okuma

Okuma tarafında önce hangi dosyadan okunacağı belirtilir. Bu kez `FileInputStream` ve `ObjectInputStream` zincirleme kullanılarak bir okuyucu (reader) nesnesi oluşturulur. `readObject()` ile okunan ilk değer `Integer`'a cast edilir: bu, dosyaya ilk sırada yazılan kişi sayısıdır ve `for` döngüsü bu sayıya göre döner. Ardından her nesne okunur ve `Contact`'a cast edilir. Hoca bunu "bir `Contact` nesnesi boyutunda veriyi oradan alıyoruz" diye açıkladı. Oluşan nesne ekrana yazdırılır; nesneyi doğrudan yazdırmak `toString()` metodunu çağırır. En sonda okuyucu kapatılır. `catch` bloğunda `IOException` yakalanır; okunan nesnenin sınıfı bulunamazsa `ClassNotFoundException` da gelebilir. <!-- BELİRSİZ: ShowContacts kodunun karesi yok; okuma kodu yalnız altyazıdan anlatıldı. -->

Önce dosya adı bilerek yanlış (`contacts2.dat` gibi) yazılıp çalıştırıldı ve `FileNotFoundException` alındı. Doğru adla çalıştırıldığında dosyaya kaydedilen bilgiler ekranda görüldü.

Hoca, `CreateContacts` her çalıştığında dosyanın yeniden oluşturulduğunu, bu yüzden eski verilerin silinip yerine yenilerinin yazıldığını belirtti. Dosya varsa onun üzerine ekleme yapan bir yapıyı öğrencilerin kendilerinin kurabileceğini söyledi.

### 10.6 transient denemesi

Son olarak hoca `Contact` sınıfında e-posta alanını ayrı bir satıra alıp `private transient String eMail;` yaptı (ekrandan, 01:00:00). `CreateContacts` yeniden çalıştırılıp aynı bilgiler girildi (telefon farklı yazıldığı için dosyanın değiştiği de görüldü). `ShowContacts` çalıştırıldığında çıktı "ad - telefon - null" biçimindeydi: ad ve telefon geldi, e-posta `null` geldi. E-posta nesnenin içinde vardı, ama serileştirilip dosyaya kaydedilmesi istenmediği için diske hiç yazılmadı. Hoca `int` bir alan için muhtemelen `0` döneceğini söyledi; bu doğrudur (bkz. Bölüm 8.2'deki ek bilgi).

## 11. Inner Class'lar

Aradan sonra inner class konusuna geçildi (slayt başlığı "INNER CLASSES", ekrandan, 01:15:00). Hoca bu konunun, ilerleyen haftalarda anlatılacak thread'ler ve GUI'lerden önce anlatılması gerektiğini, çünkü orada çok sık kullanıldığını söyledi. Ayrıca evde dosya ve klasör oluşturan, dosyalara ekleme yapan, kaldığı yerden yazmaya devam eden örnekler yapmanın dosya işlemlerinde beceri kazandıracağını belirtti.

### 11.1 Tanım ve özellikler

Inner class, bir sınıfın içinde başka bir sınıf tanımlanmasıdır. Dıştaki ana sınıfa outer class, onun içinde yazılan sınıfa inner class denir. Derste sayılan özellikler:

- Inner class, outer class'ın `private` olanlar dahil bütün alanlarına erişebilir.
- Dışarıdan, örneğin başka paketlerdeki sınıflardan bakıldığında, bu sınıfın içinde başka bir sınıf bulunduğu bilgisi doğrudan görünmez; inner class'ın adı gizli kalır.
- Özellikle çok iş parçacıklı (multi-threaded) programlarda ve GUI'lerde, sınıfa ayrıca ad vermekle uğraşmadan iş yapılabilir.
- Inner class içinde statik metot tanımlanamaz (bkz. aşağıdaki ders sonrası not).

> **Ders sonrası not:** Hoca inner class içinde statik metot tanımlanamayacağını söyledi. Bu kural Java 15 ve öncesi için geçerlidir; büyük olasılıkla Java 16'dan (JEP 395) itibaren inner class'lar statik üyeler içerebilir. Ajanın Java 25 ile yaptığı denemede inner class içindeki statik alan sorunsuz derlendi. Derste görünen proje JavaSE-17 kütüphanesini kullanıyordu (ekrandan, 00:55:00).

### 11.2 Birinci örnek: Person ve private class Employee

`Person.java` dosyasındaki kod (ekrandan, 01:20:00):

```java
package nyp13a;
@SuppressWarnings("all")

public class Person {
    private String name;

    public Person( String name ) {
        this.name = name;
    }

    //begin inner class
    private class Employee {
        private int salary;

        public Employee( int salary ) {
            this.salary = salary;
        }

        public int getSalary() {
            return salary;
        }

        public void setSalary(int salary) {
            this.salary = salary;
        }

        public String toString( ) {
            return name + " " + salary;
        }
    }
    //end inner class

    public static void main( String[] args ) {
        // ... (karenin dışında kalıyor)
    }
}
```

`Person` sınıfının bir adı ve bir kurucusu vardır. İçinde `private` bir `Employee` sınıfı tanımlanır: kendi maaş alanı, kurucusu, getter ve setter'ı ve `toString()` metodu vardır; başlı başına bir sınıf gibi durur. `Employee` `private` tanımlandığı için başka paketlerden `Person` sınıfına erişilebilir, ama onun içindeki `Employee` sınıfına erişilemez.

`toString()` içindeki `name`, outer class `Person`'un alanıdır ve `private` olmasına rağmen inner class'tan doğrudan kullanılır. `salary` zaten inner class'ın kendi alanıdır. Hoca bu yapıyı kalıtıma benzetti: kalıtımda da üst sınıfın alan ve metotları alt sınıfta kullanılabiliyordu.

`main` metodunda üç elemanlı bir `Employee` dizisi oluşturulur. Ardından bir `Person` nesnesi oluşturulur ve bu nesne üzerinden, inner class'ın kurucusu maaş bilgisi verilerek çağrılıp bir `Employee` nesnesi elde edilir; bu nesne `staff[0]`'a konur. Aynı biçimde iki kişi daha oluşturulup `staff[1]` ve `staff[2]`'ye konur. `for-each` döngüsüyle dizi dolaşılıp `toString()` çalıştırıldığında her satırda önce kişinin adı, sonra maaşı yazılır. Hoca burada `new` anahtar sözcüğünün nasıl kullanıldığına dikkat çekti ve bu yazımın daha önce görülen Java kodlarında anlaşılmamış olabileceğini söyledi. <!-- BELİRSİZ: main metodunun gövdesi karede görünmüyor; dış sınıf nesnesi üzerinden iç sınıf nesnesi oluşturma yazımı ve verilen ad/maaş değerleri (birinde 10000 geçiyor) altyazıdan alındı. -->

> **Ek bilgi (derste anlatılmadı):** Statik olmayan bir inner class'ın nesnesi her zaman bir dış sınıf nesnesine bağlıdır ve `disNesne.new IcSinif(...)` yazımıyla oluşturulur; örneğin `Person p = new Person("Ali"); Employee e = p.new Employee(10000);`. Ajan bu biçimdeki bir `main`'i `java` ile çalıştırdı; çıktı her satırda "ad maaş" oldu (örneğin `Ali 10000`).

### 11.3 İkinci örnek: main başka bir sınıfta

`main` metodunun outer ve inner class'ı içeren `Person` sınıfında olması zorunlu değildir. İkinci örnekte `Person` ve `Employee` aynı biçimde kurgulanmış, `main` ise ayrı bir sınıfa yazılmıştır. Burada da bir `Person` oluşturulup onun üzerinden inner class'ın kurucusu kullanılarak `Employee` nesneleri üretilir ve aynı sonuç elde edilir.

Hoca bunun kalıtım ilişkisi kurarak da yapılabileceğini, ama ileride (özellikle GUI'lerde) alt sınıfın adıyla uğraşmak istemediğimiz yapılarda bu yöntemin çok kullanılacağını belirtti. <!-- BELİRSİZ: İkinci örneğin karesi yok. Inner class private kaldığı hâlde başka bir sınıftan erişimin nasıl sağlandığı (sınıfın erişim belirleyicisi değiştirilmiş olabilir) altyazıdan anlaşılamıyor. -->

### 11.4 Üçüncü örnek: inner class türünden alan ve enlist metodu

Üçüncü örnekte `Person` sınıfı, kendi inner class'ı olan `Employee` türünden bir alan tutar. Sınıfın bir kurucusu ve `enlist` adlı bir metodu vardır: bu metot maaşı parametre olarak alır, `Employee`'nin kurucusunu çağırır ve oluşan nesneyi alana atar. `toString()` kişinin adını yazar; `enlist` çağrılmış ve `Employee` alanı set edilmişse maaşı da yazar. `Employee` sınıfında bir değişiklik yoktur.

Hoca buradaki ilginç noktayı şöyle açıkladı: `Employee` tamamen ayrı bir sınıf olsaydı da `Person` içinde alan olarak kullanılabilir ve iki sınıf arasında bir ilişki kurulabilirdi. Burada ise inner class'tan bir nesne üretilip onu kurucusuyla ilklendiren bir metot yazılarak aynı iş yapılmıştır.

`main` metodu yine ayrı bir sınıftadır. Üç elemanlı bir `Person` dizisi oluşturulur, elemanlar `Person` kurucusuyla ilklendirilir ve her birinin maaşı `enlist` metoduyla set edilir. Maaş aslında `Person`'a değil `Employee`'ye ait bir değerdir; işler `Employee` üzerinden yürür ama `main` tarafında `Employee` hiç görünmez. Böylece iç yapı gizlenmiş olur. Çalıştırıldığında yine aynı sonuçlar elde edildi. <!-- BELİRSİZ: Üçüncü örneğin karesi yok; metot adı altyazıda "enlist / end list / Endless" diye geçiyor, büyük olasılıkla `enlist`'tir. -->

Hoca, inner class'ların ilerleyen haftalarda thread'ler ve grafik kullanıcı arayüzleri anlatılırken bolca kullanılacağını hatırlattı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Aşağıdaki `printExpiredItems()` metodunda `Item` bir arayüzdür; `Food` ve `Electronics` bu arayüzü gerçekler ve yalnız `Food` sınıfında `isExpired()` metodu vardır. Metotta `instanceof` kontrolü ve `(Food)` cast'i neden gereklidir? `(Food)` yerine `(Electronics)` yazılsaydı ne olurdu?

```java
for( Item item : items ) {
    if( item instanceof Food )
        if( ((Food)item).isExpired() ) {
            hasExpiredItem = true;
            System.out.println(item);
        }
}
```

> **Çözüm:** `items` listesi `Item` türündedir; `Item` üzerinden yalnız arayüzdeki metotlar çağrılabilir, `isExpired()` ise yalnız `Food`'da tanımlıdır. Bu yüzden nesne `Food`'a cast edilmelidir (üst türden/arayüzden alt sınıfa elle cast). Cast'ten önce `instanceof` ile nesnenin gerçekten `Food` olup olmadığı sınanır; elektronik ürünler atlanır. `(Electronics)` cast'i yapılıp `isExpired()` çağrılsaydı, `Electronics`'te böyle bir metot olmadığı için derleyici hata verirdi (derste verildi).

**Soru 2** (ekrandan, 01:00:00): `Contact` sınıfında `eMail` alanı `private transient String eMail;` olarak tanımlanmıştır. Bir `Contact` nesnesi ad, telefon ve e-posta set edildikten sonra `ObjectOutputStream` ile dosyaya yazılıp `ObjectInputStream` ile geri okunursa, `toString()` çıktısında e-posta yerine ne görünür? Alan `int` olsaydı ne olurdu?

> **Çözüm:** `transient` alan serileştirmede diske yazılmaz. Okunan nesnede `eMail` alanı varsayılan değeri alır; `String` için bu `null`'dır, çıktı "ad - telefon - null" biçimindedir (derste çalıştırılarak gösterildi). Alan `int` olsaydı `0` gelirdi; hoca bunu "muhtemelen 0" diye söyledi, ajan `java` ile denedi ve `0` elde etti.

## Dersin Toparlaması

Bu derste önce nesneler arası tür dönüştürme ele alındı: alt sınıf nesnesinin üst sınıf yerine kullanılması bilgi kaybı olmayan, tür güvenli bir işlemdir; ters yönde ise `instanceof` ile sınanarak elle cast yapılır. Market rafı örneği bu fikri bir arayüz ve iki gerçekleyen sınıf üzerinde gösterdi; tarih sınıflarına ve epoch kavramına da kısaca değinildi.

Ardından dosyalarla çalışma işlendi: ilgili istisnalar, file management ile G/Ç işlemlerinin ayrımı, `java.io.File` sınıfının metotları, akış kavramı, ikili ve metin biçim, sıralı ve rastgele erişim. Serileştirme ve `transient` anahtar sözcüğü, kişi bilgilerini `contacts.dat` dosyasına yazıp okuyan bir Eclipse örneğiyle uygulandı; annotation kavramı tanıtıldı. Son olarak inner class'lar üç örnekle anlatıldı. Hoca, inner class'ların sonraki haftalarda işlenecek thread'ler ve grafik kullanıcı arayüzlerinde sık kullanılacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
