# Ders 10 Genişletilmiş Notu: Azalt ve Yönet, Böl ve Yönet, Master Teoremi, Merge Sort ve Quicksort

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kaba Kuvvetten Sonra: Azalt ve Yönet
- 2. Top-down ve Bottom-up Yaklaşım
- 3. Azaltma Türleri ve Örnekleri
- 4. Böl ve Yönet Yaklaşımı
- 5. Master Teoremi
- 6. Karmaşıklık Aynıysa Hangisi? Fonksiyon Çağrısı Yükü
- 7. Merge Sort ve Quicksort Karşılaştırması
- 8. Merge Sort
- 9. Quicksort ve Hoare Bölmesi
- 10. Quicksort'un Analizi
- 11. Böl ve Yönet ile Çözülen Diğer Problemler
- 12. Azalt ve Yönete Ek Örnekler: Insertion Sort ve Topolojik Sıralama
- 13. İkili Aramanın Analizine Dönüş
- Örnek Sorular
- Dersin Toparlaması

## 1. Kaba Kuvvetten Sonra: Azalt ve Yönet

Önceki derste kaba kuvvet (brute force) çözümleri ve kapsamlı arama (exhaustive search) işlenmişti. Bu derste ilk akla gelen çözümler yerine, mühendislikte çok sık kullanılan iki yaklaşım ele alındı: azalt ve yönet (decrease and conquer) ile böl ve yönet (divide and conquer). Hoca bu yaklaşımların kaba kuvvetten daha iyi olup olmadığını ve her zaman daha iyi olup olmadığını tartışacaklarını söyledi. Bu derste sıra tersten izlendi: önce azalt ve yönet, sonra böl ve yönet anlatıldı.

Azalt ve yönet, problemdeki örnek (instance) sayısını belirli bir ölçüde azaltarak çözüme ulaşmayı hedefler. $n$ örnekli bir problem, daha küçük bir alt probleme indirgenir; alt problemin çözümünden asıl problemin çözümü elde edilir. Ekrandaki şemada bu akış şöyle çizildi (ekrandan, 00:15:00):

```text
n boyutlu problem
   -> n-1 boyutlu alt problem
      -> alt problemin çözümü
         -> asıl problemin çözümü
```

Yaklaşımın üç alt türü vardır:

- Sabit miktarda azaltma (decrease by a constant; en sık biçimi birer birer azaltma, decrease by one).
- Sabit oranda azaltma (decrease by a constant factor).
- Değişken miktarda azaltma (variable size decrease).

## 2. Top-down ve Bottom-up Yaklaşım

Örnek problem $a^n$'nin hesaplanmasıdır. Hoca bunun için teknik olarak iki yaklaşım olduğunu söyledi: iteratif ve rekürsif. Bunlar sırasıyla bottom-up ve top-down diye de anılır. Hoca hangisinin hangisine karşılık geldiğini sordu.

**Soru:** Bottom-up yaklaşım rekürsif yaklaşım mıdır? (Sohbetten gelen cevap bu yöndeydi.)
**Cevap:** Hayır, tersidir. Bottom-up iteratif yaklaşıma karşılık gelir, çünkü aşağıdan yukarıya, alt problemleri birleştirerek ilerlenir: önce $a\cdot a$ ile $a^2$, sonra bir daha çarpılarak $a^3$, $a^4$, $a^5$ ve sonunda $a^n$ bulunur. Top-down ise rekürsif yaklaşımdır: problem alınıp alt problemlere bölünür; $a^n = a^{n-1}\cdot a$, sonra $a^{n-1}=a^{n-2}\cdot a$ diye aşağı inilir.

Rekürsif tanım şöyledir (ekrandan, 00:15:00):

$$
f(n)=\begin{cases} f(n-1)\cdot a & n>0 \\ 1 & n=0 \end{cases}
$$

Her adımda bir çarpma yapılıp problem bir küçüldüğü için bu, birer birer azaltmanın (decrease by one and conquer) örneğidir.

## 3. Azaltma Türleri ve Örnekleri

### 3.1 Sabit oranda azaltma: $a^n$ ve ikili arama

Aynı $a^n$ problemi ikiye bölerek de çözülebilir; bu sabit oranda azaltmadır. $n$ çift ise $a^n=(a^{n/2})^2$ yazılır. $n$ tek ise bu formül doğrudan geçerli olmaz; $(a^{(n-1)/2})^2$ yazılır, eksik kalan bir $a$ da ayrıca çarpılarak tamamlanır. Başlangıç koşulu yine $n=0$ için $1$'dir (ekrandan, 00:15:00):

$$
a^n=\begin{cases} (a^{n/2})^2 & n \text{ çift} \\ (a^{(n-1)/2})^2\cdot a & n \text{ tek} \\ 1 & n=0 \end{cases}
$$

İkili arama (binary search) sabit oranda azaltmanın en güzel örneğidir. Hoca sıralı bir dizi örneği verdi: 1, 4, 8, 12, 22, 38. Dizi sıralı olduğu için orta noktaya bakılır; aranan değer (örneğin 38) ortadakinden büyükse sağa, (örneğin 1) küçükse sola gidilir. Her turda bakılacak eleman sayısı yarıya iner. Önemli olan şudur: yarıya indirildiğinde iki tarafla birden çalışmaya devam edilmez, bir taraf tamamen devre dışı bırakılır. Bu yüzden ikili arama azalt ve yönetin sabit oranda azaltma alt türünü çok iyi temsil eder. Örnek sayısını bu kadar hızlı azaltma imkânı varsa tercih edilir; analiz genelde logaritmik bir karmaşıklıkla sonuçlanır. İkili aramanın rekürans bağıntısı dersin sonunda yeniden ele alındı (bkz. Bölüm 13).

### 3.2 Değişken miktarda azaltma: Öklid algoritması

En büyük ortak bölen (greatest common divisor) probleminde iki sayının birbirine göre modu alınarak sayılar küçültülür (ekrandan, 00:15:00):

$$
\gcd(m,n)=\gcd(n,\; m \bmod n)
$$

Buna değişken miktarda azaltma denmesinin sebebi, her adımda azalma miktarının alınan değere, yani mod sonucuna göre değişmesidir.

## 4. Böl ve Yönet Yaklaşımı

### 4.1 Tanım ve adımlar

Ekranda böl ve yönetin üç adımı yazıldı (ekrandan, 00:20:00):

- Problemin örneği, aynı problemin daha küçük birkaç örneğine, ideal olarak yaklaşık eşit boyutlu parçalara bölünür.
- Küçük örnekler çözülür (genellikle rekürsif olarak; örnekler yeterince küçülünce bazen farklı bir algoritma kullanılır).
- Gerekirse küçük örneklerin çözümleri birleştirilerek asıl problemin çözümü elde edilir.

Azalt ve yönetten farkı şudur: böl ve yönette bölünen parçaların hepsi ya da en azından bir kısmı mutlaka çözülür. Genelde iki parçaya bölünür ve iki parça da çözülür. İkiden fazla parçaya bölmek de mümkündür; hoca çok yollu (multiway) merge sort'ta üçe ya da dörde bölünebileceğini söyledi.

### 4.2 Paralel işleme

Hoca böl ve yönetin asıl gücünün paralel donanımda ortaya çıktığını vurguladı. İşlemcinin çekirdek sayısı ya da işlemci sayısı birden fazlaysa, parçalar farklı çekirdeklere verilir ve algoritma çok daha verimli hale gelir. Örnek olarak görüntü işleme verildi: bir resim parçalara ayrılır, her parçada filtre gezdirme işi farklı bir çekirdeğe atanır ve işlem hızlanır. Böl ve yönet, sıralı (sequential) algoritmalara bazı durumlarda daha düşük karmaşıklık getirirken, paralel imkân varsa onları daha da verimli kılar.

## 5. Master Teoremi

### 5.1 Genel böl ve yönet bağıntısı

Böl ve yönet algoritmalarının analizi için önce bir rekürans bağıntısı yazılır. Genel böl ve yönet bağıntısı (general divide-and-conquer recurrence) şudur (ekrandan, 00:25:00):

$$
T(n) = a\,T(n/b) + f(n)
$$

Hoca harflerin ne anlama geldiğini sordu. Bir öğrenci ekrandaki İngilizce açıklamaları Türkçeye çevirdi; hoca eksikleri tamamladı:

- $b$: problemin kaça bölündüğü (number of division). İkili aramada, merge sort'ta ve quicksort'ta çoğunlukla 2'dir.
- $a$: bölünen parçalardan kaç tanesinin çözüldüğü (instances). Merge sort ve quicksort'ta iki taraf da çözüldüğü için $a=2$'dir.
- $f(n)$: problemi küçük parçalara bölmek ve çözümlerini birleştirmek için harcanan zaman. İş bölmede, birleştirmede ya da ikisinde birden yapılabilir.

Hoca burada bir karşılaştırma yaptı: merge sort'ta bölerken çaba harcanmaz, birleştirirken harcanır; quicksort'ta tam tersi, bölerken çaba harcanır, birleştirirken harcanmaz.

### 5.2 Teoremin ifadesi

$f(n)\in\Theta(n^d)$ ve $d\ge 0$ ise (ekrandan, 00:25:00):

$$
T(n)\in\begin{cases}
\Theta(n^d) & a<b^d \\
\Theta(n^d\log n) & a=b^d \\
\Theta(n^{\log_b a}) & a>b^d
\end{cases}
$$

$f(n)$ sabit bir sayı olabilir, $n$, $n^2$ olabilir; buna göre $d$ bulunur. Hoca bu bağıntının önceki hafta görülen geriye doğru yerine koyma (backward substitution) ile de çözülebileceğini, ama böl ve yönet algoritmaları için bu teoremin oluşturulduğunu ve problem çözümünde sıklıkla kullanıldığını söyledi.

**Soru:** $a$ ve $b$ kaçtan büyük ya da büyük eşit olmalıdır?
**Cevap:** Bir öğrenci önce $b$'nin en az 1 olabileceğini düşündü; hoca $b=1$ olursa bölme yapılmamış olacağını, bu yüzden $b>1$ olması gerektiğini söyledi. Öğrenci $a$'nın sıfır olmaması gerektiğini ekledi; hoca $a\ge 1$ diye tamamladı. Koşullar: $d\ge 0$, $a\ge 1$, $b>1$ (ekrandan, 00:30:00).

### 5.3 Örnek: $n$ sayının ikiye bölerek toplanması

$a_0 + a_1 + \dots + a_{n-1}$ toplamı normalde bir döngüyle hesaplanır. Böl ve yönetle ise toplam iki gruba ayrılır (ekrandan, 00:35:00):

$$
a_0+\dots+a_{n-1} = (a_0+\dots+a_{\lfloor n/2\rfloor-1}) + (a_{\lfloor n/2\rfloor}+\dots+a_{n-1})
$$

Bağıntı $A(n)=2A(n/2)+1$'dir. İkiye bölündüğü için $b=2$; iki taraf da toplanmak zorunda olduğu için $a=2$.

**Soru:** Buradaki $+1$ neye karşılık gelir?
**Cevap:** Bir öğrenci "en ince adımdaki toplama işlemi" dedi. Hoca bunu düzelterek açıkladı: her bölmede iki yarının sonuçlarını birleştirmek için en sonda tek bir toplama yapılır; iki değer birbirine toplanır. Bu tek işlem $+1$'dir.

$f(n)=1$ sabit olduğu için $f(n)\in\Theta(n^0)$ ve $d=0$'dır; $n^0$ her $n$ için 1'e eşittir. Şimdi $a=2$, $b=2$, $d=0$ ile $2>2^0$ olduğundan üçüncü durum geçerlidir (ekrandan, 00:25:00):

$$
A(n)\in\Theta(n^{\log_b a})=\Theta(n^{\log_2 2})=\Theta(n)
$$

## 6. Karmaşıklık Aynıysa Hangisi? Fonksiyon Çağrısı Yükü

Hoca, iteratif toplamanın da $\Theta(n)$ olduğunu hatırlatıp hangisinin daha avantajlı olduğunu sordu.

**Soru:** Bu, veri miktarına bağlı değil mi?
**Cevap:** Hayır; iteratif çözüm de böl ve yönet de $\Theta(n)$'dir. 10 sayı ile bir milyar sayı arasında büyüme derecesi açısından ikisi arasında fark yoktur.

**Soru:** Fark yer karmaşıklığında (space complexity) olabilir mi?
**Cevap:** Hocanın vurguladığı fark fonksiyon çağrısı yüküdür (function call overhead). Problemi alt parçalara ayırırken her seferinde bir fonksiyon çağrısı yapılır; sayı çoksa çağrı sayısı da artar. İteratif çözümde fonksiyon çağrısı yoktur.

> **Hocanın vurgusu:** Karmaşıklıkları eşit iki çözümden biri böl ve yönet, diğeri iteratifse, böl ve yönet fonksiyon çağrıları yüzünden daha fazla zaman harcar ve tercih edilmez. Böl ve yönet kullanılıyorsa büyüme derecesinde bir avantaj sağlamalıdır. Örneğin selection sort $n^2$ iken böl ve yönetle merge sort $n\log n$'dir; sıralamada böl ve yönet bu avantajı sağlar.

## 7. Merge Sort ve Quicksort Karşılaştırması

Ekranda iki algoritmanın karmaşıklıkları yan yana yazıldı (ekrandan, 00:40:00):

| Algoritma | En iyi | Ortalama | En kötü | Kararlılık |
|---|---|---|---|---|
| Merge sort | $\Theta(n\log n)$ | $\Theta(n\log n)$ | $\Theta(n\log n)$ | Kararlı (stable) |
| Quicksort | $\Theta(n\log n)$ | $\Theta(n\log n)$ | $\Theta(n^2)$ | Kararsız (unstable) |

Merge sort'un dezavantajı, özellikle quicksort'a göre ek alan kullanmasıdır: bölünen iki parça başka bir alana kopyalanır; ekranda bu yer karmaşıklığı $O(n)$ diye yazıldı. Quicksort'un en kötü durumu $n^2$'dir; ortalama durum da $n\log n$ olsa da yaklaşık $1.4\,n\log n$'dir (bkz. Bölüm 10).

### 7.1 Kararlılık (stability)

Hoca bir sıralama algoritmasının kararlı ya da kararsız olmasının ne demek olduğunu sordu.

**Soru:** Quicksort aynı değerli iki elemanı düzgün işleyemeyebilir mi, kodda ek değişiklik gerekir mi?
**Cevap:** Konu bu değil; iki algoritma da aynı değerleri sıralar. Ekrandaki örnekte 1 2 3 2 0 5 dizisi her iki algoritmayla da 0 1 2 2 3 5 olur (ekrandan, 00:40:00). Önemli olan, aynı değere sahip elemanların ilk dizideki göreli sıralarını koruyarak sıralanmasıdır. Sırayı koruyorsa algoritma kararlıdır. Merge sort kararlıdır; quicksort bu konuda söz vermez, sıraladığı iki aynı değer dizideki ilk sıralarından farklı sırada çıkabilir.

### 7.2 Diğer farklar

Hoca merge sort'un büyük boyutlu verilerde verimli çalıştığını, quicksort'un daha çok küçük boyutlu verilerde tercih edildiğini söyledi. Sohbetten bir öğrencinin eklemesini de aktardı: bağlı listede (linked list) sıralama yapılacaksa genelde merge sort tercih edilir; dizi (array) yapısında da merge sort başarılı sonuç verir.

> **Ders sonrası not:** Pratikte quicksort, bellek içi dizilerde büyük veriler için de çok yaygın kullanılır; merge sort ise büyük olasılıkla daha çok bağlı listelerde, kararlılık gereken durumlarda ve dış bellekte (external) sıralamada öne çıkar. Hocanın "quicksort küçük veriler için" ifadesi bu bağlamda genel bir kural olarak alınmamalıdır.

## 8. Merge Sort

### 8.1 Sözde kod

Merge sort iki temel adımdan oluşur: veri setinin bölünmesi ve bölünen parçaların birleştirilmesi. Her turda veri seti ortadan ikiye bölünür; asıl iş birleştirme sırasında yapılır (ekrandan, 00:40:00):

```text
MergeSort(A[0..n-1])
  if n > 1
    copy A[0..floor(n/2)-1] to B[0..floor(n/2)-1]
    copy A[floor(n/2)..n-1] to C[0..ceil(n/2)-1]
    MergeSort(B[0..floor(n/2)-1])
    MergeSort(C[0..ceil(n/2)-1])
    Merge(B, C, A)
```

**Soru:** Bu sözde kodda durma (başlangıç) koşulu nedir?
**Cevap:** Bir öğrenci "$n$'nin birden büyük olması" dedi; hoca onayladı. Merge sort $n=1$ olduğunda durur. $n>1$ olduğu sürece elemanların sol yarısı yeni bir diziye, sağ yarısı başka bir diziye kopyalanır ve fonksiyon kendini çağırır. Bu, tek eleman kalana kadar sürer; tek eleman kalınca birleştirme başlar ve yukarı doğru birleştirerek çıkılır.

### 8.2 Merge işlemi

Merge, sıralı iki diziyi ($B$ ve $C$) $A$'da birleştirir (ekrandan, 00:45:00):

```text
Merge(B[0..p-1], C[0..q-1], A[0..p+q-1])
  i <- 0; j <- 0; k <- 0
  while (i < p) and (j < q) do
    if B[i] <= C[j]
      A[k] <- B[i]; i <- i+1
    else
      A[k] <- C[j]; j <- j+1
    k <- k+1
  if i = p
    copy C[j..q-1] to A[k..p+q-1]
  else
    copy B[i..p-1] to A[k..p+q-1]
```

$i<p$ ve $j<q$ olduğu sürece iki dizinin başındaki elemanlardan küçük olan $A$'ya yazılır ve ilgili indis artırılır. Dizilerden biri bitince öbürünün kalan kısmı $A$'nın sonuna kopyalanır. Hoca bunun veri yapıları dersinde görülen, sıralı iki dizinin birleştirilmesi olduğunu hatırlattı. Yazılırken `B[i] <= C[j]` karşılaştırmasındaki eşitlik, eşit elemanlarda soldaki dizinin elemanını önce yazar; merge sort'un kararlılığı buradan gelir.

### 8.3 Rekürans bağıntısı ve çözümü

Hoca ekrandaki bağıntıyı yorumlayacak birini aradı; katılım olmayınca kendisi açıkladı. Dizi ikiye bölündüğü için $b=2$, iki taraf da çözüldüğü için $a=2$'dir. Asıl iş merge sırasında yapıldığı için $f(n)$ yerine $C_{merge}(n)$ yazılır. Tek eleman kalınca iş yapılmadığından $C(1)=0$'dır (ekrandan, 00:45:00):

$$
C(n) = 2C(n/2) + C_{merge}(n),\quad n>1,\quad C(1)=0
$$

$C_{merge}(n)$'in en kötü durumunu bulmak için ekrandaki örnek dizi kullanıldı: 8 3 2 9 7 1 5 4. Bu dizi ikiye bölünüp iki yarı sıralanınca 2 3 8 9 ve 1 4 5 7 elde edilir (ekrandan, 00:45:00). En kötü durumu göstermek için hoca dönüşümlü gelen iki yarı kullandı: 1 3 5 7 ve 2 4 6 8. Birleştirmede 1 ile 2, sonra 2 ile 3, 3 ile 4, 4 ile 5, 5 ile 6, 6 ile 7 ve en son 7 ile 8 karşılaştırılır. Toplam $7 = n-1$ karşılaştırma yapılır ve 1 2 3 4 5 6 7 8 elde edilir. Bu yüzden:

$$
C_{worst}(n) = 2C_{worst}(n/2) + n - 1
$$

$f(n)=n-1\in\Theta(n^1)$ olduğundan $d=1$. $a=2$, $b=2$ ve $2=2^1$ olduğu için ikinci durum geçerlidir: $\Theta(n^d\log n)=\Theta(n\log n)$. Böylece merge sort $\in\Theta(n\log n)$ bulunur.

## 9. Quicksort ve Hoare Bölmesi

### 9.1 Temel fikir

Quicksort'ta merge sort'tan farklı olarak bütün iş bölme sırasında yapılır. Dizi ortadan ikiye ayrılmaz; seçilen pivot elemanın sıralı dizide olması gereken yere yerleşmesi istenir. Ekranda bu durum şöyle yazıldı (ekrandan, 00:50:00):

$$
\underbrace{A[0]\dots A[s-1]}_{\text{hepsi } \le A[s]}\quad A[s]\quad \underbrace{A[s+1]\dots A[n-1]}_{\text{hepsi } \ge A[s]}
$$

Örnek dizi 5 3 1 9 8 2 4 7'dir. Pivot 5 seçilirse, dizi sıralandığında (1 2 3 4 5 7 8 9) 5'in yeri beşinci sıradır. 5 yerine konduktan sonra dizi o noktadan ikiye ayrılır; sonraki turda bir yanda 1 2 3 4'lü kısım, öbür yanda 7 8 9'lu kısım üzerinde çalışılır. Her turda bir pivot seçilerek dizinin nereden bölüneceğine karar verilir.

### 9.2 Bölme izinin adım adım çözümü

Pivot 5'tir. Soldan $i$, sağdan $j$ ile ilerlenir. Amaç 5'ten büyükleri sağa, küçükleri sola aktarmaktır; büyük değerler soldan, küçük değerler sağdan alınır (ekrandan, 00:50:00).

- $i$ soldan ilerler: 3, 5'ten büyük mü? Hayır. 1? Hayır. 9? Evet, $i$ 9'da durur.
- $j$ sağdan ilerler: 7, 5'ten küçük mü? Hayır. 4? Evet, $j$ 4'te durur.
- 9 ile 4 yer değiştirir: 5 3 1 4 8 2 9 7.
- $i$ bir sonraki büyük elemanda (8), $j$ bir sonraki küçük elemanda (2) durur; 8 ile 2 yer değiştirir: 5 3 1 4 2 8 9 7.
- $i$ ve $j$ ilerlemeye devam edince $j$, $i$'nin gerisine düşer; bu, dizinin tamamının gezildiği anlamına gelir.
- Pivot 5, $j$'nin gösterdiği 2 ile yer değiştirir: 2 3 1 4 5 8 9 7.

Artık 5 olması gereken yerdedir: solunda 5'ten küçükler, sağında 5'ten büyükler vardır. Hoca bunu "bir taşla iki kuş vurmak" diye anlattı: tek bir değişimde küçük eleman sola, büyük eleman sağa aktarılır. Sol ve sağ kısımlar hâlâ sıralı değildir, bölme noktası 5 olur ve iki taraf ayrı ayrı ele alınır.

Bir alt seviyede sol kısım 2 3 1 4'tür ve pivot 2'dir. 3, 2'den büyüktür ($i$ durur); sağdan 4, 2'den küçük değildir, 1 ise küçüktür ($j$ durur). 3 ile 1 yer değiştirir: 2 1 3 4. Sonra pivot 1 ile yer değiştirir: 1 2 3 4. 2 yerine yerleşmiştir; solunda tek eleman kaldığı için orada bir şey yapılmaz, 3 ile 4 kontrol edilir. Aynı işlem 8 9 7 için de yapılınca sonuçta 1 2 3 4 5 7 8 9 elde edilir.

### 9.3 Quicksort sözde kodu

Bölme, sol indis sağ indisten küçük olduğu sürece devam eder. Bölme noktası Partition algoritmasından gelir, sonra iki taraf rekürsif sıralanır (ekrandan, 00:50:00):

```text
Quicksort(A[l..r])
  if l < r
    s <- Partition(A[l..r])
    Quicksort(A[l..s-1])
    Quicksort(A[s+1..r])
```

### 9.4 Hoare bölmesi

Hoare'un önerdiği bölme yaklaşımında pivot dizinin en soldaki elemanı $A[l]$'dir (ekrandan, 00:55:00):

```text
HoarePartition(A[l..r])
  p <- A[l]
  i <- l; j <- r+1
  repeat
    repeat i <- i+1 until A[i] >= p
    repeat j <- j-1 until A[j] <= p
    swap(A[i], A[j])
  until i >= j
  swap(A[i], A[j])    // i >= j olduktan sonra yapılan son takası geri al
  swap(A[l], A[j])
  return j
```

$i$, pivottan büyük ya da eşit bir eleman bulunana kadar sağa; $j$, pivottan küçük ya da eşit bir eleman bulunana kadar sola ilerler. İkisi de bulununca yer değiştirilir. Bu, $i$ $j$'yi geçene kadar sürer. Hoca döngüden çıkışta iki durum olduğunu söyledi: eleman sayısına göre $i$ ile $j$ birbirini geçebilir ya da üst üste gelebilir. Döngünün son turundaki takas, $i\ge j$ olduktan sonra yapıldığı için yanlıştır; bu yüzden döngüden çıktıktan sonra bir takas daha yapılarak geri alınır. En sonda dizinin başındaki pivot, $j$'nin gösterdiği elemanla yer değiştirir ve $j$ döndürülür. Önceki örnekte 5, 2'nin yerine konmuş ve 2 3 1 4 5 8 9 7 elde edilmişti; $j$ 5'in konumunu, yani bölme noktasını döndürür.

> **Ders sonrası not:** Bu iz, Hoare bölmesinin sözde koduyla Python'da yeniden çalıştırılarak doğrulandı; 5 3 1 9 8 2 4 7 için sonuç 2 3 1 4 5 8 9 7'dir ve dönen indis 0 tabanlı sayımla 4, yani beşinci konumdur.

## 10. Quicksort'un Analizi

Merge sort'tan farklı olarak quicksort'ta en iyi, en kötü ve ortalama durumlar birbirinden farklıdır.

### 10.1 En iyi durum

Dizi ortadan ikiye bölünebiliyorsa iyi bir durum vardır. Hoca bir örnek kurdu: 9 8 7 6 5 4 3 2 1 dizisinde ortadaki 5 pivot seçilsin (orta elemanı pivot seçmek de mümkündür). 5'ten büyükler sağa, küçükler sola gitmelidir (ekrandan, 01:20:00):

- 9 (5'ten büyük) ile 1 (5'ten küçük) yer değiştirir.
- Sonraki turda 8 ile 2, sonra 7 ile 3, sonra 6 ile 4 yer değiştirir.
- Sonuç: 1 2 3 4 5 6 7 8 9.

Soldan $n/2$, sağdan $n/2$ karşılaştırma yapıldığı için en iyi durumda bir bölmenin maliyeti $n$ karşılaştırmadır. Problem ikiye bölünür ve iki parça da çözülür (ekrandan, 00:55:00):

$$
C_{best}(n) = 2C_{best}(n/2) + n,\quad n>1,\quad C_{best}(1)=0
$$

Tek eleman kalınca bölme yapılmadığı için başlangıç koşulu 0'dır. Hoca bu koşulun geriye doğru yerine koyma ile çözümde gerektiğini, master teoreminde kullanılmadığını belirtti. $a=2$, $b=2$, $d=1$ ve $2=2^1$ olduğu için $C_{best}(n)\in\Theta(n\log n)$.

### 10.2 En kötü durum

En kötü durum dizinin zaten sıralı olmasıdır. Ekrandaki örnek 1 2 3 4 5 6 7 8 9'dur ve pivot en soldaki elemandır (ekrandan, 01:20:00).

- Birinci tur: pivot 1. Soldan tarama 2'de durur (2, 1'den büyük). Sağdan tarama 9, 8, 7, …, 2 diye ilerler ve hiçbiri 1'den küçük olmadığı için 1'e kadar iner. Toplam $n+1$ karşılaştırma yapılır; değişim yapılmaz, 1 zaten yerindedir ve bölme noktası 1'dir.
- İkinci tur: kalan dizide pivot 2. Yine sağdan tarama 9'dan 3'e kadar gelir ve 2'de durur; bu sefer $n$ karşılaştırma yapılır.
- Böyle devam edilir; her bölme yalnız bir elemanı ayırır.

Ekranda yazılan toplam şudur (ekrandan, 01:15:00):

$$
C_{worst}(n) = (n+1) + n + \dots + 3 = \frac{(n+1)(n+2)}{2} - 3 \in \Theta(n^2)
$$

Bu, 3'ten $n+1$'e kadar olan sayıların toplamıdır: 1'den $n+1$'e kadar toplam $\frac{(n+1)(n+2)}{2}$'dir, 1 ve 2 dahil olmadığı için 3 çıkarılır.

Hoca bunu master teoremiyle de göstermek için $a=2$, $b=2$, $d=2$ yazdı; $2<2^2$ olduğu için $\Theta(n^d)=\Theta(n^2)$ dedi.

> **Ders sonrası not:** Sonuç ($\Theta(n^2)$) doğrudur, ama en kötü durum master teoremine uymaz. Sıralı dizide problem ikiye bölünmez; her turda boyut yalnız bir azalır. Bağıntı büyük olasılıkla $C_{worst}(n)=C_{worst}(n-1)+(n+1)$ biçimindedir ve $n/b$ biçiminde değildir. Bu yüzden doğru çözüm yukarıdaki toplam (ya da geriye doğru yerine koyma) ile elde edilir.

> **Hocanın vurgusu:** Sıralanmak istenen yönde zaten sıralı bir dizi verilirse quicksort en kötü durumla karşılaşır; gereksiz karşılaştırmalar yüzünden karmaşıklık $n^2$ olur.

### 10.3 Ortalama durum

Rastgele sıralanmış $n$ elemanlı bir dizi varsayılır. Bölme noktasının her $s$ konumunda ($0\le s\le n-1$) oluşma olasılığı aynıdır, $1/n$'dir. Bölmede her durumda $n+1$ karşılaştırma yapılır; bölme noktasından önceki ve sonraki kısımların maliyeti de eklenir (ekrandan, 01:15:00):

$$
C_{avg}(n) = \frac{1}{n}\sum_{s=0}^{n-1}\Big[(n+1) + C_{avg}(s) + C_{avg}(n-1-s)\Big],\quad n>1,\quad C_{avg}(0)=0,\; C_{avg}(1)=0
$$

Çözüm:

$$
C_{avg}(n) \approx 2n\ln n \approx 1.38\, n\log_2 n
$$

Yani ortalama durumda en iyi duruma göre yaklaşık %38 (hoca "yaklaşık %40" dedi) daha fazla karşılaştırma yapılır. Hoca bunun merge sort'un büyük eleman sayılarında daha avantajlı olduğunu bir kez daha gösterdiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** $2n\ln n = 2\ln 2 \cdot n\log_2 n$ ve $2\ln 2\approx 1.386$ olduğu için iki ifade aynıdır.

### 10.4 Pivot seçimi

Pivot farklı biçimlerde seçilebilir (ekrandan, 01:20:00):

- En soldaki eleman (most left).
- En sağdaki eleman (most right).
- Ortadaki eleman (middle).
- Üçün ortancası (median of three): soldaki, sağdaki ve ortadaki elemanın ortancası alınır.
- Rastgele pivot (randomized quicksort): pivot dizinin içinden rastgele seçilir.

Ortadaki değere yakın bir pivotla çözüm üretilebilirse, solundaki ve sağındaki elemanlar mümkün olduğunca hızlı yerlerine yerleşir. Ama seçilen pivota ve diziye bağlı olarak bu her zaman kolay değildir. Son iki yöntem pivot seçimi için çok sık kullanılır; baştaki ya da sondaki eleman yerine bunlar kullanılırsa quicksort biraz hızlandırılabilir. Hoca başka teknikler de olduğunu, bu konuda uzmanlaşmış bir araştırmacının (Robert Sedgewick) algoritmanın performansını %20-30 düzeyinde artırdığını söyledi. Quicksort'un karmaşıklığı verinin nasıl dağıldığına bağlıdır.

<!-- BELİRSİZ: 01:18:54-01:19:10 arası altyazı bozuk; hocanın quicksort ile merge sort'u karmaşıklığın veriye bağlılığı açısından karşılaştırdığı anlaşılıyor, cümlenin tamamı okunamıyor. -->

## 11. Böl ve Yönet ile Çözülen Diğer Problemler

Ekrandaki listede böl ve yönetin kullanıldığı başka problemler sayıldı (ekrandan, 01:25:00):

- İkili ağaç dolaşma (binary tree traversal): ağaç sol alt ağaç, kök, sağ alt ağaç diye farklı sıralarla (pre-order, post-order vb.) gezilirken böl ve yönet yaklaşımı kullanılır.
- Büyük tam sayıların çarpımı (multiplication of large integers): böl ve yönetle işlemler hızlandırılabilir.
- Strassen matris çarpımı: kaba kuvvette $n^3$ olan karmaşıklık yaklaşık $n^{2.8}$'e iner. Küçük bir katkı gibi görünse de büyük matris çarpımlarında önemli miktarda işlem azaltır.
- En yakın çift (closest pair): iki boyutlu düzlemdeki noktalar içinde birbirine en yakın iki nokta aranır. Kaba kuvvetle $n^2$'dir; böl ve yönetle oldukça hızlandırılabilir.
- Dışbükey örtü (convex hull) problemi.

Hoca bu problemlerin nasıl çözüldüğünü incelemenin böl ve yöneti anlamaya katkı sağlayacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Strassen yönteminde $2\times2$ blok çarpımı 8 yerine 7 çarpımla yapılır; $T(n)=7T(n/2)+\Theta(n^2)$ bağıntısı master teoremiyle $\Theta(n^{\log_2 7})\approx\Theta(n^{2.807})$ verir.

## 12. Azalt ve Yönete Ek Örnekler: Insertion Sort ve Topolojik Sıralama

### 12.1 Insertion sort

Insertion sort'ta her turda sıradaki eleman, önündeki sıralı kısımda olması gereken yere taşınır. Ekrandaki örnek 5 4 3 2 1 7 6'dır (ekrandan, 01:25:00):

- 4 alınır ve 5'in önüne konur: 4 5 3 2 1 7 6.
- 3 alınır: 3 4 5 2 1 7 6. Artık 3 4 5 sıralıdır.
- 2 alınır; önündeki 3 4 5 zaten sıralı olduğu için tek yapılacak iş 2'yi olması gereken yere götürmektir: 2 3 4 5 1 7 6.
- Sonra 1 için aynısı yapılır ve devam edilir.

Her seferinde problem bir eleman eksik alt problemin çözümü kullanılarak bir adım ilerletilir; bu yüzden insertion sort azalt ve yönetin (birer birer azaltma) bir örneğidir.

### 12.2 Topolojik sıralama

Topolojik sıralama (topological sort) daha çok yönlü çizgelerde (directed graph) kullanılır. Hocanın örneği ders seçimidir: bazı derslerin ön koşulu vardır ve ön koşul sağlanmadan o ders seçilemez. Önce ön koşulu olmayan dersler seçilir; böylece onlara bağlı derslerin önü açılır. Koşulsuz ders çizgeden çıkarılınca kalan çizgenin çözümü bir adım kolaylaşır. Çizgeden düğüm koparılarak ilerlenen bu yöntem de bir azalt ve yönet yaklaşımıdır. Hoca çizge algoritmalarının ileride ayrıca ele alınacağını söyledi.

**Soru:** Ortak çarpanları bulmak için kullanılan Öklid algoritması, sabit bir miktar olmasa da azalt ve yönete girer mi?
**Cevap:** Evet; bu en büyük ortak bölen probleminin bir parçasıdır ve azalt ve yönet içinde (değişken miktarda azaltma olarak) gösterilebilir.

## 13. İkili Aramanın Analizine Dönüş

Dersin sonunda hoca baştaki ikili arama bağıntısına döndü. İkili aramada temel işlem, elemanın orta noktada olup olmadığının kontrolüdür; en çok tekrarlanan işlem budur. En kötü duruma göre tasarlanmış analiz şöyledir (ekrandan, 00:20:00):

$$
C_w(n) = C_w(\lfloor n/2\rfloor) + 1,\quad n>1,\quad C_w(1)=1
$$

Buradaki $+1$, her ikiye bölmede yapılan tek kontroldür. Hoca bunu quicksort ile karşılaştırdı: quicksort'ta bir turda en iyi ihtimalle $n$ kontrol gerekirken ikili aramada her bölmede yalnız bir kontrol vardır.

Çözüm için $n=2^k$ konur:

$$
C_w(2^k) = k + 1 = \log_2 n + 1
$$

Genel $n$ için:

$$
C_w(n) = \lfloor \log_2 n\rfloor + 1 = \lceil \log_2(n+1)\rceil
$$

Master teoremiyle: bölünen iki yarıdan yalnız biri çözüldüğü için $a=1$, ikiye bölündüğü için $b=2$, $f(n)=1$ sabit olduğu için $d=0$'dır. $1=2^0$ olduğundan ikinci durum geçerlidir: $\Theta(n^0\log n)=\Theta(\log n)$. Böylece ikili aramanın $\Theta(\log n)$ karmaşıklığı hem geriye doğru yerine koymayla hem de master teoremiyle gösterilmiş olur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:13:47): $a^n$ hesabındaki top-down ve bottom-up yaklaşımlardan hangisi iteratif, hangisi rekürsif yaklaşıma karşılık gelir?

> **Çözüm (derste verildi):** Bottom-up iteratiftir ($a\cdot a$, $a^3$, … diye aşağıdan yukarı). Top-down rekürsiftir ($a^n=a^{n-1}\cdot a$ diye alt problemlere inilir).

**Soru 2** (derste sözlü, 00:28:43): Master teoreminde $a$ ve $b$ hangi koşulları sağlamalıdır?

> **Çözüm (derste verildi):** $a\ge 1$ ve $b>1$; ayrıca $f(n)\in\Theta(n^d)$ için $d\ge 0$. $b=1$ olsaydı problem bölünmemiş olurdu.

**Soru 3** (ekrandan, 00:25:00): $A(n)=2A(n/2)+1$ bağıntısını master teoremiyle çözün. $+1$ neyi temsil eder?

> **Çözüm (derste verildi):** $a=2$, $b=2$, $f(n)=1\in\Theta(n^0)$, $d=0$. $2>2^0$ olduğu için $A(n)\in\Theta(n^{\log_2 2})=\Theta(n)$. $+1$, iki yarının sonuçlarını birleştiren tek toplamadır.

**Soru 4** (derste sözlü, 00:33:47): $n$ sayıyı böl ve yönetle toplamak da döngüyle toplamak da $\Theta(n)$ ise hangisi daha avantajlıdır?

> **Çözüm (derste verildi):** İteratif çözüm. Böl ve yönet her bölmede fonksiyon çağrısı yapar; büyüme derecesinde kazanç olmadığında bu ek yük yüzünden tercih edilmez.

**Soru 5** (derste sözlü, 00:37:51): Bir sıralama algoritmasının kararlı (stable) olması ne demektir? Merge sort ve quicksort kararlı mıdır?

> **Çözüm (derste verildi):** Aynı değerli elemanlar sıralamadan sonra ilk dizideki göreli sıralarını koruyorsa algoritma kararlıdır. Merge sort kararlıdır, quicksort kararsızdır.

**Soru 6** (ekrandan, 00:45:00): $C_{worst}(n)=2C_{worst}(n/2)+n-1$, $C(1)=0$ bağıntısını çözün. Birleştirmede neden $n-1$ karşılaştırma yapılır?

> **Çözüm (derste verildi):** 1 3 5 7 ile 2 4 6 8 gibi dönüşümlü iki yarıda son eleman dışında her eleman yazılmadan önce bir karşılaştırma yapılır: 7 karşılaştırma $= n-1$. $a=2$, $b=2$, $d=1$, $2=2^1$, sonuç $\Theta(n\log n)$.

**Soru 7** (ekrandan, 00:50:00): 5 3 1 9 8 2 4 7 dizisinde ilk eleman pivot olarak alınıp Hoare bölmesi uygulanırsa dizi ne olur?

> **Çözüm (derste verildi):** 9↔4 ve 8↔2 takaslarından sonra 5 3 1 4 2 8 9 7 olur; pivot 2 ile yer değiştirir ve 2 3 1 4 5 8 9 7 elde edilir. Bölme noktası 5'in konumudur.

**Soru 8** (ekrandan, 01:15:00): Quicksort'ta sıralı bir dizide pivot en soldan seçilirse karşılaştırma sayısı nedir?

> **Çözüm (derste verildi):** $(n+1)+n+\dots+3=\frac{(n+1)(n+2)}{2}-3\in\Theta(n^2)$.

**Soru 9** (ekrandan, 00:20:00): İkili aramanın en kötü durum bağıntısı $C_w(n)=C_w(\lfloor n/2\rfloor)+1$, $C_w(1)=1$'i çözün.

> **Çözüm (derste verildi):** $n=2^k$ için $C_w(2^k)=k+1=\log_2 n+1$; genel olarak $\lfloor\log_2 n\rfloor+1=\lceil\log_2(n+1)\rceil$. Master teoremiyle $a=1$, $b=2$, $d=0$, $1=2^0$, sonuç $\Theta(\log n)$.

## Dersin Toparlaması

Bu derste kaba kuvvetin ötesindeki iki tasarım yaklaşımı işlendi. Azalt ve yönette problem her adımda sabit bir miktar ($a^{n-1}\cdot a$, insertion sort, topolojik sıralama), sabit bir oran (ikili arama, $(a^{n/2})^2$) ya da değişken bir miktar (Öklid algoritması) küçültülür ve yalnız kalan kısım çözülür. Böl ve yönette ise problem genellikle eşit parçalara bölünür, parçaların hepsi çözülür ve sonuçlar birleştirilir. Bu algoritmaların analizi için $T(n)=aT(n/b)+f(n)$ bağıntısı ve master teoremi kullanıldı; $n$ sayının toplanması, merge sort, quicksort'un en iyi durumu ve ikili arama bu teoremle çözüldü. Karmaşıklık kazancı yoksa böl ve yönetin fonksiyon çağrısı yükü yüzünden tercih edilmediği vurgulandı.

Merge sort her durumda $\Theta(n\log n)$ olan, kararlı ama ek alan isteyen bir algoritma olarak; quicksort ise işini bölmede yapan, en iyi ve ortalama durumda $n\log n$, sıralı girdide $n^2$ olan kararsız bir algoritma olarak incelendi. Pivot seçimi (median of three, randomized quicksort) quicksort'un kötü durumdan kaçınmasını sağlar. Hoca sonraki derslerde hashing konusuna geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
