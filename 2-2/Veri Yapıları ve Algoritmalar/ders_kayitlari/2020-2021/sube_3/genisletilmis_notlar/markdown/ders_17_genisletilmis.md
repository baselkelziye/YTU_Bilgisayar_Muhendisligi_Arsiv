# Ders 17 Genişletilmiş Notu: Öncelikli Kuyruk, Vize Soru Çözümü ve Graflara Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Öncelikli Kuyruk Kavramı
- 2. Uygulama Alanları ve Gerçekleme Seçenekleri
- 3. Öncelikli Kuyruk İşlemleri
- 4. Binary Heap ile Öncelikli Kuyruk
- 5. Kod: insert, heapify ve deleteRoot
- 6. Huffman Kodlama ve Öncelikli Kuyruk
- 7. Gerçeklemelerin Karmaşıklık Karşılaştırması
- 8. Vize Sorularının Çözümü
- 9. Graflara Giriş
- Örnek Sorular
- Dersin Toparlaması

## 1. Öncelikli Kuyruk Kavramı

Daha önce normal kuyruk ve dairesel kuyruk görülmüştü. Bu derste öncelikli kuyruğa (priority queue) geçildi. Normal kuyruk FIFO (first in, first out) çalışır: sıraya ilk giren ilk hizmet alır. Öncelikli kuyrukta ise önceliği olan eleman, sıraya sonra girmiş olsa bile daha önce hizmet alır.

Hoca konuyu günlük hayattan örneklerle açtı. Bankada beklerken bazen sizden sonra gelenler önce hizmet alır. Bunun sebebi bankanın kendi müşterisine, maaş hesabı olana ya da çok işlem yapan müşteriye öncelik vermesi olabilir. Kişinin o anki durumu da etkili olabilir: yaşlı ya da hamile müşteriye öncelik verilebilir. Eğlence parkında ek ücret ödeyerek öncelikli sıraya girilebilir. Uçağa binişte de business class yolcuları önce biner. Hoca öncelikleri parayla belirlenenler ve parayla belirlenmeyenler diye ikiye ayırdı. Her hizmet parayla ölçülmez; bazı işlerde öncelik doğasında vardır.

Bilgisayardan örnekler öğrencilerle birlikte bulundu. İşletim sisteminde süreçler (process) farklı önceliklerle çalışır; bu Görev Yöneticisi'nde de görülür. Dışarıdan bir girdi ya da ağdan bir paket geldiğinde oluşan kesmelerin (interrupt) de öncelikleri vardır. Kesme oluştuğunda o anki işlem sürerken doğrudan hizmet almaya başlayabilir ve kesmeler kendi aralarında da önceliklendirilir.

Bir başka örnek video konferanstır. Servis kalitesi (Quality of Service) gereği video konferans paketleri ağda gönderilecek paketler arasında öne geçer. Aynı anda indirilen bir dosya ya da gönderilen ekli bir e-posta, online görüşmenin paketlerinden sonra hizmet alır. E-postanın birkaç saniye gecikmesi, görüntünün ya da sesin kesilmesinden daha az rahatsız edicidir.

**Soru:** Ağa bağlı bir yazıcıya aynı anda birçok kişinin belge göndermesi öncelikli kuyruk örneği midir?
**Cevap:** Herkes eşit hizmet alıyorsa hayır. Kim önce gönderirse o önce hizmet alır; bu sıradan bir kuyruktur. Örneğin bir yöneticinin sonradan gönderdiği belgenin öne geçmesi gibi bir tanım yapılmışsa ancak o zaman öncelikli kuyruk olur.

## 2. Uygulama Alanları ve Gerçekleme Seçenekleri

### 2.1 Uygulama alanları

Tahtaya yazılan "Priority Queue Applications" listesi şöyledir (ekrandan, 00:20:00):

- Process Management and Interrupt Handling
- Dijkstra Algorithm (Shortest Path Algorithm)
- Data Compression (Huffman Coding)
- Queue on banking operations
- Airplane Queues (Business Class, Economy Class)

Dijkstra algoritması bir en kısa yol bulma algoritmasıdır ve graflar konusunda işlenecek. Huffman kodlama ayrık matematikte görülmüş bir sıkıştırma algoritmasıdır; aynı derste aşağıda öncelikli kuyrukla ilişkisi ayrıca ele alındı.

### 2.2 Hangi veri yapılarıyla gerçeklenir?

Öncelikli kuyruk bir veri yapısıdır, ama onu oluşturmak için başka veri yapıları kullanılır. Bir öğrenci her elemanla birlikte önceliğini belirten bir sayının da tutulması gerektiğini söyledi. Eleman ve öncelik bir `struct` içinde tutulursa akla ilk gelen yapı bağlı listedir. İki boyutlu dizi de kullanılabilir, ama bu çok karşılaşılacak bir kullanım değildir. Yakın zamanda görülen ağaçlar da kullanılır: heap ağacı ve ikili arama ağacı. Tahtadaki liste (ekrandan, 00:20:00):

- 1. Linked List (ve Multi-dimensional Array)
- 2. Heap Tree
- 3. Binary Search Tree

## 3. Öncelikli Kuyruk İşlemleri

Öncelikli kuyruğun işlemleri diğer kuyruk işlemlerinden çok farklı değildir (ekrandan, 00:25:00):

- **Insert:** kuyruğa eleman ekleme.
- **Delete:** kuyruktan eleman çıkarma. Normal kuyruktaki dequeue işlemine karşılık gelir.
- **Peek:** en öncelikli elemanın değerini okuma.

Fark, bu işlemlerin önceliği gözeterek yapılmasıdır. Bir öğrencinin önerdiği "öncelikli bir eleman gelince onu öne alma" fikri ayrı bir işlem değildir; ekleme önceliğe göre yapıldığında bu kendiliğinden gerçekleşir.

Hoca bağlı liste gerçeklemesini tartışmak için tahtaya (değer, öncelik) çiftlerinden oluşan bir liste çizdi: `[5|1] -> [4|2] -> [3|3]`. Altına en öncelikli eleman başta olacak şekilde sıralı hali yazıldı: `[3|3] -> [4|2] -> [5|1]` (ekrandan, 01:15:00). Öğrencilerden biri öncelikli elemanların başa alınması gerektiğini söyledi. Bu durumda ekleme ile çıkarmanın maliyeti farklıdır. Konu ilk anda karışık bulununca hoca bağlı listeyi sonraya bırakıp önce binary heap'e geçti.

## 4. Binary Heap ile Öncelikli Kuyruk

### 4.1 Ekleme (insert)

Binary heap bir dizide tutulur. Örnek max heap dizisi şöyledir (ekrandan, 00:35:00):

```text
dizi : 9 3 5 1 4 2
ağaç :        9
            /   \
           3     5
          / \   /
         1   4 2
```

Şu anda bir eleman hizmet alıyor ve sırada 9, 3, 5, 1, 4, 2 önceliklerine sahip elemanlar bekliyor. Bankaya 11 önceliğine sahip yeni bir müşteri geliyor. Yeni eleman önce dizinin sonuna, yani 5'in çocuğu olarak eklenir. Sonra heapify işlemiyle yukarı taşınır: çocuk, üzerindeki ebeveynden büyük olduğu sürece onunla yer değiştirir. Max heap'te bu kontrol kök noktasına kadar sürebilir.

- Verilen: `9 3 5 1 4 2`, eklenecek 11.
- Adım 1: 11 sona eklenir: `9 3 5 1 4 2 11`. Ebeveyni 5'tir.
- Adım 2: 11 > 5 olduğu için yer değiştirirler: `9 3 11 1 4 2 5`.
- Adım 3: 11'in yeni ebeveyni 9'dur ve 11 > 9 olduğu için yine yer değiştirirler: `11 3 9 1 4 2 5`.
- Sonuç: 11 köke çıktı. Sıradaki hizmet alacak eleman 11'dir.

```text
         11
       /    \
      3      9
     / \    / \
    1   4  2   5
```

### 4.2 Silme (delete)

Kuyrukta bekleyen 3 önceliğine sahip eleman sıradan ayrılsın (örneğin telefonu geldi, gitti). Bir öğrenci 3'ün yerine alttaki 4'ü çıkarmayı önerdi. Hoca bunun sağ taraf ile dengeyi bozabileceğini hatırlattı. Heap ağacında silme şöyle yapılır: silinecek eleman dizideki son elemanla yer değiştirir. Eleman sayısı bir azaltılınca ($n = n - 1$) silinen eleman artık dizinin parçası olmaz. Sonra ağaç yeniden heapify edilir.

- Verilen: `11 3 9 1 4 2 5`, silinecek 3.
- Adım 1: 3 ile son eleman 5 yer değiştirir: `11 5 9 1 4 2 3`.
- Adım 2: Eleman sayısı azaltılır: `11 5 9 1 4 2`.
- Adım 3: Heapify. 5, çocukları 1 ve 4'ten büyük olduğu için yerinde kalır.
- Sonuç: `11 5 9 1 4 2` (ekrandan, 00:35:00).

Hoca bir de şu durumu sordu: 5 yerine oraya 0 gelseydi, heapify işlemi aşağıya kadar sürecekti. 0, 4 ile yer değiştirecek ve 4 yukarı çıkacaktı.

**Soru:** 0 aşağı inerken önce 1 ile mi, 4 ile mi karşılaştırılır?
**Cevap:** Aşağı doğru giderken iki çocuğun en büyüğü bulunur ve yukarı o taşınır. 1 ile 0 yer değiştirseydi, yukarıdaki 1 yanındaki 4'ten küçük olacağı için kural bozulurdu. 4 yukarı çıkınca hem 1'den hem 0'dan büyük olur; kural korunur.

### 4.3 Peek ve en öncelikli elemanın çıkması

Peek işleminde en üstteki eleman, yani kökteki eleman okunur. Max heap'te en büyük, min heap'te en küçük değer köktedir. Peek'te silme yoktur; yalnız en öncelikli elemanın bilgisi alınır.

Burada iki ayrı durum vardır. Birincisi, kuyruğun ortasındaki birinin sıradan ayrılmasıdır. İkincisi, en öncelikli elemanın hizmet alıp kuyruktan çıkmasıdır. İkinci durumda kökteki eleman çıkar ve yine silme işleminin aynısı uygulanır. Örneğin yukarıdaki ağaçta 11 hizmet aldığında, kök son elemanla yer değiştirir ve yukarıdan aşağıya heapify ile sıradaki en büyük eleman (9) köke çıkar.

> **Hocanın vurgusu:** Peek yalnız kuyruğun en öncelikli elemanının kim olduğunu söyler, onu kuyruktan çıkarmaz. Eleman kuyruktan ayrılacaksa delete işlemi yapılmalıdır.

## 5. Kod: insert, heapify ve deleteRoot

### 5.1 insert ve heapify

Tahtaya yazılan kod şöyledir (ekrandan, 00:45:00). `heapify`'ın sonundaki özyinelemeli çağrı ekranda karenin dışında kaldı, hoca onu sözlü olarak ekledi (00:44:58).

```c
void insert(int array[], int newNum) {
    if (size == 0) {
        array[0] = newNum;
        size += 1;
    }
    else {
        array[size] = newNum;
        size += 1;
        for (i = size/2 - 1; i >= 0; i--) {
            heapify(array, size, i);
        }
    }
}

void heapify(int array[], int size, int i) {
    if (size == 1) {
        printf("Single element in the heap");
    }
    else {
        largest = i;
        l = 2*i + 1;
        r = 2*i + 2;
        if (l < size && array[l] > array[largest])
            largest = l;
        if (r < size && array[r] > array[largest])
            largest = r;
        if (largest != i) {
            swap(&array[i], &array[largest]);
            heapify(array, size, largest);
        }
    }
}
```

Kuyruk boşsa eleman ilk göze konur. Değilse sona eklenir ve boyut artırılır. Tüm ağaç için heapify yapılırken döngü $n/2$ civarından başlar. Dizi 0'dan başladığı için başlangıç `size/2 - 1`'dir ve döngü 0'a kadar iner. Sol çocuk $2i+1$, sağ çocuk $2i+2$'dir; bu formüller indekslemenin 0'dan ya da 1'den başlamasına göre değişir. Değişken tanımlarını hoca öğrencilere bıraktı. `size` değişkeni `insert`'te parametre olmadığı için global kabul edilmelidir.

### 5.2 deleteRoot

Silme fonksiyonuna silinecek elemanın değeri ya da sırası gönderilebilir. Hoca burada yalnız en üstteki, yani hizmet alacak elemanı çıkaran bir fonksiyon yazdı (ekrandan, 01:00:00):

```c
void deleteRoot(int array[], int size) {
    swap(&array[0], &array[size-1]);
    size -= 1;
    for (i = size/2 - 1; i >= 0; i--)
        heapify(array, size, i);
}
```

Aradan bir eleman çıkarmak istenirse fonksiyona hangi değerin çıkarılacağı gönderilir. Genelde elemanın kaçıncı sırada olduğu bilinmez; örneğin bir süreç kimliği gönderilir. Elemanlar bir döngüde tek tek kontrol edilir. Elemanın bulunduğu indis, `0` yerine `swap`'a verilir ve o eleman son elemanla yer değiştirir. Sonra ağaç heapify edilir.

Özetle: ekleme için eleman sona eklenir ve heapify yapılır; silme için kökteki eleman son elemanla yer değiştirir ve heapify yapılır; peek için kökteki değer okunur.

> **Ders sonrası not:** Tahtadaki `insert` her eklemede döngüyle bütün ağacı yeniden heapify ediyor. Bu biçimiyle bir eklemenin maliyeti büyük olasılıkla $O(n)$'dir. Tabloda verilen $O(\log n)$ maliyeti, yeni elemanın yalnız ebeveyn zinciri boyunca yukarı taşındığı gerçeklemede geçerlidir. Ayrıca `deleteRoot`'ta `size` değer olarak geçirildiği için azaltma çağırana yansımaz; `size` global tutulmalı ya da işaretçiyle geçirilmelidir. Kodun global `size` ile çalışan bir sürümü ajan tarafından derlenip denendi.

## 6. Huffman Kodlama ve Öncelikli Kuyruk

Huffman kodlamada her karakterin kullanım sıklığı bulunur. Çok sık kullanılan karakter daha az bitle, az kullanılan karakter ortalamanın üzerinde daha uzun bir bit grubuyla ifade edilir. Hoca Türkçeden örnek sordu: en kısa kodu alacak adaylar E ve A gibi sık kullanılan harflerdir; en uzun kodu alacak adaylar ğ, ş, j gibi seyrek kullanılan harflerdir.

Tahtadaki örnek (ekrandan, 01:05:00):

- Dizgi: `BCAADDDCCACACAC`
- Sıklıklar: B=1, C=6, A=5, D=3.
- Küçükten büyüğe sıralama: B=1, D=3, A=5, C=6.
- 1+3=4. 4, 5'ten küçük olduğu için 5'in önüne yerleşir: `1 3 4 5 6`.
- 4+5=9. 9, 6'dan büyük olduğu için 6'nın arkasına yerleşir: `1 3 4 5 6 9`.
- 6+9=15: `1 3 4 5 6 9 15`.

Ağaç 15'ten başlayarak kurulur: 9 sağa, 6 sola geçer. 9'un altında 4 ve 5 vardır. 5 bir yapraktır (A). 4 ise 1 ve 3'ten oluşmuştur. Ara düğümlerin değeri önemli değildir; önemli olan yapraklardaki karakterlerdir.

```text
           15
          /  \
       C(6)   9
             / \
            4   A(5)
           / \
        B(1)  D(3)
```

Sola gidiş 0, sağa gidiş 1 sayılır:

| Karakter | Sıklık | Kod |
|---|---|---|
| C | 6 | 0 |
| A | 5 | 11 |
| B | 1 | 100 |
| D | 3 | 101 |

Dikkat edilecek yer ağacın kurulmasıdır: iki değer toplanır ve yeni değer sırayı bozmayacak şekilde dizide olması gereken göze yerleştirilir. Bu, öncelikli kuyruğa benzer bir mantıktır. Bu ağaç hem kodlamada (encode) hem kod çözmede (decode) kullanılır.

> **Ek bilgi (derste anlatılmadı):** Huffman algoritmasının standart gerçeklemesinde sıklıklar bir min heap'te tutulur. Her adımda en küçük iki eleman çıkarılır, toplamları yeniden eklenir. Böylece $k$ farklı karakter için algoritma $O(k \log k)$ sürede çalışır.

## 7. Gerçeklemelerin Karmaşıklık Karşılaştırması

Tahtadaki karşılaştırma tablosu (ekrandan, 01:15:00):

| Gerçekleme | peek | insert | delete |
|---|---|---|---|
| Linked List | $O(1)$ | (sözlü) $O(n)$ | (sözlü) $O(1)$ |
| Binary Heap | $O(1)$ | $O(\log N)$ | $O(\log N)$ |
| BST | $O(1)$ | $O(\log N)$ | $O(\log N)$ |

### 7.1 Binary heap

Peek $O(1)$'dir, çünkü yalnız en üstteki eleman alınır. Insert $O(\log n)$'dir, çünkü heapify en kötü durumda ağacın yüksekliği kadar adım sürer. Bir öğrenci delete için de $O(1)$ dedi, gerekçe olarak yalnız bir swap ve silme yapıldığını gösterdi. Hoca swap'tan sonra yine heapify yapıldığını, bu yüzden delete'in de $O(\log n)$ olduğunu belirtti.

### 7.2 İkili arama ağacı

Hoca bir BST çizdi: kök 17; solda 15 ve onun sağ çocuğu 16; sağda 28 ve onun çocukları 20 ile 42 (ekrandan, 01:15:00). 45 eklenirken önce yeri aranır: 17'den büyük, sağa; 28'den büyük, sağa; 42'den büyük, sağa. Maliyet $O(\log n)$ olarak verildi. 17 silinirken sırayı bozmadan yukarı ne gelebileceği konuşuldu. Ağacın derinliği kadar inmek gerektiği için silme de $O(\log n)$ olarak verildi.

> **Ders sonrası not:** Derste 17 silindiğinde önce 15'in geleceği, sonra 16'nın yukarı alınacağı konuşuldu. Standart BST silmesinde 17'nin yerine doğrudan sol alt ağacın en büyüğü (16) ya da sağ alt ağacın en küçüğü (20) konur. 15 köke çıkarılırsa 16 onun sağında, kökten büyük olarak kalacağından sıralama bozulur.

> **Ders sonrası not:** BST'de en öncelikli (en büyük) eleman en sağdaki düğümdür. Ona ayrıca bir işaretçi tutulmuyorsa peek $O(1)$ değil, ağaç yüksekliği kadar sürer. Tablodaki $O(\log N)$ değerleri dengeli ağaç için geçerlidir; dengesiz bir BST'de insert ve delete en kötü durumda $O(n)$'dir.

### 7.3 Bağlı liste

Peek yine $O(1)$'dir. Bir öğrenci insert için en kötü durumda bütün listenin gezilmesi gerektiğini, yani $O(n)$ olduğunu söyledi. Örneğin önceliği 0 olan bir eleman listenin en sonuna gider. Delete ise kökten çıkarma gibi yalnız baştaki elemanın çıkarılmasıdır. Head bilgisi elde olduğu için bu işlem tek adımda, $O(1)$'de yapılır.

Insert ve delete arasındaki denge düşünüldüğünde bağlı listede insert maliyeti binary heap'e göre yüksektir. Bu yüzden öncelikli kuyruk gerçeklemelerinde genellikle heap ağacı tercih edilir.

## 8. Vize Sorularının Çözümü

Dersin ikinci bölümünde vize sınavının soruları birlikte çözüldü. Soruların metinleri ve çözümleri "Örnek Sorular" bölümündedir. Burada derste vurgulanan genel noktalar özetlenmiştir.

- Linkli listede ekleme ve silme, kaydırma gerektirmediği için diziye göre avantajlıdır. Arama, güncelleme ve min-max bulmada her iki yapıda da elemanlar gezilir.
- Sıralı bir diziden dengeli ikili arama ağacı kurmak için köke dizinin ortadaki elemanı konur; sonra sol ve sağ yarılarda aynı işlem tekrarlanır. Hoca bunun AVL ağacı mantığına benzediğini, ama derin bilgi gerekmediğini söyledi.
- Dengesiz ikili ağaç dizide saklanırsa boş gözler oluşur; bu yüzden bağlı liste daha uygundur.
- Kodlama sorularında hazır kabul edilen fonksiyonların (enQueue, deQueue, isEmpty) içini yazmakla vakit kaybedilmemelidir. Önemli olan önce mantığın doğru kurulmasıdır.

> **Hocanın vurgusu:** Kodun çalışabilirliğine odaklanmayın; önce mantığı doğru kurun. Eksik bir noktalı virgül ya da tanımlanmamış bir değişken en son bakılacak şeydir.

## 9. Graflara Giriş

### 9.1 Temel kavramlar

Graf denince akla gelen iki kavram kenar (edge) ve düğümdür (vertex). Graf $G = \langle V, E \rangle$ biçiminde gösterilir (ekrandan, 02:30:00).

Graflar hayatın birçok alanında kullanılır: yol bulma algoritmaları, harita işlemleri, en kısa yol problemi, minimum spanning tree ve gezgin satıcı problemi (bir satıcının en az enerji harcayarak tüm şehirleri gezeceği rotanın bulunması). Sosyal ağlarda kişiler arasındaki ilişkiler graf olarak saklanır. Bilgisayar ağlarında paketlerin hangi bilgisayardan hangi gateway'e, oradan hangi router'a ve hangi ara noktalardan geçeceği hesaplanır; araçların ve insanların izlediği rotalar gibi paketlerin de rotaları vardır. Moleküler ve fiziksel simülasyonlarda etkileşen elemanların birbirleriyle ilişkisi graflarla izlenir. Kısacası ilişkisel yapıların hepsinde temel veri yapısı graftır.

Daha önce söylendiği gibi ağaç, grafın özelleşmiş bir hâlidir: kapalı döngü içermeyen ve bir kök düğüm barındıran graftır. Köklü (rooted) ve köksüz ağaçlar olabilir. Birden fazla ağaç bir orman (forest) oluşturur.

### 9.2 Graf türleri

Düğümler arasındaki bağlar yönlü ya da yönsüz olabilir (ekrandan, 02:30:00):

- **Yönsüz graf (undirected graph):** bağın yönü yoktur.
- **Yönlü graf (directed graph, kısaca digraph):** bir düğümden diğerine gidiş değeri, geri dönüş değeriyle aynı olmayabilir ya da ilişki tek yönlü olabilir. Tek yönlü yollar ve iki yönde aynı ağırlıkta olmayan ilişkiler bu tür graflarla modellenir.
- **Ağırlıklı graf (weighted graph):** ilişkilere belirli ağırlıklar verilir. Tahtadaki örnekte A'dan B'ye ağırlığı 3, B'den C'ye ağırlığı 5 olan kenarlar vardır. A ile C arasında ve B'den A'ya ilişki yoktur.

İlişki olmayan düğüm çiftleri için ağırlık saklanırken genellikle sonsuzu temsil eden çok büyük bir sayı ya da $-1$ gibi bir değer kullanılır.

### 9.3 Graf gösterimleri

Grafları saklamak için iki temel yapı vardır (ekrandan, 02:30:00). Bir öğrenci seyrek matris (sparse matrix) önerdi; hoca bunun yerine "matris" denmesi gerektiğini, özel adının komşuluk matrisi olduğunu söyledi.

- **Komşuluk matrisi (adjacency matrix):** düğümler satır ve sütunlara yazılır. İki düğüm arasında ilişki varsa ilgili göze 1, yoksa 0 konur. Yönsüz grafta A-B ilişkisi varsa hem $(A,B)$ hem $(B,A)$ gözü 1 yapılır.
- **Komşuluk listesi (adjacency list):** her düğüm için o düğüme bağlı düğümler bir bağlı listede tutulur. Tahtadaki örnekte A, B, C, D düğümleri vardır; A'ya ve C'ye bağlı düğümler listelenmiş, D'ye bağlı düğüm yoktur.

Kenar sayısı azsa (seyrek ilişki) matriste çok sayıda boş göz olur; bu durumda komşuluk listesi bağlantıları daha verimli saklar. İlişki yapısı yoğunsa (dense) bağlı listede atlaya atlaya ilerlemek yerine matristeki göze doğrudan erişmek daha avantajlıdır; bu durumda matris tercih edilir.

> **Ek bilgi (derste anlatılmadı):** $V$ düğümlü ve $E$ kenarlı bir graf için komşuluk matrisi $O(V^2)$, komşuluk listesi $O(V + E)$ bellek kullanır. İki düğüm arasında kenar olup olmadığını sorgulamak matriste $O(1)$, listede ise o düğümün komşu sayısı kadar sürer.

## Örnek Sorular

**Soru 1** (ekrandan, 01:20:00): Aşağıdaki işlemlerin hangisinde veya hangilerinde linkli liste kullanmak dizi kullanımına göre genel olarak daha avantajlıdır? 1. Ekleme, 2. Silme, 3. Güncelleme, 4. Arama, 5. Min-Max Bulma.

> **Çözüm:** 1 ve 2. Dizide araya eleman eklemek ve silmek için elemanların kaydırılması gerekir; linkli listede istenen noktaya bağlantılar değiştirilerek eklenip silinebilir. Arama için iki yapıda da baştan sona dolaşılır. Güncelleme için önce eleman aranmalıdır. Sıralı değilse min-max bulmak için de bütün elemanlar dolaşılır.

**Soru 2** (ekrandan, 01:25:00): 5, 8, 9, 12, 24, 48, 64 şeklinde verilen sıralı bir diziden ikili arama ağacı oluşturulması isteniyor. Bu diziden belirli bir kurala göre oluşturulan ağaç en iyi durumda dengelidir ve ..... seviyeden oluşur; en kötü durumda dengesizdir ve ..... seviyeden oluşur. Ağacın kökünde en iyi durumda ..... sayısı, en kötü durumda ise ..... sayısı bulunur. (Kök 0. seviye kabul edilmelidir.)

> **Çözüm:** Ekrandaki doğru cevap 2, 6, 12, 5'tir. En kötü durumda elemanlar sırayla eklenir ve ağaç bağlı liste gibi tek tarafa uzar. 7 eleman kök 0. seviyeden başlayarak 6. seviyeye kadar iner; kökte ilk eklenen 5 bulunur. En iyi durumda köke ortadaki eleman 12 konur. Sağ yarının ortası 48, onun çocukları 24 ve 64'tür. Sol yarının ortası 8, onun çocukları 5 ve 9'dur. Ağaç 0, 1, 2 seviyelerinden oluşur ve en derin seviye 2'dir.

```text
          12
        /    \
       8      48
      / \    /  \
     5   9  24   64
```

**Soru 3** (ekrandan, 01:30:00): Aşağıdaki her işlem için kullanılabilecek en uygun veri yapısını sıra ile yazınız. 1. Bir derleyicinin fonksiyonlara gidip dönme işlemlerini düzenlemek için, 2. Bir klavyede basılan tuşları ekrana yazarken, 3. Dengeli olmayan bir ikili ağacı saklamak için, 4. Satranç oyununda bir sonraki hamleyi belirlemek için.

> **Çözüm:** Yığın, Kuyruk, Linkli Liste, Ağaç. Fonksiyon çağrılarında en içteki fonksiyondan dönülerek elde edilen değer üst fonksiyona taşınır; bu yığın davranışıdır. Basılan tuşlar basılma sırasıyla yazılır; bu kuyruktur. Dengesiz bir ağaç dizide saklanırsa boş gözler oluşur; bağlı liste daha uygundur. Satrançta olası hamleler bir ağaçla (sıradan bir ağaç yeterli) temsil edilir.

**Soru 4** (ekrandan, 01:30:00): Aşağıdaki program parçası çalıştırıldığı anda kuyrukta 1 2 3 4 sayıları bulunmaktadır (1 kuyruğun başında, 4 en sonundadır). Stack boştur. Program parçasının çalışması bittiğinde kuyrukta bulunan elemanları kuyruk başından itibaren sıra ile yazınız.

```c
while( !isQueueEmpty(queue))
{
    value = enqueueQueue(queue);
    pushStack(value,stack);
}
while(!isStackEmpty(stack))
{
    value = popStack(stack);
    enqueueQueue(value,queue));
}
```

> **Çözüm:** İlk döngüdeki `enqueueQueue(queue)` bir yazım hatasıdır; doğrusu `dequeueQueue(queue)` olmalıydı. Bu düzeltmeyle kuyruktan sırayla 1, 2, 3, 4 alınıp yığına atılır; yığının tepesinde 4 olur. İkinci döngüde yığından 4, 3, 2, 1 sırasıyla alınıp kuyruğa eklenir. Sonuç: 4 3 2 1. Hoca, `enqueueQueue` fonksiyonuna kuyruk parametresi verilmediği için kodun hatalı çalışacağını yazan cevapları da doğru kabul edeceklerini belirtti.

**Soru 5** (ekrandan, 01:50:00): Bir ikili arama ağacında 5 sayısı aranırken ağaçta bulunan elemanlara hangi sıra ile bakılamaz? A: 10, 9, 8, 7, 6, 5; B: 1, 10, 2, 9, 3, 5; C: 2, 7, 3, 8, 4, 5; D: 1, 2, 10, 4, 8, 5; E: Hepsi doğru. <!-- BELİRSİZ: sorunun üst kısmı karede görünmüyor; soru kökü altyazıdan alındı. -->

> **Çözüm:** C. Her adımda 5 aranan değerden büyük bir düğüm görülürse sola, küçük bir düğüm görülürse sağa gidilir; sonraki elemanlar bu aralıkta kalmalıdır. A şıkkında 10, 9, 8, 7, 6 hep sola gidilerek dengesiz bir ağaçta 5'e ulaşılır. B'de 1'den sağa (aralık 1-∞), 10'dan sola (1-10), 2'den sağa (2-10), 9'dan sola (2-9), 3'ten sağa (3-9) gidilir ve 5 bu aralıktadır. C'de 2'den sağa (2-∞), 7'den sola (2-7), 3'ten sağa (3-7) gidilir. Sıradaki 8, 3-7 aralığında olmadığı için bu yolda bulunamaz. D'de aralıklar 1-∞, 2-∞, 2-10, 4-10, 4-8 olur ve 5 bu aralıktadır.

**Soru 6** (ekrandan, 01:50:00): En küçük elemanın kökte yer aldığı $N$ elemanlı bir heap ağacında en küçük 3 elemanı silmenin karmaşıklığı en kötü durumda ne olur? Big-Oh notasyonu ile gösteriniz.

> **Çözüm:** $O(\log N)$. Her silmede kök son elemanla yer değiştirir ve heapify yapılır; bu $O(\log N)$'dir. Üç kez yapılınca $3\log N$ olur ve sabit katsayı Big-Oh'ta düşer. $N$ eleman silinseydi durum farklı olurdu.

**Soru 7** (ekrandan, 01:50:00): Verilen bir ifadedeki parantezlerin açma-kapama sayılarının dengeli olup olmadığını kontrol etmenin bir yolu, stack veri yapısından yararlanmaktır. Açılan parantezler stack'e push edilir. Kapama parantezi okunduğunda stack'ten bir eleman pop edilerek karşılaştırılır. Eğer eşleşiyorlarsa işleme devam edilir. Tüm ifade okunup bittiğinde stack boş ise parantezler dengelidir. Rastgele bir sıralama ile 4 açılış ve 5 kapanış parantezi içeren bir ifade kontrol için veriliyor. Herhangi bir anda stack'te bulunabilecek maksimum parantez sayısı kaç olabilir? A: 1, B: 3, C: 4, D: 6, E: 7.

> **Çözüm:** C (4). Stack'e yalnız açılış parantezleri konur; kapanış parantezi stack'e konmaz, yalnız pop yapılır. En kötü durumda 4 açılış parantezi arka arkaya gelir ve hepsi stack'te birikir.

**Soru 8** (derste sözlü, 01:50:15): Verilen C kodunun en kötü durumda çalışma zamanı karmaşıklığını Big-Oh notasyonu ile ifade ediniz. Dış döngü $n/2$'den $n$'e kadar birer birer, iç döngü 2'den $n$'e kadar ikiyle çarpılarak ilerliyor. <!-- BELİRSİZ: kodun kendisi karelerde görünmüyor; döngü yapısı altyazıdaki anlatımdan alındı. -->

> **Çözüm:** $O(n \log n)$. İç döngü değişkeni her adımda ikiyle çarpıldığı için yaklaşık $\log n$ kez döner. Dış döngü $n/2$'den başlasa da $n/2$ kez döner. Toplam $\frac{n}{2}\log n$ olur, sabit düşünce $O(n \log n)$ kalır.

> **Ders sonrası not:** Altyazıda hocanın sonunda "cevap o log n olacaktı" dediği yazıyor. Hemen önce $n \log n$ cevabını onayladığı için bu büyük olasılıkla bir Whisper hatasıdır; doğru cevap $O(n \log n)$'dir.

**Soru 9** (derste sözlü, 01:51:38): Verilen min ternary heap'te (her düğümün üç çocuğu olan min heap) en küçük eleman silindiğinde heap dizisinin son hâli ne olur? <!-- BELİRSİZ: heap şekli ve dizi karelerde görünmüyor; aşağıdaki son dizi altyazıdan alındı ve doğrulanamadı. -->

> **Çözüm (derste anlatıldığı kadarıyla):** En küçük eleman 3 köktedir. Silinirken dizinin son elemanı 15 köke konur, 3 sona gider ve eleman sayısı azaltılır. Sonra aşağı doğru heapify yapılır: kökün üç çocuğu içinden en küçüğü, kökteki elemandan küçükse onunla yer değiştirir. Burada 4 yukarı çıkar ve 15 onun yerine iner; 15 daha aşağıda yer değiştirmez. Hocanın okuduğu son durum: 4, 13, 15, 91, 49, 29, 98, 32, 30.

**Soru 10** (ekrandan, 01:55:00): Aşağıdaki tabloda orijinal dizinin, üç farklı sıralama algoritmasıyla belirli bir $t$ anında ulaştığı hâller verilmiştir. Algoritma I, II ve III sütunlarındaki veriler hangi sıralama algoritması kullanılarak sıralanmaktadır? (Seçeneklerde insertion sort, selection sort ve heap sort vardır.) <!-- BELİRSİZ: tablonun 15. satırdan sonrası karede görünmüyor. -->

| Orijinal | Algoritma I | Algoritma II | Algoritma III |
|---|---|---|---|
| that | from | your | been |
| with | have | with | from |
| have | know | will | good |
| this | that | this | have |
| that | that | they | know |
| will | that | want | that |
| will | they | will | that |
| your | this | that | that |
| from | will | from | that |
| they | will | that | they |
| know | with | know | this |
| that | your | that | want |
| want | want | have | will |
| been | been | been | your |
| that | that | that | with |

> **Çözüm:** Algoritma I insertion sort, II heap sort, III selection sort (C şıkkı). Algoritma III'te en küçük kelime (been) başa alınmıştır; selection sort her adımda en küçüğü seçip başa koyar. Algoritma II'de alfabede en sonda olan "your" en üsttedir; heap sort'ta önce kurulan max heap'in kökü en büyük elemandır. Algoritma I'de ilk 12 eleman kendi aralarında sıralanmış, "want, been, that" ve sonrası ise orijinal yerlerinde kalmıştır; bu, insertion sort'un o ana kadar ilk elemanları yerleştirdiğini gösterir. (İlk 12 orijinal elemanın sıralı hâlinin Algoritma I'in ilk 12 satırıyla aynı olduğu python ile denetlendi.)

**Soru 11** (ekrandan, 02:00:00): Bir matris üzerinde tutulan bilgilerin yarısından fazlası "0" ise bu matris "sparse matris" olarak adlandırılır. Bu tür matrislerin bilgileri, kullanılan bellek miktarını azaltmak için linkli liste yapısı kullanılarak saklanır. 0'dan farklı olan matris hücrelerinin satır, sütun ve değer bilgisi linkli liste elemanlarında tutulur. Linkli liste yapısında verilen NxM'lik sparse matris bilgilerini kullanarak hangi sütunlarının tamamen "0"lardan oluştuğunu bulan programı C dilinde kodlayınız. Önemli: Matris bilgisinden linkli liste dönüşümü kodunu yazmayınız. Bilgiler linkli liste formatında okunmalıdır. Örnek: Aşağıda açık hâli verilen matrisin linkli listeye dönüştürülmüş hâli girdi olarak verildiğinde programınızın 0, 3, 4 çıktısını üretmesi beklenmektedir.

```text
0 3 0 0 0 0 1
0 0 2 0 0 0 4
0 1 0 0 0 0 2
0 0 0 0 0 0 0
0 0 0 0 0 0 0
0 0 0 0 0 5 0
```

Derste anlatılan çözüm: listede yalnız sıfırdan farklı elemanlar vardır. Örneğin 3 değeri için (satır 0, sütun 1), 1 değeri için (satır 0, sütun 6) bilgisi okunur. Sütun sayısı kadar bir sayaç dizisi açılır. Bütün liste gezilir ve her düğümün sütun değerine karşılık gelen göz bir artırılır. Sonunda sıfır kalan gözler, tamamen sıfırlardan oluşan sütunlardır. Hoca sıfırları da okuyup doğru çözen cevapların da puan alacağını belirtti.

> **Çözüm (derste verilmedi):** Aşağıdaki kod ajan tarafından yazıldı; `gcc -Wall` ile derlendi ve örnek girdiyle `0 3 4` çıktısını verdi. Listeyi kuran `main` kısmı yalnız deneme içindir.

```c
#include <stdio.h>
#include <stdlib.h>

typedef struct Node {
    int row, col, value;
    struct Node *next;
} Node;

Node *push(Node *head, int r, int c, int v) {
    Node *n = malloc(sizeof(Node));
    n->row = r; n->col = c; n->value = v; n->next = head;
    return n;
}

void zeroColumns(Node *head, int M) {
    int *count = calloc(M, sizeof(int));
    for (Node *p = head; p != NULL; p = p->next)
        count[p->col]++;
    for (int j = 0; j < M; j++)
        if (count[j] == 0)
            printf("%d ", j);
    printf("\n");
    free(count);
}

int main(void) {
    int data[][3] = {{0,1,3},{0,6,1},{1,2,2},{1,6,4},{2,1,1},{2,6,2},{5,5,5}};
    Node *head = NULL;
    for (int k = 0; k < 7; k++)
        head = push(head, data[k][0], data[k][1], data[k][2]);
    zeroColumns(head, 7);
    while (head) { Node *t = head; head = head->next; free(t); }
    return 0;
}
```

**Soru 12** (ekrandan, 02:10:00): Bir ağ üzerinde bulunan bilgisayarlara hizmet veren bir yazıcıya gelen yazdırılacak dosyalar ve her dosyanın sayfa sayısı bir kuyrukta tutulmaktadır.

- Her sayfanın bir döngü adımı süresinde basıldığını varsayarak, bir iş bittiğinde kuyruktaki sıradaki işe hizmet veren fonksiyonu yazınız. (Örneğin kuyruk başındaki işin sayfa sayısı 4 ise, döngüde 4 defa dönüldüğünde basılma işlemi tamamlanmış olur.)
- Bir kullanıcının kuyrukta bekleyen yazma isteğini, bekleyen diğer isteklerin sırasını bozmadan silebilmesini sağlayan, eğer silinmesi istenen dosya kuyrukta bulunmuyorsa uyarı veren fonksiyonu yazınız. (Bu işlem için 2. bir kuyruktan faydalanabilirsiniz.)
- Bu fonksiyonları kullanarak yazma isteklerini alan, yazılmasını sağlayan ve silme isteklerini yerine getiren ana programı C dilinde yazınız.

Not 1: Kuyruk üzerinde işlem yapılırken sadece enqueue ve dequeue fonksiyonları kullanılarak kuyruğun başındaki elemana erişilebilir. Ara elemanlar üzerinde işlem yapılamaz. Not 2: Kuyruğa eleman ekleme (enQueue), kuyruktan eleman silme (deQueue) ve kuyrukta eleman olup olmadığı kontrolü (isEmpty) işlemlerine ait fonksiyonları yazmayınız, hazır olduğunu varsayarak kullanınız. Not 3: Kolaylık açısından kuyrukta bulunan yazılacak dosyaların birbirinin aynı olmayan sayılar ile gösterildiğini varsayınız.

| Dosya No | 11 | 26 | 43 | 75 |
|---|---|---|---|---|
| Sayfa Sayısı | 5 | 1 | 7 | 2 |

Kuyruk başı 11 no'lu dosya 5 döngü adımında basılır. Bu durumda iken 43 no'lu dosyanın silinmesi istenirse kuyruğun yeni hâli şöyle olur:

| Dosya No | 11 | 26 | 75 |
|---|---|---|---|
| Sayfa Sayısı | 5 | 1 | 2 |

Derste anlatılan çözüm: Yazdırma fonksiyonu önce `isEmpty` ile kuyruğun boş olup olmadığına bakar. Boş değilse `deQueue` ile baştaki işi alır ve işin sayfa sayısı kadar dönen bir `for` döngüsünde ekrana "sayfa basıldı" yazar. Silme fonksiyonu yine önce kuyruğun boş olup olmadığına bakar. Ara elemanlara erişilemediği için ikinci kuyruk kullanılır: elemanlar sırayla `deQueue` edilir, silinecek dosyaya eşit değilse ikinci kuyruğa `enQueue` edilir. Silinecek dosya (örnekte 43) ikinci kuyruğa konmaz. Kalan elemanlar da aynı biçimde aktarılır. Sonra ya elemanlar yeniden birinci kuyruğa alınır ya da bundan sonra ikinci kuyruk aktif kuyruk sayılır. Aktif kuyruğun hangisi olduğu bir değişkenle tutulabilir ya da front ve rear işaretçileri takas edilebilir; hepsi geçerli gerçeklemelerdir. Hoca bunu çift tampon (double buffer) mantığına benzetti.

> **Çözüm (derste verilmedi):** Aşağıdaki kod ajan tarafından yazıldı; `gcc -Wall` ile derlendi ve örnekteki dört işle denendi. Sınavda hazır kabul edilen kuyruk fonksiyonları yalnız deneme için basit bir dairesel dizi kuyruğuyla yazılmıştır.

```c
#include <stdio.h>

#define MAX 100
typedef struct { int dosya, sayfa; } Is;
typedef struct { Is a[MAX]; int front, rear, n; } Queue;

/* Sinavda hazir kabul edilen fonksiyonlar (yalniz deneme icin) */
void init(Queue *q) { q->front = 0; q->rear = -1; q->n = 0; }
int isEmpty(Queue *q) { return q->n == 0; }
void enQueue(Queue *q, Is x) { q->rear = (q->rear + 1) % MAX; q->a[q->rear] = x; q->n++; }
Is deQueue(Queue *q) { Is x = q->a[q->front]; q->front = (q->front + 1) % MAX; q->n--; return x; }

void yazdir(Queue *q) {
    if (isEmpty(q)) { printf("Kuyruk bos\n"); return; }
    Is x = deQueue(q);
    for (int i = 0; i < x.sayfa; i++)
        printf("Dosya %d: sayfa %d basildi\n", x.dosya, i + 1);
}

void sil(Queue *q, int dosya) {
    Queue yedek; init(&yedek);
    int bulundu = 0;
    while (!isEmpty(q)) {
        Is x = deQueue(q);
        if (x.dosya == dosya) bulundu = 1;
        else enQueue(&yedek, x);
    }
    while (!isEmpty(&yedek))
        enQueue(q, deQueue(&yedek));
    if (!bulundu) printf("Uyari: %d numarali dosya kuyrukta yok\n", dosya);
}

int main(void) {
    Queue q; init(&q);
    Is isler[] = {{11,5},{26,1},{43,7},{75,2}};
    for (int i = 0; i < 4; i++) enQueue(&q, isler[i]);
    sil(&q, 43);
    sil(&q, 99);
    while (!isEmpty(&q)) yazdir(&q);
    return 0;
}
```

Denemede 99 için uyarı verildi; ardından 11 numaralı dosyanın 5, 26'nın 1 ve 75'in 2 sayfası basıldı. 43 kuyruktan silinmişti.

## Dersin Toparlaması

Bu derste öncelikli kuyruk, normal kuyruktan farkı ve günlük hayattaki ve işletim sistemindeki örnekleriyle tanıtıldı. Öncelikli kuyruğun bağlı liste, binary heap ve ikili arama ağacıyla nasıl gerçeklenebileceği konuşuldu. Binary heap üzerinde ekleme (sona ekle, yukarı doğru heapify), silme (son elemanla yer değiştir, boyutu azalt, heapify) ve peek (kökü oku) adım adım örneklendi ve C koduyla yazıldı. Huffman kodlamanın öncelikli kuyruk mantığıyla nasıl kurulduğu bir örnekle gösterildi. Sonunda üç gerçeklemenin karmaşıklıkları karşılaştırıldı ve heap'in neden tercih edildiği açıklandı. Ardından vizedeki test ve kodlama soruları birlikte çözüldü.

Dersin sonunda graflara giriş yapıldı: düğüm ve kenar kavramları, yönlü, yönsüz ve ağırlıklı graflar, komşuluk matrisi ve komşuluk listesi gösterimleri ile hangisinin ne zaman tercih edileceği konuşuldu. Sonraki derslerde bu graf yapısı üzerinde minimum spanning tree (Kruskal ve Prim algoritmaları), Dijkstra en kısa yol algoritması, derinlik öncelikli arama (DFS) ve genişlik öncelikli arama (BFS) işlenecek; ardından böl ve yönet (divide and conquer) yaklaşımıyla quicksort ve mergesort ayrıntılı incelenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
