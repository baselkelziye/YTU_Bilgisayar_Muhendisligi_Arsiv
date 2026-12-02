# Ders 5 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor. Bu yerlerdeki içerik slayt ve tahta karelerinden tamamlandı. -->

## Genel Konular

- Önceki dersin kısa tekrarı: veri ön işleme
  - Ön işlemenin başlıca görevleri: veri temizleme, veri dönüştürme, veri indirgeme.
  - Dönüştürme: verileri aynı birime ve biçime getirmek, farklı ölçeklerin modeli etkilememesi için normalizasyon yapmak.
  - Temizleme: eksik değerleri doldurmak (ortanca, ortalama ya da sınıf ortalaması ile), bozuk ya da gürültülü kayıtları çıkarmak.
- Veri indirgemenin gerekçeleri (ekrandan, 00:10:00)
  - Gereksiz (redundant) öznitelikler, yorumlama ve görselleştirme güçlüğü, büyük veriyi saklama ve işleme maliyeti, tüm veri üzerinde çok uzun süren analizler, boyutluluk laneti.
  - Amaç: hacmi çok daha küçük ama aynı (ya da neredeyse aynı) analitik sonucu veren bir temsil elde etmek.
  - Yüksek korelasyonlu öznitelikler aynı ya da türetilmiş veridir; modele aynı bilgiyi birden çok kez vermek tahmini yanıltır (çoklu doğrusal bağlantı, multicollinearity).
  - Günümüzde sorun az veri değil, seçilecek çok fazla öznitelik olmasıdır; örneğin bir müşteri için yüzlerce, binlerce öznitelik toplanabilir.
- Boyutluluk laneti (curse of dimensionality) (ekrandan, 00:15:00)
  - Öznitelik sayısını artırmak öğrenme doğruluğunu her zaman artırmaz; pratikte performansı düşürebilir.
  - Gereken eğitim örneği sayısı boyutla üstel artar: öznitelik başına $k$ bölme varsa $d$ boyutta $k^d$ hücre gerekir.
  - Slayt örneği: $k=3$ için tek öznitelikte $3^1$ bölme, iki öznitelikte $3^2 = 9$ hücre, üç boyutta $3^3$ hücreli bir küp.
  - Performans-boyut eğrisi önce yükselip bir tepe noktasından sonra düşer; hedef en az öznitelikle en yüksek performansın elde edildiği bölgeyi bulmaktır.
- Veri indirgeme stratejileri (ekrandan, 00:20:00)
  - Öznitelik çıkarımı (feature extraction): mevcut özniteliklerden bir $f()$ eşlemesiyle yeni öznitelikler üretir; eşleme doğrusal ya da doğrusal olmayan olabilir. $\mathbf{x} = [x_1, \dots, x_N]^T \rightarrow \mathbf{y} = [y_1, \dots, y_K]^T$, $K \ll N$.
  - Öznitelik seçimi (feature selection): özgün özniteliklerin bir alt kümesini seçer; öznitelikler dönüştürülmez. $\mathbf{y} = [x_{i_1}, \dots, x_{i_K}]^T$, $K \ll N$.
- Diğer indirgeme örnekleri
  - Veri küpü toplulaştırma (data cube aggregation): öznitelikleri boyutlara göre toplulaştırarak saklamak.
  - Parametrik (sayısal) indirgeme: veriyi bir modelle temsil etmek; tahta örneği $y = 2x - 1$ doğrusu (ekrandan, 00:25:00).
  - Veri sıkıştırma (data compression).
- Öznitelik alt kümesi seçimi (ekrandan, 00:35:00)
  - Tanım: sınıfların olasılık dağılımı, tüm özniteliklerle elde edilen özgün dağılıma olabildiğince yakın kalacak şekilde en küçük öznitelik kümesini seçmek; örüntüleri azaltır, anlaşılmayı kolaylaştırır.
  - Seçenek sayısı üstel olduğu için sezgisel yöntemler kullanılır: adımsal ileri seçim, adımsal geri eleme, ikisinin birleşimi, karar ağacı tümevarımı.
- Adımsal regresyon (stepwise regression)
  - İleri seçim: en etkili tek öznitelikle başlar, hata ölçüsünde değişiklik kalmayana kadar her adımda bir öznitelik ekler. Ölçü olarak AIC kullanılır.
  - Geri eleme ve ileri-geri birleşimi de vardır.
- Karar ağacı tümevarımı
  - Ağaçta yer alan öznitelikler sınıflandırma için önemli olanlardır; köke yakın olanlar daha önemlidir.
  - Altı öznitelikten yalnız üçü ağaçta görünüyorsa, bu üç öznitelik başka bir algoritmayla modellemede de kullanılabilir.
- Rastgele orman öznitelik önemi (ekrandan, 00:40:00)
  - İki yöntem: Gini kirliliğindeki ortalama azalma (mean decrease Gini impurity) ve doğruluktaki ortalama azalma (mean decrease accuracy).
  - Slayttaki grafikte en önemli 10 değişken önem sırasıyla: x7, x8, x13, x11, x1, x5, x2, x6, x12, x16 (x7 yaklaşık 0,28, x8 yaklaşık 0,21).
- Sayısal indirgeme: histogram ve kümeleme
  - Histogram: özgün noktalar yerine her aralığa (kova) düşen sayıları saklamak; verinin şeklini korur.
  - Kümeleme: kümelerin tamamı yerine küme merkezlerini (centroid) temsilci olarak kullanmak.
- Örnekleme (sampling) (ekrandan, 00:45:00)
  - Tüm $N$ kaydı temsil eden küçük bir $s$ örneklemi almak; madencilik algoritmasının veri boyutuna göre alt doğrusal karmaşıklıkta çalışmasını sağlayabilir.
  - Basit rastgele örnekleme çarpık (skewed) veride kötü sonuç verebilir.
  - Katmanlı örnekleme (stratified sampling): her sınıfın ya da alt kitlenin genel verideki oranını korur; çarpık veriyle birlikte kullanılır.
- Boyut indirgeme (ekrandan, 00:50:00)
  - $d$ boyutlu noktaları en az bilgi kaybıyla $r < d$ boyutlu noktalara dönüştürmek.
- Öznitelik çıkarımında amaç ölçütleri (ekrandan, 01:10:00)
  - En uygun $\mathbf{y} = f(\mathbf{x})$ eşlemesini bulmak bir amaç ölçütünü eniyilemektir.
  - Bilgi kaybını en aza indirmek (veriyi düşük boyutta olabildiğince doğru temsil etmek) ya da ayırt edici bilgiyi en çoğa çıkarmak (sınıfları ayıran bilgiyi güçlendirmek).
  - Diğer yöntemler: bağımsız bileşen analizi (ICA, Gauss dağılımı varsaymaz), çok boyutlu ölçekleme (MDS), Isomap, yerel doğrusal gömme (LLE), t-SNE, LDA, otokodlayıcılar.
- Otokodlayıcı (autoencoder) (ekrandan, 01:15:00)
  - Girdi $x_1, \dots, x_n$ kodlayıcı (encoder) katmanlarıyla birkaç nörondan oluşan dar bir katmana sıkıştırılır, kod çözücü (decoder) çıktıyı $y_1, \dots, y_k$ olarak yeniden üretir; dar katman öznitelik çıkarımı için kullanılabilir.
- Temel Bileşenler Analizi (PCA) (ekrandan, 01:30:00)
  - $n$ boyutlu $N$ veri vektörü için veriyi en iyi temsil eden $k \le n$ dik (orthogonal) vektörü, yani temel bileşenleri bulur. Varyansı en çoğa çıkarır.
  - Adımlar: girdiyi normalize et; $k$ birim dik vektör (temel bileşen) hesapla; her girdi bu bileşenlerin doğrusal birleşimidir; bileşenler önem sırasına göre dizilir; düşük varyanslı zayıf bileşenler atılarak veri küçültülür.
  - Yalnız sayısal veride çalışır; boyut sayısı büyük olduğunda kullanılır.
- PCA'nın hesaplanması (ekrandan, 01:40:00)
  - Ortalama vektörü $\mu$ ve kovaryans matrisi $\Sigma$ hesaplanır; $\Sigma$'nın özvektör ve özdeğerleri bulunur; en büyük $r$ özvektör seçilir; noktalar $y = A(x - \mu)$ ile izdüşürülür ($A$'nın satırları özvektörlerdir).
- Özvektör ve özdeğer (ekrandan, 02:10:00)
  - $A v = \lambda v$; özvektörler ancak $\det(A - \lambda I) = 0$ iken sıfırdan farklı olabilir.
  - Örnek: $A = \begin{bmatrix} 2 & -12 \\ 1 & -5 \end{bmatrix}$ için özdeğerler $-1$ ve $-2$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Daha fazla öznitelik daha iyi model demek değildir
  - Öznitelik sayısı arttıkça doğruluk düşebilir, eğitim maliyeti üstel artabilir, açıklanabilirlik ciddi biçimde azalır.
- Öznitelik seçimi ile öznitelik çıkarımı arasındaki fark
  - Seçim özgün öznitelikleri olduğu gibi tutar, yalnız alt küme alır; çıkarım öznitelikleri dönüştürüp yeni öznitelikler üretir.
- PCA sıralı bir yöntemdir
  - PC1 her zaman en çok varyansı açıklar, PC2 ondan az ya da eşit, PC3 daha az; her bileşen öncekilere diktir.
  - Varyansın genellikle %90-95'ini karşılayan sayıda bileşen seçilir; geri kalan bileşenlerin taşıdığı küçük varyans önemsizdir.
- Özdeğer varyansa karşılık gelir
  - En büyük özdeğerin özvektörü PC1'dir; özdeğerler hangi bileşenlerin seçileceğini sıralamak için kullanılır.
- Doğrusal cebir veri madenciliği ve makine öğrenmesinin temelidir
  - Matrisler, vektörler, matris çarpımı, özdeğer ve özvektör hesabının tekrar edilmesi önerildi.

## Kısa Tekrar Notları

- Veri indirgeme: daha az veriyle aynı analitik sonuç.
- Yüksek korelasyonlu öznitelikler çoklu doğrusal bağlantıya yol açar.
- Boyutluluk laneti: gereken örnek sayısı $k^d$ ile büyür.
- Öznitelik seçimi alt küme alır; öznitelik çıkarımı $f(\mathbf{x})$ ile yeni öznitelik üretir.
- Seçim yöntemleri: adımsal ileri seçim, geri eleme, ileri-geri, karar ağacı, rastgele orman önemi (Gini ve doğruluk azalması).
- Sayısal indirgeme: regresyon modeli, histogram, küme merkezleri, örnekleme (rastgele, katmanlı).
- Çıkarım yöntemleri: PCA, ICA, MDS, Isomap, LLE, t-SNE, LDA, otokodlayıcı.
- PCA: veriyi ortala, kovaryans matrisini hesapla, özvektör/özdeğer bul, en büyük $r$ özvektörü seç, $y = A(x-\mu)$.
- $\det(A - \lambda I) = 0$ karakteristik denklemi özdeğerleri verir.

## Detaylı Açıklamalar

- Boyutluluk laneti örneği
  - Tek öznitelik $x_1$ üzerinde üç sınıf (üçgen, kare, daire) varsa, sınıfları ayırmak için bir ya da iki kesim noktası yeter; örneğin $x_1 > 5$ üçgen, $2 < x_1 \le 5$ kare, $x_1 \le 2$ daire gibi kolay yorumlanan bir kural yazılabilir. Öznitelik başına 3 bölme ile iki öznitelikte 9 hücre, üç öznitelikte 27 hücreli bir küp gerekir; her hücreyi dolduracak kadar örnek gereksinimi boyutla üstel artar (ekrandan, 00:15:00).
- Öznitelik seçiminde arama uzayı
  - Hoca 100 öznitelikten 10'unun kaç farklı biçimde seçilebileceğini sordu. Olası alt küme sayısı $\binom{100}{10} \approx 1{,}73 \times 10^{13}$ olduğundan tüm kombinasyonları denemek pratik değildir; bu yüzden sezgisel yöntemler kullanılır. Tahtada 150 öznitelikten 10 öznitelik seçilmesi şeması çizildi (ekrandan, 00:30:00).
- Parametrik temsil
  - Noktaların bir doğruya yakın dağıldığı durumda, noktaların kendisi yerine $y = mx + b$ biçimindeki model saklanabilir. Tahtadaki örnekte $y = 2x - 1$; $x = 0$ için $y = -1$, $x = 1{,}15$ için $y = 1{,}3$ hesaplanabilir (ekrandan, 00:25:00).
- PCA'nın sezgisi
  - İki boyutlu, doğrusal ilişkili noktalar tek bir doğruya izdüşürülürse sıraları ve aralarındaki uzaklıklar büyük ölçüde korunur. Kötü seçilmiş bir doğruda noktalar üst üste biner, sıralama ve derinlik bilgisi kaybolur. Seçilebilecek sonsuz sayıda doğru vardır; PCA toplam izdüşüm hatasını ($\sum_i \lVert x_i - z_i \rVert$) en aza indiren, eşdeğer olarak izdüşürülen noktaların varyansını en çoğa çıkaran doğruyu bulur. Üç boyutta aynı fikir veriyi bir düzleme izdüşürmektir (ekrandan, 01:20:00).
  - Noktalar PC1 eksenine izdüşürüldükten sonra kalan varyans yalnız ona dik doğrultudadır; bu doğrultu PC2 olur. Sıralama $PC_1 \ge PC_2 \ge PC_3 \ge \dots \ge PC_n$ (ekrandan, 01:35:00).
- Kovaryans matrisi
  - Veri matrisinde her öznitelikten kendi ortalaması çıkarılır ($x_{ij} - \bar{x}_j$). Ortalaması çıkarılmış matrisin devriğiyle çarpımından kovaryans matrisi elde edilir; köşegende özniteliklerin varyansları, köşegen dışında kovaryanslar bulunur ve matris simetriktir. Kovaryans iki özniteliğin birlikte nasıl değiştiğini gösteren doğrusal ilişkidir; standart sapmalara bölününce korelasyon elde edilir.
- Özdeğer örneği (ekrandan, 02:00:00 ve 02:10:00)
  - $A = \begin{bmatrix} 2 & -12 \\ 1 & -5 \end{bmatrix}$, $\det\begin{bmatrix} 2-\lambda & -12 \\ 1 & -5-\lambda \end{bmatrix} = (2-\lambda)(-5-\lambda) + 12 = \lambda^2 + 3\lambda + 2 = (\lambda+1)(\lambda+2) = 0$; özdeğerler $\lambda_1 = -1$, $\lambda_2 = -2$ (python ile doğrulandı).
  - Slayttaki ikinci örnek: $A = \begin{bmatrix} 2 & 1 & 0 \\ 0 & 2 & 0 \\ 0 & 0 & 2 \end{bmatrix}$ için $|\lambda I - A| = (\lambda - 2)^3 = 0$; $\lambda = 2$ katlılığı 3 olan özdeğerdir.
- Bileşen sayısının seçimi
  - Her bileşenin açıkladığı varyans oranı sıralanıp birikimli toplam bir eşiğe (örneğin %95) ulaşana kadar bileşen alınır. Slayttaki örnekte ilk bileşen %35'ten fazla, ikinci yaklaşık %15, üçüncü yaklaşık %9 açıklıyordu ve %95'e 50'den fazla öznitelik yerine yaklaşık 17 bileşenle ulaşılıyordu. Değişken grafiğinde Dim1 %39,5, Dim2 %8,5 varyans açıklıyordu (ekrandan, 01:50:00).
  - Yüz görüntüsü örneğinde (ORL veritabanı, 400 görüntü) $P = 4$ bileşenle bulanık, $P = 200$ ile tanınabilir, $P = 400$ ile özgüne yakın yeniden kurulum elde edildi (ekrandan, 02:05:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
