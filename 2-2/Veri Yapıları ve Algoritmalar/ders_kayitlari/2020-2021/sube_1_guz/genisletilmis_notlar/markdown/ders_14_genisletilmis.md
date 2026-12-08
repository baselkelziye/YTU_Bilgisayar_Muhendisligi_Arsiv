# Ders 14 Genişletilmiş Notu: Prim'in MST Algoritması ve Dijkstra En Kısa Yol Algoritması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Komşuluk listesi üzerine kısa bir hatırlatma
- 2. Kruskal algoritmasının tekrarı
- 3. Prim'in MST algoritması
- 4. Prim örneği
- 5. Prim'in karmaşıklığı ve greedy yapısı
- 6. Tek kaynaklı en kısa yol problemi
- 7. Dijkstra algoritmasının fikri
- 8. Dijkstra'nın sözde kodu ve RELAX işlemi
- 9. Dijkstra'nın karmaşıklığı
- 10. Yönlü graf örneği (A kaynağı)
- 11. Ders kitabındaki yönlü graf örneği (s kaynağı)
- 12. Yönsüz graf örneği (a'dan z'ye)
- 13. Ağırlıksız graflar ve komşuluk listesiyle ilgili sorular
- Örnek Sorular
- Dersin Toparlaması

## 1. Komşuluk listesi üzerine kısa bir hatırlatma

Ders, bir öğrencinin bir takip (follower) verisinden graf kurma sorusuyla açılır. Her kişi bir düğümdür; bir kişi başka birini takip ediyorsa ondan takip ettiği kişiye yönlü bir kenar vardır. Hoca bunu daha önce anlatılan komşuluk listesiyle gösterir: her düğümün dizide bir gözü vardır ve o gözden, düğümün gidebildiği (takip ettiği) düğümler bağlı liste olarak sıralanır. Ekranda örnek olarak genel adlarla şöyle bir liste yazılmıştır (ekrandan, 00:10:00):

```text
[0] Ali   --> Ayşe --> Veli
[1] Veli  --> Ayşe
[2] Fatma --> Veli --> Ayşe --> Ali
...
```

Dosyadaki satırlar karışık sırada gelebilir. Okunan her satırda kaynak kişinin düğümü daha önce açılmış mı diye bakılır; yoksa yeni düğüm açılır, varsa o düğüm bulunur ve takip edilen kişi onun listesine eklenir. Hoca, veriyi önce bellekte sıralayıp sonra listeyi kurmanın da bir yöntem olduğunu, ama sıralamanın da en iyi ihtimalle $O(n \log n)$ bir maliyeti olduğunu hatırlatır; beklenen yol, dosyayı satır satır okuyarak listeyi doğrudan oluşturmaktır.

Bir düğümün "bağlantı sayısı" için üç ölçü konuşulur: düğüme giren ve çıkan toplam kenar sayısı, yalnız çıkan kenarlar (en çok kişiyi takip edenler) ve yalnız giren kenarlar (en çok takip edilenler).

> **Ek bilgi (derste anlatılmadı):** Yönlü grafta bir düğüme giren kenar sayısına giriş derecesi (in-degree), çıkan kenar sayısına çıkış derecesi (out-degree) denir. Toplam derece bu ikisinin toplamıdır.

## 2. Kruskal algoritmasının tekrarı

Bir önceki derste minimum yayılan ağaç (minimum spanning tree, MST) problemi, genel bir MST algoritmasının nasıl olacağı ve Kruskal'ın algoritması görülmüştü. Hoca sözde kodu tekrar gösterir (ekrandan, 00:05:00):

```text
KRUSKAL(V, E, w)
A <- {}
for each vertex v in V
    do MAKE-SET(v)
sort E into nondecreasing order by weight w
for each (u, v) taken from the sorted list
    do if FIND-SET(u) = FIND-SET(v)
        then A <- A U {(u, v)}
             UNION(u, v)
return A
```

> **Ders sonrası not:** Slayttaki koşul "FIND-SET(u) = FIND-SET(v)" diye yazılmıştır. Kenarın eklenmesi için iki ucun farklı kümelerde olması gerekir; doğrusu "FIND-SET(u) $\neq$ FIND-SET(v)"dir. Hocanın anlatımı da "kapalı çevrim oluşturmuyorsa al" biçimindedir.

Ders kitabındaki (Cormen) 9 düğümlü örnek grafın kenarları şunlardır (ekrandan, 00:15:00): a-b 4, a-h 8, b-c 8, b-h 11, c-d 7, c-f 4, c-i 2, d-e 9, d-f 14, e-f 10, f-g 2, g-h 1, g-i 6, h-i 7.

Kenarlar ağırlık sırasıyla şöyle işlenir:

- 1 (h-g) alınır: h ve g'den oluşan iki düğümlü bir ağaç oluşur.
- 2 (c-i) alınır: ikinci bir ağaç oluşur. Elde iki ağaçlı bir orman vardır; hoca "iki ağaçtan orman olur mu demeyin, algoritmalarda oluyor" der.
- 2 (g-f) alınır: h-g ağacı büyür.
- 4 (a-b) alınır: şimdi üç ağaç vardır.
- 4 (c-f) alınır: i-c ve h-g-f ağaçları birleşir, ormanda iki ağaç kalır.
- 6 (i-g) atılır: kapalı çevrim oluşturur, güvenli kenar değildir.
- 7 (c-d) alınır; diğer 7 (h-i) çevrim oluşturduğu için atılır.
- 8 ağırlıklı kenarlardan biri (a-h ya da b-c) alınır, diğeri çevrim oluşturduğu için atılır. Artık ormandaki ağaçlar tek bir ağaca birleşmiştir.
- Bütün düğümlerin kapsandığı kesin bilinmediği için kalan kenarlar da işlenir: 9 (d-e) alınır; 10, 11 ve 14 çevrim oluşturduğu için atılır.

Sonuçta bütün düğümleri en düşük maliyetle örten ağaç bulunur. Kruskal'ın karmaşıklığı $O(E \log V)$ mertebesindedir.

## 3. Prim'in MST algoritması

### 3.1 Kruskal'dan farkı

Prim'in algoritması da Kruskal gibi greedy (açgözlü) bir yöntemdir: her adımda o an için olabilecek en iyi hareket yapılır. Fark, ilerleme biçimindedir. Kruskal kenarlar üzerinden gider; farklı yerlerde küçük ağaçlar oluşturur, yani bir ormanla başlar ve bu ağaçlar zamanla kenarlarla birleşerek tek bir MST'ye yakınsar. Prim ise bir düğüm seçer ve bu düğümden başlayarak her adımda bir kenar ekler. Böylece herhangi bir anda daima tek bir ağaç vardır; hiçbir zaman ayrı parçalar, yani bir orman oluşmaz. Slayttaki ifadeyle "$A$ her zaman bir ağaçtır" (ekrandan, 00:25:00).

Kruskal en hafif kenardan başladığı için bir başlangıç düğümüne ihtiyaç duymaz. Prim ilk adımda kenar maliyetine bakmadığı için keyfi bir düğüm seçmek zorundadır. Bu düğüme $r$ denir ("root", yani ağacın kökü). Hangi düğümden başlanacağının önemi yoktur.

### 3.2 Kesim ve hafif kenar

Her adımda grafın düğümleri iki kümeye ayrılır:

- $V_A$: o ana kadar ağaca dahil olmuş düğümler.
- $V - V_A$: ağaca henüz dahil olmamış düğümler.

Bu iki parça arasında birden fazla kenar olabilir. Prim her adımda bu kesimden (cut) geçen en hafif kenarı (light edge) bulur ve ağaca ekler. Slayttaki şekilde çizginin içinde kalan altı düğüm ağaca ait düğümlerdir; dışarıda kalan yedi düğüm de $V - V_A$ kümesini oluşturur. Her adımda en ucuz bağlantı seçildiği için sonunda bütün düğümler en düşük maliyetle bağlanmış olur. Hoca burada yine asfalt örneğini hatırlatır: muhtar ya da belediye başkanı bütün evleri en az maliyetle yolla bağlamak ister.

### 3.3 Hafif kenar nasıl bulunur: öncelikli kuyruk

Akla gelen ilk fikir, kalan düğümlerle aradaki kenarları ağırlıklarına göre önceliklendirmek ve en düşük maliyetli olanı seçmektir. Bu, haftalar önce görülen ve binary heap ile gerçekleştirilen öncelikli kuyruk (priority queue) yapısıyla kolayca yapılır (ekrandan, 00:25:00):

- Kuyruktaki elemanlar $V - V_A$ kümesindeki düğümlerdir.
- Elemanların anahtarları ağırlık değerleridir: bir düğümün anahtarı, onu o anki ağaca bağlayan en hafif kenarın ağırlığıdır.
- EXTRACT-MIN ile $(V_A, V - V_A)$ arasındaki hafif kenar geçişi tek hamlede bulunur.
- Düğüm $V_A$'daki düğümlerle komşu değilse ağırlığı sonsuzdur. Bazı graflarda erişilemeyen düğümler olabilir; onların ağırlığı sonsuz kalır.

$A$'nın kenarları $r$ köküne sahip bir ağaç oluşturur. Her düğüm ağaçtaki ebeveynini ($\pi[v]$) bilir: yeni bağlanan düğüme hangi düğümden gelindiği tutulur. Algoritma ilerledikçe $V_A$ büyür; kuyruk boş küme olduğunda, yani erişilebilen bütün düğümlere ulaşıldığında gezinti biter ve tek bir minimum yayılan ağaç elde edilmiş olur.

### 3.4 Sözde kod

Algoritmanın girdileri graf (düğümler, kenarlar), kenar ağırlıkları ve Kruskal'dan farklı olarak bir başlangıç düğümüdür (ekrandan, 00:30:00):

```text
PRIM(V, E, w, r)
Q <- {}
for each u in V
    do key[u] <- infinity
       pi[u] <- NIL
       INSERT(Q, u)
DECREASE-KEY(Q, r, 0)      // key[r] <- 0
while Q != {}
    do u <- EXTRACT-MIN(Q)
       for each v in Adj[u]
           do if v in Q and w(u, v) < key[v]
               then pi[v] <- u
                    DECREASE-KEY(Q, v, w(u, v))
```

Önce boş bir öncelikli kuyruk yaratılır. Her düğümün anahtarı sonsuz, ebeveyni NIL yapılır ve düğüm kuyruğa eklenir. Seçilen $r$ düğümünün anahtarı 0'a çekilir; böylece $r$ doğrudan kuyruğun köküne gelir. Kuyrukta eleman kalmayana kadar her adımda en küçük anahtarlı düğüm çekilir ve bütün komşularına bakılır. Komşu hâlâ kuyruktaysa ve aradaki kenar, komşunun o anki anahtarından küçükse bu bir hafif kenar adayıdır: komşunun ebeveyni çekilen düğüm yapılır ve anahtarı DECREASE-KEY ile yeni ağırlığa düşürülür. Hocanın ifadesiyle: "Ben sana eskiden 8 ile erişebiliyordum, artık 6 ile erişebiliyorum; o zaman bunu seçeyim."

## 4. Prim örneği

Örnek, Kruskal'da kullanılan aynı ders kitabı grafıdır ve kitapta olduğu gibi a düğümünden başlanır (ekrandan, 00:35:00 ve 00:40:00). Hoca her adımda kuyruğa giren değerleri slaytın kenarına yazar; anlatım kolaylığı için değerleri yan yana yazdığını, gerçekte bunların heap içinde tutulduğunu belirtir. İşlenen (kuyruktan çekilen) düğümler siyaha boyanır.

Adım adım:

1. a çekilir. Komşuları b (4) ve h (8) kuyruğa bu anahtarlarla girer. En hafif kenar 4'tür; a-b seçilir.
2. b çekilir. b'den c'ye 8 ile gidilebilir. b'den h'ye 11 ile gitmenin anlamı yoktur, çünkü h zaten 8 ile kuyruktadır. Kuyrukta c (8) ve h (8) vardır.
3. İki eşit anahtardan biri gelir. Hoca, b'den sonra keşfedilip heap'e daha sonra eklendiği için büyük olasılıkla c'nin önce geleceğini, ama hangisinin geldiğinin önemli olmadığını söyler: başka bir seçimle de yine bir MST bulunur, yalnız birebir aynı ağaç olmayabilir. c çekilir, b-c (8) eklenir. c'den i (2), d (7) ve f (4) kuyruğa girer.
4. Kuyruğun kökünde i (2) vardır; c-i eklenir. Kapalı çevrim de oluşturmaz. i'den h'ye 7, g'ye 6 ile gidilebilir; h'nin anahtarı 8'den 7'ye düşer.
5. En küçük anahtar f'nin 4'üdür; c-f eklenir. f'den g (2), d (14) ve e (10) değerleri gelir; g'nin anahtarı 2'ye, e'ninki 10'a iner.
6. g (2) çekilir; f-g eklenir. g'den i'ye 6 tehlikelidir, çevrim oluşturur. g'den h'ye 1 ile gidilir; h'nin anahtarı 1 olur.
7. h (1) çekilir; g-h eklenir. Bu adımda a, b, c, f, g, h ve i gezilmiştir. h'den a'ya 8 ve i'ye 7 kenarları çevrim oluşturur; bunlar kuyruğa hiç konmayabilir.
8. Kalanlar arasında c-d (7) seçilir.
9. Sonra d-e (9) seçilir. Kalan 10 ve 14 ağırlıklı kenarlar çevrim oluşturduğu için kullanılmaz.

Hoca adımları sayarken bir 7 ve bir 8 değerinin silinmesinin unutulduğunu fark eder ve düzeltir; sonuç değişmez.

Ağaca ekleme sırası a, b, c, i, f, g, h, d, e'dir. Seçilen kenarlar a-b 4, b-c 8, c-i 2, c-f 4, f-g 2, g-h 1, c-d 7, d-e 9'dur. Toplam ağırlık:

$$4 + 8 + 2 + 4 + 2 + 1 + 7 + 9 = 37$$

Sonuç python ile doğrulandı. Kruskal'ın aynı grafta bulduğu ağacın toplam ağırlığı da 37'dir.

Hoca sonra her iterasyonda ağacın nasıl genişlediğini kırmızıyla gösterir: birinci iterasyonda tek ağaç vardır, sonraki her iterasyonda aynı ağaç bir kenar daha büyür. Siyah düğümler $V_A$ kümesini, beyazlar $V - V_A$ kümesini gösterir. Başka bir düğümden başlanırsa farklı minimum yayılan ağaçlar bulunabilir.

**Soru:** Çekilen düğümün komşusunun zaten ağaçta olup olmadığını her seferinde ayrıca kontrol etmek gerekir mi? **Cevap:** Gerek yoktur. Gezilmiş (visited) ve gezilmemiş (not visited) düğümler iki ayrı küme olarak tutulur. Komşu gezilmişler arasındaysa doğrudan atlanır. Hoca bu detaydan slaytta bahsetmediğini, ama çözümün bu olduğunu söyler.

## 5. Prim'in karmaşıklığı ve greedy yapısı

### 5.1 Karmaşıklık analizi

Öncelikli kuyruğun binary heap ile yapıldığı varsayılır (ekrandan, 00:45:00):

- Kuyruğun kurulması ve ilk for döngüsü: her düğüm heap'e eklendiği için $O(V \lg V)$.
- Kökün anahtar değerinin azaltılması: bir kez yapılır, $O(\lg V)$.
- While döngüsü:
  - $|V|$ kez EXTRACT-MIN çağrısı: $O(V \lg V)$.
  - En fazla $|E|$ kez DECREASE-KEY çağrısı: $O(E \lg V)$.

Bunlar birleştirildiğinde, ispatına girmeden, Prim'in karmaşıklığı $O(E \lg V)$ olur.

> **Ders sonrası not:** Hoca anlatırken "her extract min'de V log V çağırıyoruz" der. Slayta göre tek bir EXTRACT-MIN $O(\lg V)$ tutar; $|V|$ çağrının toplamı $O(V \lg V)$'dir.

Öncelikli kuyruk derste anlatılmayan Fibonacci heap ile yapılırsa DECREASE-KEY $O(1)$ zamanda yapılır ve toplam karmaşıklık

$$O(V \lg V + E)$$

olur. Kenar sayısı genelde çok daha fazla olduğundan bu, $O(E \lg V)$'den daha iyidir. Hoca bu yüzden Prim'in pratikte, özellikle Fibonacci heap ile, Kruskal'a göre daha verimli çalışacak biçimde yazılabileceğini söyler.

> **Ek bilgi (derste anlatılmadı):** Fibonacci heap'te büyük olasılıkla DECREASE-KEY ve INSERT amortize $O(1)$, EXTRACT-MIN amortize $O(\log n)$ zamanda yapılır. Bu yüzden çok sayıda DECREASE-KEY yapan Prim ve Dijkstra gibi algoritmalarda avantaj sağlar.

### 5.2 Prim neden greedy bir yöntemdir?

Prim her adımda kalan kümeye bağlanacak en hafif kenarı, yani o adım için olabilecek en düşük maliyetli hareketi seçer. Bu yüzden doğrudan greedy bir yöntem olarak etiketlenebilir. Hoca, her adımda öncekilerin kullanılması nedeniyle dinamik programlamaya benzediğinin de söylenebileceğini, ama derste dinamik programlama tartışılmadığı için bu ayrıntıya girmediğini belirtir.

MST'nin kullanımına dair özet: bütün düğümleri birbirine en düşük maliyetle bağlamak gerektiğinde, örneğin bir kasabanın bütün evlerini en az asfaltla birbirine bağlamak gerektiğinde, problem minimum yayılan ağaçla çözülür.

## 6. Tek kaynaklı en kısa yol problemi

### 6.1 Problemin tanımı

En kısa yol (shortest path), graflarla ilgili pek çok problemin ve algoritmanın içinde kullanılan, düğümler arasındaki en düşük maliyetli yolu bulan temel bir problemdir. İki ana türü vardır:

- Tek kaynaklı en kısa yollar (single-source shortest paths): seçilen bir düğümden kalan $V-1$ düğüme hangi en düşük maliyetli yollarla erişilebileceği.
- Bütün düğüm çiftleri arasındaki en kısa yollar (all-pairs shortest path).

Bu derste tek kaynaklı problem ele alınır. Slayttaki tanım (ekrandan, 00:50:00): $G=(V,E)$ yönlü ve kenar ağırlıklı bir graf olsun. Amaç, $G$ grafında verilen bir kaynak ($s$) düğümünden yola çıkarak erişilebilen (yol olan) diğer bütün düğümlere gidilebilecek en kısa yolları bulmaktır. Kenarlar ağırlıklı olmazsa en kısa yol mantığı pek işlemez; kenarların mutlaka maliyetleri olmalıdır.

Bu problem, S'den başlayıp diğer bütün düğümleri en düşük maliyetle gezme problemiyle, yani gezgin satıcı problemiyle (Traveling Salesman Problem) karıştırılmamalıdır. Elinde çantasıyla bütün evleri tek tek gezecek bir pazarlamacının en düşük maliyetli turu başka bir problemdir. Burada yalnızca bir düğümden başlanıp gidilebilen her düğüme en düşük maliyetle hangi yoldan gidileceği bulunur.

Bütün düğümlerden bütün düğümlere en kısa yollar isteniyorsa tek kaynaklı algoritma her düğüm için tekrar tekrar çalıştırılabilir; ama daha uygun yöntemler vardır. Örneğin Floyd algoritması bu problemi çözer.

### 6.2 Kullanım alanları

- Ulaşım planlama: navigasyon uygulamaları, kenar ağırlıkları mesafe ya da dakika olarak verildiğinde en kısa ya da en hızlı yolu bulur.
- Bilgisayar ağlarında (İnternette) paket yönlendirme (packet routing): paket, en ucuz ve en hızlı yoldan gönderilmek istenir.
- Sosyal ağ analizi: merkezilik (centrality) ölçülerinin hesaplanmasında bütün düğümler arası en kısa yollar gerekir.
- Ses tanıma, belge biçimlendirme, robotikte rotalama ve haritalama, derleyiciler, havayolu ekip planlama.

En kısa yol, pratikte daha büyük algoritmaların ve çözümlerin içinde yer alan temel problemlerden biridir.

### 6.3 Kampüsler arası en hızlı yol örneği

Slaytta Davutpaşa kampüsü ile Yıldız kampüsü arasındaki yolları gösteren bir harita vardır (ekrandan, 00:55:00). Beyaz damar gibi görünen yollar bağlantı yolları, sarılar ana yollardır; ana yollar daha hızlı, yani maliyeti daha düşük kenarlardır.

Kaba kuvvet (brute force) çözümü slayttaki adımlarla şöyledir:

- Düğümler arası olası bütün rotaları çıkar, sürelerini hesapla.
- Sırala.
- En küçük değere sahip rotayı seç.

Rota sayısı neredeyse $n!$ gibi büyüdüğü için bu yöntem pratik değildir; hocanın deyişiyle algoritma bitene kadar "yürüsem giderdim." Haritadaki uygulama ise en kısa yolu 23 dakika (17,7 km), ikinci alternatifi 25 dakika (19,4 km), üçüncüsünü 26 dakika (27,7 km) olarak verir (ekrandan, 00:55:00). Uygulama mesafe ile süre arasında bir denge (trade-off) kurarak çok kriterli bir seçim yapar; yalnızca dakikaya odaklanıldığında en kısa yol 23 dakikalık rotadır.

## 7. Dijkstra algoritmasının fikri

### 7.1 Tarihçe

Literatürde raporlanmış ilk çözüm, bilgisayar bilimlerinin büyüklerinden Edsger W. Dijkstra'ya aittir. Hollandalı bilgisayar bilimcisi 11 Mayıs 1930'da doğmuş, 6 Ağustos 2002'de vefat etmiştir. Tek kaynaklı en kısa yol algoritmasını 1956'da tasarlamıştır. Bir röportajında bunun kendine sorup çözdüğü ilk graf problemi olduğunu, ama o zaman ona çok heyecan verici gelmediği ve algoritmik çözümlerin henüz bilimsel yöntem olarak pek değerli sayılmadığı için yayımlamadığını söyler. Algoritma üç yıl sonra, 1959'da yayımlanmıştır.

> **Ders sonrası not:** Altyazıda ad "Edgar Weber Dijkstra" diye geçer; doğrusu Edsger Wybe Dijkstra'dır. Hoca o yıllarda pek çok algoritmanın ACM yayınlarında çıktığını hatırlatır; Dijkstra'nın 1959 makalesi büyük olasılıkla Numerische Mathematik dergisinde yayımlanmıştır.

### 7.2 Temel özellikler

Slayttaki özellikler (ekrandan, 01:00:00):

- Yönlü ve yönsüz graflarda kullanılabilir, $G=(V,E)$. Derste ikisi için de örnek yapılır.
- Bütün kenarların ağırlıkları negatif olmamalıdır: $W(u,v) \ge 0$. Negatif ağırlıklarla çalışmaz; o durumda Bellman-Ford algoritmasına bakılır.
- Esasen BFS arama yönteminin ağırlıklandırılmış bir halidir: FIFO kuyruk yerine öncelikli kuyruk kullanır; anahtar değerleri en kısa yol ağırlıkları $d[v]$'dir.
- İki düğüm kümesi tutar: $S$ en kısa yolları hesaplanmış düğümler, $Q$ öncelikli kuyruk $= V - S$.

> **Ders sonrası not:** Hoca "bütün kenar ağırlıklarının mutlaka pozitif olması gerekiyor" der; slayttaki koşul $W(u,v) \ge 0$'dır. Doğru ifade, ağırlıkların negatif olmaması gerektiğidir; sıfır ağırlıklı kenara izin vardır.

**Soru (hocanın kendi sorusu):** Negatif ağırlıklı kenar olur mu? **Cevap:** Olur. Yol trafiğinde böyle bir şey olmaz, ama kimya, kimyasal tepkimeler, protein ağları gibi bazı alanlardaki graflarda bazı kenarların negatif ağırlıkları olabilir. Bu, o kenardan geçmenin kâr değil zarar getirmesi ya da maliyeti tersine çevirmesi gibi düşünülebilir. Bu graflarda Dijkstra çalışmaz; Dijkstra'yı andıran ve yine basit bir algoritma olan Bellman-Ford kullanılır. Hoca Bellman-Ford'un ayrıntısına girmez, merak edenlerin kaynak kitaplarda incelemesini önerir.

> **Ek bilgi (derste anlatılmadı):** Bellman-Ford bütün kenarları $V-1$ kez RELAX eder ve büyük olasılıkla $O(VE)$ zamanda çalışır. Kaynaktan erişilebilen negatif ağırlıklı bir çevrim varsa bunu da tespit edebilir.

### 7.3 BFS'den Dijkstra'ya

BFS'de bir FIFO kuyruk kullanılıyordu. Bu, önce kaynağın, sonra birinci komşuların, sonra onların komşularının işlenmesini garanti ediyordu; gezinti suya atılan taşın dalgaları gibi açılıyordu. En kısa yol aranırken ise mesele komşuluk sırası değildir: daha uzak bir komşunun kenarları daha düşük ağırlıklı olabilir. Bu yüzden düğümler kenar ağırlıklarına göre önceliklendirilmelidir. Prim'de olduğu gibi burada da bir öncelikli kuyruk kullanılır. Kaba tabirle Dijkstra, BFS'nin üzerine öncelikli kuyruğu koymaktır. Kuyruktaki anahtarlar, düğümlere kaynaktan gelen en kısa yol ağırlıklarıdır; böylece her seçimde olası en düşük ağırlığa sahip düğüm alınır.

Prim'deki gibi iki küme tutulur: en kısa yolu hesaplanmış, bir daha bakılmayacak düğümler ($S$) ve hâlâ kuyrukta olan düğümler ($Q$).

## 8. Dijkstra'nın sözde kodu ve RELAX işlemi

### 8.1 Sözde kod

Slayttaki kod (ekrandan, 01:10:00):

```text
INIT-SINGLE-SOURCE(V, s)
for each v in V
    do d[v] <- infinity
       pi[v] <- NIL
d[s] <- 0

RELAX(u, v, w)
if d[v] > d[u] + w(u, v)
    then d[v] <- d[u] + w(u, v)
         pi[v] <- u

DIJKSTRA(V, E, w, s)
INIT-SINGLE-SOURCE(V, s)
S <- {}
Q <- V          // i.e., insert all vertices into Q
while Q = {}
    do u <- EXTRACT-MIN(Q)
       S <- S U {u}
       for each vertex v in Adj[u]
           do RELAX(u, v, w)
```

Slaytın altındaki not: "Prim algoritmasına benzer; farkı $d[v]$ hesabı ve en kısa yol ağırlıklarının anahtar olarak kullanılmasıdır."

> **Ders sonrası not:** Slayttaki döngü koşulu "while $Q = \emptyset$" diye yazılmıştır; doğrusu "while $Q \neq \emptyset$"dir. Hoca da anlatımda "Q boş küme olmadığı sürece döneceğim" der.

Algoritma bir graf (düğümler ve kenarlar), kenar ağırlıkları ve bir başlangıç düğümü $s$ alır; tek kaynaklı olduğu için bu düğüm şarttır. Önce ilklendirme yapılır. Bütün düğümlerin uzaklıkları sonsuz yapılır (uygulamada bir "max int" değeri konur); bu, başta hiçbir düğüme erişilemediğini söyler. Düşük ağırlıklı kenarlar seçildikçe ve maliyetler karşılaştırıldıkça bu değerler güncellenir; $d$ dizisi kaynaktan her düğüme o ana kadar bulunan toplam maliyeti tutar.

Ebeveyn dizisi $\pi$ başta NIL'dir ve bir düğüme hangi düğümden gelindiğini tutar. Bu, yolu geri kurmak için gereklidir. Örneğin A'dan Z'ye en kısa yol istendiğinde, algoritma çalıştıktan sonra Z'den geriye gidilir: Z'ye Y'den, Y'ye K'dan, K'ya B'den, B'ye A'dan gelinmiştir. Kaynağın uzaklığı 0 yapılır, çünkü kaynak kendisine maliyetsiz ulaşır. Hoca ilklendirmeyi üzerinde konuşabilmek için ayrı bir fonksiyon olarak gösterdiğini belirtir.

$S$ başta boştur; işlenen ve artık ilgilenilmeyecek düğümler buraya girer. Bütün düğümler öncelikli kuyruk $Q$'ya konur. Kuyruk boşalana kadar her adımda en düşük maliyetli düğüm EXTRACT-MIN ile çekilir, işlenenler tarafına eklenir ve bütün komşuları RELAX işleminden geçirilir. Kuyruk boşaldığında erişilebilen bütün düğümler gezilmiştir.

### 8.2 RELAX: algoritmanın özü

Algoritmanın özü RELAX işlemidir. Her zaman en düşük maliyetli düğüm seçilir, onun komşularına gidilir ve bu komşulara olan toplam maliyet o ana kadar $d$ dizisinde tutulan değerle karşılaştırılır. Yeni toplam maliyet daha ucuzsa o yol tercih edilir; değilse eski yol daha ucuzdur ve hiçbir şey yapılmaz. Hoca bunu yolu "hafifletmek, rahatlatmak, omzuna masaj yapmak" diye anlatır.

Karşılaştırmada yalnız kenar ağırlığı değil, kaynaktan o düğüme gelme maliyeti de hesaba katılır: karşılaştırılan değer $d[u] + w(u,v)$'dir.

> **Hocanın vurgusu:** Kaynaktan oraya gelme maliyetini mutlaka düşünmeniz gerekiyor. Toplam maliyet ($d[u] + w(u,v)$) oranın maliyetinden küçükse orayı relax edin.

### 8.3 Küçük RELAX örneği

Hoca slaytın üzerine küçük bir graf çizer (ekrandan, 01:15:00). Düğümler S, B, C; kenarlar S→B 1, B→C 1, S→C 3. Başlangıç S'dir.

- İlklendirme: $d[S] = 0$, $d[B] = d[C] = \infty$.
- S işlenir. B için $0 + 1 = 1 < \infty$: $d[B] = 1$, $\pi[B] = S$. C için $0 + 3 = 3 < \infty$: $d[C] = 3$, $\pi[C] = S$. Sonsuz değerler 1 ve 3'e "gevşetilmiştir".
- B çekilir ($d=1$). C için $1 + 1 = 2 < 3$ bulunur. Hocanın ifadesiyle: "Ben niye üçle gideyim ki? İkiyle gidebiliyorum." $d[C] = 2$, $\pi[C] = B$ yapılır.

S'den C'ye yol geriye doğru okunur: C'nin ebeveyni B, B'nin ebeveyni S. Yani S→B→C, maliyet $1 + 1 = 2$.

## 9. Dijkstra'nın karmaşıklığı

Bütün düğümlerin erişilebilir olduğu, yani erişilemeyen düğüm olmadığı varsayılır. Hoca şu değerleri verir:

- Basit bir yapıyla $O(V^2)$.
- Heap ile $O(E \log V)$.
- Fibonacci heap ile $O(E + V \log V)$.

Fibonacci heap ile karmaşıklık yalnızca düğüm sayısına göre linearitmik bir terim artı gezilen kenar sayısı kadar olur; bu, en verimli yöntemlerden biridir. Hoca ayrıntıya girmez.

<!-- BELİRSİZ: Karmaşıklık slaytı karelerde yok. Altyazıda ilk durum "mean priority Q ile O(V kare)" diye geçer (01:17:49); büyük olasılıkla öncelikli kuyruğun dizi ile gerçekleştirildiği durum kastedilmiştir. -->

## 10. Yönlü graf örneği (A kaynağı)

### 10.1 Graf

Hoca elle çizdiği yönlü bir graf kullanır (ekrandan, 01:20:00). Kenar ağırlıkları sosyal medya örneğine bağlanır: "A, B'yi dört kere beğenmiş" gibi düşünülebilir. Kenarlar:

| Kenar | Ağırlık |
|---|---|
| A → B | 4 |
| A → C | 2 |
| C → B | 1 |
| B → C | 3 |
| B → D | 2 |
| C → D | 4 |
| B → E | 3 |
| C → E | 5 |
| E → D | 1 |

A'dan başlanarak B, C, D ve E'nin hepsine gidilebilir. Soru, kalan dört düğüme en düşük maliyetle nasıl gidileceğidir.

### 10.2 Adımlar

1. İlklendirme: $d[A] = 0$, diğerleri $\infty$.
2. A işlenir (kırmızıya boyanır). B için $0 + 4 = 4$, ebeveyn A; C için $0 + 2 = 2$, ebeveyn A. Uzaklık ve ebeveyn iki ayrı dizide tutulur.
3. Kuyrukta B (4) ve C (2) vardır. EXTRACT-MIN C'yi verir. C'nin komşuları RELAX edilir:
   - B: $2 + 1 = 3 < 4$; $d[B] = 3$, $\pi[B] = C$. Doğrudan A→B yerine A→C→B yolu daha ucuzdur.
   - E: $2 + 5 = 7 < \infty$; $d[E] = 7$, $\pi[E] = C$.
   - D: $2 + 4 = 6 < \infty$; $d[D] = 6$, $\pi[D] = C$.
4. Kuyrukta B (3), D (6), E (7) vardır; heap'in kökünde 3 durur. B çekilir:
   - C: $3 + 3 = 6 > 2$; RELAX olmaz. (C zaten işlenmiştir.)
   - D: $3 + 2 = 5 < 6$; $d[D] = 5$, $\pi[D] = B$.
   - E: $3 + 3 = 6 < 7$; $d[E] = 6$, $\pi[E] = B$.
5. Kuyrukta D (5) ve E (6) kalır. D çekilir; D'den hiçbir yere gidilemez.
6. E (6) çekilir. D için $6 + 1 = 7 > 5$; değişiklik yapılmaz.

Slayttaki tablo (ekrandan, 01:30:00); parantez içi ebeveyndir:

| Adım | A | B | C | D | E |
|---|---|---|---|---|---|
| 1 | 0 | $\infty$ | $\infty$ | $\infty$ | $\infty$ |
| 2 | 0 | 4(A) | 2(A) | $\infty$ | $\infty$ |
| 3 | 0 | 3(C) | 2(A) | 6(C) | 7(C) |
| 4 | 0 | 3(C) | 2(A) | 5(B) | 6(B) |
| 5 | 0 | 3(C) | 2(A) | 5(B) | 6(B) |
| 6 | 0 | 3(C) | 2(A) | 5(B) | 6(B) |

### 10.3 Yolların geri kurulması

Sonunda iki dizi elde edilir: uzaklık dizisi $d$ ve ebeveyn dizisi $\pi$. Yollar ebeveynler üzerinden geriye gidilerek (backtrack) okunur:

- A→C: maliyet 2, doğrudan.
- A→B: maliyet 3. B'nin ebeveyni C, C'ninki A; yol A, C, B.
- A→D: maliyet 5. D'nin ebeveyni B; yol A, C, B, D, yani 2, 1, 2 ağırlıklı kenarlar.
- A→E: maliyet 6. E'nin ebeveyni B; yol A, C, B, E, yani 2, 1, 3 ağırlıklı kenarlar.

Bu ebeveyn ilişkileri bir ağaç oluşturur; en kısa yol ağacının kenarları A→C (2), C→B (1), B→D (2), B→E (3)'tür (ekrandan, 01:30:00). Sonuçlar python ile doğrulandı.

Algoritma her adımda olabilecek en düşük maliyetli düğümü ekleyerek ve nereden gelindiğini tutarak sonunda bütün düğümlere en kısa yolu bulmayı garanti eder.

### 10.4 Komşuluk listesi gösterimi

Dersin sonlarında bir öğrencinin sorusu üzerine hoca aynı grafın komşuluk listesini slaytın kenarına çizer (ekrandan, 01:50:00):

```text
A -> B -> C
B -> D -> E -> C
C -> B -> D -> E
D -> (boş)
E -> D
```

Bir dosyadan kenarlar okunurken her satırda kaynak düğüm aranır, yoksa yaratılır, varsa bulunur ve hedef düğüm onun listesine eklenir. Okuması istenen yapı budur.

## 11. Ders kitabındaki yönlü graf örneği (s kaynağı)

Bu örnek Cormen'in kitabındandır (ekrandan, 01:35:00). Kenarlar:

| Kenar | Ağırlık |
|---|---|
| s → t | 10 |
| s → y | 5 |
| t → x | 1 |
| t → y | 2 |
| y → t | 3 |
| y → x | 9 |
| y → z | 2 |
| z → s | 7 |
| z → x | 6 |
| x → z | 4 |

Adımlar:

1. İlklendirme: $d[s] = 0$, diğerleri $\infty$.
2. s işlenir: $d[t] = 10$, $d[y] = 5$. s siyah (işlenmiş) kümeye atılır.
3. Kuyrukta 5, 10, $\infty$ değerleri vardır; y (5) çekilir:
   - t: $5 + 3 = 8 < 10$; $d[t] = 8$.
   - x: $5 + 9 = 14 < \infty$; $d[x] = 14$.
   - z: $5 + 2 = 7 < \infty$; $d[z] = 7$.
4. Kuyrukta 7, 8, 14 vardır; z (7) çekilir:
   - s: $7 + 7 = 14 > 0$; RELAX olmaz (kaynağa dönüş anlamsızdır).
   - x: $7 + 6 = 13 < 14$; $d[x] = 13$.
5. Kuyrukta t (8) ve x (13) vardır; t çekilir:
   - y: $8 + 2 = 10 > 5$; RELAX olmaz.
   - x: $8 + 1 = 9 < 13$; $d[x] = 9$, ebeveyn t.
6. x (9) çekilir. z için $9 + 4 = 13 > 7$; RELAX olmaz.

Sonuç: $d[y] = 5$, $d[z] = 7$, $d[t] = 8$, $d[x] = 9$. Ebeveynler: y ve z için sırasıyla s ve y; t için y; x için t. Yani s'den t'ye en kısa yol s, y, t (maliyet 8), x'e s, y, t, x (maliyet 9), z'ye s, y, z (maliyet 7)'dir. Sonuçlar python ile doğrulandı.

İlk bakışta s'den t'ye doğrudan 10 ile gidilebilir gibi görünür, ama y üzerinden dolaşmak daha ucuzdur. Hoca bunu İstanbul'da birinci köprüden hemen geçmek yerine öbür köprüden dolaşmanın bazen daha hızlı olmasına benzetir. Bu modelde araç türü kısıtı gibi ek kısıtlar yoktur; bütün yolların açık olduğu varsayılır.

## 12. Yönsüz graf örneği (a'dan z'ye)

### 12.1 Graf ve tablo

Dijkstra yönsüz graflarda da çalışır. Bu örnekte uzaklık dizisi ve ebeveyn (previous) dizisi tabloda ayrı sütunlarda tutulur; bir de düğümün durumu (visited, current) gösterilir (ekrandan, 01:40:00). Hoca örneği kampüsler arası bir yolculuğa bağlar: ağırlıklar trafik bilgisinden gelen dakikalardır ve a'dan z'ye en kısa süreli yol aranır. Kenarlar:

| Kenar | Ağırlık |
|---|---|
| a - b | 4 |
| a - c | 2 |
| b - c | 1 |
| b - d | 5 |
| c - d | 8 |
| c - e | 10 |
| d - e | 2 |
| d - z | 6 |
| e - z | 5 |

### 12.2 Adımlar

1. a işlenir: $d[c] = 2$ (a), $d[b] = 4$ (a). a kuyruktan çıkmıştır.
2. En küçük uzaklık c'nindir (2). c çekilir, ziyaret edildi olarak işaretlenir:
   - b: $2 + 1 = 3 < 4$; $d[b] = 3$, ebeveyn c.
   - d: $2 + 8 = 10$; $d[d] = 10$, ebeveyn c.
   - e: $2 + 10 = 12$; $d[e] = 12$, ebeveyn c.
3. Kuyrukta 3, 10, 12 vardır. b (3) çekilir. b'den c'ye de gidilebilir ama c zaten ziyaret edilmiştir, bakılmaz. d için $3 + 5 = 8 < 10$; $d[d] = 8$, ebeveyn b. Yani d'ye artık c üzerinden değil b üzerinden ulaşılır.
4. d (8) çekilir:
   - e: $8 + 2 = 10 < 12$; $d[e] = 10$, ebeveyn d.
   - z: $8 + 6 = 14 < \infty$; $d[z] = 14$, ebeveyn d.
5. e (10) çekilir. z için $10 + 5 = 15 > 14$; RELAX olmaz, ebeveyn değişmez.
6. z çekilir; başka komşusu yoktur, kuyruk boşalır ve algoritma biter.

Son tablo (ekrandan, 01:45:00):

| Düğüm | Durum | A'dan en kısa uzaklık | Önceki düğüm |
|---|---|---|---|
| A | Visited | 0 | |
| B | Visited | 3 | C |
| C | Visited | 2 | A |
| D | Visited | 8 | B |
| E | Visited | 10 | D |
| Z | Current | 14 | D |

### 12.3 Yolun geri kurulması

Z'ye 14 maliyetle erişilir. Yol tersten kurulur: Z'ye D'den, D'ye B'den, B'ye C'den, C'ye A'dan gelinmiştir. Yani en kısa yol a, c, b, d, z ve maliyeti

$$2 + 1 + 5 + 6 = 14$$

olur. Aynı çalıştırmada aslında bütün düğümlere giden en kısa yollar da bulunmuştur. Sonuçlar python ile doğrulandı.

Hoca yönlü ve yönsüz graflar için ortak noktayı şöyle özetler: gezilen düğümler takip edilmeli, ziyaret edilmiş düğümlere bir daha bakılmamalıdır; algoritma bu şekilde sonuca yakınsar.

## 13. Ağırlıksız graflar ve komşuluk listesiyle ilgili sorular

**Soru:** Kenarların ağırlığı yoksa, yani hepsi aynıysa, öncelikli kuyruk kullanmadan düğümleri sürekli bağlayarak ilerlemek de Dijkstra sayılır mı? **Cevap:** Hayır. Öncelikli kuyrukla her adımda en ucuz düğümü seçme adımı yapılmazsa Dijkstra yapılmış olmaz. Algoritmanın greedy olarak her adımda en iyi düğümü eklemesinin bir sebebi vardır; bu varsayımlarla atlanmamalıdır. Hoca ayrıntıyı bir sonraki örnekte grafın adım adım gezilmesiyle gösterir.

**Soru:** Ağırlıksız graflarda bu algoritma çalışmaz mı? **Cevap:** Ağırlıksız graf, kenarlarda hiçbir değer olmayan, yalnızca mantıksal bağlantıların bulunduğu graftır. Bütün kenarlara 1 ağırlığı atanırsa problem çözülür. Ağırlıklar başka anlamlar da taşıyabilir; örneğin kimin kimi kaç kez beğendiği kullanılırsa doğrudan ağırlıklı bir graf elde edilir ve sosyal medya analizi bunun üzerinde de yapılabilir.

> **Ek bilgi (derste anlatılmadı):** Bütün kenar ağırlıkları eşitse en kısa yollar BFS ile büyük olasılıkla $O(V + E)$ zamanda da bulunabilir; bu durumda Dijkstra'nın sonucu BFS'ninkiyle aynı uzaklıkları verir.

**Soru:** Graf, her düğümün hem komşularını hem de bütün düğümleri dolaşmak için bir "next" işaretçisini tutan tek bir struct yapısında saklanırsa olur mu? **Cevap:** Hoca, öğrencinin anlattığı yapının sonunda bir komşuluk listesi oluşturduğunu görür ve bunun istenen yapı olduğunu söyler. Ancak grafı komşuluk listesi dışında, uygulanabilir olmayan biçimlerde tutmayı önermez; grafların komşuluk listesiyle tutulmasının bir sebebi vardır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:25:17): Bir öncelikli kuyrukta (binary heap) EXTRACT-MIN yapmanın maliyeti nedir?

Derste sohbetten "O(1)" cevabı okunur; hoca en küçük elemanın kökten alınmasının ardından heap'in yeniden düzenleneceğini söyler ve karmaşıklık analizine geçer. Slaytta $|V|$ EXTRACT-MIN çağrısı $O(V \lg V)$ olarak verilir (ekrandan, 00:45:00).

> **Çözüm (derste verilmedi):** Min-heap'te en küçük elemana bakmak $O(1)$'dir, ama onu çıkarmak için son eleman köke taşınır ve aşağı doğru heapify yapılır. Bu, ağacın yüksekliği kadar, yani $O(\log n)$ sürer. Bu yüzden tek bir EXTRACT-MIN $O(\log n)$'dir.

**Soru 2** (ekrandan, 00:35:00): Ders kitabındaki 9 düğümlü grafta (kenarlar: a-b 4, a-h 8, b-c 8, b-h 11, c-d 7, c-f 4, c-i 2, d-e 9, d-f 14, e-f 10, f-g 2, g-h 1, g-i 6, h-i 7) a'dan başlayarak Prim algoritmasıyla MST'yi bulun.

Derste verilen çözüm (Bölüm 4): ekleme sırası a, b, c, i, f, g, h, d, e; kenarlar a-b 4, b-c 8, c-i 2, c-f 4, f-g 2, g-h 1, c-d 7, d-e 9; toplam ağırlık 37.

**Soru 3** (ekrandan, 01:15:00): S→B 1, B→C 1, S→C 3 kenarlarından oluşan grafta S'den C'ye en kısa yolu RELAX adımlarıyla bulun.

Derste verilen çözüm (Bölüm 8.3): S işlenince $d[B]=1$, $d[C]=3$; B işlenince $1+1=2<3$ olduğundan $d[C]=2$, $\pi[C]=B$. Yol S, B, C; maliyet 2.

**Soru 4** (ekrandan, 01:20:00): Yönlü grafta (A→B 4, A→C 2, C→B 1, B→C 3, B→D 2, C→D 4, B→E 3, C→E 5, E→D 1) A'dan bütün düğümlere en kısa yolları Dijkstra ile bulun.

Derste verilen çözüm (Bölüm 10): $d$ = A 0, B 3 (C), C 2 (A), D 5 (B), E 6 (B). Yollar: A→C; A→C→B; A→C→B→D; A→C→B→E.

**Soru 5** (ekrandan, 01:35:00): Ders kitabındaki yönlü grafta (s→t 10, s→y 5, t→x 1, t→y 2, y→t 3, y→x 9, y→z 2, z→s 7, z→x 6, x→z 4) s'den bütün düğümlere en kısa yolları bulun.

Derste verilen çözüm (Bölüm 11): $d[y]=5$, $d[z]=7$, $d[t]=8$, $d[x]=9$; işlenme sırası s, y, z, t, x.

**Soru 6** (ekrandan, 01:40:00): Yönsüz grafta (a-b 4, a-c 2, b-c 1, b-d 5, c-d 8, c-e 10, d-e 2, d-z 6, e-z 5) a'dan z'ye en kısa yolu bulun.

Derste verilen çözüm (Bölüm 12): yol a, c, b, d, z; maliyet 14. Diğer uzaklıklar: b 3, c 2, d 8, e 10.

**Soru 7** (derste sözlü, 01:42:35): Ağırlıksız graflarda Dijkstra algoritması kullanılamaz mı?

Derste verilen cevap (Bölüm 13): Bütün kenarlara 1 ağırlığı atanarak kullanılabilir.

## Dersin Toparlaması

Bu derste minimum yayılan ağaç konusu Prim'in algoritmasıyla tamamlandı. Kruskal kenarları sıralayıp bir ormanı birleştirerek MST'ye ulaşırken, Prim keyfi bir kökten başlayıp her adımda ağaç ile geri kalan düğümler arasındaki kesimden geçen en hafif kenarı ekler ve hep tek bir ağaç tutar. En hafif kenar, anahtarları kenar ağırlıkları olan bir min-öncelikli kuyrukla bulunur; binary heap ile karmaşıklık $O(E \lg V)$, Fibonacci heap ile $O(V \lg V + E)$ olur. İki algoritma da greedy yöntemlerdir ve ders kitabı örneğinde aynı toplam ağırlıklı (37) ağacı bulur.

Dersin ikinci yarısında tek kaynaklı en kısa yol problemi ve Dijkstra algoritması işlendi. Dijkstra, BFS'nin FIFO kuyruğu yerine anahtarları $d[v]$ olan bir öncelikli kuyruk kullanan halidir. Her adımda en küçük $d$ değerli düğüm çekilir ve komşuları RELAX edilir; ebeveyn dizisi sayesinde yollar geriye doğru kurulur. Algoritma yönlü ve yönsüz graflarda çalışır, ama negatif ağırlıklı kenarlarda çalışmaz; o durumda Bellman-Ford, bütün düğüm çiftleri için ise Floyd algoritması önerilir. Derste iki yönlü ve bir yönsüz örnek adım adım çözüldü. Ağırlıksız graflarda kenarlara 1 ağırlığı verilerek aynı algoritma kullanılabilir. Bu ders, graf konularının ve dönemin son teorik dersidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
