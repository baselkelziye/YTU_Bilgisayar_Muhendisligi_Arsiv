# Ders 3 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci makale sunumları
  - Bu derste öğrenciler seçtikleri bir makaleyi sundu. Her sunumda makalenin konusu, kullanılan veri seti, yöntem, deney sonuçları ve sınırlılıklar anlatıldı; bazı sunucular makaledeki yöntemi açık bir veri setinde kendileri de denedi.
  - On iki sunum dinlendi. Konular silinebilir öğe kümesi madenciliği, kuantum kümeleme, siber güvenlik loglarından otomatik rapor üretme, tavsiye sistemleri (iki sunum), kalp hastalığı tahmini (iki sunum), akıllı evlerde demans belirtilerinin tespiti, sağlık verisinde büyük veri analizi, akıllı şebekelerde kararlılık analizi, IoT'de kötü amaçlı yazılım tespiti ve NLI verisiyle cümle temsili öğrenme idi.
- Sunum 1: Silinebilir öğe kümesi madenciliğinde Bitmap yaklaşımı
  - Problem: üretim yapan bir kurum kriz anında hangi malzemelerden vazgeçebileceğini bilmek ister. Her satırı bir ürün olan veri tabanında ürünün kazancı ve kullandığı malzemeler vardır. Bir malzeme kümesi silinirse o malzemelerden en az birini kullanan ürünler üretilemez; bu ürünlerin toplam kazancı eşiğin altındaysa küme "silinebilir"dir.
  - Apriori benzeri yaklaşım: önce silinebilir 1 elemanlı kümeler bulunur, sonra bunların birleşimleriyle $r+1$ elemanlı adaylar üretilir. Silinebilir bir kümenin her alt kümesi de silinebilirdir.
  - Bitmap temsili: her öğe kümesi için uzunluğu ürün sayısı kadar bir bit vektörü tutulur. Ürün kümedeki en az bir malzemeyi kullanıyorsa bit 1 olur. Yeni adayın bitmap'i, birleştirilen kümelerin bitmap'lerinin bit düzeyinde VEYA (OR) işlemiyle bulunur. Böylece her adımda veri tabanını yeniden taramak gerekmez.
  - Örnek tablo (ekrandan, 00:10:00): D (kazanç 350, bitmap $(0,0,0,0,0,0,1,1,1,0,0)$), G (200, $(0,0,0,0,0,0,1,0,0,0,0)$), H (250, $(0,0,0,0,0,0,0,1,0,1,0)$).
  - Karşılaştırmada önerilen yöntem, Bitmap kullanmayan özgün yöntemden ve ek bellek kullanan başka bir yöntemden daha hızlı çalışmıştır. Bütün yöntemler aynı sonucu verir; fark yalnız süre ve bellekte görülür. Bitmap biraz fazla bellek harcar ama süre kazancına göre iyi bir değiş tokuştur.
- Sunum 2: Kuantum kümeleme ile doküman analizi
  - Hidrojen atomundaki elektronun olasılık yoğunluğu dağılımı ile metindeki kelimelerin dağılımı arasında benzetme kurulur. Her kelimeye bir olasılık yoğunluğu atanır.
  - Kuantum mekaniği arka planı (ekrandan, 00:20:00): Heisenberg belirsizlik ilkesi $\Delta x\,\Delta p \ge \hbar/2$, $\Delta E\,\Delta t \ge \hbar/2$; Schrödinger denklemi $H\psi(x) = \left[-\frac{\hbar^2}{2m}\nabla^2 + V(x)\right]\psi(x) = E\psi(x)$; $\psi(x,0)=\sum_n c_n\psi_n(x)$, $\sum_n |c_n|^2 = 1$, $\langle H\rangle = \int \psi^* H \psi\,dx = \sum_n |c_n|^2 E_n$.
  - Kuantum kümeleme için uyarlanan denklem (ekrandan, 00:20:00): $H\psi(x) = \left[-\frac{\sigma^2}{2}\nabla^2 + V(x)\right]\psi(x) = E\psi(x)$. Planck sabiti ve kütlenin yerini Gauss genişliği $\sigma$ alır; potansiyel $V$ kümelerin "derinliği" olarak yorumlanır ve kümeler potansiyelin minimumlarına göre belirlenir.
  - Gauss çekirdeği ile karşılaştırıldığında, $\sigma$ değeri 2'den 2,5'e çıkarılınca Gauss çekirdeğiyle kümeler dağılırken kuantum kümelemede minimum ve maksimumlar korunmuştur. Reuters-21578 verisinde PCA ile görselleştirildiğinde kuantum kümeleme üç ayrı küme bulmuştur.
  - Yazar tanıma uygulaması: 120 bölümlük klasik bir Çin romanında ilk 80 bölüm ile son 40 bölüm farklı kümelere düşmüştür; bu, son bölümlerin başka biri tarafından yazılmış olabileceğine işaret eder ama kesin kanıt sayılmaz.
- Sunum 3: Loglardan hikayeye: siber güvenlik istihbaratında insan merkezli veri madenciliği
  - Büyük bir kurumda yılda yüz milyonlarca log üretilir; küçük bir güvenlik ekibi uyarıları elle incelemekte zorlanır. Amaç, saldırı tespit sisteminin uyarısını okunabilir bir rapora (hikayeye) otomatik dönüştürmektir.
  - Dört katman: (1) ön işleme (logdan IP, mesaj, tarih ve saatin ayrıştırılması), (2) çıkarım (olaydan bir gün önce ve sonraki kayıtların toplanması, iç IP'nin yerel bilgiden, dış IP'nin küresel/açık kaynaktan sorgulanması, Snort kurallarıyla eşleştirme), (3) çıkarsama/inference (kural ve şablonlarla "kim, ne, nasıl" sorularının yanıtlanması; AlienVault, Symantec, WDSI gibi kaynaklardan zararlı yazılım tanımı alınması, ekrandan, 00:35:00), (4) hikaye katmanı (değişkenlerin bir rapor şablonuna yerleştirilmesi).
  - Değerlendirme: 11 kaydın elle analizi 19.309 saniye, modelle 3.300 saniye sürmüş; yaklaşık %83 süre tasarrufu sağlanmıştır.
- Sunum 4: Tavsiye sistemlerinde ürün derecelendirmesi için RSVD
  - Tavsiye sistemleri işbirlikçi filtreleme, içerik tabanlı ve hibrit olarak üçe ayrılır. Derecelendirmesi olmayan ürünlerde soğuk başlangıç (cold start) problemi doğar; hibrit yaklaşım bunu hafifletir. Seyreklik (sparsity) genel bir sorundur.
  - TrustSVD (2015), güvenilen kullanıcıların açık (explicit) ve örtülü (implicit) bilgileriyle SVD++ modelini geliştirir (ekrandan, 00:50:00). Önerilen RSVD (Rating Matrix SVD), TrustSVD'yi matris çarpanlarına ayırma ile birleştirir; yorumlardan doğrusal regresyonla öznitelik vektörleri çıkarılıp derecelendirme matrisine eklenir. Hesaplama karmaşıklığı daha yüksektir.
  - Veri: MovieLens 100K (943 kullanıcı, 1682 film, 100.000 derecelendirme, 1-5 puan). Ölçüt: RMSE. Sonuç (ekrandan, 00:55:00): MF 0,92, MRMF 0,916, RSVD 0,903.
- Sunum 5: Hibrit makine öğrenmesiyle kalp hastalığı tahmini (HRFLM)
  - UCI Heart Disease verisinin Cleveland kısmı kullanılır: 303 kayıt, eksik değerli 6 kayıt atılınca 297 kayıt (137 hasta, 160 sağlıklı); 76 öznitelikten 13'ü kullanılır (ekrandan, 01:10:00).
  - Algoritma dört aşamadır: karar ağacı tabanlı bölme, en düşük hatalı kuralların bulunması, en düşük hatalı sınıflandırıcıyla öznitelik çıkarımı ve bu sınıflandırıcının kullanılması. Random Forest ile doğrusal yöntem birleştirilerek HRFLM elde edilmiş, %88,4 doğruluk raporlanmıştır (ekrandan, 01:15:00).
- Sunum 6: Akıllı evlerde yörünge madenciliği ile bilişsel gerilemenin erken tanınması
  - Yaşlıların ev içi hareketleri kızılötesi hareket sensörleriyle izlenir. Martino-Saltzman modeline göre dört gezinme türü vardır: doğrudan (normal), rastgele, sürekli gidip gelme (pacing) ve küçük alanda döngü çizerek dolanma (lapping) (ekrandan, 01:35:00).
  - Mimari: sensör kimliği ve zaman bilgisinden konum tablosuyla pozisyon bulunması, yörünge segmentasyonu, gezinme bölümü tespiti ve normal / muhtemelen anormal / anormal sınıflandırması. Evdeki eşyalar yüzünden rastgele yürüyüş tanınamadığı için yalnız pacing ve lapping modellenir.
  - Zorluklar: anormal örneklerin az olması ve yüksek yanlış pozitif sayısı, sensörlerin homojen dağıtılması, evde tek kişinin yaşadığı varsayımı. En iyi sonuç Random Forest ile alınmış; kişiselleştirilmiş (benzer kullanıcılara göre filtrelenmiş) veriyle anormal sınıfların puanı artmıştır.
- Sunum 7: Veri madenciliği araçları ve ML teknikleriyle kalp hastalığı sınıflandırması
  - Cleveland verisi (13 öznitelik, 1 hedef, 303 örnek) üzerinde 6 araç (Orange, Weka, RapidMiner, KNIME, MATLAB, Scikit-Learn) ve 6 teknik (lojistik regresyon, SVM, KNN, yapay sinir ağı, Naive Bayes, Random Forest) denenmiş; 36 model ve 3 ölçütle 108 sonuç karşılaştırılmıştır.
  - Ölçütler: doğruluk (accuracy), duyarlılık (sensitivity) ve özgüllük (specificity). Araç bazlı en iyi sonuçlar slaytta verilmiştir (ekrandan, 01:50:00). KNN bütün araçlarda en düşük doğruluğu vermiştir; makaleye göre genel en iyi model MATLAB'deki yapay sinir ağıdır ve ROC eğrisinde en büyük alana sahiptir.
  - Öneri: yeni başlayanlar için Orange, ileri kullanıcılar için KNIME ve RapidMiner, programcılar için MATLAB ve Scikit-Learn.
- Sunum 8: Sağlık hizmetlerinde büyük veri analizi
  - Önerilen akış: Hadoop MapReduce ile öznitelik ve örnek sayısının azaltılması (50 öznitelik ve yaklaşık 101 bin örnekten 15 öznitelik ve 20.558 örneğe), karar ağacıyla öznitelikler arasında hiyerarşi kurulması, hiyerarşik dikkat ağıyla ilişki kurallarının belirlenmesi, Apriori ve çok sınıflı sınıflandırıcı.
  - MapReduce: girdi map adımlarında (anahtar, değer) çiftlerine dönüştürülür, ara değerler reduce adımlarında birleştirilir (ekrandan, 02:00:00).
  - Sonuçlar (ekrandan, 02:05:00): önerilen algoritmada hassasiyet, tespit olasılığı ve F1 0,99; diğer yöntemlerde tespit olasılığı ve F1 daha düşüktür.
- Sunum 9: Akıllı şebekelerde yük tahmini ve kararlılık analizi
  - Akıllı şebeke, dijital haberleşme ile üretim ve dağıtımın birleştiği yapıdır; yenilenebilir enerjinin değişken üretimini sisteme katmayı sağlar. Merkezi olmayan kontrol güvenlik ve tek arıza noktası sorunlarını azaltır ama hesaplama karmaşıklığını artırır.
  - Makaledeki tabloda (ekrandan, 02:25:00) önerilen geliştirilmiş karar ağacı (EDTC) %99,70 test doğruluğuyla en iyi, KNN %94,50 ile en düşüktür.
  - Sunucu, UCI Electrical Grid Stability verisinde (4 düğümlü yıldız şebeke, 10.000 örnek, 12 sürekli öznitelik, kararlı/kararsız etiketi) kendi denemesinde en iyi sonucu lojistik regresyonla (yaklaşık %99,85 doğruluk), en düşük sonucu KNN ile (yaklaşık %85,52) almıştır.
- Sunum 10: IoT'de derin öğrenmeyle korsan yazılım ve kötü amaçlı yazılım tespiti
  - Korsan yazılım tespiti: kaynak kodlar ön işleme, tokenizasyon, token ağırlıklandırma ve normalizasyondan geçirilir; bir derin sinir ağı kod benzerliğini (intihal) bulur (%96 doğruluk).
  - Kötü amaçlı yazılım tespiti: ikili dosya onaltılık dizelere, sonra 8 bitlik vektörlere (0-255) bölünür ve iki boyutlu renkli görüntüye dönüştürülür; bir CNN (evrişim, havuzlama, tam bağlı katman, softmax) bu görüntüyü sınıflandırır (ekrandan, 02:40:00). 229×229 görüntüyle F-ölçüsü %97,44, 224×224 ile %95,13'tür.
- Sunum 11: GRU ve Thompson örneklemesi ile dinamik slate tavsiyesi
  - Platformlar kullanıcıya "slate" adı verilen öğe listeleri sunar; kullanıcının tıklama ve kaydırma davranışı geri bildirimdir. Problem bağlamsal çok kollu haydut (contextual multi-armed bandit) olarak kurulur.
  - Bayesçi bir GRU modeli her öğenin tıklanma olasılığını tahmin eder. Üç strateji: açgözlü MAP (ekrandan, 02:55:00), tek Thompson örneklemesi ve slate içindeki her pozisyon için ayrı örnekleme yapan "in-slate" Thompson örneklemesi (daha fazla keşif ve çeşitlilik).
  - Veri: Norveç'teki bir ikinci el pazar yerinden 30 günlük davranış; 37,4 milyon etkileşim, 2,3 milyon kullanıcı, 1,3 milyon öğe; kamuya açılmıştır.
- Sunum 12: NLI verisinden evrensel cümle temsillerinin denetimli öğrenimi
  - Görüntü işlemede önceden eğitilmiş modellerin aktarılmasına benzer şekilde, SNLI verisiyle (yaklaşık 570 bin elle etiketlenmiş cümle çifti) denetimli olarak cümle kodlayıcı eğitilir. Etiketler: entailment, neutral, contradiction (ekrandan, 03:15:00).
  - LSTM, GRU, BiLSTM (ortalama ve maksimum havuzlama), self-attention ve hiyerarşik CNN gibi yedi kodlayıcı denenmiş; en iyisi maksimum havuzlamalı BiLSTM'dir. 64 milyon cümleyle aylarca eğitilen SkipThought'u çok daha az veri ve sürede geçmiştir.
  - COCO görüntü-başlık görevinde skorlar 37,9'dan 42,4'e ve 30,6'dan 33,2'ye çıkmıştır (ekrandan, 03:20:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Tıbbi veride açıklanabilirlik
  - Tıbbi veride modelin neden o kararı verdiğini açıklayabilmek önemlidir; bu yüzden karar ağaçlarına dayanan çözümler tercih edilir. Derin öğrenmede de açıklanabilir modeller öne çıkmaktadır.
- Veri dengesizliği
  - Normal ve anormal davranış sayıları arasında büyük fark olduğunda veriyi dengeleyip modeli öyle kurmak iyi bir çözüm olabilir.
- Adil karşılaştırma
  - Farklı araçları karşılaştırırken eğitim ve test bölmesinin bütün araçlara aynı verilmesi gerekir; aksi halde karşılaştırma adil olmaz.
- Veri setinin erişilebilirliği ve sürümü
  - Hoca her sunumda verinin kamuya açık olup olmadığını sordu. Aynı adlı veri setinin farklı tarihlerde yeni sürümleri çıkabilir; makaledeki öznitelik sayısı ile sitedeki uyuşmuyorsa sürüm ya da başka bir veri seti kontrol edilmelidir.
- Kuantum kümelemenin doğası
  - Kuantum kümelemede fizikteki matematik modelleme aracı olarak kullanılır; yapı olarak başka bir şey yoktur.

## Kısa Tekrar Notları

- Silinebilir öğe kümesi: silinince kaybedilen kazanç eşiğin altında kalan malzeme kümesi. Bitmap OR işlemi yeni adayın etkilediği ürünleri veri tabanını taramadan verir.
- Kuantum kümeleme: Schrödinger denkleminde $\hbar^2/m$ yerine $\sigma^2$; kümeler potansiyelin minimumları. Gauss çekirdeğine göre $\sigma$ değişimine daha dayanıklı.
- Loglardan hikayeye: ön işleme, çıkarım, çıkarsama, hikaye katmanları; yaklaşık %83 süre tasarrufu.
- RSVD = TrustSVD + matris çarpanlarına ayırma; MovieLens 100K'da RMSE 0,903.
- Cleveland kalp verisi: 303 kayıt, 13 öznitelik + hedef; temizlenince 297.
- Martino-Saltzman gezinme türleri: direct, random, pacing, lapping.
- KNN birçok karşılaştırmada en düşük başarıyı verdi (tembel öğrenme).
- MapReduce: map ile (anahtar, değer) çiftleri, reduce ile birleştirme.
- İkili dosyayı görüntüye çevirip CNN ile sınıflandırma: kötü amaçlı yazılım tespitinde bir yaklaşım.
- In-slate Thompson örneklemesi slate içi çeşitliliği artırır.
- Maksimum havuzlamalı BiLSTM ile NLI üzerinde eğitilen cümle temsilleri aktarım görevlerinde SkipThought'u geçti.

## Detaylı Açıklamalar

- Silinebilir öğe kümesi madenciliğinde temel maliyet her aday küme için veri tabanını taramaktır. Bitmap yaklaşımında her 1 elemanlı kümenin hangi ürünleri etkilediği bir kez hesaplanır. Örnekteki D ve G kümelerinin birleşimi için bitmap'ler VEYA'lanır: G'nin etkilediği tek ürün (7. ürün) zaten D'nin etkilediği ürünler arasında olduğundan DG'nin bitmap'i D'ninkiyle aynıdır, yani $(0,0,0,0,0,0,1,1,1,0,0)$ ve kaybedilen kazanç 350 olur (ara adım eklendi). Kazancın bitmap'ten sabit zamanda hesaplanabilmesi ve aday üretiminde veri tabanının taranmaması yöntemin hızını açıklar; karşılığında her küme için ek bir bit vektörü tutulur.
- Kuantum kümelemede her veri noktasının (kelimenin) çevresine bir Gauss dalga fonksiyonu konur, bunların toplamı $\psi$ olur. Uyarlanmış Schrödinger denklemi $V$ için çözüldüğünde potansiyel, verinin yoğun olduğu yerlerde çukurlar oluşturur ve bu çukurlar kümelerdir. Sunumda $\sigma$ değerinin artırılması Gauss çekirdekli yoğunluk tahmininde tepeleri birleştirip kümeleri bulanıklaştırırken, potansiyel tabanlı yaklaşımın minimumları koruduğu gösterildi. Hoca, buradaki "kuantum" sözcüğünün fiziksel bir şey değil, modellemede kullanılan matematik olduğunu belirtti.
- Siber güvenlik sunumunda veri madenciliği bölümü asıl olarak verinin farklı kaynaklardan toplanıp birleştirilmesidir: saldırı tespit sistemi (Snort) bir uyarı üretir, sistem bu uyarıdaki iç IP'nin kime ait olduğunu kurum içi kayıtlardan, dış IP'nin ne olduğunu açık kaynaklardan bulur ve zararlı yazılım tanımını ekleyerek şablona göre bir rapor yazar. Elle yazılan güvenlik raporuyla otomatik raporun içerik olarak benzer olduğu, ama sürenin büyük ölçüde kısaldığı gösterildi. Hoca yapının robotik süreç otomasyonuna benzediğini, veri madenciliği içeriğinin sınırlı kaldığını belirtti.
- RMSE, gerçek ve tahmin edilen değerlerin farklarının karelerinin ortalamasının kareköküdür: $\mathrm{RMSE} = \sqrt{\frac{1}{n}\sum_{i=1}^{n}(y_i - \hat{y}_i)^2}$. Sıfıra yakın olması iyidir. Sunumda RMSE'nin bağımlı değişkenin aralığına bağlı olduğu, bu yüzden aynı modelin farklı sürümlerini karşılaştırmak için uygun bir ölçüt olduğu belirtildi.
- Kalp hastalığı çalışmalarında aynı veri setinin (Cleveland) farklı yöntemlerle kullanıldığı görüldü. Tıbbi uygulamalarda hoca açıklanabilirliğin önemine dikkat çekti. Araç karşılaştırması yapan çalışmada ise aynı tekniğin farklı araçlarda farklı sonuç vermesinin, araçların varsayılan parametrelerinden ve veri bölmesinden kaynaklanabileceği konuşuldu. <!-- BELİRSİZ: Slaytta (ekrandan, 01:50:00) MATLAB satırında en doğru teknik "Destek Vektör Makinesi %85,86" yazıyor; sunucu ise genel en yüksek doğruluğun MATLAB'deki yapay sinir ağında olduğunu söyledi. Slayttaki etiket ile anlatım uyuşmuyor. -->
- Sağlık verisi sunumundaki tabloda F1 değerleri hassasiyet ve tespit olasılığının harmonik ortalamasıyla tutarlıdır: $F_1 = \frac{2PR}{P+R}$. Örneğin karar ağacı + Apriori + aykırı değer sınıflandırıcısı için $P=0{,}99$, $R=0{,}7$ ile $F_1 \approx 0{,}82$; RBF için $P=0{,}824$, $R=0{,}871$ ile $F_1 \approx 0{,}847$ çıkar (python ile kontrol edildi). Yalnız karar ağacında $P=0{,}89$, $R=0{,}65$ için hesap 0,75 verir, tabloda 0,74 yazmaktadır.
- Akıllı şebeke ve kalp hastalığı sunumlarında sunucular makaledeki yöntemleri açık veri setlerinde kendileri de denedi ve KNN'nin en düşük başarıyı verdiği gözlemini doğruladı. Akıllı şebeke denemesinde KNN için $k$ = 2, 3, 5, 8 değerleri denenmiş ve 3 seçilmiş; 2, 3 ve 5 katlı çapraz doğrulama da uygulanmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
