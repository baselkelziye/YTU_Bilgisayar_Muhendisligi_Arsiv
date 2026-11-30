# Ders 13 Çalışma Özeti

## Genel Konular

- `run()` metodunda istisnalar (ekrandan, 00:05:00)
  - Çok iş parçacıklı kod `run()` metodunda durur ve bu metodun imzası `Runnable` arayüzünde tanımlıdır. Bu yüzden imza değiştirilemez; `run()` metoduna `throws` eklenemez.
  - Denetlenmeyen (unchecked) bir istisnayı `run()` içinden fırlatmak kolaydır, imza değişikliği gerektirmez.
  - Denetlenen (checked) bir istisna fırlatabilen iş için slayttaki üç adım uygulanır: (1) iş, sıradan bir üye metotta kodlanır; (2) bu metot `throws SomeCheckedException` diye bildirilir; (3) metot `run()` içinden çağrılır ve `try/catch` ile uygun biçimde ele alınır.
- Yarış koşulu (race condition)
  - Gerçek çok iş parçacıklı uygulamalarda iki ya da daha fazla iş parçacığı aynı veriye (bir üye alan, bir veri yapısı) erişir. Her biri nesnenin durumunu değiştiren bir metot çağırırsa, erişim sırasına göre nesne bozuk bir duruma düşebilir.
  - Hoca bunu kalabalık bir odada dans etmeye benzetti: insanlar birbirine çarpar, birbirinin ayağına basar. İş parçacıkları da birbirinin "ayağına basabilir".
  - Paylaşılan veriye erişip onu değiştirme yarışı sırasında ortaya çıkan tutarsızlığa yarış koşulu denir.
- Banka hesabı örneği: sınıf diyagramı (ekrandan, 00:10:00)
  - `Account`: `- balance : double`; `+ Account(balance : double)`, `+ withdraw(amount : double)`, `+ deposit(amount : double)`, `+ getBalance() : double`, `- possibleDelay()`.
  - `AccountWithdrawer` ve `AccountDepositer`, `Runnable` arayüzünü gerçekler. İkisinde de `- account : Account`, `- amount : double` alanları, iki parametreli bir kurucu ve `+ run()` vardır. `run()` sırasıyla `account.withdraw(amount)` ve `account.deposit(amount)` çağırır. Her ikisinin `Account` ile 1-1 yönlü ilişkisi vardır.
  - `BankSimulation` sınıfı `main` metodunu içerir ve diğer sınıfları kullanır.
  - Veri sınıfı (`Account`) çok iş parçacıklı değildir; işlemler (para çekme, yatırma) çok iş parçacıklıdır.
- `withdraw` ve `deposit` metotlarının yapısı
  - Bakiye doğrudan değiştirilmez: önce bakiye okunup `double` türünde geçici bir yerel değişkene konur, sonra `possibleDelay()` çağrılır, sonra bakiye bu geçici değerden tutar çıkarılarak (ya da eklenerek) güncellenir.
  - `possibleDelay()` iş parçacığını yalnız 5 milisaniye uyutur. Gerçek bankacılık sistemlerinde hesap ve para transferi işlemleri ayrı servislerde/alt sistemlerde çalıştığı için ağ ve iletişim gecikmeleri olur; bu metot o gecikmeyi taklit eder.
- `BankSimulation` (birinci sürüm) (ekrandan, 00:15:00)
  - Bakiyesi 0 olan bir hesap oluşturulur, başlangıç bakiyesi yazdırılır, `Executors.newCachedThreadPool()` ile bir havuz oluşturulur.
  - Her biri 1 lira yatıran 100 `AccountDepositer` ve her biri 1 lira çeken 50 `AccountWithdrawer` havuza verilir. `executor.shutdown()` çağrılır, `while(!executor.isTerminated());` ile bütün işlerin bitmesi beklenir ve son bakiye yazdırılır.
  - Beklenen sonuç 50 liradır (sıra fark etmez). Senkronizasyon olmadan derste sonuç 0 lira çıktı.
- `BankSimulationV2`: iki iş parçacığının aynı anda para çekmesi (ekrandan, 00:20:00)
  - Bakiye 1000; bir iş parçacığı (alice) 100, diğeri (bob) 50 çeker. Doğru sonuç 850 olmalıdır.
  - Her iş parçacığının kendi yerel değişken ve parametre kopyası vardır, ama üye alanlar iş parçacıkları arasında paylaşılır. İkisi de `curBal` değerini 1000 okursa biri bakiyeyi $1000-100=900$, diğeri $1000-50=950$ yapar; sonuç hangisinin en son yazdığına göre 900 ya da 950 olur.
  - Derste birkaç kez çalıştırıldı: hep 900 ya da 950 çıktı, hiç 850 çıkmadı.
- Çözüm: `synchronized` anahtar sözcüğü
  - En basit yol, paylaşılan üyeye erişen metotları bulup `synchronized` ile işaretlemektir. Örnekte `withdraw` ve `deposit` paylaşılan `balance` alanını değiştirir, ikisi `synchronized` yapılır.
  - `nyp14b` ile `nyp14c` paketleri Eclipse'te karşılaştırıldı: tek fark `Account` sınıfındaki bu iki metoda eklenen `synchronized` sözcüğüdür. Diğer sınıflar yalnız paket adıyla farklıdır.
  - Senkronize sürümde birinci simülasyon 50, ikinci simülasyon 850 verir.
  - Senkronize sürüm biraz daha yavaştır, fark gözle fark edilir; ama doğrudur.
  - Daha ileri senkronizasyon ve yarıştan kaçınma teknikleri vardır, bu derste işlenmedi.
- Gecikme ve geçici değişken olmadan da yarış (ekrandan, 00:30:00)
  - Önce yalnız `possibleDelay()` kaldırıldı: sonuç bazen doğru, bazen yanlış çıktı.
  - `nyp14y` paketinde geçici değişken de kaldırıldı (`balance -= amount;` ve `balance += amount;`), `synchronized` yok. Yine bazen yanlış sonuç çıktı (ekranda bir çalıştırmada "After: 51.0").
  - Nedeni: her Java deyimi birden çok bayt kodu işlemine dönüşür. C gibi derlenen bir dilde de her satır birden çok makine komutuna çevrilir ve işletim sisteminin zamanlayıcısı bir iş parçacığını herhangi bir anda durdurabilir.
  - Geçici değişken ve gecikme yalnız sorunu ağırlaştırmak (görünür kılmak) için eklenmişti; kaldırılınca da senkronizasyon yoksa hata kaçınılmazdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- `run()` metodunun imzası değiştirilemez
  - Denetlenen istisna fırlatan kod doğrudan `run()` içine konamaz; ayrı bir üye metoda alınıp `run()` içinden `try/catch` ile çağrılmalıdır.
- Yarış koşulu, gerçek çok iş parçacıklı uygulamalarda kaçınılmazdır
  - Yerel bir bilgisayarda yarış görülmeyebilir, ama gerçek uygulamalarda mutlaka ortaya çıkar; önlenmesi zorunludur.
- Bazen doğru bazen yanlış çalışan kod
  - Böyle hataların kök nedenini bulmak çok zordur. Kod bazen doğru sonuç veriyorsa bu, doğru olduğunu göstermez; neden yarış koşuludur.
- Yerel değişkenler iş parçacığına özeldir, üye alanlar paylaşılır
  - Yarışın kaynağı paylaşılan üye alanlardır.
- Yerel geçici değişken kullanmamak yarışı çözmez
  - `balance -= amount` gibi tek satırlık bir deyim bile atomik değildir.

## Kısa Tekrar Notları

- `run()` imzası `Runnable`'dan gelir, `throws` eklenemez.
- Checked istisna: işi ayrı metoda al, `throws` bildir, `run()` içinde `try/catch` ile çağır.
- Unchecked istisna `run()` içinden doğrudan fırlatılabilir.
- Yarış koşulu: birden çok iş parçacığının paylaşılan veriyi aynı anda okuyup değiştirmesiyle oluşan tutarsızlık.
- Örnek: 100 kez +1, 50 kez -1 sonrası beklenen 50; senkronizasyonsuz sonuç rastgele (derste 0).
- Örnek: 1000'den 100 ve 50 çekme; doğru 850, senkronizasyonsuz 900 ya da 950.
- Çözüm: paylaşılan alanı değiştiren metotları `synchronized` yap.
- Bedel: biraz yavaşlama; kazanç: doğruluk.
- `balance -= amount` tek deyim olsa da birden çok bayt kodudur; zamanlayıcı araya girebilir.
- Havuz kullanımı: `newCachedThreadPool()`, `execute(task)`, `shutdown()`, `isTerminated()`.

## Detaylı Açıklamalar

- Ders, bir önceki derste görülen iş parçacığı oluşturma ve çalıştırma (tek tek ya da sabit/değişken boyutlu havuzlarda) konusunun devamıdır. İlk kısa bölüm istisnalarla ilgilidir. Java'da çok iş parçacıklı görev `run()` metoduna yazılır ve bu metodun imzası `Runnable` arayüzünde sabittir. Denetlenen (checked) istisnalar ya yakalanmak ya da metot imzasında `throws` ile bildirilmek zorunda olduğundan, `run()` içinde böyle bir istisna fırlatabilen kod yazılırsa istisna orada ele alınmalıdır. Slayttaki öneri: istisna fırlatabilen işi sıradan bir üye metoda taşımak, o metodu `throws SomeCheckedException` ile bildirmek ve `run()` içinden çağırırken `try/catch` kullanmaktır (ekrandan, 00:05:00). Hoca bunu bir ipucu olarak verdi, uygulamasını öğrencilere bıraktı.

- Yarış koşulunu göstermek için bir banka hesabı örneği kullanıldı. `Account` sınıfı bakiyeyi tutar; `AccountWithdrawer` ve `AccountDepositer` sınıfları `Runnable`'ı gerçekleyen görevlerdir ve hangi hesaptan ne kadar çekeceklerini (yatıracaklarını) kurucuda alırlar. `run()` metotları tek satırdır: `account.withdraw(amount)` ya da `account.deposit(amount)`. `withdraw` gerçek bir sistemi taklit etmek için önce bakiyeyi geçici bir `double` değişkene okur, sonra 5 ms gecikir, sonra bakiyeyi bu geçici değerden hesaplar. Bu "oku, bekle, yaz" düzeni, iki iş parçacığının aynı eski değeri okumasına fırsat verir.

- Birinci simülasyonda 100 yatırma ve 50 çekme görevi aynı havuza verilir:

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

  (ekrandan, 00:15:00) Beklenen son bakiye 50 iken derste 0 çıktı. Sınıf diyagramı ve bu `main` ekranda okunuyor; `Account` sınıfının tam kodu ise karelerde okunacak kadar görünmüyor. <!-- BELİRSİZ: Account sınıfının birebir kodu karelerde görünmüyor; yapısı altyazıdan ve sınıf diyagramından aktarıldı. -->

- `BankSimulationV2`'de durum iki iş parçacığına indirildi (ekrandan, 00:20:00). İki iş parçacığı da `withdraw` içine girip `curBal = getBalance()` ile 1000 değerini okur. Önce birinci iş parçacığı `balance = 1000 - 100 = 900` yazar; ikinci iş parçacığının yerel kopyası hâlâ 1000 olduğundan o da `balance = 1000 - 50 = 950` yazar ve birincinin güncellemesini ezer. Hangisinin son yazdığına göre sonuç 900 ya da 950 olur; doğru değer olan 850 hiç çıkmaz. Derste birkaç çalıştırmada 900 ve 950 görüldü.

- Çözüm olarak `withdraw` ve `deposit` metotlarına `synchronized` eklendi (`nyp14c`). Hoca, `nyp14b` ve `nyp14c` paketlerindeki sınıfları Eclipse'in karşılaştırma aracıyla yan yana koyarak tek farkın bu sözcük olduğunu gösterdi. Senkronize sürümde iki simülasyon da doğru sonuç (50 ve 850) verir; çalışma süresi gözle fark edilecek kadar uzar.

- Son olarak, sorunun yalnız yapay gecikmeden ya da geçici değişkenden kaynaklanmadığı gösterildi. Gecikme kaldırıldığında sonuç bazen doğru bazen yanlış çıktı. `nyp14y` paketinde metotlar `balance -= amount;` ve `balance += amount;` biçimine indirildi ve gecikme kaldırıldı; senkronizasyon olmadan bir çalıştırmada son bakiye 51 çıktı (ekrandan, 00:30:00). Bunun nedeni her Java deyiminin birden çok bayt kodu işlemine dönüşmesi ve zamanlayıcının iş parçacığını herhangi bir noktada durdurabilmesidir. Aynı durum makine koduna derlenen C gibi dillerde de geçerlidir.

> Ders sonrası not: Bu davranış ajan tarafından aynı yapıda (geçici değişken ve 5 ms gecikme) yazılmış bir Java programıyla denendi. Senkronizasyonsuz birinci simülasyon 0-2 arası değerler, ikinci simülasyon 950 verdi; `synchronized` ile sonuçlar 50 ve 850 oldu. Bu kod derste yazılmadı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
