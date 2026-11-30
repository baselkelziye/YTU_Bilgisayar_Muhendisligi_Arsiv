# Ders 11 Genişletilmiş Notu: Tür Dönüşümü, Date ve Calendar Sınıfları, File Sınıfı ve Serileştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tür dönüşümü (typecasting)
- 2. MarketShelf örneği: instanceof ve elle dönüşüm
- 3. Date ve Calendar sınıflarıyla tarih işlemleri
- 4. Denetimsiz dönüşüm ve ClassCastException
- 5. Tür dönüşümünün eleştirisi ve dönüşümsüz tasarım
- 6. Dosya işlemleri: istisnalar ve genel yaklaşım
- 7. File sınıfı: yollar, yol ayırıcı ve kurucular
- 8. File sınıfının metotları
- 9. Akışlarla giriş/çıkışa genel bakış
- 10. Serileştirme (serialization)
- 11. serialVersionUID ve sürümleme
- 12. Contact örneği: serileştirme
- 13. Geri okuma (deserialization)
- 14. Veri yapısını tek nesne olarak serileştirme
- 15. Metin dosyaları ve diğer akışlar
- Örnek Sorular

## 1. Tür dönüşümü (typecasting)

Tür dönüşümü, bir türü başka bir türe çevirmektir. Bazı dönüşümler otomatik ve güvenlidir, bazıları ise güvenli değildir. Hoca, güvenli olmayan durumlarda dönüşümden mümkün olduğunca kaçınılmasını ve otomatik, güvenli dönüşümün tercih edilmesini söyledi. Elle ve denetimle yapılan güvensiz dönüşümlerin çoğunda daha iyi bir tasarım düşünülebilir; yine de birkaç durumda dönüşüm zorunludur.

Kalıtım ve çok biçimlilikten hatırlanacağı gibi, üst sınıfın örneğinin beklendiği her yerde alt sınıfın bir örneği kullanılabilir. Bu tür açısından güvenlidir ve otomatik yapılır. Ters yön ise risklidir. Yapılabilir ama elle yapılır; Java terminolojisinde buna typecasting denir. Elle dönüşüm şu koşullardan biri sağlandığında yapılabilir:

- Arayüz türündeki bir referans, bir sınıf türüne çevrilebilir.
- Üst sınıf türündeki bir referans, gösterdiği nesne gerçekten o alt sınıftan ise alt sınıf türüne çevrilebilir.

## 2. MarketShelf örneği: instanceof ve elle dönüşüm

### 2.1 Tasarım

Örnek, slayttaki şu UML sınıf diyagramına dayanır (ekrandan, 00:20:00):

| Sınıf | Alanlar | Metotlar |
|---|---|---|
| `MarketShelf` | `- items : LinkedList<Item>` | `+ addItem( Item ) : boolean`, `+ doesExist( Item ) : boolean`, `+ printExpiredItems( )` |
| `«interface» Item` | — | — (notu: "some methods excluding expiration operations") |
| `Food` | `- expireDate : Date` | `+ Food( expireDate : Date )`, `+ getExpireDate( ) : Date`, `+ isExpired( ) : boolean` |
| `Electronics` | — | — (notu: "electronics do not expire") |

İlişkiler:

- `MarketShelf` → `Item`: yönlü ilişki, çokluk `1` — `*`.
- `Food` ve `Electronics`, `Item` arayüzünü gerçekler (kesikli çizgi, içi boş üçgen).

Bir markette rafta duran ürünler `items` adlı bağlı listede `Item` türünde tutulur. Rafta yiyecek ya da elektronik ürün olabilir. Elektronik ürünlerin son kullanma tarihi yoktur, yiyeceklerin vardır. Her `Food` nesnesinin `Date` türünde bir `expireDate` alanı vardır; bu tarih kurucuda verilir. `isExpired()` ürünün bugün itibarıyla süresi geçmişse `true` döndürür.

`Item` arayüzündeki metotlar arasında son kullanma tarihiyle ilgili bir metot yoktur. Bu yüzden süresi geçmiş ürünleri bulmak için önce bir elemanın gerçekten `Food` olup olmadığına bakılmalı, `Food` ise referans `Food` türüne çevrilmeli, ancak ondan sonra süre denetlenmelidir.

Hoca, jenerik sınıf desteği Java'ya gelmeden önce bu tür dönüşümün çok sık yapıldığını anlattı: jenerik listeler ve haritalar yokken veri yapısındaki her eleman en üst sınıf olan `Object` türünden saklanıyordu ve her eleman elle denetlenip gereken türe çevriliyordu. Hoca ayrıca bu örnekte "bir taşla iki kuş" vurulacağını, tür dönüşümüyle birlikte `Date` ve `Calendar` sınıflarıyla temel takvim işlemlerinin de öğrenileceğini söyledi.

### 2.2 Item, Electronics ve MarketShelf

Kod Eclipse'te gösterildi. `Item` arayüzünde hiç metot yoktur. Hoca, metotsuz bir arayüzün kuşku uyandırdığını, gerçek bir uygulamada en azından her ürünün bir barkodu olacağını ve arayüzde örneğin bir `getBarcode` metodu bulunacağını söyledi. Örnek, tür dönüşümüne ve tarihlere odaklanmak için bilerek sade tutulmuştur. `Electronics` sınıfında yalnız ne olduğunu söyleyen bir `toString` vardır.

`MarketShelf` sınıfının başı (ekrandan, 00:25:00):

```java
public class MarketShelf {
    private LinkedList<Item> items;

    public MarketShelf() {
        items = new LinkedList<Item>();
    }
    public boolean doesExist( Item anItem ) {
        for( Item item : items )
            if( item == anItem )
                return true;
        return false;
    }
    public boolean addItem( Item anItem ) {
        if( doesExist(anItem) )
            return false;
        items.add(anItem);
        return true;
    }
```

Hoca, genelde varsayılan olmayan kurucuların kullanıldığını, ama örneği sade tutmak için varsayılan kurucunun yazıldığını hatırlattı. `doesExist` yerine listenin `contains` metodu da doğrudan kullanılabilirdi. `addItem` önce ürünün listede olup olmadığına bakar; varsa ikinci kez eklemez ve `false` döner.

### 2.3 printExpiredItems: instanceof ile denetim ve dönüşüm

Burada belirli bir nesne aranmaz; listedeki her eleman tek tek denetlenir. Süresi geçmiş ürün yoksa "All items are fresh!" yazılır, varsa bu ileti yerine süresi geçmiş ürünler listelenir (ekrandan, 00:30:00):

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
    public void printAllItems( ) {
        System.out.println("All item(s): ");
        for( Item item : items ) {
            System.out.println(item);
        }
        if( items.size()==0 )
            System.out.println("There are no items!");
    }
```

`instanceof` bir metot değil, bir işleçtir. Metot olsaydı bir nesne referansı üzerinden ya da sınıfın statik metodu olarak çağrılırdı; burada ikisi de yoktur. IDE'de dilin anahtar sözcükleriyle aynı renkte görünür. Solunda bir nesne, sağında bir sınıf adı alır; nesne gerçekten o türdense `true`, değilse `false` döndürür. Elle ve güvensiz bir dönüşümden önce bu işleçle dönüşümün güvenli olup olmadığı denetlenir. `true` dönerse dönüşüm güvenlidir; aksi hâlde dönüşüm yapılmaz, çünkü yapmak tamamen yanlış olur.

Sonraki satırda `Item` arayüzü türündeki `item` referansı, sınıf adı parantez içine yazılarak `Food` türüne çevrilir. Bu gösterim, örneğin bir `int`'i `double`'a ya da `double`'ı `int`'e çevirirken kullanılan gösterimle aynıdır. Dönüşümden sonra bütün ifade bir parantez daha içine alınır; ancak o zaman elde doğru türde bir nesne referansı olur ve yalnız `Food` sınıfında tanımlı `isExpired()` çağrılabilir.

Dış parantez yazılmazsa önce `item.isExpired()` kısmı değerlendirilmeye çalışılır. `Item` arayüzünde `isExpired` metodu olmadığı için bu bir sözdizimi (derleme) hatasıdır. İstenen, önce dönüşümün yapılması, sonra metodun çağrılmasıdır; ek parantez bunun için gerekir.

`printAllItems` ise yiyecek ya da elektronik, süresi geçmiş ya da geçmemiş, bütün ürünleri listeler. Liste boşsa (boyutu sıfırsa) boş çıktı yerine "There are no items!" yazar.

## 3. Date ve Calendar sınıflarıyla tarih işlemleri

### 3.1 main metodu

Gerçek bir test için süresi geçmemiş bir yiyecek, süresi geçmiş bir yiyecek ve bir elektronik ürün yeterlidir. Her yiyeceğe bir son kullanma tarihi vermek için takvimde belirli bir günü gösteren `Date` nesneleri gerekir; bunları elde etmek için `Calendar` sınıfının yardımı alınır (ekrandan, 00:35:00):

```java
    public static void main( String[] args ) {
        MarketShelf shelf = new MarketShelf();
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH,1);
        Date future = cal.getTime();
        cal.set(Calendar.YEAR, 2010);
        cal.set(Calendar.MONTH, 0);      //0: January
        cal.set(Calendar.DATE, 13);
        Date past = cal.getTime();
        shelf.addItem( new Food(past) );
        shelf.addItem( new Food(future) );
        shelf.addItem( new Electronics() );
        shelf.printExpiredItems();
        shelf.printAllItems();
    }
```

`Calendar` sınıfı, veri yapılarıyla aynı `java.util` paketindedir. Bu yüzden `import java.util.*;` satırı hem veri yapılarını hem `Calendar` sınıfını içeri alır, ek bir `import` gerekmez.

46. satırdaki `Calendar.getInstance()`, `Calendar` sınıfının statik bir metodudur ve bir takvim nesnesi verir. Bir sınıf kendi türündeki nesneleri kurucu dışında bir yolla veriyorsa bu yönteme fabrika metodu (factory method) denir. Hoca bunun şu an çok önemli olmadığını, ama tasarım kalıplarını çalışanların fabrika kalıbında bu konuyu daha ayrıntılı bulabileceğini söyledi ve tasarım kalıplarını çalışmayı önerdi.

### 3.2 add, set ve getTime

46. satırda takvim, o satırın çalıştığı anın tarih ve saatini gösterir. `add` metodu takvime bir süre ekler. Hangi alana ekleneceği `Calendar` sınıfının sabitleriyle belirtilir; `Calendar.DAY_OF_MONTH` ayın gününü gösterir. Hoca örneği verdi: ders günü ayın 17'siydi; bir gün eklenince takvim ayın 18'ini gösterir. `getTime()` takvimden istenen anda bir `Date` nesnesi verir. Karşılaştırmalar `Date` nesneleriyle yapılır; `Calendar` nesnelerine yalnız `Date` elde etmek için ihtiyaç vardır. Böylece `future` her çalıştırmada çalıştırma anından tam bir gün sonrasını gösterir.

Geçmiş bir tarih için `add` ile ayın gününe `-1` eklenebilirdi, ama hoca daha fazla sabit ve kullanım göstermek için `set` metodunu kullandı. Yıl 2010'a, ay Ocak'a, gün 13'e ayarlanır. Ay sabiti sıfırdan başlar (0 = Ocak); hoca, saymaya sıfırdan başlamanın bir gelenek olduğunu ama burada bir tutarsızlık bulunduğunu, çünkü ayın gününün birden başladığını belirtti. Sonuç 13 Ocak 2010'dur.

### 3.3 Çıktı

Program çalıştırıldığında konsol çıktısı şöyleydi (ekrandan, 00:40:00):

```text
Expired item(s):
A food expiring at Wed Jan 13 14:41:00 TRT 2010
All item(s):
A food expiring at Wed Jan 13 14:41:00 TRT 2010
A food expiring at Thu May 18 14:41:00 TRT 2023
An electronic item
```

Geçmiş tarihin saati, programın çalıştığı saatle aynıdır; `set` çağrıları yalnız yılı, ayı ve günü değiştirmiştir. İkinci yiyecek tam bir gün sonrasını gösterir, süresi geçmemiştir. Kod bu not için yeniden çalıştırıldı; saat ve tarih çalıştırma anına göre değişir ama yapı aynıdır.

### 3.4 Food sınıfı ve before metodu

`Food` sınıfı `Item` arayüzünü gerçekler; son kullanma tarihini alan olarak tutar ve kurucuda alır. `getExpireDate` basittir; `isExpired` ise biraz daha akıllı olmalıdır. Yalnız şimdiki tarih ve saat isteniyorsa `Calendar` gerekmez: `Date` sınıfının varsayılan kurucusuyla oluşturulan nesne, kodun çalıştığı anın tarih ve saatini gösterir.

Süre denetimi için `Date` sınıfının `before` metodu kullanılır. Metodu çağrılan tarih, parametre olarak verilen tarihten önceyse (geçmişteyse) `true`, değilse `false` döner. Hoca önce `if-else` ile yazılmış hâli gösterdi, sonra bunu sadeleştirip doğrudan karşılaştırmanın sonucunu döndürdü ve aynı çalıştığını gösterdi. Anlatımdan kurulan hâli:

<!-- BELİRSİZ: Food.isExpired kodu karede görünmüyor; aşağıdaki iki hâl altyazıdaki anlatımdan kurulmuştur. -->

```java
public boolean isExpired() {
    Date today = new Date();
    if( expireDate.before(today) )
        return true;
    else
        return false;
}
// sadeleştirilmiş hâli
public boolean isExpired() {
    return expireDate.before(new Date());
}
```

Hoca bunu bir zaman çizgisi üzerinde de anlattı: zaman sağa doğru ilerler, ortada "bugün" vardır. Ürünün süresi geçmişse son kullanma tarihi bugünün solunda, geçmemişse sağında kalır. Dolayısıyla son kullanma tarihi bugünden önceyse ürünün süresi geçmiştir; bu yüzden `before` çağırmak yeterlidir. Hoca bunu dizgelerin `compareTo` metoduna benzetti.

## 4. Denetimsiz dönüşüm ve ClassCastException

Hoca, dönüşümün doğrudan yapılmaması, önce geçerliliğinin denetlenmesi gerektiğini yineledi; nesne gerçekten o türdense dönüşüm yapılır, aksi hâlde bir istisna alınır. Bunu göstermek için `printExpiredItems` içindeki `instanceof` denetimini sildi. Derleme hatası yoktur. Listedeki ilk iki eleman `Food` olduğu için sorun çıkmaz, ama üçüncü eleman `Electronics` olduğundan döngünün üçüncü turunda şu istisna fırlatılır: `java.lang.ClassCastException` (Electronics sınıfı Food sınıfına dönüştürülemez).

> **Hocanın vurgusu:** Elle tür dönüşümünden önceki tür denetimini (`instanceof`) unutmayın.

## 5. Tür dönüşümünün eleştirisi ve dönüşümsüz tasarım

Slayttaki eleştiri (ekrandan, 00:50:00):

- Tür dönüşümü "gerekli bir kötülüktür"; az kullanılmalıdır.
  - Java'da jenerik sınıfların bulunmadığı günlerde sık sık dönüşüm yapmak gerekiyordu.
  - Bugün dönüşüm esas olarak serileştirilmiş nesneleri geri okurken (bir sonraki konu) gerekir.
- Tasarımlar her zaman dönüşümsüz kurulabilir.
- Başka durumlarda soyut sınıflar ve çok biçimlilikten iyi yararlanılabilir; bu durumlarda üst sınıfın alt sınıflarla herhangi bir ilişki kurmasından kaçınılması önerilir.

Düzeltilmiş tasarımda `Item` arayüzü `+ getExpireDate( ) : Date` ve `+ isExpired( ) : boolean` metotlarını içerir; diyagramdaki notta arayüzün soyut bir sınıf da olabileceği yazar. `Food` sınıfında hiçbir şey değişmez. `Electronics` ise arayüzü gerçeklediğini bildirdiği için iki metodun gövdesini tanımlamak zorundadır.

- `isExpired()` her zaman `false` döner, çünkü elektronik ürünlerin süresi dolmaz.
- `getExpireDate()` için bugünden bir gün ya da bir yıl sonrası döndürülebilir. Hoca, müşteri ileride "son kullanma tarihine bir hafta kalan ürünler için uyarı" isterse bugüne çok yakın bir tarihin sorun çıkaracağını, bu yüzden bir yıl ya da on yıl sonrası gibi uzak bir tarih vermenin daha uygun olduğunu söyledi. Daha iyisi, `MarketShelf` içinde `getExpireDate` kullanılırken önce `isExpired` denetlenebilir.

Hoca bu sürümü canlı kodladı: `Item` arayüzüne `public Date getExpireDate();` ve `public boolean isExpired();` eklendi (`java.util.Date` içeri alındı). Bunun üzerine IDE, `Electronics` sınıfının arayüzü gerçeklemediğini bildirdi. `Electronics` sınıfına eklenenler, altyazıdaki anlatımdan kurulmuştur:

```java
public boolean isExpired() {
    return false;
}
public Date getExpireDate() {
    Calendar cal = Calendar.getInstance();
    cal.add(Calendar.YEAR, 1);   // bugünden bir yıl sonrası
    return cal.getTime();
}
```

<!-- BELİRSİZ: Electronics.getExpireDate kodu karede görünmüyor; anlatımdan ("MarketShelf'ten kopyala, YEAR'a bir ekle, getTime döndür") kurulmuştur. -->

Program yeniden çalıştırıldığında çıktı aynıydı: süresi geçmiş bir yiyecek, bütün ürünler listesinde süresi geçmiş ve geçmemiş birer yiyecek ile bir elektronik ürün. Derleme hatası yoktu.

> **Ek bilgi (derste anlatılmadı):** Bu düzeltmeden sonra `printExpiredItems` içinde `instanceof` ve dönüşüme gerek kalmaz; döngüde doğrudan `item.isExpired()` çağrılabilir, çünkü metot artık `Item` arayüzünün bir parçasıdır.

## 6. Dosya işlemleri: istisnalar ve genel yaklaşım

### 6.1 İlgili istisnalar

Dosyalarla çalışırken pek çok şey ters gidebilir, bu yüzden ilgili istisnalar bilinmelidir. Bunların çoğu `java.io` paketindedir; yalnız `SecurityException` `java.lang` paketindedir (ekrandan, 01:05:00):

| İstisna | Üst sınıf | Anlamı |
|---|---|---|
| `java.io.IOException` | — | Genel giriş/çıkış istisnası |
| `java.io.EOFException` | `IOException` | Dosyanın ya da akışın sonuna beklenmedik biçimde ulaşıldı |
| `java.io.FileNotFoundException` | `IOException` | İstenen dosya verilen yolda bulunamadı |
| `java.lang.SecurityException` | `java.lang.RuntimeException` | İstenen işlem güvenlik kısıtları yüzünden yapılamıyor |

`EOFException`, akışın sonuna gelinmişken hâlâ bayt okunmaya çalışıldığında ortaya çıkar. Çok biçimlilik sayesinde `IOException` yakalamak yeterlidir; `EOFException` için ayrı bir `catch` gerekmez. Bu istisna için ayrıca yapılacak bir şey varsa ayrı bir `catch` bloğu yazılır. `FileNotFoundException` için de aynısı geçerlidir; hocaya göre bunu ayrı yakalamak daha uygun olabilir, çünkü dosya yoksa kullanıcı daha anlamlı bir şey yapabilir. Şimdilik yalnız `IOException` yakalamak yeterlidir.

`SecurityException`, `RuntimeException`'dan türediği için denetlenmeyen (unchecked) bir istisnadır. Örneğin erişilmek istenen dosya gerçekten vardır (yani `FileNotFoundException` söz konusu değildir), ama programı çalıştıran kullanıcının o dosya üzerinde gerekli hakları yoktur. Bu durumda bilgisayarın yöneticisi o kullanıcıya gerekli dosya haklarını vermelidir.

### 6.2 Dosya işlemlerinin iki grubu

Java'da dosya işlemleri iki gruba ayrılır (ekrandan, 01:05:00):

- Dosya yönetimi: dosya ve klasör oluşturma, yeniden adlandırma, silme. `File` sınıfıyla yapılır.
- Giriş/çıkış işlemleri: asıl okuma ve yazma. Akışlarla (stream) yapılır.

Bu, C dilinin yaklaşımından farklıdır; Java bu iki sorumluluğu ayırır. Giriş/çıkış işlemleri yalnız dosyalarla değil, ağ soketleri (örneğin bir web sunucusundan bir sayfanın verisini okumak) ve konsol gibi başka kaynaklarla da yapılır; konsol giriş/çıkışı da aslında akışlarla yapılır. Bu yüzden giriş/çıkış işlemleri dosya işlemlerinden ayrılmış ve bütün bu kaynaklar için aynı biçimde kodlanmıştır. Bu yaklaşım nesneye yönelik paradigmanın doğasıyla uyumludur; en belirgin sakıncası ise artan karmaşıklıktır.

## 7. File sınıfı: yollar, yol ayırıcı ve kurucular

### 7.1 File nesnesi dosya da klasör de olabilir

Dosya yönetimi için `java.io` paketindeki `File` sınıfı kullanılır. Ek bir karmaşıklık, bir `File` nesnesinin hem bir klasörü hem gerçek bir dosyayı gösterebilmesidir; bu yüzden sınıfın adı biraz yanıltıcıdır. Hangisini gösterdiği `isFile()` metoduyla anlaşılır: dosyayı gösteriyorsa `true`, klasörü (dizini) gösteriyorsa `false` döner.

### 7.2 Tam yol ve göreli yol

En önemli kurucu, dosya adını bir dizge olarak alan kurucudur. Bu ad hem yolu hem dosya ya da klasörün adını içermelidir. Yol tam (full path) ya da göreli (relative path) olabilir. Hoca bunu Not Defteri'nde bir PDF dosyası üzerinden gösterdi (ekrandan, 01:15:00 ve 01:20:00). Kişisel klasör adları burada genel bir adla değiştirilmiştir:

```text
C:\...\BLM 2012 Nesneye Yonelik Programlama\Ders malzemesi\GUI-Swing-notes.pdf      (tam yol)
C:\...\BLM 2012 Nesneye Yonelik Programlama\  : Working directory of my app
Ders malzemesi\GUI-Swing-notes.pdf : relative path
```

Tam yolda son ayırıcıya kadar olan kısım dizinin tam yolu, sonrası dosya adıdır. Uygulama (ya da kaynak kodu) ders klasöründe çalışıyorsa, yani çalışma dizini orasıysa, aynı dosya `Ders malzemesi\GUI-Swing-notes.pdf` göreli yoluyla gösterilebilir. İki yaklaşım da kurucuya verilebilir.

Tam yol kullanmak taşınabilirliği bir ölçüde düşürür; örneğin Linux dağıtımlarında C sürücüsü diye bir şey yoktur. Yolun başına sürücü adı yazılmazsa, Windows'ta varsayılan disk, Linux'ta kök dosya sistemi kastedilmiş olur.

### 7.3 Yol ayırıcı

Klasör adlarını ve dosya adını ayıran karaktere yol ayırıcı (path separator) denir. Windows'un ayırıcısı `\`, Linux'unki `/`'dır. Ayırıcı koda gömülürse kod yalnız Windows'ta çalışır. Daha iyi kod için `File` sınıfının iki statik alanı vardır:

- `public static String separator`: ayırıcı dizge olarak gerekiyorsa.
- `public static char separatorChar`: ayırıcı karakter olarak gerekiyorsa.

Hoca, Windows'un yeni sürümlerinin Linux tipi `/` ayırıcıyı da kabul edebildiğini söyledi; Windows komut satırında `cd` bunu beğenmedi, ama Java uygulamalarında çalışabileceğini belirtti. Ders sonunda bunu denemediğini, çalıştığını hatırladığını ekledi.

<!-- BELİRSİZ: Hocanın komut satırı denemesinin ayrıntısı ve sonucu altyazıda net değil. -->

### 7.4 Diğer kurucular

- `File(String path, String name)`: yol ve dosya ya da klasör adı iki ayrı parametre olarak verilir.
- `File(File path, String name)`: ilk parametre içeren klasörü gösteren bir `File` nesnesi, ikinci parametre o klasöre göre dosya ya da klasör adıdır. Slayttaki açıklama: verilen adla, path parametresinin gösterdiği klasördeki dosya ya da klasörü temsil eder (ekrandan, 01:15:00).

Hoca ikinci kurucuyu şöyle gösterdi: önce üst klasör için bir `File` nesnesi oluşturulur, sonra ders notu dosyası bu nesneye göre adıyla verilir. Java dizgesinde `\` kaçış karakteri olduğu için (örneğin `\t` sekme, `\n` yeni satır) gerçek bir ters bölü yazmak için `\\` yazılır; bu yüzden yoldaki her ters bölü ikiye çıkarılır. Yazılan kodun yapısı (yol genel bir adla):

```java
File lectureRootFolder = new File("C:\\...\\BLM 2012 Nesneye Yonelik Programlama\\Ders malzemesi");
File lectureNotes = new File(lectureRootFolder, "GUI-Swing-notes.pdf");
```

<!-- BELİRSİZ: Değişken adları altyazıdan ("lecture root folder", "lecture notes") kurulmuştur; kod karede görünmüyor. -->

> **Ek bilgi (derste anlatılmadı):** `File.separator` ile taşınabilir bir yol örneğin `"Ders malzemesi" + File.separator + "GUI-Swing-notes.pdf"` biçiminde kurulabilir. Not için yapılan denemede Linux'ta `File.separator` ve `File.separatorChar` ikisi de `/` verdi.

## 8. File sınıfının metotları

Slayttaki liste (ekrandan, 01:25:00):

- `boolean exists( )`: dosyanın var olup olmadığını söyler.
- `boolean isFile( )`: bu `File` nesnesi bir dosyayı temsil ediyorsa `true`, klasörü temsil ediyorsa `false`.
- `File getParentFile( )`: dosyanın ya da klasörün bulunduğu dizini döndürür.
- `String getCanonicalPath( ) throws IOException`: dosyanın ya da klasörün, adı dahil tam yolunu döndürür.
- `boolean canRead( )`: bu uygulama dosyadan okuyabilir mi?
- `boolean canWrite( )`: bu uygulama dosyaya yazabilir mi?
- `boolean createNewFile( )`: dosyayı gerçekten oluşturur. Yalnız dosyalar için.
- `boolean mkdir( )`: klasörü gerçekten oluşturur. Yalnız klasörler için.
- `boolean mkdirs( )`: klasörü gerekli bütün üst klasörlerle birlikte oluşturur. Yalnız klasörler için.
- `boolean renameTo( File newName )`: dosyayı yeniden adlandırır.
- `boolean delete( )`: dosyayı siler.
- `boolean` dönüşler: işlem başarılıysa `true`.

Ayrıntılar:

- `getCanonicalPath` bir `IOException` fırlatabildiği için `try-catch` içinde kullanılmalıdır.
- `canRead` ve `canWrite`, uygulamayı çalıştıran kullanıcının dosya haklarını denetler.
- `mkdir` ile klasör oluşturmak için üst dizin var olmalıdır; bütün yol yoksa `mkdirs` kullanılır. İki metot da parametre almaz; önce klasör için bir `File` nesnesi oluşturulur.
- `renameTo` başarısız olabilir, örneğin aynı adda bir dosya ya da klasör zaten vardır. `delete` de kullanıcının hakkı yoksa `false` döndürebilir. Hoca, bu durumda bir istisna da çıkabileceğini, emin olmadığını söyledi.

Hoca dosya oluşturmayı göreli yolla gösterdi:

```java
File testFile = new File("test.txt");
// testFile.exists() burada false döner
testFile.createNewFile();   // sıfır baytlık dosya diskte oluşturulur
// testFile.exists() artık true döner
```

`test.txt` adında bir dosya yokken de böyle bir nesne oluşturulabilir; nesneyi oluşturmak dosyayı yaratmaz. Sıfır uzunluklu dosya `createNewFile()` ile oluşturulur. Not için yapılan denemede `exists()` önce `false`, `createNewFile()` sonrasında `true` döndü.

> **Hocanın vurgusu:** Bu metotları ezberlemeniz gerekmez; sorular daha çok akış işlemleriyle ilgili olacaktır. Ama alternatif kurucuları ve `exists` ile `isFile` metotlarını ezberleyin. Bunlar Java'nın dosya yaklaşımının iki temel inceliğini gösterir: (1) Bellekte bir `File` nesnesi tanımlanıp oluşturulabilir, ama dosya sisteminde ona karşılık gelen bir dosya ya da klasör olmayabilir. (2) `File` sınıfı hem dosyayı hem klasörü temsil edebilir. Gerisi sınavlar için önemli değildir.

## 9. Akışlarla giriş/çıkışa genel bakış

Java dilinde her giriş/çıkış kaynağı bir akış (stream) olarak temsil edilir: dosyalar, bilgisayar belleği (RAM), komut satırı, ağ bağlantısı vb.

- İkili (binary) dosyalar ve metin dosyaları ile çalışılabilir. Fark C dilindekiyle aynıdır: ikili giriş/çıkış hızlı ve verimlidir ama insan tarafından okunamaz; metin dosyası insan tarafından okunabilir ama yavaştır ve o kadar verimli değildir.
- Rastgele erişim (random access) ve sıralı erişim (sequential access) kipleri vardır. Disk dosyalarına rastgele erişilebilir; ağ paketleri ise rastgele erişilebilir değildir, yalnız sıralı okunur.
- Java'da akışlar birbirine zincirlenerek (chaining) farklı özellikler elde edilebilir.

Hoca bu derste metin ya da PDF dosyalarıyla örnek yapmak yerine, nesneleri bütün olarak bir akışa yazıp sonra geri okumayı sağlayan mekanizmanın, yani serileştirmenin (serialization) inceleneceğini söyledi. Serileştirme öğrenildikten sonra metin dosyaları ve diğer ikili dosyalarla çalışmak yalnızca uygun akış türünü seçmekten ibarettir; gerekli temel bilgi edinilmiş olur ve ayrıntılar herhangi bir API belgesinden ya da başka bir kaynaktan kolayca anlaşılır. Hoca Türkçe olarak da açıkladı: serileştirme bu derse, öğrencilerin "bütün veri yapılarını tek seferde yazmanın daha kolay bir yolu yok mu?" sorusu üzerine eklenmiş; konuyu gördükten sonra diğer dosya işlemlerini çok kolay yapacaksınız.

## 10. Serileştirme (serialization)

Slayttaki özet (ekrandan, 01:35:00):

- Serileştirme, çıkış işlemleridir.
  - Nesneleri bütün olarak diskteki bir dosyaya yazacağız.
  - Serileştirilecek nesnelerin sınıfları `java.io.Serializable` arayüzünü gerçeklemelidir.
  - `java.io.Serializable` arayüzünde hiç metot olmadığı için başka bir şey yapmanız gerekmez.
  - Serileştirme için `ObjectOutputStream` ve `FileOutputStream` nesneleri birbirine zincirlenir.
  - Birden fazla nesne aynı akışa gönderilebilir ve gönderilmelidir.
- `transient` anahtar sözcüğü
  - Bir sınıfın bir alanını serileştirmek istemiyorsanız onu `transient` olarak işaretleyin.
  - Alanı içeren sınıfın serileştirilmesi gerekiyor ama o alanın sınıfını `Serializable` yapamıyorsanız bunu yapmanız gerekir.

Serileştirme, nesnelerin bütün olarak bayt akışlarına dönüştürülmesidir; bu baytlar örneğin diskteki bir dosyaya yazılır. `Serializable` bir işaret (marker) arayüzüdür: derleyiciye ve sanal makineye bu sınıfların örneklerinin serileştirilebileceğini, bunun sağlanmasını ister. Hoca bunu Türkçe olarak "böyle bir istek anlamına geliyor, bir işaret" diye açıkladı.

Nesneleri dosyaya yazmak için `ObjectOutputStream`, herhangi bir dosya çıkışı için de `FileOutputStream` gerekir. `FileOutputStream` bir dosya akışı oluşturmanın temel işlevini verir; nesnelerle çalışmak için ise `ObjectOutputStream`'in ek metotları gerekir. Bu yüzden bir `ObjectOutputStream` nesnesi bir `FileOutputStream` nesnesine zincirlenir.

Birbiriyle ilişkili nesneler, yani aralarındaki bağlantı bir UML sınıf diyagramında gösterilebilecek nesneler varsa ve bu ilişkilerin geri okumadan sonra da sürmesi isteniyorsa, ilişkili bütün nesneler aynı akışa yazılmalıdır; aksi hâlde ilişkileri kopar.

Varsayılan davranış, bir nesnenin bütün alanlarını kaydetmektir. Belirli alanların serileştirilip diske yazılması istenmiyorsa bu alanlar `transient` ile işaretlenir. İkinci durum şudur: kaynak kodu elinizde olmayan, projeye yalnız `.class` dosyası olarak eklenmiş bir sınıf düşünün. Bu sınıf türünde alanlar içeren bir nesneyi kaydetmek istiyorsanız ve o sınıfı `Serializable` yapamıyorsanız, bu alanları `transient` olarak işaretlemeniz gerekir. Bunun dışında `transient` kullanmaya gerek yoktur.

## 11. serialVersionUID ve sürümleme

Örnekte arkadaşların ve diğer kişilerin adını, telefonunu ve e-postasını tutan bir `Contact` sınıfı kullanılır. Bir uygulamada bu nesneler oluşturulup diske kaydedilir, başka bir uygulamada geri yüklenir (deserialization). Sınıf (ekrandan, 01:40:00):

```java
package nyp12a;
public class Contact implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String name, phone, eMail;
    public Contact( String name ) { this.name = name; }
    public String getName( ) { return name; }
    public String getPhone( ) { return phone; }
    public void setPhone( String telefon ) {
        this.phone = telefon;     }
    public String getEMail( ) { return eMail; }
    public void setEMail( String mail ) { eMail = mail; }
    public String toString( ) {
        return name + " - " + phone + " - " + eMail;
    }
}
```

Serileştirilecek sınıfta yapılacak yalnız iki şey vardır. Birincisi zorunludur: `java.io.Serializable` arayüzü gerçeklenir. İkincisi isteğe bağlıdır ama yapılması daha iyidir, yoksa uyarı alınır: `long` türünde, `private`, `final` ve `static` bir `serialVersionUID` alanı eklenir. Değeri herhangi bir şey olabilir; IDE'ye rastgele bir `long` ürettirilebilir ya da örnekteki gibi 1 verilebilir. Sondaki büyük `L`, Java'da `long` türünü gösterir.

Slayttaki açıklama (ekrandan, 01:45:00):

- `private static final long serialVersionUID = 1L;`
- 1 yerine belirli bir sürüm numarası verilebilir ya da IDE'ye benzersiz bir tanımlayıcı ürettirilebilir.
- Bu alan yazılmazsa ilgili uyarı `@SuppressWarnings("serial")` ile gizlenebilir.
- Bu alan ne anlama gelir?
  - Nesneleri farklı kaynaklardan kaydeden ve yükleyen uygulamalar olacaktır.
  - Zamanla bu nesnelerin sınıflarının kaynak kodu da, söz konusu uygulamaların kaynak kodu da değişebilir.
  - Bütün bu sınıfların farklı sürümleri bir arada bulunabilir. Uyumsuzluklardan kaçınmak için bir sürümleme mekanizması gerekir.
  - Bu mekanizma, sınıflara farklı (ve muhtemelen artan) seri numaraları verilerek ve bu numara uygulamalarda denetlenerek gerçeklenir.

Hocanın örneği: yazılımın uzun ömürlü olduğunu düşünelim. Bu sürümde `Contact` sınıfında ad, telefon ve e-posta vardır. Sonraki bir sürümde kişinin sosyal medya sayfasına bağlantı eklenmeye karar verilir ve yeni sürümle yeni `Contact` dosyaları oluşturulur. Geriye dönük uyumluluk için, bir dosyayı diskten yüklemeden önce seri numarası denetlenmelidir. Örneğin eski sürümde 1, beşinci sürümde 5 kullanılmışsa ve geriye dönük uyumluluk için kod yazılmamışsa, en azından seri numarası denetlenir; beklenenden küçükse "Bu dosya yazılımımızın eski bir sürümünden, doğrudan açamıyoruz; isterseniz önce dönüştürme aracıyla dönüştürün" gibi bir ileti verilir. Elbette böyle bir dönüştürme aracının da yazılmış olması gerekir.

Sürümleme düşünülmüyorsa bu alan yazılmayabilir, ama o zaman sürekli uyarı alınır. Uyarılar IDE'den tamamen kapatılabilir, yalnız bu proje için proje ayarlarından kapatılabilir ya da yalnız belirli sınıflar için o sınıfların kaynak koduna `@SuppressWarnings("serial")` notu (annotation) yazılabilir. Hoca, notları birim testi konusunda gördüklerini, tekrar etmeyeceğini hatırlattı.

## 12. Contact örneği: serileştirme

`CreateContacts` uygulaması kullanıcının istediği sayıda kişi bilgisini alır. Bu ilk sürümde kişiler bir dizide tutulur; hoca ikinci sürümde bunun daha iyi yapılacağını söyledi. Kodun ilgili kısmı (ekrandan, 01:50:00 ve 01:55:00):

```java
        Scanner input = new Scanner( System.in );
        System.out.println("This program saves information of your " +
                " contacts to a file on your drive.");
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
            ObjectOutputStream yazici = new ObjectOutputStream(
                    new FileOutputStream( fileName ) );
            yazici.writeObject( contactCount );
            for( Contact aContact : contacts )
                yazici.writeObject( aContact );
            yazici.close();
            System.out.println("The information you have entered has "
                    + "been successfully saved in file " + fileName);
        }
        catch( IOException e ) {
            System.out.println("An exception has occured during writing to file.");
            e.printStackTrace();
        }
        input.close();
```

Her kişinin bilgisi alındıktan sonra bilgiler, Java projesinin çalışma dizininde oluşturulan `contacts.dat` dosyasına kaydedilir. Bunun için önce o dosyayı gösteren bir `FileOutputStream` gerekir; nesneleri bütün olarak yazabilmek için de bir `ObjectOutputStream` gerekir. `ObjectOutputStream` kurucusu bir akış bekler ve ona `FileOutputStream` nesnesi verilir. Hoca nesneye Türkçe `yazici` adını vermiştir. Ardından `writeObject` metodu nesnenin bütün bilgisini serileştirip dosyanın sonuna yazar. Kişi bilgilerinin asıl yazılması 28 ve 29. satırlarda yapılır.

Neden önce kişi sayısı yazılır? Akışlarda doğru çalışan bir dosya sonu algılaması yoktur. C dilinde yalnız kayıtları yazmak yeterliydi, çünkü bir `while` döngüsüyle dosya sonuna gelinmediği sürece okuma yapılabilir. Java teoride gerekli sınıf ve metotları verir, ama hocaya göre bunlar biraz hatalı çalışır. Bir dosyaya birden fazla nesne yazmanın en güvenli yolu, önce dosyada kaç nesne olduğunu, sonra nesnelerin kendisini yazmaktır. Yazma bitince akış kapatılır ve kullanıcıya bilgi verilir. Bu metotların çoğu `IOException` fırlatabildiği için istisna yakalanır, kullanıcıya bildirilir ve yığın izi yazdırılır; en sonda `Scanner` nesnesi kapatılır. Kodun sonundaki yorum, ödev olarak dizi kullanmadan yazmayı önerir (`//HW: Do not use an array`).

Hoca programı çalıştırıp üç kişi girdi; çıktı son satırda "The information you have entered has been successfully saved in file contacts.dat" oldu ve Türkçe karakterler sorunsuz kullanıldı (ekrandan, 01:55:00). Sonra proje klasöründe `contacts.dat` dosyasını, oluşturulma zamanıyla birlikte gösterdi.

### 12.1 Dosyanın içi ve autoboxing

Serileştirme ikili bir işlem olduğu için `contacts.dat` ikili bir dosyadır. Not Defteri ile açıldığında pek çok tanınmayan karakter görünür, ama bazı şeyler seçilebilir. İlk yazılan şey kişi sayısıdır. Serileştirme ve geri okuma ilkel türler için değil nesneler içindir; ama Java, serileştirilmek üzere olan bir ilkeli karşılık gelen sarmalayıcı nesnesine otomatik olarak çevirir. Dosyada `int` değil `java.lang.Integer` görünür.

Hoca bunu göstermek için `contactCount` değişkeninin türünü `Integer`'dan `int`'e çevirip programı yeniden çalıştırdı; dosyada yine `Integer` görüldü. Yani ilkel değer, `writeObject` tarafından otomatik olarak sarmalayıcısına dönüştürülmüştür. Önceki sürümde de `nextInt()` bir ilkel `int` döndürür, ama ilkel bir değer karşılık gelen sarmalayıcıya atanabilir; Java'nın yeni sürümlerinde bu otomatik yapılır ve buna autoboxing denir. Eski Java sürümlerinde bu dönüşümü elle yapmak gerekiyordu. Dosyada `Integer`'dan sonra `Contact` nesneleri yer alır; `email`, `name` ve `phone` alanlarının dizge olduğu anlaşılır ve dizge değerleri okunabilir.

## 13. Geri okuma (deserialization)

Slayttaki özet (ekrandan, 02:10:00):

- Geri okuma, giriş işlemleridir.
  - Nesneleri bütün olarak diskteki bir dosyadan okuyacağız.
  - Geri okuma için `ObjectInputStream` ve `FileInputStream` nesneleri birbirine zincirlenir.
  - Bir akıştan okunan nesneler `Object` sınıfının örnekleri olarak geldiği için tür dönüşümü gerekir.
    - "Type safety: Unchecked cast" uyarısı `@SuppressWarnings("unchecked")` ile gizlenebilir.
  - Bu nesneler bir dizide saklanacaksa kaç nesne olacağını bilmek gerekir.
    - Dinamik olarak büyüyebilen veri yapılarında bu sorunla karşılaşılmaz.

Geri okuma, örneğin bir dosyadan okuma demektir. `FileInputStream` dosyalardan yapılan her akış girişi için gereken temel sınıftır, ama tek başına nesne okuyamaz; `ObjectInputStream` türüyle zincirlenmelidir. Sonra `ObjectInputStream` nesnesinin `readObject` metodu kullanılır. Jenerik veri yapılarının aksine geri okuma ve akışlar jenerik değildir; `readObject` her seferinde `Object` döndürür, bu yüzden nesne gereken türe dönüştürülmelidir. Hoca, dönüşümün burada "oldukça güvenli" olduğunu ama Java'nın güçlü tipli bir dil olduğunu hatırlattı: biz önceki serileştirmede ilk nesnenin hep `Integer`, sonrakilerin hep `Contact` olduğunu biliriz, ama geri okuma kodu önceki işlemi bilemez. Bu yüzden önce denetlemek, sonra dönüştürmek gerekir; denetim yapılmak istenmiyorsa uyarı `@SuppressWarnings` notuyla gizlenebilir.

Önceki örnek bir diziyle yazılmıştı, ama nesneler ayrı ayrı kaydedilmişti; geri okurken dizide de tutulabilir, bir liste de oluşturulabilir. `ShowContacts` sınıfı (ekrandan, 02:15:00):

```java
package nyp12a;

import java.io.*;

public class ShowContacts {
  public static void main( String[] args ) {
    String fileName = "contacts.dat";
    try {
        ObjectInputStream reader = new ObjectInputStream(
                new FileInputStream( fileName ) );
        Integer contactCount = (Integer) reader.readObject();
        for( int i=0; i<contactCount; i++ ) {
            Contact aContact = (Contact)reader.readObject();
            System.out.println(aContact);
        }
        reader.close();
    }
    catch( IOException e ) {
        System.out.println("An exception has occured during file reading.");
        e.printStackTrace();
    }
    catch( ClassNotFoundException e ) {
        System.out.println("An exception has occured while processing read records.");
        e.printStackTrace();
    }
  }
}//Alternative: You could populate an array, too.
```

Kapatma işlemi dahil koddaki her şey dosya işlemleriyle ilgili olduğundan bütün işlemler bir `try-catch` bloğu içindedir. İlk okuma kişi sayısıdır, çünkü ilk serileştirilen şey oydu; `readObject` her zaman bir `Object` örneği döndürdüğü için `Integer`'a dönüştürülür. Sonra döngüde aynı biçimde kişiler okunur, `Contact` türüne dönüştürülür ve okunan nesneler bir diziye konmadan doğrudan `toString` ile konsola yazılır. Döngü bitince akış kapatılır.

Giriş/çıkış sorunu olursa `IOException` yakalanır. Ayrıca sanal makinenin dönüştürülecek sınıfları bulamama olasılığı vardır; bu yüzden `ClassNotFoundException` da yakalanmalıdır. Bu örnekte bu neredeyse imkânsızdır: `Integer` sınıfı `java.lang` paketindedir, `Contact` sınıfı da `ShowContacts` ile aynı projede ve pakettedir. Ama `ClassNotFoundException` denetlenen (checked) bir istisna olduğu için Java bu `catch` bloğunu zorunlu tutar. Hoca kendi yazdığı kodda bu istisnayla hiç karşılaşmadığını, ama üçüncü taraf kod kullanırken karşılaşılabileceğini, o durumda IDE'ye ya da komut satırına class path parametrelerinin eklenmesi gerekebileceğini söyledi. Program çalıştırıldığında Türkçe karakterler dahil bütün kişiler okunup konsola sorunsuz yazıldı.

### 13.1 Neden while döngüsü kullanılmıyor?

Slaytta belirtildiği gibi Java'da "dosya sonuna kadar oku" biçiminde bir `while` döngüsü güvenli değildir. Hocaya göre akışlardaki `hasNext` benzeri metot dilden kaldırılmıştır. Akıştaki kullanılabilir bayt sayısını teoride döndüren bir `available` metodu vardır, ama bu metot hatalıdır; hoca ders notlarını hazırlarken çok uğraştığını söyledi.

<!-- BELİRSİZ: Bu bölümde altyazıda uzun bir Whisper tekrarı var; hocanın available ile ilgili açıklamasının bir kısmı okunamıyor. -->

Hoca bununla daha fazla uğraşmak istemediğini, çünkü iki farklı çözüm olduğunu söyledi: birincisi önce eleman sayısını yazmak (yukarıdaki örnek), ikincisi bütün diziyi ya da bütün veri yapısını diske tek nesne olarak yazmak.

> **Ek bilgi (derste anlatılmadı):** Bir başka yaygın yol, `readObject` çağrısını döngüde yapıp akışın sonunda fırlatılan `EOFException`'ı yakalayarak döngüden çıkmaktır. Bu, istisnayı normal akış denetimi için kullandığından tartışmalı bir yöntemdir.

## 14. Veri yapısını tek nesne olarak serileştirme

### 14.1 Derin serileştirme

Java derin serileştirme (deep serialization) kullanır. Örneğin A sınıfının bir örneği serileştirilirken A'nın B türünde bir alanı varsa, B türü de serileştirilebilir olmalıdır; değilse bu tür alanlar `transient` ile işaretlenmelidir. Hoca, bu durumun bir veri yapısının içindeki elemanlar için de geçerli olduğunu, listedeki her `Contact` nesnesinin de serileştirileceğini anlattı.

### 14.2 LinkedList sürümü (nyp12b)

Hem serileştirme hem geri okuma birlikte değiştirilmelidir, çünkü ancak serileştirdiğiniz biçimde geri okuyabilirsiniz. `Contact` sınıfı aynı kalır. `CreateContacts` bu kez kişileri jenerik bir bağlı listede tutar (ekrandan, 02:20:00):

```java
package nyp12b;
import java.util.*;
import java.io.*;
public class CreateContacts {
    public static void main(String[] args) {
        LinkedList<Contact> contacts = new LinkedList<Contact>();
        Scanner input = new Scanner( System.in );
        System.out.println("This program saves information of your " +
                " contacts to a file on your drive.");
        System.out.print("How many contacts will you enter? ");
        int contactCount = input.nextInt( );
        input.nextLine( );
        for( int i = 0; i < contactCount; i++ ) {
            System.out.print("What is the name of the contact #"+(i+1)+"? ");
            Contact aContact = new Contact( input.nextLine() );
            System.out.print("What is the phone number of this contact? ");
            aContact.setPhone( input.nextLine() );
            System.out.print("What is the e-mail address of this contact? ");
            aContact.setEMail( input.nextLine() );
            contacts.add(aContact);
        }
```

Kaydederken yine bir `FileOutputStream` üzerinden `ObjectOutputStream` oluşturulur, ama tek bir `writeObject` deyimi vardır: bütün veri yapısı yazılır. Sonra akış kapatılır ve zorunlu `catch` bloğu gelir. Hoca, önceki dosyanın üzerine yazılmasın diye dosya adının değiştirilebileceğini, gerekli olmadığını ama iki biçimin birbiriyle kullanılamayacağını göstermek için faydalı olabileceğini belirtti. Program iki kişiyle çalıştırıldı; farklı Türkçe karakterler de denendi.

`ShowContacts` tarafında yalnız `LinkedList<Contact>` türünde tek bir nesne yazıldığı için okunan nesne bu türe dönüştürülür, sonra bir döngüyle veri yapısındaki her kişi yazdırılır, akış kapatılır ve gerekli `catch` blokları yazılır. Okuma tarafının iskeleti (anlatımdan ve slaytın devamından kurulmuştur):

```java
ObjectInputStream reader = new ObjectInputStream(
        new FileInputStream( fileName ) );
LinkedList<Contact> contacts = (LinkedList<Contact>) reader.readObject();
for( Contact aContact : contacts )
    System.out.println(aContact);
reader.close();
```

Bu satırdaki dönüşüm, derleyicinin "Type safety: Unchecked cast" uyarısını verdiği yerdir; uyarı `@SuppressWarnings("unchecked")` ile gizlenebilir. Program çalıştırıldığında bütün veri yapısı başarıyla geri okundu ve elemanları yazdırıldı.

<!-- BELİRSİZ: nyp12b ShowContacts kodunun tam metni karede görünmüyor; yukarıdaki iskelet anlatımdan kurulmuştur. -->

> **Hocanın vurgusu:** Elemanları zaten bir veri yapısında tutuyorsanız, önce eleman sayısını sonra elemanları tek tek yazmak yerine bütün veri yapısını serileştirin. Bu daha iyi, daha kolay, daha doğrudan ve daha verimli bir yoldur.

### 14.3 Dizi sürümü (nyp12c)

Üçüncü sürümde `Contact` sınıfında yine değişiklik yoktur. Kişiler yine bir diziye doldurulur, ama dosyaya yazılırken bütün dizi tek nesne olarak yazılır; jenerik bağlı liste sürümündeki gibi. Okuma tarafı da diziyi tek seferde geri okur ve sorunsuz gösterir.

Not için yapılan denemede iki kişilik bir dizi önce sayı + elemanlar biçiminde, sonra `LinkedList<Contact>` olarak tek nesne biçiminde yazılıp okundu; iki yolda da kişiler (`ad - telefon - e-posta` biçiminde, Türkçe karakterler dahil) doğru geri geldi.

### 14.4 İlişkili nesneler için ipucu

Hoca, farklı veri yapılarında duran farklı türde birden fazla nesneniz varsa serileştirirken ve geri okurken bunların hepsini aynı dosyaya yazmanızı önerdi; aksi hâlde aralarındaki ilişkiler kopar.

## 15. Metin dosyaları ve diğer akışlar

Slayttaki not (ekrandan, 02:25:00):

- Metin dosyalarıyla ya da başka kiplerde çalışmak için Core Java 8. baskının II. cildine ya da istediğiniz başka bir kitaba bakın.
- Giriş için `BufferedReader`, `FileReader` ile zincirlenebilir.
- Çıkış için `FileWriter` doğrudan kullanılabilir.
- Keşfetmeniz için daha başka ayrıntılar da vardır.

Hoca, kitabın basılı ve elektronik olarak kütüphanede bulunduğunu söyledi. Örneğin çıktı dosyasının sıkıştırılması isteniyorsa sıkıştırılmış akış sınıfları kullanılabilir; tam sınıf adından emin olmadığını, bunların Core Java'da ve başka kaynaklarda bulunabileceğini ekledi.

> **Ek bilgi (derste anlatılmadı):** Hocanın sıkıştırma için andığı sınıflar `java.util.zip` paketindedir; örneğin `GZIPOutputStream` ve `ZipOutputStream`, bir `FileOutputStream`'e zincirlenerek kullanılabilir.

### 15.1 Ders içinde geçen uygulama ipuçları

Derste öğrenci sorularına verilen cevaplarda şu teknik noktalar geçti:

- Grafik arayüzlü bağımsız (standalone) bir Java uygulaması için Swing kullanılabilir; JavaFX ya da üçüncü taraf GUI çatıları da kullanılabilir. NetBeans'in yerleşik bir GUI düzenleyicisi vardır; hoca, yıllar önce baktığında ürettiği kodun kendi zevkine göre yeterince temiz olmadığını söyledi.
- Uygulama bir `.jar` dosyasına paketlenmeli, tek çift tıklamayla çalışmalı, bağımlılık ya da sınıf yükleme sorunu olmamalıdır. Çalıştırılabilir jar oluşturma Core Java Cilt I'de anlatılır.
- En az Java 8 kullanılması önerildi; daha yeni sürümler de olur.
- Verileri saklamak için ayrı bir veritabanı sunucusu yerine metin ya da ikili dosya ya da serileştirme önerildi. MySQL gibi bir sunucu, çalıştıran bilgisayara ek yazılım kurulmasını gerektirir. Serileştirmeyle bütün nesneler, örneğin anahtarı bir kimlik, değeri bir nesne olan haritalar bütün olarak aynı dosyaya kaydedilebilir.
- Zamanlayıcı için tek bir zamanlayıcı da birden fazla zamanlayıcı da kullanılabilir; bunun için iş parçacıkları (thread) gerekebilir. Çoklu iş parçacığı konusu derste ileride işlenecektir.
- Kullanıcı bilgileri ve sonuçlar ayrı dosyalarda tutulabilir, ama aralarındaki ilişkinin korunması için birlikte (aynı dosyada) tutmak önerildi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): Aşağıdaki satırda `item`, `Item` arayüzü türünde bir referanstır. `isExpired()` yalnız `Food` sınıfında tanımlıdır. Dönüşüm ifadesindeki dış parantezler neden gereklidir, yazılmazsa ne olur?

```java
if( ((Food)item).isExpired() ) { ... }
```

> **Çözüm (derste verildi):** Dış parantez olmadan `(Food)item.isExpired()` yazılırsa önce `item.isExpired()` değerlendirilmeye çalışılır. `Item` arayüzünde `isExpired` olmadığı için derleme hatası çıkar. Dış parantez, önce dönüşümün yapılmasını, sonra `Food` sınıfının metodunun çağrılmasını sağlar.

**Soru 2** (derste gösterildi, 00:45:28): `printExpiredItems` içindeki `if( item instanceof Food )` satırı silinirse ve rafa sırasıyla iki `Food` ve bir `Electronics` nesnesi eklenmişse ne olur?

> **Çözüm (derste verildi):** Derleme hatası olmaz. İlk iki turda nesneler `Food` olduğu için sorun çıkmaz. Üçüncü turda `Electronics` nesnesi `Food`'a dönüştürülmeye çalışılır ve çalışma zamanında `java.lang.ClassCastException` fırlatılır (Electronics, Food'a dönüştürülemez). Not için yapılan denemede de aynı istisna alındı.

**Soru 3** (ekrandan, 00:40:00): Ders 17 Mayıs 2023, saat 14:41'de çalıştırılan `main` metodunun (Bölüm 3.1) çıktısı nedir?

> **Çözüm (derste verildi):** `future` bir gün sonrasını (18 Mayıs 2023), `past` ise aynı saatle 13 Ocak 2010'u gösterir. Çıktı: "Expired item(s):" altında yalnız 13 Ocak 2010 tarihli yiyecek; "All item(s):" altında 13 Ocak 2010 tarihli yiyecek, 18 Mayıs 2023 tarihli yiyecek ve "An electronic item". 13 Ocak 2010 bir çarşambadır (`Wed`); bu, not için yapılan denemede doğrulandı.

**Soru 4** (ekrandan, 00:50:00): `MarketShelf` tasarımı tür dönüşümü gerektirmeyecek biçimde nasıl değiştirilebilir?

> **Çözüm (derste verildi):** `getExpireDate() : Date` ve `isExpired() : boolean` metotları `Item` arayüzüne (ya da soyut bir üst sınıfa) taşınır. `Food` değişmez. `Electronics` bu metotları gerçekler: `isExpired()` hep `false` döner, `getExpireDate()` uzak bir tarih (örneğin bir yıl sonrası) döndürür. Böylece `MarketShelf` her elemana doğrudan `isExpired()` sorabilir.

**Soru 5** (derste sözlü, 01:27:30): `File testFile = new File("test.txt");` satırı çalıştırıldıktan sonra, dosya diskte yokken `testFile.exists()` ne döndürür? `testFile.createNewFile()` çağrısından sonra ne döndürür?

> **Çözüm (derste verildi):** İlkinde `false`, çünkü `File` nesnesi oluşturmak dosyayı diskte yaratmaz. `createNewFile()` sıfır baytlık dosyayı oluşturduktan sonra `true` döner.

## Dersin Toparlaması

Ders iki ana bölümden oluştu. İlk bölümde, üst sınıf ya da arayüz referansını alt sınıf referansına çeviren elle tür dönüşümü `MarketShelf` örneğiyle işlendi: dönüşümden önce `instanceof` ile denetim yapılmalı, dönüşüm ifadesi ek bir parantez içine alınmalıdır; denetim yapılmazsa `ClassCastException` alınır. Aynı örnekte `Calendar.getInstance()`, `add`, `set`, `getTime` ve `Date.before` ile tarih işlemleri gösterildi. Tür dönüşümünün "gerekli bir kötülük" olduğu, ortak metotlar arayüze taşınarak tasarımın dönüşümsüz kurulabileceği gösterildi.

İkinci bölümde Java'da dosya işlemlerine geçildi. Dosya yönetimi (`File` sınıfı; tam ve göreli yol, yol ayırıcı, kurucular, `exists`, `isFile` ve diğer metotlar) ile akışlarla giriş/çıkış birbirinden ayrıldı. Ardından serileştirme ve geri okuma `Contact` örneğiyle işlendi: `Serializable` işaret arayüzü, `serialVersionUID`, `transient`, `ObjectOutputStream`/`FileOutputStream` ve `ObjectInputStream`/`FileInputStream` zincirleri, geri okumada gereken tür dönüşümü ve `ClassNotFoundException`. Son olarak bütün bir veri yapısını ya da diziyi tek nesne olarak serileştirmenin daha kolay ve verimli olduğu gösterildi. Hoca, kalan derslerde çoklu iş parçacığı (multi-threading) gibi konuların işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
