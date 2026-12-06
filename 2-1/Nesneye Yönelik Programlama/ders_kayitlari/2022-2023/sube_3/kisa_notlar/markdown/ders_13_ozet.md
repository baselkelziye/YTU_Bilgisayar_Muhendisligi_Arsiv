# Ders 13 Çalışma Özeti

## Genel Konular

- Multitasking, process ve multithreading kavramları
  - Slayt (ekrandan, 00:20:00): "Multitasking is the ability to have more than one program working at the same time"; günümüz CPU'ları çok çekirdeklidir; her çekirdek mimariye göre bir ya da daha çok görevi (process) yürütür; bir process bazen paralel çalışan iş parçacıklarına (thread), yani eş zamanlı çalışan alt süreçlere (sub-process) bölünebilir; yeterli donanım (çekirdek) varsa işin tamamlanma süresi belirgin biçimde düşer.
  - Concurrent (eş zamanlı) çalışma: biri çalışırken diğeri de çalışır, işlemler aynı anda yürür.
  - Yalnız tek çekirdekte çalışacak biçimde yazılan bir program diğer çekirdekleri boşta bırakabilir. Problem paralelleştirilebiliyorsa iş yükü çekirdeklere dağıtılabilir; ama her problem paralelleştirilemez.
  - Paralelleştirmenin de bir maliyeti vardır: işi parçalara bölmek, thread'leri oluşturmak ve parçaların sonuçlarını yeniden birleştirmek zaman alır. Seri hâlde 10 saniye süren bir iş 10 çekirdekte 10 parçaya bölündü diye 1 saniyede bitmez; birleştirme kötü kurgulanırsa paralel sürüm seri sürümden bile uzun sürebilir.
- Thread'in yaşam döngüsü
  - Thread'e dönüşecek sınıf `Runnable` olmalıdır. Thread'leri bir zamanlayıcı (scheduler) yönetir: zaman zaman durdurur, uyutur, çalıştırır.
  - Thread başka bir thread'in çıktısını, ağdan gelecek veriyi ya da kullanıcı girdisini beklerken bloklanabilir; sonra yeniden çalışır duruma geçer. İşi bitince sonlandırılır (terminate).
- Thread nasıl beklemeli? (busy waiting yerine sleep)
  - Slayt (ekrandan, 00:25:00): Bir thread bir engel yüzünden işine devam edemiyorsa engel kalkana kadar beklemelidir (engel: ağdan, başka bir thread'den ya da kullanıcıdan gelecek bilgi). "Busy waiting", yani 10.000 kez boş döngü çevirmek gibi anlamsız komutlar yürütmek yapılmamalıdır.
  - Busy waiting işlemci gücünü boşa tüketir ve koşul döngünün ortasında sağlansa bile döngü bitene kadar fazladan beklenir.
  - Java'da bunun yerine `Thread.sleep(...)` kullanılır; uyuyan thread kaynak tüketmez. Uyutulan thread düzgün uyandırılamayabileceği için çağrı `try`–`catch` içine alınır ve `InterruptedException` (checked) yakalanır.
- Ayrı bir thread'de görev çalıştırma yöntemi
  - Slayt (ekrandan, 00:30:00): (1) Görevin kodunu `Runnable` arayüzünü gerçekleyen bir sınıfın `run` metoduna koy; (2) bu sınıftan bir nesne oluştur; (3) bu `Runnable` nesneden bir `Thread` nesnesi oluştur; (4) thread'i `Thread.start` ile başlat (`run` metodunu doğrudan çağırma).
  - Kendi thread'ini `Thread` sınıfından kalıtımla yazma; yoksa Java'daki tek kalıtım hakkını boşa harcarsın.
  - `run` metodunun adı sabittir (main gibi). `Runnable` gerçeklenmezse yazılan `run` sıradan bir metottan farksızdır.
- Futbol maçı örneği: `SoccerFan`, `Refree`, `MatchV2`, `MatchWithoutTempThread`
  - `SoccerFan implements Runnable`: `STEPS = 10`, `DELAY = 1000` sabitleri, takım adı ve tezahürat alanları; `run` içinde 10 kez "takım tezahürat" yazdırılır ve her seferinde `Thread.sleep(generator.nextInt(DELAY))` ile rastgele süre uyunur (ekrandan, 00:35:00).
  - `Refree`, `SoccerFan`'dan kalıtımla türetilir; takım adı olarak boş dizge verir. Böylece `run` metodunu ve paralel çalışabilme özelliğini miras alır.
  - `start()` ile başlatılınca taraftarların tezahüratları karışık sırayla ekrana gelir; her çalıştırmada sıra farklıdır (rastgelelik ve paralellik).
  - `run()` doğrudan çağrılınca (ekrandan, 00:40:00) önce bir taraftarın 10 tezahüratı, sonra diğerinin 10 tezahüratı gelir: iş seri çalışır.
  - Thread değişkeni yeniden kullanılabilir, her biri için ayrı değişken tanımlanabilir ya da değişkene hiç atamadan `new Thread(new SoccerFan(...)).start();` yazılabilir; bu son biçim kütüphanelerde sık görülür.
- Thread havuzları (thread pools)
  - Slayt (ekrandan, 00:45:00): Az sayıda görevi ayrı thread'lerde çalıştırmak kabul edilebilir; çok sayıda thread gerekiyorsa havuz kullanılır.
  - `java.util.concurrent.Executor`: `execute(Runnable object)` verilen görevi çalıştırır. `ExecutorService` bu arayüzden türetilmiştir.
  - `ExecutorService` metotları: `shutdown()` (çalışan görevlerin güvenli biçimde bitmesine izin verir, yeni görev kabul edilmez), `shutdownNow()` (devam eden görevleri keser, liste döndürür), `isShutdown()` (kapatma komutu verildi mi), `isTerminated()` (bütün görevler bitti mi).
  - `java.util.concurrent.Executors` (ekrandan, 00:50:00): `newFixedThreadPool(nThreads)` sabit sayıda thread'i yeniden kullanan havuz; `newCachedThreadPool()` gerektikçe yeni thread açan, boşta kalan eski thread'leri yeniden kullanan, boyutu sabit olmayan havuz.
  - `MatchWithPoolVerbose` örneği (ekrandan, 00:55:00): görevler `pool.execute(...)` ile havuza verilir, `pool.shutdown()` çağrılır, `while(!pool.isTerminated());` ile bütün görevlerin bitmesi beklenir, süre `System.currentTimeMillis()` farkıyla ölçülür. Araya konan 1–12 numaralı yazdırmalar, `execute` ve `shutdown` satırlarının görevlerin bitmesini beklemediğini, 11 ve 12'nin ise tezahüratlar bittikten sonra yazıldığını gösterir.
- Exception'lar ve thread'ler
  - `run` içinde `sleep` kaynaklı `InterruptedException` dışında, metodun akışından gelen başka exception'lar da çıkabilir; bunlar için kendi exception sınıfı yazılıp `try`–`catch` içinde ele alınabilir.
- Race condition ve `synchronized`
  - Paralel çalışan thread'ler aynı kaynağa okuma ve yazma için erişmek isteyince, bir thread veriyi istediği gibi almadan önce diğeri değiştirmiş olabilir; buna race condition denir. Konu işletim sistemleri dersinde semaforlarla daha ayrıntılı görülür.
  - Banka örneği: ortak hesapta 1000 TL varken iki kullanıcı aynı anda bakiyeyi 1000 olarak okur; biri 100, diğeri 50 çeker; ikincinin yazdığı 950 birincinin yazdığı 900'ün üzerine yazılır. 850 olması gereken bakiye 950 kalır.
  - `Account` sınıfında `withdraw` ve `deposit`, bakiyeyi okur, `possibleDelay()` ile 5 ms uyur (disk/ağ gecikmesi benzetimi), sonra yeni bakiyeyi yazar. `AccountDepositer` ve `AccountWithdrawer` `Runnable`'dır ve `run` içinde bu metotları çağırır (ekrandan, 01:05:00).
  - Thread havuzuyla 100 kez 1 TL yatırılıp 50 kez 1 TL çekilince 1050 beklenirken her çalıştırmada farklı (1000, 1001, 1002, 999 gibi) sonuçlar çıkar.
  - Metotlar `synchronized` yapılınca (ekrandan, 01:10:00) bir thread metodu yürütürken diğerleri bekler (kilit); sonuç her çalıştırmada 1050 ve 850 olur. Bu çalışma biçimine thread safe denir.
- Veri yapıları ve thread güvenliği
  - Slayt (ekrandan, 01:00:00): Bazı veri yapıları thread safe, yani synchronized'dır: `Vector<E>` ve `Hashtable<K,V>`. Multithreading kullanılacaksa bunlar tercih edilir.
  - `Vector`, `ArrayList`'in; `Hashtable`, `HashMap`'in thread safe hâlidir; metotlarının hepsi synchronized'dır. Bu yüzden daha yavaştırlar; race condition olasılığı yoksa `ArrayList` ve `HashMap` kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Thread `start()` ile başlatılır, `run()` ile değil
  - Bütün iş `run` metoduna yazılır ama çağrılan `start` metodudur; `start`, parametre olarak verilen `Runnable` nesnenin `run` metodunu yeni bir thread'de bizim adımıza çağırır. `run` doğrudan çağrılırsa program seri çalışır. Hoca bunun çok sık yapılan bir hata olduğunu birkaç kez tekrarladı.
- Sınıf `Runnable` arayüzünü gerçeklemeli
  - Thread olarak çalışacak sınıf `implements Runnable` olmalıdır; `Thread`'den kalıtım tek kalıtım hakkını harcar.
- Paralelleştirme bedava değildir
  - Bölme, thread oluşturma ve sonuçları birleştirme maliyeti hesaba katılmalı; problem doğru seçilmezse paralel sürüm daha yavaş olabilir.
- Çok thread varsa havuz kullan
  - Birkaç thread elle başlatılabilir; döngü içinde çok sayıda thread gerekiyorsa thread havuzu kullanılır.
- Ortak veriye erişen metotlar `synchronized` olmalı
  - Bankacılık gibi sistemlerde küçük tutarsızlıklar bile milyonlarca müşteride büyük kayba dönüşür. `synchronized` kilitleme yaptığı için yavaşlatır; bu yüzden gerekmiyorsa kullanılmaz.
- `Vector`–`ArrayList` ve `Hashtable`–`HashMap` farkı
  - Farkı sorulduğunda akla thread güvenliği (synchronized metotlar) gelmelidir.

## Kısa Tekrar Notları

- Multitasking: birden fazla programın aynı anda çalışması. Thread: bir process'in eş zamanlı çalışan alt parçası.
- Paralel sürümün süresi = parçaların süresi + bölme ve birleştirme maliyeti.
- Busy waiting yerine `Thread.sleep(ms)`; `InterruptedException` checked'tır, `try`–`catch` gerekir.
- Adımlar: `Runnable` gerçekle → `run` yaz → nesne oluştur → `new Thread(nesne)` → `start()`.
- `run()` doğrudan çağrılırsa thread açılmaz, kod seri çalışır.
- `Executor.execute(Runnable)`; `ExecutorService`: `shutdown`, `shutdownNow`, `isShutdown`, `isTerminated`.
- `Executors.newFixedThreadPool(n)`: sabit boyutlu; `Executors.newCachedThreadPool()`: boyutu sabit olmayan, boşta kalan thread'leri yeniden kullanan havuz.
- `execute` ve `shutdown` görevlerin bitmesini beklemez; bitişi `isTerminated()` ile anlarız.
- Race condition: aynı veriyi eş zamanlı okuyup yazan thread'lerin sonucu bozması.
- `synchronized` metot: aynı nesne üzerinde aynı anda yalnız bir thread çalıştırabilir (thread safe), ama daha yavaştır.
- `Vector` ve `Hashtable` thread safe; `ArrayList` ve `HashMap` değil.

## Detaylı Açıklamalar

- Neden thread?
  - Çok çekirdekli bir işlemcide tek thread'li bir program tek çekirdeği %100 kullanırken diğerlerini boşta bırakabilir. Problem bağımsız parçalara bölünebiliyorsa her parça ayrı bir thread'de çalışır, sonuçlar en sonda birleştirilir. Hoca GPU'da bir işi bin parçaya bölmeyi örnek verdi: parçalar paralel hesaplanır ama sonuçların birleştirilmesinin karmaşıklığı (complexity) yüksekse kazanç kaybolabilir.
  - Paralel programlamada thread'ler genellikle aynı işi yapacak biçimde kurgulanır (farklı iş yapıyorlarsa ayrı programlar gibidir). Aynı işi yaptıkları için çok büyük olasılıkla aynı kaynağa okuma ve yazma için erişirler; bu yüzden bazen sıraya girmeleri, beklemeleri gerekir.
- Busy waiting ile sleep farkı
  - Busy waiting'de örneğin bin adımlık boş bir sayma döngüsüyle beklenir. Bu, çekirdeğin işlem gücünü boşa tüketir. Ayrıca 3 saniyelik bir bekleme döngüsünün 1,5. saniyesinde beklenen koşul sağlansa bile döngü bitene kadar fazladan beklenir. Hoca webcam'e biri gelince yüz tanıma yapacak bir thread örneğini verdi: thread girdiyi beklerken boşa döngü çevirmemelidir. `Thread.sleep` ile uyuyan thread kaynak tüketmez.
- `SoccerFan` sınıfının kodu (ekrandan, 00:35:00)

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

  - Her taraftar 10 kez tezahürat yapar, her tezahürattan sonra 0 ile 999 ms arasında rastgele bir süre uyur; 10 tezahürattan sonra yorulup durur. `catch` bloğunda yalnız `printStackTrace()` çağrılır; hoca asıl yapılması gerekenin durumu programcının ele alması (handle etmesi) olduğunu söyledi.
- `MatchV2`: `run()` ile seri çalıştırma (ekrandan, 00:40:00)

  ```java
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

  - Konsolda önce GS'nin 10 satırı, sonra TS'nin, FB'nin ve BJK'nın 10'ar satırı art arda gelir; en sonda hakem uyarısı yazılır. `run` yerine `start` çağrılan sürümde (`Match`) satırlar karışık sırayla gelir ve her çalıştırmada son tezahüratı yapan taraftar değişir.
- Thread havuzu örneği `MatchWithPoolVerbose` (ekrandan, 00:55:00)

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

  - `execute` yalnız "çalış" komutunu verir, görevin bitmesini beklemez; bu yüzden 1–10 hızla yazılır, tezahüratlar arada akar. `shutdown` havuza yeni görev eklenmesini kapatır ama çalışan görevler sürer. 11 ve 12 ancak `isTerminated()` doğru olunca, yani bütün tezahüratlar bitince yazılır. `MatchWithFixedPool` aynı mantıktadır; tek fark havuzun en fazla thread sayısının sabitlenmesidir.
  - Ders sonrası not: Hoca ölçülen süreyi bir yerde "yarım saniye, 0,6 saniye" diye okudu, sonra ortalamanın 5 ile 6 arasında olduğunu söyledi. `end-begin` milisaniye cinsindendir; her taraftar 10 kez ortalama yaklaşık 0,5 s uyuduğu için süre büyük olasılıkla 5–6 saniye civarındadır (en fazla yaklaşık 10 s). Ajanın aynı kodla yaptığı bir denemede yaklaşık 6,3 s ölçüldü.
- Banka örneği ve `synchronized` (ekrandan, 01:05:00 ve 01:10:00)

  ```java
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
      // possibleDelay(): Thread.sleep(5) ile 5 ms bekler (try-catch içinde)
  }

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

  <!-- BELİRSİZ: possibleDelay, AccountWithdrawer ve BankSimulation sınıflarının kodu karelerde yok; yalnız altyazıdaki anlatımdan aktarıldı. -->

  - `synchronized` olmayan sürümde 1000 TL'lik hesaba havuz üzerinden 100 kez 1 TL yatırılıp 50 kez 1 TL çekilince sonuç 1000, 1001, 1002, 999 gibi değerler çıkar: birçok thread bakiyeyi aynı anda 1000 olarak okuyup 1001 yazar. İkinci simülasyonda (100 TL ve 50 TL çekme) 850 yerine 950 ya da 900 çıkar. `synchronized` eklenince sonuç her seferinde 1050 ve 850 olur. Bu davranış ajan tarafından aynı mantıktaki bir Java koduyla denendi: senkronize olmayan sürümde 1000 ve 950/900, senkronize sürümde her seferinde 1050 ve 850 elde edildi.
  - Ders sonrası not: Hoca toparlamada race condition olasılığı varsa "synchronized olan vektör ve ArrayList'i" kullanmak gerektiğini söyledi; slayta ve dersin önceki anlatımına göre doğrusu `Vector` ve `Hashtable`'dır (`ArrayList` synchronized değildir).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
