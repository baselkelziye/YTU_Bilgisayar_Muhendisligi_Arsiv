# Ders 2 Çalışma Özeti: Biyoenformatik Yazılımları, Bilgi Sistemlerinin Temelleri ve Verinin Bilgisayarda Gösterimi

## Genel Konular

- Biyoenformatik yazılımlarında iki kültür
  - Araçlar web tabanlı / grafik arayüzlü (GUI) araçlar ve komut satırı (CLI) araçları olarak ikiye ayrılır.
  - GUI araçları veri tabanlarına erişimden genom tarayıcılarına ve arayüzlü analiz programlarına kadar uzanır; programlama bilmeden veriyi gezmeyi ve incelemeyi sağlar (erişilebilirlik).
  - CLI araçları daha ileri analizler için kullanılır; çoğu Linux/Unix platformu için geliştirilir. Python, Biopython ve R bu tarafta yaygındır.
  - Ekrandaki tablodan örnekler (ekrandan, 00:15:00): bilgiye erişim (BioMart, Genome Workbench / EDirect), ikili hizalama (BLAST / BLAST+, Biopython, needle ve water (EMBOSS)), veri tabanı arama (DELTA-BLAST, Megablast / HMMER), çoklu hizalama (Pfam, MUSCLE / MAFFT), filogeni (MEGA / MrBayes), yeni nesil dizileme (Galaxy, SIFT, PolyPhen2 / SAMtools, tabix, VCFtools), RNA (RNAfam, tRNAscan).
- Araç kullanıcısı ve araç geliştiricisi
  - Biyoloji alanındaki araştırmacılar çoğunlukla araç kullanıcısıdır; bilgisayar mühendisleri ise araç geliştirici tarafında olmalıdır.
  - Amaç analiz yapmaksa hazır yazılım kullanmak yeterlidir; "tekerleği yeniden icat etmeye" gerek yoktur.
- Tekrarlanabilir araştırma ve dokümantasyon
  - Bilim birikimli ve ilerleyicidir; araştırma, hem araştırmacının hem başkalarının tekrarlayabileceği biçimde yapılmalıdır (ekrandan, 00:20:00).
  - İş akışı, veri tabanları ve yazılım iyi belgelenmeli; bilgisayardaki bilgi düzenli tutulmalı; veri başkalarına açık olmalı ve metaveriyle birlikte verilmelidir.
- Bilişimin temel kavramları
  - Bilgisayar: veriyi işleyen, saklayan, taşıyan ve bu işlemleri denetleyen sistem; bunlara işlemci, bellek, giriş/çıkış birimleri ve sistem bağlantısı (veri yolu) karşılık gelir.
  - Veri, enformasyon (information) ve bilgi (knowledge) ayrımı; informatik kelimesi enformasyon ve otomatik kelimelerinin birleşimidir.
  - Sistem, ortak bir amaç için birbirine bağlı parçaların düzenli bütünüdür; girdi, işlem, çıktı ve geri besleme (denetim) içerir.
  - Bilgi sisteminin bileşenleri: donanım, yazılım, insanlar, prosedürler ve veri.
- Sayısal (dijital) sistemler ve sayısallaştırma
  - Sayısal sistem ayrık girdiler ve ayrık iç durum alıp ayrık çıktılar üretir (ekrandan, 00:55:00).
  - Sürekli ve ayrık değişken farkı; verinin bilgisayarda saklanabilmesi için ayrıklaştırılması gerekir.
  - Tipik ölçüm sistemi: dönüştürücü, kuvvetlendirici, analog işleme, analog-sayısal dönüştürücü, saklama, işleme, gösterim (ekrandan, 01:15:00).
  - Analog-sayısal dönüşüm üç adımdır: örnekleme, nicemleme, ikili kodlama.
- Bilgisayarda büyüklük ölçüleri
  - Kilo, mega, giga gibi önekler hız için 10'un, bellek kapasitesi için 2'nin kuvvetlerini gösterir (ekrandan, 01:30:00).
- Veri türleri ve gösterim
  - Temel ayrım: niceliksel (sayısal) ve niteliksel (kategorik) veri. Nicelikler gösterilir (tamsayı, kayan nokta), nitelikler kodlanır.
  - Konumsal (basamak değerli) sayı sistemi, işaretsiz tamsayılar, ikiye tümleyen, IEEE-754 kayan nokta, ikili kodlar (BCD, ASCII, Unicode).
- Biyomedikal verinin doğası ve metaveri
  - Biyolojik nesnelerin özellikleri sayısal (kandaki kimyasal derişimi, tümör boyutu, pH) ya da yalnız adlandırılabilen niteliksel (gen transkripsiyonuyla üretilen protein, bir organın varlığı/yokluğu) olabilir (ekrandan, 02:45:00).
  - Metaveri, veri hakkında bilgi veren veridir; türleri ve örnekleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bilgisayar mühendisi araç kullanıcısı değil araç geliştiricisi olarak yetiştirilir
  - Mühendisin yalnız hazır araç kullanması, aldığı eğitim açısından kaynak israfıdır.
- Tekrarlanabilirlik bugünkü bilimsel çalışmanın en önemli kavramlarından biridir
  - Aynı veri ve yöntemle herkes aynı sonucu elde edebilmelidir; tekrarlanamayan makaleler bir sorundur.
- Veri enformasyon değildir
  - Veri yorumlanmamış ham olgu ve sayılardır; enformasyon işlenmiş, anlam kazanmış veridir; bilgi enformasyon, deneyim ve içgörünün birleşimidir.
- Kilo/mega/giga karışıklığı
  - Kapasite (bellek, disk, RAM, flash) için 2'nin kuvvetleri, hız ve diğer ölçüler için 10'un kuvvetleri kullanılır. "1 megabayt/s aktarım hızı" $10^6$ bayt/s demektir.
  - Hoca bu konunun deneyimli kişilerce bile sık karıştırıldığını, iş görüşmelerinde sorulabileceğini söyledi.
- Bütün modern bilgisayarlar işaretli tamsayılar için ikiye tümleyen sayı sistemini kullanır
  - İşaret-büyüklük gösterimi tarihsel nedenle öğretilir, bugün kullanılmaz.
  - İkiye tümleyende en anlamlı bit bir "işaret kodu" değildir; $-2^{n-1}$ ağırlıklı bir basamaktır. Sayı bu yüzden negatif olur.
  - İkiye tümleyen sayı sistemi ile ikiye tümleme (bitleri ters çevirip 1 ekleme) işlemi farklı şeylerdir.
- Bilgisayarda tek temel aritmetik işlem vardır: toplama
  - Çıkarma, çarpma ve bölme toplamaya indirgenebilir.
- Nicelik gösterilir, nitelik kodlanır
  - Renk, karakter, tarih gibi nitelikler dönüştürülmez, kodlanır. BCD bir dönüşüm değil kodlamadır.
- İşlenen verinin biçimini bilmek gerekir.

## Kısa Tekrar Notları

- Biyoenformatik yazılımları: GUI/web tabanlı ve komut satırı araçları.
- Biyoenformatik yazılımlarının çoğu Linux için geliştirilir; Python ve R yaygındır.
- Araştırma tekrarlanabilir olmalı, iş akışı ve veri belgelenmeli, veri metaveriyle verilmeli.
- Bilgisayar: işleme (işlemci), saklama (bellek), taşıma (G/Ç), denetim ve bunları bağlayan veri yolu.
- Veri, yorumsuz ham olgudur; enformasyon, yorumlanmış veridir; bilgi = enformasyon + deneyim + içgörü.
- Kullanışlı veri: amaca uygun, eksiksiz, doğru, zamanında, ucuz ve doğru biçimde olmalıdır.
- Sistem: girdi, işlem, çıktı, geri besleme; parçalar birbirine bağlıdır.
- Sürekli değişkenin her zaman noktasında değeri vardır; ayrık değişkenin yalnız bazı zaman noktalarında değeri vardır.
- A/D dönüşümü: örnekleme, nicemleme, kodlama. $N$ nicemleme seviyesi için $\log_2 N$ bit gerekir.
- Shannon örnekleme teoremi: örnekleme frekansı en az sinyalin en yüksek frekansının iki katı olmalıdır.
- Algılayıcı (sensör) fiziksel büyüklüğü elektriksel sinyale, eyleyici (aktüatör) elektriksel sinyali fiziksel büyüklüğe çevirir.
- Kilo: $10^3$ ya da $2^{10}=1024$; mega: $10^6$ ya da $2^{20}$. Hızda 10'un, kapasitede 2'nin kuvveti.
- $n$ bit işaretsiz aralık: $0$ ile $2^n-1$; ikiye tümleyen aralık: $-2^{n-1}$ ile $2^{n-1}-1$.
- $-11$, 5 bit ikiye tümleyende $10101$, $+11$ ise $01011$.
- IEEE-754 tek duyarlık: 1 işaret, 8 bit kaydırılmış üs (kayma 127), 23 bit kesir. $25.75 = \text{0x41CE0000}$.
- $M$ öğeyi kodlamak için gereken en az bit: $n = \lceil \log_2 M \rceil$.
- BCD: her ondalık basamak 4 bitle kodlanır; $(57)_{10} = (0101\ 0111)_{BCD}$.
- Metaveri türleri: tanımlayıcı, yönetimsel (teknik), koruma, haklar, yapısal; işaretleme dilleri.

## Detaylı Açıklamalar

- **İki kültür ve araç seçimi:** Biyoenformatik araçlarının bir bölümü web sayfası ya da grafik arayüz üzerinden çalışır ve biyolojik bilimlerde programlama öğrenmeden kullanılabildiği için yaygındır. Komut satırı araçları ise ileri kavramların uygulandığı, otomatikleştirilebilen araçlardır ve çoğunlukla Linux/Unix ortamında çalışır. Hoca bilgisayar mühendislerinin doğal olarak komut satırı ve geliştirme tarafında olduğunu, ancak amaç yalnız bir analiz yapmaksa hazır yazılım kullanmanın doğru olduğunu belirtti. BLAST ikili hizalama için kullanılan bir araç örneği olarak anıldı.
- **Öğrenme önerileri:** Plan yapmak, seçici olmak, çalışma ortamını düzenlemek, arka plan okumalarını yapmak, alıştırma ve ödevleri yapmak, başkalarına ulaşmak, kazanımları belgelemek ve öğrenilebilecekler konusunda gerçekçi olmak.
- **Tekrarlanabilirlik ve dokümantasyon:** Bir çalışmada sunulan sonuç, aynı prosedürü ve aynı veriyi kullanan herkes tarafından yeniden üretilebilmelidir. Bunun için iş akışı belgelenmelidir; belgeleme bazen kod yazmak kadar zaman alır ama hem kişiye hem iş arkadaşlarına yardımcı olur. Bilgisayardaki bilgi düzenli tutulmalı (veri tabanı kavramı), veri başkalarına açık olmalı ve metaveriyle (veriyi açıklayan veri) birlikte verilmelidir. Örneğin bir sinyal dosyasının başında örnekleme frekansı, kayıt zamanı ve uzunluk gibi bilgiler bulunur.
  <!-- BELİRSİZ: 00:20:00-00:25:00 arasında altyazı anlamsız ve tekrar satırlarından oluşuyor; bu aralıktaki tekrarlanabilir araştırma slaytlarının anlatımı alınamadı. -->
- **Veri, enformasyon, bilgi:** Bir noktadan geçen araçları sayıp "100 araç geçti" demek veridir; EKG cihazından alınan zaman serisi ya da bir markette satılan ürün sayıları da veridir. Bu sayımlar haftanın her günü yapılıp "pazartesi trafik hafif, salı yoğun" gibi bir yoruma varılırsa enformasyon elde edilir. Bilgi, enformasyonun deneyim ve içgörüyle birleşimidir.
- **Sistem ve bilgi sistemi:** Sınıf örneğinde sıralar, sandalyeler, bilgisayarlar ve öğrenciler bir sınıf sistemi oluşturur; aynı eşyalar bir depoya yığılırsa sınıf sistemi olmaz. Sistemin özü parçaların birbirine düzenli biçimde bağlı olmasıdır. Bilgi sistemi, kurumların bilgiyi saklama, taşıma, düzenleme ve işleme yollarıdır ve bir bilgisayardan fazlasıdır: donanım (kalem ve kâğıt gibi düşük teknolojili araçlar dahil), yazılım, insanlar, prosedürler ve veri.
- **Sürekli ve ayrık:** Sürekli bir değişkenin zaman eksenindeki her noktada bir değeri vardır; ayrık değişkenin yalnız bazı zaman noktalarında değeri vardır. Sürekli bir sinyalde hem değer hem zaman ekseninde sonsuz bilgi bulunduğundan, sınırlı kaynaklı bilgisayarda saklanamaz. Bu yüzden sayısallaştırmanın ilk adımı ayrıklaştırmadır ve bilgisayarın her girdisi ayrık olmalıdır.
- **Ses örneği ve ölçüm zinciri:** Ses, hava moleküllerinin basınç altında hareketiyle oluşan dalgadır. Mikrofon (akustik dönüştürücü) bunu elektriksel sinyale çevirir; sinyal kuvvetlendirilir, süzülür ve analog-sayısal dönüştürücüye verilir. Dönüştürücü bu aşamada örnekler, $N$ seviyeye nicemler (örneğin 8 seviye) ve $\log_2 N$ bitle kodlar. Oynatma için sayısal-analog dönüştürücü ve hoparlör (eyleyici) kullanılır. Projektör, ekranlar ve elektrikli motorlar da eyleyicidir. Örnekleme ve nicemleme bilgi kaybına yol açar (nicemleme hatası), ama kalan bilgi anlamak için yeterlidir.
- **Büyüklük ölçüleri (ekrandan, 01:30:00):**

  | Önek | 10'un kuvveti | 2'nin kuvveti |
  |---|---|---|
  | Kilo (K) | $10^3$ | $2^{10}$ |
  | Mega (M) | $10^6$ | $2^{20}$ |
  | Giga (G) | $10^9$ | $2^{30}$ |
  | Tera (T) | $10^{12}$ | $2^{40}$ |
  | Peta (P) | $10^{15}$ | $2^{50}$ |

  Hangi kuvvetin kastedildiği ölçülen şeye bağlıdır. 1 kilohertz hiçbir zaman $2^{10}$ değildir; 1 kilobayt bellek ise $2^{10}$ bayttır. Bellek erişim süresi (ms, µs, ns) ve transistör akımları gibi küçük ölçüler de 10 tabanlıdır.
- **Konumsal sayı sistemi:** İnsan ve bilgisayar aynı mantığı kullanır: her basamağın bir ağırlığı vardır. Ondalıkta 3546 = 3 bin + 5 yüz + 4 on + 6 bir (ekrandan, 01:45:00). İkilikte ağırlıklar 1, 2, 4, 8, ...; kesir tarafında 1/2, 1/4, 1/8, ... olur. İşaretsiz tamsayılar adres ve indis gibi negatif olmayan büyüklükler için kullanılır.
- **İkiye tümleyen (ekrandan, 01:55:00 ve 02:00:00):** İşaret-büyüklük gösteriminde $11 = 1011$ önüne bir işaret biti alır; bu yöntem bugün kullanılmaz. İkiye tümleyende $\pm 11$ için 5 bit gerekir. Ağırlıklar $-2^4, 2^3, 2^2, 2^1, 2^0$ olur: $+11 = 01011$, $-11 = 10101 = -16 + 4 + 1$. En anlamlı bit 1 olduğunda sayı otomatik olarak negatiftir, çünkü o basamağın ağırlığı $-16$'dır. Avantajları: işlemlerde işaret denetimi gerekmez, sıfırın tek gösterimi vardır.
- **Tek aritmetik işlem:** Toplama doğrudan yapılır; çıkarma ikinci sayının ikiye tümleyeni alınıp toplanarak, çarpma ardışık toplamayla, bölme ardışık çıkarmayla (yani yine toplamayla) yapılır.
- **Kayan nokta (ekrandan, 02:15:00 ve 02:20:00):** $25.75 = 00011001.110_2 = 1.1001110 \times 2^4$. İşaret biti 0, kaydırılmış üs $4 + 127 = 131 = 1000\,0011$, kesir $100\,1110\,0000\,0000\,0000\,0000$. Sonuç: $0\ 10000011\ 10011100000000000000000 = \text{0x41CE0000}$. Değer formülü $(-1)^S \times 1.F \times 2^{E-127}$. Üs 255 ve kesir 0 sonsuzu, üs 255 ve kesir sıfırdan farklı NaN'ı gösterir. Çift duyarlık 64 bittir, üs 11 bit ve kayma $2^{10}-1 = 1023$'tür. Biçim bilindiği sürece gömülü sistemlerde 16 ya da 20 bitlik özel kayan nokta biçimleri tanımlanabilir.
  - Ders sonrası not: Slayttaki açılımda "$1.10^3 + 1.10^1$" yazıyor; doğrusu $1\cdot 2^4 + 1\cdot 2^3 + 1\cdot 2^0 + 1\cdot 2^{-1} + 1\cdot 2^{-2} = 25.75$'tir (ekrandan, 02:15:00).
  - Ders sonrası not: Hoca çift duyarlıkta kesrin 53 bit olduğunu söyledi; saklanan kesir 52 bittir, gizli 1 biti ile duyarlık 53 bit olur.
- **Niteliklerin kodlanması:** Siyah-beyaz bir resim satır ve sütunlardan oluşan bir matristir; her hücre pikseldir. İki renk için $\log_2 2 = 1$ bit yeter (beyaz 0, siyah 1 ya da tersi); 16 renk için 4 bit gerekir. Bu bir dönüşüm değil kodlamadır. $M$ öğe için en az $n = \lceil \log_2 M \rceil$ bit gerekir. Tarihler de bir başlangıç günü 0 kabul edilip her gün bir artırılarak tamsayıyla kodlanır; başlangıçtan önceki tarihler negatif olur. BCD her ondalık basamağı 4 bitlik ikilik karşılığıyla kodlar: $(57)_{10} = (0101\ 0111)_{BCD}$ (ekrandan, 02:35:00); bu, 57'nin ikilik karşılığından ($111001$) farklıdır.
  - Ders sonrası not: Hoca tarih başlangıcı olarak 1 Ocak 1960'ı emin olmadan andı ve kontrol edilmesini söyledi. Excel büyük olasılıkla 1 Ocak 1900'ü 1 numaralı gün olarak kullanır; 1 Ocak 1960 başlangıcı büyük olasılıkla SAS gibi başka yazılımlara aittir.
- **Biyomedikal veri ve metaveri:** Biyoloji ve tıp kitaplarındaki fotoğraflar (iki boyutlu), diyagramlar, çizimler, kimyasal formüller ve betimlemeler temel veri türlerinin karışımıdır. Metaveri; tanımlayıcı (kaynağı bulmak ve anlamak için), yönetimsel ya da teknik (dosyaları kaydetmek ve işlemek için), koruma (uzun süreli yönetim), haklar (fikri mülkiyet) ve yapısal (parçalar arası ilişki) olarak sınıflanır; işaretleme dilleri de metaveriyi içerikle birleştirir. Örnekler: verinin oluşturulma yolu, amacı, zamanı ve tarihi, oluşturanı, ağdaki konumu (ekrandan, 02:50:00). Veri dosyalarında bu bilgiler genellikle dosyanın başındaki bir başlık bölümünde bulunur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
