# Ders 2 Genişletilmiş Notu: Proseslerin Tekrarı, Prosesler Arası Haberleşme ve İş Parçacıklarına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İkinci Kaynak Kitaptan Genel Tekrar
- 2. Tek Programlama, Çoklu Programlama ve Çoklu İş Parçacığı
- 3. CPU-bound ve I/O-bound Prosesler
- 4. Proses, İz ve Durum Modelleri
- 5. Askıya Alma ve Proses Tabloları
- 6. Proses Kontrol Bloğu, Bağlam Değiştirme ve Zamanlayıcılar
- 7. Proses Oluşturma ve Sonlandırma
- 8. Prosesler Arası Haberleşme
- 9. Mesaj Geçişi
- 10. Paylaşılan Bellek, Soketler, RPC ve Borular
- 11. İş Parçacıkları (Threads)
- 12. Amdahl Yasası
- 13. Kullanıcı ve Çekirdek İş Parçacıkları, Çoklu İş Parçacığı Modelleri
- 14. İş Parçacığı Kütüphaneleri ve Pthreads
- Örnek Sorular
- Dersin Toparlaması

## 1. İkinci Kaynak Kitaptan Genel Tekrar

Dersin ilk yarısında hoca, dersin ikinci kaynağı olan William Stallings'in "Operating Systems: Internals and Design Principles" kitabının 2. bölüm slaytlarını açtı. Amaç hem önceki derslerin tekrarı hem de ana kitapta olmayan ama hocanın önemsediği bazı ayrıntıları göstermekti. Hoca bu kitabın 9. ve 10. baskıları olduğunu, yazarın donanım organizasyonu ve kriptoloji gibi alanlarda da tanınmış kitapları bulunduğunu söyledi.

İşletim sisteminin görevleri yeniden sayıldı: uygulama programlarının yürütülmesini kontrol etmek, uygulamalarla donanım arasında arayüz olmak ve kaynakları koordine etmek. Bilgisayar sisteminin katmanlı yapısında kullanıcı yalnız uygulama programlarına, programcı ise işletim sisteminin bazı özelliklerine doğrudan erişebilir. Hoca, katmanlı yapının kitaptan kitaba farklı çizilmesine şaşırılmaması gerektiğini söyledi. Bu kavramlar fizik yasaları gibi kesin değildir, ama farklı çizimler birbirine çok benzer ve birbiriyle çelişmez.

İşletim sistemi servisleri: program geliştirme ve yürütme, proseslerin senkronizasyonu, G/Ç aygıtlarına ve dosyalara erişim, sistem erişimi, hataların tespiti ve hatalara cevap (kesme mekanizması) ve muhasebe (accounting). Muhasebe; istatistik tutma, performansı izleme, gelecekteki iyileştirmeleri tahmin etme ve kullanıcılarla ilgili bilgileri saklama işlerini kapsar.

Bir bilgisayar sistemi özetle şunlardan oluşur: bir ya da daha fazla işlemci, bu işlemciyle etkileşen bellek, dış dünyadaki G/Ç aygıtlarıyla haberleşen G/Ç denetleyicileri ve kalıcı depolama. Kalıcı depolamadaki programlar belleğe yüklenir, işlemcide çalıştırılır ve çıktılar üretilir. Çekirdek (kernel, nucleus), işletim sisteminin bellekte duran ve en sık kullanılan parçasıdır. Hoca, mikroçekirdek yaklaşımında olduğu gibi çekirdeğin olabildiğince sade tutulmasının tercih edildiğini hatırlattı.

Stallings'in sistem yapısı slaytında, en üstteki kullanıcıdan en alttaki elektronik devrelere kadar 13 katmanlı bir hiyerarşi vardır: kabuk (shell), kullanıcı prosesleri, dizinler, aygıtlar, dosya sistemi, haberleşme, sanal bellek, ikincil bellek, semafor gibi ilkel prosesler, kesme yordamları, yordamlar, komut kümesi ve elektronik devreler. İşletim sisteminin görevi bu katmanlar arasındaki kontrolü sağlamaktır. Elektronik devreler hazır olduğundan işletim sistemi onları değiştiremez, yalnız onlara komut gönderir.

## 2. Tek Programlama, Çoklu Programlama ve Çoklu İş Parçacığı

### 2.1 Tek programlama

Tek programlamada (uniprogramming) program çalışırken G/Ç yapması gerekirse, örneğin klavyeden bir değer beklerse, bekleme durumuna geçer ve işlemci o süre boyunca hiçbir şey yapmaz. Bekleme bitince program kaldığı yerden devam eder. Slayttaki zaman çizgisinde A programı için "Run, Wait, Run, Wait" dizisi vardır ve slayt, işlemcinin devam etmeden önce G/Ç komutunun tamamlanmasını beklemek zorunda olduğunu söyler (ekrandan, 00:20:00).

### 2.2 Çoklu programlama

Modern işletim sistemleri çoklu programlama (multiprogramming) kullanır. A ve B programları işlemciyi zaman paylaşımıyla kullanır: A çalışırken B bekler; A, G/Ç ya da başka bir sebeple beklemeye geçince işlemci boş kalmasın diye B çalışır. Böylece birim zamanda işlemciden çıkan iş miktarı, yani verim (throughput), artar. Prosesler tek tek, peş peşe çalıştırılsaydı toplam süre $x + y + z$ olurdu; çoklu programlamada ortalama bekleme süresi belirgin biçimde azalır.

Hoca, bugünkü bilgisayarların büyük ölçüde etkileşimli işler için kullanıldığını hatırlattı: oyun, sunum ve benzeri. Etkileşim birden fazla işin aynı anda yürümesi, birbirinin çıktısını kullanması ve haberleşmesi demektir.

Uni-programming ile multiprogramming arasındaki farkı gösteren histogramlarda tek programlamada CPU, bellek, disk ve terminal kullanımı düşük ve dağınıktır; işler daha uzun sürede biter. Çoklu programlamada CPU kullanımı çok daha yüksektir ve işler daha kısa sürede tamamlanır. Hocanın aktardığı örnek tabloda işlemci kullanımı tek programlamada %22 iken çoklu programlamada %43'e çıkmıştır. <!-- BELİRSİZ: tablonun diğer satırları karede yakalanmadı; iki değer altyazıdan alındı. -->

Hoca bu çabanın sebebini hız farkıyla açıkladı: işlemci gigahertz düzeyinde çalışırken bellek ve özellikle G/Ç çok daha yavaştır. İşlemciyi belleğe ya da G/Ç'ye bağlı bırakmak onu verimsiz kullanmak demektir. Büyük veri kütüphanelerinin MapReduce gibi paralelleştirme yöntemleri de aynı amaca, işlemciden en yüksek verimi almaya hizmet eder.

> **Ders sonrası not:** Hoca belleği "megahertz", işlemciyi "gigahertz" düzeyinde, aradaki farkı da "bin kat" diye anlattı. Günümüz bellek veri yolu frekansları büyük olasılıkla bin kat değil daha küçük bir oranla geridedir; asıl fark erişim gecikmesindedir. Ana fikir, yani işlemcinin bellek ve G/Ç'den çok daha hızlı olduğu, doğrudur.

### 2.3 Çoklu iş parçacığı ve ölçekleme

Tek çekirdekli bir sistemde (fetch, decode, execute döngüsünü yürüten tek bir çekirdek) çoklu programlama, bir proses G/Ç yaparken işlemciyi diğerine vermekten ibarettir. Çok çekirdekli sistemlerde işler gerçekten hızlanır. Çoklu iş parçacığı (multithreading), bir prosesin kendi içinde eş zamanlı çalışabilen bölümlere ayrılmasıdır. En basit örnekler matris çarpımı ve iki dizinin toplanmasıdır: üçüncü dizinin her elemanı ötekilerden bağımsız hesaplanabildiği için iş $N/2$, $N/3$, $N/4$ gibi parçalara bölünebilir. Karmaşıklık hâlâ $O(N)$'dir, ama ölçekleme sayesinde iş daha kısa sürede biter.

## 3. CPU-bound ve I/O-bound Prosesler

Prosesler kabaca iki gruba ayrılır:

- **CPU-bound:** Sürekli işlemci kullanmak ister, G/Ç'ye pek ihtiyaç duymaz. Hocanın örneği: bellekteki tek bir tamsayının (ör. 100 milyon) faktöriyelini hesaplamak. Komut bir kez gelir, döngü döner, dışarıdan veri gerekmez. Proses ancak işletim sistemi onu işlemciden çıkarmak isterse çıkar.
- **I/O-bound:** İşlemciyi az, G/Ç işlemlerini çok kullanır.

Sistemde yalnız CPU-bound prosesler olursa hiçbiri beklemeye geçmez, çünkü G/Ç'ye ihtiyaçları yoktur. Çoğunluk I/O-bound seçilirse bu kez işlemci boş kalır ve G/Ç işlemleri sıkışır. Bu yüzden planlama iki türü bir arada tutmaya çalışır: biri beklerken öbürü çalışsın ve işlemci mümkün olduğunca boş kalmasın.

### 3.1 Konvoy etkisi

Dört proses (P1, P2, P3, P4) düşünelim ve hepsi CPU-bound olsun. P1 biraz çalışır, kuyruğun sonuna geçer; sıra P2, P3, P4, P1 olur ve bu düzen hiç değişmeden sürer. Buna konvoy etkisi (convoy effect) denir. Planlama yapalım derken aslında plansızlık oluşur, çünkü öncelikli bir prosesin araya girip işini bitirmesi mümkün olmaz. Aynı durum I/O-bound prosesler için de geçerlidir: prosesler örneğin ekran kartını kullanacaksa, kuyruk bu kez ekran kartının önünde oluşur. Performans için en doğrusu iki türün karışık olmasıdır.

## 4. Proses, İz ve Durum Modelleri

### 4.1 Bellekteki proses

Proses belleğe belli bir düzene göre yerleşir: program kodu, veri ve bağlam (context) bölümleri. Program kodu bölümünde yalnız sizin yazdığınız kod yoktur; program durum sözcüğü (PSW) gibi bayrak yazmaçları ve diğer yazmaç değerleri de prosesle birlikte saklanmalıdır. Slayttaki "Typical Process Implementation" şeklinde ana bellekte bir proses listesi, A ve B proseslerinin bağlam, veri ve kod bölümleri ile işlemcide proses indeksi, program sayacı (PC), taban (base) ve sınır (limit) yazmaçları gösterilir (ekrandan, 00:30:00). Bunlara ek olarak her proses için bir proses kontrol bloğu (PCB) tutulur; bu, prosesin kimliğini, durumunu ve sahip olduğu tanımlayıcıları içeren bir veri yapısıdır.

### 4.2 Prosesin izi (trace)

Bir prosesin hangi satırdan başlayıp hangi satıra kadar yürüyeceği de işletim sisteminin kontrolündedir. Program sayacı, örneğin 8000 adresinden başlandığını gösterir. Hoca burada fiziksel adres ile göreli (relative) adres ayrımını hatırlattı: proses için kendi başlangıcı 0 noktasıdır, belleğin gerçek fiziksel adresi ise farklıdır; bu konu bellek yönetiminde ayrıntılı işlenecek. Örnek izlerde bir proses 5000'den, diğeri 8000'den başlar. Birleşik izde bir proses çalışır, zaman aşımı (timeout) olur ve sıra diğerine geçer; bir başkası G/Ç isteğinde bulunur, beklerken sıra yine değişir. Bu geçişler bağlam değiştirmedir.

### 4.3 İki durumlu model

Silberschatz slaytlarında olmayan iki durumlu modelde proses ya çalışıyordur (Running) ya da çalışmıyordur (Not Running). Proses sisteme girer (Enter), dispatcher onu işlemciye alır (Dispatch), işlemciden çıkarılır (Pause) ya da sonlanır (Exit) (ekrandan, 00:35:00). Çalışmayan prosesler bir kuyrukta bekler. İşlemciden çıkma sebebi G/Ç beklemek, işletim sisteminin "yeter" demesi ya da bir istisna (exception) olabilir. Kuyrukta P1, P2, P3 sırayla işletime alınır; çıkan P1 kuyruğun sonuna geçer.

### 4.4 Beş durumlu model ve dispatcher

Günümüzde kullanılan beş durumlu modelde New, Ready, Running, Blocked ve Exit durumları vardır. Hoca, Stallings'in şeklinin ana kitaptakiyle birebir aynı olmadığını, herkesin işletim sistemini aynı biçimde kurguladığı bir standart bulunmadığını, ama sistemlerin birbirine benzetildiğini söyledi.

Örnek bir izde çalışan proses belli bir süre sonra işletim sistemi tarafından çıkarılır ve ready kuyruğuna girer. Ardından dispatcher işlemciye girer. Dispatcher, prosesleri işlemciye yüklemekle görevli bir programdır. B prosesini yükler; B bloklanarak çıkar. Dispatcher yeniden gelir, C'yi yükler; C çıkar, dispatcher A'yı yükler. Yani her proses çıkışından sonra dispatcher çalışır ve sıradaki prosesi yükler. Sıradaki prosesin belirlenmesine kısa vadeli zamanlama (short-term scheduling) denir.

Running durumundan çıkışlar şunlardır: G/Ç yapmak ya da bir süre beklemek için Blocked'a geçmek, kesme (interrupt) ile Ready'ye dönmek ve işi bitince Exit'e gitmek. Kesmenin de birden fazla kaynağı vardır; donanım ve yazılım kesmeleri olabilir.

### 4.5 Birden fazla kuyruk ve timeout

Ready kuyruğunun yanında G/Ç için bloklanmış prosesler kuyruğu vardır. Daha genel hâlde her olay için ayrı bir kuyruk tutulur: ekran kartı kuyruğu, klavye kuyruğu gibi. Slaytta proses kabul edilip (Admit) ready kuyruğuna girer, dispatch ile işlemciye geçer, işi bitince bırakılır (Release); timeout olursa ready kuyruğuna döner; bir olayı bekliyorsa ilgili olay kuyruğuna (Event 1 Queue, Event 2 Queue, ..., Event n Queue) girer ve olay gerçekleşince (Event Occurs) ready kuyruğuna geri gelir (ekrandan, 00:40:00).

Hoca timeout'u market kasası benzetmesiyle anlattı. Tek kasada A'nın 8, B'nin 5, C'nin 10 birimlik alışverişi vardır (tahtada A 8, B 5, C 10 yazılı; ekrandan, 00:40:00). Klasik yaklaşımda A işini bitirip çıkar, sonra B, sonra C. Bugün markette sık gördüğümüz bir uygulama da "B, senin işin az, sen önden geç" demektir; böylece ortalama bekleme süresi azalır. Adil bir planlayıcı ise herkesten turda 3 parça alır:

- 1. tur: A'nın 8 biriminden 3'ü alınır, 5 kalır; B'nin 5 biriminden 3'ü alınır, 2 kalır; C'nin 10 biriminden 3'ü alınır, 7 kalır.
- 2. tur: A'ya 2 kalır; B'nin kalan 2 birimi alınır ve B çıkar; C'ye 4 kalır.

Turlar arasında kimin ne kadar işi kaldığının karışmaması için bu bilgiler PCB'de, yani ana bellekte saklanır. Her 3 birimlik süre (3 saniye, 3 saat çevrimi, birim olarak ne denirse) dolduğunda prosesin işlemciden alınıp ready kuyruğuna gönderilmesi timeout'tur. Olay kuyruğuna geçmenin sebebi timeout değildir; timeout prosesin sırasının bittiğini gösterir. Olay kuyruğu G/Ç ya da kesmelerle ilgilidir.

> **Ek bilgi (derste anlatılmadı):** Turda sabit süre veren bu yaklaşım, CPU zamanlama bölümünde "round robin" adıyla, kısa işi öne alan yaklaşım ise "shortest job first" adıyla işlenir. Burada 3 birimlik tur süresi zaman kuantumudur (time quantum).

## 5. Askıya Alma ve Proses Tabloları

### 5.1 Askıya alınan prosesler

Askıya alınan (suspend) bir prosesle iki şey yapılabilir. Ana bellekte yer varsa orada tutulur. Bellek kalabalıksa, başka prosesler gelecekse ya da daha acil prosesler varsa diske yazılır. Swap out bellekteki prosesin diske, swap in diskteki prosesin belleğe taşınmasıdır.

Bir askı durumlu modelde New, Ready, Running, Blocked ve Exit'e ek olarak bir Suspend durumu vardır: bekleyen proses boşuna bellekte tutulmasın diye askıya alınabilir, askı bitince yeniden ready kuyruğuna döner. İki askı durumlu modelde bu ikiye ayrılır: hazır ama askıda (Ready/Suspend) ve bloklu ve askıda (Blocked/Suspend). Yeni gelen proses önceliğine göre doğrudan ready kuyruğuna ya da önce askıdaki hazır kuyruğuna alınabilir; çalışan proses de doğrudan askı durumuna geçebilir. Hoca bu modellerin "Unix böyledir, Windows böyledir" denebilecek kesin yapılar olmadığını, genel yaklaşımlar olduğunu vurguladı.

### 5.2 Askıya alma sebepleri

Slayttaki tablo (ekrandan, 00:45:00):

| Sebep | Açıklama |
|---|---|
| Swapping | İşletim sistemi, çalışmaya hazır bir prosesi getirmek için yeterli ana belleği boşaltmalıdır. |
| Diğer işletim sistemi sebebi | İşletim sistemi bir arka plan ya da yardımcı prosesi veya sorun çıkardığından şüphelenilen bir prosesi askıya alabilir. |
| Etkileşimli kullanıcı isteği | Kullanıcı, hata ayıklama ya da bir kaynağın kullanımı için bir programın yürütülmesini askıya almak isteyebilir. |
| Zamanlama | Periyodik çalışan bir proses (ör. muhasebe ya da sistem izleme) bir sonraki zaman aralığını beklerken askıya alınabilir. |
| Ebeveyn proses isteği | Ebeveyn, bir alt prosesi incelemek, değiştirmek ya da alt proseslerin faaliyetlerini koordine etmek için askıya almak isteyebilir. |

Hoca ebeveyn isteği için şunu ekledi: bir ebeveynin oluşturduğu proses iseniz ebeveyn sizi öldürmek, bekletmek ya da `wait` yaptırmak isteyebilir.

### 5.3 Proses tabloları

İşletim sistemi bellek, G/Ç, dosya ve proses tabloları tutar. Proses tablosu, yani PCB, şunları içerir: prosesin kimliği, durumu ve bellekteki fiziksel yeri. Hoca bir prosesin kendi göreli 0 adresi ve maksimum adresi olduğunu, ama ayrıca fiziksel adres bilgisinin de tutulması gerektiğini tekrarladı. Prosesin görüntüsünde (process image) programın kendisi, veri alanı, yığın (stack) alanı ve PCB bulunur.

PCB'deki bilgiler: tanımlayıcı (proses kimliği), yazmaç bilgileri (kontrol ve durum yazmaçları, yığın işaretçisi), durum bilgisi, varsa öncelik ve zamanlama bilgisi ve haberleşme için kullanılan dosya tanımlayıcıları. Elde bayrağı (carry flag), işaret bayrağı (sign flag) gibi durum yazmacı bitleri de prosesin adres uzayında saklanmak zorundadır. Hoca bu işlerin işletim sisteminin muhasebe görevi altında da sayılabileceğini söyledi. Yürütme kullanıcı modu ve çekirdek (ayrıcalıklı) modu olarak ikiye ayrılır.

## 6. Proses Kontrol Bloğu, Bağlam Değiştirme ve Zamanlayıcılar

### 6.1 Proses ve bellekteki yerleşimi

İkinci yarıda hoca Silberschatz slaytlarına döndü. Proses eskiden toplu iş sistemlerinde "job" diye anılırdı; job, task ve process birbirinin yerine kullanılır. Program pasif bir varlıktır, proses ise aktiftir. Bir program grafik arayüzden tıklanarak, komut satırından çağrılarak ya da eskiden delikli kart sisteme tanıtılarak prosese dönüşür. Proses denince akla bir yürütme akışı gelmelidir: `main` ile başlayıp `return 0` ile biten akış. Bu akış kendi içinde birkaç parçaya bölünürse çoklu iş parçacığı (multi-thread) olur.

Proses bellekte 0 adresinden maksimum adrese kadar düzenlenir. Yığın (stack) yukarıdan aşağıya, öbek (heap) aşağıdan yukarıya doğru büyür. Veri bölümünde ilk değer verilmiş ve verilmemiş statik değişkenler ile global değişkenler, metin (text) bölümünde programın kodu bulunur. Fonksiyon çağrılarında yığına önce `main`in yerel değişkenleri yerleşir; `main`den F çağrılınca F gelir, F'den G çağrılınca G gelir. G dönünce yığından çıkar, F'ye dönülür; F bitince `main`e dönülür ve `main` de bitince yığın boşalır.

### 6.2 PCB bir veri yapısıdır

Hoca PCB'yi öğrenci bilgi sistemine benzetti: dört yıl boyunca her dönemdeki durumunuz ve notlarınız bir veri tabanında, yani bir veri yapısında saklanır. Proses için de böyle bir veri yapısı tutulur. Hiçbir şey kayıtsız değildir.

### 6.3 Bağlam değiştirme

Bir proses çalışırken bir kesme ya da sistem çağrısı gelir (ör. dispatcher için). İşletim sistemi P0'ın durumunu PCB0'a kaydeder, sonra PCB1'den P1'in durumunu yükler ve P1 çalışmaya başlar. P1 için bir kesme geldiğinde durum PCB1'e kaydedilir, PCB0'dan geri yüklenir ve P0 kaldığı yerden devam eder (ekrandan, 00:55:00). Kaydetme ve yükleme sırasında iki proses de boştadır (idle). Hoca bekleme süreleri ne kadar azsa etkileşimin o kadar yüksek olduğunu hatırlattı.

Bağlam değiştirme bir ek yüktür (overhead). Bazı donanımlar birden fazla yazmaç takımı sunarak bu süreyi azaltır. Böyle bir destek yoksa PCB ana belleğe yazılır ve oradan okunur.

### 6.4 Thread kontrol bloğu

Yürütme akışının her birine iş parçacığı (thread) denir: önce `a = 5`, sonra `a++` gibi sıralı ilerleyen akış. Birden fazla thread varsa her birinin kendine özgü bilgileri thread kontrol bloğunda (TCB) tutulur. Prosesin global verileri ortaktır, thread'e özgü olanlar TCB'de saklanır.

### 6.5 Proses zamanlama ve Linux'ta proses temsili

Proses zamanlama (scheduling), işlemciyi en yüksek verimle kullanmak için iş kuyruğu (job queue), hazır kuyruğu (ready queue) ve aygıt kuyruklarını (device queues) yönetmektir. Hoca bunu bir benzin istasyonu ya da alışveriş merkezindeki sıralara benzetti; prosesler bir kuyruktan çıkıp ötekine girer, işini tamamlayana kadar bu döngü sürer. Hoca "schedule" için "senkronizasyon" yerine "planlama" demenin daha doğru olduğunu belirtti.

Linux'ta proses, C dilinde `task_struct` yapısıyla temsil edilir (ekrandan, 01:00:00):

```c
pid_t pid;                    /* process identifier */
long state;                   /* state of the process */
unsigned int time_slice;      /* scheduling information */
struct task_struct *parent;   /* this process's parent */
struct list_head children;    /* this process's children */
struct files_struct *files;   /* list of open files */
struct mm_struct *mm;         /* address space of this process */
```

Bu yapılar çift yönlü bağlı liste ile birbirine bağlanır ve `current` işaretçisi o an çalışan prosesi gösterir. Prosesin ebeveyni genelde vardır, çocukları her zaman olmaz. Hiçbir şey yapmasanız bile prosesin dosya tanımlayıcıları vardır: stdin 0, stdout 1, stderr 2 (tahtada yazılı; ekrandan, 01:00:00). `printf` stdout'u, `scanf` stdin'i, bir hata durumu stderr'i kullanır.

Ready kuyruğunda örneğin önce 7. proses, sonra 2. proses bekler; yeni gelen proses kuyruğun sonuna eklenir. Kuyruk tek ya da çift yönlü olabilir; veri yapısı değişebilir ama mantık aynıdır. Diskten belleğe gelecek prosesler ve terminali bekleyen prosesler için de kuyruklar vardır.

### 6.6 Zamanlayıcılar

Hoca, prosesin oluşturulduğunda belleğe tamamen yüklendiği izleniminin yanlış olabileceğini belirtti. Prosesin bir kısmı sanal bellekte kalabilir; swapping mekanizması bununla ilgilidir.

- **Kısa vadeli zamanlayıcı (short-term):** CPU'ya gelecek sonraki prosesi belirler.
- **Uzun vadeli zamanlayıcı (long-term):** Kalıcı bellekten ana belleğe, dolayısıyla ready kuyruğuna getirilecek prosesi belirler. Çoklu programlamanın derecesini kontrol eder. Konvoy etkisi olmaması için I/O-bound ve CPU-bound prosesleri dengeli seçmelidir; ikisi dengeli seçilirse iyi bir proses karışımı elde edilir.
- **Orta vadeli zamanlayıcı (medium-term):** Swapping mekanizmasının genel adıdır. Gerektiğinde belleği boşaltmak için prosesleri diske taşır ve geri getirir.

Hoca mobil sistemlerdeki çoklu görev konusunun okunmasını önerdi; orada kaynaklar daha kısıtlı olduğu için belleğin daha etkin kullanılması gerekir.

## 7. Proses Oluşturma ve Sonlandırma

### 7.1 Ebeveyn ve çocuk

Bir proses ebeveyn proses tarafından oluşturulur. Siz çift tıklayarak bir program açtığınızda bile onu başlatan bir prosestir. Her prosese bir kimlik (PID) verilir. Hoca PID sayısının sınırlı olduğunu, ama günümüz sistemlerinde bunu dolduracak bir durumun pek olmadığını söyledi.

Kaynak paylaşımı için üç seçenek vardır: ebeveyn ve çocuk bütün kaynakları paylaşır; çocuk ebeveynin kaynaklarının bir alt kümesini paylaşır; hiçbir şey paylaşılmaz. Yürütme açısından ebeveyn ve çocuk eş zamanlı çalışabilir ya da ebeveyn çocuk sonlanana kadar bekler. Bunun aksi olursa zombi ve yetim prosesler ortaya çıkar.

Adres uzayı açısından çocuk ebeveynin kopyasıdır ya da çocuğa yeni bir program yüklenir. Unix'te `fork()` yeni bir proses oluşturur; `exec()` ise `fork()` sonrası prosesin bellek alanını yeni bir programla değiştirmek için kullanılır. Slayttaki şekilde `fork()` sonrası ebeveyn `wait` durumuna gider; çocuk `exec()` ile başka bir program çalıştırır, `exit()` ile biter, ebeveyn de beklemeden çıkıp devam eder (resumes) (ekrandan, 01:20:00).

Hoca `fork` sonrası değişkenleri şöyle anlattı: `fork`tan önce `x = 8` gibi atamalar yapılmışsa, `fork` sonrası iki proseste de x vardır ama farklı bellek yerlerindedir. Birinde yapılan değişiklik normalde ötekini etkilemez. Dönüş değerine göre ayrıştırma yaparak bir kod bloğunu ebeveynin, başka bir bloğu çocuğun çalıştırmasını sağlayabilirsiniz.

### 7.2 fork dönüş değeri ve wait

`fork` bir sistem çağrısıdır, sıradan bir fonksiyon değildir. Dönüş değeri bir PID değişkenine alınır ve buna göre ayrıştırma yapılır:

- `pid < 0`: Hata. Yer ya da yetki yoktur veya başka bir sorun vardır.
- `pid == 0`: Çocuk prosestesiniz.
- `pid > 0`: Ebeveyn prosestesiniz; değer oluşturulan çocuğun PID'sidir. Bu numara ebeveynin PCB'sindeki çocuklar listesine de yazılır.

Ebeveyn `wait` çağırmalıdır; yani kendisine bağlı çocuklar sonlanmadan sonlanmamalıdır. Slayttaki `wait(NULL)` yerine bir değişkenin adresi verilirse çocuğun çıkışta döndürdüğü değer o değişkene yazılır. Windows'ta aynı iş Win32 API'deki `CreateProcess` ile yapılır; slayttaki örnek Paint programını çalıştırır. Hoca derste daha çok `fork` kullanılacağını söyledi. Bir başka slaytta çocuk `ls` komutunu çalıştırır, ebeveyn çocuğu bekler ve sonunda tamamlandığını yazar.

### 7.3 Basit fork ve kendini tanıma örneği

Koşulsuz bir `fork` örneğinde `fork`tan önceki mesaj bir kez, sonraki mesaj iki kez yazdırılır. Hangisinin önce yazılacağı bilinemez, çünkü iki prosesten hangisinin ready kuyruğuna önce varacağı belli değildir.

**Soru:** Ebeveyn ready kuyruğuna önce varabilir mi? **Cevap:** Varabilir, ama çocuk da varabilir; bunun garantisi yoktur. Arada başka bir prosese sıra verilmiş olabilir. Bu yüzden prosesler dönüş değerine göre ayrıştırılır.

"Self Identification" örneği (ekrandan, 01:25:00):

```c
#include <stdio.h>
#include <unistd.h>

int main ( void ) {
        int forkResult;

        printf("process id : %i\n",getpid());
        forkResult = fork();
        printf("process id : %i - result : %d\n",
                getpid(), forkResult);

        return 0;
}
```

Terminal çıktısı:

```text
process id : 2682
process id : 2682 - result : 2683
process id : 2683 - result : 0
```

İlk satırı `fork`tan önce tek proses yazar. Ebeveyn kendi PID'sini (2682) ve `fork` sonucunu, yani çocuğun PID'sini (2683) yazar. Çocuk kendi PID'sini (2683) ve 0 yazar, çünkü çocukta `fork` 0 döndürür. Çocukta üçüncü bir değer olarak `getppid()` yazdırılırsa ebeveynin PID'si 2682 görülür. Hoca gerçek programlarda bu ayrıştırmanın tek satırlık `printf` yerine ebeveyn için bir F, çocuk için bir G fonksiyonu çağırarak yapılacağını söyledi.

`exec` ailesinin 7-8, belki 10 farklı sürümü vardır ve uygulama derslerinde gösterilecektir. `exec`, başka bir programı alıp mevcut prosesin içine yüklemek gibi düşünülebilir. Slayttaki örnekte `ls` komutu çalıştırılmış; dizin bulunamadığı ya da yetki olmadığı için hata vermiş, ama `printf` ve `exec` satırlarının çalıştığı görülür.

### 7.4 Proses ağacı ve sonlandırma

Linux'ta her şey `init` prosesinden türer; her prosesin çocukları, onların da çocukları vardır ve bir ağaç oluşur. Proses `exit` sistem çağrısıyla normal biçimde, `abort` ile anormal biçimde sonlanır. Çocuk sonlanırken bir değer döndürürse ebeveyn bunu `wait` ile alabilir. `exit`, kaynakları serbest bırakma ve dosyaları kapatma gibi çıkış işlerini yapan bir sistem çağrısıdır.

- **Zombi:** Çocuk ölmüş ama ebeveyn onu `wait` ile beklemiyorsa.
- **Yetim (orphan):** Ebeveyn `wait` çağırmadan ölmüşse çocuk yaşamaya devam eder ve `init` gibi bir üst proses tarafından sahiplenilir ("evlat edinilir").

"Zombie example: non-terminating child" slaytı (ekrandan, 01:30:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>

int main ( void ) {

        if(fork())  {  // Parent
                printf("Running parent, pid : %i\n",getpid());
                exit(0);
        } else  {    // Child
                printf("Terminating child, pid : %i\n", getpid());
                while(1);
        }

        exit (0);
}
```

`ps -ef | grep Zombie` çıktısında `./Zombie2` prosesi görünür ve ebeveyn PID sütununda 1 yazar.

> **Ders sonrası not:** Bu örnekte sonlanan ebeveyndir; çocuk `while(1)` ile çalışmaya devam eder ve ebeveyn PID'sinin 1 olması onun `init` tarafından sahiplenildiğini gösterir. Yukarıdaki tanımlara göre bu bir yetim proses örneğidir, zombi değildir.

Hoca bir sonraki örnekte beş kez `fork` yapıldığını, her çocuğun `exit` ile `100 + i` gibi bir değer döndürdüğünü ve ebeveynin bu değerleri `wait` ile topladığını gösterdi. Bu örnekte çocukların ömrünü bitirip değer döndürmesi ve en son ebeveynin çıkması görülür. <!-- BELİRSİZ: hoca bir an "2 üzeri 5'e kadar gider" dedi; slayttaki kodun döngü yapısı karede yakalanmadı. -->

### 7.5 Çok prosesli tarayıcı

Tarayıcılar bunun güzel bir örneğidir. Bir tarayıcı açıldığında arkada birkaç proses birden çalışır, çünkü DNS sorguları, HTML sayfalarının yorumlanması gibi pek çok iş vardır. Google Chrome'da bir tarayıcı prosesi, HTML ve JavaScript'i işleyen bir render prosesi ve eklentiler için bir proses bulunur. Bu proseslerin her birinin de çok sayıda thread'i olabilir; örneğin eklenti prosesinin 20 thread'i olabilir.

## 8. Prosesler Arası Haberleşme

Hoca bu kısımdaki ilk kavramların ilke ve strateji düzeyinde olduğunu, altlarında sürekli güncellenen teknik ayrıntılar bulunduğunu belirtti.

Bir sistemdeki prosesler bağımsız olabilir ya da birbiriyle etkileşebilir. Örneğin telefonda bir veri tabanı prosesi ve bir uygulama prosesi vardır; uygulama veri tabanına sorgu gönderir ve cevap alır. Haberleşme başka bir bilgisayarla da olabilir. Haberleşmenin faydaları: bilgi ve kaynak paylaşımı, hesaplamanın hızlanması, modülerlik ve kullanım kolaylığı.

İki temel model vardır (ekrandan, 01:35:00):

- **Paylaşılan bellek (shared memory):** Her prosesin bellekte kendine ait izole bir yeri vardır. İşletim sisteminin kontrolünde bu ikisinin dışında ortak bir bölge oluşturulur. Gönderilecek veri buraya yazılır, alınacak veri buradan okunur. Haberleşme tek ya da çift yönlü olabilir. Bu bölge çekirdeğin dışında, kullanıcı alanındadır.
- **Mesaj geçişi (message passing):** Çekirdek düzeyinde bir mesaj kuyruğu ve bir protokol belirlenir. A prosesi B'ye veri gönderecekse veriyi ve alıcıyı çekirdeğe iletir (`send`); çekirdekte B için hazır bir alma (`receive`) rutini vardır. Çok sayıda mesaj gelebileceğinden mesajlar bir kuyruğa alınır.

Kağıt üzerinde paylaşılan bellek daha hızlıdır, çünkü mesaj geçişinde her işlem çekirdeğe gitmeyi gerektirir. Hoca bu karşılaştırmanın bu bilgilerle gerçekte yapılamayacağını, yalnız kavramsal olduğunu vurguladı.

### 8.1 Üretici-tüketici paradigması

Bu tür haberleşmenin çok yaygın kullanıldığı bir paradigma vardır: bir yerde bir kaynak üretiliyorsa başka bir yerde tüketilmelidir. Hoca bunu ekonomideki arz ve talep dengesine benzetti. Örnek: bir otobüs bileti başka bir proses tarafından tanımlanmadan siz onu satın alamazsınız; bir mesajı okumak için birinin onu üretmiş olması gerekir. Üretilenler bir tampona (buffer) yazılır.

- **Sınırsız tampon (unbounded buffer):** Sürekli üretim ve sürekli tüketim. Pratikte pek karşılığı yoktur, ama teorik olarak ve simülasyon için düşünülür.
- **Sınırlı tampon (bounded buffer):** Belli boyutta bir bellek bölgesi vardır; bir proses yazar, diğeri tüketir.

Sınırlı tampon örneğinde paylaşılan veri `BUFFER_SIZE` boyutlu bir dizidir; `in` ve `out` başlangıçta 0'dır. İndisler C gösteriminde 0'dan `BUFFER_SIZE - 1`'e kadar gider. Üretici, tampon doluysa hiçbir şey yapmaz ve bekler; dolu değilse ürettiği öğeyi tampona ekler ve `in`'i bir ilerletir. Tüketici `in` ile `out` eşitse, yani tampon boşsa bekler; boş değilse `out` konumundaki öğeyi alır, tüketir ve `out`'u bir ilerletir. Bu işlemler sürekli tekrarlanır.

> **Ek bilgi (derste anlatılmadı):** Silberschatz'taki bu çözümde tampon `((in + 1) % BUFFER_SIZE) == out` olduğunda dolu sayılır. Bu yüzden `BUFFER_SIZE` boyutlu dizide aynı anda en fazla `BUFFER_SIZE - 1` öğe tutulabilir.

## 9. Mesaj Geçişi

### 9.1 İletişim bağlantısı ve tasarım soruları

Paylaşılan bellek daha kolaydır, mesaj geçişi biraz daha karışıktır. Mesaj geçişinde iki proses ortak bir değişkene başvurmadan, sistem çağrılarıyla haberleşir. Temel iki işlem vardır: `send(mesaj)` ve `receive(mesaj)`. Mesaj boyutu sabit ya da değişken olabilir.

P ve Q haberleşmek isterse aralarında bir iletişim bağlantısı (communication link) kurmaları ve mesajları `send`/`receive` ile değiş tokuş etmeleri gerekir. Gerçekleştirme soruları (ekrandan, 01:40:00):

- Bağlantılar nasıl kurulur?
- Bir bağlantı ikiden fazla prosesle ilişkilendirilebilir mi?
- Her haberleşen ikili arasında kaç bağlantı olabilir?
- Bağlantının kapasitesi nedir?
- Bağlantının taşıyabileceği mesaj boyutu sabit mi, değişken mi?
- Bağlantı tek yönlü mü, çift yönlü mü?

İşletim sistemleri bu soruları yanıtlayan farklı çözümler üretmiştir ve bu çözümler zamanla gelişmiştir. Bağlantının fiziksel gerçekleştirmesi paylaşılan bellek, donanım veri yolu ya da ağ olabilir. Mantıksal olarak ise doğrudan ya da dolaylı, senkron ya da asenkron, otomatik ya da açık tamponlamalı olabilir.

Hoca burada paylaşılan belleğe bir örnek verdi: global değişken kullanmak en basit paylaşılan bellek yaklaşımıdır. Biri global değişkeni artırır, öbürü azaltır. Bu durumda haberleşme sizin kontrolünüzdedir. Bu yüzden özellikle çok iş parçacıklı programlarda global değişken kullanılmaması önerilir; asıl problem bu değişkenlere eş zamanlı erişimdir. Senkronizasyon ayrıntıları ileriki bölümlerde işlenecek.

> **Ders sonrası not:** Hoca önce "en basit message passing örneği global değişken kullanmak" dedi, hemen ardından bunu "basit bir shared memory yaklaşımı" diye düzeltti. Global değişken örneği paylaşılan bellek modeline aittir.

### 9.2 Doğrudan iletişim

Doğrudan iletişimde (direct communication) prosesler birbirini açıkça adlandırır: `send(P, mesaj)` P'ye mesaj gönderir, `receive(Q, mesaj)` Q'dan mesaj alır. Bağlantı otomatik kurulur, her bağlantı tam olarak bir prosesler ikilisiyle ilişkilidir ve her ikili arasında tam bir bağlantı vardır. Bağlantı tek yönlü olabilir, ama genellikle çift yönlüdür.

### 9.3 Dolaylı iletişim

Dolaylı iletişimde (indirect communication) mesajlar posta kutularına (mailbox, port olarak da anılır) gönderilir ve oradan alınır (ekrandan, 01:45:00). P, mesajını posta kutusuna gönderir; Q belli aralıklarla ya da kesmeyle bilgilendirilerek posta kutusundan alır. Hoca bunun daha çok tercih edilen yöntemlerden biri olduğunu söyledi.

- Her posta kutusunun benzersiz bir kimliği vardır.
- Prosesler ancak bir posta kutusunu paylaşıyorlarsa haberleşebilir.
- Bağlantı ancak prosesler ortak bir posta kutusunu paylaşıyorsa kurulur.
- Bir bağlantı birden fazla prosesle ilişkilendirilebilir.
- Her prosesler ikilisi birden fazla bağlantıyı paylaşabilir.
- Bağlantı tek ya da çift yönlü olabilir.

İşlemler: yeni bir posta kutusu (port) oluşturmak, posta kutusu üzerinden mesaj göndermek ve almak, posta kutusunu yok etmek. Tek bir bilgisayarda P'nin, Q'nun ve çekirdeğin yeri bellektedir; ama posta kutusu yaklaşımı yalnız tek bilgisayardaki prosesler için değil, bilgisayarlar ve sistemler arası haberleşme için de kullanılabilir.

Sorun şudur: P1 posta kutusuna gönderir, P2 ve P3 alır. Mesajı kim alacaktır? Mesaj okunur okunmaz mı silinir, yoksa başkası da okuyabilir mi? Önerilen çözümler:

- Bir bağlantıyı en fazla iki prosesle ilişkilendirmek. P1 gönderiyorsa yalnız biri alır ve okur okumaz mesaj silinir.
- Aynı anda yalnız bir prosesin `receive` yapmasına izin vermek; kim önce davranırsa o alır.
- Alıcıyı sistemin keyfi olarak seçmesine izin vermek ve göndericiye mesajın kim tarafından alındığını bildirmek (ör. "mesajın P3 tarafından alındı").

Hoca bunların kod düzeyinde değil, tamamen kavram düzeyinde konular olduğunu vurguladı.

### 9.4 Senkronizasyon: bloklayan ve bloklamayan

Mesaj geçişi senkronizasyon gerektirir ve bu iki türlüdür:

- **Bloklayan (senkron) send:** Gönderici, mesaj alınana kadar bloklanır ve başka bir işe geçemez.
- **Bloklayan receive:** Alıcı, mesaj gelene kadar bloklanır. Bu bir yavaşlama demektir.
- **Bloklamayan (asenkron) send:** Gönderici mesajı gönderir ve işine devam eder; gerektiğinde uyarılır.
- **Bloklamayan receive:** Alıcı ya geçerli bir mesaj ya da boş (null) bir mesaj alır.

Hoca burada da kesme mekanizmasının devreye girdiğini belirtti; aksi hâlde sürekli "mesaj var mı" diye gidip bakmak gerekirdi ve bu yavaşlatıcı olurdu. Farklı kombinasyonlar mümkündür. Hem send hem receive bloklayansa buna randevu (rendezvous) denir.

Mesaj geçişiyle üretici-tüketici problemi önemsizleşir (ekrandan, 01:50:00):

```c
message next_produced;
while (true) {
    /* produce an item in next produced */
    send(next_produced);
}

message next_consumed;
while (true) {
    receive(next_consumed);
    /* consume the item in next consumed */
}
```

Üretici nesne üretip gönderir, tüketici alır ve bu sonsuza kadar sürer. Alıcı mesaj alamazsa bekler.

### 9.5 Tamponlama

Bağlantıya bağlı bir mesaj kuyruğu üç biçimde gerçekleştirilebilir:

- **Sıfır kapasite:** Kuyrukta mesaj bekleyemez; gönderici alıcıyı beklemek zorundadır (randevu).
- **Sınırlı kapasite (bounded capacity):** Kuyruk belli uzunluktadır; doluysa gönderici bekler.
- **Sınırsız kapasite:** Gönderici hiç beklemeden ürettikçe gönderir.

Hoca gerçek hayatta en çok karşılaşılanın sınırlı kapasite olduğunu söyledi.

## 10. Paylaşılan Bellek, Soketler, RPC ve Borular

### 10.1 POSIX paylaşılan bellek

POSIX sistemlerde paylaşılan bellek örneklerine internette kolayca ulaşılabilir. Örneğin bir program öbürüne 'A' (65) gönderir, öbürü bunu küçük harfe ('a', 97) çevirip geri gönderir; basit mesajlaşma uygulamaları da benzer çalışır. Üretici proses bir paylaşılan bellek nesnesi oluşturur, bellekten yer ayırır ve `sprintf` ile buraya yazar. Tüketici aynı nesneye bağlanır, `%s` biçimiyle okur ve işi bitince bağlantıyı koparır. Hoca bunu C'de ya da Java'da dosya okumaya benzetti: önce `fopen` gibi bir fonksiyonla bağlantı kurulur; buradaki yapıların bir kısmı çekirdek tarafında, bir kısmı kullanıcı alanında oluşturulur. Mesaj kuyruklarıyla `send`/`receive` sistem çağrılarına dayanan sürümleri de vardır.

### 10.2 Windows ALPC

Windows'ta mesaj geçişi gelişmiş yerel yordam çağrısı (advanced local procedure call, ALPC) ile yapılır. Bu yalnız aynı sistemdeki prosesler arasında çalışır. Bir bağlantı portu oluşturulur, iki uygulama bu port üzerinden bağlantı kurar ve veri aktarır.

### 10.3 Soketler

İstemci-sunucu sistemlerinde haberleşme artık tek bilgisayardaki iki uygulama arasında değildir. Bir sunucu (backend) ve ona istek gönderen istemciler vardır. Kullanılan yöntemler: soketler, uzak yordam çağrısı (RPC), borular ve Java'daki uzak yöntem çağrısı (RMI).

Soket, taşıma katmanıyla ilgilidir. A bilgisayarı B bilgisayarıyla haberleşirken yalnız IP adresleri yetmez; A'daki uygulamanın B'deki doğru uygulamayla bağlanması gerekir. Hoca bunu bir bankanın mobil uygulamasıyla örnekledi: sunucudan gelen bakiye bilgileri neden başka bir mesajlaşma uygulamasına değil de bankanın uygulamasına gelir? Çünkü haberleşme, cihazın IP adresi ile o cihazdaki uygulamanın port numarasının birleştirilmesiyle (soket) yapılır. Her uygulamaya ayrı bir port tahsis edilir ve iletişim iki soket arasında gerçekleşir. 1024'ün altındaki portlar standart servisler için kullanılır; web sunucuları 8080 gibi portlar kullanabilir. İstemciden sunucuya giden isteğe request, dönen cevaba response denir.

Slayttaki örnekte bir tarih sunucusu soket oluşturur, sürekli istemci bekler ve gelen istemciye tarihi yazar. İstemci de soket oluşturur, istekte bulunur ve dönen cevabı okur. Hoca TCP ve UDP soket programlamanın ağ dersinde ayrıntılı işleneceğini söyledi.

### 10.4 RPC

Uzak yordam çağrısı (remote procedure call) vekil (proxy) yapılarla kullanılan bir tekniktir. Hoca bunun ağ konusu olduğu için ayrıntısına girmedi.

### 10.5 Borular (pipes)

Aynı makinedeki iki proses arasında ebeveyn-çocuk ilişkisi varsa ortak bellek alanları ve tanımlayıcıları vardır. Bu ilişkiden yararlanmanın yollarından biri borudur (pipe). `fork`tan önce bir boru oluşturulur ve iki proses bu boru üzerinden haberleşir. Sıradan boru kimlik bilgisi gerektirmez; ebeveyn-çocuk ilişkisi olması yeter.

Slayttaki sorular (ekrandan, 02:00:00): haberleşme tek yönlü mü, çift yönlü mü; çift yönlüyse half duplex mi, full duplex mi; haberleşen prosesler arasında ebeveyn-çocuk ilişkisi gerekli mi; borular ağ üzerinden kullanılabilir mi?

- **Sıradan borular (ordinary pipes):** Onları oluşturan prosesin dışından erişilemez. Genellikle ebeveyn bir boru oluşturur ve oluşturduğu çocukla haberleşmek için kullanır. Bir uçtan yazılır, öbür uçtan okunur; iki yönlü veri gönderilemez.
- **İsimli borular (named pipes):** Ebeveyn-çocuk ilişkisi olmadan erişilebilir.

`pipe()` çağrısı yapıldıktan sonra `fork` edilirse, `fork`a kadar her şey birebir kopyalandığından ebeveynde de çocukta da aynı dosya tanımlayıcıları bulunur. Bir proses borunun bir ucunu, öbür proses diğer ucunu kapatır. Böylece bir taraf veriyi gönderir, öbür taraf alır.

> **Ek bilgi (derste anlatılmadı):** `pipe(fd)` çağrısında `fd[0]` okuma ucu, `fd[1]` yazma ucudur. Yazan proses `fd[0]`'ı, okuyan proses `fd[1]`'i kapatır.

**Soru (hoca sınıfa sordu):** İki tarafın da hem okuyup hem yazabilmesi için ne yapılabilir? **Cevap (bir öğrenci):** İki boru kullanılır. Hoca bunu onayladı: boru bir veri yapısı gibidir. Birinci boruda bir tarafın okuma ucu kapatılıp yazma ucu açık bırakılır, ikinci boruda tersi yapılır. Böylece çocuk gönderir ebeveyn okur, ebeveyn gönderir çocuk okur.

Tek yönlü haberleşmeye half duplex denir; hoca bunu, biri konuşurken öbürünün konuşamadığı bir telsize benzetti. Full duplex için iki boru gerekir. İsimli borular (FIFO) sıradan boruların daha güçlü hâlidir: haberleşme çift yönlü olabilir ve ebeveyn-çocuk ilişkisi gerekmez. Hem Windows'ta hem Linux'ta desteklenir. Hoca "pipe example C" ve "named pipe example" diye aratarak örnek kodlara bakılmasını önerdi; boruların uygulaması laboratuvarda gösterilecek.

Hoca daha önce yapısal programlama dersinde ödev olarak verilen bir uygulamayı örnek gösterdi: soketlerle çalışan bir mesajlaşma sunucusu. Sunucu gelen mesajları alır ve ilgili istemciye yönlendirir; her istemci (A, B, C) için dosyalar tutulur. A, B'ye mesaj gönderdiğinde mesaj önce A tarafında oluşturulur, sonra B'nin alanına kopyalanır; B'de sürekli mesaj kontrol eden bir rutin vardır. Hoca bu tür işleri soketlerin borulardan daha iyi yaptığını söyledi.

## 11. İş Parçacıkları (Threads)

### 11.1 Thread nedir?

Hoca thread'in yalnız yazılımsal bir kavram olmadığını, işlemci içindeki bir işlem birimi olarak donanımsal bir tarafı da bulunduğunu vurguladı. Çoklu iş parçacığı bu iki tarafı birleştirir. Günümüzde pek çok uygulama çok iş parçacıklı çalışmak zorundadır: bir thread ekranı güncellerken başka biri veri getirir, bir diğeri yazım denetimi yapar, bir başkası ağ isteklerine cevap verir. Bir metin yazarken yanlış kelimelerin altının çizilmesi buna örnektir.

Aynı iş `fork` ve `exec` ile çok prosesli olarak da yapılabilir, ama bu daha ağırdır. `fork` noktasına kadar yazılan her şey kopyalanır; paylaşılan veri de kopyalandığından gereksiz bellek kullanılır ve bir kopyada yapılan değişiklik öbüründe görülmez. Thread oluşturmak çok daha verimlidir: aynı proses içinde kalınır ve program akışı yalnız belli bir noktadan sonra iki üç parçaya bölünür. Çekirdeklerin kendisi de genellikle çok iş parçacıklı çalışır.

### 11.2 Faydalar

Slayttaki dört fayda (ekrandan, 02:10:00):

- **Yanıt verebilirlik (responsiveness):** Prosesin bir kısmı bloklansa da diğer kısmı çalışmaya devam edebilir; kullanıcı arayüzleri için özellikle önemlidir.
- **Kaynak paylaşımı (resource sharing):** Thread'ler prosesin kaynaklarını paylaşır; bu, paylaşılan bellekten ya da mesaj geçişinden daha kolaydır.
- **Ekonomi (economy):** Thread oluşturmak proses oluşturmaktan ucuzdur; thread değiştirmenin ek yükü bağlam değiştirmeninkinden düşüktür.
- **Ölçeklenebilirlik (scalability):** Proses çok işlemcili mimarilerden yararlanabilir.

Hoca tahtaya bir program akışı çizdi: akış belli bir yere kadar tek parça gelir (üstte %a), sonra paralel parçalara bölünür, sonra yine tek parça devam eder (altta %b). Paralelleştirilebilir kısım %(100 − a − b) olur (ekrandan, 02:10:00). Bu kısım ne kadar büyükse ve kaç parçaya bölünebiliyorsa, proses o kadar hızlanır.

### 11.3 Çok çekirdekli programlama

Çok çekirdekli ya da çok işlemcili sistemler birden fazla komutu aynı anda işleyebilir. Çok proses oluşturarak çok çekirdekli program yazarken verinin tutarlılığına, verinin bölünmesine ve işin dengeli dağıtılmasına dikkat etmek gerekir. Hoca bu açılardan thread'lerin proseslere göre avantaj sağladığını söyledi: faaliyetleri ayırmak, veriyi bölmek, bağımlılıkları yönetmek, test ve hata ayıklama thread'lerle görece daha kolaydır.

### 11.4 Eş zamanlılık ve paralellik

- **Paralellik (parallelism):** Sistemin aynı anda birden fazla işi gerçekten yürütebilmesidir. Bunun için birden fazla çekirdek gerekir. Tek çekirdekte bir T zaman aralığında yalnız bir iş çalışabilir.
- **Eş zamanlılık (concurrency):** Birden fazla işin ilerlemesine izin vermektir. Tek çekirdek yeterlidir; zamanlayıcı o kadar sık bağlam değiştirir ki işler paralelmiş gibi görünür.

Tek çekirdekli sistemde T1 çalışırken başka bir thread çalışamaz. Çift ya da dört çekirdekli sistemde T1 bir çekirdekte çalışırken T2 diğerinde çalışabilir. Böylece birim zamanda üretilen çıktı artar, bekleme azalır.

Paralelliğin iki biçimi vardır:

- **Veri paralelliği:** Veri alt kümelere bölünür ve her alt küme ayrı işlenir, sonra sonuçlar birleştirilir. Örneğin 1000 veri 10 alt kümeye bölünür.
- **Görev paralelliği:** Thread'ler çekirdeklere dağıtılır ve her thread farklı bir iş yapar. Tarayıcı örneğinde bir thread yazım denetimi, biri HTML işleme, biri eklentiler ile ilgilenir.

Donanım tarafında da thread desteği artmaktadır. Çekirdeklerin donanım thread'leri vardır; 4 çekirdekli bir işlemcide 8 thread gibi yapılar yaygındır. Oracle SPARC T4'te 8 çekirdek ve her çekirdekte 8 donanım thread'i vardır; toplam 64 thread eder. Yazılım tarafı bu birimlerle ilişkilendirilir.

### 11.5 Çok iş parçacıklı sunucu ve tek/çok iş parçacıklı prosesler

İstemci bir istekte bulunur (1); sunucu bu isteğe hizmet edecek yeni bir thread oluşturur (2) ve kendisi yeni istemci isteklerini dinlemeye devam eder (3) (ekrandan, 02:15:00). Thread sonucu üretir, istemciye iletilir ve thread işini tamamlar. Burada yeni proses oluşturmaya gerek kalmaz.

Tek iş parçacıklı bir prosesin normal bir prosesten farkı yoktur: kendi kod, veri, dosya, yazmaç ve yığın bölgeleri vardır. Çok iş parçacıklı proseste kod, veri ve dosyalar (yani global kısımlar) ortaktır; her thread'in kendi yazmaçları ve yığını vardır. Hoca yazılım açısından her thread'i bir fonksiyon gibi düşünmeyi önerdi: fonksiyonun yerel değişkenleri olduğu gibi her thread'in de kendine ait yazmaçları ve yığını olur, böylece hesaplar birbirine karışmaz.

## 12. Amdahl Yasası

Amdahl yasası, bir uygulamanın seri ve paralel kısımlarına göre en fazla ne kadar hızlanabileceğinin sınırını verir. Hoca formülü şöyle türetti. Programın tamamı 1 birim olsun; seri kısım $S$, paralel kısım $1 - S$ olsun. Tek çekirdekte süre $S + (1 - S) = 1$'dir. Paralel kısım $N$ çekirdeğe bölünürse süre $S + \frac{1-S}{N}$ olur. Hızlanma bu iki sürenin oranıdır:

$$\text{hızlanma} \le \frac{1}{S + \dfrac{1-S}{N}}$$

<!-- BELİRSİZ: formülün slayttaki biçimi karede yakalanmadı; türetme altyazıdan kuruldu ve standart Amdahl formülüyle uyumludur. -->

**Örnek:** Uygulamanın %75'i paralel, %25'i seri olsun ve çekirdek sayısı 1'den 2'ye çıkarılsın.

- Verilen: $S = 0{,}25$, $N = 2$, tek çekirdekte süre 100 saniye.
- Seri kısım: 25 saniye.
- Paralel kısım: $75 / 2 = 37{,}5$ saniye.
- Toplam: $25 + 37{,}5 = 62{,}5$ saniye.
- Hızlanma: $100 / 62{,}5 = 1{,}6$.

Formülle de $\frac{1}{0{,}25 + 0{,}75/2} = \frac{1}{0{,}625} = 1{,}6$ çıkar. Çekirdek sayısı sonsuza giderse $\frac{1-S}{N} \to 0$ olur ve hızlanma $1/S = 1/0{,}25 = 4$'e yaklaşır (sonuçlar python ile kontrol edildi).

Hoca seri kısma müdahale edilemeyeceğini vurguladı: bir yerde mutlaka veri girişi ve çıkışı olacaktır. Paralelleştirilebilir kısım ne kadar büyükse ve çekirdek sayısı ne kadar fazlaysa hızlanma o kadar artar. Ancak paralel parçalar (P1, P2, P3, P4) birbirine bağımlı olmamalıdır; P2 P4'ü, P3 P4'ten bir sonucu beklememelidir.

## 13. Kullanıcı ve Çekirdek İş Parçacıkları, Çoklu İş Parçacığı Modelleri

### 13.1 Kullanıcı ve çekirdek thread'leri

Thread'ler kullanıcı tarafına yakın olanlar ve çekirdek tarafından desteklenenler diye ikiye ayrılır (ekrandan, 02:20:00):

- **Kullanıcı thread'leri:** Yönetimi kullanıcı düzeyindeki bir thread kütüphanesiyle yapılır. Üç ana kütüphane: POSIX Pthreads, Windows thread'leri ve Java thread'leri. Java'da olduğu gibi kütüphaneden nesne oluşturulur, arayüzler kullanılır; bunlar kolaydır.
- **Çekirdek thread'leri:** Çekirdek tarafından desteklenir ve doğrudan erişilemez. Kullanıcı alanındaki thread'ler bunlarla eşleşerek çalışır. Neredeyse bütün genel amaçlı işletim sistemleri bunları destekler: Windows, Solaris, Linux, Tru64 UNIX, Mac OS X.

### 13.2 Çoklu iş parçacığı modelleri

Kullanıcı thread'lerinin çekirdek thread'lerine nasıl eşleneceğine göre üç temel model vardır. Hoca "one-to-many" diye bir model olmadığını özellikle belirtti.

- **Many-to-one:** Birçok kullanıcı thread'i tek bir çekirdek thread'ine bağlanır. Sorun: thread'lerden biri çekirdek thread'ini bloklayan bir çağrı yaparsa ötekiler de çalışamaz. Örnekler: Solaris Green Threads ve GNU Portable Threads.
- **One-to-one:** Her kullanıcı thread'i bir çekirdek thread'ine eşlenir. Biri bloklansa da ötekiler çalışmaya devam eder; daha fazla eş zamanlılık ve çıktı sağlanır. Ancak proses başına thread sayısı kısıtlanabilir. Windows, Linux ve Solaris'in bazı sürümlerinde kullanılmıştır.
- **Many-to-many:** Birçok kullanıcı thread'i, daha az ya da eşit sayıda çekirdek thread'ine eşlenir. Bir thread işini bırakınca çekirdek thread'i başkasına devredilebilir; böylece çekirdek thread'leri daha verimli kullanılır. Windows'un ThreadFiber paketi ve Solaris'in eski sürümlerinde kullanılmıştır.
- **İki seviyeli model (two-level):** Many-to-many'ye benzer, ama önemli bir kullanıcı thread'i doğrudan bir çekirdek thread'ine bağlanabilir. Bu bağ değişmez, diğerleri ise many-to-many biçiminde paylaşılır.

**Soru:** Many-to-many modelinde kullanıcı thread sayısı $m$, çekirdek thread sayısı $n$ iken "$m \le n$" denmesi ters değil mi? **Cevap:** Hoca öğrencinin haklı olduğunu söyledi ve düzeltti: kullanıcı tarafındaki thread sayısı çekirdek tarafındakinden büyük ya da eşittir ($m \ge n$). Amaç, çekirdek thread'lerini daha verimli kullanmaktır.

## 14. İş Parçacığı Kütüphaneleri ve Pthreads

### 14.1 Thread kütüphaneleri

Thread kütüphanesi, programcıya thread oluşturma, yönetme ve özelliklerini ayarlama için bir API sunar. İki temel gerçekleştirme yolu vardır: tamamen kullanıcı alanında bir kütüphane ya da işletim sisteminin desteklediği çekirdek düzeyinde bir kütüphane (ekrandan, 02:25:00). Hoca, `fork`un bir sistem çağrısı olması gibi, kütüphanelerin de farklı düzeylerde çalışabildiğini söyledi. Günümüzde POSIX, Windows ve Java API'leri vardır. POSIX, "Portable Operating System Interface for Unix" demektir.

Pthreads, thread oluşturma ve senkronizasyonu için bir POSIX standardıdır. Bu bir belirtimdir (specification); gerçekleştirmeyi alttaki kütüphaneler yapar. Kullanıcı ya da çekirdek düzeyinde sağlanabilir. Windows'ta bile arkada Windows thread'leri çalışırken Pthreads arayüzü sunan bir uyarlama vardır.

### 14.2 Pthreads örneği

Proseslerin kimliği olduğu gibi thread'lerin de kimliği vardır. Thread oluşturulurken özelliklerini tutan ayrı bir yapı (`pthread_attr_t`) kullanılır. Örneğin devamı (ekrandan, 02:30:00):

```c
    /* get the default attributes */
    pthread_attr_init(&attr);
    /* create the thread */
    pthread_create(&tid,&attr,runner,argv[1]);
    /* wait for the thread to exit */
    pthread_join(tid,NULL);

    printf("sum = %d\n",sum);
}

/* The thread will begin control in this function */
void *runner(void *param)
{
    int i, upper = atoi(param);
    sum = 0;

    for (i = 1; i <= upper; i++)
        sum += i;

    pthread_exit(0);
}
```

`pthread_attr_init` varsayılan özellikleri alır; bunlar sonradan değiştirilebilir. `pthread_create` thread'i oluşturur: thread kimliği sistem tarafından üretilir ve `scanf`'te olduğu gibi `&tid` adresine yazılır; `runner` thread'in çalıştıracağı fonksiyon, `argv[1]` ona gönderilen parametredir. Parametre `void *` olduğundan tamsayı, karakter ya da bir yapı gönderilebilir. `pthread_join`, ebeveynin çocuğu `wait` ile beklemesine benzer: `main` de bir thread'dir ve `runner` ile kardeş gibi koşar, bu yüzden `main`in `runner`ın bitmesini beklemesi gerekir. Runner, komut satırından gelen sayıyı tamsayıya çevirir ve 1'den o sayıya kadar olan sayıları toplar.

### 14.3 Paylaşılan değişkenle iki thread

Hoca tahtada şu örneği çözdü (ekrandan, 02:30:00). Global `int x = 5;` vardır; bu satıra kadar program tek thread'lidir. Sonra iki thread çalışır: T1 (`main`) ve T2.

```text
int x = 5;

T1 (main)          T2
x = x + 2;         print x;
print x;           x = x * 3;
x++;               x--;
print x;           print x;
```

Her satır bölünemez (atomik) kabul edilir, ama satırların hangi sırayla çalışacağına işletim sistemi karar verir. Hocanın çözümündeki bazı olası akışlar:

- T2 önce çalışırsa ekranda ilk olarak 5 görülür.
- T1 önce `x = x + 2` yaparsa x = 7 olur; ekranda 7 görülür, sonra sıra T2'ye geçerse T2 de 7 yazabilir.
- T1 `x++` ile x'i 8 yaparsa 8 yazılabilir; T2 de 8 yazabilir. Ardından T2 x'i 3 ile çarparak 24 yapabilir.

Çıktının hangi sırayla olacağını bilemeyiz; bunu işletim sistemi belirler. Kod uzadıkça ya da thread sayısı 3-4'e çıktıkça olası durumlar iyice karmaşıklaşır.

> **Hocanın vurgusu:** Bu tür sorular, thread mantığının anlaşılıp anlaşılmadığını ölçmek için sınavda gelebilir. Seçeneklerde ilk yazılan değere bakarak eleme yapılabilir.

**Soru:** Sol taraftaki thread'in sağdakine hiç geçmeden tamamen bitmesi mümkün mü? **Cevap:** Evet. Her satır kendi içinde bölünemez, ama satırlar arasında sıra herhangi bir thread'e geçebilir. Sol thread tamamen bitebilir, sonra sağ thread çalışabilir; ya da önce sağdan bir satır, sonra soldan hepsi çalışabilir. Bunu belirleyen hiçbir kural yoktur, işletim sisteminin kararına bağlıdır. Ancak bir thread kendi içinde sırayı bozamaz: soldaki `print x` yapılmadan soldaki `x++`'a geçilemez.

### 14.4 Birden fazla thread ve pthread2 örneği

Daha fazla thread oluşturmak için diziler ve makrolar kullanılır; Java'da bunun karşılığı thread havuzlarıdır. Bütün thread'ler işini bitirdikten sonra `main`in tamamlanması için her biri `join` edilmelidir.

"A Not So Simple pthreads Example" (`pthread2.c`) (ekrandan, 02:35:00): `main` beş mesajı bir diziye koyar ("English: Hello World!", "French: Bonjour, le monde!", "Spanish: Hola al mundo", "Klingon: Nuq neH!", "German: Guten Tag, Welt!"). Döngüde `sum = sum + i` hesaplanır ve her thread için `thread_data_array[i]` yapısına `thread_id`, `sum` ve `message` yazılır. Sonra `pthread_create(&threads[i], NULL, PrintHello, &thread_data_array[i])` ile thread oluşturulur; dönüş kodu sıfır değilse hata yazdırılıp çıkılır. `PrintHello` fonksiyonu 1 saniye uyur, aldığı yapıyı `struct thread_data *`'a çevirir, thread kimliğini, mesajı ve toplamı yazdırır ve `pthread_exit(NULL)` ile biter.

Terminal çıktısı:

```text
Thread 3: Klingon: Nuq neH!  Sum=6
Thread 4: German: Guten Tag, Welt!  Sum=10
Thread 2: Spanish: Hola al mundo  Sum=3
Thread 1: French: Bonjour, le monde!  Sum=1
Thread 0: English: Hello World!  Sum=0
```

Toplamlar $0, 0+1=1, 1+2=3, 3+3=6, 6+4=10$ diye birikir. İlk oluşturulan 0. thread en son yazmıştır. Hoca bunun mümkün olduğunu, çünkü thread'lerin zamanlamaya alındığını vurguladı. Oluşturulma sırası çalışma sırasını belirlemez. Ayrıca `join` yapılması ve `exit`'ten dönen değerlerin kontrol edilmesi gerekir.

### 14.5 Windows ve Java thread'leri

Windows'un C ile kullanılan kendi thread API'si vardır; hoca bunu geçti. Java thread'leri oluşturması daha kolay ve nesne yönelimli mantığa uygundur: `Runnable` arayüzü uygulanır, `run` fonksiyonu tanımlanır ve thread `start` ile başlatılınca `run` çalışır. Hoca bunun Pthreads ve Windows thread'lerinden daha kolay olduğunu söyledi. Thread havuzları, OpenMP, sinyal işleme ve örtük iş parçacığı (implicit threading) gibi konulara sonraki derste devam edilecek.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:53:02): Beş durumlu modelde Running durumundan kaç farklı çıkış vardır?

> **Çözüm (derste verildi):** Temelde üç çıkış vardır: G/Ç yapmak ya da bir olayı beklemek için Blocked durumuna geçmek, kesme (ör. zaman aşımı ya da başka bir prosesin işlemciye alınması) ile Ready durumuna dönmek ve işi bitince Exit'e gitmek. Kesmenin kaynağı donanım ya da yazılım olabilir.

**Soru 2** (ekrandan, 00:40:00): Tek kasalı bir markette A'nın 8, B'nin 5, C'nin 10 birimlik işi vardır. Kasiyer her turda herkesten en fazla 3 birim alıyorsa, birinci ve ikinci turdan sonra kime ne kadar iş kalır?

> **Çözüm (derste verildi):** 1. turdan sonra A: 5, B: 2, C: 7. 2. turda B biter; A: 2, C: 4 kalır.

> **Çözüm (derste verilmedi):** Turlar sürdürülürse ve işler A, B, C sırasıyla kesintisiz yürütülürse A 19., B 14., C 23. birim sonunda biter (python ile kontrol edildi).

**Soru 3** (derste sözlü, 02:02:12): Sıradan bir boru tek yönlüdür. İki prosesin de hem okuyup hem yazabilmesi için ne yapılabilir?

> **Çözüm (derste verildi):** İki boru kullanılır. Birinci boruda bir tarafın yazma ucu, ikinci boruda öbür tarafın yazma ucu açık bırakılır, kullanılmayan uçlar kapatılır. Böylece full duplex haberleşme sağlanır.

**Soru 4** (derste sözlü, 02:17:49): Bir uygulamanın %75'i paralel, %25'i seridir. Çekirdek sayısı 1'den 2'ye çıkarılırsa hızlanma ne olur? Çekirdek sayısı sonsuza giderse hızlanma neye yaklaşır?

> **Çözüm (derste verildi):** 100 saniyelik iş için $25 + 75/2 = 62{,}5$ saniye; hızlanma $100/62{,}5 = 1{,}6$. Sonsuz çekirdekte hızlanma $1/S = 4$'e yaklaşır.

**Soru 5** (ekrandan, 02:30:00): Global `int x = 5;` sonrası iki thread çalışıyor. T1: `x = x + 2; print x; x++; print x;` T2: `print x; x = x * 3; x--; print x;`. Her satır atomik kabul ediliyor. Ekrana yazılan değerler için hangi seçenekler mümkündür?

> **Çözüm (derste kısmen verildi):** Hoca ilk yazılan değerin 5 ya da 7 olabileceğini, ardından 7, 8 ve 3 ile çarpma sonucunda 24 gibi değerlerin gelebileceğini gösterdi.

> **Çözüm (derste verilmedi):** Bütün olası satır sıraları (8 satırdan T1'e ait 4'ünün yerleşimi, $\binom{8}{4} = 70$ sıra) python ile denendi ve 54 farklı çıktı dizisi bulundu. Ekrana ilk yazılan değer her zaman 5 ya da 7'dir. T2'nin ilk yazdığı değer 5, 7 ya da 8; T1'in ilk yazdığı değer 7, 16, 17, 20 ya da 21 olabilir. Örnek bir olası çıktı: T1 7, T1 8, T2 8, T2 23 ($8 \cdot 3 - 1 = 23$). Bir seçenekte T1'in ilk değeri olarak 5 görünüyorsa o seçenek kesinlikle yanlıştır, çünkü T1 yazdırmadan önce x'e 2 ekler.

**Soru 6** (derste sözlü, 02:23:52): Many-to-many modelinde kullanıcı thread sayısı ile çekirdek thread sayısı arasındaki ilişki nedir?

> **Çözüm (derste verildi):** Kullanıcı thread sayısı çekirdek thread sayısından büyük ya da eşittir. Amaç az sayıdaki çekirdek thread'ini çok sayıda kullanıcı thread'i arasında verimli paylaştırmaktır.

## Dersin Toparlaması

Ders, Stallings'in kitabından yapılan geniş bir tekrarla başladı: çoklu programlamanın işlemciyi boş bırakmama amacı, CPU-bound ve I/O-bound proseslerin dengeli seçilmesi ve konvoy etkisi, iki ve beş durumlu modeller, timeout ile olay kuyrukları ve askıya alma. Ardından Silberschatz slaytlarıyla PCB ve `task_struct`, bağlam değiştirme, üç zamanlayıcı türü, `fork`/`exec`/`wait`/`exit` ile proses oluşturma ve sonlandırma, zombi ve yetim prosesler işlendi. Prosesler arası haberleşmede paylaşılan bellek ve mesaj geçişi modelleri, üretici-tüketici problemi, doğrudan ve dolaylı iletişim, bloklayan ve bloklamayan işlemler, tamponlama, soketler ve borular anlatıldı.

Son bölümde iş parçacıklarına girildi: proses oluşturmaya göre neden daha hafif oldukları, faydaları, eş zamanlılık ile paralellik farkı, Amdahl yasası, kullanıcı ve çekirdek thread'leri ile eşleme modelleri ve Pthreads örnekleri. Paylaşılan değişkenle çalışan iki thread örneği, çıktı sırasının işletim sistemine bağlı olduğunu ve paylaşılan veriye erişimin neden senkronizasyon gerektirdiğini gösterdi. Bir sonraki derste Java thread'leri, thread havuzları ve örtük iş parçacığı konularına devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
