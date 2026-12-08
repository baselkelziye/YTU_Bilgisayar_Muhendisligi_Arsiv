# Ders 10 Lab Çalışma Özeti: Süreç Senkronizasyonu: Kritik Bölge, Peterson Çözümü, Donanım Desteği ve Semaforlar

## Genel Konular

- Süreç senkronizasyonuna giriş
  - Modern işletim sistemleri bire bir eşlenen iş parçacıkları (thread) üzerine kuruludur. Bu yüzden süreç senkronizasyonu konuşulurken thread senkronizasyonu da birlikte düşünülür.
  - Bölümün planı: kritik bölge tanımı, yalnız yazılımla çözüm (Peterson), donanım destekli çözüm (atomik komutlar), bunların üzerine kurulan yapılar (mutex kilidi, semafor), klasik senkronizasyon problemleri ve daha üst seviyede monitör yapısı.
- Eş zamanlı çalışma (concurrency) ve tutarsızlık
  - Tek işlemcide eş zamanlılık, işlemci zamanının süreçler arasında çok hızlı paylaştırılmasıdır (çoklu programlama). Bunun için süreçlerin kesintiye uğratılması gerekir.
  - Çok işlemcide süreçler fiziksel olarak aynı anda çalışır; ama her çekirdekte yine çoklu programlama yapıldığı için süreçler herhangi bir anda kesilip belirsiz bir anda devam edebilir.
  - Ortak bir kaynağa (global değişken, veri yapısı, dosya) birden fazla süreç denetimsiz erişirse aynı programın her çalıştırılması farklı sonuç verebilir. Senkronizasyon bunu engellemek için vardır.
- Yarış durumu (race condition)
  - Bellekteki bir değişken çoğu mimaride bellekte doğrudan artırılamaz; oku-değiştir-yaz (read-modify-write, RMW) döngüsü gerekir: değer yazmaca alınır, yazmaçta değiştirilir, belleğe geri yazılır.
  - `counter = 5` iken üretici (producer) artırıp tüketici (consumer) azaltırsa, iç içe geçen çalışmaya göre sonuç 4, 5 ya da 6 olabilir. Doğru sonuç 5'tir. Slayttaki sırada sonuç 4 çıkar (ekrandan, 00:35:00).
  - Sonucun süreçlerin hangi sırayla ilerlediğine bağlı olmasına yarış durumu denir.
- Kritik bölge (critical section)
  - $n \ge 2$ süreç ortak bir kaynağa erişip onu değiştiriyorsa, değişikliğin yapıldığı kod parçası kritik bölgedir.
  - Yalnız okuma sorun değildir; değeri kimse güncellemiyorsa kaç kez okunursa okunsun sonuç aynıdır (idempotent).
  - Kesmeleri kapatmak fiziksel bir çözümdür ama kabul edilemez, çünkü işletim sistemi kesme güdümlüdür (interrupt-driven).
  - Genel yapı: `do { entry section; critical section; exit section; remainder section } while (true);` (ekrandan, 00:40:00). Benzetme: odaya girip kapıyı kilitlemek, çıkarken anahtarı kapıya bırakmak.
- Bir çözümün sağlaması gereken üç şart
  - Karşılıklı dışlama (mutual exclusion): kritik bölgedeki süreç sayısı her zaman 0 ya da 1'dir.
  - İlerleme (progress): kritik bölge boşsa ve bir süreç girmek istiyorsa, girişi geciktirecek bir şey olmamalıdır.
  - Sınırlı bekleme (bounded waiting): girmek isteyen her sürecin bekleme süresinin kabul edilebilir bir üst sınırı olmalıdır; yoksa açlık (starvation) oluşur.
- Kritik bölge sayısı sabit değildir
  - Ortak bir alanı paylaşan her süreç grubu ayrı bir kritik bölge oluşturur. Örnek: birkaç kopya web sunucusu süreci ve thread'leri bir grup, aynı makinedeki çok thread'li bir FTP sunucusu başka bir gruptur.
- Kesilebilen (preemptive) ve kesilemeyen (non-preemptive) çekirdek
  - Çekirdek kipinde sistem çağrısı kodu çalışırken süreç kesilebiliyorsa çekirdek preemptive'dir. Tasarımı zordur ama performansa katkı sağlayabilir (ekrandan, 00:50:00).
  - Non-preemptive çekirdekte çekirdek içi iş bitene, G/Ç ile bloke olana ya da süreç CPU'yu kendi bırakana kadar sürer; çekirdek içinde yarış durumu oluşmaz.
- Peterson çözümü
  - Yalnız yazılımla, iki süreç için çözüm. Load ve store komutlarının atomik olduğu varsayılır.
  - Paylaşılan değişkenler: `turn` (sıra kimde) ve iki elemanlı `flag` dizisi.
  - Giriş: `flag[i] = true; turn = j; while (flag[j] && turn == j);` Çıkış: `flag[i] = false;` (ekrandan, 01:00:00)
  - Peterson'dan önce ekranda yalnız `turn` kullanan basit bir algoritma da gösterildi: giriş `while (turn == j);`, çıkış `turn = j;` (ekrandan, 00:45:00).
  - Süreçler "kibar" davranır: sırayı karşı tarafa verir.
  - Ölçeklenmez: üç ve daha fazla süreçte koşulları kontrol ederken araya başka bir süreç girerse önceden kontrol edilen değer değişmiş olabilir.
- Donanım desteği: atomik komutlar
  - Bütün donanım çözümleri kilitleme (locking) fikrine dayanır. Tek işlemcide kesmeleri kapatmak mümkündür ama çok işlemcide verimsizdir ve ölçeklenmez (ekrandan, 01:05:00).
  - Atomik (kesilemez) komut: donanım komut başlamadan kesmeleri kapatır, bitince açar; programcı bunu açıkça yapmaz.
  - Atomik komut oku-değiştir-yaz döngüsünü tek komutta yapmalıdır.
  - `test_and_set`: adresteki değeri okur, döndürür ve yerine 1 yazar.
  - 8086'daki `XCHG`: yazmaçla bellekteki değeri tek komutta değiştirir; kilit için kullanılabilir.
  - `compare_and_swap`: değer beklenene eşitse yenisini yazar, eski değeri döndürür.
  - Kilit değişkeni 0 (`false`) ile başlatılmalıdır; 1 ile başlatılırsa hiçbir süreç giremez (ekrandan, 01:10:00 ve 01:15:00).
- Meşgul bekleme ve spin lock
  - `while` döngüsünde kilidi sürekli denemek işlemci zamanını boşa harcar (busy waiting). Tek işlemcide durum daha kötüdür.
  - Ekrandaki mutex kilidi `acquire()` içinde `while (!available);` ile bekleyip `available = false` yapar, `release()` ise `available = true` yapar (ekrandan, 01:20:00).
  - Çok işlemcide ve kritik bölge çok kısa sürüyorsa beklemek, süreci waiting/ready/running arasında dolaştırmaktan ucuz olabilir. Buna spin lock denir; Linux çekirdeğinde de sık kullanılır.
- Semaforlar
  - Dijkstra'nın demiryolu köprüsü bayrağından aldığı fikir. İki ilkel işlem: P (`wait`) ve V (`signal`).
  - Slayttaki tanım (meşgul beklemeli): `wait(S) { while (S <= 0); S--; }`, `signal(S) { S++; }` (ekrandan, 01:40:00).
  - Derste anlatılan bloklayan uygulamada `wait` semaforu azaltır; değer sıfırın altına düşecekse süreç waiting durumuna alınır. `wait` bir sistem çağrısıdır.
  - `signal` semaforu artırır ve bekleyen süreci ready durumuna taşır.
  - İkili (binary) semafor 0 ve 1 değerlerini alır, mutex kilidi olarak kullanılır ve 1 ile başlatılmalıdır.
  - Sayan (counting) semafor bir kaynağın birden fazla kopyasını yönetmek içindir (örnek: 5 yazıcı için 5 ile başlatılır). Kritik bölgeyi korumak için kullanılamaz.
- Semaforların yanlış kullanımı
  - Kilitlenme (deadlock): `S` ve `Q` ikisi de 1 ile başlatılmış; P0 `wait(S); wait(Q);`, P1 `wait(Q); wait(S);` yaparsa ikisi de birbirini bekler.
  - Açlık (starvation): sürecin belirsiz süre bloke kalması.
  - Öncelik terslemesi (priority inversion, ekrandan, 01:50:00): kilidi tutan düşük öncelikli süreç, yüksek öncelikliler yüzünden CPU alamaz ve kilidi bırakamaz. Çözüm öncelik kalıtımı (priority inheritance).

## Hocanın Özellikle Vurguladığı Kısımlar

- Karşılıklı dışlama çok önemlidir
  - "Kapı kapalıysa açık değildir, açıksa kapalı değildir." Kritik bölgede ya 0 ya 1 süreç olur.
- İşletim sisteminde tek bir büyük kritik bölge yoktur
  - Ortak alan paylaşan her süreç grubu için ayrı bir kritik bölge vardır; sayısı sabit değildir.
- Preemptive ve non-preemptive çekirdek ayrımı iyi bilinmeli
  - Yarış durumunun çekirdek içinde oluşup oluşmayacağı bu ayrıma bağlıdır.
- Peterson çözümünün neden iki süreçle sınırlı olduğu
  - Üç ve daha fazla süreçte kontrol edilen bayraklar arka planda değişebilir; her kesintide en baştan başlamak sonu gelmeyen bir döngüdür.
- Kilit ve semafor başlangıç değerleri
  - Test-and-set/CAS kilidi 0 ile, mutex olarak kullanılan ikili semafor 1 ile başlatılmalıdır; aksi halde kimse kritik bölgeye giremez.
- Spin lock'un yeri
  - Yalnız çok işlemcili sistemde ve kritik bölge çok kısa olduğunda (mikrosaniye düzeyi) mantıklıdır. Modern işletim sistemleri (Windows, Linux, macOS) kontrollü olarak kullanır.

## Kısa Tekrar Notları

- Yarış durumu: sonuç süreçlerin iç içe geçme sırasına bağlı. `counter++` ve `counter--` aynı anda çalışınca 5 yerine 4 ya da 6 çıkabilir.
- RMW: oku, yazmaçta değiştir, yaz. Arada kesme gelebilir.
- Kritik bölge yapısı: entry section, critical section, exit section, remainder section.
- Üç şart: mutual exclusion, progress, bounded waiting.
- Kesmeleri kapatmak genel amaçlı işletim sisteminde çözüm değildir; yalnız tek amaçlı mikrodenetleyici kodunda kullanılır.
- Peterson: `flag[i]`, `turn`; iki süreç için çalışır, ölçeklenmez.
- Atomik komutlar: `test_and_set`, `compare_and_swap`, x86 `XCHG`.
- Busy waiting işlemciyi boşa harcar; çok işlemcide kısa bekleme için spin lock.
- Semafor: `wait` (P) azaltır, gerekirse bloke eder; `signal` (V) artırır, bekleyeni uyandırır.
- İkili semafor = mutex, 1 ile başlatılır. Sayan semafor kaynak kopyası sayar.
- Yanlış sıra `wait` kullanımı kilitlenmeye yol açar. Öncelik kalıtımı düşük öncelikli kilit sahibinin önceliğini geçici olarak yükseltir.

## Detaylı Açıklamalar

- **Yarış durumu örneği.** Bir süreç `counter` değişkenini artırır, diğeri azaltır. Her iki işlem de oku-değiştir-yaz adımlarına bölünür. Başlangıçta `counter = 5` olsun. Birinci süreç değeri yazmacına alır ve kesilir; ikinci süreç de değeri kendi yazmacına alır. İkisi de değeri 5 bilir. Biri 6, diğeri 4 hesaplar; hangisi en son yazarsa sonuç odur. Hiç kesinti olmasaydı ve süreçler art arda çalışsaydı sonuç 5 olurdu. Slayttaki sırada üretici `register1 = 6` hesaplar, tüketici `register2 = 4` hesaplar; önce üretici 6, sonra tüketici 4 yazar ve sonuç 4 olur (ekrandan, 00:35:00). Bütün iç içe geçme sıraları denendiğinde olası sonuçlar 4, 5 ve 6'dır (ajan tarafından python ile kontrol edildi). Hoca "yarış" adını şöyle açıklar: işlemci bir sürecin komutlarını diğerinden daha yavaş işletmez, şartlar eşittir; bu yüzden hangi sürecin önde gideceği her çalıştırmada değişebilir.
- **Kritik bölge çözümünün yeri.** Süreç kesmelerden dolayı fiziksel olarak kesilebilir; amaç, kritik bölgedeki işin mantıksal olarak bölünmemiş gibi yürümesidir. Giriş bölümü bir süreç kritik bölgeye girdiği anda diğerlerinin girişini engeller; çıkış bölümü girişi başkalarına açar.
- **Preemptive çekirdek.** Süreç sistem çağrısı yaptığında çekirdek kipinde, o sürece hizmet eden çekirdek kodu çalışır. Bu kod kesilebiliyorsa çekirdek içindeki ortak veriler için de yarış durumu oluşabilir. Non-preemptive çekirdekte çekirdek kodu ancak iş bittiğinde, G/Ç başlatılıp süreç bloke olduğunda ya da süreç CPU'yu kendisi bıraktığında kesilir.
- **Peterson çözümü.** Slayttaki kod (ekrandan, 01:00:00):

  ```c
  do {
      flag[i] = true;
      turn = j;
      while (flag[j] && turn == j);
          /* critical section */
      flag[i] = false;
          /* remainder section */
  } while (true);
  ```

  Her süreç önce girmek istediğini bildirir, sonra sırayı karşı tarafa verir. Karşı taraf da girmek istiyorsa ve sıra ondaysa bekler. Karşı taraf çıkarken kendi bayrağını `false` yapınca `while` koşulu bozulur ve bekleyen süreç girer. Üç ve daha fazla süreçte `flag[j] && flag[k] && ...` gibi bir koşul kontrol edilirken kesinti olursa daha önce kontrol edilmiş bir bayrak değişmiş olabilir; döngüye en baştan başlamak da sonu gelmeyen bir çözümdür. İki süreçte ise kesintiden sonra ya diğer süreç ya da süreç kendisi çalışır; aradaki ilgisiz süreçler bu değişkenlere dokunmaz.
- **Atomik komutların gerekçesi.** 8086'da test-and-set dört komutla (bellekten `AX`'e taşı, karşılaştır ve koşullu atla, `AX`'i artır, belleğe yaz) yazılabilir; ama her komut arasında kesme kontrol edildiği için araya kesme girebilir. Test-and-set bu adımları tek kesilemez komutta toplar. `XCHG` yazmaçtaki değerle bellekteki değeri tek komutta değiştirir: `AX`'e 1 koyup `XCHG` yapılır ve `AX` 0 ise kilit açıktı, süreç girdi ve kilit artık 1'dir ("kapı açıktı, girdim, arkamdan kilitledim").
- **Kilit kullanımı.** Test-and-set ile (`lock` paylaşılan Boolean, `false` ile başlar): `while (test_and_set(&lock));` döngüsünden çıkan süreç kritik bölgeye girer, çıkarken `lock = false` yapar (ekrandan, 01:10:00). Compare-and-swap ile (`lock` paylaşılan tamsayı, 0 ile başlar): `while (compare_and_swap(&lock, 0, 1) != 0);`, çıkışta `lock = 0` (ekrandan, 01:15:00). Aynı adrese birden fazla işlemci aynı anda erişmek isterse hangisinin önce erişeceğine donanım karar verir.
- **Busy waiting maliyeti.** Yedi süreçten biri kilidi almış, altısı round-robin ile 4'er birimlik dilimlerde yalnız kilidi deniyor olsun. Kilidi tutan süreç ancak $6 \times 4 = 24$ birim sonra çalışabilir. Tek işlemcide bekleyen süreç CPU'dayken kilidi tutan süreç zaten ilerleyemez. Doğru yol bekleyeni waiting durumuna almaktır; ama waiting, ready, running geçişlerinin de bir maliyeti vardır. Bu yüzden çok işlemcide kısa kritik bölgeler için spin lock tercih edilir.
- **Semafor.** Demiryolu köprüsünde tek hat vardır; karşıdan tren gelip gelmediği bayrağın rengiyle (kırmızı/yeşil) anlaşılır. Dijkstra bu fikri donanımın atomik komutları üzerine kurar. P ve V Felemenkçe "test etmek" ve "artırmak" kelimelerinden gelir; POSIX'te `wait` ve `signal` denir. `wait`, kilit değişkenini atomik komutla dener; değer uygunsa süreç devam eder, değilse waiting durumuna alınır. `signal` çağrıldığında işletim sistemi o semafor için bekleyen süreçleri ready durumuna alır; zamanlayıcı da normal işleyişle birini seçer.
- **İkili ve sayan semafor.** Sayan semaforun değeri 2 ise iki süreç azaltıp aynı anda içeri girebilir; bu yüzden kritik bölgeyi korumaz. Kaynak kopyalarını yönetmek içindir: 5 yazıcı için semafor 5 ile başlatılır, altıncı istekçi bir kullanıcı `signal` yapana kadar bekler. İkili semafor 0 ile başlatılırsa `wait` yapan herkes waiting durumuna gider ve kimse `signal` yapmadığı için çıkamaz.
- **Kilitlenme örneği (ekrandan, 01:50:00).** P0: `wait(S); wait(Q); ... signal(S); signal(Q);` P1: `wait(Q); wait(S); ... signal(Q); signal(S);` Ayrı ayrı çalışınca sorun yoktur. İç içe çalışınca: P0 `wait(S)` ile S'yi 0 yapar, kesilir; P1 `wait(Q)` ile Q'yu 0 yapar; P0 `wait(Q)` ile bloke olur; P1 `wait(S)` ile bloke olur. P0'ı yalnız P1, P1'i yalnız P0 uyandırabilir; ikisi de sonsuza kadar bekler. Hoca bunu yanlış iç içe parantezlere benzetir.
- **Öncelik kalıtımı.** Düşük öncelikli bir süreç kilidi almış, sonra gelen bütün süreçler daha yüksek öncelikli ve zamanlama preemptive öncelikli olsun. Kilit sahibi CPU alamaz, kilidi bırakamaz, yüksek öncelikli süreçler kuyrukta birikir. Çözümde kilit sahibinin önceliği geçici olarak bekleyenlerin en yüksek önceliğine çıkarılır; kilidi bırakınca eski önceliğine döner. Önceki haftadaki yaşlandırma (aging) yöntemine benzer bir fikirdir.
- **Ders sonrası notlar.**
  - Hoca `flag[i]` için "süreç kritik bölgede" dedi; slayttaki kodda `flag[i]` sürecin kritik bölgeye girmeye hazır olduğunu (girmek istediğini) gösterir.
  - Hoca yarış örneğinde "altı mı doğru, beş mi doğru" dedi; kastettiği büyük olasılıkla 6 ile 4'tür (slaytta iki yazmaç 6 ve 4).
  - Hoca compare-and-swap'in Intel karşılığını "exchange" diye andı. Büyük olasılıkla x86'da compare-and-swap karşılığı `CMPXCHG`, `XCHG` ise karşılaştırmasız değiş tokuştur.
  - Hoca `signal` çağrısında bekleyen süreçlerin tamamının ready durumuna alındığını söyledi. Ders kitabındaki tanımda büyük olasılıkla `signal` bekleme kuyruğundan yalnız bir süreci uyandırır.
  - Hoca öncelik kalıtımında semafor kuyruğunda bekleyenlerin de önceliğinin yükseltildiğini söyledi. Protokolde büyük olasılıkla yalnız kilidi tutan düşük öncelikli sürecin önceliği, bekleyenlerin en yüksek önceliğine geçici olarak çıkarılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
