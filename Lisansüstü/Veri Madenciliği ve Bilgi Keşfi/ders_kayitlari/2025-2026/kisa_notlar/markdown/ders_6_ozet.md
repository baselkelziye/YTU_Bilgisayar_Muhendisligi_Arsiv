# Ders 6 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci makale sunumlarının son haftası
  - Bu derste sekiz sunum dinlendi. Her sunumda önce makalenin yöntemi, sonra sunanın makaleyi yeniden üretme ya da genişletme çalışması anlatıldı. Her sunumdan sonra hoca soru sordu ve geri bildirim verdi.
  - Ortak temalar: tablosal veride ağaç tabanlı modellerin gücü, dengesiz veride doğru ölçüt seçimi (MCC, recall, F1), veri sızıntısını önlemek için ön işlemenin yalnız eğitim verisine uygulanması, öznitelik seçimi (bilgi kazancı, T-skoru, ki-kare, sıralı seçim) ve topluluk yöntemleri (stacking).
- Sunum 1: Tablosal veride anomali ve saldırı tespiti: ağaç tabanlı modeller ile derin öğrenme
  - Makale 23 açık veri setinde (ağ saldırısı, disk arızası, endüstriyel/IoT arızası) üç model ailesini karşılaştırır: geleneksel ağaç tabanlı yöntemler (Random Forest, XGBoost), tablo DNN'leri (FastAI, TabNet) ve görüntü DNN'leri (DeepInsight + CNN) (ekrandan, 00:10:00).
  - DeepInsight öznitelikleri PCA ya da t-SNE ile iki boyutlu düzleme yerleştirir; her öznitelik bir piksel konumuna eşlenir ve oluşan yapay görüntü CNN ile sınıflandırılır. Model değil, verinin temsil biçimi değişir.
  - Sonuç: ağaç tabanlı modeller ortalama yaklaşık 0.86 MCC ile iki DNN ailesini de geride bırakmış, eğitimleri yaklaşık 10 kat daha hızlıdır.
  - Ölçüt olarak MCC kullanılır, çünkü veri çok dengesizdir (örneğin %98 normal, %2 anormal); her şeye "normal" diyen bir model bile %98 doğruluk alır.
  - Sunanın denemesi (sentetik veri, NSL-KDD ve bir ağ saldırısı veri seti): gerçek verilerde XGBoost en iyisi, DNN'ler 24-33 kat daha yavaş. Sentetik veride tablo DNN'i önde çıkmıştır; çünkü sentetik veri pürüzsüz, sürekli ilişkiler içerir, gerçek tablo verisi ise keskin ve parçalı karar sınırlarına sahiptir.
- Sunum 2: Sahte haber tespiti için öznitelik çıkarma ve sıralı öznitelik seçimi
  - Ön işleme: veri setlerini yükleme, etiketleme ve birleştirme; tekrar eden kayıtları silme; metin temizleme (ekrandan, 00:25:00).
  - Öznitelikler: kelime torbası (bag of words), URL öznitelikleri, okunabilirlik indeksleri (`textstat` ile), yanlış yazılmış kelime oranı ve sözcük türü etiketleme (POS tagging) sayımları. Toplam 70 öznitelik çıkmıştır.
  - Seçim: önce bilgi kazancı ile sıralama, sonra k katlı çapraz doğrulama ile sınıflandırıcı karşılaştırması, en son sıralı ileri öznitelik seçimi. Doğruluk üç ardışık adımda artmazsa seçim durur. En iyi doğruluk (0.995) yalnız iki öznitelikle elde edilmiştir (ekrandan, 00:40:00).
  - Model başka bir veri setinde iyi çalışmamış; bu, aşırı öğrenme ve düşük genelleme göstergesidir.
- Sunum 3: Hasta fenotiplemesi için iz tabanlı kümeleme (trace-based clustering)
  - Amaç, hastaları rastlantısal değil istikrarlı alt gruplara (fenotiplere) ayırmaktır (ekrandan, 00:50:00). K-means artan K değerleriyle (K = 2, 3, 4, 5, ...) tekrar tekrar çalıştırılır ve bir kümenin elemanlarının farklı K'larda birlikte kalıp kalmadığı geriye doğru izlenir.
  - Hopkins istatistiği verinin kümelenmeye uygun olup olmadığını ölçer: 0.5 civarı rastgele veri, 1'e yakın değer kümeleme eğilimi demektir. Dice katsayısı farklı K'larda bulunan kümelerin örtüşmesini ölçer; yüksek Dice istikrarlı bir fenotip adayıdır.
  - MIMIC-III verisinde yöntem geleneksel kümelemeyle benzer doğruluk vermiş, ek olarak yüksek K'da bile öz kümeler sunabilmiş ve istikrar sağlamıştır. Random Forest testinde %95-96 doğruluk raporlanmıştır (ekrandan, 00:55:00).
  - Sunanın genişletmesi: federe öğrenme. Her hastane kendi verisinde kümelemeyi ve Dice hesabını yapar, merkeze yalnız istikrarlı küme merkezlerini gönderir; merkez bunları küresel fenotiplerde birleştirir. 46 hastanede ortalama F1 0.74, merkezi yöntemde yaklaşık %98 bulunmuştur (ekrandan, 01:00:00).
- Sunum 4: Teknoloji kabulü makalesinin eleştirisi ve müşteri kaybı (churn) tahmini
  - Makale 7000 örnekli bir Kaggle verisini "gerçek dünya verisi" olarak tanıtır, ama veri sayfası sentetik olduğunu söyler. Değişkenler düzgün (uniform) dağılmıştır; bu yüzden ayırt edici öznitelik çıkmaz ve recall çok düşük kalır.
  - Sunan bunun yerine telekom müşteri kaybı verisini kullanmıştır. Öznitelik seçimi: churn = true sınıfının histogramı, iki sınıf arasındaki oran olan 5.90 ile çarpılıp churn = false histogramının üzerine konur; iki histogram örtüşüyorsa öznitelik ayırt edici değildir (ekrandan, 01:10:00).
  - Kategorik "eyalet" değişkeni her eyaletin churn oranına göre sıralanarak kodlanmıştır. Tabakalı (stratified) bölme ile sınıf oranı eğitim ve testte korunmuş, normalizasyon parametreleri yalnız eğitim verisinden hesaplanmıştır.
  - Modeller: lojistik regresyon, SVM, Random Forest, XGBoost (ekrandan, 01:15:00). En iyisi XGBoost. Churn edecek müşteriyi kaçırmak (yanlış negatif) daha pahalı olduğu için recall esas alınmıştır.
- Sunum 5: Çalışan ayrılığı (employee attrition) tahmini
  - IBM İK verisi: 1470 kayıt, 35 öznitelik, yaklaşık %16 ayrılan / %84 kalan. Makalede EDA, korelasyon analizi, One-Hot kodlama, SMOTE, dört model (Extra Trees, SVM, LR, karar ağacı) ve 10 katlı çapraz doğrulama kullanılmıştır (ekrandan, 01:40:00).
  - Sunanın hattı (yalnız eğitim verisinde): winsorization (%5-%95), türe göre öznitelik seçimi (sayısal özniteliklerde T-skoru ile en iyi %75, kategorik özniteliklerde ki-kare ile p < 0.05, sıralı özniteliklerin hepsi), robust scaling ve SMOTENC.
  - Extra Trees ve Random Forest en iyi, Naive Bayes ve KNN en zayıf sonucu vermiştir (ekrandan, 01:45:00). Makaledeki daha yüksek sonuçların nedeni, SMOTE'un eğitim/test ayrımından önce uygulanmasıdır (veri sızıntısı).
- Sunum 6: Makine öğrenmesiyle kredi riski tahmini
  - Avustralya, Alman ve Tayvan kredi verileri; min-max normalizasyonu ve bilgi kazancı ile öznitelik seçimi. Model iki katmanlı stacking'dir: Random Forest, gradyan artırma ve XGBoost'un olasılıkları lojistik regresyon meta öğreniciye verilir.
  - İyileştirmeler: SMOTE, sınıf ağırlıklandırma, karar eşiğini kaydırma ve daha sade hiperparametreler (derinlik 150 yerine 3-4) (ekrandan, 01:50:00 ve 01:55:00). Her veri setinde farklı bir yöntem en iyi sonucu vermiştir.
- Sunum 7: Meta özellik temelli algoritma seçimi
  - Makale tıbbi sınıflandırma veri setlerini 26 meta özellikle tanımlar ve her algoritma (C4.5, SVM, Naive Bayes, KNN, LR, AdaBoost, Random Forest, BP sinir ağı) için "önerilir / orta / önerilmez" sınıfını karar ağaçlarıyla tahmin eder. Sınıflar doğruluğun yanında çalışma süresi, bellek ve başarısızlık oranına göre belirlenmiştir.
  - Sunan yöntemi Wisconsin meme kanseri tanı verisinde (569 örnek, 30 öznitelik) denemiştir: winsorization, T-skoru ile en iyi %90 öznitelik (30'dan 27), robust scaling, SMOTE, 5 katlı tabakalı çapraz doğrulama (ekrandan, 02:05:00). SVM ve Random Forest için teorik ve deneysel sonuç örtüşmüş, C4.5 için ayrışmıştır.
- Sunum 8: Makine öğrenmesiyle su kalitesi sınıflandırması
  - 1679 su numunesi, su kalitesi indeksi (WQI) ile 4 sınıf (temiz, temiz olmayan, kirli, çok kirli) (ekrandan, 02:15:00). Yedi tekil model ve bunların üzerine stacking.
  - Tekil modellerde en iyisi CatBoost (%94), en kötüsü lojistik regresyon (%72). Stacking'de meta karar ağacı, meta MLP ve meta CatBoost 1.0 doğruluk raporlamıştır (ekrandan, 02:25:00). Sunan, lojistik regresyonun karışıklık matrisinin raporlanan %68 doğrulukla tutarsız olduğunu fark etmiştir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Eğitim süresi ile çalışma (test) süresi ayrımı
  - DNN'lerin 24-33 kat yavaş olduğu söylenince hoca bunun eğitim için mi test için mi olduğunu sordu. Eğitim bir kez yapıldığı için çok önemli olmayabilir; asıl önemli olan, gerçek kullanımda cevap verme süresini belirleyen test süresidir.
- Önce veriyi iyi analiz etmek
  - Sentetik verinin eleştirildiği sunumda hoca, çalışmalarda her zaman önce verinin iyi analiz edilmesi gerektiğini hatırlattı. Sentetik veri üretilirken dağılım parametreleri düzgün seçilmelidir; gerçek hayatta değişkenlerin düzgün dağılım göstermesi pek mümkün değildir.
- Federe öğrenmede başarım kaybı
  - Hoca federe k-means'te yalnız küme merkezlerinin paylaşıldığını ve merkezin bunların ortalamasını alıp güncellenmiş merkezleri geri gönderdiğini netleştirdi. %24'lük başarım farkını fazla buldu ama veri gizliliği nedeniyle böyle sistemlere ihtiyaç olduğunu belirtti.
- Makalelerdeki hataları yakalamak
  - SMOTE'un eğitim/test ayrımından önce uygulanmasını eksiklik olarak kabul etti ve makalelerdeki bu tür hataların fark edilmesini olumlu buldu. Dengesiz veride yalnız doğruluk raporlamak yanıltıcıdır.
- Veri setine bağımlılık
  - Algoritma başarımları veri setine göre değişir; 140 kadar veri seti için ortak geçerli bir kural koymak kolay değildir, birine uyan diğerine uymayabilir.

## Kısa Tekrar Notları

- Tablosal veride ağaç tabanlı modeller (Random Forest, XGBoost, Extra Trees, CatBoost) çoğu zaman DNN'lerden daha iyi ve daha hızlıdır. Bunun nedeni, ağaçların uzayı parça parça bölerek keskin karar sınırlarını doğrudan temsil edebilmesidir. DNN'ler pürüzsüz, sürekli fonksiyonları öğrenmeye yatkındır.
- $\mathrm{MCC}=\dfrac{TP\cdot TN-FP\cdot FN}{\sqrt{(TP+FP)(TP+FN)(TN+FP)(TN+FN)}}$; +1 kusursuz tahmin, 0 rastgele tahmin, -1 tamamen ters tahmin anlamına gelir (ekrandan, 00:15:00).
- T-skoru: $T=\dfrac{|\mu_1-\mu_0|}{\sqrt{\sigma_1^2/n_1+\sigma_0^2/n_0}}$. Bir özniteliğin iki sınıftaki ortalamaları arasındaki farkı varyansa göre ölçer ve büyük T daha ayırt edici öznitelik demektir (ekrandan, 02:05:00).
- Veri sızıntısını önlemek için önce eğitim/test ayrımı yapılır. Ölçekleme, aykırı değer kırpma, öznitelik seçimi ve SMOTE yalnız eğitim verisine (çapraz doğrulamada her katta ayrı) uygulanır, test verisine aynı parametrelerle aktarılır.
- Winsorization aykırı değerleri silmez, %5 ve %95 yüzdeliklerine çeker. Robust scaling medyan ve çeyrekler arası aralıkla ölçekler, bu yüzden uç değerlerden az etkilenir.
- SMOTE yalnız sayısal öznitelikler için interpolasyonla sentetik örnek üretir. SMOTENC kategorik öznitelikleri en yakın komşuların değerlerinden üretir.
- Stacking: tekil modellerin tahminleri (olasılıkları) bir meta öğreniciye girdi olur. Hangi temel modellerin seçildiği raporlanmazsa sonuç yeniden üretilemez.
- Dengesiz veride ölçüt, hata maliyetine göre seçilir. Churn, hastalık ve kirli su gibi problemlerde yanlış negatif pahalıdır, bu yüzden recall izlenir. Karar eşiğini kaydırmak ya da sınıf ağırlıklandırmak SMOTE'tan daha iyi sonuç verebilir.

## Detaylı Açıklamalar

- **Ağaçlar neden tablosal veride güçlü?** Birinci sunumdaki makale, son yıllarda her probleme derin öğrenme uygulama eğilimine karşı geniş bir deneysel karşılaştırma yapar. Yirmi üç veri setinde ağaç tabanlı modeller MCC'de önde, eğitimde yaklaşık 10 kat hızlıdır. Ayrıca derin modellerin ince ayarı daha zordur ve daha çok uzmanlık ister. Sunanın kendi denemesindeki tek istisna sentetik veridir. Matematiksel olarak düzgün, gürültüsü kontrollü bir veri DNN'in öğrenmeye yatkın olduğu pürüzsüz fonksiyonlara uyar. Gerçek dünya verisi ise düzensizdir ve ani geçişler içerir. Bu istisna makalenin tezini zayıflatmaz, hangi koşulda hangi ailenin avantajlı olduğunu gösterir. Makalenin özeti "old but gold" ifadesidir.
- **MCC örneği (ekrandan, 00:15:00).** Gerçek sınıf vektörü $[0,0,0,0,0,0,0,0,1,1,1,1]$, tahmin $[1,1,0,0,0,0,0,0,1,1,1,0]$ olsun (0 = meşru, 1 = dolandırıcılık). Slaytta meşru sınıf pozitif alınmıştır: $TP=6$, $FN=2$, $FP=1$, $TN=3$. $\mathrm{MCC}=\dfrac{6\cdot 3-1\cdot 2}{\sqrt{7\cdot 8\cdot 4\cdot 5}}=\dfrac{16}{\sqrt{1120}}\approx 0.478$ (python ile doğrulandı). Slayttaki ölçeğe göre bu değer orta düzey bir tahmindir (0.3-0.7 arası).
- **Sıralı ileri öznitelik seçimi (ekrandan, 00:40:00).** Boş kümeyle başlanır. Her adımda bilgi kazancı sırasındaki bir sonraki öznitelik eklenir ve doğruluk hesaplanır. Doğruluk en iyi değeri geçerse sayaç sıfırlanır, geçmezse sayaç bir artar. Sayaç $T_{max}=3$ değerini aşınca en iyi küme döndürülür. Sahte haber verisinde bu süreç yalnız iki öznitelikle 0.995 doğruluk vermiştir. Ama model başka bir veri setinde iyi çalışmamıştır. Bu kadar az öznitelikle bu kadar yüksek doğruluk, veri setine özgü bir ipucunun ezberlendiğini düşündürür.
- **İz tabanlı kümeleme ve federe genişletme.** Klasik kümeleme her çalıştırmada farklı sonuç verebilir. İz yaklaşımına göre iki hasta küme sayısı değişse bile hep aynı grupta kalıyorsa, bu gerçek ve istikrarlı bir fenotiptir. Hopkins istatistiği kümelemeye başlamadan önce verinin kümelenmeye değip değmediğini ölçer. Dice katsayısı ise farklı K'lardaki kümelerin ne kadar örtüştüğünü ölçerek istikrarlı grupları süzer. Federe sürümde ham hasta verisi hastaneden çıkmaz, yalnız küme merkezleri paylaşılır. Başarım (ortalama F1 0.74) merkezi yöntemin gerisinde kalmıştır. Bunun nedenleri hastanelerin farklı hasta popülasyonları ve bazı fenotiplerin bazı hastanelerde çok az temsil edilmesidir (veri seyrekliği). Histogramdaki yığılma 0.7-1.0 aralığındadır, yani hastanelerin çoğunda küresel fenotipler yerel verilerle iyi örtüşür (ekrandan, 01:00:00).
- **Histogramla öznitelik seçimi (ekrandan, 01:10:00).** Telekom verisinde churn = false örnekleri churn = true örneklerinin yaklaşık 5.90 katıdır. Azınlık sınıfın histogramı bu oranla ölçeklenince, öznitelik sınıfı ayırt etmiyorsa iki histogram üst üste oturur. Hesap süresi (account length) için durum budur. Günlük toplam konuşma dakikasında ise yaklaşık 230 dakikadan sonra churn = true baskın hale gelir, yani bu öznitelik ayırt edicidir.
- **Çalışan ayrılığı sonuçları (ekrandan, 01:45:00).** 5 katlı çapraz doğrulamada Extra Trees doğruluk $0.8510\pm0.0059$, F1 $0.8389\pm0.0077$, ROC-AUC $0.7922\pm0.0279$ ile en iyisidir. Random Forest ($0.8463$) ve SVM ($0.8122$) onu izler. Naive Bayes ($0.6463$) ve KNN ($0.7109$) en zayıflardır. Sunanın model sıralaması makaleyle aynıdır, ama değerler daha düşüktür. Sunana göre bunun nedeni makalede SMOTE'un ayrımdan önce uygulanması ve test kümesine de yapay örnek girmesidir.
- **Kredi riski sonuçları (ekrandan, 01:55:00).** Avustralya verisinde eşik 0.45'e çekilince F1 84.6'dan (makale) 86.5'e çıkmıştır. Alman verisinde 1:2.3 sınıf ağırlığı F1'i 87.4'e çıkarmıştır. Tayvan verisinde eşik 0.22 recall'u 41.1'den 56.1'e, F1'i 51.4'ten 54.4'e yükseltmiştir. Derinliği 3-4 olan sade modeller derinlik 150'li modelle benzer sonuç vermiştir. Küçük veride SMOTE işe yaramamış, sınıf ağırlıklandırma daha iyi sonuç vermiştir.
- **Meta özellik temelli seçim.** Algoritma seçimi çoğu zaman deneme-yanılmayla yapılır. Makale bunu veri setinin sayısal özetlerine (meta özelliklere) dayanan kurallarla sistematik hale getirir. Sunanın deneyinde doğruluğa göre LR, SVM ve AdaBoost önerilir, KNN, Random Forest ve BP sinir ağı orta, C4.5 ve Naive Bayes önerilmez çıkmıştır. Makalenin karar ağaçları ise C4.5'i önerilir sınıfına koymuştur. Sunanın sonucu şudur: meta özellik tabanlı seçim iyi bir rehberdir, ama nihai karar deneysel performansla birlikte verilmelidir (ekrandan, 02:10:00).
- **Su kalitesi ve stacking.** Gradyan artırmanın mantığı sunumda sayısal bir benzetmeyle anlatıldı. Hedef 100 iken ilk model 80 der (hata 20). İkinci model bu hatayı tahmin eder ve 15 der. Toplam tahmin 95 olur, kalan hata 5'tir. Doğrulamada üç kez tekrarlanan 10 katlı çapraz doğrulama (30 çalıştırma) ve %75/%25 bölme kullanılmıştır. Stacking'de hangi temel modellerin meta öğreniciye girdiği makalede belirtilmediği için sunan en iyi beş modeli seçmiştir. Bu seçimle meta lojistik regresyon makaledeki 0.68 yerine yaklaşık 0.93 doğruluk vermiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
