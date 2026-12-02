# Ders 2 Genişletilmiş Notu: Öğrenci Makale Sunumları I: Veri Madenciliği Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Belge Düzeyinde Duygu Analizi: CNN-BiLSTM ve Doc2vec
- 3. Kolorektal Kanser Riskinin Dört Sınıflandırıcıyla Tahmini
- 4. Canlı Yayın İzlenmesini Etkileyen Etkenlerin Metin Madenciliğiyle Bulunması
- 5. Az Örnekle Öğrenme ve ALKN Modeli
- 6. Danmaku Yorumlarında Sözlük Tabanlı ve Naive Bayes ile Duygu Analizi
- 7. Suç Eğiliminin Zaman Serisi Modelleriyle Tahmini
- 8. Kalp Yetmezliği Hastalarında Sağkalım Tahmini ve SMOTE
- 9. Epidemiyolojik Veriyle COVID-19 Enfeksiyonu Tahmini
- 10. Kalp Hastalığı Tahmininde Altı Sınıflandırıcının Karşılaştırılması
- 11. Şehir Özellikleri ile Ulaşım Türü Payı: K-means ve CART
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Bu ders tamamen öğrencilerin makale sunumlarına ayrıldı. Her öğrenci veri madenciliği tekniklerinin kullanıldığı bir makaleyi yaklaşık 10-15 dakikada anlattı. Ardından hoca ve diğer öğrenciler soru sordu. Aşağıda her sunumun teknik içeriği, sunum sırasıyla ve sunanların adları verilmeden aktarılıyor. Sunumlar dersin önceki haftalarında işlenen konulara (veri ön işleme, öznitelik seçimi, sınıflandırma, kümeleme, değerlendirme ölçütleri) sıkça bağlandı.

## 2. Belge Düzeyinde Duygu Analizi: CNN-BiLSTM ve Doc2vec

### 2.1 Problem

Duygu analizi, bir metnin belli bir konu hakkında ifade ettiği duygunun (olumlu, olumsuz ya da nötr) belirlenmesi ve tahmin edilmesidir. Makalede duygu analizi üç düzeyde ele alınır: kelime düzeyi, cümle düzeyi ve belge düzeyi. Derin öğrenme modelleri kısa metinlerde başarılıdır, ancak uzun belgelerde zorlanırlar. Makale, uzun metinlerde görüş analizi için Doc2vec kelime gösterimiyle CNN ve BiLSTM'in birleşimini önerir (ekrandan, 00:10:00).

Makalenin önceki çalışmalar bölümünde Word2vec, GloVe ve BoW gibi kelime gösterimleriyle yapılan çalışmalar tablolaştırılmıştır. Bu çalışmalarda cümle düzeyinde yüksek başarı elde edilirken belge düzeyinde çok kanallı CNN-BiLSTM gibi modeller %50-%70 aralığında kalmıştır. Sunan öğrenci, tablodaki bir modelin %90,8 ile önerilen modelden yüksek göründüğünü ve bunun ayrıca incelenmesi gerektiğini not etti.

### 2.2 Önerilen model

Modelin iki ağı birleştirme gerekçesi slaytta şöyle özetlenmiştir (ekrandan, 00:15:00):

- CNN, metinden mümkün olduğu kadar çok özellik çıkarabilmesiyle bilinir. Metin uzun olduğu için ne kadar çok özellik çıkarılırsa o kadar çok bilgi işlenebilir.
- LSTM/BiLSTM belgedeki kelimeler arasındaki kronolojik sırayı korur ve kapı yapısıyla sonuca etkisi olmayan kelimeleri yok sayabilir. Makale bu kapıya "delete gate" demiştir. Yaygın adı unutma kapısıdır (forget gate).

Model özeti slaytta altı adım olarak verilmiştir (ekrandan, 00:20:00):

1. Tüm belgeler Doc2vec ile dönüştürülür. Doc2vec, uzun içeriklerde Word2vec'e göre başarısı gösterilmiş, kelime/cümle/paragraf ilişkilerini eşit uzunlukta vektörlerden oluşan bir matrisle temsil eden bir gösterimdir.
2. Evrişim aşamasında $t$ boyutlu filtrelerle cümle ve paragraflar arası kombinasyonlar çıkarılır. 2, 3, 4 ve 5 gram olmak üzere dört farklı n-gram filtresi yüzer defa uygulanır. Her seferinde max-pooling ile boyut küçültülür, sonra tüm sonuçlara tekrar max-pooling uygulanarak BiLSTM girdisi hazırlanır.
3. Her evrişim katmanında ReLU kullanılır; negatif değerler 0'a çekilir.
4. Aşırı öğrenmeye (sunumdaki deyişle "aşırı beslenme") karşı dropout ve L2 düzenlileştirme kullanılır.
5. Ağırlık güncellemesinde SGD ve Adam ele alınmıştır.
6. BiLSTM katmanı verinin ardışıklık sırasını korur. Girdisi, önceki max-pooling çıktılarının birleşimidir.

En sonda softmax katmanı negatif, pozitif ve nötr sınıflarını üretir.

> **Ders sonrası not:** Slayttaki 3. maddede ReLU'nun "ağın doğrusallığını koruduğu" yazıyor. Doğrusu, ReLU ağa doğrusal olmayan bir dönüşüm (non-linearity) ekler. Sunan öğrenci de sözlü anlatımda "non-linearity korunmuş" dedi.

### 2.3 Veri ve sonuçlar

Veri, Fransız haber kuruluşlarından çevrim içi toplanmış, ortalama 4000 kelimelik yaklaşık 2003 Fransızca haber metninden oluşur ve elle etiketlenmiştir. Söylenen sınıf dağılımı 1200 nötr, 474 olumlu ve 282 olumsuzdur. Ayrım 1502 eğitim, 375 doğrulama ve 126 test olarak verilmiştir. Sunan öğrenci hem elle etiketlemenin hem de bu dengesiz dağılımın başarıyı etkileyebileceğini belirtti.

<!-- BELİRSİZ: 1200+474+282=1956 eder ve 2003 toplamıyla tutmaz (1502+375+126=2003). Sayılar altyazıdan alındı, ilgili slayt karesi yok. -->

Doc2vec gösterimiyle elde edilen doğruluklar şöyle söylenmiştir:

| Model | Doğruluk |
|---|---|
| CNN | %88 |
| LSTM | %85 |
| BiLSTM | %86,40 |
| CNN-LSTM | %90,13 |
| CNN-BiLSTM | %90,66 |

En iyi yapılandırma L2 düzenlileştirme, 8 epoch, 32 batch boyutu ve Adam optimizasyonudur. Gelecek çalışma olarak Arapça belgeler ile GloVe ve FastText gösterimleri planlanmıştır. Özetle CNN önemli özellikleri ayıklar, BiLSTM bağlamı ve sırayı korur; ikisi birbirinin güçlü yanını tamamlar.

## 3. Kolorektal Kanser Riskinin Dört Sınıflandırıcıyla Tahmini

### 3.1 Veri ve ön işleme

Çalışmada beslenme ve yaşam tarzı bilgilerinden (alkol, sigara, kırmızı et tüketimi vb.) kolorektal kanser riskinin tahmini için aynı veri seti üzerinde dört sınıflandırma algoritması karşılaştırılmıştır. Slayttaki bilgiler (ekrandan, 00:30:00):

- 194 hasta ve 274 hasta olmayan, toplam 468 kişi üzerinde çalışılmıştır. Sunan öğrenciye göre "hasta olmayan" grup büyük olasılıkla bir kontrol grubudur.
- Öznitelikler üzerinde ki-kare yöntemi uygulanmıştır.
- Önce 800 kayda ulaşılmıştır. Bunların 760'ı eksiksizdir. Geri kalan 40 kayıt %70'ten fazla eksik veri içerdiği için çıkarılmıştır. Ayrıca sonucu çok bariz olan ya da aykırı değer oluşturabilecek kayıtlar (çok yüksek risk, sindirim sistemine bağlı başka kanser öyküsü vb.) da atılmıştır.

Sunan öğrenci, eksik verisi çok fazla olan örneklerin atılmasının derste veri ön işleme konusunda görüldüğünü hatırlattı. Ki-kare ise derste sayısal değerleri kategorize etmek (ayrıklaştırma) için kullanılmıştı. Bu çalışmada öznitelik seçimi için kullanılmış, belli bir eşiğin altında kalan öznitelikler atılarak sayı 15'e indirilmiştir.

### 3.2 Algoritmalar

- **J48:** WEKA aracındaki adıyla, bilgi kazancı hesaplayan karar ağacı. Budama gibi aşırı öğrenmeyi önleyen iyileştirmeler içerir.
- **Naive Bayes:** Olasılık hesabına dayanır. Örnek, olasılığı en yüksek sınıfa atanır.
- **Random Forest:** Topluluk (ensemble) yapısında bir yöntem. Sunan öğrenci rastgeleliğe dayanması bakımından onu kendi yorumuyla genetik algoritmalara benzetti.
- **Çok katmanlı algılayıcı (MLP):** Gizli katmanlardan oluşan yapay sinir ağı.

### 3.3 Değerlendirme ölçütleri

Slayttaki ölçütler (ekrandan, 00:35:00):

- Precision $=\dfrac{TP}{TP+FP}$. Burada yanlış pozitif, hasta olmayan birine hasta demektir.
- Sensitivity $=\dfrac{TP}{TP+FN}$. Burada yanlış negatif, hasta olan birine hasta değilsin demektir.
- ROC
- $F\text{-Measure}=2\cdot\dfrac{\text{Precision}\cdot\text{Sensitivity}}{\text{Precision}+\text{Sensitivity}}$

Algoritmalar F ölçüsüne göre sıralanmıştır. Makalede ROC grafiği verilmemiştir.

### 3.4 Sonuçlar

Slayttaki sonuç maddeleri (ekrandan, 00:40:00):

- Öznitelik seçimiyle en önemli 15 klinik kriter belirlenmiştir. En önemli faktör sigara kullanımı, en önemsiz faktör metabolik sendromlardır.
- J48 her yönden en başarılı yöntemdir (F ölçüsü 0,82). Naive Bayes, Random Forest ve MLP 0,70 civarındadır.
- Makaleye göre saf algoritmalar karma (ensemble) algoritmalardan daha başarılı sonuç üretmiştir.

Sunan öğrenci, sonucu iyileştirmek için tasarlanan topluluk yöntemlerinin en kötü çıkmasını şaşırtıcı buldu ve veri setinin kalitesinden şüphelendi. Ayrıca ki-kare tablosunun sonuçlar yerine ön işleme bölümünde verilmesi gerektiğini savundu.

> **Hocanın vurgusu:** Random Forest ve MLP gibi yöntemlerin parametre optimizasyonuna ya da iyileştirilmesine yeterince emek harcanmamış olabilir; başarının düşük kalması bundan kaynaklanabilir. Hocaya göre çalışma pek objektif görünmüyor.

## 4. Canlı Yayın İzlenmesini Etkileyen Etkenlerin Metin Madenciliğiyle Bulunması

### 4.1 Çerçeve

Bu sunum İngilizce yapıldı. Konu, canlı yayın izleyici yorumlarından izlenme sayısını etkileyen önemli etkenlerin metin madenciliğiyle bulunmasıdır. Metin madenciliği, yapısal olmayan veriden karar vermeye yarayan bilgi çıkarmak olarak tanımlandı. Önerilen çerçeve yedi adımdır: veri toplama, ön işleme, öznitelik seçimi, performans değerlendirmesi, kavramsallaştırma, etken oluşturma, tartışma ve sonuç. Veri, popüler oyunların (FIFA 19, Minecraft, Fortnite, GTA, Auto Chess vb.) canlı yayınlarından toplanmıştır.

<!-- BELİRSİZ: Bu sunumun bazı bölümlerinde altyazı bozuk ya da tekrar halüsinasyonu içeriyor (yaklaşık 00:46-00:49, 00:50:25-00:51:15, 00:55:21-00:55:47, 00:57:00-00:57:42, 00:58:31-00:59:29); veri toplama ve kök bulma ayrıntıları aktarılamadı. -->

### 4.2 Terim-belge matrisi ve TF-IDF

Ön işlemede veri temizleme, kök bulma ve bölütlemeden sonra terim-belge matrisi (TDM) kurulur. TDM, bir belge koleksiyonundaki terimlerin sıklığını tanımlar ve TF-IDF ağırlık vektörüyle hesaplanır (ekrandan, 00:50:00):

$$\text{TF-IDF}=TF(t_i,d_j)\times\log\left(\frac{N}{N(t_i)}\right)$$

Burada $t_i$ $i$. terim, $d_j$ $j$. belge, $N$ toplam belge sayısı ve $N(t_i)$ terimin geçtiği belge sayısıdır. Slayttaki örnek TDM'de satırlar belgeler (#1 ... #N), sütunlar terimler ($t_1, t_2, \dots$) ve en sağda çıktı $Y$ vardır. Örneğin #1 belgesinin $t_1$ değeri 3,59143 ve çıktısı 1, #3 belgesinin çıktısı −1'dir. $Y$, yorum sayısının ortalamasına göre yayının popüler olup olmadığını gösterir. Toplanan verinin ortalaması 689'dur; bunun üstü $y=1$ (popüler) sayılır. Verinin %14'ü popüler, %86'sı popüler değildir.

TDM'den sonra veriler [0,1] aralığında min-max normalizasyonuyla ölçeklenmiş ve 5 katlı çapraz doğrulama uygulanmıştır.

### 4.3 Öznitelik seçimi ve değerlendirme

Öznitelik seçimi için üç yöntem kullanılmıştır:

- **LASSO:** Katsayısı sıfırdan farklı kalan her öznitelik önemli sayılır. Bu veride yalnız 2 terim kalmıştır.
- **SVM-RFE:** SVM ile özyinelemeli öznitelik eleme. Yaklaşık 14.000 terimden 3.000 terim seçer.
- **Ki-kare:** Gözlenen ve beklenen frekansları karşılaştırır. O da 14.000 terimden 3.000 terim seçer.

Seçilen alt kümelerin başarımı RBF çekirdekli SVM ile ölçülmüştür. Kullanılan ölçütler slaytta şöyledir (ekrandan, 00:55:00):

- $PA=\dfrac{TP}{TP+FP}$, $NA=\dfrac{TN}{TN+FN}$
- $GM=\sqrt{PA\times NA}$
- $OA=\dfrac{TP+TN}{TP+FP+TN+FN}$
- $F1=\dfrac{2\cdot\text{Precision}\cdot\text{Recall}}{\text{Precision}+\text{Recall}}$, $\text{Precision}=\dfrac{TP}{TP+FP}$

> **Ders sonrası not:** Slayttaki $PA$ tanımı precision ile aynı ifadedir. "Pozitif doğruluk" genelde $TP/(TP+FN)$ (duyarlılık), negatif doğruluk da $TN/(TN+FP)$ olarak tanımlanır; slayttaki yazım büyük olasılıkla bir aktarma hatasıdır.

Özet tablo (ortalama ve parantez içinde standart sapma, ekrandan, 00:55:00):

| Ölçüt | Original | LASSO #1 | SVM-RFE #1 | Chi-square #1 |
|---|---|---|---|---|
| PA (%) | 20,00 (44,72) | 28,90 (26,96) | 52,41 (38,59) | 12,00 (17,89) |
| NA (%) | 85,14 (1,92) | 88,50 (4,65) | 90,30 (4,28) | 87,81 (5,71) |
| GM (%) | 18,63 (41,65) | 43,29 (30,94) | 64,76 (26,41) | 20,87 (29,47) |
| OA (%) | 81,01 (9,83) | 80,20 (10,56) | 78,99 (11,48) | 74,44 (8,97) |
| F1 (%) | 2,67 (5,96) | 27,81 (25,66) | 39,04 (16,93) | 16,36 (24,39) |
| Time (s) | 2,04 (0,17) | 0,02 (0,02) | 0,51 (0,06) | 1,07 (0,16) |

SVM-RFE alt kümesi GM ve F1'de en iyidir. Genel doğruluk (OA) ise tüm terimlerle en yüksektir. Veri %86 oranında "popüler değil" sınıfından oluştuğu için OA yanıltıcıdır; GM ve F1 bu yüzden daha anlamlıdır.

### 4.4 Kavramsallaştırma ve etkenler

Önemli terimler K-means ve gizli anlam analiziyle (LSA) gruplanmıştır. K-means'te küme sayısı 6 seçilmiştir. Bulunan kavramlar iki kategori altında toplanmıştır (ekrandan, 01:00:00):

| Kategori | Kavram | Yöntem ve grup |
|---|---|---|
| Oyun bakış açısı | Oyun talimatı | K-means Küme 1, LSA Grup 3 |
| Oyun bakış açısı | Oyun içeriği (hikâye, eşyalar) | K-means Küme 2, LSA Grup 1 |
| Oyun bakış açısı | Karakterler | K-means Küme 5, LSA Grup 2 |
| Canlı yayın platformu | Etkileşim | K-means Küme 4 |
| Canlı yayın platformu | Takdir | K-means Küme 3 |
| Canlı yayın platformu | İnternet bağlantısı ve oyun süresi | K-means Küme 6 |

Sonuca göre yayında oyun talimatı, içerik ve karakterlere değinilmesi ile yayıncının etkileşimi ve bağlantı kalitesi izleyici sayısını artırır. Gelecek çalışma olarak oyun dışı (yaşam tarzı gibi) yayınlar planlanmıştır.

## 5. Az Örnekle Öğrenme ve ALKN Modeli

### 5.1 Az örnekle öğrenme

Derin öğrenme modelleri büyük etiketli veri setleri ister. Ancak her zaman çok sayıda etiketli veri bulunmaz, yeni veri seti etiketlemek pahalıdır ve veri artırma (data augmentation) her zaman istenen başarıyı sağlamaz. Az örnekle öğrenme (few-shot learning), öğrenilen birkaç örnekle tahmin edilecek örnekleri genelleştirir. Üç kavramı vardır (ekrandan, 01:10:00):

- **Destek seti:** Model bu kısımdaki örneklerle eğitilir.
- **Sorgu seti:** Genelleme yeteneğini ölçmek için hem destek setinde olan hem de olmayan örnekleri barındırır.
- **N-way K-shot öğrenme:** Destek setinde N sınıfın her birinde K etiketli örnek bulunur.

Sunumdaki örnekte destek seti penguen, pelikan ve puffin sınıflarından oluşur ve her sınıfta 3 örnek vardır; yani $N=3$, $K=3$. Bir sorgu görüntüsü geldiğinde destek setinde en çok benzediği sınıfa atanır. Benzer biçimde tek bir etiketli kedi görüntüsüne benzeyen sorgu aynı sınıfa, benzemeyen sorgu farklı sınıfa konur.

### 5.2 ALKN mimarisi

ALKN (Adaptive Learning Knowledge Networks), etiketli örneklerin özelliklerinden sınıf bilgisi öğrenir ve bunu eğitim boyunca dinamik olarak güncellenen bir bellekte saklar. Standart az örnekle öğrenme modellerinden farkı bu bellektir. Mimari üç bileşenden oluşur (ekrandan, 01:15:00):

- **Kodlayıcı (encoder):** Girdinin özellik temsilini CNN ile çıkarır.
- **Bellek modülü (ALKN module):** Memory 1 ... Memory N girdilerini tutar. Bellek anahtar-değer çiftlerinden oluşur ($M^K$ anahtarlar, $M^V$ değerler).
- **Kod çözücü (decoder):** Kodlayıcıdan gelen özellik temsilini ve bellekten seçilen K en yakın girdiyi alıp sınıf olasılığını verir.

Güncelleme stratejisinde her sınıfın örnekleri ikiye ayrılır. $j$ sınıfından bir $x$ örneği için tahmin edilen sınıf gerçek sınıfla aynıysa $x$, $j$ sınıfının ortak örneğidir; değilse zor örneğidir. Sunumdaki örnekte sıradan bir kedi, kedi sınıfının ortak örneği, oselot ise zor örneğidir. $x$ ile bellekteki her $M^V$ arasında Öklid uzaklığı hesaplanır. Ortak örnekte bellekten $j$ sınıfına ait en yakın komşu seçilir ve bilgi onunla birleştirilir; böylece sınıfın iç özellikleri daha iyi özetlenir. Zor örnekler ise belleğe yeni bir girdi olarak yazılır. Yarı denetimli durumda etiketsiz örnekler modelin tahmin ettiği olasılıkla belleği günceller.

<!-- BELİRSİZ: Denetimli ve yarı denetimli güncelleme formülleri slaytta gösterildi ama ilgili kare yok; formüller aktarılamadı. -->

### 5.3 Deney düzeni ve sonuçlar

Veri setleri:

- **Omniglot:** 50 alfabe, 1623 karakter sınıfı, her sınıfta 20 örnek. 1200 sınıf eğitim, 423 sınıf test için.
- **Mini-ImageNet:** ILSVRC-12'den türetilmiş 100 sınıf, her sınıfta 84×84 boyutunda 600 görüntü. 64 sınıf eğitim, 16 doğrulama, 20 test.
- **CUB:** 200 kuş türü, 11.788 görüntü. 100 sınıf eğitim, 50 doğrulama, 50 test.

Kodlayıcıda her blokta 64 adet 3×3 filtre bulunan 4 bloklu bir CNN vardır. Her katmandan sonra batch normalization, ReLU ve 2×2 max-pooling gelir. Kod çözücü tam bağlantılı katmanlar ve softmax'tan oluşur. Optimizasyon Adam ile yapılır; başlangıç öğrenme oranı 0,001'dir ve her 20.000 iterasyonda yarıya indirilir.

Sonuçlar: ALKN, Omniglot (5-way ve 20-way; 1-shot ve 5-shot), Mini-ImageNet ve CUB'da diğer modellerden genelde daha başarılıdır. ALKN-Mix varyantında destek setinde her sınıfın örnek sayısı K değil, değişken bir sayıdır. Sınıf sayısı arttıkça tüm modellerin başarımı düşer. Mini-ImageNet'te eğitilip CUB'da test edilen alanlar arası deneyde de ALKN daha iyidir. %20 ve %40 etiketli yarı denetimli deneylerde etiket oranı arttıkça başarım artar ve ALKN, GNN tabanlı modelden biraz daha iyi sonuç verir.

Temel fikir şudur: yanlış sınıflandırmanın ana kaynağı, aynı sınıftaki diğer örneklerden çok farklı olan örneklerdir. Önceki modeller bu örnekleri göz ardı eder. ALKN ise sınıf içi çeşitliliği de bellekte öğrenir.

## 6. Danmaku Yorumlarında Sözlük Tabanlı ve Naive Bayes ile Duygu Analizi

### 6.1 Danmaku ve duygu analizi yaklaşımları

Danmaku, izleyicilerin video izlerken yorumlarının ekranın üzerinde aktığı bir video platformu biçimidir (ekrandan, 01:25:00). Bu yorumlar bir duygu sözlüğü oluşturmak için uygun bir kaynaktır. Duygu analizinde iki ana yaklaşım vardır: sözlük (leksikon) tabanlı ve makine öğrenmesi tabanlı. Makale ikisini birlikte (hibrit) kullanır.

### 6.2 Sözlük türleri

- **Polarite tabanlı sözlükler:** Sözcükler yalnız pozitif, negatif ya da nötr olarak etiketlenir. Örnekler:
  - Siyasi metinler için geliştirilmiş bir sözlük. Kısaltma ve emojileri hesaba katamaz.
  - General Inquirer: 1966'dan beri geliştirilen, 1915 pozitif ve 2391 negatif sözcük içeren sözlük. "very", "extremely", "less" gibi derece sözcüklerini hesaba katamaz.
  - WordNet'teki anlam ilişkileri kullanılarak otomatik kurulan bir sözlük.
- **Derece tabanlı sözlükler:** Sözcüklere belli bir aralıkta sayısal değer verilir; derece sözcükleri olan metinlerde işi kolaylaştırır. Örnekler:
  - ANEW (Affective Norms for English Words): 1-9 aralığı, 5 nötr. Örnek: "betray" 1,68, "dream" 6,73, "delight" 8,26.
  - SentiWordNet: 0-1 aralığı, 0,5 nötr. Python'daki NLTK kütüphanesinde bulunur ve WordNet üzerine kuruludur.

<!-- BELİRSİZ: Siyasi tabanlı sözlüğün adı ve üçüncü polarite sözlüğünün sahibi altyazıda bozuk ("LIBC", "Juan Liyu"); ilgili kare yok. -->

### 6.3 Makine öğrenmesi yaklaşımı

Slayttaki maddeler (ekrandan, 01:30:00): denetimli öğrenmeyle duygu sınıflandırma, metin ön işleme ve normalizasyon, verinin Count Vectorizer ve TF-IDF ile öznitelik vektörlerine dönüştürülmesi. Kısıtlar: (a) eğitim verisinin kalitesine bağlıdır, (b) işlemci açısından pahalıdır, (c) özellikleri insanın kolay yorumlayamadığı bir kara kutu içinde türetir. Modeller: Naive Bayes, SVM, Maximum Entropy. Makine öğrenmesi yaklaşımları genelde kural tabanlılardan daha başarılıdır, ama kural tabanlı yöntemde kurallar doğrudan değiştirilebilir.

### 6.4 Danmaku sözlüğü ve Naive Bayes

Makalenin sözlüğünde yedi duygu kategorisi vardır (C1 "like", C2 "happiness", üçüncü ve dördüncü kategoriler negatif duygular vb.). Bu yapı polarite sözlüğüne benzer ama derece bilgisi de taşır. Naive Bayes ile bir yorumun hangi kategoriye ait olduğu, kategorinin önsel olasılığı ile sözcüklerin koşullu olasılıklarının çarpımı hesaplanıp en büyük değeri veren sınıf (argmax) seçilerek bulunur. Bir kategoride hiç geçmeyen sözcük çarpımı sıfırlamasın diye Laplace düzeltmesi uygulanır. Emojiler klavye kodlarına göre tanınır ve sözlükteki bir duygu kategorisine aktarılır.

> **Ders sonrası not:** Sunumda "Laplace Transform" dendi. Doğrusu Laplace düzeltmesidir (Laplace smoothing); Laplace dönüşümü farklı bir matematiksel kavramdır.

> **Ek bilgi (derste anlatılmadı):** Naive Bayes karar kuralı $\hat{c}=\arg\max_{c} P(c)\prod_i P(w_i\mid c)$ biçimindedir. Laplace düzeltmesiyle $P(w\mid c)=\dfrac{\text{sayı}(w,c)+1}{\sum_{w'}\text{sayı}(w',c)+|V|}$ olur; $|V|$ sözlük büyüklüğüdür. Sunumda formül slaytta gösterildi ama kareden okunamadı, bu yüzden standart biçimi verildi.

### 6.5 Duygu değeri hesabı

Yorumdaki durumlara göre farklı formüller kullanılır. Yalnız duygu sözcükleri varsa sözcük değerleri toplanıp normalize edilir. Yalnız emoji varsa emoji değerleri kullanılır. Olumsuzluk ve derece sözcükleri için formüller şöyledir (ekrandan, 01:35:00):

- Durum 4, duygu sözcüğü olumsuzluk sözcükleriyle niteleniyorsa:
$$V_4=(-1)^{r_1}g_1+(-1)^{r_2}g_2+\dots+(-1)^{r_l}g_l$$
- Durum 6, duygu sözcüğü derece zarflarıyla niteleniyorsa:
$$V_6=\theta_1g_1+\theta_2g_2+\dots+\theta_lg_l$$

Burada $g$ sözcüğün duygu değeri, $r$ onu niteleyen olumsuzluk sözcüğü sayısı, $\theta$ derece zarfının katsayısıdır. Arka arkaya iki olumsuzluk gelirse $(-1)^2=1$ olur ve anlam yeniden pozitife döner. Derece zarfı ise değeri çarparak büyütür. Genel formül bu durumların hepsini birlikte içerir.

Yöntem bir dizinin yorumlarına uygulanmış ve sezonlara ve bölüm içi dakikalara göre duygu dağılımları çıkarılmıştır. Duygu sözlüğü ile Naive Bayes'in birlikte kullanıldığı model; precision, recall, F1 ve doğrulukta yalnız n-gram Naive Bayes, SVM ve TextCNN ile karşılaştırılmıştır.

## 7. Suç Eğiliminin Zaman Serisi Modelleriyle Tahmini

### 7.1 Veri ve görselleştirme

Çalışmada üç ABD şehrinin (San Francisco, Chicago, Philadelphia) 2003-2017 suç kayıtları kullanılmıştır. Söylenen kayıt sayıları sırasıyla yaklaşık 2,1 milyon, 5,5 milyon ve 2,3 milyondur. Değişkenler vaka numarası, tarih ve saat, suç türü ve açıklaması, haftanın günü, polis bölgesi, çözüm biçimi (tutuklama, para cezası), sokak ve enlem-boylamdır.

Görselleştirmede San Francisco'da belirgin bir örüntü görülmez; Chicago ve Philadelphia'da ise mevsimsellik ve düşen trend vardır. Bu iki şehirde suç Ocak ve Aralık'ta azalır, yılın ortasında artar. Saat bazında en güvenli saatler sabah 5-6, en tehlikeli saatler gece yarısı ve öğle 12'dir. Kelime bulutlarında San Francisco'da hırsızlık, Chicago'da darp ile ev ve araba suçları öne çıkar. Sunan öğrenci, makalenin bazı yorumlarının (yılbaşı kutlamaları, polis yorgunluğu) bilimsel dayanağı olmadığını belirtti.

### 7.2 Zaman serisi bileşenleri

Modellemeden önce her şehrin serisi toplamsal ayrıştırmayla gözlenen, trend, mevsimsel ve rastgele bileşenlere ayrılmıştır (ekrandan, 01:45:00). San Francisco'da trend belli bir zamana kadar düşer, 2013'te zirve yapar; mevsimsellik yoktur. Chicago ve Philadelphia'da trend açıkça düşer ve yıllık mevsimsellik görülür.

### 7.3 Modeller ve değerlendirme

Ölçüt RMSE'dir: tahminler ile gerçek değerlerin farklarının kareleri toplanır, örnek sayısına bölünür ve karekökü alınır.

$$RMSE=\sqrt{\frac{1}{n}\sum_{i=1}^{n}(y_i-\hat{y}_i)^2}$$

2003-2016 verisi eğitim ve hiperparametre ayarı, 2017 test için kullanılmıştır. Zaman serisinde ne kadar çok veri o kadar iyi yaklaşımı yanlış olabilir. Bu yüzden eğitim penceresi 1-10 yıl arasında denenmiş, üç şehirde de 3 yıllık pencere en iyi sonucu vermiştir.

Modeller:

- **Prophet:** Meta'nın (eski adıyla Facebook) zaman serisi paketi. Parametrelerin çoğunu otomatik ayarlar. Yalnız trendin esnekliğini belirleyen changepoint prior scale ayarlanmış, en iyi değer 0,8 bulunmuştur.
- **LSTM:** Epoch sayısı, katman sayısı ve nöron sayısı ayarlanmıştır.
- **Klasik yapay sinir ağı**

Tahmin ile gerçek değer arasındaki ilişki Spearman korelasyonuyla da ölçülmüştür. Klasik yapay sinir ağı Chicago'da yılın ortasında artış yerine düşüş tahmin ettiği için zayıf kalmıştır. Sonuç slaytına göre (ekrandan, 01:50:00):

- Prophet ve LSTM en başarılı modellerdir.
- 2018 verisinin bir kısmıyla karşılaştırmada RMSE düşük, korelasyon yüksek çıkmıştır.
- Tahminler 2018'de suçun azalabileceğini, ama bazı aylarda yine artabileceğini gösterir.
- Yaz aylarında daha fazla kolluk kuvveti konuşlandırılması önerilmiştir.

## 8. Kalp Yetmezliği Hastalarında Sağkalım Tahmini ve SMOTE

### 8.1 Veri

Veri seti, UCI makine öğrenmesi deposundaki kalp yetmezliği klinik kayıt veri setidir. Takip döneminde toplanan 299 hastanın kayıtlarını içerir ve her hastanın 13 klinik özelliği vardır. 299 kaydın 194'ü erkek, 105'i kadındır ve tüm hastalar 40 yaşın üzerindedir. Hedef sınıfta 1 takip sürecinde ölen, 0 yaşayan hastayı gösterir. Hastaların tamamı NYHA sınıflandırmasının III ya da IV. sınıfındadır (ekrandan, 02:00:00). III. sınıftaki hastalar yalnız dinlenirken rahattır, IV. sınıftakilerde dinlenirken bile belirti vardır.

Özniteliklerin bir kısmı sayısaldır (yaş, takip süresi, kandaki kreatinin ve sodyum, trombosit). Bir kısmı ikilidir (sigara, diyabet vb.). Random Forest ile öznitelik önemi çıkarılmış; takip süresi, serum kreatinin, ejeksiyon fraksiyonu, yaş ve trombosit öne çıkmıştır.

### 8.2 Yöntem

Dokuz sınıflandırıcı karşılaştırılmıştır: karar ağacı, AdaBoost, lojistik regresyon, stokastik gradyan inişi (SGD), Random Forest, gradient boosting (GBM), Extra Trees (ETC), Gaussian Naive Bayes ve SVM. Bunlar ağaç tabanlı, regresyon tabanlı ve istatistik tabanlı olarak gruplanmıştır.

Sınıf dengesizliği için SMOTE (Synthetic Minority Oversampling Technique) kullanılmıştır. SMOTE, Öklid uzaklığıyla bulunan en yakın komşular arasında rastgele sentetik örnekler üretir. Ek gürültü yaratabildiği için yüksek boyutlu verilerde ideal değildir. Bu çalışmada SMOTE ile sınıflar 300 örneğe tamamlanmıştır. Veri %70 eğitim, %30 test olarak ayrılmış; ölçüt olarak doğruluk, precision, recall ve F skoru kullanılmıştır.

### 8.3 Sonuçlar

- Tüm özniteliklerle ve SMOTE olmadan: en iyi model Random Forest'tır (doğruluk %80). En kötü model SGD'dir (%66).
- SMOTE ile ağaç tabanlı modellerin (karar ağacı, AdaBoost, Random Forest, Extra Trees) başarımı artmış; lojistik regresyon, SGD, Naive Bayes ve SVM'inki düşmüştür. GBM'in başarımı değişmemiştir. Sunan öğrenciye göre bunun nedeni, boosting'in zaten önceki zayıf öğrenicilerin hatalarını azaltarak ağaç kurması ve benzer örneklerin çoğaltılmasının ona ek katkı sağlamamasıdır.
- Random Forest ile seçilen 9 öznitelik ve SMOTE ile yapılan deneyde anemi, diyabet, cinsiyet ve sigara öznitelikleri çıkarılmıştır. Slayta göre LR başarımı %1, GBM başarımı %4 artmıştır (ekrandan, 02:05:00). Grafikte en yüksek doğruluk ETC ve RF'dedir (yaklaşık 0,92); SGD yaklaşık 0,54-0,55 ile en düşüktür.

En iyi model Extra Trees sınıflandırıcısıdır (yaklaşık %92 doğruluk). Extra Trees, Random Forest'a benzer, ama düğüm oluştururken ek bir rastgeleleştirme kullanır.

> **Ek bilgi (derste anlatılmadı):** Extra Trees (Extremely Randomized Trees) her düğümde aday özniteliklerin bölme eşiklerini de rastgele seçer ve genelde önyükleme (bootstrap) örneklemesi yerine tüm eğitim verisini kullanır. Random Forest ise rastgele öznitelik alt kümesi içinde en iyi eşiği arar.

## 9. Epidemiyolojik Veriyle COVID-19 Enfeksiyonu Tahmini

### 9.1 Veri

Çalışmada etiketli epidemiyolojik veriyle denetimli öğrenme modelleri kullanılarak COVID-19 enfeksiyonu tespit edilmiştir. Etiket, gerçek zamanlı PCR sonucudur (0 ya da 1). Epidemiyoloji, sağlık durumlarının kişi, yer ve zamana göre sıklığını ve dağılımını inceler. Veride demografik (yaş, cinsiyet) ve klinik (hastalık durumları) öznitelikler vardır. Orijinal 41 öznitelik yazarlarca 11'e indirilmiştir; indirgeme yöntemi makalede belirtilmemiştir.

Veri tablosu (ekrandan, 02:20:00):

| No | Öznitelik | Açıklama |
|---|---|---|
| 1 | Age | ≥ 0 |
| 2 | Sex | 0 = kadın, 1 = erkek |
| 3 | Pneumonia (zatürre) | 0 = negatif, 1 = pozitif |
| 4 | Diabetes | 0 = negatif, 1 = pozitif |
| 5 | Asthma | 0 = negatif, 1 = pozitif |
| 6 | Hypertension | 0 = negatif, 1 = pozitif |
| 7 | CVDs (kalp-damar hastalıkları) | 0 = negatif, 1 = pozitif |
| 8 | Obesity | 0 = negatif, 1 = pozitif |
| 9 | CKDs (kronik böbrek hastalığı) | 0 = negatif, 1 = pozitif |
| 10 | Tobacco | 0 = negatif, 1 = pozitif |
| 11 | Result (PCR) | 0 = negatif, 1 = pozitif |

Tüm özniteliklerde 263.007 dolu (non-null) değer vardır ve veri tipi int64'tür. Eksik değer analizinde eksik bulunmamıştır. Ancak tanımlayıcı istatistiklerde 0/1 olması gereken özniteliklerin maksimumu 99 çıkmıştır. Sunan öğrenci bunun nedeninin veri setinde "belirtilmemiş" değerlerin 99 (ve bilinmeyenlerin 98 gibi kodlarla) tutulması olduğunu buldu. Yani eksik veri yok görünse de aslında kodlanmış eksik değerler vardır.

Korelasyon analizinde yaş, cinsiyet ve zatürre ilk üç sıradadır. Sınıfla en ilişkili öznitelik yaştır (0,17).

### 9.2 Modeller ve sonuçlar

Beş sınıflandırıcı kullanılmıştır: Naive Bayes (Bayes teoremi), lojistik regresyon (ikili sınıfta sigmoid fonksiyonu), karar ağacı (en ayırt edici öznitelik köke), SVM (sınıflar arasına ayırıcı sınır) ve yapay sinir ağı. Veri %80 eğitim, %20 test olarak ayrılmıştır. Ölçütler doğruluk, duyarlılık ve özgüllüktür.

| Model | Doğruluk |
|---|---|
| Karar ağacı | %94,99 |
| Lojistik regresyon | %94,41 |
| Naive Bayes | %94,36 |
| SVM | %92,4 |
| Yapay sinir ağı | %69,2 |

Sonuç slaytı (ekrandan, 02:25:00): en etkili model karar ağacıdır. Kök düğüm yaştır ve 45 değeriyle bölünmüştür. Model, PCR yapılmadan önce şüpheli kişilere uygulanarak sağlık sisteminin yükünü hafifletebilir ve PCR sonuçlarını doğrulamakta kullanılabilir.

> **Hocanın vurgusu:** Veri setinde hasta ve hasta olmayanların oranına mutlaka bakılmalıdır. Veri dengesizse duyarlılık ve özgüllük önem kazanır. Karar ağacının duyarlılığı yaklaşık 0,89 iken modelin PCR'ı destekleyebileceğini söylemek çok iddialıdır. Pandeminin ilk dönemlerinde bu tür yayınlar hızla basılıyordu.

## 10. Kalp Hastalığı Tahmininde Altı Sınıflandırıcının Karşılaştırılması

### 10.1 Veri ve ön işleme

Veri seti UCI'daki kalp hastalığı verisidir. Hedef 0 (hastalık yok) ya da 1 (hastalık var) değerini alır. 13 öznitelik vardır: yaş, cinsiyet, göğüs ağrısı tipi (CP), dinlenme kan basıncı, serum kolesterol, maksimum kalp atış hızı vb. 1025 hastanın kaydı kullanılmıştır: 499 normal, 526 kalp hastası.

Ön işleme adımları:

1. Eksik değerler doldurulmuştur. Makalede yöntem yazmasa da sunan öğrenciye göre sütun ortalaması kullanılmıştır.
2. Aykırı değerler IQR ile tespit edilmiş, kutu grafiğiyle bakılarak silinmiştir.
3. Dengesizlik SMOTE ile giderilmiştir.

> **Ek bilgi (derste anlatılmadı):** IQR yönteminde $IQR=Q_3-Q_1$ hesaplanır ve $[Q_1-1{,}5\,IQR,\;Q_3+1{,}5\,IQR]$ aralığının dışındaki değerler aykırı sayılır. Kutu grafiğindeki "bıyıklar" da bu sınırlara göre çizilir.

### 10.2 Modeller ve değerlendirme

Altı sınıflandırıcı kullanılmıştır: MLP, KNN, Random Forest, karar ağacı, lojistik regresyon ve AdaBoost M1 (ABM1). Değerlendirme 10 katlı çapraz doğrulamayla yapılmıştır. Ölçütler doğruluk, duyarlılık, özgüllük, doğru pozitif oranı, yanlış pozitif oranı, kappa, recall, F ölçüsü, MCC ve ROC ile PR eğrileridir.

Söylenen değerler: duyarlılık LR'de 0,820, ABM1'de 0,910, MLP'de 0,984. Recall LR'de 0,896, ABM1'de 0,950, MLP'de 0,980. KNN, karar ağacı ve RF'de duyarlılık, doğruluk ve özgüllük en yüksektir. Kappa ve MCC tablosu (ekrandan, 02:35:00):

| Sınıflandırıcı | Kappa | MCC |
|---|---|---|
| LR | 0,782 | 0,786 |
| ABM1 | 0,897 | 0,898 |
| MLP | 0,959 | 0,959 |
| KNN | 1,000 | 1,000 |
| DT | 1,000 | 1,000 |
| RF | 1,000 | 1,000 |

ROC eğrisi altında kalan alan da KNN, karar ağacı ve RF'de 1'e ulaşmıştır; bu üç modelin ROC eğrileri üst üste düşer. Öznitelik önemi tablosunda lojistik regresyon ve karar ağacında göğüs ağrısı tipi (CP) en önemli öznitelik çıkmıştır. Makalenin sonucuna göre karar ağacı %100 doğruluk göstermiştir.

> **Hocanın vurgusu:** Hoca 10 katlı çapraz doğrulama kullanılmasını eleştirdi. Ona göre veriyi beşe ya da üçe bölmek problemi zorlaştırır, ona bölmek ise problemi daha basit hale getirir.

> **Ek bilgi (derste anlatılmadı):** Kappa ve MCC'nin 1,000 çıkması test kümesinde hiç hata yapılmadığı anlamına gelir. Bu veri setinin yaygın kullanılan 1025 satırlık sürümünde çok sayıda tekrar eden satır bulunduğu bilinir. Bu yüzden aynı satırın hem eğitim hem test katında yer alması, KNN ve karar ağacında büyük olasılıkla yapay olarak kusursuz sonuç üretir.

## 11. Şehir Özellikleri ile Ulaşım Türü Payı: K-means ve CART

### 11.1 Problem ve veri

Bu sunum İngilizce yapıldı. Ulaşım türü payı (modal split), yolcuların belli bir ulaşım türünü kullanma yüzdesidir. Çalışmada 35 ülkeden 46 şehir ve şehir özelliklerini tanımlayan 17 değişken kullanılmıştır. Değişkenler üç etken grubundadır: kontrol edilemeyen çevresel etkenler (yağış, kar, sıcaklık), kısmen kontrol edilebilen sosyo-demografik etkenler (65 yaş üstü oranı, genç nüfus oranı, saatlik kazanç, istihdam oranı) ve planlama etkenleri (toplu taşıma ücreti, benzin vergisi, bisiklet paylaşım programı, bisiklet yolu yoğunluğu vb.).

### 11.2 İki aşamalı yöntem

Slayttaki yöntem (ekrandan, 02:45:00):

- **K-means:** Şehirler ulaşım türü paylarının benzerliğine göre Öklid uzaklığıyla ve $K=3$ seçilerek kümelenir. Kümeler baskın ulaşım türüne göre özel araç, toplu taşıma ve bisiklet grubu diye adlandırılır.
- **CART:** Veri hem kategorik hem sayısal değişken içerdiği için sınıflandırma ve regresyon ağacı uygundur. Ebeveyn düğümdeki en az şehir sayısı 1-4, çocuk düğümdeki 1-10 aralığında; en büyük ağaç derinliği 3-10 aralığında; karmaşıklık parametresi 0-0,1 aralığında denenmiştir.

### 11.3 Sonuç ağaçları

Üç etken grubunun birlikte kullanıldığı ağaç altı değişken kullanmıştır: benzin vergisi oranı, yaşlı nüfus oranı, ortalama sıcaklık, nüfus yoğunluğu, bisiklet paylaşım programı sayısı ve bisiklet yolu ağı yoğunluğu. Doğruluk %95'tir. Kökte benzin vergisi vardır; vergisi düşük şehirler özel araç grubuna gider. Yaşlı nüfus oranı %12'nin üstünde olan şehirler ve ortalama sıcaklığı yüksek şehirler de özel araç grubunda toplanır.

Yalnız sosyo-demografik değişkenlerle kurulan ağaç slaytta şöyledir (ekrandan, 02:50:00). Her düğümde sınıf oranları özel araç / toplu taşıma / bisiklet sırasıyla ve şehirlerin yüzdesi verilmiştir:

```text
Düğüm 1 (toplu taşıma; .26/.57/.17; %100)
  bölme: saatlik kazanç >= 20 USD
  Evet -> Düğüm 2 (özel araç; .45/.30/.25; %43)
            bölme: istihdam oranı >= %74
            Evet -> Düğüm 4 (bisiklet; .00/.44/.56; %20)
                      bölme: yaşlı oranı >= %19
                      -> Düğüm 8 (bisiklet; .00/.29/.71; %15)
                      -> Düğüm 9 (toplu taşıma; .00/1.00/.00; %4)
            Hayır -> Düğüm 5 (özel araç; .82/.18/.00; %24)
  Hayır -> Düğüm 3 (toplu taşıma; .12/.77/.12; %57)
            bölme: yaşlı oranı < %13
            -> Düğüm 6 (toplu taşıma; .10/.60/.30; %22)
                 bölme: yaşlı oranı >= %10
                 -> Düğüm 12 (bisiklet; .00/.00/1.00; %7)
                 -> Düğüm 13 (toplu taşıma; .14/.86/.00; %15)
            -> Düğüm 7 (toplu taşıma; .12/.88/.00; %35)
```

Slayttaki yoruma göre saatlik kazancı 20 USD'nin üstündeki şehirler özel araç grubuna yakındır. İstihdam oranı %74'ün üstünde olan şehirler bisiklet ya da toplu taşıma grubundadır; düşük istihdamlılar özel araç grubundadır. Düğüm 4 Kuzey ve Batı Avrupa şehirlerinden oluşur; ABD ve Kanada şehirlerinin yarısı Düğüm 5'tedir. Genç nüfus oranı ağaçta görünmez. Yaprak yüzdelerindeki küçük toplam farkları (ör. Düğüm 4 + Düğüm 5 = %44, Düğüm 2 = %43) yuvarlamadan kaynaklanır.

Sonuç olarak şehir özellikleri ile ulaşım türü payı arasında yakın bir ilişki vardır. Yüksek benzin vergisi ve iyi toplu taşıma araca bağımlılığın azalmasıyla ilişkilidir. Bisiklet altyapısının iyileştirilmesi yüksek emisyonlu ulaşım türlerinin kullanımını azaltabilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:38:36): Kolorektal kanser çalışmasındaki ki-kare tablosu neden sonuçlar bölümünde verilmiş olabilir?

> **Çözüm (derste verilen):** Hocaya göre tablo bir sıralamadır: ki-kare değerleri yukarıdan aşağı azalır, yani öznitelikler en ayırt edici olandan başlayarak dizilmiştir. Sunan öğrenci de bunu doğruladı: en yüksek değer sigara kullanımına aittir (yaklaşık 63), eşiğin altında kalan öznitelikler tabloya alınmamıştır.

**Soru 2** (derste sözlü, 02:07:07): Kalp yetmezliği veri setinde en önemli öznitelik çıkan "zaman" neyi gösteriyor?

> **Çözüm (derste verilen):** Hastaların takip süresidir (yaklaşık 200 günlük bir takip dönemi). Makaleye göre bu süre ölüm oranıyla güçlü biçimde ilişkilidir. Ardından kandaki madde miktarları gelir.

**Soru 3** (derste sözlü, 02:25:55): COVID-19 veri setinde hasta ve hasta olmayan örneklerin yüzdesel dağılımı nasıl? Veri dengeli mi?

> **Çözüm (derste verilen):** Sunan öğrenci sınıf dağılımını incelememişti. Hoca bunun çok önemli olduğunu söyledi: veri dengesizse doğruluk yanıltıcı olur, duyarlılık ve özgüllüğe bakmak gerekir. Karar ağacının duyarlılığı yaklaşık 0,89'dur. Bu değerle modelin PCR'ı destekleyeceğini söylemek iddialıdır.

**Soru 4** (derste sözlü, 02:34:59): Kalp hastalığı çalışmasında verinin ne kadarı test için kullanılmış?

> **Çözüm (derste verilen):** 10 katlı çapraz doğrulama yapılmıştır: veri on parçaya bölünür, her turda dokuz parça eğitimde, bir parça testte kullanılır. Hoca bu seçimi eleştirdi; ona göre ona bölmek problemi kolaylaştırır, beşe ya da üçe bölmek zorlaştırır.

**Soru 5** (derste sözlü, 02:51:31): Ulaşım türü çalışmasında yol ağı yoğunluğu (trafik) neden öznitelik önem sırasında en altta çıkıyor?

> **Çözüm (derste verilen):** Derste kesin bir açıklama verilmedi. Sunan öğrenci, değişkenin kişi başına düşen yol ağı uzunluğu olduğunu ve modelde önemsiz çıktığını doğruladı. Hoca bu sonucu şaşırtıcı buldu.

## Dersin Toparlaması

Bu derste öğrenci sunumları üzerinden veri madenciliği sürecinin tamamı farklı alanlarda görüldü. Metin verisinde TF-IDF ile terim-belge matrisi, Doc2vec gösterimi, sözlük tabanlı ve Naive Bayes tabanlı duygu analizi ile CNN-BiLSTM birleşimi anlatıldı. Sağlık verisinde eksik ve aykırı değer temizliği, ki-kare ve Random Forest ile öznitelik seçimi, SMOTE ile dengeleme ve çok sayıda sınıflandırıcının karşılaştırılması görüldü. Ayrıca az örnekle öğrenmede bellek tabanlı bir model, zaman serisi tahmininde Prophet ve LSTM, şehir verisinde K-means ile CART'ın iki aşamalı kullanımı ele alındı.

Hocanın soruları, sonuçların nasıl yorumlanacağı üzerinde yoğunlaştı. Sınıf dağılımına bakılmadan doğruluk yorumlanmamalı, dengesiz veride duyarlılık ve özgüllük raporlanmalıdır. Doğrulama düzeni (10 katlı ya da daha az katlı) problemin zorluğunu değiştirir. Topluluk modellerinin beklenmedik biçimde kötü çıkması yetersiz parametre ayarına işaret edebilir. Benzer bir çalışmaya başlamadan önce veri setinin erişilebilir olup olmadığına bakılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
