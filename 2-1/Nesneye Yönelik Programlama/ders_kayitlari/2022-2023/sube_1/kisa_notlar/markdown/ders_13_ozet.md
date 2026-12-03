# Ders 13 Çalışma Özeti

## Genel Konular

- İç sınıflar (inner classes)
  - Bir sınıfın içinde başka bir sınıf tanımlanabilir. Dıştaki sınıfa dış sınıf (outer class), içteki sınıfa iç sınıf (inner class) denir.
  - İç sınıf sıradan bir sınıf gibidir: kendi alanları, yapıcısı, getter/setter metotları ve `toString` metodu olabilir.
  - İç sınıf, dış sınıfın private olanlar dahil bütün üyelerine erişebilir. Örnekte iç sınıfın `toString` metodu dış sınıfın private `name` alanını doğrudan kullanır (ekrandan, 00:10:00).
  - İç sınıf `private` ya da `public` tanımlanabilir. Slayta göre iç sınıflar GUI programlamada sıkça isimsiz (anonymous) iç sınıf olarak kullanılır (ekrandan, 00:05:00).
- Private iç sınıf: `Person` ve `Employee` örneği
  - `private class Employee`, yalnız `Person` sınıfı tarafından görülebilir. Aynı paketteki diğer sınıflar bile ona doğrudan erişemez.
  - İç sınıfın nesnesi, dış sınıfın bir nesnesi üzerinden oluşturulur: `kisi.new Employee(10000)` (ekrandan, 00:10:00).
  - Aynı `kisi` değişkeni sırayla üç farklı `Person` nesnesini gösterir. Her `Employee` nesnesi, oluşturulduğu andaki `Person` nesnesine bağlı kalır.
- Public iç sınıf
  - `public class Employee` olarak tanımlanan iç sınıfa dış sınıfın dışındaki bir sınıftan da (örnekteki `TestInnerClassDirectly`) erişilebilir (ekrandan, 01:15:00).
  - Bunun için dışarıdaki sınıf iç sınıfı import eder. Nesne yine dış sınıf nesnesi üzerinden oluşturulur.
- Private iç sınıfı dış sınıfın public metoduyla kullanmak
  - `Person` içine `private Employee employee;` alanı ve `public void enlist(int salary)` metodu eklenir. `enlist`, iç sınıfın nesnesini oluşturup bu alana atar (ekrandan, 00:20:00).
  - Üçüncü sınıf (`TestInnerClassViaOuterClass`) yalnız `Person` sınıfını ve onun public metotlarını bilir. `Employee` sınıfının varlığından haberi yoktur. Bu yüzden `Employee` dizisi değil `Person` dizisi kullanılır (ekrandan, 00:25:00).
  - İç sınıftan dış sınıf nesnesine `OuterClassName.this` (örnekte `Person.this`) ile erişilebilir; ama iç sınıf dış nesnenin private üyelerini zaten kullanabildiği için bu nadiren gerekir (ekrandan, 00:25:00).
- Çok iş parçacıklı programlama (multithreading)
  - Günümüz bilgisayarlarında birden çok çekirdek vardır. Tek iş parçacıklı (single-thread) bir program tek bir yürütme akışıdır ve tek çekirdekte çalışır; diğer çekirdekler boşta kalabilir.
  - Kod çok iş parçacıklı yazılırsa iş parçacıkları farklı çekirdeklerde aynı anda çalışabilir.
  - Derleme ve çalıştırma: `.java` dosyası Java derleyicisiyle `.class` dosyasına çevrilir, JVM bunu belleğe yükler, işletim sistemi zamanlayıcısı CPU'ya verir.
- İş parçacığı durumları (ekrandan, 00:40:00)
  - `new` → (`start`) → `runnable` → (zamanlayıcı) → `running`.
  - `running` → (`yield`, zaman dilimi dolması) → `runnable`.
  - `running` → (IO, `sleep`, `wait`, `join`) → `blocked` → (`notify`, `notifyAll`, IO bitmesi, uyku süresinin dolması, `join` tamamlanması) → `runnable`.
  - `running` → (bitiş) → `dead`.
- `Runnable` arayüzü ve `Thread` sınıfı: `SoccerFan` ve `Match` örneği
  - Bir sınıfın görevi ayrı bir iş parçacığında çalışacaksa sınıf `Runnable` arayüzünü uygular ve görevin kodu `run()` metoduna yazılır (ekrandan, 00:45:00).
  - `SoccerFan.run()`, `STEPS = 10` kez takım adını ve tezahüratı yazar, her adımda `Thread.sleep(generator.nextInt(DELAY))` ile rastgele bir süre bekler. `Thread.sleep` kontrol edilen (checked) `InterruptedException` fırlatabildiği için `try-catch` içindedir.
  - `Match` sınıfında `new Thread(new SoccerFan(...))` ile bir `Thread` nesnesi oluşturulur ve `start()` çağrılır. `start()`, `run()` metodunu yeni iş parçacığında çalıştırır. Dört taraftar için dört iş parçacığı başlatılır (ekrandan, 00:50:00).
- İş parçacığı havuzları (thread pools), `java.util.concurrent` paketi (ekrandan, 00:55:00)
  - Az sayıda görevi ayrı iş parçacıklarında çalıştırmak kabul edilebilir, ama iş parçacığı oluşturmanın da maliyeti vardır. Çok sayıda görev için havuz kullanılır.
  - `Executor` arayüzü: `execute(object : Runnable)`.
  - `ExecutorService` arayüzü (`Executor`'dan türer): `shutdown()`, `shutdownNow()`, `isShutdown()`, `isTerminated()`.
  - `Executors` sınıfının statik metotları: `newFixedThreadPool(nThreads)` (sabit sayıda iş parçacığı) ve `newCachedThreadPool()` (gerektikçe iş parçacığı oluşturan dinamik havuz). İkisi de `ExecutorService` döndürür.
  - `MatchWithPool` örneğinde `SoccerFan` değişmez. `pool.execute(new SoccerFan(...))` hem iş parçacığını oluşturur hem başlatır; sonunda `pool.shutdown()` çağrılır (ekrandan, 01:10:00).
- `run()` ve istisnalar
  - `run()` metodunun imzası değiştirilemez; sonuna `throws` eklenemez. Bu yüzden `run()` içindeki kontrol edilen istisnalar `run()` içinde `try-catch` ile yakalanır.
- Senkronizasyon: banka hesabı örneği
  - `Account` sınıfında `balance` alanı, `withdraw` ve `deposit` metotları vardır. Her metot önce bakiyeyi yerel `curBal` değişkenine okur, `possibleDelay()` ile bekler, sonra bakiyeyi günceller.
  - `AccountDepositer` ve `AccountWithdrawer` sınıfları `Runnable` uygular; `run()` içinde sırayla `deposit(amount)` ve `withdraw(amount)` çağrılır (ekrandan, 01:20:00).
  - `BankSimulation` bakiyesi 0 olan tek bir hesap oluşturur, `newCachedThreadPool` ile 100 yatırma ve 50 çekme görevi (her biri 1 dolar) çalıştırır, havuzu kapatır ve bakiyeyi yazar.
  - Yarış durumu (race condition): bakiye 1000 iken iki iş parçacığı aynı anda `withdraw` çağırırsa ikisi de `curBal = 1000` okur. Biri `1000 - 100 = 900`, diğeri `1000 - 50 = 950` yazar ve sonuç 850 yerine 950 olur (ekrandan, 01:25:00). Her iş parçacığının yerel değişkenleri kendine aittir, ama alanlar (fields) iş parçacıkları arasında paylaşılır.
  - Çözüm: yarışa yol açan metotlar `synchronized` anahtar kelimesiyle işaretlenir. Senkronize bir metodu aynı nesne üzerinde aynı anda yalnız bir iş parçacığı çalıştırabilir, diğerleri bekler (ekrandan, 01:30:00).
  - `Vector` ve `Hashtable` gibi veri yapıları senkronizedir (thread-safe); senkronizasyonu yapı kendisi sağlar.
- Swing ile grafik kullanıcı arayüzü (GUI) girişi
  - Swing, model-görünüm-denetleyici (Model View Controller, MVC) tasarım kalıbını izler: model ham veriyi tutar, görünüm (view) veriyi farklı biçimlerde gösterir, denetleyici (controller) kullanıcıyla yazılım arasındaki etkileşimi sağlar.
  - Pencere `JFrame` sınıfından kalıtımla oluşturulur. `SimpleWindow` örneği 300x200 boyutunda, "A Simple Window" başlıklı bir pencere açar; `EXIT_ON_CLOSE` ile pencere kapanınca program biter (ekrandan, 01:35:00).
  - `SizedWindowWithIcon` örneği `Toolkit.getDefaultToolkit()` ile ekran boyutunu alır, pencereyi ekranın yarısı boyutunda ve ekranın dörtte biri kadar içeride konumlar, `getImage("icon.jpg")` ve `setIconImage` ile simge ekler (ekrandan, 01:40:00).
  - Çerçeve (frame) tek başına boş bir alandır. İçine bir şey yazmak için `JPanel`'den türeyen bir panel oluşturulup `add(panel)` ile çerçeveye eklenir (ekrandan, 01:45:00).
  - Panelde çizim, `paintComponent(Graphics g)` metodu ezilerek (override) yapılır: önce `super.paintComponent(g)`, sonra `g.drawString(...)`. `Graphics` nesnesini Swing oluşturur ve bu metodu kendisi çağırır; programcı yalnız metodun içini doldurur (ekrandan, 01:50:00).
  - Çerçeveyi oluşturan kod isimsiz bir `Runnable` nesnesine konup `EventQueue.invokeLater(...)` ile çalıştırılır. Bu, `ExecutorService.execute` kullanımına benzer (ekrandan, 01:55:00 ve 02:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- İç sınıflar çok önemlidir; sınavda iç sınıf örnekleri gelecektir.
  - Üç kullanım biçimi ayırt edilmelidir: private iç sınıfın nesnesini yalnız dış sınıf içinde oluşturmak, public iç sınıfı dışarıdaki bir sınıftan import edip kullanmak, private iç sınıfı dış sınıfın public bir metodu (örnekte `enlist`) aracılığıyla dolaylı kullanmak.
- Çok iş parçacıklı programlama ve senkronizasyon final sınavında karşınıza çıkacaktır.
  - Bir sınıfı `Runnable` ile çok iş parçacıklı yapmak, `Thread` nesnesi oluşturup `start` çağırmak, `Executors` ve `ExecutorService` kullanmak ve `synchronized` ile yarış durumunu önlemek iyi anlaşılmalıdır.
  - Ders sayfasındaki örnek kodlar çalışılmalıdır.
- `start()` çağrıldığında JVM, `Runnable` uygulayan sınıfın `run()` metodunu çalıştırır. `run()` içine yazılan her şey iş parçacığının görevidir.
- `run()` metodunun imzası değiştirilemez; istisna `throws` ile dışarı atılamaz, `run()` içinde yakalanmalıdır.
- GUI'de önce bir çerçeve, sonra çerçevenin içinde bir panel oluşturulur; panelin içine istenen içerik yerleştirilir.

## Kısa Tekrar Notları

- İç sınıf, dış sınıfın private üyelerine erişebilir.
- Private iç sınıf yalnız dış sınıftan görülür; nesnesi `disNesne.new IcSinif(...)` ile dış sınıf içinde oluşturulur.
- Public iç sınıf dışarıdaki sınıflardan import edilerek kullanılabilir.
- Private iç sınıf, dış sınıfın public bir metoduyla (örnek `enlist`) dışarıya gizli biçimde kullandırılabilir.
- İç sınıftan dış nesneye: `Person.this`.
- İş parçacığı durumları: `new`, `runnable`, `running`, `blocked`, `dead`.
- Çok iş parçacığı: `implements Runnable` + `run()`; `new Thread(runnable).start()`.
- `Thread.sleep(ms)` iş parçacığını `blocked` durumuna geçirir; `InterruptedException` yakalanmalıdır.
- Havuz: `Executors.newCachedThreadPool()` / `newFixedThreadPool(n)` → `ExecutorService`; `execute(runnable)`; `shutdown()`.
- Yarış durumu: paylaşılan alanı aynı anda okuyup yazan iş parçacıkları tutarsız sonuç üretir; çözüm `synchronized` metotlar.
- `Vector` ve `Hashtable` thread-safe yapılardır.
- Swing: `JFrame` (pencere) + `JPanel` (içerik) + `paintComponent(Graphics g)`; `EventQueue.invokeLater(Runnable)`.

## Detaylı Açıklamalar

- **Private iç sınıf örneği.** `Person` sınıfının private `name` alanı ve bir yapıcısı vardır. İçinde `private class Employee` tanımlıdır; `salary` alanı, yapıcısı, getter/setter'ı ve `return name + " " + salary;` döndüren `toString` metodu vardır (ekrandan, 00:10:00). `main` metodunda üç elemanlı bir `Employee[] staff` dizisi oluşturulur. Önce `kisi = new Person("Osman Pamukoğlu")`, sonra `staff[0] = kisi.new Employee(10000)` yazılır. Aynı adımlar 7500 ve 6000 maaşlı iki kişi için tekrarlanır ve `for (Employee eleman : staff)` döngüsüyle hepsi yazdırılır. Her `Employee` nesnesi oluşturulurken kullanılan `Person` nesnesine bağlıdır. Bu yüzden `kisi` değişkeni sonradan başka bir nesneyi gösterse de çıktı her çalışanın kendi adını verir. Kod OpenJDK ile çalıştırılmış ve çıktısı şu olmuştur: `Osman Pamukoğlu 10000`, `Nihat Genç 7500`, `Barış Müstecaplıoğlu 6000`.
- **Private iç sınıfa dolaylı erişim.** `Person` sınıfına `private Employee employee;` alanı ve `public void enlist(int salary) { employee = new Employee(salary); }` metodu eklenir. `toString`, `employee != null` ise adın yanına maaşı da ekler (ekrandan, 00:20:00). `TestInnerClassViaOuterClass` sınıfı `Person[] staff = new Person[3];` dizisini kullanır, her kişi için `enlist` çağırır ve dizideki kişileri yazdırır (ekrandan, 00:25:00). Bu sınıf `Employee` adını hiç kullanmaz; `Employee` private olduğu için onu göremez. Ama `enlist` çağrılırken arka planda üç `Employee` nesnesi de oluşur. Kod çalıştırılmış, çıktısı `<ad> 10000`, `<ad> 7000`, `<ad> 5000` biçiminde olmuştur.
- **İş parçacığının yaşam döngüsü.** Hocanın anlatımına göre JVM `.class` dosyasını belleğe getirdiğinde iş `new` durumundadır. İşletim sistemi zamanlayıcısı onu `runnable` kuyruğuna alır. CPU boşaldığında kuyruktan bir iş seçilip çalıştırılır (`running`). İşletim sistemi tek bir işin CPU'yu tekeline almasını istemediği için belli bir süre sonra işi tekrar `runnable` durumuna alır (zaman paylaşımı). Kullanıcı girdisi ya da dosya okuma gibi bir bekleme olursa iş `blocked` durumuna geçer, bekleme bitince `runnable` durumuna döner. Bütün komutlar bitince `dead` durumuna geçer.
- **SoccerFan ve Match.** `SoccerFan` sınıfında `public final static int STEPS = 10;`, `public final static int DELAY = 1000;` sabitleri ve `teamName`, `shoutPhrase` alanları vardır (ekrandan, 00:45:00). `run()` metodu bir `Random` nesnesi oluşturur ve 10 kez `teamName + " " + shoutPhrase` yazıp rastgele süre uyur. `Match` sınıfında dört kez `aThread = new Thread(new SoccerFan(...)); aThread.start();` yapılır (ekrandan, 00:50:00). `Runnable` uygulamasaydık bu kod tek bir `main` içinde, tek çekirdekte çalışacaktı; dört iş parçacığı ise dört çekirdek varsa aynı anda çalışabilir.
- **Havuzlu sürüm.** `MatchWithPool` sınıfında `ExecutorService pool = Executors.newCachedThreadPool();` ile dinamik bir havuz alınır. `newCachedThreadPool` statik bir metot olduğu için `Executors` nesnesi oluşturmaya gerek yoktur. Dört `pool.execute(new SoccerFan(...))` çağrısı her görevi hemen başlatır; ayrıca `Thread` nesnesi oluşturup `start` çağırmaya gerek kalmaz (ekrandan, 01:10:00). Slaytta sabit boyutlu havuzu farklı boyutlarla denemek de önerilir. Kod (gecikme kısaltılarak) çalıştırıldı; her tezahürat 10 kez yazıldı ve satırlar iş parçacıkları arasında karışık sırayla geldi.
- **Yarış durumu ve `synchronized`.** Slayttaki senaryoda iki çekme iş parçacığı aynı `BankAccount` nesnesini paylaşır. Biri 100, diğeri 50 çekmek ister. İkisi de `getBalance()` ile 1000 okur. Biri bakiyeyi 900, diğeri 950 yapar; son yazan kazandığı için bakiye 950 kalır (ekrandan, 01:25:00). Oysa doğru sonuç 850'dir. `withdraw` ve `deposit` metotlarına `synchronized` eklenince bir iş parçacığı metodu bitirmeden diğeri o nesnede metoda giremez (ekrandan, 01:30:00). Ders sonrası denemede örnek (100 yatırma, 50 çekme, her biri 1 dolar) `synchronized` olmadan çalıştırıldığında son bakiye beklenen 50 yerine 2 çıktı; `synchronized` ile 50 çıktı. Bu sonuç ders sonrası denemedir; derste çıktı gösterilmedi.
- **Swing'de çerçeve ve panel.** `NotHelloWorldFrame` yapıcısında `setTitle("NotHelloWorld")`, `setSize(300, 200)`, `NotHelloWorldPanel panel = new NotHelloWorldPanel();` ve `add(panel);` vardır (ekrandan, 01:45:00). `NotHelloWorldPanel`, `JPanel`'den türer ve `paintComponent` içinde `g.drawString("Not a Hello, World program", 60, 80)` çağırır. Hoca bu satırı yoruma alıp çalıştırarak panelin yine eklendiğini ama içinin boş kaldığını gösterdi (ekrandan, 01:50:00). Yani `paintComponent` ezilmese de panel eklenir; ezildiğinde panele istenen içerik çizilir.
- **İsimsiz `Runnable` ve `EventQueue.invokeLater`.** `NotHelloWorld` sınıfının `main` metodunda çerçeveyi oluşturan kod önce `Runnable x = new Runnable() { public void run() { ... } };` biçiminde isimli bir değişkene konur, sonra bu nesne `EventQueue.invokeLater(...)` içine doğrudan isimsiz olarak gömülür (ekrandan, 01:55:00; 02:00:00). Hocaya göre bu nesne başka yerde kullanılmayacağı için ona isim vermeye gerek yoktur. GUI'de çok iş parçacıklı çalışmak için genel kullanım biçimi budur.
- **Ders sonrası notlar.**
  - Hoca `Thread.sleep` parametresinin saniye olduğunu söyledi; doğrusu milisaniyedir. Slayttaki `DELAY = 1000` en fazla yaklaşık 1 saniyelik bekleme demektir.
  - Hoca `shutdown()` için iş parçacıklarının bitip bitmediğini kontrol edip sonra havuzu kapattığını söyledi. Doğrusu: `shutdown()` yeni görev kabulünü durdurur, önceden verilen görevlerin bitmesine izin verir ama bitmelerini beklemez (çağıran hemen döner). Beklemek için `awaitTermination` kullanılır. `isShutdown()` yalnız `shutdown` çağrılıp çağrılmadığını, `isTerminated()` ise kapatmadan sonra bütün görevlerin bitip bitmediğini söyler.
  - Hoca `JFrame` ve `JPanel` için "abstract sınıf" dedi; ikisi de somut (abstract olmayan) sınıflardır, doğrudan `new JFrame()` ile nesneleri oluşturulabilir. `Toolkit` ve `EventQueue` da Swing'in değil `java.awt` paketinin sınıflarıdır.
  - Slaytta iç sınıfta statik metot tanımlanamayacağı yazıyor. Bu kural Java 16 öncesi için geçerlidir; Java 16 ve sonrasında iç sınıflar statik üye içerebilir (OpenJDK 25 ile denendi).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
