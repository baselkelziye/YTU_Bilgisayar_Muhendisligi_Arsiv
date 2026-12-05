# Ders 2 Genişletilmiş Notu: Fiziksel Katman: Sinyaller, Bozulmalar, Kanal Kapasitesi ve Kodlama Teknikleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve OSI Katmanları
- 2. Analog ve Dijital Sinyaller
- 3. Analog Sinyalin Parametreleri
- 4. Dijital Sinyaller: Bit Hızı ve Bit Aralığı
- 5. İletişimi Olumsuz Etkileyen Öğeler
- 6. Veri Taşıma Kapasitesi: Nyquist ve Shannon-Hartley
- 7. Sinyal Kodlama Türleri
- 8. Dijital–Dijital Kodlama: Unipolar
- 9. Dijital–Dijital Kodlama: Polar (NRZ, RZ, Biphase)
- 10. Dijital–Dijital Kodlama: Bipolar (AMI, B8ZS, HDB3)
- 11. Analog–Dijital Kodlama: PAM ve PCM
- 12. Dijital–Analog Kodlama: Bit, Baud ve QAM
- 13. Taşıyıcı Sinyal
- 14. Analog–Analog Kodlama
- Örnek Sorular

## 1. Dersin Kapsamı ve OSI Katmanları

Önceki derste OSI referans modelinin yedi katmanı tanıtılmıştı. Bu derste temel olarak ilk dört katman işlenecek: fiziksel katman (physical layer), veri bağı katmanı (data link layer), ağ katmanı (network layer) ve taşıma katmanı (transport layer). Günümüzde uygulama (application), sunum (presentation) ve oturum (session) katmanlarının üçü birden tek bir uygulama katmanında temsil edilir. Bu yüzden ders, uygulama katmanı dışındaki bütün katmanları kapsar. Bu katmanlarda hem yazılımsal hem donanımsal protokoller vardır.

Hoca dersin iki ayrı dersin (veri iletişimi ve ağ teknolojileri) birleştirilmesinden doğduğunu, bu yüzden yoğun olduğunu söyledi. Konuların sırası şöyle planlandı: önce fiziksel katman, sonra büyük ölçüde veri bağı katmanı, ardından ağ katmanı ve son olarak taşıma katmanı.

> **Hocanın vurgusu:** Bu ders terminoloji yoğundur. Kavramların yalnız sözlük karşılığını değil, teknik olarak ne anlama geldiğini de bilmeniz beklenir.

## 2. Analog ve Dijital Sinyaller

Veriyi alan ve gönderen taraf ister kabloyla bağlı olsun ister kablosuz bir alanda bulunsun, veriyi karşıya iletmek için analog ya da dijital sinyaller gönderilir. Slaytta iki grafik vardır (ekrandan, 00:10:00): solda "Continious – Analog" başlıklı, genliğin (v, amplitude) zamana (t) göre sürekli ve düzensiz değiştiği bir eğri; sağda "Discrete – Digital" başlıklı, genliğin yalnız iki seviye arasında kare darbelerle değiştiği bir sinyal.

Analog bir sinyal gönderilse bile sinyalin bir örüntüsü olması gerekir. Anlık olarak gürültü gibi sürekli ve rastgele değişen bir sinyal bir şey anlatamaz. Anlamlı bir sinyalin sinüs biçimli bir fonksiyonla ifade edilebilmesi ve belirli periyotlarla tekrar etmesi beklenir.

Dijital sinyallerde ise belirli genlik değerleri 1 ve 0'ı temsil eder. Hoca ilerleyen konularda −15 ile +15 V arasında çeşitli genlik değerleri görüleceğini, yalnız iki değil; pozitif, negatif ve nötr gibi üç seviyenin de kullanılabileceğini söyledi. Bu seviyelerin ardışık dizilişi farklı ayrık değerlere karşılık gelir.

Periyot, sinyalin kendini tekrar ettiği zaman aralığıdır. Sinyaller periyodik ya da periyodik olmayan (non-periodic) olabilir. Hoca slayttaki periyodik olmayan analog bir örnekte ilk periyottan sonra sinyalin hem frekansının sıklaştığını hem genliğinin yükseldiğini, fazın ise değişmediğini (sinyalin 0 radyandan başladığını) gösterdi. Dijital sinyaller de periyodik ve periyodik olmayan diye ikiye ayrılabilir.

## 3. Analog Sinyalin Parametreleri

Slayttaki formüller ve tablo (ekrandan, 00:15:00):

- Basit analog sinyal (Simple Analog Signals): $f(t) = A\sin(2\pi f t + \phi)$
- Karmaşık analog sinyal (Complex Analogue Signals): $f(t) = \displaystyle\sum_{n=1,3,5,\dots}^{\infty} \frac{1}{n}\sin(2\pi n f t)$
- v – Genlik (Amplitude): Volt (V), Amper (A), Watt (W)
- f – Frekans (Frequency): Cycle, Hertz (Hz)

| Frekans | Zaman |
|---|---|
| Hz | sec (saniye) |
| KHz | msec (milisaniye) |
| MHz | µsec (mikrosaniye) |
| GHz | nsec (nanosaniye) |
| THz | psec (pikosaniye) |

Bir analog sinyal temelde bir sinüs fonksiyonudur. Faz farkı açının içine eklenir, genlik önündeki katsayıyla, frekans ise $f$ parametresiyle belirlenir. Bütün analog sinyaller, toplamsal biçimde de olsa sinüs biçimli sinyallerle temsil edilebilir. Birden çok analog sinyal toplanarak daha karmaşık bir sinyal oluşturulabilir ve sonra yeniden ayrıştırılabilir. Bunun için Fourier dönüşümü gibi araçlar vardır, ama ders bir sinyal işleme dersi olmadığı için ayrıntıya girilmedi.

**Genlik.** Genlik voltaj ya da akım ile temsil edilebilir. Bu derste genellikle akımın sabit, voltajın değiştiği durumlar dikkate alınacak. Watt bu ikisinin çarpımı olduğu için her ikisindeki değişiklik watt üzerinden de ifade edilebilir.

**Frekans.** Derste "saniyede 5 cycle" gibi ifadeler kullanılacak; birim olarak bu hertz demektir. Periyot ile frekans ters orantılıdır: periyot bir zaman birimidir, hertz o zaman biriminde kaç tekrar olduğunu söyler.

**Faz.** Derece ya da radyan ile ifade edilir; sinyallerde genelde radyan kullanılır. Slayttaki bir örnekte sinyal $\pi/2$ (90°) faz farkıyla başlar. $\pi$, $3\pi/2$ gibi faz farkları olabileceği gibi küsuratlı faz farkları da ders boyunca karşımıza çıkacak.

Genlik, frekans ve faz değişimlerinin her biri farklı bir ikili koda eşlenebilir; analog sinyalin parametrelerinin bu kadar ayrıntılı incelenmesinin sebebi budur. Hoca frekansın değiştiği bir slaytta, aynı genlikte ama farklı frekanslarda üç sinyal grubunu gösterdi; genlik ve faz değişmeden üç farklı veri gönderilebilir.

**Soru:** Bunlardan biri 1, biri 0 mı demek? **Cevap:** Öyle olmak zorunda değil. Örneğin 16 farklı frekans gönderilebiliyorsa, her frekans bir bit dizisini temsil edebilir. $\log_2 16 = 4$ olduğu için her frekans 4 bitlik bir veriye karşılık gelir: bir frekans `0000`, başka bir frekans `1010` gibi. Gerçek tekniklerin çoğu yalnız frekansla değil, frekans, faz ve genliği birlikte değiştirerek tek seferde daha çok bit göndermeye çalışır.

## 4. Dijital Sinyaller: Bit Hızı ve Bit Aralığı

Slayttaki tanımlar (ekrandan, 00:20:00):

- Non-periodic (periyodik değil)
- Bit-rate: bir saniyede aktarılan bit sayısı (The number of bits transferred in one second)
- Bit-interval: bir bitin iletilmesi için geçen süre, saniye cinsinden (The time it takes to transmit one bit)

Analog sinyalde periyodiklikten söz edilebilirken dijital sinyali periyodik bir yapıda kullanmanın pek anlamı yoktur; sinüs biçimli bir formüle oturmaz. Bu yüzden dijital sinyaller genellikle periyodik değildir.

Bit, ikili (binary) bir basamaktır. "Gönder" denildiğinde veri hemen gitmez: gönderici (transmitter) çalışır, gerekli güç değerleri elde edilir ve sinyal üretilmeye başlar. Tek bir bitin üretilmesi için geçen süre bit aralığıdır. Hoca, tek bir genlik değişikliğinin her zaman bir bit anlamına gelmeyebileceğini, örneğin negatiften pozitife bir geçişin bir biti temsil edebileceğini de ekledi.

Slayttaki temsili çizimde süslü parantezle gösterilen bir saniyelik aralıkta 6 bit vardır. Bu, bit hızının 6 bit/sn olduğu anlamına gelir. Bir bitin zaman ekseninde kapladığı yer de bit aralığıdır.

**Soru:** Saniyede 6 bit gönderiliyorsa bit aralığı $1/6$ saniye mi olur? **Cevap:** Teorik olarak evet, bitler senkron, yani eşit zaman aralıklarıyla gidiyorsa. Ama bitler arasındaki boşluklar farklılık gösterebilir. Gönderici tarafta hiçbir farklılık olmasa bile sinyalin başına yolda pek çok şey gelir ve alıcı farklı bir yapıyla karşılaşabilir. Bu durumda doğrudan altıya bölmek anlamlı olmayabilir.

## 5. İletişimi Olumsuz Etkileyen Öğeler

Slayttaki başlık "Elements that Negatively Affect Communication" ve maddeler (ekrandan, 00:25:00 ve 00:30:00):

- Distortion (bozulma)
  - Attenuation (zayıflama)
    - dB
    - Solution: Amplifying (çözüm: yükseltme)
  - Noise (gürültü)
    - Even Idle mode (hat boştayken bile)
    - Thermal noise (ısıl gürültü): motion of atomic fragments
    - Impulse noise (darbe gürültüsü): random electromagnetic signal

### 5.1 Bozulma ve zayıflama

Kablolu da kablosuz da olsa bir gönderici ve bir alıcı vardır. Sinyal göndericiden çıktığı andan alıcıya ulaşıncaya kadar pek çok etkiye maruz kalır ve bozulur. Bu bozulmalara distortion denir. İlk sebep zayıflamadır (attenuation).

Hoca şu örneği verdi: Sinyal 15 V genlikle göndericiden çıksın ve bir bakır kablo içinde ilerlesin. Bakır kabloda elektronlar ilerlerken bir sürtünme (direnç) vardır. Belirli bir mesafe sonra 15 V; 10, 5, hatta 2 volta düşebilir. Bu mesafe kablonun özelliklerine göre laboratuvarda hesaplanabilir. Fiber optikte de benzer durum vardır. Bozulma yalnız genlikte olmaz: sinyal 0 faz farkıyla gönderildiği halde alıcıda $\pi/2$ faz farkı varmış gibi görünebilir.

Zayıflamanın birimi desibeldir (dB). Hoca kablosuz tarafta hesaplarının ayrıca yapılacağını, zayıflamanın karesel oranda arttığını söyledi: bir Wi-Fi kaynağından 3 kat uzaklaşıldığında sinyal 9 kat zayıflar. Bir öğrencinin kablolu ortamda da zayıflamanın karesel olup olmadığı sorusuna "neredeyse karesel gibi, onların da formülleri var" diye cevap verdi. Kablosuzda zayıflama daha hızlıdır.

> **Ek bilgi (derste anlatılmadı):** Serbest uzayda alınan güç mesafenin karesiyle ters orantılı azalır (ters kare yasası); bu yüzden mesafe 3 katına çıkınca güç büyük olasılıkla 1/9'a düşer. Kablodaki zayıflama ise genelde birim uzunluk başına dB (ör. dB/km) olarak verilir; yani dB cinsinden kayıp mesafeyle doğrusal artar.

Hoca bir mesajın başka bir şehre nasıl gittiğini de anlattı: Cep telefonu yalnız baz istasyonuna kadar kablosuz bağlıdır. Buradaki baz istasyonu ile karşı şehirdeki baz istasyonu arasındaki yol çok yüksek olasılıkla kablolu olur. Sinyal zayıfladığına göre bu iletim nasıl yapılır?

**Yükseltme (amplifying).** Zayıflamanın yalnız genlikte olduğu, faz ve frekansın değişmediği kontrollü bir durum düşünülsün. Kablo üreticisi örneğin "17 metre sonra %80 zayıflama olur" diyorsa güçlendirici 15. metreye konur. Güçlendirici sinyali okur, yeniden 15 V'a çıkarır ve gönderir. Aynısı kablosuz ağlarda da vardır; evde sinyal her odaya yetmediğinde kullanılan güçlendiriciler buna örnektir.

### 5.2 Gürültü

Bozulmanın bir diğer kaynağı gürültüdür (noise). İçinden elektron geçen bakır bir kablo çevresinde elektromanyetik alan oluşturur. Kablolar birbirinin üstüne, altına geldikçe birbirini etkiler. En basit gürültü kaynağı bu elektromanyetik etkidir.

Gürültü hiç veri yokken bile vardır. Bakır ya da altın, iletken bir malzeme atomlardan oluşur. Atom altı parçacıklar yerinde durmaz; sürekli hareket ederler ve bu hareket çevreye bir gürültü yayar (ısıl gürültü). Hiç veri gönderilmese bile gürültü mutlaka vardır.

Darbe gürültüsü rastgele elektromanyetik etkilerdir. Hoca abartılı ama akılda kalıcı örnekler verdi: kablonun üzerine birinin basması, veri kablosunun üstüne bir bilgisayar konması, bir kablonun üstüne başka bir kablo konması ya da güneş patlamalarının dünyaya ulaşan elektromanyetik etkileri. Bunlar başta kablosuz iletişim olmak üzere kablolu iletişimi de bozabilir ve rastgele ortaya çıkar.

> **Ders sonrası not:** Hoca en iyi iletkenin altın olduğunu söyledi. Doğrusu büyük olasılıkla gümüştür; sıralama gümüş, bakır, altın biçimindedir. Altın, iletkenliğinden çok oksitlenmemesi nedeniyle konnektör kaplamalarında kullanılır.

### 5.3 Çapraz konuşma (crosstalk)

Hoca crosstalk'ı eski analog ev telefonlarıyla anlattı (IP tabanlı ekranlı telefonlar değil, klasik hatlı telefonlar). Biriyle konuşurken hattın derinlerinden başka bir konuşmanın duyulması, hatta bazen o konuşmanın sizinkinden baskın hale gelmesi çapraz konuşmadır. Temel sebep, iki hattın kablolarının birbirine yakın ya da üst üste gelmesidir. Başka bir analog ya da dijital sinyal sizin kanalınıza gelip orada yayılır (propagation) ve sinyalinizi bozar.

### 5.4 Gecikme

Ağ elemanlarında ya da hatta oluşan çakışmalardan (collision) kaynaklanan gecikmeler de bozulmaya yol açar.

**Soru:** Verinin tamamını alıyorum ama geç alıyorum; bu da bozulma mı? **Cevap:** Evet. Verinin gerçek zamanlı alınması gereken bir senaryoda geç almak kabul edilemez. Hoca örnek olarak internet üzerinden canlı maç izlerken üst kattan gol sesinin gelmesini, sizdeki görüntüde golün ancak beş saniye sonra görülmesini verdi. Zamanında gitmesi gereken verinin geç gitmesi de bir bozulma kaynağıdır.

### 5.5 Yayılım (propagation)

Sinyalin hat içinde ya da havada ilerleyişine propagation denir.

## 6. Veri Taşıma Kapasitesi: Nyquist ve Shannon-Hartley

Bir hat üzerinde ne kadar veri, ne kadar hızla ve kaç farklı sinyal seviyesiyle taşınabileceğini veren formüller vardır.

### 6.1 Nyquist teoremi

Slayttaki içerik (ekrandan, 00:50:00):

- Nyquist Theorem: birim zamanda gönderilebilecek veri miktarı (The amount of data that can be sent per unit time)
- $H$: bant genişliği (Band width)
- $V$: ayrık voltaj seviyesi sayısı (Number of discrete voltages)

$$data_{vel} = 2H\log_2 V \quad \text{bit/sn}$$

Burada "vel", velocity (hız) kısaltmasıdır. $V$, birbirinden ayırt edilebilen kaç voltaj seviyesi olduğunu gösterir. Bant genişliği kHz cinsinden verilirse 1000 ile, MHz cinsinden verilirse $10^6$ ile çarpılarak Hz'e çevrilir. Nyquist formülü hattaki gürültüyü hesaba katmaz; çok ideal bir ortamı varsayar.

### 6.2 Sinyal-gürültü oranı

Gürültünün ayrı bir formülü vardır ve birimi desibeldir. $S$ gönderilen sinyalin gücü, $N$ gürültünün gücüdür. Hoca bu oranı, hattın belirli bir noktasında sinyalin gücünün ne kadar kaldığı fikriyle anlattı.

$$SNR_{dB} = 10\log_{10}\left(\frac{S}{N}\right)$$

<!-- BELİRSİZ: Bu formülün ve Shannon-Hartley formülünün yer aldığı slayt karelerde yakalanmadı; formüller altyazıdaki anlatımdan (00:50:19–00:51:58 ve 00:54:00) kurulmuştur. -->

### 6.3 Shannon-Hartley formülü

Shannon-Hartley formülü de veri hızını verir, ama gürültüyü hesaba katar:

$$data_{vel} = H\log_2\left(1 + \frac{S}{N}\right) \quad \text{bit/sn}$$

Nyquist'te ayrık voltaj sayısı $V$ ile bant genişliği $H$ vardı. Shannon-Hartley'de $V$ yoktur, bant genişliği ve $S/N$ oranı vardır. İki formülün sol tarafı da veri hızıdır ve aynı hat için aynı olmak zorundadır. Biri gürültüyü, diğeri ayrık seviye sayısını hesaba katar. Bu yüzden ikisi eşitlenebilir; elimizdeki verilere göre diğer bilinmeyen bulunur.

Yöntem: Önce gürültüyü de hesaba katan Shannon-Hartley ile hattın ulaşabileceği en yüksek hız bulunur. Sonra bu hızı bildiğimiz için Nyquist teoremiyle kaç ayrık voltaj seviyesi kullanılması gerektiği hesaplanır.

> **Hocanın vurgusu:** Hız hesaplanırken mutlaka gürültülü formül kullanılır, çünkü hatta gürültünün olmaması mümkün değildir.

### 6.4 Örnek: 3–4 KHz kanal, SNR 24 dB

Soru (ekrandan, 00:55:00): "Since it is known that the SNR value on a transmission channel between 3KHz-4KHz is 24dB, what is the maximum rate that can be obtained and the number of discrete levels that can be used for transmission?"

Hoca normalde bunu tahtada çözdüğünü, derste hazır çözümü slayta yapıştırdığını söyledi. Ayrıca slaytta "KHz" büyük harfle yazılsa da kilo önekinin küçük "k" olması gerektiğini belirtti.

**Verilen:** Kanal 3 kHz ile 4 kHz arasında, $SNR = 24$ dB.

**1. adım: $S/N$ oranı.**

$$10\log_{10}\left(\frac{S}{N}\right) = 24 \;\Rightarrow\; \frac{S}{N} = 10^{2.4} \approx 251$$

**2. adım: Shannon-Hartley ile en yüksek hız.** Bant genişliği $H = 4 - 3 = 1$ kHz $= 1000$ Hz.

$$data_{vel} = 1000 \cdot \log_2(1 + 251) = 1000 \cdot \log_2 252 \approx 1000 \cdot 7{,}98 \approx 8000 \text{ bit/sn} = 8 \text{ kbps}$$

**3. adım: Nyquist ile seviye sayısı.**

$$8000 = 2 \cdot 1000 \cdot \log_2 V \;\Rightarrow\; \log_2 V = 4 \;\Rightarrow\; V = 16$$

**Sonuç:** En yüksek hız yaklaşık 8000 bit/sn, kullanılabilecek ayrık seviye sayısı 16.

> **Ders sonrası not:** Python ile kontrol: $S/N = 10^{2.4} = 251{,}19$ ve $1000\cdot\log_2(252{,}19) \approx 7978$ bit/sn çıkar. Hoca bunu 8000'e yuvarladı; bu durumda $V = 16$ olur. Yuvarlamadan hesaplanırsa $V = 2^{3{,}99} \approx 15{,}9$ çıkar. Hoca sınavda bu kadar küsuratlı sayılar verilmeyeceğini söyledi.

**Soru:** Bant genişliği neden 1000? Soruda 3–4 deniyor. **Cevap:** Hoca $H$'nin iki formülde de birbirini götürdüğünü söyledi.

> **Ders sonrası not:** Hoca 1000 değerini $H$'lerin birbirini götürmesiyle açıkladı. Asıl sebep büyük olasılıkla bant genişliğinin üst ve alt frekans farkı olmasıdır: $4 - 3 = 1$ kHz. Seviye sayısı hesabında $H$ gerçekten sadeleşir ($2\log_2 V = \log_2(1 + S/N)$), ama hızın kendisi için $H = 1000$ Hz değeri gerekir.

**Soru (öğrenci):** Formülde logaritma neden 2 tabanında? **Cevap:** Hoca bunun karşıya gönderilen verinin bit (0 ve 1) cinsinden ifade edilmesinden geldiğini söyledi: kaç bitle kaç farklı değer ifade edileceği hesabındaki $\log_2$ ile aynı mantık. Birim bit/sn yerine onaltılık basamak/sn olsaydı taban 16 olurdu. Onluk tabanda bir basamak 10, ikilik tabanda 2 farklı değer taşır.

> **Ders sonrası not:** Hoca onluk tabana geçince tek basamakla "5 kat daha fazla" veri gönderildiğini söyledi. Bir onluk basamak $\log_2 10 \approx 3{,}32$ bit bilgi taşır; yani bir ikilik basamağın yaklaşık 3,32 katıdır (değer sayısı 5 kattır, bilgi miktarı değil).

## 7. Sinyal Kodlama Türleri

Gönderici ve alıcının ürettiği ya da beklediği sinyal türleri farklı olabilir. Dört durum vardır:

- Dijital → dijital: bilgisayar ile yazıcı arasındaki ilişki gibi.
- Analog → dijital: mikrofondan gelen analog sesin tamamen dijital çalışan bilgisayara aktarılması.
- Dijital → analog: dijital verinin analog bir iletişim hattına basılması.
- Analog → analog: radyo yayını; analog gelen sinyal analog olarak duyurulur.

Fiziksel katmana gelindiğinde gönderilen şey bir bit dizisidir. Veri bağı katmanında hata kontrolü hesaplanmış, ağ katmanında rota bulunmuş, taşıma katmanında taşıma biçimi belirlenmiştir. Artık elde bir bit dizisi vardır ve bu dizi bir sonraki düğüme (hop) gönderilecektir: başka bir şehre değil, bağlıysa baz istasyonuna ya da kabloyla modeme. "Kodlama" (coding), 1'in ve 0'ın sinyalde nasıl ifade edileceğini belirlemektir.

## 8. Dijital–Dijital Kodlama: Unipolar

Slayttaki sınıflandırma ağacı (ekrandan, 01:00:00):

```text
Digital - Digital
├── Unipolar
├── Polar
│   ├── NRZ
│   │   ├── NRZ-L
│   │   └── NRZ-I
│   ├── RZ
│   └── Biphase
│       ├── Manchester
│       └── Dif-Manchester
└── Bipolar
    ├── AMI
    ├── B8ZS
    └── HDB3
```

> **Hocanın vurgusu:** Her kategoriyi çok ayrıntılı bilmenizi istiyorum. Fiziksel katmanda en çok muhatap olacağınız kısım burasıdır.

"Polar" kutup demektir. Unipolar tek kutup, polar hem pozitif hem negatif, bipolar ise bunlara ek olarak hiç gerilim olmayan durumun da anlam taşıdığı tekniklerdir (ör. −5 V bir anlamda, +5 V başka anlamda, 0 V ayrı bir anlamda).

### 8.1 Unipolar kodlama

Tek kutup vardır: pozitif. 1 göndermek için tek atımlık pozitif bir kare dalga verilir; 0 için hatta ne pozitif ne negatif sinyal vardır. Benzer şekilde yalnız negatif voltajla da yapılabilir; önemli olan tek kutup olmasıdır. Gerilim değerinin doğru seçilmesi de önemlidir, çünkü sinyal zayıflama nedeniyle bir süre sonra düşer.

Slayttaki örnek (ekrandan, 01:05:00): veri `1 0 1 1 0 1`. Sinyal 1'lerde pozitif seviyede, 0'larda sıfırdadır; art arda gelen iki 1'de seviye kesintisiz pozitif kalır. Slaytta "2 main problems; DC Component" yazar.

**Birinci sorun: DC bileşen.** Basit bir sistemde bile saniyede 8000 kez (8 kbps) bit değişimi olabilir; megabit, gigabit hızlarında çok daha fazla. 1'in 5 V, 0'ın 0 V ile temsil edildiğini düşünelim. Hoca bunu arabaya benzetti: 1 için gaza basıyorsunuz, 0 için ayağınızı gazdan çekiyorsunuz, ama ayağı çektiğiniz anda araba durmaz. Gerilim de 0'a anında inmez; bir eğriyle iner ve hemen ardından 1 gelirse tekrar yükselir. Böylece 0 olması gereken yerde örneğin 2 voltluk bir DC bileşen oluşabilir. Zayıflama da devreye girince bir 1 biti gerçekten 2 V'a düşmüş olabilir ve alıcı bunun 0 mı 1 mi olduğunu ayırt edemez. Sinyal hiç negatife inmediği için bu sorun ortaya çıkar.

Hoca bu bağlamda önceki derste geçen "beş dokuz" (%99,999) başarı yaklaşımını hatırlattı: bu oranda bile her 100.000 bitten biri hatalı olabilir. 100.000 bit yaklaşık 12,5 kilobayttır ve gigabaytlarca veri gönderildiği düşünülünce bu çok sık hata demektir; yine de bu oran iyi kabul edilir. Bu yüzden unipolar kodlama sık kullanılan bir teknik değildir.

**İkinci sorun: senkronizasyon.** Veri art arda 25 tane 1 içerirse alıcı sürekli 5 V görür. Bozulma nedeniyle faz farkı oluşabilir; bitlerin başladığı ve bittiği yerler yayılım sırasında kayabilir. Belirli bir sayıdan sonra alıcı 24 mü, 25 mi, 26 mı bit geldiğini karıştırabilir. Senkronizasyon sorunu, bir bitin nerede başlayıp nerede bittiğinin kaybedilmesidir. Unipolar kodlamada ardışık 0'larda da aynı sorun vardır: hiç sinyal yoktur ve alıcı kaç bit süresi beklediğini bilemez.

## 9. Dijital–Dijital Kodlama: Polar (NRZ, RZ, Biphase)

Bu iki sorunu çözmek için polar kodlama teknikleri geliştirilmiştir. Slayttaki başlık "3 main types": Non Return to Zero (NRZ), Return to Zero (RZ) ve Biphase (ekrandan, 01:10:00, 01:15:00 ve 01:20:00).

### 9.1 NRZ-L (Non Return to Zero – Level)

1 için pozitif, 0 için negatif gerilim verilir. Hiç sinyal olmayan durum yoktur.

Slayttaki örnek (ekrandan, 01:10:00): veri `1 0 1 1 0 1` için seviyeler `+ − + + − +`.

Bu teknik DC bileşen sorununu çözer, çünkü 0 için mutlaka negatif gerilim verilir. Hoca bunu "araba ileri giderken yalnız gazdan ayağı çekmek değil, bir de geri vitese takmak" diye anlattı. Ama ardışık 0 ya da ardışık 1 geldiğinde seviye değişmediği için senkronizasyon sorunu sürer. Bu teknik kullanılacaksa ya çok küçük çerçeveler (6–7 bit) gönderilir ya da başka bir teknik seçilir.

### 9.2 NRZ-I (Non Return to Zero – Inverted)

Her 1 geldiğinde sinyalin kutbu değişir; 0 geldiğinde hiçbir şey değişmez. Hoca slayttaki örneği şöyle anlattı (derste sözlü, 01:11:31): ilk bitten önceki seviye negatifmiş. İlk 1 geldiğinde kutup değişir ve pozitif olur. 0'da değişmez, pozitif kalır. 1 gelir, negatife geçer. Tekrar 1 gelir, pozitife geçer. 0'da değişmez. 1 gelir, negatife geçer. Yani `1 0 1 1 0 1` için seviyeler `+ + − + + −` olur.

<!-- BELİRSİZ: NRZ-I grafiği karelerde yakalanmadı; seviyeler hocanın anlatımından kurulmuştur. Bit dizisi diğer slaytlardaki `1 0 1 1 0 1` dizisiyle aynı kabul edilmiştir. -->

30 tane 1 art arda gelse bile her birinde sinyal değişir, bu yüzden 1'ler için senkronizasyon sorunu ortadan kalkar. 0'lar için bu söylenemez; ardışık 0'larda seviye aynı kalır. Bu yüzden 1 ağırlıklı veriler için (hocanın deyişiyle seyrek matrisin tersi gibi) NRZ-I elverişlidir.

> **Hocanın vurgusu:** Teknik karmaşıklaştıkça göndericinin matematiksel olarak yaptığı iş artar ve bu hızı düşürür. Unipolar ile göndermek çok basittir, ama doğru gönderilemedikten sonra önemi yoktur. Verinin tipine, içindeki 1 ve 0'lara göre teknik seçilmelidir.

### 9.3 RZ (Return to Zero)

Gerilim yalnız bit aralığının yarısı boyunca verilir. NRZ-L'deki gibi 1 için pozitif, 0 için negatif gerilim vardır, ama bit aralığının geri kalan yarısında hiç gerilim verilmez.

Slayttaki örnek (ekrandan, 01:15:00): veri `1 0 1 1 0 1`; her 1'de bit aralığının ilk yarısında pozitif darbe, her 0'da ilk yarıda negatif darbe, ikinci yarılarda sıfır.

Böylece senkronizasyon sorunu çözülür: bitler sürekli bir seviye olarak değil, her seferinde bir darbe olarak gelir ve alıcı her biti ayrı hisseder. Ancak sürekli 1 gönderildiğinde sıfıra dönüş anlarında yine DC bileşen oluşabilir.

**Soru:** RZ'de 0'lar için senkronizasyon çözülmüyor mu? **Cevap:** RZ'de senkronizasyon çözülüyor. Ama hep 1 gönderildiğinde negatife doğru bir geçiş olmadığından sinyal bazı yerlerde sıfıra tam inemeyebilir ve DC bileşen sorunu oluşabilir. Gerilim ancak negatif gerilim verildiğinde nötrlenebilir. Bu yüzden RZ, Manchester ve Differential Manchester kadar başarılı değildir.

Hoca bu tekniklerin uzun yıllar, örneğin santral ile evdeki modem arasındaki kablolu iletişimde kullanıldığını, sonra biphase tekniklere geçildiğini söyledi.

### 9.4 Biphase: Manchester ve Differential Manchester

Slaytta biphase için "Best Digital2Digital Technique" yazar (ekrandan, 01:20:00).

**Manchester.** 1 ve 0 bit ortasındaki bir kutup değişimiyle ifade edilir. Bit aralığının ilk yarısında negatif, ikinci yarısında pozitif gerilim varsa (negatiften pozitife geçiş) bit 1'dir. İlk yarıda pozitif, ikinci yarıda negatif gerilim varsa (pozitiften negatife geçiş) bit 0'dır. Gönderici ve alıcıda modülasyon daha karmaşık algoritmalarla hesaplanmalıdır; daha yüksek işlem gücü gerekir ve bu hızı düşürür. Karşılığında DC bileşen ve senkronizasyon sorunları birlikte ortadan kalkar. Hoca Manchester'ın Türkiye dahil Avrupa'da yaygın olduğunu söyledi.

<!-- BELİRSİZ: Manchester grafiğindeki örnek bit dizisi altyazıda "1, 1, 0, 1" diye geçiyor; o anın karesi yok. -->

**Differential Manchester.** NRZ-I'deki gibi her 1 geldiğinde geçiş yönü değişir; 0 geldiğinde bir önceki bitteki geçiş yönü tekrarlanır. Hoca bunun Asya tarafında (Japonya, Kore, Çin) daha yaygın olduğunu söyledi.

Slayttaki örnek (ekrandan, 01:20:00): veri `1 0 1 1 0 1`. Hocanın anlattığı adımlar ve karedeki dalga birbiriyle uyumludur:

| Bit | Kural | Bit içindeki geçiş |
|---|---|---|
| 1 | başlangıç | negatiften pozitife |
| 0 | öncekini tekrarla | negatiften pozitife |
| 1 | yönü değiştir | pozitiften negatife |
| 1 | yönü değiştir | negatiften pozitife |
| 0 | öncekini tekrarla | negatiften pozitife |
| 1 | yönü değiştir | pozitiften negatife |

> **Ek bilgi (derste anlatılmadı):** Ders kitaplarının çoğunda Differential Manchester farklı tanımlanır: her bitin ortasında mutlaka geçiş vardır, bit başında geçiş varsa 0, yoksa 1 kabul edilir (bazı kaynaklarda tersi). Derste kullanılan "geçiş yönünü değiştir / tekrarla" anlatımı büyük olasılıkla bu kuralın sonucunu yön üzerinden ifade eder. Sınavda dersin anlatımı esas alınmalıdır.

> **Hocanın vurgusu:** En iyi dijital–dijital kodlama teknikleri Manchester ve Differential Manchester'dır, çünkü hem DC bileşeni hem senkronizasyon sorununu ortadan kaldırırlar. Bu her dönem sınavda sorulan sorulardan biridir.

**Soru:** Manchester ile Differential Manchester arasında hangisi daha iyi? <!-- BELİRSİZ: Sorunun tam metni altyazıda yok; hocanın cevabından çıkarılmıştır. --> **Cevap:** Hoca işlerin her zaman anlatıldığı kadar düzgün ilerlemediğini söyledi. Ağ kartı ya da haberleşme donanımı üreten firmalar patentli teknikleri kullanmak için para ödemek zorunda kalabilir. Tekniklerin bir arada var olmasının sebebi politik ya da patent kaynaklı olabilir; iki tekniğin kendi ağları için belirgin bir üstünlüğünden söz edildiğine pek rastlamadığını ekledi.

## 10. Dijital–Dijital Kodlama: Bipolar (AMI, B8ZS, HDB3)

Slayttaki maddeler (ekrandan, 01:30:00):

- 3 voltage levels: (+, − and 0) like RZ
- 0V ⇒ 0
- +, − ⇒ 1
- AMI (Alternate Mark Inversion)
- B8ZS (Bipolar 8 Zero Synchronizing)
- HDB3 (High Density Bipolar 3)

Üç gerilim seviyesi eş zamanlı kullanılır. Genel yaklaşımda 0 V (hiç gerilim yok) 0'ı, pozitif ya da negatif gerilim 1'i temsil eder.

### 10.1 AMI (Alternate Mark Inversion)

0 her zaman 0 V'tur. 1'ler sırayla pozitif ve negatif gönderilir: her 1, bir önceki 1'e göre ters kutupta (invert) olur.

Slayttaki örnek (ekrandan, 01:25:00, B8ZS tablosunun altında görünen grafik): veri `1 0 1 1 0 1` için seviyeler `+ 0 − + 0 −`.

> **Hocanın vurgusu:** Sınavda özellikle sormayı sevdiğimiz konulardan biri. "Bu tür tekniklerde inversion'ın sebebi nedir?" diye sorulur. Cevap: senkronizasyon sorununu ortadan kaldırmak.

1'lerde her seferinde kutup değiştiği için 1'ler için senkronizasyon sorunu yoktur. Pozitif ve negatif seviyeler birlikte kullanıldığı için DC bileşen de yoktur. Ama art arda 0 geldiğinde senkronizasyon sorunu sürer.

### 10.2 B8ZS (Bipolar 8 Zero Synchronizing)

0'lar için senkronizasyon sorunu varsa yalnız 0'lara yönelik bir çözüm geliştirilebilir. Hoca B8ZS'nin fikrini şöyle anlattı: Geliştirilen donanımlarda laboratuvar testleri yapılıyor ve 7 ardışık 0'da sorun yokken 8 ardışık 0'da senkronizasyonun belirli bir oranda kaybolduğu görülüyor. Bu yüzden art arda 8 sıfır gelmesi engellenir. DC bileşen zaten yoktur, 1'lerde inversion olduğu için 1'lerde senkronizasyon sorunu da yoktur.

Yöntem, veriye kasıtlı olarak yapay bir bozulma (corruption) eklemektir. Slayttaki tablolar (ekrandan, 01:25:00):

| Önceki 1 | Gelen 8 sıfır | Gönderilen |
|---|---|---|
| + | `0 0 0 0 0 0 0 0` | `0 0 0 + − 0 − +` |
| − | `0 0 0 0 0 0 0 0` | `0 0 0 − + 0 + −` |

Slaytta 4. ve 5. bitler ile 7. ve 8. bitler "Corruption" diye oklarla gösterilmiştir.

Alıcı nasıl anlar? AMI'de son 1 pozitif gönderildiyse sonraki 1'in negatif gelmesi beklenir. Gelen darbe pozitifse bu kurala aykırıdır; alıcı bunun yapay bir bozulma olduğunu, aslında 0 olduğunu anlar. Bozulmalar tekniklerde genelde belirli bir kalıp (pattern) halinde konur; buradaki kalıp budur. Son 1 negatifse kalıp ters işaretlerle uygulanır.

> **Ek bilgi (derste anlatılmadı):** Bu kalıp ders kitaplarında `000VB0VB` diye gösterilir. V (violation) bir önceki darbeyle aynı kutuptadır ve AMI kuralını bozar; B (bipolar) ise kurala uygun ters kutuptadır. İki ihlal birbirini dengelediği için DC bileşen oluşmaz.

**Soru:** Manchester varken bu tekniklere neden ihtiyaç var? **Cevap:** Teknikler her zaman kronolojik bir iyileşme sırası izlemez. Bir firma bir tekniğin patentini almışsa, kendi donanımını geliştiren başka bir firma piyasada yer almak için kendi tekniğini geliştirir.

> **Hocanın vurgusu:** Sınavda mutlaka bu tür bir soru çıkar: bir sinyal verilir ve gönderilen verinin hangi tekniğe göre gönderildiği sorulur. Ya da gönderilmek istenen bit dizisinin hangisi olduğu ya da verilen bit dizisinin sinyali istenir. Sınavda bit aralıkları kesikli çizgilerle açıkça gösterilir.

Hoca slayttaki örnek sinyali şöyle çözdü (derste sözlü, 01:27:51): İlk 1'ler inversion'dan hemen anlaşılır. Ardından 0'lar sayılır; 8 tane 0 geldiği anda yapay bozulma eklenmiş olmalıdır. Son 1 belirli bir kutuptayken sonraki kutuplu darbenin yine aynı kutupta gelmesi bunun yapay bozulma olduğunu söyler. Sonraki veriler için yine çok sayıda 0 gelirse aynı işlem yapılır.

<!-- BELİRSİZ: Hocanın çözdüğü B8ZS örnek sinyalinin karesi yok; sinyalin bit dizisi aktarılamadı. -->

### 10.3 HDB3 (High Density Bipolar 3)

Bu kez en fazla 3 ardışık 0'a izin verilir; dördüncü 0 geldiğinde 4'lü grup yapay bozulma içeren bir kalıpla değiştirilir. Dikkat edilecek nokta, sıfırlar gelmeden önce (son değişimden beri) gelen 1'lerin sayısının tek mi çift mi olduğudur. Hoca bunu bir eşlik (parity) sayımı olarak anlattı: 1'ler tek tek sayılır, sayı tekse bir kalıp, çiftse başka bir kalıp kullanılır.

Slayttaki tablolar (ekrandan, 01:30:00 ve 01:45:00):

| Son değişimden beri gelen 1 sayısı | Önceki darbe | Gelen | Gönderilen |
|---|---|---|---|
| Tek (odd) | + | `0 0 0 0` | `0 0 0 +` |
| Tek (odd) | − | `0 0 0 0` | `0 0 0 −` |
| Çift (even) | + | `0 0 0 0` | `− 0 0 −` |
| Çift (even) | − | `0 0 0 0` | `+ 0 0 +` |

Slaytta bu durumlar "If the number of 1s transferred after the last conversion is odd" ve "... is even" diye yazılmıştır.

Hoca slayttaki "Data before the HDB3 Coding is even" örneğini adım adım anlattı (ekrandan, 01:45:00; derste sözlü, 01:46:38). Karedeki etiketler `1 1 0 0 0 0 0 0 0 0 0 1 0 1 0` (15 bit) dizisini gösterir:

- İlk 1 pozitif gönderilir. Sonraki 1'de inversion olur, negatif gönderilir.
- Ardından 4 tane 0 gelir. Önceki iletişimde 1'lerin sayısı çift kabul edildiği için çift kuralı uygulanır. Son darbe negatiftir; bu yüzden birinci ve dördüncü bitlere bozulma yerleştirilir: `+ 0 0 +`.
- Dört 0 daha gelir. Son değişimden beri hiç 1 gelmediği için (0, çift) yine çift kuralı uygulanır. Son darbe artık pozitiftir (yapay bozulma da olsa gerçek bir 1 de olsa kutuplu her darbe hesaba katılır); bu yüzden `− 0 0 −` eklenir.
- Kalan 0 için darbe yoktur. Sonraki 1, son darbenin (negatif) tersi olarak pozitif gönderilir; ardından 0, sonra 1 negatif, sonra 0.

Gönderilen seviyeler: `+ − + 0 0 + − 0 0 − 0 + 0 − 0`. Bu dizi python ile HDB3 kurallarına göre yeniden üretilerek doğrulandı ve karedeki dalga biçimiyle uyumludur.

> **Ek bilgi (derste anlatılmadı):** Ders kitaplarında HDB3 kalıpları `000V` ve `B00V` diye gösterilir. Tek durumda yalnız bir ihlal (V) eklenir; çift durumda önce kurala uygun bir B, sonra onunla aynı kutupta bir V eklenir. Böylece ardışık ihlaller sürekli ters kutuplarda olur ve DC bileşen birikmez.

## 11. Analog–Dijital Kodlama: PAM ve PCM

Bir tarafın analog, diğerinin dijital olduğu durumda örnek, analog bir mikrofondan gelen sesin bilgisayarda dijital olarak saklanması ya da kablodan dijital olarak gönderilmesidir.

**PAM (Pulse Amplitude Modulation).** Analog sinyalden zaman ekseninde belirli aralıklarla örnek alınır: örneğin her 20 saniyede (20., 40., 60., 80. saniyede) sinyalin değeri ne ise o alınır. Sonuçta farklı yüksekliklerde darbeler (ör. 17, 52, 59, 27) oluşur. Analog sinyal kaldırılınca geriye kalan bu darbeler dizisine PAM denir.

**Nicemleme (quantization).** Bu darbeler doğrudan saklanmak yerine kurala bağlı bir yuvarlamayla en yakın ayrık seviyeye kodlanır (ör. 32, 64, 64, 32). Örneğin saniyede 60 değer alınırsa 60 elemanlı bir dizi oluşur: 32, 64, 64, ... Bu kodlar da en sonunda ikili (binary) biçime çevrilip karşıya gönderilir. Sinyalin dijital olarak iletilmesinden kastedilen budur.

Slayttaki grafik (ekrandan, 01:50:00), "PCM (Pulse Code Modulation)" başlığıyla bir sinüs eğrisini ve onun altında örnek darbelerini gösterir. Dikey eksende 127, 64, 32, −32, −64, −127 seviyeleri kesikli çizgilerle işaretlidir.

Seviyeler ne kadar sıksa dijitale dönüştürürken o kadar az veri kaybedilir; ne kadar seyrekse o kadar çok kayıp olur. Hoca eksenin yalnız 7 parçaya bölündüğü durumda sesin yalnız 7 tonla ifade edileceğini ve "çok robotik" duyulacağını söyledi. Bir şarkı bir şarkıcının ağzından analog olarak çıkar, dijital olarak saklanır ve size dijital olarak gelir. Müzik uygulamalarındaki yüksek kalite ayarının dosya boyutunu (ör. 3 MB'den 19 MB'ye) büyütmesi, eksenin daha çok parçaya bölünmesinden kaynaklanır: 127 ile −127 sınırları aynı kalır, ama aradaki seviyeler sıklaşır ve ses analog orijinaline yaklaşır.

Yaklaşım özetle şöyledir: sinyal önce PAM'dan geçirilir, sonra her örnek en yakın koda dönüştürülür, sonra ikili koda çevrilir.

> **Ders sonrası not:** Hoca PAM'ı anlatırken bir yerde "dijitalden analoğa dönüştürmek için" dedi. Burada yapılan iş analogdan dijitale dönüşümdür.

## 12. Dijital–Analog Kodlama: Bit, Baud ve QAM

Gönderen tarafın dijital, alan tarafın analog olduğu durumda farklı teknikler vardır. Bunlardan ilki ASK (Amplitude Shift Keying), yani genlik kaydırmalı anahtarlamadır.

Slayttaki ASK grafiği (ekrandan, 01:55:00): altı bölmeli bir taşıyıcı sinyal; her bölmenin üstünde "1 Bit", altında "1 Baud" yazar. Bölmeler sırasıyla küçük ve büyük genlikte değişir. Yani bu örnekte her baud tek bir bit taşır.

### 12.1 Bit ve baud

Gönderilen analog sinyalin özelliklerinin değişmesi farklı bir bit gönderildiği anlamına gelir. Bu özellikler genelde üç tanedir: faz, genlik ve frekans. Hoca slaytta genliği değişmiş ama faz ve frekansı aynı sinyalleri gösterdi; frekansın değiştirilebileceğini ve faz farkı da oluşturulabileceğini söyledi.

En küçük sinyal birimine baud denir. Bir baud parçalanamaz; parçalandığında bir anlam ifade etmez. Bir baud bir bite eşit olabilir, ama birden çok bit de taşıyabilir. Bu yüzden baud sayısı bit sayısından büyük olamaz (bit ≥ baud).

**Faz kaydırma örneği.** Yalnız faz farkına bakılsın. Dört faz olsun: $0$, $\pi/2$, $\pi$, $3\pi/2$. Dört farklı değer olduğu için $\log_2 4 = 2$ bit gönderilebilir. Her faz bir baud'dur ve karşıya 2 bit taşır: bir faz `00`, bir diğeri `01`, bir diğeri `10`, sonuncusu `11` anlamına gelir.

### 12.2 QAM (Quadrature Amplitude Modulation)

Asıl kullanılan teknikler genelde farklı derecelerde QAM teknikleridir. Hoca slayttaki örnekte hem genliğin hem fazın değiştiğini gösterdi (bir sinyalde $\pi$, bir başkasında $\pi/2$ faz farkı). Genlik, frekans ve faz birlikte kullanılırsa daha karmaşık kodlamalar yapılabilir. Bu örnekte yalnız faz ve genlik kullanılmıştır.

Hesap: 4 faz farkı ve 2 genlik değeri vardır. Toplam sembol sayısı $4 \times 2 = 8$, bir baud'daki bit sayısı $\log_2 8 = 3$'tür. Yani karşıya 3 bit gönderilir, ama tek bir baud gönderilmiş olur.

Hoca QAM'ın 256 farklı konfigürasyonlu (genlik, frekans ve faz birlikte değiştirilerek 256 sembollü) bir sürümünün olduğunu söyledi. Bu durumda bir baud'da $\log_2 256 = 8$ bit gönderilir. 128, 64, 32 ve 16 sembollü sürümleri de vardır.

> **Hocanın vurgusu:** Faz, genlik ve gerekirse frekans seçeneklerini çarpıp tek baud'da kaç bit gönderildiğini sınavda sorarız.

**Soru:** Daha çok sembollü bir tekniğe geçmek hızı artırır mı? <!-- BELİRSİZ: Sorunun tam metni altyazıda yok; hocanın "hiç kuşkusuz, tabii ki" cevabından çıkarılmıştır. --> **Cevap:** Hoca "hiç kuşkusuz" dedi, ama modülasyon tekniği değişince donanımın daha yüksek hesaplama kabiliyetiyle bunu karşılaması gerektiğini ekledi. Donanım değiştirilmeden yalnız yazılımla tekniğe geçilemez; bu protokoller genellikle donanımla birlikte geliştirilir.

## 13. Taşıyıcı Sinyal

Slayttaki başlık "Analog – Digital Coding - Concepts", madde "Carrier Signal" (ekrandan, 02:00:00).

Hatta iletilen bütün sinyaller bir taşıyıcı (carrier) sinyal üzerinden iletilir. Veri bu sinyalin üzerine bindirilir: bir sinüs sinyali ile bir başkası toplanır. Alıcı taşıyıcı sinyalin ne olduğunu bildiği için gelen sinyalden onu çıkararak asıl sinyali elde eder.

Taşıyıcı sinyal, hat boşta (idle) olsa bile senkronizasyonu sağlamak ve bağlantının olup olmadığını kontrol etmek için mutlaka vardır. Hoca bunu eski telefonlarda ahize kaldırılınca duyulan çevir sesine benzetti: hatta sürekli bir sinyal vardır.

## 14. Analog–Analog Kodlama

Slayttaki maddeler (ekrandan, 02:05:00): AM (Amplitude Modulation), FM (Frequency Modulation), PM (Phase Modulation).

Analog–analog iletimin örneği radyodur: radyoya, örneğin 88.4 gibi bir frekanstaki kanaldan analog bir sinyal gelir. Hoca yakın mesafede iletişim için frekans modülasyonunun (FM), uzak mesafede genlik modülasyonunun (AM) daha elverişli olduğunu söyledi. Faz üzerinden yapılan bir modülasyon (PM) da analog–analog haberleşmede kullanılır. FM radyolar farklı frekanslarda yayın yapar. Hoca, başka bir ülkedeki bir kanalın dinlenmesi gibi uzak mesafeli yayınlarda daha uzun dalga boylarının ve AM tekniğinin kullanıldığını söyledi.

> **Ders sonrası not:** Hoca bir FM kanalında frekansın sabit (ör. 88.4) olduğunu, bu yüzden veriyi genlik ve fazın taşıdığını söyledi. Doğrusu: 88.4 MHz yalnız taşıyıcının merkez frekansıdır. FM'de ses, anlık frekansın bu merkez etrafında küçük sapmalarla değiştirilmesiyle taşınır; genlik büyük olasılıkla sabit tutulur. Yani FM'de veriyi frekans taşır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:55:00): 3 KHz–4 KHz arasındaki bir iletim kanalında SNR değerinin 24 dB olduğu biliniyor. Elde edilebilecek en yüksek hız nedir ve iletimde kaç ayrık seviye kullanılabilir?

> **Çözüm (derste verildi):** $10\log_{10}(S/N) = 24 \Rightarrow S/N \approx 251$. $H = 1000$ Hz. Shannon-Hartley: $1000\cdot\log_2(1 + 251) \approx 8000$ bit/sn. Nyquist: $8000 = 2\cdot 1000\cdot\log_2 V \Rightarrow V = 16$. (Tam değer yaklaşık 7978 bit/sn; bkz. Bölüm 6.4.)

**Soru 2** (derste sözlü, 00:20:52): Bir saniyede 6 bit gönderiliyorsa bit aralığı $1/6$ saniye midir?

> **Çözüm (derste verildi):** Bitler eşit aralıklarla (senkron) gidiyorsa evet, $1/6 \approx 0{,}167$ s. Bitler arasındaki boşluklar farklılaşıyorsa doğrudan bölmek anlamlı olmayabilir.

**Soru 3** (derste sözlü, 01:23:03): AMI gibi tekniklerde 1'lerde kutbun değiştirilmesinin (inversion) sebebi nedir?

> **Çözüm (derste verildi):** Ardışık 1'lerde senkronizasyon sorununu ortadan kaldırmak. Ardışık 0'larda sorun sürer; bunu B8ZS ve HDB3 çözer.

**Soru 4** (derste sözlü, 01:19:14): En iyi dijital–dijital kodlama teknikleri hangileridir, neden?

> **Çözüm (derste verildi):** Manchester ve Differential Manchester. Bit ortasında her zaman geçiş olduğu için hem DC bileşen hem senkronizasyon sorununu ortadan kaldırırlar.

**Soru 5** (ekrandan, 01:45:00): Kodlamadan önceki 1 sayısının çift olduğu bilinen bir HDB3 sinyalinin seviyeleri sırasıyla `+ − + 0 0 + − 0 0 − 0 + 0 − 0` biçimindedir. Gönderilen bit dizisi nedir?

> **Çözüm (derste verildi, ara adımlar eklendi):** İlk iki darbe (+, −) AMI kuralına uyar: `1 1`. Üçüncü darbe (+) kurala uyar, ama ardından `0 0 +` gelir ve bu + önceki darbeyle aynı kutuptadır (ihlal); demek ki `+ 0 0 +` bir `B00V` kalıbıdır: `0 0 0 0`. Sonraki `− 0 0 −` de aynı biçimde bir `B00V` kalıbıdır: `0 0 0 0`. Ardından `0` → `0`, `+` (son darbe − olduğu için kurala uygun) → `1`, `0` → `0`, `−` → `1`, `0` → `0`. Sonuç: `1 1 0 0 0 0 0 0 0 0 0 1 0 1 0`.

**Soru 6** (derste sözlü, 01:58:24): 4 farklı faz ve 2 farklı genlik değeri kullanan bir teknikte kaç farklı sinyal vardır, tek baud'da kaç bit gönderilir?

> **Çözüm (derste verildi):** $4 \times 2 = 8$ sinyal; $\log_2 8 = 3$ bit/baud. Bu durumda 3 bit, 1 baud ile gönderilir.

**Soru 7** (derste sözlü, 02:00:27): 256 farklı sembollü bir QAM tekniğinde bir baud'da kaç bit gönderilir?

> **Çözüm (derste verildi):** $\log_2 256 = 8$ bit.

## Dersin Toparlaması

Bu derste OSI modelinin elle tutulabilen tek katmanı olan fiziksel katmana giriş yapıldı. Önce analog ve dijital sinyallerin parametreleri (genlik, frekans, faz, bit hızı, bit aralığı) ve iletimi bozan etkenler (zayıflama, gürültü, çapraz konuşma, gecikme) ele alındı. Ardından bir kanalın taşıyabileceği veri miktarı için gürültüsüz Nyquist ve gürültülü Shannon-Hartley formülleri verildi; iki formül birlikte kullanılarak SNR'si bilinen bir kanalda en yüksek hız ve gerekli seviye sayısı bulundu.

Dersin en uzun kısmı dijital–dijital kodlama tekniklerine ayrıldı. Unipolar kodlamanın DC bileşen ve senkronizasyon sorunlarından başlayarak her tekniğin bu sorunların hangisini çözdüğü incelendi: NRZ-L DC bileşeni, NRZ-I 1'lerdeki senkronizasyonu, RZ darbe yapısıyla senkronizasyonu çözer; Manchester ve Differential Manchester ikisini birden çözer; bipolar tekniklerden AMI 1'leri, B8ZS ve HDB3 ise yapay bozulma kalıplarıyla ardışık 0'ları ele alır. Son olarak analog–dijital (PAM, nicemleme, PCM), dijital–analog (ASK, faz kaydırma, QAM, bit–baud ilişkisi, taşıyıcı sinyal) ve analog–analog (AM, FM, PM) kodlamaya kısaca değinildi. Hoca bu tekniklerin güncel olarak kullanıldığını, sonraki derste fiziksel katmanın kalanından veri bağı katmanına geçileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
