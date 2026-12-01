# Ders 23 Genişletilmiş Notu: Ödev Çözümü: Arama Grafı, Graf Birleştirme ve Benzer Arama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ödev Probleminin Tanımı
- 2. Graf ve Düğüm Yapısı
- 3. Grafa Düğüm Ekleme
- 4. Grafları Birleştirme
- 5. Grafta Arama ve Benzer Aramaları Gösterme
- Örnek Sorular
- Dersin Toparlaması

## 1. Ödev Probleminin Tanımı

Bu oturum bir laboratuvar saatidir. Asistan, üçüncü ödevin ne istediğini kısaca tekrar etti ve çözüm için izlenebilecek yöntemi slaytlar üzerinden anlattı.

Ödevde iki graf verilir. Her düğümde bir metin (string) bulunur ve bu metin bir arama ifadesini temsil eder. Bir düğüme bağlı düğümler, o aramayla ilişkili diğer aramalardır. Asistan grafın **yönsüz (undirected)** olduğuna özellikle dikkat çekti: "Türkiye tarihi" düğümü "Türkiye coğrafyası" düğümüne bağlıysa, "Türkiye coğrafyası" da "Türkiye tarihi"ne bağlıdır.

Ödevin ana işi iki grafı birleştirmektir. Birleştirme, metni ortak olan düğümler üzerinden yapılır. Örneğin "Türkiye coğrafyası" iki grafta da varsa, bu düğüm iki grafın komşularına birlikte bağlanır ve tek bir graf elde edilir.

Amaç, bir arama motorunda arama yapıldığında sayfanın en altında çıkan "benzer aramalar" listesine benzer bir yapı kurmaktır. Ödevin bir ayrıntısı daha vardır: bir aramanın üçten fazla benzer araması varsa hepsi değil, en çok arananlar öncelikli gösterilmelidir. Yani "şunu arayanlar en çok bunu aradıysa" o arama önce gelir. Asistanın slayt örneğinde hiçbir düğümün üçten fazla komşusu olmadığından bu durum örnekte ortaya çıkmadı.

## 2. Graf ve Düğüm Yapısı

Graf düğümlerden oluştuğu için önce düğüm yapısına bakıldı. Slayttaki tanımlar şöyledir (ekrandan, 00:20:00):

```c
typedef struct Graph {
int numOfVertex;
Node **adjList;
} Graph;

typedef struct Node {
char searchValue[50];
int searchCount;
struct Node *next;
} Node;
```

- `searchValue`: düğümün arama metni.
- `searchCount`: bu metnin kaç kez arandığı. Ödevde bir de arama işlemi vardır; bir düğüm üzerinde arama yapıldığında o düğümün `searchCount` değeri artırılır.
- `next`: yapı bir bağlı liste olduğundan sonraki düğümün adresi.
- `numOfVertex`: graftaki düğüm sayısı.
- `adjList`: her düğümün bağlı olduğu düğümleri tutan listeler (komşuluk listesi).

Slayttaki örnek grafta A kökte, B, C ve D A'ya bağlıdır. Komşuluk tablosu şöyledir (ekrandan, 00:20:00):

| Düğüm | Komşular |
|---|---|
| A | B, C, D |
| B | A |
| C | A |
| D | A |

Bu tablo bellekte bağlı listelerle tutulur. Her düğüm kendi bağlı listesinin başındaki (head) ilk elemandır ve "peşinden diğer düğümleri sürükler". A ilk eklenen düğüm olduğu için `adjList[0]`'ın başı A'dır; ardından sırayla eklenen komşular gelir (ekrandan, 00:25:00):

```text
A -> B -> C -> D     A: adjList[0] bağlı listesinin başı
B -> A               B: adjList[1] bağlı listesinin başı
C -> A               C: adjList[2] bağlı listesinin başı
```

## 3. Grafa Düğüm Ekleme

Graf oluşturmak için önce bir düğüm oluşturulur; bu düğümün listesi başta boştur. Sonra yeni bir düğüm getirilip daha önce grafa konmuş bir düğüme bağlanmak istendiğinde, grafın yönsüz olması nedeniyle **iki düğümün de birbirinin listesine yazılması** gerekir.

Asistan, grafın daha önce yaratılmış olduğunu varsayarak ekleme adımlarını şöyle anlattı:

- Yeni bir düğüm (`newNode`) oluşturulur ve değeri atanır.
- Yeni düğümün listesi için bellekte yer ayrılır (allocate).
- Grafta her düğümün en az bir düğüme bağlı olduğu varsayılır. Yeni düğümün bağlanacağı bir "ilişkili düğüm" (related node) vardır.
- İlişkili düğüm, değerlerine (yani metinlerine) bakılarak grafta bulunur.
- İlişkili düğümün listesine yeni düğüm, yeni düğümün listesine de ilişkili düğüm eklenir.
- Graftaki düğüm sayısı (`numOfVertex`) bir artırılır.

<!-- BELİRSİZ: Bu adımların gösterildiği slaytın karesi yok; adımlar altyazıdaki anlatımdan kuruldu. Asistan slaytta "count" yazdığını, "number of vertex" demenin daha doğru olacağını söyledi. -->

Örnek olarak önce A ile B bağlanırsa A'nın listesine B, B'nin listesine A yazılır. Ardından C eklenip A'ya bağlanırsa A'nın listesinde hem B hem C bulunur, C'nin listesinde ise yalnızca A olur. Aynı şekilde devam edilerek graf oluşturulur.

## 4. Grafları Birleştirme

### 4.1 Yeni graf açmaya gerek yok

Asistan, ödevin en önemli kısmının grafları birleştirmek olduğunu söyledi. Birçok öğrenci yeni bir graf oluşturup Graf 1 ve Graf 2'yi kurallara göre bu yeni grafa aktarmıştı. Asistana göre buna gerek yoktu: iki graf, birinin içinde toplanabilir. Bu çözümde ikinci grafın düğümleri birinci grafa taşınır.

### 4.2 Örnek graflar

Birleştirilecek iki graf şunlardır (ekrandan, 00:25:00):

| Graf 1 | Komşular |
|---|---|
| A | B, C, D |
| B | A |
| C | A |
| D | A |

| Graf 2 | Komşular |
|---|---|
| F | B, C, K |
| B | F |
| C | F |
| K | F |

Graf 1'de A; B, C ve D'ye bağlıdır. Graf 2'de F; K, C ve B'ye bağlıdır. İki grafın ortak düğümleri B ve C'dir.

### 4.3 Sözde kod

Slayttaki birleştirme sözde kodu şöyledir (ekrandan, 00:30:00):

```text
Merge(graph1,graph2):
i <- 0
j <- 0
while i<graph1.numOfVertex
    n1 <- graph1.adjList(i)
    while j<graph1.numOfVertex
        n2 <- graph1.adjList(j)
        if n2 has the same value with n1:
          while graph2.adjList(n2) is not NULL and element is not in graph1.adjList(n1)
            addToGraph(element.searchValue,graph1.count,n1)   //graph1.numOfVertex++
          delete n2 from graph2      // graph1.numOfVertex--
        j <- j+1
    i <- i+1
Return graph1
```

Burada `n1`, Graf 1'deki $i$'inci düğüm, `n2` Graf 2'deki $j$'inci düğümdür. Asistan anlatırken slayttaki şu hataları düzeltti:

- `j` sıfırlaması yanlış yerdedir. `n1` alındıktan sonra, iç döngüye girmeden önce `j <- 0` yapılmalıdır; aksi hâlde iç döngü yalnızca dış döngünün ilk turunda çalışır.
- `addToGraph` çağrısındaki `graph1.count` aslında `graph1.numOfVertex` olmalıdır.
- Silme satırındaki yorum Graf 1 değil Graf 2 için olmalıdır: `n2` Graf 2'den silindiğinde `graph2.numOfVertex` bir azalır.

> **Ders sonrası not:** Slaytta iç döngü `j<graph1.numOfVertex` ve `n2 <- graph1.adjList(j)` biçiminde yazılmıştır. Anlatıma göre `n2` ikinci graftaki düğüm olduğundan, büyük olasılıkla bu iki satırda da `graph2` kastedilmiştir (`j<graph2.numOfVertex`, `n2 <- graph2.adjList(j)`).

### 4.4 Algoritmanın çalışması

Önce aynı metne sahip düğüm çifti aranır. Graf 1'den $i$'inci düğüm alınır ve Graf 2'nin bütün düğümleriyle karşılaştırılır: aynı mı, değil mi. Eşleşme yoksa $i$ bir artırılıp sonraki düğüme geçilir. Örnekte A için eşleşme bulunmaz; $i$ artırılıp B'ye gelindiğinde Graf 2'de de B bulunur.

Eşleşme bulunduğunda Graf 2'deki B'nin listesi Graf 1'deki B'ye eklenir. Graf 1'de B'nin listesinde yalnızca A vardı; artık F de olacaktır. Bunun için:

- İki düğüm eşitse ve Graf 2'deki listede eleman varsa (NULL değilse), o eleman Graf 1'de aranır.
- Eleman Graf 1'de **yoksa** yeni bir düğüm oluşturulup grafa eklenir. Değeri elemanın `searchValue`'su olur; `addToGraph` ile `n1`'e bağlanır. `addToGraph` içinde `numOfVertex` kendiliğinden bir artar, yani graf bir düğüm büyür.
- Eleman Graf 1'de **zaten varsa** (örneğin F, B'ye değil de C'ye bağlı olsaydı ve C zaten bulunsaydı) yeni düğüm oluşturulmaz, iki düğüm yalnızca birbirine bağlanır. Bu kontrol tekrarlı (duplicate) düğümü önlemek içindir.
- Sonra `n2` Graf 2'den silinir ve Graf 2'nin düğüm sayısı bir azalır. Asistan grafdan eleman silme fonksiyonunu ayrıca yazmadığını, ama nasıl yazılacağının tahmin edilebileceğini söyledi.

Örnek adım adım şöyle ilerler (ara adımlar asistanın anlatımından):

- **B:** Graf 1'de B bulundu, Graf 2'de de B var. Graf 2'deki B'nin komşusu F, Graf 1'de yok. F oluşturulur, B ile bağlanır (B'nin listesine F, F'nin listesine B). Graf 1'in düğüm sayısı 4'ten 5'e çıkar. B Graf 2'den silinir; Graf 2'de üç düğüm kalır.
- **C:** Graf 1'de C bulundu, Graf 2'de de C var. Komşusu F'dir; F artık Graf 1'de olduğundan yeni düğüm açılmaz. Yalnızca C'nin listesine F, F'nin listesine C yazılır. C Graf 2'den silinir.
- **F:** F artık Graf 1'in düğümlerinden biridir ve Graf 2'de de vardır. Graf 2'deki F'nin komşusu K Graf 1'de yoktur. K oluşturulur, F ile bağlanır (K'nin listesine F, F'nin listesine K). F Graf 2'den silinir.
- **K:** K iki grafta da bulunur. Asistanın anlatımına göre bu noktada K'nin Graf 2'deki listesi NULL'dır (tek komşusu F zaten işlenmiştir); iç `while` döngüsünün koşulu sağlanmadığından bir şey yapılmaz.

Sonunda Graf 2'de hiç düğüm kalmaz, bütün düğümler Graf 1'e geçmiş olur. Birleşik graf şöyledir (ekrandan, 00:35:00):

| Düğüm | Komşular |
|---|---|
| A | B, C, D |
| B | A, F |
| C | A, F |
| D | A |
| K | F |
| F | B, C, K |

Bu sonuç, birleştirme adımları python ile izlenerek doğrulandı; tablodaki komşuluklar ve Graf 2'nin boş kalması aynı çıktı.

## 5. Grafta Arama ve Benzer Aramaları Gösterme

Graflar birleştirildikten sonra elde tek bir graf (Graf 1) kalır. Arama işlemi bu graf üzerinde yapılır:

- Grafın bütün düğümleri gezilir. Her düğüm için `n`'nin `searchValue`'sunun aranan metinle aynı olup olmadığına bakılır.
- Aynıysa iki durum vardır:
  - `n`'nin listesinde üçten fazla eleman varsa liste sıralanır (en çok arananlar önce) ve ilk üç eleman yazdırılır.
  - Üçten fazla eleman yoksa sıralamaya gerek yoktur, liste doğrudan yazdırılır. Slayttaki örnek grafta durum budur.
- `n`'nin metni arandığı için `n`'nin `searchCount` değeri bir artırılır.
- Fonksiyonu çağıran yere (örneğin `main`'e) sonuç bilgisi döndürülür.
- Döngüde hiç eşleşme bulunmadıysa grafta böyle bir arama yoktur; kullanıcıya "bulunamadı" anlamında, istenen biçimde bir bilgi döndürülür.

> **Ek bilgi (derste anlatılmadı):** Yalnız ilk üç komşu gerektiğinden listenin tamamını sıralamak yerine üç en büyük değeri tek geçişte seçmek de mümkündür; bu, $k$ komşulu bir düğüm için $O(k)$ zaman alır. Tam sıralama ise karşılaştırmalı bir algoritmayla $O(k \log k)$ sürer.

Oturum sonunda bir öğrenci, ödevin mantığının zor olmadığını, C ile gerçeklemenin zorlayıcı olduğunu söyledi. Asistan da graf mantığı ve struct yapısı bilindiğinde gerçeklemenin örneklere bakılarak yapılabileceğini, asıl zorlayıcı kısmın birleştirme algoritmasını kurmak olduğunu belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Graf 1'de A; B, C ve D'ye bağlıdır (A: B,C,D; B: A; C: A; D: A). Graf 2'de F; B, C ve K'ye bağlıdır (F: B,C,K; B: F; C: F; K: F). Graflar yönsüzdür. İki grafı ortak metinli düğümler üzerinden, Graf 2'yi Graf 1'in içine taşıyarak birleştirin ve son komşuluk tablosunu yazın.

> **Çözüm (derste verildi):** Graf 1 sırayla gezilir. B'de eşleşme bulunur; Graf 2'deki komşusu F Graf 1'de olmadığından F oluşturulup B'ye bağlanır, B Graf 2'den silinir. C'de eşleşme bulunur; F zaten var, yalnızca C-F kenarı eklenir. F'de Graf 2'deki komşu K yoktur; K oluşturulup F'ye bağlanır. K'de yapılacak bir şey kalmaz. Sonuç (ekrandan, 00:35:00): A: B,C,D; B: A,F; C: A,F; D: A; K: F; F: B,C,K. Graf 2 boş kalır.

## Dersin Toparlaması

Bu laboratuvar oturumunda üçüncü ödevin çözüm yolu ele alındı. Arama ifadelerini düğüm, ilişkili aramaları kenar olarak tutan yönsüz bir graf, komşuluk listesiyle (`Graph`: `numOfVertex`, `adjList`; `Node`: `searchValue`, `searchCount`, `next`) gösterildi. Düğüm eklerken iki düğümün de birbirinin listesine yazılması gerektiği vurgulandı.

İki grafı birleştirmek için ayrı bir graf açmadan ortak düğümler bulundu, ikinci graftaki komşular birinci grafa bağlandı, eksik düğümler oluşturuldu ve işlenen düğümler ikinci graftan silindi. Son olarak birleşik grafta arama yapılırken bulunan düğümün komşularının, üçten fazlaysa arama sayısına göre sıralanıp ilk üçünün gösterildiği ve arama sayacının artırıldığı anlatıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
