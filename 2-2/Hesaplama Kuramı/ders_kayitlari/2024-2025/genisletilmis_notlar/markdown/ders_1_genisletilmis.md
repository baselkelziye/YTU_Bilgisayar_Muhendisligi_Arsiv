# Ders 1 Genişletilmiş Notu: Hesaplama Modellerine Giriş, Matematiksel Ön Bilgiler ve Diller

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin konusu ve hesaplama modelleri
- 2. Otomat türleri
- 3. Çözülemeyen problemler ve karmaşıklık
- 4. Kümeler
- 5. Fonksiyonlar ve bağıntılar
- 6. Çizgeler
- 7. Ağaçlar
- 8. İspat teknikleri
- 9. Diller, alfabeler ve dizgiler
- 10. Dil işlemleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin konusu ve hesaplama modelleri

Dönemin ilk dersi çevrimiçi yapıldı ve slaytlar ekran paylaşımıyla anlatıldı. Ders İngilizce yürütüldü; hoca birkaç önemli yeri Türkçe de tekrarladı. Ders kitabı Michael Sipser'in *Introduction to the Theory of Computation* kitabının üçüncü baskısıdır. Hoca, slaytların kitabı çok yakından izlediğini ve kitaptan çalışılabileceğini söyledi.

Dersin konusu hesaplama modelleridir: farklı hesaplama modellerinde, başka bir deyişle farklı "bilgisayarlarda", hangi hesaplamaların mümkün olduğu. Slayttaki ders hedefleri şunlardır (ekrandan, 00:10:00):

- Hesaplama modelleri sağlamak (provide computation models).
- Modellerin gücünü çözümlemek (analyze power of models).
- Çözülebilirlik (intractability) sorularını cevaplamak: her model hangi hesaplama problemlerini çözebilir?
- Zaman karmaşıklığı (time complexity) sorularını cevaplamak: problemleri çözmek için ne kadar zaman gerekir?

### 1.1 Bir bilgisayarın parçaları

Bir bilgisayarda genellikle bir merkezi işlem birimi (CPU) ve CPU'nun okuyup yazabildiği bir bellek bulunur. Bellek ayrıca program belleği (programın komutları, değişkenleri vb.) ve geçici bellek olarak ayrılabilir. Bunlara giriş ve çıkış birimleri eklenir.

Hoca bunu bir örnekle somutlaştırdı. $f(x) = x^3$ hesaplanmak istensin. Program belleğinde iki komut vardır: önce $x \cdot x$ hesapla, sonra $x^2 \cdot x$ hesapla. Girdide $x = 2$ olsun.

- Birinci komut çalışır: $2 \cdot 2 = 4$, bu ara sonuç geçici belleğe yazılır.
- İkinci komut çalışır: $4 \cdot 2 = 8$.
- Sonuç $8$ çıkışa yazılır.

CPU ile program belleğinin birlikte oluşturduğu yapıya **otomat** (automaton, çoğulu automata) denir. Bir otomat durumlar (states) ve geçişler (transitions) kullanılarak tanımlanır.

## 2. Otomat türleri

Otomatlar genellikle sahip oldukları geçici belleğin türüne göre ayrılır (ekrandan, 00:15:00):

- **Sonlu otomat (finite automaton):** geçici bellek yoktur.
- **Yığıtlı otomat (pushdown automaton):** bellek bir yığıttır (stack).
- **Turing makinesi (Turing machine):** rastgele erişimli bellek (random access memory) vardır.

Bellek ne kadar esnekse model o kadar çok hesaplama problemini çözebilir.

### 2.1 Sonlu otomat

Sonlu otomatta hiç bellek yoktur: belleğe yazamaz, silemez, bellekten okuyamaz; yalnız girdiden okuyabilir. Bu çok basit bir modeldir. Üzerinde Windows çalıştırılamaz, oyun oynanamaz; çünkü hesaplama gücü küçüktür. Yine de yararlıdır: asansörler, otomat makineleri (vending machine) ve sözcüksel çözümleyiciler (lexical analyzer) gibi basit hesaplamalarda kullanılır.

Akla şu soru gelebilir: neden makineye bol bellek verip işi bitirmiyoruz? Hocanın cevabı maliyettir. Makineler en ucuz biçimde geliştirilmek istenir. Basit bir asansöre pahalı bir bilgisayar konmaz; ucuz bir sonlu otomat yeterlidir. Böylece geçici bellek de konmaz ve asıl soru şu olur: geçici bellek olmadan bir sonlu otomat hangi problemleri çözebilir?

### 2.2 Yığıtlı otomat

Yığıtlı otomatın geçici belleği vardır, ama bu bellek bir yığıttır. Yığıtın tepesine eleman eklenebilir (push) ve tepesinden eleman çıkarılabilir (pop). Tepedeki elemana erişmeden altındakine erişilemez; okuma ve yazma yalnız tepede yapılır. Yani bellek vardır ama sınırlıdır. Bu model sonlu otomattan daha güçlüdür ve örneğin programlama dillerinin ayrıştırıcılarında (parser) kullanılabilir.

### 2.3 Turing makinesi

Turing makinesinde rastgele erişimli bellek vardır: CPU belleğin herhangi bir yerine, herhangi bir anda, hiçbir kısıtlama olmadan erişebilir. Kuramsal olarak bellek sonsuzdur. Bu, bildiğimiz en güçlü hesaplama modelidir; her algoritma bu model üzerinde çalıştırılabilir. Modern bilgisayarlar bu modele karşılık gelir.

Modellerin gücü farklıdır: basit bir problem için sonlu otomat yeterli olabilir, daha karmaşık bir problem için yığıtlı otomat yetebilir, bazı problemler ise ancak Turing makinesiyle çözülebilir.

## 3. Çözülemeyen problemler ve karmaşıklık

Turing makinesi bu modellerin en güçlüsüyse, şu soru sorulabilir: Turing makineleri bütün hesaplama problemlerini çözebilir mi? Cevabın evet olması beklenebilir, ama değildir. Belki şaşırtıcı biçimde, elimizdeki en güçlü makineyle bile her hesaplama problemi çözülemez; çözülemeyen (unsolvable) problemler vardır. Derste bu kuramsal olarak ispatlanacaktır.

Zaman kalırsa hesaplama problemlerinin zaman karmaşıklığı da işlenecektir (hoca genellikle buna zaman kalmadığını belirtti):

- **P problemleri:** P, polinom (polynomial) sözcüğünden gelir. Bu problemler polinom zamanda çözülebilir.
- **NP-tam (NP-complete) problemler:** NP, belirlenimci olmayan polinom (non-deterministic polynomial) anlamına gelir. Bu problemlerin çözümünün üstel (exponential) zaman aldığına inanılır. Bu kesin değildir; araştırmacıların çoğu böyle olduğuna inanır.

## 4. Kümeler

Hoca bu dersin bir miktar matematik içerdiğini ve şu konuların bilinmesi gerektiğini söyledi: kümeler, fonksiyonlar, bağıntılar, çizgeler ve ispat teknikleri. Bunların çoğu bilinse de terimleri hatırlamak için kısaca gözden geçirildi.

### 4.1 Temel tanımlar

Küme, elemanların bir topluluğudur (ekrandan, 00:30:00):

$$A = \{1,2,3\}, \qquad B = \{train, bus, bicycle, airplane\}$$

$1 \in A$ yazılır: 1, $A$'nın elemanıdır. $ship \notin B$: ship, $B$'nin elemanı değildir. Küme sonsuzsa bütün elemanları yazılamaz; üç nokta kullanılır ya da küme bir kuralla tanımlanır.

Evrensel küme (universal set), olası bütün elemanları içeren kümedir. Bilinen küme işlemleri birleşim (union), kesişim (intersection) ve farktır (difference). Bir kümenin tümleyeni $\overline{A}$, evrensel kümede olup $A$'da olmayan bütün elemanlardır. Tümleyenin tümleyeni kümenin kendisidir: $\overline{\overline{A}} = A$. Örneğin evrensel küme tamsayılarsa çift tamsayıların tümleyeni tek tamsayılardır.

De Morgan kuralları:

$$\overline{A \cup B} = \overline{A} \cap \overline{B}, \qquad \overline{A \cap B} = \overline{A} \cup \overline{B}$$

### 4.2 Boş küme

Boş küme (empty set, null set) $\emptyset$ ya da $\{\}$ ile gösterilir ve hiç elemanı yoktur. Özellikleri:

- $A \cup \emptyset = A$
- $A \cap \emptyset = \emptyset$
- $A - \emptyset = A$
- $\emptyset - A = \emptyset$
- $\overline{\emptyset} = U$ (boş kümenin tümleyeni evrensel kümedir)

### 4.3 Alt küme, ayrık kümeler, kardinalite

$A \subseteq B$: $B$, $A$'nın bütün elemanlarını içerir. Öz alt küme (proper subset) $A \subset B$: $B$, $A$'nın bütün elemanlarını ve daha fazlasını içerir. Ayrık kümelerin (disjoint sets) ortak elemanı yoktur: $A \cap B = \emptyset$.

Kardinalite (cardinality) bir kümedeki eleman sayısıdır ve $|A|$ ile gösterilir; kısaca küme boyutudur. Örneğin $|\{1,2,3\}| = 3$.

### 4.4 Kuvvet kümesi

Kuvvet kümesi (powerset) kümelerden oluşan bir kümedir: $S$'nin bütün alt kümelerinin kümesi. Boş küme ve kümenin kendisi de içindedir (ekrandan, 00:35:00):

$$S = \{a,b,c\}, \qquad 2^S = \{\emptyset, \{a\}, \{b\}, \{c\}, \{a,b\}, \{a,c\}, \{b,c\}, \{a,b,c\}\}$$

Eleman sayısı $|2^S| = 2^{|S|}$'dir; burada $2^3 = 8$.

### 4.5 Kartezyen çarpım

$A \times B$ yeni bir kümedir; elemanları sıralı ikililerdir. İkilinin ilk elemanı birinci kümeden, ikinci elemanı ikinci kümeden gelir. Eleman sayısı $|A \times B| = |A| \cdot |B|$'dir. Hocanın örneğinde $A = \{2,4\}$ iki elemanlı, $B$ üç elemanlıdır; çarpım altı elemanlıdır. <!-- BELİRSİZ: B kümesinin elemanları slaytta gösterildi, ilgili kare yok. -->

İkiden çok kümenin Kartezyen çarpımı da alınabilir; üç kümeyle üçlüler (triples) elde edilir.

## 5. Fonksiyonlar ve bağıntılar

### 5.1 Fonksiyonlar

Fonksiyonlar eşlemelerdir: tanım kümesindeki (domain) elemanları değer kümesindeki (range) elemanlara eşler. $f(1) = a$, "$f$, 1'i $a$'ya eşler" demektir. $f: A \to B$ gösterimi $f$'nin $A$'dan $B$'ye eşlediğini belirtir.

Hoca burada kendi anlatımını düzeltti: $f: A \to B$ yazmak, $A$'nın tam olarak tanım kümesi olduğu anlamına gelmez. Tanım kümesi $A$'nın tamamıysa $f$ **toplam fonksiyon** (total function), değilse **kısmi fonksiyon** (partial function) adını alır.

### 5.2 Bağıntılar

Bağıntı da bir kümedir; ikililerden oluşur (ekrandan, 00:40:00):

$$R = \{(x_1,y_1), (x_2,y_2), (x_3,y_3), \dots\}$$

$x_i R y_i$, "$x_i$, $y_i$ ile bağıntılıdır" diye okunur. Örneğin $R$ "büyüktür" ($>$) bağıntısıysa $2 > 1$, $3 > 2$, $3 > 1$ olduğu için $(2,1)$, $(3,2)$, $(3,1)$ bu kümededir.

### 5.3 Denklik bağıntısı ve denklik sınıfı

Bir bağıntı şu üç özelliği taşıyorsa **denklik bağıntısı** (equivalence relation) adını alır:

- Yansıma (reflexive): $x R x$.
- Simetri (symmetric): $x R y$ ise $y R x$.
- Geçişme (transitive): $x R y$ ve $y R z$ ise $x R z$.

Eşitlik bir denklik bağıntısıdır: $x = x$; $x = y$ ise $y = x$; $x = y$ ve $y = z$ ise $x = z$.

$x$'in **denklik sınıfı** (equivalence class), $x$ ile bağıntılı bütün $y$'lerin kümesidir; burada $R$'nin denklik bağıntısı olması gerekir. Hocanın örneğinde 1 kendisiyle ve 2 ile bağıntılıdır, başka hiçbir elemanla bağıntılı değildir; bu yüzden 1'in denklik sınıfı $\{1,2\}$'dir. 3 kendisiyle ve 4 ile bağıntılı olduğu için 3'ün denklik sınıfı $\{3,4\}$'tür. <!-- BELİRSİZ: Örnek bağıntının tam ikili listesi slaytta gösterildi, ilgili kare yok. -->

## 6. Çizgeler

### 6.1 Tanım

Çizge (graph) de kümelerden oluşur, ama burada iki küme vardır: düğüm kümesi (vertices, nodes) ve kenar kümesi (edges). Kenarlar düğümleri eşler. Slayttaki yönlü çizge şöyledir (ekrandan, 00:45:00):

$$V = \{a,b,c,d,e\}$$

$$E = \{(a,b), (b,c), (b,e), (c,a), (c,e), (d,c), (e,b), (e,d)\}$$

Bu iki küme birlikte çizgeyi oluşturur ve çizimle görselleştirilebilir.

Hoca önce etiketli çizgeyi düğüm adlarının yazıldığı çizge diye tanımladı, sonra bunu düzeltti: **etiketli çizgede** (labeled graph) kenarların etiketi vardır. Düğümler bir ülkenin şehirleriyse etiketler uzaklıklar olabilir; anlamı uygulamaya bağlıdır. Etiketli çizgede bir kenar üç bileşenlidir: iki düğüm ve etiket, örneğin $(a, b, \text{etiket})$.

### 6.2 Yürüyüş, yol, basit yol

**Yürüyüş** (walk), ardışık komşu kenarlardan oluşan bir dizidir. Örneğin $e$'den başlayıp $e \to d$, $d \to c$, $c \to a$ kenarlarını izlemek bir yürüyüştür; kenarların birbirine bağlı olması gerekir.

**Yol** (path), hiçbir kenarın tekrarlanmadığı yürüyüştür (ekrandan, 01:05:00). Bir yoldan gidip aynı kenardan geri dönülürse bu artık yol değildir.

**Basit yol** (simple path) ayrıca hiçbir düğümün de tekrarlanmadığı yoldur.

### 6.3 Döngüler

**Döngü** (cycle), bir düğümden kendisine giden yürüyüştür; başlangıç düğümüne **taban** (base) denir. Örneğin taban $b$ ise $b \to c \to a \to b$ bir döngüdür.

**Basit döngüde** (simple cycle) yalnız taban düğüm tekrarlanır, başka hiçbir düğüm tekrarlanmaz.

### 6.4 Euler turu

**Euler turu** (Euler tour), her kenarı tam bir kez içeren döngüdür. Hoca bu tür soruların bulmacalarda adı konmadan sorulduğunu belirtti: her kenarın üzerinden bir kez geçip başlangıca dönmek istenir.

Slayttaki çizgede taban $e$'dir ve kenarlar numaralanmıştır (ekrandan, 00:50:00):

| Sıra | Kenar |
|---|---|
| 1 | $e \to d$ |
| 2 | $d \to c$ |
| 3 | $c \to a$ |
| 4 | $a \to b$ |
| 5 | $b \to c$ |
| 6 | $c \to e$ |
| 7 | $e \to b$ |
| 8 | $b \to e$ |

Sekiz kenarın her biri bir kez kullanılmış ve yürüyüş $e$'de bitmiştir.

### 6.5 Hamilton döngüsü

**Hamilton döngüsü** (Hamiltonian cycle), bütün düğümleri içeren basit döngüdür. Hoca burada "kenar mı düğüm mü tekrarlanmaz" diye kısa bir duraksama yaşadı ve düğüm olduğunu netleştirdi: basit döngüde yalnız taban düğüm tekrarlanır; Hamilton döngüsü bu koşulu sağlar ve bütün düğümleri içerir.

### 6.6 Bütün basit yolları bulma

Çizgeler üzerinde tanımlanan problemlerden biri, bir başlangıç düğümünden çıkan bütün basit yolları bulmaktır. Hoca başlangıcı $c$ alarak şöyle ilerledi:

- $c$'den $a$'ya ve $e$'ye kenar vardır; $(c,a)$ ve $(c,e)$ basit yollardır.
- $a$'dan $b$'ye gidilebildiği için $(c,a),(a,b)$ de bir basit yoldur.
- $e$'den $b$'ye ve $d$'ye gidilebildiği için $(c,e),(e,b)$ ve $(c,e),(e,d)$ listeye eklenir.
- $(c,a),(a,b)$ yolunda $b$'den $e$'ye gidilebilir; $(c,a),(a,b),(b,e)$ eklenir.
- $(c,e),(e,b)$ yolunda $b$'deyiz, ama $e$ zaten ziyaret edildiği için $(b,e)$ eklenmez.

Liste bu biçimde, tekrar eden düğüm oluşmayacak şekilde genişletilir. <!-- BELİRSİZ: Slayttaki tam basit yol listesi; ilgili kare yok. -->

## 7. Ağaçlar

Ağaçlar (trees) özel kısıtlamaları olan çizgelerdir. En önemlisi, ağaçta döngü yoktur. Genellikle köklü ağaçlarla (rooted tree) çalışılır.

- Bir düğümden başka bir düğüme doğrudan ulaşılabiliyorsa ilkine **ebeveyn** (parent), ikincisine **çocuk** (child) denir.
- Hiç çocuğu olmayan düğüm **yapraktır** (leaf).
- Kök **düzey 0**'dadır (level 0). Kökten doğrudan ulaşılan düğümler düzey 1'dedir; önceki düzeyden ulaşılan düğümler bir sonraki düzeydedir.
- **Yükseklik** (height), kökten en derin yaprağa kadar olan kenar sayısıdır.

Slayttaki örnekte kökün üç çocuğu vardır; düzeyler 0'dan 3'e kadar gider ve ağacın yüksekliği 3'tür, çünkü en derin yaprağa üç kenarla ulaşılır (ekrandan, 01:10:00).

**İkili ağaç** (binary tree): hoca İngilizcede "binary" sözcüğünün iki anlamına geldiğini belirterek her düğümün iki çocuğu olduğunu söyledi; tümevarım örneğinde ise "en çok iki çocuk" ifadesini kullandı.

> **Ders sonrası not:** Hoca ilk tanımda her düğümün "tam iki" çocuğu olduğunu söyledi; doğrusu, ikili ağaçta her düğümün **en çok** iki çocuğu vardır. Hocanın tümevarım örneğindeki ağaçta da tek çocuklu ve çocuksuz düğümler bulunur (ekrandan, 01:20:00).

Hoca bir de **alt ağaç** (subtree) tanımını kaynaktan okuyarak verdi: bir ikili ağacın alt ağacı, ağaçtaki bir düğüm ve o düğümün bütün torunlarından (çocukları, çocuklarının çocukları vb.) oluşan ağaçtır. Ağacın kendisi de kendisinin bir alt ağacıdır.

## 8. İspat teknikleri

Derste iki ispat tekniği işlendi: tümevarımla ispat (proof by induction) ve çelişkiyle ispat (proof by contradiction). Yapıcı ispat (proof by construction) gibi başka teknikler de vardır; hoca bunların çok basit olduğunu ve kitaptan okunmasını söyledi.

### 8.1 Tümevarım

Slayttaki tanım (ekrandan, 01:15:00): $P_1, P_2, P_3, \dots$ önermelerimiz olsun. Eğer

- bir $b$ için $P_1, P_2, \dots, P_b$ doğruysa ve
- her $k \ge b$ için $P_1, P_2, \dots, P_k$ önermeleri $P_{k+1}$'i gerektiriyorsa,

o zaman her $P_i$ doğrudur.

### 8.2 Tümevarımla ispatın adımları

- **Tümevarım tabanı** (inductive basis): doğru olduğu bilinen $P_1, \dots, P_b$ önermeleri bulunur.
- **Tümevarım hipotezi** (inductive hypothesis): her $k \ge b$ için $P_1, \dots, P_k$'nın doğru olduğu varsayılır.
- **Tümevarım adımı** (inductive step): $P_{k+1}$'in doğru olduğu gösterilir. Bu sırada taban ve hipotez kullanılabilir.

İlk iki adımda yalnız bir şey bulunur ya da varsayılır; asıl iş son adımdadır.

### 8.3 Örnek: ikili ağacın yaprak sayısı

**Teorem:** $n$ yükseklikli bir ikili ağacın en çok $2^n$ yaprağı vardır (ekrandan, 01:20:00).

Slayttaki ağaç 3 yüksekliklidir. Yapraklar sayılınca 6 bulunur; $2^3 = 8$ ve $6 \le 8$. Bunu görmek kolaydır, ama genel olarak ispatlanması gerekir.

**İspat:** $L(i)$, $i$ yüksekliğindeki herhangi bir alt ağacın en çok yaprak sayısı olsun. Gösterilmek istenen $L(i) \le 2^i$'dir.

- **Taban:** $L(0) = 1$. Yükseklik 0'da yalnız kök düğüm vardır.
- **Hipotez:** $0 \le i \le k$ için $L(i) \le 2^i$ olduğu varsayılır. Özellikle $k$ düzeyinde en çok $2^k$ yaprak vardır.
- **Adım:** $L(k+1) \le 2^{k+1}$ gösterilmelidir. Her düğümün en çok iki çocuğu olduğu için $k$ düzeyindeki her yaprağa en çok iki düğüm eklenir. Bu yüzden (ekrandan, 01:30:00):

$$L(k+1) \le 2 \cdot L(k) \le 2 \cdot 2^k = 2^{k+1}$$

Böylece tümevarım tamamlanır.

> **Ders sonrası not:** Hoca anlatırken birkaç yerde "$L_i$, $2^i$'den küçüktür" dedi; doğrusu "küçük ya da eşittir" ($\le$) biçimindedir. Slayttaki eşitsizlikler de $\le$ ile yazılmıştır.

### 8.4 Tümevarım ve özyineleme

Tümevarım özyinelemeyle (recursion) ilişkilidir. Bazı fonksiyonlar kendileri kullanılarak tanımlanır; örneğin

$$f(n) = f(n-1) + f(n-2)$$

$f(0)$ ve $f(1)$ başlangıç değerleri tanımlanırsa $f(2)$, $f(3)$, $f(4)$ sırayla hesaplanabilir. Başlangıç değerleri değişirse bütün değerler değişir.

### 8.5 Çelişkiyle ispat

Hoca bu tekniği derste çok kullanacaklarını vurguladı.

> **Hocanın vurgusu:** Çelişkiyle ispat bu derste çok kullanılacaktır.

$P$ önermesinin doğru olduğu ispatlanmak istensin. $P$'nin yanlış olduğu varsayılır. Bu varsayımdan yanlış bir sonuca (çelişkiye) varılır. Öyleyse $P$ doğru olmalıdır.

### 8.6 Rasyonel sayı ve kanonik biçim

Örnek teorem: $\sqrt{2}$ rasyonel bir sayı değildir. İspattan önce hoca rasyonel sayının tanımını kaynaktan açtı (ekrandan, 01:35:00 ve 01:40:00):

- Rasyonel sayı, bir pay $p$ ile sıfırdan farklı bir payda $q$ olmak üzere iki tamsayının bölümü $p/q$ olarak yazılabilen sayıdır; örneğin $3/7$.
- Her tamsayı rasyoneldir, çünkü $n = n/1$ biçiminde yazılabilir.
- Rasyonel olmayan gerçel sayıya irrasyonel denir.
- **İndirgenemez kesir:** Her rasyonel sayı, $a$ ile $b$ aralarında asal tamsayılar ve $b > 0$ olmak üzere tek bir biçimde indirgenemez bir $a/b$ kesri olarak yazılabilir. Buna rasyonel sayının **kanonik biçimi** denir.
- Aralarında asal (coprime): $a$ ve $b$'yi birlikte bölen tek pozitif tamsayı 1'dir; ortak çarpanları yoktur.

Hoca örnek olarak $3/2$'nin ortak çarpanı olmadığını, $6/4$'ün ise $3/2$'ye sadeleştiğini gösterdi.

> **Ders sonrası not:** Hoca bir an "$6/4$ rasyonel sayı değil" dedi, sonra düzeltti. Doğrusu: $6/4$ rasyoneldir, yalnız kanonik biçimde değildir; kanonik biçimi $3/2$'dir.

### 8.7 $\sqrt{2}$'nin rasyonel olmadığının ispatı

Çelişki için $\sqrt{2}$'nin rasyonel olduğu varsayılır. O zaman ortak çarpanı olmayan $n$ ve $m$ tamsayıları vardır ve (ekrandan, 01:45:00):

$$\sqrt{2} = \frac{n}{m}$$

- İki tarafın karesi alınıp düzenlenir: $2m^2 = n^2$.
- Sağ taraf 2 çarpanını içerdiği için $n^2$ çifttir. $n^2$ çiftse $n$ de çifttir: $n = 2k$.
- Yerine konunca $n^2 = 4k^2$, yani $2m^2 = 4k^2$; sadeleştirince $m^2 = 2k^2$.
- Öyleyse $m^2$ çifttir, dolayısıyla $m$ de çifttir: $m = 2p$.
- Sonuç: $m$ ve $n$'nin ortak çarpanı 2'dir. Bu, ortak çarpan olmadığı varsayımıyla çelişir.

Hangi $n$ seçilirse seçilsin $m$ ile ortak 2 çarpanı çıkar; sayının kanonik biçimi bulunamaz. Demek ki $\sqrt{2}$ rasyonel değildir.

## 9. Diller, alfabeler ve dizgiler

### 9.1 Dil nedir

Bu derste **dil** (language) yalnızca bir kümedir: dizgilerden (string) oluşan bir küme. **Dizgi**, bir alfabedeki sembollerden oluşan bir dizidir. Örneğin alfabe İngiliz harfleri $\Sigma = \{a, b, c, \dots, z\}$ olsun. "cat", "dog", "house" bu alfabeden elde edilen dizgilerdir; bunlardan bir küme kurulursa bir dil elde edilir.

Diller hesaplama problemlerini tanımlamak için kullanılacaktır. Örneğin PRIMES asal sayılar kümesidir; 2, 3, 5 bu kümededir. "323 asal mı?" sorusu yerine "323, PRIMES kümesinde (dilinde) mi?" diye sorulur. Benzer biçimde çift sayılar da bir dildir. Böylece bir hesaplama, küme üyeliği sorusuna çevrilir.

### 9.2 Alfabeler ve dizgiler

**Alfabe**, dizgi kurmak için kullanılabilecek sembollerin kümesidir (ekrandan, 02:10:00). Örnek alfabe $\Sigma = \{a, b\}$. Bu alfabeden $a$, $ab$, $abba$, $aaabbbaabab$ gibi dizgiler kurulur. Dizgiler dizgi değişkenlerine atanabilir: $u = ab$, $v = bbbaaa$, $w = abba$.

Örnek alfabeler:

- Onluk sayılar alfabesi: $\{0, 1, \dots, 9\}$; onluk sayılar kurulur.
- İkilik sayılar alfabesi: $\{0, 1\}$; ikilik sayılar kurulur.
- Birli sayılar (unary numbers) alfabesi: $\{1\}$. Tek sembol vardır ve her şey 1'lerle yazılır. Örneğin 3 sayısı $111$ ile gösterilir; 1'lerin sayısı sayının kendisidir.

> **Ders sonrası not:** Hoca onluk alfabeyi "1'den 9'a kadar sayılar" diye söyledi; doğrusu $\{0, 1, \dots, 9\}$'dur. Dersteki EVEN/ODD slaytında da alfabe $\Sigma = \{0,1,2,\dots,9\}$ olarak yazılıdır (ekrandan, 02:25:00).

### 9.3 Dizgi işlemleri

- **Birleştirme** (concatenation): $w = a_1 a_2 \cdots a_n$ ve $v = b_1 b_2 \cdots b_m$ ise $wv = a_1 \cdots a_n b_1 \cdots b_m$; önce $w$'nin sembolleri, hemen ardından $v$'nin sembolleri yazılır.
- **Ters çevirme** (reverse): $w^R$, sembollerin ters sırada yazılmasıdır.
- **Uzunluk** (length): $|w|$, dizgideki sembol sayısıdır; $|abba| = 4$. Birleştirmenin uzunluğu uzunlukların toplamıdır: $|uv| = |u| + |v|$.

### 9.4 Boş dizgi

Hiç harfi olmayan dizgiye **boş dizgi** (empty string, null string) denir ve $\varepsilon$ ya da $\lambda$ ile gösterilir (ekrandan, 02:15:00). Uzunluğu sıfırdır: $|\varepsilon| = 0$. Etkisiz (nötr) elemandır; bir dizgiyle birleştirilince sonuç dizginin kendisidir ve dizginin herhangi bir yerine konabilir:

$$\varepsilon w = w \varepsilon = w, \qquad \varepsilon abba = abba\varepsilon = ab\varepsilon ba = abba$$

### 9.5 Alt dizgi, önek, sonek

**Alt dizgi** (substring), ardışık karakterlerden oluşan bir parçadır. $abbab$ dizgisinde baştaki $ab$ bir alt dizgidir. Dizginin kendisi de kendisinin alt dizgisidir; boş dizgi de bir alt dizgidir.

**Önek** (prefix), dizginin başından başlayan alt dizgidir: $abbab$ için $a$, $ab$, $abb$, … ve dizginin kendisi öneklerdir. **Sonek** (suffix), dizginin sonunda biten alt dizgidir: $b$, $ab$, $bab$, … soneklerdir. Boş dizgi hem önek hem sonektir.

### 9.6 Dizgi kuvveti

$w^n$ gösteriminde $w$ bir sayı değil, bir dizgidir; bu yüzden matematiksel üs değil, $n$ kez birleştirme anlamına gelir. Örneğin $(abba)^2 = abbaabba$. Tanım gereği $w^0 = \varepsilon$; örneğin $(abba)^0 = \varepsilon$.

### 9.7 Yıldız ve artı işlemleri

$\Sigma^*$, $\Sigma$ alfabesinden elde edilebilen bütün olası dizgilerin kümesidir; semboller istenen sayıda ve istenen sırada kullanılabilir (ekrandan, 02:20:00):

$$\Sigma = \{a, b\}, \qquad \Sigma^* = \{\varepsilon, a, b, aa, ab, ba, bb, aaa, aab, \dots\}$$

Bu küme sonsuzdur ve boş dizgiyi içerir. **Artı işlemi** $\Sigma^+$ yıldıza çok benzer; tek fark boş dizgiyi içermemesidir: $\Sigma^+ = \Sigma^* - \{\varepsilon\}$.

### 9.8 Bir alfabe üzerindeki diller

$\Sigma$ alfabesi üzerinde bir dil, $\Sigma^*$'ın herhangi bir alt kümesidir (ekrandan, 02:30:00). $\Sigma = \{a, b\}$ için şunların her biri bir dildir:

- $\{\}$ (boş dil)
- $\{\varepsilon\}$
- $\{a, aa, aab\}$
- $\{\varepsilon, abba, baba, aa, ab, aaaaaa\}$

Yani $\Sigma^*$'tan istenen dizgiler seçilir ve seçilenler bir dil oluşturur.

### 9.9 Dil örnekleri

**Sonsuz bir dil:** $L = \{a^n b^n : n \ge 0\}$. Aynı $n$ kullanıldığı için $a$'ların ve $b$'lerin sayısı eşittir. $n = 0$ için boş dizgi elde edilir, yani $\varepsilon \in L$. $n$ (bir tamsayı) değiştirilerek dilin elemanları elde edilir: $ab$, $aabb$, $aaaaabbbbb$ ($n = 5$) vb.

**Asal sayılar:** Alfabe $\{0, 1, \dots, 9\}$ ve dil PRIMES. Bütün asal sayıları listelemek mümkün değildir; asal sayıların hepsini veren bir kural yoktur. Bu yüzden dil betimlenir: $PRIMES = \{x : x \in \Sigma^* \text{ ve } x \text{ asaldır}\}$.

**Çift ve tek sayılar** (ekrandan, 02:25:00):

$$EVEN = \{x : x \in \Sigma^* \text{ ve } x \text{ çifttir}\} = \{0, 2, 4, 6, \dots\}$$

$$ODD = \{x : x \in \Sigma^* \text{ ve } x \text{ tektir}\} = \{1, 3, 5, 7, \dots\}$$

**İşlemler de dil olarak yazılabilir.** Birli sayılarla alfabe $\Sigma = \{1, +, =\}$ olsun. Toplama dili:

$$ADDITION = \{x + y = z : x = 1^n,\ y = 1^m,\ z = 1^k,\ n + m = k\}$$

($n, m \ge 0$). $11 + 111 = 11111$ ($2 + 3 = 5$) bu dildedir, yani geçerli bir toplamadır. $2 + 3 = 4$ gibi geçerli olmayan bir toplama dilde değildir. Toplama dili sonsuz bir dildir.

**Kare alma dili:** Alfabe $\{1, \#\}$; $\#$ kuvvet sembolü olarak kullanılır.

$$SQUARES = \{x \# y : x = 1^n,\ y = 1^m,\ m = n^2\}$$

$11\#1111$ ($2$ ve $4$) dildedir, çünkü $4 = 2^2$. $111\#1111$ ($3$ ve $4$) dilde değildir, çünkü 4, 3'ün karesi değildir. Dil bütün sayıları ve karelerini bu gösterimle içerir.

### 9.10 Boş dil ile boş dizgi

Hoca bu iki kavramın sık karıştırıldığını vurguladı. Boş küme (boş dil) $\emptyset = \{\}$ bir kümedir ve elemanı yoktur. Boş dizgi ise sembolü olmayan bir dizgidir. Yalnız boş dizgiyi içeren dil $\{\varepsilon\}$ boş değildir.

$$|\emptyset| = |\{\}| = 0, \qquad |\{\varepsilon\}| = 1, \qquad |\varepsilon| = 0$$

> **Hocanın vurgusu:** $\{\varepsilon\}$ boş küme değildir; içinde bir eleman vardır ve küme boyutu 1'dir. Boş dizginin kendi uzunluğu ise 0'dır.

## 10. Dil işlemleri

Diller küme olduğu için bütün küme işlemleri dillerde de kullanılır: birleşim, kesişim, fark ve tümleyen. Bunlara ek olarak dillere özgü işlemler tanımlanır.

### 10.1 Ters

$L^R = \{w^R : w \in L\}$; dildeki her dizginin tersinden oluşan kümedir (ekrandan, 02:35:00).

$$\{ab, aab, baba\}^R = \{ba, baa, abab\}$$

$$L = \{a^n b^n : n \ge 0\} \Rightarrow L^R = \{b^n a^n : n \ge 0\}$$

### 10.2 Birleştirme

$L_1 L_2 = \{xy : x \in L_1, y \in L_2\}$: birinci dilden bir dizginin arkasına ikinci dilden bir dizgi eklenir. Hocanın örneğinde birinci dil üç, ikinci dil iki elemanlıdır; birinci dilin her elemanı ikinci dilin her elemanıyla birleştirilir ve sonuç $3 \cdot 2 = 6$ elemanlıdır. Hoca bunun Kartezyen çarpıma benzediğini belirtti. Altyazıdaki parçalar ($ab$, $aaa$, …) slayttaki örneğin $\{a, ab, ba\}\{b, aa\} = \{ab, aaa, abb, abaa, bab, baaa\}$ olduğunu düşündürüyor. <!-- BELİRSİZ: Kümelerin elemanları slayttan doğrulanamadı; ilgili kare yok. Sonuç kümesi bu varsayımla python ile hesaplandı. -->

### 10.3 Kuvvet

$L^n$, aynı dilin $n$ kez kendisiyle birleştirilmesidir. Örneğin $\{a,b\}^3$ için önce iki kopya birleştirilir, sonra sonuç üçüncü kopyayla birleştirilir:

$$\{a,b\}^3 = \{aaa, aab, aba, abb, baa, bab, bba, bbb\}$$

(sonuç kümesi eklendi, python ile doğrulandı). Tanım gereği, hangi dil olursa olsun $L^0 = \{\varepsilon\}$.

Örnek: $L = \{a^n b^n : n \ge 0\}$ ise $L^2 = \{a^n b^n a^m b^m : n, m \ge 0\}$. Birinci ve ikinci parçadaki sayıların aynı olması gerekmez; örneğin birinci parçadan $aabb$, ikinci parçadan $aaabbb$ gelebilir.

> **Ders sonrası not:** Hoca örnek verirken ikinci parçayı "$aabbb$" diye söyledi; bu dizgi $a^n b^n$ biçiminde değildir. İkinci parça da $a^m b^m$ biçiminde olmalıdır (örneğin $aaabbb$).

### 10.4 Yıldız kapanışı (Kleene yıldızı)

Yıldız kapanışı (star closure, Kleene star), $L$'den kurulabilen bütün dizgilerdir (ekrandan, 02:40:00):

$$L^* = L^0 \cup L^1 \cup L^2 \cup \cdots$$

Bu çok büyük (sonsuz) bir kümedir ve dildeki dizgilerin istenen sayıda, bütün olası birleştirmelerini içerir. $L^0$ dahil olduğu için boş dizgi her zaman $L^*$'tadır. Slayttaki örnek:

$$\{a, bb\}^* = \{\underbrace{\varepsilon}_{L^0},\ \underbrace{a, bb}_{L^1},\ \underbrace{aa, abb, bba, bbbb}_{L^2},\ \underbrace{aaa, aabb, abba, abbbb, \dots}_{L^3}, \dots\}$$

$L^2$ iki kopyanın birleştirilmesidir; $L^3$, $L^1$ ile $L^2$'nin birleştirilmesidir; $L^4$, $L$ ile $L^3$'ün birleştirilmesidir ve bu böyle sürer.

### 10.5 Artı kapanışı

Artı kapanışı (positive closure) yıldız kapanışına çok benzer; tek fark $L^0$'ın, yani boş dizginin otomatik olarak eklenmemesidir:

$$L^+ = L^1 \cup L^2 \cup \cdots$$

> **Ek bilgi (derste anlatılmadı):** $L$ zaten $\varepsilon$ içeriyorsa $L^+$ de $\varepsilon$ içerir; bu durumda $L^+ = L^*$ olur. Genel olarak $L^* = L^+ \cup \{\varepsilon\}$ ve $L^+ = L L^*$ eşitlikleri geçerlidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 02:29:37): Alfabe ile yıldızlı alfabe arasındaki fark nedir?

> **Cevap (derste verildi):** Alfabe yalnız sembolleri içerir, örneğin $\{a, b\}$. Yıldızlı alfabe $\Sigma^*$ bu sembollerle elde edilebilen bütün dizgilerin kümesidir: $a$, $aa$, $ab$, $ba$, … Boş dizgi de bu kümededir (ekrandan, 02:30:00).

**Soru 2** (ekrandan, 01:20:00): $n$ yükseklikli bir ikili ağacın en çok $2^n$ yaprağı olduğunu tümevarımla ispatlayın.

> **Çözüm (derste verildi):** $L(i)$, $i$ yüksekliğindeki bir alt ağacın en çok yaprak sayısı olsun. Taban $L(0) = 1$. Hipotez: $i \le k$ için $L(i) \le 2^i$. Adım: her yaprağa en çok iki çocuk eklenebildiği için $L(k+1) \le 2L(k) \le 2 \cdot 2^k = 2^{k+1}$ (ekrandan, 01:30:00).

**Soru 3** (ekrandan, 01:45:00): $\sqrt{2}$'nin rasyonel olmadığını çelişkiyle ispatlayın.

> **Çözüm (derste verildi):** $\sqrt{2} = n/m$, ortak çarpan yok varsayılsın. $2m^2 = n^2 \Rightarrow n$ çift, $n = 2k \Rightarrow m^2 = 2k^2 \Rightarrow m$ çift, $m = 2p$. $n$ ve $m$'nin ortak çarpanı 2 çıkar; çelişki.

**Soru 4** (ekrandan, 00:35:00): $S = \{a, b, c\}$ kümesinin kuvvet kümesini yazın ve eleman sayısını bulun.

> **Çözüm (derste verildi):** $2^S = \{\emptyset, \{a\}, \{b\}, \{c\}, \{a,b\}, \{a,c\}, \{b,c\}, \{a,b,c\}\}$, $|2^S| = 2^{|S|} = 2^3 = 8$.

**Soru 5** (ekrandan, 00:50:00): Slayttaki yönlü çizgede ($E = \{(a,b),(b,c),(b,e),(c,a),(c,e),(d,c),(e,b),(e,d)\}$) taban $e$ olmak üzere bir Euler turu bulun.

> **Çözüm (derste verildi):** $e \to d \to c \to a \to b \to c \to e \to b \to e$; sekiz kenarın her biri bir kez kullanılır.

## Dersin Toparlaması

Bu giriş dersinde önce dersin amacı belirlendi: hesaplama modellerini tanımlamak, güçlerini karşılaştırmak, hangi problemlerin çözülebildiğini ve ne kadar zamanda çözülebildiğini incelemek. Otomatlar geçici belleklerine göre üç sınıfa ayrıldı: belleksiz sonlu otomat, yığıtlı otomat ve sınırsız rastgele erişimli belleği olan Turing makinesi. En güçlü model olan Turing makinesinin bile çözemediği problemlerin bulunduğu ve bunun ders boyunca ispatlanacağı belirtildi.

Ardından dersin matematiksel altyapısı gözden geçirildi: kümeler, kuvvet kümesi, Kartezyen çarpım, fonksiyonlar, bağıntılar ve denklik sınıfları, çizgeler (yol, döngü, Euler turu, Hamilton döngüsü) ve ağaçlar. Tümevarımla ve çelişkiyle ispat birer örnekle çalışıldı. Son bölümde dil kavramı tanıtıldı: dil bir dizgi kümesidir ve hesaplama problemleri dil üyeliği sorusuna dönüştürülür. Dizgi işlemleri, $\Sigma^*$ ve $\Sigma^+$, boş dil ile boş dizgi farkı ve dil işlemleri (ters, birleştirme, kuvvet, yıldız ve artı kapanışı) işlendi. Bir sonraki derste belirlenimci sonlu otomatlar (DFA) ve belirlenimci olmayan sonlu otomatlar (NFA) işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
