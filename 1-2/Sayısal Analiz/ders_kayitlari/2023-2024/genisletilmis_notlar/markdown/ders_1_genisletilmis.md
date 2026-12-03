# Ders 1 Genişletilmiş Notu: Doğrusal Denklem Takımlarının Çözümü (Matris Tersi, Gauss, LU, Jacobi, Gauss-Seidel) ve Doğrusal Olmayan Denklem Takımları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Doğrusal Denklem Takımları Neden Algoritmik Çözülür?
- 2. Elementer (Temel) Satır İşlemleri
- 3. Elementer Satır İşlemleriyle Matris Tersi
- 4. Gauss-Jordan Yöntemiyle Matris Tersi
- 5. Lineer Denklem Takımları ve Yöntemlerin Sınıflandırılması
- 6. Cramer Yöntemi
- 7. Gauss Yok Etme (Eliminasyon) Yöntemi
- 8. Gauss-Jordan Yöntemi ile Denklem Çözümü
- 9. Cholesky (LU Ayrıştırma) Yöntemi
- 10. Jacobi İterasyon Yöntemi
- 11. Gauss-Seidel Yöntemi
- 12. Doğrusal Olmayan Denklem Takımlarının Çözümü

## 1. Doğrusal Denklem Takımları Neden Algoritmik Çözülür?

Konu, birden fazla bilinmeyeni olan ama doğrusal olan denklem takımlarının hesaplamalı yöntemlerle nasıl çözüleceğidir. İki ya da üç bilinmeyenli denklemlerde kağıt üzerinde kullanılan klasik analitik yöntemler işe yarar. Bilinmeyen sayısı arttıkça bu yöntemler zorlaşır ve istenen çözüme ulaşmak güçleşir. Bu yüzden matrislerden ve algoritmik yöntemlerden yararlanılır.

Bir önceki derste matrisle ilgili temel kavramlar (alt ve üst üçgen matris, transpoz, simetri, kofaktör, ortogonal matris, toplama ve çıkarma) görülmüştü. Bu derste önce lineer cebirde görülen elementer satır işlemleri hatırlatıldı, çünkü algoritmik çözümlerin hepsi bunlara dayanır.

## 2. Elementer (Temel) Satır İşlemleri

Elementer satır işlemleri denklem sistemlerinin matris ile çözümünde kullanılır (ekrandan, 00:10:00). Birden fazla denklem bir arada olduğunda buna denklem sistemi ya da denklem takımı denir. Kaç denklem varsa o kadar satır yazılır. Her satırın ilk kısmına bilinmeyenlerin katsayıları, ayrılmış son kısmına da denklemin sağ tarafındaki sonuç değeri yerleştirilir. Bu matris satır işlemleriyle belli bir biçime dönüştürülerek denklemin kökleri bulunur.

Üç tür satır işlemi vardır:

- Herhangi bir satırı sıfırdan farklı bir sayıyla çarpmak ya da bölmek. Örneğin bir satırın tamamı 2 ile çarpılabilir; sonuç değişmez.
- İki satırın yerini değiştirmek. Denklemlerin yerini değiştirmek nasıl serbestse satırların yerini değiştirmek de serbesttir.
- Bir satırı ya da bir satırın bir katını başka bir satıra eklemek.

Hoca üçüncü işlemin kağıt üzerinde alışılan "şu denklemi 3 ile, bunu 2 ile çarpıp taraf tarafa toplayalım" işleminin aynısı olduğunu söyledi.

Slayttaki örnek sistem şudur (ekrandan, 00:10:00):

$$x+3y-z=10,\qquad 3x-y+2z=5,\qquad x+5y-2z=-3$$

Genişletilmiş matrisin satırları $[1\;\;3\;\;-1\;|\;10]$, $[3\;\;-1\;\;2\;|\;5]$, $[1\;\;5\;\;-2\;|\;-3]$ olur.

- Satır 1 ile satır 2 toplanıp satır 1'in yerine yazılırsa: $1+3=4$, $3-1=2$, $-1+2=1$, $10+5=15$; yeni satır $[4\;\;2\;\;1\;|\;15]$.
- Birinci satırın 3 katı ($[3\;\;9\;\;-3\;|\;30]$) üçüncü satıra eklenirse: $[4\;\;14\;\;-5\;|\;27]$ (ara adım eklendi).

Orijinal genişletilmiş matris ile satır işlemi uygulanmış matrisin temsil ettiği çözümler aynıdır. Bu sayede matris tersi alma ve denklem takımı çözme işlemleri daha rahat yapılır. Hoca, bu işlemlerin tam çözüm verdiğini ama karmaşıklığın bazı durumlarda çok artabildiğini, örneğin 10 bilinmeyenli bir denklemde işlerin uzayabildiğini belirtti.

## 3. Elementer Satır İşlemleriyle Matris Tersi

Bir matris ile tersinin çarpımı birim matristir: $AA^{-1}=I$. Buradan şu fikir çıkar: $A$ ve $I$ yan yana yazılır, $A$ birim matrise dönüştürülürken aynı işlemler $I$ üzerinde de yapılır. $A$ birim matris olduğunda yanındaki matris $A^{-1}$ olur.

Tersin alınabilmesi için iki koşul vardır:

- Matris kare olmalıdır.
- Determinantı sıfır olmamalıdır. Örneğin bir satır tamamen sıfırsa determinant sıfırdır ve ters alınamaz.

### 3.1 $2\times2$ Örnek

Tahtadaki örnek (ekrandan, 00:15:00):

$$\left[\begin{array}{cc|cc}1&2&1&0\\3&4&0&1\end{array}\right]$$

Karede işlem sırası işaretlenmiştir: önce sol alttaki 3 sıfırlanır (1. işlem, 2. satır), sonra köşegenler 1 yapılır (2. işlem), en son sağ üstteki 2 sıfırlanır (3. işlem).

- 1. adım: 1. satır $-3$ ile çarpılıp 2. satıra eklenir ($R_2\leftarrow R_2-3R_1$). İlk eleman 1 olduğu için sol alttaki 3 doğrudan sıfır olur. 2. satır $[0\;\;-2\;|\;-3\;\;1]$ olur.
- 2. adım: köşegendeki $-2$'yi 1 yapmak için 2. satırın tamamı $-\tfrac12$ ile çarpılır: $[0\;\;1\;|\;1.5\;\;-0.5]$.
- 3. adım: sağ üstteki 2'yi sıfırlamak için 2. satır $-2$ ile çarpılıp 1. satıra eklenir: $[1\;\;0\;|\;-2\;\;1]$.

Sonuç:

$$A^{-1}=\begin{bmatrix}-2&1\\1.5&-0.5\end{bmatrix}$$

(python ile doğrulandı.)

Hoca, köşegendeki ilk eleman 1 değilse (örneğin matris $\begin{bmatrix}6&2\\7&8\end{bmatrix}$ olsaydı) önce o satırın tamamının 6'ya bölünmesi gerektiğini, sonra alt satırlara geçilebileceğini söyledi. Bu yaklaşım $3\times3$, $4\times4$ ve daha büyük matrislere de uygulanır. Dezavantajı, satır işlemlerinin çok farklı kombinasyonları olabildiği için algoritma olarak yazılmasının zorlaşmasıdır.

### 3.2 Kare Olmayan Matrisin Yaklaşık Tersi

Kare olmayan bir matrisin tersi doğrudan alınamaz; yaklaşık tersi (pseudo-inverse) bulunur.

- Satır sayısı sütun sayısından fazlaysa yardımcı bir matris olarak $A^TA$ hesaplanır. Örneğin $3\times2$ bir matriste $2\times3$ ile $3\times2$ çarpılır ve kare bir matris elde edilir.
- Sütun sayısı satır sayısından fazlaysa $AA^T$ hesaplanır.

Kare matris elde edildikten sonra aynı ters alma işlemleriyle devam edilir.

> **Ek bilgi (derste anlatılmadı):** Satır sayısı fazla ve sütunları doğrusal bağımsız olan bir matrisin sol yaklaşık tersi $(A^TA)^{-1}A^T$, sütun sayısı fazla olanınki $A^T(AA^T)^{-1}$ biçimindedir. Yani kare matrisin tersi alındıktan sonra bir çarpım daha yapılır. Bu yapıya Moore-Penrose yaklaşık tersi denir.

## 4. Gauss-Jordan Yöntemiyle Matris Tersi

Amaç yine $AA^{-1}=I$ eşitliğinden yola çıkarak $[A\,|\,I]$ matrisini $[I\,|\,A^{-1}]$ biçimine getirmektir. Kural şudur: her sütunda önce köşegen eleman 1 yapılır (satır kendi köşegen elemanına bölünür), sonra o sütunun köşegen dışındaki bütün elemanları sıfırlanır. Ardından bir sonraki sütuna geçilir.

### 4.1 Sayısal Örnek

Slayttaki matris (ekrandan, 00:20:00):

$$A=\begin{bmatrix}5&2&-4\\1&4&2\\2&3&6\end{bmatrix}$$

**1. işlem: 1. satırı $a_{11}$'e böl.** $5/5=1$, $2/5=0.4$, $-4/5=-0.8$; birim matris tarafında $1/5=0.2$, $0$, $0$:

$$\left[\begin{array}{ccc|ccc}1&0.4&-0.8&0.2&0&0\\1&4&2&0&1&0\\2&3&6&0&0&1\end{array}\right]$$

**2. işlem: 2. satırdan $a_{21}\cdot$(1. satır) çıkar.** $a_{21}=1$ olduğu için 1. satırın kendisi çıkarılır: $1-1=0$, $4-0.4=3.6$, $2-(-0.8)=2.8$; sağ tarafta $0-0.2=-0.2$, $1$, $0$ (ekrandan, 00:20:00):

$$\left[\begin{array}{ccc|ccc}1&0.4&-0.8&0.2&0&0\\0&3.6&2.8&-0.2&1&0\\2&3&6&0&0&1\end{array}\right]$$

**3. işlem: 3. satırdan $a_{31}\cdot$(1. satır) çıkar.** $a_{31}=2$: $2-2=0$, $3-0.8=2.2$, $6-(-1.6)=7.6$; sağ tarafta $-0.4$, $0$, $1$. Böylece birinci sütunun altı boşaltılmış olur.

**2. sütun.** 2. satır kendi köşegeni olan 3.6'ya bölünür. Sonra hem üstündeki (1. satırdaki $a_{12}$) hem altındaki (3. satırdaki $a_{32}=2.2$) eleman, 2. satırın uygun katları çıkarılarak sıfırlanır. Hoca burada önce altını boşaltmaya başlayıp sonra "pardon, önce üstünü de boşaltacağız" diyerek düzeltti: köşegen dışındaki her eleman sıfırlanmalıdır.

**3. sütun.** 3. satır kendi köşegenine bölünür; 1. ve 2. satırlardan 3. satırın $a_{13}$ ve $a_{23}$ katları çıkarılarak üçüncü sütun temizlenir. Sol taraf birim matris olur.

Ara adımlar ve sonuç python ile hesaplandı (karede yalnız ilk iki işlem görünüyor):

| Adım | Sol blok satırları | Sağ blok satırları |
|---|---|---|
| 1. sütun bitti | $[1,\;0.4,\;-0.8]$, $[0,\;3.6,\;2.8]$, $[0,\;2.2,\;7.6]$ | $[0.2,0,0]$, $[-0.2,1,0]$, $[-0.4,0,1]$ |
| 2. sütun bitti | $[1,\;0,\;-1.1111]$, $[0,\;1,\;0.7778]$, $[0,\;0,\;5.8889]$ | $[0.2222,-0.1111,0]$, $[-0.0556,0.2778,0]$, $[-0.2778,-0.6111,1]$ |
| 3. sütun bitti | birim matris | $A^{-1}$ |

$$A^{-1}\approx\begin{bmatrix}0.1698&-0.2264&0.1887\\-0.0189&0.3585&-0.1321\\-0.0472&-0.1038&0.1698\end{bmatrix}$$

### 4.2 Karmaşıklık

Hoca algoritmayı adım adım düşündürdü. Birinci satırın köşegeni 1 yapıldıktan sonra kalan $n-1$ satır üzerinde işlem yapılır. Aynısı ikinci, üçüncü ve sonraki satırlar için tekrarlanır. Bu yüzden yaklaşık $n^2$ mertebesinde satır işlemi gerekir. Ters alma işlemi bir kez yapılıyorsa karmaşıklık $n^2$ mertebesindedir; bu iş $n$ kez yapılacaksa $n^3$'e çıkar ve çok büyük matrislerde çözüm geç elde edilir. Gauss-Jordan'ın C gibi dillerde kodlanması kolaydır.

> **Ders sonrası not:** Hoca satır işlemi sayısını $n^2$ mertebesinde verdi. Her satır işlemi de $n$ elemanı güncellediği için tam bir $n\times n$ Gauss-Jordan tersinin aritmetik işlem sayısı büyük olasılıkla $n^3$ mertebesindedir.

## 5. Lineer Denklem Takımları ve Yöntemlerin Sınıflandırılması

Genel olarak bir lineer denklem takımı $n$ bilinmeyenli $m$ adet denklemden oluşur (ekrandan, 00:25:00):

$$\begin{aligned}a_{11}x_1+a_{12}x_2+\dots+a_{1n}x_n&=c_1\\a_{21}x_1+a_{22}x_2+\dots+a_{2n}x_n&=c_2\\&\;\;\vdots\\a_{m1}x_1+a_{m2}x_2+\dots+a_{mn}x_n&=c_m\end{aligned}$$

Bu takım $AX=C$ biçiminde gösterilir. Matris elde edildikten sonra iki farklı çözüm yaklaşımı vardır:

- **Dolaysız (direkt) yöntemler:** Tam çözümü (exact solution) verir, ama büyük sistemlerde çözüme geç ulaşılabilir. Cramer yöntemi, Gauss eliminasyonu, Gauss-Jordan ve Cholesky bu gruptadır. Hoca, eliminasyonun Cramer'in iyileştirilmiş hali, Cholesky'nin de onun biraz daha iyileştirilmiş hali olduğunu söyledi. Excel gibi araçlardaki hazır fonksiyonlarda bu tür hızlı yöntemlerin kullanıldığını ekledi.
- **Dolaylı (iteratif) yöntemler:** Yaklaşık çözümü (approximate solution) algoritmik olarak arar. Jacobi ve Gauss-Seidel bu gruptadır.

## 6. Cramer Yöntemi

Cramer yöntemi determinantlara dayanır. $x_1$ bulunurken katsayı matrisinin $x_1$'e ait birinci sütunu kapatılır, yerine sağ taraf vektörü $(c_1,c_2,c_3)$ yazılır. Matrisin geri kalanı aynı kalır. Bu yeni matrisin determinantı, orijinal $A$ matrisinin determinantına bölünür:

$$x_i=\frac{\det A_i}{\det A}$$

$x_2$ için sağ taraf ortadaki sütuna, $x_3$ için üçüncü sütuna yazılır. Hoca devre teorisinde akım ve gerilim hesaplarında hesap makinelerinde böyle bir yöntemin kullanıldığını hatırlattı.

$3\times3$ bir sistemde toplam dört determinant hesaplanır ($\det A$ ve üç $\det A_i$). Her determinant $n^2$ civarında işlem gerektirirse toplam yaklaşık $4n^2$ işlem çıkar. Mantığı basittir, ezberlenecek bir yanı yoktur, ama zahmetlidir. $3\times3$ determinant Sarrus kuralıyla (ilk iki satır altına tekrar yazılarak) hesaplanabilir.

Derste çözülen örnekte $\det A=-5$ bulundu ve kökler $x_1=1$, $x_2=3$, $x_3=-2$ olarak verildi.

<!-- BELİRSİZ: Cramer örneğinin katsayı matrisi karelerde görünmüyor; altyazıda yalnız determinantın -5 ve köklerin 1, 3, -2 olduğu geçiyor. Doğrulanamadı. -->

## 7. Gauss Yok Etme (Eliminasyon) Yöntemi

Eliminasyon yöntemi lineer denklem sistemlerini çözer, ama her durumda çözebilmesi için bilinmeyen sayısı kadar denklem olmalıdır. Genişletilmiş katsayılar matrisi üst üçgen matris haline getirilir. Üst üçgen matriste köşegenin altı sıfırdır; sıfır katsayılar o terimleri yok ettiği için son denklemden başlayarak geriye doğru yerine koyma ile çözüme doğrudan ulaşılır.

Slayttaki genel biçim (ekrandan, 00:30:00):

$$\sum_{j=1}^{n}a_{ij}x_j=c_i\qquad(i=1,2,3,\dots,n)$$

Bir dizi işlemle şu biçime getirilir:

$$\begin{aligned}a_{11}'x_1+a_{12}'x_2+a_{13}'x_3+\dots+a_{1n}'x_n&=c_1'\\a_{22}'x_2+a_{23}'x_3+\dots+a_{2n}'x_n&=c_2'\\a_{33}'x_3+\dots+a_{3n}'x_n&=c_3'\\&\;\;\vdots\\a_{nn}'x_n&=c_n'\end{aligned}$$

En sondaki denklemden $x_n=c_n'/a_{nn}'$ bulunur. Bu değer bir üstteki denklemde yerine konup $x_{n-1}$ bulunur ve böyle yukarıya doğru bütün kökler hesaplanır.

### 7.1 Basit Geri Yerine Koyma Örneği

Slayttaki örnek zaten üst üçgen haldedir (ekrandan, 00:30:00):

$$\begin{bmatrix}2&-3&2\\0&1&-2\\0&0&1\end{bmatrix}\begin{bmatrix}x\\y\\z\end{bmatrix}=\begin{bmatrix}5\\8\\2\end{bmatrix}$$

- Son satır: $z=2$.
- İkinci satır: $0\cdot x+1\cdot y-2z=8 \Rightarrow y=8+2\cdot2=12$.
- Birinci satır: $2x-3y+2z=5 \Rightarrow 2x=5+36-4=37 \Rightarrow x=18.5$ (ara adım eklendi, python ile doğrulandı).

Hoca böyle küçük örneklerin kağıt üzerinde analitik yöntemlerle de kolayca çözülebileceğini, yöntemin asıl yararının katsayılar karmaşıklaştığında ortaya çıktığını söyledi.

### 7.2 Pivot Eleman ve Üst Üçgene İndirgeme

Birinci satırın ilk elemanı 1 yapılmadan altındaki elemanlar sıfırlanamaz. Bu yüzden birinci satır tamamen o elemanın değerine bölünür. Bu seçilen elemana **pivot eleman** denir. Sonra aşağıdaki satırlarda birinci sütun sıfırlanır. Ardından pivot ikinci satırın köşegen elemanı olur; matris $4\times4$ olsaydı pivot aşağı doğru ilerlemeye devam ederdi.

Slayttaki işlem tarifi şöyledir: ikinci satırı $a_{21}$'e böl, ikinci satırdan birinci satırı çıkar, sonra ikinci satırı yeniden $a_{21}$ ile çarp. Önce bölüp sonra aynı sayıyla çarpmak satırın değerini değiştirmez; arada yapılan çıkarma, birinci sütundaki elemanı sıfırlar. Aynı işlem üçüncü satır için de yapılır. İkinci sütunda pivot 1 yapıldıktan sonra üçüncü satırdaki eleman da benzer biçimde sıfırlanır.

Son satırda köşegeni 1 yapmak şart değildir. Örneğin derste son satır $8.35\,z=2.35$ gibi bir denkleme dönüştü; her iki taraf 8.35'e bölünerek de $z$ bulunabilir.

### 7.3 Sayısal Örneğin Son Hali ve Geri Hesaplama

Örnek üst üçgen ve köşegenleri 1 olacak şekilde şu hale geldi (ekrandan, 00:35:00):

$$\begin{bmatrix}1&0.667&-0.5\\0&1&-0.489\\0&0&1\end{bmatrix}\begin{bmatrix}x\\y\\z\end{bmatrix}=\begin{bmatrix}1.75\\-0.017\\0.281\end{bmatrix}$$

Kökler geriye doğru şu formülle hesaplanır (ekrandan, 00:35:00):

$$x_i=\frac{1}{a_{ii}}\left[c_i-\sum_{j=i+1}^{n}a_{ij}x_j\right],\qquad k=1,2,\dots,n,\quad i=n-k+1$$

- $z=0.281$.
- $1\cdot y-0.489\,z=-0.017 \Rightarrow y=-0.017+0.489\cdot0.281\approx0.120$.
- $x+0.667\,y-0.5\,z=1.75 \Rightarrow x\approx1.75-0.667\cdot0.120+0.5\cdot0.281\approx1.810$.

$y$ ve $x$ değerleri python ile hesaplandı; derste yalnız yöntem gösterildi.

<!-- BELİRSİZ: Bu örneğin orijinal katsayı matrisi karelerde görünmüyor; altyazıda ikinci satırın pivotu için 4.2 değeri geçiyor. -->

### 7.4 Karmaşıklık

Her satır için önce satırı pivotuna bölmek, sonra altını sıfırlamak gerekir; bu bir $n^2$ terimi getirir. Sonda aşağıdan yukarıya geri yerine koyma için bir döngü vardır ve her kök için içte bir döngü daha çalışır (bir bilinmeyen için bir, iki bilinmeyen için iki yerine koyma); bu da bir $n^2$ terimi getirir. Toplamda yine $n^2$ mertebesine yakın bir karmaşıklık çıkar.

## 8. Gauss-Jordan Yöntemi ile Denklem Çözümü

Gauss-Jordan yöntemi eliminasyona benzer; amacı geri yerine koyma adımını tamamen ortadan kaldırmaktır. Pivotun yalnız altı değil üstü de sıfırlanır. Sonunda sol taraf birim matris olur:

$$\begin{bmatrix}1&0&0\\0&1&0\\0&0&1\end{bmatrix}\begin{bmatrix}x\\y\\z\end{bmatrix}=\begin{bmatrix}a\\b\\c\end{bmatrix}$$

Böylece $x=a$, $y=b$, $z=c$ doğrudan okunur. Toplam iş yükü çok değişmez; eliminasyonda yerine koymayla yapılan iş burada satır işlemleriyle yapılır.

Derste önceki örneğin üst üçgen halinden devam edildi. Üçüncü satırın uygun katları ikinci ve birinci satırdan çıkarılarak $-0.489$ ve $-0.5$ değerleri sıfırlandı, sonra ikinci satırın katı birinci satırdan çıkarılarak $0.667$ sıfırlandı. Sağ tarafta doğrudan $x$, $y$, $z$ değerleri kaldı. Hoca sayısal sonuçlara çok takılmaya gerek olmadığını, önemli olanın işlem sırası olduğunu söyledi.

## 9. Cholesky (LU Ayrıştırma) Yöntemi

Önceki yöntemlerde hep "yok etme" yaklaşımı kullanıldı. Cholesky yöntemi bu yaklaşımı alt ve üst üçgen matrislerden daha fazla yararlanacak şekilde sistematik hale getirir. Hoca buna LU yöntemi de dendiğini, bunun bir ayrıştırma (decomposition) yöntemi olduğunu söyledi. Slaytta "Dolaysız Yöntemler: Yoğunlaştırılmış Yoketme Yöntemleri" başlığı altında verilmiştir (ekrandan, 00:40:00):

- Lineer denklem sistemlerini çözer.
- Katsayılar matrisi biri alt üçgen, diğeri üst üçgen olan iki ayrı matrise ayrıştırılır.

$$[A][X]=[C],\qquad [A]=[L][U]$$

$$[L][U][X]=[C]\;\Rightarrow\;[U][X]=[Y],\quad [L][Y]=[C]$$

Amaç, üçgen matrislerdeki sıfırlardan yararlanarak işlem sayısını azaltmaktır. Geri hesaplamada yalnız sıfır olmayan elemanlar işleme girer; geri kalan değerler devre dışı kalır.

> **Ek bilgi (derste anlatılmadı):** Derste "Cholesky" adıyla anlatılan ve $U$'nun köşegeninin 1 alındığı bu ayrıştırma, literatürde genellikle Crout ayrıştırması olarak geçer. Literatürdeki Cholesky ayrıştırması simetrik pozitif tanımlı matrisler için $A=LL^T$ biçimindedir.

### 9.1 $L$ ve $U$ Elemanlarının Bulunması

$3\times3$ için ayrıştırma (ekrandan, 00:45:00):

$$\begin{bmatrix}a_{11}&a_{12}&a_{13}\\a_{21}&a_{22}&a_{23}\\a_{31}&a_{32}&a_{33}\end{bmatrix}=\begin{bmatrix}L_{11}&0&0\\L_{21}&L_{22}&0\\L_{31}&L_{32}&L_{33}\end{bmatrix}\begin{bmatrix}1&U_{12}&U_{13}\\0&1&U_{23}\\0&0&1\end{bmatrix}$$

$L$ ile $U$ çarpılırsa:

$$\begin{bmatrix}a_{11}&a_{12}&a_{13}\\a_{21}&a_{22}&a_{23}\\a_{31}&a_{32}&a_{33}\end{bmatrix}=\begin{bmatrix}L_{11}&L_{11}U_{12}&L_{11}U_{13}\\L_{21}&L_{21}U_{12}+L_{22}&L_{21}U_{13}+L_{22}U_{23}\\L_{31}&L_{31}U_{12}+L_{32}&L_{31}U_{13}+L_{32}U_{23}+L_{33}\end{bmatrix}$$

Hoca bunu öğrencilere sorarak adım adım kurdu:

- $L$'nin ilk satırı ile $U$'nun ilk sütunu çarpılınca $L_{11}\cdot1+0\cdot0+0\cdot0=a_{11}$, yani $L_{11}=a_{11}$.
- $L_{21}\cdot1+L_{22}\cdot0+0\cdot0=a_{21}$, yani $L_{21}=a_{21}$. Aynı şekilde $L_{31}=a_{31}$.
- $L_{11}$ bilindiği için $L_{11}U_{12}=a_{12}$ eşitliğinden $U_{12}$, $L_{11}U_{13}=a_{13}$ eşitliğinden $U_{13}$ bulunur.
- Aşağı ve sağa doğru ilerledikçe önceden bulunan değerler kullanılarak $L_{22}$, $U_{23}$, $L_{32}$, $L_{33}$ sırayla hesaplanır.

> **Hocanın vurgusu:** Formül ezberlemeye gerek yok; mantığını anlamak yeterli. $L$ ve $U$ çarpılıp $A$ ile eşitlenince katsayılar sırayla çıkar. Genelleştirilince bu işlemler döngülerle yazılır.

### 9.2 İki Aşamalı Çözüm

$L$ ve $U$ bulunduktan sonra:

- Önce $[L][Y]=[C]$ çözülür. $L$ alt üçgen olduğu için $y_1$ doğrudan bulunur, onunla $y_2$, sonra $y_3$ bulunur. Hoca bunun eliminasyondaki yerine koymaya çok benzediğini, yalnız sıfırların bu kez üst tarafta olduğunu söyledi.
- Sonra $[U][X]=[Y]$ çözülür. $U$ üst üçgen ve köşegeni 1 olduğu için önce $x_3$, ondan $x_2$, ondan $x_1$ bulunur.

Derste çözülen sayısal örnekte ara vektörün ilk elemanı $y_1=1.75$ olarak okundu.

<!-- BELİRSİZ: LU sayısal örneğinin matrisleri ve diğer y, x değerleri karelerde görünmüyor; altyazıdan okunamıyor. -->

Hoca karmaşıklık açısından burada da $n^2$ mertebesinde işlem olduğunu, ama terimlerin $n^2+n$ yerine $n^2-n$ biçiminde olduğunu söyledi; daha az toplama, çıkarma, çarpma ve bölme yapıldığı için sonuca daha hızlı ulaşılır.

## 10. Jacobi İterasyon Yöntemi

Buraya kadarki yöntemler tam çözüm üretir. Çok büyük denklem takımlarında tam çözüme ulaşmak işlem sayısı yüzünden zordur. Hoca hesap makinelerinde dört bilinmeyenli denklem çözerken arkada böyle algoritmaların çalıştığını, ama değişken sayısı arttıkça işlerin karıştığını söyledi. Bu yüzden dolaylı yöntemlerle yaklaşık çözüm aranır.

### 10.1 Adımlar

Slayttaki adımlar (ekrandan, 00:55:00):

- **1. adım:** $A$ matrisinde köşegende yer alan katsayıların mutlak değerce çarpımı maksimum olmalıdır. Gerekiyorsa elementer satır değiştirme işlemleri yapılır. Kısaca, her sütunda mutlak değerce en büyük sayı köşegene getirilir.
- **2. adım:** Bütün denklemler yazıldıktan sonra birinci denklemden $x_1$, ikinci denklemden $x_2$, $n$. denklemden $x_n$ çekilerek yalnız bırakılır.
- **3. adım:** Verilen ilk değerlerle iterasyon başlatılır. Bütün bilinmeyenler için ardışık iki kök değeri arasındaki mutlak fark verilen hatadan küçük oluncaya kadar devam edilir. Her iterasyon adımı **bir önceki iterasyonun değerini** kullanır.

Birinci adımdaki düzenlemeye köşegen baskınlık (diagonal dominance) denir. Bu düzenleme çözüme yakınsamayı sağlar, ıraksamanın önüne geçer. Köşegen baskın yapılmazsa algoritma çözümden uzaklaşabilir.

İkinci adımın genel biçimi (ekrandan, 00:55:00):

$$x_1=\frac{c_1-a_{12}x_2-a_{13}x_3-\dots-a_{1n}x_n}{a_{11}}$$

Aynısı $x_2,\dots,x_n$ için yazılır. Hoca bunların sabit nokta (fixed point) iterasyonundaki gibi yeni kök değerini arama fonksiyonları olduğunu, $n$ bilinmeyen varsa $n$ arama fonksiyonu olduğunu söyledi.

### 10.2 Durma Ölçütü

Hoca durma ölçütünü sınıfa sordu.

**Soru:** Bu iterasyon ne zaman durdurulur? **Cevap:** Bir öğrenci "hata azaldığında, iki kök arasındaki farka bakılarak" dedi. Hoca bunu genişletti: Tek değişkenli kök bulma yöntemlerinde aranan tek kökün $\varepsilon$ kadar değişimine bakılıyordu. Burada birden fazla kök vardır. Bir önceki iterasyonla bir sonraki arasında **bütün** köklerdeki değişim $\varepsilon$'un altına inmelidir. Birinin ulaşması yetmez; hem $x_1$ hem $x_2$ hem $x_3$ için koşul sağlanmalıdır.

Hoca başlangıç değerlerinin genellikle $(0,0,0)$ ya da $(1,1,1)$ gibi verildiğini söyledi.

### 10.3 Köşegen Baskınlığın Nedeni

Her sütunun en büyük elemanı köşegende olunca bu eleman arama fonksiyonunda paydaya gelir. Paydası büyük olan kesir küçük olur; düzeltmeler küçülür ve ıraksama önlenir.

Hoca ikinci bir koşul da hatırlattı: bir satırdaki köşegen katsayının mutlak değeri, o satırdaki diğer katsayıların mutlak değerleri toplamından büyük ya da ona eşit olmalıdır. Örnekteki ilk satırda $|3|\ge|1|+|-2|$ sağlanır. Bunun da köşegen baskınlığı sağlayan bir koşul olduğunu, isteyenin kullanabileceğini söyledi.

Köşegen baskınlık sağlansa bile bu yöntemlerde yakınsama ya da ıraksama her zaman garanti edilemez; bazı durumlarda ıraksayabilir.

### 10.4 Sayısal Örnek

Soru (ekrandan, 01:15:00): Verilmiş olan denklem takımını Jacobi iterasyon yöntemi ile çözünüz. $x$, $y$ ve $z$ için başlangıç değerleri 0'dır. Hata $=0.001$.

$$-x+4y-3z=-8,\qquad 3x+y-2z=9,\qquad x-y+4z=1$$

**1. adım (köşegen baskınlık).** Birinci sütunun en büyük değeri 3, ikinci sütununki 4, üçüncü sütununki 4'tür. İlk iki denklem yer değiştirince bu değerler köşegene gelir:

$$3x+y-2z=9,\qquad -x+4y-3z=-8,\qquad x-y+4z=1$$

Hoca, denklem bu düzenleme yapılmadan doğrudan çözülürse (örneğin ikinci denklemden $y=9-3x+2z$ çekilirse) çözümün ıraksayabileceğini gösterdi.

**2. adım (bilinmeyenleri çekme).**

$$x=\frac{9-y+2z}{3},\qquad y=\frac{-8+x+3z}{4},\qquad z=\frac{1-x+y}{4}$$

**3. adım (iterasyon).** Soruda başlangıç değerleri 0 verilmiş olsa da tablo $(1,1,1)$ ile başlatılmıştır; derste de birden başlanarak gidildi. İlk iterasyonda üç denklemde de $(1,1,1)$ kullanılır:

- $x=(9-1+2)/3=10/3\approx3.333$
- $y=(-8+1+3)/4=-1$
- $z=(1-1+1)/4=0.25$

Farklar $|\Delta x|=2.333$, $|\Delta y|=2.000$, $|\Delta z|=0.750$; hepsi $0.001$'den çok büyük olduğu için devam edilir. Sonraki iterasyonda bu yeni değerler üç denklemde de yerine konur.

İterasyon tablosu (ekrandan, 01:25:00; python ile yeniden hesaplandı):

| İterasyon | $x$ | $\lvert\Delta x\rvert$ | $y$ | $\lvert\Delta y\rvert$ | $z$ | $\lvert\Delta z\rvert$ |
|---|---|---|---|---|---|---|
| 1 | 1 | - | 1 | - | 1 | - |
| 2 | 3.333 | 2.333 | -1.000 | 2.000 | 0.250 | 0.750 |
| 3 | 3.5 | 0.167 | -0.979 | 0.021 | -0.833 | 1.083 |
| 4 | 2.771 | 0.729 | -1.750 | 0.771 | -0.870 | 0.036 |
| 5 | 3.003 | 0.233 | -1.960 | 0.210 | -0.880 | 0.010 |
| 6 | 3.066 | 0.063 | -1.909 | 0.050 | -0.991 | 0.111 |
| 7 | 2.976 | 0.090 | -1.976 | 0.067 | -0.994 | 0.003 |
| 8 | 2.996 | 0.020 | -2.001 | 0.025 | -0.988 | 0.006 |
| 9 | 3.008 | 0.012 | -1.992 | 0.009 | -0.999 | 0.011 |
| 10 | 2.998 | 0.011 | -1.997 | 0.005 | -1.000 | 0.001 |
| 11 | 2.999 | 0.001 | -2.001 | 0.003 | -0.999 | 0.001 |
| 12 | 3.001 | 0.002 | -1.999 | 0.001 | -1.000 | 0.001 |
| 13 | 3.00 | 0.001 | -2.000 | 0.001 | -1.000 | 0.000 |

> **Ders sonrası not:** Slayttaki tabloda 6. iterasyonun $x$ değeri 3.006 yazıyor; $|\Delta x|=0.063$ ile ve yeniden hesaplamayla tutarlı değer 3.066'dır. Tabloya düzeltilmiş hali yazıldı.

Hoca bazı bilinmeyenlerin daha erken yaklaştığını (örneğin $z$'nin 9-10. iterasyonda $-1$'e oturduğunu), ama diğerleri henüz $0.001$'e inmediği için algoritmanın devam ettiğini gösterdi. 13. iterasyonda kökler yaklaşık $x=3$, $y=-2$, $z=-1$ olarak bulunur.

> **Ders sonrası not:** Hoca bir yerde kökleri "3, $-2$ ve 1" diye okudu; tablodaki ve gerçek çözüm $z=-1$'dir. Tam çözüm $(3,-2,-1)$'dir (python ile doğrulandı).

**Soru:** Bir öğrenci yöntemin uzun olduğunu söyledi. **Cevap:** Hoca, elle çözerken uzun olduğunu ama bilgisayarda bir döngüyle hızla biteceğini söyledi. 13 iterasyonda çözüme ulaşmak, dolaysız yöntemlere göre çok daha iyidir. Örneğin üç bilinmeyende $4n^2=36$ genel işlem, her birinde en az iki toplama sayılırsa en az 72 işlem gerekir. Uzunluk algoritmanın doğasından gelir ve hızlı sonuca götürür.

## 11. Gauss-Seidel Yöntemi

Gauss-Seidel, Jacobi'nin değiştirilmiş halidir. Tek fark şudur: her adımda **güncel** değerler kullanılır. $x$ bulunurken $y$ ve $z$'nin eski değerleri kullanılır; $y$ bulunurken $x$'in yeni bulunan değeri ve $z$'nin eski değeri; $z$ bulunurken $x$ ile $y$'nin yeni değerleri kullanılır. Geri kalan her şey (köşegen baskınlık, arama fonksiyonları, durma ölçütü) aynıdır. Hoca Jacobi'nin biraz daha yavaş, Gauss-Seidel'in daha hızlı ilerlediğini söyledi.

Örnek olarak: birinci iterasyonda $(0,0,0)$ ile başlanıp $x=5$ bulunduysa, aynı iterasyonda $y$ ve $z$ hesaplanırken $x$ için 0 değil 5 kullanılır.

### 11.1 Aynı Örnek Gauss-Seidel ile

Aynı denklem takımı ve aynı başlangıç $(1,1,1)$ kullanıldı:

- $x=(9-1+2\cdot1)/3=3.333$. Birinci değişken için durum Jacobi ile aynıdır.
- $y=(-8+3.333+3\cdot1)/4\approx-0.417$. Burada $x$ yerine 1 değil 3.333 konur.
- $z=(1-3.333+(-0.417))/4\approx-0.688$ (ara adım eklendi).

Hoca yaklaşık yedi-sekiz iterasyonda çözüme yaklaşıldığını söyledi. Python ile yapılan hesap bunu doğrular:

| İterasyon | $x$ | $y$ | $z$ | $\lvert\Delta x\rvert$ | $\lvert\Delta y\rvert$ | $\lvert\Delta z\rvert$ |
|---|---|---|---|---|---|---|
| 2 | 3.333 | -0.417 | -0.688 | 2.333 | 1.417 | 1.688 |
| 3 | 2.681 | -1.845 | -0.882 | 0.653 | 1.429 | 0.194 |
| 4 | 3.027 | -1.904 | -0.983 | 0.347 | 0.059 | 0.101 |
| 5 | 2.979 | -1.992 | -0.993 | 0.048 | 0.088 | 0.010 |
| 6 | 3.002 | -1.994 | -0.999 | 0.023 | 0.002 | 0.006 |
| 7 | 2.999 | -2.000 | -1.000 | 0.003 | 0.005 | 0.000 |
| 8 | 3.000 | -2.000 | -1.000 | 0.001 | 0.000 | 0.000 |

<!-- BELİRSİZ: Derste gösterilen Gauss-Seidel tablosu karelerde görünmüyor; tablo python ile yeniden hesaplandı, derstekiyle yalnız ilk satır (3.333 ve -0.417) karşılaştırılabildi. -->

### 11.2 Kodlama Mantığı

Hoca bu yöntemin nasıl kodlanacağını şöyle anlattı:

- Değişken sayısı kullanıcıdan alınır.
- Denklemlerin katsayıları alınıp matrise yerleştirilir.
- Matris köşegen baskın hale getirilir.
- $\varepsilon$ değeri ve başlangıç değerleri kullanıcıdan alınır.
- Bütün köklerdeki değişim $\varepsilon$'un altına düşene kadar iterasyonlar bir `while` döngüsüyle sürdürülür.

Dikkat edilmesi gereken tek nokta köşegen baskınlığın sağlanmasıdır. Bazı denklem takımlarında köşegen baskınlık sağlanamaz; o zaman bu yöntem orada uygulanamaz. Sağlandığı birçok uygulamada ise faydası görülür.

## 12. Doğrusal Olmayan Denklem Takımlarının Çözümü

Önceki konu doğrusal olmayan tek denklemlerin çözümüydü, bu konu ise doğrusal denklem takımlarıydı. Burada ikisi birleştirilir: denklemlerden en az biri doğrusal olmayan bir denklem takımı çözülür.

### 12.1 İki Değişkenli Eşitlikler

$f(x,y)=0$ ve $g(x,y)=0$ için öyle bir $x$ ve $y$ değeri bulunmalıdır ki her iki denklemi de sağlasın (ekrandan, 01:30:00).

Tek değişkenli sistemlerde $x=x_0+h$ için Taylor serisi şöyle açılıyordu:

$$f(x)=f(x_0)+f'(x_0)\frac{h}{1!}+f''(x_0)\frac{h^2}{2!}+\dots$$

İki değişkenli durumda hem $x$'e hem $y$'ye göre açılır. $x$'teki artıma $\Delta x$, $y$'deki artıma $\Delta y$ denir (ekrandan, 01:30:00):

$$f(x_0+\Delta x,y_0+\Delta y)=f(x_0,y_0)+\frac{\partial f(x_0,y_0)}{\partial x}\frac{\Delta x}{1!}+\frac{\partial f(x_0,y_0)}{\partial y}\frac{\Delta y}{1!}+\frac{\partial^2 f(x_0,y_0)}{\partial x^2}\frac{\Delta x^2}{2!}+\frac{\partial^2 f(x_0,y_0)}{\partial y^2}\frac{\Delta y^2}{2!}+\dots$$

$g$ için de aynı açılım yazılır.

### 12.2 Kısmi Türev Hatırlatması

Hoca kısmi türevi bir örnekle hatırlattı: $f(x,y)=2x^3y^2+xy^3$.

- $x$'e göre kısmi türev alınırken $y$, $x$'e bağlı bir değişken gibi düşünülmez; ikisi de bağımsızdır. $\dfrac{\partial f}{\partial x}=6x^2y^2+y^3$.
- $y$'ye göre kısmi türev: $\dfrac{\partial f}{\partial y}=4x^3y+3xy^2$.

> **Ders sonrası not:** Altyazıda ikinci terimin $x$'e göre türevi "$1\cdot x\,y^2$" gibi okunuyor; $xy^3$'ün $x$'e göre kısmi türevi $y^3$'tür.

### 12.3 Doğrusallaştırma

Seri birinci türevden sonra kesilir; ikinci ve daha yüksek türevli terimler atılır. Aranan noktada fonksiyon sıfır olacağı için:

$$f(x_0,y_0)+\frac{\partial f}{\partial x}\Delta x+\frac{\partial f}{\partial y}\Delta y=0,\qquad g(x_0,y_0)+\frac{\partial g}{\partial x}\Delta x+\frac{\partial g}{\partial y}\Delta y=0$$

İki değişken olduğu için iki denkleme ihtiyaç vardır. Fonksiyon değerleri karşıya atılıp $\Delta x$ ve $\Delta y$ paranteze alınınca bir matris denklemi çıkar:

$$\begin{bmatrix}\dfrac{\partial f}{\partial x}&\dfrac{\partial f}{\partial y}\\[2mm]\dfrac{\partial g}{\partial x}&\dfrac{\partial g}{\partial y}\end{bmatrix}_{(x_0,y_0)}\begin{bmatrix}\Delta x\\\Delta y\end{bmatrix}=\begin{bmatrix}-f(x_0,y_0)\\-g(x_0,y_0)\end{bmatrix}$$

Her iterasyonda bu sistemden $\Delta x$, $\Delta y$ bulunur ve $x_1=x_0+\Delta x$, $y_1=y_0+\Delta y$ ile güncellenir. Bu, belli bir $\varepsilon$'a ulaşana kadar sürer. Hoca bunun Newton-Raphson'ı anlatırken konuşulan Taylor serisi yaklaşımının genişletilmiş hali olduğunu, bu yüzden yönteme genişletilmiş Newton-Raphson da dendiğini söyledi.

### 12.4 Üç Değişkenli Eşitlikler

$f(x,y,z)=0$, $g(x,y,z)=0$ ve $v(x,y,z)=0$ için öyle bir $x$, $y$, $z$ bulunmalıdır ki üç denklemi de sağlasın. Taylor serisi $(x_0+\Delta x,\,y_0+\Delta y,\,z_0+\Delta z)$ noktasında açılır ve birinci türeve kadar alınır (ekrandan, 01:35:00):

$$\begin{bmatrix}\dfrac{\partial f}{\partial x}&\dfrac{\partial f}{\partial y}&\dfrac{\partial f}{\partial z}\\[2mm]\dfrac{\partial g}{\partial x}&\dfrac{\partial g}{\partial y}&\dfrac{\partial g}{\partial z}\\[2mm]\dfrac{\partial v}{\partial x}&\dfrac{\partial v}{\partial y}&\dfrac{\partial v}{\partial z}\end{bmatrix}_{(x_0,y_0,z_0)}\begin{bmatrix}\Delta x\\\Delta y\\\Delta z\end{bmatrix}=\begin{bmatrix}-f(x_0,y_0,z_0)\\-g(x_0,y_0,z_0)\\-v(x_0,y_0,z_0)\end{bmatrix}$$

Dört değişken olsaydı $4\times4$ bir matris ve dörder elemanlı vektörlerle aynı şekilde devam edilirdi.

### 12.5 İki Değişkenli Sayısal Örnek

Derste çözülen örnekte kısmi türevler şöyle bulundu:

- Birinci denklemin $x$'e göre kısmi türevi $2x$, $y$'ye göre kısmi türevi 1.
- İkinci denklemin $x$'e göre kısmi türevi 1, $y$'ye göre kısmi türevi $2y$.

Başlangıç değerleri $x_0=0.7$, $y_0=1.7$ verildi. Bunlar yerine konunca kısmi türev matrisi şöyle olur:

$$\begin{bmatrix}1.4&1\\1&3.4\end{bmatrix}\begin{bmatrix}\Delta x\\\Delta y\end{bmatrix}=\begin{bmatrix}-f(0.7,1.7)\\-g(0.7,1.7)\end{bmatrix}$$

Hoca burada sınıfa problemin neye dönüştüğünü sordu. Cevap: iki bilinmeyenli **doğrusal** bir denklem takımına. Doğrusal olmayan bir denklem takımından her adımda doğrusal bir denklem takımı elde edilir ve $\Delta x$, $\Delta y$ bu dersin yöntemleriyle kolayca bulunur.

Hocanın okuduğu değerlere göre $\Delta x\approx0.31$ bulundu ve $x$'in yeni değeri yaklaşık 1.01, $y$'nin yeni değeri yaklaşık 2.08 oldu. Bu değerler matriste yeniden yerine konunca köşegen elemanlar $2\cdot1.01=2.02$ ve $2\cdot2.08=4.16$ olur. Yeni $\Delta x$, $\Delta y$ küçülür ve iterasyonlar sürdükçe çözüm $x=1$, $y=2$ değerlerine oturur. Örnekte hata sınırı, iterasyonlar fazla uzamasın diye 0.08 gibi büyük bir değer seçilmişti.

<!-- BELİRSİZ: Örneğin f ve g fonksiyonları ve f, g değerleri karelerde görünmüyor. Altyazıda birinci fonksiyon "x kare artı y eksi üç" gibi okunuyor; ikincisi okunamıyor. Hocanın okuduğu Δx≈0.31, x≈1.01, y≈2.08 değerleri bu yüzden doğrulanamadı. -->

Hoca, ders kitabında bu konuyla ilgili örnek sorular olduğunu ve üç değişkenli halin alıştırma olarak çözülmesini önerdi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $A=\begin{bmatrix}1&2\\3&4\end{bmatrix}$ matrisinin tersini elementer satır işlemleriyle bulunuz.

> **Çözüm:** $[A\,|\,I]$ ile başlanır. $R_2\leftarrow R_2-3R_1$: $[0\;\;-2\,|\,-3\;\;1]$. $R_2\leftarrow-\tfrac12R_2$: $[0\;\;1\,|\,1.5\;\;-0.5]$. $R_1\leftarrow R_1-2R_2$: $[1\;\;0\,|\,-2\;\;1]$. Sonuç $A^{-1}=\begin{bmatrix}-2&1\\1.5&-0.5\end{bmatrix}$.

**Soru 2** (ekrandan, 00:20:00): $A=\begin{bmatrix}5&2&-4\\1&4&2\\2&3&6\end{bmatrix}$ matrisinin tersini Gauss-Jordan eliminasyon yöntemi ile bulunuz.

> **Çözüm:** Derste ilk iki işlem gösterildi: 1. satır 5'e bölünür ($[1\;\;0.4\;\;-0.8\,|\,0.2\;\;0\;\;0]$), 2. satırdan $a_{21}\cdot$(1. satır) çıkarılır ($[0\;\;3.6\;\;2.8\,|\,-0.2\;\;1\;\;0]$). Kalan adımlar ve sonuç (python ile hesaplandı): $A^{-1}\approx\begin{bmatrix}0.1698&-0.2264&0.1887\\-0.0189&0.3585&-0.1321\\-0.0472&-0.1038&0.1698\end{bmatrix}$.

**Soru 3** (ekrandan, 00:30:00): $\begin{bmatrix}2&-3&2\\0&1&-2\\0&0&1\end{bmatrix}\begin{bmatrix}x\\y\\z\end{bmatrix}=\begin{bmatrix}5\\8\\2\end{bmatrix}$ sistemini geri yerine koyma ile çözünüz.

> **Çözüm:** $z=2$; $y=8+2z=12$; $2x=5+3y-2z=37\Rightarrow x=18.5$.

**Soru 4** (ekrandan, 01:15:00): $-x+4y-3z=-8$, $3x+y-2z=9$, $x-y+4z=1$ denklem takımını Jacobi iterasyon yöntemi ile çözünüz. Başlangıç değerleri 0, hata $=0.001$.

> **Çözüm:** İlk iki denklem yer değiştirilerek köşegen baskın hale getirilir. $x=(9-y+2z)/3$, $y=(-8+x+3z)/4$, $z=(1-x+y)/4$. Derste tablo $(1,1,1)$ ile başlatıldı ve 13. iterasyonda $(3,-2,-1)$ bulundu (tablo Bölüm 10.4'te).

> **Çözüm (derste verilmedi):** Sorudaki gibi $(0,0,0)$ ile başlanırsa ilk iterasyon $x=3$, $y=-2$, $z=0.25$ olur ve iterasyon yine $(3,-2,-1)$'e yakınsar (python ile doğrulandı).

**Soru 5** (derste sözlü, 00:52:34): Jacobi iterasyonunda durma ölçütü ne olmalıdır?

> **Çözüm:** Ardışık iki iterasyon arasındaki mutlak değişim bütün bilinmeyenler için verilen $\varepsilon$'dan küçük olmalıdır; tek bir bilinmeyenin ölçütü sağlaması yetmez.

## Dersin Toparlaması

Bu derste doğrusal denklem takımlarının sayısal çözümü baştan sona işlendi. Elementer satır işlemleri bütün dolaysız yöntemlerin temelidir; bunlarla matris tersi $[A|I]\to[I|A^{-1}]$ biçiminde bulunur, kare olmayan matrislerde $A^TA$ ya da $AA^T$ ile yaklaşık ters kurulur. Dolaysız yöntemlerden Cramer determinantlarla, Gauss eliminasyonu üst üçgen matris ve geri yerine koymayla, Gauss-Jordan birim matrise indirgeyerek, Cholesky (LU) ise katsayı matrisini alt ve üst üçgen matrislere ayrıştırıp iki kolay yerine koyma adımıyla çözer. Bunların hepsi tam çözüm verir ama büyük sistemlerde işlem sayısı hızla artar.

Dolaylı yöntemlerden Jacobi bir önceki iterasyonun değerleriyle, Gauss-Seidel ise o iterasyonda bulunan en güncel değerlerle ilerler ve genelde daha hızlı yakınsar. İkisinde de köşegen baskınlık ve bütün kökler için uygulanan durma ölçütü belirleyicidir. Son olarak doğrusal olmayan denklem takımları, iki ya da üç değişkenli Taylor açılımı birinci türevde kesilerek her adımda doğrusal bir sisteme dönüştürüldü; bu genişletilmiş Newton-Raphson yöntemidir ve her adımdaki doğrusal sistem bu dersin yöntemleriyle çözülür. Hoca bir sonraki konunun sayısal türev olacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
