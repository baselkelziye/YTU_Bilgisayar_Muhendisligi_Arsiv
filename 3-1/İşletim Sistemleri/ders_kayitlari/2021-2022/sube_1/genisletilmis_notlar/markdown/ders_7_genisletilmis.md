# Ders 7 Genişletilmiş Notu: Okuyucu-Yazıcı, Yemek Yiyen Filozoflar, Monitörler ve CPU Zamanlamaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Okuyucu-yazıcı problemi (tekrar)
- 2. Yemek yiyen filozoflar problemi
- 3. Semaforların yanlış kullanımı ve monitörler
- 4. İşletim sistemlerinde senkronizasyon örnekleri
- 5. CPU zamanlamaya giriş
- 6. Zamanlama kriterleri
- 7. Zamanlama algoritmaları: FCFS, SJF, SRTF, öncelikli zamanlama
- Örnek Sorular

## 1. Okuyucu-yazıcı problemi (tekrar)

Ders, bir önceki derste kalınan yerden, okuyucu-yazıcı (readers-writers) probleminin kısa bir tekrarıyla başladı (slayt 5.35-5.36). Bu, pratikte çok sık karşılaşılan bir senkronizasyon problemidir. Hoca bir veritabanı tablosunu örnek verdi: tabloya bazı işlemler (transaction) okuma, bazıları yazma yönündedir ve hepsinin verinin tutarlılığını bozmadan gerçekleşmesi gerekir.

Slayttaki tanım şöyledir (ekrandan, 00:10:00):

- Bir veri kümesi birden çok eşzamanlı süreç arasında paylaşılır.
- Okuyucular (readers) veriyi yalnız okur, güncelleme yapmaz.
- Yazıcılar (writers) hem okuyabilir hem yazabilir.
- Problem: aynı anda birden çok okuyucunun okumasına izin vermek, ama paylaşılan veriye aynı anda yalnız tek bir yazıcının erişmesini sağlamak.
- Okuyucu ve yazıcıların nasıl ele alınacağına dair birçok varyasyon vardır ve hepsi bir tür öncelik içerir.

Hoca "yazıcı" kavramının yalnız yazmak anlamına gelmediğini, yazıcının da okuma yapabileceğini vurguladı. Problem iki ana biçimde tanımlanır. Okuyuculara öncelik verilirse: kaynak başka bir yazıcı tarafından kilitlenmemişse okuyucu beklemeden doğrudan işini yapmalıdır. Yazıcılara öncelik verilirse: sistemde bekleyen bir yazıcı varsa ve kaynak boştaysa onu doğrudan kullanmalıdır.

### 1.1 Kitaptaki okuyucu öncelikli çözüm

Paylaşılan veriler (ekrandan, 00:10:00):

- Veri kümesinin kendisi,
- `rw_mutex` semaforu, 1 ile ilklendirilir,
- `mutex` semaforu, 1 ile ilklendirilir,
- `read_count` tamsayısı, 0 ile ilklendirilir.

`rw_mutex` hem okuyucuların hem yazıcıların kritik bölgeye, yani paylaşılan veri üzerinde okuma ya da yazma yapmaya girmek için kullandığı semafordur. `mutex` ise problemin doğrudan parçası değildir; çözümde kullanılan `read_count` değişkenine erişimi senkronize etmek içindir.

Yazıcı tarafı basittir (ekrandan, 00:05:00):

```c
do {
    wait(rw_mutex);
    ...
    /* writing is performed */
    ...
    signal(rw_mutex);
} while (true);
```

Okuyucu tarafı daha karışıktır. Hocanın anlatımına göre okuyucu önce `mutex` ile `read_count`'a erişip onu artırır; okumaya hak kazanması için `rw_mutex` üzerinden beklemesi gerekir (ilk okuyucu bunu alır). Bu hakkı kazandığı andan itibaren diğer okuyucuların da `read_count`'a erişebilmesi için `mutex`'i `signal` ile bırakır. Okuma bittikten sonra `read_count`'u azaltmak için yine `mutex` üzerinden bekler; son okuyucu çıkarken `rw_mutex` bırakılır ve `mutex` serbest bırakılarak çıkılır.

<!-- BELİRSİZ: Okuyucu sürecinin kod slaytı (5.37) karelerde yok; akış altyazıdaki anlatımdan kurulmuştur. -->

Hoca bu problemin pek çok sistemde farklı biçimlerde karşımıza çıktığını, bu yüzden günümüz işletim sistemlerinin doğrudan okuyucu-yazıcı kilidi (reader-writer lock) mekanizması sağladığını, Pthreads kütüphanesinde de bunun bulunduğunu söyledi.

### 1.2 Çözümün sorunu: açlık

Bu çözüm güzel olmakla birlikte bir öncelik sistemi kurduğu için bir sorun taşır: okuyuculara ya da yazıcılara öncelik verildiğinde öteki taraf açlığa (starvation) kurban gidebilir.

> **Hocanın vurgusu:** Bir öncelik mekanizması kuruyorsanız, açlığı engelleyecek bir mekanizma, bir kontrol de yerleştirmeniz şarttır.

## 2. Yemek yiyen filozoflar problemi

### 2.1 Problemin tanımı

Hoca, problemin ne filozoflukla ne de yemekle ilgili olduğunu, önemli olanın şu yapı olduğunu belirtti: ortak bir alan vardır ve ona erişmek için birden fazla kaynağa birlikte ihtiyaç duyulur; bu kaynaklar da paylaşımlıdır. Bu senaryo bilgisayar sistemlerinde, örneğin dosya sistemine erişimde, sıkça görülür.

Slayttaki tanım (ekrandan, 00:15:00):

- Yuvarlak bir masada beş sandalye, her sandalyede bir filozof; filozofların arasında toplam beş çubuk (chopstick), ortada bir pirinç kâsesi vardır.
- Filozoflar hayatlarını düşünmek ve yemek yemek arasında geçirir.
- Komşularıyla etkileşmezler; ara sıra kâseden yemek için iki çubuğu (birer birer) almaya çalışırlar.
- Yemek için ikisine de ihtiyaç duyarlar, bitince ikisini de bırakırlar.
- Beş filozof için paylaşılan veri: pirinç kâsesi (veri kümesi) ve 1 ile ilklendirilmiş `chopstick[5]` semafor dizisi.

Hoca filozofun üç durumu olduğunu söyledi: düşünme, acıkma ve yemek yeme. Tek çubukla yenemez; hem sağdaki hem soldaki gerekir. Bir filozof iki çubuğu da aldığında sağındaki ve solundaki komşunun yemek şansı kalmaz.

### 2.2 Naif çözüm ve kilitlenme

Akla ilk gelen algoritma: önce soldaki çubuğu al, sonra sağdakini al, sonra ye. Kodda filozof $i$ önce `chopstick[i]` için, sonra `chopstick[(i+1) % 5]` için `wait` yapar, yer, iki çubuğu `signal` ile bırakır. Çubuklar 0, 1, 2, 3, 4 diye numaralanır ve 5'te başa döner.

Bu algoritma birçok senaryoda çalışır. Hocanın örneği: 1. filozof solu ve sağı alıp yer; 2. filozof solu alamaz, sağı denemez; 3. filozof solu ve sağı alıp yer; 4. filozof alamadığı için bekler; 5. filozof solu alır, sağın boşalmasını bekler. Beş filozofun beşi birden aynı anda acıkmadığı sürece iş yürür.

Ama şu senaryoda çalışmaz: her filozof sol çubuğunu alır ve kesilir (preempt). Herkes solundakini alınca bir başkasının sağındakini almış olur; sağda alınacak çubuk kalmaz. Burada:

- tut ve bekle (hold and wait) vardır,
- kesme yoktur (no preemption): alınan kaynak geri verilmez,
- döngüsel bekleme (circular wait) vardır.

Hoca kilitlenme koşullarını ileride ayrıntılı konuşacaklarını, bu durumun ise tam bir kilitlenme (deadlock) olduğunu söyledi. Bu yüzden eşzamanlı ya da paralel çalışmayı da hesaba katan çözümler üretilmelidir.

### 2.3 Kilitlenmeyi önleme yolları

Slayttaki seçenekler (ekrandan, 00:20:00):

- Masada aynı anda en çok 4 filozofun oturmasına izin vermek. Hoca bunu "başı ağrıyanın başını kesmek gibi" diye niteledi.
- Bir filozofun çubukları ancak ikisi de boşsa almasına izin vermek; alma işlemi kritik bölgede yapılmalıdır. Hocanın anlatımıyla, naif çözümde iki ayrı, bölünebilir bekleme vardır; bunları tek bir atomik işleme çevirmek gerekir.
- Asimetrik çözüm: tek numaralı filozof önce sol, sonra sağ çubuğu; çift numaralı filozof önce sağ, sonra sol çubuğu alır.

Hoca asimetrik yapıya örnek olarak "önce tek numaralılar, sonra çift numaralılar yemeyi denesin" fikrini de verdi: bir turda 0, 2, 4, öbür turda 1 ve 3 dener. Bu durumda bazı süreçlere otomatik olarak daha öncelikli davranılmış olur; bu dengesizlik de dikkate alınmalıdır.

## 3. Semaforların yanlış kullanımı ve monitörler

### 3.1 Semafor kullanımındaki sorunlar

Hoca soyutlama katmanlarını hatırlattı: en altta atomik komutlar vardır; bunları uygulama geliştirici açısından kullanmak zor olduğu için işletim sistemi daha üst düzey yapılar, örneğin semaforlar sağlar. Hoca, bir bilgisayar mühendisi için semafor kullanımının zor olduğunu söylemenin pek anlamlı olmadığını, burada sıradan uygulama geliştiricilerden söz edildiğini belirtti.

Semafor işletim sisteminin sağladığı bir mekanizmadır ama doğru kullanımı programcının sorumluluğundadır. Yanlış kullanım büyük ihtimalle ya kilitlenmeye (süreçler ilerleyemez) ya da açlığa (sistemin tamamı değil, bir ya da birkaç süreç sıra alamaz) yol açar. Tipik hatalar:

- Sırayı ters yazmak: önce `signal`, sonra `wait`.
- Kritik bölgeye `wait` ile girip çıkarken yine `wait` kullanmak.
- `wait` ya da `signal`'dan birini unutmak, örneğin `wait` ile girip çıkarken `signal` dememek.

Bu hatalar her zaman bariz olmaz; sistemdeki süreç sayısına ve zamanlamaya bağlı olarak sorun ortaya çıkabilir ya da çıkmayabilir, fark edilmeyebilir.

### 3.2 Monitör yapısı

Bu işi kolaylaştırmak için monitör yapısı sunulur. Hoca işin "komik" tarafının, monitörü uzun uzun konuştuktan sonra onun da aynı nedenlerle kilitlenmeye yol açabileceğini söyleyecek olmaları olduğunu belirtti.

Slayttaki tanım (ekrandan, 00:25:00):

- Süreç senkronizasyonu için uygun ve etkili bir mekanizma sağlayan yüksek seviyeli bir soyutlamadır.
- Soyut veri tipidir (abstract data type); iç değişkenlere yalnız prosedür içindeki kod erişebilir.
- Monitör içinde aynı anda yalnız bir süreç etkin olabilir.
- Ama bazı senkronizasyon şemalarını modellemeye yetecek güçte değildir.

```text
monitor monitor-name
{
  // shared variable declarations
  procedure P1 (...) { .... }

  procedure Pn (...) {......}

    Initialization code (...) { ... }
  }
}
```

Hoca yapının bir sınıf (class) tanımına benzediğini söyledi: ortak veriler, bu veriler üzerinde işlem yapan prosedürler ve veriyi ilklendiren bir kısım vardır. Monitör çoğu zaman bir kütüphanenin parçası olarak sunulur; içindeki işlemler sizin yerinize kodlanmış genel amaçlı yapılardır, özelleştirmeyi programcı yapar.

### 3.3 Koşul değişkenleri

Özelleştirme için çoğunlukla koşul değişkenleri (condition variables) sunulur. Bir koşul değişkeni üzerinde iki işlem vardır: `wait` ve `signal`, semafordaki gibi. Farkları:

- `x.wait()` çağıran süreç askıya alınır.
- `x.signal()`, `x` üzerinde askıya alınmış bir süreç varsa onun devam etmesini sağlar.
- Semafordan ayrılan nokta: o koşul değişkeninde bekleyen hiçbir süreç yoksa `signal`'ın hiçbir etkisi olmaz, doğrudan devam edilir.

Koşul değişkenli monitörde her koşul değişkeninin kendi bekleme kuyruğu vardır; böylece daha ince taneli (fine-grained) bir yapı elde edilir.

### 3.4 Signal sonrası ne olur?

P ve Q aynı monitörde `x` koşul değişkenini kullanan iki süreç olsun. Monitörde aynı anda yalnız bir süreç etkin olmalıdır. Slayttaki soru (ekrandan, 00:30:00): P `x.signal()` çağırdığında Q `x.wait()` içinde askıdaysa ne olmalıdır? İkisi paralel çalışamaz; Q devam ederse P beklemelidir. Seçenekler:

- **Signal and wait:** P, Q monitörden çıkana ya da başka bir koşulda beklemeye geçene kadar bekler.
- **Signal and continue:** Q, P monitörden çıkana ya da başka bir koşulda beklemeye geçene kadar bekler.
- İkisinin de artı ve eksileri vardır; dili gerçekleyen karar verir.
- Concurrent Pascal'daki uzlaşma: `signal` yapan P hemen monitörden çıkar, Q devam ettirilir.
- Mesa, C# ve Java gibi dillerde de gerçeklenmiştir.

> **Hocanın vurgusu:** Farklı programlama dillerinde farklı gerçeklemeler vardır; kullandığınız kütüphanenin bunu nasıl yaptığını bilmekte ve dikkat etmekte fayda var.

### 3.5 Monitörle yemek yiyen filozoflar

Monitörle filozof problemi çözülebilir. Hocanın anlatımına göre yapı şöyledir:

- Beş filozofun durumunu tutan bir dizi: durum bir sıralı tiptir (enumeration) ve üç değer alır: THINKING, HUNGRY, EATING.
- Beş elemanlı bir koşul değişkeni dizisi (`self`).
- Bütün işlemler monitörün içindeki `pickup` ve `putdown` prosedürleriyle yapılır.

`pickup(i)`: filozof durumunu HUNGRY yapar ("artık açım"), sonra `test(i)` çağırır. Testin sonunda yeme durumunda değilse kendini `self[i]` üzerinde beklemeye alır.

`putdown(i)`: durumu yeniden THINKING yapar ve hem kendinden önceki hem kendinden sonraki komşu için `test` çağırarak çubukları bırakmış olur.

`test(i)`: kendinden önceki komşu yemiyorsa, kendisi HUNGRY ise ve kendinden sonraki komşu yemiyorsa durumunu EATING yapar.

İlklendirmede herkes THINKING durumuna alınır. Kullanım: filozof önce `pickup(i)` çağırır, sonra yer (kritik bölge temsili), sonra `putdown(i)` ile çubukları bırakır.

<!-- BELİRSİZ: Monitörlü filozof çözümünün kod slaytları karelerde yok; yapı altyazıdaki anlatımdan kurulmuştur. -->

Bu yapıda kilitlenme yoktur, süreçler kontrollü ilerler. Ama açlık ihtimali hâlâ vardır. Hoca nedenini ve nasıl çözülebileceğini öğrencilerin düşünmesine bıraktı (bkz. Örnek Sorular).

### 3.6 Monitörün semaforla gerçeklenmesi ve devam sırası

Katmanlar şöyle kurulur: atomik komutların üstüne semafor, semaforun üstüne monitör. Monitörü gerçeklerken de semafor kullanılır. Hoca bu slaytı kısaca geçti.

Önceki P-Q örneğinde bir bekleyen ve bir `signal` yapan süreç vardı. Birden çok süreç aynı koşulda bekliyorsa hangisinin devam edeceği de bir zamanlama sorusudur. Slayttaki içerik (ekrandan, 00:35:00):

- `x` üzerinde birden çok süreç kuyruktaysa ve `x.signal()` çalıştıysa hangisi devam etmeli?
- FCFS çoğu zaman yeterli değildir.
- `x.wait(c)` biçiminde koşullu bekleme (conditional-wait): `c` öncelik numarasıdır; en küçük numaralı (en yüksek öncelikli) süreç sıradaki olarak zamanlanır.

Hoca akla gelen ilk yöntemin "ilk gelen önce hizmet alır" (FCFS) olduğunu, birazdan CPU zamanlamada bunun ayrıntısına gireceklerini söyledi. Diğer yol önceliklendirmedir; örneğin kilidi kullanacağı süre önceliği belirleyebilir: kilidi ne kadar kısa süre kullanacaksa o süreç o kadar önce zamanlanır.

### 3.7 Monitör de her şeyi çözmez

Monitörün sağlanması her şeyin yolunda gideceği anlamına gelmez; monitör de son kullanıcının (programcının) kullandığı bir yapıdır. Yanlış kullanılırsa semafordaki hataların aynısı görülür:

- Bir süreç kaynağa izin almadan doğrudan erişebilir.
- Ele geçirdiği kaynağı hiç bırakmayabilir.
- Hiç ele geçirmediği bir kaynağı bırakmaya çalışabilir.
- Aynı kaynağı birden çok kez almaya çalışabilir.

Hocanın başta "komik" dediği nokta budur: sorunlar semaforla ilgili sayılanların aynısıdır.

## 4. İşletim sistemlerinde senkronizasyon örnekleri

### 4.1 Solaris

Slayttaki içerik (ekrandan, 00:40:00):

- Çok görevlilik, çok iş parçacıklılık (gerçek zamanlı iş parçacıkları dahil) ve çok işlemcilik için çeşitli kilitler gerçekler.
- Kısa kod parçalarını korurken verimlilik için uyarlanabilir muteks (adaptive mutex) kullanır:
  - standart bir semafor spinlock'u olarak başlar,
  - kilit başka bir CPU'da çalışan bir iş parçacığı tarafından tutuluyorsa döner (spin),
  - kilit çalışma durumunda olmayan bir iş parçacığı tarafından tutuluyorsa bloklanır ve kilidin bırakıldığı sinyalini bekleyerek uyur.
- Koşul değişkenleri kullanır.
- Uzun kod bölümlerinin veriye erişmesi gerektiğinde okuyucu-yazıcı kilitleri kullanır.
- Adaptive mutex ya da okuyucu-yazıcı kilidini almak için bekleyen iş parçacıklarını sıralamak için turnstile kullanır; turnstile nesne başına değil, kilidi tutan iş parçacığı başınadır.
- Turnstile başına öncelik kalıtımı (priority inheritance), çalışan iş parçacığına turnstile'ındaki iş parçacıklarının en yüksek önceliğini verir.

Hoca spinlock'un çok işlemcili sistemde belli açılardan kabul edilebilir olduğunu hatırlattı: tek işlemcide dönerek CPU zamanını harcamak istenmez, ama çok işlemcide diğer çekirdek ilerleyebilir. Kilidi tutan iş parçacığı o anda çalışmıyorsa kısa sürede bitirme ihtimali yoktur; dönerek beklemenin anlamı kalmaz, bu yüzden bekleyen uyku durumuna geçirilir. Hoca ayrıca spinlock tutan iş parçacığının kesilmesinin engellendiğini söyledi; kesilirse o kilidi bekleyen diğer iş parçacıkları boşuna dönüp durur.

### 4.2 Linux

Linux çekirdeği tam kesmeli (fully preemptive) hâle gelmiştir; hoca bunun hem güzel hem sıkıntılı sonuçları olduğunu daha önce konuştuklarını hatırlattı.

> **Ders sonrası not:** Hoca tam kesmeli çekirdeği "3 serisiyle beraber, yani 2.6'dan sonra" diye andı. Kitapta Linux çekirdeği 2.6 sürümünden itibaren tam kesmelidir.

Linux semafor ve atomik tamsayı (üzerindeki işlemler atomik yapılan değişkenler) sağlar. Spinlock mekanizması ve okuyucu-yazıcı kilidinin iki farklı sürümü vardır. Hocanın anlatımına göre çekirdek bazı durumlarda spinlock yerine, çekirdek modundayken kesmeyi (preemption) kapatıp sonra yeniden açar.

<!-- BELİRSİZ: Altyazıda bu yöntemin "tek işlemci değilseniz" kullanıldığı geçiyor; kitapta preemption'ı kapatıp açma tek işlemcili sistemlerde spinlock yerine kullanılır. Linux slaytı karelerde yok. -->

Pthreads API'sine fazla girilmedi; bu konu uygulamalarda işlenecekti.

## 5. CPU zamanlamaya giriş

### 5.1 Bölümün amacı

Ardından CPU zamanlama (CPU scheduling) bölümüne geçildi. En önemli kaynak olarak sunulan CPU'nun süreçler arasında nasıl paylaşılacağı belirlenmelidir. Daha önce uzun, kısa ve orta vadeli zamanlayıcılar konuşulmuştu; CPU zamanlama denince kısa vadeli zamanlayıcı kastedilir. Bölümde zamanlama kararının hangi kriterlere göre verileceği, var olan algoritmalar, iş parçacığına özgü zamanlama, çok işlemcili sistemlerde zamanlama ve işletim sistemi örnekleri ele alınacaktır. Temel kriterler ve algoritmalar önce tek işlemci için anlatılır. Slayttaki amaçlar (ekrandan, 00:45:00):

- Çok programlı işletim sistemlerinin temeli olan CPU zamanlamayı tanıtmak,
- çeşitli CPU zamanlama algoritmalarını anlatmak,
- belli bir sistem için zamanlama algoritması seçmede değerlendirme kriterlerini tartışmak,
- birkaç işletim sisteminin zamanlama algoritmalarını incelemek.

### 5.2 CPU-G/Ç burst döngüsü

Her süreç burst'lerden oluşur. İki tip burst vardır: süreç ya CPU'da işlem yapıyordur (CPU burst) ya da bir G/Ç'yi veya olayı bekliyordur (G/Ç burst). Slayttaki şema (ekrandan, 00:55:00) bir sürecin akışını şöyle gösterir:

```text
load store / add store / read from file      -> CPU burst
wait for I/O                                 -> I/O burst
store increment / index / write to file      -> CPU burst
wait for I/O                                 -> I/O burst
load store / add store / read from file      -> CPU burst
wait for I/O                                 -> I/O burst
```

Çok programlamada (multiprogramming) amaç CPU zamanını en iyi biçimde kullanmaktır. Bir süreç G/Ç başlattığında ya da bir olayı beklediğinde bellekteki başka bir süreç CPU'ya alınır. Bir süreç başlar başlamaz en azından küçük bir CPU burst yapmak zorundadır; sonra G/Ç başlatır, sonra yine CPU'ya döner. G/Ç burst'leri baskınsa süreç I/O-bound, CPU kullanımı baskınsa CPU-bound'dur. Hoca, uzun vadeli zamanlayıcının bellekteki karışımı seçerken buna bakmazsa konvoy etkisi oluşabileceğini daha önce konuştuklarını hatırlattı.

### 5.3 CPU burst süresi dağılımı

CPU burst süresi histogramında yatay eksen burst uzunluğu, dikey eksen sıklıktır. Kısa burst'ler (yaklaşık 8 ms altı) çok daha sık ve yoğundur. Bu ölçüm görecelidir: mimariye ve işlemciye göre değişir. Daha hızlı bir işlemcide grafik sola, daha yavaş bir işlemcide sağa kayar; ama kısa burst'lerin çok daha sık olduğu gerçeği değişmez.

<!-- BELİRSİZ: Histogram slaytı karelerde yok; değer altyazıdan alınmıştır. -->

### 5.4 Kısa vadeli zamanlayıcı ve kararın verildiği anlar

Kısa vadeli zamanlayıcı hazır kuyruğundaki süreçlerden birini seçer ve CPU'yu ona verir; kuyruk farklı biçimlerde sıralanabilir. Slayttaki dört durum (ekrandan, 01:00:00): CPU zamanlama kararı bir süreç

1. running durumundan waiting durumuna geçtiğinde,
2. running durumundan ready durumuna geçtiğinde,
3. waiting durumundan ready durumuna geçtiğinde,
4. sonlandığında

verilebilir.

Yalnız 1 ve 4 numaralı durumlarda karar veriliyorsa zamanlama kesmesizdir (nonpreemptive): işletim sistemi çalışan bir süreci alıp kenara koymaz, sürecin CPU'yu kendiliğinden bırakmasını bekler. 2 ve 3 numaralı durumlarda da karar veriliyorsa zamanlama kesmelidir (preemptive): çalışan bir süreç durdurulup kenara alınabilir.

Kesme varsa bir önceki bölümdeki senkronizasyon konusu devreye girer: paylaşılan veriye erişirken kesilen, sonra geri dönecek süreçler vardır. Slayttaki uyarılar:

- paylaşılan veriye erişimi düşünmek,
- çekirdek modundayken kesmeyi düşünmek (sistem çağrısında çekirdek moduna geçilir),
- kritik işletim sistemi işleri sırasında gelen kesmeleri (interrupt) düşünmek.

### 5.5 Dağıtıcı

Zamanlayıcı yalnız seçimi yapar. Seçimden sonra bağlam değişimi (context switch) yapılmalı, kullanıcı moduna geçilmeli ve yeni sürecin programında doğru yere atlanıp çalıştırılması sağlanmalıdır. Bunların hepsini yapan yapıya dağıtıcı (dispatcher) denir. Bunun için geçen süre dağıtım gecikmesidir (dispatch latency): dağıtıcının bir süreci durdurup başka birini çalıştırmaya başlaması için geçen süre.

Hoca zamanlayıcı ile dağıtıcı ilişkisini ağlardaki yönlendirme (routing) ve iletme (forwarding) ilişkisine benzetti: yönlendirme tablosunu oluşturmak ve kararları almak yönlendirmenin işidir; gelen paketi bir hattan ötekine aktarmak iletmenin işidir.

## 6. Zamanlama kriterleri

Zamanlama kriterleri sistemin yapısına ve amacına göre değişir. Slayttaki kriterler (ekrandan, 01:05:00):

- **CPU kullanımı (CPU utilization):** CPU'yu olabildiğince meşgul tutmak.
- **Verim (throughput):** birim zamanda çalışmasını tamamlayan süreç sayısı.
- **Dönüş süresi (turnaround time):** bir sürecin sisteme gönderildiği andan tamamlanmasına kadar geçen süre.
- **Bekleme süresi (waiting time):** sürecin hazır kuyruğunda beklediği toplam süre.
- **Yanıt süresi (response time):** bir isteğin gönderilmesinden ilk yanıtın üretilmesine kadar geçen süre; çıktının tamamı değil (zaman paylaşımlı ortamlar için).

Dönüş süresi birkaç süreyi birlikte içerir: sürecin hiç kesintisiz çalışması için gereken çalışma (execution) süresi ve hazır kuyruğunda bekletildiği süreler. Çalışma süresine zamanlayıcının müdahalesi olamaz. Bu yüzden zamanlayıcının başarımını ölçmek için bekleme süresi kullanılır.

Yanıt süresi etkileşimli sistemlerde önemlidir. Hoca örnek olarak fareyle tıklanınca pencerenin ya da açılır menünün ne kadar hızlı açıldığını verdi.

> **Ders sonrası not:** Hoca yanıt süresini "ilk çıktı üretmesine kadar geçen süre" diye tanımladı; slaytta ilk yanıtın üretilmesine kadar geçen süre olduğu, çıktının kendisi olmadığı belirtilir.

Hedefler: CPU kullanımını ve verimi en büyüklemek; dönüş, bekleme ve yanıt sürelerini en küçüklemek.

> **Hocanın vurgusu:** CPU kullanımını artırmak isteriz ama genellikle yüzde 100 olsun istemeyiz; yüzde 100 tehlikeli bir sınırdır.

Hoca bunu araba kullanmaya benzetti: 220 yapan bir arabayı hep 220'de kullanırsanız, tehlike anında hızlanmanız gerektiğinde hızlanacak payınız kalmaz. Sistem tasarlarken kullanımı yüksek ama biraz pay kalacak bir aralıkta tutmak istenir; farklı kaynaklarda yüzde 40 ile 90 arası gibi değerler geçer, ama bu yapılacak işe göre belirlenir.

## 7. Zamanlama algoritmaları: FCFS, SJF, SRTF, öncelikli zamanlama

### 7.1 İlk gelen ilk hizmet alır (FCFS)

En basit algoritma FCFS'dir (first come, first served). Hazır kuyruğunda üç süreç vardır: P1, P2, P3; burst süreleri 24, 3, 3.

**Durum 1: geliş sırası P1, P2, P3.**

- Gantt şeması: 0-24 P1, 24-27 P2, 27-30 P3.
- P1 hiç beklemez: 0. P2, P1'i bekler: 24. P3, P1 ve P2'yi bekler: 27.
- Toplam $0 + 24 + 27 = 51$, ortalama $51/3 = 17$.

Hoca, 3 birimlik iş yapacak süreçlerden birinin 24, ötekinin 27 birim beklemesinin rahatsız edici olduğunu söyledi.

**Durum 2: geliş sırası P2, P3, P1** (ekrandan, 01:10:00).

- Gantt şeması: 0-3 P2, 3-6 P3, 6-30 P1.
- Beklemeler: P1 = 6, P2 = 0, P3 = 3.
- Ortalama $(6 + 0 + 3)/3 = 3$. Önceki duruma göre çok daha iyi.

Buradan şu görülür: araya giren uzun bir iş bekleme sürelerini ciddi biçimde artırır; uzun iş öndeyse arkasında bir bekleme kuyruğu oluşur. Buna konvoy etkisi (convoy effect) denir: kısa süreç uzun sürecin arkasında kalır (slaytta: bir CPU-bound ve çok sayıda I/O-bound süreç düşünün). Hoca bunu G/Ç tarafıyla da açıkladı: kısa burst'lü süreçler büyük ihtimalle CPU burst'ten sonra G/Ç burst yapacaktır. Uzun CPU burst'ü olan süreç bitip G/Ç'ye gidince kısa süreçler de hızla bitip G/Ç'ye gider ve bu kez G/Ç kuyruğunda arka arkaya dizilirler. Uzun vadeli zamanlayıcıdaki dengesiz seçimin yol açtığı konvoy etkisi burada yine görülür.

<!-- BELİRSİZ: Durum 1'in slaytı (6.10) karelerde yok; değerler altyazıdan alınmış ve python ile doğrulanmıştır. -->

### 7.2 En kısa iş önce (SJF)

Konvoy etkisine karşı önerilen yapılardan biri en kısa iş önce (shortest job first, SJF) algoritmasıdır. Güzel yanı şudur: verilen süreç kümesi için ortalama bekleme süresini en küçük yapar. Ama bir işin ötekilerden kısa olup olmadığını onu çalıştırmadan bilmek mümkün değildir. Yollar:

- Kullanıcıya sormak (hoca, kullanıcıların süreyi doğru söylemeyeceğine dair espri yaptı).
- Basit bir süzgeçle tahmin yapmak: tahmin edilen değer ile gerçekleşen değer arasında bir denge kurup bir sonrakini tahmin etmek. Zaman zaman sapmalar olsa da yaklaşık bir sonuç verir.

**Örnek (burst'ler biliniyor kabul edilerek).** P1, P2, P3, P4 burst'leri 6, 8, 7, 3.

- En kısa burst önce çalışır: sıra P4, P1, P3, P2.
- Gantt şeması: 0-3 P4, 3-9 P1, 9-16 P3, 16-24 P2.
- Beklemeler: P1 = 3, P2 = 16, P3 = 9, P4 = 0.
- Ortalama $(3 + 16 + 9 + 0)/4 = 28/4 = 7$.

<!-- BELİRSİZ: SJF örneğinin slaytı karelerde yok; değerler altyazıdan alınmış ve python ile doğrulanmıştır. -->

### 7.3 Sonraki CPU burst'ün tahmini

Sonraki burst üstel ortalama ile tahmin edilir. $t_n$ gerçekleşen $n$. burst, $\tau_n$ onun tahmini, $0 \le \alpha \le 1$ olmak üzere:

$$\tau_{n+1} = \alpha\, t_n + (1-\alpha)\,\tau_n$$

Hoca slayttaki formülün biraz yanlış yazıldığını söyleyip doğru biçimini anlattı: bir sonraki tahmin için gerçekleşen değer $\alpha$ ile, kendi tahmininiz $1-\alpha$ ile çarpılır.

- $\alpha = 0$ alınırsa gerçekleşen önemsenmez; hep kendi tahmininizle gidilir.
- $\alpha = 1/2$ alınırsa ikisine eşit ağırlık verilir.

<!-- BELİRSİZ: Formülün yer aldığı slayt (6.14) karelerde yok; slayttaki yanlış yazım görülemedi. Yukarıdaki formül hocanın anlattığı doğru biçimdir. -->

Başlangıçta gerçekleşen bir değer olmadığı için bir tahminle başlanır. Slayttaki örnek (ekrandan, 01:15:00), $\tau_0 = 10$ ve $\alpha = 1/2$:

| $i$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|---|
| CPU burst $t_i$ | 6 | 4 | 6 | 4 | 13 | 13 | 13 | ... |
| Tahmin $\tau_i$ | 10 | 8 | 6 | 6 | 5 | 9 | 11 | 12 |

Hesap: $\tau_1 = 10/2 + 6/2 = 5 + 3 = 8$. Gerçekleşen 4 olunca $\tau_2 = 8/2 + 4/2 = 6$. Gerçekleşen 6 ile $\tau_3 = 6$; gerçekleşen 4 ile $\tau_4 = 5$; sonra gerçekleşen 13'e geçilince tahmin 9, 11, 12 diye yavaş yavaş 13'e yaklaşır. Hoca arada farklar ve zaman zaman uçurumlar olsa da tahminin hep yakınsadığını, gerçekleşen değere daha çok ağırlık verilirse ($\alpha > 1/2$) daha yakın sonuçlar bulunabileceğini söyledi.

### 7.4 En kısa kalan süre önce (SRTF)

FCFS ve buraya kadarki SJF'de kesme yoktur: karar bir kez verilir, süreç bitene kadar çalışır. SJF'nin kesmeli sürümüne en kısa kalan süre önce (shortest remaining time first, SRTF) denir. Hoca SJF'nin de SRTF'nin de aslında önceliklendirilmiş yapılar, öncelikli zamanlamanın birer alt kümesi olduğunu belirtti. SRTF'de süreçlerin sisteme varış zamanı da parametre olarak eklenir.

**Örnek.**

| Süreç | Varış zamanı | Burst |
|---|---|---|
| P1 | 0 | 8 |
| P2 | 1 | 4 |
| P3 | 2 | 9 |
| P4 | 3 | 5 |

Adımlar:

- $t = 0$: yalnız P1 vardır, çalışır.
- $t = 1$: P2 gelir. P1'in kalan süresi 7, P2'nin 4; P2 daha kısa olduğu için P1 kesilir, P2 çalışır.
- $t = 2$: P3 gelir (9). $t = 3$: P4 gelir (5). P2'nin kalanı en kısa olduğu için P2 sürer; kalanı 3, 2, 1 diye azalır ve $t = 5$'te biter.
- $t = 5$: kalanlar P1 = 7, P3 = 9, P4 = 5. P4 çalışır, $t = 10$'da biter.
- $t = 10$: P1 (7) çalışır, $t = 17$'de biter. Sonra P3 çalışır, $t = 26$'da biter.

Gantt şeması: 0-1 P1, 1-5 P2, 5-10 P4, 10-17 P1, 17-26 P3.

Bekleme süresi hazır kuyruğunda geçen süredir:

- P1: başta beklemez; 1'de kesilir, 10'da yeniden başlar: $10 - 1 = 9$.
- P2: 1'de gelir, hemen çalışır: 0.
- P3: 2'de gelir, 17'de başlar: $17 - 2 = 15$.
- P4: 3'te gelir, 5'te başlar: $5 - 3 = 2$.
- Ortalama $(9 + 0 + 15 + 2)/4 = 26/4 = 6{,}5$.

<!-- BELİRSİZ: SRTF örneğinin slaytı karelerde yok; değerler altyazıdan alınmış ve python ile doğrulanmıştır. -->

### 7.5 Öncelikli zamanlama

Slayttaki içerik (ekrandan, 01:20:00):

- Her sürece bir öncelik numarası (tamsayı) atanır.
- CPU en yüksek öncelikli sürece verilir (en küçük tamsayı en yüksek önceliktir).
- Kesmeli ya da kesmesiz olabilir.
- SJF, önceliğin tahmini sonraki CPU burst süresinin tersi olduğu bir öncelikli zamanlamadır.
- Sorun: açlık; düşük öncelikli süreçler hiç çalışamayabilir.
- Çözüm: yaşlandırma (aging); zaman ilerledikçe sürecin önceliğini artırmak.

Hoca bazı kaynaklarda düşük değerin, bazılarında yüksek değerin yüksek öncelik anlamına geldiğini, kitabın küçük değeri yüksek öncelik saydığını belirtti. Kesmesiz gerçeklemede bir sürecin zamanlanmasına karar verildikten sonra gelen daha yüksek öncelikli süreç için karar değiştirilmez. Kesmeli gerçeklemede yeni gelen süreç daha yüksek öncelikliyse hemen onun zamanlanmasına karar verilir.

Öncelik konuşulduğu için açlık da konuşulmalıdır. Öncelik burst süresine göre olabilir (o zaman SJF), başka bir şeye göre de olabilir. Hoca, algoritmalar konuşulurken hep anlık bir görüntü (snapshot) üzerinden gidildiğini, ama canlı bir sistemde hazır kuyruğuna sürekli yeni işler geldiğini hatırlattı; öncelikli bir yapıda düşük öncelikli bir süreç sürekli geride kalabilir. Hocanın anlattığı anekdot: 1973'te MIT'de bir IBM 7094 sistemi kapatıldığında 1967'de gönderilmiş ve hâlâ çalıştırılamamış bir iş bulunmuş. Hoca bunun ne kadarının şehir efsanesi olduğunun bilinmediğini, ayrıca sistemin en az altı yıl kapatılmadan çalışmış olmasının da dikkat çekici olduğunu söyledi.

**Yaşlandırma.** Hazır kuyruğunda bekleyen süreç belli bir süre sonunda CPU'yu alamıyorsa önceliği bir adım yükseltilir; yine alamazsa bir adım daha. Sonunda en yüksek seviyeye gelir. Hocanın hesabı: öncelik seviyeleri 1'den 127'ye kadarsa, süreç en düşük seviye olan 127'deyse ve her 15 dakikada bir adım yükseltiliyorsa, en yüksek seviyeye yaklaşık 32 saatte gelir ($126 \times 15$ dk $= 31{,}5$ saat). Günümüz sistemlerinde bu artış çok daha hızlı yapılır; ne kadar hızlı olacağı sisteme bağlıdır.

**Örnek** (ekrandan, 01:25:00). Bütün süreçler kuyrukta hazırdır; öncelikler burst süresiyle ilgili olmak zorunda değildir.

| Süreç | Burst | Öncelik |
|---|---|---|
| P1 | 10 | 3 |
| P2 | 1 | 1 |
| P3 | 2 | 4 |
| P4 | 1 | 5 |
| P5 | 5 | 2 |

- En yüksek öncelik P2'dedir (1); doğrudan çalışır. Sonra P5 (2), sonra P1 (3), sonra P3 (4), sonra P4 (5).
- Gantt şeması: 0-1 P2, 1-6 P5, 6-16 P1, 16-18 P3, 18-19 P4.
- Beklemeler: P1 = 6, P2 = 0, P3 = 16, P4 = 18, P5 = 1.
- Ortalama $(6 + 0 + 16 + 18 + 1)/5 = 41/5 = 8{,}2$ ms.

Ders burada, round robin algoritmasına geçmeden önce bitti (slayt 6.20).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:32:46). Monitörle kurulan yemek yiyen filozoflar çözümünde kilitlenme yoktur ama açlık ihtimali vardır. Neden açlık ihtimali vardır ve nasıl çözülebilir?

> **Çözüm (derste verilmedi):** `test(i)` filozofun yemesine yalnız iki komşusu da o anda yemiyorsa izin verir. İki komşu sırayla yemeye devam ederse (biri bırakırken öbürü yiyorsa) aradaki filozof için koşul hiç sağlanmayabilir; ölçüt sırayı ya da bekleme süresini hiç hesaba katmaz. Çözüm için bekleme sırası ya da süresi hesaba katılmalıdır: örneğin aç bir komşusu kendisinden önce acıkmışsa filozofun yemeye başlamasına izin vermemek ya da yaşlandırma ile uzun bekleyen filozofa öncelik vermek.

**Soru 2** (ekrandan, 00:30:00). P süreci `x.signal()` çağırıyor ve Q süreci `x.wait()` içinde askıda. Sonra ne olmalıdır?

> **Cevap (derste verildi):** İkisi monitörde aynı anda çalışamaz. Signal-and-wait seçeneğinde P, Q monitörden çıkana ya da başka bir koşulda beklemeye geçene kadar bekler. Signal-and-continue seçeneğinde Q, P monitörden çıkana ya da başka bir koşulda beklemeye geçene kadar bekler. Concurrent Pascal'da P `signal` sonrası hemen monitörden çıkar.

**Soru 3** (derste sözlü, 01:08:28; ikinci durum ekrandan, 01:10:00). Burst süreleri P1 = 24, P2 = 3, P3 = 3 olan süreçler FCFS ile zamanlanıyor. Geliş sırası (a) P1, P2, P3 ve (b) P2, P3, P1 ise ortalama bekleme süresi nedir?

> **Cevap (derste verildi):** (a) Beklemeler 0, 24, 27; ortalama $51/3 = 17$. (b) Gantt 0-3 P2, 3-6 P3, 6-30 P1; beklemeler P1 = 6, P2 = 0, P3 = 3; ortalama 3.

**Soru 4** (derste sözlü, 01:12:23). Burst süreleri P1 = 6, P2 = 8, P3 = 7, P4 = 3 olan süreçler SJF ile zamanlanıyor. Ortalama bekleme süresi nedir?

> **Cevap (derste verildi):** Sıra P4, P1, P3, P2; beklemeler P1 = 3, P2 = 16, P3 = 9, P4 = 0; ortalama $28/4 = 7$.

**Soru 5** (ekrandan, 01:15:00). $\tau_0 = 10$, $\alpha = 1/2$ ve gerçekleşen CPU burst'leri 6, 4, 6, 4, 13, 13, 13 iken sonraki burst tahminleri nedir?

> **Cevap (derste verildi):** $\tau_{n+1} = \tfrac12 t_n + \tfrac12 \tau_n$ ile tahminler 8, 6, 6, 5, 9, 11, 12.

**Soru 6** (derste sözlü, 01:17:13). Varış zamanları ve burst'leri P1 (0, 8), P2 (1, 4), P3 (2, 9), P4 (3, 5) olan süreçler SRTF ile zamanlanıyor. Gantt şeması ve ortalama bekleme süresi nedir?

> **Cevap (derste verildi):** Gantt 0-1 P1, 1-5 P2, 5-10 P4, 10-17 P1, 17-26 P3. Beklemeler P1 = 9, P2 = 0, P3 = 15, P4 = 2; ortalama $26/4 = 6{,}5$.

**Soru 7** (ekrandan, 01:25:00). Burst/öncelik değerleri P1 10/3, P2 1/1, P3 2/4, P4 1/5, P5 5/2 olan süreçler (küçük sayı yüksek öncelik) kesmesiz öncelikli zamanlama ile zamanlanıyor. Ortalama bekleme süresi nedir?

> **Cevap (derste verildi):** Gantt 0-1 P2, 1-6 P5, 6-16 P1, 16-18 P3, 18-19 P4. Beklemeler 6, 0, 16, 18, 1; ortalama $41/5 = 8{,}2$ ms.

## Dersin Toparlaması

Dersin ilk yarısında senkronizasyon bölümü tamamlandı. Okuyucu-yazıcı probleminin okuyucu öncelikli çözümü ve öncelikten doğan açlık riski hatırlatıldı. Yemek yiyen filozoflar probleminde naif çözümün herkes sol çubuğu aldığında kilitlenmeye götürdüğü gösterildi; en çok dört filozof, atomik iki çubuk alma ve asimetrik alma sırası gibi önlemler tartışıldı. Semaforların yanlış kullanımının kilitlenme ve açlık doğurduğu, monitör ve koşul değişkenlerinin bu işi kolaylaştırdığı ama yanlış kullanıldığında aynı sorunları taşıdığı vurgulandı. Solaris'in adaptive mutex ve turnstile yapıları ile Linux'un senkronizasyon araçlarına kısaca değinildi.

İkinci yarıda CPU zamanlamaya geçildi: CPU-G/Ç burst döngüsü, kararın verildiği dört durum, kesmeli ve kesmesiz zamanlama, dağıtıcı ve zamanlama kriterleri anlatıldı. FCFS, SJF (üstel ortalama ile burst tahmini dahil), SRTF ve öncelikli zamanlama örneklerle çözüldü; açlığa karşı yaşlandırma tanıtıldı. Bir sonraki derste round robin algoritmasıyla devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
