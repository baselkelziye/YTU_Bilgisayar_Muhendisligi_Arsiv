# Ders 12 Genişletilmiş Notu: Hiyerarşik Kümeleme, Linkage Yöntemleri ve Kümeleme Kalitesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri: veri madenciliği stratejileri ve kümeleme
- 2. Hiyerarşik kümeleme: agglomerative ve divisive
- 3. AGNES ve DIANA: beş nesneli örnek
- 4. Dendrogram
- 5. Kümeler arası uzaklık ölçüleri
- 6. Linkage yöntemlerinin adları ve aykırı değer sorunu
- 7. Ward (varyans) yöntemi ve centroid yöntemi
- 8. Kümeleme kalitesi: iç ölçütler ve saflık
- 9. Sayısal örnek: beş noktanın single ve complete linkage ile kümelenmesi
- 10. Alıştırma: uzaklık matrisi verilen beş örnek
- Örnek Sorular

## 1. Dersin yeri: veri madenciliği stratejileri ve kümeleme

Ders, dönem başında çizilen "veri madenciliği stratejileri" şemasını hatırlatarak başlar (ekrandan, 00:15:00). Stratejiler üç kola ayrılmıştı:

- **Eğiticili öğrenme (supervised learning):** Bu kısım uzun süre işlendi ve üç sınıflandırıcı öğrenildi: karar ağacı (decision tree), naive Bayes ve k-en yakın komşu (k-nearest neighbor). Bu derslerde yalnız kategorik çıktılı sınıflandırma örnekleri yapıldı.
- **Eğiticisiz kümeleme (unsupervised clustering):** Elimizde öznitelikleri olan ama sınıf etiketi olmayan gözlemler vardır. Etiketleme bir alan uzmanının oturup veriyi tek tek işaretlemesini gerektirir; bu oldukça maliyetli ve zaman alıcı bir iştir. Etiketsiz veriyle yapılabilecek şey, örnekleri birbirlerine benzerliklerine göre gruplamaktır.
- **Market sepeti analizi (market basket analysis):** Üçüncü kol.

Kümeleme kolunda önceki derste iki yöntem öğrenildi: K-means kümeleme ve EM (expectation maximization) kümeleme. Bu dersin konusu üçüncü yöntem olan **hiyerarşik kümeleme**dir. Slaytın kapağında da başlık "Hierarchical Clustering" olarak görünür (ekrandan, 00:15:00).

## 2. Hiyerarşik kümeleme: agglomerative ve divisive

Hiyerarşik kümeleme algoritmaları da örnekleri birbirlerine olan benzerliklerine göre gruplar; farkı, bu gruplamayı ağaç benzeri bir yapı ile yapmalarıdır. Hiyerarşik yöntemler iki gruba ayrılır:

- **Agglomerative (birleştirmeye dayalı):** Bottom-up (aşağıdan yukarıya) strateji izler. Ağacı aşağıdan yukarıya doğru kurar; örnekleri ve grupları birleştirerek bir bütüne doğru gider.
- **Divisive (bölmeye dayalı):** Top-down (yukarıdan aşağıya) strateji izler. Başta elde bir veri bütünü vardır; bu bütün, birbirine daha az benzeyen gruplar ayrılarak parçalanır.

Hoca bu iki strateji içinde en akla yatkın ve kolay kurgulanabilen yapının agglomerative yapı olduğunu söyler.

### 2.1 Agglomerative yöntemin alt grupları

Agglomerative yaklaşım derste üç başlık altında ele alınır:

- **Linkage yöntemleri:** Kümelerin birbirine benzerliği (uzaklığı) belirli bir bağlantı kuralıyla ölçülür. Üç türü vardır: single linkage, complete linkage ve average linkage.
- **Varyans yöntemi (Ward yöntemi):** Küme içi varyans ölçülerek ilerlenir.
- **Centroid yöntemi:** Küme merkezleri kullanılır.

Bu dersin asıl hedefi, agglomerative yapı içinde linkage yöntemlerini kullanarak hiyerarşik kümeleme yapmaktır.

### 2.2 Bottom-up stratejinin işleyişi

Slayttaki tanım şöyledir (ekrandan, 00:20:00): bu bottom-up strateji her nesneyi kendi kümesine yerleştirerek başlar, sonra bu atomik kümeleri giderek daha büyük kümelerde birleştirir; bu işlem bütün nesneler tek kümede toplanana ya da belirli sonlandırma koşulları sağlanana kadar sürer. Hiyerarşik kümeleme yöntemlerinin çoğu bu kategoridedir.

Hocanın anlatımıyla adımlar:

- Ağacın en altında her örnek (sample) kendi başına bir **atomik küme**dir. Atomik küme, içinde yalnız bir örnek bulunan kümedir.
- Atomik kümeler arasında benzerlik (similarity) hesaplanır.
- Birbirine en çok benzeyen kümeler adım adım birleştirilerek daha büyük kümeler oluşturulur. Her adım ağacın bir seviyesini oluşturur.
- Birleştirme bütün nesneler tek kümede kalana kadar sürdürülürse tamamlanmış bir ağaç (complete tree) elde edilir.

Ancak amaç her şeyi aynı kümeye koymak değildir. Amaç, bir **durma koşulu** tanımlayarak hiyerarşik yapı içinde kümeleri oluşturmaktır.

### 2.3 Divisive yöntem

Divisive yöntem slaytta "agglomerative hiyerarşik kümelemenin tersi" diye tanımlanır: bütün nesneler tek bir kümede başlar ("starting with all objects in one cluster") ve bu küme alt gruplara ayrılmaya çalışılır. Hoca bu alt grupları oluşturmanın kolay olmadığını vurgular: agglomerative yapı mantığa ve kurgulamaya daha açıkken, bir bütünü benzer alt gruplara bölmeyi kurgulamak zordur. Bu nedenle divisive yöntem derste yalnız teorik olarak tanıtılır.

## 3. AGNES ve DIANA: beş nesneli örnek

Slaytta beş nesneli bir veri seti örneği vardır: $\{a, b, c, d, e\}$ (ekrandan, 00:25:00). Hoca farklı kaynakların farklı terim kullandığını hatırlatır: burada "object" denen şey, derste "sample" (örnek) denen şeydir.

- Agglomerative yapı burada **AGNES** (Agglomerative Nesting) diye kısaltılır.
- Divisive yapı **DIANA** (Divisive Analysis) diye kısaltılır.

Slayttaki şema yatay bir adım ekseni üzerinde çizilmiştir. Üstteki ok soldan sağa (AGNES: Step 0 → Step 4), alttaki ok sağdan sola (DIANA: Step 0 → Step 4) gider. Şemadaki birleşmeler:

```text
Adım 0 (AGNES):  {a}  {b}  {c}  {d}  {e}      (atomik kümeler)
Adım 1:          {a,b}  {c}  {d}  {e}
Adım 2:          {a,b}  {c}  {d,e}
Adım 3:          {a,b}  {c,d,e}
Adım 4:          {a,b,c,d,e}
DIANA aynı ağacı ters yönde izler: Adım 0'da {a,b,c,d,e}, Adım 4'te atomik kümeler.
```

### 3.1 AGNES adım adım

- **Adım 0:** Her örnek atomik bir kümedir. Hoca slaytta a, b, c, d, e'nin etrafını çizerek her birinin tek elemanlı bir küme olduğunu gösterir. Bütün örneklerin birbirine benzerliği hesaplanır. Örnekler sayısalsa benzerlik yerine uzaklık da kullanılabilir: iki örnek arasındaki mesafe ne kadar azsa birbirlerine o kadar benzerdir.
- **Adım 1:** Varsayalım ki a ile b en benzeyen iki küme çıktı. Bu benzerlik seviyesinde ikisi birleştirilir ve $\{a, b\}$ kümesi oluşur. Birinci adımın sonunda elde dört küme vardır: $\{a,b\}$, $\{c\}$, $\{d\}$, $\{e\}$.
- **Adım 2:** Bütün kümeler arasında benzerlik yeniden ölçülür. d ile e en benzeyen iki küme olsun; birleştirilerek $\{d,e\}$ oluşur.
- **Adım 3 ve 4:** Birleştirme sürer: önce $\{c,d,e\}$, sonra $\{a,b,c,d,e\}$.

Hoca burada şu soruyu kendisi sorar: amaç hepsini aynı kümeye koymaksa bu kadar uğraşmaya ne gerek var? Cevap durma koşuludur. Örneğin "iki küme kalana kadar sürdür" denirse üçüncü adımın sonunda durulur ve iki küme elde edilir: $\{a,b\}$ ve $\{c,d,e\}$. Durma koşulu adım sayısı ya da küme sayısı olarak verilebileceği gibi, bir uzaklık ya da benzerlik eşiği olarak da verilebilir: "şu benzerlik ölçüsüne kadar birleştirmeleri gerçekleştir" gibi.

### 3.2 DIANA ve zorluğu

DIANA için adım 0, beş örneğin hepsinin tek kümede olduğu durumdur. Hoca işin zorluğunu burada açıklar: bu beş örneği, birbirine benzeyenleri aynı gruba alacak şekilde nasıl parçalayacağız? Agglomerative ağaç kurulduktan sonra "bunu şöyle bölerim" demek kolaydır, ama doğrudan beş örneği "a ile b bir gruba, c, d, e bir gruba" diye ikiye bölmeyi baştan kurgulamak kolay değildir. Bu yüzden hocaya göre yöntem biraz teoride kalır ve uygulamaya pek dökülemez.

## 4. Dendrogram

Hiyerarşik kümelemede ağaç benzeri yapı **dendrogram** adı verilen bir grafikle gösterilir. Hoca örnek olarak A, B, C, D, E, F, G, H, I gibi örnekleri düşünür: A ile B'den bir küme oluşur, sonra buna C katılır ve $\{A,B,C\}$ olur; dendrogram bu birleştirme işlemlerini temsil eden grafiktir. Uygulamalarda hiyerarşik kümelemenin nasıl yapıldığı bu tür bir dendrogramla gösterilecektir (bkz. Bölüm 9).

## 5. Kümeler arası uzaklık ölçüleri

### 5.1 Neden yeni bir uzaklık tanımı gerekiyor?

Hoca burada önemli bir soruyu açar. Önceki derslerin hepsinde bir örneğin başka bir örneğe uzaklığı hesaplandı: düzlemde iki örnek varsa, $i$ ve $j$ örnekleri arasındaki uzaklık $d_{ij}$ bulunur ve iki örneğin birbirine ne kadar benzediği bununla ifade edilir.

Hiyerarşik kümelemede işler değişir. Elinizde üç elemanlı bir $C_1$ kümesi, dört elemanlı bir $C_2$ kümesi olsun. Artık bu iki kümenin birbirine benzerliğini ya da uzaklığını hesaplamanız gerekir. Kümelerde birden fazla eleman olduğu için iki örnek arası uzaklık doğrudan kullanılamaz; bazı düzenlemeler gerekir. Bu ihtiyaç "kümeler arası uzaklık" (distance between clusters) başlığını doğurur.

### 5.2 Notasyon ve dört ölçü

Slaytta dört yaygın ölçü verilir (ekrandan, 00:35:00). Notasyon:

- $|p-p'|$: iki nesne ya da nokta, yani veri madenciliği terimiyle iki örnek arasındaki uzaklık. $p$ bir kümenin, $p'$ diğer kümenin elemanıdır.
- $m_i$: $C_i$ kümesinin ortalaması (merkez noktası).
- $n_i$: $C_i$ kümesindeki nesne sayısı.

Hoca bu formüllerin slaytta olmadığını, kendisinin yazacağını söyler ve tahtaya yazar (minimum uzaklık formülü ekranda görünür, ekrandan 00:35:00):

**1. Minimum uzaklık:**

$$d_{min}(C_i,C_j)=\min_{p\in C_i,\; p'\in C_j}|p-p'|$$

Bunun anlamı: $C_1$'de 3, $C_2$'de 4 örnek varsa, $C_1$'in her noktasının $C_2$'nin her noktasına uzaklığı hesaplanır. Bu uzaklıkların en küçüğü seçilir. Başka bir deyişle, iki kümenin birbirine en yakın iki elemanı arasındaki uzaklık iki kümenin uzaklığı kabul edilir.

**2. Maksimum uzaklık:**

$$d_{max}(C_i,C_j)=\max_{p\in C_i,\; p'\in C_j}|p-p'|$$

Minimumun tam tersidir. Aynı uzaklıklar bulunduktan sonra birbirine en uzak iki örnek arasındaki mesafe kümelerin uzaklığı olarak alınır.

**3. Ortalama merkez uzaklığı (mean distance):**

$$d_{mean}(C_i,C_j)=|m_i-m_j|$$

Her iki kümenin merkez noktası bulunur ve merkezlerin birbirine uzaklığı alınır. Hoca bunun centroid yöntemi diye anılan yönteme karşılık geldiğini söyler.

**4. Ortalama uzaklık (average distance):**

$$d_{avg}(C_i,C_j)=\frac{1}{n_i\,n_j}\sum_{p\in C_i}\sum_{p'\in C_j}|p-p'|$$

$i$ kümesinin bütün elemanlarının $j$ kümesinin bütün elemanlarına uzaklıkları hesaplanır, toplanır ve toplam mesafe sayısına ($n_i n_j$) bölünür; böylece ortalama mesafe bulunur.

> **Hocanın vurgusu:** İki örnek arasında uzaklık hesaplamak ayrı, iki küme arasında uzaklık hesaplamak ayrı bir şeydir. Küme birden fazla eleman içerdiği için bu yöntemler kullanılır.

## 6. Linkage yöntemlerinin adları ve aykırı değer sorunu

### 6.1 Adlandırma

Hiyerarşik kümeleme algoritmaları, kümeler arası uzaklığı hesaplamada kullanılan ölçüye göre farklı adlar alır:

- Kümeler arası uzaklıkta **minimum uzaklık** kullanılırsa yöntemin adı **single linkage** algoritmasıdır. Slayta göre (ekrandan, 00:30:00) AGNES'te $C_1$'deki bir nesne ile $C_2$'deki bir nesne, farklı kümelerden herhangi iki nesne arasındaki en küçük Öklid uzaklığını oluşturuyorsa $C_1$ ve $C_2$ birleştirilebilir. Bu single-linkage yaklaşımıdır: her küme içindeki bütün nesnelerle temsil edilir ve iki kümenin benzerliği farklı kümelere ait en yakın veri noktası çiftinin benzerliğiyle ölçülür.
- **Maksimum uzaklık** kullanılırsa yöntemin adı **complete linkage** algoritmasıdır. Slaytta (ekrandan, 00:40:00) $d_{max}(C_i,C_j)$ kullanan algoritmaya bazen "en uzak komşu kümeleme algoritması" (farthest-neighbor clustering algorithm) dendiği yazar. Kümeleme süreci, en yakın kümeler arasındaki maksimum uzaklık keyfi bir eşiği aştığında sonlandırılırsa buna complete-linkage algoritması denir. İki küme arasındaki uzaklık, iki kümedeki en uzak düğümlerle belirlenir.
- **Average linkage** ortalamayı alarak iki küme arasında bir mesafe bulur.

Hoca bunu iki kümeli bir çizimle (her kümede iki-üç örnek) özetler: single linkage en yakın iki eleman arasındaki uzaklığı, complete linkage en uzak iki eleman arasındaki uzaklığı, average linkage bütün uzaklıkların ortalamasını alır. Bunlar literatürdeki alternatiflerdir. Örneğin Weka'da hiyerarşik kümeleme algoritması seçildiğinde hangi mesafe ölçüsünün kullanılacağı parametreler arasından belirlenebilir.

### 6.2 Single ve complete linkage'ın dezavantajı

Hoca sınıfa şu soruyu sorar: single ve complete linkage çok yaygın kullanılır ama bir dezavantajları vardır; bu nedir? Bir öğrenci "ayrık noktalar", ardından "aykırı noktalar, aykırı değerler" diye cevap verir ve hoca doğrular.

Hocanın verdiği örnek şöyledir: bir kümenin örnekleri birbirine yakın, belli bir bölgede toplanmıştır; ama kümenin içinde bir örnek ana gruptan uzakta durmaktadır. Diğer kümenin örnekleri de kendi yönünde toplanmıştır, onun da bir örneği ana gruptan ayrı yerleşmiştir. İki kümenin uzaklığını bu iki aykırı nokta arasındaki uzaklık belirler. Yani single linkage ve complete linkage aykırı değerlere ve gürültüye çok hassas yöntemlerdir.

Slayttaki ifade (ekrandan, 00:45:00): minimum ve maksimum ölçüler kümeler arası uzaklığı ölçmede iki **uç noktayı** temsil eder; aykırı değerlere ya da gürültülü veriye aşırı duyarlı olma eğilimindedirler. Mean ya da average uzaklık kullanmak, minimum ile maksimum arasında bir uzlaşmadır ve aykırı değer duyarlılığı sorununu aşar.

Peki neden bu kadar yaygın kullanılırlar? Hocanın açıklaması: başta bütün örnekler arasındaki mesafeler bir kez hesaplandıktan sonra fazladan iş yapmaya gerek kalmaz. İşlem karmaşıklığı daha az olduğu için literatürde yaygın olarak tercih ediliyor olabilirler.

**Soru:** Aykırı değerleri önceden ayıklayıp sonra bu işlemi yapsak olmaz mı?
**Cevap:** Olabilir, ama o zaman her küme için ayrı bir aykırı değer analizi yapmak gerekir. Bunun yerine farklı bir linkage yöntemi de kullanılabilir. Örneğin average linkage bu duyarlılıktan kurtarır; ancak orada da çok fazla hesaplama gerekir: aynı uzaklıklar hesaplanır, üstüne bir de ortalama alınır.

## 7. Ward (varyans) yöntemi ve centroid yöntemi

Baştaki sınıflandırmada geçen varyans yöntemi ve Ward yöntemi kısaca anlatılır. Oluşturulan her kümenin bir merkezi hesaplanır. Örneklerin bu küme merkezine olan uzaklıkları üzerinden bir varyans hesaplanır. Bu varyans, kümenin merkeze yakın mı toplandığını yoksa yayıldığını mı gösteren bir göstergedir ve gruplama buna göre düzenlenir. Ward yönteminde örneklerin küme merkezine uzaklıklarının ortalaması alınarak küme içi yayılım hesaplanır.

Centroid yönteminde ise mean distance kullanılır: iki kümenin $m_1$ ve $m_2$ merkezleri vardır; merkezler arasındaki uzaklık kümeler arasındaki uzaklık olarak alınır.

> **Ek bilgi (derste anlatılmadı):** Ward yöntemi her adımda, birleştirildiğinde küme içi kareler toplamını (toplam varyansı) en az artıracak iki kümeyi birleştirir. Bu yüzden "en küçük varyans artışı" yöntemi olarak da bilinir ve birbirine yakın büyüklükte, yoğun kümeler üretme eğilimindedir.

## 8. Kümeleme kalitesi: iç ölçütler ve saflık

### 8.1 Kümeleme başarısı neden zor ölçülür?

Hoca, önceki dersten sonra öğrencilerin kümelemenin başarısının nasıl ölçüleceğini sorduğunu anlatır. Bu zor bir sorudur, çünkü örnekler etiketli değildir; yapılan gruplamanın ne kadar doğru ve başarılı olduğunu ölçmek için elde çok fazla parametre yoktur.

### 8.2 İç ölçütler

Slayttaki başlık "İyi bir kümeleme nedir?" (What Is A Good Clustering?) sorusudur (ekrandan, 00:50:00). İç ölçüte göre iyi bir kümeleme yüksek kaliteli kümeler üretir:

- **Küme içi benzerlik (intra-class / intra-cluster similarity) yüksek olmalıdır:** aynı kümeye yerleştirilen örneklerin birbirine benzerliği yüksek olmalıdır. Hoca bunu birinci ölçü sayar.
- **Kümeler arası benzerlik (inter-class similarity) düşük olmalıdır:** farklı kümeler birbirine olabildiğince az benzemelidir.
- Slayta göre ölçülen kalite, hem verinin (belgenin) temsil biçimine hem de kullanılan benzerlik ölçüsüne bağlıdır.

Bu iki ölçü örneklerin kümelere ne kadar düzgün yerleştirildiğini gösterir ve herhangi bir sınıf bilgisine ihtiyaç duymaz.

### 8.3 Gerçek etiketlerle değerlendirme ve saflık (purity)

İkinci bir yol, gerçek doğruların (ground truth) bilindiği bir veri seti kullanmaktır. Sınıf etiketleri kümeleme algoritması sırasında hiç kullanılmaz; yalnız kümeleme bittikten, gruplar ortaya çıktıktan sonra gruplamanın başarısını ölçmek için kullanılır.

Bunun için önerilen basit ölçü **saflık**tır (purity). Her $\omega_i$ kümesi için bir saflık değeri hesaplanır: kümedeki örnek sayısı $n_i$ olmak üzere, kümede en çok bulunan sınıfın örnek sayısı $n_i$'ye bölünür:

$$\text{purity}(\omega_i)=\frac{1}{n_i}\max_j n_{ij}$$

Burada $n_{ij}$, $i$. kümede $j$. sınıfa ait örnek sayısıdır. <!-- BELİRSİZ: Saflık formülü ve örnek slaytı karelerde yok; formül altyazıdaki "1 bölü n, maksimum..." anlatımından kuruldu. -->

**Saflık örneği (derste sözlü, 00:52:01).** Veri üç kümeye ayrılmıştır. Örneklerin gerçek sınıfları bilinmektedir ve kırmızı, mavi, yeşil ile gösterilmiştir. Bu bilgi kümeleme sırasında kullanılmamış, değerlendirme için açılmıştır.

- **Küme 1:** 6 örnek; 5 kırmızı, 1 mavi, 0 yeşil. Çoğunluk sınıfı kırmızı (5). Saflık $= 5/6 \approx 0.83$.
- **Küme 2:** 6 örnek; 1 kırmızı, 4 mavi, 1 yeşil. En yüksek olan seçilir: mavi (4). Saflık $= 4/6 \approx 0.67$.
- **Küme 3:** 5 örnek; 2 kırmızı, 0 mavi, 3 yeşil. Çoğunluk sınıfı yeşil (3). Saflık $= 3/5 = 0.6$.

Bu değerlerden bir toplam saflık ya da ortalama saflık hesaplanıp ölçü olarak kullanılabilir. Ama burada sınıf etiketleri kullanıldığı için etiketli bir veri olduğu kabul edilmiştir; etiketli veri yoksa bu ölçüm yapılamaz.

> **Ek bilgi (derste anlatılmadı):** Toplam saflık genellikle bütün kümelerdeki çoğunluk sayılarının toplam örnek sayısına bölünmesiyle bulunur. Bu örnekte $(5+4+3)/17 = 12/17 \approx 0.71$ olur; üç küme saflığının basit ortalaması ise $0.70$'tir (python ile hesaplandı). Küme sayısı arttıkça saflık kendiliğinden yükselir (her örnek ayrı kümede olursa saflık 1 olur), bu yüzden tek başına yeterli bir ölçü sayılmaz.

## 9. Sayısal örnek: beş noktanın single ve complete linkage ile kümelenmesi

Aradan sonra hoca bütün bu yöntemleri gösteren sayısal bir örneği whiteboard üzerinde çözer. Soru farklı biçimlerde verilebilir: bazen uzaklık matrisi doğrudan verilir, bazen örneklerin konumları verilir. Bu örnekte konumlar verilmiştir; önce uzaklık matrisi kurulacak, sonra sırasıyla single linkage ve complete linkage ile çözüm yapılacaktır.

### 9.1 Veri ve uzaklık matrisi

Beş örnek ($x_1,\dots,x_5$) iki boyutlu düzlemde şu koordinatlarla verilir (derste sözlü, 01:11:03):

- $x_1=(0,2)$
- $x_2=(0,0)$
- $x_3=(1.5,0)$
- $x_4=(5,0)$
- $x_5=(5,2)$

<!-- BELİRSİZ: Koordinatların yazıldığı whiteboard sayfası karelerde yok; koordinatlar altyazıdan alındı ve ekrandaki uzaklık matrisinin bütün değerleriyle tutarlı olduğu python ile doğrulandı. -->

Uzaklık matrisi $D$, $5\times5$'lik bir matristir. Ana köşegeni sıfırdır (bir örneğin kendine uzaklığı sıfır) ve matris simetrik olduğu için yalnız üst üçgen doldurulur. Öklid uzaklığı kullanılır. Hoca değerleri sınıfla birlikte doldurur:

- $d(1,2)=\sqrt{0^2+2^2}=2$
- $d(1,3)=\sqrt{1.5^2+2^2}=\sqrt{6.25}=2.5$
- $d(1,4)=\sqrt{5^2+2^2}=\sqrt{29}\approx5.39$
- $d(1,5)=5$
- $d(2,3)=1.5$
- $d(2,4)=5$
- $d(2,5)=\sqrt{29}\approx5.39$
- $d(3,4)=3.5$
- $d(3,5)=\sqrt{3.5^2+2^2}=\sqrt{16.25}\approx4.03$
- $d(4,5)=2$

Tahtadaki matris (ekrandan, 01:20:00):

```text
          x1    x2    x3    x4    x5
    x1    0     2     2.5   5.39  5
    x2          0     1.5   5     5.39
    x3                0     3.5   4.03
    x4                      0     2
    x5                            0
```

### 9.2 Çözüm (a): single linkage

Başlangıçta $x_1,\dots,x_5$ her biri atomik bir kümedir. Single linkage minimum uzaklığı kullanır.

1. **Birinci birleştirme (1.5):** Matristeki sıfır dışındaki en küçük sayı 1.5'tir ve $d(x_2,x_3)$'e aittir. Yatay bir uzaklık ekseni (0, 1, 2, 3, 4, 5) çizilir; $x_2$ ile $x_3$ 1.5 uzaklığında birleştirilir: $\{x_2,x_3\}$.
2. **İkinci ve üçüncü birleştirme (2):** Sonraki en küçük sayı 2'dir ve iki yerde görünür: $d(x_1,x_2)=2$ ve $d(x_4,x_5)=2$. Bu yüzden 2 uzaklığında iki birleştirme yapılır.
   - $x_1$'in $\{x_2,x_3\}$ kümesine uzaklığı için $d(x_1,x_2)=2$ ve $d(x_1,x_3)=2.5$'e bakılır; minimum uzaklık kullanıldığı için 2 alınır. $x_1$ kümeye 2 uzaklığında katılır: $\{x_2,x_3,x_1\}$.
   - $x_4$ ile $x_5$ 2 uzaklığında birleşir: $\{x_4,x_5\}$.
3. **Son birleştirme (3.5):** Elde $\{x_1,x_2,x_3\}$ ve $\{x_4,x_5\}$ kalır. Matriste 2'den sonraki en küçük sayı 2.5'tir, ama bu $d(x_1,x_3)$'tür ve ikisi zaten aynı kümededir. Sıradaki 3.5'tir: $d(x_3,x_4)$. Daha açık yazarsak: $x_1$'in, $x_2$'nin ve $x_3$'ün $x_4$ ve $x_5$'e uzaklıklarına bakılır, en küçüğü seçilir; bu da $d(x_3,x_4)=3.5$'tir. İki küme 3.5 uzaklığında birleşir.

Dendrogramda birleşme noktalarına küme parantezleriyle yazılır: 1.5'te $\{x_2,x_3\}$, 2'de $\{x_2,x_3,x_1\}$ ve $\{x_4,x_5\}$, 3.5'te $\{x_1,\dots,x_5\}$ (ekrandan, 01:25:00). Dendrogramın metin karşılığı:

```text
uzaklık:   0      1.5    2            3.5
x2  ------------+
                |------+
x3  ------------+      |
                       |-------------+
x1  -------------------+             |
                                     |---- {x1,x2,x3,x4,x5}
x4  -------------------+             |
                       |-------------+
x5  -------------------+
```

**Eşikle kümeleri bulma.** Amaç hepsini bir kümeye koymak değildir. Uzaklık ekseninde bir eşik (threshold) seçilir; örneğin 2.2. Bu noktadan dendrogram üzerine bir dikme indirilir; dikmenin çizgileri kestiği noktalar kümeleri verir. 2.2'deki dikme iki çizgiyi keser:

- $C_1=\{x_1,x_2,x_3\}$
- $C_2=\{x_4,x_5\}$

Böylece single linkage ile agglomerative kümeleme tamamlanmış olur. Hoca bunun "en kolayı" olduğunu söyler.

### 9.3 Çözüm (b): complete linkage

Complete linkage kümeler arası uzaklıkta maksimum uzaklığı kullanır (ekrandan, 01:30:00).

> **Hocanın vurgusu:** Maksimum uzaklık yalnız kümeler arasındaki mesafeyi hesaplamak için kullanılır. Uzaklıklar bulunduktan sonra birleştirme (merge) işlemi, birbirine **en benzeyen** kümeleri, yani en küçük uzaklıktaki kümeleri birleştirerek devam eder. Bu çok önemli bir noktadır.

1. **Birinci birleştirme (1.5):** Başlangıçta kümeler tek elemanlı olduğu için ilk adım aynıdır: matristeki en küçük sayı 1.5 olduğundan $x_2$ ile $x_3$ 1.5'te birleşir. Hoca uzaklık matrisini kolaylık için tahtanın köşesine yeniden yazar (ekrandan, 01:35:00).
2. **Yeni küme uzaklıkları (maksimumla):** Artık iki elemanlı $\{x_2,x_3\}$ kümesi, tek başına $x_1$, $x_4$ ve $x_5$ vardır.
   - $x_1$ ile $\{x_2,x_3\}$: $d(x_1,x_2)=2$, $d(x_1,x_3)=2.5$; maksimum alınır: **2.5**.
   - $x_4$ ile $\{x_2,x_3\}$: $d(x_4,x_2)=5$, $d(x_4,x_3)=3.5$; uzak olan seçilir: **5**.
   - $x_5$ ile $\{x_2,x_3\}$: $d(x_5,x_2)=5.39$, $d(x_5,x_3)=4.03$; **5.39**.
   - Atomik kümeler arasındaki uzaklıklar aynı kalır: $d(x_1,x_4)=5.39$, $d(x_1,x_5)=5$, $d(x_4,x_5)=2$.
3. **İkinci birleştirme (2):** Bu uzaklıklar içinde en küçük olan $d(x_4,x_5)=2$'dir. $x_4$ ile $x_5$ 2 uzaklığında birleşir.
4. **Yeniden değerlendirme:** Elde $\{x_2,x_3\}$, $\{x_4,x_5\}$ ve $\{x_1\}$ vardır. Uzaklıklar yine maksimumla bulunur:
   - $x_1$ ile $\{x_4,x_5\}$: $\max(5.39, 5)=$ **5.39**.
   - $x_1$ ile $\{x_2,x_3\}$: $\max(2, 2.5)=$ **2.5**.
   - $\{x_2,x_3\}$ ile $\{x_4,x_5\}$: $x_2$'nin $x_4$ ve $x_5$'e uzaklıklarına bakılınca 5.39 görülür; bu matristeki en büyük sayı olduğu için maksimum doğrudan **5.39**'dur.
5. **Üçüncü birleştirme (2.5):** En küçük küme uzaklığı 2.5 olduğundan $x_1$, 2.5 uzaklığında $\{x_2,x_3\}$'e katılır. Hoca dendrogramı daha düzgün çizebilmek için $x_1$'i eksende $x_3$ ile $x_4$ arasına yerleştirir ve dendrogramda yaprakların sırasını değiştirmenin serbest olduğunu belirtir (ekrandan, 01:40:00).
6. **Son birleştirme (5.39):** Elde $\{x_1,x_2,x_3\}$ ve $\{x_4,x_5\}$ kalır. Maksimum uzaklık kullanıldığı için aralarındaki uzaklık 5.39'dur; iki küme 5.39'da birleşerek tek küme olur.

Dendrogramın metin karşılığı:

```text
uzaklık:   0      1.5    2     2.5              5.39
x2  ------------+
                |------------+
x3  ------------+            |
                             |-----------------+
x1  -------------------------+                 |
                                               |---- {x1,...,x5}
x4  -------------------+                       |
                       |-----------------------+
x5  -------------------+
```

**Soru:** Sohbetten complete linkage'ın mantığıyla ilgili bir soru gelir. <!-- BELİRSİZ: Sorunun metni altyazıda yok; yalnız hocanın cevabı var. -->
**Cevap:** Kümeler arasındaki mesafe hesaplanırken maksimum uzaklık kullanılır; ama birleştirme adımında birbirine en benzeyenler, yani minimum mesafede olanlar birleştirilir. Genel mantık budur.

> **Ders sonrası not:** Bütün birleştirme uzaklıkları python ile doğrulandı. Single linkage: 1.5, 2, 2, 3.5; complete linkage: 1.5, 2, 2.5, 5.39. Hocanın tahtada bulduğu değerlerle aynıdır.

## 10. Alıştırma: uzaklık matrisi verilen beş örnek

Hoca ikinci örneği öğrencilere bırakır. Yapı benzerdir: beş örnek vardır, ama işi kolaylaştırmak için uzaklık matrisi doğrudan verilir. Matris simetriktir, ana köşegen sıfırdır ve yalnız bir yarısı yazılmıştır (derste sözlü, 01:42:21):

```text
          x1    x2    x3    x4    x5
    x1    0
    x2    9     0
    x3    3     7     0
    x4    6     5     9     0
    x5    11    10    2     8     0
```

<!-- BELİRSİZ: Bu matrisin yazıldığı ekran karelerde yok (kare ekran paylaşımı kapandıktan sonra alınmış); değerler altyazıdaki okuma sırasından alt üçgen olarak kuruldu. -->

İstenen: (a) single linkage ile hiyerarşik kümeleme yapıp dendrogram çizmek; (b) complete linkage ile kümeleme yapıp dendrogram çizmek. Hoca özellikle complete linkage'daki iki aşamalı yapıyı (uzaklıkta maksimum, birleştirmede minimum) iyi kurgulamanın önemli olduğunu söyler. Çözüm aşağıda "Örnek Sorular" bölümündedir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:41:33): Single linkage ve complete linkage çok yaygın kullanılır ama bir dezavantajları vardır. Bu nedir?

> **Cevap (derste verildi):** Aykırı değerlere ve gürültüye çok duyarlıdırlar. Kümeler arası uzaklık, kümelerin genel dağılımına uymayan tek bir uç noktayla belirlenebilir. Mean ya da average uzaklık bu duyarlılığı azaltır.

**Soru 2** (derste sözlü, 01:15:07; ekrandan, 01:20:00): $x_1=(0,2)$, $x_2=(0,0)$, $x_3=(1.5,0)$, $x_4=(5,0)$, $x_5=(5,2)$ noktaları için Öklid uzaklık matrisini kurun; single linkage ve complete linkage ile dendrogram çizin.

> **Çözüm (derste verildi):** Bölüm 9'daki gibi. Uzaklık matrisinin üst üçgeni: 2, 2.5, 5.39, 5 / 1.5, 5, 5.39 / 3.5, 4.03 / 2. Single linkage birleştirmeleri: $\{x_2,x_3\}$ 1.5'te; $x_1$ ve $\{x_4,x_5\}$ 2'de; hepsi 3.5'te. Eşik 2.2 ile kümeler $\{x_1,x_2,x_3\}$ ve $\{x_4,x_5\}$. Complete linkage birleştirmeleri: $\{x_2,x_3\}$ 1.5'te; $\{x_4,x_5\}$ 2'de; $x_1$ 2.5'te; hepsi 5.39'da.

**Soru 3** (derste sözlü, 01:42:21): Bölüm 10'daki uzaklık matrisi için (a) single linkage, (b) complete linkage ile hiyerarşik kümeleme yapın ve dendrogram çizin.

> **Çözüm (derste verilmedi):** Python ile kontrol edildi.
>
> (a) Single linkage: En küçük uzaklık $d(x_3,x_5)=2$; $\{x_3,x_5\}$ 2'de birleşir. Yeni uzaklıklar (minimum): $x_1$–$\{x_3,x_5\}=\min(3,11)=3$, $x_2$–$\{x_3,x_5\}=\min(7,10)=7$, $x_4$–$\{x_3,x_5\}=\min(9,8)=8$; ayrıca $d(x_1,x_2)=9$, $d(x_1,x_4)=6$, $d(x_2,x_4)=5$. En küçüğü 3: $x_1$ 3'te katılır, $\{x_1,x_3,x_5\}$. Sonra $\{x_1,x_3,x_5\}$–$x_2=\min(9,7,10)=7$, $\{x_1,x_3,x_5\}$–$x_4=\min(6,9,8)=6$, $d(x_2,x_4)=5$; $\{x_2,x_4\}$ 5'te birleşir. Son olarak iki küme arası $\min(7,6)=6$; hepsi 6'da birleşir. Birleştirme uzaklıkları: 2, 3, 5, 6.
>
> (b) Complete linkage: $\{x_3,x_5\}$ 2'de birleşir. Yeni uzaklıklar (maksimum): $x_1$–$\{x_3,x_5\}=\max(3,11)=11$, $x_2$–$\{x_3,x_5\}=\max(7,10)=10$, $x_4$–$\{x_3,x_5\}=\max(9,8)=9$; $d(x_1,x_2)=9$, $d(x_1,x_4)=6$, $d(x_2,x_4)=5$. En küçüğü 5: $\{x_2,x_4\}$ 5'te birleşir. Sonra $x_1$–$\{x_2,x_4\}=\max(9,6)=9$, $x_1$–$\{x_3,x_5\}=11$, $\{x_2,x_4\}$–$\{x_3,x_5\}=\max(7,10,9,8)=10$. En küçüğü 9: $x_1$ 9'da $\{x_2,x_4\}$'e katılır. Son olarak $\{x_1,x_2,x_4\}$–$\{x_3,x_5\}=\max(3,11,7,10,9,8)=11$; hepsi 11'de birleşir. Birleştirme uzaklıkları: 2, 5, 9, 11.
>
> İki yöntem farklı yapılar verir: iki kümeye kesildiğinde single linkage $\{x_1,x_3,x_5\}$ ve $\{x_2,x_4\}$, complete linkage $\{x_1,x_2,x_4\}$ ve $\{x_3,x_5\}$ kümelerini üretir.

## Dersin Toparlaması

Bu derste kümelemenin üçüncü yöntemi olan hiyerarşik kümeleme işlendi. Hiyerarşik kümeleme, örnekleri ağaç benzeri bir yapı içinde gruplar. Agglomerative (AGNES) yaklaşım her örneği atomik bir küme olarak başlatıp en benzeyen kümeleri adım adım birleştirir. Divisive (DIANA) yaklaşım ise tek bir kümeden başlayıp bölmeye dayanır, ama kurgulanması zor olduğu için daha çok teoride kalır. Sonuç bir dendrogramla gösterilir. Bir durma koşulu, örneğin bir uzaklık eşiği seçilerek dendrogram kesilir ve kümeler elde edilir.

Hiyerarşik kümelemenin temel sorusu iki küme arasındaki uzaklığın nasıl tanımlanacağıdır. Minimum uzaklık single linkage'ı, maksimum uzaklık complete linkage'ı, bütün çiftlerin ortalaması average linkage'ı, merkezler arası uzaklık centroid yöntemini verir; Ward yöntemi küme içi varyansa dayanır. Uç ölçüler (minimum ve maksimum) aykırı değerlere duyarlıdır, ortalama tabanlı ölçüler bu sorunu hafifletir. Complete linkage'da uzaklık maksimumla hesaplanırken birleştirmenin yine en küçük uzaklığa göre yapıldığı unutulmamalıdır. Kümeleme kalitesi iç ölçütlerle (küme içi benzerlik yüksek, kümeler arası benzerlik düşük) ya da etiketli veri varsa saflık gibi dış ölçütlerle değerlendirilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
