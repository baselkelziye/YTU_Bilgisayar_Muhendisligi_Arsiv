# Ders 10 Genişletilmiş Notu: Türev ve İntegral Alıcı Op-Amp Devreleri, İkinci Dereceden Devrelerde Sınır Koşulları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Konularla Bağlantı
- 2. Kondansatörün Akım ve Gerilim Bağıntıları
- 3. Türev Alıcı (Differentiator)
- 4. Kosinüsten Sinüse Dönüşüm ve Faz Farkı
- 5. İntegral Alıcı (Integrator)
- 6. Yüklü Kondansatörün Op-Amp Üzerinden Boşalması
- 7. İkinci Dereceden (RLC) Devrelere Giriş
- 8. Sınır Koşulları (Boundary Conditions)
- 9. Sınır Koşulu Örnekleri
- Örnek Sorular

## 1. Önceki Konularla Bağlantı

Bir önceki derste op-amp'a giriş yapılmış, formüllerin nasıl çıkarıldığı ve eviren ile evirmeyen yükselteç gibi kullanım biçimleri işlenmişti. O devrelerin hepsinde yalnız direnç vardı: kazanç direnç oranlarından hesaplanıyor, çıkış gerilimi giriş geriliminin kazanç katı olarak okunuyordu. Bu derste op-amp'ın iki kullanım biçimi daha ele alındı: türev alıcı ve integral alıcı. Bunlar "birinci dereceden op-amp devreleri" (1st Order Op Amp Circuits) diye anılır (ekrandan, 00:05:00). Adın nedeni, girişin bir kez türevinin ya da integralinin alınmasıdır.

Hoca ayrıca daha önce RL ve RC devrelerinin işlendiğini hatırlattı. O devrelerde her seferinde tek bir enerji depolayan eleman (bir kondansatör ya da bir bobin) vardı. Birden fazla kondansatör ya da bobin olduğunda bile bunlar seri/paralel eşdeğerlerle tek elemana indirgeniyordu. Kaynağın $t_0$ anında devreye girmesiyle dolma (şarj), çıkmasıyla boşalma (deşarj) incelenmişti. Dersin ikinci yarısında birden çok enerji depolayan elemanın birlikte bulunduğu RLC devrelerine, şimdilik doğru akım tabanında, geçildi.

## 2. Kondansatörün Akım ve Gerilim Bağıntıları

Türev ve integral alma özelliği doğrudan kondansatörün iki temel bağıntısından gelir (ekrandan, 00:10:00):

$$i_C(t) = C\,\frac{dv_C}{dt}$$

$$v_C(t) = \frac{1}{C}\int_{t_0}^{t_1} i_C(t)\,dt + v_C(t_0)$$

Birinci bağıntıda kondansatör akımı, malzemeden gelen kapasitans $C$ (farad) ile gerilimin zamana göre değişim hızının çarpımıdır. İkinci bağıntıda kondansatör gerilimi, akımın zamana göre grafiğinin altında kalan alanın $1/C$ katıdır. $v_C(t_0)$ terimi kondansatörün daha önceden yüklü olup olmadığını gösterir. Kondansatör $t_0$ anında boşsa bu terim sıfırdır ve integral, gerilimin sıfırdan nasıl oluştuğunu verir. Bu yüzden integral sınırlarının $t_0$'dan başlaması önemlidir.

> **Hocanın vurgusu:** Bu iki formül mutlaka bilinmeli. Akılda tutmak için "gerilimdeki değişim akımı verir, akım-zaman grafiğinin altındaki alan gerilimi verir" diye düşünülebilir.

## 3. Türev Alıcı (Differentiator)

### 3.1 Devre ve ideal op-amp kabulleri

Türev alıcıda kondansatör $C$, $v_S$ kaynağıyla seri biçimde op-amp'ın eviren (−) girişine bağlanır. Geri besleme direnci $R$, eviren giriş ile çıkış arasındadır. Evirmeyen (+) giriş topraktadır. Akımlar: kondansatörden geçen $I_C$ ve dirençten geçen $I_R$, ikisi de soldan sağa tanımlı (ekrandan, 00:15:00).

Hesaplar ideal op-amp için yapılır ve iki kural kullanılır:

- Girişler arası direnç sonsuz kabul edilir (açık devre gibi). Bu yüzden op-amp girişlerine akım kaçmaz.
- İki giriş arasındaki gerilim farkı sıfırdır, yani $v_1 = v_2$. Artı giriş topraktaysa eviren giriş de 0 V olur.

<!-- BELİRSİZ: Altyazıda bu kısımda "ideal diyot" geçiyor (00:12:09 - 00:13:40); bağlam ve slayt op-amp olduğunu gösteriyor, büyük olasılıkla dil sürçmesi ya da Whisper hatası. -->

### 3.2 Çıkış formülünün çıkarımı

Girişe akım kaçmadığından kondansatör akımı aynen direnç akımına eşittir: $i_C = i_R$. Eviren giriş 0 V'ta olduğu için kondansatör kaynağın gerilimine dolar, yani $v_C = v_S$. Direnç akımı ise sol ucu 0 V, sağ ucu $v_o$ olduğundan

$$i_R = \frac{0 - v_o}{R} = -\frac{v_o}{R}$$

olur (ekrandan, 00:15:00). Eşitlik yazılırsa:

$$C\,\frac{dv_S}{dt} = -\frac{v_o}{R} \quad\Rightarrow\quad v_o(t) = -RC\,\frac{dv_S}{dt}$$

Kazancı $v_o/v_S$ biçiminde çekmek gerekmez; ifadeden çıkışın, giriş geriliminin türevinin $-RC$ katı olduğu görülür. Hoca, türevin sinüs girişlerde faz kaydıracağını, $RC$ çarpanının da genliği büyütüp küçülteceğini söyledi.

### 3.3 Örnek 1: Basamak girişli türev alıcı

Girişe 5. saniyeden itibaren 3 V veriliyor; yani 5 saniyeye kadar devrede gerilim yok. Değerler $R = 20$ kΩ, $C = 40$ μF (ekrandan, 00:20:00).

<!-- BELİRSİZ: Örnek 1'in giriş şeklini gösteren slaytın karesi yok; giriş biçimi (5. saniyede başlayan 3 V'luk basamak) altyazıdan alındı. -->

Analiz 5 saniyenin öncesi ve sonrası olarak yapılır:

- $t < 5$ s: Gerilim yok, kondansatörde birikim yok, $v_o = 0$ V.
- Zaman sabiti: $\tau = RC = (20 \cdot 10^3)(40 \cdot 10^{-6}) = 0.8$ s. $5\tau = 4$ s.
- $t > 5\text{ s} + 5\tau = 9$ s: Kondansatör tamamen 3 V'a dolmuştur, kararlı duruma geçmiştir ve açık devre gibidir. Potansiyel farkı olmadığından akım geçmez, $v_o = 0$ V.
- 5 ile 9 saniye arası: Kondansatör dolma eğrisi izler ve çıkışta sıfırdan farklı bir gerilim görülür.

Slayttaki çözüm (ekrandan, 00:20:00):

$$v_o(t) = \frac{-1}{0.8\,\text{s}}\,(-20 \cdot 10^3\,\Omega)(40 \cdot 10^{-6}\,\text{F})(3\,\text{V})\,e^{-(t-5)/0.8} = 3\,\text{V}\,e^{-(t-5\,\text{s})/0.8\,\text{s}}$$

Buradaki $-1/0.8$ çarpanı üstel ifadenin türevinden gelir; zaman $t_0$ yerine 5. saniyeden başladığı için üste $t - 5$ yazılır.

> **Ders sonrası not:** Hoca dolma ifadesini "3 V çarpı $e^{-(t-5)/\tau}$" diye yazdı ve slayttaki sonuç bundan türetildi. Ancak dolan kondansatör için $v_C(t) = 3\,(1 - e^{-(t-5)/0.8})$ V'tur (bir önceki derslerdeki dolma formülü). Bunun türevi alınırsa $v_o = -RC\,\dfrac{dv_C}{dt} = -3\,e^{-(t-5)/0.8}$ V bulunur (python ile kontrol edildi). Eviren yapıda pozitif bir basamak giriş büyük olasılıkla negatif bir üstel darbe verir; darbenin genliği 3 V, zaman sabiti 0.8 s'dir.

### 3.4 Örnek 2: Sinüs girişli türev alıcı

$R = 2$ kΩ, $C = 0.1$ μF, $v_S(t) = 2\,\text{V}\sin(500t)$, $t = 0$ s'de başlıyor (ekrandan, 00:25:00).

Önce derste öğrencilere sinüsün türevi soruldu: $\dfrac{d}{dt}\,2\sin(500t) = 2 \cdot 500\cos(500t)$. İçteki 500 türevde başa çıkar.

Kondansatör $v_S$'ye dolduğu için $v_C(t) = v_S(t)$ ve

$$v_o(t) = -RC\,\frac{dv_S}{dt} = -(2000\,\Omega)(10^{-7}\,\text{F})\,\frac{d[2\sin(500t)]}{dt}$$

$$v_o(t) = (-0.2\,\text{ms})(2\,\text{V})(500)\cos(500t) = -0.2\,\text{V}\cos(500t), \quad t > 0$$

$t < 0$ için $v_o = 0$ V. Burada $C = 0.1$ μF $= 10^{-7}$ F, $RC = 2 \cdot 10^{-4}$ s $= 0.2$ ms'dir (python ile kontrol edildi).

## 4. Kosinüsten Sinüse Dönüşüm ve Faz Farkı

Giriş sinüs olduğu için çıkışın önde mi geride mi olduğunu anlamak amacıyla çıkış da sinüs biçimine getirilir (ekrandan, 00:30:00):

$$v_o(t) = -0.2\cos(500t) = -0.2\sin(500t + 90^\circ) = 0.2\sin(500t + 90^\circ - 180^\circ) = 0.2\sin(500t - 90^\circ)\,\text{V}$$

Hoca bunu dört bölgeli bir çemberle (eksenlerde $+\sin$, $+\cos$, $-\sin$, $-\cos$) anlattı. $-\cos$ konumundan $90^\circ$ ilerlemek $-\sin$'e götürür. Eksi işaretten kurtulmak için $180^\circ$ kaydırmak gerekir. Faz açısının $\pm 180^\circ$ aralığında tutulması beklendiği için $+180^\circ$ yerine $-180^\circ$ eklenir; böylece $+90^\circ - 180^\circ = -90^\circ$ olur.

Giriş ve çıkış karşılaştırılınca:

- Genlik 10 kat düştü: $\pm 2$ V girişten $\pm 0.2$ V çıkışa.
- Çıkış girişin $90^\circ$ gerisinde kalıyor: türev alıcı çıkışı geciktirir (lagging).

**Soru:** Neden doğrudan $500t - 90^\circ$ yazılmadı da önce $+90^\circ$ sonra $-180^\circ$ yazıldı?
**Cevap:** Doğrudan $-90^\circ$ yazılıp $+0.2\sin(500t - 90^\circ)$ elde edilebilirdi. Ara adımlar yalnız kosinüsten sinüse geçişi ve eksi işaretin faz kaydırmayla nasıl atıldığını göstermek için yazıldı.

## 5. İntegral Alıcı (Integrator)

### 5.1 Devre ve formül

İntegral alıcının türev alıcıdan tek farkı yerlerin değişmesidir: $R$ girişte kaynakla seri, kondansatör ise geri besleme yolundadır. Amaç bu kez akım bağıntısı yerine gerilim bağıntısını, yani integralli ifadeyi kullanmaktır.

Eviren giriş yine 0 V'tur ($v_1 = 0$). Direnç akımı $i_R = \dfrac{v_S - v_1}{R} = \dfrac{v_S}{R}$. Kondansatörün sol ucu 0 V, sağ ucu $v_o$ olduğundan kondansatör $0 - v_o$ gerilimine dolar ve $i_C = C\,\dfrac{d(0 - v_o)}{dt}$ olur. $i_R - i_C = 0$ yazılırsa:

$$\frac{v_S}{R} + C\,\frac{dv_o}{dt} = 0$$

$v_o$'ı türevden kurtarmak için iki tarafın integrali alınır ve $RC$ öbür tarafa geçirilir:

$$v_o(t_2) = -\frac{1}{RC}\int_{t_1}^{t_2} v_{in}(t)\,dt + v_o(t_1)$$

$t_1$-$t_2$ arasında integral alınmasının nedeni, kondansatörde $t_1$'e kadar birikmiş bir gerilim varsa onun da çıkışa eklenmesidir. Çıkış, $-1/RC$ çarpanıyla girişin integralini alır.

### 5.2 Örnek 3: Sinüs girişli integral alıcı

$R = 25$ kΩ, $C = 5$ nF, $v_S(t) = 3\,\text{V}\sin(6.24\text{k}\;\text{rad/s}\cdot t)$, $t = 0$ s'de başlıyor (ekrandan, 00:35:00).

Önce sinüsün integrali soruldu: sinüsün türevi kosinüs, integrali ise eksi kosinüstür. Hoca bu işaretlerin sinyalleri karşılaştırırken önemli olduğunu vurguladı.

Çözüm adımları (ekrandan, 00:35:00):

$$v_o(t_2) = \frac{-1}{25\,\text{k}\Omega\,(5\,\text{nF})}\int_{t_1}^{t_2} 3\sin(6.24\text{k}\,t)\,dt + v_o(t_1)$$

$$v_o(t_2) = 3.85\,\text{V}\cos(6.24\text{k}\,t)\Big|_{t_1}^{t_2} + v_o(t_1)$$

$$v_o(t_2) = 3.85\,\text{V}\sin(6.24\text{k}\,t_2 + 90^\circ) - 3.85\,\text{V}, \quad t_1 = 0\text{ s}$$

Ara değerler (ara adım eklendi): $RC = 25 \cdot 10^3 \cdot 5 \cdot 10^{-9} = 1.25 \cdot 10^{-4}$ s, $1/RC = 8000$ s$^{-1}$. $\int 3\sin(\omega t)\,dt = -\dfrac{3}{\omega}\cos(\omega t)$; $-\dfrac{1}{RC}$ ile çarpılınca eksiler sadeleşir ve genlik $\dfrac{3 \cdot 8000}{6240} \approx 3.85$ V olur. Alt sınır $t_1 = 0$'da $\cos 0 = 1$ olduğundan $-3.85$ V'luk sabit terim çıkar. Slayttaki gerekçe: $v_o(t) = -v_C(t)$ ve kondansatör gerilimi süreksiz olamaz; çıkış $t = 0$'da 0 V'tan başlamak zorundadır (python ile kontrol edildi).

Hoca $6.24$k rad/s'yi dereceye çevirmenin de mümkün olduğunu ama önemli olmadığını söyledi.

> **Ek bilgi (derste anlatılmadı):** $\omega = 6.24$ krad/s, $f = \omega/2\pi \approx 993$ Hz, yani yaklaşık 1 kHz'lik bir sinyaldir.

Sonuç: çıkış, genliği 3.85 V olan, girişin $90^\circ$ önünde giden (leading) bir sinüstür ve bir sabit kaymaya (offset) oturmuştur. Hoca kaymayı integralin bir grafiğin altındaki alan olmasıyla açıkladı: grafik sıfırdan başlamamış olabilir, o zaman başlangıçtaki alan da toplama eklenir.

> **Ders sonrası not:** Hoca kaymayı sözlü olarak "3.85'e oturmuş" diye anlattı; slayttaki ifadede kayma $-3.85$ V'tur, yani çıkış 0 V ile $-7.7$ V arasında salınır.

## 6. Yüklü Kondansatörün Op-Amp Üzerinden Boşalması

### 6.1 Devre

Bu örnekte (Örnek 4) kaynak yoktur; kondansatör daha önceden bir gerilime dolmuş ve kaynak devreden çıkarılmıştır. Şema (ekrandan, 00:45:00):

- Kondansatör $C$'nin sağ ucu ($+$) eviren girişe ($v_1$), sol ucu ($-$) $R_1$ üzerinden toprağa bağlı.
- $R_2$, eviren giriş ile çıkış $v_o$ arasında (geri besleme).
- Evirmeyen giriş ($v_2$) toprakta.
- Akım yönleri: $I_C$ sola, $I_{R1}$ aşağı, $I_{R2}$ sağa.

Hoca slaytın ilk sorusunun formülü çıkarmak olduğunu, bunun da önceki çıkarımlarla zaten yapıldığını söyledi.

### 6.2 Kondansatör tarafı

$v_1 = v_2 = 0$ olduğundan KVL ile $v_C$ ve $v_{R1}$ birbirinin tersidir. Kondansatör $R_1$ üzerinden boşalır ve $R_1$ akımı kondansatör akımıyla aynıdır (ekrandan, 00:40:00):

$$i_C(t) = C\,\frac{dv_C(t)}{dt}$$

$$i_{R1}(t) = \frac{V_{R1}}{R_1} = \frac{v_1 - v_C(t)}{R_1} = \frac{0 - v_C(t)}{R_1} = -\frac{v_C(t)}{R_1}$$

$t = t_0$'da $i_R(t_0) = -v_C(t_0)/R_1$; $t \to \infty$ için $v_C \to 0$ V ve $i_C \to 0$ mA. İki akım eşitlenip bir tarafa toplanırsa $C\,\dfrac{dv_C}{dt} + \dfrac{v_C}{R_1} = 0$ birinci denklemi elde edilir. Bunun çözümü boşalma eğrisidir:

$$v_C(t) = v_C(t_0)\,e^{-(t-t_0)/(R_1C)}$$

Hoca dolma ve boşalma ifadelerini hatırlattı: boşalma $v_C(t_0)\,e^{-t/\tau}$, dolma ise $V_S\,(1 - e^{-t/\tau})$ biçimindedir. Başlangıç 5 saniye sonra ise $t$ yerine $t - 5$ yazılır.

### 6.3 Çıkış tarafı

Op-amp girişine akım girmediği için $i_{R2} = -i_C$ olur. Ayrıca $i_{R2} = \dfrac{0 - v_o(t)}{R_2} = -\dfrac{v_o(t)}{R_2}$. Slayttaki sonuç (ekrandan, 00:45:00):

$$v_o(t) = \frac{R_2}{R_1}\,v_C(t_0)\,e^{-(t-t_0)/(R_1C)}$$

Yani çıkışta kondansatör geriliminin boşalması $R_2/R_1$ oranıyla ölçeklenmiş olarak gözlenir. Hoca boşalmanın yaklaşık $5\tau$'ya kadar sürdüğünü, sonra bütün devrenin sıfırlandığını söyledi.

> **Ders sonrası not:** Slayttaki üç eşitlik birlikte kullanılırsa $-v_o/R_2 = -i_C$, yani $v_o = R_2\,i_C = -\dfrac{R_2}{R_1}\,v_C(t)$ bulunur. Slayttaki son ifadede eksi işaret büyük olasılıkla atlanmıştır; zaman sabiti ($R_1C$) ve oran ($R_2/R_1$) doğrudur.

### 6.4 Özet: kondansatörün op-amp'taki rolü

- Türev alıcı olarak kullanılırsa çıkış, girişin $90^\circ$ gerisinde kalır (lagging).
- İntegral alıcı olarak kullanılırsa çıkış, girişin $90^\circ$ önüne geçer (leading).
- Genlikteki değişim kullanılan direnç ve kapasitans değerlerinden ($RC$) gelir; kondansatörün asıl görevi fazı kaydırmaktır.
- Giriş sinüs/kosinüs değilse, çıkışta doğrudan girişin türevi ya da integrali gözlenir.

## 7. İkinci Dereceden (RLC) Devrelere Giriş

Tek enerji depolayan elemanlı RL ve RC devrelerinde işlemler tek bir türev ya da integralle yapılır; bu yüzden bunlara birinci dereceden (first order) devreler denir. Bir devrede birden fazla enerji depolayan eleman varsa (iki kondansatör, iki bobin ya da bir bobin ve bir kondansatör) devre ikinci dereceden (second order) olur. Bu yapılar seri ya da paralel RLC devreleri olabilir.

Asıl zorluk şudur: tek eleman olduğunda kaynak çıkarılınca eleman bir direnç üzerinden boşalır ve bu eğri incelenir. İki eleman olduğunda birinin boşalması öbürünü doldurmaya çalışır; elemanlar tamamen bir direnç üzerinden boşalamaz, birbirini besler. Bu, kararlı duruma (steady state) gelinceye kadar bir salınım (rezonans) ya da kararsızlık dönemine yol açabilir.

Bu yüzden ilk adım her enerji depolayan elemanın başlangıç (initial) ve son (final) durumunu bulmaktır: kondansatörler için $v_C$, bobinler için $i_L$. Aradaki geçişin formülleri sonraki derste ele alınacak.

## 8. Sınır Koşulları (Boundary Conditions)

Slayttaki kurallar (ekrandan, 01:10:00):

- Kararlı durum: $u(t - t_0)$ basamak fonksiyonlarında, $t_0$'dan sonraki kısa bir dönem dışında $t = -\infty$ ile $+\infty$ arasındaki her an için
  - kondansatörler açık devredir,
  - bobinler kısa devredir.
- $t = t_0$'daki geçiş sırasında
  - kondansatör gerilimi süreklidir: $v_C(t_0^+) = v_C(t_0^-)$,
  - bobin akımı süreklidir: $i_L(t_0^+) = i_L(t_0^-)$.

Hoca nedenlerini şöyle açıkladı. Kondansatör kararlı durumda giriş gerilimine tamamen dolmuştur, uçları arasında akım sürecek potansiyel farkı kalmaz ve açık devre gibi davranır. Bobin akım üzerinden manyetik alanda enerji depolar; enerji tamamen depolanınca daha fazla akım çekemez ve üzerinde dirençsel bir etki göstermez, yani kısa devre gibidir. Bu doyum durumlarıdır. Analiz iki yönden yapılır: başlangıçtan $t_0^-$'a kadar (başlangıç koşulu) ve $t_0$'dan sonsuza (son koşul).

## 9. Sınır Koşulu Örnekleri

### 9.1 Örnek 1: Tek kaynaklı RLC devresi

Şema (ekrandan, 01:15:00): V1 kaynağı, R1 üzerinden bir düğüme bağlı. Bu düğümden toprağa R2 var. Aynı düğümden L1 ve R3 seri olarak C1'e gidiyor; C1'in alt ucu toprakta. Akım yönleri: $I_L$ sağa, $I_C$ aşağı. $t_0$ anında anahtar açılır ve V1 devreden çıkar; C1, R3 ve R2 üzerinden boşalır, arada L1 olduğu için salınım olabilir.

Başlangıç ($t < t_0$): kondansatör açık devre ($\infty\,\Omega$), bobin kısa devre. C1 kolu açık olduğundan $i_L = 0$; bu yüzden R3 üzerinde gerilim düşmez ve kondansatör R2 üzerindeki gerilime dolar. R2'nin gerilimi gerilim bölücüyle bulunur (ekrandan, 01:15:00):

$$i_L(t_0^-) = 0\text{ A}, \quad v_L(t_0^-) = 0\text{ V}, \quad i_C(t_0^-) = 0\text{ A}, \quad v_C(t_0^-) = \frac{R_2}{R_1 + R_2}\,V_1$$

Son ($t \to \infty$): devrede kaynak kalmadığı için $i_L$ ve $v_C$ sıfıra iner. Aradaki dönemde ise $i_L$ sıfır değildir, bobin üzerinde gerilim, kondansatörden akım oluşur.

Hoca $v_C$'nin başlangıç değerinden sıfıra üç farklı biçimde inebileceğini çizerek gösterdi: doğrudan, yavaşça yaklaşarak ya da salınarak. Hangisinin olacağını $R$, $L$ ve $C$ değerleri belirler; bu geçiş ayrıca analiz edilecek.

### 9.2 Örnek 2: İki kaynaklı RLC devresi

Şema (ekrandan, 01:20:00): V1 = 2 V, R1 = 5 kΩ üzerinden bir düğüme bağlı. Düğümden toprağa C1 ($I_C$ aşağı, $V_C$ üstte $+$). Düğümden sağa L1 = 10 μH ($I_L$ sağa), sonra R2 = 5 kΩ ve V2 = 5 V. Devre $t_0$'a kadar kapalıdır; $t_0$'da açılır ve 2 V'luk kaynak devreden çıkar. İncelenecek büyüklükler $i_L$ ve $v_C$ (zaten $i_C = 0$, $v_L = 0$).

Başlangıç koşulu iki kaynak olduğu için süperpozisyonla bulunur:

- Yalnız 2 V (5 V kısa devre): kondansatör, R2 koluyla aynı gerilimdedir; gerilim bölücüyle $v_C = \frac{5}{10} \cdot 2 = 1$ V.
- Yalnız 5 V (2 V kısa devre): $v_C = \frac{5}{10} \cdot 5 = 2.5$ V.
- Toplam: $v_C(t_0^-) = 3.5$ V.

Akım için de aynısı yapılır: kondansatör kolu açık olduğundan akım iki 5 kΩ'luk dirençten geçer.

- Yalnız 2 V: $\dfrac{2\text{ V}}{10\text{ k}\Omega} = 0.2$ mA, $I_L$ yönünde.
- Yalnız 5 V: $\dfrac{5\text{ V}}{10\text{ k}\Omega} = 0.5$ mA, ters yönde.
- Toplam: $i_L(t_0^-) = 0.2 - 0.5 = -0.3$ mA.

Hesap sırasında hoca ilk değeri yanlış yazdı; bir öğrencinin uyarısıyla 0.2 mA olarak düzeltti. Slaytta sonucun $+0.3$ mA verildiğini, ama şemadaki $I_L$ yönüne göre eksi olması gerektiğini, büyük olasılıkla soruda kaçırıldığını söyledi.

Son koşul ($t \to \infty$): yalnız 5 V'luk kaynak kalır. Kondansatör nihayetinde 5 V'a dolar, $v_C(\infty) = 5$ V. Kondansatör açık devre olduğundan $i_L(\infty) = 0$ mA. Yani $v_C$, 3.5 V'tan 5 V'a gider; nasıl gideceği (doğrudan, yavaş ya da salınarak) sonra incelenecek (python ile kontrol edildi).

> **Hocanın vurgusu:** Tek kondansatör ya da bobindeki "$5\tau$ sonra tamamen dolar/boşalır" kuralı burada geçerli değildir. İki eleman birbirini desteklediği için son duruma oturma $5\tau$'nun biraz ilerisinde olur.

### 9.3 Örnek 3: İki bobinli devre

Slayt: "Devredeki anahtar uzun süredir açık; $t = t_0$'da konum değiştiriyor. Sınır koşullarını bulun: $i_{L1}$, $v_{L1}$, $i_{L2}$, $v_{L2}$" (ekrandan, 01:25:00).

Şema (ekrandan, 01:25:00): V1 = 2 V, R1 = 5 kΩ üzerinden bir düğüme bağlı; V1 kolunda $t > t_0$ için kapalı olan bir anahtar var. Düğümden toprağa L2 = 40 μH ($I_{L2}$ aşağı). Düğümden sağa L1 = 10 μH ($I_{L1}$ sağa), sonra R2 = 5 kΩ ve V2 = 5 V.

Hoca anahtarın $t_0$'dan sonra kapandığını kabul ederek çözdü. Kararlı durumda bobinler kısa devre olduğu için $v_{L1} = v_{L2} = 0$ ve yalnız akımlar hesaplanır.

Başlangıç ($t < t_0$, yalnız 5 V'luk kol): akım R2 ve L1 üzerinden L2'ye akar, $5\text{ V}/5\text{ k}\Omega = 1$ mA.

$$i_{L1}(t_0^-) = -1\text{ mA}, \quad i_{L2}(t_0^-) = 1\text{ mA}$$

Son ($t \gg t_0$): süperpozisyonla.

- Yalnız 2 V: L2 kısa devre olduğundan akım L1 tarafına geçmez. $i_{L1} = 0$, $i_{L2} = 2/5 = 0.4$ mA.
- Yalnız 5 V: kısa devreden öbür tarafa akım geçmez. $i_{L1} = -1$ mA, $i_{L2} = 1$ mA.
- Toplam: $i_{L1}(\infty) = -1$ mA, $i_{L2}(\infty) = 1.4$ mA (python ile kontrol edildi).

### 9.4 Örnek 4: İki kondansatör ve bir bobinli devre

Devre $t_0$'a kadar kapalıdır, $t_0$'da açılır. Son durum şeması (ekrandan, 01:30:00): V1 = 1 V, L1 = 10 μH ($I_L$ sağa) üzerinden birbirine paralel C1 = 1 μF ve C2 = 1 μF'a bağlı ($I_{C1}$, $I_{C2}$ aşağı, ortak $V_C$); dönüş yolunda R2 = 3 kΩ.

<!-- BELİRSİZ: Başlangıç ($t < t_0$) şemasının karesi yok. Altyazıdan devrede 1 kΩ'luk ek bir direnç ve 5 V'luk ikinci bir kaynak olduğu, toplam direncin 4 kΩ olduğu anlaşılıyor; hocanın sözlü ara hesapları karışık, bu yüzden yalnız sonuçlar aktarıldı. -->

Başlangıç koşulu süperpozisyonla bulundu: kararlı durumda kondansatörler açık devre olduğundan akım 1 kΩ + 3 kΩ = 4 kΩ'luk yoldan geçer. İki kaynağın katkıları ters yönde olduğu için (1 V'tan 0.25 mA, 5 V'tan 1.25 mA) sonuç

$$i_L(t_0^-) = -1\text{ mA}$$

olur. İki kondansatör paralel olduğu için aynı gerilime dolar; süperpozisyonla iki kaynağın katkıları toplanınca

$$v_C(t_0^-) = 4\text{ V}$$

bulunur.

Son koşul: 5 V'luk kaynak devreden kopar, yalnız 1 V'luk kaynak kalır. Kondansatörler nihayetinde 1 V'a dolar; kararlı durumda açık devre olduklarından akım sıfıra iner:

$$v_C(\infty) = 1\text{ V}, \quad i_L(\infty) = 0\text{ mA}$$

Yani $v_C$, 4 V'tan 1 V'a iner. Hoca bunun doğrudan mı, yavaşça yaklaşarak mı, yoksa alttan salınarak mı olacağının sonra inceleneceğini söyledi.

### 9.5 Özet

Slayttaki özet (ekrandan, 01:35:00): İkinci dereceden devrelerde başlangıç ve son koşulları hesaplamak için

- basamak geçişinden önce ve sonra devredeki gerilim ve akım kaynaklarının büyüklükleri bilinmelidir,
- kararlı durumda ($t < t_0$ ve $t = \infty$) enerji depolayan elemanlar yerine konur: kondansatörler açık devre ($i_C = 0$ A), bobinler kısa devre ($v_L = 0$ V),
- kondansatör gerilimi ve bobin akımı hesaplanır,
- geçiş anında $v_C(t_0^+) = v_C(t_0^-)$ ve $i_L(t_0^+) = i_L(t_0^-)$ kullanılır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:02): $v_S(t) = 2\sin(500t)$ V'un türevi nedir?

> **Çözüm:** $\dfrac{dv_S}{dt} = 2 \cdot 500\cos(500t) = 1000\cos(500t)$ V/s. İçteki 500 türevde başa çıkar, 2 V sabit olduğu için olduğu gibi kalır.

**Soru 2** (ekrandan, 00:25:00): $R = 2$ kΩ, $C = 0.1$ μF ve $v_S(t) = 2\sin(500t)$ V ($t = 0$'da başlıyor) olan türev alıcının çıkışını bulun ve girişle faz ilişkisini belirtin.

> **Çözüm:** $v_o = -RC\,\dfrac{dv_S}{dt} = -(0.2\text{ ms})(2)(500)\cos(500t) = -0.2\cos(500t)$ V ($t > 0$), $t < 0$ için 0 V. Sinüs biçiminde $v_o = 0.2\sin(500t - 90^\circ)$ V; çıkış girişin $90^\circ$ gerisindedir (ekrandan, 00:30:00).

**Soru 3** (ekrandan, 00:20:00): 3 V'luk basamak girişin 5. saniyede verildiği, $R = 20$ kΩ ve $C = 40$ μF olan türev alıcının çıkışını bulun.

> **Çözüm:** $\tau = 0.8$ s, $5\tau = 4$ s. $t < 5$ s ve $t > 9$ s için $v_o = 0$ V. Arada slayttaki sonuç $v_o = 3\,e^{-(t-5)/0.8}$ V'tur. Dolma ifadesi $v_C = 3(1 - e^{-(t-5)/0.8})$ ile türev alınırsa $v_o = -3\,e^{-(t-5)/0.8}$ V bulunur (bkz. bölüm 3.3'teki ders sonrası not).

**Soru 4** (derste sözlü, 00:34:30): Sinüsün integrali nedir?

> **Çözüm:** $\int \sin x\,dx = -\cos x$. Sinüsün türevi kosinüs, integrali eksi kosinüstür.

**Soru 5** (ekrandan, 00:35:00): $R = 25$ kΩ, $C = 5$ nF, $v_S(t) = 3\sin(6.24\text{k}\,t)$ V ($t = 0$'da başlıyor) olan integral alıcının çıkışını bulun.

> **Çözüm:** $1/RC = 8000$ s$^{-1}$, genlik $3 \cdot 8000/6240 \approx 3.85$ V. $v_o(t) = 3.85\sin(6.24\text{k}\,t + 90^\circ) - 3.85$ V. Çıkış girişin $90^\circ$ önündedir.

**Soru 6** (ekrandan, 01:20:00): V1 = 2 V, R1 = 5 kΩ, C1, L1 = 10 μH, R2 = 5 kΩ, V2 = 5 V olan devrede (2 V'luk kaynak $t_0$'da çıkıyor) $v_C$ ve $i_L$'nin başlangıç ve son değerlerini bulun.

> **Çözüm:** $v_C(t_0^-) = 1 + 2.5 = 3.5$ V, $i_L(t_0^-) = 0.2 - 0.5 = -0.3$ mA; $v_C(\infty) = 5$ V, $i_L(\infty) = 0$.

**Soru 7** (ekrandan, 01:25:00): İki bobinli devrede (V1 = 2 V, R1 = 5 kΩ, L2 = 40 μH, L1 = 10 μH, R2 = 5 kΩ, V2 = 5 V; anahtar $t_0$'da konum değiştiriyor) $i_{L1}$, $v_{L1}$, $i_{L2}$, $v_{L2}$ sınır koşullarını bulun.

> **Çözüm:** Kararlı durumlarda $v_{L1} = v_{L2} = 0$. Başlangıç: $i_{L1} = -1$ mA, $i_{L2} = 1$ mA. Son: $i_{L1} = -1$ mA, $i_{L2} = 0.4 + 1 = 1.4$ mA.

## Dersin Toparlaması

Dersin ilk yarısında kondansatörün $i_C = C\,dv_C/dt$ ve $v_C = \frac{1}{C}\int i_C\,dt + v_C(t_0)$ bağıntıları ideal op-amp kurallarıyla birleştirilerek türev alıcı ($v_o = -RC\,dv_S/dt$) ve integral alıcı ($v_o = -\frac{1}{RC}\int v_{in}\,dt + v_o(t_1)$) devreleri çıkarıldı. Basamak ve sinüs girişli örneklerle türev alıcının çıkışı $90^\circ$ geciktirdiği, integral alıcının ise $90^\circ$ ileri aldığı ve başlangıç koşulunun çıkışa sabit bir kayma ekleyebildiği görüldü. Kosinüslü sonuçların sinüs biçimine çevrilmesi faz karşılaştırması için kullanıldı. Son olarak yüklü bir kondansatörün op-amp üzerinden boşalması incelendi.

İkinci yarıda birden fazla enerji depolayan eleman içeren ikinci dereceden devrelere geçildi. Kararlı durumda kondansatörün açık, bobinin kısa devre olduğu, geçiş anında ise kondansatör gerilimi ile bobin akımının sürekli olduğu kurallarıyla dört örnekte başlangıç ve son koşullar (gerektiğinde süperpozisyonla) bulundu. Başlangıç ile son değer arasındaki geçişin (doğrudan, yavaş yaklaşarak ya da salınarak) analizi sonraki derse bırakıldı; ardından alternatif akım devrelerine geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
