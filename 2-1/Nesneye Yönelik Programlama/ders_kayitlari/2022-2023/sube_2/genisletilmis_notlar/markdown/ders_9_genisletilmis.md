# Ders 9 Genişletilmiş Notu: Java'da Jenerik Sınıflar ve Veri Yapılarına Giriş: Bağlı Listeler ve ArrayList

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Jenerik programlama ve bölümün amacı
- 2. Veri yapılarına kısa giriş
- 3. Bağlı listeler
- 4. Jenerik sınıflara neden ihtiyaç var?
- 5. ArrayList sınıfı ve metotları
- 6. Java liste yapılarının kalıtım ağacı
- 7. Uygulama: bire-çok ilişkiyi ArrayList ile gerçekleme
- 8. Elle yazılmış test ve çalıştırma
- Örnek Sorular
- Dersin Toparlaması

## 1. Jenerik programlama ve bölümün amacı

Dersin bu bölümü İngilizce slaytlarla, "Intro. Generic Classes and Data Structures in Java" başlığıyla işlendi. Hoca konunun zor olmadığını, yalnızca birkaç ayrıntının akılda tutulması gerektiğini söyleyerek başladı.

Jenerik programlama (generic programming), birçok farklı türdeki nesne için yeniden kullanılabilen kod yazmaktır (ekrandan, 00:05:00). Java ve C# gibi yeni diller jenerikleri destekler; nesneye yönelik olsun ya da olmasın birçok yeni dil bu özelliği sunar, çünkü jenerik sınıflar (nesneye yönelik olmayan dillerde jenerik struct'lar) gerçek bir ihtiyaçtır. Java'nın jenerikleri, en azından yüzeyde, C++'taki şablonlara (template) benzer.

Slayta göre bölümün amacı:

- Jenerik sınıfların kullanımını tanıtmak.
- Bunu Java ile hazır gelen bazı jenerik sınıfların kullanımını öğreterek yapmak.
- Örnekleri `java.util` kütüphanesindeki temel veri yapılarından seçmek; bu yüzden ders notlarında bu veri yapılarına kısa bir giriş de vardır.

Bölümün amacı olmayanlar ise kendi jenerik sınıfınızı yazmayı öğretmek ve veri yapılarını öğretmektir. Veri yapılarının ayrıntıları aynı adlı Veri Yapıları dersinin konusudur; burada bu yapılar yeniden yazılmayacak, Java kütüphanesindeki ilgili sınıflar `import` edilerek kullanılacaktır. Kendi jenerik sınıfını yazmak isteyen herhangi bir Java kitabına bakabilir.

## 2. Veri yapılarına kısa giriş

Slayttaki tanımlar şöyledir (ekrandan, 00:10:00):

- Veri yapısı, verinin bilgisayar belleğinde düzenlenme şemasıdır.
- Genel anlamda her veri gösterimi bir veri yapısıdır. Örnek: bir tamsayı.
- Daha tipik anlamda veri yapısı, bir veri öğeleri topluluğunun düzenlenmesidir.
- Verinin düzenlenme biçimi programın farklı işlerdeki başarımını etkiler.
- Veri yapısı ve algoritma seçimi, bir programın birkaç saniyede ya da günlerce çalışması arasındaki farkı yaratabilir.
- Yaygın veri yapıları: diziler, listeler, yığıtlar, kuyruklar, yığınlar (heap), ağaçlar ve çizgeler.

Hoca "her veri gösterimi bir veri yapısıdır" ifadesini tamsayı örneğiyle açtı. Bir tamsayı dört bayttır, ama bu dört bayt bellekte farklı sıralarla tutulabilir: en anlamlı bayt en solda ve en az anlamlı bayt en sağda, ya da tam tersi, hatta iki baytlık yarımların yer değiştirdiği bir düzen. Hangisinin kullanılacağı bilgisayar mimarisine bağlıdır.

> **Ek bilgi (derste anlatılmadı):** Bu bayt sırası kavramına "endianness" denir. En anlamlı baytın düşük adreste tutulduğu düzene big-endian, en az anlamlı baytın düşük adreste tutulduğu düzene little-endian denir; örneğin x86 işlemciler little-endian düzen kullanır.

Doğru düzenleme, çözülecek problemin ihtiyaçlarına göre yapılmalıdır; farklı veri yapıları farklı işler için iyileştirilmiştir. Programcı, programdaki gereksinimlerin çoğunluğunun ne olduğuna bakıp uygun veri yapısını seçmelidir. Bu yapıların her birinin birden çok gerçeklemesi vardır; örneğin bir veritabanı tablosunun indeksini kurmak için farklı ağaç türleri kullanılır. Bu derste bağlı listeler ve hash tabloları işlenecektir; bu derste bağlı listeler ele alındı.

## 3. Bağlı listeler

### 3.1 Tanım

Bağlı liste (linked list), kendine referans veren (self-referential) sınıf nesnelerinin doğrusal bir topluluğudur; bu nesnelerin her birine düğüm (node) denir. Düğümler birbirine işaretçilerle bağlıdır; hoca bunu tespih tanelerine benzetti.

- İlk düğüme özel olarak baş düğüm (head node) denir.
- Son düğüme kuyruk düğüm (tail node) denir.
- Baş düğümün referansı her zaman tutulmalıdır. Son düğümü tutmak gerekmez, çünkü son düğüm başka hiçbir düğümü göstermez ve listenin bittiği oradan anlaşılır.
- Baş düğüm kaybedilirse, liste yalnızca tek yönlü bağlıysa bir daha geri dönülemez. Çift yönlü bağlıysa başa ulaşılabilir, ama çoğu zaman bellekten tasarruf için tek yönlü liste kullanılır.

Bir koleksiyondan iterator da alınabilir; bu durumda yapıyı dolaşmak için baş işaretçisi yerine iterator kullanılır. JDK 1.5'ten beri bu iş for-each döngüsüyle çok kolaydır: herhangi bir veri yapısı for-each döngüsüne verilip elemanları dolaşılabilir. Yapı birden çok dolaşma türünü destekliyorsa, bunları kullanmak için Java'nın veri yapıları kütüphanesinin derinliklerine inmek gerekir. Hoca, yalnızca Java ile hazır gelen veri yapılarının ayrıntılarına ayrılmış kitaplar (Java Collections Framework) bulunduğunu belirtti.

### 3.2 Slayttaki örnek

Slayttaki örnek `Integer` nesneleri tutan bir bağlı listedir (ekrandan, 00:15:00):

```text
[49 | •] --> [15 | •] --> [73 | •] --> [87 | •] --> [10 | null]
  ^                                                   ^
  baş düğüm (head)                                    kuyruk düğüm (tail)
```

Slayttaki açıklamalar:

- Her düğüm bir eleman (bir nesne) ve bir işaretçiden oluşur.
- Baş düğüm 49'u tutan düğümdür.
- Kuyruk düğüm 10'u tutan düğümdür; işaretçisi `NULL`dır (hiçbir yeri göstermez, listenin sonu).

Hoca, buradaki sayıların ilkel `int` değerleri değil, `int` türünün sarmalayıcısı olan `Integer` nesneleri olduğunu özellikle hatırlattı. Düğümün ilk kısmı `Integer` nesnesi, ikinci kısmı sonraki düğümün işaretçisidir.

### 3.3 Diziye göre üstünlükler

Birinci üstünlük listeyi büyütmenin çok kolay olmasıdır. Yeni bir düğüm ayrılır, içine bilgi konur, kuyruk düğümün next işaretçisi bu yeni düğüme yönlendirilir ve yeni düğüm artık kuyruk olur. Diziyi büyütmek için ise önce daha büyük yeni bir dizi oluşturulmalı, eski dizideki her değer tek tek yeni diziye kopyalanmalı, sonra eski dizi referansı yeni diziye çevrilmelidir. Bu iş diziyi her büyütmek gerektiğinde yapılır.

İkinci üstünlük herhangi bir konuma eleman eklemek ya da oradan silmektir:

- Silme: örneğin listenin ortasındaki bir düğüm silinecekse, önce silinecek düğümden bir önceki düğüm bulunur. Bu önceki düğümün next işaretçisi, silinecek düğümün next işaretçisine eşitlenir. Bundan sonra Java sanal makinesinin çöp toplayıcısı (garbage collector) artık erişilemeyen düğümü bellekten temizlenebilir olarak işaretler.
- Ekleme: yeni düğümün hangi düğümden sonra ekleneceği bulunur. Bu düğümle sonraki düğüm arasındaki bağ koparılır; mevcut düğüm yeni düğümü gösterir, yeni düğümün next işaretçisi de mevcut düğümün eski sonraki düğümünü gösterir.

Dizide bu işlemler zordur. Bir eleman silmek için sağındaki bütün elemanlar birer konum sola kaydırılmalı ve eleman sayısı güncellenmelidir. Araya eklemek ise kaydırmanın yanında gerekirse diziyi büyütmeyi de gerektirir. Ayrıca bazı sıralama algoritmaları bağlı listelerde çok daha hızlı çalışır.

### 3.4 Tek sakınca: doğrudan erişim yok

Bağlı listenin tek sakıncası doğrudan erişimin olmamasıdır. Dizilerin tek üstünlüğü budur: dizide herhangi bir indise doğrudan erişilir. Bağlı listede örneğin dördüncü elemana ulaşmak için baştan başlanıp next işaretçileri izlenmelidir; o düğüme doğrudan erişilemez.

### 3.5 Bağlı liste türleri

- Tek yönlü bağlı liste (singly linked list): örnekteki liste.
- Çift yönlü bağlı liste (doubly linked list): her düğümde ayrıca bir önceki düğümü gösteren "previous" işaretçisi bulunur. Baş düğümün previous işaretçisi `null`dır.
- Dairesel liste (circular list): uçlardaki işaretçiler `null` olmaz. Çift yönlü dairesel listede baş düğümün previous işaretçisi kuyruğu, kuyruğun next işaretçisi başı gösterir.

Bu derste tek yönlü, dairesel olmayan bağlı listeler kullanılacaktır. Açık bir gereksinim yoksa bellekten tasarruf için tek yönlü liste tercih edilir.

## 4. Jenerik sınıflara neden ihtiyaç var?

### 4.1 Jenerik öncesi Java

Java'nın eski sürümlerinde jenerik sınıflar yoktu ve tek liste gerçeklemesi `ArrayList` idi (ekrandan, 00:25:00). Slayttaki ilklendirme:

```java
ArrayList myList = new ArrayList();
```

Böyle bir tanımda düğümler `Object` örnekleridir. Hoca Java'nın "kozmik üst sınıfı" `Object`'i hatırlattı: yazılan her sınıf aslında `Object`'ten türer. Bu yüzden `Object` tutacak bir veri yapısına her türden nesne konabilir. Ama bu nesnelerin kendi metotlarını kullanmak için tür dönüşümü (typecasting) zorunludur; hoca tür dönüşümünün yakında ayrıca işleneceğini, ama bunun hoş bir şey olmadığını söyledi. Neyse ki jenerik programlama desteği JSE 5.0 ile geldi.

Jenerik programlama Java ile ortaya çıkmış bir şey değildir, çok daha eskidir; örneğin C++'ta şablon sınıflar (template classes) vardı ve bunlar Java'nın jenerik sınıflarına oldukça benzer.

### 4.2 Kopyala-yapıştır programlama sorunu

Hoca Veri Yapıları dersini hatırlattı. Tamsayı tutan bir bağlı liste yazdığınızı düşünün. Tamsayılar yerine gerçek sayılarla çalışmak gerekirse ne yaparsınız? Kopyala-yapıştır programlama yapmanız gerekir: veri yapısının mantığı aynıdır, yalnızca düğümdeki verinin türü farklıdır, ama bütün yapıları ve fonksiyonları yeniden kodlarsınız. Nesneye yönelik programlamada çok sayıda farklı sınıf yazıldığı düşünülürse, her biri için ayrı veri yapısı kodlamak tam bir kâbustur.

Uygulama mantığını düğümdeki verinin türünden bağımsız tanımlamanın bir yolu varsa, bu bizi jenerik programlamaya götürür. Slaytta da örneklendiği gibi, `String` ve `File` nesnelerini toplamak için ayrı sınıflar yazmak ya da kullanmak istemezsiniz ve buna gerek de yoktur: tek bir `ArrayList` sınıfı her sınıftan nesneyi toplayabilir ve jenerik programlamanın bir örneğidir.

### 4.3 Jenerik tanım ve ilklendirme

Örnek: içinde `Person` örnekleri tutulacak bir `ArrayList` oluşturmak (ekrandan, 00:25:00):

```java
ArrayList<Person> liste = new ArrayList<Person>();
```

- Önce veri yapısının adı yazılır, sonra küçüktür ve büyüktür işaretleri (açılı ayraçlar) arasına eleman türünün sınıf adı yazılır. Bu gösterim "içinde `Person` nesneleri tutulacak bir `ArrayList`" anlamına gelir.
- Sol taraf yalnızca tanımdır. Diziler nasıl ilklendiriliyorsa her veri yapısı da ilklendirilmelidir.
- İlklendirmede yine `new` anahtar kelimesi ve kurucu adı yazılır. Kurucu adı sınıf adıyla aynıdır; jenerik sınıflarda veri yapısı adı ile eleman türü (burada `Person`) birlikte sınıf adını oluşturur. Bu yüzden kurucu çağrısı da `new ArrayList<Person>()` biçimindedir.
- Varsayılan kurucunun çağrılması yeterlidir.

## 5. ArrayList sınıfı ve metotları

### 5.1 Temel metotlar

Slayttaki temel metotlar (ekrandan, 00:30:00):

- `add( <T> object )`: listenin sonuna `T` türünde bir eleman ekler.
- `<T> get( int i )`: i'nci elemanı döndürür.
- `int size()`: listedeki eleman sayısını döndürür.
- Listenin tamamı for-each döngüsüyle kolayca dolaşılabilir.

Gösterimdeki `<T>`, jenerik sınıf hangi nesne türüyle tanımlandıysa o türü ifade eder. Önceki slayttaki listede `T`, `Person`'dır, çünkü liste `Person` nesneleri tutacak biçimde tanımlanmıştır. `add` ile her yeni eleman sona eklenir.

`size()` listenin kapasitesini değil, koleksiyonda gerçekte kaç eleman bulunduğunu döndürür; hoca liste kapasitesinin kuramsal olarak sınırsız olduğunu söyledi.

> **Ders sonrası not:** Hoca `get` metodunun baş düğümden başlayıp sırayla ilerleyerek elemanı bulduğunu söyledi. `ArrayList` arka planda bir dizi kullandığı için `get(i)` büyük olasılıkla doğrudan, sabit zamanda erişir; sırayla dolaşan `LinkedList`'tir. Hoca da dersin ilerleyen kısmında `ArrayList`'in elemanlarını bir dizide sakladığını ve bu yüzden `get`/`set` başarımının daha iyi olduğunu söyledi.

### 5.2 Diğer metotlar

Slayttaki diğer metotlardan bir seçki (ekrandan, 00:30:00):

- `ensureCapacity( int size )`: gerekirse bu `ArrayList` örneğinin kapasitesini artırır; en az bu kadar `T` türü eleman tutacak bellek ayrılmasını sağlar.
- `trimToSize()`: kapasiteyi listenin mevcut boyutuna indirir. Beklenen sayıda eleman gelmediyse ve bellek azalıyorsa bellekten tasarruf için kullanılır.
- `set( int i, <T> element )`: belirtilen konumdaki elemanı verilen elemanla değiştirir.
- `remove( int i )`: i'nci elemanı listeden siler.
- Mevcut boyut i'den küçükse `IndexOutOfBoundsException` fırlatılır; bu istisna denetimsizdir (unchecked).

Hoca `set` metodunu önce "elemanı herhangi bir konuma ekler" diye anlattı; dönüş değerini sorduğunda dokümantasyona bakıp düzeltti (bkz. 6.3). Geçersiz konumda `IndexOutOfBoundsException` alınır, ama bu istisna denetimsiz olduğu için `set` ve `remove` çağrılarını `try-catch` içine almak zorunlu değildir.

## 6. Java liste yapılarının kalıtım ağacı

### 6.1 Ağacın yapısı

Slayt, Java'daki liste yapılarının kalıtım ağacının bir kısmını UML sınıf diyagramı olarak gösterir (ekrandan, 00:35:00). Diyagramın metin hâli:

| Öğe | Paket | Türü / ilişkisi | Üyeler |
|---|---|---|---|
| `Iterable<E>` | `java.lang` | arayüz; not: "for-each döngüsünü mümkün kılar" | — |
| `Collection<E>` | `java.util` | arayüz | `+ add(e : E) : boolean`, `+ clear()`, `+ contains(o : Object) : boolean`, `+ isEmpty() : boolean`, `+ iterator() : Iterator<E>`, `+ remove(o : Object) : boolean`, `+ size() : int` |
| `AbstractCollection<E>` | `java.util` | `Iterable<E>` ve `Collection<E>` arayüzlerini gerçekler | — |
| `List<E>` | `java.util` | arayüz, `Collection<E>`'yi genişletir | `+ get(index : int) : E`, `+ indexOf(o : Object) : int` |
| `AbstractList<E>` | `java.util` | `AbstractCollection<E>`'nin alt sınıfı, `List<E>`'yi gerçekler | `+ indexOf(e : E) : int`, `+ get(index : int) : E`, `+ set(index : int, e : E) : E`, `+ remove(index : int) : E` |
| `AbstractSequentialList<E>` | `java.util` | `AbstractList<E>`'nin alt sınıfı | — |
| `LinkedList<E>` | `java.util` | `AbstractSequentialList<E>`'nin alt sınıfı | `+ addFirst(e : E)`, `+ addLast(e : E)`, `+ getFirst() : E`, `+ getLast() : E` |
| `Vector<E>` | `java.util` | `AbstractList<E>`'nin alt sınıfı | `+ elementAt(index : int) : E`, `+ firstElement() : E`, `+ lastElement() : E` |
| `ArrayList<E>` | `java.util` | `AbstractList<E>`'nin alt sınıfı | — |

Diyagramdaki bir başka not: "`E`, bir koleksiyondaki elemanların türüdür."

### 6.2 Iterable ve Collection

Ağacın kökünde `java.lang` paketindeki `Iterable` arayüzü vardır. Bu arayüz de jeneriktir, belirli bir `E` eleman türü için tanımlanır. Bu arayüzü gerçekleyen her veri yapısı for-each döngüsüyle dolaşılabilir; dolayısıyla bir yapının `Iterable` gerçeklediğini gördüğünüzde for-each kullanabilirsiniz.

`AbstractCollection` sınıfı `Iterable`'ı gerçekler. Bu sınıf doğrudan kullanılmaz, alt sınıfları kullanılır. Ayrıca jenerik `Collection` arayüzünü gerçekler. `Collection` arayüzündeki metotlar:

- `add`: `E` türünde bir elemanı koleksiyona ekler; işlem başarılıysa `true`, değilse `false` döndürür.
- `clear`: koleksiyondaki bütün elemanları siler.
- `contains`: bir `Object` alır, yani her türden nesne verilebilir. Nesne koleksiyondaysa `true`, değilse `false` döndürür; böylece herhangi bir veri yapısında belli bir eleman aranabilir. Bu metot ileride kullanılacaktır.
- `isEmpty`: koleksiyonda hiç eleman yoksa `true`, varsa `false` döndürür.
- `iterator`: koleksiyonun eleman türünü içeren bir iterator döndürür. for-each yine kullanılabilir, ama yapıda farklı dolaşmalar yapmak isteyen iterator'ın sunduğu metotları kullanabilir. Hoca, for-each olduğu için buna genellikle gerek olmadığını söyledi.
- `remove`: parametre olarak bir nesne alır; nesne veri yapısında varsa onu siler ve `true` döndürür, yoksa hiçbir şey silmez ve `false` döndürür.
- `size`: eleman sayısını döndürür.

### 6.3 AbstractList ve List

`AbstractList` sınıfı `AbstractCollection`'ın alt sınıfıdır; bu yüzden onun bütün alt sınıfları `Collection` ve `Iterable` arayüzlerini gerçekler ve yukarıdaki metotlara sahiptir. Ek metotlar:

- `indexOf`: jenerik türde bir nesne alır ve o elemanın konumunu döndürür. Eleman baş düğümdeyse 0 döndürür. Eleman veri yapısında yoksa negatif bir değer döndürür; hoca bunun -1 olması gerektiğini söyledi.
- `get`: bir indis alır ve o konumdaki elemanı döndürür. Liste kendini sırayla dolaşıp o konumdaki elemanı verir, ama bunu sizin yapmanız gerekmez.
- `set`: ilk parametre indis, ikincisi elemandır.
- `remove`: verilen indisteki elemanı siler.

Hoca `set` metodunun dönüş değerini hatırlamadığı için, önceden indirilmiş Java dokümantasyonunda `java.util` paketindeki `AbstractList` sınıfının `set` metoduna baktı. Dokümantasyona göre `set` aslında araya ekleme yapmaz, belirtilen konumdaki elemanı değiştirir (replace). Yani yeni elemanı o konuma koyarken oradaki nesnenin üzerine yazar. Ama size ikinci bir şans verir: dönüş değeri üzerine yazılan (koleksiyondan çıkarılan) elemandır, böylece istersek bu nesneyi başka bir yere koyabiliriz. `remove(index)` da benzer biçimde silinen elemanı döndürür; onu başka bir yere koyabilir ya da atabiliriz.

`List` arayüzü `Collection` arayüzünü genişletir. Hoca, önceki haftalardaki taşıtlar örneğinde gösterildiği gibi bir arayüzün başka bir arayüzü genişletebildiğini hatırlattı. `AbstractList` için anlatılan `get` ve `indexOf` metotları aslında `List` arayüzünde tanımlıdır.

### 6.4 Somut sınıflar: ArrayList, Vector, LinkedList

`AbstractList`'in doğrudan kullanılabilecek iki alt sınıfı vardır: örnekte kullanılacak `ArrayList` ve `Vector`.

`Vector` thread-safe bir liste gerçeklemesidir. Çok iş parçacıklılık (multi-threading) dönemin son konusu olarak işlenecektir. Paralel çalışan görevler arasında paylaşılan veri varsa yarış koşulları (race conditions) ve veri tutarsızlıkları oluşabilir; bunların önüne geçmek için nesne kilitleri ve thread-safe veri yapıları kullanılır. `Vector`'ün ayrıca bazı ek metotları vardır:

- `elementAt(index)`: verilen konumdaki elemanı döndürür; ama zaten `get` metodu aynı işi yapar.
- `firstElement()` ve `lastElement()`: ilk ve son elemanı verir. Bunların yerine `get(0)` ve `get(size() - 1)` yazılabilir; dizilerde olduğu gibi 0. konum baş elemandır, son eleman `size() - 1` konumundadır.

`AbstractSequentialList` adlı bir ara sınıf da vardır; `AbstractList`'ten türer ve onun alt sınıfı `LinkedList`'tir. `LinkedList` de thread-safe değildir. `addFirst`, `addLast`, `getFirst`, `getLast` gibi yararlı ek metotları vardır; ama bunların yerine de `Collection` arayüzünün metotları uygun biçimde kullanılabilir.

> **Hocanın vurgusu:** "Yerinizde olsam olabildiğince az şey ezberlemeye çalışırdım." `LinkedList` ve `Vector`'ün ek metotlarını ezberlemek yerine `Collection` arayüzünün ve `AbstractList`/`List`'in metotlarını bilmek yeterlidir.

Hoca ek metotları ezberlemeyi gerekli görmese de `LinkedList` sınıfının kullanılmasını önerdi. Gerekçesi şuydu: `ArrayList` elemanlarını arka planda bir dizi yapısında saklar, yani saf bir bağlı liste değildir. Bu yüzden `get` ve `set` metotlarının çalışma zamanı başarımı `ArrayList`'te daha yüksektir, ama eleman eklemek ve yapıyı büyütmek gibi bağlı listeye özgü üstünlükler `ArrayList`'te o kadar belirgin değildir. Java'yı geliştirenler bu çağrıları iyileştirmiş olsa da bağlı liste üstünlükleri söz konusu olduğunda `LinkedList` kadar hızlı olmamalıdır.

> **Ders sonrası not:** Hoca `LinkedList` ile birlikte `Vector`'ün de "saf bağlı liste" olduğunu söyledi. Doğrusu: `Vector` de `ArrayList` gibi büyük olasılıkla diziye dayalıdır (aralarındaki temel fark `Vector`'ün eşzamanlı erişime karşı korumalı olmasıdır). Diziye dayanmayan, düğümlerle çalışan sınıf `LinkedList`'tir; Java'daki `LinkedList` de büyük olasılıkla çift yönlü bağlı listedir. Slaytta `ArrayList` için yazan "single-linked" ifadesi de bu bakımdan büyük olasılıkla yanıltıcıdır.

## 7. Uygulama: bire-çok ilişkiyi ArrayList ile gerçekleme

### 7.1 Tasarım

Aradan sonra teorinin pratiğe dökülmesine geçildi. İlk uygulamada `ArrayList` kullanıldı, ama `ArrayList`'e özgü hiçbir metot kullanılmadı; dolayısıyla tür `LinkedList` olarak değiştirilse de kod çalışır.

Örnek, bir ders (`Course`) ile derse kayıtlı öğrenciler (`Student`) arasındaki bire-çok (1-`*`) ilişkidir. Slayttaki UML sınıf diyagramı (ekrandan, 01:10:00):

| Sınıf | Üye alanlar | Metotlar |
|---|---|---|
| `Course` | `- code, name : String`; `- students : ArrayList<Student>`; `- capacity : int` | `+ Course(code, name : String, capacity : int)`, `+ getCode() : String`, `+ getName() : String`, `+ getCapacity() : int`, `+ getStudentCount() : int`, `+ addStudent(Student) : boolean`, `+ increaseCapacity(newCapacity : int)`, `+ findStudent(number : String) : Student`, `+ showClassList()` |
| `Student` | `- number, name : String` | `+ Student(number, name : String)`, `+ getNumber() : String`, `+ getName() : String` |
| Test sınıfı | — | `+ main(String[]) {static}` |

İlişkiler: `Course` ile `Student` arasında `Course` ucunda 1, `Student` ucunda `*` çokluklu bir ilişki vardır; test sınıfı `Course` ve `Student` sınıflarına bağımlıdır (kesikli oklar).

`Student` sınıfı çok basittir: her öğrencinin bir numarası ve adı vardır, kurucu bunları parametre olarak alır, getter metotları vardır. Bu sınıf önceki örneklerden kopyalanarak alındı.

`Course` sınıfında ders kodu ve adı `String`'tir. Öğrenciler `Student` türünde bir `ArrayList`'te tutulur. Bir de `capacity` üyesi vardır. Hoca bu üyenin `ArrayList` için gerekli olmadığını, yalnızca iş mantığı (business logic) için bulunduğunu vurguladı: her dersin bir azami kontenjanı vardır ve bu aşılmamalıdır. Bunun bellek gereksinimiyle ya da sabit boyutla ilgisi yoktur. Talebin çok olacağı öngörülen bir ders açıldığında herkesin o derse yığılmasını önlemek için kontenjan konur.

Metotların görevleri:

- `getStudentCount`: derse gerçekte kaç öğrencinin kayıtlı olduğunu döndürür.
- `addStudent`: derse öğrenci ekler, ama önce tutarlılık denetimi yapar. Dersin kontenjanı dolmamış olmalıdır (yine iş mantığı; kontenjan istenirse kolayca artırılabilir, liste gerçeklemesinde bunun bir maliyeti yoktur) ve aynı öğrenci iki kez eklenmemelidir. Kurallara aykırı bir durum yoksa öğrenci `ArrayList`'e eklenir ve `true` döner, yoksa `false` döner.
- `increaseCapacity`: bir setter kadar basittir, çünkü `ArrayList`'i büyütmek için ek bir şey yapmak gerekmez. Sıradan bir dizi olsaydı birçok iş yapmak gerekirdi.
- `findStudent`: öğrenci numarasını parametre olarak alır; öğrenci derse kayıtlıysa o öğrenci nesnesini, değilse `null` döndürür.
- `showClassList`: derse kayıtlı bütün öğrencileri listeler.

### 7.2 Kodlama adımları

Kod Eclipse'te `hafta10` paketinde yazıldı. Önce `java.util` paketi içe aktarıldı ve üye alanlar tanımlandı. Kurucu, Eclipse'in "Generate Constructor using Fields" seçeneğiyle `code`, `name` ve `capacity` alanlarından üretildi; ama veri yapısının ilklendirilmesi elle eklendi:

```java
students = new ArrayList<Student>();
```

> **Hocanın vurgusu:** Veri yapısını ilklendirmeyi unutmayın; bu önemlidir. Varsayılan kurucu yeterlidir.

Getter'lar yine Eclipse ile üretilip tek satıra indirildi. `getStudentCount` metodu `ArrayList`'teki eleman sayısını, yani `students.size()` değerini döndürür. Bu değer kapasite değil, gerçekte saklanan eleman sayısıdır.

Aynı öğrencinin iki kez eklenmemesi için öğrenci numarasıyla arama yapan bir metot gerekir. Bu yüzden `addStudent`'tan önce `findStudent` yazıldı. Arama için for-each döngüsü kullanıldı; yazımı dizilerdekine benzer, çünkü bunların hepsi koleksiyondur. `aStudent` adlı geçici nesne referansı her yinelemede `students` listesinin bir elemanını gösterir. Bu öğrencinin numarası verilen numaraya eşitse öğrenci bulunmuştur ve döndürülür. Böyle bir öğrenci yoksa döngü bir şey döndürmeden biter ve o noktada `null` döndürülür.

`addStudent` metodunda önce tutarlılık denetimleri yazıldı: verilen öğrencinin numarasıyla `findStudent` çağrıldığında `null` dışında bir değer dönüyorsa o numarayla kayıtlı bir öğrenci zaten vardır; ya da kapasite öğrenci sayısına ulaşmışsa (`getCapacity()`, `getStudentCount()` ya da `students.size()` kullanılabilir, hepsi aynıdır) `false` döndürülür. Aksi hâlde öğrenci eklenir.

Hoca önce `students.add(aStudent); return true;` biçimini düşündü, ama `add` metodunun işlemin başarılı olup olmadığına göre bir `boolean` döndürdüğünü hatırlatarak doğrudan `return students.add(aStudent);` yazmayı tercih etti: ekleme sırasında bir şey ters giderse bu bilgi de çağırana iletilir.

`increaseCapacity` için yalnızca atama yapılmadı, çünkü biri metoda kayıtlı öğrenci sayısından küçük bir değer verebilir. Örneğin derse 17 öğrenci kayıtlıysa kapasite 10'a indirilememelidir. Bu yüzden yeni kapasite `students.size()` değerinden büyükse atama yapılır, değilse hiçbir şey yapılmaz. Hoca, pratik olsun diye `addStudent`'taki denetimde de `students.size()` kullandı. Ayrıca isteğe bağlı olarak `students.ensureCapacity(newCapacity)` çağrısı eklendi: bağlı listeyi büyütmek zor olmadığı için bu tamamen isteğe bağlıdır, ama bu bir `ArrayList` olduğundan kodun genel çalışma süresi açısından biraz yararlı olabilir; hoca bunu "daha akıllıca" (wiser) diye niteledi.

`showClassList` önce dersin kodunu ve adını yazar, sonra for-each ile her öğrencinin numarasını ve adını aralarında bir boşlukla yazdırır. Hoca, `Student` sınıfında `toString` yeniden tanımlansa bu metodun daha da kolay yazılabileceğini belirtti.

### 7.3 Course sınıfının son hâli

Derste yazılan `Course` sınıfı (ekrandan, 01:20:00, 01:30:00 ve 01:35:00):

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

Karede son satırın sonu ekran dışında kaldı; `aStudent.getName());` olarak tamamlandı (ara adım eklendi).

`Student` sınıfının kodu ekranda gösterilmedi; UML diyagramına göre şöyle bir sınıftır (ajan tarafından yazıldı, derste kopyalanan dosyanın kendisi değildir):

```java
package hafta10;
public class Student {
    private String number, name;
    public Student(String number, String name) { this.number = number; this.name = name; }
    public String getNumber() { return number; }
    public String getName() { return name; }
}
```

### 7.4 Ders notundaki sürümle karşılaştırma

Hoca yazdığı kodu PDF ders notundaki sürümle karşılaştırdı (ekrandan, 01:35:00):

- Veri yapısının tanımı ve ilklendirilmesi aynıdır: yapı adı ve açılı ayraçlar arasında eleman türü, ardından ilklendirme.
- Ders notundaki `addStudent` önce kapasiteyi, sonra öğrencinin varlığını denetler; derste ters sırayla yazıldı, fark etmez.
- Ders notundaki `findStudent` metodu `String`'in `compareTo` metodunu kullanır ve sonucun 0'a eşit olup olmadığına bakar: `if( aStudent.getNumber().compareTo(number) == 0 )`. Hoca `equals` kullanmanın daha iyi bir yol olduğunu düşündü, ama ikisi de olur.
- Ders notundaki `increaseCapacity`:

  ```java
  public void increaseCapacity( int newCapacity ) {
    if( newCapacity <= capacity )
        return;
    capacity = newCapacity;
  }
  ```

  Bu sürüm ters mantıkla yazılmıştır: sorun varsa geri döner, yoksa atar. Asıl fark denetimin içeriğindedir. Derste yazılan sürüm kapasitenin kayıtlı öğrenci sayısının altına inmesini engeller; ders notundaki sürüm ise metodun adına uygun olarak kapasitenin hiç azaltılmamasını sağlar. Hoca ders notundaki mantığı daha anlamlı buldu, ama her ikisinin de olabileceğini söyledi.
- Ders notundaki `showClassList` biraz daha süslüdür: "Class List of" satırından sonra "Student# Name, Surname" başlığını ve bir çizgi satırını da yazar, sonra for-each ile öğrencileri listeler.
- Slayttaki not: bu kodu dizilerle yazılabilecek sürümlerle karşılaştırın ve kodun ne kadar temizleştiğine bakın. Bu örnekte `capacity` üyesi yalnızca iş mantığı için vardır.

### 7.5 showClassListV2

Hoca, listede sıra numarası da yazdırmak için sıradan for döngüsüyle ikinci bir sürüm (`showClassListV2`) yazdı. Döngü değişkeni `i`, öğrenci sayısına (`students.size()`) kadar ilerler; her öğrenciye `students.get(i)` ile ulaşılır, numarası ve adı yazdırılır ve satırın başına `i + 1` eklenir.

<!-- BELİRSİZ: showClassListV2'nin tam kodu karelerde görünmüyor; aşağıdaki kod anlatıma göre ajan tarafından yazıldı ve çalıştırıldı. -->

```java
public void showClassListV2() {
    System.out.println("Class list of "+code+" "+name);
    for( int i = 0; i < students.size(); i++ )
        System.out.println((i+1)+". "+students.get(i).getNumber()+" "+students.get(i).getName());
}
```

## 8. Elle yazılmış test ve çalıştırma

### 8.1 Test senaryosu

En temel sınama için hazır bir `ManualTestEvaluation` sınıfı açılıp yeni pakete kopyalandı (ekrandan, 01:40:00 ve 01:45:00). Derste kullanılan sınıfta örnek öğrenci olarak gerçek kişi adları vardı; burada genel adlarla ve genel numaralarla verilmiştir:

```java
public class ManualTestEvaluation {
    public static void main(String[] args) {
        Course oop = new Course("C101", "Obj. Or. Prog.", 3);
        Student ogrenci1 = new Student("1001","Ogrenci Bir");
        if( !oop.addStudent(ogrenci1) )
            System.out.println("Problem #1");
        boolean result;
        result = oop.addStudent(ogrenci1);
        if( result == true )
            System.out.println("Problem #2");
        Student ogrenci2 = new Student("1002","Ogrenci Iki");
        oop.addStudent(ogrenci2);
        Student ogrenci3 = new Student("1003","Ogrenci Uc");
        oop.addStudent(ogrenci3);
        Student ogrenci4 = new Student("1004","Ogrenci Dort");
        if( oop.addStudent(ogrenci4) )
            System.out.println("Problem #3");
        if( oop.findStudent("1003") != ogrenci3 )
            System.out.println("Problem #4");
        if( oop.findStudent(ogrenci3.getNumber()) == null )
            System.out.println("Problem #5");
        oop.increaseCapacity(4);
        if( !oop.addStudent(ogrenci4) )
            System.out.println("Problem #6");
        System.out.println("End of test\n");
        oop.showClassList();
        oop.showClassListV2();
    }
}
```

Senaryonun adımları:

1. Kapasitesi 3 olan bir ders açılır.
2. Birinci öğrenci derse eklenebilmelidir; `addStudent` `true` döndürmelidir. `false` dönerse "Problem #1" yazılır. Her şey yolundaysa ekrana yalnızca "End of test" çıkar.
3. Aynı öğrenci ikinci kez eklenememelidir. Tekrar eklemede `true` dönerse "Problem #2" yazılır.
4. İkinci öğrenci eklenir; bunun bir sorunu olmamalıdır ve en sonda sınıf listesinde görülecektir. Hoca, sınıf listesini gözle değerlendirmenin iyi bir sınama yöntemi olmadığını, bu yüzden JUnit'e değinildiğini ve otomatik sınamanın bir sonraki derse kalacağını söyledi.
5. Üçüncü öğrenci eklenir; kontenjan (3) dolmuştur.
6. Dördüncü öğrenci eklenememelidir; eklemeye çalışınca `true` dönerse "Problem #3" yazılır.
7. Öğrencilerden biri (üçüncü öğrenci) numarasıyla aranır. Dönen nesne o öğrenci nesnesinin kendisi değilse "Problem #4" yazılır.
8. Aynı öğrenci numarasıyla aranır; `null` dönerse "Problem #5" yazılır.
9. Kapasite 4'e çıkarılır; artık dördüncü öğrenci eklenebilmelidir. Eklenemezse "Problem #6" yazılır.
10. "End of test" ve sınıf listesi yazdırılır.

### 8.2 Nesne eşitliği ile null denetimi arasındaki fark

Hoca, 7. ve 8. adımlardaki iki testin aynı gibi görünse de aynı olmadığını vurguladı. 7. adımda nesne eşitliği (object equivalence) denetlenir: metodun döndürdüğü nesne ile elimizdeki nesne aynı nesne mi? O numarayla arandığında `null` değil, tam o nesnenin gelmesi gerekir. Normalde de o nesne gelecektir; ama olur da aynı numarayla başka bir öğrenci de oluşturulmuş olabilir: bir kullanıcı denetim yapmadan yanlışlıkla aynı numaralı ikinci bir öğrenci girmiş olabilir. 8. adımda ise yalnızca bu numarayla herhangi bir nesnenin dönüp dönmediğine bakılır: `null` olmayan herhangi bir nesnenin dönmesi testi geçmeye yeter. Bu yüzden 7. adımdaki gibi bir test yapmak daha anlamlıdır.

### 8.3 Çalıştırma sonucu

Derste program çalıştırıldığında hiçbir "Problem" satırı çıkmadı; ekrana "End of test" ve ardından sınıf listesi yazıldı (ekrandan, 01:45:00). `showClassList` çıktısında ders kodu ile ders adı arasında boşluk olmadığı görüldü (kodda `code+name` yazıldığı için). Yukarıdaki genel adlı sürüm ajan tarafından çalıştırıldı ve şu çıktıyı verdi (`showClassListV2` kısmı ajanın yazdığı sürüme aittir):

```text
End of test

Class list of C101Obj. Or. Prog.
1001 Ogrenci Bir
1002 Ogrenci Iki
1003 Ogrenci Uc
1004 Ogrenci Dort
Class list of C101 Obj. Or. Prog.
1. 1001 Ogrenci Bir
2. 1002 Ogrenci Iki
3. 1003 Ogrenci Uc
4. 1004 Ogrenci Dort
```

### 8.4 Dizilerle karşılaştırma: for-each güvenliği

Hoca burada önemli bir noktayı hatırlattı. Bire-çok ilişki daha önce dizilerle kodlandığında (galeri ve araba örneği) for-each döngüsü doğrudan kullanılamamış, sıradan for döngüsüyle araba sayısı değerine kadar dönülmüştü. Veri yapılarında ise for-each güvenle kullanılabilir.

Bunu göstermek için kapasite 6'ya çıkarılıp program yeniden çalıştırıldı. Hem for-each kullanan sürümde hem sıradan for kullanan sürümde herhangi bir `NullPointerException` alınmadı. Bu sıradan bir dizi olsaydı, `showClassList`'in ilk (for-each) sürümünde dizinin boş hücreleri yüzünden `NullPointerException` alınırdı; hoca ikinci sürümde de alınabileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Kapasitesi 6 olan bir dizide yalnız 4 eleman varsa son iki hücre `null`dır; for-each bu hücreleri de dolaşır ve `null` üzerinde `getNumber()` çağrısı `NullPointerException` fırlatır. `ArrayList`'te ise `size()` yalnızca gerçek eleman sayısını verdiği için böyle boş hücreler dolaşılmaz.

## Örnek Sorular

**Soru 1** (ekrandan, 01:50:00): Aşağıdakilerden hangisi UML'de "sıfır ya da daha fazla" (zero or more) çokluğu anlamına gelir?

- a) `0->*`
- b) `0<-*`
- c) `*..0`
- d) `0..*`
- e) `*`

**Çözüm (derste verildi):** Doğru cevap e şıkkıdır. Bir öğrenci, internette `0..*` gösterimini de gördüğünü sordu. Hoca, `*`'ın tek başına "sıfır ya da daha fazla" anlamına geldiğini, dolayısıyla `0..*` yazmanın gereksiz bir tekrar ("adım, ismim şudur" der gibi) olduğunu ve yanlış kullanım olduğunu söyledi. Alt sınır sıfır olacaksa yalnızca `*` yazılır; bir ya da daha fazla, iki ya da daha fazla gibi bir alt sınır varsa `1..*`, `2..*` gibi yazılır. Hoca ayrıca aynı sorunun şıkları değiştirilmiş birkaç sürümünün hazırlandığını (örneğin beş şıkkın dörde indirildiğini) belirtti.

**Soru:** `*` sıfırı da kapsıyor mu? **Cevap:** Evet, `*` sıfırı da kapsar.

**Soru 2** (derste sözlü, 00:41:29): `AbstractList` sınıfının `set(index, e)` metodu ne döndürür, eleman araya mı eklenir?

**Çözüm (derste verildi):** Dokümantasyona göre `set` araya ekleme yapmaz; belirtilen konumdaki elemanı verilen elemanla değiştirir ve üzerine yazılan eski elemanı döndürür.

## Dersin Toparlaması

Bu derste jenerik programlamanın neden gerektiği, jenerik olmayan `Object` tabanlı listelerin tür dönüşümü zorunluluğu ve Java'da `ArrayList<Person>` gibi jenerik bir veri yapısının nasıl tanımlanıp ilklendirildiği görüldü. Bağlı listelerin yapısı (baş ve kuyruk düğüm, next işaretçisi), diziye göre üstünlükleri (kolay büyütme, ekleme ve silme) ve tek sakıncası (doğrudan erişim olmaması) ile tek yönlü, çift yönlü ve dairesel türleri anlatıldı. `ArrayList` metotları ve `Iterable`–`Collection`–`AbstractList`–`List` kalıtım ağacı üzerinden hangi metodun nerede tanımlı olduğu incelendi; hocanın önerisi ek metotları ezberlemek yerine `Collection` ve `List` metotlarını bilmekti.

Uygulamada `Course`–`Student` bire-çok ilişkisi `ArrayList` ile kodlandı, kapasitenin yalnız iş mantığı için tutulduğu vurgulandı ve kod elle yazılmış bir test sınıfıyla sınandı. Dizilerle yazılan sürümün aksine for-each döngüsünün `NullPointerException` riski olmadan kullanılabildiği gösterildi. Aynı sınamanın JUnit ile otomatik yapılması ve kalan veri yapısı konuları (hash tabloları) sonraki derse kaldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
