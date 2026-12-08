# Ders 9 Lab Genişletilmiş Notu: Unix'te Süreç Yönetimi ve Süreçler Arası İletişim: fork, exec, exit, wait, Pipe, FIFO ve Sinyaller

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulamanın Kapsamı
- 2. Süreç Nedir?
- 3. Süreç Kontrol Bloğu ve Unix'te Bir Sürecin Görünümü
- 4. Süreç Oluşturma: fork()
- 5. Süreçleri Farklılaştırma: Kaynak Kod ve exec()
- 6. Süreç Sonlandırma: exit(), atexit() ve return
- 7. Zombi Süreç ve wait() ile Eşzamanlama
- 8. Süreçler Arası İletişime (IPC) Giriş
- 9. Pipe ve FIFO
- 10. Sinyaller
- 11. Örnek Sorular
- Dersin Toparlaması

## 1. Uygulamanın Kapsamı

Bu oturum, dersin uygulama (lab) saatidir. Bir saatlik sürede uygulama slaytlarının birinci bölümü, yani Unix'te süreç yönetimi işlendi: süreç nedir, nasıl yaratılır, nasıl değiştirilir, nasıl durdurulur ve süreçler birbiriyle nasıl haberleşir. Slaytlar ve örnek kodlar (fork, exec, atexit, wait, pipe, FIFO, sinyal örnekleri) bu konuları sırayla izler; her konu bir slayt ve çoğunlukla bir C örneğiyle anlatıldı.

## 2. Süreç Nedir?

Süreç (process), bir programın belleğe yazılıp yürütülmeye başladıktan sonraki andaki hâlidir. Program ile süreç arasındaki fark buradadır: Program yalnızca bir koddan, alt alta yazılmış komutlardan ibarettir. Programı yürütmeye başladığımızda o artık bir süreç olur ve kodun yanında çalışma anına ait başka şeyler de taşır.

Bir süreç şu parçalardan oluşur:

- **Kod:** Komutların alt alta yazıldığı, sürecin kendisine ait kod.
- **Veri:** Sürecin kendi verisi ya da işletim sisteminden alıp üzerinde çalışacağı veri.
- **Kaynaklar:** Sürecin isteyeceği çeşitli kaynaklar; örneğin standart giriş.
- **İstekler:** İşletim sisteminden yaptığı istekler. Bunlar da sürecin parçası sayılır.

## 3. Süreç Kontrol Bloğu ve Unix'te Bir Sürecin Görünümü

### 3.1 Süreç tablosu ve süreç tanımlayıcısı

İşletim sistemi bütün süreçleri sürekli takip eder. Bunun için süreçlerin bulunduğu bir tablo (liste) vardır. Bu listenin elemanlarına **süreç tanımlayıcısı** (process descriptor) denir; aynı yapı **süreç kontrol bloğu** (process control block, PCB) olarak da bilinir. Tanımlayıcıları bir işaretçi dizisi gibi düşünebiliriz: dizinin her elemanı bir sürecin bilgilerini gösterir. Bu bilgiler şunlardır:

- **Durum (state):** Sürecin yeni başlamış (new), hazır (ready), çalışıyor (running), bekliyor (waiting) ya da sonlanmış (terminated) olduğu.
- **Süreç kimliği (PID):** Her sürece verilen tekil numara.
- **Program sayacı:** Bir sonraki komutun adresi.
- **Yazmaçlar (register'lar).**
- **Dosyalar:** Sürecin kullandığı, üzerinde değişiklik yaptığı ya da yapacağı dosyalar.

> **Ders sonrası not:** Anlatımda bir yerde "program control blok" dendi; doğru adı "process control block"tur (süreç kontrol bloğu).

### 3.2 Unix'te tek bir süreç (ekrandan, 00:15:00)

Slayttaki "Single process in Unix (consolidated view)" çiziminde bir süreç iki sütun kutuyla gösterilir. Sol sütunda current dir, arguments, environment (variables), signal table ve file descriptors; sağ sütunda code ve data kutuları vardır. Slayttaki önemli özellikler listesi:

- code
- data
- current directory
- argument list
- environment list
- responses to signals
- list of open files

Yani bir süreç için şunlar tutulur: çalışma dizini nerededir, hangi argümanları almıştır, değişkenleri nelerdir, hangi sinyalleri alacak ya da yok sayacaktır (bunlar sinyal tablosunu oluşturur), hangi dosyaları açmıştır, hangi kodu yürütmektedir ve hangi veriyi kullanmaktadır.

### 3.3 Örnek: ls -l

Kabukta `ls -l` ile bir kullanıcının ev dizininin altında ne olduğuna bakmak istediğimizi düşünelim. Komutu yürüttüğümüzde bu bir süreç hâline gelir ve ona bir süreç kimliği verilir (örnekte 1234 gibi bir sayı). Bu sürecin parçaları şöyledir:

- **Çalışma dizini:** Komutun nereden çalıştırıldığı.
- **Argüman listesi:** `ls`, `-l` ve verilen yol gibi argümanlar.
- **Değişken listesi:** Örneğin kullanıcı kimliği, yol (path) değişkeni.
- **Sinyal tepkileri:** Bazı sinyaller için varsayılan (default) davranış, bazıları için yok sayma (ignore).
- **Açık dosyalar:** Standart giriş, standart çıkış ve standart hata.
- **Kod:** `/bin` klasörünün altındaki `ls` programının kodu.
- **Veri:** Sürecin kullanacağı veri.

<!-- BELİRSİZ: ls -l örneğinin slaytı karelerde yok; PID ve dizin adları altyazıdan, tam değerler doğrulanamadı. -->

## 4. Süreç Oluşturma: fork()

### 4.1 İşletim sistemi yeni süreci nasıl kurar?

Yeni bir süreç yaratmak isteyen de bir süreçtir; kullanıcının kabuğu da bir süreçtir. Bir sürecin aynısını, kopyasını yaratmak için `fork`, başka bir programı çalıştırmak için `exec` sistem çağrıları kullanılır. Bu çağrılar geldiğinde işletim sistemi şunları yapar:

1. Süreç tablosunda boş bir yuva (empty slot) bulur.
2. Yeni süreç için bir süreç tanımlayıcısı oluşturur ve o yuvaya yazar.
3. Kodu diskten okur.
4. Program bu şekilde başlar.

### 4.2 fork() ne yapar?

Kodun bir yerinde `fork()` çağrıldığında yeni bir süreç oluşur. Bu yeni sürecin kendine ait tekil bir süreç kimliği vardır, ama geri kalan her şey çağıran süreçle aynıdır: dizin, argümanlar, değişkenler, sinyaller, dosyalar, hatta kod. Yani `fork`, aynısından bir tane daha oluşturur. Çağıran sürece **parent**, oluşan yeni sürece **child** denir.

Child, kodu baştan değil, `fork` çağrısından sonraki satırdan itibaren çalıştırmaya başlar. Bunu ilk örnek iyi gösterir: Parent önce "message before fork" yazar; burada bir sorun yoktur, bu `printf` yalnız bir kez çalışır. Sonra sıra `fork`'a gelir ve bir child yaratılır. Bundan sonra parent bir sonraki mesajı yazar, child da aynı mesajı yazar. Bu yüzden ekranda "message after fork" iki kez görünür.

<!-- BELİRSİZ: ilk fork örneğinin kodu ve çıktısı karelerde yok; mesaj metinleri altyazıdan. -->

### 4.3 fork() dönüş değeri

Anlatımın başında child'ın PID'sinin sıfır göründüğü söylendi; hoca bunu sonra düzeltti. Doğrusu şudur: `fork` bir PID değeri döndürür. Parent'ta bu değer oluşan child'ın PID'sidir ve sıfırdan büyüktür. Child'da ise `fork`'tan dönen değer sıfırdır. Child kendi PID'sini `getpid()` ile öğrenir.

> **Ders sonrası not:** Hoca, `fork`'un child'da 0 döndürmesini "child'ın henüz bir çocuğu olmadığı için" diye açıkladı. Bu açıklama doğru değildir. `fork` tanımı gereği child'a 0, parent'a child'ın PID'sini döndürür; süreç oluşturulamazsa parent'a -1 döner. Child'ın kendi çocuğu olup olmamasıyla ilgisi yoktur.

VS Code'da açılan örnekte (Ex_2_fork2.c, ekrandan, 00:20:00) kod şöyle başlar:

```c
#include <stdio.h>
#include <unistd.h>

int main ( void ) {

    int forkResult;

    printf("process id : %i\n",getpid());
    forkResult = fork();
    /* 10. satır: süreç kimliğini ve forkResult değerini basan printf */

    return 0;
}
```

<!-- BELİRSİZ: 10. satır karede kısmen görünüyor (`... : %i - result : %d\n",getpid(), forkResult);`); başı kapalı. Çalıştırma çıktısı karelerde yok. -->

Anlatıma göre programın akışı şöyledir: Önce `getpid()` parent'ın süreç kimliğini basar. Sonra `fork` sonucu alınır; parent'ta bu sonuç child'ın süreç kimliğidir. Child çalışmaya başladığı anda (yani `fork`'tan sonraki satırda) onun için `forkResult` sıfırdır ve oradan itibaren yürümeye devam eder. Böylece iki süreç tamamen aynı kodu, yarıdan itibaren yeniden çalıştırıyor gibidir.

## 5. Süreçleri Farklılaştırma: Kaynak Kod ve exec()

### 5.1 Kaynak kodla farklılaştırma (ekrandan, 00:25:00)

İki sürecin aynı şeyi yapması çoğu zaman istenmez. Peki bunları birbirinden farklı kodlara nasıl dönüştürebiliriz? Child'da `fork` sıfır döndürdüğü için şöyle bir dallanma yazılabilir: `fork`'un dönüş değeri sıfırsa child'dayızdır ve child'ın kodu çalışır; sıfır değilse parent'tayızdır ve parent'ın kendine ait kodu çalışır. Slayttaki örnek (Ex_3_fork3.c):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

int main ( void ) {

    printf("(%i) Parent does something...\n", getpid());

    if(fork()) {   // Parent
        printf("(%i) Parent do completely different stuff\n",getpid());
    } else {       // Child
        printf("(%i) Child can do some stuff\n",getpid());
    }

    exit(0);
}
```

Slayttaki terminal çıktısı:

```text
$ ./Fork3
(2767) Parent does something...
(2767) Parent do completely different stuff
$ (2768) Child can do some stuff
```

`if(fork())` ifadesinde `fork` pozitif bir değer döndürürse koşul doğrudur ve parent dalı çalışır: parent önce bir şeyler yapmış, sonra `fork`'u çağırmış ve "şu anda başka bir iş yapıyorum" demiştir. Parent'ın PID'si her iki satırda da aynıdır (2767). `fork` pozitif değilse, yani sıfırsa child'dayızdır ve child kendi işini yapar (PID 2768). Child'ın satırı kabuk istemi geldikten sonra basılmıştır; parent bittiği için kabuk istemi önce görünmüş, child biraz sonra yazmıştır.

Bu kod ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı; uyarı vermedi ve slayttaki gibi önce parent'ın iki satırını, sonra child'ın satırını bastı.

> **Ek bilgi (derste anlatılmadı):** Bu program çıktısı bir dosyaya ya da başka bir programa yönlendirilirse "Parent does something..." satırı iki kez görünebilir. Çünkü çıktı terminale değil de boruya giderken `printf` tamponlanır ve `fork` tamponu da kopyalar. `fork`'tan önce `fflush(stdout)` çağırmak bunu önler.

### 5.2 Birden çok fork ile alıştırma

Sonraki örnekte iç içe `fork` çağrılarıyla birden fazla çocuk oluşturuluyor ve her süreç belirli sayılar basıyor. Hoca akışı adım adım izledi:

- Başta yalnız parent vardır. Parent `fork` çağırır ve bir çocuk oluşur. Parent'ta dönüş değeri sıfırdan büyük olduğu için sıfırdan büyük dalına girer, sıfıra eşit dalına giremez; bu yüzden 2'yi, ardından bloktan çıkıp 4'ü basar ve işini bitirir.
- Child için `fork`'un dönüşü sıfırdır, bu yüzden öbür dala girer; orada kendisi de `fork` ile bir çocuk oluşturur, 1'i ve çıkışta 4'ü basar.
- Child'ın oluşturduğu süreç de `fork`'tan sonraki yerden devam eder, 1'i ve 4'ü basar.
- Kalan süreç için `fork` dönüşü sıfırdır; 3'ü ve 4'ü basar.

<!-- BELİRSİZ: Ex_4_fork4.c kodu karelerde yok; hangi sürecin 1 ve 3'ü bastığı altyazıdaki anlatımdan tutarlı biçimde çıkarılamadı. Anlatımdaki çıktı sırası 2, 4, 1, 4, 1, 4, 3, 4. -->

### 5.3 exec() ile farklılaştırma (ekrandan, 00:30:00)

`fork` ile oluşan child, parent'ın kodunu taşır. Bambaşka bir kod çalıştırmak için `exec` ailesi kullanılır: `exec`, sürecin kodunun yerine tamamen farklı bir kodu kopyalar. `exec`'ten sonra eski parent süreç ile bu sürecin kodlarının birbirinden tamamen farklı olduğunu düşünün.

Slayttaki "Process Differentiation by exec() function" çizimi şöyledir:

- Solda "process ID #1002 - one moment": current dir, arguments, environment (variables), signal table, file descriptors kutuları ve code kutusunun içinde `fork()` ile `exec(executable file)` satırları; `exec` satırı daire içine alınmış.
- Ortada "poof!" ve "code transplant" yazan bir ok.
- Sağda "process ID #1002 - one moment later": aynı kutular, ama code kutusunda "completely different code" yazar. Data kutusuna giden oklarda "also initializes this stuff" notu vardır.

Yani PID değişmez (ikisi de 1002); dizin, argümanlar, ortam, sinyal tablosu ve dosya tanımlayıcıları yerinde kalır. Kod tamamen değişir ve veri yeniden ilklendirilir. Ardından gösterilen basit bir `exec` örneğinde süreç, kendi kodu yerine `/bin` altındaki başka bir programı çağırıp onun çıktısını almıştır.

<!-- BELİRSİZ: basit exec örneğinin kodu ve çağrılan program karelerde yok; altyazıda bu kısım bozuk. -->

## 6. Süreç Sonlandırma: exit(), atexit() ve return

### 6.1 exit()

Süreçten çıkmak için `exit` sistem çağrısı kullanılır. Süreç işini bitirmiştir ve işletim sistemine "beni süreç listenden sil" der. Normal olmayan (anormal) sonlanmalarda farklı şeyler olur.

### 6.2 atexit()

`atexit` çağrısı bir fonksiyon işaretçisi alır ve süreç çıkarken bu fonksiyonun çağrılmasını sağlar. Örnekte parent bir child oluşturur, sonra `atexit` ile bir temizleme fonksiyonunu (parent cleaner) kaydeder. Bu, "kendim çıkarken şunu çağır" demektir. Süreç işini yürütür, biterken temizleme fonksiyonu çalışır ve süreç sona erer.

<!-- BELİRSİZ: atexit örneğinin kodu ve çıktısı karelerde yok. -->

### 6.3 exit ile return farkı

`exit` ile `return` arasında fark vardır. `return` programlama dilinin bir yapısıdır: fonksiyon biter ve sonucunda bir değer döner. `exit` ise bir sistem çağrısıdır ve o anda çalışan süreci bitirmeye yarar.

> **Ek bilgi (derste anlatılmadı):** `main` içinde `return n;` yazmak, C çalışma zamanında `exit(n)` çağrısına eşdeğerdir. Fark, başka bir fonksiyonun içinde ortaya çıkar: orada `return` yalnız o fonksiyonu bitirir, `exit` ise bütün süreci sonlandırır.

## 7. Zombi Süreç ve wait() ile Eşzamanlama

### 7.1 Zombi süreç

Parent süreç kendi child'ını süreç tablosundan sildirmekle yükümlüdür. Child bittiğinde bir sonlanma durumu (termination status) döner; parent bunu alınca işletim sistemi child'ı süreç tablosundan siler. Parent bunu yapmazsa child aslında bitmiş olduğu hâlde süreç tablosunda yeri durur. Süreç tablosundaki yeri boşaltılmamış, geri alınmamış bu sürece **zombi süreç** denir: ne yaşıyor ne yaşamıyor.

Hoca iki durum saydı: parent'ın bir türlü bitmediği durum ve child'ın bitmediği, parent'ın da child'dan sonlanma durumunu alamadığı durum (slaytlarda "non-terminating parent" ve "non-terminating child" başlıklı iki zombi örneği var).

> **Ders sonrası not:** Zombi, child bitmiş ama parent onun durumunu `wait` ile almamışken oluşur; parent'ın uzun süre çalışmaya devam etmesi bunu görünür kılar. Child'ın bitmediği ama parent'ın bittiği durumda ise child büyük olasılıkla öksüz (orphan) kalır ve `init` süreci tarafından sahiplenilir; bu zombi değildir.

### 7.2 wait() (ekrandan, 00:35:00)

Zombiyi önlemenin yolu parent'ın child'ı beklemesidir. Slayttaki "Synchronizing with child" tanımı:

- `int wait(int *child_status)`
  - Çağıran süreci, çocuklarından biri sonlanana kadar askıya alır.
  - Dönüş değeri, sonlanan child sürecin PID'sidir.
  - Child zaten sonlanmışsa `wait` onun PID'sini hemen döndürür.
  - `child_status` NULL değilse, gösterdiği nesneye child'ın neden sonlandığını belirten bir durum yazılır.

Anlatımla birlikte okunursa: Parent "çocuklarımdan biri bitene kadar bekliyorum" der. Biri sonlandığında `wait` biten child'ın PID'sini döndürür, durum da `child_status`'a yazılır. Böylece işletim sistemi child'ı süreç tablosundan çıkarabilir.

### 7.3 WIFEXITED ve WEXITSTATUS

`WIFEXITED(status)` makrosu child normal biçimde sonlandıysa doğru (true) döndürür. Altındaki `WEXITSTATUS(status)` makrosu child'ın hangi çıkış durumuyla bittiğini verir. Hoca şunu vurguladı: `WIFEXITED` doğru dönmüyorsa `WEXITSTATUS` kullanılamaz; ancak child gerçekten sonlandıysa çıkış durumu oradan okunur.

Örnek programda parent birkaç child oluşturup PID'lerini bir diziye kaydeder. Sonra `wait(&status)` ile hangi child'ın bittiğini alır ve kaydeder. `WIFEXITED(status)` doğruysa her child için PID'sini ve çıkış durumunu basar. Ekranda child'ların 100, 101, 102 diye sayılan çıkış kodlarıyla bittiği görülür.

<!-- BELİRSİZ: wait örneğinin kodu ve çıktısı karelerde yok; 100, 101, 102 değerleri altyazıdan. -->

## 8. Süreçler Arası İletişime (IPC) Giriş

### 8.1 Neden IPC? (ekrandan, 00:40:00)

Süreçlerin bazı kaynakları ve verileri birlikte kullanması gerekir; bazen biri diğerini durdurmak ister ya da bir sürece bir şey söylemek ister. Bunun için süreçler arası iletişim yöntemleri vardır. Slayttaki tanım:

- **Inter-process communication (IPC)**, bir ya da birden çok süreçteki birden çok iş parçacığı (thread) arasında veri alışverişi için kullanılan yöntemler kümesidir.
  - Süreçler bir ağla bağlı bir ya da birden çok bilgisayarda çalışıyor olabilir.
  - IPC yöntemleri **mesajlaşma** (message passing), **eşzamanlama** (synchronization), **paylaşımlı bellek** (shared memory) ve **uzak yordam çağrısı** (remote procedure call, RPC) olarak ayrılır.

Bu yöntemler için standartlar geliştirilmiştir: Unix'in kendi standartları (POSIX, System V gibi) vardır; Windows'un da kendi IPC yöntemleri vardır.

### 8.2 IPC nesnelerinin kalıcılığı

IPC nesnesinin ne kadar süre yaşayacağı türüne bağlıdır:

- **Süreç kalıcı (process-persistent):** Nesneyi kullanan son süreç bitene kadar.
- **Çekirdek kalıcı (kernel-persistent):** Sistem yeniden başlatılana (reboot) ya da nesne açıkça silinene kadar.
- **Dosya sistemi kalıcı (filesystem-persistent):** Nesne açıkça silinene kadar; dosya sisteminde durduğu sürece.

## 9. Pipe ve FIFO

### 9.1 Pipe

Pipe (boru), terminalden de bildiğimiz bir yöntemdir. Tek yönlü bir veri akışı sağlar: bir ucundan yalnız yazılır, öbür ucundan yalnız okunur. İki çeşidi vardır; genel olarak "pipe" dediğimiz şey **adsız boru**dur (unnamed pipe). Hoca, standartlara göre pipe'a 512 bayta kadar yazılabildiğini söyledi.

> **Ders sonrası not:** 512 bayt büyük olasılıkla POSIX'in `PIPE_BUF` için öngördüğü en düşük değerdir: bu boyuta kadar olan yazmalar bölünmeden (atomik) yapılır. Bu bir toplam kapasite sınırı değildir; Linux'ta `PIPE_BUF` 4096 bayttır ve boru kapasitesi daha büyüktür.

Tek bir süreç bir pipe'a bağlıysa, bir ucundan yazıp öbür ucundan okuyacak bir veri akışı düşünülür. İki süreç olduğunda, örneğin biri diğerinin child'ı olduğunda, `fork` sonrasında başlangıçta ikisi de pipe'a hem yazabilir hem okuyabilir gibidir. Sonra biri okuma ucunu, diğeri yazma ucunu kapatır ve aralarında tek yönlü bir iletişim kanalı oluşur: parent pipe'a yazar, child ondan okur.

Pipe oluşturmak için kullanılan fonksiyon iki elemanlı bir tamsayı dizisi alır. Dizide iki dosya tanımlayıcısı vardır: biri okunacak uç, biri yazılacak uç. Slayttaki örnekte `fork` sonrasında child yazma ucunu, parent okuma ucunu kapatır; parent'ın yazdığı mesajı child okuyabilir.

<!-- BELİRSİZ: pipe örneğinin kodu karelerde yok; hangi sürecin hangi ucu kapattığı altyazıda iki yönde de söylendi. -->

> **Ek bilgi (derste anlatılmadı):** Bu fonksiyon `int pipe(int fd[2]);` imzasıyla `<unistd.h>` içindedir. `fd[0]` okuma ucu, `fd[1]` yazma ucudur. Kullanılmayan ucun kapatılması önemlidir; yazma uçlarının hepsi kapanmadan okuyan taraf dosya sonunu (EOF) göremez.

### 9.2 FIFO (ekrandan, 00:45:00)

Boruların adlı olanlarına **FIFO** denir. Adsız boruya çok benzer, ama dosya sisteminde bir yolu (adı) vardır. Slayttaki tanım:

```c
#include <sys/types.h>
#include <sys/stat.h>

int mkfifo (const char *pathname, mode_t mode)
```

Başarıda 0, hatada -1 döndürür. `pathname`, oluşturulacak FIFO'nun yoludur. `mode` ise FIFO'ya kimin nasıl erişeceğini belirler: kullanıcı, grup ve diğerleri için okuma, yazma, çalıştırma izinleri.

### 9.3 FIFO ile istemci-sunucu örneği

Bu örnek bir sunucu ve bir istemci kodundan oluşur. Sunucu kodunda FIFO'lar okuma/yazma izinleriyle oluşturulur. Programlar ayrı terminallerde çalıştırıldı: önce sunucu, sonra istemci. İstemci bir dosya adı ister; dosya adı olarak `deneme.txt` girildi. Sunucu tarafı dosya adını FIFO'dan aldı, dosyanın içinde ne varsa onu geri gönderdi ve istemci içeriği ekranda gösterdi. Bir yönde dosya adı, öbür yönde dosya içeriği aktığı için iletişim iki yönlü olmuş olur.

<!-- BELİRSİZ: istemci-sunucu kodları ve terminal çıktısı karelerde yok. -->

## 10. Sinyaller

### 10.1 Sinyal nedir?

FIFO'lardan sonra gelen bir başka IPC yöntemi sinyallerdir. Sinyaller, bir sürece herhangi bir anda gidebilecek mesajlar olarak düşünülebilir. En bilinen örneği, Ctrl+C ile üretilen kesme (interrupt) sinyali SIGINT'tir. Sinyaller **asenkron**dur: gönderenin ve alanın aynı anda bunu bekliyor olması gerekmez; sürecin herhangi bir anında sinyal gönderilebilir. Genelde yok sayma, sonlandırma (terminate) gibi amaçlarla kullanılır.

### 10.2 Sinyal üretme (ekrandan, 00:50:00)

Sinyal `kill` ile üretilir; ayrıca `signal` diye başka bir fonksiyon da vardır. Slayttaki "Generating a Signal":

- Unix komutuyla: `$> kill -KILL 4481`, PID'si 4481 olan sürece SIGKILL sinyali gönderir.
- `ps -l`: sürecin gerçekten öldüğünden emin olmak için.
- C'de:

```c
#include <sys/types.h>
#include <signal.h>

int kill (pid_t pid, int sig);
```

`kill`, bir sürece ya da bir süreç grubuna sinyal gönderir; başarıda 0, hatada -1 döndürür. `pid` parametresinin aldığı değerlere göre hedef değişir:

- $pid > 0$: Bildiğimiz anlamda o PID'ye sahip süreç.
- $pid = 0$: Gönderen sürecin grubundaki bütün süreçler.
- $pid = -1$: Gönderenin sinyal gönderme yetkisi olduğu bütün süreçler.
- $pid < -1$: Grup kimliği $|pid|$ olan bütün süreçler.

> **Ders sonrası not:** Hoca $pid < -1$ durumunu "sinyali kim gönderiyorsa onun grup kimliğinin mutlak değeri" diye anlattı ve bunun sıfır durumuyla aynı göründüğünü söyledi. Doğrusu: $pid < -1$ olduğunda sinyal, grup kimliği $|pid|$ olan süreç grubuna gider; bu grup gönderenin grubu olmak zorunda değildir. Gönderenin kendi grubu $pid = 0$ durumudur.

### 10.3 Sinyale tepki

Bir sinyal geldiğinde süreç ne yapacağına karar verir:

- Sinyali yok sayabilir (ignore).
- Sinyali kendi yazdığı bir fonksiyona (handler) gönderebilir.
- Varsayılan olarak tanımlı sinyal işleyici fonksiyonlarından birini çalıştırabilir.

Bu seçime POSIX'te **signal disposition** denir.

### 10.4 Sinyal kümeleri ve maske

POSIX standartlarında sinyallerin kaybolmasını önlemek için sinyal tiplerini ve onları yürütecek işleyicileri tutan bir **sinyal kümesi** (signal set) yapısı vardır. Bu kümeye erişmek için fonksiyonlar bulunur: yeni bir küme oluşturmak, kümeye yeni bir üye eklemek gibi. Sinyal maskesi, hangi sinyallerin bloklanacağını, hangilerinin kullanılacağını belirleyen bir kümedir; maske kurulabilir, eski hâline geri alınabilir, sinyaller bloklanıp bloklaması kaldırılabilir.

Kritik bir kod bölgesi örneğinde amaç, bölge çalışırken kesme sinyalini (SIGINT) bloklamaktır. Adımlar şöyle anlatıldı:

1. Boş bir sinyal kümesi oluşturulur ve `newmask` adlı değişkene yazılır.
2. SIGINT bu kümeye eklenir; `newmask`'ta yalnız SIGINT vardır.
3. `newmask` bloklanır; o ana kadar kullanılan maske `oldmask` içinde saklanır.
4. Kritik bölge kodu çalışır.
5. Bölge bitince eski maske (`oldmask`) yeniden kurulur.

<!-- BELİRSİZ: kritik bölge slaytının kodu karelerde yok; adımlar anlatımdan, fonksiyon adları ek bilgide. -->

> **Ek bilgi (derste anlatılmadı):** Bu adımlar POSIX'te `sigemptyset(&newmask)`, `sigaddset(&newmask, SIGINT)`, `sigprocmask(SIG_BLOCK, &newmask, &oldmask)` ve kritik bölgeden sonra `sigprocmask(SIG_SETMASK, &oldmask, NULL)` çağrılarıyla yapılır. Bloklanan sinyal kaybolmaz, bekletilir; maske geri kurulunca teslim edilir.

### 10.5 sigaction() (ekrandan, 00:55:00)

Slayttaki tanım:

- `signal()`'in yerini alır, ondan daha güçlüdür.
  - Sıfırlanmayan (non-resetting) bir `signal()` yazmak için kullanılabilir.

```c
#include <signal.h>
int sigaction (int signo,
               const struct sigaction *act,
               struct sigaction *oldact )
```

İlk parametre sinyal tipidir. İkincisi uygulanacak yeni eylem, üçüncüsü daha önce uygulanan eylemdir. Bu eylemler birer `struct`'tır ve içinde şunlar vardır:

- **İşleyici fonksiyon:** İstediğimiz gibi yazabiliriz. Yerine ignore ya da default yazarsak onlar kullanılır.
- **Maske:** Bu da bir sinyal kümesidir.
- **Bayraklar (flags):** Çeşitli bayraklar vardır; örneğin restart bayrağı, sinyal yüzünden kesilen bir sistem çağrısını baştan başlatır.

`sigaction` şunu söyler: "Bu sinyal geldiğinde bu maskeyi ve bu bayrakları kullanarak şu işleyiciyi çalıştır." Bir kez kurulduktan sonra yeniden tanımlanana kadar `struct` içindeki bilgiler aynı kaldığı için bir sıfırlanma sorunu olmaz; `sigaction` ile kurulan davranış biz değiştirene kadar hep aynıdır.

Örnekte kesme sinyaline, yalnızca "received interrupt signal" yazan ve başka bir şey yapmayan bir işleyici atanmıştır. Program sürekli "hello world" yazarken Ctrl+C geldiğinde işleyiciye düşer. İşleyici yerine ignore konursa Ctrl+C hiçbir şey yapmaz; yani süreç kesilemez. Eski eylem (`oldact`) de aynı şekilde saklanıp geri kurulabilir.

<!-- BELİRSİZ: sigaction örneğinin kodu ve çıktısı karelerde yok; mesaj metinleri altyazıdan. -->

### 10.6 İşleyiciyi değiştirme ve varsayılana dönme (ekrandan, 01:00:00)

Son slaytta birden fazla işleyici tanımlanmış ve aralarında geçiş yapılmıştır ("Changing and Reverting to the default handler"):

```c
/*you_shot_me.c*/
void handler_3(int signum){
  printf("Don't you dare shoot me one more time!\n");

  //Revert to default handler, will exit on next SIGINT
  signal(SIGINT, SIG_DFL);
}

void handler_2(int signum){
  printf("Hey, you shot me again!\n");

  //switch handler to handler_3
  signal(SIGINT, handler_3);
}

void handler_1(int signum){
  printf("You shot me!\n");

  //switch handler to handler_2
  signal(SIGINT, handler_2);
}

int main(){

  //Handle SIGINT with handler_1
  signal(SIGINT, handler_1);

  //loop forever!
  while(1);

}
```

Slayttaki çıktı:

```text
#> ./you_shout_me
^CYou shot me!
^CHey, you shot me again!
^CDon't you dare shoot me one more time!
^C
```

`main` SIGINT için `handler_1`'i kurar ve sonsuz döngüye girer. Birinci Ctrl+C `handler_1`'i çalıştırır; o da mesajını basıp işleyiciyi `handler_2` yapar. İkinci Ctrl+C `handler_2`'yi, üçüncüsü `handler_3`'ü çalıştırır. `handler_3` işleyiciyi `SIG_DFL` ile varsayılana döndürür; dördüncü Ctrl+C'de varsayılan davranış çalışır ve program sonlanır.

Ajan bu kodu `<stdio.h>` ve `<signal.h>` ekleyerek `gcc -Wall` ile derledi, sürece dört kez SIGINT gönderdi; üç mesaj sırayla basıldı ve dördüncü sinyalde süreç sonlandı (çıkış kodu 130, yani 128 + SIGINT).

## 11. Örnek Sorular

### Soru 1 (derste sözlü, 00:59:19)

Yeni bir iş parçacığı (thread) yerine yeni bir süreç oluşturmanın, daha kolay gerçekleştirilmesi dışında bir avantajı var mıdır?

Derste bu soru araştırılmak üzere bırakıldı; cevap verilmedi.

> **Çözüm (derste verilmedi):** Ayrı bir süreç kendi adres uzayına sahiptir. Bu yüzden bir süreç çöker ya da belleği bozarsa öbür süreçler etkilenmez; iş parçacıkları ise aynı adres uzayını paylaştığı için birinin hatası bütün süreci düşürebilir. Süreçler birbirinden yalıtıldığı için güvenlik ve izin ayrımı (ör. farklı kullanıcı kimliğiyle çalışma) yapılabilir. Paylaşılan veri olmadığı için kilitleme ve yarış durumu sorunları azalır; `exec` ile bambaşka bir program da çalıştırılabilir. Bedeli, süreç oluşturmanın ve süreçler arası iletişimin iş parçacıklarına göre daha pahalı olmasıdır.

## Dersin Toparlaması

Bu uygulamada Unix'te bir sürecin yaşam döngüsü uçtan uca izlendi. Süreç, yürütülmekte olan programdır ve işletim sistemi her süreci süreç tablosundaki PCB ile takip eder; Unix'te bir süreç çalışma dizini, argümanlar, ortam, sinyal tablosu, dosya tanımlayıcıları, kod ve veriden oluşur. `fork` sürecin bir kopyasını üretir ve dönüş değeri parent ile child'ı ayırt etmeye yarar; `exec` aynı PID'yi koruyarak kodu bütünüyle değiştirir. `exit` ve `atexit` sonlanmayı, `wait` ise parent'ın child'ı bekleyip onun durumunu almasını sağlar; bu yapılmazsa zombi süreçler oluşur.

İkinci bölümde süreçler arası iletişime geçildi: IPC yöntemleri ve kalıcılık türleri, tek yönlü adsız boru (pipe), dosya sisteminde adı olan FIFO ve bir dosya adı alıp içeriğini döndüren istemci-sunucu örneği görüldü. Son olarak sinyaller ele alındı: `kill` ile sinyal üretme ve `pid` değerlerinin anlamı, sinyale verilecek tepkiler, maske ile kritik bölgede sinyal bloklama, `sigaction` ile sıfırlanmayan işleyici kurma ve `signal` ile işleyiciler arasında geçip varsayılana dönme. Uygulama slaytlarının kalan kısmı bu oturumda işlenmedi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
