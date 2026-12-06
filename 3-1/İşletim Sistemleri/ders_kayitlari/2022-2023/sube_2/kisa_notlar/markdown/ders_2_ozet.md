# Ders 2 Çalışma Özeti

## Genel Konular

- Dersin tarihi 25 Ekim 2022 Salı. Ders Zoom üzerinden, Türkçe yapıldı.
  - İlk yarıda ikinci kaynak kitap olan Stallings'in "Operating Systems: Internals and Design Principles" kitabının 2. bölüm slaytlarıyla önceki konular tekrar edildi.
  - İkinci yarıda ana kitabın (Silberschatz) proses bölümüne kaldığı yerden devam edildi, prosesler arası haberleşme bitirildi ve iş parçacıkları (threads) bölümüne girildi.
- İşletim sisteminin görevleri ve katmanlı yapı (tekrar)
  - Uygulama programlarının kontrolü, kullanıcı ile donanım arasında arayüz, koordinasyon.
  - Bilgisayar sisteminin katmanları: kullanıcı, uygulama programları, yardımcı programlar, işletim sistemi, donanım.
  - İşletim sistemi servisleri: program yürütme, G/Ç erişimi, dosya erişimi, hata tespiti, muhasebe (accounting).
  - Bilgisayar sistemi bileşenleri: CPU, bellek, G/Ç denetleyicileri, kalıcı depolama. Çekirdek (kernel), işletim sisteminin bellekte duran ve en sık kullanılan parçasıdır.
- Tek programlama ve çoklu programlama (uniprogramming, multiprogramming)
  - Tek programlamada program G/Ç beklerken işlemci boş durur (ekrandan, 00:20:00).
  - Çoklu programlamada bir program beklerken diğeri işlemciyi kullanır. Verim (throughput) artar, ortalama bekleme süresi azalır.
  - Çoklu iş parçacığı (multithreading): bir prosesin kendi içinde eş zamanlı akışlara bölünmesi. Örnek: iki dizinin eleman eleman toplanması.
- CPU-bound ve I/O-bound prosesler
  - CPU-bound: sürekli işlemci kullanır, az G/Ç yapar (ör. büyük bir sayının faktöriyeli).
  - I/O-bound: işlemciyi az, G/Ç'yi çok kullanır.
  - İyi bir proses karışımı ikisini dengeli seçer. Yoksa işlemci ya aşırı yüklenir ya boş kalır.
  - Konvoy etkisi (convoy effect): hep CPU-bound proseslerin aynı sırayla kuyrukta dönmesi.
- Proses kavramı ve iz (trace)
  - Bellekteki proses: program kodu, veri ve bağlam (context) bölümleri. Program sayacı (PC), taban (base) ve sınır (limit) yazmaçları (ekrandan, 00:30:00).
  - Prosesin izi: hangi adresten başlayıp nereye kadar yürüdüğü. Zaman aşımı (timeout), G/Ç isteği, bağlam değiştirme.
- Proses durum modelleri
  - İki durumlu model: çalışıyor / çalışmıyor; geçişler Enter, Dispatch, Pause, Exit (ekrandan, 00:35:00).
  - Beş durumlu model: New, Ready, Running, Blocked, Exit.
  - Dispatcher: sıradaki prosesi işlemciye yükleyen program; kısa vadeli zamanlama ile ilişkilidir.
  - Ready kuyruğu ve olay (event) kuyrukları; timeout ile ready kuyruğuna dönüş, olay beklerken ilgili olay kuyruğuna geçiş (ekrandan, 00:40:00).
  - Askıya alma (suspend): bir ve iki askı durumlu modeller; sebepleri swapping, işletim sistemi sebebi, etkileşimli kullanıcı isteği, zamanlama, ebeveyn isteği (ekrandan, 00:45:00).
- Proses kontrol bloğu (PCB) ve Linux'taki `task_struct`
  - PID, durum, zaman dilimi (time slice), ebeveyn, çocuklar, açık dosyalar, adres uzayı (ekrandan, 01:00:00).
  - Her prosese varsayılan olarak stdin (0), stdout (1), stderr (2) tanımlayıcıları verilir.
- Bağlam değiştirme (context switch)
  - PCB0'a kaydet, PCB1'den yükle; bu sürede işlemci prosesler için boşta kalır (ekrandan, 00:55:00).
  - Bazı donanımlar birden fazla yazmaç takımıyla bu maliyeti azaltır.
- Zamanlayıcılar
  - Kısa vadeli (short-term): sıradaki çalışacak prosesi seçer.
  - Uzun vadeli (long-term): diskten belleğe, yani ready kuyruğuna alınacak prosesi seçer; çoklu programlamanın derecesini belirler.
  - Orta vadeli (medium-term): swap in / swap out ile belleği boşaltır.
- Proses oluşturma ve sonlandırma
  - `fork()`, `exec()`, `wait()`, `exit()` akışı (ekrandan, 01:20:00).
  - `fork()` dönüş değeri: negatifse hata, 0 ise çocuk, pozitifse ebeveyn (dönen değer çocuğun PID'si) (ekrandan, 01:25:00).
  - Zombi ve yetim (orphan) prosesler; Linux'ta bütün prosesler `init`ten türeyen bir ağaçtır.
  - Çok prosesli tarayıcı örneği: tarayıcı, render ve eklenti prosesleri.
- Prosesler arası haberleşme (IPC)
  - Bağımsız ve iş birliği yapan prosesler; faydalar: bilgi paylaşımı, hızlanma, modülerlik, kolaylık.
  - İki model: paylaşılan bellek (shared memory) ve mesaj geçişi (message passing) (ekrandan, 01:35:00).
  - Üretici-tüketici (producer-consumer) problemi: sınırsız ve sınırlı tampon (bounded buffer).
  - Mesaj geçişinde iletişim bağlantısı (communication link) ve tasarım soruları (ekrandan, 01:40:00).
  - Doğrudan ve dolaylı iletişim (mailbox / port) (ekrandan, 01:45:00).
  - Bloklayan (senkron) ve bloklamayan (asenkron) send/receive; randevu (rendezvous).
  - Tamponlama: sıfır, sınırlı ve sınırsız kapasite.
  - POSIX paylaşılan bellek, Windows ALPC, soketler, RPC.
  - Sıradan borular (ordinary pipes) ve isimli borular (named pipes, FIFO) (ekrandan, 02:00:00).
- İş parçacıkları (threads)
  - Çok iş parçacıklı uygulama örnekleri; proses oluşturmaya göre daha hafif olması.
  - Faydalar: yanıt verebilirlik, kaynak paylaşımı, ekonomi, ölçeklenebilirlik (ekrandan, 02:10:00).
  - Eş zamanlılık (concurrency) ve paralellik (parallelism); veri paralelliği ve görev paralelliği.
  - Amdahl yasası.
  - Kullanıcı ve çekirdek iş parçacıkları (ekrandan, 02:20:00); many-to-one, one-to-one, many-to-many ve iki seviyeli model.
  - İş parçacığı kütüphaneleri: POSIX Pthreads, Windows, Java (ekrandan, 02:25:00).
  - Pthreads örnekleri: `pthread_attr_init`, `pthread_create`, `pthread_join`, `pthread_exit` (ekrandan, 02:30:00 ve 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- I/O-bound ve CPU-bound proseslerin karışık seçilmesi
  - Yalnız biri seçilirse ya konvoy etkisi oluşur ya işlemci boşa kalır. Amaç işlemcinin mümkün olduğunca boş kalmamasıdır.
- PCB bir veri yapısıdır
  - Hiçbir şey kayıtsız değildir; proses kesildiğinde bütün durumu PCB'ye yazılır ve geri dönüşte oradan okunur.
- `fork()` sonrası iki proses vardır ve hangisinin önce çalışacağı garanti değildir
  - Çocuk da ebeveyn de ready kuyruğuna önce girebilir. Bu yüzden dönüş değerine göre ayrıştırma (process differentiation) yapılır.
- `fork()` bir sistem çağrısıdır, sıradan bir fonksiyon değildir.
- Paylaşılan değişkenlerle çalışan iş parçacıklarında çıktı sırası belirsizdir
  - Hoca bu tür soruların sınavda sorulabileceğini, thread mantığının anlaşılıp anlaşılmadığını ölçtüğünü söyledi.
- Paylaşılan veriye eş zamanlı erişim ana problemdir
  - Global değişken kullanımı bu yüzden tehlikelidir; senkronizasyon ileriki bölümlerde işlenecek.
- Paralellik ancak birden fazla çekirdekle gerçek olur
  - Tek çekirdekte zamanlayıcının çok hızlı bağlam değiştirmesiyle yalnız eş zamanlılık (concurrency) sağlanır.

## Kısa Tekrar Notları

- Çoklu programlama: biri G/Ç beklerken diğeri işlemciyi kullanır; verim artar, bekleme azalır.
- Konvoy etkisi: hep CPU-bound proseslerin aynı sırayla kuyrukta dönmesi.
- Beş durum: New, Ready, Running, Blocked, Exit. Running'den çıkışlar: timeout (Ready'ye), olay bekleme (Blocked'a), sonlanma (Exit).
- Timeout ready kuyruğuna götürür; G/Ç ya da olay beklemek olay kuyruğuna götürür.
- Askı sebepleri: swapping, işletim sistemi sebebi, kullanıcı isteği, zamanlama, ebeveyn isteği.
- Zamanlayıcılar: kısa vadeli (CPU'ya), uzun vadeli (belleğe), orta vadeli (swap).
- `fork()`: <0 hata, 0 çocuk, >0 ebeveyn (çocuğun PID'si). `wait()` ile ebeveyn çocuğun çıkış değerini alır.
- Zombi: bitmiş ama ebeveyni `wait` yapmamış çocuk. Yetim: ebeveyni ölmüş, `init` tarafından sahiplenilen çocuk.
- IPC: paylaşılan bellek (kullanıcı alanında, daha hızlı) ve mesaj geçişi (çekirdek üzerinden, send/receive).
- Dolaylı iletişimde mesajlar posta kutusuna (mailbox/port) gönderilir; bir bağlantı ikiden fazla prosesle ilişkilenebilir.
- Sıradan boru tek yönlüdür ve ebeveyn-çocuk ilişkisi ister; çift yön için iki boru gerekir. İsimli boru (FIFO) bu ilişkiyi gerektirmez.
- Thread'ler kod, veri ve dosyaları paylaşır; her thread'in kendi yazmaçları ve yığını vardır.
- Amdahl: $\text{hızlanma} \le \dfrac{1}{S + \frac{1-S}{N}}$; $N \to \infty$ iken sınır $1/S$.
- Çoklu iş parçacığı modelleri: many-to-one (biri bloklanınca hepsi durur), one-to-one, many-to-many (kullanıcı thread sayısı ≥ çekirdek thread sayısı), iki seviyeli.
- `pthread_join`, ebeveynin çocuğu `wait` ile beklemesine benzer.

## Detaylı Açıklamalar

- **Tek programlama ve çoklu programlama.** Tek programlamalı bir sistemde çalışan program G/Ç yapmak zorunda kaldığında, örneğin klavyeden veri beklediğinde, işlemci hiçbir şey yapmadan bekler. Çoklu programlamada A programı beklemeye geçince B programı işlemciyi kullanır. Böylece birim zamanda tamamlanan iş miktarı artar ve prosesler toplamda daha kısa sürede biter. Hocanın gösterdiği örnek tabloda işlemci kullanımının tek programlamada %22 iken çoklu programlamada %43'e çıktığı belirtildi. <!-- BELİRSİZ: tablonun diğer değerleri karede yakalanmadı; %22 ve %43 altyazıdan alındı. -->

- **CPU-bound ve I/O-bound prosesler.** CPU-bound bir proses neredeyse hiç G/Ç yapmaz; bütün verisi bellektedir ve döngü içinde hesap yapar. Sistemde yalnız CPU-bound prosesler olursa kimse beklemeye geçmez ve kuyruk sürekli aynı sırayla döner (P1, P2, P3, P4, sonra yine P1). Buna konvoy etkisi denir. Yalnız I/O-bound prosesler seçilirse bu kez işlemci boş kalır ve G/Ç kuyrukları (ör. ekran kartının kuyruğu) tıkanır. Uzun vadeli zamanlayıcı bu yüzden iyi bir karışım seçmeye çalışır.

- **Kuyruk ve timeout örneği (market kasası).** Tek kasalı bir markette A'nın 8, B'nin 5, C'nin 10 birimlik alışverişi olsun (ekrandan, 00:40:00). Klasik yaklaşımda herkes sırayla işini bitirir. Kısa işi olanı öne almak ortalama beklemeyi azaltır. Adil olmak için ise kasiyer her turda herkesten 3 birim alır: ilk turdan sonra A'ya 5, B'ye 2, C'ye 7 birim kalır; ikinci turda B biter, A'ya 2, C'ye 4 birim kalır. Turlar arasında kimin ne kadar işi kaldığı PCB'de saklanır. Her 3 birimlik süre dolduğunda prosesin işlemciden alınıp ready kuyruğuna gönderilmesi timeout'tur. Olay kuyruğuna geçişin sebebi timeout değil, G/Ç ya da kesme beklemektir.

- **Askıya alınan prosesler.** Bellekte yer varsa askıya alınan proses bellekte kalır. Bellek kalabalıksa ya da daha acil prosesler varsa diske yazılır (swap out); geri getirilmesi swap in'dir. İki askı durumlu modelde Ready/Suspend ve Blocked/Suspend durumları ayrıdır.

- **PCB ve `task_struct`.** Linux'ta her proses bir `task_struct` yapısıyla temsil edilir (ekrandan, 01:00:00):

  ```c
  pid_t pid;                    /* process identifier */
  long state;                   /* state of the process */
  unsigned int time_slice;      /* scheduling information */
  struct task_struct *parent;   /* this process's parent */
  struct list_head children;    /* this process's children */
  struct files_struct *files;   /* list of open files */
  struct mm_struct *mm;         /* address space of this process */
  ```

  Bu yapılar çift yönlü bağlı liste ile birbirine bağlıdır ve `current` işaretçisi o an çalışan prosesi gösterir. Hiçbir dosya açmasanız bile prosesin stdin (0), stdout (1) ve stderr (2) tanımlayıcıları vardır.

- **`fork()` ile kendini tanıma.** Ekrandaki örnekte (ekrandan, 01:25:00) önce `getpid()` yazdırılır, sonra `fork()` çağrılır ve iki proses de `getpid()` ile `fork` sonucunu yazdırır. Çıktı: `process id : 2682`, ardından ebeveynden `process id : 2682 - result : 2683` ve çocuktan `process id : 2683 - result : 0`. Ebeveynde `fork` çocuğun PID'sini, çocukta 0 döndürür. Çocukta `getppid()` kullanılırsa ebeveynin PID'si (2682) elde edilir.

- **Zombi ve yetim.** Çocuk sonlandığında ebeveyn onu `wait` ile beklemiyorsa çocuk zombi olur. Ebeveyn, çocuğu beklemeden sonlanırsa çocuk yetim kalır ve `init` gibi üst bir proses tarafından sahiplenilir. Ekrandaki "Zombie example: non-terminating child" kodunda ebeveyn hemen `exit(0)` yapar, çocuk `while(1)` ile sonsuza kadar döner (ekrandan, 01:30:00).
  - **Ders sonrası not:** Bu örnekte ölen ebeveyndir, çocuk çalışmaya devam eder. `ps` çıktısında çocuğun ebeveyn PID'sinin 1 görünmesi de bunu gösterir. Yani bu durum klasik tanıma göre yetim (orphan) prosese örnektir.

- **Paylaşılan bellek ve mesaj geçişi.** Paylaşılan bellekte işletim sistemi iki prosesin dışında ortak bir bölge açar ve prosesler buraya yazıp buradan okur. Mesaj geçişinde mesajlar çekirdekteki bir mesaj kuyruğu üzerinden `send` ve `receive` ile aktarılır. Kağıt üzerinde paylaşılan bellek daha hızlıdır, çünkü her mesajda çekirdeğe gitmek gerekmez. Hoca bu karşılaştırmanın yalnız kavramsal olduğunu, gerçek performansın şartlara bağlı olduğunu söyledi.

- **Sınırlı tampon ile üretici-tüketici.** Tampon `BUFFER_SIZE` boyutlu dairesel bir dizidir ve `in`, `out` başlangıçta 0'dır. Üretici tampon doluysa bekler, değilse öğeyi `in` konumuna koyup `in`'i ilerletir. Tüketici `in == out` ise (tampon boş) bekler, değilse `out` konumundaki öğeyi alıp `out`'u ilerletir. Mesaj geçişinde ise problem önemsizleşir: üretici `send(next_produced)`, tüketici `receive(next_consumed)` çağırır (ekrandan, 01:50:00).

- **Doğrudan ve dolaylı iletişim.** Doğrudan iletişimde `send(P, mesaj)` ve `receive(Q, mesaj)` gibi alıcı ya da gönderici açıkça adlandırılır; bağlantı otomatik kurulur ve her ikili arasında tam bir bağlantı vardır. Dolaylı iletişimde mesajlar benzersiz kimliği olan posta kutularına (port) gönderilir (ekrandan, 01:45:00). P1 gönderir, P2 ve P3 alırsa mesajı kimin alacağı sorunu doğar. Çözümler: bağlantıyı en fazla iki prosesle sınırlamak, aynı anda yalnız bir prosesin `receive` yapmasına izin vermek ya da alıcıyı sistemin seçip göndericiye bildirmesi.

- **Borular.** Sıradan boru `fork`tan önce `pipe()` ile oluşturulur ve `fork` sonrası iki proseste de aynı tanımlayıcılar bulunur. Bir proses kullanmadığı ucu kapatır, öbürü diğer ucu kapatır; böylece veri tek yönde akar (half duplex). İki yönlü haberleşme için iki boru kurulur. İsimli borular (FIFO) ebeveyn-çocuk ilişkisi olmadan da kullanılabilir.

- **Amdahl yasası.** Programın seri kısmı $S$ ise paralel kısmı $1-S$ olur. $N$ çekirdekte çalışma süresi $S + \frac{1-S}{N}$ olur ve hızlanma bunun tersidir. Örnek: uygulamanın %75'i paralel, %25'i seri olsun ve çekirdek sayısı 1'den 2'ye çıksın. 100 saniyelik iş için seri kısım 25 saniye, paralel kısım $75/2 = 37{,}5$ saniye sürer; toplam 62,5 saniye. Hızlanma $100/62{,}5 = 1{,}6$ olur. Çekirdek sayısı sonsuza giderken hızlanma $1/S = 4$'e yaklaşır.

- **Paylaşılan değişkenle iki thread (tahta örneği).** `int x = 5;` sonrası iki thread çalışır (ekrandan, 02:30:00). T1 (main): `x = x + 2; print x; x++; print x;`. T2: `print x; x = x * 3; x--; print x;`. Her satır bölünemez (atomik) kabul edilir, ama satırların sırası işletim sistemine bağlıdır. T2'nin ilk yazdırdığı değer 5, 7 ya da 8 olabilir; T1'in ilk yazdırdığı değer, araya T2'nin satırları girip girmediğine göre 7, 16, 17, 20 ya da 21 olabilir. Bu sonuçlar bütün olası sıralar python ile denenerek kontrol edildi.

- **Pthreads.** `pthread_attr_init(&attr)` varsayılan özellikleri alır; `pthread_create(&tid, &attr, runner, argv[1])` thread'i oluşturur ve `runner` fonksiyonunu çalıştırır; `pthread_join(tid, NULL)` thread bitene kadar bekler (ekrandan, 02:30:00). Runner, 1'den verilen sayıya kadar olan sayıları toplar. İkinci örnekte (`pthread2.c`) beş thread'e farklı dillerde mesajlar ve birikimli toplam gönderilir; çıktıda thread'ler 3, 4, 2, 1, 0 sırasıyla yazmıştır (ekrandan, 02:35:00). Bu, oluşturulma sırasının çalışma sırasını belirlemediğini gösterir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
