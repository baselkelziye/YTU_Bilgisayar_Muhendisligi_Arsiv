# Ders 3 Çalışma Özeti

## Genel Konular

- Böl ve yönet (divide and conquer) algoritma tasarım yaklaşımı
  - Problem, genellikle eşit boyutlu (ama eşit olmak zorunda olmayan) ve aynı türden daha küçük alt problemlere bölünür. Sıralama problemi bölündüğünde alt problemler de yine sıralama problemidir.
  - Bölme işlemi genellikle rekürsif olarak, alt problemler kolayca çözülebilecek kadar küçülene kadar sürdürülür.
  - Üç aşama vardır: böl (divide), yönet ya da fethet (conquer: alt problemleri çöz), birleştir (combine: alt çözümlerden asıl problemin çözümünü kur). Birleştirme her algoritmada gerekmez.
  - Böl ve yönet çözümünün kaba kuvvet (brute force) çözümden daha hızlı olacağının bir garantisi yoktur. Alt problemler birbirinden bağımsız olduğu için paralel hesaplamaya uygundur.
- Böl ve yönet algoritmasının karmaşıklığı
  - Problem $m$ alt probleme bölünüyor ve her birinin boyutu $n/k$ ise, bölme süresi $D(n)$, birleştirme süresi $C(n)$ ile:
    - Küçük $n$ için $T(n)=\Theta(1)$.
    - Diğer durumlarda $T(n)= m\,T(n/k) + D(n) + C(n)$.
- Merge Sort (birleştirmeli sıralama), yukarıdan aşağıya (top-down)
  - Dizi ortadan ikiye bölünür, parçalar rekürsif olarak tek elemanlı dizilere kadar bölünmeye devam eder. Tek elemanlı dizi zaten sıralıdır, bu yüzden yönet aşamasında iş yapılmaz.
  - Bütün iş birleştirme (Merge) aşamasındadır: sıralı iki alt dizi, baştaki elemanları karşılaştırılarak sıralı biçimde tek diziye birleştirilir.
  - Akış diyagramı (ekrandan, 00:20:00): `MergeSort(A, lo, hi)`; `lo < hi` ise `mid ← lo + (hi-lo)/2`, `MergeSort(A, lo, mid)`, `MergeSort(A, mid+1, hi)`, `Merge(A, lo, mid, hi)`. İlk çağrı `MergeSort(A, 1, N)`.
  - Merge için elemanlar önce yardımcı bir `Aux` dizisine kopyalanır, sonra iki parça $i$ ve $j$ indisleriyle karşılaştırılarak `A` dizisine geri yazılır (ekrandan, 00:25:00). Bu yüzden Merge Sort $\Theta(n)$ ek alan ister.
- Merge Sort örnekleri (ekrandan)
  - 8 elemanlı sayı dizisi `8 3 2 9 7 1 5 4`, sonuç `1 2 3 4 5 7 8 9` (00:40:00).
  - Tek sayıda eleman ($n=11$) bölmeyi bozmaz; orta nokta aşağı yuvarlanır (00:30:00).
  - Harf dizisi `M E R G E S O R T E X A M P L E` (16 eleman), sonuç `A E E E E G L M M O P R R S T X` (00:45:00).
- Merge Sort karmaşıklığı
  - Bölme ağacının yüksekliği $\log n$, her seviyede toplam $n$ eleman işlenir, toplam $O(n\log n)$ (ekrandan, 00:50:00).
  - Ayrıntılı sayımda yaklaşık $6n\log n$ dizi erişimi yapılır: her merge seviyesinde $2n$ kopyalama, $2n$ geri taşıma, $2n$ karşılaştırma.
  - Yineleme bağıntısı: $D(n)=\Theta(1)$, yönet $2T(n/2)$, birleştir $\Theta(n)$, yani $T(n)=2T(n/2)+c+n=\Theta(n\log n)$. En iyi, en kötü ve ortalama durumda aynıdır (ekrandan, 00:55:00).
- Aşağıdan yukarıya (bottom-up) Merge Sort
  - Rekürsiyon yoktur. Önce 1-1, sonra 2-2, 4-4, ..., $n/2$-$n/2$ boyutlu parçalar birleştirilir.
  - Dış döngü alt dizi boyutu $s$ için ($s=1,2,4,\dots$), iç döngü alt dizi başlangıcı $i$ için ($i=0, 2s, 4s,\dots$) çalışır; her adımda `Merge(A, i, i+s-1, min(i+s+s-1, n-1))` çağrılır (ekrandan, 01:00:00).
  - $\tfrac12 n\lg n$ ile $6n\lg n$ arası karşılaştırma, $6n\lg n$ dizi erişimi yapar. Top-down'a göre zaman açısından belirgin bir üstünlüğü yoktur.
- Tromino bulmacası
  - $2^n\times 2^n$ boyutlu, bir karesi dolu bir pano L biçimli üçlü karolarla (tromino) döşenir. Pano rekürsif olarak dört çeyreğe bölünür, ortaya dolu kareyi içermeyen üç çeyreğe değen bir L karo konur ve her çeyrek aynı yolla çözülür (ekrandan, 01:10:00).
- Quicksort (hızlı sıralama)
  - 1959'da C. A. R. Hoare tarafından tasarlanmış, 1961'de yayımlanmıştır (ekrandan, 01:30:00).
  - Merge Sort elemanları pozisyonlarına göre bölerken Quicksort değerlerine göre böler. Bir pivot seçilir, dizi pivottan küçükler ve büyükler olarak iki bölüme (partition) ayrılır (divide), bölümler rekürsif olarak aynı işlemden geçirilir (conquer), birleştirme için hiçbir şey yapılmaz (combine).
  - Partition sonunda pivot $a[j]$ son yerindedir; $a[lo..j-1]$ içinde ondan büyük, $a[j+1..hi]$ içinde ondan küçük eleman yoktur (ekrandan, 01:35:00).
  - Merge Sort'tan farklı olarak ek dizi gerekmez, sıralama dizinin kendi üzerinde yapılır.
- Hoare partition (ilk eleman pivot)
  - $i$ soldan sağa pivottan büyük-eşit bir eleman bulana kadar, $j$ sağdan sola pivottan küçük-eşit bir eleman bulana kadar ilerler; ikisi bulunca yer değiştirir. $i \ge j$ olunca son yer değiştirme geri alınır, pivot $A[j]$ ile değiştirilir ve $j$ döndürülür (ekrandan, 01:45:00).
  - Örnek `5 3 1 9 8 2 4 7`: ilk partition sonunda `2 3 1 4 | 5 | 8 9 7` (ekrandan, 01:50:00).
- Son elemanı pivot alan partition ve C kodu
  - `QuickSort(A,p,r)`: `p<r` ise `q=Partition(A,p,r)`, `QuickSort(A,p,q-1)`, `QuickSort(A,q+1,r)` (ekrandan, 01:55:00).
  - Slayttaki C kodu `{8,1,6,4,0,3,9,5}` dizisini en sağdaki elemanı pivot alarak sıralar (ekrandan, 02:10:00).
- Quicksort performans analizi
  - En kötü durum (bölümler tamamen dengesiz, 0 / $n-1$): $T(n)=T(n-1)+T(0)+\Theta(n)=\Theta(n^2)$. İlk ya da son elemanı pivot alan sürümde sıralı dizi verildiğinde oluşur (ekrandan, 02:00:00).
  - En iyi durum (her seferinde tam dengeli): $T(n)=2T(n/2)+n=\Theta(n\log n)$.
  - Ortalama durum en iyi duruma yakındır: 9'a 1 bölünse bile $T(n)\le T(9n/10)+T(n/10)+n=O(n\log n)$ (ekrandan, 02:05:00).
- Pivot seçme stratejileri
  - İlk ya da son eleman (Hoare'nin ilk sürümü), ortadaki eleman, rastgele eleman, üç değerin medyanı (median of three), büyük diziler için beşli grupların medyanı yaklaşımı. Amaç dengeli bölümler elde etmektir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Böl ve yönette alt problemler asıl problemle aynı türdendir
  - Sıralama problemi bölündüğünde yine sıralama problemi çözülür; başka bir probleme geçilmez.
- Rekürsif çağrılarda temel durum (base case) zorunludur
  - Merge Sort'ta `lo < hi`, Quicksort'ta `left < right` koşulu temel durum kontrolüdür.
- Merge Sort'un kalbi birleştirme aşamasıdır
  - Bölme yalnız kendini çağırmaktır, yönet aşamasında iş yoktur; Merge doğrusal zamanda çalışmazsa algoritma eski sıralama algoritmalarından iyi olmaz.
- Merge Sort'un zayıf noktası ek alandır
  - $n$ elemanlı diziyi sıralamak için $\Theta(n)$ boyutlu yardımcı dizi gerekir; çok büyük dizilerde (hocanın örneğiyle 85 milyon kayıt) bu ciddi bir yüktür.
- Quicksort'un bütün işi bölme (partition) aşamasındadır
  - Her partition bir pivotu kesin yerine yerleştirir. Bu yüzden birleştirme gerekmez. Merge Sort'ta durum tam tersidir.
- Quicksort'un $\Theta(n^2)$ olduğu durum
  - Hoca, ilk ya da son elemanı pivot alan sürümde bunun sıralı dizi verildiğinde oluştuğunu, onun dışında çalışma süresinin $n\log n$ mertebesinde kaldığını vurguladı.
  - Ders sonrası not: Hoca en kötü durumun "tek bir durumda", sıralı dizide oluştuğunu söyledi. Sabit (ilk ya da son eleman) pivotla ters sıralı dizi de, büyük olasılıkla bazı partition sürümlerinde bütün elemanları eşit dizi de her adımda dengesiz bölüm üretir ve $\Theta(n^2)$ verir. Genel ifade "her partition tamamen dengesiz olduğunda" biçimindedir.
- Bölümlerin kendi içinde sıralı olması gerekmez
  - Partition yalnız solda pivottan büyük, sağda pivottan küçük eleman kalmamasını garanti eder.

## Kısa Tekrar Notları

- Böl ve yönet: böl, yönet (çöz), birleştir. $T(n)=m\,T(n/k)+D(n)+C(n)$.
- Merge Sort: pozisyona göre ortadan böl, tek elemana kadar in, sıralı parçaları doğrusal zamanda birleştir.
- Merge Sort: $\Theta(n\log n)$ (en iyi, en kötü, ortalama), $\Theta(n)$ ek alan.
- Merge Sort yineleme bağıntısı: $T(n)=2T(n/2)+\Theta(n)$.
- Bottom-up Merge Sort: rekürsiyon yok, 1, 2, 4, 8... boyutlu blokları birleştirir; yine $n\log n$.
- Quicksort: değere (pivota) göre böl, rekürsif olarak bölümleri sırala, birleştirme yok, ek dizi yok.
- Hoare partition: $i$ soldan büyük-eşit, $j$ sağdan küçük-eşit arar, ikisini değiştirir, kesişince pivotu $A[j]$ ile değiştirir.
- Quicksort: en kötü $\Theta(n^2)$ (dengesiz bölüm, sıralı dizi), en iyi $\Theta(n\log n)$, ortalama $O(n\log n)$.
- Pivot seçimi: ilk/son, orta, rastgele, median of three.

## Detaylı Açıklamalar

- Böl ve yönet yaklaşımı
  - Problem $n$ boyutlu ise ortadan ikiye bölünerek $n/2$ boyutlu iki alt problem elde edilir. Her biri ayrı ayrı çözülür ve iki çözüm birleştirilerek asıl problemin çözümü kurulur (ekrandan, 00:10:00). Hoca, "conquer" kelimesinin fethetmek anlamına geldiğini, burada "alt problemi çözmek" anlamında kullanıldığını, yöntemin aslında "böl, yönet, birleştir" diye adlandırılmasının daha doğru olacağını söyledi. Adın, bir bütünü küçük ve yönetilebilir parçalara bölerek denetleme anlamındaki "böl ve yönet" deyiminden geldiğini belirtti.
- Merge Sort'un akışı
  - 8 elemanlı bir dizi önce 4-4, sonra 2-2-2-2, sonra 8 tane tek elemanlı diziye bölünür. Tek elemanlı dizi sıralı olduğu için yönet aşamasında iş yoktur. Sonra birler ikilere, ikiler dörtlere, dörtler sekize birleştirilir.
  - Merge Sort çağrıları her zaman önce solu işler: `MergeSort(A,1,8)` önce `MergeSort(A,1,4)`, o da `MergeSort(A,1,2)` ve `MergeSort(A,1,1)` çağırır. Sol tamamen bitince sağ yarıya geçilir. Hoca bunu "solun solunun solu" diye anlattı.
  - Merge adımında iki sıralı parçanın başındaki elemanlar karşılaştırılır, küçük olan çıktıya yazılır ve o parçanın indisi ilerler. Bir parça bitince diğerinde kalanlar olduğu gibi kopyalanır. Örneğin `1 3` ile `2 8` birleşirken: 1, sonra 2, sonra 3 yazılır; sol parça bitince 8 kopyalanır ve `1 2 3 8` elde edilir (ekrandan, 00:25:00).
  - Kalan elemanları kopyalama kontrolünden kaçınmak için iki alt dizinin sonuna birer "sonsuz" (ör. en büyük tamsayı) değer konabilir. Bu durumda karşılaştırmalar kalan elemanları kendiliğinden doğru sırada alır.
- Merge karmaşıklığı
  - İki parçanın toplam eleman sayısı $n$ ise Merge en fazla $n$ atama ve karşılaştırma yapar. Bu yüzden $\Theta(n)$'dir. Bölme ağacının $\log n$ seviyesi olduğu için toplam $n\log n$ olur.
  - Slayttaki sayım (ekrandan, 00:50:00): $N=2^n$ elemanlı dizide $k$. seviyede $2^k$ alt dizi vardır ve her birinin uzunluğu $2^{n-k}$'dir. Seviye başına $2^k\cdot 2^{n-k}=2^n$ işlem yapılır. $n=\log N$ seviye olduğu için toplam $n\cdot 2^n = N\log N$ olur.
- Bottom-up Merge Sort
  - Dizi sanki önceden tek elemanlı parçalara bölünmüş gibi düşünülür. `s=1` iken komşu tek elemanlar, `s=2` iken komşu ikililer, `s=4` iken dörtlüler birleştirilir. Son parça tam boyda değilse `min(i+s+s-1, n-1)` ile taşma önlenir.
  - `MERGESORTEXAMPLE` örneğinde (ekrandan, 01:05:00): `s=2` sonunda `EGMR EORS AETX ELMP`, `s=4` sonunda `EEGMORRS AEELMPTX`, `s=8` sonunda `AEEEEGLMMOPRRSTX`.
- Quicksort partition mantığı
  - Pivotun solundaki bölümde pivottan büyük, sağındaki bölümde pivottan küçük eleman kalmayacak biçimde elemanlar yer değiştirir. Soldan tarayan $i$ "yanlış tarafta" duran büyük bir eleman, sağdan tarayan $j$ yanlış tarafta duran küçük bir eleman bulduğunda bu iki "düzensiz" eleman yer değiştirir. $i$ ile $j$ kesiştiği nokta pivotun son yeridir.
  - Bir pivot yerine oturduğunda, sol ve sağ bölümler bağımsız olarak aynı yöntemle sıralanır. Her adımda en az bir eleman kesin yerini bulduğu için sonunda bütün dizi sıralanır.
- Quicksort analizi
  - Dengeli bölümlerde Quicksort Merge Sort kadar hızlıdır ve ek alan gerekmez. Tamamen dengesiz bölümlerde ise her adımda yalnız bir eleman ayrılır ve süre insertion sort gibi $n^2$ mertebesine çıkar.
  - Hoca 9'a 1 bölmenin bile $O(n\log n)$ verdiğini göstererek ortalama durumun en iyi duruma yakın olduğunu anlattı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
