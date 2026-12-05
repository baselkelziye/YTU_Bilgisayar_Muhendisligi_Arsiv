# Ders 6 Genişletilmiş Notu: Proje Sunumları: Sınıflandırma, Kümeleme ve Regresyon Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

> **Kayıt hakkında:** Bu bir Zoom kaydıdır. Ders baştan sona öğrenci gruplarının dönem projesi sunumlarıyla geçer; hoca yeni konu anlatmaz, her sunumdan sonra soru sorar ve yorum yapar. Sunumlarda paylaşılan slayt, grafik ve kod ekranları 5 dakikada bir alınan karelerden okundu; sunum yapanların adları nota alınmadı. Altyazı sunum bölümlerinde yer yer bozuktur; emin olunamayan yerler işaretlendi.

## İçindekiler

- 1. Tablo Verisiyle Kalp Hastalığı Tahmini
- 2. Dengesiz Veri Üzerinde Metin Kümeleme (k-means ve BIRCH)
- 3. Yapay Sinir Ağıyla Göğüs Kanseri Tahmini
- 4. Ev Kirası Tahmini: Regresyon Modelleri
- 5. Diyabet Sınıflandırması ve Dengeleme
- 6. Öte Gezegen Tespiti: Aşırı Dengesiz Veri
- 7. Elle Yazılmış Karar Ağacıyla Kalp Hastalığı Tahmini
- 8. Obezite Düzeyi: Sınıflandırma ve Kümeleme
- 9. Geri Dönüşüm Görüntülerinin Sınıflandırılması
- 10. Yoğun Bakım Hastalarında Hayatta Kalma Tahmini
- 11. Market Verisiyle Fiyat Tahmini ve Ürün Önerisi
- 12. Kişisel Göstergelerle Kalp Hastalığı: Dengesizlik ve Model Karşılaştırma Düzeni
- 13. Sentetik Veriyle Stres Düzeyi Sınıflandırması
- 14. Futbolcu Bonservis Aralığı Sınıflandırması
- 15. Ses Öznitelikleriyle Parkinson Sınıflandırması ve Kümelemesi
- Örnek Sorular

## 1. Tablo Verisiyle Kalp Hastalığı Tahmini

İlk sunum, kalp sağlığı için bir yardımcı uygulama geliştirmeyi amaçlayan bir projeydi. Veri seti yaklaşık 70 bin kayıttan oluşuyordu ve %80 eğitim, %20 test olarak ayrıldı. Öznitelikler yaş (35 yaş üstü kişiler), cinsiyet (0 kadın, 1 erkek), boy, kilo, yüksek ve düşük kan basıncı, glikoz ve kolesterol (1 normal, 2 normalin üstü, 3 normalin çok üstü), fiziksel aktivite, sigara ve alkol kullanımıydı. Hedef değişken `cardio` idi: 0 kalp hastalığı yok, 1 var.

Ekranda gösterilen histogramlarda (ekrandan, 00:05:00):

- `active` sütununda 1 değeri yaklaşık 56 bin, 0 değeri yaklaşık 14 bin örnekti.
- `smoke` sütununda sigara içenler yaklaşık 6 bin, içmeyenler yaklaşık 64 bindi.
- `alco` sütununda alkol kullananlar yalnız 4 bin civarındaydı.
- Hedef `cardio` sütunu dengeliydi: iki sınıfta da yaklaşık 35 bin örnek vardı.

Öğrenci, sigara ve alkol kullananlar çok az olduğu için bu sütunların korelasyonlarının beklenenden düşük çıkacağını söyledi. Korelasyon matrisinin hedef satırında yaş ve kan basıncıyla güçlü, kilo ve kolesterolle daha zayıf pozitif ilişki görüldü. Cinsiyet ve boyla neredeyse hiç ilişki yoktu. Fiziksel aktivitenin ters korelasyonu, aktivite yapanlarda hastalığın daha az görüldüğünü gösteriyordu. Sigara ve alkol de ters korelasyonluydu.

Altyazıda "PCI" diye geçen öznitelik çıkarımı büyük olasılıkla PCA'dır. Modeller logistic regression, karar ağacı, random forest ve SVM idi. Precision, recall ve F1 değerlerine göre SVM en başarılı modeldi, logistic regression neredeyse aynı başarıdaydı. SVM'in eğitimi ise diğerlerinden çok daha uzun sürdü. En hızlı modeller logistic regression ve karar ağacıydı; karar ağacının F1 değeri diğerlerinden biraz düşüktü. Grup, modelleri bağladığı ve değerleri girerek hastalık olasılığını gösteren bir PyQt5 masaüstü arayüzü de gösterdi.

**Soru:** Sigaranın kalp hastalığıyla ters orantılı çıkması garip değil mi? Bu, sigara içenlerin daha az hastalandığı anlamına gelir. Veride bir sorun mu var, yoksa gerçekten böyle mi? **Cevap:** Öğrenci veride sigara içenlerin az olduğunu ve bunların daha çok 35 yaşa yakın, yani hastalık oranı düşük kişiler olduğunu gözlemlediğini söyledi. Hoca bunun muhtemel olduğunu, çünkü sonucun anlamlı görünmediğini belirtti.

> **Hocanın vurgusu:** Sağduyuya aykırı bir korelasyon çıktığında sonuç olduğu gibi kabul edilmemeli, veri incelenmelidir.

## 2. Dengesiz Veri Üzerinde Metin Kümeleme (k-means ve BIRCH)

### 2.1 Veri ve ön işleme

İkinci proje, dengesiz veri setlerinde kümelemenin sorunlarını inceliyordu. Slayt başlığı "Clustering on Imbalanced Data Sets" idi (ekrandan, 00:10:00). Bir blog platformunun popüler ve güncel bölümünden dört etiketle toplam 2700 yazı toplandı: 1200 JavaScript, 800 Python, 550 C++ ve 150 GitHub. Dengesizlik JavaScript ile GitHub arasındaki farktan açıkça görülüyordu. Görüntü içermeyen ve kod içermeyen yazılar seçildi. Kod alınsaydı model dillerin etrafındaki terminoloji yerine dillerin sözdizimini öğrenmeye başlayacaktı.

Ön işleme adımları şunlardı:

- tokenization,
- fazladan boşlukların ve noktalama işaretlerinin silinmesi,
- bütün metnin küçük harfe çevrilmesi,
- stop word'lerin çıkarılması,
- lemmatization.

Stemming yerine lemmatization seçildi. Stemming ikili veri, sihirli sayılar ve kısaltmalarla karşılaşınca sondaki harfleri atar ve bilgiyi bozar; grup özellikle kısaltmaları korumak istedi. Ardından TF-IDF puanı en yüksek 300 terimden bir sözlük kuruldu ve tokenlar bu sözlüğe göre sayısal kimliklere çevrildi. Gerekçe, modellerin sayılarla dizgilerden daha hızlı ve daha iyi çalışmasıydı. Sözlükte "javascript", "python", "github", "source", "branch", "django", "react" gibi, insanların bu etiketleri ayırırken kullandığı kelimeler yer aldı.

### 2.2 Modeller

Birinci model k-means idi. k-means kümelerin dışbükey (konveks) ve izotropik olduğunu varsayar; öğrenciye göre bu her zaman doğru değildir, bu veride de doğru değildi. Hiperparametre olarak küme sayısı 3, 4 ve 5 denendi.

İkinci model BIRCH idi (altyazıda "Burge"/"Börç" diye geçiyor). BIRCH özniteliklerden bir ağaç (clustering feature tree) kurar, bu ağaçla kümeleri alt kümelere böler ve en altta küme ataması yapar. İki parametresi vardır:

- **branching factor:** ağacın ne kadar dallanacağını belirler.
- **threshold:** bir alt kümenin yeni bir örneği içine alabilmesi için örneğin ne kadar yakında olması gerektiğini belirler. Küçük eşik yakın çevreden, büyük eşik daha uzaktan örnek alır.

Grup yalnız eşikle oynadı: 0,3, 0,5 ve 0,7.

> **Ek bilgi (derste anlatılmadı):** BIRCH (Balanced Iterative Reducing and Clustering using Hierarchies) her alt kümeyi örnek sayısı, doğrusal toplam ve kareler toplamından oluşan küçük bir özetle (clustering feature) temsil eder. Bu sayede veriyi tek geçişte okuyup büyük veri setlerini az bellekle kümeleyebilir. Ağacın yapraklarındaki alt kümeler en sonda genellikle başka bir kümeleme algoritmasıyla birleştirilir.

### 2.3 Özniteliklerin kümelere dağılımı

Grup veri dağılımının yanında özniteliklerin dağılımına da baktı (ekrandan, 00:15:00: "Distribution of Clusters → Cluster -> Features"). k-means merkezleri kümeden özniteliğe giden bir matris verir. Bu matrisin transpozu alınınca öznitelikten kümeye giden bir eşleme elde edilir. Her öznitelik için en büyük değere bakmak, o özniteliğin en çok hangi kümeyi ifade ettiğini; en küçük değere bakmak en az hangi kümeyi etkilediğini gösterir. İdeal durumda bu dağılımın düzgün (uniform) olması istenir.

Dört kümeli k-means'te 300 terimin 143'ü en küçük kümeyi ifade etmekte zorlandı; bunların çoğunun etkisi sıfırdı. GitHub etiketi kendini ifade edemedi, çünkü ona ait sanılan terimler başka etiketlerde de geçiyordu:

- "source" GitHub'da kaynak kontrolünü çağrıştırır ama C++ yazılarında "source code" ve "source file" olarak geçer. Bu kelime toplam 418 yazıda geçiyordu.
- "branch" GitHub dallarının yanında ağaç modellerindeki "branching factor" için de kullanılır; lemmatization "branching" kelimesini "branch"e çevirir.
- "github" kelimesi 218 yazıda geçiyordu, oysa GitHub etiketli yalnız 147 kayıt vardı.

Üç kümede denge daha da bozuldu; GitHub yazıları özellikle JavaScript kümesine kaydı, çünkü JavaScript verinin neredeyse yarısıydı ve sözlükte çok terimi vardı. Beş kümede ise veri görece iyi yayıldı ve 471 ile 341 örnekli küçük kümeler birbirinden iyi ayrıldı. Grup bunun nedenini veride beşinci bir küme olmasına bağladı: "app" geçen 442 yazı, "app" ve "python" geçen 203 yazı, "python" ve "framework" geçen 120 yazı ve "django" geçen 120 yazı vardı. Bunlar Python ile JavaScript arasında kalan bir "web" kümesi oluşturuyordu.

BIRCH'te eşik 0,3 iken kökten itibaren 50'ye 250 gibi çok dengesiz bir bölünme oluştu ve sonuç başarısızdı. Eşik 0,5 dört kümeli k-means'e çok benzer sonuç verdi. Eşik 0,7 biraz daha başarılıydı ama ağaç çok dallandı ve karmaşıklaştı, bu yüzden tercih edilmedi. Sözlük 150 terime indirildiğinde en küçük kümeyi ifade edemeyen terim sayısı 54, 600 terime çıkarıldığında 221 oldu; oran yine yaklaşık üçte birdi ve GitHub terimleri sözlüğe girmedi.

**Soru:** Bu projenin amacı blog yazılarını kategorilere ayırmak mı? Elimizde zaten kategorili hali var. **Cevap:** Amaç sınıflandırma değil kümelemeydi. Etiketlere göre yapılsaydı bu sınıflandırma olurdu ve doğruluktan söz edilirdi. Burada dengesiz veride kümeleme yapınca ne tür sorunlar çıktığı ve görülmeyen kümelerin nasıl ortaya çıktığı gösterildi.

**Soru (hoca):** Bloglar rastgele mi seçildi? **Cevap:** Etiketler elle seçildi, yazılar web kazıma ile en popüler ve en güncel konulardan alındı. Dengesizlik de buradan geldi.

## 3. Yapay Sinir Ağıyla Göğüs Kanseri Tahmini

Bu projede scikit-learn'de hazır bulunan göğüs kanseri veri seti kullanıldı: 30 öznitelik ve 569 örnek. Öğrenci önce benzer çalışmalara değindi (ekrandan, 00:25:00):

- 2018'de yapılan bir çalışmada logistic regression ile %96 başarı elde edildi.
- 2021'de yapılan bir çalışmada SVM, logistic regression, k-NN, karar ağacı, Naive Bayes ve random forest uygulandı; random forest ve SVM %96,5 başarı sağladı.

Hedef değişken kanserli olup olmama durumuydu (0 ve 1). Öğrenci kanserli olmayanların yaklaşık 220, kanserlilerin yaklaşık 350 örnek olduğunu söyledi.

> **Ders sonrası not:** scikit-learn'deki bu veri setinde büyük olasılıkla 212 kötü huylu (malignant, etiket 0) ve 357 iyi huylu (benign, etiket 1) örnek vardır. Öğrencinin söylediği sayılar sınıflar ters çevrilerek verilmiş olabilir.

Ön işlemede `radius error` ile `perimeter error` birbirine çok benzediği için biri atıldı, gereksiz görülen bazı sütunlar silindi ve korelasyonlar incelendi. Veri rastgele eğitim ve test olarak ayrıldı.

Yapay sinir ağının ayarları:

- Gizli katmanlarda ReLU (öğrenme hızı daha iyi olduğu için).
- Çıkış ikili olduğu için çıkışta sigmoid. Sigmoid aynı zamanda lojistik fonksiyondur ve çıktıyı 0 ile 1 arasına sıkıştırır.
- Adam optimizasyonu (daha hızlı olacağı düşünüldü).
- Kayıp fonksiyonu binary cross-entropy.
- Eğitim verisinin %10'u doğrulama (validation) için ayrıldı.

Kayıp eğrisinde yaklaşık 200. epoch'tan sonra aşırı öğrenme (overfitting) başladı ve test başarısı %91 oldu. Erken durdurma (early stopping) patience değeri 15 ile kullanıldığında eğitim 90. epoch'ta durdu ve başarı %95'e çıktı. Öğrenme oranı (learning rate) büyütüldüğünde adımlar büyüdüğü için skorlarda beklendiği gibi dalgalanma oldu. Yalnız dropout ile aşırı öğrenme azaldı ama başarı %93'te kaldı. Çapraz doğrulama ve GridSearchCV ile bazı katmanlar eklenerek başarı %96'ya çıkarıldı. Karşılaştırmada logistic regression yaklaşık %96,63, random forest yaklaşık %96,22 doğruluk verdi; en iyi model logistic regression oldu. <!-- BELİRSİZ: Son iki değer altyazıda "96-63" ve "96-22" diye geçiyor; slayt karesi bu ana denk gelmedi. -->

**Soru (hoca):** Grid search yalnız sinir ağına mı uygulandı? Logistic regression ve random forest için de hiperparametre ayarı yapıldı mı? **Cevap:** Hayır, onlarda varsayılan değerler kullanıldı. Hoca bunlara rağmen onların daha yüksek çıktığını belirtti.

> **Hocanın vurgusu:** Hiperparametre araması yalnız bir modele yapılırsa karşılaştırma eşit koşullarda olmaz. Burada varsayılan ayarlı basit modellerin ayarlanmış sinir ağını geçmesi dikkat çekicidir.

## 4. Ev Kirası Tahmini: Regresyon Modelleri

Bu grup beş ilçedeki (Bahçelievler, Bakırköy, Beşiktaş, Kadıköy, Şişli) evlerin özelliklerinden kira tahmini yaptı. Veri bir emlak sitesinden toplandı. Önce aykırı değerler temizlendi; aykırı değerlerin nedeni günlük kiralık ve satılık ilanların veriye karışmasıydı. Oda sayısı, bina yaşı ve site içinde olma gibi sütunlar eşleme (map) ile, ısınma türü ise dummy (one-hot) kodlamayla sayısala çevrildi. Bakırköy'de kiralar genellikle 0-20 bin arasındaydı. Korelasyon incelemesinde alan, oda sayısı ve banyo sayısı kira ile pozitif ilişkiliydi; eşya, balkon ve site içinde olma için net bir ilişki görülmedi.

Kira tahmini bir regresyon problemi olduğu için üç regresyon algoritması kullanıldı:

- **Linear regression:** bağımsız değişkenlerden (alan, oda sayısı, banyo sayısı vb.) bağımlı değişkeni (kira) tahmin eder.
- **k-NN regresyonu:** komşu sayısı $k$ olan en yakın örneklerin hedef değerlerinin ortalamasını alır. Denemelerle en iyi değer $k = 10$ bulundu.
- **Random forest regresyonu:** birçok karar ağacını birleştiren bir topluluk (ensemble) yöntemidir. `n_estimators` ağaç sayısını, `max_features` bir düğüm bölünürken bakılacak en fazla öznitelik sayısını belirler. En iyi değerler 100 ve 3 bulundu.

Başarı ölçütleri $R^2$, ortalama kare hata (MSE) ve ortalama mutlak hata (MAE) idi (ekrandan, 00:35:00). Ekrandaki $R^2$ grafiğinden yaklaşık okunan değerler:

| İlçe | Linear Regression | Random Forest | k-NN |
|---|---|---|---|
| Bahçelievler | 0,24 | 0,42 | 0,42 |
| Bakırköy | 0,40 | 0,58 | 0,68 |
| Beşiktaş | 0,56 | 0,45 | 0,40 |
| Kadıköy | 0,52 | ~0 | 0,43 |
| Şişli | 0,62 | 0,20 | 0,32 |

Bu yaklaşık değerlerle ortalama $R^2$ linear regression için 0,47, k-NN için 0,45, random forest için 0,33 çıkar (ara adım eklendi). Bu, grubun "ortalamada linear regression daha başarılı" sonucuyla uyumludur; ama ilçeden ilçeye en iyi model değişiyordu. MAE değerleri yaklaşık 1500 ile 7500 arasındaydı. Grup kullanıcının ev özelliklerini girip üç modelin tahminini ve ortalamasını gördüğü bir mobil uygulama da yaptı. Veri az olduğu için sonuçlar etkilendi: site sürekli isteğe izin vermediği için fazla veri toplanamadı.

**Soru (hoca):** İlçeler arasında neden fark çıktığını düşünüyorsunuz? **Cevap:** Metroya ve ulaşıma yakınlık, denize yakınlık, manzara ve semtin niteliği fiyatı çok değiştirir. Hoca muhtemelen eksik özniteliklerin (deniz görmesi, metro, okula yakınlık) etkili olduğunu söyledi.

**Soru (hoca):** Tahminler ilan sitesindeki fiyatlarla örtüşüyor mu? **Cevap:** Bazen doğru buluyor, genelde 2000 civarında fark oluyor.

## 5. Diyabet Sınıflandırması ve Dengeleme

Bu grup bir sağlık göstergeleri anketinden türetilmiş diyabet veri setini kullandı. 22 sütunda diyabet durumu, tansiyon, kolesterol, vücut kitle indeksi, felç geçmişi, sigara ve alkol kullanımı, meyve-sebze tüketimi, genel sağlık algısı, cinsiyet, yaş aralığı, eğitim düzeyi ve gelir gibi bilgiler vardı. Ekrandaki histogramlarda sütunların açıklamaları da görülüyordu (ekrandan, 00:40:00): örneğin `GenHlth` 1 (mükemmel) ile 5 (kötü) arası bir ölçek, `MentHlth` ve `PhysHlth` son 30 gündeki gün sayısı, `Age` 13 düzeyli bir yaş kategorisi (1 = 18-24, 9 = 60-64, 13 = 80 ve üstü), `Income` 1-8 arası bir gelir ölçeğiydi.

Ön işleme adımları:

- Float değerler tam sayıya çevrildi; model böylece daha hızlı çalıştı.
- Eksik değer kontrol edildi, eksik değer yoktu.
- Tekrarlayan kayıtlar bulundu ve silindi.
- Diyabetli sınıf daha az olduğu için veri oversampling ile dengelendi.
- Veri %80 eğitim, %20 test olarak bölündü.
- StandardScaler ile normalizasyon yapıldı.

Korelasyon tablosunda hedefle en yüksek ilişki yüksek tansiyon ve yüksek kolesteroldeydi; vücut kitle indeksi ve genel sağlık puanı da doğru orantılıydı. Eğitim ve gelir düzeyi daha zayıf ilişkiliydi.

Sekiz algoritma denendi. Grup, hasta birini hasta olarak yakalamanın (true positive) en önemli durum olduğunu, hastayı kaçırmanın daha kötü sonuç doğuracağını vurguladı. Söylenen sonuçlar:

| Algoritma | Doğruluk | Süre (eğitim + test) | Hastaları yakalama oranı |
|---|---|---|---|
| Logistic Regression | %70,2 | 1,138 s | 0,75 |
| Decision Tree | %91,37 | 3,513 s | 0,83 |
| Random Forest | %94,5 | 77,886 s | 0,96 |
| k-NN | %81,62 | 566 s | 0,94 |
| Gaussian Naive Bayes | %70,57 | 0,259 s | — |
| SVM | %73 | 154 s | — |

AdaBoost ve gradient boosting de denendi (yaklaşık 60 s) ama beklenenden düşük sonuç verdi. Ekrandaki karşılaştırma grafiğinde random forest yaklaşık 0,94, karar ağacı yaklaşık 0,91, k-NN yaklaşık 0,81, Gaussian NB yaklaşık 0,70, diğerleri 0,73-0,75 civarındaydı (ekrandan, 00:45:00). <!-- BELİRSİZ: Logistic regression için altyazıda %70,2 geçiyor; grafikte çubuk yaklaşık 0,73 görünüyor. --> Sonuçta en başarılı model random forest, en başarısız ama en hızlı model Naive Bayes oldu. Grup, doğruluğu yeterli görülürse Naive Bayes'in kullanılabileceğini, süre-başarı dengesi istenirse karar ağacının en mantıklı seçim olduğunu söyledi. k-NN'in eğitimi kısa, test aşaması uzun sürdü.

**Soru (hoca):** Yalnız oversampling mi denendi? SMOTE ya da undersampling ile karşılaştırma yapıldı mı? **Cevap:** Undersampling denendiğinde diyabetsiz kişi sayısı diyabetlilere eşitlendi ve veri çok azaldı. SMOTE da denendi ve daha iyi sonuç beklendi, ama oversampling daha iyi sonuç verdiği için o seçildi.

## 6. Öte Gezegen Tespiti: Aşırı Dengesiz Veri

### 6.1 Problem ve yöntem

Bu proje Kepler uzay teleskobunun verileriyle öte gezegen (exoplanet) tespitiydi. Öte gezegenleri bulmak için iki önemli yöntem anlatıldı:

- **Doppler spektroskopisi:** birbirinin çevresinde dönen iki cisim gözlemciye bazen yaklaşır, bazen uzaklaşır. Işıktaki çok küçük dalga boyu değişimlerinden bir Doppler kayması tespit edilir ve gezegenin varlığı anlaşılır.
- **Transit fotometri:** gezegen, Dünya'dan bakınca yıldızın önünden geçtiğinde yıldız ışığının şiddeti biraz düşer; buna transit denir. Transit bitince ışık eski değerine döner. Parlaklıktaki bu düşüşler ölçülerek gezegen ve gezegen yarıçapının yıldız yarıçapına oranı bulunabilir (ekrandan, 00:50:00).

Projede kullanılan veri, Kepler'in bir gözlem kampanyasından gelen ışık ölçümleriydi. Python ile pandas, scikit-learn, NumPy ve Matplotlib kullanıldı. Veride `FLUX.1`, `FLUX.2`, ... biçiminde 3198 sütun ve yaklaşık 5086 yıldız vardı. Bunlardan yalnız 37'si onaylanmış öte gezegen barındırıyordu; yani veri aşırı dengesizdi. Gezegenli yıldızlarda ışık dalgalar halinde artıp azalıyordu, gezegensiz yıldızlarda böyle bir desen yoktu.

### 6.2 Ön işleme ve sonuçlar

Aykırı değerler üçüncü çeyrek ve çeyrekler arası açıklığa (IQR) dayanan bir formülle belirlendi ve ortalama değerle değiştirildi. Sütun sayısını azaltmak projenin en zor kısmıydı. 3000'i aşkın sütun, varyansın %98'ini koruyan az sayıda bileşene indirildi. <!-- BELİRSİZ: Altyazıda bu adım için "SMOT" deniyor ama varyans korunumu PCA'yı gösteriyor; hocanın sorusuna grup PCA kullandığını söyledi. Bileşen sayısı bir yerde 37, bir yerde 33 olarak geçiyor. --> SMOTE ile azınlık sınıfı için sentetik örnekler üretilerek iki sınıf yaklaşık 5000'er örneğe getirildi.

> **Ek bilgi (derste anlatılmadı):** IQR yönteminde genellikle $Q_1 - 1{,}5 \cdot IQR$ değerinin altındaki ve $Q_3 + 1{,}5 \cdot IQR$ değerinin üstündeki gözlemler aykırı sayılır; burada $IQR = Q_3 - Q_1$'dir. Aykırı değerler silinebilir, sınır değere çekilebilir ya da bu projede olduğu gibi ortalamayla değiştirilebilir.

SMOTE sonuçları beklenen iyileşmeyi getirmedi. ROC eğrisi altında kalan alan (AUC) rastgele tahminde 0,5'tir. k-NN'de AUC 0,5'in biraz üstünde, logistic regression'da yaklaşık 0,71 çıktı. Karar ağacı ve SVM'de AUC 0,5 idi, yani hiçbir şey yapmamakla aynıydı. Ekrandaki ROC grafiklerinde Naive Bayes için AUC 0,5, random forest için yaklaşık 0,4166 görülüyordu; doğrulama doğrulukları 0,010 ve 0,019 olarak yazılmıştı (ekrandan, 00:55:00). Random forest'ın AUC'si 0,5'in altına düştü, yani rastgele tahminden de kötüydü. Grup, az sayıda pozitif örnek homojen dağılmadığı için SMOTE'un işe yaramadığını; undersampling'in ise 5000 örneği çok azaltacağı için seçilmediğini söyledi. Gaussian filtre ile dağılımı normale benzetme gibi yöntemlerin denenebileceğini ekledi.

Grubun çıkarımları:

- Dengesizliğin kaynağı gözlem yönteminin kendisidir: transit yöntemiyle çoğunlukla yıldızına çok yakın gezegenler görülebilir. Bu yüzden yalnız 37 onaylanmış örnek vardı.
- Daha güçlü teleskoplar daha çok ve daha kaliteli veri sağlayabilir; en büyük darboğaz budur.
- Derin öğrenme ve daha iyi alan bilgisi (domain) analizi gerekebilir.

Hoca problemi grubun kendisinin de fark ettiğini söyledi: pozitif örnek çok az, dengesizlik çok büyük; sentetik veri üretilse de dengesizlik sorunu sürer. Bu zor bir alandır, makine öğrenmesi için yeterli veri yoktur. Muhtemelen istatistiksel yaklaşımlar öne çıkar, görüntü verileriyle desteklemek ya da yeni teleskoplardan gelen büyük verilerle ilerlemek gerekebilir.

> **Hocanın vurgusu:** Her zaman yüksek başarı elde edilemez; bu da çok normaldir.

**Soru (öğrenci):** Belli zamanlarda alınan ölçümlerin sıralı değerleri varsa bu problem bir zaman serisi sınıflandırması gibi düşünülüp LSTM gibi bir yöntemle çözülebilir miydi? **Cevap:** Grup verinin zaman serisi olmadığını, bir anlık görüntü gibi düşünülmesi gerektiğini, sütunlardaki değerlerin parlaklık olduğunu söyledi; ilk başta kendileri de zaman serisi sandıklarını ekledi.

> **Ders sonrası not:** Kepler ışık akısı verisinde `FLUX.1`, `FLUX.2`, ... sütunları büyük olasılıkla aynı yıldızın parlaklığının art arda zamanlarda ölçülmüş değerleridir (ışık eğrisi). Bu durumda soru haklıdır: veri bir zaman serisidir ve zaman serisi sınıflandırma yöntemleri (örneğin evrişimli ya da LSTM tabanlı ağlar) uygun bir seçenek olabilir.

## 7. Elle Yazılmış Karar Ağacıyla Kalp Hastalığı Tahmini

Bu grup, girilen hasta verilerinden kalp rahatsızlığı olasılığını tahmin eden bir uygulama yazdı. Veri 1988 tarihli bir kalp hastalığı veri setiydi. Orijinal sette 76 nitelik vardı ama yayınlarda genellikle kullanılan 14 nitelikli sürüm (yaş, cinsiyet, göğüs ağrısı türü vb. ve sonuç sütunu) alındı.

Tablodaki değerler karar ağacı kurmaya doğrudan uygun değildi; bazı nitelikler örneğin 100 ile 250 arasında çok sayıda farklı değer alıyordu. Grup bu değerleri 10-12 kategoriye ayırdı. Sonradan bunun ayrıklaştırma (discretization) olduğunu fark ettiklerini söylediler.

Ağaç özyinelemeli (recursive) bir algoritmayla kuruldu:

- Bütün nitelikler gezilip Gini indeksi en düşük olan seçilir ve veri ona göre bölünür.
- Kalan nitelikler arasında yine en düşük Gini indeksli olan bulunur.
- Ağacın uç noktasına ulaşılana kadar bu tekrar edilir.

Tahmin de özyinelemeli yapılır: her adımda tek bir karar verilerek ağaçta ilerlenir. Kesin bir sonuca (yaprağa) ulaşılırsa sonuç ekrana yazılır. Girilen değerler hiçbir dala uymuyorsa o noktadan olası bütün dallara bakılır ve "%60'a %40" gibi bir olasılık döndürülür.

**Soru (hoca):** Testlerde başarı ne çıktı? **Cevap:** Test aşaması henüz bitmediği için başarı ölçümü yapılamamıştı.

## 8. Obezite Düzeyi: Sınıflandırma ve Kümeleme

### 8.1 Veri ve ön işleme

Bu proje obeziteye etki eden faktörleri inceledi. Veri 17 sütun ve 2111 satırdı. Amaç bireyin yaşam tarzının etkisini görmekti. Bu yüzden boy, kilo ve BMI sütunları çıkarıldı. Korelasyon matrisinde kilo ve boy hedefi çok güçlü etkiliyordu. Bunun nedeni BMI'nin zaten bu iki değerden hesaplanmasıdır:

$$\text{BMI} = \frac{\text{kilo (kg)}}{\text{boy (m)}^2}$$

Ön işleme adımları:

- IQR ile aykırı değerler bulundu ve aşırı kilo ve boy değerleri çıkarıldı. <!-- BELİRSİZ: Altyazıda "kilo için 165 ve boy için 195 üzerindekileri" deniyor; birimler ve sınırlar slaytta doğrulanamadı. -->
- Veri setindeki BMI sınıf aralıkları güncel aralıklardan farklıydı ve daha az etiket vardı; BMI yeniden hesaplanıp etiketler güncel aralıklara çekildi.
- Odak dışı sütunlar (yaş, boy, kilo, cinsiyet) çıkarıldı.
- "yes", "no", "sometimes" gibi değerler sayıya çevrildi. İkili değerler aynı sütun içinde 0 ve 1 oldu.
- Ulaşım türü (`MTRANS`) her seçenek ayrı bir sütun olacak biçimde kodlandı (otomobil, bisiklet, motosiklet, toplu taşıma vb.). Grup, bunları tek sütunda sıralı sayılarla kodlamanın yanlış bir öğrenmeye yol açacağını söyledi.

Sonra PCA ve öznitelik önemi (feature importance) uygulandı. PCA'da bileşen sayısını seçmek için bir kod çalıştırıldı; 5 bileşen yaklaşık %80 temsil oranı sağladığı için 5 seçildi. Öznitelik öneminde en ağırlıklı sütunlar `NCP` (ana öğün sayısı), `CH2O` (su tüketimi), `FAF` (fiziksel aktivite sıklığı) ve `TUE` (teknoloji kullanım süresi) çıktı. Bu dört sütunla ayrı bir veri çerçevesi oluşturuldu.

### 8.2 Sonuçlar

Her yöntem üç veri üzerinde denendi: yaşam tarzı verisi, dört önemli sütun ve PCA bileşenleri. Söylenen doğruluklar:

| Yöntem | Yaşam tarzı verisi | Önemli 4 sütun | PCA |
|---|---|---|---|
| Naive Bayes | 0,35 | 0,25 | 0,39 |
| k-NN ($k = 3$) | 0,56 | 0,30 | 0,54 |
| Random Forest | 0,66 | 0,39 | 0,60 |
| SVM | 0,51 | 0,35 | 0,46 |
| Karar ağacı | 0,60 | 0,40 | 0,56 |

Naive Bayes slaytında üç karışıklık matrisi gösterildi (ekrandan, 01:10:00). Sınıflar `Insufficient_Weight`, `Normal_Weight`, `Overweight`, `Obesity_Type_I`, `Obesity_Type_II`, `Obesity_Type_III` idi. Birinci matris:

| Gerçek \ Tahmin | Insuff. | Normal | Overw. | Ob. I | Ob. II | Ob. III |
|---|---|---|---|---|---|---|
| Insufficient_Weight | 50 | 2 | 0 | 18 | 3 | 0 |
| Normal_Weight | 60 | 12 | 0 | 19 | 1 | 7 |
| Overweight | 6 | 1 | 0 | 81 | 10 | 1 |
| Obesity_Type_I | 3 | 1 | 0 | 75 | 21 | 0 |
| Obesity_Type_II | 0 | 0 | 0 | 1 | 87 | 0 |
| Obesity_Type_III | 60 | 5 | 0 | 99 | 10 | 0 |

Doğruluk, köşegendeki doğru tahminlerin toplam örneğe oranıdır:

$$\text{Doğruluk} = \frac{50 + 12 + 0 + 75 + 87 + 0}{633} = \frac{224}{633} \approx 0{,}354$$

Bu, slayttaki "Acc=0.35" değeriyle uyumludur. Aynı yolla ikinci matristen $160/633 \approx 0{,}253$ ("Acc=0.25") ve üçüncü matristen $83/211 \approx 0{,}393$ ("Acc=0.39") bulunur (python ile kontrol edildi). Matristen görüldüğü gibi Naive Bayes `Overweight` sınıfını hiç tahmin etmedi; `Obesity_Type_III` örneklerinin çoğunu `Obesity_Type_I` ya da `Insufficient_Weight` olarak tahmin etti. Üçüncü matrisin toplamının farklı (211) olması, PCA deneyinde başka bir test bölmesi kullanıldığını düşündürüyor.

Kümelemede üç yöntem kullanıldı. Kategorik sütunların kümelemesi grafikte tek noktalar halinde göründü; BMI ve yaş sıralı (ordinal) değerler olduğu için onların grafiği farklıydı. Söylenen doğruluklar: k-means 0,69 ve 0,81; bölücü (divisive) hiyerarşik kümeleme 0,62 ve 0,77; birleştirici (agglomerative) hiyerarşik kümeleme 0,69 ve 0,78. Genel olarak sınıflandırmada ağaç tabanlı yöntemler, kümelemede k-means daha iyi sonuç verdi.

**Soru (hoca):** Sınıflar arasında dağılım nasıldı? Bazı sınıflar daha iyi, bazıları daha kötü tahmin edilmiş. **Cevap:** Histogramda dağılımın genelde düzgün olduğu, yalnız fazla kilolu sınıfta bir farklılık olduğu gösterildi. Hoca obezite tipleri arasındaki benzerliğin de algoritmaları yanıltabileceğini söyledi.

**Soru (hoca):** Toplu taşımanın etkisi oldu mu? **Cevap:** Toplu taşıma, bisiklet ve motosiklete göre biraz daha yüksek etkili görünüyordu.

## 9. Geri Dönüşüm Görüntülerinin Sınıflandırılması

Bu proje geri dönüşüm ürünlerini görüntüden sınıflandırıyordu. En çok bulunan üç sınıf seçildi: plastik, cam ve kağıt (ekrandan, 01:15:00, plastik örnek görüntüleri). Veri dağılımı:

| Sınıf | Toplam | Eğitim | Test |
|---|---|---|---|
| Cam | 501 | 400 | 101 |
| Kağıt | 594 | 490 | 104 |
| Plastik | 482 | 383 | 99 |
| Toplam | 1577 | 1273 | 304 |

Model ResNet50 ile TensorFlow'da eğitildi. ResNet, bazı katmanların üzerinden atlayan atlama bağlantıları (skip connection) kullanır; bu sayede 150'den fazla katmanlı çok derin ağlar eğitilebilir. ResNet50, 50 katmanlı bir evrişimli sinir ağıdır. Aktivasyon olarak ReLU ve çıkışta softmax kullanıldı. Model 20 epoch için başlatıldı ama 5. epoch'tan sonra doğruluk artmayıp düşmeye başladığı için 5. epoch'ta bırakıldı. Eğitim doğruluğu %98,82'ye ulaştı, test doğruluğu %86 oldu. Karşılaştırma için DenseNet121 ile eğitilen model %75 doğruluk verdi. Döndürme ve yeniden boyutlandırma gibi veri artırma işlemleri ResNet'te sonucu %79'a düşürdü; bu işlemler yapılmadan daha yüksek başarı elde edildi. Öğrenci, akıllı kameralarla çöp konteynerlerindeki atık türünü ve miktarını tespit eden benzer bir ticari çalışmadan da söz etti.

**Soru (hoca):** İki yöntem arasında önemli bir fark var; neden kaynaklanmış olabilir? **Cevap:** Öğrenci nedenini araştırmadığını söyledi. Hoca muhtemelen modellerin önceden eğitildiği veri setleriyle ilgili olabileceğini belirtti.

## 10. Yoğun Bakım Hastalarında Hayatta Kalma Tahmini

### 10.1 Veri ve ön işleme

Bu grup hastaların sağlık verilerinden ölüm olup olmayacağını tahmin eden bir model kurdu. Veride yaklaşık 90 bin hasta ve 80'den fazla öznitelik vardı: yaş, vücut kitle indeksi, cinsiyet, siroz ve diyabet tanısı, lösemi gibi hastalıklar ve yoğun bakım için hesaplanan APACHE skorları (altyazıda "apaçe"). Grup APACHE değerlerinin tıbbi anlamını tam bilmediğini ama hedefle korelasyonlarının yüksek çıktığını söyledi. Etiket 1 ise hasta ölüyor, 0 ise ölmüyordu.

Ön işleme adımları:

- Sonuca etki etmeyecek hastane kimliği, hasta kimliği gibi sütunlar çıkarıldı.
- Metin tipindeki sütunlar (hastanın acilden mi ameliyathaneden mi geldiği, cinsiyet vb.) label encoder ile sayıya çevrildi.
- Yaklaşık 30 bin eksik değer vardı. Her sütun için ölen hastaların o sütundaki ortalaması hesaplanıp ölen hastaların boşluklarına, ölmeyenlerin ortalaması da ölmeyenlerin boşluklarına yazıldı.

Ekranda bu doldurma işleminin kodu görülüyordu (ekrandan, 01:20:00). Veri sınıfa göre `df_0` ve `df_1` olarak ayrılıp her sütun kendi sınıf ortalamasıyla dolduruluyor, sonra iki parça birleştiriliyordu:

```python
# (fonksiyonun içinden, ekranda görünen kısım)
df_1[col_name] = df_1[col_name].apply(lambda x: df_bmi_1_avg if pd.isna(x) else x)
df_0[col_name] = df_0[col_name].apply(lambda x: df_bmi_0_avg if pd.isna(x) else x)
# concatenate
frames = [df_0[col_name], df_1[col_name]]
df_col = pd.concat(frames)
return df_col

for col in df.columns:
    df[col] = full_null(col)
df
```

> **Ek bilgi (derste anlatılmadı):** Eksik değeri sınıf etiketine göre doldurmak, test verisinde etiket bilinmediği için gerçek kullanımda uygulanamaz. Bu işlem eğitim-test ayrımından önce bütün veriye yapılırsa etiket bilgisi özniteliklere sızar (data leakage) ve test başarısı büyük olasılıkla olduğundan yüksek görünür. Güvenli yol, doldurma değerlerini yalnız eğitim verisinden ve etikete bakmadan hesaplamaktır.

Öznitelik seçiminde bellek sorunları yaşandı. Grup bütün özniteliklerin hedefle korelasyonunu hesapladı ve belirli bir eşiğin üstündekileri seçti. Eşik değiştirilerek önce 40, sonra 60'a yakın öznitelik, en son bütün öznitelikler denendi. En iyi sonuç bütün özniteliklerle alındı; sağlık verisinde özniteliklerin birbirini etkilediği ve eleme yapmanın riskli olabileceği düşünülerek eleme yapılmadı. Görselleştirmede vücut kitle indeksi, en yüksek kalp atım hızı, solunum hızı, kan basıncı ve glikoz değerlerinin iki sınıftaki dağılımlarının birbirine çok yakın olduğu görüldü. Ekrandaki çizim kodu (ekrandan, 01:25:00):

```python
sample.plot(x='death', y=["bmi", "max_heartrate", "max_resprate", "blood_pressure", "glu"],
            kind="bar")
plt.show()
```

### 10.2 Modeller

İkili sınıflandırma için SVM, logistic regression ve stochastic gradient descent (SGD) denendi; sonuçlar karışıklık matrisleriyle görselleştirildi. En iyisi logistic regression oldu; SVM ve SGD biraz daha düşüktü ama fark büyük değildi.

**Soru (hoca):** Hedef etiket 6 ay içinde ölmek mi, 1 yıl içinde mi? Tanım ne? **Cevap:** Veri setinin açıklamasında belirli bir süre verilmemişti.

**Soru (hoca):** Ölenlerle ölmeyenlerin oranı neydi? **Cevap:** Yaklaşık %10. Hoca veri büyük olduğu için bunun büyük bir sorun yaratmadığını, recall değerlerinin çok düşük çıkmadığını söyledi. Bir sınıfın recall'u biraz düşüktü; dengeleme işlemi yapılırsa sonuç biraz daha iyileşebilir, ama bu sonuçlar da kötü değildir.

## 11. Market Verisiyle Fiyat Tahmini ve Ürün Önerisi

### 11.1 Veri

Kapak slaytında proje başlığı "BLM4800 Veri Madenciliğine Giriş - Market Veriseti ile Fiyat Tahmini ve Ürün Önerisi Sistemi" idi (ekrandan, 01:30:00). Bir market veri tabanından iki tablo alındı:

- **Satışlar tablosu:** 2019 ile 2022 başı arasında 200 binden fazla satış ve 30'dan fazla sütun. Fiyat tahmini için ürün kodu, ürün kimliği, satış miktarı ve birim fiyat; öneri için fiş numarası alındı.
- **Ürünler tablosu:** yaklaşık 3000 ürün ve 65 sütun (ürün adı, alış ve satış fiyatı vb.). Bu tablo 12 sütuna indirildi.

Örnek olarak seçilen bir ürünün (1 kg'lık bir pilav ürünü) birim fiyatının yıl içinde 16 liradan 20 liraya çıktığı pandas ile gösterildi.

### 11.2 Fiyat tahmini

Fiyat tarihe göre tahmin edildi; tek öznitelik tarihti. Linear regression, random forest regresyonu, SVR ve gradient boosting karşılaştırıldı. Son %20 test, geri kalanı eğitim olarak ayrıldı; sonraki denemelerde %25 kullanıldı. Örneğin SVR 8 liralık bir ürünü 7,9 olarak tahmin etti. Tek bir ürün için yalnız 60 civarında satış kaydı olduğundan modeller çok aşırı öğrendi ve skorlar %99'a çıktı.

Colab ekranında (ekrandan, 01:40:00):

```python
# ------------------- GRADIENT BOOSTING REGRESSION RESULTS
regr = GradientBoostingRegressor(n_estimators=1000, random_state=0)
regr.fit(X_train, y_train)
y_pred = regr.predict(X_test)
score = regr.score(X_test, y_test)
print(score)    # 1.0
print(y_pred)   # [17.99999999 16. 16. 16. 16. 17.99999999 16. 16.]

# ------------------- RANDOM FOREST REGRESSION
regr = RandomForestRegressor(n_estimators=500, max_depth=600, random_state=42)
regr.fit(X_train, y_train)
y_pred = regr.predict(X_test)
score = regr.score(X_test, y_test)
print(score)    # 0.9935973333333332
```

Linear regression bu ürün için 16,7 civarında, SVR 16-17 civarında tahminler üretti; 18 lira olması gereken bir ürün için 17,7-17,8 gibi değerler çıktı. Grubun çıkarımı: fiyatlar regresyon modellerine uyan, örneğin zamanla düzenli artan bir eğri izliyorsa doğrusal modellerle tahmin edilebilir. Ama fiyatı başka birçok etken belirler; tek öznitelikle (tarih) yapılan tahmin kolay görünür ama aşırı öğrenmeye açıktır.

### 11.3 Ürün önerisi

Öneri sistemi için içerik tabanlı (content-based) ve benzeri yaklaşımlar araştırıldı ama veri bunlara uygun değildi. Grup kendi yöntemini tasarladı (ekrandan, 01:35:00): veri ön işleme, verilerin ilişkilendirilmesi, sepete ürün eklenmesi, ürünlerin ilişki kontrolü ve öneri oluşturma. Aynı fişte birlikte alınan ürünler gruplandı. Bir ürün kodu girildiğinde onunla birlikte alınan ürünler bulunuyor, bunlardan rastgele 10 tanesi seçilip adlarıyla döndürülüyordu.

**Soru (hoca):** Elinizdeki veri zaman serisine uygun görünüyor. Neden zaman serisi yöntemleri ya da yalnız linear regression denendi? **Cevap:** Diğer sütunların fiyatla ilişkisi görülmediği için yalnız tarih ve fiyat seçildi; başka bir yöntem akla gelmedi.

**Soru (hoca):** Öneri tarafı test edildi mi? Başarı nasıl ölçülüyor? **Cevap:** Ölçüm yapılabilecek bir yapı kurulamadı. Hoca bunun birliktelik analizi olduğunu söyledi. Verinin bir kısmı saklanıp önerilen ürünlerin gerçekten birlikte satılıp satılmadığına bakılabilir ya da başka bir öneri yöntemiyle karşılaştırma yapılabilirdi.

## 12. Kişisel Göstergelerle Kalp Hastalığı: Dengesizlik ve Model Karşılaştırma Düzeni

### 12.1 Veri ve keşifsel analiz

Bu grup ABD'de bir hastalık kontrol kurumunun her yıl yaptığı sağlık anketinden türetilmiş bir veri seti kullandı. Orijinal anket 279 sütundu; kullanılan sürüm önemli öznitelikleri içeren 18 sütunluk hali idi (ekrandan, 01:45:00):

| | | |
|---|---|---|
| Kalp Hastalığı (hedef) | Vücut Kitle Endeksi | Sigara |
| Alkol | Felç Tanısı | Fiziksel Sağlık Durumu |
| Zihinsel Sağlık Durumu | Yürüme Problemi | Cinsiyet |
| Yaş Aralığı | Irk | Diyabet Tanısı |
| Fiziksel Aktivite | Genel Sağlık | Uyku Süresi |
| Böbrek Hastalığı Tanısı | Astım Tanısı | Cilt Kanseri |

Keşifsel analizde erkeklerin yaklaşık %10'unun, kadınların yaklaşık %7'sinin kalp hastası olduğu görüldü. Yaş arttıkça hastalık oranı arttı. Son 30 günde fiziksel sağlık sorunu bildirmeyenlerde hastalık olasılığı düşüktü. Korelasyon haritasında öznitelikler arası korelasyonlar çok yüksek değildi.

### 12.2 İki temel sorun ve çözümleri

**Dengesiz veri:** Kişilerin %91'i sağlıklı, %9'u hastaydı; recall çok düşük çıkıyordu. İki çözüm denendi:

- Veri dengeleme: SMOTE beklenen sonucu vermedi; oversampling ve undersampling birlikte kullanılınca daha iyi sonuç alındı.
- Eşik kaydırma (threshold moving): normalde model 0,5'in üstünde olasılık verirse pozitif kabul edilir. Azınlık sınıfı az olduğu için model düşük olasılıklar üretir; eşik aşağı çekilerek recall artırıldı.

İkisi birlikte kullanılınca sonuçlar daha iyi oldu.

**Uzun hiperparametre araması:** Çok sayıda model ve hiperparametre için iç içe çapraz doğrulama yapılınca tek bir eğitim çok uzun sürüyordu. Çözüm olarak verinin küçük bir kısmıyla en iyi hiperparametreler bulundu, sonra bu parametrelerle bütün veride eğitim yapıldı. <!-- BELİRSİZ: Kullanılan alt kümenin yüzdesi altyazıda anlaşılmıyor. -->

### 12.3 Esnek karşılaştırma düzeni

Grup, 10 tahminleyiciyi 4 veri dönüşümüyle karşılaştırmak için esnek bir akış kurdu (ekrandan, 01:50:00):

| Tahminleyiciler | Veri seti dönüşümleri |
|---|---|
| Logistic Regression, Gaussian Naive Bayes, kNN, Decision Trees, MLP, Bagging, Random Forests, Gradient Boosting, AdaBoost, LightGBM | Varsayılan; Varsayılan + Outlier Silme; Varsayılan + PCA; Varsayılan + PCA + Outlier Silme |

Varsayılan dönüşüm label/ordinal/one-hot kodlama ve ölçeklemeden oluşuyordu. Her model için akış şöyle işledi:

```text
veri
 -> eğitim / test ayrımı
 -> yalnız eğitim verisine örnekleme (over- ve undersampling)
 -> ön işleme (seçilen dönüşüm: aykırı değer silme, PCA vb.)
 -> isteğe bağlı hiperparametre ayarı
      (yapılırsa en iyi parametreler; yapılmazsa önceki ya da varsayılan parametreler)
 -> eğitim ve eşik kaydırma
 -> skor
```

10 tahminleyici ve 4 dönüşümle 40 skor elde edildi. Anomali tespitine benzer bir problem olduğu için doğruluk anlamlı değildi; recall'a bakıldı ve precision'dan da fazla ödün vermemek için ikisi dengelendi. Sonuç tablosu (ekrandan, 01:55:00):

| Model | Başlangıç doğruluğu | Başlangıç F1 | Son F1 | Recall | Precision |
|---|---|---|---|---|---|
| Logistic Regression | 0,92 | 0,17 | 0,40 | 0,55 | 0,31 |
| AdaBoost | 0,89 | 0,20 | 0,40 | 0,49 | 0,34 |
| Gradient Boosting | 0,90 | 0,16 | 0,40 | 0,55 | 0,32 |
| LightGBM | 0,91 | 0,15 | 0,41 | 0,54 | 0,33 |

Son F1 değerleri recall ve precision'dan kontrol edilebilir. F1, ikisinin harmonik ortalamasıdır:

$$F_1 = \frac{2 \cdot P \cdot R}{P + R}$$

Logistic regression için $F_1 = \dfrac{2 \cdot 0{,}31 \cdot 0{,}55}{0{,}31 + 0{,}55} = \dfrac{0{,}341}{0{,}86} \approx 0{,}397$. Aynı hesapla AdaBoost 0,401, gradient boosting 0,405, LightGBM 0,410 bulunur (python ile kontrol edildi); tablodaki 0,40-0,41 değerleriyle uyumludur. Doğruluk 0,90 civarındayken başlangıç F1'in 0,15-0,20 olması, dengesiz veride doğruluğun ne kadar yanıltıcı olduğunu gösterir. Slayttaki görsel de bu fikri işliyordu: "%99 doğruluk" ile sevinen modele "precision ve recall" engel oluyordu.

Gösterilen modeller en başarılı olanlardı ve t-testi ile aralarında anlamlı fark olmadığı görüldü. Grubun önerdiği iyileştirmeler: gerçekten dengeli veri toplamak, radyografik ve klinik verilerle desteklemek, orijinal 279 öznitelik içinden hedefi daha iyi belirleyenleri seçmek, dengesiz veri için model karşılaştırma araçları kullanmak ve eşik kaydırmayı ayrı bir doğrulama kümesi üzerinde yapmak.

**Soru (hoca):** Algoritmalar arasında recall ve precision açısından büyük fark yok. Birini seçseydiniz hangisini seçerdiniz? Eğitim sürelerini karşılaştırdınız mı? **Cevap:** Son F1 en yüksek ve recall-precision dengesi en iyi olduğu için LightGBM seçilirdi. Süreler sistematik ölçülmedi ama bazı modellerin eğitimi çok uzun sürdü; LightGBM hem iyi sonuç verdi hem hızlıydı.

> **Hocanın vurgusu:** Accuracy'ye kanmamak lazım; dengesiz veride yanıltıcı olabilir.

## 13. Sentetik Veriyle Stres Düzeyi Sınıflandırması

Bu öğrenci, uyku sırasında ölçüm yapan bir yastıktan toplandığı söylenen bir veri setiyle stres düzeyini sınıflandırdı. Veri setinin açıklaması ve yorumları incelenince verinin üretilmiş (generated) olduğu, insan deneklerden toplanmadığı ve literatür taramasıyla oluşturulduğu anlaşıldı. 629 örnek ve 5 stres düzeyi vardı; sınıflar eşit dağılmıştı. Öznitelikler horlama oranı, solunum hızı, vücut sıcaklığı, uzuv hareketi, kandaki oksijen, göz hareketleri, uyku süresi ve nabızdı.

Ön işlemede boş değer ve tekrar eden kayıt kontrol edildi (ikisi de yoktu), hedef sütun ayrıldı ve öznitelikler 0-1 aralığına normalize edildi. Veri %80 eğitim, %20 test olarak bölündü. Random forest'ta 1'den 50'ye kadar ağaç sayısı denendi; en yüksek doğruluk 37 ağaçta çıktı. k-NN'de de 1-50 arası komşu sayısı denendi; en iyisi 27 komşuydu ama doğruluğu random forest'tan çok düşüktü. Naive Bayes'in teoremi ve formülü de sunumda açıklandı. Doğruluklar: random forest 0,97, k-NN 0,77, Naive Bayes 0,99. Precision, recall ve F1'de de Naive Bayes açık farkla öndeydi (1, 1, 1). Öğrenci başlangıçta bütün yöntemlerde 1,0 sonuç aldığını, daha gerçekçi sonuç için bazı sütunları rastgeleleştirdiğini söyledi.

Hoca verinin sentetik olduğunun çok açık anlaşıldığını söyledi. Çok yüksek başarı çıkması da bir şeyin doğru olmayabileceğine dair bir işarettir.

**Soru (hoca):** Hangi öznitelik stresle en belirgin ilişkiyi gösteriyordu? **Cevap:** Nabız; yüksek nabız stresi gösteriyordu. Hoca bunların biyolojik ölçümler olduğu için tahminin daha kolay olabileceğini; veri sentetik olsa da öznitelikler arasındaki ilişkilerin (nabız, sıcaklık vb.) anlamsız olmayabileceğini söyledi.

> **Hocanın vurgusu:** Gerçekçi olmayan derecede yüksek başarı, verinin ya da deneyin sorgulanması gerektiğine dair bir uyarıdır.

## 14. Futbolcu Bonservis Aralığı Sınıflandırması

Bu grup bir futbol oyununun 2022 oyuncu veri setiyle oyuncunun bonservis değerini tahmin etti. Kesin bir değer yerine belli bir aralıkta olmanın daha anlamlı olduğunu düşünerek problemi sınıflandırma olarak kurdular. Regresyonun daha mantıklı olabileceğini ama farklı bir çalışma olması için sınıflandırmayı seçtiklerini belirttiler.

Ön işleme adımları:

- 110 öznitelikten en etkili olacağı düşünülen 16'sı seçildi.
- Yaklaşık 20 bin örnek ön işleme sonunda yaklaşık 17 bine indi.
- Kalecilerin bu özniteliklerle ilişkisi çok farklı olduğu için kaleciler çıkarıldı.
- NaN içeren kayıtlar silindi.
- Birden çok mevkisi olan oyuncular için yalnız biri alındı; sağ ve sol kanat, sağ ve sol bek gibi mevkiler birleştirildi.
- Mevki ve kullanılan ayak label encoding ile sayıya çevrildi.
- 1-5 arası değişen zayıf ayak ve yetenek hareketleri puanları 0-1 aralığına çekildi; 0-100 arası değişen diğer 11 bağımsız değişken 100'e bölündü.

Çok yüksek bonservisli oyuncular az olduğu için sınıf sınırları elle denenerek belirlendi; en üst sınıfın alt sınırı 50 milyon euroya indirildi, yine de dengesizlik kaldı. Veri %80-20 bölündü. Orijinal, PCA uygulanmış ve normalize edilmiş üç veri seti çapraz doğrulamayla k-NN, karar ağacı, random forest ve SVM'e verildi; toplam 12 model oluştu.

k-NN sonuçları (ekrandan, 02:05:00):

| Veri seti | Doğruluk |
|---|---|
| Orijinal | %75 |
| PCA | %40 |
| Normalize | %72 |

Random forest'ta en yüksek başarı %94, karar ağacında %92 oldu. PCA uygulanan verilerde başarı belirgin biçimde düştü; grup bunu gereken özniteliklerin bileşenlere alınmamasına bağladı. SVM'de de orijinal veri en iyisiydi. Orijinal ve normalize veride random forest, PCA verisinde k-NN en iyi modeldi. En iyi model orijinal veriyle eğitilen random forest oldu (%94). Colab'de kaydedilen modellerle yeni bir oyuncu için hangi bonservis aralığının tahmin edildiği gösterildi.

**Soru (hoca):** Doğrulukta random forest yüksek çıktı; precision ve recall'a da bakıldı mı, orada da aynı sonuç var mı? **Cevap:** Bakıldı ama sunuma değil rapora eklendi.

## 15. Ses Öznitelikleriyle Parkinson Sınıflandırması ve Kümelemesi

Son grup, hastaların ses kayıtlarından Parkinson hastalığını sınıflandırma ve kümeleme algoritmalarıyla tahmin etti. Veri bir üniversitenin veri deposundan alındı. Her hastadan farklı zamanlarda üçer ses örneği alınmıştı; cinsiyet, perturbasyon ve genlik bozulması ölçüleri gibi 46 öznitelik vardı. Hedef 1 ya da 0 (Parkinson var / yok) idi. <!-- BELİRSİZ: Kayıt ve hasta sayısı altyazıda "240 girdi, 80 hasta" ve "246 hasta" olarak farklı geçiyor. --> Grup benzer çalışmalarda ses yanında kan ve serum örneklerinin de kullanıldığını söyledi. Ön işlemede aykırı değerler tespit edilip temizlendi; veri %75 eğitim, %25 test olarak bölündü. Sınıflar yarı yarıya, yani dengeliydi.

Sonuçlar Jupyter notebook üzerinden gösterildi:

- k-NN: doğruluk yaklaşık 0,8.
- Random forest: yaklaşık 0,8.
- Karar ağacı: sınıflandırıcılar içinde en düşük, yaklaşık 0,73.
- Naive Bayes: yaklaşık 0,8.
- k-means: 0,725.
- Hiyerarşik kümeleme: 0,18 gibi çok düşük bir skor. <!-- BELİRSİZ: Altyazıda doğruluklar "1.8", "1.73" diye geçiyor, büyük olasılıkla 0,8 ve 0,73; hiyerarşik kümelemenin skor türü ("grant skoru") anlaşılmıyor. -->

Grup sınıflandırmada en iyi sonucu random forest'ın verdiğini, kümeleme algoritmalarının yeterli başarı sağlayamadığını söyledi.

**Soru (hoca):** Parkinson olan ve olmayanların oranı neydi? **Cevap:** Yarı yarıya, eşitti.

**Soru (hoca):** Öznitelikler ses sinyallerinden türetilmiş değerler değil mi? Bir doktor sesi kulakla dinleyerek Parkinson'u anlayabilir mi, yoksa bu öznitelikler daha derin bir analizle mi çıkıyor? **Cevap:** Öğrenci ayırt edilemeyen vakaların çok olduğunu, bu yüzden bu değerlerin doktorlar için önemli olduğunu okuduğunu söyledi. Hoca da bunun kolay olmadığını, çok sayıda öznitelik olduğu için hepsini kulakla algılamanın zor olacağını, ama pratikle bazı şeylerin yakalanabileceğini ekledi.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi. Aşağıdaki sorular hocanın sunumlardan sonra sözlü sorduğu sorulardır (cevaplar sunum yapan gruplardan ve hocadan); cevaplar derste verilen cevaplar ve hocanın yorumlarıdır.

**Soru 1** (derste sözlü, 00:08:37): Bir veri setinde sigara içmek kalp hastalığıyla ters korelasyonlu çıktı. Bu sonuca nasıl yaklaşmalısınız?

> **Derste verilen cevap:** Sonuç sağduyuya aykırıdır, olduğu gibi kabul edilmemelidir. Veride sigara içenler çok azdı ve daha çok genç yaş grubundaydı; yani yaş gibi bir etken korelasyonu karıştırıyor olabilir. Veri incelenmelidir.

**Soru 2** (derste sözlü, 00:21:41): Etiketleri zaten bilinen blog yazılarını gruplamanın amacı nedir? Bu sınıflandırma mı, kümeleme mi?

> **Derste verilen cevap:** Etiketlere göre model kurulsaydı bu sınıflandırma olurdu ve doğrulukla ölçülürdü. Burada etiketler kullanılmadan kümeleme yapıldı ve dengesiz veride kümelerin nasıl dağıldığı, görülmeyen yeni kümelerin nasıl ortaya çıktığı incelendi.

**Soru 3** (derste sözlü, 00:30:08): Grid search yalnız sinir ağına uygulanıp logistic regression ve random forest varsayılan parametrelerle bırakıldıysa karşılaştırma hakkında ne söylenebilir?

> **Derste verilen cevap:** Diğer modellerde hiperparametre ayarı yapılmadı; buna rağmen onlar daha yüksek çıktı. Adil bir karşılaştırma için bütün modellere benzer ayar yapılmalıdır.

**Soru 4** (derste sözlü, 00:45:42): Dengesiz bir sınıflandırma verisinde yalnız oversampling mi denenmeli? Başka hangi yöntemler karşılaştırılmalı?

> **Derste verilen cevap:** SMOTE ve undersampling de denenmeli ve performans farkı raporlanmalıdır. Grup undersampling'de verinin çok azaldığını, SMOTE'un da oversampling'den daha iyi sonuç vermediğini söyledi.

**Soru 5** (derste sözlü, 00:56:14): Öte gezegen verisinde öznitelik seçimi için ne kullanıldı, kaç bileşene inildi? Bu problemde makine öğrenmesinin zorluğu nedir?

> **Derste verilen cevap:** PCA kullanıldı ve yaklaşık 33 bileşene inildi. Pozitif örnek çok az ve dengesizlik çok büyük; sentetik veri üretmek bunu çözmez. İstatistiksel yaklaşımlar, ek görüntü verisi ya da yeni teleskoplardan gelecek büyük veri gerekebilir.

**Soru 6** (derste sözlü, 01:27:28): Ölüm tahmini yapan bir modelde hedef etiket nasıl tanımlanmalıdır? Ölenlerle ölmeyenlerin oranı neden önemlidir?

> **Derste verilen cevap:** Hedefin hangi süreyi kapsadığı (6 ay, 1 yıl vb.) açıkça tanımlanmalıdır; bu veri setinde süre belirtilmemişti. Sınıf oranı yaklaşık %10 idi. Veri büyük olduğu ve recall çok düşmediği için dengesizlik büyük sorun yaratmadı, ama dengeleme sonucu biraz daha iyileştirebilir.

**Soru 7** (derste sözlü, 01:40:01): Tarihe göre değişen ürün fiyatlarını tahmin ederken hangi tür yöntemler daha uygundur? Birlikte satın alınan ürünlerden yapılan bir öneri sisteminin başarısı nasıl ölçülebilir?

> **Derste verilen cevap:** Veri zaman serisine uygundur, zaman serisi yöntemleri denenebilir. Öneri sisteminde verinin bir kısmı saklanıp önerilen ürünlerin gerçekten birlikte satılıp satılmadığına bakılabilir ya da başka bir öneri yöntemiyle karşılaştırma yapılabilir.

**Soru 8** (derste sözlü, 01:53:52): Recall ve precision'ları birbirine yakın dört model arasından hangisini seçerdiniz? Seçimde başka hangi ölçüt kullanılabilir?

> **Derste verilen cevap:** Son F1 değeri en yüksek ve recall-precision dengesi en iyi olan model (LightGBM) seçilir. Eğitim süresi de bir ölçüttür; LightGBM hem iyi sonuç verdi hem hızlıydı. Dengesiz veride doğruluğa bakarak seçim yapılmamalıdır.

**Soru 9** (derste sözlü, 01:59:29): Bir sınıflandırma probleminde bütün yöntemler neredeyse %100 başarı veriyorsa bu neyi gösterebilir?

> **Derste verilen cevap:** Çok yüksek başarı bir uyarı işaretidir: veri sentetik olabilir ya da deneyde bir hata bulunabilir. Bu derste verinin sentetik olduğu sınıflar arasındaki çok belirgin farktan anlaşıldı.

## Dersin Toparlaması

Bu derste dönem boyunca görülen yöntemler öğrenci projelerinde uygulamalı olarak görüldü. Sağlık, metin, görüntü, astronomi, emlak, perakende ve spor verilerinde aynı temel adımlar tekrarlandı: veriyi tanımak, eksik ve aykırı değerleri ele almak, kategorik değişkenleri kodlamak, gerekirse boyut indirgemek, birden çok modeli karşılaştırmak ve sonuçları uygun ölçütle değerlendirmek. Ortak dersler de netleşti. Random forest tablo verilerinde çoğu zaman en güçlü temel modeldi. PCA her zaman yararlı değildi. Hedefle formül ilişkisi olan sütunlar sonucu yapay olarak şişirebilir.

Hocanın soruları dengesiz veride değerlendirmeye odaklandı. Sınıf dağılımı her zaman raporlanmalı ve doğruluk yerine recall, precision, F1 ve AUC'ye bakılmalıdır. Dengeleme yöntemleri birbiriyle karşılaştırılmalı ve hiperparametre araması bütün modellere eşit uygulanmalıdır. Hem sağduyuya aykırı korelasyonlar hem de gerçekçi olmayan derecede yüksek başarılar verinin yeniden incelenmesi için bir işarettir. Bazı problemlerde (öte gezegen gibi) yüksek başarı elde edilememesi de olağandır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
