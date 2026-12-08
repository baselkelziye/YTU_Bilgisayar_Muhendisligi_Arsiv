# Ders 11 Genişletilmiş Notu: DAC ve ADC Dönüştürücüler (DAC0830, ADC0804) ve Kesmelere Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Analog ve Dijital Sinyaller
- 3. Binary Weighted DAC
- 4. R/2R Ladder DAC
- 5. DAC0830 Entegresi
- 6. DAC Örneği: Testere Dişi Sinyal
- 7. ADC Yöntemleri: Parallel ve Ramp ADC
- 8. ADC0804 Entegresi ve Örnek Kod
- 9. Proteus Uygulamaları
- 10. Kesmelere Giriş
- 11. Kesme Vektör Tablosu
- 12. Kesme İşleminin Adımları ve Bayraklar
- 13. Donanımsal Kesmeler: NMI ve INTR
- Örnek Sorular

## 1. Dersin Planı

Bu derste sinyal sistemleri arasındaki dönüşümler işlendi: dijital bir sinyali analog sinyale (DAC) ve analog bir sinyali dijital sinyale (ADC) çevirmek. Önce bu iki işin elektronik olarak en basit hangi devrelerle yapıldığı mantık düzeyinde anlatıldı, sonra iki entegre (DAC0830 ve ADC0804) üzerinden mikroişlemciyle bağlantı ve örnek kodlar gösterildi. Dersin sonunda bir sonraki haftanın konusu olan kesmelere (interrupt) giriş yapıldı.

Slayttaki konu listesi (ekrandan, 00:05:00):

- DAC (digital to analog converter): binary weighted DAC, R/2R ladder DAC, DAC entegresi DAC0830, DAC örneği.
- ADC (analog to digital converter): parallel ADC, ramp converter ADC, ADC entegresi ADC0804, ADC örneği.

## 2. Analog ve Dijital Sinyaller

Analog sinyal, zaman ekseninde sürekli (continuous) olarak değişen sinyaldir. Günlük hayatta fiziksel olarak ölçtüğümüz değerler hep analogdur. Hoca bunu oda sıcaklığıyla anlattı: "23 derece" deriz, ama o anda değer aslında 23,332 gibi bir şeydir ve bir milisaniye sonra yine değişir. Gerçekten saf analog bir sinyalle çalışacaksak belli bir değerde sabitleme yapamayız.

Mikroişlemci gibi sistemlerimiz ise dijitaldir. Analog bir sinyal üzerinde işlem yapmak için onu dijital ortama taşımamız, yani ayrık (discrete) hale getirmemiz gerekir. Her nano ölçekli gerilim değişimini izlemek yerine belli bir örnekleme aralığında değeri sabitleriz; buna kuantalama (quantize) denir. Bu işi ADC devreleri yapar.

### 2.1 Sensörden fana: örnek akış

Slayttaki blok diyagram (ekrandan, 00:10:00) şu sırayı gösterir:

```text
Fiziki Dünya --Sıcaklık (analog)--> Transducer --Elektriksel (analog)--> ADC
ADC --Elektriksel (dijital)--> µP
µP --İşlenmiş Veri (elektriksel-dijital)--> DAC
DAC --Elektriksel (analog)--> Transducer --Fan Hızı (analog)--> Fiziki Dünya
```

Termometre gibi bir sensör (transducer), sıcaklığı yine analog olan bir elektriksel sinyale çevirir. Örneğin bir sensörde 23 dereceye 12,2 V karşılık gelirken başka bir sensörde yapısına göre farklı bir gerilim karşılık gelebilir. Sıcaklık 23,3, 23,37 diye değiştikçe sensör çıkışı da 12,1, 12,2 diye değişir; yani sensör çıkışı da analogdur. Mikroişlemciye bağlamadan önce bu gerilimi ayrık hale getirmek gerekir.

Hoca örneği bir serayla somutlaştırdı: bir ürün 15 ile 18 derece arasında yetişiyor; sıcaklık 15'in altına düşmemeli, 18'in üstüne çıkmamalı. Ölçülen değer ADC ile dijitale çevrilir, mikroişlemci if-else yapısıyla karar verir: 18'i aştıysa fanı çalıştır; sıcaklık 20 ise fan daha hızlı, 19 ise daha yavaş dönsün. Bu kararın fiziki dünyaya geçmesi için dijital değer yeniden analog elektriksel sinyale (DAC) çevrilir. DC motorlar gerilime göre hız değiştirir: oyuncak araba motoruna 5 V verilince hızlı, 1,2 V verilince yavaş döner. Böylece içerisi çok sıcaksa DAC çıkışı yüksek, değilse düşük ayarlanır.

Hoca bir de ses örneği verdi: amfi devrelerinde mikroişlemci tabanlı yapılar olabilir. Elektriksel ses sinyali alınır, dijitalde efektler eklenir, sonra hoparlörde duyulabilmesi için tekrar analog biçime çevrilir. Bu tür sistemleri insanın duyu sistemine benzetti: bir koku alırsınız, yüzünüz ekşir. Girişte ve çıkışta fiziki dünyayla iş yapan sistemlerde ADC ve DAC birlikte bulunur.

### 2.2 Zamanda sürekli ve zamanda ayrık sinyaller

Sinyal sistemlerinde "continuous in time" ve "discrete in time" ayrımı yapılır. Zamanda sürekli sinyalde gerilim $x(t)$ her an değişir; genliği de sürekli olabilir. Genliği sürekli ama zamanda ayrık bir sinyal de olabilir, genliği ayrık ama zamanda sürekli bir sinyal de. Hocaya göre mikroişlemci bunlardan genliği ayrık olanı bile karar mekanizmasında kullanabilir; önemli olan sinyali bir boyutta da olsa ayrık biçime getirmektir.

> **Ek bilgi (derste anlatılmadı):** Tam dijital sinyal hem zamanda (örnekleme) hem genlikte (kuantalama) ayrıktır. ADC bu iki işi birlikte yapar; örnekleme sıklığı ve bit sayısı dönüşümün hassasiyetini belirler.

## 3. Binary Weighted DAC

Slayttaki devre (ekrandan, 00:15:00): üç bitlik ikilik giriş; MSB girişi R, ortadaki bit 2R, LSB 4R direnciyle op-amp'ın eksi girişine bağlanır. Geri besleme direnci $4R/7$'dir, artı giriş toprağa bağlıdır, çıkış $V_{out}$.

### 3.1 Op-amp hatırlatması

Op-amp'ın artı girişi toprağa bağlı olduğu için eksi girişi de sıfır potansiyelde kabul edilir. Giriş empedansı çok yüksek olduğundan op-amp'ın içine akım girmez; giriş dirençlerinden gelen akımların toplamı geri besleme direncinden akar. Tek girişli eviren yükselteçte $V_{out} = -\dfrac{R_f}{R_{in}} V_{in}$ idi. Bu devre birden çok girişi olan bir toplayıcıdır:

$$I = I_1 + I_2 + I_3 = \frac{V_1}{R} + \frac{V_2}{2R} + \frac{V_3}{4R}, \qquad V_{out} = -R_f \left(\frac{V_1}{R} + \frac{V_2}{2R} + \frac{V_3}{4R}\right), \quad R_f = \frac{4R}{7}$$

Dirençlerin oranı, her bitin çıkış gerilimine katkısını belirler. MSB en büyük, LSB en küçük katkıyı yapar.

### 3.2 Sayısal örnek

Girişe mantık 1 olarak $V_{in}$ verildiğini düşünelim.

- Giriş 100: yalnız MSB etkilidir. $V_{out} = -\dfrac{4R/7}{R} V_{in} = -\dfrac{4}{7} V_{in}$.
- Giriş 111: üç akım birlikte akar. İletkenliklerin toplamı $\dfrac{1}{R}+\dfrac{1}{2R}+\dfrac{1}{4R} = \dfrac{7}{4R}$ (ara adım eklendi). Bu $R_f = 4R/7$ ile çarpılınca katsayı 1 olur: $V_{out} = -V_{in}$. Yani en büyük giriş, en büyük çıkışı verir.

Bütün girişler için katsayılar (python ile doğrulandı):

| Giriş | 000 | 001 | 010 | 011 | 100 | 101 | 110 | 111 |
|---|---|---|---|---|---|---|---|---|
| $V_{out}/V_{in}$ | 0 | −1/7 | −2/7 | −3/7 | −4/7 | −5/7 | −6/7 | −1 |

Her bit sağa kaydıkça ağırlığı yarıya iner; bu, ikilik sayılarda bir sola gitmenin değeri iki katına çıkarmasından gelir.

### 3.3 Dezavantaj

Bit sayısı arttıkça gereken direnç değerleri katlanarak büyür. 3 bitte 4R'ye, 4 bitte 8R'ye kadar çıkılır; 16 bitlik bir sayıyı çevirmek için R'den $2^{15}R$'ye kadar direnç gerekir. Bu kadar farklı ve büyük dirençleri hassas üretmek tasarımda ciddi sorundur. Bu yüzden daha kullanışlı olan R/2R yapısına geçilmiştir.

## 4. R/2R Ladder DAC

Slayttaki devre (ekrandan, 00:20:00): her bit girişi bir 2R direnciyle yatay hat üzerindeki bir düğüme bağlanır; düğümler arasında R dirençleri vardır. LSB tarafındaki uç 2R ile toprağa bağlanır, MSB tarafındaki düğüm op-amp'ın eksi girişine gider; geri besleme direnci 2R'dir.

Bu bir gerilim bölücü (merdiven, ladder) yapısıdır. MSB girişinden verilen gerilim yalnız bir 2R'den geçerek op-amp'a ulaşır; LSB'ye doğru inildikçe gerilim daha fazla direnç kademesinden geçer ve bölünerek daha küçük katkı yapar. Bit sayısı ne olursa olsun yalnız R ve 2R değerleri kullanılır; 8 bit de olsa en sondaki 2R dahil aynı iki değerle kurulur.

Hocanın yaptığı test: bütün girişler 0 (toprağa bağlı). LSB tarafından başlanırsa:

```text
2R || 2R = R
R + R    = 2R  (seri)
2R || 2R = R   (paralel)
R + R    = 2R
2R || 2R = R   -> op-amp'a bağlanan düğümde eşdeğer direnç R
```

(python ile doğrulandı.) Yani op-amp tarafından bakıldığında ağın tamamı R gibi görünür. MSB bu düğüme en yakın olduğu için en büyük etkiye sahiptir; LSB'ye gidildikçe bitin önemi azalır.

## 5. DAC0830 Entegresi

Entegrenin içinde R/2R ağı hazırdır; dirençlerle uğraşılmaz. Dışarıya yalnız bir op-amp bağlanır. Hocanın anlatımına göre op-amp, referansa göre üretilen akımı çıkış gerilimine çevirir.

### 5.1 Pinler ve örnek bağlantı

Slayttaki bağlantı (ekrandan, 00:30:00):

| Pin | Ad | Bağlantı |
|---|---|---|
| 1 | $\overline{CS}$ | $\overline{IO8}$ |
| 2 | $\overline{WR1}$ | $\overline{WR}$ |
| 3, 10 | GND | toprak |
| 4-7 | DI3-DI0 | AD3-AD0 |
| 8 | VREF | −5 V |
| 9 | RFB | op-amp çıkışı (geri besleme) |
| 11, 12 | IOUT1, IOUT2 | op-amp girişleri |
| 13-16 | DI7-DI4 | AD7-AD4 |
| 17 | $\overline{XFER}$ | toprak |
| 18 | $\overline{WR2}$ | $\overline{WR}$ |
| 19 | ILE (BY1/$\overline{BY2}$) | VCC |
| 20 | VCC | besleme |

### 5.2 Çalışma sırası

Bu entegrede bir algoritma sırasıyla tetiklenmesi gereken uçlar vardır:

- $\overline{CS}$ entegreyi seçer. $\overline{CS}=0$ ve ILE=1 olmadan $\overline{WR1}$ komutu kabul edilmez. Devrede ILE doğrudan 1'e bağlandığı için $\overline{CS}$ gelince yazma hemen etkin olur.
- $\overline{WR1}$ aktif düşüktür. $\overline{WR1}=0$ iken dijital veri giriş latch'ine geçer.
- Veri tutulmalıdır (latch). Girişteki dijital değer değişebileceği için, o anki 1 ve 0'ların analog karşılığını görebilmek için değer sabitlenmelidir. Hocanın anlatımıyla: $\overline{WR}$ sıfırla veri gönderilir, $\overline{WR}$ tekrar 1 olunca latch'lenir.
- Ardından $\overline{WR2}$ aktif düşükken latch'teki veri DAC register'ına aktarılır. Bunun için $\overline{XFER}$ de 0 olmalıdır; devrede zaten toprağa bağlıdır.
- $\overline{WR1}$ ve $\overline{WR2}$ aynı $\overline{WR}$ sinyaline bağlı olduğu için bu sinyalin değişimi ikisini birlikte etkiler.

Hoca anlatım sırasında bir an "analog sinyali leçliyoruz" deyip düzeltti: latch'lenen dijital veridir.

> **Ek bilgi (derste anlatılmadı):** DAC0830'da iki aşamalı tamponlama (giriş latch'i ve DAC register'ı) sayesinde birden çok DAC'ye sırayla veri yüklenip sonra tek bir $\overline{XFER}$ sinyaliyle hepsinin çıkışı aynı anda güncellenebilir. Bu derste $\overline{XFER}$ sürekli 0 tutulduğu için iki aşama tek yazmada birlikte gerçekleşiyor.

### 5.3 Zamanlama diyagramı

Slayttaki diyagram (ekrandan, 00:25:00): ILE ve $\overline{CS}$ $t_{CS}$ süresince düşük kalır, $\overline{WR}$ darbesi $t_W$ genişliğindedir. Veri bitlerinin ("VALID DAC DATA") $\overline{WR}$'nin yükselen kenarından $t_{DS}$ önce geçerli olması ve $t_{DH}$ kadar sonra da tutulması gerekir. IOUT1/IOUT2 çıkışı $t_S$ süresinde salınım yaparak ±½ LSB'ye oturur. Hoca, diyagramda $\overline{WR1}$ ve $\overline{WR2}$'nin ayrı gösterilmemesini ikisinin aynı yere bağlanmasıyla açıkladı.

## 6. DAC Örneği: Testere Dişi Sinyal

Hoca kodun akışını şöyle anlattı: önce adres DX'e yazılır, AL sıfırlanır ve porta (OUT DX, AL) gönderilir; sonra bir gecikme (delay) çağrılır. Gecikme rutini CX register'ının FFH'dan geriye saymasıyla yapılır. Ardından AL bir artırılır (INC AL) ve döngü sonsuza kadar tekrar eder. Böylece porta 00H'dan FFH'ya kadar değerler sırayla gönderilir. Proteus örneğinde DAC0830'un adresi, $\overline{IO8}$ seçim ucuna karşılık gelen 1000H'dır.

<!-- BELİRSİZ: DAC örnek kodunun slaytı karelerde yok; komutların tam sırası ve etiket adları altyazıdan kuruldu. -->

```text
; altyazıdan kurulan akış (komut sırası kesin değil)
    MOV DX, 1000H
    MOV AL, 00H
DONGU:
    OUT DX, AL
    CALL DELAY
    INC AL
    JMP DONGU
```

Gecikme neden gerekli: üretilen analog sinyal gürültüden kolay etkilenir; çıkış oturmadan yeni değer gönderilmemelidir. Hoca gecikmeyi verinin her adımda latch'lenip DAC register'ına aktarılmasına zaman tanımak diye de açıkladı.

Örnek değerler: 00000000 gönderilince çıkış 0 V olur. En düşük bit 1 olunca çıkışta küçük bir gerilim oluşur; hoca bunu "0,125 miydi, öyle bir şey" diye söyledi ve ekranda devre çıkışının yanına el yazısıyla "−0,125" yazdı (ekrandan, 00:30:00).

> **Ders sonrası not:** VREF = −5 V ve 8 bitlik bir DAC için bir LSB adımı büyük olasılıkla $5/256 \approx 0{,}0195$ V'tur. Hocanın söylediği 0,125 V değeri kendisinin de emin olmadığı yaklaşık bir değerdir.

Ardından hoca hangi sinyalin oluşacağını sordu (Örnek Sorular, 1. soru). Her artırmada sayı bir artar, çıkış da bir basamak yükselir; FFH'dan sonra AL 00H'ya döndüğü için çıkış birden düşer. Sonuç testere dişi sinyaldir.

## 7. ADC Yöntemleri: Parallel ve Ramp ADC

ADC, DAC'nin tersidir: analog sinyali dijitale çevirir.

### 7.1 Parallel (flash) ADC

Elektronik tasarımda karşılaştırıcı (comparator) op-amp'lar kullanılır. Karşılaştırıcının iki girişinden biri referanstır. Diğer giriş referansı geçerse çıkış 1, referansın altında kalırsa 0 olur.

Hocanın örneği: referans gerilimi 5 V. Bir gerilim bölücü dirençlerle 5 V'tan aşağı doğru bölünerek her karşılaştırıcıya farklı bir referans verir. Hoca değerleri farazi olarak seçti: en üstte 5 V, sonra 4,2 civarı, 3,7, 3,2 ... en altta 0,5 V gibi.

- Girişe $V_{in} = 3{,}5$ V verilsin.
- Referansı 3,5'ten büyük olan karşılaştırıcılar (5, 4,2, 3,7) 0 verir.
- Referansı 3,5'ten küçük olanlar (3,2 ve altı) 1 verir.
- Bu çıkışlar bir öncelikli kodlayıcıya (priority encoder) girer. Priority encoder, 1 olan en yüksek anlamlı girişin indisini alır, diğerlerine bakmaz, ve onu ikilik koda çevirir (kod çözücünün, decoder'ın tersi).
- Hocanın numaralamasında 1 olan en yüksek giriş 3. indistedir; çıkış 011 olur. Yani 3,5 V, bu devrede 011 olarak kodlanır.

<!-- BELİRSİZ: Parallel ADC slaytı karelerde yok; karşılaştırıcı sayısı ve referans değerleri hocanın farazi verdiği değerlerdir. -->

### 7.2 Ramp (sayıcılı) converter ADC

Başka bir yöntem sayıcı (counter) kullanmaktır. Yine bir referans gerilimi vardır, ama karşılaştırıcının referans girişi, içerideki bir sayıcının değeri bir DAC ile analog gerilime çevrilerek üretilir. Hocanın anlatımında sayıcı en büyük değerden (5 V) başlayıp aşağı doğru ilerler. Giriş 3,5 V iken üretilen gerilim 5 V'tan düşerek 3,5 V'un altına indiği anda karşılaştırıcı çıkışı 1 olur. O andaki sayıcı değeri, girişin ikilik karşılığıdır.

Hoca 16 bitlik bir sayıcı için farazi bir örnek de verdi: girişe 2,5 V verilmiş; sayıcı aşağı sayarken 2313 değerinde üretilen gerilim 2,3 V'a, yani girişin altına düşüyor. Bu anda 2313 değeri entegreye alınır ve girişin dijital karşılığı olur.

> **Ek bilgi (derste anlatılmadı):** Ramp ADC'de dönüşüm süresi giriş değerine bağlıdır ve n bit için en kötü durumda $2^n$ adım sürer. Gerçek ADC0804 entegresi büyük olasılıkla ardışık yaklaşım (successive approximation) yöntemiyle çalışır; burada da bir DAC ve karşılaştırıcı vardır, ama bitler en anlamlıdan başlayarak tek tek denendiği için n adımda biter.

## 8. ADC0804 Entegresi ve Örnek Kod

### 8.1 Pinler ve bağlantı

Slayttaki devre (ekrandan, 00:35:00):

| Pin | Ad | Bağlantı / görev |
|---|---|---|
| 1 | $\overline{CS}$ | $\overline{IO1}$ |
| 2 | $\overline{RD}$ | işlemcinin $\overline{RD}$ sinyali |
| 3 | $\overline{WR}$ | işlemcinin $\overline{WR}$ sinyali |
| 4 | CLK IN | saat girişi |
| 5 | $\overline{INTR}$ | 74125 tamponun girişi |
| 6, 7 | VIN+, VIN− | analog giriş (potansiyometre), VIN− toprak |
| 8, 10 | A GND, D GND | toprak |
| 9 | VREF/2 | referans |
| 19 | CLK R | saat direnci |
| 11-18 | DB7 (MSB) ... DB0 (LSB) | AD7-AD0 |

Saat girişi önemlidir, çünkü hocaya göre içerideki sayıcı mimarisi bu saatle çalışır. $\overline{INTR}$ ucu dönüşümün bittiğini bildirir. Bu uç 74125 üç durumlu tamponun girişine, tamponun çıkışı AD7 hattına bağlanır; tamponun yetki ucu $\overline{IO2}$'dir. 74125'in yetki ucu 0 olunca giriş çıkışa geçer; yani işlemci $\overline{IO2}$'yi seçerek $\overline{INTR}$'nin durumunu AD7 bitinden okur.

### 8.2 Çalışma sırası

- $\overline{CS}$ seçilir ve $\overline{WR}$ gönderilir; entegre meşgul değilse dönüşümü başlatır.
- $\overline{INTR}$ 1 iken dönüşüm sürüyordur; 0'a düşmesi "dönüşüm bitti, veri hazır" demektir (hoca, 00:37:14).
- Dönüşüm bitince $\overline{CS}$ ile birlikte $\overline{RD}$ verilir ve veri portlardan okunur.

Bu yüzden ADC'de iki ayrı çevrim vardır: biri dönüşümü başlatmak, diğeri sonucu okumak. Hoca bunu sayıcılardaki OUT sinyaline benzetti: orada da bir işlem bitince oluşan çıkış kesme gibi kullanılabiliyordu.

### 8.3 Örnek kod

Slayttaki kod (ekrandan, 00:40:00):

```text
TEKRAR:
    MOV DX, 0200H
    MOV AL, 00H
    OUT DX, AL
    MOV DX, 0400H
INTR_KONTROL:
    IN  AL, DX
    TEST AL, 80H
    JNZ INTR_KONTROL
    MOV DX, 0200H
    IN  AL, DX
    CALL DELAY
    JMP TEKRAR
```

Satır satır:

- 0200H, ADC'nin $\overline{CS}$ ucuna bağlı $\overline{IO1}$'in adresidir. Bu adrese AL=00H yazmak ($\overline{CS}$ ve $\overline{WR}$ birlikte) dönüşümü başlatır; yazılan değerin önemi yoktur.
- 0400H, $\overline{IO2}$'nin adresidir. Bu adresten okumak 74125 tamponu açar ve $\overline{INTR}$ durumu AL'nin 7. bitine gelir.
- TEST AL, 80H yalnız D7 bitine bakar, çünkü $\overline{INTR}$ AD7 hattına bağlıdır. Bit 1 ise JNZ ile kontrol döngüsüne dönülür; yani giriş gerilimi, sayıcıyla üretilen karşılaştırma geriliminin üstüne çıkana kadar dönüşüm sürer.
- Bit 0 olunca dönüşüm bitmiştir. 0200H'dan okuma ($\overline{CS}$ ve $\overline{RD}$) dijital sonucu AL'ye getirir.
- Gecikmeden sonra işlem baştan tekrarlanır.

Hoca adresleri şöyle açıkladı: adres hatlarında 0000 0010 0000 0000 (A9) 0200H'ya, A10 0400H'ya karşılık gelir; DAC örneğinde $\overline{IO8}$ için 12. adres hattının 1 olması gerekir ve bu da 1000H eder.

<!-- BELİRSİZ: Adres çözümleme devresinin slaytı karelerde yok; IO1, IO2 ve IO8'in hangi adres hattıyla seçildiği altyazıdaki anlatımdan alındı. -->

> **Ders sonrası not:** Hoca 00:41:03'te "D7 pininde 1 olunca kesme oluştu, çevrim tamamlandı" dedi. Koddaki JNZ, D7=1 iken döngüde kalır; $\overline{INTR}$ aktif düşük olduğu için dönüşüm D7=0 olunca bitmiş sayılır. Hoca da 00:37:14'te sıfırın "kesme oluşturdum" anlamına geldiğini söylemişti.

> **Hocanın vurgusu:** DAC'de tek çevrimle, ADC'de iki çevrimle işlem yapıldığı unutulmamalı.

## 9. Proteus Uygulamaları

### 9.1 DAC uygulaması

Hoca Proteus'ta DAC0830 devresini açtı (ekrandan, 00:45:00) ve bağlantıları tekrar gösterdi: $\overline{CS}$'nin $\overline{IO8}$'e bağlı olduğu, yuvarlak (aktif düşük) uç nedeniyle sıfırla seçildiği, ILE ve $\overline{CS}$ kombinasyonu ile $\overline{WR1}$'in, sonra $\overline{WR2}$ ile register'a aktarmanın bu bağlantılar sayesinde kendiliğinden gerçekleştiği. Kodda AL sıfırlanıp porta yazılıyor, sonra AL artırılıp sonsuz döngüde gecikmeyle porta gönderiliyor. Simülasyonda osiloskobun A kanalında testere dişi sinyal görüldü: sıfırdan yükseliyor, FFH'da düşüyor, yeniden sıfırdan yükseliyor.

### 9.2 ADC uygulaması

ADC örneğinde (ekrandan, 00:50:00) giriş bir potansiyometreyle veriliyor, DB0-DB7 çıkışları AD0-AD7 hattına bağlı ve bu hat bir mantık analizörü (logic analyzer) ile izleniyor. Hoca, osiloskop ve analizörde görüntüyü yakalamak (capture) gerektiğini söyledi. Ekranda $\overline{INTR}$'nin düşen kenarında kesmenin oluştuğu ve hemen ardından okuma işleminde analog girişin dijital karşılığının veri hatlarında göründüğü izlendi. Potansiyometre değiştirilerek farklı giriş değerlerinin dijital karşılıkları gösterildi.

## 10. Kesmelere Giriş

Kesme (interrupt) kavramı daha önce dolaylı olarak geçmişti: sayıcılarda OUT çıkışı bir yere bağlanarak kullanılabiliyordu; el sıkışmalı (handshaking) iletişimde ACK, IBF ve STB sinyalleri de bir tür kesme mantığıydı. Bu konuda bir kesme entegresi (8259) kullanılacak ve çok sayıda kesme olduğunda hangisinin öncelikli olduğu, kesmelerin bellekte nasıl tutulduğu incelenecek.

### 10.1 Polling ve kesme

İki yaklaşım vardır:

- **Polling (yoklama):** Karşı taraftan bir uyarı olmadan ara ara gidip durumu kontrol etmektir. Hocanın benzetmesi: ders çalışan bir öğrenci beş dakikada bir kalkıp kovanın dolup dolmadığına bakar. Bu, round-robin algoritmasındaki gibi bir işi yaparken belli zaman aralıklarıyla öteki işe bakmaya benzer. Mikroişlemcide genelde kullanılan yöntem bu değildir.
- **Kesme:** Kovaya bir hoparlör bağlanmıştır; kova dolunca uyarı gelir. Bir istek (request) oluşur ve mikroişlemci bu isteğe göre işlem yapar. Kesme entegresiyle yapılacak olan budur.

### 10.2 Kesme türleri

- Yazılımsal kesmeler: INT, INT 0, INT 3.
- Donanımsal kesmeler: INTR ve maskelenemeyen kesme NMI (non-maskable interrupt).
- Donanımsal kesmede işlemci "kesmeyi aldım" diye bir onay sinyali üretir: $\overline{INTA}$. Karşı taraf kesmenin alınıp alınmadığını bu uçtan öğrenir.
- Kesmeyle ilgili bayraklar: IF (interrupt flag) ve TF (trap flag).
- Kesme alt programından dönüş komutu: IRET.

## 11. Kesme Vektör Tablosu

Her kesme aslında bir alt programdır (subroutine): kesme anında ne yapılacağını anlatır. Bazıları donanım kaynaklıdır, bazıları sıfıra bölme gibi önceden tanımlıdır. Bir sayı sıfıra bölünmeye çalışıldığında işlemci arka planda yeri önceden belli olan bir hata alt programına gider.

Slayttaki tanım (ekrandan, 00:55:00): kesme oluştuğunda mevcut CS:IP ile gösterilen kodun yürütülmesi bırakılır ve kesmeye ilişkin fonksiyonun bulunduğu segment ve offset değerindeki kod işlenir. Her kesmeye ilişkin fonksiyonun hangi bellek adresinde olduğu kesme vektör tablosunda tutulur.

- 8086'da kesme vektör tablosu için 1024 byte ayrılır ve 256 farklı kesme vardır; her kesmeye 4 byte düşer.
- 4 byte'ın ilk 2'si offset (IP), diğer 2'si segment (CS) değeridir.

> **Hocanın vurgusu:** Kesme için yazılan alt programın kendisi bu tabloya yerleşmez; tabloya yalnız alt programın adresi yazılır. Tablodaki girişler birer pointer'dır.

Ayrılmış (rezerve) tipler:

| Tip | Kesme |
|---|---|
| 0 | sıfıra bölme (tablonun en başında, 4 byte) |
| 1 | single step (adım adım çalıştırma) |
| 2 | NMI |
| 3 | breakpoint |
| 4 | overflow (taşma) |

Hoca önce tip 1 ile tip 3'ü karıştırdığını söyleyip düzeltti: tip 1 adım adım (single step) çalıştırma, tip 3 debug sırasındaki breakpoint'tir. Overflow kesmesi toplama ya da çarpmada taşma olduğunda ne yapılacağını belirten alt programın adresini tutar. Bunların dışındaki boş (available) girişlere kendi alt programlarımızın adreslerini yazabiliriz.

> **Ders sonrası not:** Hoca ayrılmış bölgeyi "80H'a kadar, yani 20 tane" diye hesapladı ve emin olmadığını söyledi. 80H = 128 byte, 4'e bölününce 20H = 32 tip eder. Bu, slayttaki "Intel 00H-1FH arasındaki tipleri ayırmıştır" bilgisiyle uyuşur (ekrandan, 01:05:00).

Tip 0'ın adresi için hoca "0000 ile 0004 arası" dedi; 4 byte'lık giriş 00000H-00003H adreslerini kaplar, tip $n$'nin girişi $4n$ adresinden başlar (ara adım eklendi).

## 12. Kesme İşleminin Adımları ve Bayraklar

Slayttaki adımlar (ekrandan, 01:00:00). Sıradaki işlem bittiğinde işlemci:

- Komut işleme ile oluşan, single-step, NMI, INTR, INT sırasıyla bir kesme olup olmadığını kontrol eder.
- Kesme varsa: PUSHF.
- IF←0, TF←0 (INTR ve single-step kesmeleri engellenir).
- PUSH CS.
- PUSH IP.
- IP←kesme vektör tablosu, CS←kesme vektör tablosu.

Hocanın açıklamasıyla: önce o anki bayrak durumu PUSH ile stack'e atılır. Sonra IF ve TF sıfırlanır; amaç kesme işlenirken başka bir INTR kesmesinin gelmemesi ve debug fonksiyonunun kullanılamamasıdır. Ardından alt programa geçmeden önce kalınan yerin CS ve IP değerleri stack'e atılır, çünkü dönülecek yer bu bilgidir. Sonra IP ve CS'ye vektör tablosundan alt programın adresi yüklenir ve kesme alt programı yürütülür.

Kesme alt programı IRET'i görünce ana programa döner. Stack'e en son giren ilk çıkacağı için önce IP, sonra CS, en son bayrak register'ı pop edilir. Bayraklar sıfırlanmadan önce push edildiği için pop sırasında IF ve TF'nin eski (1) değerleri geri gelir; böylece ana programa dönüldüğünde işlemci yeniden kesme alabilir.

Öncelik konusunda hoca en yüksek önceliğin single step (debug) kesmesinde olduğunu, NMI, INTR ve INT karşılaştırıldığında ise en öncelikli olanın NMI, sonra INTR, sonra INT olduğunu söyledi.

> **Ders sonrası not:** Intel 8086 belgelerinde büyük olasılıkla öncelik sırası şöyledir: komutla oluşan iç kesmeler (sıfıra bölme, INT n, INTO) en yüksek, sonra NMI, sonra INTR, en düşük single step. Slayttaki denetim sırası da "komut işleme ile oluşan" kesmelerle başlar; hocanın "en yüksek single step" ve "INT en son" ifadeleri bu sırayla uyuşmuyor.

Bayraklar:

- **IF=1** ise INTR ucundan gelen kesme kabul edilir. Kesme işlenirken IF'nin sıfırlanma nedeni başka bir INTR kesmesini engellemektir.
- **TF=1** ise her komuttan sonra kesme oluşur; programı debug ederek adım adım çalıştırırken kullanılan bayraktır.
- STI ve CLI komutları IF bayrağını 1 ya da 0 yapar. TF için böyle bir komut yoktur.

## 13. Donanımsal Kesmeler: NMI ve INTR

En önemli donanımsal kesme NMI ucudur. Maskelenemez, yani hiçbir şekilde kapatılamaz. Yükselen kenarda tetiklenir ve kesme vektör tablosundaki tip 2 kesmesini çalıştırır.

INTR de donanımsal kesmedir ve INTR=1 olunca çalışır. Slayttaki bilgiler (ekrandan, 01:05:00):

- INTR ucu aktif olduğunda (INTR = 1) vektör tablosunun hangi adresinde yer alan (hangi tip) kesmenin işleneceği harici olarak çözülmelidir.
- Intel 00H-1FH arasındaki kesme tiplerini ayırmıştır.
- INTR ile tetiklenen kesmeler için 20H-FFH tipleri kullanılabilir.

Kesme oluşunca $\overline{INTA}$ onay sinyalinin düştüğü ve veri yolundan bir vektör numarasının okunduğu gözlemlenir. Bu ayrıntılar sonraki derse bırakıldı.

> **Ek bilgi (derste anlatılmadı):** INTR kabul edildiğinde 8086 iki $\overline{INTA}$ darbesi üretir; ikinci darbede kesmeyi isteyen cihaz (örneğin 8259) veri yoluna 8 bitlik tip numarasını koyar. İşlemci bu numarayı 4 ile çarparak vektör tablosundaki girişi bulur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:27:00): DAC0830'a gecikmeli bir döngüyle 00H'dan FFH'ya kadar artan değerler gönderilirse çıkışta nasıl bir sinyal görülür? Sinüs gibi doğrusal olmayan mı, doğrusal mı yükselir?

> **Çözüm (derste verildi):** Her INC AL ile sayı bir artar ve çıkış bir basamak yükselir; yükseliş doğrusal basamaklıdır. FFH'dan sonra AL 00H'ya döndüğü için çıkış birden sıfıra düşer. Sonuç testere dişi sinyaldir; Proteus simülasyonunda da bu görüldü.

**Soru 2** (derste sözlü, bir öğrencinin sorusu, 00:29:09): Sinüs dalgası için FFH'dan sonra sıfıra düşmek yerine FFH'dan geriye doğru saymak gerekmez mi?

> **Çözüm (derste verildi):** FFH'ya kadar artırıp sonra FFH'dan geriye azaltmak sinüs değil, üçgen dalga üretir. Sinüs için her an değişen bir eğim, yani artışın her adımda farklı olması gerekir.

**Soru 3** (derste sözlü, 00:29:28): DAC ile sinüs dalgası nasıl üretilir? Hoca soruyu öğrencilerin düşünmesine bıraktı.

> **Çözüm (derste verilmedi):** Bir periyodun örnekleri önceden hesaplanıp bellekte bir tabloya konur, örneğin $D_k = \mathrm{round}\left(127{,}5 + 127{,}5\sin(2\pi k/N)\right)$, $k = 0, \dots, N-1$. Döngüde tablo sırayla okunup (örneğin `MOV AL, [SI]`, `OUT DX, AL`, `INC SI`, gecikme) DAC'ye yazılır, tablonun sonunda başa dönülür. Böylece ardışık değerler arasındaki fark (eğim) her adımda değişir. $N=16$ için tablo (python ile hesaplandı): 128, 176, 218, 245, 255, 245, 218, 176, 128, 79, 37, 10, 0, 10, 37, 79.

**Soru 4** (derste sözlü, 00:32:12): Parallel ADC'de referans 5 V iken (bölücü düğümleri farazi olarak 5, ~4,2, 3,7, 3,2, ..., 0,5 V) girişe 3,5 V verilirse karşılaştırıcı çıkışları ve priority encoder çıkışı ne olur?

> **Çözüm (derste verildi):** Referansı 3,5 V'tan büyük olan karşılaştırıcılar 0, küçük olanlar 1 verir. Priority encoder 1 olan en yüksek girişin indisini (hocanın numaralamasında 3) kodlar; çıkış 011 olur.

## Dersin Toparlaması

Bu derste mikroişlemcinin fiziki dünyayla bağlantısında kullanılan iki dönüştürücü işlendi. DAC tarafında binary weighted yapının direnç oranları sorunu ve R/2R ladder'ın bunu iki direnç değeriyle çözmesi gösterildi; DAC0830'da $\overline{CS}$, ILE, $\overline{WR1}$, $\overline{WR2}$ ve $\overline{XFER}$ sırasıyla verinin latch'lenip DAC register'ına aktarıldığı görüldü ve artan sayılarla testere dişi sinyal üretildi. ADC tarafında karşılaştırıcı ve priority encoder'lı parallel ADC ile sayıcılı ramp ADC'nin mantığı anlatıldı; ADC0804'te dönüşümün $\overline{CS}$/$\overline{WR}$ ile başlatılması, $\overline{INTR}$'nin 74125 tampon üzerinden AD7'den denetlenmesi ve sonucun ayrı bir okumayla alınması (iki çevrim) kod üzerinden izlendi.

Son bölümde kesmelere giriş yapıldı: polling ile kesme farkı, yazılımsal ve donanımsal kesmeler, 1024 byte'lık kesme vektör tablosu, kesme anındaki PUSHF, IF/TF sıfırlama, CS ve IP'nin saklanması ve IRET ile ters sırada geri yükleme. NMI ve INTR'nin ayrıntıları, $\overline{INTA}$ ile vektör numarasının okunması ve 8259 kesme entegresi sonraki derste örneklerle ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
