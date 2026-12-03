# Ders 10 Genişletilmiş Notu: Jenerik Sınıflar, Bağlı Liste, ArrayList ve HashMap

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Jenerik Programlamaya Giriş
- 2. Object Alanlı Sınıftan Jenerik Sınıfa: Box2 ve Box
- 3. Birden Çok Tür Parametreli Jenerik Sınıflar ve Jenerik Arayüzler
- 4. Veri Yapılarına Giriş
- 5. Bağlı Liste
- 6. List Arayüzünün Gerçeklemeleri: LinkedList, ArrayList, Vector
- 7. Bire-Çok İlişki Örneği: Course ve Student
- 8. Aynı Örneğin Dizi ile Gerçeklenmesi
- 9. Eclipse'te USIS Test Programı
- 10. Kendi Yazdığımız Jenerik Bağlı Liste: ListNode ve List
- 11. java.util.LinkedList Örneği
- 12. Map Veri Yapısı: HashMap ve Hashtable
- 13. Course Örneğinin HashMap ile Yazılması ve MapTest
- 14. Veri Yapılarının Toplu Karşılaştırması
- Örnek Sorular

## 1. Jenerik Programlamaya Giriş

Dersin konusu jenerik sınıflar ve onların üzerine kurulan Java veri yapılarıdır. Slaytın başlığı "Intro. Generic Classes and Data Structures in Java"dır (ekrandan, 00:10:00).

Jenerik programlama, farklı türdeki nesneler için yeniden kullanılabilen kod yazmak demektir. Amaç, tek bir kod yazıp onu farklı türde veri üyeleriyle kolayca kullanabilmektir. Slayta göre:

- Java ve C# gibi yeni diller jenerikleri destekler.
- Jenerikler, en azından görünüşte, C++'taki şablonlara (template) benzer.
- Bu bölümün amacı jenerik sınıfların kullanımına alışmaktır. Bunun için Java ile gelen bazı jenerik sınıflar, `java.util` kütüphanesindeki temel veri yapıları üzerinden öğretilir.
- Bölümün amacı kendi jenerik sınıflarını yazmayı ya da veri yapıları dersini ayrıntılı vermek değildir.

## 2. Object Alanlı Sınıftan Jenerik Sınıfa: Box2 ve Box

### 2.1 Object türünde veri üyesi: Box2

Hoca jenerik sözdizimine geçmeden önce sıradan bir sınıf gösterdi. `Box2` sınıfının tek bir veri üyesi vardır ve bu üyenin türü `Object`'tir. `Object`, Java'da yaratılabilecek bütün sınıfların atasıdır. Bu yüzden `Object` türündeki bir değişkene her türden nesne atanabilir. Sınıfta bu alan için bir setter ve bir getter vardır.

`main` metodunda bir `Box2` nesnesi yaratılır, adresi yerel `b` değişkenine atanır. Sonra setter ile alana bir `Integer` nesnesi konur ve değer yazdırılır. Hemen ardından aynı alana bu kez bir `String` nesnesi konur. Hoca, sarmalayıcı (wrapper) nesnenin açıkça `new Integer(...)` diye yazılabileceğini ya da doğrudan değerin verilebileceğini, ikisinin de aynı sonucu verdiğini söyledi. Sarmalayıcı nesne açıkça belirtilmezse Java kutulamayı (boxing) programcı adına yapar.

Böylece alanın türü `Object` seçilerek bu sınıftan yaratılan nesnelerin veri üyesine her türden veri konabilir.

<!-- BELİRSİZ: Box2.java karelerde açık değil; yalnız sekme adı görünüyor. Kodu altyazıdaki anlatımdan aktarıldı, satır satır verilmedi. -->

### 2.2 Jenerik sınıf: Box<E>

Aynı iş jenerik sınıfla da yapılır. Hoca bunu metotlara benzetti: bir metodun parametre bölümü vardır, parametre metoda geçirilir ve gövdede kullanılır. Sınıflar da parametreli tanımlanabilir. Bu parametre bir, iki ya da daha fazla olabilir ve sınıfın veri üyesi bölümünde her türden veri tutulmasını sağlar.

Sınıf adının yanındaki büyük harf (`E`) herhangi bir harf olabilir: `F`, `A`, fark etmez. Bu jenerik tür, veri üyesinin türü olarak kullanılır; getter ve setter da aynı jenerik türle yazılır. Eclipse'teki kod (ekrandan, 00:15:00):

```java
package oop02a2;

public class Box<E> {
    // T stands for "Type"
    private E t;

    public void set(E t) { this.t = t; }
    public E get() { return t; }

    public static void main(String []args){
        //When you create instance of this Box class you will
        //need to tell the compiler for what data type this will
        //be working on.

        Box<Integer> b1 = new Box<Integer>();
        b1.set(10);
        System.out.println("generic objects value = " + b1.get());

        Box<String> b2 = new Box<String>();
        b2.set("some string");
        System.out.println("generic objects value = " + b2.get());

        Box b3 = new Box();
        b3.set("some other string");
        System.out.println("generic objects value = " + b3.get());
        b3.set(20);
        System.out.println("generic objects value = " + b3.get());
    }
}
```

> **Ders sonrası not:** Koddaki yorum "T stands for Type" diyor, ama sınıfta kullanılan tür parametresi `E`'dir; `t` yalnız alanın adıdır. Harfin adı önemsizdir.

Hoca `main` metodunu satır satır anlattı:

- `Box<Integer> b1 = new Box<Integer>();` satırında sınıfın tutacağı tür olarak `Integer` geçirilir. Bu, `Box` nesnelerinin `Integer` türünde veri üyesi tutacağını söyler. Yerel değişkenin türü, nesnenin yaratıldığı biçimle tam olarak aynı yazılmalıdır.
- `b1.set(10)` satırında JVM kutulama yapar: bir `Integer` nesnesi yaratır ve referansını veri üyesine koyar. Sonra değer yazdırılır.
- `Box<String> b2` için de aynısı yapılır; bu kez tür `String`'dir.
- `Box b3 = new Box();` satırında hiçbir tür belirtilmez. Hoca farkı şöyle özetledi: `b1` yalnız `Integer` tutan `Box` nesnelerini, `b2` yalnız `String` tutan `Box` nesnelerini gösterir. `b3` ise her türden veri üyesi tutabilen `Box` nesnelerini gösterir. Bu yüzden `b3`'e önce bir `String`, sonra bir `Integer` konabilir.

Hocaya göre bu son kullanım, `Object` alanlı `Box2` ile tamamen aynıdır: tür belirtilmeden yaratılan jenerik nesne de farklı türde nesneleri tutabilir.

Kod derlenip çalıştırıldı. Çıktı:

```text
generic objects value = 10
generic objects value = some string
generic objects value = some other string
generic objects value = 20
```

Derleyici `b3.set(...)` satırları için "unchecked call to set(E) as a member of the raw type Box" uyarısı verir; Eclipse ekranında da bu satırların kenarında uyarı işaretleri görünür (ekrandan, 00:20:00).

> **Ek bilgi (derste anlatılmadı):** Tür parametresi verilmeden kullanılan jenerik sınıfa "ham tür" (raw type) denir. Ham tür, Java'nın jeneriklerden önceki kodlarla uyumu için vardır; derleyici tür denetimi yapamadığı için uyarı verir. Yeni kodda tür parametresinin her zaman yazılması önerilir.

### 2.3 Jenerik sınıf sözdizimi

Sözdizimi slaytında hoca genel kalıbı özetledi: sınıf adı sıradan sınıflardaki gibi yazılır, tek fark sınıfın bir tür parametresi almasıdır. Veri üyesi bölümünde bu jenerik türde bir alan tanımlanır, ardından getter ve setter gelir. Böyle bir sınıftan nesne yaratırken tür açıkça verilebilir ya da hiç verilmeyebilir. Tür verilmezse (`new Box()`) yaratılan nesne farklı türden nesneleri tutabilir.

## 3. Birden Çok Tür Parametreli Jenerik Sınıflar ve Jenerik Arayüzler

Fonksiyonların birden çok parametresi olabildiği gibi jenerik sınıfların da birden çok tür parametresi olabilir. Slayttaki örnek iki parametreli `OrderedPair` sınıfıdır. İki parametreyi göstermek için `K` ve `V` harfleri seçilmiştir. Sınıfta bu türlerde iki veri üyesi, `K` ve `V` nesnelerini ayarlayan bir kurucu ve getter metotları vardır.

Bu sınıf bir arayüzü gerçekler. Sıradan sınıflar gibi arayüzler de jenerik olabilir. Buradaki arayüz iki tür parametresi alır ve `getKey()` ile `getValue()` metotlarını tanımlar.

İki parametreli jenerik sınıftan nesne yaratırken her iki tür de verilir. Hocanın anlattığı iki satır:

- İlk satırda birinci türün `String`, ikinci türün `Integer` olacağı söylenir; parantez içinde kurucuya bir `String` ve bir tamsayı değer geçirilir. Yaratılan nesnenin referansı bir yerel değişkende tutulur.
- İkinci satırda yine `OrderedPair` yaratılır, ama bu kez iki tür de `String`'dir; kurucuya iki `String` değer verilir ve nesne `p2` değişkeniyle izlenir.

<!-- BELİRSİZ: OrderedPair ve arayüz slaytının karesi yok; arayüzün adı ve kurucuya verilen örnek değerler okunamadı. -->

Hocanın sonucu: jenerik sınıf bir, iki ya da daha çok parametreli olabilir ve bellekte her türden veri nesnesinin tutulmasını sağlar.

## 4. Veri Yapılarına Giriş

Jenerik sınıflar sayesinde Java'da veri yapıları yazılabilir. Hoca veri yapılarına neden ihtiyaç duyulduğunu şöyle açıkladı: her program fiziksel belleği kullanır. Veriyi belleğe koyarken onu öyle yerleştirmek isteriz ki üzerinde verimli arama yapabilelim, onu verimli güncelleyebilelim ya da silebilelim. Veri yapısı, verinin bellekte düzenlenmesini sağlar.

Slayttaki tanımlar (ekrandan, 00:25:00):

- Veri yapısı, bilgisayarın belleğindeki veriyi düzenlemek için bir şemadır.
- Genel anlamda her veri gösterimi bir veri yapısıdır; örneğin bir tamsayı.
- Daha tipik anlamda veri yapısı, **bir veri öğeleri topluluğunun düzenlenmesidir**.
- Verinin düzenlenme biçimi programın farklı görevlerdeki başarımını etkiler.
- Veri yapısı ve algoritma seçimi, bir programın birkaç saniyede mi yoksa günlerce mi çalışacağını belirleyebilir.
- Yaygın veri yapıları: diziler, listeler, yığınlar, kuyruklar, öbekler (heap), ağaçlar ve çizgeler (graph).

Hoca, örneğin bir sayım yapılırken ya da bir ağaç gezilirken kullanılan veri yapısına göre başarımın değişeceğini söyledi. Diziler önceki derslerde görülmüştü; bu derste ikinci veri yapısı olarak bağlı liste geliyor.

## 5. Bağlı Liste

### 5.1 Düğüm yapısı

Bağlı liste, veriyi bellekte düzenlemeyi sağlayan veri yapılarından biridir. Bir bağlı listenin bir baş düğümü (head node) ve bir kuyruk düğümü (tail node) vardır.

Liste öğesi (düğüm) jenerik bir sınıftır ve iki veri üyesi taşır:

- Birincisi jenerik türdeki veridir. Bu alan `String`, `Integer`, `Double` gibi her türden sarmalayıcı sınıf nesnesini tutabilir.
- İkincisi başka bir liste öğesini gösterir. Bu değişkenin sınıf türü yine liste öğesidir.

Slayttaki örnek, `Integer` nesneleri tutan beş düğümlü bir listedir (ekrandan, 00:30:00):

```text
[49 | o]--> [15 | o]--> [73 | o]--> [87 | o]--> [10 | null]
   ^                                                 ^
   Baş düğüm (head)                                  Kuyruk düğümü (tail)

Her kutu: bir eleman (bir nesne) ve bir işaretçi
null işaretçi: hiçbir şeyi göstermez (listenin sonu)
```

### 5.2 Eleman ekleme ve gezinme

Listeye ilk düğüm eklendiğinde bu düğümün "sonraki" alanı `null`'dır. İkinci düğüm eklendiğinde ilk nesnenin ilgili alanı güncellenir ve ikinci nesneyi gösterir; ikinci nesnenin "sonraki" alanı `null` olur. Üçüncü eklenince ikinci güncellenir, üçüncünün alanı `null` olur. Sonunda birbirini gösteren beş nesne elde edilir; biri baş, sonuncusu kuyruk düğümüdür. Listenin elemanlarını gezmek için baş düğümden başlanır ve kuyruğa kadar gidilir.

### 5.3 Bağlı listenin ve dizinin üstünlükleri

Slayttaki karşılaştırma (ekrandan, 00:35:00):

- Bağlı listenin diziye üstünlükleri:
  - Listeyi büyütmenin maliyeti yoktur.
  - Herhangi bir konuma eleman eklemek ve oradan çıkarmak daha hızlıdır.
  - Sıralama algoritmaları bağlı listelerde daha hızlı çalışır.
- Dizinin bağlı listeye üstünlüğü:
  - Listeler sırayla gezilir, oysa dizinin i. elemanına doğrudan erişilebilir.

Hoca büyütmenin neden ucuz olduğunu şöyle anlattı: listeye yeni bir öğe eklemek için yeni bir liste öğesi nesnesi yaratılır, sonra önceki öğenin veri üyesi bu yeni öğeyi gösterecek biçimde güncellenir. Yapılan tek iş bu güncellemedir. Dizide ise rastgele erişim hızlı ve verimlidir. Bağlı listede belirli bir öğeye ulaşmak için baş düğümden başlayıp her düğümü denetlemek gerekir; doğrudan erişim yoktur.

### 5.4 Bağlı liste türleri

- **Tek yönlü bağlı liste (single-linked):** Her düğüm yalnız bir sonrakini gösterir; liste tek yönde gezilir. Slayttaki örnek budur.
- **Çift yönlü bağlı liste (doubly-linked):** Her düğüm bir öncekini de gösterir; liste ileri ve geri gezilebilir.
- Slayta göre bir liste dairesel de olabilir: son düğümdeki işaretçi ilk düğümü gösterir.

## 6. List Arayüzünün Gerçeklemeleri: LinkedList, ArrayList, Vector

Hoca, liste arayüzünün farklı gerçeklemeleri olduğunu söyledi: `LinkedList`, `ArrayList` ve `Vector`.

- **`LinkedList`:** Liste arayüzünü gerçekleyen jenerik bir sınıftır. Hızlı ekleme ve silme sağlar, rastgele erişim sağlamaz; bütün listeyi gezmek gerekir. Çift yönlü bağlı liste olarak gerçeklenebilir.
- **`ArrayList`:** O da liste arayüzünü gerçekler. Ekleme ve silme yavaştır. Arka planda liste arayüzünü bir diziyle gerçekler, bu yüzden rastgele erişimde daha hızlıdır.
- **`Vector`:** Liste arayüzünü gerçekler ve `ArrayList`'e benzer; metotları neredeyse aynıdır. Farkı senkronize olmasıdır: birden çok süreç ya da thread tarafından aynı anda sorunsuz kullanılabilir.

### 6.1 ArrayList'in tanımlanması

Slayttaki bilgiler (ekrandan, 00:40:00):

- `java.util.ArrayList` sınıfı dizi tabanlıdır ve thread-safe değildir.
- Tür vermeden ilkleme: `ArrayList myList = new ArrayList();`
- Böyle bir tanımda düğümler `Object` örnekleridir; bu yüzden düğüm nesnelerini kullanmak için tür dönüşümü (typecasting) zorunludur. JSE 5.0 ile gelen jenerik programlama desteği bu sorunu çözer.
- Jenerik programlama sayesinde örneğin `String` ve `File` nesnelerini toplamak için ayrı sınıflar yazmak gerekmez; tek `ArrayList` sınıfı her sınıftan nesneyi toplar.
- Örnek: `Person` nesneleri tutacak bir `ArrayList`:

```java
ArrayList<Person> liste = new ArrayList<Person>();
```

> **Ders sonrası not:** Slaytta `ArrayList` için "single-linked" ifadesi de geçiyor. `ArrayList` bağlı bir yapı değildir; büyük olasılıkla bu ifade listenin tek yönlü sırayla kullanıldığını anlatmak için yazılmıştır. Hocanın derste anlattığı gibi `ArrayList` verisini arka planda bir dizide tutar.

Hoca, bütün veri yapısı sınıflarının jenerik olduğunu, bu yüzden nesne yaratırken tutulacak nesnelerin türünün belirtilebileceğini söyledi. `ArrayList<Person>` biçiminde yaratılırsa değişken de aynı biçimde tanımlanmalıdır ve liste her zaman `Person` nesneleri tutar. `new ArrayList()` biçiminde yaratılırsa liste farklı türde nesneler tutabilir.

### 6.2 ArrayList metotları

- `add`: listeye bir nesne ekler.
- `get`: verilen indisteki nesneyi getirir.
- `size`: listedeki eleman sayısını verir.
- `ensureCapacity`: `ArrayList` örneğinin kapasitesini artırır.
- `trimToSize`: kapasiteyi o anki boyuta indirir, yalnız var olan elemanları tutacak kadar yer bırakır.
- `set`: bir elemanı değiştirir; `remove`: bir elemanı çıkarır.

### 6.3 Sınıf hiyerarşisi

Hoca daha önce gösterdiği şemayı yeniden hatırlattı. `AbstractList`, `Vector` ve `ArrayList` tarafından genişletilir; bu iki sınıf arka planda dizi kullanır, `ArrayList` adındaki "Array" de buradan gelir. Ama programcıya sundukları arayüz bağlı listeyle tamamen aynıdır. `LinkedList` de aynı soyut listeden gelir, fakat veriyi bellekte bağlı yapı olarak tutar. `Vector` ile `ArrayList` ikisi de veriyi dizide tutar; aralarındaki fark `Vector`'ün thread-safe olmasıdır. Yani birden çok thread `Vector`'e aynı anda veri ekleyebilir ya da güncelleyebilir. `ArrayList` thread-safe değildir, bu yüzden paylaşımlı kullanım için iyi bir veri yapısı değildir. Hoca thread konusuna dersin ilerisinde döneceklerini söyledi.

> **Ders sonrası not:** Hoca dersin sonunda "abstract list interface" dedi. `AbstractList` bir arayüz değil, `List` arayüzünü gerçekleyen soyut bir sınıftır; `ArrayList`, `Vector` ve (`AbstractSequentialList` üzerinden) `LinkedList` bu soyut sınıftan türer, böylece hepsi `List` arayüzünü gerçeklemiş olur.

## 7. Bire-Çok İlişki Örneği: Course ve Student

### 7.1 UML diyagramı

Liste gerçeklemelerine örnek olarak veri yapısı `ArrayList` seçildi. Slaytın başlığı "Let's implement a multiplicity association (1-*) by using ArrayList"tir. UML diyagramı (ekrandan, 00:45:00):

| Sınıf | Alanlar | Metotlar |
|---|---|---|
| `Course` | `- code, name : String`; `- students : ArrayList<Student>`; `- capacity : int` | `+ Course(code, name : String, capacity : int)`; `+ getCode() : String`; `+ getName() : String`; `+ getCapacity() : int`; `+ getStudentCount() : int`; `+ addStudent(Student) : boolean`; `+ increaseCapacity(newCapacity : int)`; `+ findStudent(number : String) : Student`; `+ showClassList()` |
| `Student` | `- number, name : String` | `+ Student(number, name : String)`; `+ getNumber() : String`; `+ getName() : String` |
| `USIS` | yok | `+ main(String[]) {static}` |

İlişkiler:

- `Course` (1) ile `Student` (*) arasında yönlü bir ilişki vardır: bir ders sıfır ya da daha çok öğrenci içerir. Hoca bunu bileşim (composition) ilişkisi olarak adlandırdı.
- `USIS` hem `Course`'a hem `Student`'a kesikli okla bağlıdır (bağımlılık, kullanım ilişkisi).

`USIS` sınıfı `main` metodunu taşır ve bu sınıfların nesnelerini yönetir.

### 7.2 Course sınıfının ArrayList sürümü

Slayttaki kod (ekrandan, 01:05:00):

```java
package nyp09a;
import java.util.*;

public class Course {
    private String code; private String name; private int capacity;
    private ArrayList<Student> students;

    public Course(String code, String name, int capacity) {
        this.code = code; this.name = name; this.capacity = capacity;
        students = new ArrayList<Student>();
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
        students.add(aStudent);
        return true;
    }
```

Hocanın açıklamaları:

- **Alanlar:** `code` ve `name` `String`, `capacity` `int` türündedir. `students` alanının türü `ArrayList`'tir. `ArrayList` jenerik bir sınıftır ve tür parametresi olarak `Student` verilmiştir; listedeki bütün nesneler `Student` türünde olacaktır. Alan burada yalnız tanımlanır, henüz ilklenmez.
- **Kurucu:** Üç parametre alır: dersin kodu, adı ve öğrenci kapasitesi. `ArrayList<Student>` nesnesi ilk kez kurucuda yaratılır ve referansı `students` alanına atanır.
- **`getStudentCount`:** `ArrayList`'in `size()` metodunu çağırır; bu metot listedeki nesne sayısını verir.
- **`addStudent`:** Bir `Student` nesnesi alır ve eklemeden önce iki denetim yapar. Birincisi, o anki öğrenci sayısı kurucuda verilen kapasiteye eşit mi; eşitse öğrenci eklenmez. İkincisi (araya `||` işleci konmuştur), öğrenci listede zaten var mı. Bunun için `findStudent` öğrenci numarasıyla çağrılır; sonuç `null` değilse öğrenci zaten vardır ve eklenmez. İki denetim de geçilirse öğrenci `add` ile eklenir ve `true` döner.

Slaytın devamındaki metotlar hocanın anlatımına göre şöyledir:

- **`findStudent`:** Öğrenci numarasını `String` olarak alır ve `students` listesinde for-each döngüsü kurar. Hoca, for-each'in dizilerde olduğu gibi `ArrayList`, `LinkedList` ve `Vector` gibi her veri yapısında kullanılabildiğini hatırlattı. Döngü listedeki ilk elemanı alıp `Student` türündeki döngü değişkenine atar, gövdede bu öğrencinin numarasını parametreyle karşılaştırır (`compareTo` sonucu `0` ise eşittir) ve eşitse o öğrencinin referansını döndürür. Değilse sonraki öğrenciye geçer. Bütün liste gezilip öğrenci bulunamazsa `null` döner.
- **`increaseCapacity`:** Yeni kapasiteyi o anki kapasiteyle karşılaştırır. Yeni kapasite küçükse hiçbir şey yapmaz, çünkü amaç kapasiteyi artırmaktır, azaltmak anlamsızdır. Büyükse `capacity` alanını yeni değerle günceller.
- **`showClassList`:** `students` listesinde yine for-each kurar ve her öğrencinin bilgilerini yazar.

<!-- BELİRSİZ: ArrayList sürümünün findStudent, increaseCapacity ve showClassList slaytı karelerde yok; bu üç metot altyazıdaki anlatımdan aktarıldı. -->

## 8. Aynı Örneğin Dizi ile Gerçeklenmesi

Hoca aynı problemi bu kez veri yapısı olarak sıradan diziyle yazdı; amaç iki gerçekleme arasındaki farkı göstermekti. Slayttaki kod (ekrandan, 01:10:00 ve 01:20:00):

```java
package nyp09x;
public class Course {
    private String code; private String name; private int capacity, studentCount;
    private Student[ ] students;
    public Course(String code, String name, int capacity) {
        this.code = code; this.name = name; this.capacity = capacity;
        students = new Student[capacity]; studentCount = 0;
    }
    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public int getStudentCount() { return studentCount; }
    public boolean addStudent( Student aStudent ) {
        if( studentCount == capacity || findStudent(aStudent.getNumber()) != null )
            return false;
        students[studentCount] = aStudent;
        studentCount++;
        return true;
    }
    public Student findStudent( String number ) {
        for( int i = 0; i < studentCount; i++ )
            if( students[i].getNumber().compareTo(number) == 0 )
                return students[i];
        return null;
    }
    public void increaseCapacity( int newCapacity ) {
        if( newCapacity <= capacity )
            return;
        Student[ ] geciciDizi = new Student[ newCapacity ];
        for( int i = 0; i < studentCount; i++ )
            geciciDizi[i] = students[i];
        students = geciciDizi;
        capacity = newCapacity;
    }
    public void showClassList( ) {
        System.out.println("Class List of "+code+" "+name);
        System.out.println("Student#  Name, Surname");
        System.out.println("--------  ------------------------------");
        for( Student aStudent : students )
            if( aStudent != null ) //dizi gerçeklemesinde gerekli!
                System.out.println(aStudent.getNumber()+" "+aStudent.getName());
    }
}
```

### 8.1 Alanlar ve kurucu

`code`, `name` ve `capacity` alanları `ArrayList` sürümüyle aynıdır. Fazladan bir `studentCount` alanı vardır. `ArrayList` sürümünde `size()` metodu mevcut nesne sayısını veriyordu; dizide böyle bir metot olmadığı için öğrenci sayısını izleyen ek bir alan tutmak gerekir. `students` bu kez `Student` türünde bir dizidir ve yalnız tanımlanır.

Kurucu üç parametreyi alanlara atar, sonra başlangıç kapasitesiyle bir dizi yaratır ve adresini `students` alanına atar. Başta hiç öğrenci eklenmediği için `studentCount` sıfırlanır. Bütün alanların getter metotları vardır.

### 8.2 addStudent: sayacın iki görevi

Ekleme öncesi denetimler aynıdır: o anki öğrenci sayısı kapasiteye eşitse ya da öğrenci `findStudent` ile zaten bulunuyorsa ekleme yapılmaz. Öğrenci yoksa yeni öğrencinin referansı dizinin `studentCount` indisli hücresine atanır, sonra `studentCount` bir artırılır ve `true` döner.

Hoca burada `studentCount`'un iki amaçla kullanıldığını vurguladı:

- Dizideki öğrenci sayısını her an verir.
- Yeni öğrencinin yazılacağı dizi indisini gösterir.

### 8.3 findStudent: klasik for döngüsü

Bu sürümde klasik `for` döngüsü kullanılır. Hoca döngünün üç bölümünü hatırlattı: ilk bölüm sayacı ilkler (`int i = 0`), son bölüm sayacı her adımda bir artırır, ortadaki koşul bölümü sayacın `studentCount`'a ulaşıp ulaşmadığını denetler. Döngü sıfırıncı indisten başlayarak her hücredeki öğrencinin numarasını alır ve parametreyle karşılaştırır. Eşitse öğrenci bulunmuştur; referansı döndürülür. Dizi bitince bulunamamışsa `null` döner; bu, o numarada öğrenci olmadığını gösterir.

### 8.4 increaseCapacity: diziyi büyütmek

`ArrayList` sürümünde kapasiteyi artırmak için yalnız `capacity` değeri güncelleniyordu. Dizide ise dizinin kendisi de güncellenmelidir. Adımlar:

1. Yeni kapasite o ankinden küçük ya da ona eşitse metot hiçbir şey yapmadan döner.
2. Boyutu yeni kapasite olan ikinci bir dizi yaratılır ve referansı `geciciDizi` değişkenine atanır. Artık bellekte iki dizi vardır: başta yaratılan ve yeni kapasiteli olan.
3. Eski dizideki her öğrenci referansı geçici dizinin aynı indisli hücresine kopyalanır.
4. Bütün referanslar kopyalandıktan sonra yeni dizinin referansı `students` alanına atanır.
5. Son olarak `ArrayList` örneğindeki gibi `capacity` değeri güncellenir.

### 8.5 showClassList

Dizi üzerinde de for-each kurulabilir. Her öğrenci nesnesi alınır ve `null` olup olmadığı denetlenir; `null` değilse bilgileri ekrana yazılır. Slayttaki yorumun söylediği gibi bu denetim dizi gerçeklemesinde gereklidir, çünkü kapasitenin doldurulmamış hücreleri `null`'dır.

Hoca iki gerçeklemeyi yan yana göstermesinin nedenini, aradaki farkın görülmesi olarak açıkladı. Dizi sürümü yeniden yazılıp küçük bir `main` ile çalıştırıldı; kapasite 4'e çıkarıldıktan sonra dördüncü öğrencinin eklenebildiği de denendi.

## 9. Eclipse'te USIS Test Programı

Hoca Eclipse'te `Course` (`ArrayList` sürümü), `Course2` (dizi sürümü), `Student`, `USIS` ve `USIS2` dosyalarını gösterdi; `Student` sınıfı iki sürümde de aynıdır. `USIS` sınıfı `ArrayList` sürümünü kullanır (ekrandan, 01:25:00):

```java
package oop02a;

public class USIS {

    public static void main(String[] args) {
        Course oop = new Course("0112562", "Obj. Or. Prog.", 3);

        Student student1 = new Student("09011034","Student#1");
        if( !oop.addStudent(student1) )
            System.out.println("Problem #1");

        if( oop.addStudent(student1) )
            System.out.println("Problem #2");

        Student student2 = new Student("09011045","Student#2");
        oop.addStudent(student2);

        Student student3 = new Student("09011046","Student#3");
        oop.addStudent(student3);

        Student student4 = new Student("09011047","Student#4");
        if( oop.addStudent(student4) )
            System.out.println("Problem #3");

        if( oop.findStudent("09011046") != student3 )
            System.out.println("Problem #4");

        oop.showClassList();

        System.out.println("End of test");
    }
}
```

Akış:

- Kapasitesi 3 olan bir ders nesnesi yaratılır ve referansı yerel değişkene atanır.
- Birinci öğrenci yaratılıp eklenir. Ekleme başarısız olursa `if` koşulu doğru olur ve "Problem #1" yazılır.
- Aynı öğrenci yeniden eklenmeye çalışılır. `addStudent` öğrencinin zaten derste olup olmadığını `findStudent` ile denetler; varsa `false` döner. Böylece `if` koşulu yanlış olur ve "Problem #2" yazılmaz.
- İkinci ve üçüncü öğrenciler eklenir.
- Dördüncü öğrenci eklenmeye çalışılır; kapasite 3 dolduğu için ekleme `false` döner ve "Problem #3" yazılmaz.
- `findStudent` ile üçüncü öğrencinin numarası aranır. Dönen referans `student3`'ten farklıysa koşul doğru olur; aynı olduğu için koşul yanlıştır ve "Problem #4" yazılmaz.
- Son olarak sınıf listesi yazdırılır.

Konsol çıktısı (ekrandan, 01:25:00):

```text
Class List of 0112562 Obj. Or. Prog.
Student#  Name, Surname
--------  ------------------------------
09011034 Student#1
09011045 Student#2
09011046 Student#3
End of test
```

`USIS2` aynı testi dizi sürümüyle (`Course2`) yapar ve aynı çıktıyı verir (ekrandan, 01:30:00). Hoca ayrıca incelenmek üzere bir `Test` sınıfı daha olduğunu söyledi.

## 10. Kendi Yazdığımız Jenerik Bağlı Liste: ListNode ve List

Hoca `HashMap`'e geçmeden önce bağlı liste örneğini gösterdi. Her bağlı liste liste düğümlerinden oluşur ve liste düğümü jenerik bir sınıftır. Eclipse'teki `List.java` dosyasının başı (ekrandan, 01:30:00):

```java
// Fig. 22.3: List.java
package oop02a.ch22.fig22_03_05;
// class to represent one node in a list
class ListNode< T >
{
   // package access members; List can access these directly
   T data; // data for this node
   ListNode< T > nextNode; // reference to the next node in the list

   // constructor creates a ListNode that refers to object
   ListNode( T object )
   {
      this( object, null );
   } // end ListNode one-argument constructor

   // constructor creates ListNode that refers to the specified
   // object and to the next ListNode
   ListNode( T object, ListNode< T > node )
   {
      data = object;
      nextNode = node;
   } // end ListNode two-argument constructor

   // return reference to data in node
   T getData()
   {
      return data; // return item in this node
   } // end method getData

   // return reference to next node in list
   ListNode< T > getNext()
   {
      return nextNode; // get next node
   } // end method getNext
} // end class ListNode< T >

// class List definition
public class List< T >
{
   private ListNode< T > firstNode;
   ...
```

Her `ListNode` iki veri üyesi taşır: saklanacak jenerik türdeki veri (`data`) ve yine `ListNode` türünde, bir sonraki düğümü gösteren referans (`nextNode`). Tek ve iki parametreli kurucular ile getter metotları vardır.

`List` sınıfı yalnız üç alan tutar: ilk düğümün (baş) ve son düğümün (kuyruk) referansları ile listenin adı. Hoca, baş ve kuyruk izlendiği sürece bir bağlı liste üzerinde her türlü işlemin yapılabileceğini söyledi. Diğer düğümlere şöyle ulaşılır: her düğüm bir sonrakini gösterdiği için baş düğümden başlanır, onun referansıyla sonraki düğüme gidilir ve bu kuyruk düğümüne kadar sürdürülür.

### 10.1 ListTest

`ListTest` sınıfında önce `Integer` tutacak yeni bir liste yaratılır. Bu, içinde ilk ve son düğüm referansları olan bir liste nesnesi oluşturur. Kod ilk çalıştırıldığında `insertAtFront(-1)`, `insertAtFront(0)`, `insertAtBack(1)`, `insertAtBack(5)` çağrıları yapılıyordu; koddaki yorumlara göre çıktılar `0 -1`, `0 -1 1`, `0 -1 1 5` biçimindeydi. Hoca sonra değerleri slayttaki örnekle aynı olacak biçimde değiştirdi (ekrandan, 01:35:00):

```java
list.insertAtFront( 15 );
list.print();
list.insertAtFront( 49 );
list.print();
list.insertAtBack( 73 );
list.print();
list.insertAtBack( 87 );
list.print();
list.insertAtBack( 10 );
list.print();
```

Çıktı:

```text
The list is: 15
The list is: 49 15
The list is: 49 15 73
The list is: 49 15 73 87
The list is: 49 15 73 87 10
```

Baş ve kuyruk referanslarının adım adım değişimi:

| Adım | İşlem | Liste | Baş | Kuyruk |
|---|---|---|---|---|
| 1 | `insertAtFront(15)` | 15 | 15 | 15 |
| 2 | `insertAtFront(49)` | 49 15 | 49 | 15 |
| 3 | `insertAtBack(73)` | 49 15 73 | 49 | 73 |
| 4 | `insertAtBack(87)` | 49 15 73 87 | 49 | 87 |
| 5 | `insertAtBack(10)` | 49 15 73 87 10 | 49 | 10 |

> **Ders sonrası not:** Hoca ikinci adımda başa eklenen değeri "41" diye okudu; ekrandaki kodda ve çıktıda değer 49'dur.

Her eklemede düğümler bir sonraki düğümü gösterecek biçimde bağlanır. Liste sınıfında eleman ekleyen metotların yanında eleman çıkaran `removeFromFront` ve `removeFromBack`, listenin boş olup olmadığını denetleyen `isEmpty` ve düğüm sayısını veren bir metot da vardır. `ListTest`'teki çıkarma bölümü ekranda yorum satırı hâlindeydi (ekrandan, 01:35:00).

## 11. java.util.LinkedList Örneği

Hoca, gösterdiği kendi `List` sınıfıyla Java'nın `java.util` paketindeki `LinkedList` sınıfının aynı fikri gerçeklediğini söyledi; Java kütüphanesindeki sınıfın adı `LinkedList`'tir. `LinkedListTest` sınıfının `main` metodu (ekrandan, 01:40:00):

```java
package oop02a.ch20.fig20_03;
// Fig. 20.3: ListTest.java
import java.util.List;
...

public class LinkedListTest
{
   public static void main( String[] args )
   {
      // add colors elements to list1
      String[] colors =
         { "black", "yellow", "green", "blue", "violet", "silver" };
      LinkedList< String > list1 = new LinkedList< String >();

      for ( String color : colors )
         list1.add( color ); // add to the end

      // add colors2 elements to list2
      String[] colors2 =
         { "gold", "white", "brown", "blue", "gray", "silver" };
      LinkedList< String > list2 = new LinkedList< String >();

      for ( String color : colors2 )
         list2.add( color ); // add to the end

      list1.addAll( list2 ); // concatenate lists

      list2 = null; // release resources
      printList( list1 ); // print list1 elements

      convertToUppercaseStrings( list1 ); // convert to uppercase string

      printList( list1 ); // print list1 elements

      System.out.print( "\nDeleting elements 4 to 6..." );
      removeItems( list1, 4, 7 ); // remove items 4-6 from list

      printList( list1 ); // print list1 elements

      printReversedList( list1 ); // print list in reverse order
   } // end main
```

Yardımcı metotlar (ekrandan, 01:45:00):

```java
   // locate String objects and convert to uppercase
   private static void convertToUppercaseStrings( LinkedList< String > list )
   {
      ListIterator< String > iterator = list.listIterator();

      while ( iterator.hasNext() )
      {
         String color = iterator.next(); // get item
         iterator.set( color.toUpperCase() ); // convert to upper case
      } // end while
   } // end method convertToUppercaseStrings

   // obtain sublist and use clear method to delete sublist items
   private static void removeItems( LinkedList< String > list,
      int start, int end )
   {
      list.subList( start, end ).clear(); // remove items
   } // end method removeItems

   // print reversed list
   private static void printReversedList( LinkedList< String > list )
   {
      ListIterator< String > iterator = list.listIterator( list.size() );

      System.out.println( "\nReversed List:" );

      // print list in reverse order
      while ( iterator.hasPrevious() )
         System.out.printf( "%s ", iterator.previous() );
   } // end method printReversedList
```

Hocanın açıklamaları:

- `add` metodu listenin sonuna bir nesne ekler; kendi listemizdeki `insertAtBack` gibidir. Renk dizisi üzerinde for-each kurularak her renk listeye eklenir.
- `addAll` başka bir metottur; bir bağlı listeyi diğerinin sonuna ekleyerek ikisini birleştirir. Burada `list2`'nin bütün elemanları `list1`'in sonuna eklenir. Ardından `list2`'ye `null` atanır; artık `list2` hiçbir şeyi göstermez.
- `ListIterator` da `java.util` altında bir yardımcı sınıftır ve bağlı listenin elemanları üzerinde gezinmeyi sağlar. Listenin `listIterator()` metodu bir yineleyici verir. `while` döngüsünde `hasNext()` gezilecek nesne kalmayana kadar sürer. Bu örnekte her eleman büyük harfe çevrilir ve `set` ile aynı listeye geri yazılır.
- Liste elemanları silinebilir ve listenin tersi yazdırılabilir.

Çıktı (ekrandan, 01:45:00):

```text
list:
black yellow green blue violet silver gold white brown blue gray silver

list:
BLACK YELLOW GREEN BLUE VIOLET SILVER GOLD WHITE BROWN BLUE GRAY SILVER

Deleting elements 4 to 6...
list:
BLACK YELLOW GREEN BLUE WHITE BROWN BLUE GRAY SILVER

Reversed List:
SILVER GRAY BLUE BROWN WHITE BLUE GREEN YELLOW BLACK
```

Kod derlenip çalıştırıldı ve aynı çıktı alındı. `subList(4, 7)` 4, 5 ve 6 indisli elemanları (`VIOLET`, `SILVER`, `GOLD`) kapsar; bitiş indisi dahil değildir.

> **Hocanın vurgusu:** Bağlı liste veri yapılarındaki önemli sınıflardan biridir; `LinkedList`'in bütün metotlarını öğrenmeniz gerekir. `LinkedListTest` sınıfının `convertToUppercaseStrings`'ten sonraki kısmını ve `ArrayListTest` sınıfını kendiniz inceleyin.

`ArrayListTest` sınıfında `add` ve `size` dışında, `ArrayList` üzerinde gezinmek için yineleyici (iterator) kullanımı da vardır.

## 12. Map Veri Yapısı: HashMap ve Hashtable

### 12.1 Neden map?

Şimdiye kadar görülen `ArrayList`, `LinkedList` ve `Vector` her elemanda tek bir veri öğesi tutar. Veriyi bellekte anahtar-değer (key-value) çiftleri olarak tutmak istenirse map adlı başka bir veri yapısı kullanılır. Hoca şemada bir tarafın liste veri yapılarını, diğer tarafın map veri yapısını gösterdiğini belirtti.

Slayttaki bilgiler (ekrandan, 01:50:00):

- Map veri yapısı, var olan bir elemana benzersiz tanımlayıcısıyla kolayca ulaşmayı sağlar. Bu işlem map yapılarında dizi ve liste yapılarına göre çok daha hızlıdır.
- Eleman = değer (value), benzersiz tanımlayıcı = anahtar (key).

### 12.2 java.util içindeki map hiyerarşisi

Slayttaki diyagram (ekrandan, 01:50:00):

- `«interface» Map<K,V>` metotları:
  - `+ get(key : Object) : V`
  - `+ put(key : K, value : V) : V`
  - `+ remove(key : Object) : V`
  - `+ values() : Collection<V>` (not: for-each döngüsüne olanak verir)
  - `+ isEmpty() : boolean`
  - `+ size() : int`
  - `+ containsKey(k : Object) : boolean`
  - `+ containsValue(v : Object) : boolean`
- `AbstractMap<K,V>` `Map<K,V>`'yi gerçekler (kesikli ok).
- `HashMap<K,V>` `AbstractMap<K,V>`'den türer (düz ok). Notu: thread-unsafe.
- `Hashtable<K,V>` `Map<K,V>`'yi gerçekler (kesikli ok). Notu: thread-safe.
- Ek not: çoklu thread (multithreading) konusu ileride işlenecek.

Hocanın öğrenilmesini istediği iki sıradan sınıf `HashMap` ve `Hashtable`'dır. İkisinin metotları tamamen aynıdır. Tek fark `Hashtable`'ın thread-safe olmasıdır: birden çok thread onun verilerine aynı anda sorunsuz erişebilir. `HashMap` thread-unsafe'tir; aynı anda yalnız bir thread kullanmalıdır, birden çok thread kullanılırsa senkronizasyon sorunu çıkar.

### 12.3 Anahtar-değer mantığı

Map yapısına veri koyarken veri bir anahtarla ilişkilendirilir. Anahtar da değer de birer nesnedir. Veri koymak için anahtar-değer çifti verilir; değeri almak için anahtar verilir ve veri yapısı o anahtara karşılık gelen değeri döndürür.

## 13. Course Örneğinin HashMap ile Yazılması ve MapTest

### 13.1 HashMap'li Course

Slayttaki kod (ekrandan, 01:55:00):

```java
package nyp09b;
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
```

Hocanın açıklamaları:

- `students` alanı bu kez `HashMap`'tir. `HashMap` iki parametreli jenerik bir sınıftır: birinci öğe (anahtar) `String`, ikinci öğe (değer) `Student` türündedir.
- Kurucuda `code`, `name` ve `capacity` ilklenir, sonra `HashMap` nesnesi yaratılır. Nesne yaratılırken tür imzası, `students` değişkeninin tanımındakiyle tamamen aynı olmalıdır.
- `getStudentCount`, `ArrayList`'teki gibi veri yapısının `size()` metodunu çağırır.
- `addStudent` önce kapasitenin dolup dolmadığını, sonra öğrencinin derste olup olmadığını denetler. Ekleme `put` ile yapılır: birinci argüman `String` türündeki öğrenci numarası, ikinci argüman öğrenci nesnesidir. Böylece öğrenci, numarasıyla ilişkilendirilerek veri yapısına konur.
- `findStudent`: öğrenciler numaralarıyla eklendiği için arama map'in `get` metoduyla yapılır. Öğrenci varsa nesne olarak döner, yoksa `null` döner.
- `increaseCapacity`: `ArrayList` örneğiyle tamamen aynıdır.
- `showClassList`: map'in `values()` metodu bütün değerleri bir veri yapısı olarak verir. Değerler öğrenci nesneleri olduğu için bu yapı üzerinde for-each kurulur ve her öğrencinin bilgileri yazılır.

Hoca, `HashMap` ile `Course` sınıfının sözdiziminin çok daha basitleştiğini, yazılan kod miktarının `ArrayList` sürümünden de dizi sürümünden de az olduğunu söyledi. `HashMap`'li `Course`, aynı `Student` sınıfı ve bir `USIS` örneği ders sayfasındaki kodlarda bulunur.

### 13.2 MapTest

`MapTest` sınıfı (ekrandan, 02:00:00):

```java
package oop02b;

import java.util.HashMap;
...

public class MapTest {

    public MapTest() {
        // TODO Auto-generated constructor stub
    }

    @SuppressWarnings("rawtypes")
    public static void main(String[] args) {

        Map mymap = new HashMap();

        mymap.put("1","one");

        mymap.put("1",new Integer(1));

        mymap.put("1","surely not one");

        System.out.println(mymap.get("1"));
    }

}
```

Burada `HashMap` nesnesi yaratılırken tutacağı jenerik türler verilmemiştir; bu yüzden bu map her türden anahtar-değer çiftini tutabilir.

Değişkenin türü neden `HashMap` değil de `Map`'tir? Hoca, ebeveynin, çocuk nesnenin beklendiği her yerde kullanılabildiğini hatırlattı. `HashMap` ve `Hashtable` `Map` arayüzünü gerçeklediği için `Map` onların ebeveynidir; çocuk sınıftan bir nesne yaratıldığında tür olarak ebeveyn kullanılabilir.

Sonra aynı `"1"` anahtarına önce `"one"` değeri, sonra bir `Integer`, sonra yine bir `String` konur. Program çalıştırıldığında ekranda, bu anahtara en son konan değer görünür: `surely not one`. Kod çalıştırılarak bu sonuç doğrulandı (yeni JDK'larda `new Integer(1)` için "deprecated" uyarısı da verilir).

> **Ek bilgi (derste anlatılmadı):** `put` metodu, anahtar zaten varsa eski değeri döndürür ve yerine yenisini yazar. Bu yüzden bir map'te her anahtar en fazla bir değerle eşlenir. Bir anahtarın var olup olmadığını değeri almadan denetlemek için `containsKey` kullanılabilir.

## 14. Veri Yapılarının Toplu Karşılaştırması

Hoca dersi bu veri yapılarını yeniden özetleyerek bitirdi:

| Yapı | Arayüz | Verinin bellekte tutuluşu | Thread güvenliği | Not |
|---|---|---|---|---|
| `LinkedList` | `List` | Bağlı yapı | Yok | Hızlı ekleme/silme, rastgele erişim yok |
| `ArrayList` | `List` | Dizi | Yok | Hızlı rastgele erişim |
| `Vector` | `List` | Dizi | Var | Metotları `ArrayList` ile aynı |
| `HashMap` | `Map` | Anahtar-değer | Yok | Ekleme `put`, alma `get` |
| `Hashtable` | `Map` | Anahtar-değer | Var | Metotları `HashMap` ile aynı |

Hocanın özeti: `LinkedList` ve `ArrayList` ikisi de liste arayüzünü gerçekleyen sıradan sınıflardır. `LinkedList` veriyi bağlı yapıda, `ArrayList` dizi olarak tutar, ama liste arayüzünü gerçeklediği için `ArrayList` de aynı metotları sunar. `Vector`, `ArrayList` ile tamamen aynıdır; neden aynı veri yapısı için iki sınıf olduğu sorusunun cevabı thread güvenliğidir. `Vector` birden çok thread ile kullanılabilir, `ArrayList` ise tek thread ile kullanılmalıdır. Aynı ilişki `Hashtable` ile `HashMap` arasında da vardır.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:49:00): `Vector` ile `ArrayList`'in metotları tamamen aynıysa, aynı veri yapısı için neden iki ayrı sınıf vardır?

> **Çözüm (derste verildi):** `Vector` thread-safe'tir, yani birden çok thread aynı anda kullanabilir; `ArrayList` thread-safe değildir ve tek thread ile kullanılmalıdır. `Hashtable` ile `HashMap` arasındaki fark da aynıdır.

**Soru 2** (derste sözlü, 01:59:53): `MapTest` örneğinde nesne `HashMap` olarak yaratıldığı hâlde değişkenin türü neden `Map` yazılabilmiştir?

> **Çözüm (derste verildi):** `HashMap` (ve `Hashtable`) `Map` arayüzünü gerçekler, yani `Map` onun ebeveynidir. Ebeveyn tür, çocuk sınıf nesnesinin beklendiği her yerde değişken türü olarak kullanılabilir.

**Soru 3** (ekrandan, 02:00:00): Aşağıdaki kod ne yazar?

```java
Map mymap = new HashMap();
mymap.put("1","one");
mymap.put("1",new Integer(1));
mymap.put("1","surely not one");
System.out.println(mymap.get("1"));
```

> **Çözüm (derste verildi):** `surely not one`. Üç `put` da aynı `"1"` anahtarını kullanır; her `put` önceki değerin üzerine yazar ve en son konan değer kalır. Sonuç çalıştırılarak doğrulandı.

**Soru 4** (ekrandan, 01:25:00): `USIS` programında kapasite 3'tür. `student1` iki kez, ardından `student2`, `student3` ve `student4` eklenmeye çalışılır. Hangi "Problem" satırları yazılır ve sınıf listesinde kaç öğrenci görünür?

> **Çözüm (derste verildi):** Hiçbir "Problem" satırı yazılmaz. İkinci `student1` eklemesi öğrenci zaten var olduğu için, `student4` eklemesi kapasite dolu olduğu için `false` döner; `findStudent("09011046")` `student3`'ü döndürür. Listede üç öğrenci görünür, ardından `End of test` yazılır.

**Soru 5** (ekrandan, 01:40:00 ve 01:45:00; hoca incelemeyi ödev olarak bıraktı): `LinkedListTest` programında birleştirilmiş ve büyük harfe çevrilmiş listeye `removeItems(list1, 4, 7)` uygulandıktan sonra liste nedir, ters sırada nasıl yazılır?

> **Çözüm (programın çıktısı derste ekranda gösterildi):** `subList(4, 7).clear()` 4, 5 ve 6 indisli `VIOLET`, `SILVER`, `GOLD` elemanlarını siler. Kalan liste: `BLACK YELLOW GREEN BLUE WHITE BROWN BLUE GRAY SILVER`. Ters sırada: `SILVER GRAY BLUE BROWN WHITE BLUE GREEN YELLOW BLACK`. Sonuç çalıştırılarak doğrulandı.

## Dersin Toparlaması

Ders, jenerik programlamanın tek bir kodu farklı türlerle kullanma fikriyle başladı. `Object` alanlı `Box2` ile jenerik `Box<E>` karşılaştırıldı; tür parametresinin nasıl verildiği, verilmediğinde ham türün her nesneyi tutabildiği ve birden çok tür parametreli sınıflarla jenerik arayüzlerin nasıl yazıldığı görüldü. Bu temel üzerine veri yapıları tanıtıldı: bağlı listenin düğüm yapısı, baş ve kuyruk düğümleri, diziye göre üstünlükleri ve eksikleri anlatıldı. Ardından `List` arayüzünün `LinkedList`, `ArrayList` ve `Vector` gerçeklemeleri ile `Map` arayüzünün `HashMap` ve `Hashtable` gerçeklemeleri karşılaştırıldı.

Aynı `Course`-`Student` bire-çok ilişkisi dizi, `ArrayList` ve `HashMap` ile üç kez yazılarak veri yapısı seçiminin koda etkisi gösterildi: dizide sayaç ve kapasite büyütme elle yazılırken liste ve özellikle map ile kod kısalır. Hoca, `LinkedListTest`, `ArrayListTest` ve `MapTest` sınıflarının incelenmesini istedi ve bir sonraki derste istisna yönetimi (exception handling) konusuna geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
