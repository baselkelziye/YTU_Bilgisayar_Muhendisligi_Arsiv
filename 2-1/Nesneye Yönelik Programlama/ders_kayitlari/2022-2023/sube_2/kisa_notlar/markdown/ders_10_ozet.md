# Ders 10 Çalışma Özeti

## Genel Konular

- Bire-çok ilişkide `ArrayList` ile sıradan dizinin karşılaştırılması (ekrandan, 00:15:00 ve 00:20:00)
  - Önceki dersteki `Course` (ders) ve `Student` (öğrenci) örneği iki sürümde karşılaştırıldı: `nyp10a` paketinde öğrenciler `ArrayList<Student>` içinde, `nyp10x` paketinde `Student[]` dizisinde tutuluyor.
  - Karşılaştırma Eclipse'in "Compare With > Each Other" özelliğiyle yapıldı: iki sınıf Ctrl tuşuyla seçilir, sağ tıklanır, farklı satırlar renkli gösterilir.
  - Dizi sürümünde fazladan bir `studentCount` sayacı vardır; son elemanın nereye ekleneceğini izlemek gerekir. Listede bu sayaca gerek yoktur.
  - `getStudentCount()`: liste sürümünde iş `students.size()` çağrısına devredilir, dizi sürümünde sayaç döndürülür.
  - `addStudent()`: listede tek satır (`students.add(aStudent)`), dizide `students[studentCount] = aStudent; studentCount++;`.
  - `findStudent()`: ikisi de sıralı aramadır, birinin üstünlüğü yoktur.
  - `increaseCapacity()`: liste sürümünde yalnız `capacity` alanı değişir, çünkü bu kapasite iş mantığına aittir. Dizi sürümünde daha büyük geçici dizi açılır, elemanlar kopyalanır, referans değiştirilir.
  - `showClassList()`: listede for-each doğrudan kullanılır; dizide boş hücreler için `if (aStudent != null)` denetimi gerekir.
- JUnit ile otomatik birim testi (ekrandan, 00:25:00 - 00:45:00)
  - `import static org.junit.Assert.*;` ve `import org.junit.*;` gerekir. Test sınıfının adı "test" ile başlamak zorunda değildir.
  - `@Before` ile işaretli `setUp()` metodu her test metodundan önce yeniden çalışır; ders ve öğrenci nesneleri burada ilklenir. İmzası `throws Exception` içerir.
  - Dolu ders gereken testler için ayrı bir `populateCourse()` yardımcı metodu yazıldı.
  - Test metotları `@Test` ile işaretlenir; adlarının "test" ile başlaması zorunlu değildir. Notasyonlar büyük-küçük harfe duyarlıdır.
  - Kullanılan doğrulamalar: `assertTrue`, `assertFalse`, `assertEquals`, `assertNotNull`.
  - Beş test: ilk öğrenciyi ekleme, aynı öğrenciyi iki kez ekleme, kapasite doluyken ekleme, kayıtlı öğrenciyi bulma, kapasiteyi artırıp yeni öğrenci ekleme. Hepsi geçti (5/5).
- Map (eşlem) veri yapısı (ekrandan, 01:05:00)
  - Map, bir elemana (değer, value) benzersiz tanımlayıcısıyla (anahtar, key) kolayca ve hızlı erişmeyi sağlar.
  - `java.util.Map<K,V>` arayüzü: `get`, `put`, `remove`, `values`, `isEmpty`, `size`, `containsKey`, `containsValue`.
  - `AbstractMap<K,V>` soyut sınıfı `Map` arayüzünü gerçekler; `HashMap<K,V>` ondan türer. `Hashtable<K,V>` de arayüzü gerçekler.
  - `HashMap` thread-safe değildir; `Hashtable` thread-safe'tir ama biraz daha yavaştır.
- Ders örneğinin `HashMap<String, Student>` ile yazılması (ekrandan, 01:15:00 ve 01:20:00)
  - Ekleme: `students.put(aStudent.getNumber(), aStudent);`, arama: `return students.get(number);`.
  - Listeleme: `for (Student aStudent : students.values())`.
  - Test sınıfı hiç değiştirilmeden map'li sürüme kopyalandı ve bütün testler geçti.
- Anahtar olarak ilkel türler ve autoboxing (ekrandan, 01:25:00 ve 01:30:00)
  - Map anahtarları ilkel tür olamaz, sarmalayıcı (wrapper) tür kullanılır: `HashMap<Integer, Student>`.
  - Java derleyicisi anahtar olarak kullanılan ilkel değeri karşılık gelen sarmalayıcıya kendiliğinden çevirir; buna autoboxing denir.
- Temel veri yapılarının özeti
  - `LinkedList`: ekleme ve silme hızlı, rastgele erişim yavaş.
  - `ArrayList`: ekleme ve silme yavaş, rastgele erişim hızlı.
  - `Vector`: `ArrayList` benzeri, senkronize (thread-safe).
  - `HashMap`: anahtarla çok hızlı arama; `Hashtable`: aynısının senkronize sürümü.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri yapısı kullanmak kodlamayı kolaylaştırır
  - Dizi kullanıldığında iş mantığı (mantıksal kapasite) ile veri yapısı (fiziksel dizi boyutu) iç içe geçer. Liste ya da map kullanıldığında kapasite yalnız iş mantığına ait bir sayı olarak kalır.
- Dizide for-each kullanırken `null` denetimi
  - Dizinin uzunluğu ile içindeki eleman sayısı farklı olabilir; boş hücreler `null`dır. Ya her elemanda `null` denetimi yapılır ya da sayaçla klasik `for` döngüsü kullanılır.
- Birim testinde düşünme biçimi
  - Elle testte genelde yalnız hatalar raporlanır, başarı için bir şey yazılmaz. Birim testinde ise geçen (beklenen) durum yazılır; geçmezse JUnit bunu kendisi raporlar.
- Test başına bir doğrulama
  - Hoca test başına bir `assert` kullanmayı tercih ediyor; iki doğrulamalı bir test iki teste bölünebilir. İki doğrulama aynı testte olsa da JUnit bunu tek test olarak sayar.
  - Testlerin birleştirilmesi ancak işlem pahalıysa (örneğin başka bir ağdaki sunucuya çağrı) anlamlıdır: çalışma süresi kazanılır, test ayrıntı düzeyi kaybedilir.
- `get`/`put` ile `add`/`get` karışıklığı
  - Listelerde ekleme `add`, map'lerde `put` ile yapılır; ikisi karıştırılmamalı.
- `HashMap` ile `Hashtable` yazımı
  - `HashMap`'te M büyük, `Hashtable`'da t küçüktür. `Hashtable` eski sürümlerden kaldığı için camel case kuralına uymaz.
- `put` metodunun dönüş değeri
  - Aynı anahtarla daha önce kayıtlı bir nesne varsa o nesne tablodan çıkarılır ve döndürülür. Anahtar olarak gerçekten benzersiz tanımlayıcı kullanılıyorsa bu değer hep `null` olmalıdır; değilse tanımlayıcının benzersizliğinde sorun vardır.
- Veri yapısı değişti, test değişmedi
  - Yalnız alttaki veri yapısı değiştiği için `Course` sınıfında küçük değişiklikler oldu, ama iş mantığı aynı kaldığından test kodu hiç değişmedi.

## Kısa Tekrar Notları

- Dizi sürümünde eleman sayacı, kapasite artırmada kopyalama ve for-each içinde `null` denetimi gerekir; listede bunların hiçbiri gerekmez.
- JUnit: `@Before` her testten önce çalışır, `@Test` test metodunu işaretler, notasyonlar büyük-küçük harfe duyarlıdır.
- `assertTrue(x)`, `assertFalse(x)`, `assertEquals(beklenen, gerçek)`, `assertNotNull(x)`.
- Eclipse'te test sınıfı "Run As > JUnit Test" ile çalıştırılır; yeşil çubuk bütün testlerin geçtiğini gösterir.
- `Map<K,V>`: K anahtar, V değer. `put(k, v)` ekler, `get(k)` getirir, `remove(k)` çıkarıp döndürür, `values()` for-each için bütün değerlerin koleksiyonunu verir.
- `containsKey(k)` anahtarın, `containsValue(v)` değerin tabloda olup olmadığını söyler.
- `HashMap` thread-safe değil, `Hashtable` thread-safe; tek iş parçacıklı uygulamada `HashMap` kullanılır.
- Map anahtarı ilkel olamaz; `int` yerine `Integer` yazılır, dönüşümü autoboxing yapar.
- Sık ekleme ve silme varsa `LinkedList`, sık rastgele erişim varsa `ArrayList`, anahtarla sık arama varsa `HashMap`/`Hashtable`.

## Detaylı Açıklamalar

- Dizi ve liste sürümlerinin karşılaştırılması: Dizi kullanan `Course` sınıfında öğrenciler `Student[] students` dizisinde tutulur, kurucuda `students = new Student[capacity]; studentCount = 0;` yazılır. Liste sürümünde kurucuda `students = new ArrayList<Student>();` yeterlidir ve kapasite verilmez. Dizi sürümünde kapasiteyi artırmak için `Student[] geciciDizi = new Student[newCapacity];` açılır, `for (int i = 0; i < studentCount; i++) geciciDizi[i] = students[i];` ile kopyalanır ve `students = geciciDizi;` ile referans değiştirilir (ekrandan, 00:20:00). Liste sürümünde yalnız `capacity = newCapacity;` yazılır; liste zaten gerektiğinde kendisi büyür.

- JUnit test sınıfının yapısı (ekrandan, 00:25:00 - 00:35:00, örnek adlar genelleştirildi):

```java
import static org.junit.Assert.*;
import org.junit.*;

public class AutomatedTestEvaluation {
    private Course oop;
    private Student ogr1, ogr2, ogr3, ogr4;

    @Before
    public void setUp() throws Exception {
        oop = new Course("...", "Obj. Or. Prog.", 3);
        ogr1 = new Student("...", "...");
        // ogr2, ogr3, ogr4 aynı biçimde
    }

    public void populateCourse() throws Exception {
        setUp();   // derste gereksiz olduğu görülüp kaldırıldı
        oop.addStudent(ogr1);
        oop.addStudent(ogr2);
        oop.addStudent(ogr3);
    }

    @Test
    public void testAddingFirstStudent() {
        assertTrue(oop.addStudent(ogr1));
    }

    @Test
    public void testAddingSameStudentTwice() {
        oop.addStudent(ogr1);
        assertFalse(oop.addStudent(ogr1));
    }

    @Test
    public void testAddingStudentWhenCapacityIsFull() throws Exception {
        populateCourse();
        assertFalse(oop.addStudent(ogr4));
    }

    @Test
    public void testFindingStudents() throws Exception {
        populateCourse();
        assertEquals(oop.findStudent("<ogr3 numarası>"), ogr3);
        assertNotNull(oop.findStudent(ogr3.getNumber()));
    }

    @Test
    public void testIncreasingCapacityAndAddingNewStudent() throws Exception {
        populateCourse();
        oop.increaseCapacity(4);
        assertTrue(oop.addStudent(ogr4));
    }
}
```

- `populateCourse()` içindeki `setUp()` çağrısı: `@Before` metodu her testten önce zaten çalıştığı için `populateCourse()` içinde `setUp()` yeniden çağrılınca nesneler iki kez oluşturulur. Hoca önce bunu otomatik test aracının küçük bir bedeli olarak açıkladı, sonra çağrının gereksiz olduğunu fark edip satırı kaldırdı; testler yine geçti.

- Map'li `Course` sınıfı (ekrandan, 01:15:00):

```java
public class Course {
    private String code; private String name; private int capacity;
    private HashMap<String,Student> students;

    public Course(String code, String name, int capacity) {
        this.code = code; this.name = name; this.capacity = capacity;
        students = new HashMap<String,Student>();
    }
    public int getStudentCount() { return students.size(); }
    public boolean addStudent( Student aStudent ) {
        if( getStudentCount() == capacity ||
                findStudent(aStudent.getNumber()) != null )
            return false;
        students.put(aStudent.getNumber(), aStudent);
        return true;
    }
    public Student findStudent( String number ) {
        return students.get(number);
    }
}
```

  Liste sürümünde `findStudent` bütün listeyi dolaşıp `getNumber().compareTo(number) == 0` denetimi yaparken map sürümünde tek satırlık `students.get(number)` yeterlidir (ekrandan, 01:20:00). Bu kod parçalarının sadeleştirilmiş bir sürümü ajan tarafından `java` ile çalıştırılarak denendi: aynı öğrenciyi ikinci kez ekleme `false`, kapasite doluyken ekleme `false`, kapasite artırılınca ekleme `true` döndü.

- Autoboxing: `nyp10c` paketinde öğrenci numarası `int` yapıldı, map `HashMap<Integer, Student>` oldu. `students.put(aStudent.getNumber(), aStudent)` satırında `getNumber()` ilkel `int` döndürür, ama derleyici bunu `Integer` nesnesine sarar. `findStudent(int number)` içindeki `students.get(number)` çağrısında da aynı dönüşüm olur (ekrandan, 01:30:00). Bu özellik eski kodla geriye uyumluluk sağlar.

- Ders sonrası notlar:
  - Hoca map'te erişimin $O(\log n)$ karmaşıklıkta olduğunu söyledi. `HashMap` ve `Hashtable` için ortalama erişim süresi $O(1)$'dir; $O(\log n)$ ağaç tabanlı `TreeMap` için geçerlidir.
  - Hoca `containsValue` metodunun `get` ile `null` denetiminden daha hızlı olduğunu söyledi. `containsValue` bütün değerleri tek tek dolaştığı için $O(n)$'dir; anahtarla hızlı denetim `containsKey` ile yapılır.
  - Autoboxing için hoca "oldukça eski bir sürümden beri" dedi; bu özellik büyük olasılıkla Java 5 (JSE 5.0) ile gelmiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
