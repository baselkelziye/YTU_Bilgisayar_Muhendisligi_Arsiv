# Ders 14 Genişletilmiş Notu: Ana Bellek Yönetimi: Adres Bağlama, Swapping, Bitişik Tahsis, Segmentasyon ve Sayfalama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Çerçevesi ve Ana Belleğin Rolü
- 2. Koruma: Base ve Limit Register
- 3. Adres Bağlama (Address Binding)
- 4. Mantıksal ve Fiziksel Adres, MMU
- 5. Statik ve Dinamik Bağlama
- 6. Swapping
- 7. Bitişik Bellek Tahsisi
- 8. Parçalanma ve Sıkıştırma
- 9. Segmentasyon
- 10. Sayfalama
- 11. TLB ve Etkin Erişim Süresi
- 12. Sayfalamada Koruma ve Paylaşılan Sayfalar
- 13. Sayfa Tablosunun Yapısı
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Çerçevesi ve Ana Belleğin Rolü

Bu derste kitabın 8. bölümü, "Main Memory" işlendi (ekrandan, 00:10:00). Sonraki bölüm olan sanal bellek (9. bölüm) için yalnız giriş bağlantısı kuruldu. Hoca konuyu tarihsel sırayla anlattı: önce base/limit register, sonra relocation ve MMU, sonra bitişik tahsis, segmentasyon ve en sonda sayfalama. Dersin başında iki benzer terime dikkat çekti: zamanda süreklilik ve mekânda (fiziksel adreslerde) süreklilik. Bellek yönetiminde "contiguous" sözcüğü ikinci anlamda, yani adreslerin fiziksel olarak arka arkaya gelmesi anlamında kullanılır.

### 1.1 Programın tamamı bellekte olmalı

Sanal bellek ortaya çıkana kadar uzun süre geçerli olan temel kural şuydu: bir programın çalışabilmesi için tamamının bellekte olması gerekir. Program 10 KB da olsa çok büyük de olsa durum değişmez. Bu kural bu derste anlatılan yöntemlerin hiçbirinde kalkmaz; ancak sanal bellekle kalkar.

### 1.2 İşlemcinin doğrudan eriştiği birimler

İşlemcinin doğrudan erişip üzerinde işlem yapabildiği iki depolama birimi vardır: register seti ve ana bellek (ekrandan, 00:20:00). Cache aradadır, ama işlemci cache'e ayrıca load ya da store yapmaz. İşlemci register'lara ya da belleğe erişir; cache bu erişimin arasına saydam biçimde girer ve sonucun daha hızlı gelmesini sağlar.

Bellek tarafına bakarken hoca, diğer çevre birimlerinde olduğu gibi bir bellek denetleyicisi (memory controller) varsaymayı önerdi. Denetleyici işlemciden sürekli istek alır. Her istekte bir adres ve bir veri kısmı vardır: okumada adres gönderilir ve veri geri döner; yazmada adres ve veri birlikte gönderilir.

### 1.3 Hız farkı

Register erişimi en fazla bir saat çevriminde olur; çoğu zaman bütün register seti tek çevrimde okunabilir. Bellek erişimi ise birçok çevrim sürer ve işlemciyi bekletir (stall). Hoca örnek olarak 2004'te bir Pentium işlemcinin 3,8 GHz'de çalışabildiğini, aradan geçen sürede bellek birimlerinin bu hıza yaklaşamadığını söyledi. Bu yüzden işlemci ile bellek arasına mutlaka cache konması gerekir.

### 1.4 Koruma

Süreçler adres alanı bakımından birbirinden yalıtılmıştır. Aynı kullanıcının iki süreci bile işletim sisteminin tanımladığı yöntemler dışında birbirinin belleğine erişemez. Bu yüzden bellek yönetiminin bir görevi de korumadır.

> **Hocanın vurgusu:** Bu güvenlik (security) değil, korumadır (protection). İzinsiz okuma ve izinsiz her türlü erişimin engellenmesi demektir.

## 2. Koruma: Base ve Limit Register

Çoklu programlamalı bir ortamda bellekte birden fazla süreç vardır. Hoca önce MS-DOS gibi tek programlı sistemleri hatırlattı, ama bu ders için çoklu programlama varsayıldı. Örnekte bellek 0 adresinden 1 MB'a (1024 K) kadar uzanır. Hoca birimin MB, GB ya da TB olmasının kavramı değiştirmediğini belirtti.

Slayttaki örnekte üç süreç vardır. Ortadaki süreç (B) 300040 adresinden başlar ve göreli sınırı 120900'dür. Yani B süreci 300040 ile 300040 + 120899 = 420939 arasındaki adreslere erişebilir.

İlk işlemci mimarileri bunun için iki özel register tanımlamıştır: **base register** (başlangıç adresi) ve **limit register** (uzunluk). Hoca base register'ın, gerçek kipte çalışan Intel mimarisindeki segment register'a karşılık geldiğini söyledi. Intel 8086/8088'de her segment otomatik olarak 64 KB ile sınırlıdır, yani ayrıca limit verilmez. Intel, base register sayısını artırıp limit kısmını basitleştirmiştir. Özgün yapıda ise limit register belleğin sonuna kadar değer alabilir.

### 2.1 Donanımsal adres koruması

İşlemciden çıkan her bellek erişiminde iki karşılaştırma yapılır (ekrandan, 00:25:00):

```text
CPU --adres--> [adres >= base ?] --evet--> [adres < base + limit ?] --evet--> bellek
                     |hayır                         |hayır
                     v                              v
          işletim sistemine trap (adresleme hatası)
```

Trap yazılımla üretilen bir kesmedir. Burada erişimi geçersiz bulan işlemci ya da bellek denetleyicisindeki donanım birimi kesme oluşturur. Hoca bunu modern işletim sistemlerinin temelini oluşturan donanım özelliklerinden biri olarak tanımladı: bir sürecin kendisine ayrılmış bellek alanı dışına erişiminin donanım düzeyinde engellenmesi.

## 3. Adres Bağlama (Address Binding)

### 3.1 Problem

Örnekteki süreçler 256000, 300040 ve 420940 adreslerinden başlıyordu. Bir programı çalıştırmak için oluşturulacak sürecin bellekte hangi adreste yer alacağı önceden bilinmez; bellekteki boşluk durumuna göre herhangi birinden başlayabilir. Programı yazan kişi ya da derleyici de bunu bilemez. Ama derleyicinin kod üretebilmesi, komutların değişkenleri adresleyebilmesi ve global değişkenler için bir adres vermek gerekir.

En akıllıca seçim bütün programların **0 adresinden** başlamasıdır. Böylece programdaki bütün adresler 0'a göre bağıl olur. Program gerçek sistemde 1000 adresinden başlatılırsa bütün adreslere 1000 eklemek yeter. Program 1234 gibi farklı bir adrese göre derlenmiş olsaydı önce aradaki farkı hesaplamak, sonra toplamak gerekirdi.

Derleyiciye bütün adres başvurularını 0'a göre üretmesi söylenir. Bu bağıl adreslerin yerinin sonradan değiştirilebilmesine **relocatable** (yeniden yerleştirilebilir) denir. Süreç oluşturulup belleğe yüklenirken adreslerin sürecin gerçek konumuna göre güncellenmesine **binding** (bağlama) denir.

### 3.2 Bağlamanın üç anı

- **Derleme zamanı (compile time):** Normal programlarda istenmez. Ama bazı adresler değiştirilemez: Intel mimarisindeki kesme servis yordamı adresleri (kesme vektörleri), reset kesmesi, maskelenemeyen kesme (NMI), yazılım kesmesi `int 21h`. Bir mikrodenetleyicide de 8 bitlik G/Ç portu ya da analog-dijital çevirici portu gibi adresler sabittir. Bu adreslere **mutlak adres** denir. Gömülü sistem, sistem yazılımı ya da işletim sistemi gibi donanımla doğrudan etkileşen yazılımlarda bağlama derleme zamanında yapılabilir.
- **Yükleme zamanı (load time):** Süreç belleğe yüklenirken **loader** adlı ara program komutları tek tek tanır. Belleğe başvuran komutların ikili karşılığını bildiği için yanlarındaki adresleri bulur ve relocation yapar. Loader'a ne kadar kaydıracağı bilgisi verilmelidir.
- **Çalışma zamanı (execution time):** Programdaki bazı başvurulara hiç ihtiyaç olmayabilir. Örneğin kullanıcı hata yapmazsa hata mesajlarının tablosuna hiç başvurulmaz; kullanıcının seçimine bağlı bazı özellikler hiç tetiklenmez. Bu durumda tetiklenene kadar gerçek adresin belirlenmesine gerek yoktur.

> **Hocanın vurgusu:** Relocation ofseti her zaman pozitiftir, çünkü program 0 adresine göre derlenmiştir.

Çalışma zamanı bağlama bugün çok yaygındır: Unix dünyasında **shared object** (`.so` uzantılı), Windows dünyasında **DLL** (Dynamic Link Library) olarak geçer. Matematik ya da thread kütüphanesi sistemde yüklü olsa da program sinüs, kosinüs gibi bir fonksiyonu çağırmıyorsa ya da thread kullanmıyorsa kütüphane sürecin adresleriyle ilişkilendirilmez. C çalışma zamanı kütüphanesi ise bir istisnadır: o olmadan süreç ayağa kalkamaz.

> **Ders sonrası not:** Hoca Windows karşılığını "Dynamic Load Library" diye söyledi; DLL'nin açılımı büyük olasılıkla "Dynamic Link Library"dir.

## 4. Mantıksal ve Fiziksel Adres, MMU

### 4.1 Tanımlar

> **Hocanın vurgusu:** Sonraki bellek yönetimi konularını ve özellikle sanal belleği anlayabilmek için bu noktanın "cidden iyi anlaşılması" gerekir.

Programdan çıkan, derleme sırasında üretilmiş adres; derlemede mutlak adres kullanılarak, yüklemede relocation ile ya da çalışmada dinamik bağlama ile değiştirilebilir. Bu yüzden işlemcinin komutları çalıştırırken ürettiği adreslerin tamamına **mantıksal (logical) adres** denir. Mantıksal adres **sanal (virtual) adres** ile aynı şeydir. Belleğin adres bacaklarında görünen adres ise **fiziksel (physical) adres**tir (ekrandan, 00:35:00).

Mikrodenetleyici gibi basit yapılarda ya da tek programın çalıştığı ortamlarda mantıksal ve fiziksel adres eşittir. Ama üç program çalışıyorsa üçü de 0'a göre derlenmiş, belleğe farklı adreslerden yüklenmiştir. Üçü de kendi adreslerini 0'a göre varsayarak değişkenlerine erişir; belleğe giderken biri 256 bin, biri 300 bin, biri 400 bin civarı bir ofsetle gider.

Slayttaki ifade şudur: derleme ve yükleme zamanı bağlamada mantıksal ve fiziksel adres aynıdır; çalışma zamanı bağlamada farklıdır. Bu durumda mantıksal adres uzayı (programın ürettiği bütün mantıksal adresler) ile fiziksel adres uzayı farklı olabilir.

**Soru:** Bir öğrenci, oyunlarda kullanılan ve başka programların bellekteki değerlerini değiştirebilen bir programın (Cheat Engine) bunu nasıl yaptığını sordu. **Cevap:** Hocalar önce programı tanımadıklarını söyledi, sonra açıkladılar: böyle bir araç büyük olasılıkla yerel bilgisayarda root ya da yönetici yetkisiyle çalıştırılıp başka bir sürece bağlanır (attach). Bir kullanıcının kendi başka sürecine erişmesi teknik olarak mümkündür; debugger da bunu yapar. Ama aynı düzeydeki başka bir kullanıcının sürecine müdahale edilemez. Hoca bu sorunun derste anlatılan donanım düzeyindeki bellek yönetimiyle doğrudan ilgisi olmadığını vurguladı.

### 4.2 Bellek Yönetim Birimi (MMU)

Modern sistemlerde mimariye bir **Memory Management Unit (MMU)** eklenir. Görevi mantıksal (sanal) adresleri fiziksel adreslere çevirmektir. MMU bağlamında "logical" yerine "virtual" sözcüğü daha sık geçer.

Hoca gerçek kipteki Intel mimarisini örnek verdi: orada dört relocation register vardır, ama öğrenciler bunları **segment register** (CS, DS, SS, ES) olarak öğrenmiştir. Adresleme bu register'lara göre yapılır. Örneğin `bx` indis olarak kullanılınca işlemci adresi DS'ye göre hesaplar; `bp` ile erişilince, açıkça belirtilmese bile SS'ye göre hesaplar. Yani bir sürecin adres alanı kod, veri, yığın ve ek (extra) alanlardan oluşur ve her biri bir relocation register'a göre adreslenir.

En basit MMU'da CPU'dan çıkan her mantıksal adrese relocation register'daki değer eklenir. Slayttaki örnek (ekrandan, 00:45:00):

- Relocation register: 14000
- Mantıksal adres: 346
- Fiziksel adres: 14000 + 346 = 14346

Bu bir **doğrusal (linear) eşleme**dir, çünkü yalnız toplama yapılır. Doğrusal olmayan eşlemeler de vardır (sayfalama bunlardan biridir). Bu yapıyla programın 256000'den mi 300040'tan mı yüklendiğinin önemi kalmaz; önemli olan relocation register'daki değerdir.

Hoca süreç kontrol bloğunu (PCB) hatırlattı: bir süreçten diğerine geçerken relocation register'ın değeri değiştirilmelidir. Bu yüzden bu değer PCB'de tutulur.

## 5. Statik ve Dinamik Bağlama

Bağlama zamanında birleştirme yapılırken iki kavram vardır: yükleme (loading) ve bağlama (linking). Relocation ve program parçalarının birleştirilmesi derleme ya da yükleme zamanında yapılıyorsa buna **statik bağlama** denir.

Örnek: programda yalnız kosinüs kullanılıyor ve matematik kütüphanesinde 100 fonksiyon var. Statik bağlamada kütüphanenin tamamı programa eklenir, program büyür. Kütüphaneden yalnız gerekli fonksiyonu alıp gerisini dışarıda bırakmak mümkün değildir. Kütüphane 1 MB ise ve böyle 100 program aynı anda çalışıyorsa bellekte gereksiz yere 100 MB harcanır.

Alternatif **dinamik bağlama**dır:

- Kütüphanenin bir rehberi (directory) vardır. Rehberde hangi fonksiyonun hangi adreste başladığı yazar; fonksiyonlara adlarıyla erişilir.
- Programda sinüse başvuru vardır ama adresi o anda bilinmez. Derleyici, bağlayıcıyı bu adresi çözmeye zorlayacak, normalde kullanılmayan özel bir adres üretir.
- Program çalışırken bu adrese gelinince adresleme hatası üretilmez. Adının neye karşılık geldiği bilindiği için kütüphaneden gerçek adres alınır ve programa aktarılır.

Böylece kütüphane bellekte bir kenarda durur ve program yalnız ihtiyaç duyduğu fonksiyonu kullanır. Bu yapıya shared library ya da shared object denir.

Slayttaki dinamik yükleme maddeleri de aynı fikri anlatır: yordam çağrılana kadar yüklenmez, kullanılmayan yordam hiç yüklenmez ve bu, nadir durumları ele alan büyük kod parçaları için yararlıdır (ekrandan, 00:45:00).

## 6. Swapping

### 6.1 Tanım

Hoca orta vadeli zamanlamada (medium-term scheduling) konuşulan swapping'i hatırlattı. Uzun süre G/Ç yapacak ya da başka bir sürecin çıktısını bekleyecek bir süreç, belleği daha iyi kullanmak için ikincil belleğe, yani diske aktarılır:

- PCB bellekte kalır, sürecin durumu "swap out edilmiş" olarak işaretlenir.
- Sürecin belleği olduğu gibi diske yazılır (**swap out**).
- Beklenen olay gerçekleşince (G/Ç bitince ya da diğer süreçten girdi gelince) süreç hazır kuyruğuna alınacağı zaman diskten belleğe geri okunur (**swap in**).

Amaç o anda değerli olan belleği başka bir sürecin kullanımına açmaktır. Öncelik tabanlı zamanlamada yüksek öncelikli bir süreç gelir ve bellek yoksa, her şeye hazır olmasına rağmen yalnız önceliği düşük olduğu için bir süreç dışarı çıkarılabilir. Bu duruma **roll out, roll in** denir. Diskte kullanılan alana **backing store** denir; kalıcı olmalıdır ve bellekten yavaştır.

### 6.2 Relocation ile ilişkisi

Relocation register ve MMU yoksa swap out edilen süreç geri alınırken loader'ın bütün adreslerin üzerinden yeniden geçmesi gerekir. Hoca bunu "felaket" bir zaman kaybı olarak nitelendirdi. MMU varsa yalnız yeni başlangıç adresi relocation register'a yazılır; tek bir değer güncellenir ve geriye yalnız diske yazma ve diskten okuma maliyeti kalır.

### 6.3 Neden hâlâ istenmez

Swapping'de sürecin belleğinin bir kısmı değil, tamamı dışarı yazılıp tamamı geri alınmalıdır. Bu yüzden Unix ve türevleri, Windows ve macOS'ta swapping kodu bulunsa da normalde devre dışıdır; bellek doluluğu belirli bir yüzdeyi aşınca devreye girer ve oran eşik altına inince normale döner (ekrandan, 01:00:00).

Hoca bunun etkisinin en çok Windows'ta, özellikle SSD öncesi dönen disklerde görüldüğünü söyledi: çok program açılıp bellek tükenmeye yaklaşınca kullanıcı diskle bir şey yapmadığı hâlde yoğun disk G/Ç'si başlar. Windows'taki eşiğin %80 mi %85 mi olduğunu net hatırlamadığını belirtti. Örneğin 16 GB bellekte %80 eşiği 12 GB'a denk gelir; son 4 GB'ı kullanmak isterken sistem sürekli swap yapar ve neredeyse kullanılamaz hâle gelir.

### 6.4 Sayısal örnek

Hoca değerlerin güncel olmadığını, ama oranların doğru olduğunu belirterek şu örneği verdi:

- Verilen: süreç boyutu 100 MB, disk yazma hızı 50 MB/s.
- Swap out süresi: 100 / 50 = 2 s. Sürecin tamamı yazılmak zorundadır.
- Aynı boyutta bir süreci içeri almak (swap in): 2 s.
- Toplam: 4 s boyunca bellek kullanılamaz.

Zaman dilimleri (time quantum) mikrosaniye düzeyinde olduğu için saniye ile mikrosaniye arasında yaklaşık 1 milyon kat fark vardır.

Slaytta ayrıca bekleyen G/Ç'si olan sürecin swap out edilemeyeceği (G/Ç yanlış sürecin belleğine yapılır) ya da G/Ç'nin önce çekirdek alanına alınıp sonra aktarılması (double buffering) gerektiği yazar (ekrandan, 01:00:00).

### 6.5 Kendi tamponlamasını yapan uygulamalar

Bir veritabanı yönetim sistemi (ör. SQL Server) çok miktarda disk okuması ve yazması yapar ve okuduklarını kendisi tamponlar. İşletim sistemi de aynı veriyi tamponlarsa bellekte iki kopya oluşur ve bellek kötü kullanılır. Bu tür uygulamalarda işletim sisteminin tamponlama yapmaması, hatta diskin doğrudan uygulamanın denetimine verilmesi çoğu zaman daha uygundur. Mobil sistemlerde swapping slaytı derste atlandı.

## 7. Bitişik Bellek Tahsisi

### 7.1 Bitişiklik kısıtı

Bitişiklik (contiguity), bir programın yüklenmesi için 10 MB gerekiyorsa bu 10 MB'ın fiziksel adreslerinin tamamen arka arkaya olması demektir; arada atlama ya da bölünme olamaz. Hoca bunu çok önemli bir kısıt olarak niteledi.

### 7.2 Limit register'ın mantıksal adrese taşınması

İşlemciden çıkan adresler mantıksal ve 0'a göre üretiliyorsa limit register'ın fiziksel adreslerle ilgisi kalmaz. Limit register doğrudan mantıksal adresi denetler: 10 MB'lık bir programda en büyük adres 10 MB sınırının içinde kalmak zorundadır. Adres limitten küçükse relocation yapılır, yani fiziksel adrese eşlenir.

Hoca burada "işin hileli, mühendislikle güzel çözüm üretilen kısmına" yaklaşıldığını söyledi. Mantıksal adresler bir bütündür; 0 ile bir üst sınır arasındadır ve bitişiktir. Bu kısıt kaldırılmaz. Sorulan soru şudur: fiziksel adresler de bitişik olmak zorunda mı? Relocation doğrusal yapılmasa farklı eşlemeler yapılabilir mi? İlk araştırmacılar bu soruya adım adım ilerlemiş ve önce mantıksal blok neyse fiziksel karşılığının da aynı boyutta bitişik bir blok olması gerektiğini varsaymıştır. Doğrusal eşlemenin önemi, toplamanın erişim hızını neredeyse hiç etkilememesidir.

İkinci hoca, bellek alanlarının 256 KB'lık bitişik olmayan parçalar hâlinde olduğu bir mikrodenetleyici örneğini anlattı. Derleyici bu mimariyi bilmediği için bir dizinin bir parçası bir 256 KB'lık bölgede kalınca indis erişimi başa sarıyor ve erişilmemesi gereken yere yazıyordu. Ders: donanımda bir şeyin çözülmesi yetmez; işletim sistemi ve derleyici gibi yazılımların da bunu desteklemesi gerekir.

### 7.3 Çoklu bölümlü tahsis

Tarihte single contiguous, fixed contiguous gibi birçok yöntem denenmiştir; değişken boyutlusu da ana bilgisayarlarda kullanılmıştır. Slaytta anlatılan yöntem **dinamik (değişken) bitişik tahsis**tir: bölümlerin (partition) boyutu çalışmaya göre değişir ve birden fazla bölüm vardır. Bölüm, fiziksel adresler cinsinden bitişik bir bloktur; Türkçede bazen "bölüt" denir.

Slayttaki örnekte bellekte işletim sistemi ve 5, 8, 2 numaralı süreçler vardır. 8 numaralı süreç bitince yerinde bir boşluk (**hole**) kalır; 5 ve 2 çalışmaya devam eder. İşletim sistemi bu boşluğu yeni süreçlere kullandırmalıdır. Bunun için dolu alanları (üzerine ikinci süreç koymamak için) ve boş alanları boyutlarıyla birlikte izlemelidir.

### 7.4 Boşluk seçme stratejileri

Slaytta problem şöyle sorulur: n boyutlu bir istek boş boşluklar listesinden nasıl karşılanır? (ekrandan, 01:30:00)

- **First-fit:** Yeterince büyük olan ilk boşluk kullanılır. Kalanın ne kadar olduğuna bakılmaz. Örnek: 10 MB gerekiyor, listenin başındaki boşluk 100 MB; 10 MB kullanılır, 90 MB kalır.
- **Best-fit:** Geriye en az alan bırakan, yani yeterli olan en küçük boşluk seçilir. Boşluklar küçükten büyüğe sıralı tutulursa ikili arama (binary search) kullanılabilir; aksi hâlde bütün liste taranır.
- **Worst-fit:** En büyük boşluk seçilir. Fikir, geriye başka bir sürece yetecek kadar büyük bir alan kalmasıdır. Bütün liste taranmalıdır.

Best-fit o kadar küçük boşluklar bırakır ki bunlar birleşseler bir süreci çalıştırabilecekken dağınık oldukları için işe yaramaz. Ancak simülasyonlar, kâğıt üzerindeki değerlendirmeden farklı sonuç verir.

> **Ders sonrası not:** Hoca bir yerde "worst-fit'in ve best-fit'in worst-fit'e göre başarılı olduğunu" dedi; slayttaki doğru ifade "first-fit ve best-fit, hız ve bellek kullanımı bakımından worst-fit'ten daha iyidir" şeklindedir (ekrandan, 01:30:00).

## 8. Parçalanma ve Sıkıştırma

### 8.1 Dış ve iç parçalanma

Hangi strateji uygulanırsa uygulansın geride bir parça kalır; buna **fragment** denir. Sürece ayrılan alanın dışında kaldığı için bu duruma **dış parçalanma (external fragmentation)** denir.

**İç parçalanma (internal fragmentation)** ise ayrılan alanın içinde kalan kullanılmayan kısımdır. Bellek 2'nin kuvvetleri cinsinden ayrılırsa indis ve adres hesapları kolaylaşır. 1000 bayt gerekiyorsa 1024 bayt ayrılır ve 24 bayt kullanılmadan kalır.

> **Hocanın vurgusu:** İç parçalanma en aza indirilmelidir, ama asıl baş ağrıtan dış parçalanmadır. Kalan parçanın bir sonraki sürece yetip yetmeyeceği bilinmez; daha kötüsü parçalar ayrı ayrı durur ve birleşseler yetecekken ayrı oldukları için yetmez.

### 8.2 Sıkıştırma (compaction)

Bellekte farklı adreslerde boşluklar vardır ama bitişik olmadıkları için yeni süreç çalıştırılamaz. İşlemci ve bellek pahalıdır, süreç zamanı paradır. Çözüm olarak **compaction** önerilmiştir: süreçler bellekte kaydırılarak parçalar arka arkaya getirilir.

Süreci kaydırmak relocation register'ı değiştirerek kolaydır, ama maliyetler şunlardır:

- Bellekten belleğe kopyalama gerekir. Bellek işlemciye göre zaten yavaştır; hoca bunu "ayağımıza kurşun sıkmak gibi" diye nitelendirdi. Disk erişimi ya da swapping kadar yavaş değildir, ama yine de yavaştır.
- Bütün boş alanları tek bir bitişik yerde toplamak için bütün süreçler durdurulmalıdır; çalışan bir sürecin belleği kaydırılamaz.
- G/Ç yapan bir süreç varsa G/Ç denetleyicisine sonucun yazılacağı adres verilmiştir. Süreç bu sırada başka yere kaydırılırsa G/Ç bitince veri başka bir sürecin adres alanına yazılır.

Hoca aynı sorunun Java Sanal Makinesi'nde (JVM) de olduğunu söyledi: nesneler oluşturulup yok edildikçe heap delik deşik olur. Bir sonraki nesneye yetecek kadar toplam yer vardır ama bitişik değildir. Mantıksal adres uzayında diziler, nesneler ve vektörler bitişik olmak zorundadır; bu kısıt yalnız fiziksel bellek düzeyinde kaldırılabilir. Çöp toplama (garbage collection) sırasında da bütün iş parçacıkları durur.

## 9. Segmentasyon

### 9.1 Fikir

Çözüme geçmeden önce tarihsel olarak şu düşünülmüştür: sürecin belleği segmentlere bölünse mi? Bu, böl ve yönet (divide and conquer) yaklaşımıdır. Intel'deki kod, veri, yığın ve ek segmentler birebir bu durumdur. Hoca Intel'in bunu kendi başına keşfetmediğini; işletim sistemi ve donanım gelişimi sırasında yaşanan deneyim, akademik çalışmalar ve yayınlar üzerine kurulduğunu vurguladı.

Bir sürecin mantıksal adres uzayında yığın, ana program, karekök alan bir kütüphane ve başka bir alt yordam vardır. Her biri bir segmenttir. Slayttaki şekilde 1, 2, 3, 4 numaralı segmentler fiziksel bellekte 1, 4, (boş), (boş), 2, 3 sırasıyla farklı yerlere konmuştur (ekrandan, 01:40:00). Böylece bitişiklik kısıtı programın tamamından kaldırılıp segment düzeyine indirilmiştir. Kod segmenti kendi içinde bitişiktir, veri segmenti kendi içinde bitişiktir; ama dördünü arka arkaya alacak yer olmasa bile birbirinden bağımsız oldukları için farklı yerlere konabilirler.

### 9.2 Segment tablosu

İşlemci mimarisi süreç başına kaç segment destekliyorsa o kadar segment tanımı gerekir. Her segment tanımı bir base ve bir limit demektir. Segment tablosunun yeri **segment table base register (STBR)**, segment sayısı **segment table length register (STLR)** ile verilir.

Intel 8086/8088'de bu basitleştirilmiştir: bütün segmentlerin uzunluğu siz verseniz de vermeseniz de 64 KB'dır, yalnız base adres verilir (CS, SS, ES, DS register'larına değer yüklenerek; `lea`, `lss`, `les` gibi komutlarla).

Genel durumda:

- Bir segment tanımının her zaman geçerli olması gerekmez. Program bir segmenti kullanmıyorsa fiziksel belleğe eşlenmesine gerek yoktur. Bu yüzden her segment girdisinde bir **geçerlilik biti** bulunur: 0 devre dışı, 1 geçerli.
- Segmentin görevine göre izinler tanımlanabilir. Intel bunu segment register'larına ad vererek sağlamıştır: kod segmenti çalıştırma, veri segmenti okuma/yazma, yığın segmenti push/pop ve fonksiyon parametresi aktarımı içindir.

Böylece koruma tek bir base/limit çifti yerine her segmentin özelliğine göre yapılabilir hâle gelir.

### 9.3 Segmentasyon donanımı

Adres iki kısımdan oluşur: segment numarası `s` ve segment içindeki ofset `d` (displacement, ofsetle eş anlamlı). Intel örneğinde ofset 0 ile 64 KB arasındadır. Çeviri şöyle yapılır (ekrandan, 01:45:00):

```text
CPU -> (s, d)
s  -> segment tablosunda indis -> (limit, base)
d < limit ?  evet -> fiziksel adres = base + d -> bellek
             hayır -> trap: adresleme hatası
```

Hoca bu erişim yapısının günümüzde de etkin biçimde kullanıldığını söyledi.

### 9.4 Segment tablosunun yeri

Segment tablosu bellektedir. Bu, belleğe erişmek için bir kez daha belleğe erişmek demektir. Intel 8086/8088 bu performans sorununu segment sayısını (dört, her biri için ayrılmış bir register) ve limiti (64 KB) sabitleyerek ortadan kaldırmıştır; bellekten tablo bakımı gerekmez. Bu çok kısıtlayıcıdır, ama o dönem için rahatlatıcıydı; 64 KB yetmezse ikinci bir 64 KB'a geçilirdi. Hoca segmentler arası geçiş için kullanılan `setjmp`/`longjmp` kavramını hatırlattı.

## 10. Sayfalama

### 10.1 Fikir ve kitap benzetmesi

Segmentasyon bitişiklik kısıtını azalttı. Segmentlerin çok büyük olmasının yararlı olmadığı, sayılarını artırıp boyutlarını küçültmenin yararlı olduğu biliniyordu. Bu işi statik bir kurala bağlamak için **sayfa (page)** kavramı ortaya atıldı.

Hoca bunu bin sayfalık bir kitapla anlattı. Kitabın bin sayfası eninde sonunda okunacaktır, ama aynı anda değil, sayfa sayfa okunur. O an hangi sayfa açıksa önce o bitirilir. Ders kitabı gibi bir kaynakta zaman zaman ileriye ya da geriye bakmak gerekebilir, ama her durumda bir sayfadan diğerine gidilir; odak sayfa boyutundadır. Bu mantık süreçlere uygulanmıştır.

### 10.2 Çerçeve ve sayfa

- Fiziksel bellek eşit boyutlu parçalara bölünür; her birine **çerçeve (frame)** denir.
- Program (mantıksal bellek) aynı boyutta parçalara bölünür; her birine **sayfa (page)** denir.
- İşi kolaylaştırmak için sayfa boyutu çerçeve boyutuna eşittir: sayfa 4 KB ise çerçeve de 4 KB'dır.

Slayttaki maddeler (ekrandan, 01:50:00): sürecin fiziksel adres uzayı bitişik olmayabilir; böylece dış parçalanma ve değişken boyutlu parçalar sorunu ortadan kalkar. Çerçeve boyutu 2'nin kuvvetidir ve 512 bayt ile 16 MB arasındadır. Bütün boş çerçeveler izlenir. N sayfalık bir program için N boş çerçeve bulunup program yüklenir. Mantıksal adresi fiziksel adrese çevirmek için bir **sayfa tablosu** kurulur. Yedek depo (backing store) da sayfalara bölünür. İç parçalanma hâlâ vardır.

Sayfalar mantıksal adres uzayında, çerçeveler fiziksel adres uzayındadır. Problem bir sayfayı bir çerçeveye eşlemeye indirgenir. Örnek: sayfalar 4 KB ve program 100 KB ise 100 / 4 = 25 sayfa gerekir; bellekte 25 boş çerçeve bulmak yeter. Programın tamamının bellekte olması kısıtı hâlâ sürmektedir, ama bellek eşit parçalara bölündüğü için bulunan her boş çerçeve işe yarar.

> **Hocanın vurgusu:** Programdaki sayfa sayısı bellekte gereken çerçeve sayısına eşittir. Böylece dış parçalanma ortadan kalkar; boşta olan her parça kullanılabilir. Bu çok önemlidir.

### 10.3 Adres çevirisi

CPU'nun ürettiği adres iki kısma ayrılır (ekrandan, 01:55:00):

- **Sayfa numarası (p):** Sayfa tablosunda indis olarak kullanılır; tablo her sayfanın fiziksel bellekteki taban adresini (çerçeve numarasını) tutar.
- **Sayfa ofseti (d):** Taban adresle birleştirilerek belleğe gönderilen fiziksel adresi oluşturur.

Mantıksal adres uzayı $2^m$, sayfa boyutu $2^n$ ise ofset alt $n$ bit, sayfa numarası üst $m-n$ bittir. Örneğin sayfa 4 KB ise ofset 0–4095, 512 bayt ise 0–511 arasındadır. Bu yapı segment numarasından pek farklı değildir; yalnız çok daha fazla sayfa vardır.

Sayfa tablosu çoğu zaman **page map table (PMT)** olarak da geçer. `p` tabloda indis olur, çıkan çerçeve değeri fiziksel adresin üst kısmı olur, `d` aynen kalır. Her eşlenen alan bir çerçeve kadardır ve çerçeve de bir sayfa kadar olduğundan dış parçalanma oluşamaz.

### 10.4 Sayfalama modeli örnekleri

Dört sayfalık bir programda (0, 1, 2, 3) sayfa tablosu şöyledir: sayfa 0 → çerçeve 1, sayfa 1 → çerçeve 4, sayfa 2 → çerçeve 3, sayfa 3 → çerçeve 7. Sayfanın içinde bitişiklik sürer, ama sayfalar fiziksel bellekte çok farklı yerlerde olabilir.

İkinci örnekte mantıksal bellek 16 bayttır (adres 0–15) ve her sayfada 4 adres vardır. İçerik a'dan p'ye harflerdir. Sayfa tablosu: 0 → 5, 1 → 6, 2 → 1, 3 → 2. Fiziksel adres = çerçeve × 4 + ofset:

| Sayfa | İçerik | Çerçeve | Fiziksel adresler |
|---|---|---|---|
| 0 | a b c d | 5 | 20–23 |
| 1 | e f g h | 6 | 24–27 |
| 2 | i j k l | 1 | 4–7 |
| 3 | m n o p | 2 | 8–11 |

Belleğe sırayla a, b, c, ... p diye erişilir; mantıksal adresler 0–15 arasında bitişiktir, fiziksel yerleşim ise dağınıktır. Hoca bunun dersin başında sözünü ettiği "hileli mühendislikle çözülen güzel kısım" olduğunu söyledi.

### 10.5 İç parçalanma

İç parçalanma en kötü durumda sayfa boyutu − 1 bayttır: o ana kadar bütün sayfalar dolmuş, 1 bayt taşmış ve bunun için ek bir sayfa gerekmiştir. Sayfa 2048 bayt ise 2047 bayt boşa gider. Ortalama iç parçalanma çerçeve boyutunun yarısıdır; bu kabul edilebilir.

Slayttaki hesap (ekrandan, 02:00:00):

- Verilen: sayfa boyutu 2048 bayt, süreç boyutu 72766 bayt.
- İşlem: 72766 = 35 × 2048 + 1086, yani 35 tam sayfa ve 1086 baytlık bir artık.
- Sonuç: 36. sayfa gerekir; iç parçalanma 2048 − 1086 = 962 bayt.

> **Ders sonrası not:** Hoca en iyi durumda sayfanın içinde 1 baytın kullanılmadan kaldığını söyledi. Süreç boyutu sayfa boyutunun tam katıysa iç parçalanma büyük olasılıkla 0 olur; en iyi durum budur.

### 10.6 İdeal sayfa boyutu

128 bayttan megabaytlara kadar birçok sayfa boyutu denenmiştir. 32 bitlik Solaris (bir Unix türevi) iki boyut kullanır: 8 KB ve 4 MB; sürecin boyutuna göre birini seçer. Bunun yararı sayfa tablosundaki girdi sayısını makul tutmaktır.

Sayfa boyutu çok büyütülürse iç parçalanma o kadar büyür ki dış parçalanma kadar kötü olur. 64 bitlik işlemcilerde 16 MB hatta 64 MB'lık **huge page** (devasa sayfa) kullanılabilir; yalnız 1 baytı kullanılan bir sayfada neredeyse 64 MB israf edilir. Bu yüzden 32 bitlik sistemlerde 2 KB ve 4 KB, en yaygın olarak 4 KB kullanılır. Slayttaki diğer maddeler: küçük çerçeve iç parçalanmayı azaltır, ama her sayfa tablosu girdisi de izlenmek için bellek harcar; sayfa boyutları zamanla büyümektedir (ekrandan, 02:00:00).

### 10.7 Boş çerçevelerin izlenmesi

Bellek yönetiminin bir görevi de boş çerçevelerin listesini tutmaktır, çünkü yeni süreç başlatılırken bunlar kullanılacaktır. Çerçeve numaralarını tek tek tutan bir veri yapısı çok verimsiz olur ve boş yeri tutmak için gereksiz yer harcanır. Bunun yerine **bit alanları (bit field)** kullanılır: her çerçeve bir bitle gösterilir. Örneğin 4096 çerçeve varsa her çerçevenin boş ya da dolu olduğu ilgili bitin 0 ya da 1 olmasından anlaşılır.

Bu yöntem o kadar yaygındır ki Intel işlemcilere bit set, bit reset ve bit scan komutları eklenmiştir: bir tamsayı içindeki bitleri doğrudan değiştiren ve 0 ya da 1 olan biti arayan komutlar. Bunlardan önce aynı iş AND ve OR ile okuma, maskeleme ve yazma adımlarıyla yapılıyordu. Benzer komutlar ARM ve PowerPC'de de vardır; ihtiyaç üreticiye özel değildir.

> **Ders sonrası not:** Hoca bu komutların Pentium ve sonrasına eklendiğini söyledi; `bt`, `bts`, `btr`, `bsf` gibi bit komutları büyük olasılıkla 80386 ile gelmiştir.

## 11. TLB ve Etkin Erişim Süresi

### 11.1 Sorun: iki bellek erişimi

Her sürecin bir sayfa tablosu, bu tablonun bir başlangıcı ve bir uzunluğu vardır; tablo ana bellektedir. TLB'siz yapıda her bellek erişimi iki erişime dönüşür: önce `p` indis olarak sayfa tablosunda kullanılıp `f` bulunur, sonra `f`'nin sonuna `d` eklenip fiziksel adres belleğe gönderilir. Bu bellek hızını yarıya düşürür.

### 11.2 Translation Look-aside Buffer

Yavaş ve hızlı birimler arasına bir ara bellek koymak bilinen çözümdür. Burada konan özel ara belleğe **Translation Look-aside Buffer (TLB)** denir. `p`'nin `f`'ye çevrilmesi bir "translation"dır. TLB daha önce yapılmış çevirileri tutar, ana bellekten çok daha hızlıdır ve işlemcinin içindeki MMU'da yer alır.

> **Hocanın vurgusu:** TLB'nin L1, L2, L3, L4 cache'lerle hiçbir ilgisi yoktur. Yalnız sayfa adreslerinin çerçeve adreslerine çevrilmesini hızlandırmak için MMU'ya konmuş özel bir önbellektir.

TLB'nin özelliği bütün girdilerin aynı anda karşılaştırılmasıdır. TLB'de 64 girdi varsa 64 karşılaştırma tek saat çevriminde yapılır ve aranan `p`'ye karşılık gelen `f` varsa çıkar. Şekilde `p` hem TLB'ye hem sayfa tablosuna gider (ekrandan, 02:05:00):

- TLB'de bulunursa **TLB hit**: `f` TLB'den gelir.
- Bulunamazsa **TLB miss**: `f` bellekteki sayfa tablosundan gelir.
- Fiziksel adres (`f`, `d`) belleğe gönderilir.

Hoca bu donanımın işletim sistemiyle ilgisi olmadığını belirtti. TLB donanımı en sık başvurulan `p` değerlerinin kendisinde bulunmasını sağlamalıdır ki hit çok, miss az olsun ve çeviri sanki hiç bellek üzerinden yapılmıyormuş gibi olsun.

### 11.3 Etkin erişim süresi (EAT)

Slayttaki tanımlar (ekrandan, 02:10:00):

- İlişkisel arama süresi $\varepsilon$ zaman birimi; bellek erişim süresinin %10'undan az olabilir (neredeyse register erişimi gibi tek çevrim).
- Hit oranı $\alpha$: bir sayfa numarasının TLB'de bulunma olasılığı (0 ile 1 arası).

Bellek erişim süresi 1 birim alınırsa:

$$EAT = (1+\varepsilon)\alpha + (2+\varepsilon)(1-\alpha) = 2 + \varepsilon - \alpha$$

TLB'de varsa erişim $1 + \varepsilon$ sürer (bir bellek erişimi + TLB araması). Yoksa (olasılık $1-\alpha$) çeviri için bir, veri için bir bellek erişimi ve TLB araması yapılır: $2 + \varepsilon$. Hoca bazı sistemlerde TLB ile sayfa tablosuna aynı anda bakılarak $\varepsilon$'un da gizlendiğini, "look-aside" adının da buradan geldiğini söyledi: önce birine sonra diğerine değil, yan yana bakılır.

Slayttaki sayısal örnek (ekrandan, 02:10:00):

- Verilen: $\alpha$ = %80, TLB araması $\varepsilon$ = 20 ns, bellek erişimi 100 ns. Hoca 20 ns'nin özellikle kötü seçildiğini, %10 kuralına göre 10 ns ya da altında olması gerektiğini belirtti.
- EAT = 0,80 × 100 + 0,20 × 200 = 120 ns.
- Daha gerçekçi hit oranı $\alpha$ = %99 ile: EAT = 0,99 × 100 + 0,01 × 200 = 101 ns.

Hoca %98–99'un standart değerler olduğunu, %100'ün mümkün olmadığını söyledi. Böylece bellek, neredeyse doğrudan erişiliyormuş gibi kullanılır.

> **Ders sonrası not:** Slayttaki sayısal hesap TLB arama süresini toplama katmıyor. Formüle $\varepsilon$ = 20 ns (0,2 birim) konursa EAT = 0,80 × 120 + 0,20 × 220 = 140 ns, $\alpha$ = %99 için 0,99 × 120 + 0,01 × 220 = 121 ns olur. Hoca TLB 1–2 ns olursa erişimin 100,0x ns düzeyine ineceğini söyledi; $\varepsilon$ = 1 ns ve $\alpha$ = %99 için EAT yaklaşık 102 ns'dir, çünkü %1'lik miss payı tek başına yaklaşık 1 ns ekler.

> **Hocanın vurgusu:** Burada ciddi bir mühendislik vardır: hit oranını %99'da tutabilmek, yani bir sonraki adımda gereken `p` değerinin TLB'de olmasını sağlamak. Bunu donanım düzeyindeki algoritma ve TLB boyutu belirler. Bu, cache'in bellek erişimleri dışında çok etkili kullanıldığı güzel bir örnektir.

## 12. Sayfalamada Koruma ve Paylaşılan Sayfalar

### 12.1 Valid-invalid biti

Şimdiye kadar erişimler limit register ile, mantıksal adres üzerinden denetleniyordu. Sayfalamada daha esnek bir yöntem vardır: sayfa-çerçeve eşlemesinin geçerli olup olmadığı bir bitle gösterilir. Bu bit donanım düzeyinde MMU tarafından değerlendirilir, ama işletim sistemi tarafından set ya da reset edilir.

Slayttaki örnekte programın 6 sayfası vardır; sayfa tablosunda anlaşılsın diye 8 girdi gösterilmiştir. İlk 6 girdinin biti valid, son 2'sininki invalid'dir. Program 6. ya da 7. sayfaya erişmek isterse MMU bir trap (kesme) üretir. Böylece limit register'a gerek kalmaz; limit, sayfa tablosundaki geçerlilik bitleriyle ifade edilir.

### 12.2 Paylaşılan sayfalar

Bu yapının başka bir yararı sayfaların paylaşılabilmesidir. Slayttaki örnekte üç süreç (P1, P2, P3) aynı editörü (ed1, ed2, ed3) kullanır (ekrandan, 02:15:00):

| Süreç | Sayfa tablosu (ed1, ed2, ed3, veri) | Veri sayfası |
|---|---|---|
| P1 | 3, 4, 6, 1 | data 1 → çerçeve 1 |
| P2 | 3, 4, 6, 7 | data 2 → çerçeve 7 |
| P3 | 3, 4, 6, 2 | data 3 → çerçeve 2 |

Editörün sayfaları üç süreçte de aynı çerçevelere (3, 4, 6) eşlenmiştir; yalnız veri sayfaları farklıdır.

> **Ders sonrası not:** Altyazıda hoca "editör aslında P2 süreci" demiş görünüyor; ekrandaki şekle göre editör sayfaları bütün süreçlerde ortaktır (3, 4, 6), P2'ye özgü olan yalnız veri sayfasıdır.

Gerçek hayattan örnek: çok kullanıcılı bir sisteme bağlanıp C ya da Python ile kod geliştiren kullanıcılar için editörün ya da derleyicinin her kullanıcıya ayrı ayrı yüklenmesine gerek yoktur. Bellekteki tek kopya, program uygun yazılmışsa, n kullanıcının adres alanına bu şekilde eşlenebilir.

### 12.3 Reentrant kod

Bunun için programın **reentrant** (yeniden girilebilir) olması gerekir: bir kullanıcı için çalışırken kesilip başka bir kullanıcı için çalıştığında, sonra geri döndüğünde her kullanıcı için kaldığı yerden devam edebilmelidir. Bunun tek yolu yerel değişken kullanmak, global değişken kullanmamaktır. Fonksiyon global değişkeni değiştirirse bir sürecin yaptığı değişiklik diğerine sirayet eder. Yerel değişkenler ise her sürecin kendi yığınındadır: aynı fonksiyon P1 için P1'in yığınında, P2 için P2'nin yığınında çalışır. Statik değişken ya da global değişken erişimi olmayan bu tür fonksiyonlar kesilip kaldıkları yerden devam ettirilebilir. İkinci hoca bunun sistem çağrılarında konuşulan yapıyla aynı olduğunu hatırlattı; hoca da bunun sistem çağrılarındaki yapının bellek yönetimiyle birleştirilmesi olduğunu onayladı.

## 13. Sayfa Tablosunun Yapısı

### 13.1 Sorun: dev sayfa tabloları

Slayttaki hesap (ekrandan, 02:20:00):

- Verilen: 32 bitlik mantıksal adres uzayı, sayfa boyutu 4 KB ($2^{12}$).
- Girdi sayısı: $2^{32} / 2^{12} = 2^{20}$, yani yaklaşık 1 milyon.
- Her girdi 4 bayt (adresler 32 bit).
- Sonuç: süreç başına 4 MB'lık sayfa tablosu.

Süreç sayısı artırılmak istenir, ama her süreç için işletim sisteminin belleğinden 4 MB harcanır. Ayrıca bu 4 MB bitişik olmalıdır; sayfa tablosu bitişik olmayan biçimde tutulamaz. 64 bite geçildiğinde girdi sayısı milyonlardan çok daha büyük değerlere çıkar. Üç çözüm önerilmiştir: hiyerarşik sayfalama, hash'li sayfa tablosu ve ters (inverted) sayfa tablosu.

### 13.2 Hiyerarşik sayfalama

Sayfalama tek seviyeli değil, iki (ya da daha fazla) seviyeli yapılır. Slayttaki örnek 1 KB sayfa kullanır (hoca 4 KB ile de yapılabileceğini söyledi):

- Ofset 10 bit ($2^{10}$ = 1 KB).
- Kalan 22 bitlik sayfa numarası 12 bitlik $p_1$ ve 10 bitlik $p_2$ olarak bölünür.

| $p_1$ | $p_2$ | $d$ |
|---|---|---|
| 12 bit | 10 bit | 10 bit |

$p_1$ dış sayfa tablosunda (outer page table) indistir ve nereye gidileceğini söyler; $p_2$ gerçek eşlemeyi yapan iç sayfa tablosunda indistir; $d$ ofsettir. Bu yapıya **forward-mapped page table** da denir.

> **Hocanın vurgusu:** TLB'nin önemi burada daha iyi anlaşılır. TLB olmadan bir bellek erişimi üç bellek erişimi olur, bellek performansı üçte birine düşer.

64 bit ve 4 KB sayfada 52 bitlik sayfa numarası kalır. Bu 42 + 10 diye bölünse bile dış tablo $2^{42}$ girdiye ulaşır ve belleğe sığdırılamaz. Seviye sayısı artırılmalıdır. Üç seviyeli yapıda bölünme ikinci dış sayfa 32, dış sayfa 10, iç sayfa 10, ofset 12 bit olur.

Hoca işlemcilerin de işi kolaylaştırdığını söyledi: Intel'in en üst düzey sunucu işlemcilerinde bile adres bacağı olarak 64 değil, yaklaşık 48 bit dışarı çıkar; bu da fiziksel adres uzayını $2^{48}$ ile sınırlar. <!-- BELİRSİZ: Hocanın seviye bitlerini 48 bitle karşılaştırıp "16 bit dışarıda yönetiliyor, 16 bit 65536 girdi demektir" dediği hesap altyazıdan net anlaşılmıyor. -->

> **Ders sonrası not:** Kitabın x86-64 slaytında büyük olasılıkla 48 bitin sanal adres genişliği olduğu, fiziksel adresin ise PAE ile 52 bite kadar çıkabildiği yazar; hoca 48 biti fiziksel adres bacağı sayısı olarak anlattı.

### 13.3 Hash'li sayfa tablosu

Adres uzayı 32 bitten büyükse sayfa numarası `p` hash'lenir ve `f` bulunur. Kriptografik olmayan hash fonksiyonlarında farklı değerler aynı sonucu verebilir (çakışma, collision); bu durumda aynı yere düşen girdiler bir zincir (liste) oluşturur. Slayttaki maddeler (ekrandan, 02:25:00):

- 32 bitten büyük adres uzaylarında yaygındır.
- Sanal sayfa numarası bir sayfa tablosuna hash'lenir; tablo aynı yere düşen elemanların zincirini tutar.
- Her eleman (1) sanal sayfa numarası, (2) eşlenen çerçeve, (3) sonraki elemana işaretçi tutar.
- Zincirde sanal sayfa numaraları karşılaştırılarak eşleşme aranır; bulunursa ilgili çerçeve alınır.
- 64 bit için bir varyasyon **clustered page table**dır: her girdi birden fazla sayfaya (ör. 16) karşılık gelir; seyrek (sparse) adres uzayları için yararlıdır.

Şekilde aynı hash değeri hem `q`'yu hem `p`'yi gösterir. Çevrilmek istenen `p` olduğu için zincirde sıralı arama yapılıp `p`'nin girdisi seçilir. Hoca erişimlerin çoğunun doğrudan tek adımda sonuçlandığını, sıralı aramanın da işlemcilerdeki donanım desteğiyle (otomatik sıralı arama, hash hesaplama) hızlandırılabildiğini söyledi. Bu yaklaşım daha çok 32 bitten geniş adres uzaylı RISC mimarilerde kullanılır.

### 13.4 Ters sayfa tablosu

Sistemdeki çerçeve sayısı bellek miktarıyla sabittir. Ters sayfa tablosunda sayfalar çerçevelere değil, **çerçeveler sayfalara** eşlenir: her çerçevenin hangi sayfaya karşılık geldiği bilinir. Aynı sayfa numarası birçok süreçte bulunabileceği için girdiye **süreç kimliği (PID)** de eklenir. Arama PID ve `p` ikilisine göre yapılır ve bulunan girdinin indisi doğrudan çerçeve numarasıdır.

### 13.5 Mimari örnekleri

Bölümün kalanındaki 32 ve 64 bit Intel mimarisi ile ARM mimarisi slaytlarını hoca okumaya bıraktı. 64 bit Intel'de pratikte 48 bitin adreslendiğini yeniden hatırlattı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:22:42): Bir sürecin base değeri 300040, limiti 120900'dür. Süreç hangi adres aralığına erişebilir?

> **Çözüm:** $300040 \le adres < 300040 + 120900 = 420940$, yani 300040 ile 420939 arası. Bu aralığın dışındaki erişim işletim sistemine trap üretir.

**Soru 2** (ekrandan, 00:45:00): Relocation register 14000 iken CPU mantıksal adres 346 üretirse belleğe hangi fiziksel adres gider?

> **Çözüm:** $14000 + 346 = 14346$.

**Soru 3** (derste sözlü, 00:58:40): 100 MB'lık bir süreç, yazma hızı 50 MB/s olan bir diske swap out ediliyor ve aynı boyutta bir süreç swap in ediliyor. Swapping kaç saniye sürer?

> **Çözüm:** Swap out $100/50 = 2$ s, swap in 2 s, toplam 4 s.

**Soru 4** (derste sözlü, 01:52:56): Sayfa boyutu 4 KB ve program 100 KB ise kaç sayfaya (çerçeveye) ihtiyaç vardır?

> **Çözüm:** $100/4 = 25$ sayfa, yani bellekte 25 boş çerçeve.

**Soru 5** (derste sözlü, 01:56:50): 16 baytlık mantıksal bellek, 4 baytlık sayfalar ve sayfa tablosu 0 → 5, 1 → 6, 2 → 1, 3 → 2 veriliyor. Her sayfanın içeriği hangi fiziksel adreslere düşer?

> **Çözüm:** Fiziksel adres = çerçeve × 4 + ofset. Sayfa 0 → 20–23, sayfa 1 → 24–27, sayfa 2 → 4–7, sayfa 3 → 8–11.

**Soru 6** (ekrandan, 02:00:00): Sayfa boyutu 2048 bayt, süreç boyutu 72766 bayttır. İç parçalanma ne kadardır? En kötü ve ortalama iç parçalanma nedir?

> **Çözüm:** $72766 = 35 \times 2048 + 1086$; 36 sayfa gerekir ve son sayfada $2048 - 1086 = 962$ bayt boş kalır. En kötü durum 1 çerçeve − 1 bayt (2047 bayt), ortalama yarım çerçevedir.

**Soru 7** (ekrandan, 02:10:00): $\alpha$ = %80, TLB araması 20 ns, bellek erişimi 100 ns için etkin erişim süresi nedir? $\alpha$ = %99 için ne olur?

> **Çözüm:** Slayttaki hesap: $0{,}80 \times 100 + 0{,}20 \times 200 = 120$ ns; $0{,}99 \times 100 + 0{,}01 \times 200 = 101$ ns. TLB süresi de katılırsa ($EAT = 2 + \varepsilon - \alpha$, $\varepsilon = 0{,}2$): $(2 + 0{,}2 - 0{,}8) \times 100 = 140$ ns ve $(2 + 0{,}2 - 0{,}99) \times 100 = 121$ ns.

**Soru 8** (ekrandan, 02:20:00): 32 bitlik mantıksal adres uzayı ve 4 KB sayfa ile, girdileri 4 bayt olan tek seviyeli sayfa tablosu ne kadar yer kaplar?

> **Çözüm:** $2^{32} / 2^{12} = 2^{20}$ girdi; $2^{20} \times 4$ B = 4 MB (süreç başına, bitişik).

## Dersin Toparlaması

Bu derste ana bellek yönetimi tarihsel gelişim sırasıyla işlendi. Base/limit register ile donanımsal koruma kuruldu; programların 0'a göre derlenmesi ve adreslerin derleme, yükleme ya da çalışma zamanında bağlanmasıyla mantıksal ve fiziksel adres ayrımı ortaya çıktı. MMU'daki relocation register bu ayrımı tek bir toplama ile gerçekleştirdi; bu da hem bağlam değişimini hem swapping'i kolaylaştırdı. Bitişik tahsis first-fit, best-fit ve worst-fit stratejileriyle yapıldı, ama dış parçalanma ve pahalı compaction sorunu doğurdu. Segmentasyon bitişiklik kısıtını segment düzeyine indirdi; sayfalama ise eşit boyutlu sayfa ve çerçevelerle dış parçalanmayı tamamen ortadan kaldırdı. Sayfa tablosunun getirdiği ek bellek erişimi TLB ile, dev tablo sorunu ise hiyerarşik, hash'li ve ters sayfa tablolarıyla çözüldü.

Bu bölümde programın tamamının bellekte olması kısıtı hâlâ geçerlidir. Bir sonraki bölüm olan sanal bellek, sayfalama yapısının ihtiyaç oldukça (isteğe bağlı) nasıl kullanılacağını anlatır ve tamamen bu bölümün üzerine kuruludur; hoca bu bölümün okunmasını istedi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
