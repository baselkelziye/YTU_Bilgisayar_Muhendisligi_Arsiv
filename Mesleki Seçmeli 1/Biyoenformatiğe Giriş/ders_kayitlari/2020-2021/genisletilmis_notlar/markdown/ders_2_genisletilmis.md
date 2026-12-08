# Ders 2 Genişletilmiş Notu: Biyoenformatik Yazılımları, Bilgi Sistemlerinin Temelleri ve Verinin Bilgisayarda Gösterimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Biyoenformatik yazılımlarında iki kültür
- 2. Öğrenme önerileri ve tekrarlanabilir araştırma
- 3. Bilişimin temel kavramları: bilgisayar, veri, enformasyon, bilgi
- 4. Sistem, bilgi sistemi ve sayısal sistem
- 5. Sürekli ve ayrık; sinyalin sayısallaştırılması
- 6. Bilgisayarda kapasite ve hız ölçüleri
- 7. Veri türleri ve sayıların gösterimi
- 8. Kayan nokta sayılar (IEEE-754)
- 9. Niteliklerin kodlanması
- 10. Biyomedikal verinin doğası ve metaveri
- Örnek Sorular

## 1. Biyoenformatik yazılımlarında iki kültür

Ders, bir önceki derste başlanan biyoenformatik yazılımları konusuyla açıldı. Biyoenformatikle uğraşanların çoğu **araç kullanıcısıdır**; bazıları zamanla **araç geliştiricisine** dönüşür. Hoca, gerçek anlamda araç geliştiren kişilerin büyük ölçüde bilgisayar mühendisleri olduğunu bir kez daha vurguladı.

Biyoenformatik yazılımları iki "kültür" altında sınıflanır (ekrandan, 00:05:00):

- **Web tabanlı ya da grafik kullanıcı arayüzlü (GUI) araçlar:** Biyoenformatikle ilgili web sayfalarında çok sayıda bulunur ve çoğu açık erişimlidir. Yalnız bir veri tabanına erişim sağlayan sayfalardan genom tarayıcılarına ve arayüzlü analiz yazılımlarına kadar geniş bir yelpazeye yayılır.
- **Komut satırı (CLI) araçları:** Daha ileri kavramların uygulandığı araçlardır. Python, Biopython ve R bu tarafta kullanılır; geliştirmeler genellikle komut satırında çalışacak programlar biçiminde yapılır.

Hoca, komut satırı işlemlerinde rahat olan biri için Linux'un en iyi seçenek olduğunu, Windows'ta da komut satırı kullanılabileceğini ama bunun pek yaygın olmadığını söyledi. Programcıların genellikle grafik arayüzle ilgilenmediğini, bilgisayar mühendislerinin de doğal olarak komut satırı tarafına yakın durduğunu ekledi. Bununla birlikte amaç yeni bir şey geliştirmek değil yalnız bir analiz yapmaksa, "tekerleği yeniden icat etmeye" gerek yoktur; hazır yazılım kullanılmalıdır.

### 1.1 Web tabanlı araçların sağladığı erişilebilirlik

Genom tarayıcıları dinamik veriyi görselleştirmeyi, belli ölçüde düzenlemeyi ve anotasyon eklemeyi sağlar. Bu araçların temel katkısı **erişilebilirliktir**: kullanıcı programlama yapmadan veriyi gezebilir ve inceleyebilir. Bu yüzden özellikle biyolojik bilimlerde çalışan ve programlama öğrenmek zorunda kalmak istemeyen araştırmacılar bu araçları yoğun biçimde kullanır.

### 1.2 Komut satırı araçları ve Linux

Komut satırı araçlarının çoğu Linux ya da Unix platformları için geliştirilir. Bu araçlarla çalışmak için Python gibi dillerin bilinmesi gerekir; hoca Python'un çok yeni olmasa da biyoenformatikte en popüler dil olduğunu, R'nin de yaygın kullanıldığını söyledi. Bu dönem derste Python'a da yer verileceğini, uygun yerlerde aynı işin Python ile nasıl yapılabileceğini göstermeye çalışacağını belirtti.

### 1.3 GUI ve CLI yazılım örnekleri

Hoca ekranda konu başına web tabanlı ve komut satırı yazılımlarını listeleyen bir tablo gösterdi ve şimdilik bunların ne olduğuyla uğraşılmaması gerektiğini, bunların yalnız araç adları olduğunu söyledi (ekrandan, 00:15:00):

| Konu | Web tabanlı ya da GUI | Komut satırı |
|---|---|---|
| Bilgiye erişim | BioMart, Genome Workbench | EDirect |
| İkili hizalama | BLAST | BLAST+, Biopython, needle (EMBOSS), water (EMBOSS) |
| BLAST | BLAST | BLAST+ |
| Veri tabanı arama | DELTA-BLAST, Megablast | HMMER |
| Çoklu hizalama | Pfam, MUSCLE | MAFFT |
| Filogeni | MEGA | MrBayes |
| Kromozomlar | Galaxy | geecee (EMBOSS), isochore (EMBOSS) |
| Yeni nesil dizileme | Galaxy, SIFT, PolyPhen2 | SAMTools, tabix, VCFtools |
| RNA | RNAfam, tRNAscan | (yok) |

Örneğin BLAST, ikili hizalama (pairwise alignment) yapmayı sağlayan bir araçtır; ikili hizalama ilerleyen haftalarda ayrıca işlenecektir.

> **Hocanın vurgusu:** Bilgisayar mühendisleri araç kullanıcısı değil, çalıştıkları sektör bağlamında araç yapıcısı olarak yetiştirilir. Böyle eğitilmiş birinin yalnız araç kullanıcısı olarak kalması bir kaynak israfıdır.

Hoca, derleyicinin de bir araç sayılabileceğini ve bir şey yapmak için onu kullanmak gerektiğini, ama kastettiği ayrımın bu olmadığını ekledi.

## 2. Öğrenme önerileri ve tekrarlanabilir araştırma

### 2.1 Programlama ve biyoenformatik öğrenmek için öneriler

Hoca, sistem analizi ve tasarımı ya da yazılım mühendisliği derslerinden tanıdık olabilecek bazı önerileri hatırlattı:

- Bir plan yapın ve seçici olun.
- Öğrenme ortamınızı düzenleyin.
- Arka plan okumalarını yapın.
- Gerekiyorsa alıştırmaları ve ödevleri yapın.
- Avantajları değerlendirin ve başkalarına ulaşın.
- Kazanımlarınızı belgeleyin.
- Ne öğrenebileceğiniz konusunda gerçekçi beklentiler kurun.

### 2.2 Tekrarlanabilir araştırma

Slayttaki iki ilke şöyledir (ekrandan, 00:20:00): bilim doğası gereği birikimli ve ilerleyicidir; web tabanlı ya da komut satırı araçlarından hangisi kullanılırsa kullanılsın, araştırma hem araştırmacının kendisi hem de başkaları tarafından **tekrarlanabilir** biçimde yürütülmelidir.

Hoca bu cümlenin basit göründüğünü, ama önemli olanın tekrarlanabilirlik kavramı olduğunu söyledi. Bir akademisyen makale yazar, deney yapar, veri kullanır, algoritma geliştirir ve sonuç verir. Sunulan her şey tekrarlanabilir olmalıdır: o çalışmada anlatılan prosedürü izleyen ve aynı veriyi kullanan herkes aynı sonucu üretebilmelidir. Hoca sonucu yeniden üretilemeyen makalelerle karşılaşılabildiğini belirtti.

<!-- BELİRSİZ: 00:20:00-00:25:00 arasında altyazı anlamsız Türkçe cümleler ve sayı tekrarlarından oluşuyor; bu aralıktaki tekrarlanabilir araştırma slaytlarının anlatımı alınamadı. 00:25:00 karesinde yalnız "A workflow should be well documented" maddesi görünüyor. -->

### 2.3 Dokümantasyon ve verinin düzeni

Bir iş akışı iyi belgelenmelidir (ekrandan, 00:25:00). Hoca, belgelemeye bazen kod yazmaya harcanan kadar zaman harcandığını, ama bunun hem kişinin kendisine hem de bir kurumda birlikte çalıştığı iş arkadaşlarına yardımcı olduğunu, deneyimli şirketlerin bunu zorunlu tuttuğunu söyledi.

İşi kolaylaştırmak için bilgisayarda saklanan bilgi iyi düzenlenmelidir; bu, veri tabanı kavramıdır. Hoca bir bilgisayar mühendisinin veri tabanı konusunda çok iyi olması gerektiğini, verinin mühendisliğin çekirdek konularından biri olduğunu belirtti.

Veri başkalarına açık olmalıdır ve bunun için veriyle birlikte **metaveri**, yani veriyi açıklayan veri verilmelidir. Bir analiz programı veri ürettiğinde veri dosyasının ilk bölümü ya da ona ayrılmış bir kısmı verinin doğasını anlatır. Örneğin veri bir sinyalse örnekleme frekansı, en yüksek frekans, kayıt zamanı ve uzunluk gibi bilgiler burada yer alır. Metaveri en az veri kadar önemli olabilir. Kullanılan veri tabanları ve yazılımlar da belgelenmelidir.

## 3. Bilişimin temel kavramları: bilgisayar, veri, enformasyon, bilgi

Hoca bundan sonraki slaytların hemen her derste kullandığı genel slaytlar olduğunu, bazı öğrenciler için tekrar niteliği taşıdığını, ama bu kavramları her bilgisayar kullanıcısının bilmesi gerektiğini düşündüğü için hızlıca geçeceğini söyledi.

### 3.1 Bilgisayar nedir?

Bilgisayarlar sayısal sistemlerdir; daha özel olarak bir bilgisayar **veri işleyen bir sistemdir**. İşlevsel açıdan bir şeye bilgisayar denmesi için:

- veriyi işlemesi (hesaplama),
- veriyi saklaması,
- veriyi taşıması (iletişim),
- ve bu işlemleri denetlemesi gerekir.

Bu işlevlere karşılık gelen yapısal bileşenler şunlardır:

- İşleme için **işlemci**,
- Saklama için **bellek**,
- Taşıma için **giriş/çıkış birimleri**,
- Bu üç bölümü birbirine bağlayan **sistem bağlantısı** (temelde bir veri yolu sistemi).

Bu dört işlevden üçü doğrudan veriyle ilgilidir: veri işleme, veri saklama, veri taşıma. Yani verinin kendisi hesaplamanın konusudur.

### 3.2 Veri, enformasyon ve bilgi

Hoca "veri nedir?" diye sordu.

**Soru:** Veri nedir? **Cevap:** Bir öğrenci "enformasyon" diye cevap verdi; hoca bunun doğru olmadığını, verinin enformasyon olmadığını söyledi. Kısaca veri **işlenmemiş enformasyondur**: herhangi bir yorum yapılmamış her türlü rakam, sayı ya da işlem kaydıdır.

Hocanın örnekleri:

- Belli bir noktadan geçen araçları saymak ve "100 araç geçti" demek veridir. Yorum yoktur, yalnız sayım vardır.
- Bir EKG cihazından kaydedilen zaman serisi, yani değişen bir sinyal veridir.
- Bir markette satılan ürünlerin sayısı ve fiyatları veridir; rafta kalan miktarı bilmeden yalnız satış sayısını bilirsiniz.

Veri işlendiğinde bir **işleme aşaması** girer: girdi veri, ortada işleme, çıktıda enformasyon. Buna göre **enformasyon, işlenmiş veridir**: kullanıcı için anlam taşıyacak biçimde yorumlanmış veri. Araç sayma örneğinde sayım haftanın her günü belirli bir zaman aralığında yapılırsa o noktanın durumu hakkında fikir edinilir: "pazartesi çok yoğun değil", "salı daha çok araç geçiyor, salı günü özel bir şey var" gibi yorumlar enformasyondur.

**Bilgi (knowledge)** ise enformasyon, deneyim ve içgörünün birleşimidir.

### 3.3 İnformatik kelimesi

Hoca önemli kavramların dilsel kökenini de vermeyi sevdiğini söyledi. **İnformatik**, "enformasyon" ve "otomatik" kelimelerini birleştiren bir terimdir ve enformasyonu işleme, yönetme ve paylaşma ile ilgili her şeyin bilimi ve uygulamasıdır. Bazı ülkelerde bilgisayar mühendisliği bölümü yerine informatik okulu ya da bölümü bulunur; örneğin Almanya'da informatik bölümü bilgisayar bilimi ya da bilgisayar mühendisliği anlamına gelir. "-ics" eki ekonomi, dilbilim, optik gibi bilim dallarını adlandırmak için kullanılır.

<!-- BELİRSİZ: 00:39:51-00:40:24 arasında Whisper informatik kelimesinin birleşimini "information ve mathematics" diye yazmış, 00:41:53'te ise "information ve automatics" geçiyor; ikincisi esas alındı. -->

### 3.4 Kullanışlı verinin koşulları

Hoca, öğrencilerin her durumda veri işleyeceği için verinin bazı önemli özelliklerini sıraladı. Kullanışlı olması için veri (ekrandan, 00:45:00):

- belirli amaca uygun olmalıdır: toplanan veri amacınıza hizmet etmelidir;
- eksiksiz olmalıdır (istatistiksel veri analizi dersinde verinin eksik olması durumunda ne yapılacağı konuşulmuştu);
- doğru olmalıdır;
- zamanında olmalıdır: karar verildikten sonra gelen verinin değeri yoktur;
- ucuz olmalıdır;
- doğru biçimde (formatta) olmalıdır. Hoca veri biçiminin önemli olduğunu ve bilgisayardaki veri biçimlerinin dersin ilerisinde ele alınacağını söyledi.

Aynı ölçütler enformasyon için de geçerlidir: doğru enformasyonu almak ve enformasyonu doğru almak önemlidir.

## 4. Sistem, bilgi sistemi ve sayısal sistem

### 4.1 Sistem kavramı

Biyolojik sistem, bilgisayar sistemi, sınıf sistemi gibi ifadeler sık kullanılır; bu yüzden sistemin ne olduğu bilinmelidir. Sistem, genel olarak **belirli bir amacı gerçekleştiren bütünleşik öğeler kümesidir**: parçaları ya da bileşenleri düzenli bir biçimde birbirine bağlanmış bir topluluktur. Önemli olan parçaların birbirinden bağımsız olmaması, birbirleriyle ilişkili olmasıdır.

Hocanın örneği sınıf sistemidir. Bir sınıfta sıralar, sandalyeler, bilgisayarlar ve öğrenciler vardır; çevrim içi derste de hoca, öğrenciler, bilgisayarlar ve sunum yazılımı aynı sistemin üyeleridir. Sıraları, sandalyeleri, bilgisayarları ya da projektörleri alıp bir depoya yığarsanız bu bir sınıf sistemi olmaz; olsa olsa bir depolama sistemi denebilir. Sistemi sistem yapan, birden çok parçanın ortak bir hedef için birlikte çalışmasıdır. Sistemler büyük, karmaşık ya da küçük olabilir.

Bir sistemin girdileri, işlemleri ve çıktıları vardır; en genel ve en eksiksiz hâliyle bir de **geri beslemesi (denetimi)** bulunur.

### 4.2 Bilgi sistemi ve bileşenleri

Bilgi sistemi, kurumların enformasyonu saklama, taşıma, düzenleme ve işleme yollarıyla ilgilidir. Bilgisayarlarda da veriyi işleyip enformasyon çıkarırız, ama bir bilgi sistemi bir bilgisayardan fazlasıdır. Bilgi sistemini gerçekleştiren bileşenler (ekrandan, 00:50:00):

- **Donanım:** bilgisayar ve ağ donanımı gibi fiziksel araçlar, ama aynı zamanda kalem ve kâğıt gibi düşük teknolojili şeyler.
- **Yazılım:** donanım için komutlar.
- **İnsanlar.**
- **Prosedürler:** insanlar için talimatlar.
- **Veri ya da veri tabanları.**

Bunlar birlikte bilgi teknolojisi altyapısını ve bilgi sistemini oluşturur.

### 4.3 Sayısal sistem

Tanım sayısal sistemlere daraltıldığında: sayısal sistem, bir ayrık enformasyon kümesini (girdiler) ve ayrık iç enformasyonu (sistem durumu) alıp bir ayrık enformasyon kümesi (çıktılar) üreten sistemdir (ekrandan, 00:55:00). Sayısal sistemin en önemli özelliği her şeyin **ayrık** olmasıdır.

## 5. Sürekli ve ayrık; sinyalin sayısallaştırılması

### 5.1 Sürekli ve ayrık

**Soru:** Ayrık (discrete) nedir? **Cevap:** Bir öğrenci "sürekli olmayan" dedi. Hoca bunun bir olumsuzlama olduğunu, "sürekli nedir?" diye sorulunca da "ayrık olmayan" denirse hâlâ bir açıklama yapılmamış olacağını söyledi ve önce sürekliyi tanımladı.

Tek boyutlu bir değişkenin iki ekseni vardır: zaman ekseni ve değişken ekseni. Zamanla değişen bir değişken için zaman eksenindeki **her noktada** değişkenin karşılık gelen bir değeri varsa değişken **süreklidir**. Değişkenin karşılık gelen değeri yalnız **bazı zaman noktalarında** varsa, diğer zamanlarda yoksa değişken **ayrıktır**.

Shannon'ın yaygınlaştırdığı enformasyon kuramı açısından bakılırsa: hem değer ekseninde hem zaman ekseninde sonsuz sayıda nokta, yani sonsuz enformasyon varsa bu süreklidir.

### 5.2 Neden ayrıklaştırırız?

**Soru:** Veriyi neden ayrıklaştırmak isteriz? **Cevap:** Bir öğrenci "veriyi bilgisayarda saklayabilmek için" dedi; hoca kısa cevabın bu olduğunu onayladı.

Bilgisayarın kaynakları sınırlıdır ve bilgisayar sonsuz miktarda enformasyonu saklayamaz. Felsefi olarak düşünüldüğünde, akla gelebilecek en kısa zaman aralığında bile sürekli bir değişkende sonsuz enformasyon vardır; bu enformasyon ne saklanabilir ne işlenebilir. Saklamak ve işlemek için sayısallaştırmak gerekir ve sayısallaştırmanın ilk adımı **ayrıklaştırmadır**. Bu yüzden bir bilgisayar sistemine giren her girdi ayrık, çıktı da ayrık olmalıdır.

> **Hocanın vurgusu:** Genelde işlerin nasıl olduğunu biliriz ama "neden" soruları göz ardı edilir. Bu temel kavramlar her zaman hatırlanmalıdır.

### 5.3 Sinyal ve tipik ölçüm sistemi

Bilgisayarın nihai girdisi elbette ayrık değildir, ama saklanan ve işlenen veri ayrık ve sayısal olmalıdır: girdi analog olabilir, saklanmadan önce sayısala çevrilmelidir. Sinyal, bir kaynaktan gelen ve içinde gizli bir enformasyon taşıyan değişkendir; bu enformasyonu çıkarmak için sinyal sayısala çevrilip işlenir.

Ekranda gösterilen tipik ölçüm sisteminin blokları sırasıyla şöyledir (ekrandan, 01:15:00):

- Bilgisayar dışında:
  - Fizyolojik ya da dış enerji (girdi)
  - Dönüştürücü (transducer)
  - Kuvvetlendirici / dedektör
  - Analog sinyal işleme
- Bilgisayar içinde:
  - Analog-sayısal dönüştürücü
  - Sinyal saklama ya da tamponlama
  - Sinyal işleme
  - Gösterim (display), ardından çıktı

Hoca şema üzerinde analog dalga biçiminin A/D dönüştürücü girişine geldiğini, çıkışında ise ikilik sayılara dönüştüğünü kalemle gösterdi (ekrandan, 01:20:00).

### 5.4 Ses örneği: dönüştürücüler

Hoca konuyu basitleştirmek için bir ses işleme sistemini örnek aldı: girdi akustik enerji olarak ses, çıktı yine akustik ses. Arada bilgisayar vardır ama veri saklanıp işlenmeden önce sayısala çevrilmelidir.

Akustik sinyal, basınç uygulandığında havadaki moleküllerin hareket etmesiyle oluşan fiziksel bir değişkendir; bu hareket ses dalgalarını oluşturur. Ses dalgaları bir **dönüştürücü** ile elektriksel sinyale çevrilir.

**Soru:** Akustik dönüştürücüye ne denir? **Cevap:** Mikrofon. Mikrofon akustik sinyali alıp elektriksel sinyale çeviren bir dönüştürücüdür.

Dönüştürücü bir enerji dönüştürme aygıtıdır ve iki türü vardır:

- **Algılayıcı (sensör):** fiziksel bir büyüklüğü alıp elektriksel sinyale çevirir. Mikrofon bir algılayıcıdır. Algılayıcının çıktısının elektriksel olması önemlidir, çünkü bilgisayar elektrikle çalışır ve her şeyin önce elektriksel sinyale çevrilmesi gerekir.
- **Eyleyici (aktüatör):** elektriksel sinyali alıp fiziksel bir büyüklüğe çevirir. Hoparlör, projektör, ekranlar ve elektrikli bir otomobili süren elektrik motorları eyleyicidir.

Algılayıcı ve eyleyici, çalışma ilkeleri birbirinin tersi olan iki dönüştürücü türüdür.

> **Ders sonrası not:** Altyazıda hocanın algılayıcı için "elektriksel büyüklüğü elektriksel sinyale", eyleyici için "elektriksel sinyali elektriksel büyüklüğe" çevirir dediği yazıyor. Bunlar büyük olasılıkla Whisper ya da dil sürçmesidir; 01:20:12'deki tanıma göre doğrusu algılayıcının fiziksel büyüklüğü elektriksele, eyleyicinin elektriksel enerjiyi fiziksel büyüklüğe çevirmesidir.

Mikrofondan sonra sinyal kuvvetlendirilir ve süzülür, ardından **analog-sayısal dönüştürücüye** (A/D) verilir. Oynatma tarafında ise **sayısal-analog dönüştürücü** (D/A) sayısal veriyi analog sinyale çevirir ve bu sinyal bir hoparlöre (eyleyici) uygulanır.

### 5.5 Analog-sayısal dönüşümün üç adımı

A/D dönüştürücü analog bir sinyali sayısal sinyale çevirir; bilgisayarda bakıldığında bu, ikilik sayı dizileri olarak görünür. Üç adım vardır:

1. **Örnekleme (ayrıklaştırma):** Belirli zaman noktalarında ölçüm alınır, iki zaman noktası arasındaki değerler atılır. Analog sinyal ayrık hâle gelir; sonsuz enformasyon sonlu sayıda ayrık örneğe dönüşür.
2. **Nicemleme:** Örnekler zamanda sonlu sayıdadır ama genlik açısından hâlâ sonsuz duyarlıktadır; bu hâliyle de bilgisayarda saklanamaz. Genlik aralığı belirli sayıda seviyeye bölünür; örneğin aralık 8 seviyeye bölünürse her örnek bu 8 değerden birini alır. Böylece sonlu sayıda örnek, sonlu duyarlıkla elde edilir.
3. **Kodlama:** Nicemlenmiş değerler ikilik kodlara çevrilir. $N$ nicemleme seviyesi varsa gereken bit sayısı $\log_2 N$'dir. 8 seviye için $\log_2 8 = 3$ bit gerekir (ara adım eklendi).

Sonuçta elde edilen sayısal veri, bilgisayarda işlenen ve yalnız ikilik sayıların işlenmesinden ibaret olan veridir.

### 5.6 Örnekleme teoremi ve bilgi kaybı

Örnekleme teoreminin ayrıntıları dersin kapsamı dışındadır, ama hoca temel ilkeyi verdi: örnekleme sonucunda yararlı enformasyonu koruyabilmek ve sinyali yeniden kurabilmek için Shannon örnekleme teoremine göre **örnekleme frekansı, sinyalin en yüksek frekansının en az iki katı olmalıdır**.

Örneklemeyle enformasyonun büyük kısmı kaybolur. Bu açıdan bilgisayar sistemlerindeki her şey bir **temsildir**; gerçek şeylerin oldukça kaba bir temsili. Yine de örneklemeden sonra kalan enformasyon anlamamız için yeterlidir. Nicemlemede de enformasyon kaybolur; bu kayba **nicemleme hatası** denir. Örnekleme ve nicemleme gerçek veriyi bir miktar bozar.

## 6. Bilgisayarda kapasite ve hız ölçüleri

Hoca, çok deneyimli kişilerin bile hata yaptığı bir konuya geçti. Bilgisayar sisteminin başarımı iki ayrı ölçüyle ifade edilir: hız (yürütme süresi) ve kapasite (bellek boyutu). Hız ve diğer başarım ölçüleri için genellikle **10'un kuvvetleri**, saklama kapasitesi için **2'nin kuvvetleri** kullanılır. Bunlar iki farklı büyüklüktür, ama ikisi için de aynı kısaltmalar kullanılır (ekrandan, 01:30:00):

| Önek | Okunuşu | 10'un kuvveti | 2'nin kuvveti |
|---|---|---|---|
| Kilo (K) | bin | $10^3$ | $2^{10}$ |
| Mega (M) | milyon | $10^6$ | $2^{20}$ |
| Giga (G) | milyar | $10^9$ | $2^{30}$ |
| Tera (T) | trilyon | $10^{12}$ | $2^{40}$ |
| Peta (P) | katrilyon | $10^{15}$ | $2^{50}$ |

Slayttaki ilke: bir ölçünün 10'un kuvvetini mi 2'nin kuvvetini mi gösterdiği, neyin ölçüldüğüne bağlıdır.

Örneğin kilo ondalıkta $10^3 = 1000$, ikilikte ise $2^{10} = 1024$'tür. 1 kilohertz derken kimse $2^{10}$'u kastetmez; ama 1 kilobayt söz konusu olduğunda bazen $10^3$ sanılır, oysa $2^{10}$'dur.

> **Hocanın vurgusu:** Kilo, mega ve giganın ne anlama geldiği ezbere bilinmelidir. Hoca bu konunun deneyimli kişilerce bile karıştırıldığını, mezuniyetten sonra bir iş görüşmesinde bu soruya yanlış cevap vermenin işi kaybettirebileceğini söyledi.

### 6.1 Sınıfta sorulan soru: 1 megabaytlık aktarım hızı

Hoca şu soruyu sordu: bir bilgisayardaki veri yolunun aktarım hızı 1 megabayttır. Burada kastedilen (A) $10^6$ bayt mı, yoksa (B) $2^{20}$ bayt mı? Sohbetten gelen cevapların çoğu $2^{20}$ idi. Hoca doğru cevabın $10^6$ olduğunu söyledi.

Gerekçe: Söz konusu olan 1 megabaytı **saklamak** değil, **aktarmaktır**. Aktarım hızı, bir saniyede 1 milyon baytın aktarılması anlamına gelir ve hızla ilgili bir ölçüdür. Kapasiteyle ilgili olsaydı 2'nin kuvveti kullanılırdı.

Hoca, yalnız bellek kapasitesini (yazmaç, sabit disk, RAM ya da flash) belirtirken ikilik tabana dayandığı için 2 tabanının kullanıldığını, diğer bütün ölçülerin 10 tabanlı olduğunu tekrarladı. Örneğin transistör boyutları, transistördeki akımlar ve bellek erişim süresi gibi küçük ölçüler 10 tabanlı kesirli öneklerle verilir: eski bellekler mikrosaniye, günümüz bellekleri nanosaniye düzeyinde erişim süresine sahiptir.

## 7. Veri türleri ve sayıların gösterimi

### 7.1 Temel veri türleri

**Soru:** Bir bilgisayar sisteminde ne tür verileri temsil ederiz? **Cevap:** Bir öğrenci "0 ve 1" dedi. Hoca bunun en temel gerçek olduğunu, bilgisayarda her şeyin ikilik olduğunu, ama sorduğunun bu olmadığını söyledi: soru, neyi temsil ettiğimizdi. Örnek olarak araç sayısı ya da renk temsil edilmek istenebilir.

İki temel veri türü vardır:

- **Niceliksel (sayısal) veri:** sayılabilen büyüklükler. Bilgisayardaki temel türleri tamsayı ve kayan noktalı sayıdır (float).
- **Niteliksel (kategorik) veri:** karakter, renk, zaman gibi sayılamayan her şey.

Nicelikleri temsil etmek için **dönüşüm**, nitelikleri temsil etmek için **kodlama** kullanılır.

### 7.2 Konumsal sayı sistemi

Bilgisayar ve insan aynı sayı gösterimini kullanır: **konumsal (basamak değerli, ağırlıklı) sayı sistemi**. Sayıyı göstermek için belirli sayıda sembol ve her biri belirli bir ağırlığa sahip konumlar vardır.

Ondalıkta 0'dan 9'a kadar on sembol kullanılır. 3546 sayısı üç bin, beş yüz, dört on ve altı birdir (ekrandan, 01:45:00):

$$3546 = 3\cdot 10^3 + 5\cdot 10^2 + 4\cdot 10^1 + 6\cdot 10^0$$

Kesir tarafında ağırlıklar $1/10, 1/100, \ldots$ olur. Bütün modern bilgisayarlar da bu sistemi kullanır, yalnız ağırlıklar farklıdır: taban 2 olduğu için tam kısımda ağırlıklar sağdan sola $1, 2, 4, 8, 16, 32, 64, \ldots$, kesir kısmında $1/2, 1/4, 1/8, \ldots$ şeklindedir. Hoca Türkçede bunlara "birler basamağı, ikiler basamağı, dörtler basamağı" dendiğini hatırlattı.

Ondalık bir sayının ikiliğe çevrilmesi daha önceki derslerde ayrıntılı işlendiği için tekrar edilmedi. İkilikte yalnız iki sembol vardır ve sayılar bu iki sembolün birleşimiyle gösterilir.

### 7.3 İşaretsiz tamsayılar

$n$ bitlik işaretsiz bir ikilik tamsayının her biti 0 ya da 1 olabilir ve gösterilebilen aralık $0$ ile $2^n - 1$ arasıdır. Bu tür veri bilgisayarda özellikle **adresler ve indisler** için kullanılır: iki adres arasında ara değer ya da negatif adres yoktur.

### 7.4 İşaretli tamsayılar: ikiye tümleyen sayı sistemi

Günlük aritmetikte negatif sayılar da gerekir. Mantık devreleri ya da ayrık matematik derslerinde birkaç sayı sistemi geleneksel olarak işlenir, ama bütün bilgisayar sistemleri pozitif ve negatif tamsayıları göstermek için tek bir sistem kullanır.

**Soru:** Bilgisayarlar işaretli tamsayılar ve aritmetik işlemler için hangi sayı sistemini kullanır? **Cevap:** İkiye tümleyen (two's complement) sayı sistemi. Bütün sayısal bilgisayarlarda aritmetik işlemler bu sisteme dayanır.

Bir öğrenci cevabı "ikiye tümleme yöntemi" olarak verdi. Hoca burada bir ayrım yaptı: **ikiye tümleme bir mantık işlemidir** (bitleri ters çevirip 1 eklemek); **ikiye tümleyen ise tamsayıları, negatifler dahil, temsil eden bir sayı sistemidir**. İkiye tümleme işlemi bazı durumlarda kullanılır, ama ikiye tümleyen gösterimi bundan tamamen farklı bir kavramdır.

**Soru:** İşaretli bir ikilik tamsayının negatif mi pozitif mi olduğunu nasıl anlarsınız? Hoca bu sorunun da iş görüşmelerinde sorulabilecek "hileli" bir soru olduğunu, genellikle yanlış cevaplandığını söyledi.

**İşaret-büyüklük gösterimi:** Klasik öğretimde önce işaret-büyüklük gösterimi anlatılır, çünkü anlaması kolaydır. İkilik sayının, örneğin $1011$'in, önüne en anlamlı bit olarak bir işaret biti eklenir. $1011 = 8 + 2 + 1 = 11$'dir; işaret biti 1 ise sayı $-11$, 0 ise $+11$ olur (ekrandan, 01:55:00). Hoca, sorulduğunda çoğu kişinin aklına bu gösterimin geldiğini, ama günümüzde hiçbir bilgisayarın bu gösterimi kullanmadığını, yalnız tarihsel nedenlerle öğretildiğini söyledi.

**İkiye tümleyende $\pm 11$:** Hoca ikiye tümleyende 11'i göstermek için kaç bit gerektiğini sordu. Bir öğrenci 5 bit dedi, gerekçe olarak da 4 bitin sayı, 1 bitin işaret için olduğunu söyledi. Hoca bit sayısının doğru, gerekçenin yanlış olduğunu belirtti. Öğrenci $-11$'i bulmak için 11'in bitlerini ters çevirip 1 eklediğini söyleyince hoca bunun ikiye tümleme işlemi olduğunu, kendi göstermek istediği temel noktanın bu olmadığını açıkladı.

İkiye tümleyende 5 bitlik bir sayının basamak ağırlıkları şöyledir (ekrandan, 02:00:00):

| Basamak | 4 | 3 | 2 | 1 | 0 |
|---|---|---|---|---|---|
| Ağırlık | $-2^4 = -16$ | $2^3 = 8$ | $2^2 = 4$ | $2^1 = 2$ | $2^0 = 1$ |
| $+11$ | 0 | 1 | 0 | 1 | 1 |
| $-11$ | 1 | 0 | 1 | 0 | 1 |

- $+11 = 01011 = 8 + 2 + 1$.
- $-11 = 10101$. Hoca bunu şöyle kurdu: en anlamlı bit 1 olunca ağırlığı $-16$ gelir; 11'e ulaşmak için geri kalan bitlerin $5$ etmesi gerekir: $5 = 4 + 1$, yani $0101$. Sonuç $-16 + 4 + 1 = -11$.

Temel fark şudur: işaret-büyüklük gösteriminde 4 bit sayıyı, 1 bit işaret **kodunu** taşır. İkiye tümleyende ise en anlamlı bit bir kod değil, ağırlığı $-2^{n-1}$ olan bir basamaktır. En anlamlı bit 1 olduğunda sayı bu ağırlık yüzünden **kendiliğinden negatif** olur.

> **Hocanın vurgusu:** Bütün modern bilgisayarlar, bütün hesaplamalarında bu sayı sistemine dayanır. İkiye tümleyen sistemi öğretilse de akılda kalan, anlaması kolay olan işaret-büyüklük gösterimidir. Hoca bir işveren olsaydı bu soruyu soracağını söyledi.

$n$ bitlik ikiye tümleyende gösterilebilen aralık:

$$-2^{n-1} \;\le\; x \;\le\; 2^{n-1} - 1$$

5 bit için bu aralık $-16$ ile $15$ arasıdır (ara adım eklendi). Avantajları: işlemlerde işaret denetimi gerekmez, çünkü bu bir koda değil gösterime dayanır; sıfırın tek bir gösterimi vardır.

### 7.5 Bilgisayarda kaç temel aritmetik işlem vardır?

**Soru:** İlkokulda dört temel işlem öğretilir: toplama, çıkarma, çarpma, bölme. Bilgisayarda kaç temel aritmetik işlem vardır? **Cevap:** Bir. Hoca bunu daha önce de anlattığını, unutulmaması gerektiğini söyledi.

Bunun nedeni ikiye tümleyen sayı sistemidir:

- **Toplama:** İki ikiye tümleyen sayı doğrudan toplanır.
- **Çıkarma:** İkinci sayının ikiye tümleyeni alınır ve toplanır.
- **Çarpma:** Ardışık toplamayla yapılır ($m \times n$, $m$'nin $n$ kez toplanmasıdır).
- **Bölme:** Ardışık çıkarmayla yapılır; çıkarma da toplamayla gerçekleştirildiği için sonuçta yine toplamadır.

Dolayısıyla toplama işlemi olan bir makine diğer bütün aritmetik işlemleri yapabilir; bunlar için ayrı komutlar zorunlu değildir. Hoca aynı mantığın mantık işlemleri için de geçerli olduğunu söyledi.

> **Ders sonrası not:** Hoca mantık işlemleri için "XOR varsa diğer bütün işlemler gerçekleştirilebilir" dedi. XOR tek başına evrensel bir kapı değildir; tek başına bütün mantık işlemlerini kurabilen kapılar NAND ve NOR'dur.

## 8. Kayan nokta sayılar (IEEE-754)

<!-- BELİRSİZ: 02:04:32-02:15:00 arası ders arası; altyazı yalnız tekrar satırlarından oluşuyor. 02:15:00'te anlatım kayan nokta konusunun ortasından devam ediyor; arayla ilgili bir kayıp olup olmadığı anlaşılamıyor. -->

### 8.1 Sabit noktadan kayan noktaya

Ondalık kayan nokta gösterimi taklit edilerek "melez" bir ikilik kayan nokta sayısı kurulur (ekrandan, 02:15:00):

1. Önce tam kısmı kesir kısmından ayırmak için bir "ikilik nokta" kullanılır ve sabit noktalı gösterim elde edilir:

$$00011001.110_2 = 1\cdot 2^4 + 1\cdot 2^3 + 1\cdot 2^0 + 1\cdot 2^{-1} + 1\cdot 2^{-2} = 16 + 8 + 1 + 0.5 + 0.25 = 25.75$$

2. Sonra ikilik nokta "kaydırılır": sayı $1.\text{xxx}$ biçimine gelene kadar nokta 4 basamak sola kaydırılır ve üstel gösterim elde edilir: $1.1001110 \times 2^4$. Noktadan sonraki kısım **mantis (kesir)**, 2'nin kuvveti **üstür**.

> **Ders sonrası not:** Slayttaki açılımda "$1.2^4 + 1.10^3 + 1.10^1 + \ldots$" yazıyor. $10^3$ ve $10^1$ terimleri yanlıştır; doğru açılım yukarıdaki gibi $1\cdot 2^3$ ve $1\cdot 2^0$ terimlerini içerir. Toplam, slayttaki sonuçla aynı biçimde $25.75$'tir.

### 8.2 32 bitlik tek duyarlık biçimi

Programlama dillerinde bir değişken `float` olarak tanımlandığında kullanılan biçim budur:

| Alan | Bit sayısı | Açıklama |
|---|---|---|
| İşaret ($S$) | 1 | 0 ise pozitif, 1 ise negatif |
| Kaydırılmış üs ($E$) | 8 | Gerçek üs + 127 |
| Kesir ($F$, mantis) | 23 | Normalleştirilmiş sayının noktadan sonraki kısmı |

Kayma miktarı, üs alanı $n = 8$ bit için $2^{n-1} - 1 = 2^7 - 1 = 127$'dir. Hoca bunun neden yapıldığının ayrıntısına girmedi. Gösterilen sayı:

$$x = (-1)^S \times 1.F \times 2^{E - 127}$$

$S = 0$ ise $(-1)^0 = 1$, $S = 1$ ise $-1$ olur. Baştaki 1 yazılmaz, çünkü sayı zaten normalleştirilmiştir. Bu gösterim çok büyük ve çok küçük sayıları belirli bir hatayla gösterebilir; nicemleme hatası ve duyarlık sınırı burada da vardır. Tek duyarlıklı bir sayı bellekte 4 bayt, yani 4 bellek konumu kaplar.

### 8.3 Örnek: 25.75'in kayan nokta gösterimi

Ekrandaki örnek (ekrandan, 02:20:00):

- Verilen: $25.75$.
- İkiliğe çevirme: $25.75 = 00011001.110_2$.
- Normalleştirme: $1.1001110 \times 2^4$.
- İşaret biti: $0$ (pozitif).
- Normalleştirilmiş mantis (23 bit): $100\ 1110\ 0000\ 0000\ 0000\ 0000$ (kalan bitler sıfırla doldurulur).
- Kaydırılmış üs: $4 + 127 = 131 = 1000\ 0011_2$.
- Sonuç:

$$25.75 \Rightarrow 0\ \ 1000\,0011\ \ 100\,1110\,0000\,0000\,0000\,0000 \Rightarrow \text{0x41CE0000}$$

Hoca, bir programda 25.75 yazıp `float` tanımlı bir değişkene atadıktan sonra ilgili bellek konumuna bakılırsa bu ikilik sayının görüleceğini söyledi.

Kural gereği gösterilen özel değerler:

- **Sonsuz (+ ve −):** üs $= 255$ ($1111\ 1111$) ve kesir $= 0$.
- **NaN (sayı değil):** üs $= 255$ ve kesir $\neq 0$.

### 8.4 Çift duyarlık ve özel biçimler

Tek duyarlık yeterli değilse programlamada `double` olarak geçen **çift duyarlık** kullanılır: 64 bit (8 bayt), en anlamlı bit işaret, kaydırılmış üs 11 bit, kayma miktarı $2^{10} - 1 = 1023$.

> **Ders sonrası not:** Hoca çift duyarlıkta kesrin 53 bit olduğunu söyledi. Saklanan kesir alanı 52 bittir ($1 + 11 + 52 = 64$); gizli baştaki 1 biti ile birlikte duyarlık 53 bit olur.

Bu da yetmezse genişletilmiş çift duyarlık ya da 128 bitlik biçimler vardır. Biçim bilindiği sürece yazılımla bir fonksiyon yazılarak çok daha fazla bitli bir kayan nokta gösterimi bile kurulabilir; pratikte gerekmese de mümkündür. Gömülü bir ortamda kayan nokta kullanılmak istenirse 32 bit yerine 16 ya da 20 bit gibi özel bir biçim tanımlanabilir: üs ve kesir alanlarının bit sayıları belirlenerek standart tamsayı gösteriminden çok daha geniş aralıklı bir sayı sistemi elde edilir.

### 8.5 Üç temel biçim

Programlama dillerinde yüzlerce veri biçimi vardır, ama sayıların gösterimi söz konusu olduğunda hepsi üç temel türe dayanır: işaretsiz tamsayı, ikiye tümleyen tamsayı ve kayan nokta. Kayan nokta aritmetiği de dahil, aritmetik işlemler ikiye tümleyen işlemlere dayanır; bu aritmetiğin nasıl gerçekleştirildiği bilgisayar organizasyonu dersinin konusudur.

> **Hocanın vurgusu:** Asıl mesaj şudur: üzerinde çalıştığınız verinin biçimini bilmelisiniz.

## 9. Niteliklerin kodlanması

### 9.1 Renk ve pikseller

Niteliklerin, yani kategorik verinin gösterimi için birçok seçenek vardır. Hoca sayısal olmayan basit bir örnekle başladı: renk. Grafik ve resim göstermek için bilgisayarlarda renk gösterimi çok yaygın kullanılır. Renk çok boyutlu bir veridir ve bir nicelik değil bir niteliktir; bu yüzden bir koddur, sayı değildir.

**Soru:** İki renkli (siyah-beyaz) bir ekranda gösterilecek bir resmin bellekteki veri yapısı nedir? **Cevap:** İki boyutlu bir veridir, yani bir matristir. Ekran dikdörtgen biçimindedir ve resim bu dikdörtgen biçimde gösterilir. Satırlar ve sütunlar vardır, bunların kesişimlerinde hücreler bulunur.

**Soru:** Bu hücrelerin teknik adı nedir? **Cevap:** Piksel (picture cell, resim hücresi). Renkler piksel başına gösterilir.

**Soru:** Her piksel için iki renk varsa kaç bit gerekir? **Cevap:** Bir bit. Piksel beyazsa 0, siyahsa 1 atanır (ya da tersi; bunu işletim sistemi, kullanıcı ya da programcı belirler). Burada sayı dönüştürülmemiş, **kodlanmıştır**.

Hesap basittir: gösterilecek öğe sayısının 2 tabanında logaritması alınır. İki renk için $\log_2 2 = 1$ bit, 16 renk için $\log_2 16 = 4$ bit gerekir; her piksel 4 bitle gösterilir.

Ekrandaki tanımlar (ekrandan, 02:25:00 ve 02:30:00): $n$ ikilik basamak (bit) verildiğinde **ikilik kod**, temsil edilen öğeler kümesinden $2^n$ ikilik sayının bir alt kümesine yapılan eşlemedir. $M$ öğeyi bir ikilik kodla göstermek için gereken en az bit sayısı $n$, belirli bir ilişkiyi sağlar.

<!-- BELİRSİZ: "Number of Bits Required" slaytındaki ilişki karede henüz açılmamış; derste söylenen log2 kuralı yazıldı. Standart biçimi büyük olasılıkla 2^n >= M > 2^(n-1), yani n = ceil(log2 M) şeklindedir. -->

<!-- BELİRSİZ: 02:27:28-02:27:52 arasında altyazı bozuk ve anlamsız; renk kodlamasıyla ilgili bu kısa bölüm alınamadı. -->

Hoca ASCII, karakter, dizgi gibi daha birçok kodlama örneği olduğunu söyledi.

### 9.2 Tarihlerin kodlanması

**Soru:** Excel'de bir hücreye tarih yazıldığında (örneğin gün/ay/yıl biçiminde 10/3/2021) bellekte hangi sayının görülmesi beklenir? Derste cevap gelmedi; hoca açıkladı.

Tarih ve zaman pek çok programda kullanılan, çok yaygın bir kavramdır ve ikilik sayılarla gösterilebilmesi için bir şekilde kodlanması gerekir. Bu kodlama hocanın deyişiyle "garip"tir: bir başlangıç tarihi referans alınıp 0 sayılır, ertesi gün 1 olur ve her gün bir artar. Yazılan tarih için başlangıçtan itibaren sayılan değer arka planda saklanır; tarih başlangıçtan önceyse sayı negatif olur. Hoca başlangıç olarak 1 Ocak 1960'ı andı, ama emin olmadığını ve kontrol edilmesi gerektiğini söyledi.

> **Ders sonrası not:** Excel'in Windows sürümü büyük olasılıkla 1 Ocak 1900'ü 1 numaralı gün kabul eder (gün seri numarası). 1 Ocak 1960'ı 0 kabul eden sistemler de vardır (büyük olasılıkla SAS bunlardan biridir). Hangi başlangıcın kullanıldığı yazılıma göre değişir.

### 9.3 Kodların diğer kullanımları ve BCD

Kodlar yalnız nitelikleri göstermek için değil, veri iletişiminde hata bulmak için ya da güvenli iletişim için kriptolojide de kullanılır. Hoca kriptolojinin arkasında bildiğimiz cebirden farklı çalışan ilginç bir matematik olduğunu belirtti.

İlginç bir örnek **ikilik kodlu ondalıktır (BCD)**. 8421 BCD gösteriminde her ondalık basamak 4 bitlik saf ikilik karşılığına çevrilir. Bu, ondalık basamaklar için en basit ve en sezgisel ikilik koddur ve ikilik sayıyla aynı 2'nin kuvvetlerini kullanır, ama yalnız 0'dan 9'a kadar ilk on değeri kodlar (ekrandan, 02:35:00).

Örnek: $(57)_{10} \rightarrow (?)_{BCD}$

- 5 → $0101$
- 7 → $0111$
- Sonuç: $(57)_{10} = (0101\ 0111)_{BCD}$

Hoca bunun bir **kodlama** olduğunu, bir gösterim ya da dönüşüm olmadığını vurguladı. 57'nin ikilik sayıya **dönüşümü** ($111001_2$, ara adım eklendi) bundan farklıdır. Kod ile sayı gösterimi arasındaki fark budur.

Hata bulma kodları, ASCII karakter kodları ve Unicode da bu tür kodlardır. Bunların hepsi ikilik olarak gerçekleştirilir ve işlenen verinin türü her zaman bilinmelidir.

## 10. Biyomedikal verinin doğası ve metaveri

Hoca son bölümde biyoenformatikte verinin genel görünümüne geçti ve bazı kavramları önemli bulduğu için bilerek tekrar ettiğini söyledi. Bu bölümün öğrenme hedefleri: moleküler biyolojinin temelleri hakkında genel bir anlayış kazanmak, moleküler veri tabanı türlerini tanımlayabilmek, gerektiğinde bu veri tabanlarına erişip veriyi indirebilmek ve işleyebilmek, erişim numaraları (accession number) ve tanımlayıcıları tanımak, genom tarayıcılarını kullanabilmek.

### 10.1 Biyomedikal verinin biçimleri

Biyomedikal verinin çeşitli biçimleri ele alınırken daha önce verilen temel veri türleri hatırlanmalıdır. Tipik bir biyoloji ya da tıp kitabında şunlar bulunur:

- Fotoğraflar (iki boyutlu veri, görüntü),
- Diyagramlar (çoğu durumda bir boyutlu, üzerinde birkaç değişken bulunan),
- Teknik ya da biyolojik çizimler,
- Kimyasal formüller ve bileşimler,
- Çok sayıda metin betimleme.

Bunlar temel veri türlerinin bir karışımıdır. Hoca temel türlere bu yüzden dikkat çektiğini söyledi: üst düzeydeki bütün veri türleri ya bu temel türlerden biridir ya da onların birleşimidir.

### 10.2 Biyolojik nesnelerin özellikleri

Biyoenformatik moleküler biyolojiyle uğraştığı için hücre, organ, doku, sıvı ve kimyasal bileşik gibi biyolojik varlıkların özellikleri ve aralarındaki ilişkiler söz konusudur. Biyolojik nesnelerin bazı özellikleri (ekrandan, 02:45:00):

- **Sayısal (nicelikler):**
  - Kandaki belirli kimyasalların derişimi. Hoca kan tahlili sonucunda verilen kâğıttaki sayısal büyüklükleri örnek verdi.
  - Bir tümörün boyutu.
  - Bir hücre, doku, organ ya da vücut sıvısındaki pH (asitlik derecesi).
- **Yalnız adlandırılabilen, nicelenemeyen nitelikler:**
  - Gen transkripsiyonuyla üretilen protein(ler).
  - Bir organizmada bir organın varlığı ya da yokluğu.
  - Bir organın durumu (hastalıklı, hastalıksız ya da hafif hastalıklı) ve bir organın parçalarının adları gibi, adı olan ama sayısal değeri olmayan özellikler.

Sayısal büyüklükler **dönüşümle** gösterilir, nitelikler ise **kodlanır**.

### 10.3 Metaveri

Metaveri, başka bir veriyi betimleyen ve onun hakkında bilgi veren veri kümesi için kullanılan terimdir. Hoca bunun ayrı ve büyük bir konu olduğunu, yalnız özetleyeceğini söyledi. Metaveri türleri:

- **Tanımlayıcı metaveri:** bir kaynağı bulmak ya da anlamak için kullanılır.
- **Yönetimsel metaveri:** teknik metaveri olarak da bilinir; dosyaları kaydetmek ve işlemek (render) içindir.
  - **Koruma metaverisi:** dosyaların uzun süreli yönetimi için yönetimsel metaveridir.
  - **Haklar metaverisi:** içeriğe bağlı fikri mülkiyet hakları.
- **Yapısal metaveri:** bir kaynağın parçalarının birbirleriyle ilişkisini verir.
- **İşaretleme dilleri:** metaveriyi ve diğer yapısal ya da anlamsal özellikleri içeriğin içine yerleştirir; bu yüzden metaveri kavramı altında da sınıflanabilir.

Ekrandaki tanım (ekrandan, 02:50:00): metaveri, verinin bir ya da birden fazla yönü hakkında bilgi sağlayan veridir; veri hakkındaki temel bilgileri özetlemek ve belirli bir veriyi izlemeyi ve onunla çalışmayı kolaylaştırmak için kullanılır. Örnekler:

- Verinin oluşturulma yolu,
- Verinin amacı,
- Oluşturulma zamanı ve tarihi,
- Verinin oluşturucusu ya da yazarı,
- Verinin oluşturulduğu bilgisayar ağındaki konum.

Hoca, bir çalışma yapıp veri oluşturan herkesin en azından bu bilgilerin bir bileşimini veriye eklemesi gerektiğini, böylece verinin ne olduğunun her zaman hatırlanabileceğini söyledi. Bu bilgiler kâğıda yazılabilir, ama genellikle veri dosyasının başında bir **başlık (header)** oluşturularak buraya yazılır, ardından veri kümesinin örnekleri gelir. Bir veri dosyası açıldığında bu bilgiler genellikle dosyanın en başında, bazen sonunda bulunur; bu, dosyanın hangi biçimde oluşturulduğuna bağlıdır.

## Örnek Sorular

**1. (derste sözlü, 00:35:07)** Veri nedir?

> **Cevap (derste verildi):** Veri, işlenmemiş enformasyondur: yorum yapılmamış her türlü rakam, sayı ya da işlem kaydı. Örneğin bir noktadan geçen araç sayısı, bir EKG kaydı, bir markette satılan ürün sayıları. Veri enformasyon değildir; enformasyon, anlam kazanacak biçimde yorumlanmış veridir.

**2. (derste sözlü, 00:51:25)** Ayrık (discrete) nedir? Sürekli nedir?

> **Cevap (derste verildi):** Zaman eksenindeki her noktada değişkenin bir karşılığı varsa değişken süreklidir. Değişkenin yalnız bazı zaman noktalarında değeri varsa, diğer zamanlarda yoksa ayrıktır.

**3. (derste sözlü, 00:55:29)** Veriyi neden ayrıklaştırırız?

> **Cevap (derste verildi):** Bilgisayarda saklayabilmek ve işleyebilmek için. Bilgisayarın kaynakları sınırlıdır; sürekli bir sinyalde en kısa zaman aralığında bile sonsuz enformasyon vardır.

**4. (derste sözlü, 01:13:15)** Akustik sinyali elektriksel sinyale çeviren dönüştürücüye ne denir?

> **Cevap (derste verildi):** Mikrofon. Mikrofon bir algılayıcıdır (sensör).

**5. (derste sözlü, 01:28:17)** Bir veri yolunun aktarım hızı 1 megabayttır. Bu (A) $10^6$ bayt mı, (B) $2^{20}$ bayt mı anlamına gelir?

> **Cevap (derste verildi):** (A) $10^6$. Söz konusu olan saklama değil aktarımdır; saniyede 1 milyon bayt aktarılır. Hız ölçülerinde 10'un, bellek kapasitesinde 2'nin kuvvetleri kullanılır.

**6. (derste sözlü, 01:36:23)** Bir bilgisayar sisteminde ne tür veriler temsil edilir?

> **Cevap (derste verildi):** İki temel tür: niceliksel (sayısal; tamsayı ve kayan nokta) ve niteliksel (kategorik; karakter, renk, zaman gibi). Nicelikler dönüşümle gösterilir, nitelikler kodlanır.

**7. (derste sözlü, 01:48:21)** Bilgisayarlar işaretli tamsayılar ve aritmetik işlemler için hangi sayı sistemini kullanır?

> **Cevap (derste verildi):** İkiye tümleyen sayı sistemi.

**8. (derste sözlü, 01:50:00)** İşaretli bir ikilik tamsayının negatif mi pozitif mi olduğunu nasıl anlarsınız?

> **Cevap (derste verildi):** İkiye tümleyende en anlamlı bitin ağırlığı $-2^{n-1}$'dir. Bu bit 1 ise sayı bu negatif ağırlık yüzünden kendiliğinden negatiftir. En anlamlı bit bir işaret kodu değil, bir basamaktır.

**9. (ekrandan, 01:55:00 ve 02:00:00)** İkiye tümleyende $\pm 11$'i göstermek için kaç bit gerekir? $+11$ ve $-11$'i yazınız.

> **Cevap (derste verildi):** 5 bit. Ağırlıklar $-16, 8, 4, 2, 1$. $+11 = 01011$, $-11 = 10101 = -16 + 4 + 1$.

**10. (derste sözlü, 02:02:13)** Bilgisayarda kaç temel aritmetik işlem vardır?

> **Cevap (derste verildi):** Bir: toplama. Çıkarma ikiye tümleyeni alıp toplamayla, çarpma ardışık toplamayla, bölme ardışık çıkarmayla (yani yine toplamayla) yapılır.

**11. (ekrandan, 02:20:00)** 25.75'in IEEE-754 tek duyarlıklı kayan nokta gösterimini bulunuz.

> **Cevap (derste verildi):** $25.75 = 00011001.110_2 = 1.1001110 \times 2^4$. İşaret 0, kaydırılmış üs $4 + 127 = 131 = 1000\,0011$, kesir $100\,1110\,0000\,0000\,0000\,0000$. Sonuç: $0\ 10000011\ 10011100000000000000000 = \text{0x41CE0000}$.

**12. (derste sözlü, 02:24:45)** İki renkli bir ekranda gösterilecek resmin bellekteki veri yapısı nedir? Her hücreye ne denir? Her piksel için kaç bit gerekir?

> **Cevap (derste verildi):** İki boyutlu bir matris; her hücre bir pikseldir. İki renk için $\log_2 2 = 1$ bit gerekir (örneğin beyaz 0, siyah 1). 16 renk için 4 bit gerekir.

**13. (derste sözlü, 02:29:47)** Excel'e bir tarih yazıldığında bellekte nasıl bir sayı saklanır?

> **Cevap (derste verildi):** Bir başlangıç tarihinden itibaren sayılan gün sayısı; başlangıç günü 0, her gün bir artar, öncesi negatiftir. Hoca başlangıcın 1 Ocak 1960 olabileceğini ama emin olmadığını söyledi (bkz. 9.2'deki ders sonrası not).

**14. (ekrandan, 02:35:00)** $(57)_{10}$ sayısını 8421 BCD koduyla yazınız.

> **Cevap (derste verildi):** $(57)_{10} = (0101\ 0111)_{BCD}$.

## Dersin Toparlaması

Ders, biyoenformatik yazılımlarının GUI/web tabanlı ve komut satırı olmak üzere iki kültüre ayrılmasıyla başladı. Bilgisayar mühendisinin bu alanda araç kullanıcısı değil araç geliştiricisi olması gerektiği, araştırmanın tekrarlanabilir olması ve iş akışı, veri tabanı, yazılım ve verinin metaveriyle birlikte belgelenmesi gerektiği vurgulandı. Ardından hocanın her derste hatırlattığı temel kavramlar işlendi: bilgisayarın veri işleyen bir sistem olması; veri, enformasyon ve bilgi ayrımı; sistem ve bilgi sistemi; sürekli ve ayrık kavramları; örnekleme, nicemleme ve kodlama ile sayısallaştırma; dönüştürücüler (algılayıcı ve eyleyici).

İkinci yarıda bilgisayarda verinin gösterimine geçildi: kapasite için 2'nin, hız için 10'un kuvvetleri; konumsal sayı sistemi; işaretsiz tamsayılar; bütün modern bilgisayarların kullandığı ikiye tümleyen sistemi ve tek aritmetik işlemin toplama olması; IEEE-754 kayan nokta biçimi; renk, tarih ve BCD gibi niteliklerin kodlanması. Son bölümde bu temel türlerin biyomedikal verideki karşılıkları (sayısal ve niteliksel özellikler) ve metaveri türleri ele alındı. Hoca bir sonraki aşamada moleküler biyolojiye genel bir bakışla devam edileceğini, ardından programlama ortamının ve Python'un tanıtılacağını ve temel nicel kavramların biyoenformatik veri analiziyle işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
