# Ders 12 Çalışma Özeti

## Genel Konular

- Jenerik programlama ve Java'daki jenerik veri yapıları
  - Slayt (ekrandan, 00:20:00): "Generic programming", "LinkedList", "Self-referential class objects", "The first (head) and the last (tail) nodes".
  - Java'nın `java.util` paketinde hazır gelen `LinkedList`, `ArrayList`, `Vector`, `HashMap`, `Hashtable` gibi sınıflar jenerik sınıflardır; eleman türü `<E>` (ya da `<K,V>`) ile verilir.
  - Hoca bu yapıları dönemin başında da kullandırdığını, çünkü örneklerin ve projelerin klasik dizilerle değil bu sınıflarla yazılmasını beklediğini belirtti.
- Bağlı liste (LinkedList)
  - Her düğüm bir sonraki düğüme referans verir; bu yüzden düğüm sınıfı kendi türünden bir referans taşır (self-referential class).
  - Listenin başı (head) dışarıda bir değişkende tutulur; son düğümün (tail) gösterdiği bir sonraki düğüm yoktur.
  - Avantaj: araya eleman ekleme ve silme yalnız birkaç bağlantının (en fazla iki link) güncellenmesiyle yapılır; dizideki gibi elemanları kaydırmak gerekmez. Listeyi büyütmenin ek maliyeti yoktur.
  - Liste baştan sona bağlantılar izlenerek dolaşılır (iterasyon); bunun için Java bir iterator nesnesi sunar.
  - Türler (ekrandan, 00:25:00): "Single-linked list: Only traversed in one direction", "Doubly-linked list: Allows traversals both forwards and backwards". Son düğümün başa bağlandığı dairesel (circular) bağlı liste de vardır.
- `ArrayList` sınıfı ve metotları
  - Slayt (ekrandan, 00:30:00): temel metotlar `add(<T> object)` (sona ekler), `<T> get(int i)` (i'nci elemanı döndürür), `int size()` (eleman sayısı).
  - Diğer metotlar: `ensureCapacity(int size)` (gerekirse kapasiteyi artırır), `trimToSize()` (kapasiteyi o anki boyuta indirir), `set(int i, <T> element)` (i'nci elemanı değiştirir), `remove(int i)` (i'nci elemanı siler).
  - "If the current size is less than i, an IndexOutOfBoundsException is thrown (unchecked)." İndisler 0'dan n-1'e gider; en sık hata son elemana erişirken sınırı aşmaktır.
  - `set` eski değerin üzerine yazar; eski değer gerekiyorsa önce geçici bir değişkene alınmalıdır.
  - IDE'de görülen diğer metotlar (ekrandan, 00:45:00): `addAll(Collection)`, `addAll(int index, Collection)`, `clear()`, `clone()`, `contains(Object)`, `containsAll(Collection)`, `ensureCapacity(int)`, `equals(Object)`, `forEach(...)`, `get(int index)`. Altyazıda ayrıca `indexOf`, `lastIndexOf`, `isEmpty`, `iterator`, `removeIf`, `sort(Comparator)`, `subList`, `toArray`, `toString` anlatıldı.
- Koleksiyon hiyerarşisi
  - `Iterable` arayüzünden türeyen koleksiyonlar (collection: verileri bir arada tutan yapılar); listeler tarafında `AbstractList` altında `LinkedList`, `Vector` ve `ArrayList` yer alır. <!-- BELİRSİZ: hiyerarşi slaytı karelerde yok; yalnız altyazıdan alındı. -->
- Örnek: `Student`, `Course`, `USIS` (ArrayList sürümü)
  - `Student`: `private String number`, `private String name`, iki parametreli kurucu, `getNumber()`, `getName()` (ekrandan, 00:35:00).
  - `Course`: `code`, `name`, `capacity` ve `private ArrayList<Student> students`; liste kurucuda `new ArrayList<Student>()` ile oluşturulur (ekrandan, 00:40:00).
  - `getStudentCount()` → `students.size()`; `findStudent(String number)` for-each ile listeyi dolaşır, `compareTo(...) == 0` ise öğrenciyi, bulamazsa `null` döndürür.
  - `addStudent(Student)` kapasite doluysa ya da aynı numaralı öğrenci zaten varsa `false` döndürür; yoksa `students.add(...)` ile ekler ve `true` döndürür.
  - `USIS` sınıfındaki `main`, "Problem #1"…"Problem #6" mesajlarıyla elle yazılmış bir test yapar (ekrandan, 00:50:00 ve 00:55:00).
- `Map`, `HashMap` ve `Hashtable`
  - Hash yapısının amacı veriye çok hızlı erişimdir: veriye benzersiz bir anahtar (unique identifier, ör. kimlik numarası, telefon, e-posta) atanır ve değer bu anahtarla doğrudan bulunur.
  - Metotlar: `put(key, value)` (ekle), `get(key)` (anahtarın değerini getir), `remove(key)`, `values()` (değerler koleksiyonu; for-each için), `isEmpty()`, `size()`, `containsKey`, `containsValue`.
  - Aynı örnekte `Course` içindeki liste `HashMap<Integer, Student>` olur (ekrandan, 01:00:00); `findStudent` dolaşmadan `get` ile, `addStudent` `put(numara, öğrenci)` ile çalışır; listeleme `students.values()` üzerinden yapılır.
  - `USIS` tarafı hiç değişmez: iç yapı değişse de metot imzaları aynı kaldığı için kullanan kod etkilenmez (soyutlama).
- Temel veri yapılarının özeti (ekrandan, 01:05:00)
  - `LinkedList<E> implements List<E>`: hızlı ekleme/silme, yavaş rastgele erişim, çift bağlı.
  - `ArrayList<E> implements List<E>`: daha yavaş ekleme/silme, hızlı rastgele erişim.
  - `Vector<E> implements List<E>`: ArrayList'e benzer, `synchronized` (thread-safe); çok iş parçacıklı kullanıma uygun, tek iş parçacığında daha yavaş.
  - `HashMap<K,V> implements Map<K,V>`: anahtarla (indeksli) hızlı arama.
  - `Hashtable<K,V> implements Map<K,V>`: HashMap'e benzer ama `synchronized`; sınıf adında `t` küçük harftir.

## Hocanın Özellikle Vurguladığı Kısımlar

- `ArrayList` bir sınıftır, kullanılmadan önce `new` ile oluşturulmalıdır
  - Alan olarak tanımlanan listeyi oluşturmanın en uygun yeri, onu alan olarak tutan sınıfın kurucusudur. Oluşturulmamış listeye eleman eklenemez.
- Listeye eklenemeyen nesne yok olmaz
  - `addStudent` `false` döndürse bile `main` içinde oluşturulan `Student` nesnesi hâlâ vardır ve kullanılabilir; yalnız listeye girmemiştir.
  - Aynı numaralı iki farklı nesne iki ayrı nesnedir; ama numara eşitliği ekleme kuralını bozduğu için ikincisi listeye eklenmez.
- Hata nedenlerini ayrı ayrı bildirmek
  - Tek bir `false` dönüşü "kapasite dolu" ile "zaten kayıtlı" durumunu ayırt etmez. Kullanıcıyı doğru yönlendirmek için her nedenin ayrıca bildirilmesi daha iyidir.
- Hazır metotları kullanmak
  - Gerekirse metot yazılabilir, ama sınıfta hazır metot varsa onu kullanmak nesneye yönelik yaklaşımın amacıdır.
- Elle test yerine otomatik test
  - `USIS` içindeki "Problem #n" testleri akışı görmek içindir; hoca JUnit gibi otomatik test araçlarını önerdi.
- Hash = hızlı erişim
  - "Hashing" denildiğinde akla veriye doğrudan, aradığı yerde erişmek gelmelidir. Karşılığında anahtarlar için ek bellek harcanır.
- Thread güvenliği seçimi
  - Çok iş parçacıklı programda `Vector` ve `Hashtable`, tek iş parçacıklı programda daha hızlı olan `ArrayList` ve `HashMap` tercih edilir.

## Kısa Tekrar Notları

- Jenerik sınıf: eleman türü `<E>`, `<K,V>` gibi tür parametreleriyle verilir; hepsi `java.util` paketindedir.
- Bağlı liste: düğümler birbirine referans verir; head başı, tail sonu gösterir. Tek yönlü, çift yönlü ve dairesel türleri vardır.
- LinkedList: ekleme/silme hızlı, rastgele erişim yavaş. ArrayList: tersi.
- `ArrayList`: `add`, `get`, `size`, `set`, `remove`, `ensureCapacity`, `trimToSize`, `contains`, `indexOf`, `isEmpty`, `sort(Comparator)`, `subList`, `toArray`.
- Geçersiz indis → `IndexOutOfBoundsException` (unchecked).
- Koleksiyon alanını kurucuda `new` ile oluştur.
- for-each: `for (Student s : students)`; `HashMap` için `for (Student s : students.values())`.
- `HashMap`: `put(k, v)`, `get(k)`, `remove(k)`, `values()`, `containsKey`, `containsValue`.
- `Vector` ve `Hashtable` `synchronized`'dır (thread-safe); tek iş parçacığında daha yavaştır.
- Sınıfın adı `Hashtable` (küçük `t`).

## Detaylı Açıklamalar

- Bağlı liste ve dizi karşılaştırması
  - Sıralı bir diziye ortadan ya da baştan eleman eklemek, arkadaki bütün elemanların kaydırılmasını gerektirir. Bağlı listede yalnız komşu düğümlerin bağlantıları değişir. Buna karşılık bağlı listede belirli bir sıradaki elemana ulaşmak için baştan itibaren bağlantılar izlenir; bu yüzden rastgele erişim yavaştır. Dizi tabanlı `ArrayList` ise indisle doğrudan erişir.
  - Çift bağlı listede her düğüm hem sonrakine hem öncekine referans tutar; liste iki yönde dolaşılabilir. Dairesel listede son düğüm yeniden ilk düğüme bağlanır.
  - > **Ders sonrası not:** Hoca 00:26 civarında `java.util` altındaki liste sınıfı için tek bağlı (single linked) bir yapı olduğunu söyledi; Java'nın `LinkedList` sınıfı çift bağlıdır. Dersin sonundaki özet slaytı da "Doubly-linked" der (ekrandan, 01:05:00).
  - > **Ders sonrası not:** Hoca eskiden `List` diye bir veri yapısı olduğunu, sonra `ArrayList`'in geldiğini söyledi. Java'da `List` bir arayüzdür; `ArrayList`'ten önce kullanılan eski dizi tabanlı sınıf büyük olasılıkla `Vector`'dür.
- `Course` sınıfının ArrayList ile yazılması (ekrandan, 00:40:00 ve 00:45:00)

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

      public int getStudentCount() {
          return students.size();
      }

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
      // getCode(), getName(), getCapacity(), increaseCapacity(...), showClassList()
  }
  ```

  - `findStudent` ve `addStudent` gövdeleri karede kısmen görünür; eksik kısımlar hocanın anlatımına göre tamamlandı. <!-- BELİRSİZ: findStudent ve addStudent koşul satırlarının tamamı karede okunmuyor; increaseCapacity ve showClassList gövdeleri karelerde yok. -->
  - `increaseCapacity`, yeni kapasite mevcut kapasiteden küçükse (ör. kapasite 30 iken 20 verilirse) değeri değiştirmez, büyükse günceller.
  - Bu kodun küçük bir test girdisiyle çalıştırılan bir benzeri (öğrenci adları ve numaraları değiştirilerek) beklenen çıktıyı verdi: yalnız "End of Test" yazıldı, hiçbir "Problem" mesajı çıkmadı.
- HashMap sürümü
  - Alan `private HashMap<Integer, Student> students;`, kurucuda `students = new HashMap<Integer, Student>();` olur (ekrandan, 01:00:00). `findStudent` listeyi dolaşmaz, anahtarla `get` çağırır; `addStudent` aynı kontrollerden sonra `put(numara, öğrenci)` yapar; listeleme `students.values()` üzerinde for-each ile yapılır. <!-- BELİRSİZ: HashMap sürümündeki findStudent/addStudent gövdeleri karelerde yok; String numaranın Integer anahtara nasıl çevrildiği görülmedi. -->
  - > **Ders sonrası not:** Hoca HashMap sürümünün aynı değerleri yazdırdığını söyledi. Değerler aynıdır, ama `HashMap` ekleme sırasını korumaz. Ekranda daha önceki bir çalıştırmanın çıktısında öğrenciler farklı sırada ve numaraların başındaki 0 olmadan listelenmiştir (ekrandan, 00:35:00); bu sıra, aynı anahtarlarla Java'da denenen `HashMap` dolaşma sırasıyla birebir aynı çıktı. Başındaki 0'ın düşmesi, numaranın büyük olasılıkla `Integer` anahtara çevrilip anahtarın yazdırılmasından kaynaklanır.
  - > **Ders sonrası not:** Hoca hash erişimini "sıfır kompleks" diye nitelendirdi; doğrusu ortalama $O(1)$ (sabit zaman) erişimdir. Çakışmalar (collision) çoksa erişim yavaşlayabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
