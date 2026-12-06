# Ders 13 Genişletilmiş Notu: Multithreading: Thread, Runnable, Thread Havuzları ve Race Condition

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Paralel Programlamaya Giriş
- 2. Multitasking, Process ve Thread
- 3. Paralelleştirmenin Maliyeti ve Ortak Kaynak Sorunu
- 4. Thread'in Yaşam Döngüsü
- 5. Thread Nasıl Beklemeli? Busy Waiting ve sleep
- 6. Ayrı Bir Thread'de Görev Çalıştırma
- 7. Eclipse Örneği: Futbol Maçı ve Tezahüratlar
- 8. Thread Havuzları
- 9. Eclipse Örneği: Havuzla Maç
- 10. Thread'lerde Exception'lar
- 11. Race Condition
- 12. Eclipse Örneği: Banka Hesabı ve synchronized
- 13. Veri Yapıları ve Thread Güvenliği
- 14. Dersin Özeti
- Örnek Sorular

## 1. Paralel Programlamaya Giriş

Bu dersin konusu thread'ler, yani paralel programlamadır. Thread mekanizması C gibi dillerde de kütüphanelerle kullanılabilir; ama nesneye yönelik programlamayla özdeşleşmiş bir yapıdır, bu yüzden bu derste anlatılır. Hoca, multithreading, multitasking ve paralel programlama kavramlarının bütün programlama dillerinde bilinmesi gereken çok önemli kavramlar olduğunu söyledi. Ders, bu işlerin Java'da nasıl yürüdüğünü örneklerle gösterir.

Slaytlar İngilizcedir; ders PowerPoint ve Eclipse üzerinden ekran paylaşımıyla anlatıldı.

## 2. Multitasking, Process ve Thread

Slayttaki maddeler şunlardır (ekrandan, 00:20:00):

- "Multitasking is the ability to have more than one program working at the same time."
- "Nowadays, you are likely to have a computer with its CPU having multiple cores."
- "Each core can execute one or more tasks, i.e. processes, depending on the CPU architecture."
- "A process can sometimes be divided into threads that may run in parallel, i.e. concurrently running sub-processes."
  - "If there are enough hardware resources, i.e. cores, the time it takes to complete a process will drop significantly."

Multitasking, birden fazla programın aynı anda, eş zamanlı (concurrent) çalıştırılabilmesidir. Concurrent çalışma, biri çalışırken diğerinin de çalışması, işlemlerin aynı anda yürümesi demektir.

Günümüz işlemcileri birden çok çekirdeğe sahiptir. Program yalnız tek çekirdekte çalışacak biçimde yazılırsa tek çekirdek %100 kullanılırken diğerleri boşta kalabilir. Problem paralelleştirilebiliyorsa iş yükü birden fazla çekirdeğe dağıtılabilir. Bunun için işlemci mimarisinin buna izin vermesi gerekir; hocaya göre günümüzdeki mimarilerin neredeyse hepsi buna elverişlidir. Bir process'i paralelleştirme sonucu ortaya çıkan ve eş zamanlı çalışan her bir parçaya alt süreç (sub-process) denir.

Her problem paralelleştirilemez. Ama paralelleştirilebiliyorsa bu yaklaşımı kurabilmek gerekir.

## 3. Paralelleştirmenin Maliyeti ve Ortak Kaynak Sorunu

Hoca şöyle bir örnek verdi: çekirdekler elveriyorsa (örneğin GPU'da) bir problemi bin parçaya bölersiniz, her parçada bir sonuç hesaplanır, sonra bu sonuçları bir yerde birleştirmeniz gerekir. Bu bazen süreci çok hızlandırır. Ama mantık doğru kurgulanmazsa, özellikle elde edilen sonuçların birleştirilmesinin karmaşıklığı (complexity) yüksekse, paralel hâle getirmek işi seri çalışmadan bile uzun sürdürebilir. Bu yüzden problemi doğru seçmek gerekir.

Hoca bunu sayısal bir benzetmeyle de anlattı: tek parça hâlinde 10 saniyede çalışan bir iş 10 parçaya bölünüp 10 çekirdekte çalıştırılırsa, her parça 1 saniye sürse bile program toplamda 1 saniyede bitmez. Parçaların oluşturulması ve her birinin ürettiği verinin toplanıp tek bir sonuca getirilmesi de zaman alır; bu belki 3-4 saniyeyi bulur. İyi kurgulanmazsa paralel sürüm, seri çalışan sürümden daha uzun bile sürebilir.

> **Hocanın vurgusu:** Paralelleştirme süreci de bir iş yüküdür. Bölmek, thread mekanizmasını kurmak ve sonuçları birleştirmek hesaba katılmadan "10 parçaya böldüm, 10 kat hızlanır" denemez.

Concurrent çalışan thread'ler zaman zaman aynı kaynağa erişmek ister: ikisi de bellekteki ya da diskteki bir değeri okuyup ona göre işlem yapmak, hatta o değeri değiştirmek isteyebilir. Bu durumda thread'lerin senkronize çalışması gerekir. Java'da bir metodu senkronize hâle getiren bir anahtar sözcük vardır; bu senkronizasyon olmazsa sorunlar ortaya çıkar (bkz. Bölüm 11 ve 12).

## 4. Thread'in Yaşam Döngüsü

Thread olarak çalışacak sınıf `Runnable` olmalıdır, yani belli bir arayüzden türetilmelidir (ayrıntısı Bölüm 6'da). Programımızı thread olarak çalıştırmak istediğimizde onu bir zamanlayıcı (scheduler) çalıştırır. Scheduler thread'i zaman zaman durdurur, zaman zaman uykuya geçirir, zaman zaman çalıştırır; thread, scheduler'ın izin verdiği ölçüde çalışır.

Thread çeşitli sebeplerle bloklanabilir:

- Başka bir thread'in çıktısını bekliyor olabilir.
- Ağdan bir verinin gelmesini bekliyor olabilir.
- İşini diğer thread'lerden önce bitirip bekleme moduna geçmiş olabilir.

Thread bu durumlarda bloklanır, sonra yeniden çalışır (running) duruma geçer. En sonunda thread sonlandırılır (terminate) ve çalışması bittikten sonra ortadan kaldırılır.

## 5. Thread Nasıl Beklemeli? Busy Waiting ve sleep

Slayt (ekrandan, 00:25:00):

- "How should a thread wait?"
  - "If a thread is unable to continue its task because of an obstacle, that thread should wait until the obstacle has been removed."
    - "Obstacle: The needed information has not arrived from: the network, another thread, the user, etc."
  - "You should not do “busy waiting”, i.e. executing dummy instructions such as running empty loops for 10.000 times."

Paralel programlamada thread'ler genellikle aynı işi yapmak için kurgulanır; farklı işler yapıyorlarsa zaten farklı programlar gibidirler. Aynı işi yaptıkları için çok büyük olasılıkla aynı kaynağa okuma ve yazma için erişmeye çalışırlar. Önlerinde bir engel olmazsa "ben okudum, değiştirdim; o okudu, değiştirdi; ben okudum, değiştirmeden o okudu, sonra ben değiştirdim" gibi karmakarışık bir durum çıkar. Çok sayıda thread varsa iş içinden çıkılmaz bir hâl alır. Bu yüzden thread'lerin bazı işleri yapmak için sıraya girmesi, beklemesi gerekir.

Beklenen şey yalnız bir kaynağa erişim olmayabilir: ağdan gelecek bir veri, klavyeden ya da fareden gelecek bir girdi beklenebilir. Hoca yüz tanıma örneğini verdi: web kamerasının önüne biri geldiğinde çalışacak bir thread, bir akış olduğunda çalışacak biçimde bekliyor olabilir.

Thread'i bekletmek busy waiting yapmak demek değildir. Busy waiting'de thread boş yere belli bir süre bekletilir, sonra durum yeniden kontrol edilir. Örneğin bin adımlık bir sayma döngüsüyle bin saat çevrimlik (clock cycle) bir bekleme oluşturulur; hiçbir iş yapılmaz, yalnız beklenir. Bunun iki sakıncası vardır:

- Çekirdeğin işlem gücü boşuna tüketilir.
- Bekleme sırasında koşul sağlansa bile yakalanamaz. Örneğin 3 saniyelik bir sayma ile bekleniyorsa ve thread'in beklediği koşul 1,5. saniyede gerçekleşmişse, sayma sürdüğü için fazladan 1,5 saniye beklenir.

Java'da bunun yerine thread'leri uyutma, yani `sleep` kullanılır. Uyuyan thread, busy waiting'in aksine kaynakları tüketmez. Hocanın belirttiği risk şudur: koşullar iyi ayarlanmazsa uyutulan bir thread uyandırılamayabilir. Bu sık karşılaşılan bir durum değildir, ama bu risk yüzünden `sleep` çağrısı mutlaka bir `try`–`catch` bloğu içinde yapılır ve `InterruptedException` yakalanır. Bu checked bir exception'dır; `catch` bloğunda yakalanınca programın akışı istenen biçimde yönlendirilebilir.

## 6. Ayrı Bir Thread'de Görev Çalıştırma

Slayt (ekrandan, 00:30:00):

- "Procedure for running a task in a separate thread:"
  1. "Place the code for the task into the run method of a class that implements the Runnable interface."
  2. "Create an object of your class"
  3. "Create a Thread object from the Runnable"
  4. "Start the thread by using Thread.start method (do not call the run method directly)"
- "Do not code your own threads by inheriting from the Thread class."
  - "Otherwise you will lay your only inheritance right to waste."
- "Let's make a demonstration with a nonsense application about people watching a match:"

Paralel çalışmaya uygun bir programımız varsa şöyle ilerlenir. Paralel çalışmasını istediğimiz kodu barındıran sınıf `Runnable` arayüzünü gerçekler (implements) ve bir `run` metoduna sahip olur. Metodun adı `run` olmak zorundadır; tıpkı `main` metodunun adının değiştirilmemesi gibi. Paralel çalışacak kod `run` metodunun içine yazılır. Sınıf `Runnable`'ı gerçeklemezse, yazılan `run` metodu kendi yazdığımız sıradan bir metottan farksızdır; ona ek bir anlam yüklenmez.

Sonra bu sınıftan `new` ile bir nesne üretilir. Ardından bu `Runnable` nesneden bir `Thread` üretilir: önce nesne, sonra thread oluşturulur ve nesne thread'e parametre olarak verilir. Thread'i başlatmak için `start` metodu kullanılır.

> **Hocanın vurgusu:** `start` metodu kullanılır. "Hocam, biz start diye bir metot tanımlamadık, run'ı tanımladık; run'ı çalıştırsak olmaz mı?" sorusunun cevabı: `run` çalıştırılırsa içindeki işler yapılır, ama paralel çalışmanın önüne geçilir ve program seri çalışır. Thread'i çalıştırmak için çağrılması gereken metot `start`'tır.

Slayttaki ikinci madde, kendi thread sınıfımızı `Thread` sınıfından kalıtımla yazmamamızı söyler. Hoca, kendi kodunuzun içinde başka bir thread'i miras almanın olayın mantığına aykırı olduğunu ve boşuna bir kalıtım yapılmış olacağını belirtti.

> **Ek bilgi (derste anlatılmadı):** Java'da bir sınıf yalnız bir sınıftan kalıtım alabilir, ama birden çok arayüzü gerçekleyebilir. Slayttaki "tek kalıtım hakkını boşa harcama" ifadesi bunu anlatır: `Thread`'den türeyen bir sınıf artık başka bir üst sınıftan türeyemez, oysa `Runnable`'ı gerçekleyen bir sınıf hâlâ başka bir sınıftan kalıtım alabilir.

## 7. Eclipse Örneği: Futbol Maçı ve Tezahüratlar

### 7.1 Problemin fikri

Slaytta "nonsense" diye anılan örnek, gerçek bir program olmaktan çok paralelleştirmenin nasıl işlediğini anlatmak için seçilmiştir. Okulda bir futbol maçı yapıldığını, farklı takımların taraftarlarının maçı izleyip tezahürat yaptığını düşünelim. Hepsi aynı anda bağırabilir; bazısı yorulup bırakır, bazısı sürekli bağırır; bazısının tezahürat sıklığı fazla, bazısının azdır. Her taraftar sanki paralel çalışan bir birim gibidir.

Örnekteki kural şudur: her taraftar 0 ile 1000 milisaniye arasında rastgele bir süre bekleyip tezahürat yapar; 10 kez tezahürat yaptıktan sonra yorulur ve bırakır.

### 7.2 SoccerFan sınıfı

Eclipse'teki kod (ekrandan, 00:35:00):

```java
package nyp13a;
import java.util.Random;

public class SoccerFan implements Runnable {
    public final static int STEPS = 10;
    public final static int DELAY = 1000;
    private String teamName, shoutPhrase;

    public SoccerFan(String teamName, String shoutPhrase) {
        this.teamName = teamName;
        this.shoutPhrase = shoutPhrase;
    }

    public void run() {
        Random generator = new Random();
        try {
            for( int i = 0; i < STEPS; i++ ) {
                System.out.println(teamName + " " + shoutPhrase);
                Thread.sleep( generator.nextInt(DELAY) );
            }
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
```

Sınıf `implements Runnable` ile tanımlanmıştır; hoca bunun çok önemli olduğunu, sınıf thread olarak kullanılacaksa `Runnable` arayüzünü gerçeklemesi gerektiğini tekrarladı. `STEPS` ve `DELAY` değiştirilemez (`final`) iki alandır: `DELAY` her tezahürat arasında en fazla ne kadar bekleneceğini (1000 ms), `STEPS` kaç tezahürat yapılacağını (10) tutar. Takımın adı (`teamName`) ve tezahüratın metni (`shoutPhrase`) iki alandır; kurucu bu ikisini alır.

`public void run()` metodu paralel çalışacak işi barındırır. Hoca şöyle açıkladı: thread mekanizması olmasaydı tezahürat işini en kötü ihtimalle `tezahuratYap` gibi bir metoda koyacaktık. Bu sınıftan n tane nesne üretip hepsinin paralel çalışmasını istiyorsak, paralel çalışacak şeyi `run` metoduna koymamız gerekir.

`run` içinde `Random` sınıfından `generator` nesnesi oluşturulur. Döngü 10 kez döner: her adımda takım adı ve tezahürat ekrana yazılır, sonra `generator.nextInt(DELAY)` ile 0 ile 1000 arasında üretilen bir süre kadar thread uyutulur. Örneğin 500 ms uyur, uyanıp yeniden yazar; sonra belki 10 ms, sonra 900 ms uyur. Bu işlem 10 kez tekrarlanır.

Thread uyutulduktan sonra uyandırılamama durumu olabileceği için döngü `try` bloğuna alınmıştır. Bir kesme (interrupt) olup düzgün geri dönülemezse `catch` bloğunda yalnız `printStackTrace()` çağrılır; bu, exception'ın oluşma izini programcıya gösterir. Hoca asıl yapılması gerekenin, `catch` bloğuna düşüldüğünde durumu programcının ele alması (handle etmesi) olduğunu söyledi.

### 7.3 Refree sınıfı

Hakem (`Refree`) sınıfı `SoccerFan`'dan kalıtımla türetilmiştir. `SoccerFan` `Runnable` arayüzünü gerçeklediği ve bir `run` metoduna sahip olduğu için hakem de bu özellikleri miras alır; artık o da paralel çalışabilecek yapıdadır. Hakem hiçbir takıma ait olmadığı için kurucusu `super` ile takım adı olarak boş değer verir; ikinci değer hakemin söyleyeceği sözdür. <!-- BELİRSİZ: Refree sınıfının kodu karelerde yok; yapısı altyazıdaki anlatımdan aktarıldı. -->

### 7.4 Thread'lerin başlatılması

`Match` sınıfında önce bir `Thread` değişkeni tanımlanır. Bir taraftar nesnesi oluşturulur, sonra thread oluşturulup içine bu `Runnable` nesne verilir ve thread `start` ile başlatılır. Hoca, karışıklık olmasın diye bir kez nesneyi ayrı bir değişkene atayarak yazdığını, diğerlerinde doğrudan `new Thread(new SoccerFan(...))` biçimini kullandığını gösterdi. Aynı değişken adı yeniden kullanılabilir; bir thread tanımlanıp başlatılır, sonra aynı değişkene başka bir thread atanıp o da başlatılır.

Örnekte GS, TS, FB ve BJK için dört taraftar ve bir hakem vardır. Program çalıştırılınca tezahüratlar karmakarışık bir sırayla ekrana gelir. Her taraftar 10 tezahürat yapar; her beklemede en fazla yaklaşık 1 saniye beklendiği için iş en fazla yaklaşık 10 saniyede biter. Bir çalıştırmada son üç tezahüratı BJK taraftarı yapmıştı; yeniden çalıştırılınca, rastgelelik yüzünden bu kez sonda GS geldi. Çalışan şey her thread'in `run` metodudur.

### 7.5 run() doğrudan çağrılırsa: MatchV2

Hoca "start yerine thread'lerin run metodunu çağırsak, nasılsa Runnable'dan geliyoruz" sorusunu `MatchV2` ile gösterdi (ekrandan, 00:40:00):

```java
package nyp13a;

public class MatchV2 {
    public static void main(String[] args) {
        Thread aThread;
        aThread = new Thread( new SoccerFan("GS", "Şampiyon !") );
        aThread.run();
        aThread = new Thread( new SoccerFan("TS", "En Büyük !") );
        aThread.run( );
        aThread = new Thread( new SoccerFan("FB", "En İyi !") );
        aThread.run( );
        aThread = new Thread( new SoccerFan("BJK", "Süper Güç !") );
        aThread.run( );
        aThread = new Thread( new Refree("Sakin Olun !!!") );
        aThread.start();
    }
}
```

Çıktıda önce GS'nin 10 tezahüratı, sonra TS'nin 10 tezahüratı, ardından FB ve BJK'nın tezahüratları art arda gelir; en sonda hakem uyarısını yapar. Ekrandaki konsolun son satırları şöyledir (ekrandan, 00:40:00):

```text
FB En İyi !
FB En İyi !
FB En İyi !
BJK Süper Güç !
BJK Süper Güç !
BJK Süper Güç !
BJK Süper Güç !
```

Paralel çalışmadığında çıkacak sonuç zaten budur: önce biri, sonra diğeri çalışır. `start` ile çalıştırılan sürümde ise "bir o söyler, bir o söyler"; olayın amacı da budur.

> **Hocanın vurgusu:** Bütün işler `run` metodunun içine yazılır, ama çağrılan `run` değil `start` metodudur. Hoca bu konuda "hep hata yaparsınız" diyerek birkaç kez uyardı.

Bir başka yanlış fikir de şudur: `fan1` nesnesi `SoccerFan`'dan oluşmuş, `Runnable`'ı gerçekliyor ve `run` metodu var; o hâlde thread'e hiç gerek yok, `fan1.run()` çağrılsın. Bu durumda da kod, `run` metodunu kendimiz yazmışız gibi seri çalışır. Thread mekanizması kullanılmadıkça paralel çalıştırma mümkün olmaz.

### 7.6 Değişkene atamadan thread: MatchWithoutTempThread

Thread'ler için şu seçenekler vardır:

- Tek bir thread değişkeni yeniden kullanılabilir (bir `int a` değişkenini farklı değerler için tekrar tekrar kullanmak gibi).
- Her biri için ayrı bir thread değişkeni tanımlanabilir. Paralel çalışma için hepsinin aynı adla anılması gerekmez.
- Hiçbir değişkene atanmadan doğrudan `new Thread(new SoccerFan(...)).start();` yazılabilir.

Üçünde de thread'ler paralel çalışır. Son biçim, yani geçici bir nesne adı olmadan thread tanımlamak, bazı kütüphanelerde sıkça görülür; bu yüzden örneklere konmuştur.

Bu noktada hoca soru sordu; soru gelmedi.

## 8. Thread Havuzları

Siz bir işi paralel yapmak istiyorsunuz ve her thread'i ayrı ayrı başlatıyorsunuz: biri bir iş yapacak, diğeri bir iş yapacak; mantık paralelleştirme olduğu için hepsi aynı işi yapıyor. Thread sayısı fazlaysa bunlar bir havuza konur ve bir thread havuzu (thread pool) oluşturulur.

Hoca şu benzetmeyi yaptı: 3 sayıdan en büyüğünü bulmak için diziye ihtiyaç duymadan birkaç `if`–`else` kullanırsınız. Ama sayı 150 olursa bu kadar `if`–`else`'i yönetmek zordur; sayıları bir diziye koyar ya da bir `for` döngüsüyle halledersiniz. Thread'lerde de birkaç thread varsa yukarıdaki gibi elle çalıştırılabilir; yoğun paralelleştirme gerekiyorsa thread havuzu kullanılması beklenir.

Slayt (ekrandan, 00:45:00): "Thread pools: Running a small number of tasks in separate threads is acceptable."

Hoca burada bir kez daha hatırlattı: bir işi iki parçaya bölmek bazen seri gitmesinden daha uzun sürebilir. Çünkü thread mekanizmasının kurulması ve çıkan sonuçların birleştirilip toplu bir değer elde edilmesi de bir maliyettir (hesaplama gücü harcar). Büyük hacimde thread oluşturacağınız durumlar varsa thread havuzu kullanmak sizin için iyi olur.

### 8.1 Executor ve ExecutorService

Havuz için `java.util.concurrent` paketindeki `Executor` arayüzü kullanılır. Bu arayüzün `execute` metodu `Runnable` bir nesne alır ve havuzdaki thread'leri çalıştırmaya yarar. `Executor` arayüzünden kalıtımla `ExecutorService` arayüzü türetilmiştir. `ExecutorService`'in metotları şunlardır:

- `shutdown()`: Havuzda 15 thread olduğunu, 10'unun görevini bitirdiğini, 5'inin hâlâ çalıştığını düşünelim. Tam bu sırada `shutdown` çağrılırsa kalan 5 thread'in güvenli biçimde sonlanmasına izin verilir; sonra havuz kapatılır ve yeni görev çalıştırılmaz. Olayı güvenli biçimde sonlandırmak için kullanılır.
- `shutdownNow()`: Bazı thread'ler bitmiş, bazıları sürüyor olsa bile, devam eden thread'lerin `run` metotlarındaki mantık tek seferde kesilir; takdir edilir ki bunlardan doğru sonuç çıkmaz. Dönüş değeri bir listedir. Hoca bu listenin yarıda kesilen thread'leri verdiğini söyledi; tamamlanmış olanlarla işimiz yoktur.
- `isShutdown()`: `shutdown` metodu bir yerde çağrılmış mı, yani kapatma komutu verilmiş mi, onu gösterir. Komut verilmiş olsa da havuzdaki bazı thread'ler hâlâ çalışıyor olabilir.
- `isTerminated()`: Havuzdaki bütün thread'ler çalışıp başarıyla sonlanmış mı, onu gösterir. Örneğin bütün thread'ler üzerine düşen işi yaptıktan sonra sonuçları değerlendirme kısmına geçmek istiyorsanız `isTerminated` kullanılır.

> **Ders sonrası not:** Java belgelerine göre `shutdown()` çağıran thread'i bekletmez; yalnız yeni görev kabulünü kapatır ve önceden verilen görevlerin bitmesine izin verir. Hoca da örnekte bu satırın beklemediğini gösterdi (Bölüm 9). `shutdownNow()` ise çalışan görevleri kesmeye (interrupt) çalışır ve büyük olasılıkla hiç başlamamış, sırada bekleyen görevlerin listesini (`List<Runnable>`) döndürür; yani dönen liste yarıda kesilen görevleri değil, hiç çalıştırılmamış görevleri içerir.

### 8.2 Executors ile havuz oluşturma

Slayt (ekrandan, 00:50:00):

- `java.util.concurrent.Executor`:
  - `public void execute( Runnable object )`: Executes the given task
- `java.util.concurrent.Executors`:
  - `public static ExecutorService newFixedThreadPool( nThreads : int )`
    - Creates a thread pool that reuses a fixed number of threads
  - `public static ExecutorService newCachedThreadPool( )`
    - Creates a thread pool that creates new threads as needed, but will reuse previously constructed threads when they are available

Sabit boyutlu havuzda (`newFixedThreadPool`) örneğin 5 thread bulunur; aynı anda belli sayıda thread iş yapar, biri bitince önceden kullanılmış thread yeniden kullanılır (reuse). `newCachedThreadPool` ile oluşturulan havuzun boyutu baştan belli değildir, uca açıktır; yeni thread'ler oluşturulup havuza eklenebilir. Programın o anki akışında kullanılmayan, daha önce çalışmış thread'ler önbelleğe (cache) alınır ve gerektiğinde yeniden kullanılır.

## 9. Eclipse Örneği: Havuzla Maç

### 9.1 MatchWithPool ve MatchWithFixedPool

`MatchWithPool` örneğinde önce `Executors.newCachedThreadPool()` ile bir `ExecutorService` oluşturulur; sayı verilmez, içine istenildiği kadar görev konabilir. Havuzun `execute` metoduna ancak `Runnable` arayüzünü gerçekleyen, `run` metodu olan sınıfların nesneleri verilebilir; tezahürat nesneleri tek tek havuza verilir. Bütün görevler verildikten sonra `shutdown` çağrılır.

Hoca akışı satır numaralarıyla anlattı: `execute` satırı çalışınca thread'ler çalışmaya başlar ve en fazla yaklaşık 10 saniye çalışır; ama o 10 saniye başlar başlamaz bir sonraki satıra geçilir. Yani yalnız çalışma komutu verilir, bitmesi beklenmez. Geleneksel akışta bir işlem (örneğin bir `for` ya da `while` döngüsü) bitmeden sonraki satıra geçilmez; burada öyle değildir, thread'e iş verilmiştir ve ne zaman biterse biter. En sonda havuz kapatılır; kapatıldıktan sonra havuza yeni thread eklenmesi ya da çalıştırılması söz konusu olmaz. Havuzdaki bütün thread'ler görevini yapıp sonlanınca `isTerminated` doğru olur ve program sonraki satıra düşer. Başlangıçta ve bitişte zaman alınıp farkı yazdırılarak işin ne kadar sürdüğü görülür.

Çıktıda "Shutdown initiated" yazısı tezahüratlardan önce gelir; hakem ve taraftarlar arada konuşur; en sonda "Shutdown completed" ve geçen süre yazılır. Rastgele değerler yüzünden her çalıştırmada süre farklıdır; hocaya göre en fazla 10 saniye, ortalamada 5 ile 6 arasında değerler çıkar.

> **Ders sonrası not:** Hoca bir çalıştırmada süreyi "yaklaşık yarım saniye veya 0,6 saniye" diye okudu, hemen ardından ortalamanın 5 ile 6 arasında olduğunu söyledi. Yazdırılan `end-begin` değeri milisaniye cinsindendir; her taraftar ortalama yaklaşık 500 ms'lik 10 bekleme yaptığı için süre büyük olasılıkla 5–6 saniye (5000–6000 ms) civarındadır. Ajanın aynı mantıktaki kodla yaptığı bir denemede yaklaşık 6,3 saniye ölçüldü.

`MatchWithFixedPool` sürümünde değişen tek şey havuzun `newFixedThreadPool` ile oluşturulmasıdır: aynı anda çalışacak en fazla thread sayısı sabitlenir, belli bir boyuttan sonra eklemeye izin verilmez. Sonuç aynı biçimde çıkar.

### 9.2 Akışı adım adım görmek: MatchWithPoolVerbose

Programın akışını görmek için araya 1'den 12'ye kadar numaralar yazdıran bir sürüm hazırlanmıştır (ekrandan, 00:55:00):

```java
package nyp13a;
import java.util.concurrent.*;
public class MatchWithPoolVerbose {
    public static void main(String[] args) {
        System.out.println("1");
        long begin = System.currentTimeMillis();
        System.out.println("2");
        ExecutorService pool = Executors.newCachedThreadPool();
        System.out.println("3");
        pool.execute( new SoccerFan("GS", "Şampiyon !") );
        System.out.println("4");
        pool.execute( new SoccerFan("TS", "En Büyük !") );
        System.out.println("5");
        pool.execute( new SoccerFan("FB", "En İyi !") );
        System.out.println("6");
        pool.execute( new SoccerFan("BJK", "Süper Güç !") );
        System.out.println("7");
        pool.execute( new Refree("Güzel bir maç olsun"));
        System.out.println("8");
        pool.shutdown( );
        System.out.println("9");
        System.out.println("Shutdown initiated");
        System.out.println("10");
        while(!pool.isTerminated());
        System.out.println("11");
        long end = System.currentTimeMillis();
        System.out.println("12");
        System.out.println(end-begin);
    }
}
```

Hocanın çalıştırdığı çıktıda şu sıra görüldü:

1. 1'den 7'ye kadar numaralar hızla yazıldı.
2. Bu arada havuza verilen thread'ler çalışmaya başladı; her taraftar en az bir kez tezahürat yaptı.
3. 8 yazıldı ve havuz kapatıldı (`shutdown`).
4. 9, hemen ardından "Shutdown initiated" ve 10 yazıldı.
5. Tezahüratlar sürdü. Bir çalıştırmada hakem çok kısa bekleme süreleri çektiği için "Güzel bir maç olsun" dileğini art arda yineledi; FB taraftarları en geride kaldı.
6. `isTerminated()` doğru olana kadar, yani bütün tezahüratlar bitmeden 11 ve 12 yazılmadı; en sonda 11, 12 ve geçen süre yazıldı.

Böylece `execute` ve `shutdown` satırlarının görevlerin bitmesini beklemediği, `isTerminated` kontrolünün ise bütün görevlerin bitişini yakaladığı görülür.

> **Ek bilgi (derste anlatılmadı):** `while(!pool.isTerminated());` satırı aslında boş bir döngüyle beklediği için Bölüm 5'te anlatılan busy waiting'e bir örnektir ve bekleme süresince bir çekirdeği meşgul eder. Bunun yerine `pool.awaitTermination(süre, TimeUnit.SECONDS)` çağrısı kullanılabilir; bu metot havuz sonlanana ya da süre dolana kadar thread'i uyutarak bekletir.

## 10. Thread'lerde Exception'lar

Thread'lerde exception alma durumu da vardır. Checked exception olarak `InterruptedException` üretilir ve `catch` bloğunda ele alınabilir. Exception'ların anlatıldığı haftadaki gibi, kendi exception sınıfınızı yazıp (slaytta "some checked exception" diye bir örnek adı vardır) istediğiniz gibi adlandırabilir ve `throws` ile birlikte `try`–`catch` bloğunda kullanabilirsiniz. Hoca bunun çok tavsiye edilen bir şey olmadığını, ama mümkün olduğunu söyledi. <!-- BELİRSİZ: bu slaytın karesi yok; slayttaki örnek exception adı ve tavsiye edilmeyen kısmın tam kapsamı altyazıdan net çıkmıyor. -->

Gerekçe şudur: `run` metodunda karşılaşılabilecek tek sorun thread'in `sleep`'ten uyanamaması ya da kesmenin düzgün ele alınamaması değildir. `run` metodunun akışı gereği başka exception'lar da çıkabilir ve bunlardan bazıları hazır tanımlı bir exception olmayabilir. O durumda exception'ı kendiniz tanımlayıp nasıl ele alınacağına karar verebilirsiniz.

## 11. Race Condition

Dersin en önemli konusu race condition'dır. Program parçaları paralel çalıştığı için hepsi aynı kaynağa erişmek ister: ortada bir değer vardır; biri okumak, diğeri okumak, bazıları da değiştirmek ister. Hangisi önce davranacaktır? Thread'ler birbirinin ayağına dolanabilir; bir thread istediği veriyi tam istediği biçimde almadan önce diğer thread o veriyi değiştirmiş olabilir. Buna race condition denir. Hoca, işletim sistemleri dersinde bunun semafor mantığıyla daha ayrıntılı görüleceğini söyledi; bu derste Java tarafında kaynağın nasıl doğru yönetileceğine bakılır.

Örnekte `Runnable` arayüzünü gerçekleyen sınıflar ve `main` metodunu barındıran bir `BankSimulation` sınıfı vardır.

### 11.1 Ortak hesap senaryosu

Bir banka hesabında 1000 TL olduğunu düşünelim. İki müşteri vardır: Alice ve Bob. İkisinin de `withdraw` (para çekme) metodu vardır.

1. İkisinin `run` metodu eş zamanlı çalışır; ikisi de hesabın `withdraw` metoduna girer. Önce hangisinin erişeceği belli değildir.
2. İlk çalışan iş `getBalance`'tır. Alice bakiyeyi okur: 1000 TL. Bob da okur: 1000 TL. İşlemler eş zamanlıdır, ama biri diğerinden biraz önce ya da sonra da çalışabilir; iki hesap aynı ağ hızında erişemeyebilir, dağıtık bir sistem söz konusu olabilir. Sonuçta ikisi de hesapta 1000 TL olduğuna kanaat getirir.
3. Alice 100 TL çekmek ister; 1000'den 100 düşülür ve Alice yeni bakiyeyi 900 olarak yazar, sonra kendi nesnesine geri döner.
4. Bob 50 TL çekmek ister; kendi okuduğu 1000'den 50 düşer ve bakiyeyi 950 olarak yazar. 900 olan hesap şimdi 950 olur.

Toplamda 150 TL çekilmiştir; hesabın son değeri 850 olmalıyken 950 kalmıştır. Hoca bunu bir bankamatik uygulaması gibi düşünmeyi önerdi: ortak hesabı olan iki kişi aynı anda farklı bankamatiklerden para çekiyor. Bankada çalışan bir bilgisayar mühendisi olarak sistemi böyle yazarsanız, tahmin edileceği gibi banka sahiplerini kızdırırsınız.

## 12. Eclipse Örneği: Banka Hesabı ve synchronized

### 12.1 Account, AccountDepositer ve AccountWithdrawer

`Account` sınıfında bakiyeyi tutan `balance` alanı, bu alanı ilklendiren kurucu ve bakiyeyi döndüren `getBalance` vardır. `withdraw` metodu önce `getBalance` ile o anki bakiyeyi alır, sonra `possibleDelay()` ile bir süre bekler, ardından çekilmek istenen miktarı çıkarıp yeni bakiyeyi yazar. Bekleme şunu benzetir: bakiyeyi bankanın sisteminden almak için diske gidilir, ağda takılınır; sonucun gelmesi doğal olarak bir süre alır. `possibleDelay` private bir metottur ve thread'i 5 milisaniye uyutur (hoca önce "5 saniye" deyip "5 milisaniye" diye düzeltti; çok kısa bir bekleme). `deposit` (para yatırma) da aynı biçimde bakiyeyi alır, bekler, miktarı ekleyip yazar.

Senkronize sürümdeki `Account` sınıfının kodu (ekrandan, 01:10:00):

```java
package nyp13c;
public class Account {
    private double balance;
    public Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public synchronized void withdraw( double amt ){
        double curBal = getBalance();
        possibleDelay( );
        balance = curBal - amt;
    }

    public synchronized void deposit( double amt ){
        double curBal = getBalance();
        possibleDelay( );
        balance = curBal + amt;
    }
    // ... possibleDelay(): Thread.sleep(5), try-catch içinde
}
```

<!-- BELİRSİZ: possibleDelay metodunun gövdesi karede görünmüyor; 5 ms uyutma altyazıdan alındı. -->

Senkronize olmayan ilk sürüm (`nyp13b` paketi) aynıdır; yalnız `withdraw` ve `deposit` metotlarında `synchronized` sözcüğü yoktur.

Para yatıran ve çeken sınıflar `Runnable` arayüzünü gerçekler. Yatıran sınıfın kodu (ekrandan, 01:05:00):

```java
package nyp13b;
public class AccountDepositer implements Runnable {
    private Account account;
    private double amount;

    public AccountDepositer(Account account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    public void run() {
        account.deposit(amount);
    }
}
```

`AccountWithdrawer` aynı yapıdadır; `run` içinde `account.withdraw(amount)` çağrılır. <!-- BELİRSİZ: AccountWithdrawer kodu karede yok; altyazıya göre AccountDepositer ile aynı yapıda. --> Hoca şunu vurguladı: `Account` sınıfının kendisi `Runnable` değildir; ama `withdraw` ve `deposit` metotları `Runnable` sınıfların `run` metotlarından çağrıldığı için thread'lerin içinde, paralel olarak çalışırlar.

### 12.2 BankSimulation: senkronizasyon olmadan

`BankSimulation` sınıfında 1000 TL'lik bir hesap oluşturulur, başlangıç bakiyesi yazdırılır ve bir thread havuzu oluşturulur. Havuza 100 kez 1 TL yatıran ve 50 kez 1 TL çeken görevler verilir; her biri ayrı bir thread olarak çalışır. Sonra havuz kapatılır, bütün thread'ler sonlanana kadar beklenir ve son bakiye yazdırılır. <!-- BELİRSİZ: BankSimulation kodu karelerde yok; akış altyazıdaki anlatımdan aktarıldı. -->

Beklenen sonuç: 1000 + 100 − 50 = 1050 TL.

Hocanın çalıştırmalarında görülen sonuçlar:

- Before 1000, after 1001.
- Bir çalıştırmada bakiye 1000'in altına bile düştü (999 civarı); artması gerekirken azaldı.
- Bazı çalıştırmalarda 1002, 1003; bazen de tam 1000.

Hoca sebebi şöyle açıkladı: 100 lira yatırılmaya çalışılırken her yatırma ayrı bir thread'dir; yani 100 thread vardır. Biri 1 lira yatırmak isterken diğeri de, bir diğeri de aynı anda yatırmak ister; çekenler de paralel olarak birer lira çekmek ister. Hepsi bakiyeyi aynı anda 1000 olarak okur, 1 ekleyip 1001 yazar. Biraz geç kalan birkaç thread 1001'in üzerine ekleyip 1002 yapmıştır. Okuma ve yazma iç içe geçtiği için karmakarışık bir sonuç çıkar.

İkinci simülasyonda (`BankSimulationV2`) hesapta yine 1000 TL vardır; bir thread 100 TL, diğeri 50 TL çeker. Beklenen sonuç 850'dir; ama çalıştırmalarda 950, 900 ve bazen 850 görüldü. Hoca bankacılık sistemlerinde kuruşun bile önemli olduğunu vurguladı: milyonlarca müşterinin her birinde bir kuruşluk hata 100 milyon kuruş eder; üstelik bu her gün olabilir ve gerçek hatalar kuruştan çok daha büyük tutarlarda olabilir.

### 12.3 synchronized ile çözüm

Race condition'ı çözmek için paralel çalışan metotların senkronize çalışması gerekir: `withdraw` ve `deposit` metotları `synchronized` anahtar sözcüğüyle tanımlanır. Başka hiçbir şey değişmez; `AccountWithdrawer` ve `AccountDepositer` sınıflarının `run` metotları aynıdır.

`synchronized` metot thread safe bir çalışma biçimidir: bir thread o değeri okuyup yazarken başka birinin araya girmesini engeller. Aynı örnekler yeniden çalıştırıldı:

- 100 kez 1 TL yatırma ve 50 kez 1 TL çekme: başlangıç 1000, sonuç her çalıştırmada 1050. Önceki sürümde 1001, 1002, 999 gibi değerler çıkmıştı.
- 100 TL ve 50 TL çekme: sonuç her çalıştırmada 850.

> **Hocanın vurgusu:** Thread'lerin `run` metotları içinden çağrılan ve ortak veriye erişen metotlar, aynı sonucu her seferinde vermeleri için mutlaka `synchronized` anahtar sözcüğüyle thread safe hâle getirilmelidir.

Bu davranış ajan tarafından aynı mantıktaki bir Java koduyla (5 ms bekleme, thread havuzu, 100 yatırma ve 50 çekme; ikinci senaryoda 100 ve 50 TL çekme) denendi: senkronize olmayan sürüm 1000 ve 950/900 verdi; senkronize sürüm her seferinde 1050 ve 850 verdi.

> **Ek bilgi (derste anlatılmadı):** Bir nesnenin `synchronized` örnek metotları o nesnenin kilidini (monitor) kullanır. Bir thread `withdraw`'a girdiğinde aynı hesap nesnesinin `deposit` ve `withdraw` metotlarına girmek isteyen diğer thread'ler kilit bırakılana kadar bekler. Bu yüzden okuma, bekleme ve yazma adımları bölünmeden tek parça hâlinde yürür.

## 13. Veri Yapıları ve Thread Güvenliği

Slayt (ekrandan, 01:00:00):

- "About the data structures and multithreading:"
  - "Remember the data structures section: Some data structures are thread-safe, i.e. synchronized"
  - "Vector<E> and Hashtable<K,V>"
  - "Use those data structures when multithreading is to be used."
- "IDE'den gösterim yapalım."

Geçen hafta anlatılan veri yapıları (`Vector`, `Hashtable`, `HashMap`, `ArrayList`, `LinkedList`) hatırlanırsa, `Vector`'ün `ArrayList`'in, `Hashtable`'ın da `HashMap`'in thread safe hâli olduğu söylenmişti. Bunun anlamı şudur: `Vector` ve `Hashtable`'ın kullanacağınız her metodu `synchronized` yapılmıştır; `ArrayList`'inki ya da `HashMap`'inki değildir. Bu yüzden bunlara thread safe denir: çok thread'li bir programda bu yapılara güvenli biçimde paralel okuma ve yazma yapılabilir.

> **Hocanın vurgusu:** `Vector` ile `ArrayList` ya da `Hashtable` ile `HashMap` arasındaki fark sorulduğunda akla hemen thread güvenliği gelmelidir.

`synchronized` kilitleme yapar; başka bir thread o anda metoda erişemez. Bu da daha yavaş çalışma demektir. "Hocam ben `Hashtable` kullanayım, `HashMap` kullanmayayım" derseniz, `Hashtable` synchronized olduğu için daha yavaş çalışır; `HashMap`'in var olma sebebi budur. Race condition'lı bir durum yoksa `Hashtable` değil `HashMap` kullanılır. Benzer biçimde race condition'a hiç düşmeyeceğinizi varsayıyorsanız `ArrayList` kullanılır; race condition olasılığı varsa biraz zaman kaybetseniz de senkronize yapılar kullanılmalıdır.

> **Ders sonrası not:** Hoca toparlamada race condition olasılığı varsa "synchronized hâlde olan vektör ve ArrayList'i" kullanmak gerektiğini söyledi. Slayta ve hemen önceki anlatıma göre doğrusu `Vector` ve `Hashtable`'dır; `ArrayList` synchronized değildir.

## 14. Dersin Özeti

Hoca dersin sonunda konuyu şöyle özetledi:

- Thread kullanırken iş paralelleştirilirken ortaya çıkan ek iş yükü, yani paralelleştirmeye ayrılan zaman ve paralelleştirilmiş verinin yeniden birleştirilmesi hesaba katılmalıdır.
- Çok sayıda thread gerekiyorsa, örneğin bir döngü içinde her adım bir thread'le yapılacaksa, thread havuzlarından yararlanılmalıdır.
- Metotların thread safe çalışması için `synchronized` olması gerekir; kilitleme yapar ve o anda başka bir thread metoda erişemez. Bu, çalışmayı yavaşlatır.
- Thread'ler tanımlanır, içlerine `Runnable` arayüzünü gerçekleyen nesne konur; o nesnenin bir `run` metodu vardır. Ama thread'i çalıştırmak için thread'in `start` metodu çağrılır; `start`, parametre olarak verilen nesnenin `run` metodunu bizim adımıza çağırır. Yalnız `run` çağrılırsa iş seri ilerler.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:01 ve 00:39:25): `Runnable` gerçekleyen sınıfta yalnız `run` metodunu tanımladık, `start` diye bir metot tanımlamadık. Thread'i başlatmak için `run` metodunu çağırsak olmaz mı?

> **Cevap (derste verildi):** `run` çağrılırsa içindeki işler yapılır, ama yeni bir thread açılmaz; kod çağıran thread'de seri çalışır. `MatchV2` örneğinde `run` çağrılınca taraftarların tezahüratları sırayla, birinin 10 satırı bitince diğerininki gelecek biçimde yazıldı. Paralel çalışma için `start` çağrılmalıdır; `start`, `Runnable` nesnenin `run` metodunu yeni thread'de çalıştırır.

**Soru 2** (ekrandan, 00:55:00; derste çalıştırıldı): `MatchWithPoolVerbose` programında 1–12 numaralı yazdırmalardan hangileri tezahüratlar bitmeden, hangileri bittikten sonra ekrana gelir? Neden?

> **Cevap (derste verildi):** 1'den 10'a kadar olanlar (araya "Shutdown initiated" ile) tezahüratlar sürerken yazılır, çünkü `execute` görevi yalnız başlatır, `shutdown` da yalnız yeni görev kabulünü kapatır; ikisi de görevlerin bitmesini beklemez. 11 ve 12, `while(!pool.isTerminated());` döngüsü bütün görevler bitene kadar ilerlemeyi durdurduğu için tezahüratlar bittikten sonra yazılır. Son satırda geçen süre milisaniye olarak yazılır.

**Soru 3** (derste sözlü, 01:00:01–01:02:38): Ortak bir banka hesabında 1000 TL vardır. Alice 100 TL, Bob 50 TL çekmek ister; ikisi de `withdraw` içinde önce bakiyeyi okur, sonra yeni bakiyeyi yazar. İkisi de bakiyeyi aynı anda okursa hesapta ne kalır, ne kalmalıydı?

> **Cevap (derste verildi):** İkisi de 1000 okur. Alice 1000 − 100 = 900 yazar; Bob kendi okuduğu değerden 1000 − 50 = 950 yazar ve Alice'in yazdığının üzerine yazar. Hesapta 950 TL kalır; doğrusu 1000 − 150 = 850 TL'dir. Bu bir race condition'dır; `withdraw` metodu `synchronized` yapılınca sonuç her seferinde 850 olur.

**Soru 4** (derste sözlü, 01:06:13–01:06:52): 1000 TL'lik hesaba thread havuzu üzerinden 100 kez 1 TL yatırılıp 50 kez 1 TL çekiliyor (her işlem ayrı thread). Beklenen sonuç nedir ve `synchronized` yokken neden farklı sonuçlar çıkar?

> **Cevap (derste verildi):** Beklenen sonuç 1000 + 100 − 50 = 1050'dir. `synchronized` yokken birçok thread bakiyeyi aynı anda okuyup kendi hesapladığı değeri yazdığı için güncellemeler kaybolur; derste 1000, 1001, 1002 ve 1000'in altında değerler görüldü. Metotlar `synchronized` yapılınca sonuç her çalıştırmada 1050 oldu.

**Soru 5** (derste sözlü, 01:12:37): `Vector` ile `ArrayList` ve `Hashtable` ile `HashMap` arasındaki fark nedir? Hangisi ne zaman kullanılır?

> **Cevap (derste verildi):** `Vector` ve `Hashtable`'ın bütün metotları `synchronized`'dır, yani thread safe'tir; `ArrayList` ve `HashMap` değildir. Senkronizasyon kilitleme yaptığı için `Vector` ve `Hashtable` daha yavaştır. Race condition olasılığı varsa (çok thread'li erişim) `Vector`/`Hashtable`, yoksa `ArrayList`/`HashMap` kullanılır.

## Dersin Toparlaması

Bu derste çok çekirdekli işlemcilerde bir işin thread'lere bölünerek paralel çalıştırılması ele alındı. Paralelleştirmenin bedava olmadığı, bölme ve birleştirme maliyetinin hesaba katılması gerektiği vurgulandı. Java'da bir görevi ayrı thread'de çalıştırmak için kod `Runnable` arayüzünü gerçekleyen sınıfın `run` metoduna yazılır, bu nesneden bir `Thread` oluşturulur ve thread `start` ile başlatılır. `run` doğrudan çağrılırsa program seri çalışır. Futbol taraftarı örneği bu farkı gösterdi. Thread beklemesi gerektiğinde busy waiting yerine `Thread.sleep` kullanılır ve `InterruptedException` yakalanır.

Çok sayıda thread gerektiğinde `ExecutorService` ve `Executors.newFixedThreadPool` / `newCachedThreadPool` ile thread havuzları kurulur. `execute` ve `shutdown` görevlerin bitmesini beklemez; bitiş `isTerminated` ile anlaşılır. Ortak veriye eş zamanlı erişim race condition'a yol açar. Banka örneğinde bunun para kaybına nasıl dönüştüğü görüldü; `synchronized` metotlar bu sorunu çözer ama yavaşlatır. Aynı ilke `Vector`/`Hashtable` ile `ArrayList`/`HashMap` arasındaki farkın temelidir. Sonraki derste grafik kullanıcı arayüzlerine (GUI) geçileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
