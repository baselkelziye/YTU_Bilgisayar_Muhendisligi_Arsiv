# Ders 9 Genişletilmiş Notu: Dengesiz Sınıf Problemi, ROC Eğrisi ve Veri Bölme Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dengesiz Sınıf Problemi
- 2. Karışıklık Matrisini Okumak
- 3. Doğruluğun Dengesiz Veride Yetersizliği
- 4. Precision, Recall ve F-Measure
- 5. Sayısal Örneklerle Ölçüler
- 6. Specificity, FPR ve FNR
- 7. ROC Eğrisi
- 8. ROC Eğrisini Adım Adım Oluşturmak
- 9. Dengesiz Sınıf Problemini Çözme Yolları
- 10. Model Kestirimi ve Doğrulama Kümesi
- 11. Veri Bölme Yöntemleri
- 12. Python ve scikit-learn ile Uygulama
- Örnek Sorular

## 1. Dengesiz Sınıf Problemi

Ders, sınavdan önceki hafta başlanıp yarım kalan "class imbalance problem" (dengesiz sınıf problemi) slaytıyla açıldı. Elimizdeki veri setinin sınıflara dağılımı dengesizse, yani sınıflardan birinde çok az, diğerinde çok fazla örnek varsa bu tür veriye **skewed data** (bir yana yığılmış veri) denir. Böyle bir veri, modelin başarısını ölçerken ciddi bir sorun çıkarır.

Hoca bu durumun karşımıza çıktığı üç tipik alanı örnek verdi:

- **Kredi kartı sahteciliği:** Kart kullanıcılarının yaklaşık %99'u olağan işlemlerini yaparken işlemlerin %1'i ya da daha azı sahte olabilir.
- **Saldırı tespiti (intrusion detection):** Bir ağa sızmaya çalışanların sayısı, normal kullanıcıların sayısından çok daha azdır.
- **Seri üretim bandında kusurlu ürün tespiti:** Ürünlerin %99'u sağlam çıkarken belki %1'i kusurludur.

Bu tür veri setleriyle çalışırken değerlendirme ölçüsü olarak yalnız doğruluğu (accuracy) kullanmak iyi bir yöntem değildir; başka ölçüleri de devreye sokmak gerekir. Bu ölçülere geçmeden önce karışıklık matrisi hatırlatıldı.

## 2. Karışıklık Matrisini Okumak

İkili sınıflayıcı (binary classifier) için karışıklık matrisi (class confusion matrix) 2x2'lik bir matristir (ekrandan, 00:20:00):

| | Tahmin: Class=Yes | Tahmin: Class=No |
|---|---|---|
| **Gerçek: Class=Yes** | a (TP) | b (FN) |
| **Gerçek: Class=No** | c (FP) | d (TN) |

Gerçek sınıf etiketleri (actual class) satırlar boyunca, tahmin edilen sınıf (predicted class) sütunlar boyunca yerleştirilir. Bu yerleşimden şu toplamlar okunur:

- $a + b$: gerçekte pozitif (Yes) olan örneklerin toplam sayısı (satır toplamı).
- $c + d$: gerçekte negatif (No) olan örneklerin toplam sayısı.
- $a + c$: sınıflayıcının pozitif dediği örneklerin toplam sayısı (sütun toplamı).
- $b + d$: sınıflayıcının negatif dediği örneklerin toplam sayısı.

> **Hocanın vurgusu:** Bu matrisi okuyabilmek çok önemlidir. Bazı kitaplarda ve internet kaynaklarında gerçek ve tahmin edilen sınıfın yerleri değiştirilir. Gerçek sınıfın satırda, tahminin sütunda olduğu bu yerleşimi öğrenirseniz karıştırmazsınız; TP, TN, FP ve FN gözlerinin yerini "gözünüz kapalı" yazabilmelisiniz.

**Soru:** Gerçek "yes" sayısı yalnız $a$ değil mi? **Cevap:** Hayır. Gerçekte pozitif sınıfa ait örneklerin toplamı $a+b$'dir. Sınıflayıcı bunların $a$ kadarını doğru (pozitif), $b$ kadarını yanlış (negatif) tahmin etmiştir.

Doğruluk, matrisin ana köşegenindeki elemanların toplamının tüm elemanların toplamına bölümüdür. Hoca $a, b, c, d$ harfleri yerine TP, FN, FP, TN kavramlarıyla düşünmenin daha doğru olacağını belirtti.

> **Ders sonrası not:** Hoca doğruluğu anlatırken bir yerde "a artı b, doğru sınıflanmış örnek sayısı" dedi; doğrusu ana köşegen toplamı olan $a + d$'dir: $Accuracy = \frac{a+d}{a+b+c+d}$.

## 3. Doğruluğun Dengesiz Veride Yetersizliği

Slayttaki ilk örnekte iki sınıflı bir problemde toplam 10.000 test örneği vardır; bunların 9990'ı Class 0, yalnız 10'u Class 1'dir (ekrandan, 00:25:00). Oran farkı çok bariz olduğu için veri dengesizdir.

Hoca ikinci bir sayı setiyle düşünce deneyi yaptı: Class No'da 990, Class Yes'te 10 örnek olsun. Hiç sınıflayıcı kullanmadan, bütün test örneklerine "No" etiketi koyarsak yalnız 10 örneği yanlış sınıflamış oluruz. Doğruluk $990/1000 = \%99$ çıkar ve "muhteşem bir sınıflayıcı" yaptığımızı sanırız. Oysa bizim için önemli olan "Yes" sınıfıdır ve bu sınıfa ait 10 örneğin hepsi yanlış sınıflanmıştır. Bu 10 örnek belki ağa saldıran 10 kişi ya da kredi kartı sahteciliği yapan 10 kişidir; onlara "sahte işlem yapmıyor" demek çok büyük bir hatadır.

Bu yüzden skewed veride doğruluk yeterli bir ölçü değildir; **precision** ve **recall**'a bakmak gerekir.

## 4. Precision, Recall ve F-Measure

Bu ölçüler pozitif sınıf (Class=Yes) için yazılır (ekrandan, 00:30:00). İstenirse aynı mantıkla negatif sınıf için de yazılabilir.

**Precision** (kesinlik), sınıflayıcının pozitif dediği örneklerden kaçının gerçekten pozitif olduğunu gösterir:

$$Precision\ (p) = \frac{a}{a+c} = \frac{TP}{TP+FP}$$

Hoca bunu şöyle açıkladı: Sınıflayıcı test örneklerinin bir grubuna pozitif, bir grubuna negatif dedi. Pozitif dediği grubun içinde gerçekte pozitif olan kaç örnek var?

**Recall** (duyarlılık), gerçekte pozitif olan örneklerin ($a+b$) ne kadarına pozitif dendiğini gösterir. Adı da buradan gelir: gerçek pozitiflerin ne kadarını "geri çağırabildim"?

$$Recall\ (r) = \frac{a}{a+b} = \frac{TP}{TP+FN}$$

Dengesiz veride precision ve recall çok şey söyler, ama iki parametreyi ayrı ayrı incelemek işi zorlaştırır: Bir modelde biri yüksek, diğeri düşük çıkar; başka bir modelde tersi olur ve hangi modeli seçeceğimize karar vermek güçleşir. Bu yüzden ikisinin **harmonik ortalaması** olan F-measure kullanılır:

$$F = \frac{2rp}{r+p} = \frac{2a}{2a+b+c}$$

Tek bir parametreye bakarak modeller arasında hangisinin daha iyi olduğunu söylemek böylece kolaylaşır.

> **Ek bilgi (derste anlatılmadı):** Harmonik ortalama, iki değerden küçük olana yakın kalır. Bu yüzden precision ya da recall'dan biri çok düşükse F-measure da düşük çıkar; biri yüksek diye model iyi görünmez.

## 5. Sayısal Örneklerle Ölçüler

Hoca bu örnekleri sınavdan önceki hafta yaptıklarını, bir sonraki konuya bağlamak için hatırlatma amacıyla tekrar geçtiğini söyledi.

### 5.1 Birinci örnek: Her şeyi yakalayan ama çok yanlış alarm veren model

Karışıklık matrisi (ekrandan, 00:35:00):

| | Tahmin Yes | Tahmin No |
|---|---|---|
| **Gerçek Yes** | 10 | 0 |
| **Gerçek No** | 10 | 980 |

Hoca önce veriyi tanımak için sorular sordu (bkz. Örnek Sorular):

- Negatif sınıfa ait toplam örnek: satır toplamı $10 + 980 = 990$.
- Sınıflayıcının pozitif dediği örnek: sütun toplamı $10 + 10 = 20$.
- Gerçekte pozitif olan örnek: $10 + 0 = 10$.
- Toplam örnek: 1000.

Ölçüler:

- Precision: sınıflayıcının pozitif dediği 20 örnekten 10'u gerçekten pozitif, $p = 10/20 = 0.5$.
- Recall: 10 pozitif örneğin 10'u da doğru bulunmuş, $r = 10/10 = 1$.
- F-measure: slaytta $\frac{2 \cdot 1 \cdot 0.5}{1 + 0.5} = 0.62$ yazıyor.
- Accuracy: $990/1000 = 0.99$.

Yalnız doğruluğa baksaydık %99 ile mükemmel bir model gördüğümüzü düşünürdük; F-measure'a bakınca model o kadar iyi görünmüyor.

> **Ders sonrası not:** Slaytta ve derste F-measure 0.62 olarak verildi. $\frac{2 \cdot 1 \cdot 0.5}{1.5} = \frac{1}{1.5} \approx 0.667$ olduğu için doğrusu yaklaşık 0.67'dir (python ile hesaplandı). Aşağıdaki karşılaştırmanın sonucu değişmez.

### 5.2 İkinci örnek: Yanlış alarm vermeyen ama çoğunu kaçıran model

Aynı veri setinde (10 pozitif, 990 negatif) başka bir sınıflayıcı: pozitif dediği tek örnek gerçekten pozitif, yani TP=1, FP=0, FN=9, TN=990.

- Precision: pozitif dediği 1 örneğin 1'i doğru, $p = 1$ (%100). Hiç negatif örneğe pozitif dememiş; bu bir başarı.
- Recall: 10 pozitiften yalnız 1'i bulunmuş, $r = 0.1$ (%10). Geri çağırma oranı çok düşük; kötü bir model.
- F-measure: $\frac{2 \cdot 0.1 \cdot 1}{1.1} \approx 0.18$.

İki model karşılaştırıldığında ikinci modelin doğruluğu ($991/1000$) bir parça daha yüksek görünür. Ama veri dengesiz olduğu için karar doğruluğa göre değil F-measure'a göre verilir; F-measure'ı daha yüksek olan **birinci model daha başarılıdır**.

### 5.3 Üçüncü örnek: Dengeli veri

Karışıklık matrisi (ekrandan, 00:40:00): TP=40, FN=10, FP=10, TN=40. Pozitif sınıfta $40+10 = 50$, negatif sınıfta $10+40 = 50$ örnek vardır; veri dengelidir. Dengeli veride doğrudan doğruluğa bakmak da yeterlidir, ama ölçüler hesaplanmıştır:

- Precision $= 40/50 = 0.8$, Recall $= 40/50 = 0.8$, F-measure $= 0.8$.
- Accuracy $= (40+40)/100 = 0.8$.

### 5.4 Dördüncü örnek: Aynı recall, çok dengesiz veri

Pozitif sınıfta 50, negatif sınıfta 5000 örnek olan bir veri setinde TP=40, FN=10, FP=1000, TN=4000 olsun (derste sözlü, 00:40:36).

- Precision: modelin pozitif dediği $40 + 1000 = 1040$ örnekten 40'ı doğru, $p = 40/1040 \approx 0.04$.
- Recall: $40/50 = 0.8$.
- Accuracy: $(40 + 4000)/5050 = 4040/5050 = 0.8$.

> **Ek bilgi (derste anlatılmadı):** Bu modelin F-measure'ı python ile hesaplandığında yaklaşık 0.073 çıkar. Doğruluk ve recall üçüncü örnekle aynı (0.8) olduğu halde precision ve F-measure dengesiz verideki zayıflığı açıkça gösterir.

Hoca buradan ara özet çıkardı: Şimdiye kadar accuracy, error rate ($1 - accuracy$), precision ve recall'u gördük; geri kalanlar yeni kavramlardır.

## 6. Specificity, FPR ve FNR

Slayttaki "Measures of Classification Performance" tablosu (ekrandan, 00:45:00):

| Ölçü | Formül |
|---|---|
| Accuracy | $\frac{TP+TN}{TP+FN+FP+TN}$ |
| Error Rate | $1 - accuracy$ |
| Precision (Positive Predictive Value) | $\frac{TP}{TP+FP}$ |
| Recall = Sensitivity = TP Rate | $\frac{TP}{TP+FN}$ |
| Specificity = TN Rate | $\frac{TN}{TN+FP}$ |
| FP Rate $= \alpha$ | $\frac{FP}{TN+FP} = 1 - specificity$ |
| FN Rate $= \beta$ | $\frac{FN}{FN+TP} = 1 - sensitivity$ |
| Power | $sensitivity = 1 - \beta$ |

- **Specificity** (true negative rate): gerçekte negatif olup sınıflayıcının da negatif dediği örneklerin, tüm gerçek negatiflere (satır toplamı) oranıdır.
- **False positive rate:** yanlış pozitiflerin tüm gerçek negatiflere ($TN + FP$, yine satır toplamı) oranıdır; slaytta $\alpha$ ile gösterilir ve $1 - specificity$'ye eşittir.
- **False negative rate:** yanlış negatiflerin tüm gerçek pozitiflere ($FN + TP$) oranıdır; $\beta$ ile gösterilir.

Slaytta ayrıca $\alpha$'nın, sıfır hipotezi doğruyken reddedilme olasılığı (I. tür hata, yanlış pozitif), $\beta$'nın ise sıfır hipotezi yanlışken kabul edilme olasılığı (II. tür hata, yanlış negatif) olduğu yazıyor.

Bu kavramlar precision ve recall kadar yaygın kullanılmasa da literatürde vardır. Bunlardan ikisi, **true positive rate** (recall) ve **false positive rate**, bizim için özellikle önemlidir; çünkü ROC eğrisi bu ikisiyle çizilir.

### 6.1 FPR örnekleri

Derste sözlü işlenen örneklerde FPR şöyle hesaplandı:

- Dengeli örnek (TP=40, FN=10, FP=10, TN=40): $FPR = 10/50 = 0.2$.
- Dengesiz örnek (TP=40, FN=10, FP=1000, TN=4000): $FPR = 1000/5000 = 0.2$.

> **Hocanın vurgusu:** FPR hesaplarken FP gözünün yerini doğru bulun. Gerçek sınıf yatayda, tahmin dikeyde yerleşmişse FPR, FP'nin o satırdaki toplam negatiflere ($FP + TN$) oranıdır.

Ekranda ayrıca üç karışıklık matrisli bir alıştırma slaytı gösterildi; hoca "bu örnekler birbirine çok benzer, siz bunları yapabilirsiniz" dedi (bkz. Örnek Sorular).

## 7. ROC Eğrisi

ROC, **Receiver Operating Characteristic**'ten gelir. Sınıflayıcı modelin başarısını ölçmek için kullanılan grafiksel bir yaklaşımdır ve algılama oranı (detection rate) ile yanlış alarm oranı (false alarm rate) arasındaki ödünleşimi (trade-off) gösterir. Algılama oranı true positive rate, yanlış alarm oranı false positive rate'tir. Hocanın aktardığına göre ilk olarak 1950'lerde gürültülü işaretlerin analizinde kullanılmış, sonra sınıflayıcıların başarısını ölçmede yaygınlaşmıştır.

Grafik şöyle kurulur: dikey eksende TPR (recall), yatay eksende FPR bulunur.

### 7.1 Köşe noktalarının anlamı

Slayttaki noktalar (ekrandan, 00:55:00) (TPR, FPR) çifti olarak verilmiştir:

- **(0, 0): her şeye negatif de.** TPR = 0 demek TP gözünün sıfır olması, FPR = 0 demek FP gözünün sıfır olması demektir. Tahmin sütunlarından "pozitif" sütunu tamamen boştur; sınıflayıcı bütün örneklere negatif demiştir.
- **(1, 1): her şeye pozitif de.** TPR = 1 için FN gözü, FPR = 1 için TN gözü sıfır olmalıdır. Sınıflayıcı hiç negatif örnek bulmamış, her şeye pozitif demiştir.
- **TPR = 1, FPR = 0: ideal.** FN ve FP gözleri sıfırdır; sınıflayıcı hiç hata yapmamış, bütün pozitiflere pozitif, bütün negatiflere negatif demiştir.

Hoca bunları tahtada küçük karışıklık matrisleri çizerek, hangi gözlerin sıfır olduğunu göstererek açıkladı.

### 7.2 Köşegen ve eğrinin konumu

Grafikteki köşegen (diagonal line) **rastgele tahmin**dir (random guessing): yazı tura atarak %50 doğrulukla da bu çizgiyi yakalarız. Modelin eğrisi köşegenin altında kalıyorsa çok başarısız bir sınıflayıcıdır; slayta göre bu durumda tahminler gerçek sınıfın tersidir. İstenen, eğrinin köşegenin üstünde olmasıdır; slayttaki kırmızı eğri gibi bir eğri, modelin rastgele tahminden başarılı olduğunu gösterir.

### 7.3 Sürekli değerli çıktı şartı

ROC eğrisi çizebilmek için sınıflayıcı yalnız sınıf etiketi ("A'dır", "B'dir") üretmemeli, **sürekli değerli bir çıktı** da üretmelidir (ekrandan, 01:00:00): örneğin "%70 olasılıkla A" ya da "%90 A, %10 B". Slayta göre bu çıktılar test kayıtlarını, pozitif olma olasılığı en yüksek olandan en düşük olana doğru sıralamakta kullanılır.

Pek çok sınıflayıcı yalnız ayrık çıktı (tahmin edilen sınıf) üretir. Slayt, sürekli değerli çıktının karar ağaçları, kural tabanlı sınıflayıcılar, sinir ağları, Bayes sınıflayıcıları, k-en yakın komşu ve SVM'den elde edilebileceğini sayıyor. Bayes sınıflayıcısı zaten olasılık üretir. Karar ağacında ise yapraklara yalnız "artı sınıfı" ya da "çember sınıfı" gibi etiket yazılır, ait olma olasılığı yazılmaz. Her yaprak için "bu yaprak artı sınıfına 0.107 olasılıkla, şu yaprak 0.669 olasılıkla aittir" gibi olasılıklar yazılabilirse karar ağacından da ROC eğrisi çizilebilir.

Aradan sonra hoca, yaprak olasılıkları verilmiş bir karar ağacı üzerinde bir $\alpha$ eşiği seçme fikrini anlattı: olasılığı 0.3 ve üstü olanlara pozitif, altındakilere negatif dersek bir karışıklık tablosu, eşiği 0.7 yaparsak başka bir tablo oluşur. Tablodaki sayılar eşiğe göre değişir.

<!-- BELİRSİZ: Karar ağacı slaytındaki yaprak olasılıkları ve 0.3/0.7 eşiklerine ait tablo değerleri ekranda okunamadı (kare yok); hoca da sayıları ayrıntılandırmadı. -->

### 7.4 Bir boyutlu örnek

Slayt (ekrandan, 01:20:00) iki sınıflı (pozitif ve negatif) bir boyutlu bir veri seti gösteriyor. Tek özniteliğin değeri yatay eksendedir; negatif sınıf ve pozitif sınıf birbiriyle örtüşen iki çan eğrisi olarak çizilmiştir. Bir $t$ eşiği seçilir ve slayta göre $x > t$ olan bütün noktalar pozitif sınıflanır, eşiğin solu negatif sayılır.

- Pozitif denilen bölgede kalan negatif sınıf örnekleri yanlış sınıflanmış olur (yanlış pozitif).
- Negatif denilen bölgede kalan pozitif sınıf örnekleri de yanlış sınıflanır (yanlış negatif).

Slayttaki eşik için $TPR = 0.5$, $FNR = 0.5$, $FPR = 0.12$, $TNR = 0.88$'dir. (FPR = 0.12, TPR = 0.5) noktası ROC eğrisinin bir noktasıdır. $t$ eşiği sağa sola kaydırılarak toplam hata artırılıp azaltılır; her eşik için bir nokta bulunur ve bu noktalardan geçen eğri çizilir.

> **Ders sonrası not:** Hoca bir yerde "eşikten büyük ve eşit olanlara pozitif, sağında kalanlara negatif" dedi; slayta göre eşiğin sağı ($x > t$) pozitif, solu negatiftir. Hocanın tahtadaki işaretlemesi de solu negatif, sağı pozitif gösteriyor.

### 7.5 İki modelin ROC eğrisi ve AUC

Slaytta iki modelin, M1 ve M2'nin, ROC eğrileri karşılaştırılıyor. M1, küçük FPR değerlerinde daha iyidir. Slaytta "M2 is better for large FPR" yazıyor; hoca burada bir hata olduğunu, "true positive rate" olması gerektiğini düşündü ve M2'nin o bölgede daha yüksek TPR ürettiği için daha iyi olduğunu söyledi.

> **Ders sonrası not:** Slayttaki ifade büyük olasılıkla doğrudur: "büyük FPR için M2 daha iyi", yani FPR'nin büyük olduğu bölgede M2'nin eğrisi M1'in üstündedir (aynı FPR'de daha yüksek TPR verir). Hocanın açıklaması da aslında bununla aynı şeyi söyler.

İki modeli genel olarak karşılaştırmak için eğri altındaki alan, **AUC (area under the curve)**, kullanılır. Grafik 1x1'lik bir düzlemde çizildiği için ideal alan 1'dir; AUC 1'e ne kadar yakınsa model o kadar iyidir. Rastgele tahmin köşegeninin altındaki alan 0.5'tir.

## 8. ROC Eğrisini Adım Adım Oluşturmak

Slayttaki örnekte 10 test örneği, sınıflayıcının her örnek için ürettiği pozitif sınıfa ait olma skoru ve gerçek sınıf (true class, **ground truth**) verilmiştir (ekrandan, 01:25:00). Hoca "ground truth" için Türkçede "gerçek doğruluk" gibi karşılıklar kullanıldığını söyledi.

| Örnek | Skor | Gerçek sınıf |
|---|---|---|
| 1 | 0.95 | + |
| 2 | 0.93 | + |
| 3 | 0.87 | − |
| 4 | 0.85 | − |
| 5 | 0.85 | − |
| 6 | 0.85 | + |
| 7 | 0.76 | − |
| 8 | 0.53 | + |
| 9 | 0.43 | − |
| 10 | 0.25 | + |

Slayttaki yöntem:

- Her örnek için sürekli değerli skor üreten bir sınıflayıcı kullan; örnek + sınıfında olmaya ne kadar yatkınsa skoru o kadar yüksektir.
- Örnekleri skora göre azalan sırada diz.
- Her farklı skor değerinde bir eşik uygula.
- Her eşikte TP, FP, TN, FN sayılarını say: $TPR = TP/(TP+FN)$, $FPR = FP/(FP+TN)$.

Veride 5 pozitif ve 5 negatif örnek vardır. Eşik $t$ seçilince skoru $t$'ye eşit ya da büyük olan örneklere pozitif, küçük olanlara negatif denir.

**Eşik 0.25.** Bütün örneklere pozitif denir. 5 pozitifin 5'i doğru (TP=5, FN=0); 5 negatifin hepsi yanlış (FP=5, TN=0). $TPR = 5/5 = 1$, $FPR = 5/5 = 1$. ROC eğrisinin (1, 1) noktası bulunur.

**Eşik 0.43.** 9. örnek ve üstü pozitif, 10. örnek negatif. Pozitiflerden 4'ü doğru, 1'i (10. örnek) yanlış: TP=4, FN=1. Negatiflerin 5'i de pozitif denmiş: FP=5, TN=0. $TPR = 4/5 = 0.8$, $FPR = 5/5 = 1$.

**Eşik 0.53.** 8. örnek ve üstü pozitif. TP=4, FN=1; negatiflerden yalnız 9. örnek doğru sınıflanır: FP=4, TN=1. $TPR = 4/5 = 0.8$, $FPR = 4/5 = 0.8$. Hoca burada matrise önce sayıları yanlış gözlere yazdı, sonra "doğru sınıflananlar burada" diyerek düzeltti.

**Eşik 0.76.** 7. örnek ve üstü pozitif. Pozitiflerden 1, 2 ve 6 doğru (TP=3), 8 ve 10 yanlış (FN=2). Negatiflerden yalnız 9. örnek doğru (TN=1), 3, 4, 5 ve 7 yanlış (FP=4). $TPR = 3/5 = 0.6$, $FPR = 4/5 = 0.8$.

Bulunan noktalar (FPR, TPR) biçiminde: (1, 1), (1, 0.8), (0.8, 0.8), (0.8, 0.6). Hoca derste bu dört eşiği işledi. Burada yalnız 10 örnek olduğu için eşikler seyrek ve eğri kesikli (basamaklı) çıkar; 100 ya da 500 örnek olsaydı eşikler çok daha küçük aralıklarla değişir ve eğri yumuşardı.

Model seçimi grafiğe gözle bakarak yapılmaz; eğrinin altındaki alan (AUC) hesaplanır ve modelin başarısı bu parametreyle ölçülür.

> **Hocanın vurgusu:** ROC eğrisi oluşturmak zor değildir ama dikkat ister. Dikkatli olmazsanız çok kolay hata yapabilirsiniz.

## 9. Dengesiz Sınıf Problemini Çözme Yolları

Dengesiz dağılmış bir veride problem üç yolla ele alınabilir (ekrandan, 01:40:00).

### 9.1 Sınıf tabanlı sıralama

Slayttaki örnek RIPPER'dır. Nadir sınıfın (az örneği olan sınıfın) kurallarına daha yüksek öncelik verilir.

### 9.2 Maliyete duyarlı sınıflandırma

Slayttaki cümle: "Nadir sınıfı çoğunluk sınıfı diye yanlış sınıflamak, çoğunluk sınıfını nadir sınıf diye yanlış sınıflamaktan daha pahalıdır." Yani gerçekte nadir sınıftan (pozitif) olan bir örneğe çoğunluk sınıfı (negatif) demek en büyük zararı verir. Çoğunluk sınıfından bazı örneklerin nadir sınıf diye etiketlenmesinin zararı o kadar büyük değildir.

Bunun için karışıklık matrisinin her gözüne bir maliyet yazan bir **maliyet matrisi** tanımlanır (ekrandan, 01:45:00):

| $C(i,j)$ | Tahmin + | Tahmin − |
|---|---|---|
| **Gerçek +** | −1 | 100 |
| **Gerçek −** | 1 | 0 |

En büyük maliyet (100), gerçekte pozitif olduğu halde negatif etiketlenen örneklere verilmiştir; çünkü pozitif sınıf nadir sınıftır, negatif sınıf çoğunluk sınıfıdır. Modelin maliyeti, maliyet matrisi ile modelin karışıklık matrisinin **karşılıklı gözleri çarpılıp toplanarak** bulunur.

**Model M1:**

| | Tahmin + | Tahmin − |
|---|---|---|
| **Gerçek +** | 150 | 40 |
| **Gerçek −** | 60 | 250 |

- Maliyet: $150 \cdot (-1) + 40 \cdot 100 + 60 \cdot 1 + 250 \cdot 0 = -150 + 4000 + 60 = 3910$.
- Doğruluk: $(150 + 250)/500 = \%80$.

**Model M2:**

| | Tahmin + | Tahmin − |
|---|---|---|
| **Gerçek +** | 250 | 45 |
| **Gerçek −** | 5 | 200 |

- Maliyet: $250 \cdot (-1) + 45 \cdot 100 + 5 \cdot 1 + 200 \cdot 0 = -250 + 4500 + 5 = 4255$.
- Doğruluk: $(250 + 200)/500 = \%90$.

Hoca bu iki modelin aynı test örnekleriyle test edilmediğine dikkat çekti: M1'de gerçek pozitif sayısı $150 + 40 = 190$, gerçek negatif sayısı $60 + 250 = 310$; M2'de gerçek pozitif sayısı $250 + 45 = 295$'tir. Gerçek etiket sayıları farklı olduğu için iki model aynı veri üzerinde çalışmıyor ve doğrudan karşılaştırılamaz; örnek yalnız maliyetin nasıl hesaplandığını görmek için güzeldir.

**Soru (hocanın sorusu):** Maliyetin yüksek mi, düşük mü olması tercih edilir? **Cevap:** Maliyet matrisinde en büyük sayı en kötü duruma konduğu için düşük maliyet tercih edilir.

Slaytta maliyete duyarlı sınıflandırmanın Bayes sınıflayıcısıyla örneklendiği bir kısım da vardı; hoca onu geçti.

### 9.3 Örnekleme tabanlı yaklaşımlar

Amaç, eğitim verisinin dağılımını, nadir sınıf eğitim kümesinde iyi temsil edilecek biçimde değiştirmektir.

- **Alt örnekleme (undersampling):** Çoğunluk sınıfındaki örnek sayısı azaltılır. Çoğunluk sınıfından rastgele, nadir sınıf kadar örnek seçilir; örneğin 100 örnekten 5'i rastgele alınarak çoğunluk sınıfı nadir sınıf kadar örnekle temsil edilir.
- **Aşırı örnekleme (oversampling):** Nadir sınıfın örnek sayısı çoğaltılır. Nadir sınıfın her öznitelik için ortalaması ve standart sapması hesaplanır. Örneğin 3 boyutta, nadir sınıfın dağılımını gösteren bir "bulut" düşünülür; bu bulutun içinde rastgele sayılar üretilerek yeni örnekler oluşturulur ve nadir sınıfın örnek sayısı çoğunluk sınıfına yaklaştırılır.

## 10. Model Kestirimi ve Doğrulama Kümesi

İkinci sunumun konusu "model estimation and classifier accuracy measure" idi. Sınıflayıcı doğruluğu zaten biliniyordu; bu bölümde modellerin karşılaştırılmasında test aşamalarının görülmeyen kısımları konuşuldu.

Elimizde sınıf etiketli bir eğitim veri seti ve bir öğrenme algoritması (karar ağacı, Naive Bayes, k-NN gibi) vardır. Algoritmayla bir model oluşturulur, model test verisine uygulanır. Hoca k-NN'in aslında bir model üretmediğini, doğrudan test verisi üzerinden çalıştığını hatırlattı. Test verisinin sınıf etiketi alanı modelin gözünden soru işaretleriyle doludur, ama bu örneklerin gerçek etiketleri (ground truth) bir kenarda bilinir. Gerçek etiketlerle modelin tahmin ettiği etiketler karşılaştırılarak sistemin başarısı ölçülür.

**Veri bölme (data splitting)** (ekrandan, 02:05:00): Örneğin 100 örneğin %80'i eğitim, %20'si test için ayrılır. Eğitim örnekleriyle model kurulur, test örnekleriyle değerlendirilir.

Bazı yöntemlerde, özellikle derin öğrenme algoritmalarında, veri üç parçaya ayrılır: eğitim kümesinin bir bölümü **doğrulama (validation)** için ayrılır. Doğrulama verisiyle modelin parametreleri seçilir (tune edilir). Slayttaki şemada eğitim kümesiyle birden çok model eğitilir (ör. lojistik regresyon, karar ağacı, KNN), doğrulama kümesiyle hiperparametreler ayarlanıp en iyi model seçilir, test kümesiyle seçilen modelin son başarısı çeşitli ölçülerle (ör. karışıklık matrisi) değerlendirilir.

Hocanın k-NN örneği: K'yı 1, 3 ve 5 seçip her biri için doğrulama verisinde doğruluk (ve F1) hesaplanır. Diyelim ki en iyi sonuç K = 3 ile alındı. Parametre seçimi doğrulama verisinde yapıldıktan sonra yalnız K = 3 ile test verisinde (ayrılan 20 örnekte) doğruluk ve F1 tekrar hesaplanır.

**Soru:** Doğrulama kümesini aşırı öğrenme (overfitting) konusunda konuşmamış mıydık? Orada eğitim kümesini küçülttüğü için bir dezavantajı olduğu söylenmişti. **Cevap:** Evet, adı daha önce geçmişti. Uygulamalarda kullanılmadı ama ihtiyaç duyulan yöntemler için literatürde vardır. %80'lik eğitim kümesinin bir kısmı doğrulamaya ayrılınca eğitim verisi azalır; bu bir dezavantajdır, ama literatürde kullanılan bir çözümdür.

## 11. Veri Bölme Yöntemleri

Veriyi bölmek için beş teknik sayıldı; en ilkelden en iyiye doğru gidildi.

### 11.1 Resubstitution (yerine koyma)

Elimizdeki verinin tamamı hem eğitim hem test için kullanılır. Bu, kendi kendimizi kandırmak demektir: aynı veriyle eğitip test etmek çok iyimser bir tablo çıkarır, ama gerçek dünyadan gelen bir veriyle karşılaşınca model çok başarısız görünür. Bu yüzden pek tercih edilmez.

### 11.2 Hold-out

Verinin yarısı ya da bazen üçte ikisi (genellikle üçte ikisi) eğitim için, kalanı test için kullanılır (ekrandan, 02:10:00). Eğitim ve test kümeleri birbirinden **bağımsızdır**, yani aynı örnek iki tarafta birden bulunmaz.

> **Hocanın vurgusu:** Eğitim ve test örneklerinin bağımsız olması çok önemlidir; önceki yöntem aynı örnekleri kullandığı için kötüydü.

Test verisi eğitimde hiç görülmediği için hata kestirimi **kötümser** (pessimistic) olur; sonuç önceki yönteme göre daha kötü çıkar.

### 11.3 Leave-one-out

Genelde elimizde az sayıda örnek varsa kullanılır. Örneğin 150 örnekli, bir sınıfında yalnız 30, diğerinde 35 örnek bulunan üç sınıflı bir veri seti gerçek bir uygulama için oldukça küçüktür. Her yinelemede bir örnek test için dışarıda bırakılır, kalan örneklerin tamamıyla model eğitilir ve o tek örnekle test edilir. Birinci yinelemede birinci örnek, ikincide ikinci örnek dışarıda kalır ve böyle devam eder.

Bu işlem örnek sayısı kadar tekrarlanır; yani örnek sayısı kadar model kurmak gerekir. Slayttaki ifadeyle bu yaklaşımın hesaplama gereksinimi büyüktür, çünkü $n$ farklı model tasarlanıp karşılaştırılmalıdır. Bu yüzden yavaştır ve sık başvurulan bir yöntem değildir; az örnek olduğunda kullanılır.

### 11.4 K-katlı çapraz doğrulama (k-fold cross validation)

En yaygın kullanılan tekniktir (ekrandan, 02:15:00). Slayta göre hold-out ile leave-one-out arasında bir uzlaşmadır: mevcut örnekler $1 \le P \le n$ olmak üzere $P$ ayrık alt kümeye bölünür, $P-1$ alt küme eğitim, kalan alt küme test için kullanılır. Slayt bunun özellikle örnek sayısı görece az olan problemlerde pratikte en popüler yöntem olduğunu da söylüyor.

Örnekte $k = 5$'tir; veri Fold 1 ... Fold 5 diye beş parçaya bölünür:

- Split 1: Fold 1 test, Fold 2-5 eğitim. Verinin 5'te 4'ü eğitim, 5'te 1'i test. Doğruluk ya da F1 hesaplanıp bir kenara yazılır (Metric 1).
- Split 2: Fold 2 test, diğer dört parça eğitim (Metric 2).
- Bu Split 5'e kadar sürer.
- Nihai karar için 5 testin sonucunun ortalaması (doğruluk ve F-measure) alınır.

Leave-one-out'a göre avantajı daha az model üretmesidir. Uygulamalarda $k$ genelde 3, 5 ya da 10 seçilir.

**Soru (hocanın sorusu):** $k$ örnek sayısı kadar seçilirse yöntem neye dönüşür? **Cevap:** Leave-one-out'a. Örneğin 100 örneği 100 parçaya bölersek her seferinde %1'lik parça test, %99'u eğitim olur.

> **Hocanın vurgusu:** Katlar rastgele oluşturulmalıdır. Veri çoğunlukla sınıflara göre sıralı gelir (ör. 150 örnek, C1, C2, C3 sınıfları arka arkaya). İlk 15 ya da ilk 30 örneği bir kat yaparsanız hep aynı sınıftan örnek almış olursunuz. Her katta tüm sınıflardan örnek bulunmalıdır. Bölme bir kez yapıldıktan sonra katlar bozulmaz; yalnız hangi katın test, hangilerinin eğitim olduğu değişir.

> **Ek bilgi (derste anlatılmadı):** Her katta sınıf oranlarının bütün veridekiyle aynı tutulmasına tabakalı (stratified) k-katlı çapraz doğrulama denir. Dengesiz veride özellikle önerilir, çünkü rastgele bölmede nadir sınıf bazı katlarda hiç bulunmayabilir.

### 11.5 Bootstrap

Beşinci yöntem, yeniden örnekleme (örnek çoğaltma) yapan bootstrap'tir. Derste yalnız adı geçti, ayrıntısına girilmedi.

Son olarak doğruluk, precision, recall ve F-measure'ın bu sunumda da yer aldığı, ama daha önceki örneklerle zaten görüldüğü söylendi.

## 12. Python ve scikit-learn ile Uygulama

Derste algoritmaların hazır kütüphanelerle nasıl kullanıldığını tanıtmak için Jupyter Notebook üzerinde üç örnek gösterildi. scikit-learn kütüphanesinde derste öğrenilen sınıflayıcılar hazır fonksiyon olarak bulunur; hoca algoritmaları öğrendiğimiz için kendi kodumuzu yazmanın ve hazır fonksiyonun sonucuyla karşılaştırmanın öğretici olacağını belirtti.

### 12.1 Naive Bayes: Telekomünikasyon müşteri verisi

Veri seti 1000 müşterilik bir CSV dosyasıdır (`teleCust1000t.csv`) (ekrandan, 02:25:00). Defterdeki açıklamaya göre bir telekomünikasyon şirketi müşterilerini hizmet kullanım biçimine göre dört gruba ayırmıştır. Demografik veriler grup üyeliğini tahmin etmekte kullanılabilirse şirket aday müşterilere kişiye özel teklifler sunabilir. Bu bir sınıflandırma problemidir: önceden etiketlenmiş veriyle bir model kurulur, sonra etiketi bilinmeyen yeni örneklerin sınıfı tahmin edilir. Örnek, bölge, yaş, medeni durum gibi demografik verilerle kullanım biçimini tahmin etmeye odaklanır.

- Hedef alan `custcat`'in dört değeri vardır: 1 Basic Service, 2 E-Service, 3 Plus Service, 4 Total Service.
- Öznitelikler: `region`, `tenure`, `age`, `marital`, `address`, `income`, `ed`, `employ`, `retire`, `gender`, `reside` (11 öznitelik); `marital` gibi kategorik alanlar sayıyla kodlanmıştır (ekrandan, 02:30:00).

Defterdeki adımlar:

- Kütüphaneler yüklenir: `itertools`, `numpy`, `matplotlib.pyplot`, `matplotlib.ticker`, `pandas`, `sklearn.preprocessing`.
- `pd.read_csv` ile CSV okunur, `df.head()` ile ilk satırlar görüntülenir.
- Her sınıftan kaç örnek olduğu sayılır, gelir (`income`) için histogram çizilir.
- Öznitelikler bir NumPy dizisine alınır ve ilk 5 satır yazdırılır:

```python
X = df[['region', 'tenure', 'age', 'marital', 'address', 'income',
        'ed', 'employ', 'retire', 'gender', 'reside']].values
X[0:5]
y = df['custcat'].values
y[0:5]
```

- Veri standartlaştırılır. Defterdeki açıklamaya göre standartlaştırma veriye sıfır ortalama ve birim varyans verir; özellikle örnekler arası uzaklığa dayanan KNN gibi algoritmalarda iyi bir uygulamadır. Bir sütun 1, 2, 3, 5 gibi değerler alırken diğeri 160, 200, 500 gibi büyük değerler alabilir.

```python
X = preprocessing.StandardScaler().fit(X).transform(X.astype(float))
```

> **Ders sonrası not:** Hoca `StandardScaler`'ın her özniteliğin minimum ve maksimum değerine bakarak veriyi [-1, 1] aralığına getirdiğini söyledi. Doğrusu, defterde de yazdığı gibi, her özniteliği ortalaması 0, standart sapması 1 olacak biçimde dönüştürmesidir ($z = (x - \mu)/\sigma$). Min-max ölçekleme ayrı bir yöntemdir (`MinMaxScaler`).

- `train_test_split` ile verinin %20'si rastgele test için ayrılır. `X_train`, `X_test` gözlemlenen öznitelikleri, `y_train`, `y_test` sınıf etiketlerini tutar. X'in her zaman gözlemlenen değişkenler, y'nin sınıf etiketi için kullanılması standart bir kullanımdır. Rastgele seçim yapıldığı için bir rastgelelik parametresi de verilir. Sonuç: eğitim kümesi `(800, 11)` ve `(800,)`, test kümesi `(200, 11)` ve `(200,)` (ekrandan, 02:35:00).
- Gaussian Naive Bayes içe aktarılır ve eğitilir (ekrandan, 02:35:00):

```python
from sklearn.naive_bayes import GaussianNB
clf = GaussianNB()
clf.fit(X_train, y_train)
```

- Eğitilen modele `X_test` verilerek tahminler `yhat`'te tutulur. Hoca şapkalı y'nin ($\hat{y}$) tahmin edilen y değeri anlamına geldiğini hatırlattı. İlk 5 tahmin yazdırılır.
- Doğruluk, test kümesindeki gerçek sınıflarla tahminler karşılaştırılarak hesaplanır; bu yöntemle test doğruluğu derste yaklaşık %36.5 çıktı (derste sözlü, 02:36:40).

### 12.2 k-NN: Iris veri seti

scikit-learn içinde hazır veri setleri vardır (ör. California konut fiyatları, KDD Cup 99, meme kanseri, Boston konut fiyatları); dışarıdan veri bulup içe aktarmaya gerek kalmaz. Iris veri setinde 150 örnek, 3 sınıf (her sınıfta 50 örnek) ve 4 öznitelik vardır. Iris bir çiçektir; üç türü, çanak ve taç yapraklarının en ve boy ölçülerine bakılarak ayırt edilir.

Adımlar:

- Veri okunur, öznitelikler (features) ve hedef (target) alınır, `StandardScaler` ile standartlaştırılır.
- En yakın komşu sayısı 5 seçilerek bir sınıflayıcı kurulur.
- Rastgele verilen yeni bir gözlem (4 öznitelik değeri) için en yakın 5 komşuya olan uzaklıklar ve komşuların örnek numaraları yazdırılır. Uzaklıklar küçükten büyüğe sıralıdır: en küçüğü 0.66, sonra 0.79, en büyüğü 0.96.
- Veri sınıflara göre sıralı olduğu için örnek numarasından sınıf okunur: 1-50 Class 0, 51-100 Class 1, 101-150 Class 2. Komşuların sınıflarında çoğunluk Class 1 olduğu için yeni örneğin sınıfı Class 1 olarak belirlenir.

<!-- BELİRSİZ: Iris k-NN hücresinin kodu, yeni gözlemin öznitelik değerleri ve beş komşunun numaraları ekranda okunamadı (o ana ait kare yok); uzaklıklar ve sonuç altyazıdan alındı. -->

Ardından iki yeni gözlem için tahmin yapan bir hücre ve "Identifying the best neighborhood size" bölümü gösterildi: komşu sayısı 1'den 10'a kadar değiştirilerek, bir doğrulama kümesi üzerinde en iyi K değeri bulunur.

### 12.3 Karar ağacı

Aynı Iris veri seti kullanılır. `sklearn.tree` altındaki `DecisionTreeClassifier`'ın parametreleri ve açıklamaları scikit-learn belgelerinden görülebilir. Bu örnekte `train_test_split`'te test oranı %33 verilmiş, değişkenler `features_train`, `features_test`, `target_train`, `target_test` gibi daha uzun adlarla yazılmıştır.

Hazır kütüphaneyle akış çok kısadır:

- `DecisionTreeClassifier()` ile model tanımlanır.
- `fit` ile eğitim özniteliklerini ve sınıf etiketlerini vererek model kurulur.
- `predict` ile test örnekleri için tahmin yapılır (tahmin edilen hedefler bir değişkende tutulur).
- Test kümesi üzerinde doğruluk (model skoru) hesaplanıp yazdırılır.
- Hazır fonksiyonla karışıklık matrisi oluşturulup yazdırılabilir.

<!-- BELİRSİZ: Karar ağacı defterindeki hücrelerin tam kodu ekranda okunamadı (o ana ait kare yok); akış altyazıdan yazıldı. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Karışıklık matrisi TP=10, FN=0, FP=10, TN=980 olan bir model için (a) negatif sınıfa ait toplam örnek sayısı, (b) sınıflayıcının pozitif dediği örnek sayısı, (c) gerçekte pozitif sınıfa ait örnek sayısı, (d) toplam örnek sayısı nedir? Precision, recall, F-measure ve doğruluğu hesaplayın.

> **Çözüm (derste verildi):** (a) Satır toplamı $10 + 980 = 990$. (b) Sütun toplamı $10 + 10 = 20$. (c) $10$. (d) $1000$. Precision $10/20 = 0.5$, recall $10/10 = 1$, doğruluk $990/1000 = 0.99$. F-measure slaytta 0.62 verildi; doğru değer $2 \cdot 1 \cdot 0.5 / 1.5 \approx 0.67$'dir.

**Soru 2** (derste sözlü, 00:37:00): Aynı veri setinde (10 pozitif, 990 negatif) yalnız bir örneğe pozitif diyen ve o örneği doğru bilen modelin precision, recall ve F-measure'ı nedir? Birinci modelle karşılaştırın.

> **Çözüm (derste verildi):** Precision $1/1 = 1$, recall $1/10 = 0.1$, $F = 2 \cdot 0.1 \cdot 1 / 1.1 \approx 0.18$. Doğruluğu ($991/1000$) biraz daha yüksek olsa da F-measure'ı düşük olduğundan birinci model daha başarılıdır.

**Soru 3** (ekrandan, 00:50:00): Aşağıdaki üç karışıklık matrisinin her biri için precision, TPR (recall) ve FPR değerlerini bulun.

| Matris | TP | FN | FP | TN |
|---|---|---|---|---|
| 1 | 10 | 40 | 10 | 40 |
| 2 | 25 | 25 | 25 | 25 |
| 3 | 40 | 10 | 40 | 10 |

> **Çözüm (slayttaki sonuçlar, python ile doğrulandı):** Matris 1: $p = 10/20 = 0.5$, $TPR = 10/50 = 0.2$, $FPR = 10/50 = 0.2$. Matris 2: $p = 0.5$, $TPR = 0.5$, $FPR = 0.5$. Matris 3: $p = 40/80 = 0.5$, $TPR = 40/50 = 0.8$, $FPR = 40/50 = 0.8$. Üç modelde de precision aynıdır, ama TPR ile FPR birlikte değişir; üçü de ROC uzayında köşegen üzerindedir.

**Soru 4** (ekrandan, 01:25:00): Skorlar ve gerçek sınıflar Bölüm 8'deki tabloda verilmiştir. Eşik 0.25, 0.43, 0.53 ve 0.76 için TPR ve FPR değerlerini bulun.

> **Çözüm (derste verildi):** 0.25: TPR = 1, FPR = 1. 0.43: TPR = 0.8, FPR = 1. 0.53: TPR = 0.8, FPR = 0.8. 0.76: TPR = 0.6, FPR = 0.8.

> **Çözüm (derste verilmedi):** Kalan eşikler python ile hesaplandı. 0.85 (4, 5 ve 6. örnekler aynı skorda): TP=3, FP=3, TPR = 0.6, FPR = 0.6. 0.87: TPR = 0.4, FPR = 0.2. 0.93: TPR = 0.4, FPR = 0. 0.95: TPR = 0.2, FPR = 0. Bütün örneklere negatif denen eşik (0.95'in üstü): (0, 0). Noktalar yamuk kuralıyla birleştirildiğinde AUC = 0.56 bulunur; bu model rastgele tahminden (0.5) yalnız biraz iyidir.

**Soru 5** (ekrandan, 01:45:00): Maliyet matrisi $C(+,+) = -1$, $C(+,-) = 100$, $C(-,+) = 1$, $C(-,-) = 0$ iken M1 (150, 40; 60, 250) ve M2 (250, 45; 5, 200) modellerinin maliyetini ve doğruluğunu hesaplayın. Maliyetin düşük mü, yüksek mi olması tercih edilir? Bu iki model doğrudan karşılaştırılabilir mi?

> **Çözüm (derste verildi):** M1: $-150 + 4000 + 60 = 3910$, doğruluk %80. M2: $-250 + 4500 + 5 = 4255$, doğruluk %90. En büyük maliyet en kötü hataya verildiği için düşük maliyet tercih edilir. Ancak M1'de 190, M2'de 295 gerçek pozitif örnek vardır; iki model farklı test kümelerinde değerlendirilmiş olduğundan doğrudan karşılaştırılamaz.

**Soru 6** (derste sözlü, 02:15:07): K-katlı çapraz doğrulamada $k$ örnek sayısı kadar seçilirse yöntem neye dönüşür?

> **Çözüm (derste verildi):** Leave-one-out yöntemine; örneğin 100 örnekte her seferinde 1 örnek (%1) test, 99 örnek (%99) eğitim için kullanılır.

## Dersin Toparlaması

Bu derste, dengesiz sınıf dağılımlı verilerde doğruluğun neden yanıltıcı olduğu görüldü ve yerine kullanılacak ölçüler toplandı: precision, recall, bunların harmonik ortalaması olan F-measure, ayrıca specificity, FPR ve FNR. Bu ölçüler hep gerçek sınıfın satırda, tahminin sütunda olduğu karışıklık matrisinden okunur. TPR ve FPR'yi kullanan ROC eğrisi, olasılık ya da skor üreten bir sınıflayıcının farklı eşiklerdeki davranışını tek grafikte gösterir; modeller eğri altındaki alanla (AUC) karşılaştırılır. Dengesizlikle başa çıkmak için sınıf tabanlı sıralama, maliyet matrisiyle maliyete duyarlı sınıflandırma ve alt/aşırı örnekleme yöntemleri anlatıldı.

İkinci bölümde modelin başarısını tarafsız kestirmek için veri bölme yöntemleri ele alındı: doğrulama kümesinin hiperparametre seçimindeki rolü, aşırı iyimser resubstitution, kötümser hold-out, küçük veriler için leave-one-out ve en yaygın yöntem olan k-katlı çapraz doğrulama. Son olarak scikit-learn ile Naive Bayes, k-NN ve karar ağacı örnekleri gösterildi; öğrenilen algoritmaları kendi kodumuzla yazıp hazır fonksiyonların sonuçlarıyla karşılaştırmak bir sonraki adım olarak önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
