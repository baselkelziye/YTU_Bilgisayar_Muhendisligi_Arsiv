# Ders 4 Genişletilmiş Notu: Veri İndirgeme: Temel Bileşen Analizi (PCA), Kovaryans Matrisi ve Özdeğer-Özvektör

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri indirgemede nereden nereye geldik?
- 2. İstatistik tekrarı: ortalama, standart sapma ve varyans
- 3. Kovaryans ve kovaryans matrisi
- 4. Doğrusal cebir tekrarı: özdeğer ve özvektör
- 5. Temel bileşen analizi: iki boyutlu örnek
- 6. Çok boyutlu veride PCA ve bileşen sayısının seçimi
- 7. PCA'nın sınırlılığı: sınıf bilgisi ve LDA
- 8. Alıştırma: Iris veri seti
- 9. Örnek Sorular

## 1. Veri indirgemede nereden nereye geldik?

Bu derste veri indirgeme konusuna devam edildi. Öz nitelik indirgemede kullanılan alternatif yöntem, yani öz nitelik birleştirme (feature composition) anlatıldı. Anlatım, temel bileşen analizini (Principal Components Analysis, PCA) gerekli bütün matematikle birlikte adım adım açıklayan İngilizce bir tutorial üzerinden yapıldı (ekrandan, 00:15:00). Hoca tutorialın eski olduğunu ama konuyu iyi anlattığını, bu yüzden tercih ettiğini söyledi. Tutorialın girişinde PCA'nın yüz tanıma ve görüntü sıkıştırma gibi alanlarda kullanılan ve yüksek boyutlu veride örüntü bulmaya yarayan bir istatistik tekniği olduğu belirtiliyor.

Hoca önce konunun genel yapı içindeki yerini hatırlattı. Veri indirgeme üç alanda yapılabilir:

- Öz nitelik indirgeme (feature reduction),
- Örnek indirgeme (sample reduction),
- Değer indirgeme (value reduction).

Öz nitelik indirgeme önceki derste ikiye ayrılmıştı: öz nitelik seçimi (feature selection) ve öz nitelik birleştirme (feature composition). Öz nitelik seçiminin de iki yolu vardı. Gözetimli (supervised) tarafta sınıf etiketi bulunduğu için sınıf ortalaması ve varyansına dayalı seçim (class mean and variance) yapılabiliyordu. Gözetimsiz (unsupervised) tarafta ise entropiye dayalı sıralama (entropy based ranking) algoritmasıyla öz nitelikler sıralanabiliyordu. Bu hafta öz nitelik birleştirme tarafına geçildi; bu tarafta tek bir başlık var: temel bileşen analizi.

Örnek indirgeme pek başvurulan bir yol değildir, çünkü örnek toplamak zaten bir sorundur. Ancak dengesiz veri olduğunda alt örnekleme (sub-sampling) denen bir işlem yapılır; hoca bunu ileride anlatacağını söyledi. Değer indirgemede ise önceki derste veri ayrıklaştırma (data discretization) ve onun için ChiMerge yöntemi görülmüştü. Hoca bu bağlamda kavram ağacı (concept hierarchy) yapısından da kısaca söz etti.

Tutoriala göre PCA'yı anlatabilmek için iki temel matematik bilgisi gerekir: biraz istatistik ve biraz doğrusal cebir. Dersin ilk yarısı bu ikisinin kısa tekrarına ayrıldı. Hoca bu kavramları zaten bildiklerini, ama amacının bunları formül olarak değil anlamlarıyla içselleştirmek olduğunu söyledi.

## 2. İstatistik tekrarı: ortalama, standart sapma ve varyans

### 2.1 Ortalama

Elimizde $X$ sayı dizisi olsun; elemanları $X_1, X_2, X_3, \dots, X_n$ diye adlandırılır. Dizinin ortalaması

$$\bar{X} = \frac{\sum_{i=1}^{n} X_i}{n}$$

ile hesaplanır (ekrandan, 00:20:00). Yani bütün elemanlar toplanır ve eleman sayısına bölünür. Ortalama $\bar{X}$ ("X bar") ya da ortalama değeri (mean) temsil ettiği için $m$ harfiyle gösterilebilir.

### 2.2 Aynı ortalama, farklı dağılım

Tutorialda iki dizi verilir: $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$ (ekrandan, 00:20:00).

- Birinci dizi: $(0 + 8 + 12 + 20) / 4 = 40 / 4 = 10$.
- İkinci dizi: $(8 + 9 + 11 + 12) / 4 = 40 / 4 = 10$.

İki dizinin ortalaması aynıdır, ama aralarında belirgin bir fark vardır. Hoca bu farkın nasıl yorumlanacağını sordu. Bir öğrenci standart sapmayı önerdi; hoca standart sapmaya girmeden de farkın söylenebileceğini belirtti. Cevap, sayıların ortalamaya olan uzaklıkları, yani verinin yayılımıdır (spread of data). Birinci dizi 0 ile 20 arasında geniş bir aralığa, ikinci dizi 8 ile 12 arasında dar bir aralığa yayılmıştır. Demek ki ortalama tek başına bir bilgi verir ama yeterli bilgi vermez; yayılımla ilgili ek bir istatistiksel parametreye ihtiyaç vardır.

### 2.3 Standart sapma ve varyans

Yayılımı ölçen parametre standart sapmadır:

$$s = \sqrt{\frac{\sum_{i=1}^{n} (X_i - \bar{X})^2}{n - 1}}$$

(ekrandan, 00:20:00). Örneklem uzayında (sample space) ortalama $M$ ya da $\bar{X}$, standart sapma $S$ ile gösterilir. Popülasyon için ise ortalama $\mu$, standart sapma $\sigma$ ile gösterilir. Hoca, hep örneklem üzerinde çalışıldığı için $M$ ve $S$ sembollerinin daha doğru olduğunu söyledi. Tutorialda, veri gerçek dünyanın bir alt kümesi (örneklem) ise $n$ yerine $n-1$'e bölündüğü, bütün popülasyon için ise $n$'e bölündüğü açıklanıyor (ekrandan, 00:25:00).

Hesap şöyle yapılır: her örneğin ortalamadan farkı alınır, bu farkların kareleri toplanır ve $n-1$'e bölünür. Bu ara değer varyanstır. Varyansın kare kökü standart sapmadır. Kısacası varyans, standart sapmanın karesidir.

İki dizi için (ara adım eklendi):

- Birinci dizi: $(0-10)^2 + (8-10)^2 + (12-10)^2 + (20-10)^2 = 100 + 4 + 4 + 100 = 208$; $208 / 3 \approx 69{,}33$ (varyans); $\sqrt{69{,}33} \approx 8{,}33$.
- İkinci dizi: $(8-10)^2 + (9-10)^2 + (11-10)^2 + (12-10)^2 = 4 + 1 + 1 + 4 = 10$; $10 / 3 \approx 3{,}33$ (varyans); $\sqrt{3{,}33} \approx 1{,}83$.

Derste de birinci dağılımın standart sapması 8,3, ikincisinin 1,8 olarak okundu. Hoca bunu iki çan eğrisi çizerek yorumladı: standart sapması büyük olan dağılım geniş bir alana yayılır; standart sapması küçük olan dağılım ortalamanın çevresinde toplanır ve ortalama değerin görülme olasılığı daha yüksek olur.

### 2.4 Standart sapmanın anlamı

Hoca, "standart sapma nedir?" sorusunun basit görünmesine rağmen standart sapmayı yalnız formül olarak kullanmış mühendislerin çoğu zaman cevaplayamadığı bir soru olduğunu söyledi. Beklenen cevap tutorialdaki İngilizce tanımdır: "the average distance from the mean of the data set to a point", yani her örneğin ortalamaya olan uzaklığının ortalaması.

> **Hocanın vurgusu:** Standart sapma, özellikle veriyle uğraşan mühendislerin anlamını bilerek kullanması gereken önemli bir parametredir. Formülü herkes bilir; önemli olan yorumunu yapabilmektir.

## 3. Kovaryans ve kovaryans matrisi

### 3.1 Kovaryans

Veri setinde tek bir boyut değil, birden fazla boyut (öz nitelik) varsa buna $n$ boyutlu uzay denir. Bu durumda değişkenler arasında bir varyans hesaplanabilir; buna kovaryans denir. $X$ ve $Y$ gibi iki öz nitelik için kovaryans, bu iki öz niteliğin birlikte nasıl hareket ettiğini, nasıl birlikte değiştiğini ifade eder:

$$\mathrm{cov}(X, Y) = \frac{\sum_{i=1}^{n} (X_i - \bar{X})(Y_i - \bar{Y})}{n - 1}$$

Her örnek için $X$ değerinin $X$ ortalamasına uzaklığı ile $Y$ değerinin $Y$ ortalamasına uzaklığı çarpılır, bu çarpımlar bütün örnekler için toplanır ve $n-1$'e bölünür.

### 3.2 Veri seti gösterimi ve genel formül

Hoca, veri setinin genelde çok boyutlu kullanıldığını hatırlatarak tutorialın üstüne bir veri seti tarifi çizdi (ekrandan, 00:30:00). Satırlarda örnekler (samples), sütunlarda öz nitelikler (features) vardır:

$$\text{Data Set} = \begin{pmatrix} x_{1,1} & x_{1,2} & x_{1,3} & \cdots & x_{1,n} \\ x_{2,1} & x_{2,2} & x_{2,3} & \cdots & x_{2,n} \\ \vdots & & & & \vdots \\ x_{m,1} & x_{m,2} & x_{m,3} & \cdots & x_{m,n} \end{pmatrix}$$

$x_{1,1}$ birinci örneğin birinci öz niteliği, $x_{2,1}$ ikinci örneğin birinci öz niteliğidir. Veri seti $m$ satır ve $n$ sütundan oluşan, $n$ boyutlu bir veri setidir.

Hoca $i$. öz nitelik ile $j$. öz nitelik arasındaki kovaryansın formülünü öğrencilere yazdırdı. Toplam indisi $k$ olsun; $k$'nin 1'den kaça kadar gideceği sorusuna bir öğrenci "$m$" cevabını verdi. $m$ örnek olduğu için doğrudur:

$$\mathrm{cov}_{i,j} = \frac{\sum_{k=1}^{m} (x_{k,i} - \bar{x}_i)(x_{k,j} - \bar{x}_j)}{m - 1}$$

Burada $\bar{x}_i$, $i$. sütun doğrultusunda alınan ortalamadır; örneğin birinci sütunun ortalaması $\bar{x}_1$, ikinci sütununki $\bar{x}_2$'dir.

<!-- BELİRSİZ: Altyazıda formül "x k virgül j ile x i ortalama" diye bozuk geçiyor; ikinci çarpandaki ortalamanın x_j ortalaması olması gerektiği bağlamdan yazıldı. -->

**Soru:** Hocam, $i$ satır, $j$ sütun değil miydi?
**Cevap:** Burada $i$ ve $j$ değişkenleri, yani öz nitelikleri gösteriyor; $i$. öz nitelik ile $j$. öz nitelik arasında bir değişim analizi yapılıyor. Bu yüzden indislerin ikinci parametresi olarak görünüyorlar. $\bar{x}_i$ de $i$. sütunda alınan ortalamadır. $i$ ve $j$ sembolleri zaman zaman farklı amaçlarla kullanılabilir.

### 3.3 Kovaryans matrisi

Değişken sayısı 2, 3 ya da daha fazla olabilir. Her değişken çifti için kovaryans ayrı ayrı hesaplanabilir, ama bunlar bir matriste de gösterilebilir. $n$ boyutlu bir veri seti için $n \times n$'lik bir kovaryans matrisi oluşur (ekrandan, 00:35:00):

$$\mathrm{Cov} = \begin{pmatrix} \mathrm{cov}_{1,1} & \mathrm{cov}_{1,2} & \cdots & \mathrm{cov}_{1,n} \\ \mathrm{cov}_{2,1} & \mathrm{cov}_{2,2} & \cdots & \mathrm{cov}_{2,n} \\ \vdots & & & \vdots \\ \mathrm{cov}_{n,1} & \mathrm{cov}_{n,2} & \cdots & \mathrm{cov}_{n,n} \end{pmatrix}$$

Matrisin özellikleri:

- Kare bir matristir.
- Ana köşegen üzerindeki değerler ($\mathrm{cov}_{1,1}, \mathrm{cov}_{2,2}, \dots$) değişkenin kendi kendisiyle değişimini ifade eder; bunlar kovaryans değil varyanstır.
- Köşegen dışındaki değerler bir değişkenin diğer değişkenle değişimini gösterir.
- $\mathrm{cov}_{1,2} = \mathrm{cov}_{2,1}$ olduğu için simetrik bir matristir. Tutorialda da $\mathrm{cov}(a, b) = \mathrm{cov}(b, a)$ olduğu belirtiliyor ve üç değişkenli bir örnek matris gösteriliyor.

Tutorialda $n$ boyutlu bir veri setinden $\frac{n!}{(n-2)! \cdot 2}$ farklı kovaryans değeri hesaplanabileceği de yazıyor (ekrandan, 00:30:00).

### 3.4 Çalışma saati ve not örneği

Tutorialdaki basit iki boyutlu örnekte, aynı dersi alan 12 öğrencinin derse kaç saat çalıştığı (Hours, $H$) ve sınavdan kaç aldığı (Mark, $M$) verilmiştir (ekrandan, 00:35:00):

| Öğrenci | Saat (H) | Not (M) |
|---|---|---|
| 1 | 9 | 39 |
| 2 | 15 | 56 |
| 3 | 25 | 93 |
| 4 | 14 | 61 |
| 5 | 10 | 50 |
| 6 | 18 | 75 |
| 7 | 0 | 32 |
| 8 | 16 | 85 |
| 9 | 5 | 42 |
| 10 | 19 | 70 |
| 11 | 16 | 66 |
| 12 | 20 | 80 |

<!-- BELİRSİZ: Tablonun son satırı (20, 80) karede kısmen görünüyor. -->

Hoca bu basit örnekleri neden gösterdiğini şöyle açıkladı: ileride formüller akılda kalmayabilir, ama kavramların ne olduğu ve ne işe yaradığı bu basit örneklerle hatırlanır.

Sınıfın ortalama çalışma süresi yaklaşık 13,9 saat (hoca "13" dedi), ortalama notu yaklaşık 62,4'tür. Beklenti şudur: ortalamanın üstünde çalışan öğrenci ortalamanın üstünde not alır. Yani biri artarken diğeri de artar. Kovaryansın pozitif, negatif ya da sıfır çıkması bu konuda ipucu verir. Hoca birkaç satırı yorumladı:

- Birinci öğrenci 9 saat çalışmış (ortalamanın altı) ve 39 almış (ortalamanın altı); beklenen davranış.
- İkinci öğrenci 15 saat çalışmış (ortalamanın üstü) ama 56 almış (ortalamanın altı); beklentiye uymayan bir örnek.
- Üçüncü öğrenci 25 saat çalışmış ve 93 almış; ikisi de ortalamanın üstünde.
- Bir öğrenci hiç çalışmamış (0 saat) ve 32 almış.

Kovaryans hesabında her örneğin süresinin ortalamadan farkı ile notunun ortalamadan farkı çarpılır, çarpımlar toplanır ve ortalaması alınır. Tutorialda sonuç yaklaşık 104 bulunur. Kovaryansın pozitif çıkması iki değişken arasında pozitif yönde bir ilişki olduğunu, yani çalışma süresi arttıkça notun da arttığını gösterir. Negatif çıksaydı, popülasyonun genel eğiliminin biri artarken diğerinin azalması yönünde olduğunu gösterecekti.

> **Ders sonrası not:** Tablodaki 12 satırla $n-1 = 11$'e bölerek yapılan hesap büyük olasılıkla yaklaşık 122,9 verir; tutorialda geçen 104 değeriyle uyuşmuyor. İşaret (pozitif) ve yorum değişmez.

**Soru:** 104'ün bir üst sınırı var mı? Pozitif olduğu için ilişkinin pozitif olduğunu anlıyoruz, ama bu ilişkinin ne kadar güçlü olduğunu anlayabilir miyiz? Örneğin 104 yerine 1 çıksaydı ne derdik?
**Cevap:** Kovaryans bunu doğrudan vermez; normalizasyon gibi bazı işlemlerle bakılabilir. Derste kovaryansın sıfır, pozitif ya da negatif olması yorumlanacak. Büyüklük de önemlidir; değer 104 yerine 1-2 gibi küçük olsaydı ilişkinin o kadar güçlü olmadığını gösterirdi.

> **Ek bilgi (derste anlatılmadı):** Kovaryansı iki değişkenin standart sapmalarına bölmek Pearson korelasyon katsayısını verir: $r = \frac{\mathrm{cov}(X, Y)}{s_X \, s_Y}$. Bu değer -1 ile 1 arasındadır ve ilişkinin gücünü birimden bağımsız olarak gösterir.

## 4. Doğrusal cebir tekrarı: özdeğer ve özvektör

### 4.1 Matris-vektör çarpımı ve özvektör

Önce sıradan bir matris-vektör çarpımı hatırlatıldı (ekrandan, 00:45:00):

$$\begin{pmatrix} 2 & 3 \\ 2 & 1 \end{pmatrix} \times \begin{pmatrix} 1 \\ 3 \end{pmatrix} = \begin{pmatrix} 2 \cdot 1 + 3 \cdot 3 \\ 2 \cdot 1 + 1 \cdot 3 \end{pmatrix} = \begin{pmatrix} 11 \\ 5 \end{pmatrix}$$

Matrisin birinci satırı vektörle çarpılıp toplanınca 11, ikinci satırıyla 5 bulunur.

Sonra özel bir durum gösterildi:

$$\begin{pmatrix} 2 & 3 \\ 2 & 1 \end{pmatrix} \times \begin{pmatrix} 3 \\ 2 \end{pmatrix} = \begin{pmatrix} 2 \cdot 3 + 3 \cdot 2 \\ 2 \cdot 3 + 1 \cdot 2 \end{pmatrix} = \begin{pmatrix} 12 \\ 8 \end{pmatrix} = 4 \times \begin{pmatrix} 3 \\ 2 \end{pmatrix}$$

Sonuç vektörü, çarpılan vektörün 4 katı olarak yazılabiliyor. Yani $A u = \lambda u$ biçiminde bir ilişki var. Bu durumda $u$ vektörüne $A$ matrisinin özvektörü (eigenvector), $\lambda$'ya özdeğeri (eigenvalue) denir. Bu tanım yalnız kare (square) matrisler için geçerlidir. Tutorialdaki aynı sayfada, özvektörün bir katının (örneğin $2 \times (3, 2) = (6, 4)$) da özvektör olduğu gösteriliyor (ekrandan, 00:45:00).

### 4.2 Normalizasyon ve yön

Tutorialda bir vektörün uzunluğunun (magnitude, length) hesaplanıp her bileşenin bu uzunluğa bölünmesiyle vektörün birim vektöre normalize edilebileceği anlatılıyor. Hoca, öz nitelik birleştirmede vektörün yalnız yönünün (orientation) önemli olduğunu, büyüklüğünün önemli olmadığını vurguladı.

### 4.3 Karakteristik denklem

Özdeğer ve özvektör karakteristik denklemle hesaplanır. Hoca bunu beyaz tahtada iki boyutlu bir matris üzerinden gösterdi; üç ve daha büyük boyutlu matrislerde bu işin elle çok zaman alacağını söyledi.

$A u = \lambda u$ ifadesinde sağ taraf sola taşınırken, iki terimde de matris yapısı olsun diye $\lambda$ birim matrisle ($I$) çarpılır:

$$A u - \lambda I u = 0 \quad\Rightarrow\quad (A - \lambda I) u = 0$$

Sıfırdan farklı bir $u$ çözümü için $A - \lambda I$ matrisi tekildir (singular), yani determinantı sıfırdır:

$$\det(A - \lambda I) = 0$$

### 4.4 Örnek: 2x2 matrisin özdeğer ve özvektörleri

Tahtadaki örnek (ekrandan, 00:55:00):

$$A = \begin{pmatrix} 2 & 1 \\ 1 & 2 \end{pmatrix}, \quad u = ?, \quad \lambda = ?$$

$A$ matrisi $2 \times 2$ olduğu için iki özdeğer ve iki özvektör olacaktır; $3 \times 3$ olsaydı üç tane olacaktı.

Adım 1, özdeğerler:

$$A - \lambda I = \begin{pmatrix} 2 - \lambda & 1 \\ 1 & 2 - \lambda \end{pmatrix}$$

$$\det(A - \lambda I) = (2 - \lambda)^2 - 1 = 0 \quad\Rightarrow\quad \lambda^2 - 4\lambda + 3 = 0$$

Bu ikinci dereceden denklemin kökleri $\lambda_1 = 1$ ve $\lambda_2 = 3$'tür.

Adım 2, $\lambda_2 = 3$ için özvektör (ekrandan, 01:00:00):

$$\begin{pmatrix} 2 & 1 \\ 1 & 2 \end{pmatrix} \begin{pmatrix} x_2 \\ y_2 \end{pmatrix} = 3 \begin{pmatrix} x_2 \\ y_2 \end{pmatrix}$$

- Birinci satır: $2x_2 + y_2 = 3x_2 \Rightarrow y_2 = x_2$.
- İkinci satır: $x_2 + 2y_2 = 3y_2 \Rightarrow x_2 = y_2$.

İki denklem de aynı sonucu verir: $u_2$ vektörünün $x$ ve $y$ bileşenleri birbirine eşittir. Büyüklükle değil yalnız yönle ilgilenildiği için $u_2 = (1, 1)$ alınabilir; birim vektör isteniyorsa $u_2 = (1/\sqrt{2}, \; 1/\sqrt{2})$ yazılır.

Adım 3, $\lambda_1 = 1$ için özvektör: benzer işlemle $2x_1 + y_1 = x_1 \Rightarrow x_1 = -y_1$ bulunur (ara adım eklendi). Buradan $u_1 = (1, -1)$ alınır.

### 4.5 Özvektörlerin dikliği

Aradan sonra hoca bulunan iki vektörü koordinat düzleminde çizdi. $u_1 = (1, -1)$ orijinden sağ-aşağı yönde, $u_2 = (1, 1)$ sağ-yukarı yönde bir vektördür. İki vektör birbirine diktir: $u_1 \cdot u_2 = 1 \cdot 1 + (-1) \cdot 1 = 0$ (ara adım eklendi). Tutorialda da "bir matrisin bütün özvektörleri birbirine diktir" ifadesi geçiyor; hoca bu özelliği vurguladı.

> **Ek bilgi (derste anlatılmadı):** Özvektörlerin birbirine dik olması her kare matris için değil, simetrik matrisler için garanti edilir. Kovaryans matrisi simetrik olduğu için PCA'da bulunan özvektörler her zaman birbirine diktir.

Bu özellik PCA için önemlidir: bulunan özvektörler yeni bir koordinat sisteminin eksenleri olarak alınacaktır ve bir koordinat düzlemi ya da uzayı tanımlanacaksa eksenlerin birbirine dik olması gerekir.

### 4.6 Alıştırma: hangi vektörler özvektördür?

Tutorialdaki alıştırmada $3 \times 3$ bir kare matris ve beş aday vektör verilir; hangilerinin bu matrisin özvektörü olduğu ve karşılık gelen özdeğer sorulur (ekrandan, 01:20:00). Bilinmeyen bir vektörü baştan hesaplamak gerekmez; her aday için $A u$ hesaplanıp sonucun $\lambda u$ biçiminde yazılıp yazılamadığına bakılır. Soru ve çözümü Örnek Sorular bölümündedir. Bir öğrenci dördüncü vektörün sağladığını, özdeğerin 1 olduğunu söyledi; hoca doğruladı.

## 5. Temel bileşen analizi: iki boyutlu örnek

Bu matematikten sonra asıl konuya geçildi. Amaç, temel bileşen analiziyle öz nitelik birleştirme yapmaktır: verilmiş öz nitelik uzayındaki öz nitelikleri birleştirerek (compose ederek) yeni bir öz nitelik uzayı tanımlamak ve bütün veriyi bu yeni koordinat sistemine izdüşürmek (projection). Örnek önce iki boyutta yapıldı; sonra daha yüksek boyut tartışıldı. Tutorial yöntemi adım adım verir (ekrandan, 01:25:00).

### 5.1 Adım 1: veriyi al

Tutorialda iki öz nitelikli ($x$ ve $y$), 10 örnekli küçük bir veri seti kullanılır. İki boyut seçilmesinin nedeni her adımın grafikle gösterilebilmesidir.

### 5.2 Adım 2: ortalamayı çıkar

PCA'nın doğru çalışması için her boyuttan o boyutun ortalaması çıkarılır ("subtract the mean"). 10 örneğin $x$ ortalaması 1,81, $y$ ortalaması 1,91'dir (ekrandan, 01:30:00). Örneğin ilk örnek için $x$: $2{,}5 - 1{,}81 = 0{,}69$; $y$ için de $2{,}4$'ten $y$ ortalaması çıkarılır. Böylece "DataAdjust" adlı sıfır ortalamalı veri elde edilir.

Hoca bunun anlamını grafik üzerinde gösterdi: $x$ ortalaması ve $y$ ortalamasıyla bulunan nokta verinin merkezidir (center). Bütün örneklerden ortalama çıkarılınca bu merkez yeni koordinat düzleminin orijini olur. Merkezin sol altında kalan noktalar artık $x$'i ve $y$'si negatif olan bölgededir. 10 örnek genel olarak köşegen doğrultusunda uzanan elips biçimli bir alan içindedir (ekrandan, 01:30:00).

### 5.3 Adım 3: kovaryans matrisini hesapla

Veri iki boyutlu olduğu için kovaryans matrisi $2 \times 2$'dir. Ana köşegen varyansları gösterir; köşegen dışındaki iki değer simetriden dolayı birbirine eşittir.

### 5.4 Adım 4: özdeğer ve özvektörleri hesapla

$2 \times 2$ kovaryans matrisinin iki özdeğeri ($\lambda_1$, $\lambda_2$) ve iki özvektörü ($u_1$, $u_2$) hesaplanır. Tutorialda özvektörler yan yana yazılarak bir matris biçiminde ("eigenvectors") verilir. Derste okunan değerler: $\lambda_2 \approx 1{,}28$ ve büyük özdeğere ait özvektörün bileşenleri yaklaşık $0{,}67$ ve $0{,}73$ (ikisi de negatif işaretli).

> **Ders sonrası not:** Hoca küçük özdeğeri "0,49" diye okudu. Bu veri için büyük olasılıkla doğrusu yaklaşık 0,049'dur (python ile yeniden hesap: $\lambda \approx 0{,}0491$ ve $\lambda \approx 1{,}2840$). Büyük özdeğere ait birim özvektör yaklaşık $(0{,}678, \; 0{,}735)$ ya da işaretleri ters çevrilmiş halidir; yön aynıdır.

### 5.5 Adım 5: bileşen seçimi ve izdüşüm

"Choosing components and forming a feature vector" adımında bulunan özvektörler yeni koordinat düzleminin eksenleri olarak alınır ve veri bu düzleme izdüşürülür. Tutorialın grafiğinde ortalaması çıkarılmış veri ve iki özvektör çizgisi üst üste gösterilir (ekrandan, 01:35:00). Hoca grafik üzerinde orijinal $x$-$y$ eksenlerini ve verinin yayıldığı elipsi işaretledi.

Özdeğerlere bakınca $\lambda_2$'nin $\lambda_1$'den çok çok büyük olduğu görülür ($\lambda_2 \gg \lambda_1$). Büyük özdeğere ait $u_2$ vektörü, verinin dağılımının en fazla olduğu ekseni gösterir; grafikte köşegen doğrultusunda noktalı çizgiyle çizilmiş vektördür. $u_1$ ise ona dik olan diğer köşegendir.

Hoca izdüşümleri renkli çizgilerle gösterdi (ekrandan, 01:40:00). Örneklerin $u_2$ eksenine izdüşümleri uzun bir aralığa yayılır; aynı örneklerin $u_1$ eksenine izdüşümleri dar bir bölgede sıkışır. $u_2$ üzerindeki geniş yayılım veriyi daha iyi ayırt etmek anlamına gelir; $u_1$ üzerindeki sıkışık yayılım ise az bilgi taşır. Amaç veri indirgeme olduğu için yalnız $u_2$ eksenine alınan izdüşümü kullanmak daha doğrudur. Bu karar zaten özdeğerler hesaplandığında görülebilir.

> **Ek bilgi (derste anlatılmadı):** Büyük olasılıkla $\lambda_2 / (\lambda_1 + \lambda_2) \approx 1{,}284 / 1{,}333 \approx 0{,}96$'dır; yani tek bileşen toplam varyansın yaklaşık yüzde 96'sını açıklar. Bu, 6. bölümdeki 0,95 eşiğini tek bileşenin sağladığı anlamına gelir.

### 5.6 Dönüşüm matris çarpımı olarak

İzdüşüm bir matris çarpımıyla yazılır (ekrandan, 01:40:00):

$$[\text{Data Adjust}]_{10 \times 2} \cdot [u_1 \;\; u_2]_{2 \times 2} = [\text{Data Transform}]_{10 \times 2}$$

Ortalaması çıkarılmış veri 10 satır ve 2 sütundan oluşur. Özvektörler yan yana yazılarak $2 \times 2$ bir matris olur. Çarpımın sonucu yeni koordinat düzlemine dönüştürülmüş veridir; yine 10 satır, 2 sütundur. Birinci sütun $u_1$'e izdüşümü (projection on $u_1$), ikinci sütun $u_2$'ye izdüşümü (projection on $u_2$) gösterir (ekrandan, 01:45:00). İndirgeme yapılacaksa $\lambda_2 \gg \lambda_1$ olduğu için yalnız ikinci sütun, yani 10 satır 1 sütunluk veri tutulur. Böylece iki öz nitelik tek bir öz niteliğe düşürülür. $u_1$ ve $u_2$ bu verinin temel bileşenleridir; hangi eksenin veriyi ifade etmede daha anlamlı olduğuna özdeğerlere bakılarak karar verilir.

**Soru:** $x$ ve $y$ öz niteliklerini $u_2$ haline getirdikten sonra bu ikisini atıp artık $u_2$'yi mi kullanıyoruz?
**Cevap:** Evet, tam olarak bu yapılıyor. $x$-$y$ düzleminde 10 örnek, yani $10 \times 2$'lik bir matris vardı. Bunların $u_1$ ve $u_2$ vektörlerine izdüşümleri alınarak $10 \times 2$'lik dönüştürülmüş veri üretildi, ama yalnız bir sütunu kullanıldı. Hangi sütunun kullanılacağına özdeğere bakılarak karar verildi.

## 6. Çok boyutlu veride PCA ve bileşen sayısının seçimi

### 6.1 150 örnek, 4 öz nitelik

Hoca beyaz tahtada çok boyutlu bir örnek verdi: 150 örnekli ve 4 öz nitelikli bir veri seti, yani $150 \times 4$'lük bir veri matrisi. Adımlar:

- Adım 1: veri alınır.
- Adım 2: her öz niteliğin ortalaması alınır ve örneklerin değerlerinden çıkarılır; sıfır ortalamalı "adjust data" üretilir.
- Adım 3: bu verinin kovaryans matrisi hesaplanır.
- Adım 4: kovaryans matrisinin özdeğer ve özvektörleri hesaplanır.
- Adım 5: örnekler belli sayıda öz niteliğe indirgenir.

Hoca adım 2'de önce "$150 \times 2$" yazdı. Bir öğrenci ortalaması çıkarılmış verinin yine $150 \times 4$ olması gerektiğini söyledi; hoca doğruladı ve önceki iki boyutlu örnekte kaldığını belirterek düzeltti. Ortalama çıkarmak boyutu değiştirmez.

Kovaryans matrisinin boyutu sorulduğunda cevap $4 \times 4$ oldu: veri kaç boyutluysa kovaryans matrisi o boyutta kare bir matristir. Kaç özdeğer olacağı sorusunun cevabı da 4'tür: $\lambda_1, \lambda_2, \lambda_3, \lambda_4$ ve bunlarla ilişkili $u_1, u_2, u_3, u_4$ hesaplanır. Özdeğerlerin büyükten küçüğe sıralandığı varsayılır: $\lambda_1 > \lambda_2 > \lambda_3 > \lambda_4$ (ekrandan, 01:50:00).

### 6.2 Kaç bileşen seçilecek?

Kaç bileşen üzerine izdüşüm uygulanacağına karar verirken en büyük özdeğerin bütün özdeğerlerin toplamına oranı bir eşikle (örneğin 0,95) karşılaştırılır:

$$\frac{\lambda_1}{\lambda_1 + \lambda_2 + \lambda_3 + \lambda_4} \geq 0{,}95$$

- Bu koşul sağlanıyorsa 4 öz nitelik yerine yalnız $u_1$ vektörüne izdüşüm almak yeterlidir.
- Sağlanmıyorsa bir bileşen daha, yani ikinci en büyük özdeğer eklenir ve $\frac{\lambda_1 + \lambda_2}{\lambda_1 + \lambda_2 + \lambda_3 + \lambda_4} \geq 0{,}95$ koşuluna bakılır.

**Soru (sohbetten):** $\lambda_1$ ve $\lambda_2$'nin toplamı da 0,95'i sağlamasaydı $\lambda_3$ mü eklenir?
**Cevap:** Evet. İki bileşen de koşulu sağlamıyorsa üçüncüsünün katılması gerekir.

Hoca burada verinin dağılım biçimine de dikkat çekti. İki boyutlu örnekteki veri belirli bir eksende eliptik bir dağılım gösteriyordu; bu, o eksende daha yüksek bir varyans olduğunu gösterir. Dağılım daire biçiminde olsaydı doğrudan güçlü bir bileşen yakalanamayabilirdi.

### 6.3 İki bileşenle dönüşüm

Diyelim ki bir bileşen yetmedi, iki bileşen gerekti. Bu durumda (ekrandan, 01:55:00):

$$[\text{Adjust Data}]_{150 \times 4} \cdot [u_1 \;\; u_2]_{4 \times 2} = [\text{Transformed Data}]_{150 \times 2}$$

Ortalaması çıkarılmış matrisin her satırı (4 bileşenli bir örnek) önce $u_1$ ile çarpılır; $u_1$ de 4 bileşenli olduğu için bu çarpım tanımlıdır ve sonucun birinci sütunu üretilir. Aynı satır $u_2$ ile çarpılarak ikinci sütun üretilir. Böylece 4 boyutlu veri setindeki 150 örneğin 2 boyutlu yeni bir koordinat düzlemindeki hali elde edilir.

Bu işleme öz nitelik birleştirme (feature composition) denmesinin nedeni şudur: $u_1$ vektörünün içinde her öz nitelik için bir ağırlık vardır ve yeni öz nitelik, eski öz niteliklerin bu ağırlıklarla toplanmasıyla elde edilir. Yani öz nitelikler birleştirilir. Öte yandan 4 özvektörün hepsine değil, ayırt ediciliği en yüksek olan en değerli 2 tanesine izdüşüm alınır.

## 7. PCA'nın sınırlılığı: sınıf bilgisi ve LDA

### 7.1 PCA gözetimli mi, gözetimsiz mi?

Hoca öğrencilere PCA'nın gözetimli mi gözetimsiz mi olduğunu sordu. İşlemlerde sınıf etiketi kullanılmadı; bu yüzden PCA gözetimsiz (unsupervised) bir yöntemdir. Veride sınıf bilgisi olsa bile PCA onu kullanmaz.

### 7.2 PCA'nın işe yaradığı dağılım

Hoca beyaz tahtada iki boyutlu, sınıf etiketi olan ama PCA'da etiketi kullanılmayan bir veri çizdi (ekrandan, 02:00:00). Kırmızı sınıfa ait örnekler sağ üstte, yeşil sınıfa ait örnekler sol altta, köşegen boyunca uzanan bir dağılım oluşturuyordu. Değişimin en büyük olduğu yön bu köşegendir; PCA buna göre iki eksen üretir ve $\lambda_2 \gg \lambda_1$ olduğu için $u_2$'ye izdüşüm alınır. $u_2$ üzerinde yeşil ve kırmızı sınıfların izdüşümleri ayrı bölgelere düşer. Örneğin $u_2$ üzerinde bir noktayı 1 kabul edersek, $u_2$ değeri 1'den küçük olanların yeşil, büyük olanların kırmızı sınıfa ait olduğu kolayca söylenebilir. Bu veri PCA için çok uygundur.

### 7.3 PCA'nın yanılttığı dağılım

İkinci çizimde yine iki eksen ($u_1$, $u_2$) ve yine $\lambda_2 \gg \lambda_1$ vardı, ama kırmızı ve yeşil örnekler en büyük varyans yönüne paralel iki ayrı şerit halindeydi (ekrandan, 02:05:00). $u_1$ üzerine izdüşümler dar bir alanda, $u_2$ üzerine izdüşümler geniş bir alanda kalır; PCA bu yüzden $u_2$'yi seçer ve veriyi iki boyuttan bire indirir. Ancak $u_2$ üzerinde kırmızılar yeşillere, yeşiller kırmızılara karışır: bir kırmızı, bir yeşil, bir kırmızı, bir yeşil. $u_2$ üzerinde bir noktadan bölüp "buradan sonrası kırmızı, öncesi yeşil" denemez; sınıfları ayırt etmek imkansız hale gelir. Bu örnekte sınıf bilgisi kullanılsaydı $u_1$'e izdüşüm almak kırmızıları yeşillerden ayırmayı mümkün kılacaktı.

Sonuç: sınıf bilgisi varken PCA bazen olumsuz bir yöne götürebilir. Öz nitelik sayısı azalır, ama sınıflar artık ayırt edilemez hale gelebilir. PCA ile yapılan öz nitelik indirgemesi sınıflama performansı açısından her zaman iyi sonuç vermez.

> **Hocanın vurgusu:** Öz nitelik indirgeme yaparken (ister PCA, ister öz nitelik seçimi) önce veriyi hiç indirgemeden bir sınıflama modeline verip doğruluk ve hız açısından performansa bakın. Sonra indirgenmiş veriyle aynı işlemi tekrarlayın. Tüm veriyle elde edilen başarı belirgin biçimde daha iyiyse, indirgeme sorun yaratıyor olabilir; bu durumda mevcut bütün öz niteliklerle çalışmak daha doğrudur.

### 7.4 Doğrusal ayırtaç analizi (LDA)

Sınıf bilgisi varsa PCA yerine doğrusal ayırtaç analizi (Linear Discriminant Analysis, LDA) kullanmak çok daha akıllıcadır (ekrandan, 02:15:00). LDA, eksenleri sınıf bilgisini kullanarak belirlediği için PCA'ya göre daha başarılı olur. LDA'nın asıl kullanım amacı sınıflamaya yardımcı olmaktır: sınıf etiketi bilinen veriyle yeni bir koordinat düzlemi oluşturur ve bir sınıflama modeli de üretir. LDA'nın sonucunda belli bir eşik konarak kırmızı sınıf yeşil sınıftan ayırt edilebilir. Hoca LDA'yı öğrencilerin kendilerinin de araştırmasını önerdi.

## 8. Alıştırma: Iris veri seti

Dersin sonunda, ödev olarak teslim edilmesi beklenmeyen bir alıştırma önerildi. Python, Matlab ya da başka bir platformda, derste anlatılan bütün adımlar uygulanarak bir veri setinin öz nitelik sayısı ikiye düşürülecek ve sonuç sınıf etiketleriyle birlikte düzlemde çizdirilecek. İki boyuta indirgenince örneklerin dağılımı düzlemde görülebilir.

Önerilen veri UCI veri deposundaki klasik Iris (süsen çiçeği) veri setidir:

- 150 örnek (number of instances) ve 4 öz nitelik (number of attributes),
- Öz nitelikler: çanak yaprağının (sepal) boyu ve eni, taç yaprağının (petal) boyu ve eni, santimetre cinsinden,
- Beşinci sütun sınıf etiketidir; üç sınıf vardır: Iris setosa, Iris versicolor, Iris virginica,
- Veride eksik değer yoktur.

Hoca PCA için hazır fonksiyonlar bulunduğunu, ama derste öğretilen adımları kendileri uygularlarsa yapılan işin ne olduğunu ve ne işe yaradığını daha iyi anlayacaklarını söyledi.

## 9. Örnek Sorular

**Soru 1** (derste sözlü, 00:17:30): $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$ dizilerinin ortalamaları aynıdır. İki dizi arasındaki fark nedir, nasıl ölçülür?

> **Çözüm (derste verildi):** İki dizinin de ortalaması 10'dur. Fark yayılımdadır: birinci dizi 0-20, ikinci dizi 8-12 aralığına yayılmıştır. Yayılım standart sapmayla ölçülür: birinci dizi için $s \approx 8{,}33$, ikinci dizi için $s \approx 1{,}83$ (varyanslar yaklaşık 69,33 ve 3,33).

**Soru 2** (derste sözlü, 00:30:14): $m$ örnek ve $n$ öz nitelikli bir veri setinde $i$. ve $j$. öz nitelik arasındaki kovaryansın formülünü yazın.

> **Çözüm (derste verildi):** $\mathrm{cov}_{i,j} = \frac{\sum_{k=1}^{m} (x_{k,i} - \bar{x}_i)(x_{k,j} - \bar{x}_j)}{m - 1}$. Toplam bütün örnekler üzerinden ($k = 1, \dots, m$) alınır; $\bar{x}_i$, $i$. sütunun ortalamasıdır.

**Soru 3** (ekrandan, 01:20:00): Aşağıdaki kare matris için verilen vektörlerden hangilerinin bu matrisin özvektörü olduğunu bulun ve karşılık gelen özdeğeri verin.

$$A = \begin{pmatrix} 3 & 0 & 1 \\ -4 & 1 & 2 \\ -6 & 0 & -2 \end{pmatrix}, \quad u \in \left\{ \begin{pmatrix} 2 \\ 2 \\ -1 \end{pmatrix}, \begin{pmatrix} -1 \\ 0 \\ 2 \end{pmatrix}, \begin{pmatrix} -1 \\ 1 \\ 3 \end{pmatrix}, \begin{pmatrix} 0 \\ 1 \\ 0 \end{pmatrix}, \begin{pmatrix} 3 \\ 2 \\ 1 \end{pmatrix} \right\}$$

> **Çözüm (derste cevap verildi, ara adımlar eklendi ve python ile doğrulandı):** Her aday için $A u$ hesaplanır:
>
> - $A (2, 2, -1)^T = (5, -8, -10)^T$; $(2, 2, -1)$'in katı değil.
> - $A (-1, 0, 2)^T = (-1, 8, 2)^T$; katı değil.
> - $A (-1, 1, 3)^T = (0, 11, 0)^T$; katı değil.
> - $A (0, 1, 0)^T = (0, 1, 0)^T = 1 \cdot (0, 1, 0)^T$; özvektördür, $\lambda = 1$.
> - $A (3, 2, 1)^T = (10, -8, -20)^T$; katı değil.
>
> Yalnız dördüncü vektör $(0, 1, 0)$ özvektördür ve özdeğeri 1'dir. Derste de bir öğrenci bu cevabı verdi, hoca doğruladı.

**Soru 4** (derste sözlü, 01:47:43): 150 örnekli, 4 öz nitelikli bir veri setine PCA uygulanıyor. Ortalaması çıkarılmış veri, kovaryans matrisi kaç boyutludur? Kaç özdeğer bulunur?

> **Çözüm (derste verildi):** Ortalaması çıkarılmış veri yine $150 \times 4$'tür. Kovaryans matrisi $4 \times 4$'tür. 4 özdeğer ve 4 özvektör bulunur. İki bileşen seçilirse dönüştürülmüş veri $150 \times 4$ ile $4 \times 2$'nin çarpımı olarak $150 \times 2$ olur.

**Soru 5** (derste sözlü, 01:58:00): Temel bileşen analizi gözetimli bir yöntem midir, gözetimsiz mi?

> **Çözüm (derste verildi):** Gözetimsizdir. Hiçbir adımda sınıf etiketi kullanılmaz; veride sınıf bilgisi olsa bile PCA onu kullanmaz. Bu yüzden en büyük varyans yönü sınıfları ayırmayan bir yön olabilir.

**Soru 6** (derste sözlü, 02:14:07): Iris veri setinin (150 örnek, 4 öz nitelik, 3 sınıf) öz nitelik sayısını derste anlatılan PCA adımlarıyla ikiye indirin ve sonucu sınıf etiketleriyle düzlemde çizdirin.

> **Çözüm (derste verilmedi):** Adımlar: (1) ilk dört sütunu $150 \times 4$ matris olarak al; (2) her sütundan ortalamasını çıkar; (3) $4 \times 4$ kovaryans matrisini hesapla; (4) özdeğer ve özvektörleri bul, özdeğerleri büyükten küçüğe sırala; (5) en büyük iki özdeğere ait özvektörleri $4 \times 2$ matris yap ve ortalaması çıkarılmış veriyle çarp; $150 \times 2$ sonucun iki sütununu eksen alıp her noktayı sınıfına göre renklendirerek çiz. Aşağıdaki numpy fonksiyonu bu adımları uygular; Iris verisi yerelde bulunmadığı için Iris ile çalıştırılmadı, yalnız tutorialdaki iki boyutlu örnek veriyle denendi (özdeğerler yaklaşık 1,284 ve 0,049; 0,95 eşiğiyle $k = 1$).
>
> ```python
> import numpy as np
>
> def pca(X, esik=0.95):
>     D = X - X.mean(axis=0)              # Adım 2: ortalamayı çıkar
>     C = np.cov(D, rowvar=False)         # Adım 3: kovaryans matrisi
>     w, V = np.linalg.eigh(C)            # Adım 4: özdeğer, özvektör
>     sira = np.argsort(w)[::-1]
>     w, V = w[sira], V[:, sira]
>     oran = np.cumsum(w) / w.sum()       # Adım 5: bileşen sayısı
>     k = int(np.searchsorted(oran, esik) + 1)
>     return D @ V[:, :k], w, k
> ```
>
> Alıştırmada iki bileşen istendiği için $k$ yerine doğrudan 2 kullanılabilir: `D @ V[:, :2]`.

## Dersin Toparlaması

Bu derste öz nitelik indirgemenin ikinci kolu olan öz nitelik birleştirme, temel bileşen analiziyle anlatıldı. Önce gerekli istatistik (ortalama, standart sapma, varyans, kovaryans ve kovaryans matrisi) ve doğrusal cebir (özdeğer, özvektör, karakteristik denklem, özvektörlerin dikliği) tekrar edildi; hoca bu kavramların formülden çok anlamlarıyla akılda tutulmasını istedi. Ardından PCA beş adımda uygulandı: veriyi al, ortalamayı çıkar, kovaryans matrisini hesapla, özdeğer ve özvektörleri bul, en büyük özdeğerlere ait bileşenleri seçip veriyi bunlara izdüşür. Bileşen sayısı, seçilen özdeğerlerin toplam içindeki oranının 0,95 gibi bir eşiği geçmesine göre belirlenir.

Dersin sonunda PCA'nın gözetimsiz olduğu, bu yüzden sınıf ayrımını bozabileceği iki çizimle gösterildi. İndirgemenin sonucunun her zaman tüm veriyle elde edilen sınıflama başarısıyla karşılaştırılması gerektiği vurgulandı. Sınıf etiketi varsa LDA'nın daha uygun olduğu belirtildi ve Iris veri setiyle PCA alıştırması önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
