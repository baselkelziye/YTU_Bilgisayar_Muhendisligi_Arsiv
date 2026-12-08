# Ders 5 Çalışma Özeti: İzolasyon ve Kısıtlama (Confinement): chroot, Sistem Çağrısı Araya Girme, Sanal Makineler ve SFI

## Genel Konular

- Kısıtlama (confinement) neden gerekli?
  - Önceki derste görülen en az yetki ilkesi (least privilege) ve yetki ayrımı (separation, compartmentalization) bu dersin çıkış noktasıdır. Bu derste izolasyona (isolation) yoğunlaşılır.
  - Güvenilmeyen kod çalıştırmak bir gerçektir: kaynağı bilinmeden kurulan uygulamalar, tarayıcıya sürekli gelen JavaScript kodları, eklentiler, PDF okuyucular, Outlook gibi e-posta istemcileri, Sendmail sunucusu, DNS'in temel uygulaması. Saldırganları incelemek için kurulan tuzak sistemler (honeypot) de ele geçirileceği bilinerek kurulur.
  - Bir uygulamanın kötü davrandığı fark edildiğinde yapılabilecek şey çoğunlukla onu sonlandırmaktır; bu da hizmet kesintisi demektir.
  - Tanım: kötü davranan bir uygulamanın sistemin geri kalanına zarar verememesini sağlamak (ekrandan, 00:10:00). Türkçe karşılığı: sınırlamak, bir hücrenin içine almak, etrafını çitle çevirmek.
- Kısıtlamanın uygulandığı seviyeler (ekrandan, 00:10:00, 00:15:00, 00:20:00)
  - Donanım: her uygulama ayrı donanımda, ayrı ağda çalışır (air gap, hava boşluğu).
  - Sanal makine (VM): tek donanım bir hypervisor ile çoğullanır; her uygulamaya bir VM ve bir işletim sistemi düşer (sanal air gap).
  - Proses: aynı işletim sistemindeki prosesler bellek olarak zaten izoledir; sistem çağrıları denetlenerek davranış olarak da izole edilir (System Call Interposition, SCI).
  - Thread: aynı adres uzayını paylaşan thread'lerin izolasyonu (Software Fault Isolation, SFI).
  - Uygulama seviyesi: tarayıcıdaki JavaScript ya da WebAssembly gibi "uygulama içinde uygulama" durumları; thread seviyesine çok benzer.
- Reference monitor
  - Uygulamadan çıkan her isteği inceleyen, kabul ya da reddeden kod parçasıdır. İşletim sisteminde doğal yeri sistem çağrılarıdır.
  - Üç özellik: kesinlikle atlatılamamalı (bypass edilememeli); bütünlüğü bozulursa denetlediği bütün uygulamaları da sonlandırmalı; analiz edilip doğrulanabilecek kadar küçük olmalı.
- chroot ve jail
  - `chroot /tmp/guest` dosya sisteminin başlangıç noktasını (kök dizini) değiştirir, `su guest` effective UID'yi `guest` yapar. Yalnız root çalıştırabilir (ekrandan, 00:25:00).
  - Çekirdek, chroot dizinini prosesin kontrol bloğunda tutar ve prosesten gelen her dosya adının başına ekler: `fopen("/etc/passwd")` aslında `/tmp/guest/etc/passwd` olur.
  - Kısıtlanan ortamda temel komutların çalışması için `/bin`, `/usr/bin`, `/sbin`, `/usr/sbin` içeriği kopyalanmalı ya da bağlanmalıdır. Bunu kolaylaştıran araç Jailkit'tir (`jk_init`, `jk_check`, sınırlı bir kabuk). Basit chroot ağ erişimini kısıtlamaz.
  - Erken kaçış: göreli yollar. `fopen("../../etc/passwd", "r")` çağrısı `fopen("/tmp/guest/../../etc/passwd", "r")` olur ve gerçek `/etc/passwd`'e ulaşır (ekrandan, 00:30:00). Sonradan çekirdekte `../` filtrelenmiştir.
  - Sıradan kullanıcının chroot çalıştırabildiği bir Unix türevinde kullanıcı kendi dizininde sahte bir `etc/passwd` oluşturup chroot yapar, sonra `su root` ile root yetkisi alır. Bu yüzden chroot yalnız root'a açık olmalıdır.
  - Root olarak chroot içinde kalmak anlamsızdır: sistemi yeniden başlatma, ayrıcalıklı portlara bağlanma, hücre dışındaki proseslerle haberleşme mümkündür. En doğrusu chroot'tan sonra effective UID'yi değiştirmektir.
  - FreeBSD jail: `jail jail-path hostname IP-addr cmd`. Sertleştirilmiş chroot (`../../` kaçışı yok), yalnız belirtilen IP ve izinli portlara bağlanma, yalnız jail içindeki proseslerle haberleşme, root'un kısıtlanması (ör. kernel modülü yükleyemez) (ekrandan, 00:35:00).
  - Sorunlar: ya hep ya hiç mantığı (jail içindeki tarayıcı jail dışındaki dosyayı e-postaya ekleyemez), chroot ağı kısıtlamaz, effective UID değiştirilmezse root yetkisi kalır.
- Sistem çağrısı araya girme (System Call Interposition, SCI)
  - Gözlem: kalıcı zarar vermek için uygulama sistem çağrısı yapmalıdır. Dosya silme/üzerine yazma: `unlink`, `open`, `write`; ağ saldırısı: `socket`, `bind`, `connect`, `send` (ekrandan, 00:40:00).
  - Fikir: uygulamanın sistem çağrılarını izlemek, yetkisiz olanları engellemek. Uygulama seçenekleri: tamamen çekirdekte (Linux seccomp), tamamen kullanıcı uzayında (program shepherding, "programı gütme"), hibrit (Systrace).
  - Janus (1996) ve `ptrace`: izleyici (monitor) `ptrace` ile izlenen uygulamaya bağlanır ve uyur. Uygulama bir sistem çağrısı yaptığında çekirdek çağrıyı ve parametrelerini monitöre aktarır; monitor izin verir ya da uygulamayı öldürür.
  - Politika dosyası örneği (PDF okuyucu): `path allow /tmp/*`, `path deny /etc/passwd`, `network deny all` (ekrandan, 00:45:00).
  - Monitor bir sistem çağrısını birden fazla çağrıya dönüştürür; uygulama fork ederse monitor da fork etmelidir; monitor öldürülürse uygulamayı durduracak kimse kalmaz; UID ve çalışma dizini gibi durum bilgisi hem çekirdekte hem monitörde tutulmak zorundadır (tutarsızlık riski).
  - `ptrace`'in sorunları: ya bütün sistem çağrıları izlenir ya hiçbiri (verimsiz), monitor uygulamayı öldürmeden çağrıyı iptal edemez, yarış durumu (race condition) vardır (ekrandan, 00:50:00).
  - TOCTOU (time of check / time of use): monitor `open("me")` çağrısını onayladıktan sonra, işletim sistemi çağrıyı yürütmeden önce ikinci bir proses `me` bağlantısını `/etc/passwd`'e yönlendirir. Denetim ve kullanım atomik değildir.
- seccomp-bpf
  - Linux çekirdeğinin proses sistem çağrılarını filtreleme olanağıdır. Filtre BPF dilinde yazılır; Chromium ve Docker kullanır (ekrandan, 01:15:00). BPF aslında Berkeley Packet Filter'dır; burada paket değil politika filtrelenir.
  - Filtre `prctl(PR_SET_SECCOMP, SECCOMP_MODE_FILTER, &bpf_policy)` ile çekirdeğe yüklenir. Sonuç üç türlüdür: süreci öldürmek (kill), hata koduyla dönmek (errno; uygulama durumu kendisi kurtarabilir) ya da çağrıya izin vermek.
  - Birden fazla filtre yüklenebilir, yüklenen filtre kaldırılamaz; fork ile oluşan çocuk ve `exec` ile yüklenen yeni program filtreleri olduğu gibi taşır.
  - Docker bir konteyneri başlatmadan önce filtreleri çekirdeğe yükler; varsayılan profil `ptrace` dahil birçok çağrıyı engeller. `docker run --security-opt seccomp=filter.json nginx` (ekrandan, 01:25:00).
- Ostia: kullanıcı uzayında SCI
  - İzlenen uygulamanın izlenen sistem çağrılarını kendisinin yapması yasaktır; libc stub'ı bu çağrıları politika dosyasını bilen bir ajana (agent) yönlendirir, ajan onaylarsa çağrıyı kendisi yapar (ekrandan, 01:30:00).
  - Çekirdeğe tek giriş-çıkış yapılır, çekirdekte değişiklik gerekmez, kaynak kısıtlı sistemlere uygundur. Ajan tek kopyadır; ölürse uygulamalar da çalışamaz.
- Sanal makine izolasyonu
  - NSA NetTop: sınıflandırılmış (classified) ve sınıflandırılmamış verinin aynı donanımda işlenmesi için iki VM.
  - VM kavramı 1960'lardan beri vardır; 2000'den sonra Intel mimarisine taşınmış, bugün özel ve genel bulutların temelidir (ekrandan, 01:35:00).
  - Hypervisor varsayımı: kötü amaçlı yazılım bir VM'i ele geçirse de hypervisor'a, host işletim sistemine ve diğer VM'lere ulaşamaz. Hypervisor basit, küçük ve analiz edilebilir olmalıdır.
  - Gizli kanal (covert channel): izole bileşenler arasında öngörülmemiş haberleşme kanalı (ekrandan, 01:45:00). Örnek: sınıflandırılmış VM'deki malware CPU'yu yoğun kullanır ya da kullanmaz; public VM'deki listener sabit bir işin süresini ölçerek bitleri okur.
  - Noisy neighbor sorunu ve çözümü: hypervisor'da VM başına CPU kullanım sınırı. Önbellek, kesme gecikmesi, dosya kilitleri gibi başka kanallar da vardır; hepsini yok etmek mümkün değildir.
  - Bulutta gizli kanal farklı müşteriler arasında veri sızıntısı demektir. Son kullanıcı örneği: Xen üzerinde çalışan Qubes OS (Vault, Work, Whonix VM'leri) (ekrandan, 01:50:00).
- Hypervisor tespiti (red pill)
  - İşletim sistemi sanal ortamda çalıştığını anlayabilir: çelişen donanım bilgisi (i440BX yonga seti ile 8 GB RAM ve çift CPU), önbellek ve TLB paylaşımından doğan zaman farkları.
  - Malware analiz ortamında olduğunu anlarsa zararsız davranır; DRM yazılımı da VM'de çalışmayı reddedebilir (ekrandan, 01:55:00).
  - Tarayıcıda tespit: web sayfası ekrana çizim süresindeki farklardan VM'de çalıştığını anlayabilir ve malware tespitten kaçar (ekrandan, 02:00:00).
- Software Fault Isolation (SFI)
  - Çıkış noktası güvenilirliktir: çekirdek adres uzayındaki sürücülerden birinin hatası bütün çekirdeği çökertir; JNI ile çağrılan native kütüphanedeki hata JVM'i çökertir.
  - Proses belleği segmentlere bölünür; güvensiz komutlar (`jmp`, `load`, `store`) bulunur, derlemede önlerine guard eklenir, yüklemede guard'ların varlığı denetlenir (ekrandan, 02:05:00).
  - RISC'te iki register (dr1, dr2) ayrılır; dr2 aktif segment kimliğidir. Adres 20 bit sağa kaydırılıp dr2 ile karşılaştırılır. Hızlı sürümde adresin üst 12 biti sıfırlanıp segment değeriyle OR'lanır.
  - Cross-domain çağrılar: yalnız stub'lar domain'ler arası atlayabilir; izinli çıkış adresleri salt okunur bir atlama tablosundadır (ekrandan, 02:10:00).
  - x86'da zorluklar: değişken uzunluklu komutlar, az register, hemen her komutun belleğe erişebilmesi (CISC).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kurallar (politika) her şeydir
  - Yöntem ne kadar iyi çalışırsa çalışsın, kurallar yanlışsa uygulama denetimi delip geçer. Reference monitor'ün atlatılamaması hem doğru tasarıma hem doğru kurallara bağlıdır. Hoca bunu ptrace anlatımında ve son slaytta tekrar söyledi.
- Reference monitor çökerse her şey durmalı
  - Monitor ele geçirilirse hangi uygulamanın kötü davrandığı artık anlaşılamaz. ptrace tabanlı yaklaşımda monitor ölünce uygulamayı durduracak kimse kalmaz; Ostia'da ajan ölünce uygulamalar da çalışamaz.
- chroot ile güvenlik bitmez
  - chroot ve jail kullanılırken effective UID mutlaka değiştirilmeli. "Kullandık, güvendeyiz" diye bir şey yoktur.
- Saldırgan bir yoldan başaramazsa servis engelleme ile başarmış olabilir
  - Saldırıyı fark edip uygulamayı öldürmek de bir kesintidir.
- Güvenliğin bedeli
  - Air gap gibi yöntemlerde korumanın maliyeti korunan değerden yüksekse yanlış bir şey yapılıyor demektir.
- Gizli kanallar önceden öngörülemez
  - Çoğu yaşanınca analiz edilip anlaşılır. Bilinen gizli kanal analizlerini takip etmek, yeni sistemlerde önlem almayı sağlar.

## Kısa Tekrar Notları

- Confinement: kötü davranan uygulama sistemin geri kalanına zarar veremez.
- Seviyeler: donanım (air gap), VM (sanal air gap), proses (SCI), thread (SFI), uygulama (tarayıcıda JavaScript).
- Reference monitor: atlatılamaz, çökerse her şeyi durdurur, küçük ve doğrulanabilir.
- `chroot` yalnız root içindir; ardından effective UID düşürülmelidir. Ağ erişimini kısıtlamaz. Eski kaçış: `../../etc/passwd`.
- FreeBSD jail = sertleştirilmiş chroot + IP/port kısıtı + jail içi haberleşme + kısıtlı root.
- Tehlikeli çağrılar: `unlink`, `open`, `write`, `socket`, `bind`, `connect`, `send`.
- SCI: çekirdekte (seccomp), kullanıcı uzayında (program shepherding, Ostia), hibrit (Systrace).
- ptrace sorunları: hepsi ya da hiçbiri, öldürmeden iptal yok, TOCTOU yarışı.
- seccomp-bpf: `prctl` ile filtre, sonuç kill / errno / izin; fork ve exec'te miras, kaldırılamaz; Chromium ve Docker kullanır.
- Ostia: libc stub → ajan → çekirdek; çekirdek değişmez, ajan tek kopya.
- Covert channel: izole bileşenler arasında istenmeyen kanal; CPU zamanlaması örneği; çözüm hypervisor'da CPU sınırı.
- Red pill: VM'in varlığını anlama teknikleri; malware VM'de zararsız davranabilir.
- SFI: segmentler + `jmp`/`load`/`store` önüne guard; 12 bit segment kimliği, 20 bit ofset; stub'lar ve salt okunur atlama tablosu.
- Tam izolasyon amaç değildir; uygulamalar denetlenen arayüzlerden haberleşmeli. En zor iki iş: politikayı belirlemek ve gizli kanalları önlemek.

## Detaylı Açıklamalar

- Seviyeler arasında hassasiyet ve maliyet dengesi
  - Air gap en güçlü izolasyonu verir ama pratikte zordur: her sistem için ayrı internet bağlantısı ve servis sağlayıcı bulmak, yönetim için yine de sistemlere bağlanabilmek, en yüksek yüke (peak demand) göre kurulan donanımın çoğu zaman atıl kalması ve her makinenin ayrı ayrı güncellenmesi gerekir. Yine de özel durumlarda kullanılır.
  - VM'ler donanımı çoğullar (multiplexing): ince bir yazılım katmanı sayesinde üstteki sistemler birden fazla ağ kartı, disk denetleyicisi ve işlemci varmış gibi görür. Ağ tarafında VLAN ile aynı fiziksel altyapı üzerinde birbirinden izole trafik taşınır. Kaynaklar daha iyi kullanılır ama her uygulamaya bir işletim sistemi düşer.
  - Proses seviyesinde prosesler bellekte zaten izoledir; işletim sisteminden servis almanın tek yolu sistem çağrısı olduğundan, çağrılar incelenerek davranış da sınırlanır.
- chroot'un iki kavramla karışmaması
  - Unix'te "root" hem dosya sisteminin kök dizinini hem en yetkili kullanıcıyı anlatır. chroot dosya sistemi kökünü değiştirir, ama komutu çalıştırmak için root kullanıcısı olmak gerekir.
  - `su` arka planda effective UID'yi değiştiren bir sistem çağrısı kullanır; erişim denetimi effective UID üzerinden yapıldığı için proses artık `guest` gibi davranır.
- ptrace ile izlemenin akışı
  - Monitor `ptrace` ile izlenen uygulamaya (örnekte tarayıcı) bağlanır ve uyur. Tarayıcı `open("/etc/passwd", "r")` yaptığında çekirdek çağrıyı yürütmeden önce çağrıyı ve parametrelerini monitöre aktarır. Monitor politikaya bakar, ya devam ettirir ya da tarayıcıyı öldürür.
  - Monitörün yalnız sistem çağrısı adına bakması yetmez: `cd /tmp` ardından `open("passwd")` ile doğrudan `/etc/passwd` açmak, çağrı adı olarak aynı görünür. Bu yüzden monitor çalışma dizini gibi durum bilgisini kendisi de izlemek zorundadır.
  - Daha iyi bir tasarım, güvenlik ihlalini belirten bir geri dönüş değeriyle çağrıyı reddetmek ve nasıl sonlanacağına uygulamanın karar vermesini sağlamaktır. seccomp-bpf bunu errno ile yapar.
- TOCTOU yarışı
  - Yarış durumu: proseslerin hızı ya da sırası sonucu değiştirmemelidir. Denetim ile kullanım arasında başka bir proses araya girebiliyorsa sonuç sıraya bağlı hale gelir.
  - Kabuk betiği, Python, Perl, PHP gibi yorumlanan dillerde bu araya girme olasılığı daha yüksektir. Çözüm, denetim ile kullanımın atomik yapılmasıdır.
- seccomp-bpf ile filtre yükleme (ekrandan, 01:20:00)

  ```c
  int main (int argc , char **argv ) {
      prctl(PR_SET_NO_NEW_PRIVS , 1);
      prctl(PR_SET_SECCOMP, SECCOMP_MODE_FILTER, &bpf_policy);
      fopen("file.txt", "w");
      printf("... will not be printed. \n" );
  }
  ```

  - Birinci satır, setuid/setgid bitli bir programın sahibinin yetkisiyle çalışma mekanizmasını devre dışı bırakır (saldırgan bir dosyanın sahibini root yapıp setuid bitini açmış olsa bile).
  - İkinci satır kuralı yükler. Kural, `open` çağrısı yazma modunda yapılırsa uygulamayı durdurur. Dosya adı önemli değildir; `fopen(..., "w")` çağrısında uygulama öldürüleceği için `printf` satırı hiç çalışmaz.
  - Bu kod slayttaki parçadır; `bpf_policy` tanımı slaytta yoktur, bu yüzden derlenmedi.
- Docker ve filter.json
  - Docker'da bir konteyner başlatmak, filtreleri çekirdeğe yükleyip prosesi başlatmaktan çok farklı değildir. Örnek politikada varsayılan eylem errno ile reddetmek, `accept` çağrısı ise argümanı ne olursa olsun kabul edilir. Konteynerlere bellek ve CPU sınırı da konabilir.
- Gizli kanal örneği
  - Malware ile listener'ı aynı kişi yazmıştır. Sınıflandırılmış VM'e malware, sosyal mühendislikle ele geçirilen bir çalışanın evindeki bilgisayardan USB bellek ile taşınır. Hoca, Çin'den gelen ve takılan USB'ye virüs bulaştıran akıllı fotoğraf çerçevelerini benzer bir örnek olarak verdi.
  - Malware belirli zaman dilimlerinde (ör. 3 saniye) CPU'yu yoğun kullanır ya da kullanmaz; listener aynı dilimlerde hep aynı işi yapıp bitiş süresini ölçer. Derste "çabuk, yavaş, yavaş, çabuk, çabuk" dizisi 1 0 0 1 1 olarak okundu.
  - Hoca bunu apartmanda yan dairenin yüksek sesli müziğine (noisy neighbor) benzetti: ortak alan var, izolasyon yeterli değil. Akrostiş de verinin içine gömülmüş beklenmedik bir bilgiye günlük hayattan örnektir.
- Red pill ve DRM
  - Kiralanan bir içerik, süresi dolunca çözülemez hale gelir. Ama içerik sonunda ses ya da grafik kartına çözülmüş olarak gider. VM'de bu kartlara erişim yazılım üzerinden olduğu için içerik kare kare kaydedilip kopyalanabilir. Bu yüzden DRM yazılımı VM'de çalışmak istemez.
  - Hypervisor'lar uyumluluk ve performansa odaklanır, tam şeffaflık sağlayamaz; bu yüzden ince farklardan varlıkları anlaşılabilir.
- SFI'nin x86'daki durumu
  - SFI ile yeniden derlenen MPEG Play aynı donanımda yaklaşık %4 yavaşlar.
  - RISC'te belleğe erişen yalnız `load`, `store` ve atlama (call/jump) komutlarıdır. x86'da ise neredeyse her komutun bir işleneni bellek olabilir ve komut uzunlukları değişkendir. AX, BX, CX, DX gibi az sayıda register'dan ikisini ayırmak pratik değildir.
  - Yeni Intel işlemcilerindeki ek genel amaçlı register'lar SFI'yi kullanılabilir hale getirir, ama böyle derlenen kod bu register'ları olmayan eski işlemcilerde çalışmaz; bu ticari bir değerlendirme gerektirir.
  - > Ders sonrası not: Hoca ek register'ların i3/i5/i7 kuşağıyla geldiğini söyledi; büyük olasılıkla kastedilen, x86-64 (64 bit) mimarisiyle eklenen R8–R15 register'larıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
