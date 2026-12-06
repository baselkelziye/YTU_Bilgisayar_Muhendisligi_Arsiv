# Ders 4 Çalışma Özeti

## Genel Konular

- Sabit nokta iterasyonu sorusunun çözümü
  - Soru (ekrandan, 00:15:00): $f(x) = x^3 - x - 3$ fonksiyonunun kökü, yakınsayan iki farklı $g(x)$ ile sabit nokta iterasyonu (tekrarlama metodu) kullanılarak ayrı ayrı bulunacak. Başlangıç $x_0 = 1.5$; seçilen $g(x)$'lerden en az biri gerçek kök olan $1.67$'ye yaklaşmalı; işlemlerde 3 basamak yuvarlama kullanılacak.
  - $x^3 - x - 3 = 0$ denkleminde $x$ yalnız bırakılarak üç aday bulunur (ekrandan, 00:15:00):
    - $x = x^3 - 3$, yani $g(x) = x^3 - 3$, $x_{i+1} = x_i^3 - 3$.
    - $x^3 = x + 3 \Rightarrow x = \sqrt[3]{x + 3}$, yani $g(x) = \sqrt[3]{x + 3}$.
    - $x(x^2 - 1) = 3 \Rightarrow x = \dfrac{3}{x^2 - 1}$, yani $g(x) = \dfrac{3}{x^2 - 1}$.
  - İterasyonlar ($x_0 = 1.5$):
    - $g(x) = x^3 - 3$: $0.375$, $-2.947$, ... ıraksar.
    - $g(x) = \sqrt[3]{x + 3}$: $1.651$, $1.669$, ... köke ($\approx 1.672$) yakınsar.
    - $g(x) = 3/(x^2 - 1)$: $2.4$, $0.630$, $-4.974$, ... ıraksar.
  - Yakınsama kontrolü: $g'(x)$ alınıp aralıkta $|g'(x)| < 1$ olup olmadığına bakılır.
- Üstel regresyon sorusunun çözümü
  - Veri (ekrandan, 00:20:00): süre $x = 1, \ldots, 9$; bakteri sayısı $y$: 25, 36, 52, 68, 85, 104, 140, 200, 260. Model $y = a \cdot b^x$; $y(4)$ ve $y(10)$ tahmin edilecek.
  - Doğrusallaştırma: $\ln y = \ln a + x \ln b$. $Y = \ln y$, $A = \ln a$, $B = \ln b$ denirse $Y = A + Bx$ olur. Geri dönüş: $a = e^A$, $b = e^B$.
  - Normal denklemler: $\begin{bmatrix} n & \sum x \\ \sum x & \sum x^2 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} \sum \ln y \\ \sum x \ln y \end{bmatrix}$.
  - Toplamlar: $n = 9$, $\sum x = 45$, $\sum x^2 = 285$, $\sum \ln y = 39.861$, $\sum x \ln y = 216.221$.
  - Sonuç: $A \approx 3.019$, $B \approx 0.282$; $a \approx 20.475$, $b \approx 1.326$; $y = 20.475 \cdot 1.326^x$.
  - Tahminler: $y(4) \approx 63.25$, $y(10) \approx 343.35$.
- Değişken dönüşümüyle Gregory-Newton enterpolasyonu sorusunun çözümü
  - Veri (ekrandan, 00:25:00): $x$: 3.0, 3.2, 3.4, 3.6, 3.8; $y$: 0.4771, 0.5051, 0.5314, 0.5563, 0.5797. İstenen: enterpolasyon fonksiyonu ve $f(3.5)$.
  - $x$ sıfırdan başlamadığı ve adım 0.2 olduğu için $z = \dfrac{x - 3}{0.2}$, yani $x = 3 + 0.2z$ dönüşümü yapılır ($z = 0, 1, 2, 3, 4$).
  - İleri fark tablosu: $\Delta y$: 0.0280, 0.0263, 0.0249, 0.0234; $\Delta^2 y$: $-0.0017$, $-0.0014$, $-0.0015$; $\Delta^3 y$: $0.0003$, $-0.0001$; $\Delta^4 y$: $-0.0004$.
  - $F(z) = 0.4771 + 0.0280z - 0.0017\dfrac{z(z-1)}{2!} + 0.0003\dfrac{z(z-1)(z-2)}{3!} - 0.0004\dfrac{z(z-1)(z-2)(z-3)}{4!}$.
  - $x = 3.5 \Rightarrow z = 2.5$; $F(2.5) \approx 0.544$.
- Simpson 3/8 kuralı sorusunun çözümü
  - Soru (ekrandan, 00:35:00): $\displaystyle\int_0^3 x e^{2x}\,dx$, Simpson 3/8 ile, $n = 6$.
  - Asıl beklenen çözüm: $[0, 3]$ aralığı 0.5 genişliğinde 6 parçaya bölünür; her parçaya ayrı bir Simpson 3/8 uygulanır, bu yüzden her parça 3 alt aralığa ($h = 0.5/3 \approx 0.167$) bölünür. Sonuç $\approx 504.67$.
  - Kabul edilen diğer yorum: 6 alt aralık, $h = 0.5$; kural $[0, 1.5]$ ve $[1.5, 3]$ için iki kez uygulanır. Sonuç $\approx 513.28$.
  - Analitik sonuç $\dfrac{5e^6 + 1}{4} \approx 504.54$; daha ince bölme gerçek değere daha yakındır.
- Diferansiyel denklemlere kısa giriş
  - Diferansiyel denklem: bir değişkeni ve türevlerini içeren denklem. Bilinmeyen fonksiyonun türevi de bilinmediği için cebirsel denklem gibi "bilinenler bir tarafa" çözülemez.
  - RLC devresi örneği (ekrandan, 00:50:00): $LQ'' + RQ' + \dfrac{1}{C}Q = E(t)$; yay-kütle sistemi $my'' + cy' + ky = F(t)$ ile aynı biçimdedir.
  - Ayrıştırılabilir örnek: $y' + 3x = 0 \Rightarrow dy = -3x\,dx \Rightarrow y = -\dfrac{3x^2}{2} + C$.
  - Değişken katsayılı ve yüksek dereceli denklemlerin analitik çözümü zor ya da imkânsız olabilir; bu durumda sayısal yöntemler kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Soruda hangi yöntem istendiyse o kullanılmalı
  - Sabit nokta sorusunda Newton-Raphson ya da bisection, enterpolasyon sorusunda Lagrange, Pascal üçgeni ya da regresyon ile çözüm istenen yöntem değildir.
- Sabit nokta iterasyonunda tek iterasyon yetmez
  - İterasyonlar yakınsadığı ya da ıraksadığı görülene kadar sürdürülmeli, yakınsama ($|g'(x)| < 1$) kontrolü yapılmalıdır.
- Üstel regresyonda logaritma dönüşümü şarttır
  - Dönüşüm yapılmadan en küçük kareler uygulanamaz. Yalnız iki noktadan $a$ ve $b$ bulmak "iki noktalı" bir çözümdür; regresyon bütün noktaları hesaba katmalıdır.
  - Regresyon eğrisinin veri noktalarından geçmesi gerekmez: $y(4) \approx 63.25$ iken veride 68 vardır.
- Sayısal integral sorusunda analitik çözüm yapılmaz
  - Aralığı parçalara bölüp her parçanın integralini kısmi integrasyonla analitik almak sayısal çözüm değildir; Simpson 3/8 formülü uygulanmalıdır.
- Kök bulma yöntemlerinde durma koşulu
  - Ardışık iki iterasyonun farkının mutlak değeri $\varepsilon$ ile karşılaştırılmalıdır: $|x_{n+1} - x_n| < \varepsilon$. İterasyon sayısını veren $2^n$'li formül kullanılmamalıdır.

## Kısa Tekrar Notları

- Sabit nokta: $f(x) = 0$'ı $x = g(x)$ biçimine getir, $x_{i+1} = g(x_i)$; yakınsama için $|g'(x)| < 1$.
- $f(x) = x^3 - x - 3$ için yakınsayan seçim $g(x) = \sqrt[3]{x + 3}$; kök $\approx 1.672$.
- $y = ab^x \Rightarrow \ln y = \ln a + x\ln b$; doğrusal regresyonla $A$, $B$ bulunur, $a = e^A$, $b = e^B$.
- Gregory-Newton değişken dönüşümü: $z = (x - x_0)/h$; basit formül $F(z) = f_0 + z\Delta f_0 + \frac{z(z-1)}{2!}\Delta^2 f_0 + \ldots$
- Simpson 3/8: her uygulama 3 alt aralık ister; $\int \approx \frac{3h}{8}(f_0 + 3f_1 + 3f_2 + f_3)$.
- Diferansiyel denklem = fonksiyon ve türevlerini içeren denklem; analitik çözümü zor olanlarda sayısal yöntemler kullanılır.

## Detaylı Açıklamalar

- Bu ders ara sınav sorularının çözümüne ayrıldı. Her sorunun çözümü ekranda el yazısıyla adım adım yapıldı.
- Sabit nokta iterasyonunda aynı denklemden farklı $g(x)$ fonksiyonları türetilebilir ve hepsi yakınsamaz. Kök $x^* \approx 1.672$ civarında $g_1(x) = x^3 - 3$ için $g_1'(x) = 3x^2 \approx 8.4$, $g_3(x) = 3/(x^2 - 1)$ için $|g_3'(x)| \approx 3.1$ olur; ikisi de 1'den büyük olduğu için ıraksar. $g_2(x) = \sqrt[3]{x + 3}$ için $g_2'(x) = \frac{1}{3}(x + 3)^{-2/3} \approx 0.12$ olduğundan iterasyon hızla yakınsar: $1.651, 1.669, 1.671, 1.672, 1.672$ (3 basamak yuvarlamayla, python ile doğrulandı). Hoca, bir öğrencinin bulduğu başka bir yakınsayan $g(x)$'in de kabul edildiğini söyledi.
- Üstel regresyonda tablo $x$, $y$, $x^2$, $\ln y$, $x\ln y$ sütunlarıyla kurulur. Ekrandaki tabloda $\ln y$ değerleri 3.219, 3.584, 3.951, 4.220, 4.443, 4.644, 4.942, 5.298, 5.561; $x\ln y$ değerleri 3.219, 7.167, 11.854, 16.878, 22.213, 27.866, 34.591, 42.387, 50.046'dır (ekrandan, 00:20:00). $2\times 2$ sistem determinant ya da başka bir yöntemle çözülebilir. $y(10) \approx 343$ değerinin, son veri olan 260'tan büyük çıkması beklenen bir sonuçtur.
- Gregory-Newton sorusunda $y$ değerleri büyük olasılıkla $\log_{10} x$ değerleridir; bu yüzden $f(3.5)$ için bulunan sonuç $\log_{10} 3.5 \approx 0.5441$ ile karşılaştırılabilir. Fonksiyon $z$ cinsinden bırakılabilir ya da $z = (x - 3)/0.2$ yerine konarak $x$ cinsine çevrilebilir; ikisi de kabul edildi. Hoca, ilk dört terimin yeterli olduğunu söyledi.
- Simpson 3/8 sorusunda $n = 6$ iki biçimde yorumlandı. Asıl çözümde 6 parçanın her birinde 4 nokta vardır (örneğin $0, 0.167, 0.333, 0.5$), toplam 18 alt aralık hesaplanır. İkinci yorumda $x = 0, 0.5, 1, 1.5, 2, 2.5, 3$ noktaları kullanılır ve kural iki kez uygulanır. Python ile: 18 alt aralıkta $504.672$, 6 alt aralıkta $513.277$, analitik değer $504.536$.
- Diferansiyel denklemler konusu bu dersin kapsamından çıkarıldı; ayrı bir diferansiyel denklemler dersinde analitik ve sayısal çözüm yöntemleriyle işleneceği belirtildi. Yine de kısa bir giriş yapıldı: RLC devresinde direnç gerilimi $V = IR$, bobin gerilimi akımın zamana göre türeviyle, kondansatör gerilimi yükle ifade edilir; $Q' = I$ olduğundan devre denklemi yük $Q$ cinsinden ikinci dereceden bir diferansiyel denkleme dönüşür. Mekanikteki yay-kütle-sönüm sistemi aynı matematiksel yapıya sahiptir.
- Ders sonrası not: Hoca Gregory-Newton fark tablosunda ilk üçüncü farkı "eksi 0.00033", formülde de "artı 0.0033" diye söyledi; ekrandaki tabloya ve hesaba göre doğrusu $\Delta^3 y_0 = +0.0003$'tür. Hoca $f(3.5)$ için "0.543 gibi" dedi; dört terimle hesap $F(2.5) \approx 0.5440$ verir.
- Ders sonrası not: Hoca ayrıştırılabilir örnekte önce $dy/dx = 3x$ dedi, sonra $dy = -3x\,dx$ yazdı; $y' + 3x = 0$ için doğrusu $dy/dx = -3x$, $y = -\frac{3x^2}{2} + C$'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
