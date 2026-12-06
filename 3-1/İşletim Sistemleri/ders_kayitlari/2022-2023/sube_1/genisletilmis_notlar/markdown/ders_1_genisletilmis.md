# Ders 1 Genişletilmiş Notu: Depolama ve G/Ç Yönetimi, Koruma ve Güvenlik, Çekirdek Veri Yapıları, İşletim Sistemi Servisleri ve Sistem Çağrıları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kaldığımız Yer: Süreç ve Bellek Yönetimi
- 2. Depolama Yönetimi ve Dosya Sistemi
- 3. Yığın Depolama Yönetimi
- 4. Depolama Hiyerarşisi, Hız ve Önbellekleme
- 5. G/Ç Alt Sistemi
- 6. Koruma ve Güvenlik
- 7. Çekirdek Veri Yapıları
- 8. Bilgi İşlem Ortamları ve Sanallaştırma
- 9. İşletim Sistemi Yapıları: Bölüme Giriş
- 10. İşletim Sistemi Servisleri
- 11. Kullanıcı Arayüzleri
- 12. Sistem Çağrıları
- 13. Sistem Çağrısı Türleri
- 14. Örnek Yapılar: MS-DOS ve FreeBSD
- 15. Sistem Programları
- 16. İşletim Sistemi Tasarımı ve Gerçeklenmesi
- Dersin Toparlaması

## 1. Kaldığımız Yer: Süreç ve Bellek Yönetimi

Ders çevrim içi yapıldı. Ekranda Silberschatz, Galvin ve Gagne'nin *Operating System Concepts* kitabının 9. baskısının slaytları, köşede de hocanın kamera görüntüsü var. Ders 1. bölümün 38. slaytından devam ediyor.

Hoca önce önceki derste işletim sisteminin yapması gereken işler konuşulurken nerede kalındığını hatırlattı. Süreç yönetiminde (process management) süreçlerin oluşturulması ve ortadan kaldırılması, bunun hem kullanıcı hem sistem süreçleri için yapılması konuşulmuştu.

Bellek yönetiminde (memory management) çözülmesi gereken sorunlar şunlardı:

- Bellek kısıtlı bir alandır ve çalıştırılacak uygulamalar bellekten büyük olabilir.
- Aynı anda birden fazla süreç bellekteyse birbirinin alanına basmadan çalışabilmelidir.
- Çoklu programlama ortamında yeni bir süreç geldiğinde bellek doluysa birilerini bellekten çıkarmak gerekir. Kimin ve nasıl çıkarılacağı bellek yönetiminin işidir.

## 2. Depolama Yönetimi ve Dosya Sistemi

İşletim sistemi depolama alanları için tek tip (uniform) bir yapı sağlamalıdır. Bunun nedeni farklı türde çok sayıda depolama ortamı olmasıdır: yazmaçtan (register) başlayıp önbellek (cache), ana bellek, ikincil depolama olarak SSD'ler ve sabit diskler, sonra optik diskler ve manyetik bantlar şeklinde giden bir sıra vardır. Bu ortamların iç yapısı ve çalışma mantığı birbirinden farklıdır. Hatta aynı türden iki disk yan yana olsa bile sektör ve iz (track) sayıları, bilgiyi yazma biçimleri ve yazmaya nereden başladıkları farklı olabilir.

Uygulama geliştiricinin bütün bu farklarla tek tek uğraşmaması işletim sisteminin temel özelliklerinden biridir. İşletim sistemi bunu dosya sistemiyle (file system) sağlar. Dosya sistemi fiziksel değil, tamamen mantıksal bir organizasyondur:

- Bilgi dosya (file) adı verilen yapılarda tutulur.
- Milyonlarca dosyanın tek bir yerde durmaması için dosyalar klasörlerde (directory, folder) tutulur.
- Bir klasörün içinde başka klasörler olabilir; yani düz (flat) değil, hiyerarşik bir organizasyon vardır.

Böylece alttaki depolama ortamının fiziksel özelliklerinden bağımsız olarak bilgi saklanabilir ve okunabilir.

## 3. Yığın Depolama Yönetimi

Slayt (ekrandan, 00:05:00) disklerin, ana belleğe sığmayan ya da uzun süre saklanması gereken veriler için kullanıldığını söyler. Disk alt sisteminin iyi yönetilmesi merkezi önemdedir; bilgisayarın toplam hızı disk alt sistemine ve onun algoritmalarına bağlıdır. İşletim sisteminin bu konudaki işleri şunlardır:

- Boş alan yönetimi (free-space management)
- Depolama alanı ayırma (storage allocation)
- Disk zamanlama (disk scheduling)

Bazı depolama ortamlarının hızlı olması gerekmez. Optik depolama ve manyetik bant gibi üçüncül depolama (tertiary storage) da işletim sistemi ya da uygulamalar tarafından yönetilmelidir. Bu ortamlar WORM (write-once, read-many-times) ile RW (read-write) arasında değişir.

### 3.1 Boş alan yönetimi

Bellek sınırlı bir kaynak olduğu için belleğe sığmayan her şey diskte tutulur. Diske bir yerden başlayıp yazılır, gerektiğinde silinir, sonra yeniden yazılır. Yazma ve silmenin doğası gereği şu soru çıkar: yazmaya nereden ve nasıl devam edilecek?

Hoca bunu bir alışveriş listesiyle anlattı. Marketten alınacakları 0, 1, 2, 3, 4, 5 diye sırayla yazdığınızı, ev arkadaşınızın gelip iki maddeyi aldığını söyleyip sildiğini düşünün. Arada boşluklar oluşur. Yeni maddeyi sona mı ekleyeceksiniz, yoksa boşluğa mı koyacaksınız?

Bu bir sorundur, çünkü diskten okuma yavaş bir işlemdir. Diskten tek bir bayt okunmaz, bir blok (4K, 64K gibi) okunur ve bir yerden okuma yapılıyorsa büyük olasılıkla devamı da okunacaktır. Bir dosyaya ait bilgiler diskte ne kadar kesintisiz dururlarsa o kadar az sayıda okumayla iş biter. Dosyanın biraz bir yerde, biraz başka bir yerde, kalanı bambaşka bir yerde olursa, özellikle dönen (rotatif) bir sabit diskte kafa bir yerden okur, öbür tarafa gidip okur, yine başka yere gider. Her geçişte zaman kaybedilir, gecikme (delay) oluşur. Bunu engellemek için boş alan yönetimi üzerinde çalışılması gereken önemli bir konudur.

### 3.2 Üçüncül depolama ve WORM

Bu sınıfa çok daha yavaş olan bant ortamları ve bir kez yazılıp çok kez okunan WORM yapıları da girer. Hocaya göre WORM eskiden çok kullanılan, sonra biraz unutulan, şimdi yeniden popüler olan bir teknolojidir. Bunun temel nedeni fidye yazılımı (ransomware) saldırılarıdır. Saldırgan sisteme girer, verileri şifreler ve "parayı gönder, anahtarı al" der. Yedek bir WORM ortamına alınmışsa saldırgan onu değiştiremez; yedekten geri dönülerek kalınan yerden devam edilebilir.

## 4. Depolama Hiyerarşisi, Hız ve Önbellekleme

### 4.1 Erişim süreleri

Depolama ortamlarının her birinin kapasitesi ve hızı farklıdır. Hoca, slaytlardaki hız ve kapasite değerlerinin hazırlandıkları anda güncel olduğunu, bir iki yıl sonra eskidiğini, ama aradaki oranların genellikle doğru kaldığını söyledi. Anlattığı mertebeler şunlardır:

| Ortam | Erişim süresi mertebesi |
|---|---|
| Yazmaç | nanosaniyenin altı |
| Önbellek | nanosaniyeler |
| Ana bellek | nanosaniyeler (önbellekten çok daha yavaş) |
| SSD | mikrosaniyeler |
| Manyetik disk | milisaniyeler |

<!-- BELİRSİZ: Slayttaki ayrıntılı hız/kapasite tablosu (1.39) kareye düşmedi; tablo hocanın sözlü anlattığı mertebelerden kuruldu. -->

Yani SSD'den manyetik diske geçerken olduğu gibi her basamakta yaklaşık $10^3$ ile çarparak ilerlenir. Hiyerarşide en verimli bölge yazmaç, önbellek ve ana bellektir. Ancak bunlardan yalnız ana bellek işletim sisteminin denetimindedir, diğerleri değildir. Bu yüzden SSD ya da manyetik disk gibi ikincil depolama birimleri ayrıca önem kazanır.

### 4.2 Yazılımsal önbellekleme ve tamponlama

Daha önce konuşulduğu gibi aslında her şey önbelleğe alınır. İşlemcideki fiziksel önbellek mekanizmasına benzer biçimde işletim sistemi ve kütüphaneler de zaman zaman yazılımsal önbellek kurar.

Hoca ekrana yazdırma örneğini verdi. C'de `printf` çağrıldığında programın çalışmak için ihtiyaç duyduğu C çalışma zamanı kütüphanesi (libc) devreye girer. Ekran çıktısı için gereken fonksiyonlar bu kütüphanededir ve onlar da arkada işletim sisteminin API'si, yani sistem çağrıları üzerinden işi yaptırır. Ama kütüphane kendi içinde optimizasyon da yapar: G/Ç zaman açısından pahalı bir iştir, bu yüzden her yazdırma isteğinde hemen yazdırmak yerine çıktıyı tamponlar, biriktirip toplu gönderir. Bu yalnız ekran için değil, dosyaya yazma için de geçerlidir. Dosyaya yazılanın hemen yazılması isteniyorsa `fflush` çağrılmalı ("sifonu çek, ne yazdıysak gitsin") ya da dosya tanımlayıcısı veya dosya göstericisi üzerinden bu dosyadaki G/Ç'nin tamponsuz olacağı belirtilmelidir.

### 4.3 "A" verisinin diskten yazmaca taşınması

Bu tür mekanizmalar bir bilginin birden fazla kopyasının oluşmasına yol açar. Slayttaki şekil (ekrandan, 00:25:00) bunu gösterir:

```text
sabit disk --A--> ana bellek --A--> önbellek --A--> donanım yazmacı
```

A değeri diskteyken ana belleğe gelir, erişildiğinde önbelleğe alınır, işlem için yazmaca gelir. Çok görevli ortamlarda, değer hiyerarşinin neresinde olursa olsun en güncel değerin kullanılmasına dikkat edilmelidir. Özellikle çok işlemcili bir ortamda başka bir işlemcide çalışan bir süreç bu değere ihtiyaç duyar ve bu arada kopyalardan biri değişmişse yapı tutarsız (inconsistent) olur. Bu yüzden çok işlemcili ortamda önbellek tutarlılığı (cache coherency) donanımda sağlanmalı, bütün işlemcilerin önbelleğinde en güncel değerin olduğu garanti edilmelidir. Slayta göre dağıtık ortamda durum daha da karmaşıktır, çünkü bir verinin birkaç kopyası olabilir.

## 5. G/Ç Alt Sistemi

G/Ç alt sisteminin (I/O subsystem) amacı, depolama dahil bütün giriş-çıkış aygıtlarının ayrıntılarını kullanıcıdan gizlemektir. Hoca bunun kötü anlamda bir gizleme olmadığını vurguladı: kullanıcı "bu dosyayı şuraya koyuyorum, aygıtın geometrisi böyle, o halde şöyle yapmalıyım" demek zorunda kalmamalı, işletim sisteminin servisleriyle işi kolayca yapabilmelidir. Bunun için G/Ç alt sistemi şunları içerir:

- Tamponlama (buffering), önbellekleme (caching) ve biriktirme (spooling) için bellek yönetimi
- Genel bir aygıt sürücüsü arayüzü (device driver interface)
- Her donanım için, kullanılabilmesi amacıyla bir sürücü (driver)

## 6. Koruma ve Güvenlik

Hoca koruma (protection) ile güvenliğin (security) aynı şey olmadığını belirtti; ayrıntılarına ilerleyen haftalarda girilecek. Slayt (ekrandan, 00:30:00) iki kavramı şöyle tanımlar:

- **Koruma:** süreçlerin ya da kullanıcıların işletim sisteminin tanımladığı kaynaklara erişimini denetleyen her türlü mekanizma.
- **Güvenlik:** sistemin iç ve dış saldırılara karşı savunulması. Hizmet engelleme (denial-of-service), solucanlar, virüsler, kimlik hırsızlığı ve hizmet hırsızlığı gibi geniş bir alanı kapsar.

### 6.1 Koruma

İşletim sistemi bir kaynak denetim yazılımıdır; bu yüzden bütün kaynakların denetimli kullanıldığından emin olmalıdır. Koruma özellikle aynı anda çalışan süreçlerle ilgilidir. Burada aynı anda çalışmak eşzamanlı (concurrent) ya da paralel olabilir:

- Tek işlemcide çoklu programlama yapılıyorsa birden fazla program bellektedir. Zaman paylaşımıyla (time sharing) işlemci zamanı dilimlere bölünür; A, B, C, D süreçleri arasında hızla geçiş yapılır ve hepsi aynı anda çalışıyormuş gibi görünür. Bu eşzamanlılıktır.
- Süreçler farklı işlemcilerde gerçekten aynı anda çalışıyorsa bu paralelliktir.

İki durumda da süreçler birbirinden yalıtılmalı, birbirini bozmamalıdır. Koruma budur.

### 6.2 Güvenlik

Güvenlik daha çok dışarıdan gelen tehditlerden ve içerideki yetkisiz erişimlerden korunmakla ilgilidir. Bir sisteme erişmek için önce kimlik doğrulamadan (authentication) geçmek gerekir: en basitinden kullanıcı adı ve şifre, ya da parmak izi gibi başka bir mekanizma.

Sistemler önce kullanıcıları birbirinden ayırır:

- Her kullanıcının bir adı ve şifresi vardır; arka tarafta ona karşılık gelen sayısal bir kimlik bulunur. Linux/Unix sistemlerde bu user ID, Windows'ta security ID'dir.
- Hangi dosyaya erişilebileceği, hangisine yalnız okuma, yazma ya da çalıştırma erişimi olduğu bu kimlik üzerinden belirlenir. Kullanıcı kimliği o kullanıcının bütün dosya ve süreçleriyle ilişkilendirilir.
- Herkes için tek tek yetki tanımlamak yerine kullanıcılar gruplara toplanır ve gruplara grup kimliği (group ID) verilir; yetkilendirme hem kullanıcı hem grup bazında yapılır. Bunların dışında kalanlar için "others" vardır.

### 6.3 Yetki yükseltme

Bazen bir kullanıcının bir uygulamayı çalıştırmak için hakkından fazlasına ihtiyacı olur. Örneğin bir servisi durdurmak ya da yeniden başlatmak, ya da kendi yazdığı uygulamanın iyi bilinen (well-known) portlardan birini kullanması gerekebilir. Bu durumda kullanıcının yetkisinin yükseltilmesi (privilege escalation) gerekir. Ancak bu herkese, her istediği anda yapılmaz; belli kurallarla yapılır. Kullanıcıdan daha yüksek yetkiye sahip bir kullanıcının bilgileri istenir ve doğru girilirse yükseltme yapılır.

> **Ders sonrası not:** Hoca iyi bilinen portları "0 ile 1024 arası" diye söyledi; iyi bilinen portlar 0-1023 aralığıdır (1024 dahil değildir).

## 7. Çekirdek Veri Yapıları

Hoca bu kısma uzun uzun girmeyeceğini, ama hatırlatmanın faydalı olacağını söyledi. Çekirdek içinde bolca veri yapısı kullanılır ve ilerleyen uygulamalarda bunlarla karşılaşılacaktır.

### 7.1 Bağlı listeler

En yaygın yapı bağlı listedir (linked list). İşletim sistemi sürekli listeler tutar: bir kaynağa kimlerin erişmek istediği, bekleme kuyruğunda kimlerin olduğu gibi bilgiler doğası gereği liste yapısına uygundur.

Liste bir dizi olarak da oluşturulabilir, ama dizide yeni eleman eklemek ya da aradan eleman çıkarmak gerektiğinde ya boşluklar kalır ya da bütün dizi üzerinde oynamak gerekir. İşletim sisteminin işi sistemin geri kalanının çalışmasını sağlamaktır; kendisi kaynak israf etmemelidir. Hoca şu örneği verdi: sistemde on bin süreç var ve bilgileri bir dizide tutuluyor. On bir bininci süreç gelince onu araya yerleştirmek için yeni bir dizi ayrılır, araya kadar olan kısım kopyalanır, yeni bilgi konur, kalanı kopyalanır. Sona eklemek de farklı değildir: on binlik diziden on bir birlik yeni bir dizi oluşturulup hepsi kopyalanır. Bu uzun ve zaman alıcı işlerdir.

Bağlı listede her verinin yanında bir adres bilgisi vardır; bu adres bir sonraki verinin nerede olduğunu gösterir.

- **Çıkarma:** Bir eleman çıkacaksa ondan önceki elemanın adresi, çıkanın sonrakini gösterecek şekilde güncellenir. Çıkan elemana referans veren bir şey kalmadığı için o silinir.
- **Ekleme:** Araya ya da sona eklemek çok fark etmez. Yeni bir eleman oluşturulur; önceki elemanın adresi yeni elemanı, yeni elemanın adresi de sonrakini gösterecek şekilde ayarlanır.

Slayttaki türler (ekrandan, 00:35:00):

- **Tek yönlü bağlı liste (singly linked list):** Her eleman kendinden sonrakini gösterir; son elemanın adres alanında null vardır.
- **Çift yönlü bağlı liste (doubly linked list):** Her eleman hem sonrakini hem öncekini gösterir; ilk elemanın geri adresi ve son elemanın ileri adresi null'dur.
- **Dairesel bağlı liste (circular linked list):** Tek yönlüdür ama son eleman başa bağlanır. Dairesel tampon (circular buffer) mantığı için kullanılır.

### 7.2 İkili arama ağacı

Ağaçlarda ortada bir değer vardır; ondan küçükler sola, büyük-eşitler sağa konarak ilerlenir. Kuralın böyle olması şart değildir. Slaytta (ekrandan, 00:40:00) kural "left <= right" olarak yazılıdır; arama başarımı en kötü durumda $O(n)$, dengeli ikili arama ağacında $O(\lg n)$'dir. Slayttaki örnek ağaç:

```text
          17
        /    \
      12      35
     /  \    /  \
    6   14  32   40
```

Ağaç iyi kurulursa çok dengeli olur; hem arama çok hızlanır hem organizasyon kolaylaşır. Sorun şudur: organizasyon neye göre yapıldıysa zamanla değişiklikler olabilir ve ağaç sağa ya da sola doğru dağılabilir. Bu yüzden ağaçların bakımı ciddi iş gerektirir.

### 7.3 Hash fonksiyonu ve hash haritası

Elimizdeki bir değeri bir yerde indekslemek gerekir; bu işi bir hash fonksiyonu yapar. Hash fonksiyonunun görevi verilen değere karşılık benzersiz olması beklenen bir indeks üretmektir. $n$ elemanlı bir harita vardır; değer verilir, fonksiyon bir indeks üretir, değer o indekse yazılır. Sonra her seferinde aynı yoldan erişilir; arama yapmak gerekmez. Bu bir anahtar-değer (key-value) yapısıdır.

Sorun şudur: hash fonksiyonu çok büyük bir olasılıklar uzayını 0'dan $n$'ye kadar küçük bir aralığa eşler. Bu yüzden iki farklı anahtar için aynı indeksin üretilmesi, yani çakışma kaçınılmazdır. Bu durumda dizinin gözlerinde tek eleman yerine bağlı liste ya da dizi tutulur.

### 7.4 Bitmap

Bitmap $n$ elemandan oluşan ve her elemanı bir şeyin durum bilgisini tutan yapıdır; bir mikrodenetleyicideki durum yazmacına (status register) benzetilebilir. Hoca işletim sisteminin bir üst seviyesinden, uygulama tarafından bir örnek verdi: $n$ tane iş parçacığınız (thread) var ve gelen bir isteği bunlardan birine yönlendireceksiniz. Hangisinin boşta olduğunu göstermek için 100 iş parçacığı varsa 100 elemanlı bir dizi tutulur; her gözde 0 (uygun) ya da 1 (meşgul) yazar. İşletim sistemi tarafında da benzer yönetimler için bitmap kullanılır.

## 8. Bilgi İşlem Ortamları ve Sanallaştırma

### 8.1 Geleneksel ve mobil ortamlar

İşletim sisteminin üzerinde çalışması beklenen geleneksel yapılar dizüstü ve masaüstü bilgisayarlardır. Tablet ve cep telefonu gibi mobil cihazlar ise kablosuz ağ üzerinden geleneksel ortama bağlanır. Slayt (ekrandan, 00:45:00) mobil cihazları akıllı telefonlar ve tabletler olarak tanımlar ve "geleneksel bir dizüstünden işlevsel farkları nedir?" sorusunu sorar.

Hocaya göre mobil cihazlarda kapsam değişir:

- Üzerlerinde farklı donanımlar vardır: GPS, jiroskop, ivmeölçer gibi. Bunlar bir dizüstü ya da masaüstünde beklenen donanımlar değildir. İşletim sistemi içindeki en basit kullanım, ekran çevrildiğinde ekranın yerleşiminin ve geometrisinin değişmesidir. Slayta göre bu ek özellikler artırılmış gerçeklik (augmented reality) gibi yeni uygulama türlerine imkân verir.
- Masaüstü ve dizüstü bilgisayarlarda ağ arayüzü sayısı sınırlıdır (bir ya da iki). Cep telefonunda ağ arayüzlerinin sayısı ve çeşidi artar (IEEE 802.11 kablosuz ya da hücresel veri ağı); bu da yönetilmesi gereken ek bir iştir.
- Slayta göre öncü sistemler Apple iOS ve Google Android'dir.

### 8.2 Dağıtık ortamlar

Dağıtık ortamda amaç, farklı özellikteki ya da yapıdaki cihazları bir arada kullanabilmek ve birlikte çalışmalarını sağlamaktır. Bu yapılar homojen değil heterojendir. Bir uçta aynı üreticiden 20 sunucu alıp birbirine bağlayarak dağıtık biçimde çalışabilirsiniz. Diğer uçta biri üniversitedeki bir sistem odasında, diğeri başka bir kurumda olan cihazları yerel alan ağı (LAN), geniş alan ağı (WAN) ya da metropol alan ağı (MAN) üzerinden bağlayıp birlikte çalıştırabilirsiniz. Burada yaygınlığı ve kullanım kolaylığı nedeniyle çoğunlukla TCP/IP kullanılır. Bunun için işletim sisteminin gerekli desteği vermesi gerekir.

### 8.3 İstemci-sunucu

İstemci-sunucu (client-server) en yaygın mimarilerden biridir. Örneğin bir web sunucusuna istemci olarak bağlanır, sunucunun yaptıklarını ya da isteğinize ürettiği tepkiyi izlersiniz. Daha uç bir örnek ince istemcilerdir (terminal PC): işlemcisi zayıf, belleği az, depolama alanı olmayan, yalnız ağ özellikleri olan ve maliyet nedeniyle tercih edilen binlerce cihaz bir kurum içinde güçlü bir sunucuya bağlanarak çalışır. Uzaktaki bir sunucudan dosya alıp oraya dosya koyduğunuz yapı da istemci-sunucudur. Bu yapıda haberleşme çoğunlukla asimetriktir: sunucu güçlü taraftır, istemci istekte bulunup cevap bekleyen taraftır.

### 8.4 Eşler arası (P2P)

Bunun alternatifi eşler arası (peer-to-peer) yapıdır (ekrandan, 00:50:00). Slayta göre P2P dağıtık sistemin başka bir modelidir ve istemci ile sunucuyu ayırt etmez: bütün düğümler eş (peer) sayılır, her biri istemci, sunucu ya da ikisi birden olabilir. Bir düğüm P2P ağına katılmalıdır: ya hizmetini ağdaki merkezi bir arama (lookup) servisine kaydeder ya da hizmet isteğini yayınlayıp (broadcast) keşif protokolüyle (discovery protocol) gelen isteklere cevap verir. Slayttaki örnekler Napster, Gnutella ve Skype gibi IP üzerinden ses (VoIP) uygulamalarıdır.

Hoca, torrent gibi yapıların da P2P olduğunu, ama bu kadar dağıtık bir yapının ilklendirilmesi, yani bir cihazın ağa girebilmesi için önce bir arama servisinden nereden başlayacağını öğrenmesi gerektiğini belirtti. Yani yine merkezi bir noktayla başlanır, sonra dağıtık olarak devam edilir.

### 8.5 Sanallaştırma

Sanallaştırmanın hangi seviyede yapıldığına bağlı olarak işletim sisteminin sağlaması gereken destek de değişir. Sanallaştırma işletim sistemine gelmeden önce, en alt seviyede, donanımda başlayabilir; donanım sanallaştırma için ek destek sağlayabilir. Hoca önceki derste konuşulanı hatırlattı: işletim sisteminin düzgün çalışması için kullanıcı modu ve çekirdek modu diye iki mod ve bir mod biti vardır; sanallaştırma işin içine girince buradaki bit sayısı artabilir. Donanımda sanallaştırma desteği varsa işletim sisteminin de sanallaştırma yazılımına bunu sunması, ayrıca kendi içinde sanallaştırma için gerekenleri yapması gerekir. Yani her seviyede işletim sistemi tarafında destek verilmelidir.

> **Hocanın vurgusu:** Hoca 1. bölümü burada bıraktı, ama bölümün derste anlatılmayan son slaytlarından da öğrencilerin sorumlu olduğunu üstüne basa basa söyledi. Slaytların ve kitabın internette bulunabileceğini belirtti.

## 9. İşletim Sistemi Yapıları: Bölüme Giriş

2. bölüm "Operating-System Structures" başlığını taşır (ekrandan, 00:55:00). Bölümün içeriği:

- İşletim sistemi servisleri
- Kullanıcı-işletim sistemi arayüzü
- Sistem çağrıları ve türleri
- Sistem programları
- İşletim sistemi tasarımı ve gerçeklenmesi
- İşletim sistemi yapısı
- İşletim sistemi hata ayıklama
- İşletim sistemi üretimi (generation)
- Sistem önyüklemesi (boot)

Hoca bu bölümde işletim sisteminin sağladığı servislerin, bu servislere erişim arayüzünün ve özellikle sistem çağrısının ne olduğu, nasıl oluştuğu ve hangi türleri olduğunun konuşulacağını söyledi. Sonra sistem programları, işletim sisteminin tasarımı ve gerçeklenmesi, bugün kullanılan ya da geçmişte kullanılmış işletim sistemlerinin özellikle çekirdek mimarilerine bakılacak.

## 10. İşletim Sistemi Servisleri

Servisler kendi içinde gruplara ayrılabilir: işletim sisteminin var olabilmesi için çok gerekli olanlar ve buna yardımcı olan, ek özellik sayılabilecek olanlar.

### 10.1 Kullanıcıya yardımcı servisler

- **Kullanıcı arayüzü (user interface):** Komut satırı arayüzü (CLI; bir kabuk), grafik kullanıcı arayüzü (GUI) ya da bazı sistemlerde toplu iş (batch) arayüzü olabilir. Batch'te işler sisteme bırakılır, devredilir.
- **Program çalıştırma:** Programın belleğe alınması, çalıştırılması, çalışmasının tamamlanması ve tamamlanırken düzgün mü hatalı mı bittiğinin denetlenmesi.
- **G/Ç işlemleri:** Çalışan programın bütün G/Ç isteklerinin karşılanması. Uygulama bir dosyaya yazmak istediğinde işletim sistemi bu erişimi yakalamalı ve alttaki G/Ç alt sisteminde gereken her şeyi yapmalıdır.
- **Dosya sistemi işlemleri (ekrandan, 01:10:00):** Dosya ve klasörleri okumak, yazmak, oluşturmak, silmek, aramak, dosya bilgisini listelemek ve izinleri yönetmek.
- **Haberleşme:** Günümüzde bilgisayarlar internet ya da intranet üzerinden başka sistemlere bağlıdır; işletim sistemi bunun için gereken yapıyı sağlamalıdır. Hiçbir yere bağlı olmayan bir bilgisayarda bile birden fazla süreç çalışır; bunlar birbirinden korunmalı ama işbirliği de yapabilmelidir. Bu yüzden süreçler arası haberleşme mekanizmaları da gerekir. Slayta göre haberleşme paylaşılan bellekle (shared memory) ya da mesaj geçirmeyle (message passing) olabilir.
- **Hata algılama:** Hatalar fiziksel olabilir; örneğin bellekte yazma ya da okuma sırasında tek bitlik ya da bit grubunda hatalar olabilir. G/Ç aygıtlarında ya da uygulamanın kendisinde (farklı bir yere erişmeye çalışması gibi) de olabilir. İşletim sistemi hatanın tipine göre gerekeni yapmalı, ayrıca hatanın nedeninin bulunabilmesi için hata ayıklama (debugging) olanakları sağlamalıdır.

### 10.2 Sistemin verimli çalışması için servisler

Slayt (ekrandan, 01:15:00) bu grubu, kaynak paylaşımı yoluyla sistemin verimli çalışmasını sağlayan işlevler olarak tanımlar:

- **Kaynak ayırma (resource allocation):** Birden fazla kullanıcı ya da iş eşzamanlı çalışırken kaynaklar (CPU döngüleri, ana bellek, dosya depolama, G/Ç aygıtları) her birine ayrılmalıdır. Erişim denetimli olmalıdır; işletim sisteminin amacına göre değişse de genelde adil ya da makul bir paylaşım beklenir.
- **Hesap tutma (accounting):** Hangi kullanıcının hangi tür kaynaktan ne kadar kullandığının takibi. Hoca bulut bilişimi örnek verdi: bir bulut sağlayıcıdan sunucu kiraladığınızda kaynağın ne kadar süre ve ne miktarda kullanıldığının arka planda tutulması gerekir. Bu bazen sanallaştırma yazılımı, bazen işletim sistemi tarafından yapılır. Daha küçük ölçekte de işletim sistemi hangi kullanıcıya ait hangi sürecin hangi kaynağı ne kadar kullandığını izleyebilmelidir.
- **Koruma ve güvenlik:** Koruma sistem kaynaklarına bütün erişimin denetimli olmasıdır; güvenlik ise dışarıdakilere karşı kullanıcı kimlik doğrulamasını gerektirir ve dış G/Ç aygıtlarını geçersiz erişim girişimlerinden korumaya kadar uzanır.

### 10.3 Servislerin genel görünümü

Hoca genel şemayı şöyle anlattı: en altta donanım, üzerinde işletim sistemi vardır. İşletim sisteminin G/Ç, dosya sistemi, haberleşme, program çalıştırma, hata algılama gibi servisleri bulunur. Bir tarafta kullanıcı arayüzleri (GUI, batch, komut satırı) vardır. En üstte kullanıcılar ve diğer programlar bulunur. Kullanıcıların ve uygulamaların bu servislerden yararlanabilmesi için sistem çağrısı (system call) yapısı kurulmuştur.

## 11. Kullanıcı Arayüzleri

### 11.1 Komut satırı arayüzü

Komut satırında işletim sisteminin yerine getirebileceği komutlar yazılarak girilir. Hocanın örnekleri:

- `ls`: içinde bulunulan klasördeki dosya ve klasörleri listeler.
- `pwd`: dosya sisteminde o an hangi noktada olunduğunu gösterir.
- `ps -ef`: kendi süreçlerinizi ve yetkiniz varsa diğer kullanıcıların süreçlerini, hangisinin ne kadar CPU zamanı ve bellek kullandığını gösterir.
- `netstat -nap`: sistemde o an etkin olan haberleşme kanallarını gösterir.

Komutların parametreleri vardır. Yalnız bilgi almak değil, dosya silmek, yeni bağlantı oluşturmak, bir servisi ya da uygulamayı çalıştırmak da mümkündür.

### 11.2 Grafik kullanıcı arayüzü

Slayt (ekrandan, 01:20:00) GUI'yi kullanıcı dostu bir masaüstü (desktop) metaforu olarak tanımlar: genellikle fare, klavye ve monitör kullanılır; simgeler (icon) dosyaları, programları ve eylemleri temsil eder; nesneler üzerindeki farklı fare düğmeleri farklı eylemlere yol açar; klasörler (folder) açılabilir. GUI Xerox PARC'ta icat edilmiştir. Hoca etkileşimin yalnız fare ve klavyeyle değil, dokunmatik ekran ve parmak hareketleriyle de olabileceğini ekledi.

Birçok sistemde hem CLI hem GUI vardır:

- Microsoft Windows, CLI "command" kabuğu olan bir GUI'dir.
- Apple Mac OS X, altında UNIX çekirdeği ve kabuklar bulunan "Aqua" GUI'sidir.
- Unix ve Linux, isteğe bağlı GUI'leri (CDE, KDE, GNOME) olan CLI sistemleridir.

## 12. Sistem Çağrıları

### 12.1 Sistem çağrısı nedir?

İşletim sisteminin sağladığı servislere erişmek için bize sunulan arayüzün adı sistem çağrısıdır; yani bir uygulama programlama arayüzüdür. Slayta göre (ekrandan, 01:25:00) sistem çağrıları:

- İşletim sisteminin sağladığı servislere programlama arayüzüdür.
- Genellikle yüksek seviyeli bir dille (C ya da C++) yazılır.
- Programlar çoğunlukla bunlara doğrudan değil, yüksek seviyeli bir API üzerinden erişir.
- En yaygın üç API: Windows için Win32 API, POSIX tabanlı sistemler (neredeyse bütün UNIX sürümleri, Linux ve Mac OS X) için POSIX API ve Java sanal makinesi için Java API.

### 12.2 Dosya kopyalama örneği

Hoca basit bir uygulama üzerinden düşünmeyi önerdi: bir dosya kopyalanacak.

1. Ekrana bilgi yazılır ve kullanıcıdan kaynak dosya adı alınır.
2. Alınan girdi değerlendirilir; hedef dosyanın adı için yine ekrana yazılıp girdi alınır.
3. Kaynak dosyanın yerinde olup olmadığı kontrol edilir; varsa açılmaya çalışılır. Belki açma yetkisi yoktur.
4. Hedef dosya oluşturulmaya çalışılır. Belki orada yetki yoktur ya da aynı adda bir dosya zaten vardır.
5. Döngüde kaynak dosyadan okunur, hedef dosyaya yazılır.

Bu adımların her biri işletim sisteminin araya girmesini, yani bir sistem çağrısını gerektirir. Doğrudan sistem çağrısı oluşturmak rahat, hızlı ya da esnek bir yol değildir. Bunun yerine işletim sistemi programlama dili için bir çalışma zamanı ortamı sağlar. Bu ortamda açmak için `open`, okumak için `read`, yazmak için `write`, kapamak için `close` gibi fonksiyonlar vardır. Bunlar sistem çağrısının önünü ve arkasını saran sarmalayıcı (wrapper) fonksiyonlardır. Örneğin `read` fonksiyonu insanın okuyabileceği seviyedeki parametreleri alır, düzenler ve sistem çağrısıyla işletim sistemine iletir.

### 12.3 Sistem çağrısının işlenmesi

Kullanıcı tarafında örneğin `open` çağrıldığında, sistem çağrısı arayüzü (yani libc üzerinden sunulan API) aracılığıyla kullanıcı modundan çekirdek moduna geçilir. Yapılması gerekenin ne olduğu şöyle bilinir: her sistem çağrısının bir numarası vardır. Fonksiyon çağrıyı yapmadan önce hangi sistem çağrısını yapacağının bilgisini yazar; çekirdek tarafı bu numaraya karşılık gelen indeksteki rutini bulur ve çalıştırır, sonra sonuç kullanıcıya döner.

Bu arayüzün güzel tarafı şudur: uygulama geliştirici işletim sisteminin içeride nasıl gerçeklendiğiyle, nereye ne yazılacağıyla uğraşmaz; arayüz bunu halleder.

### 12.4 Parametre aktarma

`read` ya da `open` gibi çağrılarda parametreler vardır: hangi dosyadan, nereye, ne kadar okunacak; hangi dosya hangi modda açılacak gibi. Bu parametrelerin sistem çağrısına, yani çekirdeğe nasıl aktarılacağı ayrı bir sorudur. Yöntemler:

- **Yazmaçlarla:** Parametreler doğrudan yazmaçlara yazılır. En hızlısıdır, ama yazmaç sayısı sınırlı olduğu için bütün parametreler her zaman yazmaçlarla aktarılamaz.
- **Bellekte blok/tablo ile:** Parametreler bellekte bir bloğa yazılır; yazmaca değerlerin kendisi yerine bu bloğun adresi yazılır. Çağrı gerçekleşince işletim sistemi adresi yazmaçtan okur ve bütün parametreleri bellekteki bölgeden alır. Hocanın aktardığına göre bu yaklaşım Linux ve Solaris'te kullanılır.
- **Yığınla:** Program sistem çağrısından önce parametreleri yığına push eder; çağrı yapıldığında çekirdek tarafı bunları pop eder.

Blok ve yığın yöntemleri, aktarılan parametrelerin sayısı ve boyutu üzerindeki sınırı ortadan kaldırır.

## 13. Sistem Çağrısı Türleri

Sistem çağrılarının çok sayıda türü vardır:

- Süreç denetimi (process control)
- Dosya yönetimi (file management)
- Aygıt yönetimi (device management)
- Haberleşme (communications): paylaşılan bellek ortamında iç haberleşme ve senkronizasyon ile ağ üzerinden haberleşme
- Bilgi bakımı (information maintenance): sistem tarih ve saatinin ayarlanması ve okunması; dosya, süreç ya da kullanıcıya ait bilginin alınması ve değiştirilmesi
- Koruma (protection): izin verme, reddetme, izinleri düzenleme gibi çağrılar

Süreç denetimi çağrıları slaytta (ekrandan, 01:30:00) şöyle listelenir:

- create process, terminate process
- end, abort
- load, execute
- get process attributes, set process attributes
- wait for time
- wait event, signal event
- allocate and free memory
- hata durumunda belleği dökme (dump memory if error)
- hataları bulmak ve adım adım çalıştırmak için hata ayıklayıcı (debugger, single step)
- süreçler arasında paylaşılan verilere erişimi yönetmek için kilitler (locks)

Dosya yönetimi için de create, delete, open, close gibi çağrılar olmalıdır. Bunlar genel metodolojidir; farklı sistemlerde farklı çağrılarla ve farklı parametrelerle gerçeklenir. Örneğin:

| İş | Windows | Unix |
|---|---|---|
| Süreç oluşturma | `CreateProcess` | `fork` |
| Dosya açma | `CreateFile` | `open` |

Parametreler farklıdır ama ana mantık aynıdır: açılacak dosyanın yolu, açılma modu verilir; verme sırası ve yöntemi değişir.

### 13.1 Standart C kütüphanesi örneği

En basit örnek, ekrana bir mesaj yazıp çıkan bir C programıdır. `printf` çağrıldığında aslında standart C kütüphanesine (libc) bir çağrı yapılır. Kütüphane arkada ilgili sistem çağrısını çalıştırır, sonucu alır ve kullanıcı programına geri döndürür.

## 14. Örnek Yapılar: MS-DOS ve FreeBSD

Hoca bu slaytların biraz ani bir geçiş olduğunu, ama işletim sistemlerinin en ilkel örneklerinden bugüne gelişimini karşılaştırmak için iyi olduğunu söyledi.

### 14.1 MS-DOS

Slayttaki (ekrandan, 01:35:00) bellek şekli iki durumu gösterir:

```text
(a) Sistem açılışında        (b) Program çalışırken
+------------------+         +------------------+
|   free memory    |         |   free memory    |
|                  |         +------------------+
|                  |         |     process      |
+------------------+         +------------------+
| command          |         | command          |
| interpreter      |         | interpreter      |
+------------------+         +------------------+
|      kernel      |         |      kernel      |
+------------------+         +------------------+
```

Slayttaki özellikler: tek görevlidir (single-tasking); sistem açılınca kabuk çağrılır; program çalıştırma yöntemi basittir ve süreç yaratılmaz; tek bellek alanı vardır; program çekirdek dışındaki her şeyin üzerine yazılarak belleğe yüklenir; program çıkınca kabuk yeniden yüklenir.

Hoca şekildeki ince ayrıntıya dikkat çekti: (a) ve (b)'de komut yorumlayıcının (mavi alan) boyutu farklıdır ve bu bir hata değil, bilerek yapılmıştır. MS-DOS'ta komut yorumlayıcı iki parçadan oluşur: bir kısmı sabit olarak bellekte kalır, bir kısmı dinamiktir. Bellek sınırlıdır ve çekirdek ile komut yorumlayıcı da orada durduğu için üstte kalan alan daha da sınırlıdır. Bir program daha fazla yere ihtiyaç duyarsa komut yorumlayıcının çıkarılabilen kısmı bellekten atılır ve çalıştırılabilecek programın boyutu büyür. Buna ihtiyaç duyulmasının nedeni sanal belleğin olmamasıdır. Program çalışıp bitince bellekten çıkar, kalan kısım eksik kısmı geri yükler ve sistem çalışmaya aynen devam eder.

### 14.2 FreeBSD

FreeBSD (ekrandan, 01:40:00) çok görevli (multitasking) bir Unix türevidir. Slayttaki bellek şekli aşağıdan yukarıya şöyledir:

```text
+------------------+
|    process D     |
+------------------+
|   free memory    |
+------------------+
|    process C     |
+------------------+
|   interpreter    |
+------------------+
|    process B     |
+------------------+
|      kernel      |
+------------------+
```

Slayttaki özellikler: kullanıcı oturum açınca kullanıcının seçtiği kabuk çağrılır; kabuk süreç oluşturmak için `fork()` sistem çağrısını çalıştırır; programı sürece yüklemek için `exec()` çalıştırılır; kabuk sürecin bitmesini bekler ya da kullanıcı komutlarıyla devam eder. Süreç bir çıkış koduyla biter: kod $= 0$ hatasız, kod $> 0$ hata kodudur.

Hoca bunu şöyle anlattı: B, C ve D'nin ayrı ayrı çalıştırılabilmesi gerekir. Bir program için komut girildiğinde yorumlayıcı `fork` ile kendisinin bir kopyasını oluşturur; böylece iki yorumlayıcı olur. Yeni oluşan kopyanın içine `exec` ile çalıştırılacak programın bilgisi yüklenir. Hoca bunu, Matrix filmindeki Ajan Smith'in kopya çıkarıp kopyayı değiştirmesine benzetti.

Bu yapıda bellek tek bir bütün değil, parça parça hale gelir. Birden fazla süreç aynı anda bellekte olabilir ve bu çok etkilidir. Ama sorunlar da vardır: C gidip yerine daha küçük bir E gelirse arada boşluk kalır; D gidip yerine başka bir süreç gelince yine boşluk kalır. Bellek yönetiminin çözmesi gereken bu sorunlara ders kapsamında bakılacak.

## 15. Sistem Programları

Sistem programlarının sınıflandırılmasının kesin bir sonu ve sınırı yoktur; kitap da bunları kategorilere ayırarak anlatır. Hoca haberleşme ya da dosya işlemleri için kullanılan temel uygulamalara sistem programı denebileceğini söyledi. Örnekler:

- Dosya oluşturma, silme, kopyalama, yeniden adlandırma gibi temel işlemler.
- Bir dosyanın içinde değişiklik yapmayı sağlayan bir metin düzenleyici. Unix sistemlerde bu genellikle vi'dır; bugün geliştirilmiş sürümü vim olarak bilinir. Hoca vi'ı öğrenmeyi tavsiye etti: vi kullanabilen biri hangi sunucuya bağlanırsa bağlansın rahatça çalışabilir.
- Haberleşme programları: ağ kartlarının durumunu görmek için Linux'ta `ifconfig -a` (MAC adresi, IP adresi, arayüzün açık/kapalı durumu, hata sayısı), Windows'ta `ipconfig`; bağlantı sorunlarını tespit etmek için `ping` ve `traceroute` gibi araçlar.

## 16. İşletim Sistemi Tasarımı ve Gerçeklenmesi

Slayt (ekrandan, 01:45:00) şunları söyler: işletim sisteminin tasarımı ve gerçeklenmesi "çözülebilir" değildir ama bazı yaklaşımlar başarılı olmuştur; farklı işletim sistemlerinin iç yapısı çok farklı olabilir; tasarım hedefler ve gereksinimler tanımlanarak başlar; tasarım donanım ve sistem türü seçiminden etkilenir.

Hoca bunu şöyle açtı: tasarım çözülen bir problem değil, bir yere yakınsanan bir problemdir.

- Önce amaç belirtilmelidir. Örneğin gerçek zamanlı bir sistem isteniyorsa, hard real-time mı soft real-time mı olacağı ve hangi açıdan hard ya da soft olacağı belirlenmelidir.
- Üzerinde çalışılacak donanım belirleyicidir. Zamanlayıcı (timer) olmadan işletim sistemi düşünülemez, ama zamanlayıcının çözünürlüğü işletim sisteminin hedefleriyle uyuşmayabilir.

Hedefler kullanıcı açısından ve sistem açısından farklıdır:

- **Kullanıcı hedefleri:** Sistem kullanışlı, kolay öğrenilir, güvenilir, güvenli ve hızlı olmalıdır. Hoca örnek olarak, kullanıcının sık sık mavi ekran veren ya da en küçük programı çalıştırmak için 40 parametre isteyen bir sistemi, ya da güçlü bir bilgisayarda her tıklamadan sonra iki saniye beklemeyi kabul etmeyeceğini söyledi.
- **Sistem hedefleri:** Sistem tasarlaması, gerçeklemesi ve bakımı kolay; esnek, güvenilir, hatasız ve verimli olmalıdır. Tasarımda neyin öne alındığı (en esnek olması mı, her koşulda güvenilir olup hata yapmaması mı) önemlidir.

Hoca bunun birçok yerde görüleceğini söyledi ve kilitlenmeyi (deadlock) örnek verdi: kilitlenme kitapta bir bölüm boyunca, sayfalarca anlatılır; ama gelinen noktada pratikte "kilitlenme olursa kullanıcı halleder, süreçlerden birini sonlandırır, sorun çözülür" yaklaşımı benimsenmiştir.

### 16.1 Mekanizma ve politika

Tasarımda sık geçecek ve birbirinden ayrılması gereken iki kavram vardır:

- **Mekanizma (mechanism):** Bir şeyi yapmanın yolu, yani nasıl yapılacağı.
- **Politika (policy):** Neyin ne zaman yapılacağına karar verilmesi.

Hoca, işletim sistemlerinin nasıl ve ne kullanılarak gerçeklendiğine sonraki derste bu noktadan devam edileceğini söyledi.

## Dersin Toparlaması

Bu derste 1. bölümün kalan konuları tamamlandı. İşletim sisteminin depolama ortamlarının farklılıklarını dosya sistemiyle gizlediği, diskte boş alan yönetimi, alan ayırma ve disk zamanlamanın neden önemli olduğu, depolama hiyerarşisinde erişim sürelerinin kabaca her basamakta bin kat arttığı ve aynı verinin birden çok kopyası olduğunda tutarlılığın nasıl sorun olduğu görüldü. G/Ç alt sisteminin donanım ayrıntılarını gizlemesi, koruma ile güvenlik arasındaki fark, kullanıcı ve grup kimlikleri ile yetki yükseltme, çekirdekte kullanılan bağlı liste, ağaç, hash haritası ve bitmap yapıları ile mobil, dağıtık, istemci-sunucu, P2P ve sanallaştırma ortamları konuşuldu.

2. bölümde işletim sistemi servisleri (kullanıcıya yardımcı olanlar ve sistemin verimli çalışmasını sağlayanlar), CLI ve GUI arayüzleri, sistem çağrısının bir API olarak nasıl çalıştığı, numarayla tablodan bulunması, parametrelerin yazmaç, bellek bloğu ya da yığınla aktarılması ve sistem çağrısı türleri anlatıldı. MS-DOS'un tek görevli yapısı ile FreeBSD'nin `fork`/`exec` tabanlı çok görevli yapısı karşılaştırıldı, sistem programlarına ve tasarım hedeflerine değinildi, mekanizma-politika ayrımıyla ders bitti. Sonraki derste işletim sistemlerinin gerçeklenmesi ve yapısıyla devam edilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
