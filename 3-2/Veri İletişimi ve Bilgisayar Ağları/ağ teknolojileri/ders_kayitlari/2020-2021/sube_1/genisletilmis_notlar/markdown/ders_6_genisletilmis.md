# Ders 6 Genişletilmiş Notu: IPv4 Başlığı, IP Adresleme, NAT ve IPv6

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İnternetin Ağ Katmanı Topolojisi
- 2. IP'nin Ortaya Çıkışı ve Sürümleri
- 3. IPv4 Başlığı
- 4. Bayt Sırası (Endianness)
- 5. IPv4 Başlığının Devamı: Parçalama, TTL, Protocol, Checksum, Adresler, Opsiyonlar
- 6. Sınıflı Adresleme (Classful Addressing)
- 7. Önekler (Prefix) ve Alt Ağ Maskesi
- 8. Alt Ağlar (Subnetting)
- 9. Toplama (Aggregation) ve En Uzun Önek Eşleşmesi
- 10. NAT ve PAT
- 11. Özel Adres Blokları
- 12. IPv6
- Örnek Sorular

## 1. İnternetin Ağ Katmanı Topolojisi

Ders, "Network Layer in the Internet (3)" slaytıyla başlar. Slaytın ana cümlesi şudur: internet, IP protokolüyle bir arada tutulan, birbirine bağlı çok sayıda ağın topluluğudur (ekrandan, 00:10:00).

Slayttaki çizimde şu parçalar vardır:

- Bir ABD omurgası (A U.S. backbone) ve bir Avrupa omurgası (A European backbone).
- İki omurgayı okyanus üzerinden bağlayan kiralık transatlantik hatlar ve ABD omurgasından Asya'ya giden kiralık hatlar.
- ABD omurgasının altında bir bölgesel ağ (regional network). Onun en altında kablo (cable) üzerinden bağlanmış bir ev ağı (home network).
- Yine ABD omurgasına bağlı bir mobil ağ (mobile network). Bu ağa bir dizüstü bilgisayar WiMAX ile bağlanır.
- Avrupa omurgasının altında bir ulusal ağ (national network). Onun altında bir IP router üzerinden bağlanan ve içinde Ethernet bulunan bir şirket ağı (company network).

Hoca, Türkiye'nin ulusal ağının da benzer şekilde internete bağlı olduğunu, bir ulusal ağın içinde üniversite gibi akademik ağların da, ticari şirket ağlarının da yer alabileceğini söyledi.

### 1.1 Hat kalınlıkları ne anlatır?

Çizimde omurgadaki router'lar arası bağlantılar kalın ve koyu çizilmiştir. Omurgadan uzaklaşıp bölgesel ve ulusal ağlara, oradan ev ve şirket ağlarına inildikçe hatlar incelir ve açık renkli olur. Bunun anlamı şudur: trafik uç noktalarda oluşur, yukarıya, omurgaya doğru taşınır ve omurga üzerinden dünyanın bir noktasından başka bir noktasına gönderilir. Bu bakımdan en yoğun trafiği taşıyan yapı omurgadır.

Bir başka gözlem: omurga, mobil ağ, bölgesel ağ, ulusal ağ ve şirket ağı, hepsinin içinde bir ya da birden fazla router vardır. Bu router'lar birbirine farklı bağlantılarla bağlıdır ve böylece alternatif yollar üzerinden yönlendirme yapılabilir.

### 1.2 Ev ağı ile şirket ağı arasındaki fark

Slaytta şirket ağı üst ağa bir router üzerinden bağlanırken ev ağında bilgisayar doğrudan bağlanmış gösterilmiştir. Hoca burada yaygın bir yanlış kullanımı düzeltti: evde "ADSL router" diye anılan cihaz aslında router'ların sahip olduğu özelliklerin çok küçük bir kısmını taşıyan bir uç bağlantı noktasıdır. Ev ağında routing yapılmaz, çünkü evde birden fazla dış bağlantı ve bunlar arasında paket paslaşması yoktur. Ev ağını indirgediğimizde, bir tarafı dışarıya, topolojiye bakan, diğer tarafı kablolu ya da kablosuz olarak iç ağa bağlanmamızı sağlayan bir erişim noktası (access point) benzeri cihaz kalır.

Ev bağlantısı koptuğunda bir servis sağlayıcıdan diğerine geçmek ya da telefonu erişim noktası yapıp oradan bağlanmak elle yapılır. Şirket ağında ise farklı kampüsler ve bölgeler olabileceği ve kendi içinde alt yönlendirme yapılabileceği için bir router bulunur. Hoca bunun her zaman böyle olmadığını, bazı şirketlerin bağlantısının ev bağlantısından farksız olduğunu da ekledi.

## 2. IP'nin Ortaya Çıkışı ve Sürümleri

### 2.1 DARPA ve ARPANET

İnternetin ortaya çıkışı ABD'de gerçekleşir. 1980'lerde ABD hükümeti, özellikle Savunma Bakanlığı, savaş ya da felaket anında da çalışmaya devam edebilecek bir bilgisayar ağı kurmak için bir proje başlatır. Bu proje DARPA projesi diye bilinir. ARPA, Advanced Research Projects Agency'nin kısaltmasıdır, baştaki D ise savunmayı (defense) gösterir. Projede beş üniversite birlikte çalışır ve bugün bütün dünyada kullandığımız internet protokolünün temeli, ilk prototipi böyle oluşur.

O dönemde ağın adı ARPANET'tir ve önce bu üniversiteler ile belirli devlet kurumları arasında çalışır. Sonra ABD içinde yaygınlaşır: önce eğitim kurumlarına (işin içinde üniversiteler olduğu için), arkasından ticari kurumlara, en son da bireysel kullanıma açılır. Aynı dönemde Avrupa ve Asya da protokolü benimser ve bütün dünyada kullanılmaya başlanır.

### 2.2 Sürüm numaraları

Bugün hâlâ en yaygın internet protokolü IP sürüm 4'tür (IPv4). Hocanın anlattığına göre sürümlerde şöyle bir strateji izlenmiştir: tek numaralı sürümler test ya da geliştirme için ayrılmış, çift numaralı sürümler sahada kullanıma açılmıştır. Kullanımdaki ikinci sürüm IPv6'dır. IPv6 devreye girdiğinde IPv4'ün tamamen devreden çıkması bekleniyordu. IPv6 1990'larda ortaya atıldı, netleşti, hatta kullanıma açıldı. Ama üzerinden otuz yıla yakın zaman geçmesine rağmen IPv4 sürüyor.

Hoca, IPv4'ten IPv6'ya geçiş için 2001, 2005, 2008 ve 2011 gibi birçok hedef tarih konduğunu, Türkiye'de de akademik kurumlardan başlayıp diğer kurumlara yayılacak bir planlama yapıldığını ama geçişin bir türlü sağlanamadığını anlattı. Dünyada da durum benzerdir: büyük servis sağlayıcılar, büyük kurumlar ve şirketler dışarıya bakan bacaklarında, bazen de iç ağlarında IPv6 kullanır, ama IPv4 hâlâ yaygın biçimde kullanılmaktadır.

Hocaya göre 4 ile 6 arasındaki 5 numaralı sürüm, IPv6 yayımlanmadan önce üzerinde çalışılmış sürümdür. Oradaki eksikler düzeltilip son ayarlar yapıldıktan sonra genel kullanıma açılan sürüm IPv6 olmuştur.

> **Ders sonrası not:** Tek/çift numara kuralı hocanın yorumudur. 5 numarası büyük olasılıkla deneysel bir akış protokolüne (Internet Stream Protocol, ST) verilmiştir; IPv6'nın doğrudan ön sürümü değildir.

Hoca sonra sınıfa şunu sordu: IP'nin kaç sürümü olabilir? Cevap başlıktaki alandan çıkar. Version alanı 4 bittir, yani 0 ile 15 arasında değer alabilir. Teorik olarak 8, 10, 12, 14 gibi dört sürüm daha açılabilir. Ama IPv6 bile yeterince yaygınlaşmadığına göre geri kalan sürümlerin ortaya çıkma ihtimali şimdilik görünmüyor ve bu yönde fazla çalışma da yok.

## 3. IPv4 Başlığı

"IP Version 4 Protocol (1)" slaytında IPv4 başlığı 32 bit genişliğinde satırlar hâlinde çizilmiştir. Slaytın cümlesi: IPv4 başlığı bütün paketlerde taşınır ve protokolün temel parçaları için alanlar içerir (ekrandan, 00:20:00).

```text
0               8               16              24             31
+-------+-------+---------------+-------------------------------+
|Version|  IHL  | Diff. Services|          Total length         |
+-------+-------+---------------+-----+-------------------------+
|        Identification         | |DF|MF|    Fragment offset    |
+---------------+---------------+-----+-------------------------+
|  Time to live |    Protocol   |        Header checksum        |
+---------------+---------------+-------------------------------+
|                        Source address                         |
+---------------------------------------------------------------+
|                      Destination address                      |
+---------------------------------------------------------------+
|                  Options (0 or more words)                    |
+---------------------------------------------------------------+
```

Satır satır alan uzunlukları:

| Satır | Alanlar (bit) |
|---|---|
| 1 | Version (4), IHL (4), Differentiated Services (8), Total length (16) |
| 2 | Identification (16), kullanılmayan bit (1), DF (1), MF (1), Fragment offset (13) |
| 3 | Time to live (8), Protocol (8), Header checksum (16) |
| 4 | Source address (32) |
| 5 | Destination address (32) |
| 6+ | Options (0 ya da daha fazla 32 bitlik word) |

### 3.1 Version, IHL ve Differentiated Services

Version alanı yukarıda anlatıldı. Hemen yanındaki IHL (Internet Header Length) alanı başlığın uzunluğunu 32 bitlik word sayısı olarak verir. En küçük değeri 5'tir (20 bayt), 4 bitlik bir alan olduğu için en büyük değeri 15'tir (60 bayt).

<!-- BELİRSİZ: 00:20:52-00:23:05 arasında IHL ve Differentiated Services alanlarını ikinci öğretim üyesi anlatıyor; bu bölüm altyazıda yok. IHL için verilen bilgiler hocanın sonraki atıflarından (00:38:33-00:38:48) ve slayttan kurulmuştur. -->

### 3.2 Total length

Total length alanı 16 bittir ve bayt cinsindendir. Bu, bir IP paketinin başlığıyla birlikte en çok 65.535 bayt uzunluğunda olabileceği anlamına gelir. Toplam uzunluğa hem 20 baytlık standart başlık, hem olası en fazla 40 baytlık opsiyon alanı, hem de taşınan veri dahildir.

Hoca buradan kullanıcı verisi için şu hesabı yaptı:

- Başlık 20 ile 60 bayt arasında değişir.
- Opsiyonsuz başlıkla taşınabilecek en büyük veri: $65535 - 20 = 65515$ bayt.
- En uzun başlıkla taşınabilecek en büyük veri: $65535 - 60 = 65475$ bayt.

> **Ders sonrası not:** Hoca ikinci değeri "minimum" veri uzunluğu olarak söyledi. Doğrusu: $65475$ bayt bir alt sınır değil, başlık en uzun (60 bayt) olduğunda taşınabilecek en büyük veri miktarıdır.

Total length'in açıklamasının ortasında hoca bayt sırası konusuna geçti.

## 4. Bayt Sırası (Endianness)

IP protokolü 32 bitlik SPARC işlemcisi üzerinde ve SunOS üzerinde geliştirilmiştir. SunOS bir UNIX türevidir, ilk IP implementasyonu orada yapılmıştır. SPARC big-endian bir işlemcidir. Hoca bunu ekrandaki bir çizim üzerinden anlattı: bir değeri belleğe yerleştirdiğimizde, karşıdan baktığımızda en anlamlı kısım solda, en az anlamlı kısım sağdadır. Yani kâğıda yazdığımız görüntüyle bellekteki saklanma görüntüsü birebir aynıdır.

<!-- BELİRSİZ: 00:24:06'da anlatılan bellek yerleşimi çizimi hiçbir karede görünmüyor; anlatım altyazıdan kurulmuştur. -->

Bu yüzden TCP/IP'de her şey big-endian üzerine kuruludur. Oysa bazı işlemciler little-endian çalışır, hatta bazı işlemciler reset anındaki yapılandırmaya göre ikisi arasında geçiş yapabilir. SPARC'tan sonraki dönemde en çok geliştirilen ve bugün dünyada en yaygın kullanılan Intel işlemcileri little-endian'dır.

Farklı işlemci ailelerinde en anlamlı bayt bir tarafta en düşük adreste, diğer tarafta en yüksek adreste durduğu ve ağda bit düzeyinde işlem yapılacağı için karışıklığı önlemek amacıyla iki tanım ortaya atılmıştır:

- **Network byte order:** Protokolün ilk tasarımından dolayı her zaman big-endian'dır.
- **Host byte order:** TCP/IP implementasyonunun çalıştığı işlemciye göre little-endian ya da big-endian'dır.

İşlemci little-endian ise ağdan gelen paketlerin ilgili alanlarını big-endian'dan little-endian'a, gönderirken de tersine çevirmesi gerekir. Bu dönüşüm bitleri kaydırmak ve baytların yerini değiştirmek gibi işlemlerle yapılır ve zaman alır. Daha hızlı olsun, fonksiyon çağrısıyla uğraşılmasın diye makro olarak yazılmıştır.

> **Hocanın vurgusu:** Bunu "üzerine basa basa" söylüyoruz. İşin komik tarafı, IP big-endian işlemciyle tasarlandığı için ağ bayt sırası big-endian, ama bugün etrafımızdaki neredeyse bütün işlemciler little-endian ve sürekli dönüşüm yapılıyor. IPv6 da IPv4 ile birebir uyumlu olsun diye big-endian üzerine kurulduğu için bu durum değişmiyor.

> **Ek bilgi (derste anlatılmadı):** C dilinde bu dönüşümü yapan standart makro/fonksiyonlar `htons`, `htonl` (host'tan ağa) ve `ntohs`, `ntohl` (ağdan host'a) adlarını taşır. Big-endian bir makinede bunlar hiçbir şey yapmaz, little-endian makinede baytların sırasını ters çevirir.

## 5. IPv4 Başlığının Devamı: Parçalama, TTL, Protocol, Checksum, Adresler, Opsiyonlar

### 5.1 Identification, bayraklar ve Fragment offset

Bu kısmın başını ikinci öğretim üyesi anlattı; kayıtta bu bölüm altyazıya geçmemiştir.

<!-- BELİRSİZ: 00:28:39-00:32:10 arasında Identification ve bayrakların anlatımı altyazıda yok. -->

Hoca devam ederken fragment offset'in neden 13 bit olduğunu açıkladı. Aynı 16 bitlik bölümde üç bayrak biti vardır: biri more fragments (MF), biri don't fragment (DF), biri de ayrılmış (reserved) bit. $16 - 3 = 13$ bit fragment offset'e kalır. Offset, bu parçanın asıl paketin içinde hangi konumdan itibaren yerleştirilmesi gerektiğini söyler.

> **Ders sonrası not:** Hoca offset'in bayt cinsinden olduğunu söyledi. Fragment offset büyük olasılıkla 8 baytlık birimlerle ifade edilir; 13 bitlik alan böylece $2^{13} \times 8 = 65536$ bayta kadar konum gösterebilir.

### 5.2 Time to Live (TTL)

TTL 8 bitlik bir alandır ve datagram ağında bir paketin ne süre dolaşabileceğini ifade eder. Orijinal RFC'de bu alan saniye cinsinden tanımlanmıştır. En büyük değer 255 saniyedir, bu da 4 dakika 15 saniye eder.

Ancak saniye cinsinden tutmanın pek anlamlı olmadığı görülmüştür: değeri saniye olarak tutmak çok işlem gerektirir ve hostlar ile routerlar arasında milisaniye düzeyinde, yüzde yüz bir zaman eşzamanlaması sağlanamaz. Bu yüzden alan hop değerine dönüştürülmüştür.

Buna göre bir IP paketi en fazla 255 hop gidebilir. Değer 255'ten başlar, her router'dan bir sonrakine aktarılırken 1 azaltılır. Sıfıra geldiğinde ilgili router paketi atar. Paket 256. hop'a gitmek istese de gidemez.

### 5.3 Protocol

TTL'nin yanında 8 bitlik Protocol alanı vardır. IP ağ katmanında yer alır ve üstündeki ya da yine ağ katmanındaki başka protokollerin bilgisini taşıyabilir. 8 bit olduğu için IP kapsamında 256 farklı protokol taşınabilir. Hoca, 0 değerinin de anlamı olabileceğini, burada yasaklı bir değer olmadığını belirtti. IP'nin kendisinin de bir protokol değeri olmak zorundadır, çünkü IP ağ katmanının temel protokolüdür ama hem ağ katmanındaki hem üst katmanlardaki başka protokolleri, bu arada başka bir IP paketini de taşıyabilir.
### 5.4 Header checksum

Protocol'ün yanında 16 bitlik Header checksum alanı vardır.

> **Hocanın vurgusu:** Bu çok önemli. IP, yönlendirmeyi sağlayabilmek adına sadece ve sadece yönlendirmeyle ilgili, kendi başlığındaki alanların doğruluğunu garanti etmek için bir checksum kullanır. Taşınan veriyi kontrol etmez.

Hoca hesaplamayı şöyle anlattı: 16 bitlik bir değerle, sıfırla başlanır. Başlığın diğer 16 bitlik değerleri sırayla bununla birleştirilir. Sonunda elde edilen değer bir kez daha işlenir ve başlığın checksum'ı olur. Alıcı tarafta aynı işlem checksum dahil tekrarlandığında sonuç sıfır çıkıyorsa başlıkta hata olmamış demektir.

> **Ders sonrası not:** Hoca hesabı "XOR'laya XOR'laya" yapılan basit bir CRC gibi anlattı. IPv4 başlık checksum'ı büyük olasılıkla RFC 791'deki tanımıyla 16 bitlik word'lerin birler tümleyeni (one's complement) toplamının tümleyenidir; XOR ya da CRC değildir. "Alıcıda sonuç sıfır ise hata yok" fikri bu tanım için de geçerlidir.

Başlıkta en ufak bir değişiklik olduğunda checksum'ın yeniden hesaplanması gerekir.

**Soru (hoca sınıfa):** Başlıkta hangi alan değişebilir ki checksum yeniden hesaplansın? **Cevap:** En basitinden TTL. Diğer alanlar değişmese bile TTL her router'dan diğerine geçerken değişir. Bu yüzden her router checksum'ı yeniden hesaplar.

Hoca bir de şunu anlattı: veri merkezi gibi fiber optik üzerine kurulu, kayıp oranı çok düşük bir altyapıya sahip özel ağlarda (internete çıkma anlamında değil, o özel ağın içinde) IP seviyesinde başlık checksum'ı devre dışı bırakılabilir. Bu da paketlerin o ağ içinde hop-by-hop iletim hızını çok ciddi biçimde artırır.

### 5.5 Kaynak ve hedef adresi

Sonra 32 bitlik iki alan gelir: kaynak adres (source address) ve hedef adres (destination address). Hoca daha önceki derslerde verdiği mektup örneğini hatırlattı: bir mektubun üzerinde gönderen ve alıcı mutlaka yazar. Aynı şekilde her IP paketinin başlığında mutlaka hem kaynak hem hedef adres vardır.

### 5.6 Zorunlu 20 bayt ve `0x45`

Buraya kadar beş tane 32 bitlik word oldu, yani 20 bayt dolduruldu. Bu 20 baytlık kısım her IP paketinin başında olmak zorundadır.

**Soru (hoca sınıfa):** Version 4 ise ve en az beş word gerekiyorsa, IP paketlerinin yüzde doksanından fazlasının ilk iki nibble'ı, yani ilk baytı ne olur? **Cevap:** `45`. Çünkü Version 4, Internet Header Length 5'tir.

### 5.7 Opsiyonlar

Zorunlu kısımdan sonra opsiyonel alanlar gelir. Sıfır ya da daha fazla olabilirler. Kaç tane olduğu IHL alanından anlaşılır: IHL 5 ise opsiyon yoktur, 6 ise bir word, 7 ise iki word opsiyon vardır. IHL 15'e kadar gittiği için en fazla $15 - 5 = 10$ word, yani 40 bayt opsiyon olabilir.

Opsiyon kısmı, ilk tasarıma sonradan özellik kazandırabilmek ve farklı denemeler yapabilmek için konmuştur.

<!-- BELİRSİZ: 00:38:48-00:43:00 arasında opsiyonları ikinci öğretim üyesi anlatıyor; altyazı bu bölümde büyük ölçüde bozuk. Parçalardan paketin geçtiği yerleri kaydetme, kaynak yönlendirme (source routing / loose source routing) ve en fazla dokuz adres/hop tutulması gibi konuların geçtiği anlaşılıyor; ayrıntılar okunamıyor. -->

Hoca opsiyonları şöyle bağladı: söz edilen beş opsiyon arasında günümüzde gerçek anlamda kullanılan tek opsiyon, iki nokta arasında ping süresinin ölçülmesidir. Paketin bir ağ katmanından diğer ağ katmanına ne kadar sürede gittiği ve döndüğü bu opsiyonla kaydedilir. Diğer opsiyonlar aslında havada kalmış opsiyonlardır.

> **Ek bilgi (derste anlatılmadı):** Ders kitabındaki (Tanenbaum) beş IPv4 opsiyonu büyük olasılıkla şunlardır: Security, Strict source routing, Loose source routing, Record route ve Timestamp. Record route ve timestamp opsiyonlarında 40 baytlık opsiyon alanına en fazla dokuz IP adresi sığar.

## 6. Sınıflı Adresleme (Classful Addressing)

Hoca, IP adresleri konusuna geçerken slayt sırasını değiştirdi: önce sınıflı adreslemeyi anlatmanın, sonra prefix konusuna dönmenin daha anlamlı olacağını söyledi, çünkü ilk kullanım sınıflı adreslemedir ve sonradan prefix yapısına dönüşmüştür.

IPv4'te 32 bitlik adreslerin nasıl kullanılacağı için bir modelleme yapılmış ve adresler beş sınıfa ayrılmıştır: A, B, C, D ve E. Slaytın ana cümlesi: eski adresler sabit boyutlu bloklar hâlinde geliyordu (A, B, C). Boyut adresin bir parçası olarak taşınır ama esneklik yoktur. Buna sınıfsız adreslemeye karşı sınıflı adresleme denir (ekrandan, 00:45:00).

| Sınıf | Baştaki bitler | Yapı | Host adresi aralığı |
|---|---|---|---|
| A | `0` | Network + Host | 1.0.0.0 - 127.255.255.255 |
| B | `10` | Network + Host | 128.0.0.0 - 191.255.255.255 |
| C | `110` | Network + Host | 192.0.0.0 - 223.255.255.255 |
| D | `1110` | Multicast address | 224.0.0.0 - 239.255.255.255 |
| E | `1111` | Reserved for future use | 240.0.0.0 - 255.255.255.255 |

### 6.1 A, B ve C sınıfları

**A sınıfı:** Host alanına 24 bit ayrılmıştır ($2^{24}$, milyon mertebesinde host). Ama bu tip ağların sayısı azdır: ilk bitin 0 olması gerektiği için ağ kısmına 7 bit kalır ve en fazla $2^7 = 128$ A sınıfı ağ olabilir. Hocaya göre bunun mantığı, tasarımcıların ağın bütün dünyaya yayılacağını düşünmeyip ABD geneli için düşünmesidir: bir ülkede 128 kurum, her birinde bir milyon host. 1980'ler için 128 milyon host çok büyük bir rakamdır.

**B sınıfı:** `10` ile başlar. Burada host sayısı ile ağ sayısı dengelenmiştir. Host kısmı 16 bittir, yani her ağda $2^{16} = 65536$ adres vardır. Ağ kısmı için $16 - 2 = 14$ bit kalır, yani $2^{14} = 16384$ B sınıfı ağ olabilir. Hoca toplam adres sayısını bulmak için A sınıfının 128 milyonuna $2^{14} \times 2^{16}$'yı eklemeyi önerdi.

**C sınıfı:** `110` ile başlar. Ağ tarafı neredeyse 24 bittir ama ilk üç bit sabit olduğu için $24 - 3 = 21$ bit kalır: $2^{21}$ tane C sınıfı ağ olabilir. Her birinde $2^8 = 256$ adres vardır.

Hoca baştaki bitlerin desenine dikkat çekti: `0`, `10`, `110`, `1110`. Gruplandırmanın mantığı şudur: daha küçük kurumlar 256 bilgisayarlık, biraz daha büyükler 65 bin bilgisayarlık, çok büyükler bir milyon bilgisayarlık bloklar alır.

> **Ek bilgi (derste anlatılmadı):** Bir ağdaki host kısmı tamamı 0 olan adres ağın kendisini, tamamı 1 olan adres yayın (broadcast) adresini gösterir. Bu yüzden bir C sınıfı ağda kullanılabilir host sayısı $256 - 2 = 254$'tür. A sınıfında da 0 ve 127 ile başlayan ağlar özel amaçlıdır.

### 6.2 D ve E sınıfları

**D sınıfı** `1110` ile başlar ve çoklu yayın (multicast) adresleridir. Hoca bu bölgenin kullanımının değişmediğini, bugün de bazı servislere servisin adresini bilmeden erişebilmek için kullanıldığını söyledi. Canlı bir örnek verdi: evlerde kullanılan yazıcılar bile artık kablosuz Ethernet'i destekliyor. Windows, macOS ya da Linux'ta "yeni yazıcı ekle" dendiğinde yazıcı markası ve modeliyle birden karşınıza gelir. Bunun nedeni, yazıcıların kullanımına ayrılmış bir multicast adres bölgesinin olmasıdır. Yazıcılar bu bölgeden bir sorgu geldiğinde cevap vermek durumundadır. Böylece ev ağında yazıcının gerçekte hangi adresi aldığı bilinmeden bu adres üzerinden sorgulanır, cevap verdiği için gerçek adresi öğrenilir.

**E sınıfı** ilk dört biti `1111` olan adreslerdir. Sonraki bitin 0 ya da 1 olması önemli değildir. Bunlar ileride kullanılmak üzere ayrılmış adreslerdir.

### 6.3 Sınıflı adreslemenin sonu

IPv4'ün yalnız ABD'de değil Avrupa, Asya, Avustralya, kısacası bütün dünyada kullanılmaya başlamasından sonra A/B/C kullanımı çok anlamlı olmaktan çıkmıştır. Hoca, 1990'ların başında üniversitelerin IP ağına bağlandığı dönemde kurumlara B ve C sınıfı adres tahsis edildiğini, kampüs sayısı ve büyüklüğüne göre bir kurumun B sınıfı, başka bir kurumun birkaç C sınıfı blok aldığını anlattı. Ama ağ evlere kadar yayılıp her yerde kullanılınca A/B/C kullanımı ihtiyacı karşılayamaz hâle geldi. Bu yüzden bugün sınıfsız (classless) adresleme kullanılır, yani sınıf sınırlamaları olmadan.

Hem eski, sınıflı dağıtılmış adreslerin hem de sınıfsız yeni mantığa göre dağıtılmış adreslerin bir arada yaşayabilmesi için ikisini de uyumlu biçimde kullanabilen bir prefix mantığı vardır. Hoca bu yüzden önce sınıfları anlattığını söyleyip prefix slaytına döndü.

## 7. Önekler (Prefix) ve Alt Ağ Maskesi

"IP Addresses (1) – Prefixes" slaytının maddeleri şunlardır (ekrandan, 00:55:00):

- Adresler prefix denen bloklar hâlinde dağıtılır.
- Prefix, adresin ağ kısmıyla belirlenir.
- Blok $2^L$ sınırına hizalanmış $2^L$ adres içerir.
- Yazım `adres/uzunluk` biçimindedir, örneğin `18.0.31.0/24`.

> **Ders sonrası not:** Slayttaki "$2^L$ adres" ifadesinde $L$ büyük olasılıkla host kısmının bit sayısını gösterir. Aynı slaydın çiziminde ise prefix uzunluğu $L$, host kısmı $32-L$ bit olarak verilmiştir. Bu nota çizimdeki gösterim esas alınmıştır: bir blokta $2^{32-L}$ adres vardır.

Hoca, sınıflı adreslemede de aslında bloklar olduğunu, ama blok boyları belirli olduğu için prefix'in sabit kaldığını hatırlattı. Daha önce görülen hiyerarşik adreslemeye göre her adresin bir hiyerarşik kısmı (ağ) ve bir de o alt ağ içindeki hiyerarşik olmayan kısmı (host) vardır. Prefix ağ tarafını ifade eder.

Slayttaki çizimde 32 bitin ilk $L$ biti prefix (Network), kalan $32 - L$ biti host'tur. Ağ kısmını host kısmından ayırt edebilmek için bir maskeleme yapılır: prefix kısmındaki bitlerin hepsi kesintisiz olarak 1 ile ifade edilir, host kısmındaki bitler ise tamamen 0'dır. Slayttaki maskede soldan 24 tane 1 ve ardından 8 tane 0 vardır:

```text
Subnet mask: 11111111 11111111 11111111 00000000   (= 255.255.255.0)
```

1'lerin arasına 0 giremez, 1'ler kesintiye uğrayamaz. Neden? Çünkü maske bir sonraki adımda AND işlemi için kullanılacaktır. Bir adresi ağ (prefix) kısmına ve host kısmına ayırmak istediğimizde adresi maskeyle AND'leriz; ağ kısmı bir taraftan, host kısmı diğer taraftan ayrılır.

`18.0.31.0/24` örneğinde 24, soldan sağa arka arkaya kesintisiz 24 bitin prefix'i, yani ağı oluşturduğunu gösterir. $32 - 24 = 8$ bit host için kalır.

## 8. Alt Ağlar (Subnetting)

Prefix yapısını kullanarak alt ağlar (subnet) oluşturulur. Derste bir üniversite örneği verildi: üniversitenin elektrik mühendisliği, bilgisayar bilimi ve sanat bölümleri vardır.

<!-- BELİRSİZ: 00:56:00-00:58:45 arasında anlatılan alt ağ slaytı hiçbir karede görünmüyor; bölümlerin adres değerleri okunamadı. Prefix uzunlukları altyazıdan alınmıştır. -->

- Servis sağlayıcıdan gelen prefix `/16`'dır: soldan ilk 16 bit kesintisiz 1.
- O zaman host kısmı $32 - 16 = 16$ bit kalır. Kuruma bu prefix ile gelen bir adres bloğunda kurum, kalan 16 host bitini kendi ihtiyacına göre parçalayabilir.
- Bunu yaptığında host kısmını alt ağlara ayırmış olur. Üstteki ağ kısmına dokunamaz, ama host kısmını bir kez daha "alt ağ + host" olarak paketler.

Yani en tepede ağ vardır ve o ağ "ağ + host" diye ayrılmıştır. Kurum host kısmını alıp bir kez daha "alt ağ + host" diye iki parçaya böler. Bu durumda alt ağı gösteren prefix uzunluğu, kuruma gelen ana ağı gösteren prefix uzunluğundan büyük olmak zorundadır; küçük olamaz, çünkü ilk 16 bit kurumun kontrolünde değildir.

Örnekte:

| Bölüm | Prefix | Host biti | Adres sayısı (ara adım eklendi) |
|---|---|---|---|
| Elektrik mühendisliği | /18 | 14 | $2^{14} = 16384$ |
| Bilgisayar bilimi | /17 | 15 | $2^{15} = 32768$ |
| Sanat | /19 | 13 | $2^{13} = 8192$ |

Prefix uzunluğu kalan kısmın ne kadar bölündüğünü anlatır: /19'da host kısmı daha az, /17'de daha fazladır, /18 ikisinin arasındadır.

## 9. Toplama (Aggregation) ve En Uzun Önek Eşleşmesi

### 9.1 Aggregation

Hoca bu mantığın yönlendirmeye nasıl uyarlandığını anlattı. Aynı bölgeye giden ve oraya vardıktan sonra alt ağlara ayrılan adresleri yönlendirme tablosuna üç, beş, on ayrı kayıt olarak eklemeye gerek yoktur. En tepede, onları toplayan prefix ile yönlendirmek yeterlidir.

"IP Addresses (3) – Aggregation" slaytının cümlesi: aggregation, birden çok IP prefix'ini tek ve daha büyük bir prefix'te birleştirerek yönlendirme tablosunun boyunu küçültür (ekrandan, 01:00:00).

Slayttaki örnek:

```text
New York ----------------------------- London ---- 192.24.0.0/21  --> Cambridge
          192.24.0.0/19                 (3 prefix) -- 192.24.16.0/20 --> Oxford
          (1 aggregate prefix)                      -- 192.24.8.0/22  --> Edinburgh

ISP tek bir prefix duyurur; ISP müşterilerinin farklı prefix'leri vardır.
```

Adım adım kontrol (ara adım eklendi):

| Hedef | Prefix | Adres sayısı | İlk adres | Son adres |
|---|---|---|---|---|
| Cambridge | 192.24.0.0/21 | $2^{11} = 2048$ | 192.24.0.0 | 192.24.7.255 |
| Edinburgh | 192.24.8.0/22 | $2^{10} = 1024$ | 192.24.8.0 | 192.24.11.255 |
| Oxford | 192.24.16.0/20 | $2^{12} = 4096$ | 192.24.16.0 | 192.24.31.255 |
| Toplam blok | 192.24.0.0/19 | $2^{13} = 8192$ | 192.24.0.0 | 192.24.31.255 |

Üç blok da `192.24.0.0/19` bloğunun içindedir. New York tarafında tek kayıt yeterlidir. Londra router'ına gelen paket `/21` ile Cambridge'e, `/20` ile Oxford'a, `/22` ile Edinburgh'a yönlendirilir. Ters yönde bu şehirlerden gelen trafik de üst tarafa toplanarak (aggregate) çıkar. Böylece iki yönde de hızlanma sağlanır.

### 9.2 Longest matching prefix

Bir adres birden fazla prefix'le eşleşebilir. Örnekte `/19` de, şehirlerin prefix'leri de aynı adresi kapsayabilir. Router en uzun eşleşen prefix'e göre göndermelidir: bir adres `/21` ile eşleşiyorsa `/19`'a göre değil, `/21`'e göre davranılır ve paket Cambridge'e gider; `/20` ile eşleşen Oxford'a, `/22` ile eşleşen Edinburgh'a gider.

> **Ders sonrası not:** Hoca bu kısmı anlatırken bir an `/21`'i Oxford'la, `/20`'yi Cambridge'le eşleştirdi. Slayta göre doğrusu `/21` Cambridge, `/20` Oxford'dur (ekrandan, 01:00:00); hoca da bir dakika önce bu doğru eşlemeyi söylemişti.

Bu kural router'daki karşılaştırma kodunu biraz karmaşıklaştırır, ama işi rahatlatır. En uzun eşleşen prefix, host tarafı en küçük olan, yani en dar adres bölgesidir; yönlendirme ona göre yapılır. Bu sayede toplanan bloklar sorunsuz biçimde yeniden bölünür, bölünenler de düzgün biçimde toplanır.

> **Hocanın vurgusu:** Longest matching prefix olayını unutmayın, bu önemli bir şey. Adresleri hiyerarşik olarak birleştirmek ya da bölmek için IPv4'te longest matching prefix'ten yararlanırız. Buna "parçalama" demeyin, yoksa aklınız fragmentation'a gider.

## 10. NAT ve PAT

### 10.1 Sorun: adres yetersizliği

IPv4'ün en önemli sorunu, sınıflı ya da sınıfsız kullanılsın, bütün dünyada kabul görmesinden sonra 32 bitlik adres alanının internete bağlanmak isteyen bütün hostları bağlayamamasıdır. 32 bit düz (flat) kullanılsa, hiyerarşi ve prefix yapılmasa yaklaşık 4 milyar adres eder ($2^{32} = 4294967296$). Ama dünyada 4 milyardan fazla bağlanma ihtiyacı vardır; arada router'lar, bölmeler ve toplamalar da adres harcar. IPv6 yeterince hızlı kabul görmeyip devreye alınmayınca endüstri bir ara çözüm bulmuştur: Network Address Translation (NAT).

### 10.2 İlk NAT

Hoca, slaytın anlattığı kavramda ilginç bir durum olduğunu söyledi: bugün uygulanan aslında port address translation (PAT)'tır, ama o kadar fiilî standart olmuştur ki herkes buna NAT der. Önce asıl NAT'ı anlattı.

Bir iç ağ (intranet) ve bir de internet vardır. İnternet çıkışını sağlayan router'ın internete bakan bacağında, örneğin beş tane gerçek, dünyanın her yerinden erişilebilir ve yönlendirilebilir adres bloğu olsun. Hoca bunları beş C sınıfı blok gibi düşünmeyi önerdi. İçeriden gelen bir istek dış dünyaya gönderilirken bu adreslerden birine eşlenir (map edilir).

Bu yapıldığında içeride dünyanın başka bir yerinde kullanılan bir IP adresi gönlünüzce yeniden kullanılabilir. Her üniversitede, her kurumda aynı iç adresler kullanılabilir, çünkü bu adresler kampüsün, iç ağın içine hapsedilmiştir; dışarıya o hâlleriyle çıkmalarına izin verilmez. Dışarı çıkacakları zaman dış bacaktaki o an boşta olan bir adres üzerinden çıkarılırlar.

Beş C sınıfı blokla hoca yaklaşık 1250 adres hesapladı; bu da aynı anda yaklaşık o kadar kişinin içeriden dışarı çıkabileceği anlamına gelir. Ama bunu yaparken dış dünyada bütün bir adres bloğu bu işe bağlanmış olur.

> **Ders sonrası not:** Hoca her C sınıfı bloğu yaklaşık 250 adres sayarak $5 \times 250 = 1250$ dedi. Tam değer $5 \times 256 = 1280$ adrestir (ağ ve yayın adresleri çıkarılırsa $5 \times 254 = 1270$).

### 10.3 PAT: port ile eşleme

Adres kaybını en aza indirmek için yapı port address translation'a dönüştürülmüştür. Dışarı çıkarken yalnız ağ katmanında çıkılmaz, üstteki taşıma katmanındaki bir protokol kullanılarak çıkılır. Aynı ağ adresinde hangi taşıma katmanı uygulamasının dışarı çıkmak ya da içeri girmek istediğini belirlemek için ayrı bir sayı kullanılır. Bu sayılara **port** denir.

Hoca bunu işletim sistemindeki process ID'ye benzetti: aynı işletim sisteminde aynı anda birden çok process çalışır ve bunları ayırt etmek için her birine benzersiz bir ID verilir. Burada da aynı host üzerinde aynı ağ katmanını kullanan uygulamaları ayırt etmek için benzersiz bir numara verilir. Bu numara 16 bit ile sınırlanmıştır; yani bir ağ adresi, üzerindeki taşıma katmanında $2^{16}$ farklı uygulamayı destekleyebilir.

İçeride istenen bir IP adresi kullanılır. Dışarı çıkarken dış bacaktaki IP adresi ile birlikte bir port bu çıkış için anlık olarak ayrılır. Çünkü uygulama trafiği tek başına ağ katmanında çıkmaz; TCP, UDP ya da RTP gibi bir taşıma protokolüyle çıkar. Hoca, iki nokta arasında yalnız ağ katmanı düzeyinde bir bağlantı kurulacaksa bunun bambaşka bir şey, yani bir sanal özel ağ (VPN) kurmak olduğunu belirtti. Uygulama trafiği söz konusu olduğuna göre taşıma katmanı mutlaka işin içindedir: içeride bir port, dışarıda bir port vardır.

### 10.4 Slayttaki örnek

"IP Addresses (6) – NAT" slaytının maddeleri: NAT kutusu bir dış IP adresini birçok iç IP adresine eşler; bağlantıları ayırt etmek için TCP/UDP portunu kullanır; katmanlamayı çiğner, evlerde vb. çok yaygındır (ekrandan, 01:05:00).

Çizimdeki akış:

1. Müşteri tarafındaki (customer premises) LAN'da bir bilgisayar paket gönderir. Çevirmeden önceki paket: `IP = 10.0.0.1`, `port = 5544`.
2. Paket müşteri router'ından NAT kutusuna (NAT box/firewall) gelir.
3. NAT kutusu, dış bacaktaki gerçek dünyada erişilebilen adresi ve bir dış portu bu bağlantıya ayırır. Çevirmeden sonraki paket: `IP = 198.60.42.12`, `port = 3344`.
4. NAT kutusu "içeride `10.0.0.1:5544`'ü dışarıda `198.60.42.12:3344`'e eşledim" bilgisini bir tabloya yazar ve paketi ISP router'ı üzerinden internete gönderir.
5. Dış dünyadan gelen cevap doğal olarak `198.60.42.12:3344`'e gelir. Router bunu tablodan bulup tekrar `10.0.0.1:5544`'e dönüştürür ve içeri verir.

> **Ders sonrası not:** Altyazıda dış adres bir yerde "192, 60, 42, 12" olarak geçiyor. Slayta göre doğrusu `198.60.42.12`'dir (ekrandan, 01:05:00).

Hoca bu mantığın çok özgün bir buluş olmadığını, dışarıya tek hattı olan ama içeride örneğin on altı dahili hattı destekleyen telefon santrallerinin çalışma prensibinden farksız olduğunu söyledi. İçeride sizin dahili numaralarınız vardır, birbirinizle yalnız o numarayı çevirerek konuşursunuz. Aynı dahili hattan bir ön numara çevirip dış hatta çıkabilirsiniz, dışarıdan gelen biri de dahili numarayı çevirip içeri ulaşabilir. NAT, bunun IP protokolüne uygulanmış hâlidir.

Teknik olarak bu port address translation'dır. Ama bugün dış dünyaya çıkarken bütün çevirmeler bu mantıkla yapıldığı ve eski NAT mantığı artık kullanılmadığı için endüstri buna kısaca NAT der.

### 10.5 Katmanlamanın çiğnenmesi

Slaytın ikinci maddesi NAT'ın katman yapısını hiçe saydığını söyler. Normalde katmanların birbirinden bağımsız olması gerekir. Burada taşıma katmanına özgü bir bilgi (port), ağ katmanının işini görmek için ağ katmanında kullanılır. Hoca bunun çok yanlış olduğunu ama gerçek hayatın böyle olduğunu, evlerde, ofislerde ve kampüslerde inanılmaz miktarda kullanıldığını söyledi.

## 11. Özel Adres Blokları

NAT'ın iç tarafında "rastgele" kullanılan adresler aslında o kadar rastgele değildir. A, B ve C sınıflarından belirli adres bölgeleri blok hâlinde ayrılmıştır ve bunlar yalnız iç ağlarda kullanılabilir: `10` ile başlayan blok, `192.168` ile başlayan blok ve `172.16` ile başlayan blok.

Bunlar RFC ile duyurulduğu için router üreticileri ve işletim sistemi yazarları bu adresleri internette kesinlikle yönlendirmez, yönlendirme tablosunda barındırmaz. Böylece bu adreslerin kullanımı yalnız iç ağlara (intranet) hapsedilmiş olur. Örneğin Türkiye ile Almanya ya da Fransa arasında yönlendirme yapan bir router'ın `10`, `172.16` ya da `192.168` ile başlayan bir adresi yönlendirmesi mümkün değildir. Bu kısıtlama yazılımla yapılır. Kampüs içinde, iç ağda router çalıştırıp bu adresleri yönlendirmek ise serbesttir.

> **Ek bilgi (derste anlatılmadı):** Bu bloklar RFC 1918'de tanımlanmıştır ve tam hâlleri `10.0.0.0/8`, `172.16.0.0/12` ve `192.168.0.0/16`'dır.

## 12. IPv6

### 12.1 Hedefler

IPv6'nın 1990'larda ortaya çıkışının temel sebebi adres alanının yetersizliğidir. Hoca IPv6'nın hedeflerini şöyle sıraladı:

- 4 milyardan çok daha fazla, yüz milyarlarca hostu destekleyebilmek.
- Yönlendirme tablosunun boyunu azaltmak.
- Protokolü basitleştirmek.
- IPv4'te çok üzerinde çalışılıp bir türlü protokolün organik parçası olamamış güvenliği IPv6'nın organik parçası yapmak.
- Hizmet türünü daha iyi desteklemek. IPv4 başlığındaki ilgili alan o kadar çok değişmiştir ki type of service olarak başlamış, sonra differentiated services olmuş, bitlerinin anlamı defalarca değiştirilmiştir.
- Çoklu yayının (multicast) önünü açmak, rahat kullanılmasını sağlamak.
- Mobil ağlarda mobil hostun adresi değişmeden dolaşabilmesini (roaming) sağlamak. Bugünkü uygulamada adresler çok sık değişir; IPv6 buna doğrudan destek verir.
- IPv4 ile bir arada yaşayabilmek; IPv4'ü tamamen silip atmamak.

Slayttaki 2011 tarihli not, yayılımın yavaş ve zahmetli olduğunu, ama adresler neredeyse tükendiği için hızlanabileceğini söyler. Hocaya göre üzerinden on yıl daha geçti ama pek bir şey değişmedi. Adresler kullanılabildiği ve NAT ile işler çözülebildiği sürece, ki NAT birçok güvenlik zafiyeti ve başka sıkıntılar da doğurur, bu yarım yamalak durum ortada kalmaya devam edecektir.

### 12.2 IPv6 başlığı

"IP Version 6 (2)" slaytının cümlesi: IPv6 başlığının adresleri çok daha uzundur (32 bite karşı 128 bit) ve başlık uzantı başlıkları kullanıldığı için daha basittir (ekrandan, 01:20:00).

```text
0                                                              31
+---------+-------------+----------------------------------------+
| Version | Diff. Serv. |               Flow label               |
+---------+-------------+--------------+-------------------------+
|        Payload length    | Next header |        Hop limit       |
+--------------------------+-------------+------------------------+
|                  Source address (16 bytes)                     |
+----------------------------------------------------------------+
|               Destination address (16 bytes)                   |
+----------------------------------------------------------------+
```

Hoca başlığın gerçekten çok basit olduğunu söyledi ve alanları tek tek anlattı:

- **Version:** Sürüm numarası.
- **Differentiated services:** Daha önce işlenmişti.
- **Flow label:** Akışları birbirinden ayırt etmek için verilir. Bu bilginin bütün router'larda bulunması gerekir; o zaman router, paket geldiğinde flow label'a ve differentiated services sınıfına bakarak ne yapacağını bilir. Sorun şudur: bunu bir kampüste, bir metropolde, bir ülkede ya da bir kıtada değil, dünya çapında yapıyorsanız, dünyadaki bütün router'ların bu bilgiyi alacak ve güncelleyecek şekilde yönetilmesi ve flow label'ların anlamlı olması gerekir. En kötü ihtimalle ortak payda neredeyse orada yapılır, ama protokol buna imkân verir.
- Başlık yine 32 bitlik satırlara oturtulmuştur ve yine big-endian'dır.
- **Payload length:** Yine 16 bit.
- **Next header:** Şu anki başlıktan sonra başka bir başlık olup olmadığını gösterir; sıfırsa yok, varsa oradan devam edilir. Böylece arka arkaya eklenebilecek opsiyonel başlıkların sayısı IPv4'teki gibi IHL ile sınırlı değildir.

> **Ders sonrası not:** Hoca Next header'ı bir sonraki başlığın konumunu (offset) gösteren alan gibi anlattı. Next header büyük olasılıkla 8 bitlik bir tür kodudur: başlığın ardından hangi uzantı başlığının ya da hangi üst katman protokolünün (TCP, UDP vb.) geldiğini söyler; IPv4'teki Protocol alanının karşılığıdır.

- **Hop limit:** IPv4'teki TTL'nin karşılığıdır, aynen durur.
- **Header checksum kaldırılmıştır.** Teknolojinin geldiği yerde yalnız yerel alan ağlarında değil, metropol ve geniş alan ağlarında da paket kaybı olasılığı oldukça düşüktür; öyle öngörülür ve öyle ölçülür.
- **Adresler:** En önemli özellik adreslerin 32 bitten 128 bite çıkarılmasıdır. Kaynak ve hedef adres 16'şar bayttır.

> **Ders sonrası not:** Altyazıda adreslerin "yirmi sekiz bite" çıkarıldığı geçiyor. Slayta göre doğrusu 128 bittir (ekrandan, 01:20:00). 128 bit, $2^{128} \approx 3.4 \times 10^{38}$ adres demektir.

### 12.3 Uzantı başlıkları

IPv6'da uzantı başlıkları (extension headers) vardır. Hoca bunları şöyle saydı:

- **Hop-by-hop:** Yol üzerindeki router'lara bilgi vermek için.
- **Destination:** Hedefle ilgili bilgiler.
- **Routing:** Gidilecek yolla ilgilidir. Daha önce IPv4 opsiyonlarında anlatılan gevşek kaynak yönlendirmenin (loose source routing) karşılığıdır: ziyaret edilecek router'ların gevşek bir listesi verilir. Paket giderken bu router'lardan geçmelidir; bunlardan geçmesi yeterlidir, arada başka router'lardan da geçebilir.
- **Fragmentation:** Parçalamayla ilgili.
- **Authentication:** Kimlik doğrulamayla ilgili özellikler.
- **Payload şifreleme:** Taşınan veri açık metin (plain text) olarak değil, şifrelenmiş olarak gider.

### 12.4 Jumbo paketler

IPv6'nın en önemli özelliklerinden biri, jumbo denen çok büyük paketlere izin vermesidir. Bu özellikle veri merkezlerinde önemlidir. IPv4'te paket boyu yaklaşık 65 KB ile sınırlıdır ve identification alanı 16 bittir. 65 KB'lık paketleri hiç durmadan arka arkaya çıkarsanız bile bugün veri merkezlerinde standart hâline gelmiş 40 ya da 100 Gbit/s hızları doyuramazsınız; paket boyu yetmez, o kadar çok paketi o hızda çıkaramazsınız. IPv6'nın çözmeye çalıştığı şeylerden biri budur: klasik IPv4'teki 65 KB'lık paket boyunun çok üstünde paket boyları. Bunlara jumbo paket (jumbo frame) denir.

Bu özelliklerin hepsi RFC'lerde tanımlanmıştır ve bazı uç noktalar dışında birçok işletim sistemi tarafından gerçekleştirilmiştir. Ama IPv4 o kadar yaygın ve o kadar çok kullanılıyor ki geçiş hâlâ tam anlamıyla gerçekleşmemiştir.

Ders burada, sıradaki "Internet Control Protocols (1)" slaytına (ICMP, ARP, DHCP) gelinmişken bitirildi (ekrandan, 01:25:00). Hocalar bu protokollerin ayrıntısının ders kitabında ve internet kaynaklarında bulunduğunu söylediler.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:19:58): IP'nin kaç sürümü olabilir?

> **Cevap (derste verildi):** Version alanı 4 bittir, 0-15 arası değer alabilir, yani en fazla 16 sürüm numarası vardır. Hoca, çift numaraların sahada kullanıldığı yorumuyla 8, 10, 12 ve 14 numaralı dört sürümün daha açılabileceğini söyledi.

**Soru 2** (derste sözlü, 00:33:09): TTL alanı orijinal tanımındaki gibi saniye cinsinden olsaydı bir paket en çok ne kadar yaşayabilirdi?

> **Cevap (derste verildi):** 8 bitlik alanın en büyük değeri 255'tir. 255 saniye $= 4 \times 60 + 15$, yani 4 dakika 15 saniye.

**Soru 3** (derste sözlü, 00:36:19): Başlıktaki hangi alan değiştiği için checksum'ın yol boyunca yeniden hesaplanması gerekir?

> **Cevap (derste verildi):** TTL. Diğer alanlar değişmese bile TTL her router'da 1 azalır; bu yüzden her router başlık checksum'ını yeniden hesaplar.

**Soru 4** (derste sözlü, 00:38:12): IP paketlerinin yüzde doksanından fazlasının ilk baytı (ilk iki nibble) ne olur?

> **Cevap (derste verildi):** `0x45`. İlk nibble Version = 4, ikinci nibble IHL = 5 (opsiyonsuz, 20 baytlık başlık).

**Soru 5** (derste sözlü, 00:38:37): IHL alanına bakarak kaç opsiyon word'ü olduğunu nasıl anlarız, en fazla kaç olabilir?

> **Cevap (derste verildi):** Opsiyon word sayısı $\text{IHL} - 5$'tir: IHL 5 ise opsiyon yok, 6 ise bir, 7 ise iki word. IHL en çok 15 olduğundan en fazla $15 - 5 = 10$ word, yani 40 bayt opsiyon olabilir.

**Soru 6** (ekrandan, 01:00:00): Londra router'ının arkasında Cambridge `192.24.0.0/21`, Oxford `192.24.16.0/20` ve Edinburgh `192.24.8.0/22` varsa, New York'a hangi tek prefix duyurulur ve Londra gelen paketi nasıl yönlendirir?

> **Cevap (derste verildi):** Tek prefix `192.24.0.0/19`'dur; üç blok da bu bloğun (192.24.0.0 - 192.24.31.255) içindedir. Londra en uzun eşleşen prefix'e bakar: `/21` ile eşleşeni Cambridge'e, `/20` ile eşleşeni Oxford'a, `/22` ile eşleşeni Edinburgh'a gönderir.

## Dersin Toparlaması

Bu derste ağ katmanının internetteki somut hâli işlendi. Önce internetin omurgadan uçlara inen hiyerarşik bir ağlar topluluğu olduğu ve trafiğin omurgada yoğunlaştığı görüldü. Ardından IPv4 başlığı alan alan incelendi: zorunlu 20 baytlık kısım, IHL ile belirlenen en çok 40 baytlık opsiyonlar, 16 bitlik toplam uzunluk sınırı, parçalama alanları, saniyeden hop'a dönüşen TTL, Protocol alanı ve yalnız başlığı koruyan checksum. Bu arada IP'nin big-endian bir işlemcide doğduğu için ağ bayt sırasının big-endian olduğu ve bugünkü little-endian işlemcilerde sürekli dönüşüm yapıldığı vurgulandı.

Adresleme tarafında sınıflı A/B/C/D/E yapısından prefix'e dayalı sınıfsız adreslemeye geçiş, alt ağ maskesi, alt ağlara bölme ve yönlendirme tablosunu küçülten aggregation anlatıldı; bölmenin ve toplamanın birlikte çalışmasını sağlayan kuralın longest matching prefix olduğu özellikle vurgulandı. Adres yetersizliğine endüstrinin ara çözümü olan NAT (aslında PAT) ve yalnız iç ağlarda kullanılan özel adres blokları işlendi. Son olarak IPv6'nın hedefleri, sadeleşmiş başlığı, 128 bitlik adresleri, uzantı başlıkları ve jumbo paketleri anlatıldı. Sıradaki konu internet kontrol protokolleridir (ICMP, ARP, DHCP).

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
