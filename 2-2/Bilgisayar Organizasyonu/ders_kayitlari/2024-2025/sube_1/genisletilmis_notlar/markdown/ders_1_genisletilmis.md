# Ders 1 Genişletilmiş Notu: Giriş, Dijital Soyutlama, Sayı Sistemleri, Lojik Kapılar ve CMOS

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Konu Akışı
- 2. Soyutlama Katmanları
- 3. Hiyerarşi, Modülerlik ve Düzenlilik
- 4. Analog ve Sayısal İşaretler
- 5. Taban Ekonomisi ve Dengeli Üçlük Sistem
- 6. Sayı Sistemleri, Bit, Nibble ve Byte
- 7. İkilik Toplama ve Taşma
- 8. İşaretli Sayı Gösterimleri
- 9. İşaret Genişletme ve Sıfır Genişletme
- 10. Lojik Kapılar ve Boole Cebri
- 11. Lojik Seviyeler ve Gürültü Payı
- 12. Transistörler ve CMOS Kapılar
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kapsamı ve Konu Akışı

Bilgisayar Organizasyonu dersi (eski adıyla Bilgisayar Donanımı), Lojik Devreler dersinde kombinasyonel ve ardışıl tasarımla gelinen noktadan başlar. Temel amaç, işlemci tasarımının hiyerarşik soyutlama seviyelerini vermek ve bunları RISC-V mimarisini destekleyen bir işlemci tasarımına kadar götürmektir. Ders hem lisans hem bilimsel hazırlık öğrencilerine verildiği için ilk haftalarda lojik tasarım kısmen tekrar edilir. Bu tekrar, sonraki adımlarda kullanılacak bilgileri tazelemek için de gereklidir.

Ekranda gösterilen planda konular şu sırayla ilerler (ekrandan, 00:20:00 ve 00:30:00):

- Giriş, dijital soyutlama
- Kombinasyonel mantık tasarımı
- Ardışıl mantık tasarımı
- Donanım tanımlama dili (Verilog)
- Dijital yapı taşları
- Komut seti mimarisi
- Mikromimari: tek çevrimli işlemci
- Mikromimari: çok çevrimli işlemci
- Mikromimari: boru hattı (pipeline) işlemci
- Gelişmiş mikromimari
- Bellek sistemleri: önbellek
- Bellek sistemleri: sanal bellek
- Giriş/çıkış sistemleri

Hoca bu konuların içeriğini şöyle özetledi:

- **Verilog:** İşlemci tasarımında SystemVerilog ya da VHDL değil, Verilog kullanılacak. Modüllerin tanımlanması, modüllerin birlikte çalışması ve test bench yazımı uygulamalarla gösterilecek. Derleyici olarak Icarus Verilog, dalga şekli için GTKWave önerildi.
- **Dijital yapı taşları:** Yazmaç (hafıza elemanı), toplayıcı, öteleme/döndürme devresi, bunların birleşmesiyle ALU, kontrol devresi, MUX ve dekoder. Bu yapı taşları sonra mimarileri kurarken kullanılacak.
- **Komut seti mimarisi:** RISC-V'nin komut şablonu üzerinden genel bir mikroişlemcide hangi komut gruplarının bulunduğu ve ne iş yaptığı. Burada donanım ile yazılım arasındaki bağ açıkça görülür: bir komut desteklenecekse arkasında donanım karşılığı olmalıdır; donanım uygun değilse o komut kapsam dışı kalır.
- **Tek çevrimli işlemci:** Kontrolcüsü, yazmaç dosyası, belleği ve ALU'su olan bir mimari adım adım kurulacak. Her komut bir çevrimde tamamlanır; komutların boyları ve yürütme süreleri eşittir.
- **Çok çevrimli işlemci:** Tek çevrimli işlemcide bile bir komut aslında komutun program belleğinden alınması, çözülmesi, verilerinin getirilmesi, yürütülmesi ve gerekirse sonucun geri yazılması gibi beş ya da daha fazla alt işlemden oluşur. Bu alt işlemler ayrı bloklar hâline getirilir. Ancak bir komut başladıktan sonra o komut bitmeden yeni komut alınmaz.
- **Boru hattı:** Alt bloklar ayrıldığına göre, bir komut için yalnız biri meşgulken diğerlerinin boş beklemesi gereksizdir. Sıradaki komutların alt adımları (komut çekme, veri getirme vb.) birbirini engellemeyecek şekilde bu bloklarda yürütülür; önceki komutun verisi geri yazılırken sonrakiler çekilebilir.
- **Gelişmiş mikromimari:** Paralel veri işleme ve vektör yazmaçları gibi günümüz yaklaşımları.
- **Önbellek ve sanal bellek:** Önbelleğin performansa katkısı, önbellek türleri, sistemdeki yeri; sanal belleğin donanım karşılığı ve önbellekle birlikte çalışması.
- **Giriş/çıkış:** Arayüzler ve arayüz mantıkları.

Temel kaynak Harris & Harris, *Digital Design and Computer Architecture, RISC-V Edition* kitabıdır. Ek kaynaklar Mano & Kime, *Logic and Computer Design Fundamentals* (daha genel, belli bir işlemci ailesine bağlı olmayan anlatım) ve Bryant & O'Hallaron, *Computer Systems: A Programmer's Perspective* kitaplarıdır (ekrandan, 00:30:00).

## 2. Soyutlama Katmanları

İşlemci tasarımı çok karmaşık bir süreçtir. Bu süreci yürütebilmek için iş farklı seviyelere bölünmüştür. Soyutlama (abstraction), karmaşık bir süreci yönetmek için uygulanan bir yaklaşım olarak düşünülebilir: önemli olmadığı yerde ayrıntıyı gizlemek.

Slayttaki katman listesi şöyledir (ekrandan, 01:05:00):

| Katman | Örnek öğeler |
|---|---|
| Uygulama yazılımı | programlar |
| İşletim sistemi | aygıt sürücüleri |
| Mimari | komutlar, yazmaçlar |
| Mikromimari | veri yolları, kontrolcüler |
| Lojik | toplayıcılar, bellekler |
| Dijital devreler | AND kapıları, NOT kapıları |
| Analog devreler | yükselteçler, filtreler |
| Aygıtlar | transistörler, diyotlar |
| Fizik | elektronlar |

Slaytta mimari, mikromimari, lojik ve dijital devreler katmanları "bu dersin odağı" diye işaretlidir. Hoca dersin özellikle komut seti mimarisi, mikromimari ve lojik bloklar arasındaki bağı kurduğunu söyledi. Bunun üstünde işletim sistemleri ve programlama dilleri, altında lojik devreler, elektronik devreler ve yarı iletken fiziği dersleri vardır; böylece bu hiyerarşi dersler boyunca tamamlanır.

### 2.1 Uygulamadan işletim sistemine

Hoca örnek olarak kendi bilgisayarında çalışan sunum programını verdi. Bu bir kullanıcı uygulamasıdır ama kendi başına işlemci üzerinde çalışamaz. Ekrana bir şey yazmak için ekran belleğini kullanması, giriş/çıkış birimlerini yönetmesi, bellek erişimini düzenlemesi gerekir; uygulama bu kaynaklara nasıl erişileceğini bilmez. Bunun için işletim sistemine başvurur. İşletim sistemi donanım kaynaklarının yönetimi için arayüzler tanımlar ve bunları uygulamalara sunar. Düşük seviyeli kaynaklara nasıl erişileceğini bilir ve bunun için yetkiye sahiptir. Bir uygulamanın sınırsız yetkisi olması mantıklı değildir; işletim sistemi örneğin bir bellek alanına başka bir kullanıcı programının erişmesini engeller.

İşletim sistemine yüklenen aygıt sürücüleri, aygıtın hangi yazmacında ne olduğunu ve hangi yazmaca ne yazılınca hangi işlevin yerine geldiğini bilir. Bu erişim işletim sistemi dışındaki programlara kapalıdır; tek noktadan yönetilir.

### 2.2 Mimari ve mikromimari

İşletim sistemi donanımla işlemcinin anladığı komutlar üzerinden konuşur. Yazılım ile donanım arasındaki bu köprü **komut seti mimarisidir** (instruction set architecture). Komutlar insan tarafından okunabilir hâliyle assembly olarak görülür; her assembly komutunun bir makine kodu karşılığı vardır ve donanım aslında bu makine kodunu görür. Mimari katmanında komutlar ve yazmaçlar bulunur.

**Mikromimari** artık donanımın kendisidir: fonksiyonel bloklar birbirine bağlanarak komutları yürütebilen bir yapı oluşturur. Örneğin A yazmacı ile B yazmacındaki değerler toplanacaksa, yazmaç dosyasında A ve B değerleri hazırlanır, bu değerler ALU'nun iki girişine aktarılır, sonuç nereye yazılacaksa (örneğin yine yazmaç dosyasına) oraya aktarılacak biçimde etkinleştirme ve kontrol işaretleri üretilir.

### 2.3 Komut çözme ve kontrol işaretleri

Komut program belleğinden alınır ve çözülür. Çözmek, komutu mikromimarideki alt blokların kontrol girişlerine giden kontrol işaretlerine dönüştürmek demektir. Bu işaretler, bitlerden oluşan makine kodundan üretilir.

**Soru (hocanın sorusu):** Kontrol işaretleri neden doğrudan komut karşılığı olarak saklanmıyor da araya çözülmesi gereken bir makine kodu giriyor?

**Cevap:** Hoca örnek olarak 30 civarı kontrol işareti olan ve bunların sıkıştırılmış hâlinin 16 bitle ifade edilebildiği bir durumu verdi. Komutlar doğrudan kontrol işaretleriyle temsil edilseydi programlar yaklaşık iki kat yer kaplardı. Makine kodu bu işaretlerin özel olarak sıkıştırılmış bir hâlidir; komut seti de bunun insan tarafından okunabilir hâlidir.

### 2.4 Mikromimariden lojik ve devre seviyesine

Mikromimariyi oluşturan her fonksiyonel blok lojik alt bloklardan kurulur. Örneğin ALU mikromimaride bir bloktur; içine bakıldığında N bitlik paralel bir toplayıcı olarak, yani tam toplayıcılar üzerinden tanımlanabilir. Tam toplayıcılar atomik fonksiyonel işleri yapan lojik bloklardır. Bu atomik işlerin kontrol edilebilir biçimde bir araya geldiği bloklar mikromimari bloklarıdır; bu bloklar birbirine veri yollarıyla (datapath) bağlıdır ve işlemleri bir kontrol birimi yönetir.

Bir seviye aşağıda tam toplayıcı, AND, OR, XOR, NAND, NOR gibi lojik kapılarla kurulur. Kapılar da elektriksel analog seviyelerle çalışır: belli bir düşük gerilim aralığı lojik 0, belli bir yüksek gerilim aralığı lojik 1 olarak algılanır. Yani ikilik 0 ve 1 değerleri arka planda elektriksel seviyelerle temsil edilir.

> **Ders sonrası not:** Hoca bu kısımda (01:10:00 civarı) örnek aralıklar verirken giriş için lojik 1 aralığını 4-5 V, çıkış için 3-5 V gibi söyledi. Dersin ilerleyen kısmında (Bölüm 11) kendisinin de anlattığı gibi, gürültü payı olması için çıkış aralığı giriş aralığından daha dar olmalıdır ($V_{OH} > V_{IH}$). Buradaki sayılar büyük olasılıkla yalnız örnek amaçlı söylenmiş ve karışmıştır.

Kapılar anahtarlama (switching) mantığına dayanır. Anahtarlamayı transistörler ve diyotlar sağlar. Bunların arkasında yarı iletken üzerinde elektronların hareketini inceleyen yarı iletken fiziği vardır. Yalıtkan bir malzeme üzerinde tanımlanan iki iletken uç arasındaki elektron akışı bir akımla kontrol ediliyorsa BJT, bir gerilimle kontrol ediliyorsa (kaçak akım olmadan) MOS transistör elde edilir. Güncel düşük enerjili tasarımlarda çalışma gerilimleri 1,8 V, 1 V, 0,7 V gibi seviyelere inmektedir.

## 3. Hiyerarşi, Modülerlik ve Düzenlilik

Karmaşık bir problemi alt problemlere bölmek bir **hiyerarşi** sağlar. Her modüler bloğun önceki katmandan hangi girdileri alacağı ve sonraki katmana hangi çıktıları vereceği tanımlıdır. Böylece o katmanda çalışan tasarımcı ne tür girdilerle karşılaşacağını ve ne üretmesi gerektiğini bilir; bu da **modüler** bir tasarım imkânı verir. Modüler yapı yoksa uçtan uca birbirini tetikleyen bir yapı ortaya çıkar ve hatanın nerede olduğu, sistemin nasıl geliştirileceği ve yönetileceği çok karmaşık hâle gelir.

Katmanlar arası giriş ve çıkışların tanımlı olması sisteme **düzenlilik** (regularity) de getirir. Düzenlilik, modüller arası bağlantıların net tanımlanabilmesi ve aynı modüllerin tekrar kullanılabilmesi demektir.

Hoca Verilog tasarımlarının da bu mantıkla yapılacağını söyledi. Örnek zincir:

- Kapılardan bir bitlik yarım toplayıcı yapılır.
- Yarım toplayıcıdan üst modül olan tam toplayıcı yapılır.
- Bir bitlik tam toplayıcılardan N bitlik toplayıcı yapılır.
- N bitlik toplayıcıya bir kontrol işareti eklenerek toplama/çıkarma devresi elde edilir.
- Toplama/çıkarma devresine ek kontroller eklenerek ALU'nun temel çekirdeği kurulur.

Modüler üretime hocanın verdiği örnek, Ford otomobillerinin üretim bandında üretilmesidir. Bantta her hücrede aracın farklı bir parçası monte edilir. Çalışan kişi kendi alanında uzmanlaşır ve el yatkınlığı artar; iş neredeyse reflekse dönüşür ve daha hızlı yapılır. Ürünün uçtan uca tamamlanma süresi kısalır, ürün miktarı artar, satış hacmi artabilir, ürün başına düşen sabit maliyet düşer ve fiyat da düşebilir. Bu örnek, dersin temel stratejisi olan modüler, hiyerarşik ve düzenli yapıyı gösterir.

## 4. Analog ve Sayısal İşaretler

Yaşadığımız dünya analogdur: duyduğumuz ses ve gördüğümüz görüntü analog değerlerdir. Bilgisayarlar ise sayısal sistemlerdir. Fiziksel büyüklükleri ve farklı enerji türlerini kullanabilmek için önce elektriksel analog bir seviyeye dönüştürmek, sonra sayısallaştırmak gerekir.

**Analog (sürekli) işaret**, zamanda da genlikte de sonsuz küçük çözünürlüğe sahip işarettir. Zaman ekseninde ne kadar yakınlaştırılırsa yakınlaştırılsın her an için bir genlik değeri vardır; genlik ekseninde de herhangi bir değeri alma olasılığı vardır. Bir salınımın frekansı, bir kütle ya da ağırlık sürekli değerlere örnektir.

**Ayrık değerler** sonlu sayıda seviyeden oluşur. Hoca örnek olarak 0-10 V arasında değişen bir işaretin 10 seviyeye ayrıklaştırılmasını verdi: 10 farklı durum vardır ve bunlar ikilik olarak 4 bitle kodlanabilir. Sayısal sistemlerde en düşük seviyede yalnız 0 ve 1 vardır, yani iki ayrık seviye. Bu yüzden ikilik (binary) soyutlama, ayrık soyutlamanın bir alt kümesidir.

Tarihsel olarak kontrol sistemleri önce analog bilgisayar mantığındaydı. Analog bilgisayarların temelinde işlemsel yükselteçler (op-amp) vardır; geri besleme yapısı değiştirilerek integral ve türev alan devreler kurulur, bunlardan analog işlem birimleri oluşturulur. Bu birimler sürekli bir kontrol işaretiyle çalışır. Sayısal sistemler ise tasarım açısından analog sistemlerin kısıtlarının çok ötesinde kolaylık sağlar ve daha karmaşık sistemlerin pratik biçimde geliştirilmesine imkân verir. Bugün neredeyse her alanda sayısal sistemler kullanılır; analog sistemler ancak çok yüksek frekanslı ve çok yüksek doğruluklu kontrol gerektiğinde yeniden gündeme gelir.

Boole cebrini gerçekleyebilen her düzenek bir kapı olarak iş görebilir; elektronik olması gerekmez. Slaytta da 1 ve 0'ın gerilim seviyeleri, dönen dişliler ya da sıvı seviyeleriyle temsil edilebileceği yazılıdır (ekrandan, 01:25:00). Hoca, dişli ve yaylarla Boole cebrinin kapı seviyesinde gerçeklendiği video çalışmalarından söz etti. Mekanik sistemlere tarihsel örnek, Charles Babbage'ın Analytical Engine'idir: dişlilerle çalışan, 10 değerli veri gösterimi kullanan mekanik bir tasarımdır, ancak tasarımı olduğu hâlde gerçeklenemeden tarihe karışmıştır.

## 5. Taban Ekonomisi ve Dengeli Üçlük Sistem

### 5.1 En ekonomik taban hangisi?

Analytical Engine 10 ayrık değer, bugünkü sistemler 2 değer kullanır. Hoca burada şu soruyu sordu: $1$'den $N$'ye kadar olan sayıları en ekonomik biçimde hangi tabanda temsil edebiliriz?

Maliyet şöyle tanımlanır: bir sayı için gereken basamak sayısı ile her basamağın alabileceği farklı karakter sayısının çarpımı. Bu çarpım en küçük yapılmaya çalışılır.

**Soru (hocanın sorusu):** $n$ tabanında kaç farklı karakter gerekir?

**Cevap:** Bir öğrenci önce "$n-1$" dedi. Hoca sıfırın da olduğunu hatırlattı: karakterler $0$'dan $n-1$'e kadar gider, toplam $n$ karakter. İkilikte $0$ ve $1$ olmak üzere 2 karakter, onlukta $0$-$9$ olmak üzere 10 karakter vardır.

**Soru:** $N$ sayısını $n$ tabanında yazmak için kaç basamak gerekir?

**Cevap:** $\log_n N$.

Buna göre aranan taban (ekrandan, 01:30:00):

$$n^* = \arg\min_n \; \left(n \cdot \log_n N\right)$$

### 5.2 Türetme

Hoca fonksiyonun biçimini bilmesek de kabaca bir çanak (parabol benzeri) şeklinde olduğunu varsayarak minimumu türevin sıfır olduğu yerde aradı. İki özellik kullanıldı (ekrandan, 01:30:00):

- $(\ln x)' = \dfrac{1}{x}$
- $\log_a b = \dfrac{\log_c b}{\log_c a}$

Bu özelliklerle maliyet doğal logaritmaya çevrilir:

$$n \log_n N = \frac{n \ln N}{\ln n}$$

$\ln N$, $n$'den bağımsız bir sabittir, dışarı alınır. Geriye $n \cdot (\ln n)^{-1}$ kalır. Çarpımın türevi alınır: birinci terimin türevi $1$, ikinci terim aynen; artı birinci terim aynen, ikinci terimin türevi $-\dfrac{1}{\ln^2 n}\cdot\dfrac{1}{n}$ (ekrandan, 01:35:00):

$$\ln N \left( \frac{1}{\ln n} + n \cdot \frac{-1}{\ln^2 n} \cdot \frac{1}{n} \right) = 0$$

$n$'ler sadeleşir ve $\dfrac{1}{\ln n} = \dfrac{1}{\ln^2 n}$ elde edilir, buradan:

$$\ln n = 1 \quad\Rightarrow\quad n = e$$

Yani sayılar $e$ tabanında yazılabilseydi, basamak sayısı ile karakter sayısı açısından en uygun maliyet elde edilirdi. Ancak $e$ sonsuza kadar devam eden bir sayıdır, sayısal bir sistem tabanı olarak kullanılamaz. $e \approx 2{,}7$'ye en yakın tam sayı 3 olduğu için **ayrık mantıkta en ideal taban 3'tür** (ekrandan, 01:35:00).

> **Ek bilgi (derste anlatılmadı):** $n/\ln n$ değeri $n=2$ için yaklaşık 2,885, $n=3$ için yaklaşık 2,731, $n=4$ için yine yaklaşık 2,885, $n=10$ için yaklaşık 4,343'tür (python ile hesaplandı). Bu yüzden tam sayı tabanlar arasında 3, 2'den biraz daha ekonomiktir.

### 5.3 Dengeli üçlük (balanced ternary)

Taban 3'ü kullanan bilgisayarlar tarihte vardır; örneğin Sovyetler döneminde geliştirilen Setun bilgisayarı dengeli üçlük mantığıyla çalışıyordu. Normal üçlük tabanda $0, 1, 2$ karakterleri kullanılır; dengeli üçlükte karakterler $-$, $0$, $+$'dır (ya da bunlara karşılık gelen elektriksel seviyeler).

Örnek (ekrandan, 01:35:00):

$$(+\,-\,+\,0)_3 = (+1)\cdot 3^3 + (-1)\cdot 3^2 + (+1)\cdot 3^1 + 0\cdot 3^0 = 27 - 9 + 3 + 0 = 21$$

İkilik tabanda negatif sayılar için ileride görüleceği gibi işaret biti gibi ek mekanizmalar gerekir. Dengeli üçlükte ise sayılar negatif karşılıklarıyla birlikte doğal olarak yazılabilir.

Hoca bugün ikilik sistemin kullanılmasını, bu alanda süreç ve ileri tasarımlar oluşmuş olmasına ve maliyetlerin geri çevrilememesine bağladı. Kuantum bilgisayar (qubit) tasarımlarına ilişkin haberlere değinerek ikili sistemden sonsuz değerli bir tabana doğru gidildiğini söyledi. Ders açısından sonuç: taban aritmetiğine göre ideal taban sürekli durumda $e$, ayrık durumda 3'tür.

### 5.4 Dengeli üçlükte negatif alma

Dersin ilerleyen kısmında (ikiye tümleyenden sonra) hoca dengeli üçlüğe geri döndü ve şu sayıyı yazdı (ekrandan, 02:05:00):

$$(+\,-\,0\,+\,+)_3$$

Basamak değerleri sağdan $3^0=1$, $3^1=3$, $3^2=9$, $3^3=27$, $3^4=81$'dir:

$$1\cdot 81 + (-1)\cdot 27 + 0\cdot 9 + 1\cdot 3 + 1\cdot 1 = 81 - 27 + 3 + 1 = 58$$

> **Ders sonrası not:** Hoca hesabı sözlü yaparken $85 - 27$ işlemini 68 olarak söyledi; doğrusu $85 - 27 = 58$'dir (python ile doğrulandı). Dolayısıyla bu sayının değeri 58, negatifi de $-58$'dir.

**Soru (hocanın sorusu):** Bu sayının negatifini karakter seviyesinde nasıl buluruz?

**Cevap:** Bir öğrenci artıları eksi yapmayı, ardından eksileri de artı yapmayı önerdi; sıfırların aynı kalacağını söyledi. Hoca bunu onayladı: her terimin başına bir eksi koymak yeterlidir. Pozitif basamaklar negatife, negatifler pozitife döner, sıfırlar değişmez. Böylece $(-\,+\,0\,-\,-)_3 = -58$ elde edilir.

## 6. Sayı Sistemleri, Bit, Nibble ve Byte

### 6.1 Konumsal gösterim ve taban dönüşümü

Onluk sistemde basamaklar birler, onlar, yüzler, binler diye gider; her basamağın sayıya katkısı yerine göre belirlenir ve basamaktaki rakam ile basamak değerinin çarpımlarının toplamı sayıyı verir. İkilikte de aynısı geçerlidir: birler, ikiler, dörtler, sekizler basamağı. İkilik bir sayı, her bit ile basamak kuvveti çarpılıp toplanarak onluğa çevrilir.

İkilik sayarken en düşük anlamlı bit her adımda, bir sonraki bit iki adımda bir, daha yüksek bit dört adımda bir değişir. Lojik devrelerde doğruluk tablosu yazarken kullanılan düzen budur.

### 6.2 Değer sayısı ve aralık

Slayttaki sorular: N basamaklı onluk ya da N bitlik ikilik bir sayı kaç değer ifade eder ve aralığı nedir (ekrandan, 01:40:00)?

- $N$ basamaklı onluk sayı $0$'dan $10^N - 1$'e kadar gider.
- $N$ bitlik ikilik sayı $0$'dan $2^N - 1$'e kadar gider ve $2^N$ farklı değer ifade eder.
- Örnek: 8 bitle $0$'dan $2^8 - 1 = 255$'e kadar yazılır; sıfır da sayıldığı için toplam 256 farklı değer vardır.

### 6.3 Onaltılık gösterim

64 bitlik bir sistemde 64 tane biti tek tek yazmak pratik değildir. Her 4 ikilik basamak bir onaltılık (hex) basamağa karşılık geldiği için onaltılık gösterim tercih edilir. Onaltılıktan ikiliğe çevirirken her hex basamağın 4 bitlik karşılığı yazılır:

$$\text{4AF}_{16} = \underbrace{0100}_{4}\;\underbrace{1010}_{A=10}\;\underbrace{1111}_{F=15}{}_2$$

Onluğa çevirirken her basamağın basamak kuvveti hesaplanır, basamak değeriyle çarpılır ve toplanır.

> **Ek bilgi (derste anlatılmadı):** $\text{4AF}_{16} = 4\cdot 256 + 10\cdot 16 + 15 = 1199_{10}$'dur (python ile doğrulandı).

Assembly kodunda ya da metin içinde sayıları karakterlerden ayırmak için gösterim kuralları vardır:

- Onaltılık için `0x` öneki, ikilik için `0b` öneki kullanılır.
- Bazı assembly gösterimlerinde onaltılık sayının sonuna `H`, ikilik sayının sonuna `B` yazılır.
- Onaltılık sayı bir harfle başlıyorsa (örneğin `A`), etiket ya da isimle karışmaması için başına fazladan bir `0` konur ve sonuna `H` yazılır. Hoca bu kullanımın x86 (8086) assembly'sinde görüldüğünü söyledi.

### 6.4 Bit, nibble, byte

- **Bit:** Binary digit'ten gelir; tek bir karakterin alabileceği değerleri ifade eden birim hafıza yapısıdır.
- **Nibble:** 4 bit.
- **Byte:** 8 bit.

Bir bit dizisinde en sağdaki bit **en az anlamlı bit** (LSB), en soldaki **en anlamlı bit** (MSB) olarak adlandırılır. Çok byte'lı bir değerde de en düşük anlamlı byte'a least significant byte, en yüksek anlamlı byte'a most significant byte denir; yani "en anlamlı" kavramı bit seviyesinde de byte seviyesinde de tanımlanabilir. Slayttaki örnekler: $10010110$ dizisinde soldaki bit MSB, sağdaki bit LSB; sağdaki dört bit bir nibble; $\text{CEBF9AD7}$ değerinde soldaki byte (CE) en anlamlı, sağdaki byte (D7) en az anlamlı byte'tır (ekrandan, 01:45:00).

Hoca örnek olarak assembly'de bir double word tanımlandığında, word 32 bit ise double word'ün 64 bit yani 8 byte olacağını söyledi.

> **Ders sonrası not:** Word uzunluğu mimariye bağlıdır. RISC-V'de word 32 bit, doubleword 64 bittir; hocanın söylediği bu kullanıma uyar. x86 assembly'sinde ise büyük olasılıkla word 16 bit, double word (DWORD) 32 bit olarak tanımlanır.

### 6.5 Bellek birimleri

Metrik sistemde kilo 1000 demektir. Bellek kapasitesinde ise kilo $2^{10} = 1024$ adet anlamına gelir; ikisi yakın ama farklıdır. $2^{20}$ mega, $2^{30}$ giga olarak adlandırılır; sonra tera, peta ve eksa gelir. Bu değerler metrik binlik katlara yaklaşık olduğu için iki kullanım arasında geçişler görülebilir.

## 7. İkilik Toplama ve Taşma

### 7.1 Herhangi bir tabanda toplama

Toplama ve çıkarma, ileride görülecek ALU'ların temelidir. Onlukta toplarken bir basamaktaki toplam taban değerini aşarsa tabana göre modu alınıp o basamağa yazılır, tabana bölümü ise sonraki basamağa elde olarak aktarılır. Aynı kural her taban için geçerlidir.

### 7.2 Yarım ve tam toplayıcı

- **Yarım toplayıcı:** Dışarıdan eldesi olmayan, yalnız iki biti toplayan devre. İki girişi ve iki çıkışı vardır. İki çıkış gerekir çünkü $1 + 1 = 2 = 10_2$ olur; toplam (sum) ve elde (carry) olmak üzere 2 bitlik çıkış oluşabilir.
- **Tam toplayıcı:** Elde girişini de (carry in) toplayan devre. Girişleri carry in, A ve B, çıkışları sum ve carry out'tur. Üç giriş de 1 olduğunda toplam $3 = 11_2$ olur, yani en fazla iki bitlik sonuç oluşur.

### 7.3 İşaretsiz taşma ve carry

Sistemin bit genişliği, örneğin yazmaçların ve ALU'ya giren işlenenlerin genişliğiyle sınırlanır. 8 bitlik bir işlemcide 8 bitlik işaretsiz sayılarla çalışılıyorsa aralık $0$-$255$'tir. Örnek: $200 + 200 = 400$ sonucu 8 bite sığmaz, bir elde (carry) oluşur.

> **Hocanın vurgusu:** Carry biti, işaretsiz sayı işlemlerinde taşmayı gösteren bayraktır. "İşaretsiz sayı toplamasında taşma biti nedir?" diye sorulursa cevap elde biti olan carry'dir.

## 8. İşaretli Sayı Gösterimleri

İşaretli sayılar için üç temel yaklaşım vardır: işaret biti (işaret-büyüklük), bire tümleyen ve ikiye tümleyen.

### 8.1 İşaret-büyüklük (sign/magnitude)

$N$ bitlik bir sayıda en soldaki (en anlamlı) bit işaret bitidir; kalan $N-1$ bit büyüklüğü (genliği) verir. İşaret biti 0 ise sayı pozitif, 1 ise negatiftir. Bitler $a_{N-1}, a_{N-2}, \ldots, a_1, a_0$ ise değer şöyle hesaplanır (ekrandan, 01:55:00):

$$A = (-1)^{a_{N-1}} \sum_{i=0}^{N-2} a_i\, 2^i$$

Hoca bunu şöyle açıkladı: işaret biti 0 iken $(-1)^0 = 1$, 1 iken $(-1)^1 = -1$ olur; böylece en yüksek basamak, sayının pozitif ya da negatif olma aritmetiğini kurar.

**Örnek (ekrandan, 01:55:00):** 4 bit işaret-büyüklükte $\pm 6$:

- $+6 = 0110$ (işaret biti 0, kalan 3 bitte $6 = 110$)
- $-6 = 1110$ (işaret biti 1, kalan 3 bitte $110$)

Bu gösterimde bir sayının negatifini bulmak çok kolaydır: yalnız en anlamlı bit değiştirilir. Ama aritmetik doğrudan çalışmaz. $+6$ ile $-6$ toplanırsa 0 beklenir:

```text
   0110
 + 1110
 ------
  10100
```

Sonuç sıfır değildir; bu gösterimle toplama yapabilmek için ek düzeltme işlemleri gerekir.

**Aralık:** 8 bitte 7 bit büyüklük, 1 bit işarettir. İşaret biti 0 ve kalan bitlerin hepsi 1 iken en büyük değer $+127$, işaret biti 1 ve kalan bitlerin hepsi 1 iken en küçük değer $-127$ olur.

**Soru (hocanın sorusu):** $1$'den $127$'ye 127, $-1$'den $-127$'ye 127 sayı vardır; sıfırla birlikte 255 eder. Oysa 8 bit 256 değer ifade edebilir. 256. gösterim nereye kayboldu?

**Cevap:** Bir öğrenci iki tane sıfır tutulduğunu söyledi. Hoca onayladı: büyüklük kısmı sıfırken işaret biti 0 ise $+0$, 1 ise $-0$ olur; sıfırın iki gösterimi vardır.

Genel olarak $N$ bitte aralık $-(2^{N-1}-1)$ ile $2^{N-1}-1$ arasıdır. Hoca önce $2^{N-1}$ yazıp sonra $-1$'leri ekleyerek düzeltti.

İşaret-büyüklüğün iki sorunu: $+6$ ile $-6$'nın toplamı sıfır etmez (düzeltme gerekir) ve sıfırın iki gösterimi olduğu için bir gösterim boşa gider.

### 8.2 Bire tümleyen

En anlamlı bit yine işareti gösterir. Bit 0 ise sayı pozitiftir ve büyüklük kalan bitlerden okunur. Bit 1 ise sayı negatiftir ve büyüklük, bitlerin bire tümleyeni (her bitin tersi) alınarak bulunur. Hoca bu gösterimi yalnız sözlü olarak tanımladı.

### 8.3 İkiye tümleyen

İşaret biti 0 ise sayı pozitiftir ve değeri kalan bitlerin büyüklüğüdür. İşaret biti 1 ise sayı negatiftir; büyüklüğü bulmak için sayının tamamının ikiye tümleyeni alınır ve sonuç eksi işaretiyle yazılır.

İkiye tümleyen alma yolları:

- **Klasik yol:** Önce bire tümleyen alınır (her bit ters çevrilir), sonra 1 eklenir.
- **Pratik yol:** Sağdan başlanır, ilk 1 görülene kadar (ilk 1 dahil) bitler aynen bırakılır, sonraki bütün bitler ters çevrilir. Hoca bunu, bitler en düşük anlamlı bitten başlayarak sırayla geliyormuş gibi düşünülen senkron ardışıl devre mantığına benzetti.

**Örnek (ekrandan, 02:00:00):** 8 bitlik $10101100$ sayısının ikiye tümleyeni:

```text
   10101100      (sayı)
   01010011      (bire tümleyen: her bit ters)
 +        1
 ----------
   01010100      (ikiye tümleyen)
```

Pratik yolla: sağdan ilk 1'e kadar olan $100$ aynen kalır, soldaki $10101$ ters çevrilip $01010$ olur; sonuç yine $01010100$'tür.

> **Ek bilgi (derste anlatılmadı):** $01010100_2 = 84$ olduğu için $10101100_2$ ikiye tümleyende $-84$'tür (python ile doğrulandı).

İkiye tümleyen, işaret-büyüklüğün sorunlarını taşımaz: toplama çalışır ve sıfırın tek gösterimi vardır (ekrandan, 02:00:00).

### 8.4 İkiye tümleyende aralık

8 bitte en büyük pozitif sayı, işaret biti 0 ve kalan bitler 1 iken $01111111 = 127$'dir.

Negatif tarafta işaret biti kesin 1'dir. İlk akla gelen, bütün bitlerin 1 olması ($11111111$) olabilir, ama bu en küçük sayı değildir: ikiye tümleyeni alındığında (ilk 1'e kadar bırak, kalanları ters çevir) $00000001$ çıkar, yani $11111111 = -1$'dir. En küçük sayı, işaret biti 1 ve diğer bitler 0 olan $10000000$'dır. Bunun ikiye tümleyeni alındığında yine kendisi çıkar; büyüklük $128$'dir ve sayı negatif olduğundan değeri $-128$'dir.

Böylece 8 bitte aralık $-128$ ile $+127$ arasındadır. Negatif tarafta bir adım daha fazla değer vardır: 128 negatif, 127 pozitif değer ve sıfırla birlikte toplam 256 değer. Boşa giden gösterim yoktur.

Değer hesabı için en anlamlı bitin katkısı $-2^{N-1}$ olarak da yazılabilir: bit 1 ise negatif katkı yapar, 0 ise katkısı yoktur. 4 bitte en büyük değer $0111 = 7$, en küçük değer $1000 = -8$'dir. Genel olarak aralık $-2^{N-1}$ ile $2^{N-1} - 1$ arasındadır.

### 8.5 Negatif alma örneği

$3 = 0011$'in negatifi: bire tümleyen $1100$, 1 eklenince $1101 = -3$. Sağlama: $1101$ negatif olduğu için ikiye tümleyeni alınır: $0011 = 3$; demek ki sayı $-3$'tür. İki yönden de doğrulanmış olur.

Slayttaki örnekler (ekrandan, 02:05:00):

- $6_{10} = 0110_2$'nin işaretini çevirmek: $1001$, $+1$ → $1010_2 = -6_{10}$.
- İkiye tümleyendeki $1001_2$'nin onluk değeri: $0110$, $+1$ → $0111_2 = 7_{10}$, dolayısıyla $1001_2 = -7_{10}$.

### 8.6 İkiye tümleyende toplama

- $6 + (-6)$: $0110 + 1010 = 1\,0000$. 4 bitlik kısımda sonuç $0000$'dır. Dışarı bir elde çıkar; bunun taşma olup olmadığına karar vermek için başka bitlere de bakmak gerekir, yalnız eldeye bakmak yeterli değildir.
- $-2 + 3$: $2 = 0010$'un ikiye tümleyeni (ilk 1'e kadar bırak, kalanları ters çevir) $1110 = -2$'dir. $1110 + 0011 = 1\,0001$; 4 bitlik kısımda doğru sonuç olan $0001 = 1$ elde edilir. Sonucun geçerliliğine yine ek bitlere bakılarak karar verilir.

> **Ek bilgi (derste anlatılmadı):** İkiye tümleyen toplamada geçerliliği gösteren bayrak, büyük olasılıkla ilerideki derslerde ele alınacak olan taşma (overflow) bayrağıdır. Bu bayrak, aynı işaretli iki sayının toplamı farklı işaretli çıktığında 1 olur; dışarı çıkan elde tek başına işaretli taşmayı göstermez.

Çıkarma işlemi, çıkanın ikiye tümleyenle negatifi alınarak toplamaya dönüştürülür. Bu yüzden elde N bitlik bir tam toplayıcı varsa onu çıkarıcıya dönüştürmek kolaydır.

### 8.7 Karşılaştırma tablosu

Slayttaki karşılaştırma (ekrandan, 02:10:00):

| Sayı sistemi | Aralık |
|---|---|
| İşaretsiz | $[0,\; 2^N - 1]$ |
| İşaret-büyüklük | $[-(2^{N-1}-1),\; 2^{N-1}-1]$ |
| İkiye tümleyen | $[-2^{N-1},\; 2^{N-1}-1]$ |

4 bitlik gösterimde aynı bit dizilerinin anlamı:

| Değer | İşaretsiz | İkiye tümleyen | İşaret-büyüklük |
|---|---|---|---|
| $-8$ | - | 1000 | - |
| $-7$ | - | 1001 | 1111 |
| $-6$ | - | 1010 | 1110 |
| $-5$ | - | 1011 | 1101 |
| $-4$ | - | 1100 | 1100 |
| $-3$ | - | 1101 | 1011 |
| $-2$ | - | 1110 | 1010 |
| $-1$ | - | 1111 | 1001 |
| $0$ | 0000 | 0000 | 0000 ve 1000 |
| $1$ ... $7$ | 0001 ... 0111 | 0001 ... 0111 | 0001 ... 0111 |
| $8$ ... $15$ | 1000 ... 1111 | - | - |

## 9. İşaret Genişletme ve Sıfır Genişletme

Donanım tasarımında düşük bit genişliğindeki bir sayıyı daha geniş bir alana taşımak gerekebilir: örneğin 16 biti 32 bite ya da 8 biti 64 bite. Burada sayının işaretini korumak önemlidir.

- **Sıfır genişletme (zero extension):** İşaretsiz bir sayı genişletilirken boş kalan yüksek bitlere 0 yazılır.
- **İşaret genişletme (sign extension):** İşaretli (ikiye tümleyen) bir sayı genişletilirken işaret korunur.

Pozitif bir sayıda (örneğin 7. biti 0 olan 8 bitlik bir sayı 16 bite genişletilirken) üst bitler yine 0 ile doldurulur. Yani işaret genişletmenin pozitif kısmı, işaretsiz sayılardaki sıfır genişletmeyle aynıdır.

Negatif sayılar için hoca $-1$ örneğini kullandı:

- 4 bitte $1 = 0001$, ikiye tümleyeni $1111$ olur; $-1 = 1111$.
- 8 bitte $1 = 00000001$ (7 tane sıfır, en düşükte 1), ikiye tümleyeni $11111111$ olur; $-1 = 11111111$.

8 bitlik $-1$'in alt 4 biti, 4 bitlik $-1$ ile aynıdır; 8 bite genişletmek için kalan bitler 1 ile doldurulmuştur. Demek ki en anlamlı biti 1 olan bir işaretli sayı genişletilirken boş yerler 1 ile doldurulmalıdır.

> **Hocanın vurgusu:** İkiye tümleyen bir sayıda işaret genişletme yapılırken yeni bitler, en anlamlı bit (işaret biti) neyse onunla doldurulur. Sıfır genişletme ise her zaman 0 yazar ve işaretsiz sayılar için kullanılır.

## 10. Lojik Kapılar ve Boole Cebri

### 10.1 Kapılar neden bunlar?

Hoca, listede bu kapıların bulunmasının nedeninin onları elektriksel olarak, transistörlerle gerçekleyebilmemiz olduğunu söyledi. Mekanik bir sistemle çok farklı, asimetrik bir kapı tasarlanabilseydi ve kullanılması anlamlı olsaydı, o da bu listede yer alırdı.

Kapı türleri (ekrandan, 02:15:00):

- Tek girişli: NOT, buffer
- İki girişli: AND, OR, XOR, NAND, NOR, XNOR
- Çok girişli kapılar

### 10.2 NOT ve buffer

NOT kapısında çıkış girişin tersidir. Buffer'da çıkış girişin aynısıdır ($Y = A$). Buffer'ın kullanım nedeni elektrikseldir: bir çıkış birçok kapının girişini sürebilir, ama bir çıkışın sağlayabileceği akımın bir üst sınırı vardır. Akım ve gerilim seviyesini korumak ve yenilemek için buffer kullanılır. Hoca bunu santralden eve gelen ADSL hattına benzetti: yol üzerindeki kutularda işaret temizlenip kuvvetlendirilerek hatta yeniden verilir.

### 10.3 AND, OR ve MIN/MAX yorumu

- AND: girişlerden herhangi biri 0 ise çıkış 0; yalnız bütün girişler 1 iken çıkış 1.
- OR: girişlerden herhangi biri 1 ise çıkış 1; yalnız bütün girişler 0 iken çıkış 0.

Hoca AND'i bir **MIN** kapısı (girişlerin en küçüğünü verir), OR'u bir **MAX** kapısı (girişlerin en büyüğünü verir) olarak düşünmeyi önerdi.

### 10.4 NAND, NOR, XOR, XNOR

Dijital tasarımda AND ve OR yerine çoğunlukla NAND ve NOR kullanılır. Bunun nedeni, hep aynı tip kapılarla bütün lojik fonksiyonların gerçeklenebilmesi ve transistör seviyesinde daha az transistörle yapılabilmeleridir. Hoca flash belleklerin arkasındaki mantığın NAND olduğunu belirten ürün tanımlarına örnek verdi.

- NAND: AND'in ardından NOT; doğruluk tablosunda AND'in tersini verir. Sembolde çıkıştaki yuvarlak tersleme demektir.
- NOR: OR'un ardından NOT; OR'un tersini verir.
- XOR: girişler aynıysa 0, farklıysa 1. $\;Y = \bar{A}B + A\bar{B}$
- XNOR: XOR'un tersi. $\;Y = AB + \bar{A}\bar{B}$

### 10.5 Çok girişli kapılar

Slayttaki örnekler (ekrandan, 02:20:00); doğruluk tablosu satırları ikilik sırayla listelenir:

| A | B | C | NOR3: $Y=\overline{A+B+C}$ | AND3: $Y=ABC$ |
|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 0 |
| 0 | 0 | 1 | 0 | 0 |
| 0 | 1 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 | 0 |
| 1 | 0 | 0 | 0 | 0 |
| 1 | 0 | 1 | 0 | 0 |
| 1 | 1 | 0 | 0 | 0 |
| 1 | 1 | 1 | 0 | 1 |

Çok girişli AND'de de MIN yorumu geçerlidir: çıkışın 1 olması için bütün girişler 1 olmalıdır. NOR, girişlerin en büyüğünü alıp tersini verir; yani OR'un tersi gibi çalışır. Slaytta çok girişli XOR'un tek eşlik (odd parity) fonksiyonu olduğu da yazılıdır.

### 10.6 Kapıların HDL ile tanımı

Ders kitabında kapı örnekleri SystemVerilog ile verilmiştir. Hoca SystemVerilog kodunun doğrudan Verilog derleyicisiyle derlenemeyeceğini, uyumlu hâle getirmek için değiştirmek gerektiğini belirtti. Gösterilen örnekte A, B, C girişli ve Y1-Y5 çıkışlı bir kara kutu vardı. İçinde:

- A girişinden Y1 üreten bir NOT kapısı,
- A ve B'den Y2 üreten bir AND kapısı,
- A, B ve C'den Y3 üreten 3 girişli bir OR kapısı,
- B ve C'den Y4 üreten 2 girişli bir kapı, <!-- BELİRSİZ: Y4 kapısının türü altyazıda "birinin end" diye bozuk geçiyor (NAND olabilir); kod karesi elde yok. -->
- A ve C'den Y5 üreten bir XOR kapısı.

Bu kapılar dilde hazır (built-in) olarak bulunur. Devre şeması olarak yapılan tasarımların Verilog karşılıkları bu yapıdadır. Örneğin bir MUX kapı seviyesinde ya da bir lojik ifade üzerinden tanımlanabilir; ayrıntılar uygulama haftasında görülecek.

### 10.7 Boole cebri ve tam kümeler

Boole cebri önce soyut bir matematik olarak ortaya çıkmıştır: AND ve OR adlı fonksiyonları tanımlar. Lojik devre tasarımı ise bu fonksiyonlara fiziksel gerçeklemeler üretir; bu gerçeklemeler önce mekanik, sonra elektromekanik, sonra elektronik sistemlerle yapılmıştır.

- AND, OR ve NOT temel fonksiyonlardır. Bunları gerçekleyebilen bir düzenekle Boole cebri yürütülebilir ve bir hesaplama birimi tasarlanabilir.
- {AND, OR, NOT} bir **tam küme** (complete set) oluşturur: bütün lojik fonksiyonlar bu kapılarla yapılabilir.
- NAND kapısı tek başına bir tam kümedir: AND, OR ve NOT, NAND kapılarından türetilebilir.
- NOR kapısı da tek başına bir tam kümedir.

## 11. Lojik Seviyeler ve Gürültü Payı

Lojikte ayrık değerlerle çalışılır, ama bunların fiziksel karşılıkları elektriksel seviyelerdir. İdealde 0 V'un lojik 0'a, 5 V'un lojik 1'e karşılık gelmesi beklenir (ekrandan, 02:25:00). Slayttaki sorular: 4,99 V 0 mı 1 mi? Peki 3,2 V?

Gerçekte tellerin direnci vardır, bir çıkış birden çok girişi sürer, akım ve gerilim düşer, ortamdaki elektromanyetik dalgalar girişim yapar. Hoca örnek olarak telin direnci yüzünden girişte 4,5 V hissedilebileceğini söyledi. Veri tel üzerinde ne kadar uzun yol alırsa gerilim düşümü o kadar artar; yol ne kadar genişse teller arası etkileşim o kadar artar. Bu bozucu etkilere karşı sabit tek bir gerilim değeri yerine aralıklar tanımlanır. Lojik devreler dersinde bir kapı entegresinin veri sayfasında verilen aralıklar bunlardır. Aralık kullanmak sistemin gürültüye karşı gürbüzlüğünü artırır.

Slayttaki yapı, bir sürücü (driver) kapının çıkışı ile bir alıcı (receiver) kapının girişini karşılaştırır (ekrandan, 02:30:00):

- **Çıkış karakteristiği (sürücü):** Kapı lojik 1 ürettiğinde teldeki gerilimin $V_{OH}$ ile $V_{DD}$ arasında, lojik 0 ürettiğinde $V_{OL}$ ile GND arasında olmasını garanti eder. Çıkışı devrenin kendisi ürettiği için bu aralıklar daha dar, uçlara daha yakındır. Arada sürücünün girmemeye çalıştığı belirsiz bir bölge vardır.
- **Giriş karakteristiği (alıcı):** Girişteki gerilim $V_{IH}$ ile $V_{DD}$ arasındaysa lojik 1, $V_{IL}$ ile GND arasındaysa lojik 0 olarak algılanır. Bu aralıklar daha geniştir; yoldaki kayıpları telafi edecek esneklik içerir. $V_{IL}$ ile $V_{IH}$ arası **yasak bölgedir** (forbidden zone).

Çıkışta sıkıştırılan aralık, girişte bir pay olarak kullanılır. Telafi edilebilen gürültü miktarları:

$$NM_H = V_{OH} - V_{IH} \qquad NM_L = V_{IL} - V_{OL}$$

$NM_H$ lojik 1 için, $NM_L$ lojik 0 için tolere edilebilen gürültüdür.

Hoca bu anlatımın aslında bir buffer üzerinden yapıldığını belirtti. İdeal bir buffer'da belli bir eşik değerin altındaki giriş lojik 0, üstündeki lojik 1 olarak algılanır; çıkış da eşiğin altında hep 0, üstünde hep 1 olur. Gerçek bir buffer'ın transfer eğrisinde iki doyum bölgesi ve aradaki kuvvetlendirme bölgesi vardır. Eğrinin dirsek yaptığı noktalar, entegrenin pay (margin) değerlerini belirler: girişin ne zamana kadar lojik 0 sayılacağı, çıkışın ne zamandan sonra lojik 1 sayılacağı bu dirseklerden tanımlanır. Dirseklerin eğimleri farklı olabileceği için gerçek bir buffer entegresinde telafi edilebilen aralıklar asimetrik olabilir.

## 12. Transistörler ve CMOS Kapılar

### 12.1 BJT, MOSFET ve lojik aileler

- **BJT:** Baz ucuna uygulanan küçük bir akımla büyük bir akım açılıp kapatılır. BJT'lerden oluşan lojik kapı ailelerine **TTL** denir.
- **MOSFET:** Küçük bir gerilim değişimiyle büyük bir gerilim kontrol edilir. MOS teknolojisiyle üretilen lojik kapılarda nMOS ve pMOS transistörler birlikte kullanılır; buna **tümleyen MOS (CMOS)** teknolojisi denir.

Kapılar yalnız pMOS ya da yalnız nMOS transistörlerle de yapılabilirdi. CMOS, enerji tüketimini azaltmak için geliştirilmiştir:

- CMOS'ta enerji yalnız çıkış seviyesi değişirken harcanır.
- TTL'de hem seviye korunurken hem de seviye geçişlerinde enerji harcanır.
- Yalnız nMOS ya da yalnız pMOS ile yapılsaydı, durumlardan birinde sürekli enerji harcanır, geçişlerde de harcanırdı.

Bu teknolojilerin düşük gerilimli (low voltage) versiyonları da vardır.

### 12.2 MOS transistörün yapısı ve anahtar davranışı

MOS transistörün kapı (gate), akaç (drain) ve kaynak (source) olmak üzere üç ucu vardır; MOS adı metal, oksit, silisyum katmanlarından gelir. Kapının altındaki silisyum oksit tabaka yalıtkandır; kapıdan kaçak akımı olabildiğince engeller. Yapı gerilim kontrollüdür: kapı gerilimi akaç ile kaynak arasındaki yolu açıp kapatır.

Yarı iletken tarafında, silisyum tabana bir fazla elektronu ya da bir fazla boşluğu olan atomlar katkılanarak P tipi ve N tipi bölgeler oluşturulur. P ve N bölgelerinin art arda bağlanması diyot oluşturur; iki yapının sırt sırta bağlanması temel transistör yapısını verir. nMOS'ta kapıya pozitif gerilim uygulandığında serbest elektronlar kapının altına çekilir ve kaynak ile akaç arasında bir kanal oluşur; böylece bağlantı sağlanır.

Transistörlerin kuvvetlendirme bölgesindeki çalışması elektronik devreler dersinde görülmüştür; dijital tasarımda ise yalnız anahtar gibi davrandıkları doyum durumları ilgilendirir:

- **nMOS:** Kapıda 1 varsa akaç-kaynak yolu iletimdedir, 0 varsa yol kopuktur.
- **pMOS:** Sembolde kapı ucunda bir yuvarlak vardır. Kanal oluşması için kapıya 0, kanalı kapatmak için 1 verilir.

Slayttaki kural (ekrandan, 02:40:00): nMOS iyi 0 geçirir, bu yüzden kaynağı GND'ye bağlanır; pMOS iyi 1 geçirir, bu yüzden kaynağı $V_{DD}$'ye bağlanır.

### 12.3 CMOS kapı yapısı

CMOS bir kapıda girişler hem üstteki pMOS **çekme-yukarı** (pull-up) ağına hem alttaki nMOS **çekme-aşağı** (pull-down) ağına gider; çıkış iki ağın birleştiği noktadan alınır (ekrandan, 02:40:00 ve 02:45:00). Kararlı durumda iki ağdan yalnız biri iletimdedir. Besleme ile toprak arasındaki yol yalnız girişler değişirken bir anlığına açılır; bu yüzden yalnız o anda enerji kaybı vardır. Bunu sağlayan, pMOS'ların 0 ile, nMOS'ların 1 ile iletime geçmesi ve girişin her ikisine ortak gitmesidir.

### 12.4 CMOS NOT kapısı

NOT kapısının bir girişi ve bir çıkışı vardır: $Y = \bar{A}$. Doğruluk tablosu: $A=0 \Rightarrow Y=1$, $A=1 \Rightarrow Y=0$.

Transistör yapısı: $V_{DD}$ bir pMOS üzerinden, ardından bir nMOS üzerinden GND'ye bağlanır; çıkış iki transistörün ortasından alınır.

- $A = 0$: pMOS iletimde, $V_{DD}$ çıkışa taşınır. nMOS'un kapısında 0 olduğu için kapalıdır; GND çıkışa ulaşamaz. Çıkışta $V_{DD}$, yani lojik 1 görülür.
- $A = 1$: pMOS kapalı, $V_{DD}$ çıkışa ulaşamaz. nMOS iletimde, GND çıkışa gelir. Çıkışta lojik 0 görülür.

Yani iki transistörle bir NOT kapısı yapılabilir.

### 12.5 CMOS NAND kapısı

NAND'da pMOS'lar paralel, nMOS'lar seri bağlıdır.

- Seri nMOS'lar yalnız iki giriş de 1 iken iletimdedir; ancak o zaman çıkış GND'ye çekilir ve 0 olur.
- Paralel pMOS'larda girişlerden herhangi biri 0 ise ilgili pMOS iletimdedir ve $V_{DD}$ çıkışa aktarılır; çıkış 1 olur.

Durum durum:

- Girişlerden herhangi biri 0 ise N1 ya da N2 (ya da ikisi) kapalıdır, GND ile bağlantı kopar; P1 ya da P2 (ya da ikisi) iletimdedir. Çıkış $V_{DD}$'ye bağlanır: $Y = 1$.
- A ve B ikisi de 1 ise pMOS'lar kapalı, nMOS'lar iletimdedir: $Y = 0$.

### 12.6 3 girişli CMOS NOR kapısı

NOR'da girişlerden herhangi biri 1 iken çıkış 0 olmalıdır. Bu yüzden GND'ye bağlı nMOS'lar birbirine **paralel**, $V_{DD}$'ye bağlı pMOS'lar **seri** bağlanır.

- A, B, C'den herhangi biri 1 olduğunda ilgili nMOS iletime geçer ve GND, üç paralel yoldan biri üzerinden çıkışa bağlanır.
- Aynı durumda pMOS'lardan en az biri kapalı olduğu için $V_{DD}$ çıkışa ulaşamaz. Çıkış 0'dır.
- Yalnız üç giriş de 0 iken nMOS'lar kapalı, pMOS'lar iletimdedir ve çıkışta lojik 1 görülür.

Bu, NOR kapısının doğruluk tablosunu sağlar.

> **Ders sonrası not:** Hoca anlatırken bir yerde "A, B, C'den herhangi biri 0 olduğunda GND'yi çıkışa bağlar" dedi, hemen ardından "herhangi biri 1 olduğunda" diye düzeltti. Doğrusu: paralel nMOS'lardan biri, girişi 1 olduğunda iletime geçer.

Güç tüketimiyle ilgili kalan kısım sonraki derse bırakıldı.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:25:16; ekrandan, 01:30:00 ve 01:35:00): $1$'den $N$'ye kadar olan sayıları temsil etmenin maliyeti (karakter sayısı × basamak sayısı) en küçük olan taban hangisidir?

> **Çözüm (derste verildi):** Maliyet $n \log_n N = \dfrac{n \ln N}{\ln n}$. $\ln N$ sabittir. $\dfrac{d}{dn}\dfrac{n}{\ln n} = \dfrac{1}{\ln n} - \dfrac{1}{\ln^2 n} = 0 \Rightarrow \ln n = 1 \Rightarrow n = e$. Ayrık en yakın tam sayı taban 3'tür.

**Soru 2** (ekrandan, 01:35:00): $(+\,-\,+\,0)_3$ dengeli üçlük sayısının onluk değeri nedir?

> **Çözüm (derste verildi):** $27 - 9 + 3 + 0 = 21$.

**Soru 3** (derste sözlü, 02:06:19; ekrandan, 02:05:00): $(+\,-\,0\,+\,+)_3$ sayısının onluk değeri nedir ve negatifi karakter seviyesinde nasıl bulunur?

> **Çözüm:** $81 - 27 + 0 + 3 + 1 = 58$ (derste sözlü hesapta 68 denmişti; doğrusu 58, python ile doğrulandı). Negatifi: her $+$ yerine $-$, her $-$ yerine $+$ yazılır, $0$'lar kalır: $(-\,+\,0\,-\,-)_3 = -58$.

**Soru 4** (derste sözlü, 01:55:40): 8 bitlik işaret-büyüklükte aralık $-127..+127$ olduğuna göre 255 değer yazılabiliyor; 8 bitin ifade edebildiği 256. gösterim nereye gitti?

> **Çözüm (derste verildi):** Sıfırın iki gösterimi vardır: $00000000 = +0$ ve $10000000 = -0$.

**Soru 5** (ekrandan, 01:55:00): 4 bit işaret-büyüklükte $+6$ ve $-6$'yı yazın ve toplayın.

> **Çözüm (derste verildi):** $+6 = 0110$, $-6 = 1110$, toplam $10100$; sonuç sıfır değildir, bu gösterimde toplama doğrudan çalışmaz.

**Soru 6** (ekrandan, 02:00:00): $10101100$ sayısının ikiye tümleyenini bulun.

> **Çözüm (derste verildi):** Bire tümleyen $01010011$, $+1$ → $01010100$. Pratik yolla da sağdan ilk 1 dahil aynen bırakılıp kalanlar ters çevrilerek aynı sonuç bulunur.

**Soru 7** (ekrandan, 02:05:00): $6_{10} = 0110_2$'nin işaretini çevirin; ikiye tümleyendeki $1001_2$'nin onluk değeri nedir?

> **Çözüm (slaytta verildi):** $1001 + 1 = 1010_2 = -6_{10}$. $1001$'in ikiye tümleyeni $0110 + 1 = 0111_2 = 7$, dolayısıyla $1001_2 = -7_{10}$.

**Soru 8** (ekrandan, 02:25:00): 0 V lojik 0, 5 V lojik 1 ise 4,99 V 0 mı 1 mi? 3,2 V ne olur?

> **Çözüm (derste verildi, genel olarak):** Tek bir gerilim değeri değil aralıklar kullanılır. Bir gerilimin 1 sayılması için girişte $V_{IH}$ ile $V_{DD}$ arasında, 0 sayılması için $V_{IL}$ ile GND arasında olması gerekir. 4,99 V tipik bir 5 V'luk lojikte 1 aralığındadır. 3,2 V'un ne sayılacağı, kapının $V_{IH}$ ve $V_{IL}$ değerlerine bağlıdır; yasak bölgeye düşerse tanımsızdır. <!-- BELİRSİZ: hoca 3,2 V için somut bir eşik değeri söylemedi. -->

## Dersin Toparlaması

Bu derste işlemci tasarımının hiyerarşik bir yaklaşımla yürütüldüğü ve dijital soyutlamanın temel strateji olduğu anlatıldı. Uzmanlık alanları bu hiyerarşinin farklı katmanlarına odaklanır. Bir katmandaki tasarımcının sürecin tamamını bilmesi gerekmez; bunu mümkün kılan, ardışık bloklar arasındaki giriş ve çıkışların tam ve eksiksiz tanımlanmasıdır. Hoca bunun yazılım, donanım ya da karma bütün mühendislik işlerinde en çok karşılaşılacak konu olduğunu vurguladı: giriş ve çıkışları iyi tanımlanmış bir iş hızlı kurgulanır ve test edilir, tanımlanmamış bir iş çok sayıda döngüyle ve büyük olasılıkla bitmeyen bir süreç olarak yürür.

Bu çerçevede taban ekonomisi, ikilik, onaltılık ve dengeli üçlük gösterimler, işaretli sayılar, işaret genişletme, lojik kapılar, Boole cebrinin tam kümeleri, lojik seviyeler ve gürültü payları, son olarak da transistörlerden CMOS NOT, NAND ve NOR kapılarının nasıl kurulduğu ele alındı. Güç tüketimine ilişkin kalan kısım sonraki derste tamamlanacak; ardından kombinasyonel mantık tasarımına geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
