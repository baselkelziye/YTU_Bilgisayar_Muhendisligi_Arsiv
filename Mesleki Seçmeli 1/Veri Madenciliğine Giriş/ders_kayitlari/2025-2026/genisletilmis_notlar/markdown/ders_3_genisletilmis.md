# Ders 3 Genişletilmiş Notu: Proje Sunumları: Sınıflandırma ve Kümeleme Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı ve Projelerin Ortak Akışı
- 2. Meme Kanseri Proteomik Verisi
- 3. Akciğer Ameliyatı Sonrası Sağkalım
- 4. Parkinson Ses Kayıtları
- 5. Sağlık Sigortası Çapraz Satış Tahmini
- 6. Fare Beyin Korteksi Protein İfadesi
- 7. Şirket İflas Tahmini
- 8. Kronik Böbrek Hastalığı
- 9. Glioma Derecesi Sınıflandırması (Klinik ve Genetik Özellikler)
- 10. Gök Cismi Sınıflandırması: Galaksi, Yıldız, Kuasar
- 11. Öğrenci Başarı Durumu Tahmini
- 12. Glioma Verisi Üzerinde İkinci Bir Çalışma
- 13. Çelik Levha Hata Türü Sınıflandırması
- 14. Kalp Yetmezliği Klinik Kayıtları
- 15. Sunumlardan Çıkan Ortak Dersler
- Örnek Sorular

## 1. Dersin Yapısı ve Projelerin Ortak Akışı

Bu ders tamamen dönem projesi sunumlarına ayrıldı. Her öğrenci kendi seçtiği bir veri seti üzerinde yaptığı veri madenciliği çalışmasını yaklaşık on dakikada anlattı. Hoca her sunumdan sonra yöntem seçimleriyle ilgili sorular sordu ve öneriler verdi. Bu notta sunumlar dersteki sırayla, sunanların adı verilmeden anlatılıyor. Her bölümün sonunda hocanın geri bildirimi ayrıca belirtiliyor.

Projelerin hepsi aynı iskeleti izledi:

- **Keşifsel veri analizi (EDA):** veri setinin yapısı, sınıf dağılımı, eksik değerler, aykırı değerler, korelasyon.
- **Ön işleme:** eksik değerleri doldurma ya da silme, aykırı değerleri kırpma ya da dönüştürme, kategorik değişkenleri sayıya çevirme, ölçekleme.
- **Özellik seçimi:** karşılıklı bilgi (mutual information), Random Forest özellik önemi, ANOVA F-skoru, Fisher skoru, entropi.
- **Sınıflandırma:** en az üç algoritma, uygun metriklerle karşılaştırma.
- **Kümeleme:** etiket kullanılmadan en az üç algoritma, iç ve dış metriklerle değerlendirme.

## 2. Meme Kanseri Proteomik Verisi

İlk sunumda meme kanseri hastalarına ait proteomik ve klinik veriler kullanıldı. Veri setinde üç dosya vardı: 77 hastanın protein ölçümleri, klinik veriler ve PAM50 proteinleri (ekrandan, 00:05:00). Hedef değişken olarak meme kanserinin moleküler alt tiplerini tanımlayan PAM50 mRNA sınıflandırması seçildi. Alt tipler Luminal A, Luminal B, HER2 ve bazal benzeri (basal-like) tiplerdir. Öğrencinin anlatımına göre Luminal A ve B'nin tedavisi daha kolay, bazal benzeri tip ise en zor olanıdır.

**Veri hazırlığı.** Orijinal protein verisinde satırlarda proteinler, sütunlarda hastalar vardı. Veri madenciliği algoritmaları her satırın bir örnek olmasını beklediği için tablo transpoze edildi. Proteom verisindeki hasta kimlikleri klinik verideki biçime uyacak şekilde düzenlendi. Aynı hastaya ait birden fazla örnek varsa ortalaması alındı. İki tablo hasta kimliği üzerinden iç birleşimle (inner join) birleştirildi (ekrandan, 00:05:00). Hasta sayısı 83'ten 77'ye indi.

**Eksik değerler.** Hasta sayısı az olduğu için eksik değerli satırlar doğrudan atılmadı. %50'den fazla eksik değeri olan protein sütunları çıkarıldı. Kalan eksikler KNN imputer ile, $K=5$ alınarak en yakın beş komşunun değerlerinden dolduruldu. Sonuçta 11.581 özellik kaldı.

**Aykırı değerler.** IQR yöntemiyle sınırların dışında kalan değerler en yakın sınır değerine çekildi (kırpma). Ekranda kırpma öncesi ve sonrası kutu grafikleri karşılaştırıldı.

**Özellik önemi.** Random Forest ile en ayırt edici 20 protein sıralandı. En üstte STAT6, GATA3, ANKFY1, PLEKHG1 ve TLE3 vardı (ekrandan, 00:10:00). Öğrenci Random Forest'ı, kanser hücrelerinin bölünerek çoğalmasının bir ağaç yapısına benzediği sezgisiyle seçtiğini anlattı.

**Sınıflandırma.** Veri tabakalı (stratified) olarak eğitim ve test kümelerine ayrıldı.
<!-- BELİRSİZ: altyazıda "yüzde yirmi beş eğitim, yüzde yirmi beş test" geçiyor; büyük olasılıkla %75 eğitim, %25 test (hoca da "%25 test verisi" diyor). -->
SVM, Random Forest ve k-NN karşılaştırıldı. En iyi doğruluk yaklaşık %70 civarındaydı, k-NN yaklaşık %60'ta kaldı. Öğrenci SVM'nin 11.500 civarındaki yüksek boyutlu protein uzayında iyi çalıştığını söyledi.

**Kümeleme.** Dört alt tip olduğu için küme sayısı 4 seçildi. K-Means, DBSCAN ve aglomeratif hiyerarşik kümeleme denendi. Öğrenci, 11.500 boyutlu uzayda noktalar arasındaki uzaklıkların neredeyse eşitlendiğini, bu yüzden uzaklığa dayalı kümelemenin zorlandığını belirtti. Hiyerarşik kümelemede dendrogram ile alt tipler arasındaki yakınlık (örneğin Luminal A ile Luminal B'nin "kardeş" olması) daha iyi yakalandı. Yine de ayrışma çok başarılı değildi.

> **Ek bilgi (derste anlatılmadı):** Bu olgu "boyut laneti" (curse of dimensionality) olarak bilinir. Boyut sayısı çok arttığında en yakın ve en uzak komşu uzaklıkları birbirine yaklaşır, bu yüzden Öklid uzaklığına dayanan k-NN, K-Means ve DBSCAN gibi yöntemler ayırt etme gücünü kaybeder. Bu nedenle yüksek boyutlu veride önce PCA gibi bir boyut indirgeme ya da özellik seçimi uygulanması yaygındır.

**Hocanın geri bildirimi.** Hoca önce üç dosyanın birleştirilip birleştirilmediğini sordu. Öğrenci yalnız protein verisini kullandığını söyledi. Hoca iki seçenek önerdi:

- Hasta kimlikleri üç dosyada da ortak olduğu için veriler birleştirilerek (concat) tek bir model kurulabilirdi.
- Ya da her veri kaynağı (klinik, genetik, protein) için ayrı bir model kurulup aynı hasta için üç modelin tahminleri çoğunluk oylamasıyla birleştirilebilirdi (ensemble). Bu, denetimli öğrenme tarafında daha başarılı bir model verebilir.

İkinci öneri test düzeniyle ilgiliydi: verinin %25'ini test için ayırmak yerine k katlı çapraz doğrulama yapılırsa verinin tamamı bir kez test kümesine girer. Az veride bu daha güvenilir bir değerlendirme sağlar.

## 3. Akciğer Ameliyatı Sonrası Sağkalım

İkinci sunumda UCI Machine Learning Repository'deki göğüs ameliyatı (Thoracic Surgery) veri seti kullanıldı. Amaç, akciğer kanseri nedeniyle ameliyat olan hastaların ameliyattan sonraki bir yıl içinde hayatta kalıp kalmayacağını tahmin etmekti. Veri setinde 470 hasta vardı.

**Sınıf dengesizliği.** 470 hastanın 400'ü hayatta kalmış, 70'i hayatını kaybetmişti. Oran yaklaşık 5,7'dir. Ekrandaki slayt bunun tehlikesini şöyle özetliyordu: bir model herkese "hayatta" dese bile %85 doğruluk elde eder, ama gerçekte hiçbir şey öğrenmemiştir (ekrandan, 00:20:00). Bu "sahte başarı" ölüm vakalarının hiç yakalanmaması anlamına gelir.

**Ön işleme.** On tane evet/hayır sütunu 1/0'a çevrildi. Üç nominal sütun label encoding ile 0, 1, 2, 3 gibi tam sayılara çevrildi. Eksik veri yoktu. Aykırı değerler hem IQR hem Z-skoru ile incelendi. En çok aykırı değer FEV1 (akciğer kapasitesi ölçümü) değişkenindeydi (IQR'a göre 18 tane). Öğrenci bu değerleri silmedi. Çok düşük akciğer kapasitesi olan ya da çok yaşlı hastalar tam da yakalanmak istenen yüksek riskli vakalardır. Bunları silmek gerçek ölüm vakalarını gözden kaçırmaya yol açar.

**Korelasyon ve özellik önemi.** Hiçbir değişken hedefle güçlü bir korelasyon göstermedi (en yükseği yaklaşık 0,17). Bu, riskin tek bir değişkenle açıklanamayacağını, çok değişkenli bir model gerektiğini gösteriyordu. Özellikler arasında anlamlı ilişkiler vardı. Örneğin iki semptom değişkeni arasında 0,68'lik korelasyon vardı ve yaş arttıkça akciğer kapasitesinin düştüğünü gösteren negatif bir ilişki görüldü. Özellik önemi iki yöntemle ölçüldü:

- **Random Forest özellik önemi:** model tahmin yaparken en çok hangi değişkene başvuruyor?
- **Karşılıklı bilgi (MI):** bir değişkeni bildiğimizde hedef hakkındaki bilgimiz ne kadar artıyor?

İki farklı yaklaşımın aynı değişkenleri (FEV1 ve yaş) öne çıkarması seçimi daha güvenilir kıldı. Bu sonuç tıp literatürüyle de uyumluydu.

**SMOTE.** Dengesizliği gidermek için SMOTE kullanıldı. SMOTE, azınlık sınıfındaki örneklerin $k$ en yakın komşuları arasında interpolasyon yaparak gerçeğe yakın sentetik örnekler üretir. Eğitim verisi 470'ten 800'e çıktı (330 sentetik örnek, sınıflar 400/400). Kritik nokta, SMOTE'un yalnız eğitim verisine uygulanmasıydı. Test seti gerçek dağılımında bırakıldı ki değerlendirme dürüst kalsın (ekrandan, 00:25:00).

> **Ek bilgi (derste anlatılmadı):** SMOTE'ta azınlık sınıfından bir $x_i$ örneği ve onun $k$ en yakın azınlık komşusundan rastgele seçilen bir $x_{nn}$ için yeni örnek $x_{yeni} = x_i + \lambda\,(x_{nn} - x_i)$, $\lambda \in [0,1]$ rastgele, biçiminde üretilir. Yani yeni nokta, iki gerçek örneği birleştiren doğru parçası üzerinde bir yere konur.

**Sınıflandırma.** Bilinçli olarak farklı öğrenme mantığına sahip üç model seçildi: lojistik regresyon (sigmoid fonksiyonuyla her hasta için ölüm olasılığı, yorumlanabilir katsayılar), Random Forest (yüzlerce karar ağacının oylaması, Gini safsızlığıyla bölünme, aşırı öğrenmeye dirençli) ve RBF çekirdekli SVM (doğrusal olmayan karar sınırı). Dengesiz veride en kritik metrik recall'dur, çünkü asıl soru gerçek ölüm vakalarının kaçının yakalandığıdır:

$$\text{Recall} = \frac{TP}{TP + FN}$$

Recall'da en iyi sonucu Random Forest verdi, lojistik regresyon en zayıf kaldı, SVM ortadaydı. ROC eğrilerinde de aynı sıralama görüldü.

**Kümeleme.** K-Means'te K dirsek (elbow) yöntemiyle seçildi. Ward bağlantılı hiyerarşik kümelemede başlangıçta her nokta ayrı kümedir ve kümeler adım adım birleştirilir. DBSCAN ise yoğunluğa göre çalışır ve 131 noktayı gürültü olarak işaretledi. Silhouette'te en yüksek değeri DBSCAN aldı. Ancak ARI ve NMI değerleri sıfıra yakın çıktı. Bu, verinin doğal kümelerinin hastanın hayatta kalıp kalmamasıyla örtüşmediğini gösteriyordu.

**Hocanın geri bildirimi.** Hoca, kümeleme algoritmalarında da örneklerin gerçek sınıfının bilindiğini hatırlattı. Kümeler sınıflarla eşlendikten sonra F1 skoru ve karışıklık matrisi gibi performans metrikleri çıkarılabilir. Silhouette gibi iç metrikler asıl olarak elde etiketli veri yokken kullanılır.

> **Hocanın vurgusu:** Elinizde etiketli veri varsa kümeleme sonuçlarını da sınıflandırma metrikleriyle değerlendirmekten çekinmeyin.

## 4. Parkinson Ses Kayıtları

Üçüncü sunumda UCI'daki "Parkinson Speech Dataset with Multiple Types of Sound Recordings" veri seti kullanıldı. Veri seti 2013'te Türk araştırmacılar tarafından oluşturulmuştu. Eğitim setinde 40 birey vardı (20 Parkinson hastası, 20 sağlıklı). Her bireyden sesli harfler, sayılar ve kısa cümlelerden oluşan 26 farklı ses kaydı alınmıştı. Toplam 1040 satır ve 29 sütun vardı (26 akustik özellik, birey kimliği, UPDRS skoru, sınıf). Orijinal test setinde ise 28 birey vardı ve hepsi Parkinson hastasıydı (ekrandan, 00:35:00).

**Test setinin kullanılmaması.** Test setinde yalnız tek bir sınıf olduğu için sınıflandırma başarısını ölçmeye uygun değildi. Bunun yerine eğitim setinde birey bazlı 5 katlı çapraz doğrulama yapıldı: 40 kişi her biri 8 kişilik 5 parçaya bölündü, her seferinde bir parça test olarak kullanıldı.

**Birey bazında özetleme.** Her bireyin 26 kaydını ayrı ayrı sınıflandırmak verimli olmadı. Modeller ses varyasyonlarını, hatta cinsiyeti öğrenmeye başlıyor ve doğruluk yazı-tura seviyesinde kalıyordu. Çözüm olarak her bireyin kayıtlarının ortalaması alındı. 1040 satır 40 satıra indi ve her birey tek bir vektörle temsil edildi.

**Özellik seçimi.** 40 örnekle 26 özellik kullanmak boyut laneti açısından risklidir. Karşılıklı bilgiyle en ayırt edici 3 özellik seçildi. Ayırt ediciliği hiç olmayan özelliklerin, ilk denemelerdeki rastgele sonuçların önemli bir nedeni olduğu görüldü. Ham veri, birey bazlı veri ve birey bazlı + en iyi 3 özellik karşılaştırıldığında doğruluk adım adım arttı.

**Sınıflandırma.** k-NN ($K=3$) %77,5, SVM %75, 50 ağaçlı Random Forest %72,5 doğruluk verdi. k-NN ve SVM küçük veri setlerinde başarılı olduğu, Random Forest ise aşırı öğrenmeye dirençli olduğu için seçilmişti.

**Kümeleme.** K-Means %67,5, GMM ve aglomeratif kümeleme %70 doğruluk verdi. Doğruluk, kümeler sınıflarla Macar algoritmasıyla eşlendikten sonra hesaplandı. Ekrandaki kodda `scipy.optimize.linear_sum_assignment` ile küme-sınıf eşleşmesi bulunuyor, ARI için `adjusted_rand_score` kullanılıyordu (ekrandan, 00:40:00). Ham veriyle ARI sıfırın bile biraz altındaydı. Ön işleme adımlarıyla ARI anlamlı hale geldi.

> **Ek bilgi (derste anlatılmadı):** Kümeleme algoritmasının verdiği küme numaraları keyfidir (küme 0 "hasta" sınıfına da karşılık gelebilir, "sağlıklı" sınıfına da). Macar algoritması, küme-sınıf eşleşme matrisinde toplam doğru eşleşmeyi en büyük yapan bire bir atamayı bulur. ARI ise iki bölümlemenin uyumunu ölçer; rastgele bir kümelemede beklenen değeri 0'dır ve negatif çıkması rastgeleden kötü bir uyum anlamına gelir.

**Hocanın geri bildirimi.** Hoca, Parkinson'un derecesini gösteren UPDRS skorunun girdi olarak kullanılmasının sakıncalı olabileceğini, çünkü sınıfa ilişkin çok güçlü bilgi taşıdığını söyledi. Öğrenci bu skoru kullanmadığını belirtti. UPDRS uzman tarafından konmuş, sınıf etiketi gibi bir değişkendir, bu yüzden kullanılmaması doğrudur. Hoca ayrıca 26 akustik özelliğin zaten ses kayıtlarından çıkarılmış öz nitelikler olduğunu, ekstra bir ses işleme gerekmediğini ekledi.

## 5. Sağlık Sigortası Çapraz Satış Tahmini

Dördüncü sunumda sağlık sigortası olan müşterilerin araç sigortası alıp almayacağı tahmin edildi (Health Insurance Cross-Sell Prediction). Amaç, doğru hedef kitleyi belirleyip pazarlama analizini buna göre yapmaktı. Problem ikili sınıflandırmaydı (alır: 1, almaz: 0). Veri setinde yaklaşık 127 bin kayıt ve 12 özellik vardı: cinsiyet, yaş, ehliyet durumu, bölge kodu, daha önce sigortalı olma, araç yaşı (1 yaşından küçük, 1-2 yaş, 2 yaşından büyük), araçta daha önce hasar olup olmadığı, yıllık prim, satış kanalı, müşterinin şirkette bulunduğu ay sayısı (vintage) ve hedef.

**EDA bulguları.**

- Müşterilerin yalnız yaklaşık %12'si "evet" demişti. Veri dengesizdi.
- Cinsiyetin ayırt ediciliği düşüktü.
- 2 yaşından büyük araç sahiplerinde "evet" oranı en yüksekti (yaklaşık %30), 1 yaşından küçük araçlarda en düşüktü (yaklaşık %4).
- Daha önce sigortası olmayan müşterilerde "evet" oranı yaklaşık %22,5 iken sigortası olanlarda sıfıra yakındı. Bu güçlü bir ayırt edici özellikti.
- Hasarsız araçlarda "evet" oranı yaklaşık %0,5, hasarlı araçlarda yaklaşık %23'tü.

**Ön işleme.** Yıllık prim değişkeninde yaklaşık %2 oranında aykırı değer vardı ve dağılım sağa çarpıktı. Bu değişkene log dönüşümü uygulandı. Kategorik değişkenler label encoding ile sayıya çevrildi, sayısal değişkenler StandardScaler (Z-skoru) ile standardize edildi.

**Sınıflandırma.** Lojistik regresyon, Random Forest ve XGBoost karşılaştırıldı. Lojistik regresyon doğrulukta en yüksekti ama recall'u düşüktü, pozitif sınıfı yeterince yakalayamadı. Random Forest daha dengeliydi. Random Forest'ın karışıklık matrisi şöyleydi (ekrandan, 00:50:00):

| | Tahmin 0 | Tahmin 1 |
|---|---|---|
| Gerçek 0 | 59571 | 7309 |
| Gerçek 1 | 5422 | 3920 |

Buradan metrikler adım adım hesaplanabilir (ara adım eklendi):

- Toplam: $59571 + 7309 + 5422 + 3920 = 76222$
- Doğruluk: $(59571 + 3920)/76222 \approx 0{,}8330$
- Precision: $3920/(3920 + 7309) \approx 0{,}3491$
- Recall: $3920/(3920 + 5422) \approx 0{,}4196$
- F1: $2 \cdot 0{,}3491 \cdot 0{,}4196/(0{,}3491 + 0{,}4196) \approx 0{,}3811$

Bu değerler ekrandakilerle aynıdır (python ile kontrol edildi). Ekranda ROC-AUC 0,8427 olarak verilmişti. Doğruluk yüksek görünse de pozitif sınıfın yarısından fazlası kaçırılmıştır. XGBoost, doğruluğu daha düşük olmasına rağmen precision, recall, F1 ve ROC açısından en dengeli model oldu.

**Kümeleme.** K-Means'te dirsek yöntemi iki küme gösterdi. DBSCAN verinin büyük kısmını gürültü ($-1$ etiketi) olarak işaretledi ve 411 küme oluşturdu, bu yüzden en kötü sonucu verdi. HDBSCAN'de gürültü oranı yaklaşık %1,3'e indi ve daha dengeli segmentler oluştu. Aglomeratif kümeleme iki küme oluşturdu ama kümeler birbirine karıştı.

**Hocanın geri bildirimi.** Hoca, iki sınıflı bir veri setinde bu kadar çok küme oluşturmanın anlamlı olmadığını söyledi. HDBSCAN'de de küme sayısı yüksekti. Kümelere sonradan etiket atanacağı için veri iki kümeye bölünmelidir. Bu açıdan iki küme oluşturan K-Means daha doğru bir yol izlemişti.

> **Hocanın vurgusu:** Sınıf sayısını biliyorsanız veriyi o kadar kümeye bölmelisiniz. Kural bu.

## 6. Fare Beyin Korteksi Protein İfadesi

Beşinci sunumda farelerin beyin korteksindeki hücrelerde ölçülen protein yoğunluklarından oluşan bir veri seti (Mice Protein Expression) kullanıldı. Veri setinde 1080 örnek, 77 protein özelliği ve 8 sınıf vardı. Sekiz sınıf üç deneysel faktörün birleşiminden gelir:

- **Genotip:** normal ya da Down sendromlu fare.
- **Tedavi:** memantin ya da salin.
- **Davranış:** bağlam-şok ya da şok-bağlam.

Her faktörün iki değeri olduğu için $2^3 = 8$ sınıf oluşur.

**EDA ve ön işleme.** Eksik değerler bazı proteinlerde yoğunlaşıyordu. Silmek anlamlı veri kaybına yol açacağı için ortalama ile doldurma (mean imputation) seçildi. Sınıflar dengeliydi. Bazı proteinlerin değer aralığı diğerlerinden çok farklıydı. Bu, uzaklık tabanlı algoritmaları etkileyeceği için ölçekleme gerekti. Ekranda bir proteinin ham, standardize ve normalize edilmiş histogramları karşılaştırıldı (ekrandan, 01:00:00). Aykırı değer çok olduğu için standardizasyon seçildi. Standardizasyon ortalamayı 0'a, standart sapmayı 1'e getirir ve dağılımın şeklini korur. Biyolojik verilerde aykırı değerler hata değil, anlamlı bilgi olarak görüldü.

**Özellik analizi.** ANOVA F-skoru ile sınıfları en iyi ayıran proteinler sıralandı. Korelasyon ısı haritasında birbirine benzer bilgi taşıyan protein grupları görüldü. PCA ile 77 boyut 2 boyuta indirildi. İlk iki bileşen toplam varyansın %42,3'ünü açıklıyordu ve sınıflar kısmen ayrışsa da önemli ölçüde örtüşüyordu.

**Sınıflandırma.** Tabakalı eğitim/test ayırma, GridSearchCV ve 5 katlı çapraz doğrulama ile lojistik regresyon, k-NN, SVM ve Random Forest denendi. Bütün modeller %98'in üzerinde doğruluğa ulaştı. Random Forest test kümesinde %100 doğruluk verdi ama çapraz doğrulamada %98'de kaldı. SVM ise test ve çapraz doğrulama sonuçları birbirine daha tutarlı olduğu için tercih edildi (%99,5, 216 test örneğinde yalnız bir hata).

**Kümeleme.** K-Means, aglomeratif kümeleme ve GMM ile $K=8$ alınarak kümeleme yapıldı. En yüksek kümeleme doğruluğunu GMM verdi, ancak yalnız yaklaşık %31. PCA görselleştirmesinde GMM kümelerinin gerçek sınıflarla örtüşmediği, bazı kümelerin birden fazla sınıf içerdiği ve farklı kümelerde aynı baskın sınıfın çıktığı görüldü (ekrandan, 01:05:00). Sonuç: protein verileri sınıfları ayırmak için güçlü bilgi taşısa da doğal kümeler oluşturmuyordu.

**Hocanın geri bildirimi.** Hoca, sınıf etiketi verilmeden yapılan denetimsiz öğrenmede başarının her zaman daha düşük çıkacağını, bunun bir gerçek olduğunu söyledi. Başarının bu kadar yüksek olduğu bir ortamda özellik azaltmanın (feature reduction) denenmesini önerdi: özellik önem sıralamasını belli bir yerden keserek, örneğin 20 yerine 5 özellikle ne kadar başarı elde edildiğine bakılabilir. Daha az özellikle aynı başarı alınıyorsa fazlasına gerek yoktur.

## 7. Şirket İflas Tahmini

Aradan sonraki ilk sunumda Tayvan'daki şirketlerin iflas tahmini veri seti kullanıldı. 6819 şirket ve 95 finansal özellik vardı. Hedef, şirketin iflas edip etmediğiydi. Veri 1999-2009 dönemini kapsıyordu.

**Dengesizlik.** Eksik veri yoktu ve bütün özellikler sayısaldı, ancak iflas edenler yalnız yaklaşık %3,2'ydi (yaklaşık 30'a 1). Model %97 doğruluk elde edip iflas edenlerin neredeyse hiçbirini bulamayabiliyordu. Bu yüzden F1 ve diğer metrikler kullanıldı.

**Aykırı değerler ve özellikler.** IQR yöntemine göre bazı finansal oranlarda değerlerin %80'inden fazlası aykırı çıkıyordu. İflas zaten uç durumlarda gerçekleştiği için aykırı değerler önemliydi, silinmedi. Bunun yerine bütün modellerden önce StandardScaler uygulandı. Korelasyon ve karşılıklı bilgi birlikte kullanıldı. İflas tek bir nedene değil birkaç nedenin birleşimine bağlı olduğu için MI daha anlamlı görüldü. En belirleyici özellikler borçlanma bağımlılığı, öz kaynak kârlılığı ve net gelirin toplam varlıklara oranı gibi değişkenlerdi. İki yöntemin tutarlı sonuç vermesi güvenilirliği artırdı.

**Dengeleme.** Veri %80 eğitim, %20 test olarak bölündü. Eğitim verisine SMOTE ve ADASYN uygulandı. ADASYN, sınıf sınırına yakın zor örneklere daha fazla ağırlık verir.

**Sınıflandırma sonuçları** (ekrandan, 01:25:00):

| Model | F1 | AUC | Not |
|---|---|---|---|
| Random Forest | 0,462 | 0,931 | iki metrikte de dengeli |
| Gradient Boosting | 0,412 | 0,947 | ayırt etme gücü en yüksek |
| Lojistik Regresyon + SMOTE | 0,310 | 0,924 | recall 0,795, çok yanlış alarm |

Bir iflası gözden kaçırmak, sağlıklı bir şirketi yanlışlıkla işaretlemekten çok daha maliyetlidir. Bu yüzden recall kritiktir. Ancak tek bir "en iyi model" yoktur. Yanlış negatifi en aza indirmek önceliksen recall'u yüksek model, genel denge isteniyorsa Random Forest seçilir. Dengesiz veride ROC-AUC yanıltıcı olabileceği için Precision-Recall eğrisine de bakıldı. Üç modelde de PR eğrisinin düşmesi dengesizliğin modelleri zorladığını gösteriyordu.

**Kümeleme.** 95 özellikle doğrudan kümeleme hem hesap hem görselleştirme açısından zor olduğu için PCA uygulandı: kümeleme için 50, görselleştirme için 2 bileşen. Dirsek yöntemi $K=2$ verdi. DBSCAN üç küme buldu ama şirketlerin yaklaşık %16'sını gürültü olarak işaretledi. Yüksek boyutta uzaklıklar anlamsızlaştığı için zayıf kaldı. Ward bağlantılı hiyerarşik kümeleme, her birleştirme adımında küme içi varyansı en az artıran çifti seçer. İç metriklerde en iyi sonucu bu yöntem verdi (ekrandan, 01:30:00):

- Silhouette (yüksek iyi): Ward 0,945, DBSCAN 0,306, K-Means 0,108.
- Davies-Bouldin (düşük iyi): Ward 0,037, DBSCAN 0,996, K-Means 2,519.
- ARI ve NMI gibi dış metrikler üç yöntemde de sıfıra yakındı.

Silhouette ve Davies-Bouldin gerçek etiket gerektirmez. ARI ve NMI ise tahmin edilen kümelerle gerçek etiketlerin örtüşmesini ölçer.

## 8. Kronik Böbrek Hastalığı

Bu sunumda kronik böbrek hastalığı (CKD) veri seti kullanıldı: 400 satır, 24 özellik ve sınıf değişkeni (250 hasta, 150 sağlıklı). Özellikler arasında kan basıncı, kan üresi, potasyum gibi sayısal ve kategorik değişkenler vardı. 100'lük fark nedeniyle dengesizlik olasılığı göz ardı edilmedi ve doğruluk yerine F-ölçüsü ve AUC kullanıldı.

**Eksik değerler ve sızıntı önleme.** Veri önce eğitim ve test olarak ayrıldı. Eğitimde 823, testte 189 eksik değer vardı. %50 eşiğini aşan sütun olmadığı için hiçbir satır ya da sütun silinmedi. Doldurma stratejisi şöyleydi (ekrandan, 01:35:00):

| Veri tipi | Eğitim seti | Test seti |
|---|---|---|
| Sayısal | sınıf bazlı ortalama | global ortalama |
| Kategorik | sınıf bazlı mod | global mod |
| Bilgi kaynağı | kendi sınıf etiketi | kendi etiketi kullanılmaz |

Testte de sınıf bazlı doldurma yapılsaydı test örneğinin etiketi modele sızmış olurdu. Bu yüzden test seti, eğitimden hesaplanan global istatistiklerle dolduruldu.

**Özellik seçimi ve aykırı değerler.** Karşılıklı bilgi (entropi tabanlı) yalnız eğitim verisinde hesaplandı. En ayırt edici beş özellik hemoglobin, paketlenmiş hücre hacmi (PCV), kırmızı kan hücresi sayısı ve iki laboratuvar değeriydi.
<!-- BELİRSİZ: altyazıda "HEMO, PCV, RBCC, SCV, SG" geçiyor; dördüncüsü büyük olasılıkla serum kreatinin (sc), beşincisi idrar yoğunluğu (sg). -->
Aykırı değerler için çok değişkenli LOF (Local Outlier Factor) kullanıldı. LOF her noktanın yerel yoğunluğunu komşularınınkiyle karşılaştırır. `contamination` parametresi için üç değer denendi ve 16 örnek çıkarıldı. Eğitim satırı 320'den 304'e indi.

**Sınıflandırma.** Random Forest, SVM ve k-NN kullanıldı. Hiperparametreler Pipeline + GridSearchCV ile arandı (ekrandan, 01:40:00):

| Model | Arama uzayı |
|---|---|
| Random Forest | `n_estimators`: [50, 100], `max_depth`: [3, 5, 7], `min_samples_split`: [2, 5], `class_weight` |
| SVM | `C`: [0.1, 1, 10], `gamma`: [scale, auto, 0.01], `kernel`: [rbf, linear], `class_weight` |
| k-NN | `n_neighbors`: [3, 5, 7, 9], `weights`: [uniform, distance], `metric`: [euclidean, manhattan] |

Puanlama metriği `f1_weighted` idi. Pipeline sayesinde StandardScaler her katmanın yalnız eğitim kısmına `fit` edildi. `class_weight='balanced'` azınlık sınıfına daha yüksek ağırlık verir. Öğrencinin anlatımına göre 250 örnekli sınıf 1 ile, 150 örnekli sınıf yaklaşık 1,5 gibi bir katsayıyla ağırlıklandırılarak sınıfların etkisi eşitlenir. Random Forest bütün metriklerde 1,0 verdi. SVM biraz geride, k-NN en geride kaldı.

**Kümeleme.** K-Means, GMM ve aglomeratif kümeleme kullanıldı. Hasta sınıfı sıkı bir küme oluşturduğu için iç içe geçmiş kümelere uygun olan DBSCAN seçilmedi. Dirsek yöntemi $K=2$ verdi. Kümeleri en net ayıran aglomeratif kümeleme oldu.

**Hocanın geri bildirimi.** Sınıflandırma sonuçları mükemmel göründüğü için hoca, silinen 16 aykırı örneği veride bırakarak tekrar denemeyi önerdi. Problemi biraz zorlaştırmak sonucun gerçekçiliğini sınamak için iyi bir yoldur. Öğrenci yalnız 5 özellikle %100 başarı aldığını söyleyince hoca bunun gerçekten çok ayırt edici bir veri seti olduğunu belirtti.

## 9. Glioma Derecesi Sınıflandırması (Klinik ve Genetik Özellikler)

Glioma, beyinde görülen yaygın ve agresif bir tümör türüdür. Dünya Sağlık Örgütü sınıflandırmasında 1'den 4'e kadar dereceler vardır. 2. ve 3. derece düşük dereceli glioma (LGG), 4. derece glioblastoma multiforme (GBM) olarak adlandırılır. Bu projede bir hastanın LGG mi GBM mi olduğu tahmin edildi. Veri The Cancer Genome Atlas'tan alınmış 862 gerçek hasta kaydıydı. Özellikler iki gruptaydı: 7 klinik faktör (yaş, cinsiyet, ırk vb.) ve 20 gen mutasyonu (mutasyonlu / değil). Sınıflar %57 LGG, %42 GBM ile çok dengesiz değildi.

**Ön işleme.**

- Proje adı ve vaka kimliği hedef hakkında bilgi taşımadığı için çıkarıldı.
- Doktorun gen mutasyonlarına bakarak koyduğu birincil tanı (primary diagnosis) sütunu da çıkarıldı. Bu değişken modele cevabı dolaylı olarak verdiği için veri sızıntısı yaratır.
- Yaştaki 5 eksik değer medyanla, cinsiyet (4 eksik) ve ırktaki (22 eksik) eksikler en sık değerle dolduruldu.
- Tanı yaşı "51 yıl 108 gün" gibi bir metin olarak tutuluyordu. Bu, 51,29 gibi ondalıklı bir sayıya çevrildi.
- İkili değişkenler (sınıf, cinsiyet, mutasyonlar) 0/1 ile kodlandı. Dört değer alan ırk değişkeni one-hot encoding ile dört sütuna açıldı.

**Özellik analizi.** Karşılıklı bilgi değişkenlerin hedefle tekli ilişkisine bakar. Random Forest ise ağaçlar sayesinde değişkenleri birlikte değerlendirir. İki yöntem benzer sonuç verdi. MI yaşı biraz daha önemli bulurken Random Forest IDH1 mutasyonunu en üste koydu. Korelasyon matrisinde IDH1 mutasyonu güçlü negatif korelasyonla düşük dereceyi, tanı yaşı ise orta düzeyde pozitif korelasyonla (yaklaşık 0,53) yüksek dereceli tümörü işaret ediyordu. Cinsiyet ve ırkın etkisi neredeyse yoktu. Yaş için IQR (1,5 katsayısıyla) analizinde genel veride aykırı değer çıkmadı. Sınıf bazında bakıldığında ise GBM grubunda 20-30 yaş aralığında aykırı değerler görüldü.

**Sınıflandırma.** Lojistik regresyon, Random Forest ve SVM karşılaştırıldı (ekrandan, 01:55:00):

| Model | Doğruluk | LGG (Pre/Rec/F1) | GBM (Pre/Rec/F1) | Makro / Ağırlıklı ort. |
|---|---|---|---|---|
| Lojistik Regresyon | 0,8613 | 0,91 / 0,84 / 0,88 | 0,80 / 0,89 / 0,84 | 0,86 / 0,87 / 0,86 ; 0,87 / 0,86 / 0,86 |
| Random Forest | 0,8497 | 0,87 / 0,87 / 0,87 | 0,82 / 0,82 / 0,82 | 0,85 / 0,85 / 0,85 ; 0,85 / 0,85 / 0,85 |
| SVM | 0,8439 | 0,90 / 0,82 / 0,86 | 0,78 / 0,88 / 0,83 | 0,84 / 0,85 / 0,84 ; 0,85 / 0,84 / 0,84 |

Tıbbi verilerde hastalığı (burada GBM'i) pozitif sınıf almak daha doğrudur. Recall "gerçekten hasta olanların kaçını yakaladım", precision "hasta dediklerimin kaçı gerçekten hasta" sorusuna cevap verir. Hastalık tahmininde recall daha önemlidir. Lojistik regresyonun karışıklık matrisinde GBM için $TP = 65$, $FN = 8$, $FP = 16$ idi:

- Recall $= 65/(65+8) = 65/73 \approx 0{,}89$
- Precision $= 65/(65+16) = 65/81 \approx 0{,}80$

Bu değerler tablodaki GBM satırıyla tutarlıdır (python ile kontrol edildi). Random Forest'ta yanlış pozitif ve yanlış negatif sayıları eşit olduğu için precision ve recall eşit çıktı. Sınıflar dengeli olduğundan makro ve ağırlıklı ortalamalar birbirine çok yakındır.

**Kümeleme.** İki sınıf olduğu için K-Means'te $K=2$ alındı. K-Means hem doğrulukta hem ARI'de en iyi sonucu verdi (doğruluk yaklaşık %85,5). Aglomeratif kümeleme ve DBSCAN (12 küme) dengesiz küme büyüklükleri ürettiği için doğrulukları ortalama görünse de ARI değerleri düşük kaldı.

**Hocanın geri bildirimi.** Hoca, kümelemede %85 başarıya karşılık sınıflandırmadaki en yüksek doğruluğu sordu. Cevap yaklaşık %86-87 idi. Hoca, K-Means'in sınıflandırmaya bu kadar yakın bir sonuç vermesinin "mucize gibi" olduğunu söyledi. Denetimsiz bir yöntemin denetimli yöntemle neredeyse aynı başarıyı vermesi sorgulanması gereken bir durumdur.

## 10. Gök Cismi Sınıflandırması: Galaksi, Yıldız, Kuasar

Bu sunumda gökbilimcilerin etiketlediği bir gök cismi veri seti kullanıldı. Amaç her cismi galaksi, yıldız ya da kuasar olarak sınıflandırmaktı. 100 bin örnek vardı: yaklaşık 60 bini galaksi, kalanı yıldız ve kuasar. Önemli özellikler şunlardı:

- **Alfa, delta:** cismin gökyüzündeki konumu.
- **u, g, r, i, z:** fotometrik filtrelerden gelen parlaklık değerleri.
- **Redshift (kırmızıya kayma):** cismin uzaklığı ve hızı hakkında bilgi verir.

**Ön işleme.** Eksik veri yoktu. Redshift'te çok sayıda aykırı değer vardı, ancak kuasarlar redshift'te çok farklı değerler aldığı için bu aykırı değerler ayırt edici bilgi taşıyordu ve dokunulmadı.

**Özellik seçimi.** Derste görülen iki yöntem denendi. Fisher skorunda sınıflar arasındaki ortalama farkı varyansların toplamına bölünür ve değer büyükse özellik güçlü sayılır. Entropi yaklaşımında ise özelliğe göre bölünmeden önceki ve sonraki entropi farkı (bilgi kazancı) büyükse özellik önemlidir. İki yöntem de neredeyse aynı sıralamayı verdi. Alfa ve delta en altta kaldığı için çıkarıldı ve 6 özellik kullanıldı.

**Normalizasyon seçimi.** Derste görülen üç yöntem karşılaştırıldı: ondalık ölçekleme, min-max ve Z-skoru. Ondalık ölçeklemenin verimsiz olduğu biliniyordu. Min-max ile Z-skoru küçük bir k-NN deneyiyle karşılaştırıldı ve Z-skoru biraz daha iyi sonuç verdi.

**Sınıflandırma.** Veri %80 eğitim, %20 test (20 bin örnek) olarak ayrıldı. Random Forest %98 doğrulukla en iyi modeldi (ekrandan, 02:05:00):

| Gerçek \ Tahmin | GALAXY | QSO | STAR |
|---|---|---|---|
| GALAXY | 11754 | 115 | 20 |
| QSO | 271 | 3521 | 0 |
| STAR | 1 | 0 | 4318 |

Yıldız sınıfında precision ve recall 1,00 idi. En zayıf nokta, 271 kuasarın galaksi olarak etiketlenmesiydi (QSO recall'u $3521/3792 \approx 0{,}93$). SVM %97, k-NN %94 doğruluk verdi. Ek olarak denenen karar ağacı, kök düğümde redshift için bir eşik değeri buldu. Bu eşiğe göre yıldızlar yaklaşık %99 başarıyla ayrılabiliyordu. Naive Bayes ise başarısız oldu. Olasılıksal dağılımlara dayandığı için azınlık sınıflarının dağılımı galaksiye göre çok küçük kaldığında zorlanıyordu.

**Kümeleme.** K-Means her şeyi galaksi olarak kümeledi. Çünkü veri dengesizdi ve PCA uzayında yıldızlarla galaksiler üst üste biniyordu. Değerlendirmede doğruluk (çoğunluk oylamasıyla eşleştirme) ve Silhouette kullanıldı. Silhouette bir noktanın kendi kümesine olan uzaklığını diğer kümelere olan uzaklığıyla karşılaştırır, $-1$ ile $1$ arasında değer alır ve $1$'e yaklaştıkça kümeler daha iyi ayrışmıştır. GMM, Gauss dağılımlarını temel aldığı için biraz daha iyi sonuç verdi. Bayesian GMM'e küme sayısı verilmez, yalnız en fazla küme sayısı verilir (burada 10). Model gereken sayıyı kendisi bulmaya çalışır. Bu deneyde 3'e inmedi ve galaksiyi dört alt kümeye böldü. Ancak bu dört kümenin çoğunluk etiketi galaksiydi. Bayesian GMM kümeleme yöntemleri arasında en iyi sonucu verdi.

Son olarak yarı denetimli bir yöntem olan Label Spreading denendi. Gerçek hayatta verilerin çoğu etiketsizdir ve yalnız küçük bir kısmı etiketlenebilir. Bu yöntem, örneğin verinin yalnız %5'i etiketliyken, örnekler arasında bir benzerlik grafı kurar ve etiketleri komşuluk ilişkileri üzerinden etiketsiz düğümlere yayar. En yüksek başarıyı bu yöntem verdi, ama etiket kullandığı için diğer kümeleme yöntemleriyle doğrudan karşılaştırılmadı.

**Hocanın geri bildirimi.** Hoca, sınıf sayısından fazla küme üreten bir modelde kümeleri çoğunluk oylamasıyla birleştirme yorumunun doğru olduğunu söyledi. Örneğin 3 sınıf varken model 5 ya da 8 küme üretiyorsa, her küme çoğunluk sınıfına bağlanarak birleştirilebilir.

## 11. Öğrenci Başarı Durumu Tahmini

Bu projede bir öğrencinin kayıt bilgileri ve ilk dönem akademik performansından mezun mu olacağı, okulu mu bırakacağı, yoksa hâlâ kayıtlı mı kalacağı tahmin edildi. Veri setinde 4424 öğrenci ve 36 özellik vardı (demografik bilgiler, kayıt koşulları, akademik performans). Sınıflar dengesizdi: mezun yaklaşık %50, kayıtlı yalnız %18. Bu yüzden temel metrik olarak bütün sınıflara eşit ağırlık veren makro F1 seçildi.

**Yöntem.** Veri önce %70 eğitim, %15 doğrulama, %15 test olarak ayrıldı. Ölçekleme, SMOTE gibi bütün ön işleme adımları yalnız eğitim verisine `fit` edildi. Doğrulama ve test verisi yalnız dönüştürüldü. Model seçimi doğrulama setiyle yapıldı, test seti en sonda yalnız bir kez kullanıldı. Altı ön işleme versiyonu denendi:

- **A:** yalnız ölçekleme ve kategorik kodlama (referans).
- **B:** aykırı değerlere winsorization (uç değerleri alt/üst sınıra çekme).
- **C:** düşük varyanslı özelliklerin çıkarılması.
- **D:** PCA ile boyut azaltma.
- **E:** SMOTE ile sentetik azınlık örnekleri.
- **F:** çoğunluk sınıfını azaltma (undersampling).

E ve F kümelemede kullanılmadı, çünkü yeniden örnekleme denetimli öğrenmeye özgü bir araçtır ve verinin doğal dağılımını bozar.

**EDA bulgusu.** En güçlü sinyaller demografik değil akademikti: özellikle ikinci dönemde onaylanan ders sayısı ve notlar. Harç ödeme durumu da güçlü bir sinyaldi. Enflasyon gibi makroekonomik değişkenlerin katkısı sınırlıydı.

**Sınıflandırma.** Random Forest, SVM ve XGBoost karşılaştırıldı. Test setinde en iyi model XGBoost oldu (doğruluk 0,7922, makro F1 0,7368). Üç modelde de en düşük F1 "kayıtlı" sınıfındaydı. Henüz son durumu belli olmayan bu öğrenciler hem mezun hem terk sınıfıyla örtüşüyordu.

**Dengesizlik stratejileri.** Random Forest üzerinde üç strateji karşılaştırıldı (ekrandan, 02:20:00):

| Strateji | Eğitim boyutu | Kayıtlı F1 | Makro F1 | Doğruluk |
|---|---|---|---|---|
| `class_weight=balanced` | 3.096 | 0,4111 | 0,7004 | 0,7922 |
| SMOTE | 4.638 | 0,4977 | 0,7316 | 0,7997 |
| Alt örnekleme | 1.668 | 0,5762 | 0,7408 | 0,7726 |

Alt örnekleme en yüksek makro F1'i ve kayıtlı F1'i verdi, ama eğitim setinden yaklaşık $3096 - 1668 = 1428$ gerçek mezun kaydı silindi. Bu genelleme kararlılığını azaltabilir. Hangi stratejinin seçileceği uygulamanın neye tolerans gösterdiğine bağlıdır: gerçek veriyi korumak mı, azınlık sınıfını iyileştirmek mi?

**Kümeleme.** Aglomeratif kümeleme, GMM ve K-Means üç versiyon (A, C, D) üzerinde denendi. En iyi sonuç C versiyonunda aglomeratif kümelemeden geldi: ARI 0,1722.
<!-- BELİRSİZ: altyazıda versiyon adı "J" olarak geçiyor; listeye göre büyük olasılıkla C versiyonu (özellik seçimi yapılmış veri). -->
Değer düşük ama beklenen bir sonuçtu. PCA uzayında mezun ve terk grupları kısmen ayrışıyor, kayıtlı öğrenciler ise ikisinin arasında yığılıyordu. Kümeleme yalnız özellik benzerliğine baktığı için bu ayrımı yapısal olarak öğrenemez. PCA sınıflandırma performansını artırmadı.

## 12. Glioma Verisi Üzerinde İkinci Bir Çalışma

İkinci aradan sonraki ilk sunumda yine glioma veri seti kullanıldı (Kaggle'dan 863 örnek, 27 özellik). Hasta kimliği, proje adı ve birincil tanı sütunları çıkarıldı. Eksik değerli az sayıdaki örnek (yaklaşık 10) silindi. Yaş için aykırı değer analizinde aykırı değer çıkmadı. Ekranda özelliklerin hangi sınıfı etkilediğini gösteren bir grafik vardı: pozitif eksende GBM'i, negatif eksende LGG'yi destekleyen özellikler. Yaş, GBM tespitinde en etkili faktörlerden biriydi.

**Sınıflandırma.** k-NN, karar ağacı, Naive Bayes ve derste görülmeyen XGBoost karşılaştırıldı (ekrandan, 02:40:00). Karar ağacı en iyi sonucu verdi. Öğrenci bunu, veri setindeki özelliklerin çoğunun (mutasyonlar, ırk) ikili olmasına bağladı. Hastalık tahmininde ilgilenilen metrik recall'du. Amaç yanlış negatifleri en aza indirmekti ve karar ağacında yanlış negatif sayısı 4'tü. Naive Bayes özellikler arasında bağımsızlık varsayar. Bu, biyolojik verilerde beklenen bir durum değildir. XGBoost'un karar ağacının gerisinde kalmasını öğrenci, örnek ve özellik sayısının az olmasıyla açıkladı. ROC eğrisinde ise en iyi model XGBoost oldu.

**Kümeleme.** İki sınıf olduğu için K-Means'te $K=2$ verildi. K-Means yaklaşık 0,49 ile en iyi sonucu verdi, aglomeratif kümeleme yaklaşık 0,25'te kaldı. DBSCAN, özelliklerin neredeyse hepsi ikili olduğu ve boyut laneti nedeniyle iyi çalışmadı.

## 13. Çelik Levha Hata Türü Sınıflandırması

Bu sunumda çelik levhalardaki hataların türünü bulmaya yönelik bir veri seti kullanıldı. 1941 örnek ve 27 özellik vardı (hatanın x ve y eksenlerindeki en küçük ve en büyük konumu, levha kalınlığı, parlaklık, üretim bandı uzunluğu vb.). Hedef, 7 farklı hata türüydü. Eksik veri yoktu.

**Dengesizlik ve tabakalı ayırma.** "Diğer hatalar" sınıfında örneklerin yaklaşık %35'i, kirlilik sınıfında ise yaklaşık %2'si vardı. Veri %80 eğitim, %20 test olarak rastgele ayrılırsa küçük sınıfın bütün örnekleri eğitim setine gidip testte hiç kalmayabilir. Bu yüzden `stratify` ile tabakalı ayırma kullanıldı: her sınıf eğitim ve test kümelerine aynı oranda dağıtıldı.

**Özellik ve korelasyon analizi.** Karşılıklı bilgi ve Random Forest önem sıralamaları büyük ölçüde örtüştü (levha kalınlığı, üretim bandı genişliği, parlaklık). Korelasyon matrisinde x-en küçük ile x-en büyük ve y-en küçük ile y-en büyük konumları beklendiği gibi çok yüksek pozitif korelasyon gösterdi. İki çelik türü göstergesi arasında ise $-1$'e yakın korelasyon vardı. Bu iki değişken aynı bilginin tersini kodladığı için bu normaldir.

**Aykırı değerler.** IQR yöntemine göre 27 özelliğin 15'inde aykırı değer vardı, Z-skoruyla da aykırı değerler bulundu. Hiçbiri silinmedi. Bu problemde aykırı değer çoğu zaman hatanın kendisidir.

**Sınıflandırma.** Random Forest (yaklaşık 200 ağaç), Gradient Boosting (her adımda önceki hatalarından öğrenen topluluk yöntemi) ve SVM karşılaştırıldı (ekrandan, 02:50:00):

| Model | Test doğruluğu | 5 katlı CV ortalama | CV std |
|---|---|---|---|
| Random Forest | 0,8046 | 0,6136 | 0,0647 |
| Gradient Boosting | 0,8123 | 0,6142 | 0,0685 |
| SVM (RBF) | 0,7635 | 0,6126 | 0,0896 |

Test kümesinde Gradient Boosting en iyi, SVM en düşüktü. Öğrenci SVM'nin bu veride keskin karar sınırları çizemediğini söyledi. 5 katlı çapraz doğrulamada ise üç model neredeyse aynı çıktı.

**Kümeleme.** PCA uzayında veriler çok iç içe geçmişti. Bu, hiçbir kümeleme yönteminin çok başarılı olamayacağını baştan gösteriyordu. Sınıf sayısı bilindiği için K-Means'te doğrudan $K=7$ denebilirdi. Dirsek yöntemi de 7'yi verdi. K-Means'te Silhouette, ARI ve NMI değerleri çok düşük çıktı. Hiyerarşik kümeleme 7 kümeye ulaştığında durduruldu ve o da başarılı olmadı. DBSCAN'de iki parametre (komşuluk yarıçapı ve en az nokta sayısı) verilir ve kümeler otomatik bulunur. 12 küme oluştu ve verinin yaklaşık %40'ı gürültü olarak işaretlendi. Gürültü noktaları hesaba katılmadığı için DBSCAN'in Silhouette skoru diğer iki yöntemden çok daha yüksek çıktı.

**Hocanın geri bildirimi.** Hoca, verinin dengesiz olduğu bilindiği halde modellerin neden yalnız doğrulukla karşılaştırıldığını sordu. Bu durumda karşılaştırmanın F1 skoru üzerinden yapılması daha doğrudur. Hoca ayrıca 7 sınıflı, bir sınıfında yalnız %2 veri bulunan bu problemin zor olduğunu, problem zorlaştıkça beklentinin de düşeceğini ve sonuçların kötü olmadığını belirtti.

> **Hocanın vurgusu:** Dengesiz veride modelleri doğrulukla değil F1 skoruyla karşılaştırın.

## 14. Kalp Yetmezliği Klinik Kayıtları

Son sunum İngilizce yapıldı ve kalp yetmezliği klinik kayıtları veri setini ele aldı. Altyazının bu bölümü büyük ölçüde bozuk olduğu için ayrıntılar sınırlıdır.
<!-- BELİRSİZ: 02:56-03:04 arasındaki altyazı Whisper tarafından bozulmuş; sayısal sonuçların çoğu okunamıyor. -->
Veri setinde 299 hasta vardı ve hedef değişken ölüm olayıydı (yaklaşık 203'e 96). Veri %80-%20 olarak bölündü. Eksik değer, korelasyon ve aykırı değer analizi yapıldı. Serum kreatinin, ejeksiyon fraksiyonu, yaş ve yüksek tansiyon öne çıkan özellikler arasındaydı. Sınıflandırmada lojistik regresyon (ikili sınıflandırma için basit ve yorumlanabilir bir referans), Random Forest (tablo verisinde güçlü, özellik önemi veren karar ağacı topluluğu) ve Gradient Boosting (önceki hataları düzelterek sıralı model kuran topluluk yöntemi) kullanıldı (ekrandan, 03:00:00). Slaytta sınıflandırmanın burada daha iyi çalışmasının beklendiği yazıyordu, çünkü eğitim sırasında gerçek hedef etiketler kullanılır. Kümelemede K-Means, aglomeratif kümeleme ve GMM; değerlendirmede Silhouette, ARI ve NMI kullanıldı. Kümeler sağkalım ve ölüm durumlarıyla tam örtüşmedi: veride bir yapı vardı ama iki grubu ayıracak kadar güçlü değildi.

## 15. Sunumlardan Çıkan Ortak Dersler

On üç sunumun ve hocanın geri bildirimlerinin ortak noktaları şöyle özetlenebilir:

- **Veriyi tanımadan model seçilmez.** Aynı algoritma bir veri setinde çok iyi, diğerinde çok kötü sonuç verebilir (örneğin DBSCAN bazı projelerde iyi çalıştı, sigorta verisinde 411 küme üretti).
- **Aykırı değer her zaman hata değildir.** Medikal, finansal ve endüstriyel verilerde aykırı değer çoğu zaman tam da aranan durumu temsil eder. Silmek yerine kırpma, log dönüşümü ya da standardizasyon düşünülmelidir.
- **Dengesiz veride doğruluk yanıltıcıdır.** Recall, F1, makro F1, ROC-AUC ve PR eğrisi kullanılmalıdır. SMOTE, ADASYN, alt örnekleme ve `class_weight` gibi yöntemler denenebilir. Her birinin bedeli vardır.
- **Veri sızıntısına dikkat.** İmputation, ölçekleme, encoding ve yeniden örnekleme yalnız eğitim verisine `fit` edilmelidir. Hedefle doğrudan ilişkili değişkenler (uzman skoru, doktor tanısı) girdiden çıkarılmalıdır.
- **Kümelemenin başarısı sınıflandırmadan düşük çıkar.** Sınıf sayısı biliniyorsa küme sayısı ona göre seçilir. Fazla küme çıkarsa kümeler çoğunluk oylamasıyla birleştirilir. Etiket varsa kümeleme de F1 ve karışıklık matrisiyle değerlendirilebilir.
- **Az veride çapraz doğrulama, çok yüksek başarıda şüphe.** Sonuç %100 ya da denetimsiz yöntem denetimli kadar başarılıysa problem zorlaştırılarak ya da özellik azaltılarak sınanmalıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): 470 hastanın 400'ü hayatta kalmış, 70'i hayatını kaybetmişse, herkese "hayatta" diyen bir modelin doğruluğu ve ölüm sınıfı için recall'u nedir?

> **Çözüm (derste verilmedi):** Doğruluk $= 400/470 \approx 0{,}851$, yani yaklaşık %85. Model hiçbir ölüm vakasını pozitif tahmin etmediği için ölüm sınıfında $TP = 0$, $FN = 70$ olur ve recall $= 0/(0+70) = 0$. Yüksek doğruluğa rağmen model hiçbir şey öğrenmemiştir (slayttaki %85 değeriyle uyumlu, python ile kontrol edildi).

**Soru 2** (derste sözlü, 00:16:14): Aynı 77 hasta için üç ayrı dosyada klinik, genetik ve protein verisi var. Bunları birleştirerek mi kullandın?

**Cevap:** Öğrenci yalnız protein verisini kullandığını söyledi. Hoca, ortak hasta kimlikleri üzerinden verilerin birleştirilebileceğini ya da her kaynak için ayrı model kurulup tahminlerin çoğunluk oylamasıyla birleştirilebileceğini (ensemble) belirtti. Ayrıca %25 test ayırmak yerine k katlı çapraz doğrulama önerdi.

**Soru 3** (derste sözlü, 00:41:48): Parkinson hastalığının derecesini gösteren UPDRS skorunu girdi olarak kullanmak sakıncalı olmaz mı?

**Cevap:** Olur, çünkü skor sınıf hakkında çok güçlü bilgi taşır ve uzmanın verdiği bir etiket gibidir. Öğrenci bu skoru modellerde kullanmadığını belirtti. Hoca kullanılmamasının doğru olduğunu onayladı.

**Soru 4** (derste sözlü, 00:54:08): Veri setinde iki sınıf varken HDBSCAN ile çok sayıda küme oluşturmak doğru mu? Veri kaç kümeye bölünmeli?

**Cevap:** Hayır. Kümelere etiket atanacağı için veri sınıf sayısı kadar, yani iki kümeye bölünmelidir. Bu açıdan iki küme oluşturan K-Means daha doğru bir yol izlemiştir.

**Soru 5** (derste sözlü, 01:43:19): Sınıflandırmada %100 başarıyı özellik seçimiyle mi, bütün özelliklerle mi elde ettin?

**Cevap:** Özellik sayısı 5'e indirilmişti ve 5 özellikle de %100 başarı alınmıştı. Hoca, sonuçlar bu kadar mükemmelken silinen aykırı örnekleri geri koyarak problemi zorlaştırmayı önerdi.

**Soru 6** (derste sözlü, 01:58:22): K-Means kümelemede %85 başarı elde edildiyse sınıflandırmadaki en yüksek doğruluk kaçtı?

**Cevap:** Yaklaşık %86-87. Hoca, denetimsiz bir yöntemin denetimli yönteme bu kadar yaklaşmasının olağan dışı ("mucize gibi") olduğunu vurguladı.

**Soru 7** (derste sözlü, 02:50:35): Veri dengesizken sınıflandırma modellerini neden yalnız doğrulukla karşılaştırdınız?

**Cevap:** Dengesiz veride karşılaştırma F1 skoru üzerinden yapılmalıdır. Öğrenci F1 değerlerini hesapladığını ama grafiğe koymadığını söyledi ve F1 ile karşılaştırmanın daha doğru olacağını kabul etti.

## Dersin Toparlaması

Bu derste veri madenciliği sürecinin baştan sona uygulaması, öğrencilerin farklı alanlardaki projeleri üzerinden görüldü. Her proje veriyi tanıma, ön işleme, özellik seçimi, sınıflandırma ve kümeleme adımlarını izledi. Sunumlar, derste teorisi anlatılan yöntemlerin (IQR, Z-skoru, normalizasyon yöntemleri, Fisher skoru, entropi, k-NN, karar ağacı, Naive Bayes, K-Means, hiyerarşik kümeleme, DBSCAN) gerçek veride nasıl davrandığını gösterdi. Bunların yanında SMOTE, LOF, XGBoost, HDBSCAN, Bayesian GMM ve Label Spreading gibi derste görülmeyen yöntemler de denendi.

Hocanın geri bildirimleri birkaç ana ilkede toplandı: dengesiz veride doğruluk yerine F1 ve recall gibi metrikleri kullanmak, hedef bilgisini sızdıran değişkenleri ayıklamak, sınıf sayısı belliyse küme sayısını buna göre seçmek, etiket varsa kümelemeyi de sınıflandırma metrikleriyle değerlendirmek, az veride çapraz doğrulama kullanmak ve şüphe uyandıracak kadar yüksek sonuçları problemi zorlaştırarak sınamak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
