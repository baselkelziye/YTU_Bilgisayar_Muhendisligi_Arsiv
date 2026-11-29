# Ders 1 Çalışma Özeti

## Genel Konular

- Makine öğrenmesinde yeni problemler ("ML v2")
  - Dersin ilk bölümü, son yıllarda öne çıkan problem türlerini ve çözüm yaklaşımlarını kısa kısa tanıtır: aktif öğrenme, yarı eğiticili öğrenme, öğrenme transferi, çok görevli eğitim, hiperparametre optimizasyonu, aktif örnekleme, insan-makine işbirliği, az örnekle eğitim, veri zenginleştirme ve makine öğrenmesi algoritmalarını kandırma. Hoca bu yaklaşımların ileride proje ve tezlerde işe yarayabileceğini söyledi.
- Aktif öğrenme (active learning)
  - Tanım: eğitim örneklerinin etiketleri başta belli değildir; algoritma etiketini istediği örnekleri kendisi seçer. Amaç etiketleme maliyetini azaltmak, yani tüm eğitim kümesi yerine bir kısmıyla, tüm kümeyle elde edilene yakın (ya da daha yüksek) test başarısına ulaşmaktır.
  - Adımlar (ekrandan, 00:15:00):
    - A: Küçük bir eğitim setiyle (E) başla; eğitim kümesinin az bir kısmının etiketlerini iste.
    - B: Bir model üret; bu modelle etiketsiz eğitim örneklerine (EE) dair tahminleri üret.
    - C: Tahminlere göre (tahmin varyasyonuna göre) bu örneklerden bir kısmını seç ve etiketlerini iste; seçilenleri EE'den çıkar, E'ye ekle.
    - B ve C adımlarını tekrar et.
  - Sayısal senaryo (ekrandan, 00:25:00): 10K örnek, her adımda 100 etiket istenir. 1. adım: 100 etiketli, M1, 9900 etiketsiz; 2. adım: 200, M2, 9800; 3. adım: 300, M3, 9700; 33. adım: 3300, M33, 6700; 99. adım: 9900, M99, 100; 100. adım: 10K, M100, 0. Test kümesinde M33 ile M100 arasındaki fark küçükse, 3300 etiketle tüm veriye yakın başarı elde edilmiş olur.
  - Seçim stratejileri: rastgele seçim (temel karşılaştırma eğrisi) ya da tahmin varyasyonuna göre seçim. Sınıflandırmada bir topluluğun (ör. 10 ağaçlı random forest) temel öğrenicileri aynı kararı veriyorsa örnek "kolay", farklı kararlar veriyorsa "zor" sayılır. Topluluk yoksa tek modelin sınıf olasılıkları kullanılır: %90-%5-%5 kolay, %33-%33-%34 zor bir örnektir. Gerçek etiketler bilinmez, yalnız tahminler kullanılır.
  - Regresyonda tahmin varyasyonu, temel regresörlerin tahminlerinin varyansıyla ölçülür. Kayıp fonksiyonu kullanılamaz, çünkü örneğin etiketi yoktur.
- Yarı eğiticili öğrenme (semi-supervised learning)
  - Modelin oluşturulmasında etiketli verilerin yanında etiketsiz verilerin de kullanılmasıdır. Etiketli verilerle etiketsizlerin etiketleri tahmin edilir; tahmini etiketli ve orijinal etiketli örneklerle yeni model kurulur.
  - Tek adımda (batch) tahmin, doğrusal bir sınırı pek değiştirmez. İteratif yaklaşımda önce etiketli örneklere yakın etiketsiz örnekler etiketlenir, sonra onlara yakın olanlar; böylece etiket adım adım yayılır.
  - Kullanım durumu: etiketleme bütçesi bitmiştir, yeni etiket alınamaz; elde kalan etiketsiz veriden de yararlanmak istenir.
- Öğrenme transferi (transfer learning)
  - Bir problemi çözdükten sonra benzer bir problemi sıfırdan çözmek yerine önceki verileri, modelleri ve parametreleri kullanmaktır. Veri, tüm model, görüntüler için CNN filtreleri, metinler için kelime vektörleri transfer edilebilir.
  - Günümüzdeki tipik yapı: büyük derlemle önceden eğitilmiş (pretrained) modeller (BERT, RoBERTa, GPT) temsil öğrenir; son kullanıcının görevine ince ayar (fine-tuning) yapılır. Etiketli veri azken genelde başarılıdır.
- Çok görevli eğitim (multi-task learning)
  - Aynı anda birbiriyle ilişkili birden fazla görevi tek modelde öğrenmektir. Örnek (ekrandan, 00:50:00): bir görüntü ortak bir kodlayıcıdan (encoder) geçer; anlamsal bölütleme, örnek (instance) bölütleme ve derinlik kod çözücüleri (decoder) ayrı çıkışlar üretir; görev belirsizlikleriyle ağırlıklanan kayıplar toplanarak çok görevli kayıp elde edilir.
  - Paylaşılan ağırlıklar sayesinde bir görevde öğrenilen bilgi diğerine katkı verir. Az örneği olan görev bundan daha çok yararlanır. NLP Decathlon gibi çalışmalarda farklı NLP görevleri tek bir giriş formatına çevrilip tek modelde eğitilir.
  - Deney (ekrandan, 00:55:00): 2 boyutlu, 2 sınıflı, birbiriyle ilgisiz 5 veri kümesi, 10 gizli nöronlu tek bir YSA. Görev kimliği ek giriş olarak verilir. Tek ağdaki başarı ayrı ağlara göre çoğunlukla biraz düşer, bazen artar; büyük bir kayıp yoktur.
- Hiperparametre optimizasyonu
  - Süreç: veri eğitim ve teste bölünür; eğitim kümesi de eğitim ve doğrulama (validasyon) kümesine bölünür; en iyi hiperparametreler doğrulama kümesiyle bulunur; sonra eğitim ve doğrulama birleştirilip model bu hiperparametrelerle eğitilir ve testte değerlendirilir.
  - Izgara (grid) arama: 3 hiperparametre, her biri 10 değer, 10^3 = 1000 deneme gerekir. Eğitim saatler sürüyorsa pratikte yapılamaz.
  - Azaltma yolları: değer sayısını düşürmek, bilinen bir hiperparametreyi sabitlemek, hiperparametreleri teker teker (diğerleri sabitken) optimize etmek. Sonuncusu 10^3 yerine 10 × 3 = 30 deneme ister ama denenmeyen çok büyük bir alan bırakır.
  - Rastgele arama: olası kombinasyonlardan rastgele bir alt küme denenir.
  - Bayes optimizasyonu: eldeki deneme sonuçlarına göre en fazla iyileşmeyi sağlayacağı tahmin edilen değer denenir; sonuç geldikçe tahmin güncellenir.
- Aktif örnekleme (active sampling)
  - Aktif öğrenmede var olan etiketsiz örneklerin etiketleri istenir; aktif örneklemede ise model kullanıcıdan uzayın belirli bir bölgesinden yeni örnek (girdi ve etiketi) ister. Temel öğrenicilerin tahmin varyansının en yüksek olduğu bölge seçilir.
- İnsan-makine işbirliği (human-in-the-loop, weak supervision)
  - İnsanlar etiket verebilir, tahminleri düzeltebilir, tahminler arasından seçim yapabilir, kural verebilir (ör. "kedilerin kuyruğu vardır"). Makineler hızlıdır ama daha az doğrudur.
  - Video etiketleme: insan bazı kareleri etiketler, aradaki kareleri makine interpolasyonla doldurur, insan düzeltir. Hareket doğrusal ve kare aralığı kısaysa iyi çalışır (araba kolay, sinek zor).
  - Çeviri: otomatik çeviri + insanlarca düzeltme. Weak supervision için Snorkel aracı anıldı.
- Az sayıda örnekle eğitim
  - Slayttaki alıntıya göre (ekrandan, 01:30:00) eğitim verisi problem uzayını yoğun örnekliyorsa her problem örüntü tanıma problemine dönüşür; asıl zor olan, seyrek örnekten genelleme (extrapolation) yapabilmektir.
  - One-shot: her sınıf için tek eğitim örneği. Zero-shot makine çevirisi (ekrandan, 01:35:00): A→B ve B→C paralel derlemi var, A→C yok. Tek bir ortak model tüm dil ikililerini öğrenir; aynı anlamlı farklı dillerdeki cümleler benzer temsillere düşer, böylece A→C çevirisi de yapılabilir.
- Veri zenginleştirme (data augmentation)
  - Görüntü: rastgele kırpma, ayna yansıması, renk değişimi, kenar bulma gibi dönüşümler eğitim sırasında (online) rastgele uygulanır. Ağ aynı örneği iki kez görmediği için aşırı öğrenme (overfit) azalır. GAN ile üretilen yapay görüntüler de anıldı.
  - Metin: parafraz, eş anlamlı kelime değişimi, geri çeviri (back translation; Türkçe → başka dil → Türkçe).
  - Genel veri: aynı sınıftan iki örneğin arasından yeni örnek üretmek (SMOTE). SMOTE-IPF, k parçada eğitilen modellerin tutarsız tahmin ettiği örnekleri eleyerek sınırları yumuşatır (ekrandan, 01:40:00). Metinlerde aynı işlem BERT temsil uzayında (768 boyut) yapılabilir.
- Makine öğrenmesi algoritmalarını kandırma (adversarial attacks)
  - Bir papağan görüntüsüne özel hazırlanmış, gözle fark edilmeyen gürültü eklenince Inception V3 görüntüyü %90 olasılıkla "kitaplık" diye sınıflandırır. Kameraları kandıran desenli tişörtler, metinde birkaç kelimeyi değiştirerek duygu sınıflandırıcısının kararını tersine çevirmek ve tek piksel saldırıları da örnek verildi.
  - Ders noktalarına henüz eklenmemiş ama araştırılması önerilen başlıklar: self-supervised learning, contrastive learning, self-training (ekrandan, 01:45:00).
- Proje ilerleme görüşmeleri (adsız teknik geri bildirimler)
  - Önceden eğitilmiş CNN ve BERT temsillerinin random forest ve boosting girdisi olarak kullanılması; Improved Space için temsil boyutlarının (ör. BERT'te 768) özellik olarak alınması.
  - Parafraz (T5, Pegasus) ile yapay metin örneği üretimi ve yapay örneklerin eğitime verilme sırasının etkisi.
  - Sabit yapılı karar ağaçlarında hata-parametre yüzeyleri.
  - Online ağaçlardan (Hoeffding tree) topluluk kurma.
  - CNN topluluklarında self-training ile çeşitlilik.

## Hocanın Özellikle Vurguladığı Kısımlar

- Aktif öğrenmede istenen eğri
  - Rastgele seçimde de eğitim kümesi büyüdükçe test başarısı artar. Aktif öğrenmenin anlamlı olması için aktif seçim eğrisinin rastgele eğrinin üstünde olması, yani daha az etiketle hızla yüksek başarıya çıkması gerekir.
- Önce kolay mı, önce zor mu?
  - Deneylerde önce kolay örnekleri eklemek iyileştirmedi; önce zor örnekleri eklemenin yararlı olduğu veri kümeleri var ama hepsinde değil (ekrandan, 00:40:00). Bazı veri kümelerinde az örnekle tüm veriden daha yüksek test başarısı görüldü; hoca bunu o veri kümelerinin iyi modellenemediğinin işareti saydı.
- Etiketsiz örnekte kayıp hesaplanamaz
  - Regresyonda zorluk ölçüsü olarak kayıp fonksiyonu önerisine hoca "etiket yok" diye itiraz etti; doğru ölçü, temel regresörlerin tahminlerinin varyansıdır.
- İlk eğitim kümesinin seçimi önemlidir
  - Hepsi aynı sınıftan seçilirse kötü olur. Sınıf bilgisi olmadığından en makul yol rastgele seçimdir; sınıf oranları orijinale benzer kalır. Süreç yerel bir optimizasyon olduğu için farklı başlangıçlar farklı sonuçlara götürür.
- Veri zenginleştirme aşırı öğrenmeyi önler
  - Hoca bunun ileriki çalışmalar için akılda tutulmasını istedi: dönüşümler eğitim sırasında rastgele uygulandığından ağ aynı veriyi iki kez görmez ve bir noktaya "çökmez". ImageNet başarısının önemli etkenlerinden biri budur.
- Makineleri kandırmak önemlidir
  - Kararları makinelere bırakacaksak bu tür saldırılara karşı dikkatli olmak gerekir.
- Proje geri bildirimlerinde öne çıkan ilkeler
  - Gerçek olamayacak kadar iyi sonuçlar (ör. test başarısının %10'dan %70'e çıkması) eğitim-test sızıntısı belirtisidir. Test kümesi küçültülmemeli, orijinal test kümesi kullanılmalıdır.
  - Topluluk için çeşitlilik şarttır: birbirinin aynısı 10 ağaç, tek bir ağaçla aynı işi görür.

## Kısa Tekrar Notları

- Aktif öğrenme: etiketsiz havuzdan hangi örneklerin etiketinin isteneceğini model seçer; amaç az etiketle yüksek başarı.
- Döngü: küçük E ile başla → model → EE tahminleri → tahmin varyasyonuna göre seç → etiket iste → tekrar.
- Tahmin varyasyonu: sınıflandırmada temel öğrenici oylarının uyuşmazlığı ya da sınıf olasılıklarının dağınıklığı; regresyonda tahminlerin varyansı.
- Aktif öğrenmenin hiperparametreleri: ilk küme, adım başına eklenen örnek sayısı, durma noktası.
- Yarı eğiticili: etiketsiz veriye tahmini etiket verip eğitime katmak; iteratif yaklaşımda yakın örneklerden başlanır.
- Transfer: pretrained model + fine-tuning; az etiketli veride güçlü.
- Çok görevli: ilişkili görevler, paylaşılan ağırlıklar, toplam kayıp.
- Grid arama 10^3, teker teker optimizasyon 10 × 3; rastgele arama; Bayes optimizasyonu en umutlu noktayı dener.
- Aktif örnekleme: model, varyansın yüksek olduğu bölgeden yeni örnek ister.
- İnsan-makine: insan az sayıda kareyi etiketler, makine interpolasyonla doldurur.
- Zero-shot çeviri: ortak temsil uzayı sayesinde paralel derlemi olmayan dil ikilisi çevrilebilir.
- Veri zenginleştirme: görüntüde online dönüşümler, metinde parafraz ve geri çeviri, genel veride SMOTE.
- Adversarial: gözle görülmeyen gürültüyle model kandırılabilir.

## Detaylı Açıklamalar

- Aktif öğrenmenin sorularına derste verilen cevaplar
  - İlk eğitim seti önemlidir; rastgele seçmek sınıf dağılımını korur. Kümeleme gibi yöntemler denenebilir ama sınıf bilgisi olmadığı için başlangıçta çok doğru bir şey yapmak güçtür.
  - Tahmin varyasyonunun çok mu az mı olduğu örneklerin seçileceği, B-C döngüsünün ne zaman duracağı ve her adımda ne kadar örnek ekleneceği deneysel sorulardır; aktif öğrenmenin hiperparametreleri gibi düşünülebilir.
  - Örnek çizimde (ekrandan, 00:30:00) üç sınıflı bir veri kümesinde 12 kadar etiketli örnek (üçgen) var. Seçilen örnekler (yuvarlak) sınıfların birbirine yaklaştığı belirsiz bölgede yoğunlaşır; algoritma karar sınırını nereden çekeceğinden emin olmadığı bölgeden etiket ister.
  - Deney grafiklerinde eğitim kümesi 20 parçaya bölünmüş, her adımda bir parça eklenmiş, 20. adımda iki eğri de tam eğiticili (supervised) başarıda buluşmuştur. CMC ve balance-scale gibi veri kümelerinde tüm veriyi kullanmak, başlangıçtaki az veriden daha kötü sonuç vermiştir.
- Yarı eğiticili öğrenme deneyleri
  - Üç durum karşılaştırıldı: yalnız etiketli verilerle (supervised), tek adımda tahmin edip ekleme (batch semi-supervised), adım adım ekleme (iteratif semi-supervised). Bulgular (ekrandan, 00:45:00): tahmini etiketleri hiç kullanmamanın da, tek seferde tahminin de, iteratif tahminin de diğerlerinden iyi olduğu sonuçlar vardır; iteratif tahminde nerede durulacağı belirleyicidir. Her veri kümesinde işe yarayan bir yaklaşım yoktur.
- Çok görevli eğitim deneyinin ayrıntısı
  - Aktarılan ilk denemede birinci veri kümesinin test başarısı tek başına 0.9067 iken ortak ağda 0.8667'ye düştü; ikinci veri kümesinde 0.5017'den 0.4785'e indi (ekrandan, 00:55:00). Bazı veri kümelerinde ise artış oldu (ör. üçüncü kümede 0.6923'ten 0.7343'e).
  - Açık araştırma soruları: bir ağa kaç görev sıkıştırılabilir? Ağın karmaşıklığı ile öğrenebildiği veri kümesi sayısı arasında nasıl bir ilişki vardır?
- Hiperparametre optimizasyonunda teker teker arama örneği
  - Önce B = 0.5 ve C = 0.5 sabitken A aranır (en iyi 0.7 çıksın); sonra A = 0.7 ve C = 0.5 sabitken B aranır (0.3 çıksın); son olarak A = 0.7 ve B = 0.3 sabitken C aranır (0.6 çıksın). Deneme sayısı çarpım yerine toplam olur.
  - Ders sonrası not: slayttaki "0:0.1:1" gösterimi 0'dan 1'e 0.1 adımla 11 değer verir; bu durumda tam arama tam olarak 11^3 = 1331 denemedir. Hoca her hiperparametreyi yaklaşık 10 değerli kabul ederek 10^3 dedi.
- Proje ilerleme görüşmelerinden teknik dersler
  - Önceden eğitilmiş temsillerle topluluk: Inception V3 (299 × 299 girdi) ve BERT çıktıları RF ve boosting'e verildi. Doğrulama kaybı düşmüyorsa aşırı öğrenme vardır; düzenlileştirme (regularization) ve erken durdurma düşünülmeli. Çok sınıflı bir veri kümesi iki "süper sınıfa" indirgenmişse sınıf oranları da raporlanmalı, yoksa %90 gibi bir doğruluğun anlamı değerlendirilemez. Improved Space için özellik uzayı, temsilin boyutlarıdır: Iris'te 4 özellik varsa BERT temsilinde 768 özellik vardır.
  - Parafrazla yapay örnek üretimi: önceden parafraz için ince ayar yapılmış T5 ve Pegasus modelleri kullanılır. Hoca 2, 5, 10 kat artırma yerine 0.25, 0.5, 1 ve 2 oranlarını önerdi: 1000 örnekten 250'si parafraz edilirse 1250, 500'ü edilirse 1500, hepsi bir kez edilirse 2000, hepsi ikişer kez edilirse 3000 örnek olur. Büyük veri kümelerinde eğitim kümesi 1000 örneğe indirilebilir ama test kümesi orijinal haliyle kalmalı ve eğitimden tamamen ayrı olmalıdır. Veri kümeleri farklı sınıf sayılarında (10, 5, 2) ve dengeli/dengesiz seçilmelidir. Karşılaştırma, tüm veriyle değil aynı küçük orijinal kümeyle yapılmalıdır; tüm veriyle karşılaştırmak adil olmaz.
  - Karar ağacı hata-parametre yüzeyi: ağaç yapısı sabittir (derinlik 1-2-4-8 düğüm), 2 sınıf ve 2 boyut korunur, veri kümesi yaklaşık 10 bölgeyi aşmamalıdır. Her düğüme farklı özellik ve eşik değerleri konarak bütün olası ağaçlar üretilir; her biri için eğitim ve test başarısı hesaplanır. Böylece iki yüzey oluşur. Yüzeyler t-SNE ile iki boyuta indirilip noktalar başarıya göre renklendirilebilir. Ağacı kütüphaneyle kurup değerlerini değiştirmek ya da if-else ile sıfırdan yazmak arasında fark yoktur.
  - Online ağaçlardan topluluk: Hoeffding ağacı, örnekler farklı sırada gelse de aynı ağacı üretmeye çalışacak biçimde tasarlanmıştır. Bu yüzden sıra değiştirerek çeşitlilik elde edilemez; hoca standart bir karar ağacını online hale getiren kendi algoritmanın yazılmasını önerdi. Gösterilen ortalama başarı sırası tablosu (ekrandan, 02:20:00; büyük olasılıkla küçük değer daha iyi): Random Forest 73, Bagging 90, Random Subspace 100, Boosting 101, Online Tree Based Ensemble 132, Decision Tree 135. Tek bir online ağacın performansı da tabloya satır olarak eklenmelidir.
  - CNN topluluklarında self-training: önce bir model eğitilip etiketsiz veri etiketlenir, etiketsiz veri temel öğrenici sayısı kadar parçaya bölünüp her parça eğitim verisiyle birleştirilerek temel öğreniciler eğitilir. Adam, SGD'den iyi sonuç verdi; temel öğrenicilerin aynı noktaya çökmemesi için öğrenme oranı zamanlayıcısı (cyclic, multi-step) önemli görüldü. Label smoothing (α = 0.1, 0.2, 0.3) hatayı düşürdü ama kararları birbirine yaklaştırdı. <!-- BELİRSİZ: cyclic learning rate'in kappa değerini artırdığı ve çeşitliliği artırdığı aynı cümlede söyleniyor; kappanın yükselmesi çeşitliliğin azalması anlamına geldiğinden altyazıda bir bozulma olabilir. --> Sonraki denemeler: farklı başlangıç noktalarından eğitilen ve kendi etiketlemesini yapan temel öğreniciler; eğitim verisini 10 katlamaya bölüp her temel öğreniciyi farklı eğitim-doğrulama ayrımıyla eğitmek.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
