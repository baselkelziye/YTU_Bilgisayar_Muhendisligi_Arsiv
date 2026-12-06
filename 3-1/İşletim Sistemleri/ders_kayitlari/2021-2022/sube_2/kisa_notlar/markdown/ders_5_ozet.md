# Ders 5 Çalışma Özeti

## Genel Konular

- Ders Zoom üzerinden yapıldı, Silberschatz "Operating System Concepts" (9. baskı) slaytları kullanıldı.
  - Ders 2. bölümün işletim sistemi yapıları kısmından (slayt 2.36) başladı, 3. bölümle (süreçler) devam etti ve süreç sonlandırma kısmında (slayt 3.35) bitti.
- İşletim sistemi yapıları (2. bölümün sonu)
  - Basit yapı: MS-DOS. Katmanlı gibi görünür ama katmanlar arasında yalıtım yoktur.
  - Basit olmayan yapı: UNIX. Sistem programları ve büyük, monolitik bir çekirdek.
  - Katmanlı yaklaşım (layered approach).
  - Mikroçekirdek (microkernel): Mach örneği, mesaj aktarımı (message passing).
  - Yüklenebilir çekirdek modülleri (loadable kernel modules): Linux örneği.
  - Hibrit sistemler: Linux, Windows, Mac OS X.
- Süreç kavramı (3. bölüm)
  - Job, task ve process terimleri.
  - Bellekte bir süreç: text (kod), data, heap, stack; program sayacı ve yazmaçlar.
  - Program pasif, süreç aktif bir varlıktır.
- Süreç durumları ve durum diyagramı: new, ready, running, waiting, terminated.
- Süreç denetim bloğu (PCB) ve süreçten sürece CPU geçişi (bağlam değiştirme, context switch).
- İş parçacıkları (thread) için kısa giriş; ayrıntısı 4. bölümde.
- Süreç zamanlama (process scheduling)
  - Job queue, ready queue ve aygıt kuyrukları.
  - Kuyruk diyagramı; `fork` gösterimindeki yanıltıcı nokta.
  - Kısa vadeli, uzun vadeli ve orta vadeli zamanlayıcılar; G/Ç yoğun (I/O-bound) ve CPU yoğun (CPU-bound) süreçler; takas (swapping).
- Mobil sistemlerde çoklu görev: iOS ve Android'de ön plan (foreground) ve arka plan (background) süreçleri, servis.
- Bağlam değiştirme süresi ve donanım desteği (birden fazla yazmaç kümesi).
- Süreçler üzerindeki işlemler
  - Süreç oluşturma: `fork`, `exec`, `wait`; `pid` dönüş değerinin anlamı.
  - `fork` ve `exec` C örnekleri, `getpid` ile süreç kimliği.
  - Süreç sonlandırma: `exit`, `return`, çıkışta çağrılacak fonksiyon kaydetme.
  - Zombi süreç ve öksüz (orphan) süreç örnekleri, `wait` ile birden fazla çocuğu bekleme, kademeli sonlandırma (cascading termination).

## Hocanın Özellikle Vurguladığı Kısımlar

- MS-DOS katmanlı görünse de gerçek bir katmanlı yapı değildir.
  - Katmanlı yapıda her katman yalnız alt katmanından servis almalıdır (bilgisayar ağlarındaki katmanlar gibi). MS-DOS'ta uygulama programı ya da yerleşik sistem programı doğrudan BIOS sürücülerine inebilir. Yalıtım ve görev tanımı yoktur.
- Monolitik yapının dezavantajı gerçekleme ve hata ayıklama zorluğu, avantajı ise hızdır.
  - Yapıyı parçalara bölünce parçalar arasında yeni arayüzler gerekir, kullanıcı alanı ile çekirdek alanı arasında geçişler artar ve sistem yavaşlar.
- Katmanlı yapıda fonksiyonların hangi katmana konacağı zor bir karardır.
  - Hocanın örneği: ikincil belleğe G/Ç katmanı sanal belleğin altında olmalı, CPU zamanlamasını bilmesi gerektiği için zamanlama onun da altına konur; ama zamanlama sanal bellekten bilgi isteyebilir. Bu yüzden uygulamada 2-3 katmanlı yapılar görülür.
- Saf bir model yoktur; günümüz işletim sistemlerinin çoğu hibrittir.
- Mikroçekirdeğin temel sorunu mesaj aktarımı miktarıdır.
  - Hem çekirdekten çıkarılan servisler arasındaki hem uygulama ile servisler arasındaki her haberleşme çekirdek üzerinden mesajla yapılır; bu da zaman kaybıdır.
- Terminated durumu hemen geçilip gidilen bir durum değildir.
  - Süreç bittikten sonra işletim sistemi ona ait yapıları, ana süreç dönüş değerini alana (reap) kadar tutar. Ana süreç almazsa bu iş `init` sürecine kalır.
- Kısa vadeli zamanlayıcı çok sık çalıştığı için çok hızlı olmalıdır; çalıştığı süre CPU zamanından yenen süredir.
- Uzun vadeli zamanlayıcı G/Ç yoğun ve CPU yoğun süreçleri dengeli seçmelidir (process mix).
- Slayttaki kuyruk diyagramında `fork` sonrası çocuğun bitmesi beklenip ready kuyruğuna dönülüyormuş gibi gösterilir; bu zorunlu değildir.
  - `fork` sıradan bir sistem çağrısıdır. Hangi sürecin önce çalışacağına zamanlayıcı karar verir. Ana süreç yalnız `wait` derse bekler.
- `ls` örneğindeki "No such file or directory" mesajı `exec`'in başarısız olduğunu göstermez.
  - Mesajı `ls` üretmiştir; yani `ls` çalışmış, ama listelenmek istenen dizin yoktur.
- Çok iş parçacıklı bir programda bir iş parçacığının içinden `exit` çağırmak bütün süreci sonlandırır; yalnız o iş parçacığını bitirmek için `pthread_exit` kullanılır.

## Kısa Tekrar Notları

- MS-DOS: en az yerde en çok işlev; modüllere ayrılmamış, arayüzler iyi ayrılmamış.
- UNIX: sistem programları + çekirdek; çekirdek tek seviyede çok sayıda işlev barındırır (monolitik).
- Katmanlı: katman 0 donanım, katman N kullanıcı arayüzü; her katman yalnız alt katmanları kullanır.
- Mikroçekirdek: çekirdekte yalnız temel işlevler (zamanlama, bellek yönetimi, süreçler arası haberleşme); geri kalanı kullanıcı modunda, haberleşme mesajla.
- Yüklenebilir modüller: nesne yönelimli modüller, tanımlı arayüzler, ihtiyaç anında yükleme, bağımlılıkların otomatik yüklenmesi (Linux).
- Hibrit: Linux ve Solaris monolitik + modüler; Windows büyük ölçüde monolitik; Mac OS X'te Mach mikroçekirdeği + BSD UNIX + yüklenebilir modüller (kernel extensions).
- Süreç = çalışan program. Bölümleri: text, data, heap, stack; ayrıca program sayacı ve yazmaçlar.
- Heap ve stack değişken boyutlu olduğu için adres alanında birbirine doğru büyür.
- Bir program birden fazla süreç oluşturabilir; bir süreç bir anda yalnız bir programa aittir.
- Durumlar: new → ready → running → (waiting) → ready ... → terminated.
- PCB: süreç kimliği, ana süreç kimliği, durum, yazmaçlar, program sayacı, bellek ve dosya bilgileri, kullanıcı, zamanlama ve hesap (accounting) bilgisi.
- Linux'ta PCB karşılığı `task_struct`, çift bağlı liste şeklinde tutulur.
- Bağlam değiştirme: çalışan sürecin durumu kendi PCB'sine kaydedilir, seçilen sürecin durumu PCB'sinden yüklenir. Bu süre boyunca kullanıcı işi yapılmaz.
- Zamanlayıcılar: kısa vadeli (CPU zamanlayıcı, milisaniyeler), uzun vadeli (iş zamanlayıcı, çoklu programlama derecesini belirler), orta vadeli (swap out / swap in).
- `fork` dönüş değeri: negatif → hata; 0 → çocuk süreç; pozitif → ana süreç (değer çocuğun kimliği).
- `fork` sonrası iki süreç de aynı noktadan devam eder; `fork`tan sonraki satırlar iki kez çalışır.
- `exec`: sürecin içine yeni program yükler. `wait`: herhangi bir çocuğun bitmesini bekler (bloklayan çağrı).
- Zombi: bitmiş ama dönüş değeri okunmamış süreç (`<defunct>`). Öksüz: ana süreci bitmiş süreç, `init`'e bağlanır.
- Kademeli sonlandırma: bazı sistemlerde ana süreç bitince bütün çocukları da sonlandırılır.

## Detaylı Açıklamalar

- **MS-DOS'un yapısı.** Slayttaki çizimde (ekrandan, 00:05:00) aşağıdan yukarı ROM BIOS aygıt sürücüleri, MS-DOS aygıt sürücüleri, yerleşik sistem programı (resident system program) ve uygulama programı vardır. Yapı katmanlı görünür; fakat sağdaki oklar uygulama programından ve yerleşik sistem programından doğrudan BIOS sürücülerine iner. Hoca bunu CD-ROM örneğiyle anlattı: BIOS sabit disk gibi temel aygıtlara destek veriyordu; CD-ROM sonradan çıktığı için onu kullanmak BIOS servisini kullanan bir MS-DOS sürücüsü gerekiyordu. Bu düzgün bir kullanım. Ancak aygıtın MS-DOS sürücüsü yoksa programlar doğrudan BIOS'a erişip kendi sürücüsünü yazabiliyordu. Yani yalıtım da görev tanımı da yoktu.
- **UNIX ve monolitik çekirdek.** UNIX iki ayrılabilir parçadan oluşur: sistem programları ve çekirdek (ekrandan, 00:25:00). Çekirdek, sistem çağrısı arayüzünün altında ve donanımın üstünde kalan her şeydir; dosya sistemi, CPU zamanlaması, bellek yönetimi gibi işlevleri tek seviyede toplar. Hoca bunu "şişman bir katmanın üstüne sembolik katmanlar koymak" diye tarif etti. Böyle bir yapıda hata ayıklamak zordur, çünkü hatayı koskoca bir blokta aramak gerekir. Avantajı hızdır: parçalar ayrılmadığı için aralarında ek arayüz ve kullanıcı alanı/çekirdek alanı geçişi yoktur.
- **Katmanlı yaklaşım.** İşletim sistemi katmanlara bölünür; en alttaki katman 0 donanım, en üstteki katman N kullanıcı arayüzüdür ve her katman yalnız alt katmanların işlevlerini kullanır (ekrandan, 00:30:00). Hoca OSI katmanlarına benzetti. Zorluk, birbirine bağımlı işlevlerin sıralanmasıdır: ikincil belleğe G/Ç katmanı sanal belleğin altına konur; G/Ç yaparken CPU zamanlamasını bilmek gerektiği için zamanlama daha da alta konur; ama zamanlama sanal bellekten bilgi isteyebilir ve yukarıdan servis alması gerekir. Bu yüzden 8-10 katmanlı bir yapı yerine genelde 2-3 katmanlı, her katmanında birden fazla işlev bulunan yapılar görülür.
- **Mikroçekirdek.** UNIX'in monolitik yapısının büyümesine karşı geliştirildi. İlk örneği Mach'tır; Mac OS X'in temeli de bu tarafa dayanır. Çekirdekte yalnız CPU zamanlaması, bellek yönetimi ve süreçler arası haberleşme kalır; dosya sistemi, aygıt sürücüleri gibi servisler kullanıcı modunda ayrı uygulamalar olarak çalışır. Kullanıcı uygulaması da kullanıcı modunda olduğu halde bu servislerle doğrudan değil, çekirdek üzerinden mesaj aktarımıyla konuşur. Çekirdek küçüldüğü için belli açılardan verimli görünür, ama her haberleşme çekirdekten geçtiği için çağrı sayısı çok artar ve zaman kaybedilir.
- **Yüklenebilir çekirdek modülleri.** Modern işletim sistemlerinin çoğunun benimsediği yaklaşımdır. Her modül nesne yönelimli bir yapıya sahiptir, modüller arası arayüzler tanımlıdır ve gereken modül ihtiyaç anında yüklenir. Bağımlılıklar tanımlı olduğu için bir modül yüklenirken bağımlı olduğu modüller de yüklenir. En güzel örneği Linux'tur.
- **Hibrit sistemler.** Saf bir model yoktur (ekrandan, 00:35:00). Linux ve Solaris çekirdek adres alanında çalıştıkları için monolitiktir, dinamik yükleme için modülerdir. Windows büyük ölçüde monolitiktir, belli bir kısmı ise yüklenebilir/mikroçekirdek tarzıdır. Hoca, işletim sistemlerinin yaşadıkça evrildiğini Windows örneğiyle anlattı: NT ile mikroçekirdeğe geçilmiş, mesaj sayısı yönetilemeyince kullanıcı modundaki servisler çekirdeğe alınmış ve performans düzelmiş; XP'de çekirdek yeniden değiştirilmiş. Mac OS X'te bir yanda katmanlı bir Mach mikroçekirdeği, öbür yanda BSD UNIX tarafında yüklenebilir modüller vardır.
- **Süreç kavramı.** Batch sistemlerde iş (job), zaman paylaşımlı sistemlerde kullanıcı programı ya da görev (task) denir; ders boyunca bunlar aynı anlamda kullanılır (ekrandan, 00:40:00). Süreç, çalışan programdır: program diskte durur, çalışması için kodu belleğe alınır ve işlemci başlangıç adresinden itibaren çalıştırmaya başlar. Süreç yalnız koddan ibaret değildir: kod (text section), global değişkenler için data bölümü, fonksiyon parametreleri, dönüş adresleri ve yerel değişkenler için stack, çalışma anında dinamik ayrılan bellek için heap, ayrıca o anki durumu gösteren program sayacı ve işlemci yazmaçları vardır. Adres alanında 0'dan max'a doğru text, data, heap ve en üstte stack bulunur; heap ve stack değişken boyutlu olduğu için birbirine doğru büyür. Hoca program ile süreç ilişkisini sınıf ile nesne ilişkisine benzetti: sınıftan `new` ile nesne oluşturulmadıkça sınıf yalnız kâğıt üzerindedir.
- **Süreç durumları.** Beş temel durum vardır (ekrandan, 00:45:00): new (oluşturuluyor), running (komutları çalıştırılıyor), waiting (bir olayı bekliyor), ready (işlemciye atanmayı bekliyor), terminated (bitti). Hoca, QNX gibi gerçek zamanlı işletim sistemlerinde ek durumlar görülebileceğini söyledi. Diyagramdaki geçişler (ekrandan, 00:50:00): new → ready (admitted), ready → running (scheduler dispatch), running → ready (interrupt), running → waiting (I/O or event wait), waiting → ready (I/O or event completion), running → terminated (exit).
- **PCB ve bağlam değiştirme.** İşletim sistemi her süreç için PCB tutar: süreç kimliği, ana süreç kimliği, kullandığı bellek alanları, açtığı dosyalar, eriştiği aygıtlar, çalıştıran kullanıcı ve limitler, yazmaçlar ve program sayacı (sürecin "fotoğrafı"), hesap ve zamanlama bilgisi. Slayttaki çizimde (ekrandan, 00:55:00) P0 çalışırken kesme ya da sistem çağrısı gelir, işletim sistemi durumu PCB0'a kaydeder, PCB1'den yükler ve P1 çalışmaya başlar; sonraki kesmede tersi yapılır. Bu sırada iki süreç de boşta (idle) bekler.
- **Zamanlama kuyrukları ve zamanlayıcılar.** Zamanlayıcı süreçleri kuyruklar halinde tutar: bütün süreçler için job queue, hazır süreçler için ready queue, her aygıt için ayrı aygıt kuyruğu (ekrandan, 01:00:00). Kısa vadeli zamanlayıcı ready kuyruğundan bir sonraki süreci seçer; çok sık çalıştığı için hızlı olmalıdır. Uzun vadeli zamanlayıcı ikincil bellekteki işlerden hangilerinin belleğe alınacağını seçer, seyrek çalışır ve çoklu programlama derecesini belirler (ekrandan, 01:05:00). Hepsi G/Ç yoğun seçilirse süreçler sürekli G/Ç kuyruklarında birikir ve CPU boşta kalır; hepsi CPU yoğun seçilirse ready kuyruğunda birikirler. Orta vadeli zamanlayıcı bellekte uzun süredir ilerleyemeyen süreçleri belleğe yer açmak ya da dengesizliği gidermek için diske çıkarır (swap out) ve sonra geri getirir (swap in).
- **Mobil sistemler.** Mobilde temel kısıt pil süresidir (ekrandan, 01:10:00). Erken iOS'ta tek bir ön plan süreci vardır; arka plana düşen süreç çoğu zaman askıya alınır. Arka planda yalnız kısa ve periyodik işler (e-posta bildirimi gibi) ya da müzik çalma gibi belirli uzun işler sınırlı olarak çalışabilir. Android'de arka plan süreci işlerini bir servis üzerinden yaptırır; servis, süreç askıya alınsa bile çalışmaya devam eder.
- **Bağlam değiştirme süresi.** Bağlam değiştirme de zamanlama gibi saf ek yüktür, kısa olmalıdır. Donanım desteği yardımcı olabilir: hoca, Sun SPARC işlemcilerinde bir dönem birden fazla yazmaç kümesi bulunduğunu söyledi. Küme sayısını aşan bir süreç gelince donanım desteği kalmaz ve iş daha da karmaşıklaşır. <!-- BELİRSİZ: hoca küme sayısı için "32" dedi ve kendisi de emin olmadığını belirtti; sürüm adı da hatırlanmadı. -->
- **`fork` ve `exec`.** Her süreç başka bir süreç tarafından oluşturulur. `fork` çağıran sürecin birebir kopyasını oluşturur; farkları süreç kimliği ve ana süreç kimliğidir. Açık dosyalar gibi kaynaklar da kopyalanır; çocuk bunları kullanmaya devam edebilir ya da etmeyebilir. Çocuğa başka bir program yüklemek için `exec` kullanılır. Ana süreç çocuğu bekleyebilir (kabukta komut çalıştırma gibi) ya da onunla eş zamanlı çalışmaya devam edebilir. Linux'ta `init` süreci giriş, ssh gibi süreçleri önce `fork`, sonra `exec` ile başlatır. Slayttaki örnekte (ekrandan, 01:20:00) `pid = fork()` sonrası `pid < 0` ise hata verilir, `pid == 0` ise çocuk `execlp("/bin/ls","ls",NULL)` ile `ls`'yi çalıştırır, aksi halde ana süreç `wait(NULL)` ile çocuğu bekleyip "Child Complete" yazar. Program çıkış kodu 0 ise başarılı, sıfırdan farklıysa hatalı kabul edilir.
- **`exec` örneği.** Ekrandaki örnekte (ekrandan, 01:25:00) ana süreç "Parent does stuff and then calls fork..." yazar, `if(fork())` dalında "... parent do something completely different" yazar; çocuk "Child runs an executable..." yazdıktan sonra `execl("/bin/ls","/bin/ls","-l","/etc/apache2/conf.d/",NULL)` çağırır. Çıktının son satırı `/bin/ls: cannot access /etc/apache2/conf.d/: No such file or directory` olur. Bu mesajı `ls` ürettiği için `exec` başarılı olmuştur; sorun listelenen dizinin olmamasıdır.
- **Sonlandırma, zombi ve öksüz.** Süreç `exit` ile ya da `main` içinde `return` ile biter (`return` aslında fonksiyondan döner; `main`'den dönünce süreç sonlanır). Çıkışta kaynakları temizlemek için bir fonksiyon kaydedilebilir; süreç bir sinyalle de sonlandırılabilir. Zombi örneğinde (ekrandan, 01:30:00) ana süreç sonsuz döngüdedir, çocuk mesaj yazıp çıkar; `ps -ef` çıktısında çocuk (PID 3381, PPID 3380) `<defunct>` olarak görünür. Öksüz örneğinde (ekrandan, 01:35:00) ana süreç çıkar, çocuk sonsuz döngüye girer; çocuğun (PID 3467) ana süreç kimliği 1 olur, yani `init`'e bağlanır. Ana süreç `pid = wait(&status)` ile bitmiş çocuğun kimliğini ve durumunu alır (ekrandan, 01:40:00); hiç beklemezse çocuk zombi, beklemeden kendisi biterse çocuk öksüz olur. Bazı sistemler öksüz süreçlere izin vermez ve ana süreç bitince bütün alt süreçleri sonlandırır (cascading termination).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
