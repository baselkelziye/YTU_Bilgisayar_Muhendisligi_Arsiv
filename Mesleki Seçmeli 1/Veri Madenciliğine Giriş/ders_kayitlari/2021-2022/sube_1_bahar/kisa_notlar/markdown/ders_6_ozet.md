# Ders 6 Çalışma Özeti

## Genel Konular

- Dersin yapısı: dönem projesi sunumları
  - Ders baştan sona öğrenci gruplarının veri madenciliği proje sunumlarıyla geçti; hoca yeni konu anlatmadı. Her sunumdan sonra yöntem seçimi, değerlendirme ölçütü ve veri dengesi üzerine sorular sordu.
  - Sunumlarda dersin bütün başlıkları uygulamada görüldü: veri ön işleme (eksik değer, aykırı değer, kodlama, normalizasyon, ayrıklaştırma), boyut indirgeme (PCA), sınıflandırma, regresyon, kümeleme, birliktelik temelli öneri ve değerlendirme ölçütleri.
- Tablo verisiyle ikili sınıflandırma projeleri (sağlık verileri)
  - Kalp hastalığı tahmini: yaklaşık 70 bin kayıtlık veri, %80 eğitim / %20 test; logistic regression, karar ağacı, random forest ve SVM karşılaştırıldı. Hedef sütunu (`cardio`) iki sınıfta yaklaşık 35 bin örnekle dengeliydi; `smoke` ve `alco` sütunlarında 1 değeri çok azdı (ekrandan, 00:05:00). SVM en başarılı ama en yavaş, logistic regression en hızlı modeldi.
  - Göğüs kanseri tahmini: scikit-learn'deki 569 örnek, 30 öznitelikli veri seti. Yapay sinir ağında gizli katmanlarda ReLU, çıkışta sigmoid, Adam optimizasyonu ve binary cross-entropy kaybı kullanıldı. Erken durdurma (early stopping, patience 15) aşırı öğrenmeyi önleyerek başarıyı %91'den %95'e çıkardı; dropout ile %93, GridSearchCV ile %96 elde edildi.
  - Diyabet sınıflandırması: 22 sütunlu sağlık göstergeleri anketi; tekrarlayan kayıtlar silindi, azınlık sınıfı oversampling ile çoğaltıldı, StandardScaler ile normalize edildi. Sekiz algoritma içinde random forest en yüksek (yaklaşık %94,5), Gaussian Naive Bayes en düşük doğruluğu verdi (ekrandan, 00:45:00).
  - Hasta hayatta kalma tahmini: yaklaşık 90 bin hasta, 85'e yakın öznitelik. Eksik değerler sınıfa göre ayrı ortalamayla dolduruldu (ekrandan, 01:20:00); korelasyon eşiğiyle öznitelik seçimi denendi, en iyi sonuç bütün özniteliklerle alındı. SVM, logistic regression ve SGD içinde logistic regression en iyisiydi.
  - Kişisel göstergelerle kalp hastalığı: 18 sütunlu anket verisi (ekrandan, 01:45:00), %91'e %9 dengesizlik. Over- ve undersampling birlikte kullanıldı ve karar eşiği 0,5'in altına çekildi; 10 tahminleyici ile 4 veri dönüşümü (varsayılan, aykırı değer silme, PCA, ikisi birden) karşılaştırıldı (ekrandan, 01:50:00).
  - Parkinson sınıflandırma ve kümeleme: ses kayıtlarından çıkarılmış 46 öznitelik; k-NN, random forest, karar ağacı ve Naive Bayes ile k-means ve hiyerarşik kümeleme denendi.
- Çok sınıflı sınıflandırma ve kümeleme
  - Obezite düzeyi: 17 sütun, 2111 satır. Yaşam tarzının etkisini görmek için boy, kilo ve BMI sütunları çıkarıldı (BMI zaten $\text{kilo}/\text{boy}^2$ ile hesaplandığı için hedefle çok yüksek korelasyonluydu). Evet/hayır sütunları 0/1, ulaşım türü one-hot kodlandı; PCA'da 5 bileşen varyansın yaklaşık %80'ini taşıdı.
  - Naive Bayes karışıklık matrisinden doğruluk $224/633 \approx 0{,}35$ çıkar (ekrandan, 01:10:00). Sınıflandırmada ağaç tabanlı yöntemler, kümelemede k-means daha iyi sonuç verdi.
  - Stres düzeyi (5 sınıf): sentetik olduğu sonradan anlaşılan uyku verisi. Random forest'ta 1-50 ağaç, k-NN'de 1-50 komşu denendi; en iyi değerler 37 ağaç ve 27 komşu. Doğruluklar: RF 0,97, k-NN 0,77, Naive Bayes 0,99.
  - Futbolcu bonservis aralığı: 110 öznitelikten 16'sı seçildi, kaleciler ve eksik kayıtlar çıkarıldı, değerler 0-1 aralığına çekildi. Orijinal, PCA uygulanmış ve normalize edilmiş üç veri setinde k-NN doğrulukları %75, %40 ve %72 (ekrandan, 02:05:00); en iyi model orijinal veride random forest (%94).
- Dengesiz veri üzerinde metin kümeleme
  - Dört etiketli yaklaşık 2700 blog yazısı: 1200, 800, 550 ve 150 yazı. Ön işleme: tokenization, boşluk ve noktalama temizliği, küçük harf, stop word çıkarma, lemmatization (kısaltmaları bozmaması için stemming yerine). Sözlük, TF-IDF puanı en yüksek 300 terimden kuruldu.
  - k-means (3, 4, 5 küme) ve BIRCH (eşik 0,3, 0,5, 0,7) karşılaştırıldı. k-means merkezlerinin transpozu alınarak her terimin kümelere etkisi incelendi. Beş kümeli k-means veride gizli kalan beşinci bir "web" kümesini ortaya çıkardı.
- Regresyon projeleri
  - Ev kirası tahmini: beş ilçe için ayrı modeller; linear regression, k-NN regresyonu (k = 10) ve random forest (100 ağaç, max_features = 3). $R^2$, MSE ve MAE ile ölçüldü (ekrandan, 00:35:00); ortalamada linear regression en iyisiydi.
  - Market fiyat tahmini ve ürün önerisi: yalnız tarih özniteliğiyle fiyat tahmini (linear regression, random forest, SVR, gradient boosting). Az veri yüzünden aşırı öğrenme oldu: gradient boosting test skoru 1,0, random forest 0,9936 (ekrandan, 01:40:00). Öneri, aynı fişte birlikte alınan ürünlerden üretildi.
- Diğer projeler
  - Öte gezegen tespiti: Kepler teleskobunun ışık akısı (flux) ölçümleri; yaklaşık 3200 sütun, yaklaşık 5000 yıldız ve bunlardan yalnız 37'si gezegenli. Transit fotometri yönteminde gezegen yıldızın önünden geçerken yıldızın parlaklığı biraz düşer (ekrandan, 00:50:00). PCA ve SMOTE kullanıldı ama ROC eğrisi altında kalan alan (AUC) Naive Bayes'te 0,5, random forest'ta 0,42 çıktı (ekrandan, 00:55:00).
  - Karar ağacıyla kalp hastalığı: 14 öznitelikli klasik veri; sürekli değerler 10-12 kategoriye ayrıklaştırıldı, her düğümde Gini indeksi en düşük öznitelikle bölen özyinelemeli bir ağaç yazıldı.
  - Geri dönüşüm görüntüleri (cam, kağıt, plastik; 1577 görüntü): ResNet50 testte %86, DenseNet121 %75 doğruluk verdi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Beklenmedik korelasyon veriyi sorgulatmalı
  - Sigaranın kalp hastalığıyla ters korelasyon göstermesi anlamlı değildir. Veride bir sorun ya da karıştırıcı bir etken (örneğin sigara içenlerin daha genç olması) olabilir; veri incelenmelidir.
  - Çok yüksek doğruluk da bir uyarı işaretidir: stres veri setinde neredeyse kusursuz sonuçlar verinin sentetik olduğunu gösterdi.
- Dengesiz veride doğruluk (accuracy) yanıltıcıdır
  - Azınlık sınıfı %9 iken modelin doğruluğu %90 olabilir ama azınlığı yakalayamaz. Recall, precision ve F1 birlikte incelenmelidir ("accuracy'ye kanmamak lazım").
  - Sınıf dağılımı her sunumda verilmelidir; hoca neredeyse her grupta sınıfların oranını sordu.
- Dengeleme yöntemleri karşılaştırılmalı
  - Yalnız oversampling yerine SMOTE ve undersampling de denenip performans farkı raporlanmalıdır.
  - Az sayıda pozitif örnekten sentetik veri üretmek dengesizliği gerçekten çözmez.
- Adil karşılaştırma
  - Hiperparametre araması yalnız bir modele yapılıp diğerleri varsayılan ayarlarla bırakılırsa karşılaştırma eşit olmaz.
  - Eğitim süresi de modeller arasında bir seçim ölçütüdür.
- Problem tanımı ve veri yapısı
  - Etiketi zaten olan bir veride amaç açıkça söylenmelidir: etiketlere göre yapılan iş sınıflandırmadır, etiketsiz gruplama kümelemedir.
  - Hedef değişken net tanımlanmalıdır (örneğin ölüm tahmininde hangi süre içinde?).
  - Tarihe bağlı fiyat verisi bir zaman serisi problemidir; zaman serisi yöntemleri denenebilir.
  - Öneri sisteminin başarısı bile ölçülebilir: verinin bir kısmı saklanır ve önerilen ürünlerin gerçekten birlikte alınıp alınmadığına bakılır.
  - Her alanda yüksek başarı elde edilemez; az etiketli verilerde istatistiksel yöntemler öne çıkabilir.

## Kısa Tekrar Notları

- Dengesiz veride önce sınıf oranına bak; doğruluk yerine recall, precision, F1 ve ROC-AUC kullan.
- Dengeleme: oversampling, undersampling, SMOTE, karar eşiğini düşürmek. Örnekleme yalnız eğitim verisine uygulanır.
- F1, precision ile recall'un harmonik ortalamasıdır: $F_1 = \dfrac{2PR}{P+R}$. Örneğin $P = 0{,}31$, $R = 0{,}55$ için $F_1 \approx 0{,}40$.
- PCA bazen başarıyı düşürür: varyansı yüksek bileşenler sınıfı ayıran bilgiyi taşımayabilir.
- Hedefle doğrudan formül ilişkisi olan sütunlar (BMI ve boy/kilo gibi) modelden çıkarılmalı ya da bilinçli kullanılmalıdır.
- Kategorik veri: sıralı değilse one-hot, ikiliyse 0/1 kodlama.
- Lemmatization kısaltmaları ve teknik terimleri stemming'den daha iyi korur.
- BIRCH bir CF (clustering feature) ağacı kurar; eşik (threshold) küçükse daha çok, daha küçük alt küme oluşur.
- Az örnekle test skorunun 1,0 çıkması aşırı öğrenme ya da tek özniteliğe dayanan kolay bir problem işaretidir.
- Çok yüksek başarıyı da sorgula; sentetik ya da sızıntılı veri olabilir.

## Detaylı Açıklamalar

- Değerlendirme ölçütleri ve dengesizlik. Ders boyunca en çok tekrar eden konu buydu. Kişisel göstergelerle kalp hastalığı projesinde başlangıç doğrulukları 0,89-0,92 iken başlangıç F1 değerleri yalnız 0,15-0,20 idi. Örnekleme ve eşik kaydırma sonrasında F1 yaklaşık 0,40'a çıktı (logistic regression: recall 0,55, precision 0,31; LightGBM: recall 0,54, precision 0,33). Ekrandaki F1 değerleri $2PR/(P+R)$ ile kontrol edildi: 0,397, 0,401, 0,405 ve 0,410 (ekrandan, 01:55:00). Grup, aralarında anlamlı fark olmayan modelleri t-testi ile belirledi. Öte gezegen projesinde ise yalnız 37 pozitif örnek vardı. SMOTE ile sentetik örnek üretilse de modeller rastgele tahmin düzeyinde kaldı (AUC 0,5) ya da altına düştü (AUC 0,42). Hocaya göre bu tür alanlarda istatistiksel yaklaşımlar, ek görüntü verisi ya da daha büyük gözlem verisi gerekir.
- Ön işleme seçimleri. Gruplar float sütunları tam sayıya çevirdi, tekrarlayan kayıtları sildi, eksik değerleri kontrol etti. Bir grup eksik değerleri sınıf etiketine göre ayrı ortalamalarla doldurdu. Aykırı değerler IQR ile bulundu. Metin projesinde TF-IDF ile 300 terimlik sözlük kuruldu ve tokenlar sayısal kimliklere çevrildi, çünkü modeller sayılarla dizgilerden daha hızlı çalışır. Sözlük 150 ya da 600 terime çıkarıldığında en küçük kümeyi ifade edemeyen terimlerin oranı yine yaklaşık üçte bir kaldı.
- Öznitelik çıkarma ve boyut indirgeme. Obezite projesinde PCA ile 5 bileşen, öznitelik önemiyle 4 sütun (NCP, CH2O, FAF, TUE) seçildi. Futbolcu ve obezite projelerinde PCA uygulanan veri başarıyı düşürdü; gruplar bunu sınıfı ayıran özniteliklerin bileşenlere taşınmamasına bağladı.
- Model karşılaştırmaları. Tablo verilerinde random forest çoğu projede en yüksek doğruluğu verdi; Naive Bayes en hızlı ama genelde en düşük sonucu verdi. İstisna, ayrık ve sentetik stres verisiydi. Diyabet projesinde k-NN'in eğitimi kısa, test aşaması ise yavaştı (566 saniye). Görüntü projesinde ResNet50 (atlama bağlantılarıyla 50 katmanlı evrişimli ağ) DenseNet121'den belirgin biçimde iyiydi; hoca farkın modellerin önceden eğitildiği veri setlerinden kaynaklanabileceğini söyledi.
- Kümeleme ve gizli yapı. Metin kümeleme projesi kümelemenin sınıflandırmadan farkını iyi gösterdi. Etiket sayısı 4 iken beş kümeli k-means daha iyi ayrıldı, çünkü Python ile JavaScript arasında web çatılarını konu alan bir alt küme vardı. "source", "branch" gibi terimler birden çok etikette geçtiği için bir etiketin yazıları başka kümelere dağıldı. BIRCH'te eşik 0,5 iken sonuç dört kümeli k-means'e benzedi; 0,7'de ağaç çok dallandı ve fazla karmaşıklaştı.
- Karar ağacının elle kurulması. Bir grup, sürekli değerleri aralıklara bölüp (ayrıklaştırma) her adımda Gini indeksi en düşük özniteliği seçen özyinelemeli bir ağaç yazdı. Bir yaprağa ulaşılamazsa olası dallardaki sınıf oranlarından bir olasılık döndürüldü. Hoca başarı ölçümünün eksik kaldığını belirtti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
