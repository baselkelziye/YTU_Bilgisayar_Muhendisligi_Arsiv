# Ders 4 Çalışma Özeti

<!-- Kayıt bir Zoom oturumudur. Ders baştan sona öğrencilerin dönem projesi sunumlarıyla geçer (proje sunumlarının ikinci haftası); hoca yeni konu anlatmaz, her sunumdan sonra soru sorar ve yöntem üzerine yorum yapar. Altyazı 00:06:29'da başlar. Sayısal sonuçlar, karelerde okunabildiği yerlerde ekrandan alınmıştır. -->

## Genel Konular

- Proje yapısı
  - Her proje aynı üç bölümden oluşur: veri analizi (sınıf dağılımı, eksik veri, aykırı değer, öznitelik ayırt ediciliği), sınıflandırma (en az üç yöntem) ve kümeleme (en az üç yöntem, etiketler gizlenerek).
  - Sunumlarda en sık kullanılan araçlar: sınıflandırmada karar ağacı, Random Forest, XGBoost/Gradient Boosting, SVM (RBF çekirdekli), k-NN, lojistik regresyon, Naive Bayes; kümelemede K-Means, aglomeratif (hiyerarşik) kümeleme, Gaussian Mixture (GMM), DBSCAN, BIRCH, spektral kümeleme.
- Ses verisinden duygu sınıflandırma (400 kayıt, 51 akustik öznitelik, 4 dengeli sınıf: kızgın, mutlu, sakin, üzgün)
  - Ölçekleri çok farklı öznitelikler (enerji ortalaması yaklaşık 0,13, tempo yaklaşık 123) StandardScaler ile ortalama 0, standart sapma 1 olacak biçimde ölçeklendi.
  - Aykırı değerler silinmedi: kızgın ya da mutlu seste uç değerler doğal bir bilgi taşır.
  - K-Means çapraz tablosu (ekrandan, 00:15:00): Küme 3 büyük oranda kızgın (74), Küme 2 büyük oranda mutlu (73); sakin ve üzgün Küme 0 ve 1'de birbirine karışık (sakin 50/38, üzgün 42/30). DBSCAN bütün noktaları gürültü (−1) saydı; mesafe tabanlı yöntemler daha uygun bulundu.
  - Sınıflandırma (%80/%20): karar ağacı yaklaşık %61, Random Forest yaklaşık %81, XGBoost yaklaşık %78. En etkili öznitelikler sıfır geçiş oranı (zero-crossing rate) ve harmonik değişim algılama (ekrandan, 00:20:00).
- Çevrim içi alışveriş satın alma niyeti (12.330 oturum, 17 öznitelik; %84,5 almayan, %15,5 alan)
  - Dengesizlik nedeniyle accuracy yerine F1'e bakıldı, sınıf ağırlıklandırması uygulandı; aykırı değerler silinmek yerine sınırlara baskılandı; en ayırt edici öznitelik PageValues (information gain).
  - Kümeleme çapraz tabloları (ekrandan, 00:30:00): aglomeratif kümeleme neredeyse bütün veriyi tek kümeye koydu (alan sınıfında 1905'e 3), ARI negatif çıktı. K-Means ve GMM'nin ARI'si birbirine çok yakın, GMM biraz önde.
- Miyokard enfarktüsü komplikasyonları (yaklaşık 1700 hasta, 111 öznitelik, 12 hedef; seçilen hedef ölüm sonucu)
  - Eksik oranı %40'ı aşan 5 sütun atıldı (106 öznitelik); kalan eksikler KNN Imputer ($k=5$) ile dolduruldu (ekrandan, 00:35:00).
  - Dengesizlik için maliyet duyarlı sınıf ağırlıkları ve yalnız eğitim verisine SMOTE; RF, XGBoost, LightGBM, GridSearchCV.
  - Çok sınıflı modelde recall düşük kaldı; "yaşıyor" ve "diğer bütün sonuçlar" olarak ikili probleme geçince skorlar yükseldi.
  - Kümeleme (6 küme, siluet analiziyle): aglomeratif ARI 0,286, Birch 0,109, K-Means 0,063; üç yöntemin etiketlenmiş doğruluğu aynı (0,862941) (ekrandan, 00:40:00).
- Simüle düşme ve günlük aktiviteler (17 gönüllü, 6 sensör, 36 aktivite: 16 günlük, 20 düşme; 3060 örnek)
  - $6 \text{ sensör} \times 12 \text{ sinyal} \times 7 \text{ istatistik} = 504$ öznitelik; ANOVA F ile en iyi 80'i seçildi. Aykırı değerler IQR sınırlarına kırpıldı (winsorization).
  - Sınıflandırma (36 sınıf): Random Forest %99,51, SVM %99,02, k-NN ($k=1$) %98,53; ikili görevde hepsi %99'un üstünde. Kümeleme: K-Means ARI yaklaşık 0,72, aglomeratif yaklaşık 0,68, DBSCAN yaklaşık 0,35 (ekrandan, 00:50:00).
- Pulsar sinyal tespiti (yaklaşık 18 bin aday, 8 öznitelik, yaklaşık 1'e 10 dengesizlik)
  - RF öznitelik önemi (ekrandan, 00:55:00): Profile_skewness 0,3633 ve Profile_kurtosis 0,2071 en ayırt ediciler; DM_skewness en zayıf (0,0383).
  - Karar ağacında entropi, dengesiz veride Gini'den daha yüksek F1 verdi. SMOTE oranları denendi; maliyet duyarlı öğrenme ve eşik optimizasyonuyla Extra Trees F1 0,8952'ye çıktı.
- Mikrobiyal kütle spektrometresi (MALDI-TOF) ile bakteri türü (571 örnek, 1300 öznitelik, 20 sınıf, sınıf başına 11-60 örnek)
  - Isolation Forest (kontaminasyon %5) 29 şüpheli örnek buldu (ekrandan, 01:15:00). Öznitelik ayırt ediciliği mutual information ve ANOVA F ile ölçüldü.
  - 5 katlı çapraz doğrulama: HistGradientBoosting yaklaşık %90, Random Forest %88,79, SVM yaklaşık %75.
  - PCA 1300'den 258 boyuta (%95 varyans) indirdi; 20 kümede en iyi K-Means doğruluğu yalnız %26,09 (ekrandan, 01:20:00).
- Dermatoloji (6 cilt hastalığı, 34 öznitelik: klinik ve histopatolojik bulgular, 0-3 puanlı)
  - Histopatolojik öznitelikler klinik bulgulardan daha ayırt edici; en çok karışan sınıflar seboreik dermatit ve pityriasis rosea.
  - 10 katlı stratified CV: SVM 0,97, RF 0,95, GB 0,90. Kümeleme: aglomeratif (Ward) ARI 0,9029, NMI 0,9109; GMM 0,8447/0,8896; K-Means 0,7061/0,8678; siluet üçünde de yaklaşık 0,22-0,24 (ekrandan, 01:35:00).
- Semeion el yazısı rakamlar (16×16 ikili görüntü, 256 piksel özniteliği, 1593 örnek, 10 dengeli sınıf)
  - SVM en iyi sınıflandırıcı; 5 rakamı en çok karışan sınıf. Kümelemede ($k=10$, çoğunluk oylamasıyla etiketleme) K-Means yaklaşık %56, en iyisi aglomeratif.
- EEG ile epilepsi nöbeti sınıflandırma (16 kanal, 8000 örnek, 4 dengeli sınıf)
  - Ani sıçramalar nöbetin kendisi olduğu için aykırı değerler silinmedi. k-NN ($k=5$) yaklaşık %97 ile en iyi; kümeleme %41-50 aralığında kaldı.
- Ses verisinden Parkinson tespiti (756 kayıt, 753 akustik öznitelik, hasta başına 3 kayıt; %25 sağlıklı, %75 hasta)
  - Aynı hastanın kayıtları hem eğitimde hem testte olursa veri sızıntısı olur; GroupShuffleSplit ile hasta bazlı ayrım yapıldı (%25 test) (ekrandan, 01:55:00).
  - Sınıflandırmada 60, kümelemede 40 öznitelik (ANOVA F); Random Forest makro F1 0,74; kümelemede en iyi aglomeratif, ARI yalnız 0,29.
- Öğrencinin okulu bitirme/bırakma durumu (yaklaşık 4400 öğrenci, 36 öznitelik, 3 sınıf)
  - Information gain'e göre en önemli öznitelikler 2. dönem onaylanan kredi sayısı ve 2. dönem not ortalaması (ekrandan, 02:10:00). En iyi sınıflandırıcı Random Forest; kümelemede yorumlanabilirlik açısından en iyi GMM.
- Boşanma tahmini anketi (170 kişi, 54 soru, cevaplar 0-4; iki sunum)
  - 5 katlı CV (ekrandan, 02:20:00): Random Forest ve XGBoost accuracy 0,9765, F1 0,9745; karar ağacı 0,9412. İkinci sunumda (%70/%30) üç sınıflandırıcı da %100'e ulaştı; veri çok kolay ayrışıyor.
- Oltalama (phishing) web siteleri (11.055 site, 30 öznitelik, değerler −1/0/1)
  - −1'in oltalama sitesi olduğu, makale ve özniteliklerin sınıf ortalamaları karşılaştırılarak bulundu. En ayırt edici öznitelik SSL_final_state.
  - 5 katlı CV (ekrandan, 02:35:00): Random Forest 0,9684, Decision Tree 0,9522, Gradient Boosting 0,9450, SVM 0,9446, k-NN 0,9375, lojistik regresyon 0,9228, Naive Bayes 0,6055.
  - Kategorik veride Öklid mesafesi anlamlı olmadığı için kümeleme kötü sonuç verdi.
- Kredi kartı sahtekârlığı (284.807 işlem, 492 sahtekârlık, %0,17)
  - Model hepsine "normal" dese bile yaklaşık %99,8 doğruluk alır; accuracy tek başına kullanılamaz. SMOTE yalnız eğitim setine uygulandı.
  - Lojistik regresyon 1423 normal işlemi sahtekârlık sandı, Random Forest yalnız 49 (yaklaşık 29-30 kat fark); en uygun model Random Forest.
- CNAE-9 metin verisi (1080 iş tanımı, 856 kelime frekansı özniteliği, 9 dengeli sınıf, matrisin %99,22'si sıfır)
  - Naive Bayes yaklaşık %93 ile en iyi (k-NN en iyi $k=10$'da yaklaşık %87). Seyrek veri için PCA yerine TruncatedSVD (100 bileşen) kullanıldı (ekrandan, 02:55:00); kümelemede en iyisi spektral kümeleme.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hold-out yerine k katlı çapraz doğrulama
  - Tek bir %80/%20 bölmede yalnız %20'lik parça bir kez teste girer. 5 katlı çapraz doğrulamada her parça bir kez test olur, yani her örnek bir kez test edilir.
  - Tek bölme (hold-out) daha çok derin öğrenmede kullanılır, çünkü modeller ağırdır ve çok kez eğitilemez. Klasik makine öğrenmesi modelleri hafif olduğundan k katlı doğrulama tercih edilmelidir.
  - Ön elemede 5 katlı CV yapıp son modelleri tek bölmeyle değerlendirmek ters bir sıralamadır; asıl değerlendirme çapraz doğrulamayla yapılmalıdır.
- Kümelemede şüphe uyandıran yüksek başarı
  - Kümelemede bir eğitim yoktur; sınıflandırmaya çok yakın ya da ondan iyi bir kümeleme doğruluğu görülürse veri sızıntısı (data leakage) olup olmadığı sorgulanmalı, kümelemenin karışıklık matrisi incelenmelidir.
- Etiket varken kümeleme değerlendirmesi
  - Siluet gibi iç ölçütler etiket yokken kullanılır. Etiket bilgisi varsa, kümeleme bittikten sonra her kümeye ad verme (labeling) aşamasında kullanılabilir ve buradan doğruluk ya da F skoru hesaplanabilir.
- Bire karşı hepsi (one-against-all) yaklaşımının devamı
  - Önce sağlıklıları hastalardan ayırmak bir one-against-all çözümüdür. Bunun devamında, hasta denen örnekleri alt sınıflara ayırmak için ikinci bir sınıflandırıcı kurulmalıdır.
- Hasta bazlı bölme
  - Aynı hastanın bir kaydını eğitime, bir kaydını teste koymamak çok önemlidir.
- Kategorik ve sayısal veri ayrımı
  - 0-4 arası değer alması bir özniteliğin sayısal olduğunu göstermez; A, B, C, D, E gibi kategoriler olabilir. Kategorik veride mod bulunur, ortalama hesaplanmaz. Önce özniteliklerin ne anlama geldiği öğrenilmelidir.
- Etiketleme maliyeti ve yarı eğiticili öğrenme
  - Biyomedikal verilerde eğiticili öğrenme kümelemeden çok daha başarılıdır, ama etiketleme pahalıdır. Etiketleme sürecini hızlandıran yarı eğiticili (semi-supervised) yöntemlere de bakılmalıdır.
- Kolay veri setleri
  - Sınıfları kolay ayrışan veri setlerinde eğitim verisinin miktarı azaltılarak da deneme yapılmalıdır.

## Kısa Tekrar Notları

- Dengesiz veride accuracy yanıltıcıdır; F1, recall, precision ve PR eğrisi kullanılır.
- Dengesizliğe çözümler: sınıf ağırlıklandırma (maliyet duyarlı öğrenme), SMOTE (yalnız eğitim setinde), eşik optimizasyonu, problemi ikili hale getirme.
- Aykırı değer her zaman hata değildir: duygu, nöbet ya da klinik verilerde uç değerler bilgi taşır; silmek yerine korumak ya da kırpmak (winsorization) tercih edilebilir.
- Ölçek farkı büyük özniteliklerde StandardScaler (ortalama 0, standart sapma 1) ya da RobustScaler kullanılır; ölçekleyici yalnız eğitim verisine uydurulur.
- Öznitelik seçimi: Random Forest öznitelik önemi, information gain / mutual information (doğrusal olmayan ilişkiler), ANOVA F (doğrusal), ki-kare (frekans verisi).
- Yüksek boyutta kümeleme öncesi boyut indirgeme: PCA, seyrek matriste TruncatedSVD.
- Etiketli veride kümeleme dış ölçütlerle (ARI, NMI, purity, çoğunluk etiketlemesiyle doğruluk) değerlendirilir; siluet ve Davies-Bouldin iç ölçütlerdir.
- Klasik ML modellerinde k katlı çapraz doğrulama; aynı kişiye ait kayıtlar gruplanarak bölünür (GroupShuffleSplit).
- Kümeleme doğruluğu beklenmedik yüksekse veri sızıntısını kontrol et.

## Detaylı Açıklamalar

- **Değerlendirme tasarımı.** Hocanın neredeyse her sunumdan sonra sorduğu soru veriyi nasıl böldüğüydü. Sunumların çoğu tek bir %80/%20 bölme kullandı. Hoca, klasik makine öğrenmesi modellerinin hafif olduğunu, bu yüzden 5 katlı çapraz doğrulamanın rahatça uygulanabileceğini ve bunun her örneği bir kez teste soktuğunu vurguladı. Bir sunumda 5 katlı CV yalnız modelleri elemek için kullanılmış, en iyi üç model sonradan tek bölmeyle yeniden değerlendirilmişti; hoca bunun tersinin doğru olduğunu söyledi. Parkinson sunumunda her hastadan üç kayıt olduğu için GroupShuffleSplit ile hasta bazlı bölme yapılması, aynı hastanın kaydının hem eğitimde hem testte olmasıyla oluşacak sızıntıyı önlediği için hoca tarafından özellikle takdir edildi.
- **Dengesiz veri.** Alışveriş niyeti (%15,5 alan), pulsar (yaklaşık 1'e 10), miyokard enfarktüsü (çoğunluk "yaşıyor"), Parkinson (%75 hasta) ve kredi kartı (%0,17 sahtekârlık) veri setleri dengesizdi. Kredi kartı örneği konuyu en açık biçimde gösterir: her işleme "normal" diyen bir model hiç öğrenmeden yaklaşık %99,8 doğruluk alır. Bu yüzden F1 ve precision-recall öne çıkar. SMOTE ile azınlık sınıfı için $k=5$ komşunun arasından sentetik örnekler üretildi; eğitim setindeki 227.451 normal işleme eşit sayıda sahtekârlık örneği elde edildi. SMOTE'un yalnız eğitim verisine uygulanması, test setinin gerçek dağılımı yansıtması için şarttır. Miyokard enfarktüsü sunumunda çok sınıflı modelin recall değerleri düşük kalınca problem "yaşıyor / diğer" ikili problemine çevrildi; hoca bunun bir one-against-all çözümü olduğunu, devamında hasta grubunun alt türlerini ayıran ikinci bir sınıflandırıcı gerektiğini belirtti.
- **Kümelemenin değerlendirilmesi.** Kümeleme bölümünde etiketler gizlendi, kümeleme bittikten sonra kümeler gerçek sınıflarla karşılaştırıldı (çapraz tablo, ARI, NMI, purity, çoğunluk oylamasıyla etiketleme). Alışveriş verisinde aglomeratif kümeleme hemen hemen bütün oturumları tek kümeye topladı; bu durumda ARI negatif çıkar, yani eşleşme rastgele beklenenden de kötüdür. Pulsar sunumunda K-Means'in yaklaşık 0,93 doğruluk vermesi üzerine hoca, eğitim olmayan bir yöntemde bu kadar yüksek başarının şüpheli olduğunu, veri sızıntısı olup olmadığının ve kümelemenin karışıklık matrisinin incelenmesi gerektiğini söyledi. Dermatoloji sunumunda yalnız siluet değerine bakılmasına karşılık hoca, etiket bilgisi varken bunun kümeleme sonrasında adlandırma aşamasında kullanılıp doğruluk ya da F skoru hesaplanabileceğini, iç ölçütlerin asıl olarak etiket yokken kullanıldığını hatırlattı.
- **Verinin anlamını bilmek.** Boşanma anketinde 0-4 arası cevaplar sayısal öznitelik gibi işlenmişti. Hoca bunların kategorik olabileceğini, kategorik veride ortalama değil mod hesaplanacağını söyledi; soruların anlamının veri deposunda verildiğini, ölçek sıklık bildirdiği için sayısal kullanımın da savunulabileceğini, ama bunun sunumda tartışılması gerektiğini ekledi. Oltalama sunumunda ise sonuç sütunundaki −1 ve 1'in hangi sınıfa karşılık geldiği veri setinde yazmıyordu; sunan öğrenci kaynak makaleden öznitelik kurallarını (ör. URL uzunluğu 75 karakterden fazlaysa oltalama, 54'ten azsa meşru) bulup sınıf ortalamalarıyla eşleştirerek −1'in oltalama olduğunu gösterdi. Hoca bu çabayı örnek gösterdi. CNAE-9 sunumunda ise kelime sütunlarının ve sınıfların adları verilmediği için karışan sınıflar üzerine yorum yapılamadığı not edildi.
- **Eğiticili ve eğiticisiz öğrenme karşılaştırması.** Hemen bütün sunumlarda sınıflandırma kümelemeden belirgin biçimde daha başarılı oldu (bakteri verisinde %90'a karşı %26, Parkinson'da F1 0,74'e karşı ARI 0,29). Sınıflar geometrik olarak iç içe geçtiğinde ya da sınıf sayısı yüksek olduğunda (20 bakteri türü) mesafe tabanlı kümeleme gerçek sınıf sınırlarını bulamaz. Hoca EEG sunumunun ardından, etiketlemenin pahalı olduğu biyomedikal alanda yarı eğiticili öğrenmenin bir orta yol olduğunu belirtti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
