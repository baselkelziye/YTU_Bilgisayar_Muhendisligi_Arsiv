# Ders 1 Çalışma Özeti: Örnekleme, Nicemleme, Sayı Sistemleri ve Kodlama

## Genel Konular

- Analog dünyadan sayısal dünyaya geçiş
  - Dış dünyadaki işaretler süreklidir (analog). $t_1$ ile $t_2$ arasındaki her aralıkta sonsuz sayıda değer barındırırlar.
  - Bilgisayar (computer) sayısaldır. Belleği (RAM, SSD, sabit disk, bulut) sınırlıdır (ekrandan, 00:10:00). Bu yüzden işaretin ayrıklaştırılması gerekir.
- Örnekleme (sampling)
  - İlk adım işareti zamanda ayrıklaştırmaktır. İki örnek arasındaki süre örnekleme periyodu $T_s$'dir; $T_s = 1/f_s$.
  - $T_s$ çok büyük seçilirse bellek ve işlem gücü kazanılır, ama işaretteki önemli tepeler kaybolabilir (ör. biyomedikal bir işarette kritik bir tepe).
  - $T_s$ çok küçük seçilirse işaret iyi temsil edilir, ama bellek ve hesap yükü artar.
  - Amaç, işaretin temel özelliklerini kaybetmeden olabildiğince geniş bir $T_s$ seçmektir.
- Sinüzoidal işaretin parametreleri
  - Genlik $A$: işaret $-A$ ile $+A$ arasında salınır.
  - Frekans $f$: birim zamanda (1 saniyede) dalganın kendini kaç kez tekrarladığı. Birimi Hz.
  - Periyot $T = 1/f$: bir çevrimin süresi. Frekans ile ters orantılıdır: frekans artınca $T$ azalır (ekrandan, 00:20:00).
  - Faz $\varphi$: işaretin başlangıç kayması. Sinüs ile kosinüs aynı fonksiyonun $90^\circ$ faz farklı hâlidir.
  - Genel ifade: $x(t) = A\sin(\omega t + \varphi) = A\sin(2\pi f t + \varphi)$, $\omega = 2\pi f$ (ekrandan, 00:20:00).
- DC ve AC bileşenler
  - DC: frekansı sıfır, salınım yapmayan sabit değer. Bir işaretin ortalamasını verir.
  - AC: frekansı sıfırdan büyük, salınım yapan kısım. AC bileşenin ortalaması sıfırdır.
  - Her işaret "DC (ortalama) + AC (salınım)" diye ayrıştırılabilir. AC kısım, DC seviyesinin üzerine binmiş gibi düşünülebilir.
  - "Current" (akım) adı güç işaretlerinden gelir. Şehir şebekesi Avrupa'da 220 V / 50 Hz, Amerika'da 110 V / 60 Hz civarıdır.
- Fourier analizi
  - Bir işaret (fonksiyon), farklı frekanslı ve farklı genlikli sonsuz sayıda sinüzoidal bileşenin toplamı olarak yazılabilir. İlk bileşen $f = 0$'daki DC kısımdır (ekrandan, 00:25:00).
  - Hocanın tahtadaki basitleştirilmiş gösterimi (faz ihmal edilerek): $x(t) = \int_{0}^{\infty} A(f)\,\sin(2\pi f t)\,df$.
  - Gerçek bir kaynak sonsuz frekans üretemez. Kaynağın fiziksel yapısı bir $f_{max}$ belirler; bunun üstündeki bileşenlerin genliği sıfırdır ($A_x = 0$). İnsan konuşmasında $f_{max} \approx 4$ kHz.
- Nyquist örnekleme kriteri
  - En kötü durum en yüksek frekanslı bileşendedir: bir çevrimde yalnız iki örnek (iki tepe) alınır. Daha düşük frekanslı bileşenlerde çevrim başına daha çok örnek düşer.
  - Yalnız tepelerden örneklenirse $T_{max} = 2T_s$, yani $f_s = 2f_{max}$. Sıfır geçişleri de alınırsa $T_{max} = 4T_s$, yani $f_s = 4f_{max}$ (ekrandan, 00:30:00).
  - Genel kural: $f_s \geq 2 f_{max}$. Alt sınır $2f_{max}$ "Nyquist frekansı" diye adlandırılır (ekrandan, 00:35:00).
  - Örnek: 4 kHz'lik ses için en az 8 kHz gerekir; $T_s = 1/8000 = 125\ \mu s$. 16 kHz ile örneklenirse $T_s = 62{,}5\ \mu s$ olur ve işaret daha iyi temsil edilir.
- Ayrık işaret gösterimi
  - $x[n] = x_a(t)\big|_{t = nT_s} = x_a(nT_s)$. $x[n]$ ayrık, $x_a(t)$ süreklidir. $n$ tam sayıdır (0, 1, 2, ...). Örneğin $x[3] = x_a(3T_s)$ (ekrandan, 00:40:00).
- Nicemleme (quantization)
  - Örneklenen işaretin genliği hâlâ sonsuz değer alabilir. Genlik ekseni aralıklara bölünür; bir aralığa düşen bütün değerler tek bir temsilci değerle kaydedilir. Tahtadaki örnekte 3,70–3,80 aralığı 3,75, üstündeki aralık 3,85 ile temsil edilir (ekrandan, 00:45:00).
  - Nicemleme hatası: $\text{Error} = \sum_i |x[i] - x_q|$. Aralık genişliği $\Delta$ ne kadar darsa hata o kadar küçüktür (ekrandan, 00:45:00).
  - $\Delta$, bellekteki word (kelime) genişliğine bağlıdır. $n$ bit ile aralık $2^n$ seviyeye bölünür: 1 bit 2, 2 bit 4 (00, 01, 10, 11), 8 bit 256, 9 bit 512 seviye. Her ek bit $\Delta$'yı yarıya indirir.
  - Zincir: örnekleme → nicemleme → kodlama (encoding). Sonunda veri ikili (binary) hâle gelir.
- Sample-and-hold ve yetersiz örnekleme
  - Örnekler bir saat işaretinin yükselen kenarlarında alınır; değer bir sonraki örneğe kadar tutulur (sample and hold).
  - $f_s = 2f_{max}$ ile yalnız tepeler alınsa da işaret kabaca (üçgensel) geri kazanılabilir. $f_s = f_{max}$ olursa salınım tamamen kaybolur; işaret geri elde edilemez.
- Birim önekleri
  - Ondalık sistemde kilo $10^3$, mega $10^6$, giga $10^9$. Bellek boyutunda kilo $2^{10} = 1024$, mega $2^{20}$, giga $2^{30}$ bayttır.
  - Küçük birimler: mili $10^{-3}$, mikro $10^{-6}$, nano $10^{-9}$, sonra piko ve femto.
- Bellek, word genişliği ve veri tipleri
  - Bellek apartman dairelerine benzetilir: daire sayısı bellek miktarını, dairenin genişliği word genişliğini (8, 16, 32, 64 bit) gösterir. Bitler lojik kapılarla (AND, OR, XOR) saklanır ve işlenir (ekrandan, 00:55:00).
  - Saklanan örnekleri yeniden işarete çevirebilmek için yalnız genlik değerleri yetmez. Örnekleme frekansı ve sayısal değerlerin hangi gerilimlere karşılık geldiği bir başlık (header) içinde saklanmalıdır (WAV, MP3 gibi dosya biçimleri).
  - Temsil edilmesi gereken veri türleri: sayılar (işaretli, işaretsiz, tam sayı, kayan nokta), metin, görüntü, ses, mantıksal değerler, komutlar (ekrandan, 00:55:00).
- Sayı sistemleri
  - Konumsal gösterim: $(\text{Sayı})_r = \sum_{i=0}^{n-1} A_i r^i + \sum_{j=-m}^{-1} A_j r^j$, $0 \leq A_i < r$ (tam kısım + kesir kısmı) (ekrandan, 01:00:00).
  - En düşük basamak LSB (least significant bit, $2^0$), en yüksek basamak MSB (most significant bit).
  - Onluktan ikiliğe: sürekli 2'ye bölünür, kalanlar alttan üste okunur. $21_{10} = 10101_2$, $39_{10} = 100111_2$.
  - Sekizlik (octal) sistem: rakamlar 0–7, her rakam 3 bit. $10101_2 = 25_8$.
  - Onaltılık (hexadecimal) sistem: 0–9 ve A–F, her rakam 4 bit. $0001\,0101_2 = 15_{16}$ (15h). $53FA_{16} = 0101\,0011\,1111\,1010_2$.
  - Bellekteki bit dizisi değişmez; yalnız gösterimi (onluk, ikilik, onaltılık) değişir.
- Bire ve ikiye tümleme
  - Bire tümleyen (1's complement): bütün bitler terslenir. $101101 \rightarrow 010010$.
  - İkiye tümleyen (2's complement): bire tümleyene 1 eklenir. $101101 \rightarrow 010011$.
  - Kısa yol: sağdan ilk 1'e kadar (o 1 dahil) bitler aynen yazılır, geri kalanlar terslenir.
- BCD (Binary Coded Decimal)
  - Her ondalık rakam ayrı ayrı 4 bitle kodlanır ($\lceil \log_2 10 \rceil = 4$). 0 → 0000, 9 → 1001. $21_{10}$ BCD'de $0010\ 0001$ olur.
  - $N$ farklı durum için gereken bit sayısı $\lceil \log_2 N \rceil$'dir. 285 durum için 9 bit gerekir.
- Bilgisayarda sayıların gösterimi
  - Tam sayılar: işaretsiz (unsigned) ve işaretli (signed). Kesirli sayılar: sabit noktalı (fixed point) ve kayan noktalı (floating point).
  - $n$ bitlik işaretsiz sayının aralığı $0 \ldots 2^n - 1$'dir: 8 bitte 0–255, 16 bitte 0–65535.
  - MSB'yi işaret biti yapan basit gösterimde $+0$ ve $-0$ diye iki sıfır oluşur; bir değer israf edilir.
  - İkiye tümleyen gösteriminde bu sorun yoktur. 8 bitte aralık $-128 \ldots +127$'dir; $10000000 = -128$, $11111111 = -1$, $01111111 = +127$.
- Sabit noktalı gösterim
  - Word içinde sabit bir yer ikilik nokta kabul edilir. Noktanın sağındaki basamaklar $2^{-1}, 2^{-2}, \ldots$ ağırlıklıdır.
  - Örnek: $11001.110_2 = 16 + 8 + 1 + 0{,}5 + 0{,}25 = 25{,}75$. 3 kesir bitiyle en çok $0{,}875$ gösterilebilir. Noktayı sola kaydırmak tam sayı kısmını daraltır.
- Kayan noktalı gösterim (IEEE 754)
  - 32 bit: 1 işaret biti, 8 bit yanlı (biased) üs, 23 bit kesir (mantis). Değer $(-1)^s \times 1.f \times 2^{e-127}$.
  - Örnek: $25{,}75 = 11001.11_2 = 1.100111 \times 2^4$. İşaret 0, üs alanı $4 + 127 = 131 = 10000011_2$, kesir $100111000\ldots0$. Baştaki 1 saklanmaz (gizli bit).
  - 64 bit: 1 işaret, 11 bit üs, 52 bit kesir, yanlılık 1023.
- Kodlama
  - Kodlama, sonlu bir kümenin her elemanına bir kod atamaktır. Türk alfabesindeki 29 büyük harfe 1–29, küçük harflere 30–58 kodu verilebilir.
  - Sayısal kodlar: BCD, 3 fazlalık kodu, Aiken kodu, bitişik kodlar ve Gray kodu.
  - Hata sezme ve düzeltme: eşlik (parity) biti, sayıdaki 1'lerin tek ya da çift olduğunu tutar. Tek bitlik bozulmayı sezer, ama eşlik biti bozulursa işe yaramaz. Daha gelişmiş yöntemler: LRC, CRC (çevrimli fazlalık sınaması), Hamming kodu.
  - ASCII karakter kodu: 0 null karakteridir; 65 (41h) 'A', 38 (26h) '&', 46 (2Eh) '.', 97 (61h) 'a'. Farklı alfabeler için genişletilmiş tablolar ve Unicode geliştirilmiştir.

## Hocanın Özellikle Vurguladığı Kısımlar

- En kötü durum en yüksek frekanslı bileşendir
  - Örnekleme frekansını belirleyen işaretin $f_{max}$ değeridir. Düşük frekanslı bileşenler aynı $T_s$ ile zaten daha iyi örneklenir.
- $f_s \geq 2f_{max}$ (Nyquist)
  - Hoca bu ilişkiyi şekil üzerinden öğrencilere tek tek sordu. $f_s$ büyüdükçe işaret aslına yaklaşır, ama alt sınır $2f_{max}$'tır.
- Bilgisayar sesin kendisini değil örneklerini işler
  - Çevrim içi derste duyulan ses de bilgisayarın ses kartında örneklenip nicemlenmiş sestir; anlatılan teori bunun altyapısıdır.
- Gösterim değişir, bit dizisi değişmez
  - Onluk, ikilik, sekizlik ve onaltılık yalnız aynı bellek içeriğinin farklı okunuşlarıdır. Onaltılık gösterim, uzun bit dizilerini okumayı kolaylaştırır.
- İkiye tümleyen ile çift sıfır sorunu çözülür
  - İşaret-büyüklük gösteriminde iki sıfır vardır. İkiye tümleyende her bit dizisi farklı bir değere karşılık gelir ve 256 değerin tamamı kullanılır.
- Bol alıştırma
  - Hoca sayı sistemleri ve kodlama bölümlerinin kitaptan okunmasını, dönüşüm ile ikili toplama-çıkarma örneklerinin elle çözülmesini önerdi.

## Kısa Tekrar Notları

- Analog → örnekleme ($T_s$) → nicemleme ($\Delta$, $2^n$ seviye) → kodlama → ikili veri.
- $T = 1/f$, $\omega = 2\pi f$, $x(t) = A\sin(2\pi f t + \varphi)$.
- DC: $f = 0$, ortalama. AC: $f > 0$, sıfır ortalamalı salınım.
- Fourier: işaret = sinüzoidallerin toplamı; gerçek işaretlerde $f_{max}$ vardır (konuşma ≈ 4 kHz).
- Nyquist: $f_s \geq 2f_{max}$. 4 kHz → en az 8 kHz, $T_s = 125\ \mu s$. 16 kHz → $62{,}5\ \mu s$.
- $x[n] = x_a(nT_s)$.
- $n$ bit → $2^n$ seviye; her ek bit nicemleme aralığını yarıya indirir.
- Bellek önekleri: 1 KB = $2^{10}$ = 1024 bayt, 1 MB = $2^{20}$ bayt, 1 GB = $2^{30}$ bayt.
- $21 = 10101_2 = 25_8 = 15_{16}$. $53FA_{16} = 0101\,0011\,1111\,1010_2$.
- Bire tümleyen: bitleri ters çevir. İkiye tümleyen: bire tümleyen + 1 (ya da sağdan ilk 1'e kadar koru, gerisini ters çevir).
- BCD: her ondalık rakam 4 bit. $21 \rightarrow 0010\ 0001$. $N$ durum için $\lceil \log_2 N \rceil$ bit.
- 8 bit işaretsiz: 0–255. 8 bit ikiye tümleyen: −128 … +127.
- IEEE 754 tek duyarlık: 1 + 8 (yanlılık 127) + 23. Çift duyarlık: 1 + 11 (yanlılık 1023) + 52. $25{,}75 \rightarrow$ işaret 0, üs 10000011, kesir 1001110…
- Eşlik biti tek bitlik hatayı sezer; LRC, CRC ve Hamming daha güçlüdür.
- ASCII: 'A' = 65 = 41h, 'a' = 97 = 61h.

## Detaylı Açıklamalar

- **Neden ayrıklaştırma?** Analog bir işaret iki zaman anı arasında sonsuz sayıda değer taşır. Bilgisayarın belleği ise sınırlıdır, bu yüzden işaret olduğu gibi saklanamaz. Önce zaman ekseni ayrıklaştırılır (örnekleme), sonra genlik ekseni ayrıklaştırılır (nicemleme), en sonunda her nicemleme seviyesine bir ikili kod verilir (kodlama). Bu üç adımdan sonra işaret bellek gözlerine yazılabilir.
- **Örnekleme periyodunun seçimi.** Seyrek örnekleme belleği ve işlemciyi rahatlatır, ama işaretteki hızlı değişimler kaybolur. Sık örnekleme işareti korur, ama veri miktarı ve hesap yükü büyür. Doğru seçim için işaretin frekans içeriğini bilmek gerekir. Fourier analizine göre işaret farklı frekanslı sinüzoidallerin toplamıdır. Örneklemeyi en çok zorlayan bileşen en hızlı salınan, yani $f_{max}$ frekanslı bileşendir. Bu bileşenin bir periyodunda en az iki örnek alınmalıdır: $T_s \leq T_{max}/2$, yani $f_s \geq 2f_{max}$. Bu alt sınır Nyquist frekansıdır. İnsan sesi için $f_{max} \approx 4$ kHz olduğundan en az 8 kHz örnekleme gerekir. Bu da 125 µs'de bir örnek demektir. 16 kHz seçilirse her 62,5 µs'de bir örnek alınır ve işaret aslına daha yakın temsil edilir.
- **Yetersiz örnekleme.** Örnekler bir saatin yükselen kenarlarında alınır ve sonraki örneğe kadar tutulur (sample and hold). $f_s = 2f_{max}$ iken yalnız tepeler yakalanır; işaret kabaca üçgensel bir biçimde geri elde edilebilir. $f_s$ işaretin kendi frekansına eşit olursa her örnek aynı fazda alınır ve salınım tamamen kaybolur.
- **Nicemleme ve bit sayısı.** Örneklenmiş işaretin genliği hâlâ sürekli bir değerdir (ör. 5,0021232…). Genlik ekseni $\Delta$ genişliğinde aralıklara bölünür. Bir aralığa düşen her değer o aralığın temsilcisiyle (ör. 3,75) kaydedilir. Gerçek değer ile temsilci arasındaki fark nicemleme hatasıdır. Aralık sayısı word genişliğine bağlıdır: $n$ bitle $2^n$ seviye vardır. 8 bitten 9 bite geçmek seviye sayısını 256'dan 512'ye çıkarır, $\Delta$ yarıya iner ve hata azalır.
- **Saklanan verinin yeniden kullanımı.** Bellekte yalnız ikili genlik değerleri duruyorsa işaret yeniden kurulamaz. Örnekler arası süre ($T_s$) ve sayısal değerlerin hangi gerilim aralığına karşılık geldiği de bilinmelidir. Bu bilgiler dosyanın başındaki header'a yazılır. WAV ve MP3 gibi ses dosyası biçimleri bu yapıya örnektir. Veri tipinin nasıl tanımlandığı bu yüzden önemlidir.
- **Sayı sistemleri arasında dönüşüm.** Onluk bir sayı, bölüm 0 olana kadar 2'ye bölünür; kalanlar alttan üste okunarak ikilik karşılık bulunur. 21 için kalanlar sırasıyla 1, 0, 1, 0, 1'dir; sonuç $10101_2$. Ters yönde basamak ağırlıkları toplanır: $16 + 4 + 1 = 21$. Ağırlıklarla doğrudan da kurulabilir: $39 = 32 + 4 + 2 + 1 = 100111_2$. Sekizlik sistemde her rakam 3 bit olduğundan ikili sayı sağdan üçer bitlik gruplara ayrılır ($010\,101 = 25_8$). Onaltılık sistemde 4 bitlik gruplar kullanılır ($0001\,0101 = 15_{16}$). Tersi de aynıdır: $53FA_{16}$'nın her rakamı 4 bite açılır.
- **İşaretli sayılar.** MSB'yi işaret biti yapıp kalan 7 biti büyüklük olarak kullanmak iki ayrı sıfır üretir ($00000000$ ve $10000000$). İkiye tümleyen gösteriminde sayılar bir çember üzerinde dizilmiş gibi düşünülür. 0'dan artarak $01111111 = +127$'ye gelinir. Sonraki dizi $10000000$'dır; ikiye tümleyeni yine $10000000$ olduğundan değeri $-128$'dir. $11111111$'in ikiye tümleyeni $00000001$ olduğundan değeri $-1$'dir. Böylece 256 farklı dizinin her biri ayrı bir değere karşılık gelir.
- **Kesirli sayılar.** Sabit noktalı gösterimde noktanın yeri sabittir; kesir kısmı sınırlı sayıda bitle sınırlı çözünürlük verir (3 bitte en çok 0,875). Kayan noktalı gösterim sayıyı $1.f \times 2^{e}$ biçimine getirir. Nokta, solda tek bir 1 kalana kadar kaydırılır; kaydırma miktarı üs olur. Üsse 127 (çift duyarlıkta 1023) eklenerek yanlı üs alanına yazılır. Baştaki 1 her normalize sayıda bulunduğundan saklanmaz. 25,75 için: $11001.11 = 1.100111 \times 2^4$, üs alanı 131, kesir 100111 ile başlar.
- **Kodlama ve hata sezme.** Kodlama bir kümenin her elemanına benzersiz bir bit dizisi atamaktır. BCD rakamları, ASCII karakterleri kodlar. Sayısal sistemlerin analog sistemlere bir üstünlüğü hata sezme ve düzeltmedir. Eşlik biti en basit yöntemdir: 1'lerin sayısının tek mi çift mi olduğu ek bir bitte tutulur, tek bitlik bir bozulma bu sayede fark edilir. Daha çok eşlik biti ile farklı bölgeler ayrı ayrı denetlenebilir. LRC, CRC ve Hamming kodları bu fikrin gelişmiş biçimleridir.
- **Ders sonrası notlar.**
  - Hoca birim öneklerini anlatırken "1 megahertz 1000 hertz'e denk gelir" dedi; doğrusu 1 kHz = 1000 Hz, 1 MHz = $10^6$ Hz.
  - Hoca 16 kHz örnekleme için önce "62,5 milisaniye" dedi, sonra mikrosaniye diye düzeltti; doğrusu $62{,}5\ \mu s$.
  - Hoca yanlı üs alanına 0 yazılınca $2^{-127}$ elde edildiğini söyledi. IEEE 754'te üs alanının tamamen 0 (ve tamamen 1) olduğu durumlar büyük olasılıkla sıfır, normalize olmayan sayılar ve özel değerler için ayrılmıştır; normalize sayılarda üs alanı 1–254 arasıdır.
  - Hoca LRC'yi "length random coding" diye açtı; LRC büyük olasılıkla "Longitudinal Redundancy Check" (boyuna fazlalık sınaması) kısaltmasıdır.
  - Altyazıda "ICAN kodu" geçen kod büyük olasılıkla Aiken kodudur. <!-- BELİRSİZ: kod adı altyazıda "ICAN" diye yazılmış, karede doğrulanamadı -->

<!-- BELİRSİZ: Kayıtta 01:00:00'dan sonrasına ait kare yok. Sayı sistemleri, tümleme, IEEE 754 ve ASCII örneklerindeki rakamlar altyazıdan ve python ile doğrulanarak yazıldı; tahtadaki yazımla karşılaştırılamadı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
