# Ders 14 Genişletilmiş Notu: Regresyon Tekrarı, Trigonometrik ve Çoklu Regresyon, Dersin Genel Değerlendirmesi

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İnterpolasyon, Ekstrapolasyon ve Regresyon
- 2. Eğitim ve Test Verisi
- 3. Doğrusal Regresyonun Tekrarı
- 4. İkinci Dereceden (Parabol) Regresyon
- 5. Model Seçimi
- 6. Doğrusal Olmayan Modellerin Doğrusallaştırılması
- 7. Trigonometrik Regresyon
- 8. Kısmi Türevle En İyi Değer: Kutu Problemi ve Yapay Sinir Ağları
- 9. Kosinüs Modeli Örneği
- 10. Çoklu Regresyon
- 11. Ara Sırasında Sorulan Soru: Algoritma Karmaşıklığı
- 12. Dersin Genel Değerlendirmesi ve İleri Konular
- Örnek Sorular

## 1. İnterpolasyon, Ekstrapolasyon ve Regresyon

Ders, önceki haftalarda başlanan interpolasyon ve regresyon konularının tekrarıyla açıldı. İnterpolasyon, verilen bir veri kümesinde belli noktalardan geçen bir doğru, eğri ya da fonksiyon üretmeye dayanır. Bu eşitlikle aradaki değerler tahmin edilir.

Hoca ekstrapolasyonun ne olduğunu sordu. Bir öğrenci, aralığın içi değil de aralığın sonrası için tahmin yapmak olduğunu söyledi. Hoca bunu tamamladı: Ekstrapolasyon, aralığın sonrası ya da öncesi, yani aralığın dışı için tahmindir. Veri 1 ile 5 arasında verildiyse 1'den küçük ve 5'ten büyük değerler için yapılan tahmin ekstrapolasyondur.

Ardından hoca regresyonun farkını sordu; sonuçta ikisinde de bir fonksiyon üretiliyordu. Bir öğrenci, elde çok veri olduğunu ve hataların "maksimize" edilerek bir eğriye oturtulduğunu söyledi. Hoca düzeltti: Hataları büyütmek kötü bir şey olur; hataların karelerinin toplamı **en küçük** yapılarak veri bir eğriye oturtulur. Elde daha fazla veri olduğu için daha az hata ve daha iyi tahmin söz konusudur. Regresyonda bütün noktalardan geçmek mümkün değildir; amaç bu noktaları en iyi temsil eden yaklaşımı bulmaktır.

Sohbetten gelen cevaplar da tartışıldı. "Regresyonda noktaların üzerinden geçmek yerine en az hatayla bir fonksiyon bulunur" tanımını hoca doğru buldu. "Değerler tam eşit olmuyor" cevabı için hoca, beklenen sonuçla elde edilen sonuç arasındaki farkın hem interpolasyonda hem regresyonda olabileceğini, çoğu zaman tam eşitlik olmayacağını söyledi. "Ezberleme yerine daha çok öğrenme" cevabını da kabul etti: Regresyon hemen hemen bütün örnekleri gördüğü için öğrenmiş olur.

Hoca farkı bir örnekle verdi: Bin noktalık veriden kübik bir interpolasyon yapılacaksa üçüncü dereceden fonksiyonun dört katsayısı için dört nokta yeter. Bin noktaya gerek kalmaz, ama sonuç da çok iyi olmaz. Regresyonda bütün noktalar hesaba katılır. Hoca interpolasyonda da iyileştirme yapılabileceğini hatırlattı: Birden fazla interpolasyon yapıp ortalamaları alınabilir.

## 2. Eğitim ve Test Verisi

Hem interpolasyonda hem regresyonda veri seti ikiye bölünebilir (ekrandan, 00:10:00):

- **Eğitim (train):** bir model, yani bir $f(x)$ fonksiyonu kurmak için kullanılır. Genellikle verinin %90'ıdır.
- **Test:** kurulan modeli hiç görmediği verilerle denemek için kullanılır. Genellikle %10'dur.

Testte modelin ürettiği $f(x)$ değerleri ile gerçek (gözlenen) $y$ değerleri karşılaştırılır. Farkların kareleri ya da mutlak değerleri alınabilir. Hoca iki karesel hatanın rolünü ayırdı: Eğitimde karesel hata en iyi modeli elde etmek için kullanılır; testteki karesel hata ise modelin hiç görmediği veriler üzerindeki başarısını söyler.

## 3. Doğrusal Regresyonun Tekrarı

### 3.1 Model ve normal denklemler

İlk yaklaşım her zaman olduğu gibi bir doğru çizmektir. Hoca bunun hem interpolasyonda hem regresyonda kullanıldığını, sayısal integralde de doğru üzerinden alan hesaplandığını hatırlattı. Hata, veri noktalarıyla doğru arasındaki düşey uzaklıklardır; bunlar ne kadar küçük olursa model o kadar başarılıdır.

İlk model $y = a + bx$'tir. Hoca ispatların önceki derste anlatıldığını, sınavda "bunu ispat edin" diye sorulmayacağını söyledi.

> **Hocanın vurgusu:** En basit yapılacak şey, ispatın sonunda elde edilen formülü işletmektir.

Bulunacaklar $a$ ve $b$'dir. Bilinenler $x_i$'ler, $y_i$'ler ve örnek sayısı $n$'dir. Sistem şöyledir:

$$\begin{bmatrix} n & \sum x_i \\ \sum x_i & \sum x_i^2 \end{bmatrix}\begin{bmatrix} a \\ b \end{bmatrix} = \begin{bmatrix} \sum y_i \\ \sum x_i y_i \end{bmatrix}$$

Matristeki her şey tablodan hesaplanır. İki bilinmeyenli iki denklem, hesap makinesiyle ya da doğrusal denklem sistemleri konusundaki yöntemlerle çözülür. Hoca bu modelin önemini de belirtti: Üstel ve kuvvet modelleri logaritma alınarak bu forma getirilir.

### 3.2 Örnek

Hoca slayttaki örneği hızlıca hatırlattı: $n = 6$, $\sum x_i = 30$, $\sum x_i^2 = 220$, $\sum y_i = 66.1$, $\sum x_i y_i = 470.2$. Sistem

$$6a + 30b = 66.1, \qquad 30a + 220b = 470.2$$

olur. Slaytta determinant hesabıyla $a \approx 1.038$ ve $b \approx 1.99571$ bulunmuştu. Bunlar denklemde yerine konunca model elde edilir; yedinci bir örnek geldiğinde $x$ değeri modelde yerine konarak tahmin yapılır.

<!-- BELİRSİZ: Bu örneğin ekran karesi yok. Sayılar altyazıdan alındı ("1.03", "1.99 571"); python ile çözülen sistem $a = 1.0381$, $b = 1.9957$ veriyor. -->

### 3.3 Sabit terimsiz doğru: $y = ax$

Sabit terimi olmayan $y = ax$ modeli, orijinden geçen ve eğimi $a$ olan bir doğru bulmak demektir. Ekrandaki örnekte (ekrandan, 00:15:00) sapma ve hata

$$d_i = y_i - a x_i, \qquad S = \sum_{i=1}^{n} d_i^2 = \sum_{i=1}^{n} (y_i - a x_i)^2 \;\rightarrow\; \min$$

biçiminde yazılmıştı. Türev sıfıra eşitlenince

$$a = \frac{\sum x_i y_i}{\sum x_i^2}$$

bulunur. Örnekte $\sum x_i y_i = 101.75$ ve $\sum x_i^2 = 130.50$ idi; buradan $a = 101.75 / 130.50 \approx 0.7797$ çıkar (ara adım eklendi; sonuç derste söylenmedi, python ile hesaplandı).

Hoca bu formüle sezgisel bir yorum getirdi. $x_i y_i / x_i x_i$ oranında $x_i$'ler sadeleşir gibi düşünülürse geriye $y$'lerin $x$'lere oranı kalır; bu da doğrunun eğimine karşılık gelir. Formül aslında bütün $y$'lerin ve $x$'lerin bilgisini bir oranda birleştirir.

> **Ders sonrası not:** Toplamlı ifadede $x_i$'ler gerçekte sadeleşmez; $\sum x_i y_i / \sum x_i^2$ genel olarak $\sum y_i / \sum x_i$'ye eşit değildir. Hocanın yorumu yalnız sezgi içindir, büyük olasılıkla hesapta kullanılması amaçlanmamıştır.

## 4. İkinci Dereceden (Parabol) Regresyon

### 4.1 Normal denklemler

Model biraz daha karmaşık, ikinci dereceden olursa üç katsayı bulunur. Bunun için kısmi türevler alınır. Ortaya çıkan matrisin düzenli bir yapısı vardır: İlk satıra $n$, $\sum x_i$, $\sum x_i^2$; sonraki satırlara bir derece kaydırılarak $\sum x_i^3$, $\sum x_i^4$ yazılır. Sağ tarafta $\sum y_i$, $\sum x_i y_i$, $\sum x_i^2 y_i$ bulunur. Üçüncü dereceden bir model olsa aynı kalıp beşinci ve altıncı dereceden toplamlara kadar uzar.

Hoca bunun Taylor serisine benzer bir mantığı olduğunu söyledi: Taylor serisinde $f(x)$'e sıfır verildiğinde yalnız sabit terim kalıyordu. Burada da ilk denklemin sağında doğrudan $y_i$ sütununun toplamı yer alır.

### 4.2 Örnek (ekrandan, 00:20:00)

Veri ve tablo:

| $x$ | $y$ | $x^2$ | $x^3$ | $x^4$ | $xy$ | $x^2 y$ |
|---|---|---|---|---|---|---|
| 2 | 1 | 4 | 8 | 16 | 2 | 4 |
| 3 | 6 | 9 | 27 | 81 | 18 | 54 |
| 5 | 22 | 25 | 125 | 625 | 110 | 550 |
| 6 | 33 | 36 | 216 | 1296 | 198 | 1188 |
| 8 | 61 | 64 | 512 | 4096 | 488 | 3904 |
| **24** | **123** | **138** | **888** | **6114** | **816** | **5700** |

Sistem:

$$\begin{bmatrix} 5 & 24 & 138 \\ 24 & 138 & 888 \\ 138 & 888 & 6114 \end{bmatrix}\begin{bmatrix} A \\ B \\ C \end{bmatrix} = \begin{bmatrix} 123 \\ 816 \\ 5700 \end{bmatrix}$$

Cramer kuralıyla: $\Delta = 8316$, $\Delta_A = -24948 \Rightarrow A = -3$; $\Delta_B = 0 \Rightarrow B = 0$; $\Delta_C = 8316 \Rightarrow C = 1$. Model $y = A + Bx + Cx^2 = x^2 - 3$ olur.

> **Ders sonrası not:** Slayttaki $\Delta_A$ değeri karede "-24918" gibi okunuyor; $A = -3$ sonucuyla tutarlı değer $-3 \times 8316 = -24948$'dir (python ile doğrulandı).

Hoca sonucu kontrol etti: $x = 3$ için $9 - 3 = 6$, $x = 5$ için $25 - 3 = 22$; değerler birebir tuttu. Hatayı en küçük yapmak, bazen bütün noktaların tam sağlanması anlamına gelebilir; ama her zaman böyle olmaz. Çoğu zaman katsayılar ondalıklı çıkar ve küçük hatalar kalır.

> **Hocanın vurgusu:** Önemli olan, bundan sonra gelecek verilerde doğru ya da doğruya yakın tahmin yapabilmektir; yöntemin gücü budur.

## 5. Model Seçimi

Hangi fonksiyonun seçileceği veriye bakılarak belirlenir:

- **Polinom:** derecesi sonlu farklarla tespit edilebilir. Sonlu farklar kaçıncı adımda sıfıra gidiyorsa, bir anlamda türev mantığıyla polinomun derecesi bulunur.
- **Simetri:** grafik çizildiğinde $y$ eksenine göre simetri varsa (çift fonksiyon) ikinci dereceden bir polinom daha makuldür. Orijine göre simetri (tek fonksiyon) varsa tek dereceli bir fonksiyon düşünülebilir.
- **Periyodik değişim:** sinüzoidal bir görünüm varsa sinüs ya da kosinüs modeli uydurulur.
- **Logaritmik görünüm:** logaritmik ya da üstel fonksiyon kullanılır.
- **Hibrit:** veri belli aralıklarda polinom, belli aralıklarda trigonometrik, üstel ya da logaritmik davranıyorsa bunlar parçalı olarak birleştirilir. Hoca bunu interpolasyondaki spline mantığına benzetti ve sinyaller ve sistemler dersindeki ayrıştırma (decomposition) konusuna bağladı: Bir veriyi tek bir modele uydurmak yerine parçalara ayırıp alt modellerle tanımlamak daha başarılı sonuç verir.

## 6. Doğrusal Olmayan Modellerin Doğrusallaştırılması

### 6.1 Fikir

Doğrusal olmayan iki temel form $y = a e^{bx}$ ve $y = a x^b$'dir; birinde $x$ üste, diğerinde tabandadır. Bunlar için logaritma alınarak doğrusal forma geçilir, doğrusal regresyon çözülür, sonra ters dönüşümle asıl katsayılar bulunur.

> **Hocanın vurgusu:** Bu konulardan quizde, finalde ya da bütünlemede soru gelebilir; çalışmakta fayda var.

### 6.2 $y = a b^x$ (ekrandan, 00:25:00)

Bu modelin katsayıları doğrudan kısmi türevle de bulunabilir: $y$'nin $a$'ya ve $b$'ye göre kısmi türevleri alınıp model kurulur. Ama bu zor bir türev işidir. Onun yerine logaritma alınır:

$$\ln y = \ln a + x \ln b \quad\Rightarrow\quad Y = A + Bx, \quad A = \ln a, \; B = \ln b.$$

Tablo:

| $x$ | $y$ | $\ln y$ | $x^2$ | $x \ln y$ |
|---|---|---|---|---|
| 0 | 5.2 | 1.649 | 0 | 0 |
| 2 | 56.628 | 4.037 | 4 | 8.074 |
| 3 | 186.872 | 5.230 | 9 | 15.690 |
| 4 | 616.679 | 6.424 | 16 | 25.696 |
| 5 | 2035.040 | 7.618 | 25 | 38.090 |
| **14** | | **24.958** | **54** | **87.550** |

Sistem $5A + 14B = 24.958$, $14A + 54B = 87.550$'dir. Çözüm $A \approx 1.649$, $B \approx 1.194$ çıkar (ara adım eklendi, python ile). Ters dönüşümle $a = e^{A} \approx 5.202$ ve $b = e^{B} \approx 3.299$ bulunur; hoca bu iki değeri derste söyledi. Model $y \approx 5.2 \cdot 3.3^{x}$ olur.

### 6.3 $y = a x^b$ (ekrandan, 00:30:00)

Hoca önce bu fonksiyonun türünü tartıştı: $b$ tam sayı olmak zorunda olmadığı için tam bir polinom değildir; üstel (kuvvet) bir fonksiyondur. İki tarafın doğal logaritması alınır:

$$\ln y = \ln a + b \ln x \quad\Rightarrow\quad Y = A + BX, \quad A = \ln a, \; B = b, \; X = \ln x.$$

Hoca, slayttaki çözümün $x$ yerine doğrudan $\ln x$ toplamlarını kullandığını, önce $y = A + Bx$ bulup sonra dönüşüm yapmanın da mümkün olduğunu söyledi. Tablo:

| $x$ | $y$ | $\ln x$ | $\ln y$ | $(\ln x)^2$ | $\ln x \ln y$ |
|---|---|---|---|---|---|
| 1 | 3 | 0 | 1.099 | 0 | 0 |
| 3 | 15.588 | 1.099 | 2.747 | 1.208 | 3.019 |
| 5 | 33.541 | 1.609 | 3.513 | 2.589 | 5.652 |
| | | **2.708** | **7.359** | **3.797** | **8.671** |

Sistem:

$$\begin{bmatrix} 3 & 2.708 \\ 2.708 & 3.797 \end{bmatrix}\begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} 7.359 \\ 8.671 \end{bmatrix}$$

$\Delta = 11.391 - 7.333264 = 4.057736$, $\Delta_A = 4.461053$, $\Delta_B = 6.084828$. Buradan $A = 4.461053 / 4.057736 = 1.099395$ ve $B = 6.084828 / 4.057736 = 1.4995623$. Ters dönüşüm: $a = e^{A} \approx 3.0023$, $b = B \approx 1.4996$. Sonuç $y \approx 3x^{1.5}$.

> **Ders sonrası not:** Slaytta ters dönüşüm "$a = \ln A$" diye yazılmıştı; doğrusu $a = e^{A}$'dır (slaydın üst kısmında da $a = e^A$ yazıyor). Hoca da anlatımda $e$'nin kuvvetini alarak $\ln a$'dan $a$'ya dönüldüğünü söyledi.

## 7. Trigonometrik Regresyon

### 7.1 Model

Veri periyodik bir değişim gösteriyorsa model sinüs ve kosinüslerin toplamı olarak kurulur:

$$F(x) = a_0 + a_1 \cos x + b_1 \sin x + a_2 \cos 2x + b_2 \sin 2x + \dots + a_n \cos nx + b_n \sin nx$$

(ekrandan, 00:35:00). Kosinüslerin katsayılarına $a_k$, sinüslerin katsayılarına $b_k$ denir. Model tek bir sinüs içermek zorunda değildir; $\sin x + \sin 2x + \sin 3x$ gibi bir toplam da olabilir ve katsayılar 1 olmak zorunda değildir.

Hoca bunun nerede işe yaradığını önceki derste gösterdiği bir örnekle hatırlattı: Kare dalga gibi bazı düzgün dalgalar sonsuz sayıda sinüs ve kosinüsün birleşiminden elde edilebilir. Bu konu sinyaller ve sistemler ile sayısal işaret işleme derslerinde ayrıntılı görülecektir.

### 7.2 Hata ve kısmi türevler

Üç terimli $F(x_i) = a_0 + a_1 \cos x_i + b_1 \sin x_i$ modelinde $i$. noktanın hatası $y_i - (a_0 + a_1 \cos x_i + b_1 \sin x_i)$'dir. Bu farkların kareleri toplanır ve en küçük yapılır. Bilinmeyenler $a_0$, $a_1$ ve $b_1$'dir; parabol modelinde $A$, $B$, $C$ bulunduğu gibi burada da bunlar optimize edilir. Hata toplamı $M$ ile gösterilirse (ekrandan, 00:35:00):

$$\frac{\partial M}{\partial a_0} = 2\sum (a_0 + a_1 \cos x_i + b_1 \sin x_i - y_i)$$

$$\frac{\partial M}{\partial a_1} = 2\sum (a_0 + a_1 \cos x_i + b_1 \sin x_i - y_i)\cos x_i$$

$$\frac{\partial M}{\partial b_1} = 2\sum (a_0 + a_1 \cos x_i + b_1 \sin x_i - y_i)\sin x_i$$

$a_1$'e göre türevde içerinin türevinden bir $\cos x_i$ çarpanı, $b_1$'e göre türevde bir $\sin x_i$ çarpanı gelir. Bunlar sıfıra eşitlenir; 2'ler sabit olduğu için sadeleşir:

$$\begin{aligned} n a_0 + a_1 \textstyle\sum \cos x_i + b_1 \sum \sin x_i &= \textstyle\sum y_i \\ a_0 \textstyle\sum \cos x_i + a_1 \sum \cos^2 x_i + b_1 \sum \sin x_i \cos x_i &= \textstyle\sum y_i \cos x_i \\ a_0 \textstyle\sum \sin x_i + a_1 \sum \sin x_i \cos x_i + b_1 \sum \sin^2 x_i &= \textstyle\sum y_i \sin x_i \end{aligned}$$

Bütün toplamlar veriden bilinir, yalnız üç katsayı bilinmez; yani üç bilinmeyenli üç denklem elde edilir. Hoca burada dersin konularının birbirine bağlı olduğunu vurguladı: Doğrusal ve doğrusal olmayan denklem sistemleri, kök bulma, sayısal türev ve sayısal integral birbirinin üzerine kurulmuş yöntemlerdir.

### 7.3 Daha fazla terim

$a_2$ ve $b_2$ eklenince bulunacak katsayılar $a_0, a_1, a_2, b_1, b_2$ olur ve matris kendiliğinden büyür. Kısaltma için $c_k = \cos kx_i$, $s_k = \sin kx_i$ yazılırsa hata $y_i - (a_0 + a_1 c_1 + a_2 c_2 + b_1 s_1 + b_2 s_2)$'dir. Her katsayıya göre türev alınırken aynı kural uygulanır: üs başa gelir, içerisi aynen yazılır, içerinin o katsayıya göre türeviyle çarpılır. Örneğin $b_1$'e göre türevde $a_0$, $a_1 c_1$, $a_2 c_2$, $b_2 s_2$ terimlerinden sıfır, $b_1 s_1$'den yalnız $s_1$ gelir.

Ortaya çıkan $5 \times 5$ sistem (ekrandan, 00:45:00):

$$\begin{bmatrix} n & \sum c_1 & \sum c_2 & \sum s_1 & \sum s_2 \\ \sum c_1 & \sum c_1^2 & \sum c_1 c_2 & \sum s_1 c_1 & \sum s_2 c_1 \\ \sum c_2 & \sum c_1 c_2 & \sum c_2^2 & \sum s_1 c_2 & \sum s_2 c_2 \\ \sum s_1 & \sum c_1 s_1 & \sum c_2 s_1 & \sum s_1^2 & \sum s_2 s_1 \\ \sum s_2 & \sum c_1 s_2 & \sum c_2 s_2 & \sum s_1 s_2 & \sum s_2^2 \end{bmatrix}\begin{bmatrix} a_0 \\ a_1 \\ a_2 \\ b_1 \\ b_2 \end{bmatrix} = \begin{bmatrix} \sum y_i \\ \sum y_i c_1 \\ \sum y_i c_2 \\ \sum y_i s_1 \\ \sum y_i s_2 \end{bmatrix}$$

Slaytta $\sum c_1 = \sum \cos x_i$, $\sum s_1$, $\sum c_2$, $\sum s_2$ ve bütün çapraz çarpım toplamları ($\sum s_1 s_2$, $\sum c_1 c_2$, $\sum c_1 s_1$, $\sum c_1 s_2$, $\sum c_2 s_1$, $\sum c_2 s_2$) sıfıra eşitlenmiş, yalnız köşegendeki kare toplamları ($\sum \cos^2 x_i$, $\sum \cos^2 2x_i$, $\sum \sin^2 x_i$, $\sum \sin^2 2x_i$) bırakılmıştı.

> **Ek bilgi (derste anlatılmadı):** Bu toplamların sıfır olması ancak $x_i$ değerleri bir tam periyot boyunca eşit aralıklarla seçildiğinde geçerlidir (sinüs ve kosinüslerin diklik özelliği). O durumda matris köşegen olur ve her katsayı ayrı ayrı, örneğin $a_1 = \sum y_i \cos x_i / \sum \cos^2 x_i$ biçiminde bulunur. Rastgele seçilmiş $x_i$'lerde bu toplamlar genellikle sıfır değildir.

### 7.4 Sinüs modeli örneği

Hoca slayttaki bir örneği anlattı: $x$ değerleri derece cinsinden verilmiş, periyodik bir veri vardı ve $y = a_0 + a_1 \sin x$ modeli aranıyordu. Tabloya $\sin x$, $\sin^2 x$ ve $y \sin x$ sütunları eklenir, toplamlar şu iki denklemde yerine yazılır:

$$n a_0 + a_1 \sum \sin x = \sum y, \qquad a_0 \sum \sin x + a_1 \sum \sin^2 x = \sum y \sin x.$$

İki bilinmeyenli iki denklemden model $y = 2.571 + 2.874 \sin x$ bulunmuştu.

<!-- BELİRSİZ: Bu örneğin ekran karesi yok; tablo değerleri görülemedi, katsayılar altyazıdan ("a0 2.571 artı 2.874 sinüs x") alındı. -->

### 7.5 Elektrik devreleriyle bağlantı

Hoca bu modeli devre teorisi dersine bağladı. Zamana bağlı bir işaret, örneğin gerilim $v(t)$ ya da akım $i(t)$, AC analizinde sinüzoidal olabilir. İşaret temiz değilse, birden fazla sinüzoidal dalganın birleşimiyse bu yöntemle analiz edilebilir. Bunun genel hali Fourier serileri konusunda anlatılacaktır. Modeldeki $a_0$ işaretin DC bileşenine, $a_1$ (ve $b_1$) AC (sinüzoidal) bileşenin katsayısına karşılık gelir. Hoca tek fonksiyonlarda DC bileşenin sıfır olduğunu, DC bileşenin işaretin bir periyot boyunca integraliyle hesaplandığını hatırlattı. Burada fonksiyon verilmediği, veriden üretildiği için aynı işin tersinden yapıldığını söyledi.

### 7.6 Sinüs ile kosinüs ilişkisi

Bir sonraki slaytta veri kosinüse uyduruluyordu. Hoca sinüs ile kosinüs arasındaki ilişkiyi sordu. Cevap 90 derecelik faz kaymasıdır: Açıya 90 derece eklenerek ya da $90^\circ - x$ kullanılarak biri diğerinden elde edilir. Bu yüzden kosinüs modeli, sinüs modeliyle aynı yolla kurulur.

## 8. Kısmi Türevle En İyi Değer: Kutu Problemi ve Yapay Sinir Ağları

### 8.1 Kutu problemi

Hoca kısmi türevle en iyi değeri bulma mantığını tanıdık bir problemle açıkladı (ekrandan, 00:40:00 ve 01:05:00). Kenarı 16 birim olan kare bir levhanın dört köşesinden $x \times x$ boyutunda kareler kesilir, kenarlar yukarı katlanır ve üstü açık bir kutu elde edilir. Kutunun hacminin en büyük olması için $x$ ne olmalıdır?

Değişken tek, $x$'tir. Hacim taban alanı çarpı yüksekliktir. Her kenardan iki kez $x$ kesildiği için taban kenarı $16 - 2x$, yükseklik $x$'tir:

$$V(x) = (16 - 2x)^2 \, x.$$

Bu üçüncü dereceden bir fonksiyondur; türevi ikinci dereceden olur ve iki kök verir. Hoca köklerden kesilebilecek olanın seçileceğini, diğerinin atılacağını söyledi.

> **Ders sonrası not:** Hoca kökleri tahmini sayılarla ("4 ve 3 gibi") örnekledi ve bir yerde "minimize edecek $x$" dedi; problem hacmi en büyük yapmaktır. Türev $V'(x) = (16 - 2x)(16 - 6x)$ olduğundan kökler $x = 8/3$ ve $x = 8$'dir. $x = 8$ levhanın tamamını keser ve hacmi sıfır yapar; doğru cevap $x = 8/3 \approx 2.67$, en büyük hacim $V = 8192/27 \approx 303.4$'tür (python ile doğrulandı).

Hoca bunun tek değişkenli bir minimum-maksimum problemi olduğunu, birden fazla değişken varsa her birine göre kısmi türev alındığını söyledi. Regresyonda yapılan da tam olarak budur: Hata fonksiyonunun her katsayıya göre kısmi türevi sıfıra eşitlenir.

### 8.2 Yapay sinir ağlarıyla bağlantı

Hoca bu mantığın optimizasyon, yapay zekâ ve yapay sinir ağları derslerinde de kullanılacağını söyledi. Bir derin öğrenme ağı ya da yapay sinir ağı, aradaki ağırlıkları ($w_1$, $w_2$, ... gibi gerçek sayıları) güncelleyerek öğrenir; örneğin verilen bir nesnenin elma mı, armut mu, kalem mi olduğunu tahmin eden bir model böyledir. Ağırlıklar, hatanın bu ağırlıklara göre kısmi türevleriyle ve iteratif olarak güncellenir. Hoca yapay sinir ağlarının aslında sayısal analizden türetilmiş bir yöntem olduğunu, ek optimizasyonlar ve ayarlarla yapay zekânın alanına girdiğini, mantığın ise tamamen aynı olduğunu söyledi.

## 9. Kosinüs Modeli Örneği

### 9.1 Formülü kendin türetmek

Aradan dönüşte hoca kosinüs modelini ele aldı ve "formülü siz üretin" diye bir soru gelirse ne yapılacağını anlattı. Hata $E = (y - y_i)^2$'dir; burada $y$ modelin verdiği değer, $y_i$ gerçek değerdir. $y = a_0 + a_1 \cos x$ için:

- $\partial E / \partial a_0$: 2 başa gelir, içerisi aynen yazılır, içerinin $a_0$'a göre türevi 1'dir.
- $\partial E / \partial a_1$: 2 başa gelir, içerisi aynen yazılır, içerinin $a_1$'e göre türevi $\cos x$'tir.

Toplam sembolleri açılınca iki bilinmeyenli iki denklem çıkar:

$$n a_0 + a_1 \sum \cos x = \sum y, \qquad a_0 \sum \cos x + a_1 \sum \cos^2 x = \sum y \cos x.$$

> **Hocanın vurgusu:** Formüllerde bütün değerler işin içine katılır. Regresyonun güzelliği ve mantığı budur: her değerin toplamı, karesi, çarpımı alınır ve her veri modele katkı verir.

### 9.2 Sayısal örnek (ekrandan, 00:50:00)

| $x$ | $y$ | $\cos x$ | $\cos^2 x$ | $y \cos x$ |
|---|---|---|---|---|
| $0^\circ$ | $-0.400$ | 1 | 1 | $-0.400$ |
| $15^\circ$ | $-0.332$ | 0.966 | 0.933 | $-0.321$ |
| $30^\circ$ | $-0.132$ | 0.866 | 0.750 | $-0.114$ |
| $45^\circ$ | 0.186 | 0.707 | 0.500 | 0.132 |
| $60^\circ$ | 0.600 | 0.500 | 0.250 | 0.300 |
| $75^\circ$ | 1.082 | 0.259 | 0.067 | 0.280 |
| | **1.004** | **4.298** | **3.5** | **$-0.123$** |

$n = 6$ bilinir, toplamlar yerine yazılır:

$$6a_0 + 4.298a_1 = 1.004, \qquad 4.298a_0 + 3.5a_1 = -0.123.$$

Çözüm $a_0 = 1.6$, $a_1 = -2.00$; model $y = 1.6 - 2\cos x$'tir (python ile doğrulandı: $a_0 \approx 1.5997$, $a_1 \approx -1.9995$).

## 10. Çoklu Regresyon

### 10.1 Tanım

Çoklu regresyon, temelde öteki eğri uydurma yöntemlerine benzer; farkı değişken sayısının birden fazla olmasıdır (ekrandan, 01:20:00). Şimdiye kadar hep tek giriş ($x$) ve tek çıkış ($y$) vardı. Burada $x_1$, $x_2$ gibi iki ya da daha çok giriş ve bir çıkış bulunur. Hoca çoklu regresyonun bir başka anlamından da söz etti: Aynı $x$-$y$ verisinin belli bölgelerine kuadratik, belli bölgelerine doğrusal, belli bölgelerine sinüzoidal regresyon uygulanması da bu adla anılabilir.

### 10.2 Modelin doğrusallaştırılması

Slayttaki model $Q = a_0 D^{a_1} S^{a_2}$'dir. İki tarafın logaritması alınır:

$$\log Q = \log a_0 + a_1 \log D + a_2 \log S.$$

$y = \log Q$, $x_1 = \log D$, $x_2 = \log S$ ve sabit terim yeniden $a_0$ olarak adlandırılırsa model $y = a_0 + a_1 x_1 + a_2 x_2$ olur. Bu iki değişkenli doğrusal bir fonksiyondur. Hoca bunu düz bir kâğıda benzetti: İki boyutlu veriyi bir düzlemle ayırır, düzlemin altında ve üstünde kalanlar gibi düşünülebilir. Üç değişken olsa bir $a_3 x_3$ terimi eklenir. Terimler arasında kare, küp ya da çarpım olmadığı sürece model doğrusaldır; öyle bir terim olursa doğrusal olmayan bir ayrım söz konusu olur.

### 10.3 Normal denklemlerin türetilmesi (ekrandan, 01:20:00 ve 01:25:00)

Hata kareleri toplamı:

$$S = \sum_{i=1}^{n} \big(y_i - (a_0 + a_1 x_{1i} + a_2 x_{2i})\big)^2 = \sum \Big( y_i^2 - 2y_i (a_0 + a_1 x_{1i} + a_2 x_{2i}) + (a_0 + a_1 x_{1i} + a_2 x_{2i})^2 \Big).$$

Hoca karenin açılmasının gerekmediğini, kolaylık olsun diye yazıldığını söyledi. Türev kuralını önce basit bir örnekle hatırlattı: $(x - 3)^2$'nin türevi için 2 başa gelir, içerisi aynen yazılır, içerinin türevi (1) ile çarpılır: $2(x - 3)$. Kare açılarak bulunan $x^2 - 6x + 9$'un türevi $2x - 6$ de aynı sonuçtur. Burada yalnız değişken sayısı üçtür.

$a_0$'a göre türevde içerinin türevi $-1$'dir; bu yüzden ifade

$$\frac{\partial S}{\partial a_0} = -2\sum y_i + 2\sum (a_0 + a_1 x_{1i} + a_2 x_{2i}) = 0$$

olur. $a_1$'e göre türevde içeriden $x_{1i}$, $a_2$'ye göre türevde $x_{2i}$ çarpanı gelir:

$$\frac{\partial S}{\partial a_1} = -2\sum y_i x_{1i} + 2\sum (a_0 + a_1 x_{1i} + a_2 x_{2i})\, x_{1i} = 0$$

$$\frac{\partial S}{\partial a_2} = -2\sum y_i x_{2i} + 2\sum (a_0 + a_1 x_{1i} + a_2 x_{2i})\, x_{2i} = 0$$

$y_i$'li terimler karşıya atılır ve matris biçimine getirilir:

$$\begin{bmatrix} n & \sum x_{1i} & \sum x_{2i} \\ \sum x_{1i} & \sum x_{1i}^2 & \sum x_{2i} x_{1i} \\ \sum x_{2i} & \sum x_{2i} x_{1i} & \sum x_{2i}^2 \end{bmatrix}\begin{bmatrix} a_0 \\ a_1 \\ a_2 \end{bmatrix} = \begin{bmatrix} \sum y_i \\ \sum x_{1i} y_i \\ \sum x_{2i} y_i \end{bmatrix}$$

**Soru:** Hoca anlatımın anlaşılıp anlaşılmadığını sordu. **Cevap:** Bir öğrenci genel mantığı kavradığını, ama baştan ispat istense yapamayacağını söyledi. Hoca bunun üzerine türev adımlarını yukarıdaki gibi ayrıntılı yeniden anlattı.

### 10.4 Uygulama: kanal akışı

Problem: Bir kanal düzeneğinde borudan akan su miktarı ($Q$), boru çapı ($D$) ve eğim ($S$) ölçülmüştür. $Q$ çıkış, $D$ ve $S$ giriştir; iki girişli, bir çıkışlı bir sistemdir. Amaç, $D$ ve $S$ verildiğinde $Q$'yu veren fonksiyonu tahmin etmektir. Hoca bunun güzel bir mühendislik problemi olduğunu, beş girişli bir sistem için de aynı yolun izleneceğini söyledi. Sınavda böyle bir soru sorulursa tablonun kısmen doldurulmuş verileceğini ekledi.

Tablo (ekrandan, 01:30:00; $y = \log Q$, $x_1 = \log D$, $x_2 = \log S$, 10 tabanında logaritma):

| $Q$ | $\log Q$ | $D$ | $S$ | $x_1$ | $x_2$ | $x_1^2$ | $x_1 y$ | $x_1 x_2$ | $x_2^2$ | $x_2 y$ |
|---|---|---|---|---|---|---|---|---|---|---|
| 1.4 | 0.146 | 1 | 0.001 | 0 | $-3$ | 0 | 0 | 0 | 9 | $-0.438$ |
| 8.3 | 0.919 | 2 | 0.001 | 0.301 | $-3$ | 0.0906 | 0.277 | $-0.903$ | 9 | $-2.757$ |
| 24.2 | 1.384 | 3 | 0.001 | 0.477 | $-3$ | 0.228 | 0.66 | $-1.431$ | 9 | $-4.152$ |
| 4.7 | 0.672 | 1 | 0.01 | 0 | $-2$ | 0 | 0 | 0 | 4 | $-1.344$ |
| 28.9 | 1.461 | 2 | 0.01 | 0.301 | $-2$ | 0.0906 | 0.439 | $-0.602$ | 4 | $-2.922$ |
| 84.0 | 1.924 | 3 | 0.01 | 0.477 | $-2$ | 0.228 | 0.918 | $-0.954$ | 4 | $-3.848$ |
| 11.1 | 1.045 | 1 | 0.05 | 0 | $-1.301$ | 0 | 0 | 0 | 1.693 | $-1.358$ |
| 69.0 | 1.839 | 2 | 0.05 | 0.301 | $-1.301$ | 0.0906 | 0.554 | $-0.392$ | 1.693 | $-2.393$ |
| 200 | 2.301 | 3 | 0.05 | 0.477 | $-1.301$ | 0.228 | 1.0975 | $-0.621$ | 1.693 | $-2.994$ |
| | **11.691** | | | **2.334** | **$-18.903$** | **0.954** | **3.945** | **$-4.903$** | **44.079** | **$-22.207$** |

Sistem:

$$\begin{bmatrix} 9 & 2.334 & -18.903 \\ 2.334 & 0.954 & -4.903 \\ -18.903 & -4.903 & 44.079 \end{bmatrix}\begin{bmatrix} a_0 \\ a_1 \\ a_2 \end{bmatrix} = \begin{bmatrix} 11.691 \\ 3.945 \\ -22.207 \end{bmatrix}$$

Çözüm: $a_0 = 1.7475$, $a_1 = 2.62$, $a_2 = 0.54$. Doğrusal model $y = 1.7475 + 2.62x_1 + 0.54x_2$, yani $\log Q = 1.7475 + 2.62 \log D + 0.54 \log S$'dir. Ters dönüşüm: $10^{1.7475} \approx 55.9$; sonuç

$$Q \approx 55.9\, D^{2.62} S^{0.54}.$$

> **Ders sonrası not:** Slayttaki matriste $\sum x_1^2$ yerine $0.924$ yazılmıştı. Hoca bunun yanlış olduğunu fark edip düzeltti (altyazıda "854" diye geçiyor, büyük olasılıkla Whisper hatasıdır). Tablodaki doğru değer $0.954$'tür ve sonuç bu değerle elde edilmiştir. Ayrıca tablonun altında $\sum \log Q = 11.695$ yazıyordu, matriste $11.691$ kullanıldı; hoca bunu da düzeltilmesi gereken bir yer olarak gösterdi. Doğrusu $11.691$'dir. Python ile çözüm $a_0 \approx 1.7475$, $a_1 \approx 2.620$, $a_2 \approx 0.537$ veriyor.

Hoca, logaritmik uzayda doğrusal olan modelin ters dönüşümle üstel bir değişim gösterdiğini söyledi. Bundan sonra örneğin $D = 0.8$ ve $S = 3$ verildiğinde modelden çıkan değer, $Q$ çıkışının tahmini olur. Hoca bu örneği dersin en karmaşık örneği olarak niteledi.

## 11. Ara Sırasında Sorulan Soru: Algoritma Karmaşıklığı

İlk aranın başında bir öğrenci, başka bir derste karşılaştığı algoritma analiziyle ilgili bir soru sordu (ekrandan, 01:00:00; hoca cevabı kosinüs slaydının üzerine çizdi).

**Soru:** Sıralı olmayan bir dizide ikili arama (binary search) yapmak için önce sıralama ön işlemi yapılıyorsa, bu ön işlem analize dahil edilmeli mi? **Cevap:** Evet. Algoritmanın başından sonuna yapılan bütün işlemler hesaba katılır. Bir bölümde $n^2$, bir bölümde $n^3$, bir bölümde $n \log n$ işlem varsa karmaşıklık en baskın olandır, yani $n^3$. Önce sıralayıp sonra arayan bir algoritmada karmaşıklık, daha maliyetli olan sıralamadan gelir.

**Soru:** Girdi sayısı $n$ ve aranan desenin (pattern) uzunluğu $m$ ise karmaşıklık nasıl yazılır? **Cevap:** Metin uzunluğu $n$, desen uzunluğu $m$ olsun. Genellikle $n \gg m$'dir. Bir bölüm $n^2$, bir bölüm $m^3$ ise hangisinin baskın olduğuna bakılır. $m$ ile $n$ eşit kabul edilirse en kötü durum için tek bir üst sınır yazılır. Karmaşıklık her zaman algoritmanın karşılaşabileceği en fazla işlem sayısını, yani bir üst sınırı gösterir.

Hoca ardından sınıfa sordu: Bir sıralama algoritmasında yer değiştirme (swap) mi, karşılaştırma mı daha çok yapılır? Cevap karşılaştırmadır; çünkü önce karşılaştırma yapılır, koşul doğruysa yer değiştirilir. Algoritmanın yükünü çeken temel işlem (basic operation) bu koşullu karşılaştırmadır. Karşılaştırma $n^2$ kez, swap daha az (örneğin $n$ kez) yapılsa da karmaşıklık $n^2$ olur.

Bellek karmaşıklığı ise bayt cinsinden yer değil, $n$'e bağlı ek yer ihtiyacıdır. Örneğin "100 eleman × 4 bayt = 400 bayt" gibi bir hesap istenmez. $n$ eleman için ayrıca $n$'lik yer açılıyor mu, yoksa işlem elemanların bulunduğu yerde mi yapılıyor, buna bakılır:

- **Yerinde (in-place):** ek yer gerekmez; birkaç geçici (swap) değişken sabit sayılır ve bellek karmaşıklığı $O(1)$ olur. Seçmeli sıralama (selection sort), eklemeli sıralama (insertion sort) ve hızlı sıralama (quick sort) bu türdendir.
- **Birleştirmeli sıralama (merge sort):** $n$ eleman için bellekte ayrıca $n$'lik yer açılır; zaman karmaşıklığı $n \log n$, bellek karmaşıklığı $O(n)$'dir.

## 12. Dersin Genel Değerlendirmesi ve İleri Konular

### 12.1 Bu ders neyi amaçlıyordu?

Hoca dersin genel bir değerlendirmesini yaptı. Programlama ve algoritma derslerinde dizileri sıralamak, en büyük ya da en küçük elemanı bulmak gibi problemler çözülür; ama her zaman yalnız akılla algoritma geliştirilemez, matematiğin gücünden de yararlanmak gerekir. Bu ders, bilgisayar mühendisinin algoritma bilgisini matematikle birleştirmesi için yol gösterici bir derstir. Makine ya da inşaat mühendisliğine anlatılsa algoritmalar bu kadar ayrıntılı anlatılmaz, Matlab ya da Python ile hazır çözülürdü ("Numerical Methods with Matlab", "Numerical Methods with Python" gibi kitaplar ve hatta Excel ile). Burada amaç algoritmik bakış kazandırmaktır.

Bu dersteki her konunun daha derin başlıkları vardır; sayısal yöntemler ayrı bir anabilim dalıdır ve altında yüksek lisans ve doktora programları bulunur. Konular yapay zekâ, sinyaller ve sistemler, sayısal işaret işleme ve görüntü işleme gibi alanlara hazırlık niteliğindedir. Hoca konuların çok ağır bir matematik gerektirmediğini, lise matematiği ve Kalkülüs I mantığıyla anlaşılabildiğini söyledi. Örneğin dört değişkenli bir regresyon denklemi kurmak, bu derste görülenin genelleştirilmesidir; yapay zekâyla birleşince gizemli görünür, ama arkasında çok zor olmayan bir matematik vardır.

### 12.2 Diferansiyel denklemlerin sayısal çözümü

Derste işlenmeyen konulardan biri doğrusal diferansiyel denklemlerin çözümüdür (solving of linear differential equations). Hoca bu konuyu, öğrenciler henüz diferansiyel denklem görmediği için dersin dışında bıraktıklarını söyledi.

Diferansiyel denklem, bir değişkenin türevini ve o değişkenin diğer parametrelerini içeren bir denklemdir. Amaç yine $y = f(x)$'i bulmaktır. Hocanın örneği (ekrandan, 01:40:00):

$$y' = 2x \;\Rightarrow\; \int y' = \int 2x \, dx \;\Rightarrow\; y = x^2 + C.$$

$C$'yi bulmak için başlangıç değeri kullanılır; örneğin bir başlangıç koşuluyla $y = x^2 + 5$ bulunur. Ama her denklem bir türev ve bir integralle çözülmez. Ekrandaki örnek

$$y''' + (y'')^2 + 5x\,y' + y = 8$$

gibi bir denklemi analitik yolla çözmek çok zordur. <!-- BELİRSİZ: Ekranda denklem "y'' + (y')^2 + 5xy' + y = 8" gibi okunuyor, altyazıda "y'nin üçüncü türevi artı y'nin ikinci türevinin karesi" deniyor; türev mertebeleri kesin değil. --> Diferansiyel denklemler, bilinenleri bir tarafa toplayarak çözülmez; sınıflandırılırlar. Sabit katsayılı mı (bu örnekte $y'$'nin katsayısı $x$'e bağlı olduğu için değil), doğrusal mı (kare terim yüzünden değil) gibi sorulara göre farklı çözüm yöntemleri vardır.

Analitik yöntemler işe yaramadığında, dersin başında doğrusal olmayan denklemler için ikiye bölme, regula falsi ve Newton-Raphson kullanıldığı gibi sayısal yöntemlere başvurulur. Diferansiyel denklemler için bunlar **Euler yöntemi** ve daha yaygın olan **Runge-Kutta** yöntemleridir. Runge-Kutta yöntemleri, verilen bir nokta için denklemin sayısal sonucunu doğrudan bulabilir. Birinci, ikinci, üçüncü ve dördüncü dereceden türleri vardır; literatürde en çok kullanılan ve en başarılı sayılan dördüncü dereceden Runge-Kutta'dır. Bu yöntem $k_1$, $k_2$, $k_3$, $k_4$ adlı dört terimle çalışır ve dersteki birçok konunun bir uygulamasıdır.

> **Ek bilgi (derste anlatılmadı):** Dördüncü dereceden Runge-Kutta, $y' = f(x, y)$ için $h$ adımıyla $k_1 = f(x_n, y_n)$, $k_2 = f(x_n + h/2,\, y_n + h k_1/2)$, $k_3 = f(x_n + h/2,\, y_n + h k_2/2)$, $k_4 = f(x_n + h,\, y_n + h k_3)$ hesaplar ve $y_{n+1} = y_n + \frac{h}{6}(k_1 + 2k_2 + 2k_3 + k_4)$ ile ilerler. Euler yöntemi ise yalnız $y_{n+1} = y_n + h f(x_n, y_n)$ adımını kullanır.

### 12.3 Kaotik sistemler ve şifreleme

Hoca diferansiyel denklemlerin bilgisayar mühendisliğiyle bağlantısını kriptolojiden bir örnekle gösterdi. Kaotik fonksiyonlar (kaos teorisi, kelebek etkisi) ne periyodik ne doğrusaldır; bir aralıkta bir davranış, başka bir aralıkta başka bir davranış gösterirler.

Önce şifrelemenin temelini anlattı (ekrandan, 01:45:00): Veri bir anahtarla XOR işlemine sokulur ve şifreli veri elde edilir.

$$\text{Data} \oplus \text{Key} = \text{Encrypted Data}$$

Örnek: $1011 \oplus 1101 = 0110$. Karşı taraf anahtarı bilirse aynı işlemle orijinal mesajı geri elde eder. Açık anahtarlı şifrelemede anahtarı herkes bilebilir ama veri o anahtarla değil, onunla ilişkili başka (kapalı) bir anahtarla açılır; hoca bu ilişkinin RSA gibi konularda inceleneceğini söyledi. Anahtar ne kadar zor kırılırsa şifreleme algoritması o kadar iyidir.

> **Ek bilgi (derste anlatılmadı):** XOR ile şifrelemede aynı anahtar iki kez uygulanınca veri geri gelir: $(D \oplus K) \oplus K = D$. Örnekte $0110 \oplus 1101 = 1011$'dir.

Anahtar üretiminde kaotik sistemlerden yararlanılır. Hoca lisansüstü bir dersinde hazırladığı bir görüntü şifreleme ödevini örnek gösterdi. Kullanılan sistem **Lorenz kaotik sistemi**dir: $x$, $y$, $z$'nin $t$'ye göre türevlerini birbirine bağlayan üç denklemden oluşur ve içindeki Yunan harfleri sabit sayılardır.

> **Ek bilgi (derste anlatılmadı):** Lorenz sisteminin bilinen biçimi büyük olasılıkla şudur: $\dot{x} = \sigma (y - x)$, $\dot{y} = x(\rho - z) - y$, $\dot{z} = xy - \beta z$. Altyazıda denklemler bozuk geçtiği ve ekran karesi olmadığı için dersteki yazım doğrulanamadı.

Yöntemin adımları:

- Sabitlere başlangıç değerleri verilir.
- Denklem sistemi Runge-Kutta yöntemiyle (örnekte Matlab'de) sayısal olarak çözülür.
- Örneğin belli bir girdi için uzun ondalıklı bir sonuç elde edilir; bu sayının belli bir basamağı ya da 64 bitlik ikili gösterimi alınır ve içinden 30 bit kopyalanır.
- Başka girdiler için de aynısı yapılıp bitler birleştirilerek uzun bir anahtar oluşturulur.
- Görüntü bu anahtarla XOR işlemine sokulur; aynı anahtarla şifre çözülüp görüntü geri kazanılır.

Şifrelemenin kalitesini ölçen metrikler vardır. Hoca iki ilkeden söz etti: Orijinal veride bir bit değişince şifreli veride de tek bir bit değişiyorsa şifre kolay kırılır; iyi bir şifrelemede tek bit değişikliği birçok bitin değişmesine yol açmalıdır. Ayrıca şifreli görüntüyle orijinal arasında doğrusal bir ilişki kalmamalıdır; şifreli görüntüde orijinaldeki hatlar seçilebiliyorsa şifreleme iyi değildir. Hoca kendi örneğinde akan şifreleme mantığıyla XOR kullanıldığı için görüntünün hatlarının tamamen kaybolmadığını gösterdi.

### 12.4 Optimizasyon

Derste işlenmeyen ikinci konu optimizasyondur. Şimdiye kadar çoğunlukla birinci türev kullanıldı; optimizasyon teorisinde birinci, ikinci ve daha yüksek mertebeden türevler kullanılır. Amaç, $x_1, x_2, \dots, x_n$ değişkenli bir fonksiyonda en yüksek kârı ya da en düşük maliyeti veren değerleri bulmaktır. Bu teoriler yapay zekâdaki optimizasyon algoritmalarına ilham olmuştur: genetik algoritma, arı kolonisi, karınca kolonisi, sürü (swarm) optimizasyonu gibi. Hoca bu algoritmaları, hangi doğal davranıştan esinlendiklerini ve kodlarını anlatan "Clever Algorithms" adlı bir kitabı örnek gösterdi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00). Aşağıdaki veriye $y = A + Bx + Cx^2$ eğrisini en küçük kareler yöntemiyle uydurunuz.

| $x$ | 2 | 3 | 5 | 6 | 8 |
|---|---|---|---|---|---|
| $y$ | 1 | 6 | 22 | 33 | 61 |

> **Çözüm (derste verildi):** $\sum x = 24$, $\sum x^2 = 138$, $\sum x^3 = 888$, $\sum x^4 = 6114$, $\sum y = 123$, $\sum xy = 816$, $\sum x^2 y = 5700$. Cramer kuralıyla $\Delta = 8316$, $A = -24948/8316 = -3$, $B = 0$, $C = 8316/8316 = 1$. Sonuç $y = x^2 - 3$.

**Soru 2** (ekrandan, 00:25:00). $x = 0, 2, 3, 4, 5$ için $y = 5.2,\; 56.628,\; 186.872,\; 616.679,\; 2035.040$ verisine $y = a b^x$ eğrisini uydurunuz.

> **Çözüm:** $\ln y = \ln a + x \ln b$. $\sum x = 14$, $\sum x^2 = 54$, $\sum \ln y = 24.958$, $\sum x \ln y = 87.550$. $5A + 14B = 24.958$ ve $14A + 54B = 87.550$ sisteminden $A \approx 1.649$, $B \approx 1.194$ (ara adım eklendi). $a = e^{A} \approx 5.202$, $b = e^{B} \approx 3.299$ (derste söylendi). $y \approx 5.2 \cdot 3.3^x$.

**Soru 3** (ekrandan, 00:30:00). $x = 1, 3, 5$ için $y = 3,\; 15.588,\; 33.541$ verisine $y = a x^b$ eğrisini geçiriniz.

> **Çözüm (derste verildi):** $\ln y = \ln a + b \ln x$. $\sum \ln x = 2.708$, $\sum \ln y = 7.359$, $\sum (\ln x)^2 = 3.797$, $\sum \ln x \ln y = 8.671$. $\Delta = 4.057736$, $A = 4.461053/4.057736 = 1.099395$, $B = 6.084828/4.057736 = 1.4995623$. $a = e^{A} \approx 3.0023$, $b \approx 1.4996$; $y \approx 3x^{1.5}$.

**Soru 4** (ekrandan, 00:50:00). $x = 0^\circ, 15^\circ, 30^\circ, 45^\circ, 60^\circ, 75^\circ$ için $y = -0.400,\; -0.332,\; -0.132,\; 0.186,\; 0.600,\; 1.082$ verisine $y = a_0 + a_1 \cos x$ modelini uydurunuz.

> **Çözüm (derste verildi):** $\sum y = 1.004$, $\sum \cos x = 4.298$, $\sum \cos^2 x = 3.5$, $\sum y \cos x = -0.123$. $6a_0 + 4.298a_1 = 1.004$ ve $4.298a_0 + 3.5a_1 = -0.123$ sisteminden $a_0 = 1.6$, $a_1 = -2$; $y = 1.6 - 2\cos x$.

**Soru 5** (ekrandan, 01:30:00). Bir kanal düzeneğinde akış miktarı $Q$, boru çapı $D$ ve eğim $S$ ölçülmüştür (veri Bölüm 10.4'teki tabloda). $Q = a_0 D^{a_1} S^{a_2}$ modelinin katsayılarını bulunuz.

> **Çözüm (derste verildi):** $\log Q = \log a_0 + a_1 \log D + a_2 \log S$ ile $3 \times 3$ normal denklem sistemi kurulur (Bölüm 10.4). Çözüm $\log a_0 = 1.7475$, $a_1 = 2.62$, $a_2 = 0.54$; $Q \approx 55.9\, D^{2.62} S^{0.54}$.

**Soru 6** (derste sözlü, 00:38:56). Kenarı 16 birim olan kare bir levhanın köşelerinden eşit $x \times x$ kareler kesilip kenarlar katlanarak üstü açık bir kutu yapılacaktır. Hacmin en büyük olması için $x$ ne olmalıdır?

> **Çözüm (derste verilmedi; hoca yalnız kurulumu yaptı):** $V(x) = (16 - 2x)^2 x$. $V'(x) = (16 - 2x)(16 - 6x) = 0 \Rightarrow x = 8/3$ ya da $x = 8$. $x = 8$ hacmi sıfır yapar; $x = 8/3 \approx 2.67$ için $V_{\max} = 8192/27 \approx 303.4$ birim küp (python ile doğrulandı).

**Soru 7** (derste sözlü, 00:48:30). Sinüs ile kosinüs arasındaki ilişki nedir?

> **Cevap (derste verildi):** Aralarında 90 derecelik faz farkı vardır; açıya 90 derece eklenerek ya da $90^\circ - x$ kullanılarak biri diğerinden elde edilir.

**Soru 8** (derste sözlü, 00:53:29). Bir sıralama algoritmasında yer değiştirme (swap) mi, karşılaştırma mı daha çok yapılır?

> **Cevap (derste verildi):** Karşılaştırma. Önce karşılaştırma yapılır, koşul doğruysa yer değiştirilir. Bu yüzden algoritmanın temel işlemi karşılaştırmadır ve karmaşıklık ondan belirlenir.

## Dersin Toparlaması

Bu derste regresyon konusu tamamlandı. Önce interpolasyon, ekstrapolasyon ve regresyon arasındaki fark ile eğitim ve test verisi ayrımı tekrar edildi. Doğrusal ($y = a + bx$, $y = ax$) ve ikinci dereceden regresyonun normal denklemleri örneklerle hatırlatıldı; üstel ve kuvvet modellerinin logaritma alınarak doğrusal regresyona indirgenmesi gösterildi. Ardından periyodik veriler için sinüs ve kosinüs terimlerinden oluşan trigonometrik regresyon kuruldu; hatanın her katsayıya göre kısmi türevinin sıfıra eşitlenmesiyle normal denklemlerin nasıl türetildiği adım adım anlatıldı. Aynı mantık bir kutu hacmi problemiyle ve yapay sinir ağlarının eğitimiyle ilişkilendirildi. Son olarak iki girişli bir mühendislik problemi üzerinden çoklu regresyon çözüldü.

Dersin sonunda hoca, sayısal analizin algoritma bilgisini matematikle birleştirdiğini ve dersteki konuların birbirine bağlı olduğunu vurguladı. İşlenmeyen konular olarak diferansiyel denklemlerin Euler ve Runge-Kutta ile sayısal çözümünü ve optimizasyonu tanıttı. Kaotik bir sistemin sayısal çözümünden şifreleme anahtarı üretme örneğiyle bu yöntemlerin bilgisayar mühendisliğindeki kullanımını gösterdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
