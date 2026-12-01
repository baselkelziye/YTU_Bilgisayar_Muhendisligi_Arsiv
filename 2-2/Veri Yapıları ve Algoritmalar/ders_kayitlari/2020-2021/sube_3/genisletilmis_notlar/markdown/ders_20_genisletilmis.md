# Ders 20 Genişletilmiş Notu: Özyineleme, Böl ve Yönet, Merge Sort, Quicksort ve Prim–Kruskal Karşılaştırması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- Kayıt iki parçalıdır ve parçalar ters sırada birleşmiştir: dersin başı kaydın ikinci yarısındadır (01:46 sonrası), devamı ilk yarıdadır (00:04 sonrası). Not dersin gerçek akış sırasıyla yazılmıştır; saat damgaları kayıttaki zamanlardır. -->

## İçindekiler

- 1. Özyinelemeli Düşünme
- 2. Faktöryel Fonksiyonu
- 3. Özyinelemeli Palindrom Denetimi
- 4. Böl ve Yönet Problemleri
- 5. Merge Sort: Kavramsal Tasarım
- 6. Merge Sort ve Merge Sözde Kodu
- 7. Merge Sortun Alan Karmaşıklığı
- 8. Prim ve Kruskal Algoritmalarının Karşılaştırılması
- 9. Öncelik Kuyruğu ile Prim Algoritması
- 10. Quicksort
- 11. Pivot Seçimi ve En Kötü Durum
- 12. Merge Sort Tekrarı ve Quicksort ile Farkları
- Örnek Sorular

## 1. Özyinelemeli Düşünme

Ders, özyinelemeli düşünme (recursive thinking, Türkçesiyle "özyinelemeli düşünme") ile başladı (ekrandan, 01:55:00). Hoca önce özyinelemenin neden tercih edildiğini sordu. Bir öğrencinin cevabıyla en büyük avantaj belirlendi: özyineleme kodu belirgin biçimde kısaltır. Daha az kod yazmak karmaşık ayrıntılardan kurtarır ve problemi basit bir biçimde çözmeyi sağlar.

Bunun karşılığında bir bedel vardır: **function call overhead**, yani fonksiyonun kendini her çağırışında oluşan ek yük. Hoca bu yüzden özyinelemeli fonksiyonların, zaman karmaşıklığı yüksek işlerde pek tercih edilmemesi gerektiğini söyledi.

Özyinelemeli bir fonksiyon yazarken karar verilmesi gereken iki önemli nokta vardır:

- **Self-function call (kendini çağırma):** Fonksiyon mutlaka kendi içinde kendisini çağırmalıdır.
- **Base point (durma noktası, taban durum):** Fonksiyon kendini çağırırken bir yerde durmalıdır.

> **Hocanın vurgusu:** Birçok öğrenci kodunda "özyinelemeli" diye yazılan fonksiyon kendini çağırmıyor. Kendini çağırmayan bir fonksiyonun özyinelemeli olma ihtimali yoktur.

Durma noktası yazılmazsa ne olur sorusuna bir öğrenci "segmentation fault" cevabını verdi. Hoca bunun doğru olduğunu, ama asıl nedenin yığıtın (stack) aşırı şişmesi olduğunu belirtti. Bu durumun adı **stack overflow**'dur. Bu yüzden bir fonksiyonun kendini kontrolsüz biçimde çok sayıda çağırması istenen bir durum değildir.

Hoca, problemlerin temelde iki şekilde ele alınabileceğini hatırlattı:

- **İteratif:** döngülerle (loop) çözülür.
- **Özyinelemeli:** fonksiyonun kendini çağırmasıyla (self-function call) çözülür.

En sık kullanılan örnek faktöryel hesabıdır.

## 2. Faktöryel Fonksiyonu

Faktöryel fonksiyonu birlikte yazıldı. Fonksiyon bir tamsayı alır ve bir değer döndürür. Önce taban durum yazılır: `n` 1 olduğunda `n` döndürülür. `else` kısmı için bir öğrenci "fact(n-1) çarpı n" dedi. Hoca burada önemli bir eksik olduğunu sordu; cevap `return` anahtar sözcüğüydü. Tahtadaki ilk sürüm şöyledir (ekrandan, 01:55:00):

```c
int fact(int n) {
    if (n == 1)
        return n;
    else
        return n * fact(n - 1);
}
```

`return` yazılmasaydı en alttaki çağrı ve ara çağrılar bir değer döndürmeyeceği için sonucu alma şansı olmazdı. Çağrılar şöyle ilerler: `fact(5)` → `fact(4)` → `fact(3)` → `fact(2)` → `fact(1)`. Her turda gönderilen değer bir azalır. `fact(1)` çağrıldığında taban duruma girilir ve 1 döner. Sonra değerler yukarı doğru çarpılır: `fact(2)` = 2 · 1 = 2, `fact(3)` = 3 · 2 = 6, `fact(4)` = 4 · 6 = 24 ve sonunda `fact(5)` = 5 · 24 = 120.

**Soru:** Bu fonksiyonun bir eksikliği var mı, her giriş için doğru çalışır mı? **Cevap:** Bir öğrenci $0! = 1$ olduğu hâlde `n == 0` durumunun kontrol edilmediğini söyledi. Hoca bunun farklı biçimlerde çözülebildiğini belirtti; taban durum `n == 0` ya da `n == 1` olduğunda 1 döndürecek biçimde düzeltildi:

```c
int fact(int n) {
    if (n == 0 || n == 1)
        return 1;
    else
        return n * fact(n - 1);
}
```

Hoca ikinci olarak bu fonksiyonun hangi değerler için çalışmayacağını sordu; sohbetten gelen cevap negatif değerlerdi. Yazılan özyinelemeli fonksiyon negatif sayılar için çalışmaz. (Düzeltilmiş kod `gcc -Wall` ile derlenip `fact(5) = 120`, `fact(0) = 1`, `fact(1) = 1` sonuçlarıyla denendi.)

## 3. Özyinelemeli Palindrom Denetimi

Özyinelemeyle yapılabilecek işlerden biri de bir kelimenin palindrom olup olmadığını bulmaktır. Tersten yazıldığında aynı kelimeyi veren kelimeye palindrom denir; örnek olarak "kabak" kullanıldı.

İteratif çözümde biri baştan, biri sondan başlayan iki indisle harfler tek tek karşılaştırılır. Her adımda sağa ve sola birer adım ilerlenir ve orta noktaya kadar gelinir. Herhangi bir adımda harfler uyuşmazsa işlem hemen sonlandırılır.

Hoca aynı işin özyinelemeli yazımını sordu: hangi parametreler gönderilmeli, taban durum ne olmalı? Bir öğrenci kelime uzunluğunu önerdi; başka bir öğrenci kelimenin başlangıç ve bitiş indislerinin gönderilmesini önerdi. Bu ikinci fikirle ilerlendi; parametreler önce `start` ve `stop`, sonra daha anlamlı olsun diye `start` ve `end` diye adlandırıldı (ekrandan, 02:00:00).

Taban durum için `start`'ın `end`'i geçmesi seçildi. Bir öğrenci fonksiyonun gövdesini önerdi: sona gelindiyse kelime palindromdur ve 1 döndürülür; uçtaki harfler eşitse fonksiyon `start + 1` ve `end - 1` ile kendini çağırır; aksi hâlde 0 döndürülür. Tahtadaki son hâl (ekrandan, 02:20:00):

```c
int isPalindrome(char kelime[], int start, int end) {
    if (start > end)                         /* base case */
        return 1;
    else if (kelime[start] == kelime[end])
        return isPalindrome(kelime, start + 1, end - 1);
    else
        return 0;
}
```

Hoca kodun doğruluğunu iki örnekle izledi:

- **"kabak"** (indisler 0–4): (0, 4) çağrısında `start > end` değil, `k == k` → (1, 3). `a == a` → (2, 2). `b == b` → (3, 2). Şimdi `start > end` olduğu için 1 döner ve bu 1 her seviyeden yukarı aktarılır. Sonuç: palindrom.
- **"kedi"** (indisler 0–3): (0, 3) çağrısında `start > end` değil; `k` ile `i` eşit değil, `else` kısmına gidilir ve 0 döner. Sonuç: palindrom değil.

(Kod `gcc -Wall` ile derlenip "kabak" → 1, "kedi" → 0, "a" → 1, "ab" → 0 sonuçlarıyla denendi.)

Hoca, bazı öğrencilerin bu konuyu birinci sınıfta gördüğünü bildiğini, ama özyinelemede zayıf olanlar için basit örneklerle başladığını söyledi. Ek alıştırma olarak sayılar üzerinde palindrom denetimini önerdi: örneğin 2002 palindrom bir sayıdır; verilen bir sayının palindrom olup olmadığını bulan fonksiyonun yazılması istendi (bkz. Örnek Sorular).

Sonuç olarak bazı problemlerde özyinelemeli çözüm hem kodu kısaltır hem de daha anlaşılır bir çözüm sunar; bu yüzden tercih edilir.

## 4. Böl ve Yönet Problemleri

**Divide and conquer** problemleri, bilgisayar bilimlerinde böl ve yönet problemleri olarak da adlandırılır (ekrandan, 02:25:00). Problem mümkün olduğunca alt problemlere (subproblem) indirgenir, önce alt problemler çözülür ve ana problemin çözümüne bu yolla ulaşılır. Alt problemler de gerekirse yeniden daha küçük alt problemlere bölünür. Böylece $n$'si büyük bir problemi çözmek için harcanacak efor, küçük parçalar üzerinden daha etkili hâle getirilir.

Hoca buna yakın bir yaklaşım olan **decrease and conquer** (azalt ve yönet) yaklaşımını da ayırt etti. İkili aramada (binary search) dizi ikiye bölünür ama iki parçanın ikisinde de işlem yapılmaz; ortadaki elemana bakılıp büyüklük-küçüklük durumuna göre yalnız sol ya da sağ tarafla devam edilir. Her iki tarafı çözmeden, problemdeki eleman sayısını azaltarak ilerlenen bu tür problemlere azalt ve yönet problemleri denir. Hoca ayrıntılarının sonraki yıl algoritma analizi dersinde görüleceğini söyledi.

Bir öğrenci problemin sürekli ikiye bölündüğünü söyleyince hoca önemli bir ayrım yaptı: böl ve yönet algoritmalarında alt problemler genellikle ikiye bölünerek ayrıştırılır, çünkü bilgisayar mantığı ikili sistem üzerine kuruludur. Ama bu zorunlu değildir; seyrek de olsa bazı problemlerde üç ya da daha fazla alt probleme bölmek tercih edilebilir.

Böl ve yönet yaklaşımının üç adımı vardır:

- Alt problemlere nasıl ayrılacağına karar verilir.
- Alt problemlerin nasıl çözüleceği belirlenir.
- Gerekiyorsa alt problemlerin çözümleri birleştirilerek ana problemin çözümüne ulaşılır. Alt problemleri çözmek bazen problemin tamamını kendiliğinden çözer, ama bu her zaman yeterli olmayabilir.

## 5. Merge Sort: Kavramsal Tasarım

Böl ve yönet problemlerine merge sort ile başlandı. Merge sortun zaman karmaşıklığı $O(n \log n)$'dir (ekrandan, 02:25:00). Dezavantajı, bir yedek dizi gerektirdiği için alan karmaşıklığının diğer sıralama algoritmalarından fazla olmasıdır; yer sorunu varsa ve $n$ büyükse uygun bir çözüm olmayabilir, yer sorunu yoksa tercih edilmesinde bir sakınca yoktur. Hoca $n \log n$'lik algoritmalar arasında öne çıkan üç algoritmayı quicksort, heapsort ve merge sort olarak saydı.

Merge sortun birleştirme adımında, birinci sınıfta görülen **iki sıralı dizinin birleştirilmesi** (merge) işlemi kullanılır. Hoca örnek olarak 1, 2, 3, 4, 7, 8 ve 5, 6, 9 gibi iki sıralı dizinin, her adımda iki dizinin başındaki küçük eleman seçilerek 1, 2, ..., 9 biçiminde birleştirildiğini hatırlattı. <!-- BELİRSİZ: birinci dizinin tam elemanları altyazıda net değil; ilgili an için kare yok. --> Merge sortta önce bölünür, sonra bu birleştirme operasyonuyla yukarı doğru çıkılır.

**Soru:** Merge sortun özyinelemesindeki durma noktası (base case) nedir? **Cevap:** Bir öğrenci tek eleman kalana kadar devam edildiğini söyledi. Hoca nedenini açıkladı: tek eleman kaldığında altta başka bir alt problem kalmaz, sıralanacak iki eleman yoktur. İki elemana kadar inildiğinde hâlâ sıralanması gereken elemanlar vardır; teke inince geri dönülmeye başlanır. Önce ikililer, sonra dörtlüler, sonra sekizliler birleştirilerek yukarı çıkılır.

### 5.1 Örnek: 5, 7, 3, 2, 1, 6, 4, 8

Tahtadaki bölme ve birleştirme ağacı şöyledir (ekrandan, 02:35:00):

```text
Bölme:
            [5 7 3 2 | 1 6 4 8]
         [5 7 3 2]        [1 6 4 8]
       [5 7]   [3 2]    [1 6]   [4 8]
      [5] [7] [3] [2]  [1] [6] [4] [8]

Birleştirme:
      [5 7]   [2 3]    [1 6]   [4 8]
         [2 3 5 7]        [1 4 6 8]
            [1 2 3 4 5 6 7 8]
```

Birinci turda 5 ile 7 karşılaştırılır, 5 küçük olduğu için önce gelir: (5 7). 3 ile 2'de 2 önce gelir: (2 3). Aynı biçimde (1 6) ve (4 8) oluşur. İkinci turda ikililer birleşir: (2 3 5 7) ve (1 4 6 8). Son turda 1 ile 2 karşılaştırılır, 1 alınır ve o taraftaki indis 4'e geçer; 2 ile 4 karşılaştırılır, 2 alınır ve indis 3'e geçer; bu mantıkla 1, 2, 3, 4, 5, 6, 7, 8 elde edilir.

Hoca merge sort ile quicksortu burada karşılaştırdı: merge sortta bölme hep aynı yerden (tam ortadan) yapılır ve asıl iş yükü birleştirmededir. Quicksortta tam tersine bölerken daha çok, birleştirirken daha az efor harcanır. İkisinin mantığı birbirinin tersidir ama ikisi de böl ve yönet yaklaşımını kullanır.

### 5.2 Neden $n \log n$?

**Soru:** Merge sortun karmaşıklığında hangi adımlar $n$'yi, hangileri $\log n$'yi temsil eder? **Cevap:** Bir öğrenci bölme işinin $n \log n$ olduğunu tahmin etti. Hoca düzeltti: $n$ çarpanını birleştirme işi oluşturur, çünkü en kötü ihtimalle (örneğin 2, 3, 5, 7 ile 1, 4, 6, 8 birleşirken) $n$ kez karşılaştırma gerekir. $\log n$ çarpanı ise problemi alt parçalara ayırırken harcanan efordur: 8 eleman ikili parçalara ayrılırken tek elemana inmek 3 adım sürer (önce 4'e, sonra 2'ye, sonra 1'e), yani $\log_2 8 = 3$. Her seviyede $n$ iş yapıldığı için toplam $O(n \log n)$ olur. Hoca bunun ayrıntılı analizinin algoritma analizi dersinde görüleceğini söyledi.

## 6. Merge Sort ve Merge Sözde Kodu

Aradan sonra merge sortun sözde kodu yazıldı (ekrandan, 00:10:00). Hoca sözde kodun literatürde çok sık kullanıldığı için önemli olduğunu söyledi.

```text
MergeSort(A[0..n-1])
  if n > 1
    copy A[0..⌊n/2⌋-1] to B[0..⌊n/2⌋-1]
    copy A[⌊n/2⌋..n-1] to C[0..⌈n/2⌉-1]
    MergeSort(B[0..⌊n/2⌋-1])
    MergeSort(C[0..⌈n/2⌉-1])
    Merge(B, C, A)
```

> **Ders sonrası not:** Hoca kopyalama satırlarında önce $n/2$ yerine yanlışlıkla $n-2$ yazdı; bir öğrencinin uyarısıyla $\lfloor n/2 \rfloor$ olarak düzeltildi. 00:10:00 karesi bu düzeltmeden önce alındığı için orada B ve C sınırlarında "n-2" görünür; doğrusu yukarıdaki gibidir.

Fonksiyon `n` 1'den büyük olduğu sürece çalışır; `n = 1` taban durumdur. 8 elemanlı dizi ikiye bölünür, ilk yarı B dizisine, ikinci yarı C dizisine ayrı bir alana kopyalanır. Buradan merge sortun neden diğer sıralama algoritmalarından fazla alan kullandığı anlaşılır. Ayrı alana yazılan yeni diziler yeniden merge sorta gönderilir. Bu iş, elemanlar tek kalana kadar sürer. Tek eleman kaldığında merge sort artık çağrılmaz; B ve C, `Merge` ile A'ya birleştirilir. Daha sonra soldan ve sağdan gelen ikili gruplar yine `Merge` ile birleşir ve böylece yukarı doğru ilerlenir.

`Merge` fonksiyonu üç parametre alır: birleştirilecek iki dizi ve sonucun yazılacağı dizi (ekrandan, 00:15:00). İki dizinin boyutları farklı olabilir (örneğin birinde bir, diğerinde iki eleman), bu yüzden boyutlar $p$ ve $q$ diye ayrı tutulur.

```text
Merge(B[0..p-1], C[0..q-1], A[0..p+q-1])
  i ← 0; j ← 0; k ← 0
  while (i < p) and (j < q) do
    if B[i] ≤ C[j]
      A[k] ← B[i]; i ← i+1
    else
      A[k] ← C[j]; j ← j+1
    k ← k+1
  if i = p
    copy C[j..q-1] to A[k..p+q-1]
  else
    copy B[i..p-1] to A[k..p+q-1]
```

> **Ders sonrası not:** Hoca birleşmiş dizide "$p + q - 1$ kadar eleman" oluşacağını söyledi; $p+q-1$ son indistir, birleşmiş dizide $p + q$ eleman vardır.

İki dizinin başındaki elemanlardan küçük olan A'ya yazılır ve o dizinin indisi bir artırılır; her yazmada `k` de bir artar. Döngüden çıkıldığında dizilerden biri bitmiştir: `i = p` ise ilk dizi bitmiştir ve ikinci dizide kalanlar A'nın sonuna kopyalanır; değilse ikinci dizi bitmiştir ve ilk dizide kalanlar kopyalanır. Hoca bu kısmı anlatırken B ile C'yi bir an karıştırdı ve sonra kendisi düzeltti.

## 7. Merge Sortun Alan Karmaşıklığı

**Soru:** Merge sortun en kötü ya da en iyi durumdaki alan karmaşıklığı nedir; kopyalama sırasında en fazla ne kadar ek alan kullanılır? **Cevap:** Bir öğrenci $O(n \log n)$ dedi; hoca bunun doğru olmadığını söyledi. Başka bir öğrenci, en sonunda elemanlar yeniden A'da birleştirildiği için $O(n)$ dedi. Hoca bunu onayladı: en büyük eleman sayısı $n$'dir, diziyi bölerken de birleştirirken de $n$'lik bir alana ihtiyaç duyulur. Teknik olarak $n$'lik ek alan yeterlidir.

> **Hocanın vurgusu:** Merge sortun alan karmaşıklığı $O(n)$'dir. $n$ büyüdükçe gereken alan da büyür; hocaya göre örneğin bir milyon sayı sıralanacaksa merge sort pek uygun (feasible) olmayabilir.

## 8. Prim ve Kruskal Algoritmalarının Karşılaştırılması

Ardından önceki derste görülen iki en küçük yayılan ağaç (minimum spanning tree) algoritması karşılaştırıldı. İkisinde de amaç en küçük yayılan ağacı bulmaktır; biri düğümlerden (vertex), diğeri kenarlardan (edge) yola çıkar. Karşılaştırma için tahtada bir tablo kuruldu (ekrandan, 00:35:00):

| Prim | Kruskal |
|---|---|
| Herhangi bir düğümden (any vertex) başlar | En küçük ağırlıklı kenardan başlar |
| Bir düğümü birden çok kez dolaşır | Her düğümden yalnız bir kez geçer |
| $O(E + V \log V)$ | $O(E \log V)$ |
| Yoğun (dense) graf | Seyrek (sparse) graf |
| Bağlı (connected) graf | Orman (forest) |
| Gerçeklemesi daha zor | Gerçeklemesi daha kolay |
| Öncelik kuyruğu (priority queue) | Ayrık kümeler (disjoint set) |

### 8.1 Başlangıç noktası

Prim algoritması herhangi bir düğümden başlayabilir. Kruskal'da nereden başlandığı sorusuna bir öğrenci "en küçük kenardan" cevabını verdi. Tahtaya "the vertex with minimum weight (edge)" yazıldı; hoca bazı kaynakların bunu düğüm olarak ifade ettiğini, ama kenar demenin hiçbir sakıncası olmadığını, önceki derste de "en küçük kenarı alıyoruz" dendiğini söyledi.

### 8.2 Düğüm ziyaret sayısı

**Soru:** Kruskal'da bir düğüm neden bir kez, Prim'de neden birden çok kez ziyaret edilir? **Cevap (hoca):** Kruskal her seferinde en düşük ağırlıklı bir kenar seçer; doğal olarak o kenarın düğümlerinin üzerinden bir kez geçilir ve kenar bilgisi eklenerek ilerlenir. Prim'de ise önce bir düğüm seçilir, o düğümden diğer düğümlere giden en kısa kenar bulunur ve seçilmişlere eklenir. Sonra yeni oluşan iki düğümlü yapıya, geri kalan düğümlerden hangi en kısa yolların bağlandığına yeniden bakılır. Bu sırada bir düğüm birden çok kez gezilmiş olur.

### 8.3 Karmaşıklık ve graf türü

Kruskal'ın zaman karmaşıklığı $O(E \log V)$, Prim'inki $O(E + V \log V)$ olarak verildi.

> **Hocanın vurgusu:** Hoca tablodaki parantezleri önce yanlış koyduğunu söyleyip ifadeyi $V \log V + E$ olarak düzeltti ve "bu çok önemli" dedi.

Bu nedenle Prim daha çok yoğun graflar için, Kruskal ise seyrek graflar için tercih edilir. Hocanın ifadesiyle kenar sayısı yüksekse daha verimli olan Prim, çok yüksek değilse gerçeklemesi daha kolay olan Kruskal seçilir.

> **Ek bilgi (derste anlatılmadı):** $O(E + V \log V)$ sınırı büyük olasılıkla Fibonacci yığını (Fibonacci heap) ile gerçeklenen Prim içindir. Derste kullanılan türden ikili yığın (binary heap) tabanlı öncelik kuyruğuyla Prim'in karmaşıklığı genellikle $O(E \log V)$ olarak verilir.

### 8.4 Bağlılık ve orman

Prim algoritması yalnız bağlı graflarda çalışır; Kruskal ormanlar üzerinde de çalışabilir. **Orman (forest)**, birden fazla bağlı bileşen (connected component) içeren, yani bağlılık (connectivity) özelliği taşımayan graflara verilen addır. Bağlılık için bir düğümden diğer bütün düğümlere gidilebilmesi gerekir; ormanda bu koşul sağlanmaz. Böyle bir graf söz konusuysa Kruskal'dan yararlanmak gerekir.

### 8.5 Ayrık kümeler

**Soru:** Ayrık küme (disjoint set) neydi? **Cevap:** Bir öğrenci kesişimi olmayan kümeler olduğunu söyledi; hoca onayladı. Kruskal'da bir kenar geldiğinde, kenarın iki ucu farklı parçalardaysa bu iki ayrık küme birleştirilir ve tek küme gibi davranmaları sağlanır. Bunun için her düğümün tekil bir küme değerinin tutulduğu bir dizi kullanılır. Örneğin bir taraftaki düğümlerin etiketi A, A, A, diğer taraftakilerin B, B, B olsun; iki tarafı bağlayan kenar geldiğinde ya bütün etiketler A'ya ya da bütün etiketler B'ye çevrilir. Sonunda tek bir küme elde edilir ve böylece en küçük yayılan ağaç ortaya çıkar.

### 8.6 Gerçek hayat örnekleri

Hoca Prim algoritması için iki örnek verdi:

- **Canlı yayın:** Bir yayıncı (host) görüntü ya da ses paketlerini dinleyicilerine iletir. Gönderilen paket aynıdır; uğradığı noktalarda dinleyen varsa paket oraya kopyalanır ve yoluna devam eder. Paketin bütün dinleyicilere en kısa yoldan ulaşması istenir; bu da yayılan ağacın Prim ile kurulmasını önemli kılar. Özellikle canlı yayında (örneğin maç yayını) gecikme olmaması için bu önemlidir.
- **Optik kablo döşeme:** Bir telefon şirketi lokasyonlar arasında kablo döşeyecektir ve her lokasyon çifti arasındaki maliyet bilinmektedir. Örneğin X'e A'dan gitmenin maliyeti 5, B'den gitmenin maliyeti 2 ise X'e B üzerinden gitmek daha akıllıcadır. Arazideki yapı, materyal ya da kırılması gereken kaya maliyetleri değiştirir. Noktalar ve aralarındaki maliyetler verildiğinde bütün noktaları en düşük maliyetle bağlama problemi bir en küçük yayılan ağaç problemidir.

## 9. Öncelik Kuyruğu ile Prim Algoritması

Bir öğrenci önceki derste görülen Prim sürümünün karmaşıklığının $O(V^2)$ olup olmadığını sordu; hoca evet dedi. Önceki dersteki sürüm Prim'in daha basit hâliydi; bu derste öncelik kuyruğu kullanan sürüm konuşuldu.

### 9.1 Örnek graf

Tahtadaki graf (ekrandan, 01:00:00):

```text
Kenar   Ağırlık
A-B     2
A-C     3
A-D     7
B-C     6
B-G     4
C-E     1
C-F     8
D-E     5
E-F     4
F-G     2
```

Tabloda üç sütun tutulur: tutulan düğüm (Node Kept), seçilen kenar (Edge Removed) ve öncelik kuyruğu (Priority Queue).

### 9.2 Adım adım çözüm

| Tutulan düğüm | Seçilen kenar | Seçimden önceki öncelik kuyruğu |
|---|---|---|
| A | A-B, 2 | A-B 2; A-C 3; A-D 7 |
| B | A-C, 3 | A-C 3; A-D 7; B-C 6; B-G 4 |
| C | C-E, 1 | A-D 7; B-C 6; B-G 4; C-E 1; C-F 8 |
| E | B-G, 4 | A-D 7; B-C 6; B-G 4; C-F 8; E-D 5; E-F 4 |
| G | G-F, 2 | ...; G-F 2 |
| F | E-D, 5 | A-D 7; E-D 5; ... |

İlk dört satır karede açıkça görülür (ekrandan, 01:00:00); son satırlar hocanın sözlü anlatımından kuruldu (ara adım eklendi).

- A ile başlanır. A'nın üç bağlantısı kuyruğa eklenir: A-B 2, A-C 3, A-D 7. En küçük olan A-B seçilir.
- B eklenince B'nin henüz ağaçta olmayan düğümlere bağlantıları kuyruğa girer. Hoca bir öğrenciye sordu; öğrenci B-C ve B-G dedi: B-C 6 ve B-G 4 eklenir. Kuyruğun tepesinde A-C 3 vardır ve seçilir. Hoca her çıkarma ve eklemeden sonra bir **heapify** işleminin gerektiğini de hatırlattı.
- C eklenince bir öğrencinin cevabıyla C-E 1 ve C-F 8 kuyruğa eklenir. Heapify sonrası tepeye C-E 1 yerleşir ve seçilir.
- E eklenince eklenebilecek iki aday 4 ağırlıklı B-G ve E-F'dir. Hoca harf sırasına göre gidildiği için B-G'yi seçti.
- G eklenince G-F 2 devreye girer ve seçilir.
- Geriye yalnız D kalır; D'ye bağlanmak için E-D bağlantısı seçilir ve bütün düğümler birbirine bağlanır.

> **Ders sonrası not:** Hocanın tahtaya çizdiği sonuç ağacında B-C 6 kenarı ve D-E kenarının ağırlığı 4 görünüyor (ekrandan, 01:00:00). Tablodaki adımlara göre ağaçta B-C değil A-C 3 kenarı olmalıdır; D-E kenarının graftaki ağırlığı da 5'tir. Doğru en küçük yayılan ağacın kenarları A-B 2, A-C 3, C-E 1, B-G 4, G-F 2, E-D 5'tir ve toplam ağırlık 17'dir (python ile doğrulandı).

### 9.3 Karmaşıklık

Öncelik kuyruğu kullanıldığında hem kuyruktan en küçük eleman alınır hem de kuyruğa yeni aday kenarlar eklenir. Hoca bu sürümün karmaşıklığını $O(E + V \log V)$ olarak verdi: $E$ kenar sayısına bakılır, kuyruk işlemleri $V \log V$ getirir. Böylece önceki dersteki $O(V^2)$'lik, görece verimsiz çözüme karşı daha verimli bir çözüm görülmüş oldu.

## 10. Quicksort

Quicksorta merge sortla karşılaştırılarak girildi. Merge sortta dizi ikiye ayrılır ve tek eleman kalana kadar bu sürer; ayırırken özel bir çaba gösterilmez, birleştirirken gösterilir. Quicksortta ise **ayırma işinde** özel bir çaba gösterilir.

Mantık şudur: bir eleman seçilir (pivot); ondan büyükler sağa, küçükler sola yerleştirilir. Böylece her turun sonunda seçilen eleman sıralı dizide olması gereken yere oturur. Ayrıca büyükler sağa, küçükler sola kaydığı için işlem daha kısa sürer.

Pivot seçmenin farklı yöntemleri vardır: dizinin ilk ya da son elemanı alınabilir. Hoca genelde ilk elemanın tercih edildiğini, ilk örnekte ise son elemanın seçileceğini söyledi. Adımlar (ekrandan, 01:05:00):

- Pivot elemanın seçilmesi (Select the Pivot Element).
- Dizinin pivota göre yeniden düzenlenmesi (Rearrange the Array).

### 10.1 Birinci örnek: son eleman pivot

Dizi 8, 7, 6, 1, 0, 9, 2; pivot son eleman olan 2'dir (ekrandan, 01:05:00). İki gösterge (pointer) kullanılır: birinci gösterge 2'den büyük elemanları, ikinci gösterge 2'den küçük elemanları takip eder.

- Birinci gösterge dizinin başından başlar: 8 > 2, ilk değişecek eleman 8'dir. İkinci gösterge 2'den küçük eleman arar: 7 ve 6 küçük değil, 1 küçük. 1 ile 8 yer değiştirir: 1, 7, 6, 8, 0, 9, 2.
- Göstergeler birer ilerler. 7 > 2; 0 < 2. Yer değiştirirler: 1, 0, 6, 8, 7, 9, 2.
- Birinci gösterge 6'yı, ikinci gösterge 9'u gösterir. 6 > 2 ama 9 küçük değil; yer değişmez. İkinci gösterge sona ulaşır; 2'den küçük ve büyük elemanlar aynı anda bulunmadığı için başka değişim olmaz.
- Son adımda birinci göstergenin gösterdiği 6, pivot 2 ile yer değiştirir: 1, 0, **2**, 8, 7, 9, 6. 2 olması gereken yere yerleşmiştir; sol ve sağ taraf henüz sıralı değildir.

Sonra dizi 2'den ikiye bölünür ve iki taraf ayrı ayrı ele alınır. Sağ taraf 8, 7, 9, 6'dır; pivot yine son eleman, 6'dır. 6'dan küçük eleman olmadığı için kontrollerin sonunda 6 ile 8 yer değiştirir: 6, 7, 9, 8. Pivot 6 artık sabit olduğu için dışarıda bırakılır. Kalan 7, 9, 8'de pivot 8'dir: 8'den küçük 7, büyük 9 bulunur; 9 ile 8 yer değiştirince 7, 8, 9 olur. 7 ve 9 tek kaldığı için işlem biter.

<!-- BELİRSİZ: sol taraftaki 1, 0 grubunun sıralanması derste gösterilmedi; hoca yalnız sağ tarafı izledi. Ayrıca 7, 9, 8 adımındaki takasın sözlü anlatımı ("7 ile 9 yer değiştikten sonra") karışık; sonuç 7, 8, 9 olarak verildi. -->

> **Ek bilgi (derste anlatılmadı):** Son elemanı pivot alan ve tek yönlü tarama yapan bu bölüntüleme biçimi literatürde Lomuto bölüntülemesi, iki uçtan yaklaşan göstergelerle yapılan ise Hoare bölüntülemesi olarak bilinir. İlk örnekteki sonuç (1, 0, 2, 8, 7, 9, 6) Lomuto yöntemiyle python'da da aynı çıkar.

### 10.2 İkinci örnek: ilk eleman pivot

Quicksort biraz karışık olduğu için ikinci bir örnek yapıldı: 5, 3, 1, 9, 8, 2, 4, 7 (ekrandan, 01:10:00). Bu kez pivot ilk eleman, 5'tir. `i` pivotun hemen sağından, `j` dizinin sonundan başlar; sol taraftan pivottan büyük, sağ taraftan pivottan küçük eleman aranır (ekrandan, 01:15:00).

- `i`: 3 > 5? Hayır. 1 > 5? Hayır. 9 > 5? Evet, `i` 9'da durur.
- `j`: 7 < 5? Hayır. 4 < 5? Evet, `j` 4'te durur.
- 9 ile 4 yer değiştirir: 5, 3, 1, 4, 8, 2, 9, 7.
- `i` ve `j` yaklaşmaya devam eder: `i` 8'de (8 > 5), `j` 2'de (2 < 5) durur. Yer değiştirirler: 5, 3, 1, 4, 2, 8, 9, 7.
- Bir sonraki taramada `j` sola, `i` sağa geçer; `i > j` olduğunda bu tur biter.
- Küçük tarafı `j` takip ettiği için `j`'nin gösterdiği 2 pivotla yer değiştirir: **2, 3, 1, 4, 5, 8, 9, 7**.

Hoca burada dikkat edilmesi gereken farkı vurguladı: ilk örnekte pivot sondaydı ve büyük taraftaki eleman sona gönderiliyordu; burada pivot baştadır ve küçük taraftaki eleman başa gönderilir. Pivot 5, sıralı dizide gerçekten 5. eleman olarak yerine oturmuştur. Dizi 5'ten ikiye ayrılır: 2, 3, 1, 4 ve 8, 9, 7.

**Sol taraf (2, 3, 1, 4), pivot 2:** `i` 3'te (3 > 2), `j` 4'ten başlar; 4 < 2 değil, `j` bir sola kayar; 1 < 2. 3 ile 1 yer değiştirir: 2, 1, 3, 4. Sonra `j` sola, `i` sağa geçer; `j`'nin gösterdiği küçük eleman 1 pivotla değişir: **1, 2, 3, 4**. 2 yerine yerleşir; solda 1 tek kalır. Sağda 3, 4 için yer değişikliği gerekmez; onlar da bölünür ve biter.

**Sağ taraf (8, 9, 7), pivot 8:** 9 > 8 ve 7 < 8, yer değiştirirler: 8, 7, 9. `j` 7'de, `i` 9'da kalır; `j`'nin takip ettiği 7 pivotla değişir: **7, 8, 9**. 7 ve 9 tek kaldığı için başka işlem gerekmez.

İkiye bölerken elemanlar olması gereken yere yerleştirildiği için bölme işlemi bittiğinde sıralı dizi de elde edilmiş olur: 1, 2, 3, 4, 5, 7, 8, 9 (python ile izlendi, ara adımlar aynı çıktı).

**Soru:** Dizi ilk hâlde verildiğinde ve 5 pivot seçildiğinde soldan ve sağdan ne aranır? **Cevap:** Bir öğrenci soldan pivottan büyüğün, sağdan küçüğün arandığını söyledi. Hoca nedenini açıkladı: soldaki büyük sağa, sağdaki küçük sola atılacaktır. Büyük ile küçük bulunup yer değiştirildiğinde aynı anda iki iş yapılmış olur; quicksortun en önemli avantajı budur.

> **Hocanın vurgusu:** Quicksortta büyük ve küçük eleman birlikte bulunup yer değiştirildiğinde tek hamlede iki eleman doğru tarafa geçer; algoritmayı hızlandıran budur.

## 11. Pivot Seçimi ve En Kötü Durum

### 11.1 Karmaşıklık

Merge sort en iyi, en kötü ve ortalama durumda $O(n \log n)$ karmaşıklığa sahiptir. Quicksort için bu geçerli değildir: en iyi durumu $O(n \log n)$, ortalama durumu da analiz edildiğinde bir katsayıyla yaklaşık $n \log n$'dir; ama en kötü durumu $n \log n$ değildir.

### 11.2 En kötü durum örneği

**Soru:** Quicksort için bir en kötü durum tarif edin. **Cevap:** Bir öğrenci karmaşıklığın $n^2$ olabileceğini söyledi; hoca doğru olduğunu ama bir örnek dizi istediğini belirtti. Başka bir öğrenci bütün elemanların eşit olduğu durumu önerdi; hoca bunun ayrı bir durum olduğunu söyleyip eşitlik olmayan bir durum istedi. Öğrenci bu kez sıralı bir dizi önerdi: 1, 2, 3, 4, 5, 7, 8, 9 (ekrandan, 01:25:00).

Pivot ilk eleman olan 1 seçilir. Soldan 1'den büyük, sağdan 1'den küçük eleman aranır. Bir öğrencinin açıkladığı gibi, 1'den büyük ilk eleman (2) hemen bulunur ama sağdan başlayan `j` 9, 8, 7, 5, 4, 3 diye en başa kadar gelir ve 1'den küçük hiçbir eleman bulamaz; değişim olmaz. Önceki örnekte `i` ile `j` aşağı yukarı ortada buluşuyordu ve bu büyük bir avantajdı; burada durma noktası oluşmaz. 1 olduğu yerde kalır, solu boştur, sağda 2, 3, 4, 5, 7, 8, 9 kalır. Sağ parça için 2 pivot seçilir; 3 bulunur ama 9'dan sola doğru 2'den küçük eleman görülmez, değişim olmaz ve ikinci pivot da yerinde kalır. Bu böyle devam eder.

Her turda yaklaşık $n-1$ karşılaştırma yapılır ve bu yaklaşık $n-1$ tur sürer; kabaca $O(n^2)$ karmaşıklık ortaya çıkar. Hoca bunu bir tür seçmeli sıralamaya (selection sort) benzetti: seçmeli sıralamada da her turda bütün elemanlarla karşılaştırma yapılıyordu. Bu nedenle quicksort, sıralı ya da sıralıya yakın diziler için oldukça dezavantajlı bir yaklaşımdır.

### 11.3 Akıllıca pivot seçimi

Hoca özetledi: bir pivot seçilir; küçükten büyüğe sıralanıyorsa küçükler pivotun soluna, büyükler sağına; büyükten küçüğe sıralanıyorsa büyükler soluna, küçükler sağına yerleştirilir.

**Soru:** İlk ya da son eleman dışında daha akıllıca bir pivot seçimi olabilir mi? **Cevap:** Bir öğrenci ortadaki elemanı önerdi; hoca bunun bir seçenek olduğunu ama daha sofistike bir çözüm istediğini söyledi. Pivot ne kadar ortanca bir değer olursa iş o kadar azalır, çünkü dizi tek adımda iki dengeli parçaya ayrılır. Başka bir öğrenci medyanı önerdi. Bütün elemanların medyanını bulmak maliyetlidir, çünkü bu neredeyse sıralama yapmak demektir. Bunun yerine **ilk, orta ve son elemanın medyanı** seçilebilir. Bu, akıllıca seçeneklerden biridir ve diziyi mümkün olduğunca ortadan bölerek büyükleri sağa, küçükleri sola taşımayı hızlandırır.

> **Hocanın vurgusu:** Pivot seçimi oldukça önemlidir. En büyük ya da en küçük eleman pivot seçilirse karmaşıklık artar; en kötü durum örneği bunu gösterir.

## 12. Merge Sort Tekrarı ve Quicksort ile Farkları

Ders sonunda hoca, isteyen öğrenciler için merge sortu bir kez daha özetledi. Merge sortta dizi quicksorttan farklı olarak ortadan ikiye bölünür ve tek elemana kadar inilir; tek eleman kalınca karşılaştırma yapılamayacağı için geri dönülmeye başlanır. 5, 7, 3, 2, 1, 6, 4, 8 örneğinde önce (5, 7), (3, 2), (1, 6), (4, 8) çiftleri `Merge` ile (5 7), (2 3), (1 6), (4 8) olarak birleşir. O seviyedeki fonksiyonların ürettiği değerler bir üst seviyeye çıkar; B = (5 7) ve C = (2 3) birleşerek (2 3 5 7) olur, diğer koldan (1 4 6 8) gelir. Bu ikisi de birleştirilerek 1, 2, ..., 8 elde edilir (ekrandan, 01:30:00).

`Merge` örneği: B = 5, 7 ve C = 2, 3 olsun. Önce C'den 2 alınıp A'ya yazılır, sonra yine C'den 3 alınır. C bittiği için B'nin tamamı, `if i = p ... else copy` kısmıyla A'nın arkasına kopyalanır: 2, 3, 5, 7.

Merge sort ile quicksortun farkları hoca tarafından üç madde hâlinde toplandı:

- Merge sortun alan karmaşıklığı $O(n)$'dir.
- Quicksort en kötü durumda $O(n^2)$, merge sort en kötü durumda da $O(n \log n)$ karmaşıklığa sahiptir.
- Böl ve yönet yaklaşımında merge sort hep aynı yerden böler, bölerken iş yapmaz, işi birleştirirken yapar. Quicksortta tam tersi geçerlidir: nereden bölüneceğine karar vermek için küçüklerle büyüklerin yeri pivota göre değiştirilir, yani iş bölerken yapılır ve birleştirirken iş yapılmaz.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:52:20 ve 01:55:25; ekrandan, 01:55:00): Faktöryeli özyinelemeli hesaplayan `fact` fonksiyonunu yazın. İlk yazılan sürümdeki eksikler nelerdir ve fonksiyon hangi değerler için çalışmaz?

> **Çözüm:** Taban durum `n == 0 || n == 1` iken `return 1;`, diğer durumda `return n * fact(n - 1);`. İlk sürümde önce `else` kısmında `return` eksikti, sonra `fact(0)` durumu ele alınmamıştı. Fonksiyon negatif sayılar için çalışmaz.

**Soru 2** (derste sözlü, 01:58:29; ekrandan, 02:20:00): Bir kelimenin palindrom olup olmadığını özyinelemeli olarak bulan fonksiyonu yazın. Hangi parametreler gönderilmeli, taban durum ne olmalı?

> **Çözüm:** Parametreler kelime, `start` ve `end` indisleridir. Taban durum `start > end` iken 1 döndürmektir. Uçtaki harfler eşitse `isPalindrome(kelime, start + 1, end - 1)` döndürülür, değilse 0. Kod Bölüm 3'tedir; "kabak" için 1, "kedi" için 0 döner.

**Soru 3** (ekrandan, 02:20:00; derste sözlü, 02:19:51): Verilen bir sayının (örneğin 2002) palindrom olup olmadığını bulan fonksiyonu yazın.

> **Çözüm (derste verilmedi):** Sayının basamakları özyinelemeli olarak ters çevrilip sayının kendisiyle karşılaştırılabilir:
>
> ```c
> int ters(int n, int acc) {
>     if (n == 0)
>         return acc;
>     return ters(n / 10, acc * 10 + n % 10);
> }
> int isPalindromeNumber(int n) {
>     if (n < 0)
>         return 0;
>     return ters(n, 0) == n;
> }
> ```
>
> `gcc -Wall` ile derlenip denendi: 2002 → 1, 12321 → 1, 2021 → 0, 7 → 1, 10 → 0.

**Soru 4** (derste sözlü, 02:28:49): Merge sortta özyinelemenin durma noktası (base case) nedir, neden?

> **Çözüm:** Tek eleman kalana kadar bölünür. Tek elemanlı dizi zaten sıralıdır; altta başka alt problem kalmaz, bu noktadan sonra birleştirerek geri dönülür.

**Soru 5** (derste sözlü, 02:34:07): Merge sortun $O(n \log n)$ karmaşıklığında hangi adım $n$'yi, hangisi $\log n$'yi temsil eder?

> **Çözüm:** Her seviyedeki birleştirme işi en kötü $n$ karşılaştırma ister ($n$). Diziyi tek elemana kadar ikiye bölmek $\log_2 n$ seviye sürer (8 eleman için 3 seviye). Toplam $O(n \log n)$.

**Soru 6** (derste sözlü, 00:20:10): Merge sortun alan karmaşıklığı nedir?

> **Çözüm:** $O(n)$. Bölme ve birleştirme sırasında en fazla $n$ elemanlık ek alan gerekir. ($O(n \log n)$ cevabı derste yanlış kabul edildi.)

**Soru 7** (derste sözlü, 00:26:23): Kruskal algoritmasında bir düğüm neden yalnız bir kez, Prim algoritmasında neden birden çok kez ziyaret edilir?

> **Çözüm:** Kruskal her adımda en küçük ağırlıklı bir kenar seçip ekler; kenarın düğümlerinden bir kez geçilir. Prim seçilmiş düğümler kümesinden çıkan en kısa kenarı her adımda yeniden arar; bu sırada aynı düğümlerin kenarlarına tekrar tekrar bakılır.

**Soru 8** (derste sözlü, 00:31:39): Ayrık küme (disjoint set) nedir ve Kruskal'da nasıl kullanılır?

> **Çözüm:** Kesişimi olmayan kümelerdir. Kruskal'da her düğümün küme etiketi bir dizide tutulur; iki farklı kümeyi bağlayan kenar seçildiğinde bir kümenin bütün etiketleri diğerininkine çevrilerek iki küme birleştirilir. Sonunda tek küme kalır.

**Soru 9** (ekrandan, 01:00:00; derste sözlü, 00:54:12 ve 00:56:11): Kenarları A-B 2, A-C 3, A-D 7, B-C 6, B-G 4, C-E 1, C-F 8, D-E 5, E-F 4, F-G 2 olan grafta A'dan başlayarak öncelik kuyruğuyla Prim algoritmasını uygulayın. Her adımda kuyruğa hangi kenarlar eklenir?

> **Çözüm:** A: A-B 2, A-C 3, A-D 7 eklenir, A-B seçilir. B: B-C 6, B-G 4 eklenir, A-C seçilir. C: C-E 1, C-F 8 eklenir, C-E seçilir. E: E-D 5, E-F 4 eklenir, B-G 4 seçilir (eşitlikte harf sırası). G: G-F 2 eklenir ve seçilir. Son olarak E-D 5 seçilir. Ağaç: A-B, A-C, C-E, B-G, G-F, E-D; toplam ağırlık 17 (python ile doğrulandı).

**Soru 10** (ekrandan, 01:05:00): 8, 7, 6, 1, 0, 9, 2 dizisinde son eleman pivot seçilerek ilk bölüntüleme turunu uygulayın.

> **Çözüm:** 8 ile 1 yer değiştirir (1, 7, 6, 8, 0, 9, 2), sonra 7 ile 0 (1, 0, 6, 8, 7, 9, 2); başka değişim olmaz. Son adımda 6 ile pivot 2 yer değiştirir: 1, 0, 2, 8, 7, 9, 6. 2 kesin yerindedir.

**Soru 11** (ekrandan, 01:10:00 ve 01:15:00; derste sözlü, 01:15:34): 5, 3, 1, 9, 8, 2, 4, 7 dizisini ilk eleman pivot olacak biçimde quicksort ile sıralayın. Pivot 5 iken soldan ve sağdan ne aranır?

> **Çözüm:** Soldan pivottan büyük, sağdan pivottan küçük eleman aranır. İlk tur: 9↔4, 8↔2, sonra pivot ile `j`'deki 2 yer değiştirir → 2, 3, 1, 4, 5, 8, 9, 7. Sol parça (pivot 2): 3↔1, pivot↔1 → 1, 2, 3, 4. Sağ parça (pivot 8): 9↔7, pivot↔7 → 7, 8, 9. Sonuç: 1, 2, 3, 4, 5, 7, 8, 9.

**Soru 12** (derste sözlü, 01:19:19; ekrandan, 01:25:00): Quicksort için bir en kötü durum tarif edin ve karmaşıklığını söyleyin.

> **Çözüm:** Sıralı dizi (örneğin 1, 2, 3, 4, 5, 7, 8, 9) ve ilk eleman pivot. Hiç değişim olmaz, her turda pivot olduğu yerde kalır ve yalnız bir eleman ayrılır; her turda yaklaşık $n-1$ karşılaştırma, yaklaşık $n-1$ tur: $O(n^2)$.

**Soru 13** (derste sözlü, 01:24:59): İlk ya da son eleman yerine daha akıllıca bir pivot seçimi nedir?

> **Çözüm:** İlk, orta ve son elemanın medyanı. Bütün elemanların medyanını bulmak neredeyse sıralama kadar maliyetli olduğu için bu üç elemanın medyanı kullanılır; böylece dizi mümkün olduğunca ortadan bölünür.

## Dersin Toparlaması

Bu derste özyinelemenin iki temel şartı (kendini çağırma ve taban durum), taban durum unutulduğunda oluşan yığıt taşması ve `return`'ün önemi faktöryel ile palindrom örnekleri üzerinden işlendi. Ardından böl ve yönet yaklaşımı tanıtıldı ve azalt ve yönet yaklaşımından ayrıldı. Merge sortun bölme-birleştirme ağacı, sözde kodu, $O(n \log n)$ zaman ve $O(n)$ alan karmaşıklığı ayrıntılı biçimde ele alındı.

Önceki dersten kalan Prim ve Kruskal karşılaştırması tamamlandı; Prim'in öncelik kuyruklu sürümü bir graf üzerinde adım adım uygulandı. Son olarak quicksortun pivot tabanlı bölüntüleme mantığı iki örnekle gösterildi, sıralı dizideki $O(n^2)$ en kötü durumu ve üç elemanın medyanıyla pivot seçimi tartışıldı. Merge sort ile quicksortun, aynı böl ve yönet yaklaşımını birbirinin tersi biçimde kullandığı vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
