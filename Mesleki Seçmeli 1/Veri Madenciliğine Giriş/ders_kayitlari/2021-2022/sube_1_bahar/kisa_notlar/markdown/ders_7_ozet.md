# Ders 7 Çalışma Özeti

## Genel Konular

- Dersin yapısı: dönem projesi sunumları
  - Bu derste öğrenci grupları dönem projelerini sundu; hoca her sunumdan sonra sorular sordu ve yöntemsel değerlendirmeler yaptı. Not, sunumların teknik içeriğini ve hocanın değerlendirmelerini proje adı ve kişi adı vermeden aktarır.
  - Sunumların ortak akışı: veri setini tanıma, keşifsel analiz ve görselleştirme, ön işleme (eksik değer, aykırı değer, kodlama, ölçekleme, dengesizlik giderme), model eğitimi, değerlendirme ölçütleri ve yorum.
- Kardiyovasküler hastalık tahmini (yaklaşık 70.000 kayıt, 13 sütun)
  - Ön işleme: eksik ve tekrarlı kayıt kontrolü, yaşın günden yıla çevrilmesi, kimlik (ID) sütununun atılması, tansiyonda negatif ve aşırı büyük değerler gibi mantıksal sınır dışı kayıtların (1388 aykırı değer) atılması; kalan veri 68.612 satır × 12 sütun (ekrandan, 00:05:00).
  - Boy, kilo, tansiyon ve yaş için standartlaştırma (z-skor) uygulandı.
  - Özellik seçimi Weka ile yapıldı: Information Gain, Gain Ratio ve OneR öznitelik değerlendiricileri. OneR sıralamasında ilk sıralarda yüksek tansiyon (ap_hi), düşük tansiyon (ap_lo), kolesterol, kilo, yaş yer aldı; cinsiyet, boy, alkol ve sigara çıkarıldı (ekrandan, 00:10:00).
  - Sınıflandırıcılar: Logistic Regression, Decision Tree, Random Forest, SVC, k-NN, XGBoost, Gradient Boosting, LightGBM, AdaBoost, ExtraTrees (ekrandan, 00:10:00). Doğruluklar yaklaşık %70-73; en yükseği LightGBM (%73,76). Özellik seçimi başarıyı belirgin değiştirmedi.
- Basketbol oyuncu istatistikleri analizi (716 oyuncu, 28 sütun)
  - Korelasyon ısı haritası: sayı (PPG) ile asist (APG) arası 0,73, asist ile ribaund (RPG) arası 0,43 (ekrandan, 00:15:00).
  - k-means ile $k=5$ küme.
  - Basit doğrusal regresyon: PPG'den APG tahmini $R^2 \approx 0{,}49$; dakika (MPG) üzerinden PPG tahmini $R^2 \approx 0{,}74$ (ekrandan, 00:20:00).
- Felç (inme) tahmini
  - BMI sütunundaki 201 eksik değer, dağılım sağa çarpık olduğu için medyanla dolduruldu; kategorik sütunlar label encoding ile sayısallaştırıldı; aykırı değerler gerçek veri olduğu için tutuldu; StandardScaler uygulandı.
  - Sınıflar 249 felçli / 4861 felçsiz idi; SMOTE ile azınlık sınıfı 4861'e çıkarıldı.
  - Decision Tree en yüksek doğruluğu verdi ama recall'u düşüktü; Logistic Regression en yüksek recall'u verdi (ekrandan, 00:25:00). Hastalık tespitinde recall'un daha anlamlı olduğu vurgulandı.
- Mantar (yenilebilir/zehirli) sınıflandırması
  - Soru işaretiyle kodlanmış eksik değerler, sütundaki diğer kategorilerin frekansına göre ağırlıklı rastgele seçimle dolduruldu.
  - Göreli frekans tablosu: "type" sütununda en sık değer "e" (yenilebilir), 4208 kayıt, oran 0,518 (ekrandan, 00:35:00). Tek değerli "veil-type" sütunu atıldı.
  - k-NN, karar ağacı, rastgele orman, lojistik regresyon, Perceptron ve MLP neredeyse %100 başarı verdi; kategorik Naive Bayes %80-95 aralığına düştü; k-means (2 küme) 22 boyutlu kategorik veride kötü sonuç verdi. Boyut indirgeme: PCA, LDA (etiketli olduğu için daha başarılı) ve ki-kare ile $k=3$ özellik seçimi.
- Telekom müşteri kaybı (churn) tahmini (7043 müşteri, 21 sütun)
  - Kaybedilen müşteri oranı yaklaşık %26; 11 eksik kayıt atıldı; ikili kategoriler 0-1 kodlandı.
  - Rastgele alt örnekleme (undersampling) ile iki sınıf 1869'ar örneğe eşitlendi; %70/%30 ayırmada stratify kullanıldı.
  - Dengeleme yapılmadan doğruluk yüksek ama recall ve precision düşüktü; dengelemeden sonra modeller %70 civarında.
- Türkçe saldırgan dil tespiti için veri artırma
  - Klasik artırma (rastgele silme/ekleme, eş anlamlı değiştirme, makine çevirisi), SMOTE ve parafraz üretme modeli az veride işe yarasa da çok veride belirgin katkı vermedi.
  - Önerilen sorgu: $query = swear + entity\{suffix_{singular}(entity),\ suffix_{plural}(entity)\}$; küfür ya da tehdit fiilini bir hedefle (doğrudan nesne) birlikte arayınca gelen paylaşımların büyük çoğunluğu gerçekten saldırgandı (ekrandan, 00:50:00).
  - Veri setinde saldırgan olmayan oran yaklaşık %70'ten %50'ye dengelendi; metin normalizasyonu, Word2Vec, BERT-SVM ve BERT-CNN-BiLSTM karşılaştırıldı (ekrandan, 00:55:00).
- Spotify listelerine göre ülkeler arası müzik benzerliği
  - İki ülkenin her tarihteki ortak şarkı sayısı benzerlik skoru olarak alındı ve zamana karşı doğrusal regresyonla modellendi (ekrandan, 01:10:00).
- Kalp yetmezliği tahmini (299 hasta, 13 sütun)
  - Sınıf oranı yaklaşık %67/%32; aykırı değerler NaN yapılıp ortalamayla dolduruldu ("outlier smoothing"); SelectKBest üç özellik seçti (ejection fraction, serum creatinine, time).
  - Üç deney: yalnız özellik seçimi; aykırı değer yumuşatma + normalizasyon; k-katlı çapraz doğrulama + yumuşatma + normalizasyon (ekrandan, 01:20:00). Gradient Boosting doğrulukta, Random Forest çapraz doğrulamayla recall'da öne çıktı.
- Hibrit öneri sistemi (MovieLens)
  - Kullanıcı-öğe (user-item) matrisi; açık (explicit) puan ve örtük (implicit) 0-1 geri bildirim.
  - Kullanıcı tabanlı ve öğe tabanlı işbirlikçi filtreleme (Mahout), matris ayrıştırma tabanlı ALS (PySpark); ölçüt RMSE.
  - Öğe tabanlı yöntemin avantajı: öneriyi açıklamak kolay ve genelde kullanıcı tabanlıdan iyi; dezavantajı: daha önce değerlendirilmemiş bir öğeyi sadece birlikte alındığı için önerebilir (ekrandan, 01:35:00). Gelecek çalışma olarak Neural Collaborative Filtering (GMF + MLP, NeuMF) (ekrandan, 01:40:00).
- Öğrenci performansı tahmini
  - Matematik skoru 50 eşiğiyle geçti/kaldı olarak etiketlendi; cinsiyete göre dağılım grafikleri (ekrandan, 01:50:00); doğrusal regresyon.
- Yüz ifadesinden duygu tanıma (FER-2013, 48×48 gri tonlu, 7 sınıf)
  - Veri artırma (kaydırma, yatay çevirme), eğitim verisinin %20'si doğrulama; kendi CNN modeli (yaklaşık %66), ResNet50 (yaklaşık %59), VGG (yaklaşık %63). Sınıf dengesizliği yüzünden "disgust" sınıfı neredeyse hiç bulunamadı.
- Kalp hastalığı teşhisi (dengesiz veri)
  - Hastalığı olmayanlar 9-10 kat fazlaydı; rastgele alt örnekleme, eğitim-test ayrımından sonra yapıldı; veri ayrıklaştırma (binning) ile sayısal sütunlar kategorik hale getirildi.
  - Naive Bayes karışıklık matrisi (normalize): pozitif satırı 0,7 / 0,3, negatif satırı 0,22 / 0,78 (ekrandan, 02:10:00). En yüksek recall Random Forest'ta, en yüksek doğruluk k-NN'de ama k-NN'in recall'u düşük.
- Meme kanseri tanısı (569 örnek)
  - ID ve tamamen boş sütun atıldı; 0,90'dan yüksek korelasyonlu özellikler çıkarıldı (ekrandan, 02:15:00); z-skor; PCA ile 5 bileşen; lojistik regresyonda tek hata.
  - k-NN'de uzaklık ölçüsü değiştirilince doğruluk değişmedi; IQR ile aykırı değer atılınca Random Forest'ın başarısı düştü (ekrandan, 02:25:00).
- Film yorumlarında duygu analizi (50.000 yorum)
  - HTML etiketi, sayı ve noktalama temizliği, küçük harfe çevirme, durak kelimelerin (stop words) atılması, lemmatization; tokenleştirme, kelime indeksi, dizi ve doldurma (padding) (ekrandan, 02:30:00).
  - Ham indeks dizileriyle Multinomial Naive Bayes düşük başarı verdi; TF-IDF ile başarı arttı; LSTM'de aşırı öğrenme.
- Orman yangını tahmini (iki bölge, 244 gün)
  - Hava gözlemleri ve Fire Weather Index bileşenleri; IQR ile 68 aykırı değer atıldı (ekrandan, 02:40:00); StandardScaler; XGBoost, LightGBM, Random Forest; spektral kümeleme, k-means ve aglomeratif kümeleme.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mutlak sayıya değil orana bakılmalı
  - Sigara ya da alkol kullananlarda hasta sayısı daha az çıktı diye ilişki yok denemez; her grubun içindeki hasta oranına bakılmalıdır. Örneklemin hangi kitleden alındığı da sonucu etkiler.
- Dengesiz veride doğruluk yanıltıcıdır
  - Hastalık tespitinde doğruluk tek başına anlamsız olabilir, yanlış yönlendirir; precision, recall ve F1 daha anlamlıdır. Hastayı kaçırmamak önemli olduğu için recall öne çıkar.
  - Alt örnekleme yapılınca aşırı örnekleme ya da SMOTE ile de karşılaştırmak iyi olur.
- Tek değişkenli değil çok değişkenli regresyon
  - Birden çok bağımsız değişken kullanmak hem değişkenlerin birlikte etkisini gösterir hem de tahmin başarısını artırabilir.
- Doğal ve fiziksel veride başarı yüksek, insan davranışında düşük
  - Biyolojik ve fiziksel olgularda sınıflar daha belirgin ayrışır ve %100'e yakın başarı normal olabilir; müşteri sadakati gibi insan davranışı modellemelerinde bu kadar başarı beklenmez.
- Öğe tabanlı filtreleme neden daha iyi?
  - Kullanıcı zevkleri değişir, tutarsızdır; öğeler daha tutarlıdır.
- Çoklu doğrusal bağlantı (multicollinearity)
  - Aynı bilgiyi farklı birimlerle ya da türevleriyle tekrar tekrar girmek modeli bozabilir ve o yöne aşırı öğrenmeye yol açabilir; özellik seçimiyle birkaç özelliğe inmek daha anlamlı olabilir.
- IQR ile aykırı değer
  - Genel prensip olarak çalışır, ama küçük veri setinde çok veri kaybettirebilir.
- Basit benzerlik ölçüsü de yeterli olabilir
  - İki ülke listesinin benzerliği için regresyon modeli yerine doğrudan kosinüs ya da Öklid gibi bir benzerlik ölçüsü de kullanılabilirdi.

## Kısa Tekrar Notları

- Oran ve mutlak sayı farklı sonuçlar verir; grafiklerde grup içi oranlara bak.
- Dengesiz veri: alt örnekleme, aşırı örnekleme, SMOTE; dengeleme eğitim-test ayrımından sonra ve yalnız eğitim verisine yapılır.
- Dengesiz veride doğruluk yerine precision, recall, F1; makro ortalama azınlık sınıfını görünür kılar, ağırlıklı ortalama çoğunluk sınıfına kayar.
- Hastalık tespitinde recall öncelikli ölçüttür.
- Stratify parametresi sınıf oranını eğitim ve test kümesinde korur.
- IQR kuralı: $[Q_1 - 1{,}5\,IQR,\ Q_3 + 1{,}5\,IQR]$ dışı aykırı değer.
- Yüksek korelasyonlu özellikler (örneğin $> 0{,}90$) bilgi tekrarıdır; çıkarılabilir ya da PCA uygulanabilir.
- LDA etiket kullandığı için sınıflandırmada PCA'dan daha başarılı olabilir.
- Öğe tabanlı işbirlikçi filtreleme genelde kullanıcı tabanlıdan iyi çalışır; ALS seyrek matrislerde ve popülerlik yanlılığına karşı tercih edilir.
- TF-IDF, bir belgede sık ama tüm belgelerde seyrek geçen kelimeleri öne çıkarır.
- Çok yüksek başarı, küçük veri, tekrar eden özellikler ya da kod hatası belirtisi olabilir.

## Detaylı Açıklamalar

- Değerlendirme ölçütlerinin seçimi
  - Felç tahmini sunumunda karar ağacı en yüksek doğruluğu verdi ama hasta bireyleri yakalama oranı (recall) düşüktü; lojistik regresyon daha düşük doğrulukla en yüksek recall'u verdi. Hoca burada doğruluğun hiçbir anlam ifade etmediğini, yanlış yönlendirdiğini ve recall'a göre lojistik regresyonun doğru seçim olduğunu söyledi. Aynı vurgu kalp yetmezliği ve kalp hastalığı sunumlarında da tekrarlandı: kalp hastalığı sunumunda k-NN en yüksek doğruluğu verdi ama recall'u en düşüktü, bu yüzden Random Forest tercih edildi.
  - Kalp hastalığı sunumunda ağırlıklı (weighted) ortalamanın çoğunluk sınıfına kaydığı, makro ortalamanın ise iki sınıfı eşit ağırlıkla aldığı için gerçek durumu daha iyi gösterdiği anlatıldı.
- Dengesiz veriyle çalışmak
  - Churn sunumunda kalan müşteriler çoğunlukta olduğu için model ön yargılı davranıyordu; yaklaşık %26'lık azınlık sınıfındaki 1869 müşteri kadar örnek çoğunluk sınıfından rastgele seçildi. Hoca aşırı örnekleme ya da SMOTE ile de karşılaştırmanın en azından görmek açısından faydalı olacağını önerdi.
  - Kalp hastalığı sunumunda alt örneklemenin eğitim-test ayrımından sonra yapılmasının önemi vurgulandı: test kümesi doğal dağılımda kalmalı ki sonuç doğru ölçülsün. Alt örneklemeden önce Naive Bayes hastaların yaklaşık %40'ını, sonra %70'ini bulabildi.
  - Kalp yetmezliği verisinde sınıf oranı yaklaşık %67/%32 idi ve grup dengeli kabul etti. Hoca bu varsayımın etkisini sordu; çok büyük fark beklenmese de aşırı örneklemeyle denemenin merak edilebileceğini söyledi.
- Rastgele orman ve çapraz doğrulama
  - Kalp yetmezliği verisinde k-katlı çapraz doğrulama eklenince Random Forest'ın recall'u yükseldi ve Gradient Boosting'i geçti. Hocanın yorumu: veri küçük olduğu için tek bir ayırmada bazı örneklemlerde hasta olmayanlar ağır basıyor olabilir; çapraz doğrulama farklı örneklemlerin ortalamasını aldığı için bu yanlılığı dengelemiş olabilir.
- Doğrusal regresyon ve $R^2$
  - Basketbol sunumunda `linear.score` ile ölçülen değerler sayıdan asist tahmininde 0,4948, dakikadan sayı tahmininde 0,7387 idi (ekrandan, 00:20:00). Hoca birden çok değişken kullanılmasını önerdi: süreye ek olarak asist ya da ribaund da toplam sayıyı etkileyebilir.
  - Spotify sunumunda her ülke çifti için ayrı bir regresyon modeli kuruluyordu; noktalar ülkeleri değil, her tarihteki ortak şarkı sayısını temsil ediyordu. Hoca eğimin zamansal değişim hakkında fikir verdiğini, ama doğrudan bir benzerlik ölçüsünün de kullanılabileceğini söyledi.
- Boyut indirgeme ve özellik seçimi
  - Mantar verisinde PCA iki bileşenle bile iyi sonuç verdi; LDA etiketleri kullandığı için daha başarılıydı; ki-kare ile en ilişkili üç özelliği seçmek daha düşük başarı verdi.
  - Meme kanseri verisinde önce yüksek korelasyonlu özellikler atıldı, sonra PCA ile 5 bileşene inildi. Lojistik regresyonun karışıklık matrisi [[87, 1], [0, 26]] idi (sınıf 0 için precision 1,00, recall 0,99; sınıf 1 için precision 0,96, recall 1,00; doğruluk 0,99; ekrandan, 02:20:00).
  - Orman yangını verisinde Fire Weather Index bileşenleri birbirleriyle çok yüksek korelasyonluydu (yaklaşık 0,98). Hoca bunun aynı veriyi tekrar tekrar eklemek anlamına geldiğini, çoklu doğrusal bağlantı ve aşırı öğrenmeye yol açabileceğini, özellik seçimiyle bir iki özelliğe inmenin daha anlamlı olabileceğini söyledi.
- Metin madenciliği
  - Film yorumu sunumunda ham kelime indeksi dizileri Multinomial Naive Bayes'e verildiğinde başarı düşüktü; TF-IDF vektörleştirme ile arttı. Hocanın açıklaması: TF-IDF kelimeleri ağırlıklandırır; bir belgede sık geçip tüm belgelerde az geçen kelimeler önemli özellik olarak öne çıkar, böylece Naive Bayes daha net öğrenir.
  - Saldırgan dil sunumunda hoca, kısaltmaların ve yazım varyasyonlarının etkisini sordu. Normalizasyon bazı kısaltmaları açtığı için istatistiksel modellerde (Word2Vec) iyileşme görüldü; BERT kendi bilinmeyen kelime (unknown) tokenleriyle bunları zaten tolere edebildiği için normalizasyonun BERT'e katkısı sınırlı kaldı. Hoca, küfür kelimelerinin kısaltma varyasyonlarının veri artırmada da kullanılabileceğini önerdi.
- Öneri sistemleri
  - Kullanıcı tabanlı yöntemde bir kullanıcının bir öğeye vereceği puan, benzer kullanıcıların puanlarından tahmin edilir; ürünleri değerlendiren kullanıcı oranı düşüktür, yeni kullanıcıyla ilgili bilgi azdır (soğuk başlangıç) ve kullanıcı sayısı arttıkça en yakın komşu bulmak pahalılaşır. Öğe tabanlı yöntemde puan, kullanıcının benzer öğelere verdiği puanlardan tahmin edilir.
  - ALS, kullanıcı-öğe matrisini $m \times k$ ve $k \times n$ boyutlu iki gizil faktör (latent factor) matrisine ayırır; seyrek matrislerde ve popülerlik yanlılığına karşı tercih edilir.
  - Hoca öğe tabanlının neden daha iyi çalıştığını sordu; vardığı sonuç: kullanıcıların zevkleri değişebilir, tutarsızdır; öğeler daha tutarlıdır. Mahout'un kurulumu zor olduğu için hazır Docker imajı kullanmayı önerdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
