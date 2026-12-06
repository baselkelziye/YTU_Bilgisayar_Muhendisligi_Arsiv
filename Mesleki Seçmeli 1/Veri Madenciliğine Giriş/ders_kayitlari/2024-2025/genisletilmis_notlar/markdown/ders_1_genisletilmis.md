# Ders 1 Genişletilmiş Notu: Temel Bileşen Analizi (PCA): Varyans, Kovaryans, Özdeğer ve Özvektör

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri Azaltma Akışında Neredeyiz?
- 2. İstatistik Temelleri: Ortalama, Standart Sapma, Varyans
- 3. Kovaryans
- 4. Çok Boyutlu Veri, Ortalama Vektörü ve Kovaryans Matrisi
- 5. Özdeğer ve Özvektör
- 6. Temel Bileşen Analizinin Adımları
- 7. Özdeğer Oranı, İzdüşüm ve Boyut İndirgeme
- 8. Genel Durum: Kaç Bileşen Tutulmalı?
- Örnek Sorular

## 1. Veri Azaltma Akışında Neredeyiz?

Ders, önceki haftalarda işlenen veri azaltma (data reduction) konusunun kısa bir özetiyle başladı. Veri madenciliği süreçlerinde amaç, veriyi gereksiz bilgiden arındırıp yalnız bizi hedefe götürecek parametrelerle çalışmaktır. Bu hem kurulacak modelin karmaşıklığını hem de çalışma süresini azaltır. Bu yüzden veri azaltma işlemlerinin yapılması gerekir.

Hoca akışı tahtada bir ağaç olarak çizdi (ekrandan, 00:10:00):

```text
Data Reduction
├── Feature Reduction
│   ├── Feature Selection
│   │   ├── Supervised    -> Mean and Variance (TEST)
│   │   └── Unsupervised  -> Feature ranking by using Entropy
│   └── Feature Composition   (bu dersin konusu: PCA)
├── Sample Reduction
└── Value Reduction
    └── Feature Discretization
```

(Alt dallardaki "Mean and Variance", "TEST" ve "Feature ranking by using Entropy" notları ekrandan, 00:15:00.)

Önceki derslerde öz nitelik azaltmaya öz nitelik seçimiyle (feature selection) başlanmıştı. Denetimli (supervised) tarafta her sınıf için ayrı ayrı ortalama ve varyans hesaplanıp bir test denklemi yazılmış; belli bir eşiğin üstünde kalan öz nitelikler tutulmuş, altında kalanlar listeden silinmişti. Denetimsiz (unsupervised) tarafta ise hiç sınıf etiketi olmayan veride entropi kullanılarak öz nitelikler sıralanmıştı (feature ranking). Değer azaltma (value reduction) kısmında da öz nitelik ayrıklaştırma (feature discretization) ele alınmış, veriyi belli aralıklara dönüştürmek için ChiMerge tekniği görülmüştü.

Bu derste anlatılan konu öz nitelik birleştirme (feature composition) işlemidir. Amaç yine öz nitelik sayısını azaltmaktır. Fark şudur: öz nitelik sayısı mevcut öz nitelik uzayında azaltılmaz; yeni bir koordinat düzlemi (uzayı) tanımlanır ve azaltma bu yeni uzayda yapılır. Bunun için Temel Bileşen Analizi (Principal Component Analysis, PCA) kullanılır.

Ders, PCA üzerine yazılmış İngilizce bir öğretici doküman üzerinden ilerledi. Hoca dokümanın eski olduğunu ama tekniğin aynı kaldığını, konuyu çok sade anlattığını söyledi. Doküman PCA'dan önce iki matematik konusunu hatırlatıyor: istatistik (varyans ve kovaryans) ve matris cebiri (özdeğer ve özvektör).

## 2. İstatistik Temelleri: Ortalama, Standart Sapma, Varyans

### 2.1 Ortalama

İstatistikte en çok kullanılan iki temel parametre ortalama ve standart sapmadır. Elimizde bir sayı dizisi varsa, onu temsil etmek için önce ortalamasını hesaplayabiliriz. Dokümandaki formül (ekrandan, 00:20:00):

$$\bar{X} = \frac{\sum_{i=1}^{n} X_i}{n}$$

Yani dizinin bütün elemanları toplanır ve eleman sayısı $n$'e bölünür. Ancak ortalama, verinin orta noktası dışında pek bir şey söylemez. Doküman bunu, ortalaması tam olarak aynı (10) olan ama açıkça farklı iki veri setiyle gösterir (ekrandan, 00:20:00).

### 2.2 Standart sapma

İki dizi şunlardır: $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$. Veriye baktığımızda ilk dikkatimizi çeken şey, birinci dizinin 0 ile 20 arasında çok geniş bir aralıkta değişmesi, ikinci dizinin ise oldukça dar bir aralıkta kalmasıdır. Gözle yaptığımız bu değerlendirmeyi istatistikte sayısal olarak veren parametre standart sapmadır:

$$s = \sqrt{\frac{\sum_{i=1}^{n}(X_i-\bar{X})^2}{n-1}}$$

Dizinin her elemanından ortalama çıkarılır, farkların kareleri alınıp toplanır, $n-1$'e bölünür (bu varyanstır) ve karekök alınır.

> **Hocanın vurgusu:** Standart sapma ve varyans hesaplarken bir popülasyonun tamamıyla değil, bir örneklem (sample) ile çalışıyoruz. Bu yüzden kesrin altında $n$ değil $n-1$ olacak.

Doküman hesabı tablo hâlinde adım adım gösteriyor:

| Dizi | $X-\bar{X}$ | $(X-\bar{X})^2$ | Toplam | $\div(n-1)$ | $s$ |
|---|---|---|---|---|---|
| $[0,8,12,20]$ | $-10,-2,2,10$ | $100,4,4,100$ | 208 | 69.33 | 8.33 |
| $[8,9,11,12]$ | $-2,-1,1,2$ | $4,1,1,4$ | 10 | 3.33 | 1.83 |

(Ara adımlar python ile doğrulandı.) Böylece ortalamaları aynı olan iki dizi, standart sapma sayesinde birbiriyle karşılaştırılabilir hâle gelir.

> **Ders sonrası not:** Derste sonuçlar 8.32 ve 1.82 olarak okundu. Python ile hesaplanan değerler 8.3267 ve 1.8257'dir; yuvarlanınca 8.33 ve 1.83 olur.

### 2.3 Varyans

Standart sapma formülünde karekök alınmazsa varyans ($s^2$) elde edilir:

$$s^2 = \frac{\sum_{i=1}^{n}(X_i-\bar{X})^2}{n-1}$$

## 3. Kovaryans

### 3.1 Tanım ve yorum

Ortalama ve standart sapma tek boyutlu ölçülerdir. Elimizdeki veri setinde birden fazla öz nitelik varsa, yani çok boyutlu bir veri setimiz varsa, öz nitelikler arasındaki ilişkiyi görmek için kovaryans kullanılır. Veri madenciliğinde "öz nitelik" dediğimiz her parametre istatistikte "değişken" olarak adlandırılır. İki farklı ölçüm (değişken) varsa iki boyutlu bir veri setimiz vardır ve bu değişkenlerin birlikte nasıl değiştiğini ölçmek için kovaryanstan yararlanılır: birinci değişken artarken ikinci değişkenin de artıp artmadığına ya da azalıp azalmadığına bakılır.

- Kovaryans pozitifse, bir değişken artarken diğeri de aynı yönde artar.
- Kovaryans negatifse, biri artarken diğeri azalır.

### 3.2 Formül

Kovaryans her zaman iki değişken ($X$ ve $Y$) arasında ölçülür:

$$\mathrm{cov}(X,Y) = \frac{\sum_{i=1}^{n}(X_i-\bar{X})(Y_i-\bar{Y})}{n-1}$$

Her $X_i$'den $\bar{X}$, her $Y_i$'den $\bar{Y}$ çıkarılır, iki fark çarpılır, çarpımlar toplanır ve $n-1$'e bölünür. Formül varyans formülüne çok benzer. Doküman varyansı da $var(X) = \frac{\sum (X_i-\bar{X})(X_i-\bar{X})}{n-1}$ biçiminde yazar (ekrandan, 00:25:00): varyans, bir değişkenin kendi kendisiyle olan ilişkisidir; kovaryans ise iki farklı değişkenin birbiriyle olan değişim ilişkisidir. Değişken sayısı 3 olduğunda üç değişkenin ikişer ikişer ilişkisine bakılır; bu yüzden kovaryanslar bir matrise yerleştirilir (Bölüm 4).

### 3.3 Sayısal örnek: çalışma saati ve sınav notu

Dokümandaki küçük veri setinde iki değişken vardır: aynı dersi alan 12 öğrencinin bir sınav için kaç saat çalıştığı (Hours, $H$) ve sınavdan aldığı not (Mark, $M$) (ekrandan, 00:30:00).

| Öğrenci | $H$ | $M$ |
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
| Toplam | 167 | 749 |
| Ortalama | 13.92 | 62.42 |

Hoca örneği öğrenci öğrenci yorumladı:

- Birinci öğrenci sınıf ortalamasından az çalışmış (9 saat); notunun da sınıf ortalamasından düşük olması beklenir ve gerçekten 39 almış. İki değişken aynı yönde değişiyor.
- İkinci öğrenci 15 saat çalışmış, yani ortalamanın biraz üstünde, ama 56 almış, ortalamanın altında. Bu öğrenci kurala uymayan bir istisnadır; veri setinin çoğunluğunun kurala uyması beklenir.
- Üçüncü öğrenci 25 saat çalışmış ve 93 almış. "Daha çok çalışan daha yüksek not alır" kuralı burada da işliyor.

Kovaryans hesabında tablonun yeni sütunlarına $H_i-\bar{H}$, $M_i-\bar{M}$ ve bunların çarpımı yazılır. İlk satır (ekrandan, 00:30:00):

$$H_1-\bar{H} = 9-13.92 = -4.92,\quad M_1-\bar{M} = 39-62.42 = -23.42,\quad (-4.92)(-23.42) = 115.23$$

İki fark da negatif olduğu için çarpım pozitiftir. Ortalamanın üstünde çalışıp üstünde not alanlarda da iki fark pozitif olduğundan çarpım yine pozitif çıkar. Toplamda çarpımların çoğu pozitif olduğu için kovaryans pozitif çıkar; bu, iki değişkenin uyumlu değiştiğini gösterir: biri artarken diğeri de artar, biri azalırken diğeri de azalır.

> **Ders sonrası not:** Derste dokümana dayanarak kovaryans yaklaşık 104 olarak söylendi. Ekrandaki tablo değerleriyle python'da hesaplanan çarpımlar toplamı yaklaşık 1352.42, kovaryans ise $1352.42/11 \approx 122.95$ çıkıyor. 104 değeri büyük olasılıkla dokümandaki bir hesap hatasıdır. Kovaryansın pozitif olduğu ve iki değişkenin aynı yönde değiştiği yorumu değişmez.

## 4. Çok Boyutlu Veri, Ortalama Vektörü ve Kovaryans Matrisi

### 4.1 Veri matrisi

Hoca, kovaryans kavramını veri madenciliğinde kullandığımız biçime taşımak için tahtada genel bir veri matrisi yazdı (ekrandan, 00:35:00). $m$ boyutlu (m dimension) bir $X$ veri setinde $n$ örnek (sample) ve $m$ öz nitelik vardır:

$$X = \begin{bmatrix} x_{1,1} & x_{1,2} & \cdots & x_{1,m} \\ x_{2,1} & x_{2,2} & \cdots & x_{2,m} \\ \vdots & & & \vdots \\ x_{n,1} & x_{n,2} & \cdots & x_{n,m} \end{bmatrix}$$

Burada $x_{i,j}$, $i$. örneğin $j$. öz niteliğidir.

### 4.2 Ortalama vektörü ve varyans

Matriste dikey doğrultuda, yani her sütun boyunca ortalama alınırsa ortalama vektörü (mean vector) elde edilir (ekrandan, 00:40:00):

$$\bar{x} = [\bar{x}_1, \bar{x}_2, \dots, \bar{x}_m], \qquad \bar{x}_1 = \frac{\sum_{i=1}^{n} x_{i,1}}{n}$$

$\bar{x}_1$, birinci değişkenin (Var 1) ortalamasıdır; birinci sütundaki değerler üst üste toplanıp $n$'e bölünür. $\bar{x}_2$ için aynı işlem ikinci sütunda yapılır. Benzer biçimde her değişkenin varyansı hesaplanır:

$$s_1^2 = \frac{\sum_{i=1}^{n}(x_{i,1}-\bar{x}_1)^2}{n-1}$$

### 4.3 Kovaryans matrisi

$m$ boyutlu veri setinin kovaryansı bir matrisle ifade edilir (ekrandan, 00:45:00). Kovaryans matrisi öz nitelik (değişken) sayısı kadar, yani $m\times m$ olmak zorundadır:

$$\mathrm{Cov} = \begin{bmatrix} s_1^2 & \mathrm{cov}(1,2) & \cdots & \mathrm{cov}(1,m) \\ \mathrm{cov}(2,1) & s_2^2 & \cdots & \mathrm{cov}(2,m) \\ \vdots & & \ddots & \vdots \\ \mathrm{cov}(m,1) & \cdots & & s_m^2 \end{bmatrix}_{m\times m}$$

Ana köşegendeki değerler değişkenlerin varyanslarıdır. Köşegen dışındaki elemanlar iki değişken arasındaki kovaryanstır; örneğin birinci ve ikinci değişken için:

$$\mathrm{cov}(1,2) = \frac{\sum_{i=1}^{n}(x_{i,1}-\bar{x}_1)(x_{i,2}-\bar{x}_2)}{n-1}$$

İki değişkenin ortalamalarından farkları çarpılır, üst üste toplanır ve $n-1$'e bölünür. $\mathrm{cov}(1,2) = \mathrm{cov}(2,1)$ olduğu için kovaryans matrisi simetriktir.

Dokümanda üç değişkenli ($x, y, z$) bir veri için $3\times 3$ kovaryans matrisi de verilir. Ana köşegendeki $\mathrm{cov}(x,x)$, $\mathrm{cov}(y,y)$, $\mathrm{cov}(z,z)$ değerleri varyanslardır; diğer gözlere çiftler arası kovaryanslar yerleştirilir.

## 5. Özdeğer ve Özvektör

Aradan sonra ikinci matematik konusu olan lineer cebire, özdeğer ve özvektöre geçildi. Hoca bunların önceki derslerde öğrenildiğini, burada yalnız PCA'ya hazırlık için kısa bir hatırlatma yapılacağını söyledi.

### 5.1 Matris-vektör çarpımı ve tanım

Dokümanda $2\times 2$ bir kare matris bir vektörle çarpılıyor: matrisin her satırı vektörün değerleriyle çarpılıp toplanarak sonuç vektörü bulunuyor. İkinci örnekte çarpımın sonucu, çarpılan vektörün belli bir katsayıyla çarpımı olarak yazılabiliyor. Hoca bunu tahtada şöyle yazdı:

$$A = \begin{bmatrix}2 & 3\\ 2 & 1\end{bmatrix}, \qquad u = \begin{bmatrix}3\\ 2\end{bmatrix}$$

$$A u = \begin{bmatrix}2\cdot 3 + 3\cdot 2\\ 2\cdot 3 + 1\cdot 2\end{bmatrix} = \begin{bmatrix}12\\ 8\end{bmatrix} = 4\begin{bmatrix}3\\ 2\end{bmatrix}$$

Bir $A$ matrisi için

$$A u = \lambda u$$

eşitliğini sağlayan bir $u$ vektörü ve $\lambda$ katsayısı bulunabiliyorsa, $u$ bu matrise özgü özvektör (eigenvector), $\lambda$ ise özdeğerdir (eigenvalue). Örnekte $\lambda = 4$'tür. Hoca gösterim kuralını da hatırlattı: matrisler büyük harfle, vektörler küçük harfle gösterilir.

### 5.2 Karakteristik denklem

Özdeğeri hesaplamak için eşitliğin sağ tarafı sola geçirilir. Bunu matris işlemi olarak yazabilmek için $\lambda$ birim matrisle (identity matrix, $I$) çarpılır (ekrandan, 01:10:00):

$$A u - \lambda I u = 0 \quad\Rightarrow\quad (A - \lambda I)\,u = 0$$

Sıfır olmayan bir $u$ bulunabilmesi için $A-\lambda I$ matrisinin determinantı sıfır olmalıdır:

$$\det(A - \lambda I) = 0$$

### 5.3 Sayısal örnek

Yeni bir örnek: $A = \begin{bmatrix}2 & 1\\ 1 & 2\end{bmatrix}$. Bu matris kare olmak zorundadır; ayrıca simetriktir.

$$\det\left(\begin{bmatrix}2 & 1\\ 1 & 2\end{bmatrix} - \lambda\begin{bmatrix}1 & 0\\ 0 & 1\end{bmatrix}\right) = \det\begin{bmatrix}2-\lambda & 1\\ 1 & 2-\lambda\end{bmatrix} = (2-\lambda)^2 - 1 = 0$$

İkinci dereceden denklemin kökleri: $2-\lambda = \pm 1$, yani $\lambda_1 = 3$, $\lambda_2 = 1$ (ekrandan, 01:15:00). Her özdeğer için bir özvektör vardır: $\lambda_1$ için $u_1$, $\lambda_2$ için $u_2$.

**$\lambda_1 = 3$ için:** $u_1 = (x_1, y_1)$ olsun.

$$\begin{bmatrix}2 & 1\\ 1 & 2\end{bmatrix}\begin{bmatrix}x_1\\ y_1\end{bmatrix} = 3\begin{bmatrix}x_1\\ y_1\end{bmatrix}$$

Birinci satır: $2x_1 + y_1 = 3x_1$. İkinci satır: $x_1 + 2y_1 = 3y_1$. İkisinden de $x_1 = y_1$ çıkar. Sayısal bir sonuç bulunmadı, yalnız eşitlik bulundu. Bu yeterlidir, çünkü özvektörün yalnız yönelimiyle (direction) ilgileniyoruz; uzunluğunu (magnitude, length) hesaplamıyoruz. Bu yüzden $u_1 = (1, 1)$ yazılabilir.

**$\lambda_2 = 1$ için:** $u_2 = (x_2, y_2)$ olsun.

$$2x_2 + y_2 = x_2, \qquad x_2 + 2y_2 = y_2$$

Buradan $x_2 = -y_2$ çıkar: $x$ değeri 1 ise $y$ değeri $-1$'dir, yani $u_2 = (1, -1)$.

(Python ile doğrulandı: özdeğerler 3 ve 1; birim özvektörler $(0.707, 0.707)$ ve $(0.707, -0.707)$ ile aynı doğrultudadır.)

> **Hocanın vurgusu:** Burada yalnız yönelimleri kullanacağız. PCA'de bu vektörlerin her biri, veriyi taşıyacağımız yeni koordinat düzleminin bir eksenini tanımlar.

## 6. Temel Bileşen Analizinin Adımları

Hoca ardından dokümandaki PCA bölümüne döndü ve adımları sırayla izledi.

**Adım 1: Veriyi al (Get some data).** İşlemlerin kolay izlenmesi için iki boyutlu bir veri seti kullanılır: 10 örnek, 2 değişken ($x$, $y$).

**Adım 2: Ortalamayı çıkar (Subtract the mean).** Her öz niteliğin ortalaması hesaplanır ve o sütundaki her değerden çıkarılır. Böylece sıfır ortalamalı "Data Adjust" verisi elde edilir. Dokümandaki grafiklerde önce orijinal veri gösterilir: 10 nokta belli bir bölgede, sağ yukarı doğru eğilimli bir dağılımla yer alır ve orijin bu bölgenin dışındadır. Ortalama çıkarıldıktan sonra noktalar orijin etrafına toplanır (ekrandan, 01:25:00).

<!-- BELİRSİZ: 10 örneklik veri tablosu ve Data Adjust tablosu ekranda gösterildi (01:22 civarı), ancak elde bu ana ait kare yok; sayısal değerler nota alınmadı. -->

**Adım 3: Kovaryans matrisini hesapla (Calculate the covariance matrix).** 10 satır, 2 sütunluk veri için $2\times 2$ kovaryans matrisi hesaplanır. $(1,1)$ gözünde birinci değişkenin varyansı, $(2,2)$ gözünde ikinci değişkenin varyansı, $(1,2)$ ve $(2,1)$ gözlerinde iki değişken arasındaki kovaryans bulunur; matris simetriktir.

<!-- BELİRSİZ: kovaryans matrisinin sayısal değerleri ekranda gösterildi (01:26 civarı), ancak elde bu ana ait kare yok. -->

**Adım 4: Kovaryans matrisinin özdeğer ve özvektörlerini hesapla (Calculate the eigenvectors and eigenvalues of the covariance matrix).** Kovaryans matrisi kare olduğu için Bölüm 5'teki gibi önce özdeğerler, sonra özvektörler bulunur. $2\times 2$ bir matrisin iki özdeğeri ve iki özvektörü vardır. Dokümandaki değerler (ekrandan, 01:30:00):

$$\lambda_1 = 0.0490833989, \qquad \lambda_2 = 1.28402771$$

Özvektörler iki sütunlu bir matris olarak yazılmıştır: birinci sütun $\lambda_1$'e, ikinci sütun $\lambda_2$'ye ait özvektördür. Hocanın okuduğu değerler:

$$u_1 \approx \begin{bmatrix}-0.735\\ 0.678\end{bmatrix}, \qquad u_2 \approx \begin{bmatrix}0.678\\ 0.735\end{bmatrix}$$

Doküman bu özvektörlerin birim özvektör olduğunu, yani uzunluklarının 1 olduğunu belirtir; PCA için bu önemlidir ve matematik paketlerinin çoğu özvektörleri zaten birim uzunlukta verir (ekrandan, 01:30:00).

<!-- BELİRSİZ: ekrandaki dokümanda özvektör değerlerinin üzerine daire çizildiği için bazı eksi işaretleri seçilemiyor; değerler hocanın okuduğu biçimde yazıldı. Özvektörün işareti keyfîdir, ters işaretli vektör aynı ekseni tanımlar. -->

> **Ek bilgi (derste anlatılmadı):** Bir özvektörün $-1$ ile çarpılmış hâli de aynı özdeğere ait bir özvektördür, çünkü $A(-u) = \lambda(-u)$ sağlanır. Bu yüzden farklı yazılım ya da kaynaklarda özvektörlerin işaretleri farklı görünebilir; tanımladıkları eksen aynıdır. Simetrik bir matrisin (kovaryans matrisi gibi) farklı özdeğerlere ait özvektörleri birbirine diktir.

**Adım 5:** Özvektörler yeni koordinat eksenleri olarak kullanılır ve veri bu eksenlere izdüşürülür; hangi eksenlerin tutulacağına özdeğerlere bakarak karar verilir. Bu adım bir sonraki bölümde anlatılıyor.

## 7. Özdeğer Oranı, İzdüşüm ve Boyut İndirgeme

### 7.1 Özdeğerlerin yorumu

Hoca özdeğerlerin nasıl hesaplandığını gördükten sonra hemen yoruma geçilmesi gerektiğini söyledi: özdeğerler, verinin hangi özvektör doğrultusunda en geniş dağıldığını gösterir. Bunun için büyük özdeğer kesrin üstüne, özdeğerlerin toplamı paydaya yazılır (ekrandan, 01:50:00):

$$\frac{\lambda_2}{\lambda_1 + \lambda_2} = \frac{1.28}{0.049 + 1.28} = \frac{1.28}{1.329} \approx 0.96$$

(Python ile tam değerlerle: $1.28402771/1.33311111 \approx 0.963$.)

> **Ders sonrası not:** Tahtadaki kesrin paydası "$\lambda_1+\lambda_1$" biçiminde yazılmış görünüyor; doğrusu $\lambda_1+\lambda_2$'dir. Hesap da $\lambda_1+\lambda_2$ ile yapıldı.

### 7.2 Grafik üzerinde yorum

Dokümanda ortalaması çıkarılmış veri, iki özvektörün doğrultuları kesikli çizgiler olarak üstüne çizilerek gösterilir ("Mean adjusted data with eigenvectors overlayed", ekrandan, 01:35:00). Noktalar sol alttan sağ üste uzanan bir şerit boyunca dağılmıştır. Bu doğrultudaki kesikli çizgi $u_2$'dir; ona dik olan kesikli çizgi $u_1$'dir (ekrandan, 01:40:00). İki özvektör birbirine diktir ve yeni koordinat düzlemini oluşturur.

Hoca her bir noktanın $u_1$ ve $u_2$ eksenlerine izdüşümünü tek tek gösterdi:

- Sol alttaki bir noktanın $u_2$ üzerindeki izdüşümü eksenin uzak bir ucuna, $u_1$ üzerindeki izdüşümü ise sıfıra yakın bir yere düşer.
- Başka bir noktanın $u_2$ üzerindeki yeri neredeyse aynı kalırken $u_1$ üzerindeki izdüşümü sıfır noktasına gelir.

Bütün noktalar için bakıldığında $u_2$ üzerindeki izdüşümler geniş bir aralığa yayılır, $u_1$ üzerindeki izdüşümler ise çok dar bir aralığa sıkışır. Bu durum $\lambda_2/(\lambda_1+\lambda_2) \approx 0.96$ oranıyla ilişkilidir. Hoca bunu, $u_2$ ekseni sanki genişletilip veri büyüteçle inceleniyormuş gibi düşünülebileceğini söyleyerek anlattı: $u_2$ üzerine izdüşüm alındığında veri daha ayrıntılı görülür, $u_1$ üzerinde ise sıkışmış hâldedir.

> **Hocanın vurgusu:** "Bilgi aktarımı" derken kastedilen, örneklerin yeni eksen üzerindeki izdüşümlerinin ne kadar geniş bir aralığa yayıldığıdır. Amaç veri azaltma olduğu için 2 boyutlu veri 1 boyuta indirilecekse, izdüşümlerin daha geniş aralığa yayıldığı eksen ($u_2$) seçilir; $u_1$ ekseni yeni koordinat düzleminde veriden çıkarılır.

### 7.3 Dönüşümün matris biçimi

Hoca izdüşümlerin nasıl hesaplandığını tahtada matris çarpımı olarak yazdı (ekrandan, 01:45:00). Özvektör matrisinde iki sütun vardır: $u_1$ ve $u_2$, her biri $2\times 1$. Bunlar yan yana konarak $2\times 2$ bir matris oluşturulur:

$$\text{DataAdjust}_{10\times 2} \cdot \big[\,u_1 \;\; u_2\,\big]_{2\times 2} = \text{DataTransformed}_{10\times 2}$$

Bu işlem, $xy$ düzleminde verilen sıfır ortalamalı veriyi özvektörlerin tanımladığı yeni düzleme dönüştürür. Sonuç matrisinin birinci sütunu örneklerin $u_1$ üzerine, ikinci sütunu $u_2$ üzerine izdüşümleridir. Yalnız $u_2$ kullanılacaksa birinci sütun silinir ve yalnız ikinci sütundaki değerler kullanılır.

Sonuç olarak PCA bir boyut indirgeme (dimension reduction) yöntemidir. Boyut seçimini, büyük özdeğerin özdeğerler toplamına oranına bakarak yapar. Örnekte bu oran 0.96 olduğu için tek bir $u_2$ vektörüne izdüşüm almak veriyi yaklaşık %96 oranında koruyan bir dönüşümdür; veri kaybı çok düşüktür ve bu ciddi bir kazanç sayılır.

## 8. Genel Durum: Kaç Bileşen Tutulmalı?

Öğrencilerden soru gelmeyince hoca kendisi bir soru sordu ve cevabını adım adım anlattı (ekrandan, 01:50:00). Veri matrisi $150\times 5$ olsun: 150 örnek, 5 öz nitelik. Bu veriye PCA uygulanıp boyut indirgenecek.

1. Veri önce düzenlenir (her sütundan ortalama çıkarılır).
2. $5\times 5$ kovaryans matrisi hesaplanır.
3. 5 özdeğer ($\lambda_1, \dots, \lambda_5$) ve 5 özvektör bulunur.
4. Özdeğerler sıraya dizilir; en büyüğü $\lambda_1$ olacak biçimde $\lambda_1 > \lambda_2 > \lambda_3 > \lambda_4 > \lambda_5$ kabul edilir.
5. En büyük özdeğerin toplam içindeki oranına bakılır: $\frac{\lambda_1}{\sum_{k=1}^{5}\lambda_k}$.
6. Bir temsil eşiği belirlenir, örneğin %90. Oran eşiğin altında kalırsa (ör. %80-85) bir sonraki bileşen eklenir ve $\frac{\lambda_1+\lambda_2}{\sum_{k=1}^{5}\lambda_k}$ hesaplanır.
7. Bu oran eşiği geçerse (ör. %92) veri yalnız $u_1$ ve $u_2$ üzerine izdüşürülerek, bilginin %92'si korunarak indirgenmiş olur.

<!-- BELİRSİZ: altyazıda özdeğerlerin "küçükten büyüğe" sıralandığı söyleniyor, ama hemen ardından en büyüğün $\lambda_1$ olduğu ve $\lambda_1 > \lambda_2 > \dots$ sırası veriliyor; anlatılan sıralama büyükten küçüğe olandır. -->

Sonuçta $150\times 5$ veri, $5\times 2$ boyutlu özvektör matrisiyle (yalnız $u_1$ ve $u_2$ sütunları) çarpılır. Her satır birinci özvektörle çarpılınca yeni birinci sütun, ikinci özvektörle çarpılınca yeni ikinci sütun elde edilir. Diğer özvektörlere gerek yoktur, çünkü kullanılmayacaklardır. Nihai veri seti $150\times 2$ olur; 5 boyuttan 2 boyuta indirgenmiştir.

PCA'nin bir faydası daha vardır: 5 boyutlu bir veri 2 boyuta indirildiğinde görsel olarak incelenebilir hâle gelir.

> **Ek bilgi (derste anlatılmadı):** Seçilen ilk $k$ özdeğerin toplamının tüm özdeğerlerin toplamına oranı "açıklanan varyans oranı" (explained variance ratio) olarak bilinir. Özdeğerlerin toplamı kovaryans matrisinin izine, yani değişkenlerin varyanslarının toplamına eşittir; bu yüzden oran, toplam varyansın ne kadarının korunduğunu gösterir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:41:42): İki boyutlu örnek veride özvektörler $u_1$ ($\lambda_1 \approx 0.049$) ve $u_2$ ($\lambda_2 \approx 1.284$) bulunmuştur. Veri tek boyuta indirilecekse hangi eksen seçilmelidir?

> **Çözüm (derste verildi):** İzdüşümlerin daha geniş bir aralığa yayıldığı, yani özdeğeri büyük olan eksen seçilir: $u_2$. $\lambda_2/(\lambda_1+\lambda_2) = 1.284/1.333 \approx 0.96$ olduğu için bu seçim verinin yaklaşık %96'sını korur. Veri, $\text{DataAdjust}\cdot u_2$ ile $10\times 1$ boyutuna indirilir.

**Soru 2** (derste sözlü ve ekrandan, 01:49:22 ve 01:50:00): $150\times 5$ boyutlu bir veri setine PCA uygulanacaktır. Veri en fazla kaç boyuta indirgenebilir, bu nasıl belirlenir?

> **Çözüm (derste verildi):** Ortalama çıkarılır, $5\times 5$ kovaryans matrisi hesaplanır, 5 özdeğer ve özvektör bulunur, özdeğerler büyükten küçüğe sıralanır. En büyük özdeğerden başlayarak kümülatif oran $\sum_{k=1}^{j}\lambda_k / \sum_{k=1}^{5}\lambda_k$ hesaplanır; oran istenen eşiği (ör. %90) ilk geçtiği $j$ değeri tutulacak bileşen sayısıdır. Derste verilen senaryoda $\lambda_1$ tek başına %80-85 civarında kalıyor, $\lambda_1+\lambda_2$ ise %92'ye ulaşıyor; bu yüzden veri ilk iki özvektöre izdüşürülerek $150\times 2$'ye indirgenir.

## Dersin Toparlaması

Bu derste veri azaltma akışındaki öz nitelik birleştirme (feature composition) yöntemi olarak Temel Bileşen Analizi işlendi. PCA'yı anlamak için önce istatistik temelleri (ortalama, $n-1$ paydalı örneklem varyansı ve standart sapma, kovaryans) ve bunların çok boyutlu veride ortalama vektörü ve simetrik $m\times m$ kovaryans matrisi biçimindeki karşılıkları hatırlatıldı. Ardından $Au=\lambda u$ tanımı ve $\det(A-\lambda I)=0$ karakteristik denklemiyle özdeğer ve özvektör hesabı küçük örneklerle gösterildi.

PCA'nin adımları şöyle özetlenebilir: veriyi sıfır ortalamalı hâle getir, kovaryans matrisini hesapla, özdeğer ve özvektörlerini bul, özdeğerleri büyükten küçüğe sırala, istenen bilgi oranını sağlayan ilk $k$ özvektörü seç ve veriyi bu özvektörlerle çarparak yeni eksenlere izdüşür. İki boyutlu örnekte büyük özdeğer toplam varyansın yaklaşık %96'sını taşıdığı için veri tek eksene indirgenebildi; genel durumda bileşen sayısı bir eşik (ör. %90) yardımıyla seçilir. Hoca, paylaşılan öğretici dokümandaki adımları bir veri seti üzerinde kendi başına uygulamayı önerdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
