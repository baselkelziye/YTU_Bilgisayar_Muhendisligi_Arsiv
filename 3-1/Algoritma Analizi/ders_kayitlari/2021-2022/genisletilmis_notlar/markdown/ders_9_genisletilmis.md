# Ders 9 Genişletilmiş Notu: Algoritmaların Matematiksel Analizi ve Kaba Kuvvet Yaklaşımı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Analizde kullanılacak matematik araçları
- 2. Algoritma verimliliğini incelemenin yolları
- 3. Özyinelemesiz algoritmaların matematiksel analizi
- 4. Özyinelemeli algoritmaların matematiksel analizi
- 5. Deneysel analiz ve algoritma görselleştirme
- 6. Big Theta kullanımı üzerine hatırlatma
- 7. Alıştırma: $x(n) = x(n-1) + n$
- 8. Kaba kuvvet ve kapsamlı arama
- Örnek Sorular
- Dersin Toparlaması

## 1. Analizde kullanılacak matematik araçları

Ders, yinelemeli (non-recursive) ve özyinelemeli (recursive) algoritmaların matematiksel analizine ayrılmıştır. Hoca bu derste notlarını tablet uygulamasında hazır sayfalar olarak paylaşıp el yazısıyla anlatmıştır. Analize geçmeden önce sürekli kullanılacak toplam formülleri, toplam işleme kuralları ve taban/tavan formülleri hatırlatılır.

### 1.1 Önemli toplam formülleri

Ekranda sekiz formül listelenmiştir (ekrandan, 00:15:00 ve 00:20:00):

1. $\sum_{i=l}^{u} 1 = \underbrace{1 + 1 + \dots + 1}_{u-l+1} = u - l + 1$ ($l \le u$). Yani nereden başlıyor, nereye kadar gidiyorsa aradaki fark artı bir. Özel durum: $\sum_{i=1}^{n} 1 = n$.
2. $\sum_{i=1}^{n} i = 1 + 2 + 3 + \dots + n = \frac{n(n+1)}{2} \approx \frac{1}{2}n^2$.
3. $\sum_{i=1}^{n} i^2 = 1^2 + 2^2 + \dots + n^2 = \frac{n(n+1)(2n+1)}{6} \approx \frac{1}{3}n^3$.
4. $\sum_{i=1}^{n} i^k = 1^k + 2^k + \dots + n^k \approx \frac{1}{k+1} n^{k+1}$.
5. $\sum_{i=0}^{n} a^i = 1 + a + \dots + a^n = \frac{a^{n+1} - 1}{a - 1}$ ($a \ne 1$). Örneğin $a = 2$ için $\sum_{i=0}^{n} 2^i = 2^{n+1} - 1$.
6. $\sum_{i=1}^{n} i\,2^i = 1 \cdot 2 + 2 \cdot 2^2 + \dots + n 2^n = (n-1)2^{n+1} + 2$.
7. $\sum_{i=1}^{n} \frac{1}{i} = 1 + \frac12 + \frac13 + \dots + \frac1n \approx \ln n + \gamma$, burada $\gamma \approx 0{,}5772$.
8. $\sum_{i=1}^{n} \lg i \approx n \lg n$. Logaritmanın tabanı 2 olmak zorunda değildir.

Hoca, 5-8 numaralı formüllerin çok sık kullanılmayacağını, 1-4 numaralıların ise sürekli kullanılacağını belirtmiştir. Formüller python ile küçük $n$ değerleri için doğrulandı (6 numaralı formül $n = 1..11$ için birebir tuttu; 7 numaralı yaklaşım $n = 1000$ için $7{,}4855$'e karşı $7{,}4850$ verdi).

### 1.2 Toplam işleme kuralları (sum manipulation rules)

Ekrandaki üç kural (ekrandan, 00:20:00):

1. $\sum_{i=l}^{u} c\,a_i = c \sum_{i=l}^{u} a_i$: sabit çarpan toplamın dışına taşınabilir.
2. $\sum_{i=l}^{u} (a_i \pm b_i) = \sum_{i=l}^{u} a_i \pm \sum_{i=l}^{u} b_i$: toplama ve çıkarma, sınırlar korunarak ayrı toplamlara bölünebilir.
3. $\sum_{i=l}^{u} a_i = \sum_{i=l}^{m} a_i + \sum_{i=m+1}^{u} a_i$, $l \le m < u$: tek bir $l$'den $u$'ya toplam bir noktadan ikiye ayrılabilir.

Hoca bu kuralların biraz sonraki örneklerde, özellikle iç içe toplamların çözümünde doğrudan kullanılacağını vurgulamıştır.

### 1.3 Taban ve tavan formülleri

<!-- BELİRSİZ: "Floor and Ceiling Formulas" sayfasının yalnız başlığı karede görünüyor (ekrandan, 00:20:00); aşağıdaki formüller hocanın anlatımından kuruldu. -->

Aşağı yuvarlama (taban, floor) ve yukarı yuvarlama (tavan, ceiling) örnekleri: $\lfloor 3{,}8 \rfloor = 3$, $\lfloor -3{,}8 \rfloor = -4$, $\lceil 2{,}7 \rceil = 3$, $\lceil -2{,}7 \rceil = -2$. Genel eşitsizlik:

$$x - 1 < \lfloor x \rfloor \le x \le \lceil x \rceil < x + 1$$

$n$ bir tam sayı ise $\lfloor x + n \rfloor = \lfloor x \rfloor + n$ ve $\lceil x + n \rceil = \lceil x \rceil + n$ yazılabilir. Sık karşılaşılan bir gösterim $\lfloor n/2 \rfloor + \lceil n/2 \rceil = n$'dir; bu özellikle özyinelemeli fonksiyonları çözerken kullanılacaktır. Son olarak $\lceil \lg(n+1) \rceil = \lfloor \lg n \rfloor + 1$ eşitliği verilmiştir. Bu eşitlikler python ile $n = 1..39$ için doğrulandı.

## 2. Algoritma verimliliğini incelemenin yolları

Bir algoritmanın verimliliğini, özellikle zaman karmaşıklığını incelemek için üç yol vardır: matematiksel (teorik) analiz, deneysel (empirical) analiz ve algoritma görselleştirme (algorithm visualization).

Bilgisayar bilimlerinde algoritma tasarımında iki temel yaklaşım vardır: yinelemeli (iterative, non-recursive) ve özyinelemeli (recursive). Böl ve yönet (divide and conquer), dinamik programlama, dal ve sınır (branch and bound) gibi teknikler de sonuçta bu iki bakış açısından biriyle gerçeklenir.

## 3. Özyinelemesiz algoritmaların matematiksel analizi

### 3.1 En büyük elemanı bulma (MaxElement)

Ekrandaki sözde kod (ekrandan, 00:25:00):

```text
MaxElement(A[0..n-1])
  max <- A[0]
  for i <- 1 to n-1 do
      if A[i] > max
          max <- A[i]
  return max
```

Yanında aynı algoritmanın akış şeması da çizilmiştir: START, girdi `N, A[N]`, `max = A[0]`, `I <- 1 .. N-1` döngüsü, `A[I] > max` karar kutusu (doğruysa `max = A[I]`), döngü bitince `max` çıktısı ve STOP.

Analiz için iki şey belirlenir:

- **Girdi boyutu:** $n$, eleman sayısı (number of elements). Algoritmanın karmaşıklığını etkilemesi muhtemel parametre budur.
- **Temel işlem (basic operation):** algoritmanın en yoğun yaptığı işlem. Adaylar atama (assignment), aritmetik işlem ve karşılaştırmadır (comparison). Temel işlem en içteki döngüde (innermost loop) aranır; iç içe iki ya da üç döngü varsa en içteki döngünün işlemi kritiktir.

**Soru:** Bu algoritmanın temel işlemi hangisidir? **Cevap:** Karşılaştırma. Ekranda adaylar sıralanmıştır: 1. karşılaştırma `A[i] > max` (seçilen), 2. atama `max <- A[i]` (ekrandan, 00:30:00). Atama her turda yapılmaz, karşılaştırma ise her turda yapılır.

Karşılaştırma sayısı $C(n)$ ile gösterilir. `for` döngüsü toplam sembolüyle yazılır: alt sınır $i = 1$, üst sınır $n - 1$, her turda bir karşılaştırma:

$$C(n) = \sum_{i=1}^{n-1} 1 = (n-1) - 1 + 1 = n - 1 \in \Theta(n)$$

**Soru:** Neden Big O değil de Big Theta yazıldı? **Cevap (bir öğrenci, hoca onayladı):** Sonuç her zaman $n-1$'dir. Hoca bunu bir önceki derste anlatılan tanıma bağlar: $c_1 g(n) \le t(n) \le c_2 g(n)$ biçiminde iki sınır arasında ifade edilebilen fonksiyon için Big Theta yazılabilir. Bu koşul sağlanamasaydı üst ya da alt sınır kullanılırdı. Big Theta kullanılamayan durumlarda çoğunlukla Big O kullanılır; Big Omega ile seyrek karşılaşılır.

**Soru:** $C$'ye neden $C_{worst}$, $C_{average}$ ya da $C_{best}$ yazılmadı? **Cevap (bir öğrenci):** `for` döngüsü her durumda tamamlanacağı için bütün durumlar aynıdır. En büyük elemanı bulmak için her durumda bütün elemanlara bakmak gerekir. Durumlar aynıysa ayrı ayrı hesap yapmaya gerek yoktur; alt indis yazılmaması üç durum için de geçerli olduğunu söyler.

### 3.2 Elemanların tekliği (UniqueElements)

Problem: bir dizinin bütün elemanları farklı mı? Bir eleman bile iki ya da daha fazla kez geçiyorsa dizi "unique" değildir. Çözüm fikri: her eleman kendisinden sonra gelen elemanlarla karşılaştırılır. Önce 1. eleman sonrakilerle, sonra 2. eleman sonrakilerle karşılaştırılır. Bu iç içe iki döngü gerektirir; iç döngü seçilen elemandan bir sonrakinden başlar. Ekranda bu fikir `1 2 3 4 5` dizisi üzerinde oklarla gösterilmiştir (ekrandan, 00:35:00).

```text
UniqueElements(A[0..n-1])
  for i <- 0 to n-2 do
      for j <- i+1 to n-1 do
          if A[i] = A[j] return false
  return true
```

**Soru:** Burada en iyi, ortalama ve en kötü durum için aynı ifade kullanılabilir mi? **Cevap (bir öğrenci):** Hayır. En iyi durumda ilk iki eleman eşitse algoritma ilk karşılaştırmada biter. Ortalama durum da en kötü durumdan farklıdır.

**Soru:** Bu tasarımın eleştirilecek yanı nedir? **Cevap:** Adım sayısı belli olmayan bir iş `for` ile yazılmış ve `return` ile döngüden çıkılmıştır. Teknik olarak çalışır, ama:

> **Hocanın vurgusu:** Adım sayısı belli olmayan işler için `for` kullanılmamalı, mutlaka `while` kullanılmalı. `return false` ile çıkılabilir, bir değişkenin değeri belirlenebilir ya da kontrol `while` koşuluna konabilir; hepsi kabul edilir. Ama adım sayısı belli olmayan bir işi `for` ile çözmek bu ders kapsamında uygun değildir.

**Soru:** Kaç toplam gerekir ve sınırları nedir? **Cevap (bir öğrenci):** İç içe iki toplam; iç toplam $i+1$'den $n-1$'e, dış toplam $0$'dan $n-2$'ye. İçteki döngü sağdaki toplama, dıştaki döngü soldaki toplama karşılık gelir.

> **Hocanın vurgusu:** Bu döngü `while` ile yazılsaydı `while i <= n-2` yazılmalıdır. `i < n-1` yanlış değildir, ama toplam yazılırken sınırlar dahil edildiğinden karışıklığa yol açar. Ders sonunda bir öğrenci bunu tekrar sordu; hoca `i < n` yazmanın aslında `i <= n-1` yazmak olduğunu, toplama dönüştürmeyi kolaylaştırmak için hep `<=` biçiminin kullanılmasını önerdi.

Temel işlem iç döngüdeki `A[i] = A[j]` karşılaştırmasıdır; girdi boyutu $n$, eleman sayısıdır. Durumlar farklı olduğundan, dersin genel yaklaşımına uygun olarak en kötü durum incelenir (ekrandan, 00:40:00):

$$C_{worst}(n) = \sum_{i=0}^{n-2} \sum_{j=i+1}^{n-1} 1$$

Çözüm adım adım:

1. İç toplam: $\sum_{j=i+1}^{n-1} 1 = (n-1) - (i+1) + 1 = n - 1 - i$.
2. Toplamı ayırma kuralıyla: $\sum_{i=0}^{n-2} (n-1-i) = \sum_{i=0}^{n-2} (n-1) - \sum_{i=0}^{n-2} i$.
3. Sabit dışarı: $\sum_{i=0}^{n-2} (n-1) = (n-1) \sum_{i=0}^{n-2} 1 = (n-1)(n-1)$, çünkü $0$'dan $n-2$'ye $n-1$ terim vardır.
4. $\sum_{i=0}^{n-2} i$: $1$'den $n$'e toplam formülü $0$'dan $n-2$'ye uygulanınca $\frac{(n-2)(n-1)}{2}$ olur.
5. $(n-1)^2 - \frac{(n-2)(n-1)}{2} = \frac{(n-1)\,[2(n-1) - (n-2)]}{2} = \frac{(n-1)n}{2}$ (ara adım eklendi).
6. $\frac{(n-1)n}{2} \approx \frac{1}{2} n^2 \in \Theta(n^2)$.

Sonuç python ile $n = 1..11$ için karşılaştırma sayılarını sayarak doğrulandı.

> **Ders sonrası not:** Hoca anlatırken bir yerde dış döngünün "sıfırdan $n-1$'e" gittiğini söyledi; ekrandaki sözde kod ve toplamda doğrusu $0$'dan $n-2$'yedir. Ayrıca "$n = 4$ ise en kötü durumda 16 karşılaştırma" dedi; bu $n^2$ büyüme derecesini anlatmak için verilmiş kaba bir sayıdır. Formüle göre $n = 4$ için en kötü durumda $\frac{4 \cdot 3}{2} = 6$ karşılaştırma yapılır.

### 3.3 Karşılaştırma sayısından çalışma süresine

$C(n)$, temel işlemin kaç kez yapılacağı hakkında fikir verir. Bunu çalışma süresine (running time) yansıtmak için temel işlemin maliyeti eklenir (ekrandan, 00:45:00):

$$T(n) \approx c_{op}\, C(n) = c \cdot n^2$$

Burada $c_{op}$ temel işlemin maliyetidir; bu örnekte $c_c$, söz konusu makinede bir karşılaştırmanın süresidir. $T(n)$ daha çok deneysel analizde, $C(n)$, $M(n)$, $A(n)$ gibi sayım fonksiyonları ağırlıklı olarak teorik analizde kullanılır.

## 4. Özyinelemeli algoritmaların matematiksel analizi

### 4.1 Özyinelemenin maliyeti ve kuralları

Bir problem özyinelemeli (öz yinelemeli) fonksiyonla çözülürken amaç çözümü basitleştirmektir; problemin doğası buna uygunsa bu yol seçilir. Ancak her fonksiyon çağrısı ek yük (function overhead) getirir. Özyinelemeli çözümler bu yüzden "masum" değildir, verimli olmayabilir. Kullanmak için bir gerekçe olmalı ya da çağrı yükü yinelemeli çözüme göre çok büyük olmamalıdır. Faktöriyel yinelemeli olarak da hesaplanabilir, ama özyinelemenin güzel bir örneği olduğu için analizde kullanılır.

Özyinelemeli bir fonksiyonun iki zorunlu özelliği vardır:

- Kendi kodunun içinde kendini çağırır. Kendini çağırmayan kod özyinelemeli fonksiyon değildir; tasarımda baştan hata vardır.
- Bir durma noktası (başlangıç koşulu, initial condition) olmalıdır. Bu olmazsa fonksiyon kendini sonsuza kadar çağırır, yığıt (stack) bellekte taşar (overflow) ve program segmentation fault gibi bir hatayla sonlanır.

### 4.2 Faktöriyel

Ekrandaki tanım ve sözde kod (ekrandan, 00:45:00):

$$n! = 1 \cdot \ldots \cdot (n-1) \cdot n = (n-1)! \cdot n \quad (n \ge 1), \qquad 0! = 1$$

```text
Factorial(n)
  if n = 0 return 1
  else return Factorial(n-1) * n
```

Temel işlem çarpmadır (multiplication): her adımda önceki turdan gelen değer $n$ ile çarpılır.

**Soru:** Bu sözde kodda durma koşulunu ne temsil eder? **Cevap (bir öğrenci):** $n$'in 0'a eşit olması. Bu durumda yeni çağrı yapılmaz; değer döndürülür, bir önceki çağrı çarpmayı yapıp sonucu kendisini çağırana aktarır.

Matematiksel olarak $F(n) = F(n-1) \cdot n$ ($n > 0$) yazılır. Analizde çarpma sayısı $M(n)$ ile gösterilir (ekrandan, 00:50:00):

$$M(n) = \underbrace{M(n-1)}_{F(n-1)\text{'i hesaplamak için}} + \underbrace{1}_{F(n-1)\text{'i } n \text{ ile çarpmak için}} \qquad (n > 0)$$

Bu, yineleme bağıntısıdır (recurrence relation). Sözde koddan yineleme bağıntısını yazmak, özyinelemeli analizin ilk ve en önemli adımıdır.

Başlangıç koşulu: çağrılar $n = 0$ olunca durur ve bu noktada çarpma yapılmaz; dolayısıyla $M(0) = 0$.

**Geriye doğru yerine koyma (method of backward substitution)** (ekrandan, 00:50:00 ve 00:55:00):

1. $M(n) = M(n-1) + 1$; $M(n-1) = M(n-2) + 1$ yerine konur.
2. $= [M(n-2) + 1] + 1 = M(n-2) + 2$; $M(n-2) = M(n-3) + 1$ yerine konur.
3. $= [M(n-3) + 1] + 2 = M(n-3) + 3$.
4. Genelleme: sayılardan kurtulmak için bir parametre $i$ kullanılır: $M(n) = M(n-i) + i$.
5. Başlangıç koşuluna bağlamak için $M(0)$'a ulaşılmalı; bunun için $i = n$ konur: $M(n) = M(n-n) + n = M(0) + n = 0 + n = n$.

Sonuç: faktöriyel hesabının karmaşıklığı $\Theta(n)$'dir.

**Soru:** $f$ fonksiyonunda çarpma varken $M$'de neden $+$ yazdık? Faktöriyel yerine toplam olsaydı yine $+$ mı yazılırdı? **Cevap:** $+1$ çarpmanın toplamaya dönüştüğü anlamına gelmez. Temel işlem çarpmadır ve o çağrıda yalnız bir çarpma yapılır; $+1$ bu işlem sayısını gösterir. Temel işlem karşılaştırma ya da toplama da olabilirdi; çağrı başına işlem sayısı birden fazla da olabilirdi. Çoğu örnekte tek işlem alındığı için ağırlıkla $+1$ kullanılır.

### 4.3 İkilik gösterimdeki basamak sayısı (BinaryDigit)

Problem: onluk düzende verilen bir sayı ikilik düzende kaç basamakla yazılır? Klasik yöntem sayıyı sürekli 2'ye bölüp kalanları yazmaktır; örneğin 5 sayısı $101$ biçiminde 3 basamakla yazılır. Ekranda 8, 7, 29 sayıları ve 29'un 2'ye bölünmesi örnek olarak yazılmıştır (ekrandan, 00:55:00).

```text
BinaryDigit(n)
  if n = 1 return 1
  else return BinaryDigit(floor(n/2)) + 1
```

Her bölmede yeni bir basamak eklendiği için sonuca $+1$ eklenir; sayı 1 olunca durulur.

**Soru:** Temel işlem nedir? Bir öğrenci önce karşılaştırma (`n = 1` kontrolü) dedi; hoca bunun başlangıç koşulu olduğunu, temel işlemin sorulduğunu hatırlattı. **Cevap:** Toplama (addition). Fonksiyon her kendini çağırdığında bir toplama yapılır. Önceki örnekte temel işlem çarpma, burada toplamadır.

Başlangıç koşulu: $n = 1$ olduğunda iş biter ve toplama yapılmaz. Bu nedenle $A(1) = 0$ (önceki örnekte $M(0) = 0$'dı, çünkü orada durma noktası $n = 0$'dı).

Yineleme bağıntısı (ekrandan, 01:00:00):

$$A(n) = A(\lfloor n/2 \rfloor) + 1 \quad (n > 1), \qquad A(1) = 0$$

**Soru:** $n/2$ yerine ne konabilir? **Cevap (bir öğrenci):** $A(\lfloor n/2 \rfloor) = A(\lfloor n/4 \rfloor) + 1$. Hoca bunun yanlış olmadığını, $n/2$, $n/4$, $n/8$ diye inilebileceğini söyler, ama işi kolaylaştıran başka bir yol gösterir.

**Düzgünlük kuralı (smoothness rule):** $n = 2^k$ alınır. Bilgisayar bilimlerinde problemler çoğunlukla ikiye bölünerek çözüldüğü için $2^k$ kullanılır; zaman zaman $3^k$ kullanılan örnekler de olabilir. Bu yerine koymayla bölme ve taban işlemleri ortadan kalkar:

$$A(2^k) = A(2^{k-1}) + 1 \quad (k > 0), \qquad A(2^0) = 0$$

Başlangıç koşulunda $2^k = 1$ olmalı, bu da $k = 0$ demektir.

Geriye doğru yerine koyma (ekrandan, 01:00:00):

1. $A(2^k) = A(2^{k-1}) + 1$; $A(2^{k-1}) = A(2^{k-2}) + 1$ yerine konur.
2. $= [A(2^{k-2}) + 1] + 1 = A(2^{k-2}) + 2$; $A(2^{k-2}) = A(2^{k-3}) + 1$ yerine konur.
3. $= [A(2^{k-3}) + 1] + 2 = A(2^{k-3}) + 3$.
4. Genelleme: $A(2^k) = A(2^{k-i}) + i$.
5. $A(2^0)$'a ulaşmak için $i = k$ konur (bir öğrenci cevapladı): $A(2^k) = A(2^0) + k = 0 + k = k$.

$n = 2^k$ olduğundan $k = \log_2 n$ ve $A(n) = \log_2 n \in \Theta(\log n)$. Yani onluk sistemde verilen bir sayının kaç basamakla yazılacağını bulan algoritmanın büyüme derecesi logaritmiktir.

> **Ek bilgi (derste anlatılmadı):** $n$ 2'nin kuvveti olmadığında da $A(n) = \lfloor \log_2 n \rfloor$ olur ve fonksiyonun döndürdüğü basamak sayısı $\lfloor \log_2 n \rfloor + 1$'dir. Örneğin $29 = 11101_2$ beş basamaklıdır ve $\lfloor \log_2 29 \rfloor + 1 = 5$'tir (python ile doğrulandı).

## 5. Deneysel analiz ve algoritma görselleştirme

Aradan sonra matematiksel analizin artıları ve eksileri ile deneysel analizin gerekliliği tartışılmıştır.

Teorik (matematiksel) analiz, bir algoritmanın karmaşıklığı hakkında donanım ve yazılımdan bağımsız genel fikir vermenin en doğru yoludur. Ancak özellikle ortalama durum karmaşıklığını matematiksel olarak ifade etmek her zaman kolay değildir. Algoritmanın genel, ortalama çalışma performansı hakkında fikir sahibi olmak için deneysel analiz kullanılır.

Deneysel analizde:

- **Gerçekleme şarttır.** Algoritma kodlanıp bir platformda çalıştırılmadan ve girdilerle ne kadar sürdüğü ölçülmeden deneysel analizden söz edilemez.
- **Farklı girdi boyutları için ölçüm yapılır.** Ölçülen şey çalışma süresi ya da döngünün kaç kez döndüğü (işlem sayısı) olabilir; genellikle süre tercih edilir. Zaman fonksiyonlarıyla incelenen kısmın başlangıç ve bitiş zamanı alınıp fark hesaplanır.
- **Çok kısa işler tekrarlanır.** Küçük problemler nanosaniye, mikrosaniye mertebesinde sürer ve ölçüm sıfıra yakın çıkar; karşılaştırma zorlaşır. Bu yüzden aynı iş aynı girdiyle bin, on bin, yüz bin kez çalıştırılarak gözle görülür, karşılaştırılabilir bir değer elde edilir.
- **Farklı girdiler denenir.** Aynı girdiyle tekrar etmek ayrı, farklı girdiler denemek ayrı bir şeydir. Girdiler rastgele üretilmeli ve genelleme yapabilmek için en az 5-10 farklı durum incelenmelidir.

Deneysel analizin bir artısı da büyük algoritmalarda küçük iş parçalarındaki tıkanmaları (bottleneck) ortaya çıkarmasıdır. Teorik analiz kâğıt üzerindedir; bellek erişimi, önbellek (cache) mekanizması gibi sistem ve donanım düzeyindeki farkların ve bunlara tasarımın yol açtığının görülmesi ancak çözümün belli noktalarının süresini ölçerek mümkündür.

Algoritma görselleştirme iki türdür:

- **Statik:** sonuçlar pasta grafik (pie chart), çubuk grafik (bar chart) gibi raporlarla sunulur; algoritmalar arasındaki farklar gözlemlenir.
- **Dinamik:** animasyon kullanılır; örneğin bir sıralama algoritmasının sıralamayı nasıl yaptığı adım adım izlenir ve çözümün makul olup olmadığı görülür.

## 6. Big Theta kullanımı üzerine hatırlatma

> **Hocanın vurgusu:** Big Theta kullanmak için en kötü, en iyi ve ortalama durumların eşit olması gerekmez; Big Theta bu durumlarla ilişkilendirilmez.

Big O yerine Big Theta yazabilmek, bulunan fonksiyonun (örneğin $\frac{1}{2}n^2$) seçilen büyüme derecesi $g(n)$ cinsinden iki taraflı sınırlanabildiğini göstermeye bağlıdır: belirli bir $n$ değerinden sonra $c_2 g(n) \le t(n) \le c_1 g(n)$ biçiminde iki eşitsizlik de sağlanıyorsa Big Theta yazılır. Yalnız bir taraf sağlanıyorsa Big O ya da Big Omega kullanılır; genelde üst sınırı (Big O) söylemek tercih edilir. Basit fonksiyonların çoğunda iki taraf da kanıtlanabildiği için Big Theta yazılabilir.

## 7. Alıştırma: $x(n) = x(n-1) + n$

Hoca ekranı tekrar paylaşarak bir alıştırma çözmüştür (ekrandan, 01:25:00). Bu kez bağıntıda $+1$ değil $+n$ vardır:

$$x(n) = x(n-1) + n \quad (n > 0), \qquad x(0) = 0$$

Çözüm:

1. $x(n-1) = x(n-2) + (n-1)$ yerine konur: $x(n) = [x(n-2) + (n-1)] + n = x(n-2) + (n-1) + n$.
2. $x(n-2) = x(n-3) + (n-2)$ yerine konur: $x(n) = [x(n-3) + (n-2)] + (n-1) + n = x(n-3) + (n-2) + (n-1) + n$.
3. Genelleme: $x(n) = x(n-i) + (n-i+1) + (n-i+2) + \dots + n$.
4. $i = n$ konur: $x(n) = x(0) + 1 + 2 + \dots + n = 0 + \frac{n(n+1)}{2} = \frac{n(n+1)}{2}$.

Bu bağıntı hangi algoritmaya aitse onun büyüme derecesi $n^2$ cinsindendir, yani $\Theta(n^2)$. Sonuç python ile doğrulandı.

**Soru:** Neden $x(n-1)$ yerine $x(n-2) + (n-1)$ yazıldı? **Cevap:** $x(n) = x(n-1) + n$ bağıntısında $n$ yerine $n-1$ konur: $x(n-1) = x(n-2) + (n-1)$. Yani hem içteki argüman hem de eklenen terim bir azalır.

**Soru:** Dıştaki $+n$ için de bir şey yapmak gerekmez mi? **Cevap:** Hayır. Dıştaki $+n$ sabit kalır, yalnız $x(n-1)$ terimi açılır; bu yüzden açılan kısım köşeli parantezle ayrılmıştır. Her adımda yalnız en içteki $x(\cdot)$ bir azaltılarak yerine konur.

> **Hocanın vurgusu:** Bu tür yineleme çözme sorularıyla sınavda karşılaşma olasılığı her zaman vardır. Temel işlem, yineleme bağıntısı, başlangıç koşulu ve geriye doğru yerine koyma anahtar kavramlardır ve iyi kavranmış olmalıdır.

## 8. Kaba kuvvet ve kapsamlı arama

### 8.1 Kaba kuvvet (brute force)

Ekrandaki tanım (ekrandan, 01:30:00): "Brute force is a straightforward approach to solving a problem, usually directly based on the problem statement and definitions of the concepts involved." Yani kaba kuvvet, bir problemi çözmek için ilk akla gelen, genellikle en kolay ve en uygulanabilir çözümdür.

Ekrandaki örnek listesi:

1. $a^n = \underbrace{a \cdot a \cdots a}_{n \text{ kez}}$ hesabı.
2. $\gcd(m, n)$.
3. Seçmeli sıralama (selection sort) ve kabarcık sıralama (bubble sort).
4. Doğrusal (sıralı) arama (linear/sequential search).
5. Kaba kuvvetle dizgi eşleme (brute-force string matching); örnek: String1 `abcdefg`, String2 `efg`.
6. En yakın çift (closest-pair) ve dışbükey örtü (convex hull).

Hoca sözlü olarak şu örnekleri açmıştır:

- **Sıralama:** Seçmeli sıralamada ilk adımda dizinin en büyük elemanı, ikinci adımda ikinci en büyük eleman bulunur; birine nasıl sıralarsın diye sorulsa ilk aklına gelecek çözümlerdendir. Kabarcık sıralamada yan yana iki eleman karşılaştırılır; küçükten büyüğe sıralarken ikinci eleman küçükse yer değiştirilir. Birleştirmeli (merge), hızlı (quick) ve yığın (heap) sıralama ise daha gelişmiş algoritmalardır ve ilk akla gelen çözümü kullanmazlar.
- **En büyük/küçük bulma:** Bir eleman alınır, geri kalanlarla karşılaştırılır. Bu ilk akla gelen çözümdür ve alternatifi yoktur; karşılaştırma mutlaka gereklidir. Burada kaba kuvvet verimli çalışır.
- **Arama:** Doğrusal arama kaba kuvvettir. Sıralı bir dizide daha iyi bir yöntem olan ikili arama (binary search) vardır, ama sırasız bir dizi için arama yaparken daha iyi bir çözüm düşünmek mümkün değildir.
- **Dizgi eşleme:** İki dizgi karakter karakter karşılaştırılır; eşleşme yoksa kısa dizgi bir karakter kaydırılır. Bu ilk akla gelen yöntemdir ama iyi değildir; çok daha verimli algoritmalar vardır.

Kaba kuvvet çözümleri çoğu zaman verimlilik bakımından iyi olmayabilir ya da daha iyi alternatifleri olabilir, ama bu her zaman böyle değildir.

> **Hocanın vurgusu:** Kaba kuvvet yaklaşımı ilk aklınıza geldiğinde denemek ve uygulamak gerekir, ama daha iyisi var mı diye de bakmak gerekir.

### 8.2 Kapsamlı arama (exhaustive search)

Kapsamlı arama da bir kaba kuvvet çözümüdür ve kombinatorik problemlerde (kombinasyon, permütasyon, alt küme problemleri) kullanılır: bütün olasılıklara, bütün alt kümelere ve kombinasyonlara bakılır.

**Soru:** Kapsamlı arama nedir, bir örnek verilebilir mi? **Cevap (bir öğrenci sohbette yazdı):** 8 vezir problemi. Hoca bunu $n$ vezir problemi olarak genelleştirir: $n$ veziri $n \times n$'lik bir tahtaya birbirini yemeyecek biçimde yerleştirmek. Bütün olasılıklara bakılıyorsa kapsamlı arama yapılıyor demektir.

Diğer örnekler:

- **Sırt çantası problemi (knapsack):** Bir hırsız bir eve girer; çuvalının bir kapasitesi, eşyaların birer değeri vardır. Amaç kapasiteyi aşmadan en değerli eşyaları almaktır. $n = 4$ eşya (1, 2, 3, 4) için bütün kombinasyonlara bakılır: yalnız 1 mi, 1 ve 4 mü, 1, 2, 3, 4 hepsi mi, 4 ve 3 mü... Her kombinasyonun çuvala sığıp sığmadığı ve değerinin bütün olasılıkların en yükseği olup olmadığı kontrol edilir. Bazen tek bir eşyanın değeri diğerlerinin toplamından yüksektir ve sığar; bazen daha değerli bir kombinasyon çuvala sığmaz.
- **Gezgin satıcı problemi (traveling salesman):** Bir satıcı bütün şehirleri en az yakıt harcayarak gezmek ister. Bütün sıralamalara bakmak gerekir; bu, çizgede (graf) olası turların toplamda en kısasını bulma problemidir.

Kapsamlı arama daha çok optimizasyon problemlerinde karşılaşılır. Bu problemler $n$ büyüdüğünde genellikle polinom zamanda çözülemez; kapsamlı arama bir yere kadar işe yarar. Daha büyük girdiler için dersin ilerleyen kısımlarında dinamik programlama ve dal ve sınır (branch and bound) gibi yaklaşımlar görülecektir. Çizgelerde en küçük kapsayan ağaç (minimum spanning tree) daha önce görülmüştü; derinlik öncelikli arama (DFS) ve genişlik öncelikli arama (BFS) ile analizleri de derste ele alınacaktır.

> **Ek bilgi (derste anlatılmadı):** $n$ elemanlı bir kümenin $2^n$ alt kümesi vardır; sırt çantası probleminin kapsamlı aramayla çözümü bu yüzden en az $\Omega(2^n)$ adım gerektirir. Gezgin satıcı probleminde ise $n$ şehir için $(n-1)!/2$ farklı tur vardır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00 ve derste sözlü, 00:24:30): MaxElement algoritmasının temel işlemi nedir, $C(n)$ nedir ve neden en kötü/ortalama/en iyi durum ayrımı yapılmaz?

> **Çözüm (derste verildi):** Temel işlem `A[i] > max` karşılaştırmasıdır. $C(n) = \sum_{i=1}^{n-1} 1 = n-1 \in \Theta(n)$. Döngü her durumda sonuna kadar döndüğü için üç durum aynıdır.

**Soru 2** (ekrandan, 00:40:00; derste sözlü, 00:32:31): UniqueElements algoritmasının en kötü durum karşılaştırma sayısını bulun. En iyi ve en kötü durum aynı mıdır?

> **Çözüm (derste verildi):** Aynı değildir; ilk iki eleman eşitse tek karşılaştırmada biter. $C_{worst}(n) = \sum_{i=0}^{n-2} \sum_{j=i+1}^{n-1} 1 = \sum_{i=0}^{n-2} (n-1-i) = (n-1)^2 - \frac{(n-2)(n-1)}{2} = \frac{n(n-1)}{2} \in \Theta(n^2)$.

**Soru 3** (ekrandan, 00:50:00): Özyinelemeli faktöriyel algoritmasında çarpma sayısının yineleme bağıntısını ve başlangıç koşulunu yazıp çözün.

> **Çözüm (derste verildi):** $M(n) = M(n-1) + 1$ ($n > 0$), $M(0) = 0$. $M(n) = M(n-i) + i$; $i = n$ ile $M(n) = n \in \Theta(n)$.

**Soru 4** (ekrandan, 01:00:00; derste sözlü, 00:54:59): `BinaryDigit(n)` algoritmasının temel işlemi, yineleme bağıntısı ve karmaşıklığı nedir?

> **Çözüm (derste verildi):** Temel işlem toplamadır. $A(n) = A(\lfloor n/2 \rfloor) + 1$, $A(1) = 0$. $n = 2^k$ ile $A(2^k) = A(2^{k-i}) + i$; $i = k$ için $A(2^k) = k = \log_2 n \in \Theta(\log n)$.

**Soru 5** (ekrandan, 01:25:00, "Exercise 1"): $x(n) = x(n-1) + n$, $n > 0$, $x(0) = 0$ yineleme bağıntısını geriye doğru yerine koyma yöntemiyle çözün.

> **Çözüm (derste verildi):** $x(n) = x(n-i) + (n-i+1) + \dots + n$; $i = n$ için $x(n) = 1 + 2 + \dots + n = \frac{n(n+1)}{2} \in \Theta(n^2)$.

**Soru 6** (derste sözlü, 00:52:02): Faktöriyelde temel işlem çarpma iken $M(n)$ bağıntısında neden $+1$ yazılır?

> **Çözüm (derste verildi):** $+1$, o çağrıda yapılan temel işlem (bir çarpma) sayısıdır; çarpma toplamaya dönüştürülmez. Temel işlem başka bir işlem de olabilir ve çağrı başına birden fazla yapılabilir.

## Dersin Toparlaması

Bu derste algoritma analizinde kullanılan matematik araçları (toplam formülleri, toplam işleme kuralları, taban/tavan eşitlikleri) hatırlatıldı ve bu araçlarla iki tür algoritmanın analizi yapıldı. Özyinelemesiz algoritmalarda girdi boyutu ve en içteki döngüdeki temel işlem belirlenip döngüler toplam ifadesine çevrildi: MaxElement için $\Theta(n)$, UniqueElements için en kötü durumda $\Theta(n^2)$ bulundu. Özyinelemeli algoritmalarda sözde koddan yineleme bağıntısı ve başlangıç koşulu yazılıp geriye doğru yerine koyma ile çözüldü: faktöriyel $\Theta(n)$, ikilik basamak sayısı $\Theta(\log n)$, $x(n) = x(n-1) + n$ ise $\Theta(n^2)$ çıktı. Ardından deneysel analizin nasıl yapılacağı ve algoritma görselleştirme anlatıldı, Big Theta kullanımının durumlarla değil iki taraflı sınırla ilgili olduğu hatırlatıldı.

Son bölümde kaba kuvvet ve kapsamlı arama yaklaşımları tanıtıldı; sıralama, arama, dizgi eşleme, $n$ vezir, sırt çantası ve gezgin satıcı örnekleri üzerinden bu yaklaşımların ne zaman yeterli, ne zaman yetersiz olduğu tartışıldı. Bir sonraki derste böl ve yönet (divide and conquer) ile azaltarak yönet (decrease and conquer) yaklaşımlarının ele alınacağı, böl ve yönetin hangi problemlere uygulandığında anlamlı, hangilerinde gereksiz iş yükü olduğunun tartışılacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
