# Ders 7 Genişletilmiş Notu: Dönem Projesi Sunumları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı
- 2. Kardiyovasküler Hastalık Tahmini
- 3. Basketbol Oyuncu İstatistikleri
- 4. Felç Tahmini
- 5. Mantar Sınıflandırması
- 6. Telekom Müşteri Kaybı (Churn) Tahmini
- 7. Türkçe Saldırgan Dil Tespiti İçin Veri Artırma
- 8. Spotify Listeleriyle Ülkeler Arası Müzik Benzerliği
- 9. Kalp Yetmezliği Tahmini
- 10. Hibrit Öneri Sistemi
- 11. Öğrenci Performansı Tahmini
- 12. Yüz İfadesinden Duygu Tanıma
- 13. Kalp Hastalığı Teşhisi ve Dengesiz Veri
- 14. Meme Kanseri Tanısı
- 15. Film Yorumlarında Duygu Analizi
- 16. Orman Yangını Tahmini
- Örnek Sorular

## 1. Dersin Yapısı

Bu ders, dönemin son kaydıdır ve tamamen dönem projesi sunumlarına ayrılmıştır; bir önceki derste başlayan sunumlar kaldığı yerden devam eder. Her grup ekranını paylaşıp projesini anlatır, sonra hoca ve diğer öğrenciler soru sorar. Sunumların çoğu aynı veri madenciliği sürecini izler: veri setini tanıma, keşifsel analiz ve görselleştirme, ön işleme (eksik değer, aykırı değer, kategorik kodlama, ölçekleme, sınıf dengesizliğinin giderilmesi), model eğitimi, değerlendirme ölçütleri ve yorum.

Bu notta sunumlar, ders boyunca öğrenilen kavramların uygulamadaki karşılıkları olarak sırayla anlatılır. Grup ve kişi adları verilmez. Hocanın her sunumdan sonra sorduğu sorular ve yaptığı yöntemsel yorumlar, dersin asıl öğretici kısmı olduğu için ayrıca vurgulanır.

## 2. Kardiyovasküler Hastalık Tahmini

### 2.1 Veri seti ve ön işleme

Veri seti yaklaşık 70.000 kayıt ve 13 sütundan oluşur. Hedef özellik `cardio` (1: hasta, 0: hasta değil). Yaş gün cinsinden verilmiştir; kolesterol ve glikoz sayısal ölçülebilecekken üç seviyeye ayrılmış olarak gelir. Betimsel istatistiklerde tansiyon sütunlarında negatif minimum değerler ve aşırı büyük maksimum değerler göze çarpar; bunlar ölçüm ya da giriş hatasıdır.

Ön işleme adımları şunlardır:

- Eksik değer ve tekrarlı kayıt kontrolü: ikisi de yok.
- Yaş günden yıla çevrilip yeni bir sütun (`age_year`) olarak eklendi; gün cinsinden yaş ve kimlik (ID) sütunu atıldı.
- Mantıksal sınırlar belirlenip bu sınırların dışındaki kayıtlar aykırı değer sayıldı: toplam 1388 aykırı değer çıkarıldı, geriye 68.612 kayıt kaldı ($70.000 - 1388 = 68.612$).
- Ölçekleri çok farklı olan boy, kilo, tansiyon ve yaş sütunlarına standartlaştırma (z-skor) uygulandı. Ekrandaki çıktı 68.612 satır × 12 sütundur; sütunlar `gender, height, weight, ap_hi, ap_lo, cholesterol, gluc, smoke, alco, active, cardio, age_year` (ekrandan, 00:05:00).

### 2.2 Görselleştirme

Yaş arttıkça hasta olanların oranı artıyor. Kolesterol ve glikoz seviyesi yükseldikçe hastalık oranı artıyor; verinin çoğunda glikoz normal seviyede. Spor yapanlarda hasta olmayanların sayısı daha fazla. Grubu şaşırtan sonuç şuydu: sigara ve alkol kullananlarda hasta olmayanların sayısı daha fazla görünüyordu. Korelasyon matrisinde hedefle en ilişkili özelliğin yüksek tansiyon olduğu, yüksek ve düşük tansiyonun birbiriyle çok yüksek korelasyonlu olduğu görüldü.

### 2.3 Özellik seçimi ve sınıflandırma

Özellik seçimi için Weka kullanıldı: Information Gain (bilgi kazancı; entropiye dayanarak her özelliğin hedefi ne kadar açıkladığını ölçer), Gain Ratio ve OneRAttributeEval. OneR çıktısındaki ortalama başarı sıralaması şöyledir (ekrandan, 00:10:00):

| Sıra | Öznitelik | Ortalama başarı (merit) |
|---|---|---|
| 1 | ap_hi | 71,445 |
| 2 | ap_lo | 66,135 |
| 3 | cholesterol | 58,934 |
| 4 | weight | 57,613 |
| 5 | age | 56,763 |
| 6 | gluc | 53,269 |
| 7 | active_binarized | 51,434 |
| 8 | height | 50,636 |
| 9 | smoke_binarized | 50,414 |
| 10 | alco_binarized | 50,139 |
| 11 | gender_binarized | 50,03 |

Korelasyon tablosu ve üç yöntemin sonucuna bakılarak cinsiyet, boy, alkol ve sigara sütunları atıldı (`x.drop(['gender','height','alco','smoke'], axis=1, inplace=True)`). Denenen sınıflandırıcılar: Logistic Regression, Decision Tree, Random Forest, SVC, k-NN, XGBoost, Gradient Boosting, LightGBM, AdaBoost ve ExtraTrees (ekrandan, 00:10:00). Doğruluklar özellik seçiminden önce de sonra da çoğunlukla %70-73 arasındaydı; bazı modellerde çok az düşüş, bazılarında çok az artış oldu. Son sonuçlar: Logistic Regression %72,7, SVM %73,4, LightGBM %73,76. F1 skoru (precision ile recall'un harmonik ortalaması) doğruluğa yakın çıktı.

### 2.4 Hocanın değerlendirmesi

Hoca sınıf dağılımını sordu, sonra sigara ve alkolle ilgili şaşırtıcı sonucu yorumladı. Grafikler mutlak sayıyı gösteriyordu; oysa her grubun içinde hasta olanların oranına bakmak gerekir. Oranla bakılsaydı daha net bir sonuç çıkabilirdi. Ama oranla bakılsa bile sonuç farklı çıkabilir, çünkü örneklerin hangi kitleden toplandığı da önemlidir; bu yüzden yalnız grafikten bir ilişki çıkarmak zordur.

> **Hocanın vurgusu:** Kategoriler arasında karşılaştırma yaparken mutlak değere değil, toplam içindeki orana bakılmalıdır.

## 3. Basketbol Oyuncu İstatistikleri

### 3.1 Veri seti ve korelasyon

Veri seti bir sezondaki 716 oyuncu ve 28 sütundan oluşur (ad, takım, pozisyon, yaş ve çeşitli istatistikler). Uzun ve açıklayıcı sütun başlıkları kısaltıldı. Önce basit sorgular yapıldı; örneğin 41'den fazla maç oynamış, maç başına 25'ten fazla sayı, 5'ten fazla asist ve 5'ten fazla ribaund ortalaması olan oyuncular filtrelendi:

```python
data[['FULL NAME', 'PPG', 'APG', 'RPG']][(data['GP'] > 41) & (data['PPG'] > 25) & (data['APG'] > 5) & (data['RPG'] > 5)]
```

Sayı (PPG), asist (APG), ribaund (RPG) ortalamaları ve bu üçünü üretme yeteneğini ölçen çok yönlülük indeksi (VI) arasındaki korelasyon ısı haritası şöyledir (ekrandan, 00:15:00):

| | PPG | APG | RPG | VI |
|---|---|---|---|---|
| PPG | 1 | 0,73 | 0,67 | 0,64 |
| APG | 0,73 | 1 | 0,43 | 0,65 |
| RPG | 0,67 | 0,43 | 1 | 0,6 |
| VI | 0,64 | 0,65 | 0,6 | 1 |

En ilişkili çift sayı ile asisttir (0,73). Asist ile ribaund arasındaki ilişki en zayıftır (0,43); grubun yorumu, boyu uzun oyuncuların ribaund ortalamasının yüksek olması ama daha az top dağıtmasıdır.

### 3.2 Kümeleme ve regresyon

Oyuncular 28 sütuna göre k-means ile $k=5$ kümeye ayrıldı. Tahmin için veri %80 eğitim, %20 test olarak bölündü ve basit doğrusal regresyon kuruldu (ekrandan, 00:20:00):

```python
x_train, x_test, y_train, y_test = train_test_split(data[['PPG']], data[['APG']], test_size=0.2, random_state=2)
linear = LinearRegression()
linear.fit(x_train, y_train)
linear_score = linear.score(x_test, y_test)   # Score: 0.4947593819968187

x_train2, x_test2, y_train2, y_test2 = train_test_split(data[['MPG']], data[['PPG']], test_size=0.2, random_state=2)
linear2 = LinearRegression()
linear2.fit(x_train2, y_train2)
linear2.score(x_test2, y_test2)              # Score: 0.738672950115288
```

Sayıdan asist tahmini 0,49 skor verdi, çünkü bu iki kavram birbirine çok bağlı değildir. Oynanan dakikadan sayı tahmini 0,74 verdi: oyuncu ne kadar çok süre alırsa o kadar çok sayı üretebilir.

> **Ders sonrası not:** `LinearRegression.score` doğruluk yüzdesi değil, belirlilik katsayısı $R^2$'dir. Sunumda bu değerler "%73" gibi doğruluk olarak anıldı; doğrusu $R^2 \approx 0{,}74$ şeklinde okunmasıdır.

Sunumda ayrıca birkaç ölçüte göre puanlanan "en değerli oyuncu" sıralaması, pasta grafiği ve aykırı değerler (savunma katkısı çok düşük ya da yaşı çok yüksek oyuncular) çıkarıldıktan sonra yaş ile savunma katkısı arasındaki negatif ilişki gösterildi.

### 3.3 Hocanın sorusu

**Soru:** Neden yalnız tek bir değişkenle regresyon yaptın, birden çok değişkenle değil? **Cevap (öğrenci):** İki özelliğin birbirini nasıl etkilediğini görmek istedim. **Hocanın yorumu:** Tek değişkenli de olur, ama birkaç değişken kullanılsaydı hem tahmin başarısı hem de değişkenlerin birlikte (kombinasyon) etkisi görülürdü; muhtemelen tahmin oranı da yükselirdi. Toplam sayıyı yalnız süre değil, asist ya da ribaund da etkileyebilir.

## 4. Felç Tahmini

Kaggle'dan alınan veri setinde cinsiyet, yaş, hipertansiyon, kalp hastalığı, evlilik durumu, iş tipi, yaşanan yer tipi, ortalama kan şekeri, BMI ve sigara durumu gibi sütunlar vardır. Korelasyon matrisinde felçle en ilişkili sütunlar yaş, kalp hastalığı ve kan şekeridir. Yaş arttıkça felç oranı artıyor, 40 yaşın altında çok nadir. Hipertansiyonu olanların felç oranı %13, olmayanların %3,9; kalp hastalığı olanlarda %17, olmayanlarda %4,1. Cinsiyete göre hem felçli hem felçsiz grupta kadınlar daha fazla olduğu için kesin yorumdan kaçınıldı.

Ön işleme adımları:

- BMI sütununda 201 eksik (NaN) değer vardı; dağılım sağa çarpık olduğu için medyanla dolduruldu.
- Kategorik sütunlar (evlilik, cinsiyet, yaşanan yer tipi, iş tipi, sigara durumu) label encoding ile sayısallaştırıldı.
- Aykırı değerler tespit edildi ama gerçek veri oldukları için atılmadı.
- ID sütunu atıldı.
- StandardScaler ile her sütunun ortalaması 0, standart sapması 1 yapıldı.
- Sınıflar 249 felçli ve 4861 felçsiz hastadan oluşuyordu (felçli oranı yaklaşık %4,9); SMOTE ile felçli sınıf için sentetik örnek üretilip 4861'e çıkarıldı.

> **Ders sonrası not:** Sunumda StandardScaler'ın değerleri "-1 ile 1 arasına sıkıştırdığı" söylendi. StandardScaler değerleri bir aralığa sıkıştırmaz; ortalamayı 0, standart sapmayı 1 yapar (sunumda bu da söylendi). Belirli bir aralığa sıkıştıran min-max ölçeklemedir.

Modeller Decision Tree, Logistic Regression, Naive Bayes ve SVM idi. En yüksek doğruluk karar ağacında, en düşük Naive Bayes'te çıktı. Precision, recall ve F1 grafiği (ekrandan, 00:25:00) yaklaşık şu değerleri gösteriyordu: recall karar ağacında 0,30, lojistik regresyonda 0,54, Naive Bayes'te 0,48, SVM'de 0,33; precision 0,11-0,15 aralığında, F1 0,17-0,22 aralığında. Karar ağacının doğruluğu en yüksek olsa da hastaları yakalama oranı (recall) düşük olduğu için hastalık testi açısından en başarısız model oldu; lojistik regresyon en yüksek recall'u verdi.

**Soru (hoca):** Kadın-erkek dağılım oranı neydi? **Cevap:** İki kategoride de kadınlar daha fazlaydı. **Hocanın yorumu:** Bu da mutlak değer olduğu için böyle görünüyor; oranla bakılsaydı muhtemelen erkeklerde oran biraz daha yüksek çıkabilirdi.

Hoca son grafik için şunu söyledi: burada doğruluğun hiçbir anlam ifade etmediği, hatta yanlış yönlendirdiği görülüyor; precision, recall gibi metrikler çok daha anlamlı ve recall'a göre lojistik regresyon daha doğru seçim.

> **Hocanın vurgusu:** Dengesiz veride doğruluk yanıltıcıdır; hastalık tespitinde recall'a bakılmalıdır.

## 5. Mantar Sınıflandırması

### 5.1 Eksik değerler ve istatistikler

Veri seti mantarların yenilebilir (edible, e) ya da zehirli (poisonous, p) olmasını kategorik özelliklerle tahmin etmeye yöneliktir. `stalk-root` sütununda soru işaretiyle kodlanmış çok sayıda eksik değer vardı. Bu değerler, sütundaki diğer kategorilerin kullanım frekansına göre ağırlıklandırılmış rastgele seçimle dolduruldu.

Her sütunun en sık değeri, frekansı ve göreli frekansı (`freq / count`) hesaplandı (ekrandan, 00:35:00). Birkaç satır:

| Sütun | En sık değer | Frekans | Göreli frekans |
|---|---|---|---|
| type | e | 4208 | 0,517971 |
| gill-attachment | f | 7914 | 0,974151 |
| veil-type | p | 8124 | 1,0 |
| veil-color | w | 7924 | 0,975382 |
| ring-number | o | 7488 | 0,921713 |

Toplam kayıt 8124'tür; yenilebilir oranı $4208/8124 \approx 0{,}518$, yani sınıflar dengelidir (%51,8 yenilebilir, %48,2 zehirli). Yalnız tek bir değeri olan `veil-type` sütunu (göreli frekans 1,0) bilgi taşımadığı için atıldı; 23 sütundan biri düştü. Ardından ikili özellik kombinasyonlarına göre yenilebilir mantar sayıları ısı haritalarıyla gösterildi; örneğin `veil-color = w` ile `ring-number = o` hücresinde 3488 kayıt vardı (ekrandan, 00:30:00).

### 5.2 Modeller ve sonuçlar

scikit-learn ile k-NN, karar ağacı, rastgele orman, kategorik Naive Bayes, lojistik regresyon, Perceptron ve MLP denendi. Veri X ve y olarak ayrıldı, %70 eğitim, %30 test olarak bölündü; sonuçlar tekrarlanabilsin diye `random_state` sabitlendi. Modellerin çoğu %100'e yakın doğruluk, precision, recall ve F1 verdi; küçük bir karar ağacı bile veriyi öğrenebiliyordu. Kategorik Naive Bayes %80-95 aralığına düştü.

Kümeleme denemesinde iki sınıf olduğu için k-means 2 kümeyle çalıştırıldı, ama verinin boyutu 22 olduğu için çok yakın noktalar uzak görünebiliyordu ve skorlar kötü çıktı. Boyut indirgeme için üç yöntem kullanıldı: PCA ile iki bileşene inmek yine iyi sonuç verdi; LDA etiketleri kullandığı için daha başarılıydı; ki-kare testiyle en ilişkili 3 özelliği seçmek ($k=3$) diğerlerinden daha düşük başarı verdi.

> **Ek bilgi (derste anlatılmadı):** PCA etiketleri kullanmadan varyansı en çok koruyan yönleri bulur; LDA ise sınıflar arası ayrımı en çoğa çıkaran yönleri arar. Bu yüzden etiketli sınıflandırma problemlerinde LDA genellikle daha ayırt edici bileşenler verir.

**Soru (hoca):** Mantarların ne kadarı yenilebiliyordu? **Cevap:** Yaklaşık %51'i. **Soru (hoca):** Bu kadar yüksek başarıyı neye bağlıyorsunuz? **Cevap:** Verinin küçük ve kategorik olmasına; sürekli değerler olsaydı uzaklıklar yüzünden hata daha fazla olabilirdi. **Hocanın yorumu:** Özellikle biyolojik ya da fiziksel olgularda, doğada gözlenen şeylerin modellemesinde başarı çok yüksek olabilir ve bu normaldir, çünkü fiziksel olgulardaki ayrışmalar daha belirgindir. İnsanlarla ilgili modellemelerde, örneğin müşteri sadakati tahmininde, bu kadar başarı genellikle elde edilmez.

## 6. Telekom Müşteri Kaybı (Churn) Tahmini

Bir telekomünikasyon şirketinin hangi abonelerinin başka sağlayıcıya geçeceğini (cayacağını) tahmin etmek amaçlanır. Mevcut aboneyi tutmak yeni abone kazanmaktan ucuz olduğu için caymaya meyilli müşterileri önceden bulmak değerlidir. Veri seti 7043 müşteri ve 21 sütundan oluşur (cinsiyet, partner, bakmakla yükümlü kişi, telefon hizmeti, aylık ve toplam ödeme, sözleşme tipi, ödeme yöntemi, teknik destek, çevrimiçi güvenlik gibi hizmetler). Son sütun `Churn` (yes/no) hedeftir.

Keşifsel analizde cinsiyet dağılımı yaklaşık eşitti; abonelerin yaklaşık %26'sı caymıştı. Caymış müşterilerin büyük kısmı sözleşme imzalamamış, aydan aya ödeme yapan müşterilerdi; elektronik çekle ödeyenler ve teknik destek almayanlar caymaya daha yatkın görünüyordu. Çevrimiçi güvenlik, çevrimiçi yedekleme gibi hizmetleri alanlar genelde caymıyordu.

Ön işleme adımları:

- Toplam ödeme sütununda 11 eksik değer vardı; az olduğu için bu kayıtlar atıldı.
- Yes/no gibi ikili kategoriler 0-1'e dönüştürüldü.
- Kalan müşteriler çoğunlukta olduğu için model önyargılı davranıyordu. Rastgele alt örnekleme yapıldı: "yes" sınıfında 1869 müşteri vardı, "no" sınıfından da rastgele 1869 müşteri seçilip iki sınıf eşitlendi ($1869/7043 \approx 0{,}265$, yani azınlık oranı yaklaşık %26,5).
- Veri %70 eğitim, %30 test olarak bölündü; `stratify` parametresi iki sınıfın oranını eğitim ve test kümesinde korudu.
- Normalizasyon uygulandı.

Decision Tree, Random Forest, AdaBoost, Voting Classifier, k-NN, Logistic Regression ve Perceptron denendi. Alt örnekleme yapılmadan doğruluk yüksekti ama recall ve precision çok düşüktü; dengelemeden sonra modeller doğruluk, precision ve recall'da %70 civarına geldi. Perceptron'un recall'u düşük kaldı.

**Soru (hoca):** Yalnız rastgele alt örnekleme mi yaptın; aşırı örnekleme ya da SMOTE denedin mi? **Cevap:** Denemedim, sonuçlar kabul edilebilir olduğu için gerek görmedim. **Hocanın yorumu:** Sorun değil, bu yeterli; ama belki sonuç değişmese de karşılaştırmak, en azından görmek açısından fayda sağlar.

## 7. Türkçe Saldırgan Dil Tespiti İçin Veri Artırma

### 7.1 Problem

Literatürde paylaşılan Türkçe saldırgan dil (nefret söylemi, hakaret) veri setleri incelendiğinde hem dengesiz hem de yeterli büyüklükte olmadıkları görüldü. Dengesizlik, saldırgan örnekleri yakalayamayan ve belirli gruplara karşı yanlı (biased) modellerin eğitilmesine yol açıyordu. Temel alınan yayımlanmış veri setinde saldırgan olmayan örneklerin oranı neredeyse %70 idi.

### 7.2 Denenen veri artırma yöntemleri

- Klasik yöntemler (rastgele silme ve ekleme, eş anlamlı kelime değiştirme, makine çevirisi): bağlamı artırmayıp yalnız biçimi değiştirdikleri için bu görev için uygun değildi.
- SMOTE ve grubun SMOTE'u istenen etiket ve oranda örnek üretecek şekilde genişlettiği melez bir varyantı: belirgin bir gelişme sağlamadı; ya hiç değiştirmedi, ya çok az ya da kötü yönde değiştirdi.
- 630.000 parafraz çifti üzerinde eğitilmiş çok görevli bir mT5 parafraz modeliyle tweet parafrazları üretmek: az veri varken işe yaradı, çok veride yaramadı. Grubun yorumu: bir noktadan sonra sentetik veri eklemek fayda vermiyor, ama orijinal veri eklemek işe yarayabiliyor.

### 7.3 Önerilen yöntem

Doğrudan hakaret kelimeleriyle tweet çekmek işe yaramadı; gelen paylaşımların çoğu mizah, haber ya da başkasının sözünü aktarma içeriyordu, hafif tehdit kelimeleriyle aramak şiir bile getirebiliyordu. Bu yüzden bu paylaşımları otomatik olarak saldırgan diye etiketlemek yanlış olurdu.

Grubun fikri şudur: hedefe yönelik saldırgan bir cümlede hedefi gösteren bir nesne ve ona yönelen bir fiil mutlaka geçer. Slayttaki sorgu formülü (ekrandan, 00:50:00):

$$query = swear + entity \begin{cases} suffix_{singular}(entity) \\ suffix_{plural}(entity) \end{cases}$$

Yani küfür ya da tehdit fiili, bir varlığın (kişi grubu, takım taraftarı vb.) tekil ya da çoğul ekli biçimiyle, doğrudan nesne olarak birlikte aranır. Bu sorgularla gelen paylaşımların büyük çoğunluğunun gerçekten saldırgan olduğu görüldü. Yaklaşık 13.000 yeni gerçek paylaşım çekildi; diğer veri setlerinden yalnız saldırgan örnekler alındı. Sonuçta yaklaşık 50.000'e yakın, saldırgan ve saldırgan olmayan oranı yaklaşık %50'ye dengelenmiş bir veri seti yayımlandı. Eklenen verinin tamamı sentetik değil, doğal kullanımdan gelen gerçek veridir.

### 7.4 Ön işleme ve normalizasyon

Temizlemeden önce ve sonra kelime sayısı, noktalama, hashtag ve karakter uzunluğu dağılımlarında büyük değişim olmadı. Normalizasyondan önce en sık kelime ikililerinde ve üçlülerinde kullanıcı adları (`@user`) öne çıkıyordu; normalizasyondan sonra bunlar temizlendi. Türkçe karakter kullanılmadan yazılmış metinler, bir Türkçe doğal dil işleme kütüphanesinin normalizasyon servisiyle düzgün Türkçeye çevrildi.

### 7.5 Modeller ve sonuçlar

Word2Vec kelime temsilleri eğitildi; ayrıca bir Türkçe sözlükteki yaklaşık 60.000 kelimenin her biri için birkaç tweet çekilerek daha büyük bir Word2Vec modeli eğitildi. Word2Vec her kelimeye tek bir vektör verdiği için çok anlamlı kelimelerde ve ironi içeren metinlerde diğer anlamları kaçırır; bu yüzden bağlamsal temsil üreten BERT ile karşılaştırıldı. Sınıflandırıcı olarak SVM ve BERT üzerinde CNN-BiLSTM kullanıldı: CNN BERT çıktısındaki özellikleri süzer, BiLSTM bunları sıralı (sequential) olarak işler.

Bu görevde recall çok önemlidir, çünkü saldırgan örneği yakalamak ile yakalayamamak eşit ağırlıkta değildir. Slayttaki sonuç tablosunun normalizasyonsuz kısmı (ekrandan, 00:55:00); Test A temel veri setinin test kümesi, Test B buna yeni veri setinden rastgele örnekler eklenmiş test kümesidir; "Recall" yalnız saldırgan sınıfın recall'u, "Recall_avg" iki sınıfın makro ortalama recall'u, "F1_avg" makro ortalama F1'dir:

| Model (Test A, normalizasyonsuz) | Temel veri: Recall | Recall_avg | F1_avg | Yeni veri: Recall | Recall_avg | F1_avg |
|---|---|---|---|---|---|---|
| Word2Vec-SVM | 20,39 | 59,80 | 61,72 | 33,94 | 64,59 | 67,14 |
| Word2Vec_large-SVM | 23,04 | 60,88 | 63,21 | 38,97 | 66,71 | 69,22 |
| BERT-SVM | 44,83 | 70,99 | 74,74 | 57,96 | 75,37 | 76,71 |
| BERT-CNN-BiLSTM | 68,85 | 81,05 | 81,59 | 86,31 | 83,80 | 77,22 |

| Model (Test B, normalizasyonsuz) | Temel veri: Recall | Recall_avg | F1_avg | Yeni veri: Recall | Recall_avg | F1_avg |
|---|---|---|---|---|---|---|
| Word2Vec-SVM | 69,81 | 84,60 | 84,28 | 81,86 | 88,66 | 88,62 |
| Word2Vec_large-SVM | 75,20 | 87,11 | 86,95 | 84,21 | 89,54 | 89,52 |
| BERT-SVM | 77,40 | 87,46 | 87,35 | 87,61 | 90,25 | 90,25 |
| BERT-CNN-BiLSTM | 91,12 | 92,22 | 92,23 | 96,47 | 88,88 | 88,80 |

BERT-CNN-BiLSTM'de yeni veri setiyle eğitince saldırgan sınıfın recall'u Test A'da 68,85'ten 86,31'e (yaklaşık 17 puan), Test B'de 96,47'ye çıktı. Normalizasyon BERT için belirgin fayda sağlamadı, çünkü BERT bilinmeyen kelimeleri kendi alt kelime ve bilinmeyen (unknown) tokenleriyle zaten işleyebiliyor. Word2Vec için ise normalizasyon sonucu artırdı: Word2Vec tamamen kelime istatistiğine ve tek bir anlama dayandığı için kelime düzeltilince vektörü de düzeliyor.

### 7.6 Soru-cevap

**Soru (hoca):** Kısaltmaların (abbreviation) ve onların her türlü yazım varyasyonunun etkisini gözlemleyebiliyor musunuz, model bunları yakalayabiliyor mu? **Cevap:** Bunun için ayrı bir çalışma yapılmadı. Kısaltmalar büyük bir Türkçe derlemle eğitilmiş BERT'in sözlüğünde bulunabilir; anlamsal olarak komşu kelimelerden temsil değiştiği için muhtemelen yakalanıyor, ama ancak maskeleyip sonuçlara bakarak kesin söylenebilir. Kullanılan normalizasyon bazı kısaltmaları açtığı için istatistiksel modellerde daha büyük iyileşme görüldü. **Hocanın önerisi:** Küfür kelimelerinin kısaltma varyasyonları veri artırma kısmında da türetilebilir; varlıklara (entity) yönelen noktalarda bunları ayrıca eklemek etkiyi artırabilir.

## 8. Spotify Listeleriyle Ülkeler Arası Müzik Benzerliği

Spotify'ın ülkelere özel günlük Top 200 listeleri kullanılarak ülkelerin müzik zevklerinin zamanla birbirine yaklaşıp yaklaşmadığı, komşu ya da aynı dili konuşan ülkelerin daha benzer olup olmadığı araştırıldı. Kaggle'dan alınan veri setinde pozisyon, şarkı adı, sanatçı, dinlenme sayısı, bağlantı, tarih ve bölge vardır; yalnız şarkı adı, tarih ve bölge kullanıldı.

Yöntem şöyledir: kullanıcı iki ülke kodu girer; her tarih için iki ülkenin listesindeki ortak (aynı) şarkı sayısı benzerlik değeri olarak hesaplanır. Bu tarih-benzerlik noktalarına doğrusal regresyon uygulanır ve girilen bir tarih için tahmin bu doğru üzerinden yapılır (ekrandan, 01:10:00). Örneğin komşu ve aynı dili konuşan iki Güney Amerika ülkesinin benzerlik skoru 152, birbirine uzak ve farklı dil konuşan iki ülkenin skoru 29 bulundu; aynı dili konuşmayan ama komşu iki İber ülkesinin benzerliği, bunlardan biriyle uzak bir ülke arasındakinden yüksekti. Model başarısı seçilen ülke çiftine ve noktaların dağınıklığına göre değişiyordu.

**Soru (hoca):** Başarıyı nasıl ölçüyorsunuz? **Cevap:** Doğrudan regresyon skoruyla. **Soru (hoca):** Benzerliği nasıl hesaplıyorsunuz; noktalar ülkeleri mi temsil ediyor? **Cevap:** Noktalar ülkeleri değil, her tarihteki iki ülke arasındaki aynı şarkı sayısını (oran değil, sayı) temsil ediyor; her ülke çifti için ayrı model kuruluyor. **Hocanın yorumu:** Model üretmek yerine iki liste arasında doğrudan kosinüs, Öklid ya da başka bir benzerlik ölçüsü de kullanılabilirdi. Bu yaklaşımda da sorun yok; eğim zamana göre değişim hakkında bir fikir veriyor.

## 9. Kalp Yetmezliği Tahmini

### 9.1 Veri seti ve keşifsel analiz

Bir makaleden alınan veri seti 40 yaş üstü 299 hastanın 13 sütununu içerir; hedef `DEATH_EVENT` (hasta takip süresinde öldü mü). Diğer özellikler yaş, anemi, diyabet, kreatinin, yüksek tansiyon, ejeksiyon fraksiyonu, serum kreatinin, serum sodyum, cinsiyet, sigara ve takip süresidir (time). Sınıf dağılımı yaklaşık %67 (yaşadı) ve %32 (öldü) idi; grup bunu kabul edilebilir bir denge saydı.

Ejeksiyon fraksiyonu, serum kreatinin ve serum sodyum histogramlarında (ekrandan, 01:15:00) serum kreatinin sağa çarpık, serum sodyum sola çarpık görünüyordu. Bazı sütunlar 0-800.000 arasında, bazıları 0-10 arasında değiştiği için normalizasyonun gerekli olduğu sonucuna varıldı. Diyabeti olan ve olmayanlarda ölüm oranı neredeyse aynıydı (yaklaşık %31-32); anemide yaklaşık %27'den %36'ya, yüksek tansiyonda yaklaşık %30'dan %38'e fark vardı. Sigara ve cinsiyetin ölümle ilişkisi görülmedi. Serum kreatininde çok sayıda aykırı değer vardı.

### 9.2 Ön işleme ve deneyler

Ön işleme üç parçadan oluştu: özellik seçimi, normalizasyon ve aykırı değer yumuşatma. Aykırı değerler önce NaN yapıldı, sonra aynı sütunun ortalamasıyla dolduruldu (medyan da kullanılabilirdi). Özellik seçimi bütün deneylerde vardı, çünkü özellik seçimi olmadan başarı çok düşüktü; aynı veri setini kullanan makaleler de yalnız üç özellik kullanmıştı ve scikit-learn'ün `SelectKBest` fonksiyonu da aynı üç özelliği öneriyordu: ejection fraction, serum creatinine ve time.

Deneyler (ekrandan, 01:20:00):

- 1. Ön işleme yok (yalnız özellik seçimi)
- 2. Aykırı değer yumuşatma ve normalizasyon
- 3. k-katlı çapraz doğrulama, aykırı değer yumuşatma ve normalizasyon

Modeller: lojistik regresyon, SVM, k-NN, karar ağacı, rastgele orman ve Gradient Boosting. İlk deneyde doğruluk, recall ve F1'de Gradient Boosting öndeydi; precision'da karar ağacı ve SVM yüksekti. Ön işlemeyle Gradient Boosting yaklaşık %93'ten %95'e, k-NN %92'ye çıktı. Çapraz doğrulama eklenince Random Forest'ın değerleri yükseldi ve recall'da Gradient Boosting'i geçti. Bu problemde hastayı kaçırmamak en önemli olduğu için recall'a göre Random Forest önerildi.

### 9.3 Soru-cevap

**Soru (hoca):** Verinin dengeli olduğu varsayımını test ettiniz mi, sonucu etkiledi mi? **Cevap:** Aşırı örnekleme denenmedi; ölüm oranlarının zaten düşük olacağı düşünülerek doğal oran kullanıldı. **Hocanın yorumu:** Çok fazla değişiklik olmayacaktı muhtemelen, yalnız merak ettim. Bu problem için recall daha önemli; Gradient Boosting'in doğruluğu daha yüksek olsa da kritik olan recall'dur.

**Soru (hoca):** Random Forest neden çapraz doğrulamayla daha iyi çalışmış olabilir? **Cevap:** Öğrenci bir fikri olmadığını söyledi. **Hocanın açıklaması:** Veri küçük olduğu için tek bir örneklemde bazı sınıflara karşı yanlılık oluşmuş olabilir; örneğin bazı örneklemlerde hasta olmayanlar daha çok denk geliyordur. Çapraz doğrulama farklı örneklemlerin ortalamasını aldığı için bu yanlılığı dengelemiş olabilir.

## 10. Hibrit Öneri Sistemi

### 10.1 Amaç ve veri

Büyük şirketler öneri için tek bir algoritma yerine birkaç algoritmanın birleşimini kullanır. Bu projede üç algoritmalı hibrit bir öneri sistemi tasarlandı: Apache Mahout (Java) ve Apache Spark, Hadoop dağıtık sistemi üzerinde birlikte çalışabildiği için seçildi. Veri seti GroupLens'in MovieLens film veri setidir. Algoritmalara verilen yapı kullanıcı-öğe (user-item) matrisidir: her satır bir kullanıcı, her sütun bir film, hücreler puandır. Algoritmalar hem açık (explicit) puanlarla (örneğin 0-5) hem de örtük (implicit) ikili geri bildirimle (izledi/izlemedi, 1-0) çalışabilir; çoğu kullanıcı izlediği filme puan vermediği için örtük geri bildirim önemlidir.

Ön işlemede film meta verisinde başlık ile çıkış yılı ayrıldı; tür (genre) bilgisi metinden listeye çevrildi ve her türün bir sütun olduğu, hücrelerin 0-1 olduğu ayrı bir tablo oluşturuldu. Türler arasında en çok drama vardı; son 20 yılda film üretimi belirgin şekilde artmıştı.

### 10.2 Kullanıcı tabanlı ve öğe tabanlı işbirlikçi filtreleme

Komşuluk tabanlı işbirlikçi filtreleme, benzer kullanıcıların benzer puanlama davranışı gösterdiği ve benzer ürünlerin benzer puanlar aldığı fikrine dayanır. İki türü vardır:

- Kullanıcı tabanlı (user-based): bir kullanıcı için bir ürünün öneri puanı, benzer kullanıcıların o ürüne verdiği puanlardan hesaplanır.
  - Avantaj: komşuluk büyüdükçe performans biraz artar, uygulaması kolaydır.
  - Dezavantajlar: ürünleri değerlendiren kişilerin oranı düşüktür (bir ürünü alan binlerce kişiden ancak küçük bir kısmı puan verir); yeni kullanıcı hakkında karşılaştırma için çok az bilgi vardır; kullanıcı sayısı arttıkça en yakın komşuyu bulmanın maliyeti çok yükselir.
- Öğe tabanlı (item-based): bir öğenin puanı, benzer öğelerin o kullanıcı tarafından nasıl puanlandığına göre tahmin edilir (ekrandan, 01:35:00).
  - Avantajlar: öneriyi kullanıcıya açıklamak çok daha kolaydır (örneğin bir yemek uygulamasında "bu ürünle birlikte en çok tercih edilen içecekler"); slayta göre öğe tabanlı önericiler kullanıcı tabanlılardan belirgin şekilde daha iyi çalışır.
  - Dezavantaj: daha önce hiç değerlendirilmemiş bir öğeyi yalnız birlikte alındığı için önerebilir.

### 10.3 ALS ve RMSE

Üçüncü algoritma matris ayrıştırma (matrix factorization) tabanlı Alternating Least Squares (ALS) idi. Kullanıcı ve öğe tabanlı yöntemler seyrek matrislerde iyi çalışmayabilir ve popülerlik yanlılığı (popularity bias) taşır: çok bilinen ürünleri önerme eğilimindedirler. ALS çok bilinmeyen filmleri de önerebilir. ALS, $m \times n$ boyutlu kullanıcı-öğe matrisini $m \times k$ ve $k \times n$ boyutlu iki gizil faktör (latent factor) matrisine ayırır; $k$ bir hiperparametredir.

Algoritmalar RMSE (kök ortalama kare hata) ile karşılaştırıldı; RMSE, tahmin edilen puanların gerçek puanlara ne kadar yakın olduğunu gösterir. Mahout ve Spark'ın kendi RMSE değerlendiricileri kullanıldı; kullanıcı ve öğe tabanlı yöntemlerde RMSE 1'e yakın çıktı, ALS daha iyiydi. Grup, verinin yapay ve yoğun olması nedeniyle bütün algoritmaların iyi sonuç verdiğini, Netflix gibi çok seyrek verilerde kullanıcı ve öğe tabanlı yöntemlerin iyi çalışmayabileceğini belirtti.

> **Ek bilgi (derste anlatılmadı):** RMSE formülü sunumda slaytta gösterildi ama karelere girmedi. Genel tanımı $\mathrm{RMSE} = \sqrt{\frac{1}{N}\sum_{(u,i)} (r_{ui} - \hat{r}_{ui})^2}$ biçimindedir; $r_{ui}$ kullanıcı $u$'nun öğe $i$'ye verdiği gerçek puan, $\hat{r}_{ui}$ tahmin edilen puandır.

<!-- BELİRSİZ: Slayttaki RMSE formülü ve tam RMSE değerleri karelerde görünmüyor; altyazıda yalnız "user-based için bir, item-based için de bire yakın" deniyor. -->

Gelecek çalışma olarak bir makaleden derin sinir ağı tabanlı Neural Collaborative Filtering eklenmek istendi (ekrandan, 01:40:00): kullanıcı ve öğe birer one-hot vektörle gösterilir; bir kolda MF kullanıcı ve öğe vektörlerinin eleman eleman çarpımı (GMF katmanı), diğer kolda MLP kullanıcı ve öğe vektörlerinin birleştirilip (concatenation) ReLU'lu MLP katmanlarından geçirilmesi vardır; iki kolun çıktısı birleştirilip NeuMF katmanında sigmoid ile skor $\hat{y}_{ui}$ üretilir ve hedef $y_{ui}$ ile log loss üzerinden eğitilir.

Arayüzde aynı kullanıcı için üç algoritmanın önerileri karşılaştırıldı: kullanıcı ağırlıklı olarak drama ve komedi izlemişken kullanıcı tabanlı yöntem suç ve macera ağırlıklı öneriler verdi; öğe tabanlı yöntem drama ve komedi önerdi; ALS drama ve komedinin yanında farklı türlerden (aksiyon) de önerdi.

### 10.4 Soru-cevap

**Soru (hoca):** Öğe tabanlı yöntem neden genellikle kullanıcı tabanlıdan iyi çalışır? **Cevap:** İki kullanıcı benzer görünse de aynı türden izlemiş olmayabilir; öğe tabanlı yöntem izlenen öğeye benzer öğe önerdiği için daha tutarlıdır. Bir öğrenci de kullanıcıların zevklerinin değişebildiğini ve öğe sayısının genelde daha az olduğunu ekledi. **Hocanın özeti:** Kullanıcılar daha tutarsızdır; zevkleri ve karakterleri değişebilir. Öğeler daha tutarlı olduğu için öğe tabanlı yöntem daha iyi çalışır.

Hoca hangi aracı kullandıklarını da sordu: kullanıcı ve öğe tabanlı yöntemler Mahout'ta, Mahout'ta olmadığı için ALS PySpark'ta uygulandı. Hoca Mahout ve Hadoop kurulumunun zor olduğunu, hazır bir Docker imajı kullanmayı önerdi.

## 11. Öğrenci Performansı Tahmini

Veri setinde öğrencilerin cinsiyeti, demografik grubu (A-E), ebeveyn eğitim düzeyi, öğle yemeği türü (ücretsiz/indirimli ya da standart) ve sınava hazırlık kursunu tamamlayıp tamamlamadığı ile matematik, okuma ve yazma skorları vardır. Eksik değer yoktu. Matematik skoru hedef olarak ayrıldı; skorlar harf aralıklarına bölündü ve 50'nin altı kaldı, üstü geçti olarak etiketlendi. Ortalaması en düşük ders matematikti; matematikte 0 alan varken diğer derslerde minimum daha yüksekti. Veri %90 eğitim, %10 test olarak ayrıldı.

Cinsiyete göre geçme-kalma grafiklerinde (ekrandan, 01:50:00) matematikte erkeklerin, okuma ve yazma katılınca genel skorda kızların daha başarılı olduğu görüldü. E grubu en başarılı, A grubu en başarısız demografik gruptu; sınava hazırlık kursunu tamamlayanlar çok daha başarılıydı. Matematik skoru için doğrusal regresyon kuruldu ve yaklaşık 0,87 skor bulundu.

**Soru (hoca):** Regresyonda matematik skoruna en çok etki eden faktörler nelerdi? **Cevap:** Hazırlık kursu ve demografik grup. **Soru (hoca):** Demografik gruplarda hangi özellikler var, daha zengin mi? **Cevap:** Veri setinde açıklanmamış, muhtemelen etik nedenlerle. **Soru (hoca):** Öğle yemeği grafiğinde neden fark var? **Cevap:** Ücretsiz ya da indirimli yemek alan, yani sosyoekonomik olarak daha alt düzeydeki öğrenciler daha başarısız görünüyor. Hoca önce grafiği ters okuduğunu, oransal bakınca standart yemek alanların (daha iyi durumdakilerin) daha başarılı olduğunun görüldüğünü belirtti.

## 12. Yüz İfadesinden Duygu Tanıma

FER-2013 veri setinde yaklaşık 35.000 etiketli yüz görüntüsü vardır (yaklaşık 28.000 eğitim, 7.000 test); görüntüler 48×48 ve gri tonludur. Yedi sınıf vardır: kızgın, iğrenmiş, korkmuş, mutlu, nötr, üzgün ve şaşkın. Eğitim ve test dağılımları birbirine benzer ama sınıflar dengesizdir; özellikle "iğrenmiş" (disgust) sınıfı çok azdır ve model onu neredeyse hiç bulamıyor.

Veri üreteçlerinde (generator) piksel değerleri 0-255'ten 0-1'e ölçeklendi, yatay ve dikey kaydırma ile yatay çevirme uygulandı, eğitim verisinin %20'si doğrulama kümesi olarak ayrıldı (yaklaşık 22-23 bin eğitim, 5.700 doğrulama). Sınıf modu kategorik, renk modu gri tonlu, hedef boyut 48×48, batch size 32 idi.

Üç model denendi:

- Kendi CNN modeli: iki evrişim (convolution) katmanından sonra max pooling, bu yapı farklı filtre sayılarıyla üç kez tekrarlandı; çıkışta 7 sınıf. Adam optimizer ile 50 epoch; doğrulamada ve testte yaklaşık %66. Eğitim başarısı daha yüksekti, yani biraz aşırı öğrenme vardı; erken durdurma (early stopping) ya da düzenlileştirme uygulanabilirdi. En iyi tanınan sınıf "mutlu" idi; model mutluyu en çok nötrle karıştırıyordu.
- ResNet50 (önceden eğitilmiş): katmanlar dondurulmadan (trainable = True) ince ayar yapıldı, üstüne katmanlar eklendi, aşırı öğrenmeye karşı düzenlileştirici kullanıldı; yaklaşık %59.
- VGG tabanlı model: önce katmanlar dondurulunca iyi çalışmadı, sonra eğitilebilir yapılınca daha iyi sonuç verdi; doğrulamada yaklaşık %63.

Colab defterindeki tahmin fonksiyonu tek bir test görüntüsünü modele uygun biçime getirip en yüksek olasılıklı sınıfın adını döndürüyordu (ekrandan, 02:00:00):

```python
def prediction_on_test_image(model, test_img):
    dictionary = train_generator.class_indices
    test_img = np.expand_dims(test_img, axis=0)
    test_img = test_img.reshape(1,48,48,1)
    result = model.predict(test_img)
    result = list(result[0])
    img_index = result.index(max(result))
    key = [key for key,value in dictionary.items() if value==img_index]
    return key[0]
```

**Soru (hoca):** Bu modellerden sizce en uygunu hangisiydi? **Cevap:** Denenenler içinde kendi CNN modeli en iyisiydi; sonradan denenen yüz için önceden eğitilmiş bir VGG modeli (yaklaşık %68) gerçek zamanlı kullanımda kızgın ve korkmuş gibi sınıfları da bulabiliyordu. **Hocanın yorumu:** Ara duyguları tespit etmek daha zordur; ayrıca az sayıda oldukları için modelin onları öğrenmesi de zorlaşır. Genel olarak sonuçlar fena değil.

## 13. Kalp Hastalığı Teşhisi ve Dengesiz Veri

Kaggle'dan alınan veri setinde 18 özellik ve evet/hayır biçiminde bir kalp hastalığı etiketi vardır. Sigara içenlerde kalp hastalığı oranı yaklaşık iki kat yüksekti. Hastalığı olmayanlar olanlardan 9-10 kat fazlaydı; bu dengesizlik modellerin başarısını ciddi şekilde etkiliyordu.

Rastgele alt örnekleme uygulandı: hastalığı olmayanların sayısı olanlarla eşitlendi. SMOTE da denendi ama daha iyi sonuç vermedi ve testler çok daha uzun sürdü. Veri ayrıklaştırma (binning) ile sayısal sütunlar aralıklara bölünüp kategorik hale getirildi, sonra bütün kategorik veriler sayısallaştırıldı.

Alt örneklemenin eğitim ve test kümeleri ayrıldıktan sonra yapılması çok önemlidir: önce ayrım yapılır ki test kümesi doğal dağılımda kalsın ve test sonucu yanıltıcı olmasın. Alt örneklemeden önce Naive Bayes hastaların yaklaşık %40'ını bulabiliyordu, sonra %70'ini bulabildi. Satırlara göre normalize edilmiş karışıklık matrisleri (ekrandan, 02:10:00):

| | Tahmin: pozitif | Tahmin: negatif |
|---|---|---|
| Naive Bayes, gerçek pozitif | 0,70 | 0,30 |
| Naive Bayes, gerçek negatif | 0,22 | 0,78 |
| Karar ağacı, gerçek pozitif | 0,66 | 0,34 |
| Karar ağacı, gerçek negatif | 0,30 | 0,70 |

Satırlar gerçek sınıfa göre normalize edildiği için pozitif satırının ilk hücresi doğrudan recall'dur: Naive Bayes için 0,70, karar ağacı için 0,66. En yüksek doğruluk k-NN'deydi ama hasta sınıfı için recall'u en düşüktü; recall'u en yüksek olan Random Forest en çok tercih edilen algoritma oldu. Ağırlıklı (weighted) ortalamada hasta olmayan çoğunluk sınıfı ağır bastığı için sonuçlar yüksek görünür; makro ortalama iki sınıfı eşit ağırlıkla aldığı için gerçek durumu gösterir.

**Soru (hoca):** Rastgele aşırı örnekleme denedin mi, yalnız alt örnekleme mi? **Cevap:** Rastgele aşırı örnekleme ve SMOTE da denendi; veri zaten büyük olduğu için çok değişiklik yapmadı ve testler yaklaşık 10 kat uzun sürdü.

## 14. Meme Kanseri Tanısı

### 14.1 Ön işleme ve PCA

Veri seti meme tümörü bulunan 569 hastadan alınan tümör ölçümlerinden oluşur (yarıçap, doku, çevre, alan, düzgünlük, kompaktlık, içbükeylik vb. özelliklerin ortalama, standart hata ve en kötü değerleri). Hedef `diagnosis` sütunudur: M (kötü huylu, malignant) ve B (iyi huylu, benign).

- ID sütunu model için bilgi taşımadığı için atıldı; tamamen boş değerlerden oluşan `Unnamed: 32` sütunu da atıldı.
- Korelasyon matrisinin üst üçgeni kapatılarak bakıldı; 0,90'dan yüksek korelasyonlu özellikler çıkarıldı (ekrandan, 02:15:00). Örneğin matriste `radius_mean` ile `perimeter_mean` arasında 1,00, `area_mean` ile 0,99 görünür.
- Min-max normalizasyon ve z-skor (standart ölçekleme) arasından z-skor seçildi: her değerden ortalama çıkarılıp standart sapmaya bölünür, ortalama sıfıra gelir. Büyük değerli özelliklerin küçükleri baskılaması böylece önlenir.
- Boyut yüksek olduğu için temel bileşen analiziyle (PCA) 5 bileşene inildi. Bileşenler özgün değişkenlerin doğrusal birleşimleridir; ilk bileşenler varyansın en büyük kısmını taşır ve sonraki bileşenlerin açıkladığı varyans giderek azalır. Beş bileşenin toplam açıkladığı varyans yaklaşık %81'di.

> **Ek bilgi (derste anlatılmadı):** PCA'da bileşenler kovaryans matrisinin özvektörleridir; her bileşenin açıkladığı varyans ilgili özdeğerle orantılıdır. Bileşen sayısı genellikle toplam açıklanan varyansın istenen bir eşiğe ulaştığı noktaya göre seçilir.

### 14.2 Lojistik regresyon

Bileşenler üzerinde lojistik regresyon eğitildi (ekrandan, 02:20:00):

```python
# test size en iyi 0.2'de çalışıyor
X_train, X_test, y_train, y_test = train_test_split(
    components, Y, test_size=0.2,
    shuffle=False, random_state=0
)
logReg = LogisticRegression(random_state=0)
logReg.fit(X_train, y_train)
prediction = logReg.predict(X_test)
print(metrics.classification_report(y_test, prediction))
```

Karışıklık matrisi: gerçek kötü huylu satırında 87 doğru, 1 yanlış; gerçek iyi huylu satırında 0 yanlış, 26 doğru. Ekrandaki sınıflandırma raporu (ekrandan, 02:20:00):

| Sınıf | precision | recall | f1-score | support |
|---|---|---|---|---|
| 0 | 1,00 | 0,99 | 0,99 | 88 |
| 1 | 0,96 | 1,00 | 0,98 | 26 |
| accuracy | | | 0,99 | 114 |
| macro avg | 0,98 | 0,99 | 0,99 | 114 |
| weighted avg | 0,99 | 0,99 | 0,99 | 114 |

Hesap: sınıf 0 için precision $87/87 = 1{,}00$, recall $87/88 \approx 0{,}99$; sınıf 1 için precision $26/27 \approx 0{,}96$, recall $26/26 = 1{,}00$; doğruluk $113/114 \approx 0{,}991$. ROC eğrisinde AUC = 1,00 görünüyordu.

### 14.3 k-NN, Random Forest ve YSA

İkinci öğrenci modeller üzerinde deneyler yaptı. k-NN'de aynı komşu sayısıyla farklı uzaklık ölçüleri kullanmak doğruluğu değiştirmedi; Manhattan uzaklığıyla komşu sayısı 1-12 arasında denendiğinde en iyi aralık 3-11 idi. Random Forest'ta ağaç sayısı değiştikçe küçük dalgalanmalar oldu. Yapay sinir ağında epoch sayısı 50-250 arasında denendi.

Sonra IQR yöntemiyle aykırı değerler atıldı; bir sütunda tek aykırı değeri olan satırlar tutuldu, birden fazla aykırı değeri olanlar atıldı. Yine de 83 satır kaybedildi. Aykırı değerler atılınca Random Forest'ın başarısı belirgin düştü, k-NN ve YSA neredeyse aynı kaldı (ekrandan, 02:25:00): aykırı değerlerle k-NN ve Random Forest yaklaşık 0,971, YSA yaklaşık 0,988; aykırı değerler olmadan k-NN yaklaşık 0,971, Random Forest yaklaşık 0,960, YSA yaklaşık 0,985.

**Soru (hoca):** Aykırı değerleri nasıl tespit ettiniz, aykırı olduklarından nasıl emin oldunuz? **Cevap:** 1,5 IQR kuralıyla; tek aykırı değeri olan satırları da atınca verinin yarısından fazlası kayboluyordu, bu yüzden yalnız birden fazla aykırı değeri olanlar atıldı. **Hocanın yorumu:** IQR genel prensip olarak çalışır, ama veri seti küçükse sonucu çok etkileyebilir; bu tür sıkıntılar olabilir.

## 15. Film Yorumlarında Duygu Analizi

Veri seti 50.000 film yorumu ve her yorumun duygusundan (olumlu/olumsuz) oluşur; sınıflar 25.000'er ile tam dengelidir. Ön işleme adımları:

- HTML etiketleri, sayılar, fazladan boşluklar ve kelime dışındaki karakterler (noktalama) silindi.
- Bütün kelimeler küçük harfe çevrildi.
- Durak kelimeler (stop words) atıldı. Yorumlarda bunlar yaklaşık %40-50 oranındaydı; atılmadan önce en sık kelimeler "the, and, a, of" iken atıldıktan sonra "movie, film, character, good" gibi anlam taşıyan kelimeler öne çıktı.
- Lemmatization ile kelimeler köklerine indirgendi; böylece aynı anlamdaki kelimeler farklı kategoriler gibi ele alınmadı.
- Veri 45.000 eğitim, 5.000 test olarak ayrıldı.

Metni modele vermeden önceki dönüşüm, sunumda gösterilen raporda şu örnekle özetleniyordu (ekrandan, 02:30:00):

```text
Text            : ["Hello world!", "I am here."]
Tokens          : ['hello', 'world', 'i', 'am', 'here', '.']
Word Index      : {'hello': 1, 'world': 2, 'i': 3, 'am': 4, 'here': 5}
Sequence        : [[1, 2], [3, 4, 5]]
Padded sequence : [[0, 1, 2], [3, 4, 5]]
```

Her cümle kelimelere ayrılır, her kelimeye benzersiz bir indeks verilir, cümle indeks dizisine çevrilir ve bütün diziler aynı uzunluğa getirilmek için başına sıfır eklenir (padding). Sunumdaki raporda lemmatization'ın stemming'e tercih edildiği de yazıyordu: stemming kelimeyi bağlamdan bağımsız işlediği için daha hızlı ama daha az doğrudur.

Doldurulmuş indeks dizileri (uzunluk 1391) Multinomial Naive Bayes'e verildiğinde başarı çok düşük çıktı. TF-IDF vektörleştirici ile başarı arttı. LSTM ağıyla daha yüksek başarı alındı ama model ikinci epoch'tan itibaren ezberlemeye başladı; eğitim süresi yüzünden gömme (embedding) boyutu 16'ya düşürülmüştü.

**Soru (hoca):** Ezber (aşırı öğrenme) ne zaman başladı? **Cevap:** Beş epoch'luk eğitimde ikinci epoch'tan itibaren. **Hocanın önerisi:** Veri setinin büyüklüğü de etkili olabilir; epoch sayısını ve hiperparametreleri değiştirerek denemekte fayda var.

**Soru (hoca):** TF-IDF neden faydalı olmuştur sence? **Cevap:** Öğrenci bilmediğini söyledi. **Hocanın açıklaması:** TF-IDF kelimeleri ağırlıklandırır; hangi kelimeler önemliyse onlar özellik olarak öne çıkar. Bir kelimenin bir belgede sık geçip bütün belgelerde az geçmesi onu o belgeye özgü, yani önemli bir özellik yapar. Önemli özellikler öne çıktığı için Naive Bayes daha net öğrenir. Ham indeks dizileri ise bütün kelimelere eşit bakar; üstelik indeks değerinin büyüklüğü bir anlam taşımaz.

> **Ek bilgi (derste anlatılmadı):** Bir $t$ terimi ve $d$ belgesi için yaygın tanım $\text{tf-idf}(t,d) = \text{tf}(t,d)\cdot \log\frac{N}{\text{df}(t)}$ biçimindedir; $N$ belge sayısı, $\text{df}(t)$ terimi içeren belge sayısıdır. Multinomial Naive Bayes kelime sayımı ya da ağırlığı gibi negatif olmayan özellikler bekler; indeks dizileri bu varsayıma uymaz.

## 16. Orman Yangını Tahmini

Orman yangınlarının çoğu insan kaynaklıdır, ama iklim ve coğrafya gibi etkenler de rol oynar. Proje, yangına çok maruz kalan, Akdeniz tipi kuru ekosisteme sahip bir ülkenin iki bölgesinden yaz aylarına ait günlük verileri kullanır. Özellikler: tarih (gün, ay, yıl), hava gözlemleri (sıcaklık, bağıl nem, rüzgar hızı, yağış) ve Kanada'nın geliştirdiği Fire Weather Index (FWI) sisteminin bileşenleri (FFMC ince yakıt nem kodu, ISI başlangıç yayılma indeksi vb.). Sınıf sütunu yangın / yangın değil (1/0) olarak kodlandı; toplam 244 gün, 138 yangın ve 106 yangın olmayan gün ($138 + 106 = 244$). Eksik değer yoktu; veri %80 eğitim, %20 test olarak ayrıldı.

Ayırt ediciliği olmayan yıl, gün, ay ve rüzgar hızı sütunları atıldı. Aykırı değerler her sütun için çeyrekler ve IQR'a göre atıldı (ekrandan, 02:40:00):

```python
columns = data.drop(["Classes","FWI"], axis=1).columns
Q1 = data[columns].quantile(0.25)
Q3 = data[columns].quantile(0.75)
IQR = Q3 - Q1
print("Aykırı değer sayısı:" + str(len(data[((data[columns] < (Q1-1.5*IQR)) | (data[columns] > (Q3+1.5*IQR))).any(axis=1)])))
data = data[~((data[columns] < (Q1-1.5*IQR)) | (data[columns] > (Q3+1.5*IQR))).any(axis=1)]
data.reset_index(drop=True, inplace=True)
# Aykırı değer sayısı:68
```

Normalizasyon için StandardScaler kullanıldı. Korelasyon tablosunda FWI bileşenlerinin birbirleriyle çok yüksek ilişkili olduğu, sıcaklığın diğerlerine bağlı olduğu, bağıl nem ve yağışın ise ters yönde (yangını engelleyen faktör olarak) çalıştığı görüldü. Sınıflandırmada XGBoost, LightGBM ve Random Forest precision ve recall'da 1'e yakın ya da tam 1 verdi; grup bunu verinin azlığına bağladı. Kümelemede spektral kümeleme dairesel kümeler aramaya çalıştığı için çok kötü sonuç verdi; k-means ve aglomeratif kümeleme iyi sonuç verdi.

**Soru (hoca):** Sizce hangi algoritma en mantıklı çözümdü? **Cevap:** Kümelemede k-means, sınıflandırmada XGBoost; ama doğrudan 1 çıkması kodda bir hata olabileceğini düşündürüyor. **Hocanın yorumu:** Veri seti çok küçük, model veriyi tamamen öğrenmiş olabilir; daha büyük ve çeşitli veri setlerinde sonuçlar daha normal çıkabilir. Üstelik bazı özellikler birbirinin tekrarıdır: bir indeks, sıcaklığın bir katsayıyla çarpılmış hali gibi olabilir; korelasyonların yaklaşık %98 olması bunların neredeyse aynı veri olduğunu gösterir.

**Soru (hoca):** Özellik çıkarımı ya da seçimi denediniz mi? **Cevap:** Hayır, hepsinin gerekli olduğunu düşündük. **Hocanın açıklaması:** Aynı bilgiyi farklı birimlerle ya da türevleriyle tekrar tekrar girdi olarak vermek çoklu doğrusal bağlantı (multicollinearity) sorunu yaratabilir; girdiler birbirini etkileyip ters etki yapabilir. Bir veriyi birden çok türeviyle kullanmak modelin o yöne aşırı öğrenmesine de yol açabilir. Özellik seçimiyle bir ya da iki özelliğe inip denemek daha anlamlı sonuç verebilir.

> **Hocanın vurgusu:** Çok yüksek korelasyonlu (birbirinin türevi olan) özellikleri birlikte kullanmak çoklu doğrusal bağlantıya ve aşırı öğrenmeye yol açabilir; özellik seçimi yapılmalıdır.

## Örnek Sorular

Bu derste sorular, hocanın sunumlardan sonra gruplara sözlü olarak sorduklarıdır.

**Soru 1** (derste sözlü, 00:10:58): Kardiyovasküler hastalık veri setinde sınıf dağılımı nasıldı? Sigara ve alkol kullananlarda hasta sayısının daha az çıkması bu ikisinin hastalıkla ilişkisiz olduğunu gösterir mi?

> **Çözüm (derste verilen):** Hayır. Grafikler mutlak sayıyı gösteriyor; her grubun içindeki hasta oranına bakmak gerekir. Oranla bakılsa bile örneklemin hangi kitleden toplandığı sonucu etkileyebilir, bu yüzden yalnız grafikten ilişki çıkarmak zordur.

**Soru 2** (derste sözlü, 00:19:24): Sayı ortalamasını tahmin ederken neden yalnız tek bir değişkenle regresyon yapıldı, birden çok değişken değil?

> **Çözüm (derste verilen):** Tek değişkenle de model kurulabilir, ama birden çok değişken (süre, asist, ribaund) kullanılsaydı hem değişkenlerin birlikte etkisi görülürdü hem de tahmin başarısı muhtemelen artardı.

**Soru 3** (derste sözlü, 00:25:44): Felç veri setinde hem felçli hem felçsiz grupta kadınlar daha fazla çıktı. Bu, kadınların daha çok felç geçirdiğini mi gösterir?

> **Çözüm (derste verilen):** Hayır; bu mutlak değerdir. Grup içindeki oranlara bakılmalıdır; oranla bakıldığında erkeklerde oranın biraz daha yüksek çıkabileceğini hoca belirtti.

**Soru 4** (derste sözlü, 00:34:50): Mantar sınıflandırmasında modellerin bu kadar başarılı (%100'e yakın) olmasını neye bağlıyorsunuz?

> **Çözüm (derste verilen):** Veri küçük, kategorik ve sınıflar dengeli. Ayrıca biyolojik ve fiziksel olgularda sınıflar belirgin ayrıştığı için yüksek başarı normaldir; insan davranışıyla ilgili modellemelerde (örneğin müşteri sadakati) bu kadar başarı beklenmez.

**Soru 5** (derste sözlü, 00:43:06): Churn tahmininde yalnız rastgele alt örnekleme yapıldı. Aşırı örnekleme ya da SMOTE denenmeli miydi?

> **Çözüm (derste verilen):** Zorunlu değil; ama sonuç değişmese bile karşılaştırma yapmak, hangi dengeleme yönteminin daha iyi olduğunu görmek açısından faydalıdır.

**Soru 6** (derste sözlü, 00:59:10): Metindeki kısaltmaların ve yazım varyasyonlarının saldırgan dil tespitine etkisi nasıl gözlemlenebilir, model bunları yakalayabilir mi?

> **Çözüm (derste verilen):** Grup ayrı bir deney yapmadığını, BERT'in büyük derlemle eğitildiği için kısaltmaları bilme ihtimalinin yüksek olduğunu ve maskeleyerek inceleme yapılabileceğini söyledi. Hoca kısaltma varyasyonlarının veri artırmada da türetilebileceğini önerdi.

**Soru 7** (derste sözlü, 01:08:20): Ülkeler arası müzik benzerliği nasıl hesaplanıyor, regresyon doğrusundaki noktalar neyi temsil ediyor? Başka nasıl ölçülebilirdi?

> **Çözüm (derste verilen):** Noktalar, her tarihte iki ülkenin listelerindeki ortak şarkı sayısıdır; her ülke çifti için ayrı bir regresyon modeli kurulur. Model kurmak yerine iki liste arasında doğrudan kosinüs ya da Öklid gibi bir benzerlik ölçüsü de kullanılabilirdi; regresyonun eğimi ise zamana göre değişimi gösterir.

**Soru 8** (derste sözlü, 01:24:21): Kalp yetmezliği verisinde Random Forest neden çapraz doğrulamayla daha iyi çalışmış olabilir?

> **Çözüm (derste verilen):** Veri küçük olduğu için tek bir eğitim-test ayrımında örneklem bir sınıfa karşı yanlı olabilir; çapraz doğrulama farklı örneklemlerin ortalamasını aldığı için bu yanlılığı dengeler.

**Soru 9** (derste sözlü, 01:42:53): Öğe tabanlı işbirlikçi filtreleme neden genellikle kullanıcı tabanlıdan daha iyi çalışır?

> **Çözüm (derste verilen):** Kullanıcıların zevkleri ve davranışları değişkendir, tutarsızdır; öğeler daha tutarlıdır. Bu yüzden öğe benzerliğine dayanan öneriler daha kararlı olur.

**Soru 10** (derste sözlü, 02:25:24): Aykırı değerler nasıl tespit edildi, aykırı oldukları nasıl doğrulandı?

> **Çözüm (derste verilen):** 1,5 IQR kuralıyla: $[Q_1 - 1{,}5\,IQR,\ Q_3 + 1{,}5\,IQR]$ aralığının dışındaki değerler aykırı sayıldı. Hoca bu yöntemin genelde çalıştığını, ama küçük veri setlerinde çok fazla veri kaybettirip sonucu etkileyebileceğini belirtti.

**Soru 11** (derste sözlü, 02:33:43): Film yorumu sınıflandırmasında TF-IDF neden faydalı olmuştur?

> **Çözüm (derste verilen):** TF-IDF kelimeleri ağırlıklandırır; bir belgede sık, bütün belgelerde seyrek geçen kelimeler önemli özellik olarak öne çıkar. Ham indeks dizileri bütün kelimelere eşit bakar. Önemli özellikler öne çıktığı için Naive Bayes daha net öğrenir.

**Soru 12** (derste sözlü, 02:43:18): Orman yangını verisinde özellik çıkarımı ya da seçimi denendi mi? Neden gerekli olabilir?

> **Çözüm (derste verilen):** FWI bileşenleri birbirinin türevi gibidir ve korelasyonları yaklaşık %98'dir. Aynı bilgiyi tekrar tekrar girmek çoklu doğrusal bağlantı ve aşırı öğrenme yaratabilir; özellik seçimiyle bir ya da iki özelliğe inmek daha anlamlı sonuç verebilir.

## Dersin Toparlaması

Bu derste dönem projeleri, dönem boyunca işlenen veri madenciliği sürecinin uygulamadaki karşılığını gösterdi. Sunumlar sağlık (kardiyovasküler hastalık, felç, kalp yetmezliği, kalp hastalığı, meme kanseri), spor, müşteri kaybı, metin madenciliği, öneri sistemleri, görüntüden duygu tanıma ve orman yangını gibi farklı alanlarda; eksik değer doldurma, aykırı değer temizleme, kategorik kodlama, standartlaştırma, ayrıklaştırma, korelasyona dayalı özellik eleme, Weka ile bilgi kazancı tabanlı özellik seçimi, PCA ve LDA ile boyut indirgeme, dengesiz veri için alt ve aşırı örnekleme ile SMOTE, sınıflandırma ve kümeleme algoritmaları ve karışıklık matrisine dayalı ölçütler kullandı.

Hocanın değerlendirmeleri birkaç ortak ilkede toplandı: grafiklerde mutlak sayı yerine grup içi oranlara bakmak; dengesiz veride doğruluk yerine precision, recall ve F1'e, hastalık tespitinde özellikle recall'a odaklanmak; dengeleme yöntemlerini birbiriyle karşılaştırmak; tek değişken yerine çok değişkenli modeller kurmak; birbirinin türevi olan özelliklerin çoklu doğrusal bağlantı ve aşırı öğrenme yaratabileceğini unutmamak; küçük veri setinde çok yüksek başarının ve IQR ile aykırı değer atmanın yanıltıcı olabileceğini akılda tutmak. Fiziksel ve biyolojik olgularda yüksek başarının normal, insan davranışı modellemelerinde ise daha düşük başarının beklenen bir durum olduğu da vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
