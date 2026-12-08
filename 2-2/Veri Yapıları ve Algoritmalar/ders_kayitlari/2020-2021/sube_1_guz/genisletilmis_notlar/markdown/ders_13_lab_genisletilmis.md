# Ders 13 Lab Genişletilmiş Notu: Counting Sort, Radix Sort (LSD ve MSD) ve Sıralama Algoritmalarının Karşılaştırılması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Son quiz sorularının gözden geçirilmesi
- 2. Space-time tradeoff
- 3. Comparison counting sort
- 4. Distribution counting sort
- 5. Radix sort ve LSD radix sort
- 6. MSD radix sort
- 7. Sıralama algoritmalarının değerlendirilmesi ve karşılaştırılması
- 8. Örnek Sorular

## 1. Son quiz sorularının gözden geçirilmesi

Bu oturum, sıralama konusunda henüz anlatılmamış birkaç başlığı tamamlamak için yapılan bir takviye dersidir. Başta hoca son quizde sık yapılan hataları akademik açıdan özetler.

- **Brute force dizgi arama:** Desen bulununca durmak da, metnin sonuna kadar aramaya devam etmek de kabul edilebilir. Asıl hata, toplam karakter karşılaştırma sayısında eşleşmeyen karşılaştırmaların sayılmamasıdır. Her hizalamada ilk uyuşmazlığa kadar yapılan karşılaştırmalar, uyuşmayan karakter de dahil, sayıya girer.
- **Rabin-Karp:** Hash için bir asal sayı kullanılır (soruda 97 ve 101). Pencere birer birer kaydırılarak hash karşılaştırması yapılır; soruda toplam 7 hash karşılaştırması gerekiyordu. Hash değerleri mod 97 ya da mod 101 ile hesaplandığı için bu asal sayılardan büyük bir hash değeri çıkamaz; böyle değer bulunduysa kodda hata vardır.
- **Horspool ve Boyer-Moore:** Kayma miktarları algoritmanın kayma tabloları uygulanarak bulunur.
- **Merge sort:** Birleştirmeye giren alt dizi boyutları sorulmuştur (bkz. Örnek Sorular).
- **Quick sort (son eleman pivot):** İlk bölmeden sonra pivot öyle bir yere gelir ki solunda ondan küçükler, sağında ondan büyükler bulunur. Pivotun solunda ondan büyük değer olan cevap doğru bölme değildir.

Hoca bu soruların kaynak kitapların bölüm sonu sorularında bulunduğunu ve kitabın sitesinde kodlarının da olduğunu belirtir.

## 2. Space-time tradeoff

Bazı problemlerde zaman, bazılarında bellek (harici bellek kullanımı) daha önemlidir; birinden ödün vermek gerekebilir. Örneğin 10 terabaytlık bir veriyi, dizi boyunda ek alan isteyen bir yöntemle sıralamak 10 terabaytlık ek alan gerektirir. Böyle durumlarda zamandan feragat edip ek bellek kullanımını en aza indiren yöntemler seçilebilir. Bu derste ise tersini, yani biraz bellek harcayarak zamandan büyük kazanç sağlayan sayma tabanlı yöntemleri görürüz.

## 3. Comparison counting sort

### 3.1 Fikir

Counting sort çok basit ve eski bir yöntemdir. Tek fikri şudur: dizideki her eleman için "benden küçük kaç eleman var?" sorusunun cevabı sayılır. Benden küçük 10 eleman varsa sıralı dizide 10 numaralı indiste (sıfırdan sayınca) durmam gerektiği garanti edilir. Bu sayılar bir tabloya kaydedilirse, tablo her elemanın sıralı dizide hangi konumda durması gerektiğini gösterir. Sayılar harf de olabilir; yöntem değişmez.

### 3.2 Algoritma

Dikkat edilmesi gereken nokta, sayılan bir çiftin tekrar sayılmamasıdır. Bu yüzden dış döngü $i = 0..n-2$, iç döngü $j = i+1..n-1$ kurulur:

```text
for i <- 0 to n - 1 do Count[i] <- 0
for i <- 0 to n - 2 do
    for j <- i + 1 to n - 1 do
        if A[i] < A[j] then Count[j] <- Count[j] + 1
        else Count[i] <- Count[i] + 1
for i <- 0 to n - 1 do S[Count[i]] <- A[i]
return S
```
<!-- BELİRSİZ: Algoritma slaytının karesi yok; sözde kod altyazıdaki anlatımdan kuruldu. -->

Karşılaştırılan iki elemandan küçük olanı değil, büyük olanın sayacı artırılır; çünkü sayaç "benden küçük kaç eleman var" sorusunu tutar. Son satır isteğe bağlıdır: $Count$ dizisi, bir bağlı liste gibi, sıralı sırada hangi elemana erişileceğini zaten söyler. İstenirse $S$ sonuç dizisi oluşturulur. İki iç içe döngü olduğu için karmaşıklık kuadratiktir, yaklaşık $n^2/2$ karşılaştırma yapılır.

### 3.3 Örnek

Slayttaki dizi (ekrandan, 00:15:00): $A[0..5] = [62, 31, 84, 96, 19, 47]$. Dış döngü 0'dan 4'e gider; son eleman yalnız kendinden öncekilerle karşılaştırılmış olur.

| Durum | 62 | 31 | 84 | 96 | 19 | 47 |
|---|---|---|---|---|---|---|
| Başlangıç | 0 | 0 | 0 | 0 | 0 | 0 |
| $i=0$ sonrası | 3 | 0 | 1 | 1 | 0 | 0 |
| $i=1$ sonrası | | 1 | 2 | 2 | 0 | 1 |
| $i=2$ sonrası | | | 4 | 3 | 0 | 1 |
| $i=3$ sonrası | | | | 5 | 0 | 1 |
| $i=4$ sonrası | | | | | 0 | 2 |
| Son durum | 3 | 1 | 4 | 5 | 0 | 2 |

- $i=0$: 62, sağındaki 31, 19 ve 47'den büyüktür, sayacı 3 olur; 84 ve 96 ondan büyük olduğu için onların sayaçları 1 olur.
- 19'un sayacı hep 0 kalır, çünkü ondan küçük hiçbir sayı yoktur.
- 47'nin sayacı önce 31 ile karşılaştırmada 1 olur, $i=4$'te 19 ile karşılaştırınca 2'ye çıkar.

Son sayaçlara göre: 62 üçüncü göze, 31 birinci göze, 84 dördüncü göze, 96 beşinci göze, 19 sıfırıncı göze, 47 ikinci göze yazılır. Sonuç $S[0..5] = [19, 31, 47, 62, 84, 96]$ olur. Bu örnekte bütün sayılar birbirinden farklıdır. Dizide çok sayıda tekrar varsa sayma fikri daha hızlı bir yönteme dönüştürülebilir.

## 4. Distribution counting sort

### 4.1 Fikir

Değerler sınırlı bir aralıktaysa ve çok tekrar ediyorsa, her değerin frekansı bulunur. En küçük değer $l$'ye eşit elemanlar doğrudan $0..F[0]-1$ konumlarına yazılabilir; örneğin frekansı 17 ise ilk 17 göze yazılır. Bir sonraki değer, birikmiş frekans toplamının gösterdiği konumdan başlayarak yazılır. Birikimli (artımlı) frekans toplamları her değerin yerini kolayca verir.

### 4.2 Algoritma

Slayttaki algoritma (ekrandan, 00:20:00):

```text
ALGORITHM DistributionCountingSort(A[0..n-1], l, u)
// Sınırlı bir aralıktaki tamsayıları dağılım sayımıyla sıralar
// Girdi: l ile u arasında (l <= u) tamsayılardan oluşan A[0..n-1]
// Çıktı: A'nın azalmayan sırada sıralanmış hali S[0..n-1]
for j <- 0 to u - l do D[j] <- 0                      // frekansları sıfırla
for i <- 0 to n - 1 do D[A[i] - l] <- D[A[i] - l] + 1   // frekansları hesapla
for j <- 1 to u - l do D[j] <- D[j - 1] + D[j]        // dağılım için yeniden kullan
for i <- n - 1 downto 0 do
    j <- A[i] - l
    S[D[j] - 1] <- A[i]
    D[j] <- D[j] - 1
return S                                              // O(N+R)  (R: aralık)
```

Tek iş frekansları ve dağılımları bulmaktır; sonrası $n$ uzunluklu tek bir döngüyle sonuç dizisine kopyalamadır. Karmaşıklık $O(N+R)$'dir.

### 4.3 Örnek

Slayttaki dizi (ekrandan, 00:25:00): $[13, 11, 12, 13, 12, 12]$. Altı eleman, ama yalnız üç farklı değer vardır. Gerçekte yüzlerce 11 ve yüzlerce 12 olduğu düşünülürse yöntem daha da verimli olur.

| Değer | 11 | 12 | 13 |
|---|---|---|---|
| Frekans | 1 | 3 | 2 |
| Dağılım değeri | 1 | 4 | 6 |

Dağılım değerleri şunu söyler: çıktıdaki ilk konumda 11 olacak, dördüncü konuma kadar 12, altıncı konuma kadar 13. Dizi sondan başa işlenir:

| Adım | $D$ (önce) | Yazılan konum |
|---|---|---|
| $A[5] = 12$ | 1, 4, 6 | $S[3] = 12$ |
| $A[4] = 12$ | 1, 3, 6 | $S[2] = 12$ |
| $A[3] = 13$ | 1, 2, 6 | $S[5] = 13$ |
| $A[2] = 12$ | 1, 2, 5 | $S[1] = 12$ |
| $A[1] = 11$ | 1, 1, 5 | $S[0] = 11$ |
| $A[0] = 13$ | 0, 1, 5 | $S[4] = 13$ |

Sonuç $S = [11, 12, 12, 12, 13, 13]$ olur (python ile doğrulandı). Frekans dizisi ve dağılım dizisi gibi ek diziler kullanılır; ama quick sort ya da merge sort'ta aynı değerleri tekrar tekrar karşılaştırmak yerine doğrusal zamana yakın bir sıralama elde edilir. Bu, mekândan biraz kaybedip zamanda büyük kazanç sağlamanın örneğidir.

> **Hocanın vurgusu:** Bir algoritma tasarlarken "zamandan mı, mekândan mı feragat edelim?" diye düşünmek gerekir. Sadece saymak bile, biraz bellek harcayarak sıralamada çok büyük zaman kazancı sağlayabilir.

## 5. Radix sort ve LSD radix sort

### 5.1 Tarihçe ve fikir

Radix, basamak demektir; radix sort basamak basamak sıralamadır ve counting sort ile aynı temellere dayanır. Hesaplama tarihinde mekanik sıralamadan doğmuştur: IBM, delikli kartlardaki değerleri (örneğin sınav notlarını ya da öğrenci numaralarını) sıralamak için kartları sütun sütun işleyen makineler kullanmıştır. Bir basamak sıralandıktan sonra kartları toplayıp bir sonraki basamak için makineye yeniden besleyen bir insan çalışıyordu.

Sıralama soldan ya da sağdan başlayabilir. Her basamakta counting sort yapılırsa dizi o basamağa göre sıralanır; basamak basamak ilerlenince sonda tamamen sıralı çıktı oluşur. En anlamsız basamaktan (sağdan) başlamaya **LSD (Least Significant Digit) radix sort**, en anlamlı basamaktan (soldan) başlamaya **MSD (Most Significant Digit) radix sort** denir.

### 5.2 LSD algoritması

Slayttaki algoritma (ekrandan, 00:30:00):

```text
Algorithm LSDRadixSort(R)
// Girdi: σ boyutlu [0..σ) alfabesinde, m uzunluklu stringlerden oluşan (çoklu) küme R = {S1, ..., Sn}
// Çıktı: R, artan sözlük sırasında
for i <- m - 1 to 0 do
    CountingSort(R, i)
return R
// O(|R| + σ)
```

Her adımda yalnız $i$ numaralı karaktere göre counting sort yapılır. Karmaşıklık slaytta $O(|R|+\sigma)$ olarak verilir; hoca bunu "counting sort çarpı basamak sayısı" diye de ifade eder. Doğrusal karmaşıklığa yakındır, ama basamak sayısıyla orantılı arttığı için milyon karakterlik stringlerde zorlanır. Kelime, öğrenci numarası ya da kimlik numarası gibi kısa anahtarlar için çok uygundur.

> **Hocanın vurgusu:** LSD radix sort yapılıyorsa bütün girdilerin aynı uzunlukta olması garanti edilmelidir. Sayısal girdilerde sola sıfırlar, karakter girdilerde null (`\0`) karakter eklenir.

**Soru:** Sayıların boyutları farklıysa kısa olanın başına mı eklenir? **Cevap:** Evet, başına sıfır eklenerek (padding) sıralanır; basamak basamak sıralandığı için bütün anahtarların basamak sayısı aynı olmalıdır. MSD'de buna gerek kalmayacaktır.

### 5.3 Örnek: cat, him, hem, bet

Üç karakterli dört kelime: cat, him, hem, bet.

- Son karaktere göre (t, m, m, t): m'ler öne gelir; him girdide hem'den önce olduğu için önce kalır. Sonuç: him, hem, cat, bet.
- Ortadaki karaktere göre (i, e, a, e): a önce gelir. Sonuç: cat, hem, bet, him. Girdideki sıra eşitlerde korunur (hem bet'ten önce).
- İlk karaktere göre (c, h, b, h): sonuç bet, cat, hem, him.

En baskın basamak en son sıralandığı için bet en başa çıkar. hem ile him'in ilk harfleri aynıdır; onların sırası ikinci adımda belirlenmişti ve son adımda korunur. Daha anlamlı basamak öncekileri "ezer", ama ezerken önceki sıralamayı koruduğu için daha az anlamlı basamakların sıralı kalması garanti edilir. Bu, her adımdaki sıralamanın stable olmasıyla sağlanır.

### 5.4 Örnek: 12 kelime

Slayttaki örnek (ekrandan, 00:35:00): dab, add, cab, fad, fee, bad, dad, bee, fed, bed, ebb, ace.

| Girdi | 3. karaktere göre | 2. karaktere göre | 1. karaktere göre |
|---|---|---|---|
| dab | dab | dab | ace |
| add | cab | cab | add |
| cab | ebb | fad | bad |
| fad | add | bad | bed |
| fee | fad | dad | bee |
| bad | bad | ebb | cab |
| dad | dad | ace | dab |
| bee | fed | add | dad |
| fed | bed | fed | ebb |
| bed | fee | bed | fad |
| ebb | bee | fee | fed |
| ace | ace | bee | fee |

Üçüncü karakterde üç b, beş d, dört e vardır; distribution counting ile hızlıca sayılabilir. İkinci karakterde beş a, bir b, bir c, bir d ve dört e vardır. Slaytın kırmızı notu: "sort must be stable, arrows do not cross" (sıralama stable olmalı, oklar kesişmez). Örneğin bed ile bee: bed'in d'si e'den önce olduğu için üçüncü karakterde bed yukarıda kalmıştı; son adımda da bed yukarıda, bee aşağıda kalır. Kelimeler beş, altı, yedi karakterli olsaydı çok sayıda boş karşılaştırma ve boş sıralama yapılacaktı; bu LSD radix sort'un kötü yanıdır.

### 5.5 Uygulama alanı: sabit uzunluklu anahtarlar

Slayttaki soru (ekrandan, 00:40:00): sabit uzunluklu anahtarlardan oluşan (hesap no, kimlik no, GUID gibi) devasa bir ticari veritabanı tablosu "ORDER BY" ile hangi yöntemle sıralanmalıdır: insertion sort, merge sort, quick sort, heap sort ya da LSD string sort? Sabit uzunluk burada bir anahtar verir. 256 ASCII karakteri ya da 65536 Unicode karakteri kadar sayaçla, $W$ adımda sabit uzunluklu stringler sıralanabilir. Alfabe küçükse (örneğin yalnız büyük harf ve rakam) $\sigma$ çarpanı küçülür ve karmaşıklık $n\log n$'den de aşağıda, katsayı çarpı $N$ mertebesine iner. Kimlik numaraları 11 hanelidir; IBM kartları nasıl sıralıyorsa kimlik numaraları da böyle verimli sıralanabilir.

## 6. MSD radix sort

### 6.1 Fikir

Slayttaki tanım (ekrandan, 00:45:00): MSD radix sıralama string quicksort'a benzer, ancak stringleri üç parça yerine $\sigma$ parçaya böler ve her parçayı rekürsif olarak tekrar MSD ile sıralar. Quick sort ikiye, 3-way quick sort üçe bölerken MSD o adımda kaç farklı karakter varsa o kadar parçaya böler. Bu derinlik öncelikli (depth-first) bir işleyiştir.

### 6.2 Örnek: "al" ile başlayan kelimeler

Kelimeler: alphabet, alignment, allocate, algorithm, alternative, alias, alternate, all. İlk iki karakter (a, l) işlenmiştir; üçüncü karakterde p, i, l, g, t, i, t, l vardır. Farklı karakterler g, i, l, p, t olduğu için beş parça oluşur:

| Parça | Kelimeler |
|---|---|
| g | algorithm |
| i | alignment, alias |
| l | allocate, all |
| p | alphabet |
| t | alternative, alternate |

Her parça rekürsif olarak bir sonraki karaktere göre sıralanır:

- i parçası: dördüncü karakterler g ve a; alias yukarı, alignment aşağı gelir.
- l parçası: dördüncü karakterler o ve kelime sonu (null); null daha küçük sayıldığı için all yukarı, allocate aşağı gelir. Kısa kelime önce gelir.
- p parçasında tek kelime vardır, iş bitmiştir.
- t parçası: alternative ve alternate için e, r, n, a, t karakterleri eşittir ve tek tek karşılaştırılır; ilk fark i ile e'dedir. alternate yukarı, alternative aşağı gelir.

Sonuç: algorithm, alias, alignment, all, allocate, alphabet, alternate, alternative (python ile doğrulandı). Hoca t parçasında farkı bulana kadar boşu boşuna çok karakter karşılaştırıldığını vurgular.

### 6.3 Algoritmanın işleyişi

Algoritmada parçanın boyutu $\sigma$'dan küçükse MSD ile uğraşmadan quick sort yapılabilir. Hoca bu trade-off'u sonra tartışır. Değilse kalan küme o basamak için counting sort ile sıralanır, ardından her parça için radix sort tekrar çağrılır. Karmaşıklık $|R| + \sigma$ biçimindedir ve doğrusala yakındır.
<!-- BELİRSİZ: MSD algoritma slaytının karesi yok; işleyiş altyazıdan aktarıldı. -->

### 6.4 Örnek: sabit uzunluklu kelimeleri MSD ile sıralamak

Bölüm 5.4'teki 12 kelime bu kez MSD ile sıralanır:

- İlk karaktere göre a'lar (add, ace), b'ler (bad, bee, bed), c (cab), d'ler (dab, dad), e (ebb), f'ler (fad, fee, fed) parçaları oluşur.
- a parçası ikinci karaktere göre: c, d'den önce gelir; ace, add. Parçalar tek elemana indiği için üçüncü karakterlere bakılmaz.
- b parçası ikinci karaktere göre: a, e, e; bad öne gelir. e'ler eşit olduğu için bee ve bed üçüncü karaktere göre sıralanır: d yukarı, e aşağı; bed, bee.
- d parçası: a ve a eşit; üçüncü karakter b ve d; dab yukarıda kalır, yer değiştirmeye gerek olmaz.
- f parçası: a tek kalır (fad); e'ler üçüncü karaktere göre sıralanır: fed, fee.

Tekil kalan bir parçanın devamına bakmak gerekmez; böylece bazı karşılaştırmalardan kaçınılır. Kötü yanı ise alternate ve alternative örneğinde görüldüğü gibi, aynı karakterler uzun süre eşit gidiyorsa hepsine bakmak zorunda kalınmasıdır.

### 6.5 Örnek: "she sells seashells..."

Kitaptaki tekerleme örneği (ekrandan, 00:50:00): she, sells, seashells, by, the, sea, shore, the, shells, she, sells, are, surely, seashells.

- İlk karaktere göre: are, by, s ile başlayan on kelime, the, the. a ve b parçaları tek elemanlıdır, hemen yerine oturur. t parçasındaki iki the için t, h, e karakterleri eşittir ve birkaç karşılaştırmayla biter.
- s parçası ikinci karaktere göre e, h, u parçalarına ayrılır: sells, seashells, sea, sells, seashells (e); she, shore, shells, she (h); surely (u). u tek olduğu için s'lerin en sonunda kalacağı garanti edilir.
- e parçası üçüncü karaktere göre a ve l parçalarına ayrılır: seashells, sea, seashells (a) ve sells, sells (l). a parçasında dördüncü karakter null ve s'dir; sea (null) yukarı çıkar. İki seashells için s, h, e, l, l, s karakterleri tek tek eşit bulunur.
- Benzer biçimde h parçası (she, she, shells, shore) e ve o'ya göre ayrılır ve rekürsif olarak sıralanır.

Birinci karakterler, ikinci karakterlerin içinde üçüncüler, üçüncülerin içinde dördüncüler diye derine inilir, sonra fonksiyon çağrı yığınından geri dönülerek kalınan yerden devam edilir. Sonuç: are, by, sea, seashells, seashells, sells, sells, she, she, shells, shore, surely, the, the (python ile doğrulandı).

### 6.6 MSD'nin kötü ve iyi yanları

Kötü yanlar (ekrandan, 00:55:00):

- Küçük parçalarda oldukça yavaş çalışır, çünkü her çağrıda bütün sayaçlar sıfırlanır. Bu yüzden algoritmada küçük boyutlar için quick sort çağrılır; insertion sort da olabilir.
- Özyineleme yüzünden çok fazla küçük parça oluşur. Tüm harfler farklıysa 2 boyutlu $N/2$ ayrı parça oluşur ve rekürsiyon yükü zaman karmaşıklığını artırır.

Buna göre küçük bir alfabeden çok sayıda farklı kelime türetiliyorsa radix sort iyi çalışır. Birbirine çok yakın ya da aynı kelimelerden oluşan veride çok fazla rekürsiyon olur ve insertion sort gibi başka bir yöntem daha doğru olabilir.

İyi yanı, çoğu zaman bütün karakterlerin karşılaştırılmak zorunda olmamasıdır. Hoca 12 kelimelik örnekte $3 \times 8 = 24$ karakterden yalnız 19'unun karşılaştırıldığını (yaklaşık yüzde 80) söyler. Değişken uzunluklu bir sözlük örneğinde (badge, bedazzled gibi kısa ve uzun kelimeler) toplam 64 karakterden yalnız 19'una bakılmış, yani karakterlerin yaklaşık yüzde 30'u karşılaştırılmıştır.
<!-- BELİRSİZ: 24 ve 64 karakterlik sayım örneklerinin slaytları karelerde yok; sayılar ve kelimeler altyazıdan alındı, kelimeler Whisper'da bozuk. -->

> **Hocanın vurgusu:** Değişken uzunluklu girdiler varsa ve girdiler birbirine çok yakın ya da aynı değilse MSD mantıklıdır. Sabit uzunluklu değerler ve küçük alfabe varsa LSD daha mantıklıdır. İkisi de yoksa quick sort gibi bir yöntem seçilir; karar space-time tradeoff'a göre verilir.

## 7. Sıralama algoritmalarının değerlendirilmesi ve karşılaştırılması

### 7.1 Sıralama problemi

Sıralamada küçüklük-büyüklük açısından anlamlı bir çıktı oluşturulur: $a_1' \le a_2' \le \dots \le a_n'$ koşulu sağlanınca dizi sıralanmış olur. Bu karşılaştırma ölçütleri yalnız sıralama için değil, arama gibi başka algoritmalar için de kullanılabilir. Hoca quick sort'un 20. yüzyılın en iyi 10 algoritmasından biri seçildiğini ekler.

### 7.2 Değerlendirme ölçütleri

Slayttaki ölçütler (ekrandan, 01:05:00):

- **Performans:** çalışma zamanı; karşılaştırma ve değiştirme sayısı (değiştirme yoksa dizi erişim sayısı). Big-O ile ifade edilen taraf budur.
- **Ekstra bellek:**
  - Yerinde sıralama (in-place): küçük bir fonksiyon çağrı yığıtı ya da sabit sayıda değişken olabilir. Benzetme: raftaki kitapları rafta sıralamak. Her adımda bir kitabı elinize alıp boşluk yaratırsınız ya da kucağınızda iki üç kitap tutarsınız, başka alan kullanmazsınız. Rastgele erişimin olmadığı ya da bellek içinde çalışılması gereken durumlarda uygundur.
  - Harici bellek alanına sıralama (out-of-place): raftaki kitapları yere döküp sıralamak. 2 metre 80 santimlik raf için en az o kadar ek alan gerekir, ama hız artabilir. Merge sort tarzı bir yaklaşımdır.
- **Tekrar eden değerler:**
  - İstikrarlı (stable): girdide tekrar eden değerler çıktıda aynı sırayla yer alır (1. tekrar ilk, 2. tekrar ikinci, ...). Örneğin ilk 84 kırmızı, ikinci 84 mor ise çıktıda kırmızı 84'ün önce kalması garanti edilir.
  - İstikrarsız (unstable): tekrarların yeri garanti edilmez.

> **Hocanın vurgusu:** Stabilite önemliyse quick sort kullanılamaz. Partitioning yüzünden değerler sağa sola savrulur ve tekrar eden değerlerin girdideki sırası çıktıda korunmaz.

### 7.3 Çözüm yaklaşımlarına göre sıralama algoritmaları

- **Brute force:** selection sort, bubble sort, shell sort.
- **Decrease and conquer:** insertion sort. Problem uzayı adım adım küçültülür, örneğin elinizdeki kartları sıralar gibi. Bazı kaynaklar bunu brute force'tan ayırmaz.
- **Transform and conquer:** heap sort. Problem başka bir yapıya dönüştürülüp orada çözülür. Heap her zaman max elemanı verir; max elemanı sürekli çekmek büyükten küçüğe, min-heap ile küçükten büyüğe sıralar. Fourier dönüşümüyle frekans uzayına geçip orada çözmeye benzetilir.
- **Divide and conquer:** merge sort ve quick sort. Büyük problem aynı türden alt problemlere bölünür, çözülür ve birleştirilir. Biri yere (ortadan), diğeri değere (pivota) göre böler.

### 7.4 Merge sort ve quick sort

Slayttaki özet (ekrandan, 01:10:00):

- Quick sort tipik olarak tüm değişken türleri için çalışan popüler bir algoritmadır. Genel olarak $O(N\lg N)$, en kötü durumda $O(N^2)$ olabilir. İç döngü çok kısa olduğu için teoride ve pratikte hızlı çalışır. Pivot rastgele seçilirse en kötü durum çok olası değildir; hep ilk eleman seçilirse $N^2$'ye gidebilir.
- Quick sort merge sort'un tümleyenidir. Merge sort'ta dizi ortadan ikiye bölünür ve iki rekürsif çağrı tüm dizide çalışmadan **önce** yapılır. Quick sort'ta dizi, iki alt dizi sıralandığında tüm dizi sıralı olacak şekilde yeniden düzenlenir; iki rekürsif çağrı tüm dizide çalıştıktan **sonra** yapılır ve bölme yeri dizinin içeriğine göre değişir.
- Merge sort $N\lg N$'de sıralar, ama $N$'lik ek alana (kopya dizi) ihtiyaç duyar; in-place merge'de de dizi ihtiyacı sürer.
- Quick sort rekürsif çağrı yığını için $c\lg N$'lik ek alana ihtiyaç duyar. Bu merge sort'a göre avantajdır, ama stabilite kaybolur.

### 7.5 Karşılaştırma tablosu

Slayttaki tablo (ekrandan, 01:15:00):

| Algoritma | Ort. karmaşıklık | İstikrarlı? | Yerinde sıralama? | Ekstra alan |
|---|---|---|---|---|
| Selection | $O(n^2)$ | Hayır | Evet | 1 |
| Insertion | $O(n^2)$ ($n^2/2$) | Evet | Evet | 1 |
| Shell | $O(n^2)$ ($n^{3/2}$) | Hayır | Evet | 1 |
| Merge | $O(n\lg_2 n)$ | Evet | Hayır | $N$ |
| Quick | $O(n\lg_2 n)$ ($1.39\,n\lg n$) | Hayır | Evet | $C\lg N$ |
| Radix LSD | $O(n)$ ($2nw$) | Evet | Hayır | $N+R$ |
| Radix MSD | $O(n)$ ($2nw$) | Evet | Hayır | $N+DR$ ($D$: fonksiyon stack derinliği) |
| Heap | $O(n\lg_2 n)$ ($2n\lg n$) | Hayır | Evet | 1 |

Parantez içindeki değerler gerçekçi maliyetlerdir. Selection her zaman $n^2$, insertion $n^2/2$, shell gerçekte $n^{3/2}$ mertebesindedir. Rastgele pivotlu quick sort $1.39\,n\lg n$'yi sağlar; ispatı kaynak kitaplardadır. Radix sort'ta katsayı yazılmadığı için $O(n)$ görünür. Gerçekte $2nw$'dir ve $w$ büyüdükçe $n^2$'ye kadar gidebilir; $w$, $n$'den büyükse yöntem kötüleşir. Heap sort da aslında $2n\lg n$'de çalışır.

- **Ders sonrası not:** Hoca heap sort için "heap yapısından dolayı stable" dedi (01:13:49 civarı); slayttaki tabloda doğrusu "Hayır" yazar, heap sort stable değildir. Hoca büyük olasılıkla "stable değil" demek istedi.

### 7.6 Sonuç: doğru yöntemi seçmek

Her yönden süper olan bir algoritma yoktur. Insertion sort $n^2$ mertebesinde olsa da hem istikrarlıdır, hem yerinde sıralar, hem ek alana ihtiyaç duymaz. Bu yüzden quick sort'ta alt dizi küçülünce (genellikle 7'nin altına düşünce) insertion sort'a geçilmesi önerilir. Verinin doğasına göre belli bir yere kadar bir yöntem kullanılıp partitionlar başka bir yöntemle devam ettirilebilir. Sabit uzunluk ve belli bir alfabe biliniyorsa LSD radix sort, sözlük girdileri gibi değişken uzunluklu verilerde MSD radix sort daha mantıklıdır. Başka algoritmalar karşılaştırılırken de zaman ve alan karmaşıklığının yanında probleme özgü ek ölçütler (ör. stabilite) dikkate alınır.

## 8. Örnek Sorular

**Soru 1 (derste sözlü, 00:04:04):** 15 elemanlı bir dizi merge sort ile sıralanırken birleştirmeye giren alt dizi boyutları, birleştirme sırasıyla nedir? Top-down ve bottom-up için ayrı ayrı yazınız.

> **Çözüm (derste sözlü verildi, python ile doğrulandı):** Top-down'da dizi ortadan ve ortadan bir eksik olacak şekilde bölünür (8 ve 7). Sol yarı 2, 2, 4, 2, 2, 4, 8 diye birleşir. Sağ yarı 2, 2, 4, 2, 3, 7 diye birleşir; bir tarafta 4, diğer tarafta 3 olduğu için 7 oluşur. Son olarak 8 ve 7 birleşerek 15 olur. Tam sıra: 2, 2, 4, 2, 2, 4, 8, 2, 2, 4, 2, 3, 7, 15. Bottom-up'ta önce boyut 1'li ikili birleştirmeler yapılır: yedi kez 2 (bir eleman artar). Sonra 4, 4, 4, 3; sonra 8, 7; en son 15. Tam sıra: 2, 2, 2, 2, 2, 2, 2, 4, 4, 4, 3, 8, 7, 15.

**Soru 2 (derste sözlü, 00:05:14):** Son eleman pivot seçilen quick sort'ta ilk bölme (partition) sonunda dizi hangi hali alır?

> **Cevap (derste verilen ölçüt):** Dizinin son değeri 1 olduğu için, ilk iterasyon sonunda 1 öyle bir yere gelir ki solunda ondan küçükler, sağında büyükler bulunur. Kod üzerinde partition sonrasına bir yazdırma satırı eklenerek bu hal görülebilir.
<!-- BELİRSİZ: Quiz dizisinin tamamı derste okunmadı ve ekranda görünmedi; yalnız son değerin 1 olduğu söylendi. -->

**Soru 3 (derste sözlü, 00:02:09):** Rabin-Karp ile, hash için 97 ve 101 asal sayıları kullanılarak bir desen aranıyor. Kaç hash karşılaştırması yapılır?

> **Cevap (derste verilen):** Desen birer birer kaydırılarak karşılaştırıldığından toplam 7 hash karşılaştırması yapılır. Hash değerleri mod 97 ya da mod 101 ile hesaplandığından bu sayılardan büyük olamaz.
<!-- BELİRSİZ: Sorudaki metin ve desen derste okunmadı; yalnız sonuç söylendi. -->

## Dersin Toparlaması

Bu derste önce counting sort'un tek fikri öğrenildi: bir elemandan küçük kaç eleman olduğunu bilmek, o elemanın sıralı dizideki yerini garanti eder. Comparison counting bunu kuadratik zamanda yapar. Distribution counting ise sınırlı aralıkta ve çok tekrarlı değerlerde frekans ve birikimli dağılım dizileriyle doğrusala yakın zamanda sıralar. Bu fikir basamak basamak uygulanınca, sağdan sola LSD ya da soldan sağa rekürsif MSD radix sort elde edilir. LSD sabit uzunluklu anahtarlar için, MSD değişken uzunluklu ve birbirinden farklı anahtarlar için uygundur.

Son olarak sıralama algoritmaları çalışma zamanı, ekstra bellek (in-place / out-of-place) ve kararlılık (stable / unstable) ölçütleriyle karşılaştırıldı. Her bakımdan en iyi olan tek bir algoritma olmadığı, doğru veri ve doğru problem için doğru yöntemin space-time tradeoff gözetilerek seçilmesi gerektiği vurgulandı. Sonraki derste minimum spanning tree konusuna geçilecek: önce genel (generic) yöntem, ardından Kruskal algoritması; Prim ve Dijkstra'nın en kısa yol algoritması son haftaya kalacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
