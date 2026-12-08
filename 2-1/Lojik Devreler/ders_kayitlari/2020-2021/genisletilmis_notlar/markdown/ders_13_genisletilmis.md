# Ders 13 Genişletilmiş Notu: Saklayıcılar, Sayıcılar ve Bellek Elemanları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Konunun yeri ve flip-floplardan saklayıcılara geçiş
- 2. Saklayıcılar (registers)
- 3. Sayıcılar (counters)
- 4. Örnek: hazır sayıcıdan 3 ile 14 arasında sayan sayıcı
- 5. Bellekler: sözcük, adres ve boyut
- 6. RAM: uçlar, statik ve dinamik RAM
- 7. Bellek hücresi ve RAM iç mimarisi
- 8. ROM ailesi ve içerik adreslemeli bellek
- 9. Programlanabilir ardışıl devreler
- Örnek Sorular
- Dersin Toparlaması

## 1. Konunun yeri ve flip-floplardan saklayıcılara geçiş

Ders, lojik devrelerin elektronik devrelerle ve sonraki derslerle ilişkisini kurarak başladı. Elektronik tarafı ileride gömülü sistemler (embedded systems) dersleriyle kesişir. Lojik tarafı ise bilgisayar donanımı ve bilgisayar mimarisi derslerine temel oluşturur; bilgisayar mimarisi de assembly ve işletim sistemleri derslerinin temelidir. Bu derste görülen saklayıcılar (registers), sayıcılar (counters) ve bellek elemanları (memory components) bu yüzden mimari ve gömülü sistemlere hazırlık niteliğindedir. Hoca dersi "sözel ağırlıklı, tanıtım ağırlıklı" olarak tanımladı; ayrıntılar mimari ve donanım derslerinde görülecektir.

Saklayıcı, sayıcı ve bellek elemanları ardışıl lojik devre tasarımında ve sayısal uygulamalarda çok kullanılır. Temel amaçları verinin belli bir süre saklanması, üzerinde işlem yapılıp yeniden saklanması ve aktarılmasıdır.

Şimdiye kadar görülen en basit saklama yapıları flip-floplar (dört tip) ve tutuculardır (latches). Bunların hepsi bir bitlik saklama yapar. Durum sayısı arttıkça ve hafızada tutulması gereken birimler çoğaldıkça, flip-floplar ve elektronik devre yapıları birleştirilerek daha büyük hafıza elemanları kurulur. Tasarlanan devrenin giriş-çıkış parametreleri ve fonksiyonel davranışı genişledikçe de aynı yola gidilir.

Tahtada önce iki kutu (flip-flop ve tutucular) çizildi: flip-flopların 4 tipi ve SR tutucular (latches). Sonra "Registers (Saklayıcılar)" başlığı altında saklayıcı, her biri bir bit tutan **hücrelerden** oluşan bir dizi olarak gösterildi. Saklayıcının genişliği 4 bit, 8 bit, 16, 32 ya da 64 bit olabilir (ekrandan, 00:25:00).

<!-- BELİRSİZ: 00:23:07–00:28:12 arasında altyazı aynı cümlenin tekrarından ibaret (Whisper hatası). Bu aralığın sözlü anlatımı kayıp; aşağıdaki saklayıcı çizimi tahtadan aktarıldı. -->

## 2. Saklayıcılar (registers)

### 2.1 Saklayıcı ve bayrak saklayıcı

Saklayıcı, n tane flip-flopun bir arada çalışarak n bitlik bilgi tuttuğu yapıdır. Hocanın tahtaya çizdiği dört bitlik saklayıcı şöyledir (ekrandan, 00:30:00):

- Dört flip-flop yan yana durur; en soldaki en anlamlı bit (MSB), en sağdaki en anlamsız bittir (LSB).
- Her flip-flopun bir veri girişi vardır: $G_3, G_2, G_1, G_0$.
- Saat (CLK) hattı bütün flip-flopların saat girişine ortak bağlanır.
- Kırmızı ortak bir **Sıfırla/RESET** hattı bütün flip-flopları sıfırlar.
- Mavi ortak bir **SET/Yükle** hattı bütün flip-floplara bağlanır.
- Flip-flopların $Q$ çıkışları Ç3, Ç2, Ç1, Ç0 olarak dışarı alınır (altyazıda "çıkış 3, çıkış 2, çıkış 1, çıkış 0").

Tahtanın altına kırmızıyla şu not düşüldü: "Saklayıcı tuttuğu/sakladığı veri üzerinde işlem yapmaz." (ekrandan, 00:30:00)

Saklayıcının bitleri her zaman tek bir sayıyı (işaretli ya da işaretsiz) tutmak için kullanılmaz. Bir bit bir görev için, başka bir bit başka bir görev için, bir diğeri n'inci görev için tutuluyorsa saklayıcı bir **bayrak (flag)** yapısı olarak adlandırılır. Bayraklar bazı değişkenlerin varlığını ya da yokluğunu veya onlara ait durumları gösterir.

Saklayıcı genel olarak tuttuğu veri üzerinde işlem yapmaz; yalnız saklar.

### 2.2 Ötelemeli saklayıcı (shift register)

Bazı saklayıcılar içinde tuttukları bitleri (sabit bayrak yerleri yoksa) bit düzeyinde sağa ya da sola öteler. Bunlara **ötelemeli saklayıcı** ya da **shift register** denir.

Hoca ötelemenin sayısal anlamını bir örnekle sordu: $101$ dizisini bir bit sola kaydırmak $1010$ verir. Bu, sayıyı 2 ile çarpmaktır ($5 \to 10$). Bir bit sağa kaydırmak ise sayının basamak değerlerini azaltır, yani sayıyı ikilik olarak 2'ye böler.

Öteleme saklayıcılarında ayrıca bir öteleme ucu (shift ucu) bulunur. Bu uç 1 olduğu sürece saklayıcı her saat çevriminde ötelemeye devam eder. Tahtada ötelemeli saklayıcı bir blok olarak çizildi: n bitlik saklayıcı, giriş $G_i$, çıkış Çi, "ötele" (shift) girişi, CLK girişi ve Sıfırla ucu (ekrandan, 00:35:00).

### 2.3 Giriş ve çıkış biçimine göre saklayıcılar

Hoca n bitlik bir saklayıcıyı bir dizi gibi çizdi: n bitlik giriş, n bitlik çıkış ve bir saat (clock) ucu. Verinin giriş ve çıkış biçimine göre dört yapı vardır:

- **PIPO (parallel input, parallel output):** Bütün bitler aynı anda yüklenir, çıkışlar da aynı anda paralel alınır.
- **PISO (parallel input, serial output):** Yükleme paraleldir; n bit aynı anda girer. Çıkış seri alınır: n saat çevrimi boyunca dizi yavaş yavaş dışarı çıkar.
- **SISO (serial input, serial output):** n bit seri olarak girer; dolduktan sonra çıkışta da seri olarak alınır. Paralel yükleme yapılmaz.
- **SIPO (serial input, parallel output):** n bit seri olarak doldurulur; dolduktan sonra çıkış bir anda paralel verilir.

Paralel, bütün bitlerin aynı anda girmesi ya da çıkması; seri ise bitlerin tek tek girmesi ya da çıkması demektir. Seri girişli ve seri çıkışlı saklayıcılara aynı zamanda **shift register** denir. Tahtada PIPO n bit paralel giriş oklarıyla, SISO "seri" giriş ve "seri" çıkışlı bir dizi olarak, SIPO ise seri girişli ve alttan n paralel çıkışlı bir dizi olarak çizildi; SISO'nun yanına "Shift Register" yazıldı (ekrandan, 00:35:00).

Hoca daha sonra PIPO çizimini seriye çevirdi: girişler artık birbirini takip eder. Her flip-flopun girişi bir öncekinin çıkışına bağlanır, girişe seri giriş (serial input) gelir, en son flip-flopun çıkışı seri çıkış (serial output) olur. Her saat çevriminde her bit bir sonraki flip-flopa aktarılır.

### 2.4 Üniversal saklayıcı

Bu işlemlerin hepsini yapabilen saklayıcılara **üniversal saklayıcı** denir. Üniversal saklayıcı paralel giriş ve paralel çıkış yapabilir; ayrıca tanımlanmış seri giriş ve seri çıkış uçlarını da kullanabilir. Örneğin paralel yükleme yapılmış ve veri hazır (data ready) olduğunda çıkışın seri alınmasını sağlayan uçları vardır. Dört çalışma biçiminden hangisinin kullanılacağı seçme uçlarıyla ($S_1$, $S_0$) belirlenir. Tahtada üniversal saklayıcı solda paralel girişler $P_i$ ve seçme girişi $S$, sağda paralel çıkışlar $P_o$ ve ayrı bir seri çıkış ucu olan bir blok olarak çizildi (ekrandan, 00:35:00). Saklayıcının kaç bitlik olacağı (8, 16, 32, 64) kullanılan yapıya göre seçilir.

### 2.5 Saklayıcı ile RAM karşılaştırması

Hoca RAM konusuna geçmeden önce kısa bir karşılaştırma yaptı. Mikroişlemcinin içinde hem saklayıcılar hem RAM yapıları bulunur. Saklayıcılar flip-floplardan oluşur, pahalı devre elemanlarıdır ve anlık, hızlı işlem gereken yerlerde kullanılır; az sayıda bit tutarlar ama hızlıdırlar. RAM'ler statik ve dinamik olarak ikiye ayrılır, elektronik gerçeklemelerle yapılır ve daha çok bilgi tutar. Hangisinin seçileceği maliyeti doğrudan etkiler.

## 3. Sayıcılar (counters)

### 3.1 Tanım

Sayıcılar saklayıcılar gibi n bitlik bilgi tutar; en önemli farkları her saat çevriminde tuttukları değeri belirli bir sırada değiştirmeleridir.

Hocanın örneği: bir mağazaya ya da kapıdan giren kişi sayısını sayan bir durum belleği düşünelim. Sayı birden beşe birden atlamaz; bir, iki, üç, dört diye ilerler. Durumlar belli bir sırayı (sekansı) izlediğinde ya da programın çözdüğü problem böyle bir saklama gerektirdiğinde sayıcı kullanmak esnek bir tasarıma imkân verir ve tasarımı kolaylaştırır.

### 3.2 Sınıflandırma

Sayıcılar beş ölçüte göre adlandırılır:

1. **Bit sayısına göre:** 4 bitlik, 8 bitlik, 32 bitlik gibi.
2. **Sayma sırasına ve şekline göre:** yukarı doğru (0000, 0001, 0010, 0011, ...), aşağı doğru ya da özel sayma (ör. 1, 3, 5, 7 ya da 9, 7, 5, 3).
3. **Çalışma moduna göre:** tek modlu ya da çift modlu. Bazı sayıcılar bir uçtaki bite göre yukarı ya da aşağı sayabilir, yani iki görevi de yapar; bazıları yalnız yukarı sayar.
4. **Durum sayısına göre:** modulo sayıcı ya da 5 durumlu sayıcı gibi.
5. **Geçiş fonksiyonlarının zamanlamasına göre:** senkron ve asenkron sayıcılar.

### 3.3 İkili sayıcı

n bitlik ikili sayıcı $0$ ile $2^n - 1$ arasında yukarı ya da aşağı sayar. 4 bitlik bir sayıcı 0000, 0001, 0010, 0011, 0100, ... diye ilerler ve 15'e (1111) kadar gider; hepsi 1 olduktan sonra başa döner.

### 3.4 BCD (ikili kodlanmış ondalık) sayıcı

Çalışma mantığı ikili sayıcıya benzer ve 4 bitliktir. 0000'dan başlar, en fazla 1001'e (9) kadar gider ve sonra başa döner. Tahtada ikili sayıcı sütunu 0000, 0001, 0010, 0011, 0100, ..., 1001 (9), ..., 1111 (15) diye yazıldı; BCD sütununda 0000 ile 1001 arasında çift yönlü bir ok ve 1001'den 0000'a dönüş oku çizildi (ekrandan, 00:45:00). Yalnız 0–9 aralığında tanımlıdır.

### 3.5 Gray kod sayıcı

Gray kod sayıcı n bitlik olabilir ve ikili sayıcı gibi n bitlik çıkış için $2^n$ farklı durum saklar. Farkı, sayma sırasının ardışık iki durum arasında yalnız bir bit değişecek biçimde düzenlenmesidir.

Hoca diziyi adım adım kurdu. 0000'dan sonra 0001 gelir; yalnız bir bit değişti. 0001'den sonra 0010 gelemez, çünkü iki bit değişir; bunun yerine 0011 gelir. Sonra 0010 gelir (üçten ikiye "düşülür"). Sonra 0110 ve 0111 gelir ve dizi böyle sürer.

> **Ders sonrası not:** Hoca dizinin "1111'den sonra 1110 ile tamamlandığını" söyledi. 1111'den sonra gerçekten 1110 gelir, ama 4 bitlik yansımalı Gray kod dizisi orada bitmez. Tam dizi (python ile üretildi): 0000, 0001, 0011, 0010, 0110, 0111, 0101, 0100, 1100, 1101, 1111, 1110, 1010, 1011, 1001, 1000. Son değer 1000'dir ve buradan 0000'a dönüşte de tek bit değişir.

### 3.6 Halka (ring) sayıcı

Hoca 8 bitlik bir halka sayıcı örneği verdi. Halka sayıcıda yalnız bir basamak 1, diğer bütün basamaklar 0'dır. 1 her saatte bir basamak kayar: 00000001'den başlayıp basamakları "taraya taraya" 10000000'a kadar gider. Bu yüzden basamak değerinin belirtileceği işlerde, örneğin basamakları sırayla kontrol etmek ya da maskeleme yapmak için kullanılır.

### 3.7 Modulo-n sayıcı

Modulo-n sayıcı ikili sayma yapar ama n'e varmadan başa döner. Hocanın örneği 4 bitlik bir modulo 7 sayıcıydı: 0000'dan başlayıp sırayla 6'ya kadar sayar, sonra tekrar başa döner. Modulo 10 ve modulo 12 sayıcılar da aynı mantıkla kullanılır.

### 3.8 Ripple sayıcı ve senkron sayıcı

Ripple sayıcı ikili sayıcı gibi düşünülebilir; farkı asenkron davranmasıdır. Senkron sayıcılarda saat işareti bütün flip-floplara ortak uygulanır. Ripple sayıcıda ise saat yalnız en anlamsız haneye ait flip-flopa uygulanır. Diğer flip-floplara bir önceki flip-flopun çıkışı uygulanır; her biri bir öncekindeki değişimle tetiklenir. Böylece asenkron bir yapı elde edilir.

## 4. Örnek: hazır sayıcıdan 3 ile 14 arasında sayan sayıcı

Hoca tahtaya şu soruyu yazdı ve çözdü (ekrandan, 00:50:00): *"Hazır 4 bitlik paralel yükleme yapma özelliği olan Modulo-16 sayıcı kullanarak 3–14 arasında sayan bir sayıcı tasarlayınız."* Çözüm için tahtada üç sütunlu bir tablo açıldı: Şimdiki Durum ($Q_3Q_2Q_1Q_0$), Sonraki Durum ($Q_3Q_2Q_1Q_0$) ve tetikleme/fonksiyon sütunu.

**Verilen:** 4 bitlik sayıcı; çıkışlar $Q_3Q_2Q_1Q_0$; paralel veri girişleri $D_3D_2D_1D_0$; yükle (load) ucu; saat ucu. Sayıcı kendi başına 0'dan 15'e sayar.

**Durum sırası:** Şimdiki durum ve sonraki durum tablosu düşünülürse 3'ten sonra 4, 4'ten sonra 5 gelir ve bu böyle 14'e (1110) kadar sürer. 14'ten sonra 15'e değil, tekrar 3'e dönülmesi gerekir. Dolayısıyla tasarım yalnız 14'e varıldığında bir tetik üretmekten ibarettir.

**Çözüm:**

1. Paralel yükleme girişlerine sabit olarak 3 bağlanır: $D_3 = 0$, $D_2 = 0$, $D_1 = 1$, $D_0 = 1$ (en anlamlı giriş $D_3$; tahtada 0011, ekrandan, 00:55:00).
2. Sayıcının 14 olduğunu anlamak için 14'ün bitlerine bakılır: $1110$, yani $Q_3 = Q_2 = Q_1 = 1$ ve $Q_0 = 0$.
3. Bunu tanıyan bir VE kapısı kullanılır: $\text{LOAD} = Q_3 \, Q_2 \, Q_1 \, \overline{Q_0}$. Hoca $Q_0$ girişindeki tümleyeni kapı girişine konan küçük bir yuvarlakla (DEĞİL) gösterdi; bu yuvarlak aldığı girişin tersini uygular.
4. VE kapısının çıkışı yükle ucuna bağlanır. Sayıcı 14'e geldiğinde kapı 1 verir, sayıcı yüklemeye zorlanır ve sonraki saatte 3 yüklenir.

**Sonuç:** Sayıcı 3, 4, 5, ..., 14, 3, 4, ... diye 3 ile 14 arasında gidip gelir. (Python ile, yüklemenin saatle eşzamanlı olduğu varsayılarak simüle edildi: 3'ten başlayan 15 adım 3, 4, ..., 14, 3, 4, 5 verdi.)

> **Ek bilgi (derste anlatılmadı):** Burada büyük olasılıkla yükleme ucunun senkron olduğu, yani yüklemenin bir sonraki saat kenarında yapıldığı varsayılır. Yükleme asenkron olsaydı sayıcı 14'e ulaşır ulaşmaz 3 yüklenirdi ve 14 durumu yalnız çok kısa bir süre görülürdü; o durumda tanınacak değer büyük olasılıkla 15 olmalıydı.

## 5. Bellekler: sözcük, adres ve boyut

Hoca daha büyük bellek yapılarının listesini tahtaya yazdı: Bellekler (RAM, ROM, PROM, EPROM, $E^2PROM$, CAM) (ekrandan, 00:55:00).

### 5.1 Sözcük (word)

Bellekler, **sözcük (word)** denen bit gruplarının topluca saklandığı birimlerdir. Sözcük, bellekteki n bitlik anlamlı parçadır. RAM'ler 8, 16, 32 bit gibi farklı sözcük büyüklüklerine sahiptir; bunlar aslında oluşturulan dizilerin boyutlarıdır.

### 5.2 Adres ve sözcük genişliği

Bir bellek iki temel büyüklükle tanımlanır:

- **Dizi (göz) sayısı:** Bellekteki gözler adreslerle tutulur. Hoca belleği bir bina gibi düşündürdü: 8 göz varsa 8 katı (kapı numarasını) adresleyebilmek gerekir. 8 adres için 3 bit yeter: 000, 001, 010, 011, 100, 101, 110, 111 (tahtada 8 satırlık bellek tablosunun yanına yazıldı, ekrandan, 01:00:00).
- **Sözcük genişliği:** Her dairenin genişliği, yani bellek gözünün genişliğidir.

RAM ve ROM adlandırmasında $32 \times 8$ bellek, 32 daire bulunduğunu ve her dairenin genişliğinin 8 bit (sözcük uzunluğu) olduğunu söyler. 32 daireden hangisine ulaşılacağını seçmek için $2^5 = 32$ olduğundan 5 bitlik adres gerekir; bir daireyi saklamak için de sözcük genişliği kadar (8 bit) alan gerekir.

İkinci örnek $512 \times 16$ bellekti: 16 bitlik sözcükler ve $2^9 = 512$ olduğu için 9 bitle adreslenebilen bir yapı. Bu kavram hem RAM hem ROM için geçerlidir.

## 6. RAM: uçlar, statik ve dinamik RAM

### 6.1 RAM'in görevi ve uçları

RAM'ler bilgisayarlarda ve diğer sayısal sistemlerde yoğun olarak kullanılır; koşturulan programların üzerinde işlem yapılan birimleri RAM'de tutulur. RAM'e hem yazılabilir hem okunabilir. Hoca RAM'i bir blok olarak çizdi ve uçlarını şöyle sıraladı:

1. **Oku/yaz ucu ($R/\overline{W}$):** 1 verildiğinde okuma, 0 verildiğinde yazma yapılır. "Yaz"ın üzerindeki çizgi, bu işlemin düşük seviyede (low active) etkin olduğunu gösterir. Yalnız iki durum vardır: oku ve yaz.
2. **Adres:** Hangi gözdeki bilgiye erişileceğini belirtmek için k bitlik adres gerekir. Örneğin $k = 10$ ise $2^{10} = 1024$ daire adreslenebilir; buna 1K denir. Sözcük genişliği 8 bit ise bellek 1K daire ve 8 bitlik sözcüklerden oluşur. Tahtada önce "1K bit" yazılıp üstü çizildi, yerine $1K \times 8$ bit yazıldı (ekrandan, 01:00:00).
3. **Etkin (enable) ucu:** RAM içinde okuma ve yazmanın etkinleştirilmesini sağlar.
4. **Veri uçları:** İki seçenek vardır. Ya ayrı n bitlik veri çıkışı ve n bitlik veri girişi bulunur, ya da hafıza gözüne bağlı, iki yönlü kullanılan ortak bir veri giriş-çıkış ucu bulunur. Ortak uç kullanılırsa girişin mi çıkışın mı yapılacağı oku/yaz ve etkin girişleriyle devrede ayarlanmalıdır.

### 6.2 Statik ve dinamik RAM

RAM'ler **statik RAM (SRAM)** ve **dinamik RAM (DRAM)** olarak ikiye ayrılır.

- **Statik RAM:** Temel saklama birimi flip-flop ve tutuculardır. Maliyeti yüksektir. Devreye elektrik enerjisi uygulandığı sürece saklanan bilgi korunur. Tazeleme gerektirmediği için sayısal sistem tasarımında kullanımı daha kolaydır ve erişimi daha hızlıdır.
- **Dinamik RAM:** Temel saklama birimi, dolma ve boşalma özelliğinden yararlanan kapasitör-transistör ikilileridir. Maliyeti düşüktür. Enerji uygulansa bile gözlerdeki bilgi bir süre sonra kaybolur, çünkü bilgi kapasitelerin üzerindeki elektrik yükü olarak saklanır. Bu yüzden belirli aralıklarla tazelenmesi (refresh) gerekir ve bellek tazeleme mekanizmaları kullanılır. Daha yavaştır.

Bu nedenlerle çok büyük bellek gereksinimi olan yerlerde, yani bellek miktarı arttıkça maliyetin önemli olduğu yerlerde DRAM kullanılır. Az sayıda bilginin hızlı işlenmesi gereken yerlerde SRAM kullanılır. Standart bir PC'deki ana RAM'ler dinamiktir. Mikroişlemcinin cep belleği (cache) ise statik RAM'dir; işlemci merkeziyle ana RAM arasında ara depolamanın yapıldığı, hızlı veri alışverişi gereken bu kısım birkaç megabit mertebesindedir <!-- BELİRSİZ: altyazıda "3 megabit, 10 megabit, 16 megabit" geçiyor; birimin megabit mi megabayt mı olduğu net değil. -->. Hoca, ana bellek de statik seçilseydi haberleşmenin daha hızlı olacağını, ama büyük veri saklanan bu kısımda DRAM ile tasarruf edildiğini söyledi.

> **Ders sonrası not:** Hoca bir yerde "registerlarda statik RAM'ler kullanılıyor" dedi. Saklayıcılar flip-floplardan kurulur; büyük olasılıkla kastedilen, saklayıcılar gibi küçük ve hızlı belleklerde SRAM'deki gibi flip-flop tabanlı hücrelerin kullanılmasıdır. Altyazıda geçen "SSRAM" de büyük olasılıkla SRAM'dir.

## 7. Bellek hücresi ve RAM iç mimarisi

### 7.1 Bellek hücresi

Bir bitlik temel saklama birimine **hücre** denir. Hoca hücreyi bir kutu olarak çizdi (ekrandan, 01:10:00): üstte hücrenin seçildiğini gösteren **seçme** ucu, solda **giriş**, sağda **çıkış** ve altta okuma mı yazma mı yapılacağını belirten **oku/yazma** ucu. Hücre SRAM'de flip-flop, DRAM'de kapasitör-transistör ikilisinden oluşur ve yalnız bir bit saklar.

n hücre yan yana getirilerek n bitlik sözcük oluşur. $2^k$ sözcük alt alta konduğunda $2^k \times n$ bitlik bir RAM elde edilir.

### 7.2 $2^k \times n$ RAM'in yapısı

Hoca yapıyı adım adım çizdi:

- Tahtada solda k bitlik adres girişli bir kod çözücü, onun $2^k$ çıkışına bağlı "Temel Saklama Hücreleri, $2^k \times n$ hücre" bloğu çizildi (ekrandan, 01:10:00).
- Toplam $2^k \times n$ hücre vardır. Her satırda n hücre yan yana dizilir ve bir sözcüğü oluşturur; bu satır diğer katlarda tekrarlanır. Satırlar 0'dan $2^k - 1$'e kadar numaralanır, toplam $2^k$ daire olur.
- Hangi daireye ulaşılacağını söyleyen bir yapı gerekir. Bu daha önce görülen **kod çözücü (decoder)** ile yapılır. Kod çözücü k bitlik adresi alır ve $2^k$ çıkış üretir. Adres verildiği anda çıkışlardan yalnız ilgili olan 1, diğerleri 0 olur.
- Kod çözücünün her çıkışı bir satırdaki hücrelerin seçme uçlarına bağlanır. İlgili çıkış 1 olunca o sözcük seçilir. Seçme ucu 0 olan satırlar seçilmez; giriş ve çıkışa yalnız seçilen satır etki eder ve işlem yalnız onun içinde yapılır.
- Ayrıca denetim uçları gerekir: oku/yaz, n bitlik veri çıkışı, n bitlik veri girişi ve etkin ucu.

### 7.3 Örnek: $4 \times 2$ RAM

Hoca basitleştirilmiş bir $4 \times 2$ RAM çizdi: 4 daire ve 2 bitlik sözcük.

- Adres 2 bittir: $A_0$, $A_1$. Adresler 2'ye 4 adres kod çözücüye girer; kod çözücünün bir etkin ucu vardır.
- 4 kat ve 2 bit genişlik olduğu için toplam 8 hücre bulunur.
- Kod çözücünün çıkışları Ç0, Ç1, Ç2, Ç3'tür. Her çıkış bir satırdaki iki hücrenin seçme ucuna bağlanır.
- Veri girişleri ortak bir kol üzerinden bütün satırlara gider: yüksek anlamlı bit veri girişi 1, düşük anlamlı bit veri girişi 0'dır.
- Yalnız Ç0 = 1 ise yalnız ilk satırın hücreleri etkin olur. Veri girişinden gelen bilgi yalnız o satıra girer; seçilmeyen satırlarda bilgi saklanmaz, onlar ne okuma ne yazma yapabilir.
- Oku/yaz ucu bütün hücrelere ortak bağlanır; gelen bilgi ya okumak ya yazmak için kullanılır.
- Veri çıkışları da sütunlardan alınır: veri çıkışı 0 ve veri çıkışı 1.

### 7.4 Üç durumlu sürücü ve ortak veri yolu

Ayrı giriş ve çıkış hatları yerine ikisi tek bir ortak yol (bus) üzerinden de çalışabilir. Bunun için **üç durumlu sürücü (tri-state buffer)** kullanılır.

Üç durumlu sürücünün E adlı bir kontrol ucu vardır. E etkin, yani lojik 1 olduğunda girişindeki değeri çıkışına yansıtır. Aksi durumda çıkışı yüksek empedans gösterir ve sanki bağlantı yokmuş gibi davranır. Bu sayede ortak bir yola hem giriş hem çıkış uçları bağlanabilir.

Hocanın çizdiği yapıda hücre dizisi, ona bağlı kod çözücü, bir giriş denetimi ve hücre dizisinin çıkışına bağlı üç durumlu sürücüler vardı. Veri giriş-çıkış yolu $0$'dan $n-1$'e kadar n bitlik ve çift yönlüdür: ya hücrelerden dışarı çıkış yapılır ya da dışarıdaki bilgi hücrelere girer. Denetim şöyle kurulur:

- **Etkin ucu** kod çözücünün çalışmasını kontrol eder; 1 iken kod çözücü çalışır.
- **Okuma:** Hem etkin hem oku olduğunda (bir VE ilişkisiyle) üç durumlu sürücüler etkinleşir ve hücre verisi ortak yola çıkar.
- **Yazma:** Giriş denetimi "yaz" ile beslenir. Oku/yaz ucuna 0 verildiğinde devre yazmaya, yani yoldaki veriyi hücrelere almaya zorlanır.

Tahtadaki son çizim (ekrandan, 01:20:00) şöyledir:

- Kod çözücü, hücre dizisine bağlıdır; $e$ (etkin) hattı kod çözücüye gider.
- Birinci VE kapısının girişleri $e$ ve oku/yaz'ın tümleyenidir (girişte küçük yuvarlak); çıkışı **yaz** sinyalidir ve **giriş denetimi** bloğunun seçme ucuna bağlanır. Giriş denetimi veri yolundaki bilgiyi hücre dizisinin veri girişine aktarır.
- İkinci VE kapısının girişleri $e$ ve oku/yaz'dır; çıkışı **üç durumlu sürücünün** $E$ ucuna bağlanır. Sürücü, hücre dizisinin veri çıkışını $V_0 .. V_{n-1}$ veri yoluna verir.

Buna göre yazma $e \cdot \overline{R/\overline{W}}$, okuma $e \cdot R/\overline{W}$ olduğunda gerçekleşir. Hoca oku/yaz bilgisinin hem çıkış sürücülerine hem giriş denetimine aynı uçtan ortaklaşa geldiğini, çizimi karıştırmamak için iki ayrı bağlantı gibi gösterdiğini belirtti.

## 8. ROM ailesi ve içerik adreslemeli bellek

### 8.1 ROM

ROM (read only memory) yalnız okuma amaçlı, yani önceden yazılmış bilgilerin okunması için kullanılan bellek tipidir. Adres seçmek için k bit gerekir, $2^k \times n$ yapıda gösterilir ve n bitlik veri çıkışı verir.

> **Ders sonrası not:** Hoca ROM'u çizerken "veri girişi için n bit gerekiyor" ve "oku/yaz ucu ile etkin ucu bulunuyor" dedi. ROM normal çalışmada yazılmadığı için n bitlik uç büyük olasılıkla veri çıkışıdır ve ROM'da genellikle yalnız etkin (seçme) ucu bulunur; altyazıda "250 k çarpı n" diye geçen ifade de "$2^k \times n$" olmalıdır.

En temel ROM bir kez yazıldıktan sonra bir daha silinemez; sabit bilgiler fabrika ortamında yazılır. Örneğin bilgisayar anakartındaki ROM sistemi ayağa kaldırır, temel işleri çalıştırır ve sonra mikroişlemciye gerekli işareti vererek kontrolü devreder.

### 8.2 PROM, EPROM, EEPROM

- **PROM (programlanabilir ROM):** Fabrika ortamı dışında, kullanıcının bir kez programlayabildiği ROM'dur. Eskiden bir programlayıcı cihazı kullanılırdı: PROM cihaza yerleştirilir, program bir kez yazılır ve iş biter.
- **EPROM (erasable PROM):** Silinebilir PROM'dur (tahtada ortasında pencere bulunan ve ışınla taranan bir yonga çizildi, ekrandan, 01:25:00). Hocanın ilk kullandığı yongaların ortasında camdan bir pencere vardı. Bu pencereden morötesi (ultraviyole) ışın gönderilir; ışık silikon devre üzerindeki bitleri sıfırlar. Mor ışık altında belli bir süre bekletilen yonga yeniden programlanabilir hale gelir.
- **EEPROM (electrically erasable PROM):** Bir sonraki teknolojidir. Mor ışığa gerek kalmadan elektriksel olarak silinebilir. Standart bilgilerin okunduğu kısımlarda yaygınlaşmıştır.

### 8.3 İçerik adreslemeli (associative) bellek

Daha hızlı çalışan bir başka tür **içerik adreslemeli bellek (content addressable memory, CAM)** ya da **ilişkili (associative) bellektir**. Bu belleklerde k bitlik bir adres yapısı yoktur. Bir adres bilgisi yerine aranan bir sözcük vardır.

İlişkili bellekte bir **maske** yapısı bulunur. Maske, aramada hangi bitlere bakılacağını gösterir. Tahtadaki örnekte (ekrandan, 01:25:00 ve 01:30:00) aranan sözcük **1100 0111**, maske ise **1110 0000** idi. Maskedeki 1'ler ilk 3 bitin aramada kullanılacağını gösterir; bu yüzden aranan bilginin **110** ile başladığı bilinir. Aranan sözcük maskeyle ilgili yerlerde çarpılır (VE'lenir) ve bellek içinde tarama yapılır. Tahtada bellek bloğunda 110 ile başlayan iki satır işaretlendi; yanlarındaki **E (etiket bayrağı)** sütununda bu satırlara 1 yazıldı ve bu bayraklardan bir çıkış alındı.

Hoca farkı şöyle açıkladı: ilişkili bellek kullanılmasaydı bir bilgiyi bulmak için birden n'e kadar bütün gözlerle tek tek karşılaştırma (compare) yapmak gerekirdi. İlişkili bellekte belli bir etikete, sözcüğün belli bir kısmına bakılarak arama alanı daraltılır; sonra bulunan yerlerdeki bitlere bakılır. Böylece saklanan bilgiye daha çabuk ulaşılır.

## 9. Programlanabilir ardışıl devreler

Son olarak hoca programlanabilir ardışıl devrelere değindi. Bu elemanlarla ardışıl devreler tek bir tümdevre kullanılarak gerçeklenir. İç yapılarında programlamada kullanılan sigortalı VE ve VEYA dizileri ile durumları saklamak için flip-floplar ya da saklayıcılar bulunur; saklanmak istenen bilgi bu yapının içine "kazınır". Tahtada bu konu "Programlanabilir Ardışıl Devre — PSA" diye yazıldı (ekrandan, 01:30:00).

> **Ek bilgi (derste anlatılmadı):** Programlanabilir lojik ailesinde (tahtadaki PSA büyük olasılıkla bu ailenin ardışıl türüdür) PLA'da hem VE hem VEYA dizisi programlanabilir, PAL'da yalnız VE dizisi programlanabilir. Ardışıl devre için bu dizilerin çıkışlarına flip-flop eklenmiş türleri kullanılır.

Hoca, bu konunun bundan sonraki kısmının mikroişlemciler ve bilgisayar mimarisi derslerine girdiğini, bu dersin onlara bir giriş niteliğinde olduğunu söyleyerek konuyu bitirdi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:30:21): $101$ dizisini bir bit sola kaydırmak ne demektir?

> **Çözüm:** $101 \to 1010$ olur. Değer $5$'ten $10$'a çıkar; sola bir bit öteleme sayıyı 2 ile çarpar. Sağa bir bit öteleme ise 2'ye böler ($101 \to 10$, yani $5 \to 2$, tam sayı bölmesi; ara adım eklendi).

**Soru 2** (derste sözlü, 00:45:04): Gray kod sayıcıda 0001'den sonra hangi değer gelir? 0010 gelebilir mi?

> **Çözüm:** 0010 gelemez, çünkü 0001'den 0010'a geçişte iki bit değişir. Tek bit değişen 0011 gelir; ondan sonra 0010 gelir.

**Soru 3** (ekrandan, 00:50:00): Hazır, 4 bitlik, paralel yükleme yapma özelliği olan modulo 16 sayıcı kullanarak 3 ile 14 arasında sayan bir sayıcı tasarlayınız.

> **Çözüm:** Paralel girişlere $D_3D_2D_1D_0 = 0011$ bağlanır. $\text{LOAD} = Q_3 Q_2 Q_1 \overline{Q_0}$ VE kapısıyla 14 ($1110$) tanınır ve yükle ucuna verilir. 14'ten sonra 3 yüklenir; sayıcı 3, 4, ..., 14, 3, ... diye döner (ayrıntı Bölüm 4'te).

**Soru 4** (derste sözlü, 00:56:33; tahtada, 01:00:00): $32 \times 8$ bellekte bir daireyi seçmek için kaç adres biti gerekir? $512 \times 16$ bellekte?

> **Çözüm:** $2^5 = 32$ olduğundan 5 bit; her dairede 8 bit saklanır. $2^9 = 512$ olduğundan 9 bit; her dairede 16 bit saklanır.

**Soru 5** (derste sözlü, 00:58:55): Adres $n = 10$ bit ise kaç daire adreslenebilir?

> **Çözüm:** $2^{10} = 1024$ daire, yani 1K. Sözcük genişliği 8 bit ise bellek $1\text{K} \times 8$ olur.

**Soru 6** (derste sözlü, 01:11:19): $4 \times 2$ RAM'de adres kaç bittir, toplam kaç hücre vardır?

> **Çözüm:** 4 daire için 2 adres biti ($A_1A_0$) gerekir. 4 kat ve 2 bit genişlik olduğundan $4 \times 2 = 8$ hücre vardır.

## Dersin Toparlaması

Bu derste bir bitlik flip-flop ve tutuculardan çok bitlik saklama yapılarına geçildi. Saklayıcıların veriyi işlemeden tuttuğu, bitleri ayrı görevlerde kullanıldığında bayrak saklayıcıya dönüştüğü, ötelemeli saklayıcıların sola ötelemede 2 ile çarpıp sağa ötelemede 2'ye böldüğü görüldü. PIPO, PISO, SISO ve SIPO yapıları ile bunların hepsini seçme uçlarıyla yapan üniversal saklayıcı tanıtıldı. Sayıcılar bit sayısı, sayma sırası, mod, durum sayısı ve zamanlamaya göre sınıflandırıldı; ikili, BCD, Gray kod, halka, modulo-n ve ripple sayıcılar örneklendi. Hazır paralel yüklemeli bir sayıcıyla bir VE kapısı kullanılarak 3–14 aralığında sayan sayıcı kuruldu.

Bellek tarafında sözcük, adres biti ve $2^k \times n$ gösterimi, RAM'in uçları, SRAM ile DRAM'in maliyet, hız ve tazeleme farkı, kod çözücüyle satır seçen RAM iç yapısı ve üç durumlu sürücülerle ortak veri yolu anlatıldı. ROM'dan PROM, EPROM ve EEPROM'a gelişim, içerik adreslemeli bellekte maske ve etiket bayrağıyla arama ve programlanabilir ardışıl devreler tanıtıldı. Hoca bu konuların mikroişlemciler, bilgisayar donanımı ve bilgisayar mimarisi derslerine giriş olduğunu vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
