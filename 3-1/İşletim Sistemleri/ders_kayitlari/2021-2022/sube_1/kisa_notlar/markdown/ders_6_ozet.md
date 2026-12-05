# Ders 6 Çalışma Özeti

## Genel Konular

- Dersin tarihi 30 Kasım 2021 Salı. Ders çevrim içi (Zoom) yapıldı; asıl anlatım yaklaşık 00:09:04'te başlar.
  - Silberschatz, Operating System Concepts (9. baskı) Bölüm 5: Process Synchronization slaytları 5.2-5.33 arası işlendi.
- Süreç senkronizasyonuna giriş (background)
  - Eş zamanlı (concurrent) çalışma ile paralel çalışma farkı: tek işlemcide süreçler arasında hızlı geçişle "aynı anda çalışıyormuş gibi" bir görüntü oluşur; çok çekirdekli sistemlerde gerçek paralellik vardır.
  - Paylaşılan veriye (paylaşımlı bellek, aynı sürecin iş parçacıklarının ortak kod ve veri alanı) eş zamanlı erişim veri tutarsızlığına yol açabilir.
  - İşletim sistemi senkronizasyon araçlarını sağlar; bunları doğru kullanmak uygulamanın (programcının) sorumluluğundadır.
- Üretici-tüketici (producer-consumer) örneği ve `counter` değişkeni
  - `in`/`out` indisli tampon çözümünde `BUFFER_SIZE` kadar yer olsa da en fazla `BUFFER_SIZE - 1` öğe tutulabiliyordu.
  - Bütün tamponu kullanmak için dolu yer sayısını tutan ortak bir `counter` eklenir: üretici ekledikten sonra `counter++`, tüketici aldıktan sonra `counter--` yapar.
- Yarış durumu (race condition)
  - `counter++` ve `counter--` makine düzeyinde üç ayrı komuttur (yükle, artır/azalt, sakla). Kesme her komuttan sonra gelebildiği için bu komutlar iç içe geçebilir.
  - Sonuç çalışma sırasına bağlı olarak değişir; buna yarış durumu denir.
- Kritik bölge problemi (critical-section problem)
  - Giriş bölgesi (entry section), kritik bölge, çıkış bölgesi (exit section), kalan bölge (remainder section).
  - Çözümün üç şartı: karşılıklı dışlama (mutual exclusion), ilerleme (progress), sınırlı bekleme (bounded waiting).
- İşletim sistemi çekirdeğinde kritik bölge: kesintili (preemptive) ve kesintisiz (non-preemptive) çekirdek.
- Peterson çözümü: `flag[]` ve `turn` ile iki süreçli yazılım çözümü.
- Senkronizasyon donanımı
  - Kesmeleri kapatma (tek işlemcide), atomik komutlar: `test_and_set`, `compare_and_swap` (Intel'de `XCHG` benzeri değiş-tokuş komutu).
- Mutex kilidi (mutex lock): `acquire()` ve `release()`, meşgul bekleme (busy waiting) ve spinlock.
- Semafor (semaphore): `wait()`/`signal()` (P/V), bekleme kuyruğu ile uyutma, ikili (binary) ve sayan (counting) semafor.
- Semafor kullanımındaki tehlikeler: kilitlenme (deadlock), açlık (starvation), öncelik terslenmesi (priority inversion).
- Klasik senkronizasyon problemlerine giriş: sınırlı tampon (bounded buffer) problemi semaforlarla çözüldü; okuyucu-yazıcı (readers-writers) ve yemek yiyen filozoflar (dining philosophers) sonraki derse kaldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kesme anında süreç hemen bırakılmaz.
  - CPU bir komutun getir-çöz-çalıştır (fetch-decode-execute) döngüsünü tamamlar, ardından kesme olup olmadığını kontrol eder. Bu yüzden kesinti, yüksek düzey bir satırın (ör. `counter++`) ortasında, onu oluşturan makine komutlarının arasında olabilir.
- Yarış durumunda doğru sonuç ne 6 ne 4'tür.
  - `counter = 5` iken bir öğe eklenip bir öğe alındıysa doğru değer yine 5'tir. İç içe geçen çalışma 4 ya da 6 üretebilir.
- Kritik bölge protokolünü programcı kurar; araçları işletim sistemi sağlar. Bu ikisini karıştırmayın.
- Kritik bölge çözümlerinde önemli olan kritik bölgenin içi değil, giriş ve çıkışta yapılanlardır.
- Peterson çözümü yalnız iki süreç için uygundur.
  - Daha fazla süreçte `while` içinde bütün bayrakları kontrol etmek gerekir; kontrolün ortasında kesilebileceğiniz için bu yönetilemez. SMP sistemlerde de uygulanması zordur.
- Kesmeleri kapatmak genel amaçlı sistemde çözüm değildir.
  - İşletim sistemi kesme güdümlüdür (interrupt driven); kesmeleri kapatan uygulama işletim sistemini devreden çıkarır. Çok işlemcide kapatma isteğinin diğer çekirdeklere iletilmesi gecikme getirir. Tek süreçli mikrodenetleyicilerde ise kullanılabilir.
- Spinlock ile semafor (bekleme kuyruğu) arasında seçim sisteme bağlıdır.
  - Tek işlemcide CPU'yu meşgul beklemeyle harcamak istenmez, süreç bekleme durumuna alınır. Ama bu, bağlam değişimi ve semafor kuyruklarının tutulması gibi ek yük getirir.
  - Çok işlemcide ve kritik bölge kısa ise spinlock tercih edilebilir: diğer çekirdekler çalışmaya devam eder, bağlam değişimi yapılmaz.
- Semaforu sunmak işletim sisteminin, doğru kullanmak programcının sorumluluğudur; yanlış sıra kilitlenmeye yol açar.

## Kısa Tekrar Notları

- Concurrent = sırayla geçişle "aynı anda gibi"; parallel = gerçekten aynı anda.
- `counter++` → `register1 = counter; register1 = register1 + 1; counter = register1`.
- Yarış durumu: sonuç, paylaşılan veriye erişimlerin çalışma sırasına bağlı.
- Kritik bölge çözümü şartları: mutual exclusion, progress, bounded waiting.
- Kesintisiz çekirdek, çekirdek kipinde yarış durumundan büyük ölçüde arınmıştır; kesintili çekirdek daha duyarlı (responsive) ve gerçek zamanlı işler için daha uygundur.
- Peterson: `flag[i] = true; turn = j; while (flag[j] && turn == j);` ... `flag[i] = false;`. Yalnız 2 süreç.
- Donanım çözümleri kilitleme (locking) fikrine dayanır.
- `test_and_set`: eski değeri döndürür, hedefi `TRUE` yapar; atomiktir.
- `compare_and_swap`: bellekteki değer beklenen değere eşitse yeni değeri yazar, eski değeri döndürür; atomiktir.
- Mutex: `acquire()` müsait olana kadar döner (spinlock), `release()` müsait yapar.
- Semafor: tam sayı; yalnız atomik `wait()` (P) ve `signal()` (V) ile erişilir.
- İkili semafor 0-1 arası, mutex kilidi gibi; sayan semafor birden çok özdeş kaynak için (ör. birden çok yazıcı).
- Ters sırada `wait(S); wait(Q);` ve `wait(Q); wait(S);` kilitlenmeye yol açabilir.
- Sınırlı tampon: `mutex = 1`, `full = 0`, `empty = n`.

## Detaylı Açıklamalar

- **Neden senkronizasyon?** Çok programlı ve zaman paylaşımlı sistemlerde işlemci süreçler arasında sık sık değiştirilir (preemption). Bir sürecin çalışması herhangi bir anda kesilebilir. Süreçler birbirinden tamamen bağımsızsa sorun yoktur. Ama paylaşımlı bellek ya da aynı sürecin iş parçacıkları gibi ortak veriye erişen süreçler varsa, biri yazarken diğeri okuyup yazıyorsa sonuç bozulabilir. Seri programda hata ayıklama kolaydır; eş zamanlı sistemde bu karışıklık hatayı bulmayı zorlaştırır.
- **Üretici-tüketici ve counter (ekrandan, 00:25:00):** Tüketici kodu:

  ```c
  while (true) {
      while (counter == 0)
          ; /* do nothing */
      next_consumed = buffer[out];
      out = (out + 1) % BUFFER_SIZE;
      counter--;
      /* consume the item in next consumed */
  }
  ```

  Üretici simetrik olarak tampon doluyken bekler, öğeyi `buffer[in]`'e koyar, `in`'i artırır ve `counter++` yapar. Her biri tek başına çalıştığında kod doğrudur; sorun eş zamanlı çalışmadadır.
- **Yarış durumu örneği (ekrandan, 00:30:00):** Başlangıçta `count = 5`.

  | Adım | Süreç | İşlem | Sonuç |
  |---|---|---|---|
  | S0 | üretici | `register1 = counter` | register1 = 5 |
  | S1 | üretici | `register1 = register1 + 1` | register1 = 6 |
  | S2 | tüketici | `register2 = counter` | register2 = 5 |
  | S3 | tüketici | `register2 = register2 - 1` | register2 = 4 |
  | S4 | üretici | `counter = register1` | counter = 6 |
  | S5 | tüketici | `counter = register2` | counter = 4 |

  Doğru değer 5'tir; S4 ile S5'in sırası değişirse sonuç 6 olur (python ile kontrol edildi). Slaytta iki farklı yazmaç gösterilse de hoca, iki süreç aynı yazmacı (ör. akümülatör) kullansa bile sonucun değişmeyeceğini, çünkü kesmede yazmaç kümesinin kaydedilip geri yüklendiğini belirtti. Hoca yarış durumunu aynı iki takımın aynı kadroyla oynadığı maçların rüzgâr, yağmur gibi etkenlerle farklı sonuçlanmasına benzetti.
- **Kritik bölge problemi ve şartlar (ekrandan, 00:35:00):** Her süreç sonsuz döngüde giriş bölgesi, kritik bölge, çıkış bölgesi ve kalan bölgeden oluşur. Giriş ve çıkışta kilit, mutex ya da semafor gibi araçlar kullanılır.
  - Karşılıklı dışlama: bir süreç kritik bölgesindeyse diğerleri kendi kritik bölgelerinde olamaz. Hocanın benzetmesi: tek kişilik bir tuvalet ve önünde bekleyen on kişi.
  - İlerleme: kritik bölgede kimse yoksa ve girmek isteyen varsa, sıradakinin seçimi süresiz ertelenemez (tuvalet boşken kuyruk bekletilmez).
  - Sınırlı bekleme: bir süreç istek yaptıktan sonra diğerlerinin kaç kez girebileceğine bir sınır olmalıdır. Öncelik ya da "güçlü olan önce girer" düzeninde zayıf olan hiç giremeyebilir; bu açlıktır.
  - Her sürecin sıfırdan büyük bir hızla çalıştığı varsayılır; süreçlerin göreli hızı hakkında varsayım yapılmaz.
- **Çekirdekte kritik bölge (ekrandan, 00:40:00):** Çekirdekte de birden çok süreç çekirdek kipinde olabilir; örneğin açık dosyaların listesini iki süreç aynı anda değiştirirse liste bozulabilir. Kesintili çekirdek, çekirdek kipindeki sürecin kesilmesine izin verir; yarış durumları ele alınmalıdır, ama daha duyarlıdır ve gerçek zamanlı programlamaya daha uygundur. Kesintisiz çekirdekte süreç çekirdek kipinden çıkana, bloklanana ya da CPU'yu kendiliğinden bırakana kadar çalışır; çekirdek kipinde yarış durumu büyük ölçüde oluşmaz.
- **Peterson çözümü (ekrandan, 00:45:00):**

  ```c
  do {
      flag[i] = true;
      turn = j;
      while (flag[j] && turn == j);
          critical section
      flag[i] = false;
          remainder section
  } while (true);
  ```

  `flag[i]` sürecin girmeye hazır olduğunu, `turn` sıranın kimde olduğunu gösterir. Süreç kendi bayrağını kaldırır ama sırayı karşı tarafa verir (hocanın deyişiyle "nezaket gösterir"). Karşı taraf hazırsa ve sıra ondaysa bekler. Karşı taraf çıkışta `flag[j] = false` yapınca döngü biter. Yazılım temelli olması güzel yanıdır; yalnız iki süreçle sınırlıdır.
- **Donanım desteği (ekrandan, 00:50:00):** Bütün donanım çözümleri kritik bölgeyi kilitle korumaya dayanır. Tek işlemcide kesmeler kapatılabilir; ama bu, genel amaçlı sistemde işletim sistemini devreden çıkarır, çok işlemcide verimsizdir ve ölçeklenmez. Modern makineler atomik (kesilemez) komutlar sunar: tek komut, normalde birkaç komut gerektiren işi bölünmeden yapar.
  - `test_and_set` (ekrandan, 00:55:00): `rv = *target; *target = TRUE; return rv;`. Çok işlemcide aynı anda çağrılsa bile işlemler sırayla gerçekleşir. Kullanımda `lock` başta `false`tur; `test_and_set(&lock)` `true` döndürdükçe süreç döner, `false` döndürünce kritik bölgeye girer.
  - `compare_and_swap`: üç parametre alır (adres, beklenen değer, yeni değer). Bellekteki değer beklenen değere eşitse yeni değer yazılır. Kilit 0 ile başlatılır; süreç 0'ı 1 yapmaya çalışır, eski değer 0 değilse döner, 0 ise girer. <!-- BELİRSİZ: compare_and_swap slaytının karesi yok; kod ayrıntısı yalnız altyazıdaki anlatımdan. -->
- **Mutex kilidi (ekrandan, 01:00:00):**

  ```c
  acquire() {
      while (!available)
          ; /* busy wait */
      available = false;
  }
  release() {
      available = true;
  }
  ```

  Altta atomik komutlarla gerçeklenir. Kilit müsait değilse süreç sürekli kontrol ederek bekler (meşgul bekleme). Bu yüzden spinlock adını alır. Hoca bunu yolculukta sürekli "geldik mi?" diye soran çizgi film karakterine benzetti.
- **Semafor (ekrandan, 01:05:00):** Dijkstra'nın önerdiği, mutex'ten daha gelişmiş bir araçtır. `S` bir tam sayıdır ve yalnız atomik `wait()` ve `signal()` ile erişilir (Felemenkçe adlarından dolayı P ve V). Slayttaki tanım meşgul beklemelidir: `wait(S) { while (S <= 0); S--; }`, `signal(S) { S++; }`. Hoca uygulamada beklemenin bekleme kuyruğu ile yapıldığını anlattı: değer uygun değilse süreç bekleme durumuna alınır, `signal` gelince bekleyen süreç hazır (ready) kuyruğuna taşınır ve zamanlayıcı seçer.
- **Semafor kullanımı (ekrandan, 01:10:00):** İkili semafor 0-1 arasındadır ve mutex kilidine denktir. Sayan semafor sınırsız tam sayı aralığındadır; birden çok özdeş kaynağı (hocanın örneği: beş paralel yazıcı, on süreç) yönetmek için kullanılır. Slaytta ayrıca `synch = 0` ile `S1`'in `S2`'den önce çalışmasını sağlama örneği vardır: P1 `S1; signal(synch);`, P2 `wait(synch); S2;`.
- **Kilitlenme, açlık, öncelik terslenmesi (ekrandan, 01:15:00):** `S` ve `Q` 1 ile başlatılır. P0 `wait(S); wait(Q);`, P1 `wait(Q); wait(S);` yapar. P0 `S`'yi alıp kesilir, P1 `Q`'yu alıp `S`'yi beklerse ikisi de birbirinin elindekini sonsuza dek bekler. Bir semafor kuyruğunda bekleyen sürece hiç `signal` gelmezse süresiz bloklanma (açlık) olur. Bekleme düşük öncelikli bir sürecin bıraktığı kilide bağlıysa, öncelik tabanlı zamanlamada sorun büyür; slayta göre bu öncelik terslenmesidir ve öncelik kalıtımı (priority inheritance) ile çözülür.
  - Ders sonrası not: Hoca açlığın çözümü olarak "priority inversion yapabilirsiniz" dedi ve bekleyen sürecin önceliğini yavaş yavaş artırmayı anlattı. Öncelik terslenmesi sorunun adıdır; önceliği zamanla artırma tekniğinin adı büyük olasılıkla yaşlandırma (aging), slayttaki çözüm ise öncelik kalıtımıdır.
- **Sınırlı tampon problemi (ekrandan, 01:20:00):** `n` tamponlu bir havuz; `mutex = 1` (ikili), `full = 0`, `empty = n` (sayan). Üretici:

  ```c
  do {
      /* produce an item in next_produced */
      wait(empty);
      wait(mutex);
      /* add next produced to the buffer */
      signal(mutex);
      signal(full);
  } while (true);
  ```

  Tüketici simetrik çalışır: `wait(full); wait(mutex);` öğeyi alır, `signal(mutex); signal(empty);`.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
