# Ders 7 Genişletilmiş Notu: Thread'ler: Çoklu İş Parçacığı Modelleri, Pthreads ve Thread Kullanım Sorunları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Neden Thread? Motivasyon
- 3. Tek ve Çok Thread'li Proses
- 4. Donanımda Thread Desteği: "8 Çekirdek 16 Thread"
- 5. Thread Kullanmanın Faydaları
- 6. Thread Kodu Basitleştirir mi?
- 7. Çok Çekirdekli Programlamanın Zorlukları
- 8. Çok Thread'li Sunucu Mimarisi ve Thread Havuzu
- 9. Tek Çekirdekte ve Çok Çekirdekte Thread'ler
- 10. Kullanıcı Thread'leri ve Çekirdek Thread'leri
- 11. Çoklu İş Parçacığı Modelleri
- 12. Thread Kütüphaneleri ve Pthreads
- 13. Pthreads Toplam Örneği
- 14. Sistem Çağrıları, Thread Güvenliği ve errno
- 15. Çok Dilli Hello World Örneği
- 16. Win32 ve Java Thread'leri
- 17. Thread Kullanım Sorunları
- 18. Hafif Prosesler (LWP) ve İşletim Sistemi Örnekleri
- Örnek Sorular

## 1. Dersin Planı

Bu derste işletim sistemi kitabının (Silberschatz, Galvin, Gagne, Operating System Concepts, 8. baskı) 4. bölümü olan thread'ler (iş parçacıkları) işlendi. Bölümün içeriği slaytta şöyle sıralanıyor (ekrandan, 00:10:00): genel bakış (overview), çoklu iş parçacığı modelleri (multithreading models), thread kütüphaneleri (thread libraries), thread kullanım sorunları (threading issues), işletim sistemi örnekleri, Windows XP thread'leri ve Linux thread'leri.

Ders iki öğretim üyesi tarafından birlikte yürütüldü: biri slaytları anlattı, diğeri araya girerek ek açıklamalar yaptı ve öğrenci sorularını yanıtladı. Anlatılacak çerçeve şuydu: thread mantığı, thread modelleri, işletim sistemi tarafında thread yapısının nasıl kurulacağı, thread kullanınca ortaya çıkan durumlar (her yapıda olduğu gibi thread'de de kazandıklarımız, kaybettiklerimiz ve dikkat etmemiz gerekenler) ve son olarak farklı işletim sistemlerinden örnekler.

## 2. Neden Thread? Motivasyon

Derdimiz mümkün olduğu kadar CPU kullanımını (CPU utilization) artırmaktır. Bunun için bir sistemde birden fazla proses oluşturur, biri beklerken diğerinin çalışmasını sağlarız. Ancak bunu prosesler üzerinden yapmak oldukça emek ve kaynak ister. Thread'ler aynı işi "dar bütçeyle" yapabilmek için ortaya atılmıştır.

Thread'in tek amacı kullanım oranını artırmak değildir. Uygulamayı farklı parçalara bölüp her parçayı ayrı bir thread'e vererek uygulamanın etkileşimli (interaktif) yapısını geliştirmek de amaçlanır. Kod uygun şekilde parçalanabilirse, yani işlemin yapacağı işler birbirinden temiz noktalarda ayrılabilirse, işi basitleştirme şansı da doğar.

Süreçler arası iletişim (IPC) konuşulurken bu tür işlerin prosesler üzerinden de yapılabileceği görülmüştü. Ama yeni bir proses yaratmanın bir yükü vardır. Bunun yerine aynı proses içinde birden fazla ayrı akış oluşturmak için thread mekanizması kullanılır.

## 3. Tek ve Çok Thread'li Proses

Slayttaki şekil iki prosesi karşılaştırır (ekrandan, 00:15:00):

| Tek thread'li proses | Çok thread'li proses |
|---|---|
| code, data, files | code, data, files (bütün thread'ler için ortak) |
| bir registers, bir stack | her thread için ayrı registers ve ayrı stack |
| tek akış (thread) | üç ayrı akış (thread) |

Normal şartlarda her proseste zaten bir thread, yani bir akış vardır. Bu akışın olabilmesi için prosesin bütün bileşenlerine ihtiyaç vardır: kod, veri, register'lar, stack vb. Yalnız proseslerin olduğu bir sistemde ikinci bir akış oluşturmak isterseniz bu yapının birebir kopyasını çıkarmanız gerekir. Thread ile yaparsanız kod, veri ve dosya kısmı ortak kalır; yeni bir akış için yalnızca register kümesi ve stack yeniden oluşturulur.

### 3.1 Neden register ve stack ayrı?

- **Register kümesi:** Çalışmamız kesildiğinde ve tekrar başladığında nerede kaldığımızı bilmek için gerekir.
- **Stack:** Çalışmakta olan akışın yerel değişkenlerini tutar.

Bu iki parça akışa doğrudan bağlıdır. Bu yüzden birbirinden bağımsız birden fazla akış oluşturulacaksa bunlar her akış için ayrı oluşturulmalıdır. Sonuçta benzer bir yapı içinde çok daha fazla bağımsız akış, daha az maliyetle oluşturulabilir.

> **Hocanın vurgusu:** Diyagramdaki "registers" kutusu, işlemcinin içindeki fiziksel register'lar değildir. Anlık erişilen değerler fiziksel register'lardadır. Bir thread'i durdurup başka bir thread'e geçerken, kesilen noktaya geri dönebilmek için o anki fiziksel register değerlerinin kenarda saklanması gerekir. Diyagramdaki register'lar bu saklanan "gölge" veri yapısıdır; register değerlerine buradan erişilmez. Proseslerde bu bilgi PCB'de tutuluyordu. Thread sayısı birden fazlaysa her thread kaldığı yerden devam edeceği için her thread'in register'larını prosesten bağımsız olarak saklamak gerekir.

## 4. Donanımda Thread Desteği: "8 Çekirdek 16 Thread"

**Soru:** İşlemci alırken "8 çekirdek 16 thread" yazıyor. Bu thread sayısı tam olarak neye karşılık geliyor?

**Cevap:** Proseslere girildiğinde bağlam değişimi (context switch) anlatılırken bazı işlemcilerde arka tarafta birden fazla register kümesi olduğundan söz edilmişti. Özellikle RISC tabanlı işlemcilerde (MIPS ve SPARC aileleri örnek verilmişti) bir prosesten diğerine geçerken işlemcide bir işaretçi değiştirilir; işaretçi öbür kümeyi gösterdiği için A prosesinin register kümesinden B prosesinin kümesine geçilmiş olur. Böylece bağlam değişimi çok hızlı yapılır. Benzer şekilde bir thread'den diğerine geçişi donanım seviyesinde hızlandırmanın yöntemleri vardır. Intel, bir thread'in çalıştırılması, durdurulması ve yeniden başlatılması için gereken en küçük veri yapısının (register'ların kaydedilmesi vb.) çok hızlı kaydedilip geri yüklenmesini sağlayan mimari özellikler ve komutlar içerir.

> **Ders sonrası not:** Altyazıda "RISC işlemci dediğimiz zaman en temel aklımıza Intel ve AMD geliyor" cümlesi geçiyor (00:19:22). Intel ve AMD'nin x86 işlemcileri CISC (complex instruction set) mimarisindedir; hoca birkaç dakika sonra Intel için "complex instruction set" ifadesini kullanıyor. Bu cümle büyük olasılıkla bir dil sürçmesi ya da Whisper hatasıdır.

### 4.1 Register kaydetme örneği

İşlemcinizde 4 register olduğunu düşünün: AX, BX, CX, DX. Bir işten diğerine geçerken bu 4 register'ı kaydetmeniz gerekir. Assembly'deki `mov` komutlarıyla bunları arka arkaya gelen bellek adreslerine 4 komutla yazarsınız. Sonra yeni başlayacak prosesin AX, BX, CX, DX değerlerini onun PCB'sinden 4 komutla geri yüklersiniz. Kabaca yalnızca register'ları kaydedip geri yüklemek için:

- 4 kaydetme + 4 geri yükleme = 8 komut,
- yani 8 getirme (fetch), 8 çözme (decode), 8 yürütme (execute).

Ne kadar hızlı yapılırsa yapılsın bunun bir gecikmesi vardır. Oysa tek bir komut olsa: ona bir bellek adresi verirsiniz ve AX, BX, CX, DX'i bir seferde oraya yazar. Bir başka komut da verilen adresten itibaren arka arkaya gelen 16 bitlik değerleri otomatik olarak AX, BX, CX, DX'e yükler. Hatta bu ikisi tek komutta birleşir: "şuraya kaydet, buradan geri yükle". Gerçek hayatta çok daha fazla komutla yapılan bağlam değişimi böylece donanım seviyesinde hızlandırılmış olur. Thread yapısının donanımda desteklenmesinin bir yönü budur.

### 4.2 Birden fazla aritmetik-mantık birimi

İşlemcide aritmetik-mantık birimi (ALU) tek ise herhangi bir anda yalnız bir aritmetik ya da mantıksal işlem yapılabilir. Aynı anda birden fazla thread çalışıyorsa bunlar içerdikleri kodlardan ötürü aynı anda toplama, çıkarma, kaydırma, AND, OR yapmak isteyebilir. Arkada tek bir birim varsa sıraya girerler; "aynı anda birden fazla komut yürütüyorum" demek mümkün olmaz. Bu birimlerin işlemci içinde birden fazla kopyası olması, bu işlerin fiziksel olarak eş zamanlı yürümesini ve kuyrukta beklememesini sağlar. Thread'li yapı donanımda bu anlama gelir ve bir donanım maliyeti vardır.

Intel çekirdek başına iki thread'i destekleyecek bir donanım mimarisi kurmuştur; daha fazlası karmaşık komut kümesi yüzünden kolay değildir. Bazı RISC işlemcilerde ise fiziksel çekirdek başına 4 ya da 8 thread destekleyen donanım kaynağı bulunur. Bu thread'lerden biri bellek erişimi yapacaksa bekler, ama biri AND, öbürü OR, bir diğeri karşılaştırma yapıyorsa bunlar eş zamanlı yürüyebilir.

## 5. Thread Kullanmanın Faydaları

Slayttaki dört fayda (ekrandan, 00:25:00): Responsiveness (yanıt verebilirlik), Resource Sharing (kaynak paylaşımı), Economy (ekonomi), Scalability (ölçeklenebilirlik).

- **Ekonomi:** Buradaki ekonomi para değil, kaynak kullanımıdır. Bir proses içinde birden fazla akış oluşturursunuz, bu yüzden en basitinden bellek kullanma maliyetiniz azdır.
- **Yanıt verebilirlik:** Thread yapısı kurmak için işi parçalamanız gerekir. Daha önce verilen tarayıcı örneğindeki gibi, bu bölme prosesler yerine thread'lerle yapılabilir. Örneğin Java'da arayüz için ön planda ayrı bir thread oluşturursunuz; böylece tek thread'li bir programda yaşanacak donmalar ve tıkanmalar sizi etkilemez.
- **Ölçeklenebilirlik:** Thread'ler daha az kaynak kullandığı için, kendi kopyalarını oluşturan proseslerle 20 ya da 50 ile sınırlı kalacağınız yerde thread'lerle çok daha fazla akış oluşturabilirsiniz.

Örnek olarak Apache web sunucusu verildi: hem çok prosesli hem çok thread'li çalışır. Proseslerin güzelliği, sunucuya ait parçaları birbirinden ayırmasıdır; birinde oluşan bir sorun diğer tarafları etkilemez. Her prosesin içindeki çok sayıdaki thread ise gelen isteklere daha hızlı yanıt verilmesini sağlar.

> **Ders sonrası not:** Altyazıda örnek önce "web browser olabilir" diye başlıyor, sonra Apache web sunucusu anlatılıyor (00:26:27). Kastedilen web sunucusudur.

Neden thread yapıyoruz sorusuna bir de şuradan bakıldı: Çok çekirdekli sistemlerimiz var, çünkü daha fazla işlem gücüne ve daha fazla iş yapmaya ihtiyacımız var. Ama çok çekirdeği verimli kullanmak için çalıştırdığımız programı birden fazla çekirdekte çalışabilecek hale getirmemiz gerekir.

## 6. Thread Kodu Basitleştirir mi?

**Soru:** Thread'ler kodu basitleştirir mi?

**Cevap:** Thread'lerin kendi başına böyle bir gücü yoktur; bu bir tasarım meselesidir. Thread mantığıyla programlama yaptığımızda fonksiyonlarımızı "aktif" hale getirebildiğimiz için daha basit fonksiyonel yapılar kurabiliriz. Her fonksiyon tek bir işi yapar ve bir aktif akışa denk düşerse yapı basitleşir. Ancak bu parçalar bir prosesin gövdesinde birleştirilir; birleştirme sırasında çıkabilecek sorunları incelemek ve tedbir almak gerekir. Thread sayısı abartılır ve ardından "bunları aralarında nasıl senkronize edeceğim?" sorusu gelirse arka tarafta daha karmaşık bir yapı oluşur. Dengeyi kurmak gerekir.

Soket programlamadan örnek: Sunucu, gelen istekleri yanıtlayıp sonucu karşı tarafa göndermelidir.

- **Tek prosesli (monolitik) yapı:** Bir istek gelir, ona yanıt verilirken geri kalan herkes bekler. Bekleyenler backlog'da kalır; backlog dolarsa yanıt alamazlar.
- **Çok prosesli yapı:** Her istekte yeni bir proses oluşturulur; proses öncekinin kopyası olduğu için içindeki belli bir kısmı çalıştırıp sonucu gönderir.
- **Çok thread'li yapı:** İstek geldiğinde thread oluşturmak proses oluşturmaktan daha hızlıdır. Fonksiyonlar aktif hale gelir, yanıt hızlıca üretilir, sonra thread ortadan kaldırılır. Bir prosesi kaldırmak için işletim sisteminin PCB üzerinden bir ton iş yapması gerekir; thread'i kaldırmak ise çok daha basit ve yereldir.

Thread desteği yokken tek bir akışla birden fazla isteği karşılamak için durum makinelerinden (state machine) yararlanılırdı; buna kooperatif çoklu görev (cooperative multitasking) denir. Bunun tasarlanması, kodlanması ve hata ayıklaması çok zahmetlidir. Bu yüzden çok thread'li yapı desteklendiğinde iş çok rahatlar. Dikkat: basitleşen, yapılacak işin kendi kodu değil, o işi aynı anda birden fazla isteğe yanıt verecek hale getiren kısmın kodudur.

Bir dönem "veri güdümlü programlama" (data driven programming) diye bir kavram da vardı (lambda programlamanın da bunun bir uzantısı olduğu söylendi). Bir fonksiyon, argümanları yani verisi hazır olduğunda çağrılır. Tek akışta A, B, C, D sırayla çağrılır ve E'de sonuç elde edilir. Thread'li yapıda ise A, B, C birer aktif fonksiyondur, yani birer thread'dir ve kendileriyle ilgili veri hazır olduğunda tetiklenmeyi bekler. Bir önceki aşama işini bitirdiğinde sonraki tetiklenir; böylece aralarında kendiliğinden bir pipeline ve iş birliği oluşur. Bu açıdan bakınca thread'ler bazı şeyleri basitleştirir.

## 7. Çok Çekirdekli Programlamanın Zorlukları

Slayt, çok çekirdekli sistemlerin programcıya getirdiği zorlukları sıralar (ekrandan, 00:35:00): Dividing activities (işleri bölme), Balance (denge), Data splitting (veriyi bölme), Data dependency (veri bağımlılığı), Testing and debugging (test ve hata ayıklama).

- **İşleri bölme ve denge:** Uygulamadaki farklı aktiviteleri, farklı akışları bulup uygun bir mimari kurmak gerekir. Uygulamayı 2, 3, 5, 8 parçaya böldünüz diyelim; ama bir parça günde bir kez çalışıyor, diğeri sürekli çalışıyor, biri ara ara çalışıp duruyorsa bu yapının pek anlamı olmaz. Bölme dengeli olmalıdır.
- **Veriyi bölme:** Veri ve yapılan iş paralel çalışmaya uygunsa çok thread'li gerçekleştirmek kolaydır. Çok büyük matrisler her zaman bu açıdan verimlidir. Büyük bir veride arama yapıyorsanız aramayı birden fazla thread'e yükleyip her birine verinin bir parçasında arama yaptırabilirsiniz.
- **Veri bağımlılığı:** Bir iş parçasının kullandığı veri ile diğerinin kullandığı veri çakışıyorsa, ortak şeylere erişmek gerekiyorsa ya da biri bitmeden öbürü başlayamıyorsa iş karmaşıklaşır. Belki bir pipeline kurup thread'leri adım adım beslemek, birinin çıktısının diğerine gittiği bir yapı oluşturmak gerekir.
- **Test ve hata ayıklama:** Özellikle monolitik çalışmaya alışmış kişiler için en sıkıntılı nokta budur. Herhangi bir anda birden fazla aktif thread vardır. Hata ayıklamak için ekrana yazdırdığınız bir `printf` için bile "bunu kim yazdırdı, A mı, B mi, C mi?" sorusu çıkar. Dahası, monolitik bir uygulamada `printf` her seferinde aynı şekilde çalışırken çok thread'li uygulamada çekirdeği anlık olarak bloke ettiği için thread'ler arasındaki sıranın, yani zamanlamanın değişmesine ve bazen farklı sonuçlar elde edilmesine yol açabilir.

## 8. Çok Thread'li Sunucu Mimarisi ve Thread Havuzu

Slayttaki mimari (ekrandan, 00:40:00) üç adımdan oluşur:

- (1) İstemci (client) sunucuya (server) istek (request) gönderir.
- (2) Sunucu isteği karşılamak için yeni bir thread yaratır (create new thread to service the request).
- (3) Sunucu ek istemci isteklerini dinlemeye devam eder (resume listening for additional client requests).

Bu sunucu bir web sunucusu, DNS sunucusu ya da bir işlem (transaction) sunucusu olabilir; adı önemli değildir.

Bu yapıda her istek için yeni bir thread oluşturulur. Alternatif olarak thread havuzu (thread pool) kullanılabilir: önceden istediğiniz sayıda (100, 200 vb.) thread oluşturulur, gelen istek havuzdaki boş thread'lerden birine atanır. Bunun iki yararı vardır:

- Her istek için thread yaratma zamanı ortadan kalkar.
- Yapının sınırları belirlenir. Havuzsuz yapıda bir üst sınır yoktur; ne kadar istek gelirse o kadar kaynak harcanır. Havuzda ise 100, 200, 500 gibi bir sınır vardır; böylece sistemde çalışan başka işleri ya da sistemin genel çalışmasını etkileyecek ölçüde kaynak tüketilmez.

## 9. Tek Çekirdekte ve Çok Çekirdekte Thread'ler

Çok thread'li bir yapımız var ama altta tek çekirdek varsa ne olur? Kaynak bir tane olduğuna göre herhangi bir anda yalnız bir thread çalışabilir. Thread'ler, proseslerin tek çekirdekte çalışması gibi eş zamanlı değil, "concurrent" çalışır: biri çalışır, sonra diğeri, sonra yine birincisi, sonra dördüncüsü. Sıranın nasıl değişeceğini önceden bilemeyiz; thread'lerin ne yaptığına bağlıdır. Biri bloklayan bir iş yapıyorsa diğerine geçilir.

**Soru:** O zaman tek çekirdekte thread kullanmak anlamsız mı?

**Cevap:** Tek çekirdekte de anlamlı olabilir. Thread'lerden biri çok G/Ç yapıyor, diğeri çok işlemci kullanıyorsa, G/Ç yapan aradan çekilir ve çekirdek diğerine kalır. Böylece thread'li programlamanın faydalarından yararlanılır. Tek bir ölçüt yoktur; "thread iyidir, proses kötüdür" diye bir kural yoktur. Elinizde tek çekirdek varsa thread'ler sonuçta sıraya girer.

Bir örnek daha: Apache web sunucusu varsayılan olarak, hocanın hatırladığı kadarıyla 5 proses ve proses başına 30 civarı thread ile, yani 150 thread ile başlar. Bilgisayarınızda 150 çekirdek yoktur. Ama gelen isteklerin ayrı thread'lerce karşılanması, bir thread'in başına bir şey gelince diğerlerinin etkilenmemesi ve bunun bir de prosesler üzerinden yalıtılması gibi avantajlar vardır. "5000 çekirdeğimiz var, hepsini kullanalım diye çok thread'li yapalım" diye bakılmamalıdır.

Çok çekirdekli sistemde ise iş daha verimlidir: CPU zamanı açısından aynı anda birden fazla thread gerçekten çalışabilir.

## 10. Kullanıcı Thread'leri ve Çekirdek Thread'leri

Thread gerçekleştirmesinde iki seviye vardır: kullanıcı seviyesi (user threads) ve çekirdek seviyesi (kernel threads).

- **User threads:** Uygulama geliştiricinin oluşturduğu thread'lerdir; genellikle kullanıcı seviyesindeki thread kütüphanelerince yönetilir. Slayttaki üç ana kütüphane (ekrandan, 00:45:00): POSIX Pthreads, Win32 threads, Java threads.
- **Kernel threads:** Doğrudan çekirdek tarafından oluşturulan thread'lerdir. Bugün Linux, Windows, Solaris ve Mac OS X'in hepsi varsayılan olarak çekirdek seviyesi thread'leri destekler.

Kullanıcı tarafında oluşturulan thread'lerin çalışabilmesi için çekirdek seviyesinde bir şekilde desteklenmesi gerekir. Yani user thread'ler ile kernel thread'lerin eşleştirilmesi gerekir. Bunun için üç temel yöntem vardır: many-to-one, one-to-one ve many-to-many. "Many" ve "one" ifadeleri user thread ve kernel thread sayılarını gösterir.

<!-- BELİRSİZ: 00:45:48 ile 00:46:24 arasında altyazı yok; bu aralıkta modellere giriş anlatılmış olabilir. -->

## 11. Çoklu İş Parçacığı Modelleri

### 11.1 Many-to-one

Üstte birden fazla user thread, altta bunları çalıştıran tek bir kernel thread vardır. Temel sorun şudur: user thread'lerden herhangi biri bloklayan bir çağrı (blocking call) yaparsa kernel thread de bloklanır ve ona bağlı bütün user thread'ler durur.

Yaklaşım çekirdek tarafında ekonomiktir: üstte 4 user thread için altta tek bir kernel thread vardır. Ama bloklama yüzünden user thread'lerin iyi organize edilmesi gerekir; çok önemli bir thread'iniz varsa bunun sıradan bir thread ile aynı kernel thread'i paylaşmaması gerekir. Bu her zaman ayarlanabilecek bir durum değildir.

> **Ders sonrası not:** Altyazıda "yukarıda 4 kernel thread, aşağıda tek bir thread" deniyor (00:47:25). Şekilde üstteki 4 thread user thread'dir, alttaki tek thread kernel thread'dir.

### 11.2 One-to-one

Çözüm yollarından biri "herkese bir thread" kampanyasıdır: her user thread'e çekirdek seviyesinde bir thread karşılık getirilir. Bloklama sorunu yoktur. Ancak her user thread için bir kernel thread açıldığından kaynaklar many-to-one'a göre daha az verimli kullanılır; kaynak kullanımı açısından "zengin" bir modeldir. İş yükü belli bir düzeyin üzerindeyse kullanılabilecek, artıları olan bir modeldir.

### 11.3 Many-to-many

İki modelin artılarını birleştirir: kullanıcı seviyesindeki birden fazla thread, çekirdek seviyesindeki yine birden fazla thread'e eşlenir. Slayttaki şekilde 4 user thread, ortadaki bir noktadan 3 kernel thread'e bağlanır (ekrandan, 00:50:00).

> **Hocanın vurgusu:** Sayılara çok takılmayın; ama teknik olarak user thread sayısının kernel thread sayısından fazla olacağını bilin.

User thread'ler alttaki kernel thread'lerle çalıştırılır. Bir thread bloklayan bir çağrı yaparsa bir kernel thread bloklanır, ama kalan kernel thread'lerle diğer user thread'ler çalışmaya devam eder. Temel sorun, kernel thread sayısının yine sınırlı olmasıdır: her kernel thread'e denk gelen user thread'ler bloklayan çağrı yaparsa yine bir yerde durulur. Bundan kaçış yoktur.

### 11.4 İki seviyeli model (two-level)

Dördüncü model one-to-one ile many-to-many'yi birlikte kullanır. Önemli bir user thread'iniz varsa onu tek bir kernel thread'e atarsınız; sıradan user thread'ler için many-to-many kullanılır. Böylece belli bir kritiklik düzeyinin üzerindeki thread'lerin başka thread'lerden etkilenmesi ya da onlar yüzünden bloklanması önlenir.

## 12. Thread Kütüphaneleri ve Pthreads

Thread kütüphanesi (thread library), programcıya thread oluşturmak ve yönetmek için bir API sunar. Slayttaki iki gerçekleştirme yolu (ekrandan, 00:55:00):

- Kütüphanenin tamamen kullanıcı alanında (user space) olması,
- İşletim sisteminin desteklediği çekirdek seviyesi kütüphane.

Pthreads slaytındaki maddeler (ekrandan, 01:05:00):

- Kullanıcı seviyesinde ya da çekirdek seviyesinde sağlanabilir.
- Thread yaratma ve senkronizasyon için bir POSIX standardıdır (IEEE 1003.1c) API.
- API, thread kütüphanesinin davranışını belirtir; gerçekleştirme kütüphaneyi geliştirene kalmıştır.
- UNIX işletim sistemlerinde (Solaris, Linux, Mac OS X) yaygındır.

> **Hocanın vurgusu:** Pthreads kütüphanesini "hazır gerçekleştirilmiş, buyurun kullanın" diye bir yapı olarak düşünmeyin. Programcıya sunulan API'nin nasıl çalışması ve neleri yerine getirmesi gerektiğini tarif eden bir reçete gibidir. Nerede ve nasıl gerçekleştirileceği işletim sistemine kalır.

Linux'ta Pthreads kütüphanesi vardır; Solaris ve Mac OS X'te de vardır. Windows'ta da Windows thread kütüphanesinin üzerine giydirilmiş açık kaynak Pthreads uyumlu gerçekleştirmeler vardır; bunlar Pthreads API'sini Windows API'sine eşler.

## 13. Pthreads Toplam Örneği

Pthreads'in çalışma mantığı, daha önce söylendiği gibi programdaki fonksiyonları thread'ler aracılığıyla aktif hale getirmektir. Örnekte `runner` adlı bir fonksiyon vardır: `void *runner(void *param)`. Bu, thread'in çalıştırmasını istediğimiz fonksiyondur. Slaytın devamındaki kod (ekrandan, 01:10:00):

```c
/* get the default attributes */
pthread_attr_init(&attr);
/* create the thread */
pthread_create(&tid,&attr,runner,argv[1]);
/* wait for the thread to exit */
pthread_join(tid,NULL);

printf("sum = %d\n",sum);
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

Slaytın ilk kısmı ekranda kayıtlı karelerde yok; altyazıya göre orada argüman sayısının ve birinci argümanın sıfırdan büyük olup olmadığının denetimi vardır. Bunlar thread ile ilgili değildir, programın parametrelerini kontrol eder. Adım adım:

- **Değişkenler:** `pthread_t tid` ve `pthread_attr_t attr` tanımlanır. `tid` thread kimliğidir (thread ID); her prosesin bir kimliği olduğu gibi çalışan her thread'in de bir kimliği vardır. `attr`, oluşturulan thread'in özelliklerinin tutulduğu yapıdır. Bu yapı thread'in kodunu değil, çalışma özelliklerini okumak ya da değiştirmek için kullanılır.
- **`pthread_attr_init(&attr)`:** Attribute yapısı varsayılan değerlerle doldurulur.
- **`pthread_create(&tid, &attr, runner, argv[1])`:** Birinci parametre thread kimliğinin adresidir, çünkü kimlik thread yaratıldıktan sonra oluşur ve bize aktarılır. Attribute da işaretçi olarak verilir, çünkü yaratma sırasında üzerinde değişiklik olabilir. Üçüncü parametre thread'in çalıştıracağı fonksiyon, dördüncüsü bu fonksiyona aktarılacak parametredir; burada programa verilen `argv[1]`.
- **`runner`:** Çok anlamlı bir iş yapmaz; 1'den `upper`'a kadar sayıları toplayıp global `sum` değişkenine yazar.
- **`pthread_join(tid, NULL)`:** Oluşturulan thread ana akışa bağımlı (joinable) ya da bağımsız (detached) olabilir. Ana thread ile bağlantısı olması isteniyorsa join edilir, yani sonlanması beklenir. Thread'ler varsayılan olarak joinable yaratılır. Detached olması isteniyorsa attribute init edildikten sonra ilgili alan detached olarak güncellenmeli ve thread öyle yaratılmalıdır.

> **Hocanın vurgusu:** Fonksiyon `return` ile ya da `exit` ile değil, `pthread_exit` ile sonlanıyor. `pthread_exit` yalnızca o an çalışan thread'in çıkmasını sağlar. `exit` ise hem thread'i hem de thread'in bağlı olduğu prosesi sonlandırır.

Kodu tamamlayıp (başlık dosyaları, global `int sum` ve argüman denetimleriyle) derleyerek denedik: `./a.out 10` için çıktı `sum = 55` oldu. Bu derleme derste yapılmadı, not hazırlanırken yapıldı.

## 14. Sistem Çağrıları, Thread Güvenliği ve errno

Thread yapısı ortaya çıkmadan önce proses yapısı zaten vardı ve sistem çağrıları proses düşünülerek tasarlandı. Çalışma mantıkları ve hangi durumda nasıl davranacakları ortada yalnız bir proses varken tanımlandı. Prosesin içine thread'lerle ek aktif parçalar eklediğinizde, bu çağrıları thread'lerden yapsanız da standart davranış prosesteki gibidir.

Bazı sistem çağrıları kesildiğinde geri gelince kaldığı yerden devam edebilir. Ama bazıları birden fazla thread tarafından çağrıldığında, içlerindeki veri yapıları yalıtılmadığı ve tek aktif akış düşünülerek tasarlandığı için her şey birbirine girebilir. Bu yüzden bu fonksiyonların thread güvenli (thread-safe) sürümleri vardır ve onlar kullanılmalıdır.

En klasik örnek UNIX'teki `errno` (error number) global değişkenidir:

- Bir sistem çağrısı 0 ile dönüyorsa sorun yoktur; bu başarı anlamına gelen genel bir kabuldür.
- Negatif bir değer hata olduğunu gösterir, ama hatanın ne olduğunu söylemez.
- Hatanın ne olduğu `errno` değişkeninde saklanır: açılmak istenen dosya yoktur, erişim yetkisi yoktur, yazılmak istenen soket kapalıdır vb.

Şimdi bir proseste 3-5 aktif thread olsun ve hepsi `send`, `receive`, `read`, `write` gibi sistem çağrıları yapsın. Her çağrıdan sonra `errno` güncellenir. Proses yapısındaki gibi tek bir `errno` olursa bir thread'in hata kodu, aynı anda çalışan diğer thread'in hata kodu tarafından ezilir (overwrite). Bu yüzden thread destekleyen işletim sistemlerinde `errno` artık basit bir değişken olmaktan çıkarılmış, ilgili thread'in hata numarasına erişen bir fonksiyon mekanizmasına dönüştürülmüştür. POSIX bunu tarif eder ve klasik proses yapısında da buna göre güncellemeler yapılmasını ister; yoksa ortalık karışır.

> **Ek bilgi (derste anlatılmadı):** glibc gibi kütüphanelerde `errno` bir makrodur ve büyük olasılıkla `(*__errno_location())` biçiminde, çağıran thread'e ait `errno` alanının adresini döndüren bir fonksiyon çağrısına açılır. Derste "function pointer" diye anılan mekanizma budur. Ayrıca POSIX sistem çağrısı sarmalayıcıları hata durumunda genellikle tam olarak -1 döndürür.

## 15. Çok Dilli Hello World Örneği

Bu örnek dersi verenlerin kendi eklediği bir slayttır: "A Not So Simple pthreads Example", dosya adı `pthread2.c` (ekrandan, 01:20:00). Amaç, standart "Hello World" mesajını farklı dillerde ve her mesajı farklı bir thread'e yazdırarak göstermektir. Beş dil seçilmiş: İngilizce, Fransızca, İspanyolca, Klingonca ve Almanca.

Slayttaki kod:

```c
int main(int argc, char *argv[]) {
  pthread_t threads[NUM_THREADS];
  int rc, i, sum;

  sum=0;
  messages[0] = "English: Hello World!";
  messages[1] = "French: Bonjour, le monde
  messages[2] = "Spanish: Hola al mundo";
  messages[3] = "Klingon: Nuq neH!";
  messages[4] = "German: Guten Tag, Welt!"

  for(i=0; i<NUM_THREADS; i++) {
    // Initialize arguments to a thread
    sum = sum + i;
    thread_data_array[i].thread_id = i;
    thread_data_array[i].sum = sum;
    thread_data_array[i].message = messages[i];
    // Create a thread
    rc = pthread_create(&threads[i], NULL, PrintHello, &thread_data_array[i]);
    if (rc) {
      printf("ERROR; return code from pthread_create() is %d\n", rc);
      exit(-1);
    }
  }
  pthread_exit(NULL);
}

void *PrintHello(void *threadarg) {
  int myid, sum;
  char *hello_msg;
  struct thread_data *my_data;

  sleep(1);
  my_data = (struct thread_data *) threadarg;
  myid = my_data->thread_id;
  sum = my_data->sum;
  hello_msg = my_data->message;
  printf("Thread %d: %s  Sum=%d\n", myid, hello_msg, sum);
  pthread_exit(NULL);
}
```

Slayttaki ekran çıktısı:

```text
Thread 3: Klingon: Nuq neH!  Sum=6
Thread 4: German: Guten Tag, Welt!  Sum=10
Thread 2: Spanish: Hola al mundo  Sum=3
Thread 1: French: Bonjour, le monde!  Sum=1
Thread 0: English: Hello World!  Sum=0
```

Slayttaki kod parçadır: başlık dosyaları, `NUM_THREADS`, `messages` dizisi ve `struct thread_data` tanımı görünmüyor; Fransızca ve Almanca mesaj satırlarının sonu slaytta kesik. Kod tamamlanıp derlenerek denendiğinde aynı toplamlar elde edildi, satırların sırası ise farklı çıktı. Bu deneme derste yapılmadı, not hazırlanırken yapıldı.

Anlatımın akışı:

- **Thread başına veri:** Her mesaj için ayrı bir thread oluşturulur ve her thread'e hangi mesajı yazacağını belirten bilgi aktarılır. Buradaki kimlik (0, 1, 2, 3, 4) sistemin thread'e verdiği kimlik değildir; oluşturma sırasına göre bizim verdiğimiz sıradan bir tamsayıdır. Bunu karıştırmayın.
- **Toplamlar:** Döngüde `sum = sum + i` yapıldığı için thread $i$'ye aktarılan toplam $0 + 1 + \dots + i$'dir: thread 0 için 0, thread 1 için 1, thread 2 için 3, thread 3 için 6, thread 4 için 10. Bu değerler ekrandaki çıktıyla uyumludur.
- **`void *` argüman:** C'deki `void *` joker eleman işlevi görür. Fonksiyon prototipi yazılırken oraya int mi, karakter mi, float mi verileceği bilinmez; prototip `void *` ile yazılır, dönüşüm fonksiyonun içinde yapılır. Bu örnekte aktarılan şey basit bir tamsayı değil; thread kimliği, toplam ve mesajı içeren bir yapıdır. Örnek, aktarılan parametrenin tamsayıyla sınırlı olmadığını göstermek için hazırlanmıştır.
- **Fonksiyon:** Önce `sleep(1)` yapılır, sonra yapıdan kimlik, toplam ve mesaj alınır, ekrana yazılır ve thread `pthread_exit(NULL)` ile çıkar.
- **Ana program:** Döngüde thread'ler `pthread_create` ile yaratılır ve bırakılır. Ekrana sığması için bazı denetimler yapılmamıştır. Yalnızca thread yaratmada hata olursa proses `exit(-1)` ile çıkar.

> **Hocanın vurgusu:** Programın sonunda `exit` değil `pthread_exit` var; main thread de `pthread_exit` ile sonlandırılıyor. Çok thread'li işletim sistemlerinde prosesin `main`'i de bir thread olarak değerlendirilir; C çalışma zamanı yüzünden her prosesin giriş noktası `main`'dir. Burada `exit` kullanılsaydı o anda oluşturulmuş diğer thread'ler bir anda yok edilirdi. `pthread_exit` dendiği için işletim sistemi bu prosesin diğer thread'lerinin de kendi `pthread_exit` çağrılarıyla sonlanmasını bekler. Böylece kendiliğinden bir senkronizasyon, yani sonlanma için bekleme noktası oluşur.

Çıktıya bakınca thread'lerin oluşturulma sırası ile ekrana yazma sırası arasında hiçbir ilişki yoktur. Burada da bir zamanlama (scheduling) mekanizması vardır ve zamanlayıcının kuyruktan kimi ne zaman çekeceğini önceden bilemeyiz.

`pthread_create`'e attribute olarak `NULL` verildiğinde sistem otomatik olarak varsayılan değerleri kullanır.

## 16. Win32 ve Java Thread'leri

**Win32 API:** Pthreads'teki `pthread_create` ile Win32'deki `CreateThread` arasında yapılan iş açısından fark yoktur. Yine çalıştırılacak fonksiyonun adı ve ona aktarılacak yapı verilir, thread kimliği geri alınır. Bunun dışında verilebilecek özellikler vardır: güvenlik özellikleri (security attributes), ek stack boyutu, yaratma bayrakları (creation flags). Örnekte bunlar için 0 verildiği için, Pthreads'te `NULL` verilince olduğu gibi varsayılan değerler kullanılır. Çalışma mantığı aynıdır, yalnız biçimde küçük farklar vardır.

**Java:** Java'da thread'i içeren arayüz `Runnable`'dır ve bir arayüz gerçekleştirilir (implement). Nesne yönelimli olduğu için iş daha kolaydır; attribute init etmek, create etmek gibi adımlar yoktur. Gereken, `run` adlı bir metodun olmasıdır. Örnekteki sürücü (driver) sınıf, toplama (`Summation`) sınıfından örnek oluşturup onu test etmek için kullanılır.

## 17. Thread Kullanım Sorunları

Thread kullanınca, özellikle UNIX sistemlerde karşılaşılabilecek sıkıntılı durumlar şunlardır:

- `fork` ve `exec` sistem çağrılarının ne yapacağı: bunlar proses seviyesindeki ve prosesin içinde değişiklik yapan çağrılardır.
- Çalıştırmaya karar verdiğiniz bir thread'i sonradan sonlandırmak ya da durdurmak istediğinizde ne olacağı (iptal).
- Sinyaller: IPC'de konuşulan sinyal mekanizmasının çok thread'li bir yapıda nasıl gerçekleştirileceği.

Bunların dışında thread havuzları, thread'e özel veri ve zamanlayıcı konuları da vardır (ekrandan, 01:25:00); bunlar sorundan çok uygulanabilecek tekniklerdir.

### 17.1 fork ve exec

Tek bir proses ve içinde tek bir thread varken `fork`'un işi açıktır: çağrıldığı prosesin şeklinde yeni bir proses oluşturur. Peki içinde birden fazla thread varsa ve bunlardan biri `fork` çağırırsa ne olur? Akla gelen iki ihtimal vardır: yeni proses ya bütün thread'leri içerir ya da hiçbirini (yalnızca çağıran thread'i) içermez. Bu sorunun cevabı derste ayrıntılı verilmedi.

> **Ek bilgi (derste anlatılmadı):** Kitapta bazı UNIX sistemlerinin iki `fork` sürümü sunduğu anlatılır: biri bütün thread'leri çoğaltır, diğeri yalnızca `fork`'u çağıran thread'i. `exec` çağrılırsa, parametre olarak verilen program bütün thread'ler dahil prosesin tamamının yerine geçer. Bu yüzden `fork`'tan hemen sonra `exec` çağrılacaksa bütün thread'leri çoğaltmak gereksizdir.

### 17.2 Thread iptali (cancellation)

Thread'ler kendi başlarına sonlanmak zorunda değildir. Proseslerde olduğu gibi dışarıdan bir müdahaleyle de sonlandırılabilirler. Bunun nasıl yapılacağına dair iki temel yaklaşım vardır:

- **Asenkron iptal (asynchronous cancellation):** Thread'i sonlandıracağımızı söylediğimiz anda thread ortadan kaldırılır.
- **Ertelenmiş iptal (deferred cancellation):** Thread'in sonlanacağı bilgisi verilir ama hemen gerçekleştirilmez; thread'in sonlanması gerekip gerekmediği periyodik olarak kontrol edilir.

### 17.3 Sinyal işleme

Normalde bir prosese sinyal ulaştığında o sinyalle ilgili işleyicinin (handler) devreye girmesini ve gerekli işlemlerin yapılmasını bekleriz. Tek akışlı proseste bu kolaydır: akış kesilir, sinyal işlenir, yola devam edilir. Ama proseste birden fazla thread varsa sinyali kim işleyecek, bilgi kime gidecek, bir thread'e gittiyse diğerleri ne yapacak? Olası dört seçenek vardır:

- Sinyali prosesteki bütün thread'lere iletmek,
- Prosesteki thread'lerden birine iletmek; örneğin proses oluşturulduğunda içindeki ilk thread'e (main thread),
- Belirli bir thread grubuna iletmek,
- Önceden bu iş için ayrılmış (dedicated) bir thread'e iletmek.

Bunlardan biri seçilmelidir.

### 17.4 Thread havuzları

Thread havuzları dersin başında sunucu mimarisi anlatılırken konuşulduğu için üzerinde ayrıca durulmadı (bkz. 8. bölüm).

### 17.5 Thread'e özel veri (thread-specific data)

Slayttaki maddeler (ekrandan, 01:30:00): her thread'in kendi veri kopyasına sahip olmasını sağlar; thread yaratma süreci üzerinde denetiminiz olmadığında, örneğin thread havuzu kullanırken, yararlıdır.

Literatürde thread local data ya da thread specific data olarak geçer. Her thread bir fonksiyonla ilişkilendirildiği için o fonksiyonun bir stack'i olmak zorundadır; thread'e özel veri bunu kapsamaz. Ama thread'in içinden sistem çağrısı yapıldığında en basitinden `errno` değişkeninin thread başına tutulması gerekir.

Bir başka kullanım şudur. Senkronizasyon ve karşılıklı dışlama (mutual exclusion) henüz görülmedi; orada ortak verilerin eş zamanlı erişimde korunması gerektiği öğrenilecek. İki thread aynı değişkeni birer artırmak istesin ve değişkenin değeri 4 olsun. İkisi aynı anda erişir, ikisi de 4'ü 5 yapmaya çalışır. Oysa iki thread birer artırdığına göre, hangi sırayla ve hangi hızda çalışırlarsa çalışsınlar sonuç her zaman 6 olmalıdır. Özel bir şey yapılmazsa 5 de çıkabilir, 6 da, hatta daha saçma bir durum da oluşabilir. Bu durumda global değişkenin her thread için yerelmiş gibi görünen bir kopyası oluşturulur. Thread çalışırken bu yerel kopyayı global değişken gibi günceller. Thread'ler bitince yerel sonuçlar birleştirilir (merge ya da aggregate). Bunun için thread'e özel veriden yararlanılır. Ancak uygulamanın buna ihtiyacı olmalıdır; her thread için thread'e özel veri oluşturmak gibi bir kural yoktur.

### 17.6 Zamanlayıcı etkinleştirmeleri (scheduler activations)

Bir thread ne zaman zamanlanacak? Normalde proses bir sistem çağrısı yaptığında zamanlayıcı ister istemez devreye girer. Ancak thread kütüphanesinin yalnız kullanıcı seviyesinde mi yoksa çekirdekte mi gerçekleştirildiğine bağlı olarak zamanlayıcının her seferinde devreye girmesi gerekmez. Kütüphane yalnızca kullanıcı seviyesindeyse, kütüphane içinde zamanlayıcıya başvurmadan bir thread'den diğerine geçebilmek gerekir. Buna dair yapının işletim sistemi tarafından sağlanması gerekir.

## 18. Hafif Prosesler (LWP) ve İşletim Sistemi Örnekleri

Hafif prosesler (lightweight processes, LWP), thread'lerden önce özellikle Sun Solaris işletim sisteminde ortaya atılmış bir kavramdır. Amaç, prosesten daha kısa sürede oluşturulan, daha çevik ve daha az kaynak harcayan bir yapıdır.

Slayttaki şekil yukarıdan aşağıya şöyledir (ekrandan, 01:35:00):

```text
user thread
     |
    LWP        (lightweight process)
     |
     k         (kernel thread)
```

Çekirdekte bir thread vardır ve çalışabilmesi için ona bir eşleme yapılması gerekir. Üstte user thread vardır. Ortada, hangi user thread ile ilişkilendirildiği anlık olarak değişebilen bir LWP bulunur; "yüzen" (floating) bir yapıdır. Örneğin bir anda bir kullanıcının bir prosesinin thread'ine, başka bir anda başka bir kullanıcının prosesinin thread'ine eşlenebilir. Böylece arada ek thread oluşturma derdinden kurtulunur.

Bölümün kalan slaytları (işletim sistemi örnekleri, Windows XP ve Linux thread'leri) veri yapıları ve gerçekleştirme ayrıntılarına giriyor; derste bunlara öğrencilerin kendilerinin bakması önerildi. Özetle, PCB'de proses bilgisinin tutulduğu gibi thread ile ilgili bilgilerin de tutulması gerekir ve bu slaytlar Windows ve UNIX'te bunun nasıl yapıldığını anlatır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:17:56): İşlemcilerde "8 çekirdek 16 thread" ifadesindeki thread sayısı neye karşılık gelir?

> **Çözüm (derste verildi):** Her fiziksel çekirdeğin donanım düzeyinde iki thread'i desteklemesine karşılık gelir. Bunun için çekirdekte thread'ler arası geçişi hızlandıran yapılar (register kümelerinin hızlı kaydedilip geri yüklenmesi) ve aritmetik-mantık birimlerinin birden fazla kopyası bulunur; böylece iki thread'in işlemleri sıraya girmeden aynı anda yürüyebilir. Ayrıntı için 4. bölüme bakın.

**Soru 2** (derste sözlü, 00:41:28): Tek çekirdekli bir sistemde çok thread'li programlama anlamsız mıdır?

> **Çözüm (derste verildi):** Hayır. Tek çekirdekte thread'ler sırayla (concurrent) çalışır, ama bir thread G/Ç beklerken diğeri işlemciyi kullanabilir. Thread'lerden biri G/Ç ağırlıklı, diğeri işlemci ağırlıklıysa çekirdek boşta kalmaz.

**Soru 3** (derste sözlü, 01:30:54): İki thread, değeri 4 olan ortak bir değişkeni aynı anda birer artırıyor. Sonuç ne olmalıdır, ne çıkabilir?

> **Çözüm (derste verildi):** Hangi sırayla çalışırlarsa çalışsınlar sonuç 6 olmalıdır. Özel bir önlem alınmazsa ikisi de 4'ü okuyup 5 yazabileceği için 5 de çıkabilir.

**Soru 4** (derste sözlü, 01:43:48): Aşağıdakilerden hangisi kullanıcı seviyesi ve çekirdek seviyesi thread'lerinin eşleştirilmesi için kullanılan modellerden biri değildir? (Hoca bunu çoktan seçmeli soru tipine örnek olarak söyledi; şıkları vermedi.) <!-- BELİRSİZ: şıklar derste söylenmedi. -->

> **Çözüm (derste verilmedi):** Derste anlatılan eşleştirme modelleri many-to-one, one-to-one, many-to-many ve iki seviyeli (two-level) modeldir. Bunların dışında kalan şık (örneğin "one-to-many") doğru cevaptır.

## Dersin Toparlaması

Bu derste thread'in, bir proses içinde kod, veri ve dosyaları paylaşan, yalnız kendi register kümesi ve stack'i olan bağımsız bir akış olduğu görüldü. Thread'ler proseslere göre daha ucuz yaratılır ve sonlandırılır; yanıt verebilirlik, kaynak paylaşımı, ekonomi ve ölçeklenebilirlik sağlar. Ama çok çekirdekli programlamada işlerin dengeli bölünmesi, veri bağımlılıkları ve test/hata ayıklama ciddi zorluklar getirir. User thread'lerin kernel thread'lere eşlenmesi için many-to-one, one-to-one, many-to-many ve iki seviyeli modeller incelendi. Pthreads'in bir gerçekleştirme değil, davranış tanımlayan bir POSIX standardı olduğu vurgulandı; `pthread_create`, `pthread_join` ve `pthread_exit` iki örnekle gösterildi, `exit` ile `pthread_exit` arasındaki fark ve thread çıktılarının sırasının zamanlayıcıya bağlı olduğu üzerinde duruldu.

Son kısımda thread kullanım sorunları ele alındı: `fork`/`exec`, asenkron ve ertelenmiş iptal, sinyallerin hangi thread'e iletileceği, thread'e özel veri (`errno` örneği) ve zamanlayıcı etkinleştirmeleri ile hafif prosesler. Thread'e özel veri anlatılırken değinilen ortak değişken sorunu, ileride görülecek senkronizasyon ve karşılıklı dışlama konusuna bir giriş niteliğindedir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
