# Ders 1 Genişletilmiş Notu: İşaretler, İletim Bozulmaları, Kanal Kapasitesi ve Kodlama Teknikleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Çerçevesi: Fiziksel Katmanda İletişim
- 2. Analog ve Sayısal İşaretler
- 3. Analog İşaretin Özellikleri
- 4. Sayısal İşaretin Özellikleri
- 5. İletişimi Olumsuz Etkileyen Unsurlar
- 6. Veri Taşıma Kapasitesi: Nyquist ve Shannon–Hartley
- 7. İşaretlerin Kodlanması: Dört Dönüşüm
- 8. Sayısal–Sayısal Kodlama
- 9. Örneksel–Sayısal Kodlama: PAM ve PCM
- 10. Sayısal–Örneksel Kodlama: ASK, FSK, PSK, QAM
- 11. Örneksel–Örneksel Kodlama: AM, FM, PM
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Çerçevesi: Fiziksel Katmanda İletişim

Ders uzaktan (çevrim içi) yapıldı; hoca slaytlarını paylaşarak anlattı. Slaytlarda dersin üçüncü haftası olduğu yazıyordu (ekrandan, 00:15:00). Konu işaretlerdi: işaretleri nasıl kullandığımız, ne işe yaradıkları, türleri ve aralarındaki dönüşümler.

Hoca önceki derste konuşulan OSI referans modelini hatırlattı ve hâlâ fiziksel katmanda olduğumuzu söyledi. Amaç iki bilgisayar sistemi arasında iletişim kurmaktır. Sınıfta yüz yüze konuşurken bilgi ses ve görüntüyle bir ortam üzerinden aktarılır. Bilgisayarlar arası haberleşmede de benzer bir yapı vardır, yalnız ses ve görüntü yerine elektromanyetik işaretler kullanılır.

## 2. Analog ve Sayısal İşaretler

Elektromanyetik işaretler iki türdür: sürekli (continuous) işaretler ve ayrık (discrete) işaretler. Sürekli işaretlere analog (örneksel), ayrık işaretlere sayısal (digital) denir (ekrandan, 00:15:00).

Analog işaretin temel özelliği devamlılıktır. Grafiği ne kadar büyütürseniz büyütün hiçbir yerinde kopukluk görmezsiniz. Hoca bunu boy ve kilo ile anlattı: boyunuz 1,79 olabilir, 1,783 de olabilir; değerler arasında boşluk yoktur. Sayısal işaret ise sayılabilir değerler alır: sınıfta 30 ya da 31 öğrenci olur, ama 30,5 öğrenci olmaz.

İşaret analog da olsa sayısal da olsa ikinci bir ayrım periyodikliktir: işaret kendini tekrar ediyor mu? Periyodik işarette belirli bir bölüm (bir periyot) sürekli tekrarlanır. Periyodik olmayan işarette ise işaretin şekli farklı anlarda değişir.

## 3. Analog İşaretin Özellikleri

### 3.1 Basit ve karmaşık analog işaretler

Periyodik bir analog işaret "basit" işarettir, çünkü bir sinüs dalgası olarak yazılabilir. Fazı ve frekansı verilip önüne bir katsayı konarak işaret kolayca büyütülür ya da kaydırılır. Slayttaki ifade (ekrandan, 00:20:00):

$$f(t) = A\sin(2\pi f t + \phi)$$

Her işaret bu kadar basit değildir. Periyodik olmayan ya da karmaşık bir işaret tek bir sinüsle yazılamaz. Burada Fourier dönüşümü devreye girer: elimizdeki karmaşık işareti, daha basit bileşenlerin üst üste bindirilmesiyle yeniden oluşturmaya çalışırız. Fourier yaklaşımında teoride sonsuz sayıda basit işaret birleştirilir. Slayttaki karmaşık işaret örneği (ekrandan, 00:20:00):

$$f(t) = \sum_{n=1,3,5,\dots}^{\infty} \frac{1}{n}\sin(2\pi n f t)$$

> **Ek bilgi (derste anlatılmadı):** Yalnız tek harmoniklerin $1/n$ katsayısıyla toplandığı bu seri, büyük olasılıkla kare dalganın Fourier serisidir (tam kare dalga için önüne $4/\pi$ katsayısı gelir). Bileşen sayısı arttıkça toplam, kare dalgaya daha çok benzer.

### 3.2 Genlik, frekans ve faz

Slaytta analog işaretin üç özelliği listelenmişti (ekrandan, 00:20:00):

- Genlik (amplitude, $v$): işaretin yüksekliği. Hoca bunun her zaman tepe noktası olması gerekmediğini, işaretin herhangi bir andaki yüksekliği olarak da düşünülebileceğini söyledi. Genellikle volt (V) ile, bazen amper (A) ya da watt (W) ile ifade edilir.
- Frekans (sıklık, $f$): bir saniyede yapılan dönüş (cycle) sayısı, birimi hertz (Hz). 1 Hz saniyede bir dönüş demektir.
- Faz ($\phi$): işaretin başlangıç noktası; derece (°) ya da radyan ($\pi$) ile verilir.

Slayttaki frekans–zaman tablosu:

| Frekans | Zaman |
|---|---|
| Hz | s (saniye) |
| kHz | ms (milisaniye) |
| MHz | µs (mikrosaniye) |
| GHz | ns (nanosaniye) |
| THz | ps (pikosaniye) |

10 kHz saniyede 10 000 dönüş demektir; "kilo"yu saniye yerine milisaniyeye taşıyarak bunu milisaniyede 10 dönüş diye de okuyabilirsiniz. Her önek bir öncekinin $10^3$ katıdır.

Faz için slaytta iki sinüs vardı: biri 0°'den, öbürü 90°'den ($\pi/2$) başlıyordu. İkisi aynı işarettir; ikincisi yalnız farklı bir noktadan başlatılmıştır, yani fazı kaymıştır.

### 3.3 Özelliklerin bilgi taşımada kullanılması

Bu üç özellik ayrı ayrı değiştirilebilir (ekrandan, 00:25:00: frekans değişimi, genlik değişimi, faz değişimi grafikleri). Bu, modülasyonun ve bilgi aktarımının temelidir.

Frekans değiştirilerek farklı değerler gönderilir. Yalnız iki frekans kullanılırsa biri 0'ı, öbürü 1'i gösterir. Dört frekans kullanılırsa 00, 01, 10, 11 değerlerinden biri tek seferde gönderilir. Aynı mantık genlik için de geçerlidir: dört ayrı genlik seviyesiyle iki bitlik değerler ifade edilir. Fazda 0°, 90°, 180°, 270° kullanılırsa dört faz olur; 45°'lik adımlarla daha fazla faz elde edilir.

Bu değişiklikler teoride sınırsızdır. Pratikte ise seviyeler birbirine yaklaştıkça işaret üzerindeki bozulmanın seviyeleri karıştırma olasılığı artar.

## 4. Sayısal İşaretin Özellikleri

Sayısal işaretler kopuk, ayrık yapıda olduğundan analog işaretin özellikleri onlar için aynen geçerli değildir; özelliklerin yeniden tanımlanması gerekir. Bir işaret seviyesi vardır ama değişkenlik göstermez: genellikle 0 ve 1 için iki seviye kullanılır. Faz gibi bir kavram da yoktur. Bir bitin 1 olarak anlaşılması için işaretin belirli bir süre o seviyede (örneğin 5 V, 3,3 V ya da 1,8 V) durması beklenir.

Bu yüzden sayısal işaret iki büyüklükle tanımlanır:

- Bit hızı (bit rate): bir saniyede aktarılabilen bit sayısı.
- Bit aralığı (bit interval): bir bitin iletilmesi için gereken süre, yani işaretin karşı tarafta bir bit olarak algılanması için o seviyede tutulması gereken süre.

## 5. İletişimi Olumsuz Etkileyen Unsurlar

Slayttaki liste (ekrandan, 00:30:00): bozulma (distortion) başlığı altında zayıflama (attenuation: dB; çözüm güçlendirme; "analog?"), gürültü (noise: boşta bile; ısıl gürültü, yani atomik parçacıkların hareketi; darbe gürültüsü, yani rastgele elektromanyetik işaret), karışma (cross talk), gecikme (delay) ve yayılma (propagation: bir sinüzoidal işaretin iletim hattındaki hızı).

### 5.1 Zayıflama

İşaret kablo üzerinden de gönderilse kablosuz ortamda da gönderilse zayıflar. Kablonun bir direnci vardır; RF haberleşmede de işaret yol aldığı ortamda bir dirençle karşılaşır. Zayıflama, işaret algılanamayacak kadar zayıflayana dek sürer. Hoca, böyle olmasaydı burada üretilen her işaretin dünyanın her yerine gideceğini söyledi.

Çözüm güçlendirmedir. Kablolu iletişimde belirli bir mesafeden sonra iletişimi sürdürmek için işareti alıp daha güçlü biçimde yeniden basan bir cihaz (amplifier) konur. Evde de aynısı yapılır: modemin Wi-Fi yayını evin arka odalarına ulaşmıyorsa, yayının ulaştığı ve arkaya aktarmayı kolaylaştıran bir noktaya (koridorun ortası, bir odanın girişi gibi) bir tekrarlayıcı (repeater) konur. Tekrarlayıcı bir taraftan aldığı RF işaretini güçlendirip öbür tarafa aktarır.

### 5.2 Gürültü ve analogda güçlendirme sorunu

Güçlendirme ilk bakışta iyi bir çözüm gibi görünür, ama işaret iletime başladığı andan itibaren bir ortamda ilerler ve ortamın karakteristiğinden, çevredeki gürültüden etkilenir. Örneğin bir Ethernet kablosu ya da RS-232, RS-485 gibi bir seri hat üzerinden işaret gönderirken evde masa üstünde sorun yaşamazsınız, büyük olasılıkla açık arazide de yaşamazsınız. Ama endüksiyon motorlarının çalıştığı bir fabrikada diğer cihazların işaretleri sizin işaretinize baskı yapar ve işaret bozulur.

Analog işarette güçlendirilen şey hem orijinal işaret hem de üzerine binmiş gürültüdür. Bu yüzden analog işareti doğrudan güçlendirmek iyi sonuç vermez. Sayısal işaret daha temiz olduğundan yeniden üretilmesi (orijinalinin tekrar oluşturulması) daha kolaydır.

> **Hocanın vurgusu:** Zayıflamış analog işareti güçlendirmek her zaman doğru çözüm değildir; gürültü de işaretle birlikte güçlenir.

Hat üzerinde iletim yokken bile bir şeyler olur: çevredeki diğer işaretlerin hareketliliği hatta gürültü olarak yansır. Gürültüden korunmak için yalnız modülasyon teknikleri değil fiziksel önlemler de vardır. Ethernet için Cat5, Cat5e ya da Cat6 kablo kullanılır; bunların içinde burgulu çiftler (twisted pair) vardır. UTP (unshielded twisted pair) ekransızdır. Ekranlı olanında kablonun etrafı alüminyum folyo gibi bir malzemeyle sarılır; daha önemli işler için her çiftin etrafında ayrı, hepsinin etrafında da ortak bir ekran olan sürümler vardır. Hoca günlük kullanımda çoğunlukla UTP görüldüğünü, bunun nedeninin hem maliyet hem de normal ortamda bu korumaya pek gerek olmaması olduğunu söyledi. Kablolama yapıları ileride ayrıntılı konuşulacak.

### 5.3 Karışma (cross talk)

Karışma, seslerin birbirine karışmasına benzer. Boş sınıfta iki kişi rahat konuşur; herkes aynı anda konuşurken bir kişinin cümleleri diğerininkine karışır. Fiziksel örnek olarak Ethernet kablosunda dört çift vardır; ikisi sizden karşı tarafa, ikisi karşı taraftan size veri taşır. Bu çiftler arasında yakın uçta ya da uzak uçta, bir temas ya da yanlış kullanım yüzünden işaret geçişi olabilir. Buna karışma (cross talk) denir.

### 5.4 Gecikme ve yayılma

Bir sinüzoidal işaretin iletim hattındaki yayılma hızı, işaretin frekansına bağlı olarak değişir. İşaret basit olabileceği gibi birden fazla basit işaretten oluşan karmaşık bir işaret de olabilir. Bileşenlerden biri ortamda ilerlemekte zorlanırsa işaret gecikmeli, bozulmuş (distorsiyona uğramış) olarak karşıya ulaşır ve net anlaşılmaz. Bu sorunların çözümleri ilerleyen derslerde yeri geldikçe konuşulacak.

## 6. Veri Taşıma Kapasitesi: Nyquist ve Shannon–Hartley

Bir hat üzerinden ne kadar veri aktarılabileceği ve bant genişliğinin ne kadar kullanılabileceği iki teoremle bulunur.

### 6.1 Nyquist teoremi

Hoca teoremi önce örnekleme biçimiyle verdi: bir işareti yeniden oluşturabilmek için frekansının en az iki katı hızda örnek almak gerekir. 4 kHz'lik bir işareti kesintisiz ve temiz biçimde yeniden oluşturmak için 8 kHz ile örnek alınmalıdır. Nedeni, işaretin o frekans içinde yön değiştirip değiştirmediğini anlayabilmektir. Bu bilgiden yola çıkarak, bant genişliği bilinen bir iletim ortamında veri aktarmak için bant genişliğinin iki katı örnek alınması gerektiği sonucuna varılır.

Slayttaki formül (ekrandan, 00:45:00):

$$\text{data}_{vel} = 2H\log_2 V \quad \text{bit/s}$$

Burada $H$ bant genişliği, $V$ hat üzerinde kullanılabilen ayrık gerilim seviyesi sayısıdır. Slaytta "gürültüyü hesaba katmaz" notu da vardı. Günümüzdeki ikili yapıda iki seviye (0 ve 1) olduğundan $\log_2 2 = 1$ olur ve sonuç $2H$'ye, yani bant genişliğinin iki katına iner.

### 6.2 Gürültü ve Shannon–Hartley teoremi

Nyquist teoremi temiz görünse de gerçek hatlarda bol miktarda gürültü olduğunu ihmal eder. Gürültüyü hesaba katmak için Shannon–Hartley teoremi kullanılır. Bu teorem sinyal/gürültü oranını (Signal to Noise Ratio, SNR) kullanır. Slayttaki tanım (ekrandan, 00:45:00): gönderilen işaretin gücü $S$, ortamdaki gürültünün gücü $N$ olmak üzere

$$SNR = 10\log_{10}\frac{S}{N} \quad \text{dB}$$

Hocanın örnekte kullandığı Shannon–Hartley formülü:

$$C = H\log_2\left(1 + \frac{S}{N}\right)$$

<!-- BELİRSİZ: Shannon–Hartley formülünün yazılı olduğu slaytın karesi yok; formül hocanın örnekteki işlemlerinden (S/N'ye 1 eklenip logaritması alınıp H ile çarpılması) kuruldu. -->

Hesap sırası şöyledir: önce Shannon–Hartley ile olası en yüksek veri aktarım hızı bulunur, sonra bu hız Nyquist formülüne konarak gereken seviye sayısı bulunur.

> **Hocanın vurgusu:** SNR değeri biliniyorsa önce Shannon ile hız bulunur, sonra Nyquist'e geçilir.

### 6.3 Örnek: 3–4 kHz kanal, 24 dB SNR

Soru: 3 kHz ile 4 kHz arasındaki bir iletim kanalında SNR 24 dB'dir. Elde edilebilecek en yüksek hız ve iletimde kullanılabilecek ayrık seviye sayısı nedir? (derste sözlü, 00:45:39)

- Bant genişliği: $H = 4000 - 3000 = 1000$ Hz.
- SNR'den $S/N$: $24 = 10\log_{10}(S/N)$ ⇒ $S/N = 10^{2{,}4} \approx 251$.
- Shannon: $C = 1000 \cdot \log_2(1 + 251) = 1000 \cdot \log_2 252 \approx 7977$ bit/s; hoca bunu yaklaşık 8000 bit/s olarak aldı.
- Nyquist: $8000 = 2 \cdot 1000 \cdot \log_2 V$ ⇒ $\log_2 V = 4$ ⇒ $V = 2^4 = 16$.

Sonuç: en yüksek hız yaklaşık 8000 bit/s, ayrık seviye sayısı 16'dır. Sayılar python ile kontrol edildi: $S/N = 251{,}19$, $C \approx 7978$ bit/s.

> **Ders sonrası not:** Yuvarlamadan hesaplanırsa $\log_2 V = 7978/2000 \approx 3{,}99$ ve $V \approx 15{,}9$ çıkar; seviye sayısı tam sayı olmak zorunda olduğundan hocanın yuvarlaması 16 sonucunu verir.

## 7. İşaretlerin Kodlanması: Dört Dönüşüm

Günlük hayatta ve veri aktarımında işaretleri birinden diğerine çevirmek gerekir. Slayttaki dört dönüşüm (ekrandan, 01:00:00):

| Dönüşüm | Örnek |
|---|---|
| Sayısal – sayısal | Bilgisayar – yazıcı |
| Örneksel – sayısal | Mikrofon – bilgisayar |
| Sayısal – örneksel | Bilgisayar – iletişim hatları |
| Örneksel – örneksel | Radyo – radyo sinyal hatları |

Bilgisayar ile çevre birimleri arasında veri iki tarafta da sayısaldır. Konuşma kaydedilirken ses işareti örnekseldir ama sayısal olarak saklanır. Radyoda zaten örneksel olan ses işareti, yine örneksel olan bir radyo işaretine çevrilir.

## 8. Sayısal–Sayısal Kodlama

Non-return to zero, return to zero, bifaz, Manchester, Differential Manchester, HDB3 gibi pek çok teknik vardır. En rahat gruplama, kullanılan gerilim seviyesine göredir:

- Unipolar: tek bir gerilim seviyesi var; diğer durumda hat boş (işaret verilmiyor).
- Polar: biri pozitif biri negatif iki gerilim seviyesi.
- Bipolar: pozitif, negatif ve sıfır.

### 8.1 Unipolar kodlama

1 için bir gerilim seviyesi uygulanır, 0 için hat boş bırakılır (ekrandan, 01:05:00: `1 0 1 1 0 1` dizisi). Slaytta "2 temel sorun" yazıyordu.

Birinci sorun DC bileşendir. Hatta tek bir 1 bile gönderilse işaret pozitif olur ve ortalamada pozitif bir DC bileşen oluşur. DC denmesinin nedeni bu bileşenin geçişinin, yani frekansının olmamasıdır (frekansı sıfır). Uzun bir iletim hattında DC bileşen sorun yaratır; bu yüzden bu tür haberleşme mesafe sorunu olarak geri döner.

İkinci sorun eş zamanlamadır (senkronizasyon). `1 0 1 1 0 1` gibi bir dizide geçişler gözle izlenebilir. Ama uzun süre aynı değer (1 ya da 0) gelirse kaç tane bit olduğu yalnız bit aralığından anlaşılabilir. Gönderici ve alıcı birbirinden bağımsız iki saat kullanır. Çalışma frekansları aynı olsa bile hassas bir osilatörde de en az %1 kadar bir yanılma payı vardır. Bit aralığı 100 ms olsun: birinde 100 ms sürerken öbüründe 99 ms, ya da birinde 101 öbüründe 99 ms sürebilir. Yeterince bit geçtikten sonra alıcı fazladan bir 1 ya da 0 görebilir. Bu nedenle unipolar kodlama günümüzde pek kullanılmaz.

<!-- BELİRSİZ: Hoca saat osilatörü için bir frekans değeri andı, altyazıda değer anlaşılmıyor. -->

### 8.2 Polar kodlama: NRZ

DC bileşeni kaldırmak için polar teknikler kullanılır. Slayttaki üç ana tür (ekrandan, 01:15:00): Non Return to Zero (NRZ; altında NRZ-L ve NRZ-I), Return to Zero (RZ) ve bifaz (Biphase; slaytta "en iyi sayısal–sayısal teknik", Manchester).

NRZ-L (level): pozitif gerilim 1'i, negatif gerilim 0'ı gösterir. Aynı `1 0 1 1 0 1` dizisi gönderildiğinde artık sabit bir DC bileşen oluşmaz.

NRZ-I (inverted): bilgi doğrudan seviyeyle değil, geçişlerle ifade edilir. 1 gelince bir geçiş olur, 0 gelince süreklilik (aynı seviye) korunur. Örneğin işaret negatifte iken 1 gelir, pozitife geçer; 0 gelir, aynı kalır; 1 gelir, değişir; bir 1 daha gelir, yine değişir; 0 gelir, aynı kalır (ekrandan, 01:10:00: NRZ-I dalga şekli).

Ardışık 1'ler NRZ-L için sorundur: 1 geldikçe düz bir çizgi görülür. NRZ-I'de ise her 1'de seviye değiştiği için bu sorun yoktur. Ancak çok sayıda 0 arka arkaya geldiğinde ikisinde de düz çizgi görülür: NRZ-L'de 0 negatif seviyede kalır, NRZ-I'de 0 süreklilik demektir. Dolayısıyla kayma riski hâlâ vardır.

### 8.3 Return to Zero (RZ)

RZ'de üç gerilim seviyesi kullanılıyor gibi düşünülebilir. Eş zamanlamayı sağlamak için işaret her bitte değişir; değişim bitin tam orta noktasında olur. 1 için pozitiften başlanır ve bit aralığının ortasında sıfıra inilir; 0 için negatiften başlanır ve ortada sıfıra inilir.

RZ hem eş zamanlamayı sağlar hem DC bileşeni kaldırır. Bedeli şudur: bir biti ifade etmek için bir bit aralığında iki değişim gerekir, bu da daha fazla bant genişliği ister.

### 8.4 Bifaz kodlama: Manchester ve Differential Manchester

Hoca bifazı sayısal–sayısal teknikler arasında günümüzde kullanılanların en iyisi ve en temizi olarak tanıttı. DC bileşeni tamamen kaldırır. İki sürümü vardır.

Manchester: 1 değeri negatiften pozitife bir geçişle, 0 değeri pozitiften negatife bir geçişle ifade edilir; geçiş bitin ortasındadır (ekrandan, 01:15:00: `1 0 1 1 0 1` için Manchester dalga şekli). Ardışık bitler yerleştirildiğinde temiz bir görüntü elde edilir.

Differential Manchester: Hocanın anlatımına göre 0 geldiğinde bir önceki bitin işaret biçimi aynen tekrarlanır, 1 geldiğinde işaretin yönü değiştirilir. Hoca günümüzde Differential Manchester'ın Manchester'a göre daha çok kullanıldığını söyledi.

> **Ders sonrası not:** Differential Manchester'da bitin ortasındaki geçiş her zaman vardır; bit değeri, bit başında ek bir geçiş olup olmamasıyla belirlenir. Yaygın ders kitaplarında büyük olasılıkla bit başında geçiş 0, geçiş olmaması 1 anlamına gelir; bu kural "0'da desen tersine döner, 1'de aynı kalır" demektir ve hocanın sözlü anlatımıyla ters görünür. Kural kaynaktan kaynağa değişebildiği için sınavda kullanılan slayttaki şekle göre çalışmak gerekir.

### 8.5 Bipolar kodlama: AMI

Bipolar kodlamada üç seviye kullanılır. RZ'ye benzer ama aynı değildir: RZ'de 0 için negatiften başlanıp ortada sıfıra dönülürdü; burada 0 doğrudan sıfır gerilimle ifade edilir. Artı ve eksi gerilimler 1'leri sırayla göstermek için kullanılır: ilk 1 pozitifle gösterildiyse ikinci 1 negatifle gösterilir.

Bu tekniklerden biri AMI'dir (Alternate Mark Inversion). DC bileşen kalkar, ardışık 1'lerin yol açabileceği kaymalar da önlenir. Ancak sıfırlar için bir çözüm yoktur: arka arkaya çok sayıda 0 geldiğinde kayma olasılığı aynen sürer.

### 8.6 B8ZS (Bipolar 8 Zero Synchronizing)

B8ZS, arka arkaya gelen çok sayıda sıfırın yarattığı eş zamanlama sorununu çözmek için tasarlanmıştır. Sekiz sıfır arka arkaya görüldüğünde orijinal işaret kasıtlı olarak bozulur. Hoca önce bunun DC bileşeni de önlediğini söyledi, sonra AMI'de zaten DC bileşen olmadığını belirterek kendini düzeltti; amaç eş zamanlamanın kaybolmasını önlemektir.

Sekiz sıfırdan önceki darbe pozitif ya da negatif olabileceğinden iki durum vardır. Slayttaki dönüşümler (ekrandan, 01:20:00; "Corruption" okları kuralı bozan darbeleri gösteriyor):

| Önceki darbe | Orijinal | B8ZS sonrası |
|---|---|---|
| + | `+ 0 0 0 0 0 0 0 0` | `+ 0 0 0 + - 0 - +` |
| − | `- 0 0 0 0 0 0 0 0` | `- 0 0 0 - + 0 + -` |

Pozitifle başlayan durumda önceki darbe sekiz sıfırın arasına bir kez daha eklenir, ardından ters yönde darbeler konur ve artı ile bitirilir. Negatifle başlayan durumda eksiyle başlanıp eksiyle bitirilir; araya bir eksi ve karşılık olarak iki artı konur. Artı ve eksiler dengeli konduğu için yeni bir DC bileşen oluşmaz. Sekiz sıfır da bölünür: bir tarafta üç sıfır, bir tarafta tek sıfır kalır; böylece zaman kaymasına yol açacak düz bir bölge kalmaz.

Hoca slayttaki örnek dizide sekiz sıfırdan önce işaretin negatifte olduğunu, bu yüzden negatif durumun uygulandığını anlattı: negatif korunur, üç sıfır gelir, sonra negatif, pozitif, sıfır, pozitif, negatif. Bozulan bölümden sonra gelen sıfırlar bağımsız sıfırlar olarak devam eder.

> **Ek bilgi (derste anlatılmadı):** Alıcı, kutup sırasının bozulduğu (aynı kutupta iki ardışık darbe) yerleri tanıyarak bu deseni yeniden sekiz sıfıra çevirir. Kuralı bozan bu darbelere "bipolar violation" denir.

### 8.7 HDB3 (High Density Bipolar 3)

HDB3, B8ZS'nin bir çeşidi gibi düşünülebilir. Hocaya göre B8ZS Amerika'da kullanılır; Avrupa'da (ve hocanın söylediğine göre Japonya'da) sıfır dizisinin uzunluğu küçültülür. Dört sıfır arka arkaya geldiğinde, en son gelen darbenin kutbuna ve son dönüşümden beri aktarılan 1'lerin sayısına bağlı olarak bir dönüşüm yapılır. Bu da çok sayıda birleşim ortaya çıkarır: 1'lerin sayısı tekse pozitifle ve negatifle başlayan durumlar için birer desen, çiftse yine birer desen vardır. Hoca bu ayrıntıya çok takılmaya gerek olmadığını söyledi.

<!-- BELİRSİZ: HDB3 desenlerinin gösterildiği slaytın karesi yok; dört desen altyazıdan çıkarılamadı. -->

> **Ek bilgi (derste anlatılmadı):** Yaygın kaynaklarda HDB3'te son değişiklikten beri gelen 1 sayısı tekse dört sıfır `000V`, çiftse `B00V` ile değiştirilir; burada V kuralı bozan darbe, B ise kurala uyan darbedir. Böylece arka arkaya en fazla üç sıfır kalır; adındaki "3" büyük olasılıkla buradan gelir.

## 9. Örneksel–Sayısal Kodlama: PAM ve PCM

### 9.1 PAM (Pulse Amplitude Modulation)

Bir işareti bilgisayarda saklamak için önce örneksel işaretin anlık genlik değerleri elde edilmelidir. Bunun için darbe genlik modülasyonu (PAM) kullanılır (ekrandan, 01:25:00: solda örneksel işaret, sağda aynı işaretin eşit aralıklı darbelerle örneklenmiş hali).

İki koşul vardır:

- Örnekleme frekansı, Nyquist teoremine göre işaretin frekansının en az iki katı olmalıdır. Hoca nedenini şöyle anlattı: bir tepeden ve bir sonraki tepeden birer örnek alırsanız, aradaki işaret sizin için düz bir çizgi de olabilir, bir kez dönen bir işaret de, birkaç kez salınmış bir işaret de. Örnekleme ne kadar sık olursa işaret o kadar düzgün aktarılır. Örneğin 1000–4000 Hz arasında bileşenleri olan bir işarette örnekleme, en yüksek bileşenin iki katı olmalıdır.
- Örnekler eşit aralıklarla alınmalıdır.

### 9.2 PCM (Pulse Code Modulation)

Dışarıdaki örneksel işaret, bir analog–sayısal dönüştürücüyle belirli bir frekansta ve aralıkta okunur. Sonra darbe kod modülasyonuyla (PCM) her darbe değerinin hangi sayısal değere karşılık geldiğine karar verilir. Basit durumda 8 bit kullanılır: 7 bit değerin büyüklüğünü, 8. bit (en anlamlı bit) işareti, yani değerin pozitif mi negatif mi olduğunu gösterir.

Örneksel bir işareti sayısal ağ üzerinden aktarmak için önce örnekleyerek değerler bulunur, sonra PCM ile sayısala çevrilir. Artık elde ikili değerler vardır (örneğin bir değerin 40 küsur, diğerinin 50 küsur ve pozitif olduğu bilinir) ve bunlar sayısal olarak saklanır.

## 10. Sayısal–Örneksel Kodlama: ASK, FSK, PSK, QAM

### 10.1 Taşıyıcı işaret

Günümüzde fiber olsa da telefon hatları, özellikle ADSL, hâlâ kullanılır. Ses iletimi için kurulmuş, bakır kablolu örneksel bir telefon ağı vardır; evdeki sayısal bilginin bu hat üzerinden aktarılabilmesi için örneksel hale getirilmesi gerekir. Bunun için örneksel işaretin özelliklerinden (genlik, frekans, faz) yararlanılır. Bu üç özelliğe ek olarak bunların birleştirildiği teknikler de vardır, yani dört yöntem söz konusudur.

Gönderici yüksek frekanslı (yüksek sıklıkta) bir işaret üretir; alıcı kendini bu işaretin frekansına ayarlar. Veri gönderilmek istendiğinde bu işaretin özellikleriyle oynanır. Aradaki bu işarete taşıyıcı işaret (carrier signal) denir.

### 10.2 ASK, FSK, PSK

- ASK (Amplitude Shift Keying): taşıyıcının genliğiyle oynanır. Her genlik seviyesi bir semboldür; iki genlik seviyesi varsa biri 0'ı, öbürü 1'i gösterir (ekrandan, 01:30:00: her aralıkta "1 Bit" ve "1 Baud" yazan ASK dalga şekli).
- FSK (Frequency Shift Keying): iki farklı frekans kullanılır; geniş aralıklı (düşük frekanslı) yapı 0'ı, dar aralıklı (yüksek frekanslı) yapı 1'i gösterir.
- PSK (Phase Shift Keying): işaretin başlangıç noktası değiştirilir. Slayttaki örnekte faz 90° kaydırılmıştı; yalnız iki faz olduğu için 0 ya da 1 ifade edilir, ama daha fazla faz da kullanılabilir. Slaytta PSK'nın ASK'yı etkileyen dış ortam kaynaklı gerilim eklemelerinden ve FSK'daki bant genişliği sorunlarından etkilenmediği yazıyordu (ekrandan, 01:35:00).

### 10.3 Bit hızı ve baud hızı

Slaytlardaki grafiklerde altta "Baud", üstte "Bit" yazıyordu.

- Bit hızı: bir saniyede gönderilen bit sayısı. Saniyede bir bit gönderiliyorsa hız 1 bit/s'dir.
- Baud hızı: bir saniyede gönderilen sinyal (sembol) sayısı, yani işaretin kaç kez yenilendiği.

İki fazlı PSK'da bir baud aralığında tek sinyal gönderilir ve bu sinyal tek bit taşır. Ama 0°, 90°, 180°, 270° olmak üzere dört faz kullanılırsa her sinyal 00, 01, 10 ya da 11'den birini gösterir: bir baudda iki bit gönderilir. Hoca slayttaki dört fazlı PSK grafiğinde bir bit değerinin hatalı yazıldığını da belirtti; her aralık iki bit taşımalıdır.

> **Hocanın vurgusu:** Bit hızı ile baud hızı aynı şey değildir; bu farkı unutmamak gerekir.

ASK'da da daha fazla seviye kullanılabilir, ama seviyeler arasındaki geçişlerde ve aradaki durumlarda ne yapılacağı sorun olur.

### 10.4 QAM (Quadrature Amplitude Modulation)

ASK ile PSK birleştirilirse, yani hem faz hem genlik değiştirilirse, herhangi bir $t$ anında oluşturulabilecek işaretin çeşitliliği artar; böylece bir baudda ifade edilebilen bit sayısı da artar.

8QAM örneğinde 4 faz ve 2 genlik vardır. Slayttaki grafikte her baud aralığı 3 bit taşır: sırasıyla `101`, `100`, `001`, `000`, `010` (ekrandan, 01:40:00). Beş baud ile 15 bit gönderilmiştir; bu süre bir saniye kabul edilirse baud hızı 5, bit hızı 15 olur. Grafikte iki genlik seviyesi ve aralar arasında faz değişimleri görülür. Hoca bu yapının, bir genlik seviyesinde dört, bir üst genlik seviyesinde dört nokta olmak üzere iç içe iki kare gibi (hedef tahtası gibi) göründüğünü söyledi; böylece 8 farklı sembol, yani sembol başına 3 bit elde edilir.

Genel ilişki:

| Teknik | Sembol sayısı | Bit/baud |
|---|---|---|
| ASK, FSK, 2 fazlı PSK | 2 | 1 |
| 4 fazlı PSK, 4QAM | 4 | 2 |
| 8 fazlı PSK (45° adım), 8QAM | 8 | 3 |

Bit hızının her zaman baud hızından büyük ya da ona eşit olması beklenir: baud hızı $n$ ise iki seviyeli tekniklerde bit hızı da $n$'dir. Seviye sayısı 256 gibi değerlere de çıkarılabilir ve günümüzde kullanılır; ancak bunun için gereken teknoloji ve hassasiyet her ortamda bulunmaz.

> **Ek bilgi (derste anlatılmadı):** Genel olarak $M$ farklı sembol kullanılan bir modülasyonda sembol başına $\log_2 M$ bit taşınır ve bit hızı = baud hızı × $\log_2 M$ olur. Bu, Nyquist formülündeki $\log_2 V$ teriminin karşılığıdır.

## 11. Örneksel–Örneksel Kodlama: AM, FM, PM

Son dönüşüm örnekselden örneksele çevirmedir; en bilinen örnek ses işaretinin radyo işaretine çevrilmesidir. Üç yapı vardır:

- Faz modülasyonu (PM): taşıyıcı işaretin fazı, taşınacak işaretin değişen gerilim seviyesine göre değiştirilir.
- Frekans modülasyonu (FM): taşıyıcının frekansı, taşınacak işaretin gerilim değerlerine göre değiştirilir.
- Genlik modülasyonu (AM): taşıyıcı, taşınacak işaretin genliğiyle kiplenir ve yeni bir işaret oluşturulur.

Sayısal iletim konusuna bir sonraki derste geçilecek.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:45:39; formüller ekrandan, 00:45:00): 3 kHz ile 4 kHz arasındaki bir iletim kanalında SNR 24 dB'dir. Elde edilebilecek en yüksek veri hızı ve iletimde kullanılabilecek ayrık seviye sayısı nedir?

> **Çözüm (derste verildi):** $H = 1000$ Hz. $S/N = 10^{24/10} \approx 251$. $C = 1000\log_2(252) \approx 7977 \approx 8000$ bit/s. $8000 = 2\cdot 1000\cdot\log_2 V$ ⇒ $\log_2 V = 4$ ⇒ $V = 16$.

**Soru 2** (ekrandan, 01:20:00): AMI ile kodlanmış bir dizide sekiz sıfırdan önceki darbe negatiftir. B8ZS uygulandıktan sonra bu sekiz sıfır nasıl gönderilir?

> **Çözüm (derste verildi):** `- 0 0 0 0 0 0 0 0` dizisi `- 0 0 0 - + 0 + -` olur. Önceki darbe pozitif olsaydı `+ 0 0 0 + - 0 - +` olurdu.

**Soru 3** (ekrandan, 01:40:00): 8QAM ile gönderilen bir işarette ekrandaki beş baud aralığı sırasıyla `101`, `100`, `001`, `000`, `010` değerlerini taşıyor. Bu süre bir saniye ise baud hızı ve bit hızı nedir?

> **Çözüm (derste verildi):** 8QAM'de $\log_2 8 = 3$ bit/baud vardır. Baud hızı 5, bit hızı $5 \times 3 = 15$ bit/s'dir.

## Dersin Toparlaması

Bu derste fiziksel katmanda bilginin elektromanyetik işaretlerle nasıl taşındığı ele alındı. Analog işaret genlik, frekans ve fazla, sayısal işaret bit hızı ve bit aralığıyla tanımlandı; karmaşık işaretlerin Fourier yaklaşımıyla basit sinüslerin toplamı olarak yazılabildiği görüldü. İletimi bozan zayıflama, gürültü, karışma ve gecikme incelendi; analog işareti güçlendirmenin gürültüyü de büyüttüğü vurgulandı. Nyquist formülü gürültüsüz kanalda seviye sayısına bağlı hızı, Shannon–Hartley ise gürültülü kanalın üst sınırını verir; örnekte önce Shannon, sonra Nyquist kullanıldı.

Dersin ikinci yarısında dört kodlama dönüşümü işlendi. Sayısal–sayısal kodlamada unipolardan NRZ'ye, RZ'ye, Manchester türlerine ve AMI, B8ZS, HDB3 gibi bipolar tekniklere uzanan sıra, DC bileşen ve eş zamanlama sorunlarının adım adım nasıl çözüldüğünü gösterir. Örneksel–sayısal kodlamada PAM ve PCM, sayısal–örneksel kodlamada ASK, FSK, PSK ve QAM ile bit hızı–baud hızı farkı, örneksel–örneksel kodlamada AM, FM ve PM anlatıldı. Bir sonraki derste sayısal iletim konusuna geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
