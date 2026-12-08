# Ders 7 Çalışma Özeti: Heap Veri Yapısı, Heapsort, Öncelikli Kuyruk ve Huffman Ağacı

## Genel Konular

- Heap (yığın) kavramı ve adlandırma
  - Türkçede "yığın" ve "yığıt" sözcükleri hem stack hem heap için kullanıldığından derste "stack" ve "heap" adları korunur.
  - Aksi söylenmedikçe "heap" ile ikili heap (binary heap) kastedilir. Fibonacci heap, binom (binomial) heap ve pairing heap gibi başka heap türleri de vardır, ancak ders kapsamında değildir.
  - Veri yapısı olan heap, Java ya da Lisp'teki "heap space" (çöp toplayıcının yönettiği değişken saklama alanı) ile karıştırılmamalıdır; ikisi tamamen farklı kavramlardır.
- Heap'in tanımı
  - Bir düğümdeki değerin çocuklarındaki değerlerden küçük (ya da büyük) olmasını garanti eden, ağaç temelli bir veri yapısıdır (ekrandan, 00:15:00).
  - Tanım özyinelemelidir: heap'in herhangi bir düğümünü kök alan alt ağaç da heap'tir.
  - İkili heap neredeyse tam ikili ağaçtır (complete binary tree): son düzey hariç bütün düzeyler doludur, son düzey soldan başlayarak dolar.
  - Max-heap: $A[\text{parent}(i)] \ge A[i]$, en büyük eleman köktedir. Min-heap: $A[\text{parent}(i)] \le A[i]$, en küçük eleman köktedir (ekrandan, 00:15:00).
  - İkili arama ağacındaki gibi "küçük solda, büyük sağda" kuralı yoktur; tek şart ebeveynin çocuklarından büyük (ya da küçük) olmasıdır.
- Heap'in dizi ile gerçeklenmesi
  - Her düğüm bir dizi elemanına karşılık gelir: $A[1..A.length]$, $0 \le A.heap\_size \le A.length$, kök $A[1]$ (ekrandan, 00:20:00).
  - $i$ gözündeki düğüm için: ebeveyn $A[\lfloor i/2 \rfloor]$, sol çocuk $A[2i]$, sağ çocuk $A[2i+1]$.
  - Dizinin sıfırıncı gözü boş bırakılır (ya da başka bir bilgi için kullanılır); böylece indis hesapları sadeleşir.
  - Ebeveyn (çocuğu olan) düğümler dizinin ilk $\lfloor n/2 \rfloor$ elemanındadır.
  - Heap'in yüksekliği kökün yüksekliğidir ve tam ikili ağaç olduğu için $\lg n$ mertebesindedir.
  - Dinamik gerçekleme: değer, sol ve sağ çocuk işaretçisi tutan bir düğüm yapısı (struct), düğüm işaretçilerinden oluşan bir dizi ve heap boyutunu tutan bir yapı ile heap bellekte büyütülüp küçültülebilir.
- Bottom-up heap oluşturma (BUILD-MAX-HEAP) ve MAX-HEAPIFY
  - Adım 0: veriler verilen sırayla diziye yerleştirilir. Adım 1: en son (en sağdaki) ebeveyn düğümden başlanarak alt ağaç MAX-HEAPIFY ile heap yapılır. Adım 2: bir önceki ebeveyne geçilip Adım 1 tekrarlanır (ekrandan, 00:35:00).
  - MAX-HEAPIFY düğümü çocuklarıyla karşılaştırır; en büyük çocuk kendisinden büyükse yer değiştirir ve değişen alt ağaçta özyinelemeli olarak devam eder. Maliyeti $O(\lg n)$'dir.
  - BUILD-MAX-HEAP, $i = \lfloor n/2 \rfloor$'den 1'e kadar MAX-HEAPIFY çağırır; slaytta karmaşıklığı $O(n)$ olarak verilir.
- Heapsort
  - Dizi önce max-heap'e çevrilir; kökteki en büyük eleman dizinin o andaki son elemanıyla yer değiştirir, heap boyutu 1 azaltılır ve kök üzerinde MAX-HEAPIFY yapılır. Bu, en küçük eleman kalana kadar sürer (ekrandan, 01:00:00).
  - Toplam karmaşıklık en kötü ve ortalama durumda $O(n \lg n)$'dir.
- Öncelikli kuyruk (priority queue)
  - Her elemanın bir anahtar (öncelik) değeri vardır; elemanlar bu değere göre işlem görür. Max-priority queue max-heap ile, min-priority queue min-heap ile gerçeklenir.
  - Max-priority queue işlemleri: `insert`, `max`, `extract_max`, `increase_key` (ekrandan, 01:30:00). Min karşılıkları: `insert`, `min`, `extract_min`, `decrease_key`.
  - Örnek kullanım alanları: işletim sisteminde süreç zamanlayıcı, olay simülatörü, bankadaki sıra numaratörü.
- Alternatif heap oluşturma (top-down)
  - Heap boyutu 1 ile başlanır, elemanlar teker teker MAX-HEAP-INSERT ile eklenir (ekrandan, 02:20:00).
  - Aynı girdi için bottom-up ve top-down yöntemleri farklı heap'ler üretebilir.
- Huffman ağacı
  - Kayıpsız veri sıkıştırma için karakterleri kullanım sıklıklarına göre önceliklendirir; en sık kullanılan karaktere en kısa kodu, en az kullanılana en uzun kodu verir (ekrandan, 02:30:00).
  - Bir min-priority queue ile kurulur: en küçük frekanslı iki düğüm çekilir, toplam frekansla yeni bir ara düğüm oluşturulup kuyruğa geri eklenir; kuyrukta tek düğüm kalana kadar devam edilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Heap ile heap space aynı şey değildir
  - Java'daki heap space bir bellek alanıdır; bu derste konu edilen heap ise bir veri yapısıdır. Hoca ikisinin karıştırılmamasını özellikle istedi.
- Heap'in tek garantisi ebeveyn-çocuk ilişkisidir
  - Kardeşlerin sırası (hangisinin solda, hangisinin sağda olduğu) garanti edilmez. Hoca "küçükler solda, büyükler sağda" diye öğrenilmemesini vurguladı.
  - Tam ikili ağaç şartı da gereklidir: ebeveyn şartını sağlasa bile sol çocuğu eksik olan bir ağaç heap değildir.
- Heap'in en büyük avantajı
  - En büyük (ya da en küçük) elemana tek bakışta, $O(1)$ sürede erişilir. Öncelikli kuyruk bu özelliği kullanır.
  - Ekleme ve çıkarma işlemleri ağacın yüksekliği kadar, yani $O(\lg n)$ sürer. Öncelikli kuyruk sıralı bağlı liste gibi yapılarla da gerçeklenebilir, ama heap en düşük karmaşıklığı verir.
- Slayttaki MAX-HEAPIFY sözde kodunda hata
  - Slaytta "if largest = i then" yazıyor; hoca burada bir yanlışlık olduğunu söyledi. Doğrusu "if largest ≠ i then"dir: takas yalnızca en büyük eleman düğümün kendisi değilse yapılır.
- C kodunda sınır kontrolü
  - Örnek C kodunda `insert` heap boyutunu artırırken dizinin üst sınırını kontrol etmiyor. Hoca bu uç durum kontrolünün gerçek kodda mutlaka yapılması gerektiğini vurguladı.
- Bottom-up ve top-down aynı heap'i vermek zorunda değildir
  - 1, 2, 3 girdisi için bottom-up 3, 2, 1; top-down 3, 1, 2 heap'ini üretir. İkisi de geçerli bir max-heap'tir.
- Huffman ağacı heap değildir
  - Huffman ağacı min-priority queue (min-heap) kullanılarak kurulur, ama ortaya çıkan ağaç tam ikili ağaç olmadığı için heap değildir; sıradan bir ikili ağaçtır.

## Kısa Tekrar Notları

- İkili heap = tam ikili ağaç + heap şartı.
- Max-heap: ebeveyn ≥ çocuk, kökte en büyük. Min-heap: ebeveyn ≤ çocuk, kökte en küçük.
- Dizi gösterimi (1'den başlayarak): ebeveyn $\lfloor i/2 \rfloor$, sol $2i$, sağ $2i+1$.
- Ebeveynler dizinin ilk $\lfloor n/2 \rfloor$ elemanındadır; yükseklik $\lg n$ mertebesindedir.
- MAX-HEAPIFY: $O(\lg n)$, aşağı doğru iner.
- BUILD-MAX-HEAP: $\lfloor n/2 \rfloor$'den 1'e kadar MAX-HEAPIFY, $O(n)$.
- HEAPSORT: BUILD-MAX-HEAP, sonra $i = n$'den 2'ye kadar $A[1] \leftrightarrow A[i]$ ve MAX-HEAPIFY$(A, 1, i-1)$; toplam $O(n \lg n)$.
- HEAP-MAXIMUM: `return A[1]`, $O(1)$.
- EXTRACT-MAX: kök saklanır, son eleman köke konur, boyut 1 azalır, MAX-HEAPIFY; $O(\lg n)$.
- INCREASE-KEY: yeni anahtar atanır, ebeveyn küçük olduğu sürece yukarı taşınır; $O(\lg n)$.
- DECREASE-KEY (max-heap'te): yeni anahtar atanır, o düğümden MAX-HEAPIFY yapılır.
- INSERT: boyut 1 artar, son göze $-\infty$ konur, sonra INCREASE-KEY ile yeni anahtar atanır; $O(\lg n)$.
- Top-down oluşturma: elemanlar tek tek INSERT edilir; bottom-up ile farklı sonuç verebilir.
- Huffman: min-priority queue'dan iki en küçük çekilir, toplanır, ara düğüm olarak geri eklenir; tek düğüm kalınca ağaç biter. Sol kenar 0, sağ kenar 1.

## Detaylı Açıklamalar

### Heap'in Tanımı ve Örnekler

Heap, belirli bir kriteri sağlayan özel bir ağaçtır. İkili heap için iki şart vardır. Birincisi, ağaç tam ikili ağaç olmalıdır: son düzey hariç bütün düzeyler doludur ve son düzey soldan başlayarak doldurulur. İkincisi, heap şartı sağlanmalıdır: max-heap'te her ebeveynin değeri çocuklarının değerinden büyük ya da eşittir, min-heap'te küçük ya da eşittir. Tanım özyinelemelidir; herhangi bir düğümü kök alan alt ağaç da heap'tir. Bu şart bütün ebeveynlerde sağlanınca, tümevarımla max-heap'te en büyük elemanın, min-heap'te en küçük elemanın kökte olduğu garanti edilir.

Derste üç ağaç incelendi. Birincisi bir max-heap'tir: kök iki çocuğundan büyüktür ve çocuğu olan her düğüm de kendi çocuklarından büyüktür. İkincisinde bütün ebeveynler çocuklarından büyük olduğu halde bir düğümün sol çocuğu yoktur; ağaç tam ikili ağaç olmadığı için heap değildir. Üçüncüsünde 6 değerini taşıyan bir çocuk, 5 değerli ebeveyninden büyüktür; heap şartı bozulduğu için bu da heap değildir. <!-- BELİRSİZ: Bu üç ağacın slaytı karelerde görünmüyor; düğüm değerleri altyazıdan kısmen alınabildi. -->

### Dizi ile Gerçekleme

Heap boyutu sabitse tek bir dizi yeterlidir. Kök $A[1]$'e yazılır ve sıfırıncı göz boş bırakılır. Böylece $i$ gözündeki düğümün ebeveyni $\lfloor i/2 \rfloor$, sol çocuğu $2i$, sağ çocuğu $2i+1$ gözündedir (ekrandan, 00:20:00). Örneğin $i = 4$ ve $i = 5$ düğümlerinin ebeveyni $\lfloor 4/2 \rfloor = \lfloor 5/2 \rfloor = 2$'dir. Heap boyutu ($heap\_size$) dizi uzunluğundan ($length$) küçük ya da ona eşittir; 10 gözlü bir diziden 3 eleman çıkarılınca dizi 10 gözlü kalır ama heap boyutu 7 olur. Dinamik bir dizide ise heap boyutu her zaman uzunluğa eşittir. Hoca sözde kodlarda bu ayrıntıya girmeden heap boyutunu $n$ ile gösterdi.

Bir öğrenci heap boyutunun dizi uzunluğunu nasıl aşmadığını sordu. Hoca, sabit boyutlu dizide uzunluğun değişmediğini, dinamik yapıda ise eleman eklendikçe uzunluğun da arttığını açıkladı.

### Bottom-up Heap Oluşturma: Örnekler

Örnek 1 (ekrandan, 00:40:00): 2, 9, 7, 6, 5, 8 dizisi. $n = 6$ olduğu için $\lfloor 6/2 \rfloor = 3$ numaralı düğümden başlanır.

- $i = 3$: 7'nin tek çocuğu 8'dir ve 8 > 7; yer değiştirir. Alt ağaç 8, 7 olur.
- $i = 2$: 9, çocukları 6 ve 5'ten büyüktür; değişiklik yok.
- $i = 1$: 2'nin çocukları 9 ve 8'dir; en büyük olan 9 ile yer değiştirir. 2 aşağı indiği için tekrar kontrol edilir: 2'nin çocukları 6 ve 5, en büyük 6 ile yer değiştirir.
- Sonuç dizi: 9, 6, 8, 2, 5, 7.

Örnek 2 (ekrandan, 00:45:00): 4, 1, 3, 2, 16, 9, 10, 14, 8, 7 dizisi, $n = 10$, başlangıç $i = 5$.

- $i = 5$: 16 > 7, değişiklik yok.
- $i = 4$: 2'nin çocukları 14 ve 8; 14 ile yer değiştirir.
- $i = 3$: 3'ün çocukları 9 ve 10; 10 ile yer değiştirir.
- $i = 2$: 1'in çocukları 14 ve 16; 16 ile yer değiştirir, sonra 1'in yeni çocuğu 7 ile yer değiştirir.
- $i = 1$: 4'ün çocukları 16 ve 10; 16 ile yer değiştirir, sonra 14 ile, sonra 8 ile yer değiştirir.
- Sonuç dizi: 16, 14, 10, 8, 7, 9, 3, 2, 4, 1.

Bu iki sonuç python ile doğrulandı.

### Heapsort

HEAPSORT sözde kodu (ekrandan, 01:00:00):

```text
HEAPSORT(A, n)
  BUILD-MAX-HEAP(A, n)
  for i <- n downto 2 do
    exchange A[1] <-> A[i]
    MAX-HEAPIFY(A, 1, i - 1)
```

BUILD-MAX-HEAP $O(n)$, for döngüsü $n-1$ kez döner; her turda takas $O(1)$, MAX-HEAPIFY $O(\lg n)$'dir. En büyük maliyet kalemi $(n-1)$ kez $O(\lg n)$ olduğu için toplam $O(n \lg n)$'dir. Hoca, daha ayrıntılı bir hesapla bunun yaklaşık $2n \lg n$ olduğunu, quick sort'un da $O(n \lg n)$ olduğunu ama ortalama durumda katsayıları daha küçük olduğu için pratikte genellikle daha hızlı çalıştığını söyledi.

- Ders sonrası not: Hoca iki algoritmanın en kötü durumlarının eşit olduğunu söyledi; doğrusu, quick sort'un $O(n \lg n)$ karmaşıklığı ortalama durum içindir, en kötü durumu $O(n^2)$'dir. Heapsort en kötü durumda da $O(n \lg n)$ kalır.

Kitap örneğinde (ekrandan, 01:10:00) 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 heap'i sıralanır ve sonuç 1, 2, 3, 4, 7, 8, 9, 10, 14, 16 olur. İkinci örnekte 2, 9, 7, 6, 5, 8 dizisi sıralanır (ekrandan, 01:20:00):

```text
Aşama 1 (heap oluşturma)    Aşama 2 (kök/max değiştirme)
2 9 7 6 5 8                 9 6 8 2 5 7
2 9 8 6 5 7                 7 6 8 2 5 | 9
2 9 8 6 5 7                 8 6 7 2 5 | 9
9 2 8 6 5 7                 5 6 7 2 | 8 9
9 6 8 2 5 7                 7 6 5 2 | 8 9
                            2 6 5 | 7 8 9
                            6 2 5 | 7 8 9
                            5 2 | 6 7 8 9
                            5 2 | 6 7 8 9
                            2 | 5 6 7 8 9
```

### Öncelikli Kuyruk İşlemleri

- HEAP-MAXIMUM: `return A[1]`, $O(1)$ (ekrandan, 01:35:00).
- EXTRACT-MAX (ekrandan, 01:40:00): heap boş olmamalıdır; kökün kopyası (max) alınır; son düğüm kök yapılır ($A[1] = A[n]$); heap boyutu 1 azaltılarak MAX-HEAPIFY$(A, 1, n-1)$ çağrılır; max çağırana döndürülür. Maliyeti $O(\lg n)$.
  - Örnek (ekrandan, 01:45:00): 20, 15, 8, 10, 5, 7, 6, 2, 9, 1 heap'inden 20 çıkarılır. 1 köke gelir; 15, 10 ve 9 sırayla yukarı çıkar, 1 en alta iner. Sonuç: 15, 10, 8, 9, 5, 7, 6, 2, 1 (python ile doğrulandı).
- INCREASE-KEY: yeni anahtar mevcut anahtardan büyük ya da ona eşit olmalıdır. Atamadan sonra düğüm, kök değilse ve ebeveyni kendisinden küçükse ebeveyniyle yer değiştirerek yukarı taşınır.
  - Örnek (ekrandan, 01:50:00): 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 heap'inde 9. gözdeki 4 değeri 15 yapılır. 15 önce 8 ile, sonra 14 ile yer değiştirir; ebeveyni 16 daha büyük olduğu için durur. Sonuç: 16, 15, 10, 14, 7, 9, 3, 2, 8, 1.
- INSERT: heap boyutu 1 artırılır, yeni son göze $-\infty$ konur (heap şartı bozulmaz), sonra INCREASE-KEY ile bu göze yeni anahtar yazılıp gerekiyorsa yukarı taşınır. Maliyeti $O(\lg n)$.

### Max-Priority Queue C Kodu

Slaytlardaki kodun ilk kısmı (ekrandan, 01:55:00 ve 02:05:00):

```c
int tree_array_size = 20;
int heap_size = 0;
const int INF = 100000;

void swap( int *a, int *b ) {
  int t;
  t = *a;
  *a = *b;
  *b = t;
}

int get_right_child(int A[], int index) {
  if((((2*index)+1) < tree_array_size) && (index >= 1))
    return (2*index)+1;
  return -1;
}

int get_left_child(int A[], int index) {
    if(((2*index) < tree_array_size) && (index >= 1))
        return 2*index;
    return -1;
}

int get_parent(int A[], int index) {
  if ((index > 1) && (index < tree_array_size)) {
    return index/2;
  }
  return -1;
}
```

Anahtar değiştirme fonksiyonları (ekrandan, 02:15:00):

```c
void increase_key(int A[], int index, int key) {
  A[index] = key;
  while((index>1) && (A[get_parent(A,index)] < A[index])) {
    swap(&A[index], &A[get_parent(A, index)]);
    index = get_parent(A, index);
  }
}

void decrease_key(int A[], int index, int key) {
  A[index] = key;
  max_heapify(A, index);
}
```

`max_heapify`, `build_max_heap`, `extract_max`, `insert`, `print_heap` ve `main` fonksiyonları sözde kodun C karşılığıdır: `max_heapify` sol ve sağ çocuğu alıp en büyüğü bulur, gerekirse takas edip özyinelemeli çağrı yapar; `build_max_heap` $heap\_size/2$'den 1'e kadar `max_heapify` çağırır; `extract_max` $A[1]$'i geçici değişkende saklar, son elemanı başa koyar, boyutu azaltıp `max_heapify` çağırır; `insert` boyutu artırır, son göze `-INF` koyar ve `increase_key` çağırır. <!-- BELİRSİZ: Bu fonksiyonların slaytları karelerde görünmüyor; kod metni yalnızca altyazıdaki anlatımdan özetlendi. --> Kodlar parça olduğu için derlenmedi.

Bir öğrenci `get_right_child` içindeki `<` karşılaştırmasının `<=` olması gerekip gerekmediğini sordu. Hoca, `tree_array_size` 20 olduğu ve dizi 0'dan başladığı için geçerli son indisin 19 olduğunu, bu yüzden `<` kontrolünün doğru olduğunu açıkladı.

### Alternatif Heap Oluşturma

Slayttaki iki yöntem (ekrandan, 02:20:00):

```text
BUILD-MAX-HEAP(A)                    BUILD-MAX-HEAP-2(A)
1 A.heap-size = A.length             1 A.heap-size = 1
2 for i = A.length/2 downto 1        2 for i = 2 to A.length
3   MAX-HEAPIFY(A, i)                3   MAX-HEAP-INSERT(A, A[i])
```

Soru: "İki yöntem, A = 1, 2, 3 giriş dizisi için aynı çıktıyı üretir mi?" Cevap hayırdır. Bottom-up yöntemde kök 1, en büyük çocuğu 3 ile yer değiştirir ve 3, 2, 1 elde edilir. Top-down yöntemde 1 ile başlanır; 2 eklenince 1 ile yer değiştirir (2, 1); 3 eklenince 2 ile yer değiştirir ve 3, 1, 2 elde edilir. İkisi de geçerli max-heap'tir ama farklıdır.

### Huffman Ağacı

Kayıpsız sıkıştırmada amaç, veriyi daha az bitle göndermek ve karşı tarafta karakterleri aynı sırayla birebir geri elde etmektir. Her karakter 8 bit ile kodlanırken çok geçen bir karakter 1 bit ile kodlanırsa o karakterde 8'de 1'e iner. Az geçen karakterlerin kodu uzun olsa da toplam bit sayısı azalır. Ağacın kendisinin de gönderilmesi gerekir; bu bir ek yüktür (overhead).

Algoritma bir min-priority queue ile başlar, çünkü en az geçen karakterler ağacın en altında, en çok geçenler köke yakın kalmalıdır. Kuyruktan iki kez EXTRACT-MIN yapılır, iki frekans toplanır, bu iki düğüm sol ve sağ çocuk olacak şekilde bir ara düğüm (internal node) oluşturulup kuyruğa eklenir. Kuyrukta tek düğüm kalınca bu düğüm Huffman ağacının köküdür.

Örnek (ekrandan, 02:35:00 ve 02:40:00): a = 5, b = 9, c = 12, d = 13, e = 16, f = 45.

- 5 + 9 = 14 (a, b)
- 12 + 13 = 25 (c, d)
- 14 + 16 = 30 (ara düğüm 14, e)
- 25 + 30 = 55
- 45 + 55 = 100 (kök)

Sol kenara 0, sağ kenara 1 verilince kodlar şunlardır (ekrandan, 02:45:00): f = 0, c = 100, d = 101, a = 1100, b = 1101, e = 111. "ffeac" ifadesi 8 bitlik kodlamayla $5 \cdot 8 = 40$ bit tutarken Huffman koduyla `0 0 111 1100 100` = 12 bit tutar (ekrandan, 02:50:00). $12/40 = \%30$, yani yaklaşık %70 kazanç elde edilir. Kodlar ve bit sayısı python ile doğrulandı.

Hoca ayrıca bir Huffman C uygulamasını gösterdi: düğüm yapısında karakter, frekans, sol ve sağ çocuk vardır; min-heap ayrı bir yapıda boyut, kapasite ve düğüm işaretçisi dizisi tutar; `min_heapify`, `extract_min`, `insert_min_heap`, `build_min_heap` ve `build_huffman_tree` fonksiyonlarıyla aynı örnek çalıştırılır. Kod, kodları ekrana 0 ve 1 karakterleri olarak yazdırır; gerçek bir sıkıştırıcıda bit düzeyinde işlemler gerekir. <!-- BELİRSİZ: Huffman kodu ekranda gösterildi ama karelerde görünmüyor; fonksiyon adları altyazıdan alındı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
