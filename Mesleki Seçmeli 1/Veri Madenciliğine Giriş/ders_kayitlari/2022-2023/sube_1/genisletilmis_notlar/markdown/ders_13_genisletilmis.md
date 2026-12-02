# Ders 13 Genişletilmiş Notu: Model Değerlendirme: Aşırı Uyum, Çapraz Doğrulama, Hiperparametre Ayarı, Başarı Ölçütleri ve Dengesiz Veri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın. Ders büyük ölçüde İngilizce anlatıldı ve altyazının Türkçe kısımları çoğu yerde anlamsız Whisper tekrarlarından oluşuyor; bu boşluklar slayt ve tahta karelerinden tamamlandı. Dersin ortasında yaklaşık 20 dakikalık bir ara verildi.

## İçindekiler

- 1. Dersin Konusu
- 2. Aşırı Uyum ve Yanlılık-Varyans Ödünleşimi
- 3. Veri Örnekleme ve Eğitim/Test Ayrımı
- 4. K-Katlı Çapraz Doğrulama
- 5. Hiperparametre Ayarı ve Doğrulama Kümesi
- 6. Model Parametreleri ve Hiperparametreler
- 7. Hiperparametre Arama Yöntemleri
- 8. Sınıflandırma Ölçütleri ve Karışıklık Matrisi
- 9. Dengesiz Veride Doğruluk Tuzağı
- 10. Tip 1 ve Tip 2 Hata
- 11. Diğer Ölçütler, ROC Eğrisi ve AUC
- 12. Doğruluk ve Çalışma Süresi
- 13. Regresyon Modellerinin Değerlendirilmesi
- 14. Dengesiz Veri İçin Örnekleme Yöntemleri
- 15. Python'da Ardışık Düzen (Pipeline)
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Konusu

Dönemin son dersinde hoca, modellerin nasıl değerlendirileceğini, hangi başarı ölçütlerinin kullanıldığını ve veri dengesiz olduğunda bu soruna karşı tipik yöntemlerin neler olduğunu tartışacaklarını söyledi. Ders iki bölümden oluştu: aradan önce aşırı uyum, çapraz doğrulama, hiperparametre ayarı ve sınıflandırma ölçütleri; aradan sonra regresyon ölçütleri ve dengesiz veri için örnekleme yöntemleri işlendi.

## 2. Aşırı Uyum ve Yanlılık-Varyans Ödünleşimi

Hoca, veri madenciliği ve makine öğrenmesinde kurulan modeli bir sınıflandırma örneğiyle düşündürdü: model, birden fazla sınıfı birbirinden ayıran bir çizgi gibidir. Amaç sınıfları doğru ayıran bir çizgi bulmaktır. Ama gerçek dünyada önemli olan, modelin hem iyi doğruluğa hem de iyi genellenebilirliğe sahip olmasıdır. Sınıfları çok ayrıntılı ve karmaşık bir kırmızı eğriyle ayırmak mümkündür; ancak bu tür bir eğri yalnız eldeki veriye uyar.

Ekrandaki "Overfitting" slaytında şu maddeler vardı (ekrandan, 00:10:00):

- Modeli kurmak (fit) için kullanılan veri kümesindeki hata yanıltıcı olabilir.
- Bu hata gelecekteki performansı göstermez.
- Aşırı karmaşıklık, modelin gelecekteki verideki doğruluğunu azaltabilir.
- Bu duruma bazen yanlılık-varyans ödünleşimi (bias-variance tradeoff) denir.
- Modellemenin alan uzmanlığı (subject-matter expertise) gerektirmesinin bir nedeni budur.

Slayttaki grafikte yatay eksen model karmaşıklığı (düşükten yükseğe), dikey eksen tahmin hatasıdır. Hoca grafiğin üzerine çizerek anlattı: model karmaşıklığı arttıkça eğitim örneklerinin (Training Sample, yeşil eğri) hatası sürekli azalır, yani eğitim verisinde doğruluk yükselir. Test örneklerinin (Test Sample, kırmızı eğri) hatası da bir noktaya kadar aynı eğilimle düşer, sonra durulur ve karmaşıklık artmaya devam ettikçe yükselir. Sonuçta iki eğri arasında bir boşluk (gap) oluşur. Grafiğin sol tarafı "High Bias / Low Variance", sağ tarafı "Low Bias / High Variance" olarak etiketlidir: yüksek karmaşıklıkta yüksek varyans ve düşük yanlılık görülür.

## 3. Veri Örnekleme ve Eğitim/Test Ayrımı

Hoca Microsoft Whiteboard üzerinde bir veri kümesi çizdi (ekrandan, 00:15:00 ve 00:20:00). Sütunlar farklı öznitelikler ($x_1, x_2, \dots, x_n$) ve hedef değişken $y$'dir; satırlar $1$'den $n$'e kadar gözlemlerdir. Bu veriden alt örnekler alınır: bir kısmı eğitim verisi (training), diğer kısmı test verisi olur. Eğitim verisinde $y$ değerleri bilinir ve model bunlarla kurulur; test verisinde model $y$'yi (tahtada "?" ile gösterilen değerleri) tahmin eder.

Bölme oranı için %80 eğitim / %20 test ya da %70 / %30 gibi seçenekler kullanılabilir; hangi stratejinin seçileceği uygulayıcıya kalmıştır.

Sorun şudur: satırlar rastgele seçilse bile bazı satırlar tesadüfen eğitime ya da teste doğru yanlı dağılabilir. Hoca "meşhur basit örneklerini" verdi: insanların boyunu tahmin etmeye çalıştığımızı düşünelim. Örneklerin bir kısmı basketbolcu, bir kısmı futbolcu, bir kısmı sıradan insanlar olsun. Rastgele örnekleme tesadüfen basketbolcuları eğitim kümesinde daha sık, test kümesinde daha seyrek seçebilir. Bu durumda geliştirilen modelin testteki başarısı gerçek performansını yansıtmaz.

## 4. K-Katlı Çapraz Doğrulama

Bu soruna karşı çapraz doğrulama (cross-validation) kullanılır. Veri $K$ parçaya bölünür; $K$ için 5, 3, 10 gibi değerler seçilebilir. Örnekte $K = 5$ alındı. İlk turda bir parça test, kalan parçalar eğitim olarak kullanılır ve bir doğruluk puanı elde edilir; örneğin ilk katta doğruluk %80 olsun. Sonra test parçası değiştirilir ve süreç 5 kez tekrarlanır. Böylece verinin her parçası hem testte hem eğitimde yer almış olur ve örneklemede yanlılık kalmaz. Son katın doğruluğu örneğin %84 olabilir; sonunda bu doğrulukların ortalaması alınır.

Hoca çapraz doğrulamayı "daha güzel bir strateji" olarak nitelendirdi: aynı veriden farklı kümeler alınır ve farklı parçalar üzerinde dolaşılarak temsilin gerçek dünya beklentileriyle orantılı olma olasılığı en çoğa çıkarılır. Elde edilen ortalama, modelin tahmin gücünün yansız bir tahminidir.

Çapraz doğrulama özellikle model karşılaştırmada iyi bir ölçüttür. Birden fazla modeliniz varsa (örneğin biri %80, biri %85, biri %90 doğruluk veriyorsa) adil bir karşılaştırma için tahminlerin yansız olması gerekir.

> **Hocanın vurgusu:** Karşılaştırmada çapraz doğrulama yapmazsanız, görülen tahmin gücü modelin kendi performansından değil rastgele örneklemeden kaynaklanıyor olabilir. Farklı modelleri ve doğruluklarını karşılaştırmak istiyorsanız çapraz doğrulama uygulamalısınız.

## 5. Hiperparametre Ayarı ve Doğrulama Kümesi

Hoca bir başka önemli fikir olarak hiperparametre ayarını (hyperparameter tuning) anlattı. Elimizde eğitim ve test verisi olsun ve bir model geliştirip test verisiyle sınayalım. Model bir sinir ağı olsun; bu durumda batch boyutu, nöron sayısı, katman sayısı, optimizasyon yöntemi, aktivasyon fonksiyonu gibi farklı hiperparametreler vardır. Farklı hiperparametre birleşimleriyle model test kümesinde denenir; birleşimlerden biri %85 doğruluk verir ve en yüksek budur. Sonunda bu birleşim seçilir.

Hoca sordu: bu stratejide yanlış olan ne? İyi bir strateji mi, yoksa başka bir şey mi düşünmeliyiz? Bulunan %80, %85 ya da her neyse, gerçek dünya için tahmin edilen doğruluk mudur, yoksa yalnız bu test kümesi için mi geçerlidir?

Bir öğrencinin cevabına katılarak açıkladı: bu sonuç yalnız o test kümesine aittir, çünkü hiperparametreler bu test kümesinde karşılaştırılarak seçilmiştir. Elde edilen test doğruluğu gerçek dünyadaki doğruluk değildir. Bu yüzden hiperparametrelerin kendisini değerlendirmek için başka, temiz bir veri kümesine ihtiyaç vardır: doğrulama (validation) kümesi. Hiperparametreler doğrulama kümesinde seçilir, son değerlendirme ise hiç kullanılmamış bir test kümesinde yapılır.

Ekrandaki "Validation Dataset" slaytı (ekrandan, 00:25:00) aynı sorunun birkaç sınıflandırıcı arasından seçim yaparken de ortaya çıktığını belirtir: daha önceki polinom derecesi örneği 3 sınıflandırıcı (derece 1, 2 ya da 3) arasından seçim olarak görülebilir. Çözüm, etiketli veriyi üç parçaya bölmektir:

| Parça | Yaklaşık oran | Görevi |
|---|---|---|
| Eğitim (Training) | %60 | ayarlanabilir parametreleri ($w$) eğitmek |
| Doğrulama (Validation) | %20 | diğer parametreleri eğitmek ya da sınıflandırıcıyı seçmek |
| Test | %20 | yalnız son performansı ölçmek |

Hoca oranların %20, %30, %15 gibi değişebileceğini, doğrulama ve test kümelerinin genelde aynı büyüklükte alındığını söyledi. Bazı kaynaklarda bu iki kümenin adları yer değiştirebilir; hoca kendisinin hiperparametre seçimi için kullanılan kümeye "validation" dediğini belirtti. Gerçek dünyada modelin performansını etkileyen çok sayıda hiperparametre vardır ve bunların da ayarlanması gerekir. Finansal uygulamalar gibi alanlarda %1-2'lik bir iyileşme bile çok büyük fark yaratabilir.

## 6. Model Parametreleri ve Hiperparametreler

Hoca iki tür şeyi ayırdı:

- **Model parametreleri:** eğitim verisinden öğrenilir. Modeli tasarlayan mühendis tarafından elle belirlenmez.
- **Hiperparametreler:** mühendis ya da model geliştirici tarafından belirlenir.

Hiperparametre örnekleri: öğrenme oranı (learning rate), katman sayısı, aktivasyon fonksiyonları, her katmandaki birim sayısı, batch boyutu, epoch sayısı vb.

> **Ders sonrası not:** Hoca 00:27:35 civarında ağırlıklar ve sapmaları (weights and biases) da ayarlanması gereken hiperparametreler arasında saydı. Kendi tanımına göre ağırlıklar ve sapmalar eğitim verisinden öğrenilen model parametreleridir; hiperparametre değildir.

## 7. Hiperparametre Arama Yöntemleri

Modelde örneğin 10 farklı hiperparametre olabilir ve her birinin farklı sayıda olası değeri vardır: bazısının 5, bazısının 20, bazısının daha geniş aralıkları. Bunların birleşimlerini, bir de K-katlı çapraz doğrulamayla denemek çok büyük bir hesap yükü getirir.

- **Izgara araması (grid search):** belirli bir strateji izlemez, bütün birleşimleri dener.
- **Rastgele arama (random search):** hiperparametre değerlerini rastgele örnekler.
- **Bayesçi arama (Bayesian search):** hangi hiperparametrelerin iyi sonuç verme olasılığının daha yüksek olduğuna olasılık kullanarak karar verir.

Ekrandaki "Grid Search vs Random Search" slaytı (ekrandan, 00:30:00) iki düzeni karşılaştırır. Her iki şekilde yatay eksen önemli parametre, dikey eksen önemsiz parametredir ve üstte önemli parametreye göre performans eğrisi (yeşil tepe) çizilidir. Izgara düzeninde (Grid Layout, "Uniform Sampling") 9 nokta 3×3 yerleşir; önemli parametrenin yalnız 3 farklı değeri denenir ve tepe kaçırılır. Rastgele düzende (Random Layout, "Random Sampling") yine 9 nokta vardır ama önemli parametrenin 9 farklı değeri denenir ve noktalardan biri tepeye yakın düşer. Slaytın alt yazısı: bazı hiperparametreler pek önemli değildir, bazıları önemlidir; rastgele arama hiperparametre aralığını daha hızlı keşfetmeyi sağlar.

> **Hocanın vurgusu:** Çok sayıda hiperparametreyle ızgara araması yaparsanız hiç bitmeyebilir; basit modellerin çalışması bile günler sürebilir. Bu yüzden hiperparametre ince ayarı için rastgele arama ya da Bayesçi arama önerilir.

## 8. Sınıflandırma Ölçütleri ve Karışıklık Matrisi

Hangi değerlendirme ölçütleri kullanılmalı? Sınıflandırmada en yaygın olanlar doğruluk (accuracy), duyarlılık (recall) ve kesinliktir (precision). Bunlar karışıklık matrisi (confusion matrix) kullanılarak hesaplanır ve sonucu bir karışıklık matrisi olarak göstermek, dağılımı görmek için çoğu zaman daha iyidir. Matrisin bir ekseni etiketlerin gerçek değerleri, diğeri modelin tahminleridir.

Hoca slaytın yanına matrisin yapısını ve formülleri çizdi (ekrandan, 00:35:00). Satırlar tahmin (Predicted: Pos, Neg), sütunlar gerçek (Actual: Pos, Neg) değerlerdir:

| | Gerçek Pozitif | Gerçek Negatif |
|---|---|---|
| Tahmin Pozitif | TP | FP |
| Tahmin Negatif | FN | TN |

$$\text{Recall} = \frac{TP}{TP+FN} \qquad \text{Precision} = \frac{TP}{TP+FP} \qquad \text{Accuracy} = \frac{TP+TN}{\text{Total}}$$

Doğruluk, köşegendeki doğru tahminlerin toplamının toplama bölümüdür; aynı şekilde $1 - (\text{köşegen dışı hatalar}/\text{toplam})$ olarak da hesaplanabilir. Kesinlik, pozitif tahminlerin ne kadarının gerçekten pozitif olduğunu, yani yapılan tahminler içinde ne kadar yanlış pozitif üretildiğini gösterir. Duyarlılık ise gerçek pozitiflerin ne kadarının yakalandığını gösterir (tahtada sarı ile işaretlenen sütun).

> **Ders sonrası not:** Hoca kesinliği sözlü olarak "TP bölü FP" gibi söyledi (00:35:18); doğrusu ekrandaki formüldür: $TP/(TP+FP)$.

## 9. Dengesiz Veride Doğruluk Tuzağı

Slayttaki karışıklık matrisi bir dolandırıcılık (fraud) problemine aittir (ekrandan, 00:35:00):

| Tahmin \ Referans | 0 (normal) | 1 (dolandırıcılık) |
|---|---|---|
| 0 | 614 | 14 |
| 1 | 0 | 0 |

Doğruluk: 0.9777. 614 kayıt normal müşteridir, 14 kayıt dolandırıcılıktır.

Hoca sordu: %97 doğruluktan çok mutlu olmalısınız, çok iyi, değil mi? Bir öğrenci bunun aşırı uyum olduğunu, doğruluk yüksekse yanlılığın düşük olduğunu ama test sonuçlarının aynı olmayabileceğini, yüksek varyans olabileceğini söyledi. Hoca bu sonuçta beğenmediğimiz bir şey olduğunu ve öğrencinin bunu sezmekte haklı olduğunu söyledi, ama asıl sorunun başka olduğunu gösterdi: model her zaman "normal" tahmin ediyor. Bütün tahminler normaldir, hiç dolandırıcılık tahmini yoktur. Model herkese normal demekle yetinir.

Sorun, veri kümesinin dengesiz (imbalanced) olmasıdır: sınıf dağılımı eşit, benzer ya da orantılı değildir. Model küçük sınıf üzerinde hiç tahmin yapmadan %97,7 doğruluğa ulaşır. Oysa asıl tahmin etmek istediğimiz 614 normal kayıt değil, bu 14 dolandırıcılık vakasıdır. Önemli olan azınlık sınıfını bulmaktır. Bu model %97 doğruluğa rağmen aslında işe yaramaz.

Python ile kontrol: $614/628 = 0.97771$; dolandırıcılık sınıfı için duyarlılık $0/14 = 0$ olur. Bu sınıf için hiç pozitif tahmin olmadığından kesinlik $0/0$ biçimindedir, tanımsızdır (ara adım eklendi).

## 10. Tip 1 ve Tip 2 Hata

Hoca bir başka önemli noktaya geçti: yanlış pozitif ve yanlış negatif, ikisi de hata olsa da genellikle aynı ağırlıkta değildir. Yanlış negatifler çoğu zaman yanlış pozitiflerden daha ciddidir. Yanlış pozitif beklenmedik alarmlara yol açar, ama yanlış negatif daha zararlı olabilir.

Ekrandaki görsel bu ayrımı bir gebelik örneğiyle gösterir (ekrandan, 00:40:00): satırlar tahmin, sütunlar gerçek değerlerdir.

| | Gerçek 1 | Gerçek 0 |
|---|---|---|
| Tahmin 1 | Doğru pozitif: hamile kadına "hamilesiniz" | Yanlış pozitif (tip 1 hata): erkeğe "hamilesiniz" |
| Tahmin 0 | Yanlış negatif (tip 2 hata): hamile kadına "hamile değilsiniz" | Doğru negatif: erkeğe "hamile değilsiniz" |

Hoca kanser örneğiyle açıkladı: yanlış pozitifte sağlıklı birine yanlışlıkla kanser olduğu söylenir; bu kişiyi üzer ve endişelendirir. Yanlış negatifte ise kanser olan birine kanser olmadığı söylenir; bu çok daha zararlıdır. Yanlış pozitife tip 1 hata, yanlış negatife tip 2 hata denir.

> **Hocanın vurgusu:** Tip 2 hata genellikle daha ciddi ya da daha sorunludur ve daha çok kaçınılmak istenir. Özellikle dengesiz veride yüksek duyarlılık (recall), yani az yanlış negatif daha önemlidir: kanser hastalarını dışarıda bırakmak istemeyiz.

## 11. Diğer Ölçütler, ROC Eğrisi ve AUC

Hoca birkaç ek ölçütü de tanımladı:

- **Hata oranı (error rate):** hata sayısının bütün örneklere oranı: $\dfrac{FN+FP}{\text{Total}}$.
- **Yanlış alarm oranı (false alarm rate):** $1 - \text{özgüllük (specificity)}$.
- Yüksek duyarlılığa "kapsayıcı" (inclusive) da denir.

Bu terimler de zaman zaman kullanılır, ama hocanın sınıflandırmada kullandığı ana ölçütler kesinlik, duyarlılık, F1 ve doğruluktur; en sık kullanılanlar bunlardır.

> **Ek bilgi (derste anlatılmadı):** Özgüllük $TN/(TN+FP)$ ile tanımlanır; bu yüzden $1 - \text{özgüllük} = FP/(FP+TN)$, yani yanlış pozitif oranıdır. F1 ölçütü kesinlik ile duyarlılığın harmonik ortalamasıdır: $F_1 = 2PR/(P+R)$.

Bir başka ölçüt ROC eğrisidir (ekrandan, 00:45:00). Soldaki şekilde dikey eksen doğru pozitif oranı (true positive rate), yatay eksen yanlış pozitif oranıdır (false positive rate). Köşegen kesikli çizgi rastgele sınıflandırıcıdır (random classifier). Sol üst köşeden geçen çizgi kusursuz sınıflandırıcıdır (perfect classifier); eğri sol üste yaklaştıkça daha iyi ("better"), köşegenin altına indikçe daha kötüdür ("worse"). Sağdaki şekilde örnek bir ROC eğrisi ve "ROC curve (area = 0.79)" etiketi vardır.

Slayttaki açıklama: ROC eğrileri sınıf dağılımındaki değişime duyarsızdır (class skew independence). Test kümesinde pozitif örneklerin negatiflere oranı değişse de ROC eğrisi değişmez. Bunun nedeni, ROC için kullanılan TP ve FP oranlarının doğruluk, kesinlik gibi diğer ölçütlere göre sınıf dağılımından bağımsız olmasıdır.

Hoca, birden fazla model karşılaştırılırken sol üst köşeye doğru daha yüksekte kalan modellerin duyarlılık açısından daha iyi olduğunu söyledi. Eğri altındaki alan (area under the curve, AUC) da benzer amaçla kullanılır: model eğrisinin kapsadığı alanı gösterir. Toplam alan %100'dür; model kusursuz olsaydı neredeyse bütün alanı kaplardı. Model hata yaptıkça eğri köşegene yaklaşır.

## 12. Doğruluk ve Çalışma Süresi

Hoca bu ölçütlerin dikkate alınması gereken tek şey olmadığını, özellikle büyük veride çalışma süresinin de önemli olduğunu söyledi. Ekrandaki tablo (ekrandan, 00:50:00):

| Sınıflandırıcı | Doğruluk | Çalışma süresi |
|---|---|---|
| A | %90 | 80 ms |
| B | %92 | 95 ms |
| C | %95 | 1.500 ms |

Hangisini seçerdiniz? Bir model çalışmak için çok uzun sürerse müşteriler o kadar beklemekten memnun olmayabilir; seçim senaryoya bağlıdır. Hocanın örneği: bir alışveriş sitesinde bir çift ayakkabı almak için iki-üç dakika bekler misiniz, yoksa başka bir rakibe mi gidersiniz? İnsanların internette sabırlı olmadığı ortaya çıkmıştır; özellikle bir web sitesi ya da uygulama kullanırken kimse beklemek istemez.

## 13. Regresyon Modellerinin Değerlendirilmesi

Aradan sonra hoca regresyona geçti. Sınıflandırmada kaç doğru pozitif, kaç yanlış pozitif olduğunu saymak ve doğruluğu hesaplamak kolaydır. Regresyonda ise hedef sürekli bir değerdir ve sonsuz sayıda olası değer vardır; bu yüzden hata, gerçek değerle tahmin arasındaki farkla ölçülür.

Her nokta için hata, gerçek değer $y_i$ ile modelin tahmini $f_i$ (ya da $y_i'$) arasındaki farktır. Toplam hata, bütün noktalar için bu farkların karelerinin toplamıdır:

$$\sum_{i=1}^{n} (y_i - f_i)^2$$

Bunun ortalaması ortalama kare hata (MSE), karekökü ise kök ortalama kare hatadır (RMSE). Kısaca model, tahmin hatalarının toplamıyla değerlendirilir; hata, tahmin ile gerçek değer arasındaki farktır.

### 13.1 $R^2$

$R^2$, modelin veriye ne kadar iyi uyduğunu gösteren yararlı bir ölçüttür; doğruluğa benzer ve yükseği daha iyidir. Hoca tahtada bir saçılım grafiği çizerek açıkladı (ekrandan, 01:15:00): yatay eksen $x$, dikey eksen $y$ olsun ve noktalardan bir regresyon doğrusu geçsin. Elimizde hiç model olmasaydı ve herhangi bir $x$ için $y$'yi tahmin etmemiz istenseydi, en güvenli tahmin $y$'nin ortalaması olurdu. Bir regresyon modeli geliştirdiğimizde, doğru hatayı en aza indirecek biçimde noktaların arasından geçer. Modelin hatası doğrudan noktalara olan uzaklıklardır, yani $\sum (y_i - y_i')^2$.

$R^2$, modelin bu ortalama tahminine göre ne kadar daha iyi olduğunu gösterir. $R^2 = 0$, doğrunun tam olarak ortalama üzerinde olduğu, yani modelin ortalamadan farksız olduğu anlamına gelir. $R^2 = 1$ ise bütün noktaların regresyon doğrusunun üzerinde olduğu, hiç boşluk kalmadığı anlamına gelir.

> **Ders sonrası not:** Hoca $R^2$'yi "model hatalarının toplamı bölü bağımlı değişkendeki varyans" diye tarif etti (01:14:12). Büyük olasılıkla kastettiği standart tanımdır: $R^2 = 1 - \dfrac{\sum (y_i - f_i)^2}{\sum (y_i - \bar{y})^2}$. Oran tek başına hatanın varyansa oranıdır; $R^2$ bu oranın 1'den çıkarılmasıyla bulunur.

### 13.2 MSE, RMSE ve MAPE

Ekrandaki slayt (ekrandan, 01:20:00) üç ölçütün formülünü ve bir örnek grafik için değerlerini verir:

| Ölçüt | Formül | Slayttaki değer |
|---|---|---|
| Mean Squared Error (MSE) | $\frac{1}{n}\sum (y_i - f_i)^2$ | 7.96 |
| Root Mean Squared Error (RMSE) | $\sqrt{\frac{1}{n}\sum (y_i - f_i)^2}$ | 2.82 |
| Mean Absolute Percentage Error (MAPE) | $\left(\frac{1}{n}\sum \left\lvert\frac{y_i - f_i}{y_i}\right\rvert\right) \cdot 100$ | %120 |

Grafikte $x = -1, -0.5, 0, 0.5, 1$ noktalarında beş gözlem, kırmızı bir regresyon doğrusu, $y = 5$ civarında kesikli ortalama çizgisi ve noktalardan doğruya inen hata çizgileri vardır. Python ile kontrol: $\sqrt{7.96} = 2.821$, RMSE değeriyle tutarlıdır.

Hoca MAPE için şunu ekledi: bu değerin 0 ile 100 arasında olması beklenir, ama 100'ü geçebilir. Bu iyi bir durum değildir; yalnız tahmin hataları normal tahminlerden çok daha büyükse, yani tahminler gerçek değerlerden çok uzaksa olur.

Özetle regresyon modellerinde ortalama kare hata, ortalama yüzde hata, ortalama mutlak hata, mutlak yüzde hata ve kök ortalama kare hata kullanılabilir. Genellikle bu ölçütlerin bir birleşimi kullanılır. İyi bir model yüksek tahmin gücüne ve açıklayıcı güce sahip olmalıdır: $R^2$ yüksek, kök ortalama kare hata ve ortalama yüzde hata düşük olmalıdır. Sınıflandırmada olduğu gibi daha iyi modeli bulmak için çapraz doğrulama kullanmak daha iyidir.

## 14. Dengesiz Veri İçin Örnekleme Yöntemleri

Dengesiz veride çoğu zaman azınlık sınıfı hakkında daha çok şey öğrenmek isteriz; çünkü bunlar genellikle incelemek istediğimiz anomalilerdir ya da ciddi vakalardır: dolandırıcılık, IoT ortamında bir makinenin arızalanması, montaj hattının çöktüğü kestirimci bakım durumları. Örneğin müşterilerin %99'u normal olup dolandırıcılık yapmıyor olabilir, ama %1'i yapar ve bu dolandırıcılıkların maliyeti çok büyüktür. Makine öğrenmesi modellerinin bunları daha iyi yakalamasını nasıl sağlarız? Sınıfların örneklemesinin eşit ya da benzer dağılması için farklı stratejiler vardır.

### 14.1 Rastgele aşırı örnekleme (ROS)

Ekrandaki "Random Over-sampling (ROS)" slaytında (ekrandan, 01:25:00) 10 kayıtlık bir veri vardır. Kayıt 1-6 eğitim, 7-10 test kümesidir. Özgün veride eğitim kümesinde kayıt 1 ve 4 dolandırıcılık (Fraud), diğerleri normaldir (No fraud); test kümesinde kayıt 9 dolandırıcılıktır. Aşırı örneklenmiş veride eğitim kümesindeki dolandırıcılık kayıtları çoğaltılır: kayıt 1 ve 4 ikişer kez yer alır, böylece eğitim kümesi 8 satıra çıkar (4 dolandırıcılık, 4 normal). Test kümesi (7, 8, 9, 10) değişmeden kalır.

Hoca bu noktada ne yapılması gerektiğini sordu; bir öğrenci, modeli dengeli eğitim verisiyle kurduğumuz için test verisinin eğitimi etkilemeyeceğini söyledi. Hoca, test verisinin gerçek dünya durumunu temsil etmesi gerektiğini, yeniden örneklemenin yalnız eğitim verisine uygulandığını ve bunun önemli olduğunu vurguladı.

<!-- BELİRSİZ: Hocanın 01:25:58'deki sorusunun tam metni ve cevabın ayrıntısı altyazıda anlaşılmıyor; anlatım slayttaki test kümesinin değişmeden kalmasına göre kuruldu. -->

### 14.2 Rastgele eksik örnekleme

Rastgele eksik örnekleme (random undersampling) ise dolandırıcılık olmayan, yani normal kayıtların bir kısmını azaltır; böylece veri kümesinde eşit ya da benzer bir dağılım elde edilir. Dolandırıcılık kayıtlarının sayısını azaltamayacağımız için normal kayıtları azaltırız.

Python'da dengesiz veri için kullanılabilecek kütüphaneler vardır; hoca scikit-learn ekosisteminde bunları uygulamak için iyi bir ardışık düzen bulunduğunu söyledi.

### 14.3 SMOTE

Sentetik veri üretimi için yararlı bir başka strateji SMOTE'dir (Synthetic Minority Oversampling). Ekrandaki slayt yöntemi iki adımda gösterir (ekrandan, 01:30:00). Grafikte yatay eksen tutar (amount, \$), dikey eksen tutar/bakiye oranıdır (amount / balance); kırmızı noktalar dolandırıcılık (isFraud = true), mavi noktalar normal kayıtlardır.

1. Adım: $X$ (Tim) noktasının $K$ en yakın dolandırıcılık komşusu bulunur; örnekte $K = 4$: $X_1, X_2, X_3, X_4$.
2. Adım: Tim'in en yakın komşularından biri rastgele seçilir; örnekte $X_4$ (Bart).

Ardından bu iki nokta arasında yeni bir nokta üretilir. Yeni nokta, 0 ile 1 arasında rastgele bir oranla bir uca ya da öbürüne daha yakın konumlanır. Hoca oranı 0.6 alarak örnek verdi: yeni nokta Tim'den 0.6, Bart'tan 0.4 oranında pay alır.

> **Ek bilgi (derste anlatılmadı):** Standart SMOTE'de yeni nokta $x_{\text{yeni}} = x + \lambda\,(x_{\text{komşu}} - x)$, $\lambda \in [0, 1]$ biçiminde üretilir; yani nokta iki örneği birleştiren doğru parçası üzerindedir. Hocanın "0.6 Tim, 0.4 Bart" anlatımı bu ağırlıklandırmanın bir okunuşudur.

Hoca SMOTE'nin de kullanılabileceğini ve dengesiz veri kümelerinde iyi bir fikir olduğunu söyledi.

## 15. Python'da Ardışık Düzen (Pipeline)

Python'da olağan modelleme şöyledir: bir model seçilir ve örneklenir (instantiate), modele veri verilerek `fit` ile eğitilir, sonra tahmin yapılır. Birden fazla model ya da yöntem uygulanacaksa bir ardışık düzen (pipeline) kurulabilir. imbalanced-learn kütüphanesinde içe aktarılabilecek bir pipeline vardır. Pipeline ile örneğin önce PCA, sonra SMOTE, sonra lojistik regresyon gibi birden fazla strateji sırayla tanımlanır; model `fit` edildiğinde bu adımlar verilen sırayla uygulanır.

<!-- BELİRSİZ: Hoca adımların sırasını bir kez "PCA, SMOTE, lojistik regresyon", bir kez "SMOTE, PCA, lojistik regresyon" olarak söyledi (01:33:25 - 01:33:39). Ekranda gösterilen kod karelerde yok. -->

> **Ek bilgi (derste anlatılmadı):** imbalanced-learn'ün `Pipeline` sınıfı, yeniden örnekleme adımlarını yalnız `fit` sırasında, yani eğitim verisine uygular; tahmin aşamasında örnekleme yapılmaz. Bu, yeniden örneklemenin yalnız eğitim verisine uygulanması kuralıyla uyumludur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:50): Bir sinir ağı için farklı hiperparametre birleşimleri (batch boyutu, nöron sayısı, katman sayısı, optimizasyon, aktivasyon) denenip test kümesinde en yüksek doğruluğu (%85) veren birleşim seçiliyor. Bu stratejide yanlış olan nedir? Bulunan doğruluk gerçek dünya tahmini midir?

> **Çözüm:** Hayır. Hiperparametreler test kümesindeki sonuca bakılarak seçildiği için bu doğruluk yalnız o test kümesine özgüdür. Hiperparametreleri seçmek için ayrı bir doğrulama kümesi kullanılmalı, son performans hiç dokunulmamış bir test kümesinde ölçülmelidir (örneğin yaklaşık %60 eğitim, %20 doğrulama, %20 test).

**Soru 2** (ekrandan, 00:35:00): Aşağıdaki karışıklık matrisine sahip modelin doğruluğu 0.9777'dir. Bu sonuçtan memnun olmalı mıyız?

| Tahmin \ Referans | 0 | 1 |
|---|---|---|
| 0 | 614 | 14 |
| 1 | 0 | 0 |

> **Çözüm:** Hayır. Model bütün kayıtları 0 (normal) olarak tahmin ediyor; doğruluk $614/628 \approx 0.9777$ yalnızca veri dengesiz olduğu için yüksek. Asıl yakalanmak istenen 14 dolandırıcılık kaydının hiçbiri bulunamıyor: bu sınıf için duyarlılık $0/14 = 0$. Model kullanışsızdır; dengesiz veride doğruluk yerine duyarlılık, kesinlik ve F1 gibi ölçütlere bakılmalıdır.

**Soru 3** (ekrandan, 00:50:00): Doğrulukları ve çalışma süreleri A: %90 / 80 ms, B: %92 / 95 ms, C: %95 / 1.500 ms olan üç sınıflandırıcıdan hangisini seçerdiniz?

> **Çözüm:** Hocanın cevabı senaryoya bağlı olduğudur. C en doğru modeldir ama yaklaşık 16 kat daha yavaştır; kullanıcıya dönük ve beklemeye tahammülün düşük olduğu uygulamalarda (örneğin bir alışveriş sitesi) A ya da B daha uygun olabilir. Doğruluk farkı çok kritikse ve süre önemli değilse C seçilebilir.

**Soru 4** (ekrandan, 01:20:00): Slayttaki regresyon örneğinde MSE = 7.96 verilmiştir. RMSE nedir?

> **Çözüm:** $\text{RMSE} = \sqrt{\text{MSE}} = \sqrt{7.96} \approx 2.82$ (slayttaki değerle aynı; python ile doğrulandı).

**Soru 5** (derste sözlü, 01:25:58): Dengesiz bir veri kümesinde rastgele aşırı örnekleme uygulanırken test kümesine ne yapılmalıdır?

> **Çözüm:** Test kümesine dokunulmaz. Yeniden örnekleme yalnız eğitim verisine uygulanır; test verisi gerçek dünyadaki dağılımı temsil etmelidir. Slayttaki örnekte de eğitim kümesindeki dolandırıcılık kayıtları (1 ve 4) çoğaltılmış, test kümesi (7-10) olduğu gibi bırakılmıştır.

<!-- BELİRSİZ: Soru 5'in sözlü metni altyazıda tam çıkmıyor; soru slayt ve hocanın cevabından kuruldu. -->

## Dersin Toparlaması

Bu derste bir modelin gerçekten iyi olup olmadığının nasıl anlaşılacağı ele alındı. Eğitim verisindeki başarı yanıltıcıdır: karmaşıklık arttıkça eğitim hatası düşerken test hatası yükselir ve aşırı uyum ortaya çıkar. Yansız bir başarı tahmini için K-katlı çapraz doğrulama, hiperparametre seçimi için ayrı bir doğrulama kümesi kullanılır; çok sayıda hiperparametrede ızgara araması yerine rastgele ya da Bayesçi arama tercih edilir. Sınıflandırmada karışıklık matrisinden doğruluk, kesinlik, duyarlılık ve F1 hesaplanır; ROC eğrisi ve AUC sınıf dağılımından bağımsız bir karşılaştırma sağlar, ayrıca doğruluğun yanında çalışma süresi de gözetilmelidir. Regresyonda MSE, RMSE, MAPE ve $R^2$ kullanılır.

Dengesiz veride yüksek doğruluk yanıltıcı olabilir; azınlık sınıfını yakalamak için duyarlılık öne çıkar ve yanlış negatifler genelde daha ciddidir. Eğitim verisi rastgele aşırı örnekleme, rastgele eksik örnekleme ya da SMOTE ile dengelenebilir; test verisine dokunulmaz. Bu adımlar Python'da imbalanced-learn ardışık düzeniyle birlikte uygulanabilir. Bu ders dönemin son dersiydi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
