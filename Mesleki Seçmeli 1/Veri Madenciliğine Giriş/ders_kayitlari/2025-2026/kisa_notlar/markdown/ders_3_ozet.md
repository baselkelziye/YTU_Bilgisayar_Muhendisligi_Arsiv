# Ders 3 Çalışma Özeti

## Genel Konular

- Dönem projesi sunumları: sınıflandırma ve kümeleme uygulamaları
  - Bu derste öğrenciler, kendi seçtikleri veri setleri üzerinde yaptıkları veri madenciliği projelerini sundu. Her projede aynı akış izlendi: keşifsel veri analizi (EDA), ön işleme, özellik seçimi, en az üç sınıflandırma algoritması ve en az üç kümeleme algoritması, sonuçların karşılaştırılması.
  - Veri setleri çoğunlukla sağlık alanındandı (meme kanseri proteomik verisi, akciğer ameliyatı sonrası sağkalım, Parkinson ses kayıtları, fare beyin protein ifadesi, kronik böbrek hastalığı, glioma derecesi, kalp yetmezliği). Bunların dışında sigorta çapraz satış, şirket iflas tahmini, gök cismi sınıflandırması (galaksi, yıldız, kuasar), öğrenci başarı durumu ve çelik levha hata türü veri setleri de kullanıldı.
  - Hoca her sunumdan sonra yöntem seçimiyle ilgili geri bildirim verdi. Bu geri bildirimler dersin asıl öğretici kısmıdır.
- Keşifsel veri analizi ve ön işleme adımları
  - Eksik değerler: satır/sütun silme, ortalama/medyan/mod ile doldurma, KNN imputer ile en yakın komşulardan doldurma. Bir projede %50'den fazla eksik değeri olan sütunlar atıldı, kalanlar 5 komşuyla dolduruldu.
  - Aykırı değerler: IQR (Q1, Q3 ve 1,5 IQR sınırları), Z-skoru, çok değişkenli yöntem olarak LOF (Local Outlier Factor). Aykırı değeri silmek yerine kırpma (alt/üst sınıra çekme) ya da log dönüşümü uygulandı.
  - Ölçekleme: ondalık ölçekleme (decimal scaling), min-max normalizasyonu ve Z-skoru standardizasyonu karşılaştırıldı. Aykırı değeri çok olan verilerde standardizasyon tercih edildi.
  - Kategorik dönüşüm: evet/hayır sütunları 0/1'e, nominal sütunlar label encoding ya da one-hot encoding ile sayıya çevrildi.
- Özellik seçimi ve önem analizi
  - Karşılıklı bilgi (mutual information), Random Forest özellik önemi, ANOVA F-skoru, Fisher skoru ve entropi tabanlı yaklaşım kullanıldı.
  - İki farklı yöntemin aynı özellikleri öne çıkarması, seçimin güvenilirliğini artıran bir işaret olarak yorumlandı.
  - Korelasyon ısı haritası ile birbirine benzer bilgi taşıyan özellikler ve hedefle ilişki incelendi.
- Sınıf dengesizliği
  - Dengesiz veride doğruluk (accuracy) yanıltıcıdır: %85'i "hayatta" olan bir veride herkese "hayatta" diyen model %85 doğruluk alır ama hiçbir şey öğrenmemiştir (ekrandan, 00:20:00).
  - Çözümler: SMOTE (azınlık sınıfından sentetik örnek üretme), ADASYN, alt örnekleme (undersampling), `class_weight='balanced'`. SMOTE yalnız eğitim verisine uygulanmalıdır.
  - Değerlendirmede recall, F1, makro F1, ROC-AUC ve PR eğrisi kullanıldı.
- Sınıflandırma algoritmaları
  - Lojistik regresyon, k-NN, SVM (RBF çekirdeği), karar ağacı, Naive Bayes, Random Forest, Gradient Boosting, XGBoost.
  - Değerlendirme: tabakalı (stratified) eğitim/test ayırma, 5 katlı çapraz doğrulama, GridSearchCV ile hiperparametre arama, karışıklık matrisi.
- Kümeleme algoritmaları
  - K-Means (dirsek yöntemiyle K seçimi), hiyerarşik/aglomeratif kümeleme (Ward bağlantısı, dendrogram), DBSCAN ve HDBSCAN, GMM ve Bayesian GMM. Bir projede yarı denetimli Label Spreading de denendi.
  - İç metrikler: Silhouette, Davies-Bouldin. Dış metrikler: ARI, NMI, kümeleri sınıflarla eşleyerek hesaplanan doğruluk.

## Hocanın Özellikle Vurguladığı Kısımlar

- Etiket biliniyorsa kümelemeyi de sınıflandırma metrikleriyle değerlendirin
  - Kümeleme etiket kullanmadan yapılsa da proje veri setlerinde sınıf etiketi zaten var. Kümeler sınıflarla eşlendikten sonra F1, karışıklık matrisi gibi metrikler çıkarılabilir. Silhouette gibi iç metrikler asıl olarak etiket hiç yokken kullanılır.
- Sınıf sayısı belliyse küme sayısı da ona göre seçilmeli
  - İki sınıflı bir problemde yüzlerce küme üretmek anlamlı değildir. Kümelere etiket atanacağı için veri sınıf sayısı kadar kümeye bölünmelidir. Model daha fazla küme üretirse kümeleri çoğunluk oylamasıyla sınıflara bağlamak doğru bir yoldur.
- Dengesiz veride modelleri doğrulukla değil F1 ile karşılaştırın
  - Bir sunumda modeller yalnız doğruluk grafiğiyle karşılaştırılmıştı. Hoca, veri dengesizken karşılaştırmanın F1 skoru üzerinden yapılması gerektiğini söyledi.
- Etiket bilgisi taşıyan özellik girdi olarak kullanılmamalı
  - Parkinson verisindeki hastalık derecesi skoru gibi uzmanın verdiği ve sınıfla çok güçlü ilişkili bir değişken girdiye konursa model hile yapmış olur (veri sızıntısı).
- Az veride holdout yerine k katlı çapraz doğrulama
  - Verinin yalnız %25'ini test için ayırmak yerine k katlı çapraz doğrulama yapılırsa verinin tamamı bir kez test kümesine girer.
- Birden fazla veri kaynağı varsa birleştirme ya da topluluk (ensemble)
  - Aynı hastaya ait klinik, genetik ve protein verileri hasta kimliğiyle birleştirilebilir. Ya da her kaynak için ayrı model kurulup sonuçlar çoğunluk oylamasıyla birleştirilebilir.
- Başarı çok yüksekse özellik azaltmayı deneyin, problemi zorlaştırın
  - Önem sırasına göre daha az özellikle aynı başarı elde ediliyorsa fazla özelliğe gerek yoktur. Sonuç %100 çıkıyorsa silinen aykırı değerleri geri koyup denemek iyi bir kontroldür.
- Kümeleme başarısı sınıflandırmaya çok yakınsa şüphelenin
  - Denetimsiz öğrenmenin başarısı doğal olarak daha düşük çıkar. K-Means'in sınıflandırmayla neredeyse aynı doğruluğu vermesi "mucize gibi" olarak yorumlandı ve sorgulandı.

## Kısa Tekrar Notları

- Proje akışı: EDA, eksik değer, aykırı değer, ölçekleme, özellik seçimi, sınıflandırma, kümeleme, karşılaştırma.
- Medikal ve finansal verilerde aykırı değer çoğu zaman bilgi taşır (ağır hasta, iflas eden şirket, kusurlu levha). Silmek yerine kırpma, log dönüşümü ya da standardizasyon tercih edilebilir.
- Standardizasyon: ortalama 0, standart sapma 1. Aykırı değer çok olduğunda min-max normalizasyonundan daha az etkilenir.
- SMOTE, imputation, ölçekleme ve encoding yalnız eğitim verisi üzerinde `fit` edilir. Test verisi yalnız dönüştürülür. Aksi halde veri sızıntısı olur.
- `Pipeline` ile `GridSearchCV` birlikte kullanılırsa ölçekleyici her katmanın yalnız eğitim kısmına `fit` edilir.
- Recall $= TP/(TP+FN)$: gerçek pozitiflerin kaçının yakalandığı. Hastalık ve iflas tahmininde en kritik metrik budur.
- Precision: pozitif denenlerin kaçının gerçekten pozitif olduğu.
- Makro ortalama sınıflara eşit ağırlık verir. Ağırlıklı ortalama sınıfları örnek sayısıyla ağırlıklandırır.
- Dengesiz veride ROC-AUC iyimser kalabilir. PR eğrisi azınlık sınıfındaki başarıyı daha iyi gösterir.
- DBSCAN yüksek boyutta (boyut laneti) zorlanır ve çok sayıda gürültü noktası ya da gereksiz küme üretebilir. HDBSCAN aynı verilerde daha iyi sonuç verebilir.
- Bayesian GMM'e yalnız en fazla küme sayısı verilir. Model gereken küme sayısını kendisi bulmaya çalışır.
- Kümeleme sonucu sınıflarla eşleştirilirken çoğunluk oylaması ya da Macar algoritması (doğrusal atama) kullanılır.

## Detaylı Açıklamalar

- **Sınıf dengesizliği ve doğruluğun yanıltıcılığı.** Akciğer ameliyatı verisinde 470 hastanın 400'ü hayatta kalmış, 70'i hayatını kaybetmişti (oran yaklaşık 5,7). Herkese "hayatta" diyen bir model %85 doğruluk alır (ekrandan, 00:20:00). Benzer şekilde iflas verisinde iflas edenler yalnız %3,2 idi ve model %97 doğrulukla neredeyse hiçbir iflası bulamıyordu. Bu yüzden projelerde recall, F1, makro F1 ve ROC-AUC/PR eğrisi kullanıldı. SMOTE, azınlık sınıfındaki örneklerin en yakın komşuları arasında interpolasyon yaparak gerçeğe yakın yeni noktalar üretir. Bu projede 470 örnek 800'e çıktı (330 sentetik, sınıflar 400/400). SMOTE yalnız eğitim verisine uygulandı, test seti gerçek dağılımında bırakıldı (ekrandan, 00:25:00).
- **Dengesizlikle başa çıkma stratejilerinin karşılaştırılması.** Öğrenci durumu (mezun / terk / kayıtlı) projesinde Random Forest üzerinde üç strateji denendi (ekrandan, 02:20:00):

  | Strateji | Eğitim boyutu | Kayıtlı F1 | Makro F1 | Doğruluk |
  |---|---|---|---|---|
  | `class_weight=balanced` | 3.096 | 0,4111 | 0,7004 | 0,7922 |
  | SMOTE | 4.638 | 0,4977 | 0,7316 | 0,7997 |
  | Alt örnekleme | 1.668 | 0,5762 | 0,7408 | 0,7726 |

  Alt örnekleme en yüksek makro F1'i verdi, ancak yaklaşık 1.428 gerçek "mezun" kaydı silindi. Bu, genelleme kararlılığını bozabilir. Strateji seçimi, gerçek veriyi korumanın mı azınlık sınıfını iyileştirmenin mi daha önemli olduğuna bağlıdır.
- **Veri sızıntısını önleme.** Böbrek hastalığı projesinde eksik değerler eğitim setinde sınıf bazlı ortalama/mod ile, test setinde ise eğitimden hesaplanan global ortalama/mod ile dolduruldu. Çünkü test örneğinin etiketine bakarak doldurmak modele bilgi sızdırır (ekrandan, 01:35:00). Aynı projede `Pipeline` ve `GridSearchCV` birlikte kullanıldı: StandardScaler her çapraz doğrulama katmanının yalnız eğitim kısmına `fit` edildi. Arama uzayları şunlardı: Random Forest için `n_estimators` [50, 100], `max_depth` [3, 5, 7], `min_samples_split` [2, 5]; SVM için `C` [0.1, 1, 10], `gamma` [scale, auto, 0.01], `kernel` [rbf, linear]; k-NN için `n_neighbors` [3, 5, 7, 9], `weights` [uniform, distance], `metric` [euclidean, manhattan]. Puanlama metriği `f1_weighted` idi (ekrandan, 01:40:00).
- **Özellik seçimi.** Karşılıklı bilgi, bir değişkeni bildiğimizde hedef hakkındaki belirsizliğin ne kadar azaldığını ölçer ve doğrusal olmayan ilişkileri de yakalar. Random Forest önemi ise modelin tahmin yaparken hangi değişkene en çok başvurduğunu gösterir. Gök cismi projesinde Fisher skoru (sınıf ortalamaları arasındaki farkın varyansların toplamına bölümü) ve entropi tabanlı yaklaşım birlikte kullanıldı. İkisi de konum özelliklerini (alfa, delta) en alta koydu, bu yüzden 8 özellikten 6'sı seçildi. Parkinson projesinde 40 örneklik veri için 26 özellik yerine karşılıklı bilgiyle en iyi 3 özellik seçildi (boyut lanetinden kaçınmak için).
- **Kümelemenin değerlendirilmesi.** Kümeleme etiket görmeden yalnız özellik benzerliğine baktığı için sınıflar birbirine karışıyorsa (PCA uzayında örtüşme) başarı düşük çıkar. Fare protein verisinde sınıflandırma %99'un üzerindeydi, en iyi kümeleme (GMM) ise %31'de kaldı (ekrandan, 01:05:00). Silhouette, bir noktanın kendi kümesine yakınlığını diğer kümelere uzaklığıyla karşılaştırır ve $-1$ ile $1$ arasında değer alır. $1$'e yakınsa kümeler iyi ayrışmıştır. İflas projesinde hiyerarşik Ward yöntemi Silhouette 0,945 ile öne çıktı (ekrandan, 01:30:00). Etiket varsa ARI, NMI ve kümeleri sınıflarla eşleyerek hesaplanan doğruluk kullanılır. Parkinson projesinde bu eşleme `scipy.optimize.linear_sum_assignment` (Macar algoritması) ile yapıldı (ekrandan, 00:40:00).
- **Örnek karışıklık matrisi okuma.** Sigorta projesinde Random Forest için matris şöyleydi: gerçek 0 → tahmin 0: 59571, tahmin 1: 7309; gerçek 1 → tahmin 0: 5422, tahmin 1: 3920 (ekrandan, 00:50:00). Buradan doğruluk $\approx 0{,}833$, precision $= 3920/(3920+7309) \approx 0{,}349$, recall $= 3920/(3920+5422) \approx 0{,}420$, F1 $\approx 0{,}381$ çıkar. Ekrandaki değerlerle aynıdır (python ile kontrol edildi). Yüksek doğruluğa rağmen pozitif sınıf zayıf yakalanmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
