# Ders 12 Genişletilmiş Notu: Öğrenci Proje Sunumları I: Veri Madenciliği Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Genetik algoritma ve SVM ile saldırı tespiti için öznitelik seçimi
- 3. Eğim stabilitesi tahmininde kolektif öğrenme
- 4. Düşük frekanslı kullanıcılar için sahtekârlık tespiti
- 5. Aykırı değer tespiti yöntemlerinin karşılaştırılması ve autoencoder
- 6. Asenkronluk tabanlı PCA ve dinamik zaman bükmesi
- 7. Kişiselleştirilmiş öğrenme sistemlerinde kümeleme
- 8. RNN ile saldırı tespiti (NSL-KDD)
- 9. Yapısal denge teorisine dayalı e-ticaret önerisi
- 10. Sahne tanıma ve transfer öğrenme
- 11. Baz istasyonu verisiyle trafik bölgesi ayrımı
- Örnek Sorular

## 1. Oturumun Yapısı

Bu ders, dönem sonundaki proje sunumu haftalarının ilkidir. Her öğrenci veri madenciliğiyle ilgili bir makaleyi yaklaşık 15 dakikada tanıttı. Çoğu öğrenci makaledeki yöntemi kendi kurduğu küçük bir uygulamayla da denedi. Her sunumdan sonra hoca ve diğer öğrenciler soru sordu. Oturumda on sunum yapıldı.

Sunumların ortak teması, derste görülen yöntemlerin gerçek problemlerde nasıl kullanıldığıdır: öznitelik seçimi, kolektif (topluluk) öğrenme, dengesiz sınıflarda değerlendirme, aykırı değer tespiti, boyut indirgeme, kümeleme, öneri sistemleri ve derin öğrenme. Hocanın soruları da büyük ölçüde değerlendirme düzeni üzerineydi: hangi sınıfın pozitif sayıldığı, hangi ölçünün raporlandığı, eğitim-doğrulama-test ayrımının nasıl yapıldığı ve sonuçların makaleyle karşılaştırılabilir olup olmadığı.

## 2. Genetik Algoritma ve SVM ile Saldırı Tespiti için Öznitelik Seçimi

### 2.1 Saldırı tespit sistemleri

Saldırı tespit sistemleri (intrusion detection system, IDS) ağa gelen paketlerin başlıklarına bakar ve başlık alanlarından paketin kötü amaçlı olup olmadığına karar verir. Paket içeriğine bakmazlar. Yaygın sistemler imza tabanlıdır (signature-based): daha önce görülmüş saldırıların başlık özelliklerine benzerlik aranır. Bu yüzden yeni saldırılara karşı açıktırlar. Son yıllarda makine öğrenmesi ve derin öğrenme bu alanda daha çok kullanılmaya başlandı.

Çalışmada KDD Cup 1999 veri kümesi kullanıldı. Bu veride 41 öznitelik ve 23 sınıf vardır. Örneklerin büyük kısmı normal, neptune ve smurf sınıflarında toplanmıştır; az örnekli sınıflar bu yüzden zor yakalanır.

### 2.2 SVM

SVM sınıflar arasına en uygun ayırıcıyı çizer: iki boyutta bir doğru, üç boyutta bir düzlem, daha yüksek boyutta bir hiperdüzlem. Ayırıcı, sınıflara olabildiğince uzak kalacak biçimde seçilir. Birden fazla sınıf varsa birden fazla ayırıcı kullanılır.

### 2.3 Genetik algoritma

Genetik algoritma (ekrandan, 00:15:00) evrimsel, sezgisel bir arama algoritmasıdır ve doğal seçilim fikrine dayanır. Adımları ilk nüfus, fitness fonksiyonu, seçim, çaprazlama ve mutasyondur.

- İlk nüfus: her birey 41 genlik bir kromozomdur, her gen bir özniteliği temsil eder. Genler rastgele 0 ya da 1 verilir. Popülasyonda 50 birey vardır.
- Fitness: bireyde 1 olan öznitelikler alınır, 0 olanlar atılır. Kalan özniteliklerle SVM eğitilir; verinin %70'i eğitim, %30'u test için kullanılır. Test başarısı bireyin fitness değeridir.
- Seçim: bireyler başarıya göre sıralanır. Başarılı bireylerin ebeveyn seçilme olasılığı yüksek, başarısızlarınki düşüktür.
- Çaprazlama: iki ebeveynin genleri yer değiştirilerek iki yeni birey üretilir. İşlem 25 kez yapılır ve 50 bireylik yeni nesil oluşur.
- Mutasyon: bir süre sonra başarılı bireyler sürekli seçildiği için bütün bireyler aynılaşmaya başlar. Küçük bir olasılıkla bir bitin değiştirilmesi çeşitliliği korur ve yeni bireylerin denenmesini sağlar.

Algoritma 200 jenerasyon çalışır. Son jenerasyondaki en başarılı birey, seçilen öznitelik kümesini verir.

### 2.4 Sonuçlar ve fitness fonksiyonunun değiştirilmesi

KDD 1999 verisi doğrudan SVM'e verildiğinde accuracy, recall, precision ve F-skor yaklaşık %99 çıkar. Sorun verinin büyüklüğüdür: verinin %10'luk alt kümesiyle bile eğitim çok uzun sürer. Bu yüzden öznitelik sayısını azaltırken başarıdan fazla ödün vermemek hedeflenir. Makalede 41 öznitelik 10'a indirilmiş ve yaklaşık %97 başarı, %97,2 F-skor elde edilmiş.

Sunan öğrenci makalenin kodu olmadığı için algoritmayı kendisi yazdı. Fitness yalnız başarı (F-skor) olduğunda GA, başarıyı artırmak için giderek daha çok öznitelik seçti: önce 20, sonra 30, sonra 40 civarı. Bunun üzerine fitness şöyle değiştirildi (ekrandan, 00:20:00):

$$\text{fitness} = \frac{\text{F-skor}}{\text{seçilen öznitelik sayısı}}$$

Bu fitness ile 7 öznitelik seçildi: num_failed_logins, num_file_creations, num_access_files, num_outbound_cmds, dst_host_same_src_port_rate, dst_host_srv_diff_host_rate ve dst_host_serror_rate. Başarı %93,01'e indi (ekrandan, 00:20:00). Sunan öğrenciye göre büyük bir veride 10 yerine 7 öznitelikle çalışmak eğitimi belirgin biçimde hızlandırdığı için bu kayıp kabul edilebilir.

Eğitim süresi nedeniyle %10'luk alt küme de beşe bölündü; yani toplam verinin yaklaşık %2'siyle çalışıldı ve her iterasyonda veri yeniden karıştırıldı.

### 2.5 Soru-cevap

**Soru:** Genetik algoritmayla öznitelik seçimi mi yapılıyor? **Cevap:** Evet. 41 öznitelikten hangilerinin birlikte kullanılacağı seçiliyor.

**Soru:** Seçilecek öznitelik sayısına bir sınır var mı? **Cevap:** Yok. Seçilen sayı 1'e de düşebilir, 41'e de çıkabilir.

**Soru:** Maskedeki 1 sayısı sabit tutulup (örneğin 10) yalnız yerleri değiştirilerek 10 özniteliğe inilemez miydi? **Cevap:** Çaprazlama sayıyı korumaz. Bir bireyde 10 tane 1 sonda, ötekinde başta toplanmışsa çaprazlamadan 20 tane 1 taşıyan birey çıkabilir. Ayrıca amaç belli bir sayıya sabitlemek değil, olabildiğince az öznitelikle olabildiğince yüksek başarıdır.

**Soru:** Maske her iterasyonda yeniden uygulanıyor mu? **Cevap:** Evet. Her iterasyonda yeni jenerasyon oluşuyor ve her birey için maske tekrar uygulanıyor.

**Soru:** Eğitim, doğrulama ve test ayrımı veri kümesinde hazır mıydı, makale nasıl ayırmış? **Cevap:** Makale belirtmemiş; öğrenci %70 eğitim, %30 test olarak kendisi ayırdı.

> **Hocanın vurgusu:** Bölme oranı ve hangi alt kümenin kullanıldığı yazılmazsa sonuçların karşılaştırılabilirliği çok düşer. Araştırmalarda en yüksek skoru veren ayrım seçilebildiği için bu bir aldatmaca da olabilir. Verinin farklı bir alt kümesiyle çalışmak da birebir karşılaştırma yapılmasını engeller.

## 3. Eğim Stabilitesi Tahmininde Kolektif Öğrenme

### 3.1 Problem ve önceki çalışmalar

Makale bir şevin (eğimin) stabil olup olmadığını tahmin etmeyi ele alır. Önceki çalışmalarda geleneksel fiziğe dayalı modellerin ve sayısal yaklaşımların iyi sonuç vermediği, çeşitli makine öğrenmesi algoritmaları ve heterojen kolektif öğrenmeyle denemeler yapıldığı belirtilir (ekrandan, 00:30:00). Bu çalışmada kolektif öğrenme yöntemleri denenip tekil algoritmalarla karşılaştırılmıştır.

### 3.2 Kolektif öğrenme ve çeşitlilik

Kolektif öğrenme temel öğrenicileri birleştirerek daha başarılı bir model kurar. Nihai doğruluğu belirleyen en önemli etken, tekil öğrenicilerin çeşitliliğidir. Sunumdaki örnek bunu açıkça gösterir:

- Her biri %75 başarılı üç sınıflandırıcı farklı örneklerde yanılıyorsa, çoğunluk oylamasında her örnek için iki sınıflandırıcı doğru, biri yanlış der. Sonuç %100 doğruluktur.
- Üç sınıflandırıcı aynı örneklerde yanılıyorsa birleştirmek bir şey kazandırmaz; başarı %75'te kalır.
- Her biri %95 başarılı ama aynı örneklerde yanılan sınıflandırıcılar da %95'te kalır. Yani yüksek ama benzer modeller yerine farklı hatalar yapan modelleri birleştirmek daha çok kazandırır.

Kolektif öğrenme ikiye ayrılır:

- Paralel kolektif öğrenme
  - Heterojen: farklı algoritmalar aynı veride eğitilir.
  - Homojen: aynı algoritma verinin farklı alt kümelerinde ya da farklı öznitelik alt kümelerinde eğitilir. Örneğin 100 örnekten 20'si ve 2 öznitelik seçilir, sonraki model için başka 20 örnek ve başka 2 öznitelik seçilir.
- Sıralı kolektif öğrenme: önce bir model kurulur ve kendi eğitim verisinde tahmin yapar. Sonraki model, öncekinin yanlış yaptığı örneklerin olasılığı artırılarak kurulur; üçüncü model ilk ikisinin hatalarına odaklanır. Böylece çeşitlilik artar. Dezavantajı paralelleştirilememesidir: ikinci modelin kurulması için birincinin bitmesi gerekir.

### 3.3 Veri ve ön işleme

Veride 153 vaka ve 5 öznitelik vardır: birim hacim ağırlığı, yükseklik, eğim açısı, kohezyon ve iç sürtünme açısı. Sınıf ikilidir: stabil ya da stabil değil.

- Yükseklik 3 ile 511 arasında değişirken diğer öznitelikler dar aralıktadır. Bütün özniteliklerin eşit etkilemesi ve aralığa duyarlı algoritmaların bozulmaması için standartlaştırma yapıldı.
- Öznitelikler arasındaki en yüksek korelasyon 0,57 çıktı. Çok yüksek korelasyon bazı algoritmaları kötü etkileyebilir, ama bu değer orta düzeyde olduğu için öznitelik elenmedi ve beş öznitelik de kullanıldı.

### 3.4 Değerlendirme düzeni

Veri katmanlı örnekleme (stratified sampling) ile eğitim ve teste ayrıldı; yani sınıf oranları iki kümede aynı tutuldu. Test kümesine sona kadar dokunulmadı. Eğitim kümesinde grid search ile bütün algoritmaların hiperparametreleri ayarlandı; ayar 10 katlı çapraz doğrulamayla, F1 skoruna göre yapıldı. Çapraz doğrulamada eğitim kümesinin %90'ıyla eğitilip %10'uyla bakılır; bu on kez tekrarlanıp ortalama alınır. Bu yüzden çapraz doğrulama skoru eğitim skorundan düşüktür (örneğin eğitimde %99 iken çapraz doğrulamada %88 gibi). F1'in seçilme nedeni, stabil olmayan eğimlerin bulunmasının doğruluktan daha önemli olmasıdır. Sonuçlar F1, doğruluk ve ROC eğrisiyle değerlendirildi.

### 3.5 Sonuçlar

Test kümesinde en başarılı algoritma XGBoost (extreme gradient boosting) oldu: yaklaşık %91 ve %90 başarı. Genel olarak kolektif öğrenme algoritmaları tekil algoritmalardan başarılıydı. Kolektif yöntemler ortalamada F skorunu %2,17, doğruluğu %1,67 artırdı (ekrandan, 00:35:00). Makale, eğim stabilitesi tahmini ve jeoteknik alandaki diğer uygulamalar için XGBoost tabanlı model geliştirilmesini önerir.

Sunan öğrenci veriyi makalede kaynak gösterilen makalelerden toplamaya çalıştı ve 153 vakanın 125'ine ulaşabildi. Python ile yaptığı denemede doğruluğa göre random forest, F1'e göre SGD, ROC eğrisi altındaki alana göre XGBoost en iyi çıktı; sonuçlar makaleden yaklaşık 4 puan düşüktü (en yüksek doğruluk yaklaşık %85, makalede %88). Fark, eksik veriye ve rastgeleliğe (çapraz doğrulama ve test kümesinin nasıl seçildiğine) bağlandı.

### 3.6 Soru-cevap

**Soru:** XGBoost'un yapısı nedir, nasıl çalışır? **Cevap:** Sıralı bir kolektif öğrenme yöntemidir. Temel öğrenici karar ağacıdır. İlk ağaç bazı örnekleri doğru, bazılarını yanlış sınıflandırır; sonraki turda yanlış sınıflandırılan örneklerin payı artırılır, yeniden örnek alınıp yeni ağaç kurulur. Bu tekrarlanır.

**Soru:** Grid search ile model ayarı hangi kümede yapıldı; doğrulama kümesi eğitimden mi ayrıldı? **Cevap:** Eğitim kümesinin içinden, 10 katlı çapraz doğrulamayla; her katta eğitimin %10'u doğrulama olarak ayrılır ve F1 ortalamasına göre en iyi parametre seçilir.

> **Hocanın vurgusu:** Makalede verinin ya da öznitelik ayrıntılarının eksik olduğu durumlarda yazara e-posta atılabilir.

## 4. Düşük Frekanslı Kullanıcılar için Sahtekârlık Tespiti

### 4.1 Sahtekârlık tespiti

Sahtekârlık (fraud) tespiti bankacılık ve sigortacılıkta yoğun kullanılır: sahte çekler, çalıntı kartlar, başkasının kartıyla yapılan işlemler, çevrim içi alışveriş ve oturum açma işlemleri. Sahtekârlığın yapılabileceği yol sayısı çok fazla olduğu için tespit zordur. Kullanılan teknikler veri madenciliği (veriyi sınıflama ve gruplama), sinir ağları (şüpheli kalıpları öğrenme), makine öğrenmesi ve örüntü tanımadır.

### 4.2 Makalenin yöntemi

Makale, işlem sıklığı düşük kullanıcıların davranışının mevcut modellerde doğru tanımlanamadığı sorununu ele alır. Yalnız işlemlere değil, kullanıcının bireysel davranışına ve ait olduğu grubun davranışına da bakılır:

- Kullanıcının bireysel işlem davranışı çıkarılır.
- Kümeleme algoritmasıyla mevcut grubun davranışı çıkarılır; düşük frekanslı kullanıcının eksik davranış bilgisi grup davranışıyla desteklenir.
- Güncel işlem durumu hesaplanır.
- Davranış modelleri Naive Bayes sınıflandırmasıyla birleştirilir. Makale bu birleşik modele NM modeli adını verir, açılımını vermez.

Veri bir yerel bankanın üç aylık işlemleridir; veri paylaşılmamıştır. Üç ay D1, D2, D3 olarak adlandırılır; iki ay eğitim, bir ay test olacak biçimde değiştirilerek denenmiştir. Sonuçlar yalnız grafiklerle verilmiştir: F1 karşılaştırmasında NM modeli çoğu durumda en yüksek sütundur (ekrandan, 00:50:00). Makalede özniteliklerden ve karşılaştırılan UR ve UBC yöntemlerinin ayrıntısından söz edilmez.

### 4.3 Kendi uygulama

Sunan öğrenci Kaggle'daki kredi kartı verisini kullandı (ekrandan, 00:55:00). Veride V1–V28 sütunları vektörleştirilmiş kullanıcı bilgileridir; bunların dışında amount ve time vardır. Standartlaştırmadan sonra Naive Bayes, karar ağacı ve lojistik regresyonla accuracy, recall, precision ve F-measure hesaplandı. Normal örnekler çok fazla, fraud örnekleri çok az olduğu için hedef doğruluğu değil recall'u yükseltmekti. Dengesizliği azaltmak için undersampling, oversampling ve SMOTE denendi; en iyi sonuç oversampling ve SMOTE ile karar ağacından alındı. Naive Bayes'in F1'i çok düşük çıktı, çünkü precision'ı düşüktü: çok sayıda normal işlemi fraud olarak işaretliyordu.

### 4.4 Pozitif sınıf ve true positive

Karışıklık matrisinde 0 normal, 1 fraud sınıfıydı. Sunan öğrenci true positive olarak 71 binli normal hücreyi gösterdi. Hoca düzeltti: bu tür çalışmalarda pozitif, aranan sınıftır. Burada aranan fraud olduğu için 1 pozitif, 0 negatiftir; true positive sayısı fraud sınıfının doğru bulunan örnekleridir ve bu matriste 87'dir (derste sözlü, 00:57:09).

> **Hocanın vurgusu:** Pozitif kavramı, aradığınız kümeyle ilgilidir. Fraud ya da saldırı tespitinde pozitif sınıf fraud/saldırıdır.

> **Hocanın vurgusu:** Asıl ölçü aranan sınıfın recall değeri olabilir; fraud sınıfı için recall ayrıca çıkarılmalıdır.

## 5. Aykırı Değer Tespiti Yöntemlerinin Karşılaştırılması ve Autoencoder

### 5.1 Aykırı değer ve gürültü

İncelenen 2018 tarihli derleme, çoğu denetimsiz olan aykırı değer tespiti yöntemlerini 15 açık ve 3 özel veri kümesinde karşılaştırır. Aykırı değer (outlier, anomali) gerçek bir sinyaldir, ama çok azınlıkta olan bir sınıfa aittir. Gürültü ise gerçek sinyal taşımayan veridir; ikisi sık karıştırılır. İki boyutlu bir grafikte aykırı noktalar gözle görülebilir, ama yüksek boyutta bu çok zordur.

Aykırı değerler azınlık sınıfı oluşturduğu için sınıflandırıcılar dengesiz ya da düzgün dağılmamış sınıflarda düşük başarı gösterir. Bu durum araştırmacıları ayırt edici (diskriminatif) yöntemlerden üretici (generatif) ve denetimsiz yöntemlere yöneltmiştir.

### 5.2 Yöntem grupları

Makaledeki gruplar (ekrandan, 01:05:00):

| Grup | Yöntemler |
|---|---|
| Olasılıksal | Gaussian Mixture Model (GMM), Dirichlet Process Mixture Model (DPMM), Kernel Density Estimator (KDE, RKDE) |
| Uzaklık tabanlı | Mahalanobis uzaklığı |
| Komşuluk tabanlı | Local Outlier Factor (LOF), Angle-Based Outlier Detection (ABOD), Subspace Outlier Detection (SOD) |
| Bilgi kuramı | Kullback-Leibler (KL) ıraksaması |
| Sinir ağları | Self Organizing Maps (Kohonen ağı, GWR); sunan öğrencinin eklediği autoencoder |
| Alan tabanlı | Tek sınıflı SVM (one-class SVM) |
| Yalıtım | Isolation Forest (iForest) |

- Olasılıksal yöntemler sınıf bilgisini bir ya da birkaç dağılım fonksiyonuna eşler; yeni örneğin olasılık yoğunluğu hesaplanarak o sınıfa ait olup olmadığına karar verilir. GMM'de bileşen sayısı belirlenir ve her bileşen için ortalama ve varyansla bir Gauss dağılımı uydurulur. DPMM bunun parametrik olmayan genel biçimidir: bileşen sayısını önceden belirlemek gerekmez. KDE de olasılık yoğunluk fonksiyonunu kestiren bir yöntemdir.
- Uzaklık ve komşuluk tabanlı yöntemler iki nokta arasındaki uzaklığı ya da açısal uzaklığı ölçer.
- Bilgi kuramı yöntemleri iki dağılım arasındaki farka (KL ıraksaması) bakarak anomaliye karar verir.
- Tek sınıflı SVM, normal sınıfı çevreleyen bir karar sınırı oluşturur.
- Isolation Forest, random forest'a benzer biçimde karar ağaçlarıyla aykırı örnekleri yalıtır.

### 5.3 Deney düzeni ve makalenin sonuçları

Veri kümeleri UCI ve OpenML'de bulunur. Örneğin Abalone verisinde ring özniteliğinin 8, 9 ve 10 değerleri normal (nominal) sınıf, 3 ve 21 değerleri anomali sınıfı olarak belirlenmiştir. Yöntemler farklı ortamlarda (Python, MATLAB, R) çalıştırılmış; Isolation Forest'ın contamination parametresi 0,5 verilmiştir.

Dengesiz veride doğruluk yetersiz kalır; amaç aykırı sınıfı yakalamaktır ve bu sınıf pozitif kabul edilir. Bu yüzden ROC eğrisi altındaki alan ve precision-recall eğrileri kullanılmıştır. Makalenin vardığı sonuçlar:

- En iyi yöntem Isolation Forest'tır: başarısı yüksek, ayarlanacak tek parametresi contamination olduğu için ayarı kolaydır.
- İstatistiksel modellerin başarısı birbirine yakındır; RKDE biraz daha iyidir.
- GMM'de bileşen sayısının veri kümesine göre belirlenmesi gerekir; DPMM bu parametreyi istemediği ve başarısı daha iyi olduğu için tercih edilebilir.
- LOF, ABOD, SOM ve KL ıraksaması zayıf kalmıştır.
- Tek sınıflı SVM büyük veri kümelerinde başarısızdır, genel başarısı iyidir.

> **Ders sonrası not:** Sunumda Isolation Forest'ın eğitim maliyetinin düşük olma nedeni "yalnız azınlık (anomali) sınıfını kullanması" diye anlatıldı. Isolation Forest büyük olasılıkla bütün (etiketsiz) veriyle eğitilir; maliyetin düşük olması, alt örneklemle kurulan sığ ağaçlar kullanmasından gelir.

### 5.4 Autoencoder

Autoencoder (ekrandan, 01:15:00) girdiyi $x$ bir kodlayıcıyla ($g_\phi$) düşük boyutlu bir darboğaz (bottleneck) temsiline $z$ sıkıştırır, sonra kod çözücüyle ($f_\theta$) girdiyi yeniden üretmeye çalışır. İdeal durumda $x \approx x'$ olur. Her eğitim örneği darboğaz ağırlıklarını günceller; latent uzaydaki bilgi kod çözücünün başarısını doğrudan belirler.

Aykırı değer tespitinde kullanımı şöyledir: model yalnız normal sınıftaki örneklerle eğitilirse bir süre sonra bu örnekleri neredeyse birebir yeniden üretir. Aykırı bir örnek geldiğinde yeniden oluşturma hatası (kayıp) yüksek çıkar. Bu fark, iki sınıfı ayırmak için kullanılır.

### 5.5 Kendi uygulama: Abalone

- Veri: ring özniteliği sınıf olarak kullanılır ve 29 farklı değer alır. Makaleye uyularak 3 ve 21 değerleri aykırı sınıf alındı. Ring dağılımının histogramında 9 değerinde yaklaşık 690 örnek vardır; 3 ve 21'de çok az örnek bulunur. Yalnız birer örneği olan bazı değerler gürültü gibi durur.
- Öznitelikler: yalnız cinsiyet (sex) kategoriktir, diğerleri sürekli sayısaldır. Cinsiyet one-hot kodlandı (3 değer alabildiği için öznitelik sayısı 8'den 10'a çıktı); sayısal öznitelikler min-max ile normalize edildi.
- Aykırı sınıf ayrı bir kümeye alındı; autoencoder yalnız normal örneklerle eğitildi.
- Mimari: 10 → 5 → 2 → 5 → 10, yani üç ara katman. Kayıp fonksiyonu MSE (ikili çapraz entropide kayıp değerleri arasındaki farklar daha az belirgin olduğu için), optimizasyon Adam. Öğrenme oranı modelin hızlı ezberlemesi için yüksek seçildi.
- Eğitim bitince normal örneklerin ortalama hatası aykırı örneklerinkinden belirgin biçimde küçüktü. <!-- BELİRSİZ: ortalama MSE değerleri altyazıda "0.0.15" ve "0.8" gibi bozuk geçiyor; kesin değerler okunamadı. -->
- Eşik: test kümesindeki hatalar log ölçekte çizildi (normaller mavi, aykırılar kırmızı); z-skoru ile precision-recall dengesi gözetilerek eşik yaklaşık $10^{-2.8}$ seçildi.

> **Ders sonrası not:** Sonuç slaytında "Eğitime sadece Outlier örnekler katıldı" yazıyor (ekrandan, 01:20:00); anlatımda ise eğitimin yalnız normal örneklerle yapıldığı söylendi. Yöntemin mantığına uyan anlatımdır; slayttaki ifade büyük olasılıkla yazım hatasıdır.

### 5.6 Sonuçlar

Isolation Forest için contamination makaledeki gibi 0,5 verildi. Sonuçlar (ekrandan, 01:20:00):

| Model | Sınıf | Precision | Recall | F1 | Destek |
|---|---|---|---|---|---|
| Autoencoder | nominal | 0,99 | 0,82 | 0,90 | 836 |
| Autoencoder | outlier | 0,14 | 0,86 | 0,24 | 29 |
| Isolation Forest | nominal | 0,98 | 0,97 | 0,98 | 829 |
| Isolation Forest | outlier | 0,36 | 0,52 | 0,42 | 29 |

Doğruluk autoencoder için 0,82, Isolation Forest için 0,95'tir. Karışıklık matrisleri (satır gerçek, sütun tahmin; 0 nominal, 1 outlier):

- Autoencoder: TN = 683, FP = 153, FN = 4, TP = 25.
- Isolation Forest: TN = 802, FP = 27, FN = 14, TP = 15.

Aykırı sınıf için kontrol: autoencoder'da precision $= 25/(25+153) \approx 0{,}140$, recall $= 25/(25+4) \approx 0{,}862$, F1 $\approx 0{,}242$; Isolation Forest'ta precision $= 15/(15+27) \approx 0{,}357$, recall $= 15/(15+14) \approx 0{,}517$, F1 $\approx 0{,}423$ (python ile hesaplandı, slaytla uyuşuyor).

Yorum: autoencoder çok sayıda yanlış pozitifi göze alarak daha çok true positive yakalar; Isolation Forest daha az aykırı yakalar ama daha az yanlış alarm verir. Sunan öğrenci Isolation Forest'ın açıkça üstün olduğunu gösteren bir sonuç görmediğini ve autoencoder'ın derlemede yer alması gerektiğini savundu.

**Soru:** Autoencoder recall'u yükseltmiş, ama 153 normal örneği aykırı olarak işaretlemiş; bunlar birlikte düşünülmemeli mi? **Cevap:** Evet; F1'de autoencoder iki sınıfta da geride kalıyor. Bu tür problemlerde F1 precision ile recall'a eşit ağırlık verir, oysa uygulamada recall daha önemli tutulabilir, çünkü iki sınıfın önemi eşit değildir.

> **Hocanın vurgusu:** Recall'u yükseltirken yanlış pozitifleri de hesaba katmak gerekir; ikisini dengeli biçimde iyileştirmek önemlidir. Hangisinin öne çıkacağı çalışılan probleme bağlıdır.

## 6. Asenkronluk Tabanlı PCA ve Dinamik Zaman Bükmesi

### 6.1 PCA

Temel bileşen analizinin (PCA) amacı yüksek boyutlu veride en yüksek varyansı koruyarak boyut indirgemektir; zaman serisi veri madenciliğinde boyut azaltmak için sık kullanılır (ekrandan, 01:35:00). Ne kadar bilgi korunduğu varyansla ölçülür. Adımlar:

- Veri düzenlenir: her öznitelikten ortalama çıkarılır ve sıfır ortalamalı bir matris elde edilir.
- Kovaryans matrisi kurulur; özdeğer ve özvektörler hesaplanıp sıralanır.
- Kümülatif enerji (açıklanan varyans) için bir $\varepsilon$ eşiği belirlenir; eşiği geçen ilk $k$ özvektör temel bileşen olarak seçilir.
- Özgün veri bu yeni eksenlere izdüşürülür ve düşük boyutlu yeni bir $Y$ matrisi elde edilir.

PCA ses örüntüleri ve görüntü analizi gibi alanlarda da kullanılır.

### 6.2 Asenkron PCA

Klasik PCA doğrusal ve eş zamanlıdır. İki zaman serisi arasındaki kovaryans, benzer biçimler farklı zamanlarda görüldüğünde iyi çalışmaz: aynı eğilim iki seride farklı anlarda ortaya çıkarsa seriler ilişkisiz ya da negatif ilişkili yorumlanabilir. Makalede önerilen asenkron PCA (APCA), serileri önce dinamik zaman bükmesiyle (dynamic time warping, DTW) hizalar, asenkron korelasyon katsayısını hesaplar ve bunun üzerine PCA uygular. Böylece tek değişkenli zaman serilerinde boyut indirgeme yapılır.

### 6.3 DTW

DTW, hızları farklı olabilen iki zaman dizisi arasındaki benzerliği ölçer. Öklid eşlemede her eleman karşı dizideki aynı sıradaki elemanla eşlenir; DTW ise başta ve ortada kaymalara izin verip dizileri sonda eşitleyecek biçimde eşler. Böylece iki seride zaman olarak kaymış ortak örüntüler görülebilir.

Örnek (ekrandan, 01:40:00): $X = [1, 2, 4, 3, 5, 3, 2, 3, 2, 5]$, $Y = [1, 1, 2, 4, 3, 5, 3, 2, 3, 2]$.

Birinci adımda dinamik programlamaya benzer bir maliyet matrisi doldurulur. Uzaklık ölçüsü olarak Manhattan (ya da Öklid) seçilebilir; burada Manhattan kullanılır:

$$D(i,j) = |y_i - x_j| + \min\big(D(i-1,j),\ D(i,j-1),\ D(i-1,j-1)\big)$$

Hücreler soldan sağa, alttan yukarı doldurulur. İlk hücre $|1-1| = 0$'dır. Alt satırda $X$'in elemanlarıyla ilerlendikçe farklar birikir: $|1-2| + 0 = 1$, $|1-4| + 1 = 4$ vb. Örneğin bir hücrede fark $|2-4| = 2$ ve komşu hücrelerin en küçüğü 3 ise hücre değeri $2 + 3 = 5$ olur. Slayttaki matris (en üst satır $Y$'nin son elemanı, en alt satır ilk elemanı; sütunlar $X$):

```text
Y\X  1   2   4   3   5   3   2   3   2   5
 2  16   8   8   4   6   2   1   1   0   3
 3  15   8   6   3   5   1   1   0   1   3
 2  13   7   5   3   5   1   0   1   1   4
 3  12   7   3   2   2   0   1   1   2   4
 5  10   6   2   2   0   2   5   5   6   4
 3   6   3   1   0   2   2   3   3   4   6
 4   4   2   0   1   2   3   5   6   8   9
 2   1   0   2   3   6   7   7   8   8  11
 1   0   1   4   6  10  12  13  15  16  20
 1   0   1   4   6  10  12  13  15  16  20
```

İkinci adımda sağ üst köşeden başlanarak geriye izleme (backtracking) yapılır ve açgözlü arama (greedy search) ile her adımda komşuların en küçüğüne gidilir: sağ üstteki 3'ten bakıldığında komşular 0, 1, 3'tür ve 0 seçilir; oradan yine 0'lara ilerlenir. Yolun toplam uzaklığı

$$\text{Dist}(W) = \sum_{k=1}^{L} \text{Dist}(w_{ki}, w_{kj})$$

ile hesaplanır ve bu örnekte 3'tür. Programın çıktısındaki eşleme yolu $(0,0), (0,1), (1,2), (2,3), \dots, (8,9), (9,9)$ biçimindedir: $X$'in ilk elemanı $Y$'nin ilk iki elemanıyla eşlenir, sonra çapraz ilerlenir, sonda $X$'in son elemanı (5) $Y$'nin son elemanıyla (2) eşlenir ve bu eşleme 3 birim maliyet getirir. Matris ve sonuç python ile yeniden hesaplandı ve slaytla uyuştu.

### 6.4 Uygulama: altın fiyatı

Makale Çin borsasından hisse senedi verisi kullanmış; sunan öğrenci bu veriye ulaşamadığı için 2010–2011 ve 2019–2020 dönemlerinin altın ons/dolar fiyatlarını kullandı. DTW için FastDTW (daha hızlı olduğu için), korelasyon matrisi için pandas, PCA için scikit-learn kullanıldı.

- İlk seride 251, ikincisinde 263 iş günü vardı. DTW ile hizalanınca seriler 400'ü aşan uzunlukta eş uzunluklu dizilere dönüştü; bundan sonra PCA eş zamanlı çalıştırılabildi (hizalamadan önce kütüphane farklı uzunluktaki serilerle çalışmadı).
- 2011'deki tepe olağan bir yükselişken 2020'deki tepe beklenmedik biçimde oluştu.
- İki seri arasındaki korelasyon 0,92 çıktı, yani güçlü bir ilişki var.
- İki bileşenli PCA iki seriyi de kullanır. Tek bileşenli PCA'da baskın bileşen 2010–2011 serisinden geldi. Sunan öğrencinin yorumu: 2019–2020 altın hareketi normal bir yükselişle karşılaştırıldığında karakteristiğini kaybediyor, yani anormal bir hareket.

### 6.5 Soru-cevap

**Soru:** DTW eşlemesinde bir dizinin bir elemanı karşı dizideki iki elemanla eşlenebiliyor mu? **Cevap:** Evet. Eşleme en küçük uzaklık ölçütüyle yapılır; bir eleman birden fazla elemanla eşlenebilir.

**Soru:** Özgün veride 400 gün yoktu; dizi neden uzadı? **Cevap:** Birebir eşlemede her gün tek bir günle eşlenir. DTW'de bazı günler atlanır, bazıları birden fazla günle eş sayılır; bu yüzden hizalanmış dizinin uzunluğu artar.

**Soru:** PCA ile amaç veri indirgeme; burada nasıl bir indirgeme yapılıyor? **Cevap:** Özdeğerler sıralanıp eşiğe göre ilk $k$ tanesi alınır. İki öznitelikli (iki serili) veride tek bileşen seçildiğinde ikiden bire indirgenmiş olur.

## 7. Kişiselleştirilmiş Öğrenme Sistemlerinde Kümeleme

### 7.1 Eğitsel veri madenciliği

Eğitsel veri madenciliğinin (educational data mining, EDM) temel amacı öğrencilerin öğrenme becerilerini geliştirebilecekleri en uygun ortamı sağlamaktır. İlk çalışmalar öğrenci performansını tahmin etmeye yönelikti; sonra risk durumunun tahmini, öğrenci gruplarının belirlenmesi, gruplara özel içerik oluşturulması ve eğitim modellerinin öğrenci sonuçlarına göre güncellenmesi gibi alanlara genişledi.

Kişiselleştirilmiş öğrenme sisteminin bileşenleri:

- Öğrenci profili: öğrencinin genel ilgi ve davranışlarını yansıtır; olağan dışı bir durum tespit edilince güncellenir.
- Kümeleme: öğrenciler ilgi ve bilgi düzeyine göre gruplanır, gruplara özel içerik oluşturulur.
- Öneriler: öğretmene yeni içerik hazırlama ve güncelleme önerileri, öğrenciye uygun ders içeriği önerileri yapılır.
- Veri tabanı: ders içerikleri, etkinlikler ve öğrencilere ait bilgiler tutulur.
- Sunum katmanı: kümelemeye göre uygun materyaller öğrenciye öneri olarak gösterilir.

### 7.2 Karşılaştırılan klasik algoritmalar

- K-means: küme merkezleri rastgele atanır, her nokta en yakın merkeze atanır, merkezler güncellenir; atama ve güncelleme tekrarlanır.
- K-medoids: K-means'e benzer, ama küme ortalama yerine kümedeki gerçek bir noktayla (medoid) temsil edilir. Ortalama alınamayan verilerde kullanılabilir ve gürültüye ve aykırı değerlere daha az duyarlıdır. İkisinin de dezavantajı küme sayısının önceden verilmesidir.
- DBSCAN: bütün noktalar ziyaret edilmemiş işaretlenir, rastgele bir nokta seçilir; noktanın $\varepsilon$ komşuluğundaki nokta sayısı en az minimum komşu sayısı kadarsa küme büyütülür, değilse nokta gürültü işaretlenir. Bütün noktalar ziyaret edilene kadar sürer.
- Hiyerarşik kümeleme: bu çalışmada aşağıdan yukarıya (birleştirici) kullanılmış; başta her nokta bir kümedir, benzer kümeler adım adım birleştirilir.

### 7.3 CFSFDP

Önerilen yöntem CFSFDP'dir (Clustering by Fast Search and Finding of Density Peaks) (ekrandan, 01:55:00). Klasik algoritmalarla karşılaştırıldığında iki özelliği öne çıkar: aykırı değerleri kendiliğinden tanımlar ve küme sayısını belirlemek için kullanıcının veriyi analiz etmesine gerek bırakmaz. Varsayımı şudur: bir küme merkezinin çevresindeki noktaların yerel yoğunluğu merkezinkinden düşüktür ve küme merkezleri, kendilerinden daha yoğun noktalara görece uzaktır.

Adımlar:

- Bütün nokta çiftleri arasındaki uzaklık matrisi hesaplanır.
- Yoğunluk kestirimi: her $i$ noktası için yerel yoğunluk $\rho_i$, $i$'ye kesme uzaklığı $d_c$'den daha yakın olan nokta sayısıdır.
- $\delta_i$, $i$ noktasının kendisinden daha yüksek yoğunluklu bir noktaya olan en kısa uzaklığıdır.
- Küme merkezleri yoğunluk grafiğinden ($\rho$–$\delta$ karar grafiği) seçilir: $\rho$ ve $\delta$ değeri birlikte yüksek noktalar merkezdir.
- Diğer noktalar, kendisinden yoğun en yakın noktanın kümesine atanır.
- $\rho$ düşük, $\delta$ yüksek noktalar aykırı değer olarak tanımlanır.

Sunumdaki örnekte 1 ve 10 numaralı noktalar yüksek $\rho$ ve $\delta$ değerleriyle küme merkezi seçildi; 26, 27 ve 28 numaralı noktalar düşük $\rho$ ve yüksek $\delta$ değerleriyle aykırı değer çıktı.

### 7.4 Makalenin sonuçları

Veri 600 öğrenciden oluşan sentetik bir veridir: 3 quiz, 2 ödev, bir ara sınav ve bir final sonucu ile derse devam durumu (%2 ağırlıkla) (ekrandan, 02:00:00). Karşılaştırılan algoritmaların parametreleri: K-means için $k=4$ ve 50 iterasyon, K-medoids için $k=4$ ve 50 iterasyon, DBSCAN için eps $= 0{,}5$ ve minimum komşu sayısı 10, birleştirici hiyerarşik kümeleme için $k=4$ (ekrandan, 02:00:00).

Klasik yöntemlerin dezavantajı, küme sayısını belirlemek için kullanıcının veriyi önceden analiz etmesi gerekmesidir. K-means ve K-medoids sonuçları birbirine benzerdir. Çalışma süreleri de karşılaştırılmış; sunumda öğrenci sayısı arttıkça hiyerarşik kümeleme ile DBSCAN'in daha hızlı çalıştığı söylendi.

### 7.5 Kendi uygulama

Makalenin verisi ve kodu açık olmadığı için sunan öğrenci benzer bir çalışmanın demosunu yaptı: öğrencilerin ders ve öğretim elemanı değerlendirme sorularına verdikleri puanlara göre kümelenmesi. Kullanılan açık veri kümesinde 5820 değerlendirme, 28 soru ve 5 ek öznitelik vardır.

- Keşifsel analiz: sütunlardaki tekil değer sayıları, eksik değerler, soruların cevaplanma durumu, puanların kutu grafikleri, sınıflara göre dağılım (pasta grafiği), derslere ve öğretim elemanlarına verilen ortalama puanlar.
- Boyut fazla olduğu için PCA ve SVD ile boyut indirgendi.
- K-means, K-medoids, mean shift ve DBSCAN uygulandı.
- Küme sayısı dirsek (elbow) yöntemi ve dendrogramla belirlendi. Dirsek yönteminde her $k$ için noktaların küme merkezine uzaklıklarının kareleri toplamı hesaplanır ve grafiği çizilir; azalmanın belirgin biçimde yavaşladığı dirsek noktası en uygun $k$'dır. Burada $k = 3$ seçildi.
- DBSCAN bu veride iyi sonuç vermedi; hiperparametrelerin ayarlanması gerekir. PCA ile SVD arasında belirgin fark görülmedi.

**Soru:** Üç küme elde edildi; bu kümeler ne anlatıyor, eğitimin iyileştirilmesinde ne amaçla kullanılabilir? **Cevap:** Sorular derse katılım, ders içeriği ve öğretim elemanının tutumuyla ilgili olduğu için kümeler bu açılardan iyileştirme fikirleri verebilir; ama kümelerin yorumu üzerinde daha çok düşünmek, belki öznitelik sayısını değiştirip farklı analizler yapmak gerekir.

## 8. RNN ile Saldırı Tespiti (NSL-KDD)

### 8.1 Arka plan

Kurumlar siber saldırılara karşı güncel saldırıları takip eder, sızma testleri yaptırır, zafiyetleri analiz edip önlem alır. Amaç saldırıları gerçekleşmeden önce engellemek, paketleri anlık sınıflandırmak ve sıfırıncı gün saldırılarını tahmin edebilmektir. Snort hem saldırı tespit hem de saldırı engelleme sistemidir; imza tabanlıdır ve her bilinen saldırı için paket boyutu, içerik, süre, kaynak ve hedef gibi kurallardan oluşan bir imza tutar. Snort paket içeriğine de bakar (deep packet inspection); incelenen makalede ise paket içeriğine bakılmaz, istatistiksel öznitelikler kullanılır.

Makale, makine öğrenmesi yöntemlerine karşı bir derin öğrenme yaklaşımı olarak RNN tabanlı bir model (RNN-IDS) önerir ve aynı veriyi kullanan önceki makine öğrenmesi çalışmalarıyla performans karşılaştırması yapar. Modelin ayrıntıları az verilmiştir; gizli nöron sayısı 80 iken en iyi sonucun alındığı belirtilir. <!-- BELİRSİZ: öğrenme oranı sunumda "0.5" olarak geçiyor; değer kareden doğrulanamadı. -->

### 8.2 NSL-KDD

KDD Cup 1999, 2009'a kadar saldırı tespitinde en çok kullanılan veri kümesiydi. Sonra içinde çok fazla tekrarlanan kayıt olduğu, eğitim ve test kümeleri arasında yaklaşık %75–80 benzerlik bulunduğu görüldü. 2009'da tekrarları temizlenmiş NSL-KDD yayımlandı. Üç alt küme vardır (ekrandan, 02:15:00):

| Küme | Toplam | Normal | DoS | Probe | R2L | U2R |
|---|---|---|---|---|---|---|
| KDDTrain+ | 125973 | 67343 | 45927 | 11656 | 995 | 52 |
| KDDTest+ | 22544 | 9711 | 7458 | 2421 | 2754 | 200 |
| KDDTest-21 | 11850 | 2152 | 4342 | 2402 | 2754 | 200 |

Model KDDTrain+ ile eğitilip KDDTest+ ve KDDTest-21 ile test edildi. KDDTest-21, KDDTest+'nın daha zor ve dengesiz bir alt kümesidir; gerçek dünyaya daha yakın sayılır ve daha düşük sonuç verir.

İki tür model kuruldu: ikili sınıflandırma (dört saldırı sınıfı tek "saldırı" sınıfı sayılır) ve beş sınıflı sınıflandırma (saldırının türü de bulunur).

### 8.3 Ön işleme

41 öznitelikten protocol_type, service ve flag sembolik (kategorik) özniteliklerdir (ekrandan, 02:15:00). protocol_type TCP, UDP ve ICMP değerlerini alır. Bu öznitelikler sayısallaştırılınca öznitelik vektörünün boyutu büyür. Sonra bütün sütunlara 0–1 normalizasyonu uygulandı; değer aralığı çok geniş olan bazı özniteliklere önce logaritmik ölçekleme yapıldı.

> **Ders sonrası not:** Sunumda service için 11, flag için 40 farklı değer ve sonuçta 111 boyut söylendi. NSL-KDD'de service büyük olasılıkla 70, flag 11 farklı değer alır; one-hot kodlamadan sonra boyut büyük olasılıkla 122'dir.

Eğitim ileri yayılım, ağırlık güncellemesi ve geri yayılımla (backpropagation) yapılır; sonunda RNN-IDS modeli elde edilip test edilir.

### 8.4 Değerlendirme

Bulunmak istenen sınıf anomalidir; anomali olup anomali denen örnekler true positive, normal olup anomali denenler false positive'tir. Makalenin hedefi doğruluğu yüksek tutarken yanlış pozitif oranını düşük tutmaktır. Raporlanan ölçü doğruluktur; RNN'in random forest'la neredeyse aynı sonucu verdiği ve diğer modellerle başa baş gittiği görülür.

**Soru:** Grafikteki ölçü F1 mi, doğruluk mu? **Cevap:** Doğruluk; makale başka bir temel ölçü kullanmamış, ama yanlış pozitif oranını da düşük tutmayı hedeflemiş.

### 8.5 Kendi denemeler

Sunan öğrencinin kendi kurduğu RNN istenen sonucu vermedi. Aynı ön işlemeyle random forest ve lojistik regresyon denendi (ekrandan, 02:20:00):

| Sınıflandırma | Model | KDDTest+ | KDDTest-21 |
|---|---|---|---|
| İkili | Random Forest | %81 | %64 |
| İkili | Lojistik regresyon | %45 | %59 |
| Çok sınıflı | Random Forest | %77 | %58 |
| Çok sınıflı | Lojistik regresyon | %57 | %23 |

Lojistik regresyonun ikili sınıflandırmada zor küme olan KDDTest-21'de daha iyi çıkması beklenmedik bir sonuçtu.

İkili sınıflandırmada karışıklık matrisleri karşılaştırıldı: kendi random forest modeli gerçek saldırıların 9452'sini, RNN modeli 9362'sini doğru buldu. Ama normal olup saldırı denen örnek sayısı (yanlış pozitif) random forest'ta 675, RNN'de 298'di. Yani RNN'in asıl kazancı yanlış pozitifi düşürmesidir. Saldırı tespit verilerinde örneklerin büyük çoğunluğu normal olduğu için normal örneklerin saldırı diye işaretlenmesi çok olasıdır ve bunu azaltmak modelin değerini belirler.

> **Ders sonrası not:** Sunumda iki yanlış pozitif sayısı arasında "neredeyse üçte birlik fark" olduğu söylendi. $298 / 675 \approx 0{,}44$ olduğu için RNN'in yanlış pozitifleri random forest'ınkinin yarısından biraz azdır.

> **Hocanın vurgusu:** Bu alanda veri kümesi bulmak bile çok zordur ve çalışmaya ihtiyaç büyüktür.

## 9. Yapısal Denge Teorisine Dayalı E-Ticaret Önerisi

### 9.1 Problem

E-ticaret sitelerinde ürün çeşidi çok fazladır ve kullanıcının seçim yapması zorlaşır; şirketler için de hedef kullanıcıyı belirlemek önemli bir başarı ölçütüdür. Klasik işbirlikçi filtreleme (collaborative filtering), hedef kullanıcıya benzer kullanıcıların verisi olduğunda iyi çalışır. E-ticarette geri bildirim verisi çoğu zaman yetersizdir.

Sunumdaki örnekte üç kullanıcı vardır ve hedef kullanıcıya öneri yapılmak istenir. Benzerlikler düzeltilmiş kosinüs benzerliğiyle hesaplanır. Hedef kullanıcı ile birinci kullanıcı arasındaki benzerlik $-0{,}27$, ikinci kullanıcıyla ise tanımsızdır (null), çünkü ortak puanladıkları ürün yoktur. Bu durumda anlamlı bir öneri yapmak zorlaşır.

### 9.2 Yapısal denge teorisi

Makalenin fikri, benzer kullanıcı arayan yöntemlerin yetersiz kaldığı durumda benzer olmayan, yani "düşman" kullanıcılardan yola çıkmaktır. Dayanak, 1958'de bir psikoloğun ortaya attığı yapısal denge teorisidir. Teoride üçlü ilişkiler için sekiz durum vardır: dördü dengeli, dördü dengesiz. Makalede dört dengeli durum kullanılır:

- Dostumun dostu dostumdur ($P$–$O$ dost, $O$–$X$ dost ise $P$–$X$ olası dost).
- Dostumun düşmanı düşmanımdır.
- Düşmanımın dostu düşmanımdır.
- Düşmanımın düşmanı dostumdur.

Yani doğrudan ilişki yoksa dolaylı ilişkiler üzerinden veriye anlam katılır.

### 9.3 SBT-Rec algoritması

Girdiler: ürün kümesi, kullanıcı kümesi, hedef kullanıcı ve geçmiş puanların tutulduğu işlem (transaction) kümesi. $r_{ij}$, $i$ kullanıcısının $j$ ürününe verdiği puandır.

Benzerlik ölçüsü düzeltilmiş kosinüs benzerliğidir (ekrandan, 02:30:00):

$$\text{Sim}(u_t, u_i) = \frac{\sum_{j \in I} (R_{t,j} - \bar{R}_t)(R_{i,j} - \bar{R}_i)}{\sqrt{\sum_{j \in I_t} (R_{t,j} - \bar{R}_t)^2}\ \sqrt{\sum_{j \in I_i} (R_{i,j} - \bar{R}_i)^2}}$$

Adım 1, kullanıcı tabanlı öneri (ekrandan, 02:30:00):

```text
1: Düşman benzerlik eşiği P'yi belirle
2: Dost benzerlik eşiği Q'yu belirle
3: Her user_i ∈ USER için:
4:   Sim(user_target, user_i) hesapla
5:   Sim(user_target, user_i) <= P ise user_i'yi Enemy_set'e koy
9: Her user_i ∈ Enemy_set için:
10:  Her user_j ∈ USER için:
11:    Sim(user_i, user_j) hesapla
12:    Sim(user_i, user_j) >= Q ise user_j'yi Enemy_set'e koy
       (düşmanımın dostu düşmanımdır)
```

Düşman kümesi böylece bir seviye daha genişletilir. Sonra düşman kümesindeki her kullanıcı için benzerliği $P$'nin altında kalan kullanıcılar bulunur: düşmanımın düşmanı dostumdur, bu kullanıcılar olası dost kümesine girer. Olası dostların yüksek puan verdiği ürünler kullanıcı tabanlı aday kümesine eklenir.

Adım 2, ürün tabanlı öneri: aynı işlem hedef kullanıcının daha önce tercih ettiği ürünler için yapılır. Bu ürünlere benzemeyen (düşman) ürünler, onların dostları ve düşmanların düşmanları bulunur; düşmanların düşmanları olası benzer ürün kümesine girer.

Adım 3: iki aday kümesi $\alpha$ ve $\beta$ ağırlıklarıyla birleştirilir. Önerinin daha güvenilir olması için dolaylı yolun güvenilirliğini hesaba katan ek bir terim kullanılır. Adaylar azalan puana göre sıralanır ve en yüksek olanlar önerilir.

Algoritmanın zaman karmaşıklığı polinomsaldır (sunumda $N \cdot n^2 + n^2 \cdot N$ biçiminde söylendi; $N$ kullanıcı, $n$ ürün sayısı olarak); makale bunun e-ticarette kabul edilebilir bir verimlilik olduğunu savunur.

### 9.4 Deneyler

- Veri: MovieLens (yaklaşık 1 milyon puan, yaklaşık 4 bin film, 6 bin kullanıcı); senaryoya uygun, birbirine az benzeyen kullanıcılar seçilmiş. Verinin %90'ı hesaplamada, %10'u tahminin denenmesinde kullanılmış; sonuçlar onlarca çalıştırmanın ortalamasıdır.
- Parametreler: düşman eşiği $P = -0{,}5$, dost eşiği $Q = 0{,}5$, kullanıcı ve ürün sayıları 1000, $\alpha = \beta = 0{,}5$ (kullanıcı ve ürün tabanlı adaylara eşit ağırlık). 1–5 arası puanlar eşit aralıklarla 0–1 aralığına indirgenmiş.
- Doğruluk (ekrandan, 02:35:00): ortalama mutlak hata (MAE) ölçülmüş; puan matrisinin yoğunluğu %1'den %5'e çıktıkça bütün yöntemlerde hata azalır. SBT-Rec ve SBT-SR diğer iki yöntemden (WSRec, MCCP) başarılıdır; SBT-Rec ek kurallar içerdiği için en düşük hatayı verir (%5 yoğunlukta yaklaşık 0,73).
- Precision karşılaştırmasında da yapısal dengeye dayalı iki yöntem yüksek çıkmıştır. SBT-SR yalnız kullanıcı tabanlıdır ve tek bir denge kuralı kullanır; SBT-Rec hem kullanıcı hem ürün tabanlı olduğu ve daha çok kural kullandığı için daha başarılıdır.
- Çalışma süresi: SBT-Rec'in süresi diğerlerinden belirgin biçimde uzundur; iç içe döngüler maliyeti artırır, ama artış polinomsaldır.
- Gelecek çalışma: düşman ve dost eşiklerinin kişiye özel belirlenmesi, puanların zamanla değişmesinin hesaba katılması.

## 10. Sahne Tanıma ve Transfer Öğrenme

### 10.1 Sahne tanıma

Sahne tanıma, nesne tanımadan farklı olarak sahnenin bütününü tanımlayan bir sınıflandırmadır: nesne tanımada araba ya da insan bulunurken sahne tanımada bunların nasıl bir çevrede olduğu belirlenir.

Erken yaklaşımlar:

- Renk histogramı: renklerin histogramları çıkarılıp benzerlikleri (Öklid uzaklığı ya da kosinüs benzerliği ile) ölçülür. Işıktan etkilenir ve doku ya da şekle bakmadığı için tek başına başarılı değildir.
- Görsel kelime torbası (bag of visual features): kelime vektörlerine benzer bir yaklaşımla görüntüden parçalar çıkarılır ve parça histogramları karşılaştırılır; renk histogramından iyidir, ama parçalar rastgele alındığı için sınırlı kalır.
- SIFT (Scale Invariant Feature Transform): görüntü farklı ölçeklerde büyütülüp küçültülerek boyuttan bağımsız öznitelikler çıkarılır; dönmeye karşı da dayanıklı olmaya çalışılır. Gradyan yönelimi histogramına (HOG) benzer.
- LBP (Local Binary Pattern), nesne tabanlı ve öznitelik (attribute) tabanlı semantik yöntemler.

### 10.2 Manifold düzenlemeli derin mimari

Makalede manifold düzenlemeli (manifold regularized) bir derin mimari önerilir (ekrandan, 02:45:00). Temel birimde özgün görüntülerden düşük seviyeli öznitelikler çıkarılır ($X$), yapı bilgisi $W$ öğrenilir ve çekirdek hilesiyle (kernel trick) bir Hilbert uzayında yeni temsil $Y$ elde edilir. Bu birimler katman katman üst üste konur: her katman bir önceki katmanın çıktısından yapı bilgisini öğrenir. Katmanlar ilerledikçe farklı kategorilerdeki görüntüler birbirinden uzaklaşır ve ayrılabilir hale gelir; ama her katman hesaplama yükünü de artırır. Sunumdaki şekillerde iki katmanlı mimaride ayrım başlar, üç ve dört katmanda belirginleşir. Yöntem denetimsizdir.

Değerlendirmede üç veri kümesi kullanılmış: 15 sahneli bir küme, 8 spor dalından oluşan bir küme ve SUN397. SUN397'de başarı oldukça düşüktür. Makalede hangi sahnelerin ve kategorilerin seçildiği açık değildir; sunan öğrenciye göre veri bölümleri eksik anlatılmıştır.

### 10.3 Kendi uygulama: transfer öğrenme

Makalenin kodu bulunamadığı ve MATLAB'de yazıldığı için sunan öğrenci Python'da güncel ağlarla transfer öğrenme denedi. SUN397'nin tamamı çok işlem gücü gerektirdiği için 10 kategori ve kategori başına 100 görüntü ayrıldı; görüntüler eğitim, doğrulama ve test kümelerine bölündü. <!-- BELİRSİZ: doğrulama ve test için ayrılan görüntü sayıları altyazıda tutarsız geçiyor (20/20 ya da 20/10). -->

- Ağlar: MobileNetV2 (2018; mobil ve düşük donanımlı cihazlar için), InceptionV3 (2016), NASNetLarge ve EfficientNetB7 (2019). Dördü de ImageNet'in 1000 kategorisiyle eğitilmiş ağırlıklarla kullanıldı.
- Her ağın sonuna global ortalama havuzlama (global average pooling), dropout ve 10 kategorili dense katman eklendi; softmax aktivasyonu ve kategorik çapraz entropi kullanıldı.
- Birinci etap (ekrandan, 02:50:00): en fazla 100 iterasyon hedeflendi; kayıp 5 iterasyon boyunca 0,001'den az değişirse eğitim erken durduruldu. Mimarideki bütün katmanlar donduruldu; yalnız sonradan eklenen global ortalama havuzlama ve dense katmanlar eğitildi. Öğrenme oranı 0,0001, optimizasyon Adam.
- İkinci etap: son 100 katman açılarak eklenen katmanlarla birlikte eğitime katıldı (ince ayar). Dropout gibi parametresi olmayan katmanlar nedeniyle bu 100 katmanın 58'inde eğitilebilir ağırlık vardı.
- Veri çoğaltma (data augmentation): ölçekleme ve döndürme, ezberlemeyi azaltmak için eklendi.

> **Ders sonrası not:** Sunumda bu ağlar "recursive/RNN" yapılar olarak anılıyor. MobileNetV2, InceptionV3, NASNetLarge ve EfficientNetB7 evrişimli sinir ağlarıdır (CNN); büyük olasılıkla kastedilen, bazılarında bulunan artık (residual) bağlantılardır.

Sonuçlar:

- MobileNetV2'de ikinci etaptan sonra eğitim başarısı arttı ama doğrulama başarısı değişmedi; eğitim kaybı çok küçülürken doğrulama kaybı düşmedi. İkinci etabın katkısı olmadı, hatta olumsuz etkiledi; ImageNet'ten gelen ağırlıklar bozulmaya başladı.
- InceptionV3'te veri çoğaltmayla daha iyi sonuç alındı, ama ikinci etapta eğitim %100'e çıkarken doğrulama yerinde saydı.
- NASNetLarge'da eğitim ve doğrulama eğrileri tutarlı ilerledi; birinci etapta başarı 1'e çok yaklaştığı için ikinci etaba geçilmedi.
- En iyi sonuç EfficientNetB7'den alındı: eğitim ve doğrulama kayıpları ve doğrulukları birbirine çok yakın çıktı; eğitimin yaklaşık 20. adımda kesilmesi yeterli görünüyordu. Başta eğitim başarısının doğrulamadan düşük olması açıklanamadı.

Genel değerlendirme: transfer öğrenmeyle yüksek başarı alınabildi; yeni bir model tasarlamak yerine hazır ağların üzerine kurmak umut vericidir. Derin ağlarda ve büyük eğitim kümelerinde başarı artar, ama kategori sayısının artması başarıyı düşürebilir; bunun ayrıca denenmesi gerekir. Deneyler tek GPU'lu bir bulut makinesinde yapıldı.

**Soru:** İkinci etapta tam olarak ne yapılıyor; dondurulan katmanlar mı açılıyor? **Cevap:** Katmanların çoğu donmuş kalıyor; yalnız son 100 katman açılıyor ve eklenen katmanlarla birlikte eğitiliyor. Erken durdurma nedeniyle eğitim 100 iterasyona varmadan (bir örnekte 78. iterasyonda) kesilebiliyor; ikinci etaba geçiş grafikte yeşil çizgiyle gösterildi.

## 11. Baz İstasyonu Verisiyle Trafik Bölgesi Ayrımı

### 11.1 Makale ve trafik verisi toplama yöntemleri

Makale (Transportation Research, 2015), Pekin'de yoğun bir çevre yolu boyunca baz istasyonlarından gelen CDR verisini kullanarak bölgeyi K-means kümelemeyle 73 trafik bölgesine ayırır ve her bölgeyi çalışma, yerleşim ya da yol olarak etiketler. Ayrıca bölgenin trafik yoğunluğunu gösteren bir trafik bölgesi özellik endeksi önerir.

Trafik verisi toplamanın dört yolu vardır:

- Sensör tabanlı: radarlar, yollardaki dedektörler.
- Video tabanlı: plaka tanıma sistemleri.
- Radyo frekansı tabanlı.
- Konum tabanlı: GPS'li araçlar ve cep telefonları.

### 11.2 CDR

CDR (Call Detail Record, arama detay kaydı), operatörden alınan hizmet karşılığında yapılan her arama, gönderilen ya da alınan her mesaj için tutulan kayıttır. Cep telefonlarının yaygınlığı nedeniyle çok geniş bir coğrafyayı kapsar, çok büyüktür ve gerçek zamanlı akar. Literatürde CDR; bir güzergahta olay tespiti (kayıt yoğunluğunun aniden tepe yapması), bölge sakinlerinin demografik yapısının çıkarılması, sosyal ilişkilerin (aile, iş arkadaşı, yakın arkadaş) gün ve saat bazında etkileşim gücünün ölçülmesi ve kişilerin güzergahlarının çıkarılması için kullanılmıştır. Telefon kullanılmasa bile baz istasyonuna bağlanma sinyalleri konum bilgisi verir.

Makalede en büyük operatörün Pekin'deki yaklaşık 30 bin baz istasyonundan toplanan 200 milyondan fazla CDR (15 milyondan fazla cihaz) kullanılır. Kayıtta 12 alan vardır (cihaz kimliği, abone kimliği, telefon numarası, kayıt zamanı, olay türü (arama/SMS), sonlanma nedeni, konum alanı kimliği, baz istasyonu kimliği vb.). Çalışmada yalnız telefon numarası, kayıt zamanı, konum alanı kimliği, baz istasyonu kimliği ve olay türü tutulur. Aynı kişinin aynı zaman dilimindeki arama ve SMS kayıtları tek kayda indirilir, çünkü sayılan şey çağrı değil kullanıcıdır. Bir kullanıcının birden fazla cihazı olabileceği için cihaz sayısı kişi sayısından fazladır.

### 11.3 Trafik semantik analizi

Bölgeler üç kategoriye ayrılmak istenir: çalışma (yüksek iş binalarının bulunduğu yerler), yerleşim ve kentsel yol (çevresinde az yerleşim olan büyük işlek yollar). Her baz istasyonunun kapsama alanı (hücre alanı) için CDR'den dört temel öznitelik çıkarılır:

- Anlık hacim (real-time volume): o saat diliminde hücre alanında bulunan kullanıcı sayısı; günde 24 değer.
- Saatlik giriş (hourly inflow): bir önceki saatte bölgede olmayıp bu saatte bölgede görülen kullanıcı sayısı; ilk saat önceki günden devredilmediği için 23 değer.
- Saatlik çıkış (hourly outflow): bu saatte bölgede olup sonraki saatte bölgede kaydı olmayan kullanıcı sayısı; 23 değer.
- Saatlik net akış (hourly incremental flow): giriş ile çıkışın farkı; 23 değer.

Bu özniteliklerin bölge türünü ayırabildiği iki bilinen bölgeyle gösterildi: finans bölgesinde mesai başında giriş, mesai bitiminde çıkış artar; bir yerleşim bölgesinde sabah erken çıkış, akşam giriş artar.

Öznitelik vektörü (ekrandan, 03:15:00):

| Öznitelik | Adet |
|---|---|
| Anlık hacim | 24 |
| Saatlik giriş | 23 |
| Saatlik çıkış | 23 |
| Saatlik net akış | 23 |
| Dört özniteliğin her birinin tepe ve dip değeri | 4 × 2 = 8 |
| Toplam | 101 |

Her özniteliğe normalizasyon uygulandı (makale türünü belirtmiyor). Her hücre alanı K-means ($K = 3$) ile üç kategoriden birine etiketlendi; uzaklık olarak Öklid kullanıldı (ekrandan, 03:15:00). Etiketlenen bölgelerin saatlik giriş-çıkış desenleri bilinen örneklerle uyumlu çıktı.

Sunan öğrenci benzer bir analizi anonim kullanıcı sayılarıyla başka bir bölgede iki kümeyle (çalışma ve yerleşim) denedi; özniteliklerin toplamı yerine ortalaması alındığında kümeler arasındaki fark daha belirgin göründü. Makalede ne kadar zamanlık veri kullanıldığı ve hücre başına değerlerin toplam mı ortalama mı olduğu belirtilmemiştir.

### 11.4 Trafik bölgesi ayrımı

İkinci aşamada her baz istasyonu için dört öznitelik kullanılır: enlem, boylam, birinci aşamadaki kategori ve öğleden önce ile öğleden sonra işlem hacminin en yüksek olduğu zamanlar arasındaki fark. Bu özniteliklerle yine Öklid uzaklıklı K-means uygulanır; önce 150 bölge elde edilip elle 73'e indirilir. Makalenin tartışmasına göre birden fazla operatörün verisi kullanılsa daha iyi sonuç alınabilir; çalışma, CDR verisinin ulaşım talebi planlamasında kullanılabileceğini gösterir.

### 11.5 Veri gizliliği üzerine soru-cevap

**Soru:** Telekom operatörlerinin bu veriyi sattığı söylenir; kişisel verilerin korunması mevzuatı kapsamında bu mümkün mü? Numara maskelenip yalnız başka bir kimlik görülse bile kullanılamaz mı? **Cevap:** Operatörün bu veriyi satması yasaktır; numara maskelense bile aynı kural geçerlidir. Piyasada dolaşan veriler büyük ölçüde abone bilgisi sızıntılarıdır; şirketler bunu önlemek için dışa dosya gönderimini ve taşınabilir bellek kullanımını kısıtlar. CDR çok hassas bir veridir; çalışmalarda tamamen anonimleştirilmiş olmalı, kişiyi tanımlayan bilgilerden uzak durulmalı ve verinin sahibi kurumdan izin alınmalıdır.

**Soru:** Bu veriyi yalnız operatörler mi kullanabilir? **Cevap:** Devlet mahkeme kararıyla alabilir. Ayrıca harita uygulamaları gibi konum izni verilen uygulamalar trafik için dolaylı konum verisi toplar; uygulamayı kurmak çoğu zaman bu bilginin paylaşımına izin vermek anlamına gelir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:29): Genetik algoritmayla öznitelik seçiminde seçilecek öznitelik sayısına bir sınır var mıdır? Maskedeki 1 sayısı sabit tutulursa ne olur?

> **Çözüm (derste verilen):** Sınır yoktur; seçilen sayı 1 ile 41 arasında olabilir. 1 sayısını sabit tutmak çaprazlamayla korunamaz: 1'leri farklı bölgelerde toplanmış iki ebeveynden daha çok 1 taşıyan çocuk çıkabilir. Bunun yerine fitness, F-skorun seçilen öznitelik sayısına bölünmesiyle tanımlanıp az öznitelik ödüllendirildi.

**Soru 2** (derste sözlü, 00:35:57): XGBoost algoritmasının yapısı nedir?

> **Çözüm (derste verilen):** Sıralı bir kolektif öğrenme yöntemidir; temel öğrenici karar ağacıdır. Her turda bir önceki ağacın yanlış sınıflandırdığı örneklerin payı artırılarak yeni ağaç kurulur.

**Soru 3** (derste sözlü, 00:36:49): Hiperparametre ayarı (grid search) hangi kümede yapılmalıdır?

> **Çözüm (derste verilen):** Eğitim kümesinin içinde, örneğin 10 katlı çapraz doğrulamayla; her katta eğitimin %10'u doğrulama olarak ayrılır ve seçilen ölçünün (burada F1) ortalamasına göre en iyi parametre seçilir. Test kümesi yalnız sonda kullanılır.

**Soru 4** (derste sözlü, 00:56:27): Fraud tespitinde 0 = normal, 1 = fraud olan karışıklık matrisinde true positive hangi hücredir?

> **Çözüm (derste verilen):** Pozitif aranan sınıftır, yani fraud (1). True positive gerçekte fraud olup fraud denen örneklerdir; normal sınıfın doğru bulunan çok büyük sayısı true negative'dir. Bu matriste true positive 87'dir.

**Soru 5** (ekrandan, 01:20:00): Abalone verisinde autoencoder için karışıklık matrisi TN = 683, FP = 153, FN = 4, TP = 25; Isolation Forest için TN = 802, FP = 27, FN = 14, TP = 15'tir. Aykırı sınıf için precision, recall ve F1 değerlerini hesaplayın ve yorumlayın.

> **Çözüm:** Autoencoder: $P = 25/178 \approx 0{,}14$, $R = 25/29 \approx 0{,}86$, $F1 = 2PR/(P+R) \approx 0{,}24$. Isolation Forest: $P = 15/42 \approx 0{,}36$, $R = 15/29 \approx 0{,}52$, $F1 \approx 0{,}42$. Değerler slayttaki tabloyla aynıdır (python ile doğrulandı). Autoencoder'ın recall'u yüksektir ama 153 normal örneği aykırı saydığı için precision ve F1 düşüktür; hocanın belirttiği gibi recall ile yanlış pozitifler birlikte değerlendirilmelidir.

**Soru 6** (ekrandan, 01:40:00): $X = [1, 2, 4, 3, 5, 3, 2, 3, 2, 5]$ ve $Y = [1, 1, 2, 4, 3, 5, 3, 2, 3, 2]$ dizileri arasındaki DTW uzaklığını Manhattan uzaklığıyla bulun.

> **Çözüm:** Maliyet matrisi $D(i,j) = |y_i - x_j| + \min(D(i-1,j), D(i,j-1), D(i-1,j-1))$ ile doldurulur (bölüm 6.3'teki tablo). Sağ üst köşedeki değer 3'tür; DTW uzaklığı 3'tür. En kısa yol $X_1$'i $Y_1$ ve $Y_2$ ile eşler, sonra çapraz ilerler; tek maliyetli eşleme son elemanlar arasındadır ($|5 - 2| = 3$). Sonuç python ile doğrulandı.

**Soru 7** (derste sözlü, 01:45:42 ve 01:46:45): DTW eşlemesinde bir eleman karşı dizideki birden fazla elemanla eşlenebilir mi? 251 ve 263 günlük iki seri hizalanınca neden 400'ü aşan uzunlukta bir dizi elde edilir?

> **Çözüm (derste verilen):** Evet; DTW'de bazı elemanlar atlanır, bazıları birden fazla elemanla eş sayılır. Eşleme yolundaki her adım bir çift olduğu için yolun uzunluğu iki dizinin uzunluğundan büyük olabilir.

**Soru 8** (derste sözlü, 01:47:36): APCA uygulamasında PCA ile nasıl bir indirgeme yapılır?

> **Çözüm (derste verilen):** Özdeğerler sıralanır ve eşiğe göre ilk $k$ özvektör alınır. İki serili veride tek bileşen seçilince iki boyuttan bire inilmiş olur.

**Soru 9** (derste sözlü, 02:06:35): Öğrenci değerlendirme verisinde elde edilen üç küme ne anlatır, eğitimin iyileştirilmesinde nasıl kullanılabilir?

> **Çözüm (derste verilen):** Sorular derse katılım, ders içeriği ve öğretim elemanının tutumuyla ilgili olduğu için kümeler bu açılardan iyileştirme alanlarını gösterebilir; ancak yorum için ek analiz ve öznitelik seçimi gerekir.

**Soru 10** (derste sözlü, 02:55:38): Transfer öğrenmede ikinci etapta ne yapılır?

> **Çözüm (derste verilen):** İlk etapta gövde dondurulup yalnız eklenen katmanlar eğitilir. İkinci etapta son katmanlar (burada son 100 katman) açılır ve eklenen katmanlarla birlikte eğitilir. Doğrulama başarısı artmıyorsa bu etap aşırı öğrenmeye yol açar ve önceden eğitilmiş ağırlıkları bozar.

## Dersin Toparlaması

Bu oturumda derste görülen yöntemlerin makalelerde ve küçük uygulamalarda nasıl kullanıldığı görüldü. Öznitelik seçimi için genetik algoritma, sınıflandırma için SVM, karar ağacı, Naive Bayes, lojistik regresyon, random forest ve XGBoost; aykırı değer tespiti için Isolation Forest ve autoencoder; boyut indirgeme için PCA ve DTW ile hizalanmış asenkron PCA; kümeleme için K-means, K-medoids, DBSCAN, hiyerarşik kümeleme ve yoğunluk tepelerine dayalı CFSFDP; öneri sistemleri için yapısal dengeye dayalı işbirlikçi filtreleme; görüntü sınıflandırma için transfer öğrenme ve konum verisinden bölge kümeleme ele alındı.

Hocanın soruları birkaç ortak noktada toplandı. Dengesiz verilerde pozitif sınıf aranan sınıftır ve doğruluk yerine bu sınıfın recall, precision ve F1 değerleri raporlanmalıdır; recall'u artıran bir yöntemin yanlış pozitif maliyeti de görülmelidir. Eğitim, doğrulama ve test ayrımı açıkça belirtilmeli, hiperparametre ayarı eğitim kümesi içinde yapılmalı ve sonuçlar makaleyle aynı veri ve aynı bölmeyle karşılaştırılmalıdır. Proje sunumları sonraki haftada devam edecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
