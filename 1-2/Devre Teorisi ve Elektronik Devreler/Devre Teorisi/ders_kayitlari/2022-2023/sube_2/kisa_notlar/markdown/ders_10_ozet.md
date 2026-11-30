# Ders 10 Çalışma Özeti

## Genel Konular

- Birinci dereceden op-amp devreleri (1st Order Op Amp Circuits)
  - Önceki op-amp devrelerinde (eviren, evirmeyen yükselteç) yalnız direnç vardı. Türev ve integral alıcı devrelerde bir kondansatör kullanılır (ekrandan, 00:05:00).
  - Türev ve integral alma özelliği kondansatörün akım-gerilim bağıntılarından gelir (ekrandan, 00:10:00):
    - $i_C(t) = C\,\dfrac{dv_C}{dt}$
    - $v_C(t) = \dfrac{1}{C}\displaystyle\int_{t_0}^{t_1} i_C(t)\,dt + v_C(t_0)$
  - $v_C(t_0)$ kondansatörün başlangıçtaki ön yüklemesini gösterir; kondansatör boşsa sıfırdır.
- İdeal op-amp kabulleri
  - Girişler arası direnç sonsuz kabul edilir, girişlere akım kaçmaz.
  - Girişler arası gerilim farkı sıfırdır; artı giriş topraktaysa eviren giriş de 0 V olur (sanal toprak).
- Türev alıcı (differentiator)
  - Kondansatör kaynağa seri, $R$ geri besleme yolundadır (ekrandan, 00:15:00).
  - $i_C = i_R$, $i_R = \dfrac{0 - v_o}{R}$ ve $v_C = v_S$ olduğundan $v_o(t) = -RC\,\dfrac{dv_S}{dt}$.
  - Örnek 1: $R = 20$ kΩ, $C = 40$ μF, 3 V'luk basamak giriş $t = 5$ s'de veriliyor. $\tau = RC = 0.8$ s, $5\tau = 4$ s. $t < 5$ s ve $t > 9$ s için $v_o = 0$ V; arada üstel bir darbe çıkar (ekrandan, 00:20:00).
  - Örnek 2: $R = 2$ kΩ, $C = 0.1$ μF, $v_S = 2\sin(500t)$ V. $v_o = -0.2\cos(500t)$ V $= 0.2\sin(500t - 90^\circ)$ V (ekrandan, 00:25:00 ve 00:30:00).
- Kosinüsten sinüse dönüşüm
  - $\cos x = \sin(x + 90^\circ)$; eksi işaret $180^\circ$ kaydırmayla atılır. Faz açısı $\pm 180^\circ$ içinde tutulur, bu yüzden $-180^\circ$ eklenir (ekrandan, 00:30:00).
- İntegral alıcı (integrator)
  - $R$ girişte, kondansatör geri besleme yolundadır.
  - $\dfrac{v_S}{R} = -C\,\dfrac{dv_o}{dt}$ olduğundan $v_o(t_2) = -\dfrac{1}{RC}\displaystyle\int_{t_1}^{t_2} v_{in}(t)\,dt + v_o(t_1)$.
  - Örnek 3: $R = 25$ kΩ, $C = 5$ nF, $v_S = 3\sin(6.24\text{k}\,t)$ V. $v_o(t) = 3.85\sin(6.24\text{k}\,t + 90^\circ) - 3.85$ V (ekrandan, 00:35:00).
- Kondansatörün boşalması ve op-amp çıkışı
  - Örnek 4: önceden yüklü kondansatör $R_1$ üzerinden boşalır; çıkışta $R_2/R_1$ oranında ölçeklenmiş üstel boşalma eğrisi görülür (ekrandan, 00:40:00 ve 00:45:00).
- İkinci dereceden (RLC) devreler
  - Tek enerji depolayan elemanlı RL ve RC devreleri birinci derecedir. İki ya da daha çok enerji depolayan eleman (iki kondansatör, iki bobin, bir bobin ve bir kondansatör) varsa devre ikinci derecedir.
  - Bu devrelerde elemanlardan biri boşalırken diğerini besleyebilir; kararlı duruma gelmeden önce salınım olabilir.
  - İlk iş başlangıç ($t_0^-$) ve son ($t \to \infty$) koşulları bulmaktır; aradaki geçiş sonraki derse kaldı.
- Sınır koşulları (Boundary Conditions) (ekrandan, 01:10:00)
  - Kararlı durumda kondansatör açık devre ($i_C = 0$), bobin kısa devredir ($v_L = 0$).
  - Geçiş anında kondansatör gerilimi ve bobin akımı süreklidir: $v_C(t_0^+) = v_C(t_0^-)$, $i_L(t_0^+) = i_L(t_0^-)$.
- Sınır koşulu örnekleri
  - RLC devresi (R1, R2, R3, L1, C1): $i_L(t_0^-) = 0$, $i_C(t_0^-) = 0$, $v_L(t_0^-) = 0$, $v_C(t_0^-) = \dfrac{R_2}{R_1 + R_2}V_1$; kaynak kalkınca sonsuzda hepsi sıfır (ekrandan, 01:15:00).
  - 2 V ve 5 V kaynaklı RLC devresi: süperpozisyonla $v_C(t_0^-) = 1 + 2.5 = 3.5$ V, $i_L(t_0^-) = -0.3$ mA; sonsuzda $v_C = 5$ V, $i_L = 0$ (ekrandan, 01:20:00).
  - İki bobinli devre: başlangıçta $i_{L1} = -1$ mA, $i_{L2} = 1$ mA; sonda $i_{L1} = -1$ mA, $i_{L2} = 1.4$ mA (ekrandan, 01:25:00).
  - İki kondansatörlü ve bir bobinli devre: başlangıçta $v_C = 4$ V, $i_L = -1$ mA; sonda $v_C = 1$ V, $i_L = 0$ (ekrandan, 01:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kondansatörün iki temel bağıntısı mutlaka bilinmeli
  - Gerilimdeki değişim akımı verir; akım-zaman grafiğinin altındaki alan gerilimi verir.
- Op-amp devrelerinde kondansatörün asıl görevi faz kaydırmaktır
  - Türev alıcıda çıkış girişin 90° gerisinde kalır (lagging).
  - İntegral alıcıda çıkış girişin 90° önüne geçer (leading).
  - Genlikteki değişimi $R$ ve $C$ değerleri belirler.
- Sinüsün türevi kosinüs, sinüsün integrali eksi kosinüstür
  - İşaretler, iki sinyalin faz farkını karşılaştırırken önemlidir.
- Türev ve integral alıcı formüllerini ezberlemek gerekmez
  - İdeal op-amp kurallarından ve kondansatör bağıntılarından kolayca yeniden çıkarılabilir.
- İkinci dereceden devrelerde 5τ kuralı tek başına geçerli değildir
  - İki enerji depolayan eleman birbirini beslediği için son duruma oturma 5τ'dan daha uzun sürebilir.
- Akım yönüne dikkat
  - Süperpozisyonla bulunan akımlar, şemada tanımlanan yönle karşılaştırılarak işaretlenir.

## Kısa Tekrar Notları

- $i_C = C\,dv_C/dt$; $v_C = \frac{1}{C}\int i_C\,dt + v_C(t_0)$.
- İdeal op-amp: girişlere akım girmez, iki giriş aynı gerilimdedir.
- Türev alıcı: $v_o = -RC\,dv_S/dt$; çıkış 90° geride.
- İntegral alıcı: $v_o = -\frac{1}{RC}\int v_{in}\,dt + v_o(t_1)$; çıkış 90° önde. Başlangıç koşulu çıkışa sabit bir kayma (offset) ekleyebilir.
- $\cos x = \sin(x + 90^\circ)$, $-\sin x = \sin(x - 180^\circ)$.
- Basamak girişte türev alıcının çıkışı yalnız kondansatör dolarken (yaklaşık $5\tau$ boyunca) sıfırdan farklıdır.
- Kararlı durum: C açık devre, L kısa devre.
- Geçişte $v_C$ ve $i_L$ ani değişmez.
- İkinci dereceden devre analizinin ilk adımı: $t_0^-$ ve $t \to \infty$ değerlerini bulmak. Birden çok kaynak varsa süperpozisyon kullanılabilir.
- $v_C$ başlangıçtan son değere üç farklı biçimde gidebilir (doğrudan, yavaş yaklaşarak ya da salınarak); hangisi olacağını $R$, $L$, $C$ belirler.

## Detaylı Açıklamalar

- Türev alıcının çıkarımı
  - Kondansatör girişte kaynakla seri, $R$ eviren giriş ile çıkış arasındadır (ekrandan, 00:15:00). Artı giriş toprakta olduğu için eviren giriş de 0 V'tur ve op-amp girişine akım girmez. Bu yüzden kondansatör akımı aynen direnç akımına eşittir: $C\,\dfrac{dv_C}{dt} = \dfrac{0 - v_o}{R}$. Kondansatörün sağ ucu 0 V'ta olduğundan $v_C = v_S$ olur ve $v_o(t) = -RC\,\dfrac{dv_S}{dt}$ bulunur. Çıkış girişin türevinin $-RC$ katıdır.
- Örnek 1: basamak girişli türev alıcı
  - 3 V'luk giriş 5. saniyede veriliyor; $R = 20$ kΩ, $C = 40$ μF, $\tau = RC = 0.8$ s (ekrandan, 00:20:00). 5. saniyeden önce devrede gerilim olmadığından $v_o = 0$ V. Kondansatör yaklaşık $5\tau = 4$ s sonra, yani 9. saniyede tamamen dolar; artık akım geçmez ve $v_o$ yine 0 V olur. Arada kondansatör dolarken çıkışta $3\,e^{-(t-5)/0.8}$ V genlikli üstel bir darbe görülür.
  - > **Ders sonrası not:** Slaytta $v_o(t) = 3\,V\,e^{-(t-5s)/0.8s}$ yazıyor; bu, $v_C$'nin boşalma ifadesiyle ($3e^{-(t-5)/0.8}$) türev alınmasından çıkıyor. Dolan kondansatör için $v_C = 3\,(1 - e^{-(t-5)/0.8})$ V alınırsa $v_o = -RC\,dv_C/dt = -3\,e^{-(t-5)/0.8}$ V bulunur (python ile kontrol edildi). Eviren yapıda pozitif bir basamak büyük olasılıkla negatif bir çıkış darbesi verir.
- Örnek 2: sinüs girişli türev alıcı
  - $RC = 2000 \cdot 10^{-7} = 0.2$ ms. $v_o = -(0.2\,\text{ms})(2\,\text{V})(500)\cos(500t) = -0.2\cos(500t)$ V, $t > 0$ için; $t < 0$ için 0 V (ekrandan, 00:25:00). Sinüs biçimine çevirince $v_o = -0.2\sin(500t + 90^\circ) = 0.2\sin(500t + 90^\circ - 180^\circ) = 0.2\sin(500t - 90^\circ)$ V olur (ekrandan, 00:30:00). Genlik 2 V'tan 0.2 V'a, 10 kat düştü; çıkış girişin 90° gerisinde.
- İntegral alıcının çıkarımı
  - Bu kez kondansatör geri besleme yolunda, $R$ girişte. Direnç akımı $v_S/R$, kondansatör akımı $C\,\dfrac{d(0 - v_o)}{dt}$ olur. İkisi eşitlenip iki tarafın integrali alınınca $v_o(t_2) = -\dfrac{1}{RC}\displaystyle\int_{t_1}^{t_2} v_{in}\,dt + v_o(t_1)$ bulunur. $v_o(t_1)$ terimi kondansatörde önceden biriken gerilimi taşır.
- Örnek 3: sinüs girişli integral alıcı
  - $R = 25$ kΩ, $C = 5$ nF, $\dfrac{1}{RC} = 8000$ s$^{-1}$, $v_S = 3\sin(6.24\text{k}\,t)$ V (ekrandan, 00:35:00). İntegral sonucu genlik $\dfrac{3 \cdot 8000}{6240} \approx 3.85$ V olur. $t_1 = 0$ ve $v_o(0) = 0$ ile $v_o(t_2) = 3.85\sin(6.24\text{k}\,t_2 + 90^\circ) - 3.85$ V. Çıkış girişin 90° önündedir. Sabit $-3.85$ V kayma, integralin alt sınırından gelir; kondansatör gerilimi süreksiz olamayacağı için çıkış $t = 0$'da 0 V'tan başlamak zorundadır (python ile kontrol edildi).
  - > **Ders sonrası not:** Hoca kaymayı sözlü olarak "3.85'e oturmuş" diye anlattı; slayttaki ifadede kayma $-3.85$ V'tur.
- Örnek 4: yüklü kondansatörün op-amp üzerinden boşalması
  - Şema: kondansatörün sol ucu $R_1$ üzerinden toprağa, sağ ucu eviren girişe bağlı; $R_2$ geri beslemede (ekrandan, 00:45:00). Kaynak yoktur, kondansatör $R_1$ üzerinden boşalır: $i_{R1} = -v_C/R_1$, $i_C = i_{R1}$, $t \to \infty$ için $v_C \to 0$, $i_C \to 0$ (ekrandan, 00:40:00). $v_C(t) = v_C(t_0)\,e^{-(t-t_0)/(R_1C)}$ ve $i_{R2} = -i_C$ kullanılarak çıkış $v_o(t) = \dfrac{R_2}{R_1}v_C(t_0)\,e^{-(t-t_0)/(R_1C)}$ olarak yazıldı.
  - > **Ders sonrası not:** Slayttaki eşitlikler ($i_{R2} = -i_C$, $i_{R2} = -v_o/R_2$, $i_C = -v_C/R_1$) birlikte $v_o = -\dfrac{R_2}{R_1}v_C(t)$ verir; slayttaki son ifadede eksi işaret büyük olasılıkla atlanmıştır.
- Sınır koşulları
  - Kararlı durumda kondansatör tamamen dolmuştur, uçları arasında akım sürecek potansiyel farkı kalmaz ve açık devre gibi davranır. Bobin manyetik alanında enerjiyi depolayıp doyduğunda akıma karşı koymaz ve kısa devre gibi davranır. Geçiş anında kondansatör gerilimi ve bobin akımı sıçramaz (ekrandan, 01:10:00).
- RLC örneği (2 V ve 5 V kaynaklı devre)
  - Şema: V1 = 2 V, R1 = 5 kΩ, C1 düğümden toprağa, L1 = 10 μH ve R2 = 5 kΩ üzerinden V2 = 5 V; V1 $t_0$'da devreden çıkar (ekrandan, 01:20:00). $t_0^-$'da C açık, L kısa devre. Süperpozisyonla: yalnız 2 V varken $v_C = \frac{5}{10}\cdot 2 = 1$ V, yalnız 5 V varken $v_C = \frac{5}{10}\cdot 5 = 2.5$ V; toplam 3.5 V. Akım: 2 V'tan 0.2 mA, 5 V'tan ters yönde 0.5 mA; şemadaki $I_L$ yönüne göre $-0.3$ mA. Sonsuzda yalnız 5 V kalır: $v_C = 5$ V, $i_L = 0$. Hoca slaytta işaretin $+0.3$ yazılmasının büyük olasılıkla bir hata olduğunu söyledi.
- İki bobinli örnek
  - Şema: V1 = 2 V ve R1 = 5 kΩ (anahtarlı kol), L2 = 40 μH düğümden toprağa, L1 = 10 μH ve R2 = 5 kΩ üzerinden V2 = 5 V (ekrandan, 01:25:00). Başlangıçta yalnız 5 V'luk kol etkindir: $|i| = 5/5\text{k} = 1$ mA; $i_{L1} = -1$ mA, $i_{L2} = 1$ mA. Anahtar kapandıktan uzun süre sonra L2 kısa devre olduğundan $i_{L2} = 2/5 + 5/5 = 1.4$ mA, $i_{L1} = -1$ mA (python ile kontrol edildi).
- İki kondansatörlü örnek
  - Son durum şeması: V1 = 1 V, L1 = 10 μH, paralel C1 = C2 = 1 μF, R2 = 3 kΩ (ekrandan, 01:30:00). Başlangıçta $v_C = 4$ V, $i_L = -1$ mA; sonda iki kondansatör de 1 V'a dolar ve akım sıfıra iner.
  - <!-- BELİRSİZ: Başlangıç ($t < t_0$) şemasının karesi yok. Altyazıdan 1 kΩ'luk ek bir direnç ve 5 V'luk ikinci kaynak olduğu anlaşılıyor; hocanın sözlü ara hesapları karışık, yalnız sonuçlar (4 V, -1 mA) aktarıldı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
