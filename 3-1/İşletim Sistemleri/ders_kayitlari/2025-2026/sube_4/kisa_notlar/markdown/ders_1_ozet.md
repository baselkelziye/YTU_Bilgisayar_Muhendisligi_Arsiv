# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin tarihi 4 Kasım 2025 Salı. Kayıtta yalnız ekran paylaşımıyla slaytlar görünür; ders iki gruba ortak, uzaktan bağlantıyla yapıldı.
  - Anlatım yaklaşık 00:02:49'da başlar. 00:50:23 ile 01:04:12 arası ara verildi.
  - Silberschatz "Operating System Concepts" (9. baskı) slaytları kullanıldı: Bölüm 3'ün sonu (yaklaşık 3.30-3.62) ve Bölüm 4 "Threads" (yaklaşık 4.1-4.40).
- Süreçler arası iletişim (IPC, interprocess communication) tekrarı
  - İki temel model: paylaşımlı bellek (shared memory) ve mesaj geçirme (message passing).
  - IPC'nin amacı: işbirlikçi (cooperating) süreçlerle bir işi veri ya da iş üzerinden bölerek daha hızlı yapmak.
- Üretici-tüketici (producer-consumer) problemi
  - Sınırsız (unbounded), sınırlı (bounded) ve sıfır kapasiteli tampon (zero buffer).
  - Dairesel (circular) tamponla sınırlı tampon kodu: `in` ve `out` indisleri.
  - Kodun atomik olmamasından doğan senkronizasyon sorunu.
- Mesaj geçirme
  - `send(message)` ve `receive(message)` temel işlemleri, sabit ya da değişken mesaj boyu.
  - İletişim bağlantısı (communication link) tasarım soruları: bağlantı kurma, ikiden çok süreç, bağlantı sayısı, kapasite, mesaj boyu, tek ya da çift yön.
  - Doğrudan (direct) ve dolaylı (indirect, mailbox/port) iletişim.
  - Senkronizasyon: bloklayan (blocking, senkron) ve bloklamayan (non-blocking, asenkron) `send`/`receive`, buluşma (rendezvous).
  - Tamponlama (buffering): sıfır, sınırlı ve sınırsız kapasite.
- IPC örnekleri
  - POSIX paylaşımlı bellek, Mach'ta mesaj tabanlı çekirdek, Windows'ta yerel yordam çağrısı (LPC).
  - Soketler (sockets): IP adresi ve port, `161.25.19.8:1625` örneği.
  - Sıradan borular (ordinary pipes) ve kabuktaki `ls | grep | wc` zinciri.
  - Adlı borular (named pipes, FIFO).
- İş parçacıkları (threads)
  - Tek ve çok iş parçacıklı süreç, çok iş parçacıklı sunucu mimarisi.
  - Faydalar: yanıt verebilirlik (responsiveness), kaynak paylaşımı, ekonomi, ölçeklenebilirlik (scalability).
  - Çok çekirdekli programlama: paralellik (parallelism) ve eşzamanlılık (concurrency), görev ve veri paralelliği.
  - Amdahl yasası.
  - Kullanıcı ve çekirdek iş parçacıkları, çoktan-bire (many-to-one), birden-bire (one-to-one), çoktan-çoğa (many-to-many) ve iki düzeyli (two-level) modeller.
  - İş parçacığı kütüphaneleri: Pthreads örneği (`pthread_create`, `pthread_join`, `pthread_exit`), Windows ve Java iş parçacıkları.
  - Örtük iş parçacığı (implicit threading): thread pool, OpenMP, Grand Central Dispatch.
  - İş parçacığı sorunları: `fork()`/`exec()` anlamı, sinyal işleme, iş parçacığı iptali (asenkron ve ertelenmiş), iş parçacığına özel bellek (thread-local storage), zamanlayıcı etkinleştirmeleri (scheduler activations) ve upcall.

## Hocanın Özellikle Vurguladığı Kısımlar

- Paylaşımlı bellek, süreçlerin birbirinden yalıtılması kuralının bilinçli bir istisnasıdır.
  - Normalde her süreç yalnız kendi belleğini kullanır. Paylaşımlı bellekte bir bölge iki süreç tarafından da kullanılabilir hale getirilir.
- Üretici-tüketici kodunda asıl sorun `while (true)` değildir; paylaşılan verinin atomik olmayan işlemlerle güncellenmesidir.
  - Üretici tampona yazıp indisi artırmadan kesilirse (preempt) tüketici yeni veriyi görmez.
  - Önce indis artırılıp sonra yazılırsa tüketici eski, geçersiz bir veriyi okuyabilir.
  - Bunların çözümü senkronizasyon bölümünde ele alınacak.
- Sınırsız tampon yalnız teoriktir. Bellek sınırlı olduğu için pratikte sınırlı tampon kullanılır.
- Üretim ve tüketim hızları farklıysa (örneğin saniyede 25 kare yakalayan bir süreç ile saniyede 15 kare işleyen bir süreç) tampon boyutu ne olursa olsun bir yerde sorun çıkar.
- Mesaj geçirme fiziksel olarak paylaşımlı bellek, donanım yolu (bus) ya da ağ üzerinden gerçeklenebilir; TCP/IP soket haberleşmesi tam bir mesaj geçirmedir.
- Sıfır kapasitede iki taraf da beklemek zorundadır (rendezvous); sınırsız kapasitede gönderici hiç beklemez, gerekirse alıcı bekler.
- Sıradan boru tek yönlüdür (simplex). İki yönlü haberleşme için iki boru gerekir.
- POSIX bir gerçekleme (implementation) değil, bir standarttır (specification).
  - Standardın açık bıraktığı yerlerde kütüphaneler farklı davranabilir.
- Çok iş parçacıklı bir programda `exit()` çağrısı yalnız o iş parçacığını değil, bütün süreci sonlandırır; iş parçacığını bitirmek için `pthread_exit()` kullanılır.
- Bir iş parçacığını başka çekirdeğe taşımak önbellek (cache) bilgisini kaybettirir ve performansı düşürür.
- İş parçacığı iptalinde ertelenmiş (deferred) mod, ortak kaynakları tutarlı bir noktada bırakmak için iptal noktası (cancellation point) kullanır.

## Kısa Tekrar Notları

- IPC'nin iki temel modeli: paylaşımlı bellek ve mesaj geçirme.
- Üretici-tüketici: üretici `in` indisine yazar, tüketici `out` indisinden okur; `in == out` ise tampon boş, `(in + 1) % BUFFER_SIZE == out` ise dolu.
- Tampon türleri: sıfır kapasite (rendezvous), sınırlı kapasite (dolunca gönderici bekler ya da hata alır), sınırsız kapasite (gönderici beklemez).
- Bloklayan = senkron, bloklamayan = asenkron. Bloklamayan `receive` ya geçerli bir mesaj ya da boş (null) mesaj döndürür.
- Doğrudan iletişimde karşı taraf adıyla belirtilir; dolaylı iletişimde benzersiz kimliği olan posta kutusu (mailbox, port) kullanılır.
- Soket = IP adresi + port. IP bir makineyi, port o makinedeki süreci (servisi) adresler. 1024 altındaki portlar iyi bilinen (well known) portlardır.
- Sıradan boru: tek yön, ebeveyn-çocuk ilişkisi gerekir. Adlı boru (FIFO): ilişki gerekmez, birden çok süreç kullanabilir.
- Paralellik: aynı anda birden çok iş. Eşzamanlılık: zaman paylaşımıyla hepsinin ilerlemesi.
- Amdahl: $\text{speedup} \le \dfrac{1}{S + \frac{1-S}{N}}$; %25 seri, 2 çekirdek için 1,6 kat; $N \to \infty$ iken sınır $1/S$.
- Çoktan-bire: bir iş parçacığı bloklanınca hepsi bloklanır. Birden-bire: eşzamanlılık yüksek, iş parçacığı sayısı sınırlanır. Çoktan-çoğa: bloklanma diğerlerini durdurmaz.
- `pthread_create(&tid, &attr, runner, argv[1])`: kimlik, öznitelik, başlangıç fonksiyonu, `void *` parametre.
- `pthread_join` bloklayan bir çağrıdır; joinable iş parçacığının bitmesini bekler. Detached iş parçacığı beklenmez.
- İptal türleri: asenkron (hemen) ve ertelenmiş (iptal noktasında).
- Thread-local storage, C'deki `static` yerel değişkene benzer biçimde iş parçacığına özel kalıcı veri sağlar.

## Detaylı Açıklamalar

- **IPC ve işbirlikçi süreçler:** Bir işi hızlandırmak için iş ya veri üzerinden ya da görev üzerinden bölünür. Veri bölmeye örnek, çarpışma deneylerinde gözlenen çok sayıda parçacığın verisinin parçalara ayrılıp işlenmesidir. Görev bölmeye örnek, canlı bir video üzerinde çalışan bir boru hattıdır (pipeline): bir süreç kameradan görüntüyü alır, bir başkası ön işler, bir başkası asıl işlemi yapıp ekrana verir. Aradaki her aşama bir tampona yazar, sonraki aşama oradan okur. Bu yüzden aşamalar arasında üretici-tüketici ilişkisi vardır.
- **Sınırlı tampon kodu:** Tampon, `item` tipinde elemanlardan oluşan dairesel bir dizidir. Tüketici kodu ekrandan (00:15:00):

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

  - Üretici, `(in + 1) % BUFFER_SIZE == out` olduğu sürece bekler (tampon dolu), sonra `buffer[in]`'e yazar ve `in`'i artırır. <!-- BELİRSİZ: Üretici slaytı karelerde görünmüyor; kod altyazıdaki anlatımdan kuruldu. -->
  - Sorun: tampona yazma ile indis artırma ayrı adımlardır. Arada bağlam değişimi olursa veri kaybolur ya da eski veri okunur.
- **Mesaj geçirme tasarımı:** `send` ve `receive` soyut olarak basit görünür, ama gerçekte hedef, kaynak, boyut gibi ek parametreler gerekir. İşletim sistemini geliştiren kişi bağlantının nasıl kurulacağına, ikiden çok süreci bağlayıp bağlayamayacağına, kapasitesine, mesaj boyuna ve yönüne karar verir.
- **Dolaylı iletişimde alıcı seçimi:** P1, P2 ve P3 aynı posta kutusunu paylaşıyorsa P1'in gönderdiği mesajı kimin alacağı belirsizdir. Seçenekler: bir bağlantıyı en çok iki süreçle sınırlamak, aynı anda yalnız bir sürecin `receive` yapmasına izin vermek ya da sistemin alıcıyı seçip göndericiye bildirmesi. İlki gerçeklemeyi en kolay, sonuncusu en karmaşık olanıdır.
- **Bloklama:** TCP ya da UDP'de `send`/`sendto` mesajı protokol yığınına devredip döner; bu doğası gereği bloklamayan bir gönderimdir. `receive` ise doğası gereği bloklar. Zamanlı alma (timed receive) ya da `ioctl` ile bloklamayan moda geçme gibi yollarla bu davranış değiştirilebilir.
- **POSIX paylaşımlı bellek:** Üretici paylaşımlı bellek nesnesini oluşturur, `ftruncate` ile boyutunu belirler, belleğe eşler ve yazar. Tüketici aynı nesneyi açar, bir işaretçiye eşler ve okur. Nesne bir dosya ya da soket gibi açılıp kapatılmalıdır; ona başvuran süreç kaldıkça nesne yaşamaya devam eder, bu yüzden bağ koparılmalıdır (unlink).
- **Boru ve kabuk:** `ls -la | grep <ad> | wc` gibi bir komutta kabuk her komut için bir süreç oluşturur (`fork` + `exec`) ve birinin standart çıktısını borunun yazma ucuna, diğerinin standart girdisini okuma ucuna bağlar. Bir boru üç süreçle teknik olarak ilişkilendirilebilir (bir yazan, iki okuyan), ama okunan veri borudan çıktığı için iki okuyucu aynı veriyi alamaz.
- **İş parçacıkları ve modeller:** İş parçacıkları kodu, veriyi ve dosyaları paylaşır; her birinin kendi yazmaçları ve yığını vardır. Kullanıcı düzeyindeki iş parçacıklarının çekirdek iş parçacıklarına eşlenmesi gerekir. Çoktan-çoğa modelde örneğin 4 kullanıcı iş parçacığı 3 çekirdek iş parçacığına eşlenirse, biri bloklandığında kalanlar çalışmaya devam eder. Önemli işler için bir kullanıcı iş parçacığı tek bir çekirdek iş parçacığına bağlanabilir; bu iki düzeyli modeldir.
- **Amdahl yasası (ekrandan, 01:20:00):** %75 paralel, %25 seri bir uygulamada 1 çekirdekten 2 çekirdeğe geçiş $1/(0{,}25 + 0{,}75/2) = 1{,}6$ kat hızlanma verir. Çekirdek sayısı arttıkça kazanç azalır ve hızlanma $1/S = 4$'e yaklaşır.
- **Pthreads örneği (ekrandan, 01:30:00):** `runner` fonksiyonu `atoi(param)` ile üst sınırı alır, 1'den üst sınıra kadar sayıları global `sum` değişkenine toplar ve `pthread_exit(0)` ile biter. Ana iş parçacığı `pthread_join(tid, NULL)` ile bekler ve `sum`'ı yazar. Derleme sırasında Pthreads kütüphanesi bağlanmalıdır.
- **İş parçacığı iptali:** `pthread_cancel(tid)` bir iptal isteğidir. İptal kapalıysa (disabled) iş parçacığı sonlandırılamaz. Ertelenmiş modda iptal, iş parçacığı bir iptal noktasına ulaştığında gerçekleşir; asenkron modda hemen gerçekleşir.
- **Zamanlayıcı etkinleştirmeleri:** Çoktan-çoğa ve iki düzeyli modellerde çekirdek, iş parçacığı kütüphanesine upcall ile haber verir. Böylece uygulama doğru sayıda çekirdek iş parçacığını koruyabilir. Ayrıntısı CPU zamanlama konusunda ele alınacak.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
