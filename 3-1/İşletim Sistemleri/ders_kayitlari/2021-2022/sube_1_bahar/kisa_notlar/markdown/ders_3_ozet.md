# Ders 3 Çalışma Özeti

## Genel Konular

- Dersin tarihi 16 Mart 2022 Çarşamba. Ders Zoom üzerinden çevrim içi yapıldı; hoca Silberschatz "Operating System Concepts" (9. baskı) Bölüm 2 slaytlarını paylaştı.
  - Asıl anlatım yaklaşık 00:06:47'de başlar. 01:00:26 ile 01:17:31 arası ara verildi.
  - Slayt 2.4'ten 2.54'e kadar işlendi (servisler, sistem çağrıları, sistem programları, tasarım, yapılar, hata ayıklama, önyükleme).
- İşletim sistemi servisleri (operating system services)
  - Kullanıcıya yardımcı servisler: kullanıcı arayüzü (CLI, GUI, batch), program yürütme, G/Ç işlemleri, dosya sistemi işlemleri, haberleşme (paylaşımlı bellek ve mesaj geçirme), hata algılama.
  - Sistemin verimli çalışması için servisler: kaynak tahsisi (resource allocation), muhasebe (accounting), koruma ve güvenlik (protection and security).
- Kullanıcı arayüzleri
  - Komut satırı yorumlayıcısı (CLI, shell): komutları alıp yürütür; yerleşik komutlar ya da kullanıcının yazdığı programlar çalıştırılabilir.
  - Grafik arayüz (GUI): masaüstü benzetmesi, simgeler, fare; Xerox PARC'ta ortaya çıktı. Dokunmatik ve sesli arayüzler.
- Sistem çağrıları (system calls)
  - Kullanıcı alanı (user space) ile çekirdek alanı (kernel space) arasındaki geçiş noktası.
  - Programlar sistem çağrılarına genellikle bir API üzerinden ulaşır: Win32 API, POSIX API, Java API.
  - Dosya kopyalama örneğinde sistem çağrısı dizisi.
  - Sistem çağrısı numarası ve sistem çağrısı arayüzünün tuttuğu indeksli tablo.
  - Parametre geçirme yöntemleri: yazmaçlar (register), bellekte blok/tablo, yığın (stack).
- Sistem çağrısı türleri: süreç kontrolü, dosya yönetimi, aygıt yönetimi, bilgi bakımı (information maintenance), haberleşme, koruma.
- Örnek sistemler: MS-DOS (tek görevli) ve FreeBSD (çok görevli, `fork` + `exec`).
- Sistem programları (system programs): dosya yönetimi, durum bilgisi, dosya değiştirme, programlama dili desteği, program yükleme ve yürütme, haberleşme, arka plan servisleri, uygulama programları.
  - Derleme aşamaları: ön işleme, derleme, çeviri (assembly), bağlama.
- İşletim sistemi tasarımı ve gerçeklenmesi: kullanıcı ve sistem hedefleri, politika (policy) ile mekanizmanın (mechanism) ayrılması, gerçekleme dilleri, öykünme (emulation).
- İşletim sistemi yapıları: basit yapı (MS-DOS), geleneksel UNIX (monolitik), katmanlı yaklaşım, mikroçekirdek (Mach), yüklenebilir çekirdek modülleri (Solaris, Linux), hibrit sistemler (macOS, iOS, Android).
- İşletim sisteminde hata ayıklama: günlük dosyaları, core dump, crash dump, performans ayarlama, Kernighan yasası.
- İşletim sistemi üretimi (SYSGEN) ve sistem önyüklemesi (boot): firmware ROM, bootstrap loader, boot block, GRUB.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kullanıcı alanından çekirdek alanına geçiş yalnız sistem çağrılarıyla olur.
  - Program doğrudan diske erişemez; `fopen`, `fread`, `printf` gibi çağrılar arka planda sistem çağrılarına (`open`, `read`, `write`) dönüşür.
  - Kullanıcı kipinde (user mode) çalışan bir komut istemcisinden çalışan sistemin kendi diskini biçimlendirmeye çalışınca işletim sistemi "erişim reddedildi" der; çekirdek bu isteği geri çevirir.
- Accounting, günlük tutma (logging) ile karıştırılmamalıdır.
  - Accounting yalnız kaynak kullanımının kaydıdır: hangi kullanıcıya ne kadar kaynak verildi, ne kadarı boş.
- Kitaptaki sistem çağrısı adları genel (jenerik) adlardır. Örneğin `write` ekrana, dosyaya ve ağa yazmak için aynı genel adla anılır.
- Çağıran program sistem çağrısının nasıl gerçeklendiğini bilmek zorunda değildir; yalnız API kurallarına uymalıdır. Ayrıntılar API tarafından programcıdan gizlenir.
- Kernel içindeki servisler ile Windows'taki "Hizmetler" (services) karıştırılmamalıdır.
  - Windows'taki hizmetler kullanıcı tarafında çalışan sistem programlarıdır. Gerçekten çekirdekte olan servislere kullanıcı doğrudan erişemez.
  - Görev Yöneticisi (Task Manager) bir servis ya da sistem çağrısı değil, sistemle gelen bir sistem programıdır.
- Linux bir işletim sistemi değil, bir çekirdektir. Ubuntu, Debian, Pardus bu çekirdeğin üzerine kurulmuş işletim sistemleridir.
- Modüler tasarımda bileşenlerin kendi içinde tutarlılığı yüksek, birbirine bağımlılığı (coupling) düşük olmalıdır.
- Kod sade yazılmalıdır. Hata ayıklama, kodu yazmaktan zordur; çok karmaşık yazılan kodun hatasını ayıklamak da zor olur.
- Önyükleme sırası bilinmelidir: güç düğmesi, ROM'daki bootstrap loader, çekirdeğin belleğe yüklenmesi, sistemin çalışmaya başlaması.
- Duyurular: laboratuvar uygulamaları ve değerlendirme biçimi ders sonunda duyuruldu.

## Kısa Tekrar Notları

- İşletim sistemi, programların yürütülmesi ve kullanıcılara hizmet için bir ortam sunar.
- Kullanıcı arayüzü türleri: CLI, GUI, batch. Birçok sistem hem CLI hem GUI içerir (Windows, macOS'ta Aqua, Linux'ta GNOME/KDE/CDE).
- Haberleşmenin iki modeli: paylaşımlı bellek (shared memory) ve mesaj geçirme (message passing).
- Koruma: sistem kaynaklarına her erişimin denetlenmesi. Güvenlik: dışarıdan gelenlere karşı kimlik doğrulama (authentication) ve yetkilendirme (authorization).
- Sistem çağrıları genellikle C/C++ ile yazılır ve API üzerinden kullanılır.
- `read` çağrısı: dosya tanımlayıcısı, okunan verinin konacağı tampon (RAM'de), okunacak bayt sayısı. Dönüş: okunan bayt sayısı (başarılı), 0 (dosya sonu), -1 (hata).
- Sistem çağrısı arayüzü, sistem çağrısı numaralarına göre indekslenmiş bir tablo tutar.
- Parametre geçirmede tablo yöntemi: parametreler bellekte bir blokta tutulur, bloğun adresi bir yazmaçla geçirilir (ekrandan, 00:50:00).
- `fork`: sürecin birebir kopyasını oluşturur. `exec`: süreç içine yeni bir program yükler.
- FreeBSD'de süreç çıkış kodu: 0 hata yok, 0'dan büyük hata kodu (ekrandan, 01:00:00).
- MS-DOS: tek görevli, tek bellek alanı, program bitince kabuk yeniden yüklenir.
- Sistem programları kullanıcının işletim sistemine bakışını belirler; çoğu kullanıcı doğrudan sistem çağrısını değil sistem programlarını görür.
- Derleyici geniş kavramdır: ön işleme (`.c` → `.i`), derleme (`.i` → `.s`), çeviri (`.s` → `.o`) derleyicinin içindedir; bağlayıcı (linker) ayrı bir bloktur.
- Politika "ne yapılacağı", mekanizma "nasıl yapılacağı" sorusudur; ayrılmaları esneklik sağlar.
- Katmanlı yaklaşımda katman 0 donanım, katman N kullanıcı arayüzüdür; her katman yalnız alt katmanların hizmetlerini kullanır.
- Mikroçekirdek: çekirdek küçük tutulur, modüller mesaj geçirme ile haberleşir. Artısı: güvenilir, güvenli, kolay taşınır ve genişletilir. Eksisi: kullanıcı ve çekirdek alanı arası yoğun haberleşmeden doğan performans kaybı.
- Yüklenebilir çekirdek modülleri nesne yönelimli bir yaklaşım kullanır; katmanlı yapıya benzer ama daha esnektir.
- Core dump: uygulama hatasında sürecin belleği. Crash dump: işletim sistemi hatasında çekirdek belleği.
- Bootstrap loader ROM ya da EEPROM'da durur; çekirdeği bulur, belleğe yükler ve başlatır. GRUB birden fazla çekirdek arasından seçim yaptırır.

## Detaylı Açıklamalar

- **Kullanıcı arayüzlerinin gelişimi.** İlk bilgisayarlarda delikli kartlar ve toplu (batch) işlem vardı; işleri bir operatör sırayla çalıştırır, sonuçlar yazıcı çıktısı gibi yollarla verilirdi. Sonra komut satırı arayüzleri (Linux'ta shell, Windows'ta MS-DOS komut ortamı) geldi ve kullanıcı bilgisayarı operatör olmadan kullanabildi. Bu ortamlarda aynı anda tek bir iş yapılır. Hoca, MS-DOS gibi bir sistemle açılan bilgisayarda diske çok daha fazla yetkiyle erişilebildiğini, eski disk düzenleme ve bozuk sektör onarma programlarının bu ortamda çalıştığını anlattı. Ardından çalışan Windows'ta komut istemcisinden sistem diskini biçimlendirmeyi denedi; işletim sistemi kullanıcı kipindeki bu isteği yetersiz yetki nedeniyle reddetti. Günümüzde GUI hem görsel kolaylık hem aynı anda birden fazla iş yapabilme sağlar.
- **Program yürütme.** Programın çalışması için önce derlenmesi, gerekirse bağlanması (linker), sonra yükleyici (loader) ile belleğe alınması gerekir. Yürütme sırasında olağan ya da olağan dışı bir sonlanma (exception, interrupt) olursa işletim sistemi bunu bildirmelidir.
- **Paylaşımlı bellek ve mesaj geçirme.** Hoca paylaşımlı belleği bir posta kutusuna benzetti: bir program veriyi ortak bir bellek bölgesine koyar, başka bir program oradan alır (örneğin metin düzenleyici ile yazdırma yazılımının aynı veriyi kullanması). Mesaj geçirmede ise veri bir yerden bir yere mesaj olarak aktarılır; aynı bilgisayardaki bir Java uygulamasının bir veritabanına bağlanması buna örnektir. İki yöntem birlikte de kullanılabilir.
- **Sistem çağrısı akışı.** Kullanıcı C'de `printf` yazdığında standart C kütüphanesi bunu `write` sistem çağrısına çevirir, sistem çekirdek kipine geçer, `write` ile ilgili servisler çalışır ve ekranda çıktı görülür. Kitaptaki "A View of Operating System Services" şemasında (ekrandan, 00:30:00) en altta donanım, onun üstünde servisleri içeren işletim sistemi, onun üstünde sistem çağrıları, en üstte kullanıcı arayüzleri (GUI, batch, command line) ve kullanıcı/sistem programları vardır. Sistem çağrıları katmanının üstü kullanıcı alanı, altı çekirdek alanıdır.
- **Dosya kopyalama örneği** (ekrandan, 00:40:00). Girdi dosyasının adı alınır (ekrana istem yazılır, girdi kabul edilir), aynı şey çıktı dosyası için yapılır. Girdi dosyası açılır; yoksa iptal (abort) edilir. Çıktı dosyası oluşturulur; varsa iptal edilir. Okuma başarısız olana kadar döngüde girdi dosyasından okunur ve çıktı dosyasına yazılır. Çıktı dosyası kapatılır, ekrana tamamlandı mesajı yazılır ve program olağan biçimde sonlanır. Hoca ilk iki adımın sırasının yer değiştirebileceğini söyledi.
- **Parametre geçirme.** Kullanıcı alanında fonksiyon çağrısında program sayacı ve CPU durumu yığına konur. Sistem çağrısında parametreler yazmaçlarda, bellekte bir blokta ya da yığında tutulabilir. Yazmaç kullanmak hızlıdır ama yazmaç sayısı sınırlıdır; 8086'da az yazmaç vardır, ARM gibi işlemcilerde çok daha fazladır. Tablo yöntemine ait şekilde (ekrandan, 00:50:00) kullanıcı programı parametreleri X adresindeki bir blokta tutar, X adresini bir yazmaca yükler ve 13 numaralı sistem çağrısını yapar; işletim sistemindeki 13 numaralı çağrının kodu parametreleri X tablosundan kullanır.
- **Sistem çağrısı türleri.** Süreç kontrolü (oluşturma, sonlandırma, yükleme, yürütme, özellik okuma/atama, bekleme, bellek ayırma ve serbest bırakma, hata durumunda bellek dökümü, adım adım yürütme, paylaşılan verilere kilit), dosya yönetimi (oluşturma, silme, açma, kapama, okuma, yazma, özellik atama), aygıt yönetimi (aygıtı isteme/bırakma, okuma, yazma, yeniden konumlama, özellik okuma/atama), bilgi bakımı (saat/tarih, sistem verisi, süreç/dosya/aygıt özellikleri), haberleşme (bağlantı oluşturma/silme, mesaj geçirme modelinde send/receive, istemci-sunucu, paylaşımlı bellek bölgelerine erişim, uzak aygıt bağlama) ve koruma (kaynak erişim denetimi, izin verme/geri alma). Windows'ta `CreateProcess`, `ExitProcess`; UNIX'te `fork`, `exit` gibi karşılıklar vardır. Hoca, `malloc`, `calloc`, `realloc`, `free` gibi API fonksiyonlarının arka planda bellek ayırma sistem çağrılarına bağlandığını belirtti.
- **MS-DOS ve FreeBSD.** MS-DOS tek görevlidir: sistem açılınca kabuk çağrılır, bir program çalıştırılınca belleğe yüklenir, program bitince kabuk yeniden yüklenir; süreç oluşturulmaz. FreeBSD bir UNIX türevidir ve çok görevlidir (ekrandan, 01:00:00): kullanıcı oturum açınca seçtiği kabuk çalışır, kabuk `fork()` ile süreç oluşturur, `exec()` ile programı sürece yükler; kabuk sürecin bitmesini bekler ya da kullanıcı komutlarına devam eder. Bellekte çekirdek, yorumlayıcı ve birden fazla süreç (B, C, D) ile boş bellek aynı anda bulunur.
- **Sistem programları ve derleme aşamaları.** Sistem programları geliştirme ve yürütme için uygun bir ortam sunar. Hoca dosya özellikleri penceresini, kayıt defterini (registry), disk temizleme aracını örnek verdi. Derleyici ile assembler farkı sorusunda derleyicinin daha geniş bir kavram olduğunu anlattı ve `gcc test.c -save-temps -o my_test` ile ara dosyaları gösterdi (ekrandan, 01:30:00): ön işlemede makrolar ve `#include` yerine yazılır (`.i`), derlemede assembly koduna dönüştürülür (`.s`), çeviride makine koduna geçilir (`.o`), bağlamada `.o` dosyaları birleştirilip çalıştırılabilir dosya oluşturulur. Örnekte kaynak ve nesne dosyası yaklaşık 1 KB iken çalıştırılabilir dosya 125 KB idi.
- **Arka plan servisleri.** Bazı sistem programları açılışta başlar ve kapanışa kadar çalışır, bazıları bir kez çalışıp sonlanır (ekran koruyucu, disk denetimi, süreç zamanlama, hata günlüğü, yazdırma). Bir hizmeti kapatmak, onu kullanan birçok uygulamanın beklenen yanıtı alamamasına yol açabilir.
- **Tasarım ve gerçekleme.** İşletim sistemi tasarımı tam "çözülebilir" bir problem değildir, ama başarılı olmuş yaklaşımlar vardır (ekrandan, 01:35:00). Tasarım hedef ve belirtimlerin tanımlanmasıyla başlar, donanım ve sistem türünden etkilenir. Kullanıcı hedefleri: kullanımı ve öğrenmesi kolay, güvenilir, güvenli, hızlı. Sistem hedefleri: tasarımı, gerçeklemesi ve bakımı kolay, esnek, güvenilir, hatasız, verimli. İlk sistemler assembly ile yazıldı, sonra ALGOL, PL/1, B, C ve C++ kullanıldı; sistem programları Perl, Python ya da kabuk betikleriyle yazılabilir. Yüksek seviyeli dil taşımayı kolaylaştırır ama yavaşlık getirebilir. Öykünme (emulation) işletim sisteminin kendi donanımı olmayan bir donanımda çalışmasını sağlar.
- **Yapılar.** MS-DOS'ta uygulama programları bile BIOS aygıt sürücülerine ve donanıma doğrudan erişebilir. Geleneksel UNIX'te sistem programları ve çekirdek ayrıdır; çekirdekte sistem çağrısı arayüzünün altında dosya sistemi, CPU zamanlama, sanal bellek gibi servisler, altta donanım denetleyicileri vardır. Katmanlı yaklaşımda (ekrandan, 01:45:00) her katman bir üstünden istek alıp bir altına iletir; hoca bunu yazılım mühendisliğindeki MVC örüntüsüne benzetti. Mikroçekirdek yalnız asgari servisleri içerir. Yüklenebilir modüllerde (ekrandan, 01:50:00) her çekirdek bileşeni ayrıdır, bilinen arayüzlerle konuşur ve gerektiğinde çekirdeğe yüklenir; Solaris'te çekirdeğin etrafında zamanlama sınıfları, dosya sistemleri, yüklenebilir sistem çağrıları, çalıştırılabilir biçimler, STREAMS modülleri, çeşitli modüller, aygıt ve veri yolu sürücüleri bulunur (ekrandan, 01:55:00). Hibrit sistemler performans, güvenlik ya da kullanılabilirlik ihtiyacına göre yaklaşımları birleştirir: Linux ve Solaris monolitik çekirdeğe dinamik modül ekler, Windows büyük ölçüde monolitiktir. Android, değiştirilmiş bir Linux çekirdeği üzerinde kütüphaneler (SQLite, openGL, libc vb.) ve Dalvik sanal makinesini içeren bir çalışma ortamı kullanır (ekrandan, 02:00:00).
- **Hata ayıklama ve performans.** İşletim sistemi hata bilgisini günlük dosyalarına yazar. Uygulama hatası core dump, işletim sistemi hatası crash dump üretir (ekrandan, 02:05:00). Hoca Görev Yöneticisi'nden bir süreç için döküm dosyası oluşturup içinde süreç kimliği, değişkenler, yığın ve öbek bellek bilgisinin bulunduğunu anlattı. Performans ayarlama darboğazları kaldırarak yapılır; işletim sistemi sistem davranışını ölçen ve gösteren araçlar sunmalıdır (`top`, Windows Görev Yöneticisi, Solaris'te DTrace). Kernighan yasası: hata ayıklama kodu yazmaktan iki kat zordur; kodu olabildiğince zekice yazarsanız tanım gereği hatasını ayıklayacak kadar zeki değilsinizdir.
- **Sistem üretimi ve önyükleme.** İşletim sistemi bir makine sınıfı için tasarlanır ve her bilgisayar için yapılandırılmalıdır; SYSGEN programı donanım bilgisini toplayıp sisteme özel, daha verimli bir çekirdek üretir. Güç verildiğinde yürütme sabit bir bellek adresinden başlar; ilk önyükleme kodu firmware ROM'dadır (ekrandan, 02:15:00). Hoca ROM, PROM (bir kez programlanır), EPROM (morötesi ışıkla silinir) ve EEPROM (elektrikle silinir; günümüzde BIOS güncellemesi böyle yapılır) farkını anlattı. "Bootstrap" adı ayakkabı bağcığı benzetmesinden gelir. Bazen iki adımlı süreç vardır: ROM kodu sabit konumdaki boot block'u yükler, o da bootstrap loader'ı diskten yükler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
