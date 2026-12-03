# Ders 15 Çalışma Özeti

## Genel Konular

- Sıralama (sorting) ve neden önemli olduğu
  - Sıralama, dağınık verilen elemanların küçükten büyüğe ya da büyükten küçüğe dizilmesidir. Verinin sıralı olması birçok problemin daha verimli çözülmesini sağlar.
  - On küsur sıralama yaklaşımı vardır. Çoğu karşılaştırma yapan algoritmalardır; bir kısmı ise ek bellek kullanarak karşılaştırma yapmadan sıralar. Bu ikinci grup bellek açısından pahalıdır ve elemanların dağılımına bağlı olarak zaman zaman kullanılır.
  - Eleman sayısı küçükken her yöntem hızlı görünür; $n$ büyüdükçe karmaşıklığı yüksek algoritmalar çok uzun sürebilir. Bu yüzden algoritma, karmaşıklığına ve verinin dağılımına göre seçilir.
  - Derste üç temel yöntem işlendi: Bubble Sort, Selection Sort, Insertion Sort. Sonunda iki sıralı dizinin birleştirilmesi (merge operation) anlatıldı.
- Bubble Sort (kabarcık sıralaması)
  - Yan yana gelen iki eleman karşılaştırılır; soldaki büyükse yer değiştirilir (swap).
  - Örnek dizi: `9 8 3 2 7 6` (ekrandan, 00:15:00). Birinci turun adımları: `8 9 3 2 7 6` → `8 3 9 2 7 6` → `8 3 2 9 7 6` → `8 3 2 7 9 6` → `8 3 2 7 6 9`.
  - Her turun sonunda o turun en büyük elemanı en sona itilir. İkinci turun sonunda dizi `3 2 7 6 8 9` olur; ikinci turda son elemanla karşılaştırma yapılmaz.
  - Tur sayısı $N-1$'dir; $I$. turda iç döngü $J = 1$'den $N-I$'ya kadar gider ve `A[J]` ile `A[J+1]` karşılaştırılır.
- Swap (yer değiştirme) işlemi
  - İki elemanın yeri değiştirilirken birinin üzerine diğeri yazılırsa değer kaybolur. Bu yüzden geçici bir değişken (`tmp`, temporary) kullanılır:
    - `tmp = A[J+1]`, `A[J+1] = A[J]`, `A[J] = tmp` (ekrandan, 00:25:00).
- İyileştirilmiş Bubble Sort (erken bitirme)
  - Bir turda hiçbir eleman yer değiştirmediyse dizi sıralanmıştır; kalan turlar boşa yapılır.
  - Dış `for` döngüsü bir `while` döngüsüyle değiştirilir ve bir bayrak (`swap`) tutulur. Bir turda sıralama tamamlansa bile bu ancak bir sonraki turda, hiç yer değiştirme olmadığında anlaşılır.
  - Sıralı ya da sıralıya yakın dizilerde (best case'e yakın senaryolarda) çok daha verimlidir.
- Selection Sort (seçmeli sıralama)
  - Her turda kalan elemanlar içinde en küçük olan bulunur ve turun ilk konumundaki elemanla yer değiştirilir.
  - Örnek: `9 8 3 2 7 6` → `2 8 3 9 7 6` → `2 3 8 9 7 6` → `2 3 6 9 7 8` → `2 3 6 7 9 8` → `2 3 6 7 8 9` (ekrandan, 00:50:00).
  - İç döngüde eleman taşınmaz; yalnız en küçük elemanın indisi (`kucuk`) güncellenir. Tur sonunda tek bir swap yapılır.
- Insertion Sort (eklemeli sıralama)
  - İskambil kâğıdı ya da okey taşı dizerken eldeki kâğıdı olması gereken yere yerleştirme mantığıdır.
  - Örnek: `1 5 3 4 2 8 6` → `1 3 5 4 2 8 6` → `1 3 4 5 2 8 6` → `1 2 3 4 5 8 6` → `1 2 3 4 5 6 8` (ekrandan, 01:20:00).
  - Eldeki eleman bir değişkende (`key`) saklanır; ondan büyük elemanlar birer konum sağa kaydırılır, sonra `key` boşalan yere yazılır.
- Karmaşıklık karşılaştırması ve diğer algoritmalar
  - Bubble Sort (iyileştirilmiş): best case $O(N)$, worst case $O(N^2)$. Selection Sort: best ve worst case $O(N^2)$ (ekrandan, 01:55:00). Insertion Sort: best case $O(N)$, worst case $O(N^2)$.
  - Diğer bilinen algoritmalar: Merge Sort, Quick Sort (divide-and-conquer), Heap Sort, Shell Sort, Radix Sort.
  - Merge Sort, Heap Sort ve Quick Sort'un ortalama karmaşıklığı $O(n \log n)$'dir; Quick Sort'un worst case'i $O(n^2)$'dir.
- Merge operation (iki sıralı dizinin birleştirilmesi)
  - `1 3 5 8 12` ve `4 6 9 11 17 18 20` dizileri sırayı bozmadan `1 3 4 5 6 8 9 11 12 17 18 20` dizisinde birleştirilir (ekrandan, 02:05:00).
  - Her dizi için bir indis tutulur; küçük olan eleman yeni diziye yazılır ve yalnız onun indisi artırılır. Bir dizi bitince diğerinin kalan elemanları doğrudan arkaya eklenir. Karmaşıklık $O(N+M)$'dir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Swap işleminde mutlaka geçici bir bellek alanı kullanılır
  - Geçici değişken olmadan iki elemandan birinin üzerine diğeri yazıldığında o değer kaybolur.
- Bubble Sort'un asıl verimsizliği çok sayıda swap ve bellek erişimidir
  - Büyük elemanlar her turda birebir karşılaştırılıp adım adım taşınır. Belleğe erişim maliyetlidir; mümkün olduğunca azaltılmalıdır.
- Selection Sort ile Bubble Sort'un karşılaştırması
  - Selection Sort her turda yalnız bir swap yaptığı için ortalama ve kötü durum senaryolarında daha verimlidir.
  - Sıralı ya da sıralıya yakın dizilerde (örneğin `1 2 3 5 4`) ise iyileştirilmiş Bubble Sort daha erken biter; Selection Sort yine bütün karşılaştırmaları yapar.
- Insertion Sort swap yapmaz, kaydırma (sliding) yapar
  - Üç atamalı swap yerine her adımda tek atama vardır. Küçük veri setlerinde en etkili algoritmalardan biridir; büyük veri setlerinde $O(n \log n)$ algoritmalar tercih edilir.
- İç içe döngü sayısı karmaşıklığı belirler
  - İç içe iki döngü $N^2$, üç döngü $N^3$ işlem demektir. İç içe dört ve daha fazla döngü genellikle bir terslik olduğunu ya da başka bir çözüm gerektiğini gösterir.
- İki sıralı diziyi birleştirmek için önce arka arkaya yazıp sonra sıralamak akıllıca değildir
  - İndislerle birleştirme $N+M$ karşılaştırmada biter; birleştirip sıralamak en iyi ihtimalle $O((N+M)\log(N+M))$ sürer (ekrandan, 02:05:00).
- Algoritmayı internetten bakıp söylemek yerine kendiniz düşünerek kurmanız daha değerlidir.

## Kısa Tekrar Notları

- Bubble Sort: komşu elemanları karşılaştır, büyük olanı sağa it; her tur sonunda en büyük eleman sona yerleşir. $N-1$ tur, iç döngü $N-I$'ya kadar.
- Swap: `tmp = A[J+1]; A[J+1] = A[J]; A[J] = tmp`.
- İyileştirilmiş Bubble Sort: bir turda hiç swap yoksa dur. Best case $O(N)$.
- Selection Sort: her turda en küçüğün indisini bul, tur sonunda turun ilk elemanıyla yer değiştir. Best ve worst case $O(N^2)$; tur başına bir swap.
- Insertion Sort: `key = A[I]`, büyükleri sağa kaydır, `key`'i boşluğa yaz. Best case $O(N)$, worst case $O(N^2)$; küçük veri setleri için çok iyi.
- $O(n \log n)$ algoritmalar: Merge Sort, Heap Sort, Quick Sort (Quick Sort'un worst case'i $O(n^2)$).
- Time complexity: yapılan işlem sayısı. Space complexity: kullanılan ek bellek miktarı (ek dizi, ek matris).
- Merge operation: iki indis, küçük olanı yaz, onun indisini artır; biten diziden sonra kalanları ekle. $O(N+M)$.

## Detaylı Açıklamalar

- Bubble Sort akış diyagramı (ekrandan, 00:25:00)
  - Diyagram şöyledir (indisler 1'den başlar):

```text
START
Oku: N, A[N]
I <- 1'den N-1'e, adım 1:
    J <- 1'den N-I'ya, adım 1:
        A[J] > A[J+1] ise:
            tmp = A[J+1]
            A[J+1] = A[J]
            A[J] = tmp
STOP
```

  - Hoca `9 8 3 2 7 6` dizisinde ($N=6$) değişken tablosu tuttu. $I=1$ iken $J$ 1'den 5'e gider ve 9 en sona taşınır. $I=2$ iken $J$ 1'den 4'e gider ve 8 sondan ikinci konuma yerleşir. Beş tur sonunda dizi sıralanır; son turu atmaya gerek yoktur, çünkü o noktada en küçük eleman zaten baştadır.
- İyileştirilmiş Bubble Sort akış diyagramı (ekrandan, 00:40:00)
  - Derste kurulan diyagramda `swap = 0` "bu turda yer değiştirme oldu, devam et" anlamında kullanıldı:

```text
START
Oku: N, A[N]
I = 1, swap = 0
swap = 0 olduğu sürece:
    swap = 1                     (değişiklik olmayacağı varsayılır)
    J <- 1'den N-I'ya, adım 1:
        A[J] > A[J+1] ise:
            tmp = A[J+1]; A[J+1] = A[J]; A[J] = tmp
            swap = 0             (bir değişiklik oldu)
    I = I + 1
STOP
```

  - Bir öğrenci `while` koşuluna ayrıca $I < N$ eklenip eklenmeyeceğini sordu; dizi sıralandığında döngü zaten sona erdiği için gerekmediği sonucuna varıldı.
  - Swap ayarının yeri önemlidir: bayrak yer değiştirme anında "çık" anlamına gelecek şekilde ayarlanırsa döngü erken biter. Bayrak her turun başında "değişiklik yok" diye kurulmalı, swap olunca "değişiklik var" yapılmalıdır.
  - `1 2 3 5 4` örneğinde birinci turun sonunda dizi sıralanmış olur; ama bu ancak ikinci turda, hiç yer değiştirme olmadığında anlaşılır.
- Selection Sort akış diyagramı (ekrandan, 01:00:00)

```text
START
Oku: N, A[N]
I <- 1'den N-1'e, adım 1:
    kucuk = I
    J <- I+1'den N'e, adım 1:
        A[J] < A[kucuk] ise:
            kucuk = J
    tmp = A[kucuk]
    A[kucuk] = A[I]
    A[I] = tmp
STOP
```

  - Derste yazılan ilk taslakta iki hata bulundu. Birincisi `kucuk = 1` ataması döngülerin dışındaydı; oysa her turun başında turun ilk elemanı en küçük kabul edilmelidir, bu yüzden `kucuk = I` dış döngünün içine, iç döngüden önce yazılır. İkincisi swap adımında `A[J]` kullanılmıştı; döngüden çıkınca $J$ son indiste kaldığı için en küçük eleman yanlışlıkla son elemanla değişirdi. Doğrusu `A[I]` ile yer değiştirmektir.
- Insertion Sort akış diyagramı (ekrandan, 01:45:00)

```text
START
Oku: N, A[N]
I <- 1'den N-1'e, adım 1:
    key = A[I]
    J = I - 1
    J >= 1 VE key < A[J] olduğu sürece:
        A[J+1] = A[J]
        J = J - 1
    A[J+1] = key
STOP
```

  - Önce `A[I] < A[J]` koşuluyla ve `key` olmadan bir taslak denendi. Kaydırma sırasında `A[I]` üzerine yazıldığı için eldeki değer kayboluyordu; bu yüzden değer `key` değişkeninde saklandı. Ayrıca dizinin başını geçmemek için `J >= 1` koşulu eklendi.
  - `J = I - 1` ile başlanır; böylece ilk kaydırma işlenen elemanın üzerine yapılır. Döngüden çıkınca `key`, `A[J+1]` konumuna yazılır.

> **Ders sonrası not:** Tahtadaki diyagramda dış döngü `I <- 1`'den `N-1`'e gidiyor; hoca "I yalnız tur sayısını tutuyor, 2'den başlatmaya gerek yok" dedi. Oysa `key = A[I]` ifadesinde $I$ indis olarak kullanılır. $I = 1$ turu boşa geçer (eleman kendi üzerine yazılır), son eleman `A[N]` ise hiç işlenmez. Python ile denendiğinde `1 5 3 4 2 8 6` dizisi bu sınırlarla `1 2 3 4 5 8 6` olarak kalır. Doğrusu, 1 tabanlı indislerle dış döngünün `I <- 2`'den `N`'e gitmesidir; bu durumda sonuç `1 2 3 4 5 6 8` olur.

- Neden Insertion Sort, Bubble Sort'tan farklıdır?
  - Bubble Sort'ta iki elemanın yeri değiştirilir (üç atama). Insertion Sort'ta eleman yalnız bir sağa kaydırılır (tek atama).
  - Eleman her seferinde ikili swap'lerle taşınmaz, doğrudan olması gereken yere yerleştirilir. Sıralı bir dizi verilirse hiçbir turda iç döngüye girilmez; yalnız dış döngü taranır ve iş biter.
- Merge Sort'un kısa gösterimi (ekrandan, 01:55:00)
  - `1 3 2 | 5 4 6` dizisi ikiye bölünür; parçalar küçültülüp sıralanır (`1 2 3` ve `4 5 6`), sonra birleşerek `1 2 3 4 5 6` elde edilir. Ayrıntısı ileriki derslerde (veri yapıları ve algoritmalar, algoritma analizi) görülecektir.
  - Bir öğrenci eklenecek yeri sağdan sola tek tek aramak yerine ikili arama mantığıyla bulmayı önerdi. Hoca sırasız bir dizide ikili arama mantığının uygulanamayacağını söyledi ve fikri akış diyagramıyla denemesini önerdi.
- Merge operation'ın kullanım örneği
  - Hoca bir sınavın A ve B kitapçıklarının ayrı ayrı sıralanmış puan listelerini örnek verdi: A için `5 6 9 11`, B için `3 4 7 8 12`. İki liste birleştirilince büyükten küçüğe `12 11 9 8 7 6 5 4 3` sıralaması oluşur. Yerleştirme bu birleşik sıralamaya göre yapılır.
  - Algoritma: A için $I$, B için $J$, yeni dizi C için $K$ indisi tutulur. `A[I] < B[J]` ise true kolunda `A[I]` yazılır ve $I$ artırılır; false kolunda `B[J]` yazılır ve $J$ artırılır. Her yazmada $K$ artırılır. Hangi dizinin önce biteceği verilere bağlıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
