# Ders 10 Genişletilmiş Notu: Dizi ile ArrayList Karşılaştırması, JUnit ile Birim Testi, HashMap ve Autoboxing

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bire-Çok İlişkide Dizi ile ArrayList Karşılaştırması
- 2. JUnit ile Otomatik Birim Testi
- 3. Testleri Bölmek ya da Birleştirmek
- 4. Map Veri Yapısı
- 5. Ders Örneğinin HashMap ile Yazılması
- 6. Anahtar Olarak İlkel Türler ve Autoboxing
- 7. Temel Veri Yapılarının Özeti
- Örnek Sorular

## 1. Bire-Çok İlişkide Dizi ile ArrayList Karşılaştırması

Ders, bir önceki derste anlatılan jenerik sınıfların ve onların bir gerçeklemesi olan bağlı liste yapılarının devamı olarak başladı. Önceki derste bir ders (`Course`) ile öğrenci (`Student`) nesneleri arasında bire-çok ilişki kodlanmıştı ve öğrenciler bir `ArrayList` içinde tutuluyordu. Bu derste aynı tasarımın sıradan bir diziyle (`Student[]`) yazılmış sürümü ile liste sürümü yan yana konarak farklar incelendi. `nyp10a` paketinde liste sürümü, `nyp10x` paketinde dizi sürümü vardır (ekrandan, 00:15:00).

### 1.1 Eclipse'te iki sınıfı karşılaştırmak

İki sınıfı karşılaştırmak için Eclipse'in paket gezgininde Ctrl tuşuna basılı tutarak iki dosya seçilir, birine sağ tıklanır ve "Compare With > Each Other" seçilir. Eclipse iki dosyayı yan yana açar ve farklı satırları renkli işaretler. Hoca, bazı farkların gerçekte yalnız boşluk ya da sekme farkı olduğunu, aracın bunları da işaretlediğini belirtti.

> **Ders sonrası not:** Hoca bir anda "solda ArrayList, sağda da ArrayList gerçeklemesi var" dedi; ekranda soldaki dosya `ArrayList`, sağdaki dosya sıradan dizi kullanan sürümdür (ekrandan, 00:15:00).

### 1.2 Üye alanlar ve kurucu

Dizi sürümünde fazladan bir üye alan vardır: `studentCount`. Sıradan dizi kullanıldığında son elemanın nereye ekleneceğini izlemek için böyle bir sayaç tutmak gerekir. Liste ya da map kullanıldığında bu tür bir indis referansına gerek kalmaz; bu alan liste sürümünde tamamen ortadan kalkar.

Ekrandaki iki sürümün başlangıcı (ekrandan, 00:15:00):

```java
// nyp10a: ArrayList sürümü
public class Course {
    private String code; private String name; private int capacity;
    private ArrayList<Student> students;

    public Course(String code, String name, int capacity) {
        this.code = code; this.name = name; this.capacity = capacity;
        students = new ArrayList<Student>();
    }
    ...
    public int getStudentCount() {
        return students.size();
    }
```

```java
// nyp10x: dizi sürümü
public class Course {
    private String code; private String name; private int capacity;
    private Student[] students;
    // ayrıca: private int studentCount;
    public Course(String code, String name, int capacity) {
        this.code = code; this.name = name; this.capacity = capacity;
        students = new Student[capacity]; studentCount = 0;
    }
    ...
    public int getStudentCount() { return studentCount; }
```

<!-- BELİRSİZ: Dizi sürümünde studentCount alanının bildirildiği satırın tamamı karede kesik görünüyor; alanın varlığı hem anlatımdan hem kurucudaki "studentCount = 0" atamasından anlaşılıyor. -->

Kurucularda listeyle dizinin ilklenmesi elbette farklıdır. `getStudentCount()` metodunda da fark vardır: liste sürümünde bu iş `ArrayList` nesnesine devredilir (`students.size()`), dizi sürümünde ise tutulan sayaç döndürülür.

### 1.3 Öğrenci ekleme

Liste sürümünde ekleme tek bir deyimle yapılır: `students.add(aStudent);`. Dizi sürümünde biraz daha fazla iş vardır (ekrandan, 00:15:00):

```java
public boolean addStudent( Student aStudent ) {
    if( studentCount == capacity || findStudent(aStudent.getNumber()) != null )
        return false;
    students[studentCount] = aStudent;
    studentCount++;
    return true;
}
```

<!-- BELİRSİZ: İf koşulunun satır sonu karede kesik; "findStudent(aStudent...) != null" biçimi liste sürümüyle aynı varsayıldı. -->

### 1.4 Öğrenci arama

`findStudent` metodu iki sürümde de sıralı aramadır (sequential search). Elemanlar baştan sona tek tek dolaşılıp numarası aranan numarayla karşılaştırılır. Bu açıdan iki sürümün birbirine bir üstünlüğü yoktur.

### 1.5 Kapasiteyi artırma

Asıl büyük fark kapasite artırmada ortaya çıkar. İki sürüm de önce bir tutarlılık denetimi yapar: yeni kapasite eskisinden büyük değilse metottan dönülür. Sonrası farklıdır (ekrandan, 00:20:00):

```java
// ArrayList sürümü
public void increaseCapacity( int newCapacity ) {
    if( newCapacity <= capacity )
        return;
    capacity = newCapacity;
}
```

```java
// dizi sürümü
public void increaseCapacity( int newCapacity ) {
    if( newCapacity <= capacity )
        return;
    Student[ ] geciciDizi = new Student[ newCapacity ];
    for( int i = 0; i < studentCount; i++ )
        geciciDizi[i] = students[i];
    students = geciciDizi;
    capacity = newCapacity;
}
```

Liste sürümünde yalnız yeni kapasite atanır, çünkü buradaki `capacity` veri yapısının gerçek kapasitesi değil, iş mantığına göre dersin mantıksal kapasitesidir. Sıradan dizi kullanıldığında ise iş mantığı ile veri yapısı birbirinden ayrılamaz hale gelir. Diziyi büyütmek için daha büyük bir dizi bildirilir, eski dizinin bütün elemanları bu yeni diziye kopyalanır, sonra dizi referansı değiştirilir. Bu çok iştir. Liste kullanıldığında veri yapısını büyütmek için hiçbir şey yapmak gerekmez.

### 1.6 Sınıf listesini yazdırma ve null denetimi

Bütün öğrencileri listelerken liste sürümünde for-each döngüsü güvenle kullanılabilir. Dizi sürümünde for-each kullanılacaksa her elemanın `null` olup olmadığı da denetlenmelidir (ekrandan, 00:20:00):

```java
public void showClassList( ) {
    System.out.println("Class List of "+code+" "+name);
    System.out.println("Student#  Name, Surname");
    System.out.println("--------  ----------------------------");
    for( Student aStudent : students )
        if( aStudent != null )   // dizi gerçeklemesinde ...
            System.out.println(aStudent.getNumber()+" "+ ...);
}
```

Bunun nedeni dizinin gerçek uzunluğu ile içindeki eleman sayısının farklı olmasıdır; doldurulmamış hücreler `null`dır. Diğer yol, klasik `for` döngüsünü dizinin uzunluğuna kadar değil eleman sayısına (`studentCount`) kadar saymaktır. Hoca, Java'nın for-each döngüsünü ilk `null` elemanda durduracak bir iyileştirme yapmamasını merak ettiğini, ama bazı durumlarda döngünün devam etmesinin de gerekebileceğini, bu yüzden davranışın böyle bırakıldığını düşündüğünü söyledi. Önemli olan bunun farkında olmaktır.

### 1.7 Karşılaştırmanın sonucu

Hoca burada yalnız kodlama kolaylığına odaklandığını belirtti. Kodlama kolaylığı açısından veri yapısı kullanan gerçeklemelerin ek üstünlükleri vardır: sayaç tutmak, kapasite artırırken kopyalamak ve `null` denetimi yapmak gerekmez.

<!-- BELİRSİZ: Hoca 00:20:49 civarında başarım ve bellek yönetimi açısından da bir şey söylüyor; altyazıda "there are no performance advantages" diye geçiyor ama bağlamdan "ayrıca başarım avantajları da vardır" demek istediği de düşünülebilir. -->

## 2. JUnit ile Otomatik Birim Testi

Ardından aynı `Course` sınıfı için yazılmış JUnit testleri incelendi. Test sınıfı JUnit 4 ile uyumludur. Hoca, önceki hafta bir ayrıntıyı unutmuş olabileceğini, JUnit'in doğrulama metotlarını kullanmak için statik içe aktarma deyiminin zorunlu olduğunu vurguladı.

### 2.1 Test sınıfının başı ve setUp metodu

Ekrandaki test sınıfı (ekrandan, 00:25:00; örnekteki kişi adları ve numaralar genel adlarla değiştirildi):

```java
import static org.junit.Assert.*;
import org.junit.*;

public class AutomatedTestEvaluation {
    private Course oop;
    private Student ogr1, ogr2, ogr3, ogr4;

    @Before
    public void setUp() throws Exception {
        oop = new Course("<ders kodu>", "Obj. Or. Prog.", 3);
        ogr1 = new Student("<numara1>", "<ad soyad 1>");
        ogr3 = new Student("<numara3>", "<ad soyad 3>");
        ogr2 = new Student("<numara2>", "<ad soyad 2>");
        ogr4 = new Student("<numara4>", "<ad soyad 4>");
    }

    public void populateCourse( ) throws Exception {
        setUp();
        oop.addStudent(ogr1);
        oop.addStudent(ogr2);
        oop.addStudent(ogr3);
    }
```

Bu sınıfla ilgili hocanın açıklamaları şunlardır:

- Sınıf adının "test" ile başlaması gerekmez; ama amacını daha iyi anlatmak için adında "Test" geçmektedir.
- `setUp` metodunun adının `setUp` olması gerekmez; önemli olan `@Before` notasyonudur. Bu metot her test metodundan önce yeniden çalışır.
- `setUp` metodunun imzası `throws Exception` içerir. Ders ya da öğrenci sınıfı aslında hiç istisna fırlatmasa da bu imza JUnit çerçevesinin bir gereğidir.
- Dersin kapasitesi 3'tür; dördüncü öğrenci kapasite testinde kullanılır.

Bazı testlerde boş bir ders, bazılarında ise öğrencisi olan bir ders gerekir. `setUp` metodu ise yalnız tek bir biçimde yazılabilir. Bu yüzden öğrencisi olan bir ders gereken testlerde çağrılmak üzere ayrı bir `populateCourse()` metodu yazılmıştır. Bu metot `@Test` ile işaretli değildir, dolayısıyla JUnit onu test olarak çalıştırmaz.

### 2.2 İlk test: boş derse öğrenci ekleme

```java
@Test
public void testAddingFirstStudent() {
    assertTrue(oop.addStudent(ogr1));
}
```

(ekrandan, 00:30:00)

Test metodu `@Test` notasyonuyla işaretlenir. Metot adının "test" ile başlaması da zorunlu değildir; gereken notasyondur. Notasyonlar büyük-küçük harfe duyarlıdır.

Boş bir derse ilk öğrenciyi eklemek başarılı olmalıdır, yani `addStudent` `true` döndürmelidir. Bu yüzden `assertTrue` kullanılır. İşlem başarılıysa test geçer, değilse başarısız olur.

Hoca bunu elle yazılmış test sınıfıyla (`ManualTestEvaluation`) karşılaştırdı (ekrandan, 00:50:00):

```java
public static void main(String[] args) {
    Course oop = new Course("<ders kodu>", "Obj. Or. Prog.", 3);
    Student ogr1 = new Student("<numara1>", "<ad soyad 1>");
    if( !oop.addStudent(ogr1) )
        System.out.println("Problem #1");
    boolean result;
    result = oop.addStudent(ogr1);
    if( result == true )
        System.out.println("Problem #2");
    ...
}
```

Elle testte genellikle yalnız başarısızlık raporlanır, başarılı durumda hiçbir şey yapılmaz. Birim testinde ise genellikle geçen durum, yani beklenen sonuç düşünülür ve yazılır. Test geçmezse JUnit başarısızlığı kendisi raporlar. Hoca bunun benimsenmesi gereken düşünme biçimi olduğunu söyledi.

### 2.3 İkinci test: aynı öğrenciyi iki kez ekleme

```java
@Test
public void testAddingSameStudentTwice() {
    oop.addStudent(ogr1);
    assertFalse(oop.addStudent(ogr1));
}
```

(ekrandan, 00:30:00)

Aynı öğrenci derse iki kez eklenememelidir. İlk satırdaki ekleme başarılı olmalıdır; bu önceki testte zaten denetlenmektedir. Hoca, ilk test başarısız olursa diğer testlerin sonuçlarıyla o anda ilgilenmediğini, önce ilk testi düzeltip sonra diğerlerine baktığını söyledi. İkinci ekleme `false` döndürmelidir; bu yüzden `assertFalse` kullanılır. Sonuç `false` ise test geçer.

Burada hoca öğrencilere hatırlattı: `setUp` her testten önce yeniden çalıştığı için ders nesnesi her testte sıfırdan ilklenir. Bu yüzden bir testte derse eklenen öğrenci diğer testlerde görünmez.

### 2.4 Üçüncü test: kapasite doluyken ekleme

```java
@Test
public void testAddingStudentWhenCapacityIsFull() throws Exception {
    populateCourse();
    assertFalse(oop.addStudent(ogr4));
}
```

(ekrandan, 00:35:00)

Bu testte önce `populateCourse()` çağrılarak ders kapasitesi kadar (3) öğrenciyle doldurulur. Sonra dördüncü öğrenci eklenmeye çalışılır. Ekleme, öğrenci tekrarı yüzünden değil kapasite yüzünden başarısız olmalıdır: `setUp` metodunda derse hiç öğrenci eklenmez, `populateCourse` metodunda da dördüncü öğrenci eklenmez. Öğrenci dersi almak istese de kapasite dolu olduğu için eklenmemelidir; `addStudent` `false` döndürür ve `assertFalse` testi geçirir.

### 2.5 Dördüncü test: kayıtlı öğrenciyi bulma

```java
@Test
public void testFindingStudents() throws Exception {
    populateCourse();
    assertEquals(oop.findStudent("<numara3>"), ogr3);
    assertNotNull(oop.findStudent(ogr3.getNumber()));
}
```

(ekrandan, 00:35:00)

Bu testte de dolu bir ders gerekir. Testte iki doğrulama vardır: birincisinde numara elle yazılır ve bulunan nesnenin beklenen nesneyle aynı olduğu `assertEquals` ile denetlenir; ikincisinde numara nesnenin `getNumber()` metodundan alınır ve sonucun `null` olmadığı `assertNotNull` ile denetlenir. Hoca genelde test başına bir doğrulama kullanmayı tercih ettiğini, ama isteyenin başka türlü yapabileceğini söyledi. Bu testin ikiye bölünmesi Bölüm 3'te anlatılmıştır.

> **Ek bilgi (derste anlatılmadı):** JUnit 4'te `assertEquals` metodunun imzası `assertEquals(beklenen, gerçek)` biçimindedir. Ekrandaki kodda argümanlar ters sırada yazılmıştır; test sonucu değişmez, ama test başarısız olursa hata mesajındaki "expected" ve "actual" değerleri yer değiştirmiş görünür.

### 2.6 Beşinci test: kapasiteyi artırıp ekleme

```java
@Test
public void testIncreasingCapacityAndAddingNewStudent() throws Exception {
    populateCourse();
    oop.increaseCapacity(4);
    assertTrue(oop.addStudent(ogr4));
}
```

(ekrandan, 00:35:00)

Ders doldurulur, kapasite 3'ten 4'e çıkarılır ve artık yeni öğrenci eklenebilmelidir; dönüş `true` olmalıdır, bu yüzden `assertTrue` kullanılır. Hoca, test sırasının elle yazılan test sınıfındaki sırayla paralel olduğunu belirtti.

### 2.7 populateCourse içindeki setUp çağrısı

Hoca önce şu yorumu yaptı: `populateCourse` içinde `setUp` çağrıldığı için dolu ders gereken testlerde `setUp` iki kez çalışır. Bir yol dersi `setUp` içinde doldurmaktır, ama o zaman boş ders gereken testlerde öğrencileri yeniden çıkarmak gerekir. Hoca bunu tercih etmediğini, çünkü bir şeyi yapıp geri almanın, temiz bir başlangıçtan denemekle aynı olmadığını söyledi. Ek hazırlık gereken testlerde bu hazırlık test başında bir yardımcı metot çağrısıyla yapılabilir. Bu küçük fazlalık, otomatik test aracının üstünlükleri karşısında kabul edilebilir bir bedel olarak sunuldu.

Hemen ardından hoca, `populateCourse` metodunun yalnız test metotlarının içinden çağrıldığını ve `setUp` zaten her testten önce çalıştığı için `populateCourse` içinde `setUp` çağrısına gerek olmadığını fark etti. Önce testler bu haliyle çalıştırıldı, sonra `setUp()` satırı kaldırıldı ve testler yeniden çalıştırıldı; iki durumda da bütün testler geçti.

### 2.8 Testleri çalıştırmak

Test sınıfı Eclipse'te sağ tıklanıp "Run As > JUnit Test" ile çalıştırılır. Sonuç penceresinde "Runs: 5/5, Errors: 0, Failures: 0" görünür ve çubuk yeşildir; beş testin hepsi başarılıdır (ekrandan, 00:40:00). Hoca, `testFindingStudents` içinde iki doğrulama olmasına rağmen bunun tek bir test sayıldığını hatırlattı.

## 3. Testleri Bölmek ya da Birleştirmek

### 3.1 İki doğrulamalı testi ikiye bölmek

Hoca `testFindingStudents` testinin nasıl ikiye bölünebileceğini bir metin düzenleyicide gösterdi (ekrandan, 00:45:00):

```java
@Test
public void testFindingStudentsWithDirectID() throws Exception {
    populateCourse();
    assertEquals(oop.findStudent("<numara3>"), ogr3);
}

@Test
public void testFindingStudentsWithGeterMethod() throws Exception {
    populateCourse();
    assertNotNull(oop.findStudent(ogr3.getNumber()));
}
```

Birinci test numarayı doğrudan elle yazarak, ikincisi numarayı nesnenin getter metodundan alarak arar. Belki biri geçer, biri başarısız olur; bu yüzden ikiye bölmek daha iyidir. Ama iki test birbirine çok benzediği için birleşik tutmak da tercih edilebilir.

### 3.2 İki testi tek testte birleştirmek

Hoca ilk iki testin öğrenciyi gereksiz yere iki kez eklediğine dikkat çekti: birinci testte ilk öğrenci boş derse eklenir; ikinci testte yeni bir ders ve öğrenci oluşturulur, öğrenci yine eklenir, sonra ikinci kez eklenmeye çalışılır. Aynı nesnenin aynı veri yapısına eklenmesi çok hızlı bir işlemdir ve bunun bir cezası yoktur; bu yüzden bu sakınca önemsizdir. Yine de istenirse iki test birleştirilebilir (ekrandan, 00:45:00):

```java
@Test
public void testAddingStudentOnceAndTwice() {
    assertTrue(oop.addStudent(ogr1));
    assertFalse(oop.addStudent(ogr1));
}
```

İlk satır geçmeli, ikinci satır başarısız olmalı (yani `false` dönmeli). Böylece iki test yerine iki doğrulamalı tek bir test olur.

Bu birleştirme ne zaman anlamlıdır? Hoca şu senaryoyu verdi: test edilen metot başka bir ağdaki başka bir sunucudan çağrılan bir metot olsun. Bu çağrı uzun sürer ve iki kez çalıştırılması istenmez. O zaman testleri birleştirerek çalışma süresi açısından iyileştirme yapılır, ama testin ayrıntı düzeyinden (fine granularity) fedakârlık edilir.

Hoca testleri bölünmüş ve birleştirilmiş haliyle ikinci bir test sınıfına (`AutomatedTestEvaluationV2`) koyup çalıştırdı; bütün testler sorunsuz geçti.

## 4. Map Veri Yapısı

Aradan sonra ikinci jenerik veri yapısı olan map (eşlem) yapısına geçildi.

### 4.1 Map nedir

Map veri yapısı, nesneleri tanımlayıcılarına göre sorgulamayı sağlar. Var olan bir elemana benzersiz tanımlayıcısıyla kolayca ve doğrudan ulaşılır. Slayttaki ifadeler (ekrandan, 01:05:00):

- Map veri yapısı var olan bir elemana benzersiz tanımlayıcısına göre kolayca ulaşmayı sağlar.
- Bu işlem map yapılarında dizi ve liste yapılarına göre çok daha hızlıdır.
- Eleman = değer (value), benzersiz tanımlayıcı = anahtar (key).

Listelerde bir elemanı bulmak için listenin başından başlanır ve eleman bulunana ya da liste bitene kadar "next" işaretçileri izlenir. Map yapılarında ise neredeyse doğrudan erişim vardır. Hoca, map'lerin iç gerçeklemesinde kova (bucket) boyutları gibi ayrıntılar olduğunu, bu yüzden erişimin tam doğrudan olmadığını, ama sıralı bir dizide ikili aramaya benzer biçimde çok hızlı olduğunu söyledi.

> **Ders sonrası not:** Hoca map'te erişimin $O(\log n)$ karmaşıklıkta olduğunu söyledi. `HashMap` ve `Hashtable` hash tablosu olduğu için anahtarla erişimin ortalama süresi $O(1)$'dir; $O(\log n)$ ise ağaç tabanlı `TreeMap` gibi yapılar için geçerlidir.

### 4.2 Map arayüzünün UML şeması

Slayttaki UML şeması metin olarak şöyledir (ekrandan, 01:05:00):

```text
paket java.util

AbstractMap<K,V>  - - - - - - - -|>  <<interface>> Map<K,V>
       ^                             + get( key : Object ) : V
       |                             + put( key : K, value : V ) : V
HashMap<K,V>                         + remove( key : Object ) : V
                                     + values( ) : Collection<V>
Hashtable<K,V>  - - - - - - - - -|>  + isEmpty( ) : boolean
                                     + size( ) : int
                                     + containsKey( k : Object ) : boolean
                                     + containsValue( v : Object ) : boolean

Notlar:
  HashMap   -> thread-unsafe
  Hashtable -> thread-safe -> multithreading will be covered in the future
  values()  -> enables for-each loop
```

İlişkiler tablo olarak:

| Öğe | İlişki |
|---|---|
| `AbstractMap<K,V>` | `Map<K,V>` arayüzünü gerçekler (kesikli çizgi, içi boş üçgen) |
| `HashMap<K,V>` | `AbstractMap<K,V>` sınıfından kalıtım alır (düz çizgi, içi boş üçgen) |
| `Hashtable<K,V>` | `Map<K,V>` arayüzünü gerçekler |

UML kısaltmasında K anahtar (key), V değer (value) anlamına gelir.

### 4.3 Map arayüzünün metotları

- **`get(key : Object) : V`**: Bir anahtar verilir, o anahtarla kayıtlı değer döndürülür. Parametre türü `Object`'tir, yani her şey verilebilir; ama aslında gerçek anahtar türü kullanılmalıdır. Hoca bunun büyük olasılıkla geriye uyumluluk için böyle olduğunu düşündüğünü söyledi. Dönüş türü ise her zaman bildirilen `V` türüdür.
- **`put(key : K, value : V) : V`**: İki parametre alır: elemanın anahtarı ve elemanın kendisi. Hoca anahtarı, değer nesnesinin birincil benzersiz tanımlayıcısını döndüren getter metoduyla almayı önerdi. Aynı anahtarla daha önce kayıtlı bir nesne varsa o nesne tablodan çıkarılır, yeni nesne tabloya konur ve eski nesne döndürülür. Bu, eski elemanla ne yapılacağına karar vermek için ikinci bir şans verir. Anahtar olarak her zaman benzersiz tanımlayıcı kullanılıyorsa dönen değer hep `null` olmalıdır; değilse tanımlayıcının benzersizliğinde bir sorun vardır.
- **`remove(key : Object) : V`**: Bir anahtar alır; o anahtarla kayıtlı eleman varsa tablodan çıkarılır ve döndürülür. Dönen nesne atılabilir ya da başka bir listeye veya map'e konabilir.
- **`values() : Collection<V>`**: Veri yapısında bulunan bütün elemanların bir koleksiyonunu (bir liste gibi düşünülebilir) döndürür. Bu sayede for-each döngüsüyle map'teki her eleman ziyaret edilebilir. Listede böyle bir şeye gerek yoktur, çünkü elemanlar zaten sıralıdır. Tabloda ise perde arkasındaki gösterim farklıdır ve elemanları gezecek bir yapıya ihtiyaç vardır; bu metot onu sağlar.
- **`isEmpty() : boolean`**: Veri yapısı boşsa `true`, değilse `false` döndürür.
- **`size() : int`**: Tabloda bulunan eleman sayısını döndürür.
- **`containsKey(k : Object) : boolean`**: O anahtarla kayıtlı bir değer varsa `true`, yoksa `false` döndürür.
- **`containsValue(v : Object) : boolean`**: Verilen nesne tabloda zaten varsa `true`, yoksa `false` döndürür. Hoca örnek olarak bir öğrencinin derse kayıtlı olup olmadığını denetlemeyi verdi: öğrenciyi `get` ile almaya çalışıp dönüşün `null` olup olmadığına bakmak yerine `containsValue` kullanılabilir.

> **Ders sonrası not:** Hoca `containsValue` metodunun `get` ile `null` denetiminden "çok daha düz ve hızlı" olduğunu söyledi. `containsValue` bütün değerleri tek tek dolaştığı için $O(n)$ sürer. Anahtar biliniyorsa hızlı denetim `containsKey(anahtar)` ya da `get(anahtar) != null` ile yapılır.

### 4.4 HashMap ve Hashtable

Bu derste `HashMap` ve `Hashtable` türleri kullanılacaktır. Yazımlarına dikkat edilmelidir: `Hashtable` adında t küçük, `HashMap` adında M büyüktür. `Hashtable` Java'nın daha eski sürümlerinden gelen bir türdür ve camel case kuralına uymaz; daha yeni olan `HashMap`'te "Map" ikinci kelime sayıldığı için büyük harfle başlar.

- `HashMap` thread-safe değildir.
- `Hashtable` thread-safe'tir. Çok iş parçacıklı (multithreaded) bir uygulamada veri tutarlılığını korumak için `Hashtable` kullanılır. Güvenlik küçük bir başarım bedeliyle gelir, bu yüzden `Hashtable` işlemleri biraz daha yavaştır.

Çok iş parçacıklı programlama ileride ele alınacaktır. Hoca, Java kütüphanesindeki çok sayıda liste türüne göre burada işin daha basit olduğunu söyledi: biri thread-safe, biri değil, yalnız iki tür vardır.

> **Hocanın vurgusu:** Eleman ekleme ve getirme metotlarının adları farklıdır. Listelerde `get` ile `set` ya da `add` vardır ve doğrudan bir arama metodu yoktur. Map'lerde ise `get` ve `put` vardır. Bunlar karıştırılmamalıdır.

## 5. Ders Örneğinin HashMap ile Yazılması

### 5.1 Map'li Course sınıfı

Aynı ders örneği bu kez liste yerine map ile yazıldı (`nyp10b` paketi). Slayttaki kod (ekrandan, 01:15:00):

```java
package nyp10b;
import java.util.*;

public class Course {
    private String code; private String name; private int capacity;
    private HashMap<String,Student> students;

    public Course(String code, String name, int capacity) {
        this.code = code; this.name = name; this.capacity = capacity;
        students = new HashMap<String,Student>();
    }
    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public int getStudentCount() {
        return students.size();
    }
    public boolean addStudent( Student aStudent ) {
        if( getStudentCount() == capacity ||
                findStudent(aStudent.getNumber()) != null )
            return false;
        students.put(aStudent.getNumber(), aStudent);
        return true;
    }
    ...
```

Anahtar öğrenci numarasıdır ve `String` türündedir; veri yapısında saklanacak elemanlar `Student` nesneleridir. Bu yüzden tür `HashMap<String, Student>` olur. Kurucuda map ilklenir; kapasite verilmez. `capacity` üye alanı ve parametresi, liste örneğinde olduğu gibi yalnız iş mantığı içindir.

`getStudentCount()` liste sürümüyle aynıdır, çünkü `size()` metodu listelerde ve map'lerde ortaktır. `addStudent()` içinde önce olağan tutarlılık denetimleri yapılır. Sorun yoksa öğrenci `put` ile map'e eklenir: anahtar olarak doğrudan getter metodu (`getNumber()`) ile öğrencinin benzersiz tanımlayıcısı verilir, ikinci parametre olarak nesnenin kendisi verilir.

### 5.2 Arama, kapasite ve listeleme

Öğrenci aramak map ile çok daha kolay ve hızlıdır. Bilgi doğrudan veri yapısının `get` metoduna iletilir; o öğrenciyi bulur ve döndürür. O numarayla kayıtlı öğrenci yoksa `null` döner.

`increaseCapacity()` aynıdır, çünkü veri yapısıyla değil iş mantığıyla ilgilidir; veri yapısı değişse de bu metot değişmez.

`showClassList()` içindeki for-each döngüsünde geçici bir öğrenci değişkeni tanımlanır, ama iki noktanın sağ tarafında `students` yerine `students.values()` yazılır; çünkü bu metot veri yapısında saklanan bütün elemanların koleksiyonunu döndürür.

### 5.3 Liste ve map sürümlerinin karşılaştırılması

Eclipse'te iki sürüm karşılaştırıldı (ekrandan, 01:20:00). Farklar şunlardır:

| Konu | `ArrayList` sürümü (`nyp10a`) | `HashMap` sürümü (`nyp10b`) |
|---|---|---|
| Üye alan | `ArrayList<Student> students` | `HashMap<String,Student> students` |
| İlkleme | `new ArrayList<Student>()` | `new HashMap<String,Student>()` |
| Ekleme | `students.add(aStudent);` | `students.put(aStudent.getNumber(), aStudent);` |
| Arama | Liste baştan sona dolaşılır | `return students.get(number);` |
| Listeleme | `for (Student aStudent : students)` | `for (Student aStudent : students.values())` |

Liste sürümündeki arama metodu (ekrandan, 01:20:00):

```java
public Student findStudent( String number ) {
    for( Student aStudent : students )
        if( aStudent.getNumber().compareTo(number) == 0 )
            return aStudent;
    return null;
}
```

Map sürümünde aynı iş:

```java
public Student findStudent( String number ) {
    return students.get(number);
}
```

`getStudentCount` ve `addStudent` metotlarının diğer satırları aynıdır; karşılaştırma aracının işaretlediği bazı farklar yalnız boşluk ya da sekme farkıdır.

### 5.4 Testin değişmeden çalışması

Map'li sürümün de çalıştığını göstermek için önce elle yazılmış test sınıfları karşılaştırıldı. Türkçe karakter farkları ve bir yerde üç deyimin tek uzun deyimde birleştirilmesi dışında aynıydılar; test mantığı aynıydı. Sonra liste sürümü için o gün düzenlenen otomatik test sınıfı hiçbir değişiklik yapılmadan map'li pakete kopyalandı ve çalıştırıldı; bütün testler sorunsuz geçti.

Hoca bundan şu sonucu çıkardı: yalnız alttaki veri yapısı değişti. Bu, `Course` sınıfında bazı küçük değişikliklere yol açtı. Ama iş mantığı değişmediği için testte hiçbir şey değişmedi. Bu iyi bir şeydir; her şeyin sorunsuz ilerlediğini gösterir.

> **Ek bilgi (derste anlatılmadı):** Map sürümünün sadeleştirilmiş bir kopyası ajan tarafından `java` ile çalıştırılarak denendi: kapasitesi 3 olan derse aynı öğrenciyi ikinci kez ekleme `false`, dördüncü öğrenciyi ekleme `false`, kapasite 4'e çıkınca ekleme `true` döndü. Bu sonuçlar derste JUnit ile alınan sonuçlarla uyumludur.

## 6. Anahtar Olarak İlkel Türler ve Autoboxing

### 6.1 Sorun

`HashMap` ya da `Hashtable`'da K türü ilkel değil, bir nesne türüdür. Örneklerde kullanılan öğrenci numaraları `String` olduğu için ilkel değildi. Peki benzersiz tanımlayıcı olarak `int` gibi ilkel bir tür kullanılmak istenirse ne olur? Slayttaki ifadeler (ekrandan, 01:25:00):

- Anahtarlar ilkel tür olamaz.
- Ancak Java derleyicisi anahtar olarak kullanılacak bir ilkeli karşılık gelen sarmalayıcıya (wrapper) kendiliğinden çevirir.
- `nyp10b.Course` ile `nyp10c.Course` karşılaştırılır.

Hem ilkel tanımlayıcılar hem de jenerik veri yapıları isteniyorsa ilkel anahtarlar yerine karşılık gelen sarmalayıcı türler kullanılır. Ama var olan kodu değiştirmek gerekmez. Henüz ilkel anahtarlı kod yazılmamışsa ilkel olmayan tanımlayıcılarla başlamak iyidir. İlkel tanımlayıcılı eski (legacy) kod varsa onlar kullanılmaya devam edilebilir, çünkü Java derleyicisi belli bir sürümden beri ilkeli kendiliğinden sarmalayıcısına çevirir.

> **Ders sonrası not:** Hoca bu özelliğin "oldukça eski bir sürümden beri" var olduğunu söyledi; autoboxing büyük olasılıkla Java 5 (JSE 5.0) ile gelmiştir.

### 6.2 nyp10c örneği

`nyp10a` ve `nyp10b` paketlerinde öğrencinin numarası `String` türündedir. `nyp10c` paketinde ise `Student` sınıfında numara ilkel `int` yapılmıştır. `Course` sınıfında map `HashMap<Integer, Student>` olarak bildirilmiştir: anahtar türü ilkel olmayan `Integer` sarmalayıcısıdır.

İki sürümün karşılaştırması (ekrandan, 01:30:00):

```java
// nyp10b
public Student findStudent( String number ) {
    return students.get(number);
}
```

```java
// nyp10c
public Student findStudent( int number ) { //autoboxing
    return students.get(number);
}
```

`addStudent` metodundaki `students.put(aStudent.getNumber(), aStudent);` satırı iki sürümde aynı görünür. `nyp10c`'de `getNumber()` ilkel bir `int` döndürür; anahtar türü sarmalayıcı `Integer` olarak tanımlandığı için bu nesne map'e sorunsuz eklenir. Aynı şekilde `findStudent` artık `int` parametre alır; map'in `get` metodu bir nesne beklese de `int` değeri kabul edilir. Java bu ilkeli kendiliğinden karşılık gelen sarmalayıcıya sarar.

Bu kendiliğinden dönüşüme Java terminolojisinde **autoboxing** (otomatik kutulama, paketleme) denir; türler arası otomatik dönüşüm olarak da düşünülebilir. Hoca, bunun kullanım kolaylığı sağlayan ve var olan eski kodla geriye uyumluluğu mümkün kılan güzel bir özellik olduğunu söyledi. Kurucu çağrısı da tür adları değiştiği için biraz değişir; geri kalanı aynıdır.

## 7. Temel Veri Yapılarının Özeti

Bölümün sonunda derste en çok kullanılacak jenerik veri yapıları özetlendi:

- **`LinkedList`**: Hızlı ekleme ve silme sağlar, ama rastgele erişim yavaştır, çünkü listedeki her eleman dolaşılmalıdır. Normalde baştan sona tek yönde dolaşılır; `LinkedList`'ten bir `ListIterator` alınırsa geriye doğru da dolaşılabilir. Bu konu derste işlenmeyecektir.
- **`ArrayList`**: `LinkedList`'in tersidir. Ekleme ve silme daha yavaş, rastgele erişim daha hızlıdır.
- **`Vector`**: Yine bir liste gerçeklemesidir, `ArrayList`'e benzer, ama thread-safe'tir, yani senkronizedir (synchronized). Çok iş parçacıklı kullanım içindir; sıradan tek iş parçacıklı uygulamalarda kullanılmamalıdır.
- **`HashMap`**: Bir anahtara göre çok hızlı arama için kullanılır.
- **`Hashtable`**: `HashMap`'e benzer, ama senkronizedir; güvenliği sağlamak için bir miktar ek yük vardır.

Seçim için hocanın önerileri:

- Yazılım değerlendirilir; ekleme ve silme işlemleri daha sıksa `LinkedList` kullanılır.
- Arama/erişim işlemleri daha sıksa `ArrayList` kullanılır.
- İş parçacığı durumundan bağımsız olarak, bir anahtar değerine göre çok sık ve çok hızlı arama gerekiyorsa `HashMap` ya da `Hashtable` kullanılır: tek iş parçacıklı uygulamada `HashMap`, çok iş parçacıklı uygulamada `Hashtable`.
- Bunların dışında güçlü ve zayıf yanları göz önüne alınarak liste gerçeklemelerinden biri seçilir.

> **Hocanın vurgusu:** `HashMap`'te M büyük harf, `Hashtable`'da t küçük harftir.

> **Ek bilgi (derste anlatılmadı):** Java'daki `LinkedList` çift yönlü bağlı listedir (her düğüm önceki ve sonraki düğümü bilir). Hocanın "bu çift yönlü olabilir" dediği nokta budur; `ListIterator` arayüzündeki `hasPrevious()` ve `previous()` metotları bu çift yönlülüğü kullanır.

Ders bu noktada sona erdi. Sonraki konu olan tür dönüşümünün (typecasting) yalnız kapak slaytı gösterildi; içeriği sonraki derse kaldı.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:25:36): Map yapısında benzersiz tanımlayıcı olarak `int` gibi ilkel bir tür kullanılmak istenirse ne olur?

> **Çözüm (derste verildi):** Map anahtarları ilkel tür olamaz; anahtar türü karşılık gelen sarmalayıcı olarak bildirilir: `HashMap<Integer, Student>`. Kodda `int` değer doğrudan `put` ve `get` metotlarına verilebilir, derleyici onu kendiliğinden `Integer` nesnesine sarar (autoboxing). Bu yüzden ilkel tanımlayıcı kullanan eski kod değiştirilmeden çalışmaya devam eder.

**Soru 2** (derste sözlü, 00:38:48): `@Before` ile işaretli `setUp` her testten önce çalışırken, dolu ders hazırlayan `populateCourse` metodunun içinde `setUp()` yeniden çağrılmalı mıdır?

> **Çözüm (derste verildi):** Gerek yoktur. `populateCourse` yalnız test metotlarının içinden çağrılır ve o testten önce `setUp` JUnit tarafından zaten çalıştırılmıştır. İçeride yeniden çağrılırsa nesneler gereksiz yere ikinci kez oluşturulur. Satır kaldırıldıktan sonra bütün testler yine geçmiştir.

**Soru 3** (ekrandan, 00:45:00): İki doğrulama içeren aşağıdaki test, her biri tek doğrulama içeren iki teste nasıl bölünür? İki testi tek testte birleştirmek ne zaman tercih edilir?

```java
@Test
public void testFindingStudents() throws Exception {
    populateCourse();
    assertEquals(oop.findStudent("<numara3>"), ogr3);
    assertNotNull(oop.findStudent(ogr3.getNumber()));
}
```

> **Çözüm (derste verildi):** Her doğrulama kendi `@Test` metoduna, başında `populateCourse()` çağrısıyla taşınır: `testFindingStudentsWithDirectID` numarayı elle yazarak `assertEquals` ile, `testFindingStudentsWithGeterMethod` numarayı `getNumber()` ile alıp `assertNotNull` ile denetler. Böylece biri başarısız olursa hangisi olduğu ayrı görünür. Testleri birleştirmek, test edilen işlem pahalıysa (örneğin başka bir ağdaki sunucuya yapılan uzun süren bir çağrı) tercih edilir: çalışma süresi kazanılır, ama testin ayrıntı düzeyi kaybedilir.

## Dersin Toparlaması

Bu derste önce aynı bire-çok ilişkinin sıradan dizi ve `ArrayList` ile yazılmış iki sürümü karşılaştırıldı. Dizi kullanıldığında eleman sayacı tutmak, kapasite artırırken yeni dizi açıp kopyalamak ve for-each döngüsünde `null` denetimi yapmak gerekir; liste kullanıldığında bunların hiçbiri gerekmez ve kapasite yalnız iş mantığının bir parçası olarak kalır. Ardından aynı sınıfın JUnit testleri incelendi: `@Before` ile her testten önce çalışan hazırlık metodu, dolu ders gereken testler için yardımcı metot, `@Test` ile işaretli beş test ve `assertTrue`, `assertFalse`, `assertEquals`, `assertNotNull` doğrulamaları. Testleri bölmenin ya da birleştirmenin ayrıntı düzeyi ile çalışma süresi arasındaki bir denge olduğu gösterildi.

Dersin ikinci yarısında `Map<K,V>` arayüzü, `HashMap` ve `Hashtable` sınıfları anlatıldı ve ders örneği `HashMap<String, Student>` ile yeniden yazıldı. Arama tek bir `get` çağrısına indi, listeleme `values()` ile yapıldı; test sınıfı hiç değişmeden geçti. Son olarak map anahtarlarının ilkel olamayacağı ve autoboxing ile `int` değerlerin `Integer` anahtarlara kendiliğinden çevrildiği gösterildi, temel veri yapılarının hangi durumda seçileceği özetlendi. Sonraki konu tür dönüşümüdür (typecasting).

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
