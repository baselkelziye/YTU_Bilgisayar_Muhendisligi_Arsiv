# Ders 9 Çalışma Özeti: Dengesiz Sınıf Problemi, ROC Eğrisi ve Veri Bölme Yöntemleri

## Genel Konular

- Dengesiz sınıf problemi (class imbalance, skewed data)
  - Sınıflardan birinde çok az, diğerinde çok fazla örnek bulunan veri setidir.
  - Kredi kartı sahteciliği (işlemlerin yaklaşık %99'u normal, %1'i ya da daha azı sahte), ağa saldırı tespiti (intrusion detection) ve seri üretim bandında kusurlu ürün tespiti tipik örneklerdir.
  - Bu tür veride yalnız doğruluğa (accuracy) bakmak yanıltıcıdır; precision, recall ve F-measure gibi ölçülere bakılmalıdır.
- Karışıklık matrisi (confusion matrix)
  - İkili sınıflayıcı için 2x2 matristir: gerçek sınıf (actual class) satırlarda, tahmin edilen sınıf (predicted class) sütunlarda yer alır.
  - $a$ = TP, $b$ = FN, $c$ = FP, $d$ = TN (ekrandan, 00:20:00).
  - Gerçek pozitif sayısı $a+b$ (satır toplamı), gerçek negatif sayısı $c+d$; sınıflayıcının pozitif dediği örnek sayısı $a+c$ (sütun toplamı), negatif dediği $b+d$.
- Başarı ölçüleri (ekrandan, 00:45:00)
  - $Accuracy = \frac{TP+TN}{TP+FN+FP+TN}$, $ErrorRate = 1 - accuracy$
  - $Precision = \frac{TP}{TP+FP}$: sınıflayıcının pozitif dediklerinden kaçı gerçekten pozitif?
  - $Recall = Sensitivity = TPR = \frac{TP}{TP+FN}$: gerçek pozitiflerin ne kadarı "geri çağrıldı"?
  - $F = \frac{2rp}{r+p} = \frac{2a}{2a+b+c}$: precision ve recall'un harmonik ortalaması.
  - $Specificity = TNR = \frac{TN}{TN+FP}$, $FPR = \alpha = \frac{FP}{TN+FP} = 1 - specificity$, $FNR = \beta = \frac{FN}{FN+TP} = 1 - sensitivity$.
- ROC eğrisi (Receiver Operating Characteristic)
  - Dikey eksende TPR (recall), yatay eksende FPR bulunur; algılama oranı ile yanlış alarm oranı arasındaki ödünleşimi gösterir.
  - Çizmek için sınıflayıcının sürekli değerli çıktı (olasılık ya da skor) üretmesi gerekir; eşik değeri değiştirilerek her eşik için bir (FPR, TPR) noktası bulunur.
  - Eğri altındaki alan (AUC) 1'e ne kadar yakınsa model o kadar iyidir; köşegen (rastgele tahmin) için AUC = 0.5'tir.
- Dengesiz sınıf problemiyle başa çıkma (ekrandan, 01:40:00)
  - Sınıf tabanlı sıralama (ör. RIPPER): nadir sınıfın kurallarına öncelik verilir.
  - Maliyete duyarlı sınıflandırma: nadir sınıfı çoğunluk sınıfı diye etiketlemek daha pahalıdır; maliyet matrisi kullanılır.
  - Örnekleme tabanlı yaklaşımlar: çoğunluk sınıfını alt örnekleme (undersampling) ya da nadir sınıfı aşırı örnekleme (oversampling).
- Model kestirimi ve veri bölme yöntemleri
  - Eğitim/test bölmesi (ör. %80/%20), parametre seçimi için doğrulama (validation) kümesi.
  - Resubstitution, hold-out, leave-one-out, k-katlı çapraz doğrulama ve bootstrap.
- Python ile uygulama (Jupyter, scikit-learn)
  - Telekomünikasyon müşteri veri setinde Gaussian Naive Bayes; Iris veri setinde k-NN; karar ağacı sınıflayıcısı ve karışıklık matrisi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Karışıklık matrisini doğru okumak
  - Gerçek sınıfın satırda, tahmin edilen sınıfın sütunda olduğu yerleşim ezberlenmeli; bazı kaynaklar yerlerini değiştirir. TP, TN, FP, FN gözlerinin yeri "gözü kapalı" yazılabilmeli.
  - $a, b, c, d$ yerine TP, FN, FP, TN kavramlarıyla düşünmek daha doğrudur.
- Dengesiz veride doğruluk yeterli bir ölçü değildir
  - 990 negatif, 10 pozitif örnekte her şeye "negatif" diyen bir model %99 doğruluk alır ama önemli olan 10 pozitif örneğin hepsini kaçırır (ör. 10 sahtekâr ya da 10 saldırgan).
- Precision ve recall'u ayrı ayrı yorumlamak zordur
  - Biri yüksekken diğeri düşük olabilir; bu yüzden tek bir ölçü olan F-measure ile modeller karşılaştırılır.
- ROC eğrisi dikkat ister
  - Kavramı zor değil ama hesapta kolay hata yapılır; her eşikte karışıklık matrisini yeniden kurmak hatayı azaltır.
- Maliyet karşılaştırması
  - Maliyet matrisinde en büyük değer en istenmeyen hataya verildiği için düşük maliyetli model tercih edilir.
  - Farklı test kümelerinde (gerçek sınıf dağılımları farklı) elde edilmiş iki model doğrudan karşılaştırılamaz.
- K-katlı çapraz doğrulamada katlar rastgele oluşturulmalıdır
  - Veri çoğunlukla sınıflara göre sıralı gelir; ilk örnekleri bir kata almak katın tek sınıftan oluşmasına yol açar.

## Kısa Tekrar Notları

- Gerçek sınıf satırda, tahmin sütunda: satır toplamı gerçek sınıf sayısı, sütun toplamı sınıflayıcının o sınıf dediği sayı.
- $Precision = TP/(TP+FP)$, $Recall = TPR = TP/(TP+FN)$, $FPR = FP/(FP+TN)$, $Specificity = TN/(TN+FP)$.
- $F = 2rp/(r+p)$; dengesiz veride model seçimi F-measure ile yapılır.
- ROC: x ekseni FPR, y ekseni TPR. (0,0) her şeye negatif, (1,1) her şeye pozitif, (TPR=1, FPR=0) ideal.
- Köşegen rastgele tahmindir; altında kalan eğri, tahminlerin gerçeğin tersi olduğunu gösterir.
- ROC için olasılık/skor üreten sınıflayıcı gerekir; skorlar azalan sırada dizilir, her farklı skor eşik olarak denenir.
- AUC 1'e yakınsa iyi, 0.5 rastgele tahmin.
- Dengesizlik çözümleri: sınıf tabanlı sıralama, maliyete duyarlı sınıflandırma, alt/aşırı örnekleme.
- Doğrulama kümesi hiperparametre seçimi (ör. k-NN'de K) için, test kümesi son değerlendirme içindir.
- Resubstitution aşırı iyimser, hold-out kötümser hata kestirimi verir; leave-one-out küçük veri için uygundur ama $n$ model ister; k-katlı çapraz doğrulama en yaygın yöntemdir ($k=n$ olunca leave-one-out olur).
- scikit-learn akışı: `train_test_split` → `fit` → `predict` → doğruluk/karışıklık matrisi.

## Detaylı Açıklamalar

- **Dengesiz veride ölçüler.** İlk örnekte 1000 test örneğinin 10'u pozitif, 990'ı negatiftir. Karışıklık matrisi TP=10, FN=0, FP=10, TN=980 olan bir model için precision $10/20 = 0.5$, recall $10/10 = 1$, doğruluk $990/1000 = 0.99$ çıkar (ekrandan, 00:35:00). İkinci modelde TP=1, FN=9, FP=0, TN=990 ise precision 1, recall 0.1, F-measure yaklaşık 0.18'dir; doğruluğu (0.991) birinciden biraz yüksek olsa da F-measure'ı düşük olduğu için birinci model daha başarılı kabul edilir.
  - Ders sonrası not: Slaytta ve derste birinci modelin F-measure'ı 0.62 olarak verildi; $2 \cdot 1 \cdot 0.5 / (1 + 0.5) = 0.667$ olduğu için doğrusu yaklaşık 0.67'dir (python ile hesaplandı).
- **Dengeli ve dengesiz veride aynı TPR.** TP=40, FN=10, FP=10, TN=40 olan dengeli veride precision, recall, F ve doğruluk 0.8'dir (ekrandan, 00:40:00). Pozitif 50, negatif 5000 olan veride TP=40, FN=10, FP=1000, TN=4000 olursa recall yine 0.8, FPR yine $1000/5000 = 0.2$ kalır, ama precision $40/1040 \approx 0.04$'e düşer. Doğruluk $4040/5050 = 0.8$ olarak aynı kalır.
- **ROC eğrisi çizimi.** On test örneğinin pozitif sınıfa ait olma skorları ve gerçek sınıfları (ground truth) verilmiştir (ekrandan, 01:25:00). Eşik $t$ seçilip skoru $t$ ve üstü olan örneklere pozitif denir. $t=0.25$ için TPR=1, FPR=1; $t=0.43$ için TPR=0.8, FPR=1; $t=0.53$ için TPR=0.8, FPR=0.8; $t=0.76$ için TPR=0.6, FPR=0.8 bulunur. Örnek sayısı arttıkça eşikler sıklaşır ve eğri yumuşar.
- **Karar ağacından olasılık.** Karar ağacı yalnız sınıf etiketi verir; yapraklara sınıfa ait olma olasılıkları yazılabilirse ağaçtan da ROC eğrisi çizilebilir. Bayes sınıflayıcısı zaten olasılık üretir.
- **İki modelin ROC eğrisi.** Düşük FPR bölgesinde M1, yüksek FPR bölgesinde M2 daha iyidir; genel karşılaştırma AUC ile yapılır.
  - Ders sonrası not: Hoca slayttaki "M2 is better for large FPR" ifadesinde hata olduğunu düşündü; ifade büyük olasılıkla doğrudur, çünkü kastedilen yüksek FPR bölgesinde M2'nin eğrisinin (TPR'sinin) daha yukarıda olmasıdır.
- **Maliyet matrisi.** $C(+,+) = -1$, $C(+,-) = 100$, $C(-,+) = 1$, $C(-,-) = 0$ (ekrandan, 01:45:00). Maliyet, karışıklık matrisi ile maliyet matrisinin karşılıklı gözlerinin çarpımlarının toplamıdır. M1 (150, 40; 60, 250) için $-150 + 4000 + 60 = 3910$, doğruluk %80; M2 (250, 45; 5, 200) için $-250 + 4500 + 5 = 4255$, doğruluk %90.
- **Örnekleme.** Alt örneklemede çoğunluk sınıfından nadir sınıf kadar örnek rastgele seçilir. Aşırı örneklemede nadir sınıfın her öznitelik için ortalaması ve standart sapması hesaplanır, bu dağılımın oluşturduğu "bulut" içinde rastgele yeni örnekler üretilir.
- **Veri bölme yöntemleri.** Resubstitution'da verinin tamamı hem eğitimde hem testte kullanılır, sonuç aşırı iyimserdir. Hold-out'ta verinin yarısı ya da üçte ikisi eğitime, kalanı teste ayrılır; kümeler bağımsızdır, hata kestirimi kötümserdir. Leave-one-out'ta her seferinde tek örnek test için dışarıda bırakılır; örnek sayısı kadar model gerekir. K-katlı çapraz doğrulamada veri $k$ parçaya bölünür, her parça bir kez test olur, $k$ sonucun ortalaması alınır (ekrandan, 02:15:00).
- **Python uygulaması.** Müşteri veri setinde 11 öznitelik ve 4 sınıflı `custcat` hedefi vardır; %80/%20 bölmeyle eğitim kümesi (800, 11), test kümesi (200, 11) olur (ekrandan, 02:35:00). `GaussianNB` ile test doğruluğu derste yaklaşık %36.5 çıktı. Iris veri setinde (150 örnek, 3 sınıf, 4 öznitelik) veriler standartlaştırılıp K=5 ile en yakın komşular bulundu; komşuların çoğunluk sınıfı yeni örneğin sınıfı oldu.
  - Ders sonrası not: Hoca `StandardScaler`'ın veriyi min-max ile [-1, 1] aralığına getirdiğini söyledi; doğrusu ortalaması 0, varyansı 1 olacak biçimde standartlaştırmadır (defterdeki açıklama da böyledir, ekrandan, 02:30:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
