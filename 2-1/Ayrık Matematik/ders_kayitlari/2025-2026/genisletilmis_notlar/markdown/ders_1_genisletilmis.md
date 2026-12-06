# Ders 1 Genişletilmiş Notu: Ayrık Kümeler Veri Yapısı, Öncelikli Kuyruk ve Heap, Sonlu Durum Makineleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ayrık Kümeler Veri Yapısı (Disjoint-Set)
- 2. Uygulama: Bağlı Bileşenlerin Bulunması
- 3. Ayrık Kümelerin Gerçeklenmesi: Dizi, Bağlı Liste, Ağaç Ormanı
- 4. Dijkstra Algoritması ve Öncelikli Kuyruk
- 5. Öncelikli Kuyruğu Dizi ile Kurmanın Maliyeti
- 6. Heap Yapısı
- 7. Dijkstra Görselleştirmesi
- 8. Sonlu Durum Makinelerine Giriş
- 9. Sonlu Durum Makinesinin Tanımı
- 10. Sonlu Durum Makinesi Örnekleri
- 11. Bellekli Makineler
- Örnek Sorular
- Dersin Toparlaması

## 1. Ayrık Kümeler Veri Yapısı (Disjoint-Set)

Ders, ağaçlar konusunun kalan kısmıyla başladı. Hoca, minimum kapsayan ağaç (minimum spanning tree) algoritmalarını anlatırken değinilen bir soruna geri döndü: kapsayan ağaca yeni bir düğüm ya da kenar eklerken bir döngü (cycle) oluşup oluşmadığı, yani ağaç yapısının bozulup bozulmadığı sürekli kontrol edilmelidir. Bu kontrol ayrık kümeler veri yapısıyla (disjoint-set data structure) yapılır. Bu yapı dizi, ağaç, yığıt (stack) ya da kuyruk (queue) gibi ayrı bir veri yapısıdır ve verimliliği, özellikle zaman verimliliği, nasıl kurulduğuna göre değişir.

Ayrık kümeler, birbiriyle hiçbir kesişimi olmayan kümelerdir. Veri yapısı, ayrık dinamik kümelerden oluşan bir koleksiyon tutar (ekrandan, 00:10:00):

$$S = \{S_1, S_2, \dots, S_k\}$$

Her küme, kendi elemanlarından biri olan bir temsilciyle (representative) tanınır. Desteklenen üç işlem vardır:

- `MAKE-SET(x)`: tek elemanı $x$ olan yeni bir küme oluşturur.
- `UNION(x, y)`: $x$'i ve $y$'yi içeren kümeleri birleştirir.
- `FIND-SET(x)`: $x$'i içeren kümenin temsilcisini (ona bir işaretçi) döndürür.

Çalışma süresi, $n$ = `MAKE-SET` işlemi sayısı ve $m$ = toplam işlem sayısı (`MAKE-SET`, `UNION`, `FIND-SET`) cinsinden incelenir (ekrandan, 00:10:00).

### 1.1 Kapsayan ağaçta kullanım

Hoca, köşeleri 1, 2, 3, 4 olan dört köşeli küçük bir graf çizdi (ekrandan, 00:10:00). Prim algoritmasında herhangi bir köşeden başlanıp ağırlıklara göre seçim yapılıyordu. Ayrık küme yaklaşımında ise başlangıçta her köşe ayrı bir kümedir: `MAKE-SET` ile 1 numaralı köşe 1 numaralı kümede, 2 numaralı köşe 2 numaralı kümede, vb. Örneğin 1 ile 2 arasındaki kenar minimum kapsayan ağaca alınınca bu iki köşe `UNION` ile aynı kümeye konur; ya ikisinin de kümesi 1 olur ya da ikisinin de kümesi 2 olur.

Başlangıçta bu kolay görünür, ama ilerleyen adımlarda birleştirmeler sırasında bütün küme kimliklerinin (ID) değişmesi gerekebilir. Bu işlem $n$ kez yapılınca karmaşıklık $O(n^2)$'ye gider. Alternatif çözümler bu yüzden geliştirilmiştir.

## 2. Uygulama: Bağlı Bileşenlerin Bulunması

Ayrık kümelerin önemli bir uygulaması, bir graftaki bağlı bileşenlerin (connected components) bulunmasıdır. Hoca, örnek olarak biyomedikal bir görüntüyü verdi: bir dokunun görüntüsünden birbiriyle ilişkili dokular bir graf olarak elde edilir ve buradan aykırı (olağan dışı) noktalar tespit edilmek istenebilir.

Slayttaki grafta A'dan J'ye kadar düğümler vardı. Graf dört parçadan oluşuyordu: bir parça kendi içinde bağlı bir graf (ağaç değil), diğer üç parça ise birer ağaçtı; bu üç ağaç birlikte bir orman (forest) oluşturur. Soru şudur: sıfır ve birlerden oluşan bir komşuluk matrisi verildiğinde, bu grafta kaç bağlı bileşen olduğunu bulan kod nasıl yazılır? Bunun için ayrık kümeler yapısına ihtiyaç vardır.

Slayttaki adım tablosunda başlangıçta her düğüm ayrı kümeydi. Kenarlar sırayla işlendi: önce B ile D, sonra E ile G, sonra A ile C, sonra H ile E birleştirildi ve kümeler adım adım büyüdü (örneğin bir aşamada A, B, C, D aynı kümede toplandı). Sonunda dört bağlı bileşen bulundu; gözle sayıldığında da grafta dört bileşen vardır.

### 2.1 Algoritma

Algoritma slaytta şöyleydi (ekrandan, 00:15:00):

```text
CONNECTED-COMPONENTS(G)
1  for each vertex v ∈ G.V
2      MAKE-SET(v)
3  for each edge (u, v) ∈ G.E
4      if FIND-SET(u) ≠ FIND-SET(v)
5          UNION(u, v)

SAME-COMPONENT(u, v)
1  if FIND-SET(u) == FIND-SET(v)
2      return TRUE
3  else return FALSE
```

Önce her köşe için kendine ait bir küme oluşturulur. Sonra grafın her kenarına bakılır. Bir kenarın iki ucu $u$ ve $v$'nin kümeleri farklıysa, bu iki köşe şimdiye kadar ayrık durumdadır ama aralarında kenar vardır, yani komşudurlar; öyleyse kümeleri birleştirilir. Yardımcı fonksiyon `SAME-COMPONENT`, iki köşenin kümesi aynıysa ikisinin aynı bileşende olduğunu söyler. Bu algoritma sayesinde grafın bağlı bileşenleri bulunur.

## 3. Ayrık Kümelerin Gerçeklenmesi: Dizi, Bağlı Liste, Ağaç Ormanı

### 3.1 Bağlı liste ile

Kümeler bağlı listelerle tutulabilir. Slayttaki yapıda her küme bir listedir; bir baş (head) düğümü vardır, örneğin bir küme f, g, d düğümlerinden, diğeri c, h, e, b düğümlerinden oluşur. Her düğüm bir sonrakini gösterir, baş düğüm son düğümün adresini de tutar ve her düğümden başa dönmek mümkündür. Bu yapıda:

- `MAKE-SET` $O(1)$ zamanda yapılır: tek adımda küme oluşturulur.
- Bir elemanın kümesini bulmak (`FIND-SET`) da $O(1)$'dir.
- `UNION` ise $O(n)$ sürer.

$O(n)$ maliyetli bir işlem $n$ kez yapılırsa toplam $n \cdot O(n) = O(n^2)$ olur. Bu basit bir işlem için fazla maliyetlidir.

### 3.2 Dizi ile

En basit yol bir dizidir; hoca, önceki derste Prim algoritmasını anlatırken bu yöntemi kullanmıştı. A, B, C, D köşelerine sırasıyla 1, 2, 3, 4 küme numaraları verilir. A ile C birleştirilecekse bir kural konur: A'nın küme kodu C'ye aktarılır. A'nın küme kodu 1, C'nin küme kodu 3 olduğundan C'nin kodu 1 yapılır. Fakat her birleştirmede dizideki bütün elemanlarla karşılaştırma yapmak gerekir ($n$ işlem); bu $n$ kez yapılınca karmaşıklık $O(n^2)$'ye gider.

Hoca, diğer analizlerin veri yapıları dersinin konusu olduğunu söyleyerek ayrıntıya girmedi.

### 3.3 Köklü ağaçlarla (orman gösterimi)

Daha iyi yöntem, kümeleri köklü ağaçlarla göstermektir: her düğüm bir eleman içerir, her ağaç bir kümeyi temsil eder (ekrandan, 00:20:00). Başlangıçta her düğüm tek elemanlı ayrı bir ağaçtır (A, B, C, ...). Birleştirme yapılırken bir ağaç diğerinin altına bağlanır, yani bir düğüm diğerinin atası ya da çocuğu olur.

Slayttaki örnek:

- Birinci ağaç: kök $c$ (kendini gösterir); $h$ ve $e$'nin ebeveyni $c$; $b$'nin ebeveyni $h$. Küme $\{b, c, e, h\}$, temsilci $c$.
- İkinci ağaç: kök $f$; $d$'nin ebeveyni $f$; $g$'nin ebeveyni $d$. Küme $\{d, f, g\}$, temsilci $f$.
- `UNION(e, g)` sonucu: $c$'nin ebeveyni $f$ olur. Yeni ağaçta kök $f$, çocukları $c$ ve $d$; $c$'nin çocukları $h$ ve $e$; $h$'nin çocuğu $b$; $d$'nin çocuğu $g$. Küme $\{b, c, e, h, d, f, g\}$, temsilci $f$.

$b$ ile $c$'nin kümesi sorgulandığında, ikisi aynı ağaçta olduğu için (ya da $b$'den $c$'ye bir yol bulunduğu için) aynı kümede görünürler. $b$'den $d$'ye ise birleştirmeden önce yol yoktur, yani farklı kümededirler. Grafta $b$ ile $d$ arasında bir kenar varsa bu iki ağaç birleştirilir. Hoca, bu gösterimde iki ağacı birleştirmenin maliyetinin de $O(n)$'e kadar gidebildiğini, ama iyileştirmelerle bunun çok daha aşağı, neredeyse sabite kadar indirilebildiğini söyledi.

### 3.4 Rank ve ağacın yüksekliği

Ağaç üzerinde rank dediğimiz şey, bir düğümün köke göre yüksekliğiyle ilgilidir. Hoca, bu işlemler $m$ kez yapıldığında maliyetin $m \log$ mertebesine gittiğini söyledi. Sorun şudur: düğümler E ile F, F ile D, D ile C biçiminde sırayla birleştirilirse ağaç zincir gibi uzar (A, B, C, D, E düğümleri üst üste dizilir). Bu durumda `FIND-SET` sırasında, örneğin D'nin A ile aynı kümede olduğunu bulmak için ağaç üzerinde uzun bir yol dolaşılır ve karmaşıklık artar.

> **Ek bilgi (derste anlatılmadı):** Rank ile birleştirme (union by rank) yönteminde, birleştirmede yüksekliği (rank) küçük olan ağacın kökü büyük olanın köküne bağlanır. Böylece ağaç yüksekliği $O(\log n)$ ile sınırlı kalır ve $m$ işlem $O(m \log n)$ sürer. Yol sıkıştırmayla birlikte kullanıldığında toplam süre neredeyse doğrusal olur.

### 3.5 Yol sıkıştırma (path compression)

Çözüm, yol sıkıştırmadır. Hoca bunu bir çizimle anlattı: F ile A birleştirilir. Bu ağacın ikili olma zorunluluğu yoktur; çok çocuklu olabilir. Sonra A ile C birleştirilirken A'nın bir ebeveyni olup olmadığına bakılır; varsa (F), C'nin de ebeveyni doğrudan F yapılır, çünkü bunlar artık aynı ağacın, "aynı ekibin" üyeleridir. Böylece herhangi bir sorguda ebeveyne, yani köke, doğrudan ulaşılır.

Hoca, öğrencilere şu soruyu yöneltti: iki düğümün aynı kümede olup olmadığını sorgulamak için ne yapılmalı? Bir düğümden diğerine yol aramak, yani bütün yolları denemek pahalıdır; bu, karmaşıklığı azaltma amacına ters düşer. Doğru yaklaşım şudur:

- $b$ düğümünün bulunduğu ağacın kökü (temsilcisi) kimdir? Birleştirmeden önceki çizimde $c$.
- $d$ düğümünün bulunduğu ağacın kökü kimdir? $f$.
- Kökler aynıysa iki düğüm aynı kümededir, farklıysa farklı kümededir. Birleştirmeden önce $d$'nin atası $f$, $b$'nin atası $c$ olduğundan farklı kümededirler; birleştirmeden sonra ikisinin de atası $f$ olduğundan aynı kümededirler.

Köke kadar çıkmak maliyeti azaltır. Yol sıkıştırma ile köke çıkmak tek adıma iner: $c$'nin atası tek adımda $f$, $e$'nin atası tek adımda $f$ bulunur, dolayısıyla ikisi aynı kümededir. Başka bir ağaçta birinin atası A, diğerinin atası L olsaydı farklı kümelerde olurlardı. Yol sıkıştırma böylece bir elemanın ait olduğu kümenin sorgulanmasını (`FIND-SET`) hızlandırır.

Slaytta, $a$'dan $f$'ye uzanan zincir biçimli ağaç ile $a, b, c, d, e$ düğümlerinin hepsinin doğrudan $f$'ye bağlı olduğu düz ağaç yan yana gösterildi. $n$ `MAKE-SET` ve $f$ `FIND-SET` işlemi için en kötü durum süresi slaytta şöyleydi (ekrandan, 00:25:00):

$$\Theta\left(n + f\left(1 + \log_{2 + f/n} n\right)\right)$$

`FIND-SET` hızlanınca `UNION` da hızlanır. Hoca bunu görsel olarak gösterdi: bir kümede A, B, C, D, diğerinde E, F, G düğümleri olsun ve iki küme D ile E üzerinden birleştirilsin. Normalde diğer ağaç D'nin altına bağlanır; yol sıkıştırmayla ise E, G ve F doğrudan yeni kökün çocukları olur ve köke tek adımda erişilir. Hoca, bu konunun algoritmik ayrıntılarının veri yapıları dersinde anlatılacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Standart yol sıkıştırma, birleştirme sırasında değil `FIND-SET` sırasında yapılır: köke çıkılırken yol üzerindeki her düğümün ebeveyni doğrudan kök yapılır. Birleştirmede yalnız iki kök birbirine bağlanır; diğer düğümler daha sonraki `FIND-SET` çağrılarında köke bağlanır.

## 4. Dijkstra Algoritması ve Öncelikli Kuyruk

Hoca, sıradaki konu olarak Dijkstra algoritmasına geçti. Prim algoritması kuyruk mantığıyla düşünülebilirken Dijkstra algoritması öncelikli kuyrukla (priority queue) çalışır. Öncelikli kuyrukta bir eleman kuyruğun sonuna eklenmez; sayısal değerine ya da önceliğine göre araya girebilir. Gerçek hayattan benzetme: hastanede önceliği olan yaşlı bir kişinin sıranın önüne alınması. Bu kuyruk modeli dizilerle kurulabilir, ama birazdan görüleceği gibi maliyeti kötüdür; onun yerine heap yapısı kullanılır.

### 4.1 Tahtadaki örnek

Hoca, ekranda altı düğümlü bir graf çizdi (ekrandan, 00:30:00 ve 00:35:00). Kenar ağırlıkları ders sırasında birkaç kez değiştirildi; son hali şöyleydi:

| Kenar | Ağırlık |
|---|---|
| A-B | 3 |
| A-C | 6 |
| A-D | 4 (önce 5 yazılmıştı) |
| B-C | 2 |
| B-E | 2 |
| B-F | 4 |
| D-C | 8 |
| D-E | 4 |
| E-F | 4 |

Başlangıç A'dır. Tablonun satırları düğümler, sütunları adımlardır; her hücrede uzaklık ve hangi düğüm üzerinden gelindiği yazılır (ekrandan, 00:35:00).

1. Başlangıçta A'dan A'ya uzaklık 0, diğer bütün düğümlere $\infty$.
2. A'dan gidilebilenler: B'ye 3 (A üzerinden, "3A"), C'ye 6 ("6A"), D'ye 4 ("4A"). E ve F'ye gidilemez, $\infty$ kalır.
3. Hangi düğüm seçilir? Bir öğrenci en kısa olan 3 ile B'yi seçeceğini söyledi; doğrudur. B üzerinden gidilebilenlere bakılır:
   - F: $3 + 4 = 7$; önceden $\infty$ idi, "7B" olur.
   - E: $3 + 2 = 5$; önceden $\infty$ idi, "5B" olur.
   - C: $3 + 2 = 5$; önceden 6 idi, daha iyisi bulunduğu için "5B" olur.
4. Sıradaki seçim, şu ana kadar keşfedilip seçilmemiş bütün düğümler arasından yapılır: C 5, D 4, E 5, F 7. Bir öğrenci D'yi (4) seçtiğini, çünkü seçilmeyenler arasında en kısanın o olduğunu söyledi. D üzerinden:
   - C: $4 + 8 = 12$; zaten 5 bilindiği için güncellenmez.
   - E: $4 + 4 = 8$ ("8D"); zaten 5 bilindiği için güncellenmez.
5. Sonra 5 uzaklıklı C ya da E seçilir. Hangisinin önce seçildiği fark etmez.
6. En son F (7) seçilir.

Sonuç uzaklıklar: A 0, B 3, D 4, C 5, E 5, F 7 (python ile kontrol edildi).

"Seçilmeyenler arasında en kısayı geriye dönüp bulmak" aslında bir öncelikli kuyruk tutmak demektir. Kuyruk şöyle işler: başta A kuyruğun başındadır (maliyet 0). A'dan B 3, D 4, C 6 bulunur ve küçükten büyüğe yerleşir. B'den keşfedilenlerle C'nin değeri 5'e güncellenir, E 5 ve F 7 eklenir. Kuyruğun başında artık D vardır, D'den gidilenlere bakılır. Matrisle de, başka bir yöntemle de çözülse böyle bir kuyruk yapısı kullanmak gerekir. Algoritma açgözlüdür (greedy): kuyruğun başında en küçük hangisiyse o alınır. Kuyruk boşalana ve bütün düğümler gezilene kadar devam edilir.

> **Hocanın vurgusu:** Dijkstra yapmak isterken BFS ya da Prim mantığıyla ilerleyip bulunan ilk çözümü gerçek çözüm kabul etmek yanlıştır; tablo bütün düğümler seçilene kadar doldurulmalıdır. Dijkstra, ulaşılabilecek bütün durumları kontrol ederek kesin sonucu garanti eder, yerel minimuma takılmaz.

### 4.2 Hedefe ilk ulaşınca durulabilir mi?

**Soru:** Amaç E'ye varmaksa, E'yi seçince işlem bitirilemez mi?

**Cevap:** Bitirilemez. Amaç E'ye varmak değil, E'ye en kısa yoldan varmaktır. Bunun için bütün olası durumlar dikkate alınmalı, bilinen yollardan daha kısa bir yol bulunursa o yol alınmalıdır. Hedefe ilk varıldığında durmak BFS ya da DFS yapmak demektir; bu bir kör arama algoritmasıdır ve E'nin daha kısa bir yolla güncellenemeyeceğini garanti etmez. Düz kuyruk mantığıyla çalışmak yerel minimuma takılmaktır; daha kısa bir yol varken daha uzun yoldan çözüme ulaşılabilir. Küçük bir grafta bunu görmek zor olsa da ders notundaki grafta bu durum görülür.

## 5. Öncelikli Kuyruğu Dizi ile Kurmanın Maliyeti

Hoca, öncelikli kuyruğu bir dizi üzerinden anlattı (ekrandan, 00:40:00). Diziye sırayla 8, 3, 6, 5, 7, 4 elemanları eklenecek ve dizi her an küçükten büyüğe sıralı kalacak:

- 8 eklenir: $[8]$
- 3 eklenir: $[3, 8]$
- 6 eklenir: $[3, 6, 8]$
- 5 eklenir: $[3, 5, 6, 8]$

En küçük eleman sürekli başta olur ve sıra bozulmaz; bu bir öncelikli kuyruktur. Bunu yapmanın iki naif yolu vardır.

**Birinci yol: sona ekle, sırala.** Eleman dizinin sonuna eklenir ve dizi sıralanır. Sıralamanın maliyeti en iyi ihtimalle $O(n \log n)$'dir. Bu her eklemede yapılırsa $n$ eleman için toplam $n \cdot n\log n = O(n^2 \log n)$ olur. Bu çok kötü bir algoritmadır.

**İkinci yol: yerini bul, araya yerleştir.** Örneğin 3 ve 8 varken 6 eklenecekse önce 6'nın yeri aranır (3 ile 8 arası), sonra 8 bir kaydırılır ve 6 araya yerleştirilir. Yer aramak en fazla $n$, kaydırmak en fazla $n$ işlemdir; kabaca tek ekleme $O(n)$'dir. Bu $n$ kez yapılınca $O(n^2)$ olur.

**Soru:** $n^2$ mi büyüktür, $n^2 \log n$ mi?

**Cevap:** $n^2 \log n$ daha büyüktür. Yani $n^2 < n^2 \log n$. Her seferinde diziyi baştan sıralamak yerine elemanı yerine yerleştirmek daha iyidir. Ama $n^2$ de hâlâ çok fazladır.

Geleneksel kuyrukta eleman kuyruğun başından çıkarılır, sonuna eklenir. Öncelikli kuyrukta ise gelen elemanın (örneğin 47) yeri bulunur, oraya eklenir ve kuyruğun düzeni korunur.

> **Ders sonrası not:** Hoca konuşmanın bir yerinde "merge sort kullanırsan $n^2$, insertion sort kullanırsan $n^3$" dedi. Doğrusu: her eklemeden sonra merge sort ile sıralamak tek seferde $O(n\log n)$, $n$ eklemede $O(n^2 \log n)$; insertion ya da selection sort ile sıralamak tek seferde $O(n^2)$, $n$ eklemede $O(n^3)$ eder. Hocanın vardığı sıralama ($n\log n < n^2 < n^2\log n$, en kötüsü $n^3$) değişmez.

## 6. Heap Yapısı

### 6.1 Tam ikili ağaç

Heap bir veri yapısıdır ve bir ağaçtır; özellikle tam ikili ağaçtır (complete binary tree). Ağaçların dengeli olanı, dengesiz olanı, ikili arama ağacı gibi türleri vardı. Hoca ekranda iki ağaç karşılaştırdı: biri ikili ağaçtı ama tam değildi (üstü çizildi), diğeri tam ikili ağaçtı (ekrandan, 00:45:00). Tam ikili ağaçta elemanlar seviyeleri bozmadan eklenir: ağacın son seviyesi dışındaki her seviyede bütün düğüm yerleri doludur. Yeni eleman, son seviyede soldan sağa ilk boş yere gelir. Örneğin 4 elemanlı bir ağaçta dördüncü eleman herhangi bir yere değil, mutlaka bir sonraki boş yere konur; beşinci eleman da onun yanına gelir.

### 6.2 Max-heap ve min-heap

Heap'in bir kuralı daha vardır. Bir düğüme A, çocuklarına B ve C denirse (ve bu bütün alt ağaçlar için geçerliyse):

- Max-heap: $A > B$ ve $A > C$. Her düğüm altındaki bütün elemanlardan büyüktür.
- Min-heap: $A < B$ ve $A < C$. Her düğüm altındaki bütün elemanlardan küçüktür.

Hangisi olursa olsun ortak özellik ağacın tam dolu olmasıdır. Max-heap'te en tepedeki eleman en büyüktür, iki çocuğu ondan küçüktür, onların çocukları da onlardan küçüktür. Bu sayede 8, 3, 6, 5, 7, 4 örneğindeki elemanlar eklendiğinde oluşan ağaç bir öncelikli kuyruk olur. Eleman ekleme, silme ve ağacın yeniden düzenlenmesi $O(\log n)$ sürer; bu $n$ kez yapılınca $O(n \log n)$ olur. Ekranda sıralama şöyle yazıldı (ekrandan, 00:45:00):

$$N \log N < N^2 < N^2 \log N$$

Heap'in derinliği dengelidir: yeni eleman her zaman son seviyenin ilk boş yerine geldiğinden ağaç dengeli kalır.

### 6.3 Heapsort

Heap sıralama için de kullanılabilir, ama asıl kullanım alanı öncelikli kuyruktur. Sıralamada ağaç kurulur, kök her seferinde koparılır. Kökte daima en büyük (ya da en küçük) eleman vardır. Kök koparıldığında ağaç kendini yeniden düzenler; kök koparıla koparıla ağaçta eleman kalmaz. Heapsort algoritması da $O(n \log n)$ karmaşıklıkla çalışır.

Heap işlemleri genel olarak şunlardır: ağaca eleman eklemek, ağaçtan eleman çıkarmak, tepedeki elemana bakmak ve ağacı yeniden düzenlemek.

> **Ders sonrası not:** Hoca heapsort'u anlatırken "ağacı oluşturmak $\log n$" dedi. $\log n$, tek bir eklemenin maliyetidir; $n$ elemanla heap'i tek tek ekleyerek kurmak $O(n \log n)$, alttan yukarı kurma (build-heap) yöntemiyle $O(n)$ sürer. Heapsort'un toplam maliyeti $O(n\log n)$'dir.

### 6.4 Dizi ile gösterim

Heap illa C'deki yapılar (struct) ve işaretçili ağaçlarla kurulmak zorunda değildir; dizilerle de kurulabilir. İkili ağaçlarda görüldüğü gibi, indislerin 1'den başladığı kabul edilirse (ekrandan, 00:50:00):

$$\text{Parent}(i) = \lfloor i/2 \rfloor, \qquad \text{Left\_child}(p) = 2p, \qquad \text{Right\_child}(p) = 2p + 1$$

Slayttaki min-heap ve dizi gösterimi:

| İndis | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Değer | boş | 7 | 18 | 9 | 19 | 35 | 14 | 10 | 28 | 39 | 36 | 43 | 16 | 17 |

Slayttaki hesap: $\text{Parent}(5) = 5/2 = 2$, $\text{Left}(5) = 2 \cdot 5 = 10$, $\text{Right}(5) = 2 \cdot 5 + 1 = 11$. Yani 5. indisteki 35'in sol çocuğu 36, sağ çocuğu 43, ebeveyni 18'dir. Hoca ayrıca 8. düğümün ebeveyninin $8/2 = 4$ olduğunu gösterdi. Ağaç tam ikili ağaç olduğu için bütün yerler doludur ve dizi çok verimli kullanılır.

Tam olmayan bir ağaçta durum farklıdır. Hoca, 1, 2, 5 ve 10 numaralı konumlarda eleman bulunan dengesiz bir ağaç çizdi; bunun dizisi 15 elemana kadar uzar ve araları boş (0) elemanlarla dolar (ekrandan, 00:50:00). Heap'te böyle bir sorun yoktur.

Bu bir min-heap'tir ve kurala uyar: 7, 18'den ve 9'dan küçüktür; 9, 14'ten ve 10'dan küçüktür; 19, 28'den ve 39'dan küçüktür (python ile bütün ebeveyn-çocuk çiftleri kontrol edildi). Dizi sıralı değildir, ama baştaki eleman en küçük elemandır ve her düğümün çocukları kendisinden büyüktür. Dijkstra'da kuyruğa yeni bir eleman eklendiğinde eleman ilgili yere gelir ve yapı korunur.

Örneğin bu heap'e 8 eklenirse min-heap yapısı bozulur: 7, 9'dan küçük, 9, 10'dan küçük ama 10, 8'den küçük değildir. Bu yüzden 8, heap kuralı bozulmayacak bir konuma yerleştirilir. Bu yeri bulma işlemi $O(\log n)$ sürer; heap işlemlerinin $\log n$ maliyeti buradan gelir.

> **Ek bilgi (derste anlatılmadı):** Ekleme işleminde yeni eleman önce dizinin sonuna (son seviyenin ilk boş yerine) konur, sonra ebeveyninden küçük olduğu sürece ebeveyniyle yer değiştirerek yukarı taşınır (sift-up). Ağacın yüksekliği $\lfloor \log_2 n \rfloor$ olduğundan en fazla bu kadar yer değiştirme yapılır.

Hoca, öncelikli kuyruğun klasik dizi ile ya da heap ile kurulabileceğini, Fibonacci heap gibi daha gelişmiş yapılarla maliyetin daha da azaltılabildiğini söyledi. Bu yapının kullanıldığı yerlerden biri Dijkstra algoritmasıdır.

## 7. Dijkstra Görselleştirmesi

Hoca, bir web sitesindeki Dijkstra görselleştirme aracını açtı (ekrandan, 00:55:00). 12 köşeli (A'dan L'ye) bir grafta D'den başlandı. Görünen kenar ağırlıkları şöyleydi:

| Kenar | Ağırlık | Kenar | Ağırlık | Kenar | Ağırlık |
|---|---|---|---|---|---|
| A-B | 14 | D-H | 3 | G-I | 12 |
| A-D | 9 | D-J | 16 | G-L | 15 |
| A-E | 12 | E-F | 11 | H-I | 12 |
| B-C | 13 | E-H | 6 | H-J | 11 |
| B-E | 2 | E-I | 21 | H-K | 4 |
| B-F | 7 | F-G | 6 | I-K | 11 |
| C-F | 14 | F-I | 15 | I-L | 3 |
| C-G | 19 | D-E | 7 | J-K | 8 |
| | | | | K-L | 7 |

Anlatım şöyle ilerledi:

1. D'den gidilebilenler A, E, H ve J'dir; uzaklıkları $\infty$'dan sırasıyla 9, 7, 3 ve 16'ya iner.
2. İlk genişletilecek düğüm en küçük uzaklıklı H'dir (3).
3. H üzerinden K'ya $3 + 4 = 7$, I'ya $3 + 12 = 15$ ile gidilir. J için daha küçük bir maliyet bulunur ($3 + 11 = 14 < 16$), J güncellenir. E güncellenmez ($3 + 6 = 9 > 7$).
4. Sıradaki seçim 7 uzaklıklı K ya da E'dir.

Hoca bunun bir BFS olmadığını vurguladı: sürekli, şu ana kadar ulaşılanlar arasında en az maliyetli olan genişletilir. Aracın öncelikli kuyruk tablosu sonunda şöyleydi (ekrandan, 00:55:00):

| Düğüm | D | H | E | K | A | B | L | J | I | F | C | G |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Uzaklık | 0 | 3 | 7 | 7 | 9 | 9 | 14 | 14 | 15 | 16 | 22 | 22 |

Bu değerler yukarıdaki kenarlarla python'da Dijkstra çalıştırılarak doğrulandı. Hoca, matrisle çözülse bile farkında olmadan bir öncelikli kuyruk oluşturulduğunu, bu kuyruğun dizi yerine heap gibi bir yapıyla kurulursa daha az maliyetli olacağını söyledi.

Ekranda bütün yolların işaretlenmemiş olması, onların denenmediği anlamına gelmez. Örneğin E'den F'ye gidilirse $7 + 11 = 18$ bulunur; ama F'ye daha önce B üzerinden $9 + 7 = 16$ ile ulaşılmıştı. 18, 16'dan büyük olduğu için bu yol işaretlenmez. Benzer şekilde E'den H'ye $7 + 6 = 13$ bulunur, ama H'ye D'den 3 ile ulaşılmıştı; güncellenmez. Hoca bunun, önceki öğrenci sorusuyla çelişmediğini belirtti: yollar denenir ve hesaplanır, ama daha kısası önceden görüldüyse işaretlenmez.

Hoca, kullandığı slaytların bir ABD üniversitesinin (USC) CSCI 104 dersinin "Priority Queues / Heaps" sunumu ile Bilkent Üniversitesi CS 502 (Algorithms II) dersinin ayrık kümeler sunumu olduğunu, ayrıntıların veri yapıları dersinde çalışılacağını söyledi.

## 8. Sonlu Durum Makinelerine Giriş

### 8.1 CPU, bellek ve yol yapısı

Son konu sonlu durum makineleriydi (ekrandan, 01:00:00). Hoca önce üzerinde kod yazdığımız cihazı hatırlattı. Bir CPU vardır ve CPU'nun görevi komutları yürütmektir (instruction execution). Veriler yürütülmez, işlenir (data processing). CPU komutları yürüterek dolaylı yoldan veri işler. Örneğin `ADD A, B` komutunda A ve B veridir; CPU'nun görevi komutu algılayıp işlemi yapmaktır, A ile B'yi toplamak ise sizin hedefinizdir.

CPU tek başına işe yaramaz; bir belleğe (memory, RAM) ihtiyaç duyar. Aralarında üçlü bir yol (bus) yapısı vardır: adres yolu, veri yolu ve kontrol yolu. Çözülmek istenen programın algoritması RAM'e yüklenir, CPU komutları RAM'den tek tek alıp çalıştırır. RAM'in kapasitesi kadar, sonsuza yakın sayıda işlem tanımlanabilir (mutlak sonsuz değil). Toplama, çıkarma, çarpma, bölme ($+, -, *, /$) ve karşılaştırma ($==, <, >$) gibi işlemler istenen sayıda ve sırada kullanılabilir. Örneğin $x$ ve $y$ gibi iki değişkenle bu işlemler istenen sırada kullanılarak sonsuz farklı sonuca ulaşılabilir (ekrandan, 01:05:00).

### 8.2 Turnike örneği

Bazı problemler o kadar basittir ki pahalı bir CPU'ya, RAM'e, yol yapısına, hatta elektronik bir yapıya gerek yoktur; makine mekanik olarak bile tasarlanabilir. En güzel örnek metro istasyonlarındaki eski jetonlu turnikelerdir. Jetonun belli bir fiziksel özelliği vardır (üzerinde çizikler bulunur); hazneye düşen jeton bu özelliği sağlıyorsa, bir anahtarın kilidi açması gibi, turnike açılır.

- Turnike kapalıdır. Jeton atılınca açık duruma geçer.
- Turnikenin kolu itilip geçilince açık durumdan tekrar kapalı duruma geçer.

Yani iki durum (kapalı, açık) ve iki işlem (jeton atmak, geçmek) vardır. Program açısından bu, değeri 0 ya da 1 olan bir $D$ değişkeni ve onu kontrol eden iki işlem (örneğin alfa ve beta) demektir. Bu problemi çözmek için CPU almak, RAM almak ve program yazmak gerekmez; sonlu durum makinesi yeterlidir.

### 8.3 Sonlu durum ve sonsuz durum

"Durum" kelimesi İngilizce "state"ten gelir ve durumların sayısı sonludur. Genel amaçlı bir programda işlemleri istenen sayıda ve sırada kullanarak sonsuz sayıda duruma ulaşılabilir; sonlu durum makinesinde ise ulaşılacak durumların sayısı sonludur.

Sonlu durum makineleri özellikle dil modellerinde kullanılır. Burada kastedilen günlük hayatta konuşulan doğal diller (natural languages) değil, makinemsi biçimsel dillerdir (formal languages). Slayttaki özet şöyleydi (ekrandan, 01:05:00): sonlu durum makinesi sonlu sayıda duruma (state) sahip, verilen girişi bir durumdan diğer bir duruma ileten ve çıkış üretebilen bir yapıdır; kullanım alanları olarak konuşma tanıma ve herhangi bir dilin modellenmesi verilebilir.

### 8.4 Otomat örneği

Hoca, ürünü 30 TL olan bir otomatı örnek verdi. Elde 5, 10 ve 20 TL'lik paralar var (100 TL kabul edilmiyor). Toplamı 30 eden kombinasyonlar: 6 tane 5, 3 tane 10, bir 20 ile iki 5, bir 20 ile bir 10 vb. Sisteme ilk başta 5, 10 ya da 20 atılabilir. Örneğin 5 atıldıktan sonra 5, 10 ya da 20 eklenebilir; 5 ile 20 eklenirse toplam 25 olur, 5 daha eklenerek 30'a, yani kabul durumuna ulaşılır. 5 ile 10 eklendiyse (15) bundan sonra 5 ya da 10 eklenebilir ama 20 eklenemez, çünkü 30 aşılır. Böylece bizi sonlu bir duruma götüren, ağaç ya da graf gibi bir yapı oluşur; buna sonlu durum otomatı denir.

## 9. Sonlu Durum Makinesinin Tanımı

Bir sonlu durum makinesi şu altılıdan oluşur (ekrandan, 01:10:00):

$$M = (I, O, S, f, g, \sigma)$$

- $I$: giriş sembollerinin sonlu kümesi. Otomat örneğinde paralar, turnike örneğinde jeton.
- $O$: çıkış sembollerinin sonlu kümesi. Turnike yalnız geçişe izin verir; beş ürün satan bir otomatta ürünler çıkıştır.
- $S$: sonlu durumlar kümesi. Hoca bunu "durumlar arası geçiş" diye açıkladı: kapalı turnikeye jeton atılınca açılır. Açık turnikeye jeton atılamamalıdır; atılırsa buna yeni bir durum tanımlanabilir.
- $f: S \times I \to S$: gelecek durum fonksiyonu. Bir duruma bir giriş uygulandığında yeni durumu verir; bir tür kartezyen çarpım üzerinde tanımlıdır.
- $g: S \times I \to O$: çıkış fonksiyonu. Bazı çıkışlar kabul durumu olabilir; bazıları ret durumudur, istenmeyen bir yere gidilmiştir (çıkmaz son).
- $\sigma$: başlangıç durumu. Makine ilk açıldığında, örneğin sabah turnikeler sıfırlandığında, kapalı durumda olmalıdır.

### 9.1 Geçiş tablosu ve geçiş diyagramı

Slayttaki örnekte giriş kümesi $\{a, b\}$, çıkış kümesi $\{0, 1\}$ idi; başlangıç durumu $\sigma_0$'dı. Örneğin $\sigma_0$ durumundayken $a$ gelirse yine $\sigma_0$'da kalınır ve çıkış 0 olur; $b$ geldiğinde de yapılacak iş bellidir. $a$ ve $b$ dışında bir giriş yoktur, çünkü tanımlanmamıştır. <!-- BELİRSİZ: Bu örneğin tablosundaki bütün geçişler kareye girmedi; yalnız anlatılan geçiş aktarıldı. -->

Bu bilgilerin çizildiği şekle geçiş diyagramı (transition diagram) denir. Bazı diyagramlarda bir durum iç içe iki çemberle çizilir; bu kabul (accept) durumudur. Ayrıntılar sonraki dönemin hesaplama kuramı dersindedir.

### 9.2 Bir girdi dizisinin izlenmesi

Hoca, $S_0$-$S_3$ durumlu bir makinenin geçiş diyagramında bir girdi dizisini izledi. Girdi bir program ya da string değildir; makineye sırayla verilen fiziksel işlemlerdir (para atmak, kolu 1 ya da 0 konumuna getirmek gibi). Her geçişte okun yanındaki ikinci sembol çıkışı verir; çıkış örneğin bir LED lamba olabilir. Hoca önce bir adımı yanlış izledi, bir öğrencinin "$S_3$'e 1 gelince $S_0$'a gidilir" uyarısıyla düzeltti. Düzeltilmiş iz şöyleydi: 1 gelir, çıkış 0; 0 gelir, $S_1$'e gidilir, çıkış 0; 1 gelir, $S_2$'ye gidilir, çıkış 1; 0 gelir, $S_3$'e gidilir, çıkış 0; 1 gelir, $S_0$'a gidilir, çıkış 0. <!-- BELİRSİZ: Bu makinenin diyagramı karelere girmedi; girdi dizisi altyazıda "1 0 1 1 1" ve "1 0 1 0 1 1" olarak iki farklı biçimde geçiyor, iz yalnız anlatımdan aktarıldı. -->

Girdi iki şeyi etkiler: durum geçişini ve elde edilen çıkışı. İşin sonunda hangi durumda olunduğu da anlam taşıyabilir; örneğin $S_0$'da bitmek istenmeyen bir sonuç olabilir.

## 10. Sonlu Durum Makinesi Örnekleri

### 10.1 Diyagramdan işlemi bulmak: birim gecikme

Slayttaki soru: state diyagramı verilen işlem neyi gerçekleştirmektedir? (ekrandan, 01:15:00) Diyagram:

| Durum | Giriş 0 | Giriş 1 |
|---|---|---|
| $S_0$ (başlangıç) | $S_2$, çıkış 0 | $S_1$, çıkış 0 |
| $S_1$ | $S_2$, çıkış 1 | $S_1$, çıkış 1 |
| $S_2$ | $S_2$, çıkış 0 | $S_1$, çıkış 0 |

Bu makinede bellek yoktur, yalnız durumlar vardır; geçmişe yönelik bilgi tutulmaz. Hoca, makinenin ne yaptığını girdiler deneyerek bulmaya çalıştı:

- 1 verilir: çıkış 0. Bir 1 daha verilir: çıkış 1.
- 0 verilir: çıkış 0. Bir 0 daha: çıkış 0. Sonra 1: çıkış yine 0.

Hoca bunun bir kez sağa kaydırma (shift) yapan bir makine olduğunu söyledi. 0, 0, 1, 0 girdisi: çıkışlar 0, 0, 0, 1. 1, 0, 1, 0 girdisi: çıkışlar 0, 1, 0, 1. Bitler bir birim kaymıştır ve boşalan yer 0 ile beslenir (python ile kontrol edildi). Hoca bunu ikiye bölme benzeri bir işlem olarak da yorumladı.

> **Ek bilgi (derste anlatılmadı):** Bu makinenin her adımdaki çıkışı bir önceki giriş bitidir (ilk adımda 0). $S_1$ "son okunan bit 1", $S_2$ "son okunan bit 0" anlamına gelir. Bu yüzden makine bir birimlik gecikme elemanıdır; bitler en anlamlı basamaktan başlanarak verilirse bu, sağa bir kaydırmaya yani 2'ye tam bölmeye karşılık gelir.

> **Hocanın vurgusu:** Normalde sınavda işlem verilir ve makinenin çizilmesi istenir. Kaydırmanın mantığı bilindiği için makineyi tasarlamak kolaydır; diyagrama bakıp makinenin ne yaptığını anlamak daha zordur.

### 10.2 Seri toplayıcı

Hoca, iki sayıyı toplayan bir lojik devre gibi bunun sonlu durum makinesiyle de yapılabildiğini, sonlu durum makinesinin (flip-floplarla) toplama devresinden daha az maliyetli olabildiğini söyledi. Girişin tek bit olması gerekmez; "01" gibi iki bitlik bir giriş tek bir semboldür. Slayttaki soru: başlangıç durumu $S_0$ ise seri toplama yapan sonlu durum makinesi nasıl olur? (ekrandan, 01:20:00)

| Durum | 00 | 01 | 10 | 11 |
|---|---|---|---|---|
| $S_0$ (elde yok) | $S_0$, 0 | $S_0$, 1 | $S_0$, 1 | $S_1$, 0 |
| $S_1$ (elde var) | $S_0$, 1 | $S_1$, 0 | $S_1$, 0 | $S_1$, 1 |

Her adımda iki sayının aynı basamaktaki bitleri birlikte verilir ve en düşük basamaktan başlanır.

- $01 + 10$: Başlangıç $S_0$. İlk basamak çifti (1, 0) verilir, çıkış 1, $S_0$'da kalınır. İkinci basamak çifti (0, 1) verilir, çıkış 1, yine $S_0$. Sonuç $11$ (ekrandan, 01:20:00).
- $11 + 11$: Elle toplamada $1 + 1 = 0$, elde 1; sonra $1 + 1 + 1 = 1$, elde 1; sonuç $110$. Makinede ilk (1, 1) çiftiyle çıkış 0 ve $S_1$'e geçilir; ikinci (1, 1) çiftiyle çıkış 1 ve $S_1$'de kalınır. Çıkış basamakları sırasıyla 0 ve 1, yani $10$; kalan elde (taşma) bu makinede ayrıca gösterilmez (python ile kontrol edildi).

### 10.3 Arka arkaya üç 1 algılayan makine

Slayttaki soru: öyle bir FSM/SDM tasarlayınız ki, gönderilen mesaj içerisinde arka arkaya tekrar eden 3 tane 1 varsa "hata mesajı" olarak dışarıya 1 değerini versin (ekrandan, 01:25:00).

Hoca, sıfır ve bir düğmeleri olan basit bir elektrik devresi düşünmeyi önerdi ve tasarımı adım adım kurdu:

- $S_0$: başlangıç. 0 gelirse yeni bir bilgi yoktur, $S_0$'da kalınır, çıkış 0.
- $S_0$'da 1 gelirse bu yeni bir durumdur ve saklanmalıdır: $S_1$'e geçilir. Tek bir 1 hata için yetmez, çıkış 0.
- $S_1$'de ikinci bir 1 gelirse (üst üste iki 1) yeni bir durum: $S_2$, çıkış hâlâ 0. $S_1$'de 0 gelirse $S_0$'a dönülür.
- $S_2$'de bir 1 daha gelirse $S_2$'de kalınır ve çıkış 1 verilir. $S_2$'de 0 gelirse her şey başa döner: $S_0$, çıkış 0.

Makinenin geçmişi sayacak bir belleği yoktur; durum yalnız "son gelen ardışık 1 sayısı (en fazla 2)" bilgisini taşır. 0 geldiğinde $S_1$'e değil doğrudan başa dönülür.

Ekranda izlenen girdi 0111001111 idi (ekrandan, 01:25:00):

| Girdi | 0 | 1 | 1 | 1 | 0 | 0 | 1 | 1 | 1 | 1 |
|---|---|---|---|---|---|---|---|---|---|---|
| Sonraki durum | $S_0$ | $S_1$ | $S_2$ | $S_2$ | $S_0$ | $S_0$ | $S_1$ | $S_2$ | $S_2$ | $S_2$ |
| Çıkış | 0 | 0 | 0 | 1 | 0 | 0 | 0 | 0 | 1 | 1 |

Son dört 1'de çıkış iki kez 1 olur, çünkü örtüşen üçlüler (7.-9. ve 8.-10. bitler) ayrı ayrı algılanır (python ile kontrol edildi).

## 11. Bellekli Makineler

Otomatların bellekli ve belleksiz türleri vardır. Bellekten kastedilen yığıt (stack) yapısıdır. Bu otomatlardan yola çıkarak biçimsel diller tanımlanır; programlama dilleri ve derleyiciler de bunlarla tanımlanır. Şimdiye kadarki örneklerde girdi baştan sona akar ve geri dönüş yoktur.

Daha zor bir örnek: $a^k$, $k$ tane $a$'nın art arda gelmesidir ($a a a \dots$); $b^m$ de $m$ tane $b$'dir. $k, m$ doğal sayıdır, sıfır olabilir; bu yüzden boş string de kabul edilir. $a^k b^m$'yi tanıyan makine boş stringi, $a$'yı, $b$'yi, $ab$'yi, $abb$'yi, $aab$'yi, $aaabb$'yi tanır; ama $ba$ gibi bir şeyi tanımaz, çünkü önce $a$'lar, sonra $b$'ler gelmelidir. Bu, önceki örneklerden biraz daha kapsamlı bir makine gerektirir.

Daha da zoru $a^k b^m c^{k+m}$ dilidir ($k, m$ pozitif doğal sayı). Örneğin $abcc$, $abbccc$, $aabbcccc$ bu dildendir. Makine $a$'nın $k$ kez, $b$'nin $m$ kez tekrar ettiğini unutmamalı ve $c$'nin $k+m$ kez tekrar etmesi gerektiğini kontrol etmelidir. Bu bellekli bir yapıdır; bu tür yapılara yığıt otomatı (pushdown automata) ve Turing makinesi denir. Ayrıntılar hesaplama kuramı dersindedir.

> **Ders sonrası not:** Altyazıda hoca $aabb$ için $ccc$ dedi; $k = m = 2$ için $c$ sayısı $k + m = 4$ olmalıdır, yani doğru string $aabbcccc$'dir.

## Örnek Sorular

**Soru 1** (derste sözlü ve ekrandan, 00:29:39 ve 00:35:00). Kenarları A-B 3, A-C 6, A-D 4, B-C 2, B-E 2, B-F 4, D-C 8, D-E 4, E-F 4 olan grafta A'dan başlayarak Dijkstra algoritmasını uygulayınız. Her adımda hangi düğüm seçilir?

> **Çözüm:** Önce A (0). A'dan B 3, C 6, D 4. En küçük B seçilir; B üzerinden C 5, E 5, F 7 olur. Sonra D (4) seçilir; C için 12 ve E için 8 bulunur, güncelleme yok. Sonra C ve E (5, sıra fark etmez), en son F (7). Uzaklıklar: A 0, B 3, D 4, C 5, E 5, F 7 (Bölüm 4.1; python ile kontrol edildi).

**Soru 2** (derste sözlü, 00:35:28). Dijkstra'da amaç E'ye varmaksa, E seçildiği anda algoritma bitirilebilir mi?

> **Çözüm:** Derste verilen cevap: hayır. Amaç en kısa yoldur; hedefe ilk ulaşınca durmak kör arama (BFS/DFS) olur ve yerel minimuma takılabilir. Bütün durumlar dikkate alınmalıdır (Bölüm 4.2).

**Soru 3** (derste sözlü, 00:40:03). $n^2$ mi büyüktür, $n^2 \log n$ mi?

> **Çözüm:** $n^2 \log n$ büyüktür: $n \log n < n^2 < n^2 \log n$. Bu yüzden öncelikli kuyruk için araya yerleştirme ($O(n^2)$), her seferinde sıralamadan ($O(n^2\log n)$) iyidir; heap ($O(n \log n)$) en iyisidir.

**Soru 4** (ekrandan, 00:50:00). İndisleri 1'den başlayan 7, 18, 9, 19, 35, 14, 10, 28, 39, 36, 43, 16, 17 heap dizisinde 5. elemanın ebeveyni ve çocukları hangileridir?

> **Çözüm:** $\text{Parent}(5) = 2$ (18), $\text{Left}(5) = 10$ (36), $\text{Right}(5) = 11$ (43).

**Soru 5** (ekrandan, 01:15:00). Durumları $S_0$ (başlangıç), $S_1$, $S_2$ olan ve geçişleri Bölüm 10.1'deki tabloda verilen makine neyi gerçekleştirmektedir?

> **Çözüm:** Derste verilen cevap: bir birim sağa kaydırma. Her adımın çıkışı bir önceki giriş bitidir; 0010 için 0001, 1010 için 0101 üretir (python ile kontrol edildi).

**Soru 6** (ekrandan, 01:20:00). Başlangıç durumu $S_0$ ise seri toplama yapan sonlu durum makinesi nasıl olur?

> **Çözüm:** Slayttaki çözüm: $S_0$ (elde yok) ve $S_1$ (elde var) durumları; $S_0$'da 00/0, 01/1, 10/1 döngü, 11/0 ile $S_1$'e; $S_1$'de 01/0, 10/0, 11/1 döngü, 00/1 ile $S_0$'a. $01 + 10$ için çıkış $11$ (Bölüm 10.2).

**Soru 7** (ekrandan, 01:25:00). Öyle bir FSM/SDM tasarlayınız ki, gönderilen mesaj içerisinde arka arkaya tekrar eden 3 tane 1 varsa "hata mesajı" olarak dışarıya 1 değerini versin.

> **Çözüm:** Slayttaki çözüm: $S_0$'da 0,0 döngü ve 1,0 ile $S_1$; $S_1$'de 1,0 ile $S_2$, 0,0 ile $S_0$; $S_2$'de 1,1 döngü, 0,0 ile $S_0$. 0111001111 girdisi için çıkış 0001000011 (Bölüm 10.3; python ile kontrol edildi).

## Dersin Toparlaması

Bu derste önce minimum kapsayan ağaçlarda döngü kontrolü için kullanılan ayrık kümeler veri yapısı ve onun `MAKE-SET`, `UNION`, `FIND-SET` işlemleri görüldü. Bağlı bileşenleri bulan algoritma, dizi, bağlı liste ve ağaç ormanı gerçeklemeleri karşılaştırıldı; aynı kümede olma sorgusunun iki düğüm arasında yol arayarak değil köklere çıkarak yapıldığı, yol sıkıştırmanın da köke erişimi tek adıma indirdiği anlatıldı. Ardından Dijkstra algoritmasının öncelikli kuyrukla çalıştığı bir tahta örneği ve bir görselleştirme aracıyla gösterildi; öncelikli kuyruğun diziyle kurulmasının maliyeti ($O(n^2 \log n)$ ya da $O(n^2)$) heap ile kurulmasınınkiyle ($O(n\log n)$) karşılaştırıldı ve heap'in tam ikili ağaç yapısı ile dizi gösterimi incelendi.

Dersin son kısmında sonlu durum makineleri tanıtıldı: genel amaçlı CPU-RAM yapısına gerek duymayan basit problemler (turnike, otomat) için $M = (I, O, S, f, g, \sigma)$ altılısıyla tanımlanan makineler, birim gecikme, seri toplayıcı ve üç ardışık 1 algılayıcı örnekleriyle işlendi. Belleksiz makinelerin tanıyamadığı $a^k b^m c^{k+m}$ gibi dillerin yığıt otomatı ve Turing makinesi gerektirdiği, bu konuların ayrıntısının hesaplama kuramı dersinde, ayrık kümeler ve heap'in algoritmik ayrıntılarının ise veri yapıları dersinde görüleceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
