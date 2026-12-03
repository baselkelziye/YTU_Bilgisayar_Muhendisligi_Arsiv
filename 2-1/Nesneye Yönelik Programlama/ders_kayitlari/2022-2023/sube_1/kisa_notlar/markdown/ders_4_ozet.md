# Ders 4 Çalışma Özeti

## Genel Konular

- Önceki dersin tekrarı: önemli sınıflar ve konsoldan girdi/çıktı
  - Her ilkel (primitive) veri tipinin Java kütüphanesinde bir sarmalayıcı (wrapper) sınıfı vardır. Bunlara ek olarak `String`, `Math` ve `Random` gibi sınıflar da önemlidir; bu sınıfların metotlarının denenerek öğrenilmesi istendi.
  - `System.out.println` ve `System.out.print` konsola yazar. Kullanıcıdan bilgi almak için `java.util.Scanner` kullanılır.
  - Slayttaki örnek (ekrandan, 00:10:00): `Scanner in = new Scanner(System.in);` ile nesne oluşturulur; `System.in`, `java.io.InputStream` tipinde `public static` bir üyedir. Tek tek eleman okuyan metotlar: `String nextLine()`, `int nextInt()`, `float nextFloat()` vb. İş bitince `in.close()` ile kanal kapatılır.
  - `System.in`, klavye ile program (bellek) arasında bir kanal gibi düşünülebilir.
  - `nextInt()` ile sayı okuduktan hemen sonra `nextLine()` ile metin okunacaksa araya sonucu kullanılmayan bir `nextLine()` çağrısı eklenir; aksi hâlde ilk `nextLine()` kullanıcının metnini almaz.
- Metot parametreleri: call by value ve call by value of references
  - Java'da sekiz ilkel veri tipi vardır (int, double, float, char, byte vb.). İlkel tipte bir parametreyle metot çağrıldığında değer kopyalanır (call by value). Metot içindeki değişiklik yalnız yerel kopyayı etkiler.
  - İlkel olmayan (karmaşık, nesne) tiplerde metoda referansın değeri kopyalanarak geçirilir (call by value of references). Metot içindeki parametre de aynı nesneyi gösterir.
  - `Integer wrap = 5;` yazıldığında derleyici bir `Integer` nesnesi oluşturur ve referansını değişkene atar (autoboxing).
  - `MethodParametersTest1` örneği (ekrandan, 00:25:00 ve 00:30:00): `ilkelDuzenle(int x){ x++; }`, `sarmalayiciDuzenle(Integer x){ x = x+1; }`, `ilkelDegistir(int x, int y)`, `sarmalayiciDegistir(Integer x, Integer y)`, `sarmalayiciDegistirAlt` (nesneler `new Integer(...)` ile açıkça oluşturulur) ve `swapForReal()` metotları. Çıktıda ilk dört durumda değerler değişmez: `Before : 3 / After: 3`, `Before : 5 / After: 5`, `Before : 1, 2 / After: 1, 2` (üç kez).
  - `swapForReal()` ise sınıfın üye alanları olan `wrapI` ve `wrapJ` referanslarını yer değiştirir. Hocanın anlatımına göre 3 ve 5 değerleri yer değiştirmiş olarak yazılır.
  - `Integer` nesnesinin değeri değişmez: `x = x + 1` yeni bir nesne oluşturur ve yerel `x` artık bu yeni nesneyi gösterir; çağıran taraftaki referans hâlâ eski nesneyi (5) gösterir.
  - `MethodParametersTest2` örneği (ekrandan, 00:35:00): aynı metot içinde yer değiştirme. `int` değişkenler `temp` ile takas edilince `Before : 1, 2 / After: 2, 1`; `Integer sarma1 = 3, sarma2 = 5` referansları `gecici` ile takas edilince `Before : 3, 5 / After: 5, 3` yazılır. İlkellerde değerler, sarmalayıcılarda referans değerleri değişir.
- Diziler ve referanslar
  - Bir dizi de nesne gibidir: JVM bellekte bir alan ayırır ve dizi değişkeni bu alanı gösteren referansı tutar. `int[] dizi = {1, 2, 3, 4, 5};` kısa yazımı diziyi oluşturur ve değerleri yerleştirir.
  - `MethodParametersTest3` örneği (ekrandan, 00:45:00): `LowHighSwap.doIt(dizi)` statik metodu dizinin ilk ve son elemanını takas eder. Metoda referansın değeri geçtiği için `z` ile `dizi` aynı diziyi gösterir; çıktı `5 2 3 4 1` olur.
  - Bir `.java` dosyasında birden çok sınıf olabilir, ama yalnız bir tane `public` sınıf olabilir ve dosya adı bu sınıfın adıyla aynı olmalıdır.
  - Statik metot, sınıfın nesnesi oluşturulmadan `SinifAdi.metot(...)` biçiminde çağrılır. Kod içindeki yoruma göre `static` kullanılmasının "call-by-value-of-references" konusuyla ilgisi yoktur.
- Kontrol akışı (ekrandan, 01:10:00)
  - Karar yapısı: `if (koşul) {...} else if (koşul) {...} ... else {...}`. Karşılaştırma işleçleri: `< > <= >= == !=`. Mantıksal işlemlerde çift işleç kullanılır: `&&`, `||`.
  - Döngüler: `for (başlangıç; koşul; artırım) {...}`, `while (koşul) {...}`, `do {...} while (koşul);` ve `switch / case`.
  - `while` koşulu gövdeden önce denetler; `do-while` gövdeyi önce bir kez çalıştırır, sonra koşulu denetler.
  - `switch`'te koşulun alabileceği önceden belirlenmiş değerler `case` anahtar sözcüğüyle tanımlanır; eşleşen `case`'in gövdesi çalışır.
- Nesneler arası ilişkiler
  - Nesneye yönelik programda nesneler birbirine mesaj gönderir; mesaj göndermek bir nesnenin diğerinin metodunu çağırmasıdır. Bu çağrılar için nesneler arasında ilişki kurulur.
  - İlişki türleri: association (ilişkilendirme), dependency (bağımlılık), aggregation, composition ve inheritance (kalıtım). Bu derste ilk ikisi işlendi.
  - Association (ekrandan, 01:15:00): özü sahipliktir (ownership). Mesaj gönderen nesne, alıcıyı üye alanı (member field) olarak tutar. Örnek: `Customer` 1 —gives→ * `Order`. UML'de düz çizgili okla gösterilir; okun yönü kimin kime mesaj gönderebileceğini belirtir. İlişki iki yönlü de olabilir.
  - Çokluklar: `*` sıfır ya da daha çok, `1..*` bir ya da daha çok, `1` yalnız bir, `1..11` birden on bire kadar.
  - Gizli bilgi (ekrandan, 01:20:00): ilişki çizgi ve oklarla gösteriliyorsa sınıf içindeki ayrıntılar yazılmayabilir. "Customer 1 —gives→ * Order" ile "Customer (- orders[] : Order) 1 → * Order" aynı şeyi anlatır.
  - Dependency (ekrandan, 01:20:00): özü bir metodun parametresi olmak ya da geçici kullanımdır, sahiplik yoktur. İkinci sınıf yalnız birinci sınıfın bir metodunda (parametre, gövde, yapıcı ya da `main`) geçer. UML'de kesikli okla gösterilir: `A` sınıfının `+ aMethod(b : B)` metodu varsa `A - - -> B`; A'nın nesneleri `aMethod` gövdesinde B'nin nesnelerine mesaj gönderebilir.
- Tek yönlü association'ın kodlanması: Person-Car örneği
  - UML sınıf diyagramı (ekrandan, 01:25:00), `nyp02` paketi:

    | Sınıf | Üye alanlar | Metotlar |
    |---|---|---|
    | Person | `- name : String`, `- car : Car` | `+ Person(name : String)`, `+ getName() : String`, `+ getCar() : Car`, `+ setCar(Car)`, `+ introduceSelf() : String` |
    | Car | `- plate : String` | `+ Car(String)`, `+ getPlate() : String` |
    | MainProgram01 | (yok) | `+ main(String[])` |

  - İlişkiler: Person 1 —owns→ 0..1 Car (association, düz ok); MainProgram01 - - -> Person ve MainProgram01 - - -> Car (dependency, kesikli ok).
  - `Person` sınıfının kodu (ekrandan, 01:30:00): `car` alanı yalnız tanımlanır, nesnesi oluşturulmaz. `introduceSelf()` metodu `"Hello, my name is " + getName()` metnini kurar; `if (car != null)` ise `"and I have a car with license plate " + car.getPlate() + "."` ekler ve metni döndürür. `null` denetimi slaytta "Attention!" ile vurgulanmıştır.
  - `main` metodunda birinci kişiye `setCar` ile araba verilir, ikinci kişiye verilmez. İkinci kişinin `introduceSelf()` çağrısında `car` alanı `null` olduğundan `if` gövdesi çalışmaz.
  - `introduceSelf()` için sıralama (sequence) diyagramı: metot aynı nesnenin `getName()` metodunu, sonra `if` içinde `Car` nesnesinin `getPlate()` metodunu çağırır; dönen değerle metni kurar ve bir `String` döndürür.

## Hocanın Özellikle Vurguladığı Kısımlar

- `String`, `Math`, `Random` ve sarmalayıcı sınıfların metotları
  - Her biri için ayrı slayt gösterildi; metotların denenerek öğrenilmesi istendi.
- `nextInt()` sonrasında `nextLine()` sorunu
  - Önce sayı, sonra metin okunacaksa araya fazladan bir `nextLine()` konmalıdır.
- Call by value ve call by value of references farkı
  - İlkel tiplerde değer, ilkel olmayan tiplerde ve dizilerde referansın değeri kopyalanır. Metot içinde referansı başka nesneye yönlendirmek çağıranı etkilemez; ama aynı nesnenin (örneğin dizinin) içeriği değiştirilirse değişiklik çağıranda da görülür.
- Association'ı tanımak için sorulacak soru
  - "İkinci nesne birinci nesneye ait midir?" Mantıklıysa (müşteri siparişin sahibidir) association vardır. Association'da ikinci sınıf üye alanlarda, dependency'de yalnız metotlarda geçer.
- `null` denetimi
  - Tanımlanıp nesne atanmamış bir referans üzerinden metot çağırmadan önce `car != null` denetlenmelidir.
- Kodları IDE'de çalıştırmak
  - Derste gösterilen kodların Eclipse (ya da NetBeans, IntelliJ) ile çalıştırılıp denenmesi istendi; `if` ve döngü örnekleri de kod deposundaki sınıflarla denenmeli.

## Kısa Tekrar Notları

- `Scanner in = new Scanner(System.in);` ile okuma, `in.close()` ile kapatma.
- `nextInt()` ardından metin okunacaksa önce boş bir `nextLine()` çağrısı.
- İlkel parametre: call by value. Nesne ve dizi parametresi: call by value of references.
- `Integer` değişmezdir; `x = x + 1` yeni nesne oluşturur.
- Metot içinde parametre referanslarını takas etmek çağıranı etkilemez; üye alan referanslarını takas etmek (`swapForReal`) etkiler.
- Dizi elemanını metot içinde değiştirmek çağıranı etkiler: `{1,2,3,4,5}` → `5 2 3 4 1`.
- Bir `.java` dosyasında yalnız bir `public` sınıf olur, dosya adı onun adıdır.
- `while` önce denetler, `do-while` en az bir kez çalışır.
- Association: sahiplik, üye alan, düz ok. Dependency: metotta geçici kullanım, kesikli ok.
- Çokluk: `*` = 0 ya da çok, `1..*` = 1 ya da çok, `0..1` = hiç ya da bir.

## Detaylı Açıklamalar

- Konsoldan okuma
  - Slayttaki `ConsoleIOv1` sınıfı (ekrandan, 00:10:00) kullanıcının adını ve yaşını okuyup bir sonraki yaştaki hâlini yazar:

    ```java
    package nyp01c;
    import java.util.Scanner;
    public class ConsoleIOv1 {
       public static void main(String[] args) {
          Scanner in = new Scanner(System.in);
          System.out.print("What is your name? ");
          String name = in.nextLine();
          System.out.print("How old are you? ");
          int age = in.nextInt();
          System.out.println("Hello, " + name +
             ". Next year, you'll be " + (age + 1) + ".");
          in.close();
       }
    }
    ```

  - Burada önce metin, sonra sayı okunduğu için ek bir `nextLine()` gerekmez. Sıra tersine dönerse (önce `nextInt()`, sonra `nextLine()`) araya boş bir `nextLine()` eklenir.

  > **Ders sonrası not:** Hoca bu durumu Scanner sınıfının bir hatası (bug) olarak anlattı; büyük olasılıkla daha doğru açıklama şudur: `nextInt()` yalnız sayıyı okur, satır sonu karakterini tamponda bırakır; ardından gelen ilk `nextLine()` bu boş satır sonunu okur. Hoca ayrıca bu sınıfların genelde `java.util` paketinde olduğunu söyledi; `Scanner` ve `Random` `java.util`'dedir, ama `String`, `Math` ve sarmalayıcı sınıflar `java.lang` paketindedir.

- `MethodParametersTest1` ayrıntısı (ekrandan, 00:25:00)
  - Sınıfın üye alanları `private Integer wrapI, wrapJ;` biçimindedir.
  - `ilkelDuzenle(count)` çağrısında `count = 3` değeri `x`'e kopyalanır; `x++` yalnız yerel `x`'i 4 yapar, `count` 3 kalır.
  - `sarmalayiciDuzenle(wrap)` çağrısında `x` de 5 değerli nesneyi gösterir. `x = x + 1` 6 değerli yeni bir `Integer` nesnesi oluşturup `x`'i ona yönlendirir; `wrap` hâlâ 5'i gösterir.
  - `ilkelDegistir` ve `sarmalayiciDegistir` metotları `temp` ile `x` ve `y`'yi takas eder, ama bu takas yalnız metodun yerel değişkenlerinde olur; çıktı `1, 2` olarak kalır.
  - `sarmalayiciDegistirAlt` aynı işi `temp = new Integer(x); x = new Integer(y); y = new Integer(temp);` ile, nesneleri açıkça oluşturarak yapar; sonuç yine değişmez.
  - `swapForReal()` (`Integer temp = wrapI; wrapI = wrapJ; wrapJ = temp;`) üye alanların referanslarını takas eder; artık `wrapI` 5'i, `wrapJ` 3'ü gösterir.

  > **Ders sonrası not:** Hoca `sarmalayiciDegistir` içinde derleyicinin üç yeni nesne oluşturduğunu söyledi; büyük olasılıkla doğrusu, bu metotta yeni `Integer` nesnesi oluşturulmaz, yalnız referanslar (`temp`, `x`, `y`) birbirine atanır. Yeni nesneler yalnız `sarmalayiciDegistirAlt` içindeki `new Integer(...)` çağrılarıyla oluşur.

- Referansı bellek adresi gibi düşünmek (ekrandan, 00:40:00)
  - Hoca kodun içine yorum olarak şu modeli yazdı: `sarma1 = "0x001233"`, `"0x001233" ===> (value(3), method1, method2)`. Yani `sarma1` bellekte bir nesneyi gösteren referanstır; nesnenin içinde değer (3) ve metotlar vardır; `sarma1.method1()` bu nesnenin metodunu çağırır.
  - `Integer gecici = sarma1;` yazınca `gecici` de aynı nesneyi gösterir. İlkel tiplerde ise değişkenin kendi değeri değişir.
- Dizinin metoda geçirilmesi (ekrandan, 00:45:00 ve 01:05:00)
  - `int[] dizi = {1, 2, 3, 4, 5};` için hocanın yorumu: `dizi = "0XA0203034" ==> (5,2,3,4,1) (memory allocation for int array)`; `doIt` içinde de `z = "0XA0203034"` olur.
  - `doIt` metodu: `int temp = z[z.length - 1]; z[z.length - 1] = z[0]; z[0] = temp;`. Dizinin uzunluğu 5, son indis 4'tür; `temp = 5`, `z[4] = 1`, `z[0] = 5`. `main` içindeki `for` döngüsü `5 2 3 4 1` yazar.

  > **Ders sonrası not:** Hoca `doIt` içinde aynı boyutta başka bir dizi oluşturulduğunu ve dizi başlatıcısında autoboxing yapıldığını söyledi; ekrandaki kodda yeni dizi oluşturulmaz, `z` yalnız aynı diziyi gösterir. `{1, 2, 3, 4, 5}` kısa yazımı da autoboxing değil, büyük olasılıkla dizi başlatıcısıdır (int değerler kutulanmaz).

- `if-else` ve döngüler
  - Slaytta `else (condition)` yazılı olsa da hoca `else` için koşul yazılmadığını belirtti; ilk koşul sağlanmazsa `else` gövdesi çalışır.
  - `for` döngüsünde başlangıç kısmında genelde döngü değişkeni atanır, artırım kısmında bu değişken artırılır ya da azaltılır; koşul sağlandığı sürece gövde tekrar edilir.
- Person-Car örneğinin akışı
  - `Car` sınıfında `plate` alanı, `Car(String)` yapıcısı ve `getPlate()` metodu vardır. `Person` sınıfında `name` ve `car` alanları, yapıcı, getter/setter ve `introduceSelf()` vardır.
  - `main`: bir `Person` nesnesi oluşturulur, bir `Car` nesnesi oluşturulur, `setCar` ile arabanın referansı kişinin `car` alanına atanır, `introduceSelf()` çağrılır (araba bilgisi de yazılır). Sonra ikinci bir `Person` oluşturulup `introduceSelf()` çağrılır; `setCar` çağrılmadığı için yalnız ad yazılır.
  - Soru-cevap: `main` yalnız `Person`'ı kullanıp `Car`'dan hiç söz etmiyorsa `main`'den `Car`'a dependency çizilmez. `Person` ile `Car` arasında `Car` üye alanda geçtiği için association vardır; `Car` aynı zamanda `Person`'ın bir metot gövdesinde geçse de ayrıca dependency gösterilmez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
