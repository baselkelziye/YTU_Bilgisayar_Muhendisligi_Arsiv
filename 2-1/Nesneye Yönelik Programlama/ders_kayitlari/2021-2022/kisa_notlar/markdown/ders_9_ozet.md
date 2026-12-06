# Ders 9 Çalışma Özeti

## Genel Konular

- Dosya işlemlerinin kısa tekrarı
  - Dosya işlemleri `try` bloğunda yapılır ve `catch` içinde ilgili istisnalar yakalanır. Temel istisna `IOException`'dır; `EOFException` ve `FileNotFoundException` ondan türediği için yalnız `IOException` yakalamak yeterlidir, ama sorunu daha belirgin bildirmek için bunlar ayrıca yakalanabilir.
  - Erişim hakkı olmayan bir dosyaya erişilince oluşan istisna unchecked bir istisnadır, yakalanması zorunlu değildir. <!-- BELİRSİZ: istisnanın adı altyazıda geçmiyor, slayt karesi yok; büyük olasılıkla SecurityException -->
  - Dosya işlemleri iki gruptur: dosya yönetimi (file management) ve gerçek giriş/çıkış işlemleri.
- Dosya yönetimi: `java.io.File` sınıfı (ekrandan, 00:10:00)
  - `File` sınıfı hem dosyaları hem klasörleri temsil eder. Bir `File` nesnesi oluşturmak, diskte o dosyanın var olduğu ya da oluşturulduğu anlamına gelmez; yalnız bir işaretçidir.
  - Kurucular: tam ya da göreceli yolu veren tek `String`; üst klasör yolu ve ad için iki `String`; üst klasörü `File` nesnesi, adı `String` olarak alan sürüm.
  - Temel metotlar: `exists()`, `isFile()`, `getParentFile()`, `getCanonicalPath()`, `canRead()`, `canWrite()`, `createNewFile()` (yalnız dosyalar için), `mkdir()` (üst klasörler yoksa başarısız olur), `mkdirs()` (gerekli üst klasörleri de oluşturur), `renameTo(File)`, `delete()`. `boolean` dönenler işlem başarılıysa `true` döndürür.
- Akışlarla (stream) nesne serileştirme
  - Nesneleri bir akışa ve oradan dosyaya yazmak için byte'a çevirmeye serialization, byte'lardan nesneyi geri kurmaya deserialization denir.
  - Yazmak için `FileOutputStream` nesnesi `ObjectOutputStream` kurucusuna verilir (zincirleme, chaining); okumak için `FileInputStream` nesnesi `ObjectInputStream` kurucusuna verilir.
  - Serileştirilecek sınıf `java.io.Serializable` arayüzünü gerçeklemelidir. Bu arayüzün metodu yoktur, işaretleyici (marker) arayüzdür.
  - Sınıfın üye alanları da serileştirilebilir olmalıdır. Kaynak koduna erişilemeyen ve serileştirilemeyen türden alanlar `transient` ile işaretlenir.
  - Sürümleme için `serialVersionUID` adlı `long` bir üye alana değer verilir (sonuna `L` yazılır).
  - `readObject` `Object` döndürür, kaydedilen türe cast edilir. Denetimsiz cast uyarısı `@SuppressWarnings("unchecked")` ile kapatılabilir.
  - Okurken `IOException`'a ek olarak `ClassNotFoundException` da yakalanmalıdır: dosyadaki nesnenin sınıfını Java sanal makinesi bulamayabilir.
- Akışın sonunu anlama sorunu (ekrandan, 00:20:00)
  - Java'da bir nesne akışının sonuna gelindiğini anlamanın güvenli ve etkin bir yolu yoktur. `while (reader.hasNext())` gibi bir döngü kurulamaz; `available()` güvenilir değildir; `readObject` dosya sonunda `null` döndürmez, istisna fırlatır.
  - `catch` bloğu program akışını yönetmek için kullanılmamalıdır; yalnız sorunu bildirmek ve gerekirse programdan güvenli çıkmak içindir.
  - Çözüm 1: önce nesne sayısı (`Integer` olarak), sonra nesneler tek tek yazılır; okurken önce sayı okunur.
  - Çözüm 2 (en iyisi): nesneler içinde bulundukları veri yapısıyla (dizi, `LinkedList`, map) tek bir `writeObject` çağrısıyla yazılır, tek bir `readObject` çağrısıyla geri okunur (ekrandan, 00:25:00).
  - A'dan B'ye bir ilişki (sahiplik, parça-bütün) varsa yalnız A'nın değil B'nin de `Serializable` olması gerekir.
- İç sınıflar (inner classes) (ekrandan, 00:35:00)
  - Bir sınıfın gövdesi içinde tanımlanan sınıftır; aynı dosyada art arda birden fazla sınıf tanımlamak değildir.
  - İç sınıf, dış sınıfın private olanlar dahil bütün üyelerine erişebilir.
  - `private` tanımlanırsa aynı paketteki diğer sınıflardan gizlenir; böylece bir sınıf yalnız onu kullanacak tek bir sınıfa açılmış olur.
  - GUI ve çok iş parçacıklı programlamada anonim (adsız) iç sınıflar sık kullanılır.
  - İç sınıfta static metot tanımlanamaz (derste kullanılan JDK sürümünde); `public static final` alan tanımlanabilir.
  - İç sınıf nesnesi dış sınıfın bir nesnesine bağlıdır: `kisi.new Employee(10000)` biçiminde, dış sınıf nesne referansı üzerinden oluşturulur.
  - İç sınıf private ise başka sınıfın `main` metodunda kullanılamaz; `public` yapılırsa kullanılabilir ve `import paket.Person.Employee;` yazılır.
  - Dış sınıfa iç sınıf türünden bir üye alan konursa iç sınıf private kalsa bile dış sınıfın public metotlarıyla (`enlist`, `fire`) kullanılabilir (ekrandan, 00:55:00).
  - İç sınıf içinden dış sınıf nesnesinin referansına `DisSinif.this` (örnekte `Person.this`) ile ulaşılır (ekrandan, 01:05:00).
- Çoklu iş parçacığına (multithreading) giriş (ekrandan, 01:25:00)
  - Multitasking: bir bilgisayarda aynı anda birden fazla programın çalışabilmesidir. Tek çekirdekte programlar arasında hızlı geçişle aynı anda çalışıyormuş gibi görünür; çok çekirdekli işlemcilerde gerçekten paralel çalışır.
  - Multithreading: bir programın uzun süren işini birbirine az bağımlı alt işlere bölüp aynı anda yürütmesidir.
  - Hızlanma thread sayısı kadar olmaz: paralel parçalar eş güdüm için birbirini bekler ve thread oluşturmanın da ek yükü vardır.
- Thread yaşam döngüsü (ekrandan, 01:30:00)
  - `new` ile oluşturulan thread "new" durumundadır; `start` ile "runnable" olur; scheduler seçince "running" olur.
  - Zaman dilimi (time slice) dolunca ya da `yield` çağrılınca tekrar runnable olur.
  - G/Ç, `sleep`, `wait`, `join` durumlarında "blocked" olur; `notify`/`notifyAll`, G/Ç'nin bitmesi, uyku süresinin dolması ya da `join` tamamlanınca doğrudan running'e değil runnable'a döner.
  - Kodu bitince ya da sonlandırılınca "dead" olur.
  - Thread'lerin başlama ve bitme sırası scheduler'a bağlıdır; programcı hiçbir öngörüde bulunamaz.
- Bekleme
  - Meşgul bekleme (busy waiting, boş döngü) yapılmamalıdır: kaynak harcar ve süre bilgisayardan bilgisayara değişir. Bunun yerine `Thread.sleep(milisaniye)` kullanılır; süre tam kesin değildir.
  - `sleep` checked bir istisna olan `InterruptedException` fırlatabilir, yakalanmalıdır.
- Bir görevi thread olarak çalıştırma adımları (ekrandan, 01:40:00 ve 01:45:00)
  - 1: Görev kodu `Runnable` arayüzünü gerçekleyen sınıfın `public void run()` metoduna yazılır.
  - 2: Bu sınıftan nesne oluşturulur.
  - 3: Nesne `Thread` kurucusuna verilir.
  - 4: `Thread` nesnesinin `start()` metodu çağrılır; `run()` doğrudan çağrılırsa kod paralel değil sıralı çalışır.
  - `Thread` sınıfından kalıtım da mümkündür ama Java'da tek kalıtım hakkı harcanır; arayüz gerçeklemek tercih edilir.
  - `run` parametre almaz, imzası değiştirilemez; gerekli bilgiler kurucu ve setter metotlarla verilir.
- Taraftar örneği (`SoccerFan`, `Match`)
  - Her taraftar 10 kez tezahürat yapar, aralarda 0-1000 ms arasında rastgele bekler (`Random.nextInt(DELAY)`). Dört taraftar için 40 satır çıktı oluşur.
  - Çıktı sırası her çalıştırmada değişir; ilk tezahüratın kodlanan sırada gelmesi bile garanti değildir.
  - `run()` ile sıralı çalıştırma yaklaşık 18 saniye, `start()` ile paralel çalıştırma yaklaşık 6-7 saniye sürdü: dört thread ile 4 kat değil yaklaşık 3 kat hızlanma.
  - Süre ölçümü `System.currentTimeMillis()` ile yapılır (1 Ocak 1970'ten beri geçen milisaniye).
- Thread havuzları (thread pool) (ekrandan, 02:20:00)
  - Gerçek paralel iş birimi sayısı sınırlıdır ve her thread'in oluşturma maliyeti vardır; çok sayıda görev için havuz kullanılır.
  - `java.util.concurrent`: `Executor` arayüzü (`execute(Runnable)`), ondan türeyen `ExecutorService` (`shutdown()`, `shutdownNow()`, `isShutdown()`, `isTerminated()`), havuz üreten static metotları olan `Executors` sınıfı (`newFixedThreadPool(int)`, `newCachedThreadPool()`).
  - Havuz, görevler bitince kendiliğinden kapanmaz; `shutdown` çağrılmalıdır. `shutdown` eldeki görevlerin bitmesini bekler; `shutdownNow` hemen kapatır ve bitmemiş görevleri liste olarak döndürür.
  - `isTerminated()` ile havuzun gerçekten kapandığı anlaşılır; tüm görevler bitince süre ölçmek için `while (!pool.isTerminated());` kullanıldı.
  - `SoccerFan` sınıfı hiç değiştirilmeden yalnız `main` değiştirilerek havuza geçildi; bu, iyi bir tasarımın göstergesidir.
  - Havuza farklı sınıflardan `Runnable` nesneler (örnekte hakem sınıfları) birlikte verilebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- `catch` bloğu akış kontrolü için değildir
  - Dosya sonunu istisnayı yakalayarak anlamaya çalışmak yanlıştır; `catch` yalnız hata bildirmek ve güvenli çıkış içindir.
- Nesneleri veri yapısıyla birlikte kaydetmek
  - En iyi yöntem, nesneleri listesi ya da dizisiyle tek bir `writeObject` ile yazmaktır.
- Serileştirme kuralları
  - `Serializable`, ilişkili sınıfların da serileştirilebilir olması ve `serialVersionUID`.
- İç sınıf kullanan sınıfta import zorunluluğu
  - Aynı pakette olsa bile başka bir sınıfta iç sınıfı kısa adıyla kullanmak için `import nyp13b.Person.Employee;` gibi bir import gerekir.
- `start()` çağır, `run()` çağırma
  - `run()` doğrudan çağrılırsa thread'ler sıralı çalışır, paralellik olmaz.
- Thread sırası garanti değildir
  - Bir sistem her zaman aynı hatayı yapmıyorsa hatayı bulmak en zor iştir; thread'lerin başlama sırasında bir eğilim olabilir ama garanti yoktur.
- Meşgul bekleme yapma
  - Süre farklı hızdaki bilgisayarlarda tutarsız olur ve kaynak harcanır; `sleep` kullanılmalıdır.

## Kısa Tekrar Notları

- `File` hem dosya hem klasör temsil eder; nesne oluşturmak dosyayı oluşturmaz.
- `mkdir` üst klasör yoksa başarısız, `mkdirs` üst klasörleri de oluşturur.
- Yazma: `new ObjectOutputStream(new FileOutputStream(ad))` + `writeObject`; okuma: `new ObjectInputStream(new FileInputStream(ad))` + `readObject` + cast.
- Okurken `IOException` ve `ClassNotFoundException` yakalanır.
- `Serializable` marker arayüzdür; serileştirilemeyen alanlar `transient` yapılır.
- Java'da nesne akışında güvenilir dosya sonu denetimi yoktur: nesne sayısını önce yaz ya da tüm koleksiyonu tek nesne olarak yaz.
- İç sınıf dış sınıfın private üyelerine erişir; nesnesi `dis.new Ic(...)` ile oluşturulur.
- Dış sınıf nesnesine iç sınıftan `DisSinif.this` ile ulaşılır.
- Thread durumları: new, runnable, running, blocked, dead.
- Thread adımları: `Runnable` + `run` → nesne → `new Thread(nesne)` → `start()`.
- `sleep` `InterruptedException` fırlatabilir.
- Havuz: `Executors.newFixedThreadPool(n)` ya da `newCachedThreadPool()`, `execute`, sonunda `shutdown`.
- n görev, k < n boyutlu sabit havuzda aynı anda en fazla k görev çalışır; süre buna göre uzar.

## Detaylı Açıklamalar

- Nesneleri koleksiyonla kaydetmek (ekrandan, 00:25:00 ve 00:30:00): Önceki sürümde kişiler (`Contact`) bir dizide tutuluyor, önce kişi sayısı sonra kişiler tek tek yazılıyordu. Yeni sürümde kişiler bir `LinkedList<Contact>` içine `add` ile eklenir ve liste tek bir `writer.writeObject(contacts)` çağrısıyla dosyaya yazılır. Okuyan programda tek bir `readObject` çağrısının sonucu `(LinkedList<Contact>)` türüne cast edilir ve `for` döngüsüyle bütün kişiler yazdırılır:

```java
ObjectInputStream reader = new ObjectInputStream(
        new FileInputStream( fileName ) );
LinkedList<Contact> contacts =
        (LinkedList<Contact>) reader.readObject();
for( Contact aContact : contacts ) {
    System.out.println(aContact);
}
reader.close();
```

  - Derste önce eski biçimde (önce sayı, sonra nesneler) yazılmış dosya yeni okuma programıyla okundu: ilk okunan nesne `Integer` olduğu için `ClassCastException` oluştu (`Integer` `LinkedList`'e çevrilemez). Dosya yeni biçimde yeniden oluşturulunca okuma sorunsuz çalıştı.
- İç sınıf örneği (ekrandan, 00:40:00 ve 00:45:00): `Person` sınıfı içinde `private class Employee` tanımlanır. `Employee`'nin `toString` metodu doğrudan dış sınıfın private `name` alanını kullanır. `main` içinde `Employee[] staff = new Employee[3];` dizisi kurulur, her eleman `kisi.new Employee(maaş)` ile oluşturulur. Çıktı her satırda "ad maaş" biçimindedir. Aynı `main` başka bir sınıfa taşınınca `Employee` görünmez hatası alınır; iç sınıf `public` yapılınca hata kalkar.
- Dış sınıfta iç sınıf türünden alan (ekrandan, 00:55:00 ve 01:00:00): `Person` sınıfına `private Employee employee;` alanı, `enlist(int salary)` (işe alma) ve derste eklenen `fire()` (alanı `null` yapma, işten çıkarma) metotları konur. `toString`, `employee` `null` değilse maaşı da ekler. Böylece `Employee` private kalırken başka sınıftan `staff[i].enlist(...)` ile kullanılabilir; işe alınmamış ya da çıkarılmış kişi maaşsız listelenir. Hocaya göre bu kullanım iş mantığını kalıtımdan daha iyi modelleyebilen bir alternatiftir. UML'de iç sınıfı göstermenin üzerinde uzlaşılmış standart bir yolu yoktur; derste sahiplik ilişkisi ve bir stereotip/not ile gösterilebileceği söylendi.
- Taraftar sınıfı (ekrandan, 01:40:00):

```java
public class SoccerFan implements Runnable {
    public final static int STEPS = 10;
    public final static int DELAY = 1000;
    private String teamName, shoutPhrase;

    public SoccerFan( String teamName, String shoutPhrase ) {
        this.teamName = teamName;
        this.shoutPhrase = shoutPhrase;
    }

    public void run() {
        Random generator = new Random();
        try {
            for( int i = 0; i < STEPS; i++ ) {
                System.out.println( teamName + " " + shoutPhrase );
                Thread.sleep( generator.nextInt(DELAY) );
            }
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
```

  - `Match.main` içinde dört kez `aThread = new Thread(new SoccerFan(...)); aThread.start();` yazılır (ekrandan, 01:45:00). Aynı `aThread` referansının yeniden kullanılması sorun değildir; her `new Thread(...)` bellekte ayrı bir thread nesnesi oluşturur.
- Havuzla çalışma ve süre ölçümleri (ekrandan, 02:35:00 ve 02:40:00): `MatchWithPool` içinde havuz oluşturulur, dört taraftar `pool.execute(...)` ile verilir, `pool.shutdown()` çağrılır, `while(!pool.isTerminated());` ile beklenir ve geçen süre yazdırılır. Derste ölçülen süreler (milisaniye) bir tabloya not edildi:

| Çalıştırma biçimi | Ölçümler (ms) | Ortalama (ms) |
|---|---|---|
| `run()` ile sıralı | 18406, 18307 | yaklaşık 18357 |
| `start()` ile thread'ler (elle kronometre) | 6055, 7000, 6250 | 6435 |
| `newCachedThreadPool()` | 6900, 5943, 4741, 6005 | yaklaşık 5897 |
| `newFixedThreadPool(4)` | 6795, 5849, 6982 | 6542 |
| 4'ten büyük sabit havuz | 4427, 5050, 5648, 5673 | yaklaşık 5200 |
| `newFixedThreadPool(2)` | 11313, 10928, 11334 | yaklaşık 11192 |

  - Dört görev iki kişilik havuzda aynı anda en fazla ikişer çalıştığından süre yaklaşık iki katına çıktı. Üç kişilik havuzda yaklaşık 8000 ve 7828 ms ölçüldü. <!-- BELİRSİZ: "4'ten büyük" havuzun boyutu altyazıda ve karede okunmuyor -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
