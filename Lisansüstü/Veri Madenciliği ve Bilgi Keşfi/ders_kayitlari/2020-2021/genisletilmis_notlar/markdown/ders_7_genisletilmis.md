# Ders 7 Genişletilmiş Notu: Model Değerlendirme, Dengesiz Veri ve k-En Yakın Komşu Sınıflandırıcı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Model Tahmini ve Veri Bölme
- 2. Veri Bölme Yöntemleri
- 3. Sınıf Karışıklık Matrisi ve Doğruluk
- 4. Precision, Recall ve F-Measure
- 5. Dengesiz Sınıf Problemi ve Ek Ölçüler
- 6. ROC Eğrisi
- 7. Dengesiz Sınıf Problemiyle Başa Çıkma
- 8. Dört Sınıflı Bir Karışıklık Matrisi Üzerinde Alıştırma
- 9. Örnek Tabanlı Öğrenme ve k-En Yakın Komşu
- Örnek Sorular

## 1. Model Tahmini ve Veri Bölme

Bu derste üç başlık işlendi: model tahmini ve sınıflayıcı doğruluk ölçüleri (Model Estimation and Classifier Accuracy Measure), dengesiz veri (imbalanced data), yani sınıflara dengeli dağılmamış veriyle nasıl çalışılacağı, ve üçüncü sınıflayıcı olarak k-en yakın komşu (k-NN) sınıflayıcısı.

### 1.1 Eğitim ve test kümesi

Bir önceki derste karar ağaçlarıyla sınıflama konuşulurken veri setinden eğitim kümesi (training set) ve test kümesi (test set) oluşturmak gerektiği söylenmişti. Etiketli veri ikiye ayrılır. Eğitim kümesi, bir öğrenme algoritmasıyla model kurmak için kullanılır. Kurulan modele test örnekleri verilir ve bunların sınıfları tahmin edilir; tahminler gerçek etiketlerle karşılaştırılarak modelin ne kadar başarılı olduğu ölçülür.

Slayttaki ilk şemada veri seti yalnız iki parçaya ayrılmıştır: büyük parça eğitim verisi ("Train Model"), daha küçük parça test verisidir ("Evaluate Model") (ekrandan, 00:25:00). Hiçbir parametre iyileştirme ihtiyacı olmayan çalışmalarda bu iki parça yeterlidir.

### 1.2 Doğrulama kümesi

Bazı yöntemlerde ince ayar gerekir. Geliştirilen modelin parametrelerinin seçimi için bir çalışma yapılacaksa bir de doğrulama veri seti (validation dataset) olmalıdır. Slayttaki ikinci şema veriyi üçe böler (ekrandan, 00:25:00):

- Eğitim (TRAIN): birden çok model eğitilir (ör. lojistik regresyon, karar ağacı, KNN).
- Doğrulama (VALIDATION): modeller doğrulanır; hiperparametreler ayarlanır ve en iyi model seçilir (ör. lojistik regresyon).
- Test (TEST): seçilen model değerlendirilir; son başarı çeşitli metriklerle (ör. karışıklık matrisi) ölçülür.

### 1.3 Aşırı öğrenme

Aşırı öğrenme (model overfitting) önceki derste konuşulmuştu. Slayta göre iyi bir sınıflandırma modeli yalnız eğitim verisine iyi uymakla kalmamalı, daha önce görmediği kayıtları da doğru sınıflamalıdır; yani hem düşük eğitim hatası hem düşük genelleme hatası olmalıdır. Eğitim verisine fazla iyi uyan bir model, eğitim hatası daha yüksek bir modelden daha kötü genelleme hatası verebilir; bu duruma aşırı öğrenme denir (ekrandan, 00:35:00).

Hocaya göre bu sorun genelde eğitim örneği sayısının az olmasından ya da modelin aşırı öğrenip daha karmaşık hale gelmesinden doğar. Kaçınmak için eğitim kümesindeki örnek sayısı artırılabilir ya da model çok fazla iterasyonla eğitilmek yerine daha az iterasyonla denenebilir.

### 1.4 Bölme oranı neden önemli

Verinin nasıl parçalanacağı önemli bir sorudur. Eğitim kümesi az olursa geliştirilen modelin genelleme yeteneği düşük olur. Eğitim kümesi büyük, test kümesi küçük olursa bu kez tahmin edilen hata oranına (estimated error rate) duyulan güven düşük olur.

## 2. Veri Bölme Yöntemleri

Hoca veri bölmede kullanılan beş yöntemi anlattı.

### 2.1 Resubstitution

Verinin tamamıyla model eğitilir ve aynı veriyle test edilir. Bu çok anlamlı bir uygulama değildir ve gerçek problemlerde pek kullanılmaz: sistemin başarısı yüksek, hatası düşük görünür ama gerçek bir test verisiyle karşılaşınca gerçekçi bir sonuç vermez.

### 2.2 Holdout

Verinin yarısı ya da zaman zaman üçte ikisi eğitim için, kalanı test için kullanılır. Eğitim ve test verisi birbirinden ayrı tutulduğu için hata oranı daha yüksek (daha gerçekçi) çıkar. Eksiği şudur: veri azsa verinin tamamı test ortamında görülmemiş olur.

### 2.3 Leave-one-out

$n$ örneğin $n-1$ tanesi eğitim için kullanılır, kalan bir örnek teste ayrılır. Her seferinde bir örnek dışarıda bırakılır, kalan $n-1$ örnekle model kurulur ve dışarıda bırakılan örnekle test edilir. Bu yüzden $n$ kez yeniden model kurmak gerekir; yapı karmaşıklaşır ve işlem maliyeti artar. Veri seti az sayıda örnekten oluşuyorsa ve veriyi artırma imkânı yoksa tercih edilir. Örneğin yalnız 150 örnekli, üç sınıflı küçük bir problemde bu yapı tercih edilebilir.

### 2.4 k-katlı çapraz doğrulama

Çok miktarda veri olduğunda leave-one-out yerine k-katlı çapraz doğrulama (k-fold cross validation) kullanılır. Slayta göre bu yaklaşım holdout ile leave-one-out arasında bir uzlaşmadır: eldeki örnekler $P$ ayrık alt kümeye bölünür ($1 \le P \le n$), $P-1$ alt küme eğitim için, kalan alt küme test için kullanılır. Slayt bunu pratikte en çok kullanılan yöntem olarak niteler (ekrandan, 00:40:00).

Slayttaki 5-katlı örnek şöyledir:

```text
Split 1: [Fold 1 test ] Fold 2  Fold 3  Fold 4  Fold 5   -> Metric 1
Split 2:  Fold 1 [Fold 2 test ] Fold 3  Fold 4  Fold 5   -> Metric 2
Split 3:  Fold 1  Fold 2 [Fold 3 test ] Fold 4  Fold 5   -> Metric 3
Split 4:  Fold 1  Fold 2  Fold 3 [Fold 4 test ] Fold 5   -> Metric 4
Split 5:  Fold 1  Fold 2  Fold 3  Fold 4 [Fold 5 test ]  -> Metric 5
```

Her bölmede verinin beşte dördü eğitim, beşte biri test için kullanılır ve sistemin performansı not edilir. Bir sonraki bölmede test parçasının yeri değişir: daha önce eğitimde kullanılan bir parça teste ayrılır. Böylece yalnız beş kez model kurmak yeterli olur. Nihai karar verilirken beş bölmede bulunan metriklerin (accuracy, precision, recall) ortalaması alınır.

### 2.5 Bootstrap

Bootstrap yöntemi eldeki verinin yapısına bakarak yeniden örnekleme (resampling) ile yeni örnekler üretir. Üretilen örnekler orijinal veriye, daha doğrusu verinin orijinal dağılımına benzemek zorundadır. Slayttaki örnekte popülasyonun dağılım grafiği ve ona benzeyen yeniden örneklenmiş dağılımlar gösterilerek verinin nasıl çoğaltıldığı anlatılmıştır. <!-- BELİRSİZ: Bootstrap slaydının grafiği karelerde görülmedi. -->

## 3. Sınıf Karışıklık Matrisi ve Doğruluk

### 3.1 Matrisin yapısı

Model tahmini bir sınıf karışıklık matrisi (class confusion matrix) ile gösterilir. İki sınıflı sınıflayıcılara ikili sınıflayıcı (binary classifier) da denir. İki sınıf, örneğin müşteri kaybı (churn) analizinde "churn" ve "non-churn", ya da önceki derslerdeki "bilgisayar alacak mı" örneğinde bilgisayar alacak grup (pozitif, "yes") ve almayacak grup (negatif, "no") olabilir.

Hocanın tercih ettiği düzende satırlar gerçek sınıfı (actual class), sütunlar tahmin edilen sınıfı (predicted class) gösterir. Farklı kaynaklarda bunların yeri değişebilir; buna dikkat edilmelidir (ekrandan, 00:45:00).

| Gerçek \ Tahmin | Class = Yes | Class = No |
|---|---|---|
| Class = Yes | a (TP) | b (FN) |
| Class = No | c (FP) | d (TN) |

- TP (true positive): gerçekte pozitif olup sınıflayıcının da pozitif dediği örnekler.
- FP (false positive): gerçekte negatif olduğu halde sınıflayıcının pozitif dediği örnekler.
- FN (false negative): gerçekte pozitif olduğu halde sınıflayıcının negatif dediği, yani hatalı sınıflanan örnekler.
- TN (true negative): gerçekte negatif olup sınıflayıcının da negatif dediği örnekler.

Ana köşegendeki ($a$ ve $d$) değerlerin büyük, diğer gözlerin olabildiğince küçük olması istenir.

### 3.2 Doğruluk

En yaygın ölçü doğruluktur (accuracy): ana köşegendeki değerlerin toplamı bölü matristeki bütün değerlerin toplamı (ekrandan, 00:45:00).

$$\text{Accuracy} = \frac{a+d}{a+b+c+d} = \frac{TP+TN}{TP+TN+FP+FN}$$

Hoca sağdaki gösterimi daha çok tercih ettiğini söyledi.

### 3.3 Doğruluğun sorunu

Doğruluk tek başına yetersiz bir ölçüdür. Slayttaki örnekte iki sınıflı bir problemde "no" sınıfına ait örnekler bütün örneklerin yaklaşık %99'unu oluşturur. Böyle dengesiz (unbalanced) bir veride sınıflayıcı gelen her test örneğine "no" derse doğruluğu zaten yaklaşık %99 olur, ama azınlık sınıfından tek örnek bulamaz. Bu yüzden ek olarak precision, recall ve bu ikisinin harmonik ortalaması olan F-measure kullanılır. <!-- BELİRSİZ: "Problem with Accuracy" slaydındaki örnek sayıları karede okunamadı; altyazıda "1000 örnekten 990'ı" ve "%99" geçiyor. -->

## 4. Precision, Recall ve F-Measure

### 4.1 Tanımlar

Slayttaki tanımlar şunlardır (ekrandan, 00:50:00):

$$\text{Precision}\ (p) = \frac{a}{a+c} \qquad \text{Recall}\ (r) = \frac{a}{a+b} \qquad F = \frac{2rp}{r+p} = \frac{2a}{2a+b+c}$$

Bu değerler pozitif sınıf ("Class = Yes") için yazılmıştır. Hoca tanımları matris üzerinde işaretleyerek açıkladı:

- Precision, $a$'yı sütun toplamına ($a+c$) oranlar: sınıflayıcının "evet" dediklerinin ne kadarı gerçekten evet sınıfına aittir.
- Recall, $a$'yı satır toplamına ($a+b$) oranlar: gerçekte evet sınıfına ait örneklerin ne kadarı bulunmuştur.
- F-measure, precision ile recall'un harmonik ortalamasıdır. İkisi ayrı ayrı değer gösterir; biri çok iyiyken diğeri kötü olabilir. Sistemin başarısını tek sayıyla ifade etmek için F-measure kullanılır.

> **Hocanın vurgusu:** Matris 2'ye 2 değil de 4'e 4 ya da 5'e 5 olsa da her sınıf için ayrı ayrı precision ve recall, aynı doğrultularda toplamlar alınarak yazılabilmelidir. Hoca bunu yapabilmenizi beklediğini açıkça söyledi.

Örneğin "no" sınıfı için precision yazılacaksa, "no" sütunundaki doğru sayısı o sütunun toplamına oranlanır.

**Soru:** Üç sınıf varsa her sınıf için ayrı hesaplanan değerlerin ortalaması mı alınır, modelin genel başarısı nasıl ölçülür? **Cevap:** Değerler bir tabloya oturtularak karşılaştırılır. F-measure da her sınıf için ayrı çıkar. Her sınıf ayrı yorumlanmalıdır; ilgilenilen sınıf hangisiyse onun precision ve recall değerlerine odaklanmak gerekebilir.

### 4.2 İki örnek: aynı dağılım, farklı modeller

Slayttaki iki matriste de gerçekte 10 "evet" ve 990 "hayır" örneği vardır (satır toplamları); bu, örneğin müşteri kaybı analizinde görülebilecek dengesiz bir veridir: ayrılan müşteri sayısı kalanlardan belirgin biçimde azdır (ekrandan, 00:55:00).

Birinci model:

| Gerçek \ Tahmin | Yes | No |
|---|---|---|
| Yes | 10 | 0 |
| No | 10 | 980 |

- Precision $= \dfrac{10}{10+10} = 0.5$
- Recall $= \dfrac{10}{10+0} = 1$
- F-measure: slaytta $\dfrac{2 \cdot 1 \cdot 0.5}{1+0.5} = 0.62$ yazılıdır.
- Accuracy $= \dfrac{990}{1000} = 0.99$

İkinci model:

| Gerçek \ Tahmin | Yes | No |
|---|---|---|
| Yes | 1 | 9 |
| No | 0 | 990 |

- Precision $= \dfrac{1}{1+0} = 1$
- Recall $= \dfrac{1}{1+9} = 0.1$
- F-measure $= \dfrac{2 \cdot 0.1 \cdot 1}{1+0.1} = 0.18$
- Accuracy $= \dfrac{991}{1000} = 0.991$

Yalnız doğruluğa bakılsaydı birinci model %99 başarılı görünürdü. Birinci model gerçekte "evet" olan 10 örneğin hepsini bulmuş (recall = 1), ama "hayır" sınıfından 10 örneği de "evet" sınıfına koyduğu için precision 0.5'te kalmıştır. İkinci model "hayır" sınıfındaki başarısını artırmış ama 10 "evet" örneğinden yalnız birini bulmuş; recall %10'a, F-measure %18'e düşmüştür. İki model karşılaştırıldığında birinci model daha iyidir.

> **Ders sonrası not:** Birinci modelin F-measure değeri slaytta 0.62 yazılıdır; formül $2 \cdot 1 \cdot 0.5/(1+0.5) = 1/1.5 \approx 0.667$ verir (python ile kontrol edildi). Hoca ayrıca bir yerde birinci modelin precision'ını "%5" dedi; doğrusu 0.5, yani %50'dir (hemen ardından kendisi de %50 dedi).

**Soru:** Recall'un 1 çıkması nasıl yorumlanır? **Cevap:** Recall satır doğrultusunda toplam alınarak yazılır. Evet sınıfına ait toplam 10 örnek vardır ve sınıflayıcı 10'unu da bulup "evet" demiştir; bu yüzden recall 1'dir. Ama sınıflayıcı 10 "hayır" örneğini de evet sınıfına koymuştur; bunu da precision gösterir. Biri satır, öbürü sütun doğrultusunda toplam alınarak bulunur.

> **Ders sonrası not:** Aynı soru-cevabın devamında bir öğrenci recall = 1'i "sınıflayıcının hayır dediklerinin hepsi gerçekten hayır" diye yorumladı; hoca da recall'un "evet dediklerinin tamamının gerçekten evet sınıfına ait olduğunu" söylediğini belirtti. Bu ikinci ifade precision'ın tanımıdır. Recall = 1, gerçekte evet olan bütün örneklerin bulunduğu ($b = FN = 0$) anlamına gelir. $FN = 0$ olduğu için sınıflayıcının "hayır" dediklerinin hepsi gerçekten hayırdır; öğrencinin yorumu bu örnekte doğru bir sonuçtur, ama recall'un kendisinin değil bu sonucun ifadesidir.

## 5. Dengesiz Sınıf Problemi ve Ek Ölçüler

### 5.1 Problem

Aradan sonra hoca, önceki derste de kullandığı "Introduction to Data Mining" (Tan, Steinbach, Karpatne, Kumar) kitabının slaytlarındaki "Class Imbalance Problem" bölümüne geçti. Slayta göre pek çok sınıflandırma probleminde sınıflar çarpıktır, yani bir sınıfta diğerinden çok daha fazla kayıt vardır (ekrandan, 01:15:00):

- Kredi kartı sahteciliği: sahte işlemler normal kart kullanımının yanında çok seyrektir; binde bir ya da daha az olabilir.
- Saldırı tespiti (intrusion detection): ağa yapılan saldırılar.
- Üretim bandında kusurlu ürünler: nadir görüldüğü için dengesiz veridir.

Bu tür verilerde bir sınıflayıcının yalnız doğruluğuyla ilgilenmek yeterli değildir; değerlendirme metrikleri değiştirilmeli ve artırılmalıdır. Amaç az sayıdaki (örnekte 10 örnekli) "yes" sınıfını doğru ayırt edebilmektir; bu yüzden precision, recall ve F-measure "alternatif ölçüler" olarak mutlaka eklenir.

### 5.2 Dengeli ve dengesiz veride aynı recall

Dengeli bir örnekte (ekrandan, 01:20:00):

| Gerçek \ Tahmin | Yes | No |
|---|---|---|
| Yes | 40 | 10 |
| No | 10 | 40 |

Gerçekte 50 "evet" ve 50 "hayır" vardır. Her iki sınıfta eşit miktarda hata yapılmıştır: 10 "evet" örneği "hayır", 10 "hayır" örneği "evet" tahmin edilmiştir. Precision $40/50 = 0.8$, recall $40/50 = 0.8$, F-measure 0.8, accuracy 0.8'dir.

Bir sonraki örnekte 50 "evet" ve 5000 "hayır" örneği vardır. Recall yine $40/50 = 0.8$'dir. Ama sınıflayıcı 40 gerçek "evet" örneğine "evet" derken 1000 "hayır" örneğine de "evet" demiştir; precision $40/1040$ olur. Doğruluk yaklaşık %80 çıkar, ama F-measure yaklaşık 0.08'dir; bu da modelin aslında başarısız olduğunu söylemeyi kolaylaştırır. <!-- BELİRSİZ: Bu slaydın tablosu karede okunamadı; değerler altyazıdan kuruldu (TN = 4000 varsayımı 5000 hayır örneğinden çıkarıldı). -->

> **Ders sonrası not:** Hoca precision'ı "yaklaşık binde 4" dedi; $40/1040 \approx 0.038$, yani yaklaşık %4'tür. Bu değerle $F = 2 \cdot 0.8 \cdot 0.038/(0.8+0.038) \approx 0.073$ olur; büyük olasılıkla slaytta yuvarlanmış 0.08 yazmaktadır. Doğruluk $(40+4000)/5050 = 0.8$'dir (python ile kontrol edildi).

### 5.3 Sınıflandırma başarımı ölçüleri

Slayt, karışıklık matrisinden türetilen ölçüleri toplu verir (ekrandan, 01:25:00):

$$\text{Accuracy} = \frac{TP+TN}{TP+FN+FP+TN} \qquad \text{ErrorRate} = 1 - \text{accuracy}$$

$$\text{Precision} = \text{Positive Predictive Value} = \frac{TP}{TP+FP}$$

$$\text{Recall} = \text{Sensitivity} = \text{TP Rate} = \frac{TP}{TP+FN}$$

$$\text{Specificity} = \text{TN Rate} = \frac{TN}{TN+FP}$$

$$\text{FP Rate} = \alpha = \frac{FP}{TN+FP} = 1 - \text{specificity} \qquad \text{FN Rate} = \beta = \frac{FN}{FN+TP} = 1 - \text{sensitivity}$$

$$\text{Power} = \text{sensitivity} = 1 - \beta$$

Slayttaki notlara göre $\alpha$, sıfır hipotezi doğruyken reddedilme olasılığıdır (I. tip hata, yanlış pozitif); $\beta$, sıfır hipotezi yanlışken kabul edilme olasılığıdır (II. tip hata, yanlış negatif).

**Soru:** Specificity aslında "no" sınıfının recall'u değil mi? **Cevap:** Evet, aynen öyle; negatif sınıf için recall değeridir.

**Soru:** Recall olması için false positive bölü (false positive + true negative) mi olmalı? **Cevap:** Hayır. Specificity true negative bölü (true negative + false positive)'tir; negatif sınıfın satır toplamına oranlanır, bu yüzden negatif sınıfın recall'udur.

## 6. ROC Eğrisi

### 6.1 Tanım

Sınıflayıcı başarısını ölçmek için kullanılan bir diğer araç ROC (Receiver Operating Characteristic) eğrisidir. Slayta göre tespit oranı (detection rate) ile yanlış alarm oranı (false alarm rate) arasındaki ödünleşimi gösteren grafiksel bir yaklaşımdır. Yatay eksende yanlış pozitif oranı (FPR), dikey eksende doğru pozitif oranı (TPR, yani recall) vardır. 1950'lerde geliştirilmiş, yaygın kullanılan ve kabul görmüş bir değerlendirme aracıdır.

ROC eğrisiyle çalışabilmek için sınıflayıcının sayısal bir çıktı üretmesi gerekir: bir sınıfa ait olma olasılığı gibi bir skor. Bu skor üzerinde bir eşik değeri tanımlanır ve eşik değiştirilerek eğri çizilir. Bayes sınıflayıcısı koşullu olasılık ürettiği için buna uygundur; ama önceki derslerde görülen diğer sınıflayıcılar ayrık etiketler (ya şu sınıf ya bu sınıf) koyuyordu. Her sınıflayıcı sürekli bir çıktı üretemez.

Köşegen doğruya rastgele tahmin (random guess) çizgisi denir. Amaç eğrinin altında kalan alanı en büyük yapan modeli bulmaktır.

### 6.2 Tek boyutlu örnek

Slayttaki örnekte tek boyutlu bir veri setinde iki sınıf (pozitif ve negatif) vardır; $x > t$ olan her nokta pozitif sınıflanır (ekrandan, 01:30:00). Sol grafikte negatif sınıfın (mavi, kesikli) ve pozitif sınıfın (kırmızı) dağılımları, aralarında bir $t$ eşiği görülür. Slayttaki eşikte değerler TPR = 0.5, FNR = 0.5, FPR = 0.12, TNR = 0.88'dir. Eşik dağılımlar üzerinde kaydırıldıkça farklı bir recall ve farklı bir FPR elde edilir; bu noktalar sağdaki kırmızı ROC eğrisini oluşturur.

İdeal eğri sol alt köşeden dikey olarak TPR = 1'e çıkıp oradan yatay olarak sağa giden eğridir; eğri ne kadar yukarıdan giderse model o kadar başarılıdır. Hoca bunu tablette çizerek gösterdi. İdeal durumda eğri altındaki alan 1'dir (birim kare); alan 1'e ne kadar yakınsa model o kadar iyidir.

### 6.3 Model karşılaştırma

"Using ROC for Model Comparison" slaydında hiçbir model diğerinden her yerde üstün değildir: $M_1$ küçük FPR değerlerinde, $M_2$ büyük FPR değerlerinde daha iyidir. Eğri altındaki alan ideal modelde 1, rastgele tahminde 0.5'tir (ekrandan, 01:30:00; slayt küçük resmi).

### 6.4 ROC eğrisinin kurulması (10 örnek)

Hoca bu örneği "çok beğendiği" bir örnek olarak anlattı. 10 örnek için sınıflayıcının verdiği skorlar ve gerçek sınıflar verilmiştir; örneğin skoru 0.95 olan örneğin gerçek sınıfı pozitif, 0.93 olanınki de pozitiftir. Skor, Bayes sınıflayıcısının verdiği bir olasılık ya da bir yapay sinir ağının ürettiği bir değer gibi düşünülebilir.

Adımlar:

- Skorlar küçükten büyüğe sıralanır ve her skorun üstüne örneğin gerçek sınıfı yazılır.
- Her eşik $t$ için skoru $t$'ye eşit ya da büyük olan örneklere pozitif denir.
- TP, FP, TN, FN sayılır; $TPR = TP/(TP+FN)$ ve $FPR = FP/(FP+TN)$ hesaplanır.
- (FPR, TPR) noktası grafiğe işaretlenir ve bir önceki noktaya çizgiyle bağlanır.

Slayttaki tablo (ekrandan, 01:40:00):

| Sınıf | + | − | + | − | − | − | + | − | + | + | |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Eşik ≥ | 0.25 | 0.43 | 0.53 | 0.76 | 0.85 | 0.85 | 0.85 | 0.87 | 0.93 | 0.95 | 1.00 |
| TP | 5 | 4 | 4 | 3 | 3 | 3 | 3 | 2 | 2 | 1 | 0 |
| FP | 5 | 5 | 4 | 4 | 3 | 2 | 1 | 1 | 0 | 0 | 0 |
| TN | 0 | 0 | 1 | 1 | 2 | 3 | 4 | 4 | 5 | 5 | 5 |
| FN | 0 | 1 | 1 | 2 | 2 | 2 | 2 | 3 | 3 | 4 | 5 |
| TPR | 1 | 0.8 | 0.8 | 0.6 | 0.6 | 0.6 | 0.6 | 0.4 | 0.4 | 0.2 | 0 |
| FPR | 1 | 1 | 0.8 | 0.8 | 0.6 | 0.4 | 0.2 | 0.2 | 0 | 0 | 0 |

Hocanın adım adım anlatımı:

- Eşik 0.25: bütün örneklere pozitif denir. Beş pozitif örneğin hepsi doğru (TP = 5), beş negatif örneğin hepsi yanlış (FP = 5) sınıflanır. Negatiflerin hiçbiri bulunamadığı için TN = 0; pozitiflerin hiçbirine negatif denmediği için FN = 0. TPR = 1, FPR = 1; grafikte sağ üst köşe.
- Eşik 0.43: skoru 0.25 olan pozitif örneğe artık negatif denir; FN = 1 olur, TP 5'ten 4'e düşer. TPR = 0.8, FPR = 1.
- Eşik 0.53: skoru 0.43 olan negatif örnek de negatif sınıflanır; TP = 4, FP = 4, TN = 1, FN = 1. TPR = 0.8, FPR = 0.8.
- Eşik artırılmaya devam edildikçe noktalar bulunur ve kırmızı çizgilerle birleştirilir.

Bulunan noktalar birleştirilince basamaklı bir eğri çıkar (ekrandan, 01:40:00). Örnek sayısı 10 olduğu için eğri düzgün değil, kesikli doğrulardan oluşur; daha çok örnek olsa ve skorlar daha küçük aralıklarla ilerlese eğri düzgün bir eğriye yaklaşırdı. Eğri altında kalan alan hesaplanarak 0.5'ten büyük olup olmadığına ve 1'e ne kadar yakın olduğuna bakılabilir.

> **Hocanın vurgusu:** Bu örnek ROC eğrisinin nasıl çizildiğini kavramak için akılda tutulmalıdır.

## 7. Dengesiz Sınıf Problemiyle Başa Çıkma

Slaytta "Handling Class Imbalanced Problem" başlığı altında üç çözüm önerilir.

### 7.1 Sınıf tabanlı sıralama

Sınıf tabanlı sıralamada (class-based ordering) kurallar konabilir ve nadir sınıfın kurallarına daha yüksek öncelik verilir ("rules for rare class have higher priority"). Hoca bunun kolay olmadığını, ama az sayıda örneği olan sınıfa bir ağırlık eklemek gibi düşünülebileceğini söyledi.

### 7.2 Maliyete duyarlı sınıflandırma

Maliyete duyarlı sınıflandırmada (cost-sensitive classification) karışıklık matrisine benzeyen bir maliyet matrisi (cost matrix) hazırlanır. Nadir sınıfın hatasına çok büyük bir maliyet tanımlanır. Slayttaki örnek (ekrandan, 01:45:00):

Maliyet matrisi $C(i,j)$ (satır gerçek, sütun tahmin):

| $C(i,j)$ | + | − |
|---|---|---|
| + | −1 | 100 |
| − | 1 | 0 |

Pozitif bir örneğe negatif denmesinin maliyeti 100'dür; diğer gözler 1 civarında (−1, 1, 0) sayılardır.

İki modelin karışıklık matrisleri:

| $M_1$ | + | − |
|---|---|---|
| + | 150 | 40 |
| − | 60 | 250 |

| $M_2$ | + | − |
|---|---|---|
| + | 250 | 45 |
| − | 5 | 200 |

Maliyet, karışıklık matrisinin her gözü maliyet matrisinin karşılık gelen gözüyle çarpılıp toplanarak bulunur:

- $M_1$: accuracy $= (150+250)/500 = 0.80$; maliyet $= 150 \cdot (-1) + 40 \cdot 100 + 60 \cdot 1 + 250 \cdot 0 = -150 + 4000 + 60 = 3910$.
- $M_2$: accuracy $= (250+200)/500 = 0.90$; maliyet $= 250 \cdot (-1) + 45 \cdot 100 + 5 \cdot 1 + 200 \cdot 0 = -250 + 4500 + 5 = 4255$.

Maliyeti düşük olan model tercih edilir. Doğruluğu daha yüksek olan $M_2$, FN gözündeki hatalar 100 katsayısıyla çarpıldığı için daha pahalıdır. Hoca bunu müşteri kaybı tahminiyle açıkladı: amaç ayrılacak müşterileri doğru bulmaksa, FN gözündeki hata bu müşterilerin büyük bölümünü kaçırmak demektir; bu yüzden oraya ciddi bir maliyet katsayısı atanır.

Hoca, iki matrisin gerçek sınıf dağılımlarının farklı olduğunu belirtti. **Soru:** İki modelde de toplam 500 örnek yok mu? **Cevap:** Toplamlar tutuyor, ama $M_1$'de 190 pozitif ve 310 negatif, $M_2$'de 295 pozitif ve 205 negatif örnek var. Hocaya göre bu yüzden örneğin maliyet karşılaştırması tam tutarlı değildir; aynı dağılımla verilseydi daha iyi olurdu.

### 7.3 Örnekleme tabanlı yaklaşımlar

Slayta göre eğitim verisinin dağılımı, nadir sınıf eğitim kümesinde iyi temsil edilecek şekilde değiştirilir (ekrandan, 01:50:00):

- Çoğunluk sınıfında alt örnekleme (undersample the majority class): çok örneği olan sınıftan örnek azaltılır, yaklaşık olarak pozitif sınıfın sayısına getirilir.
- Nadir sınıfta aşırı örnekleme (oversample the rare class): az örneği olan sınıfta örnek sayısı artırılır.

Hoca aşırı örneklemede izlenen bir yolu anlattı: nadir sınıf bir küme gibi düşünülür, kümenin merkez noktası bulunur, bu merkeze göre her boyut için bir standart sapma hesaplanarak bir alan ya da hacim tarif edilir ve yeni örnekler bu hacim içinde üretilir. Dengesiz veride aşırı örneklemenin nasıl yapılacağı başlı başına bir çalışma alanıdır. Her yöntemin avantajları ve dezavantajları vardır; çalışmaya uygun olan seçilmelidir.

> **Hocanın vurgusu:** Dengesiz veri çok önemli ama çoğu zaman atlanan, üzerinde durulmayan bir konudur. Bir çalışmaya başlarken verinin dengeli olup olmadığına mutlaka baştan bakılmalıdır.

## 8. Dört Sınıflı Bir Karışıklık Matrisi Üzerinde Alıştırma

Hoca, precision ve recall'un çok sınıflı durumda nasıl hesaplandığını göstermek için tablette dört sınıflı bir sınıflayıcının ürettiği karışıklık matrisini yazdı ve soruları sohbetten cevaplattı (ekrandan, 02:10:00 ve 02:15:00). Çözümler Örnek Sorular bölümündedir.

| Gerçek \ Tahmin | a | b | c | d | Satır toplamı |
|---|---|---|---|---|---|
| a | 50 | 26 | 20 | 12 | 108 |
| b | 3 | 8 | 2 | 0 | 13 |
| c | 0 | 0 | 4 | 0 | 4 |
| d | 0 | 1 | 0 | 1 | 2 |

Sınıflara dağılım belirgin biçimde dengesizdir. Eğitim kümesinde bir iyileştirme yapılıp yapılmadığı bilinmiyor; matris test sonuçları gibi düşünülebilir.

**Soru:** Sınıflardan hiçbirine konamayan, her şeyi içinde barındıran bir "diğer" sınıfı olsaydı matris 5'e 5 mi olurdu? **Cevap:** Evet, olurdu; bazı problemlerde böyle bir sınıf bulunabilir.

## 9. Örnek Tabanlı Öğrenme ve k-En Yakın Komşu

### 9.1 Örnek tabanlı sınıflandırma

Bu yönteme örnek tabanlı öğrenme (instance-based learning) denir. Slaytta iki örnek verilir:

- Ezberci öğrenici (rote learner): bütün eğitim verisini ezberler ve yalnız bir kaydın öz nitelikleri eğitim örneklerinden biriyle birebir eşleşirse sınıflama yapar. Test örneğiyle %100 örtüşen bir eğitim kaydı bulunursa onun sınıfı verilir; ama böyle bir kayıt her zaman bulunamaz.
- En yakın komşu (nearest neighbor): birebir aynısı bulunamıyorsa ona en çok benzeyen bulunur. Bir test örneğinin en yakın $k$ komşusu bulunur ve sınıflama bunlar üzerinden yapılır.

Slayttaki benzetme: ördek gibi yürüyor ve ördek gibi vaklıyorsa muhtemelen bir ördektir. Yürüyüş, ses gibi özelliklerin benzerliğinden yola çıkılarak etiket verilir.

### 9.2 Yöntemin işleyişi

İki boyutlu düzlemde pozitif ve negatif sınıfa ait eğitim örnekleri ve bilinmeyen bir kayıt (test örneği) vardır. Test örneğinin bütün eğitim örneklerine uzaklığı hesaplanır, en yakın üç ya da beş komşu alınır; çemberle çizilen alandaki komşuların çoğunluğu hangi sınıftaysa test örneği de o sınıfa atanır.

Slayta göre bir $x$ kaydının $k$ en yakın komşusu, $x$'e en küçük $k$ uzaklığa sahip veri noktalarıdır. Slayttaki üç şekilde aynı $x$ için 1-en yakın, 2-en yakın ve 3-en yakın komşular çemberle gösterilmiştir (ekrandan, 02:20:00). İkili bir sınıflayıcıda eşitlik durumuyla karşılaşmamak için $k$ genelde tek sayı seçilir.

> **Hocanın vurgusu:** k-NN temel sınıflayıcı (base classifier) olarak adlandırılır ve genelde sonuçları iyidir. Geliştirdiğiniz yeni bir modelin başarısını karar ağacı, KNN gibi temel sınıflayıcılarla karşılaştırmanız beklenir.

### 9.3 Voronoi diyagramı

Sınıf etiketleri bilinen iki boyutlu bir eğitim verisinde düzlemdeki her noktanın (hocanın ifadesiyle her pikselin) eğitim örneklerine uzaklığı ölçülerek düzlem bölgelere ayrılabilir; buna Voronoi diyagramı denir. Bir bölgedeki bütün noktalar için en yakın komşu o bölgenin merkezindeki eğitim örneğidir. 1-en yakın komşuya göre sınıflamada, bir bölgeye düşen test örneği o bölgenin merkezindeki örneğin sınıfını alır. Bunu çizmek oldukça maliyetlidir ve gerekli değildir; yalnız çözüm kümesinin nasıl işlediğini göstermek için kullanılan bir diyagramdır.

### 9.4 Uzaklık ölçüsü

Genelde Öklid uzaklığı kullanılır. $n$ boyutlu uzayda $p$ ve $q$ örnekleri için $i$. öz nitelikler arasındaki farkların kareleri toplanıp karekökü alınır:

$$d(p, q) = \sqrt{\sum_{i=1}^{n} (p_i - q_i)^2}$$

Öklid dışında farklı uzaklık ölçüleri de vardır; bunlar ilerleyen derslerde ele alınacaktır.

### 9.5 Sınıf etiketine karar verme

En yakın komşular bulunduktan sonra iki seçenek vardır:

- $k$ en yakın komşunun sınıf etiketleri arasında çoğunluk oyu (majority vote) alınır.
- Oylar uzaklığa göre ağırlıklandırılır; slayttaki ağırlık $w = 1/d^2$'dir, yani uzaklıkla ters orantılıdır. Hoca bunun iyi bir alternatif olduğunu söyledi; ağırlık atamada farklı formüller de kullanılabilir.

### 9.6 k değerinin seçimi

$k$ ayarlanması gereken bir parametredir; en uygun $k$'yı seçmek için eğitim ve test kümesi dışında bir doğrulama kümesi kullanılabilir. Slayta göre (ekrandan, 02:25:00):

- $k$ çok küçükse yöntem gürültü noktalarına duyarlı hale gelir (ör. 1 ya da 3 komşu yetersiz kalabilir).
- $k$ çok büyükse komşuluk başka sınıflardan noktalar içerebilir (ör. 15-20 komşu). Slayttaki şekilde test noktasının hemen çevresinde birkaç pozitif örnek varken büyük çember çok sayıda negatif örneği içine alır.

### 9.7 Ölçekleme

Öz nitelikler uzaklık hesabında baskın olmasın diye ölçeklenmelidir. Örneğin bir öz nitelik 10 bin ile 1 milyon arasında, bir başkası 1.5 ile 1.8 arasında değer alıyorsa büyük değerli öz nitelik uzaklığı belirler. Bunu önlemek için daha önce görülen ölçekleme yöntemleri kullanılır: nümerik öz nitelikler 0-1 aralığına normalize edilir ya da z-score normalizasyonu yapılır.

> **Hocanın vurgusu:** k-NN'de normalizasyon yapmak şarttır.

### 9.8 k-NN'in özellikleri

Slayttaki maddeler:

- k-NN sınıflayıcıları tembel öğrenicidir (lazy learner): karar ağaçlarındaki gibi açık bir model kurmazlar. Her yeni test örneği geldiğinde uzaklıklar hesaplanır, sıralanır ve karar verilir.
- Bilinmeyen kayıtları sınıflamak görece pahalıdır: düzlemin bir köşesindeki bir test örneği için bile bütün eğitim örneklerine uzaklık hesaplanır. Bu karmaşıklık çeşitli tekniklerle azaltılabilir.
- Keyfi biçimli karar sınırları üretebilir.
- Eksik öz nitelikleri ele almak zordur.

Hoca ilk iki-üç maddenin daha önemli olduğunu söyledi.

### 9.9 Hesap maliyetini azaltma: k-d ağaçları

Bütün eğitim örneklerine uzaklık hesaplamaktan kaçınmak için k-d ağaçları (k-d trees) kullanılabilir. Öz niteliklerin alabileceği değer aralıklarında kırılma noktaları tanımlanır: "şu değerden küçükse / büyükse" diye ilerlenerek test örneğinin düştüğü bölge daraltılır, uzaklık yalnız bu bölgedeki (hacimdeki) örneklere hesaplanır.

Hoca bunu tablette şöyle açıkladı: düzlemde pozitif ve negatif örnekler ve yeni bir $x$ test örneği olsun; öz nitelikler $x_1$ ve $x_2$. Önce $x_1$'e göre "şu değerden küçük mü", sonra $x_2$'ye göre "bu değerden küçük mü, büyük mü" kontrol edilir; yalnız bu kontrollerle arama alanı küçük bir bölgeye iner. Yeni kırılma noktalarıyla bölme sürdürülünce $x$ için yalnız o bölgede kalan iki-üç örneğe uzaklık hesaplamak yeterli olur, diğer bölgelerdeki örneklere uzaklık hesaplanmaz.

**Soru:** Kırılma noktaları belirli bir yöntemle mi seçilir, rastgele mi? **Cevap:** Rastgele denemez. Örneğin $x_1$ öz niteliğinin minimum ve maksimum değeri bilinir; ikili aramada olduğu gibi aralık ortadan bölünerek gidilebilir. Noktaların yoğunluğuna bakıp yoğun bölgelerde daha ayrıntılı bölümleme yapmak gibi farklı teknikler de kullanılabilir.

Slaytta ayrıca k-NN için yakınlık grafiği (proximity graph) tabanlı bir yöntemden söz ediliyordu; hoca buna girmedi.

## Örnek Sorular

**Soru 1** (ekrandan, 02:10:00; derste sözlü sorular 02:08:03-02:13:06)

Bir sınıflayıcı aşağıdaki karışıklık matrisini üretmiştir (satırlar gerçek, sütunlar tahmin edilen sınıf):

| Gerçek \ Tahmin | a | b | c | d |
|---|---|---|---|---|
| a | 50 | 26 | 20 | 12 |
| b | 3 | 8 | 2 | 0 |
| c | 0 | 0 | 4 | 0 |
| d | 0 | 1 | 0 | 1 |

(a) Her sınıfa ait toplam örnek sayısı nedir? (b) Doğruluk nedir? (c) A sınıfı için recall ve precision nedir? (d) Hangi sınıfın recall'u 1'dir? (e) C sınıfının precision'ı nedir?

> **Çözüm (derste verildi):**
>
> - (a) Satır toplamları: A = 108, B = 13, C = 4, D = 2. Toplam 127 örnek vardır.
> - (b) Doğru sınıflanan örnekler ana köşegendedir: $50 + 8 + 4 + 1 = 63$. Accuracy $= 63/127$; tahtada 0.49 yazıldı (ekrandan, 02:15:00).
> - (c) A sınıfı için recall satır toplamına oranlanır: $50/108$. Precision sütun toplamına oranlanır: A sütunu $50 + 3 + 0 + 0 = 53$, precision $= 50/53$.
> - (d) Yalnız C sınıfının recall'u 1'dir: C sınıfının 4 örneğinin hepsi C'ye konmuştur ($4/4$).
> - (e) C sütununun toplamı $20 + 2 + 4 + 0 = 26$; precision $= 4/26$.

> **Ders sonrası not:** $63/127 = 0.496 \approx 0.50$'dir; tahtadaki 0.49 kesilmiş bir değerdir. Sayısal değerler: A için recall $\approx 0.463$, precision $\approx 0.943$; C için precision $\approx 0.154$ (python ile kontrol edildi).

**Soru 2** (derste sözlü, 00:54:22)

Slayttaki iki karışıklık matrisinde (Bölüm 4.2) gerçekte "evet" ve "hayır" sınıfına ait kaç örnek vardır?

> **Çözüm (derste verildi):** Gerçek sınıf satırlardadır; satır toplamları alınır. Evet sınıfında $10 + 0 = 10$, hayır sınıfında $10 + 980 = 990$ örnek vardır. Veri dengesizdir.

**Soru 3** (derste sözlü, 01:18:52 ve 01:21:18)

Bölüm 5.2'deki iki örnekte gerçekte evet ve hayır sınıfına ait kaç örnek vardır?

> **Çözüm (derste verildi):** Birinci örnekte 50'ye 50 (dengeli), ikinci örnekte 50'ye 5000 (dengesiz).

## Dersin Toparlaması

Bu derste bir sınıflayıcının nasıl değerlendirileceği ele alındı. Veri eğitim, gerekirse doğrulama ve test kümelerine ayrılır; bölme için resubstitution, holdout, leave-one-out, k-katlı çapraz doğrulama ve bootstrap yöntemleri vardır. Karışıklık matrisinden doğruluk, precision, recall, F-measure, specificity, FPR ve FNR türetilir. Dengesiz veride doğruluk yanıltıcıdır: çoğunluk sınıfını tahmin eden bir model %99 doğruluk alabilir ama azınlık sınıfını hiç bulamaz. Bu yüzden sınıf bazında precision ve recall, F-measure ve eşik değiştirilerek çizilen ROC eğrisi kullanılır. Dengesizlikle başa çıkmak için sınıf tabanlı sıralama, maliyet matrisiyle maliyete duyarlı sınıflandırma ve alt/aşırı örnekleme yöntemleri vardır.

Dersin son bölümünde örnek tabanlı öğrenmeye geçildi. k-en yakın komşu sınıflayıcısı test örneğini, eğitim kümesindeki en yakın $k$ komşusunun çoğunluk (ya da uzaklığa göre ağırlıklı) oyuyla sınıflar. Model kurmayan tembel bir öğrenicidir; ölçekleme şarttır, $k$ doğrulama kümesiyle seçilir ve sınıflama maliyeti k-d ağaçları gibi yöntemlerle azaltılabilir. Hoca, öklid dışındaki uzaklık ölçülerinin ilerleyen derslerde yeri geldikçe ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
