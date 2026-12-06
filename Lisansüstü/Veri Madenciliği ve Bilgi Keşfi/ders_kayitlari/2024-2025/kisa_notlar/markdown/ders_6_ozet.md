# Ders 6 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci makale sunumları
  - Bu ders, öğrencilerin seçtikleri bir veri madenciliği makalesini sunduğu bir oturumdu. Her sunucu makaleyi tanıttı, makaledeki deneyleri kendi kodu ile yeniden üretti ve kendi eklediği değişikliklerin sonuçlarını makaleninkilerle karşılaştırdı.
  - Hoca sunuculardan makalenin ilk sayfasını göstermelerini, yazarları, yayın yılını ve makaleyi neden seçtiklerini kısaca söylemelerini istedi. Her sunumun ardından hoca ve öğrenciler soru sordu. Toplam on sunum dinlendi.
- Getiri tahminiyle portföy optimizasyonu (derin öğrenme ve makine öğrenmesi)
  - Problem: Hisse senedi piyasası doğrusal olmayan, dinamik, kaotik ve gürültülü bir sistemdir; bu yüzden zaman serisi tahmini zordur (ekrandan, 00:05:00).
  - Veri: Çin menkul kıymetler 100 endeksindeki 49 hisse, 2007-2015 dönemi. İlk 4 yıl eğitim, sonraki 1 yıl doğrulama, son 2 yıl test olarak ayrıldı; ayırmadan önce standart ölçekleme (StandardScaler) yapıldı.
  - Modeller: CNN, LSTM, RF, DMLP, ARIMA, SVR. Hiperparametreler ızgara araması (grid search) ile bulundu. Tahmin başarımı MAE, MSE ve isabet oranı (hit rate) ile ölçüldü; isabet oranı pozitif ve negatif getiriler için ayrı ayrı da verildi.
  - İki portföy modeli: Tahminle ortalama-varyans (MVF), Markowitz ortalama-varyans modeline tahmin edilen getirileri ve tahmin hatalarını ekler. Omega fonksiyonu (OF) getirilerin asimetrik yapısını dikkate alır ve yüksek Omega değerli varlıkları öne çıkarır. Amaç hisseleri elemek değil, 49 hissenin ağırlıklarını belirlemektir.
  - Portföy başarım ölçütleri (ekrandan, 00:10:00): ER (ortalama fazla getiri), SD (standart sapma, oynaklık), IR (bilgi oranı, getiri ile risk ilişkisi), TOR (toplam getiri), MD (maksimum düşüş), TUR (devir oranı, ağırlıkların ne sıklıkla değiştiği).
  - İşlem maliyeti dahil edildiğinde de en iyi model RF+MVF oldu: toplam getiri %806,52 (ekrandan, 00:15:00). Sık al-sat yapan, devir oranı yüksek modeller (ör. CNN) işlem maliyetinden daha çok etkilendi.
  - Sunucunun eklediği deney: min-max normalizasyonu, ızgara araması yerine Bayes optimizasyonu, BiLSTM ve GRU modelleri, 60 günlük pencereyle tahmin. Bayes optimizasyonu Omega fonksiyonu modele eklendikten sonra yapılınca daha iyi sonuç verdi; en iyi sonuç GRU+OF ile %48,70 toplam getiri oldu (ekrandan, 00:20:00).
- Kalp yetmezliği hastalarında sağkalım tahmini (SMOTE ve öznitelik seçimi)
  - Veri: 299 hasta, 13 sütun; hedef değişken takip süresinde hastanın ölüp ölmediği. 9 sınıflandırıcı kullanıldı, veri %70 eğitim, %30 test olarak rastgele ayrıldı.
  - Öznitelik önemi Random Forest ile bulundu; en az etkili dört öznitelik çıkarılarak modeller yeniden denendi.
  - SMOTE: azınlık sınıfından rastgele bir örnek seçilir, komşularıyla Öklid uzaklığı hesaplanır, örnekle komşusu arasındaki doğru üzerinde rastgele yeni bir örnek üretilir.
  - Üç deney yapıldı: tüm öznitelikler, SMOTE ile tüm öznitelikler, SMOTE ile seçilmiş öznitelikler. Tüm özniteliklerle en iyi sonuç her iki çalışmada da RF, en kötü sonuç SGD oldu (ekrandan, 00:30:00).
  - SMOTE doğruluğu çok artırmasa da kesinlik (precision) ile duyarlılık (recall) arasındaki dengeyi iyileştirdi.
- Kredi kartı dolandırıcılık tespiti (klasik makine öğrenmesi ve CNN)
  - Veri: Avrupa'da iki günlük kredi kartı işlemleri; 492 dolandırıcılık işlemi, PCA ile dönüştürülmüş V1-V28 öznitelikleri, Time, Amount ve Class sütunları (ekrandan, 00:40:00). Dolandırıcılık oranı yaklaşık %0,17'dir; veri çok dengesizdir.
  - Bu yüzden veri katmanlı (stratified) ayrıldı: %20 test, test setinde 56.864 normal ve 98 dolandırıcılık işlemi.
  - Klasik modeller karmaşıklık matrisleri ile karşılaştırıldı. KNN sunucunun denemesinde dolandırıcılıkları neredeyse hiç bulamadı (98'den 4'ü), makalede 101'den 81'i bulunmuştu (ekrandan, 00:45:00). SVM'de doğrusal çekirdek kötü sonuç verdi.
  - Makaledeki CNN için epok, katman sayısı ve dengeli veri denemeleri tablolarla verildi (ekrandan, 00:50:00).
- Kablosuz sensör ağlarında hizmet reddi (DoS) saldırısı tespiti
  - Kablosuz sensör ağları sınırlı kaynakları ve yayın yaparak haberleşmeleri yüzünden DoS saldırılarına açıktır.
  - Veri: yaklaşık 200 bin örnek, 18 öznitelik; saldırı türleri Flooding, Grayhole, TDMA ve normal trafik. Makale Gini ile öznitelik seçerken sunucu korelasyon matrisi ile birbirine çok benzeyen bir özniteliği çıkardı (ekrandan, 01:00:00).
  - Modeller: lojistik regresyon, karar ağacı, Random Forest, KNN ($k=7$) ve XGBoost. En yüksek doğruluk RF ve XGBoost ile 0,9971 oldu (ekrandan, 01:05:00).
- Otel özniteliklerinin müşteri memnuniyetine asimetrik ve dinamik etkisi
  - Simetrik analiz bir öznitelikteki değişimin sonuca aynı oranda yansıdığını varsayar; asimetrik analizde olumlu ve olumsuz değişimin etkisi farklı olabilir.
  - Kano modeli (ekrandan, 01:30:00): temel öznitelikler (karşılanmazsa büyük memnuniyetsizlik), performans öznitelikleri (simetrik), heyecan öznitelikleri (karşılanırsa büyük memnuniyet).
  - Akış: XGBoost en iyi model seçildi, yorumlanabilirlik için SHAP değerleri hesaplandı, asimetri değerinden AIPA grafiği çizildi; zaman ekseni eklenince dinamik hâli (DAIPA) elde edildi.
  - AIPA grafiğinde asimetri eşiği $\pm 0{,}2$ alındı ve dört bölge oluştu (ekrandan, 01:35:00). Makalenin New York otelleri sonucunda öncelik sırası value > sleep quality > service > rooms > cleanliness > location çıktı.
- Meme kanseri teşhisi (PCA ve oylama sınıflandırıcısı)
  - Veri: Breast Cancer Wisconsin, iyi huylu ve kötü huylu iki sınıf, %75 eğitim, %25 test.
  - Korelasyon ısı haritası öznitelikler arasında yüksek korelasyon gösterdi; PCA ile 30 öznitelik 10 temel bileşene indirildi (ekrandan, 01:45:00).
  - Oylama sınıflandırıcısı (lojistik regresyon + SVM) en iyi sonucu verdi.
- E-ticaret alışveriş davranışı tahmini
  - Veri: 12.330 oturum, 17 öznitelik, ikili çıktı (alışveriş yapıldı mı). Pozitif sınıf yaklaşık %15'tir.
  - Kategorik değişkenlere one-hot kodlama, öznitelik seçiminde ki-kare yerine karşılıklı bilgi (mutual information), %70-%30 ayırma, yalnız eğitim setinde hibrit örnekleme uygulandı.
  - Modeller: karar ağacı (max_depth 12), Random Forest (max_depth 15, 100 ağaç), SVM, MLP, XGBoost (ekrandan, 01:55:00). Makalede en iyi model XGBoost oldu, ama pozitif sınıfı doğru bulma oranı düşüktü.
- El yazısı hareketlerinden Alzheimer sınıflandırması
  - Veri: 174 kişi (89 hasta, 85 sağlıklı), 25 görev, her görevde 18 öznitelik, toplam 450 sütun. Veri, basıncı da algılayan bir tablet üzerinde toplandı.
  - Makalede üç yöntem vardı: her görev için ayrı sınıflandırıcı ve çoğunluk oylaması, en başarılı görevleri seçme, öznitelik birleştirme.
  - Sunucu her göreve PCA uyguladı (7-10 bileşen), en başarılı 5 görevi seçti (44 bileşen) ve RF ile %94 doğruluk aldı.
- Topluluk yöntemleriyle kredi kartı dolandırıcılık tespiti
  - Boosting zayıf sınıflandırıcıları birleştirerek güçlü bir sınıflandırıcı üretir. AdaBoost yanlış sınıflanan örneklerin ağırlığını artırır; Gradient Boosting kaybı en aza indirir; LightGBM hızlı ve az bellek kullanan bir gradient boosting sürümüdür.
  - Makale iki tekil modelin çıktısını basit ortalama ve ağırlıklı ortalama ile birleştirdi; ağırlıklı ortalama tekil modellerden daha iyi oldu.
  - Sunucu kendi veri setinde bagging, voting ve stacking denedi; bagging en iyi, stacking tekil modellerin altında kaldı.
- Hepatit C hastalarının sınıflandırılması
  - Veri: UCI deposundan, 615 kayıt, 12 değişken; dengesiz sınıflar (kan bağışçısı, hepatit, fibrozis, siroz).
  - Ön işleme: ID sütunu silindi, eksik değerler ortalama ile dolduruldu, standart ölçekleme, SMOTE (yaklaşık 2200 satıra çıktı), %80-%20 ayırma.
  - Modeller: lojistik regresyon, RF, karar ağacı, SVM, KNN, Naive Bayes; en iyi RF, en kötü Naive Bayes.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dengesiz veride doğruluğa (accuracy) bakılmaz
  - Hoca birçok sunumda aynı uyarıyı yaptı: Sınıflar dengesizse doğruluk anlamlı değildir, F1 skoruna bakmak gerekir. Bütün çalışma boyunca karşılaştırma aynı ölçütle yürütülmelidir.
- Sınıf dağılımı başta verilmelidir
  - Bu tür çalışmalarda verinin sınıflara dağılımı (her sınıfta kaç örnek, yüzde kaç) sunumun başında gösterilmelidir; ancak o zaman sonuçlar doğru yorumlanabilir.
- Bir sınıf veri setinden keyfi olarak çıkarılamaz
  - Normal sınıf çok kalabalık diye eğitim ve testten çıkarılamaz; çıkarılırsa problem değişir.
- Dengesiz veri için örnekleme önerileri
  - Çoğunluk sınıfını azaltan alt örnekleme (undersampling) denenebilir. Eğitim setini iki sınıfta tam eşitlemek yerine çoğunluk sınıfını azınlığın iki-üç katı bırakmak problemi daha gerçekçi tutar. Test setinin dağılımı değiştirilmez.
- Boyut indirgemenin kazancı
  - PCA ile 30 öznitelik 10 bileşene indirilip hemen hemen aynı başarı elde ediliyorsa, bu verinin büyük kısmını atarak aynı sonucu almak demektir ve başlı başına bir kazançtır.
- Devir oranı ve işlem maliyeti
  - En yüksek getiriyi veren modelin devir oranı da en yüksekti. Hoca bunun bir dezavantaj olup olmadığını sordu; işlem maliyeti hesaba katılınca yüksek devir oranının getiriyi düşürdüğü görüldü.
- Sunumda tablolar açıkça etiketlenmeli
  - Makalenin tablosu ile sunucunun tablosu yan yana konduğunda hangisinin hangisi olduğu slaytta yazmalıdır. Kendi sonucu makaleden iyi çıkan sunucu bunun nedenini açıklamalıdır.

## Kısa Tekrar Notları

- Dengesiz veride ölçüt F1 skorudur; doğruluk yanıltıcıdır.
- Çok dengesiz veri katmanlı (stratified) ayrılır; böylece eğitim ve testte sınıf oranı korunur.
- SMOTE azınlık sınıfında, bir örnekle komşusu arasındaki doğru üzerinde yapay örnek üretir. Yalnız eğitim setine uygulanır.
- Izgara araması belirli değerleri tek tek dener. Bayes optimizasyonu aralığı daha akıllıca tarar ve daha hızlıdır.
- Markowitz ortalama-varyans modeli getiriyi artırıp varyansı (riski) azaltmaya çalışır; MVF buna tahmin edilen getiriyi ekler. Omega fonksiyonu getirinin asimetrisini dikkate alır.
- İşlem maliyeti eklenince sık al-sat yapan (devir oranı yüksek) portföyler zarar görür.
- Kano modeli: temel, performans ve heyecan öznitelikleri. SHAP değerleri bu asimetrinin sayısal olarak ölçülmesini sağlar.
- PCA ile korelasyonlu öznitelikler az sayıda bileşene indirilebilir; başarı çoğu zaman pek değişmez.
- Boosting zayıf öğrenicileri ardışık olarak birleştirir; bagging, voting ve stacking diğer topluluk yöntemleridir.
- Topluluk çıktıları basit ya da ağırlıklı ortalama ile birleştirilebilir; iyi modele daha büyük ağırlık verilir.
- Makaledeki sonuçları yeniden üretmek çoğu zaman güçtür, çünkü hiperparametreler ve ön işleme ayrıntıları yazılmamış olabilir.

## Detaylı Açıklamalar

- Portföy optimizasyonu sunumunda iki aşama vardı. İlk aşamada altı model (CNN, LSTM, RF, DMLP, ARIMA, SVR) ertesi günün getirisini tahmin etti ve tahmin başarımı MAE, MSE ve isabet oranı ile ölçüldü; bu aşamada RF en iyi, DMLP en kötü sonuç verdi. İkinci aşamada tahminler MVF ve OF portföy modellerine verildi. MVF'de tahmin parametresi 20 işlem günü alındı, ağırlıklar 0 ile 1 arasında tutuldu. OF'de eşik değer 0 alındı; böylece getiriler pozitif ve negatif diye ayrıldı. İşlem maliyetsiz simülasyonda RF+MVF yaklaşık %1780 toplam getiri gösterdi. İşlem maliyeti her gün portföy ağırlıklarının değişiminden hesaplanıp getiriden düşülünce bütün modellerin getirisi azaldı; RF+MVF yine de %806,52 ile en iyi kaldı (ekrandan, 00:15:00). Sunucu, makalede hiperparametrelerin portföy modeli eklenmeden önce bulunduğunu, oysa Omega fonksiyonu eklendikten sonra yeniden optimize etmenin daha iyi olduğunu gösterdi: GRU+OF %48,70, BiLSTM+OF %47,40 toplam getiri verirken Omega fonksiyonu olmadan optimize edilen BiLSTM %27,08, GRU %1,32'de kaldı (ekrandan, 00:20:00).
- Kalp yetmezliği sunumunda makalede hiperparametreler verilmediği için sunucu küçük bir ızgara aramasıyla kendi değerlerini buldu, bu yüzden sonuçlar makaleden farklı çıktı. Tüm özniteliklerle RF'nin doğruluğu sunucuda 0,8666, makalede 0,8889 idi; SGD sunucuda 0,3666 doğruluk ve 1,0 duyarlılık ile en kötü sonucu verdi (ekrandan, 00:30:00). Eğitim setinde 146 yaşayan, 63 ölen hasta vardı; yani veri kabaca üçte bir, üçte iki oranında dengesizdi. Hoca bu yüzden doğruluk yerine F1 skorunun izlenmesi gerektiğini söyledi. Sunucunun kendi deneyinde SMOTE ve öznitelik seçimi birlikte kullanıldığında yalnız Extra Trees sınıflandırıcısı belirgin biçimde iyileşti (%81'den %86'ya); makalede ise hiçbir modelde düşüş görülmemişti.
- Kredi kartı sunumunda katmanlı ayırma ile eğitim setinde 394, test setinde 98 dolandırıcılık örneği kaldı. KNN'nin test karmaşıklık matrisinde 56.864 normal işlemin hepsi doğru sınıflandı ama 98 dolandırıcılıktan yalnız 4'ü bulundu; makalede 81 doğru, 20 kaçan, 7 yanlış alarm vardı (ekrandan, 00:45:00). Buna göre KNN'nin duyarlılığı sunucuda yaklaşık 0,04, makalede yaklaşık 0,80'dir (python ile hesaplandı). Hoca alt örnekleme yapılıp yapılmadığını sordu ve sunucuya kendi CNN modelini de denemesini önerdi. Makalenin CNN tablosunda 35 epokta kesinlik 0,932, duyarlılık 0,775; 14 epokta kesinlik 0,568, duyarlılık 0,813 idi (ekrandan, 00:50:00).
- Kablosuz sensör ağı sunumunda sonuç tablosu eğitim ve test süresini de içeriyordu (ekrandan, 01:05:00). Test süresi en kısa model lojistik regresyon (0,0060 s), en uzun model KNN (25,8755 s) oldu. Hoca, normal sınıfın diğer sınıflardan çok daha kalabalık olduğunu, bu yüzden değerlendirmenin F1 skoru üzerinden yapılması gerektiğini hatırlattı.
- Otel memnuniyeti sunumunda AIPA grafiğinin dört bölgesi şöyle yorumlandı: yüksek performanslı heyecan özniteliği ana avantajdır; düşük performanslı heyecan özniteliği iyileştirme (optimizasyon) alanıdır; düşük performanslı temel öznitelik acil eylem gerektirir; yüksek performanslı temel öznitelik endişe gerektirmez. Dinamik analizde pandemi döneminde temizliğin performans özniteliğinden temel özniteliğe, fiyatın (value) ise temelden heyecan özniteliğine kaydığı görüldü. Sunucu, zaman bilgisi olmayan kendi veri setinde zaman yerine konaklama amacını (iş, turizm, akademik, havacılık, kişisel) kullanarak DAIPA benzeri grafikler çizdi (ekrandan, 01:40:00). Hoca bu kadar kullanıcı yorumu ve puanı olan bir veriden kişiselleştirilmiş bir öneri sistemine de gidilebileceğini söyledi.
- Meme kanseri sunumunda hoca, PCA uygulanmadan alınan sonuçlarla PCA sonrası sonuçları karşılaştırdı. Fark çok küçüktü; bazı modellerde yaklaşık 0,4 puanlık kazanç, bazılarında küçük kayıp vardı. Hocaya göre önemli olan, 30 öznitelik 10 bileşene indirildiği hâlde aynı başarının korunmasıdır.
- Topluluk yöntemleri sunumunda sunucu eğitim setini iki sınıf için 80.000'er örnekle tam dengeledi, test setini dengesiz bıraktı (7.400 dolandırıcılık, 72.597 normal). Ağırlıklı ortalamada iyi modele 0,7, zayıf modele 0,3 ağırlık verdi. Bagging bütün ölçütlerde bire çok yakın sonuç verdi. Hoca bu yüksek başarının eğitim verisini tam dengelemekten kaynaklanmış olabileceğini, çoğunluk sınıfını azınlığın iki-üç katı bırakan bir alt örneklemenin problemi daha gerçekçi yapacağını söyledi.
- Hepatit C sunumunda sunucu yaş aralıkları ve enzimlerle ilgili yeni sütunlar türeterek (öznitelik mühendisliği) ve ızgara aramasıyla RF'de %99,44 doğruluk ve F1 skoru elde etti. SMOTE öncesi sonuçlar yaklaşık %80 düzeyindeydi. Hoca sonuçların neden makaleden iyi çıktığını sordu; sunucu bunu hiperparametre optimizasyonuna ve türetilen değişkenlere bağladı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
