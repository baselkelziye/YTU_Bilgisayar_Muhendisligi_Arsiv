# Ders 5 Genişletilmiş Notu: Fonksiyonların Veri Yapısıyla Modellenmesi, Tekrarlama (Sabit Nokta) Yöntemi ve Matrislere Giriş

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Fonksiyonları Programda Modellemek
- 2. Bölüm 2'nin Tekrarı: Doğrusal Olmayan Denklemlerin Kökleri
- 3. Tekrarlama Metodu (Fixed Point Iteration)
- 4. Doğrusal Denklem Takımlarına Giriş ve Matris Kavramları
- 5. Matris İşlemleri ve Elementer Satır İşlemleri
- 6. Matrisin Tersinin Alınması
- Örnek Sorular
- Dersin Toparlaması

## 1. Fonksiyonları Programda Modellemek

### 1.1 Problem: kullanıcının girdiği fonksiyon

Ders, bir öğrencinin sorusuyla başladı: Sayısal analiz yöntemleri kullanıcıdan alınan herhangi bir fonksiyona uygulanacaksa ve bu fonksiyon $e^{x^2}\cdot\sin 2x + x^2 + 3x$ gibi karmaşık bir ifade olabiliyorsa, program bunu nasıl ele almalıdır?

Hocanın cevabı, fonksiyon türlerinin genel hallerini bilgisayarda bir **veri yapısıyla modellemek** gerektiğiydi. Bunu yapısal programlamadan bir örnekle bağladı. Bir dizinin en küçük elemanını bulmak için tek bir değişken yeter; en küçük ikinci eleman için ikinci bir değişken de iş görür. Ama "en küçük 20. eleman" istendiğinde bu mantık çöker: elemanları bir dizide saklayıp sıralamak gerekir. İşte burada veri soyutlama (data abstraction) ortaya çıkar. Fonksiyonlar için de aynı şey geçerlidir: fonksiyonu tutacak bir yapı tasarlanmalıdır.

### 1.2 Polinomun modellenmesi

Polinom fonksiyonun genel hali:

$$a_n x^n + a_{n-1}x^{n-1} + \dots + a_1 x + a_0$$

Burada $x$ bilinmeyendir; saklanması gerekenler katsayılar ($a$, gerçel sayı) ve üslerdir ($n$, tam sayı). Hoca önce iki dizi düşündü: bir katsayı (coefficient) dizisi ve bir üs (exponent) dizisi. Sonra üs dizisine gerek olmadığını gösterdi: dizinin **indisi** zaten terimin derecesidir. Böylece polinom, $n+1$ elemanlı tek bir `double` dizisiyle tutulur. Arada eksik olan bir derece varsa (ör. $k$. dereceden terim yoksa) o hücreye $0$ yazılır (ekrandan, 00:15:00).

Örnek: $x^3 + 2x + 5$

- Polinom üçüncü dereceden olduğu için dizi 4 elemanlıdır.
- İndis 3 → $x^3$'ün katsayısı $1$; indis 2 → $x^2$ terimi yok, $0$; indis 1 → $2$; indis 0 → $5$.

| İndis (derece) | 0 | 1 | 2 | 3 |
|---|---|---|---|---|
| Katsayı | 5 | 2 | 0 | 1 |

Bu yapı üzerinde kök bulma algoritması kolayca kodlanır. Örneğin ikiye bölmede $[a,b]$ aralığının ortasındaki $c$ noktasında fonksiyonu hesaplamak, $1\cdot c^3 + 0\cdot c^2 + 2\cdot c + 5$ değerini diziden okuyarak bulmak demektir.

### 1.3 Diğer fonksiyon türleri

Hoca tahtada diğer türler için de taslak yapılar çizdi (ekrandan, 00:20:00):

- **Logaritma:** Tek bir terim $\dfrac{x}{y}\log_{a^n} b^m$ biçiminde düşünülürse altı alan gerekir: $x$, $y$ (katsayı kesri), $a$, $n$ (taban ve kuvveti), $b$, $m$ (içerideki değer ve kuvveti). Bu alanlar altı sütunlu bir satırda tutulabilir. Tabanın $1$'den farklı olması gerektiği de not edildi.
- **Sinüs:** $A\sin(x)$ için bir katsayı ve bir iç değer yeter. $A\sin(x) + B\sin(y)$ gibi birden çok terim varsa, her terim bir satır olmak üzere iki sütunlu bir matris kullanılır: birinci sütunda $A, B$; ikinci sütunda $x, y$.
- **Arc fonksiyonları:** $K\arcsin(x)$ için de bir katsayı ve iç değer, aynı mantıkla.
- **Üstel:** $A\cdot 2^{x^y}$ gibi bir terimde katsayı ($A$), taban ($2$) ve üs saklanır. Üs sade bir sayı olmayabileceği için üssü de iki parçada tutmak gerekir: üssün tabanı ve üssün üssü ("üstün üstü").

Birden fazla terim olduğunda genel çözüm, her terimi bir matris satırında tutmaktır. Hoca bu tasarımların kendi o an aklından geçenler olduğunu, dizi, matris ve tek değişkenlerle farklı veri yapıları tasarlanabileceğini, bunun soyut düşünme meselesi olduğunu söyledi.

### 1.4 Programın akışı

Programın kullanıcıyla etkileşimi için önerilen akış (ekrandan, 00:20:00 ve 00:25:00):

```text
Fonksiyon türünü giriniz <P, S, E, L, A>
  P (polinom):
    Derece giriniz            -> örn. 4
    0. derece katsayı
    1. derece katsayı
    ...
    4. derece katsayı         -> fonksiyon hazır
  S (sinüs):
    Kaç terim var?            -> matrisin satır sayısı
    her satır için A ve x değerleri
```

Diziler sabit bir üst boyutla ayrılır (`#define MAX 50`); kullanıcının girdiği derece ya da terim sayısı kadarı kullanılır. Dinamik bellek henüz görülmediği için ona gerek yoktur.

Daha genel bir tasarım da gösterildi: "Eklenecek terim türünü giriniz <L, A, P, T, Ü>" menüsü, kullanıcı $-1$ girene kadar tekrar eder. Her seçimde o türün gerektirdiği alanlar alınır. Sonunda örneğin

$$f(x) = 2\log_3 x + x^3 + 2x^2 - 3$$

gibi birleşik bir fonksiyon elde edilir (ekrandan, 00:25:00).

**Soru:** Diziye yeni bir eleman eklerken boşluk yaratmak gerekir mi? **Cevap:** Hayır. Dizi baştan `MAX` boyutunda tanımlanır, kullanıcıdan terim sayısı alınır ve dizinin o kadarı kullanılır.

### 1.5 Serbest metin girişi neden zor?

Kullanıcı fonksiyonu doğrudan `x^2 + sin(x^2) + log10*x` gibi yazarsa (ekrandan, 00:30:00), program bunu çözümlemek zorundadır: önce `x`'i görüp polinom terimi olduğunu anlamak, `s` harfini görüp trigonometrik fonksiyon olduğunu anlamak, parantezin içini sinüse dahil etmek, logaritmada tabanı ve içeriği ayırmak gibi. Bu bir **dize işleme (string processing)** problemidir ve durum sayısı çok fazladır. Python ve Matlab gibi ortamlarda bunun için hazır kütüphaneler vardır, ama tek kişinin kısa sürede üstesinden geleceği bir iş değildir. Hoca bu yüzden daha sınırlı, menülü bir fonksiyon kütüphanesi kurmayı önerdi. Polinom en basit ve derste en çok örnek verilen türdür; sonra sinüs ve üstel fonksiyonlar gelir.

Newton-Raphson türev kullandığı için, polinomun türevi de ayrı bir katsayı dizisi olarak saklanabilir. Polinom, sinüs ve üstel fonksiyonların türevini almak kolaydır.

> **Ek bilgi (derste anlatılmadı):** Katsayı dizisi tutulan bir polinomun türevi yine bir katsayı dizisidir: türevin $k$. katsayısı, polinomun $(k+1)$. katsayısının $(k+1)$ ile çarpımıdır. $[5, 2, 0, 1]$ dizisiyle tutulan $x^3+2x+5$'in türevi $[2, 0, 3]$, yani $3x^2+2$ olur.

### 1.6 Modüler program

**Soru:** Bu menüler ve eklemeler `main` içinde mi, ayrı fonksiyonlarda mı yapılmalı? **Cevap:** Ayrı fonksiyonlarda. Menü bir fonksiyondur ve $-1$ girilene kadar çağrılır; polinom ekleme, sinüs ekleme gibi işler ayrı fonksiyonlardır.

Hoca yapısal programlamada anlattığı "low coupling, high cohesion" (düşük bağlılık, yüksek uyum) kuralını hatırlattı. Modülerliğin faydası şudur: bir fonksiyonda değişiklik yapıldığında yalnız o fonksiyon etkilenmelidir. Bütün program etkileniyorsa yaklaşım yeterince modüler değildir. Örneğin "diziyi sırala ve yazdır" tek bir fonksiyon değil, iki ayrı fonksiyon olmalıdır. Program, küçük parçalardan köprü kurar gibi bir araya getirilmelidir.

Yöntemlerin parametreleri ve durma koşulu (ör. $|x_{n+1}-x_n|$ ile hata ya da başka bir kriter) da programın parçasıdır; hangi durma koşulunun kullanılacağı kullanıcıya bir menüyle sorulabilir.

## 2. Bölüm 2'nin Tekrarı: Doğrusal Olmayan Denklemlerin Kökleri

### 2.1 Açık ve kapalı yöntemler

Doğrusal olmayan denklem denince sinüslü bir ifade ya da derecesi 2 veya daha büyük bir polinom akla gelir. Bu denklemlerin kökleri için iki tür yöntem görüldü:

- **Kapalı yöntemler:** $[a,b]$ gibi iki sınır kullanır, kökü bu iki sınır arasında sıkıştırarak sınırları birbirine yaklaştırır. Aralıkta sıfır geçişi (zero crossing) olup olmadığı kontrol edilir.
- **Açık yöntemler:** Tek bir başlangıç değeriyle başlar. Bu değere göre çözüme yaklaşabilir ya da uzaklaşabilir; çözümden uzaklaşma olasılığı açık yöntemlerin dezavantajıdır.

### 2.2 Ortalama değer ve ara değer teoremleri

Ortalama değer teoremi: $f$, $[a,b]$'de sürekli ve türevlenebilirse, $\dfrac{f(b)-f(a)}{b-a}$ eğimi, aralıktaki bir $c$ noktasındaki türeve eşittir. Hoca bu eşitliği sağlayan $c$ sayısının fonksiyonun "dalgalanma" sayısını gösterdiğini söyledi: ikinci dereceden fonksiyonda bir, üçüncü dereceden fonksiyonda iki $c$ değeri çıkar.

- $f(x)=x^2+5$, $[1,5]$: $\dfrac{f(5)-f(1)}{5-1} = \dfrac{30-6}{4} = 6$; $f'(c)=2c=6 \Rightarrow c=3$ (derste sözlü, 00:38:42).
- $f(x)=x^3+2x-5$, $[-1,1]$: ortalama değer $3$, $3c^2+2=3 \Rightarrow c=\pm\frac{1}{\sqrt 3}$ (ekrandan, 00:40:00). Çözümü Örnek Sorular bölümündedir.

Ara değer teoremi: $f(a)<f(b)$ ise aradaki bir $c$ için $f(c)$, $f(a)$ ile $f(b)$ arasındadır (tersi için de geçerlidir). Buna dayanarak $f(a)\cdot f(b)<0$ ise aralıkta en az bir kök vardır. Parçalı ya da süreksiz fonksiyonlarda bu yöntemler kullanılamaz; bütün yöntemler süreklilik şartı ister.

### 2.3 Durma koşulları

Bütün algoritmalarda durma koşulu yakınsamaya (convergence) dayanır: Bir yerden sonra bulunan kökler değişmemeye ya da hata azalmamaya başlar. Hoca bunu bir grafikle gösterdi (ekrandan, 00:45:00): yatay eksende iterasyon sayısı, düşey eksende hata ya da kökteki değişim (changing of root). Eğri önce dalgalanır, sonra düşer ve sabitlenir; sabitlendiği yer durma noktasıdır. Ölçütler: iterasyon sayısı, hata ve ardışık kökler arasındaki değişim.

### 2.4 İkiye bölme: karekök örneği

Hoca ikiye bölmenin mantığını karekökle anlattı (ekrandan, 00:45:00). $\sqrt{16}$ için bir öğrenci $1^2, 2^2, 3^2, 4^2$ diye denemeyi önerdi; $4^2=16$ bulununca sonuç $4$'tür. $\sqrt{18}$ için:

- $4^2=16<18$, $5^2=25>18$; kök $4$ ile $5$ arasındadır.
- Aralık yarılanır: $[4;\,4{,}5]$ mı, $[4{,}5;\,5]$ mi? $4{,}5^2 = 20{,}25 > 18$ olduğu için kök $[4;\,4{,}5]$'tedir (ara adım eklendi).
- Böyle yarılaya yarılaya gidilir. Bir yerden sonra sonuç çok küçük miktarlarda değişir ve durma koşulu sağlanır.

Elle çok zor olan bu iş, ikiye bölme (bisection) yöntemiyle kolayca yapılır.

> **Ders sonrası not:** Hoca ikiye bölmede $c$ noktasının "$a$ ile $b$ çarpılıp $1/2$ ile çarpılarak" bulunduğunu söyledi; doğrusu $c = \dfrac{a+b}{2}$, yani $a$ ile $b$ **toplanıp** ikiye bölünür.

### 2.5 Regula Falsi, Newton-Raphson ve kiriş yöntemi

- **Regula Falsi:** İkiye bölmedeki $1/2$ yerine, $a$, $b$, $f(a)$, $f(b)$ kullanılarak bir doğrusal interpolasyonla daha iyi bir oran bulunur. Böylece kök daha hızlı bulunabilir.
- **Grafik yöntemi:** Yalnız bir $a$ değeri vardır; arama $a$ ile $a+\Delta x$ arasında yapılır, $\Delta x$ bir yerden sonra küçültülür.
- **Newton-Raphson (ekrandan, 00:50:00):** $(x_0, f(x_0))$ noktasındaki teğetin x eksenini kestiği nokta bir sonraki kök tahminidir. Teğet doğrusu $y - f(x_0) = f'(x_0)(x-x_0)$; $y=0$ konunca $x = x_0 - \dfrac{f(x_0)}{f'(x_0)}$; genel hali

$$x_{k+1} = x_k - \frac{f(x_k)}{f'(x_k)}.$$

- **Kiriş (secant) yöntemi:** Türevi almak zor olduğunda türev yerine iki noktadan geçen doğrunun eğimi kullanılır:

$$f'(x_k) \approx \frac{f(x_{k-1}) - f(x_k)}{x_{k-1} - x_k}.$$

Türevi kolay alınabiliyorsa Newton-Raphson'u kullanmak daha kolaydır.

## 3. Tekrarlama Metodu (Fixed Point Iteration)

### 3.1 Tanım

Bölüm 2'nin son yöntemi tekrarlama metodudur; açık yöntemlerdendir. Slayttaki maddeler (ekrandan, 01:05:00):

1. Doğrusal olmayan ve analitik çözümü olmayan tek bilinmeyenli denklemlerin köklerini bulmada kullanılır.
2. Kökü bulunacak $f(x)$ fonksiyonu, $x$ değişkeni sol tarafta tek kalacak şekilde $x=g(x)$ olarak parçalanır.
3. Bu şartı sağlayan birden fazla $x=g(x)$ çifti olabilir. Hangisinin seçileceğini bazı şartlar belirler.
4. Çözülecek denklem sayısı birden ikiye çıkar, ama denklemler basitleşir.
5. Çözüme başlamadan önce $f(x)=0$, $x=g(x)$ haline getirilir.
6. $g(x)$'in $[a,b]$ aralığında bazı şartları sağlayıp sağlamadığı kontrol edilir.
7. Şartlar sağlanıyorsa başlangıç değeri $g(x)$'te yerine konur ve durma noktasına kadar devam edilir.

Kısacası yapılan şey $f(x) = x - g(x) = 0$ yazıp $g(x)$'i bulmaktır. Solda daima tek başına $x$ kalmalıdır.

### 3.2 Bir $f$ için birden çok $g$

Hoca bir denklem üzerinde iki farklı $g(x)$ gösterdi (derste sözlü, 01:06:01):

- $9x+10$ karşıya atılıp iki tarafın karekökü alınırsa: $x = \sqrt{9x+10}$.
- $9x$ karşıya atılıp iki taraf $9$'a bölünürse: $x = \dfrac{x^2-10}{9}$.

<!-- BELİRSİZ: Slayttaki denklem karede görünmüyor; iki g(x) biçiminden denklemin x^2 - 9x - 10 = 0 olduğu anlaşılıyor. -->

Hangisinin seçileceğine yakınsama şartıyla karar verilir.

### 3.3 Grafik yorumu

Hoca araya bir slayt ekleyip şunu çizdi (ekrandan, 01:10:00): $y=x$ doğrusu ve $y=g(x)$ eğrisi. Bu ikisinin kesiştiği nokta ortak çözümdür, yani $f(x)=x-g(x)=0$'ın köküdür.

- $x_0$ noktasından başlanır. $x_0$'ın $g$'deki görüntüsü $g(x_0)$'dır.
- Bu değer yatay olarak $y=x$ doğrusuna taşınınca x eksenindeki karşılığı $x_1 = g(x_0)$ olur.
- Aynı işlem $x_1$ için tekrarlanır: $x_2 = g(x_1)$, sonra $x_3 = g(x_2)$, genel olarak $x_i = g(x_{i-1})$.
- Noktalar adım adım kesişim noktasına yaklaşır.

Hocaya göre yöntem etkilidir, çünkü çözüm fonksiyonun kendi içindeki bir parçadan aranır. Önceki yöntemlerde $a$ ile $b$ toplanıp ikiye bölünüyor ya da türevle bir katsayı bulunuyordu; burada karmaşık bir fonksiyon iki basit fonksiyon cinsinden yazılır.

### 3.4 Yakınsama şartı

- $[a,b]$ aralığında sıfır geçişi olmalıdır ($f(a)\cdot f(b)<0$).
- $f(x)$ ve $g(x)$ aralıkta türevlenebilir (sürekli) olmalıdır.
- $|g'(a)|<1$ ve $|g'(b)|<1$ olmalıdır.

Şart sağlanmazsa çözümden uzaklaşma (ıraksama) beklenir; başka bir $g(x)$ seçilir. Alternatif olarak aralıkta yeni bir başlangıç noktası $x_i$ aranır: $\dfrac{g(x_i) - g(x_{i+1})}{x_i - x_{i+1}}$ oranının (ortalama değer teoremindeki gibi bir eğim) mutlak değerce $1$'den küçük olmasını sağlayan bir nokta seçilir.

<!-- BELİRSİZ: Bu ikinci kontrolün slayttaki tam yazılışı karede görünmüyor; altyazıda "0 ve 1 aralığında" deniyor. -->

> **Ek bilgi (derste anlatılmadı):** $|g'(x)|<1$ şartının nedeni şudur: kök $r$ ise $x_{i+1} - r = g(x_i) - g(r) \approx g'(r)(x_i - r)$ olur. Her adımda hata yaklaşık $|g'(r)|$ katına iner; bu sayı $1$'den küçükse hata küçülür, büyükse büyür.

### 3.5 Örnek: $\sin x + x - 1 = 0$, $[0,1]$

Slayttaki soru ve çözümün ilk adımları (ekrandan, 01:15:00):

- $f(x) = \sin x + x - 1$, $[0,1]$.
- $f(0) = -1$, $f(1)\approx 0{,}84$; $f(0)\cdot f(1)<0$, aralıkta kök vardır. $f$ ve $g$ $[0,1]$'de türevlenebilirdir.
- 1. adım: $x=g(x)$ elde edilir. Bu denklemde başka seçenek yoktur: $x$ solda kalır, $\sin x$ ve $-1$ karşıya geçer: $g(x) = -\sin x + 1$.
- 2. adım: Tekrarlama metoduna uygun mu? $g'(x) = -\cos x$. $|g'(0)| = 1$, $1$'den küçük değildir, şartı sağlamaz. $|g'(1)| = \cos 1 \approx 0{,}54 < 1$, sağlar.
- $0$ noktası başlangıç olarak seçilemez; $x_0 = 1$ alınır.
- $x_1 = -\sin 1 + 1 \approx 0{,}1585$; sonra $x_1$ yerine konup $x_2$, $x_2$'den $x_3$ bulunur ve durma koşuluna kadar devam edilir.

Hoca ikinci kontrolde $g(1)\approx 0{,}158$ değerinin kullanıldığını okudu (derste sözlü, 01:13:32).

<!-- BELİRSİZ: Slayttaki iterasyon tablosu karede görünmüyor. -->

> **Ders sonrası not:** Altyazıda $f(1)$ değeri "0.4" diye geçiyor; slaytta ve hesapta $f(1) = \sin 1 \approx 0{,}84$'tür.

### 3.6 Örnek: $x^5 + x - 3 = 0$

Bu denklem için birden fazla $g(x)$ yazılabilir (derste sözlü, 01:15:20):

- $x$ yalnız bırakılıp $x^5$ ve $3$ karşıya atılırsa: $x = 3 - x^5$.
- $x^5$ solda bırakılıp iki tarafın beşinci dereceden kökü alınırsa: $x = \sqrt[5]{3-x}$.
- Hocanın kendi bulduğu: $x$ parantezine alınırsa $x(x^4+1) = 3$, buradan $x = \dfrac{3}{x^4+1}$.

Sonra her birinin uygunluğu, türevde sınırları yerine koyup sonucun mutlak değerce $1$'den küçük olup olmadığına bakılarak ispatlanır.

<!-- BELİRSİZ: Bu örneğin aralığı ve slayttaki uygunluk hesabı karede görünmüyor. -->

### 3.7 Durma koşulları

Uygunluk gösterildikten sonra iş kolaydır: $x_0$ $g$'de yerine konur, $x_{i+1}$ bulunur ve durma koşuluna kadar devam edilir.

- Belli bir iterasyon sayısı: o sayıda iterasyondan sonra bulunan $x$ kök kabul edilir.
- Gerçek kök biliniyorsa: $|x_{i+1} - x_{\text{gerçek}}|$ toleransın altına inince durulur (ör. gerçek kök $5$, bulunan $4{,}999$).
- Gerçek kök bilinmiyorsa (hocanın en sevdiği yöntem): $|x_{i+1} - x_i|$ toleransın altına inince durulur. Bu, 2.3'teki grafiğin yorumudur: değerler bir yerde sabitlenir, değişim çok küçülür.

### 3.8 Örnek: $x^2 - 2x - 3 = 0$, $x_0=4$, hata $0{,}005$

Bu fonksiyonun kökleri $(x-3)(x+1)=0$'dan $3$ ve $-1$'dir. Tekrarlama metodu için slaytta üç $g(x)$ ve tabloları verildi (ekrandan, 01:20:00).

**1. $g(x) = (2x+3)^{1/2}$:** $x^2 = 2x+3$, iki tarafın karekökü alınır.

| $x_i$ | $x_{i+1} = g(x_i)$ | $\lvert x_{i+1}-x_i\rvert$ |
|---|---|---|
| 4 | 3,316 | 0,684 |
| 3,316 | 3,104 | 0,212 |
| 3,104 | 3,034 | 0,07 |
| 3,034 | 3,011 | 0,023 |
| 3,011 | 3,004 | 0,007 |
| 3,004 | 3,001 | 0,003 |

Fark her adımda azalır; bu, doğru yolda olunduğunu gösterir. $0{,}003 < 0{,}005$ olduğunda durulur: $x_{\text{kök}} \approx 3{,}001$. Hoca, köklü fonksiyonun türevini almanın uzun süreceğini, azalan farkın zaten yakınsamayı gösterdiğini söyledi.

**2. $g(x) = \dfrac{3}{x-2}$:** $x(x-2) = 3$'ten. $x=2$'de süreksizlik vardır; $x$ hiçbir zaman $2$ alınmamalıdır.

| $x_i$ | $x_{i+1}$ | $\lvert x_{i+1}-x_i\rvert$ |
|---|---|---|
| 4 | 1,5 | 2,5 |
| 1,5 | −6 | 7,5 |
| −6 | −0,375 | 5,625 |
| −0,375 | −1,29032 | 0,91532 |
| −1,29032 | −0,91176 | 0,37856 |
| −0,91176 | −1,03030 | 0,11854 |
| −1,03030 | −0,98999 | 0,04031 |
| −0,98999 | −1,00335 | 0,0133 |
| −1,00335 | −0,99888 | 0,00446 |
| −0,99888 | −1,00037 | 0,00149 |

Önce uzaklaşır (fark $2{,}5 \to 7{,}5$), sonra yakınsamaya başlar ve $-1$ köküne ulaşır. Böylece bir $g(x)$ ile $3$, diğeriyle $-1$ bulunmuş olur.

> **Ders sonrası not:** Slayttaki tablonun dördüncü satırında $g(-0{,}375)$ değeri $-1{,}29032$ yazılmış; doğrusu $3/(-0{,}375-2) = 3/(-2{,}375) \approx -1{,}26316$'dır. Python ile doğru değerlerden devam edildiğinde dizi $-1{,}26316 \to -0{,}91935 \to -1{,}02762 \to -0{,}99088 \to -1{,}00305 \to -0{,}99898$ olur ve yine $-1$'e yakınsar. Ayrıca hata $0{,}005$ ise iterasyon fark $0{,}00446$'ya indiğinde durabilirdi; slayt bir adım daha ilerleyip $0{,}001$ düzeyinde durmuş.

**3. $g(x) = \dfrac{x^2-3}{2}$:** $2x = x^2 - 3$'ten.

| $x_i$ | $x_{i+1}$ | $\lvert x_{i+1}-x_i\rvert$ |
|---|---|---|
| 4 | 6,5 | 2,5 |
| 6,5 | 19,625 | 13,125 |
| 19,625 | 191,07031 | 171,44531 |
| 191,07031 | 18252,43216 | 18061,36 |

Değerler sürekli büyür ve fark açılır: ıraksar, şart sağlanmıyor. Slaytta $1 < |g'(x_0)|$ yazılı. Hesap: $4^2 = 16$, $16-3=13$, $13/2 = 6{,}5$; $4$'ten $6{,}5$'a, oradan $19{,}625$'e gidilir.

Bu kontrol bir ön kontroldür: boşuna iş yapmamak için iterasyona başlamadan $g'(x_0)$'a bakılır.

> **Ders sonrası not:** Hoca bu $g(x)$'in türevini $2x$, $g'(4)=8$ diye söyledi. $g(x) = (x^2-3)/2$'nin türevi $x$'tir; $|g'(4)| = 4$. Sonuç değişmez: $4>1$ olduğu için ıraksama beklenir.

> **Hocanın vurgusu:** Yöntemi programlamak çok kolaydır; önemli olan $g(x)$'in doğru tespitidir.

Hoca bu yöntemle Bölüm 2'yi kapattı ve derste anlatılan doğrusal olmayan denklem yöntemlerinin bunlar olduğunu, başka birçok yöntemin de bulunduğunu söyledi.

## 4. Doğrusal Denklem Takımlarına Giriş ve Matris Kavramları

### 4.1 Doğru denklemi ve denklem takımı

Bölüm 3'te doğrusal denklemlere geçildi. Doğru denklemi, değişkenlerin üssü olmayan, başında bir katsayı bulunabilen denklemdir: $2x+5=0$. Doğrusal denklem takımı ise birden fazla bilinmeyenli birden fazla doğru denkleminin bir araya gelmesidir:

$$2x + 3y = 6,\qquad 3x - y = 16$$

İki bilinmeyenli takımlar elle çözülebilir, ama bilinmeyen sayısı arttıkça ve katsayılar ondalıklı oldukça analitik çözümler zorlaşır. Lineer cebir dersi bu takımların çözümü üzerinedir; sayısal analizde ise yaklaşık çözüm veren yöntemler görülecektir. Hocaya göre bu yöntemlerin neredeyse hepsi bir `for` ya da `while` döngüsüyle kodlanabilir. Yöntemlerden önce lineer cebirdeki bazı kavramlar hatırlatıldı.

### 4.2 Matris ve vektör

Matris, bilgisayarcı gözüyle iki boyutlu bir dizidir: her satırı $n$ elemanlı bir diziden oluşan bir veri yapısı. Tek satır ya da tek sütundan oluşursa vektör (dizi) adını alır. Matrisler köşeli parantez içinde gösterilir. Matematikte indisler $1$'den, C'de $0$'dan başlar; ikisini de bilmek gerekir.

### 4.3 Alt ve üst üçgen matris

Slayttaki tanım (ekrandan, 01:30:00):

- Köşegenin üstündeki elemanlar sıfırsa **alt üçgen matris**.
- Köşegenin altındaki elemanlar sıfırsa **üst üçgen matris**.

Denklem takımının katsayıları bir matrise yazılır. Örneğin $2x+3y=6$, $x-4y=8$ için:

$$\begin{bmatrix}2 & 3\\ 1 & -4\end{bmatrix}\begin{bmatrix}x\\ y\end{bmatrix} = \begin{bmatrix}6\\ 8\end{bmatrix}$$

$2\times 2$ bir matrisle $2\times 1$ bir matris çarpılınca $2\times 1$ bir matris elde edilir; böylece katsayılarla bilinmeyenler arasında ilişki kurulur. Matris büyüdükçe alt ya da üst tarafın sıfır olması çözümü kolaylaştırır; bu yüzden üçgen matris kavramı önemlidir.

### 4.4 Birim, köşegen ve band matris

- **Birim matris:** Köşegen üzerindeki bütün elemanlar $1$, diğerleri $0$.
- **Köşegen matris:** Köşegende $1$'den farklı değerler olabilir, diğer elemanlar $0$.
- **Band matris:** Köşegen etrafında belli bir genişlikte (bir ya da iki seviye) sıfırdan farklı değerler bulunur, diğer bütün elemanlar $0$'dır. Kısmi türevli denklemler (partial derivation) konusunda kullanılacaktır.

> **Ders sonrası not:** Hoca Matlab'de birim matrisi üreten komutu "once(5) gibi" diye hatırladığını, sözdiziminden emin olmadığını söyledi. Matlab'de $5\times 5$ birim matris büyük olasılıkla `eye(5)` ile üretilir; `ones(5)` ise bütün elemanları $1$ olan matrisi verir.

### 4.5 Transpoz ve simetrik matris

Transpoz, matrisin satırları ile sütunlarının yer değiştirmesidir; birinci satırdaki $1, 2, 3$ birinci sütuna geçer. Transpoz almak için matrisin kare olması gerekmez.

Transpozu kendisine eşit olan matrise **simetrik matris** denir (ekrandan, 01:35:00):

$$[A] = \begin{bmatrix}1&2&3\\2&5&6\\3&6&9\end{bmatrix} = [A]^T$$

Hoca simetriyi kontrol eden algoritmayı öğrencilerle birlikte kurdu (Örnek Sorular bölümünde ayrıntısı var). Her $i,j$ için $a_{ij} = a_{ji}$ olup olmadığına bakılır; bir eşitsizlikte döngüden çıkılır. $a_{12}$ ile $a_{21}$ karşılaştırılınca $a_{21}$ ile $a_{12}$'ye tekrar bakmaya gerek yoktur. Bu yüzden $j$, $1$'den değil $i$'den başlatılır.

### 4.6 Kofaktör, adjoint ve ortogonal matris

Determinant, hocanın tanımıyla bir matrisin gerçel sayılardaki karşılığıdır; $2\times 2$, $3\times 3$ ve daha yüksek boyutlular için hesaplanır.

**Kofaktör** (ekrandan, 01:40:00): Bir elemanın bulunduğu satır ve sütun silinerek elde edilen matrisin işaretli determinantı, o elemanın kofaktörüdür. Bu işlem bütün elemanlar için yapılıp yerine konursa kofaktör matrisi elde edilir.

$$\alpha_{1,1} = (-1)^{1+1}\begin{vmatrix}a_{2,2} & a_{2,3}\\ a_{3,2} & a_{3,3}\end{vmatrix},\qquad \alpha_{2,1} = (-1)^{2+1}\begin{vmatrix}a_{1,2} & a_{1,3}\\ a_{3,2} & a_{3,3}\end{vmatrix}$$

$$\text{kofaktör}[A] = \begin{bmatrix}\alpha_{1,1}&\alpha_{1,2}&\alpha_{1,3}\\ \alpha_{2,1}&\alpha_{2,2}&\alpha_{2,3}\\ \alpha_{3,1}&\alpha_{3,2}&\alpha_{3,3}\end{bmatrix}$$

Bunu programla hesaplamak için $a_{ij}$ seçildiğinde $i$. satır ve $j$. sütun dışındaki elemanlar determinant hesabına alınır ve $(-1)^{i+j}$ ile çarpılır. Kalan matris $2\times 2$ ise yeni bir matrise gerek kalmadan ilgili hücreler çapraz çarpılıp çıkarılarak sonuç bulunabilir.

**Adjoint matris**, kofaktör matrisinin transpozudur. Adjoint ile matrisin tersi bulunur: adjoint matrisin her elemanı $\det(A)$'ya bölünür.

$$A^{-1} = \frac{\operatorname{adj}(A)}{\det(A)}$$

> **Hocanın vurgusu:** Bir matrisin tersini almak için iki önemli şart vardır ve bunlar "hep atlanır": matris kare olmalı ve determinantı sıfırdan farklı olmalıdır.

**Ortogonal matris:** Hoca önce "matris tersine eşitse ortogonaldir" dedi, sonra slayttaki "transpozu tersine eşit" ifadesinden emin olmadığını söyleyip kontrol etmek üzere not aldı.

> **Ders sonrası not:** Ortogonal matrisin tanımı $A^T = A^{-1}$, yani $A^T A = I$'dır; slayttaki "transpozu tersine eşit" ifadesi doğrudur.

## 5. Matris İşlemleri ve Elementer Satır İşlemleri

### 5.1 Toplama, çıkarma ve çarpma

Toplama ve çıkarma aynı boyuttaki matrislerde yapılır; aynı konumdaki elemanlar toplanır ya da çıkarılır.

Çarpmada $A$'nın $i$. satırı ile $B$'nin $j$. sütunu karşılıklı çarpılıp toplanır (nokta çarpımı, dot product); sonuç $C$'nin $(i,j)$ elemanıdır. Bunun için $A$'nın sütun sayısı $B$'nin satır sayısına eşit olmalıdır. Matrisler birbirine doğrudan bölünemez, ama bir matris bir sayıya bölünebilir (adjoint örneğindeki gibi).

> **Ek bilgi (derste anlatılmadı):** Hocanın indis gösterimi altyazıda karışık geçiyor. Standart yazılışla $A_{m\times n}\cdot B_{n\times p} = C_{m\times p}$ ve $c_{ij} = \sum_{k=1}^{n} a_{ik}\,b_{kj}$'dir.

### 5.2 Elementer satır işlemleri

Denklem sistemlerinin matrisle çözümünde katsayılar alınır, araya bir çizgi çekilip sağ taraftaki sonuçlar ek bir sütun olarak yazılır (genişletilmiş matris). Slayttaki örnek sistem (ekrandan, 01:45:00):

$$x + 3y - z = 10,\qquad 3x - y + 2z = 5,\qquad x + 5y - 2z = -3$$

Çözümü değiştirmeyen izinli işlemlere elementer satır işlemleri denir:

- **I. Bir satırı bir sayıyla çarpmak.** $x+3y-z=10$ ile $2x+6y-2z=20$ aynı denklemdir.
- **II. İki satırın yerini değiştirmek.** Denklemlerin hangi sırayla verildiğinin hiçbir anlamı yoktur.
- **III. Bir satırı başka bir satıra eklemek ya da bir satırı bir sayıyla çarpıp başka bir satıra eklemek.**

III için slayttaki örnek (ekrandan, 01:55:00):

$$\left[\begin{array}{ccc|c}1&3&-1&10\\3&-1&2&5\\1&5&2&-3\end{array}\right] \xrightarrow{\;S_1+S_2\to S_1,\;\;3S_1\to S_3\;} \left[\begin{array}{ccc|c}4&2&1&15\\3&-1&2&5\\12&6&3&45\end{array}\right]$$

$S_1+S_2$ ile birinci satır $[4\;\;2\;\;1 \mid 15]$ olur; yeni $S_1$'in üç katı $[12\;\;6\;\;3 \mid 45]$ üçüncü satıra yazılır. Slayttaki kural: orijinal matris ile genişletilmiş ve üzerinde elementer satır işlemi yapılmış matrisin çözümleri aynıdır.

**Soru:** $3S_1$ doğrudan $S_3$'e yazılınca en alttaki denklemi kaybetmiyor muyuz? Sağdaki matris soldakine eşit görünmüyor. **Cevap:** Hoca önce satırın kendi katıyla değiştirilmesinin sorun olmadığını söyledi, sonra öğrencinin haklı olduğunu kabul etti: III. işlemde satır başka bir satırın üzerine **eklenmelidir**. Doğru işlem $S_3 + 3S_1 \to S_3$'tür ve üçüncü satır $[13\;\;11\;\;5 \mid 42]$ olur. Slaytın büyük olasılıkla yalnız işlemin yazılışını göstermek için hazırlandığı, bu haliyle eşitliğin sağlanmadığı konuşuldu.

<!-- BELİRSİZ: Slayttaki üçüncü satır [1 5 2 | -3], önceki slayttaki denklem ise x + 5y - 2z = -3; işaret farkı slaytların kendisinde. -->

## 6. Matrisin Tersinin Alınması

### 6.1 Yöntem

Slayttaki yöntem (ekrandan, 01:50:00):

$$[A][I] \xrightarrow{\text{Elementer işlemler}} [I][A^{-1}]$$

Verilen matris $A$ ve birim matris $I$ üzerinde aynı elementer satır işlemleri yapılarak $A$ birim matrise, birim matris de $A$'nın tersine dönüştürülür. Mantığı $A\cdot A^{-1} = I$ eşitliğidir; iki taraf uygun biçimde çarpılınca $A\cdot I$ ile $I\cdot A^{-1}$ arasında bir eşitlik kurulur.

Slayttaki notlar:

- Sadece kare matrislerin tersi alınır.
- Her kare matrisin tersi olmayabilir: $A$'yı birim matris haline getirirken bir satır tamamen $0$ oluyorsa ters alınamaz (determinant sıfırdır).
- Matris kare değilse tersini almadan önce bir ön işlem gerekir: yaklaşık ters (pseudo inverse).

Yaklaşık ters örneği olarak hoca iki denklemli, üç bilinmeyenli bir sistem yazdı: $2x+3y+z=5$, $x-2y+3z=8$. Tam çözüm için üç denklem gerekir, ama yaklaşık tersle yaklaşık çözümler bulunabilir.

> **Ek bilgi (derste anlatılmadı):** Kare olmayan $A$ için en çok kullanılan yaklaşık ters Moore-Penrose tersidir. Satırları doğrusal bağımsız (az denklemli) bir sistemde $A^{+} = A^T(AA^T)^{-1}$ alınır ve $x = A^{+}b$, denklemleri sağlayan en küçük normlu çözümü verir.

### 6.2 Örnek: $\begin{bmatrix}1&2\\3&4\end{bmatrix}$'ün tersi

Hoca slayttaki çözümü adım adım anlattı (derste sözlü, 01:50:52). Hedef, soldaki matrisi birim matrise getirmektir; işlemlere nereden başlanacağının kesin bir kuralı yoktur.

Başlangıç:

$$\left[\begin{array}{cc|cc}1&2&1&0\\3&4&0&1\end{array}\right]$$

1. $3$'ü sıfırlamak için birinci satır $-3$ ile çarpılıp ikinci satıra eklenir: $-3S_1 + S_2 \to S_2$.

$$\left[\begin{array}{cc|cc}1&2&1&0\\0&-2&-3&1\end{array}\right]$$

2. $-2$'yi $1$ yapmak için ikinci satır $-\tfrac{1}{2}$ ile çarpılır: $-\tfrac12 S_2 \to S_2$.

$$\left[\begin{array}{cc|cc}1&2&1&0\\0&1&1{,}5&-0{,}5\end{array}\right]$$

3. Birinci satırdaki $2$'yi sıfırlamak için $-2S_2 + S_1 \to S_1$.

$$\left[\begin{array}{cc|cc}1&0&-2&1\\0&1&1{,}5&-0{,}5\end{array}\right]$$

Sol taraf birim matris olduğunda çizginin sağında kalan kısım ters matristir:

$$A^{-1} = \begin{bmatrix}-2 & 1\\ 1{,}5 & -0{,}5\end{bmatrix}$$

Sonuç python ile ($A\cdot A^{-1} = I$) doğrulandı.

<!-- BELİRSİZ: Bu slayt karede okunmuyor; ara matrisler altyazıdaki işlemlerden kuruldu. Altyazıda ikinci işlem "1 bölü 2 S2" diye geçiyor, -2'yi 1 yapan çarpan -1/2'dir. -->

Hoca son olarak kare olmayan matrislerin tersi ve Gauss-Jordan eleme yöntemiyle ters bulma ve denklem çözmenin gelecek derste görüleceğini söyledi. Doğrusal denklem takımlarının çözümünde dolaylı (yaklaşık çözüm veren, algoritmik) ve dolaysız (analitik) yöntemler vardır; bunlar doğrudan ve basitçe kodlanabilir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:40:00)

$f(x) = x^3 + 2x - 5$ fonksiyonunun $[-1,1]$ aralığında ortalama değer teoremini sağlayan noktaları bulunuz.

**Çözüm (derste verildi):**

- 1. adım: $f(x) = x^3+2x-5$, $[-1,1]$ aralığında süreklidir.
- 2. adım: Ortalama değer $= \dfrac{f(1)-f(-1)}{1-(-1)} = \dfrac{-2-(-8)}{2} = 3$.
- $f'(c) = 3$ olmalı. $f'(x) = 3x^2 + 2$; $3c^2 + 2 = 3 \Rightarrow c^2 = \tfrac13 \Rightarrow c = \tfrac{1}{\sqrt3}$ ya da $c = -\tfrac{1}{\sqrt3}$.
- İki değer de $[-1,1]$ içindedir. İki $c$ çıkması, fonksiyonun bu aralıkta iki kez "dalgalandığını" gösterir.

### Soru 2 (derste sözlü, 00:38:42)

$f(x) = x^2+5$ için $[1,5]$ aralığında ortalama değer teoremini sağlayan nokta nedir?

**Çözüm (derste verildi):** $\dfrac{f(5)-f(1)}{5-1} = \dfrac{30-6}{4} = 6$; $f'(c) = 2c = 6 \Rightarrow c = 3$. İkinci dereceden fonksiyon olduğu için tek bir $c$ çıkar.

### Soru 3 (derste sözlü, 00:43:20)

$\sqrt{16}$ ve $\sqrt{18}$ ikiye bölme mantığıyla nasıl hesaplanır?

**Cevap (derste verildi):** $\sqrt{16}$ için kareler denenir: $1^2, 2^2, 3^2, 4^2 = 16$, sonuç $4$. $\sqrt{18}$ için $4^2 = 16 < 18 < 25 = 5^2$, kök $[4,5]$'tedir. Aralık yarılanır ve orta noktanın karesi $18$ ile karşılaştırılır ($4{,}5^2 = 20{,}25 > 18$ olduğu için $[4;\,4{,}5]$, ara adım eklendi). Değişim çok küçülünce durulur.

### Soru 4 (ekrandan, 01:15:00)

$\sin x + x - 1 = 0$ denkleminin $[0,1]$ aralığında yaklaşık kökünü tekrarlama metoduyla bulunuz.

**Çözüm (derste kısmen verildi):** $g(x) = -\sin x + 1$; $f(0)\cdot f(1) < 0$; $|g'(0)| = 1$ şartı sağlamaz, $|g'(1)| = \cos 1 \approx 0{,}54$ sağlar; $x_0 = 1$, $x_1 \approx 0{,}1585$.

> **Çözüm (derste verilmedi):** İterasyona devam edilirse değerler kökün iki yanında salınarak yaklaşır: $x_2 \approx 0{,}8421$, $x_3 \approx 0{,}2539$, $x_4 \approx 0{,}7488$, $x_5 \approx 0{,}3192$, ... Kökte $|g'(r)| = \cos r \approx 0{,}87$ olduğu için yakınsama yavaştır. $|x_{i+1}-x_i| < 0{,}005$ ölçütüyle python'da 38. iterasyonda durulur ve kök $\approx 0{,}511$ bulunur (gerçek kök $\approx 0{,}5110$).

### Soru 5 (ekrandan, 01:20:00)

$f(x) = x^2 - 2x - 3$ fonksiyonunun köklerini $x_0 = 4$ başlangıç noktası ve $0{,}005$ hata ile bulunuz.

**Çözüm (derste verildi):** Bölüm 3.8'deki üç tablo. $g(x)=\sqrt{2x+3}$ ile $x_{\text{kök}} \approx 3{,}001$; $g(x)=3/(x-2)$ ile $x_{\text{kök}} \approx -1$; $g(x) = (x^2-3)/2$ ıraksar ($|g'(4)| > 1$). Değerler python ile kontrol edildi; ikinci tablodaki hesap hatası için 3.8'deki ders sonrası nota bakın.

### Soru 6 (derste sözlü, 01:33:23)

Bir matrisin transpozunu almak için kare olması gerekir mi?

**Cevap (derste verildi):** Hayır. Transpoz satır ve sütunların yer değiştirmesidir; $m\times n$ bir matrisin transpozu $n\times m$'dir.

### Soru 7 (derste sözlü, 01:33:49)

Bir matrisin simetrik olup olmadığını kontrol eden algoritma nasıl yazılır? Kaç karşılaştırma yapılır?

**Cevap (derste verildi):** Bir öğrenci her $i, j$ için $a_{ij} == a_{ji}$ kontrolünü önerdi; eşit olmayan bir durum çıkınca döngüden çıkılır. $i$, $1$'den satır sayısına kadar gider. $j$'yi $1$'den başlatmak gereksizdir, çünkü $(1,2)$ çifti kontrol edildiyse $(2,1)$'e tekrar bakmaya gerek yoktur; bu yüzden $j$, $i$'den $n$'ye kadar gider. Hoca karşılaştırma sayısını $\dfrac{n(n+1)}{2}$ olarak buldu.

> **Ders sonrası not:** Hoca iç döngüdeki işlem sayısını "$n-i-1$" diye yazdı; $j = i, \dots, n$ için bu sayı $n-i+1$'dir ve toplam $\sum_{i=1}^{n}(n-i+1) = \dfrac{n(n+1)}{2}$ çıkar (hocanın sonucu). Köşegen elemanı kendisiyle karşılaştırmaya gerek olmadığı için $j$, $i+1$'den başlatılırsa sayı $\dfrac{n(n-1)}{2}$'ye iner.

> **Çözüm (derste verilmedi):** Aşağıdaki C kodu derste yazılmadı; ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve iki matrisle çalıştırıldı (çıktı: birinci matris için 1, ikinci için 0).

```c
#include <stdio.h>
#define N 3

int simetrik_mi(double a[N][N], int n) {
    int i, j;
    for (i = 0; i < n; i++)
        for (j = i + 1; j < n; j++)
            if (a[i][j] != a[j][i])
                return 0;
    return 1;
}

int main(void) {
    double a[N][N] = {{1, 2, 3}, {2, 5, 6}, {3, 6, 9}};
    double b[N][N] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    printf("A simetrik mi: %d\n", simetrik_mi(a, N));
    printf("B simetrik mi: %d\n", simetrik_mi(b, N));
    return 0;
}
```

### Soru 8 (derste sözlü, 01:50:52)

$\begin{bmatrix}1&2\\3&4\end{bmatrix}$ matrisinin tersini elementer satır işlemleriyle bulunuz.

**Çözüm (derste verildi):** $-3S_1 + S_2 \to S_2$, $-\tfrac12 S_2 \to S_2$, $-2S_2 + S_1 \to S_1$; sonuç $A^{-1} = \begin{bmatrix}-2&1\\1{,}5&-0{,}5\end{bmatrix}$. Ara matrisler Bölüm 6.2'dedir.

## Dersin Toparlaması

Dersin ilk bölümünde kök bulma yöntemlerini gerçek bir programda kullanmanın ön şartı olan fonksiyon modelleme ele alındı: polinom tek bir katsayı dizisiyle (indis = derece), diğer fonksiyon türleri ise terim başına bir satır olan matrislerle tutulabilir. Serbest metin girişini çözümlemek zor bir dize işleme problemi olduğu için menülü, modüler bir yapı önerildi. Ardından Bölüm 2'deki kapalı ve açık yöntemler, ortalama değer ve ara değer teoremleri ve durma koşulları tekrarlandı. Son yöntem olarak tekrarlama metodu anlatıldı: $f(x)=0$ denklemi $x=g(x)$ biçimine getirilir, $x_{i+1}=g(x_i)$ ile ilerlenir, ve aynı $f$ için yazılan farklı $g$'lerden $|g'(x)|<1$ şartını sağlayan seçilir. $x^2-2x-3$ örneği, aynı başlangıç noktasından farklı $g$'lerle farklı köklere ulaşılabileceğini ya da ıraksanabileceğini gösterdi.

İkinci bölümde Bölüm 3'e, doğrusal denklem takımlarına giriş yapıldı. Üçgen, birim, köşegen, band, simetrik, kofaktör, adjoint, ters ve ortogonal matris kavramları, matris çarpımı, elementer satır işlemleri ve $[A \mid I] \to [I \mid A^{-1}]$ ile ters matris bulma tekrar edildi. Gelecek derste kare olmayan matrisler, Gauss-Jordan eleme yöntemi ve doğrusal denklem takımlarının dolaylı ve dolaysız çözüm yöntemlerine geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
