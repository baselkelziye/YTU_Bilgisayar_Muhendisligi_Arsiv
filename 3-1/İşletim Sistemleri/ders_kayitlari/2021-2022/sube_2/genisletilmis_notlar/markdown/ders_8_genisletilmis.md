# Ders 8 Genişletilmiş Notu: Süreç Senkronizasyonu: Kritik Bölge, Peterson Çözümü, Donanım Desteği, Mutex ve Semaforlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Senkronizasyona Neden İhtiyaç Var?
- 2. Bölümün Yol Haritası
- 3. Eş Zamanlı ve Paralel Çalışma
- 4. Producer-Consumer ve counter Değişkeni
- 5. Deyimler, Makine Komutları ve Kesmeler
- 6. Yarış Durumu (Race Condition)
- 7. Kritik Bölge Problemi
- 8. İşletim Sisteminde Kritik Bölge
- 9. Peterson Çözümü
- 10. Senkronizasyon Donanımı
- 11. Mutex Kilitleri ve Spinlock
- 12. Semaforlar
- 13. Kilitlenme, Açlık ve Öncelik Tersinmesi
- 14. Senkronizasyonun Klasik Problemleri: Bounded Buffer
- Örnek Sorular
- Dersin Toparlaması

## 1. Senkronizasyona Neden İhtiyaç Var?

Ders, Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* (9. baskı) kitabının 5. bölümü olan "Process Synchronization" slaytlarıyla işlendi (ekrandan, 00:05:00). Hoca önce senkronizasyonu neden konuştuğumuzu hatırlattı. Sistemde kendi başına çalışan, başka hiçbir süreçle ilişkisi olmayan bağımsız süreçler olabilir. Bunların yanında başka süreçlerin çalışmasından etkilenebilen ya da onları etkileyebilen işbirlikçi (cooperating) süreçler de vardır.

Süreçlerin birbirini etkileyebilmesi için aralarında bir ortak nokta, bir paylaşım olmalıdır. Bu paylaşım süreçler arası iletişim (IPC) yöntemlerinden biriyle, örneğin paylaşılan bellek (shared memory) üzerinden olabilir. Süreçler paylaşılan bellek üzerinden haberleşiyorsa senkronizasyona ihtiyaç duyarlar.

Bir önceki haftada konuşulan iş parçacıkları (threads) da aynı durumu doğurur. Bir sürece ait birden fazla iş parçacığı code ve data gibi bölgeleri paylaşır; data alanındaki global bir değişkeni her iş parçacığı değiştirebilir. Paylaşımın biçimi kesin olarak belirlenmişse sorun çıkmayabilir: örneğin bir dizinin her gözüne yalnız tek bir iş parçacığı yazıyor ve her gözü göz numarasına karşılık gelen iş parçacığı okuyorsa kimin ne zaman ne yapacağı bellidir. Ama paylaşılan yere birden fazla iş parçacığının ya da sürecin aynı anda okuma ve yazma hakkı varsa, yani paylaşılan veriyi değiştirme ihtiyacı varsa ortalık karışabilir. Bu durumda bir senkronizasyon mekanizması gerekir; dersin tamamı bu mekanizmaların nasıl gerçekleneceği üzerinedir.

## 2. Bölümün Yol Haritası

Bölümün içindekiler slaytında şu başlıklar yer alır (ekrandan, 00:10:00): Background, The Critical-Section Problem, Peterson's Solution, Synchronization Hardware, Mutex Locks, Semaphores, Classic Problems of Synchronization, Monitors, Synchronization Examples, Alternative Approaches.

Hoca akışı şöyle özetledi. Önce senkronizasyon ihtiyacının ne zaman ve nasıl ortaya çıktığı incelenecek. Sorunun çıktığı kod parçası işin kritik kısmıdır; buna kritik bölge (critical section) denir. Süreçlerin çalışma sırasından bağımsız olarak her seferinde tutarlı sonuç elde etmek için kritik bölgenin nasıl işletileceği bir problemdir ve bunun çeşitli çözümleri vardır: Peterson çözümü, donanım düzeyinde sağlanan çözümler. Donanım çözümlerini işletim sistemi doğrudan kullanabilir, ama kullanıcı uygulamalarının doğrudan kullanması kolay ve rahat değildir. Bu yüzden işletim sistemi mutex kilidi, semafor ve daha üst düzeyde monitör gibi mekanizmalar sunar.

Sonra bilgisayar sistemlerinde karşılaşılabilecek senaryoların soyut biçimde tanımlandığı klasik problemler gelir. Örneğin producer-consumer yapısı, bir boru hattındaki (pipeline) her aşamanın bir tarafa üretici, diğer tarafa tüketici olması gibi pek çok duruma uyarlanabilir. Klasik problemler bounded buffer, readers-writers ve dining philosophers problemleridir.

## 3. Eş Zamanlı ve Paralel Çalışma

Süreçlerin eş zamanlı (concurrent) ya da imkân varsa paralel çalışması istenir. Tek işlemci kaynağında her işin ilerleyebilmesi, etkileşimli ve hızlı yanıt verir (responsive) olabilmesi için işler arasında geçiş yapılır; kullanıcıda işler aynı anda çalışıyormuş izlenimi yaratılır. Buna eş zamanlı çalıştırma denir. Birden fazla işlemci varsa ve işler gerçekten aynı anda çalışıyorsa buna paralel çalışma denir. İki durumda da paylaşılan veri üzerinde işlem yapılıyorsa tuhaflıklar çıkabilir ve verinin tutarlılığını korumak için mekanizmalar gerekir.

## 4. Producer-Consumer ve counter Değişkeni

Hoca önceki haftalardan producer-consumer problemini hatırlattı. Üretici her seferinde `BUFFER_SIZE` boyutlu bir buffer'a bir öğe koyup kendi indisini artırıyor, tüketici her seferinde buffer'dan bir öğe alıp kendi indisini artırıyordu. Buffer'ın dolu ya da boş olduğu `in` ve `out` indisleri üzerinden kontrol edildiği için buffer'ın `BUFFER_SIZE` gözünün tamamı değil, `BUFFER_SIZE - 1` gözü kullanılabiliyordu.

Bu eksikliği gidermenin en basit yolu bir sayaç (`counter`) kullanmaktır. Üretici `counter == BUFFER_SIZE` ise buffer dolu olduğu için bir şey yapamaz. Değilse öğeyi `in`'in gösterdiği yere koyar, `in`'i ve `counter`'ı artırır. Tüketici `counter == 0` ise içeride öğe olmadığı için bekler; bir öğe gelince onu alır, `out`'u günceller ve `counter`'ı azaltır. Tüketicinin slayttaki kodu şöyledir (ekrandan, 00:20:00):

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

Üretici ve tüketici ayrı ayrı çalıştığında bu kodda hiçbir sorun yok gibi görünür. Ama tek işlemcide bile kesme (preemption) varsa herhangi bir anda tüketici durdurulup üreticiye, üretici durdurulup tüketiciye ya da başka bir sürece geçilebilir.

## 5. Deyimler, Makine Komutları ve Kesmeler

Hoca, programlama dilinde yazılan deyimlerin arka planda neye denk düştüğünü sordu. Bir öğrenci "komutlara (instruction)" diye cevap verdi. Ancak bir deyim çoğu zaman tek bir komuta değil, birden fazla komuta denk düşer. `counter` bellekte bir değişken olduğu için önce yazmaca alınmalı, yazmaçta artırılıp azaltılmalı, sonra belleğe geri yazılmalıdır.

Slaytta `counter++` ve `counter--` şöyle gösterilir (ekrandan, 00:25:00):

```text
counter++ :  register1 = counter
             register1 = register1 + 1
             counter   = register1

counter-- :  register2 = counter
             register2 = register2 - 1
             counter   = register2
```

İki süreç olduğu için yazmaçlara 1 ve 2 numarası verilmiştir; ama bunlar aynı anda etkin olan yazmaçlar değildir. Bağlam değişimi (context switch) yapıldığı için büyük olasılıkla ikisi de aynı fiziksel yazmaçtır, yalnız farklı süreçlerin yazmaç kümelerinde saklanırlar; karışıklık olmasın diye farklı numaralandırılmıştır.

Ardından hoca işlemcinin kesmeyi ne zaman işlediğini sordu. Bir öğrenci önceliğe göre bakıldığını söyledi; hoca bunun kesmeyi işleyip işlememeyi öncelik mekanizmasına bağlamak olduğunu, sorunun bu olmadığını belirtip komut yaşam döngüsünü (instruction cycle) sordu. Öğrencilerle birlikte döngü kuruldu: önce komut bellekten getirilir (fetch), sonra çözülür (decode), sonra çalıştırılır (execute). Bir öğrencinin "decode edip fetch" sırasını hoca düzeltti: önce fetch, sonra decode, sonra execute. İşlemci bir komutu bitirince bir sonraki komuta geçer; ama geçmeden önce, kesme herhangi bir zamanda oluşmuş olabileceği için kesme kontrolünü yapar. Yani kesme kontrolü komutlar arasında yapılır.

> **Hocanın vurgusu:** Artırma ya da azaltma işleminiz birkaç komuta dönüşüyorsa, yani atomik değilse, süreç bu komutların herhangi birinin arasında kesilebilir.

## 6. Yarış Durumu (Race Condition)

Başlangıçta `count = 5` iken slayttaki çalışma sırası şöyledir (ekrandan, 00:25:00):

| Adım | Süreç | Komut | Sonuç |
|---|---|---|---|
| S0 | üretici | `register1 = counter` | register1 = 5 |
| S1 | üretici | `register1 = register1 + 1` | register1 = 6 |
| S2 | tüketici | `register2 = counter` | register2 = 5 |
| S3 | tüketici | `register2 = register2 - 1` | register2 = 4 |
| S4 | üretici | `counter = register1` | counter = 6 |
| S5 | tüketici | `counter = register2` | counter = 4 |

Hocanın anlatımıyla: üretici değeri yazmaca çekti ve artırdı, tam o sırada kesildi. Tüketici değeri çekti (5), azalttı (4) ve o da kesildi. Üretici tekrar çalıştığında onun için değer 6, tüketici için 4'tür. Oysa başlangıç değeri 5 olduğuna göre bir artırma ve bir azaltmadan sonra doğru sonuç yine 5 olmalıdır. Son yazan tüketici olduğu için sonuç 4 çıkar; S4 ile S5'in sırası değişseydi sonuç 6 olurdu. Bu ara değerler ve son değer python ile adım adım izlenerek doğrulandı.

Birlikte çalıştırıldıklarında işlemlerin sırasına bağlı olarak farklı değerler üretilmesine yarış durumu (race condition) denir. Hoca bunu bir futbol takımına benzetti: aynı takım, aynı oyuncularla bir gün 1-0 kazanıyor, ertesi gün 3-1 kaybediyor, öbür gün 0-0 berabere kalıyor. Aynı kod da farklı sıralarla çalıştıkça farklı sonuç üretir.

> **Hocanın vurgusu:** Bilgisayar sistemlerinden deterministik olmasını, yani aynı işin hep aynı sonucu üretmesini bekleriz. İki kere ikinin hep dört olması gerekir. Bu yüzden yarış durumuna çözüm üretmek gerekir.

## 7. Kritik Bölge Problemi

Yarış durumuna yol açan kod parçası, hassas paylaşılan veri üzerinde değişiklik yapılan kritik bölgedir. Sistemde n süreç aynı ortak veriye erişmeye çalışıyorsa bu bölge korumaya alınmalıdır. Erişimin yalnız okuma değil, yazma yönünde de olması gerekir: okuma idempotenttir, değişkeni kaç kez okursanız okuyun aynı değeri okursunuz; ama yazdığınızda her yazma değeri değiştirir.

Kritik bölgenin korunması problemine kritik bölge problemi (critical-section problem) denir. Bütün çözüm protokollerinde kritik bölgeye girerken bir giriş alanı (entry section), çıkarken bir çıkış alanı (exit section) bulunur; çoğu zaman giriş alanı daha sorunlu taraftır. Süreç kodu bir döngü içinde gösterilir, çünkü süreçlerin kritik bölgeye tekrar tekrar gireceği düşünülür. Kodun geri kalanı da mutlaka vardır (süreç yalnız kritik bölgeye girip çıkmaz), ama içeriği bizim için önemli olmadığından ona kalan bölüm (remainder section) denir.

### 7.1 İki süreç için ilkel çözüm

İki süreç i ve j olsun. Pi'nin kritik bölgeye girmesi için `turn` değişkeninin j'de olmaması gerekir; `turn == j` olduğu sürece giriş kısmında bekler. Kritik bölgeden çıkınca işini bitirdiği için sırayı karşı tarafa verir. Slayttaki kod (ekrandan, 00:30:00):

```c
do {
    while (turn == j);
        critical section
    turn = j;
        remainder section
} while (true);
```

Pj'nin kodu bunun tam tersidir. `turn`'ün başta i ya da j için ilklendirilmesi gerekir. Hoca bunun çok ilkel bir senkronizasyon örneği olduğunu, kullanılan yapıya ve probleme bağlı olarak her zaman işe yaramayacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu katı sıra (strict alternation) çözümünde süreçler kritik bölgeye sırayla girmek zorundadır. Sıra kendisinde olan süreç kritik bölgeye girmek istemiyorsa, giriş isteyen diğer süreç kaynak boş olduğu hâlde bekler; bu da aşağıda anlatılan ilerleme (progress) şartını büyük olasılıkla ihlal eder.

### 7.2 Çözümün sağlaması gereken özellikler

Sorun, kritik bölgede aynı anda birden fazla sürecin bulunmasından doğar. Bu yüzden çözüm buna izin vermemelidir: bir süreç içerideyse diğerleri dışarıda olmalıdır. Buna karşılıklı dışlama (mutual exclusion) denir ve garanti edilmelidir.

Ancak yalnız karşılıklı dışlamayı garanti etmek kritik bölge problemini çözmez. Kritik bölgeye girmek isteyen diğer süreçlerin de girebilmesi sağlanmalıdır. Bir süreç içeri girdi ve diğerleri dışarıda kaldı diyelim; içerideki hiç çıkmıyorsa ya da çıktığı hâlde diğerlerinin girmesine izin verilmiyorsa, dışarıdakiler ya çok uzun süre bekletilir ya da kaynak boşken kullanamaz. Çözüm süreçlerin ilerlemesine (progress) izin vermeli ve bir sürecin sonsuza kadar ya da çok uzun süre beklemesini engellemelidir (bounded waiting).

## 8. İşletim Sisteminde Kritik Bölge

Hoca kritik bölgenin yalnız işletim sisteminin derdi olmadığını vurguladı: birbiriyle işbirliği içinde çalışan süreçler yazan uygulama geliştirici için de bir problemdir ve işletim sistemi bunun için mekanizmalar sunmalıdır. Öte yandan bir süreç sistem çağrısı yaptığında çekirdek kodu da o süreç adına çalışır; çekirdeğin yaklaşımı pek çok şeyi belirler.

Slayta göre çekirdeğin kesilebilir olup olmamasına bağlı iki yaklaşım vardır (ekrandan, 00:35:00):

- Preemptive çekirdek: süreç kernel modda çalışırken kesilebilir.
- Non-preemptive çekirdek: süreç kernel moddan çıkana, bloklanana ya da işlemciyi kendi isteğiyle bırakana kadar çalışır. Kernel modda esasen yarış durumu yoktur.

Çekirdek kesilebilir ise çekirdekteki paylaşılan veri yapıları üzerinde de kritik bölge oluşabilir ve işletim sistemi bunun için önlem almalıdır.

## 9. Peterson Çözümü

İlk çözümler yazılımsaldır; bunların en çok konuşulanı Peterson çözümüdür. İki paylaşılan değişken kullanır: `turn` ve `flag`. `flag[i]`, i numaralı sürecin kritik bölgeye girmek isteyip istemediğini, `flag[j]` j'nin isteğini gösterir. `turn` ise sıranın kimde olduğunu belirler: `turn == i` ise i, `turn == j` ise j girer. Slaytta yalnız Pi'nin kodu verilmiştir (ekrandan, 00:40:00):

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

Pi kritik bölgeye girecekse önce niyetini belirtmek için `flag[i]`'yi `true` yapar. Sonra dikkat çekici biçimde `turn`'ü kendine değil, karşı tarafa (j'ye) verir; yani kibarlık edip yolu karşı tarafa açar. Ardından iki şeyi birlikte kontrol eder: karşı tarafın bayrağı set edilmiş mi (karşı tarafın kritik bölgeye girme derdi var mı) ve sırayı ona vermişken sıra hâlâ onda mı? İkisi de doğruysa giremez, döne döne bekler. Karşı tarafın girme niyeti olmadığı anda kritik bölgeye girer, işini yapar, çıkarken kendi bayrağını `false` yapar. Pj'nin kodu, i gördüğünüz yere j, j gördüğünüz yere i yazılarak elde edilir.

Hoca bunu nezaketten kurulmuş bir yöntem olarak niteledi: herkes birbirine yol verir ve süreçler sırayla girip çıkar. Ayrıca ısrar ne kadar düşükse verimin o kadar arttığı p-persistent yaklaşımına benzetti. <!-- BELİRSİZ: altyazıda "ppersistent allow" geçiyor; hocanın büyük olasılıkla ağ derslerindeki p-persistent ALOHA/CSMA yöntemine gönderme yaptığı düşünüldü. -->

### 9.1 Peterson çözümü neden her yerde kullanılmıyor?

Hoca algoritma bu kadar güzelken neden her yerde kullanılmadığını sordu.

**Soru:** Bekleme sırasında işlemci boşuna dönüp meşgul edilmiyor mu? **Cevap:** Hoca bunun tek sorun olup olmadığını sordu ve başka bir yöne yöneltti.

Bir öğrenci aynı yere erişimin atomik olup olmadığını sordu; hoca farklı bayraklara bakıldığı için bunun ayrı bir konu olduğunu söyleyip daha basit bir soru sordu: Burada i ve j olmak üzere iki süreç var; üç süreç olsaydı ne olurdu? Bayraklar dört elemanlı bir dizi olsa bile herkes kendi bayrağını set ettiği için orada sorun yoktur.

**Soru:** Sorun nerede? **Cevap (öğrenci):** `turn == j` diye yalnız bir sürece bakılıyor; birden fazla süreçte bu kontrolü hepsi için yapmak gerekir. Hoca onayladı: çok sayıda ek kontrol gerekir. Bu kontrollerin birini yaptıktan sonra kesilip geri döndüğünüzde yaptığınız kontrol geçersiz olmuş olabilir, çünkü değer belki de değişmiştir; kaldığınız yerden devam edemezsiniz.

> **Hocanın vurgusu:** Peterson çözümü temelde iki süreçle çalışır. Yalnız iki süreç arasındaki senkronizasyon yettiği yerler olsa da çoğunlukla yetmez; başka bir çözüm gerekir.

> **Ek bilgi (derste anlatılmadı):** Modern işlemciler ve derleyiciler performans için bellek okuma ve yazmalarının sırasını değiştirebildiğinden, Peterson çözümü bu mimarilerde ek bellek bariyerleri olmadan büyük olasılıkla doğru çalışmaz. Kitap da bu yüzden onu daha çok algoritmik bir örnek olarak sunar.

## 10. Senkronizasyon Donanımı

Slayta göre pek çok sistem kritik bölge kodunu gerçeklemek için donanım desteği sağlar ve bu çözümlerin hepsi kilitleme (locking) fikrine dayanır: kritik bölgeler kilitlerle korunur (ekrandan, 00:45:00). Kritik bölgenin giriş kısmı bir kilidi (anahtarı) ele geçirmek, çıkış kısmı o kilidi serbest bırakmaktır.

### 10.1 Kesmeleri kapatmak

Tek işlemcide yapılabilecek çok basit bir çözüm, kritik bölgeye girmeden kesmeleri kapatmaktır (disable interrupts). Artırma ve azaltma örneğindeki komutların arasında kesme kontrolü yapılıyordu; kesmeler kapalıysa kontrol yapılsa bile bir şey olmaz ve kod bölünmeden çalışır.

**Soru:** Sakıncası ne? **Cevap (öğrenci):** Burada her şeyi bir sürece teslim etmiş oluyoruz. Hoca bunu "işletim sistemi kesmeyle sürülür (interrupt driven)" diye bağladı: kesmeleri kapattığınızda işletim sistemini de kaybedersiniz ve sistem o sürecin insafına kalır.

**Soru:** Bu yöntemin kullanıldığı yer var mı? **Cevap:** Bir öğrenci her şeyi kendimiz tasarlıyorsak, örneğin bir sensör örneğini verdi. Hoca "sensör"ün fiziksel bir büyüklüğü elektrik sinyaline çeviren bir algılayıcı olduğunu, burada aranan kelimenin işlemci içeren mikrodenetleyici (microcontroller) olduğunu söyledi. Mikrodenetleyicide süreçler ve işletim sistemi yoktur; tek bir kod vardır ve o da ortak amaç doğrultusunda sizin (ya da ekibinizin) yazdığı koddur. Bölünmesini istemediğiniz yerlerde kesmeleri kapatarak sorunu çözebilirsiniz.

PC'de ise iki sorun vardır: arada bir işletim sistemi vardır ve onu devre dışı bırakırsınız; ayrıca süreçlerin her biri bağımsızdır ve farklı görevleri vardır, herhangi birine bu yetki emanet edilemez. Çok işlemcili ya da çok çekirdekli sistemde ise kesmeyi kapatma isteğinin bütün işlemcilere iletilmesi gerekir ve kesmeler kapalı kaldığı sürece diğer kaynaklar verimli kullanılamaz. Slayt da bunu "çok işlemcili sistemlerde genellikle fazla verimsiz; bunu kullanan işletim sistemleri ölçeklenemez" diye özetler.

### 10.2 Atomik komutlar

Modern makineler özel atomik donanım komutları sağlar; atomik, bölünemez (non-interruptible) demektir (ekrandan, 00:45:00). Artırma ve azaltma üç ayrı komut olarak gösterilmişti ve bunların arasında kesme olursa kesmeye dallanılıyordu. Atomik komutta normalde birden fazla adımda yapılacak bir işlem tek bir komut içinde, bölünmeden yapılır. Hoca bunun mekanizmasını komut çalışırken kesmelerin kapatılıp sonra açılması gibi düşünülebileceğini söyledi.

> **Ders sonrası not:** Kesme kontrolü zaten komutlar arasında yapıldığı için tek işlemcide tek bir komut doğası gereği kesilmez. Çok işlemcili sistemlerde atomikliği büyük olasılıkla bellek yolunu ya da önbellek satırını kilitleme gibi donanım mekanizmaları sağlar (örneğin x86'da `LOCK` öneki); yani atomiklik yalnız kesmeleri kapatmakla açıklanamaz.

Bu komutlar mimariden mimariye farklı gerçeklenir. Intel 8086 mimarisinde bunun için exchange komutu vardır; PowerPC'de doğrudan compare-and-swap adıyla geçtiğini hatırladığını söyledi. Gruplandığında iki temel tür vardır: ya bir bellek sözcüğünü test edip değer atamak (test-and-set) ya da iki bellek sözcüğünün içeriğini takas etmek (swap / compare-and-swap).

### 10.3 test_and_set

Slayttaki tanım (ekrandan, 00:50:00):

```c
boolean test_and_set (boolean *target)
{
    boolean rv = *target;
    *target = TRUE;
    return rv;
}
```

1. Atomik olarak çalıştırılır.
2. Verilen parametrenin eski değerini döndürür.
3. Verilen parametrenin yeni değerini `TRUE` yapar.

Hoca bunun komutun kendisi değil, C'de üst düzeyde gösterilmiş hâli olduğunu belirtti. Bellek bölgesinin değeri kenara alınır, bölge `TRUE` yapılır ve eski değer döndürülür.

Kritik bölgeye giriş-çıkışta kullanımı şöyledir: paylaşılan `lock` başta `false`'tır. Süreç `test_and_set(&lock)` çağırır; dönen değer `true` olduğu sürece boş deyimle (null statement) döner. Dönen değer `false` olduğunda kilidi `true` yapmayı başaran süreç odur ve kritik bölgeye girer. Çıkışta `lock = false` yapar.

```c
do {
    while (test_and_set(&lock))
        ; /* do nothing */
        /* critical section */
    lock = false;
        /* remainder section */
} while (true);
```

<!-- BELİRSİZ: test_and_set kullanım slaytı karelerde görülmedi; kod hocanın anlatımından (başta false, boş deyimle bekleme, çıkışta false) kuruldu. -->

### 10.4 compare_and_swap

Compare-and-swap'te de aynı iş yapılır, yalnız yapılış biçimi farklıdır; hangisinin kullanılacağı mimarinin ne sağladığına bağlıdır ve bu bizim kontrolümüzde değildir. Komut değiştirilmek istenen değeri, beklenen değeri ve yeni değeri alır: mevcut değer beklenen değere eşitse yeni değer yazılır. Kilit 0'a ilklendirildiyse kilidi 1 yapabilmek için mevcut değerin 0 olması gerekir; bu kontrol komutun içinde yapılır. Çıkışta kilit tekrar 0 yapılır. <!-- BELİRSİZ: compare_and_swap slaytı karelerde görülmedi; açıklama anlatımdan aktarıldı. -->

> **Ek bilgi (derste anlatılmadı):** Kitaptaki tanımda `compare_and_swap(int *value, int expected, int new_value)` mevcut değeri geçici bir değişkende saklar, `*value == expected` ise `*value = new_value` yapar ve her durumda eski değeri döndürür. Süreç dönen değer 0 olana kadar döner.

Test-and-set ve compare-and-swap çok işlemcili ortamda bile kritik bölgenin sırayla çalıştırılmasını sağlar.

> **Hocanın vurgusu:** Bu komutların eksisi, işletim sisteminin çok alt düzeyde kullanması için uygun olup uygulama geliştiricinin doğrudan kullanması için uygun olmamasıdır. Bu yüzden işletim sistemi zaman içinde gelişen yazılım araçları sağlar: mutex kilitleri, semaforlar.

## 11. Mutex Kilitleri ve Spinlock

Mutex kilidi bu mekanizmalar içinde sağlanan en temel ve en basit araçtır. İki işlemi vardır: kilidi ele geçirmeye çalışan `acquire()` ve başkası kullanabilsin diye bırakan `release()`. Yapı tamamen ikilidir, `true`/`false` değerli bir değişken gibi düşünülebilir; alt tarafta az önce anlatılan atomik komutlarla gerçeklenir. Slayttaki kod (ekrandan, 00:55:00):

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

`acquire` kilidin kullanılabilir olup olmadığına bakar, olmadığı sürece bekler; kullanılabilir olunca artık kilidi aldığı için `available`'ı `false` yapar. `release` yalnız `available = true` yapar. `acquire` kritik bölgeden önce, `release` kritik bölgeden çıktıktan sonra yerleştirilir.

Bu yapıda bir sorun vardır. İki süreçten biri kilidi alıp kritik bölgeye girdiğinde diğeri döngü içinde sürekli kilidin boşalıp boşalmadığını kontrol eder. Hoca bunu yolculukta arka koltukta sürekli "geldik mi, geldik mi?" diye soran çocuklara benzetti. İşlemci zamanı kullanılır, ama yapılan tek iş kilidin kullanılabilir olup olmadığını kontrol etmektir. Döne döne aynı şeyi kontrol eden bu kilide spinlock denir. Süreç bekler, ama bankta oturarak değil, kapının önünde volta atarak bekler; buna meşgul bekleme (busy waiting) denir. Her zaman verimli ya da güzel bir yöntem değildir.

## 12. Semaforlar

### 12.1 Bekleme kuyruğu fikri

Hoca daha iyisinin ne olabileceğini sordu. Bir öğrenci bir mesaj gelince tetiklenen bir yapı, yani kesme ya da süreçler arası mesajlaşma önerdi. Hoca bunu şöyle somutlaştırdı: Süreç kilidi almaya çalışır ama kilit boş değildir. O zaman süreç alınıp "sen burada bekle" diye bir bekleme kuyruğuna (wait queue) konur. Başka bir süreç o semafor üzerinde işlem yapıp onu kullanılabilir hâle getirdiğinde, kuyrukta bekleyen süreçler alınıp tekrar hazır duruma (ready state) aktarılır. Öğrenci bunun istediği şey olduğunu kabul etti; bunu yapan yapı semafordur.

Semafor adı, trenlerin senkronizasyonunda kullanılan bayraklı ya da ışıklı işaret düzeneklerinden gelir. Hoca semaforu ortaya atan kişinin, karıştırmıyorsa, Dijkstra olduğunu söyledi; Hollandalı olduğu için wait ve signal işlemlerinin özgün adları Felemenkçedir: wait P, signal V harfiyle başlar. Özgün kaynaklarda P ve V işlemleri olarak geçer; günümüzde wait ve signal diye kullanılır.

> **Ek bilgi (derste anlatılmadı):** P ve V harflerinin büyük olasılıkla Felemenkçe "proberen" (denemek) ve "verhogen" (artırmak) sözcüklerinden geldiği kabul edilir.

### 12.2 wait ve signal

Semafor aslında bir tamsayı değişkendir. `wait()` işleminde semaforun değeri sıfır ya da daha düşükse beklenir, pozitifse değer bir azaltılır. `signal()` işleminde değer doğrudan artırılır. Bu işlemlerin atomik olarak yapıldığı varsayılır. Hoca bu hâliyle semaforun, az önce anlatılan mutex yapısından hiçbir farkı olmadığını, öğrencinin önerdiği kuyruk yapısıyla da özgün tanımın pek ilgisi olmadığını belirtti; fark gerçeklemededir.

### 12.3 Semaforun gerçeklenmesi

Semaforun iki farklı gerçeklemesi vardır. `signal` tarafında meşgul bekleme yoktur; `wait` tarafı ya meşgul beklemeli gerçeklenir ya da `wait` yapan süreç o semafora ait bekleme kuyruğuna alınır ve başka bir süreç `signal` yaptığında o kuyruktaki süreçler hazır kuyruğuna (ready queue) çekilir.

Slayta göre (ekrandan, 01:00:00):

- Aynı semafor üzerinde iki sürecin aynı anda `wait()` ve `signal()` çalıştıramayacağı garanti edilmelidir.
- Bu yüzden gerçekleme de bir kritik bölge problemine dönüşür; `wait` ve `signal` kodu kritik bölgeye konur.
  - Artık kritik bölge gerçeklemesinde meşgul bekleme olabilir.
  - Ama gerçekleme kodu kısadır.
  - Kritik bölge seyrek doluysa meşgul bekleme azdır.
- Uygulamaların kritik bölgelerde çok zaman geçirebileceği unutulmamalıdır; bu yüzden meşgul bekleme iyi bir çözüm değildir.

### 12.4 Tek işlemcide ve çok işlemcide hangisi?

Hoca soruyu daralttı: Tek işlemciniz varsa semafor gerçeklemesinin meşgul beklemeli mi, bekleme kuyruklu mu olmasını istersiniz? Tek işlemcide çalışan süreçlerden biri yalnızca semaforun boşalıp boşalmadığını sorup duruyorsa, çalıştığında işe yarar bir şey yapmıyordur. Bu adımı boşuna çalıştırmak yerine süreci bekleme kuyruğuna alıp onun yerine gerçekten iş yapacak bir süreci çalıştırmak mantıklıdır.

Ancak bunun bedeli vardır: süreç çalışma durumundan alınıp bekleme kuyruğuna aktarılmalı, başka bir süreç `signal` yaptığında da kuyruktaki herkes hazır kuyruğuna taşınmalıdır. Tek işlemcide bu, tek işlem kaynağını boşa çıkarmak için yapılır. İki işlemci varsa olaya şöyle bakılabilir: süreç bir işlemcide spinlock'ta dönsün, diğer işlemci zaten başka iş için kullanılabilir. Spinlock için beklenecek süre çok uzun değilse, kısa bir işlemse bu mantıklıdır; boşuna bağlam değişimiyle uğraşılmaz. Bekleme uzun sürecekse sorun olur. Dört ya da sekiz işlemci gibi kaynaklar varsa ve iş kısa spinlock'larla hallediliyorsa kuyruk mekanizmasına hiç girmeye gerek yoktur; tercih edilen meşgul beklemeyle çözmektir.

### 12.5 Sayan ve ikili semafor

Hoca atladığı bir slayta döndü (ekrandan, 01:05:00):

- Sayan semafor (counting semaphore): tamsayı değeri sınırsız bir aralıkta olabilir.
- İkili semafor (binary semaphore): tamsayı değeri yalnız 0 ile 1 arasındadır; mutex kilidiyle aynıdır.
- Çeşitli senkronizasyon problemlerini çözebilir.
- S1'in S2'den önce olmasını gerektiren P1 ve P2 için 0'a ilklendirilmiş bir `synch` semaforu oluşturulur:

```text
P1:            P2:
  S1;            wait(synch);
  signal(synch);  S2;
```

- Sayan semafor S, ikili semaforla gerçeklenebilir.

İkili semaforun çalışma mantığında (gerçeklemesinde değil) değer yalnız 0 ve 1 olur: `wait` yapıldığında değer 0 ise beklenir, 1 ise alınır; `signal` değeri 0'dan 1'e çevirir. Sayan semaforun değeri ise kaçla ilklendirildiyse birden büyük herhangi bir değer olabilir; `wait` yapıldığında değer 0 ya da altındaysa beklenir. <!-- BELİRSİZ: altyazıda sayan semaforda "hala 0 ya da negatif olmadıysa beklemeye devam" deniyor; büyük olasılıkla ses bozulması, tanıma göre değer pozitif değilse beklenir. -->

## 13. Kilitlenme, Açlık ve Öncelik Tersinmesi

> **Hocanın vurgusu:** Senkronizasyon mekanizmalarını işletim sistemi sağlar, ama bu mekanizmaların doğru kullanılmasından sorumlu olan işletim sistemi değil, uygulama geliştiricidir.

### 13.1 Kilitlenme (deadlock) örneği

Slayta göre kilitlenme, iki ya da daha fazla sürecin yalnız bekleyen süreçlerden birinin yol açabileceği bir olayı sonsuza kadar beklemesidir (ekrandan, 01:10:00). S ve Q semaforları 1'e ilklendirilmiştir:

```text
P0:              P1:
  wait(S);         wait(Q);
  wait(Q);         wait(S);
  ...              ...
  signal(S);       signal(Q);
  signal(Q);       signal(S);
```

Tek başına bakıldığında P0 `wait(S)` ile S'yi 1'den 0'a indirir, bloklanmaz; `wait(Q)` ile Q'yu 1'den 0'a indirir, bloklanmaz; sonra `signal(S)` ve `signal(Q)` deyip çıkar. P1 de aynı şekilde Q'yu, sonra S'yi alır, kritik bölgesinde işini yapar ve semaforları bırakır. İki süreç ayrı ayrı sorunsuz çalışır.

Birlikte çalışmada iki senaryo vardır:

- Senaryo 1: P0 `wait(S)` ve `wait(Q)` deyip kritik bölgeye girer, o sırada kesilir. P1 `wait(Q)` der ve bloklanır. P0 çalışmaya döner, `signal(S)` ve `signal(Q)` deyip çıkar. Q sinyallendiği için P1 geçer, S'yi de alır, kritik bölgeye girer ve çıkar. Sorun yoktur.
- Senaryo 2: P0 `wait(S)` der, S 1'den 0'a düşer ve P0 kesilir. P1 `wait(Q)` der, Q 1'den 0'a iner ve P1 de kesilir. P0 `wait(Q)` der, ilerleyemez ve bloklanır. P1 `wait(S)` der, o da bloklanır. İkisi de birbirini bekler: kilitlenme.

İkinci senaryodaki değerler (S = 0, Q = 0 iken iki `wait`'in de bloklaması) python ile izlenerek doğrulandı. Hoca bu kilitlenmenin senkronizasyon aracının ya da işletim sisteminin değil, kötü programlamanın sonucu olduğunu vurguladı.

### 13.2 Açlık (starvation)

Kilitlenme olmak zorunda değildir; başka bir sorun açlıktır. Açlık, belirsiz uzun bir süre boyunca bir sürecin bir kaynaktan uzak tutulmasıdır; bu kaynak bir semafor da olabilir, işlemcinin kendisi de. Slayttaki tanımla, bir süreç askıya alındığı semafor kuyruğundan hiç çıkarılmayabilir (indefinite blocking).

Bunun birkaç nedeni olabilir. Örneğin bir süreç bir semafor üzerinde `wait` yapmış ve bekliyordur, ama onu kuyruktan çıkaracak `signal`'ı yapacak süreç ortada yoktur ya da bir türlü çalıştırılamıyordur. Hoca bir sonraki hafta konuşulacak işlemci zamanlamasına (CPU scheduling) gönderme yaptı: zamanlama algoritması öncelik üzerine kuruluysa o sürece bir türlü sıra gelmeyebilir ve `signal` işlemi yapılamaz.

Çözümlerden biri yaşlandırmadır (aging): düşük öncelikli bir süreç bir türlü çalıştırılamıyorsa belli bir süre sonunda önceliği artırılır, biraz daha zaman geçince daha da artırılır.

### 13.3 Öncelik tersinmesi (priority inversion)

Slayta göre öncelik tersinmesi, düşük öncelikli bir sürecin yüksek öncelikli bir sürecin ihtiyaç duyduğu bir kilidi tuttuğu zamanlama problemidir ve öncelik kalıtımı protokolüyle (priority-inheritance protocol) çözülür (ekrandan, 01:10:00). Hoca, düşük öncelikli sürecin elinde tuttuğu semafora ya da kilide yüksek öncelikli süreçlerin ihtiyacı varsa, o sürecin önceliğinin yükseltilebileceğini anlattı.

> **Ders sonrası not:** Hoca açlığın çözümlerini sayarken "priority inversion yapabilirsiniz" dedi. Priority inversion bir çözüm değil, problemin adıdır; çözüm, hocanın hemen ardından anlattığı ve slaytta da yazan priority inheritance (öncelik kalıtımı) yöntemidir.

## 14. Senkronizasyonun Klasik Problemleri: Bounded Buffer

Senkronizasyonun klasik problemleri bounded buffer (sınırlı buffer), readers-writers ve dining philosophers problemleridir. Bunların özellikleri bilgisayar sistemlerinde karşılaşılabilecek senkronizasyon sorunlarına karşılık gelir.

Bounded buffer probleminde n elemanlı bir buffer vardır ve her gözünde bir öğe (bilgi) tutulur. Semaforlarla çözüm için üç semafor kullanılır:

- `mutex`: 1'e ilklendirilir. İkili semafordur; kritik bölgeyi korur, yani herhangi bir anda yalnız tek bir sürecin buffer'a girip çıkmasını sağlar.
- `full`: 0'a ilklendirilir. Dolu göz sayısını gösteren sayan semafordur; başlangıçta dolu göz yoktur.
- `empty`: n'e ilklendirilir. Boş göz sayısını gösteren sayan semafordur; başlangıçta bütün gözler boştur.

Üretici süreç:

1. En az bir boş göz olmalıdır: `wait(empty)`.
2. Boş göz varsa içeride kimsenin işlem yapmıyor olması gerekir; karşılıklı dışlama için `wait(mutex)`.
3. Öğeyi buffer'a koyar.
4. Diğerleri kritik bölgeye girebilsin diye `signal(mutex)`.
5. Bir göz daha dolduğu için `signal(full)`.

Tüketici süreç:

1. Tüketilecek bir şey olmalıdır; bir gözün dolmasını bekler: `wait(full)`.
2. Kritik bölgeye girmek için `wait(mutex)`.
3. Buffer'dan bir öğe alır.
4. Başkaları girebilsin diye `signal(mutex)`.
5. Bir göz boşaldığı için `signal(empty)`.

<!-- BELİRSİZ: Bounded buffer kod slaytları karelerde görülmedi; adımlar ve ilk değerler hocanın anlatımından aktarıldı. -->

Ders bu noktada, readers-writers problemine geçilmeden bitti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:19:59): Programlama dilinde yazdığımız deyimler arka planda neye denk düşer?

> **Cevap (derste verildi):** Makine komutlarına (instruction). Ancak bir deyim çoğu zaman tek bir komuta değil, birden fazla komuta denk düşer; örneğin `counter++` yazmaca alma, yazmaçta artırma ve belleğe geri yazma olmak üzere üç komuttur.

**Soru 2** (derste sözlü, 00:22:54): İşlemci bir kesme oluştuğunda onu ne zaman işler? Komut yaşam döngüsü nasıldır?

> **Cevap (derste verildi):** Komut önce bellekten getirilir (fetch), sonra çözülür (decode), sonra çalıştırılır (execute). İşlemci bir komutu bitirip bir sonrakine geçmeden önce kesme kontrolü yapar; yani kesmeler komutlar arasında işlenir. Bu yüzden birkaç komuttan oluşan atomik olmayan bir işlem, komutlarının arasında kesilebilir.

**Soru 3** (ekrandan, 00:25:00): Başlangıçta `count = 5` iken üretici ve tüketici aşağıdaki sırayla çalışırsa `counter`'ın son değeri ne olur? Doğru değer ne olmalıdır?

```text
S0: producer  register1 = counter
S1: producer  register1 = register1 + 1
S2: consumer  register2 = counter
S3: consumer  register2 = register2 - 1
S4: producer  counter = register1
S5: consumer  counter = register2
```

> **Cevap (derste verildi):** register1 = 5, 6; register2 = 5, 4; S4'te counter = 6, S5'te counter = 4. Son değer 4 olur. Bir artırma ve bir azaltmadan sonra doğru değer 5'tir. S4 ve S5 yer değiştirseydi sonuç 6 olurdu. Bu bir yarış durumudur. (Değerler python ile doğrulandı.)

**Soru 4** (derste sözlü, 00:38:11): Peterson çözümü bu kadar güzelken neden her yerde kullanılmıyor? İki yerine üç süreç olsaydı ne olurdu?

> **Cevap (derste verildi):** Peterson çözümü temelde iki süreç içindir. Daha fazla süreçte `turn` kontrolünü her süreç için ayrı yapmak gerekir; bu çok sayıda kontrol demektir ve kontrollerden biri yapıldıktan sonra süreç kesilirse geri döndüğünde değerler değişmiş olabilir, yapılan kontrol geçersizleşir. Ayrıca bekleme sırasında işlemci boşuna döner (meşgul bekleme).

**Soru 5** (derste sözlü, 00:43:26): Tek işlemcide kritik bölge için kesmeleri kapatmanın sakıncası nedir? Bu yöntem nerede kullanılabilir?

> **Cevap (derste verildi):** İşletim sistemi kesmeyle sürülür; kesmeleri kapatmak sistemi tek bir sürecin insafına bırakır ve bağımsız süreçlerden birine bu yetki emanet edilemez. Çok işlemcide kapatma isteği bütün işlemcilere iletilmeli ve bu sürede kaynaklar verimsiz kullanılır. İşletim sistemi olmayan, tek bir ortak kodun çalıştığı mikrodenetleyicilerde kullanılabilir.

**Soru 6** (derste sözlü, 00:56:04): Spinlock'tan daha iyi ne olabilir?

> **Cevap (derste verildi):** Kilit boş değilse süreci bir bekleme kuyruğuna almak, başka bir süreç kilidi boşaltınca kuyruktaki süreçleri hazır kuyruğuna aktarmak. Bunu semafor (bekleme kuyruklu gerçeklemesiyle) sağlar.

**Soru 7** (derste sözlü, 01:01:06): Tek işlemcide semafor gerçeklemesinin meşgul beklemeli mi, bekleme kuyruklu mu olmasını istersiniz? Çok işlemcide?

> **Cevap (derste verildi):** Tek işlemcide bekleme kuyruklu gerçekleme tercih edilir; dönen süreç işe yarar bir şey yapmaz, işlemciyi gerçekten iş yapacak sürece vermek gerekir. Çok işlemcide bekleme kısa sürecekse spinlock tercih edilir, çünkü süreci kuyruğa alıp tekrar hazır kuyruğuna taşımanın ve bağlam değişiminin maliyetinden kaçınılır.

**Soru 8** (ekrandan, 01:10:00): S ve Q 1'e ilklendirilmiş iken P0 `wait(S); wait(Q); ... signal(S); signal(Q);`, P1 `wait(Q); wait(S); ... signal(Q); signal(S);` çalıştırıyor. Kilitlenmeye yol açan bir çalışma sırası verin.

> **Cevap (derste verildi):** P0 `wait(S)` (S = 0), kesilir; P1 `wait(Q)` (Q = 0), kesilir; P0 `wait(Q)` ile bloklanır; P1 `wait(S)` ile bloklanır. İki süreç birbirinin tuttuğu semaforu sonsuza kadar bekler. (Sıra python ile izlenerek doğrulandı.)

## Dersin Toparlaması

Bu derste işbirlikçi süreçlerin ve iş parçacıklarının paylaşılan veriye eş zamanlı erişiminin neden sorun çıkardığı görüldü. `counter++` gibi tek bir deyimin birkaç makine komutuna ayrıldığı ve işlemcinin kesmeleri komutlar arasında işlediği için bu komutların arasında kesilebileceği, bunun da sonucu çalışma sırasına bağlı kılan yarış durumuna yol açtığı somut bir örnekle gösterildi. Ardından kritik bölge problemi, çözümün sağlaması gereken karşılıklı dışlama, ilerleme ve sınırlı bekleme şartları, çekirdeğin kesilebilir olup olmamasının etkisi ve iki süreçle sınırlı Peterson çözümü ele alındı.

Donanım tarafında kesmeleri kapatmanın neden genel amaçlı sistemlerde uygun olmadığı, atomik `test_and_set` ve `compare_and_swap` komutlarıyla kilit kurulması anlatıldı. Uygulama geliştiriciye sunulan mutex kilidi, spinlock ve meşgul bekleme, semaforun wait/signal işlemleri, meşgul beklemeli ve kuyruklu gerçeklemeleri, sayan ve ikili semafor türleri, semaforların yanlış kullanımıyla oluşan kilitlenme, açlık ve öncelik tersinmesi incelendi. Ders, klasik problemlerden bounded buffer'ın `mutex`, `full` ve `empty` semaforlarıyla çözümüyle bitti; sonraki adım readers-writers ve dining philosophers problemleridir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
