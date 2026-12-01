# Ders 22 Çalışma Özeti

## Genel Konular

- Böl ve yönet (divide and conquer) yaklaşımının tekrarı
  - Büyük problem aynı türden, genelde eşit büyüklükte alt problemlere bölünür; alt problemler çoğunlukla özyinelemeli (recursive) çözülür; gerekirse alt çözümler birleştirilerek asıl problemin çözümü elde edilir (ekrandan, 00:10:00).
  - Bilgisayar mühendisliğinde problem çoğunlukla ikiye bölünür; üç ya da daha fazla parçaya bölen algoritmalar da vardır.
  - Özyinelemede durma noktası (base case) doğru belirlenmezse sonsuz çağrı oluşur.
  - Böl ve yönet her probleme uygulanabilir ama uygulanmamalıdır: her fonksiyon çağrısının bir maliyeti (overhead) vardır. Basit (brute force) çözümle aynı karmaşıklığı veriyorsa tercih edilmez.
- Merge sort tekrarı
  - Bölme aşamasında hiçbir iş yapılmaz, tek eleman kalana kadar ikiye bölünür; asıl iş birleştirme (merge) aşamasındadır.
  - Slayttaki örnek: 8 3 2 9 7 1 5 4 dizisi üç bölme adımında tek elemanlara iner, birleştirmeyle 1 2 3 4 5 7 8 9 elde edilir (ekrandan, 00:20:00).
  - Karmaşıklık her durumda (best, average, worst) $O(n \log n)$; ek bellek $O(n)$; kararlı (stable).
  - Yineleme bağıntısı: $T(n) = 2T(n/2) + O(n)$; master teorem ile $T(n) = O(n \log n)$ (ekrandan, 00:25:00).
- Kararlılık (stability)
  - Aynı değere sahip elemanların sıralama sonrasında ilk verildikleri göreli sırayı koruması.
  - Merge sort, insertion sort, bubble sort ve counting sort kararlıdır; quicksort ve heapsort kararlılığı garanti etmez.
- Quicksort tekrarı ve Hoare bölmesi
  - Her turda seçilen pivot dizide olması gereken yere yerleştirilir; küçükler soluna, büyükler sağına taşınır. Birleştirme aşamasında iş yapılmaz.
  - Pivot seçimi: ilk eleman, son eleman ya da median-of-three (ilk, orta ve son elemanın ortancası).
  - Slayttaki örnek: 5 3 1 9 8 2 4 7 dizisinde ilk bölme sonunda pivot 5, 4. indise yerleşir (ekrandan, 00:35:00).
  - Quicksort ve HoarePartition sözde kodu (ekrandan, 00:50:00).
  - Karmaşıklık: best ve average $O(n \log n)$, worst $O(n^2)$ (sıralı ya da sıralıya yakın dizide, ilk eleman pivot iken).
- Karşılaştırmasız sıralama: counting sort ve radix sort
  - Karşılaştırmalı sıralamalarda alt sınır $n \log n$'dir; tamsayı sıralamalarında bu sınır geçerli değildir.
  - Counting sort: en büyük eleman bulunur, o boyutta sayaç dizisi açılır, her değerin kaç kez geçtiği sayılır, kümülatif toplam alınır, elemanlar çıktı dizisine doğrudan yerleştirilir. Karmaşıklık $O(n+k)$.
  - Radix sort: sayılar basamak basamak (birler, onlar, yüzler) counting sort mantığıyla sıralanır. Karmaşıklık $O(d(n+k))$; $d$ basamak sayısı, $k$ taban.
- Sıralama algoritmalarının karşılaştırılması
  - Best, worst, average, bellek ve kararlılık tablosu (ekrandan, 01:25:00).
  - Quicksort ile merge sortun karşılaştırma tablosu: ek bellek, verimlilik, iç/dış sıralama, kararlılık, tercih edildiği yapı, referans yerelliği (ekrandan, 01:55:00).
- Quiz sorularının çözümü
  - Min-heap'e ekleme ve min-heap'ten silme, Kruskal ve Prim (MST), bağlı bileşen sayısı, Huffman kodu, en küçük elemanı silmenin karmaşıklığı, böl ve yönete uygun problemler.

## Hocanın Özellikle Vurguladığı Kısımlar

- Özyineleme önemli bir konudur
  - Fonksiyonun kendini çağırması ve durma noktasının doğru belirlenmesi kritik.
- Böl ve yönet yalnız avantaj getirdiğinde kullanılmalı
  - Brute force ile aynı karmaşıklık çıkıyorsa fonksiyon çağrısı overhead'i yüzünden tercih edilmez.
  - Hocanın örneği: $a^n$'i $n$ kez çarparak hesaplamak yerine böl ve yönetle hesaplamak, aynı sayıda çarpma yaptığı için bir şey kazandırmaz.
- Quicksortun karmaşıklık kısmı not alınmalı
  - Hoca slayttaki quicksort karmaşıklık analizini önemli diye not aldırdı; quicksortun kararlı olmadığını bir kez daha hatırlattı.
- Best case'te $n \log n$'den iyi karşılaştırmalı algoritmalar vardır
  - İyileştirilmiş bubble sort (turda yer değiştirme olup olmadığını kontrol eden sürüm) ve insertion sort sıralı dizide $O(n)$ çalışır. Standart bubble sortun best case'i $O(n)$ değildir.
- Counting sortun dezavantajı
  - Sayaç dizisinin boyutu en büyük elemana bağlıdır; elemanların çoğu küçük, biri çok büyükse (örneğin 800) büyük bir dizi açmak gerekir.
  - Kümülatif toplamın karmaşıklığı $O(n)$ değil $O(\max)$'tır.
- Sıralı dizide en küçük elemanı silmek $O(1)$ değil $O(n)$'dir
  - Silmeden sonra elemanlar kaydırılmalıdır; quizde en çok bu maddede hata yapıldı.
- Fibonacci sayıları böl ve yönetle değil, dinamik programlamayla çözülür
  - Önceki alt problemlerin sonucu sonraki adıma taşınır; veri ikiye bölünmez.

## Kısa Tekrar Notları

- Böl ve yönet: böl, alt problemleri (genelde özyinelemeli) çöz, birleştir.
- Merge sort: $O(n \log n)$ her durumda, $O(n)$ ek bellek, kararlı, paralelleştirmeye açık.
- Merge işlemi: toplam $n$ eleman için en kötü $n-1$ karşılaştırma, $O(n)$.
- $T(n) = 2T(n/2) + O(n) \Rightarrow O(n \log n)$ (master teorem ya da geriye doğru yerine koyma).
- Quicksort: best/average $O(n \log n)$, worst $O(n^2)$, bellek $\log n$ ile $n$ arası, kararlı değil.
- Hoare bölmesi: $p = A[l]$, $i$ soldan $A[i] \ge p$ olana, $j$ sağdan $A[j] \le p$ olana kadar ilerler, yer değiştirir; $i \ge j$ olunca $A[l]$ ile $A[j]$ değişir.
- Heapsort: her durumda $O(n \log n)$, $O(1)$ bellek, kararlı değil.
- Insertion sort ve iyileştirilmiş bubble sort: best $O(n)$, worst/average $O(n^2)$, $O(1)$ bellek, kararlı.
- Counting sort: $O(n+k)$ zaman, $O(k)$ ek bellek, kararlı; $k$ sabitse $O(n)$.
- Radix sort: $O(d(n+k))$, kararlı, LSD sürümünde birler basamağından başlar.
- Quicksort diziler için, merge sort bağlı listeler için tercih edilir; quicksortun referans yerelliği iyidir.
- Kruskal kenarları artan ağırlıkla işler, bu doğruluğu garanti eder (açgözlü yaklaşım).
- Prim'in $O(E + V\log V)$ karmaşıklığı için öncelikli kuyruk kullanılır.
- Binary min-heap'te en küçük elemanı silmek $O(\log n)$.

## Detaylı Açıklamalar

- **Böl ve yönet ne zaman kullanılmaz?** Hoca, $a^n$ değerini hesaplama örneğini verdi: değeri art arda çarparak (iteratif) hesaplamak yerine böl ve yönetle hesaplamak, sonunda aynı sayıda çarpma yapar ve buna ek olarak özyinelemeli fonksiyon çağrılarının maliyetini getirir. Merge sort ve quicksortta ise bölme gerçek bir kazanç sağlar ($n^2$ yerine $n \log n$). Bu yüzden doğrudan akla gelen basit yöntemle aynı karmaşıklıkta çözülebilen problemlerde böl ve yönet tercih edilmez.

> **Ders sonrası not:** $a^n$ örneğinde $a^{n/2}$ bir kez hesaplanıp karesi alınırsa çarpma sayısı büyük olasılıkla $O(\log n)$'e iner. Hocanın "aynı sayıda çarpma" ifadesi, iki yarının ayrı ayrı hesaplandığı sürüm için geçerlidir.

- **Merge sortun karmaşıklığı.** Bölme $O(1)$ sürer (ortanın bulunması), iki yarının çözümü $2T(n/2)$, birleştirme $O(n)$ sürer (ekrandan, 00:25:00). $\log n$ çarpanı bölme derinliğinden gelir: 8 eleman üç adımda tek elemanlara iner. $n$ çarpanı her seviyedeki birleştirmeden gelir. İki ayrı dizi $n$ ve $m$ elemanlı olsaydı birleştirme $O(n+m)$ olurdu. Hoca ayrıntılı analizin (geriye doğru yerine koyma, master teorem) sonraki yılın algoritma analizi dersinde işleneceğini söyledi.
- **Merge sortun avantaj ve dezavantajları.** Karşılaştırmalı algoritmalar arasında teorik olarak en iyi karmaşıklığa sahiptir, kararlıdır ve paralelleştirilebilir. Parçalar net tanımlandığı için bölme ve birleştirme görevleri farklı iş parçacıklarına ya da çekirdeklere dağıtılabilir; hoca bunu bir resmin parçalara ayrılıp her parçasında ayrı işlem yapılmasına benzetti. Dezavantajı $O(n)$ ek bellek ihtiyacıdır.
- **Neden quicksort büyük dizilerde yavaşlayabilir?** Quicksortun performansı pivotun dizinin ortancasına yakın seçilmesine bağlıdır. Dizi büyüdükçe ortancayı seçmek zorlaşır; pivot uç değerlere yaklaştıkça karmaşıklık $O(n^2)$'ye gider. Sıralı bir dizide (örneğin 1 2 3 4 5) ilk eleman pivot olunca soldan gelen indis hemen durur ama sağdan gelen indis bütün diziyi gezer; $n-1$ özyinelemeli çağrının her biri doğrusal iş yaptığı için toplam $O(n^2)$ olur.
- **Hoare bölmesinin izlenmesi (5 3 1 9 8 2 4 7).** $i$ 3'ten, $j$ 7'den başlar. $i$, 9'da durur (9 > 5); $j$, 4'te durur (4 < 5); 9 ile 4 yer değiştirir. Sonra $i$ 8'de, $j$ 2'de durur; yer değiştirirler. İndisler birbirini geçince pivot 5, $j$'nin gösterdiği 2 ile yer değiştirir: 2 3 1 4 5 8 9 7. Sol parça (2 3 1 4) aynı şekilde 1 2 3 4 olur, sağ parça (8 9 7) 7 8 9 olur. Özyineleme ağacındaki bölme noktaları $s=4$, $s=1$, $s=2$, $s=6$'dır (ekrandan, 00:35:00; python ile doğrulandı).
- **Counting sort örneği (4 2 2 8 3 3 1).** En büyük eleman 8, sayaç dizisi 0..8 indisli açılır. Sayımlar: indis 1→1, 2→2, 3→2, 4→1, 8→1. Kümülatif toplam: 0 1 3 5 6 6 6 6 7 (ekrandan, 01:05:00). Her eleman için sayaç değeri bir azaltılır ve eleman o indise yazılır; örneğin 4 için $6-1=5$, 4 çıktı dizisinin 5. gözüne yazılır (ekrandan, 01:10:00). Sonuç: 1 2 2 3 3 4 8. Döngülerin karmaşıklığı: en büyük elemanı bulma $O(n)$, sayaç dizisini sıfırlama $O(\max)$, sayma $O(n)$, kümülatif toplam $O(\max)$; toplam $O(n+k)$ (ekrandan, 01:15:00).

> **Ders sonrası not:** Derste elemanlar giriş dizisinin başından başlanarak yerleştirildi. Kararlılığın korunması için yerleştirme döngüsü büyük olasılıkla dizinin sonundan başa doğru yürütülmelidir; baştan yürütüldüğünde sonuç yine sıralı olur ama eşit elemanların sırası tersine döner.

- **Radix sort örneği.** 121, 432, 564, 23, 1, 45, 788 sayıları için 788 boyutlu bir sayaç dizisi açmak yerine önce birler, sonra onlar, sonra yüzler basamağına göre kararlı biçimde sıralanır; sonuç 1, 23, 45, 121, 432, 564, 788 olur. Karmaşıklık $O(d(n+k))$; onluk tabanda $k$ en fazla 10'dur. Slayta göre 32 ya da 64 bitlik sayılarda ara sıralamalar çok yer kaplar, bu yüzden radix sort bellek açısından verimsiz kalır (ekrandan, 01:20:00). Radix sort 2 ya da 8 tabanındaki sayılar için de uygulanabilir.
- **Quicksort ve merge sort karşılaştırması.** Quicksortta bölünen parçaların boyutu değişkendir ve bölme için bir algoritma gerekir; merge sortta parçalar eşittir. Worst case: quicksort $O(n^2)$, merge sort $O(n \log n)$. Quicksort küçük veri setlerinde genelde daha hızlıdır, merge sort tutarlı bir performans gösterir. Ek bellek: quicksort az (yerinde), merge sort çok (yerinde değil). Sıralama yöntemi: quicksort iç (internal), merge sort dış (external). Kararlılık: quicksort değil, merge sort evet. Quicksort diziler, merge sort bağlı listeler için tercih edilir. Referans yerelliği: quicksort iyi, merge sort zayıf (ekrandan, 01:55:00). Referans yerelliği CPU önbelleği (L1, L2, L3) ile ilgilidir: yerinde çalışan quicksort veriyi önbellekte tutabilir; merge sortun ek alan ihtiyacı ek bellek erişimi gerektirir.
- **İki algoritmayı deneysel karşılaştırma.** Hoca, bir öğrencinin sorusu üzerine iki algoritmanın aynı veri grupları üzerinde $n = 10, 100, 1000, \dots$ gibi 10'un katlarıyla süre ölçümü yapılarak, deney birçok kez tekrarlanıp grafiğe dökülerek karşılaştırılabileceğini anlattı. Ortalama durumda ikisi de $n \log n$ olsa da baştaki sabitin quicksortta daha küçük olduğunu söyleyen kaynaklar vardır.
- **Quiz çözümleri.** Min-heap'e 8 eklenince 8, 15'in sol çocuğu olarak yerleşir ve sırayla 15, 13, 9, 1 ile karşılaştırılır. En küçük eleman silinince son eleman 17 köke gelir; 17 sırayla 9 ve 2, sonra 5 ve 3, sonra 4 ile karşılaştırılır. Kruskal'ın kenarları artan sırada işlemesinin sebebi doğruluğu garanti etmektir. Prim'in karmaşıklığını iyileştirmek için öncelikli kuyruk kullanılır. Fibonacci sayıları böl ve yönetle değil, dinamik programlamayla elde edilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
