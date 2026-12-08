# Ders 4 Çalışma Özeti: İşletim Sistemi Yapıları: Servisler, Sistem Çağrıları, Sistem Programları ve Çekirdek Mimarileri

## Genel Konular

- İşletim sistemi servisleri
  - İşletim sisteminin varlık sebebi, programların çalışabilmesi için gerekli altyapıyı ve servisleri sunmaktır.
  - Kullanıcıya yönelik servisler: kullanıcı arayüzü (CLI, GUI, batch), program çalıştırma, giriş/çıkış işlemleri, dosya sistemi işlemleri, haberleşme (paylaşılan bellek ya da mesajlaşma), hata tespiti ve hata ayıklama.
  - Sistemin verimli çalışması için servisler: kaynak tahsisi (CPU, ana bellek, dosya depolama, G/Ç cihazları), accounting (muhasebe), koruma ve güvenlik (ekrandan, 00:25:00).
- Kullanıcı arayüzleri
  - Komut satırı arayüzü (CLI, command interpreter, shell): klavyeyle komut girilen, metin tabanlı arayüz. sh, csh, ksh, zsh, bash gibi çok sayıda shell vardır; shell script ile if, for, while kullanılarak işler otomatikleştirilebilir.
  - Grafik arayüz (GUI): masaüstü metaforu, ikonlar, fare tıklamaları, sürükle-bırak. Fikir Xerox PARC'ta doğdu (ekrandan, 00:40:00). Dokunmatik ekranlarda gesture (parmak hareketleri) fare eylemlerinin karşılığıdır.
- Sistem çağrıları (system calls)
  - İşletim sisteminin servislerine açılan programlama arayüzüdür; çoğunlukla C ve C++ ile yazılır.
  - Programlar sistem çağrılarına doğrudan değil, bir API üzerinden erişir: Windows için Win32 API, UNIX/Linux/macOS için POSIX API, JVM için Java API (ekrandan, 00:45:00).
  - Sistem çağrısı arayüzü, çağrı numaralarıyla indekslenen bir tablo tutar; tablodaki değer çekirdekteki gerçek kodun adresidir (ekrandan, 00:55:00).
  - Sistem çağrısının çekirdeğe iletilmesi bir yazılım kesmesiyle (trap; ör. `syscall`, Intel'de `int`) yapılır; bu ayrıntı kütüphanenin içine gömülüdür.
- Sistem çağrısına parametre aktarma
  - Üç yöntem: yazmaçlar (register), bellekte bir blok/tablo ve adresinin bir yazmaçla aktarılması, yığın (stack) (ekrandan, 01:00:00).
  - Linux ve Solaris tablo (blok) yöntemini kullanır.
- Sistem çağrısı tipleri
  - Süreç kontrolü, dosya yönetimi, cihaz yönetimi, bilgi bakımı (information maintenance), haberleşme, koruma (ekrandan, 01:05:00 ve 01:15:00).
- Sistem programları
  - Program geliştirme ve çalıştırma için uygun ortam sağlayan programlar: dosya işlemleri, durum bilgisi (registry dahil), programlama dili desteği, program yükleme ve çalıştırma, haberleşme, arka plan servisleri, uygulama programları (ekrandan, 01:25:00).
- İşletim sistemi tasarımı ve gerçekleştirimi
  - İşletim sistemi tasarımının baştan sona tarif edilmiş tek bir çözümü yoktur; bazı yaklaşımlar zaman içinde başarılı olduğunu kanıtlamıştır.
  - Gerçekleştirim dilleri: ilk sistemler assembly, sonra Algol ve PL/1, bugün C ve C++. En alt seviye assembly, ana gövde C, sistem programları C, C++ ve betik dilleri (ekrandan, 01:30:00).
- İşletim sistemi yapıları
  - Basit yapı (MS-DOS), monolitik yapı (geleneksel UNIX), katmanlı yaklaşım, mikroçekirdek (Mach), yüklenebilir çekirdek modülleri (Linux, Solaris), hibrit sistemler (macOS: Mach + BSD).
- Hata ayıklama, performans, sistem üretimi ve açılış
  - Log dosyaları, core dump (uygulama belleği), crash dump (çekirdek belleği), Kernighan yasası.
  - Performans izleme araçları: Görev Yöneticisi, top, DTrace.
  - Sistem açılışı: bootstrap, boot loader (GRUB), çekirdeğin yüklenmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sistem çağrısı sınırı
  - Sistem çağrısı katmanı user mode ile kernel mode'u ayırır. Bu katmanın üstündeki her program (kullanıcı arayüzü, sistem programları, uygulamalar) işletim sisteminden yalnız sistem çağrısı yoluyla hizmet alabilir. Hoca bunun "bir kenara yazılıp unutulmaması" gerektiğini söyledi.
- printf aslında write'tır
  - printf, fwrite, puts ya da ağa yazan send, alt tarafta hep `write` sistem çağrısına iner; okuma tarafında gets, getchar ve receive `read`'e iner. Böylece alt seviyede bir birleştirme (unification) sağlanır.
- Kütüphane aracıdır
  - Uygulama read'i bir fonksiyon gibi çağırır. Kütüphane parametreleri paketler, yazılım kesmesi üretir, çekirdek işi yapar, kesme dönüşüyle (iret) kütüphaneye, sıradan `return` ile uygulamaya dönülür. Bu yüzden çekirdek güncellenince libc ve libc++ da güncellenmelidir.
- Parametreyi kullanıcı yığınından almak tehlikelidir
  - Çekirdek parametreleri kullanıcının yığınından okurken daha yüksek öncelikli bir donanım kesmesi gelirse dönüş adresi kullanıcının erişebildiği yığına yazılır. Bu güvenlik ve tasarım sorunu yüzünden yığın son tercihtir; tablo yöntemi en yaygın olandır.
- Accounting, loglama ve audit ayrı şeylerdir
  - Accounting: kim ne kadar CPU, bellek, disk, ağ kullandı; sınırlandırma (ör. ulimit). Loglama: özellikle hataların kaydı. Audit: olumlu ya da olumsuz her olayın (dosya açma, yazma, silme) kim tarafından ne zaman yapıldığının kaydı. Windows registry ise bunların hiçbiri değildir; bir anahtar-değer deposudur.
- Mikroçekirdeğin bedeli
  - Mikroçekirdek küçük, taşınabilir, hata ayıklaması kolay ve güvenilirdir; fakat user space ile kernel space arasında sürekli mesajlaşma (kesme) gerektirdiği için yavaştır. Bu yüzden macOS ve diğerleri modüler yapıya yönelmiştir.
- Kernighan yasası
  - Hata ayıklamak kodu yazmaktan iki kat zordur; kodu zekanızın sınırında yazarsanız onu ayıklayacak kadar zeki değilsinizdir. Kod sade tutulmalıdır.

## Kısa Tekrar Notları

- İşletim sisteminin birincil görevi: programların çalıştırılması için altyapı sunmak.
- Kullanıcı servisleri: UI, program çalıştırma, G/Ç, dosya sistemi, haberleşme, hata tespiti.
- Sistem servisleri: kaynak tahsisi, accounting, koruma ve güvenlik.
- Güvenliğin işletim sistemi tarafı: authentication (kimlik doğrulama), authorization (yetkilendirme), integrity (bütünlük).
- Sistem çağrısı katmanı: üstü user mode, altı kernel mode.
- Üç yaygın API: Win32, POSIX, Java API.
- `ssize_t read(int fd, void *buf, size_t count)`; `<unistd.h>`; okunan bayt sayısını, hatada -1 döndürür.
- Sistem çağrısı numarası, sistem çağrısı tablosunda indekstir.
- Çağrı yazılım kesmesiyle (trap) çekirdeğe geçer; kütüphane bunu gizler.
- Parametre aktarma: yazmaç (hızlı, sayısı sınırlı), blok/tablo (Linux, Solaris), yığın (en riskli).
- Sistem çağrısı grupları: süreç kontrolü, dosya, cihaz, bilgi bakımı, haberleşme, koruma.
- MS-DOS: tek görevli, süreç oluşturmaz, tek bellek alanı; komut yorumlayıcısının resident ve transient kısımları var.
- FreeBSD: çok görevli, çok kullanıcılı; shell `fork()` + `exec()` ile süreç başlatır; çıkış kodu 0 hatasız, 0'dan büyük hata kodu.
- Monolitik: her şey tek parça çekirdekte (geleneksel UNIX).
- Katmanlı: katman 0 donanım, katman N kullanıcı arayüzü; her katman yalnız alt katmanları kullanır.
- Mikroçekirdek (Mach): çekirdekte yalnız IPC, bellek yönetimi, CPU zamanlaması; dosya sistemi ve sürücüler user mode'da.
- Modüler: çekirdeğe çalışma anında modül yükle/çıkar (Linux: insmod, modprobe, rmmod).
- Hibrit: macOS = Mach + BSD + I/O kit + kernel extensions.
- core dump: uygulama belleği; crash dump: çekirdek belleği.
- Boot: firmware'deki bootstrap kodu, boot loader'ı (ör. GRUB) ya da doğrudan çekirdeği yükler.

## Detaylı Açıklamalar

- Servislerin iki grubu
  - Kullanıcıya yönelik servislerin başında kullanıcı arayüzü gelir; işletim sistemine hangi programın çalıştırılacağını söyleyebilmek gerekir. Program çalıştırma servisi, programın belleğe yüklenmesini, onu izleyecek veri yapılarının kurulmasını, komutlarının işlemcide çalışmasını ve programın normal mi hatalı mı bittiğinin bildirilmesini kapsar. Dosya sistemi, blok yapılı ikincil belleğin üzerine oturtulmuş mantıksal bir veri yapısıdır; işletim sistemi dosya oluşturma, silme, okuma, yazma, arama ve taşıma servislerini sunar. Hata tespiti donanım (CPU, bellek, G/Ç) ya da programın kendisinden kaynaklanan hataları fark edip raporlamayı ve hata ayıklama (satır satır çalıştırma, bir sistem çağrısına kadar çalıştırma) olanaklarını kapsar.
  - Sistemin kendi verimi için olan servislerde accounting öne çıkar. Bulut gibi paylaşımlı ortamlarda hangi kullanıcının ne kadar CPU, bellek, disk ve ağ kullandığı ücretlendirme ve adil paylaşım için gereklidir. Linux'ta ulimit ile kullanıcı başına süreç sayısı ve açık dosya sayısı sınırlandırılabilir. Hoca, arayüzü olduğu halde arka tarafı gerçekleştirilmemiş bir Windows sunucu kaynak sınırlama özelliğini örnek verdi.
  - Koruma, kullanıcıların ve aynı anda çalışan programların izin olmadan birbirinin dosyasına ve belleğine erişememesidir; donanım desteği gerekir ama işletim sisteminin bu donanımı doğru kullanması da şarttır. Güvenlik tarafında işletim sistemini ilgilendiren üç kavram authentication, authorization ve integrity'dir.
- Sistem çağrısının yolculuğu
  - Ekrandaki şemada (ekrandan, 00:55:00) kullanıcı uygulaması `open()` çağırır; sistem çağrısı arayüzü tablosunda i. girdiye bakılır ve kernel mode'daki `open()` gerçekleştirimine gidilir; iş bitince `return` ile arayüze, oradan uygulamaya dönülür. Hoca, şemada "return" görünse de çekirdekten dönüşün aslında kesme dönüşü (iret) olduğunu, uygulamaya dönüşün ise sıradan return olduğunu vurguladı.
  - Dosya kopyalama örneğinde (input dosyasından output dosyasına) dosya adlarının alınması, input dosyasının açılması (yoksa abort), output dosyasının oluşturulması (varsa abort; üzerine yazılmaz), okuma hatası olana kadar oku-yaz döngüsü, dosyanın kapatılması, ekrana tamamlandı mesajı ve normal sonlanma adımlarının hepsi birer sistem çağrısıdır. Hoca slayttaki akışta "write prompt to screen" ile "acquire input file name" adımlarının yer değiştirmesi gerektiğini söyledi (önce kullanıcıya sorulur, sonra ad alınır).
- Parametre aktarma yöntemleri
  - Yazmaç yöntemi en basit ve en hızlısıdır; 32 genel amaçlı yazmacı olan mimarilerde sorun çıkmaz (hocaya göre zaten iyi bir fonksiyon 3-5 parametre alır). Intel x86'da AX dönüş değeri için kullanıldığından geriye BX, CX, DX gibi az sayıda yazmaç kalır. Bu durumda parametreler bellekte bir yapıya (blok) yazılır ve yalnız adresi bir yazmaçla aktarılır. Bu yöntem yığınla aynı maliyettedir (store/load ile push/pop) ama çekirdeğin yığınını kullanıcıya açmadığı için daha güvenlidir.
- Yapılar
  - MS-DOS'ta (ekrandan, 01:20:00 ve 01:35:00) açılışta bellek kernel, komut yorumlayıcısı ve boş bellekten oluşur; program çalışınca komut yorumlayıcısının geçici (transient) kısmı silinir ve yerine süreç yüklenir, program bitince bu kısım yeniden yüklenir. Katmanlar iyi ayrılmamıştır: uygulama programı doğrudan ROM BIOS sürücülerine erişebilir. BIOS'ta desteği olmayan cihazların (ör. CD-ROM) sürücüleri MS-DOS içinde yer alır. Hoca bunu bugünkü Arduino ortamına ve sensör ağlarındaki cross-layer yaklaşımına benzetti.
  - Geleneksel UNIX iki parçadan oluşur: sistem programları ve çekirdek. Sistem çağrısı arayüzü ile donanım arayüzü arasındaki her şey (dosya sistemi, CPU zamanlaması, bellek yönetimi, G/Ç) tek parça çekirdektedir; buna monolitik mimari denir.
  - Mikroçekirdekte (ekrandan, 01:45:00) çekirdekte yalnız süreçler arası haberleşme, bellek yönetimi ve CPU zamanlaması kalır; uygulama, dosya sistemi ve cihaz sürücüsü user mode'dadır ve çekirdek üzerinden mesajlaşır. Hoca, user space dosya sistemlerinin bugün container (Docker) ortamlarında overlay dosya sistemleriyle çekirdeğe dokunmadan yalıtım sağlamak için kullanıldığını anlattı.
  - Modüler yapıda çekirdek, ihtiyaç duyulan işlevi çalışma anında modül olarak yükler (Linux'ta ZFS ya da NTFS desteği modprobe/insmod ile eklenir, rmmod ile çıkarılır). Her şey çekirdekte çalıştığından performans kaybı olmaz; hoca bunu akordeon gibi genişleyip daralan bir çekirdeğe benzetti.
  - macOS'un hibrit yapısında (ekrandan, 01:50:00) Aqua grafik arayüzü, Java, Cocoa, Quicktime ve BSD uygulama ortamları; çekirdek ortamında Mach ve BSD; altta I/O kit ve kernel extensions bulunur.
- Hata ayıklama ve açılış
  - İşletim sistemi donanımda ilk yüklenen program olduğu için onun hatalarını ayıklamak zordur; çökmede çekirdek belleği crash dump olarak diske yazılır ve özel araçlarla incelenir. Uygulamalar ise log ve audit dosyaları ile core dump üzerinden ayıklanır.
  - Bootstrap kodu firmware'dedir ve esnek değildir; belirli bir yerden kodu alıp çalıştırır. Araya bir boot loader konduğunda birden fazla çekirdek sürümü arasında seçim ve çekirdek parametrelerinin değiştirilmesi mümkün olur (ekrandan, 02:00:00).

<!-- BELİRSİZ: 01:48:30 civarında hoca Windows çekirdeğini tanımlarken altyazıda "macro square kernel" geçiyor; büyük olasılıkla "monolitik/makro çekirdek" anlamında. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
