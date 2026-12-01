# Ders 20 Çalışma Özeti

## Genel Konular

- Özyinelemeli düşünme (recursive thinking)
  - Özyinelemenin en büyük avantajı daha az kod yazılmasıdır; karmaşık problemler kısa ve anlaşılır biçimde çözülür.
  - Dezavantajı fonksiyon çağrısı ek yüküdür (function call overhead). Zaman karmaşıklığı yüksek işlerde bu yük önemlidir.
  - Özyinelemeli bir fonksiyonun iki zorunlu öğesi vardır: fonksiyonun kendini çağırması (self-function call) ve durma noktası (base point / base case).
  - Durma noktası yoksa çağrılar sonsuza kadar sürer, yığıt taşar (stack overflow) ve program segmentation fault ile çöker.
  - Problemler iteratif (döngü ile) ya da özyinelemeli (kendini çağırma ile) çözülebilir.
- Faktöryel fonksiyonu
  - İlk yazımda taban durum `n == 1` için `return n;`, diğer durumda `n * fact(n-1)` döndürülür; `return` unutulursa ara sonuçlar yukarı taşınamaz.
  - `fact(0) = 1` olduğu için taban durum `n == 0` ya da `n == 1` iken 1 döndürecek biçimde düzeltildi.
  - Fonksiyon negatif sayılar için çalışmaz.
- Özyinelemeli palindrom denetimi
  - Bir kelime tersten okunduğunda aynıysa palindromdur (örnek: kabak).
  - `isPalindrome(kelime, start, end)`: `start > end` ise 1 döndürür (taban durum); uçtaki harfler eşitse `start+1`, `end-1` ile kendini çağırır; değilse 0 döndürür.
  - Alıştırma olarak bir sayının (örnek: 2002) palindrom olup olmadığını bulan fonksiyon önerildi.
- Böl ve yönet (divide and conquer)
  - Problem alt problemlere bölünür, alt problemler çözülür, gerekiyorsa çözümler birleştirilerek ana probleme ulaşılır.
  - Genelde ikiye bölünür ama bu zorunlu değildir; bazen üç ya da daha fazla parçaya bölünebilir.
  - İkili arama gibi yalnız bir tarafla devam eden yaklaşıma azalt ve yönet (decrease and conquer) denir.
- Merge sort
  - Dizi ortadan ikiye bölünür, tek eleman kalana kadar bölme sürer (taban durum), sonra iki sıralı dizinin birleştirilmesi (merge) ile yukarı doğru çıkılır.
  - Zaman karmaşıklığı en iyi, ortalama ve en kötü durumda $O(n \log n)$; ek alan karmaşıklığı $O(n)$.
  - Bölmede iş yapılmaz, asıl iş birleştirmededir.
- Prim ve Kruskal karşılaştırması
  - Prim herhangi bir düğümden başlar, bir düğümü birden çok kez ziyaret eder, öncelik kuyruğu kullanır, yoğun (dense) graflarda ve bağlı graflarda kullanılır, gerçeklemesi daha zordur.
  - Kruskal en küçük ağırlıklı kenardan başlar, her düğümden bir kez geçer, ayrık kümeler (disjoint set) kullanır, seyrek (sparse) graflarda ve ormanlarda (forest) da çalışır, gerçeklemesi daha kolaydır.
- Öncelik kuyruğu ile Prim algoritması
  - Seçilen düğümün komşu kenarları öncelik kuyruğuna eklenir, her adımda en küçük ağırlıklı kenar çıkarılır.
- Quicksort
  - Bir pivot seçilir; pivottan küçükler sola, büyükler sağa yerleştirilir ve pivot kendi kesin yerine oturur. Sonra iki taraf ayrı ayrı sıralanır.
  - İki gösterge (pointer) kullanılır: biri pivottan büyük, diğeri pivottan küçük elemanı arar; ikisi bulununca yer değiştirilir.
  - En iyi ve ortalama durum $O(n \log n)$, en kötü durum $O(n^2)$ (örneğin sıralı dizide ilk eleman pivot seçilirse).
  - Pivot seçimi önemlidir; ilk, son ve orta elemanın medyanını seçmek akıllıca bir yöntemdir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Özyinelemeli fonksiyon mutlaka kendini çağırmalıdır
  - Hoca birçok öğrenci kodunda "özyinelemeli" denilen fonksiyonun kendini çağırmadığını, bu durumda zaten özyineleme olmadığını vurguladı.
- Durma noktası zorunludur
  - Taban durum yazılmazsa sonsuz çağrı yığıt taşmasına yol açar.
- Özyinelemeli çağrıda `return` unutulmamalıdır
  - Faktöryel örneğinde `return` yazılmazsa dönen değer üst çağrıya aktarılamaz.
- Merge sort ile quicksort yaklaşımları birbirinin tersidir
  - Merge sort hep ortadan böler, işi birleştirirken yapar; quicksort işi bölerken (pivota göre yerleştirirken) yapar, birleştirirken iş yapmaz.
- Merge sortun alan maliyeti
  - Ek dizi gerektirdiği için alan karmaşıklığı $O(n)$'dir; çok büyük $n$ ve kısıtlı bellekte uygun olmayabilir.
- Quicksortun en kötü durumu
  - Sıralı ya da sıralıya yakın dizide uç eleman pivot seçilirse her turda yaklaşık $n$ karşılaştırma yapılır ve karmaşıklık $O(n^2)$ olur.
- Prim algoritmasının karmaşıklığı
  - Hoca karmaşıklığı tahtada önce yanlış parantezle yazdı, sonra $O(E + V \log V)$ olarak düzeltti ve "bu çok önemli" dedi.

## Kısa Tekrar Notları

- Özyineleme: az kod, ama çağrı ek yükü var.
- İki şart: kendini çağırma + taban durum. Taban durum yoksa stack overflow / segmentation fault.
- Faktöryel: `n == 0 || n == 1` ise 1, değilse `n * fact(n-1)`; negatif girişte çalışmaz.
- Palindrom: `start > end` ise 1; uçlar eşitse `isPalindrome(kelime, start+1, end-1)`; değilse 0.
- Böl ve yönet: böl, çöz, birleştir. Azalt ve yönet: bir tarafla devam et (ikili arama).
- Merge sort: $O(n \log n)$ her durumda, $O(n)$ ek alan; $\log n$ bölme seviyesi, her seviyede $n$ birleştirme işi.
- Prim: herhangi bir düğüm, öncelik kuyruğu, yoğun ve bağlı graf, $O(E + V \log V)$.
- Kruskal: en küçük kenar, ayrık kümeler, seyrek graf ve orman, $O(E \log V)$.
- Quicksort: pivot kendi yerine oturur; en iyi/ortalama $O(n \log n)$, en kötü $O(n^2)$.
- İyi pivot: ilk, orta ve son elemanın medyanı.

## Detaylı Açıklamalar

- **Özyinelemeli düşünme.** Bir problemi kendisinin daha küçük bir örneğine indirgeyerek çözmeye özyinelemeli düşünme denir. Kod kısalır ve çözüm basitleşir; ancak her çağrı yığıtta yeni bir çerçeve açtığı için ek yük oluşur. Fonksiyon kendini çağırmalı ve bir durma noktasına ulaşmalıdır. Durma noktası olmayan bir fonksiyon yığıtı doldurur ve stack overflow sonucu segmentation fault alınır.

- **Faktöryel.** Tahtada yazılan ilk sürüm şuydu (ekrandan, 01:55:00):

  ```c
  int fact(int n) {
      if (n == 1)
          return n;
      else
          return n * fact(n - 1);
  }
  ```

  `fact(5)` çağrısı `fact(4)`, `fact(3)`, `fact(2)`, `fact(1)` diye aşağı iner; `fact(1)` 1 döndürür ve değerler yukarı doğru çarpılarak $5! = 120$ elde edilir. Bir öğrenci `fact(0)` durumunun ele alınmadığını belirtti; taban durum `n == 0` ya da `n == 1` iken 1 döndürecek biçimde güncellendi. Negatif girişler için fonksiyon yine çalışmaz.

- **Palindrom.** Tahtada yazılan fonksiyon (ekrandan, 02:20:00):

  ```c
  int isPalindrome(char kelime[], int start, int end) {
      if (start > end)              /* base case */
          return 1;
      else if (kelime[start] == kelime[end])
          return isPalindrome(kelime, start + 1, end - 1);
      else
          return 0;
  }
  ```

  "kabak" için çağrılar (0,4), (1,3), (2,2), (3,2) olur; son çağrıda `start > end` olduğu için 1 döner. "kedi" için ilk çağrıda `k` ile `i` farklı olduğundan 0 döner.

- **Merge sort.** Sözde kod (ekrandan, 00:10:00 ve 00:15:00):

  ```text
  MergeSort(A[0..n-1])
    if n > 1
      copy A[0..⌊n/2⌋-1] to B[0..⌊n/2⌋-1]
      copy A[⌊n/2⌋..n-1] to C[0..⌈n/2⌉-1]
      MergeSort(B[0..⌊n/2⌋-1])
      MergeSort(C[0..⌈n/2⌉-1])
      Merge(B, C, A)

  Merge(B[0..p-1], C[0..q-1], A[0..p+q-1])
    i ← 0; j ← 0; k ← 0
    while i < p and j < q do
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

  5, 7, 3, 2, 1, 6, 4, 8 dizisi (5 7 3 2 | 1 6 4 8), (5 7 | 3 2 | 1 6 | 4 8) ve tek elemanlara bölünür; sonra (5 7), (2 3), (1 6), (4 8); ardından (2 3 5 7), (1 4 6 8) ve en sonunda 1 2 3 4 5 6 7 8 elde edilir (ekrandan, 02:35:00). 8 elemanı tek elemana indirmek 3 adım ($\log_2 8$) sürer; her seviyede birleştirme en kötü $n$ karşılaştırma ister, bu yüzden toplam $O(n \log n)$'dir.

- **Prim ve Kruskal.** Tahtadaki karşılaştırma tablosu (ekrandan, 00:35:00):

  | Prim | Kruskal |
  |---|---|
  | Herhangi bir düğümden başlar | En küçük ağırlıklı kenardan başlar |
  | Bir düğümü birden çok kez dolaşır | Her düğümden bir kez geçer |
  | $O(E + V \log V)$ | $O(E \log V)$ |
  | Yoğun graf | Seyrek graf |
  | Bağlı graf | Orman (forest) |
  | Gerçeklemesi daha zor | Gerçeklemesi daha kolay |
  | Öncelik kuyruğu | Ayrık kümeler |

  Kruskal'da her kenar geldiğinde iki ayrık küme birleştirilir; bir dizide her düğümün küme etiketi tutulur ve birleşmede bir tarafın etiketleri diğerininkiyle değiştirilir. Prim'in gerçek hayat örnekleri olarak canlı yayın paketlerinin dinleyicilere en kısa yoldan dağıtılması ve bir telefon şirketinin optik kablo döşeme maliyetini en aza indirmesi verildi.

- **Öncelik kuyruklu Prim örneği** (ekrandan, 01:00:00). Kenarlar: A-B 2, A-C 3, A-D 7, B-C 6, B-G 4, C-E 1, C-F 8, D-E 5, E-F 4, F-G 2. A'dan başlanır; seçilen kenarlar sırasıyla A-B 2, A-C 3, C-E 1, B-G 4, G-F 2, E-D 5'tir; toplam ağırlık 17'dir (python ile doğrulandı).

- **Quicksort.** Son eleman pivot iken 8, 7, 6, 1, 0, 9, 2 dizisi (pivot 2) 1, 0, 2, 8, 7, 9, 6 olur (ekrandan, 01:05:00). İlk eleman pivot iken 5, 3, 1, 9, 8, 2, 4, 7 dizisinde önce 9 ile 4, sonra 8 ile 2 yer değiştirir, i ile j geçince pivot j'deki 2 ile değişir ve 2, 3, 1, 4, 5, 8, 9, 7 elde edilir; iki taraf da aynı yolla sıralanır (ekrandan, 01:15:00). Sıralı dizide ilk eleman pivot olunca hiç değişim olmaz, her turda bir eleman ayrılır ve $O(n^2)$ olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
