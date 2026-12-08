# Ders 5 Lab Genişletilmiş Notu: Stack Tabanlı Buffer Overflow Uygulaması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kontrolü ele geçirme saldırılarına giriş
- 2. Buffer overflow saldırısı ve gereken bilgiler
- 3. Bellek düzeni ve stack frame
- 4. Return adresini ezme ve NOP sled
- 5. Güvenlik açığı bulunan C fonksiyonları
- 6. Test ortamının hazırlanması
- 7. Örnek 1: Buffer overflow ile başka bir değişkeni değiştirmek
- 8. Örnek 2: Buffer overflow ile exec sistem çağrısını kullanarak shell açmak
- 9. Buffer overflow'a karşı önlemler
- 10. Ortam ve kaynaklar üzerine sorular

## 1. Kontrolü ele geçirme saldırılarına giriş

Bu uygulama oturumu, teorik derste görülen buffer overflow saldırılarının kısa bir tekrarı ve iki canlı örnekten oluşur. Buffer overflow, **kontrolü ele geçirme saldırıları** ailesindendir. Slayta göre saldırganın amacı hedef makinenin, örneğin bir web sunucusunun, kontrolünü ele geçirmektir. Bunu hedef makinedeki uygulamanın akışını kontrol ederek ve ardışık kod çalıştırarak yapar. Ailenin örnekleri buffer overflow saldırıları, integer overflow saldırıları ve format string zafiyetleridir (ekrandan, 00:10:00).

Saldırgan bunun için hedefte çalışan bir servisi (web sunucusu, e-posta sunucusu gibi) kullanır. Derste verilen günlük hayat örneği e-posta ekleridir. Tuhaf adlı kişilerden gelen, ilk bakışta masum bir PDF gibi görünen bir ek, normal karakterlerin arasına gizlenmiş bir shell kodu, yani shell açan bir sistem çağrısı taşıyabilir. Ek açıldığında saldırgan sistemi ele geçirmeye çalışır. Bilinmeyen ekleri açmaktan çekinmemizin nedeni budur.

### 1.1 Integer overflow hatırlatması

Her tamsayı türünün bellekte sabit bir boyutu vardır: `int` 4 bayt, `short` 2 bayt, `char` 1 bayt. Bir değişkene sığmayacak büyüklükte bir değer konursa değişkende taşmış bir değer kalır. Örneğin iki `int` toplanırken taşma olursa toplamın yerine taşmış değer tutulur. Saldırganlar bu basit özelliği kontrol bloklarını (örneğin bir sınır denetimini) aşmak ve bellekte erişilmemesi gereken adreslere ulaşmak için kullanır.

### 1.2 Format string zafiyeti hatırlatması

Geliştirici esnek bir program yazmak isteyip `printf` ya da `scanf` gibi bir fonksiyonun format dizgisini kendisi sabitlemez, kullanıcıya bırakır. Kötü niyetli kullanıcı beklenen dizgi yerine çok farklı, büyük, içinde program kodu bulunan bir girdi verir. Böylece erişmemesi gereken adreslerin içeriğini okuyabilir ya da o adreslere bilgi yazdırabilir.

## 2. Buffer overflow saldırısı ve gereken bilgiler

Bellek belirli bölümlere ayrılmıştır. Saldırgan bir alanı taşırarak erişmemesi gereken bölümlerin üzerine yazar, programın akışını bozar ve kendi çalıştırmak istediği kodu çalıştırarak bilgisayarı ele geçirmeye çalışır.

Saldırılar yaygın olarak C/C++ programlarındaki hatalar üzerinden yapılır. Bunun nedeni başka dillerde yapılamaması değildir: işletim sistemleri ve kütüphaneler büyük ölçüde C/C++ ile yazılır. Slaytta ilk büyük açık olarak **1988 Internet Worm** (fingerd) anılır. Yanındaki grafik (kaynak: web.nvd.nist.gov) 1997'den 2015'e buffer overflow açıklarının yıllık sayısını gösterir; sayılar 2000'lerin başında çok düşükken 2007 civarında 500'e yaklaşır ve 2015'te yaklaşık 1000'e çıkar (ekrandan, 00:15:00).

**Soru:** Buffer overflow'un C kütüphane fonksiyonları dışında bir kaynağı var mı? **Cevap:** C, pointer'lar üzerinden belleğe doğrudan erişime izin verdiği için en çok kullanılan dildir. Belleğe erişilebilen daha alt seviye dillerde de buffer overflow yapılabilir, ama genelde C/C++ programlarında görülür.

### 2.1 Saldırı için gerekenler

Slayta göre saldırganın bilmesi gerekenler şunlardır (ekrandan, 00:15:00):

- **C fonksiyonları, stack ve heap bellek bilgisi.** `strcpy`, `printf`, `scanf` gibi fonksiyonların "zafiyetli" olduğu söylenir. Aslında bunlar geliştiriciye sunulmuş fonksiyonlardır; geliştirici kontrol bloklarını doğru yazarsa açık kalmaz. Saldırı bellek üzerinde yapıldığı için stack ve heap bilinmeden yapılamaz.
- **Sistem çağrılarının nasıl yapıldığı (`exec()`).** Bir sistemi ele geçirmenin özü shell'e erişmektir; bunun için en önemli sistem çağrısı `exec`'tir.
- **Hedefin işlemci mimarisi ve işletim sistemi.** Bir sisteme saldırabilen biri diğerine de uyarlayabilir; dönüşümler basittir, arka planı bilmek yeter. Yine de küçük farklar önemlidir: little endian / big endian (x86 / Motorola) ve stack frame yapısı (Unix / Windows).

Uygulamadaki ortam: x86 i686 işlemci mimarisi, güvenlik önlemleri kapatılmış Ubuntu 16.04 (Linux kernel 4.15.0-45) ve gcc 5.4.0 derleyicisi. Kodları denemek isteyenlerin de 32 bit Ubuntu 16.04 kullanması önerildi; stack frame yapısı 32 bit olacaktır.

## 3. Bellek düzeni ve stack frame

### 3.1 Linux süreç bellek düzeni

Slayttaki "Linux Process Memory Layout" yüksek adresten alçak adrese şöyledir (ekrandan, 00:20:00):

| Bölge | Sınır / işaret |
|---|---|
| user stack | üstü `0xC0000000`, tepesi `%esp`; aşağı doğru büyür |
| boş alan | stack ile paylaşılan kütüphaneler arası |
| shared libraries | `0x40000000` civarı; yukarı doğru büyür |
| boş alan | |
| run time heap | üst sınırı `brk`; yukarı doğru büyür |
| exec dosyasından yüklenen bölümler | `0x08048000`'den başlar |
| unused | `0` adresine kadar |

Bilmemiz gereken en önemli bölgeler stack ve heap'tir. Stack'te fonksiyon argümanları (parametreler) ve yerel değişkenler tutulur. Stack derleyicinin yönettiği kısımdır; düzeni derleme aşamasında belirlenir. Heap ise geliştiricinin yönettiği, boyutu önceden bilinmeyen değişkenler için çalışma anında `malloc` ile ayrılan ve `free` ile serbest bırakılan dinamik bellektir.

Stack son giren ilk çıkar (LIFO) mantığıyla çalışır ve yüksek adreslerden düşük adreslere doğru büyür: `push` ile eleman eklenince adres değeri düşer, `pop` ile çıkarılınca yükselir. Heap ve paylaşılan kütüphaneler ters yönde, büyük adreslere doğru büyür. Bu bölümlerin birbirinin üzerine geçmemesi gerekir. Buffer overflow'un kritik noktası burasıdır: saldırgan birbirinin üzerine geçmemesi gereken bölümleri ezmeye çalışır.

### 3.2 Stack frame

Slayttaki stack frame yukarıdan (high) aşağıya (low) şu alanlardan oluşur: arguments, return address, stack frame pointer, exception handlers, local variables, callee saved registers. SP en alttadır ve stack aşağı doğru büyür (ekrandan, 00:20:00).

- **Arguments:** çağrılan fonksiyonun parametreleri; değer ya da referans olabilir.
- **Return address:** şu anki fonksiyon bitince dönülecek adres. Bu, ikinci kritik noktadır: saldırgan kendi programını çalıştırmak için o programın adresini return address'e yazmak zorundadır. Buffer overflow'u bunun için oluşturur.
- **Stack frame pointer:** bir önceki frame'in pointer'ını tutar. Debug sırasında bu fonksiyonu hangi fonksiyonun çağırdığını bulmaya yarar.
- **Local variables:** fonksiyon içinde tanımlanan yerel değişkenler.

Stack boşken stack pointer ile base pointer aynı yerden başlar. Base pointer stack'in başlangıcını tutmaya devam eder; stack pointer eleman eklendikçe aşağıya, düşük adrese doğru ilerler.

**Soru:** Buradaki stack frame pointer, base pointer mı? **Cevap:** Evet, ikisi de frame'in başlangıç noktasını gösterir. Biri `EBP` (base pointer), diğeri `ESP` (stack pointer) diye geçer. `ESP` `push` ile aşağıya, `pop` ile yukarıya hareket eder; `EBP` her zaman frame'in başını gösterir ve sabittir.

## 4. Return adresini ezme ve NOP sled

### 4.1 136 baytlık girdi örneği

Derste görülen basit örnek hatırlatıldı: bir web sunucusunda birkaç satırlık bir fonksiyon dışarıdan bir `str` parametresi alır, `buf` adlı 128 baytlık karakter dizisi tanımlar ve parametreyi hiçbir kontrol yapmadan `buf`'a kopyalar. Stack frame'de argüman olarak `str`, yerel değişken olarak `buf` bulunur.

Kullanıcı 136 baytlık bir değer girerse ne olur? 32 bit sistemde hesap şöyledir:

- Verilen: `buf` 128 bayt; stack frame pointer bir adres olduğu için 4 bayt; return address 4 bayt.
- İşlem: ilk 128 bayt `buf`'ı doldurur, sonraki 4 bayt stack frame pointer'ın, son 4 bayt return address'in üzerine yazılır.
- Sonuç: $128 + 4 + 4 = 136$ bayt. Fonksiyonun dönmesi gereken asıl return address değişmiş, saldırganın çalıştırmak istediği kodun adresi olmuştur.

### 4.2 NOP sled

Return address değiştirildikten sonra saldırganın programının, örneğin shell çalıştıran bir sistem çağrısının, çalışması gerekir. Sorun, bu kodun tam adresinin tahmin edilememesidir; return address'in gösterdiği yerde başka komutlar olabilir. Çözüm **NOP** (no operation) komutudur: tek baytlık, hiçbir etkisi olmayan, yalnız bir sonrakine geçen bir komut. Saldırgan kodunun önüne art arda NOP'lar yerleştirir. Bunlar bir boru hattı gibi NOP, NOP, NOP diye çalışarak akışı saldırganın koduna kadar taşır; ardından kod çalışır ve saldırgan shell'e ulaşır.

## 5. Güvenlik açığı bulunan C fonksiyonları

Slayttaki liste (ekrandan, 00:25:00):

- `strcpy(char *dest, const char *src)`
- `strcat(char *dest, const char *src)`
- `gets(char *s)`
- `scanf(const char *format, ...)`

> **Hocanın vurgusu:** Bu fonksiyonlara "güvenlik açıklı" denir ama kullanmamak diye bir durum yoktur. Geliştirici kontrol bloklarını düzgün kullanırsa bu açıkların önüne geçebilir.

`strcpy`'nin boyut belirlenen karşılığı `strncpy`'dir. `gets` yerine `fgets` kullanılabilir: önce boyut belirlenerek bütün satır `fgets` ile okunur, sonra satır ayrıştırılarak (parsing) string ve integer değerler farklı değişkenlere atanır. <!-- BELİRSİZ: altyazıda ayrıştırma için "scnf" geçiyor; büyük olasılıkla sscanf kastedildi -->

## 6. Test ortamının hazırlanması

Uygulamada iki örnek yapıldı. Küçük bir menü programında **admin** ve **user** olmak üzere iki kullanıcı tipi vardır. Birinci örnekte admin parolası bilinmeden admin menüsü açılır (basit bir parola kırma gibi). İkinci örnekte dışarıdan dosya olarak okunan bir girdiyle shell çalıştırılır.

Kodları denemek için VirtualBox'a 32 bit Ubuntu kurulması ve şu ayarların yapılması gerekir (readme dosyası, ekrandan, 00:40:00):

```text
## os ayarlari ##
sudo sysctl -w kernel.randomize_va_space=0

## compile ##
gcc -o program -z execstack -fno-stack-protector program.c

## programi calistirma ##
./program

ikinci ornekte root olarak calistirmak gerekli.
sudo ./program
```

- **Randomization kapatılır.** Saldırgan kendi kodunun adresini tahmin etmek zorundadır. Randomization açıkken sistem bunu engellemek için belleği rastgeleleştirir; tahmin edilen adresin çalışması için kapatılır.
- **Stack protector kapatılır** (`-fno-stack-protector`), derleme sırasında.
- **Stack çalıştırılabilir yapılır** (`-z execstack`). Stack'e yerleştirilen kodun çalışması için gereklidir.

Derleme sırasında gcc, kodda `gets` kullanıldığı için `gets`'in tehlikeli olduğuna dair uyarı verdi.

Menü programında dört seçenek vardır; `list` kullanıcının ya da admin'in klasöründeki metin dosyalarını listeler, `read` küçük bir fonksiyonla bir dosyayı okur. Program başlarken `user`, `password` ve `isAdmin` değişkenlerinin adreslerini ekrana yazar.

> **Hocanın vurgusu:** Adreslerin dönüşümü kolaydır, ama küçük bir fark bile (farklı bir VirtualBox sürümü gibi) bellekte bir iki baytlık kaymaya yol açabilir. Adresler bu yüzden ekrana yazdırılır; kendi sisteminizde onlara göre ayarlama yaparsınız.

## 7. Örnek 1: Buffer overflow ile başka bir değişkeni değiştirmek

### 7.1 Kod ve stack durumu

Slayttaki soru: "Aşağıdaki kod çalıştırıldığında user ve password bilinmeden, farklı bir değer kullanılarak sisteme giriş yapılabilir mi?" (ekrandan, 00:30:00). Kod (koddaki parola literali bu notta gizlendi; slaytta kodun sonu görünmüyordu):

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

`isAdmin` bir bayrak gibi düşünülebilir. Kullanıcı adı ve parola doğruysa 1 olur; `isAdmin` sıfırdan farklıysa admin menüsü açılır.

Slayttaki stack durumu, yukarıdan aşağıya:

| Alan | Not |
|---|---|
| arguments | |
| return address | |
| stack frame pointer | |
| `isAdmin` (4 bayt int) | `%ebp` hemen altı |
| `password[19]` ... `password[0]` | 20 baytlık char dizisi |
| `user[19]` ... `user[0]` | 20 baytlık char dizisi, `%esp` yanında |

İlk tanımlanan `isAdmin` ilk yerleştirilir, sonra `password` ve `user` gelir. Dizinin içinde yazma yüksek adrese doğru ilerlediğinden `isAdmin`'den sonra tanımlanan herhangi bir yerel dizi taşırılarak `isAdmin` ezilebilir.

### 7.2 Derste çözüm

Derste soru sorulduğunda bir öğrenci `isAdmin` değişkenini bir yapmak gerektiğini, bir diğeri 40 baytlık bir ezme yapılacağını söyledi. Çözüm iki yoldan yapılır:

- **`user` üzerinden:** `isAdmin`'e ulaşmak için `user`'ın 20 baytı ve `password`'ün 20 baytı doldurulur, yani 40 bayt; 41. karakter `isAdmin`'e yazılır.
- **`password` üzerinden:** 20 bayt `password`'ü doldurur; 21. bayt `isAdmin`'e taşar.

Doğru boyutta yanlış bir parola girilirse program "incorrect username or password" uyarısı verir. 21 karakter girilirse 20'si `password`'ü doldurur, 1 bayt `isAdmin`'e taşar ve son karakter sıfırdan farklı olduğu için admin menüsü açılır.

Slaytta kullanıcı adı yoluyla yapılan giriş şöyle gösterilir (ekrandan, 00:35:00): kullanıcı adı `1234567890123456789012345678901234567890` + `1` (41 karakter), parola `a`. Program `ADMIN MENU` yazar. Stack durumu: `user[0] = '1'`, `user[1] = '2'`, ..., `user[18] = '9'`, `user[19] = '0'`; `password[0] = 'a'`, `password[1] = '\0'`, ..., `password[18] = '9'`, `password[19] = '0'`; `isAdmin = 49`, yani $0 \cdot 256^3 + 0 \cdot 256^2 + 0 \cdot 256^1 + 49 \cdot 256^0$.

Parola sonradan `a` olarak okunduğunda yalnız `password[0]` ve `password[1]` (sonlandırıcı) yeniden yazılır; `isAdmin`'e dokunulmaz ve 49 olarak kalır.

### 7.3 Neden 49?

Derste "49 nereden geldi?" diye soruldu. Cevap ASCII tablosudur: son girilen karakter `'1'`'dir ve ASCII değeri 49'dur. x86 little endian olduğu için bu bayt `isAdmin`'in en düşük baytına düşer, diğer baytlar 0 kalır.

> **Hocanın vurgusu:** Buffer overflow yapmak isteyen biri, ister shell açmak ister bir değişkenin değerini değiştirmek istesin, program bilgisinin yanında ASCII tablosunu da bilmelidir. Yazılan her onaltılık kod parçasının ne anlama geldiğini, NOP sled'in nasıl ekleneceğini, shell komutunu çalıştıracak baytların hangi karakterlerle sağlanacağını bilmek gerekir.

### 7.4 Neden yalnız bir bayt fazla?

Değişkenlerin boyutu kadar doldurup bir bayt fazla girilir. `isAdmin` 4 baytlıktır; birden fazla karakter taşırılırsa o baytlar da hesaba girer ve saldırgan tahmin etmediği başka bölümleri de etkileyebilir. Saldırgan bu riski almak istemez; yalnız `isAdmin`'i sıfırdan farklı yapacak kadar yazar ki `if (isAdmin)` koşulu sağlansın.

### 7.5 Heap'te tanımlansaydı?

**Soru (derste soruldu):** Bu değişkenler `malloc` ile, pointer tanımlanarak oluşturulsaydı aynı saldırı mümkün olur muydu? Bir öğrenci heap alanına NOP ekleyerek yapılabileceğini düşündü. **Cevap:** Hayır. Heap alanı belleğin öbür tarafında kalır ve stack frame içinde değildir; bu saldırı stack üzerinden yapılamaz. Stack üzerinden yapılacak bu saldırı için değişkenlerin, örnekteki gibi `main`'in başında tanımlanarak derleme anında stack'e yerleşmiş olması gerekir. Sonradan `malloc` ile ayrılan değişkenler heap'tedir. Bu yüzden mevcut durumda `isAdmin` ancak `password` ve `user` kullanılarak ezilebilir.

### 7.6 Canlı demo

Sanal makinede önce randomization kapatıldı, program `-z execstack -fno-stack-protector` ile derlendi ve çalıştırıldı. Yanlış bilgilerle "incorrect" yanıtı alındı, doğru bilgilerle admin menüsüne girildi. Ardından 21 karakterlik parola ve 41 karakterlik kullanıcı adı denendi; kullanıcı adı yolunda parolaya ne girildiği önemsizdir, çünkü üzerine yazılmıştır. Her iki denemede de admin menüsüne girildi.

## 8. Örnek 2: Buffer overflow ile exec sistem çağrısını kullanarak shell açmak

### 8.1 Senaryo

`user-1` klasöründe iki metin dosyası vardır (`a.txt`, `b.txt`). `read` komutunun çağırdığı fonksiyon dosyayı satır satır okur ve her satırdaki noktalı virgülle ayrılmış sayıları toplayıp sonucu yazar. Normal dosya okunduğunda toplamlar ekrana gelir (ekranda `3333`, `13332` gibi sonuçlar görülür, ekrandan, 00:45:00).

İkinci dosya ilk bakışta anlamsızdır; editörde Çince karakterler gibi görünür. Bu, editörün baytları kendi kodlamasıyla yorumlamasından kaynaklanır; Notepad++ gibi başka bir editörde soru işaretleri ya da başka karakterler görülebilir. Aslında içerik bayt bayt yazılmış onaltılık koddur ve içinde NOP'lar ile `exec` sistem çağrısı yapan shell kodu bulunur. Saldırganın girdisi budur.

### 8.2 Zararlı dosyanın yapısı

Slayttaki `b.txt`'nin onaltılık çıktısı ve açıklamaları (ekrandan, 00:50:00):

```text
3b31 3b32 4141 4141 4141 4141 4141 4242
4242 4242 4242 4242 4343 4343 4343 4343
4343 4444 4444 4444 4444 4444 4545 4545
4545 4545 4545 3231 3433 3635 3837 3039   <- buf[40] ve return adresine kadar olan değişkenler
f0d0 bfff                                  <- return address
          9090 9090 9090 9090 9090 9090    <- 0x90 = nop instruction
...
9090 9090 9090 9090 c031 6850 2f2f 6873
2f68 6962 896e 50e3 8953 99e1 0bb0 80cd   <- shell kodu
9000 9090 9090 9090 9090 9090 9090 9090
```

Dosyanın metin olarak başı `1;2;AAAAAAAAAABBBBBBBBBBCCCCCCCCCCDDDDDDDDDDEEEEEEEEEE1234567890` şeklindedir; ardından ikili baytlar gelir ve aralarında `/shh/bin` benzeri okunabilir parçalar görünür.

Çözümleme (ara adım eklendi):

- Çıktı 16 bitlik sözcükler halindedir ve her sözcükte baytlar ters görünür: `3b31` bellekte `31 3b`, yani `"1;"` demektir.
- Dolgu: `1;2;` (4 bayt) + A, B, C, D, E harflerinden 10'ar tane (50 bayt) + `1234567890` (10 bayt) = 64 bayt. Slayt bu bölümü "buf[40] ve return adresine kadar olan değişkenler" diye işaretler.
- Return address: `f0d0 bfff` sözcükleri bellekte `d0 f0 ff bf` baytlarıdır; little endian okununca `0xbffff0d0`.
- NOP'lar: `9090` sözcükleri, yani `0x90` baytları.
- Shell kodu: `c031 6850 2f2f 6873 2f68 6962 896e 50e3 8953 99e1 0bb0 80cd` sözcükleri bayt olarak `31 c0 50 68 2f 2f 73 68 68 2f 62 69 6e 89 e3 50 53 89 e1 99 b0 0b cd 80` olur. İçinde `//sh` ve `/bin` dizgileri görülür.

Slayttaki C karşılığı:

```c
char *name[2];
name[0] = "/bin/sh";
name[1] = NULL;
execve(name[0], name, NULL);
```

> **Ek bilgi (derste anlatılmadı):** Bu 24 baytlık dizi klasik 32 bit Linux shell kodudur: `eax` sıfırlanır, `"//sh"` ve `"/bin"` stack'e itilir, `ebx` dizgiyi, `ecx` argüman dizisini gösterir, `al = 0x0b` (`execve` sistem çağrısı numarası) yapılıp `int 0x80` ile çekirdek çağrılır. Çift eğik çizgi, dizgiyi 4 baytın katına tamamlamak için kullanılır.

Slayttaki diyagram stack'in önce ve sonrasını karşılaştırır. Önce: return address `0x080xxxxx`, stack frame pointer, değişkenler, argümanlar, sonra okuma fonksiyonunun frame'i (return address `0x080xxxxx`, stack frame pointer, diğer değişkenler, `buf[19]` ... `buf[0]` (40 baytlık char dizisi), diğer değişkenler). Sonra: `buf` ve üstündeki değişkenler rastgele değerlerle dolmuş, return address `0xbffffxxx` olmuş; onun üstünde `nop, nop, ...` ve `exec("/bin/sh")` yer alır; return address okla bu NOP bölgesini gösterir.

Derste özetle şöyle anlatıldı: `buf` doldurulur, ardından return address ezilir, sonra NOP'lar bir boru hattı gibi arka arkaya eklenerek `exec` sistem çağrısının çalışması sağlanır. Return address'in NOP dizisinin herhangi bir noktasını göstermesi yeterlidir; ilk çalıştırmada ekrana yazılan adreslerden return address'i hesaplamak gerekir.

### 8.3 Canlı demo ve adres kayması

Program önce normal kullanıcıyla çalıştırıldı; `user-1` olarak giriş yapıldı, `list` ile `a.txt` ve `b.txt` görüldü, normal dosya okunup toplamlar yazıldı. Zararlı dosya okunduğunda ise "Parçalama arızası (çekirdek döküldü)", yani segmentation fault alındı (ekrandan, 00:45:00).

Nedeni, payload'daki adresin program `sudo` ile, root olarak çalıştırılırken ayarlanmış olmasıdır. Root olarak çalıştırmakla normal çalıştırmak arasında bellekte küçük bir fark vardır. Derleme ve çalıştırma sırasında verilen parametreler de programdaki adresleri değiştirebilir. Program `sudo ./program` ile tekrar çalıştırıldı; ekrana üç adres yazıldı (`0xbffff73c 0xbffff728 0xbffff714`), aynı dosya okununca `#` istemi geldi ve `pwd`, `ls` komutları çalıştı. Artık root shell elde edilmiştir.

> **Hocanın vurgusu:** Adres hesabını doğru yapmak overflow saldırısı yapan için çok önemlidir. Adresler doğru hesaplanmazsa sürekli segmentation fault alınır. Program ilk çalışırken üç adresin ekrana yazılmasının nedeni budur.

> **Ek bilgi (derste anlatılmadı):** Linux'ta stack'in en üstüne ortam değişkenleri ve program argümanları yerleşir. `sudo` ile çalıştırınca ortam değişkenleri değiştiği için stack adresleri büyük olasılıkla birkaç bayt ile birkaç yüz bayt arasında kayar; bu da sabit yazılmış bir return address'i geçersiz kılabilir.

Shell elde edildikten sonra işletim sisteminin izin verdiği her şey yapılabilir: herhangi bir klasöre erişilebilir, dosyalar silinebilir (örneğin `rm -rf` ile). Bunun bir üst sürümü doğrudan uzak bağlantı (remote connection) açmaktır.

### 8.4 Sorular

**Soru:** Stack'i executable yapmak yalnız bu örnek için mi gerekti? **Cevap:** Hem evet hem hayır. Stack'teki herhangi bir komutun çalışabilmesi için gereklidir. Kullanılan Ubuntu 16.04'te buffer overflow'a karşı doğal savunmalar vardır ve hepsinin kapatılması gerekir; bu ilk örnek için de geçerlidir. Executable stack yapılmazsa buradaki hiçbir komut çalışmaz.

**Soru:** NOP'ları neyi atlamak için kullanıyoruz? **Cevap:** Return address'e kendi adresinizi yazdınız ve oraya atladınız, ama atladığınız yerde başka komutlar olabilir; kendi kodunuzun derlenince tam olarak nerede olacağını bilmezsiniz. Örneğin `0xbffxxx` gibi bir adres doğrudan `exec /bin/sh` kodunu göstermez, NOP'lardan herhangi birini gösterebilir. Bunu garantilemek için bol bol NOP eklenir ve en üste `exec /bin/sh` konur; adres NOP bölgesinin herhangi bir yerine düşerse NOP'lar çalışarak akışı asıl koda getirir. Ardından shell açılır.

> **Ders sonrası not:** Derste shell'den `exit` ile çıkılınca programın return address üzerinden yukarı doğru dönüp sonlandığı söylendi. `execve` başarılı olursa sürecin görüntüsü `/bin/sh` ile büyük olasılıkla tamamen değiştirilir; shell'den çıkıldığında süreç sona erer, eski programa geri dönülmez.

> **Ders sonrası not:** Derste NOP'ların "CPU cycle tüketen komutlar olmadığı" söylendi. NOP da her biri bir komut olarak çalışır, ama çok kısa sürdüğü için bu gecikme önemsizdir.

Bol NOP konur, ama çok fazla konursa program çöker: stack frame aşılmamalı, yukarı çıkılıp bir sonraki return address'e varılmamalıdır. NOP'ların toplam boyutu stack segmentinin en büyük boyutundan kesinlikle küçük olmalıdır; aksi halde bir sonraki fonksiyonun return address'ine gidilir ve akış yakalanamaz.

**Soru:** Kendi fonksiyonumuzun adresini bulabiliyorsak NOP neden gerekli? **Cevap:** NOP işi kolaylaştıran bir hiledir, yüzde yüz gerekli değildir. Çok uğraşılırsa adres tam bulunur, ama NOP sled bunu çok kolaylaştırır. Bu işin büyük kısmı deneme yanılmadır, ama iş şansa bırakılmaz: karşıdaki bilgisayarın mimarisi, bitleri tahmin edilmeye çalışılır. NOP eklemenin nedeni de olabildiğince garantili biçimde istenen komutu çalıştırmaktır. Return address kaçırılırsa akış başka bir adrese gider; return address'in tam olarak istenen bölgeye yazılması gerekir.

## 9. Buffer overflow'a karşı önlemler

Uygulamada kapatılan şeyler, aslında açık kalması gereken savunmalardır: randomization kapatılmamalı, stack non-executable olmalı ve stack protector kapatılmamalıdır. Dersin başında gösterilen istatistik, bu saldırının günümüze kadar geldiğini gösterir; geliştiricilerin buna daha çok dikkat etmesi gerekir (örneğin `strcpy` yerine `strncpy`). İşletim sistemleri de koruma yöntemleri sunar:

- **ASLR (address space layout randomization):** çekirdeğin bellek adreslerini rastgeleleştirmesi.
- **Non-executable stack (noexec stack):** stack'in çalıştırılabilir olma özelliği kaldırılır.
- **Stack guard:** derste görülen **canary** değerlerini yerleştirir. Programın kendi değişkenleri arasına özel değerler konur; çalışma sırasında bunların ezilip ezilmediği kontrol edilir. Ezilmişse kötü niyetli bir buffer overflow olduğu anlaşılır ve program kapatılır.

Modern işletim sistemleri bu üçünü birlikte kullanır. Kendi Ubuntu'nuzu kurduğunuzda deney için üçünü birden kapatmanız gerekir. Yalnız non-executable stack'i kapatmak belki yetebilir, ama modern sistemlerin üçünü birlikte kullandığı akılda tutulmalıdır.

Önlemler açılarak tekrar denendi (ekrandan, 00:55:00): `sudo sysctl -w kernel.randomize_va_space=1` ile randomization açıldı, program ek parametre olmadan `gcc program.c` ile derlendi (gcc yine `gets` için uyarı verdi, çıktı dosyası adı verilmediği için `a.out` oluştu). Kullanıcı adı `admin`, parola 21 karakter (`123456789012345678901`) girildiğinde program "incorrect username or password" dedi. Yani buffer overflow yapmak isteyen biri bu ayarları kapatmak zorundadır.

> **Ek bilgi (derste anlatılmadı):** gcc'nin stack koruyucusu açıkken char dizileri büyük olasılıkla diğer yerel değişkenlerin üstüne, canary'nin hemen altına yerleştirilir. Bu durumda diziden taşan bayt artık `isAdmin` gibi bir değişkene değil canary'ye ulaşır; birinci örneğin bu kez çalışmaması bununla açıklanabilir.

## 10. Ortam ve kaynaklar üzerine sorular

**Soru:** Sanal makineye ne kadar kaynak verildi? **Cevap:** Çok yüksek değil; yaklaşık 6-7 GB RAM, işlemci ortak paylaşılıyor. Programlar megabayt boyutunda küçük programlardır; standart 32 bit Ubuntu yeterlidir, ek kütüphane kurmaya gerek yoktur, yalnız özellikler kapatılır.

**Soru:** 32 bit zorunlu mu? **Cevap:** Hayır; 32 bit yalnız hesabı kolaylaştırmak için seçildi. 64 bit'te boyutlar değişir, stack'teki yuvaların genişliği artar ve hesap zorlaşır.

> **Ders sonrası not:** Derste 64 bit'te "integer boyutlarının değiştiği" söylendi. Linux x86-64'te `int` büyük olasılıkla yine 4 bayttır; değişen, adreslerin ve pointer'ların 8 bayta çıkması ve stack'teki yuvaların 8 bayt genişliğinde olmasıdır.

**Soru:** Heap üzerinden yapılan saldırılar gibi derste görülen diğer saldırıların uygulamasını bulabileceğimiz bir kaynak var mı? **Cevap:** Heap üzerinden yapılan buffer overflow saldırıları da vardır, ama bu uygulamada yalnız stack üzerinden yapılan saldırı gösterildi. Doğrudan önerilebilecek tek bir kaynak yok; Red Hat'in eğitimlerine ve Kali Linux forumlarına bakılabilir. Kali, siber güvenlik üzerine çalışan kişilerce geliştirilen ve topluluğunca desteklenen bir işletim sistemidir; sonraki uygulamalarda kullanılacak saldırı araçları ve kütüphaneleri hazır gelir. Bu alana ilgi duyanlara Kali ile başlamaları önerildi.

Sonraki uygulamalarda, derse paralel olarak SQL injection, cross-site scripting, parola kırma (password cracking) ve ARP poisoning/spoofing konularının bir web uygulaması üzerinde işlenmesi planlandığı söylendi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): Aşağıdaki kod çalıştırıldığında user ve password bilinmeden, farklı bir değer kullanılarak sisteme giriş yapılabilir mi? (Kod ve stack durumu Bölüm 7.1'dedir: `int isAdmin; char password[20]; char user[20];`, iki `scanf("%s", ...)`, `if (isAdmin) admin_menu();`.)

> **Çözüm (derste verildi):** Evet. `scanf("%s")` boyut denetimi yapmaz. Parolaya 21 karakter girilirse 21. karakter, kullanıcı adına 41 karakter girilirse 41. karakter `isAdmin`'in düşük baytına yazılır. Son karakter `'1'` ise `isAdmin = 49` olur, sıfırdan farklı olduğu için admin menüsü açılır (ekrandan, 00:35:00: kullanıcı adı `1234567890` × 4 + `1`, parola `a` → `ADMIN MENU`).

**Soru 2** (derste sözlü, 00:32:04): Parolaya 21 bayt girildi ve son bayt `1` oldu; `isAdmin` neden 49 oldu?

> **Çözüm (derste verildi):** `'1'` karakterinin ASCII değeri 49'dur. Little endian düzende bu bayt `isAdmin`'in en düşük baytıdır: $isAdmin = 0 \cdot 256^3 + 0 \cdot 256^2 + 0 \cdot 256^1 + 49 \cdot 256^0 = 49$.

**Soru 3** (derste sözlü, 00:30:08): Bu değişkenler `malloc` ile pointer olarak tanımlansaydı aynı saldırı mümkün olur muydu?

> **Çözüm (derste verildi):** Hayır. `malloc` ile ayrılan alan heap'tedir, stack frame içinde değildir. Bu saldırı için değişkenlerin derleme anında stack'te tanımlı olması gerekir.

**Soru 4** (derste sözlü, 00:21:01): 32 bit bir sistemde 128 baytlık `buf` yerel dizisine kullanıcı 136 baytlık bir değer girerse ne olur?

> **Çözüm (derste verildi):** 128 bayt `buf`'ı, 4 bayt stack frame pointer'ı, 4 bayt return address'i doldurur ($128 + 4 + 4 = 136$). Fonksiyonun dönüş adresi saldırganın verdiği adres olur.

## Dersin Toparlaması

Bu uygulamada stack tabanlı buffer overflow'un nasıl çalıştığı somut olarak görüldü. Önce kontrolü ele geçirme saldırıları, bellek düzeni ve stack frame hatırlatıldı: stack aşağı doğru büyür, ama bir dizinin içine yazma yukarı doğru ilerler; bu yüzden bir yerel dizi taşırılınca üstündeki değişkenler, frame pointer ve return address ezilir. Birinci örnekte yalnız bir bayt taşırılarak bir bayrak değişkeni değiştirildi ve parola bilinmeden admin menüsüne girildi. İkinci örnekte bir dosyaya yerleştirilen dolgu, yeni return address, NOP sled ve `execve("/bin/sh")` shell kodu ile root shell elde edildi.

Saldırının çalışması için ASLR'nin, stack koruyucusunun ve çalıştırılamaz stack'in kapatılması gerekti; bunlar açıldığında aynı saldırı başarısız oldu. Ana dersler şunlardır: adres hesabı en küçük ortam farkıyla bile değişir; `strcpy`, `gets`, `scanf` gibi fonksiyonlar boyut kontrolüyle ya da `strncpy`, `fgets` gibi karşılıklarıyla kullanılmalıdır; modern sistemler ASLR, non-executable stack ve canary korumasını birlikte kullanır. Sonraki uygulamalarda web uygulaması saldırılarına (SQL injection, XSS) ve ağ saldırılarına geçilmesi planlanmaktadır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
