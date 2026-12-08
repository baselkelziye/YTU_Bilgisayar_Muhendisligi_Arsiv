# Ders 11 Genişletilmiş Notu: Birliktelik Kuralları, Apriori Algoritması ve Öneri Sistemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Birliktelik kuralları ve market sepeti analizi
- 2. Temel kavramlar: itemset, support, confidence, strong rule
- 3. Birliktelik kuralı çıkarmanın iki aşaması
- 4. Apriori algoritması ve adım adım örnek
- 5. Large itemset'lerden kural üretme
- 6. Itemset lattice diyagramı: Apriori ne kadar sayma kazandırır?
- 7. Öneri sistemlerine giriş
- 8. Content-based öneri
- 9. Collaborative filtering
- Örnek Sorular

## 1. Birliktelik Kuralları ve Market Sepeti Analizi

Dersin ilk konusu birliktelik kurallarıdır (association rules). Konunun en bilinen hikâyesi, bebek bezi ile biranın aynı sepette sık görüldüğü iddiasıdır; hoca bunun bir şehir efsanesi olabileceğini, böyle bir araştırmanın gerçekte bulunmadığının da söylendiğini belirtti. Asıl soru, iki farklı ürünün neden bir arada satıldığı ve bu bilginin bir mağaza için neden önemli olduğudur.

Birliktelik kuralları veri madenciliğinde eğiticisiz (unsupervised) bir yöntemdir: elimizde etiketli veri yoktur. Yapılan iş, alışveriş sepetlerinde bir arada sıkça görülen ikili, üçlü ürün gruplarını bulmak ve bunlardan "şu iki ürünü alanlar bunu da alıyor" ya da "bu ürünü alanlar şunu da alıyor" biçiminde kurallar üretmektir.

Bu alanda çok büyük miktarda veri birikir. Market sepetlerine konan ürünler çok çeşitlidir, ürün ve müşteri sayısı çok fazladır; bu yüzden ortak ürün gruplarını bulmak kolay bir iş değildir ve hızlı çalışan, optimize yöntem arayışı sürer. Hoca bunu ders boyunca sık sık hatırlattı: derste dört beş transaction'lık örnekler kullanıldığı için yöntemler kolay görünür, ama asıl mesele bunun çok sayıda transaction için nasıl hızlandırılacağıdır.

Slayttaki örnek tabloda beş transaction vardır (ekrandan, 00:25:00):

| TID | Items |
|---|---|
| 1 | {Bread, Milk} |
| 2 | {Bread, Diapers, Beer, Egg} |
| 3 | {Milk, Diapers, Beer, Cola} |
| 4 | {Bread, Milk, Diapers, Beer} |
| 5 | {Bread, Milk, Diapers, Cola} |

Her transaction, bir müşterinin bir market ziyaretinde aldığı ürünleri gösterir. Gerçekte ürünler marka ve ambalaja göre çok farklı kalemler olarak kayıtlıdır. Örneğin çay; toz çay, bardak poşet ya da demlik poşet olarak, farklı ambalajlarla satılır ve her biri ayrı ürün gibi etiketlenir. Analiz yalnız "çay" düzeyinde yapılacaksa, bunların hepsini kapsayan hiyerarşik bir ürün yapısının veri tabanında tutulması işi kolaylaştırır.

### 1.1 Madencilik ve ilginç kurallar

Veri madenciliğindeki "madencilik" (mining), çok büyük bir veri tabanında bizim için kıymetli olan bilgiyi aramaktır. Bulunan bilginin ilginç (interesting) olması da gerekir. Birliktelik kurallarında ilginç kural, mağaza yetkililerinin kendi deneyimleriyle göremeyeceği ilişkileri ortaya koyan kuraldır. Pek çok kural, o mağazada on yıldır çalışan bir satış yetkilisinin zaten ezbere bildiği kurallardır; aranan, bu bariz kuralların dışındaki örüntülerdir.

### 1.2 Market sepeti ve kullanım alanları

Slayttaki tanım: "Market basket is a collection of items purchased by a customer in a single transaction." Yani bir mağaza ziyaretinde müşterinin satın aldığı ürünlerin tamamı market sepetidir. Bu sepetlerin içinden, belli bir sayının üstünde tekrarlanan ikili, üçlü ürün gruplarının (set of items, itemset) bir arada görülme kuralları çıkarılmaya çalışılır.

Bu bilgi şuralarda kullanılır (ekrandan, 00:30:00):

- Mağaza reyon yerleşimi: Bir stratejiye göre sık birlikte satılan ürünler birbirine yakın konur. Başka bir stratejiye göre ise "bunu alan nasıl olsa diğerini de alır" düşüncesiyle olabildiğince uzak konur; böylece müşteri mağazada daha çok gezer ve gezerken daha fazla alışveriş yapar.
- Katalog ve web sayfası düzeni: E-ticaret sitelerinde seçilen bir kitap ya da CD'nin altında "bu ürünü alanlar bunları da aldı" önerileri görülür. Bu öneriler satışı artırır, çünkü kullanıcı yakın ürünleri de inceleyip birini seçebilir ya da birkaçını birlikte alabilir.

Bu öneriler "public" bir öneri sistemidir: o ürünü seçen ya da sepete koyan herkese aynı ürünler önerilir ve öneri kişinin geçmiş ziyaretlerine değil o an sepete eklediği ürüne dayanır. Bu yaklaşım, dersin ikinci konusu olan kişiselleştirilmiş öneri sistemleriyle yeni bir biçime evrilmiştir.

## 2. Temel Kavramlar: Itemset, Support, Confidence, Strong Rule

### 2.1 Frequent pattern ve itemset

İlk kavram frequent pattern, yani sık görülen örüntüdür. Market sepetindeki bir ürün grubuna itemset denir; önündeki sayı grubun kaç üründen oluştuğunu gösterir. Örneğin ekmek, süt ve yumurta üçlüsü bir 3-itemset'tir.

Itemset support, ürün grubunun bütün transaction'ların yüzde kaçında geçtiğidir. Yüz alışveriş sepetinin otuzunda bir üçlü ürün grubu görülüyorsa, bu grubun support'u %30'dur. Bir ürün grubunun ilginç sayılabilmesi için support'unun kullanıcının belirlediği bir eşiğin, minimum support'un üstünde olması gerekir. Bu koşulu sağlayan gruplara frequent itemset (large itemset) denir.

### 2.2 Matematiksel model

Mağazada satılan bütün ürünlerin kümesi $I = \{i_1, i_2, \dots, i_m\}$'dir; mağazada $m$ çeşit ürün vardır. Veri tabanındaki her transaction $T$, satın alınan ürünlerin kümesidir ve $T \subseteq I$ olmalıdır.

Market sepeti analizinde bir sepette bir ürünün olup olmadığına bakılır; kaç adet alındığı kesinlikle önemli değildir ve kullanılmaz. Üç paket çay ya da beş paket pirinç alınmış olması fark etmez; "bu sepette çay var, pirinç var" denir. Bu yüzden veri ikili (binary) değişkenlerle ifade edilir.

Slayttaki küçük veri tabanında 10, 20, 30 ve 40 numaralı dört transaction vardır (ekrandan, 00:35:00):

| Transaction-id | Items bought |
|---|---|
| 10 | A, C, D |
| 20 | B, C, E |
| 30 | A, B, C, E |
| 40 | B, E |

Amaç, bu transaction'lar içinde en sık ortak ürün gruplarını bulmaktır; gerçekte bu belki milyon transaction içinden yapılır.

### 2.3 Kural, support ve confidence

$X$ bir ürün kümesidir ve bir $T$ transaction'ı içinde yer alır. $X \Rightarrow Y$ kuralı "X ürün grubunu alanların Y ürün grubunu da alması" demektir. Koşullar:

- $X \subset I$, $Y \subset I$,
- $X \cap Y = \emptyset$, yani iki küme ortak eleman içermez.

Örneğin $X$ = {ekmek, süt}, $Y$ = {pirinç, yumurta} olabilir. $X$ ve $Y$ tek, iki ya da üç üründen oluşabilir; eleman sayıları farklı olabilir.

Bir kural için iki parametre hesaplanır:

- Support: kuralda geçen bütün ürünlerin birlikte görülme olasılığıdır, $\text{support}(X \Rightarrow Y) = P(X \cup Y)$. Bütün transaction'lar içinde $X \cup Y$'nin geçtiği transaction'lar sayılır.
- Confidence (güven değeri): $X$'i alanların ne kadarının $Y$'yi de aldığıdır. Bu bir koşullu olasılıktır:

$$\text{confidence}(X \Rightarrow Y) = P(Y \mid X) = \frac{\text{sup}(X \cup Y)}{\text{sup}(X)}$$

### 2.4 İkili tablo örneği

Slaytta dört transaction'lık bir giyim örneği ve onun ikili tabloya dönüştürülmüş hâli vardır (ekrandan, 00:40:00):

| Transaction ID | Shoes | Trousers | Shirt | Belt | Hat | Scarf |
|---|---|---|---|---|---|---|
| 1 | 1 | 1 | 1 | 1 | 0 | 0 |
| 2 | 1 | 1 | 1 | 1 | 1 | 1 |
| 3 | 1 | 0 | 1 | 0 | 0 | 0 |
| 4 | 1 | 1 | 0 | 1 | 0 | 0 |

Mağazadaki her ürün için bir sütun açılır; alınan ürüne 1, alınmayana 0 yazılır. Gerçek bir mağazada bu matris çok seyrek (sparse) olur. Matris olarak saklamak yerine yalnız alınan ürünleri tutmak daha verimlidir, ama sayma işlemini kolaylaştırmak için bu gösterimden yararlanılabilir.

Kural "pantolon (Trousers) alanlar gömlek (Shirt) de alır" olsun. Trousers ve Shirt'ün ikisinin de 1 olduğu satırlar 1 ve 2'dir; dört transaction'ın ikisinde birlikte geçtikleri için support $2/4 = \%50$'dir. Confidence için önce pantolon alanlar sayılır: Trousers sütununda üç satırda 1 vardır. Bu üç transaction'ın ikisinde gömlek de vardır, bu yüzden confidence $2/3$'tür.

<!-- BELİRSİZ: Altyazıda ürün adları "tişört" ve "şört" diye geçiyor; slayttaki tabloya göre kural Trousers ve Shirt sütunlarıyla hesaplanmıştır. -->

### 2.5 Strong rule

Slayttaki tanım: "High confidence and strong support are referred to as strong rules." Yani güçlü kural, hem support'u hem confidence'ı yüksek olan kuraldır. Bunun için support ve confidence'a birer minimum eşik konur; iki eşiğin de üstünde kalan kurallara strong rule denir.

## 3. Birliktelik Kuralı Çıkarmanın İki Aşaması

Slayttaki başlık "Mining Association Rules"dır (ekrandan, 00:45:00). Problem iki aşamaya ayrılır:

1. Large itemset'leri bulmak: support'u önceden belirlenen minimum eşiğin üstünde olan ürün gruplarını bulmak. Bunun için Apriori algoritması kullanılır. Algoritma minimum support değerini alır ve bu değerin üstündeki tekli, ikili, üçlü (istenen boyutta) sık ürün gruplarını getirir; bunu olabildiğince verimli yapmaya çalışır. Örneğin "minimum support %50'nin üstünde olan ikili ve üçlü ürün gruplarını getir" denebilir.
2. Large itemset'lerden kural üretmek: olası bütün kurallar yazılır, confidence'ı önceden belirlenen eşiğin üstünde olanlar ayıklanıp strong rule kabul edilir.

İkinci aşama da önemlidir: elimizde yalnız large itemset'lerin olması yetmez, onlardan kural türetmek gerekir.

## 4. Apriori Algoritması ve Adım Adım Örnek

### 4.1 Algoritmanın yapısı

Apriori iteratif bir algoritmadır ve her iterasyonda iki adım vardır:

- Aday üretme (candidate generation),
- Aday sayma ve seçme (candidate counting and selection): üretilen adaylar sayılır, minimum support'a göre eleme yapılır; geçemeyenler atılır, geçenler large itemset kümesine eklenir.

Hoca örneği slayttan gösterdikten sonra tahtada adım adım çözdü ve "dört satır yerine dört yüz, dört bin satır olduğunu hayal edin; işlemlerin ne kadar zaman alacağını kestirebilmeniz için söylüyorum" dedi.

### 4.2 Birinci iterasyon

Veri tabanı Bölüm 2.2'deki dört transaction'dır, minimum support %50'dir (ekrandan, 00:55:00). Dört transaction'ın %50'si 2 olduğu için bir itemset en az iki transaction'da geçmelidir.

Aday üretme: $C_1$ (1-itemset) kümesine bütün transaction'larda geçen ürünler yazılır: A, B, C, D, E. Sayma:

| $C_1$ | Count |
|---|---|
| A | 2 |
| B | 3 |
| C | 3 |
| D | 1 |
| E | 3 |

Seçme: sayısı 2'nin altında kalan D elenir. Large 1-itemset kümesi:

| $L_1$ | Support |
|---|---|
| A | %50 |
| B | %75 |
| C | %75 |
| E | %75 |

### 4.3 İkinci iterasyon

$L_1$'deki ürünlerin ikili kombinasyonları aday olur: AB, AC, AE, BC, BE, CE (altı aday). Hoca bu adımda sayıları öğrencilere sordu. Sayma ve seçme (ekrandan, 01:05:00):

| $C_2$ | Count | Support |
|---|---|---|
| A, B | 1 | %25 (elenir) |
| A, C | 2 | %50 |
| A, E | 1 | %25 (elenir) |
| B, C | 2 | %50 |
| B, E | 3 | %75 |
| C, E | 2 | %50 |

Sonuç: $L_2 = \{AC, BC, BE, CE\}$. İki aday elenmiştir.

Sayma işlemi, her aday için bütün transaction'ları baştan sona taramak demektir: AB için bütün transaction'lar taranır, sonra AC için yeniden taranır. Bu yüzden sayma çok maliyetlidir.

> **Hocanın vurgusu:** Amaç olabildiğince az sayma yaparak sonuca ulaşmaktır. Ne kadar az aday sayılırsa o kadar hızlı olur; gereksiz saymalardan kaçınılmalı, varsa optimizasyon imkânı kullanılmalıdır.

**Soru:** L1'de dört elemanın ikili kombinasyonlarını aldık. AB'yi sayıyoruz; BA sıralaması önemli mi, BA'yı ayrıca alır mıyız?
**Cevap:** Hayır, sıralamanın kesinlikle önemi yoktur. Sorulan, AB ikili ürün grubunun kaç transaction'da geçtiğidir.

### 4.4 Aday üretme kuralı

Üçüncü iterasyona geçerken Apriori'nin aday üretme kuralı (candidate generation rule) kullanılır. Bu kural bir "yıldız" işlemiyle gösterilir (ekrandan, 01:05:00):

$$L_k * L_k = \{\, X \cup Y \mid X, Y \in L_k,\ |X \cap Y| = k - 1 \,\}$$

$k$. iterasyonun sonunda elde edilen $L_k$ kümesinden bir sonraki iterasyonun adayları üretilir. İki ürün grubu birleştirilirken kesişimlerinde tam $k-1$ ortak eleman olmalıdır. $L_2 * L_2$ için $k - 1 = 2 - 1 = 1$, yani bir ortak eleman gerekir:

- AC ve BC: ortak eleman C, aday ABC.
- AC ve BE: ortak eleman yok, aday çıkmaz.
- AC ve CE: ortak eleman C, aday ACE.
- BC ve BE: ortak eleman B, aday BCE.

Böylece üç aday çıkar: ABC, BCE, ACE.

### 4.5 Budama (pruning) fazı

Bu adayların hepsi sayılabilir, ama bazıları saymaya değmez: sayılsa bile minimum support'un altında kalacakları baştan bellidir. Budama fazı bunları sayımdan önce eler. Kural: adayın bütün $k$'lık alt kümeleri $L_k$ içinde olmalıdır. Alt kümelerden biri bile $L_k$'da yoksa aday kesinlikle minimum support'un altında kalır ve sayılmaz. Sayımdan kaçınılmasının nedeni, her saymanın bütün transaction'ları bir kez daha taramak anlamına gelmesidir.

Tahtadaki budama (ekrandan, 01:10:00):

| Aday | İkili alt kümeler | $L_2$'de mi? | Sonuç |
|---|---|---|---|
| {A, B, C} | {A,B}, {A,C}, {B,C} | AB yok; AC, BC var | Elenir |
| {B, C, E} | {B,C}, {B,E}, {C,E} | Üçü de var | Aday kalır |
| {A, C, E} | {A,C}, {C,E}, {A,E} | AE yok; AC, CE var | Elenir |

Budamadan sonra yalnız BCE kalır; $C_3 = \{BCE\}$.

> **Ders sonrası not:** Altyazıda ABC'nin budanmasında hoca bir an "AC L2 içinde yok" der gibi görünüyor; tahtadaki işaretlere göre doğrusu, ABC'nin elenme nedeni AB'nin $L_2$'de olmamasıdır, AC $L_2$'dedir.

### 4.6 Üçüncü iterasyon: sayma ve seçme

Yalnız bir aday vardır ve bütün transaction'lar yalnız onun için taranır. BCE iki transaction'da (20 ve 30) geçer, support'u %50'dir ve seçilir: $L_3 = \{BCE\}$ (sayım 2).

Slaytta algoritmanın bütün akışı tek şekilde özetlenir (ekrandan, 00:50:00): veri tabanı → 1st scan → $C_1$ → $L_1$ → $C_2$ → 2nd scan → $L_2$ → $C_3$ → 3rd scan → $L_3$.

**Soru:** İkiden üçe geçerken hepsini elemiş olsaydık (örneğin BC'yi de), ne diyecektik?
**Cevap:** Minimum support %50 iken bu koşulu sağlayan üçlü ürün grubu yoktur deriz. Mutlaka üçlü ürün grubu çıkarmak istiyorsak minimum support değerini düşürmemiz gerekir.

### 4.7 Dördüncü iterasyon olsaydı

Hoca öğrencilere şu soruyu sordu: $L_3$ tek elemanlı değil de üç elemanlı, örneğin {ABC, BCE, ACE} olsaydı, dördüncü iterasyonda aday üretirken kural ne olurdu? Bir öğrencinin cevabı doğruydu: iki ortak eleman gerekir. $L_3 * L_3$ işleminde $|X \cap Y| = k - 1 = 3 - 1 = 2$'dir (ekrandan, 01:20:00).

- ABC ve BCE: ortak elemanlar B, C → ABCE.
- ABC ve ACE: ortak elemanlar A, C → yine ABCE.
- BCE ve ACE: ortak elemanlar C, E → yine ABCE.

Böylece tek aday içeren $C_4 = \{ABCE\}$ üretilir. Ardından budama için ABCE'nin bütün üçlü alt kümelerinin $L_3$'te olup olmadığına bakılır. Gerçek örnekte $L_3$ tek elemanlı olduğu için bu aşamaya geçilmez.

## 5. Large Itemset'lerden Kural Üretme

Aradan sonra hoca ikinci aşamaya geçti: "Generating Association Rules from Frequent Itemsets" (ekrandan, 01:40:00). Kurallar ikili ya da üçlü large itemset'lerden yazılabilir; burada $L_3 = \{B, C, E\}$ kullanıldı.

### 5.1 Birinci kural: {B, C} ⇒ {E}

Confidence hesaplanırken yeniden sayım yapılmaz; $L_2$ ve $L_3$ tablolarındaki önceki sayımlar kullanılır:

$$\text{confidence}(\{B,C\} \Rightarrow \{E\}) = \frac{\text{sup}(B,C,E)}{\text{sup}(B,C)} = \frac{\%50}{\%50} = \%100$$

Confidence %100 çıktığı için bu bir strong rule'dur.

### 5.2 İkinci kural: {B} ⇒ {C, E}

Hoca bu kuralın confidence'ını öğrencilere sordu. İlk gelen cevap yine %100'dü; hoca "emin misiniz, sol tarafta sadece B var" diye uyardı ve doğru cevap 2/3 olarak geldi:

$$\text{confidence}(\{B\} \Rightarrow \{C,E\}) = \frac{\text{sup}(B,C,E)}{\text{sup}(B)} = \frac{\%50}{\%75} = \frac{2}{3} \approx \%66$$

Confidence eşiği örneğin %80 konmuşsa bu kural güçlü değildir, zayıf bir kuraldır (weak rule).

> **Ders sonrası not:** Hoca bu hesabı anlatırken bir an payı ve paydayı ters söyledi ("B'nin supportu ... payda ise BCE"); doğrusu yukarıdaki gibi pay sup(BCE), payda sup(B)'dir. Sonuç 2/3 doğrudur.

## 6. Itemset Lattice Diyagramı: Apriori Ne Kadar Sayma Kazandırır?

Slaytta beş ürün (a, b, c, d, e) için itemset lattice diyagramı vardır: en üstte boş küme (null), altında tekli ürünler, ikililer, üçlüler, dörtlüler ve en altta abcde. Hoca, Apriori kullanılmasaydı her düğüm için sayma yapılacağını ve bunun Apriori ile nasıl karşılaştırıldığını tahtada gösterdi (ekrandan, 01:50:00).

Apriori olmadan:

- Tekliler: 5 sayma.
- İkililer: $\binom{5}{2} = \dfrac{5!}{2!\,(5-2)!} = \dfrac{5 \cdot 4}{2} = 10$ sayma.
- Üçlüler: $\binom{5}{3} = 10$ sayma.
- Dörtlüler: 5 sayma; beşli: 1 sayma.
- Toplam: $5 + 10 + 10 + 5 + 1 = 31$ sayma.

Apriori ile (minimum support %50):

- Birinci iterasyon: 5 sayma.
- İkinci iterasyon: D elendiği için yalnız AB, AC, AE, BC, BE, CE sayıldı; AD, BD, CD, DE sayılmadı. 6 sayma.
- Üçüncü iterasyon: üç aday üretildi; budama olmasa 3, budamayla 1 sayma.
- Dördüncü iterasyon yoktur; algoritma dörtlü ve beşli grupları saymaya gerek olmadığını söyler.
- Toplam: budamasız $5 + 6 + 3 = 14$, budamayla $5 + 6 + 1 = 12$ sayma.

Bu analiz önemlidir, çünkü transaction sayısı çok büyüktür ve sayma ne kadar azsa o kadar iyidir. Amaç her zaman en verimli çözümü bulmaktır.

## 7. Öneri Sistemlerine Giriş

### 7.1 Market sepeti analizinden kişisel öneriye

Market sepeti analizi ve Apriori, bütün müşteri kitlesindeki sık satılan ürün gruplarından yararlanarak öneri yapar. Öneri sistemleri (recommendation systems) ise kişiye özeldir: öneri, kişinin kendi beğenilerine göre yapılır. Hoca bu bölümün slaytlarının Stanford Üniversitesi'nin veri madenciliği dersinden alındığını, yazar ve hazırlayan adlarıyla birlikte paylaşıldığını belirtti. Kitap alırken, film izlerken, YouTube'da video izlerken ya da haber okurken altta gelen öneriler bu sistemlerin ürünüdür.

### 7.2 Raf alanı ve long tail

Fiziksel mağazada ürünler raflarda sergilenir ve raf alanı (shelf space) sınırlıdır; bu, ürün çeşitliliğini kısıtlar. Web üzerinden satışta ise neredeyse sıfır maliyetle (near zero cost) bütün ürünler "reyona konup" tanıtılabilir.

Slayttaki long tail grafiğinde yatay eksen popülerliğe göre sıralanmış ürünlerdir (items ranked by popularity): solda popüler, sağda az popüler ürünler. Dikey eksen haftalık satış sayısıdır (number of purchases per week). Fiziksel mağaza (retail) kira ve alan kısıtı yüzünden yalnız popüler ürünleri satar; grafikte bu, dikey bir çizginin solunda kalan bölgedir. Çevrimiçi satışta (online) ise bütün ürünler satılabilir. Çizginin sağında, eğrinin altında kalan alan, sayıca çok fazla (yüzlerce, binlerce, belki milyonlarca) az popüler ürünün toplam satışıdır ve soldaki alanı geçebilir. Bu, çevrimiçi satışın ne kadar kârlı olabileceğini gösterir.

<!-- BELİRSİZ: Long tail grafiğinin karesi okunmadı; eksen adları ve çizgi anlatımı altyazıdan alınmıştır. -->

Ama çevrimiçi satışın bir zorluğu vardır: milyonlarca ürün arasında kullanıcının aradığını bulması zordur; "okyanusta bir damla arar" gibidir. Belki ne aradığını tam bilmiyordur bile. Kullanıcı sıkılmadan, hoşuna gidebilecek ürünleri ona göstermek satışı artırır; öneri sistemleri burada devreye girer. Slayttaki ifade: "More choice necessitates better filters" (ekrandan, 02:00:00).

Slayttaki örnek: "Into Thin Air" kitabı, benzer konudaki daha eski "Touching the Void" kitabını çok satanlara taşımıştır. Eski kitap yazıldığı yıl sınırlı satmış ve unutulmuştur; yıllar sonra benzer konuda yeni bir kitap çıkınca öneri sistemi ikisi arasında bağlantı kurmuş, yeni kitabı alan ya da inceleyenlere eski kitabı önermeye başlamış ve eski kitap birden en çok satanlar listesine girmiştir. Öneri örnekleri: kitap, film, müzik, haber; ayrıca kişiler (Facebook, LinkedIn, Twitter arkadaş önerileri).

<!-- BELİRSİZ: Altyazıda kitabın yazılış yılı ve satış sayısı "15-20 sene önce", "1500 tane falan" diye geçiyor; slaytta bu sayılar görünmediği için nota alınmadı. -->

### 7.3 Öneri türleri

- Elle hazırlanan öneriler: editörün hazırladığı favori listeleri (list of favorites), temel ürün listeleri.
- Basit toplu listeler: en çok satan 10 ürün (top 10), çok satanlar (best seller).
- Kişiye özel öneriler (tailored to individual users): hoca bunlara "terzi işi" çözümler dedi; kişinin üstüne oturan öneriler. Slaytta ilk örnekler olarak Amazon, Netflix ve Pandora anılır.

### 7.4 Utility (rating) matrisi

Matematiksel modelde $C$ müşteri kümesi, $S$ ürün kümesidir (hoca genelde $I$ harfinin kullanıldığını belirtti). Utility (rate) matrisi müşteri sayısı kadar satır ve ürün sayısı kadar sütundan oluşur; hücreler kullanıcıların ürünlere verdiği puanlardır. Puanlar bazı uygulamalarda 0-5 arası tam sayı, bazılarında buçuklu, bazılarında ise 0-1 arasına normalize değerlerdir.

Slayttaki örnek (ekrandan, 02:05:00): kullanıcılar Alice, Bob, Carol, David; filmler Avatar, LOTR, Matrix, Pirates. Hoca satırların slaytta biraz kaymış olduğunu belirtti; değerler karede şöyle okunuyor:

| | Avatar | LOTR | Matrix | Pirates |
|---|---|---|---|---|
| Alice | 1 | | 0.2 | |
| Bob | | 0.5 | | 0.3 |
| Carol | 0.2 | | 1 | |
| David | | | | 0.4 |

Her zaman böyle bir matrisimiz olmaz; bu bir sorundur. Ayrıca matris çok seyrektir, çünkü bir kişinin mağazadaki bütün ürünleri görmesi, incelemesi ve puanlaması mümkün değildir.

### 7.5 Puanların toplanması

Temel sorunlardan (key problems) biri puanların toplanmasıdır. Bazı durumlarda hiç puan yoktur ve puan dolaylı yollardan üretilmelidir: kişinin ürünü incelemesi (web loglarından) bir puan, favori listesine alması ek bir puan, sepete eklemesi ayrı bir puan sayılabilir; puan vermişse o da ayrıca değerlendirilir. Böylece kişi satın almamış ya da puan vermemiş olsa bile "puan verseydi ne olurdu" hesaplanabilir.

Slayttaki iki yol (ekrandan, 02:10:00):

- Açık (explicit): kişiye ürünü puanlaması söylenir. Ölçeklenmez, çünkü kullanıcıların küçük bir kısmı puan ve yorum bırakır.
- Örtük (implicit): puan kullanıcı davranışlarından öğrenilir; örneğin satın alma yüksek puan anlamına gelir. Düşük puanların nasıl elde edileceği ise açık bir sorudur.

Hoca bu noktada öğrencilere ürünlere puan verip vermediklerini sordu. Bir öğrenci "duruma göre" dedi; konuşmada öne çıkan gözlem, insanların genellikle uç durumlarda puan verdiğiydi: ürün çok iyi ve hızlı gelmişse yüksek, beklentiyi karşılamamışsa hemen düşük puan veriliyor, orta hâlli deneyimlerde ise çoğu kişi zaman ayırmıyor. Bir öğrenci de yorum yapma eğiliminin kuşaklar arasında farklı olabileceğini, genç kuşağın daha yatkın olduğunu söyledi. Bazı satıcıların paketin içine not koyarak müşteriyi puan vermeye teşvik etmeye çalıştığından da söz edildi.

Bu bölümde öneri sistemleri üç başlıkta ele alınır; derste content-based yöntem ve collaborative filtering işlendi.

## 8. Content-Based Öneri

### 8.1 Temel fikir

Content-based öneride bir kullanıcının önceki alışverişlerine, beğendiği ürünlere ve verdiği puanlara bakılarak yeni ürün önerilir. Kullanım örnekleri:

- Film: kişinin daha önce izleyip yüksek puan verdiği filmlerin oyuncularının başka filmleri önerilir.
- Web sitesi, blog, haber: yüksek puan verilen bir haberin içeriğine benzer içerikler önerilir.
- Arkadaşlık önerisi: ortak arkadaşları olan kişiler birbirine önerilir.

Slayttaki "Plan of Action" şemasının akışı şöyledir (ekrandan, 02:20:00):

```text
kullanıcı --likes--> item profiles (kırmızı daire, kırmızı üçgen)
item profiles --build--> kullanıcı profili: "Red, Circles, Triangles"
kullanıcı profili --match--> aday ürünler (kırmızı altıgen, yeşil daire, ...)
eşleşen ürünler --recommend--> kullanıcı
```

Kullanıcının yüksek puan verdiği ürünlerin ortak özellikleri bulunur: örnekte kullanıcı kırmızıya ve daire, üçgen gibi şekillere yoğunlaşmıştır. Bu özelliklere sahip başka ürünler bulunup önerilir; örneğin bir ürün kırmızı olduğu, diğeri daire olduğu için önerilir. Bu ortak özellikleri bulmak gerçekte kolay değildir.

> **Hocanın vurgusu:** Content-based öneride yalnız kişinin kendi beğenilerine ve kendi özelliklerine bakılır; diğer kullanıcıların ne yaptığına kesinlikle bakılmaz.

### 8.2 Item profile

Her ürün için bir item profile oluşturulur; profil bir özellik kümesidir (set of features):

- Film: yazar, yönetmen, başlık, oyuncular.
- Görüntü ve video: varsa metadata, yani görüntüyle ilgili açıklama metni (en önemli ipucu budur); videoda etiketler (tag).
- İnsanlar: arkadaş kümesi (set of friends).
- Metin: TF-IDF (Term Frequency, Inverse Document Frequency). Kişinin yüksek puan verdiği bir haberde geçen terimlerin frekansı ve bunların bütün dokümanlardaki frekansına bakılarak bu öz nitelik üretilir. Slayttaki TF-IDF hesabı derste ayrıntılı anlatılmadı.

User profile ise kullanıcının puan verdiği ürünler üzerinden oluşturulur.

### 8.3 Boolean utility matrix örneği

Slayttaki örnekte ürünler filmdir ve tek özellik oyuncudur (actor) (ekrandan, 02:25:00). Item profile, her oyuncu için 0 ya da 1 içeren bir vektördür; bütün oyuncular ve filmler için böyle bir matris kurmak kolay değildir.

X kullanıcısı beş film izlemiş olsun: ikisinde A oyuncusu, üçünde B oyuncusu oynuyor. User profile, item profile'ların ortalamasıdır:

- A özelliğinin ağırlığı: $2/5 = 0{,}4$
- B özelliğinin ağırlığı: $3/5 = 0{,}6$

Böylece kullanıcı puan vermemiş olsa bile dolaylı yoldan bir puan üretilmiş olur.

### 8.4 Yıldızlı puanlarla örnek

Kullanıcı yıldız puanı vermişse profil ağırlığı bu puanlardan hesaplanabilir. Aynı örnekte A oyuncusunun iki filmine 3 ve 5, B oyuncusunun üç filmine 1, 2 ve 4 puan verilmiş olsun.

1. Kullanıcı ortalaması (user's mean rating): $(3 + 5 + 1 + 2 + 4)/5 = 15/5 = 3$.
2. Normalize puanlar (her puandan ortalama çıkarılır): A için $3 - 3 = 0$ ve $5 - 3 = +2$; B için $1 - 3 = -2$, $2 - 3 = -1$, $4 - 3 = +1$. A'daki 0 nötr bir tutumu, +2 gerçekten beğenmeyi gösterir.
3. Profil ağırlığı, normalize puanların film sayısına bölünmüş toplamıdır: A için $(0 + 2)/2 = 1$, B için $(-2 - 1 + 1)/3 = -2/3$ (ara adım eklendi).

Ortalama çıkarmanın önemi şudur: bazı insanlar yüksek puan vermeyi sevmez, beğenseler bile 3 ya da 4 verir. Kişinin ortalama puanı, puan yapısını normalize etmekte çok işe yarar.

### 8.5 Tahmin: kosinüs benzerliği

Tahmin yapılırken user profile $x$ ile item profile $i$ arasındaki benzerlik kosinüs benzerliğiyle ölçülür (ekrandan, 02:30:00):

$$U(x, i) = \cos\theta = \frac{x \cdot i}{\lVert x \rVert\, \lVert i \rVert}$$

İki vektör aynı özellik uzayında tanımlıdır ve aralarındaki $\theta$ açısına bakılır. Açı ne kadar küçükse benzerlik o kadar yüksektir:

- $\cos 0° = 1$: en benzer durum,
- $\cos 90° = 0$,
- $\cos 180° = -1$: vektörler zıt yönde, en benzemez durum.

Benzerlik $-1$ ile $1$ arasında değer alır. Kosinüs benzerliği (slaytta "cosine distance" ifadesi de geçer) yaygın kullanılan bir ölçüdür.

### 8.6 Avantajlar ve dezavantajlar

Avantajlar (hocaya göre ilk ikisi en önemlileri):

- Diğer kullanıcıların verisine, puanlarına ihtiyaç yoktur.
- Kullanıcıya kendi beğenileri doğrultusunda kişisel öneri yapılır.
- Önerilen ürünler için açıklama verilebilir (explanation for recommended items).

Dezavantajlar:

- Uygun öz nitelik bulmak zordur. Filmlerde oyuncu, tür, yönetmen, yapım ülkesi kullanılabilir; müzikte bu tür özellikler bulmak o kadar kolay değildir.
- Kullanıcının içerik profili dışında öneri yapılmaz (never recommends items outside user's content profile). Kişi yeni keşifler yapamaz, sığ bir alanda kalır. Hoca bunu en önemli dezavantajlardan biri saydı.
- İnsanların birden çok ilgi alanı olabilir (people might have multiple interests).
- Yeni kullanıcı için soğuk başlangıç sorunu (cold start problem): sisteme ilk bağlanan kullanıcının profili yoktur. Bu durumda yaş grubu, cinsiyet gibi bilgilerle genel öneriler yapılabilir; ama bu durumda diğer kullanıcıların bilgisinden yararlanılmış olur.

## 9. Collaborative Filtering

### 9.1 Çalışma mantığı

Collaborative filtering, kelime anlamıyla işbirlikçi filtrelemedir. Hoca bu bölümün oldukça önemli olduğunu belirtti. Adımlar:

1. X kullanıcısının tercihleri bilinir; kullanıcının sistemde bir geçmişi vardır.
2. Kullanıcı veri tabanında, yani bütün kullanıcıların rate matrisinde (satırlar müşteriler $C_1, C_2, \dots$, sütunlar ürünler) arama yapılır ve X'e en benzeyen $N$ kullanıcı seçilir. Milyonlarca müşteri içinden belki en benzer 50 ya da 100 kullanıcı alınır.
3. Bu benzer kullanıcıların yüksek puan verdiği ama X'in henüz keşfetmediği, izlemediği filmler ya da müzikler X'e önerilir.

En önemli konu, veri tabanındaki aramanın nasıl yapılacağı, yani kullanıcılar arası benzerliğin nasıl hesaplanacağıdır.

### 9.2 Benzer kullanıcılar örneği

Slayttaki örnekte dört kullanıcı ve yedi film vardır: Harry Potter 1-3 (HP1-HP3), Twilight (TW), Star Wars 1-3 (SW1-SW3) (ekrandan, 02:40:00):

| | HP1 | HP2 | HP3 | TW | SW1 | SW2 | SW3 |
|---|---|---|---|---|---|---|---|
| A | 4 | | | 5 | 1 | | |
| B | 5 | 5 | 4 | | | | |
| C | | | | 2 | 4 | 5 | |
| D | | 3 | | | | | 3 |

A üç film izlemiş: HP1 ve Twilight'ı beğenmiş, Star Wars'a 1 vermiş. B Harry Potter serisinin üçünü de izleyip çok beğenmiş.

Hoca sordu: A, B'ye mi C'ye mi daha çok benzer? Öğrencilerle tartışılan gözlem şudur: boş hücreler izlenmemiş filmlerdir, karar ortak izlenen filmlere göre verilir. A ile B'nin ortak tek filmi HP1'dir ve ikisi de yüksek puan vermiştir (aynı yönde). A ile C'nin iki ortak filmi vardır ama puanlar ters yöndedir: birinin 5 dediğine öteki 2, birinin 1 dediğine öteki 4 demiştir. Bu yüzden istenen benzerlik ölçüsü $\text{sim}(A,B) > \text{sim}(A,C)$ sonucunu vermelidir. Slayttaki genel ifade: $x$ ve $y$ kullanıcılarının puan vektörleri $r_x$ ve $r_y$ için bir $\text{sim}(x, y)$ ölçüsü gereklidir.

### 9.3 Seçenek 1: Jaccard benzerliği

Jaccard benzerliği puanlara bakmaz; matrisi 0/1 matrisi gibi düşünür: izlenen filme 1, izlenmeyene 0.

$$\text{sim}(A, B) = \frac{|r_A \cap r_B|}{|r_A \cup r_B|}$$

- A ile B: ortak izlenen film 1 (HP1); toplam izlenen farklı film A'nın 3 filmi ve B'nin ortak olmayan 2 filmi, yani 5. $\text{sim}(A,B) = 1/5$.
- A ile C: ortak izlenen film 2 (TW, SW1); toplam izlenen farklı film 4. $\text{sim}(A,C) = 2/4$.

Sonuçta A, C'ye daha benzer çıkar; bu, sezgiyle çelişir. Sorun: puan değerlerini yok sayar (ignores rating values). Bu uygulama için yetersizdir.

### 9.4 Seçenek 2: Kosinüs benzerliği

$$\text{sim}(A, B) = \cos(r_A, r_B) = \frac{r_A \cdot r_B}{\lVert r_A \rVert\, \lVert r_B \rVert}$$

Boş hücreler 0 kabul edilir. A ile B için hesap (ekrandan, 02:45:00):

- Skaler çarpım: yalnız HP1'de ikisi de dolu, $4 \cdot 5 = 20$.
- $\lVert r_A \rVert^2 = 4^2 + 5^2 + 1^2 = 16 + 25 + 1 = 42$.
- $\lVert r_B \rVert^2 = 5^2 + 5^2 + 4^2 = 25 + 25 + 16 = 66$.
- $\text{sim}(A,B) = 20 / \sqrt{42 \cdot 66} \approx 0{,}38$.

A ile C: $r_A \cdot r_C = 5 \cdot 2 + 1 \cdot 4 = 14$, $\lVert r_C \rVert^2 = 4 + 16 + 25 = 45$, $\text{sim}(A,C) = 14/\sqrt{42 \cdot 45} \approx 0{,}32$ (ara adım eklendi).

$\text{sim}(A,B) > \text{sim}(A,C)$ çıkar ama fark çok belirgin değildir ("but not by much"). Neden: puanlanmamış hücrelerin 0 alınması, onları negatif (en kötü) puan gibi gösterir. Bu yüzden iyi bir tercih değildir.

> **Ders sonrası not:** Hoca bu sonucu yorumlarken bir an "0'a ne kadar yakınsa o kadar benzerdir" dedi. Doğrusu, kendisinin Bölüm 8.5'te verdiği tanımla da uyumlu olarak, kosinüs benzerliği 1'e ne kadar yakınsa iki vektör o kadar benzerdir.

### 9.5 Seçenek 3: Centered cosine (Pearson korelasyonu)

Centered cosine'de önce her kullanıcının ortalama puanı hesaplanır, sonra kullanıcının puanlarından kendi ortalaması çıkarılır ("normalize ratings by subtracting row mean"). Ortalamalar:

- A: $(4 + 5 + 1)/3 = 10/3$
- B: $(5 + 5 + 4)/3 = 14/3$
- C: $(2 + 4 + 5)/3 = 11/3$
- D: $(3 + 3)/2 = 3$

Örnek hesaplar: A'nın HP1 puanı $4 - 10/3 = 2/3$, TW puanı $5 - 10/3 = 5/3$, SW1 puanı $1 - 10/3 = -7/3$. Normalizasyondan sonra bazı puanların negatif olduğu görülür. Normalize matris (ekrandan, 02:50:00):

| | HP1 | HP2 | HP3 | TW | SW1 | SW2 | SW3 |
|---|---|---|---|---|---|---|---|
| A | 2/3 | | | 5/3 | −7/3 | | |
| B | 1/3 | 1/3 | −2/3 | | | | |
| C | | | | −5/3 | 1/3 | 4/3 | |
| D | | 0 | | | | | 0 |

Bu değerlerle kosinüs hesaplanınca $\text{sim}(A,B) \approx 0{,}09$ ve $\text{sim}(A,C) \approx -0{,}56$ çıkar; yani $\text{sim}(A,B) > \text{sim}(A,C)$ ve sezgi artık iyi yakalanır. Slayttaki gerekçeler:

- Eksik puanlar "ortalama" gibi işlenir (missing ratings treated as "average").
- Sert puan verenler (tough raters) ve kolay puan verenler (easy raters) dengelenir.

Bu yöntemin diğer adı Pearson korelasyonudur: bütün değerlerden ortalamayı çıkarıp sonra kosinüs benzerliğini bulmaya Pearson korelasyonu denir.

> **Ders sonrası not:** Hoca derste A ile C benzerliğini "0,56" diye okudu; slaytta ve hesapta değer −0,56'dır. Negatif işaret, A ile C'nin puanlarının ters yönde olduğunu gösterir.

> **Ek bilgi (derste anlatılmadı):** D kullanıcısının iki puanı da 3 olduğu için normalize vektörü tamamen sıfırdır; böyle bir kullanıcı için centered cosine tanımsız olur (sıfıra bölme). Uygulamada bu kullanıcıların benzerliği genelde 0 kabul edilir.

### 9.6 Puan tahmini (rating prediction)

Hoca öğrencilere sordu: benzer kullanıcıları bulduk; bu benzerliği kullanarak öneriyi nasıl yaparsınız? Amaç, A kullanıcısının boş bütün hücreleri için tahmini puanlar hesaplamak, sonra tahmini puanı en yüksek filmleri sıralayıp A'ya önermektir. Bir öğrenci, A'ya en çok benzeyen kullanıcıların o filme verdiği puanların ortalamasının alınabileceğini söyledi; hoca bunu doğru buldu.

Slayttaki tanımlar (ekrandan, 02:55:00): $r_x$, $x$ kullanıcısının puan vektörüdür; $N$, $x$'e en benzer olan ve $i$ ürününü puanlamış $k$ kullanıcının kümesidir. $x$ kullanıcısının $i$ ürünü için tahmini puanı:

- Seçenek 1 (düz ortalama):

$$r_{xi} = \frac{1}{k} \sum_{y \in N} r_{yi}$$

- Seçenek 2 (benzerlik ağırlıklı ortalama):

$$r_{xi} = \frac{\sum_{y \in N} s_{xy}\, r_{yi}}{\sum_{y \in N} s_{xy}}, \qquad s_{xy} = \text{sim}(x, y)$$

Seçenek 2'de her benzer kullanıcının puanı, $x$ ile benzerliği oranında ortalamaya katılır. Örneğin A'nın Harry Potter 2'ye kaç puan vereceğini bulmak için, A'ya en benzer B kullanıcısının verdiği puan, A ile B arasındaki benzerlikle ağırlıklandırılır; payda bütün benzer kullanıcıların benzerliklerinin toplamıdır.

> **Hocanın vurgusu:** Collaborative filtering'de esas kullanılan, ikinci seçenekteki ağırlıklı ortalamadır. Yaygın kullanılan bir yöntemdir; bugün derin öğrenmeyle yeni yöntemlere doğru açılımlar da yapılmaktadır.

### 9.7 User-based ve item-item collaborative filtering

Buraya kadar anlatılan yöntem user-based collaborative filtering'dir, çünkü kullanıcılar arasında benzerlik hesaplanır. Alternatifi item-based (item-item) collaborative filtering'dir: aynı puan matrisi üzerinde kullanıcılar yerine ürünler arasında benzerlik hesaplanır. Örneğin Harry Potter 1 filminin Harry Potter 2'ye ne kadar benzediği, aldıkları puanlara bakılarak bulunur.

Slayttaki item-item örneğinde ($|N| = 2$) filmler satırlarda, kullanıcılar sütunlardadır; yani ilk gösterilen matrisin transpozu kullanılır, böylece satır tabanlı aynı hesap ürünler için yapılabilir (ekrandan, 03:00:00). Hedef, film 1'in kullanıcı 5 tarafından alacağı puanı tahmin etmektir. Hoca slaytta çözümün baştan sona gösterildiğini söyledi ve öğrencilerden bu örnek üzerinde basit bir kod yazarak hem user-based hem item-based tahmini denemelerini, matrisin transpozunu alarak örneğin 12 kullanıcı arasındaki benzerlikleri hesaplamalarını istedi. Matris ve çözüm Örnek Sorular bölümündedir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:40:00)

Bölüm 2.4'teki giyim tablosuna göre "Trousers ⇒ Shirt" kuralının support ve confidence değerleri nedir?

**Çözüm (derste verildi):** Trousers ve Shirt birlikte 1 ve 2 numaralı transaction'larda geçer: support $= 2/4 = \%50$. Trousers 3 transaction'da geçer, bunların 2'sinde Shirt de vardır: confidence $= 2/3$.

### Soru 2 (ekrandan, 00:55:00)

Transaction veri tabanı: 10: A, C, D; 20: B, C, E; 30: A, B, C, E; 40: B, E. Minimum support %50 için Apriori algoritmasıyla bütün large itemset'leri bulun.

**Çözüm (derste verildi):** $C_1$ sayımları A 2, B 3, C 3, D 1, E 3 → $L_1 = \{A, B, C, E\}$. $C_2$ sayımları AB 1, AC 2, AE 1, BC 2, BE 3, CE 2 → $L_2 = \{AC, BC, BE, CE\}$. $L_2 * L_2$ adayları ABC, ACE, BCE; budamada ABC (AB yok) ve ACE (AE yok) elenir. BCE'nin sayımı 2 → $L_3 = \{BCE\}$ (%50).

### Soru 3 (derste sözlü, 01:16:06)

Üçüncü iterasyonun sonunda $L_3$ üç elemanlı, örneğin {ABC, BCE, ACE} olsaydı, dördüncü iterasyonda aday üretme kuralı ne olurdu ve hangi aday çıkardı?

**Çözüm (derste verildi):** $L_3 * L_3$ işleminde birleşen iki kümenin $k - 1 = 2$ ortak elemanı olmalıdır. Her çift (ABC-BCE, ABC-ACE, BCE-ACE) iki ortak elemana sahiptir ve hepsi ABCE'yi üretir; $C_4 = \{ABCE\}$. Ardından ABCE'nin üçlü alt kümelerinin $L_3$'te olup olmadığına bakılarak budama yapılır.

### Soru 4 (ekrandan, 01:40:00)

$L_3 = \{B, C, E\}$'den yazılan $\{B, C\} \Rightarrow \{E\}$ ve $\{B\} \Rightarrow \{C, E\}$ kurallarının confidence değerlerini hesaplayın. Confidence eşiği %80 ise hangisi strong rule'dur?

**Çözüm (derste verildi):** $\{B,C\} \Rightarrow \{E\}$: $\text{sup}(BCE)/\text{sup}(BC) = 50/50 = \%100$, strong rule. $\{B\} \Rightarrow \{C,E\}$: $\text{sup}(BCE)/\text{sup}(B) = 50/75 = 2/3 \approx \%66$; %80 eşiğinin altında kaldığı için weak rule.

### Soru 5 (ekrandan, 01:50:00)

Beş ürünlü örnekte Apriori kullanılmasaydı kaç sayma işlemi yapılırdı? Apriori ile (budamalı ve budamasız) kaç sayma yapılır?

**Çözüm (derste verildi):** Apriori'siz: $5 + \binom{5}{2} + \binom{5}{3} + \binom{5}{4} + \binom{5}{5} = 5 + 10 + 10 + 5 + 1 = 31$. Apriori ile: birinci iterasyonda 5, ikinci iterasyonda 6 sayma; üçüncü iterasyonda budamasız 3, budamayla 1 sayma. Toplam budamasız 14, budamalı 12.

### Soru 6 (derste sözlü, 02:39:15)

Bölüm 9.2'deki puan matrisine göre A kullanıcısı B'ye mi C'ye mi daha çok benzer? Jaccard, kosinüs ve centered cosine benzerlikleri ne sonuç verir?

**Çözüm (derste verildi):** Sezgisel olarak A, B'ye daha çok benzer (ortak filmde ikisi de yüksek puan vermiş; C ile ortak filmlerde puanlar ters yönde). Jaccard: $\text{sim}(A,B) = 1/5$, $\text{sim}(A,C) = 2/4$ (yanlış sıra). Kosinüs: $0{,}38$ ve $0{,}32$ (doğru sıra, küçük fark). Centered cosine: $0{,}09$ ve $-0{,}56$ (doğru sıra, belirgin fark).

### Soru 7 (derste sözlü, 02:50:33)

Benzer kullanıcıları bulduktan sonra bu benzerlikten yararlanarak X kullanıcısına öneriyi nasıl yaparsınız?

**Çözüm (derste verildi):** X'in boş hücreleri için tahmini puan hesaplanır, tahmini puanı en yüksek ürünler sıralanıp önerilir. Tahmin, en benzer $k$ kullanıcının o ürüne verdiği puanların düz ortalaması ($r_{xi} = \frac{1}{k}\sum_{y \in N} r_{yi}$) ya da benzerlik ağırlıklı ortalaması ($r_{xi} = \sum s_{xy} r_{yi} / \sum s_{xy}$) ile yapılır; esas kullanılan ikincisidir.

### Soru 8 (ekrandan, 03:00:00)

Item-item collaborative filtering ($|N| = 2$) ile film 1'in kullanıcı 5 tarafından alacağı puanı tahmin edin. Satırlar filmler, sütunlar kullanıcılardır; boş hücreler puan verilmemiş demektir:

| Film \ Kullanıcı | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| 1 | 1 | | 3 | | ? | 5 | | | 5 | | 4 | |
| 2 | | | 5 | 4 | | | 4 | | | 2 | 1 | 3 |
| 3 | 2 | 4 | | 1 | 2 | | 3 | | 4 | 3 | 5 | |
| 4 | | 2 | 4 | | 5 | | | 4 | | | 2 | |
| 5 | | | 4 | 3 | 4 | 2 | | | | | 2 | 5 |
| 6 | 1 | | 3 | | 3 | | | 2 | | | 4 | |

> **Çözüm (derste verilmedi):** Her film satırından kendi ortalaması çıkarılıp (centered cosine / Pearson) film 1 ile diğer filmlerin benzerliği hesaplanır. Film ortalamaları: film 1 için 3,6, film 3 için 3, film 6 için 2,6. Benzerlikler yaklaşık: film 2 için −0,18, film 3 için 0,41, film 4 için −0,10, film 5 için −0,31, film 6 için 0,59. Kullanıcı 5'in puanladığı filmler 3, 4, 5, 6'dır; bunlardan film 1'e en benzer iki film film 6 (0,59) ve film 3 (0,41)'tür. Kullanıcı 5 bu filmlere 3 ve 2 vermiştir. Ağırlıklı ortalama: $r_{1,5} = \dfrac{0{,}41 \cdot 2 + 0{,}59 \cdot 3}{0{,}41 + 0{,}59} \approx 2{,}6$. Hesap python ile doğrulandı.

## Dersin Toparlaması

Dersin ilk yarısında birliktelik kuralları işlendi. Market sepeti verisinde ürünün yalnız varlığı kullanılır; bir kural $X \Rightarrow Y$ için support $P(X \cup Y)$, confidence $P(Y \mid X)$'tir ve iki eşiği de geçen kurallar strong rule sayılır. Kural çıkarma iki aşamalıdır: Apriori ile large itemset'leri bulmak ve bunlardan confidence'ı yüksek kuralları üretmek. Apriori her iterasyonda $L_k * L_k$ kuralıyla aday üretir, alt kümesi $L_k$'da olmayan adayları budar, kalanları sayıp minimum support'a göre seçer. Dört transaction'lık örnekte $L_3 = \{BCE\}$ bulundu, $BC \Rightarrow E$ kuralı %100 confidence ile güçlü, $B \Rightarrow CE$ kuralı 2/3 ile zayıf çıktı. Lattice diyagramı Apriori'nin sayma sayısını 31'den 12'ye indirdiğini gösterdi; büyük veride sayma sayısını azaltmak algoritmanın asıl amacıdır.

İkinci yarıda kişiye özel öneri sistemleri ele alındı. Long tail, çevrimiçi satışta az popüler ürünlerin toplam değerini ve iyi filtre ihtiyacını gösterir. Content-based öneri yalnız kullanıcının kendi profilini kullanır (item profile, user profile, kosinüs benzerliği); soğuk başlangıç ve profile hapsolma gibi sorunları vardır. Collaborative filtering benzer kullanıcıların puanlarından yararlanır; benzerlik ölçüleri arasında Jaccard puanları yok saydığı, düz kosinüs boşları negatif puan gibi işlediği için centered cosine (Pearson korelasyonu) en uygun sonucu verdi. Tahmin, benzer kullanıcıların puanlarının benzerlik ağırlıklı ortalamasıyla yapılır; aynı hesap ürünler arasında yapılınca item-item collaborative filtering elde edilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
