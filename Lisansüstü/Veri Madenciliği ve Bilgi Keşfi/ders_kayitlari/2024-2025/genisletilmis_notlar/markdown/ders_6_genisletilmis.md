# Ders 6 Genişletilmiş Notu: Öğrenci Makale Sunumları: Veri Madenciliği Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Getiri Tahminiyle Portföy Optimizasyonu
- 3. Kalp Yetmezliği Hastalarında Sağkalım Tahmini
- 4. Kredi Kartı Dolandırıcılık Tespiti: Klasik Yöntemler ve CNN
- 5. Kablosuz Sensör Ağlarında Hizmet Reddi Saldırısı Tespiti
- 6. Otel Özniteliklerinin Müşteri Memnuniyetine Asimetrik Etkisi
- 7. Meme Kanseri Teşhisinde PCA ve Oylama Sınıflandırıcısı
- 8. E-Ticarette Alışveriş Davranışı Tahmini
- 9. El Yazısı Hareketlerinden Alzheimer Sınıflandırması
- 10. Topluluk Yöntemleriyle Kredi Kartı Dolandırıcılık Tespiti
- 11. Hepatit C Hastalarının Sınıflandırılması
- Örnek Sorular

## 1. Dersin Biçimi

Bu ders, öğrencilerin seçtikleri bir veri madenciliği makalesini sunduğu bir oturumdu. Her sunucu önce makaleyi tanıttı, sonra makaledeki deneyleri kendi kodu ile yeniden üretti ve kendi eklediği bir değişikliğin (farklı ön işleme, farklı optimizasyon, farklı model) sonuçlarını makaleninkilerle karşılaştırdı.

Hoca ilk sunumda bir kural koydu: sunucu makalenin ilk sayfasını açmalı, makaleyi kimlerin hangi yıl yazdığını ve makaleyi neden seçtiğini kısaca söylemelidir. Her sunumdan sonra hoca ve dinleyen öğrenciler soru sordu. Toplam on sunum dinlendi. Hocanın sorularında en çok dönen konu dengesiz veri ve bu veride hangi başarım ölçütünün kullanılacağıydı.

## 2. Getiri Tahminiyle Portföy Optimizasyonu

### 2.1 Problem ve Veri

Sunulan makale (2021) derin öğrenme ve makine öğrenmesi modelleriyle getiri tahmini yapıp bu tahminleri portföy optimizasyonunda kullanıyordu. Giriş slaytına göre hisse senedi piyasası doğrusal olmayan, dinamik, kaotik ve gürültülü bir sistemdir. Siyasi gelişmeler, şirketlerin iç ve dış politikaları, ekonomik göstergeler, faiz oranları ve yatırımcı duyguları fiyatları etkiler. Bu yüzden hisse piyasasında zaman serisi tahmini zor bir problemdir (ekrandan, 00:05:00).

Hoca burada portföyü kısaca tanımladı: portföy, seçilen hisse senetlerinden oluşan bir sepettir.

Veri seti, Çin menkul kıymetler 100 endeksindeki hisselerden oluşuyordu: 49 hisse, 2007-2015 dönemi. Veri zaman sırasına göre üçe bölündü: ilk 4 yıl eğitim, sonraki 1 yıl doğrulama, son 2 yıl test. Bölmeden önce standart ölçekleme (StandardScaler) yapıldı; sunucu normalizasyon yapılmazsa eğitimde beklenen sonuçların alınamayacağını belirtti.

### 2.2 Tahmin Modelleri ve Hiperparametre Araması

Makalede CNN, LSTM, RF, DMLP, ARIMA ve SVR modelleri kullanıldı. Hiperparametreler ızgara araması (grid search) ile bulundu. Izgara araması, verilen değer aralıklarındaki bütün olasılıkları (ör. aktivasyon fonksiyonu olarak ReLU, optimizasyon algoritması olarak Adam ya da SGD) tek tek deneyerek en uygun birleşimi verir. ARIMA ve SVR için hangi parametrelerin optimize edildiği yazılmış, ama bulunan değerler verilmemişti.

Tahmin başarımı üç ölçütle değerlendirildi:

- **Ortalama mutlak hata (MAE):** Tahmin ile gerçek değer arasındaki farkların mutlak değerlerinin ortalaması.
- **Ortalama karesel hata (MSE):** Aynı farkların karelerinin ortalaması.
- **İsabet oranı (hit rate):** Modelin doğru tahmin ettiği noktaların toplam noktalara oranı. HR+ pozitif getirileri, HR− negatif getirileri doğru tahmin etme oranıdır.

Bu ilk aşamada RF en iyi, DMLP en kötü sonucu verdi.

### 2.3 Portföy Modelleri: MVF ve Omega Fonksiyonu

İkinci aşamada tahminler iki portföy modeline verildi:

- **Tahminle ortalama-varyans (MVF):** Markowitz ortalama-varyans modeli portföyün beklenen getirisini artırmaya, riskini (varyansı) azaltmaya çalışır. MVF bu modele tahmin edilen getirileri ve tahmin hatalarını ekler.
- **Omega fonksiyonu (OF):** Getirilerin asimetrik özelliklerini dikkate alır ve yüksek Omega değerine sahip varlıkların seçilmesini destekler.

Amaç hisseleri elemek değildir; 49 hissenin hepsi kullanılır, ama bazılarına daha büyük, bazılarına daha küçük ağırlık verilir. Parametreler şöyleydi: MVF'de tahmin getiri parametresi (örneklem süresi) 20 işlem günü, her ağırlık 0 ile 1 arasında; OF'de eşik değer 0 (getiriler pozitif ve negatif diye ayrılır).

> **Ders sonrası not:** Sunucu "ağırlıkların toplamı 0" dedi (00:09:20). Ağırlıklar 0 ile 1 arasında olduğuna göre toplamları büyük olasılıkla 1'dir; portföy ağırlıklarında olağan kısıt budur.

### 2.4 Portföy Başarım Ölçütleri

Portföy için altı ölçüt kullanıldı (ekrandan, 00:10:00):

- **ER (ortalama fazla getiri, mean excess return):** Portföyün risksiz bir alternatife göre ne kadar iyi olduğunu gösterir. Pozitifse portföy risksiz yatırımdan iyi, negatifse kötüdür.
- **SD (standart sapma):** Portföy getirilerinin ne kadar değişken olduğunu, yani oynaklığını gösterir.
- **IR (bilgi oranı, information ratio):** Getiri ile risk (standart sapma) arasındaki ilişkiyi gösterir. 1'e yaklaştıkça ve büyüdükçe getiri riske göre daha iyidir.
- **TOR (toplam getiri, total return):** Belirli bir dönemde yatırımın genel başarısıdır.
- **MD (maksimum düşüş, maximum drawdown):** Portföyün bir düşüş sırasında zirve değerinden en çok ne kadar uzaklaştığıdır.
- **TUR (devir oranı, turnover rate):** Hisse ağırlıklarının zamanla ne kadar değiştiğini gösterir. Yüksek devir oranı sık al-sat yapıldığı anlamına gelir.

### 2.5 Sonuçlar ve İşlem Maliyeti

İşlem maliyeti hesaba katılmadan yapılan testte RF+MVF çok yüksek bir toplam getiri gösterdi (sunucuya göre yaklaşık %1780). Ardından RF+OF geldi (yaklaşık %679), DMLP en kötü kaldı.

Bu noktada hoca bir soru sordu.

**Soru:** En yüksek getiriyi veren RF modelinin devir oranı da en yüksek çıkmış. Yüksek devir oranı bir dezavantaj değil mi?
**Cevap:** Bu tabloda işlem maliyeti henüz hesaba katılmamıştı, bu yüzden sık al-satın zararı görünmüyordu. Makalenin sonraki adımında işlem maliyeti eklenince bu etki ortaya çıktı.

Makale daha sonra gerçekçi bir simülasyon kurdu. Önce temettü, vergi, kaldıraç ve işlem maliyeti ihmal edildi. Sonra her al-sat adımında birim işlem maliyeti uygulandı; maliyet her gün portföy ağırlıklarının değişiminden hesaplanıp getiriden düşüldü, ağırlıklar her işlem gününde yeniden optimize edildi. Sonuçta bütün modellerin getirisi düştü; özellikle CNN gibi sık al-sat yapan, devir oranı yüksek modeller işlem maliyetinden daha çok etkilendi. Yani hocanın sorusunda işaret ettiği etki burada görüldü.

İşlem maliyeti dahil sonuçlar (ekrandan, 00:15:00):

| Model | ER | SD | IR | TR | MD |
|---|---|---|---|---|---|
| DMLP+MVF | −0,10% | 0,6312 | −0,0015 | −16,42% | 76,15% |
| LSTM+MVF | 31,60% | 0,5617 | 0,5625 | 24,43% | 75,73% |
| CNN+MVF | 7,17% | 0,5540 | 0,1295 | 114,07% | 54,50% |
| SVR+MVF | 58,34% | 1,0327 | 0,5650 | 265,80% | 70,71% |
| RF+MVF | 134,76% | 1,6835 | 0,8005 | 806,52% | 63,10% |
| ARIMA+MVF | 13,01% | 0,3491 | 0,3726 | 93,01% | 64,95% |

| Model | ER | SD | IR | TR | MD |
|---|---|---|---|---|---|
| DMLP+OF | 4,07% | 0,8060 | 0,0505 | −30,00% | 78,69% |
| LSTM+OF | 95,31% | 1,3508 | 0,7056 | 22,21% | 88,37% |
| CNN+OF | 12,07% | 0,5167 | 0,2335 | 129,23% | 52,67% |
| SVR+OF | 87,56% | 1,4373 | 0,6092 | 390,46% | 74,93% |
| RF+OF | 50,87% | 0,6532 | 0,7788 | 285,40% | 72,82% |
| ARIMA+OF | 0,54% | 0,3433 | 0,0158 | 25,73% | 66,34% |

İşlem maliyeti eklendikten sonra da RF+MVF yaklaşık %806 toplam getiri ile en iyi model kaldı.

### 2.6 Sunucunun Eklediği Deney: Bayes Optimizasyonu

Sunucu verinin 49 hissesinden 48'ini Yahoo Finance'ten indirebildi (bir hissenin o dönemdeki verisi yoktu). Hacmi sıfır olan günleri denetledi, standart ölçekleme yerine 0-1 aralığına min-max normalizasyonu yaptı ve aynı zaman bölmesini kullandı.

Izgara araması yalnız verilen belirli değerleri dener. Bayes optimizasyonu ise bir aralığı akıllı bir stratejiyle tarar, değerleri tek tek denemez; bu yüzden daha hızlıdır ve daha iyi sonuç bulma olasılığı vardır. Sunucunun ana fikri şuydu: makalede hiperparametreler, Omega fonksiyonu ya da MVF modele eklenmeden önce bulunmuştu. Oysa portföy modeli eklendikten sonra oluşan veri üzerinde yeniden optimizasyon yapmak daha doğru olabilirdi. Bu yüzden iki ayrı hiperparametre araması yaptı: biri Omega fonksiyonu eklenmeden ham veri üzerinde, biri Omega fonksiyonu eklendikten sonra.

Model olarak BiLSTM ve GRU kullandı. Gizli katman sayısıyla uğraşmamak için sabit bir mimari seçti (bir derin öğrenme katmanı, bir bırakma (dropout) katmanı, yine bir derin öğrenme katmanı ve son katmanda yoğun (dense) katman) ve yalnız katmanlardaki nöron sayılarını optimize etti. Aşırı öğrenmeyi önlemek için erken durdurma (early stopping) ekledi. Pencere olarak 60 günlük veriden sonraki günler tahmin edildi.

Sonuçlar (ekrandan, 00:20:00):

| Ölçüt | BiLSTM+OF (Bayes) | GRU+OF (Bayes) | BiLSTM (Bayes) | GRU (Bayes) |
|---|---|---|---|---|
| IR | −0,0573 | 0,1074 | −1,34 | −3,54 |
| NR | %47,40 | %48,70 | %27,08 | %1,32 |
| ER | %47,45 | %49,91 | %29,21 | %−2,57 |
| SD | 0,0602 | 0,0680 | 0,067132 | 0,1487 |

Buradaki NR (net getiri), makaledeki toplam getiriye karşılık gelir. Omega fonksiyonu eklendikten sonra yapılan Bayes optimizasyonu, önceki optimizasyondan açıkça daha iyi sonuç verdi. En iyi sonuç GRU+OF ile %48,70 oldu. İlk aşamada (OF olmadan) BiLSTM daha iyi görünüyordu; yani optimizasyonun hangi adımda yapıldığı, hangi modelin "en iyi" sayılacağını da değiştirdi. Sunucu, getirinin makaledekinden düşük kalmasını daha basit bir model kullanmasına bağladı.

**Soru (hoca):** Sunumun ilk bölümünde 20 günlük bir pencere vardı. Burada da 20 günlük pencere kullandın mı?
**Cevap:** O 20 gün bir pencere değil, Omega ve MVF fonksiyonlarının içindeki 20 işlem günlük parametredir. Sunucu bu parametrelerin hepsini makaledeki gibi aldı.

**Soru (hoca):** Tahmin edilen şey ertesi günün rakamları mı?
**Cevap:** Evet, ertesi güne göre getiriler tahmin edildi.

**Soru (hoca):** Devir oranına ya da onun yarattığı kayba baktın mı?
**Cevap:** Devir oranı ve maksimum düşüş hesaplarında bütün modeller birbirine çok yakın (yaklaşık %33) çıktı, sunucu bu yüzden bu ölçütleri tabloya koymadı.

**Soru (bir öğrenci):** Çalışma canlı veri üzerinde denendi mi?
**Cevap:** Hayır. Bunun için al-sat yapan bir robot kurmak, işlem maliyetlerini oranlamak ve gerçek para kullanmak gerekir. Makale bu adımı simülasyonla yapmıştı; sunucu simülasyon adımından önceki bütün yapıyı çalıştırdı.

## 3. Kalp Yetmezliği Hastalarında Sağkalım Tahmini

### 3.1 Veri ve Yöntem

Sunulan makale (2021), SMOTE ve öznitelik seçimi kullanarak kardiyovasküler hastalığı olan kişilerin sağkalım tahminini iyileştirmeyi amaçlıyordu. Veri setinde 299 kalp hastası ve 13 sütun vardı. Hedef değişken (event), takip süresi içinde hastanın ölüp ölmediğini gösteriyordu. Diğer öznitelikler arasında cinsiyet, sigara kullanımı, diyabet gibi bilgiler vardı. Çalışma 40 yaş üstü hastalar üzerinde yapılmıştı.

Ön işlemede öznitelik önemi Random Forest ile bulundu. Hedefi en çok etkileyen iki öznitelik makalede de sunucunun denemesinde de aynı çıktı; sıralamanın <!-- BELİRSİZ: Bu iki özniteliğin adı altyazıda bozuk ("Time Macreaty"); biri büyük olasılıkla takip süresidir, ekranda görülmedi. --> geri kalanı farklıydı, çünkü makale hiperparametre vermemişti. Son aşamada hedefi en az etkileyen dört öznitelik çıkarıldı: makalede anemi, diyabet, cinsiyet ve sigara; sunucuda diyabet yerine yüksek tansiyon çıktı.

Dokuz sınıflandırıcı kullanıldı: DT, AdaBoost, LR, SGD, RF, GBM, ETC (Extra Trees), Gaussian Naive Bayes ve SVM. Veri %70 eğitim, %30 test olarak rastgele ayrıldı.

**SMOTE** azınlık sınıfındaki örnekleri yapay olarak çoğaltır: azınlık sınıfından rastgele bir örnek seçilir, bu örnekle komşu örnekler arasındaki Öklid uzaklığı hesaplanır, örnekle komşusunu birleştiren doğru üzerinde rastgele yeni bir örnek üretilir. Değerlendirmede doğruluk, kesinlik, duyarlılık ve F1 skoru kullanıldı.

### 3.2 Üç Deney

Birinci deneyde öznitelik seçimi ve SMOTE yapılmadan 12 öznitelikle eğitim yapıldı (ekrandan, 00:30:00):

| Algoritma | Doğruluk (sunucu) | Kesinlik | Duyarlılık | F1 | Doğruluk (makale) | Kesinlik | Duyarlılık | F1 |
|---|---|---|---|---|---|---|---|---|
| DT | 0,7777 | 0,7241 | 0,6363 | 0,6774 | 0,7889 | 0,80 | 0,79 | 0,79 |
| AdaBoost | 0,8222 | 0,9473 | 0,5454 | 0,6923 | 0,8223 | 0,83 | 0,82 | 0,82 |
| LR | 0,8222 | 0,84 | 0,6363 | 0,7241 | 0,8556 | 0,85 | 0,86 | 0,85 |
| SGD | 0,3666 | 0,366 | 1,0 | 0,5365 | 0,6667 | 0,62 | 0,67 | 0,63 |
| RF | 0,8666 | 0,92 | 0,6969 | 0,7931 | 0,8889 | 0,89 | 0,89 | 0,89 |
| GBM | 0,8555 | 0,8571 | 0,7272 | 0,7868 | 0,8444 | 0,84 | 0,84 | 0,84 |
| ETC | 0,8222 | 0,9047 | 0,5757 | 0,7037 | 0,8334 | 0,83 | 0,83 | 0,83 |
| GNB | 0,7555 | 0,7391 | 0,5151 | 0,6071 | 0,8667 | 0,86 | 0,87 | 0,86 |
| SVM | 0,8 | 0,8947 | 0,5151 | 0,6538 | 0,8667 | 0,87 | 0,87 | 0,86 |

Sunucunun F1 değerleri kesinlik ve duyarlılıktan $F_1 = \frac{2PR}{P+R}$ ile hesaplandığında yuvarlama farkı dışında tutuyor (python ile denetlendi). İki çalışmada da RF en iyi, SGD en kötü sonucu verdi. En büyük fark Gaussian Naive Bayes'teydi (sunucuda %75, makalede %86). Sunucu bunu hiperparametrelerin verilmemesine ve kendi küçük ızgara aramasına bağladı.

**Soru (bir öğrenci):** Eğitim ve test oranını nasıl ayırdın?
**Cevap:** Makaledeki gibi %70 eğitim, %30 test olarak rastgele ayrıldı.

İkinci deneyde SMOTE ile tüm öznitelikler kullanıldı. Sunucu eski hiperparametrelerle iyi sonuç alamayınca ızgara aramasını yeniden yaptı. RF'nin doğruluğu %87'den %86'ya hafifçe düştü, ama kesinlik ile duyarlılık birbirine yaklaştı. SMOTE'suz deneyde kesinlik ile duyarlılık arasında dengesiz veriden kaynaklanan belirgin bir fark vardı. Makalede ise SMOTE sonuçları daha çok iyileştirmişti: RF %88'den %91'e, Extra Trees %83'ten %92'ye çıkmıştı.

Üçüncü deneyde SMOTE ile birlikte en az etkili dört öznitelik çıkarıldı. Sunucuda karar ağacının doğruluğu 81'den 77'ye düştü, AdaBoost değişmedi, Extra Trees ise %81'den %86'ya çıktı; belirgin iyileşme yalnız Extra Trees'te görüldü. Makalede 13 öznitelikle 9 öznitelik karşılaştırıldığında hiçbir modelde düşüş görülmemişti (ekrandan, 00:35:00).

### 3.3 Hocanın Değerlendirmesi

> **Hocanın vurgusu:** Sınıflandırmada doğruluğa bakıyorsun, ama başta verinin sınıflara dağılımını vermedin. Veri dengesizse doğruluk çok anlamlı olmaz; onun yerine F1 skoruna bakmak daha doğrudur.

Sunucu dağılımı verdi: eğitim setinde 146 yaşayan, 63 ölen hasta vardı. Hoca bunun kabaca üçte bir, üçte iki oranında dengesiz bir veri olduğunu, bu durumda doğruluğun anlamlı olmadığını söyledi. Sunucunun bazı yerlerde F1 yerine yalnız doğruluğu yorumladığını belirtti ve bütün çalışma boyunca karşılaştırmanın aynı ölçütle (F1) yürütülmesinin daha iyi olacağını ekledi. Sunucu, RF'nin F1 skorunda da en iyi model olduğunu söyledi.

## 4. Kredi Kartı Dolandırıcılık Tespiti: Klasik Yöntemler ve CNN

### 4.1 Arka Plan

Sunulan makale, kredi kartı dolandırıcılığını güncel makine öğrenmesi ve derin öğrenme algoritmalarıyla tespit ediyordu. Sunucu dolandırıcılık tespit yöntemlerini üç grupta özetledi:

- **Geleneksel (istatistiksel, kural tabanlı) yöntemler:** "Şu olursa şunu yap" biçiminde kurallar. Dolandırıcılar taktik değiştirince işe yaramaz hâle gelirler.
- **Geleneksel makine öğrenmesi:** Karar ağacı, KNN, SVM ve benzerleri.
- **Derin öğrenme:** Yapay sinir ağları, evrişimli sinir ağları (CNN) ve yinelemeli sinir ağları (RNN).

Makalede altı geleneksel model ve bir CNN incelenmişti. Sunucu klasik modellerdeki sonuçlarını makaleninkilerle karşılaştırdı.

### 4.2 Veri Seti

Veri, Eylül 2013'te Avrupa'da yapılan kredi kartı işlemlerinin iki günlük bir bölümüydü ve 492 dolandırıcılık işlemi içeriyordu. Sütunlar şöyleydi (ekrandan, 00:40:00):

- **Time:** İlk işlemden sonra geçen süre (saniye).
- **V1-V28:** Kişisel veri içerdiği için temel bileşen analiziyle (PCA) dönüştürülmüş öznitelikler.
- **Amount:** Harcama tutarı.
- **Class:** 0 normal, 1 dolandırıcılık.

Verinin %99,82'si normal, %0,17'si dolandırıcılıktır; veri çok dengesizdir (highly imbalanced). Bu yüzden normal bir ayırma yerine katmanlı (stratified) ayırma yapıldı: sınıf oranı korunarak %20 test ayrıldı. Eğitim setinde 394, test setinde 98 dolandırıcılık örneği kaldı; test setinde 56.864 normal işlem vardı.

> **Ek bilgi (derste anlatılmadı):** Bu tanım, Kaggle'daki yaygın kredi kartı dolandırıcılık veri setine uyar; bu set büyük olasılıkla 284.807 işlem içerir. 492/284.807 yaklaşık %0,17 eder ve %20'lik test seti yaklaşık 56.962 işlemdir; bu da sunumdaki 56.864 + 98 = 56.962 ile tutarlıdır (python ile hesaplandı).

### 4.3 Klasik Modellerin Sonuçları

Sunucu karmaşıklık matrislerinde pozitif sınıfı (dolandırıcılık) daha çok doğru bulan tarafı yeşille işaretledi. Makalenin test setinde 101, sunucunun test setinde 98 dolandırıcılık vardı (ayırma farkından).

- **Lojistik regresyon:** Makale 64, sunucu 66 dolandırıcılığı doğru buldu.
- **Karar ağacı:** Makale 77, sunucu 72.
- **Random Forest:** Makale 68, sunucu 76.
- **SVM:** Makale çekirdek türünü vermemişti. Sunucu doğrusal çekirdekle denedi ve iyi sonuç alamadı. Gauss çekirdeği ve ızgara aramasıyla çekirdek parametresi optimize edilirse sonucun iyileşeceğini düşündü.
- **KNN:** Sunucuda çok kötü sonuç verdi.
- **XGBoost yerine Naive Bayes:** Makalede XGBoost 79 dolandırıcılık bulmuştu; sunucu onun yerine derste görülen Naive Bayes'i denedi, 66 dolandırıcılık buldu.

KNN karmaşıklık matrisleri (ekrandan, 00:45:00):

| | Makale: tahmin 0 | Makale: tahmin 1 | Sunucu: tahmin 0 | Sunucu: tahmin 1 |
|---|---|---|---|---|
| Gerçek 0 (normal) | 56.854 | 7 | 56.864 | 0 |
| Gerçek 1 (dolandırıcılık) | 20 | 81 | 94 | 4 |

Bu matrislerden hesaplanan değerler (python ile hesaplandı, derste hesaplanmadı): makalede kesinlik yaklaşık 0,92, duyarlılık yaklaşık 0,80, F1 yaklaşık 0,86; sunucuda kesinlik 1,0, duyarlılık yaklaşık 0,04, F1 yaklaşık 0,08. Sunucunun KNN'i normal işlemlerin hepsini doğru bulmuş, ama dolandırıcılıkların neredeyse hiçbirini yakalayamamıştır. Doğruluk iki durumda da %99,8'in üzerindedir; bu örnek dengesiz veride doğruluğun neden yanıltıcı olduğunu açıkça gösterir.

> **Ek bilgi (derste anlatılmadı):** Kesinlik $P = \frac{TP}{TP+FP}$, duyarlılık $R = \frac{TP}{TP+FN}$ ve $F_1 = \frac{2PR}{P+R}$ ile hesaplanır. Pozitif sınıf çok az olduğunda doğruluk neredeyse tamamen negatif sınıf tarafından belirlenir, bu yüzden pozitif sınıfın kesinlik, duyarlılık ve F1 değerleri ayrıca izlenir.

**Soru (hoca):** Eğitim ve test verisini dengelemek için bir alt örnekleme (undersampling), yani çok örnekli sınıfı azaltma denedin mi?
**Cevap:** Düşünüldü ama zaman yetmedi; gelecek çalışma olarak yazıldı.

**Soru (hoca):** Makalede KNN 81 dolandırıcılığı nasıl bulabilmiş, onlar alt örnekleme yapmış olabilir mi?
**Cevap:** Makale klasik modeller için bunu belirtmemiş; yalnız CNN tarafında alt örnekleme yaptığını göstermiş. Sunucu kendi uygulamasında bir hata yapmış olabileceğini düşündü.

Eğitim seti grafiklerinde RF ve karar ağacı hem doğrulukta hem F1'de çok yüksek değerlere ulaştı; yani eğitim verisinde iki sınıfı da çok iyi ayırabildiler. Sunucu eğitimde F1 skoru yüksek olanların testte de başarılı olacağını tahmin etti. Testte RF yaklaşık 0,80'e, karar ağacı yaklaşık 0,73'e ulaştı; ardından lojistik regresyon ve SVM geldi. Sunucunun başarı sıralaması RF, karar ağacı, lojistik regresyon, SVM, Naive Bayes, KNN oldu.

### 4.4 Makaledeki CNN

Makaledeki CNN için epok-kayıp grafiğinde eğitim ve doğrulama kaybı yaklaşık 10 epoktan sonra değişmedi; kesinlik de 10 epoktan sonra %80 civarında sabit kaldı. CNN sonuç tabloları (ekrandan, 00:50:00):

| Ölçüt | 35 epok | 14 epok |
|---|---|---|
| Kayıp | 0,004 | 0,014 |
| TP | 83 | 87 |
| FP | 6 | 66 |
| TN | 56.849 | 56.789 |
| FN | 24 | 20 |
| Doğruluk | 0,999 | 0,998 |
| Kesinlik | 0,932 | 0,568 |
| Duyarlılık | 0,775 | 0,813 |
| AUC | 0,929 | 0,942 |
| PRC | 0,816 | 0,741 |
| Toplam dolandırıcılık | 107 | 107 |

Tablodaki kesinlik ve duyarlılık değerleri TP, FP ve FN sayılarıyla tutarlıdır (python ile denetlendi). Makale F1 skorunu vermemişti.

| Model | Katman | Epok | Eğitim doğruluğu | Doğrulama doğruluğu |
|---|---|---|---|---|
| CNN, dengesiz veri | 11 | 20 | 0,932 | 0,913 |
| CNN, dengesiz veri | 13 | 50 | 0,912 | 0,913 |
| CNN, dengesiz veri | 14 | 100 | 0,963 | 0,943 |
| CNN, dengesiz veri | 17 | 100 | 0,955 | 0,947 |
| CNN, dengesiz veri | 20 | 100 | 0,949 | 0,935 |
| CNN, dengeli veri | 14 | 100 | 0,946 | 0,958 |
| Temel model | 5 | 20 | 0,907 | 0,883 |

Katman sayısı arttıkça başarı bir noktaya kadar arttı. Alt örneklemeyle dengelenmiş veride doğruluk çok artmadı. Makale ANN ve RNN'i denememiş, bunları gelecek çalışma olarak önermişti.

Sunucunun çıkarımları: her yöntem her problem için uygun değildir; veri ön işleme hem modelin çalışması hem başarım için önemlidir; aynı yöntemle farklı sonuç alınıyorsa makalede yazılmayan bir ön işleme yapılmış olabilir. Dengesizliği gidermek için rastgele üst örnekleme, alt örnekleme ya da SMOTE denenebilir.

Hoca, sunucunun kendi CNN modelini de denemesinin iyi olacağını söyledi ve çalışma geliştirilirse bir konferansa gönderilebilecek güzel bir örnek olacağını ekledi.

## 5. Kablosuz Sensör Ağlarında Hizmet Reddi Saldırısı Tespiti

### 5.1 Arka Plan

Kablosuz sensör ağları kameralar, sıcaklık sensörleri ve akıllı şehir için gereken bileşenleri kapsar; sağlık, endüstriyel otomasyon ve askeri gözetim gibi kritik alanlarda kullanılır. Bu ağlar yayın yaparak haberleştikleri, sınırlı kaynaklara sahip oldukları ve güvenli olmayan ortamlara dağıtıldıkları için hizmet reddi (DoS) saldırılarına karşı savunmasızdır. Saldırgan kendini ağa bir düğüm olarak tanıtıp ağa girebilir. Makale (2023) hangi OSI katmanında hangi saldırının yapılabileceğini de tablolaştırmıştı; örneğin veri bağı katmanında karşı tarafa çok sayıda sorgu gönderip sunucuyu çökerten saldırılar.

### 5.2 Veri ve Ön İşleme

Veri seti yaklaşık 200 bin örnek ve 18 öznitelikten oluşuyordu. Makale öznitelikleri Gini ölçütüyle ağırlıklandırıp iki özniteliği elemişti. Sunucu bunun yerine korelasyon matrisine baktı ve birbirine çok benzeyen iki kanal özniteliğinden birini çıkardı (ekrandan, 01:00:00). Saldırı türü sınıfı one-hot kodlamayla Flooding, Grayhole, Normal ve TDMA sütunlarına ayrıldı ve sınıflar beş sayısal değerle temsil edildi. Ardından standart ölçekleme yapıldı.

### 5.3 Modeller

- **Lojistik regresyon:** Doğrusal regresyonun uzantısıdır; tahmin değerlerini sigmoid fonksiyonuyla 0 ile 1 arasına sıkıştırarak olasılık tabanlı sınıflandırma yapar. Makalede yoktu, sunucu ekledi.
- **Karar ağacı:** Veriyi ardışık koşullarla, bilgi kazancı ya da Gini indeksine göre böler.
- **Random Forest:** Bootstrap ile farklı veri alt kümelerinde eğitilen birçok karar ağacının çoğunluk oylamasıyla sınıflandırma yapan bir topluluk yöntemidir. TDMA sınıfı dışında bütün sınıfları tam doğrulukla tahmin etti.
- **KNN:** Test örneğini en yakın $k$ komşusunun sınıfına göre sınıflar; sunucu $k = 7$ kullandı.
- **XGBoost:** Karar ağacı temelli bir boosting yöntemidir; gradyan artırma algoritmasını hızlı ve doğru çalışacak biçimde optimize eder.

ROC eğrisinin altındaki alan (AUC) büyükse modelin iyi çalıştığı söylenir. Sonuç tablosu (ekrandan, 01:05:00):

| Model | Eğitim süresi | Test süresi | Doğruluk | Kesinlik | Duyarlılık | F1 | ROC-AUC | Log loss |
|---|---|---|---|---|---|---|---|---|
| Lojistik regresyon | 22,0152 | 0,0060 | 0,9517 | 0,9634 | 0,9517 | 0,9559 | 0,9883 | 0,2190 |
| Karar ağacı | 1,5666 | 0,0100 | 0,9944 | 0,9944 | 0,9944 | 0,9944 | 0,9849 | 0,2030 |
| Random Forest | 28,9598 | 0,8872 | 0,9971 | 0,9971 | 0,9971 | 0,9971 | 0,9965 | 0,0301 |
| KNN | 1,2621 | 25,8755 | 0,9939 | 0,9939 | 0,9939 | 0,9939 | 0,9927 | 0,0732 |
| XGBoost | 6,2696 | 0,5695 | 0,9971 | 0,9971 | 0,9971 | 0,9971 | 0,9982 | 0,0118 |

RF ve XGBoost aynı doğruluğu (0,9971) verdi; sunucu XGBoost'u en başarılı model olarak seçti. KNN'in test süresi en uzundur, çünkü tahmin anında bütün eğitim örneklerine uzaklık hesaplar.

> **Ders sonrası not:** Sunucu lojistik regresyonun eğitim süresinin en uzun olduğunu söyledi (01:03:54). Tabloda en uzun eğitim süresi Random Forest'a (28,96), ikinci en uzun lojistik regresyona (22,02) aittir; lojistik regresyonun en kısa olan değeri test süresidir. XGBoost'un RF'ye göre üstünlüğü doğrulukta değil, tabloda ROC-AUC (0,9982) ve log loss (0,0118) değerlerindedir.

### 5.4 Hocanın Soruları

**Soru (hoca):** Bu veri de dengesiz bir veri değil mi? Normal sınıfta çok fazla, diğer sınıflarda daha az örnek var.
**Cevap:** Evet. Hoca bu durumda değerlendirmenin doğruluk üzerinden değil F1 skoru üzerinden yapılması gerektiğini söyledi; tablodaki F1 değerleri de 0,99 civarındaydı ve bunlar test sonuçlarıydı.

**Soru (hoca):** Dört sınıf var dediniz, ama normal ile birlikte beş sınıf var galiba?
**Cevap:** Sunucu önce normal sınıfı çok kalabalık olduğu için kullanmadığını söyledi; hoca buna karşı çıktı.

> **Hocanın vurgusu:** Normal sınıfı eğitime ve teste koymamak olmaz. Bu tür çalışmalarda verinin dağılımını mutlaka yazmanız gerekir: normal sınıfta verinin yüzde kaçı var, diğer sınıflarda yüzde kaçı var, kaç örnek var. Bunları başta vermelisiniz ki neye dikkat edeceğimizi bilelim.

Sunucu sonra normal sınıfı aslında kullandığını, onu sayısal olarak 3 ile kodladığını açıkladı. Makalenin yöntem bölümüne bakıldığında makalenin de normal dahil beş sınıfla sınıflandırma yaptığı, F1 vermeyip yalnız doğruluk ve sınıf bazında başka ölçütler verdiği görüldü. Hoca yine dikkat edilmesi gereken değerlerin kesinlik, duyarlılık ve F1 olduğunu hatırlattı.

## 6. Otel Özniteliklerinin Müşteri Memnuniyetine Asimetrik Etkisi

### 6.1 Problem ve Veri

Sunulan makale (2024), öznitelik performansı ile müşteri memnuniyeti arasındaki ilişkiyi inceliyordu. Yazarlar veriyi kendileri bir tarayıcı (crawler) ile TripAdvisor'dan topladı: New York'taki otellerden en az 100 yorumu olan 423 otel, yaklaşık 300 bin değerlendirme. Veride 6 öznitelik vardı ve her öznitelik 1 ile 5 arasında puanlanmıştı. Bu bir sınıflandırma problemi olmadığı için doğruluk ya da F1 değil, özniteliklerin memnuniyete etkisi incelendi.

### 6.2 Simetrik ve Asimetrik Analiz

Önceki çalışmalar bu ilişkiyi genelde simetrik ele almıştı. **Simetrik analiz**, bir öznitelikteki değişimin sonuca aynı oranda yansıdığını varsayar. **Asimetrik analizde** ise öznitelikteki değişim sonuca farklı oranlarda ve farklı biçimlerde katkı yapabilir. Sunucunun örneği: bir şirket reklama $x$ kadar bütçe ayırınca tanınırlığı $y$ birim artıyorsa, bütçeyi iki katına çıkarınca tanınırlık iki katı artmayabilir. Benzer biçimde memnuniyet artınca iade oranının düşmesi beklenir, ama bu her zaman böyle gelişmeyebilir.

Makalenin ikinci farkı analizi **dinamik** yapmasıydı: asimetri yıllar içinde değişir, bu yüzden zaman dönemlerine göre ayrı ayrı incelenir.

### 6.3 Kano Modeli

Asimetrik etki daha önce Kano modelinde nitel olarak ele alınmıştı (ekrandan, 01:30:00):

- **Temel öznitelikler (basic):** Olumsuz etki olumlu etkiden büyüktür. İstek karşılanırsa müşteri $x$ birim mutlu olur, karşılanmazsa $5x$ birim mutsuz olur.
- **Performans öznitelikleri:** Olumlu ve olumsuz etki eşittir. Karşılanırsa $x$ birim mutluluk, karşılanmazsa $x$ birim mutsuzluk.
- **Heyecan öznitelikleri (excitement):** Olumlu etki olumsuz etkiden büyüktür. Karşılanırsa $5x$ birim mutluluk, karşılanmazsa $x$ birim mutsuzluk ya da hiç tepki olmayabilir (sürpriz gibi düşünülebilir).

Makalenin katkısı bu asimetriyi nicel olarak ölçmesidir.

### 6.4 Yöntem: XGBoost, SHAP ve AIPA

Beş yaygın makine öğrenmesi algoritması için bir parametre havuzu oluşturuldu ve en iyi model aranarak XGBoost seçildi. Boosting modellerinin yorumlanabilirliği zayıf olduğu için XGBoost'un üzerine SHAP (Shapley) analizi uygulandı. SHAP değerleriyle her özniteliğin etkisi nicel olarak elde edildi, bu değerlerden formüllerle bir asimetri değeri hesaplandı ve sonuç makalenin önerdiği AIPA (asimetrik etki-performans analizi) grafiğinde gösterildi. Zaman ekseni eklenince grafik dinamik hâle geldi (DAIPA).

AIPA grafiğinin yatay ekseni öznitelik performansıdır (AP): özniteliğin 1-5 arası puanlarının ortalaması, bütün özniteliklerin ortalamasına göre düşük mü yüksek mi? Dikey ekseni asimetri değeridir (IA). Makale asimetri eşiğini $\pm 0{,}2$ olarak önerdi; bunun üstü heyecan, altı temel öznitelik, arası performans özniteliğidir. Böylece dört öncelik bölgesi oluşur:

- **Ana avantaj bölgesi:** Heyecan özniteliği ve performans yüksek. Otelin müşteriyi cezbeden yanı.
- **İyileştirme (optimizasyon) bölgesi:** Heyecan özniteliği ama performans düşük. İyileştirilip sağa kaydırılmalı.
- **Acil eylem bölgesi:** Temel bir istek karşılanamıyor. Hemen önlem alınmalı.
- **Endişe gerektirmeyen bölge:** Temel istek karşılanıyor.

Öncelik, önce düşük performanslı temel öznitelikleri, sonra performans, sonra heyecan özniteliklerini sağa doğru kaydırmaktır. Dinamik grafikte bir özniteliğin yıllar içinde bölge değiştirmesi izlenir: bir özniteliğin hep aynı bölgede kalması istikrarı, yüksek performanstan düşük performansa geçmesi korunamadığını, performans aynıyken asimetri değerinin değişmesi ise müşterinin algısının değiştiğini gösterir. Örneğin oda temizliği eskiden heyecan ya da performans özniteliğiyken artık en temel ihtiyaçlardan biri olmuştur.

### 6.5 Makalenin Sonuçları

New York otelleri için AIPA grafiğinde (ekrandan, 01:35:00) konum (location) yüksek performanslı ve en üst bölgedeydi; bütün oteller aynı şehirde olduğu için bu öznitelik çok ayırt edici değildi. Değer (value, fiyat) ve uyku kalitesi temel öznitelikti ve performansları düşüktü; yani fiyat politikası ve uyku kalitesi öncelikli iyileştirme alanlarıydı. Makalenin bulduğu öncelik sırası: value > sleep quality > service > rooms > cleanliness > location.

Dinamik analizde 2010-2019 arasında küçük değişiklikler, 2019-2023 arasında hem yatayda hem dikeyde büyük değişiklikler görüldü. Pandemi döneminde temizlik performans özniteliğinden temel özniteliğe geçti (insanların temizlik hassasiyeti arttı). Fiyat (value) ise otel fiyatlarının düşmesiyle temel öznitelikten heyecan özniteliğine kaydı.

### 6.6 Sunucunun Çalışması

Sunucu aynı veriyi toplamak yerine Kaggle'dan benzer bir veri seti buldu: Avrupa otelleri, yaklaşık 103 bin değerlendirme, 10 öznitelik, 1-5 arası puanlar. Bu veride temizlik yüksek performanslı ve müşteriyi cezbeden bir öznitelik çıktı; kablosuz internet hizmetinin performansı düşüktü; check-in ve check-out işlemleri düşük performanslı temel öznitelikti. Veride zaman bilgisi olmadığı için sunucu dinamik analizde zaman yerine konaklama amacını (iş, turizm, akademik, havacılık, kişisel) kullandı ve her amaç için ayrı grafikler çizdi (ekrandan, 01:40:00). Örneğin otel konumu bazı gruplarda yüksek performanslı bir öznitelikken turizm amaçlı gelenlerde temel bir ihtiyaç olarak çıktı.

**Soru (hoca):** Elinde bu kadar müşteri yorumu ve puanı varken bu veriden kişiselleştirilmiş bir öneri sistemine gidilebilir mi?
**Cevap:** Sunucu olabileceğini, ama kendisinin genel eğilimleri incelemeye odaklandığını söyledi. Hoca yalnız verinin bu yönde de kullanılabileceğini belirtmek istediğini ekledi.

## 7. Meme Kanseri Teşhisinde PCA ve Oylama Sınıflandırıcısı

Sunulan makale, öznitelik optimizasyonu ve çeşitli makine öğrenmesi sınıflandırıcılarıyla meme kanseri teşhisini inceliyordu. Veri açık kaynaklı Breast Cancer Wisconsin veri setiydi; iki sınıf vardı: iyi huylu (B) ve kötü huylu (M) tümör. Sunucu bunları 0 ve 1 olarak kodladı ve makaledeki gibi %75 eğitim, %25 test ayırdı.

Makale önce modelleri normalizasyon ve öznitelik azaltma olmadan değerlendirmiş, sonra öznitelik azaltma, normalizasyon ve parametre ayarıyla sonuçları güncellemişti. Sunucu önce korelasyon ısı haritası çıkardı ve öznitelikler arasında çok yüksek korelasyon gördü: yarıçap, alan ve çevre ortalamaları birbirine çok bağlıydı, diğer "ortalama" öznitelikleri de birbiriyle güçlü ilişkiliydi (ekrandan, 01:45:00). Bu yüzden PCA uygulanabileceğine karar verdi. Açıklanan varyans eşiğini %95 tuttu ve 30 öznitelikten 10 temel bileşen elde etti; makalede bu sayı 16'ydı.

Kullanılan modeller SVM, Random Forest, KNN, karar ağacı, Naive Bayes, lojistik regresyon, AdaBoost, Gradient Boosting ve oylama sınıflandırıcısıydı (voting classifier). Oylama sınıflandırıcısı lojistik regresyon ile SVM'i birleştiriyordu: lojistik regresyonun daha iyi genelleyeceği, SVM'in daha iyi karar sınırları çizeceği düşünülmüştü. Hem makalede hem sunucunun denemesinde oylama sınıflandırıcısı en dengeli karmaşıklık matrisini ve en yüksek başarıyı verdi; ROC eğrisinde de en iyisiydi. Başarı oranları genelde %90'ın üzerindeydi. Sunucunun SVM'i makaledekinden daha iyi çıktı; sunucu bunu makalede açıklanmayan hiperparametrelere bağladı. Makale modeli bir web uygulamasına da dönüştürmüştü; sunucu bu kısmı yapmadı.

**Soru (hoca):** PCA uygulamadan verinin tamamını sınıflandırıcıya verdiğinde başarı ne oluyor, bunu denediniz mi?
**Cevap:** Denendi; normalizasyon yapılmış ama PCA uygulanmamış sonuçlar ("optimizasyon öncesi" tablosu) PCA sonrasına göre çok az daha iyiydi. Sunucu eşiği %95 yerine daha yüksek seçse bileşen sayısının artacağını ve farkın buradan geldiğini düşündü.

> **Hocanın vurgusu:** Şöyle de düşünebiliriz: 30 özniteliği 10'a düşürüyorsun, yani verinin büyük kısmını atıyorsun, buna rağmen hemen hemen aynı başarıyı yakalayabiliyorsun. Öyle bakınca PCA sonrasında belli noktalarda yaklaşık 0,4 puanlık kazanç da var, kayıp olan yerlerde de kayıp çok büyük değil.

## 8. E-Ticarette Alışveriş Davranışı Tahmini

Sunulan makale (2023), çevrim içi oturum kayıtlarından ziyaretçinin alışveriş yapıp yapmayacağını farklı sınıflandırıcılarla tahmin ediyordu. Sunucu aslında e-ticarette birliktelik analizi (Apriori) yapmak istemiş, uygun veri bulamayınca yine müşteri davranışıyla ilgili, çok sayıda sınıflandırıcı kullanan ve dengesiz verisi olan bu makaleyi seçmişti.

### 8.1 Veri ve Öznitelik Seçimi

Veri setinde 12.330 örnek, 17 öznitelik ve "revenue" adlı ikili bir çıktı vardı. Özniteliklerin 7'si kategorik, 10'u sürekliydi. Kategorik değişkenlerdeki metin değerleri one-hot kodlamayla sayısallaştırıldı; öznitelik sayısı 27'ye çıktı (10 sürekli, 17 ikili). Pozitif sınıf (alışveriş yapan) yaklaşık %15, negatif sınıf yaklaşık %85'ti.

Makale öznitelik seçiminde ki-kare testini kullanmıştı. Sunucu ki-karenin daha çok kategorik değişkenlerde işe yaradığını okuduğu için hem sürekli hem kategorik değişkenlerle kullanılabilen karşılıklı bilgiyi (mutual information) seçti. Makale 20 öznitelik seçmişti, sunucu 18 öznitelik seçti; bir kısmı makaleyle ortaktı. Veri makaledeki gibi %70 eğitim, %30 test olarak ayrıldı.

### 8.2 Hibrit Örnekleme

Makale üst örnekleme (SMOTE) ve alt örnekleme (rastgele alt örnekleme) yapıp ikisinin sonuçlarını ayrı ayrı karşılaştırmıştı. Sunucu farklı olarak hibrit bir örnekleme yaptı. Önce eğitim setinde aykırı değer analizi yaptı ve özellikle çeyrekler açıklığı (IQR) yöntemiyle çok sayıda aykırı değer buldu. Bu yüzden aykırı değerleri de dikkate alan bir yöntem seçti: SMOTE ile azınlık sınıfı çoğaltıldı, çoğunluk sınıfındaki gereksiz, hatalı ya da aykırı örnekler kaldırıldı. Örnekleme yalnız eğitim setine uygulandı; test setine dokunulmadı.

<!-- BELİRSİZ: Hibrit yöntemin adı altyazıda "Smooth and sampling" diye geçiyor; SMOTE ile bir temizleme yönteminin birleşimi olduğu anlaşılıyor, tam adı ekranda görülmedi. -->

> **Ek bilgi (derste anlatılmadı):** SMOTE ile çoğunluk sınıfını temizleyen bir yöntemi birleştiren yaygın hibrit örnekleme yöntemleri SMOTE-ENN (düzenlenmiş en yakın komşu) ve SMOTE-Tomek'tir. Bu yöntemler sentetik azınlık örnekleri ürettikten sonra sınıf sınırındaki gürültülü ya da çakışan örnekleri kaldırır.

### 8.3 Modeller ve Sonuçlar

Makaledeki sınıflandırıcılar kullanıldı: karar ağacı, Random Forest, SVM, çok katmanlı algılayıcı (MLP) ve XGBoost. Sunucunun hiperparametrelerinden bazıları (ekrandan, 01:55:00): karar ağacında bölme ölçütü Gini, ön budama parametresi max_depth 12; Random Forest'ta max_depth 15, ağaç sayısı 100.

Sunucunun denemesinde XGBoost ve Random Forest doğrulukta ve F1'de en iyi, MLP en kötü sonucu verdi. Doğru pozitif oranı (TPR) ile doğru negatif oranına (TNR) bakınca en dengeli sonuçlar Random Forest ve MLP'de görüldü. Veri dengelenmeye çalışılmasına rağmen pozitif sınıf hâlâ iyi sınıflandırılamıyordu. Makalede hem üst hem alt örneklemede en iyi model XGBoost'tu ve puanlar sunucununkinden yüksekti; ama makalenin doğru pozitif oranları çok düşüktü, yani negatifleri doğru, pozitifleri yanlış sınıflıyordu. Sunucu, bu problemde asıl istenen şeyin pozitif sınıfı (alışveriş yapanları) doğru bulmak olduğunu, kendisinin pozitif oranı artırmaya çalıştığı için F1 gibi ölçütlerin düştüğünü söyledi.

## 9. El Yazısı Hareketlerinden Alzheimer Sınıflandırması

Sunulan makale (2022), Alzheimer hastalığını el yazısı hareketlerinden makine öğrenmesiyle sınıflandırıyordu. Hastalık hafıza kaybı ve öğrenme güçlüğüyle kendini gösterir ve erken teşhisi önemlidir. El yazısı hareketleri motor becerileri ve bilişsel işlevleri yansıttığı için çıkarım yapmaya uygundur. Makine öğrenmesi, insan gözünün fark edemeyeceği hız, basınç ve uzamsal hareket gibi örüntüleri modele vererek anlamlı sonuç çıkarmayı hedefler (ekrandan, 02:00:00).

### 9.1 Veri

Veri setinde 174 kişi vardı: 89 hasta, 85 sağlıklı. Gruplar oluşturulurken eğitim düzeyi ve yaş gibi özellikler dengelenmişti; böylece veride bir ön yargı oluşmaması amaçlanmıştı. Her katılımcı 25 görev yaptı. Görevler dört kategoriye ayrılıyordu:

- **Grafik:** Temel şekillerin çizilmesi.
- **Kopyalama:** Harf, kelime ve sayıların kopyalanması.
- **Hafıza:** Daha önce gösterilen kelime ya da şekillerin çizilmesi.
- **Dikte:** Yalnız sözlü söylenen bilgilerin yazılması.

Her görev için 18 öznitelik vardı (kâğıt üzerindeki hareket, havadaki hareket, kalemin kâğıda uyguladığı basınç gibi); toplam $25 \times 18 = 450$ sütun.

### 9.2 Makaledeki Yöntemler

Makalede yaklaşık 8 makine öğrenmesi yöntemi ve üç yaklaşım vardı:

- **Göreve özgü çoklu sınıflandırıcı:** 25 görevin her biri için ayrı model eğitilir; 25 modelin "hasta/sağlıklı" kararları çoğunluk oylamasıyla birleştirilir. En iyi sonucu karar ağacı verdi.
- **En başarılı görevleri seçme:** Görevler başarılarına göre seçilir (veri setine Friedman testi uygulandığı belirtildi). Örneğin SVM yalnız 5 görevle yaklaşık %94 doğruluğa ulaştı. Bu, önemli görevler seçildiğinde az veriyle de anlamlı sonuç alınabileceğini gösterir.
- **Öznitelik birleştirme (feature merging):** Başarılı görevlerin öznitelikleri birleştirilip tek bir sınıflandırıcıya verilir. En iyi sonucu Random Forest verdi.

Veri %80 eğitim, %20 test olarak ayrılmış ve hiperparametreler çapraz doğrulamalı ızgara aramasıyla (GridSearchCV) ayarlanmıştı.

### 9.3 Sunucunun Yöntemleri

Sunucu iki yaklaşım denedi. Birincisinde her göreve ayrı ayrı %95 açıklanan varyansla PCA uyguladı; her görevin 18 özniteliği 7 ile 10 arasında bileşene indi (ör. bir görev 8, bir başkası 10 bileşen). Her görevin bileşenleriyle doğruluğa bakıp en başarılı 5 görevi seçti; toplam 44 bileşen elde etti. Bu 44 bileşenle en iyi sonucu Random Forest verdi: %94 doğruluk, %90 duyarlılık, %100 özgüllük. İkinci yaklaşımda PCA uygulamadan 450 sütunun tamamına 8 algoritmayı uyguladı; en iyi sonuç %91 doğrulukla karar ağacından geldi. Doğrulukta makaleye yakın sonuç aldı; makale duyarlılıkta SVM ile %100'e ulaşmıştı.

**Soru (hoca):** Toplam öznitelik sayısı 450 mi, bu öznitelikler görevlere göre mi gruplanmış?
**Cevap:** Evet, 25 görevin her birinde 18 öznitelik var. Sunucu her göreve önce PCA uyguladı, sonra en başarılı 5 görevin bileşenleriyle (toplam 44) yeniden eğitim yaptı.

**Soru (hoca):** Veri setini oluşturmak için tablet mi kullanılmış?
**Cevap:** Evet, tablet üzerine konmuş A4 kâğıdına çizdirilmiş. Hoca altta duran tabletin basıncı da algılayabildiğini belirtti.

## 10. Topluluk Yöntemleriyle Kredi Kartı Dolandırıcılık Tespiti

### 10.1 Boosting Algoritmaları

Sunulan makale (2023), kredi kartı dolandırıcılığını topluluk (ensemble) yöntemleriyle tespit ediyordu. Ticaret işlemleri arttıkça dolandırıcılık da artmıştır. Tespit karmaşıktır, çünkü kart kullanıcılarının davranış örüntüleri çok farklı olabilir.

Boosting algoritmaları, zayıf sınıflandırıcıları birleştirerek güçlü bir sınıflandırıcı oluşturur. Sunucunun tanımına göre zayıf sınıflandırıcı hata oranı %50'den az olan, güçlü sınıflandırıcı hata oranı %0'a yakın olan sınıflandırıcıdır. Makalede üç boosting algoritması anlatıldı:

- **AdaBoost:** Zayıf öğrenicileri ardışık olarak iyileştirir. İlk model eğitim verisinde eğitilir; yanlış tahmin edilen örneklere daha yüksek ağırlık verilerek yeni model kurulur. Her yeni model öncekinin hata yaptığı örneklere odaklanır.
- **Gradient Boosting:** Kaybı en aza indiren bir optimizasyon süreci uygular.
- **LightGBM:** Gradient Boosting'in gelişmiş bir sürümüdür; yüksek doğruluk ve hızlı işlem vaat eder, daha az bellek kullanır.

Makale, tekil öğrenici olarak LightGBM ve "LightMort" adı geçen ikinci bir gradient boosting kütüphanesini kullandı. İkincisinin dengesiz verilerde daha etkili olması, ama LightGBM'den biraz yavaş olması beklenir.

> **Ek bilgi (derste anlatılmadı):** Altyazıda "LightMort" diye geçen kütüphane büyük olasılıkla LiteMORT'tur. Sunumdaki veri boyutları (eğitimde yaklaşık 590 bin örnek ve 394 öznitelik, testte yaklaşık 506 bin örnek, yaklaşık %3,5 dolandırıcılık) büyük olasılıkla Kaggle'daki IEEE-CIS dolandırıcılık tespiti yarışmasının verisine aittir.

### 10.2 Makalenin Deneyi

Kredi kartı dolandırıcılık verilerinde genelde iki sınıf vardır ve dolandırıcılık sınıfının payı çok küçüktür. Makalenin eğitim verisinde yaklaşık 590 bin örnek ve 394 öznitelik, test verisinde yaklaşık 506 bin örnek ve 393 öznitelik vardı; örneklerin yalnız yaklaşık %3,5'i dolandırıcılıktı. Makale iki tekil modelin çıktısını iki biçimde birleştirdi: **basit ortalama** (simple average) ve **ağırlıklı ortalama** (weighted average). Böylece dört sonuç elde edildi ve ROC, doğruluk, duyarlılık, kesinlik ve F1 ile karşılaştırıldı. Ağırlıklı ortalama, yani daha başarılı modelin ağırlığı artırılarak yapılan birleştirme, tekil öğrenicilerden daha iyi sonuç verdi.

Makalenin gelecek çalışma önerileri (ekrandan, 02:15:00): daha fazla model ve algoritma birleşimi denenebilir; dinamik öğrenmeyle modeller yeni dolandırıcılık desenlerini sürekli öğrenebilir; bagging, voting ve stacking gibi topluluk yöntemleri eklenerek doğruluk artırılabilir.

### 10.3 Sunucunun Deneyi

Sunucu bu son öneriyi kendi bulduğu daha basit bir veri setinde denedi: 7 sayısal öznitelik, aynı iki sınıf. Eğitim setini iki sınıftan 80.000'er örnekle tam dengeledi; test setini dengesiz bıraktı (7.400 dolandırıcılık, 72.597 normal). Tekil modellerin üzerine stacking, voting ve bagging uyguladı; ağırlıklı ortalamada daha iyi modele 0,7, daha zayıf modele 0,3 ağırlık verdi.

Bagging bütün ölçütlerde bire çok yakın sonuç verdi ve hem diğer topluluk yöntemlerinden hem tekil öğrenicilerden açıkça iyiydi. Stacking ise tekil öğrenicilerin bile altında kaldı. Sunucu test verisi dengesiz olduğu için asıl bakılması gerekenin F1 ve kesinlik olduğunu söyledi; hoca karmaşıklık matrislerinin de verilmesinin daha anlaşılır olacağını belirtti.

**Soru (hoca):** Basit ortalama da ağırlıklı ortalamadan daha iyi çıkmış, değil mi?
**Cevap:** Evet. Hoca bunun çarpıcı olduğunu söyledi.

> **Hocanın vurgusu:** Başarının bu kadar yüksek çıkmasının nedeni eğitim verisini tam dengelemen olabilir. Test verisinin dağılımını değiştiremezsin, ama eğitim setinde iki sınıfı birebir eşit yapmak yerine çoğunluk sınıfını azınlığın iki katı, üç katı kadar seçebilirdin. Böylece problemi biraz daha zorlaştırmış olurdun.

## 11. Hepatit C Hastalarının Sınıflandırılması

Sunulan makale (2022), hepatit C enfeksiyonu şüphesi olan hastaları biyokimyasal ve demografik verilere göre sınıflandırıyordu. Hastalık dünyada yaklaşık 58 milyon kişiyi etkiler, genellikle belirtisiz başlar, tedavi edilmezse siroz ve karaciğer kanseri gibi ölümcül sonuçlara yol açabilir. Dünya Sağlık Örgütü hastalığın ortadan kaldırılması için 2030 yılını hedeflemiştir.

### 11.1 Veri ve Ön İşleme

Veri, Kaliforniya Üniversitesi Irvine (UCI) makine öğrenmesi deposundan alındı: kan bağışçıları ve enfekte hastalar, yaklaşık 615 kayıt, 12 değişken. Sınıflar (bağışçı, hepatit, fibrozis, siroz) dengesizdi. Enzimler arasında korelasyon vardı; makale de bunu incelemişti.

Makalenin akışı: veri görselleştirme, gerekirse silme, standart ölçekleme, etiket kodlama (label encoding) ve one-hot kodlama, dönüştürme, ayırma, SMOTE, sınıflandırma ve ölçütlerle değerlendirme. Sunucu aynı adımları uyguladı:

- ID değişkeni kaldırıldı.
- Eksik değerler silinmedi (veri az olduğu için) ve ortalamayla dolduruldu.
- Standart ölçekleme yapıldı.
- SMOTE uygulandı; SMOTE, rastgele seçilen bir örneğe KNN ile en yakın komşuları bulup azınlık sınıfında yeni sentetik örnekler üretir (ekrandan, 02:25:00). SMOTE sonrası satır sayısı yaklaşık 615'ten yaklaşık 2200'e çıktı.
- Veri %80 eğitim, %20 test olarak ayrıldı.

### 11.2 Modeller ve Sonuçlar

Kullanılan algoritmalar lojistik regresyon, Random Forest, karar ağacı, SVM, KNN ve Naive Bayes'ti. Sunucu makaleden farklı olarak öznitelik mühendisliği yaptı: yaş aralıklarını etiketlere bölen bir sütun ve enzimlerle ilgili yeni sütunlar türetti. Izgara aramasıyla hiperparametre optimizasyonu yaptı. Random Forest'ta %99,44 doğruluk ve F1 elde etti; en düşük sonuç makalede de sunucuda da Naive Bayes oldu. SMOTE öncesi sonuçlar yaklaşık %80 düzeyindeydi, çünkü 615 kayıt sınıflara dengeli dağılmıyordu.

Sunucunun çıkarımları: veri küçüktür ve tek bir merkezden (Amerika) alınmıştır; hastalığın başka kıtalarda daha yaygın olduğu düşünülürse daha çok bölgeden veri toplanabilir. Derin öğrenme algoritmaları ve farklı ön işleme adımları da denenebilir.

Hoca sunumun çok hızlı anlatıldığını, slayttaki iki tablonun neyi gösterdiğinin vurgulanmadığını söyledi.

> **Hocanın vurgusu:** Birinci tablo makaleninse, ikinci tablo seninse bunu tablonun kenarına yazmalısın; biz baktığımızda neyin neyi gösterdiğini anlamalıyız.

**Soru (hoca):** Senin sonuçlarının makaleden daha iyi çıkmasını nasıl açıklıyorsun?
**Cevap:** Hiperparametre optimizasyonunun GridSearchCV ile daha iyi yapılması ve öznitelik mühendisliğiyle eklenen etkili değişkenler. Veride yaşlar 19 ile 77 arasındaydı ve hastalık daha çok ileri yaşlarda görülüyordu; sunucu yaşı aralıklara bölen etiketler ekledi. Makale bu kısımları anlatmıyordu.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi. Aşağıdaki sorular hocanın ve öğrencilerin sunumlardan sonra sözlü olarak sorduğu sorulardır.

**Soru 1** (derste sözlü, 00:11:38): Bir portföy çalışmasında en yüksek toplam getiriyi veren model aynı zamanda en yüksek devir oranına sahip. Yüksek devir oranı bir dezavantaj mıdır?

> **Çözüm:** İşlem maliyeti hesaba katılmadığı sürece yüksek devir oranının zararı görünmez. İşlem maliyeti her al-sat adımında getiriden düşülünce sık al-sat yapan, devir oranı yüksek modellerin getirisi daha çok düşer. Makalede bu etki işlem maliyetli simülasyonda görüldü; RF+MVF yine en iyi kaldı ama getirisi düştü.

**Soru 2** (derste sözlü, 00:31:00): Eğitim ve test verisi nasıl ayrıldı?

> **Çözüm:** Makaledeki gibi %70 eğitim, %30 test olarak rastgele ayrıldı.

**Soru 3** (derste sözlü, 00:35:19): Veri setinde sınıfların dağılımı nedir? Doğruluk bu veride anlamlı mıdır?

> **Çözüm:** Eğitim setinde 146 yaşayan, 63 ölen hasta vardı; oran kabaca üçte iki, üçte birdir. Veri dengesiz olduğu için doğruluk anlamlı değildir; karşılaştırma bütün çalışma boyunca F1 skoru üzerinden yapılmalıdır.

**Soru 4** (derste sözlü, 00:43:58): Çok dengesiz bir dolandırıcılık verisinde eğitim ve test verisini dengelemek için alt örnekleme denendi mi? Makalede KNN'in 81 dolandırıcılığı bulabilmesi bununla ilgili olabilir mi?

> **Çözüm:** Sunucu alt örnekleme yapmamıştı. Makale klasik modeller için alt örneklemeden söz etmemiş, yalnız CNN için dengeli veriyle deneme yapmıştı. Sunucunun KNN'i 98 dolandırıcılıktan yalnız 4'ünü buldu (duyarlılık yaklaşık 0,04), makaledeki KNN 101'den 81'ini buldu (duyarlılık yaklaşık 0,80). Çoğunluk sınıfını azaltan alt örnekleme bu farkı kapatmak için denenebilecek ilk yöntemlerdendir.

**Soru 5** (derste sözlü, 01:08:20): Saldırı tespit verisinde dört saldırı sınıfının yanında normal sınıf da var. Normal sınıf çok kalabalık diye eğitimden ve testten çıkarılabilir mi?

> **Çözüm:** Hayır. Normal sınıf çıkarılırsa problem değişir. Sınıf dağılımı (her sınıfta kaç örnek, yüzde kaç) başta verilmeli, değerlendirme doğruluk yerine kesinlik, duyarlılık ve F1 ile yapılmalıdır. Sunucu sonradan normal sınıfı kullandığını, sayısal olarak 3 ile kodladığını açıkladı; makale de beş sınıfla çalışmıştı.

**Soru 6** (derste sözlü, 01:39:40): Elinde çok sayıda müşteri yorumu ve puanı olan bir otel veri setinden kişiselleştirilmiş bir öneri sistemine gidilebilir mi?

> **Çözüm:** Sunucu olabileceğini söyledi; kendi çalışması genel eğilimleri inceliyordu. Hocanın amacı verinin bu yönde de kullanılabileceğine dikkat çekmekti.

**Soru 7** (derste sözlü, 01:47:52): PCA uygulamadan verinin tamamı sınıflandırıcıya verilince başarı ne olur?

> **Çözüm:** Normalizasyonlu ama PCA'sız sonuçlar PCA sonrasına göre çok az daha iyiydi. Ancak 30 öznitelik 10 bileşene indirildiği hâlde başarı hemen hemen korunuyordu; bu boyut indirgemenin kazancıdır. PCA sonrasında bazı modellerde yaklaşık 0,4 puan kazanç, bazılarında küçük kayıp vardı.

**Soru 8** (derste sözlü, 02:07:08): El yazısı verisini toplamak için tablet mi kullanılmış?

> **Çözüm:** Evet, tablet üzerine konmuş A4 kâğıdına çizdirilmiş. Altta duran tablet kalemin basıncını da algılayabildiği için basınç öznitelikleri elde edilmiştir.

**Soru 9** (derste sözlü, 02:18:11): Eğitim verisi iki sınıfta tam dengelenince topluluk modellerinin başarısı çok yükseldi. Eğitim verisi nasıl seçilmeliydi?

> **Çözüm:** Test setinin dağılımı değiştirilmez. Eğitim setinde iki sınıfı birebir eşitlemek yerine çoğunluk sınıfı azınlığın iki-üç katı kadar seçilebilirdi. Böylece alt örnekleme yapılır ama problem gerçek dağılıma daha yakın kalır ve daha zorlayıcı olur.

**Soru 10** (derste sözlü, 02:29:22): Kendi sonuçların makaledekinden daha iyi çıktı. Bunu nasıl açıklıyorsun?

> **Çözüm:** Sunucu iki neden gösterdi: GridSearchCV ile yapılan hiperparametre optimizasyonu ve öznitelik mühendisliğiyle eklenen yeni değişkenler (yaş aralığı etiketleri, enzimlerle ilgili sütunlar). Makale bu adımları anlatmıyordu.

## Dersin Toparlaması

Bu derste on öğrenci, veri madenciliği yöntemlerini farklı alanlara uygulayan makaleleri sundu: finansta portföy optimizasyonu, sağlıkta kalp yetmezliği, meme kanseri, Alzheimer ve hepatit C sınıflandırması, güvenlikte kredi kartı dolandırıcılığı ve kablosuz sensör ağlarında saldırı tespiti, pazarlamada otel memnuniyeti ve e-ticaret davranışı. Sunumlar dönem boyunca işlenen konuları bir araya getirdi: normalizasyon ve eksik değer doldurma gibi ön işleme adımları, korelasyon analizi ve PCA ile boyut indirgeme, Gini, ki-kare ve karşılıklı bilgi ile öznitelik seçimi, karar ağacı, KNN, Naive Bayes, SVM ve lojistik regresyon gibi sınıflandırıcılar, bagging ve boosting gibi topluluk yöntemleri, ızgara araması ve Bayes optimizasyonuyla hiperparametre ayarı, SHAP ile model yorumlama.

Hocanın sorularında öne çıkan ortak ders dengesiz veriydi. Sınıf dağılımı sunumun başında verilmeli, değerlendirme doğruluk yerine F1, kesinlik ve duyarlılıkla yapılmalı, hiçbir sınıf keyfi olarak çıkarılmamalı ve örnekleme (SMOTE, alt örnekleme) yalnız eğitim setine uygulanmalıdır. Makaledeki sonuçları yeniden üretirken hiperparametrelerin ve ön işleme ayrıntılarının çoğu zaman yazılmadığı da görüldü; bu yüzden aynı yöntemlerle farklı sonuçlar çıkabildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
