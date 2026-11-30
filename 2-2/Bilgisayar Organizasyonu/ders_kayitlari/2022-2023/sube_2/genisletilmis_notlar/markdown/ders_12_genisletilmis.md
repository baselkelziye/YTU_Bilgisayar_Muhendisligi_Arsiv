# Ders 12 Genişletilmiş Notu: Sanal Bellek, Sayfa Tablosu, TLB ve Sayfa Değiştirme; Önbellek Soru Çözümleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önbelleğin tekrarı ve bellek hiyerarşisinin devamı
- 2. Sanal bellek kavramı
- 3. Sanal adresten fiziksel adrese dönüşüm
- 4. Sayfa tablosu
- 5. Önbellek ile sanal belleğin karşılaştırılması
- 6. TLB (Translation Lookaside Buffer)
- 7. Sayfa değiştirme politikaları
- 8. Soru çözümleri
- Örnek Sorular

Ders Zoom üzerinden, slaytlar, ders kitabı PDF'i ve dijital beyaz tahta kullanılarak işlenir. İlk yarıda sanal bellek, sayfa tablosu ve TLB anlatılır; ikinci yarıda geçmiş yılların sınav sorularıyla sanal bellek ve önbellek adres bölümlendirmesi çalışılır. Kitap olarak Patterson ve Hennessy'nin "Computer Organization and Design" (RISC-V sürümü) kitabının şekilleri gösterilir (ekrandan, 01:15:00).

## 1. Önbelleğin tekrarı ve bellek hiyerarşisinin devamı

### 1.1 Önbellek neden var?

Hoca önceki haftanın konusu olan önbelleği (cache) hatırlatarak başlar. Önbellek, bir bilgisayarın çalışması için zorunlu değildir: CPU aritmetik işlemleri yapabilir, veriyi de doğrudan bellekten alabilir. Sorun, işlemci hızları hızla artarken bellek hızlarının aynı oranda artmamasıdır. Bu farkı kapatmak için araya bir, hatta birkaç seviye önbellek konur. Önbellek uzamsal (spatial) ve zamansal (temporal) yerellikten yararlanır: bellekteki bilgi bloklar halinde taşınır, çünkü kullanılan bir verinin yakınındaki verilerin de yakında kullanılması beklenir.

Önbellek tasarımında şu parametreler seçilir:

- Eşleme türü: direct mapped, set associative ya da fully associative. Set associative ise kaç yollu (n) olacağı ve bunun avantaj/dezavantajları.
- Değiştirme politikası (replacement policy): önbellek doluyken bellekten gelen yeni bloğun nereye konacağı; FIFO, LRU (least recently used) gibi.
- Yazma politikası: önbellekte değişen bir veri bellekte hemen mi (write-through), yoksa sonra mı (write-back) güncellenecek.

Bu seçimler bütçeye ve üretim kabiliyetine bağlıdır. En büyük kapasiteli ve en büyük bloklu önbellek her zaman daha iyi performans verir ama aynı zamanda ekonomik olması gerekir.

### 1.2 Hiyerarşinin hikâyesi

Hoca hiyerarşiyi çizerek özetler. CPU'nun içinde yazmaçlar vardır; her şeyi yazmaçlarda tutmak maliyetlidir. CPU içine küçük bir L1 önbellek, onun arkasına daha büyük bir L2 önbellek, onun arkasına da ana bellek (RAM) gelir. CPU bir adrese erişmek istediğinde önce L1'e bakar; yoksa (miss, "ıskalama") L2'ye, orada da yoksa belleğe bakar. Bellekte bulunan bilgi bir blok olarak L2'ye, oradan daha küçük bir blok olarak L1'e taşınır. Hocanın örneğinde bellekten L2'ye 48 byte, L2'den L1'e 8 byte gibi farklı boyutlar taşınabilir; L1'in kapasitesi küçük olduğu için taşınan birim de küçüktür.

Hikâyenin devamı: bilgi bellekte de bulunamayabilir. Belleğin arkasında çok daha büyük bir ikincil bellek (hard disk, SSD) vardır. Nasıl ki L2'de bulunamayan bilgi RAM'den getiriliyorsa, RAM'de bulunamayan bilgi de diskten getirilir. Bu konu sanal bellek (virtual memory) adıyla anılır. Diskten belleğe taşınan birim çok daha büyüktür (örneğin 1 KB mertebesi). Önbellek tarafında taşınan birime blok ya da satır (line), disk ile bellek arasında taşınan birime ise sayfa (page) denir. "Sayfa" adı, taşınan bilginin büyük olduğunu vurgular.

### 1.3 Genel önbellekleme fikri

Ekrandaki slayt önbelleklemenin bilgisayar sistemlerinde her yerde karşımıza çıktığını söyler: dosya sistemi önbelleği, web sayfası önbelleği, yazılımda sonuç saklama (memoization) (ekrandan, 00:20:00). Genel fikir şudur: bir iş pahalıysa ve tekrar tekrar yapılıyorsa, bir kez yap ve sonucu sakla. Bizim durumumuzda pahalı olan RAM'e erişim süresidir; bu yüzden tek bir bilgi yerine bir blok getirilip önbellekte tutulur. Aynı mantık ikincil bellekten belleğe taşırken de gerekir.

Ortalama erişim süresi hit ve miss oranlarına bağlıdır; bu iki oranın toplamı 1'dir. Hoca bellek hiyerarşisinin mezun olana kadar farklı derslerde sık duyulacak bir terim olduğunu söyler; şimdiye kadar hiyerarşinin üst kısmı incelenmiştir, bu derste sanal bellek kısmına odaklanılır.

## 2. Sanal bellek kavramı

### 2.1 Öğrencinin yorumu ve tanım

Hoca sınıfa "sanal bellek deyince aklınıza ne geliyor?" diye sorar.

**Soru:** Bir öğrenci, sanal belleğin sabit diskin bir bölümünün normal bellek gibi kullanılması olduğunu söyler. **Cevap:** Hoca bunun yanlış olmadığını, doğru sayılabileceğini, ama derste biraz farklı bir yoruma gidileceğini söyler.

Kısa tanım: her programın kendine ait, oldukça büyük bir hafıza uzayı vardır ve bu her program için ayrı düşünülür. Slayttaki ifadeyle, sanal belleği gerçekleyen yazılım ve donanımın görevi her programın her sanal adresini ana bellekteki bir fiziksel adrese eşlemektir. Bir programın sanal adresi ile başka bir programın sanal adresi aynı fiziksel adrese eşlenebilir (ekrandan, 00:30:00).

### 2.2 Neden ortaya çıktı?

Eskiden satılan bazı bilgisayar sistemlerinde (hoca Commodore 64 tarzı sistemleri örnek verir) donanım sabittir: ne kadar RAM ve önbellek olacağı bellidir, üretici kendi yazılımını kurar, belirli programlar çalışır, donanım çeşitliliği yoktur. Böyle bir durumda sanal belleğe ihtiyaç yoktur.

Kişisel bilgisayarlar yaygınlaşınca herkes farklı özelliklerde bilgisayar almaya başlamıştır: kimi çok güçlü bir makine alır, kimi hâlâ 1-2 GB RAM'li bir makine kullanır. Programların kullandığı bellek miktarı ise gittikçe artar. Hoca sınıfa şunu sorar: RAM'in 2 GB ise ve birlikte çalıştırman gereken 2-3 programın toplam belleği 3 GB ise, bunları çalıştırabilir misin? Bir öğrenci çalışacağını söyler; hoca bunu sağlayan şeyin sanal bellek olduğunu belirtir. Disk ile bellek arasında bilgiler getirilip götürülerek, o anda (t anında) çalışan program için gereken adresler belleğe taşınır.

Bu işi yönetebilmek için bütün kaynaklara erişimi olan ve her şeyi bilen bir yapı gerekir: işletim sistemi. Program kurulurken ne kadar bellek gerektiğini ve nereye eşleneceğini işletim sistemi hesaplar. Bilgisayara sonradan bir RAM daha takıldığında işlerin bozulmaması da işletim sisteminin sanal belleği iyi yönetmesinden kaynaklanır; sanal bellek olmasaydı bu imkânsız olurdu.

Sanal bellek uzayı gerçek bellekten çok daha büyüktür, ama sanaldır: öyle bir yer aslında yoktur. Program öyle bir alanda çalıştığını düşünür, gerçekte bellekte belirli konumlarda çalışır.

**Soru:** Bir program çalışırken yoğun işlem gerektiren kısımlar RAM'de, daha az işlem gerektiren kısımlar sanal belleğe mi atılır? **Cevap:** Program çok bellek tüketmiyorsa çoğu zaman disk ile bir işin olmaz: program açılırken kullanılacak şeyler diskten RAM'e taşınır ve hep bellekle çalışılır. Çok büyük programlar ya da birlikte çalışan çok sayıda program kullanıldığında toplam bellek RAM'e sığmaz. O zaman programda kullanılacak bilgilerin sürekli diskten belleğe getirilmesi, bellekteki bazı bilgilerin de çıkarılması gerekir. Disk en verimsiz erişim cihazıdır, çok yavaş çalışır; bu, bilgisayarın birden yavaşlamasına yol açabilir. Hoca burada sabit diski kastettiğini, SSD'lerde bu sorunun biraz daha çözülmüş olduğunu ekler.

### 2.3 Tasarım parametreleri

Sanal bellek içeren bir sistemin tasarımında en önemli parametreler şunlardır:

- Sayfa boyutu: ikincil bellekten RAM'e bir seferde taşınan bilgi miktarı. Önbellekteki block size / line size karşılığıdır.
- Yerleştirme ve değiştirme politikası: getirilen sayfanın RAM'de nereye konacağı. RAM boşsa sayfalar sırayla dizilir, ama RAM kısa sürede dolar; dolduktan sonra ne yapılacağı önbellekteki gibi bir değiştirme politikasıyla belirlenir.
- Erişim hakları (access rights): hoca bir sesli iletişim programı ile bir oyunun aynı anda çalıştığını örnek verir. Sanal uzayda iki programın adres aralıkları ayrıdır (örneğin 32 bitlik bir sanal adres uzayında), ama gerçekte daha küçük (örneğin 16 bitlik) bir fiziksel uzay vardır. Direct mapped önbellekteki gibi, iki programın bilgisi dönüşüm sonucu aynı fiziksel yere yazılmak istenebilir. Bu yüzden farklı süreçler arasında bellek paylaşımına dair bilgi, yani erişim hakları gerekir: erişim hakkı varsa yazabilir, yoksa yazamaz ya da okuyamaz. Önbellekte böyle bir koruma yoktu; önbellekteki bilgi silinse bile RAM'de karşılığı vardı.

### 2.4 Parçalanma

Bellekte işletim sisteminin, A kullanıcısının ve B kullanıcısının işlemleri için ayrılmış alanlar vardır. Yerleşim muntazam olmadığında aralarda küçük boşluklar kalır. Yeni bir program belirli bir kesintisiz adres aralığı istediği için bu "ölü bölgelere" sığmaz; ama boşluklar birleştirilirse daha büyük bir alan elde edilir. Hoca bu sorunun parçalanma (fragmentation) olduğunu, birleştirme işlemiyle (birleştirme / defragmentation) diskteki ölü bölgelerin kurtarılabildiğini söyler. Çoğu zaman bunu işletim sistemi düzgün yönetmeye çalışır.

## 3. Sanal adresten fiziksel adrese dönüşüm

### 3.1 Genel resim

Program kendi sanal adres uzayında çalışır; komut getirme, load ve store işlemleri sanal adres üretir. Donanım eşlemesi (HW mapping) bu adresi fiziksel adrese çevirir ve fiziksel bellekte (önbellekler dahil) erişim yapılır (ekrandan, 00:35:00). Slayttaki maddeler:

- Her program kendi sanal adres uzayında, sanki tek başına çalışıyormuş gibi çalışır.
- Programlar birbirinden korunur.
- Her birinin bellekte nereye konacağına işletim sistemi karar verir.
- Sanal adresten fiziksel adrese eşlemeyi donanım sağlar.

Hocanın örneğinde 32 bitlik bir sanal adres, adres eşlemesiyle 20 bitlik fiziksel adrese dönüşür. Fiziksel adresin bit sayısı sorularda genelde "sistem mimarisi 20 bit" ya da "adres yolu 20 bit" biçiminde verilir.

**Soru:** Sanal adresin büyüklüğünü nereden bileceğiz? **Cevap:** Soruda mutlaka verilir; senin işin dönüşümü sağlamaktır.

Hoca bütün sanal bellek işlemlerinin işletim sistemince yapıldığının altını çizer: uygulamaların aynı alana üst üste yazmak istemesi gibi durumlarda erişim haklarını denetleyen, bütün yetkiyi elinde tutan yapı işletim sistemidir. Konunun yazılım tarafı işletim sistemleri dersinde daha ayrıntılı görülecektir; bu derste donanım tarafına odaklanılır.

### 3.2 Sayfalama örneği: 1 KB'lık sayfalar

Slaytta şu düzen gösterilir (ekrandan, 00:40:00):

| Fiziksel adres | Fiziksel bellek | Sanal adres | Sanal bellek |
|---|---|---|---|
| 0 | page 0 (1K) | 0 | page 0 (1K) |
| 1024 | page 1 (1K) | 1024 | page 1 (1K) |
| ... | ... | 2048 | page 2 (1K) |
| 7168 | page 7 (1K) | ... | ... |
| | | 31744 | page 31 (1K) |

Ortada "Addr Trans MAP" (adres dönüşüm eşlemesi) kutusu vardır. Slayta göre sayfa hem eşleme birimi, hem de diskten fiziksel belleğe aktarım birimidir.

Sanal tarafta 0'dan 31'e kadar 32 sayfa vardır ve her biri 1 KB'dır; toplam sanal bellek 32 KB'dır. Bu, 32 KB veri kullanan bir uygulama gibi düşünülebilir. Fiziksel tarafta ise RAM'de 8 KB'lık alan, yani 8 sayfa vardır. 32 KB'lık bir uygulama 8 KB'lık bir uzayda çalıştırılmaya çalışılmaktadır.

Adres bölme adım adım:

- Sayfa 0, 0-1023; sayfa 1, 1024-2047; sayfa 2, 2048'den başlar. 1 KB $= 2^{10}$ byte olduğundan sayfa içindeki konumu göstermek için $\log_2 2^{10} = 10$ bit gerekir. Buna ofset (offset) denir: sayfanın içinde nerede olduğumuzu söyler.
- Sayfa sayısı $32 = 2^5$ olduğundan hangi sayfa olduğunu göstermek için 5 bit gerekir. Buna sanal sayfa numarası (Virtual Page Number, VPN) denir. Sayfa 0 için VPN 00000, sayfa 31 için 11111'dir.
- Sanal adres $5 + 10 = 15$ bittir.

> **Ders sonrası not:** Hoca 15 biti "maksimum adres 31744" üzerinden de bulabileceğimizi söyledi. 31744 son sayfanın (sayfa 31) başlangıç adresidir ($31 \times 1024$); en büyük sanal adres $32767 = 2^{15} - 1$'dir. Bit sayısı $2^{15} = 32768$ adres olmasından gelir.

Sonra hoca şunu sorar: bir sayfayı fiziksel belleğe taşıdığımızda sayfanın içindeki verilerin sırası değişir mi? Değişmez, çünkü sayfa bir blok olarak getirilip konur. Bu yüzden ofset kısmı sanal ve fiziksel adreste aynıdır ve fiziksel adreste de 10 bittir. Değişen kısım sayfa numarasıdır: fiziksel tarafta 8 sayfa olduğu için $\log_2 8 = 3$ bit gerekir. Buna fiziksel sayfa numarası (Physical Page Number, PPN) denir. Fiziksel adres $3 + 10 = 13$ bittir. Yani 15 bitlik sanal adres 13 bitlik fiziksel adrese dönüştürülür.

```text
Sanal adres (15 bit):    | VPN (5 bit) | ofset (10 bit) |
                                |              | (aynen kopyalanır)
                          [ dönüşüm ]          |
                                v              v
Fiziksel adres (13 bit): | PPN (3 bit) | ofset (10 bit) |
```

### 3.3 Sayfaların yerleşmesi

Başlangıçta fiziksel bellek boştur. Önbellekteki gibi, sağ taraftan (sanal bellekten) istenen sayfa boş olan bir yere konur. Program çalıştıkça yeni sayfalara ihtiyaç duyulur, bunlar da boşluklara yerleştirilir. Fiziksel bellek tamamen dolunca bir değiştirme politikası gerekir: FIFO kullanılıyorsa ilk getirilen sayfanın yerine yazılır; LRU kullanılıyorsa uzun süredir kullanılmayan sayfa çıkarılıp yerine yeni sayfa konur.

## 4. Sayfa tablosu

### 4.1 Eşlemeyi tutmak

Direct mapped önbellekte bir bilginin nereye gideceği belliydi; fully associative'de belli değildi. Sanal bellek de fully associative mantığına benzer, bu yüzden hangi sayfanın nereye konduğunu bir tabloda tutmak gerekir. Bu tabloya sayfa tablosu (page table) denir. En basit hâliyle iki sütunu vardır: VPN ve buna karşılık gelen PPN (ekrandan, 00:50:00).

Örnek: başta fiziksel bellek boştur. Program, VPN'i 00001 olan sayfayı istemiştir; sayfa getirilip fiziksel sayfa 000'a yüklenir. Sayfa tablosuna "00001 → 000" yazılır. Sonra biri yine aynı sayfaya erişmek istediğinde tablodan bilginin nerede olduğu görülür. Benzer şekilde son sayfa (VPN 11111) fiziksel sayfa 001'e konursa tabloya "11111 → 001" yazılır. Sayfa tablosu, neyin nereye taşındığının bir özet listesidir.

> **Ders sonrası not:** Hoca bu örnekte son sayfadan "32 numaralı" diye söz etti; sayfalar 0'dan 31'e numaralandığı için 11111 sayfa 31'dir.

Eşleme yapılırken fiziksel ofset ile sanal ofset aynı bilgiyi gösterir; yalnız VPN yerine PPN yazılır.

### 4.2 Sayfa tablosunun donanım görünümü

Verilen 15 bitlik bir sanal adres parçalanır. Üst 5 bit VPN'dir ve sayfa tablosunda satır indisi olarak kullanılır. Örneğin VPN 00000 ise tablonun 0. satırına gidilir. Satırda şunlar vardır:

- Geçerlilik (valid) biti: satırdaki bilgi gerçekten bilinçli olarak yüklenmiş, rastgele olmayan bir bilgi mi? Önbellekteki valid biti gibi; geçerliyse 1'dir.
- Erişim hakları: bu uygulamanın buraya erişim izni var mı; okuma için mi, yazma için mi, hiç mi yok?
- Fiziksel sayfa adresi (Physical Page Address, PPA) ya da fiziksel sayfa numarası (PPN).

Satır geçerli ve erişim izni varsa tablodan gelen 3 bitlik PPN ile sanal adresten gelen 10 bitlik ofset yan yana konur ve 13 bitlik fiziksel adres elde edilir. Şekildeki toplama işareti yanıltıcıdır: bu bir toplama değil, iki bit dizisinin birleştirilmesidir.

Sayfa tablosu da fiziksel bellekte (RAM'de) depolanır; tabloya ulaşmak için diske gidilmesi çok büyük bir sorun olurdu. Dolayısıyla sayfa tablosu fiziksel bellekte mecburen yer kaplar. Sayfa tablosu CPU'nun tek başına ilgilendiği bir şey değildir; doğrudan işletim sisteminin kurguladığı ve güncellediği bir yapıdır.

Slayttaki tanım (ekrandan, 00:55:00): sayfa tablosu, sanal adreslerin fiziksel konumlara eşlemesini içeren bir işletim sistemi yapısıdır; bu veriyi tutmanın birkaç yolu vardır ve hepsi işletim sistemine bağlıdır. İşletim sisteminde çalışan her sürecin kendi sayfa tablosu vardır. Bir sürecin "durumu" PC, bütün yazmaçlar ve sayfa tablosudur. İşletim sistemi, sayfa tablosu taban yazmacının (Page Table Base Register) içeriğini değiştirerek sayfa tablosunu değiştirir.

### 4.3 Erişim hakları

Hoca erişim haklarının yaklaşık 2 bitlik bir bilgi olduğunu söyler ve "atıyorum" diyerek bir kodlama örneği verir:

| Kod | Anlam |
|---|---|
| 00 | yalnız okuma (read only) |
| 01 | okuma ve yazma (read/write) |
| 10 | çalıştırılabilir (executable) |

Buna göre sayfaya yazılabilir, değiştirilebilir ya da yalnız okunabilir.

### 4.4 Matematiksel çerçeve ve sayfa hatası

Genel kurgu şudur: $n$ bitlik bir sanal adres uzayı (örnekte 15 bit) ve $m$ bitlik bir fiziksel adres uzayı (örnekte 13 bit) vardır. Sanal adresin bit sayısı fiziksel adresin bit sayısından fazla olmalıdır. Sanal uzaydan fiziksel uzaya bir eşleme fonksiyonu tanımlanır; bu fonksiyon sayfa tablosunda tutulur.

$A$ bir sanal adres olsun. Adres dönüşüm mekanizmasında (sayfa tablosunda) bu bilgi aranır:

- Varsa fiziksel adres hesaplanır ve ana bellekten bilgiye erişilir.
- Yoksa, tıpkı önbellekteki miss gibi, işletim sistemi bir sayfa hatası (page fault) üretir. Bu bir hatadan çok bir istisna (exception) gibi düşünülmelidir. İşletim sistemi sayfanın bellekte olmadığını anlar, sayfayı diskten RAM'e getirir; veri oradan önbelleklere doğru yolculuğuna devam eder.

Hoca bölümü tekrar özetler: işletim sistemi işlemciye 15 bitlik bir sanal adrese ulaşmasını söyler; gerçek karşılığı sayfa tablosu yardımıyla bulunur. Bulunursa ana bellekten çekilir; bulunamazsa page fault oluşur ve sayfa diskten belleğe getirilir.

## 5. Önbellek ile sanal belleğin karşılaştırılması

Slayttaki "iki hiyerarşi seviyesinin karşılaştırılması" tablosu derste adım adım doldurulur (ekrandan, 01:00:00):

| Önbellek | Sanal bellek |
|---|---|
| Blok ya da satır (line) | Sayfa (page) |
| Miss | Page fault |
| Iskalayınca RAM'den getirilir | Iskalayınca diskten getirilir |
| Blok küçüktür | Sayfa çok daha büyüktür |
| Direct mapped, set associative ya da fully associative | Aksi söylenmedikçe fully associative |
| Write-through ya da write-back | Write-back |

Sanal bellekte direct mapped kullanılmaz, çünkü direct mapped bazı yerlerin verimsiz kullanılmasına yol açar. Değiştirmede uzun süredir kullanılmayan sayfaların yerine yeni sayfa getirilir, sık kullanılanlar tutulmaya çalışılır, çünkü gelecekte de onların kullanılması beklenir. Disk erişimi çok yavaş olduğu için sanal bellekte kesinlikle write-back kullanılır.

## 6. TLB (Translation Lookaside Buffer)

### 6.1 Neden gerekli?

Aradan sonra hoca TLB'yi anlatır ve ilk başta anlaşılmasının biraz zor göründüğünü, soru çözdükçe ne işe yaradığının daha iyi görüleceğini söyler. Az önceki dönüşümde eşlemeler sayfa tablosunda tutuluyordu. TLB bir önbellek yapısıdır.

TLB yokken iş şöyle yürür: sanal adres ofset ve VPN olarak ikiye ayrılır, VPN ile sayfa tablosuna gelinir. Valid biti, (yazma durumları için) dirty biti, erişim hakları ve fiziksel sayfa adresi okunur; böylece sayfanın RAM'de nerede olduğu bulunur. Satır geçerli değilse page fault oluşur, bilgi diskten getirilir ve valid biti 1 yapılır.

Sorun şudur: sayfa tablosu çok büyüktür. Depolanması yer ister, erişimi de yavaştır. Bu yüzden sayfa tablosu yerinde kalır, önüne bir TLB önbelleği konur: önce TLB'ye hızlıca bakılır; orada varsa hemen kullanılır, yoksa sayfa tablosuna bakılır.

### 6.2 Akış

Sanal adres verilir, ofset ve VPN olarak ayrılır, ilk olarak TLB'ye bakılır. TLB'deki bilgiler sayfa tablosundakilere çok benzer; ama TLB bir önbellek olduğu için bir etiket (tag) alanı olması gerekir.

- TLB'de bulunursa fiziksel sayfanın nerede olduğu bilinir; RAM'den doğrudan bilgi çekilebilir.
- TLB'de yoksa TLB miss olur. TLB çok küçük bir birimdir; sayfa tablosuna bakılır, büyük olasılıkla orada vardır.
- Sayfa tablosunda da yoksa iki kez bulunamamış olur: önce TLB miss, sonra page fault. Bu durumda bilgi disk deposundan getirilir.

Amaç, bir sanal bellek adres referansı oluştuğunda doğrudan sayfa tablosuna bakmak yerine önce bir önbelleğe bakmaktır.

Kitaptaki şekil (ekrandan, 01:15:00; Patterson ve Hennessy, Şekil 5.29): TLB, sayfa tablosunun yalnız fiziksel sayfalara eşlenen girdileri için bir önbellek gibi davranır. TLB'de valid, dirty, ref bitleri, etiket ve fiziksel sayfa adresi bulunur; sayfa tablosunda valid, dirty, ref bitleri ve "fiziksel sayfa ya da disk adresi" bulunur. Valid biti 0 olan sayfa tablosu satırları disk deposuna işaret eder. Şeklin açıklamasına göre sayfa tablosunda her sanal sayfa için bir girdi bulunduğundan etikete gerek yoktur; yani TLB'den farklı olarak sayfa tablosu bir önbellek değildir.

Kitaptaki akış şemasında (hoca kitabın sayfa 455 civarını açar): sanal adresle TLB'ye erişilir. TLB miss ise sayfa tablosuna, orada da yoksa page fault ile diske gidilir. Hit ise fiziksel adres alınır ve işlemin yazma mı okuma mı olduğu sorulur; yazma ise yazma hakkı, okuma ise okuma hakkı kontrol edilerek devam edilir. Hoca şemada TLB miss sonrasındaki adımların ayrıca yazılması gerektiğini belirtir.

Ref biti hakkında hoca tam hatırlamadığını ve sorularda yer almadığını söyleyerek geçer.

> **Ek bilgi (derste anlatılmadı):** Ref (reference / use) biti, sayfaya son zamanlarda erişilip erişilmediğini gösterir. Sayfaya erişildiğinde donanım bu biti 1 yapar, işletim sistemi de belirli aralıklarla sıfırlar. Böylece gerçek LRU'nun maliyetli takibi yerine, hangi sayfaların yakın zamanda kullanılmadığı yaklaşık olarak bulunur.

Slayttaki "TLB ile dönüşüm" şeması (ekrandan, 01:20:00): CPU sanal adresi (VA) TLB'ye sorar (TLB lookup). Hit ise fiziksel adres (PA) önbelleğe gider; TLB miss ise "translation" (sayfa tablosu üzerinden dönüşüm) yapılır. Önbellekte miss olursa ana belleğe gidilir, veri CPU'ya döner. Şemanın altında süreler $\tfrac{1}{2}t$ (TLB), $t$ (önbellek) ve $20t$ (ana bellek) olarak yazılıdır. Slayta göre TLB de diğer önbellekler gibi fully associative, set associative ya da direct mapped düzenlenebilir. TLB'ler genelde küçüktür; üst düzey makinelerde bile tipik olarak 128-256 girdiyi geçmez, bu da fully associative aramaya imkân verir. Orta sınıf makinelerin çoğu küçük n-yollu set associative düzen kullanır.

### 6.3 TLB örneği

Slayttaki Example-2 (ekrandan, 01:25:00): küçük bir TLB'de VPN 20 bit, PPN 12 bit, sayfa ofseti 12 bittir.

Önce verilen bilgiler şekle dökülür. Sanal adres VPN ve ofsetin birleşimidir: en düşük anlamlı 12 bit ofset, kalan 20 bit VPN; toplam 32 bit, yani $2^{32}$'lik bir adres uzayı. Fiziksel adreste ofset yine 12 bit, PPN 12 bit; toplam 24 bit, yani adres yolu 24 bittir. Hoca bilgileri şekil üzerinde yazmayı önerir.

| Valid | Dirty | Etiket (VPN) | Veri (PPN) |
|---|---|---|---|
| 1 | 1 | 01AF4 | FFF |
| 0 | 0 | 0E45F | E03 |
| 0 | 0 | 012FF | 2F0 |
| 1 | 0 | 01A37 | 788 |
| 1 | 0 | 02BB4 | 45C |
| 0 | 1 | 03CA0 | 657 |

Adresler 8 onaltılık hanelidir; her hane 4 bit olduğundan $8 \times 4 = 32$ bit eder. 12 bitlik ofset 3 haneye denk gelir ($3 \times 4 = 12$).

- (a) 02BB4A65: son üç hane A65 ofset, kalan 02BB4 VPN'dir. TLB'nin etiket sütununda satır satır aranır; 02BB4 bulunur ve valid biti 1'dir. Karşılık gelen PPN 45C'dir. Ofset aynen alınır, VPN yerine PPN yazılır: fiziksel adres 45CA65. Önbellekte aranan bilgi bulunduğu için TLB hit olur.
- (b) 0E45FB32: ofset B32, VPN 0E45F. TLB'de bu etiket vardır ama valid biti 0'dır; TLB miss olur.
- (c) 0D34E9DC: ofset 9DC, VPN 0D34E. TLB'de yoktur; TLB miss.
- (d) 03CA0777: ofset 777, VPN 03CA0. Etiket vardır ama valid değildir; TLB miss.

Miss durumunda ne yapılır diye soran hocaya göre: TLB'de bulunamadıysa sayfa tablosuna bakılır; orada varsa kullanılır, yoksa page fault oluşur ve sayfa diskten getirilir.

**Soru:** Dirty biti tam olarak ne işe yarıyordu? **Cevap:** Önbellekteki mantığın aynısıdır. Disk alanından getirilmiş bir sayfada bir değer değiştirildiğinde normalde diskteki karşılığının da değiştirilmesi gerekir. Aynı anda yazmaya write-through denir, ama her değişiklikte diske de yazmak işleri uzatır. Bunun yerine sayfa değiştirildiğinde dirty biti 1 yapılır; sayfa yerinden çıkarılacağı zaman diske yazılır. Belki sık kullanılan bir sayfadır; diske en son yazılır ve sürekli yazmaya gerek kalmaz.

**Soru:** Bu, geçerliliği etkileyen bir durum mu; ilk satırda ikisi de 1, sorun olur mu? **Cevap:** Hayır. Bilgisayar ilk açıldığında önbellekte rastgele, önceki yazmalardan kalmış değerler olabilir; bilinçli yüklenmiş değillerdir, bu yüzden valid biti 0'dır. Valid biti 0 olan bir satırdaki dirty biti de öncekinden kalmıştır. Valid 1 ve dirty 1 ise, sayfa bir kez getirilmiş ve sonra değiştirilmiş demektir.

## 7. Sayfa değiştirme politikaları

### 7.1 FIFO

Önbellek direct mapped ise hangi satıra yazılacağı belliydi. Fully associative ise rastgele, FIFO ya da LRU gibi kurallar gerekiyordu; boşluk varsa önce boşluklar dolduruluyordu. Aynı kurallar sayfalar için de geçerlidir.

Slayttaki örnek (ekrandan, 01:35:00): üç sayfalık (çerçeveli) bir bellek sistemi, başta hepsi boş; başvuru dizisi A B C A B D A D B C B. Her harf diskten getirilecek farklı bir bilgiyi gösterir. Başta bellek boş olduğu için sayfalar sırayla yazılır; bu aşamada hangi politika olursa olsun fark etmez.

| Başvuru | A | B | C | A | B | D | A | D | B | C | B |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Çerçeve 1 | A | A | A | A | A | D | D | D | D | C | C |
| Çerçeve 2 | | B | B | B | B | B | A | A | A | A | A |
| Çerçeve 3 | | | C | C | C | C | C | C | B | B | B |
| Sonuç | PF | PF | PF | hit | hit | PF | PF | hit | PF | PF | hit |

- A, B, C: bellek boş olduğu için üçü de page fault (PF) verir.
- A ve B: bellekte vardır, hit.
- D: yoktur, page fault. İlk giren A olduğu için D, A'nın yerine (çerçeve 1) yazılır. Bellekte D, B, C vardır.
- A: yoktur, page fault. Sıradaki en eski B'dir; A çerçeve 2'ye yazılır.
- D: vardır, hit.

Bu şekilde ilerletildiğinde yerleşim ilk girenden itibaren sırayla döner. Sonuç: 7 page fault, yani 7 kez diske gidilmiştir.

### 7.2 LRU

Aynı dizi LRU (least recently used, en uzun süredir kullanılmayan) ile:

| Başvuru | A | B | C | A | B | D | A | D | B | C | B |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Çerçeve 1 | A | A | A | A | A | A | A | A | A | C | C |
| Çerçeve 2 | | B | B | B | B | B | B | B | B | B | B |
| Çerçeve 3 | | | C | C | C | D | D | D | D | D | D |
| Sonuç | PF | PF | PF | hit | hit | PF | hit | hit | hit | PF | hit |

- İlk üç adım FIFO ile aynıdır.
- D gelince bakılır: A ve B yakın zamanda yeniden kullanılmıştır, C ise en baştan beri kullanılmamıştır. D, C'nin yerine (çerçeve 3) yazılır.
- A, D, B: hepsi hit.
- C gelince son erişim sırası A, D, B'dir; en uzun süredir kullanılmayan A'dır. C, A'nın yerine yazılır.
- B: hit.

Toplam 5 page fault; FIFO'dan daha verimlidir.

### 7.3 Optimal

Optimal politika geleceğe bakarak karar verir: D yerleştirilirken sonraki başvurulara bakılır, en geç kullanılacak olan C'dir, D onun yerine yazılır. Algoritmik olarak ağır olduğu için çoğunlukla kullanılmaz; hoca bu yöntemi baştan sona simüle etmez. Gerçek sistemlerde çoğunlukla LRU kullanılır, çünkü verimliliği açıkça görülür.

Slayttaki "akılda tutulacaklar" (ekrandan, 01:40:00): yerellik ilkesi her seviyede tekrar uygulanır; bellek-disk yönetimi bir önbellek gibi ele alınır; koruma başta bir ek özellik iken artık kritiktir; önbellekteki etiket/veri yerine eşlemeler için sayfa tablosu kullanılır. Sanal bellek, süreçler arasında korumalı bellek paylaşımını daha az diske takas ve daha az parçalanmayla sağlar.

## 8. Soru çözümleri

### 8.1 2017 final sorusu: sanal bellek, TLB ve önbellek

Soru hem önbellek hem sanal bellek bilgisi ister. Verilenler beyaz tahtaya not edilir (ekrandan, 01:50:00):

- Sayfa boyutu 1 KB
- Veri yolu 32 bit
- Sanal adres 20 bit
- Fiziksel adres 18 bit

Şekilde CPU'dan çıkan sanal adres VPN ve VPO (sanal sayfa ofseti) olarak ayrılır. VPN, TLB'ye (fully associative, her blok için bir girdi, toplam 16 girdi) etiket olarak gider; TLB miss olursa sayfa tablosuna gidilir. TLB ya da sayfa tablosundan gelen PPN ile PPO (fiziksel sayfa ofseti) fiziksel adresi oluşturur. Fiziksel adres L1 önbellekte (8 yollu set associative, blok başına 8 word, toplam 512 word) CT (etiket), CI (indeks), CWO (word ofseti) ve CBO (byte ofseti) olarak ayrılır; L1 miss olursa L2 ve ana belleğe gidilir.

> **Hocanın vurgusu:** "32 bitlik mimari" dendiğinde hem veri yolu hem adres yolu 32 bit olur; ama bu soru öyle değildir. Veri yolu 32 bit, fiziksel adres 18 bittir. Sorularda veri yolu ile adres yolu genelde farklı verilir.

Sanal adres tarafı:

- Ofset: sayfa 1 KB, adresler 0-1023; $\log_2 2^{10} = 10$ bit. Bu, VPO alanına yazılır.
- VPN: $20 - 10 = 10$ bit.
- TLB etiketi: şekilde etiket parantez içinde VPN olarak verilmiştir. Fully associative olduğu için etiket VPN'in tamamıdır: 10 bit.
- Fiziksel adreste ofset aynıdır, yeniden hesaplanmaz: 10 bit. Fiziksel adres 18 bit olduğuna göre PPN $18 - 10 = 8$ bittir. Yani TLB'ye 10 bitlik VPN sorulur, karşılığında 8 bitlik PPN alınır. TLB'den ve sayfa tablosundan çıkan PPN hattı 8 bit, PPO 10 bittir.
- Sayfa tablosu satır sayısı: $2^{10}$; indisler 0'dan $2^{10} - 1$'e kadar gider.

> **Ders sonrası not:** Hoca sayfa tablosunun $2^{10}$ satırlı olmasını "sayfa 1 KB olduğu için" diye açıkladı. Satır sayısı VPN'in bit sayısından gelir: her sanal sayfa için bir satır vardır, VPN 10 bit olduğu için $2^{10}$ satır olur. Bu soruda sayfa boyutu da $2^{10}$ byte olduğu için sayılar rastlantısal olarak aynı çıkmıştır.

Önbellek tarafı (ekrandan, 02:00:00):

8 yollu set associative, sekiz direct mapped önbelleğin yan yana konması gibi düşünülür; iki yollu iki direct mapped'in yan yana konmasıdır. Her blok 8 word'tür (0. word, 1. word, ..., 7. word). Soru toplam kapasiteyi doğrudan 512 word olarak verdiği için byte hesabına girmeye gerek kalmaz.

- Bir kümede (satırda) $8 \text{ yol} \times 8 \text{ word} = 64$ word vardır.
- Küme (satır) sayısı: $512 / 64 = 8$; indeks $\log_2 8 = 3$ bit.
- Word ofseti: blokta 8 word olduğundan $\log_2 8 = 3$ bit.
- Byte ofseti: veri yolu 32 bit olduğundan bir word 4 byte'tır; $\log_2 4 = 2$ bit.
- Etiket: $18 - (3 + 3 + 2) = 10$ bit.

Özet bölümlendirme (ekrandan, 02:05:00):

```text
Sanal adres (20 bit):    | VPN 10 | ofset 10 |
Fiziksel adres (18 bit): | PPN 8  | ofset 10 |
Önbellek (18 bit):       | etiket 10 | indeks 3 | word ofseti 3 | byte ofseti 2 |
```

Veri yolundan 32 bitlik veri aktarılır. Hoca bu tür soruların belirli bir mantıkla, bir bulmaca çözer gibi ilerlediğini söyler.

Sorunun ikinci kısmında bir sayfa tablosu (VPN, PPN, valid) ve onun altında çok daha küçük bir TLB verilmiştir. Verilen sanal adresler için tablolar doldurulur (ekrandan, 02:05:00 ve 02:10:00).

Sanal adres 0x04AA4:

- 5 onaltılık hane, $5 \times 4 = 20$ bit; sanal adres uzunluğuyla tutarlıdır.
- İkilik açılım: 0000 0100 1010 1010 0100. Sağdan 10 bit sayılarak bölünür.
- Sağdaki 10 bit 10 1010 0100, yani ofset (VPO) 0x2A4.
- Soldaki 10 bit 0000 0100 10, dörtlü gruplanınca 00 0001 0010, yani VPN 0x012.
- TLB etiketi VPN ile aynıdır: 0x012.
- TLB'de 0x012 aranır; bulunur ve valid'dir. Karşılık gelen PPN 0xA1'dir. TLB hit; sayfa tablosuna bakmaya gerek kalmadığı için page fault yok.
- Fiziksel adres PPN ile ofsetin birleştirilmesidir: 1010 0001 ‖ 10 1010 0100 = 10 1000 0110 1010 0100 = 0x286A4.

Fiziksel adres bulunduktan sonra bu adres önbellek bölümlendirmesine göre ayrıştırılır ve önbellekte aranır; o kısım bu soruda uygulanmaz.

Sanal adres 0x078E6:

- İkilik açılım: 0000 0111 1000 1110 0110.
- Sağdaki 10 bit 00 1110 0110, yani ofset 0x0E6.
- Soldaki 10 bit 0000 0111 10, yani VPN 0x01E; TLB etiketi de 0x01E.
- TLB'de 0x01E vardır, ama valid biti 0'dır; veri alınmaz. TLB miss.
- Sayfa tablosunda 0x01E aranır; bulunur ve valid'dir, PPN 0x57. Page fault yok.
- Fiziksel adres: 0101 0111 ‖ 00 1110 0110 = 01 0101 1100 1110 0110 = 0x15CE6.

Hoca anlatırken bir an ofset ile VPN'i karıştırır; bir öğrencinin uyarısıyla düzeltir. Ayrıca TLB'de ve sayfa tablosunda bulunamasaydı TLB miss ve page fault yazılacağını, ama sorunun bu adresin sayfa tablosundan bulunacağı varsayılarak hazırlandığını söyler.

Sorunun (c) kısmı, boş bir önbellekle başlayıp üç sanal adrese sırayla erişildiğinde önbelleğin son hâlini ister. Hoca sorunun kâğıdındaki önbellek içeriği tablosunun başlıklarının beklentisine uymadığını, bir hata olabileceğini söyleyerek bu kısmı geçer.

### 8.2 Direct mapped önbellekte adres bölme ve hit/miss izleme

Geçen yıllardan bir soru (ekrandan, 02:30:00): 64 KB'lık, 4 word'lük (32 byte) bloklara sahip direct mapped bir önbellek; 32 bitlik adres kullanılıyor. Byte ofseti, word ofseti, indeks ve etiket bitlerinin yeri ve sayısı sorulur. Hoca bunun aslında "adres bölümlendirmesini yapın" demek olduğunu söyler.

- 4 word = 32 byte olduğundan 1 word = 8 byte'tır.

> **Ders sonrası not:** Hoca soruyu okurken bir an "word parantez içinde 32 byte" dedi; 32 byte bloğun boyutudur, word 8 byte'tır. Beyaz tahtada doğrusu (1 word = 8 byte) yazılmıştır.

- Satır sayısı $= \dfrac{64\text{ KB}}{32\text{ B}} = 2\text{ K} = 2^{1} \cdot 2^{10} = 2^{11}$; indeks $\log_2 2^{11} = 11$ bit.
- Word ofseti: satırda 4 word (00, 01, 10, 11), 2 bit.
- Byte ofseti: word 8 byte, $\log_2 8 = 3$ bit.
- Etiket doğrudan hesaplanmaz, toplamdan çıkarılır: $32 - (11 + 2 + 3) = 16$ bit.

Sorunun ikinci kısmı (ekrandan, 02:35:00): onluk tabanda verilen byte adres başvuruları 4, 16, 32, 20, 80, 68, 76, 224, 36, 44, 16, 172, 20, 24, 36, 68; önbellek başta boş. Her başvurunun hit mi miss mi olduğu ve önbelleğin son içeriği istenir.

(a) 4: 32 bitlik adres 0x00000004'tür; en düşük bitleri 0 0100'dür. Byte ofseti 100 (4), word ofseti 00, indeks 0, etiket 0. Önbellek boş olduğu için kesin miss olur. 32 byte'lık bir blok getirilir; 0-31 adres aralığı 0. satıra konur ve valid biti 1 yapılır.

(b) 16: yine 0-31 aralığında, aynı bloktadır; hit. Hoca örneğin değerini burada görür: 4 için getirilen blok 16'yı da içerdiği için ikinci erişim önbellekten karşılanır.

(c) 32: etiket 0, indeks 1. 1. satırın valid biti 0'dır; miss. 32-63 aralığı 1. satıra getirilir.

(d) 20: etiket 0, indeks 0; 0. satırda 0-31 aralığı vardır, hit.

(e) 80: indeks 2; 2. satır boştur, miss. Bloklar 0-31, 32-63 diye 32'şer gittiğine göre getirilen aralık 64-95'tir.

(f) 68: 64-95 aralığında, hit. Artık 0-95 aralığındaki bütün adresler önbellektedir.

Kalan başvurular aynı yolla izlenir. Ekrandaki çözüm tablosu (ekrandan, 02:35:00):

| | Adres | Etiket | İndeks | Word | Byte | Sonuç |
|---|---|---|---|---|---|---|
| a | 4 | 0 | 0 | 00 | 100 | miss |
| b | 16 | 0 | 0 | 10 | 000 | hit |
| c | 32 | 0 | 1 | 00 | 000 | miss |
| d | 20 | 0 | 0 | 10 | 100 | hit |
| e | 80 | 0 | 2 | 10 | 000 | miss |
| f | 68 | 0 | 2 | 00 | 100 | hit |
| g | 76 | 0 | 2 | 01 | 100 | hit |
| h | 224 | 0 | 7 | 00 | 000 | miss |
| i | 36 | 0 | 1 | 00 | 100 | hit |
| j | 44 | 0 | 1 | 01 | 100 | hit |
| k | 16 | 0 | 0 | 10 | 000 | hit |
| l | 172 | 0 | 5 | 01 | 100 | miss |
| m | 20 | 0 | 0 | 10 | 100 | hit |
| n | 24 | 0 | 0 | 11 | 000 | hit |
| o | 36 | 0 | 1 | 00 | 100 | hit |
| p | 68 | 0 | 2 | 00 | 100 | hit |

Ekrandaki ara durum tablolarında başlangıçta bütün satırların valid biti 0, etiket ve adresleri "önemsiz" (x) olarak gösterilir; (a)-(b) sonrası 0. satır 0-31, (c)-(d) sonrası ek olarak 1. satır 32-63, (e)-(g) sonrası ek olarak 2. satır 64-95 dolar (ekrandan, 02:40:00). Hoca, süreç boyunca hit ve miss sayıları tutularak hit oranının ve ortalama erişim süresinin çıkarılabileceğini söyler; bu soru, işlerin arka planda adım adım nasıl yürüdüğünü ve blokların toptan taşındığını görmek için iyi bir örnektir.

### 8.3 2021-2022 sorusu: dört eşleme türünde bölümlendirme

Son soru (ekrandan, 02:45:00): adres yolu 32 bit, veri yolu 64 bit olan bir işlemcide satır boyutu 32 byte, toplam kapasitesi 2 MB olan bir önbellek kullanılmaktadır. Fully associative, direct mapped, 2 yollu ve 4 yollu set associative için fiziksel adresin nasıl bölümlendirileceği ve her bölümün kaç bit olacağı sorulur.

Ortak kısım:

- Bir word 64 bit, yani 8 byte'tır; byte ofseti $\log_2 8 = 3$ bit.
- Satırda $32 / 8 = 4$ word vardır; word ofseti 2 bit.
- Byte ve word ofseti bütün eşleme türlerinde aynıdır, tekrar hesaplanmaz.

(a) Fully associative: hangi satıra eşleneceği belli değildir (FIFO, LRU gibi politikalarla yerleştirilir); indeks yoktur. Etiket $32 - (2 + 3) = 27$ bit.

(b) Direct mapped: satır sayısı $\dfrac{2\text{ MB}}{32\text{ B}} = \dfrac{2^{21}}{2^{5}} = 2^{16}$; indeks 16 bit. Etiket $32 - (16 + 2 + 3) = 11$ bit (ekrandan, 02:50:00).

(c) 2 yollu set associative: iki direct mapped önbellek yan yana konmuş gibidir; bir satır $2 \times 32 = 64$ byte yer kaplar. Satır sayısı $\dfrac{2\text{ MB}}{64\text{ B}} = 2^{15}$; indeks 15 bit, etiket $32 - (15 + 2 + 3) = 12$ bit.

(d) 4 yollu set associative: dört direct mapped yan yana; bir satır $4 \times 32 = 128$ byte. Satır sayısı $2^{14}$; indeks 14 bit. Etiket hesapla $32 - (14 + 2 + 3) = 13$ bit (ara adım eklendi).

| Eşleme | Etiket | İndeks | Word ofseti | Byte ofseti |
|---|---|---|---|---|
| Fully associative | 27 | 0 | 2 | 3 |
| Direct mapped | 11 | 16 | 2 | 3 |
| 2 yollu | 12 | 15 | 2 | 3 |
| 4 yollu | 13 | 14 | 2 | 3 |

Yol sayısı iki katına çıktıkça indeks 1 bit azalır, etiket 1 bit artar.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:24:19)

RAM'i 2 GB olan bir bilgisayarda, birlikte çalıştırılması gereken 2-3 programın toplam bellek ihtiyacı 3 GB ise bu programlar çalıştırılabilir mi?

> **Çözüm:** Evet. Sanal bellek sayesinde o anda gereken sayfalar diskten RAM'e getirilir, gerekmeyenler çıkarılır. Bedeli, disk ile RAM arasındaki sayfa trafiği yüzünden yavaşlamadır.

### Soru 2 (ekrandan, 01:25:00)

Küçük bir TLB'de VPN 20 bit, PPN 12 bit, sayfa ofseti 12 bittir. TLB girdileri (Valid, Dirty, Etiket, PPN): (1, 1, 01AF4, FFF), (0, 0, 0E45F, E03), (0, 0, 012FF, 2F0), (1, 0, 01A37, 788), (1, 0, 02BB4, 45C), (0, 1, 03CA0, 657). Sayfa numarası ve ofset onaltılıktır. Aşağıdaki her sanal adres için hit olup olmadığını, hit ise fiziksel adresi bulunuz: (a) 02BB4A65 (b) 0E45FB32 (c) 0D34E9DC (d) 03CA0777.

> **Çözüm:** Son 3 hane ofset, ilk 5 hane VPN. (a) VPN 02BB4, valid; hit, fiziksel adres 45CA65. (b) VPN 0E45F, valid 0; miss. (c) VPN 0D34E TLB'de yok; miss. (d) VPN 03CA0, valid 0; miss. Miss durumlarında sayfa tablosuna bakılır.

### Soru 3 (ekrandan, 01:35:00)

Üç sayfalık, başta boş bir bellek sisteminde başvuru dizisi A B C A B D A D B C B'dir. FIFO ve LRU politikalarında kaç page fault oluşur?

> **Çözüm:** FIFO: A, B, C, D, A, B, C başvurularında fault; 7 page fault. LRU: A, B, C, D ve sondan ikinci C'de fault; 5 page fault (adım adım tablolar Bölüm 7'de).

### Soru 4 (ekrandan, 01:50:00 – 02:10:00; 2017 final sorusu)

Şekille verilen sanal bellek, TLB, sayfa tablosu ve önbellek yapısı için sayfa boyutu 1 KB, veri yolu 32 bit, sanal adres genişliği 20 bit, fiziksel adres genişliği 18 bittir. TLB fully associative ve 16 girdilidir; L1 önbellek 8 yollu set associative, blok başına 8 word, toplam 512 word'tür.

a) Sistemin adres dönüşümünde oluşan adres parçalarının kaç bit uzunlukta olacağını ve sayfa tablosu satır sayısını bulunuz.

b) Verilen TLB ve sayfa tablosu içeriklerine göre 0x04AA4 ve 0x078E6 sanal adresleri için VPN, VPO, TLBT, TLB hit/miss, page fault, PPN ve fiziksel adresi bulunuz.

c) Boş bir önbellekle başlandığı varsayılarak sırasıyla 0x000F4, 0x004E2 ve 0x008F1 sanal adreslerine erişilirse önbellek içeriğinin son hâli nasıl olur?

> **Çözüm:** a) VPN 10, VPO 10, TLBT 10, PPN 8, PPO 10 bit; sayfa tablosu $2^{10}$ satır. Önbellek: etiket 10, indeks 3, word ofseti 3, byte ofseti 2 bit; veri yolu 32 bit.
>
> b) 0x04AA4: VPN 0x012, VPO 0x2A4, TLBT 0x012, TLB hit, page fault yok, PPN 0xA1, fiziksel adres 0x286A4. 0x078E6: VPN 0x01E, VPO 0x0E6, TLBT 0x01E, TLB miss (girdi var ama geçersiz), page fault yok, PPN 0x57 (sayfa tablosundan), fiziksel adres 0x15CE6.
>
> c) Derste çözülmedi.

<!-- BELİRSİZ: (c) şıkkı için gereken sayfa tablosu ve TLB içeriği karelerde tam okunmuyor; çözüm yazılmadı. -->

### Soru 5 (ekrandan, 02:30:00 – 02:40:00)

64 KB'lık, 4 word'lük (32 byte) bloklara sahip direct mapped bir önbellekte 32 bitlik adres kullanılmaktadır. a) Byte ofseti, b) word ofseti, c) indeks, d) etiket bitlerinin yerini ve sayısını bulunuz. B) Onluk tabanda verilen 4, 16, 32, 20, 80, 68, 76, 224, 36, 44, 16, 172, 20, 24, 36, 68 byte adres başvurularını, önbelleğin başta boş olduğunu varsayarak hit ya da miss olarak işaretleyiniz ve önbelleğin son içeriğini gösteriniz.

> **Çözüm:** Byte ofseti 3 bit (bit 2-0), word ofseti 2 bit (bit 4-3), indeks 11 bit (bit 15-5), etiket 16 bit (bit 31-16). Başvurular: 4 miss, 16 hit, 32 miss, 20 hit, 80 miss, 68 hit, 76 hit, 224 miss, 36 hit, 44 hit, 16 hit, 172 miss, 20 hit, 24 hit, 36 hit, 68 hit (Bölüm 8.2'deki tablo). Son durumda geçerli satırlar: 0 (adres 0-31), 1 (32-63), 2 (64-95), 5 (160-191), 7 (224-255); diğer satırlar geçersiz.

> **Çözüm (derste verilmedi):** 16 başvuruda 11 hit, 5 miss vardır; hit oranı $11/16 = 0{,}6875$.

### Soru 6 (ekrandan, 02:45:00; 2021-2022 sorusu)

Adres yolu 32 bit, veri yolu 64 bit olan bir işlemci için satır boyutu 32 byte ve toplam kapasitesi 2 MB olan bir önbellek kullanılmaktadır. a) fully associative, b) direct mapped, c) 2 yollu set associative, d) 4 yollu set associative için fiziksel adresin nasıl bölümlendirileceğini ve her bölüm için kaç bit kullanılacağını bulunuz.

> **Çözüm:** Byte ofseti 3, word ofseti 2 bit (hepsinde). a) etiket 27, indeks yok. b) indeks 16, etiket 11. c) indeks 15, etiket 12. d) indeks 14, etiket 13.

## Dersin Toparlaması

Bu derste bellek hiyerarşisinin en alt basamağı olan sanal bellek işlendi. Sanal bellek, önbellek fikrinin RAM ile disk arasına uygulanmasıdır: taşıma birimi sayfadır, ıskalama page fault olarak adlandırılır, yerleşim fully associative, yazma ise write-back'tir. Sanal adres VPN ve ofsete ayrılır; ofset aynen kalır, VPN sayfa tablosu yardımıyla PPN'e çevrilir ve fiziksel adres PPN ile ofsetin birleştirilmesiyle oluşur. Sayfa tablosu büyük ve yavaş olduğu için önüne TLB adlı küçük bir önbellek konur; sıra TLB, sayfa tablosu, disk şeklindedir. Bellek dolunca hangi sayfanın çıkarılacağını FIFO, LRU ya da optimal gibi politikalar belirler; örnekte LRU, FIFO'dan daha az page fault verdi.

İkinci yarıda geçmiş sınav sorularıyla sanal bellek dönüşümü ve önbellek adres bölümlendirmesi pekiştirildi. Bu soruların ortak noktası, byte ve word ofsetini veri yolu ile blok boyutundan, indeksi küme sayısından, etiketi ise toplam adres uzunluğundan çıkararak bulmaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
