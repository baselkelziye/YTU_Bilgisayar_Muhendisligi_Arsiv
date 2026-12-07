# Ders 3 Genişletilmiş Notu: İşletim Sistemi Yapıları: Servisler, Sistem Çağrıları, Sistem Programları, Çekirdek Yapıları ve Önyükleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölümün Kapsamı
- 2. İşletim Sistemi Servisleri
- 3. Kullanıcı Arayüzleri: CLI ve GUI
- 4. Sistem Çağrıları
- 5. Sistem Çağrısı Türleri
- 6. Örnek Sistemler: MS-DOS ve FreeBSD
- 7. Sistem Programları
- 8. İşletim Sistemi Tasarımı ve Gerçeklenmesi
- 9. İşletim Sistemi Yapıları
- 10. İşletim Sisteminde Hata Ayıklama ve Performans Ayarlama
- 11. Sistem Üretimi ve Önyükleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölümün Kapsamı

Ders Zoom üzerinden çevrim içi yapıldı. Hoca Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" kitabının 9. baskısına ait Bölüm 2 slaytlarını paylaştı. Asıl anlatım yaklaşık 00:06:47'de başladı; 01:00:26 ile 01:17:31 arasında ara verildi.

Bölümün konuları şunlardır: işletim sisteminin sunduğu servisler, kullanıcı arayüzü kavramı, sistem çağrısı kavramı ve türleri, sistem programları, işletim sisteminin tasarımı, gerçeklenmesi, yapısı, hata ayıklaması, üretilmesi ve sistem açılırken (boot) olanlar. Hoca bu bölümün de bir giriş bölümü gibi olduğunu, ayrıntılı tekniklerin daha çok sonraki bölümlerde geleceğini söyledi. Önceki derslerde konuşulan bağlı listeler ve ağaçlar gibi veri yapılarının ilerleyen konularda kullanılacağını hatırlattı.

## 2. İşletim Sistemi Servisleri

İlk tanımda işletim sistemi, kullanıcıyla donanım arasında arayüz görevi gören bir program olarak tanımlanmıştı. Bu bölümde işletim sistemi bir ortam olarak ele alınır: programların ve servislerin kullanıcılara ve diğer programlara hizmet vermesi için gerekli işleri yürütür (ekrandan, 00:10:00). Bu işlerin bir kısmı doğrudan kullanıcıya yardımcı olur, bir kısmı sistemin kendisinin verimli çalışmasını sağlar.

### 2.1 Kullanıcıya yardımcı servisler

- **Kullanıcı arayüzü (user interface, UI):** Hemen her işletim sisteminin kendi tasarımına göre bir kullanıcı arayüzü vardır. Komut satırı (CLI), grafik (GUI) ya da toplu iş (batch) biçiminde olabilir. Hoca, "UI" denince yalnız ekrandaki düğmelerin değil, bunun daha genel halinin anlaşılması gerektiğini vurguladı.
- **Program yürütme (program execution):** Sistem programı belleğe yükleyebilmeli, çalıştırabilmeli ve yürütmeyi olağan ya da olağan dışı (hata göstererek) sonlandırabilmelidir.
- **G/Ç işlemleri (I/O operations):** Çalışan bir program dış dünyadan veri almak için G/Ç'ye ihtiyaç duyar; bu bir dosya ya da bir G/Ç aygıtı olabilir.
- **Dosya sistemi işlemleri (file-system manipulation):** Programlar dosya ve dizinleri okur, yazar, oluşturur, siler, arar, listeler ve izinlerini yönetir (ekrandan, 00:20:00). Hoca dosya sisteminin ikincil belleğin (sabit disk, teyp) bulunduğu yer olduğunu, aranan verinin diskte bulunup getirilmesinin işletim sisteminin işi olduğunu hatırlattı.
- **Haberleşme (communications):** Süreçler aynı bilgisayarda ya da ağ üzerindeki bilgisayarlar arasında bilgi alışverişi yapabilir. Haberleşme paylaşımlı bellek (shared memory) ya da mesaj geçirme (message passing) ile olur; mesaj geçirmede paketleri işletim sistemi taşır.
- **Hata algılama (error detection):** İşletim sistemi olası hatalardan sürekli haberdar olmalıdır. Hatalar CPU ve bellek donanımında, G/Ç aygıtlarında ya da kullanıcı programında olabilir. Her hata türü için doğru ve tutarlı hesaplamayı sağlayacak uygun eylemi yapmalıdır. Hata ayıklama olanakları kullanıcının ve programcının sistemi verimli kullanmasını çok kolaylaştırır.

Hoca haberleşme konusunu ayrıca açtı. Tek bilgisayarda bu süreçler arası haberleşme, ağda ise ağ üzerinden haberleşme olarak düşünülebilir. Bilgisayar ağları derslerindeki OSI ve TCP/IP katmanlarının her birinde çalışan servisler de işletim sistemi tarafından yönetilir.

Paylaşımlı belleği bir posta kutusuna benzetti: Biri postasını kutuya atar, bir başkası gelip alır. Örneğin bir belgeyi düzenleyen program ile onu yazdıran yazılım farklıdır, ama ortak bir bellek bölgesini kullanabilirler. Mesaj geçirmede ise bir mesaj bir yerden bir yere aktarılır. Aynı dizüstü bilgisayarda çalışan bir Java masaüstü uygulamasının yine o bilgisayardaki bir veritabanına bağlanması buna örnektir. İki yaklaşım birlikte (hibrit) de kullanılabilir.

Hata algılama için hoca "kusursuz yazılım yoktur" dedi. Kesmeler ve istisnalar (exception) da hesaba katılınca hata olasılığı yüksektir; işletim sistemi bunları algılamalı ve hesaplamaların tutarlı biçimde tamamlanmasını sağlamalıdır.

### 2.2 Sistemin verimli çalışması için servisler

Kaynak paylaşımı yoluyla sistemin verimli çalışmasını sağlayan ikinci bir servis grubu vardır (ekrandan, 00:25:00).

- **Kaynak tahsisi (resource allocation):** Birden fazla kullanıcı ya da iş aynı anda çalışıyorsa kaynaklar her birine tahsis edilmelidir. Kaynak türleri: CPU döngüleri, ana bellek, dosya depolama, G/Ç aygıtları. Hoca, CPU'nun zaman paylaşımlı çalışması nedeniyle tahsis edilmesini ve süreçlere kaynak izni verilip geri alınmasını bu başlıkta saydı.
- **Muhasebe (accounting):** Hangi kullanıcının ne kadar ve hangi tür kaynak kullandığının izlenmesi.
- **Koruma ve güvenlik (protection and security):** Çok kullanıcılı ya da ağa bağlı bir sistemde bilginin sahipleri bilginin kullanımını denetlemek isteyebilir; eş zamanlı süreçler birbirine karışmamalıdır. Koruma, sistem kaynaklarına her erişimin denetlenmesidir. Güvenlik, sistemi dışarıdakilere karşı korumaktır; kullanıcı kimlik doğrulaması gerektirir ve harici G/Ç aygıtlarını geçersiz erişim girişimlerine karşı savunmayı da kapsar.

Hoca öğrencilere "accounting" kelimesinin ne anlama geldiğini sordu; "muhasebe" cevabı geldi. İşletim sisteminin kaynakların muhasebesini yaptığını açıkladı: ne kadar kaynak var, ne kullanıldı, hangi kullanıcı ne kadar kullanıyor, ne kadar boş yer var.

> **Hocanın vurgusu:** Accounting, günlük tutma (logging) ile karıştırılmamalıdır. "Falanca kişi şu dosyayı oluşturdu, sildi" gibi kayıtlar loglamadır. Accounting yalnız kaynakların kaydıdır: kime ne kadar yer verildi, ne kadar yer verilebilir.

Güvenlik tarafında hoca iki kavramı ayırdı. **Kimlik doğrulama (authentication)**, sisteme giriş yapan kullanıcının doğrulanmasıdır. **Yetkilendirme (authorization)** ise giriş yapan kullanıcının hangi yetkilere sahip olduğudur; örneğin bir misafir kullanıcı klasör açabilir ama dosya silemez. Kişisel bilgisayarda tek kullanıcı olunduğunda bu kavramlar pek hissedilmez, ama ağ işletim sistemlerinde ve sunucularda çok önem kazanır.

### 2.3 Servislerin genel görünümü

"A View of Operating System Services" şeması (ekrandan, 00:30:00) şöyle katmanlanır:

| Katman | İçerik |
| --- | --- |
| En üst | Kullanıcı ve diğer sistem programları |
| Kullanıcı arayüzleri | GUI, batch, command line |
| Sistem çağrıları | System calls |
| Servisler (işletim sistemi) | program execution, I/O operations, file systems, communication, resource allocation, accounting, error detection, protection and security |
| En alt | Donanım (hardware) |

Hoca, en altta donanımın, onu saran işletim sisteminin bulunduğunu, işletim sistemi denilen kısmın aslında çekirdek (kernel) olduğunu söyledi. Her sistemde bu servislerin hepsinin bulunması gerekmez; mikroçekirdek kavramına gelince bu açılacaktır. Ekranda sistem çağrıları katmanının üstünü kullanıcı alanı (user space), altını çekirdek alanı (kernel space) diye işaretledi: sistem çağrıları kullanıcı kipiyle çekirdek kipini birbirinden ayırır.

Örnek olarak C'de `printf`, `malloc`, `fopen`, `fread`, `fwrite` gibi çağrılar verdi. `fopen` yapan bir program dosya sistemine erişmek ister; bu istek sistem çağrısına dönüştürülür. Ekrana yazmak için `write` adlı bir sistem çağrısı vardır; C'deki `printf`, Pascal'daki `write` gibi dil komutları önce bir arayüzdür, sistem çağrısına iletilir, sistem çağrısı ilgili servisi tetikler, servis de donanımı yöneten rutinleri çalıştırır. Birbirini tetikleyen bir yapı ortaya çıkar.

> **Hocanın vurgusu:** Kullanıcı alanı ile çekirdek alanı arasındaki geçiş her zaman sistem çağrıları yoluyla olur.

## 3. Kullanıcı Arayüzleri: CLI ve GUI

### 3.1 Toplu işten komut satırına

İlk zamanlarda delikli kartlar ve toplu (batch) sistemler vardı. Bir operatör (insan ya da başka bir arayüz) birden fazla kişinin işlerini sırayla çalıştırır, sonuçları yazıcı çıktısı gibi yollarla verirdi. Sonra operatör devreden çıktı; Linux'ta shell, Windows'ta MS-DOS gibi komut satırı arayüzleriyle isteyen kişi bilgisayar kaynaklarını kendisi kullanabildi. Bu arayüzlerde komutlar tek tek verilir ve bir zaman aralığında yalnız bir iş yapılır.

Hoca Windows'ta komut istemcisini açarak gösterdi. Bilgisayar sabit diskten değil MS-DOS içeren bir disket ya da CD'den açılsaydı bütün sistem bu arayüzle kullanılabilirdi; kendi komutları ve kullanıcının yazdığı programlar (C'de derlenmiş çalıştırılabilir dosyalar gibi) çalıştırılabilirdi. Grafik ya da etkileşimli özellik beklenmez.

Eski CLI tabanlı sistemlerde kullanıcının yetkisi çok daha fazlaydı. Yeni işletim sistemlerinde kurtarma (recovery) gibi özellikler nedeniyle birçok iş kullanıcı adına yapılır, kullanıcının her şeye müdahale etmesi istenmez. Hoca eski disk düzenleme (disk edit) ve bozuk sektör onarma (HDD Regenerator) programlarını örnek verdi: önyükleme sektörü bozulduğunda ya da bozuk sektörler olduğunda bilgisayar DOS ile açılıp bu programlar çalıştırılırdı. Bu programlar Windows içinden çalışmazdı. Ama bir anda yalnız bir iş yapılabildiği için, örneğin bir disk taraması günlerce sürebilirdi.

Ardından komut istemcisinde, çalışan sistemin diskini biçimlendirmeye yönelik bir komut denedi. İşletim sistemi "erişim reddedildi" yanıtı verdi. Hoca bunu şöyle açıkladı: Kullanıcı kipindeyiz; çekirdek kendisine gelen bu isteği geri çevirir, çünkü bu "bindiğin dalı kesmek" olur. Komut istemcisi de aslında komut satırını grafik arayüz içinde sunan bir programdır ve istek kullanıcı kipinde reddedilir. Bilgisayar MS-DOS gibi başka bir sistemle açılsaydı diskin tamamen sıfırlanması mümkündü. Bu ortamların sıkıntısı aynı anda yalnız bir iş yapabilmektir. Günümüzde GUI hem görsel olarak daha kolay yönetim hem de aynı anda birden fazla iş yapabilme sağlar.

### 3.2 Komut satırı yorumlayıcısı (CLI, shell)

Komut satırı yorumlayıcısı (command line interpreter) bazı sistemlerde shell olarak adlandırılır ve birçok türü vardır. Bazen çekirdekte, bazen sistem programları tarafından gerçeklenir. Kullanıcıdan komutu alır ve yürütür. Komutlar bazen yerleşiktir (built-in), bazen yalnız program adlarıdır; ikinci durumda yeni bir özellik eklemek kabuğun değiştirilmesini gerektirmez. Kullanıcı iki sayıyı toplayan kendi programını adını yazarak çalıştırabilir.

Hoca, MS-DOS'u kolaylaştıran DOSBox gibi programları da andı. Ekrandaki Bourne shell örneğinde Ctrl-C'nin bir işi iptal etmek için kullanıldığını, `pwd` komutunun o an çalışılan dizini verdiğini gösterdi. C'de bir klasördeki dosyalarla çalışırken çalışılan dizini bilmek işe yarar. C'deki `system("cls")` ifadesinin de bulunulan programdan işletim sistemine bir komut göndermek olduğunu hatırlattı.

### 3.3 Grafik kullanıcı arayüzü (GUI)

GUI kullanıcı dostu bir masaüstü benzetmesidir (ekrandan, 00:35:00). Genellikle fare, klavye ve monitör kullanılır. Simgeler dosyaları, programları ve eylemleri temsil eder. Arayüzdeki nesneler üzerinde farklı fare düğmeleri farklı eylemlere (bilgi verme, seçenek sunma, fonksiyon çalıştırma, klasör açma) yol açar. GUI Xerox PARC'ta icat edildi. Hoca, Xerox'un fotokopi ve yazıcı alanında çalışan bir firma olduğunu, kullanımı kolay basit bir grafik arayüz fikrini ortaya attığını anlattı.

> **Ders sonrası not:** Hoca, Xerox'un bu arayüzü fotokopi makinesini kolay kullanmak için tasarladığını söyledi. GUI büyük olasılıkla Xerox PARC araştırma merkezinde Alto bilgisayarı için geliştirildi; fotokopi makinesi arayüzü olarak değil.

Birçok sistem hem CLI hem GUI içerir: Microsoft Windows GUI ile birlikte bir CLI "command" kabuğu sunar; Apple Mac OS X'te "Aqua" GUI'nin altında UNIX çekirdeği ve kabuklar vardır; UNIX ve Linux'ta CLI ile isteğe bağlı GUI'ler (CDE, KDE, GNOME) bulunur. Günümüzde dokunmatik ekran arayüzleri (tek parmak, iki parmak gibi hareketler), sesli komutlar ve sanal klavyeler de vardır.

## 4. Sistem Çağrıları

### 4.1 Tanım ve API

Sistem çağrısı, programda `print` diye yazılan şeyi çekirdekteki ilgili servise aktaran bir arayüzdür. Hoca burada "arayüz" kelimesinin GUI'deki anlamından farklı bir anlamda kullanıldığına dikkat çekti. Sistem çağrıları genellikle C ve C++ ile yazılır. Python'daki `print` gibi komutlar da sonunda sistem çağrısıyla ilişkilendirilir; Python'ın kendisi de C tabanlıdır.

Programlar sistem çağrılarına doğrudan değil, çoğunlukla üst seviye bir API (Application Programming Interface) üzerinden ulaşır. En yaygın üç API: Windows için Win32 API, UNIX/Linux/macOS dahil POSIX tabanlı sistemler için POSIX API, Java sanal makinesi için Java API.

Kitapta sistem çağrısı adları genel (jenerik) olarak verilir. Örneğin `write` adı dosyaya, ekrana ya da ağa yazmak için aynı biçimde kullanılır. Kullanıcı `printf` yaptığında da, ağa `send` yaptığında da arka planda bir `write` çağrısı kullanılır.

### 4.2 Dosya kopyalama örneği

Bir dosyanın içeriğini başka bir dosyaya kopyalayan programın sistem çağrısı dizisi (ekrandan, 00:40:00):

```text
Acquire input file name
  Write prompt to screen
  Accept input
Acquire output file name
  Write prompt to screen
  Accept input
Open the input file
  if file doesn't exist, abort
Create output file
  if file exists, abort
Loop
  Read from input file
  Write to output file
Until read fails
Close output file
Write completion message to screen
Terminate normally
```

Hoca bu dizinin önemini şöyle açıkladı: Kopyalanacak dosyalar RAM'de değil sabit diskte durur ve kullanıcının donanıma doğrudan erişme yetkisi yoktur. Bu yüzden kullanıcı alanından çekirdek alanına başvurulur: `fopen` ile dosya belirli bir kipte açılır, `fscanf`, `fread` gibi fonksiyonlarla okuma yazma yapılır. İlk iki adım (ekrana istem yazma ve girdiyi kabul etme) yer değiştirebilir; kitap farklı bir kurgu düşünmüş olabilir. "Abort", çalışan bir işin olağan dışı biçimde yarıda kesilmesidir; "end" ise olağan biçimde tamamlanmasıdır. Bu örnekte `write`, `abort`, `open` gibi sistem çağrıları arka planda kullanılır.

### 4.3 Standart API örneği: read

Hoca UNIX'e ait `read` fonksiyonunu örnek verdi ve ayrıntılar için `man` sayfalarına bakılmasını önerdi. Fonksiyonun parametreleri şunlardır:

- Okunacak dosyanın dosya tanımlayıcısı (file descriptor): nereye erişileceği.
- Bir tampon (buffer): okunan verinin RAM'de nereye yazılacağını gösteren işaretçi.
- Okunacak bayt sayısı.

Dönüş değeri, okuma başarılıysa okunan bayt sayısıdır; -1 dönerse hata olmuştur, 0 dönerse dosyanın sonuna gelinmiştir.

Hoca öğrencilere diskten okunan verinin nereye alındığını sordu; cevap RAM idi. Veri kalıcı bellekten geçici belleğe alınır, gerekirse işlenir ve başka bir kalıcı bölgeye gönderilir. Diskten diske doğrudan aktarım olmaz. Bu ayrıntılar programcıya bırakılsaydı ilgili sektörü ve izi bulup veriyi RAM'e getiren algoritmaları kendimiz yazmamız gerekirdi; sistem hem koruma hem kolaylık için bunu bizim yerimize yapar.

> **Ek bilgi (derste anlatılmadı):** Silberschatz'ın bu slaytındaki prototip `ssize_t read(int fd, void *buf, size_t count)` biçimindedir ve `unistd.h` başlık dosyasında tanımlıdır. Bu satırı içeren kare elde yoktu; prototip kitaptan ve POSIX belgelerinden alınmıştır.

### 4.4 Sistem çağrısının gerçeklenmesi

Her sistem çağrısına genellikle bir numara karşılık gelir. Sistem çağrısı arayüzü bu numaralara göre indekslenmiş bir tablo tutar (ekrandan, 00:45:00). Hoca, dönüşümün her seferinde uzun bir bağlı listede aranarak yapılması durumunda sistemin çok geç yanıt vereceğini, indeksleme sayesinde hızlı olduğunu söyledi.

Sistem çağrısı arayüzü çekirdekteki hedef sistem çağrısını çağırır (invoke) ve çağrının durumunu ve dönüş değerlerini geri verir. Hoca "invoke" kelimesinin burada "çağırmak", fonksiyon çağrısı anlamında kullanıldığını belirtti.

Çağıran program sistem çağrısının nasıl gerçeklendiğini bilmek zorunda değildir; yalnız API'ye uymalı ve işletim sisteminin sonuçta ne yapacağını anlamalıdır. İşletim sistemi arayüzünün ayrıntılarının çoğu API tarafından programcıdan gizlenir ve derleyiciyle gelen çalışma zamanı destek kütüphanesi tarafından yönetilir. Hoca bunun nedenini şöyle açıkladı: alt rutinler işlemciden işlemciye, işletim sisteminden işletim sistemine değişir; ama `printf` C'nin her sürümünde `printf`'tir. Programcı yalnız standartlara uymalıdır, örneğin `scanf`'e ikinci parametre olarak bellek adresini `&` ile vermek gibi.

Bir dosya açma isteği (örneğin bir kelime işlemcide "dosya aç" denmesi) `open` API'si olarak sistem çağrısı arayüzüne iletilir, oradan sistem çağrılarının tablosuna gidilir; `open`'ın karşılığı tabloda i. satırdaysa o satıra karşılık gelen kod çalışır ve dönene kadar iş sürer.

Hoca sistem çağrılarının her zaman programın isteğiyle olmadığını, kesmeler (interrupt) yoluyla da tetiklenebildiğini anlattı. Örnek olarak bir gömülü sisteme bağlı analog-sayısal dönüştürücünün ortam sıcaklığını ölçtüğü bir kan bankası ya da organ nakli ortamını verdi: belirli aralıklarla, kullanıcının denetimi dışında kontrol yapılır; bu kesmenin karşılığında da gereken hizmetle ilişkilendirme yapılmalıdır.

### 4.5 Sistem çağrılarına parametre geçirme

Kullanıcı alanında bir fonksiyon ya da kesme çağrıldığında program sayacı ve CPU durumu gibi bilgiler yığın belleğe konur; bu yapısal programlama derslerinden bilinir. Sistem çağrılarına parametre geçirmenin üç yolu vardır:

- Parametreler yazmaçlara (register) konur. Bu en basit ve en hızlı yoldur ama yazmaç sayısı sınırlıdır. Hoca 8086'da AX, BX, CX, DX, SI, DI ve taban işaretçisi gibi az sayıda yazmaç bulunduğunu, ARM gibi işlemcilerde çok daha fazla yazmaç olduğunu söyledi.
- Parametreler bellekte bir blok ya da tabloda tutulur ve bloğun adresi bir yazmaçla geçirilir. Linux ve Solaris bu yaklaşımı kullanır.
- Parametreler program tarafından yığına itilir (push) ve işletim sistemi tarafından yığından alınır (pop).

Tablo yöntemine ait şekil (ekrandan, 00:50:00): Kullanıcı programında "X: parameters for call" bloğu vardır. Program `load address X` ile X adresini bir yazmaca yükler ve `system call 13` yapar. İşletim sistemindeki "code for system call 13" bölümü "use parameters from table X" ile parametreleri X tablosundan kullanır. Hoca, sistem çağrısı tamamlandıktan sonra programın kaldığı yerden sağlıklı biçimde devam edebildiğini vurguladı.

> **Ders sonrası not:** Hoca anlatırken parametrelerin yazmaca saklandığını söyledi. Şekilde yazmaçta yalnız parametre bloğunun adresi (X) vardır; parametrelerin kendisi bellekteki blokta durur.

## 5. Sistem Çağrısı Türleri

Hoca servislerin genel kapsamından sonra, kullanıcıyı bu servislere yönlendiren ara katmanın, yani sistem çağrısı türlerinin öğrenilmesi gerektiğini söyledi.

### 5.1 Süreç kontrolü (process control)

- Süreç oluşturma ve sonlandırma. Süreç oluşturmanın iki yolu anlatıldı: `fork` sürecin birebir kopyasını oluşturur; `exec` bir sürecin içinden başka bir programı yürüterek yeni süreç oluşturmayı sağlar. Hoca bunların ayrıntısının laboratuvarda görüleceğini söyledi.
- Sonlandırma (end) ve iptal (abort). En basit sonlandırma yöntemi Ctrl-C'dir, ama bunun farklı düzeyleri vardır. Hoca Linux'ta `kill` komutunu sordu; bir öğrenci süreç kimliği ve `-9` ile örnek yazdı.
- Yükleme (load) ve yürütme (execute).
- Süreç özelliklerini okuma ve atama (get/set process attributes).
- Belirli bir süre, bir olay ya da bir sinyal için bekleme.
- Bellek ayırma ve serbest bırakma. API tarafında `malloc`, `calloc`, `realloc`, `free` kullanılır; bunlar sistem çağrılarıyla bellek ayırma hizmetlerine bağlanır.
- Hata olursa belleğin dökülmesi (dump) ve kaydedilmesi (core dump).
- Hata ayıklama, adım adım yürütme.
- Süreçler arasında paylaşılan veriye erişimi yönetmek için kilitler (lock).

> **Ders sonrası not:** Doğru yazım `kill -9 <PID>` biçimindedir. `-9`, SIGKILL sinyalidir; süreç bu sinyali yakalayamaz ya da yok sayamaz ve hemen sonlandırılır. Hocanın bu konudaki açıklaması altyazıda net değildir. <!-- BELİRSİZ: Hocanın -9 için "user ayrıcalığıyla" dediği kısım anlaşılmıyor. -->

### 5.2 Dosya, aygıt, bilgi ve haberleşme

- **Dosya yönetimi:** Dosya oluşturma, silme, açma, kapama, okuma, yazma, dosya özelliklerini okuma ve atama.
- **Aygıt yönetimi:** Aygıta erişim isteme ve erişimi bırakma, okuma, yazma, yeniden konumlama (reposition), aygıt özelliklerini okuma ve atama.
- **Bilgi bakımı (information maintenance)** (ekrandan, 00:55:00): saat ya da tarihi okuma/atama, sistem verisini okuma/atama (örneğin işlemcinin ne olduğu), süreç, dosya ya da aygıt özelliklerini okuma/atama.
- **Haberleşme** (ekrandan, 00:55:00): haberleşme bağlantısı oluşturma ve silme; mesaj geçirme modelinde bir ana makine adına (host name) ya da süreç adına (process name) mesaj gönderme ve alma, istemciden sunucuya; paylaşımlı bellek modelinde bellek bölgeleri oluşturma ve erişim kazanma; durum bilgisi aktarma; uzak aygıtları bağlama ve ayırma.
- **Koruma:** Kaynaklara erişimin denetimi, izinlerin alınması ve verilmesi, kullanıcı erişimine izin verme ve izni kaldırma.

Hoca Windows'taki kayıt defterini (registry) bu noktada ayrıca ele aldı: sistemin bazı yapılandırma ayarları orada tutulur, ama kayıt defteri düzenleyicisi bir sistem çağrısı değil, bir programdır. Sistem çağrıları kullanıcı alanı ile çekirdek alanı arasında yer alan çok daha genel kavramlardır.

### 5.3 Windows ve UNIX karşılıkları

Süreç kontrolü için Windows'ta `CreateProcess()` ve `ExitProcess()`, UNIX'te `fork()` ve `exit()` kullanılır; dosya ve aygıt işlemleri için de benzer karşılıklar vardır. Programlama dilinde bu çağrıları kullanabilmek için dilin bir API'si olmalıdır. Hoca bir dilin süreç oluşturan bir F fonksiyonunu örnek verdi: F, çalıştığı işletim sistemine bakar; Windows'ta `CreateProcess`'i, UNIX'te `fork` ya da `exec`'i etkinleştirir.

**Soru:** Bu çağrılar neden sisteme özel? **Cevap:** Her işletim sistemi farklı servisler sunar. Üst tarafta uygulama seviyesinde her şey geneldir; `print` her dilde ekrana yazar. Farklılık aradaki sistem çağrılarındadır.

Standart C kütüphanesi örneğinde kullanıcı programı `printf` çağırır, kütüphane `write` sistem çağrısını yapar, sistem çekirdek kipine geçer, `write` ile ilgili servisler çalışır ve ekranda "Hello World" görünür. Hoca öğrencilerin 3. sınıfa kadar çoğunlukla bu şemanın en üstünde, yani `printf` düzeyinde kaldığını söyledi.

## 6. Örnek Sistemler: MS-DOS ve FreeBSD

**MS-DOS** tek görevli (single-tasking) bir sistemdir. Sistem açıldığında kabuk otomatik olarak çağrılır; Windows ya da Linux açılınca masaüstünün gelmesine benzer. Program çalıştırmak çok basittir; süreç oluşturulmaz. Tek bir bellek alanı vardır. Kullanıcı bir programın adını yazıp Enter'a bastığında program yükleyiciyle belleğe yüklenir; program bitince bellekten çıkar ve kabuk yeniden yüklenir. Komut yorumlayıcısı çekirdeğin üzerinde hizmet sunan bir programdır.

**FreeBSD** (ekrandan, 01:00:00) bir UNIX türevidir ve çok görevlidir (multitasking). Kullanıcı oturum açar ve seçtiği kabuk çağrılır. Kabuk süreç oluşturmak için `fork()` sistem çağrısını yürütür; `exec()` ile program sürece yüklenir. Kabuk sürecin bitmesini bekler ya da kullanıcı komutlarına devam eder. Süreç çıkış kodu 0 ise hata yoktur, 0'dan büyükse bu bir hata kodudur. Şekildeki bellek düzeni aşağıdan yukarıya şöyledir:

```text
process D
free memory
process C
interpreter
process B
kernel
```

Aradan sonra hoca MS-DOS'a geri döndü ve sordu: Bu küçük sistemde makinenin her şeyine sahibiz; güvenlik dışında dezavantajı nedir? Cevap: Her işi kendimiz ayrıntılı yapmak zorundayız. Hazır yardımcı fonksiyonlar olmadığı için ekrana yazdırmak için bile assembly dersindeki gibi 30-40 satır kod gerekebilir. Bir metin yazmak için bile kelime işlemci yoktur; disketten bir program bulmak ya da kendi editörümüzü yazmak gerekir. Yani küçük bir işletim sistemi vardır ama sistem programları pek yoktur. Sistem programı kavramı burada ortaya çıkar.

## 7. Sistem Programları

### 7.1 Tanım ve kategoriler

Sistem programları, program geliştirme ve yürütme için uygun bir ortam sunar (ekrandan, 01:10:00). Hoca bir dosyanın özellikler penceresini açarak gösterdi: dosyanın türü, konumu, boyutu, oluşturulma ve değiştirilme zamanları gibi bilgiler bir sistem programının sonucudur ve arka planda bir servis çalışır. Programı yazmak yetmez; çalıştırılabilir dosya komut satırından çağrıldığında da belleğe yüklenmesi için arka planda yapılan işler vardır. Kelime işlemci, hesap tablosu ve görüntülü görüşme uygulamaları kullanıcı programlarıdır.

Kategoriler şunlardır:

- **Dosya yönetimi (file management):** Dosyaları oluşturma, yazdırma, dökme (dump) gibi işler.
- **Durum bilgisi (status information):** Bir dosya, disk, bellek ya da kullanıcı hakkında bilgiler; bazen performans, günlük ve hata ayıklama bilgileri. Hoca kayıt defterini (registry) burada örnek verdi: anahtar-değer eşleşmeli basit bir veritabanıdır ve sistem yapılandırma bilgisini saklar.
- **Dosya değiştirme (file modification)** (ekrandan, 01:25:00): dosya oluşturmak ve değiştirmek için metin düzenleyiciler; dosya içeriğinde arama ya da metin dönüştürme için özel komutlar.
- **Programlama dili desteği:** Derleyiciler, assembler'lar, hata ayıklayıcılar ve yorumlayıcılar.
- **Program yükleme ve yürütme:** Mutlak yükleyiciler, yeniden konumlanabilir yükleyiciler, bağlama düzenleyicileri (linkage editors), bindirme yükleyicileri (overlay loaders), üst seviye ve makine dili için hata ayıklama sistemleri.
- **Haberleşme:** Süreçler, kullanıcılar ve bilgisayar sistemleri arasında sanal bağlantı kurma mekanizması; başkasının ekranına mesaj gönderme, web gezinme, e-posta, uzaktan oturum açma, dosya aktarma.
- **Arka plan servisleri** ve **uygulama programları.**

Hoca slayttaki şu cümlenin altını çizdi: Kullanıcıların çoğunun işletim sistemine bakışı gerçek sistem çağrılarıyla değil, sistem programlarıyla tanımlanır. Sistem programları sistem çağrılarını, sistem çağrıları da servisleri harekete geçirir. Bu katmanlı bir yapıdır: bir şey bir başkasını tetikler ve bu donanıma kadar sürer. Örneğin bir Java uygulamasının veritabanına bağlanmak için kullandığı kütüphane arka planda işletim sistemi servislerini çağırır.

Hoca sistem programlarının sayısının kullanım kolaylığını belirlediğini söyledi: işletim sisteminde ne kadar çok sistem programı varsa kullanım o kadar kolay, ne kadar azsa denetim o kadar kullanıcıdadır. Bunu Python'da program yazmakla C'de program yazmak arasındaki farka benzetti.

### 7.2 Derleyici ve assembler farkı: derleme aşamaları

Hoca derleyici ile assembler arasındaki farkı sordu. Bir öğrenci assembler'ın assembly dilini makine koduna, derleyicinin C gibi bir dili assembly koduna çevirdiğini söyledi. Hoca derleyicinin daha geniş bir kavram olduğunu, assembler'ın onun altında çalışan bir birim olduğunu açıkladı ve yapısal programlama dersinde kullandığı bir örneği gösterdi (ekrandan, 01:30:00). Ekrandaki notta derleme komutu ve aşamalar şöyle verilmiştir:

```text
gcc test.c -save-temps -o my_test
> gcc : our c compiler program
> test.c : source code to compile and than to execute
> -save-temps : flag used to save temporary files of compilation
> -o mytest: flag is used to rename the executable file
```

- **Ön işleme (preprocessing, `test.c` → `test.i`):** Makrolar, `#include`'lar yerine konur, yorumlar kaldırılır. Hoca `.i` dosyasında `stdio.h` içeriğinin kopyalandığını, küçük kodun çok büyüdüğünü ve `mySum` makrosunun çağrıldığı yerlere karşılığının yazıldığını gösterdi.
- **Derleme (compilation, `test.i` → `test.s`):** Kaynak kod assembly koduna dönüştürülür; örneğin `+` için `ADD`, `=` için `MOV`. Ancak `printf` gibi kütüphanede olan çağrılar henüz dönüştürülmez; bağlama aşamasında getirilecekleri belirtilir.
- **Çeviri (translation, `test.s` → `test.o`):** Assembly kodu makine koduna çevrilir. Sonuç ikili (binary) olduğu için okunamaz.
- **Bağlama (linking, `test.o` + diğer `.o` dosyaları → çalıştırılabilir dosya):** `printf`, `scanf` gibi kodlar getirilip bağlanır.

Hoca boyutları da gösterdi: C dosyası yaklaşık 1 KB, nesne dosyası yine yaklaşık 1 KB, çalıştırılabilir dosya ise 125 KB idi; çünkü `stdio` ile gelen her şey bağlanmıştır.

**Soru:** Derleyici hangi aşamalarda çalışıyor; ön işlemede de mi? **Cevap:** Ön işleme, derleme ve çeviri aşamalarının hepsi derleyicinin işidir; C'den nesne dosyasına giden yol daha birçok alt adım içerir ve derleyici tasarımı derslerinde ayrıntılı işlenir. Bağlayıcı (linker) ayrı bir blok olarak düşünülebilir.

### 7.3 Yükleme, haberleşme ve arka plan servisleri

Program yüklemek, programın sürece dönüşmesi demektir: sürece bir kimlik verilir, bellekte yer ayrılır, bu ayırmanın kaydı tutulur (accounting), gerekirse yürütmeden önce bağlama yapılır, gerekirse hata ayıklanır. Haberleşme mekanizması süreçler arasında (süreçler arası haberleşme, inter-process communication), kullanıcılar arasında ya da bilgisayar sistemleri arasında olabilir. Sistem programları sistem çağrılarına, sistem çağrıları da işletim sistemi servislerine ihtiyaç duyar.

Arka plan servisleri açılışta başlatılır. Bazıları sistem kapanana kadar çalışır, bazıları bir kez çalışıp sonlanır. Örnekler: ekran koruyucu, disk denetimi, süreç zamanlama, hata günlüğü, yazdırma. Hoca Windows'taki "Hizmetler" penceresini gösterdi. Bunlar çekirdekteki servisler değildir; çekirdekte olsalardı onları göremezdik. Uygulama seviyesindeki bu hizmetler bir sistem programı gibi düşünülebilir. Örneğin yazdırma ya da güncelleme hizmeti kapatılırsa onunla ilgili sistem çağrıları ve servisler çalışmaz. Bilgisayar yavaş diye hizmetleri kapatan biri, bu hizmetleri kullanan uygulamalardan beklenen yanıtı alamıyorsa yanlış bir şey yapmıştır ve hizmeti yeniden açmalıdır. Bu programlar genellikle kullanıcı tarafında çalışır, çekirdek bağlamında değil; servis, alt sistem, daemon gibi adlarla anılır.

Uygulama programları ise sistemle ilişkili değildir, kullanıcı tarafından çalıştırılır ve işletim sisteminin bir parçası sayılmaz. Komut satırından, fareyle ya da dokunma hareketleriyle başlatılabilir.

## 8. İşletim Sistemi Tasarımı ve Gerçeklenmesi

### 8.1 Hedefler

İşletim sistemi tasarımı ve gerçeklenmesi tam olarak "çözülebilir" bir problem değildir, ama başarılı olduğu kanıtlanmış bazı yaklaşımlar vardır (ekrandan, 01:35:00). Farklı işletim sistemlerinin iç yapıları çok farklı olabilir; tek bir algoritmik çözüm sunulamaz. Tasarım, her yazılım projesinde olduğu gibi gereksinim analiziyle, yani hedeflerin ve belirtimlerin tanımlanmasıyla başlar. Donanım seçimi ve sistem türü tasarımı etkiler.

- **Kullanıcı hedefleri:** Kullanımı kolay, öğrenmesi kolay, güvenilir, güvenli ve hızlı olmalıdır.
- **Sistem hedefleri:** Tasarımı, gerçeklemesi ve bakımı kolay; esnek, güvenilir, hatasız ve verimli olmalıdır.

### 8.2 Politika ve mekanizma

Politika (policy) ne yapılacağını, mekanizma (mechanism) nasıl yapılacağını belirler. Hoca örnek olarak hedef bir gömülü sistem işlemcisi ise ona uygun, bir ağ işletim sistemi ise ona uygun bir yöntem seçmek gerektiğini söyledi. Politika ile mekanizmanın ayrılması çok önemlidir, çünkü en yüksek esnekliği sağlar. Bu konu hem sistem programcılığının hem yazılım mühendisliğinin alanına girer.

### 8.3 Gerçekleme dilleri ve öykünme

İlk işletim sistemleri assembly ile yazıldı; sonra ALGOL, PL/1, B dili, ardından C ve C++ kullanıldı. Genellikle diller karışık kullanılır: çekirdek C/C++ ile, sistem programları Perl, Python ya da kabuk betikleriyle yazılabilir. Hoca, bir oyun ya da program kurarken C++ çalışma zamanı paketinin ya da .NET'in kurulmasının istenmesini buna örnek verdi. Yüksek seviyeli dil işletim sisteminin başka donanımlara taşınmasını kolaylaştırır ama daha yavaş olabilir. Öykünme (emulation), işletim sisteminin kendi donanımı olmayan (non-native) bir donanımda çalışmasını sağlar; hoca 8086 öykünücüsünü (emu8086) örnek verdi.

## 9. İşletim Sistemi Yapıları

Genel amaçlı bir işletim sistemi çok büyük bir programdır ve farklı biçimlerde yapılandırılabilir (ekrandan, 01:40:00): basit yapı (MS-DOS), daha karmaşık yapı (UNIX), katmanlı yapı (bir soyutlama) ve mikroçekirdek (Mach). Hoca slayttaki "abstraction" kelimesinin yanlış yazıldığına dikkat çekti.

### 9.1 Basit yapı: MS-DOS

MS-DOS'ta en altta donanım ve onun üzerindeki ROM'da BIOS (Basic Input Output System) aygıt sürücüleri vardır; üstte sistem programları ve uygulama programları bulunur. <!-- BELİRSİZ: MS-DOS katman şemasının karesi elde yok; ara katmanlar slayttan doğrulanamadı. --> Uygulama programları bile donanıma doğrudan erişebilir. Bu, yetki ve kaynaklara erişim açısından çok ayrıcalıklı bir yapıdır. Dersin başındaki disk düzenleme gibi programlar ve ROM üzerinde değişiklik yapan yazılımlar bu yüzden bu ortamda çalışabiliyordu.

### 9.2 Geleneksel UNIX yapısı

UNIX donanım işlevleri tarafından sınırlandırılmış, donanıma her şeyin müdahale etmesinin zararlı olacağı düşünülerek kurulmuş bir yapıdır. İki ayrı parçası vardır: sistem programları ve çekirdek. Çekirdek, sistem çağrısı arayüzünün altında ve fiziksel donanımın üstünde kalan her şeydir. En altta donanım ve her bileşen için denetleyiciler vardır; çekirdek donanımla bu denetleyiciler üzerinden haberleşir. Çekirdekte dosya sistemi, CPU zamanlama, sanal bellek gibi birçok servis bulunur. Üstte kullanıcılar, kabuklar, komutlar, derleyiciler ve sistem kütüphaneleri vardır. Kullanıcı alanından çekirdek alanına sistem çağrılarıyla, çekirdekten donanıma da çekirdek arayüzüyle geçilir.

### 9.3 Katmanlı yaklaşım

Katmanlı yaklaşımda işletim sistemi, her biri alt katmanların üstüne kurulan katmanlara bölünür (ekrandan, 01:45:00). En alt katman (katman 0) donanım, en üst katman (katman N) kullanıcı arayüzüdür. Modülerlik sayesinde her katman yalnız alt seviyedeki katmanların fonksiyonlarını ve servislerini kullanır. Hoca her katmanın kendinden öncekini ve sonrakini bildiğini, aradaki bir X katmanının üstteki katmandan istek alıp alttakine ilettiğini söyledi.

Hoca bunu yazılım mühendisliğindeki MVC (Model-View-Controller) örüntüsüne benzetti: model veritabanı, controller algoritmalar, view kullanıcının gördüğü görüntüdür. Veritabanıyla ilgili bir arıza model katmanında, arayüzle ilgili bir sorun view katmanında aranır; böylece hata en aza indirilir. İşletim sistemlerinde de donanımdan kullanıcı arayüzüne kadar farklı katmanlar vardır.

### 9.4 Mikroçekirdek

İyi, hızlı ve güvenilir bir işletim sistemi için çekirdeğin nasıl olması gerektiği sorusuna asgari gereksinimleri sağlayan mikroçekirdek (microkernel) yapısıyla cevap verilmiştir. Mach bir mikroçekirdek örneğidir; hoca Mac üzerindeki Darwin'i örnek verdi. Hoca "mikro" önekinin (mikroiktisat, mikroişlemci gibi) küçük ölçekli, asgari özellikli olmayı anlattığını hatırlattı. Mikroçekirdekte modüller arasında mesaj geçirme ile haberleşme olur ve çekirdek olabildiğince küçük tutulup yalnız asgari servisleri içerir.

Faydaları:

- Mikroçekirdeği genişletmek kolaydır.
- İşletim sistemini yeni mimarilere taşımak kolaydır.
- Daha güvenilirdir (çekirdekte daha az kod çalışır).
- Daha güvenlidir.

Dezavantajı, kullanıcı alanı ile çekirdek alanı arasındaki haberleşmenin getirdiği performans yüküdür. Çekirdek alanı kısıtlı tutulduğu için kullanıcı alanına daha çok görev yüklenir ve bu iki alan arasında yoğun geçiş gerekir. Hoca Windows sürümlerinin hemen her şeyi içeren büyük bir çekirdeğe sahip olduğunu, bunun sistemi şişirdiğini, günümüzde Windows'un da mikroçekirdek mimarisine doğru ilerlediğini söyledi.

> **Hocanın vurgusu:** Linux bir işletim sistemi değil, bir çekirdektir. Ubuntu, Debian, Pardus gibi sistemler bu çekirdeğin üzerine kurulmuş işletim sistemleridir.

### 9.5 Modüller

Günümüz işletim sistemlerinin çoğu yüklenebilir çekirdek modülleri (loadable kernel modules) kullanır (ekrandan, 01:50:00):

- Nesne yönelimli bir yaklaşım kullanır.
- Her temel bileşen ayrıdır.
- Her biri diğerleriyle bilinen arayüzler üzerinden konuşur.
- Her biri gerektiğinde çekirdeğe yüklenebilir.
- Genel olarak katmanlara benzer ama daha esnektir; Linux ve Solaris örnektir.

Hoca farklı Linux dağıtımlarının boyutlarının ve yeteneklerinin farklı olmasını, çekirdeğe yüklenebilir yeni modüller eklenebilmesine bağladı.

"Nesne yönelimli yaklaşım" ifadesinden ne kastedildiğini sordu. Bir öğrenci kalıtımı (inheritance) önerdi. Hoca nesne yönelimli tasarımın iki temel hedefini tahtaya yazdı: tutarlılığın (hocanın söylediği adla "coherence") yüksek, bağımlılığın (coupling) düşük olması.

- **Yüksek tutarlılık:** Bir bileşen, adı neyse yalnız o işi yapmalıdır. Çekirdeğe ekleme, çıkarma ya da değişiklik yapıldığında parçalar arasındaki uyum bozulmamalıdır.
- **Düşük bağımlılık:** Hem yazma, hem okuma, hem bellek ayırma, hem dosya açma kapama yapan tek bir servis yazılmamalıdır. Bellek ayırma için bir servis, okuma yazma için başka bir servis, haberleşme için başka bir servis olmalı; modüller birbirinden olabildiğince ayrı yazılmalıdır.

Hoca bunu programlamadan bir örnekle açıkladı: Bir diziyi hem sıralayan hem yazdıran bir fonksiyon 5 elemanlı dizi için kullanışlı görünebilir, ama 5 milyon elemanlı bir dizi sıralandığında hepsini yazdırmak istenmez. Bu yüzden sıralama için bir fonksiyon, yazdırma için ayrı bir fonksiyon yazılmalıdır. Fonksiyon adı bir arayüzdür ve bileşenler bu arayüzler üzerinden birbirini çağırır.

> **Ders sonrası not:** Hoca bu kavramı "coherence" diye adlandırdı. Yazılım tasarımındaki yerleşik terim "cohesion"dır (bütünlük, uyum). Hedef yüksek cohesion ve düşük coupling'dir.

Solaris'in modüler yaklaşımında (ekrandan, 01:55:00) ortada çekirdek Solaris kernel'i vardır; çevresinde şu modüller bulunur:

- zamanlama sınıfları (scheduling classes)
- dosya sistemleri (file systems)
- yüklenebilir sistem çağrıları (loadable system calls)
- çalıştırılabilir biçimler (executable formats)
- STREAMS modülleri
- çeşitli modüller (miscellaneous modules)
- aygıt ve veri yolu sürücüleri (device and bus drivers)

Hoca bunu bir binanın kaba inşaatına benzetti: kaba inşaatın üzerine ihtiyaca göre hastane de postane de yapılabilir.

### 9.6 Hibrit sistemler

Günümüz sistemlerinin çoğu tek bir modeli izlemez; performans, güvenlik ya da kullanılabilirlik ihtiyacına göre yaklaşımları birleştiren hibrit sistemlerdir. Linux ve Solaris çekirdekleri çekirdek adres alanında monolitiktir, buna ek olarak dinamik yüklenebilir modüller içerir. Windows büyük ölçüde monolitiktir ve farklı alt sistemler için mikroçekirdek özellikleri ekler.

**macOS:** Temelde bir çekirdek ortamı vardır; gerektiğinde uygulama ortamları ve servisler eklenti olarak eklenebilir.

**iOS:** iPhone ve iPad'lerde kullanılır, macOS'a benzer bir yapıya sahiptir ve macOS X çekirdeği temel alınarak geliştirilmiştir. API'lerde Objective-C kullanılır; uygulama yazılımlarında artık Swift de kullanılmaktadır.

**Android:** Google tarafından geliştirilmiştir ve açık kaynaklıdır; iOS'a benzer katmanlı bir yapısı vardır. Değiştirilmiş bir Linux çekirdeği üzerine kuruludur; süreç, bellek, aygıt sürücüsü yönetimi ve güç yönetimi eklenmiştir. Uygulamalar genellikle Java ve Android API ile geliştirilir ve Dalvik sanal makinesinde çalışır. Hoca, başka dillerle (Kotlin, React Native gibi) geliştirilen uygulamaların da sonunda dönüştürme yoluyla çalıştığını söyledi. Android mimarisi (ekrandan, 02:00:00):

| Katman | Bileşenler |
| --- | --- |
| Application Framework | Uygulama çerçevesi |
| Libraries | SQLite, openGL, surface manager, media framework, webkit, libc |
| Android runtime | Core Libraries, Dalvik virtual machine |
| Alt katman | Linux çekirdeği |

Hoca küçük ölçekli olduğu için veritabanı olarak genellikle SQLite kullanıldığını belirtti.

## 10. İşletim Sisteminde Hata Ayıklama ve Performans Ayarlama

### 10.1 Hata ayıklama

Hata ayıklama (debugging), hataları (bug) bulup düzeltmektir (ekrandan, 02:05:00). İşletim sistemi hata bilgisini içeren günlük dosyaları (log files) üretir. Uygulama hatası, sürecin belleğini yakalayan bir core dump dosyası üretebilir. İşletim sistemi hatası, çekirdek belleğini içeren bir crash dump dosyası üretebilir.

Hoca günlük tutmanın önemini örneklerle anlattı. Ciddi bir C programında her `malloc` ya da `realloc` işleminin ne zaman ve ne kadar yer ayırdığı günlüğe yazılmalıdır. Öğrenci bilgi sistemlerinde de ders ekleme, silme ya da grup değiştirme gibi işlemler günlüğe yazılır; böylece veri bütünlüğü korunur ve güvenlik sorunlarında kanıt olarak kullanılabilir. Günlüklerin anlamlandırılması da gerekir ve günlüklerin kaydında da hata olabilir. Ağ işletim sistemlerinde dosya kopyalama gibi işlemler de güvenlik için günlüğe yazılır.

Core dump için hoca Windows Görev Yöneticisi'nde çalışan bir metin düzenleyici süreci için "döküm dosyası oluştur" (create dump file) seçeneğini kullandı. Dosya o andaki bellek içeriğini içerir ve ikili biçimdedir; çözümlenmesi için ayrı yazılımlar gerekir. İçinde sürecin kimliği, kullandığı değişkenler, veriler, yığın ve öbek (heap) bellek bilgisi gibi özellikler saklıdır. Döküm dosyası, program istisna nedeniyle aniden çöktüğünde (crash) kurtarılabilecek kadarını kurtarmak için gerekir. Hoca kelime işlemcilerin otomatik kurtarma dosyalarını benzer bir fikir olarak verdi, ama bunun uygulama tarafında ayrı bir mekanizma olduğunu, işletim sisteminin kendi hata ayıklaması için dökümü ayrıca kullandığını belirtti. Crash dump ise çekirdek belleğini içerir. İmtiyazlı haklarla çekirdek belleğine zarar verilirse bilgisayarı yeniden başlatmak, diskte kalıcı değişiklik yapılırsa işletim sistemini yeniden kurmak gerekebilir.

Çökmelerin ötesinde, performans ayarlama sistem performansını iyileştirebilir. Bazen etkinliklerin izleme listeleri (trace listings) analiz için kaydedilir. Profilleme (profiling), istatistiksel eğilimleri bulmak için komut işaretçisinin (instruction pointer) periyodik olarak örneklenmesidir. Hoca bellek sızıntısı gibi donanım kullanımıyla ilgili sorunların kaydedilmesinin ve ileriye dönük tahmin için düzenli ölçüm yapılmasının da sistem hata ayıklamasında kullanıldığını söyledi.

Slayttaki Kernighan yasası: "Hata ayıklama, kodu baştan yazmaktan iki kat zordur. Bu yüzden kodu olabildiğince zekice yazarsanız, tanım gereği onun hatasını ayıklayacak kadar zeki değilsinizdir."

> **Hocanın vurgusu:** Kod şiir ya da edebi eser yazar gibi yazılmaz; olabildiğince sade ve anlaşılır olmalıdır, çünkü hatasını ayıklamak da kolay olmalıdır. Akademik makaleler bile sade cümlelerle yazılır. C'de `i++` ile `--i`'yi aynı ifadede dizi indisi içinde birleştiren türden şüpheli ifadelerden kaçınılmalıdır.

### 10.2 Performans ayarlama

Performans, darboğazlar kaldırılarak iyileştirilir (ekrandan, 02:10:00); örneğin gereksiz süreçlerin çalışması engellenir, bellek kullanımı iyileştirilir. İşletim sistemi sistem davranışının ölçülerini hesaplayan ve gösteren araçlar sunmalıdır; örneğin `top` programı ya da Windows Görev Yöneticisi. Solaris'teki DTrace de bu amaçla kullanılan bir araçtır.

Hoca burada sordu: Windows Görev Yöneticisi bir sistem programı mı, bir servis mi, yoksa bir sistem çağrısı mı? Bir öğrenci "servis" dedi. Hoca tahtaya kullanıcı, çekirdek ve donanımı çizdi: çekirdekteki servisler en alttadır, onları kullanmayı sağlayan sistem çağrıları onların üstündedir, kullanıcı alanında da kullanıcı ve sistem uygulamaları vardır. Görev Yöneticisi sistem çağrılarını, onlar da çekirdekteki servisleri tetikler; dolayısıyla Görev Yöneticisi bir sistem programıdır. Kullanıcı programı değildir, çünkü kullanıcı tarafından yazılmamış ya da indirilip kurulmamıştır; sistemle birlikte gelir ve sistem performansıyla ilgili bilgileri gösterir.

> **Hocanın vurgusu:** Windows'taki "Hizmetler" (services) ile çekirdekteki servisler karıştırılmamalıdır. Gerçekten çekirdekte olan bir servise kullanıcı erişemez. Windows hizmetlerinden bazılarını durdurmak için yönetici yetkisi gerekir, ama yine de bunlar işletim sisteminin sistem yazılımlarıdır. Çekirdek servisleri ise bölümün başındaki şemada görülen süreç yönetimi, okuma, yazma gibi servislerdir.

## 11. Sistem Üretimi ve Önyükleme

### 11.1 İşletim sistemi üretimi (SYSGEN)

İşletim sistemleri bir makine sınıfında çalışmak üzere tasarlanır; sistem her bilgisayarın kendine özgü ortamı için yapılandırılmalıdır. Hoca örnek olarak Linux çekirdeğinin bir Android telefonda, bir Linux sunucuda ya da bir kişisel bilgisayarda çalışmasına göre sistemin farklı üretilmesi gerektiğini söyledi. SYSGEN programı belirli donanım sisteminin yapılandırması hakkında bilgi toplar ve sisteme göre ayarlanmış, daha verimli bir çekirdek üretmek için kullanılır.

### 11.2 Sistem önyüklemesi (boot)

Sisteme güç verildiğinde yürütme sabit bir bellek konumundan başlar (ekrandan, 02:15:00). İlk önyükleme kodunu tutmak için firmware ROM kullanılır. Hoca bunu her C programının `main`'den başlamasına benzetti: düğmeye basınca ROM'dan bazı şeyler belleğe yüklenir, bu da işletim sisteminin çalışacağı yeri etkinleştirir, sonra sistem açılır ve CLI ya da GUI'den uygulama yazılımlarına kadar her şey gelir. İşletim sistemi donanım tarafından başlatılabilmesi için donanıma erişilebilir olmalıdır.

Hoca ROM türlerini anlattı:

- **ROM:** Bir kez yazılır, sonra değiştirilemez.
- **PROM (Programmable ROM):** Kullanıcı bir kez programlar, sonra programlanamaz.
- **EPROM (Erasable PROM):** Silinip yeniden yazılabilir; silme genellikle morötesi (ultraviyole) ışıkla yapılır, bu yüzden zordur. Eski bilgisayarlarda BIOS güncellemesi için entegre anakarttan sökülür, başka bir bilgisayarda güncellenirdi.
- **EEPROM (Electrically Erasable PROM, E²PROM):** Elektrikle silinir. Günümüzde BIOS güncellemesi bir yazılımla elektrikle silme ve yeniden programlama yoluyla yapılır.

**Bootstrap loader:** ROM ya da EEPROM'da saklanan küçük bir koddur; çekirdeği bulur, belleğe yükler ve başlatır. Hoca "strap" kelimesinin ayakkabı bağcığı anlamına geldiğini ve dışarı çıkmadan önce ayakkabı bağlama benzetmesinin yapıldığını açıkladı. Bazen iki adımlı bir süreç vardır: ROM kodu sabit konumdaki önyükleme bloğunu (boot block) yükler, o da bootstrap loader'ı diskten yükler. Yaygın bir bootstrap loader olan GRUB, birden fazla diskten, sürümden ve çekirdek seçeneğinden çekirdek seçmeyi sağlar; örneğin bir bilgisayara birden fazla işletim sistemi kurulduğunda hangisinin açılacağı seçilir. Çekirdek yüklenince sistem çalışır duruma gelir.

> **Hocanın vurgusu:** Mekanizmayı bilmek önemlidir: düğmeye basılır; ROM'daki bootstrap loader okunur; bu loader çekirdeği ana belleğe (RAM) yükler; işletim sistemi çalışmaya başlar.

### 11.3 Bölüm özeti

Hoca dersi servis şemasına dönerek özetledi: En altta donanım vardır. İşletim sistemi servisleri çekirdekte bulunur. Bunların üstünde kullanıcı alanından çekirdek alanına geçiş için kullanılan sistem çağrısı arayüzü vardır. Kullanıcı tarafında kullanıcıya hizmet veren sistem programları (GUI ya da derste gösterilen uygulamalar) bulunur. En üstte kullanıcı ve uygulama yazılımları vardır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:59): Çalışan Windows sisteminde, kullanıcı kipindeki bir komut istemcisinden sistemin kendi diskini biçimlendirmeye yönelik bir komut verilirse ne olur?

> **Çözüm:** İşletim sistemi isteği reddeder ve "erişim reddedildi" der. Kullanıcı kipinde yeterli yetki yoktur; çekirdek bu isteği geri çevirir. Bilgisayar MS-DOS gibi başka bir sistemle açılsaydı disk tamamen sıfırlanabilirdi.

**Soru 2** (derste sözlü, 00:24:05): İşletim sistemi servislerindeki "accounting" ne demektir? Neyin muhasebesi yapılır?

> **Çözüm:** Kaynak kullanımının muhasebesidir: hangi kullanıcının ne kadar ve hangi tür kaynak kullandığı, ne kadar kaynağın boş olduğu izlenir. Günlük tutma (logging) ile karıştırılmamalıdır.

**Soru 3** (derste sözlü, 00:41:27): `read`/`fread` ile sabit diskten okunan veri nereye alınır?

> **Çözüm:** RAM'e, yani geçici belleğe alınır. Gerekirse orada işlenir, sonra başka bir kalıcı bölgeye yazılır. Diskten diske doğrudan aktarım yapılmaz.

**Soru 4** (derste sözlü, 00:52:26): Linux'ta bir süreci `kill` ile nasıl sonlandırırsınız? `-9` ne işe yarar?

> **Çözüm (derste tam verilmedi):** `kill -9 <PID>` biçiminde yazılır; PID sürecin kimliğidir. `-9`, SIGKILL sinyalini gönderir; süreç bu sinyali yakalayamaz ve hemen sonlandırılır. Seçenek verilmezse varsayılan olarak SIGTERM gönderilir.

**Soru 5** (derste sözlü, 01:17:57): MS-DOS gibi küçük bir sistemde makinenin her şeyine sahibiz. Güvenlik dışında bunun dezavantajı nedir?

> **Çözüm:** Her işi kendimiz ayrıntılı yapmak zorundayız; hazır yardımcı fonksiyonlar ve sistem programları yoktur. Ekrana yazdırmak için bile çok satır kod gerekebilir. Bu ihtiyaç sistem programı kavramını ortaya çıkarır.

**Soru 6** (derste sözlü, 01:24:44): Assembler ile derleyici arasındaki fark nedir?

> **Çözüm:** Derleyici daha geniş bir kavramdır. Ön işleme (`.c` → `.i`), derleme (`.i` → `.s`) ve çeviri (`.s` → `.o`) aşamalarının hepsi derleyicinin işidir; assembler, assembly kodunu makine koduna çeviren ve derleyicinin altında çalışan bir birimdir. Bağlayıcı ayrı bir bloktur.

**Soru 7** (ekrandan ve derste sözlü, 01:49:45): Yüklenebilir çekirdek modüllerinde "nesne yönelimli yaklaşım" ile ne kastedilir?

> **Çözüm:** Her temel bileşen ayrıdır, diğerleriyle bilinen arayüzler üzerinden konuşur ve gerektiğinde yüklenir. Tasarım hedefi bileşen içi tutarlılığın (cohesion) yüksek, bileşenler arası bağımlılığın (coupling) düşük olmasıdır.

**Soru 8** (derste sözlü, 02:09:00): Windows Görev Yöneticisi bir sistem programı mı, servis mi, sistem çağrısı mı?

> **Çözüm:** Sistem programıdır. Kullanıcı alanında çalışır, sistem çağrılarını tetikler, onlar da çekirdekteki servisleri çalıştırır. Kullanıcı tarafından yazılmamış ya da kurulmamıştır; sistemle birlikte gelir.

## Dersin Toparlaması

Bu derste işletim sistemi, katmanları üzerinden yukarıdan aşağıya incelendi. En üstte kullanıcı arayüzleri (CLI, GUI, batch) ve sistem programları vardır. Kullanıcıların çoğu işletim sistemini bu programlar üzerinden görür. Sistem programları ve uygulamalar, çoğunlukla bir API aracılığıyla sistem çağrılarını kullanır. Sistem çağrıları kullanıcı alanından çekirdek alanına tek geçiş yoludur; numaralandırılmış bir tablo üzerinden çağrılır ve parametreleri yazmaçlar, bellek blokları ya da yığın ile alır. Çekirdekte program yürütme, G/Ç, dosya sistemi, haberleşme, kaynak tahsisi, muhasebe, hata algılama, koruma ve güvenlik servisleri bulunur.

Dersin ikinci yarısında işletim sisteminin nasıl tasarlandığı ve yapılandırıldığı konuşuldu: politika ile mekanizmanın ayrılması; basit, monolitik, katmanlı, mikroçekirdek, modüler ve hibrit yapılar; hata ayıklama için günlükler ve döküm dosyaları; performans ayarlama araçları; sistem üretimi ve bootstrap loader ile önyükleme. Hoca bir sonraki derste süreç yönetimine (process management) geçileceğini, laboratuvarda da kabuğun tanıtılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
