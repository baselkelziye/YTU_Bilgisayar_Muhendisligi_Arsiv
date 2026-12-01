# Ders 17 Genişletilmiş Notu: Dal ve Sınır ile Atama ve Sırt Çantası Problemleri, P, NP, NP-Tam ve NP-Zor Sınıfları, Geri İzleme ile Hamilton Çevrimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dal ve Sınır Yaklaşımının Tekrarı
- 2. Atama Problemi
- 3. Sırt Çantası Probleminin Dal ve Sınır ile Çözümü
- 4. P ve NP Problemleri
- 5. NP-Tam Problemler ve İndirgeme
- 6. NP-Zor Problemler ve Durma Problemi
- 7. Geri İzleme ile Hamilton Çevrimi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dal ve Sınır Yaklaşımının Tekrarı

Bu ders, bir önceki haftada başlanan dal ve sınır (branch and bound) yaklaşımının iki problem üzerinde uygulanmasıyla başladı; ardından P, NP, NP-tam ve NP-zor problem sınıfları anlatıldı.

Dal ve sınır, optimizasyon problemleri için kullanılır: amaç maksimizasyon ya da minimizasyondur. Bir amaç fonksiyonu (objective function) vardır ve bu fonksiyon belirli kısıtlara (constraints) bağlı olarak en iyi değere getirilmeye çalışılır. Bu tür problemlerde iki çözüm türünden söz edilir:

- **Uygun çözüm (feasible solution):** kısıtları sağlayan herhangi bir çözüm.
- **Optimal çözüm (optimal solution):** kısıtları ihlal etmeyen çözümler içinde en iyisi.

Yöntem bir durum uzayı ağacı (state space tree) kurar. Her düğüm için, o düğümün altında elde edilebilecek en iyi değerin bir sınırı hesaplanır. Minimizasyon probleminde bu bir alt sınırdır (lower bound), maksimizasyon probleminde bir üst sınırdır (upper bound). Ekranda kullanılan strateji "best-first branch and bound" olarak yazılmıştır (ekrandan, 00:30:00): her adımda açık yapraklar arasında sınırı en iyi olan düğüm dallandırılır.

> **Ders sonrası not:** Altyazıda bu strateji "breadth-first search" diye geçiyor (00:29:28); ekrandaki yazı "best-first"tür. Büyük olasılıkla Whisper hatası ya da sürçmedir.

## 2. Atama Problemi

### 2.1 Problemin tanımı

Dört kişi ve dört iş vardır. Her kişinin her işi yapma maliyeti bir matriste verilir. Her kişiye farklı bir iş atanarak toplam maliyetin en küçük olduğu eşleştirme aranır. Ekrandaki maliyet matrisi (ekrandan, 00:30:00):

| | İş 1 | İş 2 | İş 3 | İş 4 |
|---|---|---|---|---|
| Kişi a | 9 | 2 | 7 | 8 |
| Kişi b | 6 | 4 | 3 | 7 |
| Kişi c | 5 | 8 | 1 | 8 |
| Kişi d | 7 | 6 | 9 | 4 |

Hoca bu problemin dal ve sınır ile sıkça çözüldüğünü, ama daha iyi bir yöntem olarak Macar algoritmasının (Hungarian algorithm) bulunduğunu belirtti ve adını ekrana yazdı.

### 2.2 Başlangıç alt sınırı

Hiçbir kısıt olmasaydı, yani iki kişinin aynı işe atanması serbest olsaydı, her kişi için satırındaki en küçük maliyet seçilirdi: $a$ için 2, $b$ için 3, $c$ için 1, $d$ için 4. Bu, olabilecek en iyi sonuçtur ve kökün alt sınırı olarak yazılır:

$$lb = 2 + 3 + 1 + 4 = 10$$

### 2.3 Birinci seviye: $a$'ya iş atanması

Dört iş olduğu için kök dört kola ayrılır. Her kolda $a$'ya bir iş verilir; diğer kişiler için yalnız henüz atanmamış işler arasındaki en küçük değer alınır.

- $a\to1$: $a$'nın maliyeti 9; diğerleri 3, 1, 4. $lb = 9+3+1+4 = 17$.
- $a\to2$: $lb = 2+3+1+4 = 10$.
- $a\to3$: $a$'nın maliyeti 7. $b$ için 3. iş artık kullanılamaz, sıradaki en küçük değer 4 alınır; $c$ için 1 (3. iş) alınamaz, 5 alınır; $d$ için 4. $lb = 7+4+5+4 = 20$.
- $a\to4$: $a$'nın maliyeti 8; $b$ için 3, $c$ için 1; $d$ 4. işi alamadığı için 6. $lb = 8+3+1+6 = 18$.

> **Ders sonrası not:** Altyazıda $a\to4$ için sonuç "11" diye geçiyor (00:29:18); ekranda ve hesapta $18$'dir. Hoca da ilerleyen anlatımda (00:31:24) 18 dedi.

### 2.4 İkinci ve üçüncü seviye

Açık yapraklar içinde en küçük alt sınır 10'dur ($a\to2$). Diğer yapraklarla iş henüz bitmemiştir, onlar hâlâ birer seçenektir. $a\to2$ dallandırılır; $b$ için 1, 3 ve 4. işler kalır:

- $b\to1$: $2+6+1+4 = 13$.
- $b\to3$: $2+3+5+4 = 14$ (ara adım eklendi).
- $b\to4$: $2+7+1+7 = 17$ (ara adım eklendi).

En küçük değer 13 olduğu için $b\to1$ dallandırılır. Bu noktada $c$ için 3 ya da 4. iş kalmıştır ve $d$'nin işi kendiliğinden belirlenir (ekrandan, 00:30:00):

- $c\to3$, $d\to4$: maliyet $2+6+1+4 = 13$.
- $c\to4$, $d\to3$: maliyet $2+6+8+9 = 25$ (ekranda "inferior solution" olarak işaretlenmiş).

### 2.5 Budama ve sonuç

Elde tam bir çözüm (13) vardır. Geri dönüp diğer açık yapraklara bakılır:

- $b\to3$ yaprağının alt sınırı 14'tür; altına inilse görülebilecek en iyi değer 14 olur, 13'ten iyi değildir.
- $b\to4$ yaprağının alt sınırı 17'dir; budanır.
- Bir üst seviyede $a\to1$ (17), $a\to3$ (20) ve $a\to4$ (18) de 13'ten iyi olamayacağı için budanır.

Herhangi bir yaprağın alt sınırı 13'ün altında olsaydı, o "umut veren" (promising) yaprağın altına inmeye devam etmek gerekirdi. Optimal atama $a\to2$, $b\to1$, $c\to3$, $d\to4$; toplam maliyet $13$'tür.

Hoca, bu yaklaşımın yalnız kişi-iş eşleştirmesine değil, makine-iş, kişi-performans gibi eşleştirme problemlerine de uygulanabileceğini belirtti.

## 3. Sırt Çantası Probleminin Dal ve Sınır ile Çözümü

### 3.1 Problemin verileri

Sırt çantası (knapsack) problemi daha önce dinamik programlamayla, satırlarda eşyalar, sütunlarda ağırlıklar olan bir tabloyla çözülmüştü; tablonun sağ alt köşesi en yüksek değeri veriyordu. Problem bir maksimizasyon problemi olduğu için dal ve sınır tekniğine de çok uygundur.

Ekrandaki veriler (ekrandan, 00:35:00): çanta kapasitesi $W = 10$.

| Eşya | Ağırlık | Değer | Değer/Ağırlık |
|---|---|---|---|
| 1 | 4 | 40 | 10 |
| 2 | 7 | 42 | 6 |
| 3 | 5 | 25 | 5 |
| 4 | 3 | 12 | 4 |

Eşyalar burada birim değere göre sıralı verilmiştir. Karışık verilirse önce

$$\frac{v_1}{w_1} \ge \frac{v_2}{w_2} \ge \dots \ge \frac{v_n}{w_n}$$

olacak biçimde büyükten küçüğe sıralanmaları gerekir; yöntem bu sıraya dayanır.

> **Hocanın vurgusu:** Eşyalar karışık verilirse mutlaka değer/ağırlık oranına göre sıralanmalıdır, aksi hâlde üst sınır hesabı işe yaramaz.

### 3.2 Üst sınırın hesaplanması

Her düğümde, o ana kadar alınan eşyaların ağırlığı $w$ ve değeri $v$ tutulur. Üst sınır, kalan kapasitenin sıradaki (henüz kararı verilmemiş) en iyi birim değerli eşyayla doldurulabildiği varsayılarak hesaplanır:

$$ub = v + (W - w)\cdot \frac{v_{i+1}}{w_{i+1}}$$

Bu gerçekte mümkün olmayabilir; amaç, o dalda görülebilecek en iyi senaryonun sınırını bulmaktır.

### 3.3 Ağacın adım adım kurulması

Ekrandaki ağaç (ekrandan, 00:40:00), düğüm numaralarıyla:

```text
0: w=0, v=0, ub=100
├── 1 ile → 1: w=4, v=40, ub=76
│   ├── 2 ile → 3: w=11  (uygun değil)
│   └── 2 olmadan → 4: w=4, v=40, ub=70
│       ├── 3 ile → 5: w=9, v=65, ub=69
│       │   ├── 4 ile → 7: w=12  (uygun değil)
│       │   └── 4 olmadan → 8: w=9, v=65, değer=65  (çözüm)
│       └── 3 olmadan → 6: w=4, v=40, ub=64
└── 1 olmadan → 2: w=0, v=0, ub=60  (8. düğümden kötü)
```

- **Kök (0):** Hiç eşya yokken, kısıt olmasaydı 1. eşyadan 10 birim alınabilseydi değer $10 \cdot 10 = 100$ olurdu. Elde 1. eşyadan yalnız 4 birim olduğu için bu mümkün değildir, ama üst sınır $ub = 100$'dür.
- **Düğüm 1 (1 ile):** $w=4, v=40$. Kalan 6 birim, birim değeri 6 olan 2. eşyayla dolduruluyormuş gibi: $ub = 40 + 6\cdot6 = 76$.
- **Düğüm 2 (1 olmadan):** $w=0, v=0$. 10 birimin tamamı birim değeri 6 olan 2. eşyayla: $ub = 10\cdot6 = 60$.
- 76 > 60 olduğu için düğüm 1 dallandırılır.
- **Düğüm 3 (2 ile):** $w = 4 + 7 = 11 > 10$; kısıt bozulur, düğüm uygun değildir.
- **Düğüm 4 (2 olmadan):** $w=4, v=40$; kalan 6 birim birim değeri 5 olan 3. eşyayla: $ub = 40 + 6\cdot5 = 70$.
- **Düğüm 5 (3 ile):** $w = 4+5 = 9$, $v = 40+25 = 65$; kalan 1 birim birim değeri 4 olan 4. eşyayla: $ub = 65 + 1\cdot4 = 69$.
- **Düğüm 6 (3 olmadan):** $w=4, v=40$; kalan 6 birim 4. eşyayla: $ub = 40 + 6\cdot4 = 64$.
- **Düğüm 7 (4 ile):** $w = 4+5+3 = 12 > 10$; uygun değil.
- **Düğüm 8 (4 olmadan):** $w=9$, $v=65$; bütün eşyalar için karar verilmiştir, değer 65'tir.

### 3.4 Budama ve sonuç

65 değeri bulunduktan sonra açık yapraklara bakılır. Düğüm 6'nın üst sınırı 64'tür; altına inilse en fazla 64 görülebilir, 65'ten büyük olmadığı için gerek yoktur. Uygun olmayan düğümler zaten elenmiştir. Düğüm 2'nin üst sınırı 60'tır; o da 65'ten büyük olamayacağı için budanır (ekranda "inferior to node 8").

En iyi seçim 1. ve 3. eşyalardır: toplam ağırlık 9, toplam değer 65. Karşılaştırma için 2. ve 4. eşyalar alınsaydı ağırlık $7+3 = 10$ ile kapasite tam dolardı, ama değer yalnız $42+12 = 54$ olurdu. Problem hem dinamik programlamayla hem de dal ve sınır tekniğiyle çözülebilir.

### 3.5 Soru-cevaplar

**Soru:** 5. düğümde değer 65'e ulaşmıştır. Bundan sonra üst sınırı 60 olan 2. düğüme bakmaya gerek olmadığı hemen anlaşılabilir mi, 8. düğüme kadar inmek şart mı?

**Cevap:** Hoca önce 8. düğüme inmenin gerektiğini, çünkü 5. düğümdeki 69'un yalnız bir üst sınır olduğunu söyledi. Soru netleşince (5. düğümde gerçekleşmiş değerin zaten 65 olduğu) bu örnek için öğrencinin haklı olduğunu kabul etti: elde 65 değerli uygun bir durum varken üst sınırı 60 olan düğümün peşine düşmenin anlamı yoktur. Önceki minimizasyon örneğinde alt sınır üzerinden ilerlendiğini, genel yaklaşımın sınırları kullanmak olduğunu, ama eldeki gerçek değeri de kullanacak bir algoritma tasarımının daha uygun olacağını ekledi.

**Soru:** 2. düğümde üst sınır neden 60?

**Cevap:** Kökte 1. eşyadan 10 birim alınabilseydi 100 olacağı söylenmişti. 1. eşya alınmadan ilerlendiğinde, en yüksek birim değere sahip eşya 2. eşyadır (birim değeri 6). Mümkün olmasa da en iyi senaryo olarak 10 birimin tamamı ondan alınsaydı $6 \cdot 10 = 60$ olurdu.

## 4. P ve NP Problemleri

### 4.1 Polinom zaman

Bilgisayar bilimlerindeki problemler polinom (P), belirlenimsiz polinom (non-deterministic polynomial, NP), NP-tam (NP-complete) ve NP-zor (NP-hard) olarak kategorilere ayrılır. Ekrandaki başlık "P, NP, NP-complete, NP-Hard"dır (ekrandan, 00:45:00).

Bir problem polinom zamanda çözülebiliyorsa polinom problemdir. Bugüne kadar görülen karmaşıklıkların çoğu ($n$, $\log n$, $n \log n$, $n^2$, $n^3$) polinomdur; $n^4$, $n^5$ de teknik olarak polinomdur. Genel olarak $O(c \cdot n^k)$ biçimindeki, $c > 0$ ve $k$ sabit olan karmaşıklıklar polinomdur. Tersine, sabitin üssünde $n$ olduğunda ($2^n$, $3^n$), ya da $n^n$, $n!$ gibi değerlerde, $n$ büyüdükçe en hızlı işlemcilerle bile çözüm yüzlerce, binlerce yıl sürebilir.

Ekrandaki tanımlar (ekrandan, 00:45:00):

- **Tanım 1:** Bir algoritmanın en kötü durum zaman verimliliği $O(p(n))$ sınıfındaysa, burada $p(n)$ problemin girdi boyutu $n$'nin bir polinomuysa, algoritma problemi polinom zamanda çözer denir. Polinom zamanda çözülebilen problemler "tractable", polinom zamanda çözülemeyenler "intractable" olarak adlandırılır.
- **Tanım 2:** P sınıfı, (deterministik) bir algoritmayla polinom zamanda çözülebilen karar problemlerinin sınıfıdır. Bu sınıfa polinom denir.

Polinom zamanda çözülebilmek, problemin deterministik bir algoritmayla çözülebildiğini, yani her seferinde aynı sonucun alındığını da gösterir. Polinom problem örnekleri olarak ikili arama, doğrusal arama ve en kısa yol problemi anıldı.

Hoca "kolay, orta, zor" benzetmesiyle bir küme çizimi gösterdi: polinom problemler daha kolay çözülen, karmaşıklık düzeyi düşük problemlerdir; NP problemlerin karmaşıklık düzeyi daha yüksektir.

### 4.2 NP problemleri

Hoca, polinom zamanda çözülemeyen problemlerin NP olarak adlandırıldığını söyledi ve örnek olarak gezgin satıcı problemini (traveling salesman problem) verdi: bir satıcının bütün şehirlere uğramak koşuluyla en kısa yolu bulma problemi, $n$ çok büyük olduğunda kabul edilebilir sürede çözülemez.

> **Ders sonrası not:** Hoca NP'yi "polinom zamanda çözülemeyen problemler" diye tanıttı. Standart tanımda NP, bir çözüm adayının polinom zamanda doğrulanabildiği karar problemlerinin sınıfıdır ve P, NP'nin alt kümesidir. Polinom zamanda çözülemeyeceği düşünülen (P ≠ NP varsayımıyla) problemler NP-tam ve NP-zor problemlerdir.

Hoca NP problemlerinin asıl özelliğini şöyle verdi: NP problemler sonucu polinom zamanda üretemezler, ama verilen bir sonucu polinom zamanda doğrulayabilirler (verify).

Örnek olarak sudoku verildi: $9 \times 9$'luk bir sudoku için bilgisayarın olası çözümleri bulması mümkündür, ama problem $n \times n$'lik sudokuya genellendiğinde polinom zamanda çözülemez.

### 4.3 Graf boyama örneği

Graf boyamada (graph coloring) yan yana gelen (komşu) iki düğüm aynı renkte olmayacak biçimde grafı en az renkle boyamak istenir (ekrandan, 00:55:00). "Bu graf en az kaç renkle boyanır?" sorusunun cevabı polinom zamanda alınamaz. Hoca, "Bu graf 3 renkle boyanabilir mi?" ya da "2 renkle boyanabilir mi?" gibi evet/hayır sorularının cevabının polinom zamanda alınabileceğini söyledi. Yani evet/hayır sorusuna polinom zamanda cevap verilebilir; kesin çözüm (exact solution) istendiğinde ise verilemez. Aradaki temel fark budur.

> **Ders sonrası not:** "2 renkle boyanabilir mi?" sorusu polinom zamanda karar verilebilir (grafın iki parçalı olup olmadığına bakılır). "3 renkle boyanabilir mi?" sorusu ise NP-tamdır; polinom zamanda yapılabilen, verilen bir 3-boyamanın doğru olup olmadığını kontrol etmektir.

### 4.4 Belirlenimsiz algoritmanın iki aşaması

Belirlenimsiz (non-deterministic) bir algoritma iki aşamadan oluşur:

- **Tahmin aşaması (guessing stage):** problem için uygun, optimum bir sonuç bulunmaya çalışılır. Bütün seçenekler değerlendirildiğinde bu polinom sürede yapılamaz.
- **Doğrulama aşaması (verification stage):** verilen girdinin bir çözüm olup olmadığı sorusuna "evet" ya da "hayır" cevabı deterministik olarak polinom zamanda verilebilir.

Doğrulama sorusuna polinom zamanda cevap verilebiliyorsa problemin NP problemi olduğu söylenebilir.

<!-- BELİRSİZ: Hoca "Definition 3" ve tanım 4'ü ekrandan okudu (01:07:40 civarı), ancak bu tanımların metni elimdeki karelerde görünmüyor; burada yalnız sözlü anlatım aktarıldı. -->

## 5. NP-Tam Problemler ve İndirgeme

### 5.1 İndirgenebilirlik

NP-tam problemler indirgenebilir (reducible) problemler olarak da anılır (ekrandan, 00:55:00). Bir $L_1$ problemi bir $L_2$ problemine dönüştürülebiliyorsa ve $L_2$'nin NP-tam olduğu literatürde ispatlanmışsa, $L_1$ için de NP-tam ifadesi kullanılabilir.

Ekrandaki tanım (ekrandan, 01:00:00):

- **Tanım 5:** Bir $D_1$ karar problemi, $D_1$'in örneklerini $D_2$'nin örneklerine dönüştüren bir $t$ fonksiyonu varsa ve
  - $t$, $D_1$'in bütün "evet" örneklerini $D_2$'nin "evet" örneklerine, bütün "hayır" örneklerini $D_2$'nin "hayır" örneklerine götürüyorsa,
  - $t$ polinom zamanlı bir algoritmayla hesaplanabiliyorsa,

  $D_1$, $D_2$'ye polinom zamanda indirgenebilir denir.

Hoca bunu, bir karar probleminin bir fonksiyon aracılığıyla başka bir karar problemine dönüştürülmesi, eşlemelerin iki problemde de aynı evet/hayır cevabını vermesi ve fonksiyonun polinom zamanda çalışması diye özetledi.

### 5.2 NP-tamlık tanımı

Ekrandaki tanım (ekrandan, 01:10:00):

- **Tanım 6:** Bir $D$ karar problemi
  - NP sınıfına aitse ve
  - NP'deki her problem $D$'ye polinom zamanda indirgenebiliyorsa

  NP-tamdır.

Hoca, bir problemin NP olmasının onun NP-tam olduğunu göstermediğini, ama NP-tam olmasının onun NP problemi olduğunu gösterdiğini vurguladı. Ekrandaki "NP problems" çiziminde ortada bir NP-tam problem vardır ve kümedeki diğer problemlerden ona doğru oklar çizilmiştir.

<!-- BELİRSİZ: Hoca 01:09:33 civarında "etrafındaki diğer problemlerin hepsine dönüştürebilir olduğunu ortaya koyuyorsanız" dedi; ekrandaki okların yönü ve Tanım 6, diğer problemlerin NP-tam probleme indirgendiğini gösterir. -->

NP-tam olarak bilinen problemlere örnek olarak gezgin satıcı, sırt çantası ve graf boyama problemleri ekrana yazıldı (ekrandan, 00:55:00); bunlar diğer problemlere dönüştürülebildikleri için literatürde NP-tam olarak adlandırılır.

> **Ek bilgi (derste anlatılmadı):** Bu problemlerin NP-tam olan biçimleri karar sürümleridir: "uzunluğu en fazla $k$ olan bir tur var mı?", "değeri en az $k$ olan bir seçim var mı?", "graf $k$ renkle boyanabilir mi?" gibi. En iyi değeri isteyen optimizasyon sürümleri NP-zor olarak sınıflandırılır.

### 5.3 P = NP sorusu

Bu konu araştırıldığında "P, NP'ye eşit mi?" sorusuyla karşılaşılır; hoca bunu bu yüzyılın bir milyon dolarlık sorusu olarak andı. Henüz bir cevap yoktur; bu yüzden polinom ve belirlenimsiz polinom problemler aynı küme olarak sayılmaz. İspat için ciddi çaba vardır, ama literatürde kabul gören yaklaşım ikisinin ayrı değerlendirilmesidir. Ekrandaki küme çiziminde P, NP'nin içindedir; NP-tam bölge NP ile NP-zor kümesinin kesişimi olarak taranmıştır ve altında $P \ne NP$ yazılıdır (ekrandan, 01:10:00).

> **Ek bilgi (derste anlatılmadı):** Bu soru Clay Matematik Enstitüsü'nün 2000 yılında ilan ettiği, her biri bir milyon dolar ödüllü yedi "Milenyum Problemi"nden biridir. Ekrandaki çizim, büyük olasılıkla $P \ne NP$ varsayımı altındaki yaygın gösterimdir.

## 6. NP-Zor Problemler ve Durma Problemi

Hoca NP-zor problemleri, bu problemler içinde karşılığı henüz bulunamamış problemler olarak tanıttı ve örnek olarak durma problemini (halting problem) anlattı (ekrandan, 00:45:00: "Halting Problem (Undecidable)").

Bir program düşünülsün: bir A algoritması ve bir girdi ile besleniyor. Program verilen girdi değeri 1 ise duruyor, 0 ise çalışmaya devam ediyor. Program kendi kendine girdi olarak verildiğinde bir çelişki oluşur: kendi değerini aldığında durmuyor, ama ürettiği değer 1 olduğunda duruyor. Hoca bunu bir "tavuk-yumurta" ilişkisine benzetti: programın hangi girdide duracağı, kendisine verildiğinde durup durmayacağı kesin olarak ortaya konamaz.

Molanın ardından hoca konuyu toparladı: yazılacak bir programın, başka bir programın durup durmayacağını genel olarak bulması teknik olarak mümkün değildir, çünkü kendisinin de durup durmayacağı sorusu ortaya çıkar. Hangi koşulda, hangi girdiyle duracağı önceden bilinemez. Bu tür problemlere sonucu belirlenemeyen, karar verilemez (undecidable) problemler denir ve durma problemi literatürde NP-zor olarak anılır. Durma problemi çelişki içerir: ne polinom zamanda çözülebilir ne de evet/hayır biçimindeki doğrulama sorusuna cevap verilebilir.

> **Ders sonrası not:** Hoca NP-zoru "karşılığı henüz bulunamamış problemler" diye anlattı ve 01:10:00 civarında NP-zor bir problemin NP-tam olamayacağını söyler gibi oldu. Standart tanımda NP-zor, NP'deki her problemin polinom zamanda indirgenebildiği problemlerdir; NP'de olmaları gerekmez. NP-tam problemler NP-zor problemlerin NP içinde kalan kısmıdır (ekrandaki kesişim). Durma problemi NP-zordur ama NP'de olmadığı için NP-tam değildir.

> **Ek bilgi (derste anlatılmadı):** Durma probleminin karar verilemezliği büyük olasılıkla Turing'in 1936 tarihli çalışmasına dayanır. Kanıt, durmayı doğru tahmin eden bir program varsayılıp, bu programın tersini yapan bir programın kendine uygulanmasıyla çelişki elde edilmesidir.

## 7. Geri İzleme ile Hamilton Çevrimi

Bir önceki hafta anlatılan geri izleme (backtracking) konusuna kısaca dönüldü. Geri izleme, budamalı derinlik öncelikli aramadır (DFS with pruning) (ekrandan, 01:15:00).

Geri izlemenin örneklerinden biri Hamilton çevrimidir (Hamiltonian cycle/circle): bir graftaki bütün düğümleri dolaşarak yine başlangıç düğümüne dönülebilen bir yol var mı sorusu.

Ekrandaki grafta düğümler A, B, C, D, E, F, G'dir. Görünen kenarlar (ekrandan, 01:15:00): A–C, A–G, B–C, B–E, C–D, C–G, D–E, D–F, F–G. Hoca anlatım sırasında bir bağlantı ekleyerek grafı düzeltti.

<!-- BELİRSİZ: C–G kenarı karede yalnız kırmızı kalemle görünüyor; hocanın anlatım sırasında eklediği bağlantı büyük olasılıkla budur. -->

A'dan başlayıp C'ye, C'den B'ye, B'den E'ye, E'den D'ye, D'den F'ye, F'den G'ye ve en sonunda A'ya dönüldüğünde bütün düğümlere uğrayan bir çevrim oluşur:

$$A \to C \to B \to E \to D \to F \to G \to A$$

Geri izlemede yine bir durum uzayı ağacı kurulur ve derinlik öncelikli aramayla her adımda devam edilebilecek bir seçenek olup olmadığına bakılır. Ekrandaki ağaç (ekrandan, 01:20:00):

```text
A
└── C
    ├── B → E → D → F → G → A   (bütün düğümler dolaşıldı: Hamilton çevrimi)
    └── D → F → G → A   ✗       (B ve E'ye uğranmadı)
```

A'dan C'ye, oradan D, F, G üzerinden A'ya dönülürse B ve E düğümlerine uğranmadığı için çevrim oluşmaz ve bu seçenek iptal edilir. B, E, D, F, G sırasıyla ilerleyip A'ya dönülünce çevrim bulunur.

> **Ders sonrası not:** Altyazıda düğüm adları birkaç yerde bozuk (ör. "D'den F'ye, G'ye", "B dilimine"); düğüm sırası ekrandaki ağaçtan alındı.

## Örnek Sorular

### Soru 1: Atama problemi (ekrandan, 00:30:00)

Maliyet matrisi $C$ (satırlar kişi $a$-$d$, sütunlar iş 1-4): $a: 9, 2, 7, 8$; $b: 6, 4, 3, 7$; $c: 5, 8, 1, 8$; $d: 7, 6, 9, 4$. Toplam maliyeti en küçük atamayı best-first dal ve sınır ile bulun.

> **Çözüm (derste verildi):** Kök $lb = 2+3+1+4 = 10$. Birinci seviye: $a\to1$: 17, $a\to2$: 10, $a\to3$: 20, $a\to4$: 18. $a\to2$ altında: $b\to1$: 13, $b\to3$: 14, $b\to4$: 17. $b\to1$ altında: $c\to3, d\to4$: 13; $c\to4, d\to3$: 25. Diğer yaprakların alt sınırı 13'ten küçük olmadığı için budanır. Optimal atama $a\to2, b\to1, c\to3, d\to4$, maliyet 13 (bütün permütasyonlar python ile denenerek doğrulandı).

### Soru 2: Sırt çantası problemi (ekrandan, 00:35:00 ve 00:40:00)

$W = 10$; eşyalar (ağırlık, değer): 1: (4, 40), 2: (7, 42), 3: (5, 25), 4: (3, 12). Problemi best-first dal ve sınır ile çözün.

> **Çözüm (derste verildi):** Üst sınır $ub = v + (W-w)\cdot(v_{i+1}/w_{i+1})$. Kök 100; 1 ile 76, 1 olmadan 60; 1 ve 2 ile $w=11$ (uygun değil); 1 var 2 yok 70; 3 ile $w=9, v=65, ub=69$; 3 olmadan 64; 4 ile $w=12$ (uygun değil); 4 olmadan $w=9, v=65$. Açık yapraklar (64, 60) budanır. En iyi seçim {1, 3}, değer 65 (python ile bütün alt kümeler denenerek doğrulandı).

### Soru 3: 2. düğümün üst sınırı (derste sözlü, 00:42:41)

Sırt çantası ağacında 1. eşya alınmadığında üst sınır neden 60'tır?

> **Çözüm (derste verildi):** 1. eşya alınmazsa en yüksek birim değerli eşya 2. eşyadır (6). En iyi senaryoda 10 birimin tamamı ondan alınsaydı $10 \cdot 6 = 60$ olurdu.

### Soru 4: Polinom problem (derste sözlü, 00:44:03)

Polinom problem ne demektir?

> **Çözüm (derste verildi):** Polinom zamanda, yani $O(n^k)$ ($k$ sabit) karmaşıklıkla çözülebilen problemdir; $n$, $\log n$, $n \log n$, $n^2$, $n^3$ gibi.

### Soru 5: Üstel karmaşıklıklı problem örneği (derste sözlü, 00:46:05)

Bugüne kadar görülenler arasında $2^n$ gibi üstel karmaşıklıklı, polinom zamanda çözülemeyen bir problem örneği verin.

> **Çözüm (derste verildi):** Bir öğrenci "brute force" dedi. Hoca bunun bir yaklaşımın genel adı olduğunu, bu algoritmalar içinden bir örnek olarak gezgin satıcı problemini verdi: bütün şehirlere uğrayan en kısa turu bulmak, $n$ büyüdükçe kabul edilebilir sürede çözülemez.

### Soru 6: Hamilton çevrimi (ekrandan, 01:15:00 ve 01:20:00)

Kenarları A–C, A–G, B–C, B–E, C–D, C–G, D–E, D–F, F–G olan grafta A'dan başlayan bir Hamilton çevrimini geri izleme ile bulun.

> **Çözüm (derste verildi):** A → C dalında önce D seçilirse D → F → G → A ile başa dönülür ama B ve E dolaşılmamıştır, dal elenir. B seçilirse B → E → D → F → G → A ile bütün düğümler dolaşılır: $A, C, B, E, D, F, G, A$ (python ile kenarlar kontrol edildi).

## Dersin Toparlaması

Bu derste dal ve sınır yaklaşımı iki klasik problem üzerinde uygulandı. Minimizasyon problemi olan atama probleminde her düğüm için atanmamış kişilerin kalan en küçük maliyetleriyle bir alt sınır hesaplandı ve best-first stratejiyle optimal atama (maliyet 13) bulundu. Maksimizasyon problemi olan sırt çantası probleminde eşyalar birim değere göre sıralandı, kalan kapasiteyi sıradaki en iyi birim değerle dolduran bir üst sınır kullanıldı ve en iyi seçim (1. ve 3. eşyalar, değer 65) elde edildi. Her iki örnekte de sınırı eldeki en iyi çözümden iyi olmayan dallar budandı.

İkinci kısımda problemlerin karmaşıklık sınıfları anlatıldı: polinom zamanda çözülebilen P sınıfı, çözümü polinom zamanda doğrulanabilen NP sınıfı, indirgeme kavramı ile NP-tam problemler (gezgin satıcı, sırt çantası, graf boyama) ve karar verilemez durma problemi üzerinden NP-zor problemler. Açık bir problem olan $P = NP$ sorusu anıldı. Son olarak geri izleme konusuna dönülerek bir grafta Hamilton çevrimi budamalı derinlik öncelikli aramayla bulundu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
