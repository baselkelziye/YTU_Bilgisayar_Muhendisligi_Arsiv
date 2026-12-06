# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin tarihi 18 Ekim 2022 Salı. Ders çevrim içi yapıldı; ekranda Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* (9. baskı) slaytları ve köşede hocanın kamera görüntüsü var.
  - Asıl anlatım yaklaşık 00:11:30'da başlar. Öncesinde katılımcı beklenir.
  - 00:54:52 ile 01:05:47 arasında 10 dakikalık ara var.
  - Ders 1. bölümün sonundan (slayt 1.38) başlar, 2. bölümde tasarım ve gerçekleme slaytında (2.32 civarı) biter.
- Önceki dersin tekrarı: süreç yönetimi ve bellek yönetimi
  - Süreç yönetimi: süreçlerin oluşturulması ve sonlandırılması, hem kullanıcı hem sistem süreçleri için.
  - Bellek yönetimi: uygulamalar bellekten büyük olabilir; aynı anda bellekteki süreçler birbirini bozmadan çalışmalı; bellek doluyken yeni süreç gelince kimin, nasıl çıkarılacağına karar verilmeli.
- Depolama yönetimi ve dosya sistemi
  - İşletim sistemi farklı fiziksel depolama ortamları (yazmaç, önbellek, bellek, SSD, sabit disk, optik disk, manyetik bant) üzerinde tek tip (uniform) bir mantıksal görünüm sağlar.
  - Bu görünüm dosya sistemidir: bilgi dosyalarda, dosyalar hiyerarşik klasörlerde (directory) tutulur.
- Yığın depolama yönetimi (Mass-Storage Management) (ekrandan, 00:05:00)
  - Disk, belleğe sığmayan ya da uzun süre saklanması gereken veriler için kullanılır. Bilgisayarın toplam hızı disk alt sistemine ve algoritmalarına bağlıdır.
  - İşletim sisteminin görevleri: boş alan yönetimi (free-space management), depolama alanı ayırma (storage allocation), disk zamanlama (disk scheduling).
  - Üçüncül depolama (optik, manyetik bant) hızlı olmak zorunda değildir ama yine de yönetilmelidir. WORM (bir kez yaz, çok kez oku) ve RW ortamlar vardır.
- Depolama hiyerarşisinde hız ve önbellekleme
  - Yazmaç nanosaniyenin altında, önbellek ve ana bellek nanosaniyeler, SSD mikrosaniyeler, manyetik disk milisaniyeler mertebesindedir.
  - İşletim sistemi yalnız ana belleği doğrudan denetler; yazmaç ve önbellek donanım denetimindedir.
  - İşletim sistemi ve kütüphaneler yazılımsal önbellek/tampon kullanır (örneğin C kütüphanesindeki `printf` çıktısının tamponlanması, `fflush`).
- "A" verisinin diskten yazmaca taşınması ve tutarlılık (ekrandan, 00:25:00)
  - Veri sabit disk, ana bellek, önbellek ve yazmaçta aynı anda kopya olarak bulunabilir.
  - Çok işlemcili ortamda önbellek tutarlılığı (cache coherency) donanımda sağlanmalıdır. Dağıtık ortamda durum daha karmaşıktır.
- G/Ç alt sistemi
  - Donanım ayrıntıları kullanıcıdan gizlenir. Tamponlama (buffering), önbellekleme (caching), biriktirme (spooling) için bellek yönetimi; genel bir aygıt sürücüsü arayüzü; her donanım için sürücü.
- Koruma ve güvenlik (ekrandan, 00:30:00)
  - Koruma: süreçlerin ya da kullanıcıların işletim sistemi kaynaklarına erişimini denetleyen mekanizma.
  - Güvenlik: sistemin iç ve dış saldırılara karşı savunulması; kimlik doğrulama ile başlar.
  - Kullanıcı kimliği (Unix'te user ID, Windows'ta security ID), grup kimliği, "others" ve yetki yükseltme (privilege escalation).
- Çekirdek veri yapıları (ekrandan, 00:35:00 ve 00:40:00)
  - Tek yönlü, çift yönlü ve dairesel bağlı listeler; ikili arama ağacı (arama $O(n)$, dengeli ağaçta $O(\lg n)$); hash fonksiyonu ve hash haritası; bitmap.
- Bilgi işlem ortamları
  - Geleneksel ortam, mobil ortam (ekrandan, 00:45:00), dağıtık sistemler, istemci-sunucu, eşler arası (P2P) (ekrandan, 00:50:00), sanallaştırma.
- 2. bölüm: İşletim Sistemi Yapıları (ekrandan, 00:55:00)
  - İşletim sistemi servisleri: kullanıcı arayüzü, program çalıştırma, G/Ç işlemleri, dosya sistemi işlemleri, haberleşme, hata algılama; kaynak ayırma, hesap tutma (accounting), koruma ve güvenlik (ekrandan, 01:10:00 ve 01:15:00).
  - Kullanıcı arayüzü: komut satırı (CLI), grafik arayüz (GUI), toplu iş (batch) (ekrandan, 01:20:00).
  - Sistem çağrıları ve API'ler (Win32, POSIX, Java API) (ekrandan, 01:25:00); sistem çağrısı numarası ve tablosu; parametre aktarma yöntemleri.
  - Sistem çağrısı türleri: süreç denetimi, dosya yönetimi, aygıt yönetimi, bilgi bakımı, haberleşme, koruma (ekrandan, 01:30:00).
  - MS-DOS ve FreeBSD örnekleri (ekrandan, 01:35:00 ve 01:40:00).
  - Sistem programları.
  - İşletim sistemi tasarımı ve gerçeklenmesi: kullanıcı ve sistem hedefleri, mekanizma ve politika ayrımı (ekrandan, 01:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Dosya sistemi tamamen mantıksal bir organizasyondur
  - Uygulama geliştirici disklerin sektör/iz sayısı, yazma biçimi gibi fiziksel farklarıyla uğraşmaz; işletim sistemi tek tip bir yapı sunar.
- Boş alan yönetiminin önemi
  - Yazma ve silme işlemleri arada boşluklar bırakır. Bir dosya diskte ne kadar kesintisiz durursa o kadar az okumayla okunur; dağınık dosya, özellikle dönen disklerde gecikme yaratır.
- WORM ortamlar yeniden önemli
  - Fidye yazılımı (ransomware) saldırısına karşı yedeğin bir kez yazılıp değiştirilemeyen bir ortama alınması sistemi kurtarma şansı verir.
- Koruma ve güvenlik aynı şey değildir
  - Güvenlik daha çok dış tehditler ve yetkisiz erişimle, koruma sistem içindeki süreçlerin birbirinden yalıtılmasıyla ilgilidir.
- Eşzamanlı (concurrent) ve paralel farkı
  - Tek işlemcide süreçler arasında hızla geçiş yapmak eşzamanlılıktır; farklı işlemcilerde aynı anda çalıştırmak paralelliktir. İki durumda da süreçler yalıtılmalıdır.
- Bağlı listenin dizilere göre üstünlüğü
  - Çekirdek sürekli listeler tutar (bekleme kuyrukları, kaynağı kullananlar). Dizide araya ekleme ya da çıkarma tüm diziyi kopyalamayı gerektirir; bağlı listede yalnız adresler güncellenir.
- Sistem çağrısı bir API'dir, programcı çoğunlukla sarmalayıcı fonksiyonları kullanır
  - `open`, `read`, `write`, `close` gibi kütüphane fonksiyonları sistem çağrısının önünü ve arkasını sarar (wrapper).
- Mekanizma ve politika ayrımı
  - Mekanizma bir işin nasıl yapılacağı, politika neyin ne zaman yapılacağıdır.
- Hoca, 1. bölümün derste anlatılmayan son slaytlarının da konuya dahil olduğunu özellikle söyledi.

## Kısa Tekrar Notları

- Dosya sistemi: dosya + hiyerarşik klasör; fiziksel ortamdan bağımsız mantıksal görünüm.
- Disk için işletim sistemi görevleri: boş alan yönetimi, alan ayırma, disk zamanlama.
- Erişim süreleri kabaca: yazmaç < 1 ns; önbellek ve bellek ns; SSD µs; manyetik disk ms. Her basamakta yaklaşık $10^3$ kat.
- İşletim sistemi yalnız ana belleği yönetir; yazmaç ve önbellek donanımdadır.
- Çok işlemcili sistemde önbellek tutarlılığı donanımla sağlanır.
- G/Ç alt sistemi: tamponlama, önbellekleme, biriktirme; genel sürücü arayüzü; aygıt sürücüleri.
- Koruma: kaynak erişim denetimi. Güvenlik: iç ve dış saldırılara karşı savunma.
- Kullanıcı kimliği (UID/SID), grup kimliği, others; yetki yükseltme için daha yetkili kullanıcının bilgisi istenir.
- Çekirdek veri yapıları: tek/çift yönlü/dairesel bağlı liste, ikili arama ağacı ($O(n)$; dengeli $O(\lg n)$), hash haritası (çakışmada göz başına liste), bitmap.
- Mobil cihazlarda ek donanımlar (GPS, jiroskop) ve çok sayıda ağ arayüzü işletim sistemine ek iş getirir.
- İstemci-sunucu asimetriktir; P2P'de herkes eştir ama katılım için genellikle merkezi bir arama servisi kullanılır.
- Sanallaştırma desteği donanımdan işletim sistemine her seviyede gerekir (ikiden fazla mod biti).
- Servisler: kullanıcıya yardımcı olanlar (UI, program çalıştırma, G/Ç, dosya sistemi, haberleşme, hata algılama) ve sistemin verimli çalışması için olanlar (kaynak ayırma, accounting, koruma ve güvenlik).
- Sistem çağrısının numarası vardır; çekirdek bu numarayla sistem çağrısı tablosundan ilgili rutini bulur.
- Parametre aktarma: yazmaçla, bellekte blok/tablo adresiyle (Linux, Solaris), yığınla (push/pop).
- Windows `CreateProcess` / Unix `fork`; Windows `CreateFile` / Unix `open`.
- MS-DOS: tek görevli, süreç yaratılmaz, tek bellek alanı, komut yorumlayıcının bir kısmı program çalışırken bellekten çıkarılır.
- FreeBSD: çok görevli; kabuk `fork()` ile kopyasını oluşturur, `exec()` ile programı yükler; çıkış kodu 0 hatasız, 0'dan büyük hata.
- Tasarım: önce hedefler ve gereksinimler; kullanıcı hedefleri ve sistem hedefleri; mekanizma ve politika ayrımı.

## Detaylı Açıklamalar

- **Depolama yönetimi.** İşletim sistemi, iç yapısı ve çalışma mantığı birbirinden çok farklı depolama ortamlarını tek tip bir görünüm altında sunar. İki aynı tür disk bile sektör ve iz sayısı, yazmaya nereden başladığı gibi açılardan farklı olabilir. Bunun karşılığı dosya sistemidir: bilgi dosya adı verilen mantıksal birimlerde tutulur, dosyalar milyonlarca dosyanın tek bir yerde durmaması için klasörlerde, klasörler de başka klasörlerin içinde, yani hiyerarşik olarak düzenlenir.
- **Boş alan yönetimi.** Hoca bunu market alışveriş listesine benzetti: listeye sırayla madde yazarsınız, ev arkadaşınız iki maddeyi aldığını söyleyip siler; arada boşluklar oluşur ve yeni maddeyi sona mı araya mı yazacağınız sorusu çıkar. Diskte de yazma ve silme işlemleri arada boş parçalar bırakır. Disk erişimi yavaş olduğu için tek bayt değil blok (4K, 64K gibi) okunur ve devamının da okunacağı varsayılır. Bir dosyanın parçaları diskin farklı yerlerine dağılırsa, özellikle dönen disklerde okuma kafası bir yerden ötekine gider ve gecikme oluşur. Bu yüzden boş alanın iyi yönetilmesi önemlidir.
- **Üçüncül depolama ve WORM.** Bant gibi yavaş ortamlar ve bir kez yazılıp çok kez okunan WORM ortamlar eskiden yaygındı, sonra unutuldu, şimdi yeniden önem kazandı. Fidye yazılımı saldırısında saldırgan verileri şifreler ve anahtar karşılığında para ister. Yedek WORM bir ortamda tutulursa saldırgan onu değiştiremez ve sistem yedekten geri dönebilir.
- **Erişim hızları ve önbellekleme.** Slayttaki hız ve kapasite değerleri zamanla eskir ama aradaki oranlar genelde doğrudur: yazmaç nanosaniyenin altında, önbellek nanosaniyeler, ana bellek yine nanosaniyeler ama önbellekten yavaş, SSD mikrosaniyeler, manyetik disk milisaniyeler mertebesindedir; her basamakta $10^3$ ile çarparak ilerlenir. En verimli bölge yazmaç, önbellek ve ana bellektir; ama bunlardan yalnız ana bellek işletim sisteminin denetimindedir, bu yüzden ikincil depolama da ayrıca önemlidir. İşletim sistemi ve çalışma zamanı kütüphaneleri yazılımsal önbellek kurar. Örneğin C'de `printf` çağrısı C çalışma zamanı kütüphanesine (libc) gider, o da sistem çağrısıyla işi yapar; ama G/Ç pahalı olduğu için kütüphane çıktıyı önce tamponda biriktirir. Bir dosyaya yazılanın hemen gitmesi isteniyorsa `fflush` çağrılmalı ya da dosya tamponsuz açılmalıdır.
- **Tutarlılık.** "A" değeri diskten belleğe, oradan önbelleğe ve yazmaca gelir; aynı verinin birden çok kopyası oluşur. Çok işlemcili bir ortamda başka bir işlemcideki süreç aynı veriye ihtiyaç duyarsa ve kopyalardan biri değişmişse tutarsızlık olur. Bu yüzden önbellek tutarlılığı sağlanmalı, herkesin en güncel değeri gördüğü garanti edilmelidir.
- **Koruma ve güvenlik.** İşletim sistemi bir kaynak denetim yazılımıdır ve bütün kaynakların denetimli kullanıldığından emin olmalıdır; bu korumadır ve özellikle aynı anda çalışan süreçlerin birbirini bozmamasını kapsar. Güvenlik ise dış tehditlere ve içerideki yetkisiz erişimlere karşı savunmadır ve kimlik doğrulamayla (kullanıcı adı ve şifre, parmak izi gibi) başlar. Her kullanıcının adının arkasında bir sayısal kimlik vardır: Unix/Linux'ta user ID, Windows'ta security ID. Hangi dosyaya okuma, yazma ya da çalıştırma erişimi olduğu bu kimlik üzerinden belirlenir. Kullanıcılar gruplara toplanır, gruplara da kimlik verilir; geri kalanlar "others" ile tanımlanır. Bir kullanıcının bazen hakkından fazlasına ihtiyacı olur (bir servisi durdurmak ya da iyi bilinen bir portu kullanmak gibi). Bu durumda daha yetkili bir kullanıcının bilgileri istenir ve doğru girilirse yetki yükseltilir.
  - Ders sonrası not: Hoca iyi bilinen portları "0 ile 1024 arası" diye söyledi; iyi bilinen portlar 0-1023 aralığıdır.
- **Çekirdek veri yapıları.** En yaygın yapı bağlı listedir. Dizide yeni eleman araya eklenirken ya da çıkarılırken ya boşluk kalır ya da dizi yeniden oluşturulup kopyalanır; on bin süreçlik bir dizi için bu çok pahalıdır. Bağlı listede her verinin yanında bir sonraki elemanın adresi vardır; eleman çıkarılırken önceki elemanın adresi güncellenir, eklenirken iki adres değiştirilir. Liste tek yönlü, çift yönlü ya da sonu başa bağlanan dairesel olabilir; sonu belirtmek için adres alanına null yazılır. İkili arama ağacında küçük değerler sola, büyük-eşit değerler sağa konur; dengeli ağaç aramayı hızlandırır, ama zamanla dengesi bozulabildiği için bakım ister. Slayttaki örnek ağaçta kök 17, çocukları 12 ve 35, yapraklar 6, 14, 32, 40'tır (ekrandan, 00:40:00). Hash fonksiyonu bir değere indeks üretir; büyük bir uzayı küçük bir aralığa eşlediği için çakışma kaçınılmazdır, bu yüzden dizinin gözlerinde tek eleman yerine liste tutulur. Bitmap ise $n$ bitlik bir durum dizisidir; örneğin 100 iş parçacığından hangisinin boşta olduğu 0/1 ile tutulabilir.
- **Bilgi işlem ortamları.** Mobil cihazlarda dizüstü bilgisayarda olmayan donanımlar (GPS, jiroskop, ivmeölçer) vardır; ekran döndürülünce arayüzün değişmesi bunun basit bir örneğidir. Mobil cihazların ağ arayüzleri de daha çok ve çeşitlidir. Dağıtık ortamda farklı yapıdaki cihazlar (heterojen) LAN, WAN, MAN üzerinden, çoğunlukla TCP/IP ile birlikte çalışır. İstemci-sunucu yapısı asimetriktir: sunucu güçlü taraftır, istemci istekte bulunur (web sunucusu, ince istemciler, uzak dosya sunucusu). P2P'de herkes eştir; ama bir düğümün ağa katılması için yine çoğunlukla merkezi bir arama servisinden başlanır. Sanallaştırma donanım seviyesinden başlayabilir; kullanıcı/çekirdek modunu belirleyen mod biti sanallaştırmada çoğalabilir ve işletim sisteminin her seviyede destek vermesi gerekir.
- **İşletim sistemi servisleri ve arayüzler.** Servisler kullanıcıya yardımcı olanlar ve sistemin verimli çalışmasını sağlayanlar diye ikiye ayrılabilir. İlk grupta kullanıcı arayüzü (CLI, GUI, batch), programın belleğe yüklenip çalıştırılması ve düzgün ya da hatalı bitişinin denetlenmesi, G/Ç isteklerinin karşılanması, dosya sistemi işlemleri, süreçler arası ve bilgisayarlar arası haberleşme (paylaşılan bellek ya da mesaj geçirme) ve hata algılama (CPU, bellek, G/Ç aygıtı ya da kullanıcı programında) vardır. İkinci grupta kaynak ayırma, hangi kullanıcının hangi kaynağı ne kadar kullandığını izleyen hesap tutma (bulut sağlayıcılardaki kullanım takibi gibi) ve koruma-güvenlik vardır. CLI'de `ls`, `pwd`, `ps -ef`, `netstat -nap` gibi komutlar kullanılır. GUI masaüstü metaforuna dayanır; Windows, macOS (Aqua) ve Linux (GNOME, KDE) arka planda komut satırını da sunar.
- **Sistem çağrıları.** Sistem çağrısı işletim sistemi servislerine erişim için sunulan programlama arayüzüdür. Bir dosya kopyalama programında dosya adlarını almak, kaynak dosyayı açmak, hedefi oluşturmak, döngüde okuyup yazmak gibi her adım sistem çağrısı gerektirir. Programcı bunun yerine dilin çalışma zamanı kütüphanesindeki `open`, `read`, `write`, `close` gibi sarmalayıcı fonksiyonları kullanır. Örneğin `open` çağrıldığında sistem çağrısı arayüzü üzerinden kullanıcı modundan çekirdek moduna geçilir; her sistem çağrısının bir numarası vardır ve çekirdek bu numarayla tablodaki ilgili rutini çalıştırır. Parametreler üç yolla aktarılır: doğrudan yazmaçlarla (en hızlısı ama yazmaç sayısı sınırlı), parametrelerin bellekteki bir blokta tutulup blok adresinin yazmaçla verilmesiyle (Linux ve Solaris) ya da yığına push edilip çekirdek tarafından pop edilmesiyle. Son iki yol parametre sayısı ve boyutu sınırını kaldırır. Sistem çağrısı türleri süreç denetimi, dosya yönetimi, aygıt yönetimi, bilgi bakımı (tarih/saat, dosya ya da süreç özniteliklerinin alınıp değiştirilmesi), haberleşme ve korumadır. Aynı işler farklı sistemlerde farklı çağrılarla yapılır: Windows'ta `CreateProcess`, Unix'te `fork`.
- **MS-DOS ve FreeBSD.** MS-DOS tek görevlidir: bellekte çekirdek ve komut yorumlayıcı vardır, program boş alana kopyalanır, yeni süreç yaratılmaz. Bellek kısıtlı olduğu ve sanal bellek bulunmadığı için komut yorumlayıcı iki parçadır; büyük bir program çalışırken değişken kısmı çıkarılır, program bitince eksik kısım yeniden yüklenir. FreeBSD çok görevlidir: kabuk yeni program için `fork()` ile kendi kopyasını çıkarır, kopya `exec()` ile istenen programı yükler. Bellekte birden çok süreç (B, C, D) ve aralarda boşluklar oluşur; süreçler gidip geldikçe boşluklar parçalanır, bu da bellek yönetiminin çözmesi gereken bir sorundur.
- **Sistem programları.** Dosya oluşturma, silme, kopyalama, yeniden adlandırma; metin düzenleyici (Unix'te vi/vim); ağ arayüzlerini görmek için `ifconfig -a` / `ipconfig`; bağlantı sorunları için `ping` ve `traceroute` gibi araçlar sistem programı olarak görülebilir. Sınıflandırmanın kesin bir sınırı yoktur.
- **Tasarım ve gerçekleme.** İşletim sistemi tasarımı çözülebilir bir problem değildir, bir hedefe yakınsanır. Önce hedefler belirlenir (örneğin gerçek zamanlı sistemse hard mı soft mu). Donanım da belirleyicidir; zamanlayıcının çözünürlüğü hedeflerle uyuşmayabilir. Kullanıcı kolay, öğrenilebilir, güvenilir ve hızlı bir sistem ister; sistem tarafı ise tasarımı, gerçeklemesi ve bakımı kolay, esnek, güvenilir ve verimli bir sistem ister. Hoca örnek olarak kilitlenmeyi (deadlock) verdi: bir bölüm boyunca anlatılsa da pratikte çoğu sistemde çözüm kullanıcıya bırakılır. Son olarak mekanizma (bir işi yapmanın yolu) ile politika (neyin ne zaman yapılacağı) ayrımı yapıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
