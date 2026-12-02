# Ders 2 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci makale sunumları
  - Bu derste öğrenciler veri madenciliği uygulamalarını anlatan birer makaleyi sundu. Toplam on sunum yapıldı; konular metin madenciliği ve duygu analizi, sağlık verisi üzerinde sınıflandırma, az örnekle öğrenme, zaman serisi tahmini ve şehir verisi üzerinde kümeleme ile karar ağacıydı.
  - Hoca sunumların sonunda yöntem ve değerlendirme üzerine sorular sordu: veri setinin sınıf dağılımı, eğitim/test ayrımı, öznitelik önem sıralaması gibi.
- Belge düzeyinde duygu analizi için CNN-BiLSTM ve Doc2vec
  - Duygu analizi üç düzeyde yapılır: kelime düzeyi, cümle düzeyi ve belge düzeyi. Derin modeller kısa metinlerde başarılı olsa da uzun belgelerde zorlanır.
  - Önerilen modelde belgeler Doc2vec ile eşit uzunlukta vektörlerden oluşan bir matrise dönüştürülür (ekrandan, 00:20:00).
  - CNN aşamasında 2, 3, 4 ve 5 gram boyutlu dört farklı filtre kullanılır; her seferinde max-pooling ile boyut küçültülür, sonuçlara tekrar max-pooling uygulanıp BiLSTM'e girdi yapılır (ekrandan, 00:20:00). Evrişim katmanlarında ReLU kullanılır.
  - CNN metinden olabildiğince çok özellik çıkarmak için, BiLSTM kelimeler arasındaki kronolojik sırayı korumak için seçilmiştir (ekrandan, 00:15:00). Aşırı öğrenmeye karşı dropout ve L2, eğitimde SGD ve Adam ele alınmıştır. Çıkışta softmax ile negatif, pozitif ve nötr sınıfları verilir.
  - Sunulan doğruluklar: CNN %88, LSTM %85, BiLSTM %86,40, CNN-LSTM %90,13, CNN-BiLSTM %90,66. En iyi ayar L2 düzenlileştirme, 8 epoch, 32 batch ve Adam'dı.
  - Veri seti Fransızca yaklaşık 2003 haber metniydi (her biri ortalama 4000 kelime) ve elle etiketlenmişti. Sınıflar dengesizdi (nötr 1200, olumlu 474, olumsuz 282).
- Kolorektal kanser riskinin dört sınıflandırıcıyla tahmini
  - 800 kayıttan, %70'ten fazla eksik verisi olan 40 kayıt çıkarılmıştır; aykırı değer oluşturabilecek kayıtlar da atılarak 468 kişiye inilmiştir (194 hasta, 274 kontrol) (ekrandan, 00:30:00).
  - Ki-kare yöntemi öznitelik seçimi için kullanılmış ve öznitelikler 15'e indirilmiştir. Derste ki-kare sayısal veriyi kategorize etmek (ayrıklaştırma) için görülmüştü; burada öznitelik seçimi amacıyla kullanılmıştır.
  - Sınıflandırıcılar: J48 (WEKA'daki bilgi kazancı tabanlı karar ağacı), Naive Bayes, Random Forest ve çok katmanlı algılayıcı (MLP).
  - Ölçütler: $\text{Precision}=\frac{TP}{TP+FP}$, $\text{Sensitivity}=\frac{TP}{TP+FN}$, ROC ve $F=2\cdot\frac{\text{Precision}\cdot\text{Sensitivity}}{\text{Precision}+\text{Sensitivity}}$ (ekrandan, 00:35:00).
  - J48 en başarılı yöntem çıkmıştır (F ölçüsü 0,82). Diğerleri 0,70 civarındadır. En önemli öznitelik sigara kullanımıdır (ekrandan, 00:40:00).
- Canlı yayın izlenme sayısını etkileyen etkenlerin metin madenciliğiyle bulunması
  - Çerçeve yedi adımdır: veri toplama, ön işleme, öznitelik seçimi, performans değerlendirmesi, kavramsallaştırma, etken oluşturma, tartışma.
  - Ön işlemede temizleme, kök bulma ve bölütlemeden sonra terim-belge matrisi (TDM) TF-IDF ağırlıklarıyla kurulur: $\text{TF-IDF}=TF(t_i,d_j)\times\log\frac{N}{N(t_i)}$ (ekrandan, 00:50:00). Ardından [0,1] aralığında min-max normalizasyonu ve 5 katlı çapraz doğrulama yapılır.
  - Öznitelik seçimi için LASSO, SVM-RFE ve ki-kare kullanılmıştır. Yaklaşık 14.000 terimden SVM-RFE ve ki-kare 3.000 terim seçer, LASSO ise yalnız 2 terim bırakır.
  - Seçilen alt kümeler RBF çekirdekli SVM ile değerlendirilmiştir. En iyi geometrik ortalama (%64,76) ve F1 (%39,04) SVM-RFE alt kümesiyle elde edilmiştir (ekrandan, 00:55:00).
  - Seçilen terimler K-means (6 küme) ve LSA ile kavramlara ayrılmış, iki etken grubu çıkmıştır: oyun bakış açısı (oyun talimatı, oyun içeriği, karakterler) ve canlı yayın platformu (etkileşim, takdir, internet bağlantısı ve oyun süresi) (ekrandan, 01:00:00).
- Az örnekle öğrenme (few-shot learning) ve ALKN modeli
  - Az örnekle öğrenmede bir destek seti, bir sorgu seti ve N-way K-shot yapısı vardır: destek setinde N sınıfın her birinde K etiketli örnek bulunur (ekrandan, 01:10:00).
  - ALKN; kodlayıcı (CNN), bellek modülü ve kod çözücüden oluşur (ekrandan, 01:15:00). Bellek anahtar-değer çiftleri olarak tutulur. Doğru sınıflanan örnekler "ortak", yanlış sınıflananlar "zor" örnek sayılır ve bellek bu ayrıma göre güncellenir.
  - Kod çözücü, sorgunun özellik temsilini ve bellekteki K en yakın girdiyi birlikte kullanarak sınıf olasılığını verir.
  - Omniglot, Mini-ImageNet ve CUB veri setlerinde diğer az örnekle öğrenme modellerinden genelde daha başarılıdır. Sınıf sayısı arttıkça tüm modellerin başarımı düşer. Yarı denetimli deneylerde etiketli oran arttıkça başarım artar.
- Danmaku yorumları üzerinde sözlük tabanlı ve Naive Bayes ile duygu analizi
  - Duygu analizinin iki ana yaklaşımı vardır: sözlük (leksikon) tabanlı ve makine öğrenmesi tabanlı. Makalede ikisi birlikte (hibrit) kullanılmıştır.
  - Sözlükler polarite tabanlı (yalnız pozitif/negatif/nötr etiketi) ve derece tabanlı (sayısal değer) olarak ikiye ayrılır.
  - Makine öğrenmesi yaklaşımının kısıtları eğitim verisinin kalitesine bağlı olması, işlemci maliyeti ve kara kutu olmasıdır (ekrandan, 01:30:00).
  - Naive Bayes'te sıfır olasılıkları önlemek için Laplace düzeltmesi kullanılır.
  - Duygu değeri formülleri: olumsuzluk sözcükleri için $V_4=(-1)^{r_1}g_1+\dots+(-1)^{r_l}g_l$, derece zarfları için $V_6=\theta_1g_1+\dots+\theta_lg_l$ (ekrandan, 01:35:00).
- Suç eğiliminin zaman serisi modelleriyle tahmini
  - Üç ABD şehrinin 2003-2017 suç kayıtları kullanılmıştır. Toplamsal ayrıştırmada bir şehirde mevsimsellik yoktur; diğer ikisinde mevsimsellik ve düşen trend vardır (ekrandan, 01:45:00).
  - Ölçüt RMSE'dir; ayrıca tahmin ile gerçek değer arasındaki Spearman korelasyonuna bakılmıştır. Modeller Prophet, LSTM ve klasik yapay sinir ağıdır.
  - Eğitim penceresi 1-10 yıl arasında denenmiş ve 3 yıllık veri en iyi sonucu vermiştir. Zaman serisinde "veri ne kadar çoksa o kadar iyi" yaklaşımı her zaman doğru değildir.
  - Prophet ve LSTM en başarılı modeller olmuştur (ekrandan, 01:50:00).
- Kalp yetmezliği hastalarında sağkalım tahmini ve SMOTE
  - UCI'daki kalp yetmezliği klinik kayıt veri seti: 299 hasta, 13 klinik özellik (ekrandan, 02:00:00). Dokuz sınıflandırıcı karşılaştırılmıştır.
  - Sınıf dengesizliği için SMOTE kullanılmıştır: azınlık örneklerinin Öklid uzaklığına göre en yakın komşuları arasında sentetik örnek üretilir.
  - SMOTE ağaç tabanlı modellerin başarımını artırmış, regresyon ve istatistik tabanlı modellerinkini düşürmüştür. Random Forest ile seçilen 9 öznitelik ve SMOTE ile en iyi sonucu Extra Trees sınıflandırıcısı vermiştir (ekrandan, 02:05:00).
- Epidemiyolojik veriyle COVID-19 enfeksiyonu tahmini
  - 263.007 örnek, 10 öznitelik (yaş, cinsiyet ve sekiz klinik ikili öznitelik) ve PCR sonucu sınıf etiketi vardır (ekrandan, 02:20:00). Veride eksik değer yoktur, ama "belirtilmemiş" değerler 97-99 gibi kodlarla tutulur.
  - Naive Bayes, lojistik regresyon, karar ağacı, SVM ve yapay sinir ağı %80/%20 ayrımla karşılaştırılmıştır. En yüksek doğruluk karar ağacındadır (%94,99); kök düğüm yaştır ve 45 değerinden bölünür (ekrandan, 02:25:00).
- Kalp hastalığı tahmininde altı sınıflandırıcının karşılaştırılması
  - 1025 kayıt, 13 öznitelik. Eksik değerler sütun ortalamasıyla doldurulmuş, aykırı değerler IQR ve kutu grafiğiyle atılmış, dengesizlik SMOTE ile giderilmiştir.
  - 10 katlı çapraz doğrulamayla değerlendirilmiştir. Ölçütler doğruluk, duyarlılık, özgüllük, kappa, MCC, F ölçüsü, ROC ve PR eğrileridir. KNN, karar ağacı ve RF kappa ve MCC'de 1,000 değerine ulaşmıştır (ekrandan, 02:35:00).
- Şehir özellikleri ile ulaşım türü payı (modal split)
  - İki aşamalı yöntem kullanılmıştır: K-means ($K=3$, Öklid uzaklığı) ile şehirler özel araç, toplu taşıma ve bisiklet gruplarına ayrılır; ardından CART karar ağacıyla bu gruplar şehir değişkenlerinden sınıflandırılır (ekrandan, 02:45:00).
  - Sosyo-demografik ağaçta kökte saatlik kazanç (20 USD) vardır; sonra istihdam oranı ve yaşlı nüfus oranı gelir (ekrandan, 02:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sınıf dağılımına bakmadan başarı yorumlanmaz
  - COVID-19 sunumunda hoca, veride hasta ve hasta olmayan örneklerin oranını sordu. Dengesiz veri varsa doğruluk yanıltıcıdır; duyarlılık ve özgüllük değerleri önem kazanır.
  - Karar ağacının duyarlılığı 0,89 civarındayken modelin PCR'ı destekleyebileceğini söylemek hocaya göre fazla iddialıdır.
- Topluluk (ensemble) modellerinin kötü çıkması parametre ayarının yetersizliğine işaret edebilir
  - Kolorektal kanser çalışmasında Random Forest ve MLP'nin J48'den kötü çıkması, hocaya göre bu modellerin parametre optimizasyonuna yeterince emek harcanmamasından kaynaklanmış olabilir. Hocaya göre çalışma bu açıdan pek objektif görünmüyor.
- Ki-kare tablosu bir önem sıralamasıdır
  - Hoca, ki-kare değerleri yukarıdan aşağı azaldığı için tablonun en ayırt edici öznitelikten başlayan bir sıralama olduğunu belirtti.
- Doğrulama düzeni problemin zorluğunu etkiler
  - Hoca 10 katlı çapraz doğrulamayı eleştirdi. Ona göre veriyi beşe ya da üçe bölmek problemi zorlaştırır, ona bölmek ise kolaylaştırır.
- Veri setine erişim
  - Benzer bir çalışma yapılacaksa önce erişilebilir bir veri seti olup olmadığına bakılmalıdır.

## Kısa Tekrar Notları

- Duygu analizi düzeyleri: kelime, cümle, belge. Uzun belgelerde Doc2vec + CNN (özellik çıkarma) + BiLSTM (sıra bilgisi) birleşimi kullanılabilir.
- Precision $=TP/(TP+FP)$, duyarlılık (recall) $=TP/(TP+FN)$, F ölçüsü bu ikisinin harmonik ortalamasıdır.
- Ki-kare hem ayrıklaştırmada hem öznitelik seçiminde kullanılır.
- TF-IDF $=TF\times\log(N/N(t_i))$. Terim-belge matrisi, metin madenciliğinin temel girdisidir.
- LASSO sıfır olmayan katsayılı öznitelikleri tutar. SVM-RFE özyinelemeli olarak öznitelik eler. Ki-kare gözlenen ve beklenen frekansları karşılaştırır.
- N-way K-shot: N sınıf, sınıf başına K etiketli örnek.
- Duygu analizi için sözlükler polarite tabanlı ya da derece tabanlı olur. Naive Bayes'te Laplace düzeltmesi sıfır olasılığı önler.
- Zaman serisinde eğitim penceresinin uzunluğu bir hiperparametredir. RMSE ve Spearman korelasyonu kullanılabilir.
- SMOTE, azınlık sınıfı için en yakın komşular arasında sentetik örnek üretir. Ağaç tabanlı modellere yararı daha belirgindir.
- Dengesiz veride doğruluk tek başına yeterli değildir; duyarlılık ve özgüllük raporlanmalıdır.
- K-means ile grup etiketi üretip CART ile bu grupları açıklamak, iki aşamalı bir veri madenciliği düzenidir.

## Detaylı Açıklamalar

- Belge düzeyi duygu analizi
  - Kısa metinlerde tek bir CNN ya da LSTM yeterli olabilir, ama uzun belgelerde bağlam kaybolur. Önerilen modelde Doc2vec belgeyi sabit boyutlu vektörlerle temsil eder. Farklı n-gram boyutlu filtreler farklı uzunlukta kelime öbeklerini yakalar, max-pooling en güçlü yanıtları tutar. BiLSTM bu özellik dizisini iki yönde okuyarak sıra bağımlılıklarını öğrenir. Sunumda modelin LSTM'deki unutma kapısına (forget gate) "delete gate" dediği belirtildi. Sunan öğrenci, makaledeki önceki çalışmalar tablosunda bir modelin (%90,8) önerilen modelden yüksek göründüğünü de not etti.
  - <!-- BELİRSİZ: Sınıf sayıları (1200+474+282=1956) toplam 2003 belgeyle tutmuyor; eğitim/doğrulama/test ayrımı 1502/375/126 olarak söylendi. Değerler altyazıdan alındı, kareden doğrulanmadı. -->
- Sağlık verisinde sınıflandırma çalışmalarının ortak noktaları
  - Üç sağlık sunumunda (kolorektal kanser, kalp yetmezliği, kalp hastalığı) aynı akış görüldü: eksik ve aykırı değerlerin temizlenmesi, öznitelik seçimi (ki-kare, Random Forest öznitelik önemi), dengesizlik için SMOTE, birden çok sınıflandırıcının karşılaştırılması ve precision, recall, F1, ROC ile değerlendirme. Hoca bu sunumlarda veri setinin dengesi, doğrulama düzeni ve parametre ayarı gibi deney tasarımı konularını sorguladı.
  - Kalp yetmezliği verisinde en önemli öznitelik takip süresi çıkmıştır. Sunan öğrenciye göre bu süre yaklaşık 200 günlük takip dönemidir ve ölüm oranıyla güçlü biçimde ilişkilidir.
- Metin madenciliği ile etken keşfi
  - Canlı yayın çalışmasında yorumlardan TF-IDF ile TDM kurulmuş, öznitelik seçimiyle önemli terimler bulunmuş, bu terimler K-means ve LSA ile kavram gruplarına ayrılmıştır. Böylece "izlenmeyi hangi etkenler artırıyor" sorusuna yorumlanabilir bir yanıt elde edilmiştir. Veri dengesizdir: yayınların %14'ü popüler, %86'sı popüler değildir (ekrandan, 00:50:00). Bu yüzden değerlendirmede genel doğruluk yerine geometrik ortalama ve F1 öne çıkar.
- Zaman serisi tahmini
  - Suç verisi önce trend, mevsimsellik ve rastgele bileşene ayrılmıştır. Prophet'in büyük ölçüde otomatik olduğu, tek ayarlanan parametrenin trend esnekliğini belirleyen değişim noktası ön ölçeği (changepoint prior scale, en iyi 0,8) olduğu anlatıldı. LSTM için epoch, katman ve nöron sayısı ayarlanmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
