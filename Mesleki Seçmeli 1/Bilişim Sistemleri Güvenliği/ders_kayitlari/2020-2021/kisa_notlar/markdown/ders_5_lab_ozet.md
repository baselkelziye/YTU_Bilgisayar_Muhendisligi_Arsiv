# Ders 5 Lab Çalışma Özeti: Stack Tabanlı Buffer Overflow Uygulaması

## Genel Konular

- Kontrolü ele geçirme saldırıları
  - Saldırganın amacı hedef makinenin (örneğin bir web sunucusunun) kontrolünü ele geçirmektir. Bunun için hedefteki uygulamanın akışı değiştirilir ve saldırganın kodu çalıştırılır (ekrandan, 00:10:00).
  - Örnekler: buffer overflow saldırıları, integer overflow saldırıları, format string zafiyetleri.
  - Masum görünen bir e-posta eki (örneğin bir PDF) karakterlerin arasında shell açan bir sistem çağrısı saklayabilir. Bu yüzden bilinmeyen ekler açılmamalıdır.
- Integer overflow ve format string kısa tekrarı
  - Her tamsayı türünün sabit bir boyutu vardır (int 4 byte, short 2 byte, char 1 byte). Sığmayan değer taşar ve değişkende taşan değer kalır. Örneğin iki int toplanırken taşma olursa toplam yerine yanlış bir değer tutulur. Saldırgan bunu kontrol bloklarını aşmak için kullanır.
  - Format string zafiyetinde geliştirici `printf`/`scanf` gibi fonksiyonların format dizgisini sabitlemez, kullanıcıya bırakır. Kötü niyetli kullanıcı bununla erişmemesi gereken adresleri okuyabilir ya da oralara yazabilir.
- Buffer overflow saldırısının temeli
  - Saldırgan bellekteki bir alanı taşırarak erişmemesi gereken bölümlerin üzerine yazar, programın akışını bozar ve kendi kodunu çalıştırır.
  - Saldırılar çoğunlukla C/C++ programlarında görülür. Nedeni işletim sistemlerinin ve kütüphanelerin büyük ölçüde bu dillerle yazılması ve C'nin pointer ile belleğe doğrudan erişime izin vermesidir. Belleğe erişilebilen daha alt seviye dillerde de yapılabilir.
  - Slaytta ilk büyük açık olarak 1988 Internet Worm (fingerd) ve NVD kaynaklı, 1997-2015 arasında buffer overflow açıklarının sayısının yıllara göre arttığını gösteren bir grafik vardı (ekrandan, 00:15:00).
- Saldırı için gereken bilgiler (ekrandan, 00:15:00)
  - C fonksiyonları, stack ve heap bellek bilgisi.
  - Sistem çağrılarının nasıl yapıldığı, özellikle `exec()` (shell açmak için en önemli çağrı).
  - Hedefin işlemci mimarisi ve işletim sistemi. Küçük farklar bile önemlidir: little endian / big endian (x86 / Motorola), stack frame yapısı (Unix / Windows).
  - ASCII tablosu: yazılan her onaltılık bayt parçasının hangi karaktere karşılık geldiği bilinmelidir.
  - Uygulamadaki test ortamı: x86 i686 mimarisi, güvenlik önlemleri kapatılmış 32 bit Ubuntu 16.04 (Linux kernel 4.15.0-45), gcc 5.4.0.
- Bellek düzeni ve stack frame (ekrandan, 00:20:00)
  - Linux süreç bellek düzeni, yüksek adresten alçağa: user stack (`0xC0000000` altında, `%esp` ile), shared libraries (`0x40000000` civarı), run time heap (üst sınırı `brk`), exec dosyasından yüklenen bölümler (`0x08048000`'den başlar), en altta kullanılmayan alan.
  - Stack LIFO çalışır, yüksek adresten düşük adrese büyür: `push` adresi azaltır, `pop` artırır. Heap ve paylaşılan kütüphaneler ters yönde, yüksek adrese doğru büyür. Bu bölümlerin birbirinin üzerine geçmemesi gerekir; buffer overflow tam olarak bunu bozar.
  - Stack frame yüksekten alçağa: arguments, return address, stack frame pointer, exception handlers, local variables, callee saved registers. SP en alttadır.
  - Stack frame derleyicinin yönettiği alandır (parametreler, yerel değişkenler). Heap ise geliştiricinin yönettiği, çalışma anında `malloc` ile alınıp `free` ile bırakılan dinamik alandır.
  - Return address, fonksiyon bitince dönülecek adrestir. Saldırganın hedefi bunu kendi kodunun adresiyle değiştirmektir. Stack frame pointer bir önceki frame'i gösterir; debug sırasında çağıran fonksiyonu bulmaya yarar.
  - `EBP` (base pointer) frame'in başını sabit olarak gösterir, `ESP` (stack pointer) eleman eklendikçe düşük adrese doğru ilerler.
- Return adresini ezme ve NOP sled
  - Örnek: `buf[128]` yerel dizisine `strcpy` ile kontrolsüz kopyalama. 32 bit sistemde 136 baytlık girdi 128 bayt `buf`, 4 bayt stack frame pointer ve 4 bayt return address'i doldurur. Return address artık saldırganın verdiği adrestir.
  - Saldırganın kodunun tam adresi bilinemediği için önüne çok sayıda NOP (no operation, `0x90`, tek baytlık etkisiz komut) konur. Return address bu NOP dizisinin herhangi bir yerine düşerse NOP'lar art arda çalışır ve akış shell kodunun başına kayar.
- Güvenlik açığı bulunan C fonksiyonları (ekrandan, 00:25:00)
  - `strcpy(char *dest, const char *src)`, `strcat(char *dest, const char *src)`, `gets(char *s)`, `scanf(const char *format, ...)`.
  - Bu fonksiyonlar kullanılabilir; önemli olan kontrol bloklarını doğru yazmaktır. `strcpy` yerine boyut alan `strncpy`, `gets` yerine boyut alan `fgets` kullanılır; okunan satır sonra `sscanf` ile ayrıştırılabilir. <!-- BELİRSİZ: altyazıda "scnf"; büyük olasılıkla sscanf kastedildi -->
- Test ortamının hazırlanması (ekrandan, 00:40:00)
  - ASLR kapatılır: `sudo sysctl -w kernel.randomize_va_space=0`.
  - Derleme: `gcc -o program -z execstack -fno-stack-protector program.c` (stack çalıştırılabilir yapılır, stack koruyucusu kapatılır).
  - Çalıştırma: `./program`; ikinci örnek root olarak çalıştırılır: `sudo ./program`.
- Örnek 1: buffer overflow ile başka bir değişkeni değiştirmek (ekrandan, 00:30:00 ve 00:35:00)
  - `main` içinde sırasıyla `int isAdmin`, `char password[20]`, `char user[20]` tanımlıdır. Kullanıcı adı ve parola `scanf("%s", ...)` ile okunur. Bilgiler doğruysa `isAdmin = 1` olur; `isAdmin` sıfırdan farklıysa admin menüsü açılır.
  - Stack'te yukarıdan aşağıya: `isAdmin` (4 bayt, `%ebp` altında), `password[20]`, `user[20]` (`%esp` yanında). Taşma yüksek adrese doğru olduğu için `password` ya da `user` taşırılarak `isAdmin` ezilebilir.
  - Parolaya 21 karakter girilirse 21. karakter `isAdmin`'in en düşük baytına yazılır. Kullanıcı adına 41 karakter girilirse 20 bayt `user`, 20 bayt `password` dolar, 41. karakter `isAdmin`'e yazılır.
  - Son karakter `'1'` olduğunda `isAdmin = 49` olur: `'1'`'in ASCII değeri 49'dur ve little endian düzende $49 \cdot 256^0$ en düşük bayttadır.
  - Yalnız bir bayt fazla girilir; daha fazlası başka alanları da bozup programı beklenmedik biçimde etkileyebilir.
- Örnek 2: exec sistem çağrısıyla shell açmak (ekrandan, 00:45:00 ve 00:50:00)
  - Program kullanıcı klasöründeki bir dosyayı satır satır okur, satırdaki `;` ile ayrılmış sayıları toplar. Normal dosyada sonuçlar ekrana yazılır.
  - Zararlı dosya editörde anlamsız (Çince görünen) karakterlerdir; bu yalnız editörün kodlamasından kaynaklanır, içerik onaltılık bayt kodudur.
  - Dosya içeriği sırasıyla: `1;2;` ve harflerle `buf[40]` ile return adresine kadar olan değişkenleri dolduran bölüm, return address (`0xbffff0d0`), NOP dizisi (`0x90`), `execve("/bin/sh", ...)` çağıran shell kodu, yine NOP'lar.
  - Programı `sudo` olmadan çalıştırınca adresler biraz kaydığı için "Parçalama arızası" (segmentation fault) alındı; `sudo` ile çalıştırınca `#` istemiyle root shell açıldı (`pwd`, `ls` çalıştı).
- Buffer overflow'a karşı önlemler
  - ASLR (address space layout randomization): bellek adreslerini rastgeleleştirir, saldırganın adres tahminini bozar.
  - Non-executable stack: stack'teki baytların komut olarak çalıştırılmasını engeller.
  - Stack guard (canary): yerel değişkenlerle kontrol bilgileri arasına özel değerler koyar; bu değerler ezilmişse program sonlandırılır.
  - Modern işletim sistemleri üçünü birlikte kullanır. Önlemler açıkken (`randomize_va_space=1`, düz `gcc program.c`) 21 karakterlik parola denemesi "incorrect username or password" ile sonuçlandı (ekrandan, 00:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Fonksiyonlar değil kontroller önemlidir
  - `strcpy`, `gets`, `scanf` "zafiyetli" diye anılsa da geliştirici boyut kontrolünü doğru yaparsa açık kalmaz. Boyut sınırlı karşılıklar (`strncpy`, `fgets`) tercih edilir.
- Adres hesabı her şeydir
  - Sanal makine sürümü, derleme parametreleri, programı root ya da normal kullanıcı olarak çalıştırmak gibi küçük farklar bile adresleri birkaç bayt kaydırabilir. Bu yüzden örnek program değişken adreslerini ekrana yazdırır.
  - Adresler yanlış hesaplanırsa sürekli segmentation fault alınır.
- NOP sled işi şansa bırakmamak içindir
  - Return address'in NOP dizisinin herhangi bir yerine düşmesi yeterlidir. Ancak NOP'lar aşırı uzatılırsa stack sınırları aşılır ve program çöker; dizi stack boyutundan küçük olmalıdır.
- Stack çalıştırılabilir olmalıdır
  - Executable stack açılmazsa stack'e yerleştirilen hiçbir komut çalışmaz; bu her iki örnek için de geçerlidir.
- Heap'teki değişkenlerle bu saldırı yapılamaz
  - `malloc` ile alınan alanlar stack frame içinde değildir. Bu örnekteki stack saldırısı için değişkenlerin derleme anında stack'te yer alması gerekir.
- Saldırgan ASCII tablosunu da bilmelidir
  - Girilen her karakterin bellekte hangi bayta dönüştüğü bilinmeden değişken değeri ya da shell kodu ayarlanamaz.

## Kısa Tekrar Notları

- Kontrolü ele geçirme saldırıları: buffer overflow, integer overflow, format string.
- Stack yüksekten düşük adrese büyür; taşma ise dizinin içinde yüksek adrese doğru ilerler ve üstteki değişkenleri, frame pointer'ı, return address'i ezer.
- Stack frame: arguments, return address, stack frame pointer, exception handlers, local variables, callee saved registers.
- 32 bit sistemde `buf[128]` için 136 bayt: 128 + 4 (frame pointer) + 4 (return address).
- Örnek 1: `password`'a 21 ya da `user`'a 41 karakter, son karakter `'1'` → `isAdmin = 49` → admin menüsü.
- Örnek 2: dolgu + yeni return address + NOP sled + `execve("/bin/sh")` shell kodu → root shell.
- NOP = `0x90`, tek baytlık etkisiz komut.
- Deney için: `randomize_va_space=0`, `-z execstack`, `-fno-stack-protector`, 32 bit Ubuntu.
- Önlemler: ASLR, non-executable stack, stack guard (canary). Modern sistemler üçünü birden kullanır.
- Zafiyetli fonksiyonlar: `strcpy`, `strcat`, `gets`, `scanf`; güvenli karşılıklar `strncpy`, `fgets`.

## Detaylı Açıklamalar

- **Neden 32 bit ortam seçildi?** Örneklerde her adres ve `int` 4 bayttır, bu yüzden kaç bayt girileceği kolay hesaplanır. 64 bit sistemde de saldırı yapılabilir ama adresler 8 bayta çıktığı için hesap zorlaşır.
  - Ders sonrası not: Derste 64 bit'e geçince "integer boyutlarının değiştiği" söylendi. Linux x86-64'te `int` büyük olasılıkla yine 4 bayttır; değişen pointer/adres boyutudur (8 bayt) ve stack'teki yuva genişliğidir.
- **Örnek 1'in ayrıntısı.** Kaynak kod (ekrandan, 00:30:00; parola literali burada gizlendi, kodun sonu slaytta görünmüyordu):

  ```c
  int main() {
    int isAdmin;
    char password[20];
    char user[20];

    while (1) {
      isAdmin = 0;

      printf("username:");
      scanf("%s", user);

      printf("password:");
      scanf("%s", password);

      if (strcmp(user, "admin") == 0 &&
          strcmp(password, "<gizli>") == 0) {
        isAdmin = 1;
      }

      if (isAdmin) {
        admin_menu();
      } else {
        /* ... */
      }
    }
  }
  ```

  - `scanf("%s", ...)` hedef dizinin boyutunu bilmez. Kullanıcı adı olarak `1234567890` dört kez ve ardından `1` (41 karakter) girildiğinde `user[0..19]` ve `password[0..19]` dolar, 41. bayt `isAdmin`'in düşük baytı olur (ekrandan, 00:35:00). Parola daha sonra kısa bir değerle (örneğin `a`) okunduğunda yalnız `password`'ün ilk baytları değişir, `isAdmin = 49` kalır ve admin menüsü açılır.
  - Doğru parolayla giriş ve 21/41 karakterlik giriş canlı demoda gösterildi; ikisinde de admin menüsüne girildi.
- **Örnek 2'nin ayrıntısı.** Zararlı dosyanın `od` çıktısı slaytta 16 bitlik sözcükler halinde verildi (ekrandan, 00:50:00). Sözcükler bayt sırası ters gösterildiği için `f0d0 bfff` bellekte `d0 f0 ff bf`, yani little endian `0xbffff0d0` return address'tir. Dolgu kısmı (`1;2;` + 10'ar adet A, B, C, D, E + `1234567890`) 64 bayttır; slayt bunu "buf[40] ve return adresine kadar olan değişkenler" diye etiketler. Shell kodu sözcükleri (`c031 6850 2f2f 6873 2f68 6962 896e 50e3 8953 99e1 0bb0 80cd`) bayt olarak `31 c0 50 68 2f 2f 73 68 68 2f 62 69 6e 89 e3 50 53 89 e1 99 b0 0b cd 80` olur; içinde `//sh` ve `/bin` dizgileri görülür. Slayttaki C karşılığı:

  ```c
  char *name[2];
  name[0] = "/bin/sh";
  name[1] = NULL;
  execve(name[0], name, NULL);
  ```

  - Return address'in gösterdiği yer doğrudan shell kodu değil, NOP dizisinin içidir. İşlemci NOP'ları geçerek shell koduna ulaşır.
- **Canlı demoda adres kayması.** Payload'daki adres program `sudo` ile çalıştırılarak ayarlanmıştı. Program normal kullanıcıyla çalıştırılınca adresler biraz kaydı ve segmentation fault alındı. `sudo` ile çalıştırınca shell açıldı. Buradan çıkan ders: programın çalıştırılma biçimi ve derleme parametreleri bile adresleri değiştirir.
- **Önlemler açılınca.** ASLR tekrar açılıp program ek parametre olmadan derlendiğinde (`gets` için yine uyarı çıktı) aynı 21 karakterlik parola hilesi işe yaramadı. Önlemlerden yalnız non-executable stack'i kapatmak bazı saldırılar için yetebilir, ama modern sistemlerin üçünü birlikte kullandığı unutulmamalıdır.
- **Sorular.**
  - Soru: Stack frame pointer ile base pointer aynı şey mi? Cevap: Evet, ikisi de frame'in başlangıcını gösterir. `EBP` sabit kalır, `ESP` `push`/`pop` ile hareket eder.
  - Soru: Executable stack yalnız shell çalıştırmak için mi açıldı? Cevap: Hayır; stack'teki herhangi bir komutun çalışması için gerekir, Ubuntu 16.04'ün varsayılan savunmalarının hepsi kapatılmalıdır.
  - Soru: NOP'lar ne işe yarar? Cevap: Return address'in tam isabet etmesi gerekmesin diye shell kodunun önüne konan "kaydırak"tır.
  - Soru: Heap üzerinden yapılan saldırılar için kaynak var mı? Cevap: Heap tabanlı buffer overflow da vardır ama bu uygulamada yalnız stack işlendi; Kali Linux toplulukları ve forumları önerildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
