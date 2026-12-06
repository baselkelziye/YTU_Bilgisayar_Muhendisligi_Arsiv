# Ders 12 Genişletilmiş Notu: Jenerik Sınıflar ve Koleksiyonlar: LinkedList, ArrayList ve HashMap

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Jenerik Programlama ve Neden Koleksiyonlar
- 2. Bağlı Liste (LinkedList)
- 3. ArrayList Sınıfı ve Metotları
- 4. Koleksiyon Hiyerarşisi
- 5. ArrayList Örneği: Student, Course, USIS
- 6. Map, HashMap ve Hashtable
- 7. HashMap Örneği: Aynı Uygulamanın Yeni Sürümü
- 8. Temel Veri Yapılarının Karşılaştırması
- Örnek Sorular
- Dersin Toparlaması

## 1. Jenerik Programlama ve Neden Koleksiyonlar

Dersin konusu jenerik sınıflar ve Java'nın hazır veri yapılarıdır. Slaytın başlığı "Generic Classes and Data Structures in Java" olup maddeleri "Generic programming", "LinkedList", "Self-referential class objects" ve "The first (head) and the last (tail) nodes" şeklindedir (ekrandan, 00:20:00).

Hoca `ArrayList`, `LinkedList` gibi yapıları aslında dönemin ilk haftalarında kullandırmaya başladığını hatırlattı. Bunun nedeni, öğrencilerin örnek ve proje yaparken C gibi orta seviye dillerden alışık oldukları klasik dizilere takılı kalmasıdır. Java'da denemelerin neredeyse tamamının bu hazır koleksiyon sınıflarıyla yapılması beklenir. Bu derste aynı yapıların ayrıntılarına bir örnek üzerinden bakıldı.

Bu sınıflara "jenerik" denmesinin nedeni, eleman türlerinin bir tür parametresiyle verilmesidir: `ArrayList<Student>` öğrencilerden oluşan bir liste, `HashMap<Integer, Student>` tamsayı anahtarlı öğrenci tablosudur. Slaytlardaki `<E>` harfi "element"ten gelir; listedeki her bir elemana element denir.

> **Ek bilgi (derste anlatılmadı):** Tür parametresi derleme zamanında denetlenir. `ArrayList<Student>` listesine `Student` olmayan bir nesne eklemeye çalışmak derleme hatası verir ve `get` ile alınan eleman için ayrıca tür dönüştürme (cast) gerekmez.

## 2. Bağlı Liste (LinkedList)

### 2.1 Yapı

Hoca bağlı liste veri yapısının ayrıntısına girmedi, çünkü veri yapıları dersinde görülüyor; yalnız kısa bir özet verdi. Bağlı listede elemanlar belirli bir ölçüte (büyüklük, alfabetik sıra vb.) göre ya da herhangi bir ölçüt olmadan birbirine bağlanır (linklenir). Her eleman bir sonraki elemana referans verir; bu yüzden düğüm sınıfları kendi sınıflarına referans veren sınıflardır (self-referential class).

Listenin bir başlangıç noktası (head) ve bir bitiş noktası (tail) vardır. Başlangıç bilinince onun gösterdiği bağlantı izlenir, oradan bir sonrakine geçilir ve böyle devam edilir. Son elemanın gidebileceği bir sonraki eleman olmadığı için onun bağlantısı bir yeri göstermez; liste orada durur. Bağlantıları göstermenin en verimli yolu işaretçilerdir (pointer); Java'da da benzer bir referans yapısı kullanılır.

Elemanların tamsayı olması gerekmez; bir sınıftan türetilmiş alt sınıf nesneleri gibi bileşik (kompozit) nesneler de listeye konabilir.

### 2.2 Avantajları

Bağlı listenin en büyük avantajı ekleme ve silmenin ucuz olmasıdır. Sıralı bir diziye yeni bir eleman ortaya ya da başa eklenecekse, arkadaki bütün elemanların yeri değiştirilmelidir. Bağlı listede ise yalnız iki bağlantının yeri değiştirilir. Listeyi büyütmenin de ek bir maliyeti yoktur. Hoca sıralama algoritmalarının da bu tür yapılar üzerinde verimli çalıştığını ekledi.

Liste, baştan başlayıp bağlantılar izlenerek dolaşıldığında bütün elemanlar gezilmiş olur; bu doğal bir yineleme (iterative) yapısı sağlar. Listede arama, sıralama ya da bir elemanı bulup düzenleme gibi işler için liste içinde gezinmek gerekir; Java bunun için bir iterator nesnesi sunar. Ayrıca listenin indisleri kullanılarak da elemanlara erişilebilir.

### 2.3 Bağlı Liste Türleri

Slayt (ekrandan, 00:25:00) iki türü listeler:

- Single-linked list: yalnız tek yönde dolaşılır. Her düğüm yalnız kendisinden sonrakine referans verir.
- Doubly-linked list: hem ileri hem geri dolaşılabilir. Her düğüm sonrakine ek olarak öncekine de referans verir.

Hoca bir de dairesel (circular) bağlı listeden söz etti. Normal tek ya da çift bağlı listede listenin nereden başladığı ayrı bir değişkende tutulur ve son eleman (tail) hiçbir yere bağlanmaz. Dairesel listede ise son eleman yeniden ilk elemana bağlanır, böylece liste bir çember gibi dolaşılır.

Java'da bu yapıyı sağlayan sınıf `java.util` altındadır ve parametresiz bir kurucuyla oluşturulup sonra istenildiği gibi doldurulabilir.

> **Ders sonrası not:** Hoca bu sırada sınıfın tek bağlı (single linked) liste yaptığını söyledi. Java'nın `LinkedList` sınıfı çift bağlıdır; dersin sonundaki özet slaytı da "Doubly-linked" der (ekrandan, 01:05:00).

## 3. ArrayList Sınıfı ve Metotları

### 3.1 ArrayList ile LinkedList farkı

`LinkedList` ve `ArrayList` temelde farklı veri yapılarıdır, ama kullanım biçimleri benzerdir. `ArrayList`, C ya da Pascal gibi dillerdeki dizi mantığıyla kullanılır: 0. indisten başlayıp n. indise kadar giden bir dizi düşünülebilir, Java'da buna liste denir. `LinkedList` ise bağlantılardan oluşur. Hoca bir de `Vector` sınıfı olduğunu, onun da `ArrayList` gibi bir yapı olduğunu, farkını dersin sonunda anlatacağını söyledi.

Hoca eskiden `List` diye bir yapı olduğunu, sonra `ArrayList`'in çıkıp Java'nın yeni sürümlerinin onu önerdiğini anlattı.

> **Ders sonrası not:** Java'da `List` bir arayüzdür (`ArrayList` ve `LinkedList` onu gerçekler). `ArrayList`'ten önce kullanılan eski dizi tabanlı sınıf büyük olasılıkla `Vector`'dür.

### 3.2 Temel metotlar

Slayt (ekrandan, 00:30:00) şu metotları verir:

| Metot | Açıklama (slayttan) |
|---|---|
| `add(<T> object)` | Listenin sonuna `T` türünde bir eleman ekler. |
| `<T> get(int i)` | i'nci elemanı döndürür. |
| `int size()` | Listedeki eleman sayısını döndürür. |
| `ensureCapacity(int size)` | Gerekirse bu `ArrayList` nesnesinin kapasitesini artırır. |
| `trimToSize()` | Kapasiteyi listenin o anki boyutuna indirir. |
| `set(int i, <T> element)` | Belirtilen konumdaki elemanı verilen elemanla değiştirir. |
| `remove(int i)` | i'nci elemanı listeden siler. |

Slaytın son maddesi: "If the current size is less than i, an IndexOutOfBoundsException is thrown (unchecked)."

Hoca bu metotları tek tek açıkladı. Yeni eleman eklemek için `add`, bir indisteki elemanı okumak için `get` kullanılır; o anki boyut `size` ile öğrenilir. `add` yapıldıkça listenin boyutu dinamik olarak kendini ayarlar; dönemin başında anlatıldığı gibi bellek yönetimiyle ilgili işleri Java sanal makinesi (JVM) üstlenir. Kapasite belli bir oranda büyütülmek istenirse `ensureCapacity`, o anki eleman sayısına indirilmek istenirse `trimToSize` kullanılır.

`set` için hoca basit bir değişken benzetmesi yaptı: değeri 3 olan bir `A` değişkenine 5 atanırsa 3 kaybolur. Beş elemanlı bir listenin üçüncü elemanı `set` ile değiştirilirse eski değer de böyle kaybolur; eski değer gerekiyorsa önce geçici (temp) bir değişkene alınmalıdır. `remove` ile indis ya da nesne verilerek silme yapılır.

`set`, `remove` ve `get` işlemlerinde en sık karşılaşılan istisna `IndexOutOfBoundsException`'dır; listenin boyutundan daha ileri bir yere erişilmeye çalışıldığını gösterir. Genellikle son elemana erişirken olur: liste 10 elemanlıysa son eleman 9. indistedir, çünkü indisler 0'dan n-1'e gider.

### 3.3 IDE'de görülen diğer metotlar

Hoca daha sonra örnek kod içinde `students.` yazıp Eclipse'in öneri listesini açtı (ekrandan, 00:45:00). Listede `addAll(Collection<? extends Student> c)`, `addAll(int index, Collection<? extends Student> c)`, `clear()`, `clone()`, `contains(Object o)`, `containsAll(Collection<?> c)`, `ensureCapacity(int minCapacity)`, `equals(Object o)`, `forEach(Consumer<? super Student> action)` ve `get(int index)` görünür. `get` için açılan belgede, indis aralık dışındaysa (`index < 0 || index >= size()`) `IndexOutOfBoundsException` fırlatıldığı yazar.

Hocanın anlattığı kullanım alanları:

- Belirli bir indise eleman eklemek (`add(int, E)`).
- Başka bir listenin tamamını eklemek (`addAll`): örneğin A dersini alan öğrencilerle B dersini alanları birleştirmek ya da B'yi A'nın üzerine eklemek.
- Bir nesnenin listede olup olmadığını (`contains`) ya da bir listenin elemanlarının başka bir listede bulunup bulunmadığını (`containsAll`) denetlemek.
- Bir nesnenin kaçıncı indiste olduğunu (`indexOf`) ve aynı nesne birden çok yerdeyse en son hangi indiste olduğunu (`lastIndexOf`) bulmak.
- Listenin boş olup olmadığını öğrenmek (`isEmpty`), listeyi dolaşmak (`iterator`, `forEach`).
- Silme: tek eleman, bir grup eleman ya da belli bir koşulu sağlayan elemanlar (`removeIf`).
- Sıralama: karşılaştırma ölçütünü tanımlayan bir `Comparator` nesnesi oluşturup `sort` metoduna parametre olarak vermek.
- Listeyi parçalara ayırmak (`subList`), her elemanı nesne olan sıradan bir diziye çevirmek (`toArray`), metne çevirmek (`toString`).

Bazı metotlar iş parçacıklarıyla (thread) ilgilidir; hoca onları o konunun anlatılacağı haftaya bıraktı. Gerekirse metotlar elle de yazılabilir.

> **Hocanın vurgusu:** Sınıfta hazır bir metot varsa mümkün olduğunca onu kullanmak gerekir; nesneye yönelik yaklaşımın temel amacı budur.

## 4. Koleksiyon Hiyerarşisi

Hoca bir hiyerarşi slaytı üzerinden, birçok yapının `Iterable` arayüzünden türediğini anlattı. Koleksiyon (collection), verileri bir arada tutan yapılar demektir. Listeler tarafında `AbstractList` altında bir yanda bağlı liste, bir yanda `Vector`, bir yanda `ArrayList` bulunur. Hepsi `java.util` paketindedir. `Vector` ile `ArrayList` neredeyse aynıdır; farkları iş parçacıkları anlatılırken ele alınacaktır. <!-- BELİRSİZ: hiyerarşi slaytı karelerde yok; sınıf adları yalnız altyazıdan alındı. -->

> **Ek bilgi (derste anlatılmadı):** Standart hiyerarşide `Iterable` → `Collection` → `List` arayüzleri vardır; `AbstractList` bu arayüzü kısmen gerçekleyen soyut sınıftır. `ArrayList` ve `Vector` doğrudan `AbstractList`'ten, `LinkedList` ise `AbstractSequentialList` üzerinden türer.

## 5. ArrayList Örneği: Student, Course, USIS

Örnekte üç sınıf vardır: `Course` (ders), `Student` (öğrenci) ve `USIS` (öğrencilerin derslere kaydını yöneten sistem). Öğrenciler derslere kaydolur, `USIS` bunu denetler. Hoca dönemin başından beri birçok şey öğrenildiği için `ArrayList`'lere bu gözle tekrar bakmanın değerli olduğunu söyleyip Eclipse'e geçti. Projede `AutomatedTestEvaluation.java` ve `ManualTestEvaluation.java` adlı test sınıfları da görünür (ekrandan, 00:35:00).

### 5.1 Student sınıfı

Hoca sınıfın temel öğelerini hatırlattı: sınıfın nitelikleri (attribute) ve metotları vardır; en temel metotlar getter ve setter'lardır; sınıflar birbirinin alt ya da üst sınıfı olacak şekilde bağlanabilir.

```java
package nyp11a;

public class Student {
    private String number;
    private String name;

    public Student(String no, String name) {
        this.number = no;
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }
}
```

(ekrandan, 00:35:00)

Değerler kurucuda atandığı için ayrıca setter yazılmamıştır.

### 5.2 Annotation ile getter/setter üretimi

Hoca burada annotation'larla ilgili pratik bir sorunu anlattı: başka bir yerde yazılmış, yüzlerce sınıflı bir Java projesi derlenemeyebilir. Bunun yaygın bir nedeni, sınıflarda getter, setter ve kurucuların elle yazılmayıp annotation'larla (`@` ile başlayan, derleyiciye ne istendiğini anlatan ifadeler) üretilmesidir. Derleme yapılan ortamda bu annotation'ları tanıyan eklenti (plug-in) yoksa hiçbir getter ya da setter kullanılamaz ve bütün proje hata verir.

İki nitelikli bir sınıfta getter, setter ve kurucu çok yer kaplamaz; ama 50 nitelikli bir sınıfta bunları tek tek yazmak yerine annotation kullanmak mantıklıdır. Böyle bir kod alındığında yapılacak şey eksik metotları elle eklemek değil, ilgili eklentiyi bulup kodu onunla derlemektir; çünkü kodun güncel sürümü her geldiğinde metotları yeniden eklemek mümkün değildir. Bu derste getter ve setter'lar, kavramlar iyice görülsün diye elle yazılmaktadır.

> **Ek bilgi (derste anlatılmadı):** Getter ve setter'ları annotation ile üreten en yaygın Java kütüphanesi Lombok'tur (`@Getter`, `@Setter`, `@AllArgsConstructor` vb.). Hocanın sözünü ettiği yapı büyük olasılıkla budur; IDE'de çalışması için ilgili eklentinin ya da derleme aracı bağımlılığının kurulması gerekir.

### 5.3 Course sınıfı ve ArrayList alanı

`Course` sınıfında dersin kodu ve adı (`String`), kapasitesi (en fazla kaç öğrenci alabileceği, `int`) ve öğrenciler (`ArrayList<Student>`) vardır (ekrandan, 00:40:00). Listenin her elemanı bir öğrencidir.

Hoca burada Java'nın temel bir ilkesine dikkat çekti. C'de diziler genellikle ilkel türleri tutar; yapı (struct) dizileri ve işaretçiler bile karmaşık gelebilir. Java'da ise bir sınıfın ya da başka bir koleksiyonun listesi rahatça oluşturulabilir: örneğin 15 tane `ArrayList`, bir `LinkedList` içinde tutulabilir.

```java
package nyp11a;
import java.util.*;

public class Course {
    private String code;
    private String name;
    private int capacity;
    private ArrayList<Student> students;

    public Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        students = new ArrayList<Student>();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getStudentCount() {
        return students.size();
    }
    // findStudent, addStudent, increaseCapacity, showClassList aşağıda
}
```

(ekrandan, 00:40:00)

> **Hocanın vurgusu:** `ArrayList` bir sınıftır; kullanılmadan önce `new` ile kurucusu çağrılıp bir örneği (instance) oluşturulmalıdır. Oluşturulmamış listeye değer yazılamaz. Bunun için en uygun yer, listeyi nitelik olarak kullanan sınıfın kurucusudur; gerekirse başka bir metotta da oluşturulabilir.

**Soru:** `code` da bir `String`, ama onu `new String` ile oluşturmuyoruz; neden? **Cevap:** `String` o şekilde gerçeklenmiş bir sınıftır; ona doğrudan değer atanabilir. İlkel tür değildir, ama bir veri türü gibi çalışır.

`getStudentCount`, listenin `size()` metodunu kullanır: dersin kapasitesi 30 olabilir, ama dersi o an kaç öğrencinin aldığı `students.size()` ile öğrenilir. Hoca bazı türlerde bunun `length` olduğunu, burada `size` olduğunu hatırlattı.

### 5.4 findStudent ve addStudent

```java
public Student findStudent(String number) {
    for (Student aStudent : students)
        if (aStudent.getNumber().compareTo(number) == 0)
            return aStudent;
    return null;
}

public boolean addStudent(Student aStudent) {
    if (getStudentCount() == capacity || findStudent(aStudent.getNumber()) != null)
        return false;
    students.add(aStudent);
    return true;
}
```

(ekrandan, 00:45:00; kısmen görünür, eksik koşullar anlatıma göre tamamlandı) <!-- BELİRSİZ: iki metodun koşul satırları karede açılır öneri penceresinin altında kalıyor; yapı hocanın anlatımından kuruldu. -->

`findStudent` UML diyagramında tasarlandığı gibi öğrenci numarasını alır (öğrencinin kendisi de parametre olabilirdi) ve öğrenciyi döndürür. for-each döngüsü listedeki her öğrenci için çalışır: 15 öğrenci varsa ilkinden başlar, numarayı gelen numarayla `compareTo` ile karşılaştırır. `compareTo` eşitlikte 0 döndürür; o zaman öğrenci bulunmuştur ve hemen döndürülür. Bulunamazsa bir sonrakine geçilir, liste bitinceye kadar böyle gider. Liste bitip öğrenci bulunamazsa döngüden sonraki `return null` çalışır; `null` bir nesne yerine döndürülebilir.

`addStudent` ekleyip ekleyemediğini `boolean` olarak döndürür. Hoca dönen değeri kullanmanın zorunlu olmadığını, ama ekleme ve bulma gibi metotların değer döndürüp bunun denetlenmesinin iyi olduğunu söyledi. Ekleme iki durumda yapılmaz: dersin kapasitesi doluysa (`getStudentCount() == capacity`) ya da öğrenci daha önce eklenmişse. İkinci durum, eklenecek öğrencinin numarasıyla `findStudent` çağrılıp sonucun `null`'dan farklı olup olmadığına bakılarak anlaşılır. İki durumda da `false` döner; aksi halde öğrenci `add` ile listeye eklenir ve `true` döner.

> **Hocanın vurgusu:** Listeye eklenemeyen öğrenci nesnesi yok olmaz. `main`'de oluşturulan `Student` nesnesi listeye girmese bile hâlâ vardır ve kullanılabilir.

### 5.5 increaseCapacity ve showClassList

`increaseCapacity` kapasiteyi artırır. Verilen değer gerekli koşulu sağlıyorsa kapasite güncellenir; mevcut kapasiteden küçük bir değer verilirse (örneğin kapasite 30 iken 20) güncelleme yapılmaz. `showClassList` ise dersin bilgilerini ve öğrenci listesini ekrana yazar. <!-- BELİRSİZ: iki metodun gövdesi karelerde yok. -->

`showClassList` çıktısı (ekrandan, 00:35:00 ve 00:55:00) şu biçimdedir (öğrenci numaraları ve adları burada genel değerlerle değiştirildi):

```text
Class List of BLM2012 Object Oriented Programming
Student#  Name, Surname
--------  ----------------------------
<numara>  <ad soyad>
...
```

### 5.6 USIS sınıfı: elle yazılmış test

`USIS` sınıfında yalnız `main` metodu vardır. Kod ekrandan alındı (ekrandan, 00:50:00 ve 00:55:00); kodda gerçek kişi adı gibi görünen örnek adlar ve numaralar burada genel değerlerle değiştirildi:

```java
package nyp11a;

public class USIS {
    public static void main(String[] args) {
        Course oop = new Course("BLM2012", "Object Oriented Programming", 30);

        Student ogrenci1 = new Student("1001", "Öğrenci A");
        if (!oop.addStudent(ogrenci1))
            System.out.println("Problem #1");

        if (oop.addStudent(ogrenci1))
            System.out.println("Problem #2");

        Student ogrenci2 = new Student("1002", "Öğrenci B");
        oop.addStudent(ogrenci2);

        Student ogrenci3 = new Student("1003", "Öğrenci C");
        oop.addStudent(ogrenci3);

        Student ogrenci4 = new Student("1004", "Öğrenci D");
        if (!oop.addStudent(ogrenci4))
            System.out.println("Problem #3");

        if (oop.findStudent("1003") != ogrenci3)
            System.out.println("Problem #4");

        System.out.println("End of Test");

        Student std = new Student("2001", "Öğrenci E");
        oop.addStudent(std);

        Student ayniNumara = new Student("2001", "Öğrenci F");
        oop.addStudent(ayniNumara); //bunu yapabilmemiz bir sorun olacaktır!

        if (oop.findStudent("2001") == ayniNumara)
            System.out.println("Problem #5");

        if (oop.findStudent("2001") != std)
            System.out.println("Problem #6");
        // ardından öğrenci listesi ekrana yazdırılır
    }
}
```

<!-- BELİRSİZ: 39. satırdan sonrası (Problem #6 mesajı ve listeleme çağrısı) karede görünmüyor; anlatıma göre tamamlandı. -->

Hoca akışı satır satır izledi:

- Ders "Object Oriented Programming" adıyla, kapasite 30 olarak oluşturulur; kurucu iki `String` ve bir `int` alır.
- İlk öğrenci eklenir. Kapasite boş ve öğrenci daha önce eklenmediği için `addStudent` `true` döndürür; `!true` yanlış olduğundan "Problem #1" yazılmaz.
- Aynı öğrenci yeniden eklenmeye çalışılır. Zaten listede olduğu için `false` döner; "Problem #2" de yazılmaz.
- İki öğrenci daha eklenir. Kodu yazan kişi bunların kesin ekleneceğini bildiği için dönüş değerini `if` ile denetlememiştir.
- Bir öğrenci daha eklenir; eklenebildiği için "Problem #3" yazılmaz.
- `findStudent` ile daha önce eklenen bir numara aranır. Metot `true` değil, `Student` nesnesini döndürür; bu nesne o numarayla eklenen nesnenin kendisidir. Karşılaştırma `!=` olduğu için "Problem #4" yazılmaz.
- Bu noktaya kadar hiçbir problem mesajı çıkmaz, yalnız "End of Test" yazılır.

Hoca çalıştırmadan önce kalan satırları yoruma alıp programı çalıştırdı; ekranda yalnız "End of Test" çıktı. Karşılaştırmalardan biri değiştirilseydi (örneğin `==` ile `!=` yer değiştirseydi) ilgili problem mesajlarının, örneğin "Problem #2" ve "Problem #3"'ün yazıldığı görülecekti.

Sonraki bölümde `std` ve `ayniNumara` adlı iki ayrı `Student` nesnesi aynı öğrenci numarasıyla oluşturulur. İkisi birbirinden farklı nesnelerdir, ama numaraları aynı olduğu için ekleme kuralını sağlamazlar: `std` eklendikten sonra `ayniNumara` eklenemez. Bu, `ayniNumara` nesnesinin sistemde olmadığı anlamına gelmez; nesne vardır ve istenildiği gibi kullanılabilir, yalnız listeye girmemiştir. Hoca bunu önemli bir aşama olarak vurguladı. Bu numarayla `findStudent` çağrıldığında `std` döner; bu `ayniNumara`'a eşit değildir, bu yüzden "Problem #5" yazılmaz. `std`'den farklı da değildir, bu yüzden "Problem #6" da yazılmaz; ama karşılaştırma `==` yapılırsa yalnız "Problem #6"nın yazıldığı görülür. En sonda öğrenci bilgileri ekrana yazdırılır.

Bu kodun aynı mantıkla yazılmış bir benzeri (adlar ve numaralar değiştirilerek, `findStudent`/`addStudent` yukarıdaki gibi) Java ile çalıştırıldı: hiçbir "Problem" mesajı çıkmadı, `ayniNumara` için `addStudent` `false` döndü ve listede beş öğrenci yazıldı.

### 5.7 Tek bir false ile hata bildirmek ve otomatik test

Hoca dönüş değerinin tasarımına da değindi. `addStudent` iki farklı nedenle (kapasite dolu ya da öğrenci zaten kayıtlı) aynı `false` değerini döndürür. Gerçek bir kayıt sisteminde eklememenin on farklı nedeni olabilir: öğrenci ön koşulu sağlamamış olabilir, dersi daha önce alıp geçmiş olabilir vb. Bunların hepsi tek bir sonuçta toplanırsa kullanıcı yalnız "eklenemedi" uyarısı alır. Her nedenin ayrı ayrı döndürülüp açıklanması kullanıcıyı doğru yönlendirir. Her çağrının sonucunu ayrıca denetlemek de daha düzgün olur; örnekte bu yapılmamıştır.

`USIS`'teki testler akışı göstermek için elle yazılmış testlerdir. Daha önce anlatılan otomatik sürümlerde (JUnit) her test metodu çalıştırılır ve hangisinin geçtiği, hangisinin kaldığı raporlanır. Hoca testlerin JUnit gibi bir yapıyla yapılmasını önerdi.

## 6. Map, HashMap ve Hashtable

### 6.1 Hash'in amacı

Map tarafında temel amaç erişimin çok hızlı olmasıdır. Hash yapısı veri yapıları dersinden bilinir: veriyi hızla bulabilmek için oluşturulan bir yapıdır. Java'da hem anahtarların (key) hem değerlerin (value) tutulabildiği bir yapı olarak sunulur.

> **Hocanın vurgusu:** Java olsun başka bir dil olsun, "hashing" denildiğinde akla veriye hızlı erişim gelmelidir: veri tam aranan yerde bulunur.

Bunun için veriye bir anahtar atanır. Bu anahtar benzersiz bir tanımlayıcıdır (unique identifier): bir değere atanan anahtar başka hiçbir değere atanamaz. İnsanların kimlik numarası, cep telefonu numarası ya da e-posta adresi buna örnektir. Anahtarla eşleştirilen bir de değer vardır. Bu yüzden `Map` içinde anahtarlar ve değerler olmak üzere iki alt koleksiyon bulunur.

> **Ders sonrası not:** Hoca hash erişimini "sıfır kompleks" diye nitelendirdi; doğrusu ortalama $O(1)$, yani sabit zamanlı erişimdir. Çok sayıda çakışma (collision) olursa erişim yavaşlayabilir.

### 6.2 Map arayüzünün metotları

Listelerde (`ArrayList`, `Vector`, `LinkedList`) ekleme `add` ile yapılırken burada `put` kullanılır:

- `put(key, value)`: hem anahtarı hem değeri vererek ekler.
- `get(key)`: anahtarı verip ona karşılık gelen değeri getirir.
- `remove(key)`: anahtarla siler.
- `values()`: bütün değerleri koleksiyon olarak verir. `ArrayList`'te for-each döngüsünde örneğin adını yazmak yetiyordu; burada `values()` çağrılmalıdır. Bu metot for-each döngüsü için özel olarak tasarlanmıştır.
- `isEmpty()`, `size()`: boş mu, boyutu ne.
- `containsKey`, `containsValue`: hem anahtara hem değere göre arama.

### 6.3 HashMap ve Hashtable

`Map`'in arkasında `HashMap` ve `Hashtable` sınıfları vardır. İkisi aynı amaçla kullanılır ve `HashMap` için söylenen her şey `Hashtable` için de geçerlidir. Farkları, birinin eşzamanlamayı (senkronizasyon) sağlaması, diğerinin sağlamamasıdır: `Hashtable` iş parçacığı kullanılan programlarda veri saklama ve erişim konusunda daha güvenlidir. Hoca bunun ayrıntısını paralel programlama ve iş parçacıkları konusuna bıraktı.

Hoca bir yazım ayrıntısına dikkat çekti: sınıf öyle tasarlandığı için `Hashtable` adında `t` harfi büyük değil küçüktür. İkisi de `java.util` altındadır.

## 7. HashMap Örneği: Aynı Uygulamanın Yeni Sürümü

### 7.1 Course sınıfındaki değişiklik

Aynı örneğin ikinci sürümünde `Student` sınıfında değişiklik yoktur (yalnız bir `toString` metodu eklenmiştir). `Course` sınıfında liste yapısı bir `HashMap`'e dönüştürülmüştür (ekrandan, 01:00:00):

```java
package nyp11b;
import java.util.*;

public class Course {
    private String code;
    private String name;
    private int capacity;
    private HashMap<Integer, Student> students;

    public Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        students = new HashMap<Integer, Student>();
    }
    // ...
}
```

`ArrayList` tanımlanırken yalnız eleman türü (`Student`) verilir. Burada her öğrencinin bir anahtarı vardır ve bu anahtarın `Integer` olarak tutulacağı tanımda belirtilmiştir. `HashMap` de bir sınıf olduğu için, nitelik olarak bulunduğu sınıfın kurucusunda oluşturulmuştur.

### 7.2 Metotlardaki değişiklikler

- Boyut yine `size()` ile alınır.
- `findStudent` yine öğrenci numarasını alır. Numara `Student` nesnesinin içinde de saklanmaktadır, ama `HashMap`'te ayrıca anahtar olarak da tutulur. Artık listeyi gezip aramaya gerek yoktur: indisi biliniyormuş gibi `get` ile tek seferde alınır.
- `addStudent` aynı kontrolleri yine `findStudent` ile yapar; ekleme `put` ile, önce öğrencinin numarası, sonra nesnenin kendisi verilerek yapılır ve `true` döner.
- `increaseCapacity` değişmemiştir.
- Listeleme metodundaki for-each döngüsünde, önceki sürümde örneğin adı doğrudan değerleri temsil ediyordu; burada değerlere ulaşmak için `values()` metodu çağrılır ve her eleman bir `Student` olarak işlenir.

<!-- BELİRSİZ: HashMap sürümündeki findStudent, addStudent ve listeleme metotlarının gövdesi karelerde yok; String numaranın Integer anahtara nasıl çevrildiği görülmedi. -->

> **Ek bilgi (derste anlatılmadı):** Anahtar `Integer`, numara `String` olduğu için çevirme gerekir; bu genellikle `Integer.parseInt(numara)` ya da `Integer.valueOf(numara)` ile yapılır. Bu durumda "0" ile başlayan numaraların başındaki sıfır anahtarda kaybolur; numaranın tam biçimi önemliyse anahtar `String` seçilmelidir.

### 7.3 Soyutlamanın kazancı

`USIS` tarafı önceki sürümle aynıdır: kullanılan metotlar, parametreler ve dönen değerler değişmemiştir. Ekleme işi kullanıcı koddan soyutlanmıştır; değişen yalnız `Course`'un içidir. `addStudent` yine öğrenci nesnesi alıp `true` ya da `false` döndürür, `findStudent` yine öğrenci nesnesini döndürür. Verinin nerede tutulduğundan bağımsız olarak `HashMap` kullanıldığında erişim daha hızlı olur. Karşılığında daha fazla veri tutulur: en azından her öğrenci için bir anahtar fazladan saklanır.

Hoca bir karşılaştırma yaptı: 10 elemanlı bir dizide bir tamsayı aranacaksa ikili arama (binary search) ile hızlıca bulunabilir; `HashMap` ise tek seferde ya bulur ya bulamaz. Bulamazsa ne döndürülüyorsa (`false`, `null` vb.) onunla uğraşılır.

Program çalıştırıldığında hiçbir test kalmamış ve önceki sürümle aynı değerler yazdırılmıştır.

> **Ders sonrası not:** Hoca yazdırılan değerlerin aynı olduğunu söyledi; değerler aynıdır, ama `HashMap` ekleme sırasını korumaz. Ekranda görünen daha önceki bir çalıştırmada (ekrandan, 00:35:00) öğrenciler eklendikleri sıradan farklı bir sırada ve numaraların başındaki 0 olmadan listelenmiştir. Aynı anahtarlar Java'da bir `HashMap<Integer, ...>`'e konup dolaşıldığında tam olarak bu sıra elde edildi. Sıfırın düşmesi, numaranın büyük olasılıkla `Integer` anahtara çevrilip anahtarın yazdırılmasından kaynaklanır. Ekleme sırası gerekiyorsa `LinkedHashMap` kullanılabilir.

## 8. Temel Veri Yapılarının Karşılaştırması

Ders, temel veri yapılarını özetleyen bir slaytla bitti (ekrandan, 01:05:00):

| Sınıf | Gerçeklediği arayüz | Özellikler |
|---|---|---|
| `java.util.LinkedList<E>` | `List<E>` | Hızlı ekleme ve silme; yavaş rastgele erişim; çift bağlı (bir `ListIterator` ile geriye doğru da dolaşılabilir). |
| `java.util.ArrayList<E>` | `List<E>` | Daha yavaş ekleme ve silme; hızlı rastgele erişim. |
| `java.util.Vector<E>` | `List<E>` | `ArrayList`'e benzer; `synchronized` = thread-safe; çok iş parçacıklı kullanıma uygun, tek iş parçacığında daha yavaş. |
| `java.util.HashMap<K,V>` | `Map<K,V>` | Bir anahtarla (indeksli) hızlı arama. |
| `java.util.Hashtable<K,V>` | `Map<K,V>` | `HashMap`'e benzer ama `synchronized`; çok iş parçacıklı kullanıma uygun, tek iş parçacığında daha yavaş. Dikkat: sınıf adında küçük `t`. |

Hoca maddeleri şöyle açıkladı. Bağlı listede ekleme ve silme hızlıdır, çünkü yalnız bağlantılar değiştirilir; rastgele erişim ise bağlantılar üzerinden yürüdüğü için yavaştır. Çift bağlı olduğu için hem önceki hem sonraki elemana gidilebilir. `ArrayList`'te ekleme ve silme, verinin nereye ekleneceğine göre yavaşlayabilir; ama belirli bir indise erişim çok daha hızlıdır.

`Vector`'de elemanlar `ArrayList`'tekiyle birebir aynı biçimde tutulur; tek fark `synchronized` çalışmasıdır. `synchronized` özel bir anahtar sözcüktür ve iş parçacıkları konusunda anlatılacaktır. `Vector` thread-safe çalışan bir `ArrayList`'tir.

> **Hocanın vurgusu:** Çok iş parçacıklı (multi-thread) programlarda `ArrayList` değil `Vector` kullanılması beklenir. Ama iş parçacığı yoksa `ArrayList` daha hızlıdır, bu yüzden "hep `Vector` kullanayım" denmemelidir. Aynı ilişki `HashMap` ile `Hashtable` arasında da geçerlidir: paralel programlama yapılıyorsa `Hashtable`, yapılmıyorsa `HashMap` önerilir.

`HashMap` ve `Hashtable` `java.util` altındaki `Map`'i gerçekler ve indekslenmiş anahtar üzerinden çok hızlı arama yapar; hoca bunu "nerede hangi veriyi arayacağımı biliyorum ve ona doğrudan erişiyorum" diye özetledi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:50:00 ve 00:55:00): Bölüm 5.6'daki `USIS` testi çalıştırıldığında ekrana hangi "Problem" mesajları yazılır?

> **Çözüm (derste verildi):** Hiçbiri. İlk ekleme başarılı olduğu için "Problem #1", aynı öğrenci ikinci kez eklenemediği için "Problem #2", dördüncü öğrenci eklenebildiği için "Problem #3", `findStudent` eklenen nesnenin kendisini döndürdüğü için "Problem #4" yazılmaz; ekranda yalnız "End of Test" görünür. Aynı numaralı ikinci nesne (`ayniNumara`) listeye eklenemez; `findStudent` `std`'yi döndürdüğü için "Problem #5" ve "Problem #6" da yazılmaz. Hoca programı çalıştırıp bunu ekranda gösterdi; aynı mantıkla yazılan kod Java ile çalıştırıldığında da aynı sonuç alındı.

**Soru 2** (derste sözlü, 00:54:32): Son karşılaştırmada `findStudent(...) != std` yerine `findStudent(...) == std` yazılırsa ne olur?

> **Çözüm (derste verildi):** `findStudent` `std` nesnesini döndürdüğü için koşul doğru olur ve yalnız "Problem #6" mesajı yazılır.

**Soru 3** (derste sözlü, 00:39:40): `ArrayList` alanı `new` ile oluşturuluyor, ama `String` türündeki `code` alanı `new String` ile oluşturulmuyor; neden?

> **Çözüm (derste verildi):** `String` doğrudan değer atanabilecek şekilde gerçeklenmiş bir sınıftır. İlkel tür değildir ama bir veri türü gibi kullanılır. `ArrayList` ise kullanılmadan önce kurucusu çağrılarak oluşturulmalıdır.

**Soru 4** (derste sözlü, 00:47:34): Kapasitesi 30 olan bir derste `increaseCapacity` metoduna 20 verilirse ne olmalıdır?

> **Çözüm (derste verildi):** Yeni değer mevcut kapasiteden küçük olduğu için kapasite değiştirilmemelidir; yalnız 30'dan büyük bir değer verildiğinde güncelleme yapılır.

## Dersin Toparlaması

Bu derste Java'nın jenerik koleksiyon sınıfları ele alındı. Önce bağlı listenin yapısı (head, tail, tek yönlü, çift yönlü ve dairesel türleri) ve dizilere göre ekleme/silme avantajı özetlendi; ardından `ArrayList`'in temel ve yardımcı metotları, `IndexOutOfBoundsException` ve koleksiyon hiyerarşisi anlatıldı. `Student`, `Course` ve `USIS` sınıflarından oluşan ders kayıt örneğinde liste alanının kurucuda oluşturulması, for-each ile arama, ekleme kuralları ve elle yazılmış testlerle akışın izlenmesi gösterildi. Aynı örnek `HashMap` ile yeniden yazılarak anahtarla doğrudan erişim ve iç yapının değişmesinin kullanan kodu etkilememesi (soyutlama) görüldü.

Dersin sonunda `LinkedList`, `ArrayList`, `Vector`, `HashMap` ve `Hashtable` karşılaştırıldı. `Vector` ile `Hashtable`'ın `synchronized` (thread-safe) olması ve bunun çok iş parçacıklı programlardaki önemi, sonraki derste işlenecek paralel programlama ve iş parçacıkları konusuna bağlandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
