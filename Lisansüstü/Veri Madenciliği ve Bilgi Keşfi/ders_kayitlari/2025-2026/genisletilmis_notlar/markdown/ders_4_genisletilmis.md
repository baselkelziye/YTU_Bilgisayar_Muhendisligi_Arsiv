# Ders 4 Genişletilmiş Notu: Öğrenci Makale Sunumları: Veri Sızıntısı, Dengesiz Veri ve Topluluk Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Bankacılıkta Müşteri Kaybı (Churn) Tahmini
- 3. Eğitimde Öğrenci Başarısı ve Ders Bırakma Tahmini
- 4. Kişi Yeniden Tanıma ve PCA ile Öznitelik Sıkıştırma
- 5. Kredi Kartı Dolandırıcılık Tespitinde Hibrit Örnekleme
- 6. Araçlarda Veri Eskizleri ve Anomali Tespiti
- 7. Bilgi Güdümlü Makine Öğrenmesiyle Kestirimci Sağlık Yönetimi
- 8. MedMNIST ile Meme Ultrason Görüntülerinin Sınıflandırılması
- 9. Akıllı Evlerde Pekiştirmeli Öğrenmeyle Saldırı Tespiti
- 10. Android İzinleriyle Kötü Amaçlı Yazılım Tespiti
- 11. Öznitelik Seçimi ve Topluluk Sınıflandırıcılarıyla Diyabet Tahmini
- 12. Hocanın Kapanış Değerlendirmesi: Veri Sızıntısı
- 13. Örnek Sorular

## 1. Dersin Biçimi

Bu ders, öğrencilerin seçtikleri bir makaleyi sunduğu bir oturumdu. Hoca her sunumdan şu yapıyı bekledi: önce makalenin neden seçildiği, sonra makalede yapılan çalışma bir başlık altında, ardından sunanın kendi yaptığı (yeniden üretme, eleştiri, genişletme) ikinci bir başlık altında. Toplam on sunum dinlendi. Her sunumdan sonra hoca soru sordu ve sınıfı da soru sormaya teşvik etti.

Sunumlar farklı alanlardan gelse de ortak bir tema vardı: dengesiz veri setleri, yeniden örnekleme yöntemleri, aykırı değer temizleme, topluluk (ensemble) modelleri ve bunların yanlış sırayla uygulanmasından doğan veri sızıntısı (data leakage). Bu not her sunumu bu adımlar üzerinden aktarır. Sunanların adları ve kişisel bilgileri nota alınmamıştır.

## 2. Bankacılıkta Müşteri Kaybı (Churn) Tahmini

### 2.1 Problem ve Veri

Churn analizi, bir bankanın müşterilerinden hangilerinin bankayı terk edeceğini tahmin etmeye çalışır. Müşterinin ne zaman ayrılacağı bilinmediği için her müşteri için bir terk etme olasılığı hesaplanır ve riskli müşterilere özel kampanyalar sunulur. Bankalar için müşteri kaybetmek maliyetli olduğu için bu analiz önemlidir.

Sunumda incelenen makale, tek bir model ya da birkaç modelin karşılaştırılması yerine bir topluluk (ensemble) mimarisi önerdiği için seçilmişti. Veri, Kaggle'da bulunan açık kaynaklı bir banka müşteri veri setidir. Sütunlar arasında soyadı, kredi skoru, ülke, cinsiyet, yaş, bakiye, ürün sayısı, kredi kartı sahipliği, aktif üyelik ve tahmini maaş vardır (ekrandan, 00:10:00). Hedef değişken "Exited" ikili bir sınıftır: müşteri ayrıldı mı, ayrılmadı mı.

Keşifsel analizde sayısal özniteliklerin çoğu normale yakın dağılım gösterir. Yaşta 30-40 aralığında bir yığılma vardır. Bakiyede normal bir dağılımın yanında 0'da çok büyük bir yığılma görülür. Ürün sayısında müşterilerin çoğu 1 ya da 2 ürüne sahiptir. Kategorik tarafta müşterilerin çoğu Fransa'dandır, erkek oranı biraz fazladır, çoğu müşterinin kredi kartı vardır, aktif üyelik ise 0 ve 1 arasında dengelidir. Hedef değişkende ayrılan müşteri sayısı azdır; gerçek hayatta da müşterilerin çoğu kalır, bu yüzden veri seti dengesizdir.

### 2.2 Makalenin Yöntemi

Makalede önce SMOTE ile azınlık sınıfı için sentetik örnek üretilmiş ve ayrılan müşteri sayısı yaklaşık 8000'e, yani ayrılmayan müşteri sayısına yakın bir düzeye çıkarılmıştır. SMOTE, veri setindeki örneklerin istatistiğine uygun yeni sentetik örnekler üreterek dengesizliği gideren bir yöntemdir. Ardından IQR (çeyrekler açıklığı) yöntemiyle yaş, kredi skoru ve ürün sayısı sütunlarında aykırı değerler tespit edilip atılmıştır.

Modelleme mimarisi (ekrandan, 00:10:00) şu akışı izler:

```text
Input Data -> Bank Customer Detail
  -> Tek boyutlu / iki boyutlu / çok boyutlu analiz
  -> IQR ile aykırı değer bulma
  -> Decision Tree | Random Forest | Support Vector | KNN | XGBoost
  -> Voting Classifier -> output
```

Voting Classifier beş modelin tahminini alır ve oylama yapar: örneğin iki model 1, üç model 0 derse çıktı 0 olur. Tek tek bakıldığında KNN ve SVM zayıf, karar ağacı orta, Random Forest ve XGBoost daha iyi performans göstermiş; beş model birleşince doğruluk %90 civarına çıkmıştır.

### 2.3 Çalışmadaki Hatalar

Sunan, makalede (ve makalenin kıyasladığı başka çalışmalarda da) şu hataları tespit etti:

- **Gereksiz sütun kullanımı:** Satır numarası ve müşteri kimliği bilgi taşımayan sütunlardır ama modele öznitelik olarak verilmiştir. Model bunlarla tesadüfen iyi bir sonuç verse bile gerçek veride başarısız olur.
- **Normalizasyon yapılmaması:** Yaş yaklaşık 0-100, kredi skoru çok daha geniş bir aralıkta, maaş ise çok daha büyük bir aralıkta değişir. Ağaç tabanlı olmayan modellerde bu fark katsayıların yanlış hesaplanmasına yol açar. Sunan kendi çalışmasında MinMax ölçekleme kullandı; bu, varsayılan olarak her özniteliği $[0, 1]$ aralığına sıkıştırır.
- **SMOTE ile veri sızıntısı:** Çalışmada %80 eğitim, %20 test olacak şekilde holdout bölmesi vardır, ama SMOTE bölmeden önce bütün veriye uygulanmıştır. SMOTE yalnız eğitim verisinin istatistiğinden öğrenmeli ve test verisini hiç görmemelidir. Sentetik veri test örneklerinden de üretildiği için model test verisini önceden "bilmiş" olur ve skorlar %90'lar civarında çıkar.
- **SMOTE'tan sonra IQR:** IQR istatistiğe bakarak aykırı değer belirler. Veri büyük ölçüde sentetik örneklerle doldurulduktan sonra bu istatistik bozulur ve aykırı değer tespiti sağlıklı olmaz.
- **Zayıf modelleme ve açıklanabilirlik eksikliği:** Beş modelin bir kısmı zayıftır ve makalede yalnız doğruluk, kesinlik gibi ölçütler verilmiş, model açıklanabilirliğine dair bir analiz yapılmamıştır.

### 2.4 Düzeltilmiş Çalışma

Sunan farklı modelleri deneyip en iyi sonucu CatBoost, LightGBM ve GradientBoosting'de buldu. Makalede ileri seviye modellerden açıklanabilirlik gerekçesiyle kaçınıldığı söylense de makale zaten XGBoost (bir boosting yöntemi) kullandığı için sunan da boosting modellerini kullanmanın uygun olduğunu düşündü. Kurduğu boru hattı (ekrandan, 00:15:00) şöyledir:

```text
Pipeline
  preprocessor: ColumnTransformer
    encoder:       OneHotEncoder
    minmax_scaler: MinMaxScaler
    remainder:     passthrough
  classifier: VotingClassifier
    CatBoostClassifier | LGBMClassifier | GradientBoostingClassifier
```

Voting Classifier iki biçimde çalışabilir. **Hard voting** modellerin verdiği etiketlerin çoğunluğuna bakar. **Soft voting** her modelin sınıf olasılığını (o tahmine ne kadar güvendiğini) alır, bu olasılıkların ortalamasına göre karar verir. Sunan, pratikte daha çok soft voting kullanıldığını söyledi.

Holdout yerine 10 katlı tabakalı (stratified) çapraz doğrulama kullanıldı. SMOTE da denendi ama iyi bir etki göstermediği için çıkarıldı. IQR'ın yaş sütununa uygulanmasının yaşlıların çoğunu veriden attığı, kredi skoru ve ürün sayısında da anomali olmayan değerlerin atıldığı görüldü. Doğru kurulumda kesinlik yaklaşık %77 çıktı; makalede %86 raporlanmıştı. Sunanın vurgusu şuydu: bu hatalara dikkat edilmezse gerçek hayatta çok farklı ve hayal kırıklığı yaratan bir performansla karşılaşılır. Churn probleminde pozitif sınıfı (ayrılacak müşteriyi) doğru yakalamak önemli olduğu için sunan doğruluk yerine kesinliğe odaklandı.

### 2.5 Model Açıklanabilirliği: SHAP ve LIME

**SHAP**, modelin bütün veri üzerinde hangi özniteliğe ne kadar ağırlık verdiğini ve öznitelik değeri değiştikçe tahmine etkisinin nasıl değiştiğini gösterir. Örneğin aktif üyelik özniteliğinde yüksek değer (1, kırmızı noktalar) negatif SHAP değeri tarafındadır; yani aktif üye olan müşterinin churn olma olasılığı daha düşüktür. Cinsiyet için de benzer bir yorum yapıldı. En önemli öznitelikler sırasıyla ürün sayısı, yaş ve aktif üyelik çıktı.

**LIME** ise tek bir örnek (tek bir satır) için modelin kararını açıklar. İstisnai tahminleri incelemek için faydalıdır. Sunumda rastgele seçilen bir müşteri için gerçek etiket 0, tahmin 0 ve olasılık %98 idi. LIME, ölçeklenmiş değerler üzerinden cinsiyetin, yaşın gençliğinin ve ürün sayısının modeli churn olmama yönünde etkilediğini gösterdi; bu, SHAP'ta görülen genel tabloyla tutarlıdır.

### 2.6 Soru-Cevap

**Soru (hoca):** Voting'de neden beş modelin hepsi katılıyor? En başarılı üçünü kullanmak bir çözüm olamaz mı?
**Cevap:** Sunan, beş ve dört modelli denemelerde başarının düştüğünü, model sayısını azaltarak en iyi noktayı üç modelde bulduğunu söyledi. Makaledeki beş modelin üçü geleneksel, ikisi ağaç tabanlıydı; kendi mimarisinde bunları değiştirip boosting modelleri ekledi ve kesinlikte en iyi sonucu üç modelli voting verdi.

**Soru (hoca):** Bakiyesi sıfır olan çok müşteri var. Bakiyenin sıfır olması hesabın açık olduğu ama kişinin bankayla iş yapmadığı anlamına gelmez mi, bu bir churn göstergesi mi?
**Cevap:** Sunan, gerçek hayatta churn olacak müşterilerin genelde hesabı boşaltma eğiliminde olduğunu, özellikle zaman serisi verilerinde son aylarda bakiyenin sıfıra indiğini söyledi. Ancak bu veri setinde bakiyesi sıfır olanlar arasında hem churn olan hem olmayan müşteri vardı, belirgin bir sınıf baskınlığı yoktu. Ayrıca sıfır bakiye, müşterinin başka yatırım araçları ya da yalnız kredi kartı kullanması gibi durumlardan da kaynaklanabilir; karar için diğer değişkenlere (kredi kartı kullanımı, vadeli mevduat, yatırım araçları) de bakmak gerekir.

## 3. Eğitimde Öğrenci Başarısı ve Ders Bırakma Tahmini

### 3.1 Makalenin Sorusu ve Yöntemi

Eğitim alanındaki çalışmalar genelde öğrencinin dersi bırakıp bırakmayacağını ve düşük not almasının nedenlerini inceler. Bu makale bunlara ek olarak ana kampüs ile taşra kampüsü farkını ve öğretim üyelerinin kadro durumunun (kadrolu ya da sözleşmeli) öğrenci başarısına etkisini de inceler. Dört soru için dört ayrı model kurulur ve her biri ayrı değerlendirilir; sonuçlar sonunda birleştirilmez. Makalede yaklaşık 3130 öğrencinin verisi kullanılmıştır.

Makale üç tür sınıflandırıcı kullanır: Bayes tabanlı, fonksiyon tabanlı ve çoklu model (topluluk) sınıflandırıcıları. Çoklu modeller şöyledir (ekrandan, 00:25:00):

| Yöntem | Kullanılan modeller |
|---|---|
| Bagging | Random Forest |
| Boosting | AdaBoost, J48 temel sınıflandırıcı |
| Stacking | Naive Bayes, J48, Multilayer Perceptron, lojistik meta öğrenici |
| Voting | Naive Bayes, J48, Multilayer Perceptron, çoğunluk oylaması |

Makalenin sonucuna göre topluluk sınıflandırıcıları daha başarılıdır, ama aralarındaki farklar çok küçüktür (örneğin bir ağaç tabanlı yöntemde 92.3, bir topluluk yönteminde 92.98 doğruluk). Naive Bayes en düşük doğruluğu vermiş ama en kısa sürede çalışmıştır. Makale buradan şu sonucu çıkarır: hızlı tahmin gerekiyorsa daha basit modeller, zaman ve kaynak varsa daha uzun eğitilen ve daha iyi sonuç veren modeller tercih edilebilir.

### 3.2 Yeniden Üretim

Makalenin veri seti kapalı olduğu için sunan iki açık veri seti kullandı. Birincisi öğrencinin dersi bırakma ve akademik başarı durumunu içeren, 4424 örnekli ve 35 öznitelikli bir veri setidir. İkincisi kampüs farkını içeren, daha küçük (yaklaşık 2000 örnekli) ve 11 öznitelikli bir veri setidir. Öğretim kadrosuyla ilgili açık bir veri seti bulunamadı. Makaledeki modellere klasik yöntemlerden Random Forest, topluluk yöntemlerinden AutoGluon eklendi.

Ders bırakma probleminde 35 öznitelikten ilişkili olan 11'i seçildi ve 9 yaklaşım denendi (ekrandan, 00:30:00). En iyi sonuçlar Boosting ve AutoGluon'dan geldi. Ekrandaki tablonun ilk sütununda (başlığı karede görünmüyor, büyük olasılıkla doğruluk) değerler şöyledir:

| Model | 1. sütun | 2. sütun | 3. sütun | 4. sütun |
|---|---|---|---|---|
| Naive Bayes | 0.5740 | 0.5677 | 0.5740 | 0.5707 |
| MLP | 0.6237 | 0.5851 | 0.6237 | 0.5807 |
| Random Forest | 0.6169 | 0.5819 | 0.6169 | 0.5891 |
| Decision Tree | 0.6000 | 0.5615 | 0.6000 | 0.5671 |
| Bagging | 0.6147 | 0.5785 | 0.6147 | 0.5848 |
| Boosting | 0.6316 | 0.6269 | 0.6316 | 0.5829 |
| Stacking | 0.6249 | 0.5904 | 0.6249 | 0.5836 |
| Voting | 0.6136 | 0.5594 | 0.6136 | 0.5745 |
| AutoGluon | 0.6226 | 0.5986 | 0.6226 | 0.6039 |

<!-- BELİRSİZ: tablonun sütun başlıkları karede kapalı; ilk ve üçüncü sütunun aynı olması bunların doğruluk ve ağırlıklı recall olabileceğini düşündürüyor. -->

Ekrandaki açıklamaya göre Boosting (özellikle AdaBoost) hatalı sınıflandırılan örneklere odaklanarak çalıştığı için zor örneklerde daha iyi sonuç verir; AutoGluon ise akıllı model seçimi, hiperparametre optimizasyonu ve topluluk yaklaşımı sayesinde iyi sonuç vermiştir. Veri seti biraz dengesizdi.

Düşük performans probleminde 35 öznitelikten birbirleriyle yüksek korelasyonlu 4 tanesi seçildi; modellerin hepsi birbirine yakın (yaklaşık %92) sonuç verdi. Naive Bayes ise öznitelikleri bağımsız kabul ettiği için, bağımsızlığın olmadığı bu veride düşük kaldı. Kampüs farkı probleminde okul adı, sınıf adı gibi gereksiz sütunlar silindi, okulun devlet ya da özel olması gibi kategorik bilgiler sayısala dönüştürüldü. Burada da topluluk modelleri, özellikle Boosting, daha iyi sonuç verdi; AutoGluon bu küçük veri setinde Boosting kadar iyi olmadı. Sonuç olarak farklı veri setlerinde ve farklı modellerle makaleninkiyle aynı sonuca, yani topluluk modellerinin daha iyi olduğu sonucuna ulaşıldı.

### 3.3 Soru-Cevap

**Soru (hoca):** Düşük performans sonuç tablosunda AutoGluon'un birkaç değerden sonra 0.0 gibi değerleri var, bu nedir?
**Cevap:** Sunan, AutoGluon'un F1 değerini tabloya yanlış aktardığını fark etti; kesinlik ve recall 90'lar civarında olduğu için F1'in de o düzeyde olması gerekiyordu. Hoca da kesinlik ve recall iyiyken F1'in bu kadar düşük olamayacağını belirtti.

## 4. Kişi Yeniden Tanıma ve PCA ile Öznitelik Sıkıştırma

### 4.1 Problem

Kişi yeniden tanımada (person re-identification) bir kişinin görüntüsünden öznitelik çıkarılır ve bu özniteliklerle aynı kişinin diğer kameralardaki görüntüleri bulunmaya çalışılır. Hedef, verilen sorgu görüntüsü için o kişinin diğer görüntülerini sıralamanın en başına (Rank-1) getirmektir. Bunun için birçok kişinin bulunduğu bir galeri (veri tabanı) oluşturulur ve bir modelle galerinin öznitelik vektörleri çıkarılır. Sorgu görüntüsü aynı modelden geçirilip öznitelik vektörü elde edilir, galeriyle kosinüs benzerliği ya da Öklid uzaklığıyla karşılaştırılır ve en benzer görüntü bu kişiyle eşleştirilir.

Uygulama alanları güvenlik, akıllı şehir (toplu taşımada insanların nereden binip indiği), perakende analitiği (müşterinin markette dolaştığı yerler), kampüs ve bina güvenliği, spor analizi (sporcunun sahada nerelerde dolaştığı) gibi alanlardır.

Zorluklar şunlardır:

- Farklı kamera açıları: aynı kişinin önden ve arkadan alınmış görüntülerinin eşleştirilmesi gerekir.
- Poz ve duruş farkları: kişi bir görüntüde bisiklet üzerinde, diğerinde ayakta olabilir.
- Aydınlatma farkları: güneş ışığında ve az ışıkta renkler farklı ölçülür.
- Benzer kişiler: çoğu insan benzer (örneğin koyu renk) giyinir.
- Düşük çözünürlük: görüntüler yaklaşık $20 \times 30$ ya da $20 \times 40$ piksel olabilir.
- Arka plan değişkenliği: model arka plandan yararlanmadan öznitelik çıkarmayı öğrenmelidir.
- Kısmi görünürlük (occlusion): kişinin bir kısmını bir nesne ya da başka bir kişi kapatabilir.

### 4.2 Veri Setleri

Veri setlerinde önemli olan çeşitliliktir: kimlik (ID) sayısı, kişi başına görüntü sayısı ve kamera sayısı. Sunumda anlatılan veri setleri şunlardır:

| Veri seti | ID sayısı | Görüntü sayısı | Kamera |
|---|---|---|---|
| Market-1501 | yaklaşık 1000 (altyazıda) | yaklaşık 32.000 | 6 |
| MSMT17 | yaklaşık 4100 | yaklaşık 126.000 | 15 |
| DukeMTMC-reID | 1812 | yaklaşık 36.000 | 8 |
| Occluded-Duke | yaklaşık 1400 | yaklaşık 15.000 | 8 |
| ENTIRe-ID | 13.540 | 4.45 milyon | 37 |

<!-- BELİRSİZ: Market-1501 için altyazıda "yaklaşık 1000 ID" duyuluyor; veri setinin adı 1501 kimliğe işaret ediyor. DukeMTMC ve Occluded-Duke adları altyazıdaki bozuk yazımdan ("TÜK", "yenmiş hali") çıkarıldı. -->

ENTIRe-ID'nin değerleri kareden alınmıştır (ekrandan, 00:40:00); görüntüler sekans olarak alındığı için sayı bu kadar büyüktür.

### 4.3 PersonViT

İncelenen makale PersonViT'tir ("large-scale self-supervised vision transformer for person re-identification"; ekrandan, 00:35:00). Sunana göre literatürde şu an en başarılı modeldir ve 2025 başında yayımlanmıştır. Yöntem saf bir Transformer kullanır: kişi görüntüsü yamalara (patch) ayrılır, yamalar bir projeksiyon katmanından geçirilir, konum gömmesi (positional embedding) eklenir ve Transformer katmanlarından geçirilir. Triplet loss ve ID loss ile model bir öznitelik çıkarıcı olarak eğitilir; CLS gömme vektörü kişinin öznitelik vektörüdür.

Yalnız Re-ID veri setleriyle yeterli başarı elde edilemediği için model, YouTube'dan toplanan etiketsiz büyük bir veri setinde (yaklaşık 4 milyon görüntü, 200 binden fazla kimlik; tek kamera, tek kişi görüntüleri) öz denetimli olarak ön eğitilir. Bu eğitim DINO omurgasının eğitimine benzer: DINO yalnız CLS gömmesi üzerinden çalışır, PersonViT ise ek olarak maskelenmiş yamalar üzerinden de bir kayıp hesaplar. Ardından öğretmen (teacher) omurga, Re-ID veri setleriyle denetimli olarak ince ayarlanır.

Başarı ölçütleri mAP (mean Average Precision) ve Rank-1'dir. Rank-1 sorgunun en üstteki sonucunun doğru olup olmadığına, mAP ise istenen görüntülerin hepsinin sıralamanın başına gelip gelmediğine bakar. Makale MSMT17'de 80.8, Market-1501'de 95 mAP raporlar.

### 4.4 Yeniden Üretim ve Çapraz Test

Sunan deneyleri Market-1501 ve MSMT17 için tekrarladı. Market-1501'de eğitip yine Market-1501'de test ettiğinde 94.9 mAP elde etti (makalede 95). MSMT17'de 80.0 elde etti; yaklaşık %1'lik fark rastgelelik bandındadır. Böylece makalenin raporladığı başarılar tekrarlanmış oldu. Ayrıca çapraz test yaptı: Market-1501 ile eğitilen model diğer veri setlerinde test edildiğinde başarı çok düşük çıktı. Aynı sonuç yazarların paylaştığı kontrol noktasıyla (checkpoint) da elde edildi; alanlar arası genelleme literatürün çözmeye çalıştığı bir problemdir.

### 4.5 PCA ile Öznitelik Sıkıştırma

Sunanın ek çalışması, öznitelik vektörlerinin sıkıştırılıp sıkıştırılamayacağıydı. Sorgu vektörü bütün galeriyle çarpılarak karşılaştırıldığı için vektörler küçüldükçe hem veri tabanı küçülür hem de arama hızlanır. Eğitimde kullanılan CLS vektörünün boyutu 768'dir ve PCA ile farklı boyutlara indirgendi. PCA dönüşüm matrisi yalnız eğitim verisinden hesaplandı ve test özniteliklerine uygulandı.

Market-1501 alan içi sonuçları (ekrandan, 00:45:00):

| Boyut $d$ | Kalan oran (%) | Sıkıştırma | mAP (%) | R1 (%) | R5 (%) | R10 (%) |
|---|---|---|---|---|---|---|
| 768 | 100.0 | 1.0 | 94.9 | 97.4 | 99.0 | 99.3 |
| 512 | 66.7 | 1.5 | 94.9 | 97.3 | 99.0 | 99.4 |
| 256 | 33.3 | 3.0 | 94.8 | 97.2 | 99.0 | 99.3 |
| 128 | 16.7 | 6.0 | 94.7 | 97.1 | 99.0 | 99.3 |
| 64 | 8.3 | 12.0 | 94.5 | 97.1 | 98.9 | 99.2 |
| 32 | 4.2 | 24.0 | 93.4 | 96.4 | 98.7 | 98.9 |
| 16 | 2.1 | 48.0 | 88.1 | 94.5 | 98.0 | 98.7 |
| 8 | 1.0 | 96.0 | 66.0 | 80.8 | 92.5 | 95.2 |
| 4 | 0.5 | 192.0 | 17.0 | 20.5 | 48.2 | 62.2 |
| 2 | 0.3 | 384.0 | 1.5 | 1.0 | 4.8 | 10.0 |

MSMT17 alan içi sonuçları (ekrandan, 00:45:00):

| Boyut $d$ | mAP (%) | R1 (%) | R5 (%) | R10 (%) |
|---|---|---|---|---|
| 768 | 80.0 | 91.6 | 96.0 | 96.9 |
| 512 | 80.3 | 91.5 | 95.9 | 96.9 |
| 256 | 80.4 | 91.4 | 95.9 | 96.9 |
| 128 | 80.3 | 91.4 | 95.9 | 96.9 |
| 64 | 79.4 | 91.0 | 95.7 | 96.7 |
| 32 | 74.7 | 89.0 | 94.6 | 95.8 |
| 16 | 56.7 | 76.9 | 88.2 | 91.1 |
| 8 | 22.5 | 37.6 | 60.9 | 69.5 |
| 4 | 1.8 | 2.3 | 9.2 | 15.5 |
| 2 | 0.2 | 0.1 | 0.8 | 1.6 |

Sıkıştırma oranı $768/d$ ile, kalan oran $d/768$ ile hesaplanır. $d = 64 = 2^6$ için sıkıştırma $768/64 = 12$ kat, kalan oran $64/768 \approx \%8.3$'tür. Grafikte kırılma $2^6$ boyutundan sonra başlar: 64 boyuta kadar mAP çok az düşer (Market-1501'de 94.9'dan 94.5'e, MSMT17'de 80.0'dan 79.4'e).

PCA eğitim verisinden öğrenildiği için iyi sonucun yalnız alan içi (in-domain) performanstan kaynaklanıp kaynaklanmadığı bir soru işaretiydi. Bu yüzden alanlar arası (cross-domain) testler de yapıldı: Market-1501 ile eğitilen model diğer veri setlerinde, MSMT17 ile eğitilen model de diğerlerinde test edildi. Burada da 64 boyuta kadar başarı dramatik düşmedi, 64'ten sonra düşmeye başladı. 768'den 512'ye inince çapraz testlerde mAP'in biraz arttığı da görüldü; sunan bunu, başarı düşük olduğu için rastgeleliğin etkisinin büyük olmasına bağladı. Sonuç olarak bu görevde PCA ile 12 katlık boyut indirgemenin mümkün olduğu gösterildi.

### 4.6 Hocanın Önerisi

**Öneri (hoca):** Amaç aramayı hızlandırmak olduğuna göre, indirgeme sonrasında bütün test kümesinin arama süresinin ne kadar kısaldığı da ölçülüp raporlanabilir.

## 5. Kredi Kartı Dolandırıcılık Tespitinde Hibrit Örnekleme

Bu sunum İngilizce yapıldı ve sunum bölümünün altyazısı büyük ölçüde bozuktur; içerik slaytlardan kuruldu.

### 5.1 Problem ve Veri

Makale, hibrit veri örneklemeli topluluk sınıflandırıcılarına dayalı bir kredi kartı dolandırıcılık tespiti yaklaşımı önerir. Sunumun gündemi (ekrandan, 00:50:00): problem tanımı (dengesiz veri), veri seti (ULB Machine Learning Group), orijinal çalışmanın yöntemi, yeniden üretim yöntemi, dört senaryoda orijinal ve yeniden üretim sonuçlarının karşılaştırılması, XGBoost ile genişletme, topluluk ile gradient boosting'in karşılaştırılması.

Kredi kartı dolandırıcılık veri setleri hemen her zaman çok dengesizdir, çünkü dolandırıcılık işlemleri seyrek gerçekleşir. Kullanılan veri setinde 285.000'den fazla işlem vardır ve bunların yalnız 492'si dolandırıcılıktır; yani pozitif sınıf binde 2'nin altındadır ($492/284.807 \approx \%0.17$).

<!-- BELİRSİZ: veri setinin öznitelik sayısı altyazıda bozuk ("30 ... 28 ..."); büyük olasılıkla 28'i PCA bileşeni olan 30 öznitelikten (Time ve Amount dahil) söz ediliyor. -->

### 5.2 Yeniden Üretim Yöntemi

Slayttaki adımlar (ekrandan, 00:55:00):

1. Ön işleme: Amount standartlaştırılır, Time atılır, tekrarlanan kayıtlar silinir.
2. Model kurulumu çalışmayla aynıdır: RF (100), AdaBoost (50) ve KNN (5) soft voting ile birleştirilir.
3. Raporlanan yüksek ölçütleri birebir tekrarlamak için örnekleme train/test bölmesinden **önce** uygulanmıştır.
4. Denenen senaryolar:
   - A) Örnekleme yok (temel durum)
   - B) Alt örnekleme (1:1)
   - C) SMOTE (1:1)
   - D) SMOTE + ENN (hibrit; SMOTE oranı 0.5)

Altyazıdan anlaşılabildiği kadarıyla örnekleme uygulanan senaryolarda hem doğruluk hem recall yükselmiş, doğruluk %99 civarına dönmüş ve modellerin çoğunda recall 1 olmuştur. Önerilen topluluk modeli ile yeniden üretim neredeyse aynı sonucu vermiştir.

Önceki çalışmalarla karşılaştırma tablosu (ekrandan, 01:00:00):

| Çalışma | Accuracy | Precision | Recall | F1-Score |
|---|---|---|---|---|
| Sahithi et al. (2022) | 0.99945 | 0.99947 | 0.99945 | 0.99946 |
| Prusti & Rath (2019) | 0.8383 | 0.945 | 0.8647 | 0.9031 |
| Khalid et al. (2024) | 0.99959 | 0.9996 | 0.9996 | 0.9996 |
| Önerilen topluluk (makale) | 0.99997 | 0.999 | 1 | 0.999 |
| Önerilen topluluk (yeniden üretim) | 0.9999 | 0.9997 | 1 | 0.9999 |

<!-- BELİRSİZ: yeniden üretim satırının doğruluk değerinin son hanesi karede fare imleciyle kapalı. -->

Genişletme olarak gradient boosting (XGBoost) ile bir deney yapıldı; altyazıya göre o da yüksek doğruluk ve recall verdi. <!-- BELİRSİZ: genişletme deneyinin sayısal sonuçları altyazıda okunmuyor, karelerde de yok. -->

### 5.3 Hocanın Sorusu: SMOTE Bölmeden Önce mi Sonra mı?

Hoca, ilk sunumda konuşulan veri sızıntısının bu veri setinde de olabileceğini belirtti. Veri çok dengesizdir ve fraud örneği 400 civarındadır, yani binde 2 kadardır. Hoca iki yolu karşılaştırdı: bütün veriyi önce SMOTE ile çoğaltıp sonra train/test olarak bölmek ya da önce bölüp test kümesini tamamen izole etmek ve SMOTE'u yalnız eğitim verisine uygulamak. İkinci yol doğrudur. Sunan, makalede örneklemenin bölmeden önce yapıldığını, bu durumda da bir veri sızıntısı olduğunu kabul etti.

> **Hocanın vurgusu:** Recall değerlerinin birdenbire %100'e çıkması, üretilen sentetik fraud örneklerinin teste ciddi bir sızıntı yarattığını gösterir. Önce bölme, sonra SMOTE uygulanarak çalışma tekrarlanmalıdır.

Hoca ayrıca ilk dört sunumun hepsinin bir konferansa (ulusal ya da uluslararası) gönderilebilecek düzeyde olduğunu söyleyerek lisansüstü öğrencileri bu tür çalışmaları yayına dönüştürmeye teşvik etti.

## 6. Araçlarda Veri Eskizleri ve Anomali Tespiti

### 6.1 Problem

Trafiğin yoğun olduğu yollarda araçlar anomali (burada kaza olasılığı) tespiti için veri ürettiğinde, sensör tipine göre saatte 3-6 terabayt veri oluşabilir; özellikle görüntü verisi büyüktür. Yüksek bant genişliği gereksinimi anomali tespitini zorlaştırır. Makalenin sorusu şudur: sensör verisi küçültülerek (data reduction) aynı veri üzerinde, daha küçük bir hâliyle aynı kalitede çıktı üretilebilir mi? Sunan bu çalışmayı, büyük modellerin yüksek veri ve hesaplama gereksiniminin gömülü cihazlarda ve kapsama alanının düşük olduğu yerlerde sorun yaratması nedeniyle ilgi çekici bulmuştu.

Referans çalışma (ekrandan, 01:30:00):

- **Veri kaynağı:** HighD; Almanya otoyollarından drone ile kuş bakışı toplanmış, şerit disiplini yüksek ve yapılandırılmış trafik verisi.
- **Veri indirgeme stratejisi:** Reservoir sampling, büyük veri akışlarını yönetmek için sabit bellekli rastgele örnekleme yöntemi. Veri yoğunluğu %100'den %0.4'e kadar düşürülerek analiz edilmiştir.
- **Model mimarisi:** Anomali tespiti için geometrik karar sınırlarına dayalı SVM.
- **Temel çıkarım:** Veri boyutu radikal biçimde düşürülse de fiziksel eşik değerleri (TTC/PET) korunarak kritik anormalliklerin tespit edilebileceği savunulmuştur.

### 6.2 Reservoir Sampling

Reservoir sampling, uzunluğu bilinmeyen sürekli veri akışlarından yanlılık olmadan, matematiksel olarak eşit olasılıklı bir örneklem tutan tekniktir. Sunumda anlatılan mantık şudur: başta $k$ boyutlu bir rezervuar tutulur; akıştan gelen her yeni öğenin sıra indisi tutulur ve 1 ile o indis arasında rastgele bir sayı çekilir; bu sayı $k$'dan küçükse yeni öğe rezervuardaki ilgili konuma konur. Sonuçta her öğenin rezervuarda bulunma olasılığı $k/n$ olur.

<!-- BELİRSİZ: algoritma adımları altyazıda bozuk aktarılmış; yukarıdaki anlatım altyazıdaki parçalardan ve aşağıdaki ek bilgiden kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Standart reservoir sampling (Algoritma R) şöyledir: ilk $k$ öğe doğrudan rezervuara konur. $i$'inci öğe için ($i > k$) $1$ ile $i$ arasında düzgün dağılımlı bir $j$ çekilir; $j \le k$ ise rezervuarın $j$'inci öğesi yeni öğeyle değiştirilir. Tümevarımla her öğenin $n$ öğe sonunda rezervuarda bulunma olasılığı $k/n$ olur.

### 6.3 Risk Ölçütleri: TTC ve PET

Makale iki ölçüt üzerinde yoğunlaşır:

- **TTC (Time to Collision):** İki aracın aynı hızla gitmeye devam etmesi durumunda çarpışmaya kalan süredir. Sunana göre bu süre 1,5 saniyenin altındaysa durum riskli sayılır.
- **PET (Post Encroachment Time):** Öndeki aracın (lider) bir noktadan geçişinden itibaren arkadaki aracın (takipçi) o noktaya ulaşmasına kadar geçen süredir. Trafik ışıkları gibi sıkışıklığın yüksek olduğu yerlerde bu değer farklı davranır ve her zaman risk anlamına gelmez.

### 6.4 pNEUMA Uyarlaması

HighD veri setine erişilemediği için sunan, Atina'da toplanmış pNEUMA veri setini kullandı (ekrandan, 01:25:00). pNEUMA kentsel ve kaotik trafik içerir, trafik ışıkları vardır ve otoyolun aksine kaza olasılığı daha yüksektir. Ancak HighD'de hazır gelen bilgiler (yön, şerit sayısı, PET, TTC) bu veri setinde yoktur; çoğunlukla yalnız GPS koordinatları vardır. Bu yüzden ön işleme hattı kuruldu:

- Eksik kinematik değerlerin tekrar elde edilmesi için veri seti ön işlemlerden geçirildi.
- **Hız vektörü analizi:** Araç yön bilgisi, hız vektörlerinden türetilen dinamik bir algoritmayla hesaplandı.
- **Koni tabanlı arama:** Takip edilen lider araçların tespiti için geometrik tarama algoritması uygulandı.
- **Dörtgen vektör izdüşümü tabanlı arama:** Koni tabanlı aramanın genelleştirilmiş ve basitleştirilmiş hâli de uygulandı.

Sunan, bu hesapların doğruluğunu kontrol etmek için veri setini görselleştiren bir canlandırma da gösterdi.

### 6.5 Sonuçlar ve Eleştiri

Makalede yalnız SVM kullanılmıştır; %0.4'e inildiğinde kesinlik çok yüksek olsa da recall düşük kalmıştır. Sunan kendi (daha kaotik) verisinde SVM ile 0.56 F1, birden fazla karar ağacını birleştiren XGBoost ile 0.88 F1 elde etti. Ağaç tabanlı modellerin burada mantıklı olmasının sebebi, risk tanımının bir eşik kuralına dayanmasıdır: SVM'in aksine hiper düzlem koymak yerine keskin kurallarla ayırım yapılabilir. Makalede anomali oranı %3 civarındayken sunanın verisinde %10 civarında çıktı; bu, verinin daha kaotik olmasından kaynaklanır.

Sunan reservoir sampling'i dengeli bir biçimde de uyguladı: anomali sınıfı az olduğu için örnekleme sırasında risk sınıfına (etiket 1) daha fazla ağırlık verdi ve F1'de yaklaşık %20 artış gördü.

Sunanın temel eleştirisi şuydu: makalede başta TTC ve PET üzerinden bir karar kuralı konup etiketler bu kuralla üretiliyor, sonra doğrusal SVM bu değerleri girdi olarak alıp aynı etiketi öğreniyor. Gelecek tahmini yapan bir zaman serisi kurgusu da yoktur; anlık değerlerden anlık risk tahmin edilir. Bu durumda model, tanımlanmış ifadenin türetilmiş bir değerini, yani önceden belirlenmiş bir kuralı öğrenir. Deterministik bir kural varken model kullanmanın anlamı sorgulanır. Farklı girdi öznitelikleri ya da geleceğe yönelik bir tahmin (girdi olarak bir sekans) kullanılsaydı yaklaşım daha anlamlı olurdu. Referans makalede yalnız PET ya da yalnız TTC kullanıldığında sonuçların daha kötü olduğu (recall 0.7 yerine 0.5-0.6 civarı) da raporlanmıştır.

### 6.6 Soru-Cevap

**Soru (bir öğrenci):** Reservoir sampling'in tek bir sınıfa ya da aynı sınıfa dönmesine, yani gürültüye ve dengesizliğe dayanıklılığı incelenmiş mi?
**Cevap:** Makalede incelenmemiş. Bu kadar dengesiz (%4 civarı) bir veride örneklemede ağırlık verilmesi gerekirdi; bu yapılmadığı için recall'un düşük çıkması normaldir. Zaten dengesiz olan bir veri %0.4'üne indirilince model, yeterli veri kalmadığı için dayanıklı olmaz.

**Soru (hoca):** TTC şu kadarın altındaysa her zaman mutlaka çarpışma olur diye bir şey de yok, değil mi?
**Cevap:** Kesinlikle; makale de yalnız risk var diyor. Sunana göre makale riskin tespitini iyileştirmeye değil, veri küçültüldüğünde kalitenin korunup korunmadığına odaklanıyor; ama önceden konan bir kural üzerinden kurulan modelin performansına bakarak bu sonuca varmak doğru bir yöntem değil.

## 7. Bilgi Güdümlü Makine Öğrenmesiyle Kestirimci Sağlık Yönetimi

### 7.1 Problem ve Yaklaşım

Kestirimci sağlık yönetimi (Prognostics and Health Management, PHM), insan sağlığı değil, makinelerin ve elektronik cihazların yaşam döngüsüyle ilgili tahmin yapma yeteneğidir. Geleneksel olarak cihazlara belirli bir ömür biçilip yüzdesel olarak takip edilirdi; son yıllarda modellerin gelişmesiyle sistemin sağlığını daha iyi izlemek ve bakım kararlarını desteklemek hedeflenir.

Burada bir dağılım incelendiği için "şu anda bozulacak" gibi tek bir değer yerine bir aralık belirlenir. **RUL (Remaining Useful Life)**, arızaya kalan süre, yani cihazın daha ne kadar kullanılabileceğidir ve bakım planlaması için önemlidir. Ancak modelin yalnız doğru cevap vermesi yetmez; sonucun yorumlanabilir olması gerekir. Klasik veri güdümlü yaklaşımlar ham sensör verisinden yüksek doğruluk elde edebilir ama modelin neye göre karar verdiği yorumlanamaz ve modelin belirsizlik bilgisi yoktur. Buradaki belirsizlik, bir softmax katmanından gelen güven skoru değil, tahmin edilen aralıktaki belirsizliği gösteren bir parametredir. PHM için sonuçların açıklanabilir, güvenilir ve belirsizliğin farkında olması gerekir.

Önerilen altyapı bilgi güdümlü makine öğrenmesidir: ham veriye ek olarak bilgi kullanılır. Bilgi kaynakları şunlardır:

- **Fiziksel prensipler:** Örneğin bir motor belirli bir hızın üstünde dönemez ya da belirli bir sıcaklığın üstünde çalışamaz; sensörlerden bu bilgi gelmese de modele eklenebilir.
- **İstatistiksel varsayımlar:** Ortalama, varyans gibi süreçler.
- **Uzman bilgisi:** Bir teknisyenin bildiği, modelin yakalayamayacağı bilgi.

Bu bilgiler modele denklemlerle, gizli değişkenleri ve örüntüleri bulmak için durum uzayı modelleriyle, mimariye konan koşullarla ya da kayıp fonksiyonuna eklenen ağırlıklı kısıtlarla katılabilir. Böylece model hem kararını daha iyi açıklar, hem daha güvenilir olur, hem de farklı gürültüler altında daha iyi genelleme yapar. Kullanım alanları arıza teşhisi, bakım karar destek sistemleri ve cihazlardaki sağlık göstergeleridir; örneğin telefon pilinin ömrü kullanım alışkanlığına ve sıcaklığa göre değiştiği için RUL tahmininin adaptif olması gerekir.

### 7.2 Veri Seti: NASA C-MAPSS

Kullanılan veri seti NASA'nın simülasyon veri seti C-MAPSS'tir (ekrandan, 01:45:00):

- Çok değişkenli zaman serileri içerir; her zaman serisi farklı bir motor ünitesine aittir.
- Sensör gürültüsü ve operasyonel koşul etkileri içerir.
- 4 farklı alt veri seti vardır, her birinde farklı koşullar ve sensörler bulunur. FD001 ve FD003 daha düzenli, FD002 ve FD004 daha gürültülüdür.
- Başlangıç aşınması bilinmez (sağlık başlangıçta %100 değildir), operasyonel koşullar sensörleri etkiler, arıza test setinde tam gerçekleşmez, gürültü ve aykırı değerler vardır.

### 7.3 Makalede Öne Çıkan Model

Makale bir derleme (review) çalışmasıdır; yazarlardan birinin önerdiği bir model üzerinde duruldu. Bu modelde sensörlerin birbirine bağımlı olduğu kabul edilir. Her zaman adımında $x_{t-1}$ girdisinden ve önceki adımdan gelen bilgiden bir gizli durum $z$ öğrenilir (durum uzayı modeli gibi, sürekli bir dağılım). $z_{t-1}$ ile $z_t$ bir geçiş ağıyla (transition network) bağlanır ve bir dikkat (attention) mekanizması bir sonraki anın şu anki anla ilişkisini öğrenir. Hem istatistiksel model hem durum uzayı modeli hem de Transformer'a benzer bir dikkat mekanizması kullanıldığı için eğitilmesi zordur. Makaledeki RMSE değerlerine göre önerilen yöntem her işletim koşulunda en iyi sonucu verir: ham veri yerine bilgi eklenmiş ve gizli örüntüleri bulan modeller daha iyi sonuç verir.

<!-- BELİRSİZ: modelin adı altyazıda "C2, D2, M2 ... Coupling Competition, Degradation Based, Deep Markov Model" olarak bozuk geçiyor. -->

### 7.4 Sunanın Deneyleri

Makalede birçok yöntem karşılaştırılmış ama değerleri verilmemiş ya da bu veri setinde test edilmemişti. Sunan, derin mimariye yakın modeli yorumlamanın zor ve güven aralıklarını doğrudan görmenin mümkün olmaması nedeniyle istatistiksel yöntemleri denedi: Wiener süreci, koşula duyarlı Wiener, Kalman filtresi, gizli Markov modeli ve hibrit Wiener. Kalman filtresi ve gizli Markov modeli gizli durumları tahmin etmeye çalışır; diğerleri daha düzenli bir eskime varsayar.

FD001 ve FD003'te bozulma zamanla düzenli (logaritmik) artar; FD002 ve FD004'te çok sensörden gelen çok gürültülü veri vardır ve gerçek hayatta görülmeyecek kadar yüksek gürültü bulunur. Makaledeki önerilen model de 2 ve 4'te daha düşük performans gösterir. Sunanın sonuçlarında Kalman filtresi genel olarak daha iyi sonuç verdi (FD001'de RMSE 22; derin öğrenmeyle 15 civarına inilebildiği belirtildi). Koşula duyarlı Wiener, Wiener'in adaptif hâlidir ve o da daha iyi skor verdi. Hibrit ve klasik Wiener daha kötü kaldı.

### 7.5 Belirsizlik Analizi

Dağılım tahmin edildiği için doğruluk ya da F1 yerine belirsizlik ölçütleri kullanılır. **Kapsama oranı**, modelin seçtiği %95 güven aralığında gerçek değerlerin ne kadarının bulunduğudur. Güven aralığı ne kadar genişse kapsama o kadar artar; hedef, aralığın ne çok dar ne çok geniş olmasıdır. %95 güven aralığı ortalama artı eksi iki standart sapma olarak düşünülebilir.

Belirsizlik metrikleri (ekrandan, 01:50:00):

| Veri seti | Yöntem | Kapsama (%95) | Ortalama güven aralığı genişliği |
|---|---|---|---|
| FD001 | Koşula duyarlı Wiener | 0.040 | 21.46 |
| FD001 | Kalman filtresi | 0.760 | 84.45 |
| FD001 | Wiener | 0.090 | 26.97 |
| FD002 | Koşula duyarlı Wiener | 0.649 | 110.96 |
| FD002 | Kalman filtresi | 0.421 | 71.98 |
| FD002 | Wiener | 0.672 | 113.00 |
| FD003 | Koşula duyarlı Wiener | 0.000 | 6.07 |
| FD003 | Kalman filtresi | 0.510 | 61.76 |
| FD003 | Wiener | 0.000 | 6.18 |
| FD004 | Koşula duyarlı Wiener | 0.645 | 110.13 |
| FD004 | Kalman filtresi | 0.371 | 69.91 |
| FD004 | Wiener | 0.657 | 112.86 |

Örneğin FD003'te güven aralığı 6 civarına daralan yöntemlerin kapsaması 0'dır: çok emin olmaya çalışırken hiçbir gerçek değeri aralığa alamamıştır. FD001'de Kalman filtresi 84 civarında ortalama bir aralıkla 0.76 kapsama elde etmiştir. FD002'de Wiener 113'lük geniş bir aralıkla 0.672 kapsamaya ulaşmış, yani kapsamayı yükseltmiş ama aralığı çok genişletmiştir.

Sunanın sonuçları makaledekilerden 2 ile 2.76 kat arasında daha kötüdür; ancak makalede de FD002 ve FD004'te performans FD001 ve FD003'e göre düşmüştür. Hem koşulları hem gizli durumları öğrenen Kalman filtresi ve koşula duyarlı Wiener daha iyi sonuç vermiştir; bu, makalenin gizli durumların ham veriden daha iyi başarı sağladığı iddiasıyla uyumludur.

Erken ve geç aşama karşılaştırmasında, ilk zamanlarda gidişat düzenli olduğu için FD001 ve FD003'te erken aşamada daha iyi skorlar görüldü; FD002 ve FD004'te ise yöntemler gürültüye alıştıkça geç aşamada iyileşti. Sonuç olarak belirsizlik kalibrasyonu çok önemlidir: ömrün ne zaman biteceğinden çok, o aralığın ne kadar geniş tutulduğu önemlidir. Her veri setinde en iyi olan tek bir model yoktur; doğru senaryoda doğru model kullanılmalıdır.

## 8. MedMNIST ile Meme Ultrason Görüntülerinin Sınıflandırılması

### 8.1 Problem ve Veri

Meme kanseri kadınlarda en sık görülen kanser türlerinden biridir ve ölüm oranını azaltmak için erken tanı kritiktir. Tıbbi görüntülerin otomatik analizi hem hekimin iş yükünü azaltmak hem de tanısal doğruluğu artırmak için kullanılır.

İncelenen çalışma Yang ve arkadaşlarının (2022) önerdiği MedMNIST v2 koleksiyonudur (ekrandan, 01:55:00). Farklı klinik görevleri temsil eden çok sayıda 2B ve 3B medikal görüntü veri setinden oluşan, hafif ve standartlaştırılmış bir benchmark'tır:

- Görüntüler, bellek ve hesaplama maliyetini düşürmek için düşük çözünürlüğe ($28 \times 28$ piksel) yeniden ölçeklenmiştir.
- Veri setleri, sınıf etiketleri ve görev tipleri (ikili sınıflandırma, çok sınıflı, çok etiketli vb.) standart bir formatta sunulur.
- Tüm veri setleri için hazır eğitim / doğrulama / test ayrımları ve önerilen değerlendirme ölçütleri (AUC ve ACC) vardır.
- Makale, ResNet tabanlı referans modellerle her veri seti için temel (baseline) sonuçlar paylaşır.

Kullanılan alt veri seti meme ultrason görüntüleridir (BreastMNIST). Normal, iyi huylu ve kötü huylu olmak üzere üç sınıf vardır; yazarlar normal ve iyi huyluyu 0, kötü huyluyu 1 olarak birleştirmiştir. Görüntüler $28 \times 28$ piksel ve tek kanallı gri seviyedir. Bölme %70 eğitim, %10 doğrulama, %20 testtir: toplam 780 görüntüden 546 eğitim, 78 doğrulama, 156 test.

### 8.2 Denenen Modeller

- **Basit CNN:** Yazarların GitHub'da verdiği kod. $28 \times 28$ girdi, evrişim katmanları, 2 adet MaxPool ve sonda 3 tam bağlantılı katmanla 2 sınıfa çıkış. Stokastik gradyan inişiyle eğitildi; sunan doğrulama kısmını ekledi. <!-- BELİRSİZ: altyazıda "AR-14K 0621, ekurisi de 0735" geçiyor; büyük olasılıkla AUC 0.621 ve doğruluk 0.735. -->
- **ResNet-18 ve ResNet-50:** Makaledeki referans modeller. Sunan ResNet-18'i yeniden eğitti ve makaleyle uyumlu sonuç aldı. Yazarların üç kez eğittiği 3'er ResNet-18 ve ResNet-50 ağırlığını da test verisinde deneyip makaleye benzer sonuçlar elde etti.
- **MobileNetV3 Small:** Sunanın eklediği küçük, hızlı çalışan ve hızlı eğitilen model. Model $224 \times 224$ ve 3 kanallı girdi beklediği için görüntüler $224 \times 224$'e büyütüldü ve tek gri kanal üç kanala da kopyalandı. Önceden eğitilmiş ağırlıklar kullanıldı ve erken durdurma uygulandı: doğruluk ve AUC belirli bir noktadan sonra artmıyorsa en iyi ağırlıklar alındı. En iyi modelde AUC 0.781, doğruluk 0.795 çıktı.
- **SVM:** RBF ve doğrusal çekirdek ızgara aramasıyla (grid search) denendi; $C$ (düzenlileştirme) büyüdükçe model ezberlemeye gider. Çapraz doğrulama AUC'si RBF çekirdekte en iyi 0.8136, doğrusal çekirdekte en iyi 0.7372 oldu (ekrandan, 02:00:00). En iyi model $\gamma = 0.01$, $C = 10$ değerli RBF SVM'dir ve test sonuçları şöyledir: AUC 0.863, ACC 0.769, Precision 0.765, Recall 0.769, F1-Score 0.719 (ekrandan, 02:00:00).

Sunanın yorumuna göre çoğunluk sınıfı (normal) fazla olduğu için modeller daha çok 0 etiketi verir; bu yüzden doğruluk yüksek görünür ama F1 daha düşük kalır. MobileNetV3 Small hafiflik ve doğruluk açısından güçlü bir performans gösterdi ve ResNet modellerine yakın sonuç verdi. SVM, ölçekleme ve hiperparametreler doğru seçildiğinde nispeten iyi sonuç verdi ama derin modellerin gerisinde kaldı. Basit CNN diğerleriyle rekabet edemedi. Makalede AutoML kütüphaneleri (auto-sklearn, AutoKeras, Google AutoML Vision) da denenmiş, en iyi sonuç Google AutoML Vision ile AUC 0.919 olarak alınmıştır.

### 8.3 Hocanın Sorusu: Karışıklık Matrisi Tutarlılığı

Hoca test kümesine ait karışıklık matrislerine baktı. Birinci matriste gerçek etiketi kötü huylu olan örnek sayısı $33 + 9 = 42$'dir ve bunların yalnız 9'u doğru bulunmuştur. Bu durumda kötü huylu sınıfın recall değeri $9/42 \approx 0.21$ olur; 0.76 yazılamaz. Normal sınıf için recall'a bakılırsa da (111 doğru) %90'ın üstünde bir değer çıkması gerekir. İkinci matriste kötü huylu sınıfta $18 + 24$ örnek vardır ve doğru bulunan 18 ise recall %50'nin altında kalır; oysa 0.79 yazılmıştır.

> **Hocanın vurgusu:** Karışıklık matrisini her zaman görmek gerekir. Sağ taraftaki ölçütlerle karışıklık matrisinin tutarlılığını kontrol etmek çok şey anlatır.

> **Ders sonrası not:** Raporlanan recall değerleri büyük olasılıkla ağırlıklı ortalama (weighted average) recall'dur ve ağırlıklı recall her zaman doğruluğa eşittir. Test kümesinde 114 normal ve 42 kötü huylu örnek vardır. Birinci matriste normal satırının diğer hücresi 3 alınırsa (ara adım eklendi; değer 156 toplamından çıkarıldı) doğruluk $(111 + 9)/156 \approx 0.769$ olur; bu, SVM için raporlanan ACC ve Recall değeriyle aynıdır. Sınıf bazında recall ise kötü huylu için $9/42 \approx 0.214$, normal için $111/114 \approx 0.974$, makro ortalama $\approx 0.594$'tür. Benzer şekilde doğruluğu 0.795 olan modelde $0.795 \times 156 \approx 124$ doğru tahmin vardır; kötü huylu sınıfın recall'u $18/42 \approx 0.43$'tür. Hocanın işaret ettiği gibi azınlık sınıfı için asıl bakılması gereken sınıf bazında recall'dur.

**Soru (hoca):** 3B biyomedikal görüntüler için 3B model kullandınız mı?
**Cevap:** Hayır, yalnız 2B veriyle çalışıldı. Hoca 3B kullanmanın büyük bir avantaj getirdiğini belirtti.

## 9. Akıllı Evlerde Pekiştirmeli Öğrenmeyle Saldırı Tespiti

### 9.1 Problem

İncelenen makale, akıllı evler için pekiştirmeli öğrenmeyle kendi kendini yapılandıran siber-fiziksel saldırı tespiti önerir (ekrandan, 02:05:00). Akıllı evler yaygınlaşmaktadır ama yapıları dinamik olduğu için çok fazla güvenlik sorunu vardır: cihaz konfigürasyonları değişebilir, cihaz eklenip çıkarılabilir, kullanıcı davranışları sürekli değişir. Ayrıca bir siber saldırı dijital alanla sınırlı kalmaz; kapı kilitlerinin açılması ya da sesli asistanların ele geçirilmesi gibi fiziksel sonuçlar doğurabilir. Statik modeller bu sürekli değişen ekosisteme uyum sağlayamaz.

### 9.2 MAGPIE Mimarisi

Makalenin çözümü MAGPIE'dir (Monitoring Against Cyber-Physical Threats): dinamik koşullara otonom olarak uyum sağlayan, kendi kendini yapılandırabilen bir saldırı tespit sistemi. Pekiştirmeli öğrenmeyle anomali sınıflandırma modellerinin karar fonksiyonlarını sürekli optimize eder; yeni cihazlar eklendikçe ya da yeni tehditler ortaya çıktıkça elle müdahale gerektirmeden kendi ödül mekanizmasıyla öğrenir. Evde birinin bulunup bulunmaması da (insan varlığı) dikkate alınır.

Mimari üç aşamalıdır:

1. **Toplama (collection):** Duyu organları gibi bütün ham veriler hem siber hem fiziksel kaynaklardan toplanır.
2. **Meta veriye dönüştürme:** Veri çok büyük olduğu ve gizliliği korumak gerektiği için paket boyutu, varış süreleri gibi meta veriye odaklanılır.
3. **Akıl yürütme (reasoning):** Verinin analiz edilip saldırının tespit edildiği aşamadır.

Akıl yürütme şöyle çalışır. Önce denetimsiz anomali tespiti yapılır: her meta veri akışı için bağımsız bir Isolation Forest kullanılır, birleşik bir anomali skoru hesaplanır ve kullanıcı risk eşiği $\theta$ ile karşılaştırılır. Risk eşiği çok yüksek verilirse çok az saldırı, düşük verilirse çok fazla risk tespit edilir. Bu eşik, çok kollu haydut (multi-armed bandit) yaklaşımıyla sürekli optimize edilir ve insan varlığı çıkarımı da eklenir. Gerçek etiket (ground truth) olmadığı için yenilikçi bir ödül mekanizması kullanılır: sistem kendi sınıflandırmalarının tutarlılığıyla ödüllendirilir. k-means ile kendi etiketlerini oluşturur ve silhouette skoruyla bu etiketlerin tutarlılığını ölçerek kendini ödüllendirir.

<!-- BELİRSİZ: "multi-endit yaklaşımı" altyazıda bozuk; büyük olasılıkla multi-armed bandit. -->

### 9.3 Geleneksel Veri Madenciliğiyle Karşılaştırma

Sunan geleneksel yöntemleri kullanarak MAGPIE'nin ne kadar verimli olduğunu görmek istedi (ekrandan, 02:10:00). Denetimli öğrenme, önceden "saldırı" ya da "normal" olarak etiketlenmiş veriye ihtiyaç duyar. Karar ağaçları özelliklere dayanarak net ve yorumlanabilir kurallar oluşturur; Naive Bayes özniteliklerin olasılıksal dağılımlarını kullanarak sınıflandırır. Model etiketli veriyle bir kez eğitilir ve yapısı sabitlenir; bu statik bir modeldir. Yeni veri eklendiğinde öğrendiği şekliyle devam eder ve insan varlığı gibi değişen koşulları ele alamaz.

Veri setinde saldırı olmayan normal veriler (sınıf 0) ve simüle edilmiş saldırı verileri (sınıf 1) ayrı dosyalarda veriliyordu. Yalnız sınıf 0 kullanıldığında doğruluk %100 çıkıyordu, çünkü tek etiket vardı; iki sınıf birleştirildi. Ardından standart sapması 0 olan öznitelikler etkisi olmadığı için çıkarıldı, sayısal öznitelikler ayrıklaştırıcıyla kategorilere ayrıldı ve veri %70 eğitim, %30 test olarak bölündü. Aralık (bin) sayısı 3 alındığında karar ağacı 0.91, Naive Bayes 0.78 doğruluk verdi. Aralık sayısı 5 alındığında karar ağacının doğruluğu sabit kaldı, Naive Bayes'inki arttı.

İki yaklaşım karşılaştırıldığında MAGPIE denetimsiz ve pekiştirmeli öğrenme kullanırken geleneksel model denetimli ve etiketli veriye bağımlıdır, eğitildikten sonra sabit kalır ve bilinmeyen saldırılara karşı savunmasızdır.

### 9.4 Kavram Kayması

Kavram kayması (concept drift) bir örnekle açıklandı: evdeki akıllı bir kamera yazılım güncellemesi sonrasında gönderdiği paketlerin boyutunu değiştirir. Karar ağacı için yeni paket boyutları öğrendiğinin dışındadır; sürekli yanlış alarm (false positive) üretir ve model çöker, oysa durum bir saldırı değil bir güncellemedir. MAGPIE'de ise önce ajanın tahminleri yanlış çıkmaya başlar, bu aldığı ödülü düşürür, ajan negatif geri bildirimle politikasını değiştirir, yeni normali öğrenir ve uyum sağlar.

Makalede MAGPIE'nin doğruluğu 0.86'dır; sunanın karar ağacı daha yüksek doğruluk verdi. Bu MAGPIE'nin kötü olduğu anlamına gelmez: aradaki yaklaşık %5'lik fark, dinamik verileri ve değişen koşulları ele almanın maliyeti olarak görülür.

**Hocanın geri bildirimi:** Sunanın, veri setini yüklerken sınıf etiketlerini fark etmediği için doğruluğun %100 çıktığını ve karar ağacının hiç dallanmadığını anlatması üzerine hoca, çalışmaya önce eldeki veriyi inceleyerek, yani veri analiziyle başlamanın işi kolaylaştıracağını hatırlattı.

## 10. Android İzinleriyle Kötü Amaçlı Yazılım Tespiti

### 10.1 Problem ve Veri

Problem, bir Android uygulamasının istediği izinlere bakarak uygulamanın kötü amaçlı mı yoksa zararsız (benign) mı olduğunu tespit etmektir. Android açık kaynaklı ve çok popüler bir işletim sistemidir; bu popülerlik onu saldırıya açık hâle getirir. Saldırı yöntemlerinden biri, zararsız bir uygulamayı kötü amaçla yeniden paketleyip gereğinden fazla izin isteyecek şekilde güncellemektir. Google Play Protect gibi sistemler uygulamayı yüklenmeden önce kontrol eder ama bazı durumlarda yetersiz kalır; ayrıca bazı makaleler Android 4 dönemine ait eski izinlerle çalıştığı için günümüzde yetersizdir.

Kullanılan veri seti NATICUSdroid'dir (ekrandan, 02:20:00): 2010 ile 2019 yılları arasında toplanmış 29.000'den fazla Android uygulamasını kapsar; 14.630 iyi huylu uygulama AndroZoo projesinden, 14.700 kötü amaçlı yazılım örneği AMD (Android Malware Database) veri tabanından rastgele seçilmiştir. Filtreleme sonucunda 80 civarında izin öznitelik olarak kullanılır. <!-- BELİRSİZ: izin sayısı altyazıda "80 tane" olarak geçiyor; slayt karesi yok. --> Korelasyon matrisinde bazı izinlerin birbirine bağlı olduğu görülür; bu normaldir, çünkü bazı izinler ek izinler gerektirir. Sınıf dağılımı dengelidir.

### 10.2 Yöntemler ve Sonuçlar

Önce altı temel yöntem denendi: lojistik regresyon, SVM, KNN, Naive Bayes, karar ağacı ve Random Forest. Ek olarak topluluk yöntemleri denendi: Voting Classifier için en iyi üç yöntem (SVM, KNN, Random Forest) seçildi ve soft voting kullanıldı; Stacking Classifier ise Naive Bayes dışındaki 5 modeli taban öğrenici olarak kullanıp bunların tahminlerini son kestirici (final estimator) olan Random Forest'a verdi.

> **Ders sonrası not:** Sunan soft voting'i "çoğunluk hangisiyse onu kabul etmek" diye tarif etti; bu tarif hard voting'e aittir. Soft voting, ilk sunumda anlatıldığı gibi modellerin sınıf olasılıklarının ortalamasına göre karar verir.

Naive Bayes dışındaki modellerin sonuçları birbirine yakındı ve en yüksek sonucu Random Forest verdi. Naive Bayes en düşük sonucu verdi, çünkü Android izinleri birbirine bağlı olabildiği hâlde Naive Bayes bütün öznitelikleri birbirinden bağımsız kabul eder. Topluluk yöntemleri de %97 civarında benzer sonuçlar verdi. Makalede yalnız temel yöntemler ve ek olarak bir derin sinir ağı (yaklaşık %98) denenmişti; derin ağ daha fazla bellek ve işlem gücü kullandığı için makale daha hafif temel yöntemlere odaklanmıştı. Sunanın temel yöntem sonuçları makaledekilerle benzerdi.

**Soru (hoca):** Kendi denediğiniz ve makalede olmayan topluluk yöntemlerinde ulaştığınız en yüksek F1 ile karşılaştırma tablosundaki değer nedir?
**Cevap:** Tablodaki değerler doğruluktu; makalede F1 değerleri doğrulukla neredeyse aynı olduğu için bunların F1 olarak da kabul edilebileceği söylendi. Hoca ayrıca makaledeki yöntemlere ilave bir iki yöntem denenebileceğini belirtti.

## 11. Öznitelik Seçimi ve Topluluk Sınıflandırıcılarıyla Diyabet Tahmini

### 11.1 Makale

İncelenen makale, öznitelik seçme algoritmaları ve topluluk tabanlı makine öğrenmesi sınıflandırıcılarıyla diyabet tahmini üzerinedir ve 2025'te yayımlanmıştır. Makaleye göre diyabetin 2045'e kadar 783 milyon kişiye ulaşması beklenmektedir ve erken teşhis önemlidir. Makale mevcut yöntemlerin yetersiz öznitelik seçimi, sınıf dengesizliği ve yetersiz ön işleme sorunları olduğunu söyler.

Önerilen çatıda veri setleri ön işlemeden geçirilir, eğitim/test/doğrulama olarak ayrılır, öznitelik seçme algoritmalarından geçirilir ve XGBoost ile LightGBM modelleri incelenip en iyisi seçilir. İki veri seti vardır:

- **Pima Indian Diabetes:** Çok küçük bir veri setidir; 768 kadın hastadan alınmıştır (erkek hasta içermez), 8 özniteliği vardır, sınıf oranı yaklaşık %65'e %35'tir.
- **DiaHealth:** Daha yeni, Bangladeş'ten alınmış bir veri setidir; 5437 hasta ve 14 öznitelik içerir ve daha dengesizdir.

Ön işlemede 227 eksik değer ortalamayla doldurulmuş (basit imputation), aykırı değerler IQR ile temizlenmiştir. Temizlikten sonra 302 negatif ve 160 pozitif örnek kalmış, rastgele çoğaltmayla (random oversampling) 302'ye 302 olarak eşitlenmiştir.

Öznitelik seçimi için beş algoritma denenmiştir (ekrandan, 02:30:00). Amaç en az sayıda, en yüksek tahminsel değere sahip öznitelikleri belirlemektir:

```text
Feature Selection Algorithms
  Filter Methods
  Wrapper Methods
    Deterministic Wrapper Methods -> Recursive Feature Elimination (RFE)
    Metaheuristic Wrapper Methods -> Genetic Algorithm (GA)
                                     Particle Swarm Optimization (PSO)
                                     Grey Wolf Optimizer (GWO)
  Embedded Methods                -> Boruta
```

Hangi özniteliğin modelin kararına en çok etki ettiğini görmek için SHAP kullanılmıştır; glukoz, BMI ve yaşın yüksek değerlerinin etkili olduğu görülmüştür. LightGBM hızlı ve yüksek verimlilik için tasarlanmış, XGBoost ise aşırı öğrenmeye karşı dayanıklı bir modeldir. Yalnız temizleme ve dengelemeyle F1'in %60'tan %82.5'e çıktığı söylenmiştir. En iyi kombinasyon 5 öznitelikli Boruta'dır (yaklaşık %84-85 skor); RFE ikinci olmuştur. Makalenin ana iddiası daha az öznitelikle daha yüksek skor elde etmektir: öznitelik sayısı 8'den 5'e düşürülmüş, doğruluk ortalama %73'ten %85'e çıkarılmıştır.

Makalenin kendi belirttiği sınırlamalar: eksik değerleri yalnız ortalamayla doldurmak insülin gibi kritik bir özniteliğin katkısını azaltabilir; IQR gibi basit bir yöntem faydalı verilerin atılmasına yol açabilir; veri seti çok küçüktür. Gelecek çalışma önerileri: SMOTE, ADASYN gibi gelişmiş dengeleme yöntemleri, Random Forest ve Extra Trees gibi ek sınıflandırıcılar, farklı veri setlerinde doğrulama.

### 11.2 Veri Sızıntısı

Sunan, dengesiz bir veri setinde bu kadar yüksek skorlar görüldüğünde ister istemez veri sızıntısından endişelenildiğini söyledi. Gerçekten de çoğaltma bütün veriye uygulanmış, bölme sonra yapılmıştır. Olması gereken önce bölmek, sonra çoğaltmayı (SMOTE ya da rastgele çoğaltma) yalnız eğitim kümesine uygulamaktır; aksi hâlde eğitimde kullanılan veri test kümesine de konmuş olur ve yüksek skor normaldir. Dengesiz veride doğruluk dikkate alınmamalı, F1 kullanılmalıdır; çünkü çoğunluk sınıfını tahmin etmek bile doğruluğu yükseltir.

Sunanın deneyinde yanlış çoğaltmalı kurulumda F1 yaklaşık 0.89-0.90 civarında çıktı; doğru sırayla uygulandığında gerçek değer %63 civarına düştü. Sunanın kendi yöntemiyle aynı veri setinde F1 yaklaşık %69 oldu.

### 11.3 Sunanın Çatısı

Sunan veri temizliği ve veri zenginleştirmeyi birleştiren bir çatı önerdi:

- **KNN imputation:** Boş değerler komşu örneklerin değerlerine bakılarak doldurulur.
- **Isolation Forest:** Rastgele ağaçlar kurulur; aykırı değerler köke yakın kısımda, derin dallanmaya gitmeden ayrılır.
- **Quantile Transformation:** İç (internal) ve dış (external) veri setlerinin dağılımlarını birbirine uydurmak için kullanıldı; böylece benzer dağılıma sahip iki veri seti elde edilmiş olur.
- **SMOTE + Tomek links:** SMOTE azınlık sınıfını artırırken Tomek links, iki sınıf arasında birbirine en yakın iki noktayı alıp çoğunluk sınıfındaki örneği (ya da ikisini) siler; yani çoğunluk sınıfını azaltır.
- **LightGBM ve XGBoost** ile eşik ayarı (threshold tuning) yapıldı.
- **Öznitelik seçimi:** Boruta ile karşılaştırmak için RFE kullanıldı.
- **Öznitelik mühendisliği:** Literatürden alınan üç öznitelik eklendi: glukoz ile BMI'nin birleştirilmesi, bir insülin direnci göstergesi (HOMA tarzı bir vekil) ve nabız basıncı (pulse pressure).

> **Ders sonrası not:** Sunan nabız basıncını "kalp atışları" diye açıkladı. Nabız basıncı (pulse pressure) büyük olasılıkla sistolik ile diyastolik kan basıncı arasındaki farktır, kalp atış hızı değildir.

<!-- BELİRSİZ: ikinci öznitelik altyazıda "homoproxy" olarak geçiyor. -->

Deneysel kurulumda Pima, NHANES ve DiaHealth veri setlerinin her biri kendi içinde eğitilip test edildi (internal). Ayrıca Pima'da eğitilen model, ortak öznitelikler alınarak DiaHealth'te doğrudan test edildi (external). NHANES, ABD'de yapılan genel bir anket verisidir; yaklaşık 8000 örnek içerir ve yalnız %4'ü pozitiftir.

### 11.4 Sonuçlar

NHANES (aşırı dengesiz veri) sonuçları (ekrandan, 02:40:00):

- Makalenin yaklaşımı: F1 = 0.00, duyarlılık (sensitivity) = 0.00. Standart yöntem bütün hastalara "sağlıklı" dedi; doğruluk %98 ama klinik değeri sıfır.
- Sunanın yöntemi (Sniper v6): F1 = 0.32, duyarlılık = 0.52; hastaların %52'sini yakaladı.

Aynı slayttaki F1 grafiğine göre sunanın yöntemi her senaryoda makalenin yaklaşımından yüksek F1 verdi: dış doğrulamada (Pima'dan DiaHealth'e) yaklaşık 0.15'e karşı 0.02, DiaHealth iç testinde yaklaşık 0.41'e karşı 0.09, NHANES'te yaklaşık 0.31'e karşı 0, Pima iç testinde yaklaşık 0.69'a karşı 0.63. Yanlış SMOTE'lu sızıntı testinde F1 yaklaşık 0.9'dur. <!-- BELİRSİZ: grafik değerleri çubuk yüksekliklerinden yaklaşık okunmuştur. --> Makalenin yaklaşımı bazı senaryolarda azınlık sınıfını hiç tahmin edemedi, çünkü kendi algoritmasının ürettiği eşik değerinin altında kalıyordu.

Dış doğrulamada başarılar beklendiği gibi düşüktür: tamamen farklı bir dağılıma sahip veri setinde test yapılmaktadır. Bu, aynı konuda olsa bile veri setlerinin farklılık gösterebileceğini kanıtlar; yine de sunanın yöntemi bir miktar genelleme yeteneği göstermiştir.

### 11.5 Soru-Cevap

**Soru (hoca):** Çapraz testi yaparken bir veri setindeki özniteliklerin tamamı diğerinde var mı, yoksa ortak olanlar üzerinden mi yapıyorsunuz?
**Cevap:** Bu veri setlerinde gerekli öznitelikler vardı, bu yüzden dış doğrulama yapılabildi. Her zaman bulunmaz; diğer özniteliklerden türetilerek kullanılabilir ama bunun doğruluğu sorgulanabilir. Anket verisinin beyana dayalı olması da güvenilirliğini sorgulatır. Makalede de farklı lokasyonlardan veri setlerinde başarının düşebileceği söylenmiştir.

Hoca bunun üzerine farklı popülasyonların kendi içlerinde farklı göstergeler taşıyabileceğini söyledi: hastalığa bakılsa da "hastalık yoktur, hasta vardır" denir. Bütün dünyaya tek bir model uydurmaya çalışmak, bütün popülasyonları kapsayan bir veri bir araya getirilmeden pek mümkün olmayabilir. Sunan, farklı ülkeler için diyabet veri setleri bulunduğunu ama özniteliklerinin çok farklı olduğunu belirtti; hoca bu durumda veri setlerinin birleştirilemeyeceğini söyledi.

## 12. Hocanın Kapanış Değerlendirmesi: Veri Sızıntısı

Hoca sunumların sonunda öğrencilerin makaleleri okurken veri sızıntısı (data leakage) konusundaki dikkatini takdir etti. Bu sorun gerçekten vardır ve yayınevleri ya da makaleleri inceleyen hakemler tarafından gözden kaçırılabilir.

> **Hocanın vurgusu:** Veri sızıntısı çok önemli bir konudur. Karşılaştırılabilir sonuçlar elde etmek ve başka makalelerle kıyaslamak istediğimizde, sanki o alanda her şey yapılmış ve %100 başarılara ulaşılmış gibi görünür; ama bu sonuçların pek de gerçekçi olmadığı ortaya çıkar.

## 13. Örnek Sorular

**Soru 1** (derste sözlü, 00:20:03): Beş modelli bir Voting Classifier'da bütün modelleri katmak yerine en başarılı üç modeli kullanmak bir çözüm olabilir mi?

> **Çözüm (derste verilen):** Sunanın denemelerinde beş ve dört modelli voting'de başarı düştü, en iyi kesinlik üç modelli (CatBoost, LightGBM, GradientBoosting) voting ile alındı. Zayıf modellerin oylamaya katılması topluluğun başarısını düşürebilir.

**Soru 2** (derste sözlü, 00:21:32): Bakiyesi sıfır olan çok sayıda müşteri olması churn'ün bir göstergesi midir?

> **Çözüm (derste verilen):** Gerçek hayatta ayrılacak müşteriler hesaplarını boşaltma eğilimindedir, ama bu veri setinde sıfır bakiyeli müşteriler arasında iki sınıf da vardı. Sıfır bakiye başka ürünlerin kullanılmasından da kaynaklanabilir; karar için kredi kartı kullanımı, vadeli mevduat ve yatırım araçları gibi diğer değişkenlere de bakılmalıdır.

**Soru 3** (derste sözlü, 01:03:30): Dengesiz bir veri setinde SMOTE ile veri çoğaltılırken önce bütün veri çoğaltılıp sonra train/test olarak mı bölünmeli, yoksa önce bölünüp yalnız eğitim verisi mi çoğaltılmalı?

> **Çözüm (derste verilen):** Doğrusu önce bölmek, test kümesini tamamen izole etmek ve SMOTE'u yalnız eğitim verisine uygulamaktır. Bölmeden önce uygulanırsa test örneklerinden türetilmiş sentetik örnekler eğitime girer; recall'un birden %100'e çıkması bu sızıntının işaretidir.

**Soru 4** (derste sözlü, 01:33:54): Reservoir sampling, dengesiz veride tek bir sınıfın baskın gelmesine karşı dayanıklı mıdır?

> **Çözüm (derste verilen):** Standart reservoir sampling her öğeye eşit olasılık verdiği için dengesizliği korur; veri %0.4'üne indirildiğinde azınlık sınıfından çok az örnek kalır ve model dayanıklı olmaz. Azınlık sınıfına ağırlık veren örnekleme gerekir; sunan bununla F1'i yaklaşık %20 artırdı.

**Soru 5** (derste sözlü, 01:37:26): TTC belirli bir eşiğin altındaysa her zaman çarpışma gerçekleşir mi?

> **Çözüm (derste verilen):** Hayır. Eşik yalnız riski gösterir; çarpışma olacağı anlamına gelmez.

**Soru 6** (derste sözlü ve ekrandan, 02:02:10): Test kümesine ait karışıklık matrisinde gerçek etiketi kötü huylu olan örneklerin 33'ü normal, 9'u kötü huylu tahmin edilmiştir. Bu sınıf için recall 0.76 olabilir mi?

> **Çözüm (derste verilen):** Hayır. Kötü huylu sınıfta $33 + 9 = 42$ örnek vardır ve recall $= TP/(TP+FN) = 9/42 \approx 0.21$'dir. İkinci matriste $18 + 24 = 42$ örnekten 18'i doğruysa recall $18/42 \approx 0.43$, yani %50'nin altındadır.
>
> **Çözüm (derste verilmedi):** Raporlanan 0.769 değeri, test kümesinde 114 normal örnek olduğu ve normal satırında 111 doğru ile 3 hatalı tahmin bulunduğu kabul edilirse doğruluğa eşittir: $(111+9)/156 \approx 0.769$. Bu da raporlanan recall'un büyük olasılıkla ağırlıklı ortalama recall olduğunu gösterir (python ile kontrol edildi).

**Soru 7** (derste sözlü, 01:47:29): Öznitelik vektörlerini PCA ile 768 boyuttan 64 boyuta indirgemek kaç katlık sıkıştırmadır ve amaç hız ise başka ne ölçülmelidir?

> **Çözüm (derste verilen):** $768/64 = 12$ kat sıkıştırma; kalan oran $64/768 \approx \%8.3$. Hoca, indirgeme sonrası bütün test kümesinde arama süresinin ne kadar kısaldığının da ölçülüp raporlanmasını önerdi.

**Soru 8** (derste sözlü, 02:43:06): İki veri seti arasında çapraz test yapılırken bir veri setindeki özniteliklerin tamamı diğerinde bulunmalı mıdır?

> **Çözüm (derste verilen):** Çapraz test ancak ortak öznitelikler üzerinden yapılabilir. Öznitelikler yoksa diğerlerinden türetilebilir ama bunun doğruluğu sorgulanabilir; öznitelikleri çok farklı veri setleri birleştirilemez.

## Dersin Toparlaması

Bu derste on öğrenci sunumu üzerinden veri madenciliği sürecinin pratikte nasıl kurulduğu ve nerelerde hata yapıldığı görüldü. Churn, kredi kartı dolandırıcılığı ve diyabet çalışmalarında ortak hata, SMOTE ya da rastgele çoğaltmanın train/test bölmesinden önce bütün veriye uygulanmasıydı; doğru sırayla tekrarlandığında skorların belirgin düştüğü gösterildi. Topluluk yöntemleri (bagging, boosting, stacking, voting) birçok sunumda en iyi sonucu verdi, ancak farklar küçük olabilir ve zayıf modellerin oylamaya katılması başarıyı düşürebilir. Naive Bayes'in bağımsızlık varsayımının bağımlı özniteliklerde zayıf kalması, karışıklık matrisinin raporlanan ölçütlerle tutarlılığının kontrolü, PCA dönüşümünün yalnız eğitim verisinden öğrenilmesi, etiketin girdilerden kesin bir kuralla üretilmesi sorunu, belirsizlik kalibrasyonu ve kavram kayması da sunumların öne çıkan konularıydı.

Hocanın kapanış mesajı, makalelerdeki yüksek başarıların veri sızıntısı nedeniyle gerçekçi olmayabileceği ve sonuçların karşılaştırılabilir olması için değerlendirme sürecinin doğru kurulması gerektiğiydi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
