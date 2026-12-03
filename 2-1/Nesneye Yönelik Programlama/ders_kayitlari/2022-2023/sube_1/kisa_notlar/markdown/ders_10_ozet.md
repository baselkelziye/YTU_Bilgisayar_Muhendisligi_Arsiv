# Ders 10 Çalışma Özeti

## Genel Konular

- Jenerik programlama ve jenerik sınıflar (ekrandan, 00:10:00 ve 00:15:00)
  - Jenerik programlama, farklı türdeki nesneler için yeniden kullanılabilen tek bir kod yazmaktır. Java ve C# jenerikleri destekler; görünüşte C++ şablonlarına (template) benzer.
  - Önce jenerik olmayan yol gösterildi: veri üyesinin türü `Object` olan bir `Box2` sınıfı. `Object` bütün sınıfların atası olduğu için bu alana `Integer` da `String` de konabilir.
  - Jenerik sınıf, metoda parametre verir gibi sınıfa bir tür parametresi verir: `public class Box<E>`. Harf (`E`, `T`, `A`...) serbesttir; veri üyesi, getter ve setter bu türle yazılır.
  - `Box<Integer> b1 = new Box<Integer>();` yalnız `Integer` tutar; `Box<String>` yalnız `String` tutar. Değişkenin tür parametresi nesneninkiyle aynı yazılır.
  - Tür parametresi verilmeden `Box b3 = new Box();` yazılırsa (ham tür, raw type) nesne her türü tutabilir; bu, `Object` alanlı `Box2` ile aynı davranıştır.
  - Otomatik kutulama (autoboxing): `b1.set(10)` yazıldığında JVM `Integer` nesnesini kendisi oluşturur.
- Birden çok tür parametreli jenerik sınıflar ve jenerik arayüzler
  - Bir sınıf iki ya da daha çok tür parametresi alabilir: `OrderedPair<K, V>`. Arayüzler de jenerik olabilir: `getKey()` ve `getValue()` metotlu iki parametreli bir arayüz.
  - Nesne yaratırken iki tür birlikte verilir: örneğin `<String, Integer>` ya da `<String, String>`; kurucuya iki değer geçirilir.
  <!-- BELİRSİZ: OrderedPair slaytının karesi yok; kurucuya verilen örnek değerler okunamadı. -->
- Veri yapılarına giriş (ekrandan, 00:25:00)
  - Veri yapısı, verileri bellekte düzenleme biçimidir; daha dar anlamda bir veri öğeleri topluluğunun düzenlenmesidir.
  - Verinin düzenlenme biçimi arama, ekleme, silme, güncelleme gibi işlerin başarımını etkiler.
  - Yaygın veri yapıları: dizi, liste, yığın (stack), kuyruk (queue), öbek (heap), ağaç, çizge (graph).
  - Java'da jenerik sınıflar sayesinde bu veri yapıları her türden nesneyi tutacak biçimde yazılabilir.
- Bağlı liste (linked list) (ekrandan, 00:30:00 ve 00:35:00)
  - Her düğüm iki veri üyesi taşır: jenerik türde veri ve aynı düğüm türünde bir sonraki düğümün referansı.
  - Listenin bir baş düğümü (head) ve bir kuyruk düğümü (tail) vardır; kuyruğun "sonraki" referansı `null`'dır.
  - Bağlı listenin diziye üstünlükleri: büyütmek neredeyse bedavadır, ekleme ve silme hızlıdır. Dizinin üstünlüğü: i. elemana doğrudan (rastgele) erişim.
  - Bağlı listede doğrudan erişim yoktur; baştan başlanıp düğüm düğüm ilerlenir.
  - Türleri: tek yönlü bağlı liste (yalnız ileri gezilir), çift yönlü bağlı liste (ileri ve geri). Son düğüm ilk düğümü gösterirse liste daireseldir (slaytta).
- `List` arayüzünün üç gerçeklemesi: `LinkedList`, `ArrayList`, `Vector`
  - `LinkedList`: veriyi bağlı yapıda tutar; ekleme ve silme hızlı, rastgele erişim yok.
  - `ArrayList`: arka planda dizi kullanır; ekleme ve silme yavaş, rastgele erişim hızlı. Thread-safe değildir.
  - `Vector`: `ArrayList` ile aynı metotlara sahiptir; farkı senkronize (thread-safe) olmasıdır.
  - Üçü de aynı liste arayüzünü sunduğu için metotları aynıdır; fark verinin bellekte tutuluş biçimindedir.
  - `ArrayList` metotları: `add`, `get(index)`, `size`, `ensureCapacity`, `trimToSize`, `set`, `remove`.
  - Tanımlama: `ArrayList<Person> liste = new ArrayList<Person>();`. Tür verilmezse (`new ArrayList()`) elemanlar `Object` olur ve kullanırken tür dönüşümü gerekir (ekrandan, 00:40:00).
- Bire-çok ilişki örneği: `Course` ve `Student` (ekrandan, 00:45:00)
  - Bir `Course` sıfır ya da daha çok `Student` içerir (çokluk 1 - *). `USIS` sınıfı `main` metodunu taşır.
  - Aynı tasarım üç veri yapısıyla yazıldı: `ArrayList<Student>`, `Student[]` dizisi ve `HashMap<String, Student>`.
  - `addStudent` iki denetim yapar: kapasite dolu mu, öğrenci zaten var mı (`findStudent(...) != null`). İkisinden biri doğruysa `false` döner.
  - Dizi sürümünde fazladan `studentCount` alanı gerekir; bu sayaç hem eleman sayısını hem de yeni elemanın yazılacağı indisi verir.
  - `increaseCapacity`: liste sürümünde yalnız `capacity` değişir; dizi sürümünde yeni büyük bir dizi açılır, referanslar kopyalanır, alan yeni diziye yönlendirilir.
  - `showClassList`: for-each ile gezilir; dizi sürümünde boş hücreler için `null` denetimi gerekir.
- Kendi yazılmış jenerik `List<T>` sınıfı ve `java.util.LinkedList` (ekrandan, 01:30:00 - 01:45:00)
  - `ListNode<T>`: `data` ve `nextNode` alanları, tek ve iki parametreli kurucular, `getData()`, `getNext()`.
  - `List<T>`: yalnız `firstNode`, `lastNode` ve listenin adını tutar; diğer düğümlere zincir üzerinden ulaşılır.
  - Metotlar: `insertAtFront`, `insertAtBack`, `removeFromFront`, `removeFromBack`, `isEmpty`, `print`.
  - `java.util.LinkedList` örneği: `add`, `addAll` (iki listeyi birleştirme), `listIterator` ile `hasNext/next/set`, `subList(...).clear()` ile aralık silme, `hasPrevious/previous` ile ters gezme.
- Map veri yapısı: `HashMap` ve `Hashtable` (ekrandan, 01:50:00 - 02:00:00)
  - Map verileri anahtar-değer (key-value) çiftleri olarak tutar; bir elemana benzersiz anahtarıyla hızlı erişilir.
  - `Map<K,V>` arayüzü: `get`, `put`, `remove`, `values`, `isEmpty`, `size`, `containsKey`, `containsValue`. `HashMap` `AbstractMap`'ten türer; `Hashtable` de `Map`'i gerçekler.
  - `HashMap` thread-safe değildir; `Hashtable` thread-safe'tir. Metotları aynıdır.
  - `Course` örneğinde ekleme `students.put(aStudent.getNumber(), aStudent)`, arama `students.get(number)`, listeleme `students.values()` üzerinde for-each ile yapılır.
  - Aynı anahtara yeniden `put` yapılırsa eski değerin üzerine yazılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Değişkenin tür parametresi, nesneyi yaratırken verilen tür parametresiyle aynı olmalıdır.
  - `Box<Integer> b1 = new Box<Integer>();` biçiminde iki taraf aynı yazılır; böylece `b1` yalnız `Integer` tutan `Box` nesnelerini gösterebilir.
- Bağlı listede dizideki gibi doğrudan erişim yoktur.
  - Bir düğüme ulaşmak için baş düğümden başlanıp her düğüm tek tek gezilir. Buna karşılık ekleme yalnız bir referans güncellemesidir.
- `ArrayList`, `LinkedList` ve `Vector` aynı arayüzü sunar.
  - Metot adları aynıdır; fark verinin bellekte dizi mi bağlı yapı mı olarak tutulduğundadır. `Vector` ile `ArrayList`'in tek farkı thread güvenliğidir; `Hashtable` ile `HashMap` arasındaki fark da aynıdır.
- Aynı problemi farklı veri yapılarıyla yazmak farkı gösterir.
  - Dizi sürümünde sayaç ve kapasite artırımı elle yazılır; `ArrayList` ve özellikle `HashMap` sürümünde kod kısalır.
- Ebeveyn tür, çocuk nesnenin beklendiği yerde kullanılabilir.
  - `Map mymap = new HashMap();` yazılabilir, çünkü `HashMap` `Map` arayüzünü gerçekler.
- `LinkedList` önemli bir sınıftır; bütün metotları öğrenilmelidir (`LinkedListTest`, `ArrayListTest` ve `MapTest` sınıflarını incelemek önerildi).

## Kısa Tekrar Notları

- Jenerik sınıf: `class Box<E> { private E t; ... }`; kullanım `Box<Integer>`, `Box<String>`.
- Ham tür (`new Box()`) her türü tutar, derleyici "unchecked" uyarısı verir.
- Birden çok tür parametresi: `OrderedPair<K, V>`; arayüzler de jenerik olabilir.
- Veri yapısı = veri öğeleri topluluğunun düzenlenmesi; seçim başarımı etkiler.
- Bağlı liste düğümü = veri + sonraki düğüm referansı; baş ve kuyruk düğümü tutulur, kuyruğun sonrakisi `null`.
- Bağlı liste: hızlı ekleme/silme, ucuz büyüme; dizi: hızlı rastgele erişim.
- Tek yönlü liste tek yönde, çift yönlü liste iki yönde gezilir.
- `ArrayList`: dizi tabanlı, thread-safe değil; `Vector`: aynı metotlar, thread-safe.
- `HashMap`: thread-safe değil; `Hashtable`: thread-safe; ikisi de `Map<K,V>`.
- `put(anahtar, değer)`, `get(anahtar)`, `values()`; aynı anahtara yeni `put` eskisinin üzerine yazar.
- Dizi sürümünde `studentCount` hem sayaç hem sıradaki boş indistir.
- `listIterator()` ile gezerken `set` ile eleman değiştirilebilir; `listIterator(list.size())` ve `hasPrevious/previous` ile ters gezilir.

## Detaylı Açıklamalar

- **Object alanlı sınıftan jenerik sınıfa.** Derse önce veri üyesi `Object` türünde olan `Box2` sınıfıyla başlandı. Bu alana önce bir `Integer`, sonra bir `String` atanabilir, çünkü her sınıf `Object`'ten türer. Aynı esneklik jenerik sınıfla daha düzenli sağlanır. Eclipse'te gösterilen `Box` sınıfı (ekrandan, 00:15:00):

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

  Kod derlenip çalıştırıldı. Çıktı `10`, `some string`, `some other string`, `20` değerlerini sırayla `generic objects value = ` önekiyle yazar. `b3` ham tür olduğu için derleyici `set` çağrılarında "unchecked" uyarısı verir. Bu, `b3`'ün tür denetimi yapılmadan her nesneyi tutabildiğini gösterir.

- **Veri yapısı seçiminin önemi.** Slayta göre veri yapısı bellekteki verinin düzenlenme şemasıdır. Aynı iş, seçilen veri yapısı ve algoritmaya göre birkaç saniyede de günlerce de sürebilir (ekrandan, 00:25:00). Dersin geri kalanı bu fikri bir örnek üzerinden gösterdi: aynı `Course`-`Student` problemi dizi, `ArrayList` ve `HashMap` ile ayrı ayrı yazıldı.

- **Bağlı listenin yapısı.** Slayttaki örnek liste `Integer` nesneleri tutar: `49 -> 15 -> 73 -> 87 -> 10` (ekrandan, 00:30:00). Baş düğüm 49'u, kuyruk düğümü 10'u gösterir; 10'un sonraki referansı `null`'dır (listenin sonu). Yeni eleman eklemek için yeni düğüm yaratılır ve önceki son düğümün referansı ona yönlendirilir. Liste nesnesi yalnız baş ve kuyruğu tutar, aradaki düğümlere zincir boyunca gidilerek ulaşılır.

- **Course sınıfının ArrayList sürümü.** Slayttaki kod (ekrandan, 01:05:00):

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

  Hocanın anlattığına göre `findStudent` listede for-each ile gezer ve numarayı `compareTo` ile karşılaştırır, eşitse öğrenciyi, bulamazsa `null` döndürür. `increaseCapacity` yeni kapasite eskisinden küçükse hiçbir şey yapmaz, büyükse yalnız `capacity` alanını günceller. `showClassList` liste üzerinde for-each ile öğrencileri yazar.
  <!-- BELİRSİZ: ArrayList sürümünün findStudent, increaseCapacity ve showClassList metotlarının slaytı karelerde yok; yukarıdaki açıklama altyazıdan alındı. -->

- **Course sınıfının dizi sürümü.** Slayttaki kod (ekrandan, 01:10:00 ve 01:20:00):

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

  `ArrayList`'teki `size()` dizide olmadığı için `studentCount` alanı tutulur. Kapasite artırımı dizide elle yapılır: geçici büyük dizi, kopyalama, referans değişimi. `showClassList` içindeki `null` denetimi, dizinin boş hücreleri yüzünden gereklidir.

- **USIS test programı.** Eclipse'te çalıştırılan `main` (ekrandan, 01:25:00): kapasitesi 3 olan bir ders açılır, `Student#1` eklenir, aynı öğrenci ikinci kez eklenmeye çalışılır (`addStudent` `false` döner, "Problem #2" yazılmaz), `Student#2` ve `Student#3` eklenir, dördüncü öğrenci kapasite dolu olduğu için eklenmez ("Problem #3" yazılmaz), `findStudent` ile üçüncü öğrenci bulunur ("Problem #4" yazılmaz). Ekrandaki çıktı yalnız sınıf listesini ve `End of test` satırını içerir. Dizi sürümü (`USIS2`) aynı çıktıyı verir (ekrandan, 01:30:00). Dizi sürümü ve test programı yeniden yazılıp çalıştırıldı, aynı çıktı alındı.

- **Kendi bağlı liste sınıfımız.** `ListNode<T>` sınıfında `T data` ve `ListNode<T> nextNode` alanları vardır; tek parametreli kurucu `this(object, null)` ile iki parametreli kurucuyu çağırır (ekrandan, 01:30:00). `ListTest` önce `-1, 0, 1, 5` değerleriyle çalıştırıldı, sonra slayttaki değerlerle değiştirildi. Çıktı (ekrandan, 01:35:00):

```text
The list is: 15
The list is: 49 15
The list is: 49 15 73
The list is: 49 15 73 87
The list is: 49 15 73 87 10
```

  Sıra: `insertAtFront(15)`, `insertAtFront(49)`, `insertAtBack(73)`, `insertAtBack(87)`, `insertAtBack(10)`. Her adımda baş ve kuyruk referansları güncellenir.

- **java.util.LinkedList örneği.** `LinkedListTest` iki renk dizisini iki listeye ekler, `list1.addAll(list2)` ile birleştirir, `list2 = null` ile ikinci listeyi bırakır. `convertToUppercaseStrings` metodu `ListIterator` ile gezip `iterator.set(color.toUpperCase())` çağırır. `removeItems(list1, 4, 7)` metodu `list.subList(start, end).clear()` ile 4, 5 ve 6. indisleri siler. `printReversedList` metodu `list.listIterator(list.size())` ile sondan başlayıp `hasPrevious/previous` ile geri gider (ekrandan, 01:40:00 ve 01:45:00). Kod çalıştırıldı, ekrandaki çıktının aynısı alındı.

- **HashMap ile Course ve MapTest.** `HashMap<String, Student>` sürümünde anahtar öğrenci numarası, değer öğrenci nesnesidir; ekleme `put`, arama `get`, listeleme `values()` ile yapılır (ekrandan, 01:55:00). `MapTest` sınıfında tür parametresiz bir `Map mymap = new HashMap();` aynı `"1"` anahtarına sırayla `"one"`, `new Integer(1)` ve `"surely not one"` koyar; `mymap.get("1")` son konan `surely not one` değerini döndürür (ekrandan, 02:00:00). Bu sonuç çalıştırılarak doğrulandı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
