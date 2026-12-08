# Ders 1 Genişletilmiş Notu: Sinyaller, Kanal Kapasitesi ve Sinyal Kodlama Teknikleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. OSI Modelinden Sinyale
- 2. Analog ve Dijital, Periyodik ve Periyodik Olmayan Sinyaller
- 3. Analog Sinyalin Parametreleri ve Bilgi Taşıma
- 4. Bit Hızı ve Bit Aralığı
- 5. İletişimi Olumsuz Etkileyen Unsurlar
- 6. Veri Taşıma Kapasitesi: Nyquist, SNR ve Shannon–Hartley
- 7. Sinyal Kodlama Türleri
- 8. Dijital–Dijital Kodlama: Unipolar
- 9. Dijital–Dijital Kodlama: Polar (NRZ, RZ, Manchester)
- 10. Dijital–Dijital Kodlama: Bipolar (AMI, B8ZS, HDB3)
- 11. Analog–Dijital Kodlama: PAM, PCM ve Örnekleme
- 12. Dijital–Analog Kodlama: ASK, FSK, PSK, QAM
- 13. Analog–Analog Kodlama: AM, FM, PM
- 14. Ders Sonundaki Sorular

## 1. OSI Modelinden Sinyale

Hoca derse önceki haftayı hatırlatarak başladı. Ağ haberleşmesi katmanlı mimarilerle anlatılır. Bunlar arasında en kapsamlısı ve anlatması en kolay olanı OSI referans modelidir. Slaytta yedi katman sıralanmıştı (ekrandan, 00:10:00):

| No | Katman |
|---|---|
| 7 | Application Layer (Uygulama) |
| 6 | Presentation Layer (Sunum) |
| 5 | Session Layer (Oturum) |
| 4 | Transport Layer (Taşıma) |
| 3 | Network Layer (Ağ) |
| 2 | Data Link Layer (Veri bağı) |
| 1 | Physical Layer (Fiziksel) |

Gönderilecek mesaj uygulama katmanından başlayarak aşağı iner. Her katman paketin önüne kendi başlık (header) bilgisini ekler. Veri bağı katmanı ayrıca hata kontrolü için mesajın sonuna bir kuyruk (trailer) koyar. Alıcı tarafta mesaj aynı katmanlardan yukarı doğru açılır.

Paket bu şekilde hazırlandıktan sonra soru şudur: Karşı tarafa nasıl gönderilecek? Cevap sinyaldir. Bu haftanın konusu, sinyallerin nasıl kodlandığı (encode) ve alıcıda nasıl çözüldüğüdür (decode).

## 2. Analog ve Dijital, Periyodik ve Periyodik Olmayan Sinyaller

Temelde iki tür sinyal vardır: sürekli (continuous) sinyal ve ayrık (discrete) sinyal. Bunlara analog ve dijital de denir.

Sürekli sinyal zamanın her anı için tanımlıdır. Bir başlangıç ve bitiş noktası olabilir, ama bu iki nokta arasında genliği, frekansı ve fazı değişse de her an bir değeri vardır. Genlikte de süreklilik vardır; analog sinyal çok farklı genlik değerleri alabilir.

Ayrık sinyal daha çok dijital ortamlarda veri iletimi için kullanılır. Zamanın her anı için tanımlı değildir ve aldığı değerler birbirinden ayrık, bağımsız değerlerdir.

Analog ya da dijital, sinyaller ayrıca periyodik ve periyodik olmayan diye ikiye ayrılır (ekrandan, 00:15:00). Slaytta hem analog hem dijital için birer periyodik ve birer periyodik olmayan örnek çizilmişti:

- **Periyodik:** Belli bir zaman aralığında aynı dalga tekrar eder. Her periyotta aynı sinyal görülür.
- **Periyodik olmayan:** Belli bir sabit frekans yoktur. Frekans sıklaşıp seyrekleşebilir, genlik de değişebilir.

Periyodik bir sinyalle aktarılabilecek bilgi çok kısıtlıdır. Dijital tarafta periyodik bir sinyalle ancak "sinyal geliyor ya da gelmiyor" gibi bir bilgi ya da fazı kaydırılmış bir tekrar gönderilebilir. Oysa periyodik olmayan bir dijital sinyalle 1 ve 0'lar istenen sırayla gönderilebilir. Bu yüzden veri iletiminde periyodik olmayan yapılar kullanılır.

## 3. Analog Sinyalin Parametreleri ve Bilgi Taşıma

### 3.1 Basit ve karmaşık analog sinyal

Slaytta iki formül vardı (ekrandan, 00:20:00):

- Basit analog sinyal: $f(t) = A\sin(2\pi f t + \phi)$
- Karmaşık analog sinyal: $f(t) = \sum_{n=1,3,5,\dots}^{\infty} \frac{1}{n}\sin(2\pi n f t)$

Basit sinyal belirli bir periyodu, genliği ve frekansı olan bir sinüstür. Gerçekte kullanılan sinyaller ise farklı frekans ve genlikteki sinüslerin toplamı olarak yazılan daha karmaşık yapılardır. Hoca bu formülün yalnızca bir gösterim olduğunu, sinyalin karmaşık olması sayesinde daha zengin mesajlar taşıyabildiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Slayttaki tek harmoniklerin $1/n$ ağırlıklı toplamı, Fourier serisinde kare dalgayı veren seridir. Yani dijital bir kare dalga da aslında sonsuz sayıda sinüsün toplamı olarak düşünülebilir.

### 3.2 Genlik, frekans ve faz

Slaytta üç parametre birimleriyle listelenmişti (ekrandan, 00:20:00):

- **Genlik (amplitude, v):** volt (V), amper (A), watt (W). Sinyalin genliği volt, amper ya da watt değiştirilerek değiştirilir. Hoca 220 voltluk bir sinyalin 20 voltluk bir sinyale göre genlik ekseninde çok daha yüksek bir sinüs çizeceğini örnek verdi.
- **Frekans (f):** cycle, hertz (Hz). Sinyalin bir saniyede kaç kez tekrar ettiğidir. 10 Hz'lik bir sinyal bir saniyede aynı dalgayı 10 kez gösterir; 0,5 Hz ise bir saniyede dalganın yarısının gönderildiği anlamına gelir.
- **Faz ($\phi$):** derece (°) ya da radyan ($\pi$). Sinyalin başlangıç konumundaki kaymadır. Slaytta 0° ile başlayan ve 90° ($\pi/2$) ile başlayan iki sinüs çizilmişti.

Slayttaki tabloda frekans birimi arttıkça periyodun küçüldüğü gösterilmişti:

| Frekans | Zaman |
|---|---|
| Hz | s (saniye) |
| kHz | ms (milisaniye) |
| MHz | µs (mikrosaniye) |
| GHz | ns (nanosaniye) |
| THz | ps (pikosaniye) |

Frekans yükseldikçe tek bir darbe daha küçük bir zaman diliminde gönderilir.

### 3.3 Bilgi bu parametrelerle nasıl taşınır?

Hoca bir analog sinyale anlam yüklemenin yollarını anlattı. Dört farklı simgeyle iletişim kurulduğunu düşünelim. Bunu fazla yapabiliriz: sinüs 0°, 90°, 180° ya da 270° fazla başlayabilir ve alıcı her birini farklı bir simge olarak algılar. Aynısı frekansla da yapılabilir: aynı genlikteki dalgayı 0, 5, 10 ve 20 Hz'de göndermek dört farklı simge demektir. Slaytta frekans, genlik ve faz değişimine birer örnek dalga çizilmişti (ekrandan, 00:30:00).

> **Ders sonrası not:** Hoca 4 farklı faz ya da frekans için "$2^4 = 16$ karakter", 10 frekans için "$2^{10} = 1024$ farklı değer" dedi. Doğrusu, $M$ farklı simge bir sinyal aralığında $M$ farklı değer, yani $\log_2 M$ bit taşır. 4 simge 2 bit, 10 simge yaklaşık $\log_2 10 \approx 3{,}32$ bit taşır. Hoca dersin sonunda PSK ve QAM anlatırken doğru ilişkiyi kullandı (4 faz → 2 bit, 8 bileşim → 3 bit).

Ama hangi parametre değiştirilirse değiştirilsin, gönderilen sinyal karşıya gönderildiği gibi gitmez. Bakır kablonun çevresinde elektromanyetik alan oluşabilir, yakına yıldırım düşebilir, sıcaklık atomların titreşimini artırıp gürültüyü büyütebilir. Gürültüsüz bir hat yoktur. Bu yüzden kullanılan değerler birbirinden yeterince uzak seçilmelidir. Hoca 10, 9, 8 ve 7 Hz gibi birbirine çok yakın frekanslarla mesaj göndermenin "olmaz" olduğunu vurguladı; voltaj seviyeleri için de aynı şey geçerlidir.

**Soru:** Telgraf analog sinyale örnek verilebilir mi?
**Cevap:** Evet. Telgrafta hem gönderen hem okuyan taraf analog çalışır. Analogdan dijitale ve dijitalden analoga dönüşümler de derste ayrıca görülecek.

**Soru:** Örnekteki 0 Hz'lik sinyal nasıl olur?
**Cevap:** 0 Hz o anda hiç sinyal gönderilmemesi demektir. Alıcı ile gönderici senkron çalıştığı için alıcı o zaman diliminde belirli frekanslardan birini bekler; hiç sinyal gelmemesi de dört değerden biri olarak bir anlam taşır. Alıcı, gelen sinyal hatalı olsa bile onu beklediği değerlerden en çok benzediğine eşler.

**Soru:** Bu, önceki haftadaki genliği seviyelere bölme işlemine benziyor mu?
**Cevap:** Genlik ile frekans farklı şeylerdir; burada değiştirilen frekanstır.

Hoca analog sinyalin bilgi taşıma bakımından küçümsenmemesi gerektiğini de söyledi. Gramofon gibi pek çok cihaz analog çalışır ve kaydedilmiş bir sesi bütün inceliğiyle verir. Bilgisayar ortamında ise genelde haberleşmenin en az bir tarafı dijitaldir. Dijital sinyallerde genlik daha çok artı, eksi ve sıfır gibi üç seviyeyle sınırlı olduğundan, periyodik olmayan yapı kullanmak taşınan bilgiyi zenginleştirir.

## 4. Bit Hızı ve Bit Aralığı

Dijital sinyallere geçmeden iki kavram tanımlandı:

- **Bit hızı (bit rate):** Bir saniyede karşı tarafa aktarılan bit sayısı. Birimi bit/saniye (bps).
- **Bit aralığı (bit interval):** Tek bir bitin karşıya gönderilmesi için geçen süre. Birimi saniye.

Slayttaki çizimde bit aralığı, bir bitin zaman ekseninde kapladığı yer olarak gösterilmişti. Bit hızı için çizimde "6 bps" yazıyordu; hoca bunun yalnızca oransal bir gösterim olduğunu, çizimdeki aralığın gerçekten bir saniye olarak okunmaması gerektiğini söyledi.

## 5. İletişimi Olumsuz Etkileyen Unsurlar

Slayttaki "Elements that Negatively Affect Communication" başlığı altında şu yapı vardı (ekrandan, 00:45:00):

- Distortion (bozulma)
  - Attenuation (zayıflama), birimi dB; çözüm: yükseltme (amplifying), analogda nasıl?
  - Noise (gürültü): boşta bile var; thermal noise (atomik parçacıkların hareketi); impulse noise (rastgele elektromanyetik sinyal)
  - Cross talk (karışma)

### 5.1 Zayıflama ve yükseltme

Analog ya da dijital, kablolu ya da kablosuz, A noktasından B noktasına giden sinyal çıkıştaki gücüyle başlar ve varış noktasına yaklaştıkça zayıflar. Evdeki modeme yaklaştıkça Wi-Fi'nin güçlenmesi, uzaklaştıkça zayıflaması ya da baz istasyonuna uzaklığa göre çekimin değişmesi bunun örnekleridir. Sinyal yeterince uzağa giderse sonunda söner.

Zayıflamanın çözümü yükselteçlerdir (amplifier). Hoca bunu radyo yayını üzerinden anlattı. İstanbul'dan yapılan bir FM yayını doğrudan Trabzon'a ulaşamaz; arada bir röle istasyonu sinyali alır, yeniden güçlendirir ve gönderir. Polis telsizlerinin röleleri de aynı işi yapar.

Burada analog ve dijital arasındaki en önemli fark ortaya çıkar:

- **Analog sinyal** yükseltilirken, zayıflayana kadar içine aldığı gürültü de yükseltilir. Röle istasyonu civarında hafif cızırtıyla dinlenen radyo, son noktada güçlü ama cızırtısı da güçlü bir sinyal olarak gelir.
- **Dijital sinyal** de zayıflar ve yükseltilir. Ama dijital sinyalin alabileceği değerler (pozitif, negatif, sıfır) bilindiği için yükseltme sırasında sinyal gürültüden arındırılır.

> **Hocanın vurgusu:** Bugün dijital sinyali kullanmamızın en önemli sebebi budur. Analog sinyalin yükseltilmesi sırasında gürültü de yükseltilir, dijital sinyalin yükseltilmesi sırasında gürültüden arındırılır. Bu farkı unutmayın.

### 5.2 Gürültü

Gürültü, hatta hiç veri yokken bile vardır. 100 metrelik bir kabloyla iki taraf hiçbir şey alıp vermezken bile hatta gürültü olur. Bunun kaynakları hattı oluşturan atomlar ve dış ortamdır: üstünden geçen elektrik kablosu, altından geçen yüksek gerilim hattı, tepesinden geçen bir helikopter.

- **Isıl gürültü (thermal noise):** Atom ve atom altı parçacıkların hareketinden kaynaklanır. Sıcak havada atomlar daha çok titreşir ve gürültü artar.
- **Darbe gürültüsü (impulse noise):** Rastgele elektromanyetik sinyallerden kaynaklanır.

İkisi ayrı ayrı değil, aynı anda etkili olur; kablolu ve kablosuz kanallarda da vardır. Hoca, kapalı ortamda 50 metre çeken bir modemin röntgen ya da tomografi odası gibi yerlerde aynı performansı göstermeyeceğini örnek verdi. Sinyal gelse bile yolda bozulma olasılığı yüksektir. Bu durumda uygulama "mesaj hatalı geldi" demez; veri bağı katmanı kuyruktaki hata kontrolüyle paketin bozuk olduğunu görür ve paketi yeniden ister. Wi-Fi'nin "tam çekiyor" görünmesi ama bir mesajın çok geç gelmesi bundandır. Dalgaların hepsini yakalamak, verinin bozulmadan geldiğinin garantisi değildir.

### 5.3 Karışma (cross talk)

Karışma, aynı kanalda başka vericilerin de konuşmasıdır. Hoca bir fuar ya da yarışma alanını örnek verdi: yaklaşık 100 metreye 100 metrelik bir alanda 250 kadar kablosuz modem bulunur. Hepsi 2,4 GHz ya da 5 GHz'te yayın yapar; bu bantların alt kanallarının bir kısmı ülkelere göre düzenlemelerle yasaktır. Herkes aynı kanalı kullanınca modemin hemen yanında bile onunla iletişim kurulamaz.

Hocanın benzetmesi: Boş bir odada karşılıklı iki kişi rahatça konuşur. Aynı odada aynı ses frekansı ve genliğiyle konuşan 300 kişi olursa birbirlerini duyamazlar. Daha yüksek sesle, yani bağırarak konuşmak gerekir. Herkes bağırırsa bağırarak da anlaşılmaz. Aynı kanalı kullanan vericiler de böyle karışma oluşturur; sinyal zayıflar, hatta karşıya hiç ulaşamaz.

### 5.4 Gecikme ve yayılma

Gecikme de önemli bir bozulma kaynağıdır. Hoca bunu çok geç teslim edilen bir kargoyla benzetti. Ağda gecikme, örneğin bir çevrim içi oyunda karakterin hareketi ağdan gelen veriye bağlıysa takılma ve donmalara yol açar.

Yayılma (propagation), sinüs biçimli sinyalin iletim hattı üzerindeki hızıdır. Her altyapıda sinyal aynı hızla gönderilemez. Bu hız gönderen ve alan donanıma da bağlı olabilir, ama daha çok iletim hattıyla ilgilidir.

## 6. Veri Taşıma Kapasitesi: Nyquist, SNR ve Shannon–Hartley

Veriyi göndermek için kaç farklı genlik ya da kaç farklı frekans kullanmak gerekir? Belirli bir sürede ne kadar veri gönderilebilir? Bu sorular için iki formül verildi.

### 6.1 Nyquist teoremi

Nyquist teoremi birim zamanda gönderilebilecek veri miktarını verir (ekrandan, 00:50:00). Slayttaki formül $data_{vel} = 2HA = \log_2 V$ bit/s biçiminde yazılmıştı. Hoca formülde bir hata olduğunu söyleyip "A" harfinin yok sayılmasını istedi. Doğru biçim:

$$C = 2H\log_2 V \quad \text{bit/s}$$

- $H$: bant genişliği (band width). Kanalın hangi frekans aralığında veri gönderebildiğini gösteren altyapısal bir değerdir.
- $V$: ayrık voltaj sayısı (number of discrete voltages). Kaç farklı seviyede veri gönderildiğidir.

"$data_{vel}$" ifadesindeki "vel", velocity (hız) kısaltmasıdır. Bu formülde eksik olan şey gürültüdür; formül gürültüyü hiç hesaba katmaz. Bu yüzden Nyquist teoremi daha çok kaç farklı seviye gerektiğini hesaplamak için kullanılır.

**Soru:** Gürültü hızı etkiler mi?
**Cevap:** Evet. Gürültü sinyalle birlikte giderek hızı etkiler; nasıl etkilediği Shannon–Hartley formülünde görülür.

### 6.2 SNR

Gürültü desibel (dB) ile ölçülür. Sinyal–gürültü oranı (signal-to-noise ratio):

$$SNR_{dB} = 10\log_{10}\frac{S}{N}$$

Burada $S$ gönderilen sinyalin gücü, $N$ mevcut gürültünün gücüdür. SNR, sinyalin gürültüye oranının logaritmik bir ölçüsüdür.

### 6.3 Shannon–Hartley

Shannon ve Hartley gürültünün hıza etkisini formüle katar (ekrandan, 00:55:00):

$$C = H\log_2\left(1 + \frac{S}{N}\right) \quad \text{bit/s}$$

Birim yine bit/s'dir. Uygulamada şu yol izlenir:

1. Shannon–Hartley ile ulaşılabilecek veri hızına karar verilir.
2. Bu hız Nyquist formülüne eşitlenir ve kaç farklı ayrık voltaj seviyesi gerektiği bulunur.

İki formülde de $H$ aynı olduğu için sadeleşir. Elimizde $S/N$ varsa $V$ bulunur; $V$ varsa $S/N$ bulunur.

### 6.4 Örnek: 24 dB'lik kanal

Hoca, "yazılı sınav olsaydı soracağımız örneklerden biri" dediği bir soruyu tahtada çözdü (ekrandan, 01:00:00 ve 01:05:00). Bant genişliği 3–4 kHz olan bir kanalda SNR 24 dB'dir. Elde edilebilecek en yüksek hız ve kullanılabilecek ayrık seviye sayısı nedir?

**Adım 1, $S/N$:**

$$10\log_{10}\frac{S}{N} = 24 \;\Rightarrow\; \log_{10}\frac{S}{N} = 2{,}4 \;\Rightarrow\; \frac{S}{N} = 10^{2{,}4} \approx 251$$

**Adım 2, Shannon–Hartley:**

$$C = H\log_2(1 + 251) = H\log_2 252$$

Hoca yaklaşık hesap için 252 yerine 256'yı düşündürdü: $\log_2 256 = 8$. Böylece $C \approx 8H$ bit/s. $H$ sadeleşeceği için parametrik bırakıldı; tahtada $H$ üstüne "1000" yazılıp $C \approx 8000$ bps (8 kbps) olduğu not edildi.

**Adım 3, Nyquist:**

$$2H\log_2 V = 8H \;\Rightarrow\; \log_2 V = 4 \;\Rightarrow\; V = 2^4 = 16$$

Sonuç: en fazla 16 ayrık voltaj seviyesi kullanılmalıdır.

Python ile kontrol: $10^{2{,}4} = 251{,}19$, $\log_2 252{,}19 = 7{,}98$; $C/(2H) = 3{,}99$ olduğundan $V = 2^{3{,}99} \approx 15{,}9$, yani yuvarlanmış sonuç 16'dır.

> **Ek bilgi (derste anlatılmadı):** 3 kHz ile 4 kHz arasındaki bir kanalın bant genişliği, büyük olasılıkla aralığın genişliği olan $4 - 3 = 1$ kHz alınır. Hocanın tahtaya yazdığı 1000 Hz bu değere karşılık gelir. Hoca, soru yazanların bazen 4,2 kHz gibi değerler vererek öğrencinin bu değeri yanlış kullanmasını bekleyebileceğini söyledi.

**Soru:** Bant genişliğini neden 1000 aldık?
**Cevap:** Bant genişliği konusu ayrıca işlenecek. Bu soruda $H$ iki tarafta da bulunduğu için sadeleşir; 16 sonucu $H$ bilinmeden de bulunur.

**Soru:** Biri gürültülü, biri gürültüsüz iki formülü nasıl birbirine eşitleyebiliyoruz?
**Cevap:** Bu bir yaklaşımdır ve teamül hâline gelmiştir. Gürültülü formülle hız hesaplanıp gürültüsüz formülle eşleştirilince, gürültüsüz formülden çıkan seviye sayısı kullanılabilecek en büyük seviye sayısını verir: "en fazla 16 seviyeyle çalış" demektir. Bir tarafta ayrık voltaj sayısı, öbür tarafta aynı yerde gürültü vardır; böylece gürültünün seviye sayısına etkisi bulunur. Gürültü iki tarafta da olsaydı ($x + 2 = x + 7$ gibi) sadeleştirip bir sonuç çıkarmak mümkün olmazdı.

**Soru:** SNR, sinyal–gürültü oranı mıdır?
**Cevap:** Evet. Signal-to-noise ratio, sinyalin gürültüye bölümünün logaritmik ifadesidir ve birimi desibeldir.

## 7. Sinyal Kodlama Türleri

Veri iletişiminde bir gönderen ve bir alıcı vardır. Bunlar şehirler kadar uzak olmak zorunda değildir; bir işlemcinin çekirdekleri arasında da veri iletişimi protokolleri kullanılır. İki uçta hangi sinyal türünün kullanıldığına göre kodlama değişir (ekrandan, 01:50:00):

- **Dijital–dijital:** Bilgisayar–yazıcı. Bilgisayar veriyi dijital işler ve yazıcıya (örneğin paralel porttan) dijital olarak gönderir.
- **Analog–dijital:** Mikrofon–bilgisayar. Analog mikrofondan alınan değerler kanalda bir noktada analog–dijital dönüştürücüyle dijitale çevrilir.
- **Dijital–analog:** Bilgisayar–iletişim hatları. Bilgisayar veriyi dijital gönderir ama veri analog altyapılı bir hattan (örneğin eski çevirmeli telefon hatları) analog olarak taşınır.
- **Analog–analog:** Radyo yayını. Verici antenden analog yayın yapılır, arabadaki anten analog alır ve hoparlörden dinlenir.

## 8. Dijital–Dijital Kodlama: Unipolar

Dijital–dijital iletişim üç gruba ayrılır: unipolar, polar ve bipolar. Hoca, NRZ, Manchester, Differential Manchester gibi terimlerin her birinin duyulduğunda akılda canlanması gerektiğini, anlaşılmayan yerlerde kaydın tekrar izlenmesini istedi.

Unipolar kodlamada (ekrandan, 01:55:00) 1 için pozitif bir voltaj gönderilir, 0 için hiç voltaj gönderilmez. Slayttaki örnekte $1\,0\,1\,1\,0\,1$ dizisi, 1'lerde yüksek, 0'larda sıfır seviyesiyle çizilmişti. Uygulaması en basit yöntemdir, ama slaytta da yazdığı gibi iki ana sorunu vardır:

- **DC bileşen:** Mesajda 1 ve 0'ların yaklaşık eşit sayıda olduğunu varsayalım. Gönderilen sinyalin ortalaması alındığında sonuç yine pozitif bir gerilimdir. Hoca bunu ışığı çok hızlı açıp kapamaya benzetti: ışık tam sönmeden tekrar yanar. Bu ortalama pozitif gerilim bir gürültü gibi davranır.
- **Senkronizasyon:** Veri 0 ile başlıyorsa, hiç veri gelmemesi ile 0 gelmesi birbirinden ayırt edilemez. Bir bit hatalı gelirse alıcının nereden senkronize olacağı belirsizleşir.

Kısacası unipolar, uygulaması basit ama hataya çok açık, senkronizasyon için yetersiz bir yöntemdir.

## 9. Dijital–Dijital Kodlama: Polar (NRZ, RZ, Manchester)

Polar kodlamada hem pozitif hem negatif voltaj kullanılır. Slayttaki üç ana tür (ekrandan, 02:35:00):

- Non Return to Zero (NRZ): NRZ-L (Level) ve NRZ-I (Inverted)
- Return to Zero (RZ)
- Biphase ("Best Digital2Digital Technique"): Manchester ve Differential Manchester

### 9.1 NRZ-L

NRZ-L'de 0 için sıfır voltaj yerine negatif bir voltaj gönderilir. Pozitif seviye 1, negatif seviye 0'dır; iki seviyenin genliği eşittir. Burada 0 V herhangi bir anlam taşımaz.

Unipolara göre en önemli avantaj DC bileşenin ortadan kalkmasıdır. 1 ve 0'lar eşit sayıdaysa ortalama sıfıra yakın olur. Ama senkronizasyon sorunu sürer.

### 9.2 NRZ-I

NRZ-I'da bitin değeri seviyeden değil, seviyenin değişip değişmemesinden anlaşılır. Slayttaki $1\,0\,1\,1\,0\,1$ dizisinin çizimi (ekrandan, 02:10:00) şu kuralı gösterir: 1 geldiğinde seviye tersine döner, 0 geldiğinde aynı kalır. Çizimde başlangıç seviyesi negatiftir:

| Bit | 1 | 0 | 1 | 1 | 0 | 1 |
|---|---|---|---|---|---|---|
| Seviye | + | + | − | + | + | − |

Hoca bu çizimi ilk yorumlarken karıştırdı; bir öğrencinin açıklamasıyla doğru kural netleşti.

**Soru (öğrencinin açıklaması):** Bir geldiğinde sinyal tam olarak karşı seviyeye geçiyor, sıfır geldiğinde hiçbir değişiklik olmuyor; böyle mi okumalıyız?
**Cevap:** Evet, doğru. Bu NRZ-I türünde 0 geldiği her durumda aynı seviye korunur, 1 geldiğinde değişir. Sürekli bir iniş çıkış görülüyorsa arka arkaya 1'ler geliyor demektir.

NRZ-I, ardı ardına çok sayıda 1 içeren mesajlarda NRZ-L'de oluşacak DC bileşeni engellemek için kullanılır. İki taraf aynı kodlamayı kullanmalıdır: biri NRZ-L, diğeri NRZ-I kullanırsa birbirlerini anlayamazlar.

**Soru:** İlk bit her zaman 1 mi olmalı?
**Cevap:** Hayır. Mesaj gönderilmeden önce iki taraf el sıkışma (handshaking) ile senkronize olur. Gönderilen sinyaller bir taşıyıcı (carrier) sinyal üzerinde gider. Ayrıntısı sonraki haftalarda işlenecek.

**Soru:** NRZ'de neden DC bileşene dikkat ediyoruz?
**Cevap:** Unipolarda 1'in anlamı pozitif gerilimdir. DC bileşenin genliği gönderilen pozitif genlikten düşüktür, ama sinyal göndericiden uzaklaştıkça zaten zayıflar. Alıcı, gelen düşük seviyenin uzaklıktan mı yoksa DC bileşenden mi kaynaklandığını ayırt edemez; bu bir gürültü etkisi yaratır.

### 9.3 RZ

RZ (Return to Zero) NRZ-L'ye benzer. Farkı, her bitin süresinin ikinci yarısında sinyalin sıfır voltaja dönmesidir (ekrandan, 02:25:00). 1 için bit süresinin ilk yarısında pozitif, 0 için negatif voltaj gönderilir; ardından ikinci yarıda sıfıra inilir. Buradaki sıfır, unipolardaki gibi "bit değeri 0" anlamına gelmez; yalnızca senkronizasyona yardım eder. NRZ'de uzun bir 1 dizisi tek bir düz seviye olarak görünürken RZ'de her bitte sıfıra inip tekrar çıkıldığı için bitlerin sınırları belirginleşir.

### 9.4 Manchester

Biphase yöntemlerde her bitin ortasında bir faz (yön) değişimi vardır. NRZ yöntemleri senkronizasyonu sağlamakta yetersizdir; biphase yöntemler bunda daha etkilidir.

Manchester'da:

- 1: bit süresinin ortasında negatiften pozitife geçiş,
- 0: bit süresinin ortasında pozitiften negatife geçiş.

Hoca bunun bir bakıma NRZ-L'ye faz eklenmiş hâli olduğunu söyledi.

### 9.5 Differential Manchester

Differential Manchester'da da her bitin ortasında bir geçiş vardır, ama bitin değeri geçişin yönünden değil, yönün bir önceki bite göre değişip değişmemesinden anlaşılır. NRZ-L ile NRZ-I arasındaki ilişki Manchester ile Differential Manchester arasında da vardır.

Slayttaki $1\,0\,1\,1\,0\,1$ dizisinin çizimi (ekrandan, 02:30:00) şöyle okunur:

| Bit | 1 | 0 | 1 | 1 | 0 | 1 |
|---|---|---|---|---|---|---|
| Orta geçiş | − → + | − → + | + → − | − → + | − → + | + → − |
| Yön | başlangıç | aynı | değişti | değişti | aynı | değişti |

Kural: 1 geldiğinde geçişin yönü bir öncekine göre tersine döner, 0 geldiğinde aynı kalır. Hoca çizimlerdeki bit aralıklarının eşit olmadığı izlenimini verebileceğini, ama hepsinin aynı uzunlukta olduğunu belirtti.

Hocaya göre bu yöntemlerin amacı DC bileşeni en aza indirmek ve senkronizasyonu artırmaktır. Yapılan deneylerde, zayıflama ve gürültü altında sinyalin pozitif mi negatif mi olduğunu yakalamaktansa pozitiften negatife ya da negatiften pozitife değiştiğini yakalamanın daha etkili olduğu görülmüş; Manchester bu yüzden geliştirilmiş.

> **Ek bilgi (derste anlatılmadı):** Ders kitaplarında Differential Manchester çoğunlukla "0 için bit başında geçiş var, 1 için yok" diye tanımlanır. Bu, hocanın anlattığı "1 geldiğinde orta geçişin yönü değişir, 0 geldiğinde aynı kalır" kuralıyla aynı dalga biçimini verir.

**Soru:** İlk bitin geçiş yönüne nasıl karar veriyoruz?
**Cevap:** Mesaj, çizimdeki $t$ anında gönderilmeye başlar. Ondan önce alıcı ile gönderici bir sinyal üzerinden haberleşip senkron konuma geçer; gönderici bir süre hep aynı sinyali gönderir ve alıcının alıp almadığına bakar. Bu el sıkışma işlemleri ayrı bir haftada ayrıntılı anlatılacak.

## 10. Dijital–Dijital Kodlama: Bipolar (AMI, B8ZS, HDB3)

Bipolar kodlamada üç seviye vardır ve hepsi anlam taşır (ekrandan, 02:50:00):

- 0 V → 0
- $+$ ya da $-$ → 1

Unipolarda pozitif ve sıfır, polarda pozitif ve negatif varken bipolarda pozitif, negatif ve sıfırın üçü de kullanılır. Hoca bu yöntemlerin hatalarla ilgili bazı noktalarda çözüm ürettiğini söyledi.

### 10.1 AMI (Alternate Mark Inversion)

AMI'de 0 geldiğinde voltaj her zaman sıfırdır. 1 geldiğinde voltaj pozitif ya da negatif olabilir; hangisinin olacağına bir önceki 1 karar verir. Bir önceki 1 pozitifse bu 1 negatif, negatifse pozitif gönderilir. Hocanın örneğinde $+, 0, -, +, 0, -$ gönderimi $1\,0\,1\,1\,0\,1$ anlamına gelir.

### 10.2 B8ZS

AMI'de uzun 0 dizilerinde hattan hiçbir şey geçmez. Ama alıcının, bu "hiçbir şey"in bir mesaj olduğunu ve göndericinin hâlâ orada olduğunu anlaması gerekir. B8ZS, ardı ardına 8 sıfır gönderileceği zaman bu sıfırların yerine bilinçli olarak kural dışı darbeler koyar. Slaytta bunlar "Corruption" diye işaretlenmişti (ekrandan, 02:40:00):

| Önceki darbe | Gönderilecek | Kodlanmış hâli |
|---|---|---|
| $+$ | 0 0 0 0 0 0 0 0 | 0 0 0 + − 0 − + |
| $-$ | 0 0 0 0 0 0 0 0 | 0 0 0 − + 0 + − |

Mantık şöyledir: Üç sıfırdan sonra son darbeyle aynı işaretli bir darbe gelir. AMI kuralına göre 1 olsaydı işaretinin zıt olması gerekirdi; aynı işaretli olduğu için alıcı bunun 1 olamayacağını anlar. Hemen ardından zıt işaretli bir darbe bu ihlali kapatır. Bir sıfır boş bırakılır ve aynı ihlal ikinci kez yapılır. Bu sayede sürekli sıfır gönderilirken bile alıcıyla senkronizasyon korunur.

> **Ek bilgi (derste anlatılmadı):** B8ZS'nin standart açılımı "Bipolar with 8-Zero Substitution"dır (slaytta "Synchronizing" yazıyordu). Kitaplarda bu desen $000VB0VB$ diye gösterilir. $V$ (violation) son darbeyle aynı işaretli, kuralı bozan darbedir; $B$ (bipolar) ise AMI kuralına uyan, zıt işaretli darbedir.

Slaytta bu kural bir mesaj üzerinde gösterildi (ekrandan, 02:45:00). Çözümü bölüm sonundaki örnek sorudadır.

**Soru:** 8 sıfır gönderdiğimizde her seferinde bu düzen mi kullanılıyor: üç sıfır, açma kapama, bir sıfır, tekrar açma kapama?
**Cevap:** Evet, sıfırlar slaytta gösterilen şekilde bozulur. Gönderici paketi bir bütün olarak ele aldığı için kaç sıfırın ardı ardına geleceğini göndermeden önce bilir. Örneğin 12 ardışık sıfırda gruplamanın nasıl yapılacağı gibi sorular da bu yüzden önceden çözülür.

**Soru:** "Corruption" yazan darbeler bilerek mi yapılıyor?
**Cevap:** Evet. Bu yöntemler hep bir öncekinin eksiğini kapatmak için geliştirildi. Manchester ve Differential Manchester 1'ler için senkronizasyon sağlar, ama sürekli 0 gönderilirken senkronize olunamaz. B8ZS'de 8'li sıfır grubu bu şekilde kodlandığı için sürekli 0 gönderilirken de senkronizasyon korunur.

### 10.3 HDB3

HDB3 (High Density Bipolar 3) aynı fikri ardı ardına 4 sıfır gönderildiği durum için uygular (ekrandan, 02:50:00). Hangi desenin kullanılacağı, son darbenin işaretine ve son dönüştürmeden bu yana gönderilen 1'lerin sayısına bağlıdır:

| Son dönüştürmeden beri 1 sayısı | Önceki darbe | Gönderilecek | Kodlanmış hâli |
|---|---|---|---|
| tek | $+$ | 0 0 0 0 | 0 0 0 + |
| tek | $-$ | 0 0 0 0 | 0 0 0 − |
| çift | $+$ | 0 0 0 0 | − 0 0 − |
| çift | $-$ | 0 0 0 0 | + 0 0 + |

Hoca HDB3'ün ayrıntılarını öğrencilerin kendilerinin incelemesini istedi. B8ZS daha çok Kuzey Amerika'da, HDB3 ise Avrupa'da ve bazı Uzak Doğu ülkelerinde kullanılır. Bilgisayar açısından kodlama zor değildir; hazır bir arama tablosuna (lookup table) bakılarak yapılır.

## 11. Analog–Dijital Kodlama: PAM, PCM ve Örnekleme

### 11.1 PAM ve PCM

Analog bir sinyali dijital olarak göndermek için önce PAM (Pulse Amplitude Modulation) yapılır: analog sinyal, genlikleri farklı ayrık darbelere bölünür. Ardından her darbe için kuantalama (quantization) yapılır, yani darbenin genliği belirli bir tamsayı seviyeye yerleştirilir. Buna PCM (Pulse Code Modulation) denir.

Slayttaki PCM çiziminde seviyeler $-127$ ile $127$ arasındaydı; eksende $\pm 32$, $\pm 64$ ve $\pm 127$ işaretlenmişti (ekrandan, 02:55:00). Değerler 8 bitle gösterilecekse ilk bit işaret biti olur, kalan 7 bit $2^7 = 128$ seviye (0–127) verir. İstenirse seviyeler 0–255 arasında da tanımlanabilir ya da daha çok bit kullanılabilir.

Örneğin bir darbenin değeri 12 olsun. Dijital taraf 12'yi doğrudan değil, 1 ve 0'lar hâlinde anlar; bu yüzden 12 onluk tabandan ikilik tabana çevrilir ve öyle gönderilir. Akış şöyledir:

1. Analog sinyalden darbeler alınır (PAM).
2. Analog sinyal kaldırılır, darbelerin kuantası alınır; her darbenin artık 17, 42, 61 ya da negatif gibi sayısal bir değeri vardır.
3. Her değer ikilik tabana çevrilir.
4. Bu bitler daha önce görülen dijital kodlama yöntemlerinden biriyle karşıya gönderilir.

Ayrık seviye sayısı ne kadar fazlaysa elde edilen sinyal analog sinyale o kadar çok benzer. Hoca bunu bir müzik uygulamasında yüksek kalite seçildiğinde sesin daha gerçekçi gelmesine benzetti: değerler 8 bit yerine 10, 12 ya da 16 bitle gösterilir, ama aynı uzunluktaki parça daha çok yer kaplar.

> **Ders sonrası not:** Hoca bu örnekte seviye sayısını artırmayı "sampling frekans" ya da "sampling kat sayısı" diye adlandırdı. Her örneğin kaç bitle gösterildiği bit derinliği (kuantalama çözünürlüğü) ile ilgilidir. Örnekleme frekansı ise saniyede kaç örnek alındığıdır; bir sonraki başlıktaki Nyquist kuralı onunla ilgilidir.

### 11.2 Nyquist örnekleme kuralı

Nyquist teoremine göre örnekleme frekansı, gönderilen sinyaldeki en yüksek frekans bileşeninin iki katı olmalıdır. Sinyal 1 kHz ile 4 kHz arasında değişiyorsa en yüksek bileşen 4 kHz olduğu için saniyede 8000 örnek alınmalıdır. En yüksek bileşen 5 kHz olsaydı 10000, 3 kHz olsaydı 6000 örnek gerekirdi.

## 12. Dijital–Analog Kodlama: ASK, FSK, PSK, QAM

### 12.1 ASK, FSK ve PSK

Dijital veri analog olarak gönderileceğinde dersin başında konuşulan üç parametre anahtar olarak kullanılır (ekrandan, 03:00:00):

- **ASK (Amplitude Shift Keying):** Farklı genlikler farklı veriler demektir.
- **FSK (Frequency Shift Keying):** Farklı frekanslar farklı veriler demektir.
- **PSK (Phase Shift Keying):** Genlik ve frekans sabit kalır, faz değişir. Faz 0°, 90°, 180°, 270° ya da istenirse 45° gibi değerlerden başlayabilir.

Slayttaki PSK açıklaması: "ASK gibi dış ortamın eklediği voltajlardan ve FSK gibi bant genişliği sorunlarından etkilenmez." Genlik değiştirildiğinde, örneğin kabloya metal bir cisim çarptığında genlik artıp azalabilir. Frekans tabanlı yöntemler bant genişliğinden etkilenir; bant genişliği küçükse kullanılabilecek farklı frekans sayısı da azdır. PSK'de yalnızca faz farkı anlam taşıdığı için bu sorunlar daha az etkilidir. Hoca bunun dijital kodlamadaki "seviye yerine geçişin anlam taşıması" fikrine benzediğini söyledi.

Hocanın PSK örneği: 4 faz kullanılırsa her faz 2 bitle gösterilir ($2^x = 4 \Rightarrow x = 2$):

| Faz | Bitler |
|---|---|
| 0° | 00 |
| 90° | 01 |
| 180° | 10 |
| 270° | 11 |

Slayttaki çizimde her biri "1 Bit" ve "1 Baud" olarak işaretlenmiş altı aralık vardı.

<!-- BELİRSİZ: Hocanın PSK çizimi üzerinden okuduğu bit dizisi altyazıda net değil ("bir sıfır bir sıfır bir sıfır bir sıfır sıfır"); çizimdeki faz değişimlerinden bit dizisi kesin çıkarılamadı. -->

### 12.2 QAM

QAM (Quadrature Amplitude Modulation) faz ve genliğin birleşimidir. PSK'de yalnız faz, ASK'de yalnız genlik değişirken QAM'de ikisi birlikte değişir. Hocanın örneği: 2 genlik seviyesi ve 4 faz (0°, 90°, 180°, 270°) kullanılırsa $4 \times 2 = 8$ farklı bileşim olur. $2^x = 8 \Rightarrow x = 3$ olduğu için tek bir sinyalle 3 bit gönderilir. 4 genlik ve 4 faz ile 16'lık, daha fazlasıyla 32'lik ya da 256'lık yapılar da kurulabilir.

### 12.3 Taşıyıcı sinyal, bit hızı ve baud hızı

Slaytta iki kavram ve bir tablo vardı (ekrandan, 03:05:00):

- **Taşıyıcı sinyal (carrier signal):** Veri gönderilmeye başlamadan önce iki tarafın senkronize olmasını sağlar. Ayrıntısı sonraki haftalarda işlenecek.
- **Bit hızı ve baud hızı:** Bit hızı saniyede gönderilen bit sayısı, baud hızı saniyede gönderilen sinyal (simge) sayısıdır. Bit hızı ≥ baud hızı.

| Kodlama tekniği | Birim | Baud hızı | Bit hızı | Bit/Baud |
|---|---|---|---|---|
| ASK, FSK, 2PSK | Bit | N | N | 1 |
| 4PSK, 4QAM | Dibit | N | 2N | 2 |
| 8PSK, 8QAM | Tribit | N | 3N | 3 |
| 16QAM | Quadbit | N | 4N | 4 |
| 32QAM | Pentabit | N | 5N | 5 |
| 64QAM | Hexabit | N | 6N | 6 |
| 128QAM | Septabit | N | 7N | 7 |
| 256QAM | Octabit | N | 8N | 8 |

Tek bir sinyal 3 bit taşıyorsa baud 1 ama gönderilen bit 3'tür. Her sinyalde bir bit gidiyorsa bit hızı baud hızına eşittir, ama genelde böyle olmaz. 256QAM'de $2^8 = 256$ farklı durumu göstermek için her sinyal 8 bit taşır; baud hızı 1 iken bit hızı 8 olur.

## 13. Analog–Analog Kodlama: AM, FM, PM

Son olarak analogdan analoğa iletim üç gruba ayrıldı (ekrandan, 03:10:00):

- **FM (Frequency Modulation):** Radyoda FM'de gönderilen sinyalin genliği sabittir; konuşmacının sesi ve müzik frekanstaki değişimlerle algılanır.
- **AM (Amplitude Modulation):** Genlik değiştirilir. Hocaya göre AM'de sinyal zamanla FM'e göre daha az zayıflar ve daha uzak mesafelere ulaşır; yurt dışından Türkiye'deki radyoları dinlemek isteyenler bu yüzden AM'e geçer.
- **PM (Phase Modulation):** Faz değiştirilir.

**Soru:** FM'de ve AM'de mesafeden söz ettik. PM'de mesafe nasıldır?
**Cevap:** PM'de genlik ve frekans sabit seçilir. Yayının ne kadar büyük bir alana yapılacağına göre dalga boyu belirlenir, sonra o dalga boyunu gönderebilecek güçte bir anten gerekir. Hem çok uzağa hem yüksek frekansla göndermek pahalıdır, ama askerî projelerde yapılır. Radyolarda PM çok kullanılmaz.

## 14. Ders Sonundaki Sorular

**Soru:** Unipolar ve polar kodlamadaki DC bileşen tam olarak nasıl bir hatadır?
**Cevap:** Hoca ekranda bir unipolar sinyal çizdi: voltaj ya var ya yok. Gönderilen sinyalde voltaj ya pozitif ya sıfırdır; ortalaması alındığında sıfırın üzerinde bir seviye oluşur. Bu seviyeye DC bileşen denir. Sinyal göndericiden uzaklaştıkça zayıfladığı için alıcı, gelen değerin zayıflamış veri mi yoksa DC bileşen mi olduğunu ayırt edemez; uzaklaştıkça hata artar. Bu etkiyi gidermek için negatif voltajlar da kullanılır (polar kodlama).

**Soru:** Kablosuz denince analog mu anlamalıyız? Wi-Fi'de dijital aktarım olabilir mi?
**Cevap:** Hayır, kablosuz analog demek değildir. Televizyon yayını eskiden analogdu; karasal yayın denen dijital yayına geçildi. Bugün antenler veriyi dijital alabiliyor, ama veri hâlâ analog da gönderilebilir. Hocanın örneğinde, bir robotun kamerasından alınan görüntü analog gönderilmek istendiğinde robotun üzerinde ve alıcı tarafta birbirini görmesi gereken yönlü çanak antenler kullanılır. Kısacası kablosuz denince yalnız analog akla gelmemeli, ama analogun hiç kullanılmadığı da düşünülmemelidir.

**Soru:** Bu yöntemlerden standart olarak kullanılan var mı, örneğin fiber optikte?
**Cevap:** Bu sonraki haftalarda daha iyi görülecek. Yöntemleri yalnız veri aktarımı üzerinden anlamak yetmez; nasıl senkronize oldukları ve taşıyıcı sinyalin nasıl olduğu da görülmelidir.

## Örnek Sorular

### Soru 1 (ekrandan, 01:00:00)

3 kHz–4 kHz aralığındaki bir iletim kanalında SNR değerinin 24 dB olduğu bilindiğine göre, elde edilebilecek en yüksek hız ve iletimde kullanılabilecek ayrık seviye sayısı nedir?

**Çözüm (derste verildi, ekrandan, 01:05:00):**

$$10\log_{10}\frac{S}{N} = 24 \;\Rightarrow\; \frac{S}{N} = 10^{2{,}4} \approx 251$$

$$C = H\log_2(1 + 251) = H\log_2 252 \approx 8H \text{ bit/s}$$

$H \approx 1000$ Hz alınırsa $C \approx 8000$ bit/s olur.

$$2H\log_2 V = 8H \;\Rightarrow\; \log_2 V = 4 \;\Rightarrow\; V = 16$$

En fazla 16 ayrık seviye kullanılır. (Python ile kontrol: $\log_2 252{,}19 = 7{,}98$, $V \approx 15{,}9 \approx 16$.)

### Soru 2 (ekrandan, 02:45:00)

$1\,1\,0\,0\,0\,0\,0\,0\,0\,0\,0\,1\,0\,1\,0$ bit dizisi B8ZS ile nasıl kodlanır? İlk 1 pozitif darbeyle gönderilmiştir.

**Çözüm (derste verildi):**

- İlk iki 1, AMI kuralıyla $+$ ve $-$ olur.
- Ardından gelen 9 sıfırın ilk 8'i B8ZS ile değiştirilir. Son darbe $-$ olduğundan desen $0\,0\,0\,-\,+\,0\,+\,-$ olur.
- Kalan dokuzuncu sıfır 0 V gönderilir.
- Sonraki 1, son darbe ($-$) ile zıt işaretli olarak $+$ gönderilir. Sonra 0 V, sonraki 1 için $-$ ve son bit için 0 V gelir.

| Bit | 1 | 1 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 1 | 0 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Sinyal | + | − | 0 | 0 | 0 | − | + | 0 | + | − | 0 | + | 0 | − | 0 |

Bu sonuç slayttaki dalga biçimiyle aynıdır ve Python ile yazılan küçük bir B8ZS kodlayıcıyla da doğrulandı.

## Dersin Toparlaması

Bu derste OSI katmanlarında paketlenen verinin fiziksel ortamda sinyal olarak nasıl taşındığı ele alındı. Analog ve dijital sinyaller, genlik–frekans–faz parametreleri, bit hızı ve bit aralığı tanımlandı. Zayıflama, gürültü, karışma, gecikme ve yayılma gibi bozulma kaynakları anlatıldı; analog sinyalin yükseltilirken gürültüyü de büyüttüğü, dijital sinyalin ise gürültüden arındırılarak yeniden üretilebildiği vurgulandı. Nyquist ve Shannon–Hartley formülleri birlikte kullanılarak gürültülü bir kanalın hızı ve gereken seviye sayısı hesaplandı.

Dersin ikinci yarısında dört kodlama türü işlendi: dijital–dijitalde unipolar, polar (NRZ-L, NRZ-I, RZ, Manchester, Differential Manchester) ve bipolar (AMI, B8ZS, HDB3) yöntemler; analog–dijitalde PAM, PCM ve Nyquist örneklemesi; dijital–analogda ASK, FSK, PSK, QAM ile bit ve baud hızı; analog–analogda AM, FM ve PM. Hoca, alıcı ile vericinin veri göndermeden önce nasıl senkronize olduğunu (el sıkışma ve taşıyıcı sinyal) sonraki haftalarda ayrıntılı işleyeceklerini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
