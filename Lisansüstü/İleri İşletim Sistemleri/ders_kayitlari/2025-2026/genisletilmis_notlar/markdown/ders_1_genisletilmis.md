# Ders 1 Genişletilmiş Notu: İş Parçacıkları (Devam) ve Proses Senkronizasyonu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Thread'lere dönüş: neden thread?
- 2. Kullanıcı ve kernel thread'leri, çoklu thread modelleri
- 3. Thread kütüphaneleri: Pthreads, Java ve örtük thread oluşturma
- 4. Thread'lerle ilgili sorunlar
- 5. Proses senkronizasyonuna giriş
- 6. Yarış durumu
- 7. Kritik bölge problemi ve üç şart
- 8. Yazılım çözümleri: Dekker ve Peterson
- 9. Donanım desteği: atomik komutlar
- 10. Mutex kilitleri ve spinlock
- 11. Semaforlar
- 12. Monitörler ve koşul değişkenleri
- Örnek Sorular

## 1. Thread'lere dönüş: neden thread?

Ders, önceki derste başlanan iş parçacıkları (thread) konusuna dönülerek başladı. Bir işi paylaştırmanın bir yolu birden fazla proses oluşturmaktır. Ama proseslerin de dezavantajları vardır: iki proses birbiriyle haberleşmek isterse bunun için ek işletim sistemi servisleri (prosesler arası haberleşme) gerekir. Thread'ler aynı sorunu daha ekonomik çözer; en basit haliyle aynı prosesin thread'leri ortak bir değişken üzerinden haberleşebilir.

Paralelliğe iki açıdan bakılabilir. Birincisi verinin paralel işlenmesidir (data parallelism). İkincisi görevlerin paralelleştirilmesidir (task parallelism): farklı işlemci çekirdeklerine farklı görevler atanır ve iş daha kısa sürede, daha verimli yapılır. Bunun için işlemci seviyesinde donanım desteği gerekir. Ama donanım desteğinin yanında thread'lerin kernel seviyesinde ve kullanıcı seviyesinde yönetilmesi de gerekir.

## 2. Kullanıcı ve kernel thread'leri, çoklu thread modelleri

### 2.1 Kullanıcı thread'leri ve kernel thread'leri

Slayttaki tanıma göre kullanıcı thread'lerinin yönetimi kullanıcı seviyesindeki bir thread kütüphanesiyle yapılır (ekrandan, 00:10:00). Üç temel kütüphane vardır:

- POSIX Pthreads
- Windows thread'leri
- Java thread'leri

Kullanıcı seviyesinde olduğu için yapılan iş basittir: kütüphaneyi programa eklersiniz ve kütüphanenin temel işlemlerini çağırırsınız.

Kernel thread'leri ise doğrudan çekirdek tarafından desteklenir. Slayttaki örneklere göre neredeyse bütün genel amaçlı işletim sistemlerinde vardır: Windows, Solaris, Linux, Tru64 UNIX, Mac OS X. Hoca, kullanıcı seviyesinden donanıma doğrudan erişilemediğini, katmanlı bir yapı olduğunu hatırlattı: üstte kullanıcı seviyesi, altta kernel seviyesi ve arada sistem çağrısı (system call) arayüzü vardır. Kullanıcı seviyesinden kernel thread'ine ulaşmak için sistem çağrıları kullanılır. Bunun da yönetilmesi gerekir, çünkü thread işletim sisteminin yönetmesi gereken bir kaynaktır; tıpkı işlemci ve bellek gibi.

### 2.2 Çoklu thread modelleri

Model adlarında ilk kısım kullanıcı seviyesindeki thread sayısını, ikinci kısım kernel seviyesindeki thread sayısını gösterir.

**Çoka bir (many-to-one).** Kullanıcı seviyesinde belli görevler için atanmış çok sayıda thread vardır ve bunlar tek bir kernel thread'iyle ilişkilendirilir. Bir thread I/O gibi bir nedenle beklemeye geçerse diğeri kernel thread'ini kullanır. Kernel'de çok thread tüketilmediği için verimli bir kullanımdır. Ama ciddi bir sakıncası vardır: kernel thread'ini kullanan kullanıcı thread'i bloklayan bir çağrı yaparsa kernel thread'i bloklanır ve bütün sistem bloklanmış olur; diğer thread'ler kernel thread'ini kullanamaz.

**Bire bir (one-to-one).** Bloklanma sorununa ilk akla gelen çözüm, her kullanıcı thread'ine bir kernel thread'i atamaktır. Böylece biri bloklanırsa diğerleri etkilenmez. Hoca bunu bir ödünleşme (trade-off) olarak anlattı: çoka bir modelde kernel'de az thread tüketiliyordu ama bloklanma oluyordu; burada bloklanma yok ama kernel seviyesinde çok fazla thread tüketiliyor.

**Çoka çok (many-to-many).** İkisinin ortasında bir çözümdür ve daha güncel sürümlerde tercih edilmiştir. Kullanıcı seviyesinden $M$ thread, kernel seviyesinden $N$ thread alınır ve $M > N$ olur. Böylece her kullanıcı thread'i için ayrı kernel thread'i tüketilmez; kullanım daha pratik ve ekonomiktir, bloklanma da azalır. Ama zamanla ortaya çıkan bir sorun açlıktır (starvation). İşletim sistemi kullanıcı thread'leri ile kernel thread'lerini bir algoritmayla eşler. Bazı algoritmalarda bazı kullanıcı thread'lerine çok az kernel thread'i ayrılır ya da hiç ayrılmaz; bu da yapılması gereken işlerde tıkanma ve gecikmeye yol açar.

**İki seviyeli model (two-level).** Çoka çok ile bire bir modelin hibritidir. Hoca, işletim sistemlerinde birkaç çözüm varken bunların karmaşık bir hibritini kullanmanın sıkça daha makul sonuç verdiğini söyledi. Çok öncelikli görevler doğrudan belli bir kernel thread'ine atanır, diğerleri normal şekilde (çoka çok) yönetilir. Bazı sistemlerde bir thread çalışma sırasında bire bir modele geçirilebilir. Bu ayrıntılar işletim sisteminden işletim sistemine değişir.

## 3. Thread kütüphaneleri: Pthreads, Java ve örtük thread oluşturma

### 3.1 Thread kütüphanesi

Slayttaki tanıma göre thread kütüphanesi programcıya thread oluşturmak ve yönetmek için bir API sunar (ekrandan, 00:15:00). İki temel uygulama yolu vardır: tamamen kullanıcı alanında (user space) çalışan bir kütüphane ya da işletim sisteminin desteklediği kernel seviyesinde bir kütüphane. Hoca, bunun bir programlama dersi olmadığı için thread programlamasına çok girmeyeceğini söyledi. Kernel programlama ayrı bir konudur: işletim sisteminin kernel'i içinde kod yazılacaksa kernel seviyesindeki kütüphanelerden yararlanmak gerekir.

Pthreads günümüzde Windows'ta da kullanılabilir. Hocanın anlatımına göre Windows thread'lerinin üstüne fonksiyon adları Pthreads'e uyduran bir katman konmuştur. Unix sürümlerinde zaten rahatça çalışır. Pthreads API'si thread oluşturma, thread özelliklerini ve önceliklerini değiştirme, sonlandırma ve senkronizasyon için ayrıntılı fonksiyonlar içerir.

### 3.2 Pthreads toplama örneği

Pthreads'te thread'in çalıştıracağı bir fonksiyon tanımlanır. Bu fonksiyonun dönüş tipi `void *` ve parametresi `void *`'dir; böylece her türden parametre alıp her türden değer döndürebilir. Birden fazla değer gerekiyorsa yapı (struct) kullanılabilir. Slayttaki kod (ekrandan, 00:20:00):

```c
/* get the default attributes */
pthread_attr_init(&attr);
/* create the thread */
pthread_create(&tid, &attr, runner, argv[1]);
/* wait for the thread to exit */
pthread_join(tid, NULL);

printf("sum = %d\n", sum);
}

/* The thread will begin control in this function */
void *runner(void *param)
{
  int i, upper = atoi(param);
  sum = 0;

  for (i = 1; i <= upper; i++)
    sum += i;

  pthread_exit(0);
}
```

Parça kod olduğu için derlenmedi. Adımlar şöyledir:

- `pthread_attr_init(&attr)` thread'in varsayılan özelliklerini atar.
- `pthread_create` ilk parametre olarak thread kimliği değişkenini alır; sistem hangi kimliği atarsa bu değişkene yazılır. Sonra özellikler, thread'in çalışacağı fonksiyonun göstericisi ve fonksiyona gönderilecek argüman (`void *`) verilir.
- Bu noktadan sonra iki yürütme akışı vardır: ana thread ve yeni thread. Hoca bunları "kol kola yürüyen iki proses gibi" düşünebileceğimizi, ama aslında tek proses ve iki yürütme akışı olduğunu söyledi.
- `pthread_join(tid, NULL)` thread'in bitmesini bekler. Proseslerdeki `wait` sistem çağrısına benzer.
- Thread `return` yerine `pthread_exit(0)` ile biter; tıpkı bir programın `exit` ile çıkması gibi. Parantez içine döndürülmek istenen değer yazılır ve bu değer `pthread_join`'in ikinci parametresiyle (burada `NULL`) alınabilir.

> **Hocanın vurgusu:** Prosesler arasında çocuğun ebeveynden sonra bitmesi bazı problemlerde kabul edilebilir. Ama çok thread'li yapılarda önce thread'lerin tamamlanması, sonra ana thread'in bitmesi gerekir. Bu yüzden thread'in bitmesini beklemek "çok önemli"dir. Beklenmezse program bitmiş gibi görünür ama arkada hâlâ çalışan thread'ler vardır; bu da sistem kaynaklarının boşa harcanması, bir süre sonra çok sayıda proses ve bellek kullanımı yüzünden sistemin sıkıntıya girmesi demektir.

Hoca buna günlük bir örnek verdi: eskiden bir tarayıcı kapatıldığında arkada çalışmaya devam ettiği ve belleği doldurduğu görülürdü. Bir tarayıcı açıldığında 3-4 proses ve çok sayıda thread açılır; muhtemelen bir programlama hatası yüzünden bunlar kapanmıyordu, sonra düzeltildi.

Örnekte `sum` global bir değişkendir; sonuç thread'in döndürdüğü değerden değil, ortak değişkenden okunur. Hoca, örneğin daha iyi yazılabileceğini söyledi: `sum` değeri `pthread_exit` ile döndürülebilir ya da bir yapı oluşturulup döndürülebilir; bu değer `pthread_join`'de yakalanıp ekrana yazılabilir.

### 3.3 Birden fazla thread

Birden fazla thread oluşturmak için thread kimlikleri bir dizide tutulur ve bir `for` döngüsünde $n$ kez `pthread_create` çağrılır; $n$ kimlik, $n$ sonlanma ve $n$ `join` olur. Hocanın paylaştığı "merhaba" örneğinde beş thread oluşturulur, her birine bir kimlik değeri aktarılır ve varsayılan özellikler kullanıldığı için özellik parametresi `NULL` verilir. Her thread `print_hello` fonksiyonunu çağırır ve kendisine gönderilen sırayı ekrana yazar. Hoca bu örnekte `join` yapılmadığını, yapılması gerektiğini belirtti.

Çalıştırma çıktısında thread'ler 0, 1, 2, 3, 4 sırasıyla oluşturulsa da mesajlar karışık sırada gelir. Çünkü ana thread ile birlikte toplam altı yürütme akışı vardır ve bunları işletim sistemi kendi planlamasıyla çalıştırır. `pthread_create` başarısız olursa olumsuz bir dönüş değeri verir ve bu hata olarak gösterilebilir. Windows'ta aynı örnek Win API ile yazılabilir. Hoca, Python gibi dillerde bunun çok daha kolay olduğunu söyledi: bir fonksiyon yazılıp bir thread'le ilişkilendirildiğinde gerisi kütüphane ve işletim sistemi tarafından yapılır.

### 3.4 Java thread'leri

Java'da `Runnable` arayüzü bir `run()` fonksiyonu tanımlar. Bu arayüzü uygulayan sınıf `run()`'ı doldurmak zorundadır; `run()` arayüzde `void` tanımlandığı için aynı imzayla yazılır. Slayttaki örnek (ekrandan, 00:25:00):

```java
class Sum
{
  private int sum;

  public int getSum() {
    return sum;
  }

  public void setSum(int sum) {
    this.sum = sum;
  }
}

class Summation implements Runnable
{
  private int upper;
  private Sum sumValue;

  public Summation(int upper, Sum sumValue) {
    this.upper = upper;
    this.sumValue = sumValue;
  }

  public void run() {
    int sum = 0;
    for (int i = 0; i <= upper; i++)
      sum += i;
    sumValue.setSum(sum);
  }
}
```

`Summation` 0'dan `upper`'a kadar olan sayıları toplar. `Sum` sınıfı, ortak değişkenin nasıl yönetileceğini göstermek için ayrı tutulmuş bir veri yapısıdır. Bir de bu sınıfları çağıran sürücü sınıf (driver class) vardır; yani üç sınıf kullanılır. Sürücü sınıf kullanıcıdan değeri alır, bir `Sum` nesnesi oluşturur, yeni bir `Thread` oluşturup `start()` eder ve iş bitince `join()` yapar. Hata olursa ekrana yazdırılır. Sürücü sınıfın kodu karelerde görülmedi.

> **Hocanın vurgusu:** `run()` doğrudan çağrılırsa yeni bir thread oluşmaz; thread `start()` ile başlatılır ve `start()` `run()`'ı kendisi çalıştırır.

### 3.5 Örtük thread oluşturma

Thread sayısı arttıkça thread'leri tek tek ya da döngüyle oluşturmak zahmetli olur. Üst seviye dillerde, çalışma zamanı kütüphaneleri ve derleyicilerle daha kolay yollar vardır:

- **Thread havuzları:** Java'nın concurrent paketinde "10 thread oluştur, her birine şu görevleri ata" denebilir; döngü yazmaya gerek kalmaz.
- **OpenMP:** C/C++'ta derleyici direktifleriyle çalışır. Bir döngünün önüne paralel çalışacağını söyleyen bir direktif konur. Normalde $n$ kez sırayla çalışacak döngü, sistemin verdiği thread sayısı kadar parçaya bölünür. Hocaya göre $n$ parçaya bölmek en iyisidir; ama $n$ thread müsait değilse $n/2$, $n/5$ gibi daha az parçayla çalışılır.
- **Grand Central Dispatch (GCD):** Bir kod bloğunun paralel çalıştırılmasını sağlar.

<!-- BELİRSİZ: OpenMP ve GCD slaytlarındaki kod karelerde görülmedi; yalnız sözlü anlatım var. -->

Hoca, thread oluşturmanın uygulamalar, programlama dilleri ve kütüphaneler sayesinde zor olmadığını, asıl ilgilendiğimiz şeyin temel problemler olduğunu söyledi.

## 4. Thread'lerle ilgili sorunlar

Slayttaki başlıklar (ekrandan, 00:30:00):

- `fork()` ve `exec()` sistem çağrılarının anlamı
- Sinyal işleme: senkron ve asenkron
- Hedef thread'in iptali: asenkron ya da ertelenmiş (deferred)
- Thread'e özel yerel bellek (thread-local storage)
- Zamanlayıcı aktivasyonları (scheduler activations)

### 4.1 fork() ve thread'ler

Bir proseste `fork()` yapıldığında iki proses oluşur. Hoca, `fork()`'tan önce beş thread oluşturulursa bunların hangi tarafta olacağını sordu. Bir öğrenci "ikisinde de" dedi; hoca da fork'tan önce tanımlanan bir `x` değişkeninin değeri iki prosese birebir kopyalandığı gibi thread'lerin de kopyalanacağını söyledi. Bu yüzden görev paylaşımı fork ve exec ile birleştirilecekse thread'lerin fork'tan önce mi, yoksa çocuk kısmında mı oluşturulacağına dikkat edilmelidir.

> **Ders sonrası not:** Hoca thread'lerin iki prosese de kopyalanacağını söyledi. Büyük olasılıkla burada bir genelleme yapıldı: ders kitabında (Silberschatz) bazı UNIX sistemlerinin iki tür `fork()` sunduğu anlatılır: biri bütün thread'leri kopyalar, diğeri yalnız `fork()`'u çağıran thread'i kopyalar. POSIX `fork()` çocuk proseste yalnız çağıran thread'i oluşturur. `fork()`'tan hemen sonra `exec()` çağrılacaksa bütün thread'leri kopyalamak gereksizdir.

### 4.2 Sinyaller, iptal, yerel bellek ve öncelik

Thread'lere sinyal gönderilebilir; örneğin bir thread işini bitirdiğinde sinyal üretebilir. Thread'ler arası haberleşme prosesler arası haberleşme gibi değildir, sinyallerle yapılır. Bunun senkron mu asenkron mu yapılacağı, bir thread'in iptalinin hemen mi yoksa ertelenmiş mi olacağı, thread'lerin yerel belleklerinin nasıl yönetileceği ve thread'lerin nasıl zamanlanacağı (bazılarının önceliği yüksek, bazılarınınki düşük olabilir) işletim sistemi yazılırken dikkat edilmesi gereken konulardır. Farklı işletim sistemlerinin sinyal işleme için farklı çözümleri vardır.

### 4.3 Hafif prosesler (lightweight process)

Çoka çok ve iki seviyeli modelde kullanıcı seviyesindeki bir thread'in kernel seviyesindeki bir thread'e bağlanması gerekir. Bunun için arada bir veri yapısı kullanılır ve buna hafif proses (lightweight process, LWP) denir. LWP'nin görevi bu ilişkiyi kurmaktır; bir anlamda sanal bir işlemci gibi davranır. Burada da sorular vardır: işletim sistemi kaç LWP oluşturmalı ve bunlar nasıl bir mantıkla çalışmalı? LWP hayali bir şey değildir; kendi bellek bölgesi vardır ve işlemciyi kullanır. Hoca, işletim sistemlerinin thread yapılarını nasıl sunduğunu ders kitabından okumayı önerdi.

## 5. Proses senkronizasyonuna giriş

Yeni konu "Chapter 5: Process Synchronization" başlığıyla açıldı (ekrandan, 00:35:00).

> **Hocanın vurgusu:** Proseslerin senkronizasyonu işletim sistemlerinin en hayati konularından biridir; hocaya göre zamanlamadan (scheduling) bile önemli olabilir.

İşi daha verimli yapmak için çok sayıda thread ve proses oluşturuyoruz. Prosesler kendi aralarında prosesler arası haberleşmeyle konuşuyor, thread'ler de sinyallerle ya da veri paylaşarak haberleşiyor. Ama haberleşelim ya da işi parçalara bölelim derken unutulmaması gereken bir şey vardır: bunların senkronize edilmesi gerekir.

### 5.1 Tren yolu benzetmesi

Hoca konuyu bir tren yolu benzetmesiyle açtı. Hızlı tren hatlarında genelde gidiş ve geliş için iki ayrı hat vardır. Ama öyle bir nokta olabilir ki (bir köprü, bir tünel) orada tek hat vardır ve başka çare yoktur. O bölge hem gidiş hem geliş için kullanılacaktır; facia olmaması için orayı dikkatli, senkron bir şekilde yönetmek gerekir.

Prosesler ya da thread'ler işlerinde paralel yürüyebilir, zaman paylaşımıyla eş zamanlı çalışabilir; bu çok çekirdekli ya da tek çekirdekli sistemde bir şekilde halledilir. Ama ortak bir kritik bölge üzerinde işlem yapılıyorsa orası dikkatle kullanılmalıdır. Konunun adı proses senkronizasyonu olsa da aynı şey thread senkronizasyonu için de geçerlidir.

### 5.2 Günlük örnekler

Son kullanıcıya yönelik bir bilet satış sistemi düşünelim. Bir bileti bir kişi alırken başkası ona erişememelidir. Satın alma anlık olmaz; kredi kartı bilgileri girilirken bir süre geçer. Bu kritik işlem süresince bir kaynağa yalnız bir thread'in erişmesi, yani eş zamanlılığın geçici olarak durdurulması gerekir. Normalde amacımız eş zamanlı çalışan program parçalarıdır; ama bazen bu işimize yaramaz ve onu bir süre durdurmamız gerekir.

Slayttaki arka plan maddeleri (ekrandan, 00:40:00):

- Prosesler eş zamanlı çalışabilir; her an kesilip yürütmeleri yarım kalabilir.
- Paylaşılan veriye eş zamanlı erişim veri tutarsızlığına yol açabilir.
- Veri tutarlılığını korumak, işbirliği yapan proseslerin sıralı (orderly) yürütülmesini sağlayan mekanizmalar gerektirir.

Hoca tahtaya bir yazıcı (W) ve birkaç okuyucu (R) çizdi. Bir kaynağa bir proses yazarken diğerleri okumak istesin. Örneğin bir e-ticaret uygulamasında birisi ürünü tanımlıyor (yazıyor), çok sayıda kişi bakıyor (okuyor) ve kaynak sınırlı. Bir şey yazılırken okuyucular beklemelidir. Okuyucuların da değiştirme yetkisi varsa, biri yazarken herkesin beklemesi gerekir. Bu tür bir problemde kimin önce bekleyeceği önemli değildir; otobüs koltuğu ya da uçak bileti gibi ilk ulaşan alır. Bazı sistemlerde bu kullanıcı seviyesinde yer geçici olarak "alınmış" gösterilip başka bir sayfaya geçilerek çözülür; hocaya göre bu tam bir çözüm değildir. Gerçek çözümde kaynak serbest bırakılana ya da iptal edilene kadar başka bir proses ya da thread ona erişememelidir.

Sıralı yürütmenin başka bir türü de şudur: dört proses ya da thread olsun ve bir kod bölgesini önce 2., sonra 3., sonra 1., sonra 4. çalıştırmak zorunda olsun. Bu tür eş zamanlılık yapılarını hem işletim sistemi hem de kullanıcı seviyesinde programlama dilleri sunmalıdır.

## 6. Yarış durumu

### 6.1 Üretici-tüketici problemindeki sayaç

Daha önce görülen üretici-tüketici probleminde ortak bir tampon (buffer) vardır. Slayta göre tamponların hepsini dolduran bir çözüm için dolu tampon sayısını tutan bir `counter` tamsayısı kullanılır; başlangıçta 0'dır, üretici yeni bir ürün ürettikten sonra artırır, tüketici bir ürün tükettikten sonra azaltır (ekrandan, 00:40:00).

Üretici tampon doluysa bekler; değilse ürünü tamponun `in` gözüne yazar, `in`'i bir artırır ve `counter`'ı artırır. Tüketici tarafının slayttaki kodu (ekrandan, 00:45:00):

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

Bu iki parça, global `counter` değişkenini paylaşan çok thread'li bir programın iki fonksiyonu olabilir. Ya da `producer` ve `consumer` iki ayrı proses olup `counter`'ı paylaşılan bellek ya da mesaj geçirme ile paylaşabilir. İki durumda da aynı sorun çıkar.

### 6.2 counter++ tek bir makine komutu mu?

Hoca komut döngüsünü hatırlattı: komut getirilir (fetch), çözülür (decode), yürütülür (execute) ve sonuç belleğe geri yazılır (write back). Sonra C kodundaki `counter++`'ın tek bir makine komutu olup olmadığını sordu. Tek komut olsaydı sorun olmazdı.

Bunu göstermek için tarayıcıda Compiler Explorer'ı (godbolt.org) açtı (ekrandan, 00:50:00). Ekrandaki kaynak kod şuydu:

```c
void square() {
    int num;
    num++;
    //return num;
}
```

x86-64 gcc ile derlenen kodda önce `num`'ın bellekteki yeri bir register'a taşınıyor, sonra bir ekleniyor, sonra sonuç belleğe geri yazılıyordu; derleyici ayarı değiştirilince bu iki satıra indi. MIPS derleyicisinde durum daha karmaşıktı: bir yükleme (load), bir toplama (add) ve belleğe geri yazma. ARM'da da üç parça vardı. x86 gcc'nin bir sürümü ise işi tek komutla, bellek üzerinde doğrudan artırarak yaptı; hoca bunun makinede artırma/azaltma komutu bulunmasından kaynaklandığını ve bir şans olduğunu söyledi. Genel durumda ise üç adım vardır:

1. Sayacı bellekten işlemciye getir.
2. İşlemcinin içinde bir artır.
3. Artırılmış değeri belleğe geri yaz.

<!-- BELİRSİZ: Compiler Explorer'daki assembly çıktılarının tamamı karelerde okunmadı; yalnız x86-64 gcc 7.3 çıktısında "PTR [rbp-4], 1" parçası görülüyor. -->

> **Ek bilgi (derste anlatılmadı):** Büyük olasılıkla bilinmesi gereken bir ayrıntı: x86'da tek bir `add` ya da `inc` komutunun bellek işleneniyle çalışması, çok çekirdekli sistemlerde onu otomatik olarak atomik yapmaz. Komut içeride yine oku-değiştir-yaz adımlarından oluşur ve başka bir çekirdek araya girebilir. Atomiklik için `lock` öneki gerekir.

### 6.3 Araya girme senaryosu

Slayttaki tanım (ekrandan, 00:55:00):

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

Her makine komutu kendi içinde bölünemez. Ama işletim sistemi hangi anda hangi thread'in çalışacağını belirler ve bundan emin olamayız. Tek satırlık C kodu arkada üç satıra dönüştüğü için işletim sistemi önce birine "söz" verip birkaç komut çalıştırabilir, sonra öbürüne geçebilir. Slayttaki senaryo, başlangıçta `count = 5` iken:

| Adım | Kim | İşlem | Sonuç |
|---|---|---|---|
| S0 | üretici | `register1 = counter` | register1 = 5 |
| S1 | üretici | `register1 = register1 + 1` | register1 = 6 |
| S2 | tüketici | `register2 = counter` | register2 = 5 |
| S3 | tüketici | `register2 = register2 - 1` | register2 = 4 |
| S4 | üretici | `counter = register1` | counter = 6 |
| S5 | tüketici | `counter = register2` | counter = 4 |

Register1'de 6 vardır ama bellekte hâlâ 5 durmaktadır; tüketici bellekten yine 5'i getirir ve 4 yapar. Bellekte o anda bakan biri önce 6, çok kısa süre sonra 4 görür. Oysa beklenen sonuç 5'tir: önce üretici çalışırsa 5 → 6 → 5, önce tüketici çalışırsa 5 → 4 → 5 olur. Bir üretim ve bir tüketimin sonunda her durumda 5 görülmelidir. Bu senaryo ve sıralı çalıştırma python ile canlandırılarak kontrol edildi (araya girmeli: 6 sonra 4; sıralı: 5).

İki proses ya da thread'in ortak bir kaynak üzerinde çalışırken sonucun çalışma sırasına bağlı olduğu bu duruma **yarış durumu (race condition)** denir. Yarış durumunun oluştuğu program parçasına ilişkin probleme de **kritik bölge problemi (critical section problem)** denir.

> **Hocanın vurgusu:** Kritik bölgede üzerinde işlem yapılan veri paylaşılan veridir. Bazı kaynaklar ve bazı anlatımlar bunu, muhtemelen bir çeviri hatası yüzünden, "paylaşılamaz veri" diye verir. Değişkenler paylaşılamaz olsaydı (biri A'yı, öbürü B'yi işleseydi) zaten yarış durumu olmazdı.

## 7. Kritik bölge problemi ve üç şart

### 7.1 Genel tanım

Slayttaki tanım (ekrandan, 01:00:00):

- $n$ prosesli bir sistem $\{p_0, p_1, \dots, p_{n-1}\}$ olsun.
- Her prosesin bir kritik bölge kod parçası vardır. Proses burada ortak değişkenleri değiştiriyor, bir tabloyu güncelliyor ya da dosyaya yazıyor olabilir.
- Bir proses kritik bölgesindeyken başka hiçbir proses kendi kritik bölgesinde olamaz.
- Kritik bölge problemi, bunu sağlayacak bir protokol tasarlamaktır.
- Her proses kritik bölgeye girmek için giriş bölümünde (entry section) izin ister; kritik bölgeyi bir çıkış bölümü (exit section), onu da kalan bölüm (remainder section) izler.

Üretici-tüketicide tüketicinin kritik bölgesi `counter--`, üreticininki `counter++`'dır. Üçüncü bir proses `counter`'ı ikiye bölse onun da kritik bölgesi o olurdu. Her prosesin kritik bölgedeki algoritması farklı olabilir, ama hepsi ortak bir değişken üzerinde çalışır. Bu kod kernel'in bir parçası, bir oyun, bir e-ticaret ya da banka uygulaması olabilir; bütün durumlarda aynı tehlike vardır. Hoca bir banka örneği verdi: bir kişinin hesabına ATM'den, telefon bankacılığından ya da havaleyle aynı anda para gelebilir. Kişinin vadesi geçmiş bir borcu varsa, gelen para hangi kanaldan gelirse gelsin kullanıcıya kullandırılmadan hemen borca aktarılmalıdır. Farklı kanallardan gelen işlemleri yürüten prosesler ya da thread'ler senkronize değilse bu anlık olarak doğru yapılamaz.

Her $P_i$ prosesi için genel yapı bir `do { ... } while (true);` döngüsüdür; döngü olmasının nedeni her prosesin kritik bölgede en az bir kez, istenirse birden fazla kez çalışabilmesidir. Örneğin $P_5$ kritik bölgedeyse "ben kritik bölgedeyim" diye diğerlerine bir bildirim yapmalı, onlar da kendi kritik bölgelerine girmemelidir.

### 7.2 turn değişkenli basit algoritma

Slayttaki algoritma (ekrandan, 01:20:00):

```c
do {
    while (turn == j);
        critical section
    turn = j;
        remainder section
} while (true);
```

Ortak bir `turn` değişkeni vardır. Hoca bunu bir kibarlık olarak anlattı: $P_i$ "sıra karşıdakindeyse beklerim" der. Satırın sonundaki noktalı virgül döngünün gövdesinin boş olduğunu, yani beklemeyi gösterir; hoca bunu bir öğrenciye sordu ve öğrenci "bekletiyor" diye cevap verdi. Sıra karşıda değilse $P_i$ kritik bölgeye girer, çıkarken sırayı $P_j$'ye verir. $P_j$'nin kodunda `j` yerine `i` yazar.

İkiden fazla proses olursa (P, I, J, K, L, ...) koşulun genişletilmesi gerekir: `turn == j || turn == k || turn == l ...`. Hoca burada asıl soruyu sordu: bu eşitlik kontrolleri tek bir makine komutuyla yapılabilir mi? Tek bir karşılaştırma bile çoğu işlemcide tek komutla yapılamıyorsa $n$ karşılaştırma hiç yapılamaz. Bu yüzden hocaya göre bu çözüm kritik bölge problemine tam bir çözüm değildir.

> **Hocanın vurgusu:** Burada şansa yer yoktur. "Beş prosesin aynı anda kritik bölgeye girmeye denk gelme ihtimali çok düşük, bu kadar uğraşmayalım" denemez; bu kod hem işletim sisteminin kernel'ine hem normal programlara yazılır ve doğruluk garanti edilmelidir.

> **Ders sonrası not:** Hoca bu algoritmanın karşılıklı dışlamayı garanti etmediğini söyledi. Büyük olasılıkla ilerleme şartıyla karıştı; ders kitabına göre `turn` ile katı sırayla geçiş karşılıklı dışlamayı sağlar, çünkü `turn` aynı anda yalnız bir değer taşır. Sağlamadığı şart ilerlemedir: sıra kendisinde olan proses kritik bölgeye girmek istemezse, girmek isteyen öbür proses de giremez.

### 7.3 Üç şart

Bilimsel çalışmalarla ortaya konmuş kriterlere göre bir çözüm şu üç şartı sağlamalıdır.

- **Karşılıklı dışlama (mutual exclusion).** "Exclusion" dışlama, hariç tutma demektir. $P_i$ kritik bölgesinde çalışıyorsa diğer prosesler kendi kritik bölgelerinde bulunamaz; başka işler yapabilirler.
- **İlerleme (progress).** Kritik bölgede çalışan hiçbir proses yoksa ve bazı prosesler girmek istiyorsa, bunlar arasından seçim hızlıca, süresiz ertelenmeden yapılmalı ve bekleyenlerden biri kritik bölgeye girmelidir. Hoca bunu kilitlenmeyle ilişkilendirdi: karşılıklı dışlama sağlanmış ama hiç kimse çalışmıyor, girmek isteyenler de giremiyorsa sistem kilitlenir. Birinin girip işini yapıp çıkması gerekir ki sıra diğerlerine gelsin ve ilerleme sürsün.
- **Sınırlı bekleme (bounded waiting).** Kritik bölgeye giremeyen bir proses bir süre bekler, ama bu bekleme sonsuza kadar sürmemelidir. Hocanın deyişiyle her prosese "ben de bir gün kritik bölgeye girebileceğim" diye güvence verilmelidir.

### 7.4 İşletim sisteminde kritik bölge

Slayttaki maddeler (ekrandan, 01:30:00): kernel'in kesintili ya da kesintisiz olmasına göre iki yaklaşım vardır.

- **Kesintili (preemptive):** kernel modda çalışan bir prosesin kesilmesine izin verilir.
- **Kesintisiz (non-preemptive):** proses kernel moddan çıkana, bloklanana ya da işlemciyi gönüllü bırakana kadar çalışır. Kernel modda yarış durumundan büyük ölçüde arınmıştır.

Bu durumlara göre algoritmik çözümler önerilmiştir. Peterson çözümü bunlardan özelleşmiş bir tanesidir, ama genele uymaz. Algoritmik yöntemlerin çoğu genele uymadığı için ikinci yaklaşım donanım çözümleri olmuştur: yazılım çözümleri (software solution) ve donanım çözümleri (hardware solution).

## 8. Yazılım çözümleri: Dekker ve Peterson

### 8.1 Dekker algoritmasının gelişimi

Hoca bu bölüm için başka bir slayt setine geçti. Dijkstra iki proses için karşılıklı dışlamayı sağlayan bir algoritma tarif etmiştir ve bu algoritma Hollandalı matematikçi Dekker'in çözümüne dayanır. Dekker algoritması aşamalı gelişmiştir: tasarımcı üç şarttan birini sağlarken öbürünü sağlayamadığını görüp sürekli düzeltme yapmıştır.

**Birinci deneme** (ekrandan, 01:35:00):

```c
/* PROCESS 0 */                    /* PROCESS 1 */
while (turn != 0)                  while (turn != 1)
    /* do nothing */ ;                 /* do nothing */;
/* critical section */;            /* critical section */;
turn = 1;                          turn = 0;
```

Bu, az önceki `turn` çözümüdür. Hoca `turn`'ü bir turnikeye benzetti: proses 0 için `turn != 0` ise (yani `turn == 1`) hiçbir şey yapmadan bekler; değilse kritik bölgeye girer ve çıkarken `turn = 1` yapar. Hocaya göre kontrol tek seferde yapılamadığı için karşılıklı dışlama tam sağlanmaz (bu konudaki ders sonrası not yukarıda, 7.2'dedir).

**İkinci deneme** (ekrandan, 01:35:00):

```c
/* PROCESS 0 */                    /* PROCESS 1 */
while (flag[1])                    while (flag[0])
    /* do nothing */;                  /* do nothing */;
flag[0] = true;                    flag[1] = true;
/*critical section*/;              /* critical section*/;
flag[0] = false;                   flag[1] = false;
```

Tek ortak değişken yerine iki gözlü bir `flag` dizisi kullanılır; her proses kendi gözüyle "kritik bölgedeyim ya da değilim" bilgisini verir. Bu bir bayrak mantığıdır. Proses 0, `flag[1]` doğruysa (karşı taraf kritik bölgedeyse) bekler; değilse kendi bayrağını kaldırıp girer ve çıkarken indirir. Sorun şudur: başlangıçta iki bayrak da `false` olsun. İki proses de kontrolü çok hızlı arka arkaya yaparsa ikisi de `false` görür, ikisi de bir alt satıra iner, bayraklarını kaldırır ve ikisi de aynı anda kritik bölgeye girer. Kontrol ve atama bölünemez işlemler değildir; makine kodunda iki-üç komuta karşılık gelir ve biri diğerini kontrol edene kadar ikisi de geçebilir.

**Üçüncü deneme.** Bayrak kontrolden önce kaldırılır: proses 0 önce `flag[0] = true` yapar, sonra `flag[1]` doğruysa bekler; proses 1 de simetriğini yapar. Bu sürüm diğerini bekletebilir, karşılıklı dışlama açısından avantajı vardır. Ama iki bayrak aynı anda `true` olursa ikisi de `while` döngüsünde takılır kalır; bu sefer sınırlı bekleme bozulur ve hiçbiri kritik bölgeye giremez.

**Dördüncü deneme.** Bekleme sırasında proses kendi bayrağını önce `false` yapar, bir süre bekler, sonra yeniden `true` yapar; böylece karşı tarafa girme fırsatı verir. Hocaya göre aynı sorun yine sürer.

<!-- BELİRSİZ: üçüncü ve dördüncü denemelerin slaytı karelerde görülmedi; açıklama altyazıdan kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Stallings'in kitabında üçüncü denemenin sorunu kilitlenme (deadlock), dördüncü denemenin sorunu ise karşılıklı nezaket (livelock) olarak adlandırılır. Dördüncü denemede iki proses bayraklarını aynı tempoda indirip kaldırırsa ikisi de sonsuza kadar birbirine yol verebilir; bu olasılık düşüktür ama sıfır değildir.

**Son hali: Dekker algoritması** (ekrandan, 01:40:00):

```c
boolean flag [2];
int turn;
void P0()
{
    while (true) {
        flag [0] = true;
        while (flag [1]) {
            if (turn == 1) {
                flag [0] = false;
                while (turn == 1) /* do nothing */;
                flag [0] = true;
            }
        }
        /* critical section */;
        turn = 1;
        flag [0] = false;
        /* remainder */;
    }
}
void P1( )
{
    while (true) {
        flag [1] = true;
        while (flag [0]) {
            if (turn == 0) {
                flag [1] = false;
                while (turn == 0) /* do nothing */;
                flag [1] = true;
            }
        }
        /* critical section */;
        turn = 0;
        flag [1] = false;
        /* remainder */;
    }
}
void main ()
{
    flag [0] = false;
    flag [1] = false;
    turn = 1;
    parbegin (P0, P1);
}
```

Hem bayrak hem `turn` kullanılır. Başlangıçta iki bayrak `false`, `turn = 1`'dir. Proses önce girmek istediğini bildirmek için kendi bayrağını `true` yapar. Sonra karşı tarafın bayrağını kontrol eder; karşı taraf da istiyorsa ve sıra karşı taraftaysa kendi bayrağını indirip sıra kendisine gelene kadar bekler, sonra bayrağını yeniden kaldırır. Kritik bölgeden çıkarken sırayı karşıya verir ve bayrağını indirir. Bu, bütün ihtimallerin önünü kapatan, karşılıklı dışlamayı sağlayan bir yazılım çözümüdür.

Hoca sonra bu çözümün sıkıntısını sordu. Cevap genişletilebilirliktir: beş proses olsaydı `flag` beş elemanlı olurdu ve içteki `while` döngülerinde proses 0, diğer dört prosesin bayraklarını tek tek kontrol etmek zorunda kalırdı; bayrakların atanması da buna göre genişlerdi. Yapılmak istenen asıl iş (kritik bölgedeki ortak değişkene yazmak) küçücük bir kısımdır; oraya gelene kadar bir sürü işle uğraşılır. Dekker iki proses için çözüm üretir ama karmaşıktır ve genelleştirilemez; bu yüzden pek tercih edilmemiştir.

### 8.2 Peterson çözümü

Peterson algoritması da yazılımsal bir çözümdür ve onun da kısıtı iki proses ya da iki thread için çalışmasıdır. Slayttaki kod (ekrandan, 01:45:00):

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

Bu çözümde makinenin `load` ve `store` komutlarının atomik, yani kesmeyle bölünemez olduğu kabul edilir. `load` bellekteki bir veriyi işlemcideki bir register'a yükler, `store` tersini yapar. Komut getirilip çözülüp yürütülüp geri yazılana kadar bölünmez kabul edilir; bu sayede `while` döngüsündeki tutarlılık sağlanır.

`turn` kritik bölgeye kimin gireceğini gösterir. `flag[i] == true` ise $P_i$ kritik bölgeye girmeye hazırdır. $P_i$ kendi bayrağını `true` yapar ("girmeye hazırım"), ama önceliği karşıya verir (`turn = j`). $P_j$ kritik bölgede değilse ya da sıra $P_j$'de değilse $P_i$ kritik bölgeye girer; aksi halde döngüde bekler. Çıkarken bayrağını `false` yapar.

Üç şartın kontrolü:

- **Karşılıklı dışlama:** $P_i$ yalnız `flag[j] == false` ya da `turn == i` ise girer. Bu ikisinden biri sağlandığında girebilir; `turn` aynı anda iki değer alamadığı için iki proses birlikte giremez.
- **İlerleme:** kritik bölgeye girmek istemeyen bir proses öbürünün girmesine engel olmaz; kimse boşuna bekletilmez.
- **Sınırlı bekleme:** hocaya göre ilerleme sağlandığı için iki prosesli durumda sınırlı bekleme de sağlanır. Çok prosesli durumda sınırlı bekleme ilerlemeyle doğrudan ilişkili değildir.

Peterson iki proses ya da iki thread için mümkündür, daha fazlası için değildir.

## 9. Donanım desteği: atomik komutlar

### 9.1 Kilit fikri

Hoca, yazılımla sağlanamıyorsa donanımla nasıl sağlanacağını ve "donanımdan kasıt ne olabilir" diye sordu. Cevap makine komutlarıdır: Peterson'da `load` ve `store`'un bölünemez olduğunu kabul ettik; donanım çözümleri de başka bölünemez komutlara dayanır.

Slayttaki maddeler (ekrandan, 01:50:00):

- Birçok sistem kritik bölge kodunu uygulamak için donanım desteği sunar.
- Aşağıdaki bütün çözümler kilitleme (locking) fikrine dayanır: kritik bölgeler kilitlerle korunur.
- Tek işlemcilerde kesmeler kapatılabilir; o anda çalışan kod kesilmeden yürür. Ama bu çok işlemcili sistemlerde genelde çok verimsizdir; bunu kullanan işletim sistemleri iyi ölçeklenmez.
- Modern makineler özel atomik donanım komutları sunar. Atomik, kesilemez demektir. Bu komutlar ya bir bellek sözcüğünü test edip değer atar ya da iki bellek sözcüğünün içeriğini değiştirir (swap).

Kilide (lock) sahip olan kritik bölgeye girme hakkına sahiptir. Tek işlemcili sistemde $P_i$ kritik bölgedeyken kesmeler kapatılırsa başka proses kesme ile araya giremez ve kritik bölgeye giremez. Hoca bunun iki sakıncasını söyledi: işletim sisteminin ayrıcalıklarına sahip olmayı gerektirir; ayrıca çok işlemcili sistemde diğer işlemciler boşta kalır ve işlemci kullanımı düşer. İşletim sistemleri çok işlemcide verimi artırmayı hedeflediği için bu, hedefin tam tersidir.

Atomik komutlarla bir bellek bölgesi üzerinde bölünemez şekilde set ya da reset yapılır, ya da iki değer yer değiştirilir. Hoca birçok mikroişlemcide bulunan bit test (`BTS`) ve değiş tokuş (`XCHG`) komutlarını örnek verdi.

Kilitlerle çözümün genel akışı şöyledir: kritik bölgeye girmek isteyen $n$ prosesten her biri kilidi elde etmeye çalışır; kilidi alan kritik bölgeye girer, işi bitince kilidi bırakır ve diğer işlerine devam eder. Kilidi almak için önce kilidin başkasının elinde olup olmadığı test edilmelidir.

### 9.2 Bir makine komutu ne kadar "yetenekli" olabilir?

Test-and-set'e geçmeden önce hoca iki komutu karşılaştırdı: `MOV AX, 5` ve AX'e BX'in gösterdiği adresteki veriyi getiren bir `MOV`. Hangisinin daha yetenekli olduğunu sordu. Bir öğrenci ikincisi dedi, çünkü BX'in gösterdiği adrese gidip daha fazla iş yapıyor. Hoca onayladı: ikincisi önce BX'in içine bakar, sonra o adrese gider, oradaki veriyi AX'e getirir. Birincisi yalnız 5 değerini (0101 gibi birkaç bit) AX'e aktarır. Test-and-set de bu anlamda çok "yetenekli" bir komuttur: birkaç adımı tek, bölünemez bir makine komutunda yapar.

<!-- BELİRSİZ: ikinci MOV komutunun tam yazımı karelerde görülmedi; altyazıda yalnız "Bx olsun" geçiyor, büyük olasılıkla MOV AX, [BX]. -->

### 9.3 test_and_set

Slayttaki tanım C koduna benzer, ama hoca bunun aslında bir makine komutu olduğunu, göstericinin yalnız referansı göstermek için kullanıldığını vurguladı. Komut hedefin gösterdiği değeri alıp saklar, hedefi `true` yapar ve saklanan eski değeri döndürür. Bunu tek seferde, bölünemez yapar.

Kilitle kullanımı (ekrandan, 01:55:00):

```c
do {
    while (test_and_set(&lock))
        ; /* do nothing */
        /* critical section */
    lock = false;
        /* remainder section */
} while (true);
```

Paylaşılan boolean `lock` başta `false` olmalıdır. Hoca adımları öğrencilere sorarak yürüttü:

- `lock = false` iken `test_and_set(&lock)` eski değeri, yani `false` döndürür. `while (false)` döngüsüne girilmez, beklenmez ve kritik bölgeye geçilir.
- Bu sırada `lock`'ın değeri `true` olmuştur, çünkü komut hedefi her zaman `true` yapar.
- Başka bir proses aynı döngüye gelirse `test_and_set` `true` döndürür ve `lock` yine `true` kalır; bu proses kritik bölgeye giremez, döngüde bekler. "True gönderip true alır."
- Kritik bölgedeki proses çıkarken `lock = false` yapar. Bekleyen prosesin sonraki `test_and_set` çağrısı `false` döndürür, kilidi yeniden `true` yapar ve bu proses kritik bölgeye girer.

Hoca bu yüzden beklemenin sınırsız olmadığını söyledi: kritik bölgedeki proses çıkarken kilidi bıraktığı için bekleyen proses girebilir. `lock`'ın başta `false` olması, kritik bölgede o anda çalışan proses olmadığı anlamına gelir.

### 9.4 compare_and_swap

Slayttaki tanım (ekrandan, 02:00:00):

```c
int compare_and_swap(int *value, int expected, int new_value) {
    int temp = *value;

    if (*value == expected)
        *value = new_value;
    return temp;
}
```

1. Atomik olarak çalışır.
2. `value` parametresinin orijinal değerini döndürür.
3. `value`'ya `new_value` değerini yalnız `value == expected` ise atar; yani değiş tokuş yalnız bu koşulda olur.

Hoca komutun iki iş yaptığına dikkat çekti: hem bir değer döndürür hem de gösterici üzerinden bir atama yapar. Mantık test-and-set'e benzer: orijinal değer alınır ve döndürülür.

Kilitle kullanımı (ekrandan, 02:05:00):

```c
do {
    while (compare_and_swap(&lock, 0, 1) != 0)
        ; /* do nothing */
    /* critical section */
    lock = 0;
    /* remainder section */
} while (true);
```

Paylaşılan tamsayı `lock` başta 0'dır. İlk gelen proses `compare_and_swap(&lock, 0, 1)` çağırır: `*lock` 0'dır, beklenen değer de 0 olduğu için `lock` 1 yapılır ve eski değer 0 döndürülür. `0 != 0` yanlış olduğu için döngüden çıkılır ve kritik bölgeye girilir; bu prosesin kilide sahip olduğu anlamına gelir. Başka bir proses aynı kodu çalıştırırsa `lock` 1 olduğu için atama yapılmaz, 1 döner ve proses bekler. Kritik bölgeden çıkan proses `lock = 0` yapar.

> **Ders sonrası not:** Hoca bir yerde komutun beklenen değer eşleşince "1'i return ettiğini" söyledi. Slayttaki tanıma göre komut her zaman orijinal değeri (`temp`) döndürür; kilidi alan proses için bu 0'dır, `lock` ise 1 olur. Bu davranış python ile canlandırılarak kontrol edildi (ilk çağrı 0 döndürür ve `lock` 1 olur; ikinci çağrı 1 döndürür).

### 9.5 Sınırlı bekleme de sağlayan çözüm

Yukarıdaki iki çözüm karşılıklı dışlamayı sağlar. Hoca, $n$ proseste hem karşılıklı dışlamayı hem sınırlı beklemeyi test-and-set ile sağlayan bir çözüm de gösterdi: $i$. prosesin beklediğini göstermek için `waiting[i]` `true` yapılır, bir de `key` değişkeni kullanılır. Bekleyen proses anahtarı aldığında `waiting` durumu `false` yapılır ve kritik bölgeye girilir; diğerlerinin aynı anda girememesi için kilit ve `waiting` değerleri buna göre ayarlanır.

<!-- BELİRSİZ: bu slaytın kodu karelerde görülmedi; açıklama altyazıdaki kısa anlatımdan kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki bu algoritmada çıkış bölümünde, çıkan proses `waiting` dizisini döngüsel sırayla ($i+1, i+2, \dots$) tarar ve bekleyen ilk prosesin `waiting` değerini `false` yaparak sırayı doğrudan ona verir; bekleyen yoksa `lock = false` yapar. Böylece her proses en fazla $n-1$ tur bekler.

## 10. Mutex kilitleri ve spinlock

### 10.1 Mutex kilitleri

Test-and-set ya da compare-and-swap normal program yazarken doğrudan kullanılabilir mi? C dilinde assembly kodu çağırmak mümkündür, ama başka dillerde makine koduna doğrudan erişmek kolay değildir. Bunun yerine özellikle uygulama programcıları için daha kolay kullanılan mutex kilitleri vardır. Mekanizma aynıdır; yalnız daha üst seviyededir. Hoca bunu `printf` ve `scanf`'e benzetti: bunları yazarken makine kodlarını doğrudan kullanmayız, sistem çağrılarını kullanırız; mutex de bir anlamda böyle bir API'dir. Arka planda yine makine komutları vardır.

Kritik bölgeye girerken `acquire()`, çıkarken `release()` çağrılır. Kilit, sahip olunup olunmadığını gösteren bir boolean değişkendir; `acquire` ve `release`'in atomik olduğu kesindir. Hocanın anlatımına göre `available` adlı bir değişken kullanılır: kilit kullanımdaysa `acquire` bekler, değilse `available`'ı `false` yapıp kilidi alır ve kritik bölgeye girilir. `release` `available`'ı `true` yapar.

<!-- BELİRSİZ: acquire() ve release() kodunun slaytı karelerde görülmedi; açıklama altyazıdan kuruldu. -->

### 10.2 Spinlock

Hoca, test-and-set, compare-and-swap ya da mutex'teki `acquire` ile beklerken prosesin hangi durumda olduğunu sordu ve beş durumlu proses modelini hatırlattı: yeni (new), hazır (ready), çalışıyor (running), bekliyor (waiting) ve sonlandı (terminated). Bir öğrenci "running sayılır, çünkü aktif olarak çalışıyoruz" dedi. Hoca da işlemciden çıkılmadıkça aslında running durumda olunduğunu söyledi.

Kilit gelene kadar boş döngüde yapılan bu beklemeye **döndürmeli kilit (spinlock)** denir. Proses running durumundan bir kesmeyle ya da işletim sistemi tarafından waiting durumuna alınsaydı, sonra yeniden ready durumuna geçip ready kuyruğuna girmesi gerekirdi. Bu ciddi bir zaman kaybıdır. Hoca bunu bir benzetmeyle anlattı: anahtarı almak için zaten sırada bekleyen birine "sırada bekleme, git 15 dakika dolaş gel" demek gibidir. Gerçek hayatta makul olabilir, ama geri dönüldüğünde anahtarı yine alamama ihtimali vardır; o zaman yine mi gidilecek? Spinlock'ta proses waiting'e alınmaz, boş döngüde dönmeye devam eder ve kilit serbest kalır kalmaz onu almaya çalışır.

**Soru:** Beklerken boş dönülüyor; kuyrukta çok sayıda proses (örneğin 150-200) aynı mutex'i bekliyorsa bu sorun olmaz mı?

**Cevap:** Hoca bunun sınırlı beklemeyi sağlayan bir yapı olduğunu, sonsuza kadar beklenmediğini söyledi. Ama açlık olabilir: 100 proses bekleyip durur ve bazılarına bir türlü sıra gelmeyebilir. İşletim sistemi işlemciyi ve belleği nasıl adil paylaştırıyorsa mutex kilitlerini de adil paylaştırmalıdır; işletim sistemleri bunun için farklı planlama çözümleri kullanır.

> **Ders sonrası not:** Hoca basit mutex'in sınırlı beklemeyi sağladığını söyledi. Büyük olasılıkla bu, kilidi işletim sisteminin adil paylaştırdığı varsayımına dayanıyor; ders kitabına göre yalnız `available` değişkeniyle yapılan basit spinlock karşılıklı dışlamayı sağlar, ama sınırlı beklemeyi kendiliğinden garanti etmez; hangi prosesin kilidi alacağı yarışa bağlıdır. Sınırlı bekleme için 9.5'teki gibi ek yapı gerekir.

> **Ek bilgi (derste anlatılmadı):** Spinlock, beklemenin kısa olacağı durumlarda, özellikle çok çekirdekli sistemlerde avantajlıdır; çünkü bağlam değiştirme (context switch) maliyeti yoktur. Bekleme uzunsa döngü işlemci zamanını boşa harcar; bu durumda prosesi bloklayan bir yapı daha uygundur.

## 11. Semaforlar

### 11.1 Demiryolu semaforu

Semafor aslında demiryollarında kullanılan mekanik bir sistemdir. Genelde gidiş ve geliş hatları ayrıdır, ama bir deniz, nehir ya da tünel geçişinde tek hat kullanmak gerekir. Trenlerin kafa kafaya çarpışmaması için tünelin iki girişine birer ışık konur: kırmızı yanıyorsa tünele girmeden beklenir, yeşilse tünel serbesttir. Aslında bir bayraktır.

Semafor daha özelleşmiş bir yöntemdir ve iki türlü kullanılır. 0-1 olarak kullanılırsa mutex kilidinin aynısıdır. Sayan semafor (counting semaphore) ise herhangi bir tamsayı değeri alabilir ve başka amaçlar için de kullanılır; örneğin dersin başında anlatılan "önce 2, sonra 3, sonra 1, sonra 4 çalışsın" gibi sıralı bir senkronizasyon sağlanabilir. Kilit mantığında ise kim önce kilide ya da semafora sahip olduysa o çalışır, diğerleri bekler; burada bir sıra zorunluluğu yoktur.

### 11.2 Tanım

Slayttaki tanım (ekrandan, 02:10:00):

- Mutex kilitlerinden daha gelişmiş yollar sunan bir senkronizasyon aracıdır.
- Semafor $S$ bir tamsayı değişkendir.
- Yalnız iki bölünemez (atomik) işlemle erişilir: `wait()` ve `signal()`; bunların ilk adları `P()` ve `V()`'dir.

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

`wait` mutex'teki `acquire`'a, `signal` da `release`'e karşılık gelir. P, Hollandaca "proberen" (denemek, test etmek) sözcüğünden; V, "verhogen" (artırmak) sözcüğünden gelir; bu adlar Dijkstra'nın ilk makalesindedir. `wait`'te $S \le 0$ ise beklenir; $S$ ancak sıfırdan büyükse beklenmeden $S$ bir azaltılır. Bu bölünemez bir işlemdir ve kilide sahip olmak gibi semafora sahip olunur. `signal` içinde $S$ bir artırılır.

### 11.3 Sayan ve ikili semafor, sıralama örneği

Slayttaki maddeler (ekrandan, 02:15:00):

- **Sayan semafor:** tamsayı değeri sınırsız bir aralıkta değişebilir.
- **İkili semafor:** değer yalnız 0 ile 1 arasında değişir; mutex kilidiyle aynıdır.
- Çeşitli senkronizasyon problemlerini çözebilir.
- Sayan semafor $S$, ikili semaforlarla uygulanabilir.

Sıralama örneği: $P_1$ ve $P_2$ iki proses olsun ve $S_1$ kod parçası $S_2$'den önce çalışmak zorunda olsun. Hoca, burada $S_1$ ve $S_2$'nin semafor değil program parçaları olduğunu, kritik bölge mantığıyla düşünülmemesi gerektiğini belirtti. 0 değeriyle başlatılan `synch` adlı bir semafor oluşturulur:

```text
P1:
    S1;
    signal(synch);

P2:
    wait(synch);
    S2;
```

İki senaryo vardır:

- **Önce P1 çalışırsa:** $S_1$ yürütülür, `signal(synch)` ile `synch` 1 olur. Sonra P2'nin `wait(synch)`'i beklemez, `synch`'i 0 yapar ve $S_2$ çalışır.
- **Önce P2 çalışırsa:** `synch` 0 olduğu için `wait(synch)`'te beklenir ve ilerlenemez. P1'e sıra gelince $S_1$ yürütülür, `signal(synch)` `synch`'i 1 yapar ve P2 devam edip $S_2$'yi çalıştırır.

Her koşulda önce $S_1$, sonra $S_2$ çalışır. Hoca bunun üç proses için 0-1-2 gibi değerlerle genelleştirilebileceğini söyledi. Karşılıklı dışlamada ise semafor, `acquire` ve `release` yerine `wait` ve `signal` ile aynı şekilde kullanılır.

### 11.4 Meşgul beklemesiz semafor uygulaması

Semafor uygulanırken iki prosesin aynı semafor üzerinde `wait` ya da `signal`'ı aynı anda yürütememesi garanti edilmelidir. Yani semafor değişkeninin kendisi de ayrı bir kritik bölge problemi olarak ele alınmalıdır; yoksa bir problemi çözerken kendimize yeni bir problem çıkarırız.

Meşgul bekleme (busy waiting) olmadan bir semafor uygulamak için semaforla birlikte bir değer (`value`) ve semafora sahip olmak isteyen bekleyen proseslerin listesi (bir kuyruk gibi) tutulur. Biri semafora sahipken diğerleri bekler; semaforu bırakan proses diğerlerine haber vermelidir. Bu ancak bu kuyrukla sağlanır. İki işlem vardır:

- `block()`: semafor bir prosesin elindeyse, bekleyen prosesi bloklar.
- `wakeup(P)`: bloklanmış bir prosesi uyandırır.

Slayttaki kod (ekrandan, 02:20:00):

```c
wait(semaphore *S) {
    S->value--;
    if (S->value < 0) {
        add this process to S->list;
        block();
    }
}

signal(semaphore *S) {
    S->value++;
    if (S->value <= 0) {
        remove a process P from S->list;
        wakeup(P);
    }
}
```

`wait` değeri azaltır; değer sıfırın altına inerse bu prosesi listeye ekler ve bloklar. `signal` değeri artırır; listede bekleyen proses varsa birini alır ve uyandırır, o da semafora sahip olur.

> **Ders sonrası not:** Hoca `signal` için "semaforun değeri sıfırdan küçük hale geldiyse listeden bir prosesi uyandırıyorum" dedi. Slayttaki koda göre koşul, artırmadan sonra `S->value <= 0` olmasıdır. Artırmadan sonra değer hâlâ sıfır ya da negatifse listede bekleyen en az bir proses vardır ve biri uyandırılır.

### 11.5 Kilitlenme ve açlık

Semaforların yanlış kullanımından iki temel sorun doğabilir: kilitlenme (deadlock) ve açlık (starvation). Hoca örneği, başta 1 olan iki semafor `S` ve `Q` ile anlattı. Hocanın anlattığı akışa göre kod şöyledir:

```text
P0:                  P1:
    wait(S);             wait(Q);
    wait(Q);             wait(S);
    ...                  ...
    signal(S);           signal(Q);
    signal(Q);           signal(S);
```

<!-- BELİRSİZ: bu örneğin slaytı karelerde görülmedi; kod hocanın anlattığı akıştan kuruldu. -->

**İyi giden senaryo.** İşletim sistemi önce P0'ı çalıştırsın. `wait(S)` `S`'yi 0, `wait(Q)` `Q`'yu 0 yapar ve P0 kritik bölgeye girer. Bu sırada P1 çalışırsa `Q` 0 olduğu için bekler. P0 işini bitirince `S` ve `Q`'yu yeniden 1 yapar ve P1 girebilir. Bu senaryoda sorun yoktur.

**Kilitlenen senaryo.** `S` ve `Q` yine 1 olsun. İşletim sistemi P0'a sıra verir, P0 `wait(S)` ile `S`'yi 0 yapar. Sonra sıra P1'e geçer, P1 `wait(Q)` ile `Q`'yu 0 yapar. Şimdi P0 `wait(Q)`'da, P1 `wait(S)`'de bekler; ikisi de şu anda 0 olduğu için hiçbiri bir alt satıra inemez. Bu bir kilitlenmedir. Bir önceki senaryoda biri bütün işini bitirip çıkıyordu; burada birer satır sırayla gidildiğinde daha ikinci satırda takılı kalınır.

> **Ders sonrası not:** Hoca soruyu tekrarlarken bir yerde "Q 1 oldu" dedi. `wait` değeri azalttığı için doğrusu `Q`'nun 0 olmasıdır; hoca hemen ardından ikisinin de sıfır olduğunu söyleyerek bunu düzeltti.

**Açlık.** Bekleme kuyruğundaki proseslerden biri uzun süre bloklu kalıp hiçbir zaman semafora sahip olamayabilir. Buna süresiz bloklanma (indefinite blocking) denir: proses kilidi hiç alamaz ve kritik bölgeye hiç giremez. Çözüm olarak proseslere öncelik verilir ve düşük öncelikli olanların öncelikleri zaman zaman yükseltilir ki onlar da kilitsiz kalmasın.

Klasik senkronizasyon problemleri (sınırlı tampon, okuyucular-yazarlar, yemek yiyen filozoflar) bir sonraki derse bırakıldı.

## 12. Monitörler ve koşul değişkenleri

### 12.1 Monitörler

Makine komutlarının kullanımı zordur; kullanıcı tarafında mutex kilitleri vardır ve 0-1 durumlarında işe yarar; diğer durumlarda semaforlar kullanılır. Ama semaforların da kullanımı zordur ve yukarıdaki gibi sorunlara yol açabilir. Bu yüzden üst seviye dillerde daha yüksek seviyeli bir soyutlama (high-level abstraction) olan monitörler kullanılır.

Java'da thread yazarken kullanılan `synchronized` anahtar sözcüğü güzel bir monitör örneğidir. Bir metot `synchronized` olarak çalıştırıldığında, o metodun üzerinde çalıştığı ortak değişkenlere başka metotların ya da programların girmesi engellenir. Arka planda alt seviye senkronizasyon mekanizmaları kullanılır, ama programcı için daha rahattır.

Monitör bir soyut veri tipidir (abstract data type), bir sınıf gibi düşünülebilir. İçinde ortak değişken tanımları, prosedürler (prosedür 1, prosedür 2, ...) ve başlangıç kodu vardır. Başlangıç kodunda, semaforlarda 0 ya da 1, kilitlerde `true` ya da `false` atandığı gibi ilk atamalar yapılır. Bir prosedür çalışırken diğer proseslerin ortak değişkenler üzerinde çalışması engellenir; ortak veriye kim sahip olduysa diğerleri bir kuyrukla bekletilir. Hocanın deyişiyle üst seviyedir, ama alt seviyedekinin birebir karşılığı gibidir.

### 12.2 Koşul değişkenleri

Koşul değişkenleri (condition variables) de üst düzey bir kullanımdır. Yine `wait` ve `signal` işlemleri vardır, ama her bekleme koşulu için ayrı bir semafor oluşturmak yerine bir koşul değişkeni tanımlanır ve bu değişkenin kendi `wait` ve `signal` işlemleri olur. Monitörle birleştirildiğinde monitörün başlangıç kodu, işlemleri, ortak verisi ve koşul değişkenleri olur. Her problem tek semaforla çözülmez; üç, beş, belki binlerce semafor gerekebilir. Koşul değişkenleri ve onların `wait`/`signal` çağrılarıyla bu iş daha düzenli yapılır.

<!-- BELİRSİZ: monitör ve koşul değişkeni slaytları karelerde görülmedi; açıklama altyazıdan kuruldu. -->

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:43): Bir proseste `fork()`'tan önce beş thread oluşturulursa, fork'tan sonra bu thread'ler hangi proseste bulunur?

> **Derste verilen cevap:** Bir öğrenci "ikisinde de" dedi; hoca, fork öncesi tanımlanan değişkenlerin kopyalanması gibi thread'lerin de iki prosese kopyalanacağını söyledi.
>
> **Ders sonrası not:** POSIX `fork()` çocuk proseste yalnız `fork()`'u çağıran thread'i oluşturur. Bazı UNIX sistemlerinde bütün thread'leri kopyalayan ikinci bir `fork()` sürümü de vardır. Yani cevap kullanılan `fork()` türüne bağlıdır.

**Soru 2** (derste sözlü, 00:45:32): C'deki `counter++` tek bir makine komutuna mı karşılık gelir?

> **Derste verilen cevap:** Genelde hayır. Çoğu mimaride üç adımdır: değeri bellekten register'a yükle, register'da bir artır, sonucu belleğe geri yaz. Hoca bunu Compiler Explorer'da MIPS ve ARM derleyicileriyle gösterdi; bazı x86 derlemelerinde bellek üzerinde tek komutla yapıldığını da gösterdi. Komutlar arasına başka prosesin komutları girerse yarış durumu oluşur.

**Soru 3** (ekrandan, 00:55:00): Başlangıçta `count = 5` iken S0–S5 adımları yukarıdaki tablodaki sırayla çalışırsa `counter`'ın son değeri ne olur, doğru değer ne olmalıdır?

> **Derste verilen cevap:** S4'ten sonra `counter = 6`, S5'ten sonra `counter = 4` olur. Bir üretim ve bir tüketimden sonra doğru değer 5'tir. Python ile kontrol edildi.

**Soru 4** (derste sözlü, 01:21:04): `turn` değişkenli algoritmada ikiden fazla proses olursa kodu nasıl genişletmek gerekir ve bu neden sorunludur?

> **Derste verilen cevap:** Bekleme koşulu `turn == j || turn == k || turn == l ...` diye genişletilmelidir. Hocaya göre tek bir karşılaştırma bile çoğu işlemcide tek makine komutuyla yapılamaz; $n$ karşılaştırmanın tek komutla yapılma imkanı hiç yoktur. Bu yüzden çözüm genele uymaz.

**Soru 5** (ekrandan, 01:40:00): Dekker algoritmasının son hali karşılıklı dışlamayı sağlıyor; sıkıntısı nedir?

> **Derste verilen cevap:** İkiden fazla prosese genişletilmesi zordur. Beş proses olsa `flag` beş elemanlı olur, her proses içteki döngülerde diğer bütün bayrakları kontrol etmek zorunda kalır ve kod çok karmaşıklaşır. Asıl iş küçük bir kısımken oraya gelene kadar çok uğraşılır.

**Soru 6** (derste sözlü, 01:47:32): Senkronizasyonda "donanım çözümü" denince ne kastedilir?

> **Derste verilen cevap:** Ayrı bir donanım parçası değil, bölünemez (atomik) makine komutlarıdır: test-and-set, swap / compare-and-swap, x86'da `BTS` ve `XCHG` gibi.

**Soru 7** (derste sözlü, 01:52:45): `MOV AX, 5` ile AX'e BX'in gösterdiği adresteki veriyi getiren `MOV` komutundan hangisi daha "yetenekli"dir? <!-- BELİRSİZ: ikinci komutun tam yazımı karelerde görülmedi. -->

> **Derste verilen cevap:** İkincisi. Önce BX'in içeriğine bakar, sonra o adrese gider ve oradaki veriyi AX'e getirir; birincisi yalnız sabit bir değeri AX'e aktarır.

**Soru 8** (ekrandan, 01:55:00): `lock` `false` ile başlatıldığında ilk prosesin `test_and_set(&lock)` çağrısı ne döndürür, kritik bölgedeyken `lock`'ın değeri nedir? `lock` `true` iken çağrılsaydı ne olurdu?

> **Derste verilen cevap:** İlk çağrı eski değeri (`false`) döndürür; döngüye girilmez ve kritik bölgeye geçilir. Komut hedefi her zaman `true` yaptığı için kritik bölgedeyken `lock = true`'dur. `lock` `true` iken çağrılırsa `true` döner, değer değişmez ve proses kritik bölgeye giremez; kritik bölgedeki proses çıkarken `lock = false` yapana kadar döngüde bekler.

**Soru 9** (derste sözlü, 02:05:40): Spinlock ile kilit beklerken proses beş durumlu modelde hangi durumdadır?

> **Derste verilen cevap:** Running. Bir öğrenci "aktif olarak çalıştığımız için running sayılır" dedi, hoca da işlemciden çıkılmadıkça running olunduğunu onayladı. Waiting'e alınmamasının nedeni, yeniden ready kuyruğuna girip running olmanın zaman kaybı olmasıdır.

**Soru 10** (derste sözlü, 02:08:34): Çok sayıda proses aynı mutex'i bekliyorsa bu sorun yaratır mı?

> **Derste verilen cevap:** Hocaya göre sonsuz bekleme olmaz, ama açlık olabilir; işletim sistemi mutex'i de işlemci ve bellek gibi adil paylaştırmalıdır. (Sınırlı bekleme ile ilgili ders sonrası not 10.2'dedir.)

**Soru 11** (ekrandan, 02:15:00): `synch = 0` iken P1: `S1; signal(synch);` ve P2: `wait(synch); S2;` çalışıyor. Önce hangisi yürütülür: S1 mi, S2 mi?

> **Derste verilen cevap:** Her durumda önce S1. P2 önce çalışırsa `wait`'te bekler; P1 `S1`'den sonra `signal` yapınca P2 devam eder. P1 önce çalışırsa `synch` 1 olur ve P2 beklemeden `S2`'yi çalıştırır.

**Soru 12** (derste sözlü, 02:21:38): `S` ve `Q` başta 1 iken P0 `wait(S); wait(Q);`, P1 `wait(Q); wait(S);` çalıştırıyor. İşletim sistemi önce P0'ın ilk satırını, sonra P1'in ilk satırını çalıştırırsa program akışı devam edebilir mi?

> **Derste verilen cevap:** Hayır. P0 `S`'yi, P1 `Q`'yu 0 yapmıştır. P0 `wait(Q)`'da, P1 `wait(S)`'de bekler; ikisi de sıfır olduğu için hiçbiri ilerleyemez. Bu bir kilitlenmedir.

## Dersin Toparlaması

Dersin ilk bölümünde thread konusu tamamlandı. Kullanıcı ve kernel thread'leri, bunları eşleyen çoka bir, bire bir, çoka çok ve iki seviyeli modeller ile her birinin ödünleşmesi anlatıldı. Pthreads ve Java örnekleri üzerinden thread oluşturma, `join` ile beklemenin önemi ve örtük thread oluşturma (thread havuzları, OpenMP, GCD) görüldü. `fork`/`exec`, sinyaller, iptal, thread'e özel bellek ve hafif prosesler gibi tasarım sorunları sıralandı.

İkinci bölümde proses senkronizasyonuna geçildi. Paylaşılan bir sayaç üzerinden yarış durumunun neden çıktığı makine komutu seviyesinde gösterildi; kritik bölge problemi ve bir çözümün sağlaması gereken üç şart (karşılıklı dışlama, ilerleme, sınırlı bekleme) tanımlandı. Yazılım çözümlerinden Dekker'in denemeleri ve Peterson çözümü, ardından donanımın atomik komutları (test-and-set, compare-and-swap), bunların üstüne kurulan mutex kilitleri ve spinlock, semaforlar (sıralama örneği, meşgul beklemesiz uygulama, kilitlenme ve açlık) ve son olarak monitörler ile koşul değişkenleri anlatıldı. Bir sonraki derste klasik senkronizasyon problemleriyle (sınırlı tampon, okuyucular-yazarlar, yemek yiyen filozoflar) devam edilip proses zamanlamasına geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
