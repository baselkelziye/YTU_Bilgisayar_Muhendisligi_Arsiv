# Ders 1 Genişletilmiş Notu: Örnekleme, Nicemleme, Sayı Sistemleri ve Kodlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Analog Dünyadan Sayısal Dünyaya
- 2. Örnekleme ve Örnekleme Periyodu
- 3. Sinüzoidal İşaretin Parametreleri
- 4. DC ve AC Bileşenler
- 5. Fourier Analizi ve En Yüksek Frekans
- 6. Nyquist Örnekleme Kriteri
- 7. Ayrık İşaret Gösterimi
- 8. Nicemleme ve Word Genişliği
- 9. Sample-and-Hold ve Yetersiz Örnekleme
- 10. Birim Önekleri
- 11. Bellek, Lojik Kapılar ve Veri Tipleri
- 12. Sayı Sistemleri
- 13. Bire ve İkiye Tümleme
- 14. Sekizlik ve Onaltılık Sistemler
- 15. BCD ve Gereken Bit Sayısı
- 16. Bilgisayarda Tam Sayıların Gösterimi
- 17. Sabit Noktalı Gösterim
- 18. Kayan Noktalı Gösterim (IEEE 754)
- 19. Kodlama, Hata Sezme ve ASCII
- Örnek Sorular
- Dersin Toparlaması

## 1. Analog Dünyadan Sayısal Dünyaya

Hoca derse, bir önceki derste başlanan sayısal işaret işleme konusunu hızlıca tekrar ederek başladı. Bu dersin hedefi sayı sistemlerine ve oradan kodlamaya geçmek; sonraki derslerde de lojik devre temellerine geçilecek. Hoca tahtaya üç şey çizdi (ekrandan, 00:10:00): dış dünyayı temsil eden bir küre ("Analog (Sürekli)"), ona doğru bir okla bağlanan bir bilgisayar ("Computer – Sayısal") ve bölmelere ayrılmış bir bellek ("Memory: RAM, SSD, Bulut – Limitli").

Bilgisayar, bilgiyi işleyeceğimiz ve algoritmaları koşturacağımız yapıdır. Yanında bir belleği vardır. Bu bellek RAM, SSD, sabit disk ya da bulut gibi yapılardan oluşur ve en önemli özelliği sınırlı olmasıdır. Öte yandan dış dünyadan algıladığımız işaretler süreklidir. Tahtadaki örnekte bir işaretin $t_1$ ile $t_2$ arasındaki parçası gösterildi: bu aralıkta hiçbir ayrıklaştırma yoktur, dolayısıyla işaret sonsuz sayıda değer barındırır. Sınırlı bir belleğe sonsuz bilgi sığmaz; işaretin bir şekilde ayrıklaştırılması gerekir.

## 2. Örnekleme ve Örnekleme Periyodu

Çözümün ilk adımı örneklemedir (sampling). İşaret zaman ekseninde ayrık (discrete) hâle getirilir. Ardışık iki örnek arasında geçen süreye örnekleme periyodu (sampling period) denir ve $T_s$ ile gösterilir.

Asıl soru örneklemenin ne sıklıkta yapılacağıdır, yani $T_s$'nin nasıl seçileceğidir. Hoca iki uç durumu karşılaştırdı:

- **Seyrek örnekleme (büyük $T_s$):** İşlenecek veri azdır; bellek ve işlem gücü açısından avantajlıdır. Ama işaretteki önemli noktalar kaybolabilir. Hoca bir biyomedikal işaret örneği verdi: örnekler tepelerin arasına denk gelirse işaretteki kritik bir tepe hiç kaydedilmeyebilir. İşaretin aslına benzerliği kaybolur.
- **Sık örnekleme (küçük $T_s$):** Örnek aralığı neredeyse "epsilon kadar" daraltılabilir; işaret çok iyi temsil edilir. Ama bu kez bellek ve hesap gücü yükü çok artar.

Bu yüzden öyle bir aralık seçilmelidir ki hem olabildiğince geniş olsun hem de işaretin temel özellikleri kaybolmasın. $T_s = 1/f_s$ olduğundan, örnekleme periyodunu belirlemek örnekleme frekansını belirlemekle aynı şeydir (ekrandan, 00:20:00: "$1/f_s = T_s = ?$ → periyodun belirlenmesi → frekansın belirlenmesi"). Bunun için Fourier analizinden yararlanılır.

## 3. Sinüzoidal İşaretin Parametreleri

Fourier analizine geçmeden önce hoca sinüzoidal işaretin temel parametrelerini hatırlattı (ekrandan, 00:15:00 ve 00:20:00).

- **Genlik ($A$):** İşaret $-A$ ile $+A$ arasında salınır.
- **Frekans ($f$):** İki sinüzoidal işareti birbirinden ayıran temel büyüklüktür.
- **Periyot ($T$):** Bir çevrimin tamamlanma süresidir; $T = 1/f$.
- **Faz ($\varphi$):** İşaretin nereden başladığını, yani başlangıç koşulunu belirtir. İşaret zaman ekseninde ileri ya da geri kaydırılabilir; bu kayma açı ile ifade edilir. Sinüs ve kosinüs aslında aynı fonksiyondur, aralarındaki tek fark faz farkıdır.

Hoca frekansı açıklaması için bir öğrenciye söz verdi.

**Soru:** Frekans nedir? **Cevap:** Öğrenci, bir saniye içinde dalganın kaç kez tekrarladığı diye tanımladı. Hoca bunu onayladı: birim zamanda sinüzoidal dalga formunun kendini kaç kez tekrarladığıdır.

Hoca aynı birim zaman (unit time) içine iki işaret çizdi (ekrandan, 00:20:00 ve 00:25:00). Biri birim zamanda az salınım yapıyordu (düşük frekans, uzun periyot: "F↓, T↑"), diğeri çok sayıda çevrimi başlatıp bitiriyordu (yüksek frekans, kısa periyot: "F↑, T↓"). Frekans ile periyot arasında ters ilişki vardır.

Bu parametrelerle sinüzoidal işaret şöyle yazılır (ekrandan, 00:20:00):

$$x(t) = A\sin(\omega t + \varphi) = A\sin(2\pi f t + \varphi), \qquad \omega = 2\pi f$$

Burada $2\pi$ bir tam çevrimin radyan cinsinden karşılığıdır; $\omega$ açısal frekanstır.

## 4. DC ve AC Bileşenler

Hoca önceki derste günlük hayatta kullandığımız güç işaretlerinin AC mi DC mi olduğunu sorduğunu hatırlattı. Bir işaret sabit bir değer alıyorsa (ör. 5 V) frekansı sıfırdır ve salınım yoktur; buna doğru akım (direct current, DC) denir. Frekans sıfırdan büyükse işaret salınım yapar; buna alternatif akım (alternating current, AC) denir. "Current" kelimesi akım anlamındadır; bu adlandırma güç işaretleriyle ilgili tarihten gelir.

Genel olarak herhangi bir işaret bir DC bileşen ile AC bileşenlerin toplamı olarak ayrıştırılabilir. DC bileşen işaretin ortalamasını verir. AC bileşen salınım yapan kısımdır ve ortalaması sıfırdır. Hoca bunu, bir sinüzoidal işaretin bir DC seviyesinin üzerine "binmesi" (offset eklenmesi) gibi düşünmeyi önerdi.

Hoca şehir şebekesini örnek verdi: Avrupa'da 220 V ve yaklaşık 50 Hz, Amerika'da 110 V ve yaklaşık 60 Hz.

## 5. Fourier Analizi ve En Yüksek Frekans

Tahtada "Fourier Analysis, 1800" yazıyordu (ekrandan, 00:20:00). Hoca, 1800'lü yıllarda yaşamış bu matematikçinin matematiksel fonksiyonların kendini oluşturan parçalara ayrılıp ayrılamayacağıyla ilgilendiğini anlattı. Vardığı sonuç şudur: belli bir aralıktaki bir işaret, farklı frekanslara sahip sonsuz sayıda sinüzoidalin toplamından oluşabilir.

Tahtada bu toplam alt alta çizildi (ekrandan, 00:25:00): en üstte $f = 0$ olan DC bileşen, sonra $A_1$ genlikli $f_1$ frekanslı bir sinüs, sonra $A_2$ genlikli daha hızlı bir sinüs, en altta $A_N$ genlikli $f_{max}$ frekanslı bir sinüs ve en sonda "$A_x = 0$". Her bileşenin genliği farklı olabilir, yani her biri işarete farklı ölçüde katkı yapar. Bileşenler farklı fazlarda da olabilir, ama hoca basit formu yazmak için fazı hesaba katmadı.

Frekans sürekli bir değişkendir; 1, 2, 3 diye sayılamaz. Bu yüzden toplam bir integral olarak yazılır. Negatif frekans olmadığı için integral sıfırdan başlar. Hocanın basitleştirilmiş gösterimi:

$$x(t) = \int_{0}^{\infty} A(f)\,\sin(2\pi f t)\,df$$

> **Ek bilgi (derste anlatılmadı):** Hocanın yazdığı ifade sezgi için basitleştirilmiş bir gösterimdir. Fourier dönüşümünün tam biçimi her frekans için hem genliği hem fazı taşıyan karmaşık katsayılarla yazılır; bu ayrıntı Sinyaller ve Sistemler dersinin konusudur.

İdeal açıklamada frekanslar sonsuza kadar gider. Gerçekte ise her işaret kaynağının (elektriksel ya da mekanik) üretebileceği bir en yüksek frekans vardır. Hoca, sınıfta konuşurken kulağımıza gelen analog sesin bütün frekansları içermediğini söyledi. İnsan konuşma sisteminde en yüksek frekans ortalama 4 kHz civarındadır; daha tiz konuşanlarda 5 kHz'e çıkabilir. Bir düdük ise 15 kHz'e kadar gidebilir. Dolayısıyla her gerçek işaret için bir $f_{max}$ tanımlanır: bundan sonraki bileşenlerin genliği sıfırdır, işarete başka sinüzoidal katılmaz (ekrandan, 00:25:00: "$f_{max} = 4$ kHz", "$A_x = 0$").

## 6. Nyquist Örnekleme Kriteri

### 6.1 En kötü durum

Hoca, aynı örnekleme aralığının bütün bileşenlere nasıl denk geldiğini tahtada gösterdi. Örnekleme aralığı en yüksek frekanslı bileşenin yalnız tepe noktalarını alacak şekilde seçilsin. Bu bileşende bir çevrimde yalnız iki örnek (iki tepe) alınır. Daha düşük frekanslı bileşenlerde ise aynı $T_s$ ile bir çevrimde çok daha fazla örnek düşer; bu bileşenler daha iyi örneklenir.

> **Hocanın vurgusu:** En kötü durum en yüksek frekanslı bileşende oluşur. Örnekleme frekansını belirleyen bu bileşendir.

### 6.2 $T_{max}$ ile $T_s$ arasındaki ilişki

Hoca en yüksek frekanslı bileşenin tek bir çevrimini büyütüp çizdi (ekrandan, 00:30:00). Bu çevrimin süresi $T_{max} = 1/f_{max}$'tır. Örnekler tepe noktalarından alınmıştı. Hoca bir öğrenciye $T_{max}$ ile $T_s$ arasındaki ilişkiyi sordu. Öğrenci önce dalga boyuyla ilişkilendirmeye çalıştı, hoca bunun olmadığını söyleyip şekilden okumasını istedi. Öğrenci örnekleme aralığının $T_{max}$'tan uzun olamayacağını, şu anki durumda $T_{max}$'ın $T_s$'nin iki katı olduğunu söyledi. Hoca bunu onayladı:

$$T_{max} = 2T_s \quad\Longleftrightarrow\quad f_s = 2 f_{max}$$

Bu bir sınır durumdur; alınabilecek en büyük $T_s$ budur. Daha sık örnekleme yapılabilir. Hoca tepe noktalarına ek olarak sıfır geçişlerini de örnekledi ve başka bir öğrenciye sordu. Cevap (ekrandan, 00:30:00):

$$T_{max} = 4T_s \quad\Longleftrightarrow\quad f_s = 4 f_{max}$$

Bu durum işareti daha iyi temsil eder. Genel olarak $4f_{max}$, $8f_{max}$ gibi daha yüksek örnekleme frekanslarıyla işaret giderek daha iyi örneklenir, ama alt sınır $2f_{max}$'tır. Tahtadaki çerçeveli ifade (ekrandan, 00:35:00):

$$\boxed{f_s \geq 2 f_{max}} \qquad \text{(Nyquist frekansı)}$$

Hocanın sözel tanımı şöyledir: bir analog işareti örneklemek için seçilecek en düşük örnekleme frekansı, işaretin içindeki en yüksek frekansın en az iki katı olmak zorundadır.

### 6.3 İnsan sesi örneği

Hoca, çevrim içi derste duyduğumuz sesin aslında analog ses olmadığını, bilgisayarların ses kartlarında örneklenip sayısallaştırıldığını hatırlattı; anlatılan teori bunun altyapısıdır. Bir öğrencinin hocanın sesini mikrofonla kaydedip ayrıklaştırmak istediğini düşünelim. Öğrenci önce insan ses sisteminin çıkarabileceği en yüksek frekansı bilmelidir: 4 kHz. Nyquist'e göre örnekleme frekansı en az $2 \times 4 = 8$ kHz olmalıdır.

Bu durumda örnekleme periyodu (ekrandan, 00:35:00):

$$T_s = \frac{1}{8\ \text{kHz}} = 125\ \mu s$$

Hoca bunun az olmadığını vurguladı: saniyenin milyonda biri çarpı 125, yani her 125 µs'de bir örnek alınıp kaydedilmesi gerekir.

**Soru:** 8 kHz yerine 16 kHz ile örneklersek sesi daha mı iyi duyarız, daha mı kötü? **Cevap:** Daha iyi. 16 kHz ile örnekleme, 8 kHz'lik örneklerin arasındaki örnekleri de alır; işaretin aslına daha çok yaklaşılır. Bu, $f_{max}$'ın 4 katıdır ve örnekleme periyodu

$$T_s = \frac{1}{16\ \text{kHz}} = 62{,}5\ \mu s$$

olur (ekrandan, 00:35:00).

> **Ders sonrası not:** Hoca 16 kHz için önce "62,5 milisaniye" dedi, hemen ardından "62,5 mikrosaniye" diye düzeltti. Doğrusu $62{,}5\ \mu s$'dir.

### 6.4 Sinyaller ve Sistemler dersiyle ilişki

**Soru:** Bir öğrenci, bu kısmın Sinyaller ve Sistemler dersinin konularıyla aynı olup olmadığını sordu. **Cevap:** Hoca, lojik devre kitaplarının başının da Sinyaller ve Sistemler ile aynı olduğunu söyledi. Bu kısımlar ortak bir taban oluşturmak için gereken temel kavramlardır. Ayrım bundan sonra başlar: Sinyaller ve Sistemler $x[n]$ işaretinin işlenmesiyle devam eder, Lojik Devreler ise ikili (binary) mantık üzerine gider. Hoca ekranda kullandığı PDF'in de Sinyaller ve Sistemler dersinin sunusu olduğunu gösterdi.

## 7. Ayrık İşaret Gösterimi

Örneklemeden sonra işaret ayrık hâle gelir ve $x[n]$ ile gösterilir. Tahtadaki ifade (ekrandan, 00:40:00):

$$x[n] = x_a(t)\big|_{t = nT_s} = x_a(nT_s)$$

Burada $x[n]$ ayrık kısımdır, $x_a(t)$ ise sürekli (analog) kısımdır. $n$ bir tam sayıdır (integer) ve alınan örneklerin indisini gösterir: 0, 1, 2, 3, ... Örneğin $n = 0$ analog işaretin başlangıç anındaki değeri, $n = 1$ $T_s$ kadar sonraki değeri, $n = 2$ $2T_s$ kadar sonraki değeridir. Tahtadaki örnek:

$$x[3] = x_a(3T_s)$$

yani analog işaretin, $t$ anı $3T_s$ olduğundaki değeri.

## 8. Nicemleme ve Word Genişliği

### 8.1 Ayrık işaret doğrudan belleğe yazılabilir mi?

Hoca, ayrıklaştırılmış işaretin artık doğrudan bellek bloklarına girip giremeyeceğini sordu. Bir öğrenci, Sinyaller ve Sistemler'de nicemlemeden (quantization) bahsedildiğini ve kodlama (encoding) yapılması gerektiğini söyledi; hoca bunu doğruladı.

Zaman ekseni ayrıklaştırıldı, ama genlik ekseni ayrıklaştırılmadı. Genlik hâlâ istediği değeri alabilir: 3 olabilir, 5,0021232... gibi virgülden sonra sonsuza giden bir değer olabilir (ekrandan, 00:40:00). Sonsuz sayıda değer saklanamayacağı için genlik ekseninin de belli aralıklara bölünmesi gerekir.

### 8.2 Nicemleme

Tahtadaki örnekte (ekrandan, 00:45:00) genlik ekseni 3,70 – 3,80 – 3,90 gibi sınırlarla aralıklara bölündü. 3,70 ile 3,80 arasına düşen bütün örnekler 3,75 kabul edilir; bir üstteki aralığa düşenler 3,85 kabul edilir. Yani bir aralıktaki bütün değerler tek bir temsilci değerde toplanır ve o değerle sayısallaştırılır. Buna nicemleme (quantization) denir.

Bu işlem bir hata doğurur. Aynı aralığa düşen iki farklı örnek bellekte aynı 3,75 değeriyle saklanır; aralarındaki fark kaybolur. Tahtadaki hata ifadesi (ekrandan, 00:45:00):

$$\text{Error} = \sum_i \left| x[i] - x_q \right|$$

Burada $x_q$ ilgili nicemleme seviyesinin (kuanta) değeridir. Nicemleme aralığı ne kadar darsa hata o kadar küçüktür. Aralığın genişliği $\Delta$ ile gösterilir.

### 8.3 $\Delta$ ve bit sayısı

$\Delta$, bellekteki word kavramına, yani bir bellek gözünde saklanabilecek en büyük sayı değerine bağlıdır. Hoca burada ikili bölgeye girmeye başladığımızı söyledi:

- **1 bit:** 0 ve 1; bölge ikiye ayrılır (üst ve alt).
- **2 bit:** 00, 01, 10, 11; bölge dörde ayrılır (ekrandan, 00:45:00). Nicemleme aralıkları kısalmaya başlar.
- **3 bit:** Her aralık kendi içinde bir kez daha ikiye ayrılır.

Her bit artışında nicemleme aralığı yarıya düşer. $n$ bit kullanılırsa toplam aralık $2^n$ seviyeye bölünür. 8 bitle 256, 9 bitle 512 seviye elde edilir. Seviye sayısı arttıkça $\Delta$ azalır ve hata miktarı düşer.

Hocanın özetiyle iki işlem yapılmıştır: önce nicemleme ile belli aralıktaki değerler tek bir temsilciye toplanır, sonra bu temsilci belli bir bit sayısıyla ifade edilir (kodlama). Zincirin tamamı: analog işaret → örnekleme → nicemleme → kodlama. Sonunda ikili veriye ulaşılır.

## 9. Sample-and-Hold ve Yetersiz Örnekleme

Hoca Sinyaller ve Sistemler sunusundan bazı sayfaları hızlıca geçti. Bir işaret örneklenirken bir saat işareti kullanılır. Saatin yükselen kenarlarına denk gelen anlarda örnek alınır ve bu değer bir sonraki örnek alınacak ana kadar tutulur. Buna sample and hold (örnekle ve tut) devresi denir. Bu $T_s$ süresi boyunca değer okunarak sisteme aktarılır.

Sunudaki iki durum karşılaştırıldı:

- **$f_s = 2f_{max}$:** Yalnız tepe noktaları alınır, ama işaret üçgensel bir biçimde de olsa geri kazanılabilir.
- **$f_s = f_{max}$:** Örnekleme frekansı işaretin frekansıyla aynıdır. İşaret geri elde edilemez; dalgalı yapısına benzer bir işaret bile kalmaz.

> **Ek bilgi (derste anlatılmadı):** $f_s < 2f_{max}$ olduğunda yüksek frekanslı bileşenlerin örneklerden daha düşük frekanslı bir işaret gibi görünmesine örtüşme (aliasing) denir. $f_s = f$ durumunda her örnek aynı fazda alındığı için örnekler sabit bir değer, yani "sıfır frekanslı" bir işaret gibi görünür.

## 10. Birim Önekleri

Hoca ikili ve onlu sistemlerdeki büyüklük öneklerini karşılaştırdı:

- Onlu sistemde 1 kilogram 1000 gramdır; kilo $10^3$, mega $10^6$, giga $10^9$'dur.
- Bellek boyutunda 1 kilobayt $2^{10} = 1024$ bayt, 1 megabayt $2^{20}$ bayt, 1 gigabayt $2^{30}$ bayttır.
- Küçük birimler: miliamper amperin binde biri ($10^{-3}$), mikroamper milyonda biri ($10^{-6}$), nanometre metrenin milyarda biri ($10^{-9}$). Daha küçükleri piko ve femtodur.

> **Ders sonrası not:** Hoca "1 megahertz deyince 1000 hertz'e denk gelir" dedi. Doğrusu 1 kHz = 1000 Hz, 1 MHz = $10^6$ Hz'dir; büyük olasılıkla kilohertz kastedildi.

## 11. Bellek, Lojik Kapılar ve Veri Tipleri

Belleğin genişliği bit seviyesinde ifade edilir: 8 bitlik, 16 bitlik word genişliğine sahip bellek gözleri gibi. Hoca belleği apartman dairelerine benzetti. Örneğin 3 GB'lık bir RAM, 3 giga dairelik bir apartman gibidir; her dairenin genişliği, yani dairede kaç bit saklanacağı word genişliğidir. Bugün yoğun olarak 32 ve 64 bitlik sistemler kullanılır; eskiden anlatım 8 bitlik sistemler üzerinden yapılırdı.

Bir bellek gözünün içindeki bitlerin saklanması lojik kapılarla (logic gates) gerçekleştirilir (ekrandan, 00:55:00: "logic gates – and, or, xor"). Sonraki derslerde AND, OR, XOR ve türevlerinin yapıları, lojik işlemler ve bu kapıların transistör seviyesinde gerçekleştirilmesi görülecek.

### 11.1 Saklanan veriden işareti yeniden kurmak

Hoca, örneklenmiş genlik değerlerini bellek gözlerine yazdığını, ama bu dosyayı okuyacak birinin verileri ayırt edebilmesi gerektiğini söyledi. Önce bir başlık (header) konmalı, ardından işaretin kaç hertz ile örneklendiği yazılmalıdır (ekrandan, 00:55:00: bellek satırının başında "Header, Hz").

**Soru:** Elinde yalnız bellek gözlerine konmuş genlik değerleri (ör. 16 bitlik ikili sayılar) olsa, aynı işareti yeniden oluşturabilir misin? **Cevap:** Öğrenci, frekanstan periyoda geçip örnek aralıklarını bularak grafiğe çevirebileceğini söyledi. Hoca, yalnız genlik değerleriyle bunun yapılamayacağını, $T_s$ değerinin de gerektiğini ve bunun header'a yazılması gerektiğini vurguladı. Ayrıca sayısal değerlerin hangi gerilimlere denk geldiği de bilinmelidir: en büyük pozitif sayı (ör. 0111 1111) 3 V'a mı, 5 V'a mı karşılık gelecek? Analog değerin en büyük ve en küçük değerlerinin hangi sayılara eşlendiği bilinirse işaret düzgün kurulabilir. Bu bilgilerin tamamı header'a yazılır. WAV ve MP3 gibi ses dosyaları ve sıkıştırma biçimleri bu yapıya örnektir. Bu yüzden verinin nasıl yapılandırıldığı, yani veri tipi önemlidir.

Sunudaki slayt, temsil edilmesi gereken veri türlerini sıralıyordu (ekrandan, 00:55:00):

- Sayılar: işaretli, işaretsiz, tam sayı, kayan nokta, karmaşık, rasyonel, irrasyonel...
- Metin: karakterler, diziler...
- Görüntü: pikseller, renkler, şekiller...
- Ses
- Mantıksal: doğru, yanlış
- Komutlar (instructions)
- Veri tipi: bilgisayar içindeki gösterim ve işlemler.

## 12. Sayı Sistemleri

Aradan sonra hoca, artık bellek gözlerinde olduğumuzu ve bu gözlere ikili sayılar (1010 gibi) koyabildiğimizi söyledi. Bu sayıların nasıl organize edildiği çok önemlidir. Birincisi word genişliğidir: 8 bitle en fazla 256 farklı değer, 16 bitle 65 536 değer, 32 bitle çok daha fazla değer ifade edilebilir.

Biz onlu (decimal) sistemle düşünürüz, bilgisayar ise ikili (binary) sistemle çalışır. Bu yüzden aralarındaki dönüşümleri bilmek gerekir. Hoca, önerdiği Türkçe lojik devre tasarımı kitabının sayı sistemleri ve kodlama bölümünün (hata kodları, Unicode, Türkçe karakter kodları dahil, lojik devre temellerine kadar olan kısım) ayrıntılı okunmasını önerdi.

Sunudaki genel tanım (ekrandan, 01:00:00): pozitif tabanlı, konumsal bir sayı sisteminde $r$ tabanlı bir sayı bir rakam dizisiyle gösterilir:

$$A_{n-1}A_{n-2}\cdots A_1A_0\,.\,A_{-1}A_{-2}\cdots A_{-m+1}A_{-m}, \qquad 0 \leq A_i < r$$

Nokta, taban noktasıdır (radix point). Bu dizi bir kuvvet serisini temsil eder:

$$(\text{Sayı})_r = \left(\sum_{i=0}^{n-1} A_i \cdot r^i\right) + \left(\sum_{j=-m}^{-1} A_j \cdot r^j\right)$$

İlk toplam tam sayı kısmı, ikincisi kesir kısmıdır.

### 12.1 Basamak değerleri, LSB ve MSB

Onlu sistemde birler, onlar, yüzler basamağı aslında $10^0$, $10^1$, $10^2$ basamaklarıdır. İkili sistemde de basamaklar $2^0$ (birler), $2^1$ (ikiler), $2^2$ (dörtler), $2^3$ (sekizler) diye gider. Basamak değeri en düşük olan bite en anlamsız bit (least significant bit, LSB), en yüksek olana en anlamlı bit (most significant bit, MSB) denir.

### 12.2 Onludan ikiliğe dönüşüm

Hoca $21_{10}$'u ikiliğe çevirdi. Sayı sürekli 2'ye bölünür ve kalanlar not edilir:

- $21 / 2$: bölüm 10, kalan 1
- $10 / 2$: bölüm 5, kalan 0
- $5 / 2$: bölüm 2, kalan 1
- $2 / 2$: bölüm 1, kalan 0
- $1 / 2$: bölüm 0, kalan 1

Kalanlar son bölmeden ilk bölmeye doğru (MSB'den LSB'ye) yazılır: $21_{10} = 10101_2$.

Ters yönde, basamak ağırlıkları toplanır: $1\cdot 2^4 + 0\cdot 2^3 + 1\cdot 2^2 + 0\cdot 2^1 + 1\cdot 2^0 = 16 + 4 + 1 = 21$.

Hoca ikinci yöntemi $39_{10}$ ile gösterdi: basamak ağırlıkları 1, 2, 4, 8, 16, 32 yazılır. 39'un içinde bir tane 32 vardır; geriye 7 kalır. 16 ve 8 eklenemez (aşar). 4 eklenir (36), 2 eklenir (38), 1 eklenir (39). Sonuç $39_{10} = 100111_2$.

## 13. Bire ve İkiye Tümleme

İkili sayılarla aritmetik yaparken iki temel kavram vardır: bire tümleme (one's complement) ve ikiye tümleme (two's complement).

- **Bire tümleyen:** Bütün bitler terslenir. $101101 \rightarrow 010010$.
- **İkiye tümleyen:** Bire tümleyene 1 eklenir. $010010 + 1 = 010011$.

Hoca daha kolay bir yol da gösterdi: orijinal sayıda sağdan başlayarak ilk 1 görülen yere kadar gidilir, bu bitler (ilk 1 dahil) aynen yazılır, geri kalan bitlerin bire tümleyeni alınır. $101101$'de en sağdaki bit zaten 1'dir; o aynen yazılır, kalan $10110$ terslenerek $01001$ olur. Sonuç yine $010011$'dir.

<!-- BELİRSİZ: Altyazıda ikiye tümleyen sonucu "1, 1, 0, 0, 1, 0" diye geçiyor; hocanın anlattığı adımlar ve python kontrolü 010011 sonucunu veriyor. Bu bölüme ait kare yok. -->

## 14. Sekizlik ve Onaltılık Sistemler

### 14.1 Sekizlik (octal) sistem

Onlu sistemde 10 rakam (0–9), ikili sistemde 2 rakam (0, 1) vardır. Sekizlik sistemde 8 rakam vardır: 0'dan 7'ye. Sıfır da dahil olduğu için en büyük rakam tabandan bir eksiktir. En büyük rakam olan 7, 3 bitle ifade edilir. Bu yüzden ikili sayı sağdan üçer bitlik gruplara ayrılır:

$$10101_2 = 010\ 101 \rightarrow 2\ 5 \rightarrow 25_8$$

### 14.2 Onaltılık (hexadecimal) sistem

Onaltılık sistemde 16 rakam gerekir. 0–9 yetmez; ek olarak A, B, C, D, E, F kullanılır. En büyük rakam F, 15'e karşılık gelir. 16 değer 4 bitle ifade edildiği için ikili sayı dörder bitlik gruplara ayrılır:

$$0001\ 0101_2 \rightarrow 1\ 5 \rightarrow 15_{16}$$

Bu $15_{16}$, $15\text{hex}$ ya da $15\text{h}$ biçiminde de yazılabilir.

> **Hocanın vurgusu:** Bellek gözündeki 8 bitlik dizi ($0001\,0101$) hiç değişmez. Onu onluk okursak 21, onaltılık okursak 15h olur. Değişen yalnız gösterimdir.

Sunudan bir örnek daha: $53FA_{16}$ ikiliğe çevrilsin. Her rakam (harf olsa bile) 4 bittir:

- $5 \rightarrow 0101$
- $3 \rightarrow 0011$
- $F\ (15) \rightarrow 1111$
- $A\ (10) \rightarrow 1010$

Sonuç: $53FA_{16} = 0101\ 0011\ 1111\ 1010_2$. Hoca, 16 bitlik bir word'ü onaltılık gösterimle okumanın uzun bit dizisini okumaktan çok daha kolay olduğunu belirtti.

## 15. BCD ve Gereken Bit Sayısı

Başka bir gösterim ikili kodlanmış onlu sayıdır (Binary Coded Decimal, BCD). Burada her ondalık rakam ayrı ayrı ikili olarak kodlanır. 0'dan 9'a 10 rakam, yani 10 farklı durum vardır. Bunu ifade etmek için gereken bit sayısı:

$$\lceil \log_2 10 \rceil = 4$$

$\lceil \cdot \rceil$ tavan (ceiling) fonksiyonudur, en yakın üst tam sayıyı verir. $\log_2 10$, 3 ile 4 arasında olduğundan sonuç 4'tür. Aynı mantıkla 285 farklı durum için $\log_2 285$, 8 ($2^8 = 256$) ile 9 ($2^9 = 512$) arasındadır; 9 bit gerekir.

BCD kodları: 0 → 0000, 1 → 0001, ..., 9 → 1001 (8 + 1). Örneğin $21_{10}$'un BCD gösterimi:

$$21_{10} \rightarrow 0010\ 0001_{BCD}$$

İlk 4 bit 2'yi, ikinci 4 bit 1'i gösterir.

## 16. Bilgisayarda Tam Sayıların Gösterimi

Hoca sayıların bilgisayarda gösterimini ikiye ayırdı:

- **Tam sayılar:** işaretsiz (unsigned) ve işaretli (signed).
- **Kesirli sayılar:** sabit noktalı (fixed point) ve kayan noktalı (floating point).

Bunlar, bellek gözündeki word uzunluğunda yapılabilecek işlemleri tanımlamak için kullanılan yapılardır.

### 16.1 İşaretsiz sayılar

$n$ bitlik işaretsiz bir sayının aralığı $0 \ldots 2^n - 1$'dir. 8 bitte $2^8 = 256$ değer vardır; sıfır da kullanıldığı için üst sınır 255'tir. 16 bitte aralık $0 \ldots 65\,535$'tir. İşaretsiz gösterimde negatif sayı yoktur.

### 16.2 İşaret biti ve çift sıfır sorunu

İşaretli sayı kullanmak için MSB feda edilir: 0 pozitif, 1 negatif demektir. 8 bitten geriye 7 bit büyüklük kalır. Hoca aralığın $-128 \ldots +127$ olacağını ve toplam 256 değer gösterileceğini söyledi, ama bu basit yorumda bir israf olduğunu gösterdi: $1000\,0000$ ve $0000\,0000$ dizileri sırasıyla $-0$ ve $+0$ olur. Aynı değeri, sıfırı, iki farklı dizi gösterir. Bu ciddi bir sorundur ya da buna göre ek kontrol koymak gerekir.

> **Ek bilgi (derste anlatılmadı):** İşaret biti + 7 bit büyüklük gösteriminde (signed magnitude) aralık aslında $-127 \ldots +127$'dir; iki sıfır yüzünden 255 farklı değer kalır. $-128 \ldots +127$ aralığı ikiye tümleyen gösterimine aittir.

### 16.3 İkiye tümleyen gösterimi

Çözüm ikiye tümleyen mantığıdır: her bit dizisi farklı bir değeri göstermelidir. Hoca sayıları bir çember üzerinde gösterdi. $0000\,0000$ sıfırdır. Bir artırınca $0000\,0001$, ... diye ilerlenir ve $0111\,1111 = +127$'ye gelinir. 0 ile başlayan diziler pozitiftir. Bir sonraki dizi $1000\,0000$'dır. Bu basit yorumda $-0$ olurdu; ikiye tümleyende 1 ile başlayan sayının ikiye tümleyeni alınır:

- $1000\,0000$'ın bire tümleyeni $0111\,1111$, buna 1 eklenince $1000\,0000$. Büyüklük 128, işaret eksi: $-128$. Kısa yolla: sağdan ilk 1'e kadar gidilir, o 1 en soldaki bittir, sayı aynen kalır; değeri 128, işaret eksi.
- $1111\,1111$: sağdan ilk 1 hemen en sağdadır; o aynen yazılır, gerisi terslenir: $0000\,0001$. Büyüklük 1, işaret eksi: $-1$.

Böylece israf kalkar: $0000\,0000$ sıfıra, $1000\,0000$ ise $-128$'e karşılık gelir; 256 farklı dizinin her biri farklı bir değeri gösterir. Sunudaki tablo aynı şeyi 5 bit için gösteriyordu ($-1 \rightarrow 11111$, $-16 \rightarrow 10000$).

## 17. Sabit Noktalı Gösterim

Onlu sistemde virgülden sonra basamak sistemi değişir. 33,7'de 7, $10^{-1}$ basamağındadır; yani 7 onda bir ile çarpılır. Bir rakam daha eklenirse o $10^{-2}$ (yüzde birler) basamağında olur. Sabit noktalı gösterimde aynı mantıkla word içinde belli bir yer nokta kabul edilir. Nokta sağa konursa kesir için az basamak kalır; sola alınırsa kesir basamakları artar ama tam sayı kısmı daralır.

Sunudaki örnek 11 bitlik bir sayıydı ve noktanın sağında 3 bit vardı. Tam sayı kısmında 16 + 8 + 1 = 25, kesir kısmında $2^{-1} = 0{,}5$ ve $2^{-2} = 0{,}25$ vardı:

$$11001.110_2 = 16 + 8 + 1 + 0{,}5 + 0{,}25 = 25{,}75$$

Hoca sunudaki basamak ağırlıklarının bir yerde yanlış yazıldığını, $2^3, 2^2, 2^1$ diye gitmesi gerektiğini belirtti. 3 kesir bitiyle gösterilebilecek en büyük kesir $0{,}5 + 0{,}25 + 0{,}125 = 0{,}875$'tir. Bu kısıt istenen bir durum değildir: virgülden sonraki her değer gösterilemez.

## 18. Kayan Noktalı Gösterim (IEEE 754)

Bu kısıtı aşmak için IEEE tarafından 32 ve 64 bit için standartlar tanımlanmıştır. 32 bitlik yapı:

- **1 işaret biti (sign):** 0 ise pozitif, 1 ise negatif. Değer hesaplanırken $(-1)^s$ çarpanı olarak girer.
- **8 bit yanlı üs (biased exponent):** Saklanan değerden 127 çıkarılarak gerçek üs bulunur.
- **23 bit kesir (fraction, mantis).**

Değer: $(-1)^s \times 1.f \times 2^{e - 127}$.

Hoca yanlı üs alanına 127 yazılınca $2^0$ elde edildiğini, alanın 254'e kadar çıkabildiğini anlattı.

> **Ders sonrası not:** Hoca üs alanına 0 yazılınca $2^{-127}$ elde edildiğini söyledi. IEEE 754'te üs alanının tamamen 0 olduğu durum büyük olasılıkla sıfır ve normalize olmayan sayılar için, tamamen 1 olduğu durum (255) sonsuz ve NaN için ayrılmıştır. Normalize sayılarda üs alanı 1–254, gerçek üs $-126 \ldots +127$'dir.

### 18.1 Örnek: 25,75

Önceki örnekteki $25{,}75$ sayısı 32 bitlik kayan noktalı biçimde yazılsın.

1. **İkili yaz:** $25{,}75 = 11001.11_2$.
2. **Normalize et:** Nokta, solunda tek bir 1 kalana kadar sola kaydırılır. 4 basamak kaydırıldı: $11001.11 = 1.100111 \times 2^4$.
3. **İşaret:** Sayı pozitif, işaret biti 0.
4. **Üs:** Gerçek üs 4 olmalı. Alandan 127 çıkarılacağı için alana $127 + 4 = 131$ yazılır: $131 = 1000\,0011_2$.
5. **Kesir:** Normalize sayıda noktanın solundaki 1 her zaman bulunduğu için saklanmaz. Noktanın sağındaki kısım yazılır ve 23 bite sıfırla tamamlanır: $1001\,1100\,0000\ldots0$.
6. **Geri okuma:** Kesrin başına 1 eklenir ($1.100111$) ve $2^4$ ile çarpılır: $11001.11 = 25{,}75$.

Tam 32 bit (ara adım eklendi, python ile doğrulandı): $0\ 10000011\ 10011100000000000000000 = 41CE0000_{16}$.

<!-- BELİRSİZ: Bu bölüme ait kare yok; altyazıda mantis bitleri "1 0 0 1 1 1 0" ve "1 0 0 1 1 1 1 1 1 0" gibi tutarsız okunuyor. Kesir, 11001.11 sayısından hesaplanarak yazıldı. -->

Hoca, mantis kısmıyla virgülden sonraki değerlerin çok daha rahat gösterilebildiğini söyledi.

### 18.2 64 bitlik gösterim

64 bitlik sürümde üs için 11 bit, kesir için 52 bit ayrılır. Daha geniş bir aralık ve daha yüksek duyarlık elde edilir. Yanlı üs bulunurken 1023'lük bir kaydırma (offset) kullanılır.

## 19. Kodlama, Hata Sezme ve ASCII

Hoca kitap olarak derste önerdiği Türkçe "Lojik Devre Tasarımı" kitabını (farklı baskıları aynı kitaptır) ve Mano'nun "Digital Design" kitabını gösterdi.

### 19.1 Kodlama

Kodlama, sonlu elemanlı bir kümenin her elemanına bir kod verilmesidir. Örneğin Türk alfabesinde 29 harf vardır. Büyük harflere 1'den 29'a, küçük harflere 30'dan 58'e kadar birer sayı atanabilir. Böylece harfler kodlanmış olur. Bir bellek gözüne "Lojik" yazmak için önce L harfinin bir kodu olmalıdır; büyük-küçük harf ayrımı önemliyse bu da kodlamaya yansır.

Sayısal kodlamada BCD de bir kodlama türüdür: 0 rakamı 0000 ile, 9 rakamı 1001 ile kodlanmıştır. Hoca kitaptan şu kodlara bakılmasını önerdi: BCD sayılar üzerinde işlemler, 3 fazlalık kodu, Aiken kodu, bitişik kodlar ve Gray kodu.

<!-- BELİRSİZ: Altyazıda "ICAN kodu" geçiyor; büyük olasılıkla Aiken kodu. -->

### 19.2 Hata sezme ve düzeltme

Hata sezme ve düzeltme, sayısal sistemlerin analog sistemlere göre bir avantajıdır. En basit yöntem eşlik (parity) bitidir. Bir sayının (ör. 1011 0101) yanına bir eşlik biti konur ve bu bite sayıdaki 1'lerin sayısının tek mi çift mi olduğu yazılır (ör. 1'ler çiftse 0, tekse 1). Sayıda bir bit bozulursa ("mutasyon") eşlik tutmaz ve hata sezilir. Bu en ilkel yoldur: eşlik bitinin kendisi bozulursa yapılacak bir şey kalmaz. Birden fazla eşlik biti eklenip farklı bölgeler tekrar tekrar denetlenebilir. Daha gelişmiş yöntemler LRC (boyuna fazlalık sınaması), CRC (çevrimli fazlalık sınaması) ve Hamming kodlamasıdır.

> **Ders sonrası not:** Hoca LRC'yi "length random coding" diye açtı. LRC büyük olasılıkla "Longitudinal Redundancy Check", yani boyuna fazlalık sınamasıdır.

### 19.3 ASCII

Bellek gözlerinde sayı yerine harf de saklanabilir; bunun için harflerin kodlanması gerekir. ASCII böyle bir koddur. Hoca tablodan birkaç satır okudu (ondalık, onaltılık, karakter):

| Ondalık | Onaltılık | Karakter |
|---|---|---|
| 0 | 00 | NUL (sıfır rakamı değil) |
| 38 | 26 | & |
| 46 | 2E | . (nokta) |
| 65 | 41 | A |
| 97 | 61 | a |

65'in onaltılık karşılığı 41'dir: $0100\,0001_2$, yani $64 + 1 = 65$, büyük A harfi. Onaltılık gösterimde iki basamak olması, kodların 8 bite göre ayarlandığını gösterir.

<!-- BELİRSİZ: Bu tabloya ait kare yok. Altyazıda 46 için "2", 97 için "67" geçiyor; değerler standart ASCII tablosuna göre python ile doğrulanarak yazıldı. -->

Hoca, daha geniş karakter setleri için genişletilmiş tablolar ve Unicode geliştirildiğini anlattı: dünyada farklı alfabeler vardır ve 8 bitlik ASCII yetmez.

> **Ek bilgi (derste anlatılmadı):** Standart ASCII aslında 7 bitliktir (0–127); 8 bitlik sürümler "genişletilmiş ASCII" diye anılır. Unicode ise karakterlere çok daha geniş bir kod alanında numara verir ve UTF-8, UTF-16 gibi kodlamalarla saklanır.

> **Hocanın vurgusu:** Sayı sistemleri ve kodlama bölümleri herhangi bir kitaptan okunmalı; dönüşüm, ikili toplama ve çıkarma örnekleri üzerinde mutlaka kalem oynatılmalı.

## Örnek Sorular

1. (derste sözlü, 00:15:41) Aynı birim zaman içine çizilen iki sinüzoidalden biri az, diğeri çok sayıda çevrim yapıyor. Hangisinin frekansı yüksektir?

   > **Çözüm:** Birim zamanda daha çok çevrim yapan (ikinci) işaretin frekansı yüksektir; periyodu ise kısadır. Frekans ile periyot ters orantılıdır.

2. (ekrandan, 00:30:00) En yüksek frekanslı bileşenin bir çevrimi yalnız tepe noktalarından örneklenirse $T_{max}$ ile $T_s$ arasındaki ilişki nedir?

   > **Çözüm:** $T_{max} = 2T_s$, yani $f_s = 2f_{max}$. Bu, alınabilecek en büyük $T_s$'dir.

3. (ekrandan, 00:30:00) Aynı çevrimde tepelere ek olarak sıfır geçişleri de örneklenirse ilişki ne olur?

   > **Çözüm:** $T_{max} = 4T_s$, yani $f_s = 4f_{max}$.

4. (ekrandan, 00:35:00) İnsan sesinin en yüksek frekansı 4 kHz ise mikrofonun örnekleme frekansı en az kaç olmalıdır? Örnekleme periyodu nedir?

   > **Çözüm:** $f_s \geq 2 \times 4 = 8$ kHz. $T_s = 1/8000\ \text{s} = 125\ \mu s$.

5. (derste sözlü, 00:33:12) 8 kHz yerine 16 kHz ile örneklersek sesi daha mı iyi duyarız, daha mı kötü?

   > **Çözüm:** Daha iyi; aradaki örnekler de alınır. $T_s = 1/16000\ \text{s} = 62{,}5\ \mu s$ (ekrandan, 00:35:00).

6. (derste sözlü, 00:39:20) Zamanda ayrıklaştırılmış işaret doğrudan bellek bloklarına yazılabilir mi?

   > **Çözüm:** Hayır. Genlik hâlâ süreklidir; önce nicemleme, sonra kodlama yapılmalıdır.

7. (derste sözlü, 00:54:16) Bellek gözlerinde yalnız örneklenmiş genlik değerleri (ör. 16 bitlik ikili sayılar) verilse işaret yeniden oluşturulabilir mi?

   > **Çözüm:** Yalnız genliklerle oluşturulamaz. Örnekleme periyodu ($T_s$ ya da $f_s$) ve sayısal değerlerin hangi gerilimlere karşılık geldiği de gerekir; bunlar dosya başlığına (header) yazılır.

8. (derste sözlü, 01:20:39) $39_{10}$ sayısını ikiliğe çevirin.

   > **Çözüm:** $39 = 32 + 4 + 2 + 1 = 100111_2$.

9. (derste sözlü, 01:29:45) $53FA_{16}$ sayısını ikilik tabanda yazın.

   > **Çözüm:** $0101\ 0011\ 1111\ 1010_2$.

10. (derste sözlü, 01:32:12) 285 farklı durumu ifade etmek için kaç bit gerekir?

    > **Çözüm:** $\lceil \log_2 285 \rceil = 9$ bit ($256 < 285 \leq 512$).

11. (derste sözlü, 01:42:57) 8 bitlik ikiye tümleyen gösteriminde $1111\,1111$ dizisinin değeri nedir?

    > **Çözüm:** Sağdan ilk 1 aynen yazılır, gerisi terslenir: $0000\,0001$. Büyüklük 1, işaret eksi: $-1$.

12. (derste sözlü, 01:50:05) $25{,}75$ sayısını 32 bitlik IEEE 754 biçiminde ifade edin.

    > **Çözüm:** $25{,}75 = 11001.11_2 = 1.100111 \times 2^4$. İşaret 0, üs $127 + 4 = 131 = 10000011_2$, kesir $10011100\ldots0$. Tam gösterim $41CE0000_{16}$ (python ile doğrulandı).

## Dersin Toparlaması

Bu derste analog bir işaretin bilgisayarda saklanabilecek ikili veriye dönüşme yolu baştan sona izlendi. Önce zaman ekseni örneklendi. Örnekleme periyodunun seçimi Fourier analizine dayandı: her gerçek işaretin bir en yüksek frekansı vardır ve Nyquist kriterine göre $f_s \geq 2f_{max}$ olmalıdır. Sonra genlik ekseni nicemlendi. Nicemleme aralığı word genişliğine bağlıdır: $n$ bit $2^n$ seviye verir ve her ek bit hatayı azaltır. En sonunda değerler kodlanarak bellek gözlerine yazıldı. Saklanan verinin yeniden kullanılabilmesi için örnekleme frekansı ve ölçek gibi bilgilerin bir başlıkta tutulması gerektiği görüldü.

İkinci bölümde bellek gözlerindeki bit dizilerinin nasıl okunduğu işlendi: onlu, ikili, sekizlik ve onaltılık sistemler ve aralarındaki dönüşümler; bire ve ikiye tümleme; BCD; işaretsiz ve ikiye tümleyen gösterimi; sabit noktalı ve IEEE 754 kayan noktalı gösterim; kodlama, eşlik biti ile hata sezme ve ASCII. Hoca, bundan sonraki derslerde lojik devre temellerine, yani doğruluk tablolarına, lojik kapılara ve kapı dönüşümlerine geçileceğini söyledi. Burada görülen ikili gösterim bu kapıların işleyeceği verinin temelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
