# Ders 11 Çalışma Özeti

## Genel Konular

- Tür dönüşümü (typecasting) ve kalıtımdaki yönü (ekrandan, 00:20:00)
  - Kalıtımda alt sınıf örneği, üst sınıf (ya da arayüz) örneği beklenen her yerde kullanılabilir. Bu yön tür açısından güvenlidir ve otomatik yapılır.
  - Ters yön (üst sınıf ya da arayüz referansını alt sınıf referansına çevirmek) risklidir. Java'da bu dönüşüm elle yapılır ve "typecasting" diye adlandırılır.
  - Elle dönüşüm iki durumda yapılabilir: arayüz türündeki bir referans, nesnenin gerçek sınıfına çevrilirken; üst sınıf türündeki bir referans, nesne gerçekten o alt sınıftan ise alt sınıfa çevrilirken.
- `MarketShelf` örneğinin tasarımı (ekrandan, 00:20:00)
  - `MarketShelf` sınıfı, `- items : LinkedList<Item>` alanını ve `addItem(Item) : boolean`, `doesExist(Item) : boolean`, `printExpiredItems()` metotlarını içerir. `MarketShelf` ile `Item` arasında 1'e çok (`1 — *`) yönlü ilişki vardır.
  - `Item` bir arayüzdür ve son kullanma tarihiyle ilgili hiçbir metot içermez.
  - `Food` ve `Electronics`, `Item` arayüzünü gerçekler. Elektronik ürünlerin son kullanma tarihi yoktur. `Food` sınıfında `- expireDate : Date` alanı, `Food(expireDate : Date)` kurucusu, `getExpireDate() : Date` ve `isExpired() : boolean` metotları bulunur.
- `instanceof` işleci ve güvenli dönüşüm (ekrandan, 00:30:00)
  - `printExpiredItems` içinde listedeki her `Item` için önce `item instanceof Food` ile nesnenin gerçekten `Food` olup olmadığı denetlenir. Sonra `((Food)item).isExpired()` çağrılır.
  - `instanceof` bir metot değil, bir işleçtir (dilin anahtar sözcüğüdür). Solunda bir nesne, sağında bir sınıf adı alır; nesne o türdense `true` döndürür.
  - Dönüşüm sözdizimi, `int`'i `double`'a çevirmedeki gösterimle aynıdır: `(Food)item`. Metot çağrısından önce dönüşümün yapılması için ifade bir parantez daha içine alınır. Bu dış parantez yazılmazsa önce `item.isExpired()` değerlendirilir ve `Item` arayüzünde böyle bir metot olmadığı için derleme hatası çıkar.
  - Denetim yapılmadan dönüşüm yapılırsa, listedeki `Electronics` nesnesine gelindiğinde çalışma zamanında `java.lang.ClassCastException` (Electronics, Food'a dönüştürülemez) fırlatılır. Hoca `if` satırını silip bunu gösterdi.
- `Date` ve `Calendar` sınıfları (ekrandan, 00:35:00 ve 00:40:00)
  - `Calendar` de veri yapıları gibi `java.util` paketindedir. `Calendar.getInstance()` statik metodu bir takvim nesnesi verir. Kurucu dışında, sınıfın kendi türünden nesne üreten bu tür metotlara fabrika metodu (factory method) denir.
  - `getInstance()` ile alınan takvim, satırın çalıştığı anın tarih ve saatini gösterir. `cal.add(Calendar.DAY_OF_MONTH, 1)` bir gün ekler. `cal.getTime()` takvimden bir `Date` nesnesi verir.
  - `cal.set(Calendar.YEAR, 2010)`, `cal.set(Calendar.MONTH, 0)`, `cal.set(Calendar.DATE, 13)` ile 13 Ocak 2010'a gidilir. Ay sabiti sıfırdan başlar (0 = Ocak), ayın günü ise birden başlar. Saat değişmez, yalnız yıl, ay ve gün değişir.
  - Karşılaştırma `Calendar` ile değil `Date` nesneleriyle yapılır. `new Date()` (varsayılan kurucu) o anın tarih ve saatini verir. `expireDate.before(today)`, son kullanma tarihi bugünden önceyse `true` döner. Hoca bunu zaman çizgisi üzerinde gösterdi.
- Tür dönüşümünün eleştirisi ve tasarım düzeltmesi (ekrandan, 00:50:00)
  - Tür dönüşümü "gerekli bir kötülüktür" (necessary evil), az kullanılmalıdır. Jenerik sınıflar gelmeden önce veri yapılarından okunan her eleman `Object` olduğu için sık sık dönüşüm gerekiyordu. Bugün dönüşüm esas olarak serileştirmeden geri okumada (deserialization) gerekir.
  - Dönüşüm olmadan tasarım her zaman mümkündür: `getExpireDate() : Date` ve `isExpired() : boolean` metotları `Item` arayüzüne taşınır. `Electronics` sınıfında `isExpired()` hep `false` döndürür, `getExpireDate()` ise uzak bir tarih (örnekte bir yıl sonrası) döndürür.
  - Kalıtım alt sınıftan üst sınıfa tek yönlü bir ilişkidir; üst sınıfın alt sınıflarla ilişki kurması önerilmez.
- Dosya işlemleriyle ilgili istisnalar (ekrandan, 01:05:00)
  - `java.io.IOException` genel giriş/çıkış istisnasıdır. `EOFException` (dosya ya da akış beklenmedik biçimde bitti) ve `FileNotFoundException` (verilen yolda dosya yok), `IOException`'ın alt sınıflarıdır.
  - Çok biçimlilik sayesinde yalnız `IOException` yakalamak yeterlidir. Dosya bulunamadığında kullanıcıya anlamlı bir şey yaptırmak isteniyorsa `FileNotFoundException` ayrı bir `catch` bloğunda yakalanabilir.
  - `java.lang.SecurityException`, `RuntimeException`'dan türediği için denetlenmeyen (unchecked) bir istisnadır. Dosya vardır ama kullanıcının erişim hakkı yoksa fırlatılır.
- Java'da dosya işlemlerinin iki grubu (ekrandan, 01:05:00)
  - Dosya yönetimi (oluşturma, yeniden adlandırma, silme; klasörler için de) `java.io.File` sınıfıyla yapılır. Asıl okuma/yazma ise akışlarla (stream) yapılır. C dilinden farklı olarak bu iki sorumluluk ayrılmıştır.
  - Giriş/çıkış yalnız dosyalarla değil, TCP soketleri, web sayfaları ve konsol gibi kaynaklarla da aynı biçimde kodlanır. Bu, nesneye yönelik yaklaşımla uyumludur, ama yan etki olarak karmaşıklık artmıştır.
- `File` sınıfı: yollar ve kurucular (ekrandan, 01:15:00 ve 01:20:00)
  - Bir `File` nesnesi hem bir dosyayı hem bir klasörü gösterebilir; ad bu yüzden biraz yanıltıcıdır.
  - Kurucuya verilen ad, yol ve dosya adını birlikte içerir. Tam yol (full path, sürücüden başlayan) ya da çalışma dizinine göre göreli yol (relative path) kullanılabilir. Tam yol taşınabilirliği düşürür (Linux'ta C sürücüsü yoktur).
  - Yol ayırıcı Windows'ta `\` (Java dizgesinde `\\` yazılır, çünkü `\` kaçış karakteridir), Unix/Linux'ta `/`'dır. Taşınabilir kod için `File.separator` (String) ya da `File.separatorChar` (char) statik alanları kullanılır.
  - Diğer kurucular: `File(String path, String name)` ve `File(File path, String name)`. İkincisinde ilk parametre içeren klasörü gösteren bir `File` nesnesi, ikincisi ona göre dosya ya da klasör adıdır.
- `File` sınıfının metotları (ekrandan, 01:25:00)
  - `exists()`, `isFile()` (dosya ise `true`, klasör ise `false`), `getParentFile()`, `getCanonicalPath()` (`IOException` fırlatabilir), `canRead()`, `canWrite()`, `createNewFile()` (yalnız dosyalar), `mkdir()`, `mkdirs()` (gerekli üst klasörlerle birlikte), `renameTo(File)`, `delete()`. `boolean` dönüşler işlemin başarılı olup olmadığını gösterir.
  - Bellekte bir `File` nesnesi oluşturmak dosyayı diskte yaratmaz. `exists()` önce `false` döner; `createNewFile()` sıfır baytlık dosyayı yaratınca `true` döner.
- Akışlarla giriş/çıkışa genel bakış (01:31:54)
  - Kaynak dosya, bellek, komut satırı ya da ağ bağlantısı olabilir; hepsi akış olarak temsil edilir.
  - İkili (binary) giriş/çıkış hızlı ve verimli ama insan tarafından okunamaz; metin dosyası okunabilir ama yavaştır. Disk dosyalarına rastgele erişilebilir, ağ paketlerine yalnız sıralı erişilir.
  - Akışlar birbirine zincirlenerek (chaining) yeni özellikler kazanır.
- Serileştirme (serialization) (ekrandan, 01:35:00 ve 01:40:00)
  - Serileştirme çıkış işlemidir: nesneler bütün olarak bayt akışına çevrilip diskteki bir dosyaya yazılır. Sınıfın `java.io.Serializable` arayüzünü gerçeklemesi gerekir. Bu arayüzün metodu yoktur; derleyiciye ve sanal makineye "bu sınıfın örnekleri serileştirilebilir" diyen bir işaret (marker) arayüzüdür.
  - `ObjectOutputStream` bir `FileOutputStream`'e zincirlenir. `FileOutputStream` temel dosya akışını, `ObjectOutputStream` nesne yazma yeteneğini sağlar.
  - Birbiriyle ilişkili (UML sınıf diyagramında bağlantılı) nesneler aynı akışa yazılmalıdır; yoksa geri okunduklarında ilişkileri kopar.
  - Serileştirilmesi istenmeyen alanlar `transient` ile işaretlenir. Kaynak kodu elde olmayan ve `Serializable` yapılamayan bir sınıf türündeki alanlar da `transient` yapılmalıdır.
- `serialVersionUID` (ekrandan, 01:45:00)
  - `private static final long serialVersionUID = 1L;` biçiminde yazılır (sondaki `L` long türünü gösterir). Değer elle verilebilir ya da IDE'ye ürettirilebilir. Yazılmazsa uyarı çıkar; uyarı `@SuppressWarnings("serial")` ile gizlenebilir.
  - Amacı sürümlemedir: sınıfın kaynak kodu zamanla değişir (örneğin kişiye sosyal medya bağlantısı eklenir). Uygulama dosyayı açmadan önce sürüm numarasını denetleyip eski sürüm dosyaları için uyarı verebilir ya da dönüştürme aracına yönlendirebilir.
- `Contact` örneği: dizi ile serileştirme ve geri okuma (ekrandan, 01:40:00, 01:50:00, 02:15:00)
  - `CreateContacts` kullanıcıdan kişi sayısını ve her kişinin adını, telefonunu, e-postasını alır. Önce kişi sayısı, sonra her `Contact` nesnesi `writeObject` ile `contacts.dat` dosyasına yazılır.
  - Java akışlarında güvenilir bir dosya sonu denetimi olmadığı için, önce nesne sayısını yazmak en güvenli yoldur. Akışın `available()` metodu teoride kalan bayt sayısını verir, ama hocaya göre hatalı çalışır.
  - İlkel `int` yazılırken otomatik olarak `Integer` sarmalayıcısına çevrilir (autoboxing). Dosya Not Defteri ile açıldığında `java.lang.Integer` ve `String` alan değerleri seçilebilir; serileştirme ikili bir işlemdir.
  - Geri okuma (deserialization) için `ObjectInputStream` bir `FileInputStream`'e zincirlenir. `readObject()` hep `Object` döndürdüğü için `(Integer)` ve `(Contact)` dönüşümleri gerekir. `IOException` yanında denetlenen (checked) `ClassNotFoundException` da yakalanmalıdır.
- Veri yapısını ya da diziyi tek nesne olarak serileştirme (ekrandan, 02:20:00)
  - Java derin serileştirme (deep serialization) yapar: A sınıfının B türünde bir alanı varsa B de serileştirilebilir olmalı ya da alan `transient` olmalıdır.
  - İkinci sürümde kişiler jenerik bir `LinkedList<Contact>` içinde tutulur ve tek bir `writeObject(contacts)` ile bütün liste yazılır. Okurken `(LinkedList<Contact>)` dönüşümü yapılır. Üçüncü sürümde dizi de tek nesne olarak yazılıp okunur.
  - Hocaya göre elemanlar zaten bir veri yapısındaysa, bütün veri yapısını serileştirmek eleman sayısını ve elemanları tek tek yazmaktan daha kolay ve verimlidir.
- Metin dosyaları (ekrandan, 02:25:00)
  - Ayrıntılar için Core Java (8. baskı, Cilt II) ya da başka bir kitap önerildi. Giriş için `BufferedReader`, `FileReader`'a zincirlenir; çıkış için `FileWriter` doğrudan kullanılabilir. Sıkıştırılmış çıktı gibi başka akış türleri de vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Elle tür dönüşümünden önce mutlaka `instanceof` ile denetim yapılmalıdır
  - Denetim yapılmazsa yanlış türde bir nesneye gelindiğinde `ClassCastException` fırlatılır. Hoca bunu canlı olarak gösterdi.
- Tür dönüşümü "gerekli bir kötülüktür"
  - Az kullanılmalıdır. Biraz daha düşünülürse tasarım dönüşüm gerektirmeyecek biçimde kurulabilir, örneğin ortak metotlar arayüze taşınabilir.
- Dönüşüm ifadesindeki ek parantez
  - `((Food)item).isExpired()` yazılmalıdır. Dış parantez olmadan metot çağrısı önce değerlendirilir ve derleme hatası çıkar.
- `File` kurucuları ile `exists()` ve `isFile()` ezberlenmelidir
  - Bunlar Java'nın dosya yaklaşımının iki temel inceliğini gösterir: bellekte oluşturulan bir `File` nesnesinin diskte karşılığı olmayabilir; `File` sınıfı hem dosyayı hem klasörü temsil eder. Diğer `File` metotlarının ezberlenmesi gerekmez, sınavlarda daha çok akış işlemleri önemlidir.
- İlişkili nesneler aynı akışa yazılmalıdır
  - Farklı veri yapılarındaki birbirine bağlı nesneler ayrı dosyalara yazılırsa geri okunduklarında aralarındaki ilişki kopar.
- Elemanlar bir veri yapısındaysa bütün veri yapısı serileştirilmelidir
  - Bu, önce sayıyı sonra elemanları tek tek yazmaktan daha kolay ve verimlidir.

## Kısa Tekrar Notları

- Alt sınıf → üst sınıf: otomatik ve güvenli. Üst sınıf/arayüz → alt sınıf: elle, `(Tür)ref` ile.
- Önce `ref instanceof Tür`, sonra `((Tür)ref).metot()`.
- Denetimsiz yanlış dönüşüm: `java.lang.ClassCastException`.
- `Calendar.getInstance()` fabrika metodudur; `add`, `set`, `getTime()`. `MONTH` sıfırdan başlar (0 = Ocak).
- `new Date()` şimdiki anı verir; `d1.before(d2)` karşılaştırır.
- `IOException` genel; `EOFException`, `FileNotFoundException` onun alt sınıfı; `SecurityException` denetlenmeyen.
- `File`: dosya yönetimi; akışlar: okuma/yazma.
- `File` dosya ya da klasör olabilir; `File` nesnesi oluşturmak diskte dosya yaratmaz (`createNewFile`, `mkdir`, `mkdirs`).
- Yol ayırıcı: `File.separator`, `File.separatorChar`; Java dizgesinde `\\`.
- Serileştirme: `Serializable` (işaret arayüzü) + `ObjectOutputStream(new FileOutputStream(ad))` + `writeObject`.
- Geri okuma: `ObjectInputStream(new FileInputStream(ad))` + `readObject` + tür dönüşümü; `IOException` ve `ClassNotFoundException` yakalanır.
- `serialVersionUID`: sürüm denetimi; `@SuppressWarnings("serial")`.
- `transient`: serileştirilmeyecek alan.
- Derin serileştirme: alan türleri de `Serializable` olmalı.
- Metin dosyası: `BufferedReader` + `FileReader`, `FileWriter`.

## Detaylı Açıklamalar

- **Tür dönüşümü neden gerekir?** `MarketShelf` sınıfı elemanlarını `LinkedList<Item>` içinde tutar. `Item` arayüzünde son kullanma tarihiyle ilgili metot olmadığı için, listedeki bir elemanın süresinin geçip geçmediğini sormak isteyen kod önce elemanın `Food` olduğunu anlamalı, sonra referansı `Food` türüne çevirmelidir. Ekrandaki kod (ekrandan, 00:30:00):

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
  ```

- **Tarih işlemleri.** `main` metodunda yarının tarihi `cal.add(Calendar.DAY_OF_MONTH, 1)` ile, geçmiş bir tarih de `set` çağrılarıyla elde edilir (ekrandan, 00:35:00). Programın çıktısında 13 Ocak 2010 tarihli yiyecek "Expired item(s)" altında, yarın tarihli yiyecek ve elektronik ürün ise yalnız "All item(s)" altında listelenir; geçmiş tarihin saat kısmı programın çalıştığı saatle aynıdır (ekrandan, 00:40:00). `Food.isExpired()` içinde `new Date()` ile bugün alınır ve `expireDate.before(today)` sonucu döndürülür. Hoca önce `if-else` ile yazılmış hâli, sonra doğrudan `before` sonucunu döndüren kısa hâli gösterdi.
- **Dönüşümsüz tasarım.** Slayttaki düzeltilmiş diyagramda (ekrandan, 00:50:00) `Item` arayüzü `+ getExpireDate() : Date` ve `+ isExpired() : boolean` metotlarını içerir ("soyut sınıf da olabilir" notuyla). `Food` değişmez. `Electronics` ise bu iki metodu gerçeklemek zorundadır: `isExpired()` hep `false` döner, `getExpireDate()` ise `Calendar` ile bugünden bir yıl sonrasını döndürür. Böylece `MarketShelf` hiçbir `instanceof` ya da dönüşüm kullanmadan her elemana `isExpired()` sorabilir.
- **Dosya yolu örneği.** Hoca Not Defteri'nde bir PDF dosyasının tam yolunu yazdı. Uygulamanın çalışma dizini bir ders klasörü olduğunda aynı dosya `Ders malzemesi\GUI-Swing-notes.pdf` göreli yoluyla da gösterilebilir (ekrandan, 01:15:00). `File(File path, String name)` kurucusunda önce üst klasör için bir `File` nesnesi oluşturulur, sonra dosya adı ona göre verilir. Java dizgesinde Windows yol ayırıcısı `\\` diye yazılır.
- **Serileştirme ve geri okuma.** `Contact` sınıfı (ekrandan, 01:40:00) yalnız `implements java.io.Serializable` ve `serialVersionUID` alanıyla serileştirilebilir hâle gelir. Yazma tarafında `ObjectOutputStream yazici = new ObjectOutputStream(new FileOutputStream(fileName));` kurulur, önce `contactCount`, sonra her kişi yazılır ve akış kapatılır (ekrandan, 01:50:00). Okuma tarafında `Integer contactCount = (Integer) reader.readObject();` ile sayı, döngüde `(Contact) reader.readObject()` ile kişiler okunur (ekrandan, 02:15:00). Türkçe karakterler sorunsuz yazılıp okunur. Bütün listeyi tek nesne olarak yazmak (`writeObject(contacts)`) ve `(LinkedList<Contact>)` ile geri okumak daha basittir (ekrandan, 02:20:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
