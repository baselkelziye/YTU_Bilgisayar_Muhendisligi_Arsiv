# Ders 4 Genişletilmiş Notu: Ara Sınav Soru Çözümleri ve Diferansiyel Denklemlere Kısa Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sabit Nokta İterasyonu Sorusu
- 2. Üstel Regresyon Sorusu
- 3. Değişken Dönüşümüyle Gregory-Newton Enterpolasyonu Sorusu
- 4. Simpson 3/8 Kuralı Sorusu
- 5. Diferansiyel Denklemlere Kısa Giriş
- 6. Kök Bulma Yöntemlerinde Durma Koşulu
- Örnek Sorular

## 1. Sabit Nokta İterasyonu Sorusu

Dersin konuları tamamlandığı için bu oturum ara sınav sorularının çözümüne ayrıldı. Hoca her sorunun metnini ekrana alıp çözümü el yazısıyla adım adım yaptı.

### 1.1 Sorunun metni

Ekrandaki soru şöyledir (ekrandan, 00:15:00): $f(x) = x^3 - x - 3$ fonksiyonunun köklerini **sabit nokta iterasyonu (tekrarlama metodu, fixed point iteration)** ile, çözüme yakınsayan **iki farklı** $g(x)$ fonksiyonuyla ayrı ayrı bulunuz. Çözüme $x_0 = 1.5$ değeriyle başlayınız. Seçilen $g(x)$ fonksiyonlarından en az biri gerçek kök olan $1.67$ değerine yaklaşmalıdır; $g(x)$ seçimini bu kurala göre yapınız. İşlemlerinizde 3 basamak yuvarlama kullanınız.

Hoca, sorunun yöntemi açıkça belirttiğini, bu yüzden Newton-Raphson ya da bisection ile yapılan çözümlerin bu soruda kabul edilmediğini söyledi.

### 1.2 $g(x)$ adaylarının bulunması

Sabit nokta iterasyonunda $f(x) = 0$ denklemi $x = g(x)$ biçimine getirilir. Bunun için $x^3 - x - 3 = 0$ yazılır ve $x$ farklı yollarla yalnız bırakılır (ekrandan, 00:15:00). Hoca başta ekrana yanlışlıkla $x^2$ yazdı; bir öğrencinin uyarısıyla $x^3$ olarak düzeltti.

- **Birinci aday:** $x$ karşıya atılır: $x = x^3 - 3$. Buradan $g(x) = x^3 - 3$ ve iterasyon formülü $x_{i+1} = x_i^3 - 3$ olur.
- **İkinci aday:** $x^3$ yalnız bırakılır: $x^3 = x + 3$. Her iki tarafın küp kökü alınırsa $x = \sqrt[3]{x + 3}$, yani $g(x) = \sqrt[3]{x + 3}$ ve $x_{i+1} = \sqrt[3]{x_i + 3}$.
- **Üçüncü aday:** $x$ paranteze alınır: $x(x^2 - 1) = 3$. Buradan $x = \dfrac{3}{x^2 - 1}$, yani $g(x) = \dfrac{3}{x^2 - 1}$.

Hoca bu üçünün en kolay bulunabilecek adaylar olduğunu, bir öğrencinin bunlardan farklı ama köke yakınsayan bir $g(x)$ daha bulduğunu ve onun da doğru kabul edildiğini anlattı.

### 1.3 Yakınsama kontrolü

Hoca çözümde yakınsama kontrolünün de beklendiğini söyledi: $g(x)$'in türevi alınır ve aranan kökün bulunduğu $[a, b]$ aralığında $|g'(x)| < 1$ olup olmadığına bakılır.

> **Ek bilgi (derste anlatılmadı):** Kök $x^* \approx 1.672$ civarında türevler şöyledir: $g_1'(x) = 3x^2 \approx 8.4$, $g_2'(x) = \frac{1}{3}(x+3)^{-2/3} \approx 0.12$, $g_3'(x) = \frac{-6x}{(x^2-1)^2} \approx -3.1$. Yalnız $g_2$ için $|g'| < 1$ olduğundan yalnız o yakınsar; bu, aşağıdaki iterasyon sonuçlarıyla uyumludur.

### 1.4 İterasyonlar

Başlangıç $x_0 = 1.5$ ile üç aday için iterasyonlar (ekrandan, 00:15:00):

| İterasyon | $g(x) = x^3 - 3$ | $g(x) = \sqrt[3]{x+3}$ | $g(x) = 3/(x^2-1)$ |
|---|---|---|---|
| $x_1$ | $1.5^3 - 3 = 0.375$ | $\sqrt[3]{1.5 + 3} = 1.651$ | $3/(1.5^2 - 1) = 2.4$ |
| $x_2$ | $0.375^3 - 3 = -2.947$ | $\sqrt[3]{1.651 + 3} = 1.669$ | $0.630$ |
| $x_3$ | ... | ... | $-4.974$ |
| Sonuç | ıraksar | köke yakınsar | ıraksar |

Birinci adayda değerler büyüyerek uzaklaşır ve iterasyon ıraksar. Üçüncü adayda değerler $2.4$, $0.630$, $-4.974$ biçiminde salınarak uzaklaşır ve yine ıraksar. İkinci aday ise ilk iki adımda $1.651$ ve $1.669$ değerleriyle köke yaklaşır.

> **Ders sonrası not:** Python ile 3 basamak yuvarlamalı iterasyon devam ettirildiğinde ikinci aday $1.651, 1.669, 1.671, 1.672, 1.672$ değerleriyle $1.672$'de sabitlenir; $x^3 - x - 3 = 0$ denkleminin gerçek kökü $\approx 1.6717$'dir.

### 1.5 Hocanın değerlendirme notları

Hoca, çözümde yalnızca her $g(x)$ için birer iterasyon yapıp bırakmanın yeterli olmadığını vurguladı. Ne yakınsadığını ne de ıraksadığını gösteren tek bir adım, sorunun beklediği çözüm değildir; iterasyonlar sonuç görülene kadar sürdürülmelidir.

> **Hocanın vurgusu:** Soruda hangi yöntem istendiyse o yöntem uygulanmalı, iterasyonlar yakınsama ya da ıraksama açıkça görülene kadar devam ettirilmelidir.

## 2. Üstel Regresyon Sorusu

### 2.1 Sorunun verisi

Ekrandaki veri, süreye ($x$, saat) karşılık bakteri sayısını ($y$) verir (ekrandan, 00:20:00):

| $x$ | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
|---|---|---|---|---|---|---|---|---|---|
| $y$ | 25 | 36 | 52 | 68 | 85 | 104 | 140 | 200 | 260 |

İstenen, $y = a \cdot b^x$ biçiminde bir üstel regresyon kurmak ve 4. ile 10. saatteki değerleri, yani $y(4)$ ve $y(10)$'u tahmin etmektir. Soruda logaritma için $\ln$ kullanılması da belirtilmişti.

### 2.2 Doğrusallaştırma

Üstel model doğrudan en küçük kareler yöntemine uymaz; önce bir dönüşüm gerekir (ekrandan, 00:20:00). Her iki tarafın doğal logaritması alınır:

$$\ln y = \ln(a \cdot b^x) = \ln a + x \ln b$$

Şimdi $Y = \ln y$, $A = \ln a$, $B = \ln b$ denirse model doğrusal olur:

$$Y = A + Bx$$

Katsayılar bulunduktan sonra geri dönüş yapılır. $A = \ln a$ olduğundan her iki tarafın $e$ kuvveti alınırsa $a = e^A$; aynı şekilde $b = e^B$ bulunur. Hoca, burada aranan doğrunun sabit teriminin $\ln a$, eğiminin $\ln b$ olduğuna dikkat edilmesi gerektiğini söyledi.

### 2.3 Normal denklemler ve tablo

Doğrusal regresyon bağıntısı için tabloya $x^2$, $\ln y$ ve $x \ln y$ sütunları eklenir. Hoca hesaplanmış değerleri ekrana yapıştırdı (ekrandan, 00:20:00):

| $x$ | $y$ | $x^2$ | $\ln y$ | $x \ln y$ |
|---|---|---|---|---|
| 1 | 25 | 1 | 3.219 | 3.219 |
| 2 | 36 | 4 | 3.584 | 7.167 |
| 3 | 52 | 9 | 3.951 | 11.854 |
| 4 | 68 | 16 | 4.220 | 16.878 |
| 5 | 85 | 25 | 4.443 | 22.213 |
| 6 | 104 | 36 | 4.644 | 27.866 |
| 7 | 140 | 49 | 4.942 | 34.591 |
| 8 | 200 | 64 | 5.298 | 42.387 |
| 9 | 260 | 81 | 5.561 | 50.046 |

Toplamlar: $\sum x = 45$, $\sum y = 970$ (bu soruda doğrudan gerekmiyor), $\sum x^2 = 285$, $\sum \ln y = 39.861$, $\sum x \ln y = 216.221$.

Normal denklemler matris biçiminde:

$$\begin{bmatrix} n & \sum x \\ \sum x & \sum x^2 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} \sum \ln y \\ \sum x \ln y \end{bmatrix} \quad\Rightarrow\quad \begin{bmatrix} 9 & 45 \\ 45 & 285 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} 39.861 \\ 216.221 \end{bmatrix}$$

Hoca, denklemi genel biçimde yazmadan doğrudan sayısal değerlerle kuranların da kabul edildiğini, sistemin determinantla ya da başka herhangi bir yöntemle çözülebileceğini söyledi.

### 2.4 Sonuç

Sistemin çözümü $A \approx 3.019$, $B \approx 0.282$ verir. Geri dönüşle:

$$a = e^{3.019} \approx 20.475, \qquad b = e^{0.282} \approx 1.326$$

$$y = 20.475 \cdot 1.326^x$$

Tahminler: $x = 4$ için $y(4) \approx 63.25$; $x = 10$ için $y(10) \approx 343.35$. Python ile doğrulandı ($A = 3.0192$, $B = 0.2820$, $a = 20.475$, $b = 1.3257$, $y(4) = 63.25$, $y(10) = 343.35$).

Hoca iki gözlem yaptı. Birincisi, 4. saatte veride 68 olduğu hâlde modelin 63.25 vermesi normaldir: regresyon eğrisinin noktaların üzerinden geçmesi gerekmez, en yakın eğriyi bulmaya çalışır. İkincisi, $y(10) \approx 343$ değerinin son veri olan 260'tan büyük çıkması beklenen bir sonuçtur.

### 2.5 Sık yapılan hatalar

- Logaritma dönüşümünü yapmamak: dönüşüm yapılmadan bu problem bu şekilde çözülemez.
- İki noktalı çözüm: örneğin $(2, 36)$ ve $(7, 140)$ noktalarını modele koyup iki denklemden $a$ ve $b$'yi bulmak. Hoca bunun yalnızca iki nokta olsaydı doğru olacağını, regresyonun ise bütün noktaları hesaba katması gerektiğini belirtti.

> **Hocanın vurgusu:** Üstel regresyonda önce $\ln$ dönüşümü yapılır, sonra bütün verilerle doğrusal en küçük kareler uygulanır.

## 3. Değişken Dönüşümüyle Gregory-Newton Enterpolasyonu Sorusu

### 3.1 Sorunun verisi

Soruda Gregory-Newton enterpolasyonunun **değişken dönüşümüyle** yapılması istenmişti. Veri (ekrandan, 00:25:00):

| $x$ | 3.0 | 3.2 | 3.4 | 3.6 | 3.8 |
|---|---|---|---|---|---|
| $y$ | 0.4771 | 0.5051 | 0.5314 | 0.5563 | 0.5797 |

İstenen, enterpolasyon fonksiyonunu bulmak ve $x = 3.5$ için değeri hesaplamaktır. Hoca, Lagrange ile yapılan çözümlerin istenen yöntem olmadığını söyledi.

### 3.2 Değişken dönüşümü

$x$ sıfırdan başlamadığı için en basit Gregory-Newton formülünü kullanabilmek amacıyla yeni bir $z$ değişkeni tanımlanır. $z$ sıfırdan başlar ve birer artar: $z = 0, 1, 2, 3, 4$. $x$ değerleri arasındaki fark sabit ve $0.2$'dir (ekrandan, 00:30:00).

$x$ ile $z$ arasındaki ilişki ilk değer $3.0$ ve adım $0.2$ kullanılarak yazılır:

$$z = \frac{x - 3}{0.2} \qquad\Longleftrightarrow\qquad x = 3 + 0.2z$$

### 3.3 İleri fark tablosu

Sonra $y$ değerleri $z$'nin fonksiyonuymuş gibi sonlu (ileri) fark tablosu doldurulur; her sütunda alttaki değerden üstteki çıkarılır (ekrandan, 00:30:00):

| $z$ | $y$ | $\Delta y$ | $\Delta^2 y$ | $\Delta^3 y$ | $\Delta^4 y$ |
|---|---|---|---|---|---|
| 0 | 0.4771 | 0.0280 | $-0.0017$ | $0.0003$ | $-0.0004$ |
| 1 | 0.5051 | 0.0263 | $-0.0014$ | $-0.0001$ | |
| 2 | 0.5314 | 0.0249 | $-0.0015$ | | |
| 3 | 0.5563 | 0.0234 | | | |
| 4 | 0.5797 | | | | |

> **Ders sonrası not:** Hoca ilk üçüncü farkı sözlü olarak "eksi 0.00033", formülü yazarken de "artı 0.0033" diye söyledi. Ekrandaki tablo ve hesap $\Delta^3 y_0 = -0.0014 - (-0.0017) = +0.0003$ verir.

### 3.4 Enterpolasyon fonksiyonu

Formülde tablonun ilk satırındaki değerler ($y_0$, $\Delta y_0$, $\Delta^2 y_0$, ...) kullanılır:

$$F(z) = 0.4771 + 0.0280\,z - 0.0017\,\frac{z(z-1)}{2!} + 0.0003\,\frac{z(z-1)(z-2)}{3!} - 0.0004\,\frac{z(z-1)(z-2)(z-3)}{4!}$$

Hoca, üçüncü fark terimine kadar yazılmasının yeterli kabul edildiğini söyledi. Fonksiyon $z$ cinsinden bırakılabilir; istenirse $z = (x - 3)/0.2$ yerine konarak $x$ cinsine çevrilebilir:

$$F(x) = 0.4771 + 0.0280\,\frac{x - 3}{0.2} - 0.0017\,\frac{\frac{x-3}{0.2}\left(\frac{x-3}{0.2} - 1\right)}{2} + \ldots$$

İki biçim de kabul edildi.

### 3.5 $f(3.5)$ hesabı

$x = 3.5$ için ya önce $z$ bulunur, ya da $x$'li ifadeye doğrudan $3.5$ konur. Birinci yolda:

$$z = \frac{3.5 - 3}{0.2} = 2.5$$

Terim terim (ara adım eklendi):

- $0.4771$
- $+0.0280 \cdot 2.5 = +0.0700$ → toplam $0.5471$
- $-0.0017 \cdot \frac{2.5 \cdot 1.5}{2} = -0.0017 \cdot 1.875 = -0.0032$ → toplam $0.5439$
- $+0.0003 \cdot \frac{2.5 \cdot 1.5 \cdot 0.5}{6} = +0.0003 \cdot 0.3125 \approx +0.0001$ → toplam $0.5440$
- $-0.0004 \cdot \frac{2.5 \cdot 1.5 \cdot 0.5 \cdot (-0.5)}{24} \approx +0.00002$ → toplam $0.5440$

Hoca sonucu "0.543 gibi bir değer" olarak verdi.

> **Ders sonrası not:** Python ile hesap $F(2.5) \approx 0.5440$ verir (üç terimle $0.5439$). Tablodaki $y$ değerleri büyük olasılıkla $\log_{10} x$ değerleridir; $\log_{10} 3.5 \approx 0.5441$ olduğundan sonuç gerçek değerle uyumludur.

### 3.6 Sık yapılan hatalar

Hoca, değişken dönüşümü yapılmadan "normal" Gregory-Newton uygulayanların, Lagrange ile çözenlerin, ayrıca anlatılmamış bir yöntemle (Pascal üçgeni) ya da regresyonla çözmeye çalışanların bulunduğunu söyledi. Soru bir regresyon değil, enterpolasyon sorusudur.

## 4. Simpson 3/8 Kuralı Sorusu

### 4.1 Sorunun metni

Soru (ekrandan, 00:35:00):

$$\int_0^3 x\, e^{2x}\, dx$$

integralini Simpson 3/8 kuralıyla, $n = 6$ için hesaplayınız.

### 4.2 Yapılmaması gereken: analitik çözüm

Hoca, bazı çözümlerde aralığın $[0, 0.5]$, $[0.5, 1]$, ... gibi parçalara bölündüğünü ama her parçanın integralinin kısmi integrasyonla ($u = x$, $dv = e^{2x}dx$, $du = dx$, ...) analitik olarak alındığını anlattı (ekrandan, 00:40:00). Bunun sayısal çözümle hiçbir ilgisi yoktur. Soruda analitik sonucu bulup hatayı karşılaştırmak da istenmemişti.

> **Hocanın vurgusu:** Sayısal integral sorusunda analitik integral alınmaz; istenen formül (burada Simpson 3/8) uygulanır.

### 4.3 Asıl beklenen çözüm: altı ayrı Simpson 3/8 uygulaması

Simpson 3/8 kuralının her uygulaması 3 alt aralık (4 nokta) ister. $n = 6$, $[0, 3]$ aralığının 0.5 genişliğinde 6 parçaya bölünmesi demektir: $[0, 0.5]$, $[0.5, 1]$, $[1, 1.5]$, $[1.5, 2]$, $[2, 2.5]$, $[2.5, 3]$ (ekrandan, 00:40:00). Her parçaya ayrı bir Simpson 3/8 uygulanır; bu yüzden her parça kendi içinde 3 alt aralığa bölünür:

$$h = \frac{0.5 - 0}{3} \approx 0.167$$

Böylece ilk parçanın noktaları $0, 0.167, 0.333, 0.5$; ikinci parçanınki $0.5, 0.667, 0.833, 1$ olur ve bu biçimde devam eder. Hoca bu yolda toplam 18 hesaplama olduğunu söyledi. Altı integralin toplamı yaklaşık $504.67$ verir. Hoca bunun slaytlarda anlatılan çözüm olduğunu ve gerçek değere çok yakın çıktığını belirtti.

### 4.4 Kabul edilen diğer yorum: altı alt aralık

Bazı çözümlerde $n = 6$, 6 alt aralık olarak yorumlandı: $h = 0.5$ ve noktalar $x = 0, 0.5, 1, 1.5, 2, 2.5, 3$. Bu durumda Simpson 3/8 kuralı iki kez uygulanır: $[0, 1.5]$ ve $[1.5, 3]$ (ekrandan, 00:40:00). Sonuç yaklaşık $513$ çıkar. Hoca bu yorumu da kabul ettiğini söyledi. Ondalık basamakların birebir tutması beklenmiyordu.

Bu yorumda fonksiyon değerleri (ara adım eklendi, python ile hesaplandı):

| $x$ | 0 | 0.5 | 1 | 1.5 | 2 | 2.5 | 3 |
|---|---|---|---|---|---|---|---|
| $f(x) = xe^{2x}$ | 0 | 1.3591 | 7.3891 | 30.1283 | 109.1963 | 371.0329 | 1210.2864 |

$$I \approx \frac{3h}{8}\big[f_0 + 3f_1 + 3f_2 + f_3\big] + \frac{3h}{8}\big[f_3 + 3f_4 + 3f_5 + f_6\big], \quad h = 0.5$$

$$I \approx 0.1875\,[0 + 4.0774 + 22.1672 + 30.1283] + 0.1875\,[30.1283 + 327.5889 + 1113.0987 + 1210.2864] \approx 10.570 + 502.707 = 513.277$$

> **Ders sonrası not:** Python ile doğrulandı: 18 alt aralıkla (altı uygulama) $504.672$, 6 alt aralıkla (iki uygulama) $513.277$. Analitik değer $\int_0^3 xe^{2x}dx = \left[\frac{e^{2x}(2x-1)}{4}\right]_0^3 = \frac{5e^6 + 1}{4} \approx 504.536$'dır; daha ince bölme gerçek değere daha yakındır.

> **Ek bilgi (derste anlatılmadı):** Simpson 3/8 kuralı bir parçada $\int_{x_0}^{x_3} f(x)\,dx \approx \frac{3h}{8}\,(f_0 + 3f_1 + 3f_2 + f_3)$ biçimindedir. Bileşik uygulamada parçaların ortak uç noktaları iki kez toplandığından katsayıları 2 olur; bu yüzden alt aralık sayısı 3'ün katı olmalıdır.

## 5. Diferansiyel Denklemlere Kısa Giriş

### 5.1 Konunun kapsamı

Hoca, sayısal analiz dersinde normalde adi diferansiyel denklemlerin sayısal çözümü konusunun bulunduğunu, ancak yeni müfredatla birlikte ayrı bir diferansiyel denklemler dersi olduğu için bu konunun bu dersin kapsamından çıkarıldığını söyledi. O derste diferansiyel denklemin tanımı, analitik ve sayısal çözüm yöntemleri ayrıntılı işlenecek; bu konu bu derste sorulmayacak. Yine de konunun ne olduğunu göstermek için kısa bir giriş yaptı.

### 5.2 Diferansiyel denklem nedir?

Diferansiyel denklem, bir değişkenin kendisini ve türevlerini içeren denklemdir. Örneğin $y + 3 = x$ denkleminde $y$, $x$'in bir fonksiyonu olarak düşünülürse bilinenler bir tarafa, bilinmeyenler bir tarafa alınarak $y = x - 3$ bulunur. Ama $y + 3y' + \ldots = 0$ gibi bir denklemde bilinmeyen bir fonksiyonun yanında onun türevi de vardır; bilinmeyen bir şeyin türevi de bilinmez. Bu tür türevli ifadelere diferansiyel denklem denir.

### 5.3 RLC devresi örneği

Hoca, elektrik devrelerinden bir örnek göstermek için bir RLC devresi sayfasını açtı (ekrandan, 00:45:00). Devrede akımı üreten bir üreteç (batarya ya da jeneratör, $E(t)$), enerjiyi depolayan bobin (endüktans $L$) ve kondansatör (kapasitans $C$), enerjiyi tüketen bir direnç (rezistans $R$) vardır.

- Direnç üzerindeki gerilim Ohm kanunuyla bulunur: $V = IR$.
- Bobin üzerindeki gerilim, akımın zamanla değişmesi nedeniyle akımın zamana göre türeviyle hesaplanır: $V_L = L\,I'$.
- Kondansatör üzerindeki gerilim yük $Q$ ile ifade edilir: $V_C = Q/C$.

Hepsi birlikte yazıldığında devre denklemi (ekrandan, 00:50:00):

$$L I' + R I + \frac{1}{C} Q = E(t)$$

Akım yükün türevi olduğundan ($Q' = I$), denklem yük cinsinden ikinci dereceden bir diferansiyel denkleme dönüşür:

$$L Q'' + R Q' + \frac{1}{C} Q = E(t)$$

Hoca bunu en genel biçimde, ikinci türevin önünde $m$, birinci türevin önünde $c$ gibi katsayılar olan bir denklem olarak gösterdi (ekrandan, 00:50:00):

$$m y'' + c y' + k y = F(t)$$

Burada $y$, zamanın ($t$) bir fonksiyonudur. Ekrandaki tabloya göre bu, mekanikteki yay-kütle sistemiyle aynı denklemdir: yük ↔ yer değiştirme, akım ↔ hız, gerilim ↔ dış kuvvet, endüktans ↔ kütle, direnç ↔ sönüm, $1/C$ ↔ yay sabiti. Bilinmeyen $y$'nin birinci ve ikinci türevleri de bilinmediği için bu denklem cebirsel yolla çözülemez.

### 5.4 Ayrıştırılabilir (separable) bir örnek

Bazı diferansiyel denklemler türev ve integral bilgisiyle kolayca çözülür. Örnek:

$$y' + 3x = 0$$

Bu denklem ayrıştırılabilir biçimdedir. $y' = \dfrac{dy}{dx}$ yazılır, $3x$ karşıya atılır ve içler-dışlar çarpımı yapılır:

$$dy = -3x\,dx$$

Diferansiyelli ifadelerden kurtulmak için her iki tarafın integrali alınır:

$$y = -\frac{3x^2}{2} + C$$

İki taraftaki sabitler tek bir genel $C$ sabitinde toplanır.

> **Ders sonrası not:** Hoca önce "$dy/dx$ eşittir $3x$" dedi, sonra karşıya atarak $-3x\,dx$ yazdı; $y' + 3x = 0$ için doğrusu $dy/dx = -3x$'tir ve sonuç yukarıdaki gibidir.

Hoca, bu denkleme bir de $y''$ eklendiğinde "bilinenler bir tarafa" ya da $y'$ parantezine alma gibi yolların artık işe yaramadığını söyledi. Bu tür denklemlerin analitik çözüm yöntemleri vardır (örneğin Laplace dönüşümleri), ama bazıları zordur.

### 5.5 Sayısal yöntemlere neden ihtiyaç var?

Bazı diferansiyel denklemlerde katsayılar sabit değildir; örneğin ikinci türevin önündeki katsayı $t$'ye bağlı olabilir (değişken katsayılı denklem) ya da denklem $n$. dereceden kuvvetler içerebilir. Mekanik, inşaat (örneğin bir köprü), hızlı tren sistemleri gibi gerçek dünya problemleri modellendiğinde bu tür denklemler ortaya çıkar ve sistemin nasıl çalışacağını bulmak için çözülmeleri gerekir. Analitik çözümü zor ya da imkânsız olan bu problemlerde sayısal yöntemlerle yaklaşık çözüm bulunur. Hoca, sayısal analizin amacının tam da bu olduğunu söyledi: analitik çözümü zor ama sayısal çözümü basit olan problemlerin davranışını incelemek ve geleceğe yönelik tahmin yapmak.

## 6. Kök Bulma Yöntemlerinde Durma Koşulu

Dersin sonunda hoca, kök bulma yöntemlerini programlarken (örneğin bisection: denklem, arama aralığı ve $\varepsilon$ girilir) kullanılacak durma koşulunu bir kez daha hatırlattı: ardışık iki iterasyonun farkının mutlak değeri $\varepsilon$ ile karşılaştırılır,

$$|x_{n+1} - x_n| < \varepsilon$$

> **Hocanın vurgusu:** Durma koşulu olarak $2^n$'li formül (bisection'da gereken iterasyon sayısını veren formül) hiçbir yöntemde kullanılmamalı; $|x_{n+1} - x_n| < \varepsilon$ kontrolü yapılmalıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $f(x) = x^3 - x - 3$ fonksiyonunun kökünü sabit nokta iterasyonu ile, yakınsayan iki farklı $g(x)$ fonksiyonuyla ayrı ayrı bulunuz. $x_0 = 1.5$ ile başlayınız. Seçilen $g(x)$'lerden en az biri gerçek kök olan $1.67$'ye yaklaşmalıdır. 3 basamak yuvarlama kullanınız.

> **Çözüm (derste verildi):** Adaylar $g_1(x) = x^3 - 3$, $g_2(x) = \sqrt[3]{x+3}$, $g_3(x) = 3/(x^2-1)$. $g_1$: $0.375, -2.947, \ldots$ ıraksar. $g_2$: $1.651, 1.669, \ldots$ yakınsar. $g_3$: $2.4, 0.630, -4.974, \ldots$ ıraksar. Python ile $g_2$ iterasyonu $1.672$'de sabitlenir. Yakınsama kontrolü: kök civarında $|g_2'(x)| \approx 0.12 < 1$.

**Soru 2** (ekrandan, 00:20:00): Süre $x = 1, \ldots, 9$ saat için bakteri sayısı $y$: 25, 36, 52, 68, 85, 104, 140, 200, 260 olarak verilmiştir. $y = a \cdot b^x$ biçiminde üstel regresyon kurunuz (logaritma için $\ln$ kullanınız) ve $y(4)$, $y(10)$ değerlerini tahmin ediniz.

> **Çözüm (derste verildi):** $\ln y = A + Bx$; $\sum x = 45$, $\sum x^2 = 285$, $\sum \ln y = 39.861$, $\sum x\ln y = 216.221$, $n = 9$. $A \approx 3.019$, $B \approx 0.282$; $a \approx 20.475$, $b \approx 1.326$. $y(4) \approx 63.25$, $y(10) \approx 343.35$.

**Soru 3** (ekrandan, 00:25:00): $x$: 3.0, 3.2, 3.4, 3.6, 3.8 ve $y$: 0.4771, 0.5051, 0.5314, 0.5563, 0.5797 veriliyor. Gregory-Newton yöntemi ve değişken dönüşümü kullanarak enterpolasyon fonksiyonunu bulunuz ve $f(3.5)$ değerini hesaplayınız.

> **Çözüm (derste verildi):** $z = (x-3)/0.2$. Farklar: $\Delta y_0 = 0.0280$, $\Delta^2 y_0 = -0.0017$, $\Delta^3 y_0 = 0.0003$, $\Delta^4 y_0 = -0.0004$. $F(z) = 0.4771 + 0.0280z - 0.0017\frac{z(z-1)}{2} + 0.0003\frac{z(z-1)(z-2)}{6} - \ldots$; $z = 2.5$ için $F \approx 0.544$ (hoca "0.543 gibi" dedi; python ile $0.5440$).

**Soru 4** (ekrandan, 00:35:00): $\displaystyle\int_0^3 x e^{2x}\,dx$ integralini Simpson 3/8 kuralıyla $n = 6$ için hesaplayınız.

> **Çözüm (derste verildi):** Asıl çözüm: 0.5 genişliğinde 6 parçanın her birine ayrı Simpson 3/8 ($h \approx 0.167$, toplam 18 alt aralık), sonuç $\approx 504.67$. Kabul edilen diğer yorum: $h = 0.5$, kural $[0, 1.5]$ ve $[1.5, 3]$'e iki kez uygulanır, sonuç $\approx 513.28$. Analitik değer $\approx 504.54$ (python ile doğrulandı).

## Dersin Toparlaması

Bu derste ara sınavın dört sorusu çözüldü ve dersin dört temel konusu birer örnekle tekrar edildi: kök bulmada sabit nokta iterasyonu ve yakınsama koşulu, eğri uydurmada üstel modelin logaritmayla doğrusallaştırılıp en küçük kareler yöntemiyle çözülmesi, eşit aralıklı veride değişken dönüşümüyle Gregory-Newton enterpolasyonu ve sayısal integralde bileşik Simpson 3/8 kuralı. Her soruda ortak ders, soruda istenen yöntemin uygulanması, iterasyonların sonuç görülene kadar sürdürülmesi ve sayısal yöntem yerine analitik çözüme kaçılmamasıdır.

Dersin sonunda, müfredattan çıkarılan diferansiyel denklemler konusuna kısa bir giriş yapıldı: RLC devresi ve yay-kütle sistemi gibi gerçek sistemlerin ikinci dereceden diferansiyel denklemlerle modellendiği, ayrıştırılabilir basit denklemlerin integralle çözülebildiği, analitik çözümü zor olan denklemlerde ise sayısal yöntemlere başvurulduğu anlatıldı. Bu konu ayrı bir diferansiyel denklemler dersinde ayrıntılı işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
