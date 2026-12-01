# Ders 22 Genişletilmiş Notu: Böl ve Yönet, Merge Sort ve Quick Sort Tekrarı, Counting Sort, Radix Sort ve Quiz Çözümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Böl ve Yönet Yaklaşımı
- 2. Merge Sort Tekrarı
- 3. Kararlı (Stable) Sıralama
- 4. Merge Sortun Karmaşıklığı, Avantajları ve Dezavantajları
- 5. Quicksort Tekrarı
- 6. Quicksort Sözde Kodu ve Hoare Bölmesi
- 7. Quicksortun Karmaşıklığı
- 8. Karşılaştırmalı Sıralamalarda Best Case
- 9. Karşılaştırmasız Sıralama: Counting Sort
- 10. Radix Sort
- 11. Sıralama Algoritmalarının Genel Karşılaştırması
- 12. Quicksort ile Merge Sortun Karşılaştırılması
- Örnek Sorular
- Dersin Toparlaması

## 1. Böl ve Yönet Yaklaşımı

### 1.1 Genel plan

Ders, bir önceki hafta merge sort ve quicksort ile örneklenen böl ve yönet (divide and conquer) yaklaşımının slaytlar üzerinden toparlanmasıyla başladı. Slayttaki tanıma göre böl ve yönet, algoritma tasarımında en çok bilinen genel tekniktir ve şu plana göre çalışır (ekrandan, 00:10:00):

1. Problem, aynı türden ve ideal olarak yaklaşık eşit büyüklükte birkaç alt probleme bölünür.
2. Alt problemler çözülür. Bu genelde özyinelemeli (recursive) yapılır; alt problemler yeterince küçüldüğünde bazen farklı bir algoritma kullanılır.
3. Gerekirse alt problemlerin çözümleri birleştirilerek asıl problemin çözümü elde edilir.

Slayttaki şemada $n$ boyutlu problem $n/2$ boyutlu iki alt probleme ayrılır, her alt problemin çözümü bulunur ve bu iki çözüm birleşerek asıl problemin çözümünü verir (ekrandan, 00:15:00). Hoca, bilgisayar mühendisliğinde problemin genelde ikiye bölündüğünü, üçe ya da dörde bölen algoritmaların daha nadir olduğunu söyledi.

### 1.2 Özyineleme ve durma noktası

Alt problemler genellikle özyinelemeli çözüldüğü için hoca özyinelemeyi yeniden hatırlattı: fonksiyonun kendi kendini çağırması ve durma noktasının (base case) doğru belirlenmesi çok önemlidir; durma noktası yanlış belirlenirse sonsuz döngü oluşur. Özyinelemeli çağrılar, alt problemler belli bir boyuta inene kadar sürer. Merge sortta tek eleman kalana kadar bölündü. Quicksortta da benzer bir yaklaşım vardı, ama iki algoritmanın stratejisi farklıydı:

- Merge sortta bölme hiçbir hesap yapmadan ikiye ayırarak ilerler; asıl iş birleştirmededir.
- Quicksortta akıllı bir bölme stratejisi uygulanır, bölme noktası her seferinde değişir; birleştirmede ise hiçbir iş yapılmaz, çünkü her eleman zaten kendi yerine yerleşmiştir.

> **Hocanın vurgusu:** Özyineleme önemli bir konudur; base case'i ve fonksiyonun kendini çağırmasını iyi kavramak gerekir.

### 1.3 Böl ve yönet her probleme uygulanmalı mı?

Böl ve yönet birçok probleme uygulanabilir, ama her probleme uygulanmamalıdır. Sebebi, her özyinelemeli fonksiyon çağrısının bir maliyeti (overhead) olmasıdır. Daha basit çözümü olan ve böl ve yönetin ek bir avantaj getirmediği, yani zaman karmaşıklığının aynı kaldığı problemlerde böl ve yönet tercih edilmez.

Hocanın örneği $a^n$ hesabıydı (örneğin $2^8$). Sekiz tane 2'yi art arda çarparak sonuca gidilebilir; bu normalde bir `for` döngüsüyle iteratif çözülür. Aynı hesap böl ve yönetle yapılırsa merge sort ya da quicksorttaki gibi bir kazanç sağlanmaz: iteratif de, özyinelemeli de çözülse aynı sayıda çarpma yapılır, üstüne özyinelemeli çağrıların maliyeti eklenir. Bu yüzden doğrudan akla gelen basit yöntemle çözülebilen problemlerde böl ve yönetten kaçınılır.

> **Ders sonrası not:** Hocanın "aynı sayıda çarpma" ifadesi, $a^{n/2}$'nin iki yarı için ayrı ayrı hesaplandığı sürüm için geçerlidir. $a^{n/2}$ bir kez hesaplanıp karesi alınırsa çarpma sayısı büyük olasılıkla $O(\log n)$'e iner; bu sürüm gerçek bir kazanç sağlar.

> **Hocanın vurgusu:** Böl ve yönet yalnız avantaj getireceği durumlarda kullanılmalıdır; karmaşıklık aynıysa fonksiyon çağrısının overhead'i yüzünden tercih edilmemelidir.

Hoca iki elemanlı bir dizi üzerinden şemayı yeniden okudu: dizi ikiye bölünür, iki alt problem oluşur, karşılaştırılır, küçük olan başa, büyük olan sona yazılarak birleştirilir. Daha büyük $n$ için $n/2$ yeniden ikiye bölünür, $n/4$, $n/8$ olur ve elde bir ya da iki değer kalana kadar devam edilir.

## 2. Merge Sort Tekrarı

Slayttaki örnek bir önceki haftaki örnekle aynıdır (ekrandan, 00:20:00). 8 elemanlı dizi her turda ikiye bölünür; durma noktası tek eleman kalmasıdır. Bölerken hiçbir iş yapılmaz, birleştirmede küçük eleman başa alınır:

```text
Bölme:      8 3 2 9 7 1 5 4
            8 3 2 9 | 7 1 5 4
            8 3 | 2 9 | 7 1 | 5 4
            8 | 3 | 2 | 9 | 7 | 1 | 5 | 4
Birleştirme:
            3 8 | 2 9 | 1 7 | 4 5
            2 3 8 9 | 1 4 5 7
            1 2 3 4 5 7 8 9
```

Örneğin 3 8 ile 2 9 birleştirilirken önce 2, sonra 3, sonra 8, sonra 9 yazılır; yani bilinen merge işlemi yürütülür. Merge sortun karmaşıklığı best, worst ve average durumların hepsinde $O(n \log n)$'dir ve merge sort kararlı (stable) bir algoritmadır.

## 3. Kararlı (Stable) Sıralama

Hoca, bir sıralama algoritmasının kararlı olmasının ne demek olduğunu sınıfa sordu. **Soru:** Bir sıralamanın stable olduğunu söylediğimizde neyi kastediyoruz? **Cevap (bir öğrenci):** Aynı olan elemanların sırası sıralamadan sonra değişmiyorsa sıralama kararlıdır.

Hoca cevabı açtı: veri setinde bir değerden birden fazla varsa (örneğin üç tane 2), bu elemanların verilen dizide bir sırası vardır: ilk gelen 2, ikinci gelen 2, üçüncü gelen 2. Bu yalnızca bir sayı olmak zorunda değildir; aynı özelliğe sahip ürün bilgileri ya da kişi kayıtları da olabilir. Örneğin kişiler yaşa göre sıralanıyor ve ilk gelen kişi Ali, ikinci Veli, üçüncü Ahmet, hepsinin yaşı aynı olsun. Sıralama sonunda Ali, Veli, Ahmet sırası bozulmuyorsa algoritma kararlıdır.

- Quicksort, pivot seçimine bağlı olarak elemanların verildiği sırayla kalmasını garanti etmez.
- Heapsort da garanti etmez.
- Diğer birçok sıralama algoritması (merge sort gibi) bunu garanti eder ve kararlıdır.

Kararlılığın önemli olduğu uygulamalar vardır; aynı değerlerin sırasının bozulması istenmiyorsa algoritma buna göre seçilmelidir.

## 4. Merge Sortun Karmaşıklığı, Avantajları ve Dezavantajları

### 4.1 $n \log n$ nereden gelir?

$\log n$ çarpanı, diziyi ikiye bölerek özyinelemeli çağrıların durma noktasına inmesinden gelir: 8 eleman varsa üç bölme adımından sonra durulur ($\log_2 8 = 3$). $n$ çarpanı birleştirmeden gelir: iki sıralı dizinin karşılaştırmalı birleştirilmesi doğrusal karmaşıklıktadır. Toplamda $n$ eleman olduğu için bu $O(n)$ olarak yazılır; iki ayrı dizi $n$ ve $m$ elemanlı olsaydı $O(n+m)$ yazılırdı. $n/2$ ve $n/2$ elemanlı iki parça birleştirilirken en kötü durumda $n-1$ karşılaştırma yapılır. Böylece karmaşıklık $n^2$ yerine $n \log n$ olur.

Slayttaki analiz şöyledir (ekrandan, 00:25:00):

- Bölme: listenin ortasını bulmak sabit zaman alır, $O(1)$.
- Alt problemlerin çözümü: eşit büyüklükte iki alt problem, her biri $T(n/2)$; toplam $2T(n/2)$.
- Birleştirme: merge adımı, $O(n)$.

$$T(n) = 2T\left(\frac{n}{2}\right) + O(n)$$

Master teorem bu yinelemenin çözümünü $T(n) = O(n \log n)$ olarak verir. Merge sort girdi ne olursa olsun best, worst ve average durumlarda $O(n \log n)$ çalışır. Genel formülde $n/2$ yerine $n/b$ yazılır ($b$, problemin kaça bölündüğü), başa gelen katsayı kaç alt problemin çözüldüğünü gösterir ve $f(n)$ birleştirmenin maliyetidir; merge sortta ikisi de 2, $f(n) = O(n)$'dir. Aynı sonuç geriye doğru yerine koyma (backward substitution) ile de bulunabilir: önce yineleme bağıntısı kurulur, sonra $n/2$ yerine $n/4$, $n/4$ yerine $n/8$ koyularak genelleştirilir. Hoca bu analizlerin ayrıntısının sonraki yılın algoritma analizi dersinde işleneceğini söyledi.

Hoca ayrıca merge işleminin her eleman için $O(1)$'lik bir iş olduğunu, $n$ eleman olduğu için merge fonksiyonunun $O(n)$ olduğunu vurguladı.

> **Ek bilgi (derste anlatılmadı):** Master teoremin bu durumdaki biçimi $T(n) = aT(n/b) + \Theta(n^d)$ için $a = b^d$ ise $T(n) = \Theta(n^d \log n)$ der. Merge sortta $a = 2$, $b = 2$, $d = 1$ olduğundan $2 = 2^1$ sağlanır ve sonuç $\Theta(n \log n)$ çıkar.

### 4.2 Avantajlar ve dezavantajlar

- Karşılaştırmalı sıralama algoritmaları arasında teorik olarak en iyi zaman karmaşıklığına ($n \log n$) sahiptir; daha iyisi yoktur.
- Paralelleştirilebilir.
- Kararlı bir sonuç üretir.
- Dezavantajı: ek olarak $n$ boyutunda bir alana ihtiyaç duyduğu için bellek karmaşıklığı diğer sıralama algoritmalarından kötüdür. Yer sıkıntısı varsa bu önemli bir dezavantajdır.

Hoca quicksort ile farkı şöyle anlattı: pratikte küçük boyutlu dizilerde quicksort merge sorttan daha hızlı çalışır; veri seti büyüdükçe merge sortun avantajı ortaya çıkar ve genelde quicksorttan iyi performans gösterir (her zaman garanti olmasa da).

**Soru (hocanın sınıfa sorusu):** Veri seti büyüdükçe quicksort neden merge sorta göre yavaşlar; quicksortun performansı neye bağlıdır? **Cevap (bir öğrenci):** Pivot olarak olabildiğince ortanca elemanı seçebilmemize bağlıdır. Hoca bunu onayladı: pivotun dizinin ortanca (median) değeri olması gerekir, ama dizi büyüdükçe ve dizinin hangi sırada verildiği bilinmediğinde bunu yapmak zorlaşır. Seçilen eleman ortancadan uzaklaştıkça (en küçük ya da en büyük elemanlara yaklaştıkça) karmaşıklık worst case olan $O(n^2)$'ye gider.

### 4.3 Paralelleştirme (öğrenci sorusu)

Dersin ilerleyen bölümünde bir öğrenci sordu. **Soru:** Slaytlarda merge sort için "paralel" diye bir şeyden bahsediliyordu; bu bütün böl ve yönet algoritmaları için mi geçerli, yoksa merge sorta özel mi? **Cevap:** Hoca bunu üzerinde durulması gereken bir nokta olarak açıkladı. Bir resim dörde ya da sekize bölünüp her bölgesi üzerinde ayrı işlem yapılabildiği gibi, veri seti de parçalara ayrılıp her parça üzerinde işlem yapılabilir. Merge sortta parçalar çok net tanımlı olduğu için bölme ve birleştirme görevleri farklı iş parçacıklarına (thread) ya da çekirdeklere atanabilir. Her çekirdek belli iki parçanın birleştirilmesinden sorumlu olursa, $n$ birleştirme ve $n$ çekirdek olduğunda birleştirmeler aynı anda yapılabilir. Derste çalışılan $n$ değerleri (8, 16, 32) küçüktür; çok büyük veri setlerinde bu özellik kritik hale gelir.

## 5. Quicksort Tekrarı

### 5.1 Temel mantık

Quicksort böl ve yönet yaklaşımını kullanır. Slayttaki gösterim şöyledir (ekrandan, 00:30:00):

$$\underbrace{A[0] \dots A[s-1]}_{\text{hepsi} \le A[s]} \quad A[s] \quad \underbrace{A[s+1] \dots A[n-1]}_{\text{hepsi} \ge A[s]}$$

- Böl: bir pivot eleman $A[q]$ seçilir; dizi, $A[p..q-1]$ elemanları $A[q]$'dan küçük, $A[q+1..r]$ elemanları $A[q]$'dan büyük ya da eşit olacak şekilde yeniden düzenlenir.
- Çöz (conquer): $A[p..q-1]$ ve $A[q+1..r]$ özyinelemeli quicksort ile sıralanır.
- Birleştir: dizi zaten sıralı olduğu için iş gerekmez.

Hocanın örneği: pivot olarak seçilen ilk eleman 5 olsun ve 5 sıralı dizide 7. sırada olması gereken eleman olsun. İlk tur bittiğinde pivot 7. sıraya yerleşmiş olur. Her parça içinde aynı iş tekrarlanır ve en alt seviyeye inildiğinde bütün elemanlar yerine yerleşmiş, sıralama tamamlanmış olur.

### 5.2 Pivot seçimi

Pivotun ortanca seçilmesi önemlidir: sol ve sağdaki büyük ve küçük elemanlar en az adımda yer değiştirir. İki tarafta eşit sayıda eleman varsa karşılıklı elemanlar değişir ve dizinin yarısı kadar kontrolle yer değiştirmeler tamamlanır.

**Soru (hocanın sınıfa sorusu):** Geçen hafta anlatılan pivot seçme yöntemleri nelerdi? **Cevap (bir öğrenci):** Bütün elemanları gezip ortancayı bulmak yerine median-of-three kullanılıyordu: ilk, son ve ortadaki elemanların ortancası. Hoca bunun kabaca en iyi yaklaşım olduğunu ekledi; bu üç elemandan birinin dizinin ortancasına yakın olması beklenir, ama üçü de dizinin en büyük ya da en küçük elemanları olabilir. En basit yöntem ise dizinin en baştaki ya da en sondaki elemanını pivot olarak almaktır (hoca burada "en küçük, en büyük" dediğini, doğrusunun "baştaki ve sondaki" olduğunu düzeltti).

Pivot seçildikten sonra bir indis soldan, bir indis sağdan taramaya başlar. Soldan gelen indis pivottan büyük ilk elemanda, sağdan gelen indis pivottan küçük ilk elemanda durur; böylece soldaki büyükler sağa, sağdaki küçükler sola atılır.

### 5.3 Örnek: 5 3 1 9 8 2 4 7

Slayttaki örnek (ekrandan, 00:35:00) ilk elemanı pivot alır. Satırlar her adımda dizinin durumunu gösterir:

```text
indis:  0  1  2  3  4  5  6  7
        5  3  1  9  8  2  4  7     i=1 (3), j=7 (7) ile başlanır
        5  3  1  9  8  2  4  7     i 9'da durur (9>5), j 4'te durur (4<5)
        5  3  1  4  8  2  9  7     9 ile 4 yer değiştirdi
        5  3  1  4  8  2  9  7     i 8'de durur, j 2'de durur
        5  3  1  4  2  8  9  7     8 ile 2 yer değiştirdi
        5  3  1  4  2  8  9  7     i ve j birbirini geçti (j=4, i=5)
        2  3  1  4  5  8  9  7     pivot 5, A[j]=2 ile yer değiştirdi
```

Hoca adımları şöyle anlattı: 3, 5'ten büyük değil, devam edilir; 1 de büyük değil; 9 büyük, durulur. Sağdan 7, 5'ten küçük değil; 4 küçük, durulur; 4 ile 9 yer değiştirir. Sonraki turda 8, 5'ten büyük; 2, 5'ten küçük; 2 ile 8 yer değiştirir. Artık $i$ ile $j$ birbirini geçmiştir, yani dizinin tamamı taranmıştır. İşi bitirmeden önce sağdan gelen indisin gösterdiği küçük eleman (2) pivot 5 ile yer değiştirir. 5 olması gereken yere gelir: solundakiler 5'ten küçük, sağındakiler büyüktür. Bu ilk turdur.

İkinci turda iki parça vardır. Sol parça (2 3 1 4) için pivot 2'dir. 3, 2'den büyük mü? Evet. Sağdan 4, 2'den küçük mü? Hayır. 1, 2'den küçük mü? Evet. 1 ile 3 yer değiştirir. İndisler ilerleyip birbirini geçince $j$'nin gösterdiği 1, pivot 2 ile yer değiştirir: 1 2 3 4. Dizi bu noktada sıralı görünse de algoritma bunu bilmediği için bölmeye devam eder: bir tarafta 1, bir tarafta 3 4 kalır. Sağ parça (8 9 7) aynı yöntemle 7 8 9 olur. Tek eleman kalana kadar bu işlem sürer.

Slayttaki özyineleme ağacı (ekrandan, 00:35:00):

```text
l=0, r=7, s=4
├── l=0, r=3, s=1
│   ├── l=0, r=0
│   └── l=2, r=3, s=2
│       ├── l=2, r=1
│       └── l=3, r=3
└── l=5, r=7, s=6
    ├── l=5, r=5
    └── l=7, r=7
```

Bölme noktaları ve ara diziler Hoare bölmesinin python ile gerçeklenmesiyle doğrulandı.

## 6. Quicksort Sözde Kodu ve Hoare Bölmesi

Aradan sonra hoca quicksortun sözde kodunu gösterdi (ekrandan, 00:50:00):

```text
ALGORITHM Quicksort(A[l..r])
// Sorts a subarray by quicksort
// Input: Subarray of array A[0..n-1], defined by its left and right indices l and r
// Output: Subarray A[l..r] sorted in nondecreasing order
if l < r
    s <- Partition(A[l..r])   // s is a split position
    Quicksort(A[l..s-1])
    Quicksort(A[s+1..r])
```

$l < r$ olduğu sürece bölmeler oluşturulmaya devam edilir; bu durma koşuludur. Bölme fonksiyonu pivotu yerine yerleştirip bölme noktasını (split position) döndürür. Sonra bölme noktasının solundaki kısım (bir önceki elemana kadar) ve sağındaki kısım (dizinin son elemanına kadar) yeniden quicksorta gönderilir. Örnekte 5 bulunduktan sonra 5'in solu ve sağı ayrı ayrı sıralanır.

Bölme için birden fazla seçenek vardır. Slaytta Hoare bölmesi yer alır (ekrandan, 00:50:00):

```text
ALGORITHM HoarePartition(A[l..r])
// Partitions a subarray by Hoare's algorithm, using the first element as a pivot
// Input: Subarray of array A[0..n-1], defined by its left and right indices l and r (l < r)
// Output: Partition of A[l..r], with the split position returned as this function's value
p <- A[l]
i <- l; j <- r + 1
repeat
    repeat i <- i + 1 until A[i] >= p
    repeat j <- j - 1 until A[j] <= p
    swap(A[i], A[j])
until i >= j
swap(A[i], A[j])   // undo last swap when i >= j
swap(A[l], A[j])
return j
```

Hocanın anlatımıyla: ilk eleman (left) pivot $p$ olarak alınır; $i$, $l$'den, $j$, $r+1$'den başlatılır. Soldan gelirken bulunan eleman $p$'den büyük mü, sağdan gelirken $p$'den küçük mü diye bakılır; şart sağlanınca iç döngülerden çıkılır ve elemanlar yer değiştirir. $i \ge j$ olunca yer değiştirme biter. Döngüden çıkınca son yer değiştirme ($i \ge j$ durumunda yapılmış olan) geri alınır. Son olarak sağdan gelen $j$ indisindeki küçük eleman ile en baştaki pivot yer değiştirir (örnekte 2 ile 5). Bu iş her turda $l < r$ şartı bozulana kadar sürer.

## 7. Quicksortun Karmaşıklığı

Quicksortun best ve average durumdaki karmaşıklığı küçük bir sabit katsayıyla $O(n \log n)$'dir. Worst case ise $O(n^2)$'dir. Sıralı ya da sıralıya yakın bir dizi verildiğinde, ilk eleman pivot iken: örneğin 1 2 3 4 5 dizisinde soldan gelirken 2'nin 1'den büyük olduğu hemen bulunur, ama sağdan gelirken 5, 4, 3 sırayla kontrol edilir ve hiçbiri 1'den küçük değildir; bütün dizi gezilir. Bu her turda tekrarlanır: $n-1$ özyinelemeli çağrı ve her birinde doğrusal iş yapıldığı için karmaşıklık $O(n^2)$ olur. Quicksort sıralı ya da sıralıya yakın dizilerde oldukça kötü performans gösterir ve pivot iyi seçilemediğinde merge sorta göre dezavantajlıdır. Hoca bu analizin sonraki yıl daha ayrıntılı işleneceğini söyledi.

> **Hocanın vurgusu:** Hoca slayttaki quicksort karmaşıklık kısmını önemli diye not aldırdı ve quicksortun kararlı olmadığını bir kez daha hatırlattı.

> **Ek bilgi (derste anlatılmadı):** Worst case'teki toplam karşılaştırma sayısı kabaca $(n+1) + n + \dots + 3 = \frac{(n+1)(n+2)}{2} - 3$ biçimindedir ve bu $\Theta(n^2)$'dir. En iyi durumda bölme her seferinde ortadan olduğu için $T(n) = 2T(n/2) + n$ yinelemesi oluşur, bu da merge sorttaki gibi $\Theta(n \log n)$ verir.

## 8. Karşılaştırmalı Sıralamalarda Best Case

Şimdiye kadar görülen algoritmalar karşılaştırmalı (comparison) sıralama algoritmalarıdır. Bunların en kötü durumdaki sınırı $n \log n$'dir; $n \log n$'den hızlı karşılaştırma yaparak sıralayan bir algoritma yoktur. Worst case'te bu karmaşıklığa sahip olanlar heapsort ve merge sorttur; quicksort worst case'te bu karmaşıklığa sahip değildir.

**Soru (hocanın sınıfa sorusu):** Heapsort, quicksort ve merge sort best case'te $n \log n$'dir. Best case'te daha iyi bir karşılaştırmalı sıralama algoritması var mı? Bir öğrenci önce olmadığını düşündü. Hoca dersin başında görülen algoritmaları hatırlattı: sıralı bir dizi verildiğinde bubble sortun best case'i $O(n)$'dir, insertion sortun da $O(n)$'dir. Bu algoritmalar sıralı ya da sıralıya yakın verilerde, ilk turun sonunda dizi sıralıysa (ya da ikinci turda sıralı hale geldiyse) $n$ adımda işi bitirir ve quicksort, heapsort, merge sorttan daha kısa sürede çalışır.

Buradan çıkan sonuç: verinin hangi sırada olduğu ve dizinin büyüklüğü hakkında bilgi varsa algoritma buna göre seçilir. Küçük dizilerde quicksort, büyük dizilerde yer sıkıntısı yoksa merge sort uygun olabilir. Hiçbiri "en iyisi budur" denebilecek algoritma değildir; hepsinin eksikleri vardır:

- Merge sort: daha fazla yer kullanır.
- Heapsort: kararlı değildir.
- Quicksort: worst case'i kötüdür.
- Insertion sort: küçük boyutlu diziler için iyi bir alternatiftir.
- Bubble sort: best case'e yakın değilseniz kullanmak akıllıca değildir; çok fazla yer değiştirme ve bellek erişimi yapar.

## 9. Karşılaştırmasız Sıralama: Counting Sort

### 9.1 Fikir

Hoca, iki sayıyı birbiriyle karşılaştırmadan bir veri setinin sıralanıp sıralanamayacağını sordu ve counting sort ile radix sortu tanıttı. Counting sort, başka bir adıyla integer sorting, diziyi elemanlarını karşılaştırmadan sıralar. Bunun bazı kısıtları ve dezavantajları vardır. Mantığı, her elemanın dizide kaç kez geçtiğini kullanmak ve buradan her elemandan küçük kaç eleman olduğunu hesaplamaktır.

### 9.2 Örnek: 4 2 2 8 3 3 1

Slayttaki adımlar (ekrandan, 01:05:00):

1. Dizinin en büyük elemanı bulunur: 8. Bunun karmaşıklığı $O(n)$'dir.
2. En büyük eleman büyüklüğünde, elemanları sıfır olan bir sayaç dizisi (count array) açılır: indisler 0..8. Bunun karmaşıklığı $O(\max)$'tır.
3. Dizideki her eleman için sayaç dizisinde o elemanın gözü bir artırılır. Burada karşılaştırma yoktur; eleman değeri doğrudan indis olarak kullanılır. 4 gelir, 4'ün gözü 1 olur; 2 gelir, 2'nin gözü 1 olur; bir daha 2 gelir, 2'nin gözü 2 olur; sonra 8, 3, 3, 1 aynı şekilde işlenir.
4. Sayaç dizisinin kümülatif toplamı alınır.

```text
indis:              0  1  2  3  4  5  6  7  8
sayım:              0  1  2  2  1  0  0  0  1
kümülatif toplam:   0  1  3  5  6  6  6  6  7
```

**Soru (hocanın sınıfa sorusu):** Son adımda ne yapılmış olabilir? Bir öğrenci önce tekrar sayılarının yeni bir dizide tutulabileceğini söyledi; hoca aynı dizi üzerinde çalışıldığını belirtti. Başka bir öğrenci kümülatif toplam alındığını söyledi; hoca onayladı. Bir öğrenci de bunun başlangıç indislerini mi belirlediğini sordu; hoca bunun tam da amaç olduğunu söyledi: kümülatif toplam, her değerden küçük ya da eşit kaç eleman olduğunu gösterir. Örneğin 3'ten küçük 3 eleman vardır (bir tane 1, iki tane 2); 4'ten küçük 5 eleman, 8'den küçük 6 eleman vardır.

Bir öğrenci sayım dizisinin kümülatif toplamdan önce tamamlanması gerekip gerekmediğini sordu. **Cevap:** Evet; önce her elemanın kaç kez geçtiği hesaplanır, sonra kümülatif toplam alınır. Örnekte aynı değerden birden fazla eleman bulunması, algoritmanın tekrarlı değerleri de sıralayabildiğini göstermek içindir.

5. Yerleştirme: her eleman için sayaç dizisindeki değer bir azaltılır ve eleman çıktı dizisinde o indise yazılır (ekrandan, 01:10:00).

Hocanın izlediği sıra (giriş dizisinin başından):

```text
eleman  sayaç[eleman]  azaltılmış  çıktı indisi
4       6              5           5
2       3              2           2
2       2              1           1
8       7              6           6
3       5              4           4
3       4              3           3
1       1              0           0
çıktı:  1 2 2 3 3 4 8
```

Slayttaki kutuda da 4 için $6-1=5$ hesaplanıp 4'ün 5 numaralı göze yazıldığı gösterilir (ekrandan, 01:10:00). Sonuç python ile doğrulandı.

> **Ders sonrası not:** Derste yerleştirme giriş dizisinin başından başlanarak yapıldı. Bu durumda sonuç sıralı olur ama eşit elemanların göreli sırası tersine döner (örnekte ilk 2, 2 numaralı göze; ikinci 2, 1 numaralı göze yazıldı). Counting sortun kararlı olması için yerleştirme döngüsü büyük olasılıkla dizinin sonundan başına doğru yürütülmelidir.

### 9.3 Karmaşıklık

Hoca adımların karmaşıklığını sınıfla birlikte çıkardı:

- En büyük elemanı bulmak: $O(n)$.
- Sayaç dizisini açıp sıfırlamak: $O(\max)$. Bir öğrenci önce $n$ dedi; hoca dizinin $n$ değil en büyük eleman boyutunda açıldığını düzeltti: en büyük eleman 58 olsaydı 58'lik bir dizi açılacaktı.
- Her elemanın kaç kez geçtiğini saymak: $O(n)$.
- Kümülatif toplam: bir öğrenci $O(n)$ dedi; hoca bunun $O(\max)$ olduğunu, çok önemli bir ayrıntı olduğunu söyledi.
- Elemanları yerleştirmek: $O(n)$.

Slayttaki tablo dört ana döngüyü verir (ekrandan, 01:15:00; en büyük değerin bulunması fonksiyon dışında yapılabilir):

| döngü | süre |
|---|---|
| 1. | $O(\max)$ |
| 2. | $O(\text{size})$ |
| 3. | $O(\max)$ |
| 4. | $O(\text{size})$ |

Genel karmaşıklık $O(\max) + O(\text{size}) + O(\max) + O(\text{size}) = O(\max + \text{size})$'dır. $n$ = size ve $k$ = max yazılırsa worst, best ve average case'in hepsi $O(n+k)$ olur. Döngüler iç içe olmadığı için karmaşıklıklar toplanır.

> **Hocanın vurgusu:** Counting sortun en büyük dezavantajı, bellek karmaşıklığının elemanların değerine bağlı olmasıdır. Elemanların çoğu çok küçük, biri çok büyükse (örneğin 8 yerine 800) 800'lük bir dizi açmak gerekir. $k$ milyon mertebesine çıkarsa hem zaman hem bellek karmaşıklığı artar.

$k$ sabit kabul edilirse counting sort $O(n)$ karmaşıklıkta sıralama yapar. Yani karşılaştırma yapmadan, bellek kullanarak, uygun girdiler için sıralama $n \log n$ yerine $O(n)$ mertebesine indirilebilir. Bellek karmaşıklığı $O(\max)$, başka bir deyişle $O(k)$'dır.

## 10. Radix Sort

Radix sort, counting sortun mantığını kullanır. Örnek dizi: 121, 432, 564, 23, 1, 45, 788.

**Soru (hocanın sınıfa sorusu):** Burada counting sort yaklaşımı nasıl kullanılıyor? **Cevap (bir öğrenci):** Sayılar rakam rakam, basamak basamak counting sort gibi sıralanıyor. Hoca onayladı: büyük sayılar için 788'lik bir sayaç dizisi açmak yerine sıralama basamak bazında yapılır; önce birler, sonra onlar, sonra yüzler basamağına göre sıralanır.

Ara sonuçlar (her geçiş kararlı sıralama; python ile doğrulandı):

```text
başlangıç:            121 432 564  23   1  45 788
birler basamağına göre: 121   1 432  23 564  45 788
onlar basamağına göre:    1 121  23 432  45 564 788
yüzler basamağına göre:   1  23  45 121 432 564 788
```

Karmaşıklık $O(d(n+k))$'dır (ekrandan, 01:20:00). **Soru (hocanın sınıfa sorusu):** $d$ neye karşılık gelir? **Cevap (bir öğrenci):** Basamak sayısına. Basamak sayısı küçükse bu sorun değildir ve oldukça avantajlıdır. $k$ çalışılan sayı tabanını gösterir: onluk düzende rakamlar 0 ile 9 arasında olduğu için $k$ küçüktür. Slayta göre çok basamaklı sayılar ya da 32 bit, 64 bit sayılar için radix sort doğrusal zamanda çalışabilir ama ara sıralamalar büyük yer kaplar; bu radix sortu bellek açısından verimsiz yapar ve yazılım kütüphanelerinde kullanılmamasının sebebi budur (ekrandan, 01:20:00). Radix sort yalnız 10 tabanı için değil, 2 ya da 8 tabanındaki sayılar için de uygulanabilir.

Radix sortun bir başka iyi tarafı kararlı olmasıdır: aynı rakamlara sahip elemanlar geldikleri sırayla işlendiği için sıraları bozulmaz.

Bir öğrenci en anlamlı basamaktan (MSD) ve en anlamsız basamaktan (LSD) başlayan radix sort arasında fark olup olmadığını sordu. **Cevap:** Fark vardır, ama hoca bu ayrıntının dersin bu yılki kapsamı dışında kaldığını ve sonraki yılın algoritma analizi dersinde işleneceğini söyledi.

## 11. Sıralama Algoritmalarının Genel Karşılaştırması

Sıralama algoritmaları iki gruba ayrılır: karşılaştırmalı sıralamalar ve tamsayı (integer) ya da counting sıralamaları. Karşılaştırmalı sıralamalar için alt sınır $n \log n$'dir; tamsayı sıralamaları için $n \log n$ alt sınır değildir, daha düşük karmaşıklıklara inilebilir.

Slayttaki tablo (ekrandan, 01:25:00):

| Algoritma | Best | Worst | Average | Bellek | Kararlı mı? |
|---|---|---|---|---|---|
| Merge sort | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Evet |
| Insertion sort | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Evet |
| Bubble sort | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Evet |
| Quicksort | $O(n \log n)$ | $O(n^2)$ | $O(n \log n)$ | best $\log n$, avg $n$ | Genelde hayır |
| Heapsort | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(1)$ | Hayır |
| Counting sort | $O(k+n)$ | $O(k+n)$ | $O(k+n)$ | $O(k+n)$ | Evet |

Hocanın tabloya eklediği açıklamalar:

- Insertion sortun best case'inin $O(n)$ olması önemli bir ayrıntıdır; yerinde sıralar, ek bellek gerektirmez.
- Bubble sortun best case'i $O(n)$ yalnız iyileştirilmiş sürüm için geçerlidir, yani her turda yer değiştirme olup olmadığı kontrol ediliyorsa. Standart sürümün best case'i $O(n)$ değildir. Çok fazla yer değiştirme yaptığı için diğer $O(n^2)$ algoritmalardan daha dezavantajlıdır.
- Quicksortun bellek karmaşıklığı $\log n$ ile $n$ arasındadır; merge sorttan avantajlı ama diğerleri gibi $O(1)$ değildir. Kararlılığı garanti etmez.
- Heapsort merge sort gibi her durumda $n \log n$'dir, artı olarak bellek karmaşıklığı $O(1)$'dir. Tek dezavantajı kararlı olmamasıdır.
- Counting sort kararlıdır; dezavantajı, dizide küçük elemanların yanında çok büyük bir eleman varsa çok büyük yer ayırmayı gerektirmesidir.

> **Hocanın vurgusu:** İyileştirilmiş bubble sortun best case'i $O(n)$'dir; bu ayrım önemlidir.

## 12. Quicksort ile Merge Sortun Karşılaştırılması

İkinci aradan sonra hoca iki algoritmayı karşılaştıran bir tabloyu tablete yazdı. Tablonun ilk satırları anlatımdan, kalanları ekrandan alındı (ekrandan, 01:55:00):

| Ölçüt | Quicksort | Merge sort |
|---|---|---|
| Bölme (partition) | Parçalar eşit değil, boyutları değişken; bölme için algoritmik bir yaklaşım gerekir | Parçalar eşit; ikiye bölmek yeterli |
| Worst case | $O(n^2)$ | $O(n \log n)$ |
| Hız | Küçük veri setlerinde genelde daha hızlı | Tutarlı bir performans |
| Ek bellek ihtiyacı | Az (yerinde, in-place) | Çok (yerinde değil) |
| Verimlilik | Büyük dizilerde verimsiz | Daha verimli |
| Sıralama yöntemi | İç (internal) | Dış (external) |
| Kararlılık | Kararlı değil | Kararlı |
| Tercih edildiği yapı | Diziler | Bağlı listeler |
| Referans yerelliği | İyi | Zayıf |

<!-- BELİRSİZ: Tablonun ilk sayfası (bölme, worst case, hız satırları) karelerde görünmedi; bu üç satır hocanın anlatımından kuruldu. -->

Hoca iç (internal) sıralamayı ek bir alan kullanmayan, dış (external) sıralamayı kendisine ayrılan yerin dışında alan kullanan yöntem olarak açıkladı.

### 12.1 Referans yerelliği (locality of reference)

**Soru (hocanın sınıfa sorusu):** Referans yerelliği ne demektir? Sınıftan cevap gelmeyince hoca CPU'daki önbellek (cache) mekanizmasını ipucu olarak verdi ve açıkladı. İşlemciler işlem yaparken kendi üzerlerindeki register birimlerini kullanır. Belleğe erişim en maliyetli işlem olduğu için, önbellek kapasitesi izin verdiği sürece bilgi bellekten CPU üzerindeki L1, L2, L3 önbellek bölgelerine alınır. İşlem oraya sığan bilgi üzerinde yapılabiliyorsa bellek erişimi atlandığı için çok hızlanır; sonuç elde edilince belleğe yazılır.

Merge sortun büyük verilerle çalışırken en önemli eksikliği, bilginin önbelleğe sığmaması ve ek alan ihtiyacı yüzünden bellekte yeniden yer açılıp belleğe erişilmesinin gerekmesidir. Quicksort yerinde çalıştığı için belli veri ve önbellek boyutlarında referans yerelliği açısından daha avantajlıdır. Hoca bu yüzden, veri setinin dağılımı worst case'e yakın değilse quicksortun veri seti büyüdükçe de iyi performans gösterme ihtimalinin arttığını ekledi.

### 12.2 Hangi boyutta hangisi daha iyi? (öğrenci sorusu)

**Soru:** Küçük ve büyük veri setinin sınırını test edebilir miyiz; örneğin bin eleman için quicksort mu, merge sort mu daha mantıklı? **Cevap:** Farklı kaynaklarda farklı ifadeler vardır, çünkü koşullar aynı şartlarda konuşulmaz. Ortalama durumda ikisi de $n \log n$'dir ama başlarındaki sabitin quicksortta daha düşük olduğunu söyleyen yorumlar vardır. Ayrıca tek bir quicksort yoktur: pivot seçimi ve bölme farklı yöntemlerle yapılabilir; merge sortun da optimize sürümleri vardır (örneğin ikiden fazla parçaya bölüp paralelleştiren multi-way merge sort). Test etmek için iki kod alınır, başına ve sonuna zaman ölçümü konur, $n$ değeri 10'un katlarıyla (10, 100, 1000, 10 bin, 100 bin, 1 milyon) değiştirilir. Aynı veri grupları korunarak, farklı veriler üretilip deney örneğin 100 kez tekrarlanır ve sonuçlar grafiğe dökülür. Bu, hangi sınırdan sonra hangi algoritmanın daha iyi olduğunu gösterir; fark yüz binler ve milyonlar mertebesinde belirginleşir.

## Örnek Sorular

Aşağıdaki sorular, bir önceki hafta yapılan quizin sorularıdır; hoca soruları ekranda gösterip sınıfla birlikte çözdü.

### Soru 1 (ekrandan, 02:05:00)

Verilen min-heap ağacına 8 değeri eklenmek isteniyor. Ağacın min-heap özelliğini koruması için hangi sayılar ile karşılaştırma yapılır?

```text
seviye 0:                 1
seviye 1:         9               2
seviye 2:     13      10      5       3
seviye 3:   15  14  11  21  7   6   4   17
dizi gösterimi: 1 9 2 13 10 5 3 15 14 11 21 7 6 4 17
```

**Çözüm (derste):** Yeni eleman ağacın son konumuna, yani 15'in sol çocuğu olarak eklenir. Sonra ebeveyniyle karşılaştırılarak yukarı taşınır: 8 < 15, yer değiştirir; 8 < 13, yer değiştirir; 8 < 9, yer değiştirir; 8 > 1, yer değiştirmez ama karşılaştırma yapılır. Cevap: **15, 13, 9, 1** (ekrandaki doğru cevap da budur; python ile doğrulandı).

### Soru 2 (ekrandan, 02:10:00)

Aynı min-heap ağacındaki en küçük eleman silinmek isteniyor. Ağacın min-heap özelliğini koruması için hangi sayılar karşılaştırma işlemine dahil olur?

**Çözüm (derste):** Bir öğrenci en üstteki en küçük elemanın son elemanla yer değiştirdiğini anlattı: son eleman 17 köke çıkar. Sonra 17, çocukları 9 ve 2 ile karşılaştırılır; en küçük olan 2 yukarı çıkar, 17 onun yerine iner. 17 bu kez 5 ve 3 ile karşılaştırılır; 3 yukarı çıkar. Son olarak 17, 4 ile karşılaştırılır ve 4 yukarı çıkar. Silinen 1 artık dizinin sınırı dışında kaldığı için karşılaştırılmaz. Cevap: **17, 9, 2, 5, 3, 4** (ekrandan; python ile doğrulandı). Hoca, iki sorudaki ağaç aynı olduğu için soruların aynı sanıldığını, oysa birinde ekleme, diğerinde silme sorulduğunu vurguladı.

### Soru 3 (ekrandan, 02:10:00)

Kruskal'ın minimum spanning tree algoritmasında kenarların ağırlıklarına göre azalan yerine artan sırada işlenmesinin sebebini açıklayan en uygun cevap hangisidir?

- A: En kötü durum karmaşıklığını azaltmak
- B: Doğruluğu garanti etmek
- C: Daha az bellek alanı kullanmak
- D: Kodlama basitliği
- E: Hiçbiri

**Çözüm (derste):** Cevap **B**. Bir öğrenci, ters sırayla işlenirse maksimum yayılan ağacın bulunacağını söyledi. Hoca Kruskal'ın açgözlü (greedy) bir algoritma olduğunu hatırlattı: her adımda o anki seçenekler içinden en iyisini seçer. En küçük kenardan başlandığında, o kenar iki bileşeni bağlamak için mutlaka kullanılacağından doğruluk garanti edilir.

### Soru 4 (ekrandan, 02:10:00)

Kenar ağırlıkları pozitif ve ayrı tamsayılardan oluşan (eşit değerli kenar ağırlıkları bulunmayan), kendisine döngü içeren düğümü olmayan ve paralel kenar içermeyen bir G grafı veriliyor. Kruskal algoritması ile minimum spanning tree (MST) için aşağıdaki ifadelerden doğru olanları yazınız.

1. G'nin herhangi bir MST'si en küçük ağırlıklı kenarı mutlaka içerir.
2. G'nin herhangi bir MST'si en büyük ağırlıklı kenarı hiçbir zaman içermez.
3. G'nin her zaman tek bir MST'si vardır.
4. G'nin herhangi bir V düğümünün bağlı olduğu kenar ağırlıkları 10 artırılırsa, G'nin herhangi bir MST'si güncellenen grafın da MST'sidir.
5. G'deki tüm kenar ağırlıkları 10 artırılırsa, G'nin herhangi bir MST'si güncellenen grafın da MST'sidir.

**Çözüm (derste):**

- 1 doğrudur: algoritma hep en küçüklerden ilerler, en küçük ağırlıklı kenar mutlaka alınır.
- 2 yanlıştır: en büyük kenarın hiçbir zaman alınmayacağı garanti edilemez; graf yapısı gereği o bağlantıyı kullanmak zorunlu olabilir.
- 3 doğrudur: bir öğrenci eşit ağırlıklı başka MST'ler olabileceğini söyledi, ama soruda eşit değerli kenar ağırlıkları bulunmadığı belirtildiği için MST tektir.
- 4 yanlıştır: V düğümünün kenarları minimum kenarlarsa, 10 artırıldıklarında başka kenarlardan büyük hale gelebilir ve MST değişebilir.
- 5 doğrudur: bütün kenarlara aynı değer eklendiği için kenarların sırası değişmez.

Cevap: **1, 3, 5**.

> **Ek bilgi (derste anlatılmadı):** 2. ifadeye karşı örnek olarak, en büyük ağırlıklı kenarın bir köprü olduğu (grafı iki parçaya bağlayan tek kenar olduğu) bir graf düşünülebilir; bu kenar her yayılan ağaçta, dolayısıyla MST'de de bulunmak zorundadır.

### Soru 5 (ekrandan, 02:25:00)

Prim algoritmasının karmaşıklığını iyileştirmek ($O(E + V \log V)$) için aşağıdakilerden hangisinin kullanılması en uygundur?

- A: Yığın
- B: İkili ağaç
- C: Öncelikli kuyruk
- D: Kuyruk (FIFO)
- E: Hepsi kullanılabilir

**Çözüm (derste):** Cevap **C, öncelikli kuyruk**. Her turda diğer gruba en kısa bağlantıyı sağlayan kenar, yani minimum seçilmek istenir; yeni bir düğüm eklendiğinde öncelikler güncellenir ve bu sıranın korunması gerekir. Hoca, Prim algoritmasının önce $V^2$ karmaşıklıklı bir çözümle anlatıldığını, sonra öncelikli kuyrukla karmaşıklığın iyileştirildiğini hatırlattı.

### Soru 6 (ekrandan, 02:15:00)

Aşağıda verilen düğümler birleştirildiğinde graf üzerinde kaç adet bağlı bileşen oluşur?

```text
1-2   3-4   5-6   7-8   7-9   2-8   0-5   1-9
```

**Çözüm (derste):** 1 ile 2 birleşir; 2-8 ile 8 bu gruba girer; 1-9 ile 9 girer; 7-8 ve 7-9 ile 7 de aynı gruba girer: {1, 2, 7, 8, 9}. 3-4 ayrı bir gruptur: {3, 4}. 0-5 ve 5-6 üçüncü grubu oluşturur: {0, 5, 6}. Cevap: **3** (ekrandan; union-find ile python'da doğrulandı).

### Soru 7 (ekrandan, 02:15:00)

Aşağıda verilen Huffman kodunda S sembolünün kod karşılığı ne olabilir?

| Sembol | Kod |
|---|---|
| A | 00 |
| B | 01100 |
| E | 10 |
| P | 0111 |
| R | 01101 |
| S | ? |
| T | 11 |

**Çözüm (derste):** Bir öğrenci ağacı çizerek çözdüğünü anlattı: ikili dallanmaların hepsi dolu, yalnız 01 düğümünün altında bir çocuk boş kalıyor; S oraya yerleşir. Cevap: **010** (ekrandan). Hoca, ağacı çizip yalnız bu olasılığın kaldığını görmenin beklendiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Kod ağacında 0 → {00 = A, 01 → {010 = ?, 011 → {0110 → {01100 = B, 01101 = R}, 0111 = P}}}, 1 → {10 = E, 11 = T} dallanması vardır. Huffman ağacı tam ikili ağaç olduğu için boş kalan tek yaprak 010'dur ve bu kod diğer hiçbir kodun öneki değildir.

### Soru 8 (ekrandan, 02:20:00)

$N$ elemanlı bir dizideki en küçük elemanı silmenin en kötü durum işlem karmaşıklıklarını yazınız. (Örnek cevap biçimi: N lgN lgN N N)

1. Küçükten büyüğe sıralı dizi
2. Sırasız dizi
3. Küçükten büyüğe sıralı tek bağlı liste (single linked list)
4. Sırasız tek bağlı liste
5. Binary min-heap

**Çözüm (derste):**

- 1: Bir öğrenci en küçük eleman başta olduğu için $O(1)$ dedi; başka bir öğrenci diziyi kaydırmak gerektiği için $O(N)$ dedi. Hoca $O(N)$'i onayladı: silmek için elemanların üzerine yazarak sona doğru kaydırmak gerekir. Tek istisna, son elemanı silinecek elemanla değiştirip dizi boyutunu azaltmaktır, ama bu dizinin boyutuna müdahale olduğu için ek bir iştir.
- 2: $O(N)$; eleman sonda olabilir, başta olsa da kaydırma gerekir.
- 3: $O(1)$; en küçük eleman ilk düğümdür, bağlantı koparılınca silinmiş olur.
- 4: $O(N)$; en küçük elemanın yeri bilinmediği için liste dolaşılır ($O(N)$), silme ise $O(1)$'dir.
- 5: $O(\log N)$; heapify maliyeti.

Cevap: **N, N, 1, N, lg N** (ekrandan).

> **Hocanın vurgusu:** Küçükten büyüğe sıralı dizide en küçük elemanı silmek, en çok hata yapılan maddeydi: eleman hemen bulunsa da kaydırma yüzünden karmaşıklık $O(N)$'dir. 3. ve 4. maddeler arasındaki fark da önemlidir: birinde eleman ilk düğümde bulunur, diğerinde en kötü durumda listenin sonundadır.

### Soru 9 (ekrandan, 02:20:00)

Aşağıda verilen graf için işaretli olan s düğümünden başlanarak Prim algoritması ile minimum spanning tree elde ediliyor. MST'de bulunan kenarların ağırlık değerlerini MST'ye eklenme sırasıyla yazınız.

Graf iki sıra halinde sekiz düğümden oluşur (üst sıra soldan sağa a, b, c, s; alt sıra d, e, f, g; harfler not için verilmiştir):

| Kenar | Ağırlık |
|---|---|
| a-b | 10 |
| b-c | 20 |
| c-s | 70 |
| d-e | 110 |
| e-f | 90 |
| f-g | 120 |
| a-d | 100 |
| b-e | 50 |
| c-f | 80 |
| s-g | 130 |
| a-e | 40 |
| e-c | 30 |
| f-s | 60 |

**Çözüm (derste):** s'den başlanır; en küçük bağlantı 60'tır (s-f). Sonra s ve f'den çıkan seçenekler içinde en küçüğü 70'tir (s-c). Elde üç düğüm varken en iyi seçenek 20'dir (c-b), sonra 10 (b-a). e düğümüne 40 üzerinden değil, 30 üzerinden (c-e) gidilir. d düğümüne 110 ve 100 üzerinden gidilebilir; 100 (a-d) seçilir. En sonda g için 120 ve 130 kalır; 120 (f-g) seçilir. Cevap: **60, 70, 20, 10, 30, 100, 120** (ekrandan; python ile doğrulandı).

### Soru 10 (ekrandan, 02:20:00)

Aşağıdaki problemlerden hangisinin/hangilerinin böl ve yönet (divide and conquer) yaklaşımı ile çözülmesi uygundur?

1. Yığına yeni bir eleman ekleme
2. Kuyruğa (FIFO) yeni bir eleman ekleme
3. Verilen bir $N$ sayısına kadar olan Fibonacci sayılarını elde etme
4. Bir diziyi küçükten büyüğe sıralama

**Çözüm (derste sözlü, 02:18:26):** Yalnız **4** uygundur.

- Yığına ve kuyruğa ekleme: eklenecek yer bellidir, böl ve yönet kullanmak mantıklı değildir.
- Fibonacci: en çok hata bu şıkta yapıldı. Fibonacci sayılarında önceki iki sayının sonucu bir sonrakine taşınır; verilen veri ikiye ayrılıp alt parçalar çözülmez. Bu yaklaşımın adı dinamik programlamadır. Böl ve yönet için elde belli bir grup veri olmalı ve onun üzerinde bölünerek ilerlenmelidir. Ayrıca Fibonacci'yi özyinelemeli yazmak bazı hesapları tekrar tekrar yaptığı için dinamik programlamaya göre çok verimsizdir.
- Sıralama: merge sort ve quicksortta ayrıntılı görüldüğü gibi böl ve yönete uygundur.

<!-- BELİRSİZ: Bu sorunun ekrandaki "Doğru Cevap" satırı ve varsa 5. şıkkı karelerde görünmedi; cevap hocanın sözlü anlatımından alındı. -->

## Dersin Toparlaması

Bu derste böl ve yönet yaklaşımı ve sıralama konusu kapatıldı. Böl ve yönetin üç adımı (böl, çöz, birleştir) ve yalnız gerçek bir kazanç sağladığında kullanılması gerektiği vurgulandı. Merge sort, her durumda $O(n \log n)$ karmaşıklığı, $T(n) = 2T(n/2) + O(n)$ yinelemesi, kararlılığı, paralelleştirilebilirliği ve $O(n)$ ek bellek ihtiyacıyla; quicksort, Hoare bölmesi, pivot seçimi, $O(n^2)$ worst case'i ve yerinde çalışmasının getirdiği referans yerelliği avantajıyla yeniden ele alındı. Karşılaştırmalı sıralamaların $n \log n$ alt sınırının, counting sort ve radix sort gibi karşılaştırmasız tamsayı sıralamalarında geçerli olmadığı gösterildi; bu algoritmalar bellek pahasına $O(n+k)$ ve $O(d(n+k))$ karmaşıklığa ulaşır. Algoritmalar best, worst, average, bellek ve kararlılık açısından tablo halinde karşılaştırıldı.

Dersin son bölümünde önceki quizin heap, minimum yayılan ağaç (Kruskal, Prim), bağlı bileşen, Huffman kodu, silme karmaşıklığı ve böl ve yönet soruları çözüldü. Fibonacci sorusu üzerinden, önceki alt problemlerin sonuçlarını saklayarak ilerleyen dinamik programlama yaklaşımına (sonraki yılın konusu) değinildi. Bir sonraki derste dizgi arama (string arama, pattern matching) algoritmalarının işleneceği ve brute force yaklaşımından daha düşük karmaşıklıklı alternatiflerin tartışılacağı söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
