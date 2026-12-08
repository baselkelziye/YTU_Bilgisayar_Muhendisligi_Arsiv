# Ders 4 Genişletilmiş Notu: İşletim Sistemi Yapıları: Servisler, Sistem Çağrıları, Sistem Programları ve Çekirdek Mimarileri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin kapsamı
- 2. İşletim sistemi servisleri
- 3. Kullanıcı arayüzleri: CLI ve GUI
- 4. Sistem çağrıları ve API'ler
- 5. Sistem çağrısının gerçekleştirilmesi
- 6. Sistem çağrısına parametre aktarma
- 7. Sistem çağrısı tipleri
- 8. Örnek sistemler: MS-DOS ve FreeBSD
- 9. Sistem programları
- 10. İşletim sistemi tasarımı ve gerçekleştirimi
- 11. İşletim sistemi yapıları
- 12. Hata ayıklama ve performans
- 13. Sistem üretimi ve sistem açılışı
- 14. Ders sonu soru: dosya sistemi yalıtımı
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin kapsamı

Ders, iki şubenin birlikte katıldığı ortak bir oturumdur ve iki öğretim üyesi konuları sırayla anlatır. Konu, ders kitabının (Silberschatz, Galvin, Gagne, *Operating System Concepts*, 9. baskı) 2. bölümü "Operating-System Structures"tır (ekrandan, 00:15:00). Hoca "yapı" (structure) kelimesinin burada çok geniş anlamda kullanıldığını belirtti: işletim sistemi zaman içinde belirli kavramları gerçekleştirmek için ihtiyaç duyularak oluşturulmuş donanım yapılarını, veri yapılarını ve kavramları içerir.

Derste sırasıyla işletim sistemi servisleri, kullanıcı ile işletim sistemi arasındaki arayüz, sistem çağrıları ve tipleri, sistem programları, tasarım ve gerçekleştirim, işletim sistemi yapıları (monolitik, katmanlı, mikroçekirdek, modüler), hata ayıklama, sistem üretimi ve açılış ele alındı. Hoca, işletim sisteminin de bir program olduğunu, yazılması, derlenmesi ve bağlanması gerektiğini; ancak diğer programların aksine kendi çalışma ortamını (runtime) kendisinin getirdiğini hatırlattı.

## 2. İşletim sistemi servisleri

### 2.1 Birincil görev

Hocaya göre "işletim sistemi bize hangi servisi sağlar" sorusuna gözü kapalı verilmesi gereken cevap şudur: programların çalıştırılabilmesi için gerekli servislerin ve altyapının sunulması. İşletim sisteminin varlık sebebi budur. Diğer servisler bu amaca hizmet eden farklı kategorilerdir.

### 2.2 Kullanıcıya yönelik servisler

Slayttaki ilk grup kullanıcıya yardımcı olan servislerdir (ekrandan, 00:15:00):

- **Kullanıcı arayüzü (User Interface, UI):** Hangi programın çalıştırılacağını işletim sistemine söyleyebilmek için gereklidir. Komut satırı (CLI), grafik arayüz (GUI) ve batch türleri vardır. Hoca, geçen hafta anlatılan delikli kartların operatöre teslim edildiği batch kullanımın da bir arayüz olduğunu hatırlattı.
- **Program çalıştırma (Program execution):** Programın belleğe yüklenmesi, onu izleyecek veri yapılarının kurulması, komutlarının işlemcide çalıştırılması ve programın normal mi yoksa hatalı mı sonlandığı bilgisinin geri döndürülmesi.
- **G/Ç işlemleri (I/O operations):** Dosyadan okuma, dosyaya yazma, ağ üzerinden başka bir programa bilgi aktarma ya da yalnız kullanıcıyla etkileşim.
- **Dosya sistemi işlemleri (File-system manipulation):** İkincil bellek, elektrik kesilse de veriyi saklayan, çoğunlukla blok yapılı, duruma göre rastgele ya da sıralı erişimli bir depolama alanıdır. İşlemleri kolaylaştırmak için bu alanın üzerine bir veri yapısı oturtulur; bu veri yapısına dosya sistemi denir. İşletim sistemi dosya okuma, yazma, oluşturma, silme, arama, içerik listeleme ve bir klasörden diğerine taşıma servislerini sunar.
- **Haberleşme (Communications):** Günümüz uygulamaları tek başına çalışmaz. Süreçler aynı makinede ya da ağ üzerinden farklı makinelerde haberleşir. Slaytta iki model verilir: paylaşılan bellek (shared memory) ve mesajlaşma (message passing).
- **Hata tespiti (Error detection):** İşletim sistemi donanımı en iyi tanıyan programdır. CPU'da, bellekte, G/Ç cihazlarında ya da programın kendisinde (yanlış kodlanmış algoritma, dikkate alınmamış uç değer) oluşan hataları fark edip çalışmayı en az etkileyecek şekilde raporlamalı, mümkünse düzeltmelidir. Bunun yanında hata ayıklama (debugging) olanakları da sunulmalıdır: programı komut komut çalıştırma (assembly derslerinde yapıldığı gibi) ya da bir sistem çağrısına kadar çalıştırıp öncesindeki ve sonrasındaki durumu görme.

### 2.3 Sistemin verimli çalışması için servisler

İkinci grup, kaynak paylaşımı yoluyla sistemin kendisinin verimli çalışmasını sağlar (ekrandan, 00:25:00):

- **Kaynak tahsisi (Resource allocation):** İşletim sistemi bir kontrol programı ve aynı zamanda bir kaynak yöneticisidir. İşlemci, ana bellek, dosya sistemi ve G/Ç cihazlarını süreçlere tahsis edip geri alabilmelidir.
- **Accounting (muhasebe):** Hangi kullanıcının, hangi programın ne kadar CPU, bellek, disk okuma/yazma ve ağ paketi kullandığının hesabını tutmak. Tek kişilik bir dizüstü bilgisayarda anlamsız görünebilir; ama bulut servis sağlayıcısı gibi paylaşımlı ortamlarda hem ücretlendirme hem de kaynakların kullanıcılar arasında adil paylaşımı için gereklidir. Her kullanıcıya garanti bir çalışma alanı vermek için sınırlama da yapılır. UNIX türevlerinde `ulimit` ile bir kullanıcının açabileceği süreç sayısı, bir sürecin açabileceği dosya sayısı gibi sınırlar tanımlanabilir. Diğer öğretim üyesi, bir Windows sunucu sürümünde kaynak sınırlama arayüzü bulunduğu halde arka tarafının gerçekleştirilmediğini, ne ayarlanırsa ayarlansın kaynağı isteyene verdiğini anlattı.
- **Koruma ve güvenlik (Protection and security):** Koruma, birden fazla kullanıcı varsa izin verilmediği sürece kullanıcıların birbirinin dosyalarına ve programlarına erişememesi; aynı anda çalışan iki programın tanımlı ortak bir mekanizma olmadıkça birbirinin belleğine erişememesidir. Korumanın gerçekleşmesi için donanım desteği gerekir, ama donanım tek başına yetmez; işletim sistemi onu doğru kullanmalıdır. Güvenliğin işletim sistemini ilgilendiren üç parçası şunlardır:
  - **Authentication (kimlik doğrulama):** Kullanıcının kim olduğunun belirlenmesi.
  - **Authorization (yetkilendirme):** Kimliği bilinen kullanıcıya neyin izin verilip neyin verilmeyeceğinin belirlenmesi.
  - **Integrity (bütünlük):** Bir dosya en son nasıl bırakıldıysa daha sonra öyle bulunmalı, içeriği değiştirilmemiş ve bozulmamış olmalıdır.

Hoca güvenlik konusunun ayrıntısının bilgi sistemleri güvenliği dersinde işlendiğini, ancak oradaki mekanizmaların çalışabilmesi için işletim sisteminin bunları bir yerde gerçekleştirmesi gerektiğini söyledi.

### 2.4 Soru-cevap: accounting, loglama ve audit

**Soru:** Accounting, Windows'taki kayıt defteri (registry) düzenleme ile ilgili mi?

**Cevap:** Hayır. Accounting; ne kadar CPU ve bellek kullanıldığı, kaç bayt okunup yazıldığı, ağdan kaç bayt gönderilip alındığı, birim zamanda en fazla ne kadar CPU kullanılabileceği, aynı anda kaç dosya açılabileceği gibi bilgilerin tutulması ve sınırlandırılmasıdır; Türkçesi muhasebedir. Yapılan işlemlerin, özellikle olumsuz sonuçların hata ayıklamayı kolaylaştırmak için kaydedilmesi **loglama**dır. Olumsuz olmayan olayların da (şu dosyayı açtı, şuraya yazdı, bunu sildi; hangi saatte, hangi kullanıcı) kaydedilmesine **audit** denir. Registry ise Windows'un kullanıcılarla ve programlarla ilgili parametreleri çalışma sırasında dinamik olarak değiştirebilmeyi sağlayan bir anahtar-değer deposudur (key-value store), çok basit bir veritabanı gibi düşünülebilir; ne accounting ne loglama ne de audit ile ilgisi vardır.

Diğer öğretim üyesi bunu UNIX ile karşılaştırdı: UNIX/Linux'ta bir uygulama parametrelerini ya ortam değişkenlerinden (environment) alır ya da kalıcı olmaları için ev dizininde adı nokta ile başlayan bir klasör açıp ayarlarını oraya yazar. Başa nokta konmasının sebebi `ls` komutunun nokta ile başlayan dosya ve klasörleri varsayılan olarak göstermemesidir. Böylece bir editörün renkleri, yazı tipleri kapatılıp açılsa da korunur. Windows'ta başlangıçta UNIX'teki gibi kullanıcı başına bir ev dizini mantığı olmadığı için bu amaçla ortak bir anahtar-değer deposu kullanılmıştır.

Dersin ilerleyen bölümünde (yaklaşık 01:25:30) hoca, sistem programları slaytında "some systems implement a registry used to store and retrieve configuration information" ifadesini göstererek registry'nin "durum bilgisi" (status information) başlığı altında bir sistem programı olarak sayıldığını, yani bu soruya karşılık gelen yerin orası olduğunu belirtti.

### 2.5 Servislerin genel görünümü

Geçen haftaki şemaya dönülerek şu katmanlar hatırlatıldı: en altta donanım, onun üstünde işletim sistemi ve içinde servisler (program çalıştırma, G/Ç, dosya sistemi, haberleşme, kaynak tahsisi, accounting, hata tespiti, koruma ve güvenlik). İşletim sistemi kutusunun üstünde boydan boya uzanan gri bir kutu vardır: **sistem çağrıları**.

> **Hocanın vurgusu:** Sistem çağrısı katmanının üstünde yer alan her program, ister kullanıcı arayüzü ister sistem ya da kullanıcı programı olsun, işletim sisteminden hizmet almak için sistem çağrısını kullanmak zorundadır; başka yolu yoktur. Sistem çağrılarının üst kısmı user mode, alt kısmı kernel mode'dur. "Bunu bir kenara yazın ve unutmayın."

## 3. Kullanıcı arayüzleri: CLI ve GUI

### 3.1 Komut satırı arayüzü (shell)

Komut satırı arayüzü (command line interface, command interpreter, shell), klavye ile komut girilen, çalıştırılan programların istediği girdilerin verilip çıktılarının görüntülendiği, grafik olmayan metin tabanlı bir yapıdır. "Shell" kabuk demektir; özellikle UNIX ve türevlerinde bu ad kullanılır. Slaytta Bourne shell örneği gösterildi; terminalde `w`, `iostat 5`, `ls`, `pwd` ve `ping 192.168.1.1` komutlarının çıktıları yer alıyordu (ekrandan, 00:35:00).

Çok sayıda shell vardır: sh (standart shell), csh (C shell), ksh, zsh, Bourne shell, bash (Bourne again shell). Hepsi aynı amaca yöneliktir; farklılıklar özellikle **shell programlama** ve ortam değişkenlerinin tutulma biçimindedir. Shell'de işler bir betikle (script) otomatikleştirilebilir: komutlar tek tek verilmeden art arda çalıştırılır, programlardaki gibi `if` ile dallanma, `for` ile döngü, `while` ile koşullu döngü yazılabilir. Bu kendince basit, betik tabanlı bir programlama dilidir. Ortam değişkenleri ise her uygulamanın çalışırken neyi nasıl yapacağını anlaması için ihtiyaç duyduğu değişkenlerdir.

Diğer öğretim üyesi, uygulamada genellikle bash kullanıldığını, süreçler ve süreçler arası haberleşme işlendikten sonra shell üzerinde uygulamalar yapılacağını söyledi; çünkü farklı süreçlerin haberleşmesi en hızlı ve temel yapılarla shell'de görülebilir. Shell komutlarının bir kısmı shell'in kendisinin yaptığı yerleşik (built-in) komutlardır, bir kısmı ise shell tarafından çalıştırılan harici programlardır. Öğrencilerin temel shell komutlarına bakmaları önerildi.

### 3.2 Grafik kullanıcı arayüzü (GUI)

GUI'de masaüstü (desktop) metaforu kullanılır: fare, klavye ve monitör; dosyaları, programları ve eylemleri temsil eden ikonlar; nesneler üzerinde farenin farklı tuşlarıyla tetiklenen eylemler (bilgi verme, seçenekler, fonksiyon çalıştırma, klasör açma). Slayta göre GUI Xerox PARC'ta icat edilmiştir; bugün çoğu sistem hem CLI hem GUI içerir: Windows GUI ve CLI "command" shell'i, Mac OS X "Aqua" GUI ve altında UNIX çekirdeği, UNIX ve Linux isteğe bağlı GUI'lerle (CDE, KDE, GNOME) birlikte CLI (ekrandan, 00:40:00).

Hoca tarihçeyi şöyle anlattı: ilk grafik arayüz fotokopi makinesi ve yazıcı üreten Xerox firmasında, kullanıcıların cihazları daha kolay kullanması için tasarlandı. Apple'ın kurucusu Steve Jobs Xerox'u gezerken bu arayüzü gördü ve sıradan kullanıcılar için işletim sistemine uyarlanabileceğine karar verdi; böylece son kullanıcıya açık bilgisayarlarda ilk grafik arayüz ortaya çıktı. Aynı dönemde MIT'de UNIX altında X Window sistemi üzerinde çalışılıyordu. Apple'ın arayüzü tutunca Windows da DOS'tan sonra kendi grafik arayüzünü oluşturdu. Bugün bir standart olmasa da arayüzler benzerdir: ikonlar, sağ/sol tıkla başlatılan eylemler, sürükle-bırak.

Dokunmatik ekranlı telefon ve tabletlerde bunun gelişmiş hali kullanılır: bir, iki ya da üç parmakla yapılan özel hareketlere (gesture) denir ve bunlar klasik GUI'de fareyle yapılan eylemlere karşılık gelir.

> **Ders sonrası not:** Hoca, X Window adındaki "X"in grafik anlamına geldiğini ve Windows adının buradan kaynaklandığını söyledi. Bu iddia büyük olasılıkla doğru değildir: X, MIT'de kendisinden önceki "W" pencere sisteminin ardılı olduğu için bu adı almıştır ve Microsoft Windows'un adı X Window'dan türetilmemiştir.

## 4. Sistem çağrıları ve API'ler

### 4.1 Tanım

Sistem çağrıları, işletim sistemini onun üzerinde çalışan kullanıcı ve sistem programlarından ayıran katmandır; işletim sisteminin sunduğu servislere açılan programlama arayüzüdür. Günümüz sistemlerinde C ve C++ ile yazılırlar. Bir sistem çağrısı iki parçadan oluşur:

- Sistem çağrısının kendisi, yani gerçekleştirilmesi gereken eylem (ör. bir dosyanın okuma için açılması).
- Bu çağrının uygulama ya da sistem programları tarafından çağrılabilmesini sağlayan kütüphanedeki fonksiyon ya da metot.

Bu yüzden yüksek seviyeli diller açısından sistem çağrıları bir **uygulama programlama arayüzü (API)** üzerinden kullanılır (ekrandan, 00:45:00):

- **Win32 API:** Windows.
- **POSIX API:** POSIX tabanlı sistemler, yani neredeyse bütün UNIX, Linux ve Mac OS X sürümleri. POSIX "Portable Operating System Interface" demektir ve bir standarttır; ayrıntısında binlerle ifade edilen sayıda kütüphane fonksiyonu, dolayısıyla sistem çağrısı olduğu görülür.
- **Java API:** Java sanal makinesi (JVM) için. JVM, gelen istekleri yerine getiren ve programların çalışması için gereken ortamı sağlayan, işletim sisteminin görevini sanal bir ortam olarak üstlenen yapıdır.

Slayttaki not: kitapta kullanılan sistem çağrısı adları geneldir (generic); adların kendisi ne yaptığını anlatır.

### 4.2 printf aslında write'tır

Hoca en basit C programından yola çıktı: `main` içinde yalnız `printf("hello world\n");` olsun. `printf` bir fonksiyon çağrısı gibi görünür; ama alt tarafta işletim sisteminde `write` adlı sistem çağrısının çağrılmasını sağlar. Doğru parametrelerle `printf` yerine `write` yazılsa da aynı şey olur.

Daha da ötesi ekrana yazmak da, dosyaya yazmak da, ağa yazmak da, bir donanım cihazına yazmak da `write`'tır; alt tarafta bir **birleştirme (unification)** sağlanır. Ağa gönderirken `send`, ekrana yazarken `printf` (Python'da `print`) kullanılmasının sebebi bu adların mantıksal olarak programcıya daha yakın olmasıdır. Okuma tarafında da durum aynıdır: `gets`, `getchar` alt tarafta `read`'e denk düşer; ağdan alırken kullanılan `receive` da aslında `read`'dir. Hoca dersin ilerleyen kısmında (01:17:19) standart C kütüphanesi örneğiyle aynı noktayı tekrarladı: `printf`, `fwrite`, `puts`, `send` hepsi sistem çağrısı noktasında `write`'a dönüşür.

Uygulamalar fonksiyon ya da metot çağırdıklarını düşünür; aradaki kütüphane bu çağrıyı sistem çağrısına dönüştürür.

### 4.3 Örnek: bir dosyayı başka bir dosyaya kopyalamak

Slaytta bir kaynak dosyanın hedef dosyaya kopyalanmasının sistem çağrısı dizisi gösterildi (yaklaşık 00:46:50). Hocanın anlattığı akış:

1. Kullanıcıya ekranda soru yazılır ve girdi dosyasının adı alınır; aynısı çıktı dosyası için yapılır.
2. Girdi dosyası açılır; dosya yoksa `abort` (anormal sonlanma, bu da bir sistem çağrısıdır).
3. Çıktı dosyası oluşturulur; dosya zaten varsa `abort` (üzerine yazılmaz).
4. Döngü: girdi dosyasından oku, çıktı dosyasına yaz; okuma başarısız olana kadar devam et.
5. Çıktı dosyası kapatılır.
6. Ekrana tamamlandı mesajı yazılır.
7. Normal sonlanılır.

Hoca slayttaki akışta bir hata olduğunu söyledi: "write prompt to screen" ile "acquire input file name" adımları yer değiştirmelidir; yani önce kullanıcıya soru yazılır, sonra ad alınır. Buradaki `open`, `read`, `write`, `abort`, `close`, `terminate` adımlarının hepsi sistem çağrısıdır, ama uygulama bunları birer fonksiyon gibi kullanır.

### 4.4 Örnek: standart API'deki read fonksiyonu

Hoca slayttaki `read` örneğini anlattı (yaklaşık 00:47:51). Fonksiyon şu parametreleri alır: tamsayı tipinde bir dosya tanımlayıcısı (hangi dosyadan okunacağı), `void *` tipinde bir tampon işaretçisi (nereye okunacağı) ve `size_t` tipinde bir sayı (ne kadar okunacağı). Prototip `unistd.h` başlık dosyasında tanımlıdır ve bütün UNIX sistemlerinde mutlaka gerçekleştirilmesi gereken fonksiyonlardandır.

```c
#include <unistd.h>

ssize_t read(int fd, void *buf, size_t count);
```

Dönüş değeri gerçekte okunan bayt sayısıdır; okuma ile ilgili bir hata olursa -1 döner. Binlerce sistem çağrısı gruplanmıştır; programdan hangisi kullanılacaksa ilgili başlık dosyası `#include` edilir.

> **Ek bilgi (derste anlatılmadı):** Dönüş tipi `ssize_t` işaretli bir tamsayı tipidir; bu sayede hata durumunda -1 döndürülebilir. Dosya sonuna gelindiğinde `read` 0 döndürür; kopyalama örneğindeki "okuma başarısız olana kadar" döngüsü pratikte genellikle `read` 0 ya da -1 döndürene kadar çalışır.

## 5. Sistem çağrısının gerçekleştirilmesi

### 5.1 Numara ve tablo

Slayttaki maddeler (ekrandan, 00:50:00):

- Her sistem çağrısının bir numarası vardır. Sistem çağrısı arayüzü bu numaralara göre indekslenen bir tablo tutar.
- Sistem çağrısı arayüzü, çekirdekteki ilgili sistem çağrısını çalıştırır ve çağrının durumunu ve dönüş değerlerini geri verir.
- Çağıranın çağrının nasıl gerçekleştirildiğini bilmesine gerek yoktur; yalnız API'ye uymalı ve işletim sisteminin sonuçta ne yapacağını bilmelidir. İşletim sistemi arayüzünün ayrıntılarının çoğu API ile programcıdan gizlenir ve bunu derleyiciyle gelen kütüphanelerdeki çalışma zamanı destek kütüphanesi yönetir.

Hoca numarayı bir dizideki indeks gibi anlattı: numara sıfırdan başlar; en fazla bin çağrı varsa 999'a kadar gider. Bu indeks bir işaretçi gibi kullanılarak gelen sistem çağrısının kod parçasına gidilir. Çağıranın hangi parametreleri aktaracağını bilmesi ilgili başlık dosyasının `include` edilmesiyle sağlanır. Uygulama `read`'i çağırır; `read` fonksiyonu gelen parametreleri alıp sistem çağrısı biçimine dönüştürür ve işletim sistemine "örneğin 700 numaralı sistem çağrısının gerçekleştirilmesini istiyorum" der.

### 5.2 İşletim sistemine nasıl haber verilir?

Hoca burada sınıfa bunun nasıl söylendiğini sordu; doğru cevap **kesme (interrupt)** oldu. İşletim sisteminin dikkatini çekmek için ona kesme gönderilmelidir; kesmeler donanım ya da yazılım kaynaklı olabilir. Burada bir yazılım kesmesi gönderilir. Pek çok işlemcide bunun için `svc`/`syscall` benzeri bir komut, Intel'de `int` komutu vardır.

Bu komut kullanılınca kesme işleme ayrıntıları (bağlamın kaydedilmesi, geri yüklenmesi) da devreye girer; ama uygulama programcısı bunların hiçbiriyle uğraşmaz, çünkü hepsi kütüphanenin içine gömülüdür. Akış şöyledir:

1. Kullanıcı programı `read`'i bir fonksiyon gibi çağırır.
2. Kütüphanedeki `read`, parametreleri paketler ve dönüştürür.
3. `syscall` ya da `int` gibi bir komutla yazılım kesmesi oluşturur ve kontrolü işletim sistemine verir.
4. İşletim sistemi istenen işi yapar.
5. Kesme dönüşüyle (Intel'de `iret`, interrupt return) kütüphanedeki fonksiyona dönülür.
6. Kütüphane fonksiyonu sıradan `return` ile kullanıcı programına döner, çünkü kullanıcı programı `read`'i fonksiyon gibi çağırmıştı.

Böylece kullanıcı, işletim sisteminden hizmet alırken bir kütüphane fonksiyonu çağırdığını düşünür. Kütüphane servisi kendisi gerçekleştirmez, yalnızca aracıdır.

> **Hocanın vurgusu:** Kütüphaneler çekirdekle kullanıcı programı arasındaki geçişi sağladığı için çekirdek seviyesi değişirse, işletim sistemi güncellenirse C ve C++ kütüphaneleri (`libc` ve `libc++`) de mutlaka güncellenmelidir; bunlar çekirdekle birlikte ilerler.

### 5.3 API, sistem çağrısı ve işletim sistemi ilişkisi

Slayttaki şema (ekrandan, 00:55:00) metin olarak şöyledir:

```text
                 user application
                   |  open()    ^
                   v            |
user mode   ---------------------------------
            |     system call interface     |
kernel mode ---------------------------------
                   |            ^
                   v            |
            tablo:  ...         |
                    i  ------> open() sistem çağrısının
                    ...        gerçekleştirimi
                                ...
                               return
```

Kullanıcı uygulaması `open()` çağırır. `open`'ın bir numarası vardır ve tabloda i. girdiye karşılık gelir. Bu girdideki değer bir fonksiyon işaretçisi olarak kullanılıp çekirdekteki gerçek `open` koduna gidilir; bu kod `open` sistem çağrısının gerçekleştirimidir. Şemada "return" yazsa da hoca, çağrı kesmeyle tetiklendiği için dönüşün aslında kesme dönüşü olduğunu belirtti; işlemci Intel olmak zorunda değildir (PowerPC, ARM olabilir), ama dönüş kesme dönüşüyle olur. Ardından kütüphaneden uygulamaya sıradan `return` ile dönülür.

## 6. Sistem çağrısına parametre aktarma

### 6.1 Neden ayrı bir sorun?

Bazı sistem çağrıları parametre almaz; bunlar en kolaylarıdır. Ama çoğu parametre alır. Slayta göre çoğu zaman istenen çağrının kimliğinden daha fazla bilgi gerekir ve bilginin tipi ve miktarı işletim sistemine ve çağrıya göre değişir (ekrandan, 01:00:00).

Fonksiyona parametre aktarmak ile sistem çağrısına parametre aktarmak ayrı şeylerdir. Kullanıcı modunda fonksiyonlara parametreler istisnasız **yığın (stack)** üzerinden aktarılır; bütün dillerin çalışma ortamı buna göre ayarlanmıştır. Ama user mode ile kernel mode birbirinden yalıtılmıştır.

### 6.2 Yığın yöntemi ve sakıncası

Çekirdek en yüksek yetkiye sahip olduğu için sistem çağrısının parametrelerini doğrudan kullanıcının yığınından alabilir; bu pratik görünür ama güvenlik açısından sıkıntılıdır ve tasarım sorunları getirir. Hocanın senaryosu:

1. Çekirdek, parametreleri kullanıcının yığınından alırken daha yüksek öncelikli bir kesme gelir (ör. diskte bir işlem tamamlandı ve bir donanım kesmesi oluştu).
2. İşlemci donanım seviyesinde dönüş adresini otomatik olarak yığına push eder.
3. Bu adres kullanıcının erişimine açık olan yığın alanına yazılmış olur.

Bu yöntem uygulanabilir, ama bu ve benzeri senaryolar için düzgün tedbir alınmalıdır. Bu yüzden yığın son tercih olarak düşünülmelidir.

### 6.3 Yazmaç yöntemi

En basit yol parametreleri yazmaçlar (register) üzerinden aktarmaktır. Mimaride yeterli yazmaç varsa sorun olmaz; bazı mimarilerde 32'ye kadar genel amaçlı yazmaç bulunur. Hocaya göre bir fonksiyona 32 parametre aktarılıyorsa bir şeyler yanlış yapılıyordur; fonksiyonun parametre sayısı 3 ya da 5 olmalıdır, fazlası fonksiyona gereğinden fazla görev yüklendiğini gösterir ve fonksiyon bölünmelidir. Bu tür mimarilerde yazmaç yöntemi tercih edilir, çünkü hızlıdır.

Intel işlemcide ise durum iç açıcı değildir. AX kullanılamaz, çünkü fonksiyon içinde akümülatördür ve dönüş değerini tutar. Geriye BX, CX, DX kalır; SI, DI gibi yazmaçlar özel işaretçiler oldukları için kullanmak mantıklı değildir. Bu yüzden yığın dışında başka bir yola ihtiyaç vardır.

### 6.4 Blok (tablo) yöntemi

Bellekte parametre aktarmak için bir yapı (structure, slaytta "block") oluşturulur. Hem kütüphane fonksiyonu hem de çekirdekte sistem çağrısının gerçekleştirildiği kod bu yapının alanlarını ve anlamlarını bilir. Her alana ilgili parametre yazılır ve tek bir yazmaçla yapının adresi aktarılır.

- Doğrudan yazmaçla aktarmaya göre biraz daha yavaştır.
- Yığına göre maliyet farkı yoktur: yığında push yapılır, burada store yapılıp öbür tarafta load yapılır.
- Yığına göre daha güvenlidir: çekirdeğe geçildiğinde çekirdeğin yığın işaretçisi değiştirilmez. Sistem çağrısı işlenirken daha yüksek öncelikli bir kesme gelirse dönüş adresi çekirdeğin yığınına push edilir.

Slayta göre bu yaklaşımı Linux ve Solaris kullanır; blok ve yığın yöntemleri aktarılan parametrelerin sayısını ya da uzunluğunu sınırlamaz (ekrandan, 01:00:00). Hoca tablo üzerinden parametre aktarmanın (parameter passing via table) Linux dahil pek çok işletim sisteminde en yaygın yöntem olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Güncel x86-64 Linux'ta sistem çağrısı parametrelerinin ilk altısı yazmaçlarla aktarılır (rdi, rsi, rdx, r10, r8, r9), çağrı numarası rax'e konur ve `syscall` komutu kullanılır. Yani 64 bit mimaride yazmaç sayısı arttığı için yazmaç yöntemi öne çıkmıştır; daha fazla veri gerektiğinde bir yapının adresi yazmaçla aktarılır.

## 7. Sistem çağrısı tipleri

Aradan sonra sistem çağrıları gruplar halinde incelendi (ekrandan, 01:05:00 ve 01:15:00):

- **Süreç kontrolü (process control):** Süreç oluşturma ve sonlandırma; normal bitiş (end) ve anormal sonlanma (abort); sürece dönüştürülecek programın yüklenmesi ve çalıştırılması (load, execute); süreç özelliklerini sorgulama ve ayarlama; belirli bir süre bekleme (wait for time); bir olay için bekleme ve olay bildirme (wait event, signal event); bellek ayırma ve serbest bırakma; hata durumunda belleğin diske dökülmesi (dump memory if error); hataları bulmak için hata ayıklayıcı ve adım adım çalıştırma (debugger, single step); süreçler arasında paylaşılan veriye erişimi yönetmek için kilitler (locks).
- **Dosya yönetimi (file management):** Dosya oluşturma, silme, açma, kapama, okuma, yazma; dosyadaki konumun (file pointer) değiştirilmesi; dosya özelliklerinin (ör. kim okuyabilir, kim yazabilir) sorgulanıp değiştirilmesi.
- **Cihaz yönetimi (device management):** Cihaz isteme ve serbest bırakma; okuma, yazma; cihazda konumlanma (ör. diskte belirli bir sektöre ya da teyp sürücüsünde belirli bir işarete gitme); cihaz özelliklerini sorgulama ve değiştirme; cihazı bir sürece mantıksal olarak bağlama ya da ondan ayırma.
- **Bilgi bakımı (information maintenance):** Sistem saatini ve tarihini öğrenme ya da ayarlama; sistem verisini sorgulama ya da ayarlama (ör. o anda kaç süreç çalıştığı, toplam ve süreç başına işlemci kullanımı, bir sürece yalnız belirli oranda işlemci tahsis edilmesi); süreç, dosya ya da cihaz özelliklerini sorgulama ve ayarlama.
- **Haberleşme (communications):** Haberleşme bağlantısı oluşturma ve silme; mesajlaşma modelinde host adı ya da süreç adına mesaj gönderme ve alma (istemciden sunucuya); paylaşılan bellek modelinde bellek bölgeleri oluşturma ve onlara erişim kazanma; durum bilgisi aktarma; uzak cihazları bağlama ve ayırma.
- **Koruma (protection):** Kaynaklara erişimin kontrolü (erişim kontrolü); izinlerin sorgulanması ve ayarlanması; kullanıcı erişimine izin verme ya da erişimi reddetme.

Slaytta bu başlıklar için Windows (Win32 API) ve UNIX (POSIX) çağrı örnekleri tablo olarak verildi; hoca anlatacak özel bir şey olmadığını, öğrencilerin kendilerinin incelemesini söyledi. Diğer öğretim üyesi, sistemden sisteme adların farklılık gösterebileceğini ama her sistemde aynı işi yapan benzer adlı çağrılar bulunduğunu ekledi. UNIX ve türevlerinde (Linux, macOS, artık pek kullanılmayan Solaris, SunOS, Ultrix vb.) bu çağrılar aynı mantıkla bulunur.

## 8. Örnek sistemler: MS-DOS ve FreeBSD

### 8.1 MS-DOS: tek görevli sistem

Slayt MS-DOS'u örnek verir, ama hoca bu yapının 1960-70'lerin ilk işletim sistemlerinde de uygulandığını söyledi (ekrandan, 01:20:00). Slayttaki maddeler: tek görevli (single-tasking); sistem açılınca shell çağrılır; program çalıştırmanın basit bir yöntemi vardır ve süreç oluşturulmaz; tek bellek alanı vardır; program, çekirdek dışındaki her şeyin üzerine yazılarak belleğe yüklenir; program bitince shell yeniden yüklenir.

Hocanın açıklamaları:

- Bütün bu yapıya işletim sistemi demek zordur: tek iş çalışır, tek kullanıcı vardır ve kullanıcı her yetkiye sahiptir.
- Tek kullanıcı olduğu için oturum açma (login) yoktur; sistem doğrudan komut arayüzüyle açılır.
- Aynı anda tek program çalıştığı için süreç oluşturmaya ve süreç bilgisini tutmaya gerek yoktur.
- Bellek tek parçadır: program sığıyorsa çalışır, sığmıyorsa çalışmaz.
- Komut yorumlayıcısı, yazılan satırdan çalıştırılacak programın adını alır, programı belleğe yükler ve kontrolü ona verir.

Slayttaki bellek şeması metin olarak:

| (a) Sistem açılışında | (b) Program çalışırken |
|---|---|
| boş bellek (büyük) | boş bellek (küçük) |
| — | süreç |
| komut yorumlayıcısı (büyük) | komut yorumlayıcısı (küçük) |
| çekirdek | çekirdek |

Hoca, iki şekilde komut yorumlayıcısının farklı boyutta çizilmesinin bir çizim hatası olmadığını vurguladı. Komut yorumlayıcısı iki parçadan oluşur: her zaman bellekte kalması gereken **kalıcı kısım (resident part)** ve **geçici kısım (transient part)**. Süreç yüklenirken belleğin daha verimli kullanılması için geçici kısım silinir ve süreç onun üzerine gelir; süreç doğru ya da hatalı biçimde bittiğinde geçici kısım yeniden yüklenir. Bu MS-DOS'a özel bir tasarım değildir; ilk bilgisayarlardaki operatörlü kullanımın kişisel bilgisayar ortamına en basit uyarlanmış halidir.

### 8.2 FreeBSD: çok görevli, çok kullanıcılı sistem

FreeBSD bir UNIX türevidir. Hoca UNIX'in iki dağıtım kolundan söz etti: AT&T laboratuvarlarından dağıtılan kol (System IV, System V) ve Berkeley Üniversitesi'nin dağıttığı BSD (Berkeley Software Distribution). FreeBSD, BSD'nin özgür lisanslı sürümüdür.

> **Ders sonrası not:** Hoca FreeBSD'yi "Berkeley'nin dağıttığı Linux sürümünün özgür versiyonu" diye andı ve lisansı GNU'nunkine benzetti. Doğrusu: FreeBSD Linux değil, BSD UNIX'ten türemiş ayrı bir işletim sistemidir; lisansı da GNU GPL değil, büyük olasılıkla BSD lisansıdır.

FreeBSD'nin özellikleri ve hocanın açıklamaları:

- Çok görevlidir (multitasking): birden fazla süreç aynı anda çalışabilir.
- Çok kullanıcılıdır: birden fazla kullanıcı oturum açabilir. Bu yüzden metin ya da grafik bir oturum açma ekranı, kullanıcı tanımları ve kimlik doğrulama gerekir.
- Kullanıcı kimlik doğrulamasından geçerse, o kullanıcı için tanımlanmış shell (sh, csh, ksh, zsh, bash vb.) `fork` sistem çağrısını izleyen `exec` sistem çağrısıyla belleğe yüklenir ve kullanıcıya shell ortamı açılır.
- Kullanıcı shell'den komut girdiğinde yine `fork` ve `exec` ikilisiyle süreç başlatılır. `fork` bir sürecin kopyasının oluşturulması, `exec` oluşturulan kopyanın içeriğinin değiştirilmesidir; ayrıntısı ve uygulaması ileride işlenecektir.
- Bellekte boş alanlar ve süreçlere ayrılmış alanlar birlikte bulunur; demek ki etkin bir bellek yönetimi gerekir.
- Birden fazla süreç olduğu için süreç kavramına ve onu tutacak veri yapısına ihtiyaç vardır.
- Süreç sonlandığında çıkış kodu 0 ise hatasız, 0'dan büyükse hata kodu ile sonlanmış demektir.

## 9. Sistem programları

Sistem programları, kullanıcının kendisine ait olmayan ama kullanıcının işini kolaylaştıran; program geliştirmeyi, çalıştırmayı, verileri yönetip saklamayı ve sistemin sürekliliğini kolaylaştıran programlardır. Hoca örnek olarak web uygulama sunucusunu, yedekleme uygulamasını, veritabanı sunucusunu ve IDE'yi verdi. Slayttaki sınıflandırma (ekrandan, 01:25:00):

- Dosya işlemleri (file manipulation)
- Durum bilgisi (status information); bazen dosya değişikliği başlığı altında
- Programlama dili desteği
- Program yükleme ve çalıştırma
- Haberleşme
- Arka plan servisleri
- Uygulama programları

Slayttaki son madde: kullanıcıların çoğunun işletim sistemi algısını asıl sistem çağrıları değil, sistem programları belirler.

Durum bilgisi başlığı altında "bazı sistemler yapılandırma bilgisini saklamak ve geri almak için bir registry gerçekleştirir" ifadesi geçer; Windows Registry bunun örneğidir (bkz. 2.4). Haberleşme için diğer öğretim üyesinin örneği `ping` oldu: karşı tarafa TCP/IP seviyesinde erişilip erişilemediğini sorgulamak için kullanılan bir sistem programıdır.

## 10. İşletim sistemi tasarımı ve gerçekleştirimi

### 10.1 Tasarım "çözülebilir" bir problem değildir

Slayttaki "Design and implementation of OS not solvable, but some approaches have proven successful" ifadesi üzerinde duruldu. Bir işletim sistemini tasarlayıp gerçekleştirmenin, veri yapıları ve algoritmalar derslerindeki gibi (bir dizinin en küçüğünü bulmak, yığınla sayıları ters çevirmek, bir notasyondan diğerine geçmek) baştan sona tarif edilmiş tek bir çözümü yoktur. Problem çok büyüktür ve pek çok şeyle aynı anda uğraşmak gerekir. Bazen problem bilinir ama görmezden gelinir; diğer öğretim üyesi bunun deadlock konusunda görüleceğini söyledi: deadlock'u önlemeye çalışmak, oluşmaması için uğraşmak, oluşunca çözmek ya da umursamamak gibi farklı yaklaşımlar vardır.

Bu yüzden işletim sistemlerinde bir **olgunlaşma seviyesi** söz konusudur. Bir işletim sistemi ne kadar uzun yaşar, güncelleme alır ve daha önce uygulanmış, doğru çalıştığı bilinen yolları izlerse o kadar kararlı ve sağlam hale gelir. "Bazı yaklaşımlar başarılı olduğunu kanıtlamıştır" ifadesi, bu yaklaşımların farklı senaryolardaki performanslarıyla, çökmemeleriyle ve uzun süre hizmet verebilmeleriyle zaman içinde kendini göstermiş olmasıdır.

### 10.2 Gerçekleştirim dilleri

Slayttaki maddeler (ekrandan, 01:30:00): ilk işletim sistemleri assembly ile, sonra Algol ve PL/1 gibi sistem programlama dilleriyle, bugün C ve C++ ile yazılır. Aslında genellikle dillerin bir karışımı kullanılır: en alt seviye assembly, ana gövde C, sistem programları C, C++ ve Perl, Python, shell gibi betik dilleri. Daha yüksek seviyeli dil başka donanıma taşımayı (port) kolaylaştırır ama daha yavaştır. Emülasyon, bir işletim sisteminin kendi donanımı olmayan bir donanımda çalışmasını sağlayabilir.

Hocanın anlattığı tarihçe:

- İlk işletim sistemleri istisnasız assembly ile yazıldı. Algol (Algorithmic Language) ve PL/1 (Programming Language One) ile yazılmış işletim sistemleri de vardır, ama günümüze ulaşmamıştır.
- Assembly'den sonra B dili bir geçiş dili olarak ortaya çıktı, ardından C geldi.
- C, UNIX'in yazılmasını kolaylaştırmak için oluşturuldu; UNIX'i ve C'yi yazanlar aynı ekiptir. Assembly ile yazıp başka platformlara taşırken yaşanacak sorunları ortadan kaldırmak için assembly kadar esnek, donanımla kolay etkileşen ama programcıya daha yakın ve taşınabilir bir dil hedeflendi. Önce C, ardından UNIX oluşturuldu; ikisi iç içe gelişti.
- Bugün de en alt seviyede, donanımla etkileşilen yerlerde performans ve esneklik için assembly, onun üstünde ana gövde olarak C kullanılır.
- Python da C ile geliştirilmiş bir dildir; C yalnız işletim sistemlerinin değil, programlama dillerinin de temelidir.

> **Ders sonrası not:** Hoca Go dilinin C ile yazıldığını söyledi. Bu, Go'nun ilk derleyicisi için doğrudur; Go derleyicisi 1.5 sürümünden (2015) beri büyük olasılıkla tamamen Go ile yazılmaktadır.

## 11. İşletim sistemi yapıları

Genel amaçlı bir işletim sistemi çok büyük bir programdır ve onu yapılandırmanın çeşitli yolları vardır: basit yapı (MS-DOS), daha karmaşık yapı (UNIX), katmanlı yapı, mikroçekirdek (Mach). Hoca, en basit MS-DOS yapısından sonra en karmaşık UNIX yapısının geldiğini, bugün de bu karmaşık yapının sürdüğünü ama "katmanlı" ve "mikroçekirdek" gibi dokunuşlarla iyileştirildiğini söyledi.

### 11.1 Basit yapı: MS-DOS

Slayta göre MS-DOS en az alanda en fazla işlevi sağlamak için yazılmıştır; modüllere bölünmemiştir; bir miktar yapısı olsa da arayüzleri ve işlev seviyeleri iyi ayrılmamıştır (ekrandan, 01:35:00). Şemadaki katmanlar yukarıdan aşağı:

- application program
- resident system program
- MS-DOS device drivers
- ROM BIOS device drivers

Şemada uygulama programından hem resident system program'a hem doğrudan MS-DOS sürücülerine hem de doğrudan ROM BIOS sürücülerine oklar iner; resident system program da BIOS'a doğrudan erişebilir.

Hocanın açıklamaları:

- BIOS (Basic Input Output System), işlemcinin kendisine bağlı çevre birimlerini başka hiçbir şeye ihtiyaç duymadan kullanabilmesini sağlayan, donanıma gömülü gelen firmware'dir. İstenirse bir PC anakartındaki BIOS ve assembly ile hiçbir C çalışma ortamı kullanmadan kod yazılabilir, ama çok uzun ve zahmetli olur.
- MS-DOS bunu basitleştirmek için üzerine konmuş servislerdir (dosya işlemleri, shell, program yükleme).
- BIOS'ta zaten bulunan cihaz erişim kodları yeniden yazılmaz, doğrudan kullanılır. BIOS'ta desteği olmayan cihazlar için sürücüler MS-DOS içine konur. Örnek CD-ROM'dur: daha sonra çıkmıştır ve iz/sektör geometrisi BIOS'taki sabit disk geometrisinden çok farklı olduğu için ayrı bir sürücü gerekmiştir. MS-DOS bu sürücüleri açılışta yükler.
- Resident system program, komut yorumlayıcısıdır.
- Uygulamanın doğrudan BIOS'a ve cihazlara erişebilmesinin sebebi koruma, kernel mode ve user mode olmamasıdır; tek uygulama çalışır.

Hoca bunu günümüzdeki Arduino Uno kartına benzetti: Arduino kütüphaneleri I2C, SPI, zamanlayıcı ve kesmeler için fonksiyonlar sağlar, ama daha performanslı olsun diye `digitalRead`/`digitalWrite` kullanmadan pine doğrudan erişilebilir; yani modülerlik yoktur, tek program vardır, kernel/user seviyesi yoktur. Diğer öğretim üyesi buna **cross-layer** dedi: üst katman alt katmanları atlayıp en alt katmana erişebilir. Bu yaklaşım, kaynakların (bellek, işlemci gücü) kısıtlı olduğu sensör ağlarındaki sensör düğümlerinde neredeyse istisnasız tercih edilir.

### 11.2 Monolitik yapı: geleneksel UNIX

UNIX zamanla dönüşüm geçirmiştir; bugünkü UNIX katmanlı bir yapıdadır, ama orijinal UNIX'te katmanlı yapı çok kısıtlıdır. Orijinal yapı iki parçadan oluşur: **çekirdek** ve **sistem programları**. Çekirdek, sistem çağrısı arayüzünün altında ve donanımın üstünde kalan her şeydir: dosya sistemi erişimi, CPU zamanlaması, bellek yönetimi, süreçler arası haberleşme, giriş/çıkış. Her şey çekirdeğe gömülü olduğu için orijinal UNIX çekirdeği çok büyüyebilir.

Şemada katmanlar varmış gibi görünür ama tam olarak yoktur. Sistem çağrısı arayüzü ile "kernel interface to the hardware" arası çekirdektir. Çekirdeğin donanım arayüzü, cihazla haberleşmeyi sağlayan cihaz sürücüsüdür (geçen hafta anlatılan, denetleyici ile çekirdek arasındaki yazılım parçası). Alt tarafta terminal denetleyicileri, cihaz denetleyicileri ve bellek denetleyicileri (doğrudan bellek erişimi denetleyicisi gibi) bulunur. Temel sorun her şeyin tek parça halinde bir yere gömülmesidir; bu yüzden standart UNIX'e **monolitik mimari** (tek taş, tek parça) denir. Kısmi bir katman yapısı vardır ama "katmanlı" denecek kadar değildir.

### 11.3 Katmanlı yaklaşım

Slaytta işletim sistemi iç içe halkalar halinde katmanlara bölünür (ekrandan, 01:40:00): en içte katman 0 donanım, dışa doğru katman 1, ..., en dışta katman N kullanıcı arayüzü. Her katman alt katmanların üzerine kurulur. Modülerlik sayesinde katmanlar, her biri yalnız kendinden düşük katmanların fonksiyonlarını ve servislerini kullanacak şekilde seçilir.

Hocanın açıklaması: alt katman üst katmana hizmet verir (katman 0 katman 1'e, katman 1 katman 2'ye...). Böylece modülerlik işin içine girer; hangi özelliklere ihtiyaç varsa o özellikleri içeren katmanlar eklenerek çekirdek genişletilebilir ya da daraltılabilir. Fikir güzeldir ama bir de gerçekleştirilmesi gerekir; bunun için iki temel yaklaşım ortaya çıkmıştır: mikroçekirdek ve modüler yapı.

### 11.4 Mikroçekirdek

Mikroçekirdek yaklaşımında çekirdek çok küçüktür ve yalnız en temel özellikleri içerir: süreç oluşturma, bellek yönetimi (süreç oluşturmak için bellek gerekir) ve en temel cihazlarla haberleşme. Geri kalan her şey çekirdeğin dışında, yani user space'tedir. Bu yaklaşımı uygulayan en tipik işletim sistemi Mach'tır.

Slayttaki şema (ekrandan, 01:45:00) metin olarak:

| Katman | Bileşenler |
|---|---|
| user mode | Application Program, File System, Device Driver |
| kernel mode (microkernel) | Interprocess Communication, memory management, CPU scheduling |
| donanım | hardware |

Uygulama programı ile dosya sistemi ve dosya sistemi ile cihaz sürücüsü arasındaki iletişim, mikroçekirdek üzerinden geçen mesajlarla (messages) olur.

Avantajlar (hocanın anlatımıyla):

- Çekirdek küçük olduğu için hızlıdır ve kolay taşınır.
- Hata ayıklama çok nettir; bu yüzden güvenilirdir. Hoca "1 milyon satır kodda mı hata aramak istersiniz, 10 bin satırda mı?" diye sordu.
- Hiç kullanılmayacak bir cihaz sürücüsünü çekirdeğe koymanın anlamı yoktur; cihaz kullanılmaya başlanınca sürücü user space'te etkinleştirilir ve çekirdeğe bildirilir.

Dezavantaj: çekirdeğin dışında bırakılan her şey user space'te olduğu için kernel space ile user space arasında sürekli geçiş ve mesajlaşma gerekir. Hoca bu geçiş için hangi mekanizmanın gerektiğini sordu: **kesme**. Kesmeler de işleri yavaşlatır. Orijinal Mac OS X (Darwin) bu yapıya sahipti; hocaya göre yeni sürümler modüler yapıya geçmiştir.

Hoca, bu yapının bugün sevilen bir kullanımını anlattı: **user space'te dosya sistemi**. Özellikle container (Docker) mekanizmalarında, çekirdeğe müdahale etmeden ve onu değiştirmeden user space'te dosya sistemi, hatta overlay dosya sistemi oluşturulabilir. Böylece her kullanıcının dosya sistemi kullanıcı seviyesinde otomatik olarak yalıtılır. Alttaki bloklar, sektörler ve izler ortaktır, ama üstte onlara yeni bir dosya sistemi "giydirilir". Demek ki genel kullanımda performansı kötü olan bir yaklaşım, belirli bir amaç için katlanılabilir ve yönetilebilir hale gelebilir.

> **Ek bilgi (derste anlatılmadı):** Linux'ta user space dosya sistemleri genellikle FUSE (Filesystem in Userspace) ile gerçekleştirilir. Docker'ın varsayılan overlay2 sürücüsü ise çekirdek içindeki OverlayFS'i kullanır; yani container yalıtımı user space dosya sistemlerinden çok çekirdeğin overlay desteği ve namespace'lerle sağlanır.

### 11.5 Modüler yapı: yüklenebilir çekirdek modülleri

Katmanlı yaklaşımın ikinci gerçekleştirim biçimi ve bugün en çok kullanılanı **yüklenebilir çekirdek modülleridir (loadable kernel modules)**. İhtiyaç duyulan işlev çalışma sırasında çekirdeğe eklenir:

- Eklenen modül çekirdeğin içinde çalıştığı için user space ile kernel space arasında geçişe gerek kalmaz; performans sorunu ortadan kalkar.
- Çekirdeğin çekirdek kısmı küçüktür; ihtiyaç oldukça yüklenen modüllerle genişletilir.
- Linux, Solaris ve macOS bu yapıyla ilerler.

Slaytta Solaris'in modüler yapısı örnek verildi: ortada mikroçekirdekteki gibi olmazsa olmaz bir çekirdek (core) ve etrafında yüklenebilir modüller bulunur. Hocanın Linux örneği: ZFS ya da NTFS desteğine ihtiyaç varsa ilgili modül `modprobe` (ya da `insmod`) ile yüklenir ve doğrudan çekirdeğin bir parçası olur; ihtiyaç kalmayınca `rmmod` ile çıkarılır. Hoca bunu **akordeon gibi genişleyip daralan bir çekirdeğe** benzetti.

### 11.6 Hibrit sistemler

Hibrit sistemler birden fazla yaklaşımı bir arada kullanır. Slayttaki Mac OS X yapısı (ekrandan, 01:50:00) yukarıdan aşağı:

```text
graphical user interface:                 Aqua
application environments and services:    Java | Cocoa | Quicktime | BSD
kernel environment:                       Mach | BSD
alt katman:                               I/O kit | kernel extensions
```

Hocaya göre ortadaki minimum çekirdek Mach'taki gibi bir mikroçekirdektir; geri kalan kısımlarda BSD çekirdeği ve onun çalışma ortamı alınıp arayüzü yukarı taşınmıştır. Ancak slayttaki referans eski sürümlere aittir; güncel sürümler modüler yapıya dönüştürülmüştür.

**Soru:** Windows mikroçekirdek mi?

**Cevap:** Hayır. Windows'ta her şey çekirdeğin içine gömülüdür. <!-- BELİRSİZ: altyazıda "macro square kernel" geçiyor; büyük olasılıkla "büyük/monolitik çekirdek" kastediliyor. --> Hoca, bir dönem (yanlış hatırlamıyorsa 2003 ve 2008 sürümlerinde) 32 bitlik mimaride çekirdek alanının 2 GB'tan fazla yer tutmaya başladığını, bu yüzden çalıştırılabilecek uygulamaların 1,5 GB civarıyla sınırlı kaldığını; daha sonra bunun daha kontrollü biçimde yeniden yapılandırıldığını anlattı. Microsoft'un da bu yönde ilerlediğini, ilanları ile gerçekleştirimleri arasında belirli bir gecikme olduğunu söyledi.

**Soru:** Windows mikro ve modüler çekirdek olarak mı ilerliyor?

**Cevap:** Mikroçekirdek olmadığı kesindir; modüler yapıya geçmektedir.

> **Ek bilgi (derste anlatılmadı):** Ders kitabı Windows'u "büyük ölçüde monolitik, ama farklı alt sistem kişilikleri (personalities) için bazı mikroçekirdek davranışları olan" hibrit bir sistem olarak tanımlar. 32 bit Windows'ta sanal adres alanının varsayılan bölünmesi 2 GB kullanıcı ve 2 GB çekirdek biçimindedir.

Mobil sistemler slaytlarına (iOS, Android) girilmedi; hoca öğrencilerin kendilerinin bakabileceğini, Android'in Linux üzerine kurulu olduğunu söyledi.

## 12. Hata ayıklama ve performans

### 12.1 İşletim sisteminde hata ayıklama

Slayttaki maddeler (ekrandan, 01:55:00): hata ayıklama, hataları (bug) bulup düzeltmektir; işletim sistemi hata bilgisi içeren log dosyaları üretir; bir uygulamanın çökmesi sürecin belleğini yakalayan bir **core dump** dosyası üretebilir; işletim sisteminin çökmesi çekirdek belleğini içeren bir **crash dump** dosyası üretebilir; çökmelerin ötesinde performans ayarı (tuning) sistem performansını iyileştirebilir; bazen etkinliklerin kayıt listeleri (trace listings) analiz için kaydedilir; profiling, istatistiksel eğilimleri görmek için komut işaretçisinin periyodik olarak örneklenmesidir.

Hocanın açıklamaları:

- İşletim sisteminde hata ayıklamak çok zordur, çünkü işletim sistemi donanımda ilk yüklenen programdır. Özellikle açılış anındaki sorunlarda henüz terminal bile yokken hata mesajının nereye verileceği büyük bir sıkıntıdır.
- Core dump bugün daha çok uygulamaların bellek alanı için kullanılır; eskiden işletim sistemleri için de kullanılırdı. Crash dump ise her zaman işletim sistemine atıf yapar: işletim sistemi çöktüğünde çekirdek belleğinin dökümü alınır.
- Sistem çalışma sırasında çökerse şanslı sayılırsınız; açılışta çökerse durum daha sıkıntılıdır. Özel araçlarla çekirdekteki veri yapıları incelenerek en son nerede kalındığı ve çökmenin nedeni belirlenir.
- İşletim sistemi çalışırken uygulamalarda hata ayıklamak daha kolaydır: log dosyaları, audit dosyaları ve çökme sırasında otomatik alınan core dump'lar kullanılır.

**Soru:** Çekirdeğin belleği okunabiliyor ve bir yere yazılıyorsa bu bir güvenlik sorunu oluşturmuyor mu?

**Cevap:** Döküm diske yazılır ve onu inceleyecek kişiler normalde güvenilir kategorideki sistem programcılarıdır. Biri çöküşten sonra dökümün yazıldığı diski söküp götürecekse, zaten veri merkezine fiziksel olarak girilmiş ya da içeriden biri sabotaj yapıyor demektir. Çözüm de vardır: çekirdek dökümleri şifreli (encrypted) olarak alınabilir ve bunu yapan sistemler vardır. Ancak hoca bunun gerçekten gerekip gerekmediğinin, yapılan işin önemine göre değerlendirilmesi gerektiğini söyledi.

### 12.2 Kernighan yasası

Slaytta (ekrandan, 01:55:00) şu söz yer alır: "Debugging is twice as hard as writing the code in the first place. Therefore, if you write the code as cleverly as possible, you are, by definition, not smart enough to debug it."

Hocanın yorumu: Bir kodda hata ayıklamak, kodu yazmaktan en az iki kat zordur. Kodu zekanızın son sınırında yazarsanız, onu ayıklayabilme şansınız tanım gereği yoktur. Bazı şeyleri basit ve sade tutmak hata ayıklamayı çok kolaylaştırır; yeteneğinizi göstermek için kodda attığınız her takla, hata ayıklama sırasında size daha kötü bir takla attırır.

> **Hocanın vurgusu:** "Bunu unutmayın lütfen." Kernighan yasası benimsenmesi gereken bir prensiptir.

### 12.3 Performans ayarı ve izleme araçları

Performans ayarı slaytında Windows Görev Yöneticisi (Task Manager) gösterildi: uygulamalar, süreçler, performans ve ağ sekmeleri vardır. Hocanın slayttan okuduğu değerlere göre (altyazıdan; bu anın karesi yok) örnek sistemde 50 süreç vardı, hiçbiri o anda CPU kullanmıyordu; sistemin yaklaşık 4 GB belleği vardı ve bunun yaklaşık 627 MB'ı kullanılabilir durumdaydı. <!-- BELİRSİZ: 01:56:14 civarındaki Görev Yöneticisi değerleri kareden doğrulanamadı. --> Başka işletim sistemlerinde de benzer sistem programları vardır:

- Linux'ta `top`: performans raporu verir.
- `ntop`: ağ performans raporu verir.
- DTrace: süreçlerin ve sistem çağrılarının izlenmesini (trace) sağlayan araç; `ptrace` ve benzeri alternatifleri vardır.

## 13. Sistem üretimi ve sistem açılışı

### 13.1 Sistem üretimi (system generation)

İşletim sistemi, yaşayan halinin bir anlık görüntüsü (snapshot) alınarak kenara konur gibi düşünülebilir; açılışta bu görüntü bir anda yüklenir ve giriş noktasından (entry point) itibaren komutlar çalıştırılmaya başlanır. Hoca bunun gerekçesini süreç kavramıyla bağladı: çok kullanıcılı, çok görevli modern sistemlerde süreçler arasında ebeveyn-çocuk ilişkisi vardır ve her süreç başka bir sürece bağlıdır. O halde işletim sistemi ilk yüklendiği anda bir sürece ihtiyaç vardır; sistem bu yüzden bir süreçle birlikte gelir (bazı sistemlerde sıfırıncı, bazılarında birinci süreç olarak adlandırılır). İşletim sistemi kodlanıp çalışır hale getirildikten sonra özel bir biçimde paketlenip açılışa hazır hale getirilir.

İşletim sistemleri genelde iki parçadan oluşur: belleğe ilk yüklenen, çabuk yüklenip etkin olması için küçük tutulan kısım ve bu kısım yüklendikten sonra geri kalanını yükleyen kısım.

### 13.2 Sistem açılışı (system boot)

Slayttaki maddeler (ekrandan, 02:00:00): sisteme güç verildiğinde çalışma sabit bir bellek konumundan başlar; ilk açılış kodu firmware ROM'da tutulur. İşletim sistemi donanımın başlatabileceği şekilde hazır olmalıdır: ROM ya da EEPROM'da saklanan küçük bir kod parçası (bootstrap loader) çekirdeği bulur, belleğe yükler ve başlatır. Bazen iki adımlı bir süreç vardır: ROM kodu sabit konumdaki bir boot block'u yükler, o da diskten bootstrap loader'ı yükler. Yaygın bir bootstrap loader olan GRUB, birden fazla disk, sürüm ve çekirdek seçeneği arasından çekirdek seçmeye izin verir. Çekirdek yüklenir ve sistem çalışır hale gelir.

Hocanın açıklamaları:

- Günümüzde daha çok iki seviyeli açılışla karşılaşılır: bootstrap bir boot loader'ı yükler, boot loader da çekirdeği yükler.
- Geçen hafta sorulan "bootstrap ile bootloader aynı mı?" sorusuna "hem aynıdır hem değildir" denmişti: bootstrap işletim sistemini de yükleyebilir, bir boot loader'ı da.
- Boot loader esneklik için gerekir. Bootstrap kodu BIOS'un firmware'inin içindedir ve çok esnek değildir: belirli bir diskteki belirli bir sektörden bir şeyleri belleğe alıp çalıştırır. Aldığı şey işletim sistemi değil de şöyle bir program olabilir: ekrana metin tabanlı bir menü çıkarır, işletim sisteminin iki ya da üç kopyası (sürümü) olduğunu ve varsayılanın hangisi olduğunu gösterir; hiçbir tuşa basılmazsa varsayılanı yükler, başka biri seçilirse onu yükler. Boot loader ayrıca çekirdek parametrelerinin değiştirilmesine ve belirli bir çalışma modu için ayarlanmasına olanak verir.
- Boot loader olan sistemlerde bootstrap boot loader'ı, boot loader çekirdeği yükler; boot loader olmayan sistemlerde bootstrap doğrudan çekirdeği yükler.
- Linux'ta son dönemde en çok kullanılan boot loader GRUB'dur; öncesinde LILO (Linux Loader) vardı, GRUB ek özellikler içerir. UEFI firmware arayüzü de bu bağlamda anıldı.

> **Ders sonrası not:** Altyazıda GRUB'un açılımı "Grunt Unified Bootloader", UEFI'ninki "Universal ... Firmware Interface" gibi geçiyor. Doğru açılımlar: GRUB = GRand Unified Bootloader; UEFI = Unified Extensible Firmware Interface.

## 14. Ders sonu soru: dosya sistemi yalıtımı

**Soru:** Docker örneğinde işletim sistemi seviyesinde yalıtımdan söz edildi. Yalıtım derken neyin yalıtımı kastediliyor; dosya sistemi yönetimi mi?

**Cevap:** Bir sürecin başka bir sürecin belleğine erişemeyeceği bilinir, çünkü yapı itibarıyla arada bir koruma mekanizması vardır. Ancak dosya sistemi alt tarafta aynı diske yazmayla sonuçlanır; bu yüzden dosya sisteminde yalıtım yapmak daha zordur. Bunu yapan yöntemler vardır:

1. **chroot (change root):** Bir sürecin dosya sisteminin başlangıç noktasını (kök dizinini) belirleyen sistem çağrısıdır; UNIX'in çok eski sürümlerinden beri vardır, ama uygulamada kısıtları vardır.
2. **User seviyesinde dosya sistemi ve bağlama (mount):** Mevcut dosya sistemindeki bir klasörün üzerine başka bir dosya sistemi bağlanır (bu klasöre mount point denir); yani dosya sistemi üzerinde dosya sistemi yaşar. İki dosya sistemi aynı tipte de, farklı tipte de olabilir. Böylece bir klasörden itibaren mevcut dosya sisteminin üzerine bir overlay dosya sistemi yerleştirilmiş ve alttaki yapıdan bağımsız hale getirilmiş olur.
3. Ardından chroot ile, o dosya sistemini kullanacak sürecin başlangıç noktası bu bağlanan klasör olarak belirlenir.

Sonuçta süreç bütün dünyasının yalnız o klasörden ibaret olduğunu düşünür. Kök dizinin dışına çıkmak isterse yine kök dizinde kalır. Aslında dışarıda başka yerler vardır, ama sistem seviyesinde alınan tedbir sayesinde süreç bunların farkında değildir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:50:58): Uygulama `read`'i çağırdığında kütüphane fonksiyonu, örneğin "700 numaralı sistem çağrısının gerçekleştirilmesini istiyorum" bilgisini işletim sistemine nasıl iletir?

> **Cevap (derste verildi):** Bir yazılım kesmesiyle (trap). Kütüphane parametreleri paketler, `syscall`/`int` gibi bir komutla kesme üretir; işletim sistemi işi yapar, kesme dönüşüyle (`iret`) kütüphaneye, sıradan `return` ile uygulamaya dönülür.

**Soru 2** (derste sözlü, 00:55:55): Kullanıcı modunda fonksiyonlara parametreler istisnasız ne üzerinden aktarılır? Bu yöntem sistem çağrıları için neden sorunludur?

> **Cevap (derste verildi):** Yığın (stack) üzerinden. Çekirdek parametreleri kullanıcı yığınından okurken daha yüksek öncelikli bir donanım kesmesi gelirse işlemci dönüş adresini kullanıcının erişebildiği yığına push eder; bu güvenlik ve tasarım sorunu yüzünden yığın son tercihtir.

**Soru 3** (derste sözlü, 01:00:35): Blok (tablo) yöntemiyle parametre aktarılırken sistem çağrısı işlenirken gelen bir kesmenin dönüş adresi hangi yığına push edilir?

> **Cevap (derste verildi):** Çekirdeğin yığınına. Çekirdeğe geçildiğinde çekirdeğin yığın işaretçisi kullanıcıya göre değiştirilmediği için bu yöntem yığın yöntemine göre daha güvenlidir.

**Soru 4** (derste sözlü, 01:17:19): Standart C kütüphanesindeki `printf` alt tarafta hangi sistem çağrısına dönüşür? `gets`/`getchar` ya da ağdan `receive` hangisine denk düşer?

> **Cevap (derste verildi):** `printf` (ve `fwrite`, `puts`, ağa yazan `send`) `write` sistem çağrısına; `gets`, `getchar` ve `receive` ise `read` sistem çağrısına denk düşer.

**Soru 5** (derste sözlü, 01:43:22): Mikroçekirdek yapısında user space ile kernel space arasında sürekli gidip gelmek için hangi mekanizmaya ihtiyaç vardır ve bunun sonucu nedir?

> **Cevap (derste verildi):** Kesmeye (interrupt). Kesmeler işleri yavaşlattığı için mikroçekirdekte performans kaybı olur; yüklenebilir çekirdek modülleri her şeyi çekirdek içinde çalıştırarak bu sorunu ortadan kaldırır.

**Soru 6** (ekrandan, 00:46:50 civarı; hocanın düzeltmesiyle): Bir dosyayı başka bir dosyaya kopyalayan programın sistem çağrısı dizisini yazınız.

> **Cevap (derste verildi):** Ekrana soru yaz, girdi dosyası adını al; ekrana soru yaz, çıktı dosyası adını al; girdi dosyasını aç (yoksa abort); çıktı dosyasını oluştur (varsa abort); okuma başarısız olana kadar girdi dosyasından oku ve çıktı dosyasına yaz; çıktı dosyasını kapat; ekrana tamamlandı mesajı yaz; normal sonlan. Hoca, slayttaki sırada "write prompt to screen" ile "acquire input file name" adımlarının yer değiştirmesi gerektiğini belirtti.

## Dersin Toparlaması

Bu derste işletim sisteminin ne sunduğu ve bunu nasıl sunduğu ele alındı. İşletim sistemi, kullanıcıya arayüz, program çalıştırma, G/Ç, dosya sistemi, haberleşme ve hata tespiti; sistemin kendisi için de kaynak tahsisi, accounting, koruma ve güvenlik servisleri sağlar. Bu servislere tek giriş kapısı, user mode ile kernel mode'u ayıran sistem çağrılarıdır. Programlar sistem çağrılarını Win32, POSIX ya da Java API gibi kütüphaneler üzerinden fonksiyon çağırır gibi kullanır; kütüphane çağrıyı numarasıyla birlikte bir yazılım kesmesi üzerinden çekirdeğe iletir, çekirdek sistem çağrısı tablosundan ilgili koda gider. Parametreler yazmaç, bellekte bir blok ya da yığın ile aktarılır; güvenlik ve esneklik açısından blok yöntemi yaygındır. Sistem çağrıları süreç kontrolü, dosya, cihaz, bilgi bakımı, haberleşme ve koruma gruplarına ayrılır.

Dersin ikinci yarısında işletim sistemlerinin nasıl yapılandırıldığı incelendi: korumasız ve tek görevli MS-DOS, her şeyin tek parça çekirdekte olduğu monolitik UNIX, katmanlı yaklaşım ve onun iki gerçekleştirimi olan mikroçekirdek (küçük ve güvenilir ama mesajlaşma yüzünden yavaş) ile yüklenebilir çekirdek modülleri (bugün Linux, Solaris ve macOS'ta). Ardından hata ayıklama (core dump, crash dump, Kernighan yasası), performans izleme araçları, sistem üretimi ve bootstrap ile boot loader'ın rolü anlatıldı. Bir sonraki derste süreçler konusuna geçilecek; `fork` ve `exec` gibi bu derste adı geçen çağrıların ayrıntısı orada ve shell uygulamalarında görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
