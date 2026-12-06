# Ders 9 Genişletilmiş Notu: Readers-Writers, Dining Philosophers, Monitörler ve CPU Zamanlamaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Readers-Writers Problemi (Tekrar ve Devam)
- 2. Dining Philosophers Problemi
- 3. Semaforların Kullanım Sorunları
- 4. Monitörler ve Koşul Değişkenleri
- 5. Dining Philosophers için Monitör Çözümü
- 6. Monitörün Semaforla Gerçeklenmesi ve Sürdürme Sırası
- 7. İşletim Sistemlerinden Senkronizasyon Örnekleri
- 8. Bölüm 6: CPU Zamanlamaya Giriş
- 9. CPU Zamanlayıcı, Kesintili ve Kesintisiz Zamanlama
- 10. Dispatcher
- 11. Zamanlama Ölçütleri
- 12. First-Come, First-Served (FCFS)
- 13. Shortest-Job-First (SJF) ve Burst Tahmini
- 14. Shortest-Remaining-Time-First (SRTF)
- 15. Öncelikli Zamanlama, Açlık ve Aging

## 1. Readers-Writers Problemi (Tekrar ve Devam)

Ders, bir önceki haftada kalınan Readers-Writers (okuyucu-yazıcı) probleminden devam etti. Hoca önce problemi kısaca hatırlattı. Bir veri kümesi, örneğin bir veri tabanı ya da başka bir veri yapısı, farklı süreçlerin kullanımına sunulur. Bu süreçlerin bir kısmı veriye yazmak, bir kısmı okumak için erişir. İstekler aynı anda gelirse erişim sıraya sokulmalı ve veri tutarsız (inconsistent) hâle getirilmemelidir. Bunun aracı semaforlardır.

Problemin farklı sistemlerde karşınıza çıkabilecek çeşitli varyasyonları vardır. Okumaları önceliklendirmek isteyebilirsiniz: kaynak boştaysa okuyucular doğrudan çalışsın. Ya da yazma isteklerini önceliklendirmek isteyebilirsiniz: bir yazma isteği geldiğinde ortak alanın mutex'i kimse tarafından kullanılmıyorsa yazıcı hemen çalışsın.

### 1.1 Kitaptaki Çözüm

Kitaptaki çözümde iki semafor vardır:

- `rw_mutex`: ortak veriye (kritik bölgeye) erişim için. Okuyucu da yazıcı da veriye erişmek için bunu kullanır.
- `mutex`: okuyucuların ortak sayacı `read_count` üzerindeki işlemlerini sıraya koymak için.

Yazıcı tarafında ek bir şey yoktur (ekrandan, 00:05:00):

```c
do {
    wait(rw_mutex);
    ...
    /* writing is performed */
    ...
    signal(rw_mutex);
} while (true);
```

Yazıcı `wait` ile sırasını bekler, sıra gelince yazar, `signal` ile çıkar.

Okuyucu tarafı daha karmaşıktır, çünkü bu çözümde okuyucular önceliklidir. Hocanın anlattığı akış şöyledir:

- Okuyucu `read_count` üzerinde değişiklik yapacağı için önce `mutex`i alır.
- Ortak alana erişmek için `rw_mutex` gerekir.
- Bu engeli geçtikten sonra, başka okuyucular da `read_count` üzerinde işlem yapabilsin diye `mutex`i bırakır (`signal`).
- Okuma işini yapar.
- `read_count` yeniden değişeceği için onu tekrar `mutex` ile korur.
- Bütün kritik işler bitince, başkaları da kritik bölgeye girebilsin diye `rw_mutex`i bırakır.

> **Ek bilgi (derste anlatılmadı):** Kitabın okuyucu kodu büyük olasılıkla şöyledir: `wait(mutex); read_count++; if (read_count == 1) wait(rw_mutex); signal(mutex); /* okuma */ wait(mutex); read_count--; if (read_count == 0) signal(rw_mutex); signal(mutex);`. Yani `rw_mutex`i yalnız ilk giren okuyucu alır, son çıkan okuyucu bırakır. Bu yüzden içeride okuyucu varken yeni gelen okuyucular yazıcıyı beklemeden girebilir.

> **Hocanın vurgusu:** Bu okuyucu öncelikli çözüm mükemmel değildir. Deadlock ihtimali yoktur ama açlık (starvation) ihtimali hâlâ vardır.

Yazıcıları önceliklendiren biçimde kurduğunuzda da açlık sorunu yine vardır. Bu durumda bekleyenlerin bekleme süresine ya da bekleyen istek sayısına bağlı bir ilişki kurmanız ve çok uzun süre bekleyene bir noktadan sonra sıra vermeniz gerekir.

### 1.2 Varyasyonlar

Slayttaki özet (ekrandan, 00:15:00):

- Birinci varyasyon: yazıcı ortak nesneyi kullanma iznini almadıkça hiçbir okuyucu bekletilmez.
- İkinci varyasyon: yazıcı hazır olur olmaz yazmasını en kısa sürede yapar.
- İkisinde de açlık olabilir; bu da daha fazla varyasyona yol açar.
- Bazı sistemlerde problem, çekirdeğin sunduğu reader-writer kilitleriyle çözülür.

## 2. Dining Philosophers Problemi

Senkronizasyonla ilgili ikinci klasik problem Dining Philosophers'tır. Hoca, "yemekle de filozofla da ne alakamız var" diye düşünülebileceğini, bunun bir metafor olduğunu söyledi. Benzer bir sıkıntı gerçek bir sistemde yapacağınız bir işlemde de başınıza gelebilir.

### 2.1 Problemin Tanımı

Bir masa vardır. Ortada, ortak erişilen bir pilav kâsesi durur. Bu kâseden yemek isteyen filozoflar vardır. Neden sıradan insanlar değil de filozoflar? Çünkü ya düşünürler ya da acıkıp yemek yerler. Kitaptaki anlatım üç durum (state) üzerinden gider:

- Düşünme (thinking): filozof herhangi bir anda düşünüyor olabilir.
- Acıkma (hungry): karnı acıkınca bu duruma geçer ve yemeye, yani kritik bölgeye girmeye çalışır.
- Yeme (eating).

Masada beş tabak, beş sandalye ve beş çubuk (chopstick) vardır. Çubukla yemek için iki çubuk gerekir. Bu yüzden her filozofun hem solundaki hem sağındaki çubuğu alması gerekir. Bir filozof iki çubuğu aldığında, hem sağındaki hem solundaki komşunun yemek yeme şansını ortadan kaldırır. Ortak kaynaklar (çubuklar) ilkel (primitive) yollarla kullanılırsa senkronizasyon sorunu çıkar.

### 2.2 Basit Semafor Çözümü

İlk akla gelecek çözüm: önce soldaki çubuğu al, sonra sağdakini al, ye, sonra iki çubuğu sırayla bırak. Çubuklar 0-4 indisli beş elemanlı bir semafor dizisinde tutulursa kod şöyledir (ekrandan, 00:20:00):

```c
do {
    wait(chopstick[i]);
    wait(chopStick[(i + 1) % 5]);

        //  eat

    signal(chopstick[i]);
    signal(chopstick[(i + 1) % 5]);

        //  think

} while (TRUE);
```

Slaytta altında "Bu algoritmanın sorunu nedir?" sorusu vardır.

Çalışır mı? Çalışır. Her koşulda çalışır mı? Hayır. Bir filozof, çevresindekiler yalnız düşünürken acıkırsa bu yöntemle yemeğini yer. Ama bütün filozoflar aynı anda yemek isterse ve kesinti (preemption) de olduğunu düşünürseniz şu olur: herkes solundaki çubuğu alabilir. Bir adım sonra herkes sağındakini almak ister ve alamaz. Bu gidişle hiçbir zaman alamayacaktır, çünkü kilitlenme (deadlock) oluşmuştur:

- Süreçlerin kesilmesi (preemption) vardır ama kaynakların kesilmesi yoktur. Filozof aldığı kaynağı, ikincisini alamadığı için bırakmaz.
- Tut ve bekle (hold and wait) vardır: aldığını bırakmadan bekler.
- Döngüsel bekleme (circular wait) vardır: hepsi birbirini bekler.
- Kilitlenmenin dört koşulunun tamamı sağlanmıştır.

### 2.3 Olası Çareler

- **Dört kişi oturtmak:** Hoca bunu "başı ağrıyan adamın başını keselim, sorun çözülür" yaklaşımına benzetti. Belli açıdan sıkıntılıdır, tam etkin bir çözüm değildir.
- **İki çubuğu birlikte almak:** Önce sol, sonra sağ işlemini parça parça değil, atomik biçimde birlikte yapmak. Bunun için iki çubuğu alma işi ayrı bir kritik bölge içinde yapılmalıdır.
- **Asimetrik çözüm:** Hocanın anlattığı biçimde tek ve çift numaralı filozoflara sırayla izin verilir. Bu asimetri bir dengesizlik getirir: beş filozofta bir turda üç, bir turda iki kişi yarışır. İki kişinin yarıştığı grup hep daha önde, daha hızlı olur.

> **Ek bilgi (derste anlatılmadı):** Kitapta geçen asimetrik çözüm büyük olasılıkla farklıdır: tek numaralı filozof önce sol, sonra sağ çubuğu; çift numaralı filozof önce sağ, sonra sol çubuğu alır. Böylece döngüsel bekleme kırılır.

## 3. Semaforların Kullanım Sorunları

Semafor, donanım seviyesinde sağlanan senkronizasyon çözümlerinin (donanım komutlarının) daha üst seviyede, daha rahat kullanılabilir hâlidir; altta yine donanım komutlarıyla gerçeklenir. Hocanın daha önce de söylediği sorun şudur: mekanizmayı sağlamak işletim sisteminin sorumluluğundadır, ama doğru kullanılması işletim sisteminin sorumluluğunda değildir.

Normalde önce `wait`, sonra `signal` beklenir. Şu hatalar sorun çıkarır:

- Sırayı ters kullanmak (önce `signal`, sonra `wait`).
- Kritik bölgeye girerken de çıkarken de `wait` demek ya da ikisinde de `signal` demek. Bu açlığa ya da deadlock'a yol açabilir.
- İlkellerden birini hiç kullanmamak; bu da deadlock'a neden olabilir.

Bu yüzden uygulama geliştiricilere daha üst seviyede, soyut bir mekanizma sunulur: monitör.

## 4. Monitörler ve Koşul Değişkenleri

### 4.1 Monitör Yapısı

Monitör üst seviye dillerde ya da genel bir kütüphane olarak sunulur ve sınıfa (class) benzer bir yapısı vardır. Slayttaki maddeler (ekrandan, 00:25:00):

- Süreç senkronizasyonu için kullanışlı ve etkili bir mekanizma sağlayan üst seviye soyutlama.
- Soyut veri tipi (abstract data type): iç değişkenlere yalnız prosedür içindeki kod erişebilir.
- Monitör içinde aynı anda yalnız bir süreç etkin olabilir.
- Ama bazı senkronizasyon şemalarını modellemek için yeterince güçlü değildir.

```text
monitor monitor-name
{
  // shared variable declarations
  procedure P1 (…) { …. }

  procedure Pn (…) {……}

    Initialization code (…) { … }
  }
}
```

İçeride ortak değişkenler vardır ve dışarıdan erişilemezler. Bunlar üzerindeki işlemler yalnız monitörün prosedürleriyle yapılır. Ortak değişkenleri başlatmak için de sınıflardaki kurucuya (constructor) benzer bir başlatma kısmı vardır.

> **Hocanın vurgusu:** Senkronizasyon sağlamak için monitör içinde herhangi bir anda yalnız bir sürecin etkin olması gerekir. Bu önemli.

Monitörün genel şemasında başlatma kodu, prosedürler (operasyonlar) ve ortak veri vardır. Farklı süreçlerin bu ortak veriye erişimi monitörün girişinde bir kuyrukla sıraya sokulur.

### 4.2 Koşul Değişkenleri

Bütün senkronizasyon yapılarını monitörün kendisiyle çözmek her zaman mümkün değildir. Bu yüzden monitör içinde ek olarak koşul değişkenleri (condition variables) sağlanır. Koşul değişkeni üzerinden, semafordaki gibi `wait` ve `signal` işlemleri yapılır. Şemaya koşul değişkenleri eklenince, monitöre erişim yine sıralıdır ama her koşul değişkeni için ayrı bir bekleme sırası oluşur. Bu, bazı senkronizasyon problemlerinde avantaj sağlar.

- `x.wait()`: çağıran süreci askıya alır (suspend).
- `x.signal()`: aynı koşul değişkeninde `wait` yapmış bir başka sürecin devam etmesini sağlar.

Semafordan önemli bir farkı vardır: koşul değişkeninde bekleyen süreç yoksa `signal` işlemi hiç yapılmamış gibi olur, hiçbir etkisi kalmaz.

> **Ders sonrası not:** Hoca bu noktada sözlü olarak "semafor üzerinde bekleyen proses yoksa" dedi; anlatılan durum koşul değişkenine aittir. Semaforda `signal` sayacı artırır ve etkisi saklanır; koşul değişkeninde bekleyen yoksa `signal` kaybolur.

### 4.3 Signal Sonrası Kim Devam Eder?

P süreci `x.signal()` yaptı, Q süreci de `x` üzerinde bekliyor olsun. Monitörde herhangi bir anda yalnız bir süreç etkin olabileceği için ya P monitörden çıkmalı ya da Q etkin olacaksa P bir şekilde beklemelidir. İki yaklaşım vardır:

- **Signal and wait:** Sinyali veren süreç bekletilir, diğer süreç devam eder.
- **Signal and continue:** Sinyali veren süreç çalışmaya devam eder; monitörden çıktıktan sonra diğer süreç çalışmaya başlar.

İkisinin de gerçeklemeleri vardır ve kullanılır. Bu yüzden mekanizmayı sunan kütüphanenin hangisini, nasıl yaptığına bakmak gerekir.

## 5. Dining Philosophers için Monitör Çözümü

Önerilen çözümde iki ortak değişken vardır (ekrandan, 00:30:00):

```text
monitor DiningPhilosophers
{
   enum { THINKING; HUNGRY, EATING) state [5] ;
   condition self [5];

   void pickup (int i) {
          state[i] = HUNGRY;
          test(i);
          if (state[i] != EATING) self[i].wait;
   }

   void putdown (int i) {
          state[i] = THINKING;
                   // test left and right neighbors
           test((i + 4) % 5);
           test((i + 1) % 5);
   }
```

`state` dizisi her filozofun üç durumundan birini (THINKING, HUNGRY, EATING) tutar; `self` beş elemanlı bir koşul değişkeni dizisidir. Bu değişkenler üzerindeki bütün işlemler monitörün prosedürlerine bağlıdır.

- **`pickup(i)`:** Yemek yiyeceksiniz; aç olduğunuzu belirtirsiniz (`HUNGRY`). Sonra `test(i)` çağrılır. Durumunuz EATING'e dönmediyse beklersiniz.
- **`putdown(i)`:** THINKING durumuna geçersiniz. Elinizdekileri bırakır ve iki komşunuzu, yiyebilir hâle gelip gelmediklerini görmek için test edersiniz.
- **`test(i)`:** Önceki ve sonraki komşunun durumuna bakılır. İkisi de yemiyorsa ve siz açsanız durumunuzu EATING yaparsınız. Ardından kendinize `signal` verirsiniz (`self[i].signal()`). <!-- BELİRSİZ: test prosedürünün kodu karelerde yok; içerik hocanın sözlü anlatımından kuruldu. -->
- **Başlatma:** İlk başta herkes THINKING durumundadır.

Monitörü kullanırken bir filozof yemek için (kritik bölgeye girmek için) `pickup`, çıkarken `putdown` çağırır.

Bu hâliyle deadlock oluşmaz gibi görünür. Ama açlık ihtimali hâlâ vardır: sistemde sürekli yemek yiyen, sürekli istediğini alan süreçler varsa, aradaki diğer süreçler uzun süre bekleyebilir. Hoca, açlığı önleyen bir çözümü düşünmeyi öğrencilere bıraktı.

## 6. Monitörün Semaforla Gerçeklenmesi ve Sürdürme Sırası

Monitör aslında semafor kullanımını kolaylaştırmak için sunulan, genellikle kütüphane seviyesinde (ya da programlama dilinde) bulunan bir yapıdır. Alt katmanda gerçekleme için yine semaforlardan yararlanır. Slaytta monitörün semaforla nasıl gerçeklenebileceğine dair önerilmiş bir yöntem vardı; hoca ayrıntısına girmedi.

Bir noktaya dikkat çekti. P ve Q örneğinde koşul değişkeninde tek bir süreç bekliyordu. Ama `wait` işlemi yapmış birden fazla süreç olabilir. O zaman hangisinin sürdürüleceği (resume) de bir sorundur:

- FCFS gibi: istekler geliş sırasına göre kuyruğa konur ve sırayla gerçekleştirilir.
- Önceliğe göre: örneğin kaynağın kullanılma süresi öncelik olarak atanabilir.

Öncelik kullanılan bu ve benzeri durumlarda her zaman açlık tehlikesi vardır ve gözetilmelidir.

## 7. İşletim Sistemlerinden Senkronizasyon Örnekleri

Slaytta dört örnek listelendi (ekrandan, 00:35:00): Solaris, Windows, Linux, Pthreads. Pthreads uygulama (laboratuvar) saatlerinde işlendiği için ayrıntısına girilmedi; POSIX kullanımının da laboratuvarda görülmesi gerektiği söylendi.

### 7.1 Solaris: Adaptive Mutex

Hoca, semafor gerçeklemesinin farklı yollarını hatırlattı. Spinlock ile, yani döne döne kontrol ederek yapılabilir. Ya da süreç bloklanıp waiting durumuna gönderilir, `signal` sonrasında yeniden etkin hâle getirilir.

Solaris'teki adaptive mutex'te kilit doğrudan spinlock biçiminde başlar. P süreci semaforu kullanıyor, Q da üzerinde bekliyor olsun:

- Kilidi tutan iş parçacığı o anda başka bir CPU üzerinde çalışıyorsa, Q spinlock ile bekler. Böylece bağlam değişiminden kaçınılır.
- Kilidi tutan iş parçacığı o anda etkin olarak çalışmıyorsa, bekleyen iş parçacığı bloklanıp uyutulur (waiting durumuna gönderilir).

Solaris'te bunun dışında reader-writer kilitleri ve koşul değişkenleri de vardır.

### 7.2 Windows

Windows'ta çok işlemcili sistemlerde doğrudan spinlock kullanılır. <!-- BELİRSİZ: altyazıda "spin lock kullanılan ... hiçbir zaman ... izin verilmiyor" cümlesi bozuk; büyük olasılıkla spinlock tutan iş parçacığının kesilmesine (preempt) izin verilmediği söyleniyor. -->

### 7.3 Linux

- Çekirdek artık tam kesintilidir (fully preemptive).
- Semafor ve spinlock yapıları vardır.
- Reader-writer kilidinin her iki versiyonu (okuyucu öncelikli ve yazıcı öncelikli) vardır.
- Atomik tamsayılar (atomic integers): bir tamsayı üzerindeki değişiklik atomik olarak yapılır.
- Tek CPU'lu sistemde spinlock yerine çekirdek kesintisinin (kernel preemption) kapatılıp açılmasına dayalı bir mekanizma vardır.

## 8. Bölüm 6: CPU Zamanlamaya Giriş

Yeni bölümün konuları slaytta şöyleydi (ekrandan, 00:40:00): temel kavramlar, zamanlama ölçütleri, zamanlama algoritmaları, iş parçacığı zamanlaması, çok işlemcili zamanlama, gerçek zamanlı CPU zamanlaması, işletim sistemi örnekleri ve algoritma değerlendirme.

Daha önce kısa, uzun ve orta vadeli zamanlayıcılardan (short-term, long-term, medium-term scheduler) söz edilmişti. CPU zamanlama denince doğrudan kısa vadeli zamanlayıcı kastedilir. Bu zamanlayıcı bir adım sonra CPU'da çalışacak süreci hazır kuyruğundan (ready queue) seçer. Bölümde neye göre seçileceği (ölçütler) ve algoritmalar adım adım konuşulacaktır. Buraya kadar hep süreç zamanlamasından söz edildi; iş parçacıklarının da zamanlanması gerekir. Çok işlemcili yapıda nelere dikkat edileceği de konulardan biridir. Hoca gerçek zamanlı CPU zamanlamasının doğrudan ilgi alanları olmadığını, oradan hızlı geçileceğini söyledi.

### 8.1 CPU-G/Ç Burst Döngüsü

Süreç, CPU burst ve G/Ç (I/O) burst'lerinin art arda gelmesinden oluşur. Bir süreç çalışmaya başladığında önce bir CPU burst yapması kaçınılmazdır: bir şeyler hesaplar, komut çalıştırır. Ardından bir G/Ç başlatabilir, sonra yine hesaplar, sonra yine G/Ç yapar. Bunların uzunlukları değişkendir.

- CPU burst'leri daha uzunsa **CPU-bound** (işlem yoğun) süreç denir.
- G/Ç burst'leri daha fazlaysa **I/O-bound** (G/Ç yoğun) süreç denir.

Bu ayrım uzun vadeli zamanlayıcı konuşulurken de geçmişti: belleğe alınacak süreçlerin karakteristiği önemliydi. Çoklu programlamada (multiprogramming) amaç hep şudur: bir süreç CPU'da çalıştıktan sonra G/Ç başlattığında, o boşlukta başka bir süreç işlemciyi kullansın. Bu örtüşme (overlap) sağlandıkça CPU kullanımı en büyük olur.

Burst süresi histogramında yatay eksende burst süresi, dikey eksende sıklık vardır. Kısa burst'ler çok daha yaygındır; en çok rastlanan burst'ler yaklaşık 0-8 aralığındadır. Hızlı bir işlemcide eğrinin tepesi daralır, daha yavaş bir işlemcide sağa doğru kayar; genel karakter değişmez. Yani sistemde çok uzun işler çok sık olmaz, CPU burst'leri genelde kısadır. Bu bilgi, önerilen ya da mevcut sistemleri değerlendirirken kullanılan ölçütlerden biridir.

## 9. CPU Zamanlayıcı, Kesintili ve Kesintisiz Zamanlama

Slayttaki içerik (ekrandan, 00:45:00):

- Kısa vadeli zamanlayıcı hazır kuyruğundaki süreçlerden birini seçer ve CPU'yu ona verir. Kuyruk farklı biçimlerde sıralanabilir.
- Zamanlama kararı bir süreç şu durumlarda verilebilir:
  - 1. running durumundan waiting durumuna geçtiğinde,
  - 2. running durumundan ready durumuna geçtiğinde,
  - 3. waiting durumundan ready durumuna geçtiğinde,
  - 4. sonlandığında (terminates).
- Yalnız 1 ve 4'te karar veriliyorsa zamanlama kesintisizdir (nonpreemptive).
- Diğer bütün zamanlamalar kesintilidir (preemptive). Bu durumda ortak veriye erişim, çekirdek modundayken kesinti ve kritik işletim sistemi işleri sırasında gelen kesmeler göz önüne alınmalıdır.

Hoca durumları tersten anlattı. Dördüncü durumda süreç CPU'da çalışıp işini bitirmiş, sonlanmıştır; yeni bir süreç seçmek doğaldır. Birinci durumda çalışan süreç waiting durumuna geçer: örneğin bir sistem çağrısı yapmıştır, bloklayarak gerçeklenen bir semaforda beklemeye girmiştir ya da bir G/Ç başlatmıştır. Bu iki durumda süreç işlemciyi kendi isteğiyle bırakır; sürecin isteği dışında işlemci elinden alınmaz. Bu yüzden kesintisizdir.

İkinci ve üçüncü durumlarda çalışan bir süreç ready durumuna geçer ya da G/Ç'si biten bir süreç waiting'den ready'ye gelir. Hazır kuyruğuna yeni biri geldiğinde de karar veriyorsanız, yani dört durumun hepsinde karar veriyorsanız, kesintili bir yapıdan söz edilir. Kesintili denince daha önce konuşulan senkronizasyon konuları akla gelmelidir: ortak paylaşılan yapılara erişim kritik bir noktadır.

## 10. Dispatcher

Zamanlayıcı yalnız seçim yapan kısımdır. Hoca bunu ağlardaki routing ve forwarding ayrımına benzetti: routing, gelen paketin nereye gönderileceğine karar vermektir; paketi ilgili arayüzün tamponuna koymak ise forwarding'dir. Zamanlamada da seçimi zamanlayıcı yapar; şu işleri dispatcher yapar:

- bağlam değişimi (context switch),
- kullanıcı moduna geçiş,
- kullanıcı programının kaldığı yerden yeniden başlatılması.

Bu işlerin süresine **dispatch latency** denir. Bunu ne etkileyebilir? Bazı mimarilerde bağlam değişimi için ek yazmaç (register) setleri vardır. Böyle özel bir yapı yoksa dispatch latency hep standarttır; hep aynı iş yapılır.

## 11. Zamanlama Ölçütleri

Slayttaki ölçütler (ekrandan, 00:50:00):

- **CPU utilization (CPU kullanımı):** CPU'yu olabildiğince meşgul tutmak.
- **Throughput:** birim zamanda yürütmesini tamamlayan süreç sayısı.
- **Turnaround time:** bir sürecin yürütülmesi için geçen toplam süre.
- **Waiting time:** sürecin hazır kuyruğunda beklediği süre.
- **Response time:** isteğin gönderilmesinden ilk yanıtın (çıktının tamamı değil) üretilmesine kadar geçen süre (zaman paylaşımlı ortam için).

### 11.1 CPU Kullanımı ve Araba Benzetmesi

En temel ölçüt CPU kullanımıdır: bir kaynağınız var ve onun etkin kullanılmasını istiyorsunuz. Ama burada ince bir nokta vardır. 220 km/s yapan bir arabanız olsun. Aklı başında biri o arabayı sürekli 220 ile kullanmak istemez. Bunun temel nedeni şudur: 220 ile giderken acil bir durumda hızlanmanız gerekirse, kadran 220'de bittiği için hızlanamazsınız. Aynı şey CPU için de geçerlidir: bir yandan kullanımı büyütmeye çalışırız ama hiçbir CPU'nun sürekli %100 kullanılmasını istemeyiz. Sistemi tasarlarken daha düşük bir düzeye göre ayarlarız. İşletim sistemi ve donanım %100 kullanıma imkân vermeli, ama kurduğumuz yapı oraya çıkmayacağını öngörmelidir.

### 11.2 Turnaround, Waiting ve Response Time

Turnaround time, bir sürecin sisteme girişinden çıkışına (sonlanmasına) kadar geçen süredir ve içinde birden fazla süre barındırır. Bir süreç hiç kesilmeden çalışsaydı, CPU'da çalışmaya başladığı andan işi bitene kadar geçen süreye yürütme süresi (execution time) denebilirdi. Turnaround time hem yürütme süresini (üzerinde zamanlayıcının hiçbir etkisi yoktur) hem de hazır kuyruğunda bekletilme gibi süreleri içerir. Zamanlayıcının etkisini doğrudan ölçmek için **waiting time** ölçütü ortaya atılmıştır: sürecin hazır kuyruğunda beklediği toplam süre.

Özellikle kişisel bilgisayar gibi etkileşimli sistemlerde, yaptığımız eyleme hızlı tepki görmek isteriz: bir simgeye tıklayınca pencere hemen açılmalıdır. Bunu ölçen **response time**, sürecin sisteme girdiği andan ilk çıktıyı ürettiği ana kadarki süredir. Bunu ölçmek her zaman kolay değildir; derste konuşulacak örneklerdeki bilgilerle değerlendirmek de kolay değildir.

### 11.3 Optimizasyon Yönleri

- CPU kullanımı: büyütülür.
- Throughput (birim zamanda tamamlanan iş): büyütülür.
- Turnaround time (sistemde kalma süresi): küçültülür.
- Waiting time: küçültülür.
- Response time (ilk yanıt süresi): küçültülür.

## 12. First-Come, First-Served (FCFS)

İlk algoritma oldukça basittir: önce gelen süreç önce hizmete alınır. Tam bir öncelik yapısı denemez.

Örnek (ekrandan, 01:05:00):

| Süreç | Burst süresi |
|---|---|
| P1 | 24 |
| P2 | 3 |
| P3 | 3 |

Burst süresini bir süreci çalıştırmadan önce bilme şansınız yoktur, ancak tahmin edilebilir; bu ileride konuşulacaktır. Şimdilik bilindiği varsayılır.

**Sıra P1, P2, P3 ise.** Önce P1, sonra P2, sonra P3 çalışır.

```text
| P1                      | P2 | P3 |
0                         24   27   30
```

- P1 doğrudan çalıştığı için hiç beklemez: 0.
- P2, P1'in bitmesini bekler: 24.
- P3 hem P1'i hem P2'yi bekler: 27.
- Ortalama bekleme süresi: $(0 + 24 + 27)/3 = 51/3 = 17$.

Özellikle 3 birimlik iş yapacak süreçler açısından bu oldukça sıkıntılıdır.

**Sıra P2, P3, P1 ise.** P2 hemen çalışır ve 3'te biter. P3 3 birim daha çalışır. Sonra P1 çalışır.

```text
| P2 | P3 | P1                      |
0    3    6                         30
```

- Bekleme: P1 = 6, P2 = 0, P3 = 3.
- Ortalama: $(6 + 0 + 3)/3 = 3$.

Bu, öncekinden çok daha iyidir. Demek ki geliş sırasının ciddi bir etkisi vardır ve kısa işlerin uzun bir işin arkasında kalması ortalama bekleme süresini otomatik olarak artırır.

### 12.1 Konvoy Etkisi

Uzun bir iş varsa, o bitene kadar herkes bekler ve o işin süresi herkesin bekleme süresini artırır. Buna konvoy etkisi (convoy effect) denir. Daha kötüsü, bu yalnız bekleme süresini artırmaz, CPU kullanımını da düşürür. Burst'ü 24 olan P1 büyük olasılıkla CPU-bound bir süreçtir; burst'leri 3 olan P2 ve P3 ise belki I/O-bound süreçlerdir. Onlar önce çalışıp G/Ç isteklerini başlatabilseydi, P1 CPU'da çalışırken G/Ç'lerinin bitmesini bekleyebilirlerdi; bu çok daha etkin olurdu. Ama önce P1 çalışırsa, o sürede G/Ç başlatma kısmına bile geçemezler. Sonuç olarak FCFS'nin başarımı doğrudan sistemdeki süreçlerin karakteristiğine bağlıdır.

## 13. Shortest-Job-First (SJF) ve Burst Tahmini

Madem kısa işleri önce çalıştırmak daha etkin, Shortest-Job-First (en kısa iş önce) algoritması ortaya atılmıştır. Slayttaki maddeler (ekrandan, 01:10:00):

- Her sürece bir sonraki CPU burst'ünün uzunluğu ilişkilendirilir; en kısa süreye sahip süreç seçilir.
- SJF optimaldir: verilen bir süreç kümesi için en küçük ortalama bekleme süresini verir.
- Zorluk, bir sonraki CPU isteğinin uzunluğunu bilmektir.
- Kullanıcıya sorulabilir.

Hoca, kullanıcıya sormanın güvenilir olmayacağını, kullanıcıların bu bilgiyi kötüye kullanabileceğini esprili bir dille anlattı. Bu yüzden burst bilgisine ulaşmak için tahmin kullanılır.

### 13.1 SJF Örneği

<!-- BELİRSİZ: bu örneğin slaytı karelerde yok; değerler altyazıdan alındı ve hesapla tutarlı. -->

| Süreç | Burst süresi |
|---|---|
| P1 | 6 |
| P2 | 8 |
| P3 | 7 |
| P4 | 3 |

En kısası P4'tür, ilk o çalışır. Sonra 6 birimlik P1, sonra P3, sonra P2.

```text
| P4 | P1     | P3      | P2       |
0    3        9         16         24
```

- P1 yalnız P4'ü bekler: 3.
- P2: 16.
- P3: 9.
- P4: 0.
- Ortalama: $(3 + 16 + 9 + 0)/4 = 28/4 = 7$.

### 13.2 Üstel Ortalama ile Bir Sonraki Burst'ü Tahmin Etme

Bir sonraki adımdaki CPU burst'ü, bu adımda gerçekleşen burst ile bu adım için yapılmış tahminden hesaplanabilir. İkisini ağırlıklandırmak için $0 \le \alpha \le 1$ olan bir $\alpha$ kullanılır:

$$\tau_{n+1} = \alpha\, t_n + (1 - \alpha)\, \tau_n$$

Burada $t_n$, $n$. burst'ün gerçek uzunluğu; $\tau_n$ o burst için yapılmış tahmin; $\tau_{n+1}$ bir sonraki burst'ün tahminidir.

- $\alpha = 1$ ise eski tahminler hiç hesaba katılmaz; bir sonraki burst'ün son gerçekleşen burst ile aynı olacağı varsayılır.
- $\alpha = 0$ ise gerçekleşen burst hiç hesaba katılmaz; yalnız tahmin üzerinden gidilir.
- Genellikle $\alpha = 1/2$ alınır: yarısı oradan, yarısı buradan.

Hocanın grafik üzerinden anlattığı örnek ($\alpha = 1/2$, başlangıç tahmini $\tau_0 = 10$):

| $n$ | Gerçek burst $t_n$ | Tahmin $\tau_n$ |
|---|---|---|
| 0 | 6 | 10 |
| 1 | 4 | 8 |
| 2 | 6 | 6 |
| 3 | 4 | 6 |
| 4 | 13 | 5 |
| 5 | 13 | 9 |
| 6 | 13 | 11 |
| 7 | | 12 |

Bir tahminle başlamak zorundasınız: 10. Gerçekleşen 6 olmuş, yani fazla tahmin etmişsiniz; ikisinin yarısı $(6+10)/2 = 8$. 8 tahmin ettiniz, 4 oldu; bir sonraki tahmin 6. Şans eseri 6 oldu; bir sonraki tahmin yine 6. Sonra 4 görünce 5 olur. 13 olduğunda 9'a, bir daha 13 görünce 11'e yükselir. Grafikte mavi çizgi tahminleri, siyah çizgi gerçekleşenleri gösterir; tahmin her seferinde gerçeğe ya yukarıdan aşağı ya aşağıdan yukarı yaklaşır.

> **Ek bilgi (derste anlatılmadı):** Formül açıldığında $\tau_{n+1} = \alpha t_n + (1-\alpha)\alpha t_{n-1} + \dots + (1-\alpha)^{n+1}\tau_0$ olur. $1-\alpha < 1$ olduğu için eski burst'lerin ağırlığı üstel olarak azalır; adı buradan gelir.

## 14. Shortest-Remaining-Time-First (SRTF)

SJF kesintisiz bir yapıdır: süreci çalıştırırsınız, işi biter, sonra başkasını seçersiniz. Kesintili hâle getirilirse adı **shortest-remaining-time-first** olur. Bir süreç çalışırken hazır kuyruğuna yeni bir süreç gelir ve kalan çalışma süresine (kalan burst süresine) göre zamanlama kararı verilir.

Örnek (ekrandan, 01:15:00):

| Süreç | Geliş zamanı | Burst süresi |
|---|---|---|
| P1 | 0 | 8 |
| P2 | 1 | 4 |
| P3 | 2 | 9 |
| P4 | 3 | 5 |

Adım adım:

- $t = 0$: Sistemde yalnız P1 vardır, çalışmaya başlar.
- $t = 1$: P2 gelir (burst 4). P1 bir birim çalıştığı için kalanı 7'dir. En kısa kalan süre P2'nindir; P2 çalışmaya başlar.
- $t = 2$: P3 gelir (burst 9). P2'nin kalanı 3 olduğu için P2 devam eder.
- $t = 3$: P4 gelir (burst 5). P2'nin kalanı 2'dir, en kısası hâlâ P2'dir; devam eder.
- $t = 5$: P2 biter. Kalanlar P1 = 7, P3 = 9, P4 = 5; P4 çalışır.
- $t = 10$: P4 biter; P1 çalışır, 17'de biter. Sonra P3 çalışır, 26'da biter.

```text
| P1 | P2   | P4     | P1       | P3         |
0    1      5        10         17           26
```

Geliş zamanları 0, 1, 2, 3 diye arka arkaya geldiği için, belli bir zamandan sonra algoritma SJF gibi davranır.

Bekleme süreleri:

- P1: $t = 0$'da gelip hemen çalıştı, orada beklemedi. Ama 1'de kenara çekildi ve 10'a kadar bekledi: $10 - 1 = 9$.
- P2: 1'de geldi ve hemen çalıştı: $1 - 1 = 0$.
- P3: 2'de geldi, 17'de çalıştı: $17 - 2 = 15$.
- P4: 3'te geldi, 5'te çalıştı: $5 - 3 = 2$.
- Ortalama: $(9 + 0 + 15 + 2)/4 = 26/4 = 6{,}5$ ms.

## 15. Öncelikli Zamanlama, Açlık ve Aging

Slayttaki maddeler (ekrandan, 01:20:00):

- Her sürece bir öncelik numarası (tamsayı) atanır.
- CPU en yüksek öncelikli sürece verilir (en küçük tamsayı en yüksek öncelik). Kesintili ya da kesintisiz olabilir.
- SJF, önceliğin tahmini bir sonraki CPU burst süresinin tersi olduğu bir öncelikli zamanlamadır.
- Sorun: açlık (starvation), düşük öncelikli süreçler hiç çalışmayabilir.
- Çözüm: aging, zaman ilerledikçe sürecin önceliğini artırmak.

SJF de SRTF de aslında öncelikli zamanlama algoritmalarıdır. Öncelikli bir algoritma kesintili ya da kesintisiz yapılabilir; bu ikisinin arasında doğrudan bir bağlantı yoktur. Önceliği burst süresine göre verip kesintili yaparsanız SRTF, kesintisiz yaparsanız SJF olur. Öncelik başka şeylere de bağlı olabilir; örneğin süreci sistemde hangi kullanıcının çalıştırdığı bir öncelik belirleyicisi olabilir. Öncelik dinamik de belirlenebilir: SRTF'de süreç CPU'da çalıştıkça kalan süresi azalır, azaldıkça önceliği artar.

### 15.1 Açlık

Öncelik olan her yerde peşimizden gelen sorun açlıktır: düşük öncelikli süreç işlemci kaynağını hiç kullanamayabilir. Hoca, MIT'de yaşandığı anlatılan (belki bir şehir efsanesi) bir olayı aktardı: 1973'te kullanılan bir IBM sistemi kapatılırken sistemde hiç çalıştırılmamış bir süreç fark ediliyor. Hocanın ifadesiyle bu, açlığın güzel bir tanımıdır; üstelik sistem en az 6 yıl boyunca hiç kapanmamıştır.

### 15.2 Aging

Açlığı engellemek için en temel mekanizma aging'dir: aradan belli bir süre geçtiği hâlde kaynağa erişemeyen sürecin önceliğini yükseltmek. Süreç öncelikleri genelde bir tamsayıyla ifade edilir. Kitapta düşük değer yüksek öncelik anlamına gelir, ama böyle olmak zorunda değildir, tersi de olabilir.

Örneğin öncelik değerleri 1'den 127'ye kadar olsun: 1 en yüksek, 127 en düşük öncelik. 127 öncelikli bir süreç bir süre CPU kullanamıyorsa önceliği 126'ya, sonra 125'e yükseltilir. Sürenin seçimi kritiktir ve sistemin çalışma mantığına bağlıdır. Kabaca 15 dakikada bir artırılırsa saatte 4, günde 96 adım eder; süreç yaklaşık 32 saatte en yüksek önceliğe gelir ve artık çalışmaması için hiçbir neden kalmaz.

> **Ders sonrası not:** 127'den 1'e 126 adım vardır; 15 dakikada bir adımla $126 \times 15 / 60 = 31{,}5$ saat eder. Hocanın "32 saat civarı" demesiyle uyumludur.

### 15.3 Öncelikli Zamanlama Örneği

<!-- BELİRSİZ: bu örneğin slaytı karelerde yok. Burst süreleri altyazıdan alındı; öncelik değerleri altyazıda okunmuyor. Aşağıdaki öncelikler, hocanın söylediği çalışma sırası ve bekleme süreleriyle tutarlı olan kitap değerleridir (büyük olasılıkla slayttaki değerler). -->

| Süreç | Burst süresi | Öncelik |
|---|---|---|
| P1 | 10 | 3 |
| P2 | 1 | 1 |
| P3 | 2 | 4 |
| P4 | 1 | 5 |
| P5 | 5 | 2 |

Öncelik ile burst süresi arasında bir ilişki yoktur. Hepsi $t = 0$'da sistemdedir. En yüksek öncelikli P2 çalışır; bitince sıradaki en yüksek öncelikli P5, sonra P1, sonra P3, en son P4 çalışır.

```text
| P2 | P5     | P1           | P3  | P4 |
0    1        6              16    18   19
```

- P1: 6.
- P2: 0.
- P3: 16.
- P4: 18.
- P5: 1.
- Toplam $6 + 0 + 16 + 18 + 1 = 41$; ortalama $41/5 = 8{,}2$.

Ders bu örnekte bitti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Filozof $i$ için şu algoritma veriliyor: `wait(chopstick[i]); wait(chopstick[(i+1)%5]);` ye; `signal(chopstick[i]); signal(chopstick[(i+1)%5]);` düşün. Bu algoritmanın sorunu nedir?

> **Çözüm (derste verildi):** Bütün filozoflar aynı anda acıkıp solundaki çubuğu alırsa, hiçbiri sağındaki çubuğu alamaz ve kilitlenme oluşur. Kaynak kesilemez, tut ve bekle ile döngüsel bekleme vardır; kilitlenmenin dört koşulu sağlanır.

**Soru 2** (ekrandan, 01:05:00): P1 = 24, P2 = 3, P3 = 3 burst süreli süreçler P1, P2, P3 sırasıyla geliyor. FCFS için Gantt şemasını çizin ve ortalama bekleme süresini bulun. Sıra P2, P3, P1 olsaydı ne olurdu?

> **Çözüm (derste verildi):** P1 [0-24], P2 [24-27], P3 [27-30]; bekleme 0, 24, 27; ortalama 17. P2, P3, P1 sırasında bekleme P1 = 6, P2 = 0, P3 = 3; ortalama 3.

**Soru 3** (derste sözlü, 01:10:30): Burst süreleri P1 = 6, P2 = 8, P3 = 7, P4 = 3 olan süreçler için SJF ortalama bekleme süresi nedir?

> **Çözüm (derste verildi):** Sıra P4, P1, P3, P2; bekleme 3, 16, 9, 0; ortalama 7.

**Soru 4** (derste sözlü, 01:12:47): $\alpha = 1/2$, $\tau_0 = 10$ ve gerçek burst'ler 6, 4, 6, 4, 13, 13, 13 iken üstel ortalama tahminleri nedir?

> **Çözüm (derste verildi):** 10, 8, 6, 6, 5, 9, 11, 12.

**Soru 5** (ekrandan, 01:15:00): Geliş/burst değerleri P1 = 0/8, P2 = 1/4, P3 = 2/9, P4 = 3/5 olan süreçler için kesintili SJF (SRTF) Gantt şemasını çizin ve ortalama bekleme süresini bulun.

> **Çözüm (derste verildi):** P1 [0-1], P2 [1-5], P4 [5-10], P1 [10-17], P3 [17-26]; ortalama $[(10-1)+(1-1)+(17-2)+(5-3)]/4 = 26/4 = 6{,}5$ ms.

**Soru 6** (derste sözlü, 01:21:02): Burst/öncelik değerleri P1 = 10/3, P2 = 1/1, P3 = 2/4, P4 = 1/5, P5 = 5/2 olan süreçler için kesintisiz öncelikli zamanlamada ortalama bekleme süresi nedir? <!-- BELİRSİZ: öncelik değerleri karelerden doğrulanamadı. -->

> **Çözüm (derste verildi):** Sıra P2, P5, P1, P3, P4; bekleme 6, 0, 16, 18, 1; ortalama 8,2.

**Soru 7** (derste sözlü, 00:32:30): Monitörlü Dining Philosophers çözümünde açlık oluşabilir. Açlığı önleyecek bir çözüm düşünün.

> **Çözüm (derste verilmedi):** Bir yol, `test(i)` içinde yalnız komşuların yemediğine değil, komşulardan biri filozof $i$'den daha uzun süredir açsa ona öncelik verilip verilmediğine de bakmaktır. Bunun için her filozofun acıktığı an (ya da artan bir bilet numarası) tutulur. Komşu daha önce acıkmış ve hâlâ HUNGRY ise filozof $i$ yemeye başlamaz; böylece bir filozofun iki komşusu sırayla yiyerek onu sonsuza kadar bekletemez. Başka bir yol, aging mantığıyla bekleme süresi belli bir eşiği geçen filozofun komşularının yeniden yemeye başlamasını engellemektir.

## Dersin Toparlaması

Ders, senkronizasyon bölümünün son konularıyla başladı. Readers-Writers probleminin okuyucu öncelikli çözümünde deadlock olmadığı ama açlığın sürdüğü görüldü. Dining Philosophers probleminin basit semafor çözümünün kilitlenmeye girdiği, kilitlenmenin dört koşulu üzerinden gösterildi. Semaforların yanlış kullanım riskine karşı monitör ve koşul değişkenleri tanıtıldı; signal and wait ile signal and continue farkı ve filozoflar için monitör çözümü işlendi. Solaris'in adaptive mutex'i ile Windows ve Linux'taki senkronizasyon araçlarına kısaca değinildi.

İkinci yarıda Bölüm 6'ya geçildi. CPU-G/Ç burst döngüsü, zamanlama kararının verildiği dört an, kesintili ve kesintisiz zamanlama, dispatcher ve zamanlama ölçütleri anlatıldı. FCFS'de geliş sırasının ve konvoy etkisinin önemi, SJF'nin optimal olduğu ama burst süresinin üstel ortalama ile tahmin edilmesi gerektiği, SRTF ve öncelikli zamanlama sayısal örneklerle çözüldü. Öncelikli her yaklaşımda açlık tehlikesi olduğu ve çözümün aging olduğu vurgulandı. Ders öncelikli zamanlama örneğinde bitti; bölümün kalan algoritmalarıyla devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
