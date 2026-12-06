# Ders 5 Çalışma Özeti

## Genel Konular

- Oturumun biçimi: öğrenci makale sunumları
  - Bu derste öğrenciler seçtikleri bilgisayarla görme makalelerini ve varsa kodlarını sundu. Altı sunum yapıldı: ABINet (metin tanıma), PyTracking (görsel nesne takibi çerçevesi), SlowFast (video hareket tanıma), çekişmeli üretici ağlarla beyin MR görüntüsü üretimi, PointRend (görüntü segmentasyonu) ve CenterTrack (çoklu nesne takibi).
  - Hoca sunumların arasında sorular sordu; GAN sunumunda beklenen değer kavramını ekranda kendisi açıkladı.
- ABINet: sahne metni tanıma (scene text recognition)
  - Metin okuma iki ayrı modelle yapılır: önce tespit (detection) modeli kelimeleri sınırlayıcı kutuya alır, sonra tanıma (recognition) modeli kutunun içinde ne yazdığını bulur.
  - Eğitimde sentetik veri kümeleri (MJSynth, SynthText), testte gerçek dünya veri kümeleri kullanılır. Gerçek veri kümeleri düzenli (regular: ICDAR 2013, IIIT 5K-Words) ve düzensiz (irregular: ICDAR 2015) diye ikiye ayrılır (ekrandan, 00:10:00).
  - Model üç parçadır: görme modeli (ResNet + Transformer + konum dikkati), dil modeli ve füzyon modeli. Dil modeli görme modelinin olasılık çıktısını alır ve dilin yapısını kullanarak düzeltir; iki model arasındaki gradyan akışı kesilmiştir.
  - Füzyon kapısı: $\mathbf{G} = \sigma([\mathbf{F}_v, \mathbf{F}_l]\mathbf{W}_f)$, $\mathbf{F}_f = \mathbf{G} \odot \mathbf{F}_v + (1-\mathbf{G}) \odot \mathbf{F}_l$ (ekrandan, 00:20:00).
  - Düzeltme yinelemeli yapılır (uygulamada 3 tur); kayıp, üç modelin çapraz entropi kayıplarının ağırlıklı toplamıdır. Etiketsiz veriyle sözde etiket (pseudo label) üretip öz-eğitim (self-training) uygulanır.
- PyTracking: PyTorch tabanlı görsel nesne takibi çerçevesi
  - Görsel nesne takibi ve video nesne segmentasyonu için genel bir Python çerçevesidir; model eğitimi için LTR kütüphanesi kullanılır.
  - İçinde altı takipçi vardır: KeepTrack, LWL, KYS, PrDiMP, DiMP ve ATOM. ATOM, çevrimdışı eğitilen bir hedef tahmin modülü (IoU tahmini) ile çevrimiçi eğitilen bir hedef sınıflandırma modülüne dayanır (ekrandan, 00:50:00).
  - Webcam, kayıtlı video ve veri kümesi üzerinde ayrı betiklerle çalıştırılır; sonuçlar Visdom ile görselleştirilir.
- SlowFast: video hareket tanıma
  - İki paralel yol vardır: yavaş yol (slow pathway) seyrek kare alır (stride 16) ve uzaysal/anlamsal bilgiye, yani nesne tanımaya odaklanır; hızlı yol (fast pathway) yoğun kare alır (stride 2) ve zamansal bilgiye, yani hareket tanımaya odaklanır.
  - Hızlı yol 8 kat fazla kare işler ama kanal sayısı 1/8'dir; bu yüzden toplam hesaplamanın yalnızca yaklaşık %20'si hızlı yola düşer.
  - Hızlı yoldan yavaş yola yanal bağlantılarla (lateral connections) bilgi aktarılır: time-to-channel, time-strided sampling, time-strided convolution (ekrandan, 01:20:00). Sonda global ortalama havuzlama ve tam bağlı katman ile sınıflandırma yapılır.
- Çekişmeli üretici ağlarla (GAN) beyin MR görüntüsü üretimi
  - GAN, birbirine karşı eğitilen bir üretici (generator) ve bir ayırt ediciden (discriminator) oluşur.
  - Amaç fonksiyonu: $\min_G \max_D L(G,D) = \mathbb{E}_{x\sim p_r}[\log D(x)] + \mathbb{E}_{z\sim p_z}[\log(1 - D(G(z)))]$ (ekrandan, 01:35:00).
  - Beklenen değer: $E[X] = \sum_i x_i p_i$, bir fonksiyon için $E[g(X)] = \sum_i g(x_i) p_i$. Olasılıklar eşitse bu, aritmetik ortalamaya dönüşür (hocanın açıklaması, 01:39:24).
  - Çalışmada DCGAN ve WGAN karşılaştırılmış, BRATS 2016 veri kümesinden T1, T1c, T2, FLAIR ve birleşik (concat) görüntüler üretilmiştir. WGAN daha gerçekçi sonuç vermiş, görsel Turing testinde uzmanlar sahte görüntüleri gerçekten ayıramamıştır.
- PointRend: görüntü segmentasyonunu bir render problemi gibi ele almak
  - Semantik segmentasyon her pikseli sınıflar; örnek segmentasyonu (instance segmentation) aynı sınıftaki nesneleri de ayrı ayrı maskeler.
  - Mask R-CNN 28×28 kaba maske üretir; nesne sınırları pürüzlü kalır. PointRend kaba tahminden başlayıp yalnız belirsiz noktalarda (genelde sınırlarda) yinelemeli olarak çözünürlüğü artırır: 28×28 → 56×56 → 112×112 → 224×224 (ekrandan, 02:15:00).
  - Eğitimde nokta örnekleme stratejileri: düzenli grid, düzgün (uniform), hafif taraflı (k=3, β=0.75) ve ağır taraflı (k=10, β=0.75); en iyisi hafif taraflı örneklemedir (ekrandan, 02:20:00).
  - Her nokta için ince taneli (CNN öznitelik haritasından çift doğrusal enterpolasyon) ve kaba tahmin öznitelikleri birleştirilir, tüm noktalarda paylaşılan küçük bir MLP ile etiket tahmin edilir.
- CenterTrack ve çoklu nesne takibi (multi-object tracking, MOT)
  - Zorluklar: gerçek zamanlı çalışma, kutuya giren arka plan, örtüşme (occlusion) ve kimlik değişimi (ID switch).
  - Başarı ölçütleri: IoU, $\text{MOTA} = 1 - \frac{\sum_t (FN_t + FP_t + IDS_t)}{\sum_t GT_t}$ (ekrandan, 02:40:00), MOTP, mostly tracked / partially tracked / mostly lost.
  - İki yaklaşım vardır. Tespit ile takip (tracking-by-detection; SORT, DeepSORT, UniTrack, ByteTrack): önce ayrı bir modelle tespit yapılır, sonra öznitelik uzaklığı ve Kalman + IoU uzaklığıyla eşleştirilir. Ortak tespit ve takip (joint detection and tracking; JDE, CenterTrack, FairMOT): ardışık iki kare tek bir ağa verilir, ağ hem kutuları hem kimlikleri döndürür.
  - CenterTrack, nesneleri merkez noktalarıyla bulur (CenterNet tabanlı) ve her merkez için bir sonraki karedeki yer değiştirmeyi (offset) tahmin eder. Yalnız ardışık iki kareye baktığı için kareden çıkıp geri gelen nesneye aynı kimliği veremez.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bir makaleyi derinlemesine anlatmak, çok sayıda makaleyi yüzeysel geçmekten iyidir
  - PyTracking sunumunda altı model hızla geçilince hoca, bir makaleye yoğunlaşıp onu düzgün anlatmayı tercih ettiğini söyledi.
- Sunum slaytı kısa ve görsel olmalı
  - Makaleden paragraf kopyalanan slaytlar dinleyiciyi zorlar. Hoca "7×7 kuralı"nı önerdi: bir slaytta en çok yedi madde, her maddede en çok yedi kelime. Mümkünse vurucu resimlerle anlatılmalıdır.
- Beklenen değerin anlamı
  - GAN kaybındaki $\mathbb{E}$ ifadesi karmaşık görünse de, her olası değerin fonksiyon değerini olasılığıyla çarpıp toplamaktır. Pratikte örnekler üzerinden alınan ortalamaya karşılık gelir; aynı örnek iki kez geçiyorsa olasılığı iki katına çıkmış olur.
- Kodun gerçekten çalıştırılması
  - Hoca sunumlarda kodun canlı çalıştırılmasını ve çıktının gösterilmesini istedi; GAN kodunda gürültünün üreticiye girdi olduğunu ve ayırt edicinin nasıl etiketlendiğini adım adım sordu.
- Kavramların tanımını bilmek
  - Hoca sunumlarda "kanal" ve "mAP" gibi terimlerin ne demek olduğunu sordu; sunulan bir yöntemdeki her terimin tanımı bilinmelidir.

## Kısa Tekrar Notları

- Metin tanıma: tespit ve tanıma ayrı modellerdir; eğitim sentetik, test gerçek veriyle yapılır.
- ABINet: görme + dil + füzyon; dil modeli dil bilgisiyle düzeltir; görmeyle dil arasında gradyan kesilir; füzyon bir sigmoid kapıdır; düzeltme 3 tur yinelenir.
- ABINet çıktısı 26 karakter konumu × 37 sınıftır (26 harf + 10 rakam + dizi sonu); en fazla 25 karakter okunur.
- ABINet doğruluğu kelime düzeyindedir: kelime birebir eşleşmezse yanlış sayılır.
- PyTracking: KeepTrack, LWL, KYS, PrDiMP, DiMP, ATOM; eğitim LTR ile, görselleştirme Visdom ile yapılır.
- SlowFast: yavaş yol stride 16 (nesne/uzay), hızlı yol stride 2 (hareket/zaman); hızlı yolda 8 kat kare, 1/8 kanal, maliyet yaklaşık %20.
- GAN: $G$ kaybı küçültür, $D$ büyütür; $D(x)$ gerçeklik olasılığıdır, $G(z)$ gürültüden üretilen veridir.
- DCGAN: üreticide transpoze konvolüsyon, batch normalization, ReLU, son katmanda tanh; ayırt edicide konvolüsyon, LeakyReLU, sigmoid. WGAN: Wasserstein uzaklığından türetilen kayıp.
- PointRend: kabadan inceye uyarlamalı alt bölme; yalnız belirsiz noktalar yeniden tahmin edilir; 224×224 maskeyi 4× conv kafasından çok daha az FLOP ile üretir.
- MOT: MOTA = 1 − (FN + FP + IDS) / GT; MT ≥ %80, ML < %20 izlenen süre.
- SORT: Kalman + IoU; DeepSORT: ek olarak Re-ID öznitelikleri ve kosinüs benzerliği; CenterTrack: merkez noktası + offset, iki kare girdi.
- Takipte en belirleyici bileşen tespittir; tespit kötüyse takip iyi olamaz.

## Detaylı Açıklamalar

- ABINet'in görme modeli. Girdi Batch×3×32×128 boyutundadır. Özelleştirilmiş 5 katmanlı ResNet bunu Batch×512×8×32 öznitelik haritasına indirir. Konum kodlaması (positional encoding) eklendikten sonra çok başlı dikkat (multi-head attention) katmanlarından geçer. Ardından konum dikkati (position attention) uygulanır: sorgu (query) karakter konumlarının kodlamasıdır (0'dan 25'e), anahtarlar (key) öznitelikleri işleyen bir U-Net'ten gelir. Böylece her karakter konumu için ilgili bölgeler öne çıkar. Sonuç Batch×26×512 olur, tam bağlı katman ve softmax ile Batch×26×37 olasılık matrisi elde edilir (ekrandan, 00:15:00). Ölçekli nokta çarpımı dikkatinde sorgu ile anahtar matris çarpımına sokulur, öznitelik boyutuyla ölçeklenir, softmax'tan geçirilir ve değerle (value) çarpılır.
- ABINet'in dil modeli ve füzyonu. Dil modeli 26×37'lik olasılık matrisini tam bağlı katmanla 512 boyuta çıkarır, konum kodlaması ekler, sonra $N$ kez tekrarlanan çok başlı dikkat + ileri beslemeli bloklardan geçirir. Görme modelinden dil modeline gradyan akışı kesildiği için dil modeli girdiden bağımsız olarak dilin kendisini öğrenir. Sunumdaki örnekte parlama yüzünden "showing" kelimesindeki "w" harfi "v" gibi görünür; görme modeli "v" der, dil modeli böyle bir kelime olmadığını bilip "w" olasılığını artırır. Füzyonda iki 512 boyutlu vektör birleştirilir (1024), $\mathbf{W}_f$ ile 512'ye indirilir, sigmoid ile 0-1 arası kapı $\mathbf{G}$ elde edilir ve iki modelin çıktıları bu kapıyla ağırlıklandırılır (ekrandan, 00:20:00). Sunucu, makalede $\mathbf{F}_v$ ve $\mathbf{F}_l$ için olasılık matrisi dendiğini, kodda ise olasılıktan önceki 512 boyutlu özniteliklerin kullanıldığını belirtti.
- ABINet'in sonuçları ve sınırları. Sunucunun aktardığına göre ICDAR 2013'te %97,7, ICDAR 2015'te %86,9 kelime doğruluğuna ulaşılmıştır. İngilizce için eğitilmiş model, Türkçe bir kelimede bozulma fazlaysa onu İngilizce bir kelimeye yaklaştırma eğilimindedir; örneğin "ü" üstündeki noktaları bozulma gibi görebilir.
- SlowFast'in maliyet hesabı. Saniyede 64 kare ve 224×224 boyutlu bir klipte yavaş yol 4 kare, hızlı yol 32 kare alır. Yavaş yolda 64 kanal varken hızlı yolda 8 kanal kullanılır. Kanal sayısındaki bu azalma, kare sayısındaki artışı dengeler. Yöntem Kinetics-400, Kinetics-600, Charades ve AVA üzerinde ImageNet ön eğitimi olmadan test edilmiştir.
- GAN'ın kodla eğitimi. Sunumdaki Fashion MNIST örneğinde her yığın için önce gürültüden sahte görüntüler üretilir ve gerçek görüntülerle birleştirilir. Ayırt edici, sahtelere 0, gerçeklere 1 etiketiyle eğitilir. Sonra ayırt edici dondurulur ve birleşik GAN modeli yeni gürültü ile hepsi 1 olan etiketlerle eğitilir; bu adım üreticiyi ayırt ediciyi kandırmaya iter (ekrandan, 01:55:00).
- PointRend'in hesaplama avantajı. 4× conv maske kafası 28×28 çıktıda 0,5B FLOP ve 0,5M aktivasyon gerektirir; 224×224 çıktıda bu 34B FLOP ve 33M aktivasyona çıkar. PointRend 224×224 çıktıyı 0,9B FLOP ve 0,7M aktivasyonla üretir (ekrandan, 02:25:00).
- Kalman filtresiyle takip. Her kutunun durumu merkez koordinatları, en-boy oranı, yüksekliği ve bunların hızlarıdır. Sabit hız varsayımıyla bir sonraki karedeki kutu tahmin edilir, yeni karedeki tespitlerle IoU uzaklığı hesaplanır ve en çok örtüşen tespite önceki kimlik verilir. Hareket tutarsızsa tahmin kötüleşir. DeepSORT önce görünüm öznitelikleriyle (kosinüs benzerliği), eşleşmeyenleri Kalman + IoU ile eşleştirir ve geçmiş karelerin özniteliklerini sakladığı için kısa süre kaybolan kişiye aynı kimliği verebilir.
- Ders sonrası notlar.
  - ABINet sunumunda sınıf sayısı önce 36 diye söylendi; doğrusu tablodaki gibi 37'dir (26 harf + 10 rakam + 1 dizi sonu) (ekrandan, 00:15:00).
  - CenterTrack sunumundaki MOTA slaytında FP "Missing Detection" diye yazılmıştı. Doğrusu: FN (false negative) kaçırılan tespit, FP (false positive) yanlış alarmdır. Sunucunun sözlü anlatımı doğruydu.
  - PointRend sunumunda FLOPs "kesişim üzerine birleşim işlem sayısı" diye açıklandı. Doğrusu, kayan noktalı işlem sayısıdır (slayttaki altyazıda "çarpma-ekleme" sayısı).
  - SlowFast sunumunda mAP, kutunun ne kadar doğru çizildiği diye açıklandı. Doğrusu, sınıf başına hesaplanan ortalama kesinliklerin (average precision) ortalamasıdır (mean average precision). Ayrıca "kanal", videodaki renk kanalı değil, konvolüsyon katmanlarının öznitelik haritası kanal sayısıdır.
  - CenterTrack sunumunda eşleştirmenin açgözlü (greedy) yapıldığı söylendi. SORT ve DeepSORT büyük olasılıkla Macar algoritmasıyla (Hungarian) atama yapar; CenterTrack ise açgözlü eşleştirme kullanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
