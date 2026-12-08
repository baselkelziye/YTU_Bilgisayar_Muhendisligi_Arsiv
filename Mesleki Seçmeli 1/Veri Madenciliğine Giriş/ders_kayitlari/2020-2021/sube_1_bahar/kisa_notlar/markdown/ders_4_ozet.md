# Ders 4 Çalışma Özeti: Veri İndirgeme: Temel Bileşen Analizi (PCA), Kovaryans Matrisi ve Özdeğer-Özvektör

## Genel Konular

- Veri indirgeme içinde konumlandırma
  - Veri indirgeme üç alanda yapılır: öz nitelik indirgeme (feature reduction), örnek indirgeme (sample reduction) ve değer indirgeme (value reduction).
  - Öz nitelik indirgeme ikiye ayrılır: öz nitelik seçimi (feature selection) ve öz nitelik birleştirme (feature composition).
  - Öz nitelik seçiminde gözetimli taraf için sınıf ortalaması ve varyansına dayalı seçim, gözetimsiz taraf için entropiye dayalı sıralama önceki derste görülmüştü.
  - Bu dersin konusu öz nitelik birleştirme tarafındaki tek yöntemdir: temel bileşen analizi (Principal Component Analysis, PCA).
  - Örnek indirgeme az kullanılır, çünkü örnek toplamak zaten zordur; dengesiz veride alt örnekleme (sub-sampling) yapılabilir. Değer indirgemede önceki derste ChiMerge ile ayrıklaştırma görülmüştü.
  - Anlatım, PCA'yı adım adım açıklayan İngilizce bir tutorial üzerinden yürütüldü (ekrandan, 00:15:00).
- İstatistik tekrarı: ortalama, standart sapma, varyans
  - Ortalama: $\bar{X} = \frac{\sum_{i=1}^{n} X_i}{n}$ (ekrandan, 00:20:00). Örneklemde $M$ (ya da $\bar{X}$) ve $S$, popülasyonda $\mu$ ve $\sigma$ sembolleri kullanılır.
  - Aynı ortalamaya sahip iki dizi: $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$; ikisinin de ortalaması 10'dur, ama yayılımları (spread) farklıdır (ekrandan, 00:20:00).
  - Standart sapma: $s = \sqrt{\frac{\sum_{i=1}^{n}(X_i - \bar{X})^2}{n-1}}$. İki dizi için sırasıyla yaklaşık 8,3 ve 1,8 bulunur.
  - Varyans standart sapmanın karesidir; kare kök alınmadan kalan değerdir.
- Kovaryans ve kovaryans matrisi
  - İki öz nitelik arasındaki birlikte değişimi ölçer: $\mathrm{cov}(X,Y) = \frac{\sum_{i=1}^{n}(X_i - \bar{X})(Y_i - \bar{Y})}{n-1}$.
  - $m$ örnek (satır) ve $n$ öz nitelikten (sütun) oluşan veri setinde $i$. ve $j$. öz nitelik arasındaki kovaryans: $\mathrm{cov}_{i,j} = \frac{\sum_{k=1}^{m}(x_{k,i} - \bar{x}_i)(x_{k,j} - \bar{x}_j)}{m-1}$ (ekrandan, 00:30:00).
  - Kovaryans matrisi $n \times n$ boyutlu, kare ve simetrik bir matristir; köşegen üzerindeki değerler varyanslardır (ekrandan, 00:35:00).
  - Kovaryansın işareti yorumlanır: pozitifse biri artarken diğeri de artar, negatifse biri artarken diğeri azalır, sıfırsa belirgin bir birlikte değişim yoktur.
- Doğrusal cebir tekrarı: özdeğer ve özvektör
  - Kare bir $A$ matrisi için $A u = \lambda u$ sağlanıyorsa $u$ özvektör (eigenvector), $\lambda$ özdeğerdir (eigenvalue).
  - Hesap için karakteristik denklem kullanılır: $(A - \lambda I)u = 0$ ve $\det(A - \lambda I) = 0$.
  - $n \times n$ matrisin $n$ tane özdeğeri ve özvektörü olur. PCA'da özvektörün yalnız yönü (orientation) önemlidir, büyüklüğü önemli değildir; istenirse birim vektöre normalize edilir.
  - Simetrik matrisin (kovaryans matrisi gibi) özvektörleri birbirine diktir; bu yüzden yeni bir koordinat sisteminin eksenleri olarak kullanılabilirler.
- Temel bileşen analizinin adımları
  - Adım 1: veriyi al.
  - Adım 2: her öz niteliğin ortalamasını çıkar, sıfır ortalamalı veri (data adjust) elde et.
  - Adım 3: kovaryans matrisini hesapla.
  - Adım 4: kovaryans matrisinin özdeğer ve özvektörlerini hesapla.
  - Adım 5: bileşenleri seç ve öz nitelik vektörünü oluştur; veriyi seçilen özvektörlere izdüşür (projection).
- Çok boyutlu durum ve bileşen sayısının seçimi
  - 150 örnek ve 4 öz nitelikli bir veride ortalaması çıkarılmış veri $150 \times 4$, kovaryans matrisi $4 \times 4$ olur; 4 özdeğer ve 4 özvektör bulunur.
  - Özdeğerler büyükten küçüğe sıralanır: $\lambda_1 > \lambda_2 > \lambda_3 > \lambda_4$ (ekrandan, 01:50:00).
  - En büyük özdeğerin toplam içindeki oranı bir eşikle (örneğin 0,95) karşılaştırılır; yetmezse bir sonraki bileşen eklenir.
- PCA'nın sınırlılığı ve LDA
  - PCA gözetimsizdir, sınıf etiketini kullanmaz. Bu yüzden en büyük varyans yönü sınıfları ayırmayan bir yön de olabilir.
  - Sınıf etiketi varsa doğrusal ayırtaç analizi (Linear Discriminant Analysis, LDA) daha uygundur (ekrandan, 02:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Formülleri değil anlamlarını içselleştirmek
  - Standart sapmayı yalnız formül olarak bilmek yetmez; "verinin ortalamaya olan ortalama uzaklığı", yani yayılımın ölçüsü olduğu söylenebilmelidir.
  - Hoca, standart sapmanın ne olduğunu yorumlayabilmenin özellikle veriyle uğraşanlar için çok önemli olduğunu birkaç kez vurguladı.
- PCA bir öz nitelik birleştirme yöntemidir
  - Her temel bileşen, eski öz niteliklerin belirli ağırlıklarla toplanmasıyla oluşur. Eski öz nitelikler atılır, yerine yeni koordinat sistemine izdüşüm kullanılır.
- Bileşen seçimi özdeğere göre yapılır
  - Özdeğeri büyük olan özvektör, verinin en çok yayıldığı (en yüksek varyanslı) ekseni gösterir; izdüşüm bu eksene alınır.
  - Elipse benzeyen bir dağılımda güçlü bir bileşen yakalanır; daire biçimli dağılımda bu mümkün olmayabilir.
- İndirgemenin sonucu mutlaka sınanmalı
  - PCA ya da öz nitelik seçimiyle indirgeme yapıldığında, tüm veriyle ve indirgenmiş veriyle sınıflama başarısı ve süresi karşılaştırılmalıdır.
  - İndirgenmiş veriyle başarı belirgin biçimde düşüyorsa, indirgeme yapmadan bütün öz niteliklerle çalışmak daha doğrudur.

## Kısa Tekrar Notları

- Veri indirgeme: öz nitelik, örnek ve değer indirgeme. Öz nitelik indirgeme: seçim ve birleştirme. PCA birleştirme yöntemidir.
- Standart sapma yayılımı ölçer; aynı ortalamalı iki dizi çok farklı yayılabilir.
- Kovaryans iki değişkenin birlikte değişimini gösterir; işareti yönü verir.
- Kovaryans matrisi $n \times n$, kare ve simetriktir; köşegeni varyanslardır.
- $A u = \lambda u$; özdeğerler $\det(A - \lambda I) = 0$ ile bulunur.
- $A = \begin{pmatrix} 2 & 1 \\ 1 & 2 \end{pmatrix}$ için $\lambda_1 = 1$, $u_1 = (1, -1)$; $\lambda_2 = 3$, $u_2 = (1, 1)$. İki özvektör birbirine diktir.
- PCA: ortalamayı çıkar, kovaryans matrisi, özdeğer ve özvektör, bileşen seç, izdüşür.
- Dönüştürülmüş veri = ortalaması çıkarılmış veri $\times$ seçilen özvektörler matrisi (örneğin $150 \times 4$ çarpı $4 \times 2$ = $150 \times 2$).
- Bileşen sayısı: $\frac{\lambda_1 + \dots + \lambda_k}{\lambda_1 + \dots + \lambda_n} \geq 0{,}95$ sağlanana kadar bileşen eklenir.
- PCA gözetimsizdir; sınıf ayrımını bozabilir. Sınıf etiketi varsa LDA tercih edilebilir.

## Detaylı Açıklamalar

### İstatistiksel temel

Ortalama bir dizi hakkında bilgi verir ama tek başına yetmez. $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$ dizilerinin ikisinin de ortalaması 10'dur (ekrandan, 00:20:00). Birinci dizi 0 ile 20 arasında geniş bir aralığa, ikinci dizi 8 ile 12 arasında dar bir aralığa yayılmıştır. Bu farkı ölçen parametre standart sapmadır. Her örneğin ortalamadan farkının karesi toplanır, $n-1$'e bölünür (bu varyanstır) ve kare kökü alınır. Birinci dizinin standart sapması yaklaşık 8,33, ikincisininki yaklaşık 1,83'tür. Standart sapması küçük olan dağılım ortalamanın çevresinde toplanır, büyük olan geniş bir alana yayılır.

Veri birden fazla öz nitelikten oluşuyorsa iki öz nitelik arasındaki birlikte değişim kovaryansla ölçülür. Tutorialdaki iki boyutlu örnekte 12 öğrencinin bir derse çalıştığı saat ve aldığı not verilmiştir (ekrandan, 00:35:00). Ortalama çalışma süresi yaklaşık 13,9 saat, ortalama not yaklaşık 62,4'tür. Ortalamadan çok çalışan öğrencinin ortalamanın üstünde not alması beklenir. Tutorialda kovaryans pozitif (yaklaşık 104) bulunur; bu, çalışma süresi arttıkça notun da arttığını gösterir.

<!-- BELİRSİZ: Tutorialda kovaryans yaklaşık 104 olarak veriliyor; karede görülen 12 satırlık tabloyla n-1'e bölerek yapılan hesap yaklaşık 122,9 veriyor. Tablonun son satırı karede kısmen okunuyor, fark doğrulanamadı. -->

Kovaryansın büyüklüğü de bir şey söyler ama derste daha çok işareti (pozitif, negatif ya da sıfır) yorumlandı. Bir öğrenci ilişkinin gücünün nasıl ölçüleceğini sordu; hoca kovaryansın bunu doğrudan vermediğini, normalizasyon gibi işlemlerle bakılabileceğini, ama küçük bir değerin (örneğin 1-2) ilişkinin zayıf olduğuna işaret edeceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** İlişkinin gücünü ölçeklenmiş biçimde veren ölçü Pearson korelasyon katsayısıdır: $r = \frac{\mathrm{cov}(X,Y)}{s_X s_Y}$. Değeri -1 ile 1 arasındadır.

### Kovaryans matrisi

$m$ satır (örnek) ve $n$ sütundan (öz nitelik) oluşan veri setinde her öz nitelik çifti için ayrı bir kovaryans hesaplanır. Bunlar $n \times n$ bir matriste toplanır. $\mathrm{cov}_{i,i}$ değişkenin kendisiyle değişimidir, yani varyanstır; bu değerler köşegendedir. $\mathrm{cov}_{i,j} = \mathrm{cov}_{j,i}$ olduğu için matris simetriktir. Formüldeki $i$ ve $j$ burada satır-sütun değil, öz nitelik (sütun) numarasıdır; $\bar{x}_i$ de $i$. sütunun ortalamasıdır.

### Özdeğer ve özvektör

$\begin{pmatrix} 2 & 3 \\ 2 & 1 \end{pmatrix} \begin{pmatrix} 1 \\ 3 \end{pmatrix} = \begin{pmatrix} 11 \\ 5 \end{pmatrix}$ sıradan bir çarpımdır. Ama $\begin{pmatrix} 2 & 3 \\ 2 & 1 \end{pmatrix} \begin{pmatrix} 3 \\ 2 \end{pmatrix} = \begin{pmatrix} 12 \\ 8 \end{pmatrix} = 4 \begin{pmatrix} 3 \\ 2 \end{pmatrix}$ olur (ekrandan, 00:45:00). Sonuç vektörün kendisinin 4 katıdır; $(3, 2)$ özvektör, 4 özdeğerdir.

Özdeğerleri bulmak için $A u = \lambda u$ ifadesi $(A - \lambda I) u = 0$ biçiminde yazılır ve $\det(A - \lambda I) = 0$ çözülür. Hocanın beyaz tahtadaki örneğinde $A = \begin{pmatrix} 2 & 1 \\ 1 & 2 \end{pmatrix}$ alındı (ekrandan, 00:55:00). $(2-\lambda)^2 - 1 = 0$, yani $\lambda^2 - 4\lambda + 3 = 0$ denkleminden $\lambda_1 = 1$ ve $\lambda_2 = 3$ bulunur. $\lambda_2 = 3$ için $2x_2 + y_2 = 3x_2$ denkleminden $x_2 = y_2$ çıkar (ekrandan, 01:00:00); $u_2 = (1, 1)$ ya da birim olarak $(1/\sqrt{2}, 1/\sqrt{2})$ alınır. $\lambda_1 = 1$ için $x_1 = -y_1$ çıkar ve $u_1 = (1, -1)$ olur. İki vektör birbirine diktir.

### PCA'nın iki boyutlu örneği

Tutorialdaki iki boyutlu veri setinde 10 örnek vardır; $x$ ortalaması 1,81, $y$ ortalaması 1,91'dir (ekrandan, 01:30:00). Her değerden ortalama çıkarılınca (ilk örnek için $2{,}5 - 1{,}81 = 0{,}69$) sıfır ortalamalı "data adjust" verisi elde edilir; bu, koordinat sisteminin orijinini verinin merkezine taşımak demektir. Bu verinin $2 \times 2$ kovaryans matrisinin özdeğerleri yaklaşık 1,284 ve 0,049'dur. Büyük özdeğere ait özvektör, verinin en çok yayıldığı köşegen yönündeki eksendir (ekrandan, 01:35:00). Örneklerin bu eksene izdüşümleri geniş bir aralığa, diğer eksene izdüşümleri dar bir aralığa yayılır. Bu yüzden yalnız büyük özdeğerli eksene izdüşüm alınarak iki boyutlu veri tek boyuta indirilir.

> **Ders sonrası not:** Hoca küçük özdeğeri "0,49" diye okudu; hesap yaklaşık 0,049 veriyor (büyük olasılıkla bir sıfır atlandı). Büyük özdeğer (1,284) toplam varyansın yaklaşık yüzde 96'sını açıklar.

Dönüşüm bir matris çarpımıdır: $[\text{Data Adjust}]_{10 \times 2} \cdot [u_1 \; u_2]_{2 \times 2} = [\text{Data Transform}]_{10 \times 2}$ (ekrandan, 01:40:00). Sonucun birinci sütunu $u_1$'e, ikinci sütunu $u_2$'ye izdüşümdür; indirgemede yalnız büyük özdeğerli bileşene ait sütun tutulur.

### Çok boyutlu durum

150 örnekli, 4 öz nitelikli bir veri için ortalaması çıkarılmış veri $150 \times 4$, kovaryans matrisi $4 \times 4$ olur. Sıralı dört özdeğerden önce $\frac{\lambda_1}{\lambda_1+\lambda_2+\lambda_3+\lambda_4} \geq 0{,}95$ koşuluna bakılır. Sağlanırsa yalnız $u_1$ yeter; sağlanmazsa $\lambda_1 + \lambda_2$ denenir, o da yetmezse $\lambda_3$ eklenir. İki bileşen seçildiyse $[\text{Adjust Data}]_{150 \times 4} \cdot [u_1 \; u_2]_{4 \times 2} = [\text{Transformed Data}]_{150 \times 2}$ olur (ekrandan, 01:55:00). Bu yüzden yönteme öz nitelik birleştirme denir: her yeni öz nitelik, eskilerin özvektördeki ağırlıklarla toplamıdır.

### PCA ne zaman yanıltır?

PCA sınıf etiketini kullanmaz. Hoca iki çizimle bunu gösterdi. Birinci çizimde en büyük varyans yönüne ($u_2$) izdüşüm alındığında kırmızı ve yeşil sınıflar bir eşikle (örneğin $u_2 < 1$ yeşil, $u_2 > 1$ kırmızı) kolayca ayrılıyordu (ekrandan, 02:00:00). İkinci çizimde iki sınıf en büyük varyans yönüne paralel iki şerit halindeydi; $u_2$'ye izdüşümde kırmızı ve yeşil noktalar iç içe geçti ve ayrım imkansızlaştı (ekrandan, 02:05:00). Bu örnekte sınıfları ayıran asıl yön $u_1$'di. Sınıf etiketi varsa sınıf bilgisini kullanarak eksenleri belirleyen ve sınıflamaya da yardımcı olan LDA daha akıllıca bir seçimdir.

Ders sonunda alıştırma olarak UCI'daki Iris veri seti önerildi: 150 örnek, 4 öz nitelik (çanak yaprağı ve taç yaprağının boyu ve eni, cm), 3 sınıf (Iris setosa, versicolor, virginica). Öz nitelik sayısının PCA adımlarıyla ikiye indirilip sınıf etiketleriyle düzlemde çizdirilmesi istendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
