# Ders 3 Çalışma Özeti: Bilgisayar Sistemi Organizasyonu, Kesmeler, Depolama Hiyerarşisi ve İşletim Sistemi İşlemleri

## Genel Konular

- Bilgisayar sisteminin dört bileşeni (ekrandan, 00:15:00)
  - Donanım (CPU, bellek, G/Ç cihazları), işletim sistemi, uygulama programları ve kullanıcılar.
  - İşletim sistemi donanımın birden fazla uygulama ve kullanıcı arasında kullanımını **kontrol eder** ve **koordine eder**.
  - Sistem programları (veritabanı yöneticisi, yedekleme yöneticisi, zamanlanmış görev çalıştırıcı) sistemin yönetimine hizmet eder; kelime işlemci, sunum programı ve editör ise doğrudan kullanıcıya dönük uygulama programlarıdır.
  - Kullanıcılar yalnız insanlar değildir: makineden makineye iletişim, IoT, sensör ağları ve dağıtık hesaplama ile başka bilgisayarlar ve makineler de kullanıcıdır.
  - Katmanlı şekil: en içte donanım, onu saran işletim sistemi (çekirdek), etrafında sistem ve uygulama programları, en dışta kullanıcılar.
- İşletim sisteminin tanımı
  - Kullanıcı bakışı: kolay kullanım ve iyi performans (tıklayınca hemen cevap alma).
  - Sistem bakışı: işletim sistemi bir **kaynak yöneticisi** (resource allocator) ve bir **kontrol programıdır**; kaynak çakışmalarını çözer, hatalı (improper) kullanımı engeller.
  - En temel iki kaynak işlemci ve bellektir; bu yüzden ders kitaplarında önce süreç ve işlemci yönetimi, sonra bellek yönetimi gelir.
  - "Everything a vendor ships when you order an operating system" kaba bir tanımdır; daha dar tanım: bilgisayar açık olduğu sürece hep çalışan program, yani **kernel (çekirdek)** (ekrandan, 00:25:00).
- Firmware, bootstrap, BIOS ve bootloader
  - Firmware: donanımın içine (ROM, EPROM, flash) gömülü yazılımdır; "donanımla gelen her yazılım" firmware değildir.
  - Bootstrap: açılışta işlemciye ne çalıştıracağını ve nereden (disk, USB, CD, ağ) yükleyeceğini gösteren, işletim sistemini yükleyen ilk kod parçası; BIOS'un içinde yer alır.
  - Bootloader: BIOS ile işletim sistemi arasına giren, menü sunabilen, daha esnek yükleyici; en basit hali bootstrap ile aynıdır.
- Bilgisayar sistemi organizasyonu (ekrandan, 00:40:00)
  - CPU, disk denetleyicisi, USB denetleyicisi ve grafik bağdaştırıcısı ortak bir veri yolu üzerinden paylaşılan belleğe bağlıdır; hepsi bellek çevrimleri için yarışır.
  - Denetleyici (controller) kendi işlemcisi ve belleği ile "akıllı" olmalıdır; yoksa G/Ç işlerini işlemci yürütür ve işlemcinin zamanı boşa gider.
  - Tek adres yolu ve tek veri yolu olan bellek darboğaz (bottleneck) oluşturur; çözüm çok portlu bellektir (ör. dual channel).
- Bilgisayar sistemi işleyişi ve kesmeler (ekrandan, 00:45:00; 00:55:00; 01:05:00)
  - Her denetleyicinin yerel bir tamponu (local buffer) vardır; denetleyici işi bitince işlemciye **kesme (interrupt)** ile haber verir.
  - İşlemci döngüsü: fetch (getir), decode (çöz), execute (çalıştır).
  - G/Ç bitişini anlamanın iki yolu: durum yazmacını sürekli yoklamak (**polling**) ya da kesme.
  - Kesme oluşunca işlemci kaldığı yeri saklar ve **kesme hizmet yordamına** (interrupt service routine) atlar.
  - Dış kesmeler donanımdandır; iç kesmeler yazılımdandır (`int 21h`, sıfıra bölme, dizi sınırı dışına erişim). Yazılımdan gelen kesmelere **trap** ya da **exception** denir.
  - Kesme kaynağı ya denetleyiciler tek tek yoklanarak (polling) ya da **vektörlü kesme** sistemiyle bulunur.
  - "An operating system is interrupt driven": işletim sistemi yalnız kesme ile devreye girer.
- Kesme zaman çizelgesi (ekrandan, 01:10:00)
  - Transfer bitişi ile işlemcinin kesmeyi algılaması arasındaki süre **kesme gecikmesi** (interrupt latency); kısa olmalıdır.
  - Kesme hizmet yordamı da kısa olmalıdır; uzarsa normal akış yavaşlar. Kesmeler sistemi deterministik olmaktan çıkarır, bu gerçek zamanlı sistemlerde önemlidir.
- Depolama yapısı
  - Birincil depolama (ana bellek): işlemcinin doğrudan eriştiği, rastgele erişimli (random access), uçucu (volatile) bellek.
  - İkincil depolama: işlemcinin denetleyici üzerinden eriştiği, büyük kapasiteli, uçucu olmayan (non-volatile) birimler; manyetik sabit disk (track ve sektörler) ve SSD.
  - Önbellek (cache) yavaş ama ucuz ve büyük bir birimin önüne konan hızlı ve küçük bellektir.
  - Aygıt sürücüsü (device driver), genel G/Ç işlemleri ile denetleyiciye özgü erişim arasındaki boşluğu doldurur.
- Depolama hiyerarşisi (ekrandan, 01:35:00)
  - Yukarıdan aşağı: registers, cache, main memory, solid-state disk, hard disk, optical disk, magnetic tapes. Aşağı indikçe kapasite artar, hız düşer, erişim kısıtları artar.
  - Optik diskte tek spiral iz, manyetik teypte sıralı erişim ve tape mark vardır.
- Doğrudan bellek erişimi, DMA (ekrandan, 01:40:00)
  - Denetleyicinin yerel tamponu ile ana bellek arasında işlemci müdahalesi olmadan blok aktarımı yapılır; bayt başına değil blok başına bir kesme oluşur.
  - CPU ile DMA aynı anda belleğe erişmek isterse sıralı erişirler; CPU'nun önceliği yüksektir.
  - Von Neumann mimarisinde komut ve veri aynı bellekte, Harvard mimarisinde ayrı bellektedir.
- Çok işlemcili sistemler (ekrandan, 01:45:00; 01:50:00)
  - Paralel ya da sıkı bağlı (tightly coupled) sistemler: aynı belleği, adres ve veri yolunu paylaşır.
  - Avantajlar: artan iş çıkarma hızı (throughput), ölçek ekonomisi, artan güvenilirlik.
  - İşlemci sayısını iki katına çıkarmak performansı iki katına çıkarmaz; belirleyici olan işin seri kısmıdır.
  - Asimetrik çok işlemcilik (her işlemciye özel görev) ve simetrik çok işlemcilik (SMP, bütün işlemciler eşdeğer).
  - Çok çekirdekli (multicore) tasarım: çekirdekler aynı paket içindedir, kısa bağlantılar hız kazandırır.
  - Önbellek tutarlılığı: süreç başka çekirdeğe taşınınca eski çekirdeğin önbelleğindeki veri sorgulanır (snoopy cache); çekirdekler L1/L2/L3 önbellekleriyle gruplanır.
- Kümelenmiş sistemler (ekrandan, 02:05:00)
  - Gevşek bağlı (loosely coupled) bağımsız sistemler; ortak depolama için storage-area network (SAN).
  - Yüksek erişilebilirlik (HA); asimetrik kümeleme (hot standby) ve simetrik kümeleme.
  - Yüksek başarımlı hesaplama (HPC) için paralelleştirme; çatışmaları önlemek için distributed lock manager (DLM).
- İşletim sistemi yapısı (ekrandan, 02:30:00)
  - Toplu iş (batch) ve çoklu programlama: operatör işleri (job) sıraya koyar; job scheduling.
  - Zaman paylaşımı (multitasking): etkileşimli kullanım, yanıt süresi, süreç kavramı, CPU scheduling, swapping, sanal bellek.
- İşletim sistemi işlemleri ve ikili kip (ekrandan, 02:35:00; 02:40:00)
  - Kip biti (mode bit) donanım tarafından sağlanır: 0 çekirdek kipi (kernel mode), 1 kullanıcı kipi (user mode).
  - Ayrıcalıklı (privileged) komutlar yalnız çekirdek kipinde çalışır; kullanıcı kipinde denenirse kesme oluşur ("illegal instruction").
  - Sistem çağrısı trap ile kipi 0 yapar, dönüşte kip 1 olur.
- İşletim sisteminin yönetim alanları
  - Süreç yönetimi (ekrandan, 02:45:00): program pasif, süreç aktif varlıktır; tek iş parçacıklı süreçte bir program sayacı, çok iş parçacıklı süreçte iş parçacığı başına bir program sayacı vardır.
  - Bellek yönetimi (ekrandan, 02:50:00): belleğin hangi kısmının kimde olduğu, hangi sürecin belleğe girip çıkacağı, tahsis ve geri alma.
  - Depolama yönetimi: dosya sistemi, yığın depolama (mass storage), yedek ve arşiv, hiyerarşik depolama yönetimi.
  - Depolama düzeylerinin başarımı (ekrandan, 02:55:00): register'ları derleyici, önbelleği donanım, ana bellek ve aşağısını işletim sistemi yönetir.
  - G/Ç alt sistemi (ekrandan, 03:00:00): genel aygıt sürücüsü arayüzü ve donanıma özgü sürücüler.
  - Koruma ve güvenlik: kimlik doğrulama, yetkilendirme, kullanıcı ve grup kimlikleri, CIA üçlüsü, ayrıcalık yükseltme.
- Çekirdek veri yapıları (ekrandan, 03:05:00)
  - Tek bağlı, çift bağlı ve dairesel bağlı listeler; süreç denetim blokları (PCB) bağlı listede tutulabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dört bileşenli katmanlı şekil
  - Hoca bu şeklin akılda tutulmasını istedi: donanım, işletim sistemi, sistem/uygulama programları, kullanıcılar.
- İşletim sistemi kesme güdümlüdür
  - Kesme olmadan işletim sistemi çalışamaz; polling ile çalışsaydı işlemciyi yalnız işletim sistemi kullanırdı. İşletim sistemi yalnız ihtiyaç olduğunda, kesme ile devreye girer.
- İşletim sistemi atlatılamaz
  - Dosya, ağ, klavye ve ekran erişimi gibi bütün kaynak erişimleri sistem çağrısıyla işletim sistemi üzerinden yapılır. `printf` ya da Python `print` sonunda `write` sistem çağrısını tetikler.
- Denetleyicilerin "aklı" ve DMA
  - Denetleyicinin kendi işlemcisi ve belleği, çok portlu bellek ve DMA birlikte anlam kazanır; DMA modern sistemlerde başarımı belirleyen ölçütlerden biridir.
- Program pasif, süreç aktif varlıktır
  - "Program is a passive entity, process is an active entity" tanımının unutulmaması istendi.
- Register yönetimi derleyicinindir
  - Register'ların verimli kullanımı derleyicinin ürettiği koda bağlıdır; hoca bu yüzden derleyici geliştirmenin işletim sistemi geliştirmekten de kritik olduğunu söyledi.
- Ayrıcalıklı komutlar ve kip biti
  - Kesme oluşunca donanım kip bitini çekirdek kipine çeker; işletim sistemi kontrolü kullanıcı programına verirken kullanıcı kipine çevirir.

## Kısa Tekrar Notları

- İşletim sistemi = kaynak yöneticisi + kontrol programı; çekirdek her zaman çalışan programdır.
- Firmware donanıma gömülü yazılımdır; bootstrap işletim sistemini yükler; bootloader menü sunabilen daha esnek yükleyicidir.
- İşlemci döngüsü: fetch, decode, execute; her döngü arasında kesme hattına bakılır.
- Polling: durum bitini döngüde yoklamak; kesme: denetleyicinin işlemciye sinyal göndermesi.
- Trap/exception = yazılımın ürettiği kesme (sistem çağrısı, sıfıra bölme, sınır dışı erişim).
- Kesme kaynağı polling ya da vektörlü kesme sistemiyle bulunur.
- Kesme gecikmesi ve kesme hizmet yordamının süresi kısa olmalıdır.
- Birincil depolama: rastgele erişimli ve uçucu; ikincil depolama: büyük ve uçucu olmayan.
- Depolama hiyerarşisinde aşağı indikçe kapasite artar, hız düşer.
- DMA: denetleyici tamponu ile bellek arasında işlemcisiz blok aktarımı, blok başına bir kesme.
- Sıkı bağlı (çok işlemcili) ve gevşek bağlı (küme) sistemler; ASMP ve SMP; asimetrik ve simetrik kümeleme.
- Snoopy cache ve cache coherency: çekirdekler arası önbellek tutarlılığı.
- Çoklu programlama (batch, job scheduling) ve zaman paylaşımı (süreç, CPU scheduling, swapping, sanal bellek).
- Kip biti 0 = çekirdek, 1 = kullanıcı; ayrıcalıklı komut kullanıcı kipinde kesmeye yol açar.
- Register: derleyici; cache: donanım; ana bellek ve aşağısı: işletim sistemi yönetir.

## Detaylı Açıklamalar

- Denetleyici neden akıllı olmalı?
  - İşlemci bir diske yazarken denetleyicinin işlemcisi ve belleği yoksa, işlemci denetleyicinin kontrol yazmaçlarını (8086'daki `in` ve `out` komutları gibi) kendisi kullanır ve aktarımın bitip bitmediğini kendisi izler. Bu durumda işlemcinin zamanı yalnız diske yazmakla geçer ve aynı anda binlerce programı çalıştırma hedefiyle çelişir. Denetleyicilerin kendi işlemcisi ve belleği olunca ve sayıları arttıkça fiziksel olarak aynı anda daha çok iş yapılabilir. Fakat bütün birimler tek belleğe bağlıdır; bellek tek adres ve tek veri yoluna sahipse bir anda yalnız bir adrese erişilebilir ve asıl darboğaz burada oluşur. Çok portlu bellek (dual channel gibi) bunu hafifletir, maliyeti de artırır.
- Kesmenin günlük hayattaki benzetmesi
  - Kitap okurken kapı zili çalar. Okumak, harfleri ve kelimeleri sırayla anlamlandırmak gibidir (fetch, decode, execute). Zil çalınca kaldığınız yere ayıraç koyarsınız, kapıya bakarsınız, sonra kaldığınız yerden devam edersiniz. İşlemci de kesme hattının seviyesi sıfırdan bire geçince kaldığı yeri saklar, mimarisinde tanımlı adresteki kesme hizmet yordamına gider, iş bitince kaldığı yerden devam eder.
- Hazırda bekletme (hibernate) ve kapatma
  - Shutdown işletim sisteminin mantıksal kapanmasıdır; power off donanımın elektriğinin kesilmesidir. Standby'da sistem en düşük seviyede çalışmaya devam eder. Hibernate'te belleğin birebir kopyası ve işlemcinin iç durumu (yazmaçlar) diske yazılır, diske hibernate ile kapandığı bilgisi konur ve elektrik kesilir. Açılışta bu bilgi görülür, bellek ve işlemci durumu diskten geri alınır ve kaldığı yerden devam edilir. Hoca, eski sistemlerdeki swapping kavramını buna benzetti.
- DMA işleyişi
  - İşlemci aygıt denetleyicisini ("bellekteki şu bölgedeki veriyi diskin şu iz ve sektörüne yaz" diye) ve DMA denetleyicisini programlar, sonra aradan çekilir. Aygıt denetleyicisi her donanım sinyalinde DMA denetleyicisinden veri ister; DMA bellekten okuyup denetleyiciye aktarır. Aralarında el sıkışma (handshake) vardır; ters yönde de çalışır. Dual channel bellekte bir kanal sanki işlemciye ayrılmış gibi, diğer kanal DMA üzerinden aygıt denetleyicileri arasında paylaşılır.
- Önbellek tutarlılığı ve çekirdek grupları
  - Bir program parçası core 0'da çalışırken verileri core 0'ın önbelleğinde birikir. G/Ç beklerken core 0 başka işe geçerse program core 1'de devam edebilir. Core 0'daki değişiklik belleğe yansımamışsa bellekten gelen kopya eski olur; bu yüzden core 1, core 0'ın önbellek denetimine "bu veri sende var mı" diye sorar (snoopy cache). Çekirdek sayısı arttıkça bu sorgulama (broadcast) pahalılaşır; çekirdekler ortak önbellekli gruplara ayrılır (L1, L2, L3, hatta L4). Bir süreci grup içinde taşımak ucuz, gruplar arasında taşımak pahalıdır. Bu gruplama yalnız bir üreticiye özgü değildir.
- Fiziksel ve mantıksal çekirdek
  - Fiziksel çekirdek gerçekten vardır. Mantıksal çekirdek, fiziksel çekirdeğin zamanının parçalara bölünüp farklı program parçalarına paylaştırılmasıyla oluşan yapıdır; hyper-threading bu paylaşımı donanımda destekler.
- Çoklu programlamadan zaman paylaşımına
  - İlk sistemlerde donanım çok pahalı olduğu için kullanıcı ile sistem arasına operatör konuldu. Kullanıcı programını ve girdisini birlikte (batch) verir; operatör işleri sıraya koyar (job scheduling) ve birinden diğerine geçer (çoklu programlama). Bellekte örneğin dört iş bulunur; biri bitince diğerine geçilir, boşalan yere yeni iş yüklenir. Sonra operatör aradan çıkarıldı ve kullanıcılar terminalden etkileşimli bağlandı. Program daha küçük parçalara (task) bölündü; bu parçaları yönetmek için süreç kavramı, işlemci zamanını paylaştırmak için CPU scheduling, belleği boşaltmak için swapping, olmayan belleği varmış gibi göstermek için sanal bellek doğdu.
- Kip bitinin çalışması
  - İşlemci açıldığında kip biti bütün komutlara izin verir, çünkü bootstrap ile yüklenen programın işletim sistemi olduğu kabul edilir. İşletim sistemi kullanıcı programını çalıştırmadan önce biti ters çevirir. Kullanıcı programı ayrıcalıklı bir komut (ör. `in`/`out`, sayfa tablosunun okuma/yazma/çalıştırma bitlerini ayarlayan komut) çalıştırmaya kalkarsa kesme oluşur ve işletim sistemi "illegal instruction" hatası verir. Kesme anında donanım biti yine çekirdek kipine çeker, çünkü kesmeye cevap veren kod işletim sistemidir. DOS ikili kipi desteklemediği için orada `in`/`out` serbestçe kullanılabiliyordu.
- Aygıt sürücüsünün iki yüzü
  - İşletim sistemi `open`, `close`, `read`, `write`, `flush` gibi genel servisleri bir kez yazar; cihaza özgü kısmı sürücü doldurur. Sürücünün "kuzeye bakan" yüzü genel aygıt sürücüsü arayüzü üzerinden işletim sistemine hizmet verir, "güneye bakan" yüzü denetleyicinin yazmaçlarıyla konuşur. Sürücüler donanıma özgüdür.
- Bağlı listenin çekirdekteki kullanımı
  - Her süreç için bir süreç denetim bloğu (PCB) tutulur. Bunlar dizide tutulursa süreç çıktığında boşluk kalır ve dizinin yeniden boyutlandırılması gerekir; bağlı listede ise sona ekleme ya da araya ekleme hızlı ve kolaydır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
