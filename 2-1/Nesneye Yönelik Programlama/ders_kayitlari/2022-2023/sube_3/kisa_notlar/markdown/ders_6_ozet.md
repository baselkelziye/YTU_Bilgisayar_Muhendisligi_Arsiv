# Ders 6 Çalışma Özeti

## Genel Konular

- Çoklu kalıtım (multiple inheritance)
  - Bir sınıfın birden fazla üst sınıftan kalıtım almasıdır. Örnek: hem `Student` hem `Employee` özelliklerini taşıyan bir asistan öğrenci (`AssistantStudent`); `Student` ve `Employee` de ortak `Person` sınıfından türeyebilir.
  - Bazı nesneye yönelik diller çoklu kalıtımı destekler, Java desteklemez. Java'da bu ihtiyaç arayüzlerle (interface) karşılanır.
- Soyut sınıflar (abstract class)
  - `public abstract class` ile tanımlanır. Soyut sınıf yine bir **sınıftır**: alanları, normal metotları ve kurucusu olabilir.
  - Soyut sınıftan nesne (instance) üretilemez; `new` yalnız ondan türetilen somut alt sınıflar için kullanılır. Üst sınıfın nesnesine hiç ihtiyaç duyulmayacaksa ve alt sınıflar aynı isimli metodu farklı biçimde gerçekleyecekse soyut sınıf uygundur.
  - Soyut metot yalnız prototip olarak yazılır, gövdesi yoktur ve noktalı virgülle biter: `public abstract void print(Document doc);`. Alt sınıf bu metodu gövdesiyle yazmak zorundadır; alt sınıfta `abstract` kelimesi yazılmaz.
  - Soyut sınıftan türetme `extends` ile yapılır; UML'de kalıtım okuyla (içi boş üçgen, düz çizgi) gösterilir.
  - UML'de soyut sınıf adı italik yazılır ya da `<<Abstract>>` stereotipi eklenir. `<<...>>` gösterimine stereotip denir; soyut metodun yanına `{abstract}` yazılır (ekrandan, 00:15:00 ve 00:20:00).
- Slayt örneği: `PrintDriver` (ekrandan, 00:20:00)
  - `<<abstract>> PrintDriver`: `+ initSpooler()` (gövdeli normal metot), `+ print(Document) : {abstract}`. Alt sınıflar: `PCL6Driver` ve `PSDriver`, ikisi de `print(Document)` metodunu kendi yazdırma yöntemine göre gerçekler.
- Eclipse örneği: `nyp06` paketi (`Item`, `Toy`, `Clothing`, `Child`, `Kindergarten`, `Main`)
  - UML (ekrandan, 00:25:00): `<<Abstract>> Item` (`- barcode, description : String`; `+ Item(barcode, description : String)`, `+ getBarcode() : String`, `+ getDescription() : String`, `+ isSuitable(aChild : Child) : boolean {abstract}`); alt sınıflar `Toy` (`- minAgeLimit : int`) ve `Clothing` (`- minMonthLimit, maxMonthLimit : int`); `Item` ile `Child` arasında dependency (kesik ok); `KinderGarten` (1) ile `Child` (*) arasında association; `Child`: `- name : String {final}`, `- ageInMonths : int`.
  - `Item` soyut sınıfında `isSuitable` soyut metottur ve ayrıca `public static String getType()` vardır (ekrandan, 00:30:00).
  - `Toy.isSuitable`: çocuğun ay cinsinden yaşı 12'ye bölünüp yaş sınırıyla karşılaştırılır. `Clothing.isSuitable`: ay cinsinden yaş, en küçük ve en büyük ay sınırının arasında olmalıdır. <!-- BELİRSİZ: Toy ve Clothing kodu karelerde yok; karşılaştırma işaretleri altyazıdan kuruldu. -->
  - `Child` sınıfında `name` alanı `final` olduğu için setter'ı yoktur (ekrandan, 00:35:00).
  - `Kindergarten`: `Child[] children` dizisi ve `childCount` sayacı; `findChild`, `addChild`, `findOldestChild`, `getCapacity`, `setCapacity`, `removeChild` metotları (ekrandan, 00:40:00 ve 00:45:00).
- Arayüzler (interface)
  - Slayt: "Interfaces can be thought as abstract classes without members. If you wish, you may add "public final static" member fields only." ve "An interface is a named collection of methods." (ekrandan, 01:20:00).
  - `public interface Ad { ... }` ile tanımlanır, içinde yalnız metot prototipleri bulunur. Bir sınıf arayüzü `implements` ile gerçekler ve birden fazla arayüzü virgülle ayırarak gerçekleyebilir: `public class Person implements Customer, Supplier, Friend`.
  - UML'de `<<interface>>` stereotipiyle gösterilir; gerçekleme oku kesik çizgili ve ucu içi boş üçgendir.
  - Arayüz bir sınıf olmadığı için kurucusu yoktur.
  - Bir sınıf hem bir üst sınıftan kalıtım alıp hem arayüz gerçekleyebilir: önce `extends`, sonra `implements` yazılır.
  - Bir arayüz başka bir arayüzden `extends` ile türeyebilir; ortak metotlar (ör. `getPlate()`) üst arayüze taşınabilir.
- Arayüz tasarımı örneği: araç vergileri (ekrandan, 01:30:00, 01:35:00, 01:40:00)
  - Gereksinimler: ticari ve kişisel araçların vergilendirmesi farklıdır; motosiklet, otomobil ve otobüs ticari araç olarak, yalnız motosiklet ve otomobil kişisel araç olarak kaydedilebilir; yalnız ticari araçların vergisi amortismana tabidir.
  - `<<interface>> CommercialVehicle`: `getPlate() : String`, `calculateAmortizedTax(baseTax : double, currentYear : int) : double`. `<<interface>> PersonalVehicle`: `getPlate() : String`, `calculateTax(baseTax : double) : double`.
  - `Motorcycle` ve `Car` iki arayüzü de, `Bus` yalnız `CommercialVehicle`'ı gerçekler. İki arayüzde aynı prototiple bulunan `getPlate()` sınıfta tek bir kez yazılır.
  - `Bus.calculateAmortizedTax`: tonaja göre bir katsayı (1.0, 1.2, 1.4, 1.6) ve yaşa göre bir katsayı (`(currentYear - modelYear) * 0.05`, en çok 2.0) bulunur; sonuç `baseTax * ratioTonnage * ratioAge` olur (ekrandan, 01:40:00).
- Enum sınıfları
  - Bir nesnenin tipini `1, 2, 3` gibi tamsayılarla tutmak yerine `enum` kullanmak daha okunur ve yeniden kullanılabilirdir. Örnek: `enum Size { SMALL, MEDIUM, LARGE, EXTRA_LARGE }`, `Size s = Size.MEDIUM;` (derste sözlü).
  - Java'da enum bir sınıf gibi alanlar, private kurucu ve metotlar içerebilir; böylece tek bir sabit birden fazla değeri (bileşik veri) taşır.
  - Örnek UML (ekrandan, 01:45:00): `<<enum>> Tariff`: `NETFREE(0,4,60), NET4(4,8,30), NET6(6,8,40)`; `- quota, speed, fee : int`; `- Tariff(quota, speed, fee : int)`; `+ getQuota()`, `+ getSpeed()`, `+ getFee()`. `Tariff` ile `Subscription`, `Subscription` ile `Person` arasında 1-1 association vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Soyut sınıf bir sınıftır, arayüz sınıf değildir
  - Soyut sınıfın alanları ve kurucusu olabilir; arayüzün kurucusu yoktur ve yalnız `public final static` alanları olabilir. Hoca soyut sınıf ile arayüz farkının iş ve staj mülakatlarında sık sorulduğunu söyledi.
- Soyut sınıftan türetirken `extends`, arayüzden gerçeklerken `implements`
  - Sınavda kod yazarken en çok karıştırılan nokta budur. Soyut sınıfı kalıtım gibi düşünmek gerekir.
- Arayüzü gerçekleyen sınıf arayüzün bütün metotlarını gövdeli yazmak zorundadır
  - Arayüzde dört metot varsa sınıfta dördünün de kodu bulunmalıdır.
- Statik metot sınıf adıyla çağrılmalı
  - `anItem.getType()` çalışır ama Eclipse "The static method getType() from the type Item should be accessed in a static way" uyarısı verir; doğrusu `Item.getType()` (ekrandan, 00:50:00).
- Dizi alanını kurucuda ilklendirmek
  - `children = new Child[maxChild];` yazılmadan dizi kullanılamaz; dizi ya da liste alanları kurucuda mutlaka oluşturulmalıdır.
- Kalıtım "ağır" (heavy weight) bir ilişkidir
  - Slayt: "inheritance is a "heavy weight" relation that should be used only when it is absolutely necessary." (ekrandan, 01:25:00). Kalıtım gerçekten gerekiyorsa (alanlar da alt sınıflara geçecekse) kullanılmalı; mümkünse arayüz tercih edilmelidir.
- Sınav sorusu biçimi
  - Klasik soruda bir hikâye anlatılıp önce UML diyagramı, sonra kod istenebilir; ya da UML verilip kodu istenebilir. `Item anItem = new Toy(...)` gibi bir satırdan `Item`'ın üst, `Toy`'un alt sınıf olduğunun çıkarılması beklenir.

## Kısa Tekrar Notları

- Java çoklu kalıtımı desteklemez; bir sınıf birden fazla arayüz gerçekleyerek benzer bir yapı kurar.
- `abstract` sınıftan nesne üretilmez; soyut metotların gövdesi yoktur ve alt sınıfta `abstract` yazılmadan gerçeklenir.
- Soyut sınıfın kurucusu tanımlanabilir; alt sınıfın kurucusu onu `super(...)` ile çağırır.
- UML: `<<Abstract>>` ya da italik ad; soyut metotta `{abstract}`; arayüzde `<<interface>>` ve kesik çizgili gerçekleme oku.
- Arayüz: yalnız metot prototipleri ve `public final static` alanlar; kurucu yok; adlandırmada başa büyük `I` harfi koymak (ör. `ICustomer`) okunurluğu artırır.
- `class A extends B implements C, D` sırası: önce kalıtım, sonra gerçekleme.
- Arayüzden arayüze kalıtımda `extends` kullanılır.
- `equalsIgnoreCase` büyük/küçük harf farkını gözetmeden karşılaştırır.
- `array.length` dizinin boyutunu (kapasitesini) verir, dolu eleman sayısını değil; dolu eleman sayısı ayrı bir sayaçta tutulur.
- `enum` sabitleri parametre alabilir; enum kurucusu `private`'tır ve sabitler tanımlanırken çağrılır.

## Detaylı Açıklamalar

- `nyp06` örneğinde `Item` soyut sınıfı barkod ve açıklamayı tutar, ama bir ürünün çocuğa uygun olup olmadığına karar veren `isSuitable(Child)` metodunu soyut bırakır. Çünkü oyuncak için ölçüt yaş (`minAgeLimit`, üst sınırı yok), kıyafet için ölçüt aydır (`minMonthLimit`–`maxMonthLimit`). `Toy` ve `Clothing` kurucuları önce `super(barcode, description)` ile üst sınıfın alanlarını, sonra kendi alanlarını atar. Hoca, çocuğun yaşını ay olarak tutup bir setter ile güncellemenin gerçekte anlamsız olduğunu, doğrusunun doğum tarihini tutup yaşı ondan hesaplamak olduğunu belirtti; örnek sade tutulmak için böyle yazılmıştır.
- `Kindergarten` sınıfının kodu (ekrandan, 00:40:00 ve 00:45:00):

```java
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
    // removeChild: aranan çocuk bulunur, sonraki elemanlar birer sola kaydırılır,
    // silinen çocuk döndürülür; bulunamazsa null döner.
}
```

- `addChild` üç durumda `false` döner: yuva dolu, gelen çocuk `null`, ya da aynı isimde çocuk zaten kayıtlı. `findOldestChild` dizideki en büyük elemanı bulma algoritmasının aynısıdır: ilk eleman en büyük kabul edilir, sonrakilerle karşılaştırılır. `setCapacity` daha büyük yeni bir dizi oluşturup elemanları taşır. `removeChild` silinen elemandan sonrakileri birer sola kaydırır (8 elemanlı dizide 3. silinirse 4. üçüncünün, 5. dördüncünün yerine geçer). <!-- BELİRSİZ: removeChild'ın sayaç azaltma ve dönüş satırları karede görünmüyor. -->
- `Main`'de çalıştırılan senaryonun ekrandaki çıktısı (ekrandan, 00:55:00):

```text
Lego Star Wars oyuncalığı Ahmet Küçük için UYGUN DEĞİLDİR !!!
Mama Önlüğü kıyafeti Ahmet Küçük için UYGUNDUR !!!
Ahmet Küçük çocuk yuvasına BAŞARILI bir şekilde kaydoldu.
Ahmet Küçük çocuk yuvasına KAYDOLAMADI.
```

  - 5 aylık çocuk için 4 yaş sınırlı Lego uygun değildir, 0–24 ay mama önlüğü uygundur. Aynı çocuk ikinci kez eklenemez. Kapasitesi 2 olan yuvaya üçüncü çocuk eklenemez; `setCapacity(5)` sonrası eklenir ve en büyük çocuk 28 aylık olan bulunur. Bu senaryo ders sonrasında yeniden kurulup çalıştırıldı ve aynı çıktıyı verdi (`Toy`/`Clothing` gövdeleri altyazıdan kurularak).
- Araç vergisi örneğinde hoca amortismanı açıkladı: 120.000 TL'lik bir aracın amortisman süresi 12 ay ise aylık amortisman $120000/12 = 10000$ TL'dir; 6 ay sonra muhasebedeki değeri 60.000 TL olur. %10 vergiyle ilk ay 12.000, ikinci ay (değer 110.000) 11.000, üçüncü ay (değer 100.000) 10.000 TL vergi ödenir; süre dolunca vergi kalmaz. `Car.calculateTax` taban vergiyi motor hacmiyle çarpar. `Bus` sınıfının kodu:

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

  (ekrandan, 01:40:00; kurucunun son ataması karede kesik görünüyor.)
- `Tariff` enum'unda sabitlerin parantez içindeki değerleri sırasıyla `quota, speed, fee` parametreleri olarak private kurucuya gider. `Tariff tarife4 = Tariff.NET4;` ile kotası 4, hızı 8, ücreti 30 olan tarife tek seferde elde edilir; bir kişinin abonelik metoduna bu değişken ya da doğrudan `Tariff.NET6` gibi bir sabit verilebilir. Hoca `NETFREE(0,4,60)` sabitinin adının değerlerle uyumlu olmadığını, takılmamak gerektiğini söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
