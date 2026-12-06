# Ders 8 Çalışma Özeti

## Genel Konular

- Dersin yapısı: öğrenci proje sunumları
  - Bu derste sekiz öğrenci, güncel bir bilgisayarla görme makalesini (çoğu CVPR 2024) ve bu makaleyle ilgili kendi uygulamalarını sundu. Hoca her sunumdan sonra sorular sorarak kavramları netleştirdi.
- RT-DETR: gerçek zamanlı DETR tabanlı nesne tespiti
  - YOLO hızlıdır ama NMS (Non-Maximum Suppression) adımı gecikmeye ve ek ayar gereksinimine yol açar. DETR (DEtection TRansformer) mimarileri NMS'ten kurtulsa da gerçek zamanlı kullanıma uygun değildir (ekrandan, 00:25:00).
  - Önceki iyileştirmeler: Deformable DETR daha verimli bir attention yapısı sunar; DAB-DETR attention'a nesne konumu önbilgisi verir; DN-DETR / DINO / Co-DETR eğitim kararlılığına odaklanır; ancak bunların çoğu çıkarım süresi ya da CPU/gömülü çalıştırma için uygun değildir (ekrandan, 00:15:00).
  - Temel bileşenler: backbone (CNN), verimli hibrit encoder, belirsizlik-minimal sorgu seçimi ve decoder (ekrandan, 00:20:00).
  - Backbone üç ölçekte öznitelik verir: S3 (80x80), S4 (40x40), S5 (20x20). Yalnız en küçük ölçek olan S5 self-attention'a (AIFI) girer; böylece hesap yükü azalır. Çıktısı, up-sampling ve down-sampling ile S4 ve S3 ile birleştirilir (CCFF füzyonu). Amaç anlamsal bilgi ile piksel düzeyindeki ayrıntıyı ölçekler arasında paylaştırmaktır.
  - Sorgu seçimi: Deformable DETR en iyi sınıf skoruna sahip 300 pikseli, DINO en iyi kutuları sorgu olarak seçer. RT-DETR hem sınıf olasılığını hem kutu güvenini (IoU) birlikte kullanır; hedef etiket 1.00 yerine IoU'ya göre (örneğin 0.77) yazılır ve kayıp buna göre hesaplanır.
  - Sonuçlar: COCO üzerinde ResNet-101 backbone'lu sürüm, YOLOv8'e göre daha düşük gecikmeyle daha yüksek AP (yaklaşık %54-55) verir.
  - Öğrencinin uygulaması: yaklaşık 20 basit görüntüde SVM + kayan pencere (sliding window) ile klasik nesne tespiti. Gerçek zamanlı denemede portakal şeklinden dolayı elma olarak algılanabildi.
- EfficientSAM ve segmentasyon modellerinin karşılaştırılması
  - SAM (Segment Anything Model) çok iyi segmentasyon yapar ama büyük ve yavaştır (ViT-H yaklaşık 632 milyon parametre). EfficientSAM, ViT-Tiny ve ViT-Small gibi hafif encoder'lar ve maskeli görüntü ön eğitimi (görüntünün bir kısmını gizleyerek öğrenme) ile benzer doğruluğu çok daha az hesapla vermeyi amaçlar.
  - Uygulama: COCO 2017 doğrulama kümesinden farklı kategorilerde 5 görüntü seçildi. Her görüntüye elle tek bir prompt noktası verildi. EfficientSAM (ViT-Small), SAM, DeepLabV3 (ResNet-50) ve Mask R-CNN karşılaştırıldı (ekrandan, 00:30:00).
  - Ölçüt: IoU (Intersection over Union), yani kesişim alanının birleşim alanına oranı.
  - Gözlemler: Tek prompt noktası, iki insanın olduğu görüntüde yalnız birinin bölütlenmesine yol açtı. DeepLabV3 eğitildiği sınıflarda olmayan iki kategoride hiç sonuç vermedi. DeepLabV3 ve Mask R-CNN genelde en yüksek IoU'yu verdi; EfficientSAM düşük kaynakla tatmin edici sonuç verdi. Mask R-CNN ve DeepLabV3 prompt almaz, doğrudan görüntü üzerinde çalışır.
- Test zamanında doğrusal yöntemlerle dağılım dışı (OOD) veri tespiti
  - Problem: Model eğitildiği sınıfların dışından bir örnek gelince onu yine de bildiği bir sınıfa, çoğu zaman yüksek güvenle atar. Eğitim verisi dağılım içi (ID, in-distribution), diğerleri dağılım dışı (OOD) kabul edilir. Bir skor fonksiyonu ve eşikle OOD örnekler ayrılır.
  - Yaygın skorlar (ekrandan, 00:50:00):
    - MSP: maksimum softmax olasılığına dayanır; düşük değer modelin emin olmadığını gösterir.
    - Energy: Helmholtz serbest enerjisine dayanır; yüksek enerji OOD olasılığını artırır.
    - KL Divergence: tahmin edilen softmax dağılımı ile uniform dağılımın uzaklığı.
    - ODIN: MSP'yi girdi üzerinde sıcaklık ölçekleme ve FGSM pertürbasyonu ile iyileştirir.
  - RTL (Robust Test-time Linear): Ham skor $S$, son katman öznitelikleri $X$ ve parametre $\beta$ ile doğrusal bir regresyon kurulur, $\beta$ en küçük kareler (OLS) ile bulunur, $\delta$ hata payıdır. Böylece ID ve OOD skorları birbirinden uzaklaşır.
  - RTL++: Tüm örnekleri kullanmak hatalı örnekleri de katar. Normalizasyon, PCA ile boyut azaltma ve Lasso regresyonu ile en güvenilir küçük bir örnek grubu seçilir.
  - Online RTL: Video gibi akan verilerde tüm veri baştan yoktur; yöntem batch'ler üzerinde sıralı çalışır ve RTL'e çok yakın (%1-3 fark) sonuç verir.
  - Değerlendirme: ROC eğrisi, AUROC ve FPR. RTL aynı TPR seviyesinde daha düşük FPR sağlar ve AUROC'u artırır (ekrandan, 00:55:00).
  - Öğrencinin bulguları (ekrandan, 01:00:00): ODIN ham hâliyle zaten yüksek skor verir, RTL ve RTL++ onu belirgin şekilde kötüleştirir; MSP'de RTL nötr, RTL++ hafif iyileşme; Energy'de RTL hafif, RTL++ belirgin iyileşme; KL'de RTL hafif, RTL++ belirgin iyileşme. ODIN yaklaşık 3 kat yavaş çalıştı; RTL'in ek maliyeti birkaç saniye.
- Üretken görüntü dinamikleri (Generative Image Dynamics)
  - Amaç: Tek bir durağan görüntüden sahnedeki nesnelerin (örneğin rüzgârda sallanan çiçek, ağaç, mum alevi) nasıl hareket edeceğini tahmin edip video üretmek.
  - Spektral hacim (spectral volume): Her pikselin zaman içindeki hareketi Fourier dönüşümüyle frekans bileşenlerine ayrılır; uzamsal konum ve zaman değişimi bilgisini birlikte içerir (ekrandan, 01:05:00). Doğal hareketlerde düşük frekanslar baskındır.
  - Normalizasyon: Eski yöntemler tüm frekansları 0-1 aralığına ölçekleyince yüksek frekanslı bileşenler kayboluyordu; yöntem her frekans için ayrı ölçekleme yapar.
  - Hareket tahmini: Latent diffusion modeli (encoder, U-Net ile gürültü giderme, decoder) spektral hacmi üretir; frekans attention'ı farklı frekanslara farklı ağırlık verir.
  - Görüntü oluşturma: Zaman alanında 2B yer değiştirme $\mathcal{F}(p) = FFT^{-1}(\mathcal{S}(p))$ ile elde edilir. Birden fazla piksel aynı çıkış konumuna düşebildiği için "feature pyramid softmax splatting" ile derin görüntü tabanlı render uygulanır (ekrandan, 01:10:00).
  - Ölçütler: FID, KID (küçük veri setlerinde daha güvenilir) ve FVD (zaman boyutunu da hesaba katar); düşük değer daha gerçekçi demektir. Kayan pencere FID ve DT-FVD grafiklerinde önerilen yöntem kare indeksi arttıkça sabit kalır, diğer yöntemler bozulur (ekrandan, 01:15:00).
  - Ablasyon: Frekans bandı sayısı olarak 16 en iyi sonucu verdi. Çok hızlı (yüksek frekanslı) hareketlerde yöntem başarısızdır.
  - Öğrencinin uygulaması: U-Net (genlik, frekans, faz) ve çerçeve sentezi modeli az sayıda videoyla eğitildi; PSNR, SSIM ve LPIPS ölçütleri tanıtıldı.
- Gerçek zamanlı pozlama düzeltme (CoTF)
  - Pozlama düzeltme, görüntünün kontrast ve parlaklığını ayarlayarak ışık miktarını dengeler. Az pozlanmış (under-exposed) görüntüde histogram karanlık piksellerde, aşırı pozlanmış (over-exposed) görüntüde parlak piksellerde yoğunlaşır.
  - Klasik yöntemler histogram eşitleme ve gama düzeltmedir. 3D LUT yöntemleri ucuzdur ama yalnız global dönüşüm yapar, yerel bölgelerde yetersiz kalır; düzgün (uniform) alt örnekleme renk bilgisi kaybına yol açar.
  - CoTF iki koldan oluşur: Global dönüşüm kolu adaptif alt örnekleme (renk geçişi yoğun bölgeler sık, gökyüzü ve gölge gibi düz bölgeler seyrek örneklenir), 5 katmanlı CNN, üç temel 3D LUT ve ağırlıklarıyla ($w_1, w_2, w_3$) genel renk, parlaklık ve kontrastı düzeltir (ekrandan, 01:45:00). Piksel bazlı kol bilinear alt örnekleme ve hafif bir encoder-decoder ile yerel düzeltme yapar. İki çıktı RAM modülüyle füzyonla birleştirilir.
  - Öğrencinin deneyi (az pozlanmış görüntü): CoTF PSNR 23.76 / SSIM 0.87; histogram eşitleme PSNR 17.83 (SSIM daha yüksek); gama düzeltme ($\gamma = 0.82$) PSNR 22.65 / SSIM yaklaşık 0.82; adaptif gama PSNR 24.06 dB / SSIM 0.8298 (ekrandan, 01:50:00). Aşırı pozlanmış görüntüde tüm yöntemlerin başarısı düştü.
  - Gama düzeltmede $\gamma < 1$ görüntüyü aydınlatır, $\gamma > 1$ koyulaştırır.
- DiffuseMix: diffusion modelleriyle etiket koruyan veri artırma
  - Klasik veri artırma (çevirme, döndürme, bulanıklaştırma) ve mevcut karıştırma (mix-up) yöntemleri önemli bölgeleri kaybedip etiket belirsizliği yaratabilir.
  - Üç adım (ekrandan, 02:10:00): (1) Girdi görüntüsü ve rastgele seçilen bir prompt (snowy, sunset, watercolor art, autumn vb.) diffusion modeline verilip yeni görüntü üretilir; (2) özgün ve üretilen görüntü ikili bir maskeyle yan yana birleştirilip hibrit görüntü elde edilir; (3) rastgele bir fraktal görüntü $\lambda$ katsayısıyla harmanlanır.
  - Fraktal harmanlama görsel karmaşıklığı artırarak özellikle adversarial saldırılara karşı dayanıklılığı yükseltir (ekrandan, 02:05:00).
- HoT (Hourglass Tokenizer) ile verimli 3B insan pozu tahmini
  - Video tabanlı poz transformer'ları çok doğrudur ama attention maliyeti kare sayısının karesiyle büyür.
  - HoT kum saati biçiminde iki aşamalı bir çerçevedir: token budama (pruning) ile az sayıda temsilci token seçilir, işlem yapılır, sonra token geri kazanımı (recovery) ile tam dizi üretilir (ekrandan, 02:20:00).
  - Girdi $F \times J \times 2$ boyutlu 2B poz dizisidir ($F$ kare sayısı, $J$ eklem sayısı); poz gömme ile $F \times J \times C$ öznitelikleri elde edilir. Budama, yoğunluk tepeleri tabanlı kümeleme ile küme merkezlerini seçer; geri kazanım, öğrenilebilir token'larla attention kullanır. Sequence-to-sequence ve sequence-to-frame modlarında çalışır.
  - Sonuçlar (ekrandan, 02:25:00): MixSTE'de FLOPs 277.25 G'den 167.52 G'ye (%39.6 azalma) inerken MPJPE 40.9'dan 41.0'a çıktı; MotionBERT'te FLOPs %51.8 azaldı, MPJPE 39.8'de kaldı. Öğrencinin denemesinde süre 10 dakikadan 6.5 dakikaya indi.
- FreeU ile U-Net tabanlı tıbbi segmentasyon
  - U-Net, encoder (max pooling ile çözünürlük azaltma), bottleneck ve decoder'dan oluşur; skip connection'lar ayrıntıyı decoder'a taşır.
  - FreeU decoder tarafında iki ölçek parametresi ekler: biri bottleneck (omurga) özniteliklerini, diğeri skip connection özniteliklerini ağırlıklandırır.
  - Uygulama (ekrandan, 02:35:00): 2.146 görüntülük Brain Tumor Segmentation veri seti (640x640 gri seviyeli MRI), %70/%20/%10 bölünme, Adam, başlangıç öğrenme oranı 0.001, BCE + Dice kaybı, 15 epoch.
  - Hocanın düzeltmesi: Veri setindeki maskeler dikdörtgen kutulardır; segmentasyon için nesnenin gerçek sınırlarını içeren maskeler gerekir, bu veri seti bu iş için uygun değildir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kısaltmaların açılımı söylenmeli
  - Hoca, sunumda NMS ve DETR gibi kısaltmaların açılımının hiç yazılmadığını eleştirdi: NMS (Non-Maximum Suppression) çakışan kutuları elemek için, DETR (DEtection TRansformer) ise transformer tabanlı tespit için kullanılır.
- Makine öğrenmesinden derin öğrenmeye geçiş
  - Klasik öznitelik çıkarımı + makine öğrenmesi yerine artık derin öğrenme yöntemlerine doğru kayıldığını vurguladı.
- Maske (ground truth) ile tahminin karıştırılmaması
  - "Mask" başlığı ground truth'u, "Segmentation" başlığı tahmini göstermelidir. Görselleştirmede renklerin anlamı ve başlıklar tutarlı olmalıdır.
- Prompt noktasının anlamı
  - Segment Anything tarzı modellerde tek nokta, kullanıcının hangi nesneyi bölütlemek istediğini en pratik şekilde işaretlemesini sağlar; o noktadaki dokuya bağlı olarak nesne bölütlenir. Dikdörtgen çizmek işi tespite (detection box) yaklaştırır.
  - Prompt almayan modellerde (Mask R-CNN), noktanın bulunduğu bölgede düşük güvenle de olsa bir tahmin olup olmadığına bakılarak karşılaştırma yapılabilir.
- Referans görüntü sorusu
  - Pozlama düzeltme gibi değerlendirmelerde "referansın ne?" sorusu önemlidir. İdeal koşullarda çekilmiş görüntü sentetik olarak az ya da aşırı pozlanmış hâle getirilir ve model ideal görüntüye ne kadar yaklaştığına göre ölçülür.
- Segmentasyon için uygun etiket
  - Dikdörtgen kutu maskeleri tespit etiketidir; segmentasyon ince sınırları bulmayı hedeflediği için bu tür etiketler yetersizdir.
- Veri ayrımı fikri
  - Hoca, tespit ve segmentasyona odaklanmadan önce verinin dağılım dışı olup olmadığını ayırma fikrini ilginç ve önemli buldu.

## Kısa Tekrar Notları

- RT-DETR: NMS'siz, gerçek zamanlı DETR; yalnız S5 ölçeğinde self-attention, ölçekler arası CCFF füzyonu, IoU farkında sorgu seçimi.
- EfficientSAM: SAM'in hafif sürümü; maskeli ön eğitim; tek nokta prompt ile segmentasyon.
- IoU = kesişim / birleşim.
- OOD skorları: MSP, Energy, KL Divergence, ODIN. RTL bunların üstüne doğrusal regresyonla kalibrasyon yapar; RTL++ Lasso ile güvenilir örnek seçer; Online RTL batch'lerle çalışır.
- ROC/AUROC: aynı TPR'de düşük FPR daha iyi ayrım demektir.
- Generative Image Dynamics: spektral hacim, latent diffusion, $\mathcal{F}(p) = FFT^{-1}(\mathcal{S}(p))$, softmax splatting; FID/KID/FVD.
- CoTF: global (adaptif alt örnekleme + 3D LUT) + piksel bazlı (encoder-decoder) dönüşüm, füzyon.
- Gama: $\gamma < 1$ aydınlatır, $\gamma > 1$ koyulaştırır.
- PSNR yüksek = piksel düzeyinde referansa yakın; SSIM yapısal benzerlik (1'e yakın iyi); LPIPS algısal benzerlik (düşük iyi).
- DiffuseMix: prompt'lu diffusion üretimi, maskeyle birleştirme, fraktal harmanlama.
- HoT: token budama + geri kazanım; FLOPs %40-50 azalırken MPJPE neredeyse aynı.
- FreeU: U-Net decoder'ında bottleneck ve skip özniteliklerini ölçekleyen iki parametre.
- Segmentasyon için piksel düzeyinde maske gerekir; kutu maskesi yetmez.

## Detaylı Açıklamalar

- RT-DETR'in hız kazanmasının iki ana kaynağı vardır. Birincisi, maliyetli self-attention işleminin yalnız en düşük çözünürlüklü (20x20) öznitelik haritasında yapılmasıdır; daha yüksek çözünürlüklü 40x40 ve 80x80 haritalar attention'a girmez, yalnız füzyon adımında birleştirilir. Füzyonda 20x20'lik çıktı bilinear interpolasyonla büyütülüp 40x40'lık CNN çıktısıyla birleştirilir (concatenate), ardından konvolüsyon blokları uygulanır; aynı işlem 80x80 için tekrarlanır, sonra ters yönde down-sampling yapılır. İkincisi, decoder'a giden sorguların belirsizliği azaltacak biçimde seçilmesidir: sorgu seçiminde yalnız sınıf olasılığı değil kutu doğruluğu (IoU) da hedefe katılır.
- EfficientSAM sunumunda prompt kavramı tartışıldı. Prompt alan modeller (SAM, EfficientSAM) kullanıcı tarafından işaretlenen noktaya göre nesneyi bölütler; prompt almayan modeller (Mask R-CNN, DeepLabV3) görüntüdeki tüm tanımlı sınıfları bölütler. Bu yüzden karşılaştırma yapılırken prompt almayan modellerin çıktısında noktanın bulunduğu bölgeye bakmak daha adil olur. Bir öğrencinin "milyonlarca görüntüde prompt noktası nasıl otomatik belirlenir?" sorusuna sunumda kesin bir cevap verilmedi.
- OOD tespiti, eğitilmiş bir modelin gerçek kullanımda karşılaştığı bilinmeyen sınıfları ayırmaya çalışır. RTL, son katman öznitelikleri ile ham skor arasında doğrusal bir ilişki kurup skorları kalibre eder. Öğrencinin deneylerinde etkinin veri setine ve modele göre değiştiği görüldü: ResNet ve Places365 ile yapılan bir denemede Energy skoru %48'den %90'a çıktı, FPR 95'ten 57'ye indi; CIFAR-10'da etki daha zayıftı. ODIN yüksek skor verse de yavaş olduğu için gerçek zamanlı kullanıma uygun bulunmadı; gerçek zamanlı işlerde Online RTL önerildi.
- Üretken görüntü dinamiklerinde temel fikir, insanların bir sahneye bakınca onun rüzgârda nasıl sallanacağını tahmin edebilmesine benzer bir öngörüyü modele kazandırmaktır. Hareket doğrudan piksel uzayında değil frekans uzayında (spektral hacim) temsil edilir, çünkü doğal salınım hareketleri az sayıda düşük frekanslı bileşenle iyi ifade edilir. Hoca, kare sayısı arttıkça diğer yöntemlerde kalitenin düşmesinin nedenini sordu; öğrenci bunu diğer yöntemlerin frekansları sabit bir aralıkta tutmasına bağladı.
- CoTF sunumunda klasik yöntemlerle karşılaştırma yapıldı. Adaptif gama, görüntüyü bölgelere ayırıp her bölgeye ayrı gama katsayısı uyguladığı için CoTF'in yerel düzeltme fikrine en yakın klasik yöntem olarak seçildi. Az pozlanmış görüntüde CoTF iyi sonuç verdi ama klasik adaptif gamadan belirgin şekilde ayrışmadı; aşırı pozlanmış görüntüde bütün yöntemlerin PSNR'ı düştü.
- HoT, mevcut video poz transformer'larına (MixSTE, MotionBERT) eklenebilen bir modüldür. Token budama ile sadece temsilci karelerin token'ları işlenir; sequence-to-sequence modunda geri kazanım modülüyle tam dizi yeniden kurulur, sequence-to-frame modunda yalnız merkez karenin pozu tahmin edilir. 2B pozlar bir videodan HRNet ile çıkarılıp COCO eklem biçimine dönüştürülerek HoT'a verilebilir.
- FreeU sunumunda U-Net ile FreeU'lu U-Net beyin tümörü MRI görüntülerinde karşılaştırıldı. Çok küçük tümör bölgelerinde iki model de başarısız oldu. Hoca, veri setindeki maskelerin dikdörtgen kutu olduğunu, bunun segmentasyon için uygun olmadığını belirtti ve uygulamanın piksel düzeyinde etiketli başka bir tıbbi veri setiyle tekrarlanmasını önerdi.
- Ders sonrası not: CoTF sunumunda PSNR'ın "0.20 ile 0.30 arası" iyi kabul edildiği söylendi; PSNR desibel cinsindendir ve kastedilen büyük olasılıkla 20-30 dB aralığıdır.
- Ders sonrası not: FreeU sunumunda öğrenme oranı sözlü olarak 0,01 diye söylendi; slaytta başlangıç öğrenme oranı 0.001 yazıyor (ekrandan, 02:35:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
