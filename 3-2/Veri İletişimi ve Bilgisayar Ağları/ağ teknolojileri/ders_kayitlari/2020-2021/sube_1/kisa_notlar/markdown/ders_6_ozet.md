# Ders 6 Çalışma Özeti: IPv4 Başlığı, IP Adresleme, NAT ve IPv6

## Genel Konular

- İnternetin ağ katmanı topolojisi
  - İnternet, IP protokolüyle bir arada tutulan çok sayıda ağın birbirine bağlanmasından oluşur (ekrandan, 00:10:00).
  - Slayttaki örnekte bir ABD omurgası (backbone), bir Avrupa omurgası, aralarında okyanus aşırı kiralık hatlar ve Asya'ya giden kiralık hatlar vardır. Omurganın altında bölgesel ağ, mobil ağ (WiMAX ile bağlanan dizüstü), ulusal ağ ve onun altında şirket ağı yer alır.
  - Omurgadaki router bağlantıları kalın çizilmiştir. Uçlara doğru hatlar incelir. Trafik uçlarda doğar, omurgaya taşınır ve omurga üzerinden dünyanın başka bir noktasına gider. Bu yüzden en yoğun trafiği omurga taşır.
  - Her ağ seviyesinde birden fazla router ve alternatif bağlantılar vardır. Bu, alternatif yollardan yönlendirme yapmayı sağlar.
  - Şirket ağının üst ağa bağlantısında bir router çizilmiştir, ev ağında ise bilgisayar doğrudan bağlanır.
    - Evdeki "ADSL router" aslında router değildir. Router özelliklerinin çok az bir kısmını taşıyan bir uç bağlantı cihazıdır. Ev ağında birden fazla dış bağlantı ve aralarında yönlendirme olmadığı için routing yapılmaz.
    - Ev bağlantısı koptuğunda başka bir servis sağlayıcıya ya da telefona geçmek elle yapılır. Şirket ağında farklı kampüsler ve alt yönlendirme ihtiyacı olabildiği için gerçek bir router bulunur. Bazı şirketlerin bağlantısı ise ev bağlantısından farksızdır.

- IP'nin kısa tarihi
  - 1980'lerde ABD Savunma Bakanlığı, savaş ya da felaket anında da çalışmaya devam edebilecek bir bilgisayar ağı için DARPA (Defense Advanced Research Projects Agency) projesini başlatır. Projede beş üniversite yer alır ve IP'nin ilk prototipi (ARPANET) ortaya çıkar.
  - Ağ önce üniversiteler ve devlet kurumları arasında, sonra eğitim kurumlarına, ticari kurumlara ve en son bireysel kullanıma yayılır. Avrupa ve Asya da protokolü benimser.
  - Bugün en yaygın sürüm hâlâ IPv4'tür. IPv6 1990'larda ortaya atılmış ve kullanıma açılmıştır, ama geçiş otuz yıla yakın süredir tamamlanamamıştır. Büyük servis sağlayıcılar ve şirketler IPv6'yı kısmen kullanır.

- IPv4 başlığı (header) (ekrandan, 00:20:00)
  - Başlık 32 bitlik satırlardan (word) oluşur. Alanlar sırasıyla:

    | Alan | Uzunluk |
    |---|---|
    | Version | 4 bit |
    | IHL (Internet Header Length) | 4 bit |
    | Differentiated Services | 8 bit |
    | Total length | 16 bit |
    | Identification | 16 bit |
    | (kullanılmayan bit), DF, MF | 3 bit |
    | Fragment offset | 13 bit |
    | Time to live | 8 bit |
    | Protocol | 8 bit |
    | Header checksum | 16 bit |
    | Source address | 32 bit |
    | Destination address | 32 bit |
    | Options | 0 ya da daha fazla word |

  - **Version:** 4 bitlik alan 0-15 arası değer alabilir. Hocaya göre tek numaralı sürümler test/geliştirme, çift numaralı sürümler sahada kullanım içindir. IPv5, IPv6 yayımlanmadan önce üzerinde çalışılan sürüm olarak anılmıştır. Teorik olarak 4 sürüm daha açılabilir, ama IPv6 bile yaygınlaşmadığı için bu beklenmiyor.
  - **IHL:** Başlık uzunluğunu 32 bitlik word sayısı olarak verir. En az 5 (20 bayt), en çok 15 (60 bayt).
  - **Total length:** 16 bit, bayt cinsinden. Başlık (20 bayt + en çok 40 bayt opsiyon) ile taşınan verinin toplamıdır. En büyük değer 65.535 bayttır.
  <!-- BELİRSİZ: IHL, Identification/bayraklar ve opsiyonları anlatan ikinci öğretim üyesinin bölümleri (00:20:52-00:23:05, 00:28:39-00:32:10, 00:38:48-00:43:00) altyazıda yok ya da bozuk. -->
  - **Identification, DF (Don't Fragment), MF (More Fragments), Fragment offset:** Parçalama (fragmentation) için kullanılır. 16 bitlik satırda 3 bayrak biti çıkınca fragment offset'e 13 bit kalır. Offset, parçanın asıl paket içinde hangi konumdan itibaren yerleştirileceğini söyler.
  - **TTL (Time to Live):** 8 bit. Orijinal RFC'de saniye olarak tanımlanmıştır (en çok 255 s, yani 4 dk 15 s). Saniye tutmak çok işlem ve hostlar ile routerlar arasında kesin saat eşzamanlaması gerektirdiğinden alan hop sayısına dönüştürülmüştür. Her router'da 1 azalır, 0 olunca paket atılır. Bir paket en fazla 255 hop gidebilir.
  - **Protocol:** 8 bit, IP'nin taşıdığı üst ya da aynı katman protokolünü gösterir. 256 farklı değer alabilir. 0 da anlamlı bir değerdir. IP'nin kendisinin de bir protokol değeri vardır, çünkü IP başka bir IP paketini taşıyabilir.
  - **Header checksum:** 16 bit. Yalnız başlığın, yani yönlendirme için gerekli alanların doğruluğunu korur, veriyi korumaz. Başlıkta herhangi bir alan değişince yeniden hesaplanmalıdır. Her hop'ta TTL değiştiği için her router checksum'ı yeniden hesaplar.
  - **Source ve Destination address:** Her biri 32 bit. Mektuptaki gönderen ve alıcı adresi gibi, her IP paketinde ikisi de mutlaka vardır.
  - **Options:** Değişken uzunlukta, deneme ve ek özellikler için tasarlanmıştır. IHL en çok 15 olduğundan en fazla $15-5=10$ word (40 bayt) opsiyon olabilir.

- Bayt sırası (endianness)
  - IP, 32 bitlik SPARC işlemcisi ve SunOS (bir UNIX türevi) üzerinde geliştirilmiştir. SPARC big-endian'dır: değerin en anlamlı kısmı en düşük adrestedir, bellekteki görüntü kâğıda yazılışla aynıdır.
  - Bu yüzden TCP/IP'de her şey big-endian'dır. Buna **network byte order** denir. Implementasyonun çalıştığı işlemcinin sırası ise **host byte order**'dır.
  - Bugün en yaygın işlemci ailesi Intel little-endian'dır. Bu nedenle neredeyse her makinede sürekli host ve network bayt sırası arasında dönüşüm yapılır. Dönüşüm hız için fonksiyon yerine makro olarak yazılmıştır.
  - IPv6 da IPv4 ile uyumlu olmak için big-endian üzerine kurulmuştur.

- Sınıflı adresleme (classful addressing) (ekrandan, 00:45:00)
  - Eski adresler sabit boyutlu bloklar hâlinde (A, B, C) dağıtılırdı. Blok boyu adresin içinde taşınır ama esnek değildir.

    | Sınıf | İlk bitler | Ağ / host | Adres aralığı |
    |---|---|---|---|
    | A | 0 | 7 bit ağ, 24 bit host | 1.0.0.0 - 127.255.255.255 |
    | B | 10 | 14 bit ağ, 16 bit host | 128.0.0.0 - 191.255.255.255 |
    | C | 110 | 21 bit ağ, 8 bit host | 192.0.0.0 - 223.255.255.255 |
    | D | 1110 | çoklu yayın (multicast) | 224.0.0.0 - 239.255.255.255 |
    | E | 1111 | ileride kullanım için ayrılmış | 240.0.0.0 - 255.255.255.255 |

  - A: en fazla $2^7=128$ ağ, her birinde yaklaşık $2^{24}$ (16 milyon) host. Tasarım, ağın yalnız ABD'de kalacağı varsayımına dayanır.
  - B: $2^{14}$ ağ, her birinde $2^{16}=65.536$ adres. C: $2^{21}$ ağ, her birinde $2^8=256$ adres. Küçük, orta ve çok büyük kurumlar için üç boy öngörülmüştür.
  - D sınıfı bugün de aynı amaçla kullanılır: adresini bilmeden bir servise erişmek. Örnek: ağa bağlı yazıcılar kendilerine ayrılmış bir multicast adres bölgesinden gelen sorgulara cevap verir, böylece bilgisayar yazıcının gerçek adresini öğrenir.
  - IPv4 bütün dünyada yayılınca A/B/C ayrımı ihtiyacı karşılayamaz oldu ve sınıfsız (classless) adreslemeye geçildi.

- Önekler (prefix) ve alt ağlar (subnet)
  - Adresler, **prefix** denen bloklar hâlinde dağıtılır. Prefix adresin ağ kısmıdır (ekrandan, 00:55:00).
  - Prefix uzunluğu $L$ bit ise kalan $32-L$ bit hostlarındır. Yazımı `adres/uzunluk` biçimindedir, örnek `18.0.31.0/24`.
  - Alt ağ maskesi (subnet mask), prefix bitlerinin hepsi 1, host bitlerinin hepsi 0 olan 32 bitlik değerdir. 1'ler soldan başlayıp kesintisiz sürmelidir, çünkü maske adresle AND'lenerek ağ ve host kısmı ayrılır. `/24` için 24 tane 1 ve 8 tane 0 vardır.
  - Alt ağ oluşturma: kurum servis sağlayıcıdan `/16` prefix alır. İlk 16 bite dokunamaz ama kalan 16 host bitini kendi içinde alt ağ ve host olarak bölebilir. Derste verilen üniversite örneğinde elektrik mühendisliği bölümüne `/18`, bilgisayar bilimine `/17`, sanata `/19` verilmiştir.
  - Alt ağ prefix uzunluğu kurumun prefix uzunluğundan büyük olmalıdır. Prefix büyüdükçe host kısmı küçülür: `/17` en çok, `/19` en az hosta yer verir.

- Toplama (aggregation) ve en uzun önek eşleşmesi (ekrandan, 01:00:00)
  - Toplama, birden çok prefix'i tek ve daha büyük bir prefix'te birleştirerek yönlendirme tablosunu küçültür.
  - Örnek: Londra router'ının arkasında Cambridge `192.24.0.0/21`, Oxford `192.24.16.0/20`, Edinburgh `192.24.8.0/22` vardır. Servis sağlayıcı New York'a bunların hepsini tek bir prefix olarak, `192.24.0.0/19` olarak duyurur.
  - Londra'ya gelen paket en uzun eşleşen prefix'e göre ilgili şehre gönderilir. Ters yönde gelen trafik de toplanarak çıkar. Böylece iki yönde de hızlanma olur.
  - **Longest matching prefix:** Bir adres birden çok prefix'le eşleşirse en uzun prefix'li (host kısmı en küçük olan) kayıt seçilir. Router'daki karşılaştırma biraz karmaşıklaşır ama toplanan adresler sorunsuz bölünür, bölünenler sorunsuz toplanır.

- NAT (Network Address Translation) (ekrandan, 01:05:00)
  - IPv4'ün temel sorunu 32 bitlik adres alanının (yaklaşık 4 milyar adres) dünyadaki bağlanma ihtiyacını karşılayamamasıdır. IPv6 yeterince hızlı yaygınlaşmayınca endüstri ara çözüm olarak NAT'ı bulmuştur.
  - İlk NAT: dış bacakta birkaç gerçek adres bloğu vardır. İçeriden dışarı çıkan her istek bu bloktaki boş bir adrese eşlenir. İçeride dünyanın başka yerinde kullanılan adresler yeniden kullanılabilir, çünkü içerideki adresler dışarı o hâliyle çıkmaz. Ama aynı anda dışarı çıkabilecek kişi sayısı dış adres sayısıyla sınırlıdır.
  - PAT (Port Address Translation): adres kaybını azaltmak için dış adresin yanına port numarası da eklenir. Bugün uygulanan budur, ama endüstri buna da NAT der.
    - Port, aynı hosttaki farklı taşıma katmanı uygulamalarını ayırt eden 16 bitlik sayıdır (işletim sistemindeki process ID'ye benzer). Bir ağ adresi $2^{16}$ farklı uygulamayı destekleyebilir.
    - Slayttaki örnek: içerideki paket `IP=10.0.0.1, port=5544`, NAT kutusundan sonra `IP=198.60.42.12, port=3344` olur. NAT kutusu eşlemeyi tabloya yazar, dönen cevabı tersine çevirerek içerideki hosta iletir.
    - Benzetme: dışarıya tek hattı olan, içeride birçok dahili hattı olan telefon santrali.
  - NAT katman yapısını çiğner: ağ katmanının işini görmek için taşıma katmanına ait port bilgisi kullanılır. Yanlış bir tasarımdır ama evlerde, ofislerde ve kampüslerde çok yaygındır.
  - Özel (private) adres blokları: A, B ve C sınıflarından ayrılmış `10`, `172.16` ve `192.168` ile başlayan bloklar yalnız iç ağlarda kullanılır. RFC ile duyurulduğu için router ve işletim sistemi üreticileri bu adresleri internette yönlendirmez. Kampüs içindeki router'lar ise bunları serbestçe yönlendirebilir.

- IPv6 (ekrandan, 01:20:00)
  - Hedefler: adres yetersizliğini çözmek (milyarlarca hostu desteklemek), yönlendirme tablosunu küçültmek, protokolü basitleştirmek, güvenliği protokolün organik parçası yapmak, hizmet türünü (type of service / differentiated services) daha iyi desteklemek, çoklu yayını kolaylaştırmak, mobil hostların adresi değişmeden dolaşmasını (roaming) sağlamak ve IPv4 ile bir arada yaşayabilmek.
  - Slayttaki 2011 notu: yayılım yavaş ve zahmetli olmuş, adresler bittiği için hızlanabilir. Hocaya göre aradan on yıl geçmesine rağmen değişen pek bir şey yok, NAT ile işler idare edildikçe bu yarım hâl sürecek.
  - Başlık alanları: Version, Diff. Serv., Flow label, Payload length (16 bit), Next header, Hop limit, Source address (16 bayt), Destination address (16 bayt). Yine 32 bitlik satırlara oturtulmuş ve big-endian'dır.
    - Flow label: akışları birbirinden ayırır. Router flow label ve differentiated services sınıfına bakarak pakete ne yapacağını bilir. Bunun dünya çapında çalışması için bütün router'ların bu bilgiyle yönetilmesi gerekir.
    - Next header: başlıktan sonra başka bir başlık olup olmadığını gösterir. Böylece eklenebilecek opsiyonel başlık sayısı IPv4'teki gibi IHL ile sınırlı değildir.
    - Header checksum kaldırılmıştır, çünkü bugün yerel, metropol ve geniş alan ağlarında paket kaybı olasılığı çok düşüktür.
    - En önemli değişiklik: adresler 32 bitten 128 bite çıkmıştır.
  - Uzantı başlıkları (extension headers): hop-by-hop (router'lara bilgi), destination, routing (gevşek kaynak yönlendirme: ziyaret edilmesi gereken router listesi, arada başkalarından da geçilebilir), fragmentation, authentication ve payload'ın şifrelenmesi.
  - Jumbo paketler: IPv4'te paket boyu 65 KB ile sınırlıdır ve identification alanı 16 bittir. Bu yüzden veri merkezlerindeki 40 ya da 100 Gbit/s hatlar doyurulamaz. IPv6 çok daha büyük "jumbo" paketlere izin verir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Network byte order big-endian'dır
  - IP big-endian bir işlemcide tasarlandığı için ağ bayt sırası big-endian'dır. Bugünkü işlemcilerin neredeyse hepsi little-endian olduğundan sürekli dönüşüm yapılır. Hoca bunu "üzerine basa basa" söylediğini belirtti.
- IP paketlerinin ilk baytı çoğunlukla `0x45`'tir
  - Version 4 ve IHL 5 (opsiyonsuz 20 baytlık başlık) olduğu için IP paketlerinin yüzde doksanından fazlasının ilk baytı `45`'tir.
- Header checksum yalnız başlığı korur
  - IP yalnız yönlendirme için gereken kendi başlık alanlarının doğruluğunu garanti eder, veriyi kontrol etmez. TTL her hop'ta değiştiği için checksum her router'da yeniden hesaplanır.
- Longest matching prefix unutulmamalı
  - Adresleri hiyerarşik olarak birleştirmek (aggregation) ve bölmek için IPv4'te en uzun önek eşleşmesinden yararlanılır. Hoca bunun "parçalama" diye anılmamasını, yoksa fragmentation ile karışacağını söyledi.
- NAT katmanlamayı çiğner
  - Taşıma katmanına ait port bilgisi ağ katmanında kullanılır. Tasarım olarak yanlış ama gerçek hayatta her yerde kullanılır.
- Evdeki "ADSL router" gerçek bir router değildir
  - Ev ağında yönlendirme yapılmaz. Cihaz bir uç bağlantı noktası ya da erişim noktası gibidir.

## Kısa Tekrar Notları

- İnternet, IP ile bir arada tutulan ağlar topluluğudur. Omurga en yoğun trafiği taşır.
- IPv4 başlığı en az 20 bayt (IHL=5), en çok 60 bayt (IHL=15). Opsiyon en fazla 40 bayt.
- Total length 16 bit: paket en çok 65.535 bayt.
- Fragment offset 13 bit, çünkü aynı 16 bitte 3 bayrak biti (kullanılmayan, DF, MF) var.
- TTL başta saniyeydi, şimdi hop sayısı. Her router 1 azaltır, 0'da paket atılır.
- Protocol alanı 8 bit: 256 farklı protokol.
- Header checksum 16 bit, yalnız başlık için. IPv6'da kaldırıldı.
- Network byte order = big-endian. Intel = little-endian.
- Sınıflar: A `0`, B `10`, C `110`, D `1110` (multicast), E `1111` (ayrılmış).
- Prefix `adres/L`: $L$ bit ağ, $32-L$ bit host. Maske kesintisiz 1'ler ve ardından 0'lar.
- Alt ağ prefix'i kurum prefix'inden uzun olmalı.
- Aggregation tabloyu küçültür. Yönlendirme longest matching prefix ile yapılır.
- Bugünkü NAT aslında PAT'tır: IP + port eşlemesi.
- Özel adres blokları: `10`, `172.16`, `192.168`. İnternette yönlendirilmez.
- IPv6: 128 bitlik adresler, sade başlık, uzantı başlıkları, jumbo paketler, yerleşik güvenlik.

## Detaylı Açıklamalar

- **Topoloji ve router'ın yeri.** Slayttaki dünya haritası, internetin düz bir ağ değil hiyerarşik bir ağlar ağı olduğunu gösterir. Uçlarda üretilen trafik bölgesel ya da ulusal ağlar üzerinden omurgaya çıkar, omurga üzerinden karşı uca iner. Bu yüzden omurga hatları en kalın, uç hatlar en incedir. Her seviyede birden fazla router ve birden fazla bağlantı olduğu için bir hat koptuğunda başka yoldan gidilebilir. Ev ağı ise tek bir dış bağlantıya sahiptir. Evde "router" diye anılan cihaz, bir tarafı dış ağa, öbür tarafı kablolu ya da kablosuz iç ağa bakan bir uç cihazdır. Birden fazla dış bağlantı arasında otomatik seçim yapmaz, bu iş elle yapılır.

- **IPv4 başlığının okunuşu.** Başlık 32 bitlik satırlar hâlinde düşünülür. İlk satırda Version, IHL, Differentiated Services ve Total length vardır. İkinci satır parçalamaya ayrılmıştır: Identification, üç bayrak biti ve 13 bitlik fragment offset. Üçüncü satırda TTL, Protocol ve Header checksum, dördüncü ve beşinci satırlarda kaynak ve hedef adresi bulunur. Böylece beş word, yani 20 bayt olur. Bu 20 bayt her IP paketinde zorunludur. Version 4 ve IHL 5 olduğundan paketlerin büyük çoğunluğunun ilk baytı onaltılık `45`'tir. IHL 6 ise bir, 7 ise iki opsiyon word'ü vardır. En çok 10 opsiyon word'ü olabilir.

- **Total length ve taşınabilecek veri.** Total length başlık ile verinin toplam bayt sayısıdır ve 65.535'i geçemez. Başlık 20 ile 60 bayt arasında değiştiği için taşınabilecek kullanıcı verisi opsiyonsuz başlıkta $65535-20=65515$, en uzun başlıkta $65535-60=65475$ bayttır.

- **TTL'nin dönüşümü.** RFC'de TTL saniye olarak tanımlanmıştı, yani bir paket en çok 255 saniye (4 dakika 15 saniye) yaşayabilirdi. Saniye cinsinden tutmak çok işlem gerektirdiği ve hostlarla routerlar arasında tam saat eşzamanlaması sağlanamadığı için alan hop sayısına dönüştürüldü. Paket 255 değeriyle çıkarsa en fazla 255 hop gidebilir, 256. hop'a gidemez.

- **Header checksum.** Başlıktaki 16 bitlik değerler sırayla birleştirilerek tek bir 16 bitlik değer elde edilir ve başlığa yazılır. Alıcı aynı işlemi checksum dahil yaptığında sonuç sıfır çıkarsa başlıkta hata yoktur. Başlıkta bir alan değiştiğinde checksum yeniden hesaplanır. TTL her router'da değiştiği için bu her hop'ta olur. Hoca, kayıp oranı çok düşük, fiber üzerine kurulu veri merkezi gibi kapalı ağlarda IP seviyesinde checksum'ın devre dışı bırakılabildiğini ve bunun hop-by-hop iletim hızını ciddi biçimde artırdığını söyledi.

- **Endianness.** Big-endian bir makinede 32 bitlik bir değerin en anlamlı baytı en düşük adreste durur. Little-endian makinede tersidir. Ağ üzerinde bit ve bayt düzeyinde işlem yapılacağı için karışıklık olmasın diye ağ bayt sırası sabit olarak big-endian kabul edilmiştir. Little-endian bir makine her alınan paketin çok baytlı alanlarını kendi sırasına, gönderirken de geri ağ sırasına çevirir. Bu dönüşüm makro ile yapılır.

- **Sınıflı adreslemeden prefix'e.** A, B ve C sınıflarında da aslında bloklar vardı, ama blok boyu sınıfa bağlı ve sabitti. Sınıfsız adreslemede blok boyu prefix uzunluğuyla serbestçe belirlenir. Hem eski sınıflı dağıtılmış adresler hem de yeni sınıfsız adresler prefix mantığıyla birlikte kullanılabilir. Bir kurum `/16` aldığında kalan 16 biti bölümlerine farklı uzunlukta alt ağlar olarak dağıtabilir. Her bölümün alt ağ prefix'i 16'dan uzundur.

- **Aggregation örneği.** Cambridge `/21`, Oxford `/20`, Edinburgh `/22` bloklarının hepsi `192.24.0.0/19` bloğunun içindedir. New York router'ı yalnız bu tek kaydı tutar. Londra router'ı ise üç ayrı kayıt tutar ve gelen paketi en uzun eşleşen kayda göre doğru şehre yollar.

- **NAT/PAT akışı.** İçerideki host `10.0.0.1:5544` kaynağıyla bir paket gönderir. NAT kutusu dış bacaktaki gerçek adres `198.60.42.12` ile o an boş bir port olan `3344`'ü bu bağlantıya ayırır, eşlemeyi tablosuna yazar ve paketin kaynağını değiştirir. Dışarıdan `198.60.42.12:3344`'e gelen cevap tablodan bulunur ve `10.0.0.1:5544`'e çevrilerek içeri verilir. Yalnız ağ katmanında uçtan uca bağlantı kurulacaksa bu artık NAT değil, sanal özel ağ (VPN) kurmak demektir.

- **IPv6 başlığı ve uzantılar.** IPv6 sabit başlığı sadeleştirilmiştir: checksum ve parçalama alanları yoktur, ek işlevler Next header ile zincirlenen uzantı başlıklarına taşınmıştır. Adresler 128 bittir. Jumbo paketler sayesinde yüksek hızlı veri merkezi hatları daha iyi doldurulabilir. Payload şifrelemesi ve kimlik doğrulama protokolün parçasıdır. Buna rağmen IPv4'ün çok yaygın olması geçişi yavaşlatmaktadır.

- **Ders sonrası not (checksum):** Hoca checksum'ı XOR'lamaya dayalı basit bir CRC hesabı gibi anlattı. IPv4 başlık checksum'ı büyük olasılıkla RFC 791'deki tanımıyla 16 bitlik word'lerin birler tümleyeni (one's complement) toplamının tümleyenidir. CRC değildir.
- **Ders sonrası not (veri uzunluğu):** Hoca en çok verinin $65535-20$, "en az" verinin $65535-60$ bayt olabileceğini söyledi. Doğrusu: $65535-20=65515$ bayt opsiyonsuz başlıkla taşınabilecek en büyük veridir, $65535-60=65475$ bayt ise başlık en uzun (60 bayt) olduğunda taşınabilecek en büyük veridir. Bu bir alt sınır değildir.
- **Ders sonrası not (fragment offset):** Hoca offset'in bayt cinsinden olduğunu söyledi. Fragment offset büyük olasılıkla 8 baytlık birimlerle ifade edilir (13 bit × 8 = 65.536 bayta kadar).
- **Ders sonrası not (IPv6 adres uzunluğu):** Altyazıda adreslerin "yirmi sekiz bite" çıkarıldığı geçiyor. Slayta göre doğrusu 128 bittir (ekrandan, 01:20:00).
- **Ders sonrası not (Next header):** Hoca Next header'ı bir sonraki başlığın konumunu (offset) veren alan gibi anlattı. Next header büyük olasılıkla bir sonraki başlığın türünü (uzantı başlığı ya da TCP/UDP gibi üst protokol) gösteren 8 bitlik bir koddur.
- **Ders sonrası not (sürüm numaraları):** Tek/çift sürüm kuralı hocanın yorumudur. IPv5 numarası büyük olasılıkla deneysel Internet Stream Protocol'e verilmiştir, IPv6'nın ön sürümü değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
