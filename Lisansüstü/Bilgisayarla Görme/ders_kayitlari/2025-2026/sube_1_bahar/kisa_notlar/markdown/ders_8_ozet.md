# Ders 8 Çalışma Özeti

## Genel Konular

- Oturumun biçimi: öğrenci proje sunumları
  - Bu derste dört öğrenci, seçtikleri güncel bir bilgisayarla görme bildirisini anlattı ve bildiriyi kendi ortamlarında yeniden üretme (reproduction) deneylerini sundu. Her sunumdan sonra hoca sorular sordu ve sonuçları yorumladı.
- Düşük ışıkta görüntü onarımı: DarkIR
  - Düşük ışıkta çekilen görüntüde aynı anda üç bozulma bulunur (ekrandan, 00:05:00): düşük aydınlatma, gürültü ve hareket bulanıklığı. Işık az olunca pozlama süresi uzar, elde çekimde hareket bulanıklığı oluşur. Sensör az ışık aldığı için gürültü artar.
  - Bu bozulmalar bağımsız değildir: parlaklık artırılınca gürültü daha görünür olur, bulanıklık giderilirken yapay kenarlar oluşabilir. Bu yüzden problem yalnız "parlaklık artırma" olarak değil, genel bir görüntü onarımı (restoration) problemi olarak ele alınır.
  - DarkIR, U-Net benzeri bir kodlayıcı-çözücü (encoder-decoder) ağdır. Kodlayıcı çözünürlüğü düşürüp kanal sayısını artırır ve aydınlatmayı düzeltmeye odaklanır. Çözücü, atlama bağlantılarının (skip connection) yardımıyla yüksek çözünürlüğe döner ve bulanıklığı giderir.
  - Kodlayıcı bloğu (EBlock) iki modülden oluşur (ekrandan, 00:10:00):
    - SpAM (uzamsal dikkat modülü): LN, 3×3 derinlemesine (depthwise) evrişim, 1×1 evrişim, 3×3 derinlemesine evrişim, Simple Gate, SCA (basitleştirilmiş kanal dikkati), 1×1 evrişim ve artık (residual) toplama.
    - Frekans MLP modülü: LN, FFT; genlik (amplitude) kolu 1×1 evrişim, Leaky ReLU, 1×1 evrişimden geçer, faz (phase) değişmeden taşınır; ardından IFFT, çarpma ve artık toplama.
  - Simple Gate kanalları iki yarıya bölüp birbiriyle eleman eleman çarpar; kanal sayısı yarıya iner ve hafif bir aktivasyon (kapılama) gibi çalışır. SCA, hangi kanalın daha önemli olduğunu öğrenir.
  - Temel varsayım: aydınlatma bilgisi Fourier uzayında daha çok genlikte taşınır. Bu yüzden genlik işlenir, faz korunur.
  - Çözücü bloğu (DBlock): DiSpAM farklı genişleme (dilation) oranlarına sahip derinlemesine evrişim dallarıyla farklı ölçeklerde bağlam toplar; küçük genişleme yerel ayrıntıyı, büyük genişleme geniş sahne ilişkisini yakalar. Gated FFN kanalı genişletir, Simple Gate uygular ve kanalı tekrar daraltır.
  - Kayıp fonksiyonu (ekrandan, 00:15:00): $L=\lambda_p L_{pixel}+\lambda_{pe}L_{percep}+\lambda_{ed}L_{edge}+L_{lol}$, $\lambda_p=1$, $\lambda_{pe}=10^{-2}$, $\lambda_{ed}=50$. Piksel kaybı renk ve parlaklığı, algısal kayıp üst düzey öznitelik benzerliğini, kenar kaybı ince ayrıntıyı korur; $L_{lol}$ kodlayıcının ara çıktısını denetler.
  - Veri seti: LOLBlur (düşük ışıklı, gürültülü ve bulanık girdi ile aydınlık ve keskin hedef çiftleri), 10.200 eğitim ve 1.800 test görüntüsü.
- DarkIR yeniden üretimi
  - Colab (A100) ortamı, 384×384 rastgele kırpma, döndürme ile veri çoğaltma, AdamW ve kosinüs öğrenme oranı planlayıcısı kullanıldı.
  - Karışık duyarlıklı eğitimde (AMP, FP16) Fourier işlemleri taşma ve NaN üretti. Frekans modülü FP32'de, geri kalan işlemler FP16'da çalıştırılarak sorun çözüldü.
  - Doğrulamada PSNR (piksel düzeyi yakınlık) ve SSIM (parlaklık, kontrast ve yapı benzerliği) izlendi. SSIM düzenli arttı, PSNR dalgalı seyretti; küçük parlaklık ve renk farkları PSNR'yi kolayca değiştirir.
  - Sonuçlar (ekrandan, 00:20:00):

    | Yöntem | Param. (M) | PSNR | SSIM |
    |---|---|---|---|
    | LEDNet | 7,40 | 25,74 | 0,850 |
    | FFTformer | 16,60 | 26,86 | 0,819 |
    | Restormer | 26,10 | 27,27 | 0,838 |
    | DarkIR-m (bildiri) | 3,31 | 27,00 | 0,885 |
    | DarkIR-m (yeniden üretim, 90K iterasyon) | 3,30 | 26,58 | 0,868 |

  - Bildiride 200K iterasyon vardı, yeniden üretimde 90K iterasyon yapılabildi; fark büyük olasılıkla bundan kaynaklanır. Görsel çıktılarda hafif bulanıklık kaldı.
  - Ablasyon: frekans tabanlı ek bir kayıp terimi PSNR, SSIM ve LPIPS'i kötüleştirdi; Charbonnier kaybı (30K iterasyon) temel modele yakın sonuç verdi.
- Tıbbi görüntü bölütlemede çözücü tasarımı: MCADS Decoder
  - Tıbbi bölütlemenin zorlukları: az veri (piksel düzeyinde maske hazırlamak pahalıdır), belirsiz sınırlar, sınıf dengesizliği (ör. elektron mikroskobu görüntüsünde arka planda çok sayıda hücre içi yapı) ve alan (domain) farkı (histopatoloji ile elektron mikroskobu görüntüleri farklıdır).
  - Bildirinin fikri: çözücü yalnız kodlayıcı bilgisini büyüten bir katman değil, bilgiyi seçen, önem sırasına göre filtreleyen ve sınır ayrıntısını geri kazanan bir katman olmalıdır.
  - Mimari (ekrandan, 00:30:00): değiştirilmiş U²-Net kodlayıcı ve MCADS çözücü. Çözücü DSUB, EUB, CASAB ve RLAB bloklarından oluşur. RLAB kodlayıcıdan gelen bilgiyi çözücüdeki bilgiyle uyumlu hâle getirir; CASAB kanal dikkati (CAM) ve uzamsal dikkatle (SAM) özellikle sınır bilgisini öne çıkarır.
  - Veri setleri: MoNuSeg ve DSB2018 (hedef: hücre çekirdeği), EM (elektron mikroskobu, hedef: mitokondri); TNBC yalnız test (zero-shot) için kullanıldı. MoNuSeg ve TNBC H&E boyalı patoloji görüntüleridir.
  - Metrikler: IoU ve Dice büyüdükçe, Hausdorff uzaklığı (HD95) ve ortalama yüzey uzaklığı (ASD) küçüldükçe sonuç iyidir. Hausdorff uzaklığı sınır hassasiyetini ölçer; bildirinin asıl kazancı bu metriktedir.
- MCADS yeniden üretimi: veri besleme protokolleri
  - ResNet-18 kodlayıcı ile U-Net, U-Net++ ve DeepLabV3+ çözücüleri denendi.
  - Resize protokolü (ekrandan, 00:35:00): görüntüler 256 ölçeğine indirildi; testte "direct" (model doğrudan tam boyutlu görüntüde) ve "resize-restore" (görüntü küçültülür, çıktı tekrar büyütülüp maskeyle karşılaştırılır) ayrı değerlendirildi. Resize-restore sonuçları belirgin biçimde iyileştirdi; EM'de IoU yaklaşık 14,77'den 62'ye çıktı.
  - Patch protokolü: 256×256 yama, stride 128. Yerel ayrıntıyı koruduğu için en iyi sonuçlar burada alındı (ekrandan, 00:40:00): MoNuSeg IoU yaklaşık 70, DSB2018 yaklaşık 86, EM yaklaşık 86-87.
  - Zero-shot (TNBC) sonuçları: MoNuSeg ile eğitilen model en iyiydi, çünkü iki veri seti de boyalı ve hedef yapı aynıdır. EM ile eğitilen modeller neredeyse hiçbir şey bulamadı: hem görüntü türü hem hedef yapı farklıdır.
- Biyomedikal bölütlemede paralel hibrit mimari: nnWNet
  - Biyomedikal bölütleme, görüntüdeki her pikselin organ, tümör, damar ya da hücre zarı gibi bir sınıfa atanmasıdır.
  - Mimari evrimi: saf CNN, sıralı (seri) hibrit CNN-Transformer, paralel hibrit. Seri hibritlerde "aktarım çelişkisi" vardır: evrişim katmanı önceki evrişim çıktısını, Transformer katmanı daha ham bir girdiyi bekler; katmanlar arası geçişte öznitelik akışı bozulur.
  - İkinci sorun: farklı bildirilerde farklı yama boyutu, veri bölünmesi ve veri çoğaltma kullanıldığı için karşılaştırmalar güvenilir değildir. nnWNet bütün modelleri nnUNet v2.3.1 çerçevesinde sıfırdan, 5 katlı çapraz doğrulamayla eğitir (ekrandan, 01:00:00).
  - Literatür (ekrandan, 00:55:00): nnUNet (otomatik yapılandırma), U²Net (iç içe U yapısı), BCUNet (iki kanallı, ~102M parametre), CMUNet (çok ölçekli evrişim); SwinUNet (saf Swin Transformer), H2Former, ConvFormer, DuAT.
  - nnWNet: W şeklinde, iki U-Net'in birleşimi gibi bir yapı. Her ölçekte LSB (yerel kapsam bloğu, 3×3 evrişim) ve GSB (küresel kapsam bloğu, öz dikkat) paralel çalışır ve çıktıları kanal birleştirme ile kaynaştırılır (çarpma, toplama ve birleştirme denendi, birleştirme en iyisiydi). Küçük ve büyük alıcı alanlar birbirini tamamlar.
  - Yaklaşık 7M parametre: BCUNet (102M), nnUNet (92M) ve ConvFormer (116M) modellerinden 3-15 kat küçük (ekrandan, 01:00:00).
  - Veri setleri: 2B olarak DRIVE (retina damarı), ISIC-2017 (deri lezyonu), Kvasir-SEG (polip), CREMI (nöron zarı); 3B olarak Parse2022, AMOS22, BTCV, ImageCAS. Zorluklar: 1-3 piksel genişliğinde ince yapılar, renk ve boyut çeşitliliği, düşük kontrast.
  - Metrikler: Jaccard, Dice, HD95 ve ASD. Seri bağlantılar sonucu kötüleştirdi; saf Transformer olan SwinUNet ince yapılı veri setlerinde başarısız oldu.
  - Yeniden üretim: yalnız erişilebilen 2B veri setleriyle, daha az epoch (60) ile. Kvasir-SEG ve ISIC'te bildiriye yakın sonuç alındı; CREMI'de büyük fark kaldı, büyük olasılıkla az epoch nedeniyle yetersiz öğrenme (underfitting).
- Gerçek zamanlı anlamsal bölütleme: GCNet (Golden Cudgel Network)
  - Anlamsal bölütleme her piksele bir sınıf atar. Gerçek zamanlı uygulamalarda (ör. otonom sürüş) doğruluk-hız dengesi gerekir.
  - Literatür: Transformer tabanlı yüksek doğruluklu ama yavaş modeller; tek dallı hızlı modeller; çok dallı modeller (bir dal bağlamı, bir dal ayrıntıyı öğrenir); dış öğretmen modele dayanan bilgi damıtma yaklaşımları.
  - GCNet eğitimde kendini büyütür (çok yollu bloklar), çıkarımda her bloğu tek bir 3×3 evrişime indirir (yeniden parametrelendirme). Eğitimde semantik (düşük çözünürlük) ve ayrıntı (yüksek çözünürlük) dalları, bilateral füzyon, OHEM çapraz entropi kaybı ve yardımcı bölütleme başlığı kullanılır; çıkarımda yardımcı başlık kaldırılır.
  - Yeniden parametrelendirme (ekrandan, 01:15:00): yollar 3×3→1×1, 1×1→1×1 ve (boyutlar uyuşuyorsa) artık yoldur; yollar arasında doğrusal olmayan aktivasyon yoktur. 3×3→1×1 yolu $y=(W_{1\times1}W_{3\times3})I_1(x)+(W_{1\times1}B_{3\times3}+B_{1\times1})=W'_{3\times3}I_1(x)+B'_{3\times3}$ ile tek 3×3 evrişime iner; 1×1 çekirdek sıfırla doldurularak 3×3'e, artık yol birim (identity) evrişim olarak 3×3'e çevrilir. Sonra bütün ağırlıklar ve sapmalar toplanır.
  - Veri setleri: Cityscapes (sıfırdan eğitim), CamVid ve Pascal VOC (Cityscapes ağırlıklarından ince ayar). GCNet-S, M ve L modelleri. Çıkarımda GFLOP ve parametre yarıdan fazla azalır, FPS 4-5 kat artar.
  - Yeniden üretim (ekrandan, 01:20:00): resmî kod, Kaggle (2× Tesla T4), CamVid ve Pascal VOC 2012, hazır Cityscapes ağırlıkları, GCNet-S ve GCNet-M. CamVid'de bildiriyle neredeyse aynı sonuç; Pascal VOC'de daha düşük (GCNet-M için en iyi mIoU 47,3). Küçük ve öğrenmesi zor sınıflarda sonuç düşük kaldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Eşli veri gereksinimi
  - Hoca DarkIR için, eğitimde aydınlık ve keskin hedef görüntünün (ground truth) gerekip gerekmediğini sordu: yöntemler bu açıdan ikiye ayrılır. DarkIR eşli (girdi-hedef) veriyle eğitilir.
- Yeniden üretim sonuçlarının yorumu
  - Bildirideki iterasyon sayısına (200K) karşı yeniden üretimdeki 90K iterasyonun "iki katından fazla" fark olduğunu vurguladı. Yaklaşık 3M parametreyle, iki kat ve daha fazla parametreli modellere yakın sonuç almanın iyi olduğunu söyledi.
- Küçük nesne ve görüntü küçültme
  - 1024×1024 görüntüyü 4 kat küçültmek, zaten küçük olan çekirdek ve mitokondri gibi nesnelerin alanını çok küçültür ve tanıma başarısını düşürür. Görüntüyü yamalara bölerek vermek daha doğrudur.
- Metriklerin yönü
  - Hausdorff uzaklığı küçüldükçe, Dice ve IoU büyüdükçe sonuç iyidir. Tablodaki farkların işaretini buna göre okumak gerekir.
- Zero-shot değerlendirmenin anlamı
  - Zero-shot, modelin hiç görmediği bir veri setinde (TNBC) başka veriyle eğitilmiş hâliyle test edilmesidir. Elektron mikroskobu verisiyle eğitilen modellerin boyalı patoloji verisinde başarısız olması, alan farkının önemini gösterir.

## Kısa Tekrar Notları

- Düşük ışık: düşük aydınlatma + gürültü + hareket bulanıklığı birlikte; problem genel onarım problemidir.
- DarkIR: kodlayıcıda SpAM + frekans MLP (genlik işlenir, faz korunur), çözücüde DiSpAM (farklı dilation) + Gated FFN.
- DarkIR kaybı: piksel + $10^{-2}\cdot$algısal + $50\cdot$kenar + $L_{lol}$.
- AMP'de FFT taşabilir: frekans kısmını FP32'de hesapla.
- PSNR piksel yakınlığı, SSIM yapısal benzerlik ölçer; ikisi de büyüdükçe iyidir.
- MCADS: çözücü bilgiyi seçer ve sınırı korur; asıl kazanç Hausdorff uzaklığında.
- Küçük nesnelerde resize yerine patch; resize kullanılıyorsa çıktıyı geri büyütüp (resize-restore) değerlendir.
- Zero-shot başarısı kaynak ve hedef alanın benzerliğine bağlıdır.
- nnWNet: her ölçekte paralel LSB (evrişim) + GSB (öz dikkat), kanal birleştirme, ~7M parametre, nnUNet çerçevesinde adil karşılaştırma.
- Seri CNN-Transformer hibritlerinde aktarım çelişkisi vardır.
- GCNet: eğitimde çok yollu, çıkarımda tek 3×3 evrişim; arada aktivasyon olmadığı için doğrusal birleştirme mümkündür.
- Metrikler: IoU/Jaccard, Dice (büyük iyi); HD95, ASD (küçük iyi); mIoU, FPS.

## Detaylı Açıklamalar

- DarkIR'ın kodlayıcısı, çözünürlüğü azaltırken modelin daha geniş bir bölgeye bakmasını sağlar. Kodlayıcı bloğundaki frekans MLP modülü, özniteliğin Fourier dönüşümünü alır ve genlik ile fazı ayırır. Aydınlatmanın genlikle ilişkili olduğu varsayıldığı için yalnız genlik iki 1×1 evrişim ve Leaky ReLU ile değiştirilir, faz olduğu gibi bırakılır, ters FFT ile uzamsal alana dönülür (ekrandan, 00:10:00). Böylece kodlayıcı yalnız çözünürlük düşüren bir bölüm değil, düşük ışıkta anlamlı bir temsil öğrenen bir bölümdür. Çözücü ise bu temsili yüksek çözünürlüğe taşırken farklı genişleme oranlı derinlemesine evrişimlerle hem yakın hem uzak bağlamı kullanır; bazı bozulmalar yalnız yakın komşulukla giderilemez.
- DarkIR'da tek bir kayıp yeterli değildir, çünkü yalnız piksel farkını azaltmak görsel olarak iyi bir çıktıyı garanti etmez. Piksel kaybı renk ve parlaklığı, algısal kayıp üst düzey benzerliği, kenar kaybı ince ayrıntıyı korur. $L_{lol}$ terimi kodlayıcının ara çıktısını denetleyerek kodlayıcının onarım açısından anlamlı bir ara temsil üretmesini sağlar (ekrandan, 00:15:00).
- Yeniden üretimde karşılaşılan sayısal sorun öğreticidir: AMP, işlemleri FP16'da çalıştırarak hızlandırır, ama Fourier dönüşümünün çıktıları FP16 aralığını aşabilir. Yalnız frekans modülü FP32'de bırakılarak hem hız korunmuş hem taşma ve NaN sorunu giderilmiştir.
- MCADS sunumundaki deney, mimariden bağımsız olarak veri besleme ve test protokolünün sonucu ne kadar değiştirdiğini gösterir. Küçültülmüş görüntüyle eğitilen modeli tam boyutlu görüntüye doğrudan uygulamak ölçek uyumsuzluğu yaratır; testte de aynı küçültmeyi yapıp çıktıyı geri büyütmek bu uyumsuzluğu giderir. Yama tabanlı eğitimde (256×256, stride 128) nesneler küçülmediği için yerel ayrıntı korunur ve en iyi sonuçlar alınır (ekrandan, 00:40:00).

  | Veri seti | Model | IoU | Dice | HD95 | ASD |
  |---|---|---|---|---|---|
  | MoNuSeg | U-Net | 70,05 | 82,33 | 9,95 | 2,55 |
  | MoNuSeg | U-Net++ | 70,24 | 82,46 | 9,85 | 2,56 |
  | MoNuSeg | DeepLabV3+ | 68,07 | 80,95 | 10,34 | 2,72 |
  | DSB2018 | U-Net | 85,71 | 92,03 | 5,77 | 1,38 |
  | DSB2018 | U-Net++ | 85,96 | 92,19 | 5,91 | 1,38 |
  | DSB2018 | DeepLabV3+ | 83,98 | 90,99 | 6,24 | 1,50 |
  | EM | U-Net | 86,32 | 92,61 | 28,10 | 6,16 |
  | EM | U-Net++ | 87,30 | 93,18 | 19,03 | 4,98 |
  | EM | DeepLabV3+ | 80,60 | 89,22 | 42,05 | 7,32 |

- nnWNet'in temel iddiası, yerel ve küresel öznitelik çıkarımını sıralı değil paralel yapmanın aktarım çelişkisini ortadan kaldırdığıdır. LSB küçük alıcı alanıyla yerel ayrıntıyı, GSB büyük alıcı alanıyla uzak pikseller arasındaki ilişkiyi yakalar; her ölçekte birleştirildikleri için öznitelik akışı süreklidir (ekrandan, 01:00:00). Makale sonuç tablosunda yeşil renk nnUNet'ten iyi, turuncu nnUNet'ten kötü, kırmızı eğitim başarısızlığı ya da belirgin düşüş, kalın yazı en iyi sonucu gösterir (ekrandan, 01:05:00).
- GCNet'in yeniden parametrelendirmesi evrişimin doğrusallığına dayanır. İki evrişim arasında aktivasyon yoksa ardışık iki evrişim tek bir evrişimle, paralel yollar ise ağırlıkların toplamıyla ifade edilebilir. Arada doğrusal olmayan bir işlem olsaydı bu birleştirme yapılamazdı; bu yüzden aktivasyon bloğun sonunda tek bir kez uygulanır (ekrandan, 01:15:00). Bu eşdeğerlik küçük rastgele tensörlerle python'da sayısal olarak doğrulandı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
