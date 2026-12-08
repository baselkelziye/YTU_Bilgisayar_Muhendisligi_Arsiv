# Ders 2 Çalışma Özeti: Kontrol Akışını Ele Geçirme Saldırıları ve Buffer Overflow

## Genel Konular

- Kontrol ele geçirme saldırıları (control hijacking attacks)
  - Saldırganın amacı hedef makineyi (örneğin bir web sunucusunu) ele geçirmektir: uygulamanın kontrol akışını ele geçirerek hedefte istediği kodu çalıştırmak (ekrandan, 00:05:00).
  - Ele geçirilen şey uygulamanın kendisi değil, akışıdır. Uygulama tasarımı dışında bir davranışa, saldırganın kodunu çalıştırmaya zorlanır.
  - Web, mail ve DNS sunucusu gibi sürekli çalışan servisler doğal hedeftir; ama anlık çalışıp biten bir programda da aynı zafiyet bulunabilir.
- Zafiyet türleri ve zorluk sırası
  - Buffer overflow ve integer overflow, format string zafiyeti, use after free (ve double free). Sıra kolaydan zora doğrudur; buffer overflow en kolay uygulananıdır, integer overflow ondan zordur.
  - Buffer overflow karşı önlem yoksa neredeyse her durumda kontrolün ele geçirilmesiyle sonuçlandığı için "zafiyet" değil "saldırı" (attack) diye anılır. Format string zafiyeti ise çoğunlukla hassas verinin (şifre, kullanıcı bilgisi, bağlantı adresi) sızdırılmasında kullanılır.
- Buffer overflow'un tarihçesi
  - İlk büyük saldırı 1988 Internet Worm'üdür; Unix'teki `fingerd` (finger servisi, bir rehber servisi) hedef alınmış, bağlı bilgisayarlardan birinden ötekine geçerek bir gecede o günkü ağın tamamı ele geçirilmiştir (ekrandan, 00:10:00).
  - Servis adlarının sonundaki "d", arka planda sürekli çalışan "daemon" sözcüğünden gelir.
  - NVD grafiğinde yıllara göre bildirilen buffer overflow zafiyeti sayısı 2007'den sonra yüzlere, 2015'te 1000'e yaklaşır. Bu sayı saldırı sayısı değil, zafiyetli uygulama sayısıdır; her uygulama binlerce yerde çalışıyorsa etki çarpılarak büyür.
- C/C++ neden önemli
  - İşletim sistemleri, sistem kütüphaneleri ve çalışma zamanı ortamları büyük ölçüde C/C++ ile yazılmıştır. Go, Python, Perl gibi başka bir dil kullanmak da bu katmandan kurtarmaz.
- Saldırı için gerekenler (ekrandan, 00:15:00)
  - C fonksiyonları, stack ve heap yapısı; sistem çağrıları, özellikle kod çalıştırmayı sağlayan `exec()`.
  - Hedefin işlemci mimarisi (komut seti; kod derlenmiş nesne kodu olarak gönderilir) ve little endian / big endian düzeni.
  - İşletim sistemi: stack frame yapısı Unix ile Windows arasında çok az farklıdır.
- 32 bit Linux proses bellek düzeni (ekrandan, 00:20:00)
  - En üstte `0xC0000000`'dan aşağı doğru büyüyen user stack, `0x40000000`'dan başlayan paylaşılan kütüphaneler, altta çalıştırılabilir dosyanın yüklendiği `0x08048000` adresinden başlayan bölge ve onun üstünde yukarı doğru büyüyen run time heap; en altta kullanılmayan bölge.
- Stack frame (ekrandan, 00:30:00)
  - Yüksek adresten düşüğe: argümanlar, dönüş adresi (return address), stack frame pointer, exception handler'lar, yerel değişkenler, callee saved registers.
- Stack tabanlı buffer overflow örneği (ekrandan, 00:40:00 ve 00:45:00)
  - `char buf[128]` yerel tampona `strcpy(buf, str)` ile 136 baytlık bir girdi kopyalanınca taşan 8 bayt stack frame pointer'ı ve dönüş adresini ezer.
- Shellcode, NOP slide ve zorluklar
  - Program P'de `'\0'` karakteri olmamalı, taşma `func()` dönmeden programı çökertmemeli (ekrandan, 00:50:00).
  - Başarısız bir buffer overflow programı çökertir ve Denial of Service saldırısına dönüşür.
- Gerçek örnekler (ekrandan, 00:55:00)
  - Windows animasyonlu imleçlerinde `LoadAniIcon()` taşması; Symantec virüs tarayıcısında PE başlığı ayrıştırılırken kernel içinde oluşan taşma (Mayıs 2016).
- Güvensiz C fonksiyonları
  - `strcpy`, `strcat`, `gets`, `scanf`; uzunluk sınırlı `strncpy`, `strncat`; Windows'taki `strcpy_s`.
- Başka buffer overflow fırsatları (ekrandan, 01:00:00)
  - Exception handler adresi, function pointer (PHP 4.0.2, MS MediaPlayer Bitmaps), `longjmp` tamponları (Perl 5.003), C++ nesnelerinin vtable'ları.
- Tarayıcı heap'inin istismarı ve heap spraying (ekrandan, 01:05:00 ve 01:10:00)
  - Kötü niyetli sunucu, heap overflow'dan yararlanan JavaScript gönderir. Heap, NOP slide + shellcode parçalarıyla doldurulur, vtable işaretçisi püskürtme alanının herhangi bir yerine yöneltilir.
- Fuzzing ile taşma bulma (ekrandan, 01:15:00)
- Daha gelişmiş saldırılar (ekrandan, 01:25:00)
  - Double free, use after free, integer overflow (ekrandan, 01:30:00), format string zafiyetleri (ekrandan, 01:35:00) ve IE11 use after free örneği CVE-2014-0282 (ekrandan, 01:40:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Uygulama değil, uygulamanın akışı ele geçirilir
  - Saldırgan zafiyetten yararlanarak programı tasarlandığı amaç dışında bir kodu çalıştırmaya yönlendirir.
- Saldırı vektörü girdi kabul eden noktadır
  - Girdi kabul etmeyen bir fonksiyon ya da servis saldırıya kapalıdır; incelenen bütün zafiyetli fonksiyonlar argüman alır.
- Stack yerleşimi saldırının anahtarıdır
  - Stack aşağı doğru büyür, ama yerel değişkenler (ve tampon) pozitif yönde adreslenir. Bu yüzden taşan veri yukarıdaki stack frame pointer'a ve dönüş adresine ulaşır.
  - Hoca, "yerel değişkene yer açmak = stack pointer'ı o kadar azaltıp alanı base pointer üzerinden pozitif yönde adreslemek" bilgisini mühendisliğin temel bilgilerinden biri olarak vurguladı.
- Kritik nokta: sınır kontrolü yapılmayan kopyalama
  - Dışarıdan verilen zararsız bir girdi, "argümanı yerel tampona kopyala" alışkanlığı ve sınır kontrolü yapmayan `strcpy` birleşince dönüş adresi değişir.
- Başarısız buffer overflow da saldırıdır
  - Program çöküyorsa saldırı tekrar tekrar yapılarak DoS elde edilir.
- Integer overflow kontrolünde üç koşul gerekir
  - Her uzunluk tek tek sınır içinde olmalı, toplamları da sınır içinde olmalıdır; yalnız toplamı kontrol etmek en sık yapılan hatalardandır.
- Format string kullanıcı girdisi olmamalı
  - `fprintf(stderr, user)` yerine `fprintf(stderr, "%s", user)` yazılmalıdır.
- Free edilen alan bir daha kullanılmaz, ikinci kez de free edilmez
  - Use after free ciddi bir güvenlik açığıdır; iki kez free etmek de double free zafiyetini doğurur.
- Düzeltilmiş kütüphane her yere hemen ulaşmaz
  - Hatalı `strncpy` / `strncat` içeren eski libc sürümleri gömülü sistemlerde, set-top box'larda yıllarca yaşamaya devam eder.

## Kısa Tekrar Notları

- Kontrol ele geçirme: hedefte keyfi kod çalıştırmak için uygulamanın kontrol akışını değiştirmek.
- Zorluk sırası: buffer overflow < integer overflow < format string < use after free / double free.
- 1988 Internet Worm, `fingerd` üzerinden ilk büyük buffer overflow istismarıdır.
- 32 bit Linux: stack `0xC0000000`'dan aşağı, paylaşılan kütüphaneler `0x40000000`, çalıştırılabilir kod `0x08048000`'dan başlar.
- Stack frame: argümanlar, dönüş adresi, SFP, exception handler'lar, yerel değişkenler, callee saved registers.
- `char buf[128]` en çok 127 karakter + `'\0'` tutar; 128 bayt = 32 adet 32 bitlik sözcük.
- 136 baytlık girdi: fazla 8 bayt SFP (4 bayt) ve dönüş adresini (4 bayt) ezer.
- Shellcode'da sıfır baytı olmamalı (`strcpy` sıfırda durur), taşma fonksiyon dönmeden programı çökertmemeli.
- NOP slide: tek baytlık NOP (`0x90`) her adreste başlayabilir; hizalama ve adres belirsizliği sorununu çözer.
- Güvensiz fonksiyonlar: `strcpy`, `strcat`, `gets`, `scanf`.
- Function pointer, `longjmp` tamponu, exception handler ve vtable da ezilerek akış değiştirilebilir.
- Heap spraying: heap'i NOP slide + shellcode ile doldur, vtable işaretçisini püskürtme alanına yönelt.
- Fuzzing: rastgele girdinin sonuna ayırt edici bir işaret (`$$$$$`) koy, çökme dökümünde onu ara.
- Integer overflow: `0x80 + 0xffffff80 = 0` (32 bit), kontrol `0 > 256` yanlış olduğu için atlatılır.
- `%n` o ana kadar yazılan karakter sayısını belleğe yazar; format string zafiyeti okuma, yazma ve çökme sağlar.
- Use after free: serbest bırakılan nesnenin yerine saldırganın vtable'ı yerleşir, sonraki metot çağrısı shellcode'a gider.

## Detaylı Açıklamalar

- Ders, temel kontrol ele geçirme saldırılarını ele aldı. Saldırganın hedefi bir sistemi ele geçirmektir ve bunun için sistemde girdi alan bir program olmalıdır. Servisler işletim sistemiyle birlikte açılıp kapanana kadar çalıştığından, saldırının hedef aldığı uygulamanın ayakta olup olmadığı sorun olmaz. Hoca, saldırganın uygulamayı değil uygulamanın akışını ele geçirdiğini vurguladı: her uygulama gelen girdiye göre tasarlandığı çıktıyı üretmeli, tasarım dışı bir davranış göstermemelidir; zafiyetler ise uygulamayı başka bir kod parçasını çalıştırmaya zorlamayı sağlar.

- Bellek düzeni 32 bit Linux üzerinden anlatıldı; aynı mantık Windows'ta ve 64 bit sürümlerde de geçerlidir, 32 bit yalnızca adresleri kolay okumak için seçildi. Her proses aynı mantıksal adres uzayını görür; sanal bellek bunların farklı fiziksel alanlara düşmesini sağlar. Stack yüksek adresten düşüğe büyür (push adresi azaltır, pop artırır), heap ise `malloc`/`free` ile yönetilen dinamik alandır ve yukarı doğru büyür. Stack paylaşılan kütüphanelerin alanına inerse stack overflow, program + heap `0x40000000` sınırını aşarsa heap overflow olur. Bu sabit adresler saldırgan için değerli bilgidir: paylaşılan kütüphanelerin (başta libc) ve çalıştırılabilir kodun nereden başladığı bilinir.

- Endian konusu: little endian'da düşük anlamlı bayt düşük adrestedir ve değer kâğıda yazılırken baytlar ters çevrilmelidir. Big endian'da bellek düzeni kâğıttaki yazımla aynıdır. Bu fark bilinirse bir CPU için hazırlanan saldırı kolayca başka bir CPU'ya uyarlanır.

- Stack frame'in oluşumu: çağıran (caller) argümanları push eder, `call` komutu dönüş adresini stack'e koyar ve kontrolü çağrılana (callee) verir. Önceki stack frame pointer'ı ve callee saved register'ları çağrılan yerleştirir; bu kodu derleyici üretir. Stack frame pointer'lar birbirine bağlı liste gibi bağlanır ve yalnız hata ayıklamada çağrı zincirini görmek için kullanılır. Yerel değişkenler stack pointer azaltılarak açılır; 32 bit mimaride azaltma 4'ün katına hizalanır (örneğin iki `char` için 2 bayt gerekse de hizalama yapılır). Fonksiyondan çıkınca yerel değişkenler silinmez, yalnızca onlara erişim için referans noktası kaybolur.

- Buffer overflow örneği: web sunucusundaki `func(char *str)` gelen argümanı `char buf[128]` tamponuna `strcpy` ile kopyalayıp başka bir fonksiyona verir. `strcpy` yalnız sıfır baytında durur ve hedef tamponun boyutunu bilmez. Girdi 136 bayt olunca tamponun 128 baytını doldurur, kalan 8 bayt önce SFP'yi sonra dönüş adresini ezer. Fonksiyon döndüğünde, saldırganın yazdığı adrese gidilir. Saldırgan girdiyi daha da uzatıp dönüş adresinin arkasına kendi kodunu (shellcode; örneğin Aleph One'ın `exec("/bin/sh")` ile shell açan kodu) ekler ve dönüş adresini bu koda yöneltir.

- NOP slide: 32 bit işlemciler komutların 4'e hizalı adreste olmasını bekler. Tek baytlık NOP komutu her adreste başlayabildiği için shellcode'un önüne uzun bir NOP dizisi konur; atlama bu dizinin herhangi bir yerine düşerse işlemci NOP'lar üzerinden kayarak shellcode'a ulaşır. Hoca bunu kaydırağa benzetti.

- Heap tarafında C++ nesneleri heap'te oluşturulur ve metot çağrıları vtable denen function pointer tablosu üzerinden yapılır. Heap'teki bir tampon taşarsa yanındaki vtable ezilir. Tarayıcı örneğinde kötü niyetli site, JavaScript ile heap overflow yapar. Shellcode'un heap'te nerede olduğu bilinmediği için heap'in tamamı NOP slide + shellcode parçalarıyla doldurulur (heap spraying) ve vtable işaretçisi bu alanın neredeyse her yerine yöneltilebilir. Kullanıcı yalnızca tarayıcının bir an yavaşladığını görür. Savunma olarak tarayıcılar JavaScript dizgilerini ayrı bir heap'te tutar; ayrıca sayfalar arasına yazılamayan sayfalar konarak sayfadan sayfaya taşma engellenir.

- Integer overflow: tam sayılar sınırlı bitle ifade edildiğinden sınır aşılınca modüler aritmetik nedeniyle başa dönülür. `func(buf1, buf2, len1, len2)` örneğinde `if (len1 + len2 > 256) return -1;` kontrolü `len1 = 0x80`, `len2 = 0xffffff80` için toplam 0 olduğundan atlatılır ve ikinci `memcpy` heap'i taşırır (ekrandan, 01:30:00). Doğru kontrol her uzunluğu tek tek ve toplamı ayrıca sınırlamaktır.

- Format string: `fprintf(stderr, user)` biçiminde kullanıcı girdisi format dizgisi olarak verilirse `%s` gibi belirteçler stack'ten argüman varmış gibi değer okur; erişilemez adreste program çöker (DoS), erişilebilirse bellek içeriği sızar. `%n` ise o ana kadar yazılan karakter sayısını belleğe yazar; bununla tek bayt değiştirilerek yapılmış saldırılar bile vardır. Bütün `printf` ailesi ve `syslog`, `err`, `warn` gibi loglama fonksiyonları bu açıdan risklidir (ekrandan, 01:35:00).

- Use after free: IE11 CVE-2014-0282 örneğinde form içindeki `c1` alanının `onpropertychange` olayına bağlanan `changer()` fonksiyonu formun `innerHTML`'ini boşaltıp çöp toplayıcıyı çağırır. `form.reset()` önce `c1`'i sıfırlar, bu `changer()`'ı tetikler ve `c2` serbest kalır; ardından `c2`'nin reset metodu çağrılır. Saldırgan serbest kalan yere vtable boyutunda bir string nesnesi yerleştirip işaretçiyi shellcode'a yöneltirse bu çağrı shellcode'u çalıştırır (ekrandan, 01:40:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
