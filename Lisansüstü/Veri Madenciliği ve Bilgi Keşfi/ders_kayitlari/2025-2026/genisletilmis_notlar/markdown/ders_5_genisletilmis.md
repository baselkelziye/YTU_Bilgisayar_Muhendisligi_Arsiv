# Ders 5 Genişletilmiş Notu: Öğrenci Makale Sunumları (2): Dengesiz Veri, Karar Eşiği ve Yeniden Üretilebilirlik

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Öğrenci İstihdam Edilebilirliği Tahmini ve SHAP
- 3. Tablosal Veriye Zaman Serisi Derin Öğrenme Yaklaşımı (3D Tensör + BiLSTM)
- 4. Pima Diyabet Veri Setinde Sınıflandırma
- 5. IoT Tabanlı Fabrikalarda Anomali Tespiti
- 6. Tablosal Veride Transformer: FT-Transformer ve Seyrek Dikkat
- 7. LLM Destekli Veri Soy Takibi
- 8. Makine Öğrenmesiyle Enerji Tüketimi Tahmini
- 9. Çalışan Bağlılığı İçin Eyleme Dönük Bilgi Keşfi
- 10. Kredi Kartı Dolandırıcılık Tespitinde Random Forest ve SMOTE
- 11. Amazon Yorumlarında Şüpheli Yorum Tespiti
- 12. Deterministik Öğrenmeyle Dinamik Sistemlerin Kümelenmesi
- 13. Örnek Sorular

## 1. Dersin Biçimi

Bu ders, öğrenci makale sunumlarının ikinci haftasıydı. Hoca her sunumdan şu yapıyı bekledi: başta sunanın kamerası açık olacak, sunum 15 dakikayı geçmeyecek, önce konunun neden seçildiği, sonra makalede yapılan çalışma, en son da sunanın kendi uygulaması anlatılacak. Toplam on bir sunum dinlendi. Her sunumdan sonra hoca sınıfa soru olup olmadığını sordu; genelde sınıftan soru gelmediği için soruları hoca sordu.

Sunumların ortak teması, bir makalenin sonuçlarının yeniden üretilip üretilemeyeceğiydi. Bu sorunun etrafında dengesiz veri, karar eşiği, değerlendirme ölçütü seçimi, eksik değer doldurma ve veri sızıntısı gibi konular tekrar tekrar geçti. Bu not her sunumu bu adımlar üzerinden aktarır. Sunanların adları ve kişisel bilgileri nota alınmamıştır.

## 2. Öğrenci İstihdam Edilebilirliği Tahmini ve SHAP

### 2.1 Problem ve Veri

Makalenin amacı, öğrencilerin mezun olduktan sonra iş bulmalarını ve iş hayatında başarılı olmalarını etkileyen özellikleri veri madenciliği, makine öğrenmesi ve derin öğrenme ile belirlemektir. Önceki çalışmalarda rastgele orman, diskriminant analizi, lojistik regresyon, Naive Bayes, karar ağacı, SVM ve yapay sinir ağları kullanılmış; demografik özellikler, akademik geçmiş, notlar ve müfredat dışı etkinlikler önemli bulunmuştu. Makale iki eksiği hedefler: öğrencilerin sosyal beceri özelliklerinin kullanılmaması ve derin öğrenme ile çalışılmamış olması.

Veri seti, farklı üniversitelerde yapılan sahte iş görüşmelerinin sonuçlarından oluşur. 9 öznitelik ve yaklaşık 2982 kayıt vardır. <!-- BELİRSİZ: Kayıt sayısı altyazıda "1982" diye geçiyor; slayttaki test desteği 597 olduğu ve test payı %20 olduğu için toplamın yaklaşık 2985 olması gerekir, bu yüzden 2982 alındı. --> Öğrenci adı sütunu her kayıtta farklı olduğu için veri setinden çıkarılmıştır. Hedef iki sınıflıdır: "istihdam edilebilir" (%58) ve "daha az istihdam edilebilir" (%42). Bu oran yüzünden çalışmada veri dengeli kabul edilmiştir. Kodlamada istihdam edilebilir sınıf 0, daha az istihdam edilebilir sınıf 1 yapılmıştır.

Korelasyon incelemesinde özniteliklerle sınıf arasındaki korelasyon çok düşük çıkmıştır; yani tek bir öznitelik sınıfı tahmin etmeye yetmez. Öznitelikler arasındaki korelasyon ise genelde 0.5'in üstündedir; öznitelikler birbirine bağlıdır.

### 2.2 Yöntem

Akış şöyledir: veri seti analizi, ön işleme, %80 eğitim / %20 test bölmesi, 3 katlı çapraz doğrulama ile Grid Search yaparak en iyi hiperparametrelerin bulunması, bu hiperparametrelerle modelin yeniden kurulup test verisinde denenmesi, ölçütlerle karşılaştırma ve SHAP ile öznitelik önemlerinin belirlenmesi. Modeller SVM, lojistik regresyon, karar ağacı, rastgele orman, gradyan artırma, yapay sinir ağı, GRU ve LSTM'dir. Karşılaştırmada Matthews korelasyon katsayısı, Cohen kappa, ROC eğrisi ve sınıflandırma raporu kullanılmıştır.

Karışıklık matrislerine göre SVM istihdam edilebilir sınıfı, karar ağacı daha az istihdam edilebilir sınıfı en iyi tahmin etmiştir. Lojistik regresyonun yanlış tahminleri fazladır. Rastgele orman ve gradyan artırma aynı karışıklık matrisini vermiş ve karar ağacının biraz gerisinde kalmıştır. GRU ve LSTM iki sınıf için de iyi sonuç vermiştir.

ROC eğrilerinde lojistik regresyonun eğrisi köşegene, yani rastgele tahmin çizgisine çok yakındır; model sınıfları ayırt edememiştir. SVM, karar ağacı, rastgele orman, gradyan artırma, GRU ve LSTM'in eğrileri sol üst köşeye yakındır; YSA biraz daha geridedir (ekrandan, 00:10:00). Sınıflandırma raporlarında SVM %90'ın üzerinde doğruluk ve iki sınıfta da %90'ın üzerinde kesinlik vermiştir. Derin öğrenme modelleri birbirine bağlı, doğrusal olmayan verilerde daha iyi çalıştığı için bu veride de iyi sonuç vermiş, bütün ölçütlerle birlikte LSTM en iyi model seçilmiştir.

### 2.3 SHAP Analizi

SHAP bir özniteliğin modelin tahminine katkısını hesaplar. Katkısı ölçülecek öznitelik dışındaki özniteliklerle alt kümeler kurulur, modelin bu alt kümelerle yaptığı tahmin hesaplanır; sonra o öznitelik bu alt kümelere eklenerek hesap tekrarlanır. Aradaki farklardan yalnız o özniteliğin katkısı bulunur.

İlk SHAP grafiğinde özniteliklerin yüksek değerleri istihdam edilebilir sınıfa pozitif katkı yapmış, düşük değerleri ise daha az istihdam edilebilir sınıfa katkı yapmıştır. Ortalama SHAP değerlerine göre en önemli iki öznitelik özgüven ve fikirleri sunma yeteneği, en az önemli iki öznitelik iletişim becerisi ve konuşma biçimidir. Makale buradan, önemli olanın konuşmanın kendisi değil iletilen fikrin açık ve anlaşılır sunulması olduğu sonucunu çıkarır ve sosyal beceri gelişiminin müfredata alınmasını, düşük istihdam riski taşıyan öğrenciler için özel eğitim planları yapılmasını önerir. Daha kapsamlı ve gerçek bir veri setiyle doğrulama gerektiği de belirtilmiştir.

### 2.4 Yeniden Üretim

Sunan aynı veri setini kullanmış, kayıp ve aykırı değer kontrolü yapmış (ikisi de yoktu), aynı kodlama ve bölmeyi uygulamış, Grid Search ile kendi hiperparametrelerini bulmuştur. Sonra her model için iki rapor vermiştir: solda kendi hiperparametreleriyle, sağda makaledeki hiperparametrelerle.

Lojistik regresyon için iki rapor da neredeyse aynıdır (ekrandan, 00:15:00):

| | Kesinlik | Duyarlılık | F1 | Destek |
|---|---|---|---|---|
| Sınıf 0 | 0.60 | 0.78 | 0.68 | 332 |
| Sınıf 1 | 0.57 | 0.36 | 0.44 | 265 |
| Makro ortalama | 0.59 | 0.57 | 0.56 | 597 |
| Ağırlıklı ortalama | 0.59 | 0.59 | 0.57 | 597 |

Matthews korelasyonu 0.157, Cohen kappa 0.147, doğruluk 0.59'dur. Soldaki model `max_iter=100, penalty='l1', solver='liblinear'`, sağdaki `max_iter=200` ile kurulmuştur. Lojistik regresyon bu veri seti için uygun değildir.

SVM, karar ağacı, rastgele orman (hiperparametreler makaleyle aynı çıkmıştır) ve gradyan artırma iki durumda da %90'ın üzerinde yakın sonuçlar vermiştir. YSA, GRU ve LSTM'de ise fark büyüktür: kendi hiperparametreleriyle YSA %88 doğruluk verirken makaledeki hiperparametrelerle %59'da kalmıştır. GRU ve LSTM'de de durum aynıdır. Kendi hiperparametreleriyle en iyi model yine LSTM çıkmıştır. LSTM ile SHAP kodunda hata alındığı için SHAP rastgele ormanla yapılmış, fikirleri sunma yeteneği yine en önemli iki öznitelikten biri çıkmıştır.

**Soru:** Karışıklık matrislerinde sınıf 1 "daha az istihdam edilebilir" sınıf. Hedef sınıf o mu, neden böyle seçilmiş? **Cevap:** Makale daha az istihdam edilebilir öğrencileri bulup onların bu özelliklerini geliştirerek iş piyasasına hazırlamayı hedeflediği için bu sınıfı 1 yapmıştır.

**Soru:** Tablolarda iki sınıfın ölçütleri ve altında ağırlıklı ortalama var. Ağırlıklı ortalamada ne yapılıyor? **Cevap:** Makro ortalama sınıfların sonuçlarını toplayıp sınıf sayısına böler, sınıfları eşit sayar. Ağırlıklı ortalama her sınıfın sonucunu o sınıfın örnek oranıyla çarparak toplar; dengesiz veride daha doğru sonuç verir.

> **Hocanın vurgusu:** Sınıf 0 ve sınıf 1 için bütün ölçütleri ayrı ayrı vermek ve altında ağırlıklı ortalamayı göstermek doğru bir yaklaşımdır. İki sınıf da birlikte raporlandığında hangisine 0, hangisine 1 dendiği önemini büyük ölçüde yitirir; çünkü amaç iki tarafı da doğru bilmektir.

Tablodaki değerlerle ağırlıklı kesinlik $(0.60\cdot 332+0.57\cdot 265)/597\approx 0.587$, ağırlıklı duyarlılık $(0.78\cdot 332+0.36\cdot 265)/597\approx 0.594$ çıkar; ikisi de tablodaki 0.59 ile uyumludur (python ile kontrol edildi).

## 3. Tablosal Veriye Zaman Serisi Derin Öğrenme Yaklaşımı (3D Tensör + BiLSTM)

### 3.1 Motivasyon

Kredi riski ya da müşteri analizi gibi tablosal verilerde klasik makine öğrenmesi yöntemleri baskındır; derin öğrenme geride kalır. İncelenen 2024 tarihli makale ("Time Sequence Deep Learning for Ubiquitous Tabular Data"), tablosal veriyi tek adımlık bir zaman serisi gibi biçimlendirerek LSTM ağlarının gücünden yararlanmayı önerir (ekrandan, 00:20:00). Makale kod paylaşmadığı için sunan mimariyi sıfırdan, hem PyTorch hem Keras ile iki ayrı uygulama olarak yazmıştır. Amaçlar: makaledeki yüksek başarı iddialarını doğrulamak, yöntemin eksiklerini bulmak ve iyileştirme önermek.

### 3.2 3D Tensör Dönüşümü ve Mimari

Tablosal veri iki boyutludur: satırlar örnekler, sütunlar özniteliklerdir. Makalenin yeniliği her satırı bağımsız bir zaman serisi gibi düşünmektir. LSTM katmanları üç boyutlu girdi beklediği için veri şöyle dönüştürülür:

$$(N, F) \;\rightarrow\; (N, 1, F)$$

Burada $N$ örnek sayısı, $F$ öznitelik sayısı, ortadaki 1 ise zaman adımı sayısıdır. Yani veriye yalnız bir boyut eklenir, içerik değişmez.

Mimari 3 katmanlı, yığılmış çift yönlü LSTM'dir: birinci katmanda 60, ikincide 80, üçüncüde 120 birim vardır. Çift yönlü olduğu için çıktı boyutları iki katına çıkar ve şekilde 120, 160, 240 olarak görünür. Çıkışta sigmoid aktivasyonlu bir dense katman vardır; sigmoid hedef için 0 ile 1 arasında bir olasılık verir. Kayıp fonksiyonu olarak makale ikili çapraz entropi yerine ortalama kare hata (MSE) tercih etmiştir; sunan bunu değiştirmemiştir.

### 3.3 Deney Kurulumu

Bütün rastgelelik kaynakları (CPU, GPU, NumPy) her çalıştırmada aynı sonucu almak için 42 tohumuyla sabitlenmiştir. 5 katlı çapraz doğrulama kullanılmıştır. Altı veri seti vardır: German Credit (kategorik ve numerik iki sürümü), Australian Credit, Taiwan Credit, GMSC (Give Me Some Credit), HELOC ve Adult Income. Ön işlemede eksik veriler ortalama/mod ile doldurulmuş, One-Hot kodlama, MinMaxScaler ile 0-1 aralığına ölçekleme ve IQR ile aykırı değer kırpma yapılmıştır.

### 3.4 Kritik Bulgu: Sabit Eşik Sorunu

Makale karar eşiğini sabit 0.57 seçmiştir. GMSC veri seti aşırı dengesizdir: %93 negatif, %7 pozitif. Model hatayı düşürmek için bütün tahminleri 0.05 ile 0.10 arasına sıkıştırır. Tahmin (en fazla 0.10) eşikten (0.57) küçük olduğu için model her örneğe 0 (negatif) der ve F1 skoru 0 olur (ekrandan, 00:25:00). Makale bu dengesizliği nasıl aştığını (örtük bir dengeleme mi, farklı bir eşik mi) belirtmemiştir; verdiği algoritmada böyle bir ön işleme adımı yoktur.

Makaledeki sonuçlar bir tablo hâlinde, sunanın PyTorch sonuçlarıyla yan yana gösterilmiştir. Bütün ön işleme adımları uygulanmasına rağmen makaledeki değerlere ulaşılamamış, GMSC'de kesinlik, recall ve F1 tamamen 0 gelmiştir.

### 3.5 Önerilen Çözüm: Uyarlanır Eşik

Sabit 0.57 yerine en iyi eşik veri setinin karakterine göre dinamik olarak bulunur. Her katta doğrulama kümesindeki F1'i en büyük yapan eşik değeri taranır; test kümesinde bu eşik kullanılır. Bu, eğitimi uzatır ama skorları yükseltir ve GMSC gibi dengesiz verilerde F1'in sıfır çıkmasını önler.

Örneğin German kategorik veride PyTorch ile sabit eşikte AUC 0.65 iken uyarlanır eşikte 0.75'e çıkmıştır; makalede ise 0.92 raporlanmıştı. Genel olarak yaklaşık 0.10'luk bir artış görülmüştür. Kütüphane farkı da vardır: PyTorch'un varsayılan ağırlık başlatma yöntemi farklı olduğu için Keras'a göre biraz daha kararlı çalışmış, aralarında yaklaşık 0.01 fark görülmüştür. German Credit'in numerik ve kategorik sürümleri arasında da yaklaşık %5 başarı farkı vardır; makalede de numerik sürüm daha düşük, kategorik sürüm daha yüksek sonuç vermiştir.

Sonuç olarak önerilen "3D tensör + BiLSTM" yaklaşımı teknik olarak çalışır ve tablosal veride öğrenebilir. Ama makale kritik hiperparametreleri ve dengesizlik stratejisini paylaşmadığı için yeniden üretilebilirlik açısından eksiktir. Sunanın katkısı uyarlanır eşik yöntemidir (ekrandan, 00:30:00). Sunan, önceki sunumlarda da geçen SMOTE gibi raporlanmamış bir veri dengeleme ya da eşik ayarı yapılmış olabileceğini düşündüğünü söyledi.

**Soru:** Uyarlanır eşiği her kat için ayrı mı seçiyorsun? Yalnız çıkan sonuçları eşikten geçirmek için kullanıyorsan neden eğitim uzun sürsün? **Cevap:** Evet, her katta doğrulama kümesindeki F1'i en büyük yapacak eşik taranıyor ve bulunan eşik test kümesinde kullanılıyor. Tarama doğrulama aşamasında da yapıldığı için süre uzuyor.

## 4. Pima Diyabet Veri Setinde Sınıflandırma

### 4.1 Veri ve Referans Çalışma

Pima Indians Diabetes veri seti, Amerika'daki Pima yerli halkından kadın hastaların verilerinden oluşur (ekrandan, 00:35:00). 768 hasta ve 8 öznitelik vardır: glikoz, kan basıncı, deri kalınlığı, insülin, BMI, hamilelik sayısı, yaş ve benzerleri. Sunan, referans makalenin derin öğrenme tarafında eksik olduğunu, ön işleme ve model eğitim parametreleri hakkında bilgi vermediğini, veri hakkında da hatalı bilgiler içerdiğini belirtti.

Referans çalışmanın sonuçları (ekrandan, 00:35:00):

| Model | Doğruluk | Duyarlılık (Recall) |
|---|---|---|
| Lojistik regresyon | 82.46 | 68.23 |
| Rastgele orman | 81.81 | 68.88 |
| Naive Bayes | 79.22 | 64.44 |
| SVM | 79.22 | 59.99 |

Bu problemde recall daha önemlidir; nedeni aşağıda açıklanıyor.

### 4.2 Keşifsel Analiz

Veri dengesizdir: 0 sağlıklı, 1 hasta demektir ve 768 kişiden yaklaşık 500'ü sağlıklıdır. Sonuçla (outcome) en yüksek korelasyonu glikoz gösterir; ardından hamilelik sayısı, BMI ve yaş gelir.

Veride biyolojik olarak imkânsız değerler vardır: glikoz, kan basıncı, deri kalınlığı, insülin ve BMI sütunlarında 0 değerleri görülür; özellikle insülin ve deri kalınlığında çok sayıda 0 vardır. Bu, veri toplanırken ölçüm yapılmamış hastaların değerinin 0 ile doldurulduğunu gösterir. Bu 0'ların gerçekçi değerlerle doldurulması gerekir.

### 4.3 Ön İşleme Hattı

Sunanın kurduğu hat üç adımlıdır:

- Beş öznitelikteki imkânsız 0 değerleri NaN (eksik) olarak işaretlenir.
- Doldurmada mesafe tabanlı bir yöntem kullanılacağı için bütün 8 öznitelik standartlaştırılır. Örneğin insülinde 400-500 gibi değerler normalken BMI 20-30 civarındadır; standartlaştırma yapılmazsa büyük ölçekli sütun mesafeye baskın gelir.
- KNN Imputer ile doldurma yapılır. Örneğin X hastasının insülin değeri eksikse, insülin dışındaki sütunlara göre X'e en çok benzeyen K hasta bulunur ve bu hastaların ortalama insülin değeri X'e yazılır.

Ön işleme sonrası standartlaştırılmış verilerin çoğu -2 ile 2 arasındadır ve dağılımlar normal dağılıma benzer; eksikler tamamlanmıştır.

### 4.4 Model Eğitimi

Referans çalışmadaki dört modele bir MLP eklenmiştir. Optimizasyon yapılabilen modellerde Grid Search uygulanmıştır. Eğitim/test ayrımı yerine 5 katlı çapraz doğrulama kullanılmıştır. Ağaç tabanlı yöntemler başta olmak üzere sınıf ağırlıklandırma uygulanmıştır: veri dengesiz olduğu için model herkese "sağlıklı" demeyi öğrenirse bile yüksek doğruluk alabilir. Ön işleme her katta ayrı yapılmıştır; böylece veri sızıntısı önlenmiştir.

> **Ders sonrası not:** Sunan, yaklaşık 750 kişiden 500'ü sağlıklı olduğu için herkese "sağlıklı" diyen bir modelin %75 doğruluk alacağını söyledi. Doğrusu $500/768\approx 0.65$, yani yaklaşık %65'tir (python ile kontrol edildi). Sonuç değişmez: böyle bir model hiçbir hastayı yakalamadan yüksek görünen bir doğruluk alır.

### 4.5 Sonuçlar

Karşılaştırma 5 katlı çapraz doğrulamayla yapılmıştır (ekrandan, 00:40:00):

| Model | Doğruluk (bu çalışma) | Doğruluk (makale) | Recall (bu çalışma) | Recall (makale) |
|---|---|---|---|---|
| Lojistik regresyon | ±4.76 (değer okunamadı) | 82.46 | 73.49 ± 2.88 | 68.23 |
| Rastgele orman | ±2.53 (değer okunamadı) | 81.81 | 72.03 ± 4.10 | 68.88 |
| Naive Bayes | 73.82 ± 3.77 | 79.22 | 61.19 ± 3.06 | 64.44 |
| SVM | 74.09 ± 2.33 | 79.22 | 76.89 ± 3.07 | 59.99 |

<!-- BELİRSİZ: Lojistik regresyon ve rastgele orman doğruluk değerleri karede lejantın altında kaldığı için okunamadı; yalnız standart sapmaları görünüyor. -->

Doğrulukta bütün modeller makalenin gerisinde kalmıştır. Recall'da ise Naive Bayes dışındaki bütün modeller makaleyi geçmiştir; özellikle SVM yaklaşık 17 puanlık artış göstermiştir ($76.89-59.99=16.90$). Sunan, doğrulukta geçilememesini makalenin k-katlı doğrulama yerine tek bir train/test bölmesi kullanmasına bağladı: veri az olduğu için test kümesine hasta olmayan örnekler fazla düşerse doğruluk daha yüksek çıkabilir. Bu yüzden recall üzerinden değerlendirmeyi daha doğru buldu. MLP %67.9 recall almış, Naive Bayes'ten iyi ama çok daha iyi değildir. Genel olarak en iyi recall'u SVM vermiştir.

Karışıklık matrisinde gerçek hastalar ayrı bir satırda görünür. Hasta olan birine "hasta değil" demek, hasta olmayan birine "hasta" demekten çok daha kötü sonuç doğurur; bu yüzden recall daha önemlidir. Bütün modellerde kesinlik (precision) düşüktür; bu da örnekler arasında belirgin bir ayrışma olmadığını gösterir. Standart sapmalar da yüksektir: %2-%3 kabul edilebilir, ama %7 oldukça büyük bir sapmadır.

Hoca, veri setinin çok eski olduğunu ve bugüne kadar çok sayıda çalışmada kullanıldığını, oldukça sığ bir veri olduğunu, bu yüzden sonuçların düşük kalmış olabileceğini belirtti.

## 5. IoT Tabanlı Fabrikalarda Anomali Tespiti

### 5.1 Makalenin Verisi ve Ön İşleme

Makale, bir endüstriyel üretim tesisinde 6 ay boyunca gerçek sensörlerden toplanan 15.000 kayıtla çalışır (ekrandan, 00:45:00). Öznitelikler ortam sıcaklığı, ışık şiddeti, hareket algılama, kapı/pencere durumları ve güç tüketimidir; bir fabrikadaki genel davranışları temsil ederler. Anomaliler 1 olarak etiketlidir ve oranları %17.4'tür; anomali tespitinde verinin dengesiz olması normaldir.

Ön işleme adımları:

- Eksik veriler medyan ile doldurulur.
- Aykırı değerler için değiştirilmiş Z-skoru (modified Z-score) ve 3.5 eşiği kullanılır.
- Ölçekleme için MinMax normalizasyonu yapılır.
- Sınıf dengesizliği için SMOTE yalnız eğitim verisine uygulanır.
- Öznitelik mühendisliğinde 5 adımlı hareketli ortalama alınır ve PCA ile boyut indirgenerek varyansın %95'i korunur.

### 5.2 Modeller ve Sonuçlar

Üç model karşılaştırılır: Logistic Boosting (100 zayıf öğrenici, en büyük ağaç derinliği 5; dengesiz veride iyi çalışır), rastgele orman (100 ağaç) ve SVM (yüksek boyutlu uzaylarda etkili). En başarılı model Logistic Boosting'dir: doğruluk %96.6, kesinlik %93, recall %94, ROC-AUC 0.99. Diğer modeller de ona yakındır ama bütün ölçütlerde Logistic Boosting öndedir.

Hata profili analizi önemlidir. Bir fabrikada anomaliyi kaçırmak istenmez: rastgele ormanda yanlış negatif sayısı 401 iken Logistic Boosting'de 117'dir. Öte yandan gereksiz alarm, yani anomali olmayan bir durumu anomali saymak da operasyonel maliyettir: yanlış pozitif sayısı SVM'de 280, Logistic Boosting'de 134'tür. En dengeli hata profili Logistic Boosting'dedir.

### 5.3 Öznitelik Katkı Analizi

Her öznitelik çıkarılınca performanstaki düşüş ölçülmüştür (ekrandan, 00:50:00):

| Çıkarılan öznitelik | Δ Doğruluk | Δ Kesinlik | Δ Recall | Δ F1 |
|---|---|---|---|---|
| Ortam sıcaklığı | -2.5% | -2.1% | -2.3% | -2.4% |
| Işık şiddeti | -1.4% | -1.6% | -1.5% | -1.4% |
| Hareket algılama | -4.9% | -5.0% | -4.6% | -4.8% |
| Pencere durumu | -1.2% | -1.0% | -1.3% | -1.1% |
| Kapı durumu | -2.0% | -1.8% | -2.2% | -2.1% |
| Güç tüketimi | -6.5% | -6.1% | -6.0% | -6.2% |

Güç tüketimi ve hareket algılama anomali tespitinde en belirleyici öznitelikler olarak öne çıkar; çevresel özelliklerin (ışık, kapı/pencere) etkisi küçüktür.

### 5.4 Logistic Boosting'in Teknik Üstünlüğü

Makale Logistic Boosting'in üstünlüğünü dört maddede açıklar (ekrandan, 00:55:00):

- Topluluk öğrenme yapısı: zayıf öğrenicilerden güçlü model oluşturma ve iteratif ağırlıklandırma.
- Sınıf dengesizliğine dayanıklılık: azınlık sınıfı (anomaliler) için yapısal çözüm.
- Karmaşık etkileşim yakalama: doğrusal olmayan ilişkileri gradyan tabanlı ağaçlarla modelleme.
- Hızlı yakınsama: 50 iterasyonda stabil, 80 iterasyonda optimum performans.

Eğitim süresi 10 saniyenin altındadır; bu, gerçek zamanlı ve uç (edge) sistemler için idealdir.

### 5.5 Sunanın Çalışması

Sunan Kaggle'daki pompa sensör verisini (52 sensör) kullanmıştır. Etiketler normal, arızaya yakın ve arızalıdır; arızaya yakın ve arızalı durumlar anomali sayılarak problem ikili sınıflandırmaya çevrilmiştir. Bu veri de dengesizdir.

Ön işlemede zaman serisi yapısı korunarak eksikler enterpolasyonla doldurulmuştur (makalede medyan vardı). Aykırı değerler anomali olabileceği için silinmemiş, RobustScaler ile ölçeklenmiştir. PCA ile 52 öznitelik 10 temel bileşene indirgenmiştir. Model olarak XGBoost seçilmiş, `scale_pos_weight` ile anomali hatalarının cezası artırılmıştır; böylece anomaliyi kaçırmak model için daha maliyetli olur.

Sonuçlar: kesinlik 95, recall 91, F1 93; doğruluk yaklaşık 98. <!-- BELİRSİZ: Doğruluk altyazıda "198" diye bozuk geçiyor; karede doğrulanamadı. --> ROC-AUC mükemmele yakındır. Kesinlik ve recall ile F1 tutarlıdır: $2\cdot 0.95\cdot 0.91/(0.95+0.91)\approx 0.93$ (python ile kontrol edildi). Makaledeki modeller de aynı veride eğitilmiş; XGBoost diğerlerinden daha dengeli çıkmış, yalnız kesinlikte geride kalmış, recall ve F1'de daha başarılı olmuştur.

**Soru:** Veriyi modele verirken hangi bölme tekniğini kullandın, k-katlı çapraz doğrulama mı, yüzdesel bölme mi? **Cevap:** Sensörlerin zamana göre değişimi önemli olduğu için zamansal ilişkiyi koruyarak belirli periyotlara göre böldüm. Hoca bunun zaman serilerinde kullanılan pencereleme tekniği olduğunu belirtti.

**Soru:** Ne kadar eğitim, ne kadar test örneğin oldu? **Cevap:** %75 / %25. Anomaliler çok az olduğu için %80 / %20 bölmede teste yeterli anomali düşmüyordu, test payı %25'e çıkarıldı.

**Soru:** Veri dengesiz ve anomali sayısı az. Dengelemek için bir yöntem kullandın mı, makalede kullanılmış mı? **Cevap:** Makalede SMOTE kullanılmış, sunan ise anomalilerin az olmasını doğal bulduğu için kullanmamış.

> **Hocanın vurgusu:** Anomalinin az olması doğaldır, ama çok az olduğunda modeli eğitmek mümkün olmaz. %50-%50 yapılmasa da belli bir düzeye kadar dengeleme işe yarayabilir; denenmelidir.

## 6. Tablosal Veride Transformer: FT-Transformer ve Seyrek Dikkat

### 6.1 Motivasyon

Tablosal veride rastgele orman gibi klasik yöntemler hâlâ çok güçlüdür; korelasyon kurmada sorun çıkarmadan doğru sonuç verirler. Transformer mimarilerinde eğitim daha uzun sürer, ama dikkat mekanizması özellikle veri büyüdükçe daha fazla katkı sağlar. Küçük verilerde ise korelasyonlarda anlam kayması yaşanabilir. Sunum, tablosal veride transfer öğrenme ve seyrek dikkat (sparse attention) kullanan bir makaleyi inceler.

### 6.2 FT-Transformer

Önerilen modelin temeli, Yandex ekibinin 2021'de "Revisiting Deep Learning Models for Tabular Data" makalesinde tanıttığı FT-Transformer'dır (Feature Tokenizer + Transformer) (ekrandan, 01:10:00). Feature Tokenizer her sayısal özniteliği $x^{(num)}\cdot W^{(num)} + b^{(num)}$ ile, her kategorik özniteliği ise kendi gömme tablosundan bir vektörle token'a dönüştürür. Token dizisinin başına sınıflandırma için bir [CLS] token eklenir. Diziler Transformer katmanlarından geçer (her katmanda Norm, çok başlı öz dikkat, toplama; Norm, ileri beslemeli ağ, toplama) ve son katmandaki [CLS] temsili ile tahmin yapılır.

Transformer sayesinde 10.000, 20.000, 22.000 gibi sayısal değerler arasında da tokenizer aracılığıyla anlam, yani korelasyon kurulabilir. Klasik yaklaşımda sayısal ve kategorik öznitelikler arasındaki ilişkiyi kurmak için veriyi elle incelemek gerekir.

Sonraki makalenin kullandığı FTT+ modelinde ReLU yerine ReGLU (Rectified Gated Linear Unit) kullanılır; bu aktivasyon hazır Torch ya da TensorFlow katmanlarında yoktur (ekrandan, 01:10:00):

$$\mathrm{ReGLU}(x,W,V,b,c)=\max(0,\,xW+b)\otimes(xV+c)$$

$$\mathrm{GeGLU}(x,W,V,b,c)=\mathrm{GELU}(xW+b)\otimes(xV+c)$$

### 6.3 Önerilen Yaklaşım

İlk FT-Transformer upstream/downstream ayrımı yapmaz. Önerilen yaklaşımda:

- Ön eğitimde (upstream, verinin %80'i) seyrek dikkat kullanılır: verinin tamamıyla değil, yalnız öznitelikler arasında seçili bağlantılarla dikkat hesaplanır. Bu Transformer'a zaman kazandırır ve performansı artırır.
- İnce ayarda (downstream, %20) tam dikkat kullanılır.

Eğitim, doğrulama ve test için %65, %15, %20 bölmesi kullanılmıştır. Ana öneri "seyrek ön eğitim + tam ince ayar" olsa da diğer üç birleşim de (tam-tam, tam-seyrek, seyrek-seyrek) ve klasik modeller test edilmiştir. Grafiklerdeki adlandırmada FTT tam dikkati, FTT+ seyrek dikkati gösterir; örneğin FTT+_FTT seyrek ön eğitim + tam ince ayardır. Makale seyrek dikkat kodunu paylaşmadığı için sunan kodu kendisi yazmıştır.

### 6.4 Sonuçlar

Gesture veri setinden 200, 400, 600 ve 800 örnek alınarak modeller karşılaştırılmıştır (ekrandan, 01:15:00). 800 örnekte en yüksek doğruluğa yaklaşık 0.747 ile FTT+_FTT (seyrek ön eğitim + tam ince ayar) ulaşmıştır; ardından yaklaşık 0.742 ile FTT_FTT+ gelir. Rastgele orman 400 örnekte bile yaklaşık 0.738'e çıkmış ve bütün boyutlarda lidere yakın kalmıştır. FTT_FTT'de 800 örnekte beklenmeyen bir düşüş görülmüştür (yaklaşık 0.728'den 0.723'e); makalede böyle bir düşüş yoktur ve sunan bunun kendi kodundan kaynaklanabileceğini söyledi.

Makalenin sonuçları daha doğrusal bir artış gösterir ve daha yüksek değerlerden başlar; makale 15 farklı tohumla 15 deney yapıp en iyi sonuçları raporlamıştır. Sunanın sonuçları makaleye paralel ilerlemiş ama daha düşük başlamıştır. Bütün veri setlerinde (gesture, otto ve diğerleri) seyrek dikkatten tam dikkate geçen mimari gesture ve otto'da iyi performans göstermiştir. XGBoost bazı veri setlerinde daha yüksek sonuç vermiş, rastgele orman otto'da yaklaşık 0.98 ile yüksek kalmıştır.

Çıkarım: küçük veri setlerinde (200-800 örnek) önce seyrek dikkatle ön eğitim, sonra tam dikkatle ince ayar etkilidir. Ama rastgele orman gibi klasik yöntemler eğitim hızı ve basitlik açısından hâlâ geçerlidir. Gelecek çalışma önerileri: daha akıllı bir seyreklik, hibrit modeller ve tablosal verinin yanında video, fotoğraf gibi çoklu veri türleri.

**Soru:** Bir yerde rastgele orman ve XGBoost'un daha hızlı çalıştığını söylediniz, ama avantajlarda sanki seyrek dikkatin daha hızlı olduğu ve gürültülü veride daha başarılı olduğu yazıyordu. Doğru mu? **Cevap:** Gürültülü veride daha başarılı olması makalenin çıkarımlarından biri, ama sunan bu performansı tam elde edememiş. Seyrek dikkatin hesaplama maliyetini düşürmesi Transformer mimarisi içindeki bir karşılaştırma için yazılmış; rastgele orman ve XGBoost buna rağmen daha hızlı ve güçlü kalıyor. Hoca ifadenin çelişkili göründüğü için sorduğunu belirtti.

## 7. LLM Destekli Veri Soy Takibi

### 7.1 Problem

Bir model kötü sonuç verdiğinde ilk akla gelen genellikle model parametrelerini değiştirmektir. İncelenen 2025 tarihli makale ("An LLM-Guided Platform for Multi-Granular Collection and Management of Data Provenance"), hatanın ön işleme adımlarında olabileceğini vurgular: veri ne kadar doğru şekillendirilirse modelin sonucu da o kadar iyi olur. Makale, ön işleme kodunu LLM ile inceleyip her adımda verinin nasıl değiştiğini ortaya çıkarır. Önceki çalışmalardan farkları: LLM kullanımı, bir arayüz ve tek ya da iki yerine dört farklı ayrıntı düzeyi.

### 7.2 Veri Soy Takibi

Veri soy takibi (data provenance) bir verinin yaşam döngüsünü uçtan uca izler; bir çıktının neden ve nasıl bu hâle geldiğini gösterir. Bir hücrenin, bir sütunun ya da bütün veri setinin geçmişi görülebilir. Üç temel bileşeni vardır:

- Varlıklar (entities): geçmişi izlenecek şey; hücre, sütun ya da veri setinin kendisi.
- Etkinlikler (activities): bu varlıklara uygulanan işlemler; eksik satırları silmek, dönüştürmek, kategorik kodlamak.
- İlişkiler (relations): etkinliklerle varlıklar arasındaki bağlar; bir varlığın bir etkinlik tarafından üretilmesi ya da kullanılması.

### 7.3 PROLIT Sistemi ve Ayrıntı Düzeyleri

Makaledeki sistemin adı PROLIT'tir: LLM rehberli veri soy takibi, otomatik kod analizi ve grafik tabanlı provenance saklama yapar (ekrandan, 01:25:00). Arayüz, her ön işleme adımını (eksik değerli satırları silme, öznitelik ve hedefi ayırma, sayısal eksikleri doldurma, One-Hot uygulama, sütun adlarını düzenleme gibi) sırayla bir grafik üzerinde gösterir. Böylece koddan alınan bilgi görselleştirilir ve analiz kolaylaşır.

Dört ayrıntı düzeyi vardır:

- Sketch düzeyi: en özet hâl; yalnız hangi işlemlerin sırayla uygulandığını verir (boş satırları silme, bir değeri başkasıyla değiştirme gibi).
- Derivation düzeyi: her işlemden sonra üretilen ara veri setlerini de tutar; sketch'ten biraz daha ayrıntılıdır.
- Full düzeyi: değişsin ya da değişmesin bütün hücrelerin her adımdaki hâlini tutar; en ayrıntılı ama maliyeti çok yüksektir.
- Only-columns düzeyi (makalenin önerisi): yalnız değişikliğe uğrayan sütunları tutar; böylece maliyet tasarrufu sağlar.

Karmaşıklık veri setinin büyüklüğüne bağlıdır; en karmaşık olan full düzeyidir, derivation ve only-columns orta düzeydedir. Makalede küçük, orta ve büyük ölçekli 7 farklı veri seti kullanılmış ve yöntemin veri büyüdükçe de başarılı olduğu gözlenmiştir.

### 7.4 Sunanın Denemesi

Sunan iki veri seti kullanmıştır: orta ölçekli ikinci el araç veri seti (12 öznitelik, yaklaşık 42.000 satır) ve küçük ölçekli Titanic veri seti. Jupyter'de bir Python betiği yazılmış, bazıları bilinçli olarak hatalı (LLM bunu yakalayacak mı diye), bazıları faydalı manipülasyonlar uygulanmış, sonra LLM'in hangi işlemleri bulduğuna bakılmıştır. Makalenin arayüz kodu açık olmadığı için aynı işi yapan bir çıktı sunan tarafından Python ile yazılmıştır.

Uygulanan adımlar ve LLM'in raporu (ekrandan, 01:30:00):

- Titanic: bir limandan (S) binen yolcuların eksik yaş değerlerini 0 yapmak (hatalı; etkilenen: Age), cinsiyet sütununu sayısal değerlere eşlemek (etkilenen: Sex), Name, Ticket ve Cabin sütunlarını silmek, eksik değerli satırları silmek, Embarked sütununa One-Hot uygulamak.
- Araç verisi: otomatik vitesli araçların fiyatını 1.5 ile çarpmak (etkilenen: fiyat ve vites sütunları), değeri 0 olan ilgisiz yeni bir kilometre sütunu eklemek, bazı önemli ve önemsiz sütunları silmek, eksik değerli satırları silmek.

LLM her adımı, etkilenen sütunlarla birlikte yazılı olarak raporlamıştır. Sunanın yorumu: yazılımcılar koda bakarak bunları görebilir, ama iş kurallarına daha hâkim olan analistler bu tablolar üzerinden neyin mantıklı, neyin mantıksız olduğunu görüp kodun düzeltilmesine yardım edebilir.

Tasarruf analizinde only-columns düzeyinde etkilenen kayıt sayısı, full düzeyinde bütün hücrelerin tutulmasıyla karşılaştırılmış; veri seti büyüdükçe tasarruf oranının arttığı, makaledeki oranlara benzer sonuçlar çıktığı belirtilmiştir.

## 8. Makine Öğrenmesiyle Enerji Tüketimi Tahmini

### 8.1 Kore Makalesi

Makale, Kore'nin enerji tüketimini makine öğrenmesi yöntemleriyle tahmin eder ve COVID-19 gibi aşırı durumların tahminleri nasıl etkilediğini inceler. Bağımlı değişken toplam enerji arzıdır (TES). Yüksek korelasyonlu açıklayıcı değişkenler imalat sanayi üretim endeksi (GSYİH göstergesi olarak), Dubai ham petrol fiyatları, nüfus, ortalama sıcaklık ve toplam elektrik üretimidir (ekrandan, 01:35:00). Veri Ocak 1996 - Haziran 2021 arasını aylık çözünürlükte kapsar; aylık çözünürlük uzun vadeli ekonomik trendleri yakalamak için uygundur. Modeller rastgele orman, XGBoost ve LSTM'dir.

Veri iki döneme ayrılır:

- Kararlı dönem: 1997-2013 eğitim, 2014-2015 doğrulama, 2016-2017 test. Bu dönem düşük oynaklıklıdır.
- Şok dönemi: 1997-2017 eğitim, 2017-2019 doğrulama, COVID dönemini içeren 2019-2021 test. Bu dönem COVID-19 nedeniyle oynaktır.

Kararlı dönemde LSTM en iyi sonucu vermiştir; şok döneminde ise rastgele orman. Yani LSTM istikrarlı trendlerde, rastgele orman sapma ve oynaklık olan dönemlerde daha başarılıdır. XGBoost iki dönemde de ortalama bir sonuç vermiştir. Şok döneminde ani değişiklikler yüzünden bütün modellerin hatası artmış, bundan en az etkilenen rastgele orman olmuştur.

### 8.2 Sunanın Çalışması: Türkiye Saatlik Tahmini

Sunan, aynı problemi Türkiye için gün içi piyasada saatlik tahmin olarak kurgulamıştır. Saatlik tüketim verisi EPİAŞ'tan alınmıştır (2018'den 2023 sonuna kadar). Modeller LightGBM, çift yönlü LSTM, Prophet ve stacking ensemble'dır. Öznitelikler:

- Hava durumu için 5 büyük şehrin nüfus ağırlıklı sıcaklık verisi.
- Türkiye'de enerji tüketimini etkileyen dolar kuru (USD/TRY).
- Resmî ve dinî tatiller, tatile kalan gün sayısı (bir gün, iki gün öncesi).
- Günlerin birbirine göre döngüsel ilişkisini öğretmek için sinüs-kosinüs dönüşümleri.
- COVID-19 etkisini öğretmek için Oxford COVID-19 sıkılık endeksi.
- Gecikmeli değerler (bir saat, bir gün, bir hafta önceki tüketim), bunların hareketli ortalamaları ve standart sapmaları.

Saatlik veride mevsimsellik daha iyi yakalanır. Korelasyon analizinin bulguları (ekrandan, 01:40:00):

| Değişken | Tüketimle korelasyon |
|---|---|
| Saat | 0.46 |
| Sıcaklık | 0.30 |
| USD/TRY | 0.27 |
| Hafta sonu | -0.27 |
| Gün | -0.21 |
| Tatil | -0.21 |

Saat, tüketimle en yüksek pozitif korelasyona sahiptir; sıcaklık ve kur da pozitif yönlüdür. Hafta sonu ve haftanın günü negatif korelasyonludur; hafta sonları tüketim düşer. Sıcaklığın hem soğukta hem sıcakta tüketimi artırdığı da grafiklerde görülmüştür.

En başarılı iki model LightGBM ve stacking ensemble'dır; gerçek ve tahmin değerlerinin dağılımı birbirine çok yakındır. Ama tüketim miktarı arttıkça hata da artmaktadır: uç enerji düzeylerinde model daha büyük hata yapar. 7 günlük RMSE ortalamasında yaklaşık 2023 Ağustos'unda bir tepe görülmüştür. Doğrulamada en iyi sonuç stacking ensemble'da, testte ise LightGBM ve stacking'de benzer RMSE alınmıştır. Prophet en kötü, BiLSTM ortalama sonuç vermiştir. Stacking ensemble'da üç modelin çıktısı Lasso ile birleştirilmiştir.

Sunan, Kore makalesinden daha düşük hata alınmasını normal buldu: orada aylık veri incelenir, burada ise saatlik veride önceki saatlerin tüketimi ve eklenen birçok öznitelik tahmini kolaylaştırır.

**Soru:** EPİAŞ verisinde hangi tarih aralığını aldın? **Cevap:** 2018'den 2023 sonuna kadar. Hoca bu durumda verinin COVID dönemini içerdiğini, ama makaledeki gibi COVID öncesi ve sonrası diye bölecek kadar geniş bir COVID öncesi dönem olmadığını belirtti.

**Soru:** Günlük sıcaklıkları sen mi birleştirdin, hazır bir veri var mıydı? **Cevap:** Hazır veri yok; tüketim verisi, illere göre ağırlıklı sıcaklıklar ve dolar kuru ayrı ayrı alınıp birleştirildi.

> **Hocanın vurgusu:** Bu tür bir çalışmada iş yalnız modelleri uygulamak değildir; veri hazırlama süreci de büyük zaman alır. Tüketim tahmini üretim planlaması ve fiyatlama için önemli, güncel bir konudur.

## 9. Çalışan Bağlılığı İçin Eyleme Dönük Bilgi Keşfi

> Bu sunum İngilizce yapıldı ve altyazının büyük kısmı bozuk. Bu bölüm slaytlardan ve okunabilen İngilizce cümlelerden kuruldu. <!-- BELİRSİZ: Yöntemin ayrıntıları (maliyet matrisi, kâr formülü, hızlı arama algoritması) altyazıda anlaşılmıyor; yalnız slaytlarda görünen kısımlar alındı. -->

### 9.1 Problem

Sunum, "Actionable knowledge discovery for increasing enterprise profit" makalesinin çalışan kaybı (attrition) problemine uygulanmasıdır. Makalenin örneği şöyledir: bir şirket sahibine "geçen yıl 20 milyon kaybettik, bu yıl %18 daha fazla kaybettik" denirse, sorusu "peki ne yapmalıyım?" olur. Eyleme dönük bilgi keşfi bu soruya cevap arar.

Gerçek hayattan bir örnek slaytta verilmiştir (ekrandan, 01:50:00): X çalışanı 28 yaşında, şirkette 2 yıldır fazla mesai yapıyor, maaşı 1k ve yakında ayrılma olasılığı yüksek. Analiz "fazla mesaiyi azaltmak" bu çalışanı tutar derse, bu eyleme dönük bir bilgidir. Bulunan kural için tarihsel güven %92.2'dir ve geçmişteki 666 benzer çalışana dayanır; önerilen eylem "OverTime değerini No yap"tır ve maliyeti 70 dolardır.

### 9.2 Yöntem

Önerilen akışta veri alınır, örneklenir, temizlenir ve bir karar ağacı kurulur; aynı anda alan bilgisi devreye girer. O alana göre gerekli öznitelikler seçilir ve öznitelikler değişmez (stable) ve değiştirilebilir (flexible) diye ayrılır. Her değiştirilebilir öznitelik için değiştirme maliyeti tanımlanır (örneğin fazla mesaiyi evetten hayıra ya da hayırdan evete çevirmenin maliyeti 70 dolar). Makaledeki kâr formülüne göre her eylemin kazancı ve net kârı hesaplanır.

Makale bu maliyet ve kâr fonksiyonlarını yalnız HR veri seti için tanımladığı için algoritma başka veri setlerinde tekrarlanamamıştır. Kullanılan IBM HR veri seti 1470 satırlıktır; ayrılanların sayısı kalanların yaklaşık beşte biri kadardır. Dengesiz veride normalde dengeleme yapılır, ama makale veriyi olduğu gibi kullanmıştır. Sunan önce makaleyi birebir tekrarlamak için veriyi olduğu gibi kullanmış, ayrıca dengeleyip sonuca bakmıştır.

Ön işlemede ayrıklaştırma (binning) yapılmıştır: eyleme dönük bilgi algoritması maliyet matrisi mantığına uymak için sonsuz sayısal değerler yerine düşük, orta, yüksek gibi durumlar ister (ekrandan, 01:55:00). Aylık gelir ve günlük ücret üç eşit gruba ayrılmış, son terfiden bu yana geçen yıl ise çoğunluğu düşük grupta kalan dengesiz bir dağılım göstermiştir. Karar ağacı C4.5 algoritmasıyla kurulmuştur.

Daha hızlı bir arama için ağacın bütün dalları yerine yalnız önemli dallar, yani istenen sonucu (çalışanın kalmasını) verecek dallar gezilmiştir.

### 9.3 Sonuçlar

Net kâr, ayrılması beklenen bütün çalışanlara algoritmanın önerdiği eylemler uygulanırsa kalacakları varsayımıyla hesaplanır. Makalede şirketin tasarrufu yaklaşık 184.000 dolar, sunanın uygulamasında 176.013'tür; uygulama süresi ise çok daha kısadır (ekrandan, 02:00:00).

Gözlemler:

- Denetlenen kural sayısı belirgin şekilde düşüktür (45'e karşı makalede 164).
- Recall %50'dir: ağaç ayrılanların yarısını bile görmemektedir. Görmediği çalışanlar için eylem önermediği için çalıştırılan eylem sayısı (45) makaledekinden (164) düşüktür. Bu da makalenin veriyi dengeleyip dengelemediği sorusunu doğurur.
- Veri dengelendiğinde kural sayısı 19'a düşmüştür.
- Farkın bir nedeni C4.5 uygulamasındaki farklılık olabilir.
- Makalede aylık gelir değişmez öznitelik sayılmıştır. Sunan, daha pahalı olsa da değiştirilebilir olduğu için gelecekte aylık gelirin değiştirilebilir özniteliklere alınmasını önermiştir.

## 10. Kredi Kartı Dolandırıcılık Tespitinde Random Forest ve SMOTE

### 10.1 Problem

İncelenen 2025 tarihli makale, kredi kartı dolandırıcılığını aşırı dengesiz bir veri setinde Random Forest ve SMOTE ile tespit etmeyi optimize eder (ekrandan, 02:15:00). Kredi kartı dolandırıcılığı yalnız teknik değil, çok yüksek maliyetli bir problemdir; işlem hacmi ve dolandırıcılık yöntemleri çeşitlendikçe daha karmaşık hâle gelir.

Temel zorluk, dolandırıcılık işlemlerinin toplamın çok küçük bir kısmı olmasıdır (sınıf dengesizliği). Bütün işlemlere "normal" diyen bir model bile yüksek doğruluk alır. Oysa yanlış negatif, yani dolandırıcılığı kaçırmak, banka için doğrudan maddi kayıptır. Bu yüzden amaç doğruluğu artırmak değil, dolandırıcılığı gerçekten yakalayan bir model kurmaktır.

### 10.2 Yöntem

Makalenin çözümü üç başlığa odaklanır: veri ön işleme, sınıf dengesizliğiyle başa çıkma ve farklı modellerin karşılaştırılması. Akış: etiketli veri, ön işleme, %80 eğitim / %20 test bölmesi, yalnız eğitim verisine SMOTE, farklı modellerle deneme ve en başarılı model üzerinde çalışmanın tamamlanması.

SMOTE azınlık sınıfını rastgele kopyalamaz; mevcut örneklerin komşuluk ilişkilerini kullanarak öznitelik uzayında yeni sentetik örnekler üretir. Böylece model dolandırıcılık örüntülerini daha iyi öğrenir, aşırı öğrenme riski azalır, recall ve F1 iyileşir. SMOTE bütün veri setine uygulanırsa veri sızıntısı oluşur; bu yüzden makale SMOTE'u yalnız eğitim verisine uygular ve test verisinde orijinal dağılımı korur. Sunan bunu makalenin akademik açıdan en güçlü taraflarından biri olarak gösterdi.

Dört model kullanılır: temel referans olarak lojistik regresyon; gürültüye duyarlı ve aşırı öğrenmeye yatkın tekil karar ağacı; daha karmaşık örüntüleri yakalayan sinir ağı; topluluk yapısı sayesinde ana model olarak öne çıkan rastgele orman. Rastgele orman çok sayıda karar ağacının birleşimi olduğu için dengesiz veride daha kararlı sonuç üretir.

### 10.3 Veri ve Ön İşleme

Veri Kaggle'daki gerçek dünya kredi kartı işlemlerinden oluşur: 31 sütun, yaklaşık 280.000 satır (ekrandan, 02:20:00). Gizlilik nedeniyle özellikler PCA ile anonimleştirilmiştir (V1-V28); ayrıca Time, Amount ve Class sütunları vardır. Class 1 dolandırıcılık, 0 normal işlemdir. Geniş aralıklı işlem tutarı ve zaman değişkenlerinin modele baskın gelmemesi için normalizasyon yapılmıştır.

Makale korelasyon analizini de anar: yüksek korelasyonlu ya da az bilgi taşıyan değişkenlerin özellikle lojistik regresyon ve sinir ağı gibi modellerde genellemeyi bozabileceği gerekçesiyle bazı özniteliklerin çıkarılabileceğini önerir. Ama hangi özniteliklerin elendiği net yazılmamıştır. Performansı artırmak ve aşırı öğrenmeyi azaltmak için Grid Search ve çapraz doğrulama kullanılmış; rastgele ormanda ağaç sayısı, en büyük derinlik ve en az yaprak örnek sayısı optimize edilmiştir.

### 10.4 Sonuçlar

Makalede rastgele orman bütün modeller arasında açıkça en yüksek performansı vermiş, dolandırıcılığı yakalama oranını artırırken yanlış pozitifleri sınırlamıştır. Karar ağacı yüksek doğruluğa ulaşsa da recall ve F1'de rastgele ormanın gerisinde kalmıştır; bu da doğruluğun tek başına yeterli bir ölçüt olmadığını gösterir. Sinir ağı dengeli bir kesinlik-recall sunar, ama hesaplama maliyeti ve karmaşıklığı nedeniyle rastgele orman hem performans hem maliyet açısından daha uygun bulunmuştur.

Sunanın yeniden üretiminde genel eğilim makaleyle uyumludur: rastgele orman yine en başarılıdır, karar ağacı ve lojistik regresyon daha düşük kalır. Değer düzeyinde farklar vardır; makale öznitelik eleme ve hiperparametre ayrıntılarını tanımlamadığı için sunan genel standart değerlerle çalışmıştır. Makalede model ayrıca gerçek zamanlı kullanım için web tabanlı bir uygulamaya entegre edilmiştir. <!-- BELİRSİZ: Web uygulamasının çatısı altyazıda "files tabanlı" diye geçiyor; büyük olasılıkla Flask. --> Gelecek çalışmada derin öğrenme modellerinin eklenmesi önerilmiştir.

**Soru:** Veriyi dengelemek için SMOTE kullanıyorsun. Normal işlemleri alt örneklemeyle biraz azaltıp sonra SMOTE ile diğer sınıfı biraz artırarak bir orta noktada buluşturmayı denedin mi? Normal örneklerin tamamını mı kullanıyorsun? **Cevap:** SMOTE ile tamamen eşitlenmiş, alt örnekleme denenmemiş. Sunan, dolandırıcılık örnekleri çok az olduğu için başarının düşebileceğini düşündüğünü söyledi.

> **Hocanın vurgusu:** Birebir aynı sayıda örnek üretmek çok mantıklı değildir. Normal işlemler alt örneklemeyle azaltılabilir (örneğin yarısı alınır), dolandırıcılık örnekleri de SMOTE ile bunun tamamına değil bir oranına (örneğin %60'ına) çıkarılabilir.

## 11. Amazon Yorumlarında Şüpheli Yorum Tespiti

### 11.1 Makale ve Veri

İncelenen makale bir pazarlama dergisinde yayımlanmıştır ve şüpheli yorumların marka güvenine etkisine odaklanır; bu yüzden teknik tarafı eksiktir. Bir ürünü almadan önce yorumlara bakılır; bazı yorumlar bot yazmış gibi görünür. Veri UCSD'nin Amazon Review (v2) veri setidir (ekrandan, 02:30:00). Her kayıtta puan (overall), oy, doğrulanmış alıcı bilgisi (verified), yorum zamanı, yorumcu kimliği, ASIN, ürün stili, yorum metni ve özet bulunur. Çok sayıda kategoriden üçü seçilmiştir: Musical Instruments, Books ve Grocery and Gourmet Food; yorum sayısı yüksek ve öznellik içerebilecek kategoriler tercih edilmiştir.

Veride "şüpheli" etiketi yoktur. Makale veriden küçük bir kümeyi (yaklaşık %1) elle şüpheli/şüpheli değil diye işaretler, sonra ikili lojistik regresyonla geri kalanını tahmin ettirir. Bu yüzden kesin bir doğruluk hesaplanamaz; sonuç büyük ölçüde yoruma dayalıdır.

### 11.2 Keşifsel Analiz

Makale bir yorumun şüpheli olup olmadığına bakmadan önce duygu analizi yapılmasını önerir. Sunan, sentence-transformers ile her yorumun 0-1 arasında olumlu/olumsuz oranını hesaplamış ve yıllara göre ortalamalara bakmıştır. Musical Instruments'ta (2004-2018) ve Grocery'de ilk yıllardaki yorumlar daha olumlu, sonraki yıllarda daha olumsuzdur. Books'ta ise tersine, zamanla olumlu oran artmış ama hiçbir zaman tam olumluya ulaşmamıştır. Bütün kategorilerde 5 puan en sık verilen puandır.

Books kategorisinde şüpheli bulma oranı daha düşük çıkmıştır; çünkü kitap değerlendirmesi daha özneldir. Bir müzik aletinde malzeme kalitesi gibi somut ölçütlere göre yorum yapılabilir, ama bir kitabı kapağına bakarak değil okuyarak beğenirsiniz. Bu yüzden Books'ta duygu analizi de daha zordur.

### 11.3 Sunanın Yöntemi

Ön işleme ve yöntem adımları:

- Eksik veriler ve aynı kullanıcının tekrarlanan yorumları temizlenmiştir.
- Makaledeki gibi çok kısa yorumlar (üç karakterden az) elenmiştir.
- Books kategorisi çok büyük olduğu için reservoir sampling uygulanmıştır: ilk 10.000 kayıt yerine akış (streaming) sırasında seçim yapıldığı için dengeli bir örneklem alınır. Diğer kategoriler tamamen kullanılmıştır.
- Makale aynı ürün için tekrar tekrar işlem yapmamak üzere ASIN eşleştirmesi yapar; ASIN her ürünün dünya genelinde tek olan kimliğidir. Sunan buna ek olarak benzer ürünleri (örneğin iki farklı ahşap gitar) kosinüs benzerliğiyle aynı grupta toplamıştır.
- Şüpheli yorum tespiti için LLM olarak Facebook'un BART-large modeli sıfır atış (zero-shot) sınıflandırmada kullanılmıştır.
- Ayrıca lojistik regresyon, Multinomial Naive Bayes ve doğrusal SVM'den oluşan eşit ağırlıklı bir oylama topluluğu kurulmuştur: örneğin iki model 1, biri 0 derse sonuç 1 olur.

### 11.4 Sonuçlar

Doğruluklar şöyledir:

| Kategori | Lojistik regresyon (makale yaklaşımı) | Topluluk |
|---|---|---|
| Musical Instruments | 91.09 | 91.05 |
| Grocery and Gourmet Food | 90.77 | 90.66 |
| Books | 87.81 | 87.75 |

Books için topluluk modelinin karışıklık matrisi ve raporu (ekrandan, 02:40:00):

| | Tahmin 0 | Tahmin 1 |
|---|---|---|
| Gerçek 0 | 707 | 1006 |
| Gerçek 1 | 219 | 8068 |

Sınıf 0 için kesinlik 0.76, recall 0.41, F1 0.54 (destek 1713); sınıf 1 için kesinlik 0.89, recall 0.97, F1 0.93 (destek 8287). Doğruluk 0.88, makro ortalama F1 0.73, ağırlıklı ortalama F1 0.86'dır. Matristen doğruluk $(707+8068)/10000=0.8775$ çıkar ve ekrandaki %87.75 ile uyumludur; sınıf 0 recall'u $707/1713\approx 0.41$, sınıf 1 recall'u $8068/8287\approx 0.97$'dir (python ile kontrol edildi).

Topluluk model performansı artırmamıştır; tek bir lojistik regresyon yeterli görünmektedir. Sunan, daha büyük, daha karmaşık ya da daha kirli veri setlerinde topluluğun daha verimli olacağını düşündüğünü belirtti. Etiketlerin çoğu gerçek olmadığı için bu doğruluk oranlarına tam güvenilemez; insan değerlendirmesi gerekir.

Örnek yorumlara bakıldığında, kısa ve genel gündelik kelimeler içeren, olumsuz yorumlar daha çok şüpheli sayılmıştır (örneğin yalnız "dump" yazıp geçen bir yorum hem topluluk hem LLM tarafından şüpheli bulunmuştur). Daha uzun, anlamlı ve terim içeren yorumlar daha çok güvenilir sayılmıştır. Öznel kategorilerde şüpheli kavramına karar vermek zordur.

**Soru:** Şüpheli etiketi veride yoktu, sen ürettin. Peki yorumdaki kelime sayısına, toplam kelime sayısına ya da geçen kelimelerin türüne bakıyor musun? **Cevap:** Topluluk tarafında üç ikili model benzerlik özniteliklerini kullandı. LLM tarafında ise sıfır atış sınıflandırma olduğu için ayrıca öznitelik verilmedi; model kendisi sınıflandırdı. İki yöntemin aynı örneklere (örneğin "dump") aynı kararı verdiği görüldü. Sunan buradan, LLM'in yorumlarda öznitelik çıkarmada da etkili çalışabildiği sonucunu çıkardı.

## 12. Deterministik Öğrenmeyle Dinamik Sistemlerin Kümelenmesi

### 12.1 Problem

Çalışma, üç boyutlu dinamik sistemlerin davranışlarını kümeleme algoritmalarıyla gruplandırır. Farklı dinamik sistemlerden gelen zaman serilerinde her nokta bir dinamik davranışı temsil eder. Literatürdeki kümeleme yöntemleri genelde sinyalin nasıl göründüğüne (grafiğin şekli, noktalar arası mesafe) odaklanır; bu çalışma ise serinin nasıl davrandığına, yani içsel dinamiğine odaklanır.

Parametreler değiştikçe öngörülemez davranan sistemlere dinamik sistemler denir. Başlangıç koşullarına hassas bağımlılık yüzünden aynı dinamiğe sahip iki sistem farklı görünebilir; küçük bir başlangıç farkı çok farklı desenler üretebilir. Amaç aynı dinamik davranışa sahip sistemleri tanımaktır. Sistem şöyle gösterilir:

$$\dot{x}=F(x;p)$$

Burada $x$ durum vektörü, $p$ parametredir. Kümelenen şey zaman serilerinin kendisi değil, onları üreten dinamik sistemlerin davranışıdır.

### 12.2 Deterministik Öğrenme

Deterministik öğrenme teorisi, bilinmeyen doğrusal olmayan sistem dinamiklerini zaman serisi verilerinden yerel olarak doğru şekilde modellemeyi sağlayan bir sistem tanımlama yaklaşımıdır (ekrandan, 02:55:00). Temel fikir üç adımdır:

- Girdi: ham zaman serisi $x[k]$.
- Süreç: radyal tabanlı fonksiyon (RBF) sinir ağları serinin altında yatan $F(x;p)$ dinamiğini öğrenir.
- Çıktı: öğrenilen dinamik bilgi, sistemi temsil eden sabit bir ağırlık vektörü $W$ olarak saklanır.

$$f_i(x;p)=W_i^{T}S(x)+\epsilon_i$$

Burada $f_i(x;p)$ karmaşık sistem dinamiği, $W_i$ öğrenilen sabit ağırlıklar (dinamik imza), $S(x)$ RBF regresör vektörü, $\epsilon_i$ model hatasıdır.

RBF ağında nöron merkezleri veri uzayını kapsayacak şekilde yerleştirilir. Ağırlıklar Lyapunov kararlılığına dayalı bir öğrenme kuralıyla güncellenir; teorinin "deterministik" adı da buradan gelir: ağırlıklar rastgele ya da olasılıksal değil, belirli bir şekilde güncellenir ve sabit bir değere yakınsar. Eğitim sonunda ağırlık sinyalleri düz çizgilere dönüşür; yani dinamik yapı öğrenilmiştir. <!-- BELİRSİZ: Lyapunov tabanlı güncelleme formülü slaytta gösterildi, ama okunan karelerde yok; formül nota alınmadı. -->

### 12.3 Dinamik Mesafe ve Kümeleme

İki zaman serisi arasındaki mesafe şöyle ölçülür: birinci serinin sabit ağırlıkları ($\omega_A$) ile bir dinamik tahminci kurulur, bu tahminciye ikinci serinin verisi girdi olarak verilir. Tahmin ile gerçek arasındaki farktan bir tanıma hatası oluşur; bu hatanın L1 normu iki seri arasındaki dinamik mesafedir. Hata ne kadar küçükse seriler o kadar benzerdir. Bütün çiftler için mesafeler hesaplanıp mesafe matrisi kurulur ve kümeleme bu matrisle yapılır.

Bu mesafe asimetriktir: A'nın modeliyle B'yi tanıma hatası, B'nin modeliyle A'yı tanıma hatasına eşit değildir. K-means küme merkezini ortalamayla hesapladığı için burada kullanılamaz. Bunun yerine her küme merkezinin gerçek bir veri noktası olduğu K-medoids kullanılır; K-medoids asimetrik mesafeleri tolere edebilir.

### 12.4 Deneyler

Makale sentetik veriyle ve iki gerçek veri setiyle çalışmıştır; sunan sentetik deneyi yeniden üretmiştir. Lorenz sisteminin üç farklı parametre takımı ile Chen ve Lü sistemlerinden yapay bir veri seti oluşturulmuştur (ekrandan, 03:00:00):

- Sınıflar (5 adet): Lorenz-A³B³, Lorenz-A²B², Lorenz-AB, Chen-AB, Lü-AB.
- Her seri 2000 zaman adımlı, 3 boyutlu durum vektörlerinden oluşur.
- Sınıf başına 200 örnek, toplam 1000 zaman serisi vardır.

İki senaryo vardır. Birincisi aynı Lorenz sisteminden üretilen üç farklı örüntünün kümelenmesidir. İkincisi en zorlu testtir: Lorenz, Chen ve Lü sistemlerinden gelen, faz uzayında yüzeysel olarak benzer "AB" tipi yörüngelere sahip ama temel dinamikleri farklı üç örüntünün kümelenmesi. İki senaryoda da karışıklık matrisinde her gerçek sınıfın 200 örneğinin tamamı tek bir kümeye düşmüş, kümeleme %100 doğru olmuştur:

| Gerçek sınıf | Küme 1 | Küme 2 | Küme 3 |
|---|---|---|---|
| Lorenz-A³B³ | 0 | 200 | 0 |
| Lorenz-A²B² | 0 | 0 | 200 |
| Lorenz-AB | 200 | 0 | 0 |

| Gerçek sınıf | Küme 1 | Küme 2 | Küme 3 |
|---|---|---|---|
| Lorenz-AB | 200 | 0 | 0 |
| Chen-AB | 0 | 0 | 200 |
| Lü-AB | 0 | 200 | 0 |

Küme numaraları keyfi olduğu için önemli olan, her sınıfın tek bir kümeye toplanmasıdır. Performans ölçütü olarak Rand indeksi (RI, iki kümeleme arasındaki benzerlik) ve normalize karşılıklı bilgi (NMI) kullanılmış, ikisi de 1.0 çıkmıştır. Kümeleme etiketsiz yapılır; etiketler yalnız bu dış ölçütleri hesaplarken kullanılır.

> **Ek bilgi (derste anlatılmadı):** Rand indeksi, örnek çiftlerinden kaçının iki kümelemede de "aynı kümede" ya da "farklı kümede" olarak tutarlı yerleştirildiğinin oranıdır. NMI ise iki etiketleme arasındaki karşılıklı bilginin, iki etiketlemenin entropileriyle normalize edilmiş hâlidir. İkisi de küme numaralarının permütasyonundan etkilenmez; bu yüzden yukarıdaki matrislerde kümelerin farklı numaralanması sonucu değiştirmez.

Makaledeki gerçek veri deneyleri, havacılık ve enerji üretiminde tehlikeli istikrarsızlıkları tespit etmek için eksenel akışlı kompresör verisi ve mekanik arızaları tahmin etmek için bir veri setidir; bu davranışlar da kaotik sistemlerle temsil edilir. Literatürdeki güçlü bir yöntemle karşılaştırılmış ve ona çok yakın doğruluk ve NMI değerleri elde edilmiştir. <!-- BELİRSİZ: Karşılaştırılan yöntemin adı altyazıda "musla" diye geçiyor; doğru adı anlaşılamadı. -->

Makalenin katkıları: deterministik öğrenme ilk kez etiketsiz verilere uygulanmıştır, dinamik farklılıklara dayalı yeni bir benzerlik ölçütü geliştirilmiştir ve asimetrik mesafe matrisleri için K-medoids dinamik sistemlere uygulanmıştır.

## 13. Örnek Sorular

**Soru 1** (derste sözlü, 00:17:46): Bir sınıflandırma raporunda sınıf 0 ve sınıf 1 için ölçütlerin altında makro ortalama ve ağırlıklı ortalama veriliyor. Ağırlıklı ortalamada ne yapılır? Lojistik regresyon tablosunda (sınıf 0: kesinlik 0.60, duyarlılık 0.78, destek 332; sınıf 1: kesinlik 0.57, duyarlılık 0.36, destek 265) ağırlıklı ortalamaları hesaplayın (ekrandan, 00:15:00).

> **Cevap (derste sözlü verildi, sayısal kısım derste verilmedi):** Makro ortalama sınıf değerlerinin düz ortalamasıdır, ağırlıklı ortalama her sınıfın değerini destek oranıyla çarpıp toplar. Ağırlıklı kesinlik $(0.60\cdot 332+0.57\cdot 265)/597\approx 0.587\approx 0.59$, ağırlıklı duyarlılık $(0.78\cdot 332+0.36\cdot 265)/597\approx 0.594\approx 0.59$. Makro duyarlılık $(0.78+0.36)/2=0.57$. Değerler tabloyla uyumludur (python ile kontrol edildi).

**Soru 2** (derste sözlü, 00:30:38): Uyarlanır eşik her kat için ayrı mı seçiliyor? Yalnız çıkan olasılıkları eşikten geçirmek için kullanılıyorsa eğitim neden uzasın?

> **Cevap:** Eşik her katta, doğrulama kümesindeki F1'i en büyük yapacak şekilde taranıyor ve bulunan eşik test kümesinde kullanılıyor. Tarama doğrulama aşamasında da yapıldığı için toplam süre uzuyor.

**Soru 3** (derste sözlü, 00:54:41): Sensör verisini modele verirken hangi bölme tekniği kullanılmalı? Eğitim/test oranı ne seçildi ve neden?

> **Cevap:** Zamansal ilişkiyi korumak için zamana göre bölme (pencereleme) yapıldı. Oran %75 / %25 seçildi; anomaliler çok az olduğu için %80 / %20'de teste yeterli anomali düşmüyordu.

**Soru 4** (derste sözlü, 00:56:01): Anomali sayısı az olan dengesiz bir veride dengeleme için bir yöntem kullanmayı düşündün mü?

> **Cevap:** Sunanın cevabı, anomalilerin az olmasının doğal olduğu ve SMOTE kullanılmadığıydı. Hoca, çok az örnekle model eğitmenin mümkün olmadığını, %50-%50 olmasa da belli bir düzeye dengelemenin denenmesi gerektiğini söyledi.

**Soru 5** (derste sözlü, 02:24:20): Dolandırıcılık verisinde yalnız SMOTE ile birebir eşitlemek yerine ne yapılabilir?

> **Cevap (hocanın önerisi):** Çoğunluk sınıfı alt örneklemeyle azaltılır (örneğin normal işlemlerin %50'si alınır), azınlık sınıfı SMOTE ile bunun bir oranına (örneğin %60'ına) çıkarılır. Böylece iki uç arasında bir denge kurulur ve aşırı sentetik örnek üretilmez.

**Soru 6** (derste sözlü, 02:43:49): Etiketi olmayan bir yorum verisinde "şüpheli" etiketini kendin ürettiysen, yorumdaki kelime sayısı ya da kelime türü gibi özniteliklere bakıyor musun?

> **Cevap:** Klasik ikili modellerde benzerlik öznitelikleri kullanıldı; sıfır atış LLM'e ise öznitelik verilmedi, model metni doğrudan sınıflandırdı. İki yöntemin aynı kısa ve olumsuz yorumları şüpheli bulduğu görüldü.

## Dersin Toparlaması

Bu derste on bir sunum, veri madenciliğinin aynı temel sorularını farklı alanlarda tekrar gösterdi. Dengesiz veride doğruluk yanıltıcıdır; hastalık, dolandırıcılık ve arıza gibi problemlerde recall, F1 ve karışıklık matrisindeki yanlış negatifler izlenmelidir. Sabit bir karar eşiği aşırı dengesiz veride bütün tahminleri tek sınıfa düşürebilir; eşik doğrulama verisinde seçilebilir. SMOTE, ölçekleme ve doldurma gibi işlemler yalnız eğitim verisine, çapraz doğrulamada her katta ayrı uygulanmalıdır. Eksik değerler 0 gibi imkânsız değerlerle gizlenmiş olabilir ve uygun bir yöntemle (örneğin standartlaştırma + KNN Imputer) doldurulmalıdır.

Sunumların çoğunda makale sonuçları tam yeniden üretilemedi; bunun nedeni makalelerin ön işleme, hiperparametre, eşik ve dengeleme ayrıntılarını raporlamamasıydı. Tablosal veride derin modeller (BiLSTM, FT-Transformer) doğru kurulduğunda çalışabiliyor, ama rastgele orman ve gradyan artırma gibi klasik yöntemler hâlâ güçlü ve hızlı. Son sunum ise kümelemeye farklı bir bakış getirdi: serileri görünüşlerine göre değil, öğrenilen dinamiklerine göre gruplamak ve asimetrik mesafe için K-medoids kullanmak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
