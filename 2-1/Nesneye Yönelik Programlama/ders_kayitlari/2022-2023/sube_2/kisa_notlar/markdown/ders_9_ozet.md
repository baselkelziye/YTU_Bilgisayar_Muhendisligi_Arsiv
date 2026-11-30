# Ders 9 Çalışma Özeti

## Genel Konular

- Jenerik programlamaya giriş (ekrandan, 00:05:00)
  - Jenerik programlama, farklı türdeki nesneler için yeniden kullanılabilen kod yazmaktır. Java ve C# jenerikleri destekler; Java jenerikleri, en azından yüzeyde, C++ şablonlarına (template) benzer.
  - Bölümün amacı, Java ile hazır gelen jenerik sınıfları kullanmayı öğretmektir. Örnekler `java.util` kütüphanesindeki temel veri yapılarından seçilmiştir.
  - Bölümün amacı kendi jenerik sınıfınızı yazmayı ya da veri yapılarını öğretmek değildir; bunlar için Java kitaplarına ve Veri Yapıları dersine bakılır.
- Veri yapılarına kısa giriş (ekrandan, 00:10:00)
  - Veri yapısı, verinin bilgisayar belleğinde düzenlenme şeklidir. Genel anlamda her veri gösterimi bir veri yapısıdır (örnek: bir tamsayının dört baytının bellekte hangi sırayla tutulacağı, mimariye bağlıdır).
  - Daha dar anlamda veri yapısı, bir veri öğeleri topluluğunun düzenlenmesidir. Verinin düzenlenme biçimi programın farklı işlerdeki başarımını belirler; doğru seçim bir programın saniyeler ya da günler sürmesi arasındaki farkı yaratabilir.
  - Yaygın veri yapıları: dizi, liste, yığıt, kuyruk, yığın (heap), ağaç, çizge. Bu derste bağlı listeler ve (ileride) hash tabloları ele alınır.
- Bağlı liste (linked list) (ekrandan, 00:15:00)
  - Bağlı liste, kendine referans veren sınıf nesnelerinin (düğüm, node) doğrusal bir topluluğudur. Her düğüm bir eleman (nesne) ve sonraki düğümü gösteren bir işaretçi tutar. Tespih taneleri gibi birbirine bağlıdırlar.
  - İlk düğüme baş düğüm (head), sonuncusuna kuyruk düğüm (tail) denir. Kuyruğun "next" işaretçisi `null`dır, listenin sonu buradan anlaşılır.
  - Baş düğümün referansı her zaman tutulmalıdır; tek yönlü listede baş kaybedilirse geri dönülemez.
  - Slayttaki örnek: `Integer` nesneleri tutan liste `49 → 15 → 73 → 87 → 10 → null`. Değerler ilkel `int` değil, sarmalayıcı `Integer` nesneleridir.
- Bağlı listenin diziye göre üstünlükleri ve tek sakıncası
  - Büyütmek kolaydır: yeni düğüm ayrılır, kuyruğun next işaretçisi ona bağlanır. Dizide ise yeni büyük dizi açılıp elemanlar kopyalanmalıdır.
  - Araya ekleme ve silme kolaydır: silinecek düğümden önceki düğümün next işaretçisi silinecek düğümün next'ine bağlanır; kopan düğümü çöp toplayıcı temizler. Dizide elemanlar kaydırılmalıdır.
  - Bazı sıralama algoritmaları bağlı listede daha hızlı çalışır.
  - Tek sakınca: doğrudan erişim yoktur. Dördüncü elemana ulaşmak için baştan başlayıp next işaretçileri izlenir. Dizinin tek üstünlüğü doğrudan (indisle) erişimdir.
- Bağlı liste türleri
  - Tek yönlü (singly linked), çift yönlü (doubly linked, her düğümde ayrıca "previous" işaretçisi; başın previous'u `null`), dairesel (circular, kuyruk başı, baş kuyruğu gösterir) ve çift yönlü dairesel.
  - Derste tek yönlü, dairesel olmayan liste kullanılır; açık bir gereksinim yoksa bellekten tasarruf için tek yönlü liste seçilir.
- Jenerik sınıflardan önce ve sonra Java (ekrandan, 00:25:00)
  - Eskiden `ArrayList myList = new ArrayList();` biçiminde tanımlanan liste `Object` örnekleri tutuyordu. `Object` her sınıfın üst sınıfı olduğu için her tür nesne konabiliyordu, ama elemanın kendi metotlarını kullanmak için tür dönüşümü (typecasting) zorunluydu.
  - Jenerik programlama desteği JSE 5.0 ile geldi. Jenerik olmasaydı her eleman türü için aynı veri yapısını kopyala-yapıştır ile yeniden yazmak gerekirdi.
  - Tanım: `ArrayList<Person> liste = new ArrayList<Person>();`. Açılı ayraçlar arasına eleman türü yazılır. Veri yapısı adı ile eleman türü birlikte sınıf adını oluşturur; kurucu adı da budur. Varsayılan kurucu yeterlidir.
- `ArrayList` metotları (ekrandan, 00:30:00)
  - Temel: `add(<T> object)` sona ekler; `<T> get(int i)` i'nci elemanı döndürür; `int size()` eleman sayısını (kapasiteyi değil) döndürür; liste for-each döngüsüyle dolaşılabilir.
  - Diğer: `ensureCapacity(int size)` gerekirse kapasiteyi artırır; `trimToSize()` kapasiteyi mevcut boyuta indirir; `set(int i, <T> element)` i'nci konumdaki elemanı verilenle değiştirir; `remove(int i)` i'nci elemanı siler.
  - Geçersiz indiste `IndexOutOfBoundsException` fırlatılır; bu istisna denetimsizdir (unchecked), `try-catch` zorunlu değildir.
- Java liste yapılarının kalıtım ağacı (ekrandan, 00:35:00)
  - `java.lang` içindeki `«interface» Iterable<E>`: bunu gerçekleştiren her yapı for-each ile dolaşılabilir. `E` koleksiyondaki elemanların türüdür.
  - `java.util` içindeki `«interface» Collection<E>`: `add(e : E) : boolean`, `clear()`, `contains(o : Object) : boolean`, `isEmpty() : boolean`, `iterator() : Iterator<E>`, `remove(o : Object) : boolean`, `size() : int`.
  - `AbstractCollection<E>` bu iki arayüzü gerçekleştirir; doğrudan kullanılmaz.
  - `AbstractList<E>` (`AbstractCollection`'dan türer, `List<E>` arayüzünü gerçekleştirir): `indexOf(e : E) : int`, `get(index : int) : E`, `set(index : int, e : E) : E`, `remove(index : int) : E`.
  - `«interface» List<E>` (`Collection`'ı genişletir): `get(index : int) : E`, `indexOf(o : Object) : int`.
  - Somut sınıflar: `ArrayList<E>`, `Vector<E>` (`elementAt`, `firstElement`, `lastElement`) ve `AbstractSequentialList<E>` üzerinden `LinkedList<E>` (`addFirst`, `addLast`, `getFirst`, `getLast`).
- Bire-çok ilişkiyi `ArrayList` ile gerçekleme: `Course`–`Student` örneği (ekrandan, 01:10:00)
  - UML: `Course` (`code, name : String`, `students : ArrayList<Student>`, `capacity : int`; kurucu, getter'lar, `getStudentCount()`, `addStudent(Student) : boolean`, `increaseCapacity(newCapacity : int)`, `findStudent(number : String) : Student`, `showClassList()`) ile `Student` (`number, name : String`) arasında 1–`*` ilişki; test sınıfı `main` metoduyla `Course`'u kullanır.
  - `capacity` üyesi bellek için değil, iş mantığı (dersin kontenjanı) içindir.
  - Kod Eclipse'te yazıldı ve elle yazılmış bir test sınıfıyla denendi (ayrıntılar aşağıda).
- Örnek soru: UML'de çokluk (multiplicity) gösterimi (ekrandan, 01:50:00)
  - "Sıfır ya da daha fazla" çokluğu tek başına `*` ile gösterilir. Alt sınır sıfırdan büyükse `1..*` gibi yazılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri yapısını tanımladıktan sonra mutlaka ilklendirin
  - `students = new ArrayList<Student>();` satırı unutulmamalıdır; kurucu otomatik oluşturulsa bile bu satır elle eklenir. Aksi halde ilk kullanımda `NullPointerException` alınır.
- Eleman sayısı için `size()` kullanın
  - `size()` kapasiteyi değil gerçekte tutulan eleman sayısını verir. Liste kapasitesi kuramsal olarak sınırsızdır.
- `set` araya ekleme yapmaz, üzerine yazar
  - Hoca önce `set`'in araya ekleme yaptığını söyledi, sonra dokümantasyona bakıp düzeltti: `set(index, e)` o konumdaki elemanı değiştirir ve üzerine yazılan (eski) elemanı döndürür; böylece eski eleman başka bir yere konabilir. `remove(index)` da silinen elemanı döndürür.
- Olabildiğince az şey ezberleyin
  - `LinkedList` ve `Vector`'ün ek metotları yerine `Collection` arayüzü ve `AbstractList`/`List` metotlarını bilmek yeterlidir. Örneğin `firstElement()` yerine `get(0)`, `lastElement()` yerine `get(size() - 1)` yazılabilir.
- Diziyle değil veri yapısıyla yazınca for-each güvenle kullanılır
  - Dizilerle yazılan bire-çok ilişkide (galeri–araba örneği) dizinin boş hücreleri yüzünden for-each kullanılamıyor, sayaç değişkenine kadar sıradan for döngüsü gerekiyordu. `ArrayList`'te boş hücre olmadığından for-each ile `NullPointerException` riski yoktur.
- Testte nesne eşitliği daha anlamlıdır
  - `findStudent("...") != ogrenci3` biçimindeki test, dönen nesnenin beklenen nesnenin kendisi olup olmadığını (nesne eşitliği) denetler. `findStudent(...) == null` testi ise yalnız bir nesne dönüp dönmediğine bakar; aynı numarayla yanlışlıkla başka bir öğrenci eklenmişse bunu yakalayamaz. Bu yüzden ilk test daha anlamlıdır.
- UML'de `0..*` yazmayın
  - `*` zaten sıfırı kapsar; `0..*` gereksiz tekrardır (doğru şık tek başına `*`). Alt sınır varsa `1..*` gibi yazılır.

## Kısa Tekrar Notları

- Jenerik programlama: tür bağımsız, yeniden kullanılabilir kod. Java'da JSE 5.0 ile geldi; C++ şablonlarına benzer.
- Jenerik olmayan `ArrayList` `Object` tutar, tür dönüşümü gerektirir.
- Tanım ve ilklendirme: `ArrayList<Person> liste = new ArrayList<Person>();`.
- Bağlı liste: düğüm = eleman + next işaretçisi; baş referansı kaybedilmemeli; kuyruğun next'i `null`.
- Bağlı liste: büyütme, araya ekleme ve silme kolay; doğrudan erişim yok.
- Türler: tek yönlü, çift yönlü, dairesel, çift yönlü dairesel.
- `ArrayList`: `add`, `get`, `size`, `ensureCapacity`, `trimToSize`, `set`, `remove`.
- `set` ve `remove(index)` eski/silinen elemanı döndürür. `IndexOutOfBoundsException` denetimsizdir.
- `Iterable<E>` for-each'i mümkün kılar. `Collection<E>`: `add, clear, contains, isEmpty, iterator, remove, size`.
- `indexOf` eleman yoksa negatif değer (-1) döndürür.
- `Vector` thread-safe'dir; `ArrayList` ve `LinkedList` değildir.
- `Course` örneğinde `addStudent`: önce aynı numaralı öğrenci var mı ve kontenjan dolu mu diye bak, sorun yoksa `return students.add(aStudent);`.
- `increaseCapacity`: yeni kapasite kayıtlı öğrenci sayısından büyükse ata; `ensureCapacity` çağrısı isteğe bağlıdır.
- UML'de "sıfır ya da daha fazla" = `*`.

## Detaylı Açıklamalar

- Neden jenerik sınıf?
  - Veri Yapıları dersinde tamsayı tutan bir bağlı liste yazdığınızı düşünün. Gerçek sayılar için de aynı liste gerekirse, mantık aynı kaldığı hâlde bütün yapıyı ve fonksiyonları kopyalayıp yalnız düğüm türünü değiştirmeniz gerekir. Nesneye yönelik programlamada çok sayıda sınıf yazıldığı için bu iş içinden çıkılmaz hâle gelir. Uygulama mantığını düğüm türünden bağımsız tanımlamanın yolu jenerik programlamadır.
  - Eski Java'da tek liste gerçeklemesi `Object` tutan `ArrayList` idi. Her şey konabiliyordu, ama elemanın kendi metodunu çağırmak için tür dönüşümü gerekiyordu. Jenerik tanımda `T` (ya da `E`) açılı ayraçlar arasında verilen somut türü temsil eder; `ArrayList<Person>` için `T` = `Person`'dır.
- Bağlı listede silme ve ekleme
  - Silme: silinecek düğümden bir önceki düğüm bulunur, onun next işaretçisi silinecek düğümün next'ine yönlendirilir. Artık hiçbir referansın göstermediği düğümü Java sanal makinesinin çöp toplayıcısı temizler.
  - Ekleme: yeni düğümün ekleneceği yerden önceki düğüm bulunur; yeni düğümün next'i o düğümün next'ini gösterir, önceki düğümün next'i de yeni düğümü gösterir.
  - Dizide silmede sağdaki bütün elemanlar bir sola kaydırılır ve eleman sayısı güncellenir; eklemede hem kaydırma hem gerekirse büyütme gerekir.
- İterator ve for-each
  - Bir koleksiyondan iterator alınıp baş işaretçisi yerine onunla dolaşılabilir. JDK 1.5'ten beri for-each döngüsü bunu kolaylaştırır: `Iterable` gerçekleyen her yapı for-each'e verilebilir. Birden çok dolaşma türü gerekiyorsa koleksiyon kütüphanesinin ayrıntılarına inmek gerekir (bu konuya ayrılmış kitaplar vardır: Java Collections Framework).
- `Vector`, `LinkedList` ve `ArrayList`
  - `Vector` thread-safe bir liste gerçeklemesidir: çok iş parçacıklı programlarda paylaşılan veride yarış koşulları ve tutarsızlık oluşmaması için kullanılır (çok iş parçacıklılık dönemin son konusudur). Ek metotları (`elementAt`, `firstElement`, `lastElement`) `get` ile kolayca yazılabildiği için ezberlemeye gerek yoktur.
  - `LinkedList` thread-safe değildir; `addFirst`, `addLast`, `getFirst`, `getLast` gibi ek metotları vardır.
  - Hoca `ArrayList`'in arka planda elemanları bir dizide sakladığını, bu yüzden `get`/`set` başarımının daha iyi, büyütme ve araya ekleme üstünlüklerinin ise daha zayıf olduğunu söyledi ve bağlı liste üstünlükleri istendiğinde `LinkedList`'i önerdi.
  - Ders sonrası not: Hoca `ArrayList`'in `get` metodunun baştan başlayıp sırayla ilerlediğini ve `Vector`'ün de "saf bağlı liste" olduğunu söyledi. Doğrusu: `ArrayList` ve `Vector` diziye dayalıdır, `get(i)` doğrudan (sabit zamanda) erişir. Sırayla dolaşan yapı `LinkedList`'tir; Java'daki `LinkedList` de çift yönlü bağlı listedir. Slayttaki "single-linked" ifadesi de büyük olasılıkla bu anlamda doğru değildir.
- `Course` sınıfının kodu (ekrandan, 01:35:00)

  ```java
  package hafta10;
  import java.util.*;
  public class Course {
      private String code, name;
      private ArrayList<Student> students;
      private int capacity;

      public Course(String code, String name, int capacity) {
          this.code = code; this.name = name;
          this.capacity = capacity;
          students = new ArrayList<Student>();
      }
      public String getCode() { return code; }
      public String getName() { return name; }
      public int getCapacity() { return capacity; }
      public int getStudentCount() {
          return students.size();
      }
      public Student findStudent( String number ) {
          for( Student aStudent : students )
              if( aStudent.getNumber().equals(number) )
                  return aStudent;
          return null;
      }
      public boolean addStudent( Student aStudent ) {
          if( findStudent(aStudent.getNumber()) != null
                  || capacity == students.size() )
              return false;
          return students.add(aStudent);
      }
      public void increaseCapacity( int newCapacity ) {
          if( newCapacity > students.size() ) {
              capacity = newCapacity;
              students.ensureCapacity(newCapacity); //optional, wiser
          }
      }
      public void showClassList() {
          System.out.println("Class list of "+code+name);
          for( Student aStudent : students )
              System.out.println(aStudent.getNumber()+" "+aStudent.getName());
      }
  }
  ```

  - `addStudent` içinde `students.add(aStudent); return true;` yazılabilirdi; ama `add` işlemin başarısını `boolean` olarak döndürdüğü için doğrudan `return students.add(aStudent);` yazmak daha iyidir.
  - Ders notundaki sürümde `findStudent` `compareTo(number) == 0` ile, burada `equals` ile karşılaştırır; hoca `equals`'ı tercih etti. Ders notundaki `increaseCapacity` kapasitenin azaltılmasını engeller (`newCapacity <= capacity` ise `return`), derste yazılan sürüm ise kapasitenin kayıtlı öğrenci sayısının altına inmesini engeller; hoca ders notundaki mantığı daha anlamlı buldu.
  - Hoca ayrıca sıradan for döngüsü ve `students.get(i)` ile sıra numarası da yazan ikinci bir `showClassListV2` sürümü yazdı. <!-- BELİRSİZ: showClassListV2'nin tam kodu karelerde görünmüyor. -->
- Elle yazılmış test (ekrandan, 01:40:00 ve 01:45:00)
  - Kapasitesi 3 olan bir ders açılır. Birinci öğrenci eklenir (`false` dönerse "Problem #1"). Aynı öğrenci tekrar eklenmeye çalışılır (`true` dönerse "Problem #2"). İkinci ve üçüncü öğrenci eklenir. Dördüncü öğrenci kontenjan dolu olduğu için eklenememelidir ("Problem #3"). Üçüncü öğrenci numarasıyla aranır ve dönen nesnenin aynı nesne olduğu denetlenir ("Problem #4"), ayrıca `null` dönmediği denetlenir ("Problem #5"). Kapasite 4'e çıkarılır ve dördüncü öğrenci artık eklenebilmelidir ("Problem #6"). Sonunda "End of test" ve sınıf listesi yazdırılır.
  - Derste hiçbir "Problem" satırı çıkmadı; sınıf listesinde dört öğrenci görüntülendi. Kapasite 6'ya çıkarılıp liste yeniden yazdırıldığında da for-each ve sıradan for sürümleri hata vermedi. Bu sınamanın JUnit ile otomatik yapılması bir sonraki derse kaldı.
- Çokluk sorusu
  - "Aşağıdakilerden hangisi UML'de 'sıfır ya da daha fazla' çokluğu anlamına gelir?" sorusunda doğru cevap tek başına `*`'dır. `0..*` "adım, ismim ... " der gibi gereksiz bir tekrardır; internette görülse de yanlış kullanımdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
