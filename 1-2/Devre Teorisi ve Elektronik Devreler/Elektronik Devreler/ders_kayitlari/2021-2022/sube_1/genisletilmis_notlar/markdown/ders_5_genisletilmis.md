# Ders 5 Genişletilmiş Notu: Birinci Vize Soru Çözümleri: Diyot-Transistör Mantık Devresi, Köprü Doğrultucu, Zener Regülatör ve Gerilim Geri Beslemeli Kutuplama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. S1: Diyot-Transistör Mantık Devresinde İletim ve Kesim
- 2. S2: Diyot-Direnç Köprüsüyle Tam Dalga Doğrultma
- 3. S3: Zener Diyot ve Transistörle Yük Gerilimini Sabitleme
- 4. S4: Gerilim Geri Beslemeli BJT Kutuplaması
- 5. Soru Setindeki Benzer Kutuplama Örnekleri
- Örnek Sorular
- Dersin Toparlaması

Bu derste yeni konu anlatılmadı; birinci ara sınavın dört sorusu ekranda, sınav kâğıdının üzerine kalemle çizilerek çözüldü. Her soruda önce devrenin hangi elemanlarının iletimde olduğu bulunuyor, sonra devre sadeleştirilip temel devre yasalarıyla sayısal sonuç çıkarılıyor.

## 1. S1: Diyot-Transistör Mantık Devresinde İletim ve Kesim

### 1.1 Devre

Soru şöyledir: "Şekildeki devreye göre, transistör ve diyotların ideal olduğunu varsayarak aşağıdaki tabloyu doldurunuz (i: iletim, k: kesim)" (ekrandan, 00:05:00). Devre karede şöyledir:

- $V_{CC}$ hattından $R$ direnci $Y$ düğümüne iner.
- $Y$ düğümünden $D_1$ diyotu $A$ girişine, $D_2$ diyotu $B$ girişine gider. İki diyotun anodu $Y$ tarafında, katodu girişler tarafındadır.
- $Y$ düğümünden $D_3$ diyotu ileri yönde $T$ transistörünün bazına gider.
- $T$'nin kollektörü $R_C$ üzerinden $V_{CC}$'ye bağlıdır; çıkış $X$ kollektörden alınır. Emetör $0$ V (toprak) hattına bağlıdır.

Tablonun $A$, $B$ ve $X$ sütunları soruda verilmiştir; $D_1$, $D_2$, $D_3$ ve $T$ sütunları doldurulacaktır (ekrandan, 00:05:00):

| $A$ | $B$ | $D_1$ | $D_2$ | $D_3$ | $T$ | $X$ |
|---|---|---|---|---|---|---|
| GND | GND | ? | ? | ? | ? | $V_{CC}$ |
| GND | $V_{CC}$ | ? | ? | ? | ? | $V_{CC}$ |
| $V_{CC}$ | GND | ? | ? | ? | ? | $V_{CC}$ |
| $V_{CC}$ | $V_{CC}$ | ? | ? | ? | ? | GND |

### 1.2 Girişlerden biri GND iken

Hoca önce iki girişin de GND olduğu durumu ele aldı. "GND" toprağa bağlamak demektir. $V_{CC}$'den $R$ üzerinden gelen akım, $Y$ düğümünden iki diyot üzerinden de toprağa akabilir; bu yüzden $D_1$ ve $D_2$ iletimdedir. Yalnız $A$ = GND, $B = V_{CC}$ olduğunda $B$ ucundaki gerilim $Y$ düğümündekinden düşük olamaz ($Y$'deki gerilim $R$ üzerindeki düşüm yüzünden en çok $V_{CC}$'dir); $D_2$ ters kutuplanır ve kesime gider, $D_1$ iletimde kalır. Tersi durumda ($A = V_{CC}$, $B$ = GND) $D_1$ kesim, $D_2$ iletimdir.

Hoca anlatımın ilk bölümünde bu üç satırda $D_3$ ve $T$'yi de iletim olarak işaretledi. Bunun üzerine bir öğrenci soru sordu.

**Soru:** Girişe GND verilmesi, yukarıdan gelen akımın transistöre akmasını engellemez mi?

**Cevap:** Hoca haklı olduğunu söyledi. İletimdeki ideal diyot kısa devre gibidir; girişlerden biri GND iken $Y$ düğümü toprağa çekilir. Akım $R$'den gelip iletimdeki giriş diyotundan toprağa boşalır, $D_3$ ve bazdan akım akmaz. Bu yüzden bu satırlarda $D_3$ ve $T$ kesimdedir. Verilen $X = V_{CC}$ değeri de bunu doğrular: transistör kesimdeyken $R_C$'den akım akmaz ve kollektör $V_{CC}$'de kalır.

### 1.3 İki giriş de $V_{CC}$ iken

İki girişe de $V_{CC}$ bağlanınca $Y$ düğümündeki gerilim en çok $V_{CC}$ olduğundan iki giriş diyotu da ters kutuplanır; $D_1$ ve $D_2$ kesimdedir. Bu durumda $R$ üzerinden gelen akımın gidebileceği tek yol $D_3$ ve bazdır; $D_3$ iletime geçer, baz akımı akar ve transistör iletime geçer. Transistör iletimdeyken kollektör toprağa çekilir, $X$ = GND olur.

### 1.4 Doğru tablo

| $A$ | $B$ | $D_1$ | $D_2$ | $D_3$ | $T$ | $X$ |
|---|---|---|---|---|---|---|
| GND | GND | i | i | k | k | $V_{CC}$ |
| GND | $V_{CC}$ | i | k | k | k | $V_{CC}$ |
| $V_{CC}$ | GND | k | i | k | k | $V_{CC}$ |
| $V_{CC}$ | $V_{CC}$ | k | k | i | i | GND |

<!-- BELİRSİZ: son satırdaki D3 ve T için karedeki işaretler kesim gibi görünüyor; anlatımda bu satırda ikisinin de iletime geçtiği söyleniyor ve verilen X = GND iletimi gerektiriyor -->

> **Ek bilgi (derste anlatılmadı):** Bu yapı diyot-transistör mantığı (DTL) ile kurulmuş iki girişli bir NAND kapısıdır: çıkış yalnız iki giriş de yüksekken düşüktür. Gerçek DTL devrelerinde $Y$ düğümü, iletimdeki giriş diyotunun $0{,}7$ V'u kadar yukarıda kalır; transistörün bu durumda kesinlikle kesimde kalması için baz yoluna seri birden fazla diyot konur.

## 2. S2: Diyot-Direnç Köprüsüyle Tam Dalga Doğrultma

### 2.1 Soru ve devre

Soru: "Şekildeki devre için çıkış dalga formunu ($V_o$) ve mevcut DC gerilimini bulunuz (Not: kullanılan diyot silisyum diyot olup, ideal olarak değerlendirilmeyecektir.)" (ekrandan, 00:20:00).

Giriş $v_i$, tepe değeri $20$ V ve $-20$ V olan bir sinüstür. Devre bir köprüdür (ekrandan, 00:20:00):

- Girişin $+$ ucu köprünün üst köşesine, $-$ ucu alt köşesine bağlıdır.
- Sol üst kolda ve sol alt kolda birer diyot vardır; sağ üst kolda $2{,}2\ \text{k}\Omega$ ($A$ direnci), sağ alt kolda $2{,}2\ \text{k}\Omega$ ($B$ direnci) vardır.
- Sol ve sağ köşeler arasında $2{,}2\ \text{k}\Omega$'luk yük bulunur; $V_o$ bu yük uçlarından alınır, $-$ ucu sol köşede, $+$ ucu sağ köşededir.

### 2.2 Pozitif yarı periyot

Pozitif yarıda akım üst köşeden $A$ direncinden geçip sağ köşeye gelir; buradan bir kol $B$ direnci üzerinden doğrudan alt köşeye, öbür kol yük üzerinden sol köşeye ve sol alt diyottan alt köşeye gider (ekrandan, 00:15:00). Sol üst diyot ters kutuplandığından açık devredir.

Hoca iki yaklaşım olduğunu söyledi: iletimdeki diyot kısa devre kabul edilebilir ya da üzerine $0{,}7$ V düştüğü kabul edilebilir. Önce ideal durumu çözdü. İletimdeki diyot kısa devre olunca yük ile $B$ direnci aynı iki düğüm arasında kalır, yani paraleldir:

$$\frac{1}{R_{\text{eş}}} = \frac{1}{R_1} + \frac{1}{R_2} \quad\Rightarrow\quad 2{,}2\ \text{k}\Omega \parallel 2{,}2\ \text{k}\Omega = 1{,}1\ \text{k}\Omega$$

Bu $1{,}1\ \text{k}\Omega$, $A$ direnciyle ($2{,}2\ \text{k}\Omega$) seridir. $20$ V'luk tepe gerilim bu iki direnç arasında $2:1$ oranında bölünür; $1{,}1\ \text{k}\Omega$ üzerine üçte biri düşer (ekrandan, 00:15:00):

$$V_o = 20 \cdot \frac{1{,}1}{2{,}2 + 1{,}1} = \frac{20}{3} \approx 6{,}67\ \text{V}$$

### 2.3 Negatif yarı periyot

Negatif yarıda alt köşe üst köşeden daha yüksek gerilimdedir. Bu kez sol alt diyot açık devre olur, sol üst diyot iletir. Akım alt köşeden $B$ direnciyle sağ köşeye gelir; buradan bir kol $A$ direnciyle üst köşeye, öbür kol yük üzerinden sol köşeye ve sol üst diyottan üst köşeye gider (ekrandan, 00:20:00).

Hoca burada akımın yükte yine sağ köşeden sol köşeye, yani $V_o$'nun $+$ ucundan $-$ ucuna aktığını gösterdi: sağ köşe ($Y$) sol köşeden ($X$) yüksektir, $Y > X$ (ekrandan, 00:30:00). Bu yüzden çıkış negatif yarıda da pozitiftir. Devre simetrik olduğundan hesap aynıdır: yük ile $A$ direnci paralel $1{,}1\ \text{k}\Omega$ eder, $B$ ile seri bağlanır ve tepe değer yine $6{,}67$ V çıkar.

Sonuç olarak bu köprü, tepe değeri $6{,}67$ V olan bir tam dalga doğrultucu gibi çalışır.

### 2.4 DC değer

Tam dalga doğrultulmuş işaretin DC (ortalama) değeri tepe değerin $0{,}636$ katıdır; yarım dalgada bu katsayı $0{,}318$'dir (ekrandan, 00:20:00):

$$V_{DC} = 0{,}636 \cdot 6{,}67 \approx 4{,}2\ \text{V}$$

### 2.5 İdeal olmayan diyot

Soruda diyotların ideal alınmayacağı yazıyordu. Hoca, bazı öğrencilerin diyot üzerindeki $0{,}7$ V'u $6{,}67$ V'tan çıkarıp yaklaşık $5{,}97$ V bulduğunu, bunun da doğru kabul edileceğini söyledi.

**Soru:** Soruda zaten diyotun ideal alınmaması istenmemiş miydi?

**Cevap:** Evet; hoca soruda diyotun ideal değerlendirilmeyeceğinin yazdığını, bunu dikkate alarak hesap yapanların daha doğru yaptığını söyledi.

> **Ders sonrası not:** Hoca $0{,}7$ V'u $6{,}67$ V'tan doğrudan çıkardı ($5{,}97$ V). Diyot yalnız yükün bulunduğu kolda seri olduğundan bu kestirim tam doğru değildir. Diyotu $0{,}7$ V'luk sabit gerilim düşümü olarak alıp sağ köşenin gerilimi $V_x$ için düğüm denklemi kurulursa: $\dfrac{20 - V_x}{2{,}2} = \dfrac{V_x}{2{,}2} + \dfrac{V_x - 0{,}7}{2{,}2}$, buradan $3V_x = 20{,}7$, $V_x = 6{,}9$ V ve $V_o = V_x - 0{,}7 = 6{,}2$ V bulunur (python ile doğrulandı). DC değer de yaklaşık $0{,}636 \cdot 6{,}2 \approx 3{,}9$ V olur (diyotun iletime geçmeden önceki kısa aralık ihmal edilerek).

## 3. S3: Zener Diyot ve Transistörle Yük Gerilimini Sabitleme

### 3.1 Soru ve devre

Soru: "Şekildeki devrede $I_C$ akımını bulunuz (Silisyum transistör ve Zener diyot kullanılmıştır)" (ekrandan, 00:05:00). Devre (ekrandan, 00:25:00):

- Giriş $V_i = +22$ V; seri $120\ \Omega$ direnç (akımı $I_s$) ortak üst hatta bağlanır.
- Üst hattan $8{,}2$ V'luk Zener diyot (katot üstte) transistörün bazına iner; Zener akımı $I_Z$.
- Transistörün kollektörü üst hatta bağlıdır ($I_C$), emetörü topraktadır.
- $R_L = 100\ \Omega$ yük direnci üst hattan toprağa bağlıdır; üzerindeki gerilim $V_L$, akımı $I_L$.

Hoca, üst hattaki noktaları $A$ (Zener'in bağlandığı yer), $B$ (kollektörün bağlandığı yer) ve $V_L$ olarak adlandırdı.

### 3.2 Yük gerilimi

Zener ters yönde çalışırken üzerinde sabit $8{,}2$ V tutar, girişin geri kalanını seri dirence bırakır. Giriş $22$ V, Zener geriliminden büyük olduğu için Zener daima iletimdedir. Transistör silisyum olduğundan baz-emetör üzerine $0{,}7$ V düşer. $A$, $B$ ve $V_L$ uçları arasında eleman olmadığından hepsi aynı gerilimdedir (ekrandan, 00:25:00):

$$V_L = V_Z + V_{BE} = 8{,}2 + 0{,}7 = 8{,}9\ \text{V}$$

**Soru:** Baz-emetör çevresi ile $R_L$'yi birbirine paralel mi kabul ettik?

**Cevap:** Evet. $A$ noktası, $B$ noktası ve $V_L$ ucu arasında hep kısa devre (iletken) vardır; hepsi aynı düğümdür ve her biri ayrı bir yoldan toprağa iner. Zener + baz-emetör kolu da yük de bu düğümden toprağa bağlı olduğu için gerilimleri eşittir.

### 3.3 Akımlar

Yük akımı ve seri dirençten gelen akım (ekrandan, 00:25:00):

$$I_L = \frac{8{,}9\ \text{V}}{100\ \Omega} = 89\ \text{mA}, \qquad I_{AB} = \frac{V_i - V_A}{R} = \frac{22 - 8{,}9}{120} \approx 109\ \text{mA}$$

Düğümde akımların toplamı sıfırdır; gelen akım yük, kollektör ve Zener-baz kollarına ayrılır. Zener'den geçen akım baz akımıdır ve çok küçüktür, ihmal edilebilir:

$$I_C = I_{AB} - I_L \approx 109 - 89 = 20\ \text{mA}$$

**Soru:** $\beta$ verilmediği için baz akımını ihmal etmek gerekiyordu; o zaman transistörün anlamı ne kalıyor?

**Cevap:** $I_C = \beta I_B$ olduğundan $\beta$ çok küçük, örneğin $10$ bile olsa baz akımı kollektör akımı yanında küçük kalır. Transistörün kazanç katsayısı $1$ olmayacağı için bu tür sorularda baz akımı ihmal edilerek hesap yapılır.

> **Ek bilgi (derste anlatılmadı):** Bu devre bir paralel (şönt) gerilim regülatörüdür: yük akımı azalınca transistör daha çok akım çekerek seri dirençteki akımı ve dolayısıyla $V_L$'yi sabit tutar. Çıkış gerilimi $V_Z + V_{BE}$ ile belirlenir.

## 4. S4: Gerilim Geri Beslemeli BJT Kutuplaması

### 4.1 Soru ve devre

Soru: "Şekildeki transistörlü devre için $I_B$, $I_C$, $V_{CE}$, $V_E$, $V_C$ değerlerini bulunuz" (ekrandan, 00:10:00). Devre:

- $V_{CC} = 10$ V, kollektör direnci $R_C = 4{,}7\ \text{k}\Omega$.
- Kollektörden baza $R_B = 250\ \text{k}\Omega$ geri besleme direnci.
- Emetörden toprağa $R_E = 1{,}2\ \text{k}\Omega$.
- $\beta = 90$; giriş $v_i$ baza, çıkış $v_o$ kollektöre $10\ \mu\text{F}$ kondansatörlerle bağlıdır. DC analizde kondansatörler açık devredir.

### 4.2 Taban akımı

Hoca $V_{CC}$'den başlayıp $R_C$, $R_B$, baz-emetör ve $R_E$ üzerinden toprağa giden çevreyi yazdı (ekrandan, 00:30:00):

$$10\ \text{V} = 4{,}7\ \text{k}\Omega \cdot I_C + 250\ \text{k}\Omega \cdot I_B + V_{BE} + I_E \cdot 1{,}2\ \text{k}\Omega$$

$I_C = \beta I_B$ ve $I_E \approx I_C$ yazılıp $I_B$ çekilince derste gösterilen genel çözüm elde edilir:

$$I_B = \frac{V_{CC} - V_{BE}}{R_B + \beta (R_C + R_E)}$$

Değerler konunca (ekrandan, 00:30:00):

$$I_B = \frac{10 - 0{,}7}{250\ \text{k}\Omega + 90\,(4{,}7\ \text{k}\Omega + 1{,}2\ \text{k}\Omega)} = \frac{9{,}3\ \text{V}}{781\ \text{k}\Omega} \approx 11{,}91\ \mu\text{A}$$

### 4.3 Kollektör akımı ve $V_{CE}$

$$I_C = \beta I_B = 90 \cdot 11{,}91\ \mu\text{A} \approx 1{,}07\ \text{mA}$$

$R_C$'den geçen akım aslında $I_C + I_B$'dir; derste de görüldüğü gibi $I_B$ çok küçük olduğundan bu akım $I_C$'ye eşit alınır. $V_{CE}$ için çıkış çevresi (ekrandan, 00:35:00):

$$10\ \text{V} = 4{,}7\ \text{k}\Omega \cdot I_C + V_{CE} + 1{,}2\ \text{k}\Omega \cdot I_E$$

$$V_{CE} = V_{CC} - I_C (R_C + R_E) = 10 - 1{,}07\ \text{mA} \cdot 5{,}9\ \text{k}\Omega = 10 - 6{,}31 \approx 3{,}69\ \text{V}$$

### 4.4 $V_C$ ve $V_E$

$V_C$, $10$ V'tan $R_C$ üzerine düşen gerilim çıkarılarak bulunur (ekrandan, 00:35:00):

$$V_C = 10 - 4{,}7\ \text{k}\Omega \cdot I_C = 10 - 4{,}7 \cdot 1{,}07 \approx 4{,}97\ \text{V}$$

Hoca hesap makinesiyle kontrol edip $4{,}97$–$4{,}98$ V arasında bir değer buldu. $V_{CE} = V_C - V_E$ bağıntısından:

$$V_E = V_C - V_{CE} = 4{,}97 - 3{,}69 \approx 1{,}28\ \text{V}$$

Bu değer $V_E = I_E R_E \approx 1{,}07\ \text{mA} \cdot 1{,}2\ \text{k}\Omega \approx 1{,}28$ V ile de tutarlıdır. Python kontrolü (yuvarlamasız): $I_B \approx 11{,}91\ \mu$A, $I_C \approx 1{,}072$ mA, $V_{CE} \approx 3{,}68$ V, $V_C \approx 4{,}96$ V, $V_E \approx 1{,}29$ V; derste $I_C$ $1{,}07$ mA'ya yuvarlanarak devam edildiği için küçük farklar oluşur.

## 5. Soru Setindeki Benzer Kutuplama Örnekleri

Hoca dördüncü sorunun derste anlatılan "DC Bias with Voltage Feedback" (gerilim geri beslemeli DC kutuplama) yapısından geldiğini söyledi. Derste farklı transistör yapıları (gerilim bölücülü yapı, baz-emetör çözümleri, anahtar olarak kullanım) önce sayı vermeden çözülmüştü. Paylaşılan soru setinde aynı yapının $R_E$ direnci eklenmemiş bir benzeri de çözülmüş durumdadır; sınavdaki soru bunun $R_E$'li hâlidir.

Soru setinde aranırken ekranda gerilim bölücülü kutuplama için şu çözüm görüldü (ekrandan, 00:40:00): <!-- BELİRSİZ: bu çözümün soru metni ve devresi karede görünmüyor; değerler çözüm satırlarından alındı -->

$$R_{Th} = R_1 \parallel R_2 = \frac{(39\ \text{k}\Omega)(3{,}9\ \text{k}\Omega)}{39\ \text{k}\Omega + 3{,}9\ \text{k}\Omega} = 3{,}55\ \text{k}\Omega, \qquad E_{Th} = \frac{R_2 V_{CC}}{R_1 + R_2} = \frac{(3{,}9\ \text{k}\Omega)(22\ \text{V})}{42{,}9\ \text{k}\Omega} = 2\ \text{V}$$

$$I_B = \frac{E_{Th} - V_{BE}}{R_{Th} + (\beta + 1) R_E} = \frac{2 - 0{,}7}{3{,}55\ \text{k}\Omega + (141)(1{,}5\ \text{k}\Omega)} = 6{,}05\ \mu\text{A}$$

$$I_C = \beta I_B = (140)(6{,}05\ \mu\text{A}) = 0{,}85\ \text{mA}, \qquad V_{CE} = V_{CC} - I_C (R_C + R_E) = 22 - (0{,}85\ \text{mA})(10\ \text{k}\Omega + 1{,}5\ \text{k}\Omega) = 12{,}22\ \text{V}$$

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Şekildeki devreye göre (bölüm 1.1), transistör ve diyotların ideal olduğunu varsayarak $A$, $B$ girişlerine göre $D_1$, $D_2$, $D_3$, $T$ için iletim (i) / kesim (k) tablosunu doldurunuz. $X$ sütunu: $V_{CC}$, $V_{CC}$, $V_{CC}$, GND.

> **Çözüm:** Bölüm 1.4'teki tablo. Girişlerden biri GND iken o girişin diyotu iletir, $Y \approx 0$ olur, $D_3$ ve $T$ kesimdedir; iki giriş de $V_{CC}$ iken $D_1$, $D_2$ kesim, $D_3$ ve $T$ iletimdir.

**Soru 2** (ekrandan, 00:20:00): Tepe değeri $\pm 20$ V olan sinüs girişli, iki kolunda diyot, iki kolunda $2{,}2\ \text{k}\Omega$ direnç ve ortasında $2{,}2\ \text{k}\Omega$ yük bulunan köprü devresi için çıkış dalga formunu ($V_o$) ve DC gerilimini bulunuz (diyotlar silisyum, ideal değerlendirilmeyecek).

> **Çözüm:** İdeal diyotla tam dalga doğrultulmuş çıkış, $V_{o,\max} = 20/3 \approx 6{,}67$ V, $V_{DC} \approx 0{,}636 \cdot 6{,}67 \approx 4{,}2$ V (derste verildi). $0{,}7$ V'luk diyot düşümüyle düğüm denkleminden $V_{o,\max} = 6{,}2$ V, $V_{DC} \approx 3{,}9$ V (bölüm 2.5'teki ders sonrası not).

**Soru 3** (ekrandan, 00:25:00): $V_i = 22$ V, seri $120\ \Omega$, $8{,}2$ V Zener, silisyum transistör ve $R_L = 100\ \Omega$ olan devrede $I_C$ akımını bulunuz.

> **Çözüm:** $V_L = 8{,}2 + 0{,}7 = 8{,}9$ V, $I_L = 89$ mA, $I_{AB} = (22 - 8{,}9)/120 \approx 109$ mA, $I_C \approx 109 - 89 = 20$ mA.

**Soru 4** (ekrandan, 00:10:00): $V_{CC} = 10$ V, $R_C = 4{,}7\ \text{k}\Omega$, kollektörden baza $250\ \text{k}\Omega$, $R_E = 1{,}2\ \text{k}\Omega$, $\beta = 90$ olan devre için $I_B$, $I_C$, $V_{CE}$, $V_E$, $V_C$ değerlerini bulunuz.

> **Çözüm:** $I_B \approx 11{,}91\ \mu$A, $I_C \approx 1{,}07$ mA, $V_{CE} \approx 3{,}69$ V, $V_C \approx 4{,}97$ V, $V_E \approx 1{,}28$ V.

## Dersin Toparlaması

Bu derste birinci ara sınavın soruları üzerinden diyot ve transistör devrelerinin çözüm mantığı tekrar edildi. Her soruda ilk adım, hangi diyotun ya da transistörün iletimde olduğuna karar vermekti: iletimdeki ideal diyot kısa devre, kesimdeki diyot açık devre olarak çizildi ve devre sadeleştirildi. Diyot-transistör mantık devresinde bir girişin toprağa çekilmesinin transistörü kesime götürdüğü, köprü devresinde iki yarı periyotta da yük akımının aynı yönde aktığı ve tam dalga doğrultma elde edildiği görüldü.

Transistörlü sorularda baz akımının kollektör akımı yanında ihmal edilmesi ($I_E \approx I_C$) temel yaklaşıklık oldu. Zener-transistör devresinde yük gerilimi $V_Z + V_{BE}$ olarak bulundu, gerilim geri beslemeli kutuplamada ise $I_B = (V_{CC} - V_{BE})/(R_B + \beta(R_C + R_E))$ formülüyle bütün çalışma noktası değerleri sırayla hesaplandı. Bu kutuplama yapıları ve soru setindeki çözümlü örnekler konunun tekrarı için temel kaynaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
