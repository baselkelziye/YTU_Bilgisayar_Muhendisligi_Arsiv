# Ders 11 Çalışma Özeti

## Genel Konular

- İkinci dereceden devreler (2nd Order Circuits)
  - İkinci dereceden devre, ikinci dereceden bir diferansiyel denklemle tanımlanır. Devrede en az bir direnç ve iki enerji depolayan elemanın eşdeğeri bulunur: iki kondansatör, iki bobin ya da bir kondansatör ve bir bobin (ekrandan, 00:10:00).
  - Slayttaki dört örnek devre: (a) $v_s$ kaynağına seri $R$, $L$, $C$; (b) $i_s$ kaynağına paralel $R$, $C$, $L$; (c) $v_s$, $R_1$, $L_1$, $R_2$, $L_2$ (iki bobin); (d) $i_s$, $C_1$, $R$, $C_2$ (iki kondansatör).
  - RL ve RC devrelerinde tek enerji deposu vardı; geçiş $e^{-t/\tau}$ ya da $1-e^{-t/\tau}$ biçimindeydi ve yaklaşık $5\tau$ sürede tamamlanıyordu. RLC devresinde kondansatör boşalırken bobinde manyetik alan oluşur, bobin de enerjiyi geri verip kondansatörü yeniden yükler; bu karşılıklı besleme salınıma yol açabilir.
- Sınır koşulları (boundary conditions) tekrarı
  - Başlangıç durumu $t_0^-$ (çok önceden beri süren durum), son durum $t \to \infty$ için bulunur. DC kararlı durumda bobin kısa devre, kondansatör açık devre gibi davranır.
  - Örnek 01: anahtar uzun süre kapalı, $t = t_0$ anında açılıyor; kaynak $V_1(1-u(t-t_0))$ biçiminde gösterilebilir. $R_1$, $R_2$, $L_1$, $R_3$, $C_1$ devresinde $v_C(t_0^-) = V_1 \dfrac{R_2}{R_1+R_2}$, $i_L(t_0^-) = 0$; son durumda kaynak olmadığından ikisi de sıfıra gider (ekrandan, 00:15:00).
  - Örnek 02: $V_1 = 2$ V, $R_1 = 5$ kΩ, $C_1 = 1$ μF, $L_1 = 10$ μH, $R_2 = 5$ kΩ, $V_2 = 5$ V. $v_C(t_0^-) = 3.5$ V, $|i_L(t_0^-)| = 0.3$ mA; son durumda $v_C = 5$ V, $i_L = 0$ (ekrandan, 00:20:00).
- Üç geçiş türü
  - Aşırı sönümlü (overdamped), kritik sönümlü (critically damped), az sönümlü (underdamped). Başlangıç ve son değerler aynı olsa da aradaki geçişin biçimi bu üç türden birine girer (ekrandan, 00:25:00).
- Kaynaksız seri RLC devresi (KVL ile)
  - $v_C + L\dfrac{di_L}{dt} + R\,i_L = 0$, $i_L = i_C = C\dfrac{dv_C}{dt}$ (ekrandan, 00:30:00).
  - Buradan $\dfrac{d^2 v_C}{dt^2} + \dfrac{R}{L}\dfrac{dv_C}{dt} + \dfrac{1}{LC} v_C = 0$.
  - $v_C(t) = A e^{s\Delta t}$ denenince karakteristik denklem $s^2 + \dfrac{R}{L}s + \dfrac{1}{LC} = 0$ olur (ekrandan, 00:35:00).
- $\alpha$ ve $\omega_0$
  - $\alpha = \dfrac{R}{2L}$ (neper frekansı, sönüm faktörü, Np/s), $\omega_0 = \dfrac{1}{\sqrt{LC}}$ (rezonans frekansı ya da sönümsüz doğal frekans, rad/s) (ekrandan, 00:40:00).
  - Karakteristik denklem $s^2 + 2\alpha s + \omega_0^2 = 0$ olur; kökler $s_{1,2} = -\alpha \pm \sqrt{\alpha^2 - \omega_0^2}$. Kökler doğal frekanslar (natural frequencies) diye anılır.
- Katsayıların ($A_1$, $A_2$) bulunması
  - Genel çözüm $v_C(t) = A_1 e^{s_1 \Delta t} + A_2 e^{s_2 \Delta t}$.
  - Kondansatör gerilimi sürekli olduğundan $A_1 + A_2 = V_S$; $i_C(t_0) = 0$ olduğundan $s_1 A_1 + s_2 A_2 = 0$ (ekrandan, 01:10:00).
- Üç çözüm türü (ekrandan, 01:15:00)
  - $\alpha > \omega_0$: aşırı sönümlü; iki farklı, negatif, gerçel kök.
  - $\alpha = \omega_0$: kritik sönümlü; tek (çakışık) kök $s = -\alpha$.
  - $\alpha < \omega_0$: az sönümlü; karmaşık eşlenik kökler $s_{1,2} = -\alpha \pm j\omega_d$, $\omega_d = \sqrt{\omega_0^2 - \alpha^2}$ (ekrandan, 01:20:00).
  - Az sönümlü çözüm: $e^{-\alpha\Delta t}[B_1 \cos\omega_d \Delta t + B_2 \sin\omega_d \Delta t]$, $B_1 = A_1 + A_2$, $B_2 = j(A_1 - A_2)$.
- Kaynaksız paralel RLC devresi (KCL ile)
  - $i_R + i_L + i_C = 0$, $v_R = v_L = v_C = L\dfrac{di_L}{dt}$ (ekrandan, 01:30:00).
  - $\dfrac{d^2 i_L}{dt^2} + \dfrac{1}{RC}\dfrac{di_L}{dt} + \dfrac{i_L}{LC} = 0$; $\alpha = \dfrac{1}{2RC}$, $\omega_0 = \dfrac{1}{\sqrt{LC}}$ aynı kalır.
  - Başlangıçta $i_L = I_S$, $v_L = 0$; katsayılar $A_1 + A_2 = I_S$ ve $s_1 A_1 + s_2 A_2 = 0$ ile bulunur.
- Kaynaklı (basamak yanıtlı) RLC devreleri
  - Seri RLC'ye $t_0$ anında $V_S$ bağlanırsa denklemin sağ tarafı $V_S$ olur; $\alpha$ ve $\omega_0$ değişmez, çözüme $+V_S$ eklenir.
  - Paralel RLC'ye $I_S$ bağlanırsa son durumda $i_L \to I_S$ olur; çözüme $+I_S$ eklenir.
- Diğer gerilim ve akımlar (ekrandan, 01:40:00)
  - $v_C$ bulunduktan sonra $i_C = C\dfrac{dv_C}{dt}$, seri devrede $i = i_C = i_L = i_R$, $v_L = L\dfrac{di_L}{dt}$, $v_R = R\,i_R$.
- Dualite (çift yönlülük)
  - $R \leftrightarrow G$, $L \leftrightarrow C$, gerilim $\leftrightarrow$ akım, seri $\leftrightarrow$ paralel eşleşir.
  - RC örneği: 5 V, $t = 10$ s'de giriyor, $R = 1$ kΩ, $C = 2$ mF, $\tau = 2$ s. Dual devre: $5u(t-10\,\text{s})$ A akım kaynağı, $G_1 = 1$ k(S), $L_1 = 2$ mH; $\tau = L_1 G_1 = 2$ s, $i_{L1}(t) = 5[1 - e^{-(t-10)/2}]$ A. İki devrede aynı eğri elde edilir (ekrandan, 01:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- $\alpha$ ile $\omega_0$ arasındaki ilişki dersin en kritik yeri
  - Hoca ara öncesinde bu kısmı "bu dersin en kritik yeri" diye niteledi ve aradan sonra yeniden anlattı. Üç geçiş türü yalnız $\alpha$ ve $\omega_0$ karşılaştırmasına bağlıdır.
- Direnç sönümlendirir, $LC$ salınım yaratır
  - $R$ büyüdükçe $\alpha$ büyür ve devre aşırı sönümlüye kayar. $\omega_0$ yalnız $L$ ve $C$'ye bağlıdır; salınımı sağlayan parametredir.
  - $R = 0$ olursa $\alpha = 0$ olur ve devre (teoride) hiç sönmeyen bir salınıma girer.
- Ezber değil, türetme
  - Formüllerin ezberlenmesini istemediğini, nasıl çıktığının bilinmesinin yararlı olduğunu söyledi.
- Grafikteki üç durum
  - Kritik sönümlü yanıt son değere en erken yerleşendir; aşırı sönümlü yanıt başta en hızlı düşer ama yavaş oturur; az sönümlü yanıt en çok salınım yapar.

## Kısa Tekrar Notları

- DC kararlı durumda bobin kısa devre, kondansatör açık devre.
- Kondansatör gerilimi ve bobin akımı anlık değişmez (süreklidir).
- Seri RLC: $\alpha = R/(2L)$; paralel RLC: $\alpha = 1/(2RC)$; ikisinde de $\omega_0 = 1/\sqrt{LC}$.
- $s_{1,2} = -\alpha \pm \sqrt{\alpha^2 - \omega_0^2}$.
- $\alpha > \omega_0$ aşırı, $\alpha = \omega_0$ kritik, $\alpha < \omega_0$ az sönümlü.
- Az sönümlüde $\omega_d = \sqrt{\omega_0^2 - \alpha^2}$ ve yanıt $e^{-\alpha t}$ zarflı sinüs/kosinüstür.
- Katsayılar başlangıç değeri ve başlangıçtaki türev (akım) koşuluyla bulunur.
- Kaynak bağlanan devrelerde çözüme son değer ($V_S$ ya da $I_S$) eklenir.
- Dualite: $R\leftrightarrow G$, $L\leftrightarrow C$, $v\leftrightarrow i$.

## Detaylı Açıklamalar

- Ders bir önceki haftanın tekrarıyla başladı. RL ve RC devrelerinde yalnız başlangıç ve son durum bulunup aradaki geçiş tek bir üstel formülle yazılıyordu. Kondansatör ve bobin birlikte kullanıldığında ise kondansatör boşalırken bobin manyetik alanda enerji depolar, ardından bu enerjiyi akım olarak geri verip kondansatörü yeniden yükler. Böylece geçiş sırasında salınım oluşabilir ve geçişin biçimini direnç belirler.
- Örnek 01'de anahtar uzun süredir kapalıdır. Bobin kısa devre, kondansatör açık devre sayılınca $R_3$ kolundan akım geçmez ($i_L = 0$) ve kondansatör $R_2$ üzerindeki gerilime yüklenir: $v_C = V_1 R_2/(R_1+R_2)$. Anahtar açılınca devrede kaynak kalmaz; kondansatörün enerjisi bobin ve dirençler üzerinden boşalır ve sonunda $v_C$ ile $i_L$ sıfır olur.
- Örnek 02'de anahtar kapalıyken $C_1$'in bulunduğu düğüm için düğüm denklemi $(v_C - 2)/5\text{k} + (v_C - 5)/5\text{k} = 0$ yazılırsa $v_C = 3.5$ V çıkar. Bobin akımı $(3.5 - 5)/5\text{k} = -0.3$ mA'dir; yani 0.3 mA'lik akım şekildeki $I_L$ okunun tersine, $V_2$ kaynağından düğüme doğru akar. Anahtar açılınca yalnız $V_2$ kalır; sonunda kondansatör 5 V'a yüklenir ve akım sıfırlanır. (Değerler python ile doğrulandı.)
- Seri RLC devresinde KVL ve $i = C\,dv_C/dt$ kullanılarak her şey $v_C$ cinsinden yazılır ve ikinci dereceden denklem elde edilir. $Ae^{st}$ denemesiyle türev işlemi $s$ çarpanına dönüşür, diferansiyel denklem ikinci dereceden cebirsel bir denkleme iner. $A e^{st}$ çarpanı sıfır olamayacağından parantez içi, yani karakteristik denklem sıfır olmalıdır.
- $\alpha = R/(2L)$ seçimindeki 2, kök formülündeki $2a$ paydasıyla sadeleşip köklerin $-\alpha \pm \sqrt{\alpha^2-\omega_0^2}$ gibi yalın yazılması içindir.
- Kökün içi negatif olursa ($\omega_0 > \alpha$) kökler karmaşık çıkar. Euler bağıntısı ($e^{j\phi} = \cos\phi + j\sin\phi$) ile $e^{j\omega_d t}$ ve $e^{-j\omega_d t}$ terimleri birleştirildiğinde kosinüs ve sinüs terimleri elde edilir; salınım buradan gelir.
- Paralel RLC devresinde başlangıçta bobin akımı bilindiği için ($i_L = I_S$) denklem $i_L$ cinsinden kurulur. Direnç paralel olduğundan sönüm faktörü $1/(2RC)$ olur; $\omega_0$ değişmez.
- Dualite: bir devredeki her eleman dual karşılığıyla değiştirilirse (gerilim kaynağı yerine aynı sayısal değerli akım kaynağı, direnç yerine iletkenlik, kondansatör yerine bobin) dual büyüklük aynı eğriyi izler. RC devresindeki kondansatör gerilimi ile dual RL devresindeki bobin akımı aynı biçimde değişir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
