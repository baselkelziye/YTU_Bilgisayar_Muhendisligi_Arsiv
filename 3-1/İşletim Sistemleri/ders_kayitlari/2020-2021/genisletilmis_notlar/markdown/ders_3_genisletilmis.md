# Ders 3 Genişletilmiş Notu: Bilgisayar Sistemi Organizasyonu, Kesmeler, Depolama Hiyerarşisi ve İşletim Sistemi İşlemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bilgisayar sisteminin dört bileşeni
- 2. İşletim sistemi nedir: kontrol programı ve kaynak yöneticisi
- 3. Çekirdek, firmware, bootstrap ve bootloader
- 4. Bilgisayar sistemi organizasyonu
- 5. Bilgisayar sisteminin işleyişi ve kesmeler
- 6. Depolama yapısı ve depolama hiyerarşisi
- 7. Doğrudan bellek erişimi (DMA)
- 8. Çok işlemcili ve çok çekirdekli sistemler
- 9. Kümelenmiş sistemler
- 10. İşletim sistemi yapısı: çoklu programlama ve zaman paylaşımı
- 11. İşletim sistemi işlemleri: ikili kip ve ayrıcalıklı komutlar
- 12. Süreç, bellek ve depolama yönetimi
- 13. G/Ç alt sistemi, koruma ve güvenlik
- 14. Çekirdek veri yapıları
- Örnek Sorular

## 1. Bilgisayar sisteminin dört bileşeni

Ders, bir önceki derste kalınan slayttan, Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" (9. baskı) kitabının birinci bölüm slaytlarıyla devam eder. Bu derste iki öğretim üyesi birlikte anlatır; anlatım yer yer birinden diğerine geçer.

Hangi bilgisayar sistemi olursa olsun (sunucu, cep telefonu, tablet, masaüstü bilgisayar), onu bizim için anlamlı kılan dört ana bileşen vardır (ekrandan, 00:15:00):

- **Donanım (hardware):** temel hesaplama kaynaklarını sağlar: CPU, bellek, G/Ç cihazları. Ekran, klavye ve ağ haberleşmesini sağlayan ağ arayüz kartı da donanımın parçasıdır.
- **İşletim sistemi:** "Controls and coordinates use of hardware among various applications and users." Hoca bu kısa tanımda iki unsurun altını çizdi: **kontrol** ve **koordinasyon**. Var olan donanım kontrol edilir ve birden fazla uygulama ve kullanıcı arasında paylaştırılarak etkin kullanılır. Bu yüzden işletim sistemi donanımın üstündeki en kritik yazılım parçasıdır; kendisi de bir yazılımdır.
- **Uygulama programları:** sistem kaynaklarının kullanıcıların hesaplama problemlerini çözmek için nasıl kullanılacağını tanımlar: kelime işlemciler, derleyiciler, web tarayıcıları, veritabanı sistemleri, oyunlar.
- **Kullanıcılar:** insanlar, makineler ve başka bilgisayarlar.

Uygulama programlarının bir kısmı sistemin daha rahat ve daha performanslı çalışması için geliştirilmiştir; bunlara **sistem programı** denir. Veritabanı yöneticisi, yedekleme yöneticisi ve belirli zamanlarda işleri çalıştıran zamanlayıcı sistem programlarına örnektir. Kelime işlemci, sunum programı ya da geliştirme ortamının editörü ise uygulama programıdır.

**Soru:** Zamanlanmış işleri çalıştıran program Windows'taki görev zamanlayıcı mıdır? **Cevap:** Evet; Windows'ta görev zamanlayıcı, Linux'ta cron bu işi yapar, başka işletim sistemlerinde başka bir araç vardır. Ayırt edici nokta programın sistemin kontrolü ya da yönetimiyle ilgili bir işlevi olup olmadığıdır. Görev zamanlayıcı sistem için kritik olan diğer işleri çalıştırır; sunum programının böyle bir misyonu yoktur, o yalnız kullanıcıya yönelik bir uygulamadır.

Kullanıcılar çok yakın zamana kadar yalnız "etten kemikten" insanlardı. Artık makineden makineye (machine-to-machine), uçtan uca (end-to-end) iletişim, IoT, ondan önce sensör ağları ve dağıtık hesaplama (distributed computing) hayatımızda. Bunların özü yazılımların yazılımlarla konuşmasıdır, ama her yazılımın çalıştığı bir donanım vardır: bu, durum bilgisini üreticisine aktaran bir beyaz eşyanın içindeki küçük gömülü donanım da olabilir, bir işi parçalara bölüp farklı yerlerde çalıştıran büyük bir dağıtık sistem de. Bu yüzden kullanıcılar arasına makineler ve başka bilgisayar sistemleri de girer; bunlar işletim sistemi seviyesinde ya da üzerinde çalışan uygulamalar üzerinden birbirleriyle konuşabilir.

Hocanın aklın bir kenarına yazılmasını istediği şekil katmanlı bir yapıdır:

```text
en içte   : bilgisayar donanımı (computer hardware)
onu saran : işletim sistemi (çekirdek, kernel)
etrafında : sistem ve uygulama programları (compiler, assembler, text editor, database system ...)
en dışta  : kullanıcılar
```

## 2. İşletim sistemi nedir: kontrol programı ve kaynak yöneticisi

İşletim sisteminin görevini farklı bakış açılarından tanımlayabiliriz. Çemberin en dışındaki son kullanıcı her zaman **kolay kullanım** ve **iyi performans** ister. Slaytta kullanıcının kaynak kullanımını umursamadığı ("don't care about resource utilization") yazılıdır. Ama donanıma bir yatırım yapılmıştır ve o kaynakların iyi kullanılması istenir; bilinçli bir kullanıcı kaynağını etkin kullanıp kullanmadığına da bakar. Yine de temel ölçüt şudur: tıkladığımızda iki dakika mı bekliyoruz, yoksa hemen cevap mı alıyoruz?

Masaüstünde genellikle tek kullanıcıyla çalışırız, ama bir bilgisayarda tek kullanıcı olacağı diye bir şart yoktur. Sunucularda, büyük bilgisayarlarda, hatta zaman zaman kendi dizüstü bilgisayarımızda birden fazla kullanıcı görürüz. İşletim sistemi her kullanıcının beklentisine cevap vermek zorundadır; birinin işleri tıkır tıkır çalışırken diğerini bekletmek kabul edilebilir değildir.

Bu açıdan işletim sistemi temelde bir **kontrol programıdır**: bilgisayar sisteminin düzgün kullanılmasını sağlar, hatalı (improper) kullanımı engeller. Bir uygulama kullanıcısının işletim sisteminin açılış (boot) kısmını değiştirmesi hatalı kullanıma bir örnektir.

Diğer açıdan işletim sistemi bir **kaynak yöneticisidir** (resource allocator). En birinci kaynak işlemcidir: programın çalışan hali olan bir sürecin ilerleyip sonuç üretebilmesi için işlemciyi kullanabilmesi gerekir. İkinci temel kaynak bellektir. Bu yüzden hangi işletim sistemi kitabını açarsanız açın önce süreç ve işlemci yönetimini, ardından bellek yönetimini görürsünüz. Birden fazla kullanıcı ya da tek kullanıcının birden fazla süreci varsa bu süreçlerin istekleri mutlaka çakışır; bu çakışmanın yönetimi tamamen işletim sisteminin işidir. En kısa tanımıyla işletim sistemi bir kaynak yöneticisi ve bir kontrol programıdır.

İlk işletim sistemlerinde "kontrol programı" terimi çok kullanılıyordu. Mikroişlemciler için bile CP/M (Control Program for Microprocessors) adlı bir işletim sistemi tanımlandı. Kontrol etmek, koordine etmek, kaynakları tahsis etmek ve zamanı gelince geri almak işletim sisteminin özüdür.

### 2.1 Tarihsel bakış: donanım pahalı, yazılım bedava

Başlangıçta bir donanımın çalışabilmesi için üzerinde işletim sistemi olması gerekiyordu. Donanım üreticileri donanımı çalışır hale getirecek her türlü yazılımı donanımla birlikte paketleyip gönderiyor, kurulumunu da ücretsiz yapıyordu, çünkü donanım çok yüksek fiyata satılmıştı. O dönemde donanım inanılmaz pahalı, yazılım neredeyse bedavaydı; günümüzde durum tam tersidir.

Slayttaki "Everything a vendor ships when you order an operating system" ifadesi bu dönemden gelir: donanımla birlikte gelen her şey işletim sistemi kabul ediliyordu (ekrandan, 00:25:00). Ama bizim odaklandığımız işletim sistemi, şekilde donanımı çevreleyen yazılım parçasıdır. Bunun fazlası da azı da vardır: belleği ya da işlemciyi daha iyi kullanmak için bazı bileşenler dışarıda bırakılabilir, bazıları eklenebilir ve buna göre mimari değişir (ilerleyen derslerde mikroçekirdek gibi yapılar konuşulacak).

## 3. Çekirdek, firmware, bootstrap ve bootloader

Donanım açık olduğu sürece, yani elektriği olup işlemci komut çalıştırabildiği ve belleğe erişebildiği sürece aktif olan, başka programların çalışmasına imkân veren ve donanımı çevrelediği için en temelde yaşayan program parçasına **çekirdek (kernel)** denir. Slayttaki ifadeyle "The one program running at all times on the computer is the kernel." Bunun dışındaki her şey ya bir sistem programıdır (işletim sistemiyle gelir) ya da bir uygulama programıdır (ekrandan, 00:25:00).

**Soru:** Donanımla gelen yazılıma firmware denmiyor mu? **Cevap:** Donanımın içine gömülü olan yazılıma firmware denir. Bir yazılım EPROM'a, flash belleğe ya da işlemcinin üzerindeki ROM'a (o dönem için değiştirilemez biçimde) kodlanmışsa buna firmware denir; BIOS buna örnektir. Zamanla bunlar da güncellenebilir hale geldi; yeni cihazları desteklemek ya da hataları düzeltmek için BIOS güncellemesi yapılır, yani firmware kavramı esnetildi. Bugün bir telefonla gelen Android sürümüne de firmware dendiği görülür; hocaya göre bu teknik olarak yanlıştır, çünkü firmware çok daha alt seviyede bir yazılımdır. 1960'larda bir donanımın "çalışabilmesi" iki LED yakmak değil, kullanıcıdan girdi alıp (delikli kartlar) çalıştırmak ve sonucu çıktı ortamına (çoğu zaman ekran yok, daktilo gibi basan satır yazıcısına) dökebilmek demekti. Kısacası "donanımla gelen yazılım" firmware değildir; "donanımın içine gömülü yazılım" firmware'dir.

### 3.1 Bootstrap benzetmesi

Evden çıkarken ayakkabı giyer, bağcıklarını bağlarız; bağcıklara İngilizcede strap denir, onları bağlamak "bootstrap"tır. Bu benzetme bilgisayarın açılışına taşınmıştır. Donanım aktif hale gelince işlemciye ne çalıştıracağını ve bunu hangi ortamdan (disket, USB, CD, sabit disk, ağ) alacağını göstermek gerekir. Oradan yüklenen program kontrol edeceği ve paylaştıracağı kaynakları ilklendirir. Donanımın içinde gömülü olan ve açılış anında asıl çalışması gereken programı (ki bunun işletim sistemi olduğunu kabul ediyoruz) çalıştıran program parçasına firmware denir.

Güncel bir örnek: bir Atmel mikrodenetleyicisinin kendi donanım programlama arayüzü vardır; kodunuzu (Assembly ya da C) kurallara uygun yazıp doğrudan bu arayüzden yükleyebilirsiniz. Bir Arduino kartında ise programı USB/seri bağlantı üzerinden yüklersiniz, çünkü üzerinde çok küçük de olsa bir firmware ve Arduino'nun çalışma zamanı (runtime) çalışır. 1960'larda ya da 1970'lerde olsaydık bu minimalist çalışma zamanı bir işletim sistemi sayılırdı: seri porttan program yüklemeye, `delay` ile gecikme yapmaya, portlara pin seviyesinde değil `digitalWrite`/`digitalRead` gibi bir üst seviyeden erişmeye izin verir. Terimlerin kapsamı zamanla değişir, ama hep aynı başlangıç noktasına referans verilir.

**Soru:** Tak-kullan cihazlardaki sürücüler (driver) firmware olur mu? **Cevap:** Önce bir kavram karışıklığı düzeltildi: sürücü işletim sistemi tarafında olur. Sürücü, işletim sisteminin bir donanım bileşenini kullanabilmesi için yapması gerekenlerin tanımlandığı yerdir. Tak-kullan cihazların hepsi aynı mantıkla çalışmaz: üzerinde firmware olan da vardır, kendi bağımsız işletim sistemine sahip olan da; genel bir cevap vermek kolay değildir.

**Soru:** Bootstrap BIOS ile bağlantılı mı? **Cevap:** Bootstrap, BIOS'un içindeki bir kod parçasıdır. İşlemci açıldığında çevre birimlerine nasıl erişeceğini bilmez; çevre birimlerinin denetleyicilerine ulaşıp onlara yazabilmesi, onlardan okuyabilmesi için arada bir programın çalışması gerekir. Bu program işletim sistemi yükleninceye, yani bootstrap tamamlanıncaya kadar çalışır. BIOS (Basic Input Output System) CD, sabit disk, ağ kartı, SCSI denetleyicisi gibi bütün çevre birimlerine işlemcinin erişmesini sağlayan parçaları içerir. Bunları kullanarak işlemci, nasıl ayarlandıysa ilgili ortamdan (sabit diskin belirli bir sektörü, bir ağ adresi ya da takılı USB) işletim sistemini yükler; sonra kontrol işletim sistemine geçer.

**Soru:** Bootstrap ile bootloader aynı mı? **Cevap:** İkisi aynı yere çıkar ("boot" ayakkabıyı giymekten gelir). Fakat bootloader daha esnektir: bir kez yüklendiğinde daha fazla "akıl" ve daha fazla giriş-çıkış imkânı vardır, ek cihazlardan bir şeyler yükleyebilir, hatta ekrana bir menü çıkarıp "şuradan mı yüklemek istersin, bu işletim sistemini mi" diye sorabilir. BIOS ile işletim sistemi arasına giren bu yapı, BIOS'a göre çok daha gelişmiştir. En basit bootloader bootstrap'e eşittir: donanımda tek işletim sistemi varsa ve hep o yükleniyorsa bootloader zaten bootstrap olmuş olur. Bunlar iç içe geçen kavramlardır.

## 4. Bilgisayar sistemi organizasyonu

Slayttaki şekil (ekrandan, 00:40:00) bir bilgisayar sisteminin en temel halini gösterir. Metin halinde:

```text
disks (2 adet) ---- disk controller
mouse, keyboard, printer ---- USB controller
monitor ---- graphics adapter

CPU, disk controller, USB controller, graphics adapter
        |  ortak veri yolu (bus)
      memory
```

Slayttaki maddeler: bir ya da daha fazla CPU ve aygıt denetleyicileri, paylaşılan belleğe erişim sağlayan ortak bir veri yolu ile bağlanır; CPU'lar ve aygıtlar eşzamanlı çalışır ve bellek çevrimleri (memory cycles) için yarışır.

Bu temel yapı küçültülebilir de büyütülebilir de. Günümüzde bazı işlemcilerin üzerinde disk denetleyicisi (SATA arayüzü), USB denetleyicisi ve grafik denetleyicisi yerleşiktir; ayrı denetleyiciler aynı entegrenin üzerindedir. Bu maliyeti düşürür ama başarımı da düşürür. Çünkü denetleyicinin kendine ait bir "aklı" olmalıdır; bilgisayar açısından akıl, işlemci ve bellek demektir. Bunlar olduğunda denetleyici kendi üzerinde bağımsız kod çalıştırabilir ve aynı anda farklı işlerin yürümesinin önü açılır.

Ters yönde de gidilebilir: şekilde iki disk tek bir disk denetleyicisine bağlıdır; her diske ayrı denetleyici konursa başarım artar. USB'ye bağlı fare, klavye ve yazıcı her biri ayrı bir USB denetleyicisiyle kontrol edilebilir. Mühendislik hayatında karşılaşılacak sistemler bu temel konfigürasyonun küçültülmüş (downsize) ya da büyütülmüş (upsize) halleridir.

### 4.1 Denetleyici neden kendi işlemcisine ve belleğine sahip olmalı?

İşlemci disklerden birine yazmak istesin. Denetleyicinin kendi işlemcisi ve belleği yoksa, işlemci denetleyicinin kontrol yazmaçlarını kullanarak komutlar çalıştırmalı, diskteki ilgili sektöre erişimi sağlamalı, bilgiyi aktarmalı ve düzgün aktarıldığından emin olmalıdır. Assembly derslerinde görülen 8086'nın `in` ve `out` komutları tam olarak budur: işlemci denetleyicideki yazmaçlara kendisi erişir. Kötülüğü şudur: diske yazma sürerken işlemin devam edip etmediğini, kesintiye uğrayıp uğramadığını işlemci kendisi izlemek zorunda kalır ve zamanı yalnız diske yazmakla geçer. Çok para yatırılmış, aynı anda binlerce kullanıcıya ve uygulamaya hizmet etmesi beklenen bir sistemle bu durum tamamen çelişir. Bunun için denetleyicilerin her birinin bağımsız işlemcisi ve belleği olmalıdır; bunlar sayıca ne kadar fazlaysa fiziksel olarak aynı anda o kadar çok iş yapılabilir.

Şekildeki iki disk tek denetleyiciye bağlı olduğu için denetleyicinin işlem gücü iki disk arasında paylaşılır. USB denetleyicisi üç cihazı kontrol eder, ama bu cihazlar (fare, klavye, yazıcı) yavaştır. Artık USB disk gibi daha hızlı cihazlar için de kullanıldığından USB denetleyicilerinin de işlemcisi, belleği olmalı ve sayıları artırılmalıdır.

### 4.2 Bellek darboğazı ve çok portlu bellek

Bütün donanım parçaları (CPU, disk denetleyicisi, USB denetleyicisi, grafik bağdaştırıcısı) belleğe bağlıdır. Belleğin normalde bir veri yolu (data bus) ve bir adres yolu (address bus) vardır: veri yolu yazılacak ya da okunacak veriyi, adres yolu erişilecek adresi taşır. Tek adres ve tek veri yolu varsa herhangi bir anda fiziksel olarak yalnız bir adrese okunabilir ya da yazılabilir. Denetleyici sayısını artırdık, onlara akıl verdik, hatta birden fazla CPU koyduk; ama tek bellek tek yol üzerinden erişiliyorsa asıl darboğaz (bottleneck) burada oluşur.

Sistemin başarımını ve maliyetini belirleyen unsurlardan biri, belleğe fiziksel olarak eşzamanlı erişime izin veren bir donanım yapısının olup olmadığıdır. Buna **çok portlu bellek** (multi-port memory) denir: aynı adrese yazılmadığı sürece eşzamanlı iki, üç, dört (genelde ikinin kuvvetleri tercih edilir) erişime izin verir. Anakartlarda belleğin iki yuvaya birden takıldığı "dual channel" yapı buna örnektir: bellek aynı anda iki farklı cihazın okuma ya da yazma yapmasına imkân tanır. Fiyatı buna göre artar; teknolojiler yaygınlaştıkça ucuzlar.

## 5. Bilgisayar sisteminin işleyişi ve kesmeler

Bir önceki slaytın özeti şu maddelerdir (ekrandan, 00:45:00):

- I/O devices and the CPU can execute concurrently.
- Each device controller is in charge of a particular device type.
- Each device controller has a local buffer.
- CPU moves data from/to main memory to/from local buffers.
- I/O is from the device to local buffer of controller.
- Device controller informs CPU that it has finished its operation by causing an interrupt.

Yerel tamponun (local buffer) şart olmasının sebebi önceki bölümdedir. Bir disk, yazıcı ya da fare doğrudan ana belleğe erişmek isteseydi belki bekleyecekti. Bu beklemeyi önlemenin en kolay yolu denetleyicinin içine bellek koymak ve bir kısmını tampon olarak kullanmaktır; aktarılacak veri tampona alınır, oradan cihaza ya da cihazdan oraya, oradan da belleğe gider. "CPU moves data" maddesi şimdilik bir kısıttır; biraz ileride bellek ile denetleyici tamponu arasındaki aktarımın işlemci araya girmeden yapılabildiği donanım tasarımına (DMA) geçilecek.

### 5.1 İşlemci döngüsü ve kesme kavramı

Kesme (interrupt), var olan bir akışın kesintiye uğramasıdır. İşlemci açıldığı andan itibaren basit bir şey yapar: tasarımıyla belirlenmiş bir adresten başlayarak komutu bellekten okur, ne olduğunu anlar, çalıştırır ve sonraki komutun adresini belirler; elektriği olduğu sürece bunu sonsuza kadar tekrarlar. Bu üç aşama:

- **fetch:** komutun bellekten okunması,
- **decode:** komutun anlamlandırılması,
- **execute:** komutun çalıştırılması.

Bir G/Ç işlemini işlemcinin kendisi başlatır. İşlemin bittiğini anlamanın iki temel yolu vardır. G/Ç denetleyicisinin bir **durum yazmacı** (status register) vardır; içindeki bir bit işlem başladığında 0'dır, bittiğinde 1 olur. İkinci bir durum yazmacında işlemin başarıyla mı yoksa hatayla mı bittiği bilgisi bulunur. İşlemci G/Ç'yi başlattıktan sonra bu bitin 0'dan 1'e dönmesini bir döngüde bekleyebilir (bunu Assembly'de ya da C'de kodlayabilirsiniz). Bu sürekli kontrol etme işine **polling** denir. Kötülüğü, işlemcinin G/Ç bitene kadar başka hiçbir şey yapamamasıdır; denetleyici koymanın ve sayılarını artırmanın anlamı kalmaz.

Çözüm **kesmedir**. Durum yazmacındaki bit 0'dan 1'e döndüğünde denetleyici, donanım seviyesinde işlemciye giden bir girdi hattını da 0'dan 1'e çeker (TTL ya da CMOS lojik seviyesi değişir). Bu seviye değişimi işlemcinin normal fetch-decode-execute döngüsünü kesintiye uğratır, çünkü normal akışta özel bir durum oluşmuştur.

### 5.2 Kapı zili benzetmesi

Dalmış bir şekilde kitap okuyorsunuz ve kapı zili çalıyor. Kitap okumak işlemcinin yaptığından çok farklı değildir: sayfalar, satırlar soldan sağa ve yukarıdan aşağıya okunur, harfler kelimelere, kelimeler cümlelere dönüşüp anlamlandırılır; yani fetch, decode, execute. Zil çalınca kapıya bakarsınız, kim olduğunu anlarsınız ve ona göre davranırsınız. Ama kitapta kaldığınız yeri unutmamak için bir ayıraç koyar, belki satırın altını çizer ya da sayfayı kıvırırsınız; döndüğünüzde baştan başlamaz, kaldığınız yerden devam edersiniz.

İşlemci de aynısını yapar. Her fetch-decode-execute üçlüsünün arasında o özel sinyalin seviyesinin 0'dan 1'e dönüp dönmediğine çok hızlıca bakar. Dönmediyse devam eder; döndüyse komut akışını değiştirir ve mimarisinde (donanım tasarımında) belirlenmiş farklı bir adrese gidip oradan komut çalıştırmaya başlar. Buna **kesme hizmet yordamı** (interrupt service routine, ISR) denir.

Bazen farklı kesmeler aynı hattın tetiklenmesiyle oluşur. O zaman işlemcinin bütün denetleyicileri tek tek kontrol etmesi gerekir: "Değişiklik bunda mı? Hayır. Bunda mı? Hayır. Bunda mı? Evet, bu fareyle ilgiliymiş." Böylece dış dünyadan gelen bir sinyalle işlemcinin normal komut döngüsü kesintiye uğratılıp başka bir noktadan devam ettirilebilir. Bu konu donanım ve mikroişlemciler derslerinde de görülür, ama işletim sistemi açısından kesme inanılmaz önemlidir.

### 5.3 Dış kesmeler, iç kesmeler, trap ve exception

Buraya kadar anlatılan kesme **dış kesmedir** (external interrupt), dışarıdan gelir. Kesme içeriden de oluşturulabilir. Assembly dersinde DOS ortamında (DOS, Disk Operating System) işletim sisteminin dikkatini çekmek için `int 21h` komutu kullanılır; 21 onaltılık sayı 33'e eşittir, yani 33 numaralı kesme etkinleştirilir. Kesme numarası, belirli bir adresten çalışmaya devam edilebilmesi içindir. Burada işlemcinin kendi komut kümesindeki bir komut kesme oluşturur ve normal akış içeriden değişir. Bunlara **iç kesme** (internal interrupt) denir.

İç kesme, kesmeye sebep olan bir komutu çalıştırarak ya da kesmeye sebep olan bir durum oluşturarak doğar:

- Bir sayıyı sıfıra bölmek: tanımsızdır, işlemci ne yapacağını bilemez ve kesme oluşturur.
- Bir dizinin ya da size ayrılmış bellek bölgesinin sınırları dışına erişmek (out of bounds).

Bunlar aslında olaylardır (event), ama kesmeyle sonuçlandıkları için teknik olarak **trap** ya da **exception** adı verilir: yazılım tarafından tetiklenen kesmeler. Demek ki hem donanımdan (dış) hem de yazılımdan (iç) kesmeler oluşur ve hepsi işlemcinin normal akışını farklı bir adresten devam ettirir.

Slayttaki maddeler (ekrandan, 00:55:00):

- Interrupt transfers control to the interrupt service routine generally, through the interrupt vector, which contains the addresses of all the service routines.
- Interrupt architecture must save the address of the interrupted instruction.
- A trap or exception is a software-generated interrupt caused either by an error or a user request.
- An operating system is interrupt driven.

### 5.4 İşletim sistemi kesme güdümlüdür

Son madde çok dolu bir cümledir: kesme mekanizması olmadan işletim sistemi çalışmaz. İşletim sistemi durup dururken "kullanıcı benden girdi mi bekliyor, servis mi bekliyor, diske G/Ç mi yapsam, belleğe şunu mu yazsam" diye sürekli kontrol edemez. Bunu polling ile yapmaya kalksa işlemciyi kullanan tek program kendisi olurdu; o zaman da bir firmware olurdu. Oysa işletim sistemi yalnız kendisine ihtiyaç duyulduğunda devreye girmelidir ve buna ihtiyaç duyulduğunu kesmeden anlar. Kesme ya donanım seviyesindeki değişikliklerden (dışarıdan) ya da `int 21h` örneğindeki gibi servis almak istediğimiz için (içeriden) oluşturulur.

> **Hocanın vurgusu:** İşletim sistemi açısından kesme çok önemlidir; işletim sisteminin devreye girmesi her zaman bir kesmeyle olur.

### 5.5 Kesme kaynağının bulunması: polling ve vektörlü kesme

Slayttaki maddeler (ekrandan, 01:05:00):

- The operating system preserves the state of the CPU by storing registers and the program counter.
- Determines which type of interrupt has occurred: polling, vectored interrupt system.
- Separate segments of code determine what action should be taken for each type of interrupt.

Kesmenin hangi denetleyiciden geldiğini, denetleyicileri tek tek yoklayıp (bir bayrak biti ya da kelimesini okuyup) bulmak da polling'dir. "Poll" kamuoyu yoklaması gibi sorgulamak demektir: git, değeri oku, kontrol et, karar ver. Eski DOS'un CD-ROM sürücüsü de böyle çalışıyordu: CD takılınca işletim sistemi bunu kendiliğinden anlamıyor, arada bir gidip bakıyor, fark ederse CD'yi bağlıyordu (mount).

**Vektörlü kesme** sisteminde ise işlemci ile aygıtlar arasında daha akıllı bir kesme denetleyicisi vardır ve işlemcinin yapısı da buna uygundur. Kesme denetleyicisi hangi kesmenin oluştuğu bilgisini doğrudan sağlar: onun durum yazmacını okumak, kesmeyi hangi çevre biriminin oluşturduğunu söyler. Yazılımdan gelen kesmeler de vektörlü sayılabilir, çünkü kesmenin türü işlemcinin mimarisinden dolayı bilinir.

### 5.6 Kesme zaman çizelgesi

Slayttaki "Interrupt Timeline" şekli (ekrandan, 01:10:00) iki sinyali zaman ekseninde gösterir:

```text
CPU       : user process executing ... (transfer done anında kısa süre "I/O interrupt processing"e iner, sonra geri döner)
I/O device: idle -> (I/O request) -> transferring -> (transfer done) -> idle -> (I/O request) -> transferring -> (transfer done) -> idle
```

İşlemcide bir kod çalışır ve G/Ç cihazından bir giriş-çıkış istenir. Cihaz bu işi yaparken sinyali alt seviyededir (transferring); iş bitince yukarı çıkar ve "transfer done" noktasında kesme oluşturur. İşlemci kesmeyi algılar, kesme hizmet yordamına gider, kesmenin neden oluştuğunu anlar ve gerekli işlemi yapar.

"Transfer done" ile işlemcinin kesmeyi algılaması arasında geçen süreye **kesme gecikmesi** (interrupt latency) denir. Ne kadar kısaysa oluşan duruma o kadar hızlı cevap verilir. İşlemcinin alt seviyeye indiği kısım, yani kesme hizmet yordamı da kısa olmalıdır, çünkü normal akış kesilmiştir; hizmet yordamında çok iş yapılırsa normal akış yavaşlar. İkisinin bir dengesi olmalıdır. Şekildeki ikinci kesmede hizmet yordamında daha fazla zaman harcanmıştır; bu, aktarımın nasıl sonuçlandığına, aktarılan bilgi miktarına ya da cihaza bağlıdır.

Kesme işleme bir sistemi deterministik, yani öngörülebilir olmaktan çıkarır. Bu yüzden gerçek zamanlı işletim sistemlerinde kesme mekanizması çok önemlidir: gerçek zamanlı bir işletim sisteminin de kesme güdümlü olması beklenir, ama oradaki kesme işleme farklı kurallara göre yapılmalıdır.

### 5.7 G/Ç yapısı

Ara sırasında ekranda kalan "I/O Structure" slaytı (ekrandan, 01:20:00) iki yaklaşımı listeler: G/Ç başladıktan sonra kontrolün kullanıcı programına yalnız G/Ç bitince dönmesi (wait komutu ya da bekleme döngüsü; bir anda en fazla bir G/Ç isteği) ve kontrolün G/Ç'nin bitmesini beklemeden dönmesi (G/Ç bitimini beklemek için sistem çağrısı; her G/Ç cihazı için tür, adres ve durum bilgisi tutan aygıt durum tablosu). <!-- BELİRSİZ: Bu slayt aradan sonra sözlü anlatılmadı, yalnız ekranda göründü. -->

## 6. Depolama yapısı ve depolama hiyerarşisi

Aradan sonra kilo, mega, giga gibi depolama birimlerinin tanımı bilindiği için geçildi.

### 6.1 Birincil ve ikincil depolama

Depolama yapılan birime **storage** denir ve ikiye ayrılır:

- **Birincil depolama (primary storage):** teknik adıyla ana bellek (main memory). İşlemcinin doğrudan erişebildiği, hem komutların hem de bu komutların üzerinde çalışacağı verinin tutulduğu bellektir. Erişim şekli **rastgele erişimdir** (random access): adres yoluna erişilecek adres yazılır, veri yolundan o adresteki veri okunur ya da yazılır. Bellek 1 KB da olsa 1 TB da olsa hangi adrese erişirseniz erişin aynı hızda erişirsiniz. Ayrıca **uçucudur** (volatile): elektrik kesilince içeriği kaybolur ve ilk açıldığında içeriğinin ne olduğu söylenemez. İşlemcideki yazmaçlardan ve aradaki önbellekten sonra işlemcinin en hızlı eriştiği bellek yapısıdır.
- **İkincil depolama (secondary storage):** bunun dışındaki bütün depolama birimleri. Birincil depolamanın bir uzantısı gibi düşünülmelidir, ama işlemci ona doğrudan erişemez; denetleyiciler üzerinden erişilir ve verinin ana belleğe getirilmesi gerekir. Kapasitesi ana belleğin katlarca üstündedir (ana bellekte terabayt iyi bir rakamken ikincil depolamada petabaytlardan, hatta zettabaytlardan söz edilir). **Uçucu değildir** (non-volatile): elektrik kesildiğinde veriyi saklar; ömrü vardır ama genel kullanım için kabul edilebilir (onlarca yıl).

İkincil depolamanın iki temel teknolojisi vardır:

- **Manyetik sabit disk** (hard disk drive, HDD): sert bir metalin ya da özel bir camın yüzeyi ferromanyetik demir tozuyla kaplanır ve bu tozlar manyetik alanla 0 ve 1'leri ifade edecek düzende şartlandırılır. Disk döner; merkez etrafında iç içe çemberler gibi **izler** (track) vardır ve izler **sektörlere** bölünür. Biz diski bir bütün olarak adresleriz, ama denetleyici arka planda bu adresi iz ve sektör cinsinden ifade edip diske öyle erişir.
- **Katı hal diski** (solid state disk, SSD): flash bellekten oluşur. Sabit disklerden çok daha hızlıdır, uçucu değildir ve eşit, hatta daha fazla kapasiteye sahip olabilir.

### 6.2 Önbellek ve aygıt sürücüsü

Depolamadan söz edince hıza, maliyete ve uçuculuğa göre bir hiyerarşiden de söz etmek gerekir. Bir depolama birimi kapasite ve maliyet açısından isteklerimizi karşılıyor ama hızı yetmiyorsa, önüne bir **önbellek** (cache memory) konur. Önbellek o birimden daha yüksek teknolojide, daha hızlı erişilen ama daha küçük bir ara bellektir. Sık erişilen veri bu hızlı birimde tutularak, ve tutulan verinin gerçekten erişilecek veri olması sağlanarak, yavaş birimin hızı göreli olarak ciddi şekilde artırılır. Bu mekanizmaya **caching** denir.

İşletim sisteminin her depolama birimine erişebilmesi için o birimin denetleyicisiyle konuşması, yani bir programa ihtiyaç vardır. Oysa yapmak istediğimiz işler geneldir: okumak, yazmak, bir dosya sistemi oluşturduysak dosya oluşturmak, silmek, bir klasörden diğerine taşımak, klasör oluşturmak, adını değiştirmek. Bunların alt tarafta nasıl yapılacağı denetleyiciye göre değişir. Her yeni denetleyici için bütün bu işlemleri baştan yazmak yerine işlemler genel olarak yazılır ve denetleyiciye fiziksel erişim kısımları boş bırakılır. O boşlukları **aygıt sürücüsü** (device driver) doldurur: bir cihazın denetleyicisiyle konuşup o cihazın işlevselliğini kullanmayı sağlayan ara yazılım parçası. Böylece yeni bir cihaz teknolojisi eklenince işletim sistemi değişmez, yalnız ilgili sürücü eklenir. Depolama birimleri (disk, teyp, USB bellek, CD, DVD) çok çeşitli olduğu için sürücü yapısı burada öne çıkar, ama yazıcı ve ağ kartı için de sürücü gerekir.

### 6.3 Depolama aygıtı hiyerarşisi

Hoca bu şeklin akılda tutulmasını istedi (ekrandan, 01:35:00). Piramidin tepesinden tabanına:

```text
registers
cache
main memory
solid-state disk
hard disk
optical disk
magnetic tapes
```

En hızlı ama en küçük kapasiteli birimler yazmaçlardır. Piramit tabana doğru genişler: kapasite çok artar ama hız düşer. Aşağı indikçe erişimle ilgili kısıtlar da gelir. Optik diskte tek bir iz vardır ve bu iz merkezden dışarı açılan bir spiraldir; bir bölgeyi okumak için spiralin doğru yerine atlamak gerekir ve bu, izlerin eşmerkezli çemberler olduğu sabit diske göre daha yavaştır. Manyetik teypte (eski ses kasetleri gibi) bir şarkıyı dinlemek için öndeki şarkıları ileri sarmak gerekirdi; yani bir veriye erişmek için öncesindekileri ilerletmek gerekir. Verinin başına "burada veri başlıyor" diye **tape mark** denen özel bir işaret konur ki oraya gidilebilsin; arabalardaki teyplerde ileri sarınca bu işarette durulurdu.

**Soru:** Bir dönem Commodore oyunlarının radyodan yayınlandığı söylenir; bu mümkün mü? **Cevap:** Evet. Oyunun verisi ses modülasyonuyla (frequency shift keying) banda kaydedilir; 0 ve 1'ler farklı frekanslarla ifade edilir. Hız düşük olduğu için bu ses radyo kanalından yayınlanabilir, karşı tarafta banda kaydedilip bilgisayara yüklenebilir.

## 7. Doğrudan bellek erişimi (DMA)

Hoca bu bölüme, daha önce sorusu ertelenen öğrenciye "bu slayt senin için" diyerek başladı.

Şimdiye kadarki kısıt şuydu: belleğe doğrudan erişebilen yalnız işlemcidir. Bu kısıt kalkmadıkça denetleyicilerin kendi işlemcisinin ve yerel tamponunun olması, belleğin çok portlu olması pek bir anlam ifade etmez. Bu yüzden belleğe işlemci gibi doğrudan erişebilen bir denetleyiciye ihtiyaç vardır: **DMA denetleyicisi** (direct memory access controller). Görevi, aygıt denetleyicilerinin yerel tamponları ile ana bellek arasında işlemci müdahalesi olmadan, iki yönlü (okuma ve yazma) veri aktarımı yapmaktır.

Slayttaki maddeler (ekrandan, 01:40:00):

- Used for high-speed I/O devices able to transmit information at close to memory speeds.
- Device controller transfers blocks of data from buffer storage directly to main memory without CPU intervention.
- Only one interrupt is generated per block, rather than the one interrupt per byte.

İşleyiş adım adım:

- İşlemci aygıt denetleyicisini programlar: "Bellekteki şu bölgedeki veriyi al, diskteki şu izin şu sektörüne yaz."
- Aynı anda DMA denetleyicisini de o bellek bölgesinden okunmasına izin verecek şekilde programlar ve aradan çekilir.
- Aygıt denetleyicisi DMA denetleyicisine bir donanım sinyali gönderir; DMA bellekten okur ve okuduğunu denetleyiciye aktarır. Sinyal geldikçe okur; aralarında bir el sıkışma (handshake) vardır ve hızı birlikte ayarlarlar.
- Ters yönde de çalışır: denetleyici yerel tamponundaki veriyi DMA üzerinden ana belleğe aktarır.

Böylece belleğin çok portlu olması, birden fazla aygıt denetleyicisi olması ve bunların üzerinde CPU ve yerel tampon olması anlam kazanır. İşlemci tam bir yönetici konumundadır; ona bu konumu veren de işletim sisteminin tasarımıdır. Dersin başındaki tanıma dönülür: kontrol etmek, koordine etmek, kaynakları tahsis etmek. Modern bilgisayar sistemlerinde başarımı belirleyen en önemli ölçütlerden biri, belleğe doğrudan erişimi sağlayan bir DMA denetleyicisinin olup olmamasıdır.

Bir sonraki şekilde M tane işlemci ve M tane aygıt vardır: aygıtlar denetleyicileri üzerinden DMA ile belleğe erişir, işlemci de doğrudan belleğe erişir; şekilde G/Ç isteği, veri aktarımı ve kesme okları görülür. Dual channel bellekte kanallardan biri sanki işlemciye ayrılmış gibi düşünülebilir; diğer kanalı aygıt denetleyicileri DMA üzerinden paylaşır. Belleğin kapasitesi 1 ise ve 4 aygıt denetleyicisi varsa bu kapasite 4 denetleyici arasında paylaşılmak zorundadır. <!-- BELİRSİZ: Altyazıda paylaşım oranı bozuk ("0-20-0-0-5") yazılmış; büyük olasılıkla her birine 0,25 düştüğü söylendi. --> Belleğin hızını ve kanal (port) sayısını artırmak iyidir ama maliyetlidir; üst sınırlara giden sistemler sunuculardır, daha az olanlar dizüstü bilgisayar, telefon ve tablettir.

Burada bir **von Neumann mimarisinden** söz edilmektedir: komut ve veri aynı bellekte tutulur. Alternatifi **Harvard mimarisidir**: komut ve veri ayrı belleklerde tutulur; güzelliği bellek başarımını artırmasıdır.

**Soru:** DMA ve CPU aynı anda aynı yere erişebilir mi? **Cevap:** Sıralı erişirler. CPU'nun önceliği her zaman DMA denetleyicisinden yüksektir; DMA denetleyicisi CPU'yu beklemek zorundadır. Donanım yapısı bunu zaten sağlar.

## 8. Çok işlemcili ve çok çekirdekli sistemler

### 8.1 Çok işlemcili sistemler

Yakın zamana kadar genel amaçlı sistemlerde tek işlemci vardı. İşlemci ve entegre üretim teknolojisindeki gelişmelerle bugün tek işlemcili sistem bulmak zordur; en basitinden iki işlemciyle karşılaşırız. Birden fazla işlemcisi olan sistemlere **çok işlemcili** (multiprocessor) sistemler denir. Slayttaki maddeler (ekrandan, 01:45:00):

- Most systems use a single general-purpose processor; most systems have special-purpose processors as well.
- Multiprocessors systems growing in use and importance; also known as parallel systems, tightly-coupled systems.
- Advantages include: increased throughput, economy of scale, increased reliability (graceful degradation or fault tolerance).
- Two types: asymmetric multiprocessing (each processor is assigned a specific task), symmetric multiprocessing (each processor performs all tasks).

Bu sistemler paralel çalışmayı sağlar. İşlemciler aynı belleğe, aynı adres ve veri yoluna, aynı denetleyicilere eriştikleri için birbirlerine sıkı sıkıya bağlıdır: **sıkı bağlı** (tightly coupled) sistemler. Birden fazla işlemci ve tek bellek varsa işlemciler belleğe erişirken birbirlerini beklemek zorundadır. İşlemcilerin genelde bir numarası vardır (iki işlemcide 0 ve 1) ve alışkanlık, düşük numaralı işlemcinin önceliğinin yüksek olmasıdır.

Avantajların ilki başarımın artmasıdır, ama düzgün kullanılmazsa işlemci sayısını ikiye çıkarmak başarımı iki katına, dörde çıkarmak dört katına çıkarmaz. Burada işlerin eşzamanlı (concurrent) yapılabilen kısmının oranı ile seri yapılmak zorunda olan kısmının oranı önemlidir. Belirleyici olan seri kısımdır, çünkü orası paralelleştirilemez. Bir işi kendi içinde paralelleştiremiyorsak ya da ancak bir yüzdesini paralelleştirebiliyorsak, başarımı artırmak için sistemdeki çalışan program, yani süreç sayısı artırılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Seri kısmın hızlanmayı sınırlaması Amdahl yasası olarak bilinir: işin paralelleştirilebilen oranı $p$, işlemci sayısı $N$ ise hızlanma en fazla $\frac{1}{(1-p) + p/N}$ olur. $N$ ne kadar büyürse büyüsün hızlanma $\frac{1}{1-p}$ değerini geçemez.

Diğer avantajlar: sistem eskiye göre çok daha ucuza ölçeklenir ve güvenilirlik artar. Aynı paket (package) içinde birden fazla işlemci varsa paket bozulunca hepsi birden bozulabilir; ama iki ayrı işlemci soketi olan bir sistemde biri bozulunca diğeri devam edebilir.

### 8.2 Asimetrik ve simetrik çok işlemcilik

**Asimetrik çok işlemcilikte** her işlemcinin özel bir görevi vardır ve o görev dışında bir şey yapamaz. Bu, dengesizlik yaratır: o tipteki işler fazla gelirse bir işlemci yüzde yüz çalışırken diğerleri boşta bekler; o işlemcinin başına bir şey gelirse o tip işler çalıştırılamaz ve sistemin geneli devre dışı kalır. Bu yüzden günümüzde neredeyse hiç kullanılmaz.

**Simetrik çok işlemcilikte** (SMP) bütün işlemciler eşdeğerdir; en çok kullanılan yapı budur. Slayttaki SMP şeklinde üç fiziksel işlemci (CPU 0, 1, 2) aynı belleğe erişir; her birinin kendi yazmaçları ve önbelleği vardır. Önceki kurala göre 0'ın önceliği 1'den, 1'in önceliği 2'den yüksektir.

### 8.3 Çok çekirdekli tasarım

Slayttaki "A Dual-Core Design" şekli (ekrandan, 01:50:00):

```text
[ aynı paket (chip) ]
  CPU core0: registers -> cache
  CPU core1: registers -> cache
        |
      memory
```

Bunun güzelliği şudur: önceki tasarımda işlemciler arasındaki bağlantılar (adres, veri ve kontrol yolları) işlemcinin dış bacakları üzerinden, baskılı devre kartı (PCB) üzerinde yapılmalıydı. Her yol direnç ve kapasite demektir; direnç ve kapasite bir araya gelince yavaşlama olur. Paralel yollar arasında akım endüklenir, birbirlerini kötü etkiler; yollar uzadıkça sorun büyür ve hız sınırlanır. Çekirdekler aynı paket içinde birbirine yakın konunca bu etkiler en aza iner ve hız artırılabilir.

Ancak fizik kuralları vardır: elektronları birim zamanda belirli bir hızın üstünde hareket ettiremeyiz, çünkü o hızda oluşan enerjiyi yeterince hızlı ısıya dönüştürüp atma ya da soğutma şansı kalmaz. Hoca bu sınırın şu an 10 GHz civarında olduğunu söyledi. Bu yüzden bir noktadan sonra hızlandırmak yerine çoğaltılır: iki çekirdek dört, sekiz olur. Bugün aynı paket içinde 24, 32, hatta 64 çekirdekli işlemciler vardır. Çekirdek sayısı arttıkça (çekirdek başına) hız düşer, azaldıkça yükselir.

### 8.4 Önbellek tutarlılığı ve çekirdek grupları

Bir öğrencinin bir işlemci üreticisinin "CCX" yapısını sormasıyla konu açıldı. CCX'in "core complex", yani fiziksel çekirdeklerden oluşan bir küme olduğu okundu ve hoca bunun bir üreticiye özgü olmadığını, başka üreticilerin işlemcilerinde de bulunduğunu söyledi.

Her çekirdeğin kendi önbelleği vardır. İki çekirdekte bunları ayrı ayrı yönetmek görece kolaydır, ama burada bile bir sorun vardır. Bir program parçasını core 0'da başlattık; eriştiği veriler core 0'ın önbelleğinde birikti. Program G/Ç başlattı, G/Ç uzun sürdü; bittiğinde core 0 başka bir program parçasını çalıştırıyordu, bu yüzden programı core 1'de devam ettirdik. Hızlı çalışmayı sağlayacak veriler core 0'ın önbelleğinde kaldı. Bir süre çalışacağı için bunlar bellekten yeniden toplanabilir; ama asıl sorun şudur: program core 0'da çalışırken önbellekteki veriyi değiştirdiyse ve bu değişiklik belleğe yansımadıysa, core 1'de bellekten getirilen kopya eski ve geçersiz olur. Bu durumda core 1, core 0'ın önbellek denetimine "bu veri sende var mı?" diye sormalıdır; varsa oradan gelir. Bu yapıya **snoopy cache** denir: her yeri koklayarak dolaşan çizgi film köpeği gibi, diğer önbellekleri "koklar".

Bunun bir maliyeti ve gecikmesi vardır. Çekirdek sayısı arttıkça aynı anda sorgulanması gereken önbellek sayısı öyle bir noktaya gelir ki mesajlaşmanın gecikmesi büyür, çünkü herkese yayın (broadcast) yapmak ve herkesin durup cevap vermesi gerekir. Bu yüzden çekirdekler gruplanır ve önbellekler arasında bir hiyerarşi kurulur: level 1, level 2, level 3 önbellek. Örneğin paketteki sekiz çekirdekten dördü bir grup olur ve ortak bir önbelleği vardır; yandaki dörtlü grubun da kendi ortak önbelleği vardır. Bir süreci grup içindeki dört çekirdek arasında dolaştırmak daha ucuzdur; bir gruptan diğerine aktarınca maliyet artar, çünkü sınır geçilir ve diğer taraftaki önbellek yapısına sorulması gerekir. Bu gruplama işlemci üreticilerinin genel olarak uyguladığı bir şeydir: L1, L2, komut önbelleği, veri önbelleği, L3, hatta L4. Örneğin aynı kartta 24 çekirdekli iki işlemci paketi (toplam 48 çekirdek) varsa paketlerin dışında, belleğe gitmeden önce bir önbellek daha oluşturulur. Önbelleklerin boyutu hiyerarşiye uygun olarak içeride küçük, dışarı çıktıkça büyüktür.

**Soru:** Çok çekirdekli (multi-core) ve çok işlemcili (multi-processor) tamamen farklı mı? **Cevap:** Çok çekirdekli, çok işlemcili mimarinin bir üretim şeklidir. Çok işlemcili, birden fazla işlemci demektir; bunun fiziksel paketlerle ve dışarıdan bağlantılarla yapılan hali klasik çok işlemcili sistemdir, çip içinde üretilirken yapılan hali çok çekirdeklidir. Çok çekirdekli işlemciler bir araya getirilirse (iki tane 24 çekirdekli paket gibi) hem fiziksel olarak hem çip içinde çok işlemcili bir sistem elde edilir.

**Soru:** CPU ile grafik işlemci (GPU) çok işlemcili sisteme örnek mi? **Cevap:** Evet, ama asimetrik çok işlemciliğe örnektir; GPU'nun görevi yalnız grafik işlemleriyle uğraşmaktır.

## 9. Kümelenmiş sistemler

Sıkı bağlı paralel sistemlerin bir de **gevşek bağlı** (loosely coupled) olanları vardır. Bunlar aynı belleği adres ve veri yolu üzerinden paylaşmaz, aynı denetleyicilere doğrudan erişmez; birbirinden bağımsız bilgisayar sistemleridir, ama birlikte çalıştırılmak, yani **kümelenmek** (cluster) istenir. Veri paylaşabilmeleri için ortak bir depolama alanına erişmeleri gerekir; buna **storage-area network (SAN)** denir. Kümeye dahil her bilgisayara **düğüm** (node) denir.

Slayttaki maddeler (ekrandan, 02:05:00):

- Like multiprocessor systems, but multiple systems working together; usually sharing storage via a storage-area network (SAN).
- Provides a high-availability service which survives failures: asymmetric clustering has one machine in hot-standby mode; symmetric clustering has multiple nodes running applications, monitoring each other.
- Some clusters are for high-performance computing (HPC); applications must be written to use parallelization.
- Some have distributed lock manager (DLM) to avoid conflicting operations.

Bu yapılar öncelikle **yüksek erişilebilirlik** (high availability, HA) sağlar: düğümlerden birine bir şey olunca diğerleri yükünü üstlenir. Sıkı bağlı olmadıkları için diğer düğümde ne çalıştığını bilmek zorunda değildirler, ama kaldığı yerden devam edebilmek için onun eriştiği ve depoladığı veriye erişebilmeleri gerekir. Bu yüzden arkada yüksek başarımlı bir ortak depolama alanı olmalıdır; dengeleme de üst seviyede yapılmalıdır.

- **Asimetrik kümeleme** aslında "hot standby"dır: biri yükü taşır, diğeri bekler; yükü taşıyana bir şey olunca diğeri devralır. Yakın zamana kadar standart buydu, ama bütün yükü kaldırabilecek bir donanımı yalnız hata anı için beklettiğinden kaynak israfıdır. Parasal işlemler (bankacılık) ya da sağlık gibi alanlarda uygulanabilir, ama maliyeti çok yüksektir.
- **Simetrik kümeleme:** özel üst seviye protokollerin gelişmesiyle sistemler buna dönüştü. Bütün düğümler, eşdeğer işlemciler gibi birbirine eşdeğerdir ve gelen iş yükü düğümler arasında paylaştırılabilir.

Kümelemenin bir kısmı HA için, bir kısmı da **yüksek başarımlı hesaplama** (HPC) için yapılır: işler parçalara bölünür, parçalar düğümlere dağıtılır ve sonuçlar birleştirilir. Kaç düğüm varsa birim zamanda o kadar iş çıkar; yani hızlanma (speed up) elde edilir.

Arkada ortak bir depolama alanına erişiliyorsa erişimde oluşabilecek çatışmaları çözmek gerekir. DMA ile CPU'nun çakışmasında olduğu gibi orada donanım seviyesinde önceliklendirme vardı; burada hem donanım hem yazılım seviyesinde bir önlem gerekir: **dağıtık kilit yöneticisi** (distributed lock manager, DLM). Bir düğüm paylaşılan alanda bir bölgeyle iş yaparken "buraya ben erişiyorum" diye bir alana bilgi koyar; diğerleri oranın şu an erişilemez olduğunu anlar. İş bitince bilgi kaldırılır ve diğerleri erişebilir.

Slayttaki kümelenmiş sistem şeklinde bilgisayarlar (düğümler) birbirine özel bir ara bağlantı ağıyla bağlıdır; bu bir yerel ağ ya da InfiniBand gibi çok özel bir ağ olabilir. Bu ağın hızının yüksek, gecikmesinin düşük olması istenir ki gevşek bağlı yapı sıkı bağlıya mümkün olduğunca yakın hızda çalışsın. Altta paylaşılan depolama alanı (SAN) vardır; şekilde çizilmemiş anahtarlama elemanları da bulunur. Mantık basit, uygulaması daha karmaşıktır.

**Soru:** Mantıksal çekirdek (logical core) ile fiziksel çekirdek (physical core) arasındaki fark nedir? **Cevap:** Fiziksel çekirdek fiziksel olarak vardır. Mantıksal çekirdek, fiziksel çekirdeğin yüksek hızı sayesinde zamanının parçalara bölünüp farklı program parçalarına paylaştırılmasıyla oluşan yapıdır. Bazı işlemci mimarileri bu paylaşımı kolaylaştırmak için donanımda imkân sunar; hyper-threading, iş parçacığı çalıştırmayı donanımda desteklemek için mimariye yapılmış eklerdir. Böylece işlemcinin mantıksal bir kopyası oluşturulur.

## 10. İşletim sistemi yapısı: çoklu programlama ve zaman paylaşımı

Donanımla ilgili, işletim sistemini anlatırken referans verilecek konuların neredeyse tamamı gözden geçirildikten sonra işletim sistemi yapısına geçildi.

### 10.1 Toplu iş ve çoklu programlama

İlk sistemler tek kullanıcılıydı; bir kullanıcı programını çalıştırırken başkası bir şey yapamıyordu. Donanım çok pahalı olduğundan bu maliyeti dengelemek için bir çözüm düşünüldü: kullanıcı sistemle doğrudan etkileşmesin, arada bir **operatör** olsun. Kullanıcı programını ve girdisini operatöre verir, operatör çalıştırır ve çıktıyı (hatalı çalıştıysa hatayı, doğru çalıştıysa sonucu) kullanıcıya teslim eder. Programın girdisiyle birlikte bir bütün olarak sisteme verilmesine **batch** (toplu iş, toplu çalıştırma) denir.

Neden çoklu programlama? Operatöre yalnız bir kişi değil, birçok kişi iş teslim eder; operatörün önünde birden fazla toplu iş vardır ve biri bitince diğerini verir: **çoklu programlama** (multiprogramming). Operatör sistemi çok iyi tanır; programı nasıl başlatacağını, veriyi nasıl yükleyeceğini, sonucu nasıl alacağını bilir ve birinden diğerine en kısa zamanda geçer. Hatta programın ne kadar G/Ç yapacağına, ne kadar girdisi olduğuna, ne kadar işlemci kullanacağına göre (bu bilgileri kullanıcı sağlar ve dürüst olması beklenir; yalan bilgi verdiği anlaşılırsa kara listeye alınabilir) sıralamayı bile operatör yapar. Operatöre teslim edilen şey bir **iş** (job) olduğu için bu sıralama **job scheduling**'dir. <!-- BELİRSİZ: Altyazıda bu tanımın sonunda "faulty programming" geçiyor; büyük olasılıkla "multiprogramming" denmek istendi. -->

Slayttaki "Operating System Structure" maddeleri (ekrandan, 02:30:00):

- Multiprogramming (Batch system) needed for efficiency: single user cannot keep CPU and I/O devices busy at all times; multiprogramming organizes jobs (code and data) so CPU always has one to execute; a subset of total jobs in system is kept in memory; one job selected and run via job scheduling; when it has to wait (for I/O for example), OS switches to another job.
- Timesharing (multitasking) is logical extension in which CPU switches jobs so frequently that users can interact with each job while it is running, creating interactive computing: response time should be < 1 second; each user has at least one program executing in memory ⇒ process; if several jobs ready to run at the same time ⇒ CPU scheduling; if processes don't fit in memory, swapping moves them in and out to run; virtual memory allows execution of processes not completely in memory.

### 10.2 Zaman paylaşımı

Sistemler güçlendikçe şu soru doğdu: bir programdan diğerine geçişi operatör aracılığıyla değil de doğrudan yapsak, kullanıcılara sisteme erişim versek olmaz mı? Olur. "Multi" kısmı aynı kalır, ama program daha küçük parçalara, **task**'lara dönüşür: işletim sistemi aynı anda farklı kullanıcıların programlarının parçalarını çalıştırır ve aralarında geçiş yapar. Kullanıcılar sisteme bir terminalden etkileşimli bağlıdır; girdiyi önceden hazırlayıp vermek zorunda değildir. Örneğin iki matris çarpılacaksa program sorduğunda boyutlar ve elemanlar girilir. Çıktı da her zaman kâğıda basılmak zorunda değildir; (bugüne göre düşük kaliteli, yalnız metin gösteren) ekranlar vardır.

Kullanıcılar sisteme doğrudan eriştiğine göre **yanıt süresi** (response time) önemli bir ölçüt olur: sistem hızlı mı cevap veriyor, yavaş mı? Ayrıca benim ve başkalarının programlarının parçaları çalıştırılacağı için yeni bir kavrama ihtiyaç doğar: programın işletim sistemi tarafından yönetilebilen parçalara bölünüp durdurulup kaldığı yerden devam ettirilebilmesini sağlayan, yönetime uygun bir veri yapısı. Böylece **süreç** (process) kavramı ortaya çıkar. İşlemci zamanı süreçler arasında paylaştırılır; job scheduling **CPU scheduling**'e dönüşür.

Bellek yetmediğinde ama bellekteki bir süreç o an belleği kullanmıyorsa (örneğin G/Ç yapıyorsa), o süreç kenara alınıp bellek boşaltılabilir. Bu **swapping**'dir. Hoca bunu daha önce anlatılan hibernate ile karşılaştırdı: bugün hibernate olarak karşımıza çıkan yapı, 1960'larda ve 1970'lerde swapping olarak karşımıza çıkıyordu. Sonra belleği sanal hale getirmek, yani olmayan belleği varmış gibi göstermek ve gerçekten erişilmesi gerektiğinde erişilebilir kılmak düşünüldü: **sanal bellek** (virtual memory). Bu kavramlar dersin ilerleyen bölümlerinde bilimsel arka planıyla incelenecek; aynı zamanda işletim sistemini oluşturan temel yapılardır.

Çoklu programlı bir sistemin bellek düzeni şeklinde operatöre teslim edilmiş dört iş belleğe yüklenmiştir. Biri çalışır, bitince diğerine geçilir; bir iş bitince operatör onun yerine beşinci işi yükler. Dışarıdan bakınca sistem durmadan çalışıyor gibi görünür, ama geçişler kesintilidir, çünkü arada operatörün yükleme işi vardır. Çoklu görev (multitasking) ve zaman paylaşımında (timesharing) ise bu kesinti kullanıcılarca algılanamaz hale gelir ve operatör faktörü ortadan kalkar.

### 10.3 Tekrar: kesme güdümlü işleyiş

İşletim sisteminin devreye girmesi her zaman bir kesmeyle olur. Dış kesmelerin hepsi donanım kesmesidir; iç kesmeler yazılım kesmesidir ve exception ya da trap diye de adlandırılır. Bunlar yazılımsal bir hatadan (sıfıra bölme) ya da doğrudan işletim sisteminden servis istemek için (`int 21h`) oluşabilir. Birçok işlemci mimarisinde "system call" sözcüklerinin birleşiminden gelen `syscall` (ya da benzeri) adlı bir komut vardır. Sonuç olarak işletim sistemi donanımı ilklendirir, yapılandırır, kullanıma hazırlar, kontrol eder ve kaynak olarak yönetir; ondan bir servis istemek için dikkatini her zaman bir kesmeyle çekmemiz gerekir.

## 11. İşletim sistemi işlemleri: ikili kip ve ayrıcalıklı komutlar

İşletim sistemi bir donanım üzerinde çalışan en yetkili program parçasıdır. Donanımda her türlü değişikliği ve yapılandırmayı yapma, G/Ç başlatma, donanımı devre dışı bırakma yetkisine yalnız işletim sistemi sahiptir. Bu da yazılımla, ama işlemcideki bazı özel komutlarla mümkün olur: bir aygıt denetleyicisinin yazmacına yazmak ya da oradan okumak, DMA denetleyicisini ilklendirmek gibi işler bu komutlarla yapılır. Bu komutları yalnız işletim sisteminin parçası olan kodlar kullanmalı, kullanıcılar kesinlikle kullanamamalıdır; yoksa kullanıcı DMA denetleyicisini kendi işine gelecek şekilde programlayabilir ve işletim sisteminin kontrol, yönetim ve kaynak paylaştırma özelliğini ortadan kaldırabilir.

Çözüm donanımsaldır. İşlemcinin özel kontrol yazmaçlarından birinde **kip biti** (mode bit) vardır; 0 ya da 1 olabilir. Bir değerinde ayrıcalıklı komutlar çalışır, diğerinde çalışmaz.

- İşlemci ilk açıldığında (donanım resetinde) kip biti bu özel komutların çalışmasına izin verecek durumdadır, çünkü bootstrap ile yüklenecek programın işletim sistemi olduğu kabul edilir. İşletim sistemi bu durumda bütün komutları kısıtsız kullanır, donanımı ilklendirir ve programlar.
- Bir kullanıcı programını çalıştıracağı sırada işletim sistemi biti ters çevirir.
- Kullanıcı programı o özel komutlardan birini çalıştırmaya kalkarsa, işlemcinin mimarisi gereği kesme oluşur ve kontrol işletim sistemine geçer.
- Kritik ayrıntı: kesme oluştuğu anda donanım biti yine bütün komutların çalışabileceği değere getirir, çünkü kesmeye cevap verecek kod işletim sistemidir.
- İşletim sistemi işini yapıp kontrolü kullanıcı programına devrederken biti yeniden ters çevirir.

Slayttaki örnekte kip biti 0 ise bütün komutlar, 1 ise yalnız kullanıcıya yönelik komutlar çalışır. Kullanıcıya yönelik komutlar bütün aritmetik ve lojik komutlardır (add, multiply, jump, compare ...). Kip biti 0 iken çalışabilen komutlara örnek, 80x86 Assembly'den bilinen `in` ve `out` komutlarıdır, çünkü doğrudan aygıt denetleyicilerinin yazmaçlarını değiştirebilirler. Buna **ikili kip** (dual mode) denir; yalnız özel kipte çalışma hakkı olan komutlara **ayrıcalıklı komut** (privileged instruction), bu kipe de **privileged mode** ya da **kernel mode** denir.

Slayttaki "Operating-System Operations (cont.)" maddeleri (ekrandan, 02:35:00): dual-mode operation allows OS to protect itself and other system components; user mode and kernel mode; mode bit provided by hardware (provides ability to distinguish when system is running user code or kernel code; some instructions designated as privileged, only executable in kernel mode; system call changes mode to kernel, return from call resets it to user); increasingly CPUs support multi-mode operations, i.e. virtual machine manager (VMM) mode for guest VMs.

"Transition from User to Kernel Mode" şekli (ekrandan, 02:40:00) metin olarak:

```text
user process (user mode, mode bit = 1):
  user process executing -> calls system call
                                  |
                          trap, mode bit = 0
                                  v
kernel (kernel mode, mode bit = 0):
                          execute system call
                                  |
                          return, mode bit = 1
                                  v
user process:            return from system call
```

> **Hocanın vurgusu:** Kesme oluştuğunda donanım kip bitini her komutun çalışabileceği değere çeker ve kontrolün işletim sistemine geçtiği varsayılır; işletim sistemi kontrolü kullanıcıya verirken biti geri çevirir.

**Soru:** İşletim sistemi üzerinde çalışan programlarda Assembly ya da C ile bu kipi değiştiren bir kod yazılabilir mi, yoksa bu yalnız işletim sisteminin kontrolünde mi? **Cevap:** O komutu C'de, Python'da ya da Assembly'de, nerede yazarsanız yazın, çalıştırdığınız anda bit uygun değerde olmayacaktır, çünkü işletim sistemi kontrolü programınıza verirken biti bu komutları kısıtlayacak şekilde ayarlamıştır. Kesme oluşur, kontrol işletim sistemine geçer ve işletim sistemi "illegal instruction exception" verir. Bu ayrıntıyı bilmeyen biri komut kümesinde var olan bir komutun neden çalıştırılmadığına şaşırabilir; sebep komutun ayrıcalıklı olması ve kullanımının işletim sistemine ayrılmasıdır.

**Soru:** Assembly'de öğrenilen `in` ve `out` komutları ayrıcalıklı komut mu? Başka bir örnek verilebilir mi? **Cevap:** Evet, ayrıcalıklıdır. Başka bir örnek: Intel işlemcilerinde sanal bellek için belleği mantıksal parçalara (sayfalara) bölen bir sayfa tablosu (page table) vardır. Tablodaki bir sayfanın okunabilir/yazılabilir ya da çalıştırılabilir olacağını belirten bitler bulunur; bu bitleri ayarlayan komut da ayrıcalıklıdır ve yalnız işletim sistemi kullanmalıdır. Assembly dersinde `in`/`out` DOS ortamında (ya da DOSBox'ta) sorunsuz kullanılabildi, çünkü DOS ikili kipi destekleyen bir işletim sistemi değildir ve o bitin değeriyle ilgilenmez. Gerçek bir işletim sisteminde ise anlatılan mekanizma işler.

## 12. Süreç, bellek ve depolama yönetimi

### 12.1 Süreç yönetimi

Program diskte ya da USB'de saklanır; çalışan hali değildir, pasiftir. İşletim sistemi altında çalıştırmak için onu aktif hale getirmek, yani onu ifade eden bir veri yapısı oluşturmak gerekir: programın adı ve kimliği, başlatan kullanıcının adı ve kimliği, kullanacağı dosyalar ve kaynaklar, ona ayrılan bellek gibi çalışmasına ait birçok veri. Böylece program **sürece** dönüşür.

Slayttaki maddeler (ekrandan, 02:45:00):

- A process is a program in execution. It is a unit of work within the system. Program is a passive entity, process is an active entity.
- Process needs resources to accomplish its task: CPU, memory, I/O, files; initialization data.
- Process termination requires reclaim of any reusable resources.
- Single-threaded process has one program counter specifying location of next instruction to execute; process executes instructions sequentially, one at a time, until completion.
- Multi-threaded process has one program counter per thread.
- Typically system has many processes, some user, some operating system running concurrently on one or more CPUs; concurrency by multiplexing the CPUs among the processes / threads.

> **Hocanın vurgusu:** "Program is a passive entity, process is an active entity." Bu tanım hiçbir zaman unutulmamalı.

Süreç, programın ihtiyaç duyduğu CPU, bellek, G/Ç ve dosyaları ve programın başlayabilmesi için gereken ilklendirmeyi ifade eder. Programın sonlanması aslında sürecin sonlanmasıdır; bu veri yapısında programa neler tahsis edildiği tutulduğu için sonlanmada her türlü kaynak geri alınabilir.

Bir programda tek komut akışı varsa **tek iş parçacıklı** (single thread), birden fazla varsa **çok iş parçacıklı** (multi-thread) denir. Programı durdurup kaldığı yerden devam ettirebilmek için süreçte (Assembly dersinden hatırlanacağı gibi) son çalıştırılan komutun **program sayacı** (program counter) değeri saklanmalıdır. Çok iş parçacıklı süreçte birden fazla komut akışı olduğundan birden fazla program sayacı değeri saklanır; ayrıntılar iş parçacığı konusunda görülecek.

Süreç yönetimi altındaki başlıklar: süreç oluşturma ve silme, askıya alma ve devam ettirme, süreç senkronizasyonu ve süreçler arası iletişim için mekanizmalar ve özellikle kilitlenme (deadlock) yönetimi. Bunlar şimdilik yalnız başlık olarak bilinmelidir; içleri çok doludur ve dersin konuları arasında ayrıntılı işlenecektir.

### 12.2 Bellek yönetimi

İşletim sistemi açısından en değerli iki kaynak CPU ve bellektir. CPU'dan yararlanmak için programlar süreçlerle ifade edilir; bellekten yararlanmak için **bellek yönetimine** ihtiyaç vardır: bellek programlara, daha doğrusu süreçlere tahsis edilir. En kritik sorular şunlardır: sanal bellek gibi özel bir teknik kullanılmıyorsa mevcut belleğin içinde aynı anda kaç süreç, nasıl tutulabilir? Bellek süreçler arasında en etkin nasıl paylaştırılır? Bir süreç sonlandığında ona atanan bölgeler nasıl geri alınır?

Slayttaki maddeler (ekrandan, 02:50:00):

- To execute a program all (or part) of the instructions must be in memory.
- All (or part) of the data that is needed by the program must be in memory.
- Memory management determines what is in memory and when; optimizing CPU utilization and computer response to users.
- Memory management activities: keeping track of which parts of memory are currently being used and by whom; deciding which processes (or parts thereof) and data to move into and out of memory; allocating and deallocating memory space as needed.

İkinci etkinlik, swapping'te neyin belleğe alınıp neyin dışarıda bırakılacağına karar vermektir; üçüncüsü tahsis (allocation) ve geri alma (deallocation).

### 12.3 Depolama yönetimi ve dosya sistemi

Birincil depolamanın bellek olduğu biliniyor. İkincil depolama blok, iz ve sektör yapısında doğrudan kullanılabilir ve bunu yapan işletim sistemleri de vardır. Ama çoğu zaman üzerine mantıksal bir veri yapısı "giydirilerek" kullanılır: bu, **dosya sistemidir**. Fiziksel yapı parçalara bölünür: burası bir dizindir, bu dizinin altındaki şey bir dosyadır, adı şudur, erişim hakları şöyledir. Böylece depolama yönetimi mantıksal açıdan **dosya sistemi yönetimine** dönüşür: dizinleri destekler; dizin ve dosyaların oluşturulması, silinmesi, dizinler arasında taşınması, kopyalanması, bağlanması (link) gibi işleri sağlar. Dosya sistemine bu derste değinilecek; ayrıntıları ayrı bir seçmeli derste işlenir.

### 12.4 Yığın depolama, yedek ve arşiv

**Yığın depolama** (mass storage) denince arşiv ve yedek (backup) anlaşılır. İkisi arasında fark vardır: **arşiv** son haline getirilmiş (finalize) ve kaldırılmış veridir; yüz yıl geçse bile o haliyle geri getirilmek istenir. **Yedek** ise geçerlilik süresi boyunca bir sorun olduğunda en hızlı geri dönmeyi sağlayan kopyadır; anlık, günlük, haftalık, aylık ya da yıllık olabilir. İkisi de ikincil depolamanın yüksek kapasiteli birimlerinde tutulur: manyetik teyp ya da bir kez yazılıp çok kez okunan (write once read many, WORM) yüksek kapasiteli sürücüler.

İşletim sistemiyle entegre çalışan, işletim sisteminin de desteklediği bir yapı **hiyerarşik depolama yönetimidir** (hierarchical storage management): teypteki bir dosyaya ihtiyaç duyulduğunda, kullanıcı dosyanın teypte olduğunu fark etmeden dosya otomatik olarak diske getirilir. Bu otomatik bir caching'dir: teyp sıralı (sequential) erişimlidir ve hızı yetmez; diske getirilince doğrudan erişime yakın hızla erişilir, daha fazlası gerekirse bellekten erişilir.

### 12.5 Depolama düzeylerinin başarımı

Hiyerarşi piramidinin tablo hali (ekrandan, 02:55:00):

| Level | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Name | registers | cache | main memory | solid state disk | magnetic disk |
| Typical size | < 1 KB | < 16MB | < 64GB | < 1 TB | < 10 TB |
| Implementation technology | custom memory with multiple ports CMOS | on-chip or off-chip CMOS SRAM | CMOS SRAM | flash memory | magnetic disk |
| Access time (ns) | 0.25 - 0.5 | 0.5 - 25 | 80 - 250 | 25,000 - 50,000 | 5,000,000 |
| Bandwidth (MB/sec) | 20,000 - 100,000 | 5,000 - 10,000 | 1,000 - 5,000 | 500 | 20 - 150 |
| Managed by | compiler | hardware | operating system | operating system | operating system |
| Backed by | cache | main memory | disk | disk | disk or tape |

Tablonun altında: "Movement between levels of storage hierarchy can be explicit or implicit." Hoca, boyutların bugün 8 ya da 10 ile çarpılabileceğini, asıl erişim zamanlarına bakılması gerektiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Tabloda ana bellek için "CMOS SRAM" yazıyor; günümüz sistemlerinde ana bellek büyük olasılıkla DRAM teknolojisiyle gerçekleştirilir, SRAM daha çok önbellekte kullanılır.

Hocanın akılda kalmasını istediği kritik nokta tablonun "Managed by" satırıdır:

- **Yazmaçları derleyici yönetir.** Assembly'de bunu programcı yapar ("bu bilgiyi AX'te, bunu BX'te, bunu CX'te tutayım"). Yüksek seviyeli dilde ise değişkenler kullanılır ve hangi değişkenin hangi yazmaçta tutulduğu düşünülmez bile; bu kararı derleyici verir. Bir mimarinin yazmaçlarının etkin kullanılması, o mimari için yazılmış derleyicinin bunu iyi desteklemesine bağlıdır. Hoca bu yüzden işletim sistemi geliştirmenin kritik olduğunu kabul etmekle birlikte, uygulamaların kaynak kodunu nesne koduna çeviren derleyiciyi geliştirmenin daha da kritik olduğunu söyledi; çünkü işlemcinin en hızlı, en kısıtlı ama en kritik birimi olan yazmaçların yönetimi derleyicinin ürettiği kodla sağlanır.
- **Önbelleği donanım yönetir.** L1, L2 (işlemcinin üzerinde) ya da L3, L4 (dışında) önbelleklerin hangisinde hangi verinin yer alacağı, verinin kopyasının başka bir önbellekte olup olmadığı ve gerektiğinde getirilip gönderilmesi tamamen donanımca yönetilir.
- **Ana bellek ve aşağısını** (SSD, manyetik disk) işletim sistemi yönetir.

**Soru:** Bir dönem RAM disklerden söz ediliyordu, onlara ne oldu? **Cevap:** RAM diskler NVRAM diske, SSD depolamaya dönüştü. Ayrıca NVMe olarak erişilebilen, pil desteğiyle elektrik kesilince içeriğini kaybetmeyen diskler hâlâ vardır; daha az ama özel yerlerde karşımıza çıkar.

Hiyerarşide verinin yolculuğu şöyledir: sabit diskteki A verisine referans verilince ana belleğe gelir; ana bellekteki haline referans verilince önbelleğe girer, önbellekten yazmaca aktarılır. İşlemci en hızlı ve en etkin yazmaçlardaki veri üzerinde çalışır. Bazı mimariler doğrudan ana bellek üzerinde de çalışabilir, ama arada donanımın yönettiği önbellek olduğu için işlemler aslında önbellekte gerçekleşir.

Daha önceki snoopy cache tartışmasında olduğu gibi, önbellekler arasında bir verinin kopyalarının tutarlılığının sağlanmasına **cache coherency** denir. Dağıtık ortamlarda bu daha da karmaşıktır; bu derste dağıtık işletim sistemlerine çok bakılmayacak, temel ve güncel işletim sistemleri incelenecektir.

## 13. G/Ç alt sistemi, koruma ve güvenlik

### 13.1 G/Ç alt sistemi

Slayttaki maddeler (ekrandan, 03:00:00):

- One purpose of OS is to hide peculiarities of hardware devices from the user.
- I/O subsystem responsible for: memory management of I/O including buffering (storing data temporarily while it is being transferred), caching (storing parts of data in faster storage for performance), spooling (the overlapping of output of one job with input of other jobs); general device-driver interface; drivers for specific hardware devices.

Bunun örneği aygıt sürücüsü anlatılırken verilmişti: işletim sisteminde `open`, `close`, `read`, `write`, `flush` gibi servisler vardır; bunları her cihaz için baştan yazmaya gerek yoktur, yalnız cihazda nasıl yapılacağını sağlayan ara katmanı yazmak yeterlidir. İşletim sistemi bir **genel aygıt sürücüsü arayüzü** sağlar (buna bazen IOCTL, I/O control de denir) ve ilgili cihazın sürücüsü bu arayüzle uyumludur.

Hoca sürücüyü yönlerle anlattı: yatay bir yapıda yukarısı kuzey, aşağısı güneydir (northbound, southbound). Kuzeye bakan yüz servis alır, güneye bakan yüz servis verir. İşletim sistemi sürücünün kuzeye bakan kısmını görür ve genel aygıt sürücüsü arayüzü üzerinden onunla konuşur; sürücünün güneye bakan tarafı doğrudan denetleyiciyle konuşur, denetleyicinin yazmaçlarını değiştirir, durum bilgisi alır, okuma, yazma, silme gibi işleri yaptırır. Sürücüler donanıma özgüdür; bir sürücüyü geliştirildiği cihaz dışında bir cihazda kullanma şansı yoktur. İstenirse sürücü yazılabilir.

### 13.2 Koruma ve güvenlik

Güvenlik (security) için önce koruma (protection) sağlanmalıdır. İşletim sistemi aynı anda birden fazla kullanıcı tarafından kullanılıyorsa kullanıcıların bilinmesi gerekir: bir **kimlik doğrulama** (authentication) ve onunla birlikte bir **yetkilendirme** (authorization) mekanizması gerekir. Bunlar korumanın ve güvenliğin temelidir. Güvenlik ayrı bir derste ayrıntılı işlenir; üç ana başlıktan oluşur: gizlilik (confidentiality), bütünlük (integrity) ve erişilebilirlik (availability), kısaca CIA. Bunun temelinde işletim sistemindeki koruma mekanizması yatar.

Kullanıcıları tanımak için **kullanıcı kimliklerine** (user ID), kullanıcılar gruplanıyorsa grupları tanımak için **grup kimliklerine** (group ID) ihtiyaç vardır. İşletim sistemi en yetkili program parçası, bizler ise yetkisiz kullanıcılarız. İşletim sisteminin tanımladığı arayüzü, yani sistem çağrılarını doğru kullandığımızda kurallara uygun bir **ayrıcalık yükseltme** (privilege escalation) yapmış oluruz: yetki (privilege) geçici olarak yükseltilir (escalation). Bu konular korumalı kip gibi kavramlara gelindikçe ayrıntılandırılacak.

## 14. Çekirdek veri yapıları

Sonraki slaytlar çekirdekte kullanılan veri yapılarıdır. Bunlar büyük ölçüde bilinen yapılar olduğu için derste ayrıntıya girilmedi. Slaytta (ekrandan, 03:05:00) "Many similar to standard programming data structures" maddesi altında üç bağlı liste şekli vardır:

- **Tek bağlı liste (singly linked list):** her düğümde veri ve sonraki düğümü gösteren bir işaretçi; son düğümün işaretçisi null.
- **Çift bağlı liste (doubly linked list):** her düğümde veri, önceki ve sonraki düğüm işaretçileri; ilk düğümün önceki işaretçisi ve son düğümün sonraki işaretçisi null.
- **Dairesel bağlı liste (circular linked list):** son düğüm yeniden ilk düğümü gösterir.

Hoca, bölümün kalan slaytlarının (yerel ve geniş alan ağları, hesaplama ortamları, istemci-sunucu yapısı gibi) derste geçilmediğini ama okunması gerektiğini söyledi.

Ders sonundaki sorularla iki noktaya daha değinildi:

**Soru:** Kesmeyle gidilecek fonksiyonun adresi değiştirilirse ya da o fonksiyonda değişiklik yapılırsa, değişmiş fonksiyon çekirdek kipinde mi çalışır? **Cevap:** Her zaman değil. Tarif edilen şey, art niyetli bir programın ayrıcalıklı kipe geçmek için yapabileceği şeylerden biridir; resmî bir yol değildir. Örneğin bir root kabuğu açmak için buna benzer bir şey yapılır, ama adresi değiştirir değiştirmez root kabuğu açılmaz; doğru adresi doğru şekilde bulmak gerekir. İşletim sistemlerinin bunu engelleyen çeşitli mekanizmaları vardır; bunlardan biri adresleri her seferinde sabit tutmak yerine değiştirmektir. Ayrıntısı yeri gelince konuşulacak.

> **Ek bilgi (derste anlatılmadı):** Adreslerin her çalıştırmada rastgele değiştirilmesi tekniği büyük olasılıkla ASLR (Address Space Layout Randomization) olarak bilinen mekanizmadır.

**Soru:** Bağlı listenin işletim sistemiyle ilgisi nedir? **Cevap:** Bağlı liste çekirdekte kullanılan veri yapılarından biridir; ikili ağaç da öyledir. İlgisi süreç denetim blokları (process control block, PCB) konuşulurken netleşecek. Program çalıştırılırken kodu belleğe alınır; ama işletim sistemi tarafında programın nerede kaldığı, hangi dosyaları açtığı, hangi kullanıcıların üzerinde yetkisi olduğu gibi birçok bilgi de tutulmalıdır. Bunlar süreç denetim bloğunda toplanır ve her süreç için bir tane vardır, bu yüzden bir liste halinde tutulur. Basit bir dizi kullanılırsa süreç sistemden çıktığında dizide bir alan boşa gider; dizinin dinamik olarak yeniden boyutlandırılması (reallocate) gerekirse bu da sorundur. Bağlı listede ise yeni süreç sona eklenebilir ya da sıralı bir yapı tutuluyorsa araya girilebilir; bu çok daha etkin ve hızlıdır.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi; aşağıdaki sorular derste sözlü sorulan ve cevaplanan sorulardır.

**1. (derste sözlü, 00:25:45)** Donanımla birlikte gelen yazılıma firmware denir mi?

> **Cevap:** Hayır. Firmware, donanımın içine (ROM, EPROM, flash) gömülü yazılımdır; BIOS örnektir. Donanımla birlikte gelen her yazılım firmware sayılmaz; örneğin telefonla gelen Android sürümüne firmware demek teknik olarak yanlıştır.

**2. (derste sözlü, 00:34:17)** Bootstrap ile bootloader aynı kavram mı?

> **Cevap:** Aynı yere çıkarlar. En basit bootloader bootstrap'e eşittir. Bootloader daha esnektir: BIOS ile işletim sistemi arasına girer, daha fazla cihazdan yükleme yapabilir ve hangi işletim sisteminin nereden yükleneceğini soran bir menü sunabilir.

**3. (derste sözlü, 01:03:40)** Bir Python betiği çalışırken her işi işletim sistemi mi yapar, yoksa program yalnız ihtiyaç duyduğunda mı işletim sistemini çağırır?

> **Cevap:** Değişkene değer atama, toplama, bir dizinin en küçüğünü bulma gibi işleri program kendisi yapar. Dosyaya yazma, ağdan okuma, klavyeden okuma, ekrana yazma gibi kaynak erişimleri ise sistem çağrısıyla işletim sistemi tarafından yapılır. Örneğin `printf` ya da Python'daki `print`, kütüphanedeki `write` fonksiyonunu, o da işletim sisteminin `write` sistem çağrısını tetikler. Hangi dil ya da ortam kullanılırsa kullanılsın işletim sistemi atlatılamaz.

**4. (derste sözlü, 01:43:20)** DMA ve CPU aynı anda belleğin aynı yerine erişebilir mi?

> **Cevap:** Sıralı erişirler; CPU'nun önceliği her zaman DMA denetleyicisinden yüksektir ve DMA CPU'yu bekler. Bu donanımca sağlanır.

**5. (derste sözlü, 01:57:51)** Çok çekirdekli ve çok işlemcili tamamen farklı mı? CPU ile GPU bir çok işlemcili sistem örneği midir?

> **Cevap:** Çok çekirdekli, çok işlemcili mimarinin çip içinde üretilen halidir; çok işlemcili ise birden fazla işlemci demektir ve fiziksel paketlerle de yapılabilir. CPU ile GPU çok işlemcili bir sistemdir, ama GPU yalnız grafik işlemleriyle uğraştığı için asimetrik çok işlemciliğe örnektir.

**6. (derste sözlü, 02:05:07)** Mantıksal çekirdek ile fiziksel çekirdek arasındaki fark nedir?

> **Cevap:** Fiziksel çekirdek gerçekten vardır; mantıksal çekirdek, fiziksel çekirdeğin zamanının bölünüp farklı program parçalarına paylaştırılmasıyla oluşan mantıksal kopyadır. Hyper-threading bunu donanımda destekler.

**7. (derste sözlü, 02:40:34)** Kullanıcı programında Assembly ya da C ile kip bitini değiştiren bir kod yazılabilir mi?

> **Cevap:** Hayır. Kullanıcı programı çalışırken kip biti ayrıcalıklı komutları kısıtlayan değerdedir; böyle bir komut çalıştırıldığında kesme oluşur, kontrol işletim sistemine geçer ve "illegal instruction exception" verilir.

**8. (derste sözlü, 02:48:07)** `in` ve `out` komutları ayrıcalıklı komut mu? Başka bir ayrıcalıklı komut örneği verin.

> **Cevap:** Evet, `in` ve `out` ayrıcalıklıdır (DOS ikili kipi desteklemediği için orada serbestçe çalışırlar). Başka örnek: Intel işlemcilerinde sayfa tablosundaki bir sayfanın okuma/yazma ya da çalıştırma özelliğini belirleyen bitleri ayarlayan komut.

**9. (derste sözlü, 03:05:47)** Kesmeyle gidilecek fonksiyonun adresi değiştirilirse değişmiş fonksiyon çekirdek kipinde mi çalışır?

> **Cevap:** Her zaman değil; bu, art niyetli bir programın ayrıcalıklı kipe geçmeye çalışma yollarından biridir ve resmî bir yol değildir. Doğru adresin doğru şekilde bulunması gerekir; işletim sistemleri adresleri her seferinde değiştirmek gibi mekanizmalarla bunu engeller.

## Dersin Toparlaması

Bu derste bilgisayar sisteminin dört bileşeninden başlanıp işletim sisteminin bir kontrol programı ve kaynak yöneticisi olduğu, çekirdeğin bilgisayar açık olduğu sürece çalışan program olduğu görüldü. Ardından işletim sisteminin dayandığı donanım konuları işlendi: denetleyicilerin kendi işlemci ve bellekleri, bellek darboğazı ve çok portlu bellek, polling ile kesme farkı, kesme hizmet yordamı, trap/exception, vektörlü kesme ve kesme gecikmesi; birincil ve ikincil depolama, önbellek, aygıt sürücüsü ve depolama hiyerarşisi; DMA; sıkı bağlı çok işlemcili ve çok çekirdekli sistemler, önbellek tutarlılığı ve gevşek bağlı kümelenmiş sistemler. Dersin ana fikri, işletim sisteminin kesme güdümlü olduğu ve ancak bir kesmeyle devreye girdiğidir.

Dersin ikinci yarısında işletim sistemi yapısı (toplu iş, çoklu programlama, zaman paylaşımı, süreç, CPU scheduling, swapping, sanal bellek), ikili kip ve ayrıcalıklı komutlar, süreç, bellek ve depolama yönetimi, G/Ç alt sistemi, koruma ve güvenlik ile çekirdek veri yapılarına geçildi. Burada yalnız başlıkları verilen süreç yönetimi, iş parçacıkları, CPU scheduling, senkronizasyon, kilitlenme ve bellek yönetimi, dersin ilerleyen bölümlerinde ayrıntılı işlenecek; süreç denetim bloğu ve bağlı listelerin çekirdekteki rolü de süreçler konusunda netleşecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
