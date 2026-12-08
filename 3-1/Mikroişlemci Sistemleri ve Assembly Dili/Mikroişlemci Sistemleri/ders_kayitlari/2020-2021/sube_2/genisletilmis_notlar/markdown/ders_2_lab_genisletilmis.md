# Ders 2 Lab Genişletilmiş Notu: Proteus ile 8086 Lab Ortamına Giriş, 74273, 8255 ve Adres Çözümleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Lab Problemleri Nasıl Bir Yapıda?
- 2. Proteus Simülasyon Ortamı ve Proje Oluşturma
- 3. 8086'nın Pinleri: BHE, ALE, RESET, MN/MX
- 4. Bus, Terminal ve Etiketleme
- 5. 74273 D Tipi Flip-Flop
- 6. 8255 Programlanabilir Çevre Birimi Arayüzü
- 7. 3'e 8 Dekoder ve Adres Çözümleme
- 8. Bir Lab Şemasının Bütünü
- 9. F8h Örneği: Çift Adreslerde Çalışan 8255
- 10. Simülasyonu Çalıştırma ve Debug
- Örnek Sorular

## 1. Lab Problemleri Nasıl Bir Yapıda?

Bu oturum, mikroişlemci sistemleri labının giriş oturumudur ("lab sıfır") ve lab asistanı tarafından yürütülmüştür. Amaç, dönem boyunca kullanılacak simülasyon ortamını tanıtmak ve sonraki haftalarda derste anlatılacak devre elemanlarına önden bir bakış sağlamaktır.

Lab sorusu genelde bir metinden ve bazen birkaç görselden oluşur: "Şöyle bir problem var; buna çözüm üreten Assembly kodunu yazıp devre elemanlarını tamamlayarak çalışır hale getiriniz." Temel hedef, yazılımı düzgün yazmak, bağlantıları düzgün yapmak ve tamamen çalışan bir sistem kurmaktır. Ekrandaki slayt bunu "Assembly kodu yazma (belirli bir problemi çözen, algoritmik akış içinde) ve donanımsal tasarım ve bağlantıları tamamlama; istenilen simülasyon adımlarını yapmak (butona bastım, LED yandı vb.)" diye özetliyor. (ekrandan, 00:10:00)

Asistan örnek bir problem tarifi verdi: bir keypad'den girilen tek basamaklı sayıların toplamını göstergede gösteren, taşma (overflow) olduğunda göstergenin orta segmentini yakan Assembly kodunu yazınız ve devre bağlantılarını gerçekleyiniz. <!-- BELİRSİZ: altyazıda "single led" geçiyor; büyük olasılıkla 7 segment gösterge kastedildi. -->

Öğrenciden genelde sıfırdan proje kurması istenmez. İşlemcinin ve adresleme için gerekli bazı devre elemanlarının konduğu bir şematik (Proteus dosyası) soruyla birlikte verilir. Proteus sürümünün farklı olması sorun değildir; gerekirse proje aşağıdaki adımlarla baştan kurulabilir.

Dönemin lab konuları sırasıyla şöyle verildi: 8255 ile temel giriş-çıkış (Basic I/O), 8255 ile handshake, USART (haberleşme için yardımcı devre elemanı), sayaçlar (counters) ve kesmeler (interrupt). (ekrandan, 00:05:00)

## 2. Proteus Simülasyon Ortamı ve Proje Oluşturma

Eskiden lablarda içinde işlemcinin, keypad'in ve çevre birimlerinin bulunduğu fiziksel bir kutu kullanılırdı; kod bu kutuya yüklenir, butonlara fiziksel olarak basılarak denenirdi. Artık bunun yerine bir yazılımda işlemci ve çevre birimleri sanki fizikselmiş gibi sürükle-bırak ile yerleştirilip birbirine bağlanıyor, kod da anlık olarak yazılıp simülasyon yapılıyor. Bunu sağlayan program Proteus'tur.

### 2.1 Yeni proje sihirbazı

Proteus açıldığında başlangıç sayfasından **New Project** seçilir. (Paylaşılan hazır bir proje dosyası varsa ona çift tıklanarak da açılabilir.) Sihirbaz şu adımlardan geçer:

- Proje adı verilir (ör. `lab_0`), Next.
- "Create a schematic from the selected template": varsayılan bırakılır, Next.
- PCB adımı: PCB ile ilgili işlem yapılmayacağı için **Do not create PCB** seçilir.
- Firmware adımı: **Create firmware project** seçilir; aile (family) ve kontrolör olarak **8086**, derleyici (compiler) olarak **MASM32** seçilir.
- Proje özeti gelir, hiçbir şey değiştirmeden **Finish** ile bitirilir.

Derleyici seçimi en sık unutulan adımdır. Derleyici listesinde kullanılan donanımın IDE'lerine bağlı başka derleyiciler de görünür (ör. WinAVR). Bunların bazıları kurulumla birlikte gelir, MASM genelde gelmez; listeden seçilip bilgisayarın Windows sürümüne göre kurulduğunda listede "yes" durumuna geçer.

### 2.2 Çalışma alanı

Proje açıldığında iki sekme vardır: **Schematic Capture** (sürükle-bırak devre tasarımı) ve **Source Code** (Assembly kodunun yazıldığı yer). 8086 ailesi seçildiği için şemaya işlemci (U1) kendiliğinden yerleştirilir. (ekrandan, 00:20:00)

## 3. 8086'nın Pinleri: BHE, ALE, RESET, MN/MX

Şemadaki 8086 sembolünde sol tarafta RESET (21), READY (22), INTA/QS1 (24), INTR (18), HOLD/GT1 (31), HLDA/GT0 (30), TEST (23), NMI (17), MN/MX (33), CLK (19); sağ tarafta AD[0..15], A[16..19], ALE/QS0 (25), BHE (34), DT/R/S1 (27), DEN/S2 (26), RD (32), WR/LOCK (29), M/IO/S0 (28) pinleri bulunur. RESET toprağa; READY ve MN/MX ise bir lojik 1 kaynağına (üçgen sembol) bağlıdır. (ekrandan, 00:25:00)

Slaytlarda pinlerin yanında parantez içinde I ya da O gibi etiketler bulunur; bunlar pinin giriş mi çıkış mı olduğunu gösterir.

### 3.1 BHE (Bus High Enable)

Elimizde 16 bitlik bir veri yolu vardır. Bu yol ortadan ikiye ayrılır: sağdaki yarı (en az anlamlı bite yakın taraf, D0-D7) en az anlamlı bayt, soldaki yarı (D8-D15) en anlamlı bayttır. BHE, o anda yolun yüksek mi düşük mü baytının çalışacağı bilgisini verir.

**Soru:** BHE nedir? **Cevap (bir öğrenci):** 16 bitlik bir sayı alırken önce düşük 8 bitin mi yüksek 8 bitin mi alınacağını seçmeye yarayan pindir. Asistan bunu doğruladı ve yukarıdaki bayt ayrımıyla açıkladı.

### 3.2 Aktif düşük ve aktif yüksek

**Soru:** BHE'nin üzerinde çizgi var, ALE'de yok; bunlar ne anlama gelir? **Cevap (bir öğrenci):** Üzerinde çizgi varsa 0 olduğunda etkin olur, yoksa 1 olduğunda etkin olur. Asistan onayladı: BHE'nin tepesinde çizgi olduğu için 34 numaralı pin 0 olduğunda yolun yüksek kısmı etkindir. Sembolde pin ucundaki küçük yuvarlak (bubble) da aynı anlamı taşır.

### 3.3 ALE ve zaman çoğullama

**Soru:** ALE ne iş yapar? **Cevap (bir öğrenci):** Adres ve veri yolu arasındaki geçişi sağlar; aynı hatlar hem adres hem veri için kullanıldığı için ikisi arasında geçişi yönetir.

Asistan bunu şöyle açtı: Şemada U1'in sağ üstündeki kalın mavi çizgi `AD[0..15]` olarak adlandırılmıştır. Kalın olması 16 bitlik bir yol (bus) olduğunu gösterir; diğer ince hatlar tek bitliktir (1 ya da 0). "AD" adı, 8086 tasarımcılarının bu 16 biti adres ve verinin ortak kullanmasına karar vermesinden gelir. Aslında adres 20 bit, veri 16 bittir; adresin ilk 16 biti ile verinin tamamı aynı hatları kullanır. Buna **zaman çoğullama (time multiplexing)** denir: hattaki bilgi bazen adres, bazen veridir. Fiziksel entegre açısından bu, 16 ek bacak koymak yerine yapılmış bir çözümdür; ama tasarımcının (mühendisin) ek bir kontrol yapmasını gerektirir. Bu kontrolü ALE sağlar.

ALE (Address Latch Enable) çizgisizdir, yani 1 ile etkindir: ALE 1 iken ilgili hatlardan adres bilgisi geçer. ALE 1'den 0'a düşerken, yani 1 olma durumu biterken, adres bilgisi ilgili hatlara tamamen yerleşmiş olur; arada bir miktar süre geçer. Bu yüzden sinyal akış grafiklerine bakmak önemlidir; ALE'den alınan bilgi adres işlerinde doğrudan kullanılamayabilir.

> **Hocanın vurgusu:** Zaman çoğullama çok kritiktir. 8255'e AD hatlarından veri gönderirken o anda hatta gerçekten veri olduğundan emin olmanız gerekir.

### 3.4 RESET neden toprakta?

**Soru:** RESET (pin 21) neden toprağa bağlanmış? **Cevap:** RESET işlemciyi resetleyip başlangıç (idle) durumuna döndüren bir pindir. Gerekmedikçe reset yapılmayacağı için 0'da tutulur; gerekirse bu pine bir buton bağlanıp resetleme yapılabilir.

### 3.5 MN/MX: minimum ve maksimum mod

**Soru:** MN/MX pini ne işe yarar, ona ne bağlanır? **Cevap (bir öğrenci):** Minimum mod ile maksimum mod arasında seçim yapar. Bir öğrenci önce şu anki modun minimum olmasını "0 olduğunda set olduğu için" diye açıkladı; asistan pinin 0 ile değil 1 ile beslendiğini hatırlattı.

Doğru gerekçe şudur: MN/MX yazısında MN'nin üzerinde çizgi yoktur, MX'in üzerinde vardır. Bu pin bir giriştir ve ekrandaki şemada lojik 1 ile beslenmektedir; bu yüzden işlemci **minimum modda** çalışır. Minimum mod, ek buffer'lara ya da bellek elemanlarına ihtiyaç duymadan, belli sınırlı özelliklerle çalışmak demektir. Pin toprağa çekilirse işlemci maksimum modda çalışır. Dönem boyunca hep minimum mod kullanılacak ve bu bağlantı değiştirilmeyecek. READY de 1 ile beslenmiştir, yani işlemci çalışabilir durumdadır.

### 3.6 İşlemcinin özellikleri

İşlemciye çift tıklayarak ya da özelliklerine (properties) girerek işlemciyle ilgili ayarlar görülebilir. Burada bir **Program File** yolu bulunur. Paylaşılan ya da yeniden oluşturulan projelerde bu yol hatalı olabilir; bu yüzden basit, çalışan bir proje oluşturup oradaki yolu almak ve hatalı projede onunla güncellemek önerildi. Clock frekansı da buradan değiştirilebilir, ancak ilk lablarda buna gerek yoktur.

## 4. Bus, Terminal ve Etiketleme

### 4.1 Bus'ı terminalle bitirmek

Tek bitlik hatları birbirine bağlamak kolaydır, bus'lar ise biraz daha karışıktır. Bus'ın ucu boş bırakılırsa bağlantı oluşmaz ve başka bir yerde kullanılamaz. Bu yüzden önce bus bir terminalle bitirilir: sayfada sağ tık, Place, Terminal ve listeden **BUS** seçilir. Bus terminali yerleştirilip bus'a bağlanır. Sonra terminale tıklanıp sağ tık ile **Edit Properties** açılır ve "Edit Terminal Label" penceresinde pinle aynı ad verilir: `AD[0..15]`. (ekrandan, 00:30:00)

### 4.2 Etiketin anlamı

Bir etiket, aynı adla başka bir yerde yeniden yaratıldığında iki uç arka planda birbirine bağlanmış olur. Örneğin büyük bir tasarımda aradaki yirmi elemanın ötesinde bir yerde `AD` bus'ına ihtiyaç varsa, bus'ı bütün devrelerin üzerinden dolandırmak yerine kısa bir terminal çekilip aynı ad verilir. Aradaki boşluğun önemi kalmaz; tasarım karmakarışık olmaz ve okunabilir kalır. Ekranda solda U1'den çıkan `AD[0..15]` ile ortada ayrı duran `AD[0..15]` bus'ı böyle bağlıdır. (ekrandan, 00:35:00)

Tek bitlik hatlar da etiketlenir: hatta tıklanıp sağ tık, **Place Label** ile ad verilir. Örneğin 74273'ün girişlerine giden hatlara işlemcideki adlarla aynı biçimde AD0, AD1, AD2, ... adları verilir. Etiketin adı serbesttir (A0 da denebilir); önemli olan sonradan aynısını kullanmaktır.

Pinlere bağlantı için **DEFAULT** terminal (yuvarlak proba benzeyen terminal) kullanılır; örneğin 32 numaralı pine (RD) bir default terminal bağlanıp adı RD verilir. Böylece o pine atanan etiket, başka yerde bağlantı uzatılmadan aynı adla çağrılabilir. Terminal listesinde DEFAULT, INPUT, OUTPUT, BIDIR, POWER, GROUND, CHASSIS, DYNAMIC, BUS ve NC bulunur. (ekrandan, 01:00:00)

### 4.3 Proteus'un küçük tuhaflıkları

İki devreyi bağladıktan sonra kalem imleci kalabilir ve Escape tuşu her işte bunu bırakmaz. Bu durumda sol araç çubuğundaki seçim imlecine tıklamak gerekir. Hemen altındaki kütüphane simgesine ve ardından **P** (Pick Devices) düğmesine basılınca eleman seçme penceresi açılır. Anahtar kelime yazılınca uygun elemanlar listelenir; sağda elemanın şematik görünümü ve PCB görünümü çıkar. Eleman seçilip OK denince Proteus pencereyi kapatır, eleman pembe yarı saydam bir gölge olarak imlece takılır ve bir tıkla istenen yere bırakılır (ör. U2 adıyla).

## 5. 74273 D Tipi Flip-Flop

Lablarda sık kullanılacak eleman 74273'tür. Kütüphanede aranınca farklı üreticilerin sürümleri listelenebilir, ama hepsinin açıklaması aynıdır: **octal D-type positive edge triggered flip-flop**.

- **Oktal:** 8 bit.
- **D tipi:** flip-flop tipi.
- **Pozitif kenar tetiklemeli:** veri aktarımı, clock 0'dan 1'e değiştiği anda olur (negatif kenar tetiklemelide 1'den 0'a).

Pin yerleşimi: D0-D7 girişleri 3, 4, 7, 8, 13, 14, 17, 18 numaralı pinlerde; Q0-Q7 çıkışları 2, 5, 6, 9, 12, 15, 16, 19 numaralı pinlerde; CLK 11 numaralı pinde, MR 1 numaralı pinde (aktif düşük). (ekrandan, 00:35:00) Yani 11 numaralı pine 0'dan 1'e geçen bir sinyal geldiğinde, D girişlerindeki o anki veriler çıkışlara aktarılır. D tipi flip-flop, girişte bekleyen verinin bir clock anında diğer tarafa geçmesine izin veren elemandır. Asistan, bunun rastgele seçilmiş bir örnek olmadığını, lablarda 74273'ün gerçekten bu biçimde kullanılacağını söyledi: AD hatlarından gelen bus'ın tek tek hatları 74273'ün girişlerine uzatılıp etiketlenir.

**Soru:** Bu entegre nedir, ne işe yarar? **Cevap:** Ekrandaki "Description" alanında yazdığı gibi 8 bitlik, D tipi, pozitif kenar tetiklemeli flip-flop'tur.

## 6. 8255 Programlanabilir Çevre Birimi Arayüzü

D tipi flip-flop gibi basit elemanların yanında, işlemciden giriş-çıkış yapmayı kolaylaştıran daha karmaşık çevre birimleri (peripheral) de bağlanır. Bunların en bilineni, sonraki haftalarda derste anlatılacak olan **8255**'tir. Bu tür elemanlara arayüz entegreleri denir.

8255'in sol tarafında D0-D7 veri hatları, sağ tarafında PA0-PA7, PB0-PB7 ve PC0-PC7 olmak üzere 8'er bitlik üç port vardır. Ekrandaki bağlantı şöyledir: (ekrandan, 00:40:00)

- `AD[0..7]` bus'ından AD0-AD7 → D0-D7 (pin 34'ten 27'ye).
- RD → RD (pin 5), WR → WR (pin 36).
- Adres hattı A1 → 8255'in A0 girişi (pin 9); adres hattı A2 → 8255'in A1 girişi (pin 8).
- RESET (pin 35) → toprak.
- `CS8255` etiketi → CS (pin 6).

Eleman, kütüphanede anahtar kelime olarak 8255 yazılarak seçilip yerleştirilir; boş pinlere bir bus çekilir ve tasarımın başka bir yerinde verilmiş adla etiketlenerek bağlantı uzatılmadan sağlanır. 8 bitlik bir işlem yapılacaksa işlemciden çıkan ilk 8 AD biti alınır ve tek tek pinlere 0'dan 7'ye bağlanır.

İşlemciden gelen 8 bit, 8255'e veri yazmak ve okumak için kullanılır. Giriş-çıkış elemanları sağ taraftaki portlara bağlanır. Bu portlar giriş ya da çıkış olarak programlanabilir; bu programlama Assembly'de yapılır. Örneğin bir porta buton bağlıysa butona basılınca gelen veri 8 bitlik veri hattına aktarılır; ya da işlemciden gelen veri PC'ye bağlı LED'lere yazılır. Bu işlemler Assembly'de tek satırlık `IN` ve `OUT` komutlarıyla yapılır.

Sorularda çevre birimleri, çakışma olmaması için belirli adreslerde çalışmaya zorlanır. Örneğin "ardışık çift adreslerden ve başlangıç adresi 60h olacak şekilde" denir; bu, cihazın yalnız o adresler söz konusu olduğunda çalışması demektir. Bu labdaki temel hedef, cihazı kütüphaneden seçip yerleştirmek, bus'ı bağlamak, bus'a etiket koymak ve RD, WR, A1, A2 gibi işlemci sinyallerini default terminallerle bağlamaktır.

## 7. 3'e 8 Dekoder ve Adres Çözümleme

**Soru:** 3'e 8 dekoder ne yapar? **Cevap (bir öğrenci):** 3 bitlik ikili olarak girilen sayı hangisiyse o çıkış pinini 1 yapar. Asistan bunun "kod çözücü" olduğunu, adres bitleri bağlandığında "adres çözücü" görevi gördüğünü söyledi ve "1 yapar" kısmını aşağıdaki gibi düzeltti.

Kullanılan eleman **74LS137**'dir; kütüphanedeki açıklaması "3-Line to 8-Line Decoders/Demultiplexers With Address Latches"tır. Pinleri: (ekrandan, 00:45:00)

| Pin | Ad | Görev | Aktif düzey |
|---|---|---|---|
| 1, 2, 3 | A, B, C | seçim girişleri (C en anlamlı, A en az anlamlı bit) | - |
| 6 | E1 | enable | yüksek |
| 5 | E2 | enable | düşük |
| 4 | LE | enable (latch enable) | düşük |
| 15, 14, 13, 12, 11, 10, 9, 7 | Y0-Y7 | çıkışlar | düşük |

Çıkışlardaki yuvarlaklar (bubble) çıkışların **aktif düşük** olduğunu gösterir. Yani dekoder seçilen çıkışı 1'e değil 0'a çeker; varsayılan durumda bütün çıkışlar 1'dir ve gelen sayıya karşılık gelen tek çıkış 0 olur. Entegrenin çalışması için önce üç enable koşulu sağlanmalıdır: E2 ve LE 0 ile, E1 ise 1 ile beslenir. Ardından CBA girişine ne verildiyse ona karşılık gelen çıkış 0'a düşer. Datasheet'teki doğruluk tablosunda da enable'lar uygun değilken çıkışların hepsi 1'dir; G1 = 1 ve iki aktif düşük enable 0 iken CBA = 000 olduğunda Y0 low olur.

> **Ders sonrası not:** Asistan "0000 verdiğinizde şurası ... 4. pini yakacak" dedi (altyazı burada bozuk). Doğrusu: CBA = 000 olduğunda pin 15'teki Y0 çıkışı 0'a düşer; pin 4 LE girişidir, çıkış değildir.

Adres çözümlemede amaç, çevre biriminin yalnız istenen adreste çalışmasıdır. Dekoder bunun için çok uygundur, çünkü belirli bir giriş değerinde çıkışındaki tek bir biti değiştirir. Dekoderin girişlerine ve enable'larına istenen adresi belirleyen adres bitleri bağlanır; o adres geldiğinde değişen çıkış 8255'in chip select'ine bağlanır ve 8255 yalnız o zaman etkin olur.

## 8. Bir Lab Şemasının Bütünü

Asistan, birinci labı andıran bir örnek şemayı bloklar hâlinde gösterdi. Öğrenciye genelde bu kadar bağlantı hazır verilir; özellikle sağdaki giriş-çıkış elemanları ve 8255 gibi çevre birimleri neredeyse hiç bağlanmamış olarak verilir. Bloklar soldan sağa: (ekrandan, 00:50:00)

- **8086 bloğu:** U1; RD, WR, M/IO ve NMI hatları terminallerle dışarı alınmış, `AD[0..15]` ve `AD[16..19]` bus'ları çıkıyor.
- **Adres mandalı bloğu:** üç adet 74273. U6: AD0-AD7 → A0-A7; U7: AD8-AD15 → A8-A15; U10: AD16-AD19 → A16-A19. Çıkışlar `ADR[0..19]` bus'ında toplanıyor.
- **Adres çözümleme bloğu:** U2, 74LS137 dekoder.
- **Çevre birimi bloğu:** U4, 8255A ve `CS8255` etiketi.
- **Giriş-çıkış bloğu:** butonlar ve 7 segment gösterge.

**Soru:** Bu üç 74273 bloğu ne işe yarar? Girişlerine ne bağlı? **Cevap:** Girişlerine AD hatları bağlıdır; AD, mikroişlemcinin hem adres hem veri taşıyan 16 bitlik bacağıdır. Zaman çoğullama yüzünden bu hatlarda bazen adres, bazen veri vardır. 74273'ler bir filtre gibi çalışır: sağ taraftan yalnız A'lar, yani adres geçer; veri geçmez. Bunun ne zaman olacağı ALE ile ilgilidir: ilgili hatlarda adres bulunduğu anda, soldaki adreslerin verisiz hâli flip-flop'lar yardımıyla sağa geçirilir. Bunun için flip-flop'ların **clock girişlerinin** beslenmesi gerekir. Örnek şemada bazı uçlar bilerek boş bırakılmıştır; MR (reset) gibi pinlerin anlamı datasheet'ten görülebilir. Bu blok da uygun biçimde (clock'ları vb.) beslenmelidir.

> **Ek bilgi (derste anlatılmadı):** 74273 pozitif kenarla tetiklendiği için, ALE'nin hangi kenarında adres alınacağı tasarımı etkiler. Adres, ALE'nin 1'den 0'a indiği anda kararlı olduğundan, büyük olasılıkla ALE'nin tersinin clock'a verilmesi ya da düşen kenarda yakalanması gerekir. Bu ayrıntı sonraki derslerde ve lablarda ele alınacak konulara aittir.

Adresler veriden süzüldükten sonra bu da yetmez: adresler içinden istenen adres de süzülmelidir. Bu iş dekoderde yapılır. Chip select uygun dekoder çıkışına bağlanır; böylece bütün adreslerden yalnız söylenen adres geldiğinde 8255 etkin olur, butonlardaki veri gelir ve göstergeye yazılır. Soldaki bloklarda adres ve mikroişlemci işlemleri, sağdaki bloklarda adres çözümleme ve uygulamaya yönelik giriş-çıkış ve çevre birimi bağlantıları yapılır. Bütün çalışma mantığı bundan ibarettir.

**Soru:** 8086'da A16-A19 uçları neden ayrı? **Cevap:** Adres 20 bit, veri 16 bittir; tasarımcılar adresi ancak veriyle aynı genişlikte, yani 16 bitle birleştirebilmiş, kalan 4 biti ayrıca koymuşlardır. 20 bit, işlemcinin adresleyebildiği bellek uzayını belirler.

> **Ders sonrası not:** Gerçek 8086'da A16-A19 pinleri büyük olasılıkla durum sinyalleriyle (S3-S6) de zaman çoğullamalıdır; Proteus sembolünde bunlar yalnız `A[16..19]` olarak gösterilir. Örnek şemada bu dört bit de bir 74273 üzerinden mandallanıyor (U10).

**Soru:** Flip-flop'lar ile dekoder arasındaki adres bağlantısı nasıl yapılıyor, 8 bitte hangi adreste olunduğu nasıl anlaşılıyor? **Cevap:** Lab sorularında tam olarak istenen budur; sonraki haftalarda derste bununla ilgili bir örnek yapılacak. Özeti aşağıdaki slaytta verildi.

## 9. F8h Örneği: Çift Adreslerde Çalışan 8255

Sorularda genelde 8255'in yalnız belirli bir adreste çalışması ve ayrıca çift ya da tek adresleri kullanması istenir. Ekrandaki örnek: (ekrandan, 00:55:00)

> "Example: We want to use a 8255 PPI with the starting I/O address of F8h. Use even addresses only."

**Çözüm (derste anlatıldığı gibi):**

1. Başlangıç adresi F8h verilmiştir. 8255'in portları ve kontrol register'ı nedeniyle toplam dört adres gerekir (ayrıntısı derste anlatılacak).
2. F8h'den sonra gelen çift adres, F9h atlanarak **FAh**'dır. Onaltılık sayıldığı için F8h'den sonra F0h gelmez; "sakın hata yapmayın" uyarısı yapıldı. Sonra FBh (tek) atlanır, **FCh** gelir; ardından **FEh**.
3. Adreslerin A7-A0 ikilik karşılıkları yazılır:

| Adres | A7 | A6 | A5 | A4 | A3 | A2 | A1 | A0 |
|---|---|---|---|---|---|---|---|---|
| F8H | 1 | 1 | 1 | 1 | 1 | 0 | 0 | 0 |
| FAH | 1 | 1 | 1 | 1 | 1 | 0 | 1 | 0 |
| FCH | 1 | 1 | 1 | 1 | 1 | 1 | 0 | 0 |
| FEH | 1 | 1 | 1 | 1 | 1 | 1 | 1 | 0 |

4. Tek-çift ayrımı, adresin en az anlamlı bitinin (A0) 0 ya da 1 olmasına bağlıdır. Ardışık çift adreslerde A0 hep 0'dır.
5. A2-A1, 8255'in register seçimi (Register Select) için 8255'in A1-A0 girişlerine bağlanır. Chip select dekoder çıkışından gelir, RD ve WR doğrudan işlemciden gelir.
6. Geriye kalan A7, A6, A5, A4, A3 boşta bırakılmaz; çünkü bu bitler adresin F8h bölgesinde olup olmadığını söyler. Bunlar AND, OR gibi kapılarla ya da doğrudan dekoderin girişlerine ve enable'larına bağlanır. Tablodan bakılarak bu kombinasyonda hangi çıkış etkin oluyorsa 8255'in chip select'i oraya bağlanır; böylece 8255 yalnız bu adreslerde çalışır.

Sonuçlar python ile kontrol edildi: F8h = 11111000, FAh = 11111010, FCh = 11111100, FEh = 11111110; A2-A1 sırasıyla 00, 01, 10, 11 olur.

### 9.1 BHE ile A0 birlikte

Aynı slayttaki "16-Bit Veriyolunda 8-Bitlik Çevre Birimi" tablosu: (ekrandan, 00:55:00)

| BHE | A0 | Transfer |
|---|---|---|
| 0 | 0 | Anlamlı değil |
| 0 | 1 | Tek adresteki byte D8-D15 |
| 1 | 0 | Çift adresteki byte D0-D7 |
| 1 | 1 | Anlamlı değil |

BHE çizgili olduğu için 0 ile etkindir. BHE = 1 olduğunda yolun yüksek kısmı etkin değildir, düşük kısmı (D0-D7) kullanılır. A0 = 0 ile birlikte bu, çift adresteki baytın D0-D7 üzerinden aktarılması demektir. 8255 8 bitlik bir çevre birimi olduğu ve D0-D7'ye bağlandığı için çift adreslerle çalışmak istenen durumdur.

<!-- BELİRSİZ: Bu bölümde altyazı yer yer bozuk ("a sürekli 0", "a'yı enable etmiyor"); açıklama ekrandaki tabloya dayanılarak yazıldı. -->

## 10. Simülasyonu Çalıştırma ve Debug

Sürükle-bırak ile yeni bir eleman eklemek tekrar gösterildi: kütüphanede Pick seçilip 74137 yazılır (asistan önce 127'yi denedi, sonra 137 olduğunu söyledi), eleman seçilip OK denir ve bir tıkla bırakılır. Bağlantı yapılır; hattın ucunda sağ tık ile etiket verilir, başka bir yerde bus terminali ya da bus yaratılıp aynı ad seçilerek bağlantı sağlanır. Asistan bu bağlantının bilerek "uydurma" (dummy) olduğunu belirtti.

Kod Source Code sekmesine yazılır. Tasarım bitince sol alttaki oynat düğmesi (**Run Simulation**) ile simülasyon çalıştırılır; gösterilen uydurma tasarım hata verdi (alt çubukta "2 Error(s)"). (ekrandan, 01:00:00)

**Debug** menüsünde Start VSM Debugging, Run Simulation, Step Over Source Line, Step Into Source Line, Step Out from Source Line, Run To Source Line gibi seçenekler vardır. (ekrandan, 01:00:00) Debug, simülasyonun normal yazılım debug'ı gibi adım adım ilerlemesini sağlar. Avantajı, kodun satırlarında ilerlerken alt tarafta register'lara yazılan değerlerin ikilik olarak gösterilmesidir; örneğin `MOV` ile AX'e bir değer atıldığında gerçekten atılıp atılmadığı basamak basamak kontrol edilebilir.

## Örnek Sorular

**1. (derste sözlü, 00:20:30)** 8086'daki BHE pini nedir?

> **Cevap:** Bus High Enable. 16 bitlik veri yolunun yüksek baytının (D8-D15) etkin olup olmadığını bildirir; aktif düşüktür (pin 34).

**2. (derste sözlü, 00:21:41)** ALE ne iş yapar?

> **Cevap:** Address Latch Enable. AD0-AD15 hatlarında zaman çoğullama vardır; ALE 1 iken hatta adres bulunur. Adres bilgisi ALE ile mandallanarak veriden ayrılır.

**3. (derste sözlü, 00:24:16)** BHE'nin üzerinde çizgi var, ALE'nin üzerinde yok. Bu ne anlama gelir?

> **Cevap:** Çizgili (ya da bubble'lı) pin 0 ile, çizgisiz pin 1 ile etkindir.

**4. (derste sözlü, 00:25:54)** RESET (pin 21) neden toprağa bağlanmıştır?

> **Cevap:** RESET işlemciyi başlangıç durumuna döndürür; resetleme istenmediği için 0'da tutulur.

**5. (derste sözlü, 00:26:32)** MN/MX pini ne işe yarar, şu an hangi mod seçili ve neden?

> **Cevap:** Minimum ve maksimum mod arasında seçim yapar. MN çizgisiz olduğundan pin 1 ile beslendiğinde minimum mod seçilir; şemada pin lojik 1'e bağlı olduğu için işlemci minimum moddadır.

**6. (derste sözlü, 00:32:33)** 74273 hangi entegredir, ne işe yarar?

> **Cevap:** Oktal (8 bitlik), D tipi, pozitif kenar tetiklemeli flip-flop. CLK 0'dan 1'e geçtiğinde D girişlerindeki veriyi Q çıkışlarına aktarır.

**7. (derste sözlü, 00:42:12)** 3'e 8 dekoder ne yapar?

> **Cevap:** Üç bitlik girişe (CBA) karşılık gelen tek çıkışı seçer. 74LS137'de çıkışlar aktif düşük olduğu için seçilen çıkış 0'a çekilir; bunun için E1 = 1, E2 = 0, LE = 0 olmalıdır.

**8. (derste sözlü, 00:48:05)** Örnek şemadaki üç adet 74273 (U6, U7, U10) ne işe yarar?

> **Cevap:** Zaman çoğullamalı AD hatlarından yalnız adresi geçirip veriyi geçirmeyen bir filtre (adres mandalı) görevi görür; clock girişleri ALE ile ilişkili biçimde beslenir ve çıkışlarında A0-A19 adres yolu oluşur.

**9. (ekrandan, 00:55:00)** Başlangıç G/Ç adresi F8h olan ve yalnız çift adresleri kullanan bir 8255 bağlanmak isteniyor. Kullanılacak adresleri ve A7-A0 karşılıklarını yazınız.

> **Cevap (derste verildi):** F8h, FAh, FCh, FEh; ikilik olarak 11111000, 11111010, 11111100, 11111110. A0 hep 0, A2-A1 8255'in register seçimi (00, 01, 10, 11), A7-A3 = 11111 adres çözümleme için dekodere bağlanır.

## Dersin Toparlaması

Bu giriş labında önce lab problemlerinin yapısı (Assembly kodu ile devre bağlantısının birlikte tamamlanması) ve Proteus'ta 8086 için firmware projesinin nasıl kurulacağı gösterildi. Ardından 8086'nın şemadaki pinleri soru-cevapla ele alındı: BHE ile yüksek-düşük bayt seçimi, ALE ile zaman çoğullamalı AD hattında adresin ayrılması, aktif düşük gösterimi, RESET'in toprakta ve MN/MX'in 1'de tutulmasının anlamı. Proteus'ta bus, terminal ve etiketlerle düzenli şema kurma teknikleri, 74273 flip-flop'u, 8255 arayüz entegresi ve 74LS137 dekoderi tanıtıldı.

Son olarak bütün parçalar bir lab şemasında birleştirildi: 74273'ler adresi veriden süzer, dekoder adresler içinden istenen adresi seçer ve 8255'in chip select'ini etkinleştirir, 8255 de butonlar ve gösterge gibi giriş-çıkış elemanlarıyla işlemci arasında arayüz olur. F8h örneğiyle çift adreslerde adres tablosu kurmanın mantığı ve BHE-A0 ilişkisi gösterildi. 8255'in ayrıntıları ve adres çözümleme örneği sonraki haftalarda derste işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
