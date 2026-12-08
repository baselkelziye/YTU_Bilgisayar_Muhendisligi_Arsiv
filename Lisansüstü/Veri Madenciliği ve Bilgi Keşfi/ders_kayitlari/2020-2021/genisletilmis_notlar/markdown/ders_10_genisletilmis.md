# Ders 10 Genişletilmiş Notu: Hiyerarşik Kümeleme ve Küme Kalitesinin Değerlendirilmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Eğitim/test verisinin gösterimi ve Gaussian Naive Bayes üzerine kısa not
- 2. Hiyerarşik kümelemeye giriş
- 3. Agglomerative ve divisive kümeleme
- 4. AGNES ve DIANA örneği, dendrogram
- 5. Kümeler arası mesafe ölçüleri
- 6. Single ve complete linkage, aykırı değer duyarlılığı
- 7. Varyans (Ward) ve centroid yöntemleri
- 8. İyi bir kümeleme nedir: iç ve dış ölçütler
- 9. Saflık (purity) ölçüsü
- 10. Etiketleme sorunu ve SOFM
- 11. Mesafe matrisi üzerinde single ve complete linkage örneği
- Örnek Sorular

## 1. Eğitim/Test Verisinin Gösterimi ve Gaussian Naive Bayes Üzerine Kısa Not

Ders, önceki uygulamada sık görülen hatalar üzerine kısa bir akademik hatırlatmayla başladı. Veri madenciliğinde ve makine öğrenmesinde veri eğitim (train) ve test kümelerine bölünürken standart bir gösterim kullanılır:

- $X$: sınıf etiketi olmadan eğitim örnekleri, yani girdi vektörleri (input vector).
- $y$: bu örneklerin sınıf etiketleri, yani çıktı (output value).

Bölünmüş veri `X_train`, `y_train`, `X_test`, `y_test` adlarıyla tutulur. Bu, alanda yerleşmiş bir standarttır; değişkenleri A, B, C, D gibi keyfî adlarla ya da ters anlamda kullanmak okunurluğu bozar. Farklı yöntemleri karşılaştırırken de aynı bölünmüş kümelerin kullanılması gerekir; veriyi her yöntem için yeniden bölmek karşılaştırmayı anlamsızlaştırır.

Gaussian Naive Bayes'te sayısal (nümerik) öz nitelikler için her sınıfa ayrı bir Gauss fonksiyonu (normal dağılım) kullanılır. Bunun için her sınıfta, her öz niteliğin ortalaması ve varyansı ayrı ayrı hesaplanır ve Gauss fonksiyonu bu değerlerle kurulur. scikit-learn içindeki hazır Gaussian Naive Bayes sınıfı bu işi birkaç satırda yapar; yöntemi öğrenmek için ise sınıf başına Gauss fonksiyonunu formülünden kendimiz hesaplamamız gerekir.

> **Ek bilgi (derste anlatılmadı):** Tek değişkenli normal dağılımın yoğunluk fonksiyonu $f(x) = \frac{1}{\sqrt{2\pi}\sigma} e^{-\frac{(x-\mu)^2}{2\sigma^2}}$ biçimindedir. Gaussian Naive Bayes'te $P(x_k \mid C_i)$ bu fonksiyonla, $\mu$ ve $\sigma$ yalnız $C_i$ sınıfına ait örneklerden hesaplanarak bulunur.

## 2. Hiyerarşik Kümelemeye Giriş

Bu haftanın konusu, kümeleme algoritmalarında ikinci yöntem olan **hiyerarşik kümelemedir (hierarchical clustering)**. Önceki haftada bölümlemeli (partitional) bir yöntem olan K-means görülmüştü.

Hiyerarşik kümelemede amaç yine elimizdeki örnekleri birbirlerine olan benzerliklerine göre gruplamaktır. Farkı, bu gruplama sırasında **ağaç benzeri bir yapı** oluşturulmasıdır. Yöntem iki şekilde uygulanabilir:

- **Agglomerative (birleştirmeye dayalı):** aşağıdan yukarıya (bottom-up) doğru birleştirerek ilerler.
- **Divisive (bölmeye dayalı):** yukarıdan aşağıya (top-down) doğru parçalayarak ilerler.

Veri madenciliği uygulamalarında agglomerative yöntem çok daha yaygındır. Gerçek uygulamalarda divisive yöntemin pek tercih edilmediği görülür. Hoca bunun bir nedeninin, birleştirme mantığının insana daha kolay gelmesi olabileceğini söyledi.

Agglomerative yöntemler de kendi içinde üç gruba ayrılır:

- **Linkage yöntemleri:** mesafeye dayalıdır (distance based); kümeler arasındaki uzaklığı hesaplar. Single, complete ve average linkage bu gruptadır.
- **Varyans yöntemleri:** iki küme birleştirildikten sonra oluşan kümenin küme içi varyansına bakar ve birleştirmede varyansı en küçük yapan seçeneği tercih eder (Ward yöntemi).
- **Centroid yöntemleri:** küme merkezleri üzerinden çalışır.

## 3. Agglomerative ve Divisive Kümeleme

### 3.1 Agglomerative kümeleme

Slaytta yöntem şöyle tanımlanıyor (ekrandan, 00:25:00): "Bu aşağıdan yukarıya strateji, her nesneyi kendi kümesine yerleştirerek başlar ve bu atomik kümeleri, bütün nesneler tek bir kümede toplanana ya da belirli sonlandırma koşulları sağlanana kadar giderek daha büyük kümelerde birleştirir. Hiyerarşik kümeleme yöntemlerinin çoğu bu kategoriye girer."

Başlangıçta her örnek bir kümedir. Örneğin elimizde beş ya da altı örnek varsa başlangıçta beş ya da altı kümemiz olur. İçinde tek bir örnek bulunan bu kümelere **atomik küme (atomic cluster)** denir. Daha sonra bu kümeler birleştirilerek gitgide büyüyen kümeler oluşturulur.

Birleştirmenin nerede duracağı bir **durma koşuluyla** belirlenir:

- Yeterli (istenen) sayıda küme oluşunca durulabilir.
- Küme içi ya da kümeler arası uzaklık için bir eşik (threshold) verilebilir.

### 3.2 Divisive kümeleme

Divisive yöntem tam ters yönde çalışır. Başlangıçta bütün örnekler tek bir kümenin içinde kabul edilir. Sonra bu kümedeki örnekler, kendi aralarında en çok benzeyen gruplara göre alt parçalara ayrılır. Hoca, birleştirmeye göre bu yapının kurgulanmasının ve bölme işleminin planlanmasının oldukça zor olduğunu belirtti.

## 4. AGNES ve DIANA Örneği, Dendrogram

### 4.1 Beş nesneli örnek

Slaytta beş nesneli bir veri seti $\{a,b,c,d,e\}$ iki yöntemle kümeleniyor (ekrandan, 00:30:00). Agglomerative yönteme AGNES (Agglomerative Nesting), divisive yönteme DIANA (Divisive Analysis) adı veriliyor.

AGNES adımları:

- Adım 0: her nesne bir atomik kümedir: $a$, $b$, $c$, $d$, $e$.
- Adım 1: bütün kümeler arasındaki benzerlik ölçülür, en benzeyen iki küme birleştirilir: $\{a,b\}$.
- Adım 2: elde dört küme vardır ($ab$, $c$, $d$, $e$). En yakın olanlar birleştirilir: $\{d,e\}$. Adımın sonunda üç küme kalır: $ab$, $c$, $de$.
- Adım 3: üç küme arasındaki benzerliğe göre $\{c,d,e\}$ oluşur.
- Adım 4: bütün nesneler tek kümede toplanır: $\{a,b,c,d,e\}$.

Her adımda yalnız **bir** birleştirme yapılır. Yalnız aynı mesafede iki küme çifti varsa bunlar aynı adımda birleştirilebilir.

DIANA aynı şekli ters yönde izler. Adım 0'da beş nesnenin hepsi tek kümededir. İlk bölmede $\{a,b\}$ ile $\{c,d,e\}$ ayrılır; sonraki adımlarda bu parçalar bölünerek birleştirme adımlarının tersi gerçekleştirilir.

**Soru:** Sonunda bütün örnekler aynı kümeye konacaksa bu işlem neden yapılıyor? **Cevap:** Bütün örnekler tek kümede toplanana kadar beklenmez. Bir durma koşulu verilir: "veriyi iki ya da üç kümeye ayır" gibi küme sayısına dayalı bir koşul ya da "kümeler arası benzerlik şu değere gelene kadar birleştir" gibi bir eşik. Şekilde bütün adımlar yalnız yapıyı göstermek için çizilmiştir.

### 4.2 Dendrogram

Birleştirme adımları **dendrogram** adı verilen bir çizimle gösterilir. En altta atomik kümeler bulunur. Bu kümeler belirli benzerlik (mesafe) seviyelerinde birleşir; örneğin iki örnek bir seviyede, başka iki örnek başka bir seviyede birleşir, sonra üçüncü bir örnek bu ikili gruba katılır. Sonuçta birleştirmelerin yapılış sırası ağaç benzeri bir grafikle ifade edilir. Hoca, slayttaki çizimde bazı birleştirmeler aynı seviyede görünse de genelde farklı seviyelerde olmaları gerektiğini belirtti.

## 5. Kümeler Arası Mesafe Ölçüleri

Agglomerative yöntemde atomik kümeler her adımda birbirlerine olan benzerliklerine göre birleştirilir. Bunun için önce nesneler arasında bir mesafe ölçüsü seçilir:

- Sayısal öz niteliklerde genellikle **Öklid mesafesi**, ya da city-block (Manhattan) mesafesi kullanılır.
- Kategorik verilerde **Hamming mesafesi** ya da **simple matching coefficient** gibi benzerlik ölçüleri kullanılabilir.

Derste sayısal öz nitelikler ve Öklid mesafesi varsayıldı.

İki küme $C_1$ ve $C_2$ birden çok örnek içerdiğinde kümeler arası mesafenin nasıl tanımlanacağı ayrıca belirlenmelidir. Slaytta notasyon şöyle veriliyor (ekrandan, 00:35:00):

- $|p - p'|$: iki nesne (nokta) $p$ ve $p'$ arasındaki mesafe; $p$ bir kümenin, $p'$ diğer kümenin elemanıdır.
- $m_i$: $C_i$ kümesinin ortalaması.
- $n_i$: $C_i$ kümesindeki nesne sayısı.

Yaygın kullanılan dört ölçü:

- **Minimum mesafe:** birinci kümedeki her örneğin ikinci kümedeki her örneğe uzaklığı hesaplanır; birbirine en yakın iki örneğin mesafesi kümeler arası mesafe kabul edilir. Bu ölçüyü kullanan birleştirmeye **single linkage** denir.
- **Maksimum mesafe:** iki kümede birbirine en uzak iki örnek arasındaki mesafe kümeler arası mesafe kabul edilir. Bu ölçüyü kullanan birleştirmeye **complete linkage** denir.
- **Ortalama (average) mesafe:** birinci kümedeki her örneğin ikinci kümedeki örneklere uzaklıkları hesaplanır ve hepsinin ortalaması alınır. Birinci kümede $n$, ikinci kümede $m$ örnek varsa $n \cdot m$ mesafe hesaplanır.
- **Merkezler arası (mean) mesafe:** K-means'te olduğu gibi her kümenin bir merkezi (centroid) hesaplanır; iki merkez arasındaki uzaklık kümeler arası uzaklık olarak kullanılır.

Slaytta formüller ekranda görünmüyor, yalnız ölçü adları görünüyor <!-- BELİRSİZ: formüller slaytta açılmamış; aşağıdaki yazım hocanın sözlü tanımına göredir -->. Hocanın tanımlarına göre bu dört ölçü şöyle yazılır:

$$d_{min}(C_i,C_j) = \min_{p \in C_i,\ p' \in C_j} |p-p'|$$

$$d_{max}(C_i,C_j) = \max_{p \in C_i,\ p' \in C_j} |p-p'|$$

$$d_{mean}(C_i,C_j) = |m_i - m_j|$$

$$d_{avg}(C_i,C_j) = \frac{1}{n_i n_j}\sum_{p \in C_i}\sum_{p' \in C_j} |p-p'|$$

## 6. Single ve Complete Linkage, Aykırı Değer Duyarlılığı

Kümeler arası mesafe minimum mesafeyle ölçülüyorsa yöntem **single linkage**, maksimum mesafeyle ölçülüyorsa **complete linkage** adını alır. Slaytta complete linkage şöyle tanımlanıyor (ekrandan, 00:40:00): kümeler arası mesafeyi ölçmek için $d_{max}(C_i,C_j)$ kullanan algoritmaya bazen **en uzak komşu (farthest-neighbor)** kümeleme algoritması denir; en yakın kümeler arasındaki maksimum mesafe keyfî bir eşiği aştığında süreç sonlandırılıyorsa buna complete-linkage algoritması denir. İki küme arasındaki mesafe, iki kümedeki en uzak düğümlerle belirlenir.

Bu iki yöntem literatürde çok kullanılır, çünkü ortalama ve merkezler arası mesafeye göre işlem maliyetleri düşüktür. Hoca bir dezavantajlarını sordu.

**Soru:** Minimum ve maksimum mesafe kullanmanın dezavantajı ne olabilir? **Cevap:** Bir öğrenci aykırı değer (outlier) fazla olduğunda sorun çıkabileceğini söyledi. Başka bir öğrenci, minimum mesafede yakın örneklerin zincir biçiminde birbirine bağlanarak hepsinin tek bir kümede toplanabileceğini ekledi. Hoca bu zincirlenmenin de gürültü ya da aykırı değerlerden kaynaklanabileceğini belirtti. Slaytta da bu iki yöntem için "aykırı değerlere duyarlı (sensitive to outliers)" deniyor.

> **Hocanın vurgusu:** Min ve max mesafe aykırı değerlere duyarlıdır, ama işlem maliyeti düşük olduğu için oldukça yaygın kullanılır. Alternatif olarak ortalama mesafe kullanılabilir; onun maliyeti biraz daha fazladır.

<!-- BELİRSİZ: altyazıda "alternatif olarak min ve average distance kullanılabilir" geçiyor; bağlama göre "mean ve average" olması gerekir -->

## 7. Varyans (Ward) ve Centroid Yöntemleri

Agglomerative yöntemin linkage dışındaki seçenekleri varyans ve centroid yöntemleridir. Varyans yönteminde amaç **küme içi (within-cluster) varyansı** en küçük yapmaktır. Bu amaçla yaygın kullanılan prosedür Ward prosedürüdür (altyazıda "VARTS procedür" diye geçiyor).

Çalışma mantığı şöyledir: Elimizde kümeler var. Linkage yöntemlerinde hangi kümelerin birbirine benzediğine mesafe ölçerek karar veriyorduk. Ward yönteminde ise kümeler ikili olarak birleştirildiğinde ortaya çıkacak kümenin küme içi varyansı ölçülür. Bunun için birleşik kümenin bir merkezi (centroid) bulunur ve bütün örneklerin bu merkeze uzaklıklarına bakılarak küme içi varyans hesaplanır. Olası her birleştirme için bu yapılır ve varyansı en küçük yapan birleştirme gerçekleştirilir.

Hoca bu yöntemin mesafe hesaplamaya dayalı yöntemlere göre daha maliyetli olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Ward yönteminde iki küme birleşince küme içi kareler toplamındaki artış $\Delta = \frac{n_i n_j}{n_i + n_j}\lVert m_i - m_j \rVert^2$ ile hesaplanabilir. Her adımda bu artışı en küçük yapan çift birleştirilir.

## 8. İyi Bir Kümeleme Nedir: İç ve Dış Ölçütler

Bir kümelemenin iyi olduğunu göstermek için iki tür ölçüt kullanılır (ekrandan, 00:45:00).

**İç ölçüt (internal criterion):** İyi bir kümeleme yüksek kaliteli kümeler üretir:

- Küme içi (intra-class, intra-cluster) benzerlik yüksektir; aynı kümeye konan örnekler birbirine çok benzer.
- Kümeler arası (inter-class) benzerlik düşüktür.
- Slayta göre ölçülen kalite, hem kullanılan gösterime (document representation) hem de seçilen benzerlik ölçüsüne bağlıdır.

**Dış ölçüt (external criterion):** Elinizde etiketli bir veri varsa, kümeleme sırasında sınıf bilgisini kapatıp yöntemi çalıştırırsınız. Son aşamada oluşan kümeleri değerlendirirken etiketleri açarak kümelemenin ne kadar doğru olduğunu ölçebilirsiniz. Bunun için bir sınıf karışıklık matrisi (confusion matrix) hazırlanabilir ve sınıflandırmada olduğu gibi doğruluk (accuracy), kesinlik (precision), duyarlılık (recall) hesaplanabilir.

## 9. Saflık (Purity) Ölçüsü

Küme kalitesini dışarıdan değerlendirmek için kullanılan basit bir ölçü **saflıktır (purity)**. Bir kümenin içinde aynı sınıftan olan örnek sayısının ne kadar fazla, yani kümenin ne kadar saf olduğu ölçülür. Saflık ölçmek için entropi de kullanılabilir; derste yalnız maksimuma dayalı purity gösterildi.

### 9.1 Purity örneği

Slaytta üç sınıftan (kırmızı, mavi, yeşil) örnekler, etiketleri kullanılmadan üç kümeye ayrılmış (ekrandan, 00:50:00):

| Küme | Örnek sayısı | Kırmızı | Mavi | Yeşil | Verilen etiket |
|---|---|---|---|---|---|
| Küme I | 6 | 5 | 1 | 0 | kırmızı |
| Küme II | 6 | 1 | 4 | 1 | mavi |
| Küme III | 5 | 2 | 0 | 3 | yeşil |

Kümelere etiket verme aşamasına **labeling** denir. Her kümeye içinde en çok bulunan (çoğunluk, majority) sınıfın etiketi verilir. Ardından her kümenin saflığı, en çok bulunan sınıfın örnek sayısının kümedeki örnek sayısına bölünmesiyle bulunur:

- Küme I: $\text{Purity} = \frac{1}{6}\max(5,1,0) = \frac{5}{6}$
- Küme II: $\text{Purity} = \frac{1}{6}\max(1,4,1) = \frac{4}{6}$
- Küme III: $\text{Purity} = \frac{1}{5}\max(2,0,3) = \frac{3}{5}$

Değerler python ile kontrol edildi ($\approx 0.833$, $0.667$, $0.6$). Bu, kümelemenin dışarıdan değerlendirilmesinin (external evaluation of cluster quality) en basit biçimidir. Kümeleme analizinde buna benzer başka dış ölçütler de vardır; örneğin maksimum yerine her kümede entropi hesaplanıp bir ölçüt kurulabilir.

> **Ek bilgi (derste anlatılmadı):** Bütün kümeleme için tek bir saflık değeri, kümelerdeki çoğunluk sınıfı sayılarının toplamının toplam örnek sayısına bölünmesiyle de verilebilir. Bu örnekte $(5+4+3)/17 = 12/17 \approx 0.71$ olur.

### 9.2 Etiket bilgisi neden yalnız değerlendirmede kullanılır?

Hoca bu aşamanın ilk bakışta kafa karıştırıcı olduğunu, kendisinin de kümeleme üzerinde çalışırken bunun üzerine çok düşündüğünü söyledi: Başta etiketsiz veri verilmişken etiketleri açıp değerlendirmek nasıl mümkün olur? Cevap şudur: Kümeleme yöntemi etiket bilgisini hiç kullanmaz; bu yüzden eğiticisiz (unsupervised) bir yöntemdir. Etiket bilgisi yalnız değerlendirme (evaluation) aşamasında, yapılan kümelemenin başarısını kontrol etmek için açılır. Yönteme karar verdikten sonra artık etiketsiz veriyle de çalışılabilir.

> **Hocanın vurgusu:** Elinizde sınıf etiketli veri yoksa labeling ve bu tür bir değerlendirme yapılamaz. Örneğin müşteri segmentasyonunda yöntem yalnız benzer grupları verir; karşılaştırılacak gerçek bir etiket yoktur.

## 10. Etiketleme Sorunu ve SOFM

### 10.1 Bir sınıfın kaybolması

Hoca, slayttaki örneğin "çok güzel düşmüş" bir örnek olduğunu, gerçek problemlerde şu durumla karşılaşılabileceğini gösterdi. Küme I ve Küme III aynı kalsın (5 kırmızı + 1 mavi; 2 kırmızı + 3 yeşil). Küme II'de ise 6 örnekten 3'ü kırmızı, 2'si mavi, 1'i yeşil olsun. Bu durumda ikinci kümeye hangi etiket verilir?

**Soru:** İkinci kümeye nasıl etiket atanır? **Cevap:** Bir öğrenci çoğunluk kuralına göre hem Küme I'in hem Küme II'nin kırmızı olacağını söyledi. Hoca bu durumda mavi kümenin kaybolacağını belirtti. Başka bir öğrenci saflık oranı en yüksek kümeden başlayıp bir etiket kullanıldıktan sonra onu tekrar vermemeyi önerdi; hoca bunu doğru buldu:

- Önce Küme I'e kırmızı etiketi verilir, çünkü saflığı $5/6$ ile en yüksektir.
- Sonra saflığa göre Küme III'e yeşil etiketi verilir ($3/5$).
- Küme II'ye dönülür; hiç verilmemiş mavi etiketi bu kümeye verilir. Ama bu kümenin saflığı $2/6$ gibi oldukça düşük kalır.

> **Hocanın vurgusu:** Bu, gerçek problemlerde, özellikle küme sayısı çok olduğunda sık karşılaşılan bir sorundur. İki üç kümeye bölerken pek görülmez.

### 10.2 Aynı sınıfın birden çok bölgede toplanması

**Soru:** Bir sınıf veri uzayında farklı yerlerde yoğunlaşıyorsa (lokalize oluyorsa) bu bölgelere farklı etiket mi verilmeli, yoksa aynı etiketin farklı yerlerdeki konumları olarak mı kümelenmeli? **Cevap:** Bu kullanılan yönteme göre değişir. K-means gibi bir yöntemde yukarıdaki biçimde çözmek zorundasınız. Hiyerarşik yöntem belki işe yarayabilir, ama orada da mesafeye dayalı bir yapı kullanılıyorsa çözüm olmayabilir. Hoca alternatif olarak yapay sinir ağlarında kullanılan **self-organizing feature map (SOFM)** yöntemini önerdi; bu yöntem aynı kümeye ait birden çok bölgede yerel tanımlamalar yapabilir.

Tahtadaki çizimde (ekrandan, 01:05:00) SOFM düzlemi parçalara ayırıyor ve her parça bir küme oluyor. Labeling aşamasında her parçanın içinde hangi sınıftan daha çok örnek olduğuna bakılarak etiket veriliyor: parçalar A, B ya da C etiketini alıyor. Sonuçta A etiketini almış birden çok bölge ortaya çıkıyor. Tahtanın altında akış "Unsupervised clustering – Evaluation – Labeling" diye özetlenmiş.

**Soru:** Bu, ensemble yöntemlere (XGBoost, Random Forest) benziyor mu? **Cevap:** Hayır. Onlar sınıflandırma (classification) yöntemleridir. SOFM bir kümeleme yöntemidir; hiç etiket kullanmadan parçalar bulur ve bunların küme olduğunu söyler. Etiket ancak sonraki labeling aşamasında devreye girer.

## 11. Mesafe Matrisi Üzerinde Single ve Complete Linkage Örneği

### 11.1 Problem

Aradan sonra tahtada bir örnek çözüldü (ekrandan, 01:15:00). Beş örneğin birbirlerine olan uzaklıkları bir mesafe matrisiyle veriliyor. Matris simetrik olduğu için yalnız ana köşegenin altı yazılmış; köşegen elemanları sıfırdır:

| | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| 1 | 0 | | | | |
| 2 | 9 | 0 | | | |
| 3 | 3 | 7 | 0 | | |
| 4 | 6 | 5 | 9 | 0 | |
| 5 | 11 | 10 | 2 | 8 | 0 |

İstenen: Beş örneği (a) single linkage ve (b) complete linkage agglomerative hiyerarşik kümeleme ile kümelemek ve her biri için bir dendrogram çizmek.

### 11.2 Single linkage çözümü

Başlangıçta bütün örnekler atomik kümedir; beş tek elemanlı küme vardır. Dendrogram, sıfırdan başlayan yatay bir mesafe ekseni üzerinde çizilir.

- **1. birleştirme:** Matristeki en küçük değer 2'dir ve $S_3$ ile $S_5$ arasındaki uzaklıktır. $S_3$ ve $S_5$, 2 seviyesinde birleşir.
- **2. birleştirme:** Matristeki bir sonraki en küçük değer 3'tür ve $S_1$ ile $S_3$ arasındaki uzaklıktır. $S_3$ ile $S_5$ aynı kümede olduğundan, single linkage'da $S_1$'in bu kümeye uzaklığı en yakın elemana göre $\min(3, 11) = 3$ olur. $S_1$, $\{S_3,S_5\}$ kümesine 3 seviyesinde katılır.
- **3. birleştirme:** Sıradaki en küçük değer 5'tir ve $S_2$ ile $S_4$ arasındaki uzaklıktır. Bu ikisi atomik kümedir ve 5 seviyesinde birleşir. (Bu anda $\{S_1,S_3,S_5\}$ kümesinin $S_2$'ye uzaklığı $\min(9,7,10)=7$, $S_4$'e uzaklığı $\min(6,9,8)=6$ olduğu için 5 gerçekten en küçük değerdir; ara adım eklendi.)
- **4. birleştirme:** Elde biri üç, biri iki elemanlı iki küme kalır. Aralarındaki en yakın örnek çifti $S_1$ ile $S_4$'tür ve uzaklıkları 6'dır. İki küme 6 seviyesinde birleşir.

Single linkage dendrogramındaki birleştirme seviyeleri: 2, 3, 5, 6. Hoca dendrogramın ölçekli çizilmediğini belirtti.

### 11.3 Complete linkage çözümü

> **Hocanın vurgusu:** Complete linkage çok karıştırılır. Kümeler arası uzaklığa karar verirken maksimum mesafe kullanılır; ama bütün kümeler arası uzaklıklar bulunduktan sonra birleştirme adımında yine **en benzeyenler**, yani en küçük uzaklıktakiler birleştirilir.

- **1. birleştirme:** Başlangıçta atomik kümeler vardır; aralarındaki uzaklık doğrudan matristen okunur. En küçük değer 2 olduğu için $S_3$ ve $S_5$, 2 seviyesinde birleşir.
- **Yeni uzaklıklar:** Kalan atomik kümeler $S_1$, $S_2$, $S_4$'tür. Bunların $\{S_3,S_5\}$ kümesine uzaklıkları maksimumla bulunur:
  - $S_2$: uzaklıklar 7 ve 10, $\max = 10$.
  - $S_1$: uzaklıklar 3 ve 11, $\max = 11$.
  - $S_4$: uzaklıklar 9 ve 8, $\max = 9$.
  - Atomik kümeler arası uzaklıklar matriste zaten vardır: $d(S_1,S_2)=9$, $d(S_1,S_4)=6$, $d(S_2,S_4)=5$.
- **2. birleştirme:** Bütün uzaklıklar içinde en küçüğü 5'tir; $S_2$ ve $S_4$, 5 seviyesinde birleşir (ekrandan, 01:35:00).
- **Yeni uzaklıklar:** Elde üç küme vardır: $\{S_3,S_5\}$, $\{S_2,S_4\}$ ve $\{S_1\}$.
  - $S_1$ ile $\{S_3,S_5\}$: $\max(3, 11) = 11$.
  - $S_1$ ile $\{S_2,S_4\}$: $\max(9, 6) = 9$.
  - $\{S_3,S_5\}$ ile $\{S_2,S_4\}$: $S_3$'ün uzaklıkları 7 ve 9, $S_5$'in uzaklıkları 10 ve 8; en büyüğü 10.
- **3. birleştirme:** En küçük uzaklık 9'dur; $S_1$, $\{S_2,S_4\}$ kümesine 9 seviyesinde katılır.
- **4. birleştirme:** Kalan iki küme $\{S_3,S_5\}$ ve $\{S_1,S_2,S_4\}$'tür. Aralarındaki en büyük uzaklık $S_1$ ile $S_5$ arasındaki 11'dir; iki küme 11 seviyesinde birleşir (ekrandan, 01:40:00).

Complete linkage dendrogramındaki birleştirme seviyeleri: 2, 5, 9, 11. Her iki yöntemin birleştirme sırası ve seviyeleri python ile kontrol edildi ve tahtadaki çözümle aynı çıktı.

### 11.4 Dendrogramı eşikten kesmek

Hiyerarşik kümelemenin amacı, dendrogramı bir eşik değerinden keserek veriyi kümelere ayırmaktır.

- **Single linkage, eşik 5.5:** Eşik çizgisi dendrogramı iki noktadan keser ve iki küme elde edilir: $\{S_1,S_3,S_5\}$ ve $\{S_2,S_4\}$.
- **Complete linkage, eşik 5.5:** Üç küme elde edilir: $\{S_3,S_5\}$, $\{S_2,S_4\}$ ve tek başına $\{S_1\}$.

> **Ders sonrası not:** Hoca single linkage için eşiği bir anda "5.30" diye de söyledi; aynı cümlede ve complete linkage karşılaştırmasında 5.5 kullanılıyor. 5 ile 6 arasındaki her eşik aynı iki kümeyi verdiği için sonuç değişmez.

## Örnek Sorular

**Soru 1** (ekrandan, 01:15:00)

Aşağıdaki mesafe matrisi verilmiştir. Beş örneği (a) single linkage, (b) complete linkage agglomerative hiyerarşik kümeleme ile kümeleyin ve her biri için bir dendrogram çizin.

| | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| 1 | 0 | | | | |
| 2 | 9 | 0 | | | |
| 3 | 3 | 7 | 0 | | |
| 4 | 6 | 5 | 9 | 0 | |
| 5 | 11 | 10 | 2 | 8 | 0 |

> **Çözüm (derste verildi):** Single linkage: $\{S_3,S_5\}$ 2'de, $S_1$ bu kümeye 3'te, $\{S_2,S_4\}$ 5'te, iki küme 6'da birleşir. Complete linkage: $\{S_3,S_5\}$ 2'de, $\{S_2,S_4\}$ 5'te, $S_1$ ile $\{S_2,S_4\}$ 9'da, iki küme 11'de birleşir. Eşik 5.5 için single linkage iki küme ($\{S_1,S_3,S_5\}$, $\{S_2,S_4\}$), complete linkage üç küme ($\{S_3,S_5\}$, $\{S_2,S_4\}$, $\{S_1\}$) verir. Ayrıntı Bölüm 11'dedir.

**Soru 2** (ekrandan, 00:50:00)

Üç sınıftan örnekler üç kümeye ayrılmıştır: Küme I'de 5 kırmızı ve 1 mavi, Küme II'de 1 kırmızı, 4 mavi ve 1 yeşil, Küme III'te 2 kırmızı ve 3 yeşil örnek vardır. Her kümenin saflığını (purity) hesaplayın.

> **Çözüm (derste verildi):** Küme I: $\frac{1}{6}\max(5,1,0)=\frac{5}{6}$; Küme II: $\frac{1}{6}\max(1,4,1)=\frac{4}{6}$; Küme III: $\frac{1}{5}\max(2,0,3)=\frac{3}{5}$.

**Soru 3** (derste sözlü, 00:55:05)

Küme I ve Küme III aynı kalsın, ama Küme II'de 3 kırmızı, 2 mavi ve 1 yeşil örnek olsun. İkinci kümeye hangi etiket verilmelidir?

> **Çözüm (derste verildi):** Yalnız çoğunluk kuralı uygulanırsa Küme I ve Küme II kırmızı olur ve mavi sınıf hiçbir kümeyi temsil etmez. Bunu önlemek için saflığı en yüksek kümeden başlanır: Küme I kırmızı ($5/6$), Küme III yeşil ($3/5$); kalan Küme II'ye kullanılmamış mavi etiketi verilir. Bu durumda Küme II'nin saflığı $2/6$ olur.

**Soru 4** (derste sözlü, 00:40:08)

Kümeler arası mesafede minimum ve maksimum mesafe kullanmanın dezavantajı nedir?

> **Çözüm (derste verildi):** İkisi de aykırı değerlere (outlier) duyarlıdır. Minimum mesafede yakın örnekler zincir gibi birbirine bağlanarak tek bir kümede toplanabilir. Buna karşılık işlem maliyetleri düşük olduğu için yaygın kullanılırlar.

## Dersin Toparlaması

Bu derste kümelemenin ikinci ana yaklaşımı olan hiyerarşik kümeleme işlendi. Agglomerative yöntem her örneği atomik bir küme olarak alıp en yakın kümeleri adım adım birleştirir; divisive yöntem tek kümeden başlayıp böler. Birleştirmede kümeler arası mesafe minimum (single linkage), maksimum (complete linkage), ortalama (average linkage) ya da merkezler arası mesafe ile tanımlanabilir; Ward (varyans) yöntemi ise birleşik kümenin küme içi varyansını en küçük yapan birleştirmeyi seçer. Birleştirmeler dendrogramla gösterilir ve dendrogram bir eşikten kesilerek kümeler elde edilir. Tahtadaki beş örnekli mesafe matrisi örneğinde iki yöntemin farklı seviyelerde birleştirdiği ve aynı eşikte farklı sayıda küme verdiği görüldü.

Kümelemenin kalitesi iç ölçütle (küme içi benzerlik yüksek, kümeler arası benzerlik düşük) ya da etiketli veride dış ölçütle değerlendirilir. Saflık (purity), her kümeye çoğunluk sınıfının etiketini verip bu sınıfın oranını ölçen basit bir dış ölçüttür. Etiket bilgisi yalnız değerlendirmede kullanılır; çoğunluk etiketlemesinde bir sınıfın kaybolması gibi sorunlarda saflık sırasına göre etiketleme ya da SOFM gibi aynı etiketi birden çok bölgeye verebilen yöntemler kullanılabilir. Bu dersle kümeleme konusu tamamlandı; sonraki derste market sepeti analizi (birliktelik kuralları) ve öneri sistemleri (recommendation systems) konularına geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
