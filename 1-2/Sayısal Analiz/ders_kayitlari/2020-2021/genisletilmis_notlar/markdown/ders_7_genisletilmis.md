# Ders 7 Genişletilmiş Notu: Cholesky (LU) Yöntemi, Jacobi ve Gauss-Seidel İterasyonları, Doğrusal Olmayan Denklem Takımları ve Sayısal Türeve Giriş

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Doğrusal denklem sistemleri: yöntemlerin haritası ve kısa tekrar
- 2. Cholesky yöntemi (LU ayrıştırması)
- 3. Cholesky yöntemiyle sayısal örnek
- 4. Dolaylı yöntemler: Jacobi iterasyonu
- 5. Gauss-Seidel iterasyonu
- 6. Doğrusal olmayan denklem takımları ve optimizasyon
- 7. Newton yöntemiyle doğrusal olmayan takımın çözümü
- 8. Sayısal türeve giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Doğrusal denklem sistemleri: yöntemlerin haritası ve kısa tekrar

Ders, doğrusal denklem sistemleri bölümünü (chapter) bitirmek üzere bir önceki dersin kaldığı yerden, Cholesky yönteminden başladı. Hoca önce bölümün yöntem listesini ekranda gösterdi (ekrandan, 00:10:00):

- A. Dolaysız yöntemler
  - 1. Cramer yöntemi
  - 2. Yok etme (eliminasyon) yöntemi: a. Gauss eliminasyon yöntemi, b. Gauss-Jordan yöntemi
  - 3. Yoğunlaştırılmış yok etme yöntemi (compact elimination): a. Cholesky yöntemi
- B. Dolaylı yöntemler
  - 1. Jacobi yöntemi
  - 2. Gauss-Seidel yöntemi

Dolaysız yöntemlerin ortak özelliği tam çözümü (exact solution) vermeleridir: bulunması gereken $x$, $y$ değerlerinin kendisini verirler. Dolaylı yöntemler ise yaklaşık çözüm (approximate solution) üzerinden, bazı durumlarda daha hızlı çalışan iteratif yöntemlerdir.

### 1.1 Gauss eliminasyonu, Gauss-Jordan ve Cramer'in tekrarı

Hoca tekrarı öğrencilere sorarak yaptı.

**Soru:** Gauss eliminasyon yöntemi ne yapıyordu? **Cevap:** Bir öğrenci "üst üçgeni sıfırlıyorduk" dedi, hoca düzeltti: literatürdeki genel kabul alt üçgenin sıfırlanmasıdır. Üst üçgen de sıfırlanabilir, ama aşağı doğru yapmak daha makuldür: en alttaki denklemden son bilinmeyen doğrudan bulunur, sonra yukarı doğru diğerleri yerine koyularak bulunur.

**Soru:** Gauss-Jordan ne yapıyordu? **Cevap:** Hem alt hem üst üçgen sıfırlanır, katsayılar matrisi birim matrise dönüşür.

**Soru:** Cramer yöntemi nedir? **Cevap:** Her değişken için katsayılar matrisinde o değişkenin sütunu yerine sonuç (sağ taraf) sütunu konur; elde edilen $A_i$ matrisinin determinantı $A$'nın determinantına bölünür:

$$x_i = \frac{\det(A_i)}{\det(A)}$$

Hoca bunu sözlü bir örnekle somutlaştırdı: katsayı matrisi satır satır $2, 3, 4$; $6, 8, 7$; $5, 4, 0$ ve sağ taraf vektörü $1, 2, 3$ olsun. $x_1$ için birinci sütunun yerine $(1, 2, 3)$ yazılır ve $A_1$ elde edilir; $x_2$ için ikinci sütunun, $x_3$ için üçüncü sütunun yerine yazılır. <!-- BELİRSİZ: matris değerleri yalnız altyazıdan alındı, ekranda görünmüyor (00:26:31). -->

### 1.2 Neden algoritmik yöntemler?

Hoca bu yöntemlerin, elle yaptığımız analitik çözümden özünde farklı olmadığını gösterdi. $2x + 5y = 18$ ve $x - 3y = 2$ sisteminde ikinci denklemi 2 ile çarpıp birinciden çıkarınca $x$ yok olur ve $11y$ kalır; elde yaptığımız bu çarpma, toplama, çıkarma işlemleri aslında elementer satır işlemleridir.

> **Ders sonrası not:** Hoca hesabı sözlü yaparken "y eşittir 14" dedi. Doğrusu $11y = 18 - 4 = 14$, yani $y = 14/11$ ve $x = 2 + 3y = 64/11$'dir (ara adım eklendi). <!-- BELİRSİZ: altyazıda bu kısım bozuk, ekran karesi yok (00:27:17). -->

Değişken sayısı arttığında "şununla çarp, çıkar, yerine koy" diye ilerlemek zorlaşır. Gauss ya da Gauss-Jordan gibi yöntemlerde ise hedef bellidir (birim matris elde etmek ya da alt üçgeni sıfırlamak). Böylece hangi adımın ne yaptığı ve sonuca ne kadar yaklaşıldığı daha rahat görülür; yöntem algoritmaya dönüştürülebilir.

## 2. Cholesky yöntemi (LU ayrıştırması)

### 2.1 Matris ayrıştırma (decomposition) fikri

Slaytta yöntem "Yoğunlaştırılmış Yoketme Yöntemleri" başlığı altında Cholesky yöntemi olarak geçer (ekrandan, 00:30:00). Yöntem doğrusal denklem sistemlerini çözer ve katsayılar matrisini biri alt üçgen, diğeri üst üçgen olan iki ayrı matrise ayrıştırır. Hoca yöntemi genel olarak "LU yöntemi" diye de andı.

Matris ayrıştırma, bilinen karmaşık bir matrisi daha basit matrisler cinsinden yazmaktır. Buradaki "karmaşık" karmaşık sayı anlamında değildir; sıradan reel sayılardan oluşan genel bir matristir. "Basit" matrisler birim, alt üçgen ya da üst üçgen gibi yapısı bilinen matrislerdir. Hoca bunun bilgisayar biliminde genel bir ilke olduğunu vurguladı: karmaşık bir nesne daha basit nesneler cinsinden ifade edilebilirse yönetmesi ve analiz etmesi kolaylaşır.

> **Ek bilgi (derste anlatılmadı):** Literatürde "Cholesky ayrıştırması" çoğunlukla simetrik ve pozitif tanımlı bir matrisin $A = LL^T$ biçiminde yazılmasına denir. Derste anlatılan, $U$'nun köşegeni 1 olan $A = LU$ ayrıştırması kaynaklarda büyük olasılıkla Crout ayrıştırması adıyla da geçer. Hesap adımları dersteki gibidir.

### 2.2 Ayrıştırmanın denklem çözümünde kullanımı

Denklem sistemi $[A][X] = [C]$ biçimindedir: $A$ katsayılar matrisi, $X$ bilinmeyenler vektörü, $C$ sonuçlar vektörü. $A = LU$ yazılırsa ($L$: lower, alt üçgen; $U$: upper, üst üçgen):

$$[L][U][X] = [C]$$

$U$ ile $X$'in çarpımına geçici bir ad verilir: $[U][X] = [Y]$. O zaman çözüm iki adımda yapılır (ekrandan, 00:40:00):

- $[L][Y] = [C]$ çözülür ve $Y$ bulunur.
- $[U][X] = [Y]$ çözülür ve $X$ bulunur.

Hoca burada adlandırmaya dikkat çekti: $Y$, denklemdeki bir $y$ değişkeni değildir; ara geçişte kullanılan geçici (temporary) değişkenlerden oluşan tek sütunlu bir vektördür. "Belki $T$ demek daha iyi olurdu" dedi. $L$ alt üçgen olduğu için $Y$ yukarıdan aşağıya, $U$ üst üçgen olduğu için $X$ aşağıdan yukarıya çözülür.

Hoca ayrıca algoritmik açıdan matris çarpımının çok basit olduğunu hatırlattı: iç içe üç döngü ve "çarp, topla" işlemi yeterlidir. Bu yüzden yöntem kodlama açısından nispeten kolaydır.

### 2.3 L ve U matrislerinin biçimi

$3 \times 3$ durum için (ekrandan, 00:35:00):

$$\begin{bmatrix} a_{11} & a_{12} & a_{13} \\ a_{21} & a_{22} & a_{23} \\ a_{31} & a_{32} & a_{33} \end{bmatrix} = \begin{bmatrix} L_{11} & 0 & 0 \\ L_{21} & L_{22} & 0 \\ L_{31} & L_{32} & L_{33} \end{bmatrix} \begin{bmatrix} 1 & U_{12} & U_{13} \\ 0 & 1 & U_{23} \\ 0 & 0 & 1 \end{bmatrix}$$

$L$'de köşegen dahil alt üçgendeki bütün elemanlar bilinmeyen sayısal değerlerdir, köşegenin üstü sıfırdır. $U$'da köşegen 1 olmak zorundadır, köşegenin üstündekiler bilinmeyen reel sayılardır.

### 2.4 Eleman eleman eşitleme

$L$ ve $U$ çarpılınca (ekrandan, 00:35:00):

$$[L][U] = \begin{bmatrix} L_{11} & L_{11}U_{12} & L_{11}U_{13} \\ L_{21} & L_{21}U_{12} + L_{22} & L_{21}U_{13} + L_{22}U_{23} \\ L_{31} & L_{31}U_{12} + L_{32} & L_{31}U_{13} + L_{32}U_{23} + L_{33} \end{bmatrix}$$

Hoca birkaç elemanı tahtada tek tek çarparak gösterdi. $L$'nin birinci satırı ile $U$'nun birinci sütunu: $L_{11}\cdot 1 + 0\cdot 0 + 0\cdot 0 = a_{11}$, yani $L_{11} = a_{11}$. İkinci satır ile birinci sütun: $L_{21}\cdot 1 + L_{22}\cdot 0 + 0 \cdot 0 = a_{21}$. Birinci satır ile ikinci sütun: $L_{11}U_{12} + 0\cdot 1 + 0\cdot 0 = a_{12}$. Bu çarpım matrisine $T$ dersek, her $(i,j)$ için $a_{ij} = T_{ij}$ eşitlenerek $L$ ve $U$ inşa edilir.

Eşitlemenin makul bir yerden başlaması gerekir: önce bilinen tek terimli eşitlikler, sonra onları kullananlar. Slayttaki sıra şöyledir (ekrandan, 00:40:00):

- Birinci sütun ve birinci satır: $L_{11} = a_{11}$, $L_{11}U_{12} = a_{12}$, $L_{11}U_{13} = a_{13}$; buradan $U_{12} = a_{12}/a_{11}$, $U_{13} = a_{13}/a_{11}$.
- İkinci satır: $L_{21} = a_{21}$, $L_{21}U_{12} + L_{22} = a_{22}$, $L_{21}U_{13} + L_{22}U_{23} = a_{23}$; buradan $L_{22} = a_{22} - L_{21}U_{12}$ ve $U_{23} = \dfrac{a_{23} - a_{21}a_{13}/a_{11}}{a_{22} - a_{21}a_{12}/a_{11}}$.
- Üçüncü satır: $L_{31} = a_{31}$, $L_{31}U_{12} + L_{32} = a_{32}$, $L_{31}U_{13} + L_{32}U_{23} + L_{33} = a_{33}$.

Görüldüğü gibi $L$'nin birinci sütunu doğrudan $A$'nın birinci sütununa eşittir. Sonraki her eleman, daha önce bulunmuş elemanlar yerine konarak tek bilinmeyenli bir eşitlikten çıkar. Hoca, sınavda bu tür bir soru en fazla $4 \times 4$ boyutunda olur, $5 \times 5$ gereksiz tekrar olur, dedi.

## 3. Cholesky yöntemiyle sayısal örnek

Hoca, bu örneğin ondalıklı sayılar yüzünden Gauss eliminasyonuyla çözülmesinin "gıcık" olduğunu söyledi: örneğin 3,6 ve 4,2 gibi katsayıları sıfırlamak için uygun çarpanı bulup çıkarmak zahmetlidir. Bu tür durumda LU yöntemi daha kullanışlıdır.

### 3.1 Verilen

$$A = \begin{bmatrix} 3{,}6 & 2{,}4 & -1{,}8 \\ 4{,}2 & -5{,}8 & 2{,}1 \\ 0{,}8 & 3{,}5 & 6{,}5 \end{bmatrix}, \qquad C = \begin{bmatrix} 6{,}3 \\ 7{,}5 \\ 3{,}7 \end{bmatrix}$$

(ekrandan, 00:45:00)

### 3.2 L ve U'nun bulunması

Bölüm 2.4'teki sırayla:

- $L_{11} = 3{,}6$, $L_{21} = 4{,}2$, $L_{31} = 0{,}8$.
- $U_{12} = 2{,}4/3{,}6 = 0{,}67$, $U_{13} = -1{,}8/3{,}6 = -0{,}5$.
- $L_{22} = -5{,}8 - 4{,}2 \cdot 0{,}667 = -8{,}6$.
- $U_{23} = (2{,}1 - 4{,}2\cdot(-0{,}5))/(-8{,}6) = 4{,}2/(-8{,}6) = -0{,}49$ (ara adım eklendi).
- $L_{32} = 3{,}5 - 0{,}8 \cdot 0{,}667 = 2{,}96$ (ara adım eklendi).
- $L_{33} = 6{,}5 - 0{,}8\cdot(-0{,}5) - 2{,}96\cdot(-0{,}49) \approx 8{,}4$ (ara adım eklendi).

$$L = \begin{bmatrix} 3{,}6 & 0 & 0 \\ 4{,}2 & -8{,}6 & 0 \\ 0{,}8 & 2{,}96 & 8{,}4 \end{bmatrix}, \qquad U = \begin{bmatrix} 1 & 0{,}67 & -0{,}5 \\ 0 & 1 & -0{,}49 \\ 0 & 0 & 1 \end{bmatrix}$$

Python ile kontrol: tam değerler $L_{32} = 2{,}9667$, $L_{33} = 8{,}3488$, $U_{23} = -0{,}4884$. Slayttaki değerler bunların yuvarlanmış halidir.

### 3.3 Birinci adım: L Y = C

Slaytta bu adımın matrisi yanlışlıkla $A$ olarak yazılmıştı (ekrandan, 00:45:00). Hoca önce bu matrisle $3{,}6\,y_1 + 2{,}4\,y_2 - 1{,}8\,y_3 = 6{,}3$ diye çarpmaya başladı. Bir öğrenci, buradaki matrisin $L$ olması gerektiğini, $L$'de köşegenin üstünün sıfır olduğunu hatırlattı. Hoca hatayı kabul edip sistemi $L$ ile yeniden yazdı:

$$\begin{bmatrix} 3{,}6 & 0 & 0 \\ 4{,}2 & -8{,}6 & 0 \\ 0{,}8 & 2{,}96 & 8{,}4 \end{bmatrix} \begin{bmatrix} y_1 \\ y_2 \\ y_3 \end{bmatrix} = \begin{bmatrix} 6{,}3 \\ 7{,}5 \\ 3{,}7 \end{bmatrix}$$

Yukarıdan aşağıya çözüm:

- $3{,}6\,y_1 = 6{,}3 \Rightarrow y_1 = 1{,}75$. Bir öğrenci bunu sordu; hoca "6,3'ü 3,6'ya bölerseniz, 2 desek 7,2 eder, 1,75 gibi bir değer çıkar" diye doğruladı.
- $4{,}2 \cdot 1{,}75 - 8{,}6\,y_2 = 7{,}5 \Rightarrow y_2 = (7{,}35 - 7{,}5)/8{,}6 \approx -0{,}02$ (ara adım eklendi).
- $0{,}8 \cdot 1{,}75 + 2{,}96 \cdot (-0{,}02) + 8{,}4\,y_3 = 3{,}7$, yani $1{,}4 - 0{,}059 + 8{,}4\,y_3 = 3{,}7 \Rightarrow y_3 = 0{,}28$ (ekrandan, 00:45:00).

### 3.4 İkinci adım: U X = Y

$$\begin{bmatrix} 1 & 0{,}67 & -0{,}5 \\ 0 & 1 & -0{,}49 \\ 0 & 0 & 1 \end{bmatrix} \begin{bmatrix} x_1 \\ x_2 \\ x_3 \end{bmatrix} = \begin{bmatrix} 1{,}75 \\ -0{,}02 \\ 0{,}28 \end{bmatrix}$$

Aşağıdan yukarıya çözüm (ekrandan, 00:45:00):

- $x_3 = 0{,}28$
- $x_2 - 0{,}49 \cdot 0{,}28 = -0{,}02 \Rightarrow x_2 = 0{,}12$
- $x_1 + 0{,}08 - 0{,}14 = 1{,}75 \Rightarrow x_1 = 1{,}81$

Python ile doğrulandı: $A X = C$ sisteminin doğrudan çözümü $x \approx (1{,}811;\ 0{,}120;\ 0{,}282)$'dir; yöntemin sonucu yuvarlama dışında aynıdır.

## 4. Dolaylı yöntemler: Jacobi iterasyonu

### 4.1 Yöntemin adımları

Dolaylı yöntemlerde de sistem $[A][X] = [C]$ biçimindedir. Kökler aranırken tam çözüm yerine yaklaşık çözüm üretilir; gerekirse iterasyon tam çözüme kadar da sürdürülebilir. Slayttaki adımlar (ekrandan, 00:50:00):

- 1. Adım: $A$ matrisinde köşegende yer alan katsayıların mutlak değerce çarpımı maksimum olmalıdır. Gerekiyorsa elementer satır değiştirme işlemleri yapılır. Kısaca, her sütunda mutlak değerce en büyük sayı köşegene getirilir.
- 2. Adım: Bütün denklemler yazıldıktan sonra birinci denklemden $x_1$, ikinci denklemden $x_2$, $n$. denklemden $x_n$ çekilerek yalnız bırakılır.
- 3. Adım: Verilen ilk değerlerle iterasyon başlatılır. Bütün bilinmeyenler için ardışık iki kök değeri arasındaki mutlak değerce fark verilen hatadan küçük oluncaya kadar devam edilir. Her iterasyon adımı bir önceki iterasyonun değerini kullanır.

Durma koşulunu hoca tahtaya şöyle yazdı:

$$\forall j \text{ için } \quad \Delta x_j = \left| x_j^{(i+1)} - x_j^{(i)} \right| < \varepsilon$$

Koşul bütün bilinmeyenler için aynı anda sağlanmalıdır. Hoca bunu bir grafikle anlattı: her bilinmeyen için yatay eksende iterasyon sayısı, dikey eksende hata çizilirse ilk iterasyonlarda hata dalgalı ve yüksektir, çözüme yaklaştıkça küçülür, hatta sıfırlanabilir. Biz sıfırı beklemeyiz; belirlediğimiz $\varepsilon$ değerinde keseriz. Bir bilinmeyen eşiğe daha erken ulaşabilir; iterasyonlar, bütün kökler eşiğin altına inene kadar sürer.

Başlangıç değerleri verilmemişse varsayılan olarak 0 alınabilir. Her adımda değerler bir $\Delta$ kadar değişir: $x_1 + \Delta_1$, $x_2 + \Delta_2$, ...

Hoca bilinmeyen sayısı çok olduğunda elle yalnız bırakmanın uzun olduğunu, bunun için bir veri yapısı tasarlamak gerektiğini söyledi: katsayılar zaten bir matriste tutulur; her yeni iterasyonda $x_1, \dots, x_n$ değerlerinin saklanması gerekir.

### 4.2 Köşegene en büyük katsayıyı getirmek

**Soru:** En büyük değerleri köşegene nasıl getiriyoruz? **Cevap:** Birinci sütunda mutlak değerce en büyük katsayı hangi satırdaysa o satır birinci satırla yer değiştirir. Hoca $2x + 3y = 5$ ve $8x - y = 18$ örneğini verdi (ekrandan, 01:10:00): birinci sütundaki en büyük katsayı 8 olduğu için iki denklemin yeri değiştirilir. Denklemlerin yerini değiştirmek sonucu etkilemez. Sonra ikinci köşegen için kalan satırlara, üçüncü köşegen için yine kalanlara bakılır. En büyük değerler istenen biçimde elde edilemiyorsa elementer satır işlemleri (örneğin bir satırı 2 ile çarpıp diğerine eklemek) de yapılabilir.

Hoca bu düzenlemenin çözüme daha hızlı ulaşmak için yapıldığını vurguladı. Düzenleme yapılmadan da doğrudan yalnız bırakarak ilerlenebilir, ama bu bizi çözümden biraz uzaklaştırır.

### 4.3 Jacobi örneği

Soru (ekrandan, 01:15:00): Verilmiş olan denklem takımını Jacobi iterasyon yöntemiyle çözünüz. $x$, $y$ ve $z$ için başlangıç değerleri 0'dır. Hata = 0,001.

$$\begin{aligned} -x + 4y - 3z &= -8 \\ 3x + y - 2z &= 9 \\ x - y + 4z &= 1 \end{aligned}$$

**1. adım (köşegen düzeni).** Birinci sütunda en büyük katsayı 3, ikinci sütunda 4, üçüncü sütunda 4'tür. İlk iki denklemin yeri değişince her satırda en büyük katsayı köşegende olur:

$$\begin{aligned} 3x + y - 2z &= 9 \\ -x + 4y - 3z &= -8 \\ x - y + 4z &= 1 \end{aligned}$$

**2. adım (yalnız bırakma).**

$$x = \frac{9 - y + 2z}{3}, \qquad y = \frac{-8 + x + 3z}{4}, \qquad z = \frac{1 - x + y}{4}$$

Hoca terimlerin sırasının önemli olmadığını, kendisinin eksi işaretlileri sona yazmayı tercih ettiğini söyledi.

**3. adım (iterasyon), sıfır başlangıçla.** $x_0 = y_0 = z_0 = 0$ verilince (ekrandan, 01:15:00):

- $x_1 = 9/3 = 3$
- $y_1 = -8/4 = -2$
- $z_1 = 1/4 = 0{,}25$

Farklar $\Delta x = 3$, $\Delta y = 2$, $\Delta z = 0{,}25$; hiçbiri hata eşiğinin altında değil, iterasyon sürer.

**Derste kullanılan tablo, (1, 1, 1) başlangıçla.** Hoca slayttaki çözüm tablosunun başlangıç değerlerini 1 aldığını fark etti ("sıfır verse daha iyi olurdu belki ama 1'den başlatmış") ve aynı hesabı 1'den yaptı:

- $x = (9 - 1 + 2)/3 = 3{,}33$
- $y = (-8 + 1 + 3)/4 = -1$
- $z = (1 - 1 + 1)/4 = 0{,}25$

Farklar $|3{,}33 - 1| = 2{,}33$, $|-1 - 1| = 2$, $|0{,}25 - 1| = 0{,}75$. Bu değerler bir sonraki iterasyonda yerine yazılınca $3{,}5$; $-0{,}979$; $-0{,}833$ bulunur.

Slayttaki tablonun tamamı ekran karelerinde görünmüyor. Aşağıdaki tablo aynı başlangıçla python ile hesaplandı (satır 1 başlangıç değerleridir):

| İterasyon | x | \|Δx\| | y | \|Δy\| | z | \|Δz\| |
|---|---|---|---|---|---|---|
| 1 | 1 | - | 1 | - | 1 | - |
| 2 | 3,333 | 2,333 | -1,000 | 2,000 | 0,250 | 0,750 |
| 3 | 3,500 | 0,167 | -0,979 | 0,021 | -0,833 | 1,083 |
| 4 | 2,771 | 0,729 | -1,750 | 0,771 | -0,870 | 0,036 |
| 5 | 3,003 | 0,233 | -1,960 | 0,210 | -0,880 | 0,010 |
| 6 | 3,066 | 0,063 | -1,909 | 0,050 | -0,991 | 0,111 |
| 7 | 2,976 | 0,090 | -1,976 | 0,067 | -0,994 | 0,003 |
| 8 | 2,996 | 0,020 | -2,001 | 0,025 | -0,988 | 0,006 |
| 9 | 3,008 | 0,012 | -1,992 | 0,009 | -0,999 | 0,011 |
| 10 | 2,998 | 0,011 | -1,997 | 0,005 | -1,000 | 0,001 |
| 11 | 2,999 | 0,001 | -2,001 | 0,003 | -0,999 | 0,001 |
| 12 | 3,001 | 0,002 | -1,999 | 0,001 | -1,000 | 0,001 |
| 13 | 3,000 | 0,001 | -2,000 | 0,000 | -1,000 | 0,000 |

Hoca 13. iterasyonda $x = 3$, $y = -2$, $z = -1$ bulunduğunu, farkların eşiğe indiğini ve algoritmanın burada sonlandırılabileceğini söyledi; bir önceki satırda farklardan biri hâlâ eşiğin üstündeydi. Bu değerler denklemlerde yerine konursa doğru oldukları görülür: $3\cdot 3 + (-2) - 2\cdot(-1) = 9$, $-3 + 4\cdot(-2) - 3\cdot(-1) = -8$, $3 - (-2) + 4\cdot(-1) = 1$.

> **Ders sonrası not:** Hoca sonucu söylerken bir yerde "3, eksi 2 ve 1" dedi; doğru çözüm $z = -1$'dir. Farkların "0,1'in altına" indiğini söylediği yerde örneğin hata eşiği 0,001'dir; büyük olasılıkla kastedilen bu eşiktir.

Hoca Jacobi'nin özelliğini şöyle özetledi: işlem toplu (batch) yapılır. Bir $x, y, z$ takımı verilir, bütün denklemlerde aynı anda yerine konur ve yeni bir $x, y, z$ takımı elde edilir.

## 5. Gauss-Seidel iterasyonu

### 5.1 Jacobi'den farkı

Slayttaki özellikler (ekrandan, 01:20:00):

- Jacobi iterasyon yöntemi gibi, doğrusal denklem sistemlerinin çözümünde sayısal bir yaklaşımdır.
- İterasyon adımına kadar her şey Jacobi iterasyon yöntemiyle aynıdır.
- Her iterasyon adımında her değişken için bulunan en son değer kullanılır.
- Jacobi iterasyon yöntemine göre daha hızlı sonuç alınır.

Hoca güncelleme sırasını tahtaya şöyle yazdı: $y_0, z_0$ ile $x_1$ bulunur; $x_1, z_0$ ile $y_1$ bulunur; $x_1, y_1$ ile $z_1$ bulunur. Sonraki iterasyonda $y_1, z_1$ ile $x_2$; $x_2, z_1$ ile $y_2$; $x_2, y_2$ ile $z_2$ bulunur. Yani elde edilen yeni değer bir sonraki iterasyona saklanmaz, hemen sıradaki denklemde kullanılır.

### 5.2 Gauss-Seidel örneği

Soru (ekrandan, 01:25:00): Verilmiş olan denklem takımını Gauss-Seidel iterasyon yöntemiyle çözünüz. Başlangıç değerleri slayt metninde 0 olarak yazıyor, tabloda ise 1 kullanılmış; hoca 1 ile ilerledi. Hata = 0,001. Sistem ve yalnız bırakılmış denklemler Jacobi örneğiyle aynıdır.

**Birinci iterasyon, adım adım:**

- $x$: $y = 1$, $z = 1$ verilir. $9 - 1 = 8$, buna $2$ eklenir, $10$; $10/3 = 3{,}33$.
- $y$: artık $x$ yerine 1 değil 3,33 konur, $z$ hâlâ 1'dir. $y = (-8 + 3{,}33 + 3)/4 = -1{,}67/4 = -0{,}417$.
- $z$: $x = 3{,}33$ ve $y = -0{,}417$ kullanılır. $z = (1 - 3{,}33 - 0{,}417)/4 = -2{,}747/4 = -0{,}688$.

**İkinci iterasyon:** $x = (9 - (-0{,}417) + 2\cdot(-0{,}688))/3 = 2{,}680$; sonra bu $x$ ve $z = -0{,}688$ ile yeni $y$, ardından yeni $x$ ve $y$ ile yeni $z$ bulunur.

Slayttaki tablo (ekrandan, 01:25:00):

| İterasyon | x | \|Δx\| | y | \|Δy\| | z | \|Δz\| |
|---|---|---|---|---|---|---|
| 1 | 1 | - | 1 | - | 1 | - |
| 2 | 3,330 | 2,333 | -0,417 | 1,417 | -0,688 | 1,688 |
| 3 | 2,680 | 0,348 | -1,845 | 1,428 | -0,882 | 0,194 |
| 4 | 3,027 | 0,346 | -1,904 | 0,059 | -0,983 | 0,101 |
| 5 | 2,979 | 0,048 | -1,992 | 0,088 | -0,983 | 0,010 |
| 6 | 3,002 | 0,023 | -1,994 | 0,002 | -0,999 | 0,006 |
| 7 | 2,999 | 0,003 | -2,000 | 0,006 | -1,000 | 0,001 |
| 8 | 3,000 | 0,001 | -2,000 | 0,000 | -1,000 | 0,000 |
| 9 | 3,000 | 0,000 | -2,000 | 0,000 | -1,000 | 0,000 |

Sonuç: $x = 3$, $y = -2$, $z = -1$.

> **Ders sonrası not:** Tablo python ile yeniden hesaplandı. 3. satırda $|\Delta x|$ için $0{,}348$ yazıyor; $3{,}330 - 2{,}680$ farkı $0{,}650$'dir. 5. satırda $z = -0{,}983$ yazıyor; doğru değer $-0{,}993$'tür (bir sonraki satırdaki $|\Delta z| = 0{,}006$ ve bu satırdaki $0{,}010$ ancak böyle tutar). Diğer değerler yuvarlama dışında doğrudur. Bunlar büyük olasılıkla slaytın yazım hatalarıdır.

Hoca 8. iterasyonda farkların 0,001 düzeyine indiğini, 9. iterasyona gerek olmadığını söyledi: belli bir noktadan sonra köklerde değişim kalmaz, fark sıfır olur ve gerçek çözüm bulunmuş olur. Karşılaştırma: aynı sistemde Jacobi yaklaşık 13, Gauss-Seidel 8 iterasyon sürdü.

## 6. Doğrusal olmayan denklem takımları ve optimizasyon

### 6.1 Tek denklemden denklem takımına

Daha önceki bölümde doğrusal olmayan tek bir denklemin kökü grafik yöntemi, Newton-Raphson, ikiye bölme (bisection) gibi yöntemlerle bulunmuştu. Orada $\sin x^3 + x^2 \ln x$ gibi tek değişkenli bir ifade vardı. Birden fazla değişken ve bu değişkenlere göre birden fazla denklem varsa buna doğrusal olmayan denklem takımı denir.

### 6.2 Gerçek sistemler ve optimizasyon

Hoca konunun aslında bir optimizasyon konusu olduğunu anlattı. Mekanik, elektronik, kontrol ya da sosyal bir sistem tasarlandığında sistemin girişleri ($x$, $y$, $z$) ve bunlara bağlı bir çıkışı ($f$) vardır. Gerçek hayattaki sistemler çoğunlukla doğrusal değildir. Doğrusal sistemlere örnek olarak alınan yol $x = v\,t$ verildi. Sistem doğrusalsa önceki yöntemlerle çözülür; doğrusal değilse alışılmış çözüm yöntemleri çaresiz kalır ve sayısal analiz yöntemleri devreye girer. Yapay zeka optimizasyon algoritmaları da bu alandan doğmuştur.

Hoca internette "benchmark functions for optimization" araması yaparak örnekler gösterdi. Yapay arı kolonisi, karınca kolonisi optimizasyonu, genetik algoritma, parçacık sürü optimizasyonu gibi yöntemler hem ayrık (discrete) hem sürekli problemlerde kullanılır. Sürekli fonksiyonlar için üretilmiş benchmark fonksiyonlarında yöntemler, global minimum ve maksimum noktalarını bulma başarısına göre yarıştırılır.

Ekranda gösterilen Eggholder fonksiyonu iki boyutludur (ekrandan, 01:30:00):

$$f(\mathbf{x}) = -(x_2 + 47)\sin\left(\sqrt{\left|x_2 + \frac{x_1}{2} + 47\right|}\right) - x_1 \sin\left(\sqrt{\left|x_1 - (x_2 + 47)\right|}\right)$$

Çok sayıda yerel minimumu olduğu için optimize edilmesi zordur. Genellikle $x_i \in [-512, 512]$ karesinde değerlendirilir; global minimumu $f(\mathbf{x}^*) = -959{,}6407$, $\mathbf{x}^* = (512;\ 404{,}2319)$ noktasındadır. Hoca ayrıca Schaffer, kase biçimli (bowl-shaped, global minimumu sıfırda olan ikinci dereceye benzer) ve plate-shaped fonksiyonlardan da söz etti. Bunlar elle çözülemez; sayısal tekniklerle çözülür. Hoca öğrencilere derste görülen yöntemleri bu tür fonksiyonlar üzerinde, C ile kodlayarak denemelerini tavsiye etti.

Bir arama yönteminin değerlendirilmesinde ölçütler şunlardır: sonuca daha az iterasyonda ya da daha kısa sürede ulaşmak (Jacobi 13, Gauss-Seidel 8 iterasyon örneği gibi), gerçek sonuca daha küçük hatayla ulaşmak, daha az bellek kullanmak. Yani hem zaman ve bellek açısından hem de doğruluk (correctness) açısından uygun çözüm üretmek. Hoca bu alanın sayısal analiz dersinin çok ötesine uzandığını, başlı başına yüksek lisans ve araştırma alanları olduğunu ve endüstride çok kullanıldığını ekledi.

## 7. Newton yöntemiyle doğrusal olmayan takımın çözümü

### 7.1 İki değişkenli Taylor açılımı

Amaç: $f(x,y) = 0$ ve $g(x,y) = 0$ için öyle bir $x$ ve $y$ değeri bulmak ki iki denklemi de sağlasın (ekrandan, 01:35:00).

Tek değişkenli sistemlerde Taylor serisi $x = x_0 + h$ için

$$f(x) = f(x_0) + f'(x_0)\frac{h}{1!} + f''(x_0)\frac{h^2}{2!} + \dots$$

biçimindeydi. İki değişkende $h$ yerine $\Delta x$ ve $\Delta y$ gelir; türev ikiye ayrılır: $x$'e göre ve $y$'ye göre kısmi türev (ekrandan, 01:35:00):

$$f(x_0+\Delta x, y_0+\Delta y) = f(x_0,y_0) + \frac{\partial f(x_0,y_0)}{\partial x}\frac{\Delta x}{1!} + \frac{\partial f(x_0,y_0)}{\partial y}\frac{\Delta y}{1!} + \frac{\partial^2 f(x_0,y_0)}{\partial x^2}\frac{\Delta x^2}{2!} + \frac{\partial^2 f(x_0,y_0)}{\partial y^2}\frac{\Delta y^2}{2!} + \dots$$

$g$ için de aynı açılım yazılır. İkinci mertebeden türevli terimler ve sonrası atılır, ifade sıfıra eşitlenir:

$$f(x_0,y_0) + \frac{\partial f}{\partial x}\Delta x + \frac{\partial f}{\partial y}\Delta y = 0, \qquad g(x_0,y_0) + \frac{\partial g}{\partial x}\Delta x + \frac{\partial g}{\partial y}\Delta y = 0$$

Hoca bunu, bir fonksiyonun yerel minimum ya da maksimum noktası aranırken türevi alıp sıfıra eşitleme fikrine bağladı.

### 7.2 Matris biçimi ve iterasyon

$f(x_0,y_0)$ ve $g(x_0,y_0)$ karşı tarafa atılır ve $\Delta x$, $\Delta y$ ortak çarpan olarak ayrılır:

$$\begin{bmatrix} \dfrac{\partial f(x_0,y_0)}{\partial x} & \dfrac{\partial f(x_0,y_0)}{\partial y} \\[2mm] \dfrac{\partial g(x_0,y_0)}{\partial x} & \dfrac{\partial g(x_0,y_0)}{\partial y} \end{bmatrix} \begin{bmatrix} \Delta x \\ \Delta y \end{bmatrix} = \begin{bmatrix} -f(x_0,y_0) \\ -g(x_0,y_0) \end{bmatrix}$$

Matrisin her elemanı, ilgili fonksiyonun ilgili değişkene göre kısmi türevinin $(x_0, y_0)$ noktasındaki değeridir, yani o adımda sabit bir sayıdır. Böylece doğrusal olmayan problem her adımda bir doğrusal denklem sistemine dönüşür; bu sistem önceki yöntemlerden biriyle çözülerek $\Delta x$ ve $\Delta y$ bulunur. Sonra

$$x_{i+1} = x_i + \Delta x_i, \qquad y_{i+1} = y_i + \Delta y_i$$

ile yeni değerler elde edilir ve bütün kökler için farklar verilen hatanın altına inene kadar devam edilir.

### 7.3 Üç ve daha çok değişken

Üç değişken varsa üç denklem beklenir: $f(x,y,z)=0$, $g(x,y,z)=0$, $v(x,y,z)=0$ (ekrandan, 01:40:00). Taylor'u yeniden açmaya gerek yoktur; aynı yapı genişletilir:

$$\begin{bmatrix} \dfrac{\partial f}{\partial x} & \dfrac{\partial f}{\partial y} & \dfrac{\partial f}{\partial z} \\[2mm] \dfrac{\partial g}{\partial x} & \dfrac{\partial g}{\partial y} & \dfrac{\partial g}{\partial z} \\[2mm] \dfrac{\partial v}{\partial x} & \dfrac{\partial v}{\partial y} & \dfrac{\partial v}{\partial z} \end{bmatrix} \begin{bmatrix} \Delta x \\ \Delta y \\ \Delta z \end{bmatrix} = \begin{bmatrix} -f(x_0,y_0,z_0) \\ -g(x_0,y_0,z_0) \\ -v(x_0,y_0,z_0) \end{bmatrix}$$

Bütün türevler $(x_0, y_0, z_0)$ noktasında hesaplanır. Dört değişkende $4 \times 4$ matris gelir.

### 7.4 Kısmi türev hatırlatması

Hoca kısmi türevi açıkladı: burada $y$, $x$'in fonksiyonu değildir ($y = f(x)$ gibi düşünülmemeli, parametrik türev söz konusu değil). $x$'e göre kısmi türevde $x$'e bağlı terimlerin normal türevi alınır, diğer değişkenler sabit kabul edilir.

- $x^2 + y$'nin $x$'e göre kısmi türevi $2x$'tir ($y$ sabit).
- $x^2 + y$'nin $y$'ye göre kısmi türevi $1$'dir ($x^2$ sabittir, türevi sıfır).
- İfade $x^2 y$ olsaydı $y$'ye göre kısmi türev $x^2$ olurdu.
- $x + y^2$'nin $x$'e göre kısmi türevi $1$, $y$'ye göre kısmi türevi $2y$'dir.

### 7.5 Sayısal örnek

Soru (ekrandan, 01:45:00): $x_0 = 0{,}7$ ve $y_0 = 1{,}7$ alarak 0,08 hata ile doğrusal olmayan denklem takımını çözünüz.

$$x^2 + y - 3 = 0, \qquad x + y^2 - 5 = 0$$

Hoca başlangıç değerlerinin işlemi kısaltmak için böyle seçildiğini, sıfırdan başlanırsa da belli bir hataya kadar benzer sonuca ulaşılması gerektiğini söyledi.

**Sistemin kurulması:**

$$\begin{bmatrix} 2x & 1 \\ 1 & 2y \end{bmatrix} \begin{bmatrix} \Delta x \\ \Delta y \end{bmatrix} = -\begin{bmatrix} x^2 + y - 3 \\ x + y^2 - 5 \end{bmatrix}$$

**Birinci iterasyon** (ekrandan, 01:50:00): $x_0 = 0{,}7$ için $2x = 1{,}4$; $y_0 = 1{,}7$ için $2y = 3{,}4$. Fonksiyon değerleri $0{,}49 + 1{,}7 - 3 = -0{,}81$ ve $0{,}7 + 2{,}89 - 5 = -1{,}41$ (ara adım eklendi).

$$\begin{bmatrix} 1{,}4 & 1 \\ 1 & 3{,}4 \end{bmatrix} \begin{bmatrix} \Delta x \\ \Delta y \end{bmatrix} = -\begin{bmatrix} -0{,}81 \\ -1{,}41 \end{bmatrix}$$

Hoca bunu iki doğrusal denklem olarak yazdı: $1{,}4\,\Delta x + 1\cdot\Delta y = T_1$, $1\cdot\Delta x + 3{,}4\,\Delta y = T_2$. Slaytta sonuç $\Delta x = 0{,}31$, $\Delta y = 0{,}38$; yeni değerler $x = 0{,}7 + 0{,}31 = 1{,}01$ ve $y = 1{,}7 + 0{,}38 = 2{,}08$ olarak yazılmış. Hoca, slaytta sonucun doğrudan yazıldığını belirtti. Farklar 0,08'den büyük olduğu için iterasyon sürer.

> **Ders sonrası not:** Bu $2\times2$ sistem python ile çözüldüğünde $\Delta x \approx 0{,}357$, $\Delta y \approx 0{,}310$ bulunur; slayttaki $0{,}31$ ve $0{,}38$ büyük olasılıkla hatalıdır. Doğru değerlerle de iterasyon aynı köke, $(1, 2)$'ye, yakınsar.

**İkinci iterasyon** (ekrandan, 01:50:00): $2x = 2{,}02$, $2y = 4{,}16$; fonksiyon değerleri $-0{,}10$ ve $-0{,}34$ olarak yazılmış.

$$\begin{bmatrix} 2{,}02 & 1 \\ 1 & 4{,}16 \end{bmatrix} \begin{bmatrix} \Delta x \\ \Delta y \end{bmatrix} = -\begin{bmatrix} -0{,}10 \\ -0{,}34 \end{bmatrix}$$

Slayttaki sonuç $\Delta x = -0{,}01$, $\Delta y = -0{,}08$; yeni değerler $x = 1$, $y = 2$. İki fark da 0,08'den küçük ya da ona eşit olduğu için durulabilir.

> **Ders sonrası not:** $(1{,}01;\ 2{,}08)$ noktasında $f = 1{,}0201 + 2{,}08 - 3 = +0{,}10$ ve $g = 1{,}01 + 4{,}3264 - 5 = +0{,}34$'tür; slayttaki sağ tarafta işaretler ters yazılmış. Slayttaki $\Delta$ değerleri ($-0{,}01$, $-0{,}08$) doğru işaretle uyumludur (python ile kontrol edildi). Sistem çözülürken sağ taraf $-[0{,}10;\ 0{,}34]$ olmalıdır.

**Kontrol için bir adım daha.** Hoca isteğe bağlı bir adım daha attı: $x = 1$, $y = 2$ için $2x = 2$, $2y = 4$; fonksiyon değerleri $1 + 2 - 3 = 0$ ve $1 + 4 - 5 = 0$. Sistem $2\Delta x + \Delta y = 0$, $\Delta x + 4\Delta y = 0$ olur. Bu değerler denklemleri sağladığı için kökler bulunmuştur: $x = 1$, $y = 2$.

> **Ders sonrası not:** Hoca bu son sistem için "çözüme ulaşamıyoruz, bu denklemin çözümü yok" dedi. Doğrusu: matrisin determinantı $2\cdot 4 - 1\cdot 1 = 7 \ne 0$ olduğundan sistemin tek çözümü $\Delta x = \Delta y = 0$'dır. Düzeltmenin sıfır çıkması, kökün bulunduğunu ve iterasyonun durduğunu gösterir.

**Soru:** Yeni $x$ ve $y$ nasıl bulunuyordu? **Cevap:** $x_{i+1} = x_i + \Delta x_i$, $y_{i+1} = y_i + \Delta y_i$. Örneğin $0{,}7 + 0{,}31 = 1{,}01$; sonraki adımda bulunan yeni $\Delta x$ buna eklenince $1$ bulunur.

Hoca özetle şunu vurguladı: $\Delta x$'ler bulunurken birinci dereceden türevler alınarak doğrusal olmayan denklem doğrusal hale getirilir, kökler bu doğrusal dönüşüm üzerinden bulunur.

## 8. Sayısal türeve giriş

Son kısımda hoca bir sonraki bölüm olan sayısal türeve kısa bir giriş yaptı.

### 8.1 Sebep-sonuç ve değişim

Bilim sebep-sonuç ilişkisi üzerinden ilerler. Bir sonucu etkileyen sebepler bilinirse geleceğe yönelik tahmin yapılabilir. Hareket halindeki bir aracın konumunu etkileyen değişken hızdır; hızı etkileyen ise hızın hızı, yani ivmedir. Bu ilişkiyi açıklamak için sebepte bir değişiklik yapılır ve sonuçtaki değişiklik ölçülür. Hoca burada Einstein'a atfedilen "aynı şeyleri tekrar tekrar yapıp farklı sonuçlar beklemek delilik" sözünü hatırlattı: bir fonksiyona aynı girdiyi verirseniz hep aynı çıktıyı alırsınız; bilgi, girdiler değiştirildiğinde çıktının nasıl değiştiğinden gelir. Bu değişim türev olarak karşımıza çıkar.

Slayttaki örnekler (ekrandan, 01:55:00):

- Mühendislikte birçok yasa ve genelleştirme, fiziksel dünyada karşılıkları olan değişimlerin tahmin edilmesine dayanır.
- Newton'un ikinci yasası temel bir örnektir; bir cismin hızı, konumunun zamana göre değişimiyle ilgilidir: $V = \dfrac{dX}{dt}$. Hoca bunu $t_1$ ve $t_2$ anlarındaki konumların farkının zaman farkına oranı olarak yazdı.
- Isı geçişleri sıcaklık farkındaki değişime bağlı olarak ifade edilir.
- Bir bobinin uçlarındaki gerilim farkı üzerinden geçen akımın değişimine göre, bir kondansatörün üzerinden geçen akım ise uçları arasındaki gerilim değişimine göre ifade edilir: $V_L = L\dfrac{di_L}{dt}$, $i_c = C\dfrac{dv_c}{dt}$.

Hoca bobin örneğinde girişte zamana bağlı sinüzoidal bir akım düşünmeyi önerdi: akım zamanla değiştikçe gerilimde de bir değişim (potansiyel fark) oluşur.

### 8.2 Türev bir fark işlemidir

Türevin (derivation) özü farktır. Sürekli fonksiyonlarda buna diferansiyel (differential), ayrık (discrete) durumlarda fark (difference) denir; "differentiate" fiili ayırt etmek, fark etmek anlamından gelir. Hoca ayrık durumun ilerideki sinyal derslerinde de karşılarına çıkacağını söyledi.

Hoca ayrık bir veri örneği verdi (ekrandan, 02:00:00): bölümü seçen öğrenci sayısı yıllara göre 80, 80, 85, 90, 100 olsun. İlk iki yıl arasında değişim yoktur, yani türev sıfırdır. Sonra her yıl 5 artış vardır; bu eğilimle bir sonraki yıl 95 beklenir. Gerçekte 100 gelirse bir hata ile karşılaşılmıştır ve tahmin revize edilir (belki sonraki yıl 107-110 civarı). Değişimden yola çıkarak geleceğe yönelik tahmin yapılabildiği için türev önemlidir.

Hoca sezgi için bir benzetme kullandı: farkın tersi toplamdır. Yoğurda su eklerseniz ayran olur; ayran bir "yoğurt türevi"dir. Ayrandan suyu çıkarırsanız, yani tersten giderseniz yoğurdu bulursunuz; bu da integral almaya benzer. Bir sonraki durumdan bir önceki durumun farkını almak, değişim hakkında bilgi verir.

### 8.3 Tanım, bağımlı ve bağımsız değişkenler

Slayttaki tanımlar (ekrandan, 02:05:00):

- Türev, bağımlı bir değişkenin bağımsız bir değişkene göre değişme miktarıdır.
- Analitik olarak türev ya da integral almanın mümkün olmadığı yerlerde sayısal türev ya da sayısal integral işlemleri kullanılmalıdır. Birçok olayda değişim oranları kullanılır.
- Geometrik olarak türev, bir fonksiyona ait eğrinin herhangi bir $x$ noktasında yatayla yaptığı açı, diğer bir ifadeyle $x$ noktasındaki teğetinin eğimidir.
- Sayısal türev, bir fonksiyonun bağlı olduğu değişkenlere göre değişim hızının bir ölçüsüdür.

$y = f(x_1, x_2, \dots, x_n)$ yazıldığında $y$ bağımlı, $x_i$'ler bağımsız değişkenlerdir. Hoca bağımsız değişkenlerin her zaman gerçekten bağımsız olmayabileceğini ekledi: örneğin $x_3 = f(t)$ ise $t$ değiştikçe $x_3$, $x_3$ değiştikçe $y$ değişir.

Türevin tanımı ve sayısal karşılığı (ekrandan, 02:05:00):

$$f'(x) = \frac{\partial f(x)}{\partial x} = \lim_{\Delta x \to 0} \frac{\Delta f(x)}{\Delta x}, \qquad \frac{\Delta f(x)}{\Delta x} = \frac{f(x_i + \Delta x) - f(x_i)}{\Delta x}$$

Slayttaki şekilde $f(x)$ eğrisi, $x_0$ noktasındaki teğet ve $x_1$ ile $x_0$ noktalarından geçen kiriş gösterilir. Analitik yolda fonksiyonun türevi alınıp $x_0$ yerine konur. Bunun yerine $x_0$'da fonksiyona teğet olan doğru ($y = ax + b$) bulunabilirse türev almaktan ve kalabalık işlemden kurtulunur; hoca bunun regula falsi yönteminde gördükleri fikre benzediğini hatırlattı. Sayısal türevde $\Delta x$ çok küçük ama sonlu bir artım olarak alınır ve fonksiyondaki değişimin bu artıma oranı hesaplanır.

### 8.4 Neden sayısal türev?

**Soru:** $y = \sin x$'in türevi nedir? **Cevap:** $\cos x$. **Soru:** Bunu nereden biliyoruz? **Cevap:** Bir öğrenci "ezberledik" dedi; hoca ya ezberden ya da limit tanımıyla, yani kağıt üzerinde analitik çözümle bulunduğunu söyledi.

Ama fonksiyon $\sin^2 x + \cos x \cdot e^{x} \cdot x^3 \ln x$ gibi uzayıp giden, bölümler ve $e^{5x}$, $x^x$ gibi terimler içeren bir ifade olsaydı türevi analitik olarak almak ya çok zor ya da pratikte imkansız olurdu. Bir öğrenci iki tarafın logaritmasını alarak yapılabileceğini, ama uzun süreceğini söyledi; hoca, yapabiliyorsa sonuca ulaşıp paylaşmasını istedi. Bu tür durumlarda, sayısal analiz dersinin girişinde olduğu gibi, sayısal türeve başvurulur. İleri farklar, geri farklar ve Taylor serilerine dayalı teknikler sonraki derse bırakıldı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00): $\begin{bmatrix} 3{,}6 & 2{,}4 & -1{,}8 \\ 4{,}2 & -5{,}8 & 2{,}1 \\ 0{,}8 & 3{,}5 & 6{,}5 \end{bmatrix} X = \begin{bmatrix} 6{,}3 \\ 7{,}5 \\ 3{,}7 \end{bmatrix}$ sistemini Cholesky (LU) yöntemiyle çözünüz.

> **Çözüm:** $L = \begin{bmatrix} 3{,}6 & 0 & 0 \\ 4{,}2 & -8{,}6 & 0 \\ 0{,}8 & 2{,}96 & 8{,}4 \end{bmatrix}$, $U = \begin{bmatrix} 1 & 0{,}67 & -0{,}5 \\ 0 & 1 & -0{,}49 \\ 0 & 0 & 1 \end{bmatrix}$. $LY = C$'den $Y = (1{,}75;\ -0{,}02;\ 0{,}28)$; $UX = Y$'den $x_3 = 0{,}28$, $x_2 = 0{,}12$, $x_1 = 1{,}81$. Ayrıntı Bölüm 3'te.

**Soru 2** (ekrandan, 01:15:00): $-x + 4y - 3z = -8$, $3x + y - 2z = 9$, $x - y + 4z = 1$ denklem takımını Jacobi iterasyon yöntemiyle çözünüz. Başlangıç değerleri 0, hata 0,001.

> **Çözüm:** Köşegen düzeni için ilk iki denklem yer değiştirir; $x = (9 - y + 2z)/3$, $y = (-8 + x + 3z)/4$, $z = (1 - x + y)/4$. Sıfır başlangıçla ilk iterasyon $(3;\ -2;\ 0{,}25)$. Derste tablo $(1,1,1)$ başlangıcıyla verildi ve yaklaşık 13 iterasyonda $x = 3$, $y = -2$, $z = -1$'e ulaşıldı. Ayrıntı Bölüm 4.3'te.

**Soru 3** (ekrandan, 01:25:00): Aynı denklem takımını Gauss-Seidel iterasyon yöntemiyle çözünüz. Hata 0,001.

> **Çözüm:** $(1,1,1)$ başlangıçla ilk iterasyon $x = 3{,}33$, $y = -0{,}417$, $z = -0{,}688$; 8. iterasyonda $x = 3$, $y = -2$, $z = -1$. Ayrıntı ve slayttaki tablo düzeltmeleri Bölüm 5.2'de.

**Soru 4** (ekrandan, 01:45:00): $x^2 + y - 3 = 0$ ve $x + y^2 - 5 = 0$ doğrusal olmayan denklem takımını $x_0 = 0{,}7$, $y_0 = 1{,}7$ alarak 0,08 hata ile çözünüz.

> **Çözüm:** $\begin{bmatrix} 2x & 1 \\ 1 & 2y \end{bmatrix}\begin{bmatrix}\Delta x \\ \Delta y\end{bmatrix} = -\begin{bmatrix} x^2+y-3 \\ x+y^2-5 \end{bmatrix}$. Slayttaki iki iterasyon $(1{,}01;\ 2{,}08)$ ve $(1;\ 2)$ değerlerini verir; kök $x = 1$, $y = 2$. Birinci adımın doğru düzeltmesi $\Delta x \approx 0{,}357$, $\Delta y \approx 0{,}310$'dur (python ile kontrol edildi). Ayrıntı Bölüm 7.5'te.

**Soru 5** (derste sözlü, 01:42:08): Örnekteki birinci denkleme $z^3$, ikinci denkleme $z^2$ gibi bir terim eklenseydi kısmi türev matrisi nasıl değişirdi?

> **Çözüm:** Bir öğrenci $z$'ye göre kısmi türevlerin ekleneceğini söyledi. Birinci denklemin $z$'ye göre kısmi türevi $3z^2$, ikinci denklemin $2z$ olur; vektöre $\Delta z$ eklenir ve üçüncü bir denklem gerekir, matris $3\times3$ olur. Bir öğrenci $x$'e göre türev alınırken $z^3$'ün sabit sayılıp sayılmayacağını sordu; hoca kısmi türevlerin sırayla önce $x$'e, sonra $y$'ye, sonra $z$'ye göre alındığını, $3z^2$'nin $z$ sütununa ait olduğunu açıkladı.

**Soru 6** (derste sözlü, 02:01:57): $y = \sin x$'in türevi nedir, bunu nereden biliyoruz? Fonksiyon $\sin^2 x + \cos x \cdot e^x \cdot x^3 \ln x$ gibi uzun bir ifade olsaydı türevi nasıl bulurduk?

> **Çözüm:** $(\sin x)' = \cos x$; bu sonuç ezberden ya da limit tanımıyla analitik olarak bulunur. Uzun ve karmaşık ifadelerde analitik türev çok zor ya da pratikte imkansız olduğu için sayısal türev kullanılır: $\dfrac{f(x_i + \Delta x) - f(x_i)}{\Delta x}$ ile küçük bir $\Delta x$ için yaklaşık değer hesaplanır.

## Dersin Toparlaması

Bu derste doğrusal denklem sistemleri bölümü tamamlandı. Dolaysız yöntemlerin sonuncusu olan Cholesky (LU) yönteminde katsayılar matrisi bir alt üçgen ve köşegeni 1 olan bir üst üçgen matrisin çarpımına ayrıştırıldı; çözüm önce $LY = C$ ile ileri, sonra $UX = Y$ ile geri yerine koyarak bulundu. Dolaylı yöntemlerden Jacobi ve Gauss-Seidel iterasyonlarında aynı hazırlık adımları (köşegene en büyük katsayıyı getirmek ve her denklemden bir bilinmeyeni çekmek) yapıldı. Jacobi bir önceki iterasyonun değerlerini toplu kullanırken Gauss-Seidel en son bulunan değeri hemen kullandığı için aynı örnekte daha az iterasyonda yakınsadı.

Doğrusal olmayan denklem takımlarında iki değişkenli Taylor açılımının birinci dereceden kısmının sıfıra eşitlenmesiyle, her adımda kısmi türevler matrisinden oluşan doğrusal bir sistem elde edildi ve kökler bu düzeltmelerle iteratif olarak bulundu. Hoca bu konunun optimizasyon ve yapay zeka arama algoritmalarıyla bağını benchmark fonksiyonları üzerinden gösterdi. Son olarak sayısal türeve giriş yapıldı: türev bir fark işlemidir ve analitik türevin zor olduğu yerlerde sayısal yöntemlerle hesaplanır. Bir sonraki derste sayısal türev yöntemleri (ileri fark, geri fark, Taylor serisine dayalı yöntemler) ile devam edilecek; ardından sayısal integral, regresyon, interpolasyon ve diferansiyel denklemler konuları gelecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
