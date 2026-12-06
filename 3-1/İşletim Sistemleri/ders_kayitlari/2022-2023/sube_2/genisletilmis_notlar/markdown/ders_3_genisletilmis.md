# Ders 3 Genişletilmiş Notu: Ana Bellek: Adres Bağlama, Takas, Bitişik Ayırma, Bölümleme ve Sayfalama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ana Bellek Yönetimine Giriş
- 2. Temel Donanım: Yazmaçlar, Ana Bellek, Önbellek
- 3. Base ve Limit Yazmaçlarıyla Koruma
- 4. Adres Bağlama
- 5. Mantıksal Adres, Fiziksel Adres ve MMU
- 6. Statik ve Dinamik Bağlama
- 7. Takas (Swapping)
- 8. Bitişik Bellek Ayırma
- 9. Parçalanma ve Sıkıştırma
- 10. Bölümleme (Segmentation)
- 11. Sayfalama (Paging)
- 12. Sayfa Boyutu ve Boş Çerçeve Listesi
- 13. TLB ve Etkin Erişim Süresi
- 14. Sayfalamada Koruma ve Paylaşılan Sayfalar
- 15. Sayfa Tablosu Yapıları
- 16. Örnek Mimariler: Intel ve ARM
- 17. Sanal Belleğe Kısa Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Ana Bellek Yönetimine Giriş

Bir önceki derste süreçlerle ilgili son konu olan kilitlenme (deadlock) tamamlanmıştı. Bu derste Silberschatz'ın *Operating System Concepts* (9. baskı) kitabının 8. bölümü, ana bellek (main memory) işlendi (ekrandan, 00:20:00).

Hoca konuya işletim sisteminin bir bilgisayardaki genel koordinasyon görevinden başladı. Komutların çalıştırılması ve verilerin işlenmesi için işlemciye ihtiyaç vardır. İşlemci de bu komut ve verileri bir yerden almak zorundadır: ya yazmaçlardan ya da ana bellekten. Yazmaçların kapasitesi bütün programları ve verileri tutmaya yetmez, bu yüzden ana bellek zorunludur. Diskler, SSD'ler ya da teyp gibi daha büyük kapasiteli ortamlar da vardır ama işlemci bunlara doğrudan erişemez. İşlemci ana belleğe adres, veri ve kontrol yollarından (address bus, data bus, control bus) oluşan bir yol yapısı üzerinden erişir.

Ana belleğin hem işletim sistemi ve işlemci tarafından verimli kullanılabilmesi hem de kullanıcıyı memnun etmesi için iyi planlanması, kontrol edilmesi ve koordine edilmesi gerekir. İlk işletim sistemlerinde bellekte yalnız işletim sistemi ve tek bir program bulunuyordu; çoklu programlama yoktu. Bugün çoklu program, çoklu süreç ve çoklu iş parçacığı bir arada çalışıyor. Bellek kapasitesi ise sınırlı olduğu için bir şekilde yönetilmesi ve optimize edilmesi gerekiyor. Bu bölüm bu yönetimin temel tekniklerini, bir sonraki bölüm (9. bölüm, sanal bellek yönetimi) ise daha gelişmiş halini anlatır.

## 2. Temel Donanım: Yazmaçlar, Ana Bellek, Önbellek

Bir programın çalışabilmesi için önce diskten belleğe getirilmesi ve bir süreç haline gelmesi gerekir. İşlemcinin doğrudan erişebildiği tek depolama alanları ana bellek ve yazmaçlardır (ekrandan, 00:25:00). Önbellek (cache) doğrudan yazmaç değildir ama benzer mantıkla işlemciye yakın, hızlı bir ara katman oluşturur.

Bellek birimi açısından olan biten bir adres akışıdır: ya "adres + okuma isteği" ya da "adres + veri + yazma isteği" gelir. Adres yolu verinin okunacağı ya da yazılacağı adresi, kontrol yolu okuma mı yazma mı yapılacağını, veri yolu da komut ve verilerin gidip gelmesini sağlar.

İşlemci bir yazmaca genellikle bir saat çevriminde (ya da daha kısa sürede) erişir. Ana bellek erişimi ise birçok çevrim sürer ve işlemcinin beklemesine (stall) yol açar. Hoca bunu iki komutla karşılaştırdı (ekrandan, 00:25:00):

- `ADD AX, 8`: Komut getirilip çözüldükten sonra AX zaten işlemcinin içindedir, 8 de komutun içinde anlık (immediate) değer olarak gelir. Komut hızlı biter.
- `ADD [AX], [BX]`, yani $[AX] \leftarrow [AX] + [BX]$: Önce komut bellekten getirilir. Sonra AX'in gösterdiği adresteki değer (örneğin AX 1000 ise 1000 numaralı adresteki değer) bellekten getirilir, ardından BX'in gösterdiği değer getirilir, toplanır ve sonuç tekrar belleğe yazılır. Bu, tek bir saat çevriminde bitmeyen ve işlemciyi bekleten bir durumdur.

> **Ders sonrası not:** x86 komut kümesinde iki işleneni birden bellekte olan bir `ADD` komutu yoktur; hocanın örneği bellek erişim maliyetini göstermek için kavramsal bir örnektir.

Önbellek bu beklemeyi azaltmak için ana bellek ile işlemci yazmaçları arasına konur ve onun da yönetilmesi gerekir. Slayttaki son madde ise belleğin korunmasıdır: doğru çalışma için bellek koruması şarttır.

## 3. Base ve Limit Yazmaçlarıyla Koruma

Çoklu programlı ya da çok iş parçacıklı sistemlerde bellek bölgeleri birbirinden yalıtılmalıdır. Bellekte P1 ve P2 süreçleri varsa, izin verilmediği sürece bir süreç diğerinin adres uzayına erişememelidir. Kullanıcı düzeyinde de aynısı geçerlidir: bir kullanıcı başka bir kullanıcının sürecinin adres uzayına doğrudan erişememelidir. Bunu işletim sistemi garanti altına alır.

Çoklu programlama ile birlikte hem koruma hem de yönetim için bazı bilgilerin saklanması gerekti. Bunlardan biri base ve limit yazmaçlarıdır. Program çalıştırılıp süreç haline geldiğinde sürecin hangi adresten başladığı ve ne kadar yer kapladığı tutulmalıdır. Program sayacı (program counter) her komutta artar, ama bu artışın hangi aralıkta kalması gerektiği ayrıca bilinmelidir.

- **Base yazmacı:** Süreç belleğe yüklendikten sonra nereden başladığını gösterir.
- **Limit yazmacı:** Sürecin uzunluğunu, yani nerede bittiğini belirler.

İşlemci her bellek erişiminde iki kontrol yapar (ekrandan, 00:35:00):

```text
CPU adresi a üretir
  a >= base ?      hayır -> işletim sistemine tuzak (addressing error)
  evet
  a < base+limit ? hayır -> işletim sistemine tuzak (addressing error)
  evet -> belleğe eriş
```

İki sınır da sağlanıyorsa süreç doğru bir bellek bölgesine erişiyor demektir ve okuma yazma yapılabilir. Hoca, işlemcinin adres istemesinin en basit örneğinin program sayacı olduğunu hatırlattı: program sayacı 0'dan başlar, komut getirilir, çözülür, yürütülür (ekranda FI/DI/EI kısaltmalarıyla), sonra program sayacı 1 olur. İşletim sistemi açısından program sayacının gösterdiği her yerden getirilen komut ve veri için bu kontrol yapılmalıdır; hem koruma hem de sürecin tutarlı devam etmesi için.

## 4. Adres Bağlama

Diskteki bir program belleğe getirilip yürütülmeye hazır olduğunda doğrudan belleğe gelmez, bir giriş kuyruğuna (input queue) alınır. CPU zamanlamasındaki hazır kuyruğu (ready queue) gibi burada da bir kuyruk vardır (ekrandan, 00:30:00).

Programın ya da sürecin başlangıç adresi kullanıcı tarafından kod yazılırken ya da derlenirken belirlenemez. "Kodum belleğin 300. adresinde dursun" diyemeyiz; uygun yeri işletim sistemi bulur. C açısından düşünürsek program `main` ile başlayıp `return 0` ile biten satırlardan oluşur ve bu satırlar mantıksal bir sıraya oturtulur: mantıksal adresleme 0. satırdan başlayıp N. satıra kadar gider.

Fiziksel bellek ise bayt dizisi gibidir. 4 GB'lık bir bellekte baytlar 0'dan $2^{32}-1$'e kadar numaralanır ($4\text{ GB} = 2^{32}$ bayt) (ekrandan, 00:30:00). Bir program "0. bayta erişeceğim" dediğinde fiziksel 0. bayta değil, kendi mantıksal 0. adresine erişmek ister. Her program fiziksel adresleri kendisi seçmeye kalkarsa herkes kafasına göre yer ayırır ve ortalık karışır; slayttaki ifadeyle ilk kullanıcı sürecini her zaman fiziksel 0000 adresine koymak elverişsizdir.

Adresler programın yaşamının farklı aşamalarında farklı biçimlerde temsil edilir:

- Kaynak koddaki adresler genellikle semboliktir.
- Derlenmiş kod adresleri yeniden yerleştirilebilir (relocatable) adreslere bağlar, örneğin "bu modülün başından 14 bayt sonra".
- Bağlayıcı (linker) ya da yükleyici (loader) bunları mutlak (absolute) adreslere bağlar, örneğin 74014.
- Her bağlama bir adres uzayını başka bir adres uzayına eşler.

Yeniden yerleştirilebilir adres neden gerekli? Bir süreç belleğe girdikten sonra bir süre bellekten çıkıp tekrar gelebilir ve bu kez başka bir yere yerleşebilir. Bu yüzden sürecin bellekteki adresi sonradan değiştirilebilir olmalıdır. Sürecin hangi fiziksel adresten başladığı (taban adresi) süreç kontrol bloğunda ve bir yazmaçta tutulur.

### 4.1 Bağlama zamanları

- **Derleme zamanı (compile time):** Bellek yeri önceden biliniyorsa mutlak kod üretilebilir. Hocanın örneği kesme vektörüdür: kesme rutinlerinin adresleri önceden bilinen sabit yerlerde tutulur.
- **Yükleme zamanı (load time):** Derleme anında programın hangi satırının hangi adreste saklanacağı bilinmez. Program belleğe yüklenirken yeniden yerleştirilebilir kod kullanılır ve adres yükleme sırasında belirlenir.
- **Çalışma zamanı (execution time):** Bağlama çalışma anına kadar ertelenir, çünkü süreç çalışırken bellek bölgesi değişebilir. Kesin adres hesabı yürütme anında yapılır. Bunun için donanım desteği (base ve limit yazmaçları gibi) gerekir ve ayrılan yerin bilgisi bir yerde tutulmalıdır.

Hoca ayrıca bir programın derlenmesinden çalıştırılmasına kadar geçen aşamaları gösteren şemaya değindi. Kendi kodunuzun yanında `math` kütüphanesinden `sin` gibi bir fonksiyon kullanıyorsanız, o önceden derlenmiş kodun da bağlama aşamasında bir adresi olmalıdır. Yükleme sırasında hem programın hem kullanılan kütüphanelerin, hatta sistem kütüphanelerinin adresleri bağlanır. Linux'ta bunun karşılığı paylaşılan kütüphanelerdir (shared libraries).

## 5. Mantıksal Adres, Fiziksel Adres ve MMU

Adres uzayı en genel haliyle ikiye ayrılır:

- **Mantıksal (logical) adres:** İşlemcinin ürettiği adrestir; sanal adres (virtual address) de denir. Program sayacı ya da bir yazmaçla "8. adrese ulaşmak istiyorum" denildiğinde kastedilen, belleğin fiziksel 8. baytı değil, o programın adres uzayındaki 8. adrestir.
- **Fiziksel (physical) adres:** Bellek biriminin gördüğü gerçek adrestir.

Programın ürettiği bütün mantıksal adreslerin kümesine mantıksal adres uzayı, bunlara karşılık gelen bütün fiziksel adreslerin kümesine fiziksel adres uzayı denir. Çalışma zamanında bağlamada mantıksal ve fiziksel adresler farklıdır: her sürecin kendine ait 8. ve 10. satırı vardır ama bunlar hangi sürece aitse farklı fiziksel bölgelere düşer.

Bu dönüşümü yapan donanım bellek yönetim birimidir (Memory Management Unit, MMU). MMU çalışma anında sanal adresi fiziksel adrese eşler (ekrandan, 00:40:00). Bölümün geri kalanı bu eşlemenin farklı yöntemlerini anlatır.

### 5.1 Relocation register

En basit şemada base yazmacı "relocation register" adını alır. Süreç belleğe geldikten sonra ona atanan başlangıç adresi bu yazmaca yazılır ve süreçten gelen her adrese bu değer eklenir. Kullanıcı programı yalnız mantıksal adreslerle uğraşır, gerçek fiziksel adresleri hiçbir zaman görmez; işlemci bir yere erişmek istediğinde fiziksel adresi MMU sağlar.

Dinamik yeniden yerleştirme örneği: İşlemci 346 numaralı mantıksal adrese erişmek istiyor. İşletim sistemi sürece 14000 adresinden başlayan yeri atamış, yani relocation register 14000. MMU doğrudan toplama yapar:

$$14000 + 346 = 14346$$

Bu basit bir mantıktır; tek bir değer ve tek bir bitişik süreç varken işe yarar, ama her zaman yeterli değildir. Daha gelişmiş halleri ilerleyen kısımlarda geldi.

### 5.2 8086'nın dört relocation register'ı

Slaytta "MS-DOS, Intel 80x86 üzerinde 4 relocation register kullanırdı" yazıyordu (ekrandan, 00:40:00) ve hoca bunların ne olduğunu sordu.

**Soru:** 8086'daki 4 relocation register nedir; AX, BX, CX, DX mi? **Cevap:** Hayır, onlar genel amaçlı yazmaçlardır. Bir assembly programı kod, yığın, veri ve ek (extra) segmentlerinden oluşur. Kod segmentine erişmek için onun başlangıç noktası gerekir; bu da kod segmentinin relocation register'ıdır. Yani dört yazmaç CS, SS, DS ve ES segment yazmaçlarıdır. Eskiden bütün süreç bellekte tek ve bitişik dururken, segmentlere ayrılınca her segment farklı bir yerde tutulabilir.

**Soru:** `MOV CS, 10` gibi bir komut mümkün müydü? **Cevap:** Hayır. Segment yazmacına anlık değer doğrudan yazılamaz. Önce değer AX gibi bir yazmaca yazılır, sonra AX segment yazmacına aktarılır. Hoca, aynısının diğer segmentler için de geçerli olduğunu söyledi.

> **Ders sonrası not:** DS, ES ve SS için hocanın anlattığı yol (önce genel amaçlı yazmaca, sonra segment yazmacına) doğrudur. CS ise `MOV` ile hiç yüklenemez; uzak `JMP`, `CALL` ya da `RET` gibi komutlarla değişir.

## 6. Statik ve Dinamik Bağlama

- **Statik bağlama (static linking):** Sistem kütüphaneleri ve program kodu yükleyici tarafından tek bir ikili program görüntüsünde birleştirilir (ekrandan, 00:45:00). Hoca bunun günümüzde pek mümkün olmadığını, çok eski sistemlere ait olduğunu söyledi.
- **Dinamik bağlama (dynamic linking):** Bağlama yürütme zamanına ertelenir.

Hoca dinamik bağlamayı `math.h` örneğiyle anlattı. Programınız yalnız `sin()` fonksiyonunu kullanıyorsa, kütüphanenin tamamını programa dahil etmek hem bellek hem zaman açısından israftır. Bunun yerine programda bellekte geçici yer tutan küçük bir kod parçası, **stub**, bulunur. Yürütme o satıra geldiğinde `sin`'in derlenmiş hali (paylaşılan kütüphanedeki hali) getirilip bağlanır.

Slayttaki adımlar (ekrandan, 00:45:00):

- Stub, bellekte bulunan uygun kütüphane rutinini bulmak için kullanılır.
- Stub kendini rutinin adresiyle değiştirir ve rutini çalıştırır.
- İşletim sistemi rutinin sürecin bellek adresinde olup olmadığını kontrol eder; değilse adres uzayına ekler.
- Dinamik bağlama özellikle kütüphaneler için yararlıdır, çünkü kütüphanenin tamamı getirilmez.

Unix sistemlerde bunlara paylaşılan kütüphane denir (uzantısı .so), Windows'ta DLL dosyaları. Hoca eski Visual Basic / Win32 programlamada DLL dosyalarına ihtiyaç duyulduğunu, DLL çok büyük olsa bile yalnız ilgili kısmın getirilebildiğini anlattı.

## 7. Takas (Swapping)

Çoklu programlamada bazı süreçler uzun süre G/Ç yapıyor ya da bir şey bekliyor olabilir. Bu sırada işlemciyi kullanmazlar ama bellekte boşuna yer tutarlar. Bu etkileşimi kötüleştirir. Çözüm, böyle bir sürecin bellek bölgesini acil ihtiyacı olan başka bir sürece vermektir. Hoca bunun, CPU zamanlamada anlatılan orta vadeli zamanlayıcının (medium-term scheduler) işi olduğunu hatırlattı.

Bir sürecin bellekten alınıp diske gönderilmesine **swap out**, diskten belleğe getirilmesine **swap in** denir. Örneğin P1 geçici olarak diske gönderilir, P2 diskten belleğe alınır; P1'in G/Ç işlemi bitince tekrar getirilir. Öncelik tabanlı türüne, yani hangi sürecin çıkarılacağına bir önceliklendirme algoritmasıyla karar verilen türüne, **roll out / roll in** denir.

İlk bakışta "daha çok süreç alalım" diye güzel görünür ama diske yazmak kolay ve hızlı değildir. Disk, RAM'e ve işlemci hızına göre çok yavaştır. Hoca, belleğin MHz-GHz düzeyinde çalıştığını, 7200 RPM'lik disklerin bu hıza yaklaşamadığını söyledi. Bir süreci götürüp ötekini getirmek o kadar uzun sürebilir ki, bu sırada beklenen G/Ç işlemi bitip gönderilen süreç yeniden çalışmak isteyebilir. Bu yüzden günümüz sistemlerinde takas "kötü zamanlar için" saklanan bir özelliktir: bellek kullanımı bir eşiği aşınca etkinleştirilir, normale dönünce kapatılır.

### 7.1 Takasın bağlam değiştirme süresine etkisi

İşlemciye konacak bir sonraki süreç bellekteyse doğrudan konabilir. Bellekte değilse önce diskten getirilmesi gerekir ve bu da bağlam değiştirme süresine eklenir (ekrandan, 00:50:00).

- Verilen: 100 MB'lik süreç, disk aktarım hızı 50 MB/s.
- Swap out: $100 / 50 = 2$ s $= 2000$ ms.
- Aynı boyuttaki hedef sürecin swap in süresi: 2000 ms.
- Toplam takas bileşeni: $4000$ ms $= 4$ s.

Hoca hızların biraz abartılı olabileceğini ama bağlam değiştirmeye eklenen 4 saniyenin çok büyük olduğunu vurguladı. Ne kadar bellek kullanıldığı önceden bilinirse yalnız o kadarı takaslanarak süre azaltılabilir. Bunun için süreç işletim sistemine `request_memory()` ve `release_memory()` sistem çağrılarıyla bilgi verir (ekrandan, 00:50:00).

**Soru:** Bunu C'den nasıl hatırlıyorsunuz? **Cevap:** Bellek istemek için `malloc`, bırakmak için `free` kullanılır; burada bunun süreç düzeyindeki hali düşünülmelidir.

### 7.2 Veri tabanı uygulamaları ve çift tamponlama

Takasın bir başka sorunu veri tabanı gibi uygulamalardır. Hoca veri tabanını "disk üzerindeki veri yapısı" olarak tanımladı: bu uygulamalar sürekli diske veri yazar ve diskten veri okur. Böyle bir sürecin verileri ana bellekteyken takas yapılırsa veriler bir de başka bir yere yedeklenmek zorunda kalır. Uygulama zaten bellekte yer tutuyor ve diskte kendi alanını kullanıyorken, takas ek bir kopyalama ve bellek yükü getirir. Hoca buna çift tamponlama (double buffering) sorunu dedi. Bu yüzden modern sistemlerde takasın yalnız boş bellek çok azaldığında kullanılan değiştirilmiş türleri görülür.

### 7.3 Mobil sistemler

Masaüstü sistemlerde takas kısmen makul olabilir. Mobil sistemlerde ise kalıcı depolama flash bellek tabanlıdır ve flash belleğe çok sık yazıp silmek ömrünü tüketir (USB bellekler gibi). Bu yüzden mobil sistemler takası genelde desteklemez:

- iOS, bellek belli bir düzeyde dolduğunda uygulamalardan belleği bırakmalarını ister ve gerekirse uygulamaları sonlandırıp belleklerini tamamen boşaltır.
- Android de bellek dolunca uygulamaları sonlandırır, ama uygulamanın durumunu (application state) flash'a yazar; böylece uygulama sonra kaldığı yerden hızlıca başlatılabilir.

## 8. Bitişik Bellek Ayırma

Çoklu programlamayı sağlamak için bellek ayrılırken mekânsal süreklilik gerekir. Hoca bunu programlama derslerindeki dizilere benzetti: 10 elemanlı bir dizinin elemanları bellekte ardışık saklanır (bağlı listeler farklıdır). Benzer şekilde bir sürece ait bütün veriler bellekte kesintisiz bir bölgede tutulur; buna **contiguous** (bitişik) ayırma denir. Hoca, zamandaki sürekliliğin "continuous", mekândaki sürekliliğin "contiguous" olduğunu belirtti.

Ana bellek hem işletim sistemine hem kullanıcı süreçlerine yer ayırmalıdır, ama kısıtlıdır: süreç çok, bellek az. İlk yöntemlerde her süreç bir yerden başlayıp bir yere kadar devam eder. İşletim sistemi bellekte kesin bir yere sahiptir, kalan alan kullanıcı süreçlerine segmentler halinde verilir. Süreçler arasında kalan boş bölgeler verimsizliğe yol açar; süreçler ne işlemciye ne belleğe gelebildiği için beklemede kalır.

Relocation register burada adres bağlama ve süreçlerin birbirine karşı korunması için kullanılır. Hoca neden bitişikliğin önemli olduğunu şöyle gösterdi: P1'in bir kısmı bir yerde, arada başka bir süreç, P1'in devamı başka bir yerde olsaydı, relocation register'a 300 eklemek bizi P1'in içine mi yoksa araya giren sürecin içine mi götürecekti, belli olmazdı. Bitişiklikten emin olduğumuz için algoritma basittir: mantıksal adres limit yazmacından küçükse, relocation register eklenerek kesin olarak doğru fiziksel adres elde edilir. Örneğin limit 800 ise 800'den küçük her adrese relocation register doğrudan eklenir; adres limite eşit ya da büyükse hata oluşur.

### 8.1 Çoklu bölüm ayırma

Çoklu programlama derecesi bölüm sayısıyla sınırlıdır: yer kalmadığında ya da boş yerler verimli kullanılamadığında yeni süreç alınamaz (ekrandan, 01:00:00). Verimlilik için **değişken boyutlu bölümler** (variable-partition) düşünülmüştür: her sürece ihtiyacı kadar, birine $\alpha$, ötekine $\beta$ kadar yer verilir.

Ekrandaki örnekte (ekrandan, 01:00:00):

```text
Durum 1      Durum 2      Durum 3      Durum 4
OS           OS           OS           OS
process 5    process 5    process 5    process 5
process 8    (boş)        process 9    process 9
                          (boş)        process 10
                                       (boş)
process 2    process 2    process 2    process 2
```

İlk durumda bellek dolu, yeni süreç giremez. Process 8 çıkınca büyük bir delik açılır. Process 9 gelir, deliğin bir kısmına yerleşir, geride küçük bir boşluk kalır. Process 10 gelir, kalan yerin bir kısmını alır. Geriye kalan küçük boşluğa daha büyük bir süreç sığamaz. Hoca bu sorunun dış parçalanma (external fragmentation) olduğunu söyledi ve sürecin tamamının bellekte kalmak zorunda olmadığı fikrinin bir sonraki bölümde (sanal bellek) anlam kazanacağını ekledi.

Bu boşluklara **delik (hole)** denir: süreç bellekten çıkınca oluşan, çeşitli boyutlarda belleğe dağılmış boş bloklardır. Süreç geldiğinde ona yeterince büyük bir delikten yer verilir; çıktığında bölümü serbest bırakılır ve komşu boş bölümler birleştirilir. İşletim sistemi (a) ayrılmış bölümlerin ve (b) boş bölümlerin (deliklerin) bilgisini tutmalıdır. Hoca, bu bilgilerin de bellekte tutulduğunu ve bunun ek bir yük getirdiğini vurguladı.

### 8.2 Dinamik bellek ayırma problemi

Gelen süreçleri gelişigüzel değil belli bir mantıkla yerleştirmek için slaytta üç, hoca ile birlikte dört algoritma anlatıldı:

- **First fit:** Sürecin büyüklüğüne uyan ilk delik seçilir; uyan bulununca arkaya bakılmaz.
- **Best fit:** Sürece en yakın büyüklükteki (sığan en küçük) delik seçilir. Amaç geride kalan boşluğu azaltmaktır; bunun bedeli, bütün listeyi aramak için harcanan süredir.
- **Worst fit:** Olabildiğince büyük bir delik seçilir. Amaç, sürecin arkasında bir sonraki süreç için büyük bir boşluk kalmasıdır.
- **Next fit:** First fit'in geliştirilmiş halidir; aramaya en son ayırma yapılan yerden itibaren devam eder.

Hoca bunu otoparka benzetti: Park yerinde araçlar dağınık duruyorsa ve siz aracınızı rastgele bir boşluğa koyarsanız, yanınızda kalan boşluğa başka bir araç sığmayabilir. Best fit size en uygun boşluğu seçer; worst fit ise en geniş boşluğa park eder ki arkadan gelene de yer kalsın.

Simülasyon çalışmalarında first fit ve best fit, hem hız hem de bellek kullanımı açısından worst fit'ten daha iyi bulunmuştur. Hoca, simülasyonların gerçek hayatta her zaman aynı sonucu vermediğini, bunun sebebinin de parçalanma olduğunu söyledi.

## 9. Parçalanma ve Sıkıştırma

### 9.1 Dış ve iç parçalanma

Slayttaki tanımlar (ekrandan, 01:05:00):

- **Dış parçalanma (external fragmentation):** Bir isteği karşılayacak kadar toplam boş bellek vardır ama bitişik değildir. İki süreç arasında kalan ve kimsenin kullanamadığı bölgeler buna örnektir.
- **İç parçalanma (internal fragmentation):** Ayrılan bellek istenenden biraz büyük olabilir; aradaki fark bölümün içindedir ama kullanılmaz.

Hoca iç parçalanmayı şöyle açıkladı: Sürece $n$ baytlık bir bölüm verildiyse o bölümün boşuyla dolusuyla tamamı o sürece aittir, başka sürece verilemez. Süreç $n-1$ baytı kullandıysa 1 bayt boşa gider; bu en iyi durumdur. En kötü durumda süreç yalnız 1 bayt kullanır ve $n-1$ bayt boş kalır.

**%50 kuralı:** First fit analizine göre $N$ blok ayrıldığında yaklaşık $0.5N$ blok parçalanmaya kaybedilir; yani belleğin yaklaşık 1/3'ü kullanılamaz hale gelebilir (ekrandan, 01:05:00). ($N$ kullanılan bloğa karşılık $0.5N$ kayıp blok, toplam $1.5N$ bloğun $1/3$'üdür.)

### 9.2 Sıkıştırma (compaction)

**Soru:** Özellikle dış parçalanmayı azaltmak için siz olsanız ne yapardınız? **Cevap:** Süreçlerin arasındaki boşluklar olmasa bir süreç daha alınabilirdi. Süreçleri bir uca doğru kaydırıp boşlukları tek bir yerde toplamak gerekir. Buna sıkıştırma (compaction) denir: delik deşik olmuş bellek bölgesini derli toplu hale getirmek.

Ancak bunun ciddi sorunları vardır:

- Taşınan her sürecin relocation register'ı güncellenmelidir.
- Süreçler bir yandan işlemciye gidip geliyor ya da G/Ç yapıyor olabilir. Taşıma sırasında bütün süreçler durdurulmalıdır. Hoca bunu "durun iki dakika, şunları bir yerleştirelim" demeye benzetti: sistem donar, etkileşim çok kötüleşir, ekran görüntüsü bile gidebilir.
- Süren bir G/Ç işlemi verisini belleğin eskiden belirlenmiş bir adresine yazacaktır. Araya tampon (buffer) konmamışsa ve relocation register doğrudan okunuyorsa veri eski bölgeye yazılır, bu da başka sorunlara yol açar.

Bu sebeplerle bu tür bellek organizasyonu uygun görülmemiş ve büyük ölçüde terk edilmiştir.

## 10. Bölümleme (Segmentation)

Buraya kadar gelinen nokta şudur: belleği çoklu programlamaya uygun hale getirmek için parçaladık, ama dış ve iç parçalanma belleğin verimsiz kullanılmasına yol açtı. Bütün yöntemlerde süreçler bitişik ayrılıyordu. Süreçleri belleğe öyle dağıtabilir miyiz ki özellikle dış parçalanma neredeyse yok olsun, iç parçalanma da azalsın? Bunun ilk adımı bölümleme, ikinci adımı sayfalamadır.

### 10.1 Kullanıcının program görünümü

Bölümleme, kullanıcının bellek görünümünü destekleyen bir bellek yönetim şemasıdır. Program, segmentlerin bir topluluğudur. Bir segment mantıksal bir birimdir: ana program, prosedür, fonksiyon, metot, nesne, yerel ve global değişkenler, ortak blok, yığın, sembol tablosu, diziler (ekrandan, 01:10:00). Ekrandaki şekilde mantıksal adres uzayında alt rutin, yığın, sembol tablosu, `Sqrt` ve ana program ayrı bloklar olarak görünür (ekrandan, 01:25:00).

Hoca şunu vurguladı: Programcı `sqrt` fonksiyonunu adıyla ya da fonksiyon işaretçisiyle çağırır. Ana program fiziksel olarak 500. satırda dururken `sqrt`'nin 900. ya da 300. satırda durması programcının umurunda değildir; önemli olan çağrıldığında gelip işini yapmasıdır. Yerel değişkenlerin yığın segmentinde saklandığını biliriz ama yığın segmentinin hangi adreste durduğu bizi ilgilendirmez. Programlamayı zaten modüler yapıyoruz; bölümleme de süreci bu mantıksal parçalara ayırıp bellekte ayrı ayrı yerleştirmeye dayanır. Hoca, bölümlemenin ardından sayfalamanın ve bir sonraki bölümde talep üzerine sayfalamanın (demand paging) geleceğini, bunların birleşince belleğin çok daha verimli kullanılacağını, bunun adım adım ilerleyen bir mühendislik tasarımı olduğunu söyledi.

### 10.2 Bölümleme mimarisi

Sürecin her parçasına bir relocation register koymak mümkündür, ama bir adres üretildiğinde onun hangi segmente düştüğü de bilinmelidir. Bu yüzden mantıksal adres iki parçadan oluşur:

$$\langle \text{segment numarası } s,\ \text{ofset } d \rangle$$

Bu bilgiler segment tablosunda tutulur. Tablonun her girdisinde:

- **base:** Segmentin fiziksel bellekteki başlangıç adresi.
- **limit:** Segmentin uzunluğu.

Donanımda iki yazmaç daha vardır:

- **STBR (segment table base register):** Segment tablosunun bellekteki yerini gösterir.
- **STLR (segment table length register):** Tablonun uzunluğunu, yani aramanın hangi aralıkta yapılacağını tutar.

Koruma için tablo girdilerine bir geçerlilik biti (validation bit) ve okuma/yazma/çalıştırma ayrıcalık bitleri eklenebilir. Koruma bitleri segmentlerle ilişkilidir ve kodun segmentler arasında paylaşılmasını da sağlar. Segmentler değişken uzunlukta olduğu için bellek ayırma yine bir dinamik bellek ayırma problemine dönüşür.

### 10.3 Adres çevirme

İşlemci $\langle s, d \rangle$ adresini üretir. $s$ ile segment tablosuna gidilir, oradan limit ve base alınır:

```text
d < limit[s] ?   hayır -> tuzak (adresleme hatası)
evet -> fiziksel adres = base[s] + d
```

Hoca bunu "biraz ön kontrollü bir toplama işlemi" diye özetledi. Sorun şudur: segment uzunlukları değişken olduğu için (biri 512K, öteki 1024K gibi) eşleştirmenin her seferinde doğru yapılması gerekir ve değişken boyut yine dış parçalanmaya açıktır. Bu yüzden daha gelişmiş bir mekanizma olan sayfalama kullanılır.

## 11. Sayfalama (Paging)

Slayttaki temel maddeler (ekrandan, 01:30:00):

- Sürecin fiziksel adres uzayı bitişik olmak zorunda değildir; süreç, bellek nerede müsaitse oradan yer alır.
  - Dış parçalanmayı önler.
  - Değişen boyutlu bellek parçaları sorununu önler.
- Fiziksel bellek **çerçeve (frame)** adı verilen sabit boyutlu bloklara bölünür. Boyut 2'nin kuvvetidir, 512 bayt ile 16 MB arasında.
- Mantıksal bellek aynı boyutta **sayfa (page)** adı verilen bloklara bölünür.
- Bütün boş çerçeveler takip edilir.
- $N$ sayfalık bir programı çalıştırmak için $N$ boş çerçeve bulunup program yüklenir.
- Mantıksal adresleri fiziksel adreslere çevirmek için bir **sayfa tablosu (page table)** kurulur.
- Yedek depolama (backing store) da aynı şekilde sayfalara bölünür.
- İç parçalanma hâlâ vardır.

Süreçlerin uzunluğu ne olursa olsun sayfalar ve çerçeveler sabit boyutlu olduğu için dış parçalanma oluşmaz. İç parçalanma ise yalnız son sayfada olabilir. Hoca 512 baytlık sayfalarla örnek verdi: süreç 512, 512, 512 ve 511 baytlık parçalara bölünüyorsa son sayfada 1 baytlık iç parçalanma olur (en iyi durum). Son parça 1 bayt ise 511 bayt boşa gider (en kötü durum). Bölümlemedeki değişken boyutun yerini burada sabit boyut almıştır.

### 11.1 Adres çevirme şeması

İşlemcinin ürettiği adres iki parçaya bölünür:

- **Sayfa numarası (p):** Sayfa tablosunda indeks olarak kullanılır; tablodan sayfanın bulunduğu çerçeve öğrenilir.
- **Sayfa ofseti (d):** Çerçevenin başlangıç adresine eklenir.

Mantıksal adres uzayı $2^m$ ve sayfa boyutu $2^n$ ise:

$$\underbrace{p}_{m-n \text{ bit}} \;\big|\; \underbrace{d}_{n \text{ bit}}$$

Yani $2^{m-n}$ sayfa ifade edilebilir. Çerçeve numarası ofsetle birleştirilerek fiziksel adres elde edilir.

### 11.2 Örnek: 256 baytlık sayfalar ve 600 numaralı adres

Ekrandaki modelde dört sayfalık bir süreç ve sekiz çerçeveli bir fiziksel bellek vardı (ekrandan, 01:35:00):

| Sayfa | Çerçeve |
|---|---|
| 0 | 1 |
| 1 | 4 |
| 2 | 3 |
| 3 | 7 |

Hoca hesabı kolaylaştırmak için sayfa boyutunu 256 bayt aldı ve sürecin 600 numaralı mantıksal adresine erişmek istedi (ekrandan, 01:40:00).

- Sayfa numarası: $\lfloor 600 / 256 \rfloor = 2$.
- Ofset: $600 - 2 \cdot 256 = 600 - 512 = 88$.
- Sayfa tablosu: sayfa 2 → çerçeve 3.
- Çerçeve 3'ün başlangıç adresi: $3 \cdot 256 = 768$; ikilikte çerçeve numarası `11`, ofset 88 = `1011000`.
- Fiziksel adres: $768 + 88 = 856$ (ara adım eklendi; hoca son sayıyı söylemedi, "çerçeve 3'ün adresine 88 eklenir" dedi).

Özetle: Adres sayfa boyutuna bölünür; bölüm sayfa numarasını, kalan da sayfa içindeki konumu verir. Sayfa tablosundan çerçeve numarası öğrenilir ve ofset eklenir. (Altyazıda hoca bir an "600 − 512 = 98" diyor, hemen ardından 88 olarak düzeltiyor.)

### 11.3 Örnek: 32 baytlık bellek, 4 baytlık sayfalar

Hoca ardından $n = 2$, $m = 4$ olan küçük bir örneğe geçti: 4 bitlik mantıksal adresin üst 2 biti sayfa numarası, alt 2 biti ofsettir; mantıksal bellekte 16 bayt (a, b, c, … harfleriyle gösterilen) vardır. Her sayfada dört harf bulunur: 0. sayfada a-d, 1. sayfada e-h.

Hoca `g` harfini aradı: `g` 1. sayfada ve sayfanın 2 numaralı ofsetindedir (dörtlünün üçüncü satırı). Sayfa tablosuna göre 1. sayfa 6. çerçevededir. Hoca, şekildeki sol sütundaki sayıların çerçeve numarası değil başlangıç adresi olduğunu hatırlatıp 6. çerçeveyi buldu; orada e, f, g, h vardır ve üçüncü satırda `g` bulunur. Çerçeve boyutu 4 olduğuna göre fiziksel adres $6 \cdot 4 + 2 = 26$'dır (ara adım eklendi).

<!-- BELİRSİZ: Bu slaydın karesi yok; sayfa tablosunun diğer girdileri ekrandan doğrulanamadı. Sayfa 1 → çerçeve 6 bilgisi altyazıdan alındı. -->

### 11.4 Kitap benzetmesi

Hoca sayfalamayı kitap okumaya benzetti: 1024 sayfalık bir kitabı 1024 gün boyunca her gün bir sayfa okuyacaksanız, yanınızda yalnız o gün okuyacağınız sayfayı taşırsınız, bütün kitabın ağırlığını değil. Süreç için de yalnız ilgili sayfalar önemlidir.

## 12. Sayfa Boyutu ve Boş Çerçeve Listesi

### 12.1 Sayfa boyutunun etkisi

Sayfa boyutu küçülürse iç parçalanma olasılığı genel olarak azalır, çünkü son sayfada boşa gidebilecek en büyük miktar sayfa boyutundan 1 eksiktir. Hoca bunu 256 baytlık sayfalarla son sayfada 156 bayt kullanılıp 100 bayt boş kaldığı, sonra sayfa boyutunun 128'e indirildiği bir örnekle anlatmaya çalıştı.

> **Ders sonrası not:** Hocanın bu örnekteki hesabı karışık. 156 bayt 128 baytlık sayfalarla $128 + 28$ olarak bölünür ve son sayfada yine $128 - 28 = 100$ bayt boş kalır; yani bu özel sayıda kazanç olmuyor. Genel ilke (en kötü durum ve ortalama iç parçalanmanın sayfa boyutuyla orantılı olması) doğrudur.

**Soru:** Sayfa boyutunu küçültmek iç parçalanmayı azalttı. Peki bunun başka, kötü bir yan etkisi olabilir mi? (Hoca soruyu sözlü olarak bir öğrenciye yöneltti.) **Cevap:** Sayfa tablosu büyür. Önceden 3 sayfa varken belki 8 sayfa tutmak gerekir. Sayfa tablosu da fiziksel bellekte tutulduğu için daha uzun bir tablo, belleği yine verimsiz kullanmak demektir. Bu bir optimizasyon problemidir.

Hoca uç durumu da gösterdi: sayfa boyutu 1 bayt yapılırsa iç parçalanma hiç kalmaz ama bellek uzunluğu kadar bir sayfa tablosu gerekir. "Attığın taş ürküttüğün kurbağaya değmez."

Sayısal örnek:

- Sayfa boyutu 2048 bayt, süreç boyutu 72.766 bayt.
- $72766 = 35 \cdot 2048 + 1086$: 35 tam sayfa ve 1.086 baytlık bir artık.
- Süreç 36 çerçeve kullanır; son çerçevede $2048 - 1086 = 962$ bayt iç parçalanma oluşur.
- En kötü durumda iç parçalanma 1 çerçeve eksi 1 bayttır; ortalamada yarım çerçevedir.
- Sayfa boyutu 1 bayt olsaydı süreç 72.766 sayfa, sayfa tablosu da 72.766 girdi olurdu.

Bu yüzden bazı sistemler birden fazla sayfa boyutu destekler; hoca Solaris'in 8 KB ve 4 MB'lik iki sayfa boyutunu ihtiyaca göre birlikte kullandığını söyledi. Sayfa tablosunda arama da bir maliyettir (hash ile kısaltılabilir), tablo uzadıkça ona bellekte ayrıca yer ayırmak gerekir.

### 12.2 Boş çerçeveler

İşletim sistemi boş çerçevelerin listesini tutmalıdır. Hocanın anlattığı örnekte:

- Ayırmadan önce boş çerçeveler: 14, 13, 18, 20, 15.
- Yeni süreç 4 sayfalıdır.
- Ayırma: sayfa 0 → 14, sayfa 1 → 13, sayfa 2 → 18, sayfa 3 → 20.
- Ayırmadan sonra boş çerçeve listesinde 15 kalır.

Hoca, bir şeyi düzeltirken (sayfa boyutu) başka bir şeyin (tablo boyutu, boş liste yönetimi) değişebildiğini vurguladı.

## 13. TLB ve Etkin Erişim Süresi

### 13.1 Neden TLB?

Sayfa tablosu bellekte durur. Sayfa tablosunun yeri **PTBR (page-table base register)**, uzunluğu **PTLR (page-table length register)** ile tutulur. Ancak tabloda arama yine bellekte yapılır ve yavaştır: her veri erişimi için önce tabloya (bir bellek erişimi), sonra veriye (ikinci bellek erişimi) gidilir.

Çözüm, işlemcinin içinde tek saat çevriminde arama yapabilen bir donanımdır: **TLB (translation look-aside buffer)**. TLB, önbelleğe benzeyen bir ilişkili bellektir (associative memory). Sayfa numarası verildiğinde bütün girdilerine aynı anda (paralel) bakar ve çerçeve numarasını döndürür; "önce buna, sonra şuna bak" diye sırayla aramaz.

### 13.2 TLB ile adres çevirme

İşlemci $\langle p, d \rangle$ üretir:

- $p$ TLB'de aranır. Bulunursa (**TLB hit**) çerçeve numarası doğrudan alınır ve ofset eklenir.
- Bulunamazsa (**TLB miss**) sayfa tablosuna gidilir, çerçeve oradan alınır.

Hoca bilgisayar donanımındaki "cache hit / cache miss" kavramlarıyla aynı mantık olduğunu söyledi. Tasarımın başarısı isabet oranıyla (hit ratio) ölçülür. Bilgisayar belgelerinde bu oranın %90'ların üzerinde olduğu görülür.

Slayttaki ek ayrıntılar (ekrandan, 01:45:00):

- Bazı TLB'ler her girdide **adres uzayı kimliği (ASID)** tutar; bu, her süreci benzersiz tanımlayıp adres uzayı koruması sağlar. Tutmuyorsa her bağlam değiştirmede TLB boşaltılmalıdır (flush).
- TLB'ler genellikle küçüktür: 64 ile 1.024 girdi.
- TLB miss olduğunda değer bir dahaki erişim için TLB'ye yüklenir; bu yüzden değiştirme politikaları düşünülmelidir.
- Bazı girdiler kalıcı hızlı erişim için sabitlenebilir (wired down).

### 13.3 Etkin erişim süresi (EAT)

Hoca örnekte önce "milisaniye" dedi, sonra GHz düzeyindeki sistemlerde bunun nanosaniye olması gerektiğini belirtti.

- Verilen: bellek erişimi 100 ns. TLB yokken her erişim $100 + 100 = 200$ ns sürer (tablo + veri).
- İsabet oranı $\alpha = 0.80$:

$$EAT = 0.80 \cdot 100 + 0.20 \cdot 200 = 80 + 40 = 120 \text{ ns}$$

- İsabet oranı $\alpha = 0.99$:

$$EAT = 0.99 \cdot 100 + 0.01 \cdot 200 = 99 + 2 = 101 \text{ ns}$$

Yani 200 ns'lik erişim %80 isabetle 120 ns'ye, %99 isabetle 101 ns'ye iner.

**Soru:** Süre nasıl bu kadar düştü? **Cevap:** TLB olmasaydı sayfa tablosunda arama yapılacaktı; bu, işletim sisteminin bellekteki sayfa tablosuna sormak demektir ve bir bellek erişiminden farksızdır. 100 birim sorgulama, 100 birim de veriyi getirmek için gider, toplam 200. Sorgulama TLB ile bir saat çevrimi mertebesine indirilince erişim çok hızlanır.

> **Ders sonrası not:** Hoca TLB arama süresi için $\varepsilon = 20$ ns'den ve $EAT = (1+\varepsilon)\alpha + (2+\varepsilon)(1-\alpha) = 2 + \varepsilon - \alpha$ formülünden de söz etti, ama 120 ve 101 ns sonuçları TLB arama süresini hesaba katmıyor. $\varepsilon = 20$ ns eklenirse sonuçlar $0.80 \cdot 120 + 0.20 \cdot 220 = 140$ ns ve $0.99 \cdot 120 + 0.01 \cdot 220 = 121$ ns olur.

<!-- BELİRSİZ: EAT slaydının karesi yok; değerler altyazıdan alındı ve python ile kontrol edildi. -->

## 14. Sayfalamada Koruma ve Paylaşılan Sayfalar

### 14.1 Bellek koruması

Slayttaki maddeler (ekrandan, 01:50:00):

- Bellek koruması, her çerçeveye okuma-salt mı yoksa okuma-yazma mı izinli olduğunu gösteren bir koruma biti eklenerek sağlanır. Yalnız çalıştırma (execute-only) gibi durumlar için başka bitler de eklenebilir.
- Sayfa tablosunun her girdisine bir **valid-invalid biti** eklenir:
  - "valid": İlgili sayfa sürecin mantıksal adres uzayındadır, yani yasal bir sayfadır.
  - "invalid": Sayfa sürecin mantıksal adres uzayında değildir.
  - Bunun yerine PTLR de kullanılabilir.
- Her ihlal çekirdeğe tuzak (trap) üretir.

Hocanın örneğinde sayfa 0 → çerçeve 2, 1 → 3, 2 → 4, 3 → 7, 4 → 8, 5 → 9 eşlenmişti. Tablo 6 ve 7. girdilerle devam ediyor gibi görünse de sürecin 6. sayfası yoktur; o girdide bir çerçeve numarası yazsa bile erişim engellenmelidir. Bu girdiler invalid (0) işaretlenerek koruma sağlanır.

### 14.2 Paylaşılan sayfalar

Hoca örneği Word ile verdi: Beş ayrı belge açtığınızda arka planda yazım denetimi, kalınlaştırma gibi işleri yapan rutinler çalışır. Her belge için bu rutinleri sıfırdan belleğe yüklemeye gerek yoktur. Kod yeniden girilebilir (reentrant), yani süreçler arasında paylaşılabilir ise bu rutinler bellekte bir kez paylaşılan kod olarak tutulur, süreçler oradan kullanır.

Ekrandaki örnek (ekrandan, 01:55:00):

| Süreç | ed 1 | ed 2 | ed 3 | veri |
|---|---|---|---|---|
| P1 | 3 | 4 | 6 | 1 (data 1) |
| P2 | 3 | 4 | 6 | 7 (data 2) |
| P3 | 3 | 4 | 6 | 2 (data 3) |

Fiziksel bellekte çerçeve 3'te ed 1, 4'te ed 2, 6'da ed 3, 1'de data 1, 7'de data 2, 2'de data 3 vardır. Düzenleyici kodu üç süreç için ayrı ayrı yüklenseydi 9 çerçeve gerekirdi; paylaşımla 3 çerçeve yeter. Hocanın ifadesiyle 6 sayfanın ve 6 çerçevenin gereksiz yere belleği işgal etmesi önlenir.

> **Hocanın vurgusu:** Paylaşılan kodun yeniden girilebilir olması için global ve statik değişken kullanılmamalı, modülerliğe dikkat edilmelidir. Örneğin bir belgede bir yazıyı kalın yaptığınızda öbür belgede aynı yer kalın olmamalıdır. Metin global değişkende tutulursa bir sürecin verisi diğerine geçer: P2 işlemciden çıkıp P1 geldiğinde P2'nin verisi P1'e, P1'in verisi P3'e gider ve her şey karışır. Yerel değişkenler her süreç için ayrı tutulur.

## 15. Sayfa Tablosu Yapıları

Modern bilgisayarlar genellikle 32 bitlik mantıksal adres kullanır, yani $2^{32}$ adres. Sayfa boyutu 4 KB ($2^{12}$) ise:

$$\frac{2^{32}}{2^{12}} = 2^{20} \approx 1 \text{ milyon girdi}$$

Her girdi 4 bayt ise sayfa tablosu tek başına $2^{20} \cdot 4 = 4$ MB fiziksel bellek ister. Tablo uzadıkça arama zorlaşır ve tablonun bitişik tutulması da sorun olur. Bunun için üç yaklaşım önerilmiştir: hiyerarşik sayfalama, karma (hashed) sayfa tablosu ve ters (inverted) sayfa tablosu. Hepsinde amaç yine bir sayfayı bir çerçeveye eşlemektir, yalnız yöntem farklıdır.

### 15.1 Hiyerarşik sayfalama

Sayfa numarası iki parçaya bölünür: ilk parça dış sayfa tablosuna (outer page table), ikinci parça iç sayfa tablosuna bakar. Böylece tablonun tek parça ve bitişik olma zorunluluğu kalkar, tablolar daha küçük olur. Hoca bunu aralıklarla anlattı: dış tablo "1-500 arası şu iç tabloda" der, aranan adres o aralıkta değilse o iç tabloya hiç bakılmaz.

Adres: $p_1$ dış sayfa indeksi, $p_2$ iç sayfa indeksi, $d$ ofset. Önce $p_1$ ile dış tablodan iç tablo bulunur, $p_2$ ile iç tablodan çerçeve bulunur, ofset çerçeveye eklenir. Bu, ileri eşlemeli sayfa tablosu (forward-mapped page table) olarak da anılır.

> **Ders sonrası not:** 32 bit adres ve 4 KB sayfa için standart bölünme $p_1 = 10$, $p_2 = 10$, $d = 12$ bittir. Altyazıda hocanın "12 bitini birine, 10 bitini diğerine" ifadesi büyük olasılıkla Whisper ya da konuşma kaynaklı bir karışıklıktır.

**64 bit adres uzayı** (ekrandan, 02:00:00):

- Sayfa boyutu 4 KB ($2^{12}$) ise sayfa tablosu $2^{64}/2^{12} = 2^{52}$ girdi içerir.
- İki seviyeli şemada iç tablolar $2^{10}$ adet 4 baytlık girdi olabilir. Adres: dış sayfa 42 bit, iç sayfa 10 bit, ofset 12 bit.
- Dış sayfa tablosu yine $2^{42}$ girdi, yani $2^{44}$ bayttır.
- Bir çözüm ikinci bir dış sayfa tablosu eklemektir; ama örnekte ikinci dış tablo bile $2^{34}$ bayt olur ve bir fiziksel bellek konumuna ulaşmak için 4 bellek erişimi gerekebilir.

Üç seviyede $p_1$, $p_2$, $p_3$ ve $d$ vardır: önce en dıştaki, sonra daha içteki tabloya bakılır. Hoca bunu öğrenci numaralarına benzetti: numaranın ilk haneleri yıl gibi bir bilgiyi taşır, her bit grubunun bir anlamı vardır.

### 15.2 Karma (hashed) sayfa tablosu

Adres uzayı 32 bitten büyük olunca bütün girdilere bakmak zorlaşır. Sayfa numarası bir karma fonksiyonundan geçirilir ve doğrudan karma tablosundaki ilgili kovaya gidilir. Kovada aynı karma değerine düşen girdiler bir bağlı liste olarak tutulur; her elemanda sanal sayfa numarası, eşlendiği çerçeve ve sonraki elemana işaretçi bulunur. Aranan sayfa numarası listede eşleşen elemanla bulunur, çerçeve numarası ofsetle birleştirilir.

**Soru:** Veri yapılarından hatırlarsanız karma tablosunda çakışma (collision) olunca kullanılan iki yaklaşım nedir? **Cevap:** Açık adresleme (open addressing) ve ayrı zincirleme (separate chaining). Açık adreslemede yer doluysa bir sonraki, iki sonraki ya da dört sonraki gibi başka bir yere bakılır. Ayrı zincirlemede çakışan elemanlar bir bağlı listede tutulur; örneğin mod 18'e göre kalanı 7 olanlar aynı listededir.

Listede arama yine $O(n)$ olabilir ama $n$ bütün tablo yerine kısa bir listedir. 64 bit adresler için bunun bir türü olan kümelenmiş sayfa tablosu (clustered page table) kullanılır.

> **Ders sonrası not:** Hoca karma fonksiyonunun "kriptografik olarak güvenli" olmasından söz etti. Sayfa tablosu için gereken bu değil, hızlı hesaplanan ve girdileri düzgün dağıtan (az çakışma üreten) bir fonksiyondur; kriptografik güvenlik burada amaç değildir.

### 15.3 Ters (inverted) sayfa tablosu

Şimdiye kadar her süreç için sayfa → çerçeve eşleştiren bir tablo vardı. Çerçeve numaraları fiziksel belleğin parçalarını gösterdiği için zaten benzersizdir. Ters sayfa tablosunda eşleme tersine çevrilir: her fiziksel çerçeve için tek bir girdi vardır ve girdi o çerçevede hangi sürecin hangi sayfasının durduğunu söyler. Yalnız sayfa numarası yetmez, süreç kimliği (PID) de eklenir: "8. çerçevede şu PID'li sürecin 3. sayfası var" (ekrandan, 02:05:00).

Slayttaki maddeler (ekrandan, 02:05:00):

- Her süreç için bütün olası mantıksal sayfaları izleyen bir tablo yerine bütün fiziksel sayfalar izlenir.
- Gerçek bellekteki her sayfa için bir girdi vardır.
- Girdi, o konumdaki sayfanın sanal adresini ve sayfanın sahibi olan süreç bilgisini içerir.
- Her sayfa tablosunu saklamak için gereken belleği azaltır, ama bir sayfa başvurusunda tabloyu aramak için gereken süreyi artırır.
- Aramayı bir ya da birkaç girdiyle sınırlamak için karma tablosu kullanılır; TLB erişimi hızlandırabilir.
- Paylaşılan bellek nasıl gerçeklenecek? Bir sanal adresin paylaşılan fiziksel adrese tek eşlemesi olabildiği için zorlaşır.

Adres çevirme: İşlemci $\langle pid, p, d \rangle$ üretir; tabloda $\langle pid, p \rangle$ eşleşmesi aranır. Eşleşme $i$. girdide bulunursa fiziksel adres $\langle i, d \rangle$ olur.

> **Ders sonrası not:** Hoca bir yerde ters sayfa tablosunun "daha hızlı arama imkânı" sağlayacağını söyledi; slayttaki doğru ifade, belleği azalttığı ama arama süresini artırdığıdır. Hız, karma tablosu ve TLB ile geri kazanılır.

## 16. Örnek Mimariler: Intel ve ARM

### 16.1 Intel IA-32

Endüstride en yaygın mimari olduğu için Pentium ve sonrası Intel işlemciler örneklendi. Intel 32 bit mimarisinde bölümleme ve sayfalama birlikte kullanılır:

- Her segment en çok 4 GB olabilir.
- Süreç başına en çok 16K segment vardır ve iki bölüme ayrılır:
  - İlk bölüm: sürece özel en çok 8K segment, yerel tanımlayıcı tablosunda (LDT, Local Descriptor Table).
  - İkinci bölüm: süreçler arasında paylaşılan en çok 8K segment, global tanımlayıcı tablosunda (GDT, Global Descriptor Table).
- İşlemcinin ürettiği mantıksal adres bir seçici (selector) ve ofsetten oluşur. Seçiciyle bir tanımlayıcı (descriptor) bulunur, tanımlayıcıdaki taban adrese ofset eklenir. Bu, bölümlemedeki yapıya çok benzer.
- Sayfalama 4 KB ve 4 MB'lik sayfaları destekler ve hiyerarşik bir yaklaşımla yapılır.

(Altyazıda "Local/Global Distributor Table" geçiyor; doğru terim "Descriptor Table"dır.)

Ardından günümüzün klasik mimarisi olan x86-64'e de değinildi.

### 16.2 ARM

ARM, mobil cihazlarda çok kullanılan bir işlemci ailesidir; 32 bitlik ve RISC tabanlıdır (Intel daha çok CISC tabanlıdır).

- Sayfalar 4 KB ve 16 KB'dir.
- 1 MB ve 16 MB'lik büyük bloklara "section" denir.
- Section'lar için tek seviyeli, daha küçük sayfalar için iki seviyeli sayfalama kullanılır.
- İki seviyeli TLB vardır.

Hoca ayrıntıların kitapta bulunduğunu söyledi.

## 17. Sanal Belleğe Kısa Giriş

Hoca 8. bölümü bitirdikten sonra 9. bölüme kısa bir giriş yaptı. Sayfalamada güzel şeyler sağlandı: süreçler bitişik olmak zorunda değil, dış parçalanma yok, iç parçalanma azaldı, aramayı hızlandırmak için TLB ve önbellekler, hiyerarşik yaklaşımlar var. Ama hâlâ bir sürecin (ya da $n$ sürecin) bütün sayfaları ana bellektedir.

**Sanal bellek**, ana belleğin dışında diskin belli bir kısmını ana bellek gibi kullanır. Takastakine benzer bir mantıkla az kullanılan sayfalar diskte tutulur; sürecin bir kısmı ana bellekte, bir kısmı diskte durur ve ihtiyaç duyulduğunda sayfalar belleğe getirilir. Böylece belki 5 yerine 8 süreç aynı anda bellekte bulunabilir ama her sürecin her sayfası bellekte olmaz. Windows'ta bu alanın boyutu belli bir yere kadar artırılabilir; disk okuma yazma ve arama açısından yavaş olduğu için yalnız belli bir bölge kullanılır.

Slayttaki maddeler (ekrandan, 02:10:00):

- Sanal bellek, kullanıcının mantıksal belleğini fiziksel bellekten ayırır.
- Yürütme için programın yalnız bir kısmının bellekte olması gerekir.
- Bu yüzden mantıksal adres uzayı fiziksel adres uzayından çok daha büyük olabilir.
- Adres uzaylarının birkaç süreç tarafından paylaşılmasına izin verir.
- Daha verimli süreç oluşturmayı sağlar.
- Aynı anda daha çok program çalışabilir.
- Süreçleri yüklemek ya da takaslamak için daha az G/Ç gerekir.

> **Hocanın vurgusu:** Bu yaklaşımın adı talep üzerine sayfalamadır (demand paging); "bunu unutmayın." Bir takaslayıcı (swapper) yardımıyla bir sürecin bazı sayfaları (ya da tamamı) gerektiğinde diske gönderilir, başka bir sürecin sayfaları belleğe getirilir.

Hoca, hangi sayfanın dışarı atılacağına karar verirken kilitlenme konusundaki "kurban seçme" (victim) mantığına benzer bir mantık kullanıldığını hatırlattı: kilitlenmeyi çözmek için bir süreç kurban seçiliyordu ve hep aynı süreç kurban olabiliyordu. Burada da kurban sayfa seçilir. Bunun için FIFO, optimal ve LRU (least recently used) gibi algoritmalar vardır.

Kısa LRU örneği (3 çerçeve, başvuru dizisi 7, 0, 1, 2, 0, 3):

| Başvuru | Çerçeveler | Açıklama |
|---|---|---|
| 7 | 7 | boş çerçeveye yüklendi |
| 0 | 7, 0 | boş çerçeveye yüklendi |
| 1 | 7, 0, 1 | boş çerçeveye yüklendi |
| 2 | 2, 0, 1 | en uzun süredir kullanılmayan 7 atıldı |
| 0 | 2, 0, 1 | bellekte, değişiklik yok |
| 3 | 2, 0, 3 | en uzun süredir kullanılmayan 1 atıldı |

Bu konu sonraki derslerde ayrıntılı işlenecek.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:39:32): Slaytta MS-DOS'un Intel 80x86 üzerinde 4 relocation register kullandığı yazıyor. Bu dört yazmaç hangileridir?

> **Çözüm:** Genel amaçlı yazmaçlar (AX, BX, CX, DX) değil, segment yazmaçlarıdır: CS (kod), SS (yığın), DS (veri) ve ES (ek segment). Her biri ilgili segmentin bellekteki başlangıç noktasını tutar.

**Soru 2** (derste sözlü, 00:40:26): 8086'da `MOV CS, 10` gibi bir komutla segment yazmacına anlık değer yazılabilir mi?

> **Çözüm:** Hayır. Segment yazmacına anlık değer doğrudan yazılamaz; değer önce genel amaçlı bir yazmaca (örn. AX) konur, sonra segment yazmacına aktarılır. (CS ise `MOV` ile hiç yüklenemez, uzak atlama/çağrı ile değişir.)

**Soru 3** (ekrandan, 00:50:00): 100 MB'lik bir süreç, aktarım hızı 50 MB/s olan bir diske takaslanıyor. Aynı boyuttaki hedef süreç de diskten getirilecek. Bağlam değiştirmenin takas bileşeni ne kadardır?

> **Çözüm:** Swap out $= 100/50 = 2$ s $= 2000$ ms; swap in $= 2000$ ms; toplam $4000$ ms $= 4$ s.

**Soru 4** (derste sözlü, 00:51:01): Süreç işletim sistemine bellek isteğini ve bırakmasını `request_memory()` / `release_memory()` ile bildirir. Bunun C'deki karşılığı nedir?

> **Çözüm:** Bellek istemek için `malloc`, bırakmak için `free`.

**Soru 5** (derste sözlü, 01:07:15): Değişken bölümlü bitişik ayırmada özellikle dış parçalanmayı azaltmak için ne yapılabilir?

> **Çözüm:** Süreçleri bir uca kaydırıp boşlukları tek bir büyük delikte toplamak, yani sıkıştırma (compaction). Ancak relocation register'ların güncellenmesi, süreçlerin durdurulması ve süren G/Ç işlemleri gibi sorunlar yüzünden pratik değildir.

**Soru 6** (ekrandan, 01:40:00): Sayfa boyutu 256 bayt, sayfa tablosu 0→1, 1→4, 2→3, 3→7. Mantıksal adres 600'ün fiziksel adresi nedir?

> **Çözüm:** $600 = 2 \cdot 256 + 88$; sayfa 2, ofset 88. Sayfa 2 çerçeve 3'tedir. Fiziksel adres $= 3 \cdot 256 + 88 = 856$. (Derste yöntem verildi, son sayı söylenmedi; python ile kontrol edildi.)

**Soru 7** (derste sözlü, 01:39:46): Sayfa boyutunu küçültmek iç parçalanmayı azaltır. Bunun dezavantajı nedir?

> **Çözüm:** Sayfa sayısı ve dolayısıyla sayfa tablosu büyür. Tablo da fiziksel bellekte tutulduğu için bellek yine verimsiz kullanılır; arama maliyeti de artar.

**Soru 8** (derste sözlü, 01:41:30): Sayfa boyutu 2048 bayt, süreç 72.766 bayt. Kaç sayfa gerekir ve iç parçalanma ne kadardır?

> **Çözüm:** $72766 = 35 \cdot 2048 + 1086$. 36 çerçeve gerekir; son çerçevede $2048 - 1086 = 962$ bayt iç parçalanma vardır.

**Soru 9** (derste sözlü, 01:48:19): Bellek erişimi 100 ns, TLB isabet oranı %80 ve %99 iken etkin erişim süresi nedir (TLB arama süresi ihmal)?

> **Çözüm:** $0.80 \cdot 100 + 0.20 \cdot 200 = 120$ ns; $0.99 \cdot 100 + 0.01 \cdot 200 = 101$ ns. TLB olmadan her erişim 200 ns'dir.

**Soru 10** (derste sözlü, 02:02:28): Karma tablolarda çakışma olduğunda kullanılan iki yaklaşım nedir?

> **Çözüm:** Açık adresleme (open addressing: dolu yerden sonraki uygun yere bakılır) ve ayrı zincirleme (separate chaining: çakışan elemanlar bağlı listede tutulur). Karma sayfa tablosu ayrı zincirleme kullanır.

**Soru 11** (derste sözlü, 02:12:46): 3 çerçeve ve 7, 0, 1, 2, 0, 3 başvuru dizisiyle LRU uygulanırsa 2 ve 3 geldiğinde hangi sayfalar atılır?

> **Çözüm:** 2 geldiğinde en uzun süredir kullanılmayan 7 atılır (çerçeveler 2, 0, 1). 0 bellektedir. 3 geldiğinde en uzun süredir kullanılmayan 1 atılır (çerçeveler 2, 0, 3).

## Dersin Toparlaması

Bu derste ana bellek yönetimi en basit modelden başlayarak adım adım geliştirildi. Önce işlemcinin yalnız yazmaçlara ve belleğe doğrudan erişebildiği, belleğin base ve limit yazmaçlarıyla korunduğu temel model kuruldu. Adreslerin derleme, yükleme ya da çalışma zamanında bağlanabildiği; kullanıcı programının yalnız mantıksal adresleri gördüğü, dönüşümü MMU'nun relocation register gibi yapılarla yaptığı anlatıldı. Dinamik bağlama ile kütüphanelerin yalnız gereken kısmının getirildiği, takasın ise disk yavaşlığı yüzünden pahalı olduğu ve mobil cihazlarda yerini uygulama sonlandırmaya bıraktığı görüldü.

Bitişik ayırmanın dış parçalanmaya, sabit boyutlu bölümlerin iç parçalanmaya yol açtığı; first/best/worst/next fit algoritmaları ve sıkıştırmanın neden pratik olmadığı tartışıldı. Bölümleme, belleği programcının mantıksal görünümüne göre böldü ama değişken boyut sorununu çözemedi. Sayfalama sabit boyutlu sayfa ve çerçevelerle dış parçalanmayı ortadan kaldırdı; bunun bedeli sayfa tablosunun boyutu ve erişim süresidir. TLB erişim süresini neredeyse tek bellek erişimine indirir; hiyerarşik, karma ve ters sayfa tabloları ise büyük adres uzaylarında tablo boyutunu yönetir. Dersin sonunda, sayfalamada bile bütün sayfaların bellekte tutulması sınırını kaldıran sanal bellek ve talep üzerine sayfalama fikrine giriş yapıldı; sayfa değiştirme algoritmaları sonraki dersin konusudur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
