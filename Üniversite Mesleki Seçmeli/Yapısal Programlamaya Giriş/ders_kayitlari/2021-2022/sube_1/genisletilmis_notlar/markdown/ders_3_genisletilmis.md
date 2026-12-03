# Ders 3 Genişletilmiş Notu: Algoritma Geliştirme ve İyileştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Karmaşıklık fikri: Gauss formülü ve Stirling yaklaşımı
- 2. Problem: $x^n$'i döngüyle hesaplamak
- 3. Problem: $\pi$'yi seri açılımıyla hesaplamak
- 4. Problem: $e^x$'i seri açılımıyla hesaplamak ve iç döngülerden kurtulmak
- 5. Önce çöz, sonra iyileştir
- 6. Problem: $n$. Fibonacci sayısı ve bellek iyileştirmesi
- 7. Problem: Basamaklarının küplerinin toplamı kendisine eşit sayılar
- 8. Döngü türü seçimi: dizide arama
- 9. Önermeler, karşı örnek ve ispat
- Örnek Sorular

## 1. Karmaşıklık fikri: Gauss formülü ve Stirling yaklaşımı

Ders online yapıldı. Hoca tahta yerine bir tablet kullanarak çözümleri ekranda çizdi. Ders boyunca öğrencilerin sesli katılımını istedi ve soruları sözlü tartışarak ilerledi.

### 1.1 Gauss toplam formülü

Önceki derste görülen formül hatırlatıldı (ekrandan, 00:15:00):

$$\sum_{i=1}^{n} i = 1 + 2 + 3 + \dots + n = \frac{n(n+1)}{2}$$

Bu toplamı döngüyle hesaplamak $n$ tane toplama gerektirir. Formül ise $n$ ile 1'i toplamak, sonucu $n$ ile çarpmak ve 2'ye bölmekten ibarettir. Bu işlemlerin sayısı $n$'e bağlı değildir: $n$ ne kadar büyürse büyüsün işlem adedi değişmez. Bu yüzden formül, $O(n)$ olan algoritmayı $O(1)$'e indirir. Tahtaya bunun anlamı "$n$'den bağımsız sayıda işlem" diye not edildi (ekrandan, 00:20:00).

### 1.2 Çarpım için benzer bir formül var mı?

Aynı soru çarpım için soruldu:

$$\prod_{i=1}^{n} i = 1 \cdot 2 \cdot 3 \cdots n = n!$$

Bu işlem de doğrudan yapılırsa $n$ çarpma gerektirir, yani $O(n)$'dir. Burada akla gelen formül Stirling yaklaşımıdır (ekrandan, 00:20:00):

$$n! \approx \sqrt{2\pi n}\left(\frac{n}{e}\right)^n$$

Hoca öğrencilere bu formülün işlem sayısını azaltıp azaltmadığını sordu. Bir öğrencinin doğru cevabı "yine $O(n)$" oldu. Gerekçe şudur: $2\pi n$'yi hesaplayıp karekökünü almak ve $n/e$'yi bulmak sabit sayıda işlemdir. Ama $\left(\frac{n}{e}\right)^n$ kuvveti doğrudan hesaplanırsa $n$ kez çarpma gerekir. Böylece karmaşıklık yine $O(n) \rightarrow O(n)$ kalır.

Hoca ayrıca Gauss formülünde eşittir, Stirling formülünde ise "yaklaşık eşittir" bulunduğuna dikkat çekti. Stirling formülü belli bir hata payıyla değer verir; bu hatayı düzeltmek için formüle ek terimler eklenebilir.

> **Ek bilgi (derste anlatılmadı):** Stirling yaklaşımının göreli hatası $n$ büyüdükçe küçülür. Hatayı azaltan ek terimler büyük olasılıkla $\left(1 + \frac{1}{12n} + \dots\right)$ biçimindeki bir düzeltme çarpanıyla gelir.

### 1.3 $O(\log_2 n)$'in değeri

Hoca, birkaç hafta sonra özyinelemeli yapılar işlenirken $x^n$'in $n$ yerine $\log_2 n$ işlemle hesaplanabileceğinin görüleceğini söyledi. Bu yapıldığında Stirling formülü de işe yarar hale gelir: $n!$ yaklaşık olarak $O(\log_2 n)$ karmaşıklıkta hesaplanabilir.

Bu kazancın büyüklüğünü göstermek için $n = 1024$ örneği verildi. $O(n)$ bir algoritma 1024 işlem yapar; $O(\log_2 n)$ bir algoritma ise $\log_2 1024 = 10$ işlem yapar. Yani yaklaşık 100 kat iyileşme olur. $n = 2^k$ ise bu, $2^k$ işlemden $k$ işleme geçmek demektir ve $n$ büyüdükçe kazanç artar.

Benzer büyük bir kazanç $O(n^2)$'den $O(n \log_2 n)$'e geçiştir. Bubble sort gibi standart sıralama algoritmaları $O(n^2)$'dir; quicksort ve merge sort gibi algoritmalar ise $O(n\log_2 n)$ karmaşıklığa sahiptir.

## 2. Problem: $x^n$'i döngüyle hesaplamak

### 2.1 İlk deneme

Hedef, $x^n$'i şimdilik $O(n)$ karmaşıklıkla bulmaktır. Akış diyagramı `START` ile başlar, kullanıcıdan `x` ve `n` okunur. Önerilen ilk çözüm şuydu: `i ← 1`'den `n`'e kadar birer artan bir döngü ve döngünün içinde `x = x * x`; döngüden sonra `x` yazdırılır.

Hoca bu algoritmanın ne vereceğini sordu. Öğrencilerden "$x^2$", "$x^n$" ve "$x^{n+1}$" cevapları geldi. Doğrusunu görmek için algoritma adım adım çalıştırıldı.

### 2.2 İzleme tablosu

Başlangıç değerleri $x = 2$, $n = 4$ seçildi; beklenen sonuç $2^4 = 16$'dır. Her turda, işlem bittikten sonraki $x$ değeri tabloya yazıldı (ekrandan, 00:35:00):

| $i$ | $x$ (tur sonunda) |
|---|---|
| 1 | $2 \cdot 2 = 4$ |
| 2 | $4 \cdot 4 = 16$ |
| 3 | $16 \cdot 16 = 256$ |
| 4 | $256 \cdot 256 = 2^{16}$ |

İstenen 16 değerine daha ikinci turda ulaşıldı ve algoritma devam ettikçe değeri aştı. Sonuç $2^4$ değil $2^{16}$ oldu. Bu algoritma $x^2$, $x^n$ ya da $x^{n+1}$ bulmaz; her turda önceki değerin karesini aldığı için $x^{2^n}$ bulur. ($x^{n+1}$ olsaydı sonuç 32 çıkardı.)

### 2.3 Doğru çözüm

Hata, hem sonucun biriktirildiği hem de çarpan olarak kullanılan değişkenin aynı ($x$) olmasıdır. Bir öğrenci $x$'i başka bir değişkene kopyalayıp çarpan olarak kullanmayı önerdi. Başka bir öğrencinin `x = x * (x+1)` önerisi ise yanlıştır, çünkü bu da önceki değerin karesinden büyük bir sayıya gider. Bize gereken, önceki değerin karesi değil, $x$ katıdır:

$$x^n = x \cdot x^{n-1}$$

Bu bağıntıyla çözüm şöyle kurulur (ekrandan, 00:35:00):

```text
START
oku x, n
T = 1
i ← 1 .. n (artış 1):
    T = T * x
yaz T
STOP
```

Bir öğrenci döngü sınırını $\sqrt{n}$ yapmayı önerdi; hoca bunun da bir çözüm yolu olabileceğini söyledi, çünkü kare alma her turda üssü ikiye katlar.

Bir öğrenci de döngü sayısının $n-1$ olması gerekip gerekmediğini sordu. Hoca haklı olduğunu söyledi: `T` başlangıçta `x` alınırsa döngü $n-1$ kez dönmelidir. `T = 1` ile başlanırsa döngü $n$ kez döner ve diyagram bu haliyle doğrudur.

## 3. Problem: $\pi$'yi seri açılımıyla hesaplamak

### 3.1 Seri ve sadeleştirme

$\pi$'nin açılımlarından biri tahtaya yazıldı (ekrandan, 00:45:00):

$$\pi = 4 - \frac{4}{3} + \frac{4}{5} - \frac{4}{7} + \frac{4}{9} - \frac{4}{11} + \frac{4}{13} - \dots$$

Bu sonsuz bir seridir. Bir terim, iki terim, üç terim diye kullanılan terim sayısı arttırıldıkça toplam $\pi$'ye yaklaşır. Problem şudur: kullanıcıdan alınan terim sayısı $N$ için $\pi$'nin yaklaşık değerini bulmak.

İlk sadeleştirme, bütün terimlerde ortak olan 4'ü dışarı almaktır:

$$\pi = 4\left(\frac{1}{1} - \frac{1}{3} + \frac{1}{5} - \frac{1}{7} + \frac{1}{9} - \dots\right)$$

Parantez içi hesaplanır, sonuç en sonda 4 ile çarpılır. Çıktı kutusuna `P*4` yazıldı (ekrandan, 00:45:00).

### 3.2 Payda ve işaret

$i$. terimin paydasını bulmak için $i \to$ payda eşlemesi kuruldu: $1 \to 1$, $2 \to 3$, $3 \to 5$, $4 \to 7$, $5 \to 9$. Bir öğrenci $2n-1$ dedi; hoca $n$ sabit kaldığı için bunun $2i-1$ olması gerektiğini belirtti. Örneğin $i=3$ için $2\cdot 3 - 1 = 5$, $i=4$ için $2\cdot 4 - 1 = 7$.

Önce işaret düşünülmeden `P = 0` ile başlanıp döngüde `P = P + 1/(2*i-1)` yazıldı. $i = 1, 2, 3$ için terimler $1/1$, $1/3$, $1/5$ olarak doğru çıkıyor.

İşaret için gözlem: $i$ tekse $+$, çiftse $-$ (ekrandan, 00:45:00). Tek-çift sınaması `mod` ile yapılır.

### 3.3 Birinci çözüm: `if` ile

```text
START
oku N
P = 0
i ← 1 .. N (artış 1):
    eğer i mod 2 == 1 ise  M = 1
    değilse                M = -1
    P = P + M * 1/(2*i - 1)
yaz P*4
STOP
```

(ekrandan, 00:45:00). Bir öğrenci bu çözümde sorun görmediğini söyledi; $i$'ye göre $M$ ya $+1$ ya $-1$ olur ve $P$'ye terim artı ya da eksi olarak eklenir. $N$ ne kadar büyükse sonuç $\pi$'ye o kadar yakındır.

> **Hocanın vurgusu:** Önce herkesin çözümü anlaması gerekir, iyileştirme ondan sonra gelir. Çözmeden iyileştirme olmaz.

### 3.4 İkinci deneme: kuvvetle

`if` yerine işaret doğrudan şöyle yazılabilir (ekrandan, 00:50:00):

$$M = (-1)^{i+1}$$

Hoca bunun işlemi hızlandırıp hızlandırmayacağını sordu. Bazı öğrenciler "hızlanır" dedi, çünkü doğru-yanlış sınamasından kurtululuyor. Hoca bunun yanlış olduğunu gösterdi: $(-1)^{i+1}$'i hesaplamak $-1$'i $i$ kez kendisiyle çarpmak demektir. $n$ bir milyon olduğunda her terim için bu kadar çarpma yapılır ve algoritma korkunç derecede yavaşlar. Tek bir işlem yerine çok sayıda işleme geçilmiş olur.

### 3.5 En iyi çözüm: işareti çevirmek

Bir öğrenci her turda $-1$ ile çarpmayı önerdi. $M$'nin değerleri sırayla $1, -1, 1, -1, \dots$ olur; başka değer almaz. Dolayısıyla her turda `M = M * -1` yapmak işareti sürekli değiştirir (ekrandan, 00:50:00):

```text
START
oku N
P = 0, M = -1
i ← 1 .. N (artış 1):
    M = M * -1
    P = P + M * 1/(2*i - 1)
yaz P*4
STOP
```

Diyagram önce `M = 1` başlangıcıyla çizildi. Bir öğrenci, çarpma toplamadan önce yapıldığı için ilk terimin eksi çıkacağını fark etti. Hoca haklı olduğunu söyledi: ya `M` başlangıçta $-1$ yapılmalı ya da `M = M * -1` toplamanın altına alınmalıdır. Sonuçta `if`'li yapı yerine tek bir çarpma işlemi kullanılmış oldu.

## 4. Problem: $e^x$'i seri açılımıyla hesaplamak ve iç döngülerden kurtulmak

### 4.1 Seri ve genel çözüm

Aranın ardından $e^x$'in açılımı tahtaya yazıldı (ekrandan, 01:15:00):

$$e^x = 1 + \frac{x}{1} + \frac{x^2}{2!} + \frac{x^3}{3!} + \dots$$

Burada da kullanılan terim sayısı arttıkça değer $e^x$'e yaklaşır. Baştaki 1 başta düşünülmeyip sonradan eklenebilir. Geriye kalan terimlerin genel hali $\frac{x^i}{i!}$'dir. Pay `K` ($x^i$), payda `L` ($i!$) diye adlandırıldı. Her turda `K/L` bulunup toplam değişkeni `T`'ye eklenir. Kullanıcıdan `X` ve `N` alınır.

### 4.2 Standart çözüm: iç içe döngüler

$x^i$'yi bulmak için ikinci bölümdeki $x^n$ çözümü kullanıldı; $i!$ için de benzer bir döngü kuruldu (ekrandan, 01:15:00):

```text
START
oku X, N
T = 1                      (tahtada; bkz. Ders sonrası not)
i ← 1 .. N (artış 1):
    K = 1
    J ← 1 .. i (artış 1):
        K = K * X
    L = 1
    J ← 1 .. i (artış 1):
        L = L * J
    T = T + K/L
yaz T + 1
STOP
```

İkinci iç döngüde `J` yeniden kullanılabilir, çünkü ilk iç döngüde işi bitmiştir. `L`'nin güncellemesi derste öğrencilere soruldu ve `L = L * J` diye tamamlandı.

**Soru:** Üçüncü döngü neden `J-1`'den başlıyor gibi görünüyor? **Cevap:** Orada `J-1` değil, `J ← 1` yazılmak istendi; yani `J`'nin ilk değeri 1'dir. Hoca yazıyı silip düzeltti.

> **Ders sonrası not:** Tahtadaki diyagramda hem `T = 1` başlangıcı hem de çıktıda `T+1` görünüyor (ekrandan, 01:15:00). Hoca önce `T`'yi "baştaki 1'i ifade etmek için" 1'den başlattı, sonra çıktıya da `+1` ekledi. Böyle olursa 1 iki kez eklenir ve sonuç tam 1 fazla çıkar (python ile denetlendi). Doğrusu ya `T = 0` ile başlayıp `T+1` yazdırmak ya da `T = 1` ile başlayıp `T` yazdırmaktır.

### 4.3 İyileştirme: önceki değeri kullanmak

Hızlandırma için iki bağıntı yazıldı (ekrandan, 01:20:00):

$$x^n = x^{n-1} \cdot x \qquad\qquad n! = (n-1)! \cdot n$$

Bu bağıntılar sayesinde iki iç döngü de kaldırılır. `K = 1` ve `L = 1` döngünün dışına, başlangıca alınır. Döngüde yalnızca `K = K * X` ve `L = L * i` yapılır. (Hoca önce `L * J` yazdı, sonra `L * i` olarak düzeltti.)

```text
START
oku X, N
T = 0, K = 1, L = 1
i ← 1 .. N (artış 1):
    K = K * X
    L = L * i
    T = T + K/L
yaz T + 1
STOP
```

(Diyagram ekrandan, 01:20:00; `T = 0` başlangıcı yukarıdaki düzeltmeye göre yazıldı.)

Bunun neden çalıştığı adım adım gösterildi. Başlangıçta `K = 1`'dir. $i = 1$'de `K`, $x$ ile çarpılıp $x$ olur. $i = 2$'de tekrar $x$ ile çarpılıp $x^2$ olur. $i = 3$'te $x^3$ olur. Yani `T`'ye ekleme yapılan noktada `K` her zaman $x^i$'ye eşittir. Aynı şekilde `L` önce 1 ile, sonra 2 ile, sonra 3 ile çarpılır; ekleme noktasında `L` her zaman $i!$'e eşittir. Her turda sıfırdan hesaplamak yerine bir önceki turun sonucu kullanılır. Böylece karmaşıklık kabaca $O(n^2)$'den $O(n)$'e düşer.

## 5. Önce çöz, sonra iyileştir

Hoca bu örneklerden genel bir ders çıkardı. Bir problem önce ana hatlarıyla, standart biçimde çözülür. Çözüm gerçekleştikten sonra onun üzerinde düşünülür: "Bu çözümü nasıl iyileştirebilirim?" Bu yinelemeli bir süreçtir. Hoca, $e^x$ algoritmasının iyileştirilmiş halini doğrudan verseydi bunun çok anlamlı olmayacağını söyledi.

$\pi$ örneğinde `if`'ten kurtulmak, $e^x$ örneğinde iç içe döngülerden kurtulmak için yardımcı bilgiler kullanıldı. $x^n = x^{n-1}\cdot x$ gibi bağıntıları bilmeden bu kestirme çözümü düşünmek kolay değildir. Ama iyileştirme yaptıkça teknikler birikir; her algoritma için ayrı bir hızlandırma tekniği icat etmek gerekmez. Teknikler zamanla bir "alet kutusu" gibi oluşur ve yeri geldikçe çıkarılıp kullanılır.

> **Hocanın vurgusu:** İlk önce iyi çözmek diye bir şey yoktur; önce çözeceksiniz. Problem çözüldükten sonra o çözümü inceleyip nasıl iyileştireceğinize kafa yoracaksınız.

## 6. Problem: $n$. Fibonacci sayısı ve bellek iyileştirmesi

Önceki problemler hız üzerineydi. Bu problemde iyileştirme bellek açısından yapılır.

### 6.1 Dizili çözüm

Fibonacci sayıları 1, 1, 2, 3, 5, 8, 13, ... diye gider; her eleman kendinden önceki iki elemanın toplamıdır (ekrandan, 01:35:00):

$$F_i = F_{i-1} + F_{i-2}$$

$n$. Fibonacci sayısını bulmak için bir `F` dizisi oluşturulabilir (ekrandan, 01:30:00):

```text
START
oku N
F[1] = 1
F[2] = 1
i ← 3 .. N (artış 1):
    F[i] = F[i-1] + F[i-2]
yaz F[N]
STOP
```

### 6.2 Dizisiz çözüm

Örneğin 100.000. Fibonacci sayısı istenirse bu çözüm için 100.000 elemanlık bir dizi, yani bellekte $n$'e bağlı bir alan ayırmak gerekir. Amaç, $n$'den bağımsız, sabit sayıda değişken kullanan bir çözümdür; hız şimdilik önemli değildir. Öğrencilere birkaç dakika süre verildi ve çözümü kâğıt kalemle yazmaları istendi. Bir öğrencinin özyineleme önerisine hoca burada buna gerek olmadığını söyledi. Başka bir öğrenci geçici bir değişkenle değerleri kaydırmayı önerdi.

Derste kurulan çözüm (derste sözlü, 01:34:13 - 01:36:46; dizi kutuları yerine `F1`, `F2` yazılmış hali ekrandan, 01:35:00):

```text
START
oku N
F1 = 1      (bir önceki değer)
F2 = 1      (iki önceki değer)
i ← 3 .. N (artış 1):
    Fn = F1 + F2
    F1 = F2
    F2 = Fn
yaz Fn
STOP
```

Yalnızca `Fn = F1 + F2` yazılıp bırakılırsa döngü her turda aynı iki sayıyı toplar. Bir sonraki tura geçerken `F1` ve `F2`'nin bir adım kaydırılması gerekir. Bir öğrencinin `F2 = F1, F1 = F1` önerisi düzeltildi: doğru sıra önce `F1 = F2`, sonra `F2 = Fn`'dir.

> **Ders sonrası not:** Hoca `F1`'i "bir önceki", `F2`'yi "iki önceki" diye tanımladı; kaydırma adımları ise `F2`'yi daha yeni değer olarak kullanır. İki değer de toplamda simetrik olduğundan sonuç değişmez. Kurulan çözüm python ile denetlendi. Bu çözüm $N \ge 3$ için çalışır; $N = 1$ ya da $2$ için döngüye girilmediğinden `Fn` atanmamış kalır.

Bu çözümde üç değişken (`Fn`, `F1`, `F2`) kullanıldı. Hoca, iki değişkenle de çözülüp çözülemeyeceğini düşünmeyi öğrencilere bıraktı; tek değişkenle mümkün olmadığını düşündüğünü söyledi.

İki çözümün de zaman karmaşıklığı $O(n)$'dir; fark yalnız bellektedir. Hoca ileride $n$. Fibonacci sayısının yaklaşık değil, tam olarak $O(\log_2 n)$ işlemle bulunabileceğinin görüleceğini söyledi. Her eleman önceki iki elemana bağlı olduğundan bu ilk bakışta imkânsız gibi gelse de çok şık bir çözümü vardır.

## 7. Problem: Basamaklarının küplerinin toplamı kendisine eşit sayılar

### 7.1 Problem

1 ile 1000 arasındaki sayılardan basamaklarının küplerinin toplamı kendisine eşit olanlar aranır (ekrandan, 01:45:00). $abc$ üç basamaklı bir sayıysa koşul şöyle yazılır:

$$100a + 10b + c = a^3 + b^3 + c^3$$

Örnekler: 1 sayısı koşulu sağlar ($1^3 = 1$). 153 de sağlar:

$$153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27$$

Bu problem çok ayrıntılı çözülmedi, genel çözüm yolu gösterildi. `i ← 1 .. 1000` döngüsünde önce $i$'den $a$, $b$, $c$ basamakları elde edilir, sonra yukarıdaki eşitlik bir `if` ile sınanır.

### 7.2 Basamak ayırma

Örnek sayı $i = 467$ alındı (ekrandan, 01:45:00). Birler basamağı 10'a bölümden kalanla bulunur: `c = i mod 10` = 7. Bir öğrenci şöyle devam etti: $467 - 7 = 460$, bu 10'a bölünür ve 46 elde edilir; `46 mod 10` = 6 = $b$ olur. Tahtaya $\frac{i-c}{10}$ yazıldı.

Başka bir öğrenci "div" ile tam sayı bölmesi yapmayı önerdi. Hoca akış diyagramında tam sayı bölmesinin yuvarlama gösterimiyle yazıldığını anlattı:

- $\lfloor i/10 \rfloor$: aşağı yuvarlama. $467/10 = 46{,}7 \rightarrow 46$.
- $\lceil i/10 \rceil$: yukarı yuvarlama. $46{,}7 \rightarrow 47$.

Burada her zaman aşağı yuvarlama istenir. Bir öğrenci $b$'yi bulduktan sonra $46 - 6 = 40$, $40/10 = 4 = a$ diye devam etmeyi önerdi.

<!-- BELİRSİZ: Yüzler basamağı (a) için tahtaya yazılan son ifade altyazıda net değil ve karelerde görünmüyor; büyük olasılıkla a = ⌊i/100⌋ biçimindeydi. -->

> **Ders sonrası not:** Hoca 153 dışında bu koşulu sağlayan iki sayı daha olduğunu söyledi. Python ile 1-999 aralığı tarandığında koşulu sağlayan sayılar 1, 153, 370, 371 ve 407 çıkar; yani 1 ve 153 dışında üç sayı daha vardır.

## 8. Döngü türü seçimi: dizide arama

Hoca, bir dizide bir sayının aranmasıyla ilgili birkaç soruyla döngü türü seçimini tartıştı (dizinin sıralı olmadığı varsayıldı):

- **İlk geçtiği yer:** Elemanlar tek tek kontrol edilir. Sayı bulununca durulacağı için `while` kullanmak mantıklıdır.
- **İkinci (ya da $k$.) geçtiği yer:** Bir öğrenci bir sayaç tutup sayaç 2 (ya da $k$) olana kadar `while` ile devam etmeyi önerdi. Hala `while`'da kalınabilir.
- **Son geçtiği yer:** Dizinin sonundan başlanır; `i` sondan başlayıp birer azaltılarak yine `while` ile aranır.
- **Bütün geçtiği yerler (ya da kaç kez geçtiği):** Burada `while`'ın anlamı yoktur, çünkü bulunduğu anda çıkılamaz; dizinin tamamı taranmak zorundadır. Bu durumda `for` kullanılır.

## 9. Önermeler, karşı örnek ve ispat

### 9.1 $n^2 + n + 41$ önermesi

Tahtaya şu önerme yazıldı (ekrandan, 01:55:00):

$$\forall n \in \mathbb{N}^+,\quad n^2 + n + 41 \text{ asal sayıdır.}$$

İlk değerler denendi:

| $n$ | $n^2 + n + 41$ | Asal mı? |
|---|---|---|
| 1 | $1 + 1 + 41 = 43$ | evet |
| 2 | $4 + 2 + 41 = 47$ | evet |
| 3 | $9 + 3 + 41 = 53$ | evet |

Bir öğrenci önermenin bir yerde yanlış çıkacağını, çünkü asal sayıları bulmanın bu kadar basit bir yolunun bilinmediğini söyledi. Hoca bir ayrıma dikkat çekti: önerme bütün asal sayıları ürettiğini iddia etmiyor; yalnızca bu formülle bulunan sayıların asal olduğunu söylüyor.

Karşı örnek $n = 40$ için bulundu (ekrandan, 02:05:00):

$$40 \cdot 40 + 40 + 41 = 1600 + 40 + 41 = 1640 + 41 = 40 \cdot 41 + 41 = 41 \cdot 41 = 1681$$

1681, 41'e bölündüğü için asal değildir; önerme yanlıştır. Önermeyi $n$ için bir üst sınırla kısıtlarsak doğru bir önermeye dönüşür.

> **Ders sonrası not:** Hoca önermenin 38'den küçük (ya da 38'e kadar) $n$ değerleri için doğru olduğunu söyledi. Python denetimine göre $n^2+n+41$, $n = 0, 1, \dots, 39$ değerlerinin hepsi için asaldır; ilk asal olmayan değer $n = 40$'ta çıkar ($n = 41$ için de $41 \cdot 43$ olduğundan asal değildir).

> **Hocanın vurgusu:** Bir önermenin doğru olduğunu, doğru çıkan örneklerin sayısına bakarak söyleyemeyiz. Çok sayıda denemede asal çıkması, bundan sonra da asal çıkacağını ispatlamaz.

### 9.2 $a^4 + b^4 + c^4 = d^4$ önermesi

İkinci önerme "vardır" değil "yoktur" biçimindedir (ekrandan, 02:05:00):

$$\neg\exists\, a, b, c, d \in \mathbb{N}^+,\quad a^4 + b^4 + c^4 = d^4$$

Yani bu eşitliği sağlayan dört pozitif tam sayı yoktur.

**Soru:** $a$, $b$, $c$ birbirinden farklı mı olmalı? **Cevap:** Böyle bir koşul yok.

**Soru:** O zaman 0 eşitliği sağlamaz mı? **Cevap:** Sağlamaz, çünkü sayıların pozitif olduğu yazıyor.

Bu önerme ortaya atıldıktan sonra yanlış olduğu ortaya çıktı. Onu yanlışlayan değerler şunlardır (ekrandan, 02:05:00):

$$a = 95800,\quad b = 217519,\quad c = 414560,\quad d = 422481$$

Bu sayıların dördüncü kuvvetleri alınıp ilk üçü toplanırsa $d^4$ elde edilir (python ile tam sayı olarak denetlendi). Önermenin yanlışlığı ancak 1988'de bulunabildi.

> **Ders sonrası not:** Hoca 1988'in yaklaşık 39 yıl önce olduğunu söyledi; ders 2022'de yapıldığına göre bu yaklaşık 34 yıldır.

### 9.3 Neden bu kadar geç bulundu?

Hoca, ilk önermenin yanlışlığının kısa sürede, ikincisinin ise çok uzun sürede bulunmasının nedenini sordu. Bir öğrencinin bellekteki bit sayısıyla ilgili önerisine hoca "hayır" dedi. Açıklama şöyledir:

- Bilgisayarla bir önermenin doğruluğu sayısal olarak ispatlanamaz. 1, 2, 3 diye denemeye başlarsınız ama bir yerde durmanız gerekir. Örneğin bir milyara kadar hepsi doğru çıksa bile önermeye "doğru" diyemezsiniz; yalnızca "denediğim değerler için doğru" diyebilirsiniz.
- Bir önermenin yanlış olduğunu ise bilgisayarla gösterebilirsiniz, çünkü bunun için tek bir karşı örnek yeterlidir. İlk önermede $n = 40$ ya da $n = 41$ böyle bir örnektir.

İkinci önermeyi bilgisayarla yanlışlamak için dört iç içe döngü yazılır: her döngü $a$, $b$, $c$, $d$'den biri içindir. En içte $a^4 + b^4 + c^4 = d^4$ olup olmadığı sorulur; eşitlik bulunursa önerme yanlışlanmış olur. Kodu basittir. Ancak karşı örnekteki sayılar yüz binler mertebesindedir; deneme sayısı çok büyüktür. Aramayı kısmak için bazı basitleştirmeler yapılabilir, örneğin $d$'nin $a$, $b$, $c$'nin hepsinden büyük olması gerektiği. Yine de işlem çok uzundur ve bu sonuca bilgisayarlar olmadan ulaşmak çok güçtür.

> **Hocanın vurgusu:** Bir önermenin doğru olduğunu göstermek için binlerce, milyonlarca çalışan örneğe güvenemeyiz; ispat gerekir. Yanlış olduğunu göstermek içinse tek bir karşı örnek yeter.

> **Ek bilgi (derste anlatılmadı):** Bu önerme büyük olasılıkla Euler'in kuvvetler toplamı sanısının dördüncü kuvvetler için olan durumudur. Karşı örneklerin varlığı büyük olasılıkla 1988'de N. Elkies tarafından gösterildi; derste verilen karşı örnek de büyük olasılıkla aynı yıl R. Frye tarafından bilgisayar aramasıyla bulunan en küçük örnektir.

### 9.4 Goldbach önermesi

Son olarak şu önerme yazıldı (ekrandan, 02:10:00):

$$\text{2 dışındaki her çift tam sayı, iki asal sayının toplamıdır.}$$

Örneğin 48 ve 98 iki asal sayının toplamı olarak yazılabilir. Bir öğrenci önermenin doğru olduğunu, çünkü asal sayıların tek olduğunu ve tek ile tekin toplamının çift olduğunu söyledi. Hoca bu önermenin doğru mu yanlış mı olduğunun bugün bilinmediğini anlattı. Doğru olduğunu göstermek için ispat gerekir ve ispatı yapılamamıştır. Yanlış olduğunu göstermek için bir karşı örnek gerekir; çok büyük sayılara kadar gidilmiş ama hiçbir aykırı durum bulunamamıştır. Bu da doğru olduğunu göstermez.

Karşılaştırma için Gauss formülü hatırlatıldı: $\sum_{i=1}^{n} i = \frac{n(n+1)}{2}$'nin herkesçe kabul edilmiş bir ispatı vardır, bu yüzden onu denemeye gerek yoktur. İspat yoksa ya deneyip bir karşı örnek bulursunuz ya da ispatlarsınız.

> **Ek bilgi (derste anlatılmadı):** "Asal sayılar tektir" gerekçesi yetersizdir: 2 çift asaldır ve iki tek asalın toplamının çift olması, her çift sayının bu biçimde yazılabileceğini göstermez. Önerme büyük olasılıkla Goldbach sanısı adıyla bilinen önermedir.

Hoca bu tarz problemlerle ilgilenmek isteyenler için ders notlarındaki çalışma sorularını ve algoritma geliştirme pratiği sağlayan Project Euler sitesini önerdi (ekrandan, 02:10:00).

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Kullanıcıdan `x` ve `n` okuyan, `i ← 1 .. n` döngüsünde `x = x * x` yapan ve sonunda `x`'i yazdıran algoritma $x = 2$, $n = 4$ için ne verir? Algoritma neyi hesaplar ve nasıl düzeltilir?

> **Çözüm:** Tur sonundaki değerler 4, 16, 256, $2^{16}$'dır; algoritma $x^{2^n}$ hesaplar. Düzeltme: `T = 1` ile başlayıp döngüde `T = T * x` yapmak ve `T`'yi yazdırmak.

**Soru 2** (ekrandan, 00:45:00): $\pi = 4 - \frac{4}{3} + \frac{4}{5} - \frac{4}{7} + \dots$ serisinin ilk $N$ terimiyle $\pi$'yi hesaplayan algoritmayı tasarlayın. İşaret `if` olmadan ve kuvvet almadan nasıl üretilir?

> **Çözüm:** $i$. terim $\frac{1}{2i-1}$, toplam en sonda 4 ile çarpılır. İşaret `M = -1` başlangıcıyla her turda `M = M * -1` yapılarak üretilir; `P = P + M * 1/(2*i-1)`.

**Soru 3** (ekrandan, 01:15:00 ve 01:20:00): $e^x = 1 + \frac{x}{1} + \frac{x^2}{2!} + \dots$ açılımının ilk $N$ terimini hesaplayan algoritmayı önce iç içe döngülerle, sonra iç döngü kullanmadan yazın.

> **Çözüm:** İyileştirilmiş çözümde `K = 1`, `L = 1`, `T = 0` ile başlanır; döngüde `K = K * X`, `L = L * i`, `T = T + K/L` yapılır ve `T + 1` yazdırılır. Her turda `K` $= x^i$, `L` $= i!$ olur.

**Soru 4** (ekrandan, 01:30:00): $n$. Fibonacci sayısını dizi kullanmadan, sabit sayıda değişkenle bulan algoritmayı yazın.

> **Çözüm:** `F1 = 1`, `F2 = 1`; `i ← 3 .. N` için `Fn = F1 + F2`, `F1 = F2`, `F2 = Fn`; sonunda `Fn` yazdırılır.

**Soru 5** (derste sözlü, 01:37:00): Aynı problem yalnız iki değişkenle çözülebilir mi?

> **Çözüm (derste verilmedi):** Evet. `a = 1`, `b = 1` ile başlayıp `i ← 3 .. N` için `b = a + b`, `a = b - a` yapılırsa döngü sonunda `b` $= F_N$ olur (python ile denetlendi). İkinci adımda `b - a`, güncellemeden önceki `b` değerini verir.

**Soru 6** (ekrandan, 01:45:00): 1 ile 1000 arasında basamaklarının küplerinin toplamı kendisine eşit olan sayıları bulan algoritmanın genel yapısını kurun. 467 sayısının basamakları nasıl ayrılır?

> **Çözüm:** `c = i mod 10`, `b = ⌊i/10⌋ mod 10`, `a = ⌊i/100⌋`; sonra `100a + 10b + c == a³ + b³ + c³` sınanır. 467 için $c = 7$, $b = 6$, $a = 4$. Bu yolla bulunan sayılar 1, 153, 370, 371, 407'dir (python ile denetlendi).

**Soru 7** (derste sözlü, 01:49:43 - 01:52:01): Bir dizide bir sayının ilk geçtiği yer, $k$. geçtiği yer, son geçtiği yer ve bütün geçtiği yerler için `for` mu, `while` mı kullanılır?

> **Çözüm:** İlk, $k$. ve (sondan aranarak) son geçtiği yer için `while`; bütün geçtiği yerler için dizinin tamamı taranacağından `for`.

**Soru 8** (ekrandan, 01:55:00): $\forall n \in \mathbb{N}^+$, $n^2+n+41$ asaldır önermesi doğru mudur?

> **Çözüm:** Yanlıştır. $n = 40$ için $40\cdot 40 + 40 + 41 = 41^2 = 1681$ asal değildir.

**Soru 9** (ekrandan, 02:05:00): $a^4 + b^4 + c^4 = d^4$ eşitliğini sağlayan pozitif tam sayılar olmadığı önermesinin yanlışlığı neden çok geç bulundu? Bilgisayarla nasıl aranır?

> **Çözüm:** Bir önerme denemeyle ispatlanamaz, ama tek karşı örnekle yanlışlanır. Karşı örnek dört iç içe döngüyle aranır; en küçük karşı örnekteki sayılar ($95800$, $217519$, $414560$, $422481$) çok büyük olduğundan arama çok uzundur.

**Soru 10** (ekrandan, 02:10:00): "2 dışındaki her çift tam sayı iki asal sayının toplamıdır" önermesi doğru mudur?

> **Çözüm:** Bugün bilinmiyor: ispatı yapılamadı, karşı örneği de bulunamadı.

## Dersin Toparlaması

Bu derste algoritma tasarımında "önce çöz, sonra iyileştir" yaklaşımı örneklerle işlendi. Gauss ve Stirling formülleri üzerinden karmaşıklık fikri ($O(1)$, $O(n)$, $O(\log_2 n)$) hatırlatıldı. $x^n$ probleminde izleme tablosuyla bir algoritma hatası bulundu ve düzeltildi. $\pi$ ve $e^x$ seri açılımlarında hız iyileştirmeleri yapıldı: `if` yerine işaret çevirme, iç içe döngüler yerine bir önceki turun değerini kullanma. Fibonacci probleminde bellek iyileştirmesiyle dizi yerine sabit sayıda değişken kullanıldı. Basamak ayırmada `mod` ve tam sayı bölmesi, dizide aramada `for`-`while` seçimi tartışıldı.

Son bölümde matematiksel önermeler ele alındı. Sonlu sayıda doğru örnek bir önermeyi ispatlamaz, ama tek bir karşı örnek onu yanlışlar; bilgisayar karşı örnek aramada çok güçlü bir araçtır. Hoca, ileride özyinelemeli yapılarla $x^n$'in ve $n$. Fibonacci sayısının $O(\log_2 n)$ işlemle hesaplanacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
