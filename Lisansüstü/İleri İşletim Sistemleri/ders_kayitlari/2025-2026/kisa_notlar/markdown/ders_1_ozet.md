# Ders 1 Çalışma Özeti

## Genel Konular

- İş parçacıklarına (thread) devam: neden thread kullanılır
  - Birden fazla proses oluşturmak görev paylaştırmanın bir yoludur, ama prosesler arası haberleşme ek işletim sistemi servisleri ister. Thread'ler aynı işi daha ekonomik yapar; en basit haliyle ortak bir değişken üzerinden haberleşebilirler.
  - Veri paralelliği (data parallelism) ve görev paralelliği (task parallelism) iki bakış açısıdır. Farklı çekirdeklere farklı görevler atanarak iş daha kısa sürede yapılır. Bunun için donanım desteği ile birlikte kernel ve kullanıcı seviyesinde thread yönetimi gerekir.
- Kullanıcı thread'leri ve kernel thread'leri (ekrandan, 00:10:00)
  - Kullanıcı thread'leri kullanıcı seviyesindeki thread kütüphanesi ile yönetilir. Üç temel kütüphane: POSIX Pthreads, Windows thread'leri, Java thread'leri.
  - Kernel thread'leri çekirdek tarafından desteklenir: Windows, Solaris, Linux, Tru64 UNIX, Mac OS X gibi neredeyse bütün genel amaçlı işletim sistemlerinde vardır.
  - Kullanıcı seviyesinden donanıma doğrudan erişilemez; sistem çağrısı (system call) arayüzü kullanıcı ve kernel katmanlarını ayırır. Thread de işlemci ve bellek gibi işletim sisteminin yönetmesi gereken bir kaynaktır.
- Çoklu thread modelleri
  - Adlandırmada ilk kısım kullanıcı thread'i sayısını, ikinci kısım kernel thread'i sayısını gösterir.
  - Çoka bir (many-to-one): çok sayıda kullanıcı thread'i tek kernel thread'ine bağlanır. Kernel'de az thread tüketilir; ama bir thread bloklayan bir çağrı yaparsa bütün sistem bloklanır.
  - Bire bir (one-to-one): her kullanıcı thread'ine bir kernel thread'i. Bloklanma sorunu yoktur, ama kernel'de çok thread tüketilir. Bu bir ödünleşmedir (trade-off).
  - Çoka çok (many-to-many): M kullanıcı thread'i N kernel thread'ine eşlenir ($M > N$). Daha ekonomik ve daha az bloklanma vardır; ama eşleme algoritmasına bağlı olarak bazı kullanıcı thread'lerine çok az kernel thread'i düşebilir, açlık (starvation) ortaya çıkabilir.
  - İki seviyeli model: çoka çok ile bire birin hibriti. Çok öncelikli görevler doğrudan bir kernel thread'ine bağlanır, diğerleri çoka çok kullanır.
- Thread kütüphaneleri (ekrandan, 00:15:00)
  - Thread kütüphanesi programcıya thread oluşturma ve yönetme API'si sunar. İki uygulama yolu: tamamen kullanıcı alanında bir kütüphane ya da işletim sisteminin desteklediği kernel seviyesinde bir kütüphane.
  - Pthreads: thread fonksiyonu `void *` döndürür ve `void *` parametre alır, böylece her türden veri alıp döndürebilir. `pthread_attr_init` varsayılan özellikleri atar, `pthread_create(&tid, &attr, runner, argv[1])` thread'i oluşturur, `pthread_join(tid, NULL)` bitmesini bekler, `pthread_exit(0)` thread'i sonlandırır (ekrandan, 00:20:00).
  - Birden fazla thread bir dizi ve döngüyle oluşturulur. Beş thread'li "merhaba" örneğinde thread'ler 0, 1, 2, 3, 4 sırasıyla oluşturulsa da çıktı karışık sırada gelir; çünkü ana thread ile birlikte altı yürütme akışını işletim sistemi kendi planlamasıyla çalıştırır.
  - Java: `Runnable` arayüzünün `run()` metodu doldurulur; thread `start()` ile başlatılır (`run()` doğrudan çağrılırsa yeni thread oluşmaz), `join()` ile beklenir. Örnekte `Sum`, `Summation implements Runnable` ve sürücü sınıf olmak üzere üç sınıf vardır (ekrandan, 00:25:00).
  - Örtük (implicit) thread oluşturma: Java concurrent paketindeki thread havuzları, OpenMP derleyici direktifleri (bir döngünün paralel çalıştırılması), Grand Central Dispatch (bir bloğun paralel çalıştırılması).
- Thread'lerle ilgili sorunlar (ekrandan, 00:30:00)
  - `fork()` ve `exec()` çağrılarının anlamı, sinyal işleme (senkron ve asenkron), hedef thread'in iptali (asenkron ya da ertelenmiş), thread'e özel yerel bellek (thread-local storage), zamanlayıcı aktivasyonları (scheduler activations).
  - Hafif proses (lightweight process, LWP): çoka çok ve iki seviyeli modelde kullanıcı thread'ini kernel thread'ine bağlayan ara veri yapısıdır; bir sanal işlemci gibi davranır. Kaç LWP olacağı ve nasıl çalışacağı ayrı bir tasarım sorusudur.
- Proses senkronizasyonu: arka plan (ekrandan, 00:40:00)
  - Prosesler eş zamanlı çalışabilir ve her an kesilip yarım kalabilir. Paylaşılan veriye eş zamanlı erişim veri tutarsızlığına yol açabilir. Tutarlılık için işbirliği yapan proseslerin sıralı (orderly) yürütülmesini sağlayan mekanizmalar gerekir.
  - Tek hatlı tünel ya da köprüden geçen trenler benzetmesi: iki yönlü hatların tek hatta indiği bölge dikkatle yönetilmelidir.
  - Konu "proses senkronizasyonu" diye geçse de aynı sorunlar thread'ler için de geçerlidir.
- Yarış durumu (race condition) (ekrandan, 00:55:00)
  - Üretici-tüketici probleminde ortak `counter` değişkenini üretici `counter++`, tüketici `counter--` ile değiştirir (ekrandan, 00:45:00).
  - `counter++` makine seviyesinde üç adımdır: `register1 = counter`, `register1 = register1 + 1`, `counter = register1`. `counter--` de benzer şekilde `register2` üzerinden üç adımdır.
  - Başlangıçta `counter = 5` iken adımlar iç içe geçerse sonuç 6 ya da 4 olabilir; doğru sonuç 5'tir. Sonucun komutların çalışma sırasına bağlı olmasına yarış durumu denir.
  - Compiler Explorer (godbolt.org) gösterimi: `num++` farklı derleyici ve mimarilerde (MIPS, ARM) birden fazla makine komutuna dönüşür; bazı x86 derlemelerinde bellek üzerinde tek bir komutla yapılır.
- Kritik bölge problemi (ekrandan, 01:00:00)
  - $n$ proses $\{P_0, P_1, \dots, P_{n-1}\}$ vardır. Her birinin paylaşılan değişkeni değiştirdiği, tablo güncellediği, dosyaya yazdığı bir kritik bölge (critical section) kodu vardır.
  - Bir proses kritik bölgesindeyken başka hiçbir proses kendi kritik bölgesinde olamaz. Kritik bölge problemi bunu sağlayan protokolü tasarlamaktır.
  - Yapı: giriş bölümü (entry section), kritik bölge, çıkış bölümü (exit section), kalan bölüm (remainder section); `do { ... } while (true);` döngüsü içinde.
  - `turn` değişkenli basit algoritma: `while (turn == j);` kritik bölge, `turn = j;` (ekrandan, 01:20:00).
- Bir çözümün sağlaması gereken üç şart
  - Karşılıklı dışlama (mutual exclusion): $P_i$ kritik bölgedeyse diğerleri kendi kritik bölgelerine giremez.
  - İlerleme (progress): kritik bölgede kimse yoksa ve girmek isteyenler varsa, seçim süresiz ertelenmeden yapılmalıdır.
  - Sınırlı bekleme (bounded waiting): bekleyen bir prosesin bekleyişi sonsuza kadar sürmemelidir.
- İşletim sisteminde kritik bölge (ekrandan, 01:30:00)
  - Kesintili (preemptive) kernel: kernel modda çalışan bir proses kesilebilir.
  - Kesintisiz (non-preemptive) kernel: proses kernel moddan çıkana, bloklanana ya da işlemciyi kendi bırakana kadar çalışır; kernel modda yarış durumundan büyük ölçüde arınmıştır.
- Yazılım çözümleri: Dekker ve Peterson
  - Dekker algoritmasının gelişimi: birinci deneme `turn`, ikinci deneme `flag[2]` (önce kontrol, sonra bayrak), üçüncü deneme (önce bayrak, sonra kontrol), dördüncü deneme (beklerken bayrağı indirip kaldırma), son hali `flag` ve `turn` birlikte (ekrandan, 01:35:00 ve 01:40:00).
  - Dekker iki proses için doğru çalışır, ama karmaşıktır ve ikiden fazla prosese kolay genişletilemez.
  - Peterson çözümü: `flag[i] = true; turn = j; while (flag[j] && turn == j);` kritik bölge, `flag[i] = false;` (ekrandan, 01:45:00). `load` ve `store` komutlarının atomik olduğu varsayılır. Üç şartı iki proses için sağlar.
- Donanım desteği (ekrandan, 01:50:00)
  - Çözümler kilit (lock) fikrine dayanır: kritik bölgeler kilitlerle korunur.
  - Tek işlemcide kesmeler kapatılabilir; ama bu çok işlemcili sistemlerde verimsizdir ve ölçeklenmez.
  - Modern makineler atomik (kesilemez) komutlar sunar: bellek sözcüğünü test edip değer atama (test-and-set) ya da iki bellek sözcüğünün içeriğini değiştirme (swap). x86'da bit test (`BTS`) ve `XCHG` gibi komutlar örnektir.
  - `test_and_set`: hedefin eski değerini döndürür ve hedefi `true` yapar. `lock` başta `false`; `while (test_and_set(&lock));` kritik bölge, `lock = false;` (ekrandan, 01:55:00).
  - `compare_and_swap(*value, expected, new_value)`: eski değeri döndürür; yalnız `*value == expected` ise `*value = new_value` atar. `lock` başta 0; `while (compare_and_swap(&lock, 0, 1) != 0);` kritik bölge, `lock = 0;` (ekrandan, 02:00:00 ve 02:05:00).
  - `test_and_set` ile $n$ proseste sınırlı beklemeyi de sağlayan, `waiting[]` dizisi ve `key` değişkeni kullanan bir çözüm vardır. <!-- BELİRSİZ: bu slaytın kodu karelerde görülmedi; yalnız sözlü özet var. -->
- Mutex kilitleri
  - Makine komutlarına üst seviye dillerden doğrudan erişmek zordur. Mutex kilitleri aynı mekanizmayı `acquire()` ve `release()` ile daha kolay bir API olarak sunar. `available` adlı bir boolean değişken kilidin boşta olup olmadığını gösterir.
  - Kilidi beklerken boş döngüde dönmeye döndürmeli kilit (spinlock) denir; proses bu sırada running durumundadır. Waiting durumuna geçip ready kuyruğuna dönmenin maliyetinden kaçınılır.
- Semaforlar (ekrandan, 02:10:00)
  - Adı demiryolu semaforundan gelir. Semafor $S$ bir tamsayıdır ve yalnız iki atomik işlemle erişilir: `wait()` (P, Hollandaca proberen) ve `signal()` (V, Hollandaca verhogen).
  - `wait(S)`: `while (S <= 0);` sonra `S--`. `signal(S)`: `S++`.
  - Sayan semafor (counting) her tamsayı değerini alır; ikili semafor (binary) yalnız 0 ve 1 alır ve mutex kilidiyle aynıdır (ekrandan, 02:15:00).
  - Sıralama örneği: `synch = 0`; P1: `S1; signal(synch);` P2: `wait(synch); S2;` Bu, S1'in her durumda S2'den önce çalışmasını sağlar.
  - Meşgul beklemesiz uygulama: semaforun bir değeri ve bir bekleyen proses listesi vardır. `wait` değeri azaltır, değer 0'ın altına düşerse prosesi listeye ekleyip `block()` eder; `signal` değeri artırır, değer hâlâ `<= 0` ise listeden bir prosesi alıp `wakeup(P)` yapar (ekrandan, 02:20:00).
  - Yanlış kullanım: iki semafor ters sırada beklenirse kilitlenme (deadlock), bir proses kuyrukta hiç sıra alamazsa süresiz bloklanma ya da açlık (starvation) oluşur.
- Monitörler ve koşul değişkenleri
  - Monitör üst seviye bir soyut veri tipidir: ortak veri, prosedürler ve başlangıç kodundan oluşur. Aynı anda yalnız bir prosedür ortak veri üzerinde çalışabilir. Java'daki `synchronized` buna örnektir.
  - Koşul değişkenleri (condition variables) kendi `wait` ve `signal` işlemlerine sahiptir. Monitörle birlikte kullanıldığında çok sayıda semafor yönetme yükü azalır.

## Hocanın Özellikle Vurguladığı Kısımlar

- `pthread_join` ile bekleme
  - Ana thread, oluşturduğu thread'lerin bitmesini mutlaka beklemelidir. Beklenmezse program bitmiş gibi görünür ama arkada çalışan thread'ler kaynak tüketmeye devam eder. Hoca bunu "çok önemli" diye vurguladı ve kapatıldıktan sonra arkada bellek tüketmeye devam eden bir tarayıcıyı örnek verdi.
- Senkronizasyonun önemi
  - Proses senkronizasyonu işletim sistemlerinin en hayati konularından biridir; hocaya göre zamanlamadan (scheduling) bile önemli olabilir.
- Kritik bölgedeki veri "paylaşılan" veridir
  - Bazı kaynaklarda "paylaşılamaz veri" diye yanlış çevrildiğini söyledi. Veri paylaşılmasaydı yarış durumu da olmazdı.
- Tek satırlık C kodu tek makine komutu değildir
  - `counter++` gibi bir satır çoğu mimaride üç makine komutudur ve araya başka bir prosesin komutları girebilir. Hoca bunu Compiler Explorer'da farklı derleyicilerle gösterdi.
- Kontrolün tek seferde yapılması gerekir
  - Yazılım çözümlerinde koşul kontrolü birden fazla makine komutuna dönüştüğü için iki proses aynı anda kontrolü geçip kritik bölgeye girebilir. Bu yüzden donanımın atomik komutlarına geçilmiştir.
- Şansa yer yoktur
  - "Beş prosesin aynı anda kritik bölgeye girme ihtimali düşüktür" diye düşünülemez; kod hem kernel'e hem normal programa yazılır ve doğruluk garanti edilmelidir.

## Kısa Tekrar Notları

- Many-to-one: az kernel thread'i, ama bir blok bütün sistemi bloklar. One-to-one: blok yok, ama çok kernel thread'i. Many-to-many: $M > N$, ekonomik, açlık riski. İki seviyeli: hibrit.
- Pthreads: `pthread_attr_init`, `pthread_create`, `pthread_join`, `pthread_exit`; thread fonksiyonu `void *f(void *)`.
- Java: `Runnable.run()` doldurulur, `start()` ile başlatılır, `join()` ile beklenir.
- Yarış durumu: `counter = 5` iken iç içe geçen `counter++` ve `counter--` sonucu 6 ya da 4 yapabilir; doğrusu 5.
- Kritik bölge yapısı: entry, critical, exit, remainder.
- Üç şart: karşılıklı dışlama, ilerleme, sınırlı bekleme.
- Peterson: `flag[i] = true; turn = j; while (flag[j] && turn == j);`, iki proses için.
- `test_and_set`: eski değeri döndür, hedefi `true` yap. `compare_and_swap`: eski değeri döndür, eşitse yeni değeri yaz.
- Spinlock: kilidi boş döngüde bekleme; proses running durumunda kalır.
- Semafor: `wait`/P azaltır, `signal`/V artırır; ikili semafor = mutex; `synch = 0` ile sıralama sağlanır.
- Ters sıradaki iki `wait` kilitlenmeye yol açabilir.
- Monitör: üst seviye soyut veri tipi; Java `synchronized`.

## Detaylı Açıklamalar

- Thread modelleri ve ödünleşme
  - Çoka bir modelde kernel tarafında tek thread vardır; kullanıcı thread'lerinden biri I/O gibi bir nedenle beklemeye geçince diğeri kernel thread'ini kullanabilir. Ama kernel thread'ini kullanan thread bloklayan bir çağrı yaparsa kernel thread'i bloklanır ve diğer kullanıcı thread'leri de ilerleyemez. Bire bir model bu sorunu her kullanıcı thread'ine ayrı kernel thread'i vererek çözer, ama kernel kaynaklarını çok tüketir. Çoka çok model ikisinin ortasıdır: $M$ kullanıcı thread'i daha az sayıda ($N$) kernel thread'ine eşlenir. Burada işletim sisteminin yaptığı eşleme planlaması bazı thread'lere çok az kernel thread'i ayırırsa açlık oluşur. İki seviyeli model, yüksek öncelikli görevleri bire bir bağlayıp gerisini çoka çok yöneterek bunu hafifletir. Bu eşlemeyi hafif prosesler (LWP) yapar; LWP'nin kendisi de bellek ve işlemci kullanan gerçek bir yapıdır.
- Pthreads toplama örneği (ekrandan, 00:20:00)
  - `runner` fonksiyonu parametreyi `atoi` ile `upper`'a çevirir, global `sum`'ı sıfırlar, `for (i = 1; i <= upper; i++) sum += i;` döngüsüyle toplar ve `pthread_exit(0)` ile biter. Ana thread `pthread_join` ile bekledikten sonra `sum`'ı yazdırır. Hoca, sonucun thread'in döndürdüğü değerden değil global değişkenden geldiğini belirtti. Daha iyi bir tasarımda değer `pthread_exit` ile döndürülüp `pthread_join`'in ikinci parametresiyle alınabilir.
- `fork()` ve thread'ler
  - Hoca, `fork()` öncesinde beş thread oluşturulursa bunların hangi proseste olacağını sordu. Bir öğrenci "ikisinde de" dedi, hoca da fork öncesi atanan bir değişken gibi thread'lerin de kopyalanacağını söyledi. Görev paylaşımı fork ve exec ile birleştirilecekse thread'lerin fork'tan önce mi sonra mı (çocuk kısmında mı) oluşturulacağına dikkat edilmelidir.
  - **Ders sonrası not:** Ders kitabında (Silberschatz) bazı UNIX sistemlerinde iki tür `fork()` olduğu anlatılır: biri bütün thread'leri, diğeri yalnız `fork()`'u çağıran thread'i kopyalar. POSIX `fork()` çocuk proseste yalnız çağıran thread'i oluşturur. Yani "her durumda bütün thread'ler kopyalanır" demek doğru değildir.
- Yarış durumu adım adım (ekrandan, 00:55:00)
  - Başlangıç `counter = 5`. S0: üretici `register1 = counter` (5). S1: üretici `register1 = register1 + 1` (6). S2: tüketici `register2 = counter` (5). S3: tüketici `register2 = register2 - 1` (4). S4: üretici `counter = register1` (6). S5: tüketici `counter = register2` (4). Bellekte önce 6, kısa süre sonra 4 görülür. Bir üretim ve bir tüketimden sonra beklenen değer 5'tir; sıralı çalıştırmada (5, 6, 5 ya da 5, 4, 5) gerçekten 5 çıkar. Bu adımlar python ile canlandırılarak kontrol edildi.
- `turn` algoritmasının sorunu
  - $P_i$ "sıra karşıdaysa beklerim" der; kritik bölgeden çıkınca sırayı $P_j$'ye verir. İkiden fazla proseste koşul `turn == j || turn == k || ...` diye uzar ve hoca bu kontrolün tek makine komutuyla yapılamadığını vurguladı.
  - **Ders sonrası not:** Hoca bu algoritmanın karşılıklı dışlamayı garanti etmediğini söyledi. Ders kitabına göre `turn` ile katı sırayla geçiş karşılıklı dışlamayı sağlar (`turn` aynı anda yalnız bir değerde olabilir); sağlamadığı şart ilerlemedir. Sıra kendisinde olan proses kritik bölgeye girmek istemezse, girmek isteyen öbür proses de giremez.
- Dekker'in denemeleri (ekrandan, 01:35:00 ve 01:40:00)
  - Birinci deneme `turn` ile katı sırayla geçiştir. İkinci denemede her proses önce karşı bayrağı kontrol eder, sonra kendi bayrağını kaldırır; iki proses kontrolü aynı anda geçerse ikisi de kritik bölgeye girer. Üçüncü denemede bayrak önce kaldırılır, sonra kontrol edilir; iki bayrak aynı anda `true` olursa ikisi de `while` döngüsünde sonsuza kadar bekler. Dördüncü denemede bekleyen proses bayrağını indirip bir süre sonra yeniden kaldırır, ama sorun sürer. Son hali `flag` ve `turn`'ü birlikte kullanır: `flag[0] = true; while (flag[1]) { if (turn == 1) { flag[0] = false; while (turn == 1); flag[0] = true; } }` kritik bölge `turn = 1; flag[0] = false;`. `main` içinde `flag[0] = flag[1] = false`, `turn = 1` ve `parbegin(P0, P1)` vardır.
- Peterson'ın üç şartı sağlaması
  - $P_i$ ancak `flag[j] == false` ya da `turn == i` ise kritik bölgeye girer; `turn` aynı anda iki değer alamadığı için karşılıklı dışlama sağlanır. Kritik bölgeye girmek istemeyen proses öbürünü engellemediği için ilerleme sağlanır. İki proseste sınırlı bekleme de sağlanır: çıkan proses bayrağını indirir ve sıra bekleyene geçer.
- `test_and_set` ile kilit (ekrandan, 01:55:00)
  - `lock = false` iken `test_and_set(&lock)` `false` döndürür, döngüye girilmez ve kritik bölgeye geçilir; bu sırada `lock` `true` olmuştur. Başka bir proses aynı döngüyü çalıştırırsa `true` döner ve bekler. Kritik bölgedeki proses çıkarken `lock = false` yapar ve bekleyenlerden biri girer. Bütün bu test ve atama tek, bölünemez bir makine komutuyla yapılır.
- `compare_and_swap` ile kilit (ekrandan, 02:00:00 ve 02:05:00)
  - `lock = 0` iken `compare_and_swap(&lock, 0, 1)` eski değeri (0) döndürür ve `lock`'ı 1 yapar; dönüş 0 olduğu için döngüden çıkılır, kritik bölgeye girilir. Başka bir proses aynı çağrıyı yaparsa 1 döner ve bekler. Çıkışta `lock = 0` yapılır.
  - **Ders sonrası not:** Hoca bir yerde komutun "1'i return ettiğini" söyledi. Slayttaki tanıma göre komut her zaman orijinal değeri (`temp`) döndürür; kilidi alan proses için bu 0'dır.
- Döndürmeli kilit (spinlock) neden tercih edilir
  - Proses kilidi beklerken işlemciden alınıp waiting durumuna geçirilirse, sonra ready kuyruğuna girip yeniden running olması gerekir; bu ciddi zaman kaybıdır. Hoca bunu sırada beklerken "git 15 dakika dolaş gel" denmesine benzetti: geri dönüldüğünde kilidi yine alamama ihtimali vardır. Spinlock'ta proses boş bir döngüde dönerek kilit serbest kalır kalmaz onu almaya çalışır.
- Semaforla sıralama ve kilitlenme
  - `synch = 0` iken P2 önce çalışırsa `wait(synch)`'te bekler; P1 `S1`'i çalıştırıp `signal(synch)` yapınca P2 devam eder ve `S2` çalışır. P1 önce çalışırsa `synch` 1 olur ve P2 beklemeden geçer. İki durumda da S1, S2'den önce çalışır.
  - Kilitlenme örneği: `S` ve `Q` başta 1 olsun. P0 `wait(S); wait(Q);`, P1 `wait(Q); wait(S);` sırasıyla çalışsın. P0 `S`'yi 0, ardından P1 `Q`'yu 0 yaparsa ikisi de ikinci `wait`'te sonsuza kadar bekler.
- Monitör ve koşul değişkenleri
  - Monitör, semafor ve mutex gibi alt seviye mekanizmaların hatalı kullanımından doğan sorunları azaltmak için üst seviye dillerde sunulur. Programcı ortak veriyi ve ona erişen prosedürleri bir arada tanımlar; erişim sırası bir kuyrukla yönetilir. Koşul değişkenleri, birden fazla bekleme koşulu gereken durumlarda her koşul için ayrı semafor tanımlamak yerine kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
