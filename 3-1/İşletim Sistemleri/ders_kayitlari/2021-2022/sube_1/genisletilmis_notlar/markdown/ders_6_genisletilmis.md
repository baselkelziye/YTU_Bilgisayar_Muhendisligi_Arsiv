# Ders 6 Genişletilmiş Notu: Süreç Senkronizasyonu: Yarış Durumu, Kritik Bölge, Peterson Çözümü, Mutex ve Semafor

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün Yol Haritası
- 2. Eş Zamanlılık ve Paylaşılan Veri
- 3. Üretici-Tüketici Problemi ve counter Değişkeni
- 4. Kesme Ne Zaman Servis Edilir?
- 5. Yarış Durumu
- 6. Kritik Bölge Problemi
- 7. İşletim Sistemi Çekirdeğinde Kritik Bölge
- 8. Peterson Çözümü
- 9. Senkronizasyon Donanımı
- 10. Mutex Kilidi ve Spinlock
- 11. Semafor
- 12. Spinlock mı, Bekleme Kuyruğu mu?
- 13. İkili ve Sayan Semafor
- 14. Kilitlenme, Açlık ve Öncelik Terslenmesi
- 15. Klasik Problemler: Sınırlı Tampon
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölümün Yol Haritası

Ders çevrim içi yapıldı ve asıl anlatım yaklaşık 00:09:04'te başladı. Kullanılan slaytlar Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* (9. baskı) kitabının 5. bölümü "Process Synchronization" slaytlarıdır (ekrandan, 00:05:00).

Bölümün içeriği slaytta şöyle listelenir (ekrandan, 00:10:00):

- Background
- The Critical-Section Problem
- Peterson's Solution
- Synchronization Hardware
- Mutex Locks
- Semaphores
- Classic Problems of Synchronization
- Monitors
- Synchronization Examples
- Alternative Approaches

Hoca planı şöyle özetledi: önce paylaşılan veri üzerinde çalışılan "kritik" yer tanımlanacak, yani kritik bölge problemi tarif edilecek. Sonra çözümlere geçilecek: Peterson'ın yazılımsal çözümü, donanım düzeyinde sağlanan senkronizasyon mekanizmaları, ardından işletim sisteminin sunduğu mutex kilidi, semafor ve daha üst düzeyde monitör.

Donanım desteği varken işletim sisteminin neden ayrıca destek verdiğini hoca kullanım kolaylığı ve kaynak yönetimiyle açıkladı. Birden fazla araç sunulmasının nedeni ise her birinin kendine göre artıları ve eksileri olmasıdır; hangisini ne zaman kullanacağınız bu yüzden önemlidir.

Senkronizasyon problemleri kalıplaştırılabilir. Örneğin bir web sunucusunda gelen istekleri karşılayıp başka bir iş parçacığına aktaran ana iş parçacığı üretici (producer), isteği işleyip cevabı üreten iş parçacığı ise tüketici (consumer) olarak düşünülebilir. Bir sürecin işini yapabilmesi için aynı anda hem bir bellek alanına hem bir aygıta erişmesi gerekiyorsa, bu durum yemek yiyen filozoflar (dining philosophers) problemi gibi bir metafora çevrilebilir. Klasik senkronizasyon problemleri, bilgisayar sisteminde karşılaşılan durumların bu tür metaforlarla ifade edilmiş hâlidir; bunlara çözüm üretebilen, sistemde karşılaştığı her duruma da çözüm üretebilir.

## 2. Eş Zamanlılık ve Paylaşılan Veri

Hoca, bilgisayar sistemlerinin gelişimini hatırlattı: önce tek kullanıcı ve tek program vardı; sonra çoklu programlama (multiprogramming), ardından birden fazla kullanıcı ve zaman paylaşımlı (time-shared) sistemler geldi. Zaman paylaşımında süreçler arasında hızlı geçiş yapılarak hepsi "sanki aynı anda çalışıyormuş gibi" görünür. Hoca "sanki" ve "-mış gibi" sözlerine dikkat çekti: bu eş zamanlılıktır (concurrency), paralellik değildir. Çok çekirdekli ve çok işlemcili sistemlerde ise gerçek paralel çalışma vardır.

Seri çalışan bir programda hata ayıklamak nispeten kolaydır; eş zamanlı bir sistemde işler karışır. Bu derste bu karışıklığın nereden geldiği konuşuldu.

Süreçler birbirinden tamamen bağımsız olabilir ya da birbiriyle ilişkili olabilir. Süreçler arası iletişimde paylaşımlı bellek (shared memory), iş parçacıklarında ise aynı sürecin iş parçacıklarının kod ve veri alanını paylaşması konuşulmuştu. Bu ortak alanlara düzgün erişim uygulamanın, yani sürecin ya da iş parçacığının sorumluluğundadır. İşletim sistemi bunun için her türlü imkânı sağlar, ama onları doğru kullanmak programcıya kalır.

Ortak bir alanda bir süreç yazıyor, diğeri yalnız okuyorsa sorun görece azdır (hocanın deyişiyle "aslında hâlâ sıkıntı var da belli açılardan yok"). İkisi birden hem okuyup hem yazıyorsa sorun çok büyüktür. Bu yüzden orada yapılan işlem kritiktir.

Slayttaki arka plan maddeleri (ekrandan, 00:20:00):

- Süreçler eş zamanlı çalışabilir; herhangi bir anda kesilebilir ve çalışmalarını kısmen tamamlamış olabilirler.
- Paylaşılan veriye eş zamanlı erişim veri tutarsızlığına yol açabilir.
- Veri tutarlılığını korumak, işbirlikçi süreçlerin düzenli çalışmasını sağlayan mekanizmalar gerektirir.

Hoca neden süreçler arasında geçiş yaptığımızı da hatırlattı: sistemin ilerlemesini ve duyarlı (responsive) olmasını sağlamak için. Bilgisayarda açık dört programdan birinin bembeyaz donmuş durması, tıklamaya tepki vermemesi istenmez. Her birini ilerletmek için işlemci süreçler arasında dönüşümlü kullanılır; bunun için süreçler kesilir (preempt edilir), kenara alınır, başkasına geçilir. Böylece bir sürecin çalışması herhangi bir anda kesilebilir. Hoca burada şu soruyu "kafanızda yankılansın" diye bıraktı: çalışma tam olarak ne zaman, ne için ve nasıl kesiliyor? (Cevabı 4. bölümde.)

## 3. Üretici-Tüketici Problemi ve counter Değişkeni

Önceki bölümlerde kitabın verdiği üretici-tüketici örneğinde üretici ürettiği öğeyi `BUFFER_SIZE` boyutlu tampona yazıp kendi indisini (`in`) artırıyor, tüketici de tampondan öğeyi alıp kendi indisini (`out`) artırıyordu. Hoca bu yapının bir eksiği olduğunu hatırlattı (bir grupta bir öğrenci bunu doğru söylemişti): tampon 10 elemanlık tanımlansa bile en fazla 9 öğe tutulabiliyordu. Çünkü tamponun dolu mu boş mu olduğunu anlamak için yalnız `in` ve `out`'a bakılıyordu.

Bu sorun basit bir hareketle çözülür: tampondaki öğe sayısını tutan ortak bir `counter` değişkeni kullanılır (ekrandan, 00:20:00). Başta `counter = 0`'dır. Üretici bir öğe üretip tampona koyduktan ve indisini ilerlettikten sonra `counter`'ı artırır. Tüketici `counter` sıfırsa (tampon boş) hiçbir şey yapmaz; sıfırdan farklıysa öğeyi çeker, indisini ilerletir ve `counter`'ı azaltır.

Tüketici kodu (ekrandan, 00:25:00):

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

Üretici kodu bunun simetriğidir: tampon doluyken bekler, öğeyi `buffer[in]`'e koyar, `in = (in + 1) % BUFFER_SIZE` yapar ve `counter++` ile sayacı artırır. <!-- BELİRSİZ: Üretici slaytının karesi yok; üretici kodu altyazıdaki anlatıma göre özetlendi. -->

Buraya kadar her şey normal görünür ve gerçekten de üretici ve tüketici tek başlarına çalıştıklarında hiçbir sorun yoktur. Asıl düşünülmesi gereken, ikisinin de herhangi bir anda kesintiye uğrayabilmesidir: `next_consumed = buffer[out]` derken de, `out`'u güncellerken de, `counter`'ı azaltırken de.

## 4. Kesme Ne Zaman Servis Edilir?

Hoca, çalışan sürecin kesintiye uğraması için ne olması gerektiğini sordu. Bir öğrenci "kesme (interrupt)" cevabını verdi. Ardından hoca asıl soruyu sordu: kesme oluşur oluşmaz elinizdeki her şeyi bırakıp kesme servis yordamına mı koşarsınız?

Hoca bunu bir benzetmeyle açtı: kâğıda bir şey yazarken, tam bir kelimenin ortasındayken biri sizi dürtüyor. Hemen bırakıp ona mı dönersiniz, yoksa kelimeyi bitirip mi?

Cevap komut yaşam döngüsündedir. Bir komut için üç genel adım vardır: getir (fetch), çöz (decode), çalıştır (execute). Hoca, bir öğrencinin "fetch, execute, decode" sıralamasını düzeltti: çözmeden çalıştıramazsınız, doğru sıra fetch-decode-execute'tur. Komut bellekten getirilir, ne yaptığı çözülür, sonra çalıştırılır. Bu adımların herhangi birinde kesme oluşursa CPU önce komutu tamamlar; komut tamamlandıktan sonra kesme olup olmadığını kontrol eder. Kesmeyi fark eden süreç değil, CPU'dur: komutu bitirir, kesmeye dallanır, servis yordamını çalıştırır ve sonunda belki başka bir süreci çalıştırmaya karar verir.

Önemli olan şudur: kodda tek satır olarak görülen bir ifade çoğu zaman birden çok makine komutuna karşılık gelir. Kesme bu komutların arasına girebilir.

## 5. Yarış Durumu

### 5.1 counter++ ve counter-- makine düzeyinde

Slayttaki gösterim (ekrandan, 00:30:00):

```text
counter++ could be implemented as
    register1 = counter
    register1 = register1 + 1
    counter = register1

counter-- could be implemented as
    register2 = counter
    register2 = register2 - 1
    counter = register2
```

Yani `counter` bellekten yazmaca yüklenir (load), üzerinde artırma ya da azaltma yapılır (add), sonra yazmaçtaki değer `counter`'ın bellek adresine geri yazılır (store). Her biri üç ayrı komuttur ve bu komutların herhangi birinin arasında kesme olabilir.

Hoca slayttaki `register1` ve `register2` ayrımına da açıklık getirdi: bu iki işlem iki ayrı süreç tarafından çalıştırılır ve büyük olasılıkla ikisi de aynı yazmacı (akümülatör) kullanır. Fark etmez, çünkü bir süreç kesilip kenara alındığında yazmaç kümesi kaydedilir, diğer süreç kendi değerleriyle çalışır. Slaytta farklı adlar yalnız kafa karışmasın diye kullanılmıştır.

### 5.2 Örnek iç içe çalışma

Başlangıçta `count = 5` iken şu sıra düşünülür (ekrandan, 00:30:00):

| Adım | Süreç | İşlem | Sonuç |
|---|---|---|---|
| S0 | üretici | `register1 = counter` | register1 = 5 |
| S1 | üretici | `register1 = register1 + 1` | register1 = 6 |
| S2 | tüketici | `register2 = counter` | register2 = 5 |
| S3 | tüketici | `register2 = register2 - 1` | register2 = 4 |
| S4 | üretici | `counter = register1` | counter = 6 |
| S5 | tüketici | `counter = register2` | counter = 4 |

Hocanın anlatımıyla: üretici `counter`'ı çekti, yazmacında 6 yaptı; tam o sırada kesme oldu ve kenara alındı. Tüketici çalıştı; birinci sürecin yazmacında değer 6 olmasına rağmen bellekten haliyle 5'i çekti, 4 yaptı. Tam saklayacakken bir kesme daha oldu. Üretici kaldığı yerden devam edip bellekteki değeri 6 yaptı, sonra tüketici 4 yaptı.

Peki doğru sonuç 4 mü, 6 mı? Hiçbiri. Sayı 5 iken bir öğe konup bir öğe alındıysa doğru değer yine 5'tir. Bu iç içe geçişte 4 çıkar; S4 ile S5'in sırası değişseydi 6 çıkardı (python ile kontrol edildi: bu sırada 4, ters sırada 6, seri çalışmada 5).

Hoca bunu futbol maçına benzetti: aynı iki takım aynı kadrolarla arka arkaya maç yapar; birinde rüzgârdan gol olur, birinde yağmurda kalecinin ayağı takılır. Biri 1-0, biri 3-0, biri beraberlik biter. Süreçler de ayrı ayrı çalıştıklarında hep aynı sonucu üretir, ama çalışma sırasına bağlı olarak farklı sonuçlar ortaya çıkar. Bu duruma **yarış durumu (race condition)** denir.

> **Hocanın vurgusu:** Yarış durumu bizim için problemli bir durumdur. Onu engellemek, yarış durumuna yol açabilecek kodun kritik bölgelerinin düzgün çalıştırılmasını sağlamak demektir.

## 6. Kritik Bölge Problemi

### 6.1 Tanım ve yapı

Kodun yarış durumuna açık parçasına **kritik bölge (critical section)** denir. Kritik bölgenin programcının istediği, uygulamanın tasarım amacına uygun biçimde çalışmasını sağlamak kritik bölge problemini çözmek demektir. Kritik bölge problemi aslında kritik bölgenin nasıl çalıştırılacağına dair bir protokol oluşturmaktır.

> **Hocanın vurgusu:** Bu protokolü programcı oluşturur. Protokolü kurmak için gereken araçları ve yapıları üreten ve sunan ise işletim sistemidir. Bunu birbirine karıştırmayın.

Kritik bölge hem uygulama programında hem işletim sisteminin içinde olabilir. İşletim sistemindeki kısım, çekirdeğin kesintili olup olmayacağı gibi tasarım kararlarıyla ilgilidir (7. bölüm). Uygulama tarafında ise her şey programcının kontrolündedir.

Bir çözümün genel yapısında her süreç şu bölgelerden oluşur:

- **Giriş bölgesi (entry section):** Kritik bölgeye girmek için yapılanlar.
- **Kritik bölge (critical section):** Giriş ile çıkış arasındaki her şey.
- **Çıkış bölgesi (exit section):** Kritik bölgeden çıkarken yapılanlar.
- **Kalan bölge (remainder section):** Kodun geri kalanı.

Giriş bölgesinde bazen bir kilitten (lock), bir mutex'ten, bir semafordan ya da birden fazlasından yararlanılır; çıkışta da yine aynı araçlar üzerinde işlem yapılır. Gösterimlerde kritik bölgenin içi genellikle boş bırakılır, çünkü önemli olan içeride yapılan iş değil, girerken ve çıkarken yapılanlardır. Genel gösterimde yapı bir sonsuz döngü içindedir; bu sürekliliği gösterir: süreç her seferinde işe başlar, ortak veriye erişip değişiklik yapar, çıkar ve tekrar eder.

### 6.2 Çözümün şartları

Slayttaki üç şart (ekrandan, 00:35:00):

1. **Karşılıklı dışlama (mutual exclusion):** $P_i$ süreci kritik bölgesinde çalışıyorsa başka hiçbir süreç kendi kritik bölgesinde çalışamaz.
2. **İlerleme (progress):** Kritik bölgesinde çalışan süreç yoksa ve kritik bölgesine girmek isteyen süreçler varsa, sıradaki girecek sürecin seçimi süresiz ertelenemez.
3. **Sınırlı bekleme (bounded waiting):** Bir süreç kritik bölgesine girme isteği yaptıktan sonra ve bu istek karşılanmadan önce, diğer süreçlerin kendi kritik bölgelerine girmesine izin verilen sayının bir sınırı olmalıdır.
   - Her sürecin sıfırdan büyük bir hızla çalıştığı varsayılır.
   - $n$ sürecin göreli hızı (relative speed) hakkında hiçbir varsayım yapılmaz.

Hoca bu şartları tek kişilik bir tuvalet benzetmesiyle anlattı. Kapıda girmeye çalışan on kişi vardır; on kişinin birden girmesi beklenmez, her seferinde biri girer ve o çıkana kadar diğerleri bekler: bu karşılıklı dışlamadır. N süreç aynı kritik bölgeye sahipse, birden fazlasının aynı anda içeride olması istenmez; birbirlerini dışlamaları gerekir.

Tuvalet boşken önünde kuyruk bekletmek mantıklı ya da verimli değildir; kimse içeride değilse ve girmek isteyen varsa ilerlemeye izin verilmelidir: bu ilerleme şartıdır.

Kuyruk doğası gereği geliş sırasıyla oluşur ve herkesin belli bir süre sonra gireceği düşünülür. Kuyruk önceliğe göre ya da "güçlü olan öne geçer" mantığıyla kurulursa, durumu acil olmayan ya da en güçsüz olan kişi bir türlü giremeyebilir. İşletim sistemi açısından bu **açlık (starvation)** demektir: süreç ilerlemek istiyor ama öncelik yüzünden kritik bölgeye girme şansı verilmiyor, kaynağı kullanamıyor. Buna da çözüm üretilmelidir; öncelik tabanlı yapılarda öncelik kalıtımı (priority inheritance) gibi yöntemler ileride konuşulacak (bkz. 14. bölümdeki ders sonrası not).

## 7. İşletim Sistemi Çekirdeğinde Kritik Bölge

Herhangi bir anda çekirdek kipinde (kernel mode) çalışan birden fazla süreç olabilir ve bunlar kendi aralarında yarış durumlarına yol açabilir. Hocanın örneği: çekirdekte mutlaka bütün açık dosyaların listesinin tutulduğu bir veri yapısı vardır. Bir süreç dosya açtığında bu listenin değiştirilmesi gerekir. İstek iki farklı süreçten aynı anda gelirse liste yapısı bozulabilir; bu yarış durumunu önleyecek bir yapı gerekir.

Yarış durumunun oluşup oluşmayacağını belirleyen noktalardan biri çekirdeğin çalışma mantığıdır. Slayttaki iki yaklaşım (ekrandan, 00:40:00):

- **Kesintili çekirdek (preemptive kernel):** Çekirdek kipinde çalışan sürecin kesilmesine izin verir. Bu durumda "başımız beladadır": 5. bölümde anlatılan durum çekirdekte de yaşanabilir ve çözülmesi gerekir.
- **Kesintisiz çekirdek (non-preemptive kernel):** Süreç çekirdek kipinden çıkana, bloklanana ya da CPU'yu kendiliğinden bırakana kadar çalışır. Çekirdek kipinde yarış durumundan büyük ölçüde arınmıştır.

Karşılaştırınca kesintili çekirdek kesinlikle çok daha duyarlıdır (responsive) ve gerçek zamanlı programlama için daha uygundur. Ama özellikle simetrik çok işlemcili (SMP) sistemlerde, kesmenin olduğu kısımlarda oluşabilecek yarış durumları kontrol edilmeli ve bunun için mekanizmalar üretilmelidir.

## 8. Peterson Çözümü

### 8.1 Algoritma

Peterson'ın çözümü yazılım temellidir; bu güzel yanıdır. İki sürecin paylaştığı iki değişken vardır:

- `turn`: sıranın kimde olduğunu gösterir.
- `flag[]`: bir sürecin kritik bölgeye girmeye hazır olup olmadığını gösterir. Süreç girmeye hazırsa kendi bayrağını kaldırır.

Süreçlere $i$ ve $j$ denir; $P_i$ $i$'inci, $P_j$ $j$'inci süreçtir. $P_i$ için algoritma (ekrandan, 00:45:00):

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

Slayttaki ilk gri kutu giriş bölgesidir. Süreç kendi bayrağını `true` yapar. Sırayı ise kendine değil karşı tarafa verir; hocanın deyişiyle "bildiğin nezaket gösteriyor": sıra onun olsun. Sonra karşı tarafın bayrağı kalkıksa ve sıra ondaysa (sırayı zaten ona vermiştir) `while` döngüsünde döner durur; önce o girer. Karşı süreç kritik bölgesini bitirince çıkış bölgesinde `flag[j] = false` yapar ("işimi bitirdim, çıkıyorum"). O anda $P_i$'nin `while` koşulu yanlış olur ve $P_i$ kritik bölgesine girer. Aynısı $P_j$ için de geçerlidir.

### 8.2 Sınırı

Algoritma bakınca "fıstık gibi" çalışıyor görünür. Hoca sınırını sordu: bu yapı kaç sürece uyarlanabilir, on süreç kendi aralarında kullanabilir mi?

İkiden fazla süreç olduğunda `while` içinde $j$, $k$, $l$, $m$... bütün bayrakları kontrol etmek gerekir. Nerede kesileceğinizi bilmezsiniz: bir bayrağı kontrol edip kesilirsiniz, diğerini kontrol ederken yarıda kalırsınız, geri geldiğinizde ilk bayrağın değeri değişmiştir; siz onu `true` görmüşsünüzdür ama aslında `false` olmuştur. Bu yönetilebilecek bir şey değildir ve `turn`'ün nasıl yönetileceği de ayrı bir sorundur.

> **Hocanın vurgusu:** Peterson çözümü güzel bir çözümdür ama yalnız ve yalnız iki süreç arasında kullanılabilir.

SMP yapılarında da Peterson çözümünü uygulamak kolay değildir. Bu yüzden başka çözümler gerekir ve bunlar donanımdan gelir.

> **Ek bilgi (derste anlatılmadı):** Modern işlemciler ve derleyiciler performans için bağımsız görünen bellek okuma ve yazmalarının sırasını değiştirebilir. Peterson çözümü bu sıranın korunmasına dayandığı için, bellek bariyeri (memory barrier) kullanılmadan modern mimarilerde doğru çalışması büyük olasılıkla garanti edilmez.

## 9. Senkronizasyon Donanımı

### 9.1 Kilitleme fikri ve kesmeleri kapatma

Slayttaki maddeler (ekrandan, 00:50:00):

- Birçok sistem kritik bölge kodunu gerçeklemek için donanım desteği sağlar.
- Aşağıdaki bütün çözümler kilitleme (locking) fikrine dayanır: kritik bölgeler kilitlerle korunur.
- Tek işlemcili sistemlerde kesmeler kapatılabilir: çalışan kod kesilmeden çalışır. Çok işlemcili sistemlerde genellikle çok verimsizdir; bunu kullanan işletim sistemleri iyi ölçeklenmez.
- Modern makineler özel atomik donanım komutları sağlar. Atomik = kesilemez (non-interruptible). Ya bir bellek sözcüğünü test edip değer atar ya da iki bellek sözcüğünün içeriğini değiş-tokuş eder.

Hoca kilit fikrini kapı benzetmesiyle anlattı: bir kilit ve bir anahtar verilir. Anahtarı alan kapıyı açar, girer, içeriden kilitler; çıkarken açar, anahtarı kapının üstüne bırakır; sıradaki de aynısını yapar.

Kesmeler komut bittikten sonra kontrol edildiğine göre, kritik bölgedeki işlemin kesilmeden devam etmesini istiyorsak en basit çözüm kesmeleri kapatmaktır (disable). Tek işlemcide kesmeyi kapatınca komutlar çalışmaya devam eder, kimse bölmez. Hoca sıkıntının ne olduğunu sordu. Bir öğrenci, gerçekten müdahale edilmesi gereken bir hata durumunda bu kez müdahale edilemeyeceğini söyledi; hoca bunu "aslında işletim sistemini de devreden çıkarmış oluyorsun" diye tamamladı.

> **Hocanın vurgusu:** İşletim sistemi kesme güdümlüdür (operating system is interrupt driven). Kesme olmadan bir şey yapamaz; her şey kesmeler üzerinden yürür. Bir uygulamanın kesmeleri kapatması mantıklı değildir.

Kesmeleri kapatmanın hayatı kolaylaştırdığı yerler de vardır: mikrodenetleyiciler. Orada genellikle doğrudan donanım üzerine (bare metal) kod yazılır, kırk tane süreç yoktur, tek bir program çalışır; yarışacak başka bir şey yoktur. Bir PC'de ise farklı kullanıcılara ya da aynı kullanıcıya ait, farklı amaçlara hizmet eden, farklı kişilerin yazdığı birçok süreç vardır; ortalık mutlaka karışır.

SMP sistemlerde ayrı bir sıkıntı vardır: kesmeleri kapatma isteği işlemcilerden birinden gelir ve diğer işlemcilere, diğer çekirdeklere iletilmesi gerekir. Bu bir gecikme demektir ve gecikme herkesin ve her şeyin gecikmesi demektir.

### 9.2 Atomik komutlar

Bunun yerine Intel, RISC mimarileri, PowerPC ve ana bilgisayarlar (mainframe) dahil bütün modern sistemlerde aşağı yukarı atomik komutlar vardır. Normalde her komuttan sonra kesme kontrolü yapılır; atomik komut ise normalde birden fazla komutla yapılması gereken bir işi tek komutla, bölünmeden yapar. Farklı platformların farklı komutları vardır; genel olarak `test_and_set` ve `compare_and_swap` diye adlandırılabilir. Hoca Intel mimarisinde bunun bir değiş-tokuş (exchange) komutu olarak geçtiğini söyledi.

Donanımın sağladığı bu yapıların hepsi bir kilittir. Kritik bölgeye bakış şöyle olur: kilidi ele geçir, kritik bölgeyi çalıştır, sonra kilidi serbest bırak ki başkaları da kullanabilsin.

> **Ek bilgi (derste anlatılmadı):** x86'da `XCHG` komutu bir bellek işleneniyle kullanıldığında işlemci tarafından kendiliğinden kilitli (atomik) yürütülür. `compare_and_swap` işlevinin x86 karşılığı büyük olasılıkla `LOCK CMPXCHG` komutudur.

### 9.3 test_and_set

Slayttaki tanım (ekrandan, 00:55:00):

```c
boolean test_and_set (boolean *target)
{
    boolean rv = *target;
    *target = TRUE;
    return rv;
}
```

1. Atomik olarak çalışır.
2. Verilen parametrenin özgün değerini döndürür.
3. Verilen parametrenin yeni değerini "TRUE" yapar.

Hoca bunun komutun kendisi değil, C ile yapılmış soyut bir gösterimi olduğunu belirtti. Parametre olarak verilen adresteki değer alınır, ilk değer olarak döndürülür ve o adresteki değer `true` yapılır. Böylece kilidi kurup kuramadığınızı bilirsiniz. Güzel yanı, özellikle çok işlemcili sistemlerde farklı işlemcilerde aynı anda çalıştırılsa bile işlerin sıralı gerçekleşmesidir.

Kullanımında `lock` adlı bir değişken başta `false` yapılır. Süreç `test_and_set(&lock)` `true` döndürdüğü sürece döngüde döner; `false` döndürünce kritik bölgeye girer. <!-- BELİRSİZ: Kullanım slaytının karesi yok; çıkışta lock = false yapılması altyazıda açıkça geçmiyor. -->

### 9.4 compare_and_swap

`compare_and_swap` de atomik bir yapıdır ve soyut gösterimde üç parametre alır: bellek bölgesi, beklenen (expected) değer ve yeni değer. Bellek bölgesindeki değer beklenen değere eşitse yeni değer yazılır. Kullanımda kilit 0 ile başlatılır; süreç onu 0'dan 1'e çevirmek ister. Sonuç (eski değer) 0 değilse hiçbir şey yapmaz, döngüde döner; eski değer 0 ise iş yürür, kritik bölgeye girer. Bu da çok işlemcili sistemde bile doğru çalışmayı sağlar. <!-- BELİRSİZ: compare_and_swap slaytının karesi yok; dönüş değeri ayrıntısı altyazıdaki anlatımdan kuruldu. -->

## 10. Mutex Kilidi ve Spinlock

Şimdiye kadarki donanımsal çözümler alt düzeyde kalır. Bu alt düzey çözümleri doğrudan üst düzey uygulama geliştirmeye açmak kolay, rahat ya da güvenli değildir. Bu yüzden işletim sistemi, uygulama geliştiricinin kritik bölge problemini çözebilmesi için mekanizmalar sağlar. Bunların en temeli **mutex kilidi (mutex lock)**dir.

Mutex kilidinde iki işlem vardır: `acquire()` ile kilit alınmaya çalışılır, `release()` ile kilit bırakılır. Altta atomik komutlar kullanılarak gerçeklenir. Slayttaki kod (ekrandan, 01:00:00):

```c
acquire() {
    while (!available)
        ; /* busy wait */
    available = false;
}

release() {
    available = true;
}

do {
    acquire lock
        critical section
    release lock
        remainder section
} while (true);
```

Tek sıkıntısı **meşgul bekleme (busy waiting)**dir. Ele geçirilmek istenen kilit müsait değilse süreç bekler, ama kenara çekilip beklemez; sürekli kontrol eder. Hoca bunu çizgi filmlerde araba yolculuğunda babasını "geldik mi, geldik mi?" diye taciz eden karaktere benzetti. Kilit sürekli bir döngü içinde dönülerek kontrol edildiği için bu yapıya genellikle **spinlock** denir. `acquire` içinde müsait olmadığı sürece döner; süreç faydalı hiçbir iş yapmaz, ama her seferinde kontrol eder ve alabildiği an çıkıp yoluna devam eder. `release`'te çok bir şey yapmasına gerek yoktur; kilit zaten kendisindedir, `available`'ı değiştirip çıkar.

### 10.1 Spinlock nasıl iyileştirilir?

Hoca bu yapının nasıl iyileştirilebileceğini sordu. Bir öğrenci, kilit kontrolünün sürekli değil belli aralıklarla yapılmasını önerdi. Hoca öneriyi beğendi ama bunun sorunu doğrudan çözmediğini, ötelediğini söyledi; öğrenci de bunun "yama" gibi olduğunu kabul etti.

Nedeni şudur: kilidi alan süreç kritik bölgede ne kadar kalacak bilinmez; 5 saniye mi, 15 saniye mi, 1 mikrosaniye mi? Bekleyen süreci örneğin 1 saniye uyutursanız ve kilit 5 saniye tutulursa, kalan 4 saniye boyunca yine sorup durur; 5 saniye boyunca sürekli kontrol etmek yerine daha az CPU harcar. Uyandığında hâlâ doluysa bir saniye daha uyur. Bu bir parça optimizasyondur. Ama kilit 1 milisaniyede bırakıldıysa, süreç gereksiz yere 1 saniye uyumuş olur. İşin ne kadar süreceği bilinmediği için ne kadar uyutulacağı da bilinemez.

Öğrencinin sezgisi doğruydu: süreç işlemciyi boşuna meşgul edeceğine kenara alınmalı, bekleme durumuna (wait state) konmalıdır. Bunu yapmak için semafor vardır.

## 11. Semafor

### 11.1 Tanım

Semafor adı, trenlerin geçişinde kullanılan işaret bayrağından gelir. Yapıyı Dijkstra önermiştir. Dijkstra Hollandalı olduğu için işlemlerin adları Felemenkçedir: biri P ile başlar (wait), biri V ile başlar (signal).

> **Ek bilgi (derste anlatılmadı):** P ve V harflerinin Felemenkçe hangi kelimelerden geldiği kaynaklarda farklı anlatılır; P için büyük olasılıkla *proberen* ("denemek") ya da *passeren*, V için *verhogen* ("artırmak") ya da *vrijgeven* ("serbest bırakmak") verilir. Hoca derste kelimeleri hatırlamadığını belirtti.

Slayttaki tanım (ekrandan, 01:05:00):

- Süreçlerin etkinliklerini senkronize etmeleri için mutex kilitlerinden daha gelişmiş yollar sunan bir senkronizasyon aracıdır.
- Semafor $S$ bir tam sayı değişkendir.
- Yalnız iki bölünmez (atomik) işlemle erişilebilir: `wait()` ve `signal()` (özgün adları `P()` ve `V()`).

```c
wait(S) {
    while (S <= 0)
        ; // busy wait
    S--;
}

signal(S) {
    S++;
}
```

### 11.2 Bekleme kuyruğu ile semafor

Hoca semaforun asıl farkını bekleme kuyruğu üzerinden anlattı. Bir semafor üzerinde `wait` çağrıldığında değeri sıfır ya da negatifse süreç bekletilir. Ama bekletme sürekli kontrol ederek değil, süreci bekleme durumuna (wait state) koyarak yapılır. Bekleme durumundaki sürecin bir gün uyandırılması gerekir: bu semaforu kullanan biri `signal` işlemi yaptığı anda, semaforun kuyruğundaki süreç(ler) hazır (ready) kuyruğuna taşınır. Çünkü onlar yalnız semaforu bekliyordu; semafor müsait olunca zamanlayıcı hangisini seçerse o çalışır.

Hoca, semaforun tipi ikili (binary) ya da sayan (counting) olsun, işin içinde yalnız iki değil üç, beş, on süreç olabileceğini vurguladı; ikili semaforda da beş süreç olabilir. Semafor tipiyle süreç sayısı doğrudan ilişkili değildir.

> **Ders sonrası not:** Hoca `signal` geldiğinde kuyruktaki "herkesin" hazır kuyruğuna taşınması gerektiğini söyledi. Kitaptaki kuyruklu semafor gerçeklemesinde `signal()` büyük olasılıkla bekleme listesinden yalnız bir süreci çıkarıp uyandırır (`wakeup(P)`); semafor değeri birer birer artırıldığı için her `signal` bir bekleyeni serbest bırakır.

Bu yapının güzel yanı, artık meşgul bekleme yapılmamasıdır: işlemci zamanı boşa harcanmadan süreç bekleme kuyruğuna konur.

## 12. Spinlock mı, Bekleme Kuyruğu mu?

Hoca tek işlemcide bunu yapmanın mantıklı olup olmadığını sordu. Bir öğrenci, soru sorulduğuna göre mantıklı olmadığını tahmin etti. Hoca bunun, iki köprü arasında "hangisi daha az kalabalık" diye gidip gelen sürücülerin ikilemine benzeyen bir düşünce olduğunu söyledi; aslında bir sıkıntı yoktur, bunu yapmak istersiniz.

Tek bir işlemciniz varsa onun zamanını "semafor oldu mu, oldu mu?" diye harcamak istemezsiniz; bu yüzden süreci beklemeye koymak doğrudur. Ama beklemeye koymanın bedeli vardır:

- Bağlam değişimi (context switch) yapılır; yapmak zorundayız ama pek istediğimiz bir şey değildir.
- Arka planda semaforlar için liste tutulmalıdır: hangi süreç hangi semaforun listesinde bekliyor. Herhangi bir semafordan `signal` gelince o listedekilerin durumu değiştirilmelidir. Bu bir ek yüktür.

İki fiziksel işlemci olduğunda ise durum değişir. Bir işlemcideki süreç mutex kilidinde döne döne "boşaldı mı?" diye bakarken, diğer işlemcide başka bir süreç çalışmaya devam eder; süreç zamanlamaya devam edebilirsiniz. Dört ya da sekiz işlemci varsa çok daha fazla müsait kaynak vardır. Özellikle kullanılan kilit uzun süre tutulmayacaksa, yani sürecin kritik bölgeye girip çıkması kısaysa, kaynak bir süre kullanılamaz ama kısa sürede müsait olur; bu arada elinizde boşta duran üç ya da yedi kaynak daha vardır. Orada spinlock tercih edilebilir: hem bağlam değişimi yapılmaz, hem kuyruk tutulmaz, ek yük getirecek işler yapılmaz.

> **Hocanın vurgusu:** İkisi de yerine, sisteme ve yapıya göre kullanılabilecek araçlardır. "Madem semafor var, niye mutex kilidi kullanıyoruz?" diye düşünmeyin.

## 13. İkili ve Sayan Semafor

Slayttaki maddeler (ekrandan, 01:10:00):

- **Sayan semafor (counting semaphore):** Tam sayı değeri sınırsız bir aralıkta değişebilir.
- **İkili semafor (binary semaphore):** Tam sayı değeri yalnız 0 ile 1 arasında değişebilir; mutex kilidiyle aynıdır.
- Çeşitli senkronizasyon problemlerini çözebilir.
- $S_1$'in $S_2$'den önce gerçekleşmesini gerektiren $P_1$ ve $P_2$ düşünülsün. 0 ile başlatılmış bir `synch` semaforu oluşturulur:

```text
P1:
    S1;
    signal(synch);
P2:
    wait(synch);
    S2;
```

- Sayan semafor $S$, ikili semafor olarak gerçeklenebilir.

İkili semaforda değer 1 ise kilitlemek isteyen alır ve devam eder, 0 ise bekler; mantık mutex kilidiyle aşağı yukarı aynıdır. Sayan semafor, elinizde birden fazla özdeş kaynak varsa ve bunlar iki ya da daha fazla süreç arasında (büyük olasılıkla kaynak sayısından fazla süreç arasında) paylaşılıyorsa kullanılır. Hocanın örneği: beş paralel yazıcı ve on süreç var; süreçler çıktıyı yazdırma kuyruğu (spooler) üzerinden değil doğrudan gönderiyor. Bir sürecin çıktısı bitmeden aynı yazıcıya başkası çıktı gönderirse satırlar birbirine karışır. Burada bir sayaç üzerinden hangi kaynağın müsait olduğu sayan semaforla ayarlanır.

## 14. Kilitlenme, Açlık ve Öncelik Terslenmesi

Hoca, mutex ya da semafor fark etmeksizin senkronizasyon araçlarını kullanırken dikkatli olunması gerektiğini vurguladı.

> **Hocanın vurgusu:** Bu yapıların sunulması işletim sisteminin sorumluluğundadır, ama düzgün kullanılması sizin sorumluluğunuzdadır.

Slayttaki örnek (ekrandan, 01:15:00): $S$ ve $Q$ 1 ile başlatılmış iki semafordur.

| $P_0$ | $P_1$ |
|---|---|
| `wait(S);` | `wait(Q);` |
| `wait(Q);` | `wait(S);` |
| `...` | `...` |
| `signal(S);` | `signal(Q);` |
| `signal(Q);` | `signal(S);` |

$P_0$ `wait(S)` dediğinde değer 1 olduğu için semaforu alır ve devam eder; `wait(Q)`'da da değer 1 olduğu için devam eder, işini yapar, çıkarken ikisini de sinyaller. $P_1$ de art arda (sıralı) çalışırsa hiçbir sorun yoktur.

Sorun şu sırada çıkar: $P_0$ çalışır, $S$'yi kilitler; tam $Q$'ya geçecekken kesilir. $P_1$ çalışır, `wait(Q)` ile $Q$'yu alır, sonra $S$'yi beklemeye başlar. $S$'yi hiçbir zaman alamaz. $P_0$ devreye girse bile $Q$'yu bekleyecek ve alamayacaktır. İki taraf birbirinin elindeki kaynağı beklerken düğümlenir: **kilitlenme (deadlock)**. Slayttaki tanım: iki ya da daha fazla süreç, yalnız bekleyen süreçlerden birinin yol açabileceği bir olayı süresiz bekler.

**Açlık (starvation), süresiz bloklanma (indefinite blocking):** Bir semaforda `wait` yapan süreç bekleme kuyruğuna alınır. Çıkması için birinin o semafora `signal` yapması gerekir. Bu sinyal hiç gelmeyebilir; süreç kuyrukta, hiç işlemci zamanı kullanmadan, "hiç yiyeceği içeceği olmadan" bir ömür boyu bekleyebilir. Slayta göre süreç askıya alındığı semafor kuyruğundan hiçbir zaman çıkarılmayabilir.

**Öncelik terslenmesi (priority inversion):** Slayttaki tanım: düşük öncelikli bir süreç, yüksek öncelikli bir sürecin ihtiyaç duyduğu kilidi tuttuğunda ortaya çıkan zamanlama problemi; öncelik kalıtımı protokolü (priority-inheritance protocol) ile çözülür. Hoca bunu açlıkla bağlantılı anlattı: bekleyen sürecin beklediği sinyali çok düşük öncelikli bir süreç verecektir; zamanlama öncelik tabanlı yapıldığı için o sürece bir türlü sıra gelmez, bekleyen süreç de kuyrukta aç kalır. Hoca çözüm olarak, zamanlama algoritmasında sıra gelmeyen sürecin önceliğini yavaş yavaş artırmayı ya da önceliği kalıtım yoluyla devralmasını (priority inheritance) anlattı; zamanlamanın ileride ayrıca konuşulacağını söyledi.

> **Ders sonrası not:** Hoca bu çözümler için "priority inversion yapabilirsiniz" dedi (00:37:53 ve 01:17:17 civarı). Öncelik terslenmesi (priority inversion) bir çözüm değil, sorunun adıdır. Bekleyen sürecin önceliğini zamanla artırma tekniğinin adı büyük olasılıkla yaşlandırmadır (aging); kilidi tutan düşük öncelikli sürecin, bekleyen yüksek öncelikli sürecin önceliğini geçici olarak devralması ise öncelik kalıtımıdır (priority inheritance).

## 15. Klasik Problemler: Sınırlı Tampon

Senkronizasyonun klasik problemleri sınırlı tampon (bounded buffer), okuyucu-yazıcı (readers-writers) ve yemek yiyen filozoflar (dining philosophers) problemleridir. Bunlar şimdiye kadar konuşulan araçlarla çözülecektir. Bu derste yalnız sınırlı tampon problemi işlendi.

**Sınırlı tampon problemi:** $n$ öğelik bir tampon vardır; her öğe aynı yapıda ve boyuttadır. Üç semafor kullanılır:

- `mutex`: başlangıç değeri 1. Karşılıklı dışlama sağlar; aslında ikili semafordur.
- `full`: başlangıç değeri 0. Dolu yer sayısı.
- `empty`: başlangıç değeri $n$. Boş yer sayısı.

`full` ve `empty` sayan semafordur. Başlangıç değerleri tamponun boş olduğunu, $n$ boş yer bulunduğunu söyler.

Üretici sürecin yapısı (ekrandan, 01:20:00):

```c
do {
    ...
    /* produce an item in next_produced */
    ...
    wait(empty);
    wait(mutex);
    ...
    /* add next produced to the buffer */
    ...
    signal(mutex);
    signal(full);
} while (true);
```

Üretici önce boş yer olmasını bekler (`wait(empty)`), sonra `mutex`'i alır, öğeyi tampona ekler. Kritik bölgeden çıkınca `mutex`'i serbest bırakır, ardından `signal(full)` ile dolu yer sayısını artırır; böylece tüketici bir öğe olduğunu görür.

Tüketici tarafında başta `full` sıfırdır, tamponda hiçbir şey yoktur; üretici bir şey üretene kadar bekler. `full`'ü bekler (`wait(full)`), `mutex`'i alır, kritik bölgede tampondan bir öğe çeker. Kritik bölgeden çıkınca `mutex`'i bırakır ve tamponda bir yer boşalttığı için `signal(empty)` ile boş yer sayısını artırır. <!-- BELİRSİZ: Tüketici slaytının karesi yok; tüketici yapısı altyazıdaki anlatımdan kuruldu. -->

Ders slayt 5.35 civarında bitti; diğer gruptan fazla açılmamak için kalan klasik problemler sonraki derse bırakıldı.

### 15.1 Ders sonu soru-cevap

**Soru:** Birden fazla işlemcimiz varsa birkaçında spinlock, birkaçında semafor mu kullanmalıyız? Semafor, spinlock'u optimize etmek için mi geliştirildi?

**Cevap:** Hoca burada bir yanlış anlaşılma olabileceğini söyledi. Modern işletim sistemleri hem semaforu hem mutex kilidini sunar. Semaforun gerçeklemesi "hem evet hem hayır" sorusudur: işletim sistemi tarafında semafor spinlock gibi de gerçeklenmiş olabilir, anlatıldığı gibi bekleme kuyruğu üzerinden de. Ama çoğunda bekleme kuyruğu üzerinden gerçeklenir: `wait` yapıldığında süreç o semaforun bekleme kuyruğuna eklenir. Meşgul beklemeyi zaten mutex kilidi sağladığı için semaforlar genellikle süreci bekleme durumuna gönderip geri getirecek biçimde gerçeklenir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:02): Çalışan bir üretici ya da tüketici sürecinin kesintiye uğraması için ne oluşması gerekir?

> **Cevap (derste verildi):** Bir kesme (interrupt) oluşması gerekir.

**Soru 2** (derste sözlü, 00:24:08): Kesme oluştuğunda CPU elindeki işi hemen bırakıp kesme servis yordamına mı geçer?

> **Cevap (derste verildi):** Hayır. CPU o anki komutun fetch-decode-execute döngüsünü tamamlar, komut bittikten sonra kesme olup olmadığını kontrol eder ve sonra kesmeye dallanır. Bu yüzden kesinti, tek satırlık bir ifadeyi oluşturan makine komutlarının arasında olabilir.

**Soru 3** (ekrandan, 00:30:00): Başlangıçta `count = 5` iken üretici ve tüketici şu sırayla çalışıyor: S0 üretici `register1 = counter`, S1 üretici `register1 = register1 + 1`, S2 tüketici `register2 = counter`, S3 tüketici `register2 = register2 - 1`, S4 üretici `counter = register1`, S5 tüketici `counter = register2`. Her adımdan sonraki değerler nedir ve sonuç doğru mudur?

> **Cevap (derste verildi):** register1 = 5, register1 = 6, register2 = 5, register2 = 4, counter = 6, counter = 4. Son değer 4'tür. Doğru değer 5 olmalıdır (bir öğe eklendi, bir öğe alındı). S4 ile S5 yer değiştirse sonuç 6 olurdu. Bu bir yarış durumudur.

**Soru 4** (derste sözlü, 00:44:24): Peterson çözümünün sınırı nedir? On süreç arasında kullanılabilir mi?

> **Cevap (derste verildi):** Hayır. İkiden fazla süreçte `while` içinde bütün bayrakların kontrolü gerekir; kontrolün ortasında kesilebileceğiniz için gördüğünüz değer geçersiz olabilir ve `turn`'ün yönetimi de ayrı bir sorundur. Çözüm yalnız iki süreç için kullanılabilir; SMP sistemlerde uygulanması da kolay değildir.

**Soru 5** (derste sözlü, 00:49:18): Kritik bölge için kesmeleri kapatmanın sakıncası nedir?

> **Cevap (derste verildi):** İşletim sistemi kesme güdümlüdür; kesmeleri kapatan uygulama, gerçekten müdahale gereken durumlarda işletim sistemini devreden çıkarır. Çok işlemcili sistemlerde kapatma isteğinin diğer çekirdeklere iletilmesi gecikme getirir. Yalnız tek programlı mikrodenetleyici gibi sistemlerde kullanılabilir.

**Soru 6** (derste sözlü, 01:00:35): Mutex kilidindeki meşgul beklemeyi (spinlock) nasıl iyileştirebiliriz?

> **Cevap (derste verildi):** Kontrolü aralıklı yapmak (süreci belli süre uyutmak) sorunu yalnız öteler; kilidin ne kadar tutulacağı bilinmediği için uyku süresi ya fazla ya az kalır. Asıl iyileştirme, bekleyen süreci bekleme durumuna koyup kilit bırakılınca uyandırmaktır; bunu semafor sağlar.

**Soru 7** (derste sözlü, 01:07:35): Tek işlemcili bir sistemde bekleyen süreci bekleme kuyruğuna koymak (semafor) mantıklı mı? Çok işlemcide durum nedir?

> **Cevap (derste verildi):** Tek işlemcide mantıklıdır, çünkü tek CPU'nun zamanı meşgul beklemeyle harcanmamalıdır; ancak bağlam değişimi ve semafor kuyruklarını tutma ek yükü vardır. Çok işlemcide, kritik bölge kısa ise spinlock tercih edilebilir: diğer işlemciler çalışmayı sürdürür ve bağlam değişimi ile kuyruk yükünden kaçınılır.

**Soru 8** (ekrandan, 01:15:00): $S$ ve $Q$ 1 ile başlatılmış iki semafor olsun. $P_0$: `wait(S); wait(Q); ... signal(S); signal(Q);` ve $P_1$: `wait(Q); wait(S); ... signal(Q); signal(S);`. Hangi çalışma sırasında ne olur?

> **Cevap (derste verildi):** Süreçler art arda çalışırsa sorun yoktur. $P_0$ `wait(S)` yapıp `wait(Q)`'dan önce kesilir, $P_1$ `wait(Q)` ile $Q$'yu alıp `wait(S)`'de beklerse, $P_0$ geri geldiğinde de $Q$'yu bekler. İki süreç birbirinin tuttuğu semaforu süresiz bekler: kilitlenme (deadlock).

## Dersin Toparlaması

Bu derste eş zamanlı çalışan süreçlerin paylaşılan veriye erişirken neden sorun yaşadığı görüldü. Kesme, bir makine komutu bittikten sonra servis edildiği için `counter++` gibi tek satırlık ifadeler bile bölünebilir; bu da çalışma sırasına bağlı sonuçlar üreten yarış durumuna yol açar. Çözüm, kodun kritik bölgesini karşılıklı dışlama, ilerleme ve sınırlı bekleme şartlarını sağlayan bir giriş-çıkış protokolüyle korumaktır. Protokolü programcı kurar, araçları işletim sistemi ve donanım sağlar. Çekirdekte kesintili ve kesintisiz tasarımın yarış durumuna etkisi de konuşuldu.

Araçlar alttan üste doğru ele alındı: yalnız iki süreçle sınırlı yazılımsal Peterson çözümü; kesmeleri kapatma ve `test_and_set`, `compare_and_swap` gibi atomik donanım komutları; bunların üzerine kurulan, meşgul beklemeli mutex kilidi (spinlock); süreci bekleme kuyruğuna alan semafor. Spinlock ile semafor arasındaki seçimin işlemci sayısına ve kritik bölgenin uzunluğuna bağlı olduğu, semaforun yanlış kullanımının kilitlenme, açlık ve öncelik terslenmesine yol açabileceği gösterildi. Son olarak sınırlı tampon problemi üç semaforla çözüldü. Sonraki derste okuyucu-yazıcı ve yemek yiyen filozoflar problemleriyle devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
