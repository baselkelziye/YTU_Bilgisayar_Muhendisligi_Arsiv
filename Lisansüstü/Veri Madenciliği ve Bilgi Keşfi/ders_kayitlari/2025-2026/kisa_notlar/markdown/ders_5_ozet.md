# Ders 5 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci makale sunumlarının ikinci haftası
  - Bu derste öğrenciler seçtikleri bir makaleyi sundu. Her sunumda önce makalenin neden seçildiği, sonra makalede yapılan çalışma, en son da sunanın makaleyi yeniden üretme ya da genişletme çalışması anlatıldı. On bir sunum dinlendi, her sunumdan sonra hoca soru sordu.
  - Ortak temalar: dengesiz veri ve buna karşı önlemler (SMOTE, sınıf ağırlıklandırma, karar eşiği ayarı), doğru değerlendirme ölçütü seçimi (accuracy yerine recall ve F1), veri sızıntısını önlemek için ön işlemenin yalnız eğitim verisine uygulanması, makalelerin yeniden üretilebilirlik eksikleri.
- Sunum 1: Öğrenci istihdam edilebilirliği tahmini ve SHAP analizi
  - Veri 2982 kayıt, 9 öznitelikli, iki sınıflı bir öğrenci istihdam edilebilirliği veri setidir (sahte iş görüşmesi sonuçları). Sınıflar yaklaşık %58 / %42 olduğu için çalışmada dengeli kabul edilmiştir. Sınıf 1 "daha az istihdam edilebilir" sınıfıdır.
  - Modeller: SVM, lojistik regresyon, karar ağacı, rastgele orman, gradyan artırma, yapay sinir ağı, GRU ve LSTM. %80/%20 bölme, 3 katlı çapraz doğrulama ile Grid Search. Ölçütler: Matthews korelasyonu, Cohen kappa, ROC eğrisi, sınıflandırma raporu.
  - Lojistik regresyonun ROC eğrisi köşegene yakın çıkmış, yani sınıfları ayıramamıştır; diğer modellerin eğrileri sol üst köşeye yakındır (ekrandan, 00:10:00). En iyi model LSTM seçilmiş ve SHAP analizi bununla yapılmıştır.
  - SHAP sonucu: özgüven ve fikirleri sunma yeteneği en önemli, iletişim becerisi ve konuşma biçimi en az önemli öznitelikler çıkmıştır.
  - Yeniden üretimde lojistik regresyon doğruluğu 0.59, Matthews korelasyonu 0.157, Cohen kappa 0.147 bulunmuştur (ekrandan, 00:15:00). Makaledeki hiperparametrelerle kurulan YSA, GRU ve LSTM düşük (örneğin YSA %59), kendi Grid Search hiperparametreleriyle yüksek (YSA %88) sonuç vermiştir.
- Sunum 2: Tablosal veriye zaman serisi derin öğrenme yaklaşımı (3D tensör + BiLSTM)
  - Fikir: her veri satırı tek adımlık bir zaman serisi sayılır ve $(N, F)$ boyutlu tablo $(N, 1, F)$ boyutlu tensöre dönüştürülür. Böylece LSTM katmanları kullanılabilir.
  - Mimari: 3 katmanlı yığılmış çift yönlü LSTM (60, 80, 120 birim; çift yönlü olduğu için çıktılar 120, 160, 240), sigmoid çıkışlı dense katman, kayıp fonksiyonu olarak makaleye sadık kalınıp MSE.
  - Kurulum: PyTorch ve Keras ile iki ayrı uygulama, sabit tohum (42), 5 katlı çapraz doğrulama, 6 kredi veri seti (German kategorik/numerik, Australian, Taiwan, GMSC, HELOC, Adult Income). Ön işleme: eksik veri için ortalama/mod, One-Hot, MinMax, IQR ile aykırı değer kırpma.
  - Kritik bulgu: makale sabit karar eşiği 0.57 kullanır. GMSC verisi %93 negatif, %7 pozitiftir; model bütün tahminleri 0.05-0.10 arasına sıkıştırdığı için her örneğe 0 der ve F1 = 0 olur (ekrandan, 00:25:00).
  - Çözüm önerisi: uyarlanır eşik (adaptive thresholding). Her katta doğrulama kümesindeki F1'i en büyük yapan eşik taranır ve test kümesinde bu eşik kullanılır. Örneğin German kategorik veride AUC 0.65'ten 0.75'e çıkmıştır (makalede 0.92 raporlanmıştı).
  - Sonuç: yaklaşım teknik olarak çalışır, ama makale kritik hiperparametreleri ve dengesizlik stratejisini paylaşmadığı için yeniden üretilebilirlik açısından eksiktir (ekrandan, 00:30:00).
- Sunum 3: Pima diyabet veri setinde sınıflandırma
  - Veri 768 hasta, 8 öznitelikli, tamamı kadın olan eski bir veri setidir; yaklaşık 500 sağlıklı, 268 hasta örnek vardır (dengesiz).
  - Glikoz, kan basıncı, deri kalınlığı, insülin ve BMI sütunlarındaki 0 değerleri biyolojik olarak imkânsızdır; ölçülmemiş değerlerin 0 ile doldurulduğunu gösterir.
  - Ön işleme hattı: imkânsız 0'lar NaN yapılır, mesafe tabanlı doldurma yapılacağı için bütün öznitelikler standartlaştırılır, sonra KNN Imputer ile her eksik değer en yakın K hastanın ortalamasıyla doldurulur.
  - Eğitim: makaledeki 4 modele MLP eklenmiş, Grid Search, 5 katlı çapraz doğrulama, sınıf ağırlıklandırma; ön işleme her katta ayrı yapıldığı için veri sızıntısı yoktur.
  - Sonuç: doğrulukta makalenin gerisinde kalınmış, recall'da Naive Bayes dışındaki modeller makaleyi geçmiştir; SVM recall %76.89 (makalede %59.99), yani yaklaşık 17 puan artış (ekrandan, 00:40:00).
  - Hastaya "hasta değil" demek (yanlış negatif) daha pahalı olduğu için bu problemde recall daha önemli ölçüttür.
- Sunum 4: IoT tabanlı fabrikalarda anomali tespiti
  - Makale: 6 ayda toplanmış 15.000 sensör kaydı (sıcaklık, ışık, hareket, kapı/pencere, güç tüketimi), %17.4 anomali. Ön işleme: medyan ile doldurma, değiştirilmiş Z-skoru (eşik 3.5), MinMax, yalnız eğitim verisine SMOTE, 5 adımlı hareketli ortalama ve %95 varyans koruyan PCA.
  - Modeller: Logistic Boosting (100 zayıf öğrenici, derinlik 5), rastgele orman (100 ağaç), SVM. En iyisi Logistic Boosting: doğruluk %96.6, kesinlik %93, recall %94, ROC-AUC 0.99.
  - Hata profili: yanlış negatif sayısı rastgele ormanda 401, Logistic Boosting'de 117; yanlış alarm SVM'de 280, Logistic Boosting'de 134.
  - Öznitelik çıkarma analizi: güç tüketimi çıkarılınca F1 %6.2, hareket algılama çıkarılınca %4.8 düşer (ekrandan, 00:50:00).
  - Sunanın çalışması: 52 sensörlü pompa veri seti, arızaya yakın ve arızalı durumlar anomali yapılarak ikili sınıflandırma, enterpolasyon, aykırı değerleri silmek yerine RobustScaler, PCA ile 52'den 10 bileşene, XGBoost ve `scale_pos_weight`. Kesinlik 95, recall 91, F1 93; doğruluk yaklaşık 98. <!-- BELİRSİZ: Doğruluk değeri altyazıda bozuk ("198"); 98 olduğu varsayıldı, karede doğrulanamadı. -->
- Sunum 5: Tablosal veride Transformer (FT-Transformer ve seyrek dikkat)
  - FT-Transformer: her öznitelik bir token'a (embedding) dönüştürülür, başa bir [CLS] token eklenir, Transformer katmanlarından sonra [CLS] temsili ile tahmin yapılır (ekrandan, 01:10:00). Aktivasyon olarak ReGLU kullanılır: $\mathrm{ReGLU}(x,W,V,b,c)=\max(0,xW+b)\otimes(xV+c)$.
  - Öneri: ön eğitimde (verinin %80'i, upstream) seyrek dikkat, ince ayarda (%20, downstream) tam dikkat. Dört birleşim (tam-tam, tam-seyrek, seyrek-tam, seyrek-seyrek) ve klasik modeller karşılaştırılır.
  - Gesture verisinde 200-800 örnekle yapılan denemede seyrek ön eğitim + tam ince ayar 800 örnekte en yüksek doğruluğa (yaklaşık 0.747) ulaşmıştır (ekrandan, 01:15:00). Rastgele orman küçük örneklerde hâlâ çok güçlü ve çok daha hızlıdır.
- Sunum 6: LLM destekli veri soy takibi (data provenance)
  - Veri soy takibi bir verinin yaşam döngüsünü izler. Üç bileşeni vardır: varlıklar (hücre, sütun, veri seti), etkinlikler (silme, dönüştürme, kodlama) ve ilişkiler (üretildi, kullanıldı).
  - PROLIT sistemi ön işleme kodunu LLM ile analiz eder ve adımları grafik olarak gösterir. Dört ayrıntı düzeyi: sketch (yalnız işlem sırası), derivation (ara veri setleri), full (bütün hücreler, en pahalı) ve önerilen only-columns (yalnız değişen sütunlar, tasarruflu).
  - Sunanın denemesi: Titanic ve ikinci el araç veri setlerine bilinçli hatalı işlemler (bir limandan binenlerin yaşını 0 yapmak, otomatik vitesli araç fiyatını 1.5 ile çarpmak, değeri 0 olan ilgisiz bir sütun eklemek) uygulanmış ve LLM'in bunları adım adım raporladığı görülmüştür (ekrandan, 01:30:00).
- Sunum 7: Makine öğrenmesiyle enerji tüketimi tahmini
  - Kore makalesi: aylık çözünürlük (1996-2021), bağımlı değişken toplam enerji arzı; değişkenler imalat sanayi üretim endeksi, Dubai ham petrol fiyatı, nüfus, ortalama sıcaklık, toplam elektrik üretimi (ekrandan, 01:35:00). Kararlı dönemde LSTM, COVID şoku döneminde rastgele orman en iyi sonucu vermiştir.
  - Sunanın çalışması: Türkiye saatlik tüketim verisi (2018-2023); 5 büyük şehrin nüfus ağırlıklı sıcaklığı, dolar kuru, resmî ve dinî tatiller, gün/saat için sinüs-kosinüs dönüşümü, gecikmeli değerler (1 saat, 1 gün, 1 hafta), hareketli ortalama ve standart sapma, Oxford COVID sıkılık endeksi.
  - Korelasyon: saat 0.46, sıcaklık 0.30, USD/TRY 0.27, hafta sonu -0.27, gün -0.21 (ekrandan, 01:40:00). En iyi modeller LightGBM ve Lasso meta öğrenicili stacking ensemble; tüketim yükseldikçe hata artmıştır.
- Sunum 8: Çalışan bağlılığı için eyleme dönük bilgi keşfi (İngilizce sunum)
  - Amaç "ne yapmalıyız?" sorusuna cevap veren kurallar bulmaktır. Karar ağacı (C4.5) kurulur, öznitelikler değişmez (stable) ve değiştirilebilir (flexible) diye ayrılır, değiştirilebilir özniteliklerin değişim maliyeti tanımlanır (örneğin fazla mesaiyi kaldırmak 70 dolar) ve net kâr hesaplanır (ekrandan, 01:50:00).
  - IBM HR veri seti 1470 satırlık, ayrılanlar kalanların yaklaşık beşte biri kadardır. Sayısal öznitelikler düşük/orta/yüksek gruplarına ayrılmıştır (ekrandan, 01:55:00).
  - Sonuç: beklenen kâr 176.013 (makalede yaklaşık 184.000), denetlenen kural sayısı 45 (makalede 164); recall %50; veri dengelenince kural sayısı 19'a düşmüştür (ekrandan, 02:00:00). <!-- BELİRSİZ: Sunumun büyük kısmında altyazı bozuk; içerik slaytlardan ve okunabilen İngilizce cümlelerden kuruldu. -->
- Sunum 9: Kredi kartı dolandırıcılık tespitinde Random Forest ve SMOTE
  - Kaggle kredi kartı veri seti: yaklaşık 280.000 satır, 31 sütun; V1-V28 PCA ile anonimleştirilmiş, ayrıca Time, Amount ve Class vardır (ekrandan, 02:20:00).
  - %80/%20 bölme, SMOTE yalnız eğitim verisine uygulanır (veri sızıntısını önlemek için), test verisi orijinal dağılımla kalır. Modeller: lojistik regresyon, karar ağacı, sinir ağı, rastgele orman; Grid Search ve çapraz doğrulama. En iyisi rastgele ormandır.
  - Hocanın önerisi: azınlığı birebir eşitlemek yerine çoğunluk sınıfını alt örneklemeyle azaltıp azınlığı SMOTE ile bir ara düzeye çıkarmak.
- Sunum 10: Amazon yorumlarında şüpheli yorum tespiti
  - Amazon Review (v2) veri setinden Musical Instruments, Books ve Grocery and Gourmet Food kategorileri seçilmiştir (ekrandan, 02:30:00). Veride "şüpheli" etiketi yoktur; makale küçük bir kısmı elle etiketleyip lojistik regresyonla genişletir.
  - Sunanın çalışması: duygu analizi, çok kısa yorumların elenmesi, Books için reservoir sampling, ASIN ve kosinüs benzerliğiyle ürün gruplama, sıfır atış (zero-shot) BART-large ile LLM etiketleme ve lojistik regresyon + Multinomial Naive Bayes + doğrusal SVM'den oluşan eşit ağırlıklı oylama topluluğu.
  - Doğruluklar: Musical Instruments LR 91.09 / topluluk 91.05, Grocery 90.77 / 90.66, Books 87.81 / 87.75 (ekrandan, 02:40:00). Kısa ve genel ifadeli yorumlar daha çok şüpheli, uzun ve terim içeren yorumlar daha çok güvenilir sayılmıştır.
- Sunum 11: Deterministik öğrenmeyle dinamik sistemlerin zaman serisi kümelemesi
  - Amaç zaman serilerini görünüşüne göre değil, onları üreten dinamiğe göre kümelemektir. Sistem $\dot{x}=F(x;p)$ ile gösterilir; $x$ durum vektörü, $p$ parametredir.
  - RBF sinir ağları her serinin dinamiğini öğrenir ve sabit bir ağırlık vektörüne (dinamik imza) yakınsar: $f_i(x;p)=W_i^{T}S(x)+\epsilon_i$ (ekrandan, 02:55:00). Ağırlıklar Lyapunov kararlılığına dayalı bir kuralla güncellenir.
  - İki seri arasındaki mesafe, birinin imzasıyla kurulan tahmincinin ötekinin verisindeki tanıma hatasının L1 normudur. Bu mesafe asimetrik olduğu için K-means yerine K-medoids kullanılır.
  - Sentetik deney: Lorenz (3 parametre takımı), Chen ve Lü sistemlerinden 5 sınıf, sınıf başına 200, toplam 1000 seri, her biri 2000 adımlık 3 boyutlu. Kümeleme %100 doğru, RI ve NMI 1.0 (ekrandan, 03:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sınıf bazında ölçütlerle birlikte makro ve ağırlıklı ortalamanın verilmesi
  - Hoca sınıf 0 ve sınıf 1 için ayrı ayrı ölçütlerin ve altında ağırlıklı ortalamanın verilmesini doğru buldu. Makro ortalama sınıfları eşit sayar, ağırlıklı ortalama her sınıfın ölçütünü o sınıftaki örnek oranıyla çarpar; dengesiz veride ağırlıklı ortalama daha anlamlıdır. İki sınıf da raporlandığında hangisine 0, hangisine 1 dendiği önemini yitirir.
- Uyarlanır eşiğin nerede seçildiği
  - Hoca eşiğin her katta doğrulama verisi üzerinde, F1'i en büyük yapacak şekilde tarandığını ve bu yüzden eğitimin uzadığını netleştirdi.
- Zaman serisinde bölme ve dengesiz veri
  - Sensör verisinde zamansal ilişkiyi korumak için pencereleme ile zamansal bölme doğru bulundu. Anomali azlığı doğal olsa da çok az olduğunda model iyi eğitilemez; %50-%50 olmasa da bir miktar dengeleme denenmelidir.
- Alt örnekleme ve SMOTE'un birlikte kullanılması
  - Çoğunluk sınıfının bir kısmı (örneğin yarısı) alt örneklemeyle alınabilir, azınlık SMOTE ile bunun bir oranına (örneğin %60'ına) çıkarılabilir. Birebir eşit sayıda sentetik örnek üretmek hocaya mantıklı gelmedi.
- Veri hazırlamanın emeği
  - Saatlik tüketim, sıcaklık ve kur verisini kendisi birleştiren sunum için hoca, işin yalnız modeli uygulamak olmadığını, veri hazırlamanın da büyük zaman aldığını vurguladı.

## Kısa Tekrar Notları

- Dengesiz veride accuracy yanıltıcıdır; azınlığın önemli olduğu problemlerde (hastalık, dolandırıcılık, arıza) recall ve F1 izlenir.
- Sabit 0.5 ya da 0.57 eşiği aşırı dengesiz veride bütün tahminleri tek sınıfa düşürebilir; eşik doğrulama verisinde F1'e göre seçilebilir.
- SMOTE, ölçekleme, doldurma gibi işlemler yalnız eğitim verisine (çapraz doğrulamada her katta ayrı) uygulanır; aksi hâlde veri sızıntısı olur.
- Pima verisindeki 0'lar eksik değerdir: NaN yap, standartlaştır, KNN Imputer ile doldur.
- Ağırlıklı ortalama sınıf frekanslarıyla ağırlıklandırır, makro ortalama sınıfları eşit sayar.
- Tablosal veri $(N,F)$ → $(N,1,F)$ dönüşümüyle LSTM'e verilebilir; ama klasik ağaç tabanlı modeller (RF, XGBoost) tablosal veride hâlâ çok güçlü ve hızlıdır.
- FT-Transformer: öznitelik token'ları + [CLS] token; seyrek dikkatle ön eğitim, tam dikkatle ince ayar.
- Veri soy takibi: varlık, etkinlik, ilişki; only-columns düzeyi yalnız değişen sütunları tutarak maliyeti düşürür.
- Eyleme dönük bilgi keşfi: değiştirilebilir öznitelikler, değişim maliyeti ve net kâr ile karar ağacından öneri kuralları çıkarır.
- Asimetrik mesafede küme merkezi ortalama olamayacağı için K-medoids kullanılır.
- Kümeleme dış ölçütleri: Rand indeksi (RI) ve normalize karşılıklı bilgi (NMI).

## Detaylı Açıklamalar

- Bu derste anlatılan sunumların çoğu aynı soruya dönüyordu: bir makalenin sonuçları başka biri tarafından yeniden üretilebiliyor mu? Birçok sunumda makale ön işleme ayrıntılarını, hiperparametreleri ya da dengesizlikle nasıl başa çıktığını yazmadığı için sonuçlar tutmadı. Örneğin BiLSTM sunumunda sabit 0.57 eşiğiyle GMSC verisinde F1 sıfır çıktı; bu da makalenin yazmadığı bir dengeleme ya da eşik ayarı yapmış olabileceğini düşündürdü. İstihdam edilebilirlik sunumunda ise makaledeki hiperparametrelerle kurulan derin modeller düşük, Grid Search ile bulunanlarla yüksek sonuç verdi. Buradan çıkan ders, bir çalışmada bütün ön işleme adımlarının, eşiklerin, tohumların ve hiperparametrelerin açıkça raporlanması gerektiğidir.
- Dengesiz veri bütün sunumların ortak sorunuydu ve farklı çözümler görüldü: SMOTE (yalnız eğitim verisine), sınıf ağırlıklandırma (ağaç tabanlı yöntemlerde), XGBoost'ta `scale_pos_weight` ile azınlık hatasına daha büyük ceza, uyarlanır eşik ve hocanın önerdiği alt örnekleme + SMOTE birleşimi. Ölçüt tarafında Pima sunumunda gösterildiği gibi, 500 sağlıklı ve 268 hasta varken herkese "sağlıklı" diyen bir model yaklaşık %65 doğruluk alır ama hiçbir hastayı yakalamaz; bu yüzden recall izlenir. Karışıklık matrisinde gerçek hastalardan kaçının yakalandığı doğrudan okunabilir.
- Eksik ve hatalı değer tarafında Pima verisi iyi bir örnektir: 0 olamayacak ölçümlerde 0 görülmesi, aslında eksik verinin 0 ile kodlandığını gösterir. KNN Imputer mesafe tabanlı olduğu için önce standartlaştırma yapılır; yoksa insülin gibi büyük ölçekli bir sütun mesafeye baskın gelir. IoT ve pompa sunumlarında ise aykırı değerlerin anomali olabileceği, bu yüzden silinmek yerine RobustScaler ile ölçeklenmesi gerektiği vurgulandı.
- Model tarafında tablosal veri için derin öğrenme (BiLSTM, FT-Transformer) ile klasik yöntemler (rastgele orman, XGBoost, LightGBM) karşılaştırıldı. Derin modeller doğru kurulduğunda öğrenebiliyor, ama küçük verilerde rastgele orman hâlâ çok rekabetçi ve çok daha hızlı. Topluluk yöntemleri (Logistic Boosting, stacking, oylama) birçok sunumda en dengeli sonucu verdi.
- Son sunumda kümeleme farklı bir açıdan ele alındı: zaman serileri noktalar arası mesafeyle değil, onları üreten dinamik sistemin RBF ağıyla öğrenilen sabit ağırlık vektörüyle temsil edildi. İki seri arasındaki mesafe, birinin dinamik modeliyle ötekinin verisini tahmin ederken oluşan tanıma hatasından hesaplandı. Bu mesafe simetrik olmadığından ortalama tabanlı K-means yerine, merkezi gerçek bir veri noktası olan K-medoids kullanıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
