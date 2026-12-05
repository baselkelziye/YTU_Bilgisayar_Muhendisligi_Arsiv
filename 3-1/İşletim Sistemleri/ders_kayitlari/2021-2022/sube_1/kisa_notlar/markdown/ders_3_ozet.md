# Ders 3 Çalışma Özeti

## Genel Konular

- İşletim sistemi örnek yapıları: MS-DOS ve FreeBSD (Silberschatz, 9. baskı, slayt 2.26-2.27)
  - MS-DOS tek görevli (single-tasking) bir ortamdır. Tek kullanıcı vardır, bütün kaynaklar ona aittir. Süreç (process) kavramı bile yoktur: program belleğe yüklenir ve doğrudan çalıştırılır. Sanal bellek yoktur; çalıştırılabilecek programın boyutu fiziksel bellekle sınırlıdır.
  - Komut yorumlayıcısı (command interpreter), eski sistemlerdeki insan operatörün yerini alır. Kullanıcı program çalıştırma, sonlandırma gibi istekleri ona söyler.
  - Komut yorumlayıcısı iki parçadır: kalıcı (resident) kısım her zaman bellekte durur; geçici (transient) kısım bir program çalıştırılacağı zaman bellekten kaldırılır. Böylece programa daha çok boş bellek kalır. Program bitince kalıcı kısım geçici kısmı yeniden belleğe yükler (ekrandan, 00:05:00: "Program exit -> shell reloaded").
  - FreeBSD (Unix türevi) çok görevlidir (multitasking). Birden fazla kullanıcı ve her kullanıcının birden fazla süreci vardır. Bu yüzden bir oturum açma (login) mekanizması gerekir; ardından kullanıcının seçtiği kabuk (shell) başlatılır.
  - Kabuk bir komut alınca `fork()` ile kendisinin bir kopyası olan yeni bir süreç yaratır, `exec()` ile istenen programı bu sürece yükler. Kabuk sürecin bitmesini bekler ya da kullanıcı komutlarına devam eder.
  - Süreç çıkış kodu: `code = 0` hata yok, `code > 0` hata kodu (ekrandan, 00:15:00).
- Sistem programları (system programs)
  - Program geliştirme ve çalıştırma için uygun bir ortam sunarlar (ekrandan, 00:20:00): dosya işlemleri, durum bilgisi, programlama dili desteği (derleyici), program yükleme ve çalıştırma (loader), iletişim, arka plan servisleri, uygulama programları.
  - Örnek: haberleşme için arka planda çalışan bir IP yığını; uygulama yazmak için derleyici ve yükleyici.
  - Arka plan servisleri işletim sistemiyle başlar, sistem açık kaldıkça çalışır ve diğer uygulamalara hizmet verir. Farklı sistemlerde daemon, service ya da subsystem adını alır. Linux'ta `init` süreci başlayınca bu daemon'ları yaratır.
- İşletim sistemi tasarımı ve gerçeklenmesi (implementation)
  - İşletim sistemi tasarımı matematiksel olarak formüle edilemez. Yaklaşımlar denenir, sonuçları değerlendirilir, zayıf yönleri görüldükçe yapı değiştirilir (Windows 95, NT 4.0, XP örnekleri).
  - Dil seçimi (ekrandan, 00:25:00): ilk işletim sistemleri assembly ile, sonra sistem programlama dilleri (Algol, PL/1), bugün C ve C++. Gerçekte dil karışımı kullanılır: en alt seviye assembly, ana gövde C, sistem programları C, C++, Perl, Python, kabuk betikleri.
  - Yüksek seviyeli dil başka donanıma taşımayı (port) kolaylaştırır ama daha yavaştır. Bu bir ödünleşimdir (trade-off).
- İşletim sistemi yapıları
  - Basit yapı (MS-DOS): BIOS üzerine MS-DOS aygıt sürücüleri, kalıcı sistem programı ve uygulamalar. Uygulama programları bile doğrudan BIOS sürücülerine erişebilir. Katmanlar vardır ama "delik deşik"tir; gerçek bir katmanlı yapı değildir.
  - Geleneksel Unix: iki ayrı parça, sistem programları ve çekirdek (kernel). Çekirdek, sistem çağrısı arayüzünün altında ve donanımın üstünde kalan her şeydir: sinyaller, terminal sürücüleri, dosya sistemi, takas (swapping), disk ve teyp sürücüleri, CPU zamanlama, sayfa değiştirme, talep üzerine sayfalama, sanal bellek (ekrandan, 00:35:00). Bu, tek parça (monolitik) bir çekirdektir.
  - Monolitik yapının dezavantajı: büyük tek bir bloğun gerçeklenmesi, hata ayıklaması ve bakımı zordur. Avantajı: parçalar arasında haberleşme mekanizması olmadığı için ek yük (overhead) yoktur, hızlıdır.
  - Katmanlı yaklaşım (layered approach): katman 0 donanım, katman N kullanıcı arayüzü; her katman yalnız alt katmanların hizmetlerini kullanır (ekrandan, 00:40:00). Kâğıt üzerinde güzeldir ama hangi işlevin hangi katmanda olacağını belirlemek zordur.
  - Mikroçekirdek (microkernel): çekirdekte yalnız olmazsa olmazlar kalır (süreçler arası iletişim, bellek yönetimi, CPU zamanlama); dosya sistemi ve aygıt sürücüleri kullanıcı modunda program olarak çalışır ve mesaj geçirme (message passing) ile çekirdek üzerinden haberleşir (ekrandan, 00:45:00). İlk örneği Mach'tır.
  - Yüklenebilir çekirdek modülleri (loadable kernel modules): temel bileşenler modül olarak yazılır, arayüzler üzerinden konuşur. Linux'ta `insmod` ile yüklenir, `rmmod` ile kaldırılır; modül bağımlılıkları otomatik yüklenir.
  - Gerçek sistemler hibrittir: Windows büyük ölçüde monolitik, küçük bir kısmı modüler; Linux büyük ölçüde modüler, bir kısmı monolitik; macOS'ta hem katmanlı hem modüler yapı vardır (Mach ve BSD bölümleri).
- Süreç kavramı (Bölüm 3)
  - İş (job), görev (task) ve süreç (process) terimleri birbirinin yerine kullanılır.
  - Süreç, çalışmakta olan programdır. Program diskte duran pasif bir varlıktır; belleğe alınıp CPU tarafından çalıştırılmaya başlanınca sürece dönüşür. Benzetme: nesne yönelimli programlamada sınıf ile nesne ilişkisi.
  - Sürecin parçaları (ekrandan, 00:50:00): metin bölümü (text section, program kodu), program sayacı ve işlemci yazmaçları, yığın (stack: fonksiyon parametreleri, dönüş adresleri, yerel değişkenler), veri bölümü (data section: global değişkenler), öbek (heap: çalışma sırasında dinamik ayrılan bellek).
  - Bellekte yerleşim (ekrandan, 00:55:00): 0 adresinden max'a doğru text, data, heap, boşluk, stack. Text ve data sabit boyutludur; stack ve heap dinamik büyür, bu yüzden aralarında boşluk bırakılır ve birbirlerine doğru büyürler.
  - Program ile süreç arasında bire çok ilişki vardır: bir programın birden fazla süreci olabilir, bir süreç birden fazla programa ait olamaz.
- Süreç durumları (ekrandan, 01:00:00)
  - new, ready, running, waiting, terminated. Geçişler: new → ready (admitted), ready → running (scheduler dispatch), running → ready (interrupt), running → waiting (I/O or event wait), waiting → ready (I/O or event completion), running → terminated (exit).
  - Terminated durumu, sürecin sonucunu ve çıkış durumunu onu yaratan sürece bildirmek için önemlidir. Bu aşamada süreç bellekte değildir; yalnız sonucu ve işletim sisteminin tuttuğu yapılar durur.
  - Süreçler CPU patlamaları (CPU burst) ve G/Ç patlamalarından (I/O burst) oluşur. G/Ç süresi baskınsa G/Ç ağırlıklı (I/O bound), CPU kullanımı baskınsa CPU ağırlıklı (CPU bound) süreç denir.
- Süreç kontrol bloğu (PCB, process control block)
  - Bir süreci CPU'dan alıp sonra geri koyabilmek için anlık görüntüsünün (snapshot) saklanması gerekir.
  - PCB içeriği: program sayacı, yazmaçlar, açık dosyalar ve bellek bilgisi gibi kaynak bilgileri, CPU zamanlama bilgileri, süreç kimliği (PID), ebeveyn süreç kimliği (parent PID), süreç durumu.
  - Linux'ta PCB `task_struct` adında bir C yapısıdır ve çift yönlü bağlı listede tutulur.
- Bağlam değişimi (context switch) (ekrandan, 01:05:00)
  - P0 çalışırken kesme ya da sistem çağrısı olur; durumu PCB0'a kaydedilir, PCB1'den P1'in durumu yüklenir, P1 çalışır; tersi de aynı şekilde yapılır.
  - Bağlam değişimi ek yüktür; o sırada kullanıcı uygulaması çalışmaz. İşletim sistemi ve PCB ne kadar karmaşıksa süre o kadar uzar. Bazı donanımlar CPU başına birden fazla yazmaç seti sunar (ekrandan, 01:25:00).
- İş parçacıklarına (thread) kısa giriş
  - Süreçte tek bir yürütme akışı vardır. Birden fazla süreç yaratmak her biri için text, data, heap ve stack alanı demektir.
  - İş parçacıkları kod, veri ve öbek alanlarını ortak kullanır; her biri yalnız kendi yığınına (ve program sayacına) ihtiyaç duyar. Ayrıntısı sonraki bölümde.
- Süreç zamanlama (process scheduling) (ekrandan, 01:10:00)
  - Amaç: çoklu programlama derecesini (degree of multiprogramming) artırmak, CPU'yu boş bırakmamak. Zaman paylaşımında (time sharing) amaç süreçler arasında hızla geçip her birinin ilerlemesini sağlamaktır.
  - Süreç zamanlayıcısı (process scheduler) bir sonraki adımda CPU'da çalışacak süreci seçer; seçim ölçütü sistemin tasarımına bağlıdır (örneğin round robin, iş boyutuna göre).
  - Kuyruklar: iş kuyruğu (job queue, sistemdeki bütün süreçler), hazır kuyruğu (ready queue, bellekte çalışmaya hazır süreçler), aygıt kuyrukları (device queues, bir G/Ç aygıtını bekleyenler). Süreçler kuyruklar arasında gezer.
  - Kuyruk diyagramı (ekrandan, 01:15:00): CPU'dan çıkış yolları G/Ç isteği, zaman diliminin dolması (time slice expired), çocuk süreç yaratma (fork a child) ve kesme bekleme; hepsi sonunda hazır kuyruğuna döner.
- Zamanlayıcı türleri
  - Kısa vadeli zamanlayıcı (short-term): bellekteki süreçlerden bir sonraki çalışacak olanı seçer. Çok sık çalışır, çok hızlı karar vermelidir.
  - Uzun vadeli zamanlayıcı (long-term): toplu (batch) sistemlerde diskte bekleyen işlerden hangilerinin belleğe alınacağını seçer. G/Ç ağırlıklı ve CPU ağırlıklı süreçleri dengeli seçmelidir; yoksa konvoy etkisi (convoy effect) oluşur.
  - Orta vadeli zamanlayıcı (medium-term): bellekteki bir süreci diske çıkarır (swap out) ya da diskteki bir süreci belleğe alır (swap in). Bu işe takas (swapping) denir (ekrandan, 01:20:00).
- Mobil sistemlerde çok görevlilik
  - Mobil sistemler batarya ile sınırlıdır; zamanlamada enerji tüketimi bir ölçüttür.
  - Ön plan (foreground) süreci kullanıcıyla etkileşir; arka plan (background) süreci sınırlı çalışır. Eski iOS'ta arka planda yalnız kesintisiz işler (müzik çalma) ve kısa periyodik işler (e-posta kontrolü) sistem servisi olarak çalışabiliyordu. Android'de arka plan işi için bir servis (service) yazılır; kısıt çok daha azdır.
- Süreç işlemleri: yaratma
  - `fork` ile süreç kendisinin bir kopyasını yaratır. PID ve parent PID dışında her şey (kod, veri) aynıdır.
  - Farklılaştırmanın iki yolu: kaynak kodda `fork`'un dönüş değerine göre dallanmak ya da `exec` ailesinden bir çağrıyla yeni program yüklemek.
  - Ebeveyn ile çocuğun çalışma biçimi: ebeveyn çocuğun bitmesini bekleyebilir (kabuk örneği) ya da ikisi eş zamanlı çalışabilir (web sunucusu örneği).
  - Linux'ta `init` diğer servisleri `fork` ve `exec` ile başlatır; sonuç bir süreç ağacıdır.
  - Adres alanı (ekrandan, 01:30:00): çocuk ebeveynin kopyasıdır ya da içine yeni program yüklenir. Ebeveyn `wait` ile bekler; çocuk `exec` ve `exit` ile biter, ebeveyn sonra devam eder (resumes).
  - `fork` dönüş değeri: ebeveynde çocuğun PID'si, çocukta 0, hata durumunda negatif.

## Hocanın Özellikle Vurguladığı Kısımlar

- MS-DOS çiziminde komut yorumlayıcısının sağ şekilde küçük olması çizim hatası değildir.
  - Geçici kısım program çalışırken bellekten kaldırılır; bellek daha etkin kullanılır.
- Monolitik çekirdeğin avantajı hızdır.
  - Bir parçayı (örneğin dosya sistemini) çekirdekten çıkarıp başka katmanda gerçeklediğinizde araya bir haberleşme mekanizması koymak gerekir ve bu otomatik olarak ek yük getirir.
- Mikroçekirdekte her iş için sistem çağrısı gerekir; performans düşer.
  - Windows NT ilk çıktığında mikroçekirdek ve katmanlı yapıdaydı, performansı Windows 95'ten bile kötüydü. NT 4.0'da katmanlardaki servisler kullanıcı modundan çekirdeğe alındı; yapı yeniden monolitiğe yaklaştı ama performans iyileşti.
- Katmanlı yaklaşımda katman sırası çelişebilir.
  - Yedekleme aygıtı sürücüsü bellek yönetiminin altında olmalı; G/Ç beklerken başka süreç çalıştırmak için CPU zamanlayıcısı da sürücünün altında olmalı; ama CPU zamanlayıcısı da (örneğin orta vadeli zamanlamada takas için) bellek yönetimine ihtiyaç duyar.
- Gerçek hayatta saf yaklaşım yoktur, hepsi hibrittir.
- Yüksek seviyeli dile çıktıkça taşınabilirlik artar, hız düşer.
- `fork` sonrası iki süreç birebir aynı adres alanına sahiptir; farkı dönüş değeri ve PID yaratır.
- `exec` ile çalışan bir programın verdiği hata mesajı `exec`'in çalışmadığı anlamına gelmez; hatanın nereden geldiğini ayırt etmek gerekir.
- Bağlam değişimi ek yüktür; olabildiğince hızlı olmalıdır.

## Kısa Tekrar Notları

- MS-DOS: tek görevli, süreç yok, komut yorumlayıcısı resident + transient.
- FreeBSD: çok görevli, login → kabuk → `fork()` + `exec()`; çıkış kodu 0 başarı, 0'dan büyük hata.
- Sistem programları kullanıcının işletim sistemine bakışını belirler; daemon/service/subsystem arka planda çalışır.
- İşletim sistemleri: alt seviye assembly, gövde C, sistem programları C/C++/betik dilleri.
- Yapılar: basit (MS-DOS), monolitik (geleneksel Unix), katmanlı, mikroçekirdek (Mach), yüklenebilir modüller (Linux `insmod`/`rmmod`), hibrit (gerçek sistemler).
- Monolitik: hızlı ama yönetimi zor. Mikroçekirdek: modüler ama mesajlaşma yükü yüzünden yavaş.
- Süreç = çalışan program; parçaları text, data, heap, stack, program sayacı ve yazmaçlar.
- Stack ve heap birbirine doğru büyür.
- Beş durum: new, ready, running, waiting, terminated.
- PCB: PID, parent PID, durum, program sayacı, yazmaçlar, kaynaklar, zamanlama bilgisi; Linux'ta `task_struct`.
- Bağlam değişimi: kaydet (PCB0) → yükle (PCB1); saf ek yük.
- Kuyruklar: job, ready, device.
- Zamanlayıcılar: kısa vadeli (sık, hızlı), uzun vadeli (dengeli karışım, konvoy etkisi), orta vadeli (swap in/out).
- `fork` dönüşü: ebeveynde çocuğun PID'si, çocukta 0, hata durumunda < 0.

## Detaylı Açıklamalar

- **MS-DOS ve komut yorumlayıcısı.** MS-DOS'ta sistem açılınca bellekte çekirdek ve komut yorumlayıcısı bulunur. Kullanıcı bir program çalıştırmak istediğinde komut yorumlayıcısının geçici kısmı bellekten kaldırılır, açılan alana program yüklenir ve doğrudan çalıştırılır. Program bitince kalıcı kısım geçici kısmı diskten tekrar belleğe kopyalar ve kabuk çalışmaya devam eder. Bu yüzden slayttaki (a) "sistem açılışı" ve (b) "program çalışırken" çizimleri arasında üç fark vardır: (b)'de boş bellek azdır, bir süreç kutusu vardır ve komut yorumlayıcısı daha küçüktür (ekrandan, 00:05:00).
- **Unix'te komut çalıştırma.** Çok kullanıcılı bir sistemde önce oturum açılır, sonra kullanıcının seçtiği kabuk çalıştırılır. Kabuk her komut için `fork` ile kendi kopyası olan bir süreç yaratır, `exec` ile istenen programın içeriğini bu sürece yükler ve sonra programın çıkış kodunu izler. Linux'ta genel davranış şudur: süreç sorunsuz biterse 0, hata varsa 0'dan farklı bir değer döndürür. Bu mekanizma, ebeveynin çocuğun başarılı olup olmadığını anlamasını sağlar.
- **Monolitik ve mikroçekirdek karşılaştırması.** Geleneksel Unix'te sinyal işleme, dosya sistemi, takas, CPU zamanlama, sanal bellek gibi bütün işlevler tek bir çekirdek bloğundadır. Mikroçekirdekte çekirdekte yalnız IPC, bellek yönetimi ve CPU zamanlama kalır. Uygulama programı ile dosya sistemi ikisi de kullanıcı modunda olduğu hâlde aralarındaki mesaj çekirdek modundan geçer; dosya sistemi aygıta erişmek için aygıt sürücüsüne yine çekirdek üzerinden mesaj gönderir. Her iş için sistem çağrısı gerektiği için performans düşer (ekrandan, 00:45:00).
- **Yüklenebilir çekirdek modülleri.** Bugün daha çok benimsenen yaklaşımdır. Linux'ta bir bileşen modül olarak derlenebilir; gerektiğinde `insmod` ile yüklenir, iş bitince `rmmod` ile kaldırılır. Modüller arası bağımlılıklar tanımlı olduğu için bir modül yüklenirken ihtiyaç duyduğu diğer modüller de otomatik yüklenir. Bu, katmanlı yapıya göre daha etkilidir.
- **Süreç ve bellek yerleşimi.** Süreç, adres uzayının 0'dan max'a kadar tamamının kendisine ait olduğunu düşünür ("bu dünyada tek sen varsın"). Text ve data alanları sabittir: program kendi kodunu değiştirmez, global değişkenlerin alanı programla birlikte belirlenir (alan sabittir, değişkenin değeri değil). Stack fonksiyon çağrılarıyla, heap dinamik bellek ayırmalarıyla büyür. İkisi de sürekli (contiguous) bellekte tutulduğu için aralarında boşluk bırakılır ve birbirlerine doğru büyürler (ekrandan, 00:55:00).
- **Süreç durumları.** Süreç yaratılınca new durumundadır, hemen hazır kuyruğuna (ready) geçer. Zamanlayıcı onu seçince running olur. G/Ç başlatırsa G/Ç denetleyicisi işi bitirene kadar waiting durumunda bekler; iş bitince tekrar ready olur. Kesme gelirse running'den ready'ye döner. Bitince terminated olur ve sonucu ebeveyne iletilene kadar işletim sistemi bu bilgiyi tutar (ekrandan, 01:00:00).
- **Bağlam değişimi ve PCB.** P0 çalışırken bir kesme ya da sistem çağrısı olursa çekirdek devreye girer; P0'ın yazmaçları, program sayacı ve durumu PCB0'a yazılır. Zamanlayıcı P1'i seçerse PCB1'deki değerler geri yüklenir ve P1 çalışır. Bu sırada P0 boştadır (idle). Hoca donanım desteğine örnek olarak SPARC işlemcilerin birden fazla yazmaç seti sunan bir sürümünü verdi; sayıyı tam hatırlamadığını belirtti. Yazmaç seti sayısından fazla süreç olduğunda donanım desteği yetmez, bağlam değişimi yine uzar.
- **Uzun vadeli zamanlayıcı ve konvoy etkisi.** Belleğe alınan süreçlerin hepsi CPU ağırlıklı olursa hepsi hazır kuyruğunda arka arkaya birikir. Hepsi G/Ç ağırlıklı olursa G/Ç kuyruğunda birikirler ve CPU boş kalır. Karışık seçim yapılırsa biri G/Ç beklerken diğeri CPU'yu kullanır.
- **`fork` örneği (fork2.c).** Derste gösterilen programda önce `getpid()` ile sürecin kimliği yazılır, sonra `fork()` çağrılır ve iki süreç de kendi PID'sini ve `fork` sonucunu yazar. Ekran çıktısında ebeveynin PID'si 2682'dir ve `fork` sonucu 2683'tür; çocuğun PID'si 2683, `fork` sonucu 0'dır (ekrandan, 01:35:00). Kod genişletilmiş notta verilmiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
