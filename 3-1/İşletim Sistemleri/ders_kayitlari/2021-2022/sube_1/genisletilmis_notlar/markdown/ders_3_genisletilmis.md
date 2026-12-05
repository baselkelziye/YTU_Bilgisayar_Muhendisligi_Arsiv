# Ders 3 Genişletilmiş Notu: İşletim Sistemi Yapıları, Süreç Kavramı ve Süreç Zamanlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Örnek Sistemler: MS-DOS ve FreeBSD
- 2. Sistem Programları
- 3. İşletim Sistemi Tasarımı ve Gerçeklenmesi
- 4. İşletim Sistemi Yapıları
- 5. Süreç Kavramı
- 6. Süreç Durumları
- 7. Süreç Kontrol Bloğu ve Bağlam Değişimi
- 8. İş Parçacıklarına Kısa Bir Bakış
- 9. Süreç Zamanlama ve Kuyruklar
- 10. Zamanlayıcı Türleri
- 11. Mobil Sistemlerde Çok Görevlilik
- 12. Bağlam Değişiminin Maliyeti
- 13. Süreç Yaratma: fork, exec ve wait
- Örnek Sorular
- Dersin Toparlaması

## 1. Örnek Sistemler: MS-DOS ve FreeBSD

Ders, Silberschatz'ın *Operating System Concepts* (9. baskı) kitabının 2. bölüm slaytlarının sonundan devam etti. Hoca bir önceki derste nerede kalındığını hatırlattı ve işletim sistemlerinin çalışma mantığını en basit örnekten, MS-DOS'tan başlayarak tekrar etti. Bunun illa MS-DOS olması gerekmediğini, herhangi bir DOS için aynı şeyin geçerli olduğunu da ekledi.

### 1.1 MS-DOS

Slayttaki maddeler şunlardır (ekrandan, 00:05:00):

- Single-tasking (tek görevli).
- Sistem açılınca kabuk (shell) çağrılır.
- Program çalıştırmanın basit bir yolu vardır; süreç (process) yaratılmaz.
- Tek bir bellek alanı vardır.
- Program belleğe yüklenir, çekirdek dışındaki her şeyin üzerine yazılır.
- Program bitince kabuk yeniden yüklenir.

MS-DOS tek görevli bir ortamdır. Tek kullanıcı vardır ve bütün kaynaklar ona aittir. Kullanıcının program çalıştırmak için girebileceği komutlar vardır. Bu komutları yorumlayan ve karşılığındaki işi yapan bir komut yorumlayıcısı (command interpreter) bulunur. Hoca bunu eski sistemlerle bağladı: komut yorumlayıcısı, eski sistemlerdeki insan operatörün yerini almıştır. Kanlı canlı bir operatörle konuşmak yerine bir programın çalıştırılması ya da sonlandırılması gibi istekleri komut yorumlayıcısına söylersiniz.

Burada süreç kavramı bile yoktur. Program belleğe yüklenir ve doğrudan çalıştırılır. Sanal bellek (virtual memory) gibi bir yapı da yoktur; bellekte ne varsa doğrudan o kullanılır. Dolayısıyla çalıştırılabilecek programın boyutu mevcut bellekle sınırlıdır.

Slaytta iki şekil vardır: (a) sistem açılışında, (b) bir program çalışırken. Hoca iki şekil arasındaki üç farka dikkat çekti:

1. (a)'da boş bellek (free memory) fazla, (b)'de az.
2. (b)'de fazladan bir "process" kutusu var.
3. Komut yorumlayıcısı (b)'de (a)'dakinden daha küçük bir alan kaplıyor.

Üçüncü fark bir çizim hatası değildir. Belleği etkin kullanmak için komut yorumlayıcısı iki parçaya ayrılmıştır:

- **Kalıcı (resident) kısım:** Adı üstünde, sürekli bellekte durur.
- **Geçici (transient) kısım:** Sistem açılışında bellektedir. Ama bir komut yazılıp karşılığında bir program çalıştırılacağı zaman bellekten kaldırılır.

Böylece programa ayrılabilecek boş alan büyür. Açılan alana çalıştırılacak program yerleştirilir ve çalıştırılır. Program bitince komut yorumlayıcısına dönülür: kalıcı kısım geçici kısmı tekrar belleğe kopyalar ve kabuk çalışmaya devam eder. Hoca bunu "oldukça basit, ilkel bir yapı" diye niteledi.

### 1.2 FreeBSD

Hoca, aynı dönemin Unix sistemlerine geçti. Unix dünyasında iki farklı dağıtım çizgisi olduğunu, bunlardan birinin Berkeley Software Distribution (BSD) olduğunu ve FreeBSD'nin hâlâ sürdüğünü söyledi. <!-- BELİRSİZ: Hocanın andığı diğer Unix sürümünün adı altyazıda "Unix System 4.5" diye bozuk geçiyor; büyük olasılıkla System V kastedildi. -->

Slayttaki maddeler şunlardır (ekrandan, 00:15:00):

- Unix türevi (Unix variant).
- Çok görevli (multitasking).
- Kullanıcı oturum açar, ardından kullanıcının seçtiği kabuk çağrılır.
- Kabuk, süreç yaratmak için `fork()` sistem çağrısını çalıştırır.
  - Programı sürece yüklemek için `exec()` çalıştırılır.
  - Kabuk sürecin bitmesini bekler ya da kullanıcı komutlarıyla devam eder.
- Süreç şu kodla çıkar: `code = 0` hata yok; `code > 0` hata kodu.

Slayttaki bellek şekli aşağıdan yukarı kernel, process B, interpreter, process C, free memory, process D kutularından oluşur. Yani bellekte aynı anda birden fazla süreç bulunur.

Burada çok görevli bir ortam vardır: birden fazla kullanıcı ve her kullanıcının birden fazla süreci. İşler daha karışıktır. Birden fazla kullanıcı olduğu için bir oturum açma (login) mekanizması gerekir. Oturum açıldıktan hemen sonra sistemin kullanıcıdan komut alabilir hâle gelmesi gerekir. Bunun için kullanıcının tercih ettiği kabuk çalıştırılır. Hoca, kabukları konuşurken "A shell, B shell, C shell, K shell, Z shell derken alfabe kadar shell var" dediklerini hatırlattı.

Kabuk her seferinde kullanıcıdan yeni bir komut alır. Komutun gerektirdiği şey çoğu zaman başka bir programın çalıştırılmasıdır. Bunun için kabuk `fork` sistem çağrısıyla yeni bir süreç oluşturur. Bu süreç aslında kabuğun bir kopyasıdır. Sonra asıl çalıştırılmak istenen programın içeriği `exec` ile bu yeni sürece yüklenir. Ardından komutun sonucu takip edilir. Linux sistemlerdeki genel davranış şudur: süreç her şey yolunda giderek düzgün biterse geri dönüş kodu olarak 0 verir; 0'dan farklı bir kod veriyorsa bir hata vardır ve incelenmesi gerekir.

## 2. Sistem Programları

Hoca, bilgisayar sistemini konuşurken söylenen dört bileşeni hatırlattı: donanım, işletim sistemi, uygulamalar ve kullanıcılar. Uygulamalar kısmında sistem programları ve uygulama programları vardır. Sistem programları, sistemin ayakta kalması ve kullanılabilir olması için en temel servisleri verir.

Slayttaki sınıflama şöyledir (ekrandan, 00:20:00): sistem programları program geliştirme ve çalıştırma için uygun bir ortam sunar ve şu gruplara ayrılabilir:

- Dosya işlemleri (file manipulation)
- Durum bilgisi (status information), bazen dosyada saklanır; dosya değiştirme (file modification)
- Programlama dili desteği (programming language support)
- Program yükleme ve çalıştırma (program loading and execution)
- İletişim (communications)
- Arka plan servisleri (background services)
- Uygulama programları (application programs)

Kullanıcıların çoğunun işletim sistemine bakışını gerçek sistem çağrıları değil, sistem programları belirler.

Hoca bugünden örnekler verdi. Bir işletim sisteminin haberleşebilmesi için bir sistem servisine ihtiyaç vardır. Bugün haberleşme Wi-Fi, Ethernet ya da 3G gibi hangi ortam üzerinden olursa olsun, üst seviyede IP protokolü üzerinden yürür. Dolayısıyla arka planda etkin bir IP yığınının (IP stack) çalışıyor olması gerekir. Benzer şekilde, bir sistemde uygulama yazılabilmesi için programlama dili desteği gerekir: o dille yazılan kodu derleyecek bir derleyici. Çalıştırılacak programı yüklemek için bir yükleyici (loader) ve çalıştırmayı sürdürecek yapılar gerekir. Bunların hepsi sistem programıdır.

Sistem programları çoğu zaman işletim sistemiyle birlikte başlar. Hoca ileride görülecek Linux süreç ağacını örnek gösterdi: `init` süreciyle başlanır, `init` de daemon'ları yaratmaya başlar. Daemon, sistem ayakta olduğu sürece çalışan ve diğer uygulamalara hizmet veren yapıdır. Bazı sistemlerde service, bazılarında daemon, bazılarında subsystem diye geçer; fark etmez. Hepsi sistem için kritik bir işlevi yerine getirir ve sistem açık kaldıkça çalışmalıdır.

## 3. İşletim Sistemi Tasarımı ve Gerçeklenmesi

### 3.1 Tasarım

Hoca, işletim sistemi tasarımının matematiksel bir dille ifade edilemeyeceğini söyledi. İşletim sistemini formüle ederek tasarlamak mümkün ya da kolay değildir. Bunun yerine yaklaşımlar ortaya atılmış, bu yaklaşımların sonuçları değerlendirilmiş ve duruma göre devam edilmiştir.

Örnek olarak Windows'u verdi: Windows 95, NT 4.0, sonra XP gibi sürümler boyunca çekirdek yapısının nasıl olması gerektiği sürekli değişmiştir. Denendikçe zayıflığı, tersliği ya da yan etkisi görülen yapılar değiştirilmiştir. Aynı şey Unix sistemleri için de geçerlidir. Baştan bir işletim sistemi tasarlanmış ve hep aynısı kullanılıyor gibi bir durum yoktur. Bu yüzden tasarım konusunda yaklaşımlara bakılır: monolitik yaklaşım, modüler yaklaşım vb.

### 3.2 Gerçekleme dili

Slayttaki maddeler şunlardır (ekrandan, 00:25:00):

- Çok çeşitlilik var:
  - İlk işletim sistemleri assembly dilinde yazıldı.
  - Sonra Algol, PL/1 gibi sistem programlama dilleri.
  - Bugün C, C++.
- Gerçekte genellikle bir dil karışımı kullanılır:
  - En alt seviyeler assembly.
  - Ana gövde C.
  - Sistem programları C, C++, Perl ve Python gibi betik dilleri, kabuk betikleri.
- Yüksek seviyeli dil başka donanıma taşımayı (port) kolaylaştırır, ama daha yavaştır.
- Emülasyon (emulation), bir işletim sisteminin kendi donanımı olmayan bir donanımda çalışmasını sağlayabilir.

Hoca C'nin yerinin küçümsenmemesi gerektiğini vurguladı: Python bile C ile derlenir; Python yorumlayıcısının kendisi C'den çıkmadır.

Peki neden assembly'den C'ye doğru gidilmiş, neden gövdede C kullanılıp üstüne betik dilleri eklenmiştir? Amaç taşınabilirliktir (portability). Assembly seviyesinde komutlar sistemden sisteme, mimariden mimariye değişir ve her biri için düzeltilmeleri gerekir. Yüksek seviyede ise farklı sistemlerde de sağlanan ortak fonksiyonlar kullanılır. Ama yukarı doğru çıktıkça, yani soyutladıkça ve donanımdan uzaklaştıkça sistem yavaşlar.

> **Hocanın vurgusu:** Taşınabilirlik ile hız arasında bir ödünleşim (trade-off) vardır. Bunu aklınızda tutun.

## 4. İşletim Sistemi Yapıları

Hoca bu bölümün planını şöyle çizdi: önce basit yapı (simple structure) olarak MS-DOS'a bakılacak ("yine MS-DOS'u yerden yere vuracağız"), sonra ilk ortaya atılan Unix yapısına, ardından bu yapıyı adım adım değiştirmek ve iyileştirmek için ortaya atılan yaklaşımlara.

### 4.1 Basit yapı: MS-DOS

Bilgisayar açılırken donanıma gömülü bir firmware vardır. Kişisel bilgisayarda buna BIOS (Basic Input Output System) denir. BIOS sistemin temel fonksiyonlarının kullanılmasını sağlar.

MS-DOS'ta yapı şöyledir: BIOS'un doğrudan desteklediği aygıtlar BIOS sürücüleriyle kullanılır. BIOS seviyesinde doğrudan destek yoksa MS-DOS'un kendi aygıt sürücüleri (device driver) devreye girer. Hoca en güzel örnek olarak diskleri verdi: sabit diskler BIOS tarafından destekleniyordu, ama sonradan çıkan optik diskler (CD-ROM'lar) doğrudan desteklenmiyordu. Bunun için MS-DOS'un bir aygıt sürücüsü vardı ve BIOS'un temel fonksiyonlarını kullanarak üstteki sektör-silindir yapısını kendisi gerçekliyordu.

Bu da yetmeyebiliyordu. Özellikle kendi yaptığınız, özel (custom) bir donanımı desteklemek için kalıcı sistem programının (resident system program) içinden doğrudan BIOS aygıt sürücüsüne bir ok vardır; yani kalıcı sistem programının içine kendi sürücünüzü koyabiliyordunuz. Hatta onun üstünde çalışan uygulama programı bile doğrudan BIOS sürücüsüne erişebiliyor, uygulama seviyesinde sürücü yazılabiliyordu.

Hoca bunu bilgisayar ağlarındaki OSI katmanlarıyla karşılaştırdı. Katmanlı bir yaklaşımda her katmanın görevi ve sınırları bellidir. MS-DOS'ta ise katmanlar vardır ama "süzgeç gibi delik deşik"tir. Bu yüzden katmanlı bir yapıdan söz etmek mümkün değildir.

### 4.2 Geleneksel Unix: monolitik çekirdek

Unix tarafında işler biraz daha karışıktır. Hoca bunun nedenini hatırlattı: MS-DOS tek görevli, Unix çok görevli bir sistem olarak tasarlanmıştır.

Slayttaki metin şöyledir (ekrandan, 00:30:00): Unix, donanım işlevselliğiyle sınırlı olduğu için ilk Unix sınırlı bir yapılanmaya sahipti. Unix iki ayrılabilir parçadan oluşur:

- Sistem programları
- Çekirdek (kernel)
  - Sistem çağrısı arayüzünün altında ve fiziksel donanımın üstünde kalan her şeyden oluşur.
  - Dosya sistemi, CPU zamanlama, bellek yönetimi ve diğer işletim sistemi işlevlerini sağlar; tek bir seviye için çok sayıda işlev.

Yapının şekli şöyledir (ekrandan, 00:35:00, "Beyond simple but not fully layered", yukarıdan aşağı):

```text
(the users)
shells and commands / compilers and interpreters / system libraries
---------------- system-call interface to the kernel ----------------
Kernel:
  signals, terminal handling | file system           | CPU scheduling
  character I/O system       | swapping, block I/O   | page replacement
  terminal drivers           | disk and tape drivers | demand paging, virtual memory
---------------- kernel interface to the hardware -------------------
terminal controllers, terminals | device controllers, disks and tapes | memory controllers, physical memory
```

Sistem programı tarafında kabuk, komutlar, varsa yorumlayıcılar ve sistem kütüphaneleri vardır. Altta çekirdek ve çekirdeğin içinde işletim sisteminin yerine getirmesi gereken bütün temel işlevler bulunur: süreçler arası iletişim (inter-process communication) için sinyaller ve sinyal işleyiciler, CPU zamanlama, dosya sistemi, takas yöneticisi (swap manager), disk, teyp ve benzeri aygıtların sürücüleri, terminal sürücüleri. Hoca buradaki terminalin komut satırı arayüzü değil, uzak terminal gibi yapılar olduğunu belirtti. Yani bu, monolitik, kocaman bir çekirdektir.

### 4.3 Monolitik yapının artısı ve eksisi

Eksilerinden biri gerçekleme zorluğudur. Kocaman bir blok gerçeklendiği için olası hataları ayıklamak (debug), bulmak ve temizlemek zordur. Parçalara bölündüğünde yönetim birçok açıdan kolaylaşır.

Hoca avantajı öğrencilere sordu ("Kendi kendime konuşmadığımı kanıtlamak adına biriniz cevap verirse çok mutlu olurum").

**Soru:** Bir yerde problem olduğunda tek bir katmanla uğraşmak bütün katmanlarla uğraşmaktan daha kolay olduğu için olabilir mi? **Cevap:** Yapı katmanlı olsaydı evet. Ama burada monolitik yapıdan söz ediliyor; şekildeki kutular yanıltmasın, çekirdek içinde her şeyin bulunduğu tek kocaman bir alan var, kendi içinde katmanlara bölünmüş değil.

**Soru:** Tek parça olduğu için hızlı olabilir mi? **Cevap:** Aynen öyle.

Hoca nedenini açıkladı. Bugün bütün işletim sistemleri bu monolitik yapıyı parçalamaya, kendi çekirdekleri üzerinde bir evrim geçirmeye çalışıyor. Temel neden yönetilebilirlik ve yeni işlevleri daha kolay ekleyip çıkarabilmektir. Ama eklenen her mekanizmanın bir bedeli vardır. Örneğin dosya sistemini çekirdekten çıkarıp kullanıcı seviyesinde gerçeklerseniz, dosya sistemine gelen her isteği bir daha sistem çağrısıyla çekirdek seviyesine aktarmanız gerekir. Yapının bir parçasını farklı bir katmanda gerçeklediğinizde araya bir haberleşme mekanizması koymanız gerekir ve bu mekanizma otomatik olarak ek yük (overhead) getirir. Monolitik yapıda bu ek yük olmadığı için işler belli açılardan daha hızlı yürür.

> **Hocanın vurgusu:** Monolitik çekirdeğin dezavantajı yönetim ve hata ayıklama zorluğu, avantajı ise katmanlar arası haberleşme yükü olmadığı için hızdır.

### 4.4 Katmanlı yaklaşım

Çekirdeği küçültmek ve modüler hâle getirmek için ortaya atılan yaklaşımlardan biri katmanlı yaklaşımdır (layered approach). Slayttaki tanım (ekrandan, 00:40:00): işletim sistemi, her biri alttakinin üstüne kurulan katmanlara (seviyelere) bölünür. En alt katman (katman 0) donanım, en üst katman (katman N) kullanıcı arayüzüdür. Modülerlik gereği katmanlar, her biri yalnız alt seviye katmanların işlevlerini ve hizmetlerini kullanacak şekilde seçilir. Şekil iç içe halkalardan oluşur: merkezde layer 0 (hardware), sonra layer 1, ..., en dışta layer N (user interface).

Her katman üst katmana hizmet verir, alt katmandan hizmet alır. Bu kâğıt üzerinde çok güzel görünür ama söylendiği kadar kolay tasarlanamaz. Her katmana öyle işlevler yerleştirmek gerekir ki alttan hizmet alsın, üste hizmet versin. Bütün bileşenleri dizdiğinizde hangi hizmetin hangi katmanda olacağını belirlemek kolay değildir.

Bazı ilişkiler temiz biçimde belirlenebilir. Örneğin ikincil bellek ya da teyp erişimi için bir aygıt sürücünüz varsa, bunun bellek yönetimi rutinlerine hizmet vereceğini bilirsiniz. Dolayısıyla bellek yönetimi modülü bir üst katmanda olacaktır. Sanal belleğin yedekleme aygıtı sürücüsünden daha yukarıda olması gerektiği baştan söylenebilir.

İşler şöyle karışır. Yedeklemeyi başlattığınızı düşünün. G/Ç'nin tamamlanmasını beklerken CPU'yu başka bir sürece atamak istersiniz. Bunun için CPU zamanlayıcısının sizin altınızda olması gerekir. Ama öbür taraftan CPU zamanlayıcısının da bellek yönetimine ihtiyacı vardır: örneğin orta vadeli zamanlama yapacaksanız, takas (swap in, swap out) için belleğin durumunu bilmeniz gerekir. Böylece bellek yönetimi yukarıda, teyp sürücüsü aşağıda, CPU zamanlayıcısı onun da aşağısında olmalı; ama CPU zamanlayıcısı bellek yönetimine ihtiyaç duyuyor. "Ne oldu? Olmadı gibi."

Bu yüzden katmanlı yaklaşımın gerçek hayatta doğrudan, birebir bir karşılığı pek yoktur. Hoca aslında bu yaklaşımların hiçbirinin gerçek hayatta tam karşılığı olmadığını, genelde hibrit sistemler bulunduğunu söyledi. Örneğin Windows çekirdeği için "modüler" diyen vardır, ama çekirdeğin büyük kısmı monolitik, küçük bir kısmı modülerdir. Linux'ta ise büyük kısım modülerdir ama monolitik bir parçası vardır.

### 4.5 Mikroçekirdek

Unix büyüdükçe monolitik yapısı hantallaştı ve bir çözüm arayışı başladı. Bu arayışta mikroçekirdek (microkernel) yapısı kurulabilir mi diye bakıldı. Mikroçekirdeğin ilk örneği Mach'tır. Hoca, macOS X'in temelinin de Mach'a benzeyen bir yapı olduğunu söyledi.

Temel yaklaşım şudur: çekirdekte mümkün olduğunca yalnız olmazsa olmaz modüller bırakılır. Örneğin CPU zamanlayıcısı, bellek yönetimi, süreçler arası iletişim. Geri kalan her şey, örneğin aygıt sürücüleri ve dosya sistemi, uygulama programları gibi kullanıcı programı olarak gerçeklenir. Bu programlar arasındaki haberleşme mesaj geçirme (message passing) ile sağlanır: uygulama tarafındaki bir servisin mesajı mikroçekirdek üzerinden geçerek öbür tarafa iletilir.

Slayttaki şekil şöyledir (ekrandan, 00:45:00):

```text
user mode:    [Application Program]   [File System]   [Device Driver]
                     |  <-- messages -->  |  |  <-- messages -->  |
kernel mode:  microkernel: (Interprocess Communication) (memory managment) (CPU scheduling)
                                   |                                  |
              hardware
```

Hoca şekle dikkat çekti: uygulama programı ve dosya sistemi ikisi de kullanıcı modunda olduğu hâlde haberleşmeyi doğrudan kullanıcı modunda yapmazlar; mesaj çekirdek modundan geçer. Dosya sistemi, uygulamanın ihtiyacı yüzünden alt seviyede bir aygıta erişmesi gerektiğinde aygıt sürücüsüne yine çekirdek üzerinden mesaj gönderir. Cevap da aynı yoldan döner. Bu, her iş için sürekli sistem çağrısı oluşturmak demektir. Bu kadar çok sistem çağrısı olunca performans ister istemez düşer.

Hoca en güzel örnek olarak Windows NT'yi verdi. NT'de mikroçekirdek yapısı, hatta katmanlı bir yapıyla birlikte vardı. Ama ilk çıktığındaki performansı Windows 95'ten bile kötüydü. Sonra Windows NT 4.0 çıkarıldı. Orada mikroçekirdeğin üstündeki katmanlarda duran servisler kullanıcı modundan çıkarılıp çekirdek seviyesine alındı. Yani mikroçekirdeğin içinde katmanlar oluşmaya başladı. Artık o bir mikroçekirdek değil, "bildiğin makro kernel"dir; yapı yine monolitiğe doğru gitti. Ama arada ciddi bir performans iyileşmesi oldu.

### 4.6 Yüklenebilir çekirdek modülleri

Bugün daha çok kullanılan ya da benimsenen yapı yüklenebilir çekirdek modülleridir (loadable kernel modules). Temel bileşenlerin her biri bir modül hâline getirilir ve modüllerin çeşitli arayüzler üzerinden birbiriyle konuşması planlanır.

Linux çekirdeğinden örnek: bir bileşeni modül olarak derleyip sisteme öyle yerleştirebilirsiniz. İhtiyaç duyulduğunda `insmod` ile o modül yüklenir, ihtiyaç bitince `rmmod` ile kaldırılır. Modüller arası bağımlılıklar belirtildiği için bir modül yüklenirken onun ihtiyaç duyduğu başka modüller varsa onlar da otomatik olarak yüklenir ya da kaldırılır. Bu anlamda katmanlı yapıya göre çok daha modüler ve etkilidir.

> **Ek bilgi (derste anlatılmadı):** Bağımlılıkları otomatik çözen araç `modprobe`'dur; `insmod` tek bir modül dosyasını bağımlılıklarına bakmadan yükler. Modül bağımlılıkları `depmod` ile üretilen `modules.dep` dosyasında tutulur.

### 4.7 Hibrit sistemler

Hoca şimdiye kadar konuşulan mikroçekirdek, katmanlı yaklaşım ve modüller gibi yapıların hep saf yaklaşımlar gibi anlatıldığını, ama gerçek hayattaki gerçeklemelerin tek bir yaklaşımın doğrudan uygulaması olmadığını tekrarladı. Bazı sistemler "yüklenebilir çekirdek modülü desteği var, modüler bir yapı" diye anons edilir; ama bakıldığında bu, koskoca şeklin kenarındaki küçük bir kısımdır ve geri kalanı olduğu gibi monolitiktir. macOS'ta hem katmanlı yaklaşım hem modüler taraf vardır: Mach'ın bulunduğu çekirdek ortamında hem monolitik hem katmanlı bir yapı, BSD'nin bulunduğu tarafta yüklenebilir modül yapısı. Bu hibrit yapılarda bütün yaklaşımlar bir arada kullanılır.

Hoca bölümün kalan slaytlarını (yaklaşık 46-50 arası) öğrencilere bıraktı ve bir sonraki bölüme geçti.

## 5. Süreç Kavramı

### 5.1 Bölümün planı ve terimler

Yeni bölümde (Bölüm 3) şu konular konuşulacaktı: süreç nedir, süreç zamanlama için altyapıda neye ihtiyaç vardır (zamanlama algoritmaları sonraki bir bölümde), süreçler üzerindeki işlemler (yaratma, içeriğini değiştirme, sonlandırma, abort etme) ve süreçler arası iletişim (interprocess communication).

Slayttaki maddeler şunlardır (ekrandan, 00:50:00):

- Bir işletim sistemi çeşitli programlar çalıştırır:
  - Toplu (batch) sistem: işler (jobs)
  - Zaman paylaşımlı sistemler: kullanıcı programları ya da görevler (tasks)
- Kitap *job* ve *process* terimlerini neredeyse birbirinin yerine kullanır.
- Süreç: çalışmakta olan program; süreç yürütmesi sıralı (sequential) ilerlemelidir.
- Birden fazla parçası vardır:
  - Program kodu, diğer adıyla metin bölümü (text section)
  - Program sayacı (program counter) ve işlemci yazmaçlarını içeren o anki etkinlik
  - Geçici verileri içeren yığın (stack): fonksiyon parametreleri, dönüş adresleri, yerel değişkenler
  - Global değişkenleri içeren veri bölümü (data section)
  - Çalışma sırasında dinamik ayrılan belleği içeren öbek (heap)

Hoca hem kitapta hem kendi anlatımında job, task ve process terimlerinin birbirine karıştığını, bunun geçmişten bugüne yapılan adlandırmalardan kaynaklandığını, hepsinin aynı anlama geldiğini söyledi.

### 5.2 Program ve süreç

Süreç, yaşayan canlı bir program gibi düşünülebilir. Programlar ikincil bellekte (secondary storage) arka arkaya dizilmiş komutlardan oluşan bir kod bloğu olarak durur. Çalışması için belleğe alınması ve işlemci tarafından işlenmeye başlanması gerekir. Bir program belleğe alınıp CPU ile çalıştırılmaya başladığı andan itibaren sürece dönüşür. Hoca bunu nesne yönelimli programlamadaki sınıf ile nesne ilişkisine benzetti.

Sürecin parçaları şunlardır:

- **Metin bölümü (text section):** Sürecin yaratılma nedeni bir programın çalıştırılması olduğuna göre çalıştırılacak kod parçasına ihtiyaç vardır.
- **Program sayacı (program counter):** Programın neresinde olunduğunu gösteren işaret.
- **Yığın (stack):** Program çalışırken fonksiyon çağıracak, parametre aktaracak, sistem çağrısı yapacak; yani geçici değerler ve değişkenler oluşturacak. Bunlar yığında tutulur.
- **Veri bölümü (data section):** Program çalışmaya başladığında içinde zaten bulunan global değişkenlerin alanı.
- **Öbek (heap):** Programın çalışma sırasında dinamik olarak ihtiyaç duyduğu belleğin ayrıldığı alan.

### 5.3 Süreç bellekte

Hoca, kullandığı slaytların bu kez 9. baskıdan geldiğini, normalde bu bölümü 8. baskının slaytlarıyla anlattığını belirtti. Slayttaki şekil şöyledir (ekrandan, 00:55:00):

```text
max  +-----------+
     |   stack   |
     |     |     |
     |     v     |
     |           |
     |     ^     |
     |     |     |
     |   heap    |
     |   data    |
     |   text    |
0    +-----------+
```

Süreç böyle bir adres uzayına sahiptir: 0'dan max'a kadar alanın tamamının kendisine ayrıldığını düşünür. Hoca bunu "adama kendi dünyasını yaratıyoruz; bu dünyada tek sen varsın, alem buysa kral sensin diyoruz" diye anlattı.

Parçalar yerleştirilirken dikkat edilecek noktalar şunlardır. Data ve text alanları sabit yapılardır. Data, program yazılırken oluşturulmuş global değişkenleri içerir; bu yüzden belli açılardan statiktir. Hoca burada statik olanın alanın kendisi olduğunu, değişkenin değeri olmadığını vurguladı. Text için de benzer durum geçerlidir: programın çalışırken kendi kodunu değiştirmesi beklenmez ve normal bir davranış sayılmaz. (Hoca, güvenlik dersinde bunun tersinin konuşulduğunu da ekledi.)

Stack ve heap ise dinamiktir. Fonksiyon çağrıldıkça yığın genişler, dinamik bellek ayrıldıkça öbek değişir. İkisi de sürekli (contiguous) bellekte tutulacağı için aralarında bir boşluk olmalı ve ikisinin de ilerleyebileceği alan bulunmalıdır. Şekildeki yapı bu yüzden oluşturulmuştur.

### 5.4 Pasif program, aktif süreç

Program pasif bir varlıktır; herhangi bir etkinliği yoktur. CPU'ya alınıp çalıştırıldığında aktif hâle gelir ve artık ona süreç denir. Programı sürece çevirmek için bir şekilde başlatmak gerekir: komut satırından, grafik arayüzde fareyle, mobil sistemlerde parmak ucuyla ya da hareketlerle (gesture).

> **Hocanın vurgusu:** Program ile süreç arasındaki ilişki bire çoktur. Bir programın birden fazla süreci olabilir, ama bir süreç birden fazla programa ait olamaz.

## 6. Süreç Durumları

Bir süreç herhangi bir anda temelde beş durumdan birindedir. Hoca "temelde" dedi, çünkü durumların adı ve sayısı işletim sisteminden işletim sistemine değişebilir.

- **New:** İlk oluşturulduğu an; birinin çift tıkladığı ya da komut satırından komutu yazıp çalıştırmaya başladığı an.
- **Running:** CPU'da çalıştığı durum.
- **Waiting:** Bir olayın olmasını bekliyor. Örneğin G/Ç başlattığınızda G/Ç denetleyicisine (I/O controller) "git şuraya şunu yaz" ya da "git buradan bunu getir" dersiniz. O andan sonra yapacak bir şeyiniz yoktur; denetleyicinin "bu iş bitti" demesini beklersiniz.
- **Ready:** G/Ç denetleyicisi işini bitirdi; elinizde veri var ya da yazmanız gereken veriyi yazdınız. Artık çalıştırılmaya hazırsınız.
- **Terminated:** Program çalışıp bittikten ya da kendi kendine sonlandıktan sonraki durum.

Hoca terminated durumunun başta anlamsız gelebileceğini, ama aslında önemli olduğunu açıkladı. Çalıştırılan her süreç başka bir süreç tarafından çalıştırılır ve yeni sürecin nasıl sonlandığı, ne yaptığı ya da yapamadığı çoğu zaman önemlidir. Öğrencilerin programlama derslerinde yazdığı programlar çoğu zaman çalışıp biter, o kadar. Ama kabuk örneğinde kabuk kendinden bir süreç yaratır, üzerine `exec` ile ilgili programı yükler ve o süreç bittiğinde durumunun ne olduğunu, başarılı mı başarısız mı olduğunu kontrol etmesi gerekir. Terminated durumu bu yüzden vardır. Bu durumda çoğu zaman sürecin kendisi bellekte değildir; yalnız elde ettiği sonuç ve işletim sisteminin onunla ilgili tuttuğu yapılar durmaya devam eder.

Slayttaki durum diyagramı şöyledir (ekrandan, 01:00:00):

| Geçiş | Etiket |
|---|---|
| new → ready | admitted |
| ready → running | scheduler dispatch |
| running → ready | interrupt |
| running → waiting | I/O or event wait |
| waiting → ready | I/O or event completion |
| running → terminated | exit |

Süreç başlatılınca new durumundadır ve doğrudan hazır kuyruğuna (ready queue) gelir. Ready'den running'e zamanlayıcının kararıyla geçer: zamanlayıcı hazır kuyruğundaki süreçlerden hangisini seçerse o çalışır.

Bir sürecin çalışma yapısına bakıldığında çoğu zaman CPU patlamaları (CPU burst) ve G/Ç patlamalarından (I/O burst) oluşan bir döngü görülür: bir süre CPU'da çalışır, sonra bir girdi ya da çıktı işlemi yapar, sonra yine CPU'da çalışır. Sürecin geneline bakıldığında G/Ç miktarı ve süresi çok yüksekse süreç G/Ç ağırlıklıdır (I/O bound); CPU döngülerini çok kullanıyorsa CPU ağırlıklıdır (CPU bound). Hoca bunun zamanlama konusunda ayrıca konuşulacağını söyledi.

## 7. Süreç Kontrol Bloğu ve Bağlam Değişimi

### 7.1 Neden kayıt tutulur?

İşletim sistemi, yarattığı süreçlerin bilgilerini kayıt altında tutabilmelidir. En basit nedeni CPU kullanımını (CPU utilization) yüksek tutmaktır. Bir süreç G/Ç başlattıysa onu kenara alır, yerine başka bir süreç çalıştırırız; G/Ç bitince onu geri koyarız. Bir süreci kenara alıp sonra geri koyabilmek için o sürecin neredeyse bir anlık görüntüsünü (snapshot), bir fotoğrafını çekip saklayabilmemiz gerekir.

Bu fotoğrafta şunlar bulunmalıdır:

- **Program sayacı:** Sürecin nerede olduğunu, bir sonra çalıştırılacak komutu gösterir. En son nerede kaldığımızı bilmemiz gerekir.
- **Yazmaçlar:** İşlemcideki yazmaç setinin tamamı o an çalışan sürecin ürettiği değerlerle doludur. Süreç kenara konurken bunlar da onunla birlikte saklanmalıdır.
- **Kaynak bilgileri:** Sürecin sistem genelinde sahip olduğu bütün kaynaklar; örneğin açık dosyaların listesi, hangi bellek alanını nasıl kullandığı.
- **Zamanlama bilgileri:** CPU zamanlaması çeşitli ölçütlerle yapılır; bu ölçütlerle ilgili bilgiler, örneğin daha önce ne kadar CPU döngüsü kullandığı.
- **Süreç kimliği (PID):** Her sürecin, onu takip edebilmek için tekil bir tanımlayıcısı (unique identifier) olmalıdır.
- **Ebeveyn süreç kimliği (parent PID):** `init` süreci başlar, yeni süreçler yaratır, onlara yeni programlar yüklenir. Her süreci yaratan başka bir süreç vardır; bu yüzden herkesin bir ebeveyn süreç kimliği vardır.
- **Süreç durumu:** Sürecin o an bulunduğu durum.

Bu ve benzeri bilgileri içeren yapıya süreç kontrol bloğu (PCB, process control block) denir. Sistemden sisteme farklı adlarla görülebilir. Örneğin Linux'ta bu yapı süreç yerine "task" adıyla `struct task` olarak geçer; bazı sistemlerde görev kontrol bloğu (task control block) diye adlandırılır.

Linux'ta PCB bir C yapısıdır (`task_struct`). Hoca bu yapının çift yönlü bağlı liste (double linked list) ile tutulduğunu, hem önceki hem sonraki düğüme bağlantısı olduğunu söyledi. Böylece liste üzerinde hızlı ilerlenebilir, her seferinde başa sarmak gerekmez; bedeli biraz daha fazla alan kullanılmasıdır.

### 7.2 Bir süreçten diğerine geçiş

Slayttaki şekil iki süreçli bir sistem için durumu gösterir (ekrandan, 01:05:00):

```text
process P0                operating system               process P1
executing
   |  -- interrupt or system call -->
   |                     save state into PCB0
 idle                         ...
   |                     reload state from PCB1   -->   executing
   |                                                       |
   |                <-- interrupt or system call --        |
   |                     save state into PCB1             idle
   |                          ...
executing  <--           reload state from PCB0
```

P0 solda çalışırken bir kesme oluşur ya da bir sistem çağrısı yapılır. Sistem çağrısını P0 yapmış olabilir ya da dış veya iç bir kesme oluşmuş olabilir. Bu durumda çekirdeğin devreye girmesi gerekir. P0'ın o anki durumu, yalnız durumun adı değil, yazmaçları, program sayacı ve her şeyi PCB0'a yazılır ve süreç kenara konur. Sistem çağrısının gerektirdiği işler yapıldıktan sonra, örneğin zamanlayıcı hazır kuyruğundaki P1'in çalıştırılmasına karar verirse, P1'in PCB'sindeki yazmaç değerleri ve program sayacı geri kopyalanır ve P1 çalışmaya başlar. P1 çalışırken yine bir sistem çağrısı ya da kesme olursa bu kez onun son hâli PCB1'e kaydedilir ve bir sonraki sürece geçilir.

Slaytın başlığı "CPU Switch From Process to Process"tir. Yapılan iş bir bağlam değişimidir (context switch): bir süreçten diğerine, bir bağlamdan diğerine geçmek.

## 8. İş Parçacıklarına Kısa Bir Bakış

Hoca, bugün bir şey konuşurken yalnız süreçler üzerinden konuşmanın yetmediğini, aslında iş parçacıkları (thread) üzerinden konuşmak gerektiğini söyledi. Ama önce süreçler bitirilecek, iş parçacıkları bir sonraki bölümde işlenecekti. Yine de iş parçacığının getirdiği avantajı ve karmaşıklığı kısaca anlattı.

Süreçte tek bir yürütme akışı vardır: baştan başlanır, komut komut ilerlenir; varsa atlama (jump) yapılır ama normal şartlarda sıralı çalışılır. Birden fazla iş yapmak ya da bir işi parçalara bölmek gerekiyorsa, yalnız süreçlerle birkaç süreç yaratmak gerekir. Ama her süreç yaratmak kod (text), veri, öbek ve yığın alanına mal olur.

İş parçacığı fikri bunun yerine ortaya atılmıştır. Bu alanları tekrar tekrar oluşturmak yerine ortak kullanılır. Her iş parçacığının akışını bağımsız sürdürebilmesi için yalnız kendi yığın alanına ihtiyacı vardır. Böylece maliyet düşük tutularak tek bir süreç içinde birden fazla akış desteklenir. İş parçacığı destekleyen bir yapıda PCB'de program sayacı tek bir alan olmaz; kaç iş parçacığı varsa o kadar program sayacının saklanabilmesi gerekir.

## 9. Süreç Zamanlama ve Kuyruklar

### 9.1 Amaç

Slayttaki maddeler şunlardır (ekrandan, 01:10:00):

- CPU kullanımını en üst düzeye çıkarmak, zaman paylaşımı için süreçleri CPU'ya hızla geçirmek.
- Süreç zamanlayıcısı (process scheduler), CPU'da bir sonraki çalıştırma için uygun süreçler arasından seçim yapar.
- Süreçlerin zamanlama kuyruklarını (scheduling queues) tutar:
  - İş kuyruğu (job queue): sistemdeki bütün süreçlerin kümesi.
  - Hazır kuyruğu (ready queue): ana bellekte duran, hazır ve çalışmayı bekleyen süreçlerin kümesi.
  - Aygıt kuyrukları (device queues): bir G/Ç aygıtını bekleyen süreçlerin kümesi.
  - Süreçler çeşitli kuyruklar arasında gezer.

Zamanlamanın amacı çoklu programlama derecesini (degree of multiprogramming) artırmaktır: sistemde CPU zamanını en iyi şekilde değerlendirmek, sistem açık olduğu sürece mutlaka çalışan bir süreç bulunmasını sağlamak. Hoca bunu açık bir musluğa benzetti: "boşa su akmasın" mantığıyla CPU sürekli beslenmeye çalışılır. Zaman paylaşımının (time sharing, multitasking) amacı ise CPU kullanımını süreçler arasında hızlı hızlı değiştirmek, böylece her sürecin bir şekilde ilerlemesini, takılı kalmamasını ve özellikle etkileşimli bir sistemde kullanıcı etkileşiminde sorun olmamasını sağlamaktır.

Bunu yapabilmek için süreçler arasında geçiş yapan bir mekanizmaya ihtiyaç vardır: süreç zamanlayıcısı. Zamanlayıcı belirlenen ölçüte göre CPU'da bir sonraki adımda çalışacak süreci seçer. Nasıl seçeceği tamamen sistemin tasarımına bağlıdır. Örneğin round robin gibi bir yaklaşımla herkese eşit süre verip kuyrukta bir sonrakine geçebilir. İşlerin boyutuna ya da yapısına göre karar verebilir: uzun süre CPU'da çalışacağını düşündüğü işe ya da çok hızlı biteceğini düşündüğü işe öncelik verebilir.

### 9.2 Kuyruklar

Zamanlayıcının çalışırken sistemdeki tüm işlerin listesini tutması gerekir. Bir sonraki adımda çalışacak süreç hazır durumdakiler arasından seçileceği için hazır olanların ayrı bir alt küme olarak bilinmesi gerekir. Bir süreç G/Ç isteğinde bulunduğunda istek G/Ç denetleyicisine gönderilir; ama denetleyici o sırada başka bir isteği yerine getirmekle meşgul olabilir. Bu yüzden her G/Ç aygıtı için de bekleyenler listesi olmalıdır ki biri bitince diğer istek yerine getirilebilsin.

Hoca kitaptaki kuyruk şeklini anlattı: örneğin disk birimi 0'da bekleyen 3, 14 ve 6 numaralı süreçler, hazır kuyruğunda 7 ve 2 numaralı süreçler vardır; teyp birimlerinde bekleyen yoktur; terminal biriminde bir süreç bekler. Bunlar farklı yerlerdeki farklı kuyruklardır ve zamanlayıcının bunlar arasında geçiş yapabilmesi gerekir. <!-- BELİRSİZ: Bu şeklin karesi yok; süreç numaraları altyazıdan alındı. -->

### 9.3 Kuyruk diyagramı

Süreç zamanlaması bir kuyruk diyagramıyla (queueing diagram) gösterilebilir; diyagram kuyrukları, kaynakları ve akışları gösterir (ekrandan, 01:15:00):

```text
--> [ready queue] --------------------------------> (CPU) --> çıkış
         ^                                            |
         |<-- (I/O) <-- [I/O queue] <-- [I/O request] <--|
         |<-------------------- [time slice expired] <--|
         |<-- (child executes) <-- [fork a child] <-----|
         |<-- (interrupt occurs) <-- [wait for an interrupt] <--|
```

Hazır kuyruğundaki süreçlerden biri alınıp CPU'da çalıştırılır. CPU'dan çıkış şu yollarla olabilir: bir G/Ç isteği başlatabilir; zamanlayıcının ona ayırdığı sabit süre bitmiş olabilir (time slice expired); yeni bir çocuk süreç yaratabilir (fork a child); bir kesmeyi bekliyor olabilir. Bunların her biri farklı bir kuyruğa (G/Ç kuyruğu ya da hazır kuyruğu) geçiş demektir.

Hoca bu diyagramın çok genel bir çizim olduğunu ve bugünkü sistemler için yüzde yüz geçerli olmadığını vurguladı. `fork` bir sistem çağrısıdır; çağrıldığında otomatik olarak bir kesme oluşur ve çekirdek moduna geçilir. Bundan sonra teknik olarak hem ebeveyn hem yeni çocuk süreç doğrudan hazır kuyruğuna geçer. Yani her zaman çocuğun çalışıp bitmesi beklenip ondan sonra hazır kuyruğuna geçilmez. Bu böyle de kurgulanabilir, ama her zaman geçerli değildir.

## 10. Zamanlayıcı Türleri

### 10.1 Kısa vadeli zamanlayıcı

Kısa vadeli zamanlayıcıda (short-term scheduler) bellekte bulunan süreçler arasından bir sonraki adımda çalışacak olan seçilir. (Hoca önce "çalışmakta olan süreçler" deyip "bellekte olan süreçler" diye düzeltti.) Bu zamanlayıcı çok sık çalışır. Bu yüzden çok hızlı karar vermelidir ki sistemde ek yük yaratmasın, sistemi aşırı yüklemesin.

### 10.2 Uzun vadeli zamanlayıcı

Uzun vadeli zamanlayıcı (long-term scheduler) etkileşimli bir sistemde doğrudan bulunmaz. Daha çok toplu (batch) bir yapıda, işlerin ikincil bellekte hazır beklediği ve bunlardan hangilerinin belleğe aktarılacağına karar verilen yapıdır.

Sistemi etkili kılmak için uzun vadeli zamanlayıcı belleğe getireceği süreçleri dengeli seçmelidir. Çoklu programlama derecesini artırmak için seçilen süreçlerin bir kısmı G/Ç ağırlıklı, bir kısmı CPU ağırlıklı olmalıdır. Aksi hâlde konvoy etkisi (convoy effect) oluşur:

- Hepsi CPU ağırlıklı seçilirse her biri sırayla CPU'da çalışır, sonra yine hazır kuyruğuna geçer; hazır kuyruğunda arka arkaya bir konvoy oluşur.
- Hepsi G/Ç ağırlıklı seçilirse her biri CPU'da azıcık çalışıp G/Ç denetleyicisine gider; kuyruk G/Ç tarafında oluşur ve CPU boş kalır.

Bunun yerine süreçlerin bir kısmı G/Ç, bir kısmı CPU ağırlıklı olursa biri G/Ç beklerken diğeri CPU'yu kullanabilir.

### 10.3 Orta vadeli zamanlayıcı

Slayttaki maddeler şunlardır (ekrandan, 01:20:00): çoklu programlama derecesinin düşürülmesi gerekiyorsa orta vadeli zamanlayıcı (medium-term scheduler) eklenebilir. Süreç bellekten çıkarılır, diskte saklanır, çalışmaya devam etmek için diskten geri getirilir: buna takas (swapping) denir.

```text
        swap in   [partially executed swapped-out processes]   swap out
   +-------------------------------------------------------------------+
   v                                                                   |
--> [ready queue] --> (CPU) --> end
       ^                 |
       +-- (I/O) <-- [I/O waiting queues] <--+
```

Sistemin çalışmasını dengelemek ve performansı düzenlemek için orta vadeli zamanlayıcı sisteme eklenebilir. Bu zamanlayıcı bellekte duran bir süreci bellekten çıkarabilir (swap out) ya da diskte bulunan, çalıştırılmaya hazır bir süreci belleğe alabilir (swap in). Sürecin bellekten diske ya da diskten belleğe alınmasına takas denir. Orta vadeli zamanlayıcıdaki amaç şudur: seçilen süreçlerin davranışında istenmeyen bir değişiklik varsa bunu düzeltebilmek; bellekte duran ama çalıştırılamayan bir süreci dışarı alıp yerine başka bir süreci sisteme eklemek ve böylece etkinliği artırmak.

> **Ders sonrası not:** Hoca bir yerde diskten belleğe doğru takası da "swapping" diye söyledi; slayttaki doğru terim bu yön için "swap in", bellekten diske doğru yön için "swap out"tur.

## 11. Mobil Sistemlerde Çok Görevlilik

Mobil sistemler çoğunlukla batarya sınırıyla çalışır. Bu yüzden ne kadar enerji tüketildiği önemlidir. Kimse akşam şarj ettiği telefonun ertesi akşam bitmesini istemez; en az birkaç gün, mümkünse haftalarca gitmesini ister. Dolayısıyla burada zamanlama farklı bir boyut alır ve farklı ölçütler kullanılır. Örneğin kullanılmayan ya da bir şey üretmeyecek uygulamanın bekletilmesi ya da durdurulması yapısı ortaya çıkar.

Bu durumda ön plan ve arka plan süreç kavramları karşımıza çıkar:

- **Ön plan (foreground) süreci:** O sırada ekran aracılığıyla kullanıcıyla etkileşim hâlinde olan süreç.
- **Arka plan (background) süreci:** Arka plana atılmış, kullanıcıyla etkileşimde bulunmayan ama sınırlı da olsa çalışan süreç.

Sınırın ne kadar olduğu mobil sisteme ve sürümüne göre değişir. iOS'ta oldukça sınırlıdır. Hoca, iOS 4 öncesinde arka plan süreci olarak çalışmak için ya kesintisiz çalışan bir iş olmak (örneğin arka planda müzik çalmayı sağlayan süreç) ya da periyodik küçük işleri halletmek (örneğin e-postaların kontrolü) gerektiğini söyledi. Bunların kullanıcı uygulaması olarak gerçeklenmesine imkân yoktu; tamamen sistem servisi olarak gerçekleniyordu ve uygulamalar oradan hizmet alıyordu. Android'de bu yapı çok daha az sınırlıdır. Arka planda çalışmasını istediğiniz bir uygulama varsa onun yerine, ona vekâleten çalışacak bir servis (service) gerçeklemeniz gerekir. Servislerin çalışmasıyla ilgili de çok sınırlayıcı bir yapı yoktur.

## 12. Bağlam Değişiminin Maliyeti

Slayttaki maddeler şunlardır (ekrandan, 01:25:00):

- CPU başka bir sürece geçerken sistem eski sürecin durumunu kaydetmeli ve yeni süreç için kaydedilmiş durumu bir bağlam değişimiyle yüklemelidir.
- Bir sürecin bağlamı PCB'de temsil edilir.
- Bağlam değişimi süresi ek yüktür; sistem geçiş sırasında yararlı bir iş yapmaz.
  - İşletim sistemi ve PCB ne kadar karmaşıksa bağlam değişimi o kadar uzun sürer.
- Süre donanım desteğine bağlıdır.
  - Bazı donanımlar CPU başına birden fazla yazmaç seti sunar; birden fazla bağlam aynı anda yüklü tutulur.

Bağlam değişiminde o an çalışan sürecin durumu PCB'ye kaydedilip kenara alınır. Bağlam değişimi ne kadar hızlı yapılırsa o kadar iyidir, çünkü burada yapılan iş bir ek yüktür. Hoca bunu şöyle düzeltip açıkladı: işletim sisteminin varlık amacı kullanıcı uygulamalarını mümkün olduğunca etkili çalıştırmaktır. Bağlam değişimi sırasında ise kullanıcı uygulaması çalışmaz; işletim sistemi çalışır ve değişimi yapar. Bu yüzden değişim olabildiğince hızlı olmalıdır ki kullanıcı uygulamalarına daha çok CPU zamanı kalsın. Bu nedenle PCB'lerin mümkün olduğunca küçük olması istenir.

Bazen bunun için donanım desteği de vardır. Hoca, SPARC işlemcilerin bir sürümünde işlemci üzerindeki yazmaç setinin birkaç kopyası bulunduğunu söyledi; tam numarayı hatırlayamadığını, kopya sayısının 32 olması gerektiğini belirtti. Bir süreç bağlam değişimi yapacağı zaman yazmaç seti tek bir komutla değiştiriliyordu. Buradaki sıkıntı şudur: sistemde yalnız 32 süreç dönmez; 33. süreç geldiğinde bağlam değişimi bu donanım desteğiyle yapılamaz, farklı bir mekanizma gerekir ve süre yine uzar. <!-- BELİRSİZ: Hocanın andığı işlemci sürümü ve yazmaç seti sayısı kesin değil; hoca da emin olmadığını söyledi. Altyazıda bağlam değişimi süresinin "oldukça yüksek" olduğu geçiyor; bağlamdan büyük olasılıkla "oldukça kısa" kastedildi. -->

> **Ek bilgi (derste anlatılmadı):** SPARC mimarisindeki çoklu yazmaç seti yapısı "yazmaç pencereleri" (register windows) olarak bilinir ve asıl amacı fonksiyon çağrılarını hızlandırmaktır. Kitapta da bu örnek "Sun UltraSPARC" adıyla, birden fazla yazmaç seti sunan donanım olarak geçer.

## 13. Süreç Yaratma: fork, exec ve wait

### 13.1 fork ile kopya

Süreçler üzerindeki en temel işlemler yaratma ve sonlandırmadır. Yaratma çoğu zaman `fork` gibi bir sistem çağrısıyla bir sürecin kendisinin bir kopyasını oluşturmasıdır.

Her sürecin bir PID'si vardır; oluşan sürecin de ayrı bir PID'si olur. Bunun dışında farklı olan bir şey daha vardır: her süreci yaratan başka bir süreç olduğu için ebeveyn süreç kimlikleri (parent PID) de farklıdır. Bunların dışındaki her şey, özellikle farklılaştırılmadıkça aynıdır: aynı kod bölümü, aynı veri bölümü, aynı içerik. Bu hâliyle iki birebir aynı süreç pek işe yaramaz; yapacakları işleri bir şekilde farklılaştırmak gerekir. Bunun iki yolu vardır:

1. Kaynak kod üzerinden farklılaştırmak (`fork`'un dönüş değerine göre dallanmak).
2. `exec` ve benzeri bir sistem çağrısı kullanarak yeni bir program yüklemek.

### 13.2 Ebeveyn ve çocuğun çalışma biçimi

Ebeveyn ile çocuk süreç arasında tanımlanması gereken bir ilişki de çalışma biçimleridir:

- **Ebeveyn bekler:** Kabuk gibi bir yapıda girilen bir komuta karşılık bir program çalıştırılacaktır. Kabuk kendinden bir kopya oluşturur, ilgili programı bu sürece yükler, program çalışıp biter, kabuk durumuna bakar ve çalışmaya devam eder. Yani çocuk çalışıp biter, sonra ebeveyn devam eder.
- **İkisi eş zamanlı çalışır:** Bir web sunucusu düşünün. Bir istek geldi; isteğin içeriğine karşılık cevabı üretsin diye bir süreç yarattınız. O sürecin cevabı üretip bitmesini beklemezsiniz; kendi kendine çalışıp bitmek onun sorumluluğundadır. Siz istekleri karşılamaya ve gelen istekler için yeni süreçler oluşturmaya dönersiniz. Yani ebeveyn ve çocuk bir arada eş zamanlı yürür.

Linux'ta `init` süreci başladıktan sonra farklı servisleri ve yapıları başlatır. Bu başlatma, `fork` ile bir kopya oluşturup `exec` ile içine istenen programın kodunu yüklemektir. Sonuçta ister istemez bir ağaç yapısı ortaya çıkar. Hoca kitaptaki şeklin sadeleştirilmiş bir hâl olduğunu, ilk başta üç dal görünse de gerçekte bir sürece ait çok daha fazla dalın olabildiğini ve bunun yalnız Linux'a özgü olmadığını söyledi.

### 13.3 Adres alanı

Slayttaki maddeler şunlardır (ekrandan, 01:30:00):

- Adres alanı:
  - Çocuk ebeveynin kopyasıdır.
  - Çocuğa bir program yüklenir.
- Unix örnekleri:
  - `fork()` sistem çağrısı yeni bir süreç yaratır.
  - `exec()` sistem çağrısı bir `fork()`'tan sonra sürecin bellek alanını yeni bir programla değiştirmek için kullanılır.

Şekildeki akış şöyledir: `fork()` sonrası ebeveyn (parent) `wait` durumuna gider; çocuk (child) `exec()` ile yeni programı çalıştırır, sonra `exit()` ile biter; çocuğun çıkışıyla ebeveynin beklemesi sona erer ve ebeveyn devam eder (resumes).

Çocuk ile ebeveyn aynı adres alanının birer kopyasına sahiptir. Bunu değiştirmek için yapılabilecek şeylerden biri `exec` çağırmaktır. `fork`'tan sonra ebeveyn hayatına devam eder; çocuk `exec` ile kendini başkalaştırabilir, adres alanını tamamen farklı bir hâle getirip oraya başka bir program yükleyebilir. Bitince, ebeveyn `wait` ile bekliyorsa çıkış değerini ebeveyne iletir. Ebeveyn duruma göre ne yapacağına karar verir. Programın başarılı mı başarısız mı olduğu, Linux için baştan konuşulan dönüş değerlerinden anlaşılır: 0 başarıyı, 0'dan farklı değer hatayı belirtir.

### 13.4 fork ve exec içeren C programı

Hoca kitaptaki `fork` örneğini kısaca anlattı. `main` fonksiyonunda süreç kimliğini tutmak için tanımlanmış bir veri tipinde bir PID değişkeni vardır ve `fork`'un sonucu buna atanır. `fork` sistem çağrısından döndükten sonra iki süreç vardır; ikisi de birbirinin kopyası olan adres alanına sahiptir ve aynı kodu çalıştırır. Ama `fork`'un dönüş değeri farklıdır:

- Ebeveyn için, `fork` başarıyla tamamlandıysa yeni oluşan sürecin PID'si.
- Yeni oluşan süreç için 0, çünkü `fork`'u kendisi çağırmamıştır.

Programın mantığı şöyledir:

- PID 0'dan küçükse `fork` başarıyla bitmemiştir: hata mesajı verilir ("fork failed").
- PID 0'a eşitse şu an çalışan çocuk süreçtir: çocuk içine `ls` programını yükler.
- Aksi hâlde ebeveyndir: `wait` ile çocuğun tamamlanmasını bekler.

Bu yüzden önce `ls`'in çıktısı ekrana yazılır, sonra ebeveynin "Child Complete" mesajı görülür. <!-- BELİRSİZ: Bu kodun karesi yok; yapı altyazıdan aktarıldı, kodun tam metni nota konmadı. -->

Hoca aynı işin Windows'ta `fork` yerine `CreateProcess` adlı bir çağrıyla yapıldığını, parametrelerinin farklı olduğunu, ama sistem çağrılarının adının değişmesinin yapının değiştiği anlamına gelmediğini söyledi.

### 13.5 Basit fork örnekleri

Hoca daha basit ve canlı örneklere geçti.

**Örnek 1: fork öncesi ve sonrası mesaj.** Programda önce "message before fork" yazdıran bir satır, sonra `fork` çağrısı, sonra "message after fork" yazdıran bir satır vardır. `fork` olmasaydı ekranda iki mesaj görülürdü. `fork` aynı adres alanına sahip ikinci bir süreç oluşturduğu için önce "message before fork" bir kez yazılır; `fork`'tan sonra iki süreç olduğu için "message after fork" iki kez yazılır. Bu hâliyle programın bir faydası yoktur; iki süreci farklılaştırmak gerekir. <!-- BELİRSİZ: Bu örneğin karesi yok; mesaj metinleri altyazıdan alındı. -->

**Örnek 2: Kendini tanıma (fork2.c).** Bu örnek sürecin kimliğinin nasıl alındığını ve kimin kim olduğunun nasıl takip edildiğini gösterir. `getpid()` sürecin kendi PID'sini döndüren fonksiyondur. Slayttaki kod şöyledir (ekrandan, 01:35:00):

```c
#include <stdio.h>
#include <unistd.h>

int main ( void )  {

        int forkResult;

        printf("process id : %i\n",getpid());
        forkResult = fork();
        printf("process id : %i - result : %d\n",
               getpid(), forkResult);

        return 0;
}
```

Slayttaki ekran çıktısı:

```text
$ ./Fork2
process id : 2682
process id : 2682 - result : 2683
$ process id : 2683 - result : 0
```

Slayttaki açıklama: ebeveyn süreç için `fork` çocuğun PID'sini, çocuk süreç için 0 döndürür.

Çıktının okunuşu şöyledir:

1. İlk satır `fork`'tan önce yazılır: ebeveynin PID'si 2682'dir.
2. `fork`'tan sonra iki süreç vardır ve ikinci `printf` iki kez çalışır.
3. Ebeveyn: PID 2682, `fork` sonucu 2683 (yeni çocuğun PID'si).
4. Çocuk: PID 2683, `fork` sonucu 0.

Hoca bunun, daha önce söylediği şeyin "hayal olmadığını" gösterdiğini söyledi.

Bu kod tam bir program olduğu için ajan tarafından `gcc -Wall` ile derlenip çalıştırıldı; uyarı vermedi ve aynı yapıda çıktı üretti (PID değerleri farklı).

> **Ek bilgi (derste anlatılmadı):** Bu program çıktısı bir dosyaya ya da boruya (pipe) yönlendirilerek çalıştırılırsa ilk satır iki kez görülebilir. Çünkü `stdout` terminale bağlı değilken satır satır değil blok blok tamponlanır; `fork` anında tamponda bekleyen ilk satır çocuğa da kopyalanır ve iki süreç de bitişte tamponu boşaltır. Ajanın denemesinde çıktı boruya yönlendirildiğinde bu durum gerçekten oluştu. Bunu önlemek için `fork`'tan önce `fflush(stdout)` çağrılabilir.

**Örnek 3: Dönüş değeriyle farklılaştırma.** Bir sonraki adımda ilk C örneğindeki şey yapılır: `fork`'un sonucu 0'dan farklıysa (pozitifse) ebeveyn bir şey yapar, 0'sa çocuk bir şey yapar. `if (fork())` gibi bir yapıyla bile `printf`'ler yerine farklı işler koyarak iki sürecin farklı şeyler yapması sağlanabilir. Bu, kaynak kod üzerinden farklılaştırmadır.

**Örnek 4: exec ile farklılaştırma.** Ebeveyn farklı bir iş yaparken çocuk `exec` ile `ls` komutunu çalıştırır. `ls`'e `-trl` seçeneği ve listelenecek klasör olarak `/etc/apache2/conf.d` verilmiştir. Ekran çıktısında önce "Parent does stuff and then calls fork" mesajı, sonra ebeveynin "completely different" bir iş yaptığını söyleyen mesajı görülür; ebeveyn `exit` ile çıkar. Ardından çocuk çalışır ("Child runs an executable") ve `exec`'i çalıştırır. <!-- BELİRSİZ: Bu örneğin karesi yok; komut ve mesajlar altyazıdan kuruldu ("1000ls" diye bozuk geçen kısım büyük olasılıkla "/bin/ls"). -->

Çıktıda bir hata mesajı görülür: `ls` `/etc/apache2/conf.d` klasörüne erişemediğini söyler. Hoca bunun `exec`'in çalışmadığı anlamına gelmediğine dikkat çekti. Mesaj `ls` komutunun kendisinden gelir. Klasör olmayabilir ya da erişim hakkı olmayabilir. Bu iki durumu birbirinden ayırt etmek gerekir. Örnekte `exec`'in dönüş değeri de kontrol edilmemiştir; hoca bunun büyük olasılıkla kodun slayta sığması için yapıldığını söyledi.

> **Hocanın vurgusu:** Ekranda bir hata mesajı görmeniz `exec`'in başarısız olduğu anlamına gelmez; hatanın `exec`'ten mi yoksa yüklenen programdan mı geldiğini ayırt etmelisiniz.

Ders süreç sonlandırma (process termination) konusuna gelmeden burada bitti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:33:31): Monolitik çekirdek yapısının avantajı ne olabilir?

> **Cevap (derste verildi):** Hızdır. Monolitik çekirdekte bütün işlevler tek bir blok içinde olduğu için parçalar arasında bir haberleşme mekanizmasına gerek yoktur. Bir parçayı (örneğin dosya sistemini) çekirdek dışına alıp başka bir katmanda gerçeklemek her istekte ek bir sistem çağrısı ve haberleşme yükü getirir. Dezavantajı ise büyük bir bloğun gerçeklenmesinin, hata ayıklamasının ve bakımının zor olmasıdır.

**Soru 2** (ekrandan, 00:05:00): MS-DOS slaytındaki (a) "At system startup" ve (b) "running a program" şekilleri arasındaki farklar nelerdir, neden?

> **Cevap (derste verildi):** (b)'de boş bellek daha azdır, fazladan bir süreç (process) alanı vardır ve komut yorumlayıcısı daha küçüktür. Komut yorumlayıcısının geçici (transient) kısmı program çalışırken bellekten kaldırılır, yalnız kalıcı (resident) kısım kalır. Program bitince kalıcı kısım geçici kısmı yeniden yükler.

**Soru 3** (ekrandan, 01:35:00): Slayttaki fork2.c programı çalıştırıldığında ekranda ne görülür, `fork`'un dönüş değerleri neyi gösterir?

> **Cevap (derste verildi):** Önce ebeveynin PID'si (2682) bir kez yazılır. `fork`'tan sonra iki süreç olduğu için ikinci `printf` iki kez çalışır: ebeveyn "process id : 2682 - result : 2683", çocuk "process id : 2683 - result : 0" yazar. Ebeveynde `fork` çocuğun PID'sini, çocukta 0 döndürür.

**Soru 4** (derste sözlü, 01:33:13): `printf("message before fork")`, `fork()`, `printf("message after fork")` sırasındaki bir program kaç satır çıktı üretir?

> **Cevap (derste verildi):** Üç satır: "message before fork" bir kez, "message after fork" iki kez. `fork`'tan sonra aynı adres alanına sahip iki süreç vardır ve ikisi de son `printf`'i çalıştırır.

## Dersin Toparlaması

Ders iki büyük parçadan oluştu. İlk parçada 2. bölümün sonu tamamlandı: MS-DOS'un tek görevli, süreç kavramı olmayan basit yapısı ile FreeBSD'nin çok görevli, `fork`/`exec` tabanlı yapısı karşılaştırıldı; sistem programları ve daemon'lar, gerçekleme dili seçiminde taşınabilirlik ile hız arasındaki ödünleşim anlatıldı. Ardından işletim sistemi yapıları ele alındı: delik deşik katmanlı MS-DOS, monolitik geleneksel Unix (hızlı ama yönetimi zor), katmanlı yaklaşım (katman sırasını belirleme sorunu), mikroçekirdek (modüler ama mesajlaşma yükü yüzünden yavaş, Windows NT örneği) ve bugün yaygın olan yüklenebilir çekirdek modülleri. Gerçek sistemlerin hepsinin hibrit olduğu vurgulandı.

İkinci parçada 3. bölüme, süreçlere geçildi. Sürecin çalışan program olduğu, bellekte text, data, heap ve stack alanlarından oluştuğu, beş durum arasında nasıl geçtiği, PCB'de hangi bilgilerin tutulduğu ve bağlam değişiminin nasıl yapıldığı anlatıldı. Süreç zamanlamanın amacı, kuyruklar, kısa, uzun ve orta vadeli zamanlayıcılar, konvoy etkisi ve mobil sistemlerdeki ön plan/arka plan ayrımı işlendi. Son olarak `fork`, `exec` ve `wait` ile süreç yaratma örnekler üzerinden gösterildi. Bir sonraki derste süreç sonlandırma ile devam edilecek, ardından süreçler arası iletişime geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
