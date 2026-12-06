# Ders 8 Çalışma Özeti

## Genel Konular

- Dersin tarihi 30 Kasım 2021 Salı. Ders çevrim içi yapıldı; kayıtta yalnız paylaşılan slayt ekranı görünüyor.
  - Asıl anlatım yaklaşık 00:09'da başlar. İlk dakikalar katılımcı bekleme ve sorulardır.
  - Slaytlar Silberschatz, Galvin ve Gagne, *Operating System Concepts*, 9. baskı, Bölüm 5: Process Synchronization (karelerden).
  - Ders Bounded Buffer probleminin semafor çözümünden sonra, Readers-Writers probleminden önce bitti (yaklaşık 01:14).
- Senkronizasyona neden ihtiyaç var?
  - Bağımsız süreçler (independent) ve birbirini etkileyen işbirlikçi süreçler (cooperating processes).
  - Paylaşılan bellek gibi IPC yöntemleriyle ya da aynı süreçteki iş parçacıklarının ortak code/data alanıyla veri paylaşımı.
  - Paylaşılan veriye yalnız okuma sorun çıkarmaz; birden fazla süreç değişiklik yapıyorsa senkronizasyon gerekir.
  - Eş zamanlı (concurrent) ve paralel çalışma ayrımı.
- Producer-consumer probleminde `counter` değişkeni
  - Eski çözümde buffer'ın yalnız `BUFFER_SIZE - 1` gözü kullanılabiliyordu; `counter` ile bu eksiklik giderilir.
  - `counter++` ve `counter--` makine düzeyinde üç ayrı komuta denk düşer, araya kesme girebilir.
- Yarış durumu (race condition)
  - Sonucun komutların çalışma sırasına bağlı olması; slayttaki örnekte `counter = 5` iken üretici 6, tüketici 4 sonucunu yazıyor (ekrandan, 00:25:00).
- Kritik bölge problemi (critical-section problem)
  - Entry section, critical section, exit section, remainder section yapısı.
  - İki süreç için `turn` değişkenli ilkel çözüm.
  - Çözümde aranan özellikler: karşılıklı dışlama (mutual exclusion), ilerleme (progress), sınırlı bekleme (bounded waiting).
  - İşletim sisteminde kritik bölge: preemptive ve non-preemptive çekirdek.
- Peterson çözümü
  - `flag[i]` girme isteğini, `turn` sıranın kimde olduğunu gösterir; süreç sırayı karşı tarafa verir.
  - Yalnız iki süreç için çalışır.
- Senkronizasyon donanımı
  - Bütün donanım çözümleri kilitleme (locking) fikrine dayanır.
  - Tek işlemcide kesmeleri kapatma ve sakıncaları; mikrodenetleyicide kullanılabilirliği.
  - Atomik komutlar: `test_and_set` ve `compare_and_swap`; Intel'de exchange komutu.
- Mutex kilitleri
  - `acquire()` ve `release()`; meşgul bekleme (busy waiting) ve spinlock.
- Semaforlar
  - `wait()` (P) ve `signal()` (V) işlemleri, tamsayı semafor değeri.
  - Meşgul beklemeli ve bekleme kuyruklu gerçekleme; tek ve çok işlemcide hangisinin uygun olduğu.
  - Sayan (counting) ve ikili (binary) semafor.
  - Yanlış kullanımın yol açtığı kilitlenme (deadlock) örneği, açlık (starvation), öncelik tersinmesi (priority inversion).
- Senkronizasyonun klasik problemleri
  - Bounded Buffer, Readers-Writers, Dining Philosophers (adları sayıldı).
  - Bounded Buffer'ın `mutex`, `full`, `empty` semaforlarıyla çözümü.

## Hocanın Özellikle Vurguladığı Kısımlar

- Programlama dilindeki tek bir deyim çoğu zaman birden fazla makine komutuna denk düşer.
  - İşlemci kesmeyi komut ortasında değil, bir komutun fetch-decode-execute döngüsü bittikten sonra, bir sonraki komuta geçmeden kontrol eder. Bu yüzden `counter++` gibi atomik olmayan bir işlemin üç komutunun arasında süreç kesilebilir.
- Bilgisayar sistemlerinden deterministik davranış bekleriz.
  - Hoca yarış durumunu aynı takımın her maçta farklı skorla bitirmesine benzetti: aynı kod, farklı çalışma sırasıyla farklı sonuç üretiyor.
- Yalnız karşılıklı dışlamayı sağlamak kritik bölge problemini çözmez.
  - İçeri girmek isteyen süreçlerin ilerleyebilmesi ve sonsuza kadar bekletilmemesi de gerekir.
- Kritik bölge yalnız işletim sisteminin değil, uygulama geliştiricinin de problemidir.
  - İşletim sistemi mekanizmaları sağlar; onları doğru kullanmak uygulama geliştiricinin sorumluluğudur. Semaforlardaki kilitlenme örneği araçtan değil, kötü programlamadan doğar.
- Peterson çözümü neden her yerde kullanılmıyor?
  - Temel olarak iki süreçle çalışır; daha fazla süreç için çok sayıda kontrol gerekir ve kontrol sırasında kesilme bu kontrolleri geçersiz kılar.
- Kesmeleri kapatmak genel amaçlı sistemde kabul edilemez.
  - İşletim sistemi kesmeyle sürülür (interrupt driven); kesmeleri kapatmak bütün sistemi tek bir sürecin insafına bırakır. Çok işlemcide de verimsizdir.
- Donanım atomik komutları işletim sisteminin alt düzeyde kullanması için uygundur, uygulama geliştiricinin doğrudan kullanması için uygun değildir.
- Spinlock ile bekleme mi, bekleme kuyruğu mu?
  - Tek işlemcide boşuna dönmek yerine süreci bekleme kuyruğuna almak mantıklıdır.
  - Çok işlemcide ve kısa bekleme sürelerinde spinlock tercih edilir; bağlam değişimi maliyetinden kaçınılır.

## Kısa Tekrar Notları

- `counter++` = `register1 = counter; register1 = register1 + 1; counter = register1`.
- Yarış durumu: paylaşılan veriye eş zamanlı erişimde sonucun çalışma sırasına bağlı olması.
- Kritik bölge çözümü üç şartı sağlamalı: mutual exclusion, progress, bounded waiting.
- Non-preemptive çekirdek kernel modda yarış durumundan büyük ölçüde arınmıştır; preemptive çekirdekte paylaşılan çekirdek yapıları korunmalıdır.
- Peterson: `flag[i] = true; turn = j; while (flag[j] && turn == j);` sonra kritik bölge, çıkışta `flag[i] = false`.
- `test_and_set`: eski değeri döndürür, hedefi TRUE yapar; atomik çalışır.
- `compare_and_swap`: mevcut değer beklenen değere eşitse yeni değeri yazar.
- Mutex: `acquire()` kullanılabilir olana kadar döner (busy wait), sonra `available = false`; `release()` `available = true` yapar.
- Spinlock: kilidi beklerken sürekli kontrol ederek işlemciyi meşgul eden kilit.
- Semafor: tamsayı; `wait()` değeri azaltır (değer uygun değilse bekler), `signal()` artırır.
- İkili semafor 0 ile 1 arasında değer alır ve mutex'e denktir; sayan semaforun değeri sınırsızdır.
- S ve Q 1'e ilklendirilmiş iken P0 `wait(S); wait(Q);`, P1 `wait(Q); wait(S);` derse araya giren bir sırayla kilitlenme oluşur.
- Açlık: bir sürecin belirsiz uzun süre kaynaktan uzak kalması; yaşlandırma (aging) ile çözülebilir.
- Öncelik tersinmesi: düşük öncelikli süreç yüksek öncelikli sürecin ihtiyaç duyduğu kilidi tutuyor; çözümü öncelik kalıtımı (priority inheritance).
- Bounded Buffer: `mutex = 1`, `full = 0`, `empty = n`. Üretici `wait(empty); wait(mutex); ... signal(mutex); signal(full);`, tüketici `wait(full); wait(mutex); ... signal(mutex); signal(empty);`.

## Detaylı Açıklamalar

- **Yarış durumu örneği.** Üretici `counter`'ı artırırken, tüketici azaltırken her işlem üç komuta ayrılır: değeri yazmaca al, yazmaçta değiştir, belleğe geri yaz. Başlangıçta `counter = 5` iken slayttaki sıra şöyledir (ekrandan, 00:25:00): S0 üretici `register1 = counter` (5), S1 üretici `register1 = register1 + 1` (6), S2 tüketici `register2 = counter` (5), S3 tüketici `register2 = register2 - 1` (4), S4 üretici `counter = register1` (counter = 6), S5 tüketici `counter = register2` (counter = 4). Bir artırma ve bir azaltmadan sonra doğru değer 5 olmalıyken sonuç 4 çıkar; S4 ile S5'in sırası değişseydi 6 çıkardı. Bu değerler python ile adım adım izlenerek doğrulandı. `register1` ve `register2` farklı adlarla gösterilir ama aslında iki sürecin ayrı yazmaç kümelerinde saklanan, büyük olasılıkla aynı fiziksel yazmaçtır.
- **Kritik bölge yapısı.** Her süreç bir döngü içinde gösterilir, çünkü kritik bölgeye tekrar tekrar girer. Giriş kısmı (entry section) genellikle işin zor tarafıdır; çıkış kısmı (exit section) hakkı başkasına bırakır; geri kalan kod remainder section'dır. En basit iki süreçli çözümde Pi, `turn == j` olduğu sürece `while (turn == j);` ile bekler, kritik bölgeden çıkınca `turn = j` yapar (ekrandan, 00:30:00). `turn` başta i ya da j'ye ilklendirilmelidir. Hoca bunun çok ilkel ve her durumda işe yaramayan bir örnek olduğunu söyledi.
- **Çözümün şartları.** Kritik bölgede aynı anda birden fazla süreç olmamalıdır (mutual exclusion). Ama yalnız bu yetmez: içerideki süreç çıktığı hâlde diğerleri girmekten alıkonuyorsa ya da kaynak boşken kullanılamıyorsa süreçler ilerleyemez (progress). Ayrıca bir sürecin sonsuza kadar ya da çok uzun süre bekletilmesi önlenmelidir (bounded waiting).
- **Çekirdekte kritik bölge.** Kullanıcı süreci sistem çağrısı yaptığında çekirdek kodu o sürecin adına çalışır. Çekirdek non-preemptive ise kernel moddaki süreç ancak kernel moddan çıkınca, bloklanınca ya da işlemciyi kendi isteğiyle bırakınca işlemciyi bırakır; kernel modda yarış durumu esasen oluşmaz. Preemptive çekirdekte paylaşılan çekirdek veri yapıları da kritik bölge oluşturur (ekrandan, 00:35:00).
- **Peterson çözümü.** İki paylaşılan değişken kullanılır: `flag[i]` Pi'nin kritik bölgeye girmek isteyip istemediğini, `turn` sıranın kimde olduğunu gösterir. Pi önce `flag[i] = true` ile niyetini belirtir, sonra `turn = j` ile kibarca sırayı karşı tarafa verir; `while (flag[j] && turn == j);` ile karşı taraf hem girmek istiyor hem sıra ondaysa bekler. Kritik bölgeden çıkınca `flag[i] = false` yapar (ekrandan, 00:40:00). Pj'nin kodu i ile j yer değiştirilerek elde edilir. Bir öğrenci beklemenin işlemciyi meşgul ettiğini söyledi; hoca asıl sorunun süreç sayısı olduğunu gösterdi: üç ya da dört süreçte her biri için ayrı kontrol gerekir ve kontroller arasında kesilme olursa yapılan kontrol geçersizleşir. Peterson çözümü temelde iki süreç içindir.
- **Kesmeleri kapatmak.** Tek işlemcide kritik bölgeye girmeden kesmeler kapatılırsa kod kesintisiz çalışır. Sakıncası, işletim sisteminin kesmeyle sürülmesidir: kesmeler kapalıyken sistem tek sürecin insafına kalır. Bütün kodu tek bir ekibin yazdığı, işletim sistemi olmayan bir mikrodenetleyicide bu yöntem kullanılabilir. Çok işlemcili sistemde kesmeyi kapatma isteğinin bütün işlemcilere iletilmesi gerekir ve bu süre boyunca kaynaklar verimli kullanılamaz (ekrandan, 00:45:00).
- **Atomik komutlar.** Modern makineler bölünmeden çalışan (non-interruptible) özel komutlar sağlar: ya bir bellek sözcüğünü test edip değer atar ya da iki bellek sözcüğünün içeriğini takas eder. `test_and_set(boolean *target)` hedefin eski değerini `rv`'de saklar, hedefi `TRUE` yapar ve `rv`'yi döndürür (ekrandan, 00:50:00). Kilit başta `false`'tır; süreç `test_and_set(&lock)` `true` döndürdüğü sürece boş deyimle döner, `false` döndürdüğünde kilidi almış olur ve kritik bölgeye girer; çıkışta `lock = false` yapar. `compare_and_swap` ise mevcut değer beklenen değere (örnekte 0) eşitse yeni değeri (1) yazar; çıkışta kilit tekrar 0 yapılır. Bu komutlar çok işlemcili ortamda bile kritik bölgenin sırayla çalıştırılmasını sağlar. <!-- BELİRSİZ: test_and_set kullanım kodu ve compare_and_swap slaytı karelerde görülmedi; anlatımdan aktarıldı. -->
- **Mutex ve spinlock.** İşletim sistemi uygulama geliştiriciye mutex, semafor ve monitör gibi yazılım araçları sunar. Mutex'in iki işlemi vardır: `acquire()` `while (!available);` ile kilit boşalana kadar döner, sonra `available = false` yapar; `release()` `available = true` yapar. Kritik bölgeden önce `acquire`, sonra `release` çağrılır (ekrandan, 00:55:00). Bekleyen süreç sürekli "boşaldı mı?" diye sorarak işlemci zamanı harcar; buna meşgul bekleme (busy waiting), bu kilide spinlock denir. Hoca bunu bankta oturmak yerine kapı önünde volta atarak beklemeye benzetti.
- **Semaforlar.** Bir öğrencinin önerisi üzerine hoca şu fikri kurdu: kilit boş değilse süreci bir bekleme kuyruğuna koymak, başka bir süreç kilidi boşaltınca kuyruktakileri hazır kuyruğuna (ready queue) almak. Semafor bunu sağlar. Semafor bir tamsayıdır; `wait()` değer sıfır ya da altındayken bekler, değer pozitifse azaltır; `signal()` değeri artırır. Bu işlemlerin atomik yapılması gerekir; bu hâliyle semaforun mutex'ten farkı yoktur. Gerçeklemede `wait()` meşgul beklemeli olabilir ya da süreç semaforun bekleme kuyruğuna alınabilir. `wait()` ve `signal()` kodunun kendisi de bir kritik bölgedir; kod kısa olduğundan ve kritik bölge seyrek doluysa buradaki meşgul bekleme azdır, ama uygulamalar kritik bölgelerde uzun süre kalabileceği için meşgul bekleme iyi bir çözüm değildir (ekrandan, 01:00:00).
- **Tek işlemci ve çok işlemci.** Tek işlemcide sürekli dönen süreç işe yarar bir şey yapmaz; onu bekleme kuyruğuna alıp işlemciyi gerçekten iş yapacak sürece vermek daha iyidir. Ancak bunun da bir maliyeti vardır: süreç çalışma durumundan bekleme kuyruğuna, sonra `signal` ile hazır kuyruğuna taşınır. Çok işlemcide bekleme kısa sürecekse bir işlemcinin spinlock'ta dönmesi, bağlam değişimi maliyetinden daha ucuzdur.
- **Sayan ve ikili semafor.** İkili semafor yalnız 0 ve 1 değerini alır ve mutex kilidine denktir. Sayan semaforun değeri, kaç kaynakla ilklendirildiyse o kadar olabilir. Semaforlarla sıralama da sağlanabilir: `synch = 0` iken P1 `S1; signal(synch);`, P2 `wait(synch); S2;` yaparsa S2 her zaman S1'den sonra çalışır (ekrandan, 01:05:00).
- **Kilitlenme örneği.** S ve Q semaforları 1'e ilklendirilmiştir. P0 `wait(S); wait(Q); ... signal(S); signal(Q);`, P1 `wait(Q); wait(S); ... signal(Q); signal(S);` çalıştırır (ekrandan, 01:10:00). Her biri tek başına sorunsuz çalışır. P0 iki semaforu alıp kritik bölgedeyken kesilirse P1 `wait(Q)`'da bloklanır, P0 sinyal verince devam eder; bu sırada sorun yoktur. Ama P0 `wait(S)` dedikten (S = 0) hemen sonra kesilir, P1 `wait(Q)` derse (Q = 0) P0 `wait(Q)`'da, P1 `wait(S)`'de bloklanır ve ikisi birbirini sonsuza kadar bekler. Bu sıra python ile izlenerek doğrulandı.
- **Açlık ve öncelik tersinmesi.** Açlık, bir sürecin belirsiz uzun süre bir kaynaktan (semafor ya da işlemci) uzak tutulmasıdır. Örneğin bekleyen sürecin kuyruktan çıkmasını sağlayacak `signal`'ı yapacak süreç, öncelik tabanlı zamanlama yüzünden hiç çalıştırılamıyor olabilir. Çözümlerden biri yaşlandırmadır (aging): uzun süre çalışamayan sürecin önceliği zamanla artırılır. Düşük öncelikli bir süreç yüksek öncelikli süreçlerin ihtiyaç duyduğu kilidi tutuyorsa (öncelik tersinmesi), kilidi tutan sürecin önceliği geçici olarak yükseltilir (priority inheritance).
  - Ders sonrası not: Hoca açlığın çözümleri arasında "priority inversion yapabilirsiniz" dedi; priority inversion bir çözüm değil problemin adıdır, çözümü slaytta da yazdığı gibi priority-inheritance protokolüdür (ekrandan, 01:10:00).
- **Bounded Buffer.** n gözlü buffer'ın her gözünde bir öğe tutulur. Üç semafor kullanılır: kritik bölgeyi koruyan ikili `mutex` (1), dolu göz sayısını tutan sayan `full` (0) ve boş göz sayısını tutan sayan `empty` (n). Üretici önce boş göz bekler (`wait(empty)`), sonra karşılıklı dışlama için `wait(mutex)` der, öğeyi koyar, `signal(mutex)` ve bir göz daha dolduğu için `signal(full)` der. Tüketici `wait(full)` ile dolu göz bekler, `wait(mutex)` ile girer, öğeyi alır, `signal(mutex)` ve bir göz boşaldığı için `signal(empty)` der. <!-- BELİRSİZ: Bounded Buffer kod slaytı karelerde görülmedi; adımlar anlatımdan aktarıldı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
