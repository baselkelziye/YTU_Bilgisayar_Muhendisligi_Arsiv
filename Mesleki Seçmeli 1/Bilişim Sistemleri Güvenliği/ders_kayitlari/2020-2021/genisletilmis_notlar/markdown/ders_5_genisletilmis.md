# Ders 5 Genişletilmiş Notu: İzolasyon ve Kısıtlama (Confinement): chroot, Sistem Çağrısı Araya Girme, Sanal Makineler ve SFI

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersten Köprü: En Az Yetki ve İzolasyon
- 2. Neden Güvenilmeyen Kod Çalıştırmak Zorundayız?
- 3. Confinement ve Uygulandığı Seviyeler
- 4. Reference Monitor
- 5. chroot
- 6. chroot'tan Kaçış ve FreeBSD Jail
- 7. Sistem Çağrısı Araya Girme (SCI)
- 8. ptrace ile İzleme ve Sorunları
- 9. TOCTOU: Denetim Anı ile Kullanım Anı
- 10. seccomp-bpf ve Docker
- 11. Ostia: Kullanıcı Uzayında SCI
- 12. Sanal Makinelerle İzolasyon
- 13. Gizli Kanallar (Covert Channels)
- 14. Hypervisor Tespiti: Red Pill
- 15. Software Fault Isolation (SFI)
- 16. İzolasyon: Özet
- Örnek Sorular

## 1. Önceki Dersten Köprü: En Az Yetki ve İzolasyon

Hoca derse bir önceki haftanın ana konusu olan en az yetki ilkesini (principle of least privilege) hatırlatarak başladı. Bir işi yapmak için gereken yetki, o işin yapılmasını sağlayacak en düşük seviyede olmalıdır. Bu aynı zamanda o iş için sahip olunması gereken en yüksek yetki seviyesidir. Bu ilkeyle birlikte yetki ayrımından (separation), izolasyondan (isolation) ve bölmelemeden (compartmentalization) de söz edilmişti. Bu dersin konusu izolasyondur.

Slaytın başlığı "Isolation: The confinement principle" idi (ekrandan, 00:05:00). Confinement; kısıtlamak, sınırlamak, bir hücrenin içine almak, etrafını çitle çevirmek demektir.

## 2. Neden Güvenilmeyen Kod Çalıştırmak Zorundayız?

Güvenli olmadığını düşündüğümüz uygulamaları kontrollü olarak çalıştırmamız gerekir; hoca bir önceki dersten bilindiği gibi aslında bütün uygulamaların bu sınıfa girdiğini hatırlattı. Günlük hayatta örnekler çoktur:

- Masaüstüne ya da mobil cihaza ilgimizi çektiği, arkadaşımız önerdiği ya da e-postayla link geldiği için kökenini sorgulamadan uygulama yükleriz.
- Web sayfalarında dolaşırken sürekli JavaScript kodu gönderilir ve yerel makinede çalışır. Tarayıcıda eklentiler çalışır. Bazen bir şeyin yüklendiğinin farkına bile varmayız.
- Güvenlik ön planda tutularak geliştirilen Chrome'da bile ciddi güvenlik sorunları görüldü. PDF uygulamaları başlı başına sorundur.
- E-posta istemcileri, başta kurumsal dünyada çok kullanılan Outlook.
- İnternetteki ilk e-posta döneminden kalan ve hâlâ pek çok sistemde kullanılan Sendmail sunucusu. Defalarca elden geçirilmesine rağmen yapısal sorunları vardır.
- İnternetin rehber servisi olan DNS'in temel uygulamasında, hem protokolden hem uygulamadan kaynaklanan açıklar sürekli çıkar.
- Saldırganların yöntemlerini incelemek için tuzak sistemler (honeypot) kurarız. Bu sistemlerin ele geçirileceğini biliriz, ama ele geçince diğer ağlarımıza ulaşmamaları gerekir.

Bir uygulamanın öngörüldüğü gibi çalışmadığını fark ettiğimizde yapabileceğimiz şey azdır: uygulamayı sonlandırmak. Buffer overflow saldırısı fark edildiğinde de durum aynıdır. Her durumda bir kesinti söz konusudur.

## 3. Confinement ve Uygulandığı Seviyeler

Slayttaki tanım: "Confinement: ensure misbehaving app cannot harm rest of system" (ekrandan, 00:10:00). Yani kötü davranan bir uygulamanın, çalıştığı sistemin geri kalanına zarar vermemesi için sınırlandırılması, hücre içine alınmasıdır. Kısıtlama farklı seviyelerde yapılabilir; seçilen seviye ne kadar ince taneli bir sınırlama yaptığımızı gösterir.

### 3.1 Donanım seviyesi: air gap

Slaytta ortada kalın siyah bir çizgi (hava boşluğu, air gap) ve iki yanında iki bilgisayar vardır. Solda `app 1` ve ona bağlı `Network 2`, sağda `app 2` ve ona bağlı `network 1` (ekrandan, 00:10:00). Her uygulama ayrı bir işletim sisteminde, ayrı bir ağa bağlı çalışır. İşletim sistemlerinin aynı ya da farklı olmasının önemi yoktur.

Teoride güzel ama pratikte çok sorunludur:

- Uygulamalardan biri e-posta, diğeri DNS sistemi olsun. Kurum olarak internette var olmak için ikisini de çalıştırmak gerekir. Yedeklilik için iki servis sağlayıcıyla anlaşmak kabul edilebilir, ama on uygulama için on farklı servis sağlayıcı bulmak ve bu ağları yönetmek zordur.
- Yönetebilmek için bu sistemlere bağlanabilmek, yani arka tarafta bir yerde ortak bir şeye bağlamak gerekir.
- Sistemler en yüksek anlık ihtiyaca (peak demand) göre kurulur. E-posta ya da DNS sürekli bu yükte çalışmaz; zamanın çoğunda bellek, disk ve ağ kapasitesi atıl kalır, boşa para ödenir.
- Güvenlik ve işletim sistemi güncellemeleri her makinede ayrı ayrı yapılmalıdır. Sistemler farklıysa durum daha da kötüdür.

Buna karşılık şu bilinir: soldaki sisteme kötü amaçlı bir program girip kontrolü ele geçirse bile, bu yapıda sağdaki sisteme atlaması teoride de pratikte de mümkün değildir. Slaytın ikinci hali bunu soldaki ekranda bir şeytan figürüyle ve "difficult to manage" notuyla gösterir (ekrandan, 00:15:00). Bu yöntem kullanılmıştır ve çok özel durumlarda hâlâ kullanılmaktadır.

> **Hocanın vurgusu:** Güvenlikteki en temel kriterlerden biri şudur: Ne kadarlık bir değer için güvenlik sağlıyorsunuz, sağladığınız güvenliğin bedeli ne? Güvenliği sağlamak için harcadığınız bedel korumaya çalıştığınız değerden yüksekse yanlış bir şey yapıyorsunuz demektir.

### 3.2 Sanal makine seviyesi

Alternatif sanal makinelerdir. Aynı donanımın üzerine bir sanal makine monitörü (virtual machine monitor, hypervisor, kontrol programı; birçok adı vardır) yerleştirilir ve tek bir donanım çoğullanır (multiplexing). Hoca bunu lojik devrelerdeki multiplexer/demultiplexer kavramına bağladı: tek bir ağ kartı, tek bir işlemci, çok ince bir yazılım katmanı sayesinde birden fazlaymış gibi davranır. Üstteki sistemler birden fazla ağ kartı, disk denetleyicisi ve işlemci görür. Bellek ise doğası gereği kolay paylaştırılır.

Bir VM'de bir işletim sistemi ve bir uygulama, diğer VM'de başka bir işletim sistemi ve başka bir uygulama çalışır. Fiziksel hava boşluğu sanal bir boşlukla değiştirilmiş, benzer bir güvenlik seviyesi elde edilmiştir. Avantajı donanımın daha iyi kullanılmasıdır; ama aynı anda çalışacak uygulamaların en yüksek performans ihtiyaçlarına göre önlem almak yine gerekir.

Bu yapıyla birlikte sanal ağa da geçilir. Yerel ağlarda VLAN (virtual LAN) ile aynı ağ, ağ donanımı seviyesinde birbirinden izole trafik taşıyacak şekilde paylaşılır: taşıyıcı aynıdır ama paketler birbirinden izoledir. Böylece fiziksel altyapıyı çoğaltmadan birden fazla izole ağ kurulabilir. Yine de bu seviyede her uygulamaya bir işletim sistemi, bir VM düşer ve atıl kalan kaynak hâlâ vardır.

### 3.3 Proses seviyesi: System Call Interposition

Bir seviye daha ince izolasyon proses seviyesindedir. Aynı işletim sistemi altında çalışan prosesler bellek alanı olarak zaten birbirinden izoledir. Geriye ağ ve yaptıkları işler açısından izole etmek kalır. Prosesler işletim sisteminden sistem çağrısı ile servis alır; bu yüzden bir prosesin yaptığı sistem çağrıları incelenerek kötü niyetli olup olmadığı, saldırı yapıp yapamayacağı anlaşılabilir. Bu yaklaşımın adı System Call Interposition'dır (SCI). Slayttaki şekilde her uygulamanın etrafında siyah bir halka vardır; bazıları daha çok korunur, bazıları kenarda bırakılabilir, idealde hepsi korunmalıdır.

### 3.4 Thread seviyesi: Software Fault Isolation

Bir alt seviyede, aynı adres uzayında birden fazla program akışı yani thread vardır. Bunların izolasyonuna Software Fault Isolation (SFI) denir. Slayt: "Threads: Software Fault Isolation (SFI), isolating threads sharing same address space" (ekrandan, 00:20:00).

### 3.5 Uygulama seviyesi

Bununla çok yakın bir kavram uygulama seviyesinde kısıtlamadır (application level confinement). Tarayıcının içine JavaScript ile bir uygulama yüklenir: uygulama içinde uygulama. Bu, thread mantığından çok farklı değildir; uygulamanın içinde bir aktif akış daha vardır ve bu akışın ne olacağını baştan bilmeyiz, ulaştığımız web sayfası söyler. JavaScript ya da WebAssembly örneklerinde olduğu gibi bir uygulama başka bir uygulamayı çalıştırıyor ve sonucunu kullanıyorsa, thread seviyesindekine benzer bir izolasyon gerekir. Tarayıcı bunun en iyi örneğidir.

Özetle: donanım seviyesi, donanımı yazılımla donanım gibi gösteren sanallaştırma seviyesi, proses seviyesi, thread seviyesi ve thread'e çok benzeyen uygulama seviyesi.

## 4. Reference Monitor

Kısıtlamayı gerçekleştirmenin en temel bileşeni reference monitor'dür. Reference monitor, uygulamadan çıkan her türlü isteği inceleyen, değerlendiren, kabul eden ya da reddeden parçadır. Kendisi de bir kod parçasıdır. İşletim sisteminden hizmet almak için sistem çağrısı kullanmak zorunlu olduğundan, işletim sisteminde bir reference monitor yapılacaksa yeri sistem çağrılarıdır.

Bir reference monitor'ün sağlaması gerekenler:

- **Atlatılamamalı (non-bypassable):** Uygulama sağından, solundan, önünden, arkasından dolaşıp reference monitor'ü atlatarak istekte bulunamamalı.
- **Çökerse her şeyi durdurmalı:** Reference monitor saldırıya uğrar ve bütünlüğü bozulursa, yalnız kendisini değil sistemde o anda çalışan diğer uygulamaları da sonlandırmalıdır. Çünkü ele geçmiş bir monitörle çalışan uygulamaların kötü davranıp davranmadığı artık anlaşılamaz.
- **Küçük olmalı:** Analiz edilebilmeli, bilinen güvenlik zafiyetlerini içerip içermediği tespit edilebilmeli, güncellenip doğrulanabilmeli (validasyon).

## 5. chroot

İlk ve en eski kısıtlama yöntemlerinden biri chroot'tur (change root). Hem bir komut hem de arka planda bir sistem çağrısıdır. Dosya sisteminde başlangıç noktasını değiştirmek demektir.

Hoca iki kavramın karıştırılmaması gerektiğini vurguladı: Unix'te "root" hem dosya sisteminin başlangıç noktasını hem de sistemdeki en yetkili kullanıcıyı gösterir. chroot dosya sistemiyle ilgilidir, ama chroot komutunu ve sistem çağrısını kullanabilmek için root kullanıcısı olmak gerekir. Sıradan kullanıcının bunu kullanma hakkı yoktur; nedeni birazdan görülecek.

Slayttaki örnek (ekrandan, 00:25:00):

```text
To use do:   (must be root)
    chroot  /tmp/guest      root dir "/" is now "/tmp/guest"
    su guest                EUID set to "guest"
```

Root kullanıcısı önce `/tmp/guest` dizinini başlangıç dizini yapar, sonra `su guest` der. Bu, mevcut prosesteki effective UID'yi `guest` kullanıcısının UID'si ile değiştirir. Effective UID, bütün erişim denetimlerinde yetkilendirmenin (authorization) üzerinden yapıldığı değerdir; dolayısıyla oturum artık `guest` gibi davranır. `su`'nun arka planında da effective UID'yi ayarlayan bir sistem çağrısı vardır.

Sistemin çalışması çok basittir. İşletim sistemi her proses için chroot ile verilen dizini prosesin kontrol bloğunda tutar ve prosesten gelen bütün dosya adlarının başına bu bilgiyi otomatik olarak ekler. Prosesten `fopen("/etc/passwd")` gelirse bu `/tmp/guest/etc/passwd` olur. Böylece bütün erişimler chroot ile verilen dizinin altında gerçekleşmek zorundadır. Örneğin proses bir web sunucusuysa, dosya sistemi olarak belirlenen sınırların dışına çıkamaz.

### 5.1 Komutlar ve Jailkit

Komut satırı (shell) bazı işleri kendisi yapar (built-in), ama çoğunlukla program çalıştırır. Unix'te bu çalıştırılabilir dosyalar `/bin`, `/usr/bin`, `/sbin`, `/usr/sbin` dizinlerindedir. Prosesin dosya sistemindeki başlangıç noktası değişince bu dizinlere erişim de kalkar. Prosesin temel komutları çalıştırabilmesi için bu komutların yeni alanın içine uygun dizin yapısıyla kopyalanması ya da sembolik link verilmesi gerekir.

Bunu kolaylaştırmak için Jailkit adlı bir araç yazılmıştır. Aslında bir betikler bütünüdür: `jk_init`, `jk_check` ve basit, kısıtlı bir yerel kabuk. Bütün komutlar kopyalanırsa kısıtlamanın anlamı kalmaz; yalnız temel kabuk komutları çalışabilir. Böylece kullanıcı ve dolayısıyla proses, dosya sistemi erişimi açısından kısıtlanır.

> **Hocanın vurgusu:** Slaytın altındaki not: "Simple chroot jail does not limit network access." Ağ erişimini chroot ile kısıtlamak mümkün değildir.

## 6. chroot'tan Kaçış ve FreeBSD Jail

### 6.1 Göreli yollarla kaçış

İlk uygulandığında `../` (nokta nokta bölü, bir üst dizine referans) unutulmuştu. Saldırgan kaç seviye içeriye sıkıştırıldığını bilmiyorsa birkaç deneme yapar; `/tmp/guest` için iki seviye yeterlidir. Slayttaki örnek (ekrandan, 00:30:00):

```text
Early escapes:  relative paths
    fopen( "../../etc/passwd", "r")  =>
        fopen("/tmp/guest/../../etc/passwd", "r")
```

Başına `/tmp/guest` eklenmesine rağmen sistemdeki gerçek `/etc/passwd` dosyasına erişilir. Durum fark edilince çekirdekte düzenleme yapılmış ve `../` yapısı filtrelenmiştir.

### 6.2 Sıradan kullanıcının chroot yapabilmesi

Hoca, chroot'un normal bir kullanıcı tarafından çalıştırılabildiği bir Unix türevinden söz etti. <!-- BELİRSİZ: Unix türevinin adı altyazıda "Atrix" olarak geçiyor; büyük olasılıkla Ultrix kastediliyor. İlgili slayt karelerde yok. --> Kullanıcının yaptığı şudur:

- Kendi dizininde `aaa` adlı bir dizin, altında `etc` dizini ve onun altında bir `passwd` dosyası oluşturur. Standart `passwd` biçiminde root kullanıcısı için de kendi belirlediği bir tanım ekler.
- `chroot aaa` ile dosya sisteminin başlangıcını `aaa` yapar.
- `su root` der. Bilgiler `/etc/passwd`'deki root kaydıyla karşılaştırılacaktır; ama `/etc/passwd`'e erişildiğinde kullanıcının kendi hazırladığı dosya okunur. Oraya yazdığı parolayı girince sistemde root yetkisi kazanır.

Bu yüzden chroot yalnız root tarafından kullanılmalıdır.

### 6.3 Root olarak chroot içinde kalmak

chroot yaptıktan sonra root olarak çalışmaya devam etmek çok anlamlı değildir. Root olarak oluşturulan bu hücreden çıkmanın yolları vardır; ya da root olduğu için sisteme başka yollardan zarar verilebilir:

- Sistem yeniden başlatılabilir.
- Özel (ayrıcalıklı) ağ portlarına bağlanıp onlar üzerinden haberleşilebilir.
- chroot ortamının dışındaki proseslerle haberleşilebilir.

> **Ders sonrası not:** Hoca ayrıcalıklı portları "1024 ve altındaki portlar" diye andı; doğrusu 1024'ün altındaki portlardır (0–1023). 1024 sıradan kullanıcıların bağlanabildiği ilk porttur.

En doğrusu (best practice), chroot ile dosya sisteminde kısıtlama yaptıktan sonra effective UID'yi de değiştirmektir.

### 6.4 FreeBSD jail

FreeBSD de bir Unix türevidir ve bugün lisans sorunu olmayan BSD sürümüdür. Burada chroot'tan daha güçlü, ağ açısından da kısıtlama getiren bir mekanizma vardır: jail. Slayt (ekrandan, 00:35:00):

```text
Freebsd jail
Stronger mechanism than simple chroot
To run:   jail  jail-path  hostname  IP-addr  cmd
  - calls hardened chroot  (no "../../" escape)
  - can only bind to sockets with specified IP address and authorized ports
  - can only communicate with processes inside jail
  - root is limited, e.g. cannot load kernel modules
```

Birinci parametre dosya sisteminde nereye kısıtlanacağı, ikinci parametre bu ortamda çalıştırılacak `cmd` prosesine hostname olarak hangi adın döndürüleceği, üçüncü parametre hangi IP adresini kullanabileceğidir. Hostname ve IP adresinin sistem seviyesinde tanımlı olması gerekir. Komut hem dosya sistemi hem ağ açısından kısıtlanmış bir ortamda proses olarak çalışır. Effective UID değiştirilmeden root olarak kullanılırsa zararı en aza indirmek için root da kısıtlanır: örneğin jail içindeki proses, modüler çekirdeğe kernel modülü yükleyemez.

### 6.5 chroot ve jail'in sorunları

- **Ya hep ya hiç:** Her uygulama için uygun değildir. Gmail'i tarayıcıdan kullanırken ek dosya ekleyeceksiniz; tarayıcı jail içinde, eklenecek dosya jail dışındaysa sorun çıkar.
- Yalnız chroot kullanılıyorsa ağ erişimi kısıtlanmaz.
- Root olarak bırakılırsa, yani effective UID değiştirilmezse, root yetkisiyle yapılan saldırı kontrolün ele geçmesini engellemez.

> **Hocanın vurgusu:** chroot ve jail'i bilelim, yeri gelince kullanalım, kullanırken mutlaka effective UID değişecek şekilde kullanalım. Dosya sistemi açısından kısıtlama getirdiğimizi bilelim. Ama "kullandık, iş bitti, güvendeyiz, her şey çözüldü" diye bir şey yok.

## 7. Sistem Çağrısı Araya Girme (SCI)

Sırada proses seviyesinde izolasyon, yani system call interposition vardır. Hoca sandbox'ı (kum havuzu) hatırlattı: patlayıcı denemelerinde patlamanın enerjisini sönümlemek gibi, burada da saldırganın saldıracağını ve başarılı olabileceğini biliyoruz, ama saldırının etkisini en aza indirmek istiyoruz.

POSIX API üzerinden gidilir, çünkü en yaygın olanı odur. Hocaya göre POSIX'te binlerce sistem çağrısı vardır, ama bunlar incelendiğinde sistemde kalıcı ve zararlı etki yaratabilecek çok az sayıda çağrı görülür. Slayt (ekrandan, 00:40:00):

```text
Observation: to damage host system (e.g. persistent changes)
app must make system calls:
  - To delete/overwrite files:   unlink, open, write
  - To do network attacks:       socket, bind, connect, send
Idea:  monitor app's system calls and block unauthorized calls
Implementation options:
  - Completely kernel space (e.g., Linux seccomp)
  - Completely user space (e.g., program shepherding)
  - Hybrid (e.g., Systrace)
```

> **Ek bilgi (derste anlatılmadı):** Linux çekirdeğinde sistem çağrısı sayısı mimariye göre birkaç yüz civarındadır (x86-64'te yaklaşık 350); "binlerce" ifadesi büyük olasılıkla sayının büyüklüğünü vurgulamak için söylenmiştir.

Çağrıların anlamları:

- `unlink`: bağlantıyı koparmak, yani bir şeyi silmek.
- `open`: yazma (overwrite) ya da ekleme (append) modunda açılırsa tehlikeli olabilir.
- `write`: doğrudan yazma.
- `socket`: ağ bağlantısı kurmanın başlangıç noktası, dosya işaretçisi gibi.
- `bind` ve `connect`: biri sunucu, biri istemci tarafında soketle ilişki, bağlantı kurmak.
- `send`: ağ açısından yazma.

Fikir şudur: prosesleri bu tehlikeli sistem çağrılarını gözleyecek şekilde denetim altına alalım. Bunlardan biri yapılırsa parametrelerini inceleyelim. Ya da prosesin yapısı gereği hiç böyle bir çağrı yapmaması gerekiyorsa, parametreden bağımsız olarak, o çağrıyı yaptığı için ya çağrıyı durduralım ya da prosesi sonlandıralım. Bu alanda bir olgunlaşma süreci olmuştur; ilk sistemler prosesi durdurma üzerine kuruluydu.

> **Hocanın vurgusu:** Hatayı görür görmez prosesi sonlandırmak bir servis engellemedir (denial of service). Saldırgan bir yoldan başarılı olamazsa öbür yoldan başarılı olmuş olabilir; bunu hep aklınızın bir kenarında tutun.

Üç uygulama biçimi:

- **Tamamen çekirdekte:** Linux'ta seccomp.
- **Tamamen kullanıcı uzayında:** program shepherding. Shepherd çoban demektir; çobanın koyunları, keçileri, kuzuları derli toplu tutması gibi, programı yaptığı hareketler açısından derli toplu, kötü bir şey yapmayacak şekilde gütmek.
- **Hibrit:** Systrace. Hocaya göre Linux'un yaygınlığı ve seccomp'un öne çıkmasıyla Systrace geri planda kaldı, ama seccomp'un başlangıcı Systrace'tir: Systrace'in kullanıcı uzayındaki bir bileşeni performans için tamamen çekirdeğe taşınmıştır.

## 8. ptrace ile İzleme ve Sorunları

### 8.1 Janus ve ptrace

Kavram çok eskidir: 1996. Sistemin adı Janus'tur; adını mitolojideki bir tanrıdan alır ve her şeyi izler, gözetler. <!-- BELİRSİZ: Altyazıda ad "James" olarak geçiyor; mitoloji açıklaması ve 1996 tarihi büyük olasılıkla Janus sistemine işaret ediyor. -->

Temelinde `ptrace` sistem çağrısı vardır. Unix sistemlerinde, Linux dahil, bir prosesin debug amacıyla izlenmesi için oluşturulmuştur; ona bağlı bir komut da vardır. Bir izlenen uygulama (monitored application) ve bir izleyen uygulama (monitor) vardır. Örnekte izlenen uygulama tarayıcıdır:

- Monitor `ptrace` ister ve tarayıcının proses kimliğini (PID) verir; artık onunla ilişkilendirilmiştir (yeterli yetki seviyesinin olduğu kabul edilir). Sonra monitor uykuya dalar.
- Tarayıcı bir sistem çağrısı yapar, örneğin `/etc/passwd` dosyasını okuma yönünde `open`. Çekirdeğe girilir.
- Çekirdek, tarayıcıyla `ptrace` üzerinden ilişkilendirilmiş bir monitor uygulaması olduğunu görür. Çağrıyı gerçekleştirmeden önce çağrının ne olduğunu ve parametrelerini monitöre aktarır.
- Monitor gelen veriyi denetler; uygun görürse devam etmesine izin verir, görmezse tarayıcıyı öldürür (kill). Yetki seviyesi yeterli olduğu için tarayıcıyı öldürme hakkına sahiptir.

### 8.2 Politika

> **Hocanın vurgusu:** En kritik ve aklınızda mutlaka kalması gereken şey kurallardır. Monitor, uygulamanın sistem çağrısı isteğinin geçerli olup olmadığına hangi kurallar silsilesine, hangi politikaya (policy) göre karar verecek? Kurallar doğru değilse uyguladığınız yöntemin düzgün çalışmasının hiçbir önemi yoktur: "Yönteminiz süper, harika çalışıyor ama kurallarınız yanlış, uygulama delip geçti." Reference monitor'ün atlatılamaması hem kod ve tasarım olarak düzgün olmasına hem de denetleyeceği kuralların düzgün olmasına bağlıdır. Hoca bunu son slaytta da tekrar edeceğini söyledi.

Neyse ki bazı uygulamalar için zaman içinde oluşmuş standart kurallar vardır. Slayttaki PDF okuyucu örneği (ekrandan, 00:45:00):

```text
Sample policy file (e.g., for PDF reader)
    path allow  /tmp/*
    path deny   /etc/passwd
    network deny all
Manually specifying policy for an app can be difficult:
  - Recommended default policies are available
      ... can be made more restrictive as needed.
```

`/tmp` altındaki bütün dosyalara erişim izni vardır, `/etc/passwd`'e izin verilmez, ağ erişimi tamamen kapatılır.

### 8.3 Akışın maliyeti ve tasarım sorunları

Tarayıcı sistem çağrısı yaptı, kesme oluştu, çekirdeğe girildi, çekirdek monitöre gitti, monitor uygun gördüğünü çekirdeğe yine bir sistem çağrısı ile söyledi, işletim sistemi çağrıyı gerçekleştirdi ve sonucu iletti. Bir sistem çağrısı iki çağrıyla yer değiştirmiş oldu. Monitörün öldürdüğü durumda bu çok önemli değildir; ama binlerce çağrı arasında yalnız yedisiyle ilgileniyoruz. Hepsi monitöre gelir, yalnız yedisinde öldürme söz konusu olabilir, diğerlerinde bir çağrı iki çağrıymış gibi gerçekleşir. Performans ciddi şekilde kötüleşir.

Diğer sorunlar:

- **Fork:** Tarayıcı fork eder (zaten yeni sekme açınca fork eder). Monitörün de fork etmesi gerekir.
- **Monitörün öldürülmesi:** Reference monitor devre dışı kalınca her şeyin devre dışı kalması gerekiyordu. Ama burada monitor öldürülürse uygulamayı kim, nasıl öldürecek? Öldüren monitördü ve o öldü. Saldırgan monitörü hedef alıp devre dışı bırakarak uygulamadaki açığı kullanılabilir hale getirebilir.
- **Çift durum bilgisi:** Uygulamada UID, GID, effective UID ya da çalışma dizini (current working directory) değişirse bu bilgi normalde çekirdekte tutulur, ama çekirdek bunu monitöre aktarmaz; yalnız sistem çağrılarını parametreleriyle aktarır. Monitörün durum bilgisi taşıyan çağrılara da bakıp bu bilgiyi kendisi tutması gerekir. Durum iki yerde tutulur ve tutarsızlık olabilir. Örnek: `cd /tmp` ardından `open("passwd")` ile doğrudan `/etc/passwd` açmak. Yalnız çağrıya bakılırsa ikisi de `passwd` dosyasını açar, ama biri `/tmp` altından, öbürü `/etc` altından.

Slayt "Problems with ptrace" (ekrandan, 00:50:00):

```text
Ptrace is not well suited for this application:
  - Trace all system calls or none
        inefficient: no need to trace "close" system call
  - Monitor cannot abort sys-call without killing app
Security problems: race conditions
```

Hoca, daha iyi bir tasarımın şöyle olacağını söyledi: sistem çağrısının bir geri dönüş değeri vardır; güvenlik sorununu gösteren bir dönüş değeri tanımlanıp uygulamaya döndürülebilir, böylece uygulama nasıl sonlanacağına kendisi karar verir.

## 9. TOCTOU: Denetim Anı ile Kullanım Anı

Yarış durumu (race condition), işletim sistemleri dersinde görülecek bir kavramdır: proseslerin çalışma hızları ve çalışma sıraları sonucu etkilememelidir. Hangi hızda, hangi sırada çalışırlarsa çalışsınlar üretmeleri gerekeni üretmelidirler. "Önce çalıştı şu çıktı, sonra çalıştı başka bir değer çıktı" olamaz.

`ptrace` yarış durumuna açıktır. İşletim sistemi altında çalışan bütün prosesler derlenmiş değildir; kabuk betikleri, Python, Perl, PHP gibi yorumlanan diller de vardır. Bunlar önce yorumlanıp çevrildikten sonra yürütüldüğü için daha yavaştır ve araya girip çıkmak mümkündür.

Slayttaki örnek (ekrandan, 00:50:00):

```text
Example:   symlink:  me --> mydata.dat
   proc 1:  open("me")
   monitor checks and authorizes
   proc 2:  me --> /etc/passwd
   OS executes  open("me")
```

Adım adım:

- Başlangıçta `me` sembolik bağlantısı `mydata.dat` dosyasını gösterir.
- Proses 1 `open("me")` çağrısı yapar. Monitor denetler ve bu dosyada sorun olmadığına karar verip onaylar.
- Monitörün onayı ile işletim sisteminin çağrıyı yürütmesi arasındaki aralıkta proses 2 araya girer ve `me` bağlantısını `/etc/passwd`'e yönlendirir.
- İşletim sistemi `open("me")` çağrısını yürüttüğünde aslında `/etc/passwd` açılmış olur.

Denetim ile ona bağlı kullanım atomik olarak, bir bütün halinde yapılmamıştır. İşletim sistemi aynı anda birden fazla prosesi çalıştırdığı için (zamanlama, scheduling) başka bir proses araya girebilmiştir; betik dilleri kullanılıyorsa bu olasılık daha da artar. Proses 2 araya girmeseydi doğru çalışacaktı, girdiği için yanlış çalıştı. Ne olursa olsun düzgün çalışması gerekirdi.

Bu hatanın adı time of check / time of use (TOCTOU) hatasıdır: denetimin yapıldığı an ile kullanım anı arasında değişiklik olabilir. Bu yüzden denetim ile kullanım atomik olmalıdır.

## 10. seccomp-bpf ve Docker

Aradan sonra hoca `ptrace`'i özetledi: sürekli çekirdek uzayı ile kullanıcı uzayı arasında gidip gelmek gerekir, ihtiyaç duyulmayan çağrılar da incelenip "bununla ilgili bir şey yapmıyormuşuz" diye karar verilir. Oysa listede topu topu yedi çağrı vardı; performans düşer.

### 10.1 seccomp-bpf'in çalışması

Linux son dönemde, özellikle sanallaştırma ortamlarında ve bulut sağlayıcılarında altyapı Linux üzerinde çalıştığı için çok kullanılıyor. Aslen Berkeley Üniversitesi'nin BSD (Berkeley Software Distribution) Unix türevi için geliştirilmiş bir yöntem bu amaçla yeniden düzenlendi ve seccomp-bpf olarak karşımıza çıktı. BPF'in orijinal açılımı Berkeley Packet Filter'dır; burada paket değil politika filtrelemesi, yani kurallara göre filtreleme yapılır. Hoca, Linux özelinde seccomp-bpf'in Systrace'e göre tercih edildiğini, çünkü Systrace'in kullanıcı uzayındaki bileşeninin alınıp çekirdeğe yerleştirildiğini söyledi.

Slayt (ekrandan, 01:15:00):

```text
SCI in Linux:  seccomp-bpf
Seccomp-BPF: Linux kernel facility used to filter process sys calls
  - Sys-call filter written in the BPF language (use BPFC compiler)
  - Used in Chromium, in Docker containers, ...

  user space:   Chrome renderer process starts
                  |  prctl(PR_SET_SECCOMP, SECCOMP_MODE_FILTER, &bpf_policy)
                  v
  OS Kernel:    seccomp-bpf
```

Çalışma biçimi: Uygulamayla ilgili olarak hangi sistem çağrılarına dikkat edileceği, hiç çalıştırılmaması gereken çağrı olup olmadığı, çalıştırılanların hangi parametrelerle uygun olduğu ya da kullanılmaması gereken parametre olup olmadığı bilgisi, yani kural dosyası bir kez çekirdeğe aktarılır. Sistem çağrısının yapıldığı noktada, filtrenin tarifine göre çağrı ya doğrudan gerçekleştirilir (filtre o çağrı hakkında bir şey söylemiyorsa) ya da filtreden geçirilip ne yapılacağına karar verilir. Filtre çekirdeğe `prctl` sistem çağrısıyla tanıtılır.

Chrome örneği: Chrome'da ana proses, renderer prosesi, eklenti prosesleri, ağ iletişimini sağlayan ve cookie'leri yöneten prosesler vardır. Ortadaki ana proses çalışmaya başlayınca diğer proseslerin sistem çağrısı kullanımı açısından hangi kısıtlara tabi olacağını, nasıl filtreleneceğini çekirdeğe tanıtır. Sonra renderer prosesi başlar ve bir siteyi ekranda görüntülenebilir hale getirir. Bu sırada yapmaması gereken bir çağrı yaparsa, renderer için önceden yüklenmiş filtre yüzünden o sistem çağrısı sonlandırılır. Dikkat: uygulama değil sistem çağrısı sonlandırılır; çağrı hata durumunu belirten bir dönüş koduyla geri döner. Chromium ve Docker bunu kullanır. Sistemdeki bütün sistem çağrıları filtrede tarif edilebildiği için uygulamalar dosya sistemi ve ağ erişimi dahil her açıdan kısıtlanabilir.

Filtrelerin özellikleri:

- Birden fazla BPF filtresi yüklenebilir.
- Bir kez yüklenen filtre değiştirilemez. Bu, saldırganın filtreyi devre dışı bırakmasını önlemek içindir. Yanlış yüklediyseniz de bu kadar basit.
- Program fork ederse (Apache örneğinde web isteği gelince kendinin kopyasını çıkarması gibi), çocuk proses bütün filtrelere olduğu gibi sahiptir; yeni bir şey yüklemeye gerek yoktur.
- Çocuk proses kendini `exec` ile değiştirse de filtreler aynen kalır, iptal olmaz. Uygulamayı tasarlayanlar `exec` ile nelerin yüklenebileceğini bildikleri için filtreleri başlangıçta ona göre koymuş olmalıdır.

> **Ders sonrası not:** Hoca filtrenin "sistem restore olana kadar" değiştirilemediğini söyledi. Yüklenen seccomp filtresi büyük olasılıkla proses (ve onun çocukları) yaşadığı sürece kalır; kaldırılamaz, yalnız üzerine daha kısıtlayıcı yeni filtre eklenebilir. Sistemin yeniden başlatılması gerekmez.

Filtreleme sonucunda üç olasılık vardır:

- **Kill:** Proses gerçekten ilerlememesi gereken bir şey yapıyordur; bunu bir dönüş koduyla çözmenin yolu yoktur.
- **Errno:** "Hatalı bir şey oldu, yetki seviyen aşıldı ya da bunu böyle yapmamalıydın" anlamında bir dönüş kodu. Uygulama isterse durumu kendisi kurtarabilir.
- **İzin:** Bu sistem çağrısı yapılabilir.

### 10.2 Filtre yükleme örneği

Slayttaki kod (ekrandan, 01:20:00):

```c
int main (int argc , char **argv ) {
    prctl(PR_SET_NO_NEW_PRIVS , 1);
    prctl(PR_SET_SECCOMP, SECCOMP_MODE_FILTER, &bpf_policy);
    fopen("file.txt", "w");
    printf("... will not be printed. \n" );
}
```

Hoca satırları şöyle açıkladı:

- Önceki dersten setuid ve setgid dosyaları hatırlanır: çalıştırılabilir dosya, sahibinin ya da grubunun yetkisiyle çalışır; effective UID sahibine ya da effective GID gruba eşitlenir. Saldırgan bir çalıştırılabilir dosyayı dosya sistemi üzerinden değiştirip setuid/setgid bitlerini açmış ve sahibini ya da grubunu root yapmış olabilir. Birinci satır (`PR_SET_NO_NEW_PRIVS`) bu mekanizmayı devre dışı bırakır.
- İkinci satır kuralı yükler. Buradaki kural: `open` sistem çağrısı yazma modunda yapılırsa uygulama durdurulur.
- Bu yüzden `fopen("file.txt", "w")` çalıştırılacağı sırada dosyanın adının önemi yoktur; mod yazma olarak verildiği için uygulama öldürülür. Alttaki `printf` satırı ("will not be printed") basılmaz, çünkü BPF mekanizması uygulamayı daha önce durdurur.

Not: Slayttaki kod bir parçadır; `bpf_policy` tanımı ve başlık dosyaları slaytta yoktur, bu yüzden kod derlenmedi.

### 10.3 Docker

Docker Engine aslında birbirinden izole edilmiş uygulamaların başlatılmasını sağlayan bir ara katmandır. Prosesler zaten bellek açısından birbirinden izoledir; bu mekanizmayla sistem çağrıları, dolayısıyla ağ erişimi açısından da izole olurlar. Docker bir uygulamayı container'da çalıştırmaya başlamadan önce onunla ilgili filtreleri çekirdeğe yüklerse, o uygulamanın kaç kopyası çalışırsa çalışsın hepsine aynı kurallar uygulanır. Hoca "container"ı "confinement'ın kibarcası" diye niteledi.

Docker Engine ile bazı standart kurallar gelir ve birçok sistem çağrısını engeller. Bunlardan biri `ptrace`'tir, çünkü bir prosesin başka bir prosesi kontrol etmesini ve parametrelerini okumasını sağlar; güvenlik açığı oluşturabilecek bir çağrıdır.

Slayt (ekrandan, 01:25:00):

```text
Docker sys call filtering
Run nginx container with a specific filter called filter.json:
    $ docker run --security-opt seccomp=filter.json nginx
```

Burada aslında bir nginx prosesi oluşturulur; "container" gösterişli bir kelimedir. Prosesi başlatan Docker'dır ve başlatırken onu kısıtlanmış (confined) bir alana yerleştirir. Güvenlik seçeneği seccomp, yani BPF üzerinden verilir. Hocanın anlattığı `filter.json` içeriği: varsayılan eylem reddetmek (deny), errno ile geri çevirmek; ardından `accept` sistem çağrısı gelirse parametresi, argümanı ne olursa olsun kabul etmek; bunun gibi art arda kurallar. <!-- BELİRSİZ: filter.json içeriği karelerde yok; yalnız altyazıdaki sözlü anlatıma dayanıyor. --> Docker önce bu kuralları C örneğindeki gibi çekirdeğe tanıtır, sonra nginx'i proses olarak başlatır. Yani container başlatmanın proses başlatmaktan çok farkı yoktur. Bunlara ek olarak kullanılabilecek bellek ve CPU miktarı açısından da kısıtlamalar vardır.

## 11. Ostia: Kullanıcı Uzayında SCI

System call interposition'ı çekirdeğe girmeden de yapmanın yolu vardır; özellikle kaynak kısıtlı sistemlerde bu yol izlenir. Denetim kullanıcı uzayında yapıldığı için paranoyak yaklaşılırsa başka açıkları olabileceği düşünülebilir, ama akıllı bir yöntemdir.

Slayt (ekrandan, 01:30:00):

```text
Ostia: SCI with minimal kernel support
Monitored app disallowed from making monitored sys calls
  - Minimal kernel change  (... but app can call close() itself)
Sys-call delegated to an agent that decides if call is allowed
  - Can be done without changing app ... using a libc stub

  user space:  [monitored application | libc] --fopen("/etc/passwd","r")--> [agent] <-- [policy file for app]
                                                                            |
  OS Kernel:                                                                v
```

İşleyiş:

- Bir ajan (agent) vardır ve kurallara sahiptir; `filter.json`'daki gibi kurallar ajana yüklenir. Ajan reference monitor'dür.
- Bir libc stub'ı oluşturulur. Hoca bunu web teknolojilerindeki "proxy" kavramına benzetti; programlamada, yerel ya da uzak (remote procedure call) yordam çağrısında buna stub denir.
- Bu stub libc'de, filtrelenmesini istediğimiz sistem çağrılarını ajana yönlendirir; diğerleri doğrudan gerçek libc'ye gider.
- Ajan onaylarsa çağrıyı kendisi çekirdeğe iletir. Çekirdeğe giriş-çıkış yine birdir, ilk `ptrace` örneğindeki gibi birden fazla değil. Sistem çağrısı dışındaki her şey normal fonksiyon çağrısı olarak gerçekleşir: en yüksek performans.

Avantajlar:

- Her şey kullanıcı uzayındadır; çekirdekte hiçbir şey değişmez. Taşınabilirlik (portability) açısından iyidir, çekirdekte değişiklik yapılamayan durumlarda doğrudan kullanılabilir.
- İşlem gücü ve bellek kısıtlı sistemlerde kullanılabilir.
- Ajan tek kopyadır; her uygulama için ayrı kopya yoktur. Ajan kendisine gelen uygulamayı politika dosyasıyla eşleştirir: tarayıcıysa tarayıcı politikasını, web sunucusuysa web sunucusu politikasını. N uygulama için bir ajan vardır.
- Ajan öldürülürse ya da devre dışı kalırsa uygulamalar çalışamaz, çünkü stub'dan ajana giden yol işlemez. Böylece "reference monitor devre dışı kalınca uygulamalar da devre dışı kalmalı" şartı sağlanır.

## 12. Sanal Makinelerle İzolasyon

Hoca, başlangıçtaki sıradan biraz farklı olsa da proses izolasyonunu bildikten sonra sanal makineleri anlamanın daha rahat olacağını söyleyerek VM'lere geçti; ardından thread seviyesine (SFI) bakılacaktı.

### 12.1 NSA NetTop

Askeriyede tasnif dışı ve tasnif edilmiş (classified) veri diye geçen, yani özel nitelikli ve sıradan verinin aynı donanım platformunda işlenebilmesi için ABD'deki National Security Agency (NSA), Linux kullanarak NetTop adlı bir ortam oluşturdu. Ortam aslında sanal makinelerden yararlanır; o dönemde var olan sanal makine monitörlerini (KVM, QEMU gibi; Xen) kullanır, çok özel bir şey yapmaz. Bir host işletim sistemi, üzerinde bir sanal makine monitörü vardır. VM1'de bir guest işletim sistemi ve uygulamalar, VM2'de başka bir guest işletim sistemi ve uygulamalar çalışır. Temel nokta şudur: VM1 yalnız sınıflandırılmış, gizli bilgi işleyebilir; diğeri internete bakan bir web servisi sunan sunucu olabilir.

### 12.2 VM'lerin tarihi

Slayt "Why so popular now?" (ekrandan, 01:35:00):

```text
VMs in the 1960's:
  - Few computers, lots of users
  - VMs allow many users to shares a single computer
VMs 1970's - 2000:  non-existent
VMs since 2000:
  - Too many computers, too few users
      Print server, Mail server, Web server, File server, Database, ...
  - VMs heavily used in private and public clouds
```

Hoca slayttan farklı olarak şunu anlattı: VM kavramı yaklaşık 60 yıllıktır, 1960'tan beri vardır. 1970'te ticari hale gelir ve 2000'lere kadar 30 yıl boyunca yalnız IBM'in doğrudan kullandığı, ticarileştirdiği ve olgunlaştırdığı bir teknolojidir. IBM sistemlerinde cihaz erişiminden işlemci kullanımına kadar istisnasız her seviyede, yazılım ve donanım seviyesinde sanallaştırma yapılır. 2000 yılıyla VMware bu teknolojiyi Intel mimarisine taşımaya karar verir; o dönemde Linux belirli bir olgunluğa ulaşmış, sanallaştırma projeleri başlamıştır. Bugün özel ve genel bütün bulut ortamları VM mantığıyla yürür; container'lar bile sonuçta VM altında çalıştırılır. Yazıcı, e-posta, web, dosya, veritabanı sunucuları ve akla gelebilecek her uygulama.

Bir tarafta 1970'ten 2000'e olgunlaşmış, hem yazılım hem donanım olarak oturmuş bir VM teknolojisi vardır. Diğer tarafta, kurumsal sistemlere göre orta seviyede kalan sunucu ve masaüstü sistemlerinin donanımı yeterince olgun değildir ve sanallaştırma teknolojisinin kendisi de belirli aşamalardan geçerek olgunlaşmak zorundadır. Bu dönemde VM kullanılırken bile güvenlik sorunları yaşanmıştır.

### 12.3 Hypervisor güvenlik varsayımları

Hypervisor, VM'lerin oluşturulmasını, başlatılmasını, sonlandırılmasını ve kaynak atanmasını sağlayan ara katmandır. Güvenlik açısından beklentiler:

- Kötü amaçlı program bir VM içinde çalışan işletim sistemini ve oradaki uygulamaları ele geçirebilir.
- Ama ele geçirdiği VM'in sınırları dışına çıkamaz: hypervisor'ı (virtual machine monitor) ve varsa onun altındaki host işletim sistemini ele geçiremez.
- Aynı donanım ve aynı hypervisor üzerinde çalışan diğer VM'lere ulaşamaz.

Bunun için reference monitor ilkeleri hypervisor için de geçerlidir: basit ve kısa olmalı, analiz edilip bilinen güvenlik zafiyetlerini içermediği garanti edilebilmelidir.

## 13. Gizli Kanallar (Covert Channels)

2000'den bugüne Intel ve benzeri mimarilerdeki olgunlaşma sürecinde öne çıkan sorunlardan biri gizli kanaldır (covert channel). Birbirinden izole olduğunu düşündüğümüz iki bileşen arasında öngöremediğimiz, tanımlı olmayan bir haberleşmenin gerçekleşmesidir. Slayt (ekrandan, 01:40:00 ve 01:45:00):

```text
Covert channel: unintended communication channel between isolated components
  - Can leak classified data from secure component to public component

  [ Classified VM: secret doc --> malware ] ....covert channel....> [ Public VM: listener ] -->
  [                              hypervisor                                               ]
```

Hoca günlük hayattan akrostiş örneğini verdi: şiirleri soldan sağa satır satır okuruz, ama şair her satırın ilk harflerini yukarıdan aşağıya okununca başka bir kelime ya da cümle çıkacak şekilde yazabilir. Mevcut bir verinin içine gömülmüş, beklemediğimiz yönde okunan bir bilgi.

### 13.1 Senaryo

NetTop ortamını düşünün: hypervisor üzerinde biri public, diğeri classified iki VM. Public VM internetten gelen bir saldırıyla ele geçmiş ve orada `listener` adlı bir proses çalışıyor. Classified VM'in kalın duvarları var, gizli belgenin (secret doc) oradan dışarı çıkmayacağı düşünülüyor.

Ancak sistemde çalışan bir mühendis sosyal mühendislikle kandırılıyor ve evinde kullandığı, büyük olasılıkla internete bağlı (e-posta okuyan, web'de gezen, bankaya bağlanan, mesajlaşan) bilgisayarı ele geçiriliyor. Evde kullandığı USB belleği bir an classified VM'in bulunduğu sistemde de kullanıyor ve malware bu yolla classified VM'e taşınıyor. Hoca bunun yaşanmış ve sürekli yaşanan bir olay olduğunu söyledi.

Benzer bir örnek: Bir dönem Türkiye'de de satılan, Çin'den gelen akıllı fotoğraf çerçeveleri vardı. Kenarına USB takılıyor, içindeki JPEG ya da PNG resimler dönüşümlü gösteriliyordu. Bu çerçevelerden virüs çıktı: takılan USB'ye bulaşıyor, USB daha sonra bilgisayara takılınca virüs bilgisayara taşınıyordu. Ne kadar akıllıca görünse de dikkatli olmak gerekir.

### 13.2 Noisy neighbor ve CPU zamanlama kanalı

İki VM birbirinden tamamen izoleyken veri nasıl dışarı çıkar? İlk hypervisor'lar özellikle işlemci kullanımında VM'lere sınır koyma konusunda yetersizdi. Örneğin 2 GHz'lik bir işlemcinin 1,5 GHz'ini classified'a, 500 MHz'ini public'e vermek mümkün değildi. Bellekte bu çok kolaydır (birine 2, birine 4 verilir), ama işlemcide çevrimler (cycle) üzerinden yapılması gerekir ve zordur; bu noktaya sonradan gelinebildi.

Bu sınır yokken VM'lerden biri bir anda daha fazla işlemci kullanırsa diğeri otomatik olarak yavaşlar. Bu soruna noisy neighbor denir. Hocanın benzetmesi: apartmanda sessizce çalışmak istiyorsunuz ama yan daire müziği sonuna kadar açmış. Müziğin normalde sizin dairenize geçmemesi gerekir ama geçer; ortak alan kullanılıyor, arada izolasyon var ama yeterli değil.

Kanalın işleyişi:

- Malware'i de listener'ı da aynı kişi yazmıştır.
- Gecenin herhangi bir anında malware, ele geçirdiği gizli belgedeki bilgiyi bit bit dışarı çıkarmaya karar verir. Belirli bir süre, örneğin 3 saniye boyunca CPU'yu yoğun kullanan bir iş yapar ya da yapmaz.
- Aynı zaman dilimlerinde listener hep aynı işi yapar ve yalnız o işin bitme süresini ölçer. Malware CPU'yu yoğun kullanıyorsa listener'ın işi geç biter, kullanmıyorsa çabuk biter.
- Bu, 3 saniyelik dilimlerle art arda tekrarlanır. Derste verilen dizi: çabuk, yavaş, yavaş, çabuk, çabuk; bu da 1 0 0 1 1 olarak okunur (çabuk = 1, yavaş = 0).
- Bilgi bit bit listener'a aktarılır, listener da onu dışarı çıkarır.

Bunu önlemek zordur. Çözüm, hypervisor'da CPU kullanımına sınır koymaktır: bu VM en fazla 1 GHz, şu 2, bu 1,5 kullanabilir. O zaman işlemcinin toplam performansı, üzerinde çalışan VM'lerin anlık kullanımlarından karşılıklı olarak etkilenmez ve böyle bir bilgi paylaşımı gerçekleşemez.

> **Hocanın vurgusu:** Önbellek çekişmesi (cache contention), kesme gecikmeleri, dosyaların kilitlenip kilitlenmemesi gibi o kadar çok nokta var ki, bunlarla kurulabilecek gizli kanalların hepsini yok etmek mümkün değil. Yaşandıkça, ortaya çıktıkça, analiz edilip sebebi anlaşıldıkça bunları yok edecek yöntemler de geliştiriliyor.

### 13.3 Bulutta ve son kullanıcıda VM izolasyonu

Bulut ortamında durum çok daha tehlikelidir: VM'lerden biri bir müşteriye, diğeri başka bir müşteriye aittir. Aralarında veri sızması ticari olarak ciddi bir sorundur. Hoca bulut örneği slaytında Xen hypervisor'ın kullanıldığını belirtti. Xen'in özelliği host işletim sistemine ihtiyaç duymamasıdır; doğrudan birinci seviye sanallaştırma yapar, bu yüzden performansı daha yüksektir. Tam bir işletim sistemi değildir; donanımı çoğullar.

Son kullanıcı olarak da VM'leri kullanırız: biri iş, biri kişisel; biri tek kullanımlık (disposable), yükleyip bozup değiştirebileceğimiz; biri parolaların tutulduğu. Slayt (ekrandan, 01:50:00):

```text
VM isolation in practice: end-user
Qubes OS: a desktop/laptop OS where everything is a VM
  - Runs on top of the Xen hypervisor
  - Access to peripherals (mic, camera, usb, ...) controlled by VMs

  [Vault VM: Pwd/U2F Manager | Debian OS]  [Work VM: Word, Chrome | Windows OS]  [Whonix VM: Force all traffic through Tor | Debian OS]
  [                              Xen hypervisor                                                                       ]
  [                              Hardware                                                                             ]
```

Qubes OS hem masaüstünde hem dizüstünde çalışır, Xen üzerine kuruludur ve her şey bir VM'dir. Whonix VM bütün trafiği Tor üzerinden çıkarır, böylece kimliğiniz anlaşılmaz. Burada bütün veriler kullanıcının kendisine aittir; VM'ler arası bir sızıntının oluşturacağı risk daha düşüktür. Bulutta ise ticari olarak çok ciddi bir sorundur.

## 14. Hypervisor Tespiti: Red Pill

### 14.1 İşletim sistemi sanal ortamda olduğunu anlayabilir mi?

Kesinlikle anlayabilir. Bunun uygulama tarafına yansıması hem iyi hem kötü sonuçlar doğurabilir.

- **Malware analizi:** Malware ya statik ya dinamik analiz edilir. Statik analiz çalıştırmadan, kaynak kod üzerinden yapılır. Ama malware'in bazı bileşenleri yalnız çalışınca aktif hale gelir: kendi içinde şifrelenmiş bir bölgeyi çalışınca çözüp çalıştırır ya da çalışınca bir adresten ek bir parça yükler. Bu yüzden statik analizle tamamen anlamak mümkün değildir. Malware, analiz ve tersine mühendislik için bir hypervisor üzerinde çalıştırıldığını fark ettiği anda normal davranır.
- **Donanım yazılımı:** Belirli bir donanımı sürmek için yazılmış bir yazılım, donanımın gerçek değil sanal olduğunu fark edince çalışmayabilir, kendini durdurabilir. Bu iyi bir şeydir, çünkü donanım yerine yazılımla konuşacağını anlamıştır.
- **DRM (Digital Rights Management):** İnternetten izleme başına ödeme (pay per view) ile bir içeriği örneğin 48 saatliğine kiralarsınız. Gerçek donanımda bunu uygulamak kolaydır: içerik şifreli gelir, süre dolunca sağlayıcıyla konuşularak içerik yerelde çözülemez hale gelir. Dosya elinizdedir ama çözemezsiniz ya da çözmenin maliyeti satın almaktan yüksektir. Ancak içerik sonunda ya ses kartına ya grafik kartına çözülmüş olarak gider. Sanal makinede bu kartlara erişim için arada bir yazılım vardır; o yazılıma bağlanılıp ekrana gönderilen her kare tek tek alınıp yazılırsa, kriptografik olarak korunan film birebir yeniden üretilmiş olur. Bu yüzden DRM yazılımı sanal ortamda çalışmamalıdır; bu da bir saldırı olarak düşünülebilir.

### 14.2 Red pill ve blue pill

Matrix filminden güvenliğe teknik terim olarak giren bir kavram (ekrandan, 01:55:00). Red pill: durumun farkındasınız ve karşı koymaya çalışıyorsunuz. Blue pill: olaydan haberdar değilsiniz, bulunduğunuz ortamı sanal da olsa gerçek kabul edip ona göre ilerliyorsunuz. Bir hypervisor'ın var olup olmadığını, böyle bir ortamda çalışılıp çalışılmadığını anlamak için uygulanan yöntemlerin tamamına red pill teknikleri denir.

Örnek teknikler:

- **Çelişen donanım bilgisi:** i440BX, Intel'in zamanında "motherboard'ların Mercedes'i" sayılan bir anakartın yonga setiydi. Yüksek performanslıydı ama 8 GB RAM ya da çift CPU desteklemiyordu. VM'de kurulu bir işletim sisteminde, bilgisayar özelliklerine ya da `/proc` altındaki CPU ve bellek bilgisine bakınca 8 GB RAM ve çift CPU görünürken yonga seti i440BX görünüyorsa bunlar birbiriyle çelişir. İşletim sistemi sanal ortamda çalıştığını anlar.
- **Önbellek zamanlaması:** Önbellek paylaşılmak zorunda olduğu için, o işlemci mimarisinde önbelleğin sağlaması beklenen performans artışı görülmez. Raporlanan işlemci modeli, hızı (ör. 2,8 GHz i7) ve önbellek miktarı biliniyorsa, belirli bir komut dizisinin önbellekte 20 bin kez çalıştırılmasının ne kadar süreceği hesaplanabilir. Ölçülen süre bunun iki, üç katı çıkarsa sanallaştırma anlaşılır. Araya ne kadar ince ve optimize olursa olsun bir yazılım katmanı girdiği için ek gecikmeler olur.
- **TLB:** Sanal bellek yönetiminde en kritik donanım parçalarından biri Translation Lookaside Buffer'dır (TLB). TLB de paylaşılmak zorundadır; varlığı ve sanal olarak parçalara bölünüp kullanıldığı anlaşılabilir. Hoca, Intel işlemcilerinde TLB'nin bir prosesten diğerine geçerken düzgün sıfırlanmamasından kaynaklanan bir güvenlik zafiyeti oluştuğunun da bilindiğini söyledi.

### 14.3 Tarayıcıda hypervisor tespiti

Slayt (ekrandan, 02:00:00):

```text
Hypervisor detection in the browser [HBBP'14]
Can we identify malware web sites?
  - Approach: crawl web, load pages in a browser running in a VM,
              look for pages that damage VM
  - The problem: Web page can detect it is running in a VM
       How? Using timing variations in writing to screen
  - Malware in web page becomes benign when in a VM
       => evade detection
```

2014 tarihli bir yayın, tarayıcının (Chrome, Firefox, Opera, Safari) hypervisor'da çalışıp çalışmadığını fark edip edemeyeceğini sorar. Bu önemlidir, çünkü sayfaların iyi mi kötü mü olduğunu anlamak için yöntemlerden biri web sayfalarını taramaktır (crawling): içeriği VM'deki bir tarayıcıya yükleyip çalıştırırız. Sayfa VM'i ele geçiriyorsa kötü, sorunsuz çalışıyorsa normal diye etiketleriz. Malware sandbox'ta ya da VM altında çalıştığını anlarsa normal davranır.

Hoca, cevabı slaytı görmeden bir an düşünmeyi önerdi. Ağ erişimi gibi şeyleri ölçerek sanallaştırmayı anlamak kolay değildir, çünkü orada çok varyasyon vardır. Ama render edilen bir sayfanın ekranda görüntülenme süresi kesinlikle ölçülebilir. Günümüz grafik kartlarının performansına göre bakıldığında araya giren sanallaştırma katmanları her zaman ölçülebilir bir yavaşlamaya yol açar. Bu durumda JavaScript ile gelen malware normal davranır ve kendini kesinlikle göstermez. Red pill tekniğinin önemi ve hangi tekniği kullanmanın olaylara farklı bakmayı sağladığı burada ortaya çıkar.

Sonuç olarak mükemmel hypervisor yoktur. Günümüzün hypervisor'ları doğal olarak iki konuya odaklanır: uyumluluk ve performans. Sonuçta yazılım oldukları için tam şeffaflık (full transparency) sağlayamazlar; bu yüzden çok ince noktalardan varlıkları anlaşılabilir.

## 15. Software Fault Isolation (SFI)

### 15.1 Çıkış noktası: güvenilirlik

Son konu thread seviyesinde izolasyondur. Proses seviyesindeki Janus 1996 tarihliydi; SFI'nin tarihi 1993, daha da eskidir. Başlangıcı güvenlik değil, işletim sistemi çekirdeğinin sağlamlığı ve güvenilirliğidir.

- Çekirdekte, cihazları kullanmak için aygıt denetleyicileriyle doğrudan konuşan sürücüler (driver) vardır. Bunlar çekirdek adres uzayında çalışır; çekirdek bir proses, sürücüler de bağımsız akışlar olarak birer thread gibidir. Birindeki sorun çekirdeğin tamamen çökmesine yol açabilir (Windows'taki meşhur mavi ekran, blue screen of death).
- Benzer şekilde Java'dan JNI üzerinden native kütüphanelere erişilir. JVM kendini kendi içinde koruyabilir, ama native kütüphanedeki bir çatlak diğer Java thread'lerinin ve dolayısıyla JVM'in çökmesine yol açabilir.

Bu işi proseslerle yapmak güzeldir ama yavaştır: prosesler arası etkileşim işletim sistemi üzerinden, yani çekirdeğe girip çıkarak olur. Bunun olmadığı yöntemler de vardır ama thread'ler kadar esnek değildir. Başka bir çözüm gerekir.

### 15.2 SFI yaklaşımı

Çözüm, Assembly'den bilinen kod segmenti ve veri segmenti kavramına dayanır. Slayt (ekrandan, 02:05:00):

```text
SFI approach:  Partition process memory into segments
   | code segment | data segment | code segment | data segment | ........ |
   |<------- app #1 ------------>|<------- app #2 ------------>|
  - Locate unsafe instructions:  jmp, load, store
     - At compile time, add guards before unsafe instructions
     - When loading code, ensure all guards are present
```

Bir prosesin belleği içerdiği thread'lere göre segmentlere bölünür ve donanım özelliklerinden yararlanmadan, yalnız yazılımla bir parçanın diğerini etkilemesi engellenir. Donanım desteği olursa harika olur, ama olmadan da yapılabilir. Güvenilir olmayan komutlar `jmp`, `load` ve `store`'dur; üçü de belleğe erişebilir. Derleme sırasında bu komutların önüne koruyucu (guard) yerleştirilir. Hoca bunun uzak bir kavram olmadığını hatırlattı: StackGuard'daki canary ve kBouncer'daki koruma mekanizması da birer guard'dı (bouncer'a "fedai" denmişti). Kod yüklenirken de bu guard'ların içeride olduğundan emin olunmalıdır.

### 15.3 RISC'te guard kodu

Yapının ilk uygulandığı işlemci MIPS'tir; RISC mimarisinde, bol register'lı bir işlemci. MIPS yerine ARM ya da PowerPC de denebilir, onlar da RISC'tir. Bol register'dan ikisi, dr1 ve dr2, kenara ayrılır. Bu, derleyicinin kaynak koddan nesne kodu üretirken bu register'ları kaynak kodla ilgili işler için kullanmayacağı, yalnız guard denetimleri için kullanacağı anlamına gelir. dr2 her zaman ilgili thread'in segment kimliğini tutar.

Örnek komut: R12'ye, R34 register'ının gösterdiği adresin içeriği yüklenecek (dolaylı yükleme, indirect load). Bu C'deki işaretçi kullanımından farksızdır. Hocanın anlattığı guard adımları şunlardır (slayttaki komut yazımı karelerde yok, adımlar altyazıdan kuruldu):

```text
R12 <- [R34]                       ; korunacak dolaylı yükleme

dr1 <- R34                         ; adres ayrılmış register'a alınır
scratch <- dr1 >> 20               ; 20 bit sağa kaydırma: segment kimliği
scratch == dr2 ?                   ; aktif segment kimliğiyle karşılaştır
  eşit değilse: erişimi durdur (trap)
R12 <- [dr1]                       ; eşitse yükleme yapılır
```

<!-- BELİRSİZ: Guard kodunun slayttaki tam komut yazımı karelerde görünmüyor; yukarıdaki satırlar hocanın sözlü anlatımından kuruldu. -->

Sayılar şöyle çıkar (32 bitlik adres):

- 20 bit sağa kaydırınca geriye üst 12 bit kalır; bu segment kimliğidir. $2^{12} = 4096$ segment vardır.
- Alt 20 bit segment içindeki ofsettir; her segment $2^{20}$ bayt $= 1$ MB'tır.
- Hepsi toplanınca $4096 \times 1\ \text{MB} = 2^{32}$ bayt $= 4$ GB eder.

Tek komut yerine beş komut çalışır, ama hata çıkınca nedeni çok net görülür.

Optimizasyon: hiç karşılaştırma yapmadan R34'ün üst 12 bitini sıfırlayıp segment register'ı ile OR'larız. Böylece segment değeri olması gereken değere eşitlenir ve erişim o adrese yapılır. Hoca ikisini şöyle karşılaştırdı:

- **Denetleyen sürüm:** Development ve debug için uygundur, çünkü hata varsa hangi adreste ve neden olduğu görülür.
- **Zorlayan (OR'layan) sürüm:** Performansı daha yüksektir, production için uygundur.

Geliştirme sırasında derleyiciye bir seçenek verilip ilk tarzda kod ürettirilir; debug edilip tamam denince diğer seçenekle ikinci tarzda kod ürettirilir.

Dolaylı adrese doğrudan atlama (`jmp` ile, adresin parantez içinde işaretçi olarak kullanıldığı durum) için de benzer şekilde guard ile o adresin denetimi yapılmalıdır; fark yoktur.

### 15.4 Cross-domain çağrılar

Uzak yordam çağrısından (RPC) gelen bir kavramdır: domain call. Bir tarafta çağıran (caller), diğer tarafta çağrılan (callee) vardır. Slayt (ekrandan, 02:10:00):

```text
caller domain                                   callee domain
  call draw  --> br addr --> [call stub] -->      draw:
                                                  return --> br addr
  (geri dönüş) <-------- [ret stub] <-----------------------
  br addr / br addr / br addr                     br addr / br addr / br addr

  - Only stubs allowed to make cross-domain jumps
  - Jump table contains allowed exit points
      - Addresses are hard coded, read-only segment
```

Her iki taraf da normal çalıştığını düşünür: biri `call` ile `draw`'u çağırır, öbürü `return` ile döner. Ama hem `call` hem `return` atlamaya (jump) dönüştürülür; slayttaki `br` branch'in kısaltmasıdır ve jump ile eş anlamlıdır. `call draw`, bir tabloda hangi adrese dallanılacağı şeklinde dönüştürülür; parametreler aktarılır, `draw` çalışır; `return` da yine bir dallanma ile nereye dönüleceğini belirler. Aslında doğrudan `call` ve `return` yoktur, hep dallanma vardır. Güzelliği şudur: dallanma adreslerinin bulunduğu bölge bellek yönetim donanımıyla salt okunur yapılır, bu yüzden değiştirilemez. Bir thread başka bir thread'teki bir şeyi çağıracaksa ya da bir prosesin içinde bir nokta başka bir noktayı çağırmak istiyorsa, adreslerin birbirine girmemesi ve doğruluğu bu şekilde garanti edilir.

### 15.5 Performans ve x86 sorunları

Linux'ta MPEG oynatmak için kullanılan MPEG Play, bu yönteme göre yeniden derlendiğinde aynı donanımda yaklaşık %4 yavaşlar; sorun sayılmayacak kadar azdır.

Ne yazık ki SFI bazı mimarilere uygun değildir; x86 bunlardan biridir:

- Intel mimarisindeki komutlar değişken uzunluktadır: aynı komutun belleğe referans veren biçimi ile register'a referans veren biçimi farklı uzunluktadır. Guard'ları yerleştirirken ciddi hesap gerekir.
- Klasik register'lar (AX, BX, CX, DX) kullanılıyorsa şans azdır. AX akümülatördür ve dönüş değerini tutar; geriye BX, CX, DX kalır. Bunlardan ikisi ayrılırsa geriye bir register kalır; olacak şey değildir.
- Intel işlemcisi CISC'tir: neredeyse bütün komutlar doğrudan belleğe erişebilir, işlenenlerden biri bellek olabilir (AND, OR, XOR gibi). RISC'te ise belleğe erişebilen üç komut vardır: `load`, `store` ve atlama (`call` da dönüşü sağlayan bir atlama türüdür).

Bu yüzden RISC için çok etkili olan yöntem Intel'de daha sorunludur. Hoca, yeni nesil Intel işlemcilerine bu tür şeyleri desteklemek için genel amaçlı register'lar eklendiğini ve bunun SFI'yi kullanılabilir hale getirdiğini söyledi; önceki derslerde görülen CET, kBouncer'da kullanılan yapı ve dallanma kaydı gibi özellikleri de hatırlattı. Ancak bu kod yalnız yeni işlemcilerle uyumludur; önceki işlemcilerde o register'lar olmadığı için çalışmaz. Milyonlarca işlemci satılmışken yeni çıkan uygulamanın bunlarda çalışmaması ticari olarak değerlendirilmesi gereken bir durumdur.

> **Ders sonrası not:** Hoca ek genel amaçlı register'ların i3/i5/i7 kuşağıyla geldiğini söyledi. Büyük olasılıkla kastedilen, x86-64 (64 bit) mimarisiyle eklenen R8–R15 register'larıdır; bunlar Core i serisinden önce gelmiştir.

## 16. İzolasyon: Özet

Slayt (ekrandan, 02:15:00):

```text
Isolation: summary
  - Many sandboxing techniques:
      Physical air gap, Virtual air gap (hypervisor),
      System call interposition (SCI), Software Fault isolation (SFI),
      Application specific (e.g. Javascript in browser)
  - Often complete isolation is inappropriate
      - Apps need to communicate through regulated interfaces
  - Hardest aspects of sandboxing:
      - Specifying policy: what can apps do and not do
      - Preventing covert channels
```

Fiziksel air gap, sanal air gap, sistem çağrısı araya girme, yazılım hata izolasyonu ve tarayıcıdaki JavaScript gibi uygulamaya özgü yöntemler görüldü. Amacımız tamamen izole etmek değildir; zaten anlamlı da değildir, uygulamaların birbiriyle konuşmasını isteriz. İstediğimiz, bu haberleşmenin bizim belirlediğimiz ve denetlediğimiz arayüzler üzerinden yapılmasıdır.

> **Hocanın vurgusu:** Ne olursa olsun kurallar çok önemli. Yönteminizin hızlı, düzgün ve iyi çalışmasını tabii ki garanti altına almak zorundasınız; ama kurallarınızda sorun varsa zafiyetler olur.

Gizli kanallar çoğu zaman önceden öngörülemez: yaşanır, sorun çıkar, kapsamlı bir analiz yapılır ve orada bir gizli kanal olduğu anlaşılır. Yapabileceğimiz şey, mevcut gizli kanal analizlerinden ve nelerin gizli kanal olarak kullanılabileceğinden haberdar olmak; böylece geliştireceğimiz sistemlerde gizli kanal oluşmasını engelleyecek önlemleri alabiliriz.

## Örnek Sorular

Derste ayrı bir alıştırma ya da quiz gösterilmedi. Aşağıdakiler hocanın anlatım sırasında sınıfa sözlü olarak sorduğu sorulardır.

**Soru 1** (derste sözlü, 00:25:57): `chroot /tmp/guest` ardından `su guest` yapıldığında effective UID'yi değiştirmenin amacı ve anlamı nedir?

> **Çözüm (derste verildi):** Bütün erişim denetimlerinde yetkilendirme effective UID üzerinden yapılır. `su guest` mevcut prosesin effective UID'sini `guest`'in UID'si yapar; oturum artık `guest` gibi davranır. `su` arka planda effective UID'yi ayarlayan bir sistem çağrısı kullanır.

**Soru 2** (derste sözlü, 00:31:31): Sıradan bir kullanıcının chroot çalıştırabildiği bir sistemde kullanıcı kendi `aaa/etc/passwd` dosyasını hazırlayıp `chroot aaa` ve `su root` derse, `su` parolayı hangi bilgilerle karşılaştırır?

> **Çözüm (derste verildi):** `/etc/passwd`'deki root bilgileriyle; ama chroot yüzünden erişilen `/etc/passwd`, kullanıcının kendi hazırladığı `aaa/etc/passwd` dosyasıdır. Kullanıcı oraya yazdığı parolayı girerek root yetkisi alır. Bu yüzden chroot yalnız root tarafından kullanılmalıdır.

**Soru 3** (derste sözlü, 00:46:27): `ptrace` tabanlı izlemede uygulamayı öldürme yetkisi monitördeyse ve saldırgan monitörü öldürürse uygulamayı kim, nasıl durdurur?

> **Çözüm (derste verildi):** Kimse. Monitor ölünce uygulamayı durduracak bir mekanizma kalmaz; saldırgan monitörü devre dışı bırakarak uygulamadaki açığı kullanılabilir hale getirebilir. Reference monitor'ün "çökerse her şeyi durdurmalı" şartı bu yaklaşımda sağlanmaz. Ostia'da ise ajan ölünce uygulamaların çağrıları ilerleyemediği için şart sağlanır.

**Soru 4** (derste sözlü, 00:52:09): Monitörün onayı ile işletim sisteminin `open("me")` çağrısını yürütmesi arasında başka bir prosesin sembolik bağlantıyı `/etc/passwd`'e çevirmesiyle oluşan hataya ne ad verilir?

> **Çözüm (derste verildi):** Time of check / time of use (TOCTOU) hatası. Denetim ile kullanım atomik değildir; aradaki değişiklik denetimi geçersiz kılar. Çözüm, denetim ile kullanımın atomik yapılmasıdır.

**Soru 5** (derste sözlü, 01:50:12): Bir işletim sistemi sanal ortamda çalışıp çalışmadığını anlayabilir mi?

> **Çözüm (derste verildi):** Kesinlikle anlayabilir. Örnekler: i440BX yonga seti ile 8 GB RAM ve çift CPU gibi çelişen donanım bilgisi; paylaşılan önbellek yüzünden beklenenin iki, üç katı süren ölçümler; paylaşılan TLB'nin izleri; tarayıcıda ekrana çizim süresindeki farklar.

**Soru 6** (derste sözlü, 02:07:29): SFI'de adres 20 bit sağa kaydırılıp segment kimliğiyle karşılaştırılıyorsa kaç segment vardır ve her segment ne büyüklüktedir?

> **Çözüm (derste verildi):** 32 bitlik adreste 20 bit kaydırınca 12 bit kalır: $2^{12} = 4096$ segment. Her segment $2^{20}$ bayt $= 1$ MB. Toplam $4096 \times 1\ \text{MB} = 4$ GB. Kaydırılan değer dr2'deki aktif segment kimliğiyle karşılaştırılır.

## Dersin Toparlaması

Bu derste, güvenilmeyen kodu çalıştırmak zorunda olduğumuz kabulünden yola çıkılarak kısıtlama (confinement) ilkesi farklı seviyelerde incelendi. Donanım seviyesinde air gap en güçlü ama yönetimi en zor çözümdür. Sanal makineler aynı ayrımı daha verimli sağlar, ama gizli kanallar ve hypervisor tespiti gibi yeni sorunlar getirir. Proses seviyesinde chroot ve FreeBSD jail dosya sistemi (ve jail'de ağ) erişimini sınırlar; sistem çağrısı araya girme ise `ptrace` tabanlı monitörlerden seccomp-bpf ve Ostia gibi daha verimli ve daha güvenli tasarımlara evrilmiştir. Thread seviyesinde SFI, belleği segmentlere bölüp güvensiz komutların önüne guard koyarak aynı adres uzayındaki bileşenleri birbirinden ayırır.

Bütün yöntemlerin ortak noktası reference monitor kavramıdır: atlatılamamalı, çökerse her şeyi durdurmalı, küçük ve doğrulanabilir olmalıdır. Hocanın dersin başından sonuna tekrarladığı iki ders ise şunlardır: yöntem ne kadar iyi olursa olsun kurallar yanlışsa uygulama denetimi delip geçer; gizli kanallar ise önceden öngörülemez ve ancak bilinen analizler takip edilerek önlenebilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
