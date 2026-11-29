# Ders 4 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci makale sunumları
  - Bu derste öğrenciler seçtikleri bir makaleyi sundu. Her sunumda önce makalenin neden seçildiği, sonra makalede yapılan çalışma, en son da sunanın makaleyi yeniden üretme ve genişletme çalışması anlatıldı. Toplam on sunum dinlendi ve her sunumdan sonra hoca soru sordu.
  - Sunumların ortak teması veri madenciliği sürecinin doğru kurulmasıydı: dengesiz veri, yeniden örnekleme (SMOTE, rastgele çoğaltma), aykırı değer temizleme (IQR, Isolation Forest), ölçekleme, öznitelik seçimi, topluluk (ensemble) yöntemleri, değerlendirme ölçütleri ve özellikle veri sızıntısı (data leakage).
- Sunum 1: Bankacılıkta müşteri kaybı (churn) tahmini
  - Veri Kaggle'daki açık bir banka müşteri veri setidir. Hedef değişken "Exited" ikili sınıftır ve ayrılan müşteri sınıfı azınlıktadır.
  - Makalede SMOTE ile azınlık sınıfı yaklaşık 8000 örneğe çıkarılmış, IQR ile yaş, kredi skoru ve ürün sayısı sütunlarında aykırı değerler atılmış, beş modelli (karar ağacı, rastgele orman, SVM, KNN, XGBoost) bir Voting Classifier kurulmuştur (ekrandan, 00:10:00). Doğruluk %90 civarında raporlanmıştır.
  - Sunanın bulduğu hatalar: satır numarası ve müşteri kimliği gibi bilgi taşımayan sütunların modele verilmesi, normalizasyon yapılmaması, SMOTE'un train/test bölmesinden önce bütün veriye uygulanması (veri sızıntısı), SMOTE'tan sonra IQR uygulanması (sentetik veri istatistiği bozar), model açıklanabilirliğinin olmaması.
  - Düzeltilmiş çalışma: One-Hot kodlama ve MinMax ölçekleme, CatBoost + LightGBM + GradientBoosting'den oluşan Voting Classifier (ekrandan, 00:15:00), 10 katlı tabakalı çapraz doğrulama. Doğru kurulumda kesinlik (precision) yaklaşık %77 çıkmıştır; makalede %86 raporlanmıştı.
  - Hard voting etiketlerin çoğunluğuna, soft voting olasılıkların ortalamasına göre karar verir. SHAP bütün veri üzerinde özniteliklerin etkisini, LIME tek bir örnek için modelin kararını açıklar. En önemli öznitelikler ürün sayısı, yaş ve aktif üyelik çıkmıştır.
- Sunum 2: Eğitimde öğrenci başarısı ve ders bırakma tahmini
  - Makale Bayes tabanlı, fonksiyon tabanlı ve çoklu model (Bagging: Random Forest; Boosting: AdaBoost, J48 temel sınıflandırıcı; Stacking: Naive Bayes, J48, MLP, lojistik meta öğrenici; Voting: Naive Bayes, J48, MLP, çoğunluk oylaması) sınıflandırıcılarını karşılaştırır (ekrandan, 00:25:00). Dört soru için dört ayrı model kurulur.
  - Makalenin veri seti kapalı olduğu için sunan iki açık veri seti kullanmıştır: biri 4424 örnek ve 35 öznitelikli ders bırakma ve akademik başarı veri seti, diğeri ana kampüs ile taşra kampüsü farkını içeren 11 öznitelikli daha küçük bir veri seti.
  - Ders bırakma probleminde 35 öznitelikten 11'i seçilmiş, 9 yaklaşım denenmiş, en iyi sonuçları Boosting (0.6316) ve AutoGluon vermiştir (ekrandan, 00:30:00). Boosting zor örneklere odaklandığı için dengesiz veride iyi çalışır. Öznitelikleri birbirine bağımlı veride Naive Bayes zayıf kalmıştır.
- Sunum 3: Kişi yeniden tanıma (person re-identification) ve PCA ile öznitelik sıkıştırma
  - Problem: bir sorgu görüntüsündeki kişinin farklı kameralardaki görüntülerini bulmak. Galeri görüntülerinden öznitelik vektörleri çıkarılır, sorgu vektörü kosinüs benzerliği ya da Öklid uzaklığıyla karşılaştırılır.
  - Zorluklar: kamera açısı, poz, aydınlatma, benzer giyimli kişiler, düşük çözünürlük, arka plan, kısmi kapanma (occlusion).
  - İncelenen makale PersonViT'tir: görüntü yamalara bölünür, Vision Transformer ile CLS öznitelik vektörü çıkarılır, triplet loss ve ID loss ile eğitilir; öncesinde etiketsiz büyük bir veri setinde DINO tarzı öz denetimli ön eğitim yapılır. Başarı ölçütleri mAP ve Rank-1'dir.
  - Sunan, Market-1501'de mAP 94.9 (makalede 95), MSMT17'de 80.0 (makalede 80.8) elde etmiştir.
  - Ek çalışma: 768 boyutlu CLS vektörü PCA ile indirgenmiştir. PCA dönüşümü yalnız eğitim verisinden hesaplanıp test verisine uygulanmıştır. 64 boyutta mAP Market-1501'de 94.5, MSMT17'de 79.4'tür; bu 12 kat sıkıştırmadır (ekrandan, 00:45:00). Kırılma 32 boyutun altında başlar.
- Sunum 4: Kredi kartı dolandırıcılık tespitinde hibrit örneklemeli topluluk sınıflandırıcıları
  - Veri ULB Machine Learning Group'un kredi kartı veri setidir: yaklaşık 285.000 işlemden yalnız 492'si dolandırıcılıktır.
  - Yeniden üretim (ekrandan, 00:55:00): Amount standartlaştırılır, Time atılır, tekrarlar silinir. RF (100), AdaBoost (50) ve KNN (5) soft voting ile birleştirilir. Senaryolar: örneklemesiz, alt örnekleme (1:1), SMOTE (1:1), SMOTE + ENN (SMOTE oranı 0.5). Raporlanan yüksek değerleri tekrarlamak için örnekleme bölmeden önce yapılmıştır.
  - Makale ve yeniden üretim neredeyse aynı sonuçları vermiştir (recall 1, doğruluk 0.9999 civarı; ekrandan, 01:00:00).
  - Hocanın uyarısı: SMOTE bölmeden önce uygulanırsa sentetik fraud örnekleri teste sızar; recall değerinin birden %100'e çıkması bunun işaretidir.
- Sunum 5: Araçlarda veri eskizleri (data sketching) ve anomali tespiti
  - Makale, otoyol verisini (HighD) reservoir sampling ile %100'den %0.4'e kadar küçültüp SVM ile kaza riski tespitinin korunup korunmadığını inceler (ekrandan, 01:30:00).
  - Reservoir sampling, uzunluğu bilinmeyen akışlardan sabit bellekle, her öğenin eşit olasılıkla ($k/n$) seçildiği bir örneklem tutar.
  - Risk ölçütleri: TTC (aynı hızla devam edilirse çarpışmaya kalan süre) ve PET (öndeki aracın bir noktadan geçişinden arkadaki aracın oraya varışına kadar geçen süre).
  - Sunan, HighD'ye erişemediği için kentsel ve kaotik trafiği içeren pNEUMA veri setini kullanmış, eksik kinematik değerleri kendisi hesaplamıştır (ekrandan, 01:25:00). SVM ile F1 0.56, XGBoost ile 0.88 elde etmiş; azınlık sınıfına ağırlık veren örneklemeyle F1'i yaklaşık %20 artırmıştır.
  - Eleştiri: etiket, girdideki TTC/PET değerlerinden belirlenmiş bir kurala dayanıyorsa model önceden belirlenmiş bir kuralı öğrenir; bu da modelleme sorusunu anlamsızlaştırır.
- Sunum 6: Bilgi güdümlü makine öğrenmesiyle yorumlanabilir kestirimci sağlık yönetimi (PHM)
  - Amaç makinelerin kalan faydalı ömrünü (RUL) tahmin etmek ve bu tahminin belirsizliğini de vermektir. Bilgi; fiziksel prensipler, istatistiksel varsayımlar ya da uzman bilgisi olabilir ve denklem, durum uzayı modeli, mimari kısıt ya da kayıp fonksiyonuna eklenen kısıtla modele katılır.
  - Veri seti NASA C-MAPSS'tir: FD001 ve FD003 daha düzenli, FD002 ve FD004 daha gürültülüdür (ekrandan, 01:45:00).
  - Sunan Wiener süreci, koşula duyarlı Wiener, Kalman filtresi, gizli Markov modeli ve hibrit Wiener'i denemiştir. Kalman filtresi ve koşula duyarlı Wiener daha iyi sonuç vermiştir. Belirsizlik için %95 güven aralığının kapsama oranı ve ortalama genişliği raporlanmıştır (ekrandan, 01:50:00).
- Sunum 7: MedMNIST v2 ile meme ultrason görüntülerinin sınıflandırılması
  - BreastMNIST: 780 görüntü (546 eğitim, 78 doğrulama, 156 test), $28 \times 28$ gri seviye. Normal ve iyi huylu 0, kötü huylu 1 olarak etiketlenmiştir.
  - Denenen modeller: basit CNN, ResNet-18/50 (makaledeki referans), MobileNetV3 Small (girdi $224 \times 224$'e büyütülüp üç kanala çoğaltılır, erken durdurma; AUC 0.781, doğruluk 0.795) ve ızgara aramalı SVM (RBF, $\gamma = 0.01$, $C = 10$; AUC 0.863, doğruluk 0.769; ekrandan, 02:00:00). Makalede en iyi sonuç Google AutoML Vision ile AUC 0.919'dur.
  - Hocanın tespiti: karışıklık matrisinde kötü huylu sınıfın 42 örneğinden yalnız 9'u doğru bulunmuşken recall 0.76 yazılamaz. Raporlanan değerler matrisle tutarlı olmalıdır.
- Sunum 8: Akıllı evlerde pekiştirmeli öğrenmeyle kendini yapılandıran siber-fiziksel saldırı tespiti
  - Makaledeki sistem (MAGPIE) veri toplama, meta veriye dönüştürme ve akıl yürütme aşamalarından oluşur. Her meta veri akışında bir Isolation Forest çalışır, birleşik anomali skoru bir risk eşiğiyle ($\theta$) karşılaştırılır, eşik pekiştirmeli öğrenmeyle sürekli ayarlanır. Ödül, k-means kümelemesinin silhouette skoruyla ölçülen kendi etiket tutarlılığıdır.
  - Sunan karar ağacı ve Naive Bayes ile geleneksel, statik bir model kurmuştur: sıfır varyanslı öznitelikler atılmış, sayısal öznitelikler 3 ve 5 aralığa ayrıklaştırılmış, %70/%30 bölünmüştür. Karar ağacı 0.91, Naive Bayes 0.78 doğruluk vermiştir (aralık sayısı 5 olunca Naive Bayes artmıştır).
  - Kavram kayması (concept drift): bir yazılım güncellemesi paket boyutlarını değiştirince statik model yanlış alarm üretir, pekiştirmeli öğrenen sistem ödül düştüğü için politikasını değiştirip yeni normale uyar.
- Sunum 9: Android uygulama izinleriyle kötü amaçlı yazılım tespiti
  - Veri seti NATICUSdroid'dir: 2010-2019 arasında toplanmış 29.000'den fazla uygulama; 14.630 iyi huylu (AndroZoo) ve 14.700 kötü amaçlı (AMD) örnek (ekrandan, 02:20:00). Dengeli bir veri setidir.
  - Temel modeller (lojistik regresyon, SVM, KNN, Naive Bayes, karar ağacı, Random Forest) ve topluluk yöntemleri (Voting: SVM, KNN, RF; Stacking: Naive Bayes dışındaki 5 model, son kestirici RF) denenmiş, %97 civarı doğruluk elde edilmiştir. İzinler birbirine bağımlı olduğu için bağımsızlık varsayan Naive Bayes en düşük sonucu vermiştir.
- Sunum 10: Öznitelik seçimi ve topluluk sınıflandırıcılarıyla diyabet tahmini
  - Makale Pima (768 kadın hasta, 8 öznitelik) ve DiaHealth veri setlerini kullanır. Eksik değerler ortalamayla doldurulur, aykırı değerler IQR ile atılır, 302 negatif ve 160 pozitif örnek rastgele çoğaltmayla 302'ye 302 yapılır. Beş öznitelik seçme algoritması (RFE, GA, PSO, GWO, Boruta) XGBoost ve LightGBM ile denenir (ekrandan, 02:30:00); en iyisi 5 öznitelikli Boruta'dır.
  - Hata: çoğaltma bölmeden önce bütün veriye yapılmıştır. Sunan önce bölüp yalnız eğitim kümesinde çoğaltınca F1'in belirgin düştüğünü göstermiştir.
  - Sunanın çatısı: KNN ile eksik değer doldurma, Isolation Forest, Quantile Transformation, SMOTE + Tomek links, RFE, yeni öznitelikler ve eşik ayarı. Aşırı dengesiz NHANES verisinde (%4 diyabet) makalenin yaklaşımı F1 = 0, sunanınki F1 = 0.32 ve duyarlılık 0.52 vermiştir (ekrandan, 02:40:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri sızıntısı
  - SMOTE ya da başka bir çoğaltma yöntemi train/test bölmesinden önce bütün veriye uygulanırsa sentetik örnekler test kümesine sızar ve başarı yapay olarak yükselir. Doğrusu önce bölmek, test kümesini tamamen ayırmak ve çoğaltmayı yalnız eğitim kümesine uygulamaktır.
  - Hoca, öğrencilerin makalelerdeki veri sızıntısına dikkat etmesini takdir etti. Bu sorunu yayınevleri ve hakemler de gözden kaçırabilir. Bu yüzden bir alanda %100'e yakın başarılar raporlanmış görünse de bunlar gerçekçi olmayabilir.
- Karışıklık matrisi her zaman gösterilmeli
  - Raporlanan recall, kesinlik ve F1 değerlerinin karışıklık matrisiyle tutarlılığı kontrol edilmelidir; tutarsızlık hesaplama ya da raporlama hatasını gösterir.
- Önce veriyi incelemek
  - Bir çalışmaya veri analiziyle başlamak (sınıf etiketlerinin dağılımı, hangi dosyanın ne içerdiği) birçok hatayı önler.
- Topluluk modelinde bileşen seçimi
  - Voting'e bütün modelleri katmak yerine en başarılı modellerin seçilmesi denenmelidir.
- Sonuç ve genelleme
  - Bir hastalığın göstergeleri farklı popülasyonlarda farklı olabilir; tek bir veri setinde eğitilen modelin bütün dünyaya genellenmesi kolay değildir.
- Sıkıştırmanın amacı ölçülmeli
  - Öznitelik boyutunu indirgeme hız için yapılıyorsa test kümesindeki arama süresinin ne kadar kısaldığı da ölçülmelidir.

## Kısa Tekrar Notları

- Doğru sıra: önce train/test bölmesi, sonra yalnız eğitim kümesinde ölçekleme, çoğaltma (SMOTE vb.) ve PCA dönüşümünün öğrenilmesi.
- SMOTE azınlık sınıfı için sentetik örnek üretir; Tomek links sınıflar arasındaki en yakın çiftlerden çoğunluk sınıfının örneğini siler.
- IQR aykırı değer yöntemi her sütuna körü körüne uygulanmamalı; anomali olmayan değerler atılabilir.
- Hard voting: etiketlerin çoğunluğu. Soft voting: olasılıkların ortalaması.
- SHAP bütün veri üzerinde, LIME tek örnek üzerinde açıklama yapar.
- Dengesiz veride doğruluk yanıltıcıdır; F1, recall ve karışıklık matrisi raporlanmalıdır.
- Naive Bayes öznitelikler arasında bağımsızlık varsayar; öznitelikleri birbirine bağlı verilerde zayıf kalır.
- Reservoir sampling: bilinmeyen uzunluktaki akıştan sabit boyutlu, eşit olasılıklı örneklem.
- PCA ile 768 boyuttan 64 boyuta inmek 12 kat sıkıştırmadır (verinin %8.3'ü).
- Etiket girdi özniteliklerinden kesin bir kuralla üretiliyorsa model yalnız o kuralı öğrenir.
- Kavram kayması: zamanla verinin dağılımı değişir, statik modeller yanlış alarm üretmeye başlar.

## Detaylı Açıklamalar

- Veri sızıntısı bu derste birkaç sunumda ortaya çıkan ortak sorundu. Churn çalışmasında SMOTE en başta bütün veriye uygulanmış, sonra %80/%20 holdout bölmesi yapılmıştı. Sentetik örnekler test kümesindeki gerçek örneklerden de türetildiği için model test verisini bir anlamda önceden görmüş oluyordu ve skorlar %90 civarına çıkıyordu. Sunan bölmeyi doğru yapıp 10 katlı tabakalı çapraz doğrulama kullandığında kesinliğin %77 civarına indiğini gösterdi. Kredi kartı çalışmasında da benzer şekilde SMOTE bölmeden önce uygulanmıştı ve recall birden 1'e çıkmıştı. Diyabet çalışmasında rastgele çoğaltma bölmeden önce yapılmıştı; sunan doğru sırayla tekrarladığında F1'in belirgin şekilde düştüğünü gösterdi.
- Churn sunumunda bir başka hata da SMOTE'tan sonra IQR uygulanmasıydı. IQR, çeyrekler açıklığına bakarak aykırı değer belirler; veri büyük ölçüde sentetik örneklerle doldurulduktan sonra bu istatistik bozulur. Ayrıca IQR'ın yaş sütununa uygulanması yaşlı müşterilerin büyük kısmının atılmasına yol açmıştı. Normalizasyon yapılmaması da ağaç tabanlı olmayan modellerde (SVM, KNN) farklı ölçeklerdeki özniteliklerin (yaş, kredi skoru, maaş) yanlış ağırlıklandırılmasına neden olur; sunan MinMax ölçekleme ile her özniteliği $[0, 1]$ aralığına getirdi.
- PersonViT sunumunda PCA, öznitelik vektörlerini sıkıştırarak hem veri tabanını küçültmek hem de sorgu ile galeri arasındaki karşılaştırmayı hızlandırmak için kullanıldı. Dönüşüm matrisi yalnız eğitim verisinden öğrenildi ve test özniteliklerine uygulandı; sonucun yalnız aynı alanda (in-domain) iyi çıkma ihtimaline karşı alanlar arası (cross-domain) testler de yapıldı ve 64 boyuta kadar başarının dramatik düşmediği görüldü.
- Karışıklık matrisi tartışmasında hoca, kötü huylu sınıfta 33 + 9 = 42 örnek olduğunu ve yalnız 9'unun doğru bulunduğunu, bu durumda o sınıfın recall değerinin $9/42 \approx 0.21$ olacağını, 0.76 yazılamayacağını gösterdi. İkinci matriste de 18 + 24 örnekten 18'i doğruysa recall %50'nin altında kalır.
- Araç anomali sunumunda reservoir sampling ve TTC/PET ölçütleri anlatıldı. Sunan, makalede risk etiketinin TTC ve PET üzerinden bir kuralla tanımlandığını, modelin girdisinde de bu değerlerin bulunduğunu, bu yüzden modelin önceden belirlenmiş bir kuralı öğrendiğini savundu. Hoca da TTC belirli bir eşiğin altında olsa bile her zaman çarpışma olmayacağını, etiketin yalnız risk anlamına geldiğini hatırlattı.
- Diyabet sunumunun sonunda hoca, farklı ülkelerden alınan veri setlerinde modelin başarısının düşmesini popülasyonlara özgü göstergelere bağladı: herkese uyan tek bir model kurmak için bütün popülasyonları kapsayan bir veri gerekir ve bu çok zordur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
