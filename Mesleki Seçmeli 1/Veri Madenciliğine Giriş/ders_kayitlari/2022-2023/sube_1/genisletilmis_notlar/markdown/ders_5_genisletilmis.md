# Ders 5 Genişletilmiş Notu: Veri İndirgeme: Öznitelik Seçimi, Öznitelik Çıkarımı ve Temel Bileşenler Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders büyük ölçüde İngilizce anlatıldı ve altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor; bu boşluklar slayt ve tahta karelerinden tamamlandı.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Veri Ön İşleme
- 2. Veri İndirgemenin Gerekçeleri
- 3. Boyutluluk Laneti
- 4. Veri İndirgeme Stratejileri
- 5. Öznitelik Seçimi
- 6. Sayısal İndirgeme: Histogram, Kümeleme ve Örnekleme
- 7. Öznitelik Çıkarımı
- 8. Temel Bileşenler Analizi (PCA)
- 9. PCA'nın Hesaplanması
- 10. Özvektör ve Özdeğer
- 11. Bileşen Sayısının Seçimi ve Yeniden Kurulum
- Örnek Sorular

## 1. Önceki Dersin Tekrarı: Veri Ön İşleme

Ders, önceki haftada işlenen veri ön işleme görevlerinin soru-cevaplı bir tekrarıyla başladı (00:01:05). Hoca öğrencilere ön işlemede neler yapıldığını sordu; cevaplar veri temizleme, veri dönüştürme ve veri indirgeme oldu.

**Soru:** Veri dönüştürmeye neden ihtiyaç duyarız? **Cevap:** Verileri aynı birime ve aynı biçime getirmek ve farklı ölçeklerin modeli etkilememesi için normalize etmek amacıyla (00:02:47).

**Soru:** Veri temizlemede hangi teknikler kullanılır? **Cevap:** Eksik değerlerin doldurulması ve bozuk ya da gürültülü verinin çıkarılması. Eksik değerler rastgele değil, bir yöntemle doldurulur: ortanca ya da ortalama değer, ya da her sınıfın kendi ortalaması kullanılabilir (00:04:07 - 00:05:01).

## 2. Veri İndirgemenin Gerekçeleri

Slayttaki "Motivation for Data Reduction" başlığı altında daha fazla özniteliğin neden kötü olabileceği şöyle sıralandı (ekrandan, 00:10:00):

- Gereksiz (redundant) öznitelikler
- Yorumlama ve görselleştirme güçlüğü
- Büyük miktarda veriyi saklama ve işleme güçlüğü (hesaplama açısından zorlayıcı)
- Karmaşık analizlerin tüm veri kümesi üzerinde çok uzun sürmesi
- Boyutluluk laneti

Veri indirgemenin amacı, hacmi çok daha küçük ama aynı (ya da neredeyse aynı) analitik sonucu üreten bir temsil elde etmektir.

### 2.1 Yüksek korelasyonlu öznitelikler

Hoca, modellemede yüksek korelasyonlu özniteliklerin iyi mi kötü mü olduğunu sordu (00:06:57). Cevabı şöyle verdi: Yüksek korelasyon, iki özniteliğin ya aynı veri ya da birbirinden türetilmiş veri olduğunu gösterir. Bu durumda aynı bilgi modele birden çok kez verilmiş olur; bu da tahmini yanıltır ve modelin çok kötü performans göstermesine yol açabilir. Bu soruna çoklu doğrusal bağlantı (multicollinearity) problemi denir (00:07:29 - 00:07:54). Ayrıca veriyi daha az ve daha yorumlanabilir öznitelikle açıklamak her zaman daha iyidir.

### 2.2 Çok fazla öznitelik sorunu

Hocaya göre günümüzde sorun az veriye sahip olmak değil, seçilecek çok fazla veriye sahip olmaktır (00:08:31). Örnek olarak kredi kartı ya da kredi verilecek müşterileri belirlemek isteyen bir şirket verildi: bir müşteri ya da işletme hakkında yüzlerce, hatta binlerce öznitelik toplanabilir. Bu analiz için hangilerinin önemli olduğunu bulmak, çok büyük bir kümeden küçük bir alt küme seçmeyi gerektirir.

Hesaplama maliyeti de bir gerekçedir: büyük modelleri çok sayıda öznitelikle eğitmek geleneksel bilgisayarlarla haftalar sürebilir; GPU'lu ya da özel donanımlı bilgisayarlar ise elektrik tüketimi ve satın alma maliyeti bakımından pahalıdır. Bu nedenle aynı bilgiyi daha az veriyle temsil etmek gerekir (00:10:40 - 00:11:09).

## 3. Boyutluluk Laneti

Slayttaki "Curse of Dimensionality" maddeleri (ekrandan, 00:15:00):

- Öznitelik sayısını artırmak öğrenme doğruluğunu her zaman artırmaz.
- Pratikte daha fazla öznitelik eklemek performansı kötüleştirebilir.
- Gereken eğitim örneği sayısı boyut $d$ ile üstel artar, yani $k^d$; burada $k$ öznitelik başına bölme (bin) sayısıdır.

Hoca, öznitelik sayısı arttıkça model performansının garanti olarak artmadığını, çoğu zaman doğruluğun düştüğünü, daha da kötüsü eğitim maliyetinin çok büyüdüğünü vurguladı (00:12:13 - 00:12:48).

### 3.1 Üç sınıflı örnek

Slayttaki örnekte tek bir öznitelik $x_1$ üzerinde üç sınıf vardı: mavi üçgenler, yeşil kareler ve kırmızı daireler (00:13:06). Tek boyutta $k = 3$ için $3^1$ bölme yeterlidir; sınıfları ayırmak için bir ya da iki kesim noktası yeter. İki öznitelik ($x_1$, $x_2$) olduğunda $3^2 = 9$ kutu gerekir; üç boyutta noktaları yerleştirmek için $3^3$ hücreli bir küp gerekir (ekrandan, 00:15:00; 00:14:48 - 00:15:06).

Hoca bunu açıklanabilirlikle de bağladı: az parametreli bir modelde "$x_1$ değeri 5'ten büyükse üçgen, 2 ile 5 arasındaysa kare, 2'den küçükse daire" gibi basit bir kural söylenebilir. Öznitelik sayısı büyüdükçe bu açıklanabilirlik dramatik biçimde azalır (00:16:14 - 00:16:34).

### 3.2 Performans-boyut eğrisi

Slayttaki grafikte performans, boyut arttıkça önce hızla yükselir, bir tepe noktasına ulaşır, sonra giderek düşer (ekrandan, 00:15:00). Hoca tepe noktasındaki öznitelik sayısını $x'$ diye adlandırdı: bu performans açısından en uygun öznitelik sayısıdır; daha fazla öznitelik eklendikçe, eğitim verisi artsa bile performans düşebilir (00:17:06 - 00:17:31).

> **Hocanın vurgusu:** Veri indirgemenin hedefi, en yüksek performansın elde edildiği en az sayıda özniteliği bulmaktır (00:17:39 - 00:17:52).

## 4. Veri İndirgeme Stratejileri

Veri indirgeme görevleri iki ana kategoriye ayrılır: öznitelik çıkarımı ve öznitelik seçimi (00:18:11). Slayttaki tanımlar (ekrandan, 00:20:00):

- **Öznitelik çıkarımı (feature extraction):** mevcut özniteliklerden bir $f()$ eşlemesiyle yeni bir öznitelik kümesi bulur. $\mathbf{x} = [x_1, x_2, \dots, x_N]^T \xrightarrow{f(\mathbf{x})} \mathbf{y} = [y_1, y_2, \dots, y_K]^T$, $K \ll N$. Eşleme $f()$ doğrusal ya da doğrusal olmayan olabilir.
- **Öznitelik seçimi (feature selection):** özgün özniteliklerin bir alt kümesini seçer. $\mathbf{x} = [x_1, \dots, x_N]^T \rightarrow \mathbf{y} = [x_{i_1}, x_{i_2}, \dots, x_{i_K}]^T$, $K \ll N$.

Hoca, öznitelik seçiminin özgün öznitelikleri koruduğunu, yalnız alt küme aldığını; öznitelik çıkarımında ise öznitelikler kaldırılırken ya da birleştirilirken verinin dönüştürüldüğünü, yani yeni özniteliklerin özgünlerle aynı olmadığını açıkladı (00:19:15 - 00:20:29).

### 4.1 Veri küpü toplulaştırma

İlk örnek veri küpü toplulaştırmaydı (data cube aggregation): veri küpleri verinin kendisini değil, özniteliklerin ($x_1$, $x_2$, $x_3$ gibi boyutlar üzerinde) toplulaştırılmış değerlerini tutar (00:21:28 - 00:21:53). <!-- BELİRSİZ: Bu bölümdeki sayısal örnek (altyazıda "30" ve "120" geçiyor) Whisper bozması nedeniyle anlaşılamadı; ilgili kareye bakılmadı. -->

### 4.2 Parametrik temsil: regresyon doğrusu

Tahtada $x_1$, $x_2$ eksenli ve doğrusal ilişkili noktalar çizildi ve noktalara $y = mx + b$ doğrusu uyduruldu (ekrandan, 00:25:00). Örnek doğru $y = 2x - 1$ idi (00:24:03). Bu model saklandığında, noktaların kendisi yerine her $x$ için karşılık gelen $y$ değeri hesaplanabilir; tahtada $x = 0$ ve $x = 1{,}15$ değerleri yazıldı.

- $x = 0$: $y = 2 \cdot 0 - 1 = -1$
- $x = 1{,}15$: $y = 2 \cdot 1{,}15 - 1 = 1{,}3$ (ara adım eklendi; tahtada $y$ değeri yazılmamıştı)

### 4.3 Veri sıkıştırma

Bir başka strateji veri sıkıştırmadır (data compression): veri daha küçük, sıkıştırılmış bir biçimde temsil edilir. Hoca bunun boyut indirgemeye benzemediğini, özgün özniteliklerin korunduğunu belirtti (00:25:58 - 00:26:18).

## 5. Öznitelik Seçimi

Öznitelik seçiminde öznitelikler dönüştürülmez, özgün kümedekilerle aynıdır (00:28:19). Tahtadaki şemada $x_1, x_2, x_3, \dots, x_n$ özniteliklerinden oluşan 150 elemanlı bir kümeden 10 özniteliklik daha küçük bir küme seçildi; bazı öznitelikler (örneğin $x_1$) elendi (ekrandan, 00:30:00).

### 5.1 Arama uzayının büyüklüğü

Hoca, 100 öznitelikten 10'unu seçmek için kaç farklı seçenek olduğunu ve bunun rastgele yapılıp yapılamayacağını sordu (00:29:01 - 00:29:40). Bu noktada hocanın bağlantısı koptu (00:30:00 - 00:31:35) ve görüntüsünü kapattı. Sonrasında 120 ya da 150 öznitelik için seçenek sayısının çok büyük olduğunu söyledi (00:33:12 - 00:33:52). <!-- BELİRSİZ: Hocanın verdiği sayı altyazıda anlaşılmıyor ("300'e kadar büyük bir numara"). -->

> **Ek bilgi (derste anlatılmadı):** $n$ öznitelikten $k$ tanesini seçmenin yolu $\binom{n}{k}$'dır; $\binom{100}{10} \approx 1{,}73 \times 10^{13}$, $\binom{150}{10} \approx 1{,}17 \times 10^{15}$ (python ile hesaplandı). Herhangi büyüklükte alt küme düşünülürse $2^n$ seçenek vardır. Bu yüzden tüm alt kümeleri denemek pratik değildir.

### 5.2 Öznitelik alt kümesi seçimi ve sezgisel yöntemler

Slayttaki tanım (ekrandan, 00:35:00): Öznitelik seçimi (attribute subset selection), sınıfların bu özniteliklerin değerleri verildiğindeki olasılık dağılımı, tüm özniteliklerin değerleri verildiğindeki özgün dağılıma olabildiğince yakın olacak şekilde en küçük öznitelik kümesini seçmektir. Bulunan örüntü sayısını azaltır ve sonuçların anlaşılmasını kolaylaştırır.

Seçenek sayısı üstel olduğu için sezgisel yöntemler kullanılır:

- Adımsal ileri seçim (step-wise forward selection)
- Adımsal geri eleme (step-wise backward elimination)
- İleri seçim ile geri elemenin birleşimi
- Karar ağacı tümevarımı (decision-tree induction)

### 5.3 Adımsal regresyon

Adımsal regresyon (stepwise regression), hangi özniteliklerin dahil edileceğine ve hangilerinin çıkarılacağına bir regresyon algoritmasının karar verdiği bir yöntemdir; üç biçimi vardır: ileri seçim, geri seçim ve ileri-geri birleşik seçim (00:35:24 - 00:35:40).

İleri seçimde algoritma önce hedef değeri tahmin etmede en büyük etkiye sahip tek özniteliği seçer, sonra her adımda bir öznitelik daha ekler; hata ölçüsünde değişiklik kalmayınca durur. Ölçü olarak AIC kullanılır (00:35:51 - 00:36:17).

> **Ders sonrası not:** Hoca AIC'yi kök ortalama kare hata (RMSE) gibi düşünebileceğinizi söyledi (00:36:20). Bu yalnız bir benzetmedir; AIC (Akaike bilgi ölçütü) büyük olasılıkla modelin uyum iyiliğini (olabilirlik) model parametre sayısına göre cezalandıran bir ölçüttür, yani hata ile karmaşıklığı birlikte dengeler.

### 5.4 Karar ağacı tümevarımı

Karar ağaçları ağaç tabanlı bir veri yapısıdır: öznitelikler iç düğümlerde, sınıflar yaprak düğümlerde yer alır; regresyon için de kullanılabilir (00:37:30 - 00:37:51). Tahmin için önemli olan öznitelikler ağaçta temsil edilir ve köke yakın olanlar sınıflandırma için daha önemlidir (00:38:00 - 00:38:11). Örnekte altı öznitelik varken yalnız üçü ağaçta görünüyorsa bu üç özniteliğin daha önemli olduğu anlaşılır ve modelleme yalnız bu üç öznitelikle yapılabilir; modelin karar ağacı olması da gerekmez, başka algoritmalar da kullanılabilir (00:38:20 - 00:38:50).

### 5.5 Rastgele orman öznitelik önemi

Slayttaki bilgi (ekrandan, 00:40:00): Rastgele ormanlar öznitelik seçimi için iki yöntem sunar:

- Gini kirliliğindeki ortalama azalma (mean decrease Gini impurity)
- Doğruluktaki ortalama azalma (mean decrease accuracy)

Slayttaki "Top 10 Variable Importances" grafiğinde değişkenler önem sırasıyla şöyleydi:

| Değişken | x7 | x8 | x13 | x11 | x1 | x5 | x2 | x6 | x12 | x16 |
|---|---|---|---|---|---|---|---|---|---|---|
| Önem (yaklaşık) | 0,28 | 0,21 | 0,08 | 0,07 | 0,05 | 0,05 | 0,04 | 0,04 | 0,04 | 0,03 |

<!-- BELİRSİZ: Değerler çubuk grafikten gözle okundu; yaklaşık değerlerdir. -->

Hoca, rastgele ormanın özniteliklerin en önemliden en önemsize sıralandığı bir liste verdiğini ve Gini kirliliğine dayalı önemin yaygın kullanılan bir öznitelik seçim yolu olduğunu söyledi (00:40:13 - 00:40:58).

## 6. Sayısal İndirgeme: Histogram, Kümeleme ve Örnekleme

Hoca sayısal veri indirgemeyi (numeric data reduction), veriyi temsil eden daha küçük biçimler seçmek olarak tanımladı (00:41:07).

### 6.1 Histogram

Özgün veri noktalarının frekansları aralıklara (kovalara) göre sayılır: her bölgeye kaç nokta düştüğü tutulur. Özgün noktalar yerine bu küçük histogram saklanır. Histogram verinin şeklini gösterir: en sık değerlerin hangi aralıkta olduğu, nerede boşluk ve nerede ikinci bir tepe bulunduğu görülür (00:41:51 - 00:42:49).

### 6.2 Kümeleme

Veri kümelere ayrılıp her kümenin merkezi (centroid) temsilci olarak seçilebilir. Bu veri hakkında genel analiz ya da modelleme yaparken kümelerin tamamı yerine merkezler kullanılarak veri azaltılabilir (00:43:54 - 00:44:30).

### 6.3 Örnekleme

Slayttaki maddeler (ekrandan, 00:45:00):

- Örnekleme: tüm veri kümesi $N$'yi temsil edecek küçük bir $s$ örneklemi elde etmek.
- Madencilik algoritmasının veri boyutuna göre potansiyel olarak alt doğrusal (sub-linear) karmaşıklıkta çalışmasını sağlar.
- Verinin temsil edici (representative) bir alt kümesi seçilmelidir; basit rastgele örnekleme çarpıklık (skew) varsa çok kötü performans gösterebilir.
- Uyarlanır örnekleme yöntemleri geliştirilir. Katmanlı örnekleme (stratified sampling): her sınıfın ya da ilgilenilen alt kitlenin genel verideki yüzdesine yaklaşılır; çarpık veriyle birlikte kullanılır.

Hoca örnek olarak verinin %10 ya da %20'si kadar bir örneklem alınabileceğini söyledi (00:45:09). Rastgele örneklemede kitleden herhangi büyüklükte rastgele seçim yapılır (00:46:14 - 00:46:23). Günlük hayat örneği olarak bir şehirdeki insanların ortalama boyu verildi: tüm kitleyi ölçmek zordur, rastgele seçilmiş 100 ya da 1000 kişinin ortalama boyuna bakılabilir (00:46:59 - 00:47:14). Katmanlı örneklemede öğeler özgün verideki büyüklüklerine ya da oranlarına göre seçilir; hoca buna bazen kümeli örnekleme (clustered sampling) dendiğini de söyledi (00:48:57 - 00:49:14).

> **Ders sonrası not:** Hoca katmanlı örneklemeye "bazen kümeli örnekleme" de dendiğini söyledi (00:49:10). İstatistikte bu ikisi büyük olasılıkla farklı yöntemlerdir: katmanlı örneklemede her katmandan oranına göre örnek alınır; kümeli örneklemede ise kümelerin bazıları rastgele seçilip içlerindeki tüm birimler alınır.

### 6.4 Boyut indirgeme

Slayttaki "Data Reduction Method (5): Dimensionality Reduction" maddeleri (ekrandan, 00:50:00): Boyut indirgeme, karmaşık yüksek boyutlu veriyi basitleştirmenin bir yoludur; veri daha düşük boyutlu gerçel değerli bir vektörle özetlenir. Verilen $d$ boyutlu veri noktaları en az bilgi kaybıyla $r < d$ boyutlu noktalara dönüştürülür.

Bu noktada derse ara verildi; aradan sonra öznitelik çıkarım tekniklerine geçildi (00:50:09 - 01:07:39).

## 7. Öznitelik Çıkarımı

Aradan sonra hoca, adımsal regresyon ve karar ağacı tümevarımının öznitelik seçimine örnek olduğunu hatırlatıp öznitelik çıkarımına geçti (01:08:22 - 01:08:37).

### 7.1 Amaç ölçütleri

Slayttaki "Feature Extraction (cont'd)" maddeleri (ekrandan, 01:10:00):

- Matematiksel açıdan en uygun $\mathbf{y} = f(\mathbf{x})$ eşlemesini bulmak, bir amaç ölçütünü (objective criterion) eniyilemeye denktir.
- Farklı yöntemler farklı amaç ölçütleri kullanır:
  - Bilgi kaybını en aza indirmek (Minimize Information Loss): veriyi düşük boyutlu uzayda olabildiğince doğru temsil etmek.
  - Ayırt edici bilgiyi en çoğa çıkarmak (Maximize Discriminatory Information): düşük boyutlu uzayda sınıfları ayıran bilgiyi güçlendirmek.

Hoca, tipik olarak özgün öznitelik kümesinden öznitelik ya da veri kaybını en aza indiren bir eşleme fonksiyonu arandığını söyledi (01:10:05).

### 7.2 Yöntemler

Doğrusal ve doğrusal olmayan pek çok algoritma vardır; en yaygınlarından biri temel bileşenler analizidir (PCA) (01:10:22 - 01:10:30). Diğer örnekler (01:11:20 - 01:11:58):

- Bağımsız bileşen analizi (ICA): PCA'ya çok benzer ama özniteliklerin Gauss dağılımlı olduğunu varsaymaz.
- Çok boyutlu ölçekleme (multidimensional scaling).
- Düşük boyuta gömme kullanan daha gelişmiş yöntemler: Isomap, yerel doğrusal gömme (local linear embedding), t-SNE.
- Otokodlayıcılar (autoencoders).

### 7.3 Otokodlayıcı

Tahtada bir otokodlayıcı çizildi (ekrandan, 01:15:00): solda girdi kümesi $x_1, x_2, x_3, \dots, x_n$; ortada ağırlıklarla bağlı nöron katmanları (kodlayıcı, encoder); en ortada birkaç nörondan oluşan dar katman; sonra kod çözücü (decoder) katmanları ve sağda çıktı $y_1, y_2, y_3, \dots, y_k$ (tahtada $k \le N$ yazıyordu).

```text
Girdi (x1 ... xn) -> kodlayıcı katmanları -> dar katman (2-3 nöron) -> kod çözücü katmanları -> Çıktı (y1 ... yk)
```

Hoca bunun bir sinir ağı mimarisi olduğunu, özgün girdiyi alıp ağırlıklar yoluyla örneğin yalnız iki ya da üç nöronla temsil edilen daha küçük bir biçime sıkıştırdığını anlattı; $N$ çok büyük (örneğin 100) olabilir (01:13:34 - 01:14:10). Otokodlayıcılar öznitelik çıkarımı için de kullanılabilir; derste bunun ayrıntısına girilmedi (01:15:08 - 01:15:19).

## 8. Temel Bileşenler Analizi (PCA)

### 8.1 Veri sıkıştırma sezgisi

Hoca PCA'dan önce veriyi yüksek boyuttan düşük boyuta indirme fikrini anlattı (01:15:40). İki öznitelik $x_1$ ve $x_2$ arasında doğrusal bir ilişki varsa, noktaların arasından geçen bir doğru verinin değişkenliğini büyük ölçüde kapsar (01:15:53 - 01:16:06). Özgün noktalar bu tek doğruya izdüşürülürse sıraları korunur; noktadan doğruya olan uzaklıklar hatadır (01:16:54 - 01:17:10). Böylece yüksek boyutlu veri, bilgi fazla kaybedilmeden düşük boyuta küçültülür. Buradaki "bilgi", özgün noktalar, sıraları ve aralarındaki uzaklıklardır; bunlar çok fazla değişmez, büyük ölçüde korunur (01:17:40 - 01:17:57).

Slayttaki "Data Compression" örneğinde veri 3 boyuttan 2 boyuta indirildi: $x_1$, $x_2$, $x_3$ eksenli bir uzaydaki noktalar bir düzleme yakın dağılıyordu (ekrandan, 01:20:00). Hoca, üç boyutlu noktaları izdüşürmek için iki boyutlu bir düzlem gerektiğini, üçüncü boyuttaki değişkenliğin bu düzleme izdüşürüldüğünü açıkladı (01:19:36 - 01:19:49). PCA da aynı fikri, aynı süreci izler (01:20:49).

### 8.2 İzdüşüm hatası ve varyans

PCA, varyansın en çok yakalandığı ve bilgi kaybının en az olduğu doğruları bulur. İzdüşüm hatasını en aza indirmek ile değişkenliği en çoğa çıkarmak aynı şeydir (01:21:19 - 01:21:43).

Tahtada birkaç nokta çizildi (ekrandan, 01:25:00) ve hoca, kötü seçilmiş bir doğruya izdüşüm yapılırsa ne olacağını sordu.

**Soru:** Bu doğru iyi bir izdüşüm doğrusu mu? **Cevap (bir öğrenci):** Hayır; izdüşürüldüğünde bazı noktalar üst üste biner ve sıraları kaybolur. Hoca ekledi: derinlik bilgisi de büyük ölçüde kaybolur; örneğin bir nokta doğruya 4 birim, diğeri 8 birim uzaktaysa bu fark izdüşümde görünmez (01:22:29 - 01:22:57).

Toplam hata, özgün nokta ile izdüşümü arasındaki uzaklıkların toplamıdır:

$$E = \sum_{i=1}^{n} \lVert x_i - z_i \rVert$$

Hoca kare ya da mutlak değer alınabileceğini söyledi (01:25:37 - 01:25:59).

**Soru:** Seçilebilecek kaç doğru vardır? **Cevap (bir öğrenci):** Sonsuz sayıda. Bu yüzden iş kolay değildir ve daha akıllıca bir yol gerekir (01:24:29 - 01:24:42).

Doğru, toplam hatayı en aza indirecek biçimde seçilmelidir; bu doğru bulunduğunda en iyi doğrudur ve bu bir eniyileme problemidir. PCA tam olarak bunu yapar: en yüksek değişkenliği yakalayan doğruyu bulur (01:26:05 - 01:26:25). Hoca, noktaları farklı doğrulara izdüşürüp orijine taşıdığında hangi doğrudaki izdüşümlerin varyansının daha büyük olduğunu sordu; iyi doğruda izdüşümlerin varyansı büyük, hatası küçüktür (01:27:59 - 01:28:35).

### 8.3 Slayttaki PCA tanımı

Slayttaki "Principal Component Analysis (PCA)" maddeleri (ekrandan, 01:30:00):

- $n$ boyutlu $N$ veri vektörü verildiğinde, veriyi temsil etmek için en iyi kullanılabilecek $k \le n$ dik vektörü (temel bileşenleri) bul.
- PCA dönüşümde varyansı en çoğa çıkarır.
- Algoritma adımları:
  - Girdiyi normalize et: her öznitelik aynı aralığa düşsün.
  - $k$ birim dik (orthonormal) vektörü, yani temel bileşenleri hesapla.
  - Her girdi vektörü $k$ temel bileşen vektörünün doğrusal birleşimidir.
  - Temel bileşenler azalan "önem" ya da güç sırasına göre dizilir.
  - Bileşenler sıralı olduğu için zayıf bileşenler (düşük varyanslılar) atılarak veri küçültülebilir; en güçlü bileşenlerle özgün verinin iyi bir yaklaşığı yeniden kurulabilir.
- Yalnız sayısal veri için çalışır.
- Boyut sayısı büyük olduğunda kullanılır.

### 8.4 Sıralı bileşenler

Tahtada iki boyutlu veri, PC1 doğrusu ve noktaların PC1-PC2 eksenlerine taşınmış hâli çizildi (ekrandan, 01:35:00). Noktalar PC1'e izdüşürülüp yeni koordinat sistemine taşındığında, PC1 doğrultusundaki varyans zaten yakalanmıştır; kalan varyans yalnız ona dik doğrultudadır ve bunun için ikinci bir bileşen, PC2 gerekir (01:31:51). Tahtadaki sıralama:

$$PC_1 \ge PC_2 \ge PC_3 \ge PC_4 \ge \dots \ge PC_n$$

PC1 her zaman PC2'den daha fazla (ya da eşit) değişkenlik yakalar, PC2 de PC3'ten daha fazla (01:34:01 - 01:34:15).

**Soru (bir öğrenci):** PCA kullanmanın faydası nedir? **Cevap:** $n$ özniteliğe sahip veriyi tam temsil etmek için $n$ temel bileşen gerekir. PCA'nın faydası, indirgemeyi sıralı biçimde yapması ve her bileşenin ne kadar varyans açıkladığını ölçebilmemizdir. Hocanın örneğinde PC2 kalan değişkenliğin yaklaşık %24'ünü, sonraki bileşenler yaklaşık %10-11 ve %6'sını açıklıyordu ve ilk dört bileşenle özgün verinin %93'ü temsil edilebiliyordu; yani örneğin 113 ya da 27 öznitelik yerine dört öznitelik yeterliydi (01:34:28 - 01:36:48). <!-- BELİRSİZ: PC1'in yüzdesi ve birikimli toplamlar ("75, 80, 85, 93") altyazıda tutarsız; yalnız dört bileşenle %93'e ulaşıldığı açık. -->

> **Hocanın vurgusu:** PCA'nın temel faydası değişkenliğin sıralı biçimde azaltılmasıdır. %100'e ulaşmak gerekmez; kalan bileşenler %0,1, %0,2 gibi çok küçük, önemsiz değişkenlik taşır. Böylece öznitelik sayısı örneğin 113'ten 7 ya da 11'e indirilebilir ve bu bileşenlerin özgün verinin değişkenliğinin %90-95'ini kapsadığı garanti edilebilir (01:37:01 - 01:38:00).

Genellikle varyansın %90 ya da %95'i hedeflenir (01:38:25).

## 9. PCA'nın Hesaplanması

### 9.1 Veri matrisi ve ortalamanın çıkarılması

Hoca öğrencilerin doğrusal cebir dersi alıp almadığını sordu ve PCA'nın özdeğer ve özvektörlerle hesaplandığını söyledi (01:39:36 - 01:39:48). Özgün veri bir matris olarak yazılır (ekrandan, 01:55:00; 01:40:20):

$$A = \begin{bmatrix} x_{11} & x_{12} & x_{13} & \dots & x_{1p} \\ x_{21} & x_{22} & \dots & & x_{2p} \\ \vdots & & & & \vdots \\ x_{n1} & \dots & & & x_{np} \end{bmatrix}$$

İlk adım ortalama vektörünü bulmak ve her öznitelikten kendi ortalamasını çıkarmaktır: $x_{11} - \bar{x}_1$, $x_{21} - \bar{x}_1$, ...; ikinci sütun için $x_{12} - \bar{x}_2$, $x_{22} - \bar{x}_2$, $x_{32} - \bar{x}_2$ ve bu şekilde devam edilir (01:41:15 - 01:42:12).

### 9.2 Varyans-kovaryans matrisi

Ortalaması çıkarılmış matris devriğiyle çarpılarak varyans-kovaryans matrisi elde edilir (01:42:35). Elemanları şöyledir (01:43:04 - 01:43:38):

$$\sigma_j^2 = \frac{1}{n}\sum_{i=1}^{n} (x_{ij} - \bar{x}_j)^2, \qquad \sigma_{jk} = \frac{1}{n}\sum_{i=1}^{n} (x_{ij} - \bar{x}_j)(x_{ik} - \bar{x}_k)$$

Köşegende özniteliklerin varyansları, köşegen dışında kovaryanslar bulunur; matris simetriktir (01:43:34 - 01:44:52). <!-- BELİRSİZ: Bölende $n$ mi $n-1$ mi kullanıldığı altyazıdan anlaşılmıyor. -->

### 9.3 Özvektörler temel bileşenlerdir

Sonraki adım kovaryans matrisinin özvektörlerini ve özdeğerlerini hesaplamaktır (01:44:56 - 01:45:03). Özdeğerler sıralıdır: $\lambda_1 > \lambda_2 > \lambda_3 > \dots > \lambda_n$ (01:45:52). Özdeğerler doğrudan varyansa karşılık gelir: en yüksek varyans en yüksek özdeğerdir. Bu özdeğerlere karşılık gelen özvektörler tam olarak temel bileşenlerdir; özdeğerler hangi bileşenlerin seçileceğini sıralamaya yarar. En büyük özdeğerin özvektörü PC1, ikinci büyüğünki PC2'dir ve bu şekilde devam eder; $n$ yerine $k$ tanesi seçilir (01:46:01 - 01:46:50).

İkinci temel bileşen her zaman birinciye, üçüncü de öncekilere diktir (perpendicular, orthogonal); bunu üç boyuttan fazlasında çizmek zordur ama gerektiği kadar bileşen olabilir (01:48:20 - 01:48:41).

Slayttaki özet (ekrandan, 01:40:00 ve 01:45:00):

**Amaç:** varyansı en iyi koruyan $r$ boyutlu izdüşümü bulmak.

1. Özgün noktaların ortalama vektörü $\mu$ ve kovaryans matrisi $\Sigma$'yı hesapla.
2. $\Sigma$'nın özvektörlerini ve özdeğerlerini hesapla.
3. En büyük $r$ özvektörü seç.
4. Noktaları bu özvektörlerin gerdiği alt uzaya izdüşür: $y = A(x - \mu)$; burada $y$ yeni nokta, $x$ eski noktadır ve $A$'nın satırları özvektörlerdir.

Özgün veri noktaları özvektörlerin ($v_1, v_2, v_3, \dots$) doğrusal birleşimiyle yeniden üretilebilir; ama amaç hepsini değil, en az vektörle en yüksek varyansı yakalamaktır (01:50:29 - 01:50:55).

### 9.4 Kovaryansın anlamı

**Soru:** Örneğin yaş ve maaş öznitelikleri arasındaki kovaryans ne anlama gelir? **Cevap:** Kovaryans iki öznitelik arasındaki doğrusal ilişkidir; her boyutun ortalamadan birbirine göre ne kadar saptığını gösterir. Kovaryans vektör uzunluklarına (standart sapmalara) bölünürse korelasyon elde edilir; yani kovaryans geniş anlamda özniteliklerin ne kadar ilişkili olduğunu temsil eder (01:52:00 - 01:53:17). Tahtada bu örnek için "Age" ve "Salary" sütunları yazıldı (ekrandan, 01:55:00).

## 10. Özvektör ve Özdeğer

Hoca özdeğer ve özvektör hesabını doğrusal cebirden kısaca tekrar etti (01:53:52). Tahtadaki tanım (ekrandan, 01:55:00):

$$A \cdot v = \lambda \cdot v$$

Burada $v$ özvektör, $\lambda$ özdeğerdir (bir skaler). Geometrik olarak, matrisle dönüşüm yapıldığında (germe ya da sıkıştırma) özvektörün yönü değişmez; yalnız 2 ya da 5 gibi bir skalerle ölçeklenir (01:55:13 - 01:56:14).

### 10.1 Karakteristik denklem

$A v = \lambda v$ ise $A v - \lambda v = 0$ yazılabilir. $\lambda$ skaler olduğundan birim matrisle çarpılarak çıkarma yapılabilir:

$$(A - \lambda I) v = 0$$

Bu ancak iki durumda mümkündür: ya $v$ sıfır vektörüdür (önemsiz durum; her şey sıfır vektörüyle çarpılınca sıfır olur, ilginç değildir) ya da

$$\det(A - \lambda I) = 0$$

olmalıdır. Yani özvektör varsa bu koşul sağlanmalıdır (01:56:37 - 01:57:59; ekrandan, 02:00:00).

### 10.2 Örnek 1: 2x2 matris

Tahtada ve slaytta çözülen örnek (ekrandan, 02:00:00 ve 02:10:00):

$$A = \begin{bmatrix} 2 & -12 \\ 1 & -5 \end{bmatrix}$$

$$\det(A - \lambda I) = \det\left(\begin{bmatrix} 2 & -12 \\ 1 & -5 \end{bmatrix} - \begin{bmatrix} \lambda & 0 \\ 0 & \lambda \end{bmatrix}\right) = \det\begin{bmatrix} 2-\lambda & -12 \\ 1 & -5-\lambda \end{bmatrix} = 0$$

Determinant açılır:

$$(2-\lambda)(-5-\lambda) - (-12)(1) = \lambda^2 + 5\lambda - 2\lambda - 10 + 12 = \lambda^2 + 3\lambda + 2 = 0$$

$$(\lambda + 1)(\lambda + 2) = 0 \Rightarrow \lambda_1 = -1, \quad \lambda_2 = -2$$

Slaytta aynı sonuç $|\lambda I - A| = \begin{vmatrix} \lambda-2 & 12 \\ -1 & \lambda+5 \end{vmatrix} = (\lambda-2)(\lambda+5) + 12 = \lambda^2 + 3\lambda + 2 = (\lambda+1)(\lambda+2)$ biçiminde yazılıydı. Özdeğerler python ile doğrulandı.

Özdeğerler bulunduktan sonra $A v = \lambda v$ denkleminden özvektörler bulunur; $\lambda = -1$ için

$$\begin{bmatrix} 2 & -12 \\ 1 & -5 \end{bmatrix}\begin{bmatrix} x_1 \\ x_2 \end{bmatrix} = \begin{bmatrix} -x_1 \\ -x_2 \end{bmatrix}$$

sisteminden $x_1$ ve $x_2$ bulunur (02:01:22 - 02:01:57). Derste sistem sonuna kadar çözülmedi; çözümü Örnek Sorular bölümündedir.

> **Ders sonrası not:** Altyazıda matrisin elemanı bir yerde "minus 11" diye geçiyor (01:59:19); tahtada ve slaytta eleman $-12$'dir ve hesap $-12$ ile doğrudur.

### 10.3 Örnek 2: katlı özdeğer

Slayttaki ikinci örnek (ekrandan, 02:10:00):

$$A = \begin{bmatrix} 2 & 1 & 0 \\ 0 & 2 & 0 \\ 0 & 0 & 2 \end{bmatrix}, \qquad |\lambda I - A| = \begin{vmatrix} \lambda-2 & -1 & 0 \\ 0 & \lambda-2 & 0 \\ 0 & 0 & \lambda-2 \end{vmatrix} = (\lambda-2)^3 = 0$$

Karakteristik denklemin kökleri tekrar edebilir ($\lambda_1 = \lambda_2 = \dots = \lambda_k$); bu durumda özdeğerin katlılığı $k$'dır denir. Burada $\lambda = 2$ katlılığı 3 olan özdeğerdir (python ile doğrulandı).

> **Ders sonrası not:** Slaytta "$\lambda = 2$ is an eigenvector of multiplicity 3" yazıyor; doğrusu "özdeğer" (eigenvalue) olmalıdır.

## 11. Bileşen Sayısının Seçimi ve Yeniden Kurulum

PCA'nın hesaplanması özetle şöyledir: ortalaması çıkarılmış verinin (kovaryans matrisinin) özdeğer ve özvektörleri bulunur, temel bileşenler sıralanır ve varyansın %90-95'ini karşılayan bir bileşen kümesi seçilir (02:02:19 - 02:02:44). Seçilen bileşenler sınıflandırma ya da regresyon gibi veri madenciliği algoritmalarında özgün özniteliklerin yerine kullanılır (01:47:45 - 01:48:03).

Slayttaki "Variables - PCA" grafiğinde a1, a2, ... gibi çok sayıda değişken iki boyutlu bileşen düzleminde oklarla gösteriliyordu; Dim1 varyansın %39,5'ini, Dim2 %8,5'ini açıklıyordu ve okların rengi değişkenin katkısını (contrib) gösteriyordu (ekrandan, 01:50:00).

Hoca, aynı verinin PCA ile daha düşük boyutlu ve daha küçük bir biçimde temsil edilebildiğini; her özvektörün bir temel bileşen olduğunu, bazılarının yüksek, bazılarının düşük varyans yakaladığını ve tüm özvektörler kullanılırsa özgün verinin elde edildiğini söyledi (02:03:32 - 02:03:53). Bir örnekte özniteliklerin çoğunluğunun ilk bileşenlerde zaten yakalandığını, boyutta büyük bir azalmaya rağmen veri noktalarında fazla bilgi kaybedilmediğini belirtti (02:05:40 - 02:05:48). <!-- BELİRSİZ: Bu örnekteki boyut sayıları (altyazıda "144" ve "60") Whisper bozması nedeniyle doğrulanamadı. -->

Yüz görüntüleriyle yeniden kurulum örneği (ekrandan, 02:05:00): ORL yüz veritabanındaki 400 yüz görüntüsünden özyüzler (eigenfaces) hesaplandıktan sonra $P = 4$ bileşenle yüzler bulanık, $P = 200$ bileşenle tanınabilir, $P = 400$ bileşenle özgüne çok yakın yeniden kuruluyordu.

Bileşen seçiminde genellikle eşik kullanılır: her bileşen ne kadar varyans katkısı yaptığını gösterir. Hocanın gösterdiği örnekte birinci bileşen %35'ten fazla, ikincisi yaklaşık %15, üçüncüsü yaklaşık %9 katkı yapıyordu; sıralanıp toplandığında %95'e 50'den fazla öznitelik yerine yalnız 17 bileşenle ulaşılıyordu (02:06:00 - 02:06:20).

Hoca, PCA'ya benzer başka algoritmalar da olduğunu hatırlattı: otokodlayıcılar sinir ağlarıyla veriyi küçük bir biçimde temsil eder; t-SNE ve LDA gibi yöntemler de vardır (02:08:06 - 02:08:23).

> **Hocanın vurgusu:** PCA özdeğer ve özvektörleri kullanır; bu doğrusal cebir konusudur. Matrisler, vektörler, matris çarpımı, özdeğer ve özvektör hesabı makine öğrenmesi ve veri madenciliği için temel matematiktir; unutulduysa tekrar edilmesi, gerekirse çevrim içi doğrusal cebir derslerinin (örneğin MIT OpenCourseWare) izlenmesi önerildi (02:09:35 - 02:11:09).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:06:57): Modellemede yüksek korelasyonlu öznitelikler kullanmak iyi mi kötü mü? Neden?

> **Cevap (derste verildi):** Kötüdür. Yüksek korelasyon özniteliklerin aynı ya da türetilmiş veri olduğunu gösterir; aynı bilgi modele birden çok kez girer ve tahmini yanıltır (çoklu doğrusal bağlantı problemi).

**Soru 2** (derste sözlü, 00:13:29; ekrandan, 00:15:00): Tek öznitelik $x_1$ üzerinde üç sınıf (üçgen, kare, daire) varken sınıfları ayırmak için kaç karar noktası gerekir? Öznitelik başına 3 bölme ile iki ve üç öznitelikte kaç hücre gerekir?

> **Cevap (derste verildi):** Tek boyutta 3 bölme vardır ve bir ya da iki kesim noktası yeter. İki öznitelikte $3^2 = 9$, üç öznitelikte $3^3 = 27$ hücre gerekir; genel olarak $k^d$.

**Soru 3** (derste sözlü, 00:29:01): 100 öznitelikten 10'unu seçmek için kaç farklı seçenek vardır? Bu seçim rastgele yapılabilir mi?

> **Çözüm (derste verilmedi):** Seçenek sayısı $\binom{100}{10} = 17\,310\,309\,456\,440 \approx 1{,}73 \times 10^{13}$'tür (python ile hesaplandı). Tüm alt kümeleri denemek pratik olmadığı için adımsal seçim ya da karar ağacı gibi sezgisel yöntemler kullanılır.

**Soru 4** (derste sözlü, 01:21:46; ekrandan, 01:25:00): Noktaları tahtada çizilen bir doğruya izdüşürürsek büyük mü küçük mü hata yaparız? Bu doğru iyi bir izdüşüm doğrusu mu? Seçilebilecek kaç doğru vardır?

> **Cevap (derste verildi):** Kötü seçilmiş doğruda noktalar üst üste biner, sıraları ve derinlik bilgisi kaybolur; hata büyüktür. Seçilebilecek sonsuz sayıda doğru vardır. PCA toplam izdüşüm hatasını en aza indiren, eşdeğer olarak izdüşüm varyansını en çoğa çıkaran doğruyu bulur.

**Soru 5** (derste sözlü, 01:52:00): Yaş ve maaş öznitelikleri arasındaki kovaryans ne anlama gelir?

> **Cevap (derste verildi):** Kovaryans iki özniteliğin ortalamalarından birbirine göre nasıl saptığını gösteren doğrusal ilişkidir; standart sapmalara bölünürse korelasyon elde edilir.

**Soru 6** (ekrandan, 02:00:00 ve 02:10:00): $A = \begin{bmatrix} 2 & -12 \\ 1 & -5 \end{bmatrix}$ matrisinin özdeğerlerini ve özvektörlerini bulun.

> **Cevap (derste verildi, özdeğerler):** $\det(A - \lambda I) = \lambda^2 + 3\lambda + 2 = (\lambda+1)(\lambda+2) = 0 \Rightarrow \lambda_1 = -1$, $\lambda_2 = -2$.

> **Çözüm (derste verilmedi, özvektörler):** $\lambda = -1$ için $(A + I)v = 0$: $\begin{bmatrix} 3 & -12 \\ 1 & -4 \end{bmatrix}v = 0 \Rightarrow x_1 = 4x_2$, özvektör $v_1 = (4, 1)^T$. Kontrol: $A(4,1)^T = (8 - 12,\ 4 - 5)^T = (-4, -1)^T = -1 \cdot (4, 1)^T$. $\lambda = -2$ için $(A + 2I)v = 0$: $\begin{bmatrix} 4 & -12 \\ 1 & -3 \end{bmatrix}v = 0 \Rightarrow x_1 = 3x_2$, özvektör $v_2 = (3, 1)^T$. Kontrol: $A(3,1)^T = (6 - 12,\ 3 - 5)^T = (-6, -2)^T = -2 \cdot (3, 1)^T$. Sonuçlar python (numpy) ile doğrulandı.

**Soru 7** (ekrandan, 02:10:00): $A = \begin{bmatrix} 2 & 1 & 0 \\ 0 & 2 & 0 \\ 0 & 0 & 2 \end{bmatrix}$ matrisinin özdeğerlerini bulun.

> **Cevap (slaytta verildi):** $|\lambda I - A| = (\lambda - 2)^3 = 0$; $\lambda = 2$ katlılığı 3 olan özdeğerdir (python ile doğrulandı).

## Dersin Toparlaması

Bu derste veri indirgemenin neden gerektiği (gereksiz ve korelasyonlu öznitelikler, hesaplama maliyeti, yorumlanabilirlik ve boyutluluk laneti) ve iki ana yaklaşımı ele alındı. Öznitelik seçimi özgün özniteliklerden bir alt küme seçer; bunun için adımsal regresyon (ileri seçim, geri eleme), karar ağacı tümevarımı ve rastgele orman öznitelik önemi gibi sezgisel yöntemler kullanılır. Sayısal indirgemede regresyon modeli, histogram, küme merkezleri ve örnekleme (rastgele ve katmanlı) veriyi daha küçük biçimde temsil eder. Öznitelik çıkarımı ise bir $f(\mathbf{x})$ eşlemesiyle yeni öznitelikler üretir; ICA, MDS, Isomap, LLE, t-SNE, LDA ve otokodlayıcılar bunun örnekleridir.

Dersin ağırlık noktası Temel Bileşenler Analiziydi: PCA, izdüşüm hatasını en aza indiren ve varyansı en çoğa çıkaran, birbirine dik ve önem sırasına dizilmiş bileşenler bulur. Hesap, ortalaması çıkarılmış verinin kovaryans matrisinin özdeğer ve özvektörleriyle yapılır; en büyük özdeğerlere karşılık gelen özvektörler temel bileşenlerdir ve genellikle varyansın %90-95'ini karşılayan sayıda bileşen seçilir. Bir sonraki dersin sınıflandırma ve kümeleme algoritmalarıyla devam edeceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
