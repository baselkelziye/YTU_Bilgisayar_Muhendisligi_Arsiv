# Ders 13 Genişletilmiş Notu: Çok İş Parçacıklı Programlamada İstisnalar, Yarış Koşulu ve synchronized

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersten Bağlantı
- 2. run() Metodunda İstisnalar
- 3. Yarış Koşulu Nedir?
- 4. Banka Hesabı Örneği
- 5. İki İş Parçacığının Aynı Anda Para Çekmesi
- 6. Çözüm: synchronized
- 7. Gecikme ve Geçici Değişken Olmadan da Yarış
- Örnek Sorular

## 1. Önceki Dersten Bağlantı

Bir önceki derste çok iş parçacıklı programlamaya giriş yapılmış; iş parçacıklarının tek tek nasıl oluşturulup çalıştırılacağı ve sabit boyutlu ya da değişken boyutlu bir havuzda (thread pool) nasıl çalıştırılacağı görülmüştü. O derste karşılaşılan tek istisna, uyutulan bir iş parçacığının uyandırılamamasıyla ilgili istisnaydı. Bu ders iki konuya ayrıldı: iş parçacıklarında başka istisnaların nasıl ele alınacağı ve iş parçacıklarının senkronize edilerek yarış koşullarının nasıl önleneceği. Hoca bunun dersin son haftası olduğunu, çok iş parçacıklı programlamanın son büyük konusunun senkronizasyon olduğunu belirtti.

## 2. run() Metodunda İstisnalar

Çok iş parçacıklı olarak çalışacak kod `run()` metoduna yazılır. `run()` metodunun imzası `Runnable` arayüzünde tanımlıdır; bu yüzden gerçekleyen sınıfta imza değiştirilemez. Bu genelde sorun çıkarmaz, ama bir ayrıntı önemlidir: denetlenen (checked) istisnalar ya yakalanmalı ya da metodun imzasında `throws` ile bildirilmelidir. `run()` imzasına `throws` eklenemeyeceği için, `run()` içine konan ve denetlenen istisna fırlatabilen kod o noktada ele alınmak zorundadır.

Slayttaki özet şöyledir (ekrandan, 00:05:00):

- `run()` metodundan denetlenmeyen (unchecked) bir istisna fırlatmak kolaydır.
- `run()` metodunun imzası, bir istisnanın fırlatılabileceğini bildirecek biçimde değiştirilemez.
- `run()` metodundan denetlenen bir istisna fırlatmak için:
  - İstisnayı fırlatabilen çok iş parçacıklı görev sıradan bir üye metotta kodlanır.
  - Bu metot `throws SomeCheckedException` diye bildirilir.
  - Bu metot `run()` içinden çağrılır ve `try/catch` uygun biçimde kullanılır.

Hoca bunu yalnız bir ipucu olarak verdi; nasıl uygulanacağını, istisnalar konusunda öğrenilen `try/catch` bilgisiyle öğrencilere bıraktı.

> **Ek bilgi (derste anlatılmadı):** Slaytta ikinci maddede "unchecked" yazıyor. Denetlenmeyen istisnaların zaten imzada bildirilmesi gerekmez; imza kısıtının asıl etkilediği tür denetlenen istisnalardır. Bir metodu geçersiz kılarken (override) üst türdeki imzada olmayan denetlenen bir istisna `throws` ile eklenemez; `Runnable.run()` hiçbir istisna bildirmediği için bu kural burada geçerlidir.

## 3. Yarış Koşulu Nedir?

Gerçek dünyadaki çok iş parçacıklı uygulamaların çoğunda iki ya da daha fazla iş parçacığı aynı veriye erişmek zorundadır. Bu veri bir üye alan da olabilir, bir veri yapısı da. İki iş parçacığı aynı nesneye erişiyor ve her biri o nesnenin durumunu değiştiren bir metot çağırıyorsa ne olur?

Hoca bunu çok kalabalık bir odada dans etmeye benzetti: insanlar birbirine çarpar ya da birbirinin ayağına basar. İş parçacıkları da birbirinin ayağına basabilir. Verinin hangi sırayla erişildiğine bağlı olarak nesne bozulabilir. Buna **yarış koşulu** (race condition) denir: iş parçacıkları paylaşılan veriye erişmek ve onu değiştirmek için yarışır, bu yarış sırasında tutarsızlıklar oluşabilir. Hoca böyle bir durumu oluşturmanın oldukça kolay olduğunu söyledi ve bir örnekle gösterdi.

## 4. Banka Hesabı Örneği

### 4.1 Sınıf diyagramı

Slayttaki sınıf diyagramı (ekrandan, 00:10:00):

| Sınıf | Alanlar | Metotlar |
|---|---|---|
| `«interface» Runnable` | | |
| `Account` | `- balance : double` | `+ Account(balance : double)`, `+ withdraw(amount : double)`, `+ deposit(amount : double)`, `+ getBalance() : double`, `- possibleDelay()` |
| `AccountWithdrawer` | `- account : Account`, `- amount : double` | `+ AccountWithdrawer(Account, double)`, `+ run()` |
| `AccountDepositer` | `- account : Account`, `- amount : double` | `+ AccountDepositer(Account, double)`, `+ run()` |
| `BankSimulation` | | `+ main(String[])` |

İlişkiler:

- `AccountWithdrawer` ve `AccountDepositer`, `Runnable` arayüzünü gerçekler (kesikli çizgi, boş üçgen).
- `AccountWithdrawer` → `Account` ve `AccountDepositer` → `Account` yönlü ilişkileri 1-1'dir.
- `AccountWithdrawer.run()` için not: `account.withdraw(amount)`; `AccountDepositer.run()` için not: `account.deposit(amount)`.
- `BankSimulation`, üç sınıfa kesikli çizgiyle bağlıdır (bağımlılık; onları `main` içinde kullanır).

Slaytta "Bu sınıf diyagramı yeterince açıklayıcı, ama kodu yazıp çalıştıralım" notu da vardır (ekrandan, 00:35:00).

### 4.2 Sınıfların görevi

`Account` bakiyesi olan bir banka hesabıdır. Kurucusu bakiyeyi başlatır; para çekmek için `withdraw`, yatırmak için `deposit`, bakiyeyi okumak için `getBalance` vardır. Hoca bir de `possibleDelay` adında özel bir metot ekledi. Bankacılık sistemlerinde hesaplar, para transferleri ve benzeri işlemler genelde ayrı servislerde ve alt sistemlerde gerçeklenir. Bu yüzden basit bir para çekme ya da yatırma işleminde bile ağ ve iletişim gecikmeleri olur; işlemler hemen değil, küçük bir gecikmeyle yürür. `possibleDelay` bu gerçeği taklit eder.

İki görev sınıfı vardır. `AccountWithdrawer` nesnesi bir hesaptan para çekmekten, `AccountDepositer` nesnesi bir hesaba para yatırmaktan sorumludur. Her görev hangi hesapla çalışacağını ve ne kadar tutar işleyeceğini bilmek zorundadır; bu bilgiler kurucuda verilir. Asıl iş `run()` metodundadır ve çok kısadır: `AccountWithdrawer` hesabın `withdraw` metodunu, `AccountDepositer` hesabın `deposit` metodunu çağırır. Hoca şunu vurguladı: veri sınıfı (`Account`) çok iş parçacıklı değildir, çok iş parçacıklı olan işlemlerdir (para çekme ve yatırma).

### 4.3 Account sınıfının ayrıntısı

Hoca kodu Eclipse'te açtı. `withdraw` metodu bakiyeden doğrudan tutarı düşmez; gerçek bir uygulamada olduğu gibi önce hesabın bakiyesi kontrol edilir. Bu bilgi `double` türünde geçici bir yerel değişkene konur. Sonra olası bir gecikme gerçekleşir. Ardından `balance` üye alanı, geçici değişkendeki bakiyeden çekilen tutar düşülerek hesaplanır. `deposit` de aynı biçimdedir: bakiye doğrudan artırılmaz, araya küçük bir gecikme konur. `possibleDelay` metodu iş parçacığını yalnızca 5 milisaniye uyutur.

<!-- BELİRSİZ: Account sınıfının birebir kodu karelerde okunacak kadar görünmüyor; yukarıdaki yapı altyazıdan ve slayttaki iş parçacığı çizimindeki `int curBal = getBalance(); // possible delay; balance = curBal - amt;` satırlarından aktarıldı. -->

Slayttaki çizimde `withdraw` metodunun gövdesi şu yapıdadır (ekrandan, 00:20:00):

```java
public void withdraw( int amt )
{
    int curBal = getBalance();
    // possible delay
    balance = curBal - amt;
}
```

> **Ek bilgi (derste anlatılmadı):** Slayttaki çizimde tür `int` olarak gösterilmiş; Eclipse'teki örnek sınıf diyagramına göre `double` kullanır. Mantık aynıdır: değer önce okunur, bir süre sonra okunan eski değerden hesaplanarak geri yazılır.

### 4.4 BankSimulation (birinci sürüm)

`nyp14b` paketindeki `BankSimulation` sınıfı (ekrandan, 00:15:00):

```java
package nyp14b;
import java.util.concurrent.*;
public class BankSimulation {
    public static void main(String[] args) {
        Account anAccount = new Account(0);
        System.out.println("Before: "+anAccount.getBalance());
        ExecutorService executor = Executors.newCachedThreadPool( );
        for( int i = 0; i < 100; i++ ) {
            AccountDepositer task=new AccountDepositer(anAccount,1);
            executor.execute(task);
        }
        for( int i = 0; i < 50; i++ ) {
            AccountWithdrawer task=new AccountWithdrawer(anAccount,1);
            executor.execute(task);

        }
        executor.shutdown();
        while( !executor.isTerminated() );
        System.out.println("After: "+anAccount.getBalance());
    }
}
```

Adımlar:

- Bakiyesi 0 olan yeni bir hesap oluşturulur ve işlemlerden önce bakiye yazdırılır.
- Değişken boyutlu bir havuz (`newCachedThreadPool`) oluşturulur.
- Her biri hesaba 1 lira yatıran 100 `AccountDepositer` görevi havuzda çalıştırılır.
- Her biri hesaptan 1 lira çeken 50 `AccountWithdrawer` görevi havuzda çalıştırılır.
- Havuza kapanma sinyali verilir (`shutdown`), bütün iş parçacıkları işini bitirene kadar beklenir (`isTerminated` döngüsü) ve son bakiye yazdırılır.

Yarış koşulu hiç bilinmiyormuş gibi düşünülürse beklenti şudur: 100 lira yatırılır, 50 lira çekilir, sonuçta hesapta 50 lira kalır. Yatırma ve çekmelerin sırası önemli değildir; sonunda 50 lira olmalıdır. Program çalıştırıldığında çok hızlı bitti ama işlemlerden önce de sonra da bakiye 0 lira çıktı. Hoca bunun nedeninin yarış koşulu olduğunu söyledi ve bunu daha basit bir örnekle açıkladı.

## 5. İki İş Parçacığının Aynı Anda Para Çekmesi

### 5.1 Slayttaki senaryo

Slaytın sorusu: "İki iş parçacığı aynı anda bir banka hesabından para çekmeye çalışırsa ne olabilir?" Slayttaki not: her iş parçacığının kendi yerel değişken ve parametre kopyası vardır, ama üye alanlar (fields) iş parçacıkları arasında paylaşılır (ekrandan, 00:20:00).

Hesapta 1000 lira vardır. alice adlı istemci bir `AccountWithdrawer` ile 100 lira, bob adlı istemci başka bir `AccountWithdrawer` ile 50 lira çeker. Toplam 150 lira çekilir, hesapta 850 lira kalmalıdır. Slaytta iş parçacıkları solucan gibi çizilmiştir.

### 5.2 Adım adım ne olur

- İki iş parçacığı da çalışmaya hazırdır. Hangisinin önce başlayacağı bilinmez; örneğin alice'in iş parçacığı önce başlasın.
- alice'in iş parçacığı `withdraw` metoduna girer ve `curBal = getBalance()` ile bakiyeyi okur. alice'in `curBal` kopyası 1000'dir.
- Bu sırada bob'un iş parçacığı da `withdraw` metoduna girer ve bakiyeyi okur. bob'un `curBal` kopyası da 1000'dir.
- alice çıkarma işlemini yapar ve `balance` üye alanını günceller: $1000 - 100 = 900$. Kontrol alice'in `run()` metoduna döner.
- Bu anda bakiye gerçekte 900'dür, ama bob'un yerel kopyası hâlâ 1000 göstermektedir.
- bob'un iş parçacığı 1000'den 50 çıkarır ve `balance` alanına yazar: $1000 - 50 = 950$.

Sonuç olarak bakiye 950 olur ve alice'in çektiği 100 lira kaybolur. Sıra tersine dönerse (önce bob yazar, sonra alice) bakiye 900 olur. Doğru değer olan 850'ye ulaşılmaz.

### 5.3 BankSimulationV2'nin çalıştırılması

`BankSimulationV2`, slayttaki senaryonun kodudur: bir görev 100, diğeri 50 çeker. Hoca programı birkaç kez çalıştırdı: sonuçlar 900, 950, 950, 950, 950, yine 900 oldu (ekranda bir çalıştırmanın çıktısı "Before: 1000.0", "After: 900.0" olarak görünüyor; ekrandan, 00:25:00). Doğru sonuç 850 olmalıdır; bunun olmaması yarış koşulundan kaynaklanır.

Hoca yerel bir bilgisayarda bazen yarışın gözlenmediği çok iş parçacıklı durumlar yakalanabileceğini, ama gerçek bir uygulamada yarış koşullarının kaçınılmaz olarak ortaya çıkacağını, bu yüzden mutlaka önlenmesi gerektiğini söyledi.

## 6. Çözüm: synchronized

### 6.1 Metotları senkronize etmek

Yarışları önlemenin en basit ve en kolay yolu, paylaşılan üyelere erişen metotları bulmak ve onları `synchronized` anahtar sözcüğüyle işaretlemektir. `nyp14b` paketindeki kaynak kod incelendiğinde `withdraw` ve `deposit` metotlarının paylaşılan `balance` alanıyla çalıştığı görülür. Bu iki metot `synchronized` olarak bildirilir; başka bir şey yapmaya gerek yoktur ve bu, yarış koşulunu önlemek için yeterlidir.

> **Ek bilgi (derste anlatılmadı):** Bir örnek metodu `synchronized` olduğunda, onu çağıran iş parçacığı o nesnenin kilidini (monitor) alır. Aynı nesnenin `synchronized` metotlarından birini başka bir iş parçacığı çalıştırıyorsa, yeni gelen iş parçacığı kilit bırakılana kadar bekler. Böylece "oku, bekle, yaz" dizisi bölünmeden tamamlanır. Bildirim biçimi örneğin `public synchronized void withdraw(double amount)` şeklindedir.

### 6.2 Paketlerin karşılaştırılması

Hoca `nyp14b` ve `nyp14c` paketlerindeki sınıfları Eclipse'in "Compare With > Each Other" aracıyla karşılaştırdı. `Account` sınıfında tek değişiklik, `withdraw` ve `deposit` metotlarına eklenen `synchronized` sözcüğüdür. `AccountDepositer`, `AccountWithdrawer`, `BankSimulation` ve `BankSimulationV2` sınıfları yalnız paket adıyla farklıdır, geri kalanı aynıdır (ekrandan, 00:25:00).

### 6.3 Sonuç ve bedeli

Senkronize sürümde birinci simülasyon çalıştırıldığında hesapta beklendiği gibi 50 lira kalır. Hoca önemli bir gözlemi işaret etti: doğru sürümün çalışma süresi senkronizasyon yüzünden biraz daha uzundur. Hatalı sürüm çalıştırıldığında başlangıç ve bitiş mesajları hemen arka arkaya gelir, birkaç milisaniye sürer. Senkronize sürümde ise saniyenin yarısı ya da üçte biri kadar bir gecikme gözle fark edilir. Yavaştır, ama doğrudur.

Yarış koşulundan kurtulmak için yapılması gereken tek şey, yarışa yol açabilecek bütün metotlara `synchronized` eklemektir. Daha ileri senkronizasyon ve yarıştan kaçınma teknikleri vardır, ama bu derste işlenmedi.

## 7. Gecikme ve Geçici Değişken Olmadan da Yarış

### 7.1 Gecikmenin kaldırılması

Hoca senkronizasyon olmadan yarışı başka yollarla engellemeyi denedi. Önce `possibleDelay` çağrısı kaldırıldı; `AccountDepositer` ve `AccountWithdrawer` aynı kaldı (karşılaştırma aracıyla gösterildi). Bu kez program bazen doğru sonucu verdi, bazen birkaç lira yanlış çıktı.

> **Hocanın vurgusu:** Bazen doğru bazen yanlış çalışan hataların izini sürmek gerçekten zordur. Bir şey bazen doğru, bazen yanlış çalışıyorsa kök nedeni bulmak çok güçtür. Burada nedeni biliyoruz: yarış koşulu.

### 7.2 Geçici değişkenin de kaldırılması

`nyp14y` paketinde geçici yerel değişken de kaldırıldı. Metotlar doğrudan şu deyimlere indirildi; gecikme yoktur, `synchronized` de yoktur:

```java
balance -= amount;   // withdraw
balance += amount;   // deposit
```

`AccountDepositer`, `AccountWithdrawer` ve `BankSimulation` değiştirilmedi. Birinci simülasyon çalıştırıldığında sonuç yine yanlış çıktı; bir çalıştırmada ekranda "Before: 0.0", "After: 51.0" görünüyor (ekrandan, 00:30:00). Bazı çalıştırmalarda sonuç doğru, bazılarında yanlıştı.

### 7.3 Neden?

Hiçbir yerel geçici değişken kullanılmamasına rağmen çıktı yanlıştır, çünkü her Java deyimi birden çok bayt kodu işlemine dönüşür. Java yorumlanan değil de C gibi makine koduna derlenen bir dil olsaydı da sorun yine ortaya çıkabilirdi: her satır birden çok makine komutuna çevrilir ve işletim sisteminin zamanlayıcısı herhangi bir iş parçacığını herhangi bir anda durdurabilir. Bu yüzden yarış koşulları kaçınılmazdır.

Geçici yerel değişkenin ve birkaç milisaniyelik gecikmenin eklenmesi, durumu ağırlaştırmak (yarışı daha sık ve görünür kılmak) içindi. Bu ek engeller kaldırılsa bile senkronizasyon yapılmazsa hatalar alınır. Senkronizasyon, çok iş parçacıklı görevlerin gerçek ve somut bir gereksinimidir.

> **Ek bilgi (derste anlatılmadı):** `balance -= amount` deyimi kabaca üç adımda yürür: alanın değerini okumak, yeni değeri hesaplamak ve sonucu alana yazmak. İki iş parçacığı okuma ile yazma arasında araya girerse, geçici değişkenli sürümdeki "kayıp güncelleme" aynen yaşanır. Bu yüzden bu tür bileşik işlemler atomik değildir.

> **Ders sonrası not:** Örneğin davranışı, derstekiyle aynı yapıda (geçici değişken ve 5 ms gecikme) ajan tarafından yazılan bir Java programıyla denendi. Senkronizasyon olmadan birinci simülasyon 0, 1, 2 gibi değerler, ikinci simülasyon 950 verdi; `withdraw` ve `deposit` senkronize edilince sonuçlar her seferinde 50 ve 850 oldu. Bu test kodu derste yazılmadı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:10): Bakiyesi 0 olan bir hesaba, her biri 1 lira yatıran 100 `AccountDepositer` görevi ve her biri 1 lira çeken 50 `AccountWithdrawer` görevi aynı havuzda çalıştırılıyor (kod Bölüm 4.4'te). `main` metodunun çıktısında ne beklenir?

> **Çözüm:** Mantıksal olarak sıra önemli değildir; $0 + 100 \cdot 1 - 50 \cdot 1 = 50$ lira kalmalıdır. Ancak `withdraw` ve `deposit` senkronize değilse yarış koşulu yüzünden sonuç öngörülemez; derste 0 lira çıktı. İki metot `synchronized` yapılınca sonuç 50 olur.

**Soru 2** (ekrandan, 00:20:00): İki iş parçacığı aynı anda bir banka hesabından para çekmeye çalışırsa ne olabilir? Bakiye 1000; bir iş parçacığı `acct.withdraw(100)`, diğeri `acct.withdraw(50)` çağırıyor. `withdraw` gövdesi `int curBal = getBalance(); // possible delay; balance = curBal - amt;` biçimindedir.

> **Çözüm:** Her iş parçacığının `curBal` kopyası kendine aittir, `balance` alanı ise paylaşılır. İkisi de 1000 okursa biri $1000-100=900$, diğeri $1000-50=950$ yazar; son yazan kazanır ve sonuç 900 ya da 950 olur. Doğru değer 850'dir. Çözüm, `withdraw` metodunu `synchronized` yapmaktır.

## Dersin Toparlaması

Bu derste çok iş parçacıklı programlamanın iki tamamlayıcı konusu işlendi. İlki, imzası `Runnable` arayüzünde sabit olan `run()` metodunda denetlenen istisnaların nasıl ele alınacağıydı: iş ayrı bir üye metoda alınır, `throws` ile bildirilir ve `run()` içinde `try/catch` ile çağrılır. İkincisi ve asıl konu yarış koşuluydu. Banka hesabı örneğinde paylaşılan `balance` alanını okuyup değiştiren iş parçacıkları birbirinin güncellemesini ezdi; 100 yatırma ve 50 çekme sonrasında 50 yerine 0, 1000'den 100 ve 50 çekme sonrasında 850 yerine 900 ya da 950 elde edildi.

Paylaşılan veriyi değiştiren metotların `synchronized` yapılması sorunu çözdü; bunun bedeli biraz daha uzun çalışma süresidir. Son olarak, yapay gecikme ve geçici değişken kaldırılsa bile `balance -= amount` gibi tek bir deyimin birden çok bayt koduna dönüştüğü ve zamanlayıcının araya girebildiği için yarışın sürdüğü gösterildi. Hoca bu konuyla dersin konularını tamamladı; daha ileri senkronizasyon teknikleri bu dersin kapsamında değildir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
