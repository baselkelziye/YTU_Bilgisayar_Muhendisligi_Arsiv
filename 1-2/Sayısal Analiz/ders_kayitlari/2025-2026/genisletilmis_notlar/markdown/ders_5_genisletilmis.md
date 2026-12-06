# Ders 5 Genişletilmiş Notu: Enterpolasyon (Doğrusal, Eğrisel, Gregory-Newton, Lagrange) ve Sınav Sorularının Çözümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sonlu Farkların Hatırlatılması
- 2. Enterpolasyon Nedir?
- 3. Doğrusal Enterpolasyon ve Spline
- 4. Eğrisel (Polinom) Enterpolasyon
- 5. Gregory-Newton Enterpolasyonu
- 6. Değişken Dönüşümlü Gregory-Newton Enterpolasyonu
- 7. Lagrange Enterpolasyonu
- 8. Sınav Sorularının Çözümü
- Örnek Sorular

## 1. Sonlu Farkların Hatırlatılması

Ders, bir önceki derste görülen sonlu farkların kısa bir tekrarıyla başladı. Sonlu farklar, verinin girdi-çıktı biçiminde olduğu durumlarda kullanılan ve değişimi ifade eden işlemlerdir. Elimizde bir $x$ girdisi ve ona karşılık bir $y$ çıktısı vardır, ama ikisi arasındaki bağıntıyı bilmeyiz. Örneğin 3 girince 8, 4 girince 18 çıkmıştır; 5 girince ne çıkar? Sonlu fark işlemleriyle bu bağıntı tahmin edilir ve bu tahminle ileriye dönük tahmin yapılır.

Birinci derece ileri fark yukarı bakan üçgenle gösterilir (ekrandan, 00:10:00):

$$\Delta f_i = f_{i+1} - f_i, \qquad i = 0, 1, \ldots, n$$

Burada $i$ satır indisidir ($0, 1, 2, \ldots$) ve $y_i = f_i$'dir. Örneğin $\Delta f_2$ hesaplanırken $f_3 - f_2$ kullanılır. İkinci ve üçüncü derece farklar iç içe hesaplanır. Geri farkta durum aynıdır, yalnız $i$'deki değerden $i-1$'deki değer çıkarılır.

### 1.1 Kombinasyonla genel formül

$k$'ıncı derece ileri fark, iç içe hesap yapmadan doğrudan kombinasyonlarla yazılabilir. Terimlerin önüne sırayla $+$ ve $-$ gelir:

$$\Delta^k f_0 = \sum_{i=0}^{k} (-1)^i \binom{k}{i} f_{k-i}$$

Hoca bunu $k = 6$ için açtı:

$$\Delta^6 f_0 = \binom{6}{0} f_6 - \binom{6}{1} f_5 + \binom{6}{2} f_4 - \binom{6}{3} f_3 + \binom{6}{4} f_2 - \binom{6}{5} f_1 + \binom{6}{6} f_0$$

Katsayılar simetriktir: $\binom{6}{0} = 1$, $\binom{6}{1} = 6$, $\binom{6}{2} = \frac{6 \cdot 5}{2 \cdot 1} = 15$, $\binom{6}{3} = \frac{6 \cdot 5 \cdot 4}{3 \cdot 2 \cdot 1} = 20$, sonra $15, 6, 1$. Yani $\Delta^6 f_0 = f_6 - 6f_5 + 15f_4 - 20f_3 + 15f_2 - 6f_1 + f_0$.

### 1.2 Sonlu fark tablosu

$x$ girdileri ve karşılık gelen $y$ değerleri varsa birinci, ikinci, üçüncü derece farklar sütun sütun hesaplanır. Bu farklar bir yerde sabitlenir ve sonra sıfıra gider. Tablonun her sütununun ilk elemanı ($\Delta f_0$, $\Delta^2 f_0$, ...) enterpolasyonda özel önem taşır; bunun nedeni Gregory-Newton bölümünde görülecektir.

## 2. Enterpolasyon Nedir?

### 2.1 En yakın fonksiyon fikri

Enterpolasyon, girdilerden ve çıktılardan geçen ya da onlara en yakın geçen bir doğru veya eğri, yani bir fonksiyon üretme işidir. Slaytta enlem-boylam verisi üzerine çizilmiş doğrusal, logaritmik, üstel, polinom ve ortogonal polinom uyumları gösterildi (ekrandan, 00:15:00). Fonksiyon doğru olmak zorunda değildir: $2^x$, $2{,}3^x$, $2{,}3^{1{,}2x}$ gibi üstel, $2x^2 + 3x + 5$ gibi polinom ya da $\log_{10} x^2$ gibi logaritmik olabilir (ekrandan, 00:20:00).

Hoca, altı noktalı bir grafikte bütün noktalardan geçen tek bir doğru çizilip çizilemeyeceğini sordu.

**Soru:** Bütün noktaların üzerinden geçen bir doğru çizmek mümkün mü? **Cevap:** Hayır. Bir doğru iki noktayla belirlenir; diğer noktaların da aynı doğrultuda olması gerekir. Zaten bütün noktalardan geçen bir doğru aramak mantıklı da değildir.

Bunun yerine belki hiçbir noktadan geçmeyen ama hepsine en yakın olan bir doğru çizilir. Her noktada doğrunun tahmin ettiği değerle ölçülen değer arasındaki fark $\varepsilon_1, \ldots, \varepsilon_6$ olsun. Hedef (ekrandan, 00:20:00):

$$\sum_{i=1}^{6} |\varepsilon_i| \approx 0 \qquad \text{ya da} \qquad \sum_{i=1}^{6} \varepsilon_i^2 \approx 0$$

Mutlak değer ya da kare alınmasının sebebi, beklenenden yüksek ve düşük sapmaların birbirini götürmesini önlemektir. Böylece toplam hiçbir zaman negatif olmaz ve doğru, bu toplamı en küçük yapacak şekilde seçilir. Doğru $y = ax + b$ ise en uygun $a$ ve $b$ aranır.

### 2.2 İki nokta seçerek doğru bulma

Hoca en uygun $a$, $b$'nin nasıl seçilebileceğini sordu ve bir yol gösterdi: noktalardan herhangi ikisi seçilir. Örneğin $(2, 6)$ ve $(6, 18)$:

$$6 = 2a + b, \qquad 18 = 6a + b \;\Rightarrow\; a = 3,\; b = 0,\quad y = 3x$$

Hata çok yüksekse başka iki nokta denenir. Altı noktadan iki nokta seçmenin $\binom{6}{2} = 15$ yolu vardır (sıra önemli olmadığı için permütasyon değil kombinasyon). Yani 15 farklı doğru denemek gerekir ve bu zahmetlidir. Veri doğrusal görünmüyorsa (ör. $1{,}3^x$ ya da $x^2$ gibi bir eğri) parabol $ax^2 + bx + c$ uydurulabilir, ama bu kez $\binom{6}{3}$ seçim gerekir. Bu yüzden daha sistematik yöntemlere ihtiyaç vardır.

### 2.3 Tanım

Basit olarak enterpolasyon, tablo hâlinde değerleri verilen bir değişkenin tabloda olmayan bir değerini bulmaktır. Genel anlamda enterpolasyon, bilinmeyen bir $f(x)$ fonksiyonunun $x_0, x_1, \ldots, x_n$ gibi ayrık noktalarda verilen $f_0, f_1, \ldots, f_n$ değerlerini kullanarak bu fonksiyonu daha basit ve bilinen bir $F(x)$ fonksiyonuyla ifade etmektir. Bulunan $F(x)$'e enterpolasyon fonksiyonu denir. Bu fonksiyon polinom, üslü bir ifade, trigonometrik fonksiyon ya da özel bir fonksiyon olabilir. Genelde polinomlar kullanılır; periyodik değerlerde trigonometrik fonksiyonlar tercih edilir (ekrandan, 00:25:00).

Veri ayrıktır; süreklilik yoktur. Girdiler birer birer ya da 0,1'er artabilir. Enterpolasyonun doğası, iki bilinen nokta arasını doldurmaktır: 3'teki ve 5'teki değer biliniyorsa 3,4'e ya da 4,87'ye karşılık gelen değer tahmin edilir (ekrandan, 00:30:00).

### 2.4 Günlük hayattan örnekler

- **Ses:** Konuşma sürekli (analog) bir dalgadır. Bilgisayarın ses donanımı onu ayrık örneklere çevirir (analog-dijital dönüşüm, ADC) ve sayısal dizi olarak iletir. Karşı tarafta dijital-analog dönüşüm (DAC) yapılırken iki örnek arası enterpolasyonla doldurulur ve sinyal yeniden sürekli hâle getirilir (ekrandan, 00:30:00).
- **Görüntü:** Bir fotoğrafa düzenleyicide yakınlaşıldığında piksel sayısı değişmez; aradaki görüntü enterpolasyonla üretilir. Bir görüntüyü iki katına yeniden boyutlandırmak da arka planda bir enterpolasyon fonksiyonuyla yapılır.
- Veri artırma ve tahmin amaçlı uygulamalar.

### 2.5 Fonksiyon türleri ve teoremler

$F(x)$, birinci dereceden $n$'inci dereceye kadar bir polinom ($ax + b$, $ax^2 + b$, ...), $A^{bx}$ gibi üstel bir ifade ya da trigonometrik bir fonksiyon olabilir. Trigonometride doğal fonksiyon kosinüstür (ekrandan, 00:30:00):

$$A \cos(2\pi f t + \varphi)$$

Burada $A$ genliktir, yani dalganın ulaşacağı en tepe noktadır. Dalganın bir tam salınımı periyottur ($T$); periyodun tersi frekansı verir ($f = 1/T$). $\varphi$ fazdır: $t = 0$ anında dalganın nereden başladığını gösterir. $t$ zaman eksenidir. Veri dağılımı kosinüse uygunsa böyle bir kosinüs ya da sinüs bulunmalıdır. Parçalı fonksiyonlar ya da bunların kombinasyonları da kullanılabilir.

Enterpolasyon fonksiyonu seçilirken iki teorem kullanılır:

- $f(x)$ $[a, b]$ aralığında sürekliyse (sağdan ve soldan limitler eşit, kopukluk yok) enterpolasyon fonksiyonu olarak polinom kullanılabilir.
- Periyodik verilerde aralıktaki veri sinüsler ve kosinüsler cinsinden yazılır.

Polinom ve sinüzoidal dışında üstel modeller de vardır, ama hoca bunların daha genel bir hâl olduğu için regresyon konusunda anlatılacağını söyledi.

## 3. Doğrusal Enterpolasyon ve Spline

### 3.1 İki noktadan doğru denklemi

En az iki nokta, $(x_1, f(x_1))$ ve $(x_2, f(x_2))$, verildiğinde bunlardan bir doğru denklemi çıkarılır. Doğru $y = mx + n$ biçimindedir. Eğim $y$'ler farkının $x$'ler farkına oranıdır:

$$m = \frac{f(x_2) - f(x_1)}{x_2 - x_1}$$

Sonra noktalardan biri denklemde yerine konarak $n = y - mx$ bulunur.

Örnek: $(2, 8)$ ve $(3, 11)$ (hoca "üç katının iki fazlası", yani $3x + 2$ bulunmasını hedefledi). $m = \frac{11 - 8}{3 - 2} = 3$. $y = 3x + n$'de $(2, 8)$ konursa $8 = 3 \cdot 2 + n$, $n = 2$. Sonuç $y = 3x + 2$. Bu bir doğrusal enterpolasyondur.

### 3.2 Tablodan doğrusal enterpolasyon örneği

Slayttaki tablo (ekrandan, 00:35:00):

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $3$ | $4$ | $6$ |
|---|---|---|---|---|---|---|---|
| $f(x)$ | $-0{,}909297$ | $-0{,}841471$ | $0$ | $0{,}841471$ | $0{,}141120$ | $-0{,}756802$ | $-0{,}279415$ |

a) $f(2)$'yi $x = 1$ ve $x = 3$ ile bulmak (ekrandan, 00:40:00):

$$\frac{f(3) - f(1)}{3 - 1} = \frac{f(2) - f(1)}{2 - 1} \;\Rightarrow\; \frac{0{,}141120 - 0{,}841471}{2} = \frac{f(2) - 0{,}841471}{1}$$

$$f(2) = 0{,}841471 - 0{,}3501755 = 0{,}4912955$$

Hoca sonucun makul olduğunu söyledi: 1'deki değer 0,84, 3'teki 0,14'tür; 0,49 bunların arasındadır.

b) $f(2)$'yi $x = -2$ ve $x = 6$ ile bulmak: $\frac{f(6) - f(-2)}{6 - (-2)} = \frac{f(2) - f(6)}{2 - 6}$. Hoca bu hesabı derste tamamlamadı (çözümü Örnek Sorular bölümündedir). Burada aradaki noktaların hiçbiri hesaba katılmaz.

İki yolun ortak sorunu, verinin genel durumuna bakarak tahmin yapmamalarıdır. Veri $-1$'den $0$'a, $0$'dan $1$'e değişiyor, ama yalnız iki uç noktaya bakılarak bütün veri hakkında yorum yapılıyor.

### 3.3 Spline (şerit) enterpolasyonu

Hangi iki noktanın seçileceği bilinmiyorsa, ardışık her iki nokta arasında ayrı bir doğru kurulabilir: $-2$'den $-1$'e bir doğru, $-1$'den $0$'a bir doğru, vb. Böylece yedi noktalı bir tabloda parça parça doğrulardan oluşan bir parçalı fonksiyon elde edilir. "Spline" şerit demektir.

**Soru:** Rastgele iki nokta seçmek mi (a ve b yolları), yoksa ardışık noktalarla parçalı enterpolasyon mu daha iyi sonuç verir? **Cevap:** Parçalı (spline) yol daha hassastır. $1$ ve $3$'e bakarak $-2$ ile $6$ arasındaki verinin geneli hakkında yorum yapılamaz, çünkü 1'den önce ve 3'ten sonra da veriler vardır. $-2$'den $-1$'e nasıl bir değişim olduğu, o iki nokta arasındaki doğrudan çok daha iyi tahmin edilir.

Doğrusal enterpolasyon özünde iki noktası bilinen doğrunun denklemini bulmaktır: $F(x) = ax + b$. $a$ ve $b$ iki noktadan kolayca bulunur, ama hangi iki noktanın kullanılacağının kuralı yoktur ve gelişigüzel seçim doğru değildir.

## 4. Eğrisel (Polinom) Enterpolasyon

Doğrusal enterpolasyon eğrisel hâle genellenir: $ax^2 + bx + c$ ya da $ax^3 + bx^2 + cx + d$ gibi polinomlar üretilir. Dört bilinmeyenli kübik polinom için dört veri gerekir. Dörtten fazla, örneğin 1000 veri varsa, hangi dördünün seçileceği yine sorundur.

### 4.1 Birinci yol: denklem sistemi

En az üç veri varsa üçü $x_0, x_1, x_2$ olarak seçilir ve $ax^2 + bx + c$'de yerine konur. Üç bilinmeyenli doğrusal denklem takımı çözülerek $a, b, c$ bulunur.

### 4.2 İkinci yol: Newton biçimi

Hocanın "daha hoş" dediği yol, polinomu şu biçimde yazmaktır:

$$F(x) = b_0 + b_1 (x - x_0) + b_2 (x - x_0)(x - x_1)$$

$b_0$ sabit terim, $b_1$ $x$'li terimin, $b_2$ $x^2$'li terimin katsayısıdır. Katsayılar sırayla bulunur:

- $x = x_0$ konursa diğer terimler sıfırlanır: $b_0 = f(x_0)$.
- $x = x_1$ konursa üçüncü terim sıfırlanır: $f(x_1) = b_0 + b_1(x_1 - x_0)$, yani $b_1 = \dfrac{f(x_1) - f(x_0)}{x_1 - x_0}$.
- $x = x_2$ konur, bilinen $b_0$ ve $b_1$ karşıya atılır ve $b_2$ yalnız bırakılır.

Denklem sistemi çözmeye gerek kalmaz; yalnız veriyi bu biçimde yazmak gerekir.

### 4.3 Örnek

$(1, -2)$, $(2, -1)$, $(3, 4)$ noktaları veriliyor. Eğrisel enterpolasyonla $x = 2{,}5$'e karşılık gelen $y$ bulunacak (ekrandan, 00:45:00). Noktalar $x$'e göre sıralanır: $x_0 = 1$, $x_1 = 2$, $x_2 = 3$. Hoca verilerde süreklilik olduğundan emin olduğumuzu varsaydı.

- $b_0 = f(x_0) = -2$.
- $-1 = -2 + b_1(2 - 1)$ → $b_1 = 1$.
- $4 = -2 + 1 \cdot (3 - 1) + b_2 (3 - 1)(3 - 2) = 0 + 2b_2$ → $b_2 = 2$.

$$F(x) = -2 + (x - 1) + 2(x - 1)(x - 2) = 2x^2 - 5x + 1$$

$$F(2{,}5) = -2 + 1{,}5 + 2 \cdot 1{,}5 \cdot 0{,}5 = -2 + 1{,}5 + 1{,}5 = 1$$

Hoca açık hâlde $x^2$'nin katsayısının yine 2 olduğunu, $x$'li terimin katsayısının parantezlerin dağıtılmasından geldiğini belirtti.

İki veriyle ikinci dereceden bir polinom bulunamaz; üç veri gerekir. İki-üç veri gibi basit durumlarda bu yöntem mantıklıdır. Ama bir milyon satırlık veride hangi iki ya da üç noktanın seçileceği belli değildir. Genel kural: iki nokta birinci derece, üç nokta ikinci derece, dört nokta üçüncü derece polinom verir. 1000 nokta için $x^{999}$'lu bir polinom ve 1000 bilinmeyenli bir denklem sistemi gerekir; bu uygulanabilir değildir.

## 5. Gregory-Newton Enterpolasyonu

### 5.1 Formül

Gregory-Newton enterpolasyonu sorunu farklı ele alır (ekrandan, 00:50:00):

$$F(x) = f_0 + \sum_{i=1}^{n} \binom{k}{i} \Delta^i f_0$$

Açık hâli:

$$F(x) = f_0 + \binom{k}{1} \Delta f_0 + \binom{k}{2} \Delta^2 f_0 + \cdots + \binom{k}{n} \Delta^n f_0$$

$k$ enterpolasyon değişkenidir:

$$k = \frac{x_i - x_0}{h}, \qquad \binom{k}{i} = \frac{k(k-1)(k-2)\cdots(k-i+1)}{i!}$$

Hoca $k$'yı bir aralıktaki terim sayısını bulmaya benzetti: son terimden ilk terim çıkarılıp artış miktarına bölünür. $\Delta^i f_0$'lar sonlu fark tablosunun her sütunundaki ilk değerlerdir. Farklar bir yerde sıfıra gittiği için (bin veri olsa bile belki altıncı, yedinci ya da onuncu derecede) seri orada biter ve enterpolasyon fonksiyonu hızlıca elde edilir.

### 5.2 $h$'li genel biçim

$k$ yerine $\frac{x - x_0}{h}$ konup kombinasyonlar açılınca her terimin paydasına $h$'nin bir kuvveti gelir. $k - 1 = \frac{x - x_0 - h}{h} = \frac{x - x_1}{h}$ olduğu için çarpanlar $(x - x_0)$, $(x - x_1)$, $(x - x_2)$, ... diye sıralanır:

$$F(x) = f_0 + \frac{x - x_0}{h} \frac{\Delta f_0}{1!} + \frac{(x - x_0)(x - x_1)}{h^2} \frac{\Delta^2 f_0}{2!} + \frac{(x - x_0)(x - x_1)(x - x_2)}{h^3} \frac{\Delta^3 f_0}{3!} + \cdots$$

(İlk iki terim ekrandan, 01:20:00; devamı hocanın anlatımıyla.) Özel durumda $x_0 = 0$ ve $h = 1$ ise ($x = 0, 1, 2, 3, \ldots$):

$$F(x) = f_0 + x \frac{\Delta f_0}{1!} + x(x-1) \frac{\Delta^2 f_0}{2!} + x(x-1)(x-2) \frac{\Delta^3 f_0}{3!} + \cdots$$

Hoca özel hâli tavsiye etmedi, çünkü veri her zaman sıfırdan başlamaz (5'ten başlayıp dörder dörder azalabilir). $h$'li genel biçim her artış için kullanılabilir.

> **Hocanın vurgusu:** Ezberlenecek asıl formül, $h \ne 1$ ve $x_0 \ne 0$ olan genel Gregory-Newton formülüdür. Yalnız $h$ sabit olmalıdır.

### 5.3 Örnek: $x_0 = 0$, $h = 1$

Tablo ve sonlu farklar (ekrandan, 00:55:00 ve 01:00:00):

| $x$ | $f(x)$ | $\Delta f$ | $\Delta^2 f$ | $\Delta^3 f$ |
|---|---|---|---|---|
| 0 | $-4$ | 2 | 14 | 18 |
| 1 | $-2$ | 16 | 32 | 18 |
| 2 | 14 | 48 | 50 | 18 |
| 3 | 62 | 98 | 68 | 18 |
| 4 | 160 | 166 | 86 | |
| 5 | 326 | 252 | | |
| 6 | 578 | | | |

Birinci farklar: $-2 - (-4) = 2$, $14 - (-2) = 16$, $62 - 14 = 48$, ... (hep bölü 1, çünkü $x$ birer artıyor). Tablo sıfır görülene kadar genişletilir; dördüncü farklar sıfırdır, bu yüzden formüle daha fazla terim girmez.

$$F(x) = -4 + \frac{x}{1 \cdot 1!} \cdot 2 + \frac{x(x-1)}{1 \cdot 2!} \cdot 14 + \frac{x(x-1)(x-2)}{1 \cdot 3!} \cdot 18$$

Burada $(x - x_0) = (x - 0) = x$, $(x - x_1) = x - 1$, $(x - x_2) = x - 2$; $h$'nin kuvvetleri hep 1'dir, sonlu farkların altına $1!$, $2!$, $3!$ gelir. Düzenlenince (ekrandan, 01:00:00):

$$F(x) = -4 + 2x + 7x(x-1) + 3x(x-1)(x-2) = 3x^3 - 2x^2 + x - 4$$

Üçüncü dereceden farka kadar açıldığı için polinom üçüncü derecedendir.

$$F(4) = 3 \cdot 4^3 - 2 \cdot 4^2 + 4 - 4 = 192 - 32 = 160$$

Bu tablodaki değerle aynıdır. Hoca, amacın $F(4)$'ü teyit etmek değil $F(3{,}5)$ ya da $F(4{,}5)$ gibi ara değerleri bulmak olduğunu söyledi.

Aradan sonra hoca bu yöntemin doğrusal denklem takımı çözmeden ve nokta seçimi yapmadan, verinin tamamını hesaba katarak bir çözüm ürettiğini vurguladı. Daha fazla veri olsaydı farklar daha uzun sürebilirdi, ama bir yerde sıfıra ulaşacaktı.

### 5.4 Örnek: $x_0 = 2$, $h = 2$

Tablo (ekrandan, 01:20:00):

| $x$ | $f(x)$ | $\Delta f$ | $\Delta^2 f$ |
|---|---|---|---|
| 2 | 10 | 40 | 32 |
| 4 | 50 | 72 | 32 |
| 6 | 122 | 104 | 32 |
| 8 | 226 | 136 | |
| 10 | 362 | | |

Üçüncü farklar sıfırdır. $x_0 = 2 \ne 0$, $h = 2 \ne 1$ olduğu için genel formül kullanılır:

$$F(x) = 10 + \frac{x - 2}{2} \cdot 40 + \frac{(x - 2)(x - 4)}{2^2} \cdot \frac{32}{2!}$$

Ekranda $\frac{40}{2} = 20$ ve $\frac{32}{2!} = 16$, $\frac{16}{4} = 4$ sadeleştirmeleri yapıldı:

$$F(x) = 10 + 20(x - 2) + 4(x - 2)(x - 4) = 4x^2 - 4x + 2$$

(Son açılım ara adım eklendi; python ile doğrulandı: $F(2) = 10$, $F(4) = 50$, $F(10) = 362$.)

Tablo devam etseydi ve örneğin bir değer farklı olup üçüncü fark sıfırdan farklı çıksaydı, bir terim daha eklenirdi: $\frac{(x - x_0)(x - x_1)(x - x_2)}{h^3} \frac{\Delta^3 f_0}{3!}$.

Hoca $F(8)$'in tabloda zaten olduğunu, işin doğası gereği $F(7)$ ya da $F(7{,}5)$ gibi ara değerlerin tahmin edildiğini söyledi. $x_0$ 5'ten başlayıp $h$ 25'er artsa bile formül çalışır; şart $h$'nin sabit olmasıdır.

## 6. Değişken Dönüşümlü Gregory-Newton Enterpolasyonu

### 6.1 Fikir

$x$'lerin artışı sabit değil ama belli bir düzene göre gidiyorsa (ör. artışlar 1, 3, 5, 7) Gregory-Newton formülü doğrudan kullanılamaz. $x$ ile $f(x)$ arasında bir ilişki vardır, ama $x$'in kendi içindeki değişimi başka bir şeydir. Bu durumda araya geçici bir $z$ değişkeni konur:

1. $z$ bilinçli olarak $0, 1, 2, \ldots$ diye seçilir (en kolay formül $x_0 = 0$, $h = 1$ hâli olduğu için).
2. $x$ ile $z$ arasındaki bağıntı $x(z)$, $x$'in sonlu fark tablosundan Gregory-Newton ile bulunur.
3. $z$ ile $f$ arasındaki bağıntı $f(z)$ yine Gregory-Newton ile bulunur.
4. $z$, $x$ cinsinden yazılıp $f(z)$'de yerine konur.

### 6.2 Örnek: artışlar 1, 3, 5, 7

<!-- BELİRSİZ: bu örneğin tablosu hazır karelerde yok. Aşağıdaki x ve f değerleri altyazıda söylenen farklardan (x için 1, 3, 5, 7; f için -1, 9, 55, 161, 351; 10, 46, 106; 36; 24) geriye kuruldu ve python ile tutarlı bulundu. -->

$z$ ile $x$ tablosu: $z = 0, 1, 2, 3, 4$ için $x = -1, 0, 3, 8, 15$. $x$'in birinci farkları $1, 3, 5, 7$, ikinci farkları $2, 2, 2$'dir.

$$x = x_0 + z \frac{\Delta x_0}{1!} + z(z-1) \frac{\Delta^2 x_0}{2!} = -1 + z + z(z-1) \cdot \frac{2}{2} = z^2 - 1$$

$f$ tablosu: $f = 2, 1, 10, 65, 226, 577$. Farklar: $\Delta f$: $-1, 9, 55, 161, 351$; $\Delta^2 f$: $10, 46, 106, 190$; $\Delta^3 f$: $36, 60, 84$; $\Delta^4 f$: $24, 24$ (dördüncü dereceye kadar gider). $z$ birer arttığı için:

$$f(z) = 2 + z(-1) + \frac{z(z-1)}{2} \cdot 10 + \frac{z(z-1)(z-2)}{6} \cdot 36 + \frac{z(z-1)(z-2)(z-3)}{24} \cdot 24 = z^4 - 2z^2 + 2$$

$z = \pm\sqrt{x + 1}$ konunca $z^4 = (x + 1)^2$, $z^2 = x + 1$ olur:

$$f(x) = (x + 1)^2 - 2(x + 1) + 2 = x^2 + 1$$

Hoca $(x+1)$'in kuvvetinin her zaman pozitif çıkacağını, bu yüzden $\pm$ işaretinin sorun olmadığını belirtti.

### 6.3 Örnek: adım sabit ama $z$ ile çözüm

Bu örnekte artış sabittir (ikişer); hoca aynı problemi bir de $z$ ile çözdü (ekrandan, 01:25:00):

| $x$ | $z$ | $f(x)$ | $\Delta f$ | $\Delta^2 f$ |
|---|---|---|---|---|
| 2 | 0 | 3 | 4 | 8 |
| 4 | 1 | 7 | 12 | 8 |
| 6 | 2 | 19 | 20 | 8 |
| 8 | 3 | 39 | 28 | |
| 10 | 4 | 67 | | |

$x$ ile $z$: farklar $2, 2, 2$, sonra 0. $x = x_0 + z \Delta x_0 = 2 + 2z$, yani $z = \dfrac{x - 2}{2}$.

$f$ ile $z$: $f(z) = 3 + z \cdot 4 + \dfrac{z(z-1)}{2!} \cdot 8 = 4z^2 + 3$.

$z$ yerine konunca:

$$f(x) = 4\left(\frac{x - 2}{2}\right)^2 + 3 = (x - 2)^2 + 3 = x^2 - 4x + 7$$

Burada $h$ sabit olduğu için genel Gregory-Newton formülü de doğrudan aynı sonucu verir. $z$ kullanmak, artış sabit olmadığında zorunludur.

## 7. Lagrange Enterpolasyonu

### 7.1 Formül

Lagrange enterpolasyonu, değişken dönüşümü olsun olmasın, aralıklar eşit olsun olmasın kullanılabilen pratik bir yöntemdir. Bir $f(x)$ fonksiyonunun $x_0, x_1, \ldots, x_n$ ayrık noktalarındaki $y_0, y_1, \ldots, y_n$ değerleri biliniyorsa (bu noktaların aralıkları eşit olsun ya da olmasın) ve enterpolasyon fonksiyonuna $g(x)$ dersek (ekrandan, 01:30:00):

$$g(x) = \sum_{i=0}^{n} L_i(x)\, y_i, \qquad L_i(x) = \prod_{\substack{j=0 \\ j \ne i}}^{n} \frac{x - x_j}{x_i - x_j}$$

Toplam sıfırdan başlar, çünkü veriler sıfırıncı, birinci, ikinci diye numaralanır. Toplamın içinde bir çarpım vardır. $j \ne i$ şartı gereklidir: $j = i$ olsaydı paydada $x_i - x_i = 0$ çıkar ve ifade tanımsız olurdu.

Örneğin dört noktalı bir veri için $L_3(x)$ (ekrandan, 01:30:00):

$$L_3(x) = \frac{x - x_0}{x_3 - x_0} \cdot \frac{x - x_1}{x_3 - x_1} \cdot \frac{x - x_2}{x_3 - x_2}$$

Payda $x$'e bağlı çarpanlar, paydada hep $x_3$'ten çıkarılan sabit sayılar vardır; $x_3 - x_3$ hiç görünmez. $L_3$ daha sonra $y_3$ ile çarpılır. Beş nokta varsa $L_0, \ldots, L_4$ ayrı ayrı yazılır. Hoca bu yöntemin değişken dönüşümlü Gregory-Newton verilerini bile daha hızlı çözdüğünü söyledi.

### 7.2 Örnek: üç nokta

<!-- BELİRSİZ: bu örneğin tablosu hazır karelerde yok. Noktalar altyazıdaki x1 = 1, x2 = 3, katsayılar (-5, 25) ve sonuçtan geriye kuruldu; python ile tutarlı. -->

Noktalar: $(0, -5)$, $(1, 1)$, $(3, 25)$. $g(x) = L_0(x) \cdot (-5) + L_1(x) \cdot 1 + L_2(x) \cdot 25$.

$$L_0(x) = \frac{(x - x_1)(x - x_2)}{(x_0 - x_1)(x_0 - x_2)} = \frac{(x - 1)(x - 3)}{(0 - 1)(0 - 3)} = \frac{1}{3}(x - 1)(x - 3)$$

$$L_1(x) = \frac{(x - x_0)(x - x_2)}{(x_1 - x_0)(x_1 - x_2)} = \frac{x(x - 3)}{(1)(-2)} = -\frac{1}{2}x(x - 3)$$

$$L_2(x) = \frac{(x - x_0)(x - x_1)}{(x_2 - x_0)(x_2 - x_1)} = \frac{x(x - 1)}{(3)(2)} = \frac{1}{6}x(x - 1)$$

> **Ders sonrası not:** Hoca $L_1$'in katsayısını sesli olarak "1 bölü 2" diye okudu; paydadaki $(1 - 3) = -2$ yüzünden doğrusu $-\frac{1}{2}$'dir. Sonuç polinomu bu işaretle tutarlıdır.

$$g(x) = -\frac{5}{3}(x - 1)(x - 3) - \frac{1}{2}x(x - 3) + \frac{25}{6}x(x - 1) = 2x^2 + 4x - 5$$

$g(1) = 1$ tablodaki değerdir. $g(2) = 8 + 8 - 5 = 11$ ise tabloda olmayan bir noktanın tahminidir. Hoca bunun doğru ya da yanlış olduğunu söylemenin mümkün olmadığını, yalnız bir tahmin olduğunu vurguladı.

### 7.3 Örnek: dört nokta

Tablo (ekrandan, 01:35:00): $i = 0, 1, 2, 3$ için $x = 3, 7, 15, 22$ ve $y = 1, -8, -22, -9$; $n = 3$.

$$L_0(x) = \frac{x - x_1}{x_0 - x_1} \cdot \frac{x - x_2}{x_0 - x_2} \cdot \frac{x - x_3}{x_0 - x_3} = -\frac{1}{912}(x - 7)(x - 15)(x - 22)$$

$$L_1(x) = \frac{1}{480}(x - 3)(x - 15)(x - 22)$$

$$L_2(x) = -\frac{1}{672}(x - 3)(x - 7)(x - 22)$$

$$L_3(x) = \frac{1}{1995}(x - 3)(x - 7)(x - 15)$$

Paydalar: $(3-7)(3-15)(3-22) = -912$, $(7-3)(7-15)(7-22) = 480$, $(15-3)(15-7)(15-22) = -672$, $(22-3)(22-7)(22-15) = 1995$ (python ile doğrulandı). Sonra $g(x) = 1 \cdot L_0 - 8 L_1 - 22 L_2 - 9 L_3$ yazılır. Hoca uzun açılımı ekranda gösterdi ve bir ara değeri bulmak için $x$'in yerine konmasının yeterli olduğunu söyledi.

<!-- BELİRSİZ: g(x)'in açılmış hâli karede yok. Python ile açılım: g(x) = (167/15960)x^3 - (117/532)x^2 - (737/840)x + 405/76. -->

### 7.4 Lagrange ile Gregory-Newton karşılaştırması

Lagrange kolay ve sistematik bir algoritmadır, ama dezavantajları vardır:

- Her $L_i$ açıldığında yüksek dereceli bir polinom çıkar (dört noktada her biri $x^3$'lü). Çok veride derece çok yükselir; 40 veride $x^{39}$'lu terimler çıkabilir. Gregory-Newton'da ise farklar sıfırlandığında seri kısa kalır.
- Her nokta diğer bütün noktalarla farkına bakılarak hesaplanır ($x_1 - x_0$, $x_1 - x_2$, $x_1 - x_3$, sonra $x_2$ için aynısı). Hoca bunu $n^2$ karmaşıklığında bir yöntem olarak niteledi: küçük verilerde kolay, büyük verilerde olumsuz.

## 8. Sınav Sorularının Çözümü

Dersin son bölümünde hoca sınav sorularının çözüm yöntemlerini hızlıca gösterdi ve sık yapılan hataları anlattı. Soruların metni ve çözümleri Örnek Sorular bölümündedir. Hocanın yöntemle ilgili uyarıları:

- Soruda Newton-Raphson isteniyorsa ikiye bölme (bisection) ya da sabit nokta iterasyonuyla çözmek yanlış yöntemdir.
- Optimizasyon sorusunda Newton-Raphson, fonksiyonun kendisine değil türevine uygulanır; bu yüzden ikinci türev de gerekir.
- Gauss-Seidel'den önce sistem köşegen baskın hâle getirilmelidir. Her adımda en güncel değer kullanılmalıdır; bütün değişkenleri bir önceki adımın değerleriyle hesaplamak başka bir yöntemdir (Jacobi).
- Eğrisel bir fonksiyonda yamuk yöntemi Simpson 1/3'e göre daha fazla hata verir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:16:45): Altı noktalı bir dağılımda bütün noktalardan geçen bir doğru çizilebilir mi?

> **Çözüm:** Hayır. Bir doğru iki noktayla belirlenir ve diğer noktaların aynı doğrultuda olması gerekir. Bunun yerine $\sum |\varepsilon_i|$ ya da $\sum \varepsilon_i^2$'yi en küçük yapan doğru aranır.

**Soru 2** (derste sözlü, 00:19:41): Altı noktadan herhangi ikisini seçerek $y = ax + b$ doğrusu kurulacaksa kaç farklı doğru elde edilebilir?

> **Çözüm:** $\binom{6}{2} = 15$. Sıra önemli olmadığı için kombinasyon kullanılır.

**Soru 3** (ekrandan, 00:35:00): Tabloda $x = -2, -1, 0, 1, 3, 4, 6$ için $f(x) = -0{,}909297;\ -0{,}841471;\ 0;\ 0{,}841471;\ 0{,}141120;\ -0{,}756802;\ -0{,}279415$ verilmiştir. a) $f(2)$'yi $x = 1$ ve $x = 3$ kullanarak doğrusal enterpolasyonla bulunuz. b) $f(2)$'yi $x = -2$ ve $x = 6$ kullanarak doğrusal enterpolasyonla bulunuz.

> **Çözüm (a, derste verildi, ekrandan 00:40:00):** $f(2) = 0{,}841471 + \frac{0{,}141120 - 0{,}841471}{2} \cdot 1 = 0{,}4912955$.

> **Çözüm (b, derste verilmedi):** $f(2) = f(6) + \frac{f(6) - f(-2)}{6 - (-2)}(2 - 6) = -0{,}279415 - \frac{0{,}629882}{8} \cdot 4 = -0{,}594356$ (python ile hesaplandı). İki sonucun bu kadar farklı çıkması, uzak iki noktayla yapılan doğrusal enterpolasyonun verinin genelini yansıtmadığını gösterir.

**Soru 4** (derste sözlü, 00:37:49): Rastgele iki nokta seçerek doğrusal enterpolasyon yapmak mı, ardışık noktalarla spline enterpolasyonu yapmak mı daha iyi sonuç verir?

> **Çözüm:** Spline daha hassastır; her aralıktaki değişim o aralığın iki ucuna bakılarak daha iyi tahmin edilir.

**Soru 5** (ekrandan, 00:45:00): $(1, -2)$, $(2, -1)$ ve $(3, 4)$ noktaları veriliyor. Bu noktalar kullanılarak eğrisel enterpolasyon metodu ile $x = 2{,}5$ değerine karşılık gelen $y$ değerini bulunuz.

> **Çözüm:** $b_0 = -2$, $b_1 = 1$, $b_2 = 2$; $F(x) = -2 + (x - 1) + 2(x - 1)(x - 2) = 2x^2 - 5x + 1$; $F(2{,}5) = 1$.

**Soru 6** (ekrandan, 00:55:00): $x = 0, 1, \ldots, 6$ için $f(x) = -4, -2, 14, 62, 160, 326, 578$ tablosundan Gregory-Newton enterpolasyon fonksiyonunu bulunuz.

> **Çözüm:** $\Delta f_0 = 2$, $\Delta^2 f_0 = 14$, $\Delta^3 f_0 = 18$, $\Delta^4 f = 0$. $F(x) = -4 + 2x + 7x(x-1) + 3x(x-1)(x-2) = 3x^3 - 2x^2 + x - 4$; $F(4) = 160$ (ekrandan, 01:00:00).

**Soru 7** (ekrandan, 01:20:00): $x = 2, 4, 6, 8, 10$ için $f(x) = 10, 50, 122, 226, 362$ tablosundan enterpolasyon fonksiyonunu bulunuz.

> **Çözüm:** $h = 2$, $\Delta f_0 = 40$, $\Delta^2 f_0 = 32$. $F(x) = 10 + 20(x - 2) + 4(x - 2)(x - 4) = 4x^2 - 4x + 2$. Ekranda $F(7)$ de yazıldı, ama değeri derste hesaplanmadı.

> **Çözüm (F(7), derste verilmedi):** $F(7) = 4 \cdot 49 - 28 + 2 = 170$ (python ile doğrulandı).

**Soru 8** (ekrandan, 01:25:00): $x = 2, 4, 6, 8, 10$ için $f(x) = 3, 7, 19, 39, 67$ tablosunu geçici değişken $z$ ile çözünüz.

> **Çözüm:** $x = 2 + 2z$, $f(z) = 4z^2 + 3$, $f(x) = x^2 - 4x + 7$.

**Soru 9** (ekrandan, 01:35:00): $x = 3, 7, 15, 22$ ve $y = 1, -8, -22, -9$ verileri için Lagrange enterpolasyon fonksiyonunu kurunuz.

> **Çözüm:** $L_0 = -\frac{1}{912}(x-7)(x-15)(x-22)$, $L_1 = \frac{1}{480}(x-3)(x-15)(x-22)$, $L_2 = -\frac{1}{672}(x-3)(x-7)(x-22)$, $L_3 = \frac{1}{1995}(x-3)(x-7)(x-15)$; $g(x) = L_0 - 8L_1 - 22L_2 - 9L_3$.

**Soru 10 — Sınav sorusu 1** (ekrandan, 01:40:00): Bir kutunun yüzey alanı $A(r) = 2\pi r^2 + \dfrac{1000}{r}$'dir. Bu kutunun yüzey alanını minimum yaparak malzeme tasarrufu sağlayacak olan $r$ değerini Newton-Raphson yöntemi ile bulunuz. Başlangıç değeri olarak $r = 0$, $\pi = 3{,}1415$ ve hata payını $0{,}001$ alarak hesaplayınız. Sonuçlarınızı 3 ondalık basamak alarak kullanınız.

> **Çözüm (derste verildi):** En küçük değer için $A'(r) = 0$ olmalıdır; kökü aranan fonksiyon $A'(r) = 4\pi r - \dfrac{1000}{r^2}$'dir (ekrandan, 01:40:00). Newton-Raphson $r_{n+1} = r_n - \dfrac{A'(r_n)}{A''(r_n)}$ olduğu için bir türev daha alınır: $A''(r) = 4\pi + \dfrac{2000}{r^3}$. $r_0 = 0$'da $A''$ sonsuza gittiği için çözüme ulaşılamaz; hoca çözümde $r_0 = 4$ alındığını, istenen başlangıç değerinin kabul edildiğini söyledi. Hocanın önerdiği gibi tablo yapılır ($\pi = 3{,}1415$ ile, python ile doğrulandı):

| $n$ | $r_n$ | $A'(r_n)$ | $A''(r_n)$ | $r_{n+1}$ |
|---|---|---|---|---|
| 0 | 4 | $-12{,}236$ | $43{,}816$ | $4{,}279$ |
| 1 | $4{,}279$ | $-0{,}836$ | $38{,}089$ | $4{,}301$ |
| 2 | $4{,}301$ | $-0{,}004$ | $37{,}700$ | $4{,}301$ |

> Üçüncü adımda değişim $0{,}001$'in altına düşer ve iterasyon durur: $r \approx 4{,}301$.

> **Ders sonrası not:** Hoca ikinci türevi sesli olarak "$4\pi$ eksi $2000/r^3$" diye okudu. $-1000 r^{-2}$'nin türevi $+2000 r^{-3}$'tür; derste söylenen $43{,}816$ değeri de artı işaretle elde edilir. Hocanın sesli okuduğu üçüncü iterasyon değerleri (yaklaşık 4,30115 ve 4,30125) python sonucundan (4,30120 ve 4,30131) son basamaklarda büyük olasılıkla Whisper ya da yuvarlama yüzünden farklıdır.

**Soru 11 — Sınav sorusu 2** (ekrandan, 01:45:00): Bir otonom aracın test sürüşü sırasında aracın zamana ($t$) bağlı konum ($s$) verileri sensörler aracılığıyla aşağıdaki tabloda kaydedilmiştir. Aracın anlık hızı, konumun zamana göre birinci türevidir: $v(t) = s'(t)$. Aracın $t = 1{,}2$ saniyedeki anlık hızını ileri farklar, geri farklar ve merkezi farklar formülü ile hesaplayınız.

| Zaman ($t$, saniye) | 1,0 | 1,2 | 1,4 |
|---|---|---|---|
| Konum ($s$, metre) | 5,2 | 8,4 | 12,8 |

> **Çözüm (derste verildi):** İleri fark: $\dfrac{12{,}8 - 8{,}4}{0{,}2} = 22$ m/s. Geri fark: $\dfrac{8{,}4 - 5{,}2}{0{,}2} = 16$ m/s. Merkezi fark: $\dfrac{12{,}8 - 5{,}2}{0{,}4} = 19$ m/s.

**Soru 12 — Sınav sorusu 3** (derste sözlü, 01:45:40): İki bilinmeyenli doğrusal olmayan bir denklem sistemine Newton yöntemiyle bir iterasyon uygulayınız. <!-- BELİRSİZ: soru metni ve denklemler karede okunmuyor; hoca yalnız kısmi türevleri ve ara sonuçları sesli okudu. -->

> **Çözüm (derste verildi):** Önce kısmi türevlerle Jacobi matrisi kurulur. Hocanın okuduğu kısmi türevler: $\partial f_1/\partial x = 2x + y$, $\partial f_1/\partial y = x$, $\partial f_2/\partial x = 3y^2$, $\partial f_2/\partial y = 1 + 6xy$. Başlangıç değerleri yerine konunca matris $\begin{bmatrix} 6{,}5 & 1{,}5 \\ 36{,}75 & 32{,}5 \end{bmatrix}$, sağ taraf $\begin{bmatrix} 2{,}5 \\ -1{,}625 \end{bmatrix}$ çıkar. $\Delta x$, $\Delta y$ iki bilinmeyenli bu sistemden bulunur ve $x$, $y$ bu kadar güncellenir; sonuç yaklaşık $x \approx 2{,}03$, $y \approx 2{,}84$ olur.

> **Ders sonrası not:** Altyazıda $\partial f_1/\partial x$ "2x artı 1" diye geçiyor; $\partial f_1/\partial y = x$ olduğuna göre $f_1$'de $xy$ terimi vardır, bu yüzden doğrusu büyük olasılıkla $2x + y$'dir. Okunan bütün sayılar büyük olasılıkla $f_1 = x^2 + xy - 10$, $f_2 = y + 3xy^2 - 57$ sistemine ve $x_0 = 1{,}5$, $y_0 = 3{,}5$ başlangıç değerlerine karşılık gelir (python ile: $f_1 = -2{,}5$, $f_2 = 1{,}625$; bir adım sonra $x = 2{,}0360$, $y = 2{,}8439$). Altyazıda ikinci sonuç "2.486" diye geçiyor; bu büyük olasılıkla 2,84'ün yanlış duyulmasıdır.

**Soru 13 — Sınav sorusu 4** (ekrandan, 01:50:00): Bir kırtasiyede kalem, silgi ve defter satılmaktadır. Birinci müşteri 3 kalem, 1 silgi ve 2 defter için 24 TL, ikinci müşteri 1 kalem, 2 silgi ve 3 defter için 26 TL, üçüncü müşteri 2 kalem, 3 silgi ve 1 defter için 19 TL ödemiştir. Kalem, silgi ve defterin birim fiyatlarını Gauss-Seidel yöntemiyle bulunuz. Başlangıç koşulları $x$ = kalem fiyatı, $y$ = silgi fiyatı, $z$ = defter fiyatı olmak üzere 0 alınız. Çözüme 3 adım yaklaşınız ve bu adımda elde ettiğiniz sonuçların relatif mutlak hatasını hesaplayınız. Not: Gerçek sonuçlar $x = 3$, $y = 2$, $z = 7$.

> **Çözüm (derste verildi):** Sistem: $3x + y + 2z = 24$, $x + 2y + 3z = 26$, $2x + 3y + z = 19$. Köşegen baskın yapmak için her satırın en büyük katsayısı köşegene getirilir: birinci denklemden $x$, üçüncü denklemden $y$, ikinci denklemden $z$ çekilir (ekrandan, 01:50:00):

$$x = \frac{24 - y - 2z}{3}, \qquad y = \frac{19 - 2x - z}{3}, \qquad z = \frac{26 - x - 2y}{3}$$

> Her adımda en güncel değer kullanılır (python ile doğrulandı):

| Adım | $x$ | $y$ | $z$ |
|---|---|---|---|
| 1 | 8 | 1 | 5,333 |
| 2 | 4,111 | 1,815 | 6,086 |
| 3 | 3,337 | 2,080 | 6,168 |

> Relatif mutlak hata $\dfrac{|\text{gerçek} - \text{yaklaşık}|}{|\text{gerçek}|}$: $x$ için $\frac{|3 - 3{,}337|}{3} \approx \%11{,}2$, $y$ için $\frac{|2 - 2{,}080|}{2} \approx \%4{,}0$, $z$ için $\frac{|7 - 6{,}168|}{7} \approx \%11{,}9$. Derste $x$ için yaklaşık %11,9 söylendi; hesap bu değeri $z$ için verir.

> **Ders sonrası not:** Soruda verilen "gerçek sonuçlar" ($3, 2, 7$) sistemi sağlamaz (örneğin $3 \cdot 3 + 2 + 2 \cdot 7 = 25 \ne 24$). Sistemin tam çözümü $x = 19/6 \approx 3{,}167$, $y = 13/6 \approx 2{,}167$, $z = 37/6 \approx 6{,}167$'dir (python ile doğrulandı); Gauss-Seidel iterasyonları da bu değere yakınsar.

**Soru 14 — Sınav sorusu 5** (ekrandan, 01:55:00): Bir baraj projesinde nehir yatağının kesit alanı belirlenecektir. Nehir yatağının genişliği 12 metredir. Derinlik ölçümleri nehrin bir kıyısından (0. metre) diğer kıyısına (12. metre) kadar 2 metre aralıklarla tablodaki gibi kaydedilmiştir. Nehir yatağının toplam kesit alanını ($A$) Simpson 1/3 yöntemi ile hesaplayınız. 1) Adım aralığını ($h$) ve toplam aralık sayısını ($n$) tablo kullanarak belirleyiniz. 2) Simpson 1/3 formülünü uygulayarak kesit alanını bulunuz. 3) Bu hesaplamayı sadece yamuk (trapez) yöntemi ile yapsaydınız, sonucun daha hassas mı yoksa daha az hassas mı olacağını teorik olarak tartışınız.

| Mesafe ($x$, m) | 0 | 2 | 4 | 6 | 8 | 10 | 12 |
|---|---|---|---|---|---|---|---|
| Derinlik ($f(x)$, m) | 0 | 1,8 | 2,5 | 3,2 | 2,8 | 1,5 | 0 |

> **Çözüm (derste verildi):** $h = 2$, $n = 6$. Simpson 1/3'te baştaki ve sondaki değer aynen yazılır, tek indisli ($f_1, f_3, f_5$) değerler 4 ile, çift indisli iç değerler ($f_2, f_4$) 2 ile çarpılır:

$$A = \frac{2}{3}\left[0 + 0 + 4(1{,}8 + 3{,}2 + 1{,}5) + 2(2{,}5 + 2{,}8)\right] = \frac{2}{3}(26 + 10{,}6) = 24{,}4\ \text{m}^2$$

> Yamuk yöntemi doğrusala yakın fonksiyonlarda iyi sonuç verir. Bu derinlik profili 0'dan başlayıp artan, sonra azalıp 12'de yeniden 0'a inen eğrisel bir profildir; bu yüzden yamuk yöntemi Simpson 1/3'e göre daha fazla hatalı, yani daha az hassas sonuç verir.

> **Ders sonrası not:** Hoca sözlü anlatımda 1,8, 3,2 ve 1,5'i "ikinin katları" diye andı; bunlar tek indisli ($1, 3, 5$) değerlerdir. Tahtadaki hesap doğrudur.

> **Çözüm (yamukla sayısal karşılaştırma, derste verilmedi):** $A_{\text{yamuk}} = \frac{2}{2}\left[0 + 0 + 2(1{,}8 + 2{,}5 + 3{,}2 + 2{,}8 + 1{,}5)\right] = 23{,}6\ \text{m}^2$ (python ile hesaplandı).

## Dersin Toparlaması

Bu derste enterpolasyon, ayrık noktalarda bilinen bir fonksiyonu daha basit bir $F(x)$ ile ifade edip ara değerleri tahmin etme işi olarak tanımlandı. En basit yol iki noktadan doğru geçirmektir (doğrusal enterpolasyon); hangi iki noktanın seçileceği belirsiz olduğu için ardışık noktalarla parçalı spline daha hassastır. Eğrisel enterpolasyonda Newton biçimi ($b_0 + b_1(x - x_0) + b_2(x - x_0)(x - x_1)$) katsayıları denklem sistemi çözmeden sırayla verir. Gregory-Newton enterpolasyonu sonlu fark tablosunun ilk satırını kullanarak, nokta seçimi yapmadan ve bütün veriyi hesaba katarak polinomu kurar; şartı sabit adımdır. Adım sabit değilse geçici bir $z$ değişkeniyle değişken dönüşümü yapılır. Lagrange enterpolasyonu eşit aralık gerektirmeyen sistematik bir yoldur, ama çok veride yüksek dereceli polinomlar ve $n^2$ mertebesinde hesap yükü getirir.

Dersin sonunda sınav soruları üzerinden önceki konular tekrar edildi: optimizasyonda Newton-Raphson'ın türeve uygulanması, ileri-geri-merkezi farkla sayısal türev, doğrusal olmayan sistemlerde Jacobi matrisiyle Newton adımı, köşegen baskınlık ve güncel değer kullanımıyla Gauss-Seidel, ve Simpson 1/3 ile sayısal integral. Hoca üstel modellerin regresyon konusunda ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
