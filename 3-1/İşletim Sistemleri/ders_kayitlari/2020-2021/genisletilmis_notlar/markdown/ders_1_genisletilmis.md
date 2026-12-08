# Ders 1 Genişletilmiş Notu: İşletim Sistemine Giriş: Tanım, Hedefler ve Bilgisayar Sisteminin Dört Bileşeni

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin kaynakları ve işletim sistemlerinin bugünkü yeri
- 2. Birinci bölümün konu haritası
- 3. Veri yapıları ve algoritmalar: işletim sisteminin iki temeli
- 4. İşletim sistemi nedir?
- 5. İşletim sisteminin hedefleri
- 6. Bilgisayar sisteminin dört bileşeni
- 7. İşletim sistemi ne yapar? Bakış açısına göre tanım
- Örnek Sorular

## 1. Dersin kaynakları ve işletim sistemlerinin bugünkü yeri

Ders, Silberschatz, Galvin ve Gagne'nin "Operating System Concepts" kitabının (9. baskı) bölümleri ve slaytları üzerinden ilerler (ekrandan, 00:40:00). Tanenbaum ve Stallings'in kitaplarının da slaytları vardır. Bazı konular Silberschatz'tan, bazıları Stallings'ten, bazıları Tanenbaum'dan daha iyi anlatıldığı için ana çatı Silberschatz olmakla birlikte yeri geldiğinde diğer iki kaynağa da başvurulur. Hoca kitapları baştan sona okumak isteyenlere hem Silberschatz'ı hem Tanenbaum'u önerdi; ikisinde farklı bakış açılarının olduğu yerler vardır. Tanenbaum'un baskıları arasında büyük fark olmadığını, bulunan herhangi bir baskının yeterli olacağını söyledi.

İşletim sistemleri bilgisayar bilimlerinde çok uzun zaman önce çalışılmış ve neredeyse netleşmiş konulardan biridir. Buna karşın günümüzde hayatın vazgeçilmez bir parçasıdır. Eskiden yalnız masaüstü ve dizüstü bilgisayarlarda kullanılırken bugün set-top box'ta, cep telefonunda, tablette, hatta beyaz eşyada, kısacası içinde işlemci olan her yerde kullanılır. Kavramlar oturmuş olsa da bilgisayar mühendisi için işletim sistemi, bilgisayar sistemine "can veren", istediğimiz işleri yapabilmek için donanımı iyi kullanmamızı sağlayan en temel katmandır.

Dersteki örnekler Linux üzerinden yapılır. Hoca, dersi takip etmek için Linux'a bağlanmanın şart olmadığını ama elin altında bir Linux bulunmasının kenarda bazı şeyleri denemek için faydalı olduğunu söyledi; bunun için sanal makinenin yeterli olduğunu, performans gerektiren bir iş yapılmayacağını ekledi.

## 2. Birinci bölümün konu haritası

Birinci bölümün (Chapter 1: Introduction) başlangıç slaytında şu başlıklar sayıldı:

- What operating systems do (işletim sistemleri ne yapar)
- Computer system organization (bilgisayar sistemi organizasyonu)
- Computer system architecture (bilgisayar sistemi mimarisi)
- Operating system structure (işletim sistemi yapısı)
- Operating system operations (işletim sistemi işlemleri)
- Process management (süreç yönetimi)
- Memory management (bellek yönetimi)
- Storage management (depolama yönetimi)
- Protection and security (koruma ve güvenlik)
- Kernel data structures (çekirdek veri yapıları)
- Computing environments (hesaplama ortamları)
- Open source operating systems (açık kaynak işletim sistemleri)

<!-- BELİRSİZ: Bu slayt karelerde yok; başlıklar hocanın sesli okumasından alındı. -->

Ders kapsamında bu konuların hepsine dokunulur, ama bazılarına daha çok. Bunun nedeni bu konuların başka derslerin de temelini oluşturmasıdır. Örneğin dosya yönetimindeki konuları anlamak için buradaki depolama yönetimini (storage management) bilmek gerekir. Bilişim sistemleri güvenliğindeki "operating system security" kısmının arka tarafında da buradaki koruma (protection) ve güvenlik (security) kavramları vardır.

## 3. Veri yapıları ve algoritmalar: işletim sisteminin iki temeli

Çekirdek veri yapıları (kernel data structures) dersin neredeyse tamamında konuşulacak bir konudur. Hocaya göre işletim sistemlerinin dayandığı iki temelden biri veri yapıları, diğeri algoritmalardır. İşletim sistemi çok sayıda kaynağı ve veriyi yönetmek zorundadır; bunları en uygun veri yapısında tutmak gerekir. Veri yapıları üzerinde iş yapılırken de algoritmalar devreye girer. Bu yüzden önceki derslerde "bu veri yapısına neden ihtiyacımız var, bu algoritma bizi zorlamak için mi var" diye düşünülen şeylerin işletim sistemlerinde gerçekten uygulandığı görülecektir.

**Soru:** Windows Registry de bir veri yapısı mıdır?
**Cevap:** Evet. Windows Registry aslında basitleştirilmiş bir veritabanıdır. Anahtar-değer (key-value) biçiminde tutulur ve üzerinde arama (search), ekleme (insert), güncelleme (update) ve silme (delete) yapılabilir.

## 4. İşletim sistemi nedir?

### 4.1 Tanım

Slayttaki tanım şudur (ekrandan, 00:45:00):

- "A program that acts as an intermediary between a user of a computer and the computer hardware."

Yani işletim sistemi, kullanıcı ile o kullanıcının kullandığı bilgisayar sistemi, dolayısıyla o sistemin donanımı arasındaki ara yüzü ve bağlantıyı sağlayan program parçasıdır.

> **Hocanın vurgusu:** İşletim sisteminin kullanıcı ile donanım arasındaki ara yüz olduğu hiç unutulmamalıdır.

### 4.2 İşletim sistemi de bir programdır

İşletim sistemi de bir programdır, ama farklı seviyelerde yazılmış olabilir. Donanım seviyesinde yazılmış olabilir; buna firmware ya da gömülü (embedded) denir. En üstte, uygulama seviyesinde, sistemin sürekliliğini sağlamak için yazılmış olabilir; bunlara sistem uygulaması (system application) denir. Bunların yanında kullanıcının işlerini görmesi için yazılmış uygulama programları vardır.

Bu kadar çok bilgisayar sisteminin bulunması, arkada depolama ve ağ olması, bunların birbiriyle konuşması ve belleklerin her geçen gün büyümesinin temel nedeni, ihtiyaç duyduğumuz işlerin daha etkin, daha hızlı ve daha başarılı yapılmasıdır. Bilgisayar sistemi kullanmanın amacı kendi işlerimizi gördürmektir. İşletim sistemi bu arada bir aracıdır: işleri daha rahat gördürmemizi, donanım bilgisine doğrudan sahip olmadan donanımı en etkin şekilde kullanmamızı sağlar.

### 4.3 Kaynak yöneticisi olarak işletim sistemi

Bu açıdan bakıldığında işletim sistemi bir kaynak yöneticisidir, çünkü donanım birçok kaynaktan oluşur:

- İşlemci en temel kaynaktır, ama tek başına yeterli değildir.
- Bellek olmadan program ve veri saklanamaz.
- İkincil depolama (secondary storage) disk, CD ya da USB olabilir.

İkincil depolamada duran bir veri ya da program parçasının orada durması, çalıştırılma açısından kimseye fayda sağlamaz. Programın belleğe gelmesi gerekir. İşletim sistemi programı belleğe getirir; işlemci de bellekten o programa ait komut (instruction) kodlarını çalıştırmaya başlar ve bu komutlar ihtiyaç duydukları veriye erişir.

## 5. İşletim sisteminin hedefleri

Slayttaki üç hedef şunlardır (ekrandan, 00:45:00):

- Execute user programs and make solving user problems easier.
- Make the computer system convenient to use.
- Use the computer hardware in an efficient manner.

### 5.1 Programları çalıştırmak ve problem çözümünü kolaylaştırmak

Hoca bunu "hello world" örneğiyle anlattı. Yeni bir programlama dili öğrenilirken ilk örnek genelde "hello world"dür. Python'da, C'de ya da başka bir dilde, ekrana çıktı gönderen anahtar kelime (C'de `printf`, Python'da `print`) kullanılır, tırnak içine "hello world" yazılır ve yazı ekranda çıkar. Programcı da dili kullanmaya başladığını düşünür.

Ama arka tarafta bu yazının ekranda istenen konumda çıkabilmesi için donanımın düzgün programlanmış ve yönetiliyor olması, ekrana yazılması istenen verinin donanımdaki ilgili yere düzgün aktarılıp görüntülenmesi gerekir. Bunların hepsi işletim sistemiyle sağlanır. Hocaya göre kullanılan donanımda böyle bir işletim sistemi yoksa tek satırlık "hello world" programı bile arka planda abartısız birkaç yüz satırdan birkaç bin satıra kadar çıkabilir.

İşletim sistemi böylece programları çalıştırmayı kolaylaştırır ve bazı donanım ayrıntılarıyla, kaynakların nasıl kullanıldığıyla doğrudan ilgilenmememizi sağlar.

> **Hocanın vurgusu:** Bilgisayar mühendisi arka planda neler olduğunu bilmek zorundadır. Tasarım, onu çalıştıracak yapıyla uyumlu yapılırsa performans artar.

### 5.2 Rahat kullanım

İkinci hedef birinciyi tamamlar: bilgisayar sistemini rahat kullanılır hale getirmek. Başlangıçta yalnız alfanümerik ekranlar vardı. Sonra grafik ekranlar çıktı, grafik ekranı kullanmak için fare geldi. Ardından ekrana dokunulabilir oldu; tabletlerde neredeyse yalnız parmakla istenen yere gidilir. Yani donanımın ilerlemesi tek başına yeterli değildir; o donanımı kolay kullanılır hale getirmek de önemlidir.

### 5.3 Donanımı verimli kullanmak: katalizör benzetmesi

Üçüncü hedef, bunlar yapılırken donanımın verimli kullanılmasıdır. Hoca işletim sistemini bir katalizöre benzetti. Katalizör kimyasal reaksiyona girer; kalitesi, reaksiyon sonrasında kütlesinin başlangıçtaki miktarına ne kadar yakın olduğundan anlaşılır. Yakınsa reaksiyonu başlatmış ve aradan çekilmiş demektir.

İşletim sistemi için de benzer durum geçerlidir: donanımda çalıştığı "anlaşılmamalıdır". İşletim sistemi de bir program olduğundan bellek, işlemci ve disk kullanır. Bunları ne kadar az kullanırsa, bunlara ne kadar az ihtiyaç duyarsa sistemdeki kaynakları kullanıcı programlarına o kadar çok kullandırabilir.

## 6. Bilgisayar sisteminin dört bileşeni

### 6.1 Bileşenler

Bir bilgisayar sistemi temel olarak dört unsurdan oluşur:

- **Donanım:** En temel kaynaklar işlemci, bellek ve çevre birimleridir. Çevre birimleri verileri kalıcı olarak saklayan disk türü birimler, birden fazla bilgisayarın haberleşmesini sağlayan ağ bağlantı kartları ya da ekran, klavye, fare ve dokunmatik ekran gibi giriş-çıkış birimleri olabilir.
- **İşletim sistemi:** Donanımın çeşitli uygulamalar ve kullanıcılar arasında kullanımını kontrol eder ve koordine eder ("controls and coordinates use of hardware among various applications and users"). Hem donanımın kendi arasındaki etkileşimi hem de üzerinde uygulamaların çalışmasını düzenler.
- **Uygulama programları:** Kelime işlemci, derleyici, web tarayıcı, veritabanı, video oyunu ya da uzaktan erişimle video konferans yapmayı ve ders anlatmayı sağlayan sistemler gibi sayısız örnek verilebilir.
- **Kullanıcılar:** İnsanlar, makineler ve diğer bilgisayarlar.

### 6.2 Kullanıcı kavramının genişlemesi

Çok yakın zamana kadar kullanıcı denince yalnız insanlar düşünülürdü. Artık bilgisayar sistemlerinin belki insanlardan daha çok kullanıcısı makineler ve diğer bilgisayar sistemleridir. Makineden makineye iletişim (machine-to-machine) vardır. Özellikle nesnelerin interneti (Internet of Things) ve ondan önceki kablosuz algılayıcı ağları düşünüldüğünde, oradaki algılayıcılar (sensor) ve eyleyiciler (actuator) insan etkileşimine gerek olmadan bir noktadan başka bir noktaya ya ham veri ya da o ham veriden elde edilmiş sonuçları taşır. Bunlardan daha anlamlı veriler elde edilir, geri besleme oluşur, sonuçta bir karar verilip bir iş yapılır.

Eskiden bu döngünün içinde yalnız insan vardı: mesaj insana gelir, insan ne yapılacağına karar verip ilgili mekanizmayı tetiklerdi. Artık makineler makinelerle, bilgisayarlar bilgisayarlarla konuşur; bu da işletim sistemlerinin ve üzerlerindeki uygulamaların birbiriyle konuşması demektir.

### 6.3 Katmanlı şekil ve "çekirdek" adı

Slayttaki şekil dört bileşenin ilişkisini katmanlar halinde gösterir (ekrandan, 00:55:00). Aşağıdan yukarıya:

```text
user 1    user 2    user 3    ...    user n
   |         |         |               |
compiler  assembler  text editor ... database system
        system and application programs
              operating system
              computer hardware
```

Her kullanıcı bir sistem ya da uygulama programıyla etkileşir (şekilde çift yönlü oklar). Programlar işletim sisteminin, işletim sistemi de donanımın üstünde durur; işletim sistemi donanımı tamamen sarar.

Hoca bunu bir meyve benzetmesiyle anlattı: bir elmayı, şeftaliyi ya da eriği ortadan ikiye kestiğinizde içinde bir çekirdek vardır. Ortadaki bilgisayar donanımını bu çekirdek gibi düşünün; işletim sistemi onu sarar. Donanımı saran ve sonrasında derleyici, assembler, metin editörü, veritabanı sistemi gibi sistem ve uygulama programlarını kullandırmayı sağlayan bu temel kısma bu benzetme yüzünden çekirdek (kernel) denir.

### 6.4 Tek kullanıcıdan çok kullanıcıya

İlk çıkan sistemler tek kullanıcılıydı. Hemen ardından bu sistemlerin maliyeti yüzünden onları birden fazla kullanıcıya nasıl kullandırabileceğimiz araştırılmaya başlandı ve belli bir noktaya gelindi. Ancak 1980'li yıllarda kişisel bilgisayarların çıkmasıyla yeniden tek kullanıcıya dönüldü. Bugün etraftaki bütün sunucular, servis veren donanımlar, hatta masaüstü bilgisayarların kendisi bile birden fazla kullanıcıyı destekler. Yani başta hızla gelinen yer, maliyet, uygulanabilirlik ve ihtiyacın insanlar tarafından anlaşılması gibi nedenlerle sekteye uğramış, gecikmelerden sonra yeniden aynı noktaya gelinmiştir.

## 7. İşletim sistemi ne yapar? Bakış açısına göre tanım

Slayttaki ilk cevap "depends on the point of view", yani hangi açıdan baktığınıza bağlıdır.

- **Kullanıcı açısı:** "Users want convenience, ease of use and good performance." Kullanıcı sistemin hızlı, kesintisiz ve kolay kullanılır olmasını ister. Arka tarafta kaynakların ne kadar etkin kullanıldığı onu ilgilendirmez.
- **Paylaşılan sistem açısı:** Paylaşılan bir bilgisayar sistemi aslında bir sunucudur. Donanım görüntüsünden ötürü özgün adı mainframe'dir; bunun küçültülmüş hali minicomputer'dır. Böyle bir sistem kendisine bağlanıp aynı anda kullanmak isteyen bütün kullanıcıları memnun etmek zorundadır. Her kullanıcı kolay kullanım ve iyi performans istediği için sistemin donanım performansının kullanıcılar arasında her birini memnun edecek şekilde düzgün paylaştırılması gerekir.
- **Kullanıcıya ayrılmış sistemler:** İş istasyonları (workstation) günümüzde de geçer. Hocaya göre bugün grafik kartlarının, işlemcilerin, belleklerin ve disklerin performansı düşünüldüğünde dizüstü ve masaüstü bilgisayarlar bile iş istasyonu düzeyinde güce sahiptir.
- **Mobil cihazlar:** Bir yandan işlerin masaüstü ve dizüstündeki gibi hızlı yapılması, öte yandan pilin uzun süre şarj edilmeden dayanması beklenir.

Bütün bu senaryolarda işletim sistemi, donanımı saran (enkapsüle eden) bir temel çekirdek ve onun etrafındaki genişlemiş bir katman gibidir, ama kullanım senaryosuna göre farklı ölçütlerle davranmak zorundadır. Bu yüzden işletim sistemi farklı bakış açılarından farklı tanımlanabilir. Her durumda geçerli olan tanım şudur: işletim sistemi bir **kaynak yöneticisidir** ve bu kaynakların yönetimi sırasında ortaya çıkan **çatışmaların çözümleyicisidir**.

> **Ek bilgi (derste anlatılmadı):** Silberschatz'ın kitabında bu iki rol büyük olasılıkla "resource allocator" (kaynak paylaştırıcı) ve "control program" (programların yürütülmesini denetleyip hataları ve uygunsuz kullanımı önleyen program) olarak geçer. Kitapta çekirdek (kernel) büyük olasılıkla bilgisayarda her zaman çalışan tek program olarak tanımlanır; geri kalanlar sistem programları ya da uygulama programlarıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:45:26): İkincil depolama (secondary storage) ne olabilir ve oradaki bir program nasıl çalıştırılır?

> **Cevap (derste verildi):** Disk, CD ya da USB olabilir. Orada duran program çalıştırılamaz; işletim sistemi programı belleğe getirir, işlemci de o programın komutlarını bellekten çalıştırır.

**Soru 2** (derste sözlü, 00:49:16): Bir katalizörün kalitesi nereden anlaşılır ve bu işletim sistemine nasıl uyarlanır?

> **Cevap (derste verildi):** Reaksiyon sonrasında kütlesi başlangıçtaki miktarına ne kadar yakınsa katalizör o kadar iyidir. İşletim sistemi de işlemci, bellek ve diski ne kadar az kullanırsa kullanıcı programlarına o kadar çok kaynak bırakır.

**Soru 3** (derste sözlü, 00:43:07): Windows Registry bir veri yapısı mıdır?

> **Cevap (derste verildi):** Evet; anahtar-değer biçiminde, üzerinde arama, ekleme, güncelleme ve silme yapılabilen basitleştirilmiş bir veritabanıdır.

**Soru 4** (ekrandan, 00:55:00): Bilgisayar sisteminin dört bileşeni nelerdir ve katmanlı şekilde nasıl sıralanır?

> **Cevap (derste verildi):** Aşağıdan yukarıya bilgisayar donanımı, işletim sistemi, sistem ve uygulama programları, kullanıcılar.

## Dersin Toparlaması

Bu ilk derste işletim sisteminin ne olduğu ve neden gerekli olduğu üzerinde duruldu. İşletim sistemi kullanıcı ile donanım arasında aracılık eden bir programdır; programları çalıştırmayı ve problem çözmeyi kolaylaştırmak, sistemi rahat kullanılır kılmak ve donanımı verimli kullanmak gibi üç hedefi vardır. Bilgisayar sistemi donanım, işletim sistemi, sistem ve uygulama programları ve kullanıcılar olmak üzere dört bileşenden oluşur; donanımı saran temel kısım meyve çekirdeği benzetmesiyle "kernel" adını alır. Kullanıcılar artık yalnız insanlar değil, makineler ve diğer bilgisayarlardır.

İşletim sisteminin ne yaptığı bakış açısına bağlıdır: kullanıcı rahatlık ve performans, paylaşılan sistem adil paylaşım, mobil cihaz pil ömrü ister. Ama her durumda geçerli tanım, işletim sisteminin bir kaynak yöneticisi ve kaynak çatışmalarının çözümleyicisi olduğudur. Bir sonraki derste birinci bölümün kalan başlıklarından devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
