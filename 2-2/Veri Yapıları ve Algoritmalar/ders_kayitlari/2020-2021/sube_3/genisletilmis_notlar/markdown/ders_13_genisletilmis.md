# Ders 13 Genişletilmiş Notu: Heap Ağaçları, Heapify, Heap İşlemleri ve Heapsort

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Heap Ağacının Tanımı
- 2. Heap'in Dizide Saklanması
- 3. Heapify İşlemi
- 4. Build Max Heap: Bütün Ağacı Heap'e Dönüştürmek
- 5. Karmaşıklık: Max Heapify ve Build Max Heap
- 6. Heap Ağacı İşlemleri
- 7. Heapsort
- 8. Quiz Sorularının Çözümü
- Örnek Sorular
- Dersin Toparlaması

## 1. Heap Ağacının Tanımı

### 1.1 Birinci şart: complete binary tree

Heap ağaçları belirli bir düzene göre kurulan ağaçlardır. Uygulamada genellikle ikili ağaç kullanılır; bu yüzden "binary heap" denir. Hoca tahtaya iki ağaç çizip sınıfa hangi özelliği taşıdıklarını sordu (ekrandan, 00:15:00). Bir öğrenci "full binary tree" dedi; hoca bunun doğru olmadığını söyledi. Doğru cevap complete binary tree, yani sola yaslı, dengeli ikili ağaçtır. Tahtadaki ilk ağaçta kökün iki çocuğu vardır, sol çocuğun iki, sağ çocuğun bir çocuğu vardır ve son seviye soldan sağa boşluksuz dolmuştur; bu ağaç heap olabilir. İkinci ağaçta son seviyede sol çocuğun sağ tarafı boş bırakılıp sağdaki düğüme geçilmiştir; bu ağaç heap olamaz.

Bu şart gereklidir ama yeterli değildir. Hoca bunu soru olarak sordu: "Complete binary tree heap tree midir?" Cevap hayırdır; bir de düzen kuralı sağlanmalıdır.

### 1.2 İkinci şart: max heap ve min heap kuralı

İki tür heap vardır. Tahtadaki max heap örneği şöyledir (ekrandan, 00:20:00):

```text
Max heap:            Min heap:
        6                    2
      /   \                /   \
     4     5              5     7
    / \   /              / \   / \
   3   2 0              6   8 9   11
```

**Soru:** Bu ağacın max heap olduğu söyleniyorsa kural nedir? **Cevap:** Bir öğrenci önce "her parent'ın çocukları daha büyük ya da eşit" dedi, sonra cümleyi düzeltti: ebeveyn çocuklarından büyüktür. Hoca, cümle "parent'ın çocukları" diye kurulursa anlamın ters döndüğüne dikkat çekti.

Max heap kuralı alt ağaçlarda da geçerlidir. 6'nın altındaki 4 ve 5, 6'dan küçüktür. 4'ün alt ağacında 4, çocukları 3 ve 2'den büyüktür. Tek bir değer bile bu koşulu bozarsa ağaç max heap değildir.

Min heap'te tersi geçerlidir: küçük değer yukarıdadır, çocuklar ebeveynden büyüktür. Hoca burada önemli bir noktaya dikkat çekti: bir alt seviyedeki değerlerin üst seviyedeki bütün değerlerden büyük olması gerekmez. Min heap örneğinde 6, ebeveyni 5'ten büyüktür ama başka daldaki 7'den küçüktür. Önemli olan her düğümün yalnız kendi ebeveyniyle olan ilişkisidir.

Kural dizi gösterimiyle şöyle yazılır (ekrandan, 00:20:00):

$$\text{Max heap: } A[\text{parent}(i)] \ge A[i] \qquad \text{Min heap: } A[\text{parent}(i)] \le A[i]$$

Bu yüzden max heap'te en büyük eleman, min heap'te en küçük eleman köktedir.

> **Hocanın vurgusu:** Heap için birinci şart complete binary tree olmak, ikinci şart max ya da min olmasına göre ebeveynin çocuklarından büyük ya da küçük olmasıdır. Bu bütün ağaç ve bütün alt ağaçlar için geçerli olmalıdır.

## 2. Heap'in Dizide Saklanması

Hoca bir dizi kurdu. 0. göz boş bırakıldı, yerleştirme 1. gözden başladı (ekrandan, 00:25:00):

```text
indis :  0   1   2   3   4   5   6   7
dizi  :  _   6   4   5   3   2   0   1
```

Ağaç olarak çizildiğinde kök 6 (1. göz), çocukları 4 (2. göz) ve 5 (3. göz), yapraklar 3, 2, 0, 1'dir (4.-7. gözler).

**Soru:** Bu dizi bir heap ağacı olarak kullanılabilir mi? **Cevap:** Bir öğrenci kullanılabileceğini söyledi. Hoca onayladı: ağaç hem complete binary tree hem de max heap özelliğini sağlar.

Heap'in bir güzelliği, dizide hiç alan kaybetmeden saklanabilmesidir. Ağaç complete olduğu için dizideki değerler arka arkaya dizilir ve araya boşluk girmez. Bu zorunlu değildir, ama heap genellikle diziyle oluşturulur ve saklanır. 1. gözden başlayan dizide $i$. düğümün sol çocuğuna $2i$, sağ çocuğuna $2i+1$ ile ulaşılır.

## 3. Heapify İşlemi

### 3.1 Kuralı bozan ağaç

Hoca ikinci bir ağaç verdi (ekrandan, 00:25:00):

```text
        4
      /   \
     7     8
    / \   / \
   3   2 6   5
```

**Soru:** Bu ağaç heap kuralını sağlıyor mu, hangi düğüm bozuyor? **Cevap:** Bir öğrenci, max heap düşünülürse kökteki 4'ün bozduğunu, min heap düşünülürse 7, 8, 6 ve 5'in hepsinin bozduğunu söyledi. Ders max heap üzerinden devam etti.

Böyle bir dizilimi kurala uyacak şekilde düzenleme işlemine heapify denir. Ağacın türüne göre iki hali vardır: max heapify ve min heapify.

### 3.2 Aşağıdan mı, yukarıdan mı?

**Soru:** Bu ağacı düzeltmek için ne yapabiliriz? **Cevap:** Bir öğrenci en alttan başlamayı önerdi: önce 7 ile çocukları 3 ve 2'yi, sonra 8 ile 6 ve 5'i, en son 4 ile 7 ve 8'i karşılaştırmak. Hoca bu yolun bu örnekte daha fazla işlem gerektirdiğini ve sorun çıkardığını söyledi; bu örnekte yukarıdan aşağı ilerlemek daha uygundur. Başka bir öğrenci doğru yolu tarif etti: çocuklardan büyük olan ebeveynle yer değiştirir. 8 ile 4 yer değiştirir; sonra 4'ün yeni çocukları 6 ve 5'e bakılır, büyük olan 6 ile 4 yer değiştirir.

Hoca adımları tahtada gösterdi (ekrandan, 00:40:00). Kökün bozup bozmadığı çocuklarına bakılarak anlaşılır: 4, 7'den de 8'den de küçüktür. Önce sol çocuğa bakılır; 7 büyüktür, aday 7 olur. Sonra sağ çocuk adayla karşılaştırılır; 8, 7'den büyüktür, aday 8 olur. 4 ile 8 yer değiştirir:

```text
Adım 1:      8            Adım 2:      8
           /   \                     /   \
          7     4                   7     6
         / \   / \                 / \   / \
        3   2 6   5               3   2 4   5
```

Sol taraf bozulmadığı için yalnız 4'ün indiği sağ taraftan devam edilir. 4, çocukları 6 ve 5'ten küçüktür; büyük olan 6 yukarı çıkar, 4 aşağı iner. Artık 4'ün altında düğüm yoktur. İki adım sonunda ağaç max heap olur: `[8, 7, 6, 3, 2, 4, 5]`.

### 3.3 Max heapify kodu

Hoca kodu sınıfla birlikte yazdı (ekrandan, 00:40:00). Fonksiyon özyinelemelidir ve üç parametre alır: dizinin başlangıç adresi, ilgilenilen düğümün indisi ve dizinin boyutu.

```c
void max_heapify(int dizi[], int i, int N) {
    int left = 2 * i;
    int right = 2 * i + 1;
    int largest;
    if (left <= N && dizi[left] > dizi[i])
        largest = left;
    else
        largest = i;
    if (right <= N && dizi[right] > dizi[largest])
        largest = right;
    if (largest != i) {
        swap(dizi[i], dizi[largest]);   /* derste swap'ın yazıldığı varsayıldı */
        max_heapify(dizi, largest, N);
    }
}
```

> **Ek bilgi (derste anlatılmadı):** C'de `swap(dizi[i], dizi[largest])` biçimindeki bir çağrı değerleri kopyalayarak gönderdiği için diziyi değiştirmez. Gerçek bir C kodunda `swap(&dizi[i], &dizi[largest])` gibi adres alan bir fonksiyon ya da geçici değişkenle yer değiştirme kullanılır.

Kodun yazımı sırasında üç soru tartışıldı.

**Soru:** Sol çocuk ebeveynden büyükse ve sınırın içindeyse ne yapmalıyız? **Cevap:** Bir öğrenci `dizi[left]` ile `dizi[i]`'yi yer değiştirmeyi önerdi. Hoca, hemen yer değiştirmek yerine hangi bilginin saklanmasının daha akıllıca olacağını sordu, çünkü bir karşılaştırma daha yapılacaktır. Bir öğrenci 0/1 tipi bir bayrak önerdi; hoca daha basit bir çözüm istedi. Doğru cevap büyük olanın indisini saklamaktır: sol çocuk büyükse `largest = left`, değilse `largest = i`. Yer değiştirme en sonda bir kez yapılır.

**Soru:** Sağ çocuk hangi değerle karşılaştırılmalı? **Cevap:** Bir öğrenci `dizi[i]` dedi; doğru cevap `dizi[largest]`'tır. Amaç en büyükle yer değiştirmektir. Örnekte önce 4 ile 7 karşılaştırılır ve 7'nin yeri saklanır. Sonra 8'in 7'den büyük olup olmadığına bakılmalıdır. Sağ çocuk büyük değilse `else` koluna gerek yoktur, çünkü `largest` zaten atanmıştır.

**Soru:** Özyinelemeli çağrının ikinci parametresi ne olmalı? **Cevap:** Öğrencilerden `N-1` ve hem left hem right için iki ayrı çağrı önerileri geldi. Dizinin boyutu değişmez. Örnekte 4 ile 8 yer değiştirdikten sonra sağdan devam edildi. Yani hangi çocukla yer değiştirildiyse o taraftan ilerlenir, ikinci parametre `largest`'tır.

### 3.4 Özyineleme ne zaman durur?

**Soru:** Hangi düğüme ulaşınca fonksiyon kendini çağırmayı bırakır? **Cevap:** Yaprak düğüme (leaf node). Yaprak düğümde $2i$ ve $2i+1$ N'den büyüktür. `left <= N` ve `right <= N` koşulları sağlanmaz, `largest` `i` olarak kalır ve `largest != i` yanlış olduğu için çağrı yapılmaz. Örnekte 4, 6 ile yer değiştirdikten sonra yapraktadır ve fonksiyon geri döner.

**Soru:** Bu işlemde ağacın sol tarafı (3, 2) kontrol ediliyor mu? **Cevap:** Hoca soruyu bir sonraki örneğe bıraktı (bkz. 4.3).

### 3.5 Min heapify

Aradan sonra hoca, max heapify'dan min heapify'a geçerken neyin değişeceğini sordu. Bir öğrenci, değer karşılaştırmalarıyla birlikte `left <= N` koşulunun da `>=` olacağını söyledi. Başka bir öğrenci bunu düzeltti: N dizinin uzunluğudur, o kontrol değişmez. Hoca bu düzeltmeyi onayladı. `left <= N` ve `right <= N` kontrolleri yaprağa ulaşılıp ulaşılmadığını denetler. Değişen yalnız değer karşılaştırmalarıdır: `dizi[left] > dizi[i]` yerine `dizi[left] < dizi[i]`, `dizi[right] > dizi[largest]` yerine `dizi[right] < dizi[smallest]`. `largest` adı da `smallest` olur.

> **Hocanın vurgusu:** Min heapify'da sınır kontrollerini ters çevirme hatasına düşmeyin. Yalnız dizi elemanlarının karşılaştırmaları ters çevrilir.

## 4. Build Max Heap: Bütün Ağacı Heap'e Dönüştürmek

### 4.1 Yaprakların kontrolü gerekmez

Hoca yeni bir ağaç çizdi (ekrandan, 01:05:00):

```text
            8 (1)
          /     \
       7 (2)    6 (3)
       /  \     /  \
    3(4) 2(5) 4(6) 5(7)      N = 7
```

**Soru:** Bir ağacın heap kuralını sağlayıp sağlamadığını kontrol etmek için yaprakları kontrol etmek gerekir mi? **Cevap:** Hayır. Yaprakların altında düğüm yoktur. 7 kontrol edilirken 3 ve 2 zaten karşılaştırmaya girer.

**Soru:** Bütün düğümler sırayla kontrol edilecekse, kontrol edilecek son düğüm hangisidir? **Cevap:** 6, yani 3. eleman. $N = 7$'dir.

Hoca ikinci bir ağaç çizdi (ekrandan, 01:05:00):

```text
         9 (1)
        /   \
     5 (2)   4 (3)  <- yaprak
      /
   3 (4)  <- yaprak                N = 4
```

**Soru:** Bu ağaçta kontrol edilecek son düğüm hangisidir? **Cevap:** Bir öğrenci önce 4'ü (3. eleman) söyledi. Başka bir öğrenci düzeltti: 4 zaten yapraktır, kontrol edilecek son düğüm 5'tir (2. eleman). Hoca yaprakların tek bir seviyede olmak zorunda olmadığını vurguladı: bu ağaçta 3 ikinci seviyede, 4 birinci seviyede yapraktır. İki ağaç da max heap özelliğini sağlar.

**Soru:** Kontrol edilecek düğümlerin sayısının N ile ilişkisi nedir? **Cevap:** Bir öğrenci her zaman yarısı olduğunu, aşağı yuvarlandığını söyledi. Hoca onayladı: kontrol $\lfloor N/2 \rfloor$. düğümden başlar ($N = 7$ için 3, $N = 4$ için 2).

### 4.2 Sondan mı, baştan mı?

**Soru:** Yaprak olmayan düğümleri kontrol ederken sondan mı, ilk elemandan mı başlanır? **Cevap:** Bir öğrenci sondan başlanması gerektiğini söyledi: sondaki düğümün altında büyük bir değer varsa (örneğin 8) önce o yukarı çıkarılmalı, sonra üstteki düğümle karşılaştırılmalıdır. Hoca bunu bir örnekle sınadı.

### 4.3 Örnek: max heap'e dönüştürme

Verilen dizi `[5, 7, 6, 4, 8, 9, 1]`, $N = 7$ (ekrandan, 01:15:00):

```text
          5 (1)
        /     \
     7 (2)    6 (3)
     /  \     /  \
   4(4) 8(5) 9(6) 1(7)
```

$N/2 = 3$ olduğu için 3. düğümden (6) başlanır.

- **Adım 1 ($i = 3$):** 6'nın çocukları 9 ve 1'dir. 9 en büyüktür, 9 yukarı çıkar, 6 aşağı iner. 6'nın altında düğüm olmadığı için heapify biter. Dizi: `[5, 7, 9, 4, 8, 6, 1]`.
- **Adım 2 ($i = 2$):** 7'nin çocukları 4 ve 8'dir. 8 yukarı çıkar, 7 aşağı iner ve yapraktadır. Dizi: `[5, 8, 9, 4, 7, 6, 1]`.
- **Adım 3 ($i = 1$):** Kökteki 5'in çocukları 8 ve 9'dur. 9 yukarı çıkar, 5, 9'un eski yerine iner: `[9, 8, 5, 4, 7, 6, 1]`. Heapify bitmemiştir, çünkü 5 henüz yaprağa ulaşmamıştır.
- **Adım 4 (aynı heapify'ın devamı):** 5'in çocukları 6 ve 1'dir. 6 yukarı çıkar, 5 aşağı iner ve yapraktadır. Hoca bunu ayrı bir adım olarak gösterdi ama aynı özyinelemeli çağrının devamıdır.

Sonuç (ekrandan, 01:15:00):

```text
          9
        /   \
       8     6
      / \   / \
     4   7 5   1
```

Dizi `[9, 8, 6, 4, 7, 5, 1]` olur. Ağaç heap özelliğini sağlar.

Bu örnek 3.4'teki sorunun da cevabıdır. Önceki örnekteki max heapify bütün ağacı düzeltmek için değildi; yalnız bozan tek bir düğümün (4) yerini bulup aşağı kadar iniyordu. Bütün ağaç kontrol edilecekse $N/2$'den 1'e kadar her düğüm için max heapify çağrılır. Kökten başlayan son çağrıda, önceki derste yapılan işlem yaprağa kadar sürdürülür.

### 4.4 Build max heap kodu

Hoca kodu sınıfa yazdırdı. Bir öğrenci `while` ile $N/2$'den ilk elemana kadar gidip, sonra $N/2$ tarafını yeniden kontrol etmeyi önerdi; kontrolün yalnız bozan düğümler için mi yapılacağını sordu. Hoca bütün düğümlere tek tek bakmak gerektiğini, adım sayısı belli olduğu için `for` kullanılacağını söyledi (ekrandan, 01:15:00):

```c
void build_maxHeap(int dizi[], int N) {
    int i;
    for (i = N / 2; i >= 1; i--)
        max_heapify(dizi, i, N);
}
```

**Soru:** Bu kod örnekteki gibi önce 3 numaralı düğümün alt ağacına inip sonra 2'ye, 1'e geçiyor mu? Kök işlendikten sonra 3 numaralı alt ağaca tekrar dönülüyor gibi görünüyordu. **Cevap:** Hoca adımları tekrar izledi. İlk turda `max_heapify(dizi, 3, 7)` 6 ile 9'u yer değiştirir. İkinci turda `i = 2` için 7 ile 8 yer değiştirir. Son turda `i = 1` için 5 ile 9 yer değiştirir; 5 yaprağa ulaşmadığı için özyinelemeli çağrı 5 ile 6'yı da yer değiştirir. 3 numaralı alt ağaca dönüş ayrı bir tur değildir, kökten başlayan heapify'ın özyinelemeli devamıdır.

Max heapify nasıl yapılıyorsa min heap için de aynısı geçerlidir; yalnız küçüktür/büyüktür koşulları değişir.

## 5. Karmaşıklık: Max Heapify ve Build Max Heap

### 5.1 Max heapify: $O(\log n)$

**Soru:** Tek bir eleman için max heapify'ın karmaşıklığı nedir? **Cevap:** Bir öğrenci $N/2$ dedi. Hoca bunun doğru bir ifade olmadığını söyledi ve ağacın tepesinden en alt noktasına en uzun uzaklığı sordu. Cevap $\log n$'dir; dolayısıyla max heapify $O(\log n)$'dir. Örnekte 5 önce 8 ve 9 ile karşılaştırıldı, 9'un yerine indi, sonra 6 ve 1 ile karşılaştırıldı: 7 elemanlı dizide 2-3 adım. Her adımda ikiye bölünerek ilerlendiği için karmaşıklık $\log_2 n$'dir. Hoca aynı mantığın binary search'te de olduğunu hatırlattı.

### 5.2 Build max heap: $O(n)$

**Soru:** Max heap ağacını oluşturmanın karmaşıklığı nedir? **Cevap:** Bir öğrenci $n \log n$ dedi: döngü $N/2$ kez döner ve her turda $\log n$'lik heapify çağrılır. Hoca bu cevabın soru işareti taşıdığını söyledi. Max heap oluşturmanın karmaşıklığı $O(n)$ olarak geçer. Her düğüm $\log n$ adım inmez. Hoca, en kötü durumda yalnız bir elemanın (kökün) $\log n$ adım indiğini, diğerlerinin bir-iki gibi sabit sayıda adım ilerlediğini söyledi. Konuya heapsort'ta geri dönüleceğini belirtti.

> **Ders sonrası not:** Hoca "yalnız bir eleman $\log n$ adım iner, diğerleri sabit adım ilerler" dedi; bu sezgisel bir anlatımdır. Kesin gerekçe şudur: yüksekliği $h$ olan düğümler en çok $h$ adım iner ve yüksekliği $h$ olan düğüm sayısı yaklaşık $n/2^{h+1}$'dir. Toplam iş $\sum_h h \cdot n/2^{h+1} \le n$ olduğu için build max heap $O(n)$'dir.

## 6. Heap Ağacı İşlemleri

### 6.1 Hangi işlemler yapılır?

**Soru:** Bir heap ağacı üzerinde hangi işlemler yapılır? **Cevap:** Bir öğrenci swap dedi; hoca bunun heapify içindeki bir adım olduğunu, heap üzerindeki işlemi sorduğunu belirtti. Öğrencilerden delete, maksimum bulma (get max / get min) ve insert cevapları geldi (ekrandan, 01:35:00). Update ve search heap'te sık uygulanan işlemler değildir. Heap ağaçları daha çok insert ve delete için kullanılır. Uygulama alanları heapsort ve priority queue'dur (öncelikli kuyruk). Öncelikli kuyruk heap ağacıyla gerçeklenir ve oldukça verimli bir yapıdır.

### 6.2 Insert

Hoca bir max heap verdi ve 10'un eklenmesini istedi (ekrandan, 01:35:00):

```text
        9
      /   \
     6     8
    / \   /
   2   5 7
```

Bir öğrenci özyinelemeli olarak üstten başlayıp büyükse yerine yazmayı önerdi. Hoca dizide 6 eleman olduğunu, eklemeden sonra 7 eleman olacağını hatırlattı. 7. eleman dizinin son gözüne yerleşecektir ama yeni elemanın sonunda nerede duracağı (sonda, arada ya da en üstte) bilinmez. Önce eleman bir yere konmalı, sonra işlem yapılmalıdır. Eleman en alta, dizinin 7. gözüne konur ve yukarı doğru kontrol edilir:

- 10, ebeveyni 8'den büyüktür; 10 yukarı çıkar, 8 aşağı iner: `[9, 6, 10, 2, 5, 7, 8]`.
- 10, ebeveyni 9'dan büyüktür; 10 köke çıkar: `[10, 6, 9, 2, 5, 7, 8]`.

**Soru:** Yeni eleman yalnız ebeveyniyle mi karşılaştırılmalı, yoksa tam bir heapify mı gerekir? **Cevap:** Bir öğrenci yalnız üstteki düğümle karşılaştırmanın yeteceğini söyledi. Başka bir öğrenci yetmeyeceğini savundu ve karşı örnek önerdi (ekrandan, 01:35:00):

```text
        9                        9
      /   \                    /   \
     8     6       7 ekle     8     7
    / \   /       ------->   / \   / \
   1   2 5                  1   2 5   6
```

7, ebeveyni 6'dan büyüktür, yukarı çıkar. Sonra ebeveyni 9'dan küçüktür, durur. Öneren öğrenci 7 yukarı çıkınca 8 ile sorun olacağını düşünmüştü, ama 7 ile 8 kardeştir ve heap kuralı kardeşler arasında bir düzen istemez. Başka bir öğrenci gerekçeyi açıkladı: heap complete binary tree olduğu için ekleme her zaman sona yapılır, bu yüzden yalnız ebeveynle karşılaştırmak yeterlidir.

Sonuç: insert'te gelen eleman sona yerleştirilir, max heap için ebeveyninden büyük olup olmadığına (min heap için küçük olup olmadığına) bakılır. Büyükse yukarı alınır, ebeveyn aşağı iner; ebeveyn sol çocuğun da sağ çocuğun da yerine inebilir. Yukarı taşınan eleman bir üstüyle yeniden karşılaştırılır. Bu işlem köke ulaşılana kadar sürer. Hoca bu kısmı delete'ten sonra toparlayacağını söyledi (bkz. 6.5).

### 6.3 Get max ve get min

**Soru:** Heap'te get max ve get min'in karmaşıklığı nedir? **Cevap:** Bir öğrenci, max heap'te maksimumun doğrudan kökten $O(1)$'de alındığını söyledi; min heap'te minimum için de aynısı geçerlidir. Max heap'te minimum için yalnız en alttaki düğümlere bakmanın yeteceğini ekledi.

Hoca, en alttaki düğümlerin hepsinin aynı seviyede olmak zorunda olup olmadığını sordu. 9, 5, 4, 3 ağacında iki yaprak vardır: biri birinci, diğeri ikinci seviyededir. Doğru ifade şudur: bütün yaprak düğümler içindeki en küçük (ya da en büyük) elemana bakılır.

**Soru:** Max heap'te minimumu bulmak için kaç kontrol gerekir, nereden nereye? **Cevap:** Bir öğrenci $N/2$ dedi: dizinin ortasından sonuna kadar, yani $N/2 + 1$'den $N$'e kadar. Hoca onayladı. 8, 7, 6, 3, 2, 4, 5 ağacında 3, 2, 4 ve 5; 9, 5, 4, 3 ağacında 4 ve 3 kontrol edilir.

### 6.4 Delete

Delete için hoca şu max heap'i verdi ve 9'u silmek istedi (ekrandan, 02:05:00):

```text
        9
      /   \
     8     6
    / \   /
   2   3 1          N = 6
```

<!-- BELİRSİZ: Hoca altyazıda ağacı "9, 8, 6, 2, 5 ve 1" diye okudu; tahtada 5 sonradan 3 olarak düzeltilmiş görünüyor. Not tahtadaki son hali (3) kullanır. -->

**İlk öneri:** Bir öğrenci 9'un altındaki iki elemandan büyüğünü 9'un yerine yazmayı ve bu şekilde en alta kadar inmeyi önerdi. Hoca öneriyi uyguladı: 9 aşağı itildi ve en alta, 2 ile 1'in yanına düştü. Hoca 9'un olduğu yerin boşaltılıp boşaltılamayacağını sordu. Boşaltılırsa ağaçta bir boşluk oluşur ve complete binary tree özelliği kaybolur. Bu yaklaşım istenen sonuca götürmez.

**İkinci öneri:** Bir öğrenci, ağaç bağlı liste ile kurulmuşsa 9'u doğrudan silip orayı boş bırakmayı sordu. Hoca bu durumda ağacın kökü kalmayacağını, bunun da işe yaramayacağını belirtti.

**Doğru yaklaşım:** Hoca ipucu verdi: bir elemanı dizinin dışında tutmak için onu en kolay nereye koyabiliriz? Bir öğrenci yaprak düğümleri, sonra son elemanı söyledi. Başka bir öğrenci, sona konan elemanı yok saymak için dizinin sınırının bir azaltılacağını ekledi.

- **Adım 1:** 9 ile son eleman 1 yer değiştirir: `[1, 8, 6, 2, 3, 9]`.
- **N bir azaltılır:** $N = 5$. 9 hâlâ 6. gözde durur ama döngüler 5 elemana kadar gittiği için 6. göz yok sayılır. Kökteki 1 heap özelliğini bozmuştur, max heapify gerekir.
- **Adım 2:** 1 ile çocukları 8 ve 6 karşılaştırılır, 8 yukarı çıkar: `[8, 1, 6, 2, 3 | 9]`. 1 henüz yaprakta değildir, heapify sürer.
- **Adım 3:** 1 ile çocukları 2 ve 3 karşılaştırılır, 3 yukarı çıkar: `[8, 3, 6, 2, 1 | 9]`.

Ağaç hem max heap özelliğini korur hem de 9 devre dışı kalmıştır (ekrandan, 02:05:00).

> **Hocanın vurgusu:** Delete'te kök ile son eleman değil, silinecek eleman ile son eleman yer değiştirir. Örnekte kök silindiği için kök ile sonuncu yer değiştirdi. 6, 8, 2 ya da 3 silinecek olsaydı o düğüm son elemanla yer değiştirirdi.

**Soru:** Bundan sonra bir insert yapılırsa 9'un üzerine mi yazılır? **Cevap:** Evet. N artık 5 olduğu için yeni eleman N+1. göze, 9'un üzerine yazılır.

### 6.5 Bottom-up ve top-down heapify

Delete'teki yukarıdan aşağı heapify, daha önce görülen max heapify ve min heapify ile aynıdır: ebeveynin altındaki çocuklardan büyük olan yukarı taşınır. Insert'teki bottom-up heapify (up-heap) farklıdır: çocuklarla karşılaştırmaya gerek yoktur, yalnız elemanın ebeveyninden büyük olup olmadığına bakılır. Büyükse yukarı taşınır ve tekrar kontrol edilir; bu köke ulaşılana kadar sürer. Hoca, durma koşulunun farklı biçimlerde yazılabileceğini söyledi; örneğin indis köke ulaştığında ya da indis sıfırdan büyük olduğu sürece devam et gibi.

Özetle bottom-up heapify'da yukarı taşırken yalnız ebeveyne bakılır. Top-down heapify'da iki çocuk kontrol edilir ve max ya da min heap'e göre büyük ya da küçük olan yukarı taşınır.

### 6.6 Insert ve delete karmaşıklığı

**Soru:** Delete ve insert'in karmaşıklığı nedir? **Cevap:** Bir öğrenci insert'in bottom-up olduğu için $O(\log n)$, delete'in top-down olduğu için $O(n)$ olacağını söyledi. Hoca max heapify'ın da $O(\log n)$ olduğunu hatırlattı. $\log n$ olmayan durum yalnız build max heap, yani bütün düğümlerin kontrol edilmesidir. Yukarıdan aşağı inen heapify de ağacın yüksekliği kadar sürer. İki işlem de $O(\log n)$'dir.

## 7. Heapsort

### 7.1 Fikir

Hoca bir heap verdi ve sıralamak istedi (ekrandan, 02:10:00):

```text
        9
      /   \
     6     8
    / \   /
   2   5 7
```

Bir öğrenci, ikili arama ağacındaki gibi küçüğü sola, büyüğü sağa yerleştirmeyi önerdi. Hoca bunun heap özelliğini bozacağını ve sıralamayı tek seferde vermeyeceğini söyledi. İstenen, işlemler bitince dizi yazdırıldığında sıralı sonucun doğrudan görülmesidir.

En büyük eleman köktedir. İkinci büyük, kökün çocuklarından büyük olandır ve yukarı taşınmalıdır. Bunun için önce 9 bir yere konmalıdır. Hoca "delete'ten esintiler var" diye ipucu verdi. Bir öğrenci 9'u son elemanın bir sağına koymayı önerdi; hoca yaklaştığını ama 9'un son elemanla yer değiştirmesi gerektiğini söyledi.

### 7.2 Adım adım heapsort

Tahtadaki adımlar şöyledir (ekrandan, 02:15:00). Her turda kök ile son eleman yer değiştirir, N bir azaltılır ve kökte heapify yapılır. Dikey çizginin sağı sıralanmış kısımdır.

```text
Başlangıç               : [9, 6, 8, 2, 5, 7]
9 <-> 7, N = 5           : [7, 6, 8, 2, 5 | 9]
heapify                  : [8, 6, 7, 2, 5 | 9]
8 <-> 5, N = 4           : [5, 6, 7, 2 | 8, 9]
heapify                  : [7, 6, 5, 2 | 8, 9]
7 <-> 2, N = 3           : [2, 6, 5 | 7, 8, 9]
heapify                  : [6, 2, 5 | 7, 8, 9]
6 <-> 5, N = 2           : [5, 2 | 6, 7, 8, 9]
5 <-> 2, N = 1           : [2 | 5, 6, 7, 8, 9]
Sonuç                    : [2, 5, 6, 7, 8, 9]
```

**Soru:** İkinci büyük eleman (8) nereye yazılmalı? **Cevap:** Bir öğrenci sohbetten $N-1$. göz cevabını verdi: 8, o gözdeki 5 ile yer değiştirir. Hoca, heapify'ın zarar görmemesi için her turda neyin değişmesi gerektiğini sordu. Cevap: N her turda bir azaltılır.

> **Ders sonrası not:** Hoca başta "büyükten küçüğe sıralamak istiyoruz" dedi. Max heap ile yapılan bu heapsort diziyi küçükten büyüğe sıralar; derste de sonuç `2, 5, 6, 7, 8, 9` olarak gösterildi. Dizi sondan başa okunursa büyükten küçüğe sıra elde edilir.

**Soru:** N'yi her turda bir azaltmak yerine $N - i$ ile işlem yapmak yanlış olur mu? **Cevap:** Öğrenci gerekçesini açıkladı: heapify kodundaki `left <= N` ve `right <= N` kontrolleri yüzünden N azaltılmazsa sıralanmış 7, 8, 9 yapraklarına kadar inilir; $N - i$ gönderilirse sorun olmaz. Hoca emin olmadığını, kontrol etmesi gerektiğini söyledi; bunun bir seçenek olabileceğini, derste ise boyutu her seferinde bir azaltan bir tasarım yapıldığını belirtti.

> **Ek bilgi (derste anlatılmadı):** Döngü değişkeni $i$ ile her turda heapify'a $N - i$ gönderilmesi, N'yi her turda bir azaltmakla aynı sınırı verir. İki yazım aynı algoritmadır.

### 7.3 Heapsort'un temel prensibi ve uygulamaları

Heapsort en büyük elemanı sona koyar, ikinci büyüğü heapify ile yukarı taşır ve sondan bir önceye koyar, sonra üçüncü büyüğü yukarı taşır ve sondan üçüncü elemanla yer değiştirir. Bu yüzden heap ağaçları öncelikli kuyruklarda kullanılır. Ayrıca k. en büyük ya da k. en küçük elemanı bulmak için kullanılır; heap ile bu elemana çok hızlı ulaşılır.

### 7.4 Heapsort'un karmaşıklığı

**Soru:** Heapsort'un karmaşıklığı nedir? En büyük elemanla son elemanı yer değiştirme işi kaç kez yapıldı? **Cevap:** $n$ kez. Heapify $O(\log n)$ olduğu için toplam $O(n \log n)$ olur. Hoca onayladı: döngü $n$ kez çağrılır, her adımda en kötü durumda $O(\log n)$'lik bir heapify yapılır, heapsort $O(n \log n)$'dir.

**Soru:** Başlangıçta heap olmayan normal bir dizi heapsort ile sıralanırsa önce build heap yapılır; karmaşıklık değişir mi? Hoca örnek verdi: `[5, 1, 2, 3, 4, 7, 6]` (ekrandan, 02:20:00). **Cevap:** Bir öğrenci önce build max heap ile normal bir heap'e çevrileceğini, sonra heapsort yapılacağını söyledi. İki işlem iç içe değil arka arkaya olduğu için karmaşıklık değişmez. Hoca onayladı. Ağaç bir kez üretildikten sonra insert ve delete $O(\log n)$'de yapıldığı için yapı sıralı biçimde kullanılmaya devam eder.

Bir öğrenci build max heap'in karmaşıklığının $O(n)$ olduğunu hatırlattı. Hoca bunu onayladı: $O(n)$, $O(n \log n)$'den küçük olduğu için toplamda ihmal edilir; ama ağacı oluşturma maliyeti işin içinde vardır.

> **Hocanın vurgusu:** Heapsort'un toplam maliyetine ağacı oluşturma maliyeti ($O(n)$) de girer. $O(n \log n)$ yanında küçük kaldığı için toplam $O(n \log n)$'dir.

## 8. Quiz Sorularının Çözümü

Dersin son bölümünde hoca bir önceki haftanın quiz sorularını çözdü. Soru metinleri ve cevaplar Örnek Sorular bölümünde ayrıntılı verilmiştir. Hocanın açıklamalarından öne çıkanlar:

- **Pre-order gezinti:** Önce kök, sonra sol alt ağaç, sonra sağ alt ağaç ziyaret edilir. Yaprağa ulaşılınca özyinelemeli olarak yukarı dönülür.
- **Çemberde eleme ile seçim:** Çember şeklinde dizilen öğrencilerden her üçüncüsünün elendiği problem dairesel bağlı liste (circular linked list) ile gerçeklenir.
- **Yığıtla kuyruk:** Kuyruk ekleme işlemi (enqueue) ile çıkarma işlemi (dequeue) birbirine karıştırılmamalıdır.
- **Dosya sistemleri:** Ağaç yapısı kullanır ama ikili ağaç kullanmaz; bir klasörün altında ikiden fazla klasör ya da dosya olabilir.
- **Çift yönlü bağlı liste:** Bir elemanı silmek için o elemanın adresi yeterlidir, çünkü previous ve next adreslerine sahipsiniz. Tek yönlü bağlı listede yalnız adres bilgisi yetmez.
- **Labirentteki fare:** Yığıt kullanılır. Kapalı duvara çarpınca bir önceki adıma geri dönülür, başka yol varsa ona gidilir.
- **Özyinelemeli bağlı liste fonksiyonu:** `printf` özyinelemeli çağrıdan sonra olduğu için liste sondan başa yazdırılır. `printf` çağrıdan önce olsaydı cevap değişirdi.
- **Dairesel kuyruk:** Yeni elemanın adresi $(rear + 1) \bmod n$'dir. Bir dizi söz konusu olduğu için `rear->next` gibi bir bağlı liste erişimi seçenek değildir.
- **Arama karmaşıklıkları:** Soru "uygun en iyi algoritma ile en kötü durum karmaşıklığını" sorar, tek bir karmaşıklık istenir.

> **Hocanın vurgusu:** Dairesel kuyrukta indis $n$'e ulaşınca başa dönülmelidir; bunun için mod alınır ya da bir kontrol yapılır.

## Örnek Sorular

### Soru 1: Heap olup olmadığını belirleme (ekrandan, 00:25:00)

1. gözden başlayan `[6, 4, 5, 3, 2, 0, 1]` dizisi bir heap ağacı olarak kullanılabilir mi?

> **Çözüm:** Evet. Ağaç complete binary tree'dir ve her ebeveyn çocuklarından büyüktür (6 > 4, 5; 4 > 3, 2; 5 > 0, 1). Bu bir max heap'tir.

### Soru 2: Kuralı bozan düğüm ve max heapify (ekrandan, 00:25:00)

`[4, 7, 8, 3, 2, 6, 5]` ağacında heap kuralını hangi düğüm bozar? Max heapify ile düzeltiniz.

> **Çözüm:** Max heap için kökteki 4 bozar (min heap düşünülürse 7, 8, 6, 5 bozar). 4 ↔ 8, sonra 4 ↔ 6. Sonuç: `[8, 7, 6, 3, 2, 4, 5]`.

### Soru 3: Kontrol edilecek son düğüm (ekrandan, 01:05:00)

`[8, 7, 6, 3, 2, 4, 5]` ($N = 7$) ve `[9, 5, 4, 3]` ($N = 4$) ağaçlarında heap kontrolü için bakılacak son düğüm hangisidir? N ile ilişkisi nedir?

> **Çözüm:** Birinci ağaçta 3. düğüm (6), ikinci ağaçta 2. düğüm (5). İkinci ağaçta 4 (3. düğüm) yapraktır. Kontrol $\lfloor N/2 \rfloor$. düğümden başlar.

### Soru 4: Max heap'e dönüştürme (ekrandan, 01:15:00)

`[5, 7, 6, 4, 8, 9, 1]` dizisini max heap'e dönüştürünüz. Hangi düğümden başlanır?

> **Çözüm:** $N/2 = 3$. düğümden (6) başlanır. $i=3$: `[5, 7, 9, 4, 8, 6, 1]`; $i=2$: `[5, 8, 9, 4, 7, 6, 1]`; $i=1$: 5 ↔ 9, sonra 5 ↔ 6 → `[9, 8, 6, 4, 7, 5, 1]`.

### Soru 5: Build max heap kodu (derste sözlü, 01:11:58)

`build_maxHeap(int dizi[], int N)` fonksiyonunun gövdesini yazınız.

> **Çözüm:** `for (i = N/2; i >= 1; i--) max_heapify(dizi, i, N);` (bkz. 4.4).

### Soru 6: Karmaşıklıklar (derste sözlü, 01:18:42 ve 01:20:59)

Tek bir eleman için max heapify'ın ve max heap ağacını oluşturmanın karmaşıklığı nedir?

> **Çözüm:** Max heapify $O(\log n)$ (ağacın yüksekliği). Build max heap $O(n)$.

### Soru 7: Insert (ekrandan, 01:35:00)

`[9, 6, 8, 2, 5, 7]` max heap'ine 10, `[9, 8, 6, 1, 2, 5]` max heap'ine 7 ekleyiniz.

> **Çözüm:** 10 sona eklenir, 8 ile sonra 9 ile yer değiştirir: `[10, 6, 9, 2, 5, 7, 8]`. 7 sona eklenir, 6 ile yer değiştirir, 9'dan küçük olduğu için durur: `[9, 8, 7, 1, 2, 5, 6]`.

### Soru 8: Max heap'te minimum (derste sözlü, 01:37:42)

Max heap'te minimum değeri bulmak için kaç kontrol yapılır, hangi gözlere bakılır?

> **Çözüm:** Yalnız yapraklara bakılır: $N/2 + 1$'den $N$'e kadar, yaklaşık $N/2$ kontrol.

### Soru 9: Delete (ekrandan, 02:05:00)

`[9, 8, 6, 2, 3, 1]` max heap'inden 9'u siliniz.

> **Çözüm:** 9 ↔ 1, N = 5. Kökte heapify: 1 ↔ 8, sonra 1 ↔ 3. Sonuç: `[8, 3, 6, 2, 1]` (9, 6. gözde ama N'nin dışında).

### Soru 10: Heapsort (ekrandan, 02:15:00)

`[9, 6, 8, 2, 5, 7]` heap'ini heapsort ile sıralayınız. Karmaşıklığı nedir?

> **Çözüm:** Adımlar 7.2'dedir. Sonuç `[2, 5, 6, 7, 8, 9]`. $O(n \log n)$.

### Soru 11: Heap olmayan dizide heapsort (ekrandan, 02:20:00)

`[5, 1, 2, 3, 4, 7, 6]` dizisi heapsort ile sıralanacaksa karmaşıklık değişir mi?

> **Çözüm:** Önce build max heap ($O(n)$), sonra heapsort ($O(n \log n)$) yapılır. İşlemler arka arkaya olduğu için toplam $O(n \log n)$'dir.

> **Çözüm (derste verilmedi):** Build max heap sonucu `[7, 4, 6, 3, 1, 2, 5]` olur (python ile doğrulandı).

### Soru 12: Pre-order gezinti (quiz, ekrandan, 02:30:00)

Verilen ikili ağaç pre-order traversal (kök önde gezinti) ile dolaşıldığında ziyaret sıralarına göre düğümlerin değerlerini listeleyiniz.

```text
              25
           /      \
         19        37
        /  \         \
       5    22        44
        \   /        /  \
         8 20       41   50
```

> **Çözüm:** 25-19-5-8-22-20-37-44-41-50.

### Soru 13: Başkan seçimi (quiz, ekrandan, 02:30:00)

21 kişilik bir sınıfta sınıf başkanı ve yardımcısı seçilecektir. Öğrenciler çember şeklinde diziliyor, birinci öğrenciden saymaya başlanarak her üçüncü öğrenci eleniyor (ilk elenen 3. öğrencidir). Sona kalan 2 öğrenci başkan ve yardımcısı olarak seçiliyor. Çemberdeki hangi öğrenciler seçilir? Hangi veri yapısıyla gerçeklenir?

> **Çözüm:** 2 ve 16. öğrenciler (python ile doğrulandı). Dairesel bağlı liste (circular linked list) ile gerçeklenir.

### Soru 14: Yığıtla kuyruk (quiz, ekrandan, 02:30:00)

Elimizde PUSH, POP işlemlerine ilave olarak REVERSE (elemanların sırasını ters çevirme) işlemini de yapabilen bir yığıt var. Bu yığıt kullanılarak sıralı bir kuyruk veri yapısı oluşturulmak isteniyor. ENQUEUE ve DEQUEUE işlemleri sırayla hangi yığıt işlemleriyle gerçekleştirilir?

> **Çözüm:** Hocanın derste verdiği cevap: ENQUEUE = PUSH; DEQUEUE = REVERSE, POP, REVERSE. Reverse ile yığıtın en altındaki (en eski) eleman üste gelir, pop ile alınır, ikinci reverse ile yığıt eski haline döner.

> **Ders sonrası not:** Hoca LMS'te yazan "REVERSE-PUSH-REVERSE // POP" cevabının doğru olmadığını söyledi. Bu tasarım da çalışır: yığıtın tepesi kuyruğun önü olarak tutulur, yeni eleman reverse-push-reverse ile en alta (kuyruğun sonuna) eklenir, dequeue tek pop ile yapılır. İki tasarım da python ile denendi ve aynı FIFO sırasını verdi.

### Soru 15: Casus kodu (quiz, ekrandan, 02:35:00)

İki casus, anahtar kodları eşleştiğinde birbirine güvenerek iletişime geçecektir. String olarak verilen kodlama şu kurala göre çözülür: karakter dizisindeki her adreste tekil bir harf [a-z] ya da rakam [0-9] vardır; bir rakam görüldüğünde rakamın değeri kadar önündeki karakter silinir; kalan karakterler anahtar kodu oluşturur. `kod1 = "abcde2fgh1ijk0lmn3oprs1"` için hangi veri yapısının kullanılması uygundur? Toplam kaç kez hangi fonksiyon çağrılır? Casus kodunun karakter sayısı kaçtır?

> **Çözüm:** Yığıt. Harfler push edilir, rakam gelince o kadar pop yapılır: `2` ile e, d; `1` ile h; `0` ile hiçbiri; `3` ile n, m, l; `1` ile s çıkar. Kalan `abcfgijkopr` (11 karakter) kodu görmek için yığıttan çıkarılır. Toplam 18 push, 18 pop; kod 11 karakterdir. Cevap: STACK - 18 - PUSH - 18 - POP - 11 (python ile doğrulandı).

### Soru 16: Doğru/yanlış (quiz, ekrandan, 02:35:00)

Aşağıdaki bilgileri sırasıyla doğru (D) ya da yanlış (Y) olarak işaretleyiniz:

- Derleyiciler bazı işlemler için ağaç yapısı kullanabilir.
- Derleyiciler bazı işlemler için yığın yapısı kullanabilir.
- Dosya sistemleri ikili ağaç yapısından faydalanır.
- Double linked list'te yer alan herhangi bir elemanı silmek için silinecek elemanın adres bilgisi yeterlidir.
- N elemanlı sıralı bir dizinin (N+1). gözüne yeni bir eleman ekleniyor. Bu durumdaki dizi insertion sort ve bubble sort algoritmalarıyla en kötü durumda O(N) karmaşıklıkla sıralanır.

> **Çözüm:** D D Y D Y. Derleyiciler sözdizimi ağacı (syntax tree) kurar ve aritmetik ifadelerde operand/operatör yönetimi için yığıt kullanır. Dosya sistemi ağaçtır ama ikili değildir. Çift yönlü listede previous ve next adresleri elemanın içindedir. Son maddede bubble sort ifadesi çıkarılırsa cümle doğru olur.
>
> Hoca son maddeyi örnekle açıkladı: `2, 3, 4, 5, 6` sıralı, sona 1 geliyor. Bubble sort ardışık elemanları karşılaştırır ve 1'i her turda bir göz sola taşır; 1'in başa gelmesi $O(n^2)$ karşılaştırma ister. Insertion sort'ta ise 1 sırayla 6, 5, 4, 3, 2 ile karşılaştırılır, bunlar birer sağa kayar ve 1 başa konur: $O(n)$.

### Soru 17: Döngüde toplama sayısı (quiz, ekrandan, 02:35:00 ve 02:45:00)

`for(k=1; k<N; k=k*2)` döngüsünün içindeki toplama işlemi kaç kez yapılır? Şıklar arasında $N/2$, $\log N$, $N \cdot N$, Hiçbiri vardır.

<!-- BELİRSİZ: Döngü gövdesi ve A şıkkı karelerde görünmüyor. -->

> **Çözüm:** $\log N$ (C şıkkı). k her adımda iki katına çıkar: 1'den 8'e 3 adımda (2, 4, 8), 16'ya 4 adımda gidilir.

### Soru 18: Labirentteki fare (quiz, ekrandan, 02:40:00)

Labirentte çıkış arayan fare probleminin çözümü için en uygun veri yapısı nedir?

> **Çözüm:** Yığın (yığıt). Çıkmaz bir yere gelince bir önceki adıma geri dönülür.

### Soru 19: mystery fonksiyonu (quiz, ekrandan, 02:40:00)

Bir linkli listenin başlangıç elemanının adresi `head` değişkeninde tutulmaktadır. Aşağıdaki `mystery` fonksiyonu ne yapar?

```c
struct node {
    int data;
    struct node *next;
};
...
void mystery(struct node *head) {
    if (head == NULL)
        return;
    mystery(head->next);
    printf("%d ", head->data);
}
```

Şıklar: A) tüm düğümlerin değerlerini baştan sona yazdırır, B) ilk düğümün değerini yazdırır, C) tüm düğümlerin değerlerini sondan başa yazdırır, D) son düğümün değerini yazdırır, E) Hiçbiri.

> **Çözüm:** C. Fonksiyon önce kendini `head->next` ile çağırır ve NULL'a kadar iner. Yazdırma, çağrı döndükten sonra yapılır: önce son eleman, sonra bir öncekiler yazdırılır. `printf` özyinelemeli çağrıdan önce olsaydı cevap A olurdu.

### Soru 20: Dairesel kuyruk (quiz, derste sözlü, 02:40:17)

Bir dairesel kuyruk n elemanlı bir dizide saklanmaktadır. `rear` değişkeni kuyruktaki son elemanın adresini gösteriyorsa yeni gelen eleman dizinin hangi adresine yerleşir?

> **Çözüm:** $(rear + 1) \bmod n$.

### Soru 21: Arama karmaşıklıkları (quiz, derste sözlü, 02:41:05)

N elemanlı bir yapıda dışarıdan verilen bir elemanın yerinin bulunması işleminin, uygun olan en iyi algoritma ile en kötü durum karmaşıklığı aşağıdaki senaryolarda nedir: sırasız dizi, sıralı dizi, sıralı bağlı liste, sıralı çift yönlü bağlı liste?

> **Çözüm:** Sırasız dizi $O(n)$; sıralı dizi (binary search) $O(\log n)$; sıralı bağlı liste $O(n)$; sıralı çift yönlü bağlı liste $O(n)$. Kuyruk (tail) adresi bilinse de elemanın var olup olmadığını anlamak için elemanlara tek tek bakmak gerekir, karmaşıklık değişmez.

## Dersin Toparlaması

Bu derste heap ağacının iki şartı (complete binary tree olmak ve ebeveyn-çocuk düzen kuralı), heap'in dizide $2i$ / $2i+1$ indeksleriyle boşluksuz saklanması ve heapify işlemi işlendi. Max heapify kodu `largest` indisini tutacak şekilde yazıldı. Özyinelemenin yaprakta durduğu, min heapify'da yalnız değer karşılaştırmalarının ters döndüğü gösterildi. Tek bir heapify'ın bütün ağacı düzeltmediği, bunun için $N/2$'den 1'e kadar her düğümde heapify çağıran build max heap'in gerektiği örnekle anlatıldı. Max heapify $O(\log n)$, build max heap $O(n)$ olarak tartışıldı. Heap işlemleri olarak get max/get min, bottom-up heapify ile insert ve son elemanla yer değiştirip top-down heapify yapan delete görüldü. Bunların üzerine heapsort kuruldu: kök sona alınır, N azaltılır, heapify yapılır; toplam $O(n \log n)$.

Dersin son bölümünde önceki quizin soruları çözüldü: ağaç gezintisi, dairesel bağlı liste, yığıtla kuyruk, yığıt uygulamaları, özyinelemeli liste fonksiyonu, dairesel kuyruk ve arama karmaşıklıkları. Hoca, heap ağaçlarının k. en büyük/en küçük elemanı bulmak ve sıralama için kullanıldığını, sınavdan sonraki haftada görülecek öncelikli kuyruk (priority queue) için de uygun bir yapı olduğunu belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
