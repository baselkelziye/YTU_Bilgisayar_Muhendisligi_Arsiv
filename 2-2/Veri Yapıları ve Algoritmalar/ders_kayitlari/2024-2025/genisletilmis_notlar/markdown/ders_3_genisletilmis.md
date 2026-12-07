# Ders 3 Genişletilmiş Notu: Böl ve Yönet: Merge Sort ve Quicksort

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Böl ve Yönet Yaklaşımı
- 2. Böl ve Yönet Algoritmalarının Karmaşıklığı
- 3. Merge Sort: Fikir ve Akış
- 4. Merge Algoritması
- 5. Merge Sort Örnekleri
- 6. Merge Sort Karmaşıklık Analizi
- 7. Aşağıdan Yukarıya (Bottom-Up) Merge Sort
- 8. Tromino Bulmacası
- 9. Quicksort: Fikir
- 10. Hoare Partition
- 11. Son Elemanı Pivot Alan Partition ve C Kodu
- 12. Quicksort Performans Analizi
- 13. Pivot Seçme Stratejileri
- Örnek Sorular
- Dersin Toparlaması

## 1. Böl ve Yönet Yaklaşımı

Dersin konusu böl ve yönet (divide and conquer) algoritma tasarım yaklaşımıdır. Böl ve yönet de bir problemi çözmek için algoritmik bir çözüm geliştirmektir, ama bunun belirli bir yolu ve tekniği vardır. Problem genellikle eşit boyutlu, daha küçük alt parçalara ayrılır. Eşit boyut zorunlu değildir, ama böl ve yönet algoritmalarının çoğunda problem eşit boyutlu parçalara bölünür.

Yaklaşımın en önemli özelliği, alt problemlerin asıl problemle aynı türden olmasıdır. Bölünen problem başka bir probleme dönüşmez. Sıralama yapılıyorsa, küçültülen alt problemlerde de yine sıralama yapılır.

Yaklaşımın üç aşaması vardır:

- **Böl (divide):** Problem, genellikle rekürsif olarak, daha küçük alt problemlere bölünür. Bölme işlemi, alt problemler daha fazla bölünemeyecek ya da kolayca çözülebilecek kadar küçülene kadar sürer.
- **Yönet (conquer):** Küçük alt problemler çözülür. Küçük oldukları için daha kolay çözülürler.
- **Birleştir (combine):** Gerektiğinde alt problemlerin çözümleri bir araya getirilerek asıl problemin nihai çözümü oluşturulur.

Görsel olarak (ekrandan, 00:10:00): $n$ boyutlu problem ortadan ikiye bölünür ve $n/2$ boyutlu iki alt problem elde edilir. Soldaki alt problemin çözümü ve sağdaki alt problemin çözümü ayrı ayrı bulunur, sonra bir birleştirme işlemiyle (slayttaki $\oplus$ işareti) asıl problemin çözümü elde edilir.

Hoca "conquer" kelimesinin fethetmek anlamına geldiğini, burada "alt problemi çözmek" anlamında kullanıldığını söyledi. Yöntemi "böl, yönet, birleştir" diye adlandırmanın daha doğru olacağını belirtti. Adın kaynağı, büyük bir bütünü küçük ve yönetilebilir parçalara bölerek denetleme stratejisi olan "böl ve yönet" deyimidir; algoritmada da problem bölünerek yönetilir, sonra birleştirilir.

Böl ve yönet ile tasarlanan bir çözümün, ilk akla gelen kaba kuvvet (brute force) çözümden, örneğin bubble sort gibi körlemesine bir sıralamadan, daha hızlı olacağının bir garantisi yoktur. Ancak alt problemler birbirinden bağımsız çözüldüğü için bu yaklaşım paralel hesaplamaya uygundur.

## 2. Böl ve Yönet Algoritmalarının Karmaşıklığı

Örneklere geçmeden önce bir böl ve yönet algoritmasının karmaşıklığının nasıl yazılacağı gösterildi. Problem $m$ tane alt probleme bölünsün ve her alt problemin boyutu $n/k$ olsun. Üç zaman bileşeni vardır:

- $D(n)$: bölme (divide) süresi, örneğin rekürsif çağrıları hazırlamak için gereken süre.
- Yönet süresi: $m$ tane $n/k$ boyutlu alt problemin çözümü, yani $m\,T(n/k)$.
- $C(n)$: birleştirme (combine) süresi.

Küçük boyutlar için bu bileşenler göz ardı edilir ve süre sabit kabul edilir. Gerçek hayattaki büyük boyutlar için ise üç bileşen toplanır:

$$
T(n) =
\begin{cases}
\Theta(1), & n \text{ küçükse} \\
m\,T(n/k) + D(n) + C(n), & \text{diğer durumlarda}
\end{cases}
$$

Böylece bölme, yönetme ve birleştirme sürelerinin toplamı olarak herhangi bir böl ve yönet algoritmasının karmaşıklığı hesaplanabilir.

## 3. Merge Sort: Fikir ve Akış

### 3.1 Sıralamayı böl ve yönet ile çözmek

Daha önceki derslerde bubble sort, selection sort ve insertion sort gibi karşılaştırma ve yer değiştirmeyle çalışan sıralama algoritmaları görülmüştü. Şimdi aynı problem böl ve yönet yaklaşımıyla çözülüyor ve bunun zaman açısından bir kazanç getirip getirmediğine bakılıyor.

Slayttaki problem tanımı (ekrandan, 00:15:00):

- Elimizde $A[0..n-1]$ dizisi var. Bu diziyi böl ve yönet ile sıralayabilir miyiz?
- Diziyi ikiye böl, her parçayı kendi içinde sırala. Rekürsif olarak parçaları kendi içinde ikiye bölmeye devam et (Algorithm MergeSort).
- Tek elemanlık parçalar zaten sıralı demektir.
- Sonra her sıralı alt-alt parçayı sıralı olarak birleştir. Parçalar birleştikçe onları da sıralı olarak birleştir (Algorithm Merge).

Diziyi bölmenin en kolay yolu ikiye bölmektir. Ama yalnız bir kez ikiye bölmek yetmez. 8 elemanlı bir dizi 4-4 diye bölündüğünde parçalarda hâlâ 4 eleman vardır; bunlar kendi başına kolayca çözülecek durumda değildir. Bu yüzden parçalar rekürsif olarak bölünmeye devam eder: 4'lükler 2-2 olur. İki elemanlı bir diziyi sıralamak bir `if` gerektirir, hâlâ hiç iş yapmadan çözülen bir problem değildir. Bir kez daha bölünür ve sonunda 8 tane tek elemanlı dizi elde edilir. Tek elemanlı dizi zaten sıralıdır, yani yönet aşamasında hiçbir şey yapılmaz.

Bölmeye, her parça hiçbir şey yapmadan yönetilebilir hâle gelene kadar devam edilir.

Sonra her sıralı küçük parça birleştirilir: birler ikilere, ikiler dörtlere, dörtler tek parça sekize birleşir. Merge Sort'un asıl işi buradadır. Bu birleştirme zaman açısından verimli yapılmazsa daha önce öğrenilen sıralama algoritmalarından daha iyi bir sonuç elde edilmez. Bu yüzden ayrı bir Merge algoritmasına ihtiyaç vardır; bu kısım tamamen birleştirme (combine) aşamasıdır.

### 3.2 Top-Down MergeSort akış diyagramı

Slayttaki akış diyagramı (ekrandan, 00:20:00):

```text
MergeSort(A, lo, hi)                 İlk çağrı: MergeSort(A, 1, N)
  lo < hi ?   (temel durum kontrolü)
    hayır -> Stop
    evet  -> mid <- lo + (hi - lo) / 2
             MergeSort(A, lo, mid)
             MergeSort(A, mid+1, hi)
             Merge(A, lo, mid, hi)
             -> Stop
```

Fonksiyonun adı akış diyagramında üstte, parametreleri altta yazılır. Merge Sort diziyi, alt indisi (`lo`) ve üst indisi (`hi`) alır. $n$ elemanlı diziyi sıralamak için ilk çağrı `MergeSort(A, 1, n)` olur. Fonksiyon kendini arka arkaya iki kez çağırır.

Önceki derste söylendiği gibi özyinelemeli çağrıların mutlaka bir temel durumu olmalıdır. Burada temel durum kontrolü `lo < hi` koşuludur. Küçük indis büyük indisten küçük olduğu sürece bölmeye devam edilir; koşul bozulduğunda algoritma hiçbir şey yapmadan çıkar.

Her seferinde bir orta nokta (`mid`) bulunur. Slayttaki formül `mid ← lo + (hi - lo)/2` biçimindedir.

Çağrıların sırası: `MergeSort(A,1,8)` önce `MergeSort(A,1,4)` çağırır. Orada `1 < 4` olduğu için `mid = 2` bulunur ve `MergeSort(A,1,2)` çağrılır. Onun içinde `mid = 1` olur ve `MergeSort(A,1,1)` çağrılır; bu çağrı temel durumdan hemen döner. Böylece önce en soldaki parça işlenir, sonra `mid+1`'den `hi`'ye olan kısım çağrılır. Sol yarı bitince sağ yarıya (5-8) geçilir. Rekürsif çağrılar bittiği noktada birleştirme başlar. Merge'ün dizi, alt indis, orta indis ve üst indisi bilmesi gerekir, çünkü hangi iki parçanın birleştirileceğini bu üç indis belirler.

> **Ders sonrası not:** Hoca orta noktayı sözlü olarak "low artı high artı low bölü 2" diye okudu; slayttaki doğru formül $mid = lo + (hi-lo)/2$'dir (ekrandan, 00:20:00).

## 4. Merge Algoritması

### 4.1 Akış diyagramı

Slayttaki Merge akış diyagramı (ekrandan, 00:25:00):

```text
Merge(A, lo, mid, hi)
  i <- lo
  j <- mid + 1
  k <- lo .. hi:      Aux[k] <- A[k]          (kopyalama döngüsü)
  k <- lo .. hi:                              (birleştirme döngüsü)
    i > mid ?     evet -> A[k] <- Aux[j], j <- j+1
    değilse j > hi ?   evet -> A[k] <- Aux[i], i <- i+1
    değilse Aux[j] < Aux[i] ?
                  evet  -> A[k] <- Aux[j], j <- j+1
                  hayır -> A[k] <- Aux[i], i <- i+1
  -> A döner, Stop
```

> **Ders sonrası not:** Slayttaki son karşılaştırma dalının "evet" kutusunda `A[k] ← A[j]` yazıyor; diğer dallarla tutarlı olan ve doğru olan, büyük olasılıkla, `A[k] ← Aux[j]` ifadesidir. Değerler `A` üzerine yazıldıkça değiştiği için karşılaştırma ve kopyalama `Aux` üzerinden yapılmalıdır (ekrandan, 00:25:00).

### 4.2 Neden yardımcı dizi gerekiyor?

Merge önce `lo`'dan `hi`'ye kadar olan elemanları `Aux` adlı harici bir diziye kopyalar. Birleştirme sonucu orijinal dizinin üzerine yazıldığı için değerler kopyalanmazsa kaybolur. En üst seviyede `lo..hi` aralığı bütün dizi olduğu için `Aux` dizisinin $n$ elemanlı olması gerekir. Hoca slayta "$\Theta(n)$ yer!" diye not düştü (ekrandan, 00:25:00).

> **Hocanın vurgusu:** Merge Sort'un zayıf noktası budur. $n$ elemanlı bir diziyi sıralamak için $\Theta(n)$ ek alana ihtiyaç vardır. Bin elemanda sorun olmaz, ama 85 milyon kayıtlık bir diziyi sıralarken 85 milyonluk ek bir diziye ihtiyaç duyulur.

### 4.3 Birleştirmenin işleyişi

Sol parça için bir $i$, sağ parça için bir $j$ indisi tutulur. Her adımda $i$ ve $j$'nin gösterdiği elemanlar karşılaştırılır, küçük olan çıktıya yazılır ve o parçanın indisi bir artırılır. Bir parça biterse diğer parçada kalan elemanlar olduğu gibi kopyalanır.

Slayttaki küçük örnek (ekrandan, 00:25:00): `lo` ile `mid` arasında `1 3`, `mid+1` ile `hi` arasında `2 8` parçaları vardır.

- 1 ile 2 karşılaştırılır: 1 küçük, 1 yazılır, $i$ ilerler.
- 3 ile 2 karşılaştırılır: 2 küçük, 2 yazılır, $j$ ilerler.
- 3 ile 8 karşılaştırılır: 3 küçük, 3 yazılır, $i$ ilerler ve sol parça biter.
- Sağda kalan 8 kopyalanır. Sonuç: `1 2 3 8`.

Bu iki parça da daha önceki adımda tek elemanlılardan oluşmuştur: `3` ve `1` birleşip `1 3`, `2` ve `8` birleşip `2 8` olmuştur.

### 4.4 Levitin'in sözde kodu

Hoca bir kaynaktan (kitaptan) aldığı, $0..n-1$ indisli bir sözde kodu da gösterdi (ekrandan, 00:35:00). Algoritmalarda genellikle $1..n$ yazıldığını, ama kitap C gerçeklemesine yakın olduğu için $0..n-1$ kullandığını ve bunu değiştirmediğini söyledi:

```text
ALGORITHM Mergesort(A[0..n-1])
//Sorts array A[0..n-1] by recursive mergesort
//Input: An array A[0..n-1] of orderable elements
//Output: Array A[0..n-1] sorted in nondecreasing order
if n > 1
  copy A[0..n/2-1] to B[0..n/2-1]
  copy A[n/2..n-1] to C[0..n/2-1]
  Mergesort(B[0..n/2-1])
  Mergesort(C[0..n/2-1])
  Merge(B, C, A)
```

Burada `if n > 1` temel durum kontrolüdür. Kopyalama işlemi akış diyagramındaki gibi Merge'ün içinde değil, dışında yapılır; hoca bunun sorun olmadığını, toplam ek alanın yine aynı kalacağını söyledi. Önce sol parça, sonra sağ parça kendini çağırır ve en sonunda iki parça orijinal `A` dizisine birleştirilir.

Bu kitaptaki Merge sözde kodu, iki parça için birer indis ($i$, $j$) ve çıktı için bir indis ($k$) tutar. Her iki parçada da eleman kaldığı sürece $i$. ve $j$. elemanları karşılaştırır, küçüğü çıktıya yazar, ilgili indisi ve $k$'yı artırır. Döngü bitince hangi parça bitmişse diğerinin kalanını olduğu gibi kopyalar. <!-- BELİRSİZ: Merge sözde kodunun slayttaki tam metni karelerde yok; yalnız altyazıdaki anlatımdan aktarıldı. -->

> **Hocanın vurgusu:** Merge Sort'un kalbi bölme tarafında değildir. Bölme yalnız kendini rekürsif olarak çağırmaktır, yönet tarafında da iş yoktur çünkü tek elemanlı diziler zaten sıralıdır. Bütün iş birleştirmededir.

### 4.5 Merge'ün karmaşıklığı

Sol parçada yaklaşık $n/2$, sağ parçada yaklaşık $n/2$ eleman varsa, Merge toplamda en fazla $n$ atama yapar. Örneğin `1 3` ile `2 4` birleşirken döngüde yalnız 3 atama yapılır (1, 2, 3), sol parça bitince 4 doğrudan kopyalanır. İlerleyen seviyelerde 8, 16, 32, 64 elemanlı alt diziler birleşirken de kalan elemanlar hiçbir karşılaştırma yapılmadan kopyalanır. Hiçbir durumda eleman sayısından fazla karşılaştırma ve atama yapılmadığı için Merge $\Theta(n)$'dir.

Kalan elemanları kopyalama kontrolünü ortadan kaldırmak için bir hile de anlatıldı: alt diziler oluşturulurken her birinin sonuna "sonsuz" (en büyük tamsayı gibi) bir değer konur. Her eleman bu değerden küçük olacağı için, bir parça bittiğinde karşılaştırmalar kalan elemanları kendiliğinden diğer parçadan alır.

## 5. Merge Sort Örnekleri

### 5.1 8 elemanlı örnek (5 2 4 7 1 3 2 6)

Hoca 8 elemanlı bir diziyi anlattı (anlatım altyazıdan, 00:26:47). Dizi önce tek elemanlılara bölünür, sonra:

- `5` ve `2` birleşip `2 5` olur. Üzerine yazıldığı için `5 2` önce yardımcı diziye kopyalanmalıdır.
- `4 7`, `1 3`, `2 6` ikilileri oluşur.
- Sol dörtlü: `2 5` ile `4 7` birleşir: 2; 4 mü 5 mi, 4; 5 mi 7 mi, 5; kalan 7. Sonuç `2 4 5 7`.
- Sağ dörtlü aynı şekilde `1 2 3 6` olur.
- Son birleştirme: 1; 2 mi 2 mi (uygulamaya bağlı, burada soldaki); 4 mü 2 mi, 2; 4 mü 3 mü, 3; 4 mü 6 mı, 4; 5 mi 6 mı, 5; 7 mi 6 mı, 6; kalan 7. Sonuç `1 2 2 3 4 5 6 7`.

Python ile aynı birleştirme sırası doğrulandı. <!-- BELİRSİZ: Bu örneğin slaytı karelerde yok; başlangıç dizisi altyazıdaki birleştirme adımlarından kuruldu. -->

### 5.2 Tek sayıda eleman: n = 11

Eleman sayısı tek olduğunda çok bir şey değişmez; orta nokta aşağı yuvarlanır. Slayttaki dizi (ekrandan, 00:30:00):

| Seviye | Parçalar |
| --- | --- |
| Başlangıç | `4 7 2 6 1 4 7 3 5 2 6` |
| 1. merge | `4 7` · `2` · `1 6` · `4` · `3 7` · `5` · `2 6` |
| 2. merge | `2 4 7` · `1 4 6` · `3 5 7` · `2 6` |
| 3. merge | `1 2 4 4 6 7` · `2 3 5 6 7` |
| Sıralı dizi | `1 2 2 3 4 4 5 6 6 7 7` |

İlk bölmede dizi 6 ve 5 elemanlı iki parçaya ayrılır. Bazı parçalarda bir eleman tek kalır ve bir üst seviyeye olduğu gibi çıkar; örneğin `4 7` birleşir ama yanındaki `2` tek olduğu için aynen yukarı gelir, sonra `2 4 7` üçlüsü oluşur. Tek sayı olması herhangi bir sorun yaratmaz.

### 5.3 Harflerle örnek ve kararlılık

Sıralanan şeylerin sayı olması gerekmez; harfler ve semboller de aynı şekilde sıralanır. Hoca harf kullanmayı, birleştirmede eşit elemanlardan hangisinin (soldakinin mi sağdakinin mi) önce alındığını göstermek için tercih ettiğini söyledi. Bir harf örneğinde (yaklaşık 00:31:13) son birleştirmede soldaki ve sağdaki parçada aynı harfler (E, R) karşılaştırıldığında soldakine öncelik verildiği gösterildi. <!-- BELİRSİZ: Bu ilk harf örneğinin slaytı karelerde yok; altyazıdaki harf dizisi Whisper nedeniyle tam okunamıyor. -->

### 5.4 Merge Sort Örnek-1: 8 3 2 9 7 1 5 4

Slayttaki ağaç (ekrandan, 00:40:00):

```text
                 8 3 2 9 7 1 5 4
          8 3 2 9                7 1 5 4
       8 3       2 9          7 1       5 4
      8   3     2   9        7   1     5   4
       3 8       2 9          1 7       4 5
          2 3 8 9                1 4 5 7
                 1 2 3 4 5 7 8 9
```

Çağrı sırası önce sol tarafı işler: `8 3 2 9`, sonra `8 3`, sonra `8` ve `3`. Sol bitince `7 1 5 4` bölünür. Bölme bittiğinde yönet de bitmiş olur, çünkü bütün parçalar tek elemanlıdır. Birleştirme:

- 8 mi 3 mü: 3, sonra kalan 8 → `3 8`. 2 mi 9 mu: 2, kalan 9 → `2 9`. 7 mi 1 mi: 1, kalan 7 → `1 7`. 5 mi 4 mü: 4, kalan 5 → `4 5`.
- `3 8` ile `2 9`: 3 mü 2 mi, 2; 3 mü 9 mu, 3; 8 mi 9 mu, 8; kalan 9 → `2 3 8 9`.
- `1 7` ile `4 5`: 1; 7 mi 4 mü, 4; 7 mi 5 mi, 5; kalan 7 → `1 4 5 7`.
- `2 3 8 9` ile `1 4 5 7`: 1; 2; 3; 8 mi 4 mü, 4; 8 mi 5 mi, 5; 8 mi 7 mi, 7; sağ bitti, kalan `8 9` kopyalanır → `1 2 3 4 5 7 8 9`.

### 5.5 Merge Sort Örnek-2: MERGESORTEXAMPLE

16 elemanlı `M E R G E S O R T E X A M P L E` dizisi (indisler 0-15) sıralanır (ekrandan, 00:45:00). Sol yarıda sırasıyla `E M`, `G R`, `E G M R`, `E S`, `O R`, `E O R S` ve `E E G M O R R S` oluşur. Sağ yarıda slayttaki satırlar şöyledir:

| Adım | Birleşen aralık | Sonuç |
| --- | --- | --- |
| 8 | 8-9 | `E T` |
| 9 | 10-11 | `A X` |
| 10 | 8-11 | `A E T X` |
| 11 | 12-13 | `M P` |
| 12 | 14-15 | `E L` |
| 13 | 12-15 | `E L M P` |
| 14 | 8-15 | `A E E L M P T X` |
| Son | 0-15 | `A E E E E G L M M O P R R S T X` |

Hoca bu örnekte birleştirme sırasını "solun solu, solun sağının solu, solun sağının sağı" diye takip etti. Son adımda 8'er elemanlı iki dizi birleşir. Sol yarı tükenince sağda kalan `T X` doğrudan kopyalanır.

### 5.6 Çağrı izi

Hoca rekürsif dersinde kendini iki kez çağıran fonksiyonların kafa karıştırdığını hatırlatarak, 16 elemanlı örnek için çağrı sırasını da slayta yazdı (anlatım altyazıdan, yaklaşık 00:46:40). İlk çağrı `MergeSort(0,15)`'tir; bu `MergeSort(0,7)`'yi, o `MergeSort(0,3)`'ü, o da `MergeSort(0,1)`'i çağırır. Çağıracak bir şey kalmayınca `merge(0,0,1)` yapılır, sonra `MergeSort(2,3)` ve `merge(2,2,3)`, ardından `merge(0,1,3)` gelir. Sonra solun sağı (4-7) aynı şekilde işlenir ve `merge(0,3,7)` ile 8 elemanlı sol yarı tamamlanır. Ardından `MergeSort(8,15)` aynı düzende yürür ve en son `merge(0,7,15)` ile 16 eleman birleştirilir. Python ile aynı birleştirme sırası doğrulandı.

> **Ders sonrası not:** Hoca çağrı izini okurken bir an "4'e 7'yi de çağıracağım" dedi, hemen ardından "0, 7 sonra 8, 15'i çağıracağım" diye düzeltti. İlk çağrının iki alt çağrısı `MergeSort(0,7)` ve `MergeSort(8,15)`'tir.

### 5.7 Görselleştirme

Sedgewick'in kitabından alınan bir görselleştirmede (yaklaşık 00:56:06) dizinin elemanları değerlerine göre boyu değişen çubuklar olarak gösterildi. Top-down Merge Sort önce solun solunun solunu, sonra solun solunun sağını sıralar ve ikisini birleştirir. Bir ara aşamada dizinin yarısı sıralı, yarısı karışık görünür. Son birleştirmeden önce kendi içinde sıralı iki yarı vardır, son birleştirmeyle bütün dizi sıralanır.

## 6. Merge Sort Karmaşıklık Analizi

### 6.1 Ağaç üzerinden sezgi

Merge Sort $O(n\log n)$'dir. 16 elemanlı dizi 8-8, sonra 4-4-4-4, sonra 2'şerli, sonra 1'erli parçalara bölünür (ekrandan, 00:50:00):

```text
A[0..15]
A[0..7]  A[8..15]
A[0..3]  A[4..7]  A[8..11]  A[12..15]
A[0,1]  A[2,3]  . . .  A[14,15]
```

İkiye bölerek ilerlendiği için bölme ağacının yüksekliği $\log n$'dir. Her seviyede toplam $n$ eleman vardır ve her seviyedeki birleştirmeler toplam $O(n)$ iş yapar. Bu iş $\log n$ seviyede tekrarlandığı için toplam $n\log n$ olur.

### 6.2 Slayttaki sayım

Slayttaki ifade (ekrandan, 00:50:00): $k=0..n-1$ için $k$. seviyede $2^k$ alt dizi vardır ve uzunlukları $2^{n-k}$'dir. Her alt dizi için $2^{n-k}$ karşılaştırma yapılır; seviye başına $2^k \cdot 2^{n-k} = 2^n$ işlem eder (her $n$ için). Toplam $n\cdot 2^n$, yani $O(N\log N)$.

> **Ders sonrası not:** Slaytta $n$ hem seviye sayısı hem de eleman sayısı gibi kullanılıyor ve "N Seviye, LogN adım" yazıyor. Tutarlı okuma şudur: eleman sayısı $N = 2^n$, seviye sayısı $n = \log N$; her seviyede $2^n = N$ işlem yapılır, toplam $n\cdot 2^n = N\log N$.

### 6.3 Dizi erişimi sayısı

Tam analiz yapıldığında toplam yaklaşık $6N\log N$ dizi erişimi yapıldığı görülür: her merge seviyesinde $2N$ kopyalama, $2N$ geri taşıma ve $2N$ karşılaştırma (ekrandan, 00:50:00). Büyük O gösteriminde sabit önemli olmadığı için bu da $N\log N$ mertebesidir.

### 6.4 Yineleme bağıntısı

Dersin başındaki genel formül Merge Sort'a uygulandı (ekrandan, 00:55:00):

- **Böl:** Yalnız orta değer hesaplanır, $n$'ye bağlı bir iş yoktur: $D(n)=\Theta(1)$.
- **Yönet:** Rekürsif olarak $n/2$ uzunluğunda iki alt dizi sıralanır: $2T(n/2)$.
- **Birleştir:** İki $n/2$ elemanlı alt dizi doğrusal zamanda birleştirilir: $\Theta(n)$.

Küçük boyutlar için $T(n)=\Theta(1)$, diğer durumlarda hoca slayta şunu yazdı:

$$T(n) = 2T(n/2) + c + n$$

Bu bağıntının çözümü $T(n)=\Theta(n\log n)$'dir ve bu en iyi, en kötü ve ortalama durumun hepsi için geçerlidir. Dizi sıralı gelse de, karışık gelse de, ters sıralı gelse de fark etmez: algoritma her durumda diziyi tek elemanlı parçalara kadar böler, sonra doğrusal zamanlı birleştirmeleri yapar.

## 7. Aşağıdan Yukarıya (Bottom-Up) Merge Sort

### 7.1 Fikir

Standart Merge Sort yukarıdan aşağıya (top-down) çalışır. Aynı iş tersten de yapılabilir: dizi sanki önceden tek elemanlı parçalara bölünmüş gibi düşünülür ve önce 1-1, sonra 2-2, 4-4, ..., en sonda $N/2$-$N/2$ boyutlu parçalar birleştirilir (ekrandan, 01:00:00). Rekürsiyon gerekmez; yalnız Merge çağrılır.

Slayttaki bilgiye göre bottom-up Merge Sort $\tfrac12 N\lg N$ ile $6N\lg N$ arası karşılaştırma ve $6N\lg N$ dizi erişimi yapar. Top-down sürüme göre zaman açısından dikkate değer bir üstünlüğü yoktur.

> **Ders sonrası not:** Slayttaki "$\tfrac12 N\lg N$ – $6N\lg N$ arası karşılaştırma" ifadesindeki üst sınır, büyük olasılıkla, $N\lg N$ olmalıdır. Sedgewick'in kitabında bottom-up Merge Sort için $\tfrac12 N\lg N$ ile $N\lg N$ arası karşılaştırma ve en fazla $6N\lg N$ dizi erişimi verilir.

### 7.2 Akış diyagramı

Slayttaki akış (ekrandan, 01:00:00); `s` alt dizi boyutu (subarray size), `i` alt dizi indisidir (subarray index):

```text
MergeSortBottomUp(A, n)
  s <- 1 ; s <= n-1 ; s <- s+s
    i <- 0 ; i <= n-s-1 ; i <- i+s+s
      Merge(A, i, i+s-1, min(i+s+s-1, n-1))
  Stop
```

Fonksiyonun `lo` ve `hi` almasına gerek yoktur; diziyi ve eleman sayısını alır. Dış döngüde `s` her adımda ikiye katlanır (1, 2, 4, 8, ...). İç döngüde `i` her adımda `s+s` artar. Merge'e alt indis olarak `i`, orta indis olarak `i+s-1`, üst indis olarak `min(i+s+s-1, n-1)` verilir. `min` kontrolü, eleman sayısı ikinin kuvveti olmadığında son parçanın dizi dışına taşmasını önler.

> **Ders sonrası not:** Hoca orta indisi sözlü olarak "i artı s" diye okudu; slayttaki doğru değer `i+s-1`'dir (ekrandan, 01:00:00).

### 7.3 Örnek: MERGESORTEXAMPLE

Slayttaki örnek (ekrandan, 01:05:00), indisler 0-15, başlangıç dizisi `M E R G E S O R T E X A M P L E`:

| Aşama | Dizi |
| --- | --- |
| `s=1` sonrası | `EM GR ES OR ET AX MP EL` |
| `s=2` sonrası | `EGMR EORS AETX ELMP` |
| `s=4` sonrası | `EEGMORRS AEELMPTX` |
| `s=8` sonrası | `AEEEEGLMMOPRRSTX` |

`s=1` iken iç döngü `merge(0,0,1)`, `merge(2,2,3)`, ..., `merge(14,14,15)` çağrılarını yapar: E ve M, G ve R gibi komşu birliler ikili olur. `s=2` iken `merge(0,1,3)`, `merge(4,5,7)`, `merge(8,9,11)`, `merge(12,13,15)` ile ikililer dörtlü olur. `s=4` iken `merge(0,3,7)` ve `merge(8,11,15)` ile sekizliler oluşur. `s=8` iken `merge(0,7,15)` bütün diziyi birleştirir. Python ile her aşama doğrulandı.

Uzunluklar 1, 2, 4, 8 diye katlanarak gittiği için $\log n$ tur vardır. Her turda birleştirilen parçaların toplam uzunluğu $n$'yi geçmediği için bottom-up Merge Sort da $n\log n$ mertebesindedir.

### 7.4 Görselleştirme

Çubuk görselleştirmede (yaklaşık 01:06:26) `s=1` sonrasında ikişerli bloklar kendi içinde sıralıdır ("kısa-uzun, kısa-uzun" deseni). `s=2` sonrasında dörtlü bloklar, sonra sekizli, 16'lı ve 32'li bloklar oluşur. Son bölüm tam bir blok olmak zorunda değildir; sonda küçük bir parça kalabilir. En sonda bütün dizi sıralanır.

## 8. Tromino Bulmacası

Böl ve yönet çok farklı problemlerde kullanılabilir. Hoca çözmeyeceğini, yalnız yaklaşımı göstereceğini söyleyerek tromino bulmacasını anlattı (ekrandan, 01:10:00).

**Problem:** $2^n \times 2^n$ boyutlu kare bir pano vardır ve herhangi bir tek karesi doludur. Elimizde $2\times 2$'lik bir karenin bir karesi eksik hâli olan, L biçimli üç karelik karolar (tromino) vardır. Karolar Tetris'teki gibi istenen yöne döndürülebilir. Panonun dolu kare dışındaki bütün alanı bu karolarla, üst üste bindirmeden döşenmelidir.

**Çözüm fikri:** Örneğin $n=3$ için pano $8\times 8$'dir.

- Pano ortadan dört çeyreğe bölünür.
- Dolu kare çeyreklerden birindedir. Panonun ortasına, dolu kareyi içeren çeyreği boş bırakacak biçimde bir L karo konur; bu karo diğer üç çeyreğin her birinde bir kareyi kaplar.
- Artık dört çeyreğin her birinde tam bir dolu kare vardır. Her çeyrek aynı problemin daha küçük bir örneğidir ve rekürsif olarak aynı yolla çözülür.
- Bölme $2\times 2$'lik parçalara kadar sürer. $2\times 2$'lik bir parçada bir kare dolu olduğu için kalan üç kare tek bir L karoyla kapatılır.

Slayttaki $8\times 8$ panoda siyah dolu kare sol üst çeyrektedir; yeşil karolar her bölme adımında merkeze konan karoları, kırmızı L çizimleri $2\times 2$'lik parçalara konan karoları gösterir. Hoca problemin zevkli olduğunu ve internette birçok kaynakta bulunduğunu söyledi.

## 9. Quicksort: Fikir

### 9.1 Tarihçe

Quicksort 20. yüzyılın en iyi on algoritmasından biri olarak seçilmiştir. Yeni bir algoritma değildir: 1959'da Charles Antony Richard Hoare tarafından tasarlanmış, 1961'de yayımlanmıştır (ekrandan, 01:30:00).

> **Ek bilgi (derste anlatılmadı):** Hoca bu seçimin "1900'lü yıllarda" yapıldığını söyledi. Söz konusu liste büyük olasılıkla 2000 yılında *Computing in Science & Engineering* dergisinde yayımlanan "20. yüzyılın en iyi 10 algoritması" listesidir.

### 9.2 Değere göre bölme

Merge Sort elemanları dizideki pozisyonlarına göre böler: ortadan, solun ortasından, solun solunun ortasından. Tromino bulmacasında da iki boyutlu pano hep tam ortadan dört parçaya bölünür. Böl ve yönette tek yol bu değildir. Quicksort elemanları değerlerine göre böler: dizi ortadan bölünmez, dizinin elemanlarından biri seçilir ve bölme bu değere göre yapılır.

Slayttaki özet (ekrandan, 01:30:00):

- Diziden bir elemanı pivot olarak seç.
- Diziyi pivottan küçükler ve büyükler olarak iki bölüme ayır (partitioning, divide).
- Rekürsif olarak bölümleri partitioning işleminden geçir (conquer).
- Alt dizileri birleştirmek için hiçbir şey yapma (combine).

Pivot, bölme noktası ya da bölme değeri demektir. Pivottan küçükler bir bölüm (partition), pivottan büyükler başka bir bölüm olur; bu işleme partitioning denir ve aslında bölme (divide) adımıdır. Yönet adımında her bölüm rekürsif olarak tekrar partitioning işleminden geçirilir: bölümün içinden yine bir pivot seçilir, bölüm ona göre ikiye ayrılır. Sıra yine "solun solunun solu" düzenindedir. Sonunda alt diziler tek elemanlı parçalara kadar iner.

Bu sırada her seçilen pivot, sıralanmış dizideki gerçek yerini bulur: partition sonunda pivotun solundakiler ondan küçük, sağındakiler ondan büyük olduğu için pivot son yerindedir. Her adımda bir pivot yerine oturduğuna göre sonunda bütün elemanlar yerini bulur ve birleştirme için hiçbir şey yapmaya gerek kalmaz.

> **Hocanın vurgusu:** Quicksort'un en güzel yanı budur. Merge Sort'ta bütün iş birleştirme (combine) adımındaydı. Quicksort'ta tam tersine bütün iş bölme (partitioning) adımındadır; yönet adımı yalnız rekürsif çağrıdır, birleştirme adımında hiçbir şey yapılmaz.

### 9.3 Partition'ın garantisi

Slayttaki tanım (ekrandan, 01:35:00):

- Partition sonunda $a[j]$ final pozisyonundadır.
- $a[lo..j-1]$ içinde $a[j]$'den büyük eleman yoktur.
- $a[j+1..hi]$ içinde $a[j]$'den küçük eleman yoktur.

Bölümlerin kendi içinde sıralı olması gerekmez. Garanti edilen tek şey, sol bölümde pivottan büyük, sağ bölümde pivottan küçük değer kalmamasıdır.

### 9.4 Renkli örnek

Hoca renkli bir örnekte (yaklaşık 01:35:06) pivot olarak 6'yı seçti. İlk partitioning sonunda turuncu sol bölümde `4 5 3 2` (hepsi 6'dan küçük), yeşil sağ bölümde 6'dan büyük değerler kaldı. 6 artık sıralanmış dizideki yerindedir (beşinci göz). Ardından:

- Turuncu bölümde 5 pivot seçildi ve yerine kondu; geriye `4 3 2` kaldı. Bu bölümde 3 pivot seçildi: 2 sola, 4 sağa gitti. Tek elemanlı bölümlerde pivot zaten yerindedir.
- Yeşil bölümde 7 pivot seçildi ve en sola gitti; sol bölüm oluşmadı, bütün elemanlar sağ bölümde kaldı. Böyle dengesiz bölümler de oluşabilir. Sonra 8, 10, 12 ve 14 sırayla pivot seçildi ve yerleri değişmedi.
- Sonuç: `2 3 4 5 6 7 8 10 12 14`.

<!-- BELİRSİZ: Bu örneğin başlangıç dizisi karelerde yok; altyazıda yalnız "4, 10, 8, 7, 6, 5, 3" diye bir kısmı okunuyor. Yalnız bölümler ve sonuç aktarıldı. -->

Hoca, pivot her adımda yerine oturduğu için "o zaman $O(n)$ olur" diye düşünülebileceğini, ama öyle olmadığını söyledi: her adımda bölümün bütün elemanları taranır ve rekürsif bölme vardır. Kabaca $\log n$ seviyede bölündüğü için $O(n\log n)$ beklenir; ayrıntılı analiz 12. bölümdedir. Merge Sort'tan farklı olarak harici bir yardımcı diziye gerek yoktur; partitioning doğrudan dizinin kendi üzerinde yapılır.

### 9.5 Quicksort algoritması

Algoritmanın iskeleti (anlatım altyazıdan, 01:38:28): `left < right` olduğu sürece (temel durum kontrolü) bir pivot pozisyonu bulmak için partitioning yapılır ve sonuç $s$ değişkenine atanır. Sonra `left`'ten `s-1`'e ve `s+1`'den `right`'a kadar olan bölümler için Quicksort kendini çağırır. Quicksort'un bütün işi partitioning çağrısındadır.

## 10. Hoare Partition

### 10.1 Pivot seçimi ve tarama

Pivotun nasıl seçileceğinin birçok stratejisi vardır. En basiti, her bölümün ilk elemanını pivot almaktır (ekrandan, 01:40:00). Partitioning'in kalbi iki indisle taramadır:

- Soldan sağa tarama ile ($i$), pivottan büyük bir eleman bulana kadar ilerlenir.
- Sağdan sola tarama ile ($j$), pivottan küçük bir eleman bulana kadar ilerlenir.
- İkisi de bulununca yerleri değiştirilir (swap) ve aramaya devam edilir.

Slayttaki şema (ekrandan, 01:40:00):

```text
| p | hepsi <= p |  >= p  | ... |  <= p  | hepsi >= p |
                  i ->            <- j
```

$i$'nin durduğu eleman pivottan büyüktür ve sol bölümde olmamalıdır; $j$'nin durduğu eleman pivottan küçüktür ve sağ bölümde olmamalıdır. Hoca bunlara "düzensiz (irregüler) elemanlar" dedi. İkisi yer değiştirince solda küçük, sağda büyük bir eleman olur. Bu, $i$ ile $j$ kesişene kadar sürer. Kesiştikleri nokta pivotun son yeridir. Bu süreçte yapılan bütün yer değiştirmeler, solda küçüklerin, sağda büyüklerin kalmasını garanti eder.

### 10.2 Sözde kod

Pivotu ilk eleman alan bu yönteme Hoare partition denir, çünkü Hoare algoritmayı ilk tasarladığında pivot olarak ilk ya da son elemanı seçmiştir. Slayttaki sözde kod (ekrandan, 01:45:00):

```text
ALGORITHM HoarePartition(A[l..r])
// Partitions a subarray by Hoare's algorithm, using the first element as a pivot
// Input: Subarray of array A[0..n-1], defined by its left and right indices l and r (l<r)
// Output: Partition of A[l..r], with the split position returned as this function's value
p <- A[l]
i <- l;
j <- r + 1
repeat
    repeat i <- i + 1 until A[i] >= p
    repeat j <- j - 1 until A[j] <= p
    swap(A[i], A[j])
until i >= j
swap(A[i], A[j])   //undo last swap when i >= j
swap(A[l], A[j])
return j
```

Ayrıntılar:

- Pivot en soldaki elemandır. $i$ en soldan (pivotun konumundan), $j$ en sağın bir ötesinden ($r+1$) başlar.
- İç döngüler "repeat ... until" (do-while) olduğu için indis önce değiştirilir, sonra kontrol edilir. Bu yüzden $i$'nin ilk baktığı eleman $l+1$, $j$'nin ilk baktığı eleman $r+1-1=r$'dir.
- $i$ pivottan büyük-eşit, $j$ pivottan küçük-eşit bir eleman bulduğunda ikisi yer değiştirir. Böyle bir eleman yoksa indis sona kadar gider; bu, diğer bölümün boş kalacağı anlamına gelir.
- Dış döngü $i \ge j$ olana kadar sürer. İndisler taştığında yapılan son yer değiştirme yanlıştır; bir sonraki `swap(A[i], A[j])` onu geri alır.
- Son olarak pivot `A[j]` ile yer değiştirir ve yerine oturur. Fonksiyon pivotun yeni pozisyonu olan $j$'yi döndürür. Bu değer önemlidir, çünkü Quicksort sol ve sağ bölümü $j$'ye göre ayırır.

> **Ek bilgi (derste anlatılmadı):** Pivot bölümdeki en büyük değerse, `repeat i ← i+1 until A[i] ≥ p` döngüsü bölümün sonunu aşabilir. Bu sözde kodun alındığı kaynakta (Levitin) bu durum, dizinin sonuna bir bekçi (sentinel) değer konarak ya da $i$ için ayrıca sınır kontrolü yapılarak çözülür.

### 10.3 Örnek: 5 3 1 9 8 2 4 7

Slayttaki iz (ekrandan, 01:50:00), indisler 0-7, pivot 5:

| Adım | Dizi | Açıklama |
| --- | --- | --- |
| Başlangıç | `5 3 1 9 8 2 4 7` | $i$ 3'ü ve 1'i geçer, 9'da durur (9 ≥ 5). $j$ 7'yi geçer, 4'te durur (4 ≤ 5). |
| swap | `5 3 1 4 8 2 9 7` | 9 ile 4 yer değiştirir. |
| tarama | `5 3 1 4 8 2 9 7` | $i$ 8'de durur, $j$ 2'de durur. |
| swap | `5 3 1 4 2 8 9 7` | 8 ile 2 yer değiştirir. |
| tarama | `5 3 1 4 2 8 9 7` | $i$ 8'de (indis 5), $j$ 2'de (indis 4) durur; $j < i$, indisler kesişti. |
| exchange | `2 3 1 4 5 8 9 7` | Pivot 5 ile `A[j]=2` yer değiştirir; 5 indis 4'te yerini buldu. |

Bu noktada sağdaki yeşil bölüm `8 9 7` (hepsi 5'ten büyük) sıralanınca `7 8 9`, soldaki turuncu bölüm `2 3 1 4` (hepsi 5'ten küçük) sıralanınca `1 2 3 4` olacaktır. Dıştaki repeat-until döngüsünün ilk tam çalışmasıyla birinci pivot yerine konmuştur.

Rekürsif devam (anlatım altyazıdan, 01:49:55):

- Sol bölüm `2 3 1 4`, pivot 2: $i$ 3'te durur (3 > 2), $j$ 4'ü geçip 1'de durur (1 < 2). 3 ile 1 yer değiştirir: `2 1 3 4`. İndisler kesişir, pivot 2 ile 1 yer değiştirir: `1 2 3 4`. 2 yerini buldu.
- 2'nin solunda tek elemanlı `1` bölümü vardır; pivot kendisidir, yeri değişmez.
- 2'nin sağında `3 4`, pivot 3: $i$ ve $j$ ikisi de 4'te kalır, yer değiştirme olmaz, 3 yerindedir. Sağında tek elemanlı `4` kalır.
- Sağ bölüm `8 9 7`, pivot 8: $i$ 9'da, $j$ 7'de durur; yer değiştirince `8 7 9` olur. İndisler kesişir, pivot 8 ile 7 yer değiştirir: `7 8 9`. Solunda ve sağında tek elemanlı bölümler kalır.
- Sonuç: `1 2 3 4 5 7 8 9`.

Python ile aynı Hoare partition izlendi; bütün ara diziler ve sonuç aynı çıktı.

### 10.4 Rekürsif çağrı ağacı

Bu örneğin çağrı ağacı (anlatım altyazıdan, 01:53:33): `Quicksort(0,7)` partition sonucu $s=4$ verir. Sonra `Quicksort(0,3)` çağrılır, $s=1$; `Quicksort(0,0)` hiçbir şey yapmaz, `Quicksort(2,3)` çağrılır, $s=2$, solu ve sağı tek ya da boş bölümdür. Sol taraf bitince `Quicksort(5,7)` çağrılır, $s=6$; `Quicksort(5,5)` ve `Quicksort(7,7)` tek elemanlıdır. İki rekürsif çağrılı bu yapı Merge Sort'taki gibi önce solları, sonra sağları işler.

## 11. Son Elemanı Pivot Alan Partition ve C Kodu

### 11.1 Son eleman pivot

Pivot son eleman olarak da seçilebilir. Quicksort'un kendisi değişmez, yalnız partition değişir. Slayttaki sözde kod (ekrandan, 01:55:00):

```text
QuickSort(A,p,r)              Partition (A, p, r)
if (p<r)                      v=A[r]
  q=Partition(A,p,r)          i=p-1
  QuickSort(A,p,q-1)          for j= p to r-1
  QuickSort(A,q+1,r)            if A[j] <= x
                                  i=i+1
                                  A[i] <=> A[j]
                              A[i+1] <=> A[r]
                              return i+1
```

> **Ders sonrası not:** Slaytta pivot `v=A[r]` diye atanıyor, ama karşılaştırma `A[j] <= x` ile yapılıyor. İkisi aynı değişkendir; doğrusu `x=A[r]` ya da `if A[j] <= v` biçimindedir.

Bu sürümde $i$ "küçükler bölümünün" sonunu, $j$ ise taranan elemanı gösterir. Dizi her an dört bölgeye ayrılır: pivottan küçük-eşit olanlar (sol bölüm), pivottan büyük olanlar (sağ bölüm), henüz taranmamış elemanlar ve en sağda pivot. Taranan eleman pivottan küçük-eşitse $i$ bir artırılır ve eleman sol bölüme alınır. Tarama bitince pivot `A[i+1]` ile yer değiştirerek iki bölümün arasına oturur ve konumu döndürülür. Eşitliğin sol bölüme mi sağ bölüme mi konacağı uygulamaya kalmıştır.

Hoca bunu bir renkli örnekle izledi (yaklaşık 01:55:59): taranan her eleman ya küçükler bölümüne ya büyükler bölümüne eklendi, en sonda pivot iki bölümün arasına taşındı. <!-- BELİRSİZ: Bu örneğin dizisi karelerde yok; altyazıdaki sayılar (1, 8, 6, 4, 0, 3) adımları kurmaya yetmiyor. -->

> **Ek bilgi (derste anlatılmadı):** Derste ilk ve son elemanı pivot alan sürümlerin ikisi de "Hoare partition" diye anıldı. Literatürde bu son sözde koddaki tek indisle tarayan yöntem Lomuto partition olarak bilinir; Hoare'nin özgün yöntemi iki uçtan tarayan sürümdür.

Hoca ilk ve son elemanı pivot alan iki uygulamanın aynı fikri farklı biçimde gerçeklediğini, Quicksort'un tek bir uygulaması olmadığını, birden fazla uygulama yapılabileceğini vurguladı.

### 11.2 C kodu

Ders sonunda bir C kodu gösterildi (ekrandan, 02:10:00). Hoca kodun slayta sığsın diye iyice sadeleştirildiğini, sonsuz `for(;;)` döngüsü ve `break` kullanmanın iyi bir programlama alışkanlığı olmadığını, öğrencilerin daha düzgününü yazması gerektiğini söyledi:

```c
#define exch(A, B) {int t=A; A=B, B=t;}

int partition(int a[], int l, int r){
	int i = l-1, j = r, v = a[r];
	for(;;){
		while(a[++i]<v);
		while(v<a[--j]) if(j==l) break;
		if (i>=j) break;
		exch(a[i],a[j]);
	}
	exch(a[i],a[r]);
	return i;
}

void quicksort(int a[], int l, int r){
	int i;
	if (r<l) return;
	i = partition(a, l, r);
	quicksort(a, l, i-1);
	quicksort(a, i+1, r);
}

int main(){
	int a[] = {8,1,6,4,0,3,9,5};
	int n = sizeof a / sizeof *a;
	quicksort(a,0,n-1);
	return 0;
}
```

Kodun işleyişi:

- `main`, `quicksort`'u bütün dizi için ($0$'dan $n-1$'e) çağırır.
- `quicksort`'ta `r<l` ise yapılacak bir şey yoktur (temel durum). Değilse partition yapılır, pivotun konumu `i`'ye atanır, önce sol bölüm, sonra sağ bölüm için kendini çağırır.
- `partition`'da pivot en sağdaki eleman `v = a[r]`'dir; `i = l-1`, `j = r` ile başlanır.
- `while(a[++i]<v);` pivottan küçük elemanlar olduğu sürece $i$'yi artırır. `while(v<a[--j])` pivottan büyük elemanlar olduğu sürece $j$'yi azaltır; $j$ bölümün başına gelirse (`j==l`) döngüden çıkılır.
- `i>=j` ise indisler kesişmiştir ve sonsuz döngüden `break` ile çıkılır. Değilse iki düzensiz eleman yer değiştirir ve taramaya devam edilir.
- Döngüden sonra pivot `a[i]` ile yer değiştirerek yerine taşınır ve konumu döndürülür.

Slayttaki iz (ekrandan, 02:10:00), her satır bir partition sonrası dizidir:

| Pivot | Dizi |
| --- | --- |
| (başlangıç) | `8 1 6 4 0 3 9 5` |
| 5 | `3 1 0 4 5 8 9 6` |
| 4 | `3 1 0 4 5 8 9 6` |
| 0 | `0 1 3 4 5 8 9 6` |
| 3 | `0 1 3 4 5 8 9 6` |
| 1 | `0 1 3 4 5 8 9 6` |
| 6 | `0 1 3 4 5 6 9 8` |
| 8 | `0 1 3 4 5 6 8 9` |
| 9 | `0 1 3 4 5 6 8 9` |

Kod `gcc -Wall` ile derlenip her partition sonrasında diziyi yazdıracak biçimde çalıştırıldı; pivot sırası ve ara diziler yukarıdaki tabloyla aynı çıktı, sonuç `0 1 3 4 5 6 8 9` oldu.

> **Ders sonrası not:** Hoca izi okurken sol bölümdeki pivot sırasını "4, 3, 1, 0" diye söyledi. Kodun gerçek sırası 4, 0, 3, 1'dir: 4'ün solundaki `3 1 0` bölümünde pivot en sağdaki 0'dır, o yerine oturduktan sonra `1 3` bölümünde pivot 3, sonra tek elemanlı 1 işlenir.

## 12. Quicksort Performans Analizi

### 12.1 Dengeli ve dengesiz bölümler

Slayttaki özet (ekrandan, 02:00:00):

- Alt diziler dengeliyse, yani sol ve sağ bölümde yaklaşık $n/2$'şer eleman varsa, Quicksort Merge Sort kadar hızlı çalışır. Ayrıca Merge Sort'taki $n$ boyutlu ek dizi ihtiyacı yoktur.
- Alt diziler dengesizse, yani pivot hep bir uca geliyorsa (bir tarafta hiç eleman, öbür tarafta $n-1$ eleman), Quicksort insertion sort kadar yavaş çalışır.

> **Ders sonrası not:** Hoca dengesiz durumda önce "her seferinde n bölü iki karşılaştırma" dedi, hemen ardından "$n-1$ kadar işlem" diye düzeltti. Dengesiz bölümde her partition yaklaşık $n-1$ karşılaştırma yapar.

### 12.2 En kötü durum

En kötü durumda bölümler tamamen dengesizdir (0 / $n-1$). Bir tarafta $T(n-1)$, diğer tarafta $T(0)$ vardır ve partition her adımda $n$ elemanı tarar (ekrandan, 02:00:00):

$$T(n) = T(n-1) + T(0) + \Theta(n) = T(n-1) + n = \Theta(n^2)$$

Hoca bağıntının çözümünü hazır verdi.

> **Ek bilgi (derste anlatılmadı):** Çözüm açılarak görülebilir: $T(n) = n + (n-1) + \dots + 1 = \tfrac{n(n+1)}{2} = \Theta(n^2)$.

En kötü durumun ne zaman oluştuğu sorusuna slayttaki cevap "Sıralı dizi verilirse"dir. Örneğin `1 3 8 9 12 15` dizisinde ilk eleman (1) pivot seçilirse, $i$ taraması 3, 8, 9, 12, 15'in hepsini büyük bulur ve hiçbir düzensiz eleman yoktur; pivot zaten yerindedir. Sol bölüm boş ($T(0)$), sağ bölümde $n-1$ eleman vardır. Bu her adımda tekrarlanır ve toplam $n^2$ mertebesinde iş yapılır.

> **Hocanın vurgusu:** En kötü durumda Quicksort "çok da quick değil"; hoca bunun yalnız sıralı dizi verildiğinde oluştuğunu söyledi.

> **Ders sonrası not:** Hoca en kötü durumun "tek bir durumda", sıralı dizide oluştuğunu söyledi. Sabit (ilk ya da son eleman) pivotla ters sıralı dizi de, büyük olasılıkla bazı partition sürümlerinde bütün elemanları eşit dizi de her adımda dengesiz bölüm üretir ve $\Theta(n^2)$ verir. Genel koşul "her partition'ın tamamen dengesiz olması"dır.

### 12.3 En iyi durum

En iyi durumda bölümler her seferinde tam dengelidir: pivot hep bölümün tam ortasına yerleşir ve her alt dizide $n/2$'den az eleman olur (ekrandan, 02:05:00):

$$T(n) = T(n/2) + T(n/2) + n = 2T(n/2) + n = \Theta(n\log n)$$

Buradaki $n$ yine partition taramasından gelir. Hoca sonucun özellikle $\Theta$ olduğunu, yani üstten ve alttan sınırlı olduğunu vurguladı. En kötü durum $\Theta(n^2)$, en iyi durum $\Theta(n\log n)$'dir.

### 12.4 Ortalama durum

Quicksort'un ortalama çalışma zamanı en iyi duruma yakındır. Bölümler oldukça dengesiz olsa bile, örneğin pivot her seferinde diziyi $n/10$ ve $9n/10$ diye 9'a 1 bölse bile (ekrandan, 02:05:00):

$$T(n) \le T(9n/10) + T(n/10) + n = O(n\log n)$$

Burada üstten sınır verildiği için $O$ kullanılır, $\Theta$ değil. Yani ortalama çalışma zamanı, kötü bölmelerde bile $n\log n$ mertebesinde üstten sınırlıdır; $n^2$ olduğu tek durum en kötü durumdur.

## 13. Pivot Seçme Stratejileri

Bölümlerin dengeli olması için pivot seçimini iyileştirmek, Quicksort'ta olgunlaşmış bir çalışma alanıdır. Derste sayılan stratejiler, kötüden iyiye:

- **İlk ya da son eleman:** En basiti, derste incelenen yöntemdir. Hoca bunu algoritmanın mucidine atfen Hoare partitioning diye andı.
- **Orta eleman:** İlk ya da son eleman yerine bölümün ortasındaki elemanı seçmek genellikle daha dengeli bölümler üretir. Bu, olasılık hesaplarıyla ortaya çıkan bir sonuçtur.
- **Rastgele eleman:** Sabit bir konum yerine her bölümde pivotu rastgele seçmek daha da iyidir.
- **Üç değerin medyanı (median of three):** Özellikle küçük diziler için üç değerin medyanını pivot almak daha iyidir. Hoca ayrıntısını anlatmadı, merak edenlerin araştırmasını önerdi.
- **Beşli grupların medyanı:** Büyük dizilerde beşer elemanlı grupların medyanlarına dayanan bir yaklaşım da vardır. <!-- BELİRSİZ: Altyazıda "columns of five" diye geçiyor; büyük olasılıkla "medians of five" ya da "median of medians" yaklaşımı kastediliyor. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): `8 3 2 9 7 1 5 4` dizisini Merge Sort ile sıralayın; bölme ve birleştirme adımlarını gösterin.

> **Çözüm (derste verildi):** Bölme: `8 3 2 9 | 7 1 5 4` → `8 3 | 2 9 | 7 1 | 5 4` → tek elemanlılar. Birleştirme: `3 8`, `2 9`, `1 7`, `4 5` → `2 3 8 9`, `1 4 5 7` → `1 2 3 4 5 7 8 9`.

**Soru 2** (ekrandan, 00:30:00): $n=11$ elemanlı `4 7 2 6 1 4 7 3 5 2 6` dizisi Merge Sort ile nasıl sıralanır? Eleman sayısının tek olması bir sorun yaratır mı?

> **Çözüm (derste verildi):** Orta nokta aşağı yuvarlanır; tek kalan elemanlar bir üst seviyeye olduğu gibi çıkar. Seviyeler: `4 7 · 2 · 1 6 · 4 · 3 7 · 5 · 2 6` → `2 4 7 · 1 4 6 · 3 5 7 · 2 6` → `1 2 4 4 6 7 · 2 3 5 6 7` → `1 2 2 3 4 4 5 6 6 7 7`. Tek sayı herhangi bir sorun yaratmaz.

**Soru 3** (ekrandan, 00:45:00): `M E R G E S O R T E X A M P L E` dizisini top-down Merge Sort ile sıralayın.

> **Çözüm (derste verildi):** Sol yarı `E E G M O R R S`, sağ yarı `E T`, `A X`, `A E T X`, `M P`, `E L`, `E L M P` üzerinden `A E E L M P T X` olur. Son birleştirme: `A E E E E G L M M O P R R S T X`.

**Soru 4** (ekrandan, 01:05:00): Aynı diziyi bottom-up Merge Sort ile sıralayın; her `s` değerinden sonra diziyi yazın.

> **Çözüm (derste verildi):** `s=1`: `EM GR ES OR ET AX MP EL`; `s=2`: `EGMR EORS AETX ELMP`; `s=4`: `EEGMORRS AEELMPTX`; `s=8`: `AEEEEGLMMOPRRSTX`.

**Soru 5** (derste sözlü, 00:52:18): Merge Sort'un zaman karmaşıklığını böl-yönet-birleştir bileşenleriyle yineleme bağıntısı olarak yazın.

> **Çözüm (derste verildi):** $D(n)=\Theta(1)$, yönet $2T(n/2)$, birleştir $\Theta(n)$; $T(n)=2T(n/2)+c+n=\Theta(n\log n)$. En iyi, en kötü ve ortalama durumda aynıdır.

**Soru 6** (ekrandan, 01:50:00): `5 3 1 9 8 2 4 7` dizisinde ilk eleman pivot olmak üzere Hoare partition uygulayın; ardından Quicksort'u tamamlayın.

> **Çözüm (derste verildi):** 9↔4 → `5 3 1 4 8 2 9 7`; 8↔2 → `5 3 1 4 2 8 9 7`; indisler kesişir, pivot ↔ 2 → `2 3 1 4 5 8 9 7`. Sol: `2 3 1 4` → `1 2 3 4`; sağ: `8 9 7` → `7 8 9`. Sonuç `1 2 3 4 5 7 8 9`.

**Soru 7** (ekrandan, 02:10:00): Slayttaki C kodu `{8,1,6,4,0,3,9,5}` dizisi için çalıştırıldığında pivotlar hangi sırayla yerine oturur?

> **Çözüm (derste verildi, kod çalıştırılarak doğrulandı):** Pivot sırası 5, 4, 0, 3, 1, 6, 8, 9. İlk partition sonrası `3 1 0 4 5 8 9 6`, son dizi `0 1 3 4 5 6 8 9`.

**Soru 8** (ekrandan, 02:00:00): Quicksort'un en kötü durum karmaşıklığı nedir ve ne zaman oluşur?

> **Çözüm (derste verildi):** Bölümler tamamen dengesiz (0 / $n-1$) olduğunda $T(n)=T(n-1)+n=\Theta(n^2)$ olur. İlk ya da son elemanı pivot alan sürümde sıralı dizi verildiğinde oluşur (ters sıralı dizi için 12.2'deki ders sonrası nota bakın).

## Dersin Toparlaması

Bu derste böl ve yönet tasarım yaklaşımı iki sıralama algoritması üzerinden incelendi. Yaklaşım problemi aynı türden küçük alt problemlere böler, onları çözer ve gerekirse çözümleri birleştirir; karmaşıklığı $T(n)=m\,T(n/k)+D(n)+C(n)$ biçiminde yazılır. Merge Sort diziyi pozisyona göre ortadan böler, yönet aşamasında iş yapmaz ve bütün işi doğrusal zamanlı Merge ile birleştirme aşamasında yapar. Her durumda $\Theta(n\log n)$ çalışır, ama $\Theta(n)$ ek alan ister. Aynı algoritma rekürsiyonsuz, 1, 2, 4, ... boyutlu blokları birleştiren bottom-up biçimde de yazılabilir. Tromino bulmacası da pozisyona göre bölmenin bir başka örneği olarak gösterildi.

Quicksort ise diziyi bir pivotun değerine göre böler. Bütün iş partition adımındadır, birleştirme gerekmez ve sıralama dizinin kendi üzerinde yapılır. Hoare partition iki uçtan tarayarak, son elemanı pivot alan sürüm tek yönde tarayarak pivotu yerine oturtur. Dengeli bölümlerde $\Theta(n\log n)$, tamamen dengesiz bölümlerde $\Theta(n^2)$ çalışır, ortalaması en iyi duruma yakındır. Bu yüzden pivot seçimi (orta eleman, rastgele, median of three) bölümleri dengelemek için önemlidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
