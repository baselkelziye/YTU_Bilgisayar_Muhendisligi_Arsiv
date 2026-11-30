# Ders 7 Genişletilmiş Notu: Soyut Sınıflar ve Arayüzler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Soyut Sınıflar
- 2. Soyut Metotlar
- 3. Yazıcı Sürücüsü Örneği
- 4. Çoklu Kalıtım ve Elmas Problemi
- 5. Soyut Sınıf Tasarımı: Anaokulu Eşyaları
- 6. Anaokulu Örneğinin Kodlanması
- 7. Arayüzler
- 8. Arayüz Kuralları
- 9. Arayüz Tasarımı: Taşıt Vergisi Problemi
- 10. Arayüzlü Çözümün Kodu
- 11. Taşıt Kayıt Sistemi
- 12. Arayüz Referanslarıyla Deneyler
- 13. Arayüzler Arası Kalıtım
- Örnek Sorular

## 1. Soyut Sınıflar

Ders, kalıtım konusunun devamı olarak soyut sınıflarla başladı. Kalıtım bir genelleme-özelleştirme ilişkisidir: çocuk sınıf ebeveyninin daha özel bir sürümüdür, ebeveyn de çocuğunun daha genel bir sürümüdür. Genelleşmiş bir sınıf "soyut" olarak da düşünülebilir.

Şimdiye kadar yazılan sıradan sınıflara, adlarıyla anılmaları gerekirse, **somut sınıf (concrete class)** denir. Slayttaki tanıma göre soyut sınıf, temel sınıf olarak kullanılan ve sıradan alt sınıfları için bir şablon (template) temsil eden sınıftır; `abstract` anahtar kelimesiyle işaretlenir (ekrandan, 00:15:00). Slayttaki kurallar:

- Soyut sınıftan nesne oluşturmak yasaktır.
- Soyut sınıfın somut alt sınıflarından nesne oluşturulabilir.
- Soyut sınıfların, somut sınıflar gibi üye alanları olabilir.
- Soyut sınıfların hem somut hem soyut üye metotları olabilir. Soyut metodun yalnız `abstract` anahtar kelimesiyle birlikte tanımı vardır, gövdesi yoktur.
- Devralınan soyut metotların gövdeleri somut alt sınıflarda tanımlanmalıdır; aksi hâlde o alt sınıflar da soyut tanımlanmalıdır.

Neden böyle bir şeye ihtiyaç var? Hoca "soyut" kelimesinin nesne yönelimden bağımsız, gündelik anlamından yola çıktı. Sevgi, ruh, nefret, zekâ gibi soyut kavramların etkilerini görür ve yaşarız, ama "işte bu sevgi" diye gösteremeyiz; yalnız sonuçlarından söz edebiliriz. Sevgiyi gösteremezsiniz ama âşık olduğu için belli bir biçimde davranan bir insanı gösterebilirsiniz. Aynı şekilde soyut bir sınıftan nesne yaratılamaz, ama o sınıfın somut alt sınıfları oluşturulup onların nesneleri yaratılabilir.

Soyut sınıfın normal üye alanları ve normal üye metotları, hatta kurucuları olabilir. Kurucular doğrudan çağrılamaz; ama alt sınıfların kurucularından `super` anahtar kelimesiyle çağrılabildikleri için anlamlıdırlar.

Kalıtım hiyerarşisinde köke doğru yukarı çıkıldıkça sınıflar genelleşir. Bir noktada o kadar genel hâle gelirler ki nesnelerinin oluşturulmasına gerek kalmaz. Soyut sınıf, bu yüzden alt sınıflar için bir şablon olarak da düşünülebilir.

UML sınıf diyagramında soyut sınıf, stereotip karakterleri arasına `abstract` kelimesi yazılarak gösterilir: `«abstract»`.

## 2. Soyut Metotlar

İstenirse soyut bir sınıfın üye metotları da soyut tanımlanabilir. Soyut metot, yapılacak bir iş olduğunu ama bu işin ayrıntılarının henüz belirlenmediğini gösterir. Ayrıntıları çocuk sınıflar sağlayacaktır.

Hoca bunu bir babanın çocuğuna ödev yapmasını söylemesine benzetti. Baba "ödevini yap" der, ama nasıl yapılacağını tek tek söylemez. Çocuk, ödev bir test ise önce bildiği sorulardan başlayıp iyi bilmediklerine daha çok zaman ayırabilir; ya da soruları numara sırasıyla çözebilir; biraz tembelse yazı tura bile atabilir (tabii yapmamalı). Baba yalnız yapılacak bir ödev olduğunu söyler, çocuk onu elinden gelen en iyi biçimde yapar. Soyut metodun sahibi de işin nasıl yapılacağını bilmez, ama yapılması gerektiğini bilir.

Kurallar:

- Bir sınıfta soyut metot varsa o sınıf da soyut olmalıdır.
- Tersi gerekli değildir: soyut işaretlenen bir sınıfın hiç soyut metodu olmayabilir, ama eklenebilir.

UML'de soyut metot, `final` metotlarda olduğu gibi, metot imzasının sonuna süslü parantez içinde `{abstract}` yazılarak gösterilir.

## 3. Yazıcı Sürücüsü Örneği

Slayttaki örnekte (ekrandan, 00:25:00) şu sınıf diyagramı vardır:

```text
            «abstract»
            PrintDriver
   ------------------------------
   + initSpooler( )
   + print( Document ) : {abstract}
                 ^ (kalıtım)
        +--------+--------+
        |                 |
   PCL6Driver          PSDriver
   + print( Document ) + print( Document )
```

Senaryo: bir yazıcı şirketiyiz ve yazıcılarımızın aygıt sürücülerini de yazmamız gerekiyor. Piyasada yazıcı diline göre iki tür yazıcı vardır. Birincisi PS, yani Adobe'nin standardı olan PostScript; ikincisi PCL. İki standart da aynı soruyu yanıtlar: herhangi bir türdeki belge nasıl birlere ve sıfırlara dönüştürülüp yazıcının olanakları kullanılarak basılır? İkisinin de farklı sürümleri vardır (örneğin PCL6).

Bundan bağımsız olarak her işletim sisteminde bir yazdırma kuyruğu (print spooler) süreci vardır. Bir belge yazdırılmak istendiğinde önce bu sürece gönderilir; süreç ilgili yazıcıyla bağlantı kurup belgeyi ya bir PCL oturumunda ya da bir PS oturumunda bastırır. Spooler'ı başlatmak her iki dil için de aynı iştir. Bu kodu PCL ve PS sınıflarına kopyalayıp yapıştırmak iyi bir çözüm değildir, çünkü kodda bir şey değiştirmek gerektiğinde bu metodu içeren her sınıfta düzeltme yapmak gerekir. Bu yüzden bir `PrintDriver` üst sınıfı oluşturulur ve bu metot orada kodlanır.

Ayrıca bir bilgisayara farklı türlerde birden fazla yazıcı bağlanabilir. Kardeş sınıfların ortak metotları üst sınıfta bir kez kodlanabildiği için temel sınıf oluşturmak ilk bakışta iyi bir fikirdir. İşletim sistemi de bu üst sınıf türünden bir liste tutabilir; böylece çok biçimlilik sayesinde her yazıcı için doğru `initSpooler` ve doğru `print` sürümü çalışır.

Sorun şudur: temel sınıfta belgenin nasıl basılacağı kodlanamaz. Akla `print` metodunda sürücü türüne göre bir `switch-case` yazmak gelebilir: her sürücüde bir tamsayı kodu olur (1: PCL6, 2: PS gibi), "case 1 ise şunu yap, case 2 ise bunu yap" denir.

> **Hocanın vurgusu:** Kendinizi böyle bir kod yazarken bulursanız, bunun yerine alt sınıfları ve çok biçimliliği kullanmanız gerektiğini fark edin.

Belgenin basılacağı bilinir ama nasıl basılacağı bilinmez; bu yüzden belge parametresi alan `print` metodu soyut tanımlanır ve gövdelerini doldurmak çocuk sınıflara kalır. Yeni bir standart çıkarsa temel sınıftaki kodu büyütmek yerine bu kardeşliğe üçüncü, dördüncü bir alt sınıf eklenir; bu da büyük esneklik sağlar. Slayttaki ifadeyle: üst sınıfta spooler'ın nasıl başlatılacağı bilinir ama basma sürecinin ayrıntıları bilinmez, bu yüzden `PrintDriver` nesneleri işe yaramaz; yine de `PrintDriver` sınıfı alt sınıfları yazanları spooler başlatma metodunu kodlama yükünden kurtarır.

Kodlama biçimi şöyledir:

```java
public abstract class PrintDriver {
    public void initSpooler() { /* ortak kod */ }
    public abstract void print( Document aDocument );
}
```

Sınıf için `class` anahtar kelimesinden önce `abstract` yazılır. Soyut metotta görünürlük belirtecinden sonra, dönüş türünden önce `abstract` yazılır, imzanın geri kalanı yazılır ve doğrudan noktalı virgül konur; süslü parantez açılıp kapanmaz. `PCL6Driver` sınıfı `PrintDriver`'ı her zamanki gibi genişletir, ama devraldığı soyut metodun gövdesini gerçeklemek zorundadır; yoksa derleme hatası alınır. Ya bu sınıf da soyut işaretlenir (bu problem için iyi bir seçim değildir) ya da metodun gövdesi yazılır.

## 4. Çoklu Kalıtım ve Elmas Problemi

Soyut sınıf örneğinden önce hoca çoklu kalıtımdan söz etti. Bir çocuk sınıfın birden fazla üst sınıfı olabiliyorsa buna **çoklu kalıtım (multiple inheritance)** denir (ekrandan, 00:30:00).

Neden gerekebilir? Bir üniversite yönetim yazılımında `Student` ve `Employee` sınıflarının kodlandığını düşünelim. Müşteri gelir ve "asistan öğrencilerimiz de var" der: kendilerine görev verilen ve karşılığında saat ücreti ödenen öğrenciler. Farklı birimlerde çalışabilirler; örneğin kütüphanede kitapları yerleştirmek ya da spor salonunda resepsiyonda durmak veya ortalığı toplamak gibi. Öğrenci ve çalışan sınıfları zaten yazılmış olduğundan `AssistantStudent` sınıfını ikisinden birden türetmek ilk bakışta iyi bir fikirdir.

Ama bu karmaşıklık getirir. Sınıf diyagramının tamamına bakıldığında bir `Person` sınıfı da vardır; her öğrenci ve her çalışan bir kişi olduğu için `Student` ve `Employee` ondan türetilmiştir ve ortak üyeler (örneğin `toString`) `Person`'dadır. Öğrenci kendini tanıtırken ek bilgi vereceği için `toString`'i `Student` sınıfında, aynı şekilde `Employee` sınıfında da yeniden tanımlamak gerekir. Şimdi `AssistantStudent` `toString`'i yeniden tanımlamazsa, bu metot hangi üst sınıftan alınacaktır? Bu bir belirsizliktir; slaytta **elmas kalıtım problemi (Diamond Inheritance Problem)** olarak geçer.

```text
          Person
         ^      ^
    Student    Employee
         ^      ^
      AssistantStudent
```

Bazı diller böyle durumlar için açık kurallar koyabilir. Java'da `public class AssistantStudent extends Student, Employee` yazılabildiğini varsayalım:

- Kural 1: ilk yazılan üst sınıftan (burada `Student`) devral.
- Kural 2: son yazılan üst sınıftan (burada `Employee`) devral.
- Kural 3: böyle metotlar her zaman yeniden tanımlanmalıdır. Bu kural C++ dilinde kullanılır; slayttaki ifade de "bu durumda yeni sınıfta `toString`'i mutlaka yeniden tanımlamalıyız" şeklindedir.

Hoca durumu Türkçedeki "attığın taş ürküttüğün kurbağaya değmez" sözüyle özetledi: çoklu kalıtımın karmaşıklığı ve yan etkileri faydalarından ağır basar. Faydası olabilir, ama getirdiği karmaşıklıkla karşılaştırıldığında azdır. Bu yüzden Java ve C# gibi modern diller çoklu kalıtıma izin vermez; bunun yerine **arayüz (interface)** mekanizması vardır.

## 5. Soyut Sınıf Tasarımı: Anaokulu Eşyaları

Örnekte bir anaokulundayız ve okula gelen çocukların kullandığı eşyaları yönetmek istiyoruz (ekrandan, 00:35:00). Her eşya her çocuğa uygun değildir. Eşyalar oyuncak ve giysi olsun.

- Oyuncaklarda "3 yaş ve üstü için uygundur" gibi ifadeler görülür. Oyuncakta küçük ve çıkabilen parçalar varsa küçük bir çocuk bunları yutabilir; bu çok tehlikeli olduğu için üretici "bu oyuncak yalnız 4 yaş ve üstü çocuklar içindir" gibi uyarılar yazar. Oyuncakların alt yaş sınırı vardır ve genellikle yıl cinsindendir.
- Giysilerde tedarikçi genellikle bir yaş aralığı verir: bir ceket 10-11 yaş için olabilir; daha küçük bebeklerin giysileri 6-18 ay arası için olabilir. Giysilerin alt ve üst sınırı vardır ve genellikle ay cinsindendir.

Hangi eşyanın hangi çocuğa uygun olduğunu belirlemek ortak bir görevdir; ama nasıl yapıldığı eşyaya göre değişir. Benzer kısımlar da vardır: her oyuncak ve giysinin bir barkodu ve bir açıklaması olur. Bu yüzden bir `Item` üst sınıfı oluşturulur, ortak üye alanlar ve metotlar oraya konur. Her eşyanın bir çocuğa uygunluğu kontrol edileceği bilindiği için, `Child` parametresi alan ve `boolean` döndüren `isSuitable` metodu tanımlanır: eşya çocuğa uygunsa `true`, değilse `false` döner. Metodun gövdesi oyuncak ve giyside çok farklı olacağı için tamamı kodlanamaz; metot soyut işaretlenir.

Slayttaki diyagram (ekrandan, 00:35:00):

```text
«Abstract» Item
- barcode, description : String
+ Item( barcode, description : String )
+ getBarcode( ) : String
+ getDescription( ) : String
+ isSuitable( aChild: Child ) : boolean {abstract}

Toy  (Item'dan türer)            Clothing  (Item'dan türer)
- minAgeLimit : int              - minMonthLimit, maxMonthLimit : int

Child
- name : String {final}
- ageInMonths : int

KinderGarten
+ addChild( Child ) : boolean
+ findOldestChild( ) : Child
```

İlişkiler: `Item`'dan `Child`'a kesikli bir bağımlılık oku; `KinderGarten` ile `Child` arasında `1` – `*` çokluklu bir ilişki.

## 6. Anaokulu Örneğinin Kodlanması

Hoca sunum modundan çıkıp Eclipse'te kodlamaya geçti.

### 6.1 Child sınıfı

`Child` sıradan bir sınıf olduğu için daha önceki bir örnekten kopyalandı. Her çocuğun bir adı ve yaşı vardır; anaokulunda küçük çocuklar olabileceği için yaş yıl değil ay cinsindendir. Kurucu iki üyeyi de ilklendirir. Her üyenin getter'ı, yalnız yaşın setter'ı vardır; ad `final` tanımlandığı için setter'ı yoktur. Anaokulu ile parça-bütün ilişkisi bu derste kodlanmadı; hoca bu konuda daha önce örnek yapıldığını söyledi.

### 6.2 Item sınıfı

Hoca Eclipse'in sınıf oluşturma penceresindeki `abstract` seçeneğini işaretlemek yerine elle yazdı:

```java
public abstract class Item {
    private final String barcode;
    private String description;

    public Item( String barcode, String description ) {
        this.barcode = barcode;
        this.description = description;
    }
    public String getBarcode() { return barcode; }
    public String getDescription() { return description; }
    public abstract boolean isSuitable( Child aChild );
}
```

`final` üye henüz ilklendirilmediği için önce derleme hatası çıktı; `final` alanların kurucuda ilklendirilmesi gerekir. Kurucu Eclipse ile alanlardan üretildi ("Generate Constructor using Fields"). Üretilen `super();` çağrısı her sınıfın "kozmik üst sınıfı" `Object`'in kurucusunu çağırır ve burada tamamen gereksiz olduğu için silindi. Getter'lar da Eclipse ile üretildi ("Generate Getters and Setters", yalnız getter'lar seçildi). Soyut metot için `public boolean isSuitable( Child aChild )` imzasında `public` ile `boolean` arasına `abstract` yazıldı ve imza noktalı virgülle bitirildi.

### 6.3 Toy sınıfı

`public class Toy extends Item` yazılır yazılmaz iki derleme hatası beklenir (ekrandan, 00:45:00):

- Normal kalıtım kuralına göre alt sınıfın içinden üst sınıfın kurucusu çağrılmalıdır; bu eksiktir.
- Soyut `isSuitable` metodunun gövdesi yazılmalıdır.

Kod (ekrandan, 01:00:00):

```java
public class Toy extends Item {
    private int minAgeLimit;   // yıl cinsinden

    public Toy( String barcode, String description,
            int minAgeLimit ) {
        super(barcode, description);
        this.minAgeLimit = minAgeLimit;
    }

    public boolean isSuitable( Child aChild ) {
        if( aChild.getAgeInMonths() >= minAgeLimit*12 )
            return true;
        return false;
    }
}
```

`isSuitable` imzası yazılınca önceki hata kayboldu, ama bu kez metodun bir şey döndürmesi gerektiği için kırmızı işaret çıktı. Karşılaştırmada aynı birim kullanılmalıdır: `minAgeLimit` yıl, çocuğun yaşı ay cinsindendir; bu yüzden yaş sınırı 12 ile çarpılır.

Hoca alternatifi de tartıştı: yaş sınırını 12 ile çarpmak yerine aylık yaşı 12'ye bölmek de mümkündür. Ama bölme her zaman risklidir, bazı durumlarda kesirli sayı üretebilir; çarpma ise her zaman tam sayı verir. Bu yüzden çarpma daha güvenlidir.

> **Ders sonrası not:** Hoca karşılaştırmayı önce `minAgeLimit*12 >= aChild.getAgeInMonths()` yönünde yazdı. İlk çalıştırmada "Test 1 FAIL" çıktı (ekrandan, 01:00:00); hoca oyuncağın uygun olması için çocuğun yaşının sınırdan büyük olması gerektiğini söyleyip yönü düzeltti ve iki test de başarılı oldu. Yukarıdaki kod düzeltilmiş hâlidir.

### 6.4 Clothing sınıfı

Hoca bu sınıfı da "tembellik etmeyelim" diyerek elle yazdı (ekrandan, 00:50:00):

```java
public class Clothing extends Item {
    private int minMonthLimit, maxMonthLimit;

    public Clothing( String barcode, String description,
            int minMonthLimit, int maxMonthLimit ) {
        super(barcode, description);
        this.minMonthLimit = minMonthLimit;
        this.maxMonthLimit = maxMonthLimit;
    }

    public boolean isSuitable( Child aChild ) {
        if( aChild.getAgeInMonths() >= minMonthLimit &&
            aChild.getAgeInMonths() <= maxMonthLimit )
            return true;
        return false;
    }
}
```

<!-- BELİRSİZ: Clothing kurucusunun ve isSuitable gövdesinin son hâli karelerde görünmüyor; yukarıdaki biçim altyazıdaki anlatımdan (ay cinsinden alt ve üst sınır, sınırlar dahil) kuruldu. -->

Kardeş sınıflar aynı görevi yapar ama aynı yolla yapmaz: biri parametreye bir biçimde, öteki başka bir biçimde bakar. Hoca bunun bu sınıfları modellemenin ve kodlamanın doğru yolu olduğunu söyledi.

### 6.5 Test programı

Test kodu (ekrandan, 01:05:00; çocuğun adı genel bir adla değiştirildi):

```java
public static void main(String[] args) {
    Child child = new Child("Ali", 5);                          //5 months
    Toy lego = new Toy("123456", "Lego Star Wars", 4);          //4 years
    Clothing pinny = new Clothing("86978945", "mama önlüğü", 0, 24); //0-24 months
    if( lego.isSuitable(child) )
        System.out.println("Test 1 FAIL");
    else
        System.out.println("Test 1 successful");
    if( pinny.isSuitable(child) )
        System.out.println("Test 2 successful");
    else
        System.out.println("Test 2 FAIL");
    Item anItem = new Toy("123445", "Işın kılıcı", 10);
    System.out.println(anItem.getDescription());
    if( !anItem.isSuitable(child) )
        System.out.println("Test 3 sucessful");
    else
        System.out.println("Test 3 FAIL");
    anItem = new Clothing("869112233", "Krampon", ...);
    // Test 4: krampon 5 aylık çocuğa uygun olmamalı
}
```

Çocuk 5 aylıktır, oyuncak 4 yaş ve üstü içindir. Birim dönüşümü yapılmasaydı 4 < 5 olduğu için Lego bu çocuğa uygun sayılabilirdi; oysa 5 ay 4 yıldan büyük değildir. Bu yüzden `lego.isSuitable(...)` `false` döndürmelidir. Önlük ise uygun olmalıdır, çünkü 5, 0 ile 24 arasındadır.

Kramponlar 6 yaş ve üstü için olduğundan alt sınır $12 \times 6 = 72$ aydır; 5 aylık çocuğa uygun olmamalıdır. <!-- BELİRSİZ: Krampon nesnesinin üst ay sınırı altyazıdan anlaşılmıyor ve karelerde görünmüyor. -->

Son çıktı (ekrandan, 01:50:00):

```text
Test 1 successful
Test 2 successful
Işın kılıcı
Test 3 sucessful
Test 4 sucessful
```

Kodun ilk üç testi yerelde de çalıştırıldı ve aynı çıktıyı verdi.

### 6.6 Soyut türden referans

Hoca test kodundaki `Item anItem = ...` satırına dikkat çekti. `Item` soyut bir sınıftır ve doğrudan `Item` nesnesi oluşturulamaz; yine de `Item` türünden bir referans tanımlanabilir ve ona bir alt sınıf nesnesi atanabilir. Soyut sınıf türünden referans tanımlamakta yanlış bir şey yoktur; yasak olan nesne oluşturmaktır. Örneğin `new Item("...", "...")` yazınca Eclipse türün örneklenemeyeceğini söyleyen bir hata verir (hoca, mesajın nedenini de, yani türün soyut olduğunu, söylemesinin daha iyi olacağını ekledi). `Toy` somut bir sınıf olduğu için kurucusu çağrılabilir. Üst sınıf nesnesinin beklendiği her bağlamda alt sınıf nesnesi kullanılabilir; üst sınıf soyut olsa bile.

## 7. Arayüzler

Aradan sonra arayüzlere geçildi. Arayüz, aslında isimlendirilmiş bir metot topluluğudur. Üyesi olmayan bir soyut sınıf olarak düşünülebilir: hiç üye alanı olmayan ve bütün metotları soyut olan bir soyut sınıf varsa, elimizde bir arayüz vardır. Bir başka bakışla arayüz, farklı türdeki nesnelerin üstlenebileceği farklı bir rol, farklı bir sorumluluktur.

Slayttaki örnek (ekrandan, 01:25:00):

```java
public interface Customer {
    public void buy( Good aGood, int quantity );
}
public interface Supplier {
    public void sell( Good aGood, int quantity );
}
public interface Friend {
    public void keep( Secret aSecret );
}
public class Person implements Customer,
            Supplier, Friend {
    public void buy( Good aGood, int quantity ) {
        //related code
    }
    public void sell (Good aGood, int quantity ) {
        // related code
    }
    public void keep( Secret aSecret ) {
        // related code
    }
}
```

UML'de arayüzler stereotip karakterleri arasında `interface` kelimesiyle çizilir: `«interface» Customer` (`+ buy( Good, int )`), `«interface» Supplier` (`+ sell( Good, int )`), `«interface» Friend` (`+ keep( Secret )`). Her arayüzde bir metot vardır, ama bir arayüzde birden fazla metot tanımlanabilir. Bu metotlar soyut metot gibi düşünülmelidir; kaynak kodda soyut metot gibi tanımlanırlar, yalnız hiçbir yerde `abstract` anahtar kelimesi yoktur. Bir müşteri belli miktarda mal satın alabilir, bir tedarikçi mal satabilir, bir arkadaş sır saklayabilir.

Bir kişi bu rollerin hepsini oynayabilir: müşteri, tedarikçi, arkadaş ya da bunların bir birleşimi olabilir. Hoca diyagrama bir `Company` sınıfı çizdi: şirket yalnız müşteri ve tedarikçi rolünü oynayabilir; şirketler arkadaş olamaz.

Kullanılan terim **gerçeklemek (implement)** terimidir. Bir arayüz birçok sınıf tarafından gerçeklenebilir ve bir sınıf birden fazla arayüzü gerçekleyebilir. Çoklu kalıtım yoktur, ama birden fazla arayüz gerçeklenebilir.

Arayüz gerçekleme kalıtımdan daha hafif bir ilişkidir, çünkü arayüzlerdeki metotlar yalnız imzadır; arayüz gerçeklemede hiçbir kod devralınmaz. Bu yüzden çoklu kalıtımın belirsizliği ve yükü yoktur. Arayüzler, bazı varlıkların oynayabileceği farklı roller olarak düşünülebilir; bir aktörün oynadığı roller gibi.

UML'de sınıf ile arayüz arasındaki okun ucu kalıtımdaki gibi (içi boş üçgen), gövdesi bağımlılıktaki gibidir (kesikli çizgi). `Person` sınıfının kaynak kodunda `implements` anahtar kelimesi kullanılır ve sınıfın gerçeklediği bütün arayüzler virgülle ayrılarak listelenir. Sınıf `Customer`'ı gerçeklediğini beyan ederse `buy` metodunu kodlamak zorundadır; yoksa sınıf soyut işaretlenmelidir.

## 8. Arayüz Kuralları

Slayttaki kullanım amaçları (ekrandan, 01:30:00):

- Varlıkların sorumluluklarını gruplamak için.
- Nesnelere birden fazla görünüm vermek için. Bir nesne belli bir arayüz türünden verildiğinde bu referans üzerinden yalnız o arayüzün metotları kullanılabilir; bu ek bir tutarlılık denetimi katmanı sağlar.
- Kalıtım yerine. Kalıtım, yalnız kesinlikle gerektiğinde kullanılması gereken "ağır" bir ilişkidir.
- Çoklu kalıtım yerine.

> **Hocanın vurgusu:** Bu, kalıtım kullanmamamız gerektiği anlamına gelmez. Kalıtım, IS-A ilişkisi açıkça düşünülebildiğinde ve kalıtımın ve çok biçimliliğin faydaları ortaya çıktığında kesinlikle kullanılmalıdır. Çoklu kalıtımın işe yarayacağı durumlarda ise birden fazla arayüz gerçeklenir.

Slayttaki kurallar:

- Bir sınıf, gerçeklediği arayüzlerin bütün metotlarının gövdesini yazmalıdır.
- Arayüzlerde normal üye alanlar tanımlanamaz; arayüzlerin yalnız `public final static` üye alanları olabilir.
- Arayüzlerde yalnız `public` metotlar tanımlanabilir; `private` metot tanımlanamaz.
- Arayüzlerin kurucusu olamaz (soyut sınıfa benzer bir mantıkla).
- Bir sınıf birden fazla arayüzü gerçekleyebilir.
- Arayüz adlarını büyük `I` ile başlatmak önerilir: `ICustomer`, `ISupplier`, `IFriend`. Zorunlu değildir, gelenekseldir; hoca kendi örneklerinde bu öneki kullanmadığını söyledi.

> **Ek bilgi (derste anlatılmadı):** Büyük olasılıkla bilmeniz yararlı olur: Java 8 ve sonrasında arayüzlere `default` ve `static` gövdeli metotlar, Java 9 ve sonrasında da `private` yardımcı metotlar eklenebilir. Dersteki kurallar arayüzün klasik (soyut metot ve sabitlerden oluşan) kullanımını anlatır.

Kalıtım ve arayüz gerçekleme birbirini dışlamaz, birlikte kullanılabilir. Bir temel sınıftan türetilen alt sınıf bir ya da daha fazla arayüzü de gerçekleyebilir:

```java
public class ASubClass extends ABaseClass implements AInterface, BInterface, CInterface { ... }
```

Önce `extends` anahtar kelimesi ve üst sınıf, sonra `implements` anahtar kelimesi ve arayüzler yazılmalıdır.

## 9. Arayüz Tasarımı: Taşıt Vergisi Problemi

Örnek bir taşıt kayıt sistemidir; farklı türdeki taşıtların vergileri hesaplanacaktır. Hoca kuralların uydurma olduğunu, gerçek dünya kurallarını taklit eden ama çok daha sade sürümler olduğunu belirtti. Slayttaki gereksinimler (ekrandan, 01:35:00):

- Ticari ve şahsi taşıtların vergilendirmesi farklıdır.
- Motosiklet, araba ve otobüs ticari taşıt olarak kaydedilebilir.
- Yalnız motosiklet ve araba şahsi taşıt olarak kaydedilebilir; otobüs şahsi taşıt olamaz.
- Yalnız ticari taşıtların vergisi amortismana tabi tutulabilir.
- Ticari olsun olmasın, farklı taşıtların (araba, otobüs vb.) vergi hesabı çok farklıdır.

### 9.1 Amortisman

Bir şey kullanıldıkça zamanla aşınır, yıpranır (wear and tear); kullanıldıkça değeri düşer. Amortismanın mantığı budur. Ticari bir arabanın değeri her yıl %10 düşürülebilir; dolayısıyla her geçen yıl %10 daha az vergi ödenir, çünkü araba eskidikçe değeri azalır. Ama ödenmesi gereken mutlak en az vergi %10'dur: örneğin 11 yıl sonra hiç vergi ödenmemesi diye bir şey yoktur; küçük ya da büyük, her zaman bir vergi ödenir. Hesaplama araç türüne göre de değişir: araba motor hacmine, otobüs ağırlığına göre vergilendirilir. Araba şahsi ya da ticari olabilir; ticari ise ek olarak amortisman düşülebilir.

### 9.2 Kalıtımla deneme

Hoca önce kalıtımla modellemeyi denedi (VioletUML'de, ekrandan, 01:40:00). `Car`, `Bus`, `Motorcycle`, `CommercialVehicle` ve `PersonalVehicle` sınıfları çizildi. Çoklu kalıtım serbest olsaydı `Car` ve `Motorcycle` hem `CommercialVehicle` hem `PersonalVehicle`'dan, `Bus` yalnız `CommercialVehicle`'dan türeyebilirdi. Bu çoklu kalıtımdır, kaçınılmalıdır ve Java'da yapılamaz.

### 9.3 Sahiplikle deneme

İkinci denemede kalıtım yerine sahiplik kullanıldı (ekrandan, 01:45:00):

```text
Motorcycle (1) ---> (0..1) CommercialVehicle
Motorcycle      ---> (0..1) PersonalVehicle
Car             ---> CommercialVehicle ve PersonalVehicle
Bus             ---> CommercialVehicle
CommercialVehicle: + calculateAmortizedTax( Car )
Car: - engineVolume : double, - modelYear : int
Motorcycle, Car ---> Vehicle (üst sınıf)
```

Bir motosiklet ya ticari ya şahsi taşıt olabilir. Peki iki üye de `null` ise? Bu ciddi bir hatadır: bir motosiklet nesnesine ticari ya da şahsi taşıt üyesi atanmamışsa nasıl vergilendirilecektir?

Ayrıca vergilendirmenin iş mantığı iki parçalıdır: bazı veriler taşıtla, bazıları amortisman olup olmamasıyla ilgilidir. Sınıflar ve ilişkiler açısından çözüm uygulanabilir görünür, ama kodlamaya gelince hangi üye alan nereye konacaktır? Arabanın bir motor hacmi vardır (örneğin `double` ile 1.5 litre; `int` kullanılırsa 1560 gibi) ve bir model yılı vardır. Bunlar amortisman hesabında kullanılacaktır, ama araba nesnesinin özelliği oldukları için `Car` sınıfında bulunmalıdırlar. `calculateAmortizedTax` metodu bir `Car` beklerse motosikletler ne olacak? `Motorcycle` beklerse ötekiler? Metodun birden fazla kopyasını yazmak da istenmez. O zaman `Car` ve `Motorcycle`'ın türediği bir `Vehicle` üst sınıfı eklemek gerekir. Tasarım her adımda daha karmaşık hâle gelir. Hoca, öğrencilerin başka alternatif tasarımları varsa paylaşmalarını istedi ve arayüz kullanmadan yapabileceğinin en iyisinin bu olduğunu söyledi.

### 9.4 Arayüzlü çözüm

Slayttaki çözüm (ekrandan, 01:35:00):

```text
«interface» CommercialVehicle
+ getPlate( ) : String
+ calculateAmortizedTax( baseTax : double, currentYear : int ) : double

«interface» PersonalVehicle
+ getPlate( ) : String
+ calculateTax( baseTax : double ) : double

Motorcycle  ..|>  CommercialVehicle, PersonalVehicle
Car         ..|>  CommercialVehicle, PersonalVehicle
Bus         ..|>  CommercialVehicle
```

Normal sınıflar `Motorcycle`, `Car` ve `Bus`; iki arayüz `CommercialVehicle` ve `PersonalVehicle`. Hem şahsi hem ticari taşıtın plakası alınabilmelidir; nesnelerin benzersiz tanımlayıcısını almak için iki arayüzde de `getPlate` tanımlıdır. `CommercialVehicle` arayüzünde taban vergiyi ve içinde bulunulan yılı parametre alan `calculateAmortizedTax`, `PersonalVehicle` arayüzünde taban vergiyi alıp vergiyi döndüren `calculateTax` vardır.

Önceki denemelerdeki karmaşık ilişkiler yoktur; yalnız beş düz ilişki vardır (motosiklet 2, araba 2, otobüs 1). İleride bir üst arayüz eklenip altıncı bir ilişki gelebilir. Hoca bu tasarımı "daha basit değil belki ama Spartan, sade" diye niteledi; İngilizcedeki "Spartan" ifadesinin eski Spartalıların sade yaşamından geldiğini ekledi.

## 10. Arayüzlü Çözümün Kodu

### 10.1 CommercialVehicle arayüzü ve yearLimit sabiti

Her yıl %10 düşülürse 10 yıl sonra vergi sıfıra iner. Bu yüzden bir yıl sınırı eklenir. Bu, kod boyunca değişmeyen sabit bir sınırdır; `public final static` tanımlanabildiği için arayüze konabilir (ekrandan, 02:25:00):

```java
public interface CommercialVehicle {
    public final static int yearLimit = 10;
    public double calculateAmortizedTax( double baseTax, int currentYear );
}
```

Hoca bu alanı diyagrama çizemediğini söyledi: VioletUML'de arayüzün ikinci bölmesi vardır ama içine bir şey girilmesine izin vermez (slaytta da "VioletUML does not even let us to draw so!" yazar). Bunun yerine bir sınıf kutusu ekleyip alanı `public`, `int`, `final` ve `static` olarak göstermeyi denedi.

### 10.2 Car sınıfı

`public class Car implements CommercialVehicle, PersonalVehicle` yazılıp gövde yoruma alınınca derleme hatası çıkar: `Car` sınıfı devralınan soyut `calculateAmortizedTax`, `getPlate` ve `calculateTax` metotlarını gerçeklemelidir (ekrandan, 01:55:00). Hoca bu hata mesajına bakınca soyut bir üst sınıf ve kalıtım varmış gibi düşünülebileceğini, ama burada yalnız arayüz gerçekleme olduğunu belirtti.

İki farklı arayüzde aynı imzalı metot (`getPlate`) bulunması sorun değildir. Araba nesnesine `CommercialVehicle` olarak erişildiğinde o arayüzdeki tanım, aksi hâlde `PersonalVehicle`'daki tanım düşünülür; ama ikisi de yalnız imza tanımı olduğu için bir sorun çıkmaz.

Kod (ekrandan, 02:00:00 ve 02:20:00):

```java
public class Car implements CommercialVehicle, PersonalVehicle {
    private String plate;
    private int modelYear;
    private double engineVolume;

    public Car(String plate, int modelYear, double engineVolume) {
        this.plate = plate;
        this.modelYear = modelYear;
        this.engineVolume = engineVolume;
    }
    public double calculateTax( double baseTax ) {
        return baseTax * engineVolume;
    }
    public double calculateAmortizedTax( double baseTax, int currentYear ) {
        //Tax can be reduced %10 for each year as amortization
        //%10 = 0.1 = ((double)1/CommercialVehicle.yearLimit)
        int age = currentYear - modelYear;
        if( age < CommercialVehicle.yearLimit )
            return baseTax * engineVolume * (1-age*((double)1/CommercialVehicle.yearLimit));
        return baseTax * engineVolume * ((double)1/CommercialVehicle.yearLimit);
    }
    public String getPlate() { return plate; }
    public int getModelYear() { return modelYear; }
    public double getEngineVolume() { return engineVolume; }
}
```

Şahsi vergi: her arabanın ödemesi gereken bir taban vergi vardır ve motor hacmine göre çarpılır. Örnek:

- Verilen: taban vergi 1000 lira, motor hacmi 1.2 litre.
- İşlem: $1000 \times 1.2$.
- Sonuç: araba sahibi 1200 lira vergi öder.

Amortismanlı vergi: önce model yılı verilen yıldan çıkarılarak arabanın yaşı bulunur. Yaş, arayüzün yıl sınırından küçükse taban vergi ve motor hacmi amortisman katsayısıyla çarpılır. Arayüzdeki sabite, bir sınıfın statik üye alanına erişir gibi `CommercialVehicle.yearLimit` ile erişilir. Yeni arabada yaş 0'dır, katsayı 1 olur ve tam vergi ödenir. Araba 1 yaşındaysa her yıl için bu kadar vergi düşülür; bu yüzden yaş ile çarpılır. Yaş sınıra eşit ya da büyükse taban vergi ve motor hacmi yalnız $1/10$ katsayısıyla çarpılır.

Ara adım eklenmiş bir doğrulama (yerelde çalıştırıldı, ara adım eklendi): taban vergi 1000, motor hacmi 1.2, yaş 2 ise katsayı $1 - 2 \times 0.1 = 0.8$, vergi $1200 \times 0.8 = 960$; yaş 17 ise katsayı $0.1$, vergi $120$.

> **Ders sonrası not:** Hoca yaş sınıra ulaşınca "yalnız %1 ödenir" dedi; koddaki katsayı `(double)1/yearLimit` = 0.1, yani %10'dur. Bu, derste önce söylenen "ödenecek en az vergi %10'dur" kuralıyla da uyumludur.

> **Hocanın vurgusu:** Bu iş mantığının çok önemi yok; kodun doğru ya da yanlış olması burada ilgili değil. Arayüzlerin kurallarına odaklanın: arayüzlere nasıl erişildiği, arayüzlere uymak için nasıl kod yazılması gerektiği ve farklı arayüzlerin gereksinimlerinin nasıl farklılaştığı.

### 10.3 Neden tek metot değil de iki arayüz?

Hoca bu noktayı Türkçe olarak da açıkladı. Normal vergi ile amortismanlı vergi arasında yalnız çok basit bir katsayı farkı olsaydı (örneğin amortismanlı vergi normal verginin yarısı olsaydı), vergi hesaplayan metoda taban vergiyi, yılı ve "bu araba ticari mi" parametresini verip tek bir metotla hepsini yapabilirdik. Ama bir arabanın normal vergisi ile amortismanlı vergisinin, ayrıca şahsi araba ile ticari arabanın vergisinin iç mantığı çok farklı olduğu için en mantıklı tasarım bu metotları ayrı arayüzlerde tanımlamaktır. Arabanın şahsi vergisini hesaplamak isteniyorsa `Car` nesnesi `PersonalVehicle` türünden bir referansa verilir ve vergisi hesaplatılır; aksi takdirde nesne `CommercialVehicle` türünden referansa verilip amortismanlı vergi onun üzerinden hesaplatılır.

İki metodun yalnız küçük bir kısmı aynıdır (taban vergi ile motor hacminin çarpılması); amortismanlı hesapta çok daha fazlası olur. Bu yüzden arayüz kullanmak en iyisidir.

### 10.4 Bus sınıfı

Otobüs yalnız `CommercialVehicle` arayüzünü gerçekler. Plakası, model yılı ve tonajı (ağırlığı) vardır; kurucu bu değerleri ilklendirir (ekrandan, 02:05:00):

```java
public class Bus implements CommercialVehicle {
    private String plate;
    private int modelYear;
    private double tonnage;

    public Bus(String plate, int modelYear, double tonnage) {
        this.plate = plate; this.modelYear = modelYear;
        this.tonnage = tonnage;
    }
    public double calculateAmortizedTax( double baseTax, int currentYear ) {
        double ratioTonnage, ratioAge;
        if( tonnage < 1.0 )
            ratioTonnage = 1.0;
        else if( tonnage < 5.0 )
            ratioTonnage = 1.2;
        else if( tonnage < 10.0 )
            ratioTonnage = 1.4;
        else
            ratioTonnage = 1.6;
        ratioAge = (currentYear - modelYear) * 0.05;
        if( ratioAge > 2.0 )
            ratioAge = 2.0;
        return baseTax * ratioTonnage * ratioAge;
    }
    public String getPlate() { return plate; }
}
```

Arayüzde tanımlandığı gibi yine taban vergi ve içinde bulunulan yıl parametreleri vardır. İki ek oran kullanılır: biri tonajla, öteki yaşla ilgilidir. Otobüs 1 tondan hafifse oran 1'dir; ağırlık arttıkça katsayı da artar: 1 ile 5 ton arası 1.2 (%20 fazla vergi), 5 ile 10 ton arası 1.4 (%40 fazla), 10 tondan ağırsa 1.6 (%60 fazla).

> **Ders sonrası not:** Hoca burada bir iş mantığı hatası olabileceğini kendisi söyledi ve görmezden gelmeyi önerdi. Gerçekten de bu formülle yeni bir otobüsün (yaş 0) yaş oranı 0 olur ve vergisi 0 çıkar; vergi yaşla birlikte artar (en çok 2 katına kadar). Bu, amortisman mantığının tersidir. Örneğin 6 tonluk, 10 yaşındaki bir otobüs için taban vergi 1000 ise sonuç $1000 \times 1.4 \times 0.5 = 700$'dür (yerelde çalıştırıldı).

Hoca bir de şunu belirtti: `CommercialVehicle` arayüzünde bir üye alan (`yearLimit`) tanımladı ama örnekte onu yalnız `Car` sınıfı kullanıyor; `Bus`'ta farklı bir yaş oranı var. Bu yüzden bu amortisman oranını arayüzde tanımlamak yerine `Car` ve `Bus` sınıflarına taşımak belki daha iyi olur.

### 10.5 Ne zaman arayüz?

Bu problemde birden fazla sınıflandırma ölçütü (kırılım) vardır: birincisi taşıtın ticari mi şahsi mi olduğu, ikincisi araba mı, motosiklet mi, otobüs mü olduğu. Tek kırılım olsaydı bir sınıf hiyerarşisi kurulurdu; birden fazla kırılım olduğu için bunu modellemenin en doğru yolu arayüzlerdir.

> **Hocanın vurgusu:** Doğru karar vermek için sınıflandırma türlerinin sayısına bakın. Birden fazla sınıflandırma türü varsa arayüz kullanın; yoksa tek bir kalıtım ağacı kullanabilirsiniz, en üst sınıf da probleme göre soyut olabilir (bu isteğe bağlıdır).

Slayttaki ek not (ekrandan, 02:15:00): farklı taşıtların vergi hesabı benzer olsaydı (yani parametrelenebilseydi) arayüzler yerine iki soyut temel sınıf kullanmak; benzer şekilde ticari ve şahsi taşıtların vergi hesabı benzer olsaydı tek bir soyut temel sınıf kullanıp uygun metot parametrelerini seçmek daha iyi olurdu. Bu durumlar öğrencilere deneme alıştırması olarak bırakılmıştır.

## 11. Taşıt Kayıt Sistemi

Hoca dersi uzatıp bu örneği bitirmeyi önerdi. Slayttaki sınıf (ekrandan, 02:10:00):

```text
VehicleRegistrationSystem
- commercialVehicles[ ] : CommercialVehicle
- personalVehicles[ ] : PersonalVehicle
+ registerCommercialVehicle( CommercialVehicle ) : boolean
+ registerPersonalVehicle( PersonalVehicle ) : boolean
+ searchCommercialVehicle( plate : String ) : CommercialVehicle
+ searchPersonalVehicle( plate : String ) : PersonalVehicle
+ unregisterCommercialVehicle( plate : String ) : boolean
+ unregisterPersonalVehicle( plate : String ) : boolean
```

Bir araba, otobüs ya da motosiklet nesnesinin şahsi ya da ticari taşıt olma durumu bu kap (container) nesnesinde saklanır. Sınıfta iki ayrı dizi vardır: biri ticari, öteki şahsi taşıtlar için. Bu diziler araba, otobüs ya da motosiklet nesneleri tutabilir. Otobüs şahsi taşıt olamayacağı için şahsi taşıt dizisinde otobüs nesnesi bulunamaz, bulunabilmemelidir; ticari dizide bulunabilir.

Aynı taşıt ya ticari ya şahsi olmalıdır. Arabamı şahsi taşıt olarak kaydettirmek istersem `registerPersonalVehicle` metodunu kullanırım ve araba şahsi taşıtlar dizisine eklenir. Bir şirket kurup arabamı ticari taşıt olarak kaydettirmek istersem önce şahsi kaydı silerim (araba şahsi dizisinden çıkarılır), sonra `registerCommercialVehicle` ile ticari olarak kaydettiririm. Bu metot bir `CommercialVehicle` gerçeklemesi bekler; `Car` bunu gerçeklediği için araba nesnesi sorunsuzca parametre olarak verilebilir ve metot onu ticari diziye ekler. Eski bir otobüs hurdaya çıkarılıyorsa ticari kaydı silinir ve yeniden kaydedilmez. Slayttaki soru "Mantık nasıl olmalı? Nasıl gerçeklemeliyiz?" sorusudur; hoca ayrıntılı kod yazmadı.

## 12. Arayüz Referanslarıyla Deneyler

### 12.1 Arayüz referansına atama ve beyanın zorunluluğu

Örnek kodda `CommercialVehicle myCar = new Car(...)` satırı vardır. Bir araba nesnesi oluşturulur oluşturulmaz `CommercialVehicle` türünden bir referansa atanabilir, çünkü `Car` sınıfı bu arayüzü gerçekler.

Hoca `Car` sınıfından `CommercialVehicle`'ı kaldırıp yalnız `implements PersonalVehicle` bıraktı. Kaydedince `main` metodunda hata çıktı: uyumsuz türler, `Car`'dan `CommercialVehicle`'a dönüştürülemez. Neden? Artık `Car` bu arayüzü gerçeklemiyor. Aslında sınıf o arayüzdeki bütün metotlara sahiptir; ama bunu beyan etmediği için böyle atama yapılamaz. Beyan geri eklenince hata kayboldu.

Bir nesneyi bir arayüz türünden referansa atayabilmek için nesnenin sınıfının o arayüzdeki metotlara sahip olması yetmez; o arayüzü gerçeklediğinin sınıf üzerinde mutlaka beyan edilmesi gerekir.

### 12.2 Arayüz referansı erişimi kısıtlar

Bir `Car` nesnesi hem `CommercialVehicle` hem `PersonalVehicle` türünden bir referansa atanabilir; yalnız kullanılmayan yerel değişken uyarısı çıkar. `Car` türünden referansla `Car` sınıfının her metodu kullanılabilir. Hoca `Car` sınıfına yalnız ona özgü, boş bir `public void exclusiveToCars()` metodu ekledi. Bu metot `Car` türünden referansla çağrılabilir, ama `CommercialVehicle` türünden `cm` referansıyla çağrılamaz. O referansla yalnız `CommercialVehicle` arayüzünde tanımlı metotlar (`calculateAmortizedTax`, `getPlate`) ve `Object` sınıfının metotları görünür.

Bir nesne herhangi bir arayüz referansına atandığı andan itibaren bu referansla yalnız arayüzde tanımlı metotlar kullanılabilir. Bunun öbür yolu tür dönüşümüdür (typecasting); sonraki haftaların konusudur.

### 12.3 Aynı nesne, iki referans

`cm` ve `pv` referansları aynı nesneyi, aynı bellek konumunu gösterebilir. Bu yüzden `hashCode` değerleri aynı çıkar; hoca ikisini yazdırınca konsolda aynı sayı iki kez görüldü (ekrandan, 02:25:00). Yine de `cm` ile yalnız `calculateAmortizedTax`, `pv` ile yalnız `calculateTax` yazılabilir; bellekte aynı nesneyi gösterseler de türleri erişimlerini kısıtlar. Hoca istenirse bunun iyi bir şey olduğunu söyledi.

## 13. Arayüzler Arası Kalıtım

Arayüz gerçeklemeye ek olarak arayüzler arasında kalıtım ilişkisi de kurulabilir. Hem `CommercialVehicle` hem `PersonalVehicle` arayüzünde ortak `getPlate` metodu vardı. `Vehicle` adlı bir arayüz daha oluşturulup `getPlate` oraya konabilir ve iki arayüz `Vehicle`'ı genişletebilir (ekrandan, 02:15:00):

```text
            «interface» Vehicle
            + getPlate( ) : String
                    ^
        +-----------+------------+
«interface» CommercialVehicle   «interface» PersonalVehicle
+ calculateAmortizedTax(        + calculateTax( baseTax :
  baseTax : double,               double ) : double
  currentYear : int ) : double
```

Normal bir sınıf bir arayüzü yalnız gerçekleyebilir; ama bir arayüz başka bir arayüzden kalıtım alabilir ve bu Java'da desteklenir. Hoca bunun zorunlu olmadığını, yalnız uygulanabilir olduğunu göstermek istediğini söyledi.

Hoca dersin sonunda paketi kopyalayıp bunu canlı gösterdi. Yeni `Vehicle` arayüzü oluşturuldu, `getPlate` iki arayüzden kesilip ona taşındı. Kesme sonrasında derleme hataları çıktı: `CommercialVehicle` türünden referansla artık `getPlate` çağrılamıyordu, oysa her taşıt bu metoda sahipti. Ardından:

```java
public interface Vehicle {
    public String getPlate();
}
public interface CommercialVehicle extends Vehicle { ... }
public interface PersonalVehicle extends Vehicle { ... }
```

yazılıp kaydedilince hatalar kayboldu. `getPlate` artık iki arayüz tarafından kalıtımla alınır; `Car`, `Bus` gibi sınıfların kaynak kodunda da tanımlıdır ve sorunsuz kullanılabilir.

## Örnek Sorular

### Soru 1: Anaokulu eşyalarının modellenmesi (ekrandan, 00:35:00)

Oyuncakların alt yaş sınırı (genellikle yıl), giysilerin alt ve üst yaş sınırı (genellikle ay) vardır ve her eşya her çocuğa uygun değildir. Bu durum nasıl modellenmelidir?

**Çözüm (derste verildi):** Ortak `barcode` ve `description` alanları ile getter'lar soyut `Item` sınıfına konur; uygunluk denetimi `isSuitable( aChild : Child ) : boolean {abstract}` olarak tanımlanır. `Toy` (`minAgeLimit : int`, yıl) ve `Clothing` (`minMonthLimit, maxMonthLimit : int`, ay) `Item`'dan türer ve `isSuitable` metodunu kendi yöntemleriyle gerçekler. Oyuncakta yaş sınırı 12 ile çarpılarak aya çevrilir. Kod için Bölüm 6'ya bakın.

### Soru 2: Birim dönüşümü olmadan test (derste sözlü, 00:57:39)

5 aylık bir çocuk ve "4 yaş ve üstü" bir oyuncak için birim dönüşümü yapılmasaydı `isSuitable` ne döndürürdü, doğrusu nedir?

**Çözüm (derste verildi):** Dönüşüm yapılmasaydı 4 < 5 olduğu için oyuncak uygun sayılabilirdi. Doğrusu: $4 \times 12 = 48$ ay, 5 ay < 48 ay olduğu için oyuncak uygun değildir; `false` dönmelidir.

### Soru 3: Taşıt vergisi gereksiniminin modellenmesi (ekrandan, 01:35:00)

Ticari ve şahsi taşıtların vergilendirmesi farklıdır; motosiklet, araba ve otobüs ticari, yalnız motosiklet ve araba şahsi olabilir; yalnız ticari taşıtlar amortismana tabidir; araç türüne göre hesaplama çok farklıdır. Bu gereksinim nasıl modellenmelidir?

**Çözüm (derste verildi):** Çoklu kalıtım Java'da yoktur; sahiplikle çözüm `null` üye riski ve dağınık alanlar yüzünden karmaşıklaşır. Doğru model iki arayüzdür: `CommercialVehicle` (`getPlate()`, `calculateAmortizedTax(baseTax, currentYear)`) ve `PersonalVehicle` (`getPlate()`, `calculateTax(baseTax)`). `Car` ve `Motorcycle` ikisini, `Bus` yalnız `CommercialVehicle`'ı gerçekler. Birden fazla sınıflandırma ölçütü olduğu için arayüz seçilir.

### Soru 4: Kayıt sisteminin mantığı (ekrandan, 02:10:00)

`VehicleRegistrationSystem` sınıfında ticari ve şahsi taşıtlar iki ayrı dizide tutulur. Mantık nasıl olmalı, nasıl gerçeklenmeli?

**Çözüm (derste sözlü olarak verildi, kod yazılmadı):** Şahsi dizi `PersonalVehicle` türünden olduğu için oraya otobüs eklenemez. Bir taşıt aynı anda iki dizide olmamalıdır: şahsi kayıtlı bir araba ticari yapılacaksa önce `unregisterPersonalVehicle(plate)` ile şahsi diziden çıkarılır, sonra `registerCommercialVehicle(car)` ile ticari diziye eklenir. Hurdaya çıkan taşıtın yalnız kaydı silinir.

### Soru 5: Soyut temel sınıf alternatifleri (ekrandan, 02:15:00)

Farklı taşıtların vergi hesabı benzer (parametrelenebilir) olsaydı ya da ticari ve şahsi vergi hesabı benzer olsaydı hangi tasarım daha iyi olurdu?

**Çözüm (slaytta verildi, ayrıntısı alıştırma olarak bırakıldı):** İlk durumda arayüzler yerine iki soyut temel sınıf; ikinci durumda tek bir soyut temel sınıf ve uygun metot parametreleri (örneğin "ticari mi" parametresi) daha iyi bir seçim olurdu.

## Dersin Toparlaması

Bu derste kalıtımın üzerine kurulan iki mekanizma işlendi. Soyut sınıflar, nesnesi oluşturulmayan ama ortak üyeleri bir kez kodlamayı ve çok biçimliliği mümkün kılan şablonlardır; soyut metotlar "yapılacak iş belli, nasıl yapılacağı alt sınıfa kalmış" demektir. Yazıcı sürücüsü ve anaokulu örnekleri, tür koduna göre dallanma yerine soyut metotlarla çok biçimliliğin nasıl kullanılacağını gösterdi. Çoklu kalıtımın elmas problemi yüzünden Java'da desteklenmediği, yerine arayüzlerin kullanıldığı anlatıldı.

Arayüzler, yalnız metot imzaları ve sabitlerden oluşan, nesnelerin oynayabileceği rolleri tanımlayan hafif yapılardır. Bir sınıf birden fazla arayüz gerçekleyebilir, kalıtımla birlikte de kullanabilir; arayüz referansı nesneye yalnız o arayüzün penceresinden erişim verir. Taşıt vergisi örneği, birden fazla sınıflandırma ölçütü olan problemlerde arayüzün neden doğru seçim olduğunu gösterdi; ders, arayüzler arası kalıtımla kapandı. Tür dönüşümü (typecasting) ileriki haftalara bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
