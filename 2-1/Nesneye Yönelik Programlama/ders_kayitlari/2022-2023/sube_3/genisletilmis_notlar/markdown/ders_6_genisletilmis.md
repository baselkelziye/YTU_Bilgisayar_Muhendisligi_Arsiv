# Ders 6 Genişletilmiş Notu: Soyut Sınıflar, Arayüzler ve Enum Sınıfları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Çoklu Kalıtım ve Java
- 2. Soyut Sınıflar
- 3. Soyut Sınıf Örneği: Item, Toy, Clothing, Child, Kindergarten
- 4. Ana Program ve Çalıştırma
- 5. Arayüzler
- 6. Arayüz Tasarımı Örneği: Araç Vergileri
- 7. Enum Sınıfları
- Örnek Sorular
- Dersin Toparlaması

## 1. Çoklu Kalıtım ve Java

Önceki derste kalıtımın (inheritance) temeli görülmüştü: üst sınıfın alanları ve metotları alt sınıfta kullanılabilir. Bu derste kalıtımın devamı olarak soyut sınıflar ve arayüzler işlendi. Ders slaytları, haftalık konu tablosunda 6. haftanın "Kalıtım, Metotların Yeniden Tanımlanması ve Çoklu Metot Tanımlamadan Farkı" olduğunu gösterir (ekrandan, 00:05:00).

Hoca konuya çoklu kalıtım (multiple inheritance) sorusuyla girdi: bir sınıf birden fazla sınıftan kalıtım alabilir mi? Üniversitede hem öğrenci olup hem maaş alan asistan öğrenciler bunun tipik örneğidir. Böyle bir `AssistantStudent` sınıfı hem `Student`'ın hem `Employee`'nin özelliklerini taşır; `Student` ve `Employee` de ortak olarak `Person` sınıfından türeyebilir. Bir sınıfın birden fazla üst sınıftan türemesine çoklu kalıtım denir.

Bazı nesneye yönelik diller çoklu kalıtımı destekler, ama **Java desteklemez**. Java'da bu ihtiyaç farklı yollarla, özellikle arayüzlerle karşılanır.

## 2. Soyut Sınıflar

### 2.1 Tanım

Soyut sınıf `public abstract class` anahtar sözcükleriyle tanımlanır. Hoca adın sonundaki "class" kelimesine özellikle dikkat çekti: soyut sınıf yine bir sınıftır.

Soyut sınıf şu durumda kullanılır: üst sınıftan hiçbir zaman doğrudan nesne üretilmeyecek, ama ondan türeyen pek çok alt sınıfın nesneleri kullanılacaktır. Örneğin `Person`, `Student`, `Employee` hiyerarşisinde hiçbir zaman yalın bir `Person` nesnesine ihtiyaç duyulmuyorsa `Person` soyut tanımlanır; ortak alanlar ve metotlar orada toplanır, nesneler ise `Student` ve `Employee` için `new` ile üretilir.

Soyut bir sınıfın nesnesi üretilemez. Normal bir sınıfta `Student s = new Student();` yazarak kurucu çağrılır ve nesne oluşturulur; sınıf soyutsa bu yapılamaz.

Soyut sınıflar normal sınıflar gibi alanlara ve metotlara sahiptir. Bunlara ek olarak **soyut metotları** da olabilir. Soyut metodun gövdesi boş bırakılır; yalnız prototipi yazılır ve alt sınıflarda içi doldurulur.

### 2.2 Ne zaman soyut sınıf?

Hoca kalıtımın "ağır" (heavy weight) bir ilişki olduğunu, arka planda daha yoğun bir mantık gerektirdiğini söyledi. Üst sınıfın nesnesine ihtiyaç yoksa ve üst sınıftaki bir metodun aynı adla alt sınıflarda bulunması, ama her alt sınıfta farklı çalışması isteniyorsa soyut sınıf "biçilmiş kaftandır". Alt sınıflar aynı davranışı aynı alanlarla gösteriyorsa soyut sınıfa gerek yoktur, doğrudan normal kalıtım kullanılır.

### 2.3 UML gösterimi

Slayttaki ifade: "You can mark the abstract classes in UML class schemas in italics or by adding the <<Abstract>> stereotype." ve "<<...>>: This is called a stereotype." (ekrandan, 00:15:00). UML'de `<< >>` işaretleri arasında yazılan her ifade bir stereotiptir; sınıfın ya da metodun bir tipini, özelliğini vurgular. Soyut metotların yanına süslü parantez içinde `{abstract}` yazılır.

Soyut sınıftan türetme UML'de normal kalıtımla aynı okla (içi boş üçgen) gösterilir. Kalıtımın soyut bir sınıftan yapıldığı yalnız üst sınıfın adındaki `<<abstract>>` ifadesinden anlaşılır.

### 2.4 PrintDriver örneği

Bilgisayara bağlanan yazıcıların sürücüleri için bir sınıf düşünülür (ekrandan, 00:20:00):

```text
            <<abstract>> PrintDriver
            + initSpooler()
            + print( Document ) : {abstract}
                      ^ (kalıtım)
            +---------+---------+
        PCL6Driver           PSDriver
        + print( Document )  + print( Document )
```

```java
public abstract class PrintDriver {
    public void initSpooler( ) {
    /* necessary codes*/
    }
    public abstract void print( Document doc );
}
public class PCL6Driver extends PrintDriver {
    public void print(Document doc) {
    //necessary code is inserted here
    }
}
```

`PrintDriver`'ın alanı yoktur. `initSpooler()` (yazıcının başlatılmasıyla ilgili) soyut olmayan bir metottur; gövdesi soyut sınıfta yazılır ve alt sınıflar onu doğrudan çağırabilir. `print(Document)` ise soyuttur: prototipi yazılır ve noktalı virgülle biter, kod bloğu yoktur.

Bunun nedeni, farklı yazıcıların farklı biçimde yazdırmasıdır: biri nokta vuruşlu, biri lazer, biri mürekkep püskürtmeli olabilir; biri sağdan, biri soldan başlayabilir. Üstten bakıldığında bilinmesi gereken yalnız şudur: `print` bir doküman alır. Alt sınıftan bir nesne üretip ona doküman vermek yeterlidir, alt tarafta nasıl yapıldığı kullanıcıyı ilgilendirmez.

`PCL6Driver extends PrintDriver` satırına bakınca bunun normal kalıtımdan farkı görülmez; `PrintDriver`'ın soyut olduğu önceden bilinmelidir. Alt sınıf, üst sınıfta soyut tanımlanan `print` metodunu tanımlayıp gövdesini doldurmak zorundadır.

> **Hocanın vurgusu:** Soyut sınıflar kalıtıma çok yakın bir kavramdır. Üst sınıfın nesnesine ve alanlarının ayrıntılı kullanımına ihtiyaç yoksa soyut yapı kullanmak, programın mantığını nesneye yönelik kavramlara daha uygun hâle getirir.

## 3. Soyut Sınıf Örneği: Item, Toy, Clothing, Child, Kindergarten

### 3.1 UML diyagramı

Slayttaki diyagram (ekrandan, 00:25:00):

| Sınıf | Alanlar | Metotlar |
|---|---|---|
| `<<Abstract>> Item` | `- barcode, description : String` | `+ Item(barcode, description : String)`, `+ getBarcode() : String`, `+ getDescription() : String`, `+ isSuitable(aChild : Child) : boolean {abstract}` |
| `Toy` (Item'dan türer) | `- minAgeLimit : int` | — |
| `Clothing` (Item'dan türer) | `- minMonthLimit, maxMonthLimit : int` | — |
| `Child` | `- name : String {final}`, `- ageInMonths : int` | — |
| `KinderGarten` | — | `+ addChild(Child) : boolean`, `+ findOldestChild() : Child` |

İlişkiler:

- `Item` → `Child`: dependency (kesik çizgili ok). `Child`, `Item`'ın bir metodunda (`isSuitable`) parametre olarak kullanılır.
- `KinderGarten` (1) → `Child` (*): association. Association alanlarda görülür; diyagramda `KinderGarten`'in alanı gösterilmemiştir ama kodda bulunur.
- `Toy` ve `Clothing`, `Item`'dan kalıtımla türer.

Hoca, diyagramın özet olduğunu ve bazı bilgilerin gizlendiğini belirtti: `addChild` için içeride bir çocuk dizisi ya da listesi, aynı çocuğu tekrar eklememek için de bir `findChild` metodu bulunmalıdır. Bunları kodu yazan kişinin çıkarması beklenir.

`isSuitable` metodunun soyut olmasının nedeni, bir oyuncağın çocuğa uygunluk ölçütüyle bir kıyafetinkinin farklı olmasıdır. Kıyafetlerde genellikle ay aralığı (ör. 3–6 ay, 12 ay, 24 ay) yazar; bu yüzden `Clothing`'de en küçük ve en büyük ay sınırı vardır. Oyuncaklarda ise yalnız alt yaş sınırı olur: "3 yaş üstü" yazan bir oyuncakla 67 yaşındaki biri de oynayabilir.

`Child`'daki `final` alan, nesne oluşturulduktan sonra değeri değiştirilemeyen alandır. Hoca hatırlatma olarak `static` alanı da andı: statik alan, sınıfın nesnesi üretilmeden `SınıfAdı.alan` biçiminde kullanılabilir.

### 3.2 Item sınıfı

Kod (ekrandan, 00:30:00):

```java
package nyp06;

public abstract class Item {
    private String barcode, description;

    public Item(String barcode, String description) {
        this.barcode = barcode;
        this.description = description;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getDescription() {
        return description;
    }

    public abstract boolean isSuitable(Child aChild);

    public static String getType() {
        return "This is an item";
    }
}
```

> **Hocanın vurgusu:** Soyut sınıf bir sınıftır. Sınıf olduğu için alanları, metotları ve kurucusu vardır. Hoca, staj ve iş mülakatlarında "soyut sınıf ile arayüz arasındaki fark nedir?" sorusunun sık sorulduğunu ve öğrencilerin bunu unuttuğunu anlattı.

Soyut sınıftan nesne üretilmediği için kurucusu doğrudan `new Item(...)` ile kullanılamaz, ama kurucu tanımlanabilir; alt sınıfların kurucuları onu `super(...)` ile çağırır.

`getType()` metodu `static`tir. Hoca statik anahtar sözcüğünün metotlarda da kullanılabildiğini gösterdi: `Item`'ın nesnesi zaten üretilemez, ama statik metot `Item.getType()` biçiminde sınıf adıyla çağrılabilir. Statik alanlar da `SınıfAdı.alan` biçiminde kullanılır.

### 3.3 Toy sınıfı

`Toy` sınıfı `extends Item` ile türetilir. Kendi alanı `minAgeLimit`'tir. Kurucusu barkod, açıklama ve yaş sınırını alır; barkod ve açıklama üst sınıfın alanları olduğu için `super(barcode, description)` ile üst sınıfın kurucusuna gönderilir, ardından `minAgeLimit` atanır.

> **Hocanın vurgusu:** Sınavda soyut sınıftan alt sınıf yazılırken kalıp sık karıştırılıyor. Soyut sınıfı bir sınıf olarak, kalıtıma çok benzer düşünün; bu yüzden `extends` ile türetilir.

**Soru:** Üst sınıfta `isSuitable`'a `abstract` yazdık; alt sınıfta tanımlarken de `abstract` yazıyor muyuz? **Cevap:** Hayır. Alt sınıfta metodun gövdesi yazılır. Soyut sınıftan kalıtımla gelindiği için `isSuitable`'ın prototipine uyan (aynı dönüş tipi, aynı ad, aynı parametre) bir metot yazılmalıdır, ama `abstract` sözcüğü kullanılmaz.

`Toy.isSuitable(Child aChild)` çocuğun ay cinsinden yaşını `getAgeInMonths()` ile alır ve yaşı bulmak için 12'ye böler (360 aylık biri 30 yaşındadır). Sonuç yaş sınırının üstündeyse oyuncak uygundur, `true`; değilse `false` döner. Kod kabaca şöyledir:

```java
public class Toy extends Item {
    private int minAgeLimit;

    public Toy(String barcode, String description, int minAgeLimit) {
        super(barcode, description);
        this.minAgeLimit = minAgeLimit;
    }

    public boolean isSuitable(Child aChild) {
        return aChild.getAgeInMonths() / 12 >= minAgeLimit;
    }
}
```

<!-- BELİRSİZ: Toy sınıfının kodu karelerde yok; yukarıdaki kod altyazıdaki anlatımdan kuruldu. Karşılaştırmanın >= olduğu, hocanın 48 ve 49 ayı uygun, 47 ayı uygun değil bulmasından çıkarıldı. -->

### 3.4 Clothing sınıfı

`Clothing` de `Item`'dan `extends` ile türer. Alanları `minMonthLimit` ve `maxMonthLimit`'tir; oyuncakta yaş, burada ay esas alınır. Kurucu yine önce `super(...)` ile üst sınıfın alanlarını, sonra kendi alanlarını atar. `isSuitable` çocuğun ay cinsinden yaşını alır; bu yaş en küçük ay sınırından büyük, en büyük ay sınırından küçük olmalıdır. Uygunsa `true`, değilse `false` döner.

```java
public class Clothing extends Item {
    private int minMonthLimit, maxMonthLimit;

    public Clothing(String barcode, String description, int minMonthLimit, int maxMonthLimit) {
        super(barcode, description);
        this.minMonthLimit = minMonthLimit;
        this.maxMonthLimit = maxMonthLimit;
    }

    public boolean isSuitable(Child aChild) {
        int age = aChild.getAgeInMonths();
        return age >= minMonthLimit && age <= maxMonthLimit;
    }
}
```

<!-- BELİRSİZ: Clothing kodu karelerde yok; altyazıdan kuruldu. Sınırların dahil olup olmadığı derste net söylenmedi. -->

### 3.5 Child sınıfı

Kod (ekrandan, 00:35:00):

```java
package nyp06;

public class Child {
    private final String name;
    private int ageInMonths;

    public Child(String name, int age) {
        this.name = name;
        this.ageInMonths = age;
    }

    public String getName() {
        return name;
    }

    public int getAgeInMonths() {
        return ageInMonths;
    }

    public void setAgeInMonths(int age) {
        this.ageInMonths = age;
    }
}
```

`name` alanı UML'de istendiği gibi `final` tanımlandı; bu yüzden adı güncelleyen bir setter beklenmez. Kurucuda parametrenin adı `age`, alanın adı `ageInMonths` olduğundan `this.` yazmak zorunlu değildir; okunurluk için yazılmıştır.

Hoca `setAgeInMonths` metodunun gerçek hayatta anlamsız olduğunu belirtti: çocuk bugün 5 aylıksa kod 2 ay sonra çalıştırıldığında 7 aylık olacaktır. Doğrusu çocuğun doğum tarihini tutmak ve kaç aylık olduğunu ondan hesaplamaktır. Örnek sade tutulmak için böyle yazılmıştır. `ageInMonths` de `final` olsaydı böyle bir setter yazılamazdı.

### 3.6 Kindergarten sınıfı

Kindergarten anaokulu, kreş anlamındadır. UML'de alanı yoktur, ama `addChild`'ın çocukları bir yere eklemesi gerektiği için iki private alan oluşturulur: bir `Child` dizisi ve dizideki dolu eleman sayısını tutan sayaç. `ArrayList`, `LinkedList` gibi listelerle sonraki haftalarda ayrıntılı çalışılacaktır; listelerde boyut doğrudan alınabilir, ama düz dizide kaç elemanın dolu olduğunu ayrı bir sayaçla izlemek gerekir.

Kod (ekrandan, 00:40:00 ve 00:45:00):

```java
package nyp06;

public class Kindergarten {
    private Child[] children;
    private int childCount;

    public Kindergarten(int maxChild) {
        children = new Child[maxChild];
        childCount = 0;
    }

    public Child findChild(String name) {
        for(int i = 0; i < childCount; i++)
            if(children[i].getName().equalsIgnoreCase(name))
                return children[i];
        return null;
    }

    public boolean addChild(Child aChild) {
        if(childCount == children.length || aChild == null || findChild(aChild.getName()) != null)
            return false;
        children[childCount] = aChild;
        childCount++;
        return true;
    }

    public Child findOldestChild() {
        Child oldest = children[0];
        for(int i = 1; i < childCount; i++)
            if(children[i].getAgeInMonths() > oldest.getAgeInMonths())
                oldest = children[i];
        return oldest;
    }

    public int getCapacity() {
        return children.length;
    }

    public void setCapacity(int capacity) {
        if(capacity > children.length) {
            Child newChildren[] = new Child[capacity];
            for(int i = 0; i < childCount; i++)
                newChildren[i] = children[i];
            children = newChildren;
        }
    }

    public Child removeChild(String name) {
        Child removed;
        for(int i = 0; i < childCount; i++) {
            if(children[i].getName().equalsIgnoreCase(name)) {
                removed = children[i];
                for(int j = i + 1; j < children.length; j++)
                    children[j-1] = children[j];
                // ... (devamı karede görünmüyor)
```

<!-- BELİRSİZ: removeChild metodunun kalan satırları (sayaç azaltma, return) karede görünmüyor. -->

**Kurucu.** Kurucu yuvanın kaç çocuk alabileceğini parametre olarak alır ve ilk iş olarak diziyi oluşturur.

> **Hocanın vurgusu:** Dizi ya da liste alanını kurucuda mutlaka ilklendirin (nesnesini oluşturun). Sık yapılan bir hata, `children` alanına doğrudan bir sayı atamaya çalışmak ya da diziyi hiç oluşturmamaktır. Normal alanlarda atama yeterlidir, ama dizi ya da `ArrayList` ise önce `new` ile oluşturulmalıdır. Kuruluş anında çocuk sayısı da 0 yapılır.

**findChild.** Bir isim alır, o isimdeki `Child` nesnesini döndürür. Hoca aramanın neye göre yapılacağının (nesneye, kimlik numarasına, isme ya da sahip olunan oyuncağa göre) parametreden anlaşılacağını söyledi; burada parametre isimdir. Dizide arama yapıldığı için bir `for` döngüsü kullanılır; döngü 0'dan çocuk sayısına kadar gider. Eşleşme bulunursa o çocuk döndürülür. Bütün dizi dolaşıldığı hâlde bulunamazsa `null` döner; çağıran taraf `null`'dan o isimde çocuk olmadığını anlar.

`equalsIgnoreCase` büyük/küçük harf farkını gözetmeden karşılaştırır. Hoca bunu ad-soyad yazımıyla açıkladı: resmi yazımda adın ilk harfi büyük, soyadının bütün harfleri büyük yazılabilir; ama arama yapan kişi her şeyi küçük harfle yazmış olabilir. `equalsIgnoreCase` "harfler eşleşiyor mu, ona bak" demektir.

**addChild.** Bir çocuk alır ve ekleyip ekleyemediğine göre `boolean` döndürür. Üç durumda `false` döner:

- Yuvanın kapasitesi dolmuştur (`childCount == children.length`).
- Gönderilen çocuk `null`'dır.
- Bu isimde bir çocuk yuvada zaten kayıtlıdır (`findChild(...) != null`).

Bu durumlar dışında çocuk dizinin `childCount` indisine yerleştirilir, sayaç bir artırılır ve `true` döner.

**findOldestChild.** Hoca bunu C'de bir tamsayı dizisindeki en büyük sayıyı bulma problemine benzetti: ilk eleman en büyük kabul edilir, sonra sırayla diğerleriyle karşılaştırılır, daha büyüğü bulunursa o kaydedilir. Burada da 0. çocuk en büyük kabul edilir, döngü 1'den başlar ve çocukların ay cinsinden yaşları karşılaştırılır; sonunda `oldest` döndürülür.

**getCapacity.** `children.length` döndürür.

**Soru:** `getCapacity` o anki çocuk sayısını mı veriyor? **Cevap:** Hoca önce emin olamadığını söyledi, sonra `setCapacity` metoduna bakarak açıkladı: `getCapacity` dizinin toplam boyutunu, yani yuvanın kaç çocuk alabileceğini döndürür. O anki çocuk sayısı `childCount`'tan alınır.

> **Ders sonrası not:** Hoca açıklarken 350 elemanlı bir dizinin yalnız 200 elemanı doluysa `length`'in 200 döndürebileceğini söyledi. Doğrusu: Java'da `length` dizinin oluşturulduğu boyutu verir; 350 elemanlı dizide, kaç elemanı dolu olursa olsun, sonuç 350'dir (boş elemanlar `null` olarak durur ama boyuta dahildir). Bu yüzden dolu eleman sayısı için `childCount` sayacı tutulur. Hocanın vardığı sonuç (metodun kapasiteyi döndürdüğü) doğrudur.

**setCapacity.** Yeni kapasite mevcut dizi boyutundan büyükse (ör. mevcut 7, yeni 15) yeni boyutta bir `Child` dizisi oluşturulur, bütün çocuklar ona taşınır ve `children` alanı yeni diziyi gösterir. Böylece dizi büyütülmüş olur.

**removeChild.** İsmi alır, o çocuğu bulur, siler ve silinen çocuğu döndürür; silemezse `null` döner. Dizi kullanıldığı için silme işlemi kaydırmayla yapılır: 8 elemanlı bir dizide 3. çocuk silinirse 4. çocuk 3.'nün yerine, 5. çocuk 4.'nün yerine, ... 8. çocuk 7.'nin yerine yazılır.

## 4. Ana Program ve Çalıştırma

### 4.1 Statik metodun çağrılması

`Main` sınıfının başı (ekrandan, 00:50:00):

```java
package nyp06;

public class Main {

    public static void main(String[] args) {
        Item anItem = new Toy("123445", "Işın Kılıcı", 10);
        System.out.println(anItem.getDescription());
        System.out.println(Item.getType());
        System.out.println(anItem.getType());
        ...
```

`Item anItem = new Toy(...)` satırında üst sınıf tipinde bir değişkene alt sınıfın nesnesi atanır; önceki derste de bir `Person` değişkenine `Employee` ya da `Student` nesnesi atanmıştı. Oyuncak "Işın Kılıcı"dır ve 10 yaş üstü çocuklar içindir.

`anItem.getType()` satırında Eclipse şu uyarıyı verir: "The static method getType() from the type Item should be accessed in a static way" (ekrandan, 00:50:00). Kod çalışır, çünkü bu bir hata değil uyarıdır. Ama statik metot nesneye değil sınıfa aittir; doğru kullanım sınıf adıyla `Item.getType()` çağırmaktır. Hoca sınıf adı ile nesne adını ayırt etmeyi vurguladı: `Item` sınıf adı, `anItem` nesne adıdır (`String` de bir sınıftır).

### 4.2 Uygunluk denemeleri

Sonraki satırlar (ekrandan, 00:50:00 ve 00:55:00):

```java
        Child ahmet = new Child("Ahmet Küçük", 5); //5 aylık
        Toy lego = new Toy("123456", "Lego Star Wars", 4); //4 yaş
        Clothing pinny = new Clothing("86978945", "Mama Önlüğü", 0, 24); //0-24 ay

        if(lego.isSuitable(ahmet))
            System.out.println(lego.getDescription() + " oyuncalığı " + ahmet.getName() + " için UYGUNDUR !!!");
        else
            System.out.println(lego.getDescription() + " oyuncalığı " + ahmet.getName() + " için UYGUN DEĞİLDİR !!!");

        if(pinny.isSuitable(ahmet))
            System.out.println(pinny.getDescription() + " kıyafeti " + ahmet.getName() + " için UYGUNDUR !!!");
        else
            System.out.println(pinny.getDescription() + " kıyafeti " + ahmet.getName() + " için UYGUN DEĞİLDİR !!!");
```

Çocuk tanımlanırken yaş ay cinsinden verilir: çocuk 5 aylıktır. Lego 4 yaş üstü içindir, mama önlüğü 0–24 aylık çocuklar içindir. `lego` bir `Toy` nesnesidir; `Toy`, soyut `Item` sınıfından türeyen bir alt sınıftır.

Lego için sonuç "UYGUN DEĞİLDİR" olur: çocuk 5 aylık, oyuncak 4 yaş için. Hoca, 5 aylık bir çocuğun Lego parçalarını yutabileceğini söyleyerek bunu günlük hayata bağladı. Çocuğun yaşı 49 ay yapılınca uygun çıkar; hoca `isSuitable`'daki 12'ye bölmenin iki yönde de çalıştığını görmek için 48 ve 47 ayı da denedi: 47 ayda uygun değildir. Mama önlüğü 5 aylık çocuk için uygundur; çocuğun yaşı 25 ay yapılsaydı uygun olmazdı.

### 4.3 Yuva denemeleri

```java
        Kindergarten yuva = new Kindergarten(2);

        if(yuva.addChild(ahmet))
            System.out.println(ahmet.getName() + " çocuk yuvasına BAŞARILI bir şekilde kaydoldu.");
        else
            System.out.println(ahmet.getName() + " çocuk yuvasına KAYDOLAMADI.");
```

(ekrandan, 00:55:00) Yuva en çok 2 çocuk alacak şekilde oluşturulur. Hoca aynı bloğu kopyalayıp ikinci kez çalıştırdı. Konsol çıktısı (ekrandan, 00:55:00):

```text
Lego Star Wars oyuncalığı Ahmet Küçük için UYGUN DEĞİLDİR !!!
Mama Önlüğü kıyafeti Ahmet Küçük için UYGUNDUR !!!
Ahmet Küçük çocuk yuvasına BAŞARILI bir şekilde kaydoldu.
Ahmet Küçük çocuk yuvasına KAYDOLAMADI.
```

İkinci ekleme başarısız olur, çünkü bu isimde çocuk zaten kayıtlıdır. Hoca, `boolean` yerine 1, 2, 3, 4 gibi hata kodları döndürülürse neden kaydolamadığının da bildirilebileceğini, burada işi hızlı çözmek için `boolean` kullanıldığını söyledi.

Ardından `yuva.findChild("AHMET KÜÇÜK") == ahmet` kontrolü yapıldı. İsim bilerek büyük harfle yazılmıştır; `equalsIgnoreCase` sayesinde çocuk bulunur ve dönen nesnenin `ahmet` ile aynı nesne olduğu görülür. Yuvada kayıtlı olmayan bir isimle (`Aycan Kiraz`) arama yapılınca `null` döner ve program çocuğun yuvaya kayıtlı olmadığını yazar.

Sonra 24 aylık `Ayşe Minik` ve 28 aylık `Zeki Çalışkan` eklendi. Kapasite 2 olduğu ve iki çocuk kayıtlı olduğu için üçüncü çocuk eklenemez: "Yuva kapasitesi dolu olduğu için çocuk kaydedilemedi" yazdırılır. Kapasite `setCapacity(5)` ile büyütülünce aynı çocuk başarıyla kaydedilir. Son olarak `findOldestChild()` çağrılır: çocuklar 5, 24 ve 28 aylık olduğu için en büyük çocuk `Zeki Çalışkan` olarak bulunur.

<!-- BELİRSİZ: Main'in findChild ve sonrası satırları karede tam görünmüyor; akış altyazıdan aktarıldı. -->

> **Ek bilgi (derste anlatılmadı):** Bu senaryo ders sonrasında `Toy` ve `Clothing` gövdeleri altyazıdan kurularak yeniden yazılıp çalıştırıldı; ekrandaki dört satırlık çıktı aynen elde edildi, 47 ay için `false`, 48 ve 49 ay için `true` sonucu çıktı, kapasite büyütmeden sonra en büyük çocuk 28 aylık olan çocuk oldu.

## 5. Arayüzler

### 5.1 Tanım

Molanın ardından arayüzlere (interface) geçildi. Slayt (ekrandan, 01:20:00):

- "Interfaces can be thought as abstract classes without members."
- "If you wish, you may add "public final static" member fields only."
- "An interface is a named collection of methods."

Arayüz, hiç alanı olmayan, yalnız metotları olan bir soyut sınıf gibi düşünülebilir. Mutlaka bir alan gerekiyorsa `public final static` alanlar eklenebilir; bu alanın hem `final` hem `static` olduğu bilinmelidir. Alanı olmadığına göre arayüz bir araya gelmiş metotlar topluluğudur: aynı işe hizmet eden bir grup metot tek bir arayüzde toplanır.

> **Ders sonrası not:** Hoca bir yerde "public final static tipi kullanarak metotlar oluşturabilirsiniz" dedi; slayttaki ve hocanın sonraki anlatımındaki doğru ifade, `public final static` olanların **alanlar** (member fields) olduğudur.

### 5.2 Customer, Supplier, Friend örneği

Slayttaki UML ve kod (ekrandan, 01:20:00):

```text
<<interface>>        <<interface>>        <<interface>>
Customer             Supplier             Friend
+ buy( Good, int )   + sell( Good, int )  + keep( Secret )
        ^                   ^                   ^
        :...................:...................:
                            :  (kesik çizgili gerçekleme)
                          Person
```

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

Müşteri (customer) satın alır, tedarikçi (supplier) satar, arkadaş (friend) bir sır saklar. Bir insan aynı anda müşteri, tedarikçi ve arkadaş olabilir. Arayüzlerin hiçbirinin alanı yoktur. `Person` sınıfındaki metotlar, farklı topluluklar olarak toplanmış bu arayüzlerin metotlarıdır.

Java çoklu kalıtıma izin vermez, ama benzer bir yapı arayüzlerle kurulabilir. UML'de gerçekleme yine üçgen uçlu okla, ancak kesik çizgiyle gösterilir.

Arayüz `public interface Customer` biçiminde yazılır; `class` sözcüğü kullanılmaz, `abstract` da yazılmaz (soyut sınıf farklı bir şeydir). İçine yalnız metotların prototipleri yazılır; kod gövdesi bulunmaz. Gövdeler arayüzü gerçekleyen sınıfta yazılır.

Bir sınıftan ya da soyut sınıftan türetirken `extends`, bir arayüzden türetirken `implements` kullanılır. `Person` üç farklı arayüzü gerçekler; bu, arayüzlerdeki metotların `Person` içinde, gövdeleri bizim tarafımızdan yazılarak kullanılabileceği anlamına gelir.

### 5.3 Arayüzler ne için kullanılır?

Hoca yazıcı sürücüsü örneğine döndü: bir yazıcı sürücüsü yazmak isteyen kişi hangi metotları yazacağını bilmeyebilir. Sürücünün bir arayüzü varsa hangi metotların, hangi parametreleri alıp ne döndürdüğü bellidir; kişi yalnız içlerini doldurur. Bütün yazıcılar için kod blokları farklı olsa da prototipler aynıdır. Ad ve parametre dizisi bakımından standartlaştırılmış metotlar üretmek için arayüzler çok sık kullanılır.

Kalıtımda tek bir bütünden çeşitli parçalar türetilir; arayüzlerde ise farklı parçalar, özellikleriyle bir araya getirilerek bir bütün oluşturulur.

Slayt (ekrandan, 01:25:00):

- "We use interfaces ... in order to group responsibilities of entities, in order to give objects multiple views, instead of inheritance, (Because inheritance is a "heavy weight" relation that should be used only when it is absolutely necessary.) instead of multiple inheritance."

Kalıtım gerçekten gerekiyorsa, yani alanlar da alt sınıflara kalıp olarak geçecekse kalıtım kullanılmalıdır; mümkünse ikisi arasında arayüz daha mantıklıdır. Java'da çoklu kalıtım olmadığı için böyle bir yapı isteniyorsa arayüz gerekir.

### 5.4 Arayüz kuralları

Slayt (ekrandan, 01:25:00): "A class should code the bodies of all the methods of the implemented interfaces." ve "Regular member field cannot be defined in interfaces. Interfaces can only have "public final static" member fields."

> **Hocanın vurgusu:** Gerçeklenen arayüzde dört metot varsa sınıfta dördünün de kod gövdesi yazılmalıdır. Bu önemli kurallardan biridir.

Diğer kurallar:

- Arayüzde normal alan tanımlanamaz; yalnız `public final static` alan olabilir. `final` değerin bir daha değiştirilemeyeceği, `static` de değerin doğrudan arayüzün adıyla kullanılabileceği anlamına gelir.
- Arayüzde yalnız `public` metotlar bulunur.
- Arayüz bir sınıf olmadığı için kurucusu yoktur. Soyut sınıflar sınıf olduğu için kurucuları vardı.
- Bir sınıf birden fazla arayüzü gerçekleyebilir.
- Adlandırma geleneği: bir arayüzün adını büyük `I` harfiyle başlatmak anlaşılırlığı artırır; böyle adlar görüldüğünde bunun bir arayüz olduğu bilinmelidir.

> **Ek bilgi (derste anlatılmadı):** Java 8 ve sonrasında arayüzlere `default` ve `static` metotlar, Java 9 ve sonrasında `private` metotlar da eklenebilir. Derste anlatılan kurallar, arayüzün klasik (soyut metot ve sabitlerden oluşan) kullanımını tanımlar.

### 5.5 Kalıtım ve arayüzün birlikte kullanımı

Bir sınıf hem bir üst sınıftan kalıtım alıp hem bir arayüz gerçekleyebilir. Bu durumda üst sınıfın alanları ve metotları alt sınıfta kullanılabilir; ayrıca arayüzün metotlarının gövdeleri sınıfta yazılmalıdır. Yazım sırası: `public class SınıfAdı extends ÜstSınıf implements Arayüz`. Önce kalıtım alınan sınıf, sonra gerçeklenen arayüz yazılır. Üst sınıfın metotları override edilmek istenmiyorsa yeniden yazılmaz; arayüzün metotları ise mutlaka yazılır.

## 6. Arayüz Tasarımı Örneği: Araç Vergileri

### 6.1 Gereksinimler

Hoca örneği bir sınav sorusu gibi sundu: devletin ya da vergi dairesinin araç vergilerini hesaplayan bir program. Sınavdaki klasik sorularda bir hikâye anlatılır; önce UML diyagramının çizilmesi, sonra kodun yazılması istenebilir; ya da yalnız kod, yalnız UML, veya UML verilip kod istenebilir. En sık kullanılan yol hikâye anlatmaktır.

Slayt (ekrandan, 01:30:00):

- "Consider the following requirement about calculating the taxes of vehicles:"
- "Taxation of commercial and personal vehicles is different."
- "Motorcycles, cars and buses can be registered as commercial vehicles."
- "Only motorcycles and cars can be registered as personal vehicles."
- "Only taxes of commercial vehicles can be amortized."

Yani bir otobüs bir kişinin üzerine kayıtlı olamaz; otobüs almak için ticari bir unvan ya da şirket gerekir. Hoca bunun gerçek hayatta böyle olmayabileceğini, örneğin kuralı olduğunu belirtti.

### 6.2 Amortisman

Ticari araçların vergilendirmesinde amortisman vardır, kişisel araçlarda yoktur. Amortisman yıpranma payıdır. Hoca bunu bir örnekle açıkladı:

- Verilen: araç bedeli 120.000 TL, amortisman süresi 12 ay.
- Aylık amortisman: $120000 / 12 = 10000$ TL.
- 6 ay sonra aracın muhasebedeki değeri: $120000 - 6 \cdot 10000 = 60000$ TL.
- 12 ay geçince amortisman tamamlanır; araç şirketin mal varlığında görünmez, ama kullanılmaya devam edilebilir.

Amortisman süreleri ürüne göre değişir (hoca örnek olarak elektronik cihazlar için 18 ay, otomobiller için 5 yıl gibi değerleri "sallıyorum" diyerek verdi). Bilgisayar alıp kullanan biri onu aldığı fiyata satamaz; şirketin varlıklarının değeri ay ay düşer.

Hoca bir de terzi örneği verdi: dikiş makinesini satın alan terzi, makinenin 5 yıl sonra işe yaramayacağını hesaba katar ve makinenin bedelini aylara, oradan da her müşteriye böler; işçiliğin yanına bu amortisman payını ekler. Hoca bunun bilgisayar mühendisliğini doğrudan ilgilendirmediğini, sorunun devamını anlamak için bilinmesi gerektiğini söyledi.

Vergiye etkisi (hocanın anlatımı, %10 vergi varsayımıyla):

| Ay | Aracın değeri (TL) | Vergi (%10, TL) |
|---|---|---|
| 1 | 120.000 | 12.000 |
| 2 | 110.000 | 11.000 |
| 3 | 100.000 | 10.000 |
| ... | ... | ... |
| 12 sonrası | 0 | 0 |

Hoca bunun şirketler için geçerli olduğunu vurguladı. Hesaplanan vergiler araca, otobüse, motosiklete göre farklı olabilir. Slaytta ipucu olarak şu verilmiştir: davranışlar birbirinden farklıysa arayüz kullanmak daha makuldür; aynı olsaydı tek bir sınıftan kalıtım daha mantıklı olurdu.

Hoca ayrıca slayttaki diyagramların bir UML çizim programında hazırlandığını ve bu programda arayüzlere alan eklenemediğini, ama alanın varmış gibi düşünülmesi gerektiğini söyledi. <!-- BELİRSİZ: Program adı altyazıda bozuk ("VYPYM"); büyük olasılıkla bir UML aracı. -->

### 6.3 UML diyagramı

Slayttaki diyagram (ekrandan, 01:35:00):

```text
<<interface>> CommercialVehicle
+ getPlate() : String
+ calculateAmortizedTax( baseTax : double, currentYear : int ) : double
        ^  (kesik çizgili gerçekleme)
        :..........:..........:
   Motorcycle     Car        Bus
        :..........:
        v  (kesik çizgili gerçekleme)
<<interface>> PersonalVehicle
+ getPlate() : String
+ calculateTax( baseTax : double ) : double
```

`Motorcycle`, `Car` ve `Bus`, `CommercialVehicle`'ı gerçekler. `Car` ve `Motorcycle` ayrıca `PersonalVehicle`'ı da gerçekler. `Bus` yalnız `CommercialVehicle`'ı gerçekler. `PersonalVehicle`'da amortisman yoktur, yalnız vergi ve plaka vardır.

### 6.4 Kod

**CommercialVehicle.** `public interface CommercialVehicle` ile tanımlanır. İçinde bir `public final static` alan vardır: değeri 10'dur ve bir aracın amortisman süresinin 10 yıl olduğunu gösterir. 10 yıl geçince araç şirketin üzerinde yok sayılır; araç kullanılmaya devam edebilir. Sonra `getPlate()` ve `calculateAmortizedTax(double baseTax, int currentYear)` metotlarının yalnız prototipleri yazılır. İkinci metot o anki vergi oranını ve yılı alıp yukarıdaki mantıkla ödenecek vergiyi hesaplar. <!-- BELİRSİZ: Arayüzdeki sabitin adı ve tipi karelerde görünmüyor. -->

**PersonalVehicle.** Yine alanı olmayan bir arayüzdür; yalnız iki metodun prototipi vardır: `getPlate()` ve `calculateTax(double baseTax)`.

**Car.** Hem `CommercialVehicle` hem `PersonalVehicle`'ı gerçekler. Alanları plaka, model yılı ve motor hacmidir (engine volume). Üç alanı da alan bir kurucusu vardır. `calculateTax` (kişisel araç olarak kullanıldığında) taban vergiyi motor hacmiyle çarpar; motor hacmi büyüdükçe vergi artar. Araç ticari ise `calculateAmortizedTax` kullanılır; aracın yaşını ve modelini hesaba katarak amortize edilmiş vergiyi `double` olarak döndürür. Üç alanın getter'ları da yazılmıştır. <!-- BELİRSİZ: Car sınıfının kodu karelerde görünmüyor; altyazıdan aktarıldı. -->

> **Hocanın vurgusu:** Bir sınıf birden fazla arayüzü gerçekleyebilir ve gerçeklediği bütün metotları tanımlamak zorundadır. `getPlate()` iki arayüzde de aynı prototiple bulunduğu için sınıfta tek bir `getPlate()` metodu yazılır; iki arayüz için de o kullanılır.

**Bus.** Yalnız `CommercialVehicle`'ı gerçekler. Kod (ekrandan, 01:40:00):

```java
public class Bus implements CommercialVehicle {
    private String plate;
    private int modelYear;
    private double tonnage;
    public Bus(String plate, int modelYear, double tonnage) {
        this.plate = plate; this.modelYear = modelYear; this.tonnage = tonnage;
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
    public int getModelYear() { return modelYear; }
    public double getEngineVolume() { return tonnage; }
}
```

(Kurucunun son ataması karede kesik görünüyor; `this.tonnage = tonnage;` olarak tamamlandı.) Otobüsün vergisi tonajına göre bir katsayı ile hesaplanır: 1 tonun altı 1.0, 5 tonun altı 1.2, 10 tonun altı 1.4, üstü 1.6. Yaş katsayısı her yıl için 0.05'tir ve 2.0 ile sınırlanır. Hoca bunun örnek için kurulmuş bir formül olduğunu, örneğin ileride yeni özelliklerle büyütülebileceğini söyledi.

### 6.5 Arayüzden arayüze kalıtım

`CommercialVehicle` da aslında bir `Vehicle`'dan türeyebilir ya da başka bir arayüzden gelebilir. Bir arayüz başka bir arayüzden türeyebilir. İki arayüzde aynı metot varsa (ör. `getPlate()`) bu metot bir üst arayüze taşınabilir ve iki arayüz ondan kalıtım alabilir. Arayüzden arayüze kalıtımda `extends` sözcüğü kullanılır ve UML'de kesik değil düz çizgili kalıtım oku çizilir.

> **Ek bilgi (derste anlatılmadı):** Bu yapı Java'da şöyle yazılır: `public interface Vehicle { String getPlate(); }`, `public interface CommercialVehicle extends Vehicle { ... }`, `public interface PersonalVehicle extends Vehicle { ... }`. Bir arayüz birden fazla arayüzden de `extends` ile türeyebilir (`interface C extends A, B`).

### 6.6 Ana program

Slaytta `VehicleRegistrationSystem` adlı bir ana yapı vardır: ticari araçların ve kişisel araçların dizileri bulunur; kayıt, arama, kayıt silme ve büyük olasılıkla vergi hesaplama metotları yapılır. Hoca bunun ayrıntısının verilmediğini, öğrencilerin uğraşıp kendilerinin yazabileceğini umduğunu söyledi.

## 7. Enum Sınıfları

### 7.1 Neden enum?

Son konu "Primitive Enumerations and Enum Classes" başlığıdır (ekrandan, 01:45:00). Enum (sayım) tipi C'den bilinir, ama nesneye yönelik dillerde daha önemlidir: bir alanın değerinin enum olması büyük avantaj sağlar.

Bir nesneyi diğerlerinden ayıran bir tip alanı olduğunu düşünelim. Bu alanı tamsayı tanımlayıp küçük için 1, orta için 2, büyük için 4 gibi değerler koymak yerine bir enum tanımlanabilir. Hocanın sözlü örneği:

```java
enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE }

Size s = Size.MEDIUM;
```

Bu, aynı fikrin daha görsel, anlaşılır ve yeniden kullanılabilir hâlidir. <!-- BELİRSİZ: EXTRA_LARGE sabitinin adı altyazıda "extra, large" diye geçiyor; tam yazımı karede görülmedi. -->

### 7.2 Enum sınıfı ve Tariff örneği

Enum, bir sınıf yapısında hem alanlar hem metotlar barındırarak tanımlanabilir. UML'de `<<enum>>` stereotipiyle gösterilir. Önce sabitler (enumeration kısaltmaları) yazılır; parantez içindeki değerler, kurucuya benzeyen private ifadenin parametreleridir.

Slayttaki UML (ekrandan, 01:45:00):

```text
<<enum>> Tariff                                  1  +--------------+
NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40);  <-----| Subscription |
- quota, speed, fee : int                     1     +--------------+
- Tariff( quota, speed, fee : int )                        ^ 1
+ getQuota() : int                                         | 1
+ getSpeed() : int                                  +--------------+
+ getFee() : int                                    |    Person    |
                                                    +--------------+
```

Örnek internet tarifeleriyle ilgilidir: kota, hız (Mbps) ve ücret. Sabitlerin değerleri sırasıyla `quota, speed, fee` parametrelerine gider. Böylece enum yalnız 1, 2, 3 gibi değerleri değil, aynı anda bileşik bir veriyi temsil eder: hız ve fiyat birlikte sabitlenir.

Kod `public enum Tariff` ile başlar. İlk yazılan şey sabitlerdir, ör. ücretsiz internet tarifesi `NETFREE(0,4,60)`: kota 0, hız 4, ücret 60. Hoca ücretsiz tarifenin ücretinin 60 olmasının adla uyuşmadığını, adların doğru verilmediğini ve buna takılmamak gerektiğini söyledi. Ardından alanlar private tanımlanır ve kurucu da private'tır: kurucu dışarıdan çağrılmaz, onu yukarıdaki sabitler çağırır. Kurucu alanları atar; getter'lar da vardır.

> **Ek bilgi (derste anlatılmadı):** Slayttaki UML'ye göre enum kabaca şöyle yazılır:
> `public enum Tariff { NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40); private int quota, speed, fee; private Tariff(int quota, int speed, int fee) { this.quota = quota; this.speed = speed; this.fee = fee; } public int getQuota() { return quota; } ... }`. Enum kurucusu her zaman private'tır (ya da erişim belirteci yazılmaz); `public` yazılırsa derleme hatası olur.

### 7.3 Kullanım

`main` içinde bir tarife tanımlamak için `Tariff tarife4 = Tariff.NET4;` yazılır. Parametreler tek tek verilmez; `NET4` denince kotası 4, hızı 8, ücreti 30 olan tarife elde edilir. Bir `Person` sınıfı ve onun abonelik oluşturan bir `subscribe` metodu olduğunu düşünelim: bir kişi `tarife4` ile abone olur. Başka bir kişi farklı bir tarifeyle, ör. `Tariff.NET6` ile abone olabilir; onun parametreleri farklıdır. <!-- BELİRSİZ: subscribe çağrılarının bulunduğu kod karede görülmedi; altyazıda ikinci sabit "Net3" diye geçiyor, UML'de NET6 var. -->

Java kütüphanesindeki sınıfların çeşitli özellikleri için de enum'lar tanımlanmıştır. Mümkün olduğunca var olan enum'ları kullanmak, gerekirse yeni enum yazıp çağırmak etkili bir kullanımdır. `Person` ile `Subscription` arasındaki ilişki UML'de association olarak gösterilmiştir.

**Soru:** `tarife4` diye bir referans oluşturup metoda onu verdik; parantezin içine doğrudan `Tariff.NET4` yazabilir miyiz? **Cevap:** Evet. Örnekte biri önceden değişkene atanıp verilmiş, diğerinde enum sınıfının adı ve sabit doğrudan parantez içine yazılmıştır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:31:32): Üst sınıfta `abstract` tanımlanan `isSuitable` metodu alt sınıfta tanımlanırken başına yine `abstract` yazılır mı?

> **Çözüm:** Hayır. Alt sınıf metodu, üst sınıftaki prototipe uyacak şekilde gövdesiyle yazar; `abstract` sözcüğü kullanılmaz.

**Soru 2** (derste sözlü, 00:47:54): `Item anItem = new Toy("123445", "Işın Kılıcı", 10);` satırını gördüğünüzde `Item` ile `Toy` arasında nasıl bir ilişki vardır? (Hoca bunun sınavda çoktan seçmeli soru olarak sorulabileceğini söyledi.)

> **Çözüm:** `Toy`, `Item`'dan türetilmiş bir alt sınıftır; `Item` üst (parent) sınıf, `Toy` alt (child) sınıftır. Üst sınıf tipindeki bir değişkene alt sınıfın nesnesi atanabilir. `Item` soyut olduğu için `new Item(...)` yazılamaz, ama `Item` tipinde değişken tanımlanabilir.

**Soru 3** (derste sözlü, 00:52:02): `Lego Star Wars` (4 yaş üstü) oyuncağı 5 aylık çocuk için neden uygun değildir? Çocuğun yaşı kaç ay olursa uygun olur?

> **Çözüm:** `Toy.isSuitable` ay cinsinden yaşı 12'ye böler: $5/12 = 0$ (tamsayı bölmesi), $0 < 4$ olduğundan `false` döner. 47 ay için $47/12 = 3$, uygun değildir; 48 ve 49 ay için $48/12 = 49/12 = 4$, uygundur (hocanın denemelerine göre). Mama önlüğü (0–24 ay) 5 aylık çocuk için uygundur, 25 aylık için uygun değildir.

**Soru 4** (derste sözlü, 00:44:21): `getCapacity()` metodu dizideki o anki çocuk sayısını mı döndürür?

> **Çözüm:** Hayır. `children.length` dizinin oluşturulduğu boyutu, yani yuvanın kapasitesini döndürür. O anki çocuk sayısı `childCount` alanındadır. `setCapacity` metodunun `capacity > children.length` karşılaştırması da `length`'in kapasite anlamında kullanıldığını gösterir.

**Soru 5** (ekrandan, 01:30:00 ve 01:35:00): Araç vergisi gereksinimlerine (ticari ve kişisel araçların vergisi farklı; motosiklet, otomobil ve otobüs ticari; yalnız motosiklet ve otomobil kişisel; yalnız ticari araçların vergisi amortismana tabi) göre UML diyagramını çizip kodu yazınız. (Hoca bunu bir sınav sorusu gibi düşünmeyi önerdi.)

> **Çözüm (derste kısmen verildi):** İki arayüz tanımlanır: `CommercialVehicle` (`getPlate()`, `calculateAmortizedTax(double baseTax, int currentYear)`) ve `PersonalVehicle` (`getPlate()`, `calculateTax(double baseTax)`). `Motorcycle` ve `Car` iki arayüzü de (`implements CommercialVehicle, PersonalVehicle`), `Bus` yalnız `CommercialVehicle`'ı gerçekler. Ortak `getPlate()` sınıfta bir kez yazılır. `Bus` kodu 6.4'te verilmiştir; `Car.calculateTax` taban vergiyi motor hacmiyle çarpar. İstenirse ortak `getPlate()` bir üst `Vehicle` arayüzüne taşınıp iki arayüz ondan `extends` ile türetilebilir.

**Soru 6** (derste sözlü, 01:48:37): Enum değerini önce bir değişkene atamak yerine metodun parantezine doğrudan `Tariff.NET4` yazabilir miyiz?

> **Çözüm:** Evet. Enum sabiti zaten hazır bir nesnedir; `p.subscribe(Tariff.NET4)` gibi doğrudan verilebilir; örnekte biri değişken üzerinden, diğeri doğrudan sabit yazılarak verilmiştir.

## Dersin Toparlaması

Bu derste kalıtımın devamı olarak Java'da çoklu kalıtımın yerini tutan iki yapı işlendi. Soyut sınıf, nesnesi üretilmeyen ama alanları, kurucusu, normal metotları ve gövdesiz soyut metotları olabilen bir sınıftır; alt sınıflar `extends` ile türeyip soyut metotları gerçekler. `Item`–`Toy`–`Clothing` örneğinde aynı `isSuitable` metodunun her alt sınıfta farklı ölçütle çalıştığı görüldü; `Kindergarten` sınıfıyla dizi tabanlı ekleme, arama, en büyüğü bulma, kapasite büyütme ve silme işlemleri kodlandı. Arayüz ise sınıf değildir: yalnız metot prototipleri ve `public final static` alanlar içerir, kurucusu yoktur, `implements` ile gerçeklenir ve bir sınıf birden fazla arayüzü gerçekleyebilir. Araç vergisi örneği, gereksinimlerden arayüz tasarımına ve UML'den koda geçişi gösterdi.

Son olarak enum sınıfları görüldü: sabitler parametre alabilir, enum'un private kurucusu bu değerleri alanlara atar ve tek bir sabit bileşik bir veriyi temsil eder. Hoca, kalıtım, arayüz ve soyut sınıflarla planlanan konuların tamamlandığını, sonraki derste dosyalarla çalışma ve serileştirmeye (dosyaya yazma ve dosyadan okuma), ardından jenerik sınıflar, `ArrayList` ve `LinkedList` gibi yapılara geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
