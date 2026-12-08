# Ders 3 Çalışma Özeti: Kontrol Akışını Ele Geçirme Saldırılarına Karşı Savunmalar

## Genel Konular

- Kontrol ele geçirme saldırılarının hatırlatılması
  - Stack smashing: dönüş adresinin (ya da bir fonksiyon işaretçisinin) ezilmesi ve çalıştırılacak kodun aynı girdiyle gönderilmesi (ekrandan, 00:05:00).
  - Heap spraying: uzun bir NOP kızağı ve arkasındaki shell kodu ile heap taşmasının güvenilir biçimde sömürülmesi.
  - Use after free: serbest bırakılmış bir kontrol yapısına (Internet Explorer 11 örneğinde vtable) saldırganın yazması ve kurban programın bu yapıyı kullanması.
  - Integer overflow ve format string zafiyetleri.
- Temel tasarım hatası: veri ile kontrolün karıştırılması
  - İki sistem etkileşirken (fonksiyon çağrısı, istemci-sunucu haberleşmesi) verinin nasıl yorumlanacağını anlatan kontrol bilgisi de taşınır.
  - Kontrol bilgisi veriyle aynı kanaldan gidiyorsa in-band, ayrı kanaldan gidiyorsa out-of-band kontroldür.
  - In-band kontrol kolaydır, çünkü mevcut kanal kontrol için de kullanılır; ama kanala erişen herkes kontrol sinyali enjekte edebilir.
- Captain Crunch düdüğü (1971, AT&T)
  - Şehirlerarası görüşmede ödemenin yapıldığı bilgisi, konuşmayla aynı hattan özel frekanslı bir sesle santrale iletiliyordu.
  - Bu frekansı üreten oyuncak düdük ahizeye üflenince santral ödeme yapıldı sanıyordu.
  - Buffer overflow ile birebir benzer bir yapı: kullanıcıya açık kanal, kontrol bilgisini taşıyor.
- Stack frame'de veri ve kontrolün karışması
  - Yerel değişkenler ve argümanlar kullanıcıya ait veridir; dönüş adresi işlemciye ait kontrol bilgisidir.
  - Yerel tampon taşınca dönüş adresi ezilir; buffer overflow buradan doğar (ekrandan, 00:20:00).
  - Aynı hata XSS'te veri ile kodun karışması olarak yeniden görülür.
- Kontrol ele geçirmeyi önleme yolları
  - Hataları düzeltmek: yazılımı denetlemek (Coverity, Infer gibi otomatik araçlar) ya da type-safe bir dilde (Java, Go, Rust) yeniden yazmak (ekrandan, 00:25:00).
  - Platform savunmaları: işlemci, donanım ve işletim sistemi düzeyinde.
  - Çalıştırılabilir dosyayı güçlendirmek: uygulamaya çalışma zamanında devreye giren kontroller eklemek; çoğunlukla kaynak kod ve yeniden derleme gerekir.
  - Savunmaların neredeyse hepsi tam ele geçirmeyi (complete breach) hizmet engellemeye (DoS) dönüştürür.
- Platform savunması 1: Bellek sayfasını çalıştırılamaz yapmak (DEP)
  - Stack ve heap çalıştırılamaz işaretlenir; her sayfa tablosu girdisinde (PTE) bir öznitelik biti vardır (ekrandan, 00:35:00).
  - AMD64'te NX, Intel x86'da XD (2005), ARM'da XN biti.
  - Windows'ta DEP XP SP2'den (2004) beri vardır; Linux ve OpenBSD'de de uygulanır. Visual Studio'da `/NXCompat[:NO]` seçeneği bulunur (ekrandan, 00:40:00).
  - Sınırlamalar: JIT derleme (Java) ve Lisp tabanlı uygulamalar (AutoCAD) çalıştırılabilir heap/stack ister; ROP ile kolayca atlatılır.
- Return Oriented Programming (ROP)
  - Kod enjekte etmeden kontrolü ele geçirme: dönüş adresine libc'deki `exec()` adresi, argüman alanına `"/bin/sh"` dizesinin adresi yazılır (ekrandan, 00:45:00).
  - Fonksiyon `ret` ile döndüğünde `exec` çalışır; stack'te hiçbir komut yürütülmez, yani DEP işe yaramaz.
  - Uzaktan saldırıda shell'in girdi/çıktısı sokete bağlanmalıdır: `dup2(s, 0)`, `dup2(s, 1)`, `execve("/bin/sh", 0, 0)` zinciri üç dönüş adresi ve üç argüman grubuyla kurulur (ekrandan, 00:55:00).
- Platform savunması 2: ASLR (Address Space Layout Randomization)
  - Süreç belleğindeki kodun yeri rastgele kaydırılır; saldırgan `exec` fonksiyonuna doğrudan atlayamaz (ekrandan, 01:00:00).
  - Windows 7 (32 bit): 8 bit rastgelelik, 64 KB adımlarla 16 MB'lık alan; rastgeleleştirme yalnız açılışta bir kez yapılır.
  - Windows 8 (64 bit): 24 bit rastgelelik ve sistemdeki bütün modüller için ASLR.
  - İki açılışta kütüphaneler farklı adreslere yüklenir (ekrandan, 01:05:00).
  - Sistem çağrısı ve komut kümesi rastgeleleştirme literatürde vardır ama donanım/yazılım maliyeti yüzünden uygulanmaz.
- Platform savunması 3: kBouncer
  - Gözlem: ROP'ta `ret`, bir `call` komutunun hemen arkasında olmayan bir adrese döner (ekrandan, 01:10:00).
  - Sistem çağrısından önce son `ret`'lerin normal olup olmadığı, Intel'in Last Branch Recording (LBR) yapısındaki son 16 dallanma okunarak denetlenir.
  - Uygulamada değişiklik gerekmez; ama 16'dan uzun normal görünen bir zincirle atlatılabilir.
- Çalıştırılabilir dosyayı güçlendirme: StackGuard ve kanarya
  - Fonksiyon dönmeden önce stack bütünlüğü denetlenir; yerel değişkenlerle SFP arasına bir kanarya değeri konur (ekrandan, 01:35:00).
  - Random canary: program başında rastgele seçilir, her frame'e yazılır, dönüşte denetlenir; değişmişse program sonlanır (ekrandan, 01:40:00).
  - Terminator canary: {0, newline, linefeed, EOF}; string fonksiyonları sonlandırıcının ötesine kopyalayamaz.
  - Apache'de yaklaşık %8 başarım kaybı ölçülmüş; format string sızıntısıyla kanarya öğrenilirse koruma biter.
- ProPolice (GCC 3.4.1, `-fstack-protector`)
  - Stack düzeni yeniden sıralanır: tamponlar kanaryanın hemen altına, dizi olmayan yerel değişkenler ve işaretçi argümanların kopyası daha aşağıya konur (ekrandan, 01:45:00).
- MS Visual Studio /GS
  - ProPolice ile random canary'nin birleşimi; cookie `esp` ile XOR'lanıp saklanır, dönüşte yeniden XOR'lanıp `__security_check_cookie` ile denetlenir; uyuşmazlıkta `_exit(3)` çağrılır (ekrandan, 01:50:00).
  - /GS frame'inde kanarya, dönüş adresiyle birlikte exception handler kayıtlarını da korur (ekrandan, 01:55:00).
- SEH saldırısı ve SAFESEH/SEHOP
  - Kanarya dönüşte denetlenir; exception ise fonksiyonun ortasında tetiklenir. Taşma SEH listesindeki `next` ve `handler` alanlarını ezerse kanarya denetlenmeden saldırganın adresine gidilir.
  - SAFESEH: geçerli exception handler'ların tablosu ikili dosyaya yazılır; listede olmayan handler'a gidilmez.
  - SEHOP: SEH listesinin tepesine kukla bir kayıt konur; dispatcher listeyi dolaşıp bu kaydın yerinde olduğunu doğrular (ekrandan, 02:00:00).
- Kanaryanın bayt bayt çıkarılması
  - Çöken servis `fork` ile yeniden başlatılınca kanarya değişmez; tampon birer bayt taşırılarak her bayt en çok 256 denemede bulunur (ekrandan, 02:05:00).
  - 8 baytlık kanarya için en kötü durumda $8 \times 256 = 2048$ deneme yeter; aynı fikirle 24 bitlik ASLR $3 \times 256 = 768$ denemede çözülebilir.
- Diğer çalışma zamanı savunmaları
  - Libsafe: yeniden derlenemeyen uygulamalarda güvensiz string fonksiyonlarının güvenli sürümleri dinamik olarak yüklenir; kopyalanan uzunluk, hedef ile frame işaretçisi arasındaki alandan büyükse uygulama durdurulur.
  - Shadow stack: dönüş adresi donanım tarafından ikinci bir yere de yazılır, dönüşte iki değer karşılaştırılır.
- Control Flow Integrity (CFI)
  - Hedef: kontrol akışının kodun akış grafiğinin öngördüğü yollardan çıkmamasını sağlamak (ekrandan, 02:10:00).
  - Windows Control Flow Guard (CFG): geçerli fonksiyon adresleri bitmask olarak tutulur, dolaylı çağrıdan önce `__guard_check_icall` ile denetlenir.
  - Intel CET: dolaylı `call`/`jmp` hedefinin ilk komutu `ENDBRANCH` olmalıdır; derleyici bu komutları yerleştirir.
  - Zayıflık: saldırgan geçerli ama yanlış bir fonksiyona atlayabilir; doğru akış grafiği statik olarak çıkarılamaz (ekrandan, 02:15:00).
  - Kriptografik CFI: her işaretçinin yanında AES tabanlı 64 bitlik bir MAC tutulur; anahtar bellekte değil işlemci yazmaçlarında saklandığı için saldırgan geçerli MAC üretemez.

## Hocanın Özellikle Vurguladığı Kısımlar

- Asıl hata veri ile kontrolün karıştırılmasıdır
  - Tasarımda gerekmedikçe veri ve kontrol aynı kanala konmamalı; konuyorsa karşı tedbirler eksiksiz alınmalıdır.
  - Bu hata 1971'de telefon şebekesinde, 1980'lerde buffer overflow'da, sonra web betiklerinde tekrar yapılmıştır.
- Saldırgan belleğin her yerini okuyup yazabilir varsayılmalıdır
  - "Bu bölgeye erişemez" demek gerçekçi değildir; bugün olmayan bir yöntem yarın bulunabilir.
- Regression
  - İyi yöntemleri bir araya getirmek, sonuçta mevcut durumdan daha kötü (geriye gitmiş) bir sistem doğurabilir.
- Savunmalar saldırıyı ortadan kaldırmaz, DoS'a çevirir
  - Eski tasarım kararları geriye dönük değiştirilemediği için tedbirlerin büyük çoğunluğu tam ele geçirmeyi hizmet engellemeye dönüştürür.
- Hattı müdafaa değil, sathı müdafaa
  - Tek savunma hattı delinirse sistem savunmasız kalır; birbirini tamamlayan çok katmanlı savunma gerekir.
  - ROP, DEP'i atlatsa bile DEP kullanılmaya devam edilmelidir; saldırgan her zaman şansını dener.
- Atlatılamayan yöntem yoktur
  - Önemli olan birden çok yöntemi birbirine ters düşmeden birlikte kullanıp saldırıyı zorlaştırmaktır.
- Güvenlik tedbirinin kendisi de güvenlik analizinden geçmelidir
  - Kanarya ve ASLR, bayt bayt deneme ile beklenenden çok daha az denemede kırılabilir.
- "Attack vector" (saldırı noktası) gibi terimler artık bilinmesi gereken temel terimlerdir.

## Kısa Tekrar Notları

- In-band: kontrol ve veri aynı kanal; out-of-band: ayrı kanal.
- Captain Crunch (1971): ödeme sinyali konuşma hattından gidiyordu, düdükle taklit edildi.
- Önleme: hataları düzelt, platform savunması, çalıştırılabilir dosyayı güçlendir.
- DEP: NX (AMD), XD (Intel), XN (ARM); PTE'de bir bit; Windows XP SP2'den beri.
- ROP: dönüş adresi libc fonksiyonuna, argüman `/bin/sh` adresine; stack'te kod çalışmaz.
- ROP zinciri: `dup2(s,0)`, `dup2(s,1)`, `execve("/bin/sh",0,0)`.
- ASLR: Windows 7'de 8 bit (16 MB), Windows 8'de 24 bit.
- kBouncer: `ret` `call`'u izlemeyen adrese dönüyorsa anomali; LBR'deki 16 kayıt denetlenir.
- StackGuard: random canary ve terminator canary; Apache'de %8 kayıp.
- ProPolice: tamponlar kanaryanın dibine, işaretçiler aşağıya; GCC 3.4.1, `-fstack-protector`.
- /GS: cookie XOR esp; uyuşmazlıkta `_exit(3)`.
- SEH saldırısı kanaryayı atlatır; çözüm SAFESEH (handler tablosu) ve SEHOP (kukla kayıt).
- Fork ile yeniden başlatma kanaryayı değiştirmez; bayt bayt çıkarma $8 \times 256 = 2048$ deneme.
- Libsafe ve shadow stack; CFI, CFG, CET (`ENDBRANCH`), kriptografik CFI (AES-MAC).

## Detaylı Açıklamalar

- **Neden veri ve kontrol ayrılmalı?** Bir veri ancak yorumlanarak kullanılabilir; bu yüzden iki taraf arasında verinin ne olduğunu ve nasıl değerlendirileceğini söyleyen kontrol bilgisi de taşınır. Bu bilgi veriyle aynı kanaldan taşınırsa (in-band), kanala yazabilen herkes kontrol bilgisini de taklit edebilir. Telefon şebekesindeki Captain Crunch düdüğü bunun klasik örneğidir: ankesörlü telefonda para atıldığında yerel santral, insan kulağının duymadığı bir frekansta sinyal üretip karşı santrale ödemenin yapıldığını bildiriyordu. Hat kullanıcıya açık olduğu için düdükle aynı frekansı üreten kişi ödeme yapmadan görüşme başlatabiliyordu. Stack frame'de de durum aynıdır: yerel değişkenler ve argümanlar kullanıcıya, dönüş adresi işlemciye aittir ama ikisi aynı bellek bölgesinde yan yanadır.

- **Mimari tek başına çözüm değildir.** Derste bir öğrencinin Harvard mimarisinin bu sorunu çözüp çözmeyeceği sorusuna hoca, komutların ayrı yerden getirilmesinin işe yaramadığını, çünkü dönüş adresinin yine ortak stack'te tutulduğunu söyledi. Örnek olarak Harvard yapısında uygulanan ARM işlemcilerinin de bu saldırıya açık olduğunu belirtti. Biri yalnız argüman ve yerel değişkenler, öbürü dönüş adresi için iki ayrı stack işaretçisi bir çözüm olabilirdi; ama donanım maliyeti ve yonga alanı yüzünden bu yol seçilmedi. Bugün bunun yerine shadow stack kullanılır.

- **DEP nasıl çalışır?** Bellek sayfalara bölünür; bir sayfa kod, veri ya da stack içerir. İşlemci üreticileri her sayfa tablosu girdisine bir "çalıştırılamaz" biti ekledi. Stack ya da veri sayfasından komut getirilmeye çalışılırsa işlemci kesme üretir ve çalıştırma durur; bunu işletim sistemi değil doğrudan işlemci yakalar. Bit yalnız işletim sistemi düzeyinde değiştirilebilir; uzaktaki bir saldırganın bunu değiştirmesi imkânsız değil ama çok zordur. Uygulamaların ve çalışma ortamlarının da DEP'e uyumlu olması gerekir: Windows'ta bazı programlar DEP dışında bırakılabilir ve hoca, DEP'in uyumsuz kod ürettiği için Windows Explorer'ı (grafik kabuğu) durdurduğu bir XP ekranını örnek verdi.

- **ROP neden DEP'i boşa çıkarır?** Bir fonksiyon çağrılırken argümanlar `push` ile stack'e konur, `call` komutu dönüş adresini otomatik olarak yazar. Ancak bir adrese gitmenin tek yolu `call` değildir: hedef adres stack'e konup `ret` çalıştırılırsa işlemci o adrese gider. Saldırgan yerel tamponu taşırıp dönüş adresine libc'deki `exec` adresini, argüman alanına `"/bin/sh"` dizesinin adresini yazar. Fonksiyon döndüğünde `exec` çalışır, stack frame bozulmadığı için argümanını düzgün okur ve bir shell başlatır. Çalışan kod libc'nin içindedir; stack'ten yalnız argüman alınmıştır. Uzaktan saldırıda shell'e komut gönderip sonucunu almak için standart girdi (0) ve çıktı (1) sokete bağlanmalıdır; bu yüzden ard arda `dup2(s, 0)`, `dup2(s, 1)` ve `execve("/bin/sh", 0, 0)` çağrılır. Her birinin dönüş adresi ve argümanı taşma dizesine sırayla yerleştirilir; geri dönüşleri sağlayan `ret` komutları kütüphane fonksiyonlarının kendi sonlarındadır.

- **ASLR ve sınırları.** Saldırgan çekirdek ve C kütüphanesi düzeyinde fonksiyon adreslerini bildiği için ROP kurabilir. ASLR, aynı çekirdek ve aynı çalışma ortamı olsa bile adresleri sistemden sisteme ve açılıştan açılışa değiştirir. Windows 7'de 8 bitlik rastgelelik 64 KB adımlarla kullanılır; $2^8 \times 64\,\text{KB} = 16\,\text{MB}$'lık bir alan elde edilir. Rastgeleleştirme yalnız açılışta yapıldığı ve sunucular seyrek yeniden başlatıldığı için 256 olasılık kısa sürede denenebilir. Windows 8 64 bit mimaride 24 bit kullanır ve bütün modüllere ASLR uygular. Örnek tabloda `ntlanman.dll` 0x6D7F0000'dan 0x6DA90000'a, `ntmarta.dll` 0x75370000'dan 0x75660000'a, `ole32.dll` 0x76160000'dan 0x763C0000'a kaymıştır; her fark 64 KB'nin tam katıdır (ekrandan, 01:05:00).

- **kBouncer.** Normal bir dönüşte `ret`, kendisini çağıran `call` komutunun hemen arkasındaki adrese gelir; ROP'ta öyle değildir. Bunu her dönüşte yazılımla denetlemek uygulamayı kabul edilemez ölçüde yavaşlatır. Bunun yerine Intel işlemcilerdeki Last Branch Recording yapısı kullanılır: işlemci dal öngörüsü için son 16 dallanmayı MSR yazmaçlarında tutar ve bu yazmaçlara hiçbir komut yazamaz. kBouncer, çekirdeğe sistem çağrısıyla gelindiğinde bu 16 kaydı `rdmsr` ile okuyup her dönüş hedefinin önünde `call` olduğunu doğrular. Uygulamada değişiklik gerekmez; ama saldırgan 16 normal görünen dallanmanın ardına saldırıyı koyarsa yöntem atlatılabilir.

- **Kanarya mantığı.** Fonksiyona girerken stack'in bütün yapısını kaydedip dönüşte karşılaştırmak, argüman ve yerel değişken sayısına bağlı olarak öngörülemez bir yük getirir. Bunun yerine dönüş adresinin önüne, yerel değişkenlerle SFP arasına tek bir değer konur. Saldırgan bu değeri bilmediği için yerel tampondan dönüş adresine ulaşırken onu da ezer; fonksiyon dönerken değer denetlenir ve bozulmuşsa dönüş yapılmaz. İsim, maden ocaklarında gaz kaçağını insandan önce hissetsin diye kafeste taşınan kanarya kuşlarından gelir. Random canary daha genel korur ama yazma ve denetleme maliyeti vardır; terminator canary yalnız string fonksiyonlarıyla yapılan taşmaya karşı işe yarar, dönüşte ayrıca bir şey denetlemek gerekmez. Kanarya frame'e kendiliğinden yerleşmediği için kaynak kodun yeniden derlenmesi gerekir.

- **/GS kanarya kodu.** Fonksiyon girişinde (ekrandan, 01:50:00):

  ```text
  sub  esp, 8                          // cookie için 8 bayt ayır
  mov  eax, DWORD PTR ___security_cookie
  xor  eax, esp                        // cookie'yi o anki esp ile XOR'la
  mov  DWORD PTR [esp+8], eax          // stack'e kaydet
  ```

  Fonksiyon çıkışında:

  ```text
  mov  ecx, DWORD PTR [esp+8]
  xor  ecx, esp
  call @__security_check_cookie@4
  add  esp, 8
  ```

  XOR, mod 2 toplamadır ve mod 2 çıkarmayla aynıdır; aynı değerle iki kez XOR'lanan sayı kendisine döner. Sabit cookie, sürekli değişen `esp` ile XOR'landığı için her çağrıda farklı görünen bir kanarya elde edilir. Dönüşte `ecx`'te yeniden asıl cookie oluşmalıdır; oluşmazsa uygulama 3 çıkış koduyla sonlanır. Yani Microsoft ortamında 3 ile sonlanan bir uygulama stack bütünlüğü sorunu yaşamıştır.

- **SEH saldırısı.** Exception handler'lar özelden genele bağlı bir listedir; her kayıt bir sonraki kaydı ve bir handler fonksiyon işaretçisini tutar, son kaydın `next` alanı −1'dir (Structured Exception Handling, SEH). Kanarya yalnız `ret` anında denetlenir, exception ise fonksiyonun ortasında (sıfıra bölme, dosya sonu, okuma hatası) tetiklenir. Taşma SEH kaydındaki `next` ve `handler` alanlarını ezip bir exception tetiklerse, kanarya denetlenmeden saldırganın adresine gidilir. Üstelik kanaryanın bozulması da bir exception'dır; yani saldırgan kanaryayı ezerek exception'ı en garantili biçimde tetikler. SAFESEH, geçerli handler'ları ikili dosyada bir tabloda toplar; liste uzadıkça denetim pahalılaşır. SEHOP listenin başına kukla bir kayıt koyar, dispatcher yalnız onu doğrular; bu yüzden daha yüksek başarımlıdır. Microsoft ortamında /GS tek başına yetmez, SAFESEH ya da SEHOP ile birlikte kullanılmalıdır.

- **Kanarya çıkarma.** Hizmet sürekliliği için çöken servis kendini `fork` ile kopyalayıp yeniden başlatılır; yeni bir çalıştırılabilir yüklenmediği için kanarya aynı kalır. Saldırgan dönüş adresine dokunmadan tamponu bir bayt taşırır: çökme olursa o bayt yanlıştır, olmazsa doğrudur. Sonra bulunan baytı koruyup sonrakine geçer. 8 baytlık kanaryayı kaba kuvvetle bulmak $2^{64}$ deneme isterken bu yolla en kötü durumda $8 \times 256 = 2048$ deneme yeter. Aynı fikir ASLR'ye uygulanırsa 24 bit $3 \times 256 = 768$ denemede çözülür.

- **CFI ailesi.** CFI (2005'ten beri çalışılıyor) programdaki bütün geçerli kontrol akışlarını çıkarıp çalışma anındaki akışın bunlarla uyumlu olduğunu denetlemeyi hedefler; milyonlarca satırlık kodda bu çok zordur. kBouncer ve shadow stack bu ailenin alt konularıdır. Windows CFG, derleme anında olası çağrı hedeflerinin listesini çıkarır, dolaylı çağrıdan önce hedefin listede olduğunu denetler. Intel CET'te derleyici, dolaylı `call`/`jmp` hedeflerine `ENDBRANCH` komutu koyar; hedefte bu komut yoksa sorun vardır. İkisi de "geçerli ama yanlış" adrese gidişi engelleyemez: örneğin bir oturumda paket işleyiciyi gösteren işaretçi, taşma ile login handler yerine data handler'ı gösterecek biçimde değiştirilirse, adres geçerli listede olduğu için kullanıcı adı ve parola denetimi atlanır. Kriptografik CFI her işaretçinin yanına AES ile üretilmiş 64 bitlik bir MAC koyar ve anahtarı bellekte değil işlemci yazmaçlarında tutar; saldırgan adresi değiştirse de geçerli MAC üretemediği için atlama engellenir. Bu korumaların bedeli daha büyük kod ve bir miktar başarım kaybıdır.

<!-- BELİRSİZ: Hoca kriptografik CFI'nin ilk kez ARM işlemcilerinde uygulandığını ve anahtarın ARM'daki "XMM" yazmaçlarında tutulduğunu söyledi; XMM yazmaçları Intel/AMD'ye aittir. Ayrıntı için genişletilmiş nottaki "Ders sonrası not"a bakın. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
