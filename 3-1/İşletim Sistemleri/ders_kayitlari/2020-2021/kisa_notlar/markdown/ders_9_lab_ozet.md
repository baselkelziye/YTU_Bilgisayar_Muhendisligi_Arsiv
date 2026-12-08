# Ders 9 Lab Çalışma Özeti: Unix'te Süreç Yönetimi ve Süreçler Arası İletişim: fork, exec, exit, wait, Pipe, FIFO ve Sinyaller

## Genel Konular

- Süreç (process) kavramı
  - Bir program belleğe yüklenip yürütülmeye başladığı andan itibaren süreç olur. Süreç yalnız koddan ibaret değildir; çalışma anındaki durumunu da kapsar.
  - Bir sürecin parçaları: kendi kodu, kullandığı veri, istediği kaynaklar (ör. standart giriş) ve işletim sisteminden istekleri.
  - İşletim sistemi bütün süreçleri bir süreç tablosunda (listesinde) tutar. Tablonun elemanlarına süreç tanımlayıcısı (process descriptor) ya da süreç kontrol bloğu (PCB) denir.
  - PCB'de tutulanlar: durum (new, ready, running, waiting, terminated), tekil süreç kimliği (PID), program sayacı (bir sonraki komutun adresi), yazmaçlar ve sürecin kullandığı dosyalar.
- Unix'te tek bir sürecin birleşik görünümü (ekrandan, 00:15:00)
  - Bileşenler: current dir, arguments, environment (variables), signal table, file descriptors, code, data.
  - Örnek: `ls -l` çalıştırılınca bir PID alan bir süreç oluşur; çalışma dizini, argüman listesi, ortam değişkenleri (ör. kullanıcı kimliği), sinyallere verilecek tepkiler (default, ignore), açık dosyalar (stdin, stdout, stderr), `/bin` altındaki `ls` kodu ve verisi bu sürecin parçalarıdır.
- Süreç oluşturma: `fork()`
  - Kullanıcı (kendisi de bir süreç) `fork` ya da `exec` sistem çağrısıyla yeni süreç ister. İşletim sistemi süreç tablosunda boş bir yuva bulur, süreç tanımlayıcısını oluşturup oraya yazar, kodu diskten okur ve programı başlatır.
  - `fork` çağıran sürecin (parent) bir kopyasını (child) üretir: dizin, argümanlar, değişkenler, sinyaller, dosyalar ve kod aynıdır; yalnız PID farklıdır.
  - Child, `fork` çağrısından sonraki satırdan itibaren çalışmaya başlar. Bu yüzden `fork`'tan önceki mesaj bir kez, sonraki mesaj iki kez basılır.
  - `fork` dönüş değeri: parent'ta child'ın PID'si (sıfırdan büyük), child'da 0.
- Süreçleri farklılaştırma
  - Kaynak kodla: `fork` dönüş değerine göre dallanma. Dönüş sıfırdan farklıysa parent kodu, sıfırsa child kodu çalışır (Ex_3_fork3.c, ekrandan, 00:25:00).
  - `exec` ile: sürecin kodu tamamen başka bir çalıştırılabilir dosyanın koduyla değiştirilir ("code transplant"); PID aynı kalır, dizin, argümanlar, ortam, sinyal tablosu ve dosya tanımlayıcıları korunur (ekrandan, 00:30:00).
- Süreç sonlandırma
  - `exit`: süreci bitiren sistem çağrısı; süreç tablosundan silinmesini sağlar.
  - `atexit`: süreç çıkarken çağrılacak fonksiyonu (fonksiyon işaretçisi) kaydeder. Örnekte parent, çıkışta bir temizleme fonksiyonunu çağırır.
  - `return` ile `exit` farkı: `return` dilin bir yapısıdır, fonksiyonu bitirip değer döndürür; `exit` ise o anda çalışan süreci bitiren bir sistem çağrısıdır.
- Zombi süreç
  - Parent, child'ın sonlanma durumunu (termination status) alıp onu süreç tablosundan sildirmekle yükümlüdür.
  - Child bitmiş ama süreç tablosundaki yeri geri alınmamışsa bu süreç zombidir ("ne yaşıyor ne yaşamıyor").
- Child ile eşzamanlama: `wait`
  - `int wait(int *child_status)`: çağıran süreci, çocuklarından biri bitene kadar askıya alır; dönüş değeri biten child'ın PID'sidir (ekrandan, 00:35:00).
  - Child zaten bitmişse `wait` onun PID'sini hemen döndürür. `child_status` NULL değilse işaret ettiği yere child'ın neden bittiğini gösteren durum yazılır.
  - `WIFEXITED(status)` child normal biçimde bittiyse doğru döner; ancak o zaman `WEXITSTATUS(status)` ile çıkış kodu okunur.
- Süreçler arası iletişim (IPC)
  - Tanım: bir ya da birden çok süreçteki iş parçacıkları arasında veri alışverişi yöntemleri. Süreçler ağla bağlı farklı bilgisayarlarda da olabilir. Yöntemler: mesajlaşma, eşzamanlama, paylaşımlı bellek, uzak yordam çağrısı (RPC) (ekrandan, 00:40:00).
  - Unix'in (POSIX ve System V) ve Windows'un kendi IPC standartları vardır.
  - IPC nesnelerinin kalıcılığı: süreç kalıcı (son süreç bitene kadar), çekirdek kalıcı (yeniden başlatmaya ya da nesne silinene kadar), dosya sistemi kalıcı (nesne silinene kadar).
- Pipe (adsız boru)
  - Tek yönlü veri akışı: bir uçtan yalnız yazılır, öbür uçtan yalnız okunur.
  - `pipe` iki elemanlı bir tamsayı dizisi alır: biri okuma, biri yazma dosya tanımlayıcısıdır.
  - `fork` sonrasında iki süreç de iki uca erişir; child yazma ucunu, parent okuma ucunu kapatınca (ya da tersi) tek yönlü bir kanal oluşur.
- FIFO (adlı boru)
  - `int mkfifo(const char *pathname, mode_t mode)`: verilen yolda bir FIFO oluşturur; `mode` okuma/yazma/çalıştırma izinlerini belirler. Başarıda 0, hatada -1 döner (ekrandan, 00:45:00).
  - İstemci-sunucu örneği: istemci bir dosya adı gönderir, sunucu dosyanın içeriğini geri yollar; iki FIFO ile iki yönlü iletişim kurulur.
- Sinyaller
  - Bir sürece herhangi bir anda gönderilebilen asenkron mesajlardır. Bilinen örnek: Ctrl+C ile üretilen SIGINT.
  - Üretme: kabukta `kill -KILL 4481` (4481 PID'li sürece SIGKILL gönderir), sürecin öldüğünü görmek için `ps -l`; C'de `int kill(pid_t pid, int sig)`, başarıda 0, hatada -1 (ekrandan, 00:50:00).
  - `kill` için `pid` değerleri: $>0$ o PID'li süreç; $0$ gönderenin süreç grubundaki bütün süreçler; $-1$ sinyal gönderme yetkisi olan bütün süreçler; $<-1$ grup kimliği $|pid|$ olan bütün süreçler.
  - Sinyale tepki (signal disposition): yok sayma, kullanıcı tanımlı bir işleyiciye (handler) gönderme ya da varsayılan işleyiciyi çalıştırma.
  - Sinyal kümesi (signal set) ve maske: hangi sinyallerin bloklanacağını tutar; boş küme oluşturma, kümeye üye ekleme gibi fonksiyonlarla yönetilir. Kritik bir kod bölgesinde SIGINT bloklanır, bölge bitince eski maske geri yüklenir.
  - `sigaction()`: `signal()`'den daha güçlüdür, sıfırlanmayan (non-resetting) bir işleyici yazmak için kullanılır. İmza: `int sigaction(int signo, const struct sigaction *act, struct sigaction *oldact)` (ekrandan, 00:55:00). Yapıda işleyici fonksiyon (ya da SIG_IGN, SIG_DFL), bir maske ve bayraklar (ör. kesilen sistem çağrısını yeniden başlatan restart bayrağı) bulunur.
  - `signal()` ile işleyiciyi değiştirme ve varsayılana dönme örneği (ekrandan, 01:00:00): her Ctrl+C'de işleyici bir sonrakine geçer, üçüncüsünde SIG_DFL'ye döner ve dördüncü Ctrl+C programı bitirir.

## Hocanın Özellikle Vurguladığı Kısımlar

- `fork` sonrasında iki süreç aynı kodu, `fork`'tan sonraki satırdan itibaren çalıştırır.
  - Bu yüzden `fork`'tan sonraki `printf` iki kez görünür. İki sürecin farklı iş yapması için `fork` dönüş değerine göre dallanmak gerekir.
- `fork` dönüş değeri parent'ta child'ın PID'si, child'da 0'dır.
  - Hoca önce child'ın PID'sinin 0 göründüğünü söyledi, sonra bunu düzeltti: 0 olan, child'daki `fork` dönüş değeridir.
- `exit` ile `return` aynı şey değildir.
  - `return` fonksiyonu bitirir; `exit` sistem çağrısıdır ve süreci bitirir.
- `WEXITSTATUS` yalnız `WIFEXITED` doğru döndüğünde kullanılabilir.
  - Child gerçekten normal biçimde bittiyse çıkış durumu anlamlıdır.
- `sigaction` ile kurulan işleyici, biz değiştirene kadar aynı kalır; `signal`'deki gibi bir sıfırlanma sorunu olmaz.

## Kısa Tekrar Notları

- Süreç = yürütülmekte olan program ve onun durumu; işletim sistemi her süreci PCB ile izler.
- PCB: durum, PID, program sayacı, yazmaçlar, açık dosyalar.
- Unix süreç görünümü: current dir, arguments, environment, signal table, file descriptors, code, data.
- `fork()`: kopya süreç; parent'ta dönüş = child PID, child'da 0.
- `exec()`: aynı PID, tamamen farklı kod.
- `exit()` süreci bitirir; `atexit()` çıkışta çağrılacak fonksiyonu kaydeder.
- Zombi: bitmiş ama süreç tablosundan silinmemiş child.
- `wait()`: bir child bitene kadar bekler, biten child'ın PID'sini döndürür; `WIFEXITED`, `WEXITSTATUS`.
- IPC: mesajlaşma, eşzamanlama, paylaşımlı bellek, RPC; kalıcılık: süreç, çekirdek, dosya sistemi.
- Pipe tek yönlüdür; `pipe(fd)` ile `fd[0]` okuma, `fd[1]` yazma ucu.
- FIFO = adlı boru; `mkfifo(path, mode)`.
- Sinyal: asenkron bildirim; `kill(pid, sig)`; tepki: ignore, handler, default.
- Sinyal maskesi ile kritik bölgede sinyaller bloklanır; `sigaction` sıfırlanmayan işleyici sağlar.

## Detaylı Açıklamalar

- Süreç ile program arasındaki fark
  - Program diskte duran komutlar dizisidir. Belleğe yüklenip yürütülmeye başladığında süreç olur. Süreç; kodu, verisi, açık dosyaları, sinyal tepkileri ve işletim sisteminden aldığı kaynaklarla birlikte bir bütündür. İşletim sistemi bunların hepsini süreç tablosundaki PCB üzerinden takip eder. Durum alanı sürecin yeni, hazır, çalışıyor, bekliyor ya da sonlanmış olduğunu; program sayacı ise kaldığı yeri gösterir.
- `fork` örnekleri
  - İlk örnekte `fork`'tan önce "message before fork", sonra "message after fork" basılır. Ekranda ikinci mesaj iki kez görünür; biri parent'tan, biri child'dan gelir.
  - VS Code'da gösterilen örnekte (Ex_2_fork2.c, ekrandan, 00:20:00) önce `getpid()` ile süreç kimliği basılır, sonra `forkResult = fork();` çağrılır ve her iki süreç kendi PID'sini ve `forkResult` değerini basar. Parent'ta sonuç child'ın PID'si, child'da 0'dır.
    <!-- BELİRSİZ: Ex_2_fork2.c'nin 10. satırı karede kısmen görünüyor (`... : %i - result : %d\n", getpid(), forkResult);`); çalıştırma çıktısı karelerde yok. -->
  - Farklılaştırma örneği (Ex_3_fork3.c, ekrandan, 00:25:00):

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

    Slayttaki çıktı: `(2767) Parent does something...`, `(2767) Parent do completely different stuff`, `(2768) Child can do some stuff`. Kod `gcc -Wall` ile derlendi ve aynı biçimde çalıştı.
  - Birden çok `fork` içeren bir alıştırmada (Ex_4_fork4.c) parent, birinci child ve torun süreçlerin hangi sayıları hangi sırayla bastığı adım adım izlendi.
    <!-- BELİRSİZ: Ex_4_fork4.c kodu karelerde yok; anlatımdaki çıktı sırası (2, 4, 1, 4, 1, 4, 3, 4) altyazıdan tam doğrulanamadı. -->
- `exec` ile farklılaştırma
  - Slaytta PID'si 1002 olan bir süreç gösterilir: `exec(executable file)` çağrısıyla kodu "poof!" diye tamamen başka bir kodla değiştirilir (code transplant). Bir an sonra süreç yine 1002 numaralıdır; dizin, argümanlar, ortam, sinyal tablosu ve dosya tanımlayıcıları yerinde kalır, yalnız kod ve veri yenilenir. Basit bir `exec` örneğinde `/bin` altındaki bir program çağrılarak çıktısı alındı.
    <!-- BELİRSİZ: basit exec örneğinin kodu ve çağrılan program karelerde yok. -->
- `wait` örneği
  - Örnekte parent birkaç child oluşturup PID'lerini bir diziye kaydeder. `wait(&status)` ile biten child'ın PID'si alınır; `WIFEXITED(status)` doğruysa `WEXITSTATUS(status)` ile çıkış kodu basılır. Ekranda child'ların 100, 101, 102 gibi çıkış kodlarıyla bittiği görülür.
    <!-- BELİRSİZ: wait örneğinin kodu ve çıktısı karelerde yok; 100, 101, 102 değerleri altyazıdan. -->
- Pipe ile parent-child iletişimi
  - Tek süreçte pipe'ın bir ucundan yazılıp öbüründen okunur. `fork`'tan sonra iki süreç de iki uca sahiptir; parent okuma ucunu, child yazma ucunu kapatırsa (ya da tersi) veri tek yönde akar. Örnekte bir uçtan yazılan mesaj öbür süreçte okunur.
- FIFO istemci-sunucu örneği
  - Sunucu ve istemci ayrı terminallerde çalıştırıldı. İstemci bir dosya adı ister, kullanıcı `deneme.txt` girer; sunucu bu adı FIFO'dan okur, dosyanın içeriğini geri gönderir ve istemci içeriği gösterir. İki FIFO kullanıldığı için iletişim iki yönlü olur.
- Sinyal maskesiyle kritik bölge
  - Boş bir sinyal kümesi oluşturulur (`newmask`), SIGINT bu kümeye eklenir, küme bloklanır ve eski maske `oldmask`'ta saklanır. Kritik bölge bu sırada Ctrl+C ile kesilemez. Bölge bitince `oldmask` yeniden kurulur.
    <!-- BELİRSİZ: kritik bölge slaytının (sigprocmask) kodu karelerde yok; adımlar anlatımdan. -->
- `signal` ile işleyici zinciri (ekrandan, 01:00:00)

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

  - Çıktı: birinci Ctrl+C "You shot me!", ikinci "Hey, you shot me again!", üçüncü "Don't you dare shoot me one more time!" basar; dördüncüde varsayılan işleyici çalışır ve program biter. Kod `<stdio.h>` ve `<signal.h>` eklenerek `gcc -Wall` ile derlendi; dört SIGINT gönderilerek aynı çıktı alındı.
- Ders sonrası notlar
  - `fork` child'da 0 döndürür, çünkü çağrı tanımı gereği child'a 0, parent'a child'ın PID'sini, hata durumunda parent'a -1 verir. Anlatımdaki "child'ın henüz çocuğu olmadığı için 0 döner" açıklaması doğru değildir.
  - `kill` için $pid<-1$ durumunda sinyal, grup kimliği $|pid|$ olan süreç grubuna gider; gönderenin kendi grubu $pid=0$ durumudur.
  - Zombi süreç, child bittiği hâlde parent `wait` çağırmadığında oluşur. Child'ın bitmeyip parent'ın bittiği durumda child öksüz (orphan) olur ve büyük olasılıkla `init` tarafından sahiplenilir; bu zombi değildir.
  - "Pipe'a 512 bayta kadar yazılabilir" bilgisi büyük olasılıkla POSIX'in `PIPE_BUF` için verdiği en düşük değerdir: bu kadar baytlık yazmalar bölünmeden (atomik) yapılır. Linux'ta pipe kapasitesi bundan büyüktür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
