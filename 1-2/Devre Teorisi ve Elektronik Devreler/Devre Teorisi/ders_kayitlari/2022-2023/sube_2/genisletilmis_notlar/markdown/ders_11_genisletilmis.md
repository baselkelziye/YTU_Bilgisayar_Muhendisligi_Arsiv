# Ders 11 Genişletilmiş Notu: İkinci Dereceden RLC Devreleri ve Sönüm Durumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Derslerin Tekrarı: Birinci ve İkinci Dereceden Devreler
- 2. Sınır Koşulları ve Örnekler
- 3. Üç Geçiş Türüne Giriş
- 4. Kaynaksız Seri RLC Devresi
- 5. Karakteristik Denklemin Kökleri: Alfa ve Omega Sıfır
- 6. Katsayıların Bulunması
- 7. Üç Çözüm Türü
- 8. Kaynaksız Paralel RLC Devresi
- 9. Kaynak Bağlanan (Basamak Yanıtlı) RLC Devreleri
- 10. Diğer Gerilim ve Akımlar
- 11. Dualite
- Örnek Sorular

## 1. Önceki Derslerin Tekrarı: Birinci ve İkinci Dereceden Devreler

Ders, bir önceki haftada başlanan ikinci dereceden (second order) devrelerin tekrarıyla açıldı. Bu haftanın amacı, bu devrelerin doğru gerilim (DC) altındaki analizini tamamlamaktır.

Önceki konularda RC (direnç-kondansatör) ve RL (direnç-bobin) devreleri incelenmişti. Bu devrelerde her zaman iki şey bulunuyordu: başlangıç durumu (initial state) ve sonunda ulaşılacak son durum (final state). Aradaki geçiş yaklaşık $5\tau$ süre içinde tek bir üstel formülle tanımlanıyordu: dolma (şarj) için $1 - e^{-t/\tau}$, boşalma (deşarj) için $e^{-t/\tau}$ biçimi. Geçiş $t_0$ anında değil de örneğin 5 saniyede başlıyorsa üsteki $t$ yerine $t - 5$ yazılıyordu.

Hoca iki elemanın neyi depoladığını hatırlattı: bobinde (indüktör) enerji akım üzerinden manyetik alanda depolanır ve incelenen büyüklük akımdır; kondansatörde (kapasitör) ise incelenen büyüklük gerilimdir.

Slayttaki tanıma göre ikinci dereceden devre, ikinci dereceden bir diferansiyel denklemle tanımlanan devredir. Böyle bir devrede en az bir direnç ve iki enerji depolayan elemanın eşdeğeri bulunur: iki kondansatör, iki bobin ya da bir kondansatör ile bir bobin (ekrandan, 00:10:00). Slaytta dört örnek devre vardı:

| Devre | Kaynak | Elemanlar ve bağlantı |
|---|---|---|
| (a) | $v_s$ gerilim kaynağı | $R$, $L$ ve $C$ kaynağa seri |
| (b) | $i_s$ akım kaynağı | $R$, $C$ ve $L$ kaynağa paralel |
| (c) | $v_s$ gerilim kaynağı | seri $R_1$, ardından paralel kolda $L_1$; seri $R_2$, ardından $L_2$ (iki bobin) |
| (d) | $i_s$ akım kaynağı | paralel $C_1$; seri $R$ üzerinden $C_2$ (iki kondansatör) |

Hoca (a) devresi üzerinden anlattı. Kaynak devredeyken her şey bittiğinde (steady state) kondansatör $V_S$ gerilimine yüklenir. Bu durumda potansiyel farkı kalmadığı için akım durur. DC kararlı durumda bobin kısa devre, kondansatör açık devre gibi davranır.

Kaynak çıkarılıp kondansatörün boşalması beklendiğinde, tek başına bir RC devresinde gerilim düzgün bir üstel eğriyle sıfıra iner. Bobin de devredeyse ilginç bir durum oluşur: kondansatör boşalırken akım bobinde manyetik alan oluşturur, bobin bu enerjiyi depolar ve sonra akım olarak geri vererek kondansatörü yeniden yükler. Hocanın ifadesiyle iki eleman birbirini "fitler". Bu yüzden gerilim sıfıra inerken salınım yapabilir, çok geç ya da çok erken sıfırlanabilir. Bu noktada direncin, yani sönümlendirme parametresinin önemi ortaya çıkar; geçişin karakteristiğini $R$ belirler.

## 2. Sınır Koşulları ve Örnekler

Geçişi analiz etmeden önce sınırdaki koşullar (boundary conditions) bulunur. İki koşul vardır: başlangıç ve son.

- Anahtar $t_0$ anında bir kaynağı devreye bağlıyorsa başlangıçta değerler sıfırdır, son değerler kaynağa göre belirlenir.
- Tersine, başlangıçta devrede bir kaynak varsa ve $t_0$ anında söküldüyse, son durumda (başka kaynak yoksa) her şey sıfıra iner.

Başlangıç durumu, $t_0$ öncesindeki çok uzun süreli durum ($t \to -\infty$ tarafı) için hesaplanır. Bu durum DC kararlı durumdur: bobin kısa devre, kondansatör açık devre alınır.

### 2.1 Örnek 01: Gerilim bölücü ile başlangıç koşulu

Slayttaki soru: "Devredeki anahtar uzun süredir kapalı. $t = t_0$ anında açılıyor. Sınır koşullarını ($i_L$, $v_L$, $i_C$, $v_C$) bulun." (ekrandan, 00:15:00)

Devre şöyledir: $V_1$ kaynağı ve $t = t_0$'da açılan anahtar sol koldadır. Üst hatta $R_1$, ardından bir düğüm gelir. Bu düğümden toprağa $R_2$ bağlıdır. Aynı düğümden sağa doğru seri $L_1$ ve $R_3$, en sağda toprağa $C_1$ vardır.

Hoca kaynağın anahtarla sökülmesinin $V_1(1 - u(t - t_0))$ biçiminde, yani basamak fonksiyonuyla da gösterilebileceğini tahtaya yazdı; bu tür sinyal fonksiyonları önceki haftalarda anlatılmıştı.

Başlangıç ($t < t_0$):

- Bobin kısa devre sayılır. Kondansatör uzun süre önce yüklenmiş olduğundan açık devredir; bu yüzden $L_1$-$R_3$-$C_1$ kolundan akım geçmez: $i_L(t_0^-) = 0$.
- Kolda akım olmadığı için $R_3$ üzerinde gerilim düşmez ve kondansatör $R_2$ üzerindeki gerilime yüklenir. $R_1$ ve $R_2$ gerilim bölücü gibi çalışır:

$$v_C(t_0^-) = V_1 \frac{R_2}{R_1 + R_2}$$

Son durum ($t \to \infty$): Anahtar açıldıktan sonra devrede kaynak kalmaz. Kondansatörde biriken gerilim bobinden akım geçirir, bu akım da kondansatörü besler; bu geçişin analizi dersin devamında yapıldı. Ama sonunda kaynak olmadığından $v_C$ ve $i_L$ sıfıra gider.

### 2.2 Örnek 02: Süperpozisyonla başlangıç koşulu

Slayttaki ikinci soru aynı kalıptadır: anahtar uzun süre kapalı, $t = t_0$'da açılıyor; sınır koşulları isteniyor (ekrandan, 00:20:00). Devre değerleri:

| Eleman | Değer | Konum |
|---|---|---|
| $V_1$ | 2 V | sol kol, anahtarla seri ($t > t_0$'da açık) |
| $R_1$ | 5 kΩ | üst hat, $V_1$ ile orta düğüm arası |
| $C_1$ | 1 μF | orta düğümden toprağa ($I_C$ aşağı, $V_C$ üstü +) |
| $L_1$ | 10 μH | orta düğümden sağa ($I_L$ sağa, $V_L$ solu +) |
| $R_2$ | 5 kΩ | $L_1$ ile $V_2$ arası |
| $V_2$ | 5 V | sağ kol |

Hoca başlangıç değerini bulmak için süperpozisyon kullanılabileceğini söyledi; bu örnek önceki hafta çözülmüştü ve sonuçları $v_C = 3.5$ V, $i_L = 0.3$ mA diye hatırlattı (altyazıda "0.3 mA").

Başlangıç ($t < t_0$), adım adım (ara adım eklendi): Bobin kısa devre, kondansatör açık devre olduğunda orta düğüm için düğüm denklemi:

$$\frac{v_C - 2}{5\,\text{k}\Omega} + \frac{v_C - 5}{5\,\text{k}\Omega} = 0 \;\Rightarrow\; v_C = 3.5\ \text{V}$$

Bobin akımı (şekildeki $I_L$ yönünde, düğümden $V_2$'ye):

$$i_L(t_0^-) = \frac{3.5 - 5}{5\,\text{k}\Omega} = -0.3\ \text{mA}$$

Yani 0.3 mA'lik akım şekildeki okun tersine, $V_2$'den düğüme doğru akar. Kondansatör açık devre olduğundan $i_C = 0$, bobin kısa devre olduğundan $v_L = 0$'dır. (Değerler python ile doğrulandı.)

Son durum ($t \to \infty$): Anahtar açılınca devrede yalnız 5 V'luk $V_2$ kalır. Kondansatör açık devre olduğundan sonunda akım akmaz: $i_L(\infty) = 0$. Akım olmayınca $R_2$ üzerinde gerilim düşmez ve kondansatör $V_2$'ye yüklenir: $v_C(\infty) = 5$ V.

Hoca beklenen grafikleri çizdi: $v_C$ 3.5 V'tan başlayıp 5 V'a yerleşir; bunu düzgün bir dolma eğrisiyle, salınarak ya da çok geç yerleşerek yapabilir. Akım da başlangıç değerinden sıfıra, belki salınarak gider. Geçişin hangi biçimde olduğu bu derste anlatılan yöntemle bulunur.

> **Ders sonrası not:** Hoca anahtar açıldıktan sonra yalnız 5 V kaldığını ve "5 V / 5 kΩ'dan 1 mA, ters yönde −1 mA" geldiğini, akımın "0.3'ten −1 mA'e düşme durumu" olduğunu söyledi. Bobin akımı anlık değişemeyeceği için $t_0^+$ anında akım yine başlangıç değerindedir; 1 mA, 5 V'un tek başına $R_2$ üzerinden geçirebileceği akımın büyüklüğünü gösterir, akımın anlık atladığı bir değer değildir. Akım sonunda sıfıra gider.

## 3. Üç Geçiş Türüne Giriş

Değişim grafiği kondansatörde gerilim, bobinde akım için çizilir. İkisinde de üç farklı durum görülebilir (ekrandan, 00:25:00):

- **Aşırı sönümlü (overdamped):** Erken ve hızlı sönümlenme.
- **Kritik sönümlü (critically damped):** "Ucu ucuna" sönümlenme; son değere tam sınırda oturur.
- **Az sönümlü (underdamped):** Sönüm yetersizdir; son değere ulaşmadan önce uzun süre salınım yapar.

Hoca "sönümlenmek" ile son değere (final state) ulaşmanın kastedildiğini belirtti ve slayta salınan bir sinyal çizdi. Slaytın amacı (Objective of Lecture): seri bağlı direnç, bobin ve kondansatör üzerindeki gerilim ve akım bağıntılarını, birim basamak fonksiyonu 1'den 0'a geçtiğinde ya da bir anahtar kaynağı devreden ayırdığında türetmek; ikinci dereceden denklemin çözümünü bu üç durum için tanımlamak.

RL ve RC devrelerinde bu davranış yoktu, çünkü orada birbirini besleyen iki enerji deposu yoktu. RLC devresinde ise $R$ değerine, $L$ (henry) ve $C$ (farad) değerlerine bağlı olarak elemanlar birbirini salınıma sokabilir.

Hoca seri RLC devresi slaytında bir soru sordu: Slayt kaynağın $t_0$'da eklendiğini mi, çıkarıldığını mı söylüyor? Bir öğrencinin "$t_0$ anında mı çıkarıyoruz" cevabını onayladı. Bu durumda:

- **Başlangıç ($t < t_0$):** $V_S$ devrededir; kondansatör $V_S$'ye yüklenmiştir, yani $v_C = V_S$ ve akım akmaz, $i_L = 0$.
- **Son ($t \to \infty$):** Kaynak çıkarılmıştır ve başka kaynak yoktur (source free). $v_C$ ve $i_L$ sıfıra iner.

Yani $v_C$, $V_S$'den başlayıp sıfıra iner; ama inerken $i_L$'yi tetikler, $i_L$ de onu geri tetikler ve $v_C$ üzerinde salınım oluşabilir.

## 4. Kaynaksız Seri RLC Devresi

### 4.1 KVL denklemi

Slayttaki devre: $R = 2$ kΩ, $L = 10$ μH ve $C = 3$ μF seri bağlı tek bir çevre; çevre akımı $i(t)$ (ekrandan, 00:30:00). Kaynak çıkarıldıktan sonra Kirchhoff'un gerilimler yasası yazılır:

$$\sum v(t) = 0 \quad\Rightarrow\quad v_C(t) + L\frac{di_L(t)}{dt} + R\,i_L = 0$$

Hoca terimleri tek tek açıkladı: dirençteki gerilim $i(t)\cdot R$, bobindeki gerilim $L\,\dfrac{di(t)}{dt}$, kondansatördeki gerilim de $v_C$'dir. Devre seri olduğu için bütün elemanlardan aynı akım geçer; bu yüzden $i_L$ yerine $i$ yazmak bir şey değiştirmez.

### 4.2 Denklemi tek değişkene indirmek

Başlangıç bilgisi $v_C$ üzerinden bilindiği için ($v_C = V_S$) her şey $v_C$ cinsinden yazılır. Kondansatör akımı:

$$i_C(t) = C\frac{dv_C(t)}{dt}, \qquad i_L(t) = i_C(t)$$

Bu ifade dirençteki terime konunca $RC\,\dfrac{dv_C}{dt}$, bobindeki terime konunca türevin türevi olan $LC\,\dfrac{d^2 v_C}{dt^2}$ elde edilir:

$$LC\frac{d^2 v_C(t)}{dt^2} + RC\frac{dv_C(t)}{dt} + v_C(t) = 0$$

İkinci türevi yalnız bırakmak için $LC$'ye bölünür:

$$\frac{d^2 v_C(t)}{dt^2} + \frac{R}{L}\frac{dv_C(t)}{dt} + \frac{1}{LC}v_C(t) = 0$$

Slaytta ayrıca $t > t_0$ için $v_C(t - t_0)$ yazıldığı belirtilir (ekrandan, 00:30:00).

### 4.3 Üstel çözüm denemesi

Hoca bu denklemin $a x^2 + b x + c$ biçimindeki ikinci dereceden bir denkleme benzediğini, türev işleminin bir değişken gibi davrandığını söyledi. Bunu açıkça görmek için $v_C(t) = A e^{s\Delta t}$ yazılır (ekrandan, 00:35:00). Burada $\Delta t$, $t - t_0$ değişimidir. Birinci türev $A s\, e^{s\Delta t}$, ikinci türev $A s^2 e^{s\Delta t}$ olur; $A$ ve $R/L$, $1/(LC)$ katsayıları zamandan bağımsızdır:

$$A s^2 e^{s\Delta t} + \frac{AR}{L} s\, e^{s\Delta t} + \frac{A}{LC} e^{s\Delta t} = 0$$

$$A e^{s\Delta t}\left(s^2 + \frac{R}{L}s + \frac{1}{LC}\right) = 0$$

Çarpımın sıfır olması için ya $A e^{s\Delta t}$ ya da parantez içi sıfır olmalıdır. $A$ katsayılarının analizi (katsayı analizi, coefficient analysis) sonraya bırakıldı; önce parantez içinin kökleri bulunur:

$$s^2 + \frac{R}{L}s + \frac{1}{LC} = 0$$

## 5. Karakteristik Denklemin Kökleri: Alfa ve Omega Sıfır

### 5.1 Kök formülü ve parametreleştirme

İkinci dereceden denklemin kökleri bilinen formülle bulunur: $s_{1,2} = \dfrac{-b \pm \sqrt{b^2 - 4ac}}{2a}$. Önce diskriminanta bakılır: sıfırdan büyükse iki gerçel kök, sıfırsa çakışık kök, sıfırdan küçükse karmaşık kökler vardır.

Denklemdeki katsayılar sabit sayılar değil, devre elemanlarının değerleridir. Bu yüzden iki parametre tanımlanır (ekrandan, 00:40:00):

$$\alpha = \frac{R}{2L}, \qquad \omega_0 = \frac{1}{\sqrt{LC}}$$

Bu tanımlarla karakteristik denklem

$$s^2 + 2\alpha s + \omega_0^2 = 0$$

olur ve kökler sadeleşmiş biçimde yazılır:

$$s_1 = -\alpha + \sqrt{\alpha^2 - \omega_0^2}, \qquad s_2 = -\alpha - \sqrt{\alpha^2 - \omega_0^2}$$

Hoca $\alpha$'daki 2'nin nedenini açıkladı: $b = 2\alpha$ yazılınca kök formülündeki paydadaki $2a$ ile (burada $a = 1$) sadeleşir ve kök içinde 4'lü ifadeler kalmaz. "Neden $2\alpha$ dedik, $\alpha$ diyemez miydik?" sorusuna cevabı, diyebileceğimiz ama o zaman formülde 2'lerin kalacağı oldu. $\omega_0$ da $1/(LC)$'nin karekökü olarak tanımlanır, çünkü denklemde karesi görünür.

### 5.2 Parametrelerin anlamı

Slayttaki tanımlar (ekrandan, 00:40:00):

- $s_1$ ve $s_2$ kökleri **doğal frekanslar** (natural frequencies) diye anılır ve saniyede neper (Np/s) ile ölçülür, çünkü devrenin doğal yanıtıyla ilişkilidir.
- $\omega_0$ **rezonans frekansı** ya da tam adıyla **sönümsüz doğal frekans** (undamped natural frequency) diye anılır, saniyede radyan (rad/s) ile ölçülür.
- $\alpha$ **neper frekansı** ya da **sönüm faktörü** (damping factor) diye anılır, saniyede neper ile ölçülür.

Hoca sezgiyi şöyle verdi: Salınımı sağlayan $\omega_0$'dır. İçinde yalnız $L$ ve $C$ vardır; bobin ile kondansatör birbirini beslediği için salınıma neden olurlar. Sönümlendiren ise dirençtir; $R$ ne kadar büyükse $\alpha$ ve $\alpha^2$ o kadar büyük olur, kök içi pozitif kalır ve kökler gerçel çıkar.

### 5.3 Kökler ne zaman gerçel olmaz?

Hoca sınıfa sordu: $s_1$ ve $s_2$ ne zaman gerçel sayı olmaz? Cevap: $\omega_0^2 > \alpha^2$ olduğunda kök içi negatif olur. Örneğin $\sqrt{4} = 2$ iken $\sqrt{-4} = 2i$, mühendislikte $2j$ yazılır (ekrandan, 00:50:00). Yani kökler karmaşık sayıya dönüşür.

Karmaşık kökler $e^{st}$'nin üssüne gelince $e^{j\omega t}$ biçiminde terimler oluşur. Euler bağıntısıyla bu terimler kosinüs ve sinüse açılır; sinüs ve kosinüs varsa sinyal salınım yapar. Rezonanstan kastedilen de böyle sinüslü, kosinüslü bir sinyaldir.

### 5.4 Kökler ne zaman eşit olur?

Hoca ikinci bir soru sordu: $s_1$ ve $s_2$ ne zaman eşit olur? Bir öğrenci "kökün içi sıfır olduğunda" diye cevap verdi. Bu durumda iki kök de $-\alpha$'dır. Özetle:

- $\alpha = \omega_0$ ise tek (çakışık) kök vardır: **kritik sönümlü**.
- $\alpha > \omega_0$ ise iki farklı gerçel kök vardır: **aşırı sönümlü**. Sönüm faktörü salınım faktörünü bastırır.
- $\omega_0 > \alpha$ ise karmaşık kökler vardır: **az sönümlü**. Salınım faktörü baskındır.

> **Ders sonrası not:** Hoca $\alpha > \omega_0$ durumu için "pozitif real iki kök" dedi. Kökler gerçeldir ama ikisi de negatiftir; $\sqrt{\alpha^2-\omega_0^2} < \alpha$ olduğundan $s_1$ de sıfırdan küçüktür. Hoca dersin devamında köklerin negatif ve gerçel olduğunu kendisi de belirtti.

> **Hocanın vurgusu:** $\alpha$, $\omega_0$ ve aralarındaki ilişki bu dersin en kritik yeridir. Aslında yalnız $s_1$, $s_2$ köklerinin bulunmasıyla ilgilidir ama sık karıştırılır.

### 5.5 Aradan sonra tekrar

Hoca aradan sonra bu kısmı yeniden özetledi. $\alpha = R/(2L)$ ve $\omega_0 = 1/\sqrt{LC}$ tanımları, ikinci dereceden denklemin köklerini yalnız bu iki parametreyle yazabilmek içindir. $\alpha$ sönümlendirici (damping factor), $\omega_0$ salınımı sağlayan parametredir. $R$'nin küçük olması salınımı öne çıkarır; $R$'nin sönümlendirici etkisi yüksekse devre aşırı sönümlü olur. Kökler bulunduktan sonra $A_1 e^{s_1 \Delta t}$ ve $A_2 e^{s_2 \Delta t}$ terimleri, RC devresindeki $e^{-t/\tau}$'nun yerini alır.

> **Ders sonrası not:** Hoca "$\omega_0$'ın fazla olması, yani bobin ve kondansatörün farad ve henry değerlerinin yüksek olması" dedi, sonra cümleyi $R$'nin düşük olması diye düzeltti. $\omega_0 = 1/\sqrt{LC}$ olduğundan $L$ ve $C$ büyüdükçe $\omega_0$ küçülür.

## 6. Katsayıların Bulunması

Genel çözüm iki kökün katkılarının toplamıdır:

$$v_C(t) = v_{C1}(t) + v_{C2}(t) = A_1 e^{s_1 \Delta t} + A_2 e^{s_2 \Delta t}$$

$A_1$ ve $A_2$ katsayıları sınır koşullarından bulunur. Slayttaki adımlar (ekrandan, 01:10:00):

Kondansatör gerilimi zamanın sürekli bir fonksiyonu olmak zorundadır, bu yüzden

$$v_C(t_0^-) = v_C(t_0^+) = v_{C1}(t_0^+) + v_{C2}(t_0^+) = V_S$$

$\Delta t = 0$ alınınca üsteller 1 olur:

$$A_1 e^{s_1(0)} + A_2 e^{s_2(0)} = A_1 + A_2 = V_S$$

İkinci denklem akımdan gelir. Başlangıçta kondansatör açık devredir, akım geçmez:

$$i_C(t_0) = C\frac{dv_C(t_0)}{dt} = \frac{d}{dt}\left[v_{C1}(t_0) + v_{C2}(t_0)\right] = 0$$

Türev alınınca her terimin başına kendi kökü gelir:

$$s_1 A_1 e^{s_1(0)} + s_2 A_2 e^{s_2(0)} = s_1 A_1 + s_2 A_2 = 0$$

İki bilinmeyenli bu iki denklem (yok etme ya da yerine koyma ile) çözülerek $A_1$ ve $A_2$ bulunur. Sonra istenen bir an için, örneğin anahtar $t = 0$'da açıldıysa üçüncü saniyedeki değer için, $\Delta t = 3$ konarak $v_C$ hesaplanır ve birkaç noktada hesaplanarak grafik çizilir.

> **Hocanın vurgusu:** Formüllerin ezberlenmesi istenmiyor; nasıl çıktığının bilinmesi yararlıdır.

> **Ek bilgi (derste anlatılmadı):** İki denklem birlikte çözülürse $A_1 = \dfrac{s_2 V_S}{s_2 - s_1}$ ve $A_2 = \dfrac{-s_1 V_S}{s_2 - s_1}$ bulunur. Bu ifadeler yalnız $s_1 \neq s_2$, yani aşırı sönümlü durumda geçerlidir.

## 7. Üç Çözüm Türü

Slayttaki özet (ekrandan, 01:15:00): kökler $s_{1,2} = -\alpha \pm \sqrt{\alpha^2 - \omega_0^2}$ olduğuna göre üç tür çözüm vardır:

- $\alpha > \omega_0$ ise aşırı sönümlü durum,
- $\alpha = \omega_0$ ise kritik sönümlü durum,
- $\alpha < \omega_0$ ise az sönümlü durum.

Hoca, verilen bir devrede ilk olarak başlangıç ve son koşulların, sonra $R$, $L$, $C$ değerlerinden $\alpha$ ile $\omega_0$ karşılaştırılarak geçişin bu üç kategoriden hangisine girdiğinin bulunabileceğini söyledi.

Hoca az sönümlü durumun koşulunu eleman değerleriyle de yazdı: $\alpha < \omega_0$, yani $\dfrac{R}{2L} < \dfrac{1}{\sqrt{LC}}$. Slaytta bu koşul kapasitans cinsinden $C < 4L/R^2$ diye verilmiştir (ekrandan, 01:20:00).

> **Ders sonrası not:** Hoca slayta $R < \dfrac{2L}{\sqrt{LC}} \Rightarrow R < \dfrac{4L}{C}$ yazdı (ekrandan, 01:15:00). İlk eşitsizlik doğrudur ($\dfrac{2L}{\sqrt{LC}} = 2\sqrt{L/C}$), ama iki tarafın karesi alınınca $R^2 < \dfrac{4L}{C}$ olmalıdır. Bu da slayttaki $C < 4L/R^2$ ile aynıdır.

### 7.1 Aşırı sönümlü durum ($\alpha > \omega_0$)

Bu durum $C > 4L/R^2$ demektir. Hoca bunu, bobin ile kondansatörün birbirini besleyerek oluşturduğu rezonansı $R$'nin azalttığı, bu yüzden kondansatörün yeniden salınıma girmediği biçiminde yorumladı. $s_1$ ve $s_2$ iki farklı, negatif, gerçel sayıdır; negatiflik baştaki $-\alpha$'dan gelir. Çözüm

$$v_C(t) = A_1 e^{s_1 \Delta t} + A_2 e^{s_2 \Delta t}$$

biçimindedir ve iki üstel terimin toplamıdır.

### 7.2 Kritik sönümlü durum ($\alpha = \omega_0$)

Kök içi sıfır olduğundan iki kök de aynıdır: $s_1 = s_2 = -\alpha = -\dfrac{R}{2L}$. Tek bir $s$ vardır; çözüm bu tek kökle yazılır ve iki katsayı yine sınır koşullarından bulunur.

> **Ek bilgi (derste anlatılmadı):** Çakışık kökte iki bağımsız çözüm elde etmek için ikinci terim $t$ ile çarpılır; kritik sönümlü çözümün standart biçimi $v_C(t) = (A_1 + A_2\,\Delta t)\,e^{-\alpha \Delta t}$'dir.

### 7.3 Az sönümlü durum ($\alpha < \omega_0$)

Hoca bunu "en sıkıntılı" durum diye niteledi: devre yine son değere ulaşır ama arada salınımlar olur. Koşul, rezonans frekansı $\omega_0$'ın sönüm faktöründen büyük olmasıdır. Kök içi negatif çıktığı için yeni bir parametre tanımlanır (ekrandan, 01:20:00):

$$\omega_d = \sqrt{\omega_0^2 - \alpha^2}$$

$\omega_d$ sönümlü doğal frekans (damped natural frequency) diye anılır; hoca "açısal frekans" diyenlerin de olduğunu söyledi. Kökler:

$$s_1 = -\alpha + \sqrt{\alpha^2 - \omega_0^2} = -\alpha + j\omega_d, \qquad s_2 = -\alpha - j\omega_d$$

Burada $j = \sqrt{-1}$'dir; slayttaki nota göre matematikçiler sanal sayı için $i$ kullanır, mühendislikte $i$ akımla karışmasın diye $j$ kullanılır.

Salınımın nereden geldiğini görmek için kökler çözümde yerine yazılır (ara adım eklendi):

$$A_1 e^{(-\alpha + j\omega_d)\Delta t} + A_2 e^{(-\alpha - j\omega_d)\Delta t} = e^{-\alpha \Delta t}\left[A_1 e^{j\omega_d \Delta t} + A_2 e^{-j\omega_d \Delta t}\right]$$

Euler bağıntısı kullanılır:

$$e^{j\phi} = \cos\phi + j\sin\phi, \qquad e^{-j\phi} = \cos\phi - j\sin\phi$$

Kosinüs terimleri ve sinüs terimleri ayrı ayrı toplanınca:

$$e^{-\alpha \Delta t}\left[(A_1 + A_2)\cos\omega_d \Delta t + j(A_1 - A_2)\sin\omega_d \Delta t\right]$$

$B_1 = A_1 + A_2$ ve $B_2 = j(A_1 - A_2)$ tanımlanınca çözüm (ekrandan, 01:35:00):

$$e^{-\alpha \Delta t}\left[B_1 \cos\omega_d \Delta t + B_2 \sin\omega_d \Delta t\right]$$

$e^{-\alpha \Delta t}$ çarpanı genliği zamanla azaltan zarfı, köşeli parantez içi salınımı verir. Slayttaki grafikte sinyal sönümlü bir sinüs gibi salınır, zarf $e^{-t}$ biçimindedir ve iki tepe arası süre (periyot) $2\pi/\omega_d$'dir (ekrandan, 01:20:00).

### 7.4 Direnç sıfır olursa

Hoca bir uç durumu sordu: devrede direnç olmazsa ne olur? $R = 0$ ise $\alpha = 0$ olur ve $\omega_0$ her durumda $\alpha$'dan büyüktür. Bu durumda devre son değere hiç ulaşmayan bir rezonansa girer. Pratikte kablonun bile bir direnci olduğu için salınım bir süre sonra söner; ama sürtünme benzeri kayıplar olmasaydı salınım sürerdi.

### 7.5 Üç yanıtın karşılaştırılması

Slayttaki grafikte 1'den başlayıp 0'a inen üç yanıt aynı eksende gösterilir (ekrandan, 01:25:00):

- **Az sönümlü (kırmızı):** Sıfırın altına yaklaşık −0.38'e kadar iner (yaklaşık $t = 2.4$'te), sonra yaklaşık 0.14'e çıkar ve küçülen salınımlarla sıfıra yerleşir.
- **Kritik sönümlü (yeşil):** Başta yavaş, sonra hızlı iner ve salınım yapmadan sıfıra yerleşir.
- **Aşırı sönümlü (mavi):** Başta en hızlı düşen eğridir ama sıfıra yavaş yaklaşır.

Hoca üçünün de aynı son değere oturduğunu, farkın aradaki geçişte olduğunu vurguladı. Kritik sönümlü yanıt son değere en erken yerleşendir; aşırı sönümlü yanıt en hızlı inişi gösterir; az sönümlü yanıt en çok salınımı gösterir.

## 8. Kaynaksız Paralel RLC Devresi

### 8.1 Sınır koşulları

Paralel yapıda bir akım kaynağı $t_0$ anında devreden kaldırılır ve devre yine kaynaksız kalır. Başlangıçta ($t$ çok önce) bobin kısa devre olduğundan kaynak akımının tamamı bobinden geçer: $i_L = I_S$. Bobin kısa devre yaptığı için uçlardaki gerilim sıfırdır; direnç ve kondansatörden akım geçmez ($i_R = 0$, $i_C = 0$, $v = 0$). Son durumda kaynak çıkarıldığı için hepsi sıfırdır. Bu kez incelenen büyüklük $i_L$'dir.

### 8.2 KCL denklemi

Slayttaki devre: $R = 2$ kΩ, $L = 10$ μH ve $C = 3$ μF paralel; akımlar $I_R$, $I_L$, $I_C$ aşağı yönlü, ortak gerilim $v(t)$ (ekrandan, 01:30:00). Düğüm analiziyle:

$$i_R(t) + i_L(t) + i_C(t) = 0, \qquad v(t) = v_R(t) = v_L(t) = v_C(t)$$

$$\frac{v_R(t)}{R} + i_L(t) + C\frac{dv_C(t)}{dt} = 0$$

Başlangıç bilgisi $i_L$ üzerinden bilindiği için ($i_L = I_S$) her şey $i_L$ cinsinden yazılır. Ortak gerilim bobin gerilimidir:

$$v_L(t) = v(t) = L\frac{di_L(t)}{dt}$$

Bu ifade yerine konunca:

$$LC\frac{d^2 i_L(t)}{dt^2} + \frac{L}{R}\frac{di_L(t)}{dt} + i_L(t) = 0$$

$LC$'ye bölünerek:

$$\frac{d^2 i_L(t)}{dt^2} + \frac{1}{RC}\frac{di_L(t)}{dt} + \frac{i_L(t)}{LC} = 0$$

Hoca seri devrede başlangıç bilgisi $v_C = V_S$ olduğu için denklemin $v_C$ cinsinden, burada $i_L = I_S$ olduğu için $i_L$ cinsinden kurulduğunu vurguladı.

### 8.3 Paralel devrede alfa ve omega sıfır

Aynı yöntemle karakteristik denklem $s^2 + 2\alpha s + \omega_0^2 = 0$ biçimine getirilir. Tek fark sönüm faktöründedir:

$$\alpha = \frac{1}{2RC}, \qquad \omega_0 = \frac{1}{\sqrt{LC}}$$

Salınımı sağlayan $\omega_0$ değişmez. Sönümlendirici etki ise direnç paralel bağlı olduğu için $R$'nin tersiyle ifade edilir. Hoca bu türetmenin evde de yapılabileceğini söyledi.

Üç durum yine $\alpha$ ile $\omega_0$ karşılaştırılarak belirlenir. Aşırı sönümlü durumda iki negatif gerçel kök vardır ve katsayılar şu koşullardan bulunur: başlangıçta akım $I_S$ olduğu için $A_1 + A_2 = I_S$; başlangıçta bobin gerilimi sıfır olduğu için $s_1 A_1 + s_2 A_2 = 0$.

Paralel devrede az sönümlü durumun koşulu slaytta $L < 4R^2 C$ diye verilmiştir; çözüm (ekrandan, 01:35:00):

$$i_L(t) = e^{-\alpha \Delta t}\left[B_1 \cos\omega_d \Delta t + B_2 \sin\omega_d \Delta t\right], \qquad B_1 = A_1 + A_2,\; B_2 = j(A_1 - A_2)$$

Genel özet: seri ya da paralel olmasına göre yalnız $\alpha$ değişir, $\omega_0$ hep aynıdır. Aşırı sönümlüde iki negatif kök ve iki katsayı, kritik sönümlüde tek kök, az sönümlüde kosinüs ve sinüs terimleri vardır. Birkaç $t$ değerinde hesap yapılarak sinyal çizilir.

## 9. Kaynak Bağlanan (Basamak Yanıtlı) RLC Devreleri

### 9.1 Seri RLC'ye gerilim kaynağı bağlanması

Şimdiye kadarki durumlar kaynaksızdı. Seri RLC devresine $t_0$ anında bir $V_S$ kaynağı bağlandığında başlangıçta (bu örnekte) her şey sıfırdır, çünkü kaynak daha önce devrede yoktu: $i_L = 0$, $v_L = 0$, $i_C = 0$, $v_C = 0$. Başka örneklerde kondansatör daha önce başka bir gerilime yüklenmiş de olabilir. Son durumda $v_C = V_S$ ve akım sıfırdır. $v_C$ sıfırdan $V_S$'ye geçer.

KVL bu kez kaynağı içerir:

$$v_R + v_L + v_C = V_S$$

Akımlar yine $i = C\,dv_C/dt$ ile $v_C$ cinsinden yazılır. Tek fark denklemin sağ tarafında $V_S$ olmasıdır, çünkü sonunda ulaşılacak değer $V_S$'dir. $\alpha = R/(2L)$ ve $\omega_0 = 1/\sqrt{LC}$ değişmez; üç durum aynı biçimde incelenir.

Çözüme son değer eklenir; örneğin aşırı sönümlü durumda:

$$v_C(t) = V_S + A_1 e^{s_1 \Delta t} + A_2 e^{s_2 \Delta t}$$

Hoca bunu şöyle açıkladı: $s_1$ ve $s_2$ negatif olduğundan üstel terimler zamanla sönümlenir ve $v_C$ giderek $V_S$'ye yaklaşır. Son değer sıfır olsaydı buraya sıfır eklemek bir şey değiştirmezdi. Kritik sönümlü ve az sönümlü çözümlere de aynı biçimde $+V_S$ eklenir.

### 9.2 Paralel RLC'ye akım kaynağı bağlanması

Paralel RLC devresine $t_0$ anında $I_S$ akım kaynağı bağlanırsa başlangıçta bütün gerilim ve akımlar sıfırdır. Son durumda bobin kısa devre olduğu için $i_L = I_S$ olur, diğerleri sıfırdır. KCL bu kez kaynağa eşitlenir ($i_R + i_L + i_C = I_S$) ve yine $i_L$ cinsinden yazılır. $\alpha = 1/(2RC)$ ve $\omega_0 = 1/\sqrt{LC}$ aynıdır. Son değer $I_S$ olduğu için çözüme $+I_S$ eklenir.

## 10. Diğer Gerilim ve Akımlar

Kondansatör gerilimi bulunduktan sonra $t > t_0$ için diğer büyüklükler şu bağıntılarla hesaplanır (ekrandan, 01:40:00):

$$i_C(t) = C\frac{dv_C(t)}{dt}$$

$$i(t) = i_C(t) = i_L(t) = i_R(t) \quad (\text{seri devre})$$

$$v_L(t) = L\frac{di_L(t)}{dt}, \qquad v_R(t) = R\,i_R(t)$$

## 11. Dualite

Dualite (çift yönlülük) teoremine göre şu büyüklükler birbirinin karşılığıdır:

- Direnç $R$ ile iletkenlik $G$ ($G = 1/R$),
- Endüktans $L$ ile kapasitans $C$,
- Gerilim ile akım (ve seri bağlama ile paralel bağlama).

Hoca bir RC örneğiyle anlattı. 5 V'luk bir kaynak 10. saniyede devreye giriyor; $R = 1$ kΩ, $C = 2$ mF. Kondansatör 5 V'a dolar ve dolma formülü $v_C(t) = 5[1 - e^{-(t-10)/\tau}]$'dur. Zaman sabiti $\tau = RC = 1\,\text{k}\Omega \times 2\,\text{mF} = 2$ s'dir. Örneğin $t = 15$ s konursa yaklaşık 4.59 V bulunur (ara adım eklendi). Giriş 10. saniyede verildiği için $5\tau = 10$ s sonra, yani yaklaşık 20. saniyede kondansatör neredeyse tamamen dolar.

Bu devrenin duali kurulduğunda (ekrandan, 01:45:00):

| RC devresi | Dual RL devresi |
|---|---|
| 5 V gerilim kaynağı, 10 s'de giriyor | $5u(t - 10\,\text{s})$ A akım kaynağı |
| $R = 1$ kΩ (seri) | $G_1 = 1$ k (paralel iletkenlik) |
| $C = 2$ mF | $L_1 = 2$ mH |
| $\tau = RC = 2$ s | $\tau = L_1/R_1 = L_1 G_1 = 2$ s |
| $v_C(t) = 5[1 - e^{-(t-10)/2}]$ V | $i_{L1}(t) = 5[1 - e^{-(t-10\,\text{s})/2\,\text{s}}]$ A |

Slayttaki benzetim grafiğinde kaynak akımı 10. saniyede 5 A'e sıçrar, bobin akımı ise üstel olarak 5 A'e yaklaşır. Bobin akımı incelendiğinde RC devresindeki kondansatör gerilimiyle aynı eğri görülür.

Hoca bir başka slaytta bütün devre elemanlarının dualleri alınarak eşdeğer bir devre kurulduğunu gösterdi: 4 V'luk gerilim kaynağı 4 A'lik akım kaynağına, her direnç tersine eşit bir iletkenliğe (örneğin 1 kΩ yerine 1 m(S), 4 kΩ yerine 0.25 m(S)), bobin aynı sayısal değerli kondansatöre, 20 mA'lik akım kaynağı da 20 mV'luk gerilim kaynağına çevrilmişti. Böyle bir dönüşümden sonra karşılık gelen noktadaki dual büyüklük ölçüldüğünde aynı değer elde edilir.
<!-- BELİRSİZ: İkinci dualite slaytının devre şeması ve değerleri karelerde görünmüyor; değerler yalnız altyazıdan alındı ve eksik olabilir (bobin/kondansatör değerleri, "50 mili farad" ya da "mikro" olduğu altyazıda net değil). -->

> **Ek bilgi (derste anlatılmadı):** Dualitede seri bağlı elemanlar paralel bağlı elemanlara, çevre akımları düğüm gerilimlerine karşılık gelir. Bu yüzden seri RLC'nin $\alpha = R/(2L)$ ifadesi, dual paralel devrede $\alpha = G/(2C) = 1/(2RC)$ biçimine dönüşür.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Devredeki anahtar uzun süredir kapalıdır ve $t = t_0$ anında açılır. Sol kolda $V_1$ ve anahtar, üst hatta $R_1$; orta düğümden toprağa $R_2$; orta düğümden sağa seri $L_1$ ve $R_3$; en sağda toprağa $C_1$ bağlıdır. Sınır koşullarını ($i_L$, $v_L$, $i_C$, $v_C$) bulun.

> **Çözüm (derste verilen):** $t < t_0$'da bobin kısa devre, kondansatör açık devredir. $C_1$ kolundan akım geçmez: $i_L = 0$, $i_C = 0$, $v_L = 0$. Kondansatör $R_2$ üzerindeki gerilime yüklenir: $v_C = V_1 R_2/(R_1+R_2)$. $t \to \infty$'da devrede kaynak kalmadığından bütün büyüklükler sıfırdır.

**Soru 2** (ekrandan, 00:20:00): $V_1 = 2$ V, $R_1 = 5$ kΩ, $C_1 = 1$ μF, $L_1 = 10$ μH, $R_2 = 5$ kΩ, $V_2 = 5$ V. Anahtar ($V_1$ ile seri) uzun süredir kapalıdır ve $t = t_0$'da açılır. Sınır koşullarını bulun.

> **Çözüm (derste verilen, işaret ayrıntısı eklendi):** $t < t_0$: düğüm denklemi $(v_C-2)/5\text{k} + (v_C-5)/5\text{k} = 0$'dan $v_C = 3.5$ V. Şekildeki yönde $i_L = (3.5-5)/5\text{k} = -0.3$ mA (0.3 mA, $V_2$'den düğüme doğru). $i_C = 0$, $v_L = 0$. $t \to \infty$: yalnız $V_2$ kalır; $v_C = 5$ V, $i_L = 0$, $i_C = 0$, $v_L = 0$.

**Soru 3** (derste sözlü, 00:26:06): Seri RLC devresinde kaynak için verilen gösterim, kaynağın $t_0$'da devreye girdiğini mi yoksa çıkarıldığını mı söyler; bu durumda başlangıç ve son koşullar nedir?

> **Cevap (derste verilen):** Kaynak $t_0$ anında çıkarılmaktadır. Başlangıçta $v_C = V_S$, $i_L = 0$; son durumda (kaynaksız) $v_C = 0$, $i_L = 0$.

**Soru 4** (derste sözlü, 00:44:04): $s_1$ ve $s_2$ kökleri ne zaman gerçel sayı olmaz?

> **Cevap (derste verilen):** $\omega_0 > \alpha$ olduğunda kök içi ($\alpha^2 - \omega_0^2$) negatif olur ve kökler karmaşık çıkar; bu az sönümlü (salınımlı) durumdur.

**Soru 5** (derste sözlü, 00:47:50): $s_1$ ve $s_2$ ne zaman birbirine eşit olur?

> **Cevap (derste verilen):** Kök içi sıfır olduğunda, yani $\alpha = \omega_0$ iken. İki kök de $-\alpha$ olur; bu kritik sönümlü durumdur.

**Soru 6** (derste sözlü, 01:23:50): Devrede hiç direnç olmazsa ne olur?

> **Cevap (derste verilen):** $\alpha = R/(2L) = 0$ olur, $\omega_0 > \alpha$ her zaman sağlanır ve devre (kayıpsız kabul edilirse) son değere hiç ulaşmayan sürekli bir salınıma girer.

## Dersin Toparlaması

Bu derste ikinci dereceden devrelerin DC altındaki analizi tamamlandı. Önce sınır koşullarının (başlangıç $t_0^-$, son $t \to \infty$) bobini kısa devre, kondansatörü açık devre sayarak nasıl bulunduğu iki örnekle tekrar edildi. Ardından kaynaksız seri RLC devresi için KVL'den $v_C$ cinsinden ikinci dereceden diferansiyel denklem, $Ae^{st}$ denemesiyle de karakteristik denklem $s^2 + 2\alpha s + \omega_0^2 = 0$ elde edildi. Seri devrede $\alpha = R/(2L)$, paralel devrede $\alpha = 1/(2RC)$, ikisinde de $\omega_0 = 1/\sqrt{LC}$'dir. $\alpha$ ile $\omega_0$'ın karşılaştırılması geçişin aşırı sönümlü, kritik sönümlü ya da az sönümlü olacağını belirler. Katsayılar başlangıç değeri ve başlangıçtaki türev koşuluyla bulunur. Kaynak bağlanan devrelerde çözüme son değer eklenir. Son olarak $R \leftrightarrow G$, $L \leftrightarrow C$, $v \leftrightarrow i$ eşleşmesine dayanan dualite ilkesi bir RC/RL örneğiyle gösterildi.

Hocanın ders başındaki açıklamasına göre bu konudan sonra AC (sinüzoidal) devrelere geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
