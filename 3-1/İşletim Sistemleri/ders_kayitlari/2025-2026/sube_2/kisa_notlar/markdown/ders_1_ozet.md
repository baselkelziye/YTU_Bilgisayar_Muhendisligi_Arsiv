# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin tarihi 4 Kasım 2025 Salı. Kayıtta yalnız paylaşılan slayt ekranı görünüyor; ders çevrim içi yapıldı.
  - Asıl anlatım yaklaşık 00:08:07'de başlar. 00:56:05 ile 01:09:20 arası ara verildi.
  - Silberschatz "Operating System Concepts" (9. baskı) slaytları kullanıldı: Bölüm 3'ün sonu (3.30 - 3.61) ve Bölüm 4 (İş Parçacıkları, 4.5 - 4.40).
- Süreçler arası iletişim (IPC, interprocess communication)
  - İki temel model: paylaşımlı bellek (shared memory) ve mesaj geçirme (message passing).
  - Üretici-tüketici (producer-consumer) problemi, sınırlı (bounded) ve sınırsız (unbounded) tampon, dairesel tampon ve `in`/`out` indisleri.
  - Mesaj geçirmede `send`/`receive`, iletişim bağlantısı (communication link) tasarım soruları.
  - Doğrudan (direct) ve dolaylı (indirect, mailbox) iletişim.
  - Senkronizasyon: bloklayan (blocking) ve bloklamayan (non-blocking) gönderme/alma, randevu (rendezvous).
  - Tamponlama: sıfır, sınırlı ve sınırsız kapasite.
  - POSIX paylaşımlı bellek (`shm_open`, `ftruncate`, `mmap`, `shm_unlink`), Mach ve Windows'tan kısa örnekler.
  - Soketler, sıradan borular (ordinary pipes) ve adlandırılmış borular (named pipes, FIFO).
- İş parçacıkları (threads)
  - Tek ve çok iş parçacıklı süreç, çok iş parçacıklı sunucu mimarisi, faydaları.
  - Çok çekirdekli programlama: paralellik (parallelism) ve eşzamanlılık (concurrency), iş ve veri bölme, önbellek ilişkisi.
  - Amdahl yasası.
  - Kullanıcı ve çekirdek iş parçacıkları; çoktan-bire (many-to-one), birebir (one-to-one), çoktan-çoğa (many-to-many) ve iki seviyeli (two-level) model.
  - Pthreads kütüphanesi ve örnek program; Windows ve Java iş parçacıkları.
  - Örtük iş parçacığı kullanımı (implicit threading).
  - İş parçacığı sorunları: `fork()`/`exec()` anlamı, sinyal işleme, iş parçacığı iptali, iş parçacığına yerel depolama (thread-local storage), zamanlayıcı aktivasyonları (scheduler activations).

## Hocanın Özellikle Vurguladığı Kısımlar

- Üretici-tüketici kodundaki işlemler atomik değildir.
  - Tampona yazmak ile indisi artırmak iki ayrı adımdır. Süreç bu ikisinin arasında kesilirse (preempt) tampon olduğundan boş ya da dolu görünür, ya da çöp veri okunur.
  - Bu senkronizasyon sorunlarının çözümü iki bölüm sonra (senkronizasyon bölümünde) işlenecek.
- Paylaşımlı bellekte denetim kullanıcı süreçlerindedir.
  - İşletim sistemi yalnız araçları sağlar: paylaşımlı bellek, boru, FIFO, ileti kuyruğu ve senkronizasyon için mutex, semafor gibi mekanizmalar.
- Sıradan boru tek yönlüdür (simplex).
  - İki yönlü iletişim için iki boru gerekir; her süreçte kullanılmayan uçlar kapatılır.
- Çok iş parçacıklı programda `exit` çağrısına dikkat.
  - `pthread_exit` yalnız çağıran iş parçacığını bitirir. Bir iş parçacığı `exit` çağırırsa bütün süreç sonlanır.
- POSIX bir standarttır, uygulama değildir.
  - Standardın açık bıraktığı yerlerin davranışı kütüphaneye göre değişebilir.
- Amdahl yasası: seri kısım, çekirdek eklemenin getirisini orantısız biçimde sınırlar.

## Kısa Tekrar Notları

- IPC modelleri: paylaşımlı bellek (ortak bellek bölgesi) ve mesaj geçirme (çekirdekteki ileti kuyruğu üzerinden).
- Sınırlı tamponda `in == out` ise tampon boştur; `(in + 1) % BUFFER_SIZE == out` ise doludur. Bu yöntemle en fazla `BUFFER_SIZE - 1` öğe tutulur.
- Bağlantı tasarım soruları: nasıl kurulur, ikiden çok süreçle ilişkilenebilir mi, bir çift arasında kaç bağlantı olur, kapasite nedir, ileti boyutu sabit mi değişken mi, tek yönlü mü çift yönlü mü.
- Dolaylı iletişimde ileti kutusunun (mailbox, port) tekil kimliği vardır; bir bağlantı ikiden çok süreçle ilişkilenebilir.
- Bloklayan = senkron, bloklamayan = asenkron. Gönderme ve alma ikisi de bloklarsa randevu olur.
- Kapasite: sıfır (gönderen alıcıyı bekler), sınırlı (bağlantı doluysa gönderen bekler), sınırsız (gönderen hiç beklemez).
- Soket = IP adresi + port. 1024 altındaki portlar iyi bilinen (well known) portlardır; 127.0.0.1 geri döngü (loopback) adresidir.
- Sıradan boru üretici-tüketici biçimindedir, tek yönlüdür ve ebeveyn-çocuk ilişkisi ister. Adlandırılmış boru (FIFO) bu kısıtı kaldırır.
- İş parçacığı faydaları: yanıt verebilirlik, kaynak paylaşımı, ekonomi, ölçeklenebilirlik.
- Paralellik: aynı anda birden çok iş. Eşzamanlılık: birden çok işin ilerlemesi (tek çekirdekte zaman paylaşımıyla).
- Amdahl: $\text{speedup} \le \dfrac{1}{S + \frac{1-S}{N}}$; $N \to \infty$ iken $1/S$'ye yaklaşır.
- Çoktan-bire modelde bir iş parçacığı bloklanırsa hepsi bloklanır; birebir model eşzamanlılığı artırır ama çok çekirdek iş parçacığı yaratır (Windows, Linux).
- `pthread_create(&tid, &attr, runner, argv[1])`; parametre `void *` olarak geçer.
- İptal: asenkron (hemen) ya da ertelenmiş (deferred, iptal noktasında).

## Detaylı Açıklamalar

- **Paylaşımlı bellek ve mesaj geçirme.** Normalde işletim sistemi her sürecin belleğini diğerlerinden yalıtır ve süreç belleği yalnız kendisine aitmiş gibi kullanır. Paylaşımlı bellek bu kuralın istisnasıdır: bir bellek bölgesi iki süreç tarafından kullanılabilir hâle getirilir. Mesaj geçirmede ise iletişim çekirdekteki bir ileti kuyruğu ($m_0, m_1, \dots, m_n$) ya da dosya sistemi üzerinden yürür; hız ve koruma açısından çekirdek üzerinden yapılması daha mantıklıdır (ekrandan, 00:05:00).
- **IPC'nin amacı.** İşbirlikçi (cooperating) süreçler bir işi iş ya da veri üzerinden bölerek daha hızlı yapar. Hocanın örneği canlı video işleme hattıdır: bir süreç kameradan görüntüyü alıp tampona koyar, başka bir süreç onu ön işlemden geçirip başka bir tampona koyar, sonraki süreç onu işler ya da ekranda gösterir. Bu aşamalar arasında üretici-tüketici ilişkisi vardır. Saniyede 25 kare yakalayan bir üreticiye karşılık tüketici saniyede 15 kare işleyebiliyorsa tamponda sorun çıkacağı açıktır.
- **Tampon türleri.** Sınırsız tampon kuramsaldır, çünkü bellek sınırlıdır. Pratikte sınırlı ve genellikle dairesel tampon kullanılır: 0, 1, ..., 5. gözlere yazılır, sonra yine 0. göze dönülür. Sıfır tamponda üretilen öğe hemen karşı tarafa verilir.
- **Sınırlı tampon kodu.** Tampon `item` tipinde öğelerden oluşur. İki indis vardır: `in` üreticinin yazacağı gözü, `out` tüketicinin okuyacağı gözü gösterir. Tek indis yetmez, çünkü üretici birkaç göz doldurmuşken tüketici hiçbirini almamış olabilir. Tüketici kodu (ekrandan, 00:20:00):

  ```c
  item next_consumed;
  while (true) {
      while (in == out)
          ; /* do nothing */
      next_consumed = buffer[out];
      out = (out + 1) % BUFFER_SIZE;
      /* consume the item in next consumed */
  }
  ```

  Üretici tarafında hoca, `((in + 1) % BUFFER_SIZE) == out` olduğu sürece beklendiğini, sonra `buffer[in] = next_produced;` ile öğe konup `in = (in + 1) % BUFFER_SIZE;` ile indisin artırıldığını anlattı. <!-- BELİRSİZ: üretici slaytı karelerde yok; kod hocanın sözlü anlatımından kuruldu. --> Dıştaki `while (true)` bir sorun değildir, yalnız sürecin sürekli çalıştığını gösterir. Asıl sorun işlemlerin atomik olmamasıdır: üretici tampona yazdıktan sonra, indisi artırmadan kesilirse tüketici veriyi göremez ve boşuna bekler; sıra tersine çevrilirse (önce indis, sonra yazma) tüketici tamponda kalmış eski bir çöpü okur. Tüketici tarafında da aynı durum vardır: öğe alınıp indis artırılmadan kesilirse tampon boşalmış olduğu hâlde dolu görünür; önce indis artırılırsa üretici henüz okunmamış verinin üzerine yazabilir.
- **İşletim sisteminin sorumluluğu.** Paylaşımlı alandaki denetim kullanıcı süreçlerindedir. İşletim sistemi bu sorumluluğun yerine getirilmesi için araç sağlar: paylaşımlı bellek, boru, FIFO ve senkronizasyon için mutex, semafor gibi mekanizmalar.
- **Mesaj geçirme ve bağlantı tasarımı.** Temel ilkeller `send(message)` ve `receive(message)`'tır; ileti boyutu sabit ya da değişken olabilir (ekrandan, 00:25:00). Gerçekte bunlara alıcı, kaynak, ileti kutusu, boyut gibi ek parametreler eklenir. Bir bağlantı tasarlanırken işletim sistemi geliştiricisinin cevaplaması gereken sorular slaytta listelenir (ekrandan, 00:30:00). Örneğin sıradan boru tek yönlüdür: bir ucundan yazılır, diğer ucundan okunur; iki yönlü konuşma için iki boru gerekir. Bir boru teknik olarak üç süreçle ilişkilendirilebilir (biri yazar, ikisi okur), ama okunan veri tükendiği için ("aynı nehirde iki kez yıkanılmaz") doğru kullanılması zordur.
- **Fiziksel ve mantıksal katman.** Mesaj geçirme fiziksel olarak paylaşımlı bellek, donanım veri yolu ya da ağ üzerinden gerçeklenebilir; TCP/IP soket haberleşmesi tam bir mesaj geçirmedir. Mantıksal tarafta doğrudan/dolaylı, senkron/asenkron ve tamponlama seçenekleri konuşulur.
- **Doğrudan ve dolaylı iletişim.** Doğrudan iletişimde karşı taraf açıkça adreslenir ve bağlantı kendiliğinden kurulur. Dolaylı iletişimde iletiler tekil kimliği olan ileti kutularına (port) gönderilir; süreçler yalnız ortak bir ileti kutusu paylaşıyorsa haberleşebilir, bir bağlantı çok sayıda süreçle ilişkilenebilir (ekrandan, 00:35:00). Üç süreç bir ileti kutusunu paylaşırsa iletiyi kimin alacağı sorusu doğar. Seçenekler: bir ileti kutusunu en fazla iki sürece açmak (en kolayı), aynı anda tek bir `receive` işlemine izin vermek ya da alıcıyı sistemin seçip gönderene bildirmesi (en karmaşığı).
- **Senkronizasyon.** Soketlerde `send`/`sendto` doğası gereği bloklamayan bir çağrıdır: ileti TCP/IP yığınına devredilir ve süreç devam eder. `receive` ise doğası gereği bloklayandır. Bu davranış değiştirilebilir: ileti kuyruğunda zaman aşımlı alma (timed receive), soketlerde `ioctl` ile bloklamayan kip. Bloklamayan alma ya geçerli bir ileti ya da boş (null) ileti döndürür. Gönderme ve alma ikisi de bloklarsa randevu olur (ekrandan, 00:40:00).
- **Tamponlama.** Sıfır kapasitede gönderen alıcıyı bekler (randevu), sınırlı kapasitede bağlantı doluysa bekler ya da "tampon dolu" hatası alır, sınırsız kapasitede hiç beklemez (ekrandan, 00:45:00). Sınırsız kapasitede göndereni bloklamak mümkündür ama mantıklı değildir; beklemesi gereken alıcıdır.
- **POSIX paylaşımlı bellek.** `shm_open` ile nesne yaratılır, `ftruncate` ile boyutu belirlenir, `mmap` ile bir işaretçiye eşlenir, `sprintf` gibi çağrılarla yazılır. İşaretçinin ilerletilmesi gibi tampon yönetimi tamamen programcıdadır. Nesne dosya ya da soket gibi düşünülmelidir: işi bitince `shm_unlink` ile kaldırılmalıdır, yoksa referans veren süreçler bitse bile nesne yaşamaya devam edebilir. İleti kuyruğunda da `mq_open`, `mq_close` gibi çağrılar vardır.
- **Mach, Windows ve soketler.** Mach'ta iletişim, sistem çağrıları dahil, ileti tabanlıdır (`msg_send`, `msg_receive`, `msg_rpc` ve `port_allocate`). Windows yerel yordam çağrısı (LPC) ile benzer bir yapı sunar. Soket, iletişim için bir uç noktadır ve IP adresi ile portun birleşimidir; IP bir makineyi (host), port ise o makinedeki süreci adresler. `161.25.19.8:1625`, `161.25.19.8` makinesindeki 1625 numaralı portu gösterir (ekrandan, 00:50:00).
- **Borular.** Sıradan borunun yazma ucu (write-end) ve okuma ucu (read-end) vardır; ebeveynde ve çocukta `fd[0]` okuma, `fd[1]` yazma ucudur. Windows bunlara anonim boru (anonymous pipe) der (ekrandan, 00:55:00). Komut satırındaki `ls -la | grep <kullanıcı adı> | wc` örneğinde kabuk üç süreç yaratır (fork + exec) ve girdi/çıktı tanımlayıcılarını borularla birbirine bağlar. Adlandırılmış boru (FIFO) bir adla referans verildiği için ebeveyn-çocuk ilişkisi gerektirmez ve ilk giren ilk çıkar.
- **İş parçacıklarına giriş.** Her süreçte en az bir iş parçacığı vardır. Kod, veri ve dosyaları yeniden yaratmak yerine her iş parçacığına yalnız ayrı bir yığın (stack) ve yazmaç kümesi verilir. Çok iş parçacıklı sunucuda istemci isteği gelince sunucu bu isteğe hizmet edecek yeni bir iş parçacığı yaratır ve dinlemeye geri döner (ekrandan, 01:15:00). Her istemciye ayrı süreç yaratmak "çok istemci, çok süreç, çok sorun" demektir; pratikte çoklu süreç ile çoklu iş parçacığı birlikte kullanılır.
- **Faydalar.** Yanıt verebilirlik artar; iş parçacıkları sürecin verisini zaten paylaştığı için açık bir IPC çoğu zaman gerekmez (ama senkronizasyon yine gerekir); daha az kaynakla daha hızlı yaratılır ve aralarında tam bağlam değişimi yapılmaz; aynı kaynakla daha çok ölçeklenir.
- **Çok çekirdekli programlama.** Zorluklar: işleri bölme, denge, veri bölme, veri bağımlılığı, test ve hata ayıklama (ekrandan, 01:20:00). Tek çekirdekte yalnız eşzamanlılık olur; çok çekirdekte paralellik de olur. Hocanın örneğinde çekirdek 1'de T1 ve T3, çekirdek 2'de T2 ve T4 dönüşümlü çalışır. İş parçacıklarının hep aynı çekirdekte kalması önbellek yüzündendir: iş parçacığı başka çekirdeğe taşınırsa L1/L2 önbelleğindeki verisine erişemez ya da yavaş erişir ve performans düşer.
- **Amdahl yasası.** $S$ seri kısım, $N$ çekirdek sayısı olmak üzere (ekrandan, 01:25:00):

  $$\text{speedup} \le \frac{1}{S + \frac{1-S}{N}}$$

  %75 paralel, %25 seri bir uygulamada 1 çekirdekten 2 çekirdeğe geçmek $1/(0.25 + 0.375) = 1.6$ kat hızlanma sağlar. 3 çekirdekte $1/(0.25+0.25) = 2.0$ olur (ara adım eklendi). $N \to \infty$ iken hızlanma $1/S = 4$'e yaklaşır.
- **Çoklama modelleri.** Çoktan-bire modelde kullanıcı iş parçacıklarından biri bloklayan bir iş yaparsa alttaki tek çekirdek iş parçacığı da bloklanır ve hepsi durur; yaygın değildir. Birebir model eşzamanlılığı artırır, ama her kullanıcı iş parçacığına bir çekirdek iş parçacığı yaratıldığı için ek yük getirir; bu yüzden süreç başına iş parçacığı sayısı çoğu zaman sınırlanır. Windows ve Linux bu modeli kullanır. Çoktan-çoğa modelde (örneğin 4 kullanıcı iş parçacığı 3 çekirdek iş parçacığına) biri bloklanınca diğerleri çalışmaya devam eder. İki seviyeli model çoktan-çoğaya benzer, ama önemli bir kullanıcı iş parçacığının bir çekirdek iş parçacığına bağlanmasına (bound) izin verir; örnekler IRIX, HP-UX, Tru64 UNIX, Solaris 8 ve öncesi (ekrandan, 01:30:00).
- **Pthreads.** `pthread.h` eklenir ve derlemede `-lpthread` verilir. `pthread_create` dört parametre alır: iş parçacığı kimliğinin yazılacağı adres, öznitelikler (örneğin joinable/detached), çalıştırılacak fonksiyon (`runner`) ve tek bir `void *` parametre. Örnekte `runner` parametreyi `atoi` ile tamsayıya çevirip 1'den `upper`'a kadar toplamı global `sum` değişkenine yazar ve `pthread_exit(0)` ile biter; ana iş parçacığı `pthread_join` ile bekleyip sonucu yazdırır (ekrandan, 01:35:00). Joinable iş parçacığı `pthread_join` ile beklenebilir; detached iş parçacığı ise kendi hâlinde çalışır. Varsayılan kip ortama göre değişebilir. Windows'ta `CreateThread` kullanılır ve tanıtıcı (handle) dönüş değeri olarak alınır; mantık aynıdır. Java'da `Thread` sınıfı genişletilir ya da `Runnable` arayüzü uygulanır.
- **Örtük iş parçacığı kullanımı.** Açık (explicit) iş parçacıklarında yaratma ve yönetim programcıdadır. Örtük yaklaşımda bu iş derleyici ve çalışma zamanı kütüphanelerine bırakılır: iş parçacığı havuzları, OpenMP, Grand Central Dispatch; ayrıca Intel TBB ve `java.util.concurrent` (ekrandan, 01:40:00). Kod bloğu işaretlenir, çok iş parçacıklı hâle getirme işini kütüphane yapar.
- **İş parçacığı sorunları** (ekrandan, 01:45:00).
  - `fork()`: beş iş parçacıklı bir süreçte biri `fork` çağırırsa yeni süreçte bütün iş parçacıkları mı yoksa yalnız çağıran mı olur? Bazı UNIX sistemlerinde iki farklı `fork` sürümü vardır. `exec()` çağrılırsa yeni program bütün sürecin yerine geçer.
  - Sinyal işleme: sinyal bir olayın gerçekleştiğini haber verir, büyük veri taşımaz (Ctrl+C, durdurma, `SIGUSR1`/`SIGUSR2`). Varsayılan işleyiciler değiştirilebilir. Çok iş parçacıklı süreçte sinyal ilgili iş parçacığına, bütün iş parçacıklarına, bazılarına ya da tüm sinyalleri alan tek bir iş parçacığına gönderilebilir.
  - İptal: `pthread_cancel` ile hedef iş parçacığı iptal edilir. Asenkron iptal hemen sonlandırır; ertelenmiş iptalde iş parçacığı bir iptal noktasına (cancellation point) gelince sonlanır, böylece ortak kaynaklar tutarlı bir anda bırakılır. İptal kapatılabilir (disabled) de (ekrandan, 01:50:00).
  - İş parçacığına yerel depolama: yerel değişkenlerden farklıdır; C'deki `static` gibi çağrılar arasında kalan, ama her iş parçacığına özel veridir. Özellikle örtük iş parçacığı kullanımında önemlidir.
  - Zamanlayıcı aktivasyonları: çoktan-çoğa ve iki seviyeli modellerde kullanıcı ve çekirdek iş parçacıkları arasında hafif süreç (LWP) adlı ara yapı kullanılır; her LWP bir çekirdek iş parçacığına bağlıdır. Çekirdek, iş parçacığı kütüphanesindeki upcall işleyicisine upcall ile bilgi verir (ekrandan, 01:55:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
