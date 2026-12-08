# Ders 5 Genişletilmiş Notu: Veri Bağı Protokolleri, Byte Yönelimli Protokoller ve HDLC Çerçeve Yapısı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri Bağı Protokolleri ve Veri Bağı Denetimi
- 2. Asenkron ve Senkron Protokoller
- 3. Byte Yönelimli Senkron Protokoller
- 4. Bit Yönelimli Protokoller ve HDLC Kavramları
- 5. HDLC Çerçeve Yapısı: Flag, Adres ve Kontrol Alanları
- 6. I-Frame
- 7. S-Frame
- 8. U-Frame
- 9. P/F Biti
- Örnek Sorular
- Dersin Toparlaması

## 1. Veri Bağı Protokolleri ve Veri Bağı Denetimi

### 1.1 Protokol nedir?

Dersin ilk slaytı protokolü, veri akışı sırasında gereken işlemleri yapmak için kullanılan kurallar bütünü olarak tanımlar (ekrandan, 00:20:00). Bir taraf gönderir, diğer taraf alır; iki taraf aynı "dili", yani aynı protokolü konuşmuyorsa ya da biri ötekinin protokolünü anlayamıyorsa iletişim kurulamaz.

Hoca bunu insanların selamlaşmasıyla anlattı. İki kişi karşılaşınca tokalaşır; buna bir el sıkışma (handshaking) da denebilir. Karşındakinin tokalaşacağını bildiğin için elini uzatırsın. Elini uzattığında karşı taraf hiçbir karşılık vermezse ne yapmak istediğini anlamazsın. Selamlaşmak için eğilen birine karşılık verdiğinde ise aynı dili konuşmasanız bile o protokolü bildiğin için iletişim kurulur. Veri iletişiminde de iki tarafın birbirinin protokolünü bilerek davranması gerekir.

### 1.2 Veri bağı denetiminin bileşenleri ve görevleri

Slayttaki "Data Link Controls" başlığı şu yapıyı verir (ekrandan, 00:25:00):

- Bileşenler
  - Yazılım
  - Donanım (UART/USART)
- Görevler
  - Senkron iletim
    - Fiziksel düzey: ortak zamanlama sinyali
    - Mantıksal düzey: özel bit ya da bit dizileri
  - Akış kontrolü
  - Hata kontrolü
  - İletim kuralları
    - Hangisi gönderici, hangisi alıcı?
    - Çerçeveler veri için mi, kontrol için mi?

Donanım tarafında cihazın hangi arayüzle bağlı olduğu ve verinin neyin üzerinden gönderileceği önemlidir. Geri kalan işler yazılımla yapılır. Önceki haftalarda görülen hata denetimi (hata var mı, varsa düzeltilecek mi) da veri bağı denetiminin içindedir.

**Senkron iletim.** Fiziksel düzeyde gönderici ve alıcı ortak bir zamanlama sinyali üzerinden veri gönderir. Mantıksal düzeyde ise asıl veriden önce "şimdi veri gönderiyorum" anlamına gelen bir bit ya da bit dizisi gönderilir.

**Akış kontrolü.** Gönderici çok hızlı gönderir de alıcı bu hızda alamazsa, alıcının tamponu dolduktan sonra gelenler çöpe gider. Gönderici de veriyi boşuna paketleyip göndermiş olur. Göndericinin birkaç farklı hedefi varsa, yoğun olana göndermeyi bekletip kapasitesini diğerlerine ayırabilir. Bu düzenleme de veri bağı denetiminde yapılır.

**Hata kontrolü.** Gönderici veriyi hata kodu ile paketler; alıcı bu kodla bütün bitlerin doğru gelip gelmediğini sınar, gelmemişse veriyi yeniden ister.

**İletim kuralları.** Akışı birinin başlatması, birinin bitirmesi gerekir. Hangi tarafın gönderici, hangisinin alıcı olacağı, hangi cihazın birincil (primary), hangisinin ikincil (secondary) olduğu bu kurallarla belirlenir. Ayrıca gönderilen şeyin veri mi yoksa veri için kontrol amaçlı bir bit dizisi mi olduğu da ayırt edilmelidir.

### 1.3 Veri saydamlığı sorunu

Kontrol amacıyla gönderilen dizi de sonuçta bir bit dizisidir. Kullanıcının göndermek istediği veri, kontrol için kullanılan bit dizisiyle aynı sırada bitler içerebilir. Alıcının bu durumda veriyi kontrol karakteri sanmaması gerekir. Bu soruna **veri saydamlığı (data transparency)** denir. Saydamlığın nasıl sağlanacağı da iletim kurallarının bir parçasıdır ve veri bağı denetiminde çözülür.

## 2. Asenkron ve Senkron Protokoller

Protokoller temelde ikiye ayrılır: asenkron ve senkron. Senkron protokoller de kendi içinde byte yönelimli ve bit yönelimli olarak ikiye ayrılır. Bit yönelimliler bugün kullanılan protokollerdir. Byte yönelimliler daha eskidir ama konuyu anlamayı kolaylaştırır. İkisi de senkron yapıda çalışır.

### 2.1 Asenkron protokoller

Asenkron protokoller genellikle evlerdeki modemlerle haberleşmede kullanılan protokollerdir. Mantıksal düzeyde senkronizasyon sağlanır: başlangıç biti ve bitiş biti gönderilir. Gönderilen veri blokları arasındaki boşluklar çok değişkendir: bir blok geldikten 3 saniye sonra sıradaki, ondan 10 saniye sonra bir sonraki gelebilir.

Dezavantajları:

- Yalnız senkronizasyonu sağlamak için verinin önüne ve arkasına ek bitler eklemek gerekir (bunların hesabı önceki derslerde yapılmıştı).
- Bloklar arasındaki boşluklar nedeniyle iletim yavaştır.

Slaytta modemle haberleşmede kullanılan birkaç temel asenkron protokol listelendi; hoca bunlara girmedi ve yeni sürümlerinin de incelenebileceğini söyledi. <!-- BELİRSİZ: slayttaki asenkron protokol adlarının karesi yok, altyazıda adlar geçmiyor. -->

### 2.2 Senkron protokoller

Senkron protokollerin slaytı şu maddeleri verir (ekrandan, 00:30:00):

- Başlangıç ve bitiş bitleri yerine bayraklar (FLAG) kullanılır.
  - Senkronizasyon öncülü (SYN) bit dizileri
  - Senkronizasyon ardılı (EOT) bit dizileri
- İki tür senkronizasyon vardır.
  - Fiziksel düzey: ortak saat sinyali
  - Mantıksal düzey (veri bağı katmanında): bayraklar
- Hızlı iletim sayesinde LAN, MAN ve WAN teknolojilerinde kullanılır.

Öncül bayrak, "artık veri gönderiyorum" anlamında verinin önüne eklenen, bir byte gibi düşünülebilecek bir bit dizisidir. Ardıl bayrak ise iletimin bittiğini bildirir. Hoca bayrakların çok çeşitli olduğunu ve öğrencilerin "keşke bu bayrakları öğrenmeseydim" diyeceğini şakayla söyledi.

> **Hocanın vurgusu:** Bu hafta ve sonraki bir iki hafta ağırlıkla senkron, özellikle bit yönelimli protokoller üzerinde durulacak; çünkü IEEE 802 ile başlayan her şey bit yönelimli taraftadır ve iyi kavranması gerekir.

## 3. Byte Yönelimli Senkron Protokoller

### 3.1 Karakter yönelimli gönderim

Byte yönelimli protokollerde veri, karakter dizisi şeklinde gönderilir. Gönderilen her karakter ASCII ya da EBCDIC gibi bir kodlama tablosundan alınır (ekrandan, 00:35:00). Bu yüzden bunlara **karakter yönelimli protokoller** de denir. Gönderilen şey her zaman metin olmak zorunda değildir: bir resim de sonuçta 1 ve 0'lardan oluşur ve her byte'ın karakter tablosunda bir karşılığı vardır. Sıra sıra gelen bu byte'lar birazdan görülecek bloklar hâlinde gönderilir.

### 3.2 Kontrol karakterleri

Slayttaki tablo şöyledir (ekrandan, 00:35:00):

| Karakter | Slayttaki açıklama | Derste anlatılan |
|---|---|---|
| SYN | Synchronous idle (makes the channel active) | Kanalın şu an etkin ve kullanılabilir olduğunu karşı tarafa bildirir |
| PAD | Frame PAD (used for completion) | Kısa kalan son parçayı çerçeve boyuna tamamlar |
| DLE | Data Link Escape (escape char for control chars) | Verinin içindeki kontrol karakteriyle karışmayı önleyen kaçış karakteri |
| ENQ | Enquiry (Request) | Karşı taraftan bir şey istemek |
| SOH | Start of Heading | Başlığın nerede başladığını gösterir |
| STX | Start of Text | Verinin nerede başladığını gösterir |
| ITB | End of Intermediate Block | Ara bloğun sonu |
| ETB | End of Transmission Block | İletim bloğunun sonu |
| ETX | End of Text | Gönderilecek metnin tamamının bittiğini söyler |
| EOT | End of Transmission | "Sana göndereceğim hiçbir şey kalmadı" |
| BCC | Block Check Count (LRC 1 byte, CRC 2 bytes) | Hata denetim kodunun yazıldığı alan |
| ACK0 | Acknowledge Even Numbered Blocks | Çift numaralı blokların onayı |
| ACK1 | Acknowledge Odd Numbered Blocks | Tek numaralı blokların onayı |
| WACK | Wait Before Transmitting | "Göndermeden önce bekle" |
| TTD | Temporary Text Delay (while filling buffer in sender side) | Gönderici tamponunu doldururken geçici bekleme |
| RVI | Reverse Interrupt (request for urgent response) | Acil cevap isteği |
| NUL | (Filling spaces) | Boşlukları doldurma |

Hocanın karakterlere dair açıklamaları:

- **SYN:** Noktadan noktaya bir haberleşmede SYN karşı tarafa ulaştığında "kanalımız şu an etkin, konuşabiliriz" anlamına gelir.
- **PAD:** Büyük bir veri (örneğin 300 MB) parçalara bölünerek gönderilir; son parça kısa kalır. Hoca bunu 107'yi 10'a bölmeye benzetti: sonunda 7 kalır. PAD bu kısa parçayı çerçeve boyuna tamamlar.
- **DLE:** Gönderilen verinin içinde kontrol karakterlerinden biri de geçebilir. Örneğin video ya da resim gönderirken SYN'ye karşılık gelen byte verinin içinde olabilir. Bu tür durumları işlemek için kaçış karakteri kullanılır.
- **SOH ve STX:** Verinin önüne bir başlık (header) eklenir; SOH başlığın, STX verinin başladığı yeri gösterir. "Text" denmesi karakter yönelimli olmasındandır; ses ya da görüntü de gönderilebilir.
- **Bloklar ve ETX:** Büyük veri bloklara bölünür. Ara blokların sonu ve son bloğun sonu ayrı karakterlerle bildirilir. Bütün metin bitince ETX gönderilir, ardından hata denetim byte'ları gelir. Her şey bittikten sonra EOT gönderilir.

**Soru:** Bu bloğun bitişi verinin tamamının bittiğini söylemez mi? **Cevap:** Hayır. Blok sonu karakterleri, çerçevenin bölündüğü blokların bittiğini söyler. Birçok çerçeve de gönderildiği için gönderilecek metnin tamamının bittiğini söylemek için ETX kullanılır.

- **BCC:** BCC alanı LRC kullanılıyorsa 1 byte, CRC kullanılıyorsa 2 byte'tır. CRC için hesaplanan kod bu alana yazılıp gönderilir.
- **ACK0 / ACK1:** Dur-bekle (stop-and-wait) yönteminde veriler data 0, data 1, data 0, data 1 diye sırayla gönderiliyordu. Alıcı hangisini aldığını ACK0 ve ACK1 ile bildirir.
- **WACK:** Verinin önceden işlenmesi gerektiğinde ya da ağ yoğun olduğunda alıcı "göndereceğini anladım ama bekle" diyebilir.
- **TTD:** Gönderici tamponunu doldururken ya da hat yoğunken karşı tarafa "iletim kesilmedi, EOT yok, yanlış anlama; şu an bir işim var, biraz bekliyorum" der ve karşı tarafı oyalar.
- **RVI:** Örneğin kayan pencereyle sürekli gönderiyorsunuz ve karşı taraf cevap vermiyor. RVI karşı tarafa öncelikli olarak cevap vermesini söyler. Hoca bunu masaya yumruğu vurup "artık bana cevap ver" demeye benzetti.
- **NUL:** Boşlukları doldurmak için kullanılır.

Bu karakterler, veri bağı denetiminde niyetin karşı tarafa bildirilmesini sağlar. "Sana veri göndereceğim" deyip doğrudan gönderemezsiniz; göndereceğinizi önceden söylemeniz, gönderemiyorsanız "bekle, TTD yapıyorum" demeniz gerekir.

> **Hocanın vurgusu:** Hoca, kontrol karakterlerinden on tanesinin yazılıp açıklanmasının sınavda sorulabileceğini söyledi.

> **Ders sonrası not:** Hoca DLE'yi anlatırken SYN byte'ını örnek olarak `0100 11111` diye söyledi. ASCII'de SYN büyük olasılıkla `0x16`, yani `00010110` değerindedir; söylenen dizi sözlü ya da Whisper kaynaklı bir hata olabilir.

> **Ders sonrası not:** Hoca anlatımda ara blok sonunu bir yerde "ETB, end of intermediate block" diye söyledi. Slayttaki tabloya göre ara bloğun sonu ITB (End of Intermediate Block), iletim bloğunun sonu ETB'dir (End of Transmission Block).

### 3.3 Veri çerçevesi

Gönderici iki çerçeve türü gönderir: kontrol çerçeveleri ve veri çerçeveleri. Kontrol çerçevelerinin amacı da sonuçta veriyi gönderebilmektir.

Veri çerçevesinin en basit hâli şöyledir:

```text
SYN SYN STX [ Data ] ETX BCC
```

Senkronizasyon karakteri art arda iki kez gönderilir. Hoca bunu filmlerdeki telsiz konuşmalarında "Charlie, Charlie" diye seslenmeye benzetti: karşı tarafla bu şekilde senkronize olunur. Ardından STX, sonra veri gelir. Metin bitince ETX gönderilir. Verinin denetimi için LRC kullanılıyorsa 1, CRC kullanılıyorsa 2 byte'lık BCC eklenir.

Çerçevenin içinde ayrıca bir başlık vardır:

```text
SYN SYN SOH [ Header ] STX [ Data ] ETX BCC
```

STX hem verinin başladığını hem de (öncesinde mutlaka başlık geldiği için) başlığın bittiğini gösterir.

### 3.4 Veri saydamlığı ve DLE

Peki ETX karakteri verinin kendi içinde geçerse ne olur? Alıcı ETX'i görünce verinin bittiğini düşünür, sonraki iki byte'ı hata denetimi için alır ve kalanları düzgün bir senkronizasyonla gelmediği için önemsemez. Hata denetimini veriye uygular, tutmaz ve veriyi yeniden ister. Bu, veri saydamlığı sorunudur.

Çözüm kaçış karakteridir. Kontrol karakterleri gönderilirken önlerine DLE konur. Slayttaki şema şöyledir (ekrandan, 00:45:00):

```text
SYN SYN DLE SOH Header DLE STX [ saydam veri ] DLE ETX BCC
```

Slaytta DLE'nin STX, ETX, ETB, ITB ve SOH kontrol karakterlerinden önce konduğu yazılıdır. Böylece önünde DLE bulunmayan bir ETX veri anlamına gelir.

Bu da her şeyi çözmez: veri, içinde önce DLE sonra ETX taşıyabilir. Slaytın ikinci şeması bu durumu gösterir ve "Veri DLE karakteri içerirse?" diye sorar (ekrandan, 00:45:00):

```text
SYN SYN DLE SOH Header DLE STX [ ... DLE ETX ... ] DLE ETX BCC
```

Hoca, DLE eklemenin olasılığı azalttığını şöyle anlattı: ETX'in veride geçme olasılığı %5, önünde DLE bulunma olasılığı da %5 ise ikisinin birlikte görülme olasılığı

$$0{,}05 \times 0{,}05 = 0{,}0025 = \%0{,}25$$

olur. Önerilen çözüm, verideki DLE'nin önüne de bir DLE koymaktır. Bunun bir sınırı yoktur; gerekirse yine bir DLE eklenir ve olasılık iyice küçültülür. Yine de yanlış alınırsa alıcı veriyi yeniden ister. Hoca, birkaç kez yanlış alınırsa CRC yerine LRC ile kodlanıp gönderilebileceğini de söyledi.

Alıcı tarafta kural basittir: alıcı bir DLE gördüğünde onun saydamlık için eklendiğini bilir, onu atar ve ardından geleni veri olarak alır.

**Soru:** Kaçış karakterini eklerken veriyi tarıyoruz; böyle durumların oluşup oluşmadığını kontrol ettikten sonra mı DLE koyuyoruz? **Cevap:** Evet. Veri gönderilmeden önce zaten çok kez elden geçer: hata denetimi için bitler sayılır ya da polinom bölmesi yapılır. Bu tarama ya bunlarla sıralı olarak ya da aynı döngüde eşzamanlı olarak yapılabilir. Gönderici DLE'yi ekler, alıcı da DLE'yi tanıyıp atar.

### 3.5 Çok bloklu çerçeveler

Gönderilecek veri her zaman kısa değildir. Verinin boyu büyüdükçe istatistiksel olarak hatayla karşılaşma olasılığı da artar; bu yüzden büyük veri bloklara bölünerek gönderilir. Slayttaki şema (ekrandan, 00:50:00):

```text
SYN SYN SOH Header | STX Data ITB BCC | STX Data ETX BCC
                     Blok 1             Blok 2
```

Her blok STX ile başlar. Ara blok ITB ile biter ve ardından o bloğun doğru alınıp alınmadığını denetleyen BCC gelir. Son bloktan sonra ara blok sonu yerine ETX kullanılır, ardından yine BCC gelir.

Hoca burada önemli bir yanlış anlamayı düzeltti: alıcı her bloğa ayrı ACK göndermez. Bütün bloklar (örneğin 20 blok) alındıktan sonra **çerçeve başına** bir ACK gönderilir. Dört bloktan biri bile hatalıysa alıcı "alamadım, yanlış aldım, yeniden gönder" anlamında NAK gönderir.

Çok çerçeveli gönderimde akış şöyledir: SYN SYN, SOH ile başlık, STX ile veri blokları; son çerçeve değilse çerçeve sonunda ETB kullanılır. Alıcı hangi numaralı çerçeveyi aldığını iki SYN ile birlikte bildirir. Gönderici sonraki çerçeveyi başlığıyla birlikte gönderir. Gönderilecek her şey bitince son çerçeve ETX ile kapanır. Hoca, slayttaki şemada bir alanın yanlışlıkla "data" yazıldığını, orasının başlık olduğunu da düzeltti.

**Soru:** Bu akışta EOT nerede? **Cevap:** Tablodaki karakterlerin hepsi her akışta doğrudan görünmez. ETX ve BCC'den sonra alıcının "aldım" demesi gerekir; NAK gönderirse gönderici yeniden gönderir ve iletim bitmez. Alıcı onayladıktan sonra karşıya EOT gönderilmesi gerekir; slayttaki akışta bu kısım gösterilmemiştir.

### 3.6 Kontrol çerçevesi

Veri çerçevesinde de kontrol bilgileri vardı. Bunlardan ayrı olarak bağımsız bir kontrol çerçevesi de gönderilebilir; ACK gibi bilgiler bununla gider. Slayttaki yapı (ekrandan, 00:55:00):

```text
SYN SYN [ diğer kontrol bilgileri ] BCC
```

Kontrol çerçevesi de senkronizasyonla başlar ve kendisinin doğru gidip gitmediğini denetleyen hata kontrol byte'larıyla biter.

### 3.7 BSC (Binary Synchronous Communication)

Byte yönelimli yapının kullanıldığı bir yöntem BSC'dir. IBM tarafından geliştirilmiştir ve hocanın deyişiyle 1960'ların sonlarına kadar kullanılmıştır. Özellikleri:

- Noktadan noktaya ve çok noktalı bağlantılarda kullanılmaya uygundur.
- Yarı çift yönlü (half-duplex) çalışır.
- Dur-bekle yöntemiyle otomatik tekrar isteği (ARQ) ve akış kontrolü kullanır.
- Koda bağımlıdır: ASCII gibi hangi kodun kullanıldığını bilerek çalışır. Koddan bağımsız olanlar bit yönelimli protokollerdir.

> **Ek bilgi (derste anlatılmadı):** BSC'nin büyük olasılıkla 1967'de IBM tarafından duyurulduğu kabul edilir. Altyazıdaki "1960'ların sonlarına kadar kullanılmak üzere" ifadesi, yöntemin o yıllarda geliştirildiği anlamında anlaşılmalıdır.

## 4. Bit Yönelimli Protokoller ve HDLC Kavramları

### 4.1 Bit yönelimlinin üstünlükleri

Bugün yaklaşım hep bit yönelimli protokoller yönündedir. Nedenleri:

- Byte yönelimliye göre küçük bir çerçeveye daha çok bilgi sığdırılabilir.
- Byte yönelimlide kaçış karakterleri veriyi büyütüyordu; bit yönelimlide veri saydamlığı sorunu daha az görülür.

Bit yönelimli protokollerin çoğu ISO'nun standartlaştırdığı referans protokol **HDLC (High-Level Data Link Control)** üzerine geliştirilmiştir. Slayttaki sınıflandırma (ekrandan, 01:20:00):

- Bit yönelimli protokoller
  - SDLC (Synchronous Data Link Control)
  - HDLC (High-Level Data Link Control)
  - LAPB (Link Access Procedure Balanced), LAPD (Link Access Procedure on D Channel), LAPM (Link Access Procedure for Modem)

Bu hafta ve sonraki haftanın bir kısmında odak HDLC'dir.

### 4.2 Byte yönelimliyle karşılaştırma

| Özellik | Byte yönelimli (BSC) | Bit yönelimli (HDLC) |
|---|---|---|
| Bağlantı | Noktadan noktaya, çok noktalı | Noktadan noktaya, çok noktalı |
| Yön | Yalnız yarı çift yönlü | Yarı ve tam çift yönlü |
| Akış/hata yöntemi | Dur-bekle, ARQ | Kayan pencere |
| Kod | Koda bağımlı | Koddan bağımsız |

Byte yönelimlide gönderilen şeyler ASCII karşılıklarıyla üretiliyordu. Bit gönderildiğinde ise yalnız 0 ve 1 vardır, bunların bir kod karşılığı yoktur; bu yüzden bit yönelimli protokoller koddan bağımsızdır.

### 4.3 İstasyon tipleri, yapılandırma ve modlar

**İstasyon tipleri.** Birincil (primary), ikincil (secondary) ve birleşik (combined). Noktadan noktaya gönderimde bazı cihazlar bazı anlarda birincil, bazı anlarda ikincil gibi davranabilir; bunlara birleşik istasyon denir.

**Yapılandırma.** Dengeli (balanced) ve dengesiz (unbalanced). Dengesiz yapılandırmada bir birincil cihaz ve onunla iletişim kuran birden çok ikincil cihaz vardır. Hocaya göre dengeli yapılandırma HDLC'nin kendisinde değil, ondan türetilen yöntemlerde tanımlıdır; HDLC daha çok dengesiz çalışır.

**İletişim modları.**

- **NRM (Normal Response Mode):** Dengesiz yapılandırmada kullanılır. İkincil cihazlar birincilin izni olmadan veri gönderemez. Bir iletim olacaksa onu kesinlikle birincil başlatır; ikincil göndermek istese bile birincil ona "söylemek istediğin bir şey var mı?" diye poll yapar.
- **ARM (Asynchronous Response Mode):** Yine dengesizdir. Hat boşsa ikincil cihazlar birincilin izni olmadan gönderim yapabilir ("bak, veri göndereceğim, beni poll et" diyebilir). Yine de bütün denetim birincildedir; birincil "kesin şu konuşmayı" dediği anda herkes susar.
- **ABM (Asynchronous Balanced Mode):** Dengeli, noktadan noktaya iletişimdir. İki nokta olduğu için birinin doğrudan birincil, ötekinin ikincil olması mantıklı değildir; cihazlar duruma göre iki rolü de üstlenir ve herhangi biri iletimi başlatabilir.

| Özellik | NRM | ARM | ABM |
|---|---|---|---|
| Yapılandırma | Dengesiz | Dengesiz | Dengeli |
| İstasyon tipi | Birincil, ikincil | Birincil, ikincil | Birleşik |
| İletimi başlatan | Birincil | Birincil ya da ikincil | Herhangi biri |

## 5. HDLC Çerçeve Yapısı: Flag, Adres ve Kontrol Alanları

### 5.1 Üç çerçeve tipi

Slayttaki tablo (ekrandan, 01:25:00):

| Çerçeve | Ad | Görevi |
|---|---|---|
| I-Frame | Information | Kullanıcı verisini ve ilgili kontrol bilgisini taşır |
| S-Frame | Supervisory | Veri bağı katmanında hata ve akış kontrolü gibi işlevler için kullanılır |
| U-Frame | Unnumbered | Sistem yönetimi için özel amaçlı yönetim çerçevesi |

S-Frame geldiğini anlayan alıcı, bunun akış ya da hata kontrolü işi için geldiğini bilir ("şu an çok yoğun mesaj alıyorum" gibi). U-Frame ise konuşmanın başlatılması, iletimin yönetimi gibi yönetimsel işler içindir. Her çerçeve tipinin başlangıç bit dizisi farklıdır ve tip buradan anlaşılır.

Bir çerçeve en fazla altı alandan oluşur:

```text
I-Frame: Flag | Address | Control | Information (veri) | FCS | Flag
S-Frame: Flag | Address | Control | FCS | Flag
U-Frame: Flag | Address | Control | Information (yönetim) | FCS | Flag
```

S-Frame'de veri alanı yoktur; ACK, seçici ret gibi bilgiler S-Frame ile gider. U-Frame'deki bilgi alanı veri değil, yapılacak yönetim işinin bilgisini taşır.

### 5.2 Flag alanı ve bit doldurma

Slayttaki maddeler (ekrandan, 01:30:00):

- 8 bitten oluşur: `01111110`.
- Çerçevelerin başlangıç ve bitiş noktasını belirler.
- Senkronluğu sağlar.
- Veri saydamlığı için kritik noktadır.
  - Bit doldurma (bit stuffing): gönderici 1'lerin arasına bir 0 biti ekler (kaçış karakteri gibi).

Byte yönelimlide SYN SYN gönderiliyordu; burada bayrak gönderilir. Çerçevenin başında ve sonunda bir bayrak vardır. Verinin nerede başlayıp bittiği bilindiği için senkronizasyon da sağlanmış olur.

Verinin içinde de bayrakla aynı dizi geçebilir. Byte yönelimlide saydamlık sorunu birçok kontrol karakteri için geçerliydi; burada yalnız bayrak için geçerlidir. Çözüm bit doldurmadır: gönderici, veride art arda beş 1 gördüğünde araya bir 0 yerleştirir; alıcı bunu anlar.

Hoca alıcının kararını bir akışla anlattı. Beş 1'den sonra gelen bitler üç durumdan birine işaret edebilir: gelen şey veridir, bayraktır ya da anlamsız bir durumdur (iletişimin kesilmesi ya da hattın boşta beklemesi). Akışın özü şöyledir:

```text
Art arda beş 1 alındı:
  sonraki bit 0  -> doldurma bitidir, atılır; kalan veri olarak işlenir
  sonraki bit 1  -> bir sonraki bite bakılır:
      0 gelirse  -> 01111110 bayraktır (çerçeve sınırı)
      1 gelirse  -> 1'ler saymaya devam edilir:
                    uzun 1 dizisi iletimin kesildiğini (abort)
                    ya da hattın boşta olduğunu (idle) gösterir
```

> **Ders sonrası not:** Hoca, sayılan 1'ler 15'ten fazlaysa işlemin abort edildiğini, daha azsa hattın boşta (idle) olduğunu söyledi. Yaygın HDLC tanımında büyük olasılıkla tersi geçerlidir: art arda 7-14 tane 1 iletimin kesildiğini (abort), 15 ya da daha fazla 1 hattın boşta olduğunu (idle) gösterir.

<!-- BELİRSİZ: bit doldurma akış şemasının slayt karesi yok; akış altyazıdan kuruldu, hocanın anlatımı yer yer karışık. -->

### 5.3 Adres alanı

Adres alanı fiziksel ya da mantıksal (ağ katmanı) adres değildir. Ağ katmanındaki adresler üçüncü katmandadır; burada hâlâ ikinci katmandayız. Bu adres, ikincil istasyonlar 1, 3, 5, 7 gibi numaralandırılmışsa, hangi ikincile gönderilmek istendiğinin numarasıdır.

Adres bilgisi ayrıca çerçevenin komut mu cevap mı olduğunu da taşır: "Ben müsaitim, bana komut gönder" gibi bir poll/select mi, yoksa ACK gibi bir cevap mı?

- Tek byte adreslemede adres için 7 bit vardır: en fazla $2^7 = 128$ farklı adres.
- Çok byte adreslemede adres için 14 bit kullanılır: en fazla $2^{14} = 16384$ farklı adres.

Hoca bu değerlerin ikincil sayısının üst sınırını gösterdiğini söyledi.

### 5.4 Kontrol alanı

Slayttaki maddeler (ekrandan, 01:35:00):

- Kontrol alanı 1 ya da 2 byte'tır.
  - Kayan pencerede $w = 7$ ise 1 byte.
  - $w = 127$ ise 2 byte; WAN gibi hat gecikmesi yüksek uygulamalarda.

Kontrol alanının ilk bitleri çerçeve tipini gösterir:

| İlk bitler | Çerçeve |
|---|---|
| `0` | I-Frame |
| `10` | S-Frame |
| `11` | U-Frame |

İki bitle dört tip ayırt edilebilirdi ama üç tip olduğu için I-Frame tek bitle (`0`) gösterilmiştir. Hoca bunun nedenini şöyle açıkladı: en çok gönderilen ve içeriği en fazla olan çerçeve I-Frame'dir; ona tek bit ayırmak en az bir bit tasarruf sağlar.

## 6. I-Frame

I-Frame'in kontrol alanı ($w = 7$ için):

```text
| 0 | N(S) (3 bit) | P/F | N(R) (3 bit) |
```

Pencere boyu 7 iken I-Frame'de akış ve hata kontrolü için iki tane 3 bitlik alan vardır.

**N(S)** gönderilen çerçevenin sıra numarasıdır: kaçıncı pencere/çerçeve gönderiliyor (0'dan 7'ye). Kayan pencerede "data 0, data 3" diye görselleştirilen numara buraya yazılır. 3 bitle $2^3 = 8$ numara ifade edilir; pencere boyu 7 olduğu için bu yeterlidir.

**N(R)** alıcının hangi çerçeveyi beklediğini söyler. Son çerçeve hatasız geldiyse N(R), bir sonraki istenecek çerçevenin numarasıdır. Örneğin gönderici data 0, data 1, data 2 gönderdiyse ve hepsi hatasız geldiyse alıcı ACK 3 gönderir; bu 3 değeri N(R) alanına yazılır.

> **Hocanın vurgusu:** "ACK 3 nereye girer?" diye sorulursa cevap: HDLC'de I-Frame'in N(R) alanına.

Hatalı alımda N(R) hatalı çerçevenin numarasını taşır. Örneğin 5'e kadar gönderildi ve alıcı 3'ten sonra hatalı almaya başladıysa N(R)=3 gönderir: "bana 3'ü yeniden gönder."

Pencere boyu 127 olduğunda bu alanlar 3 bitten 7 bite genişler ($2^7 = 128$ numara). Amaç yine akış ve hata kontrolüdür.

## 7. S-Frame

### 7.1 Yapı ve kodlar

Slayttaki tanım: S-Frame, iki tarafın da karşıya gönderecek verisi olmadığı anlamına gelir (ekrandan, 01:40:00). S-Frame verinin kendisini değil, verinin nasıl iletildiğine dair kontrol kısmını taşır.

```text
| 1 | 0 | Code (2 bit) | P/F | N(R) (3 bit) |
```

İlk iki bit `10`, N(R) üç bit, P/F bir bittir; 8 bitten geriye kod için iki bit kalır (ekrandan, 01:45:00).

| Kod | Ad | Anlamı |
|---|---|---|
| `00` | RR (Receive Ready) | Almaya hazırım |
| `01` | REJ (Reject) | Geri dön N: N(R) ve sonrasını yeniden gönder |
| `10` | RNR (Receive Not Ready) | Şu an almaya hazır değilim |
| `11` | SREJ (Selective Reject) | Yalnız N(R) numaralı çerçeveyi yeniden gönder |

Hoca REJ ve SREJ farkını önceki haftanın örneğiyle hatırlattı: gönderici 0, 1, 2, 3, 4 numaralı çerçeveleri gönderdi. Alıcı REJ 2 gönderirse gönderici 2, 3 ve 4'ü yeniden gönderir. SREJ 2 gönderirse yalnız 2'yi gönderir; 3 ve 4'ün alındığı varsayılır. RNR ise bir sorun nedeniyle şu an almaya hazır olunmadığını söyler. REJ ve SREJ, alıcının göndericiye olumsuz geri bildirim vermesi için kullanılır.

### 7.2 RR'nin dört kullanımı

Slayttaki maddeler (ekrandan, 01:45:00): ACK, POLL (P=1), REJECT POLL (F=1); hoca dördüncüsünü ACCEPT SELECT olarak saydı.

**ACK.** RR, N(R)'ye kadar olan çerçeveleri onaylar. RR 5 gönderildiyse 0, 1, 2, 3, 4 numaralı çerçeveler alınmıştır. Kod `00` ve N(R) alanında örneğin `011` (3) varsa: "3'e kadar olanları aldım, bana 3'ü gönder."

**POLL.** S-Frame'in ilk dört biti `1000` (yani RR) ve P/F biti 1 ise ve bunu birincil gönderiyorsa bu bir poll'dur: "göndermek istediğin bir şey var mı? Varsa gönder."

**REJECT POLL ve kabul edilen poll.** Birincil RR, P=1 ile poll yaptı. İkincilin göndereceği veri varsa bunları I-Frame'lerle gönderir: her veri çerçevesinde F=0 ("daha göndereceğim"), sonuncusunda F=1 ("bitti") yapar. Bu akış poll'un kabulüdür (accept poll). İkincilin gönderecek hiçbir şeyi yoksa F=0 ile bir şey göndermeden doğrudan RR, F=1 ile cevap verir: "sana göndereceğim hiçbir şey yok." Bu reject poll'dur.

**ACCEPT SELECT.** Birincil bir select gönderdiğinde ikincil RR, F=1 ile cevap verirse bu select'in kabulüdür.

Aynı bit dizisi (RR, F=1) hem reject poll hem accept select anlamına gelebilir. Hoca burada belirleyicinin önce sorulan soru olduğunu vurguladı ve bunu günlük dille anlattı: "Kapıyı açmayayım mı?" sorusuna "evet" demek açma anlamına, "Kapıyı açayım mı?" sorusuna "evet" demek açma isteği anlamına gelir. Soru select ise `1000` + F=1 accept select, soru poll ise aynı dizi reject poll anlamına gelir.

P ve F'nin hangisi olduğu gönderen tarafa bağlıdır: birincil 1 gönderirse P (poll), ikincil 1 gönderirse F'dir. İkincil, birincile poll yapamaz.

**Soru:** Soldaki listede accept select yazıyor, zaman diyagramında ise accept poll anlattık. Bunlar aynı terim mi? **Cevap:** Hayır. Accept poll bir akıştan doğar: ikincil önce F=0 ile verilerini gönderir, en sonunda F=1 gönderir; bu akış poll'un kabul edildiğini gösterir. Accept select ise "sana bir şey göndereceğim" diyen select'e F=1 ile verilen cevaptır.

### 7.3 RNR'nin üç kullanımı

Slayttaki maddeler (ekrandan, 01:50:00 ve 01:55:00):

- ACK
- SELECT
  - P=1
  - Birincil RR'yi P=1 ile gönderirse bu POLL anlamına gelir.
- REJECT SELECT
  - F=1

RNR'nin kontrol alanı `1010` ile başlar. Birincil RNR'yi P=1 ile gönderirse bu **select**tir: "seni seçtim, sana bir şey göndereceğim" (hoca bunu bir çizgi filmdeki "seni seçtim" sahnesine benzetti). İki cevap olabilir. İkincil müsaitse RR, F=1 ile cevap verir: **accept select**. Belli bir süre sonra birincil veri gönderir. İkincil kabul etmiyorsa RNR, F=1 ile cevap verir: **reject select**.

Slayttaki zaman diyagramı (ekrandan, 01:55:00):

```text
SELECT:         Primary --- RNR, P=1 ---> Secondary
ACCEPT SELECT:  Primary <--- RR, F=1 ---- Secondary
REJECT SELECT:  Primary <--- RNR, F=1 --- Secondary
```

**Soru:** Birincil cihaz her şeyi yönetmiyor muydu? İkincil nasıl kabul etmeyebilir; kabul etmek zorunda değil mi? **Cevap:** İkincilin o an alamayacak durumda olması mümkündür. Bu, birincile karşı gelmek değildir; örneğin bir işlem yapıyordur ya da tamponunu henüz işleyip bitirememiştir. Mesajlar S-Frame olduğu belli olacak biçimde geldiği için alıcı gerekirse tamponda önce S-Frame olup olmadığına bakıp sonra I-Frame'leri işleyebilir.

**Soru:** Accept select'i hep RR ile, reject select'i hep RNR ile mi göndereceğiz? **Cevap:** Evet. F=1 ile RR gönderilirse "select'ini kabul ettim", F=1 ile RNR gönderilirse "kabul etmedim" anlamına gelir.

Hoca, bugün kullanılan ağlarda (örneğin bu derste konuşurken bile) arka planda kabul etme, reddetme, alamama, gecikme gibi pek çok olayın veri bağı katmanında böyle yürüdüğünü; üstünde de beş katman daha olduğunu söyledi.

### 7.4 REJ ve SREJ'de N(R)'nin anlamı

Teneffüsten sonra hoca REJ ve SREJ'de N(R)'ye konan değerin anlamını yeniden özetledi:

- **REJ (geri dön N, go-back-N ARQ):** N(R)=3 ise "3 numaralı çerçeve ve sonrasını alamadım." Alıcı aslında bazılarını almış olsa bile hepsini alamadım der. Gönderici N(R)'nin gösterdiği çerçeveyi ve sonrakileri yeniden gönderir.
- **SREJ (seçici ret):** Yalnız alınamayan çerçevenin numarası söylenir. Gönderici yalnız N(R) numaralı çerçeveyi yeniden gönderir.

İki komutun kodu farklı olduğu için N(R) değeri farklı anlam taşır.

## 8. U-Frame

### 8.1 Yapı

Slayttaki maddeler (ekrandan, 02:15:00):

- Oturum denetimi için kullanılır.
- Veri alanı, sistem yönetimi işlevleri için gereken bilgiyi taşır.
- Birinci kod alanı 2 bit, ikinci kod alanı 3 bittir.
- $2^5 = 32$ farklı durum.

```text
| 1 | 1 | Code (2 bit) | P/F | Code (3 bit) |
```

U-Frame oturumu başlatmak, bitirmek, oturumla ilgili anahtar ya da bilgileri alıp vermek gibi yönetim işleri içindir. İki taraf aynı protokolü bildiği için "oturumu başlatmak için şu numaralı işlevi çalıştır" gibi işlevler de gönderilebilir. Kontrol alanı `11` ile başlıyorsa çerçeve U-Frame'dir. Kod için 2 + 3 = 5 bit kalır, yani 32 farklı yönetim işlevi istenebilir.

Bu işlevler beş kategoride incelenir: mod ayarlama, numarasız değişim (unnumbered exchange), bağlantı kesme (disconnection), başlatma (initialization) ve diğerleri.

### 8.2 Mod ayarlama

Mod ayarlama, iletimin nasıl yapılacağını karşı tarafa bildirir; böylece iki taraf da aynı modda çalışır.

- **SNRM (Set Normal Response Mode):** Pencere boyu 7 iken normal cevap modunda çalışmak istendiğini bildirir. Hocanın anlatımına göre beş kod biti dört 0 ve bir 1'dir: `00-001`. Bu, birincilin her şeyi yönettiği, ikincillerin bütün iletişimi birincil üzerinden yürüttüğü moddur.
- **SARM (Set Asynchronous Response Mode):** Hat boşken ikincillerin birincil başlatmadan gönderebildiği mod. Birincil olan bitenden haberdardır ama işi o başlatmaz.
- **SABM (Set Asynchronous Balanced Mode):** Dengeli mod; farklı bir bit dizisiyle istenir.
- 127'lik pencere için bu komutların uzatılmış (extended) sürümleri vardır; bit dizileri farklıdır.

<!-- BELİRSİZ: SARM, SABM ve uzatılmış sürümlerin bit dizileri derste söylenmedi, slayt karesi yok. -->

### 8.3 Numarasız değişim

Slayttaki maddeler (ekrandan, 02:20:00):

- Veri bağlantısı bilgi değişimi
  - `00-100` (UP, Unnumbered Poll): poll isteği
  - `00-000` (UI, Unnumbered Info): senkronizasyon için kullanılacak tarih/saat bilgisinin değişimi

İki taraf birbirine mesaj gönderip alırken (gerektiğinde piggybacking ile ACK bilgisini verinin içine koyarak) neyin gönderildiği, neyin alındığı, şimdi poll yapılıp yapılmayacağı gibi bilgiler de U-Frame ile söylenebilir. **UP** poll isteği göndermek için kullanılır. Hoca, S-Frame'lerde de poll olduğunu ve çerçevelerin art arda kullanılabileceğini söyledi: örneğin önce bir U-Frame, ardından bir S-Frame gönderilerek bir anlam ifade edilebilir.

**UI** senkronizasyon için iki tarafın zamanının ortak olmasını sağlar. Hoca bunu birkaç günlük örnekle anlattı: bilgisayarın saati doğru değilse bazı resmî sitelere girilemeyebilir; internete hiç bağlanmayan bir telefonun saati bir ayda bir iki dakika kayabilir; arabanın saati senkronize edilmezse kayar. Günün uzunluğu da her gün tam 24 saat değildir ve bunu hesaplayan merkezler vardır. Bilgisayarların da zamanlarının milisaniye ya da daha ince düzeyde denk olması gerekir.

UI hem komut ("hadi zamanlarımızı denkleştirelim") hem cevap ("denkleştirdik") olabilir. Komut olarak gönderilirse karşı tarafa bir parametre listesi (tarihin gün, ay gibi parçaları) iletilir. Cevap olarak gönderiliyorsa önce bir istek gelmiş olmalıdır; bu durumda alıcının zamansal ve diğer kapasite bilgileri bildirilir. UI ayrıca UP ile gelen poll isteğine verilen cevaptır: karşı taraf UP gönderdiyse cevap UI ile verilir.

### 8.4 Bağlantı kesme

Bağlantı kesmenin üç tipi vardır:

- **DISC:** Bağlantıyı başlatan taraf bağlantıyı sonlandırmak istiyorsa DISC gönderir.
- **RD (Request Disconnect):** Bağlantıyı kabul eden ve iletim yapan karşı taraf (muhatap) bağlantıyı sonlandırmak istiyorsa RD gönderir.
- **DM:** Mod ayarlamak için gönderilen isteğe karşı taraf olumsuz cevap veriyorsa bunu DM ile bildirir.

Hoca DISC ve RD'nin bit dizilerinin aynı olduğunu, anlamın kimin gönderdiğine göre değiştiğini söyledi: bağlantıyı başlatan sizseniz bu dizi DISC, siz değilseniz RD anlamına gelir.

Hoca bu kadar çok çerçeve tipinin neden anlatıldığını da açıkladı: bunlar veri değildir, ama verinin akabilmesi için bile pek çok şeyin yapılması gerekir (konuşmak, bağlantıyı kesmek, hatalı gelen veriyi yeniden istemek, doğru geldiğini bildirmek). Çevrimiçi derste konuşan hocanın karşısında bir bilgisayar vardır ve iletişim neredeyse yarı çift yönlüdür. Amfide ise öğrencilerin yüzlerinden, bakışlarından, baş sallamalarından anlaşılıp anlaşılmadığı görülür; bunlar da birer geri bildirim mesajıdır. İletişim, verilenin alınıp alınmadığına dair karşılıklı mesajları da içerir.

### 8.5 Başlatma

Slayttaki maddeler (ekrandan, 02:30:00):

- Bütün taraflar için başlatmada kullanılır.
  - `10-000`, P ile (SIM, Set Initialization Mode)
    - Komut birinci istasyondan ikinciye gönderilir.
    - SIM komutuna cevap olarak UI komutu gönderilir.
  - `10-000`, F ile (RIM, Request Initialization Mode)
    - "SIM komutu bekliyorum" anlamına gelir.
    - İkinci istasyon, birinciden SIM komutu almadan mod ayarlama komutuna cevap veremiyorsa kullanılır.

Bir şeyi bitirmek kadar başlatmak da gerekir. Bağlantıyı kimin başlattığının bilinmesi önemlidir, çünkü aynı mesajı farklı kişiler gönderdiğinde anlamı değişir: bağlantıyı başlatanın "evet"i ile muhatabın "evet"i farklı şeyler ifade eder.

SIM ve RIM'in bitleri aynıdır. Birincil gönderirse SIM, birincil olmayan bir cihaz gönderirse RIM olur. Örneğin NRM'de başlatma ve bitirme birincil üzerinden yürür; iletişimin başlamasını isteyen ama başlatma yetkisi olmayan ikincil, RIM göndererek birincili "SIM bekliyorum" diye dürter. Birincil SIM gönderebilir ya da müsait olmadığı için göndermeyebilir. ARM gibi ikincilin de SIM gönderebildiği durumlarda, SIM'i gönderen ikincil bağlantıyı başlatan taraf, öteki ikincil de muhatap olur; ikisi de ikincil olsa bile aynı kod dizisi kimin gönderdiğine göre farklı anlam taşır.

Hoca el sıkışma protokollerinin ilerleyen haftalarda görüleceğini söyledi.

### 8.6 Diğer komutlar

- **FRMR (Frame Reject):** Alınan çerçevede sözdizimsel bir hata varsa, örneğin alıcıda karşılığı olmayan bir kod geldiyse, bunu bildirmek için gönderilir. Bağlantı kurulurken ve başlatma işlemleri sırasında oluşan bu tür hatalar FRMR ile bildirilir.
- **RSET (Reset):** FRMR'ye karşılık olarak üretilir: "Hata alıyorsan her şeye baştan başlayalım." Hoca slayttaki sıranın yanlış yazıldığını, FRMR'nin önce gelmesi gerektiğini söyledi. Bir şeyi başlatmak bile yalnız senkronize olmakla bitmez; iki taraf karşılıklı protokol bilgisi gönderir (hoca sertifikaları örnek gösterdi). Bu sırada sorun çıkarsa FRMR gönderilir, karşı taraf da ne yapılacağını bildireceği RSET'i gönderir.
- **XID (Exchange Identification):** Genellikle ikincil cihazların kendilerini tanıtmak için kullandığı komuttur: "Buradayım, adresim şu." Hoca kablosuz algılayıcı ağlarını örnek verdi: bir bahçeye ya da bir alana bin algılayıcı bırakılmıştır; bazıları bozulmuş, bazıları birincilin kapsama alanı dışında kalmış olabilir. Ağa sonradan katılan bir algılayıcı "ben 3 numaralı algılayıcıyım" diye kendini tanıtır. Birincil, örneğin dört ikincille çalışırken bir farklılık sezdiğinde ikincil kendini XID ile tanıtır.

## 9. P/F Biti

Slayttaki madde ve şema (ekrandan, 02:35:00):

```text
P/F biti her zaman 1'dir.

Birincil  ---- P ---->  İkincil
Birincil  <--- F -----  İkincil
```

Anlamlı bir mesaj gönderiliyorsa P/F biti her zaman 1'dir. 0 da olur ama 0'ın kendi başına anlattığı bir şey yoktur; anlamlı olan 0'dan 1'e geçiştir. Veri gönderilirken ve veri bitmemişken P ya da F 0'dır; 1'e geçtiği an bir şey anlatır. Birincil bu biti ikincile 1 olarak gönderirse **Poll**, ikincil birincile 1 olarak gönderirse **Final** adını alır. Hoca slaytta ikincil tarafın etiketinin unutulduğunu söyleyerek bunu düzeltti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:41:00): Byte yönelimli senkron protokollerdeki kontrol karakterlerinden on tanesini yazıp açıklayınız.

> **Çözüm:** Bölüm 3.2'deki tablodan seçilebilir. Örneğin: SYN (kanalı etkin kılar), PAD (tamamlama), DLE (kontrol karakterleri için kaçış), ENQ (istek), SOH (başlığın başı), STX (verinin başı), ITB (ara bloğun sonu), ETB (iletim bloğunun sonu), ETX (metnin sonu), EOT (iletimin sonu), BCC (LRC 1 byte, CRC 2 byte), ACK0/ACK1 (çift/tek numaralı blokların onayı), WACK (göndermeden önce bekle), TTD (geçici bekleme), RVI (acil cevap isteği), NUL (boşluk doldurma).

**Soru 2** (derste sözlü, 00:44:52): Veri, içinde DLE ETX dizisini taşırsa ne olur?

> **Çözüm (derste verildi):** Önünde DLE bulunan ETX kontrol karakteri sayılacağı için alıcı çerçeveyi yanlış böler. Olasılık azdır (%5 × %5 = %0,25 örneği), ama çözüm verideki DLE'nin önüne bir DLE daha koymaktır. Alıcı gördüğü DLE'yi atar, ardından geleni veri olarak alır. Yine de yanlış alınırsa veri yeniden istenir.

**Soru 3** (derste sözlü, 01:38:44): Dur-bekle ya da kayan pencerede gönderilen "ACK 3" bilgisi HDLC mimarisinde nereye girer?

> **Çözüm (derste verildi):** I-Frame'in N(R) alanına. Data 0, 1, 2 hatasız alındıysa N(R)=3, yani bir sonraki beklenen çerçevenin numarası yazılır.

**Soru 4** (derste sözlü, 02:33:44): Bir U-Frame'in kontrol alanı verildiğinde (hocanın örneği: başı `11`, ardından `11`, ortada P/F, sonra `101`) bu çerçeve ne anlama gelir?

<!-- BELİRSİZ: hoca bit dizisini "1 1 1 1 1 0 1" diye okudu; P/F bitinin değeri ve dizinin tam hâli altyazıdan net çıkmıyor. -->

> **Çözüm (derste verilmedi):** İlk iki bit `11` olduğu için çerçeve U-Frame'dir. Birinci kod alanı `11`, ikinci kod alanı `101` olarak okunursa beş bitlik kod `11-101` olur. Yaygın HDLC tablosunda büyük olasılıkla bu kod XID'ye (Exchange Identification), yani ikincilin kendini tanıtma komutuna karşılık gelir. Derste bu kodun bit değeri gösterilmedi.

## Dersin Toparlaması

Bu derste veri bağı denetiminin görevleri (senkronizasyon, akış kontrolü, hata kontrolü, iletim kuralları) ve bu görevleri yerine getiren protokoller ele alındı. Asenkron protokollerin başlangıç ve bitiş bitleriyle çalıştığı, senkron protokollerin ise bayraklarla daha hızlı iletim sağladığı görüldü. Byte yönelimli tarafta kontrol karakterleri, veri ve kontrol çerçeveleri, DLE ile veri saydamlığı, çok bloklu çerçeveler ve bunları kullanan BSC yöntemi incelendi. Bit yönelimli tarafta ise HDLC'nin istasyon tipleri, yapılandırmaları ve NRM, ARM, ABM modları; flag alanı ve bit doldurma; adres ve kontrol alanları; I-Frame'in N(S) ve N(R) alanları; S-Frame'in RR, REJ, RNR, SREJ kodları ile poll ve select akışları; U-Frame'in mod ayarlama, numarasız değişim, bağlantı kesme, başlatma ve diğer komutları ile P/F biti anlatıldı.

Dersin ana fikri, aynı bit dizisinin bağlama göre farklı anlamlar taşıyabilmesidir: RR, F=1 bir poll'a cevapsa reject poll, bir select'e cevapsa accept select olur; SIM/RIM ve DISC/RD de gönderenin kim olduğuna göre ayrılır. Hoca bir sonraki derste HDLC'nin nasıl çalıştığıyla devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
