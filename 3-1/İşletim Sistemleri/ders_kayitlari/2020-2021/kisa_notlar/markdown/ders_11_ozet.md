# Ders 11 Çalışma Özeti: Klasik Senkronizasyon Problemleri, Monitörler ve Senkronizasyon Örnekleri

## Genel Konular

- Senkronizasyon mekanizmalarının sınanması
  - Önceki derste yazılım çözümlerinden donanım desteğine, oradan mutex lock ve semafor yapısına geçilmişti. Yeni önerilen bir senkronizasyon mekanizmasının mutual exclusion, bounded waiting ve gereksiz beklemenin önlenmesi gibi özellikleri sağlayıp sağlamadığı sınanmalıdır.
  - Slayttaki tanıma göre klasik problemler, yeni önerilen senkronizasyon şemalarını test etmek için kullanılır: Bounded-Buffer, Readers and Writers ve Dining-Philosophers (ekrandan, 00:10:00).
  - Bu problemler gerçek uygulamalarda da (uygulamaların ya da bir uygulamanın parçalarının ortak kaynakları kullanması) birebir karşılık bulur.
- Bounded-Buffer (sınırlı tampon) problemi
  - Tamponda n slot vardır; her slot bir öğe tutar (karakter, tam sayı, struct ya da nesne olabilir).
  - Üç semafor kullanılır: `mutex` 1 ile başlar (karşılıklı dışlama, binary semafor); `full` 0 ile, `empty` n ile başlar (sayaç semaforları, senkronizasyon için).
  - Üretici: `wait(empty)`, `wait(mutex)`, öğeyi tampona ekle, `signal(mutex)`, `signal(full)`.
  - Tüketici (ekrandan, 00:15:00):

    ```c
    do {
        wait(full);
        wait(mutex);
        ...
        /* remove an item from buffer to next_consumed */
        ...
        signal(mutex);
        signal(empty);
        ...
        /* consume the item in next consumed */
        ...
    } while (true);
    ```

  - Başta tampon boş olduğu için tüketici `wait(full)` üzerinde bekler; üretici bir öğe koyup `signal(full)` yapınca tüketici devam eder.
  - Herhangi bir anda `full + empty = n` olur.
  - Semaforlar birden çok proses tarafından kullanılabildiği için aynı kodu çalıştıran çok sayıda tüketici olabilir.
- Readers-Writers (okuyucular-yazarlar) problemi
  - Veritabanını modeller: `select` okuma, `insert`/`update`/`delete` yazma işlemidir.
  - Okuyucular yalnız okur, yazarlar hem okur hem yazar. Birden çok okuyucu aynı anda okuyabilir; paylaşılan veriye aynı anda yalnız bir yazar erişebilir (ekrandan, 00:20:00).
  - Paylaşılan veri: veri kümesi, 1 ile başlayan `rw_mutex` ve `mutex` semaforları, 0 ile başlayan `read_count` tam sayısı (ekrandan, 00:20:00).
  - Yazar yalnız `wait(rw_mutex)` ile girer, yazar, `signal(rw_mutex)` ile çıkar. <!-- BELİRSİZ: yazar kodunun slaytı karede yok; yapı altyazıdan kuruldu. -->
  - Okuyucu kodu (ekrandan, 00:25:00):

    ```c
    do {
        wait(mutex);
        read_count++;
        if (read_count == 1)
            wait(rw_mutex);
        signal(mutex);
        ...
        /* reading is performed */
        ...
        wait(mutex);
        read_count--;
        if (read_count == 0)
            signal(rw_mutex);
        signal(mutex);
    } while (true);
    ```

  - İlk okuyucu `rw_mutex`'i alarak yazarları durdurur; son okuyucu çıkınca `rw_mutex` bırakılır. `read_count` ayrıca `mutex` ile korunur.
  - Varyasyonlar: birincisinde aktif yazar yoksa hiçbir okuyucu bekletilmez (yazarlar aç kalabilir); ikincisinde gelen yazar ilk fırsatta öne alınır (okuyucular aç kalabilir).
  - Bazı işletim sistemi çekirdekleri, mutex lock gibi doğrudan reader-writer lock da sunar.
- Dining-Philosophers (yemek yiyen filozoflar) problemi
  - Yuvarlak masada 5 filozof, aralarında 5 çubuk (chopstick), ortada pirinç kâsesi vardır. Filozoflar düşünmek ve yemek arasında gidip gelir; yemek için iki çubuğu tek tek almaları gerekir, bitince ikisini bırakırlar (ekrandan, 00:30:00).
  - Paylaşılan veri: pirinç kâsesi (veri kümesi) ve 1 ile başlayan `chopstick[5]` semafor dizisi (ekrandan, 00:30:00).
  - Pirinç taneli olduğu için bir kaynağın n kopyası olmasını sembolize eder; her kopya için istek, kullanım, bırakma (request, use, release) yaşanır.
  - Filozof yaşamı (uyuma, yeme, düşünme) ready, running, waiting durumlarına benzetildi.
  - Basit algoritma (ekrandan, 00:35:00):

    ```c
    do {
        wait (chopstick[i] );
        wait (chopStick[ (i + 1) % 5] );
        //  eat
        signal (chopstick[i] );
        signal (chopstick[ (i + 1) % 5] );
        //  think
    } while (TRUE);
    ```

  - Sorun: herkes aynı anda bir yandaki çubuğu alırsa kimse ikinciyi alamaz; dört deadlock koşulu (mutual exclusion, hold and wait, no preemption, circular wait) birlikte oluşur.
  - Asimetrik çözüm: tek ve çift numaralı filozoflar çubukları farklı sırayla alır. Hoca, sabit sıranın dengesizlik doğurabileceğini ve sıranın turdan tura değiştirilmesi gerektiğini anlattı.
- Semaforların yanlış kullanımı
  - `signal(mutex)` ... `wait(mutex)` sırası kritik bölgeyi herkesin girebildiği bir alana çevirir.
  - `wait(mutex)` ... `wait(mutex)` ile giren proses çıkamaz, başkası da giremez.
  - `wait` ya da `signal`'ın unutulması race condition, deadlock ve starvation'a yol açar.
- Monitörler
  - Slayttaki tanım: proses senkronizasyonu için kullanımı kolay ve etkili bir mekanizma sağlayan üst seviye bir soyutlama; iç değişkenlerine yalnız içindeki prosedürler erişebilen bir soyut veri tipi; monitörde aynı anda yalnız bir proses aktif olabilir; bazı senkronizasyon şemalarını modelleyecek kadar güçlü değildir (ekrandan, 00:40:00).
  - Yapı: paylaşılan değişken bildirimleri, `procedure P1 ... Pn` ve başlangıç kodu (initialization code) (ekrandan, 00:40:00). Hoca bunu bir sınıfa, prosedürleri metotlara, başlangıç kodunu kurucuya (constructor) benzetti.
  - Monitörün girişinde bekleyen prosesler için bir kuyruk vardır.
  - Monitör bir dile bağlı değildir; kütüphane olarak yazılıp örneği (instance) proseslere verilir.
- Condition variable (koşul değişkeni)
  - `condition x, y;` üzerinde iki işlem vardır (ekrandan, 00:45:00):
    - `x.wait()`: çağıran proses `x.signal()` gelene kadar askıya alınır.
    - `x.signal()`: `x.wait()` çağırmış proseslerden birini (varsa) sürdürür; bekleyen yoksa değişkene etkisi yoktur.
  - P `x.signal()` çağırır, Q `x.wait()` içinde bekliyorsa ikisi aynı anda çalışamaz (ekrandan, 01:05:00):
    - Signal and wait: P, Q monitörden çıkana ya da başka bir koşulu bekleyene kadar bekler.
    - Signal and continue: Q, P monitörden çıkana ya da başka bir koşulu bekleyene kadar bekler.
    - Concurrent Pascal uzlaşması: `signal` yapan P monitörü hemen terk eder, Q sürdürülür. Mesa, C# ve Java'da da uygulanmıştır.
- Monitörle filozof çözümü
  - Durumlar `THINKING`, `HUNGRY`, `EATING`; her filozof için bir `self` koşul değişkeni; `pickup`, `putdown` ve komşuları denetleyen `test` işlemleri; başlangıçta herkes `THINKING`. <!-- BELİRSİZ: bu slaytların karesi yok; ayrıntılar altyazıdan. -->
  - Deadlock oluşmaz ama starvation olabilir: hep aynı sırayla sıra gelirse aynı iki filozof yer, diğer üçü bekler.
- Monitörün semaforla gerçeklenmesi (ekrandan, 01:10:00)
  - Değişkenler: `semaphore mutex;` (1), `semaphore next;` (0), `int next_count = 0;`.
  - Her `F` prosedürü `wait(mutex); ... body of F; ... if (next_count > 0) signal(next); else signal(mutex);` ile sarılır; böylece monitörde karşılıklı dışlama sağlanır.
- Koşullu bekleme ve kaynak ayırıcı monitör
  - Aynı koşulda bekleyenler hep FCFS sırasıyla uyandırılırsa starvation kolaylaşır. `x.wait(c)` biçiminde bir öncelik sayısı verilir; en küçük sayılı proses önce sürdürülür.
  - Kaynak ayırıcı (resource allocator) monitörde `acquire` içindeki bekleme `wait`'e, `release` `signal`'a karşılık gelir; öncelik, prosesin kaynağı kullanacağı en uzun süredir. Kaynağı en kısa kullanacak proses önce alır.
- İşletim sistemlerinde senkronizasyon örnekleri: Solaris, Windows, Linux, Pthreads (ekrandan, 01:15:00)
  - Solaris: adaptive mutex (spinlock olarak başlar; kilidi tutan thread çalışmıyorsa bekleyen thread uyur), condition variable, reader-writer lock (uzun kritik bölümler için), turnstile (kilit bekleyen threadlerin kuyruğu) ve priority inheritance.
  - Windows: tek işlemcide kesme maskeleme, çok işlemcide spinlock; spinlock tutan thread kesintiye uğratılmaz (preempt edilmez); timer gibi olay (event) nesneleri.
  - Linux (ekrandan, 01:20:00): 2.6 öncesinde kısa kritik bölümler için kesmeler kapatılır; 2.6 ve sonrası tamamen preemptive. Semaforlar, atomic integer'lar, spinlock'lar ve ikisinin reader-writer sürümleri vardır.
  - Pthreads: mutex lock ve condition variable; taşınabilir olmayan eklentiler olarak spinlock ve read-write lock. İşletim sisteminden bağımsız arayüzdür ama altta işletim sisteminin karşılıkları gerekir.
  - Transactional memory, OpenMP ve fonksiyonel dillerle ilgili slaytlar derste işlenmedi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Klasik problemler senkronizasyon mekanizmalarının test problemleridir.
  - Gerçek hayattaki karşılıkları ilk bakışta belli olmasa da incelenince birebir örtüşür.
- Semafor ilk değeri türünü gösterir.
  - 1 ile başlayan semafor karşılıklı dışlama içindir; 0 ya da n ile başlayanlar senkronizasyon içindir.
- Filozoflar problemi en genel ve en gelişmiş problemdir.
  - Pirincin taneli olması bir kaynağın n kopyasını, filozofların yaşamı proses durumlarını modeller.
- Semaforların kuralına uyulmazsa sorun kaçınılmazdır.
  - İşletim sistemleri deadlock için özel bir çözüm üretmez; sorumluluk programcıdadır. Bu yüzden monitör gibi üst seviye yapılar geliştirildi.
- Monitörde ne olursa olsun iki proses aynı anda aktif olmaz.
  - Signal and wait'te Q'ya, signal and continue'da P'ye öncelik verilir.
- Starvation'ı önlemek için uyandırma sırası rastgeleleştirilmeli ya da önceliklendirilmelidir.

## Kısa Tekrar Notları

- Bounded-buffer: `mutex = 1`, `full = 0`, `empty = n`; her an `full + empty = n`.
- Üretici `wait(empty)` ile, tüketici `wait(full)` ile başlar; tampon erişimi `mutex` ile korunur.
- Readers-writers: `rw_mutex = 1`, `mutex = 1`, `read_count = 0`; ilk okuyucu `rw_mutex`'i alır, son okuyucu bırakır.
- Birinci varyasyonda yazarlar, ikinci varyasyonda okuyucular aç kalabilir.
- Filozoflar: her filozof önce `chopstick[i]`, sonra `chopstick[(i+1)%5]` alırsa deadlock olur.
- 5 çubukla aynı anda en fazla 2 filozof yiyebilir.
- `signal`→`wait` sırası dışlamayı bozar; `wait`→`wait` sırası kilitlenmeye yol açar.
- Monitör: soyut veri tipi, aynı anda tek aktif proses, paylaşılan değişkenler + prosedürler + başlangıç kodu.
- `x.signal()` bekleyen yoksa etkisizdir (semafordaki `signal`'dan farkı).
- Signal and wait / signal and continue; Concurrent Pascal'da signal yapan monitörü hemen terk eder.
- Monitörle filozof çözümü deadlock'suzdur ama starvation olabilir.
- Monitör semaforla gerçeklenebilir: `mutex`, `next`, `next_count`.
- `x.wait(c)`: en küçük öncelik sayılı proses önce uyanır.
- Solaris adaptive mutex, Windows kesme maskeleme + spinlock, Linux 2.6 sonrası preemptive çekirdek, Pthreads mutex + condition variable.

## Detaylı Açıklamalar

- **Bounded-buffer akışı.** Başta `empty = n` olduğu için üretici ilk n öğeyi beklemeden koyabilir: `wait(empty)` değeri n-1'e indirir, `wait(mutex)` 1'i 0'a indirip kritik bölgeye girer, öğe tampona eklenir, `signal(mutex)` ile çıkılır, `signal(full)` ile `full` 0'dan 1'e çıkar. Tüketici başta `full = 0` olduğu için `wait(full)`'da bekleme kuyruğuna girer. Üretici `signal(full)` yapınca tüketici uyanır, `mutex` ile tampona girip öğeyi alır, `signal(empty)` ile üreticiye "bir yer boşaldı" haberi verir. Tampona hem üretici hem tüketici eriştiği için `mutex` hem karşılıklı dışlamayı hem de üzerine yazmayı önler. Dolu ve boş slot sayılarının toplamı her an n'dir.
- **Readers-writers ve tutarlılık.** Okuma veriyi değiştirmediği için okumalar paralel yürüyebilir; yazma sürerken gelen okuyucu bekler. Hocanın örneğinde beş okuyucu okurken araya bir yazar girerse birinci okuyucunun gördüğü veri ile ikinci ve üçüncünün gördüğü farklı olur; bu senaryoda bunu önlemek için son okuyucu çıkana kadar yazara izin verilmez. `read_count` bu yüzden tutulur ve `mutex` ile korunur. Bu varyasyonda okuyucular kesintisiz gelirse yazar hiç sıra bulamayabilir; yazarı öne alan varyasyonda ise ardışık yazarlar okuyucuları aç bırakabilir.
- **Filozoflar ve deadlock.** Herkes sağındaki çubuğu aynı anda alırsa solda çubuk kalmaz; herkes bir kaynak tutup ikincisini bekler, dört koşul birden oluşur ve deadlock meydana gelir. Herkesin solundakini alması da aynı sonuca götürür. Asimetrik çözümde tek ve çift numaralı filozoflar çubukları farklı sırayla alır. Hoca, numaraları 0-4 olan filozoflarda üç çift (0, 2, 4) ve iki tek (1, 3) numara bulunduğunu, sabit bir düzenin uzun vadede kaynağın eşit paylaşılmamasına ve gereksiz beklemeye yol açacağını, düzenin turdan tura tersine çevrilmesiyle iki tam turun sonunda herkese eşit pay düşeceğini anlattı.
- **Monitör ve condition variable.** Monitör, semaforun hataya açık kullanımını programcıdan gizleyen bir yapıdır. Başlangıç kodu örnek oluşturulurken çalışır; semafor ve değişken ilk değerleri (ör. `empty = n`, `full = 0`, `mutex = 1`) orada doğru verilir. Monitörün içindeki bekleme kuyrukları condition variable'larla korunur. Semafordaki `wait`/`signal` ile adlar aynıdır ama mantık farklıdır: semaforda değer sayılır, koşul değişkeninde ise bekleyen yokken yapılan `signal` hiçbir iz bırakmaz.
- **Önceliklendirme.** Koşul değişkeninde bekleyen P1, P2, P3, P4 hep geliş sırasıyla uyandırılırsa filozof örneğindeki starvation tekrar eder. `x.wait(c)` ile verilen öncelik sayısı bu sırayı değiştirir. Kaynak ayırıcı monitörde öncelik kullanım süresine bağlanır; hocanın benzetmesiyle "bir bakıp çıkacağım" diyen kişi önce girer.

- **Ders sonrası not:** Hoca son okuyucunun "read count mutex'ini" serbest bıraktığını söyledi; slayttaki kodda serbest bırakılan `rw_mutex`'tir (ekrandan, 00:25:00).
- **Ders sonrası not:** Hoca condition variable için "daha önce `x.signal` çalıştırılmadıysa `x.wait` bekler" dedi; slayttaki tanıma göre `x.wait()` her zaman bir sonraki `x.signal()`'a kadar askıya alır, önceden yapılmış ve bekleyeni olmayan `signal` etkisizdir (ekrandan, 00:45:00).
- **Ders sonrası not:** Hoca asimetrik çözümde "bir turda 3 filozof yiyebiliyor" dedi; 5 çubukla aynı anda en fazla 2 filozof yiyebilir (hoca da sonradan bunu söyledi). Ders kitabındaki asimetrik çözüm büyük olasılıkla şöyledir: tek numaralı filozof önce sol, sonra sağ çubuğu; çift numaralı önce sağ, sonra sol çubuğu alır.
- **Ders sonrası not:** Hoca monitörle filozof çözümünde "enumeration'a göre 5 state" dedi; durumlar üçtür (`THINKING`, `HUNGRY`, `EATING`), 5 olan filozof sayısıdır.
- **Ders sonrası not:** Linux slaytına göre tek işlemcili sistemde spinlock yerine çekirdek kesintisinin (kernel preemption) açılıp kapatılması kullanılır; hoca bunu kesmelerin açılıp kapatılması olarak anlattı (ekrandan, 01:20:00).
- **Ders sonrası not:** Hoca "C'de de monitörler var" dedi; C dilinde yerleşik monitör yoktur, büyük olasılıkla Pthreads mutex ve condition variable ile monitör benzeri yapı kurulması kastedildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
