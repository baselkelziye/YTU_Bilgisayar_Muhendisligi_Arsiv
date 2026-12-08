# Ders 10 Çalışma Özeti: Açgözlü Algoritmalar, Böl ve Yönet ve Merge Sort

## Genel Konular

- Önceki ödev sorusunun çözüm mantığı (tekrar eden en uzun alt dize)
  - Örtüşmeyen tekrarlar arandığı için bir alt dizenin uzunluğu en fazla $n/2$ olabilir. Aramaya $n/2$ uzunluğundan başlanır ve uzunluk küçültülür.
  - Her uzunluk için alt dizeler bir dize arama algoritmasıyla (Boyer-Moore ya da brute force) metinde aranır, örtüşmeyen geçişler sayılır.
  - Sonuç, olası en büyük uzunluktakiler içinde sayısı 1'den büyük olandır.
  <!-- BELİRSİZ: Ödev sorusunun tam metni altyazıda ve karelerde yok; yalnız hocanın sözlü anlattığı çözüm mantığı aktarıldı. -->
- Açgözlü (greedy, hırslı) algoritmalar
  - Problem, bir dizi seçimden geçilerek parça parça çözülür. Her adımda o anki seçeneklerden biri seçilir, uygulanır ve sonraki adıma geçilir (ekrandan, 00:30:00).
  - Her seçim üç koşulu sağlamalıdır: yapılabilir (feasible), yerel en iyi (locally optimal) ve geri alınamaz (irrevocable).
  - Bazı problemlerin tüm örnekleri için optimal çözüm verir. Çoğu problemde bunu başaramasa da çözüme hızlı yakınsadığı için tercih edilir.
- Açgözlü algoritma örnekleri (ekrandan, 00:35:00)
  - Optimal çözüm verdiği problemler: bozuk para üstü vermek, en küçük yayılan ağaç (minimum spanning tree; Prim ve Kruskal), tek kaynaklı en kısa yol (Dijkstra), basit çizelgeleme problemleri (işçi-iş eşleştirme gibi), Huffman kodlama.
  - Optimale yakın çözüm (yaklaşım) verdiği problemler: gezgin satıcı problemi (traveling salesman), sırt çantası problemi (knapsack) ve diğer kombinatoryal optimizasyon problemleri.
- Bozuk para üstü verme
  - Paralar: 1 TL, 50, 25, 10, 5 ve 1 kuruş. 48 kuruş para üstü en az sayıda bozuk parayla verilmek isteniyor (ekrandan, 00:40:00).
  - Açgözlü kural: her adımda kalan miktarı en çok azaltan, yani kalandan büyük olmayan en büyük bozuk parayı ver.
  - Sonuç: 25, 10, 10, 1, 1, 1 kuruş; toplam 6 bozuk para.
- Huffman kodlama (tekrar)
  - Her adımda frekansı en düşük iki düğüm birleştirilip yeni bir ara düğüm olarak eklenir. Ortalama kod uzunluğu 2,25 bit, sabit uzunlukta 3 bit; sıkıştırma oranı %25 (ekrandan, 00:45:00).
- Satranç tahtasında at problemi
  - $100 \times 100$ tahtanın bir köşesindeki atı çapraz köşeye en az hamleyle götürmek için açgözlü yaklaşım: her adımda atı hedefe en çok yaklaştıran L hamlesini seç.
- Algoritmik çözüm yaklaşımları
  - Brute force: hiçbir şeyi sorgulamadan düz ilerler ($a^n$ için $n$ kez çarpma, selection/bubble sort, brute force dize arama).
  - Greedy: her adımda yerel en iyi seçimi uygular (Huffman).
  - Decrease and conquer: problemi küçülterek çözer ($a^n = a^{n-1} \cdot a$, insertion sort, Josephus problemi).
  - Divide and conquer: problemi aynı tipte küçük problemlere böler.
- Böl ve yönet (divide and conquer)
  - Problem genellikle eşit boyutlu, aynı tipte küçük problemlere ayrıştırılır. Alt problemler genellikle rekürsif olarak bölünemeyecek kadar küçültülür ve çözülür. Gerektiğinde alt çözümler birleştirilerek nihai çözüm oluşturulur (ekrandan, 01:20:00).
  - İki ayrı soru vardır: nasıl bölünecek ve alt çözümler nasıl birleştirilecek.
  - Her zaman brute force'tan daha etkili olacak diye bir şart yoktur. En büyük avantajı kolayca paralelleştirilebilmesidir.
- Top-down merge sort
  - Dizi ortadan ikiye bölünür, parçalar tek elemana inene kadar bölünmeye devam eder. Tek elemanlı dizi zaten sıralıdır.
  - Asıl iş birleştirme (merge) aşamasındadır: sıralı iki parça, sıralama bozulmadan birleştirilir.
  - Merge işlemi için yardımcı (auxiliary) bir diziye kopyalama gerekir; ek bellek $O(n)$ olur.
  - Karmaşıklık: $O(n \log n)$.
- Bottom-up merge sort
  - Bölme yapılmaz; alt dizi boyutu (size) 1'den başlar, her turda 2 ile çarpılır. Önce birlikler ikililere, ikililer dörtlülere, dörtlüler sekizlilere birleştirilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Açgözlü seçim geri alınamaz.
  - Sonradan "şu hamleyi yapsaydım daha iyi olurdu" denemez; geleceğe dair bilgi ya da hafıza tutulmaz. Bu yüzden çoğu problemde optimal çözüm garanti değildir.
  - Örneğin 24 kuruşluk bir para olsaydı 48 kuruş iki tane 24 kuruşla verilebilirdi, ama açgözlü yöntem önce 25 kuruşu verir ve bunu kaçırır.
- Bozuk para probleminde açgözlü yöntemin optimal olmasının nedeni para değerlerinin yapısıdır.
  - 1, 5, 10, 25 gibi katlanan değerler sayesinde açgözlü seçim en az parayı verir. Arada başka değerler (ör. 24 kuruş) olsaydı başka türlü davranmak gerekebilirdi.
- Böl ve yönet her zaman brute force'tan iyi değildir.
  - Getirdiği en büyük kolaylık paralelleştirmedir. Alt problemlerin birbirini beklememesi, bağımsız çözüm üretmesi gerekir. Bölme ve birleştirmenin ek yükü (overhead) unutulmamalıdır.
- Merge sort'ta bölmenin maliyeti yoktur; maliyet birleştirmededir.
  - Merge sort'un en zayıf noktası birleştirme için dizinin kopyalanmasıdır: $n$ elemanlı dizi için $n$ boyutunda ek bellek gerekir (ör. 16 GB veri için 16 GB kopya).
  - Bellek kısıtı varsa merge sort uygun olmayabilir; bellek sorun değil ve paralel çalışma isteniyorsa iyi bir seçimdir. Her açıdan en iyi tek yöntem yoktur ("no free lunch").
- Merge sort'ta eşit elemanlardan önce soldaki (başa yakın olan) alınır.
  - Böylece girdide önce gelen eşit eleman çıktıda da önce gelir.
- Teoriyi pekiştirmek için merge sort'un top-down ve bottom-up sürümlerini kendiniz kodlayın.

## Kısa Tekrar Notları

- Greedy: her adımda yapılabilir, yerel en iyi ve geri alınamaz seçim.
- Greedy'nin optimal olduğu problemler: bozuk para, MST, tek kaynaklı en kısa yol, basit çizelgeleme, Huffman.
- Greedy'nin yaklaşık çözdüğü problemler: gezgin satıcı, sırt çantası, kombinatoryal optimizasyon.
- 48 kuruş: 25 + 10 + 10 + 1 + 1 + 1, toplam 6 para.
- Huffman örneği: ortalama 2,25 bit, sabit uzunluk 3 bit, sıkıştırma $(3-2{,}25)/3 = \%25$.
- Böl ve yönet: böl, alt problemleri çöz, birleştir; kolay paralelleşir.
- Merge sort: $mid = lo + (hi-lo)/2$; sol yarı, sağ yarı, sonra merge.
- Merge sort zaman $O(n \log n)$, ek bellek $O(n)$.
- Top-down: yukarıdan aşağı böl, soldan sağa birleştir. Bottom-up: size = 1, 2, 4, 8, ... ile aşağıdan yukarı birleştir.

## Detaylı Açıklamalar

- **Açgözlü yaklaşımın mantığı.** Problemi çözerken her aşamada yapılabilecek birkaç hamle vardır (satrançta atı ya da fili oynamak gibi). Açgözlü algoritma bu hamlelerden belli bir ölçüte göre en iyisini seçer, uygular ve bir sonraki adıma geçer. Seçim önce yapılabilir olmalıdır. Ardından o anki seçenekler içinde en iyisi olmalıdır. Son olarak seçim geri alınamaz. Geri dönüş olmadığı için yöntem çoğu problemde optimumu kaçırabilir. Buna karşılık sürekli ileri gittiği için hızlıdır ve optimale yakın bir çözümü kısa sürede verir. Sırt çantası problemi örneğinde her paketin bir ağırlığı ve değeri vardır (küçük ama değerli bir yüzük, ağır ama ucuz bir un paketi gibi). Amaç çantayı en yüksek değerle doldurmaktır. Problemin tam sürümü polinom zamanda çözülemeyen problemlere örnektir. Açgözlü yaklaşım polinom zamanda optimale yakın bir çözüm bulabilir.
- **Bozuk para örneği.** 52 kuruşluk alışverişte 1 lira verilirse 48 kuruş para üstü gerekir. 50 kuruş 48'den büyük olduğu için verilemez. Bu yüzden önce 25 kuruş verilir ve kalan 23 kuruşa düşer. 25 kuruş yine verilemez, bir 10 kuruş verilir ve 13 kuruş kalır. Bir 10 kuruş daha verilir ve 3 kuruş kalır. 5 kuruş verilemez, kalan üç tane 1 kuruşla tamamlanır. Toplam 6 bozuk para verilmiş olur. Bir öğrenci 24 kuruşluk bir para olsaydı ne olacağını sordu. Açgözlü yöntem yine önce 25 kuruşu verir. Hâlbuki iki tane 24 kuruş, 48'i iki parayla öderdi. Bu, açgözlü yöntemin optimalliğinin para değerlerine bağlı olduğunu gösterir.
- **Huffman kodlama.** Karakterler ve frekansları: A 0,35; B 0,1; C 0,2; D 0,2; boşluk 0,15 (ekrandan, 00:45:00). Önce en düşük iki frekans (B 0,1 ve boşluk 0,15) birleştirilip 0,25'lik düğüm olur. Sonra C ve D (0,2 + 0,2) birleşip 0,4 olur. Ardından 0,25 ile A (0,35) birleşip 0,6 olur. En son 0,4 ile 0,6 birleşip 1,0'lık kök oluşur. Kodlar şöyledir: A = 11, B = 100, C = 00, D = 01, boşluk = 101. Ortalama kod uzunluğu $0{,}35\cdot2 + 0{,}1\cdot3 + 0{,}2\cdot2 + 0{,}2\cdot2 + 0{,}15\cdot3 = 2{,}25$ bittir. 5 karakter için sabit uzunlukta 3 bit gerekir ($2^2 = 4 < 5 \le 2^3 = 8$). Sıkıştırma oranı $(3-2{,}25)/3 \cdot 100 = \%25$ olur.
  - **Ders sonrası not:** Hoca bir yerde (00:33:46) Huffman'da "frekansı en yüksek olanlar birleştirilir" dedi; doğrusu her adımda frekansı **en düşük** iki düğümün birleştirilmesidir. Hoca örneği anlatırken (00:43:14) bunu doğru söyledi.
- **At problemi.** $100 \times 100$ bir satranç tahtasının bir köşesindeki at karşı çapraz köşeye en az hamleyle götürülmek isteniyor. Derste öğrenciler şu fikirleri önerdi: olası L hamlelerini listelemek, iki tür L hamlesini dönüşümlü yapmak. Hep aynı L hamlesi yapılırsa bir eksende 100 adım ilerlerken diğerinde 50 adımda kalınır ve hedefe varılamaz. Hocanın açgözlü çözümü şudur: her adımda, bulunulan konumdan hedefe uzaklığı (Öklid uzaklığı) en çok azaltan hamle seçilir. Bir öğrenci Öklid yerine Manhattan uzaklığının daha hızlı hesaplanacağını söyledi. Tahta boyutu (99 × 99, 101 × 101) değişirse geri adım gerekebilir. Açgözlü yöntem geri gidemediği ve hafıza tutmadığı için problemin bu yönteme uygun olması gerekir.
- **Böl ve yönet ve merge sort.** $n$ elemanlı bir diziyi sıralamak için dizi ortadan iki $n/2$'lik parçaya bölünür. Her parça kendi içinde sıralanır, sonra iki sıralı parça birleştirilir. Bölme işlemi rekürsif olarak tek elemana kadar sürer. Örneğin 8 elemanlı bir dizi önce 4 + 4, sonra 2 + 2 + 2 + 2, en son sekiz tane tek elemanlı parçaya ayrılır. Tek elemanlı parçalar sıralıdır, çünkü kendinden sonra gelen bir eleman yoktur. Bu yüzden "sıralama" adımının maliyeti yoktur. Maliyet, sıralı parçaları sırayı bozmadan birleştiren merge adımındadır.
- **Top-down merge sort akışı (ekrandan, 01:35:00).** `MergeSort(A, lo, hi)`: `lo < hi` ise önce `mid ← lo + (hi − lo)/2` hesaplanır. Sonra `MergeSort(A, lo, mid)` ve `MergeSort(A, mid+1, hi)` çağrılır, en son `Merge(A, lo, mid, hi)` yapılır. `lo < hi` değilse bölünecek bir şey kalmamıştır ve fonksiyon durur.
- **Merge akışı (ekrandan, 01:40:00).** `i ← lo`, `j ← mid+1` atanır. Önce `k = lo..hi` için `Aux[k] ← A[k]` kopyası alınır; ek bellek $O(n)$ buradan gelir. Sonra `k = lo..hi` için şu kurallar uygulanır:
  - `i > mid` ise sol taraf bitmiştir: `A[k] ← Aux[j]`, `j ← j+1`.
  - `j > hi` ise sağ taraf bitmiştir: `A[k] ← Aux[i]`, `i ← i+1`.
  - `Aux[j] < Aux[i]` ise `A[k] ← Aux[j]`, `j ← j+1`.
  - Aksi durumda (eşitlik dahil) `A[k] ← Aux[i]`, `i ← i+1`.
- **Merge izi (ekrandan, 01:45:00).** Girdi `E E G M R | A C E R T` (10 eleman, sıralı iki beşli). Adımlar: A (sağdan), C (sağdan), E (soldan), E (soldan), E (sağdan), G, M, R (soldan), R (sağdan), T. Çıktı `A C E E E G M R R T` olur. Eşit E'lerde önce soldaki alındığı için girdide önce gelen E çıktıda da önce gelir.
  - **Ders sonrası not:** Hoca eşit elemanların göreli sırasını koruma özelliğine "in place" dedi. Bu özelliğin doğru adı **kararlılıktır (stable)**. "In place" ise ek bellek kullanmadan sıralamak demektir. Ek $O(n)$ dizi kullanan bu merge sort in-place değildir.
- **Hocanın yazdığı C kodu (ekrandan, 01:50:00).** Kod küçük bir girdiyle (8 3 2 9 7 1 5 4 ve MERGESORTEXAMPLE) ajan tarafından test edildi ve doğru sıraladı:

```c
void mergesort(int a[], int l, int r){
  int m=(r+l)/2;
  if (r<=l) return;
  mergesort(a,l,m);
  mergesort(a,m+1,r);
  merge(a,l,m,r);
}
...
int aux[N];
...
void merge(int a[],int l, int m, int r){
  int i, j, k;
  for (i=m+1;i>l; i--) aux[i-1]=a[i-1];
  for (j=m;j<r; j++) aux[r+m-j]=a[j+1];
  for (k=l;k<=r; k++)
    if (aux[j]<aux[i])
      a[k]=aux[j--];
    else
      a[k]=aux[i++];
}
```

  - Bu kodda sağ yarı `aux` dizisine ters sırada kopyalanır. Böylece `i` soldan, `j` sağdan birbirine yaklaşır ve "taraf bitti mi" kontrolüne gerek kalmaz.
  - **Ders sonrası not:** Sağ yarıyı ters kopyalayan bu sürüm, büyük olasılıkla kararlı değildir. Ajanın testinde sağ yarıdaki eşit elemanların sırası değişti. Kararlılık isteniyorsa slayttaki dört koşullu merge kullanılmalıdır.
- **Tek sayıda eleman.** Bir öğrenci eleman sayısı tek olunca ne olacağını sordu. Tam sayı bölmesi yapıldığı için iki taraf arasında bir eleman fark olur ve bir tarafta bir bölme işlemi daha gerekir. Ekrandaki 9 elemanlı örnekte orta nokta 4'tür.
  - **Ders sonrası not:** Hoca 9 elemanlı örnekte sol tarafa 0-3, sağ tarafa 4-8 indislerini yazdı. Ancak koddaki `mergesort(a,l,m)` çağrısı orta noktayı sol tarafa katar. Bu yüzden $m = (0+8)/2 = 4$ için sol taraf 0-4 (5 eleman), sağ taraf 5-8 (4 eleman) olur.
- **Örnekler (ekrandan, 01:55:00 ve 02:05:00).**
  - 8 3 2 9 7 1 5 4 dizisi sırasıyla 8 3 2 9 | 7 1 5 4, ardından 8 3 | 2 9 | 7 1 | 5 4 olarak bölünür. İkililer 3 8, 2 9, 1 7, 4 5 olarak birleşir. Dörtlüler 2 3 8 9 ve 1 4 5 7 olur. Sonuç 1 2 3 4 5 7 8 9'dur.
  - MERGESORTEXAMPLE (16 karakter) için sol sekizli E E G M O R R S, sağ sekizli A E E L M P T X olur. Sonuç A E E E E G L M M O P R R S T X'tir.
- **Karmaşıklık.** Bölme işlemi yüksekliği $\log n$ olan ikili bir ağaç oluşturur (8 eleman için $\log_2 8 = 3$ seviye). Her seviyede toplam $n$ elemanlık birleştirme işi yapılır. Bu yüzden zaman karmaşıklığı $O(n \log n)$ olur. Daha ayrıntılı bakılırsa her merge'de $2n$ kopya, $2n$ geri taşıma ve $2n$ karşılaştırma için dizi erişimi yapılır. Toplam yaklaşık $6n \log n$ dizi erişimi eder. Büyük O gösteriminde katsayı atıldığı için sonuç $O(n \log n)$'dir.
- **Bottom-up merge sort (ekrandan, 02:20:00).** Size 1 iken komşu elemanlar ikililer halinde birleşir: EM, GR, ES, OR, ET, AX, MP, EL. Size 2'de dörtlüler oluşur: EGMR, EORS, AETX, ELMP. Size 4'te sekizliler oluşur: EEGMORRS ve AEELMPTX. Size 8'de tüm dizi birleşir: AEEEEGLMMOPRRSTX. Dizi boyutu 2'nin kuvveti değilse sondaki parçanın sağ sınırı $\min(i + 2s - 1,\ n-1)$ alınır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
