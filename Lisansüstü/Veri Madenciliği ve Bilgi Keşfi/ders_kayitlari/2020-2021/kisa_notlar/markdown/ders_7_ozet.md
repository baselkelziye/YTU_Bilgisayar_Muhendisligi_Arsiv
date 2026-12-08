# Ders 7 Çalışma Özeti

## Genel Konular

- Model tahmini (model estimation) ve veri bölme
  - Sınıflandırmada etiketli veri eğitim (training) ve test kümelerine ayrılır. Eğitim kümesiyle bir öğrenme algoritması model kurar, test kümesindeki örneklerin sınıfı bu modelle tahmin edilir (ekrandan, 00:25:00).
  - Parametre ayarı (hiperparametre seçimi) gerekiyorsa veri üçe ayrılır: eğitim, doğrulama (validation) ve test. Eğitim kümesinde birden çok model eğitilir, doğrulama kümesinde hiperparametreler ayarlanıp en iyi model seçilir, test kümesinde seçilen modelin son başarısı ölçülür.
  - İyi bir model hem düşük eğitim hatasına hem düşük genelleme hatasına sahip olmalıdır. Eğitim verisine fazla uyan bir model, eğitim hatası daha yüksek bir modelden daha kötü genelleyebilir; buna aşırı öğrenme (model overfitting) denir (ekrandan, 00:35:00).
  - Eğitim kümesi küçükse modelin genelleme yeteneği düşer; test kümesi küçükse tahmin edilen hata oranına duyulan güven düşer.
- Veri bölme yöntemleri
  - Resubstitution: bütün veriyle eğitilir, aynı veriyle test edilir. Hata iyimser (düşük) görünür; gerçek problemlerde pek kullanılmaz.
  - Holdout: verinin yarısı ya da üçte ikisi eğitime, kalanı teste ayrılır. Hata daha gerçekçidir; ama veri azsa verinin tamamı test ortamında görülmemiş olur.
  - Leave-one-out: $n$ örnekten $n-1$'i eğitime, kalan bir örnek teste ayrılır; işlem $n$ kez tekrarlanır. Küçük veri setlerinde tercih edilir; $n$ kez model kurmak işlem maliyetini artırır.
  - k-katlı çapraz doğrulama (k-fold cross validation): veri $P$ ayrık alt kümeye bölünür ($1 \le P \le n$); $P-1$ alt küme eğitime, kalan biri teste ayrılır ve test parçası her seferinde değişir. Her bölmede ölçülen metriklerin (accuracy, precision, recall) ortalaması alınır (ekrandan, 00:40:00).
  - Bootstrap: yeniden örnekleme (resampling) ile, orijinal veri dağılımına benzeyen yeni örnekler üretilerek veri çoğaltılır.
- Sınıf karışıklık matrisi (confusion matrix)
  - Hocanın tercih ettiği düzen: satırlar gerçek sınıf (actual class), sütunlar tahmin edilen sınıf (predicted class). Kaynaklarda yerleri değişebilir.
  - İki sınıflı (binary) durumda: $a$ = TP, $b$ = FN, $c$ = FP, $d$ = TN (ekrandan, 00:45:00).
  - $\text{Accuracy} = \dfrac{a+d}{a+b+c+d} = \dfrac{TP+TN}{TP+TN+FP+FN}$; ana köşegen toplamı bölü bütün gözlerin toplamı.
- Doğruluğun (accuracy) yetersizliği ve alternatif ölçüler
  - Dengesiz veride bütün örneklere çoğunluk sınıfı ("hayır") diyen bir sınıflayıcı yaklaşık %99 doğruluk alır ama azınlık sınıfını hiç bulamaz.
  - $\text{Precision}\ (p) = \dfrac{a}{a+c}$ (sütun toplamına oran), $\text{Recall}\ (r) = \dfrac{a}{a+b}$ (satır toplamına oran), $F = \dfrac{2rp}{r+p} = \dfrac{2a}{2a+b+c}$ (ekrandan, 00:50:00).
  - Precision, recall ve F-measure pozitif sınıfa göre yazılır; çok sınıflı matriste her sınıf için ayrı hesaplanır.
  - Diğer ölçüler: $\text{ErrorRate} = 1 - \text{accuracy}$, $\text{Specificity} = \text{TN Rate} = \dfrac{TN}{TN+FP}$, $\text{FP Rate} = \alpha = \dfrac{FP}{TN+FP} = 1-\text{specificity}$, $\text{FN Rate} = \beta = \dfrac{FN}{FN+TP} = 1-\text{sensitivity}$, $\text{Power} = \text{sensitivity} = 1-\beta$ (ekrandan, 01:25:00).
- Dengesiz sınıf problemi (class imbalance problem)
  - Bir sınıfta diğerlerinden çok daha fazla kayıt vardır: kredi kartı sahteciliği, saldırı tespiti (intrusion detection), üretim bandındaki kusurlu ürünler, müşteri kaybı (churn) analizi (ekrandan, 01:15:00).
  - Bu verilerde yalnız doğruluğa bakılmaz; precision, recall ve F-measure mutlaka eklenir.
- ROC eğrisi (Receiver Operating Characteristic)
  - Tespit oranı (TPR, recall) ile yanlış alarm oranı (FPR) arasındaki ödünleşimi gösteren grafiktir; yatay eksen FPR, dikey eksen TPR'dir.
  - Çizebilmek için sınıflayıcının sürekli bir skor (ör. sınıfa ait olma olasılığı) üretmesi gerekir; eşik değeri değiştirilerek her eşik için (FPR, TPR) noktası bulunur.
  - Köşegen doğru rastgele tahmin (random guess) çizgisidir. Amaç eğri altındaki alanı (AUC) büyütmektir; ideal modelde alan 1, rastgele tahminde 0.5'tir.
  - Bir model küçük FPR'lerde, diğeri büyük FPR'lerde daha iyi olabilir; eğriler kesişebilir.
- Dengesiz sınıf problemiyle başa çıkma
  - Sınıf tabanlı sıralama (class-based ordering): nadir sınıfın kurallarına yüksek öncelik verilir.
  - Maliyete duyarlı sınıflandırma (cost-sensitive classification): nadir sınıfın hatasına büyük maliyet atayan bir maliyet matrisi kurulur, karışıklık matrisinin gözleri maliyetlerle çarpılıp toplanır.
  - Örnekleme tabanlı yaklaşımlar: çoğunluk sınıfında alt örnekleme (undersampling) ya da nadir sınıfta aşırı örnekleme (oversampling) (ekrandan, 01:50:00).
- Örnek tabanlı öğrenme ve k-en yakın komşu (k-NN)
  - Ezberci öğrenici (rote learner) eğitim verisini ezberler; yalnız test kaydı bir eğitim kaydıyla birebir eşleşirse sınıflar.
  - En yakın komşu yaklaşımı: birebir aynısı yoksa en benzeyenler bulunur. "Ördek gibi yürüyor, ördek gibi vaklıyorsa muhtemelen ördektir."
  - Bir kaydın $k$ en yakın komşusu, ona en küçük $k$ uzaklığa sahip veri noktalarıdır (ekrandan, 02:20:00).
  - Uzaklık ölçüsü genelde Öklid: $d(p,q) = \sqrt{\sum_{i=1}^{n}(p_i - q_i)^2}$.
  - Karar: $k$ komşu arasında çoğunluk oyu ya da uzaklığa göre ağırlıklı oy ($w = 1/d^2$).

## Hocanın Özellikle Vurguladığı Kısımlar

- Precision ve recall her sınıf için ayrı hesaplanabilmeli
  - Hoca, iki sınıflı değil dört sınıflı bir matris verildiğinde her sınıf için precision ve recall'u (sütun ve satır toplamlarıyla) hesaplayabilmeyi açıkça beklediğini söyledi.
  - Recall satır doğrultusunda, precision sütun doğrultusunda toplam alınarak bulunur.
- Accuracy tek başına yeterli değildir
  - Dengesiz veride %99 doğruluk, azınlık sınıfını hiç bulamayan bir modelden gelebilir. F-measure iki modeli karşılaştırmada daha iyi bir göstergedir.
- Dengesiz veri çok önemli ama çoğu zaman atlanan bir konudur
  - Bir çalışmaya başlarken verinin sınıflara dengeli dağılıp dağılmadığına mutlaka bakılmalıdır.
- k-NN'de ölçekleme şarttır
  - Değer aralıkları çok farklı öz nitelikler (ör. 10 bin ile 1 milyon arası ve 1.5 ile 1.8 arası) uzaklığa farklı ağırlıkla katılır; min-max (0-1) ya da z-score normalizasyonu yapılmalıdır.
- Temel sınıflayıcılar (base classifiers)
  - Yeni geliştirilen bir modelin başarısı karar ağacı, k-NN gibi temel sınıflayıcılarla karşılaştırılmalıdır.
- ROC eğrisinin 10 örnekle adım adım kurulması
  - Hoca bu örneği konuyu kavramak için akılda tutulacak güzel bir örnek olarak niteledi.

## Kısa Tekrar Notları

- Eğitim/test; hiperparametre ayarı varsa eğitim/doğrulama/test.
- Overfitting: düşük eğitim hatası, yüksek genelleme hatası.
- Bölme yöntemleri: resubstitution, holdout, leave-one-out, k-fold cross validation, bootstrap.
- Karışıklık matrisi: satır gerçek, sütun tahmin; TP, FN / FP, TN.
- Accuracy $= (TP+TN)/\text{toplam}$; precision $= TP/(TP+FP)$; recall $= TP/(TP+FN)$; $F = 2rp/(r+p)$.
- Specificity $= TN/(TN+FP)$ = negatif sınıfın recall'u.
- ROC: x ekseni FPR, y ekseni TPR; eşik değiştirilerek çizilir; AUC ideal 1, rastgele 0.5.
- Dengesizlikle başa çıkma: sınıf tabanlı sıralama, maliyet matrisi, alt/aşırı örnekleme.
- k-NN: tembel öğrenici (lazy learner), model kurmaz; sınıflama pahalıdır; $k$ çok küçükse gürültüye duyarlı, çok büyükse başka sınıflardan noktalar girer; ikili problemde $k$ tek seçilir.
- k-NN hızlandırma: k-d ağaçlarıyla arama bölgesi daraltılır.

## Detaylı Açıklamalar

- Veri bölme ve model seçimi
  - Slayttaki iki şemada solda veri yalnız eğitim ve test olarak bölünür (Train Model, Evaluate Model). Sağda eğitim kümesinde birden çok model (ör. lojistik regresyon, karar ağacı, KNN) eğitilir, doğrulama kümesinde hiperparametreler ayarlanıp en iyi model seçilir, test kümesinde ise seçilen modelin son başarısı çeşitli metriklerle (ör. karışıklık matrisi) ölçülür (ekrandan, 00:25:00).
  - Aşırı öğrenmeden kaçınmak için eğitim örneği sayısı artırılabilir ya da model çok fazla iterasyonla eğitilmek yerine daha az iterasyonla denenebilir.
- k-katlı çapraz doğrulama
  - Slayttaki 5-katlı örnekte veri Fold 1-5 diye beş parçaya bölünür. Split 1'de Fold 1 test, diğer dördü eğitim verisidir ve Metric 1 kaydedilir; Split 2'de test parçası Fold 2 olur, bu böyle Split 5'e kadar sürer (ekrandan, 00:40:00). Böylece yalnız 5 model kurulur ve her örnek bir kez test edilir. Nihai başarı beş metriğin ortalamasıdır.
  - Slayta göre bu yöntem holdout ile leave-one-out arasında bir uzlaşmadır ve pratikte en çok kullanılan yöntemdir; leave-one-out, veri çok büyükse yerini k-katlı çapraz doğrulamaya bırakır.
- Precision ve recall örnekleri (ekrandan, 00:55:00 ve 01:20:00)

  | Model | TP | FN | FP | TN | Precision | Recall | F | Accuracy |
  |---|---|---|---|---|---|---|---|---|
  | 1 | 10 | 0 | 10 | 980 | 0.5 | 1 | 0.62 (slayt) | 0.99 |
  | 2 | 1 | 9 | 0 | 990 | 1 | 0.1 | 0.18 | 0.991 |
  | 3 | 40 | 10 | 10 | 40 | 0.8 | 0.8 | 0.8 | 0.8 |
  | 4 | 40 | 10 | 1000 | 4000 | ≈0.04 | 0.8 | ≈0.08 | ≈0.8 |

  - Model 1 ile 2 aynı dağılımdadır (10 evet, 990 hayır). Model 2'nin doğruluğu daha yüksek görünse de F-measure'ı 0.18'dir; Model 1 (F ≈ 0.62) daha iyi modeldir.
  - Model 3 dengeli veridedir (50'ye 50), her iki sınıfta eşit hata yapılmış, bütün ölçüler 0.8'dir. Model 4'te evet sınıfı 50, hayır sınıfı 5000 örnektir; recall yine 0.8 ve doğruluk yaklaşık 0.8 olsa da precision $40/1040$ olduğundan F-measure çok düşüktür.
  - Ders sonrası not: Model 1'in slayttaki F değeri 0.62 yazılıdır; $2 \cdot 1 \cdot 0.5/(1+0.5) = 0.667$'dir (python ile kontrol edildi). Hoca bir yerde precision'ı "%5" dedi; doğrusu 0.5 (%50). Model 4 için hoca precision'ı "binde 4" dedi; $40/1040 \approx 0.038$, yani yaklaşık %4'tür. Bu değerle F $\approx 0.073$ çıkar; slaytta 0.08 yazdığı söylendi. <!-- BELİRSİZ: Model 4 slaydının değerleri karede okunamadı; satırlar altyazıdan (40, 10, 1000, toplam 50 ve 5000) kuruldu. -->
- ROC eğrisinin kurulması (ekrandan, 01:40:00)
  - 10 örneğin skorları küçükten büyüğe dizilir; sınıfları: 0.25 (+), 0.43 (−), 0.53 (+), 0.76 (−), 0.85 (−), 0.85 (−), 0.85 (+), 0.87 (−), 0.93 (+), 0.95 (+). Beş pozitif, beş negatif vardır.
  - Her eşik $t$ için skoru $\ge t$ olanlara pozitif denir; TP, FP, TN, FN sayılır, $TPR = TP/(TP+FN)$ ve $FPR = FP/(FP+TN)$ hesaplanır.

  | Eşik ≥ | 0.25 | 0.43 | 0.53 | 0.76 | 0.85 | 0.85 | 0.85 | 0.87 | 0.93 | 0.95 | 1.00 |
  |---|---|---|---|---|---|---|---|---|---|---|---|
  | TP | 5 | 4 | 4 | 3 | 3 | 3 | 3 | 2 | 2 | 1 | 0 |
  | FP | 5 | 5 | 4 | 4 | 3 | 2 | 1 | 1 | 0 | 0 | 0 |
  | TN | 0 | 0 | 1 | 1 | 2 | 3 | 4 | 4 | 5 | 5 | 5 |
  | FN | 0 | 1 | 1 | 2 | 2 | 2 | 2 | 3 | 3 | 4 | 5 |
  | TPR | 1 | 0.8 | 0.8 | 0.6 | 0.6 | 0.6 | 0.6 | 0.4 | 0.4 | 0.2 | 0 |
  | FPR | 1 | 1 | 0.8 | 0.8 | 0.6 | 0.4 | 0.2 | 0.2 | 0 | 0 | 0 |

  - Noktalar (FPR, TPR) düzleminde birleştirilince basamaklı bir eğri çıkar; örnek az olduğu için eğri kesiklidir, örnek ve skor sayısı arttıkça düzgün bir eğriye yaklaşır.
- Maliyet matrisi örneği (ekrandan, 01:45:00)
  - Maliyet matrisi $C(i,j)$ (satır gerçek, sütun tahmin): $C(+,+) = -1$, $C(+,-) = 100$, $C(-,+) = 1$, $C(-,-) = 0$. Pozitifi kaçırmanın (FN) maliyeti 100'dür.
  - Model $M_1$: TP = 150, FN = 40, FP = 60, TN = 250; doğruluk %80; maliyet $150(-1) + 40(100) + 60(1) + 250(0) = 3910$.
  - Model $M_2$: TP = 250, FN = 45, FP = 5, TN = 200; doğruluk %90; maliyet $-250 + 4500 + 5 + 0 = 4255$.
  - Maliyeti düşük olan model tercih edilir: doğruluğu düşük olan $M_1$ maliyet açısından daha iyidir. Hoca, iki modelin gerçek sınıf dağılımlarının farklı olduğunu (toplam 500 ama $M_1$'de 190 pozitif/310 negatif, $M_2$'de 295 pozitif/205 negatif), bu yüzden karşılaştırmanın tam tutarlı olmadığını belirtti.
- Aşırı örneklemede yeni örnek üretme
  - Nadir sınıf bir küme gibi düşünülür; merkezi ve her boyuttaki standart sapması bulunarak bir hacim tanımlanır, yeni örnekler bu hacim içinde üretilir.
- Dört sınıflı karışıklık matrisi (ekrandan, 02:10:00 ve 02:15:00): bkz. genişletilmiş not, Örnek Sorular. Doğruluk $63/127 \approx 0.50$ (tahtada 0.49), A sınıfı için recall $50/108$, precision $50/53$; C sınıfı için recall 1, precision $4/26$.
- k-NN ayrıntıları
  - Voronoi diyagramı: 1-NN için düzlemin her noktası en yakın eğitim örneğinin bölgesine atanır; çözüm kümesinin nasıl işlediğini göstermek içindir, çizmek pahalıdır ve gerekmez.
  - $k$ seçimi ayarlanması gereken bir parametredir; doğrulama kümesiyle seçilebilir. $k$ çok küçükse gürültü noktalarına duyarlı, çok büyükse komşuluk başka sınıflardan noktalar içerir (ekrandan, 02:25:00).
  - k-NN tembel öğrenicidir: açık bir model kurmaz; her yeni test örneği için bütün eğitim örneklerine uzaklık hesaplanıp sıralanır, bu yüzden sınıflama görece pahalıdır. Keyfi biçimli karar sınırları üretebilir; eksik öz nitelikleri ele almak zordur.
  - k-d ağaçları: öz niteliklerin değer aralıklarında kırılma noktaları (ör. aralığın ortası ya da nokta yoğunluğuna göre) tanımlanarak test örneğinin düştüğü bölge daraltılır; uzaklık yalnız o bölgedeki örneklere hesaplanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
