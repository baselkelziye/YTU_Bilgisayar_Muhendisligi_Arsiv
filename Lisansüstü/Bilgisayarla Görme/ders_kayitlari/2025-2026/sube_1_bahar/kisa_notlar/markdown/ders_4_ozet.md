# Ders 4 Çalışma Özeti

## Genel Konular

- Dersin biçimi
  - Ders, öğrencilerin dönem projelerini sunduğu bir oturumdur. Her öğrenci bir CVPR bildirisini inceledi, yöntemi kendi ortamında yeniden çalıştırdı ve çoğu durumda küçük bir değişiklik ya da karşılaştırma ekledi. Beş sunum yapıldı: görsel nesne takibi (DAM4SAM), pan-sharpening için uyarlanabilir dikdörtgen konvolüsyon (ARConv), DETR eğitiminde çok yollu denetim (Mr. DETR), karmaşık sahnelerde veri seti damıtma (EDF) ve açık görsel-dil modeli (Molmo ve PixMo). Her sunumdan sonra hoca katkıyı ve sonuçların makaleyle uyumunu sorguladı.
- Sunum 1: Görsel nesne takibinde dikkat dağıtıcıya duyarlı bellek (DAM4SAM)
  - Görsel nesne takibi (VOT): ilk karede sınırlayıcı kutuyla verilen hedefin video boyunca her karede konumunun bulunması. Girdi video ve ilk karedeki kutu, çıktı sonraki karelerde kutu ya da maske (ekrandan, 00:10:00).
  - Zorluklar: şekil değişimi (deformation), kapanma (occlusion), hızlı hareket ve ölçek değişimi, en önemlisi benzer görünümlü nesneler (distractor). Örnek: yan yana duran ya da iç içe giren iki benzer şişe.
  - Temel model SAM2 (Meta): kodlayıcı-çözücü yapısında, bellek tabanlı, kutu yerine maske üreten bir segmentasyon modeli. Belleği sabit boyutludur: sabit (FIXED) ilk kare ve son karelerden oluşan bir FIFO tamponu, her karede "always update" ile güncellenir (ekrandan, 00:15:00).
  - Sorun: benzer bir nesne hedefle karıştığında bellek hatalı maskelerle dolar, hata birikir ve izleyici sonunda yanlış nesneyi takip eder.
  - DAM4SAM çözümü: modeli yeniden eğitmeden yalnız bellek yönetimini değiştirmek. Bellek ikiye ayrılır: DRM FIFO (distractor resolving memory; ilk kare sabit, zaman damgasız) ve RAM FIFO (recent appearance memory; $t-2\Delta$, $t-\Delta$, $t-1$ gibi son görünümler) (ekrandan, 00:15:00).
  - DRM'e yalnız "çevrede benzer nesne varken hedefin yine doğru bulunduğu" kareler yazılır. Beş koşul (sözlü): tahmin maskesi boş olmamalı; iki DRM güncellemesi arasında en az 5 kare olmalı; alt maskeden gelen distractor sinyali olmalı ve ana maskeden ayrışma eşiği 0.7; tahmin edilen IoU 0.8'den büyük olmalı; maske alanı son 10 karenin medyan alanından en fazla yaklaşık %20 sapmalı.
  - DiDi (Distractor-Distilled) veri seti: mevcut benchmarklarda distractor olayları nadir olduğu için yazarlar distractor içeren sekansları topladı. Alt kümeler: GOT-10k 4, LaSOT 86, UTB180 56, VOT2020 7, VOT2022 27; toplam 180 sekans (ekrandan, 00:20:00).
  - Metrikler: Quality (tüm karelerde ortalama IoU), Accuracy (yalnız IoU > 0 olan karelerde ortalama IoU), Robustness (IoU > 0 olan karelerin oranı) (ekrandan, 00:20:00).
  - Öğrencinin eklentisi AC-DAM4SAM, iki koruma mekanizması (ekrandan, 00:25:00):
    - Görünüm tutarlılığı kapısı (ACG): hedefin HSV histogramı tutulur; EMA şablonu ($\alpha = 0.05$) yalnız yüksek güvenli karelerde güncellenir. Benzerlik $s_t = \max\big(BC(h_t^{cur}, h_t^{ema}),\ BC(h_t^{cur}, h_{init})\big)$ (BC: Bhattacharyya katsayısı). $s_t \ge 0.55$ ise DRM yazımına izin verilir; art arda 3 düşük benzerlikte DRM yazımı kapatılır.
    - Uyarlanabilir IoU eşikleri (AIT): son 30 karenin değerlerinden $\tau_t^{pIoU} = \max(P_{40}, 0.70)$ ve $\tau_t^{maskIoU} = \min(P_{60}, 0.80)$; sekans başında yeterli veri yokken özgün sabit eşiklere düşülür.
    - DRM'e yazım için üç koşulun hepsi sağlanmalı: pIoU ve alt-maske IoU uyarlanabilir eşikleri geçmeli, ACG geçilmeli.
  - Karşılaştırma: DAM4SAM, AC-DAM4SAM, SAMURAI (hareket bilgisi kullanan SAM2 tabanlı izleyici) ve farklı mimarili Cutie. SAM2 tabanlı üç yöntem genelde yakın sonuç verdi; Cutie belirgin biçimde düşük kaldı. AC-DAM4SAM özellikle VOT2020'de (uzun süreli kayıp ve yeniden bulma) daha iyi, VOT2022'de (kısa, yoğun distractor) özgün DAM4SAM daha iyi; LaSOT ve UTB180'de SAMURAI'nin hareket modeli avantajlı (ekrandan, 00:30:00).
  - Hız: SAM2 tabanlı yöntemler yaklaşık 3.7-4 FPS, Cutie 15 FPS üstünde ama başarısı belirgin düşük. Öğrenci makaledeki yüksek Robustness değerine (yaklaşık 0.94) ulaşamadığını belirtti.
- Sunum 2: Pan-sharpening için uyarlanabilir dikdörtgen konvolüsyon (ARConv) ve grup tabanlı değişiklik
  - Multispektral görüntü: 4-10 bant (kızılötesi, morötesi gibi görünmez dalga boyları dahil), spektral çözünürlüğü yüksek ama uzamsal çözünürlüğü düşük. Pankromatik görüntü: tek kanal, uzamsal çözünürlüğü yüksek (ekrandan, 00:40:00).
  - Pan-sharpening: iki görüntünün iyi yanlarını tek görüntüde birleştirmek. Literatür: PanNet (yüksek geçiren filtre sonrası eğitim; keskin kenarların geri kazanımı), FusionNet (detay enjeksiyonu; PAN ile MS farkını ağa verme, daha az iterasyonda yakınsama), CANConv (aynı kanalda bölgeye göre farklı ağırlıklar).
  - ARConv: her piksel için konvolüsyon çekirdeğinin yüksekliği ve genişliği öğrenilir; küçük nesneler (araba) ve büyük nesneler (bina) için farklı ölçekler. GPU her piksele farklı boyutlu konvolüsyon uygulayamadığı için sabit bir $k_h \times k_w$ (örnek $5 \times 3$) örnekleme ızgarası öğrenilen boyuta genişletilir, aradaki değerler bilineer interpolasyonla bulunur, her piksel bu $5 \times 3$'lük bloğa açılır ve stride'ı çekirdek boyutuna eşit sıradan bir konvolüsyonla sonuç alınır.
  - Öğrencinin değişikliği: öğrenilen yükseklik/genişlik haritalarının nesne şekillerini izlediğini gözleyip pikselleri gruplayarak her grup için öğrenmek. Group Learner katmanı her pikselin grup merkezine uzaklığını (offset) öğrenir. Boyutu küçültmek için Max Magnitude Pooling ve geri büyütmek için Normalized Bilinear Unpooling kullanıldı. Düz max unpooling 2×2 bloklar ve yüksek frekanslı sıçramalar ürettiği için uygun değildir.
  - Unpooling örneği (ekrandan, 00:45:00): $a = 2$, $b = 5$ için bilineer çekirdekle ağırlıklı toplam alınıp ağırlık toplamına bölününce köşe komşusu hücre 4.5 çıkar; max unpooling burada 2 verirdi.
  - Veri ve metrikler: QuickBird (yalnız açık alt küme, 1905 eğitim örneği). SAM (spektral açı; piksel renk vektörleri arasındaki açı, parlaklık ölçeğine duyarsız), ERGAS (ortalama spektral hata), Q4 (Universal Image Quality Index): $Q = \frac{\sigma_{xy}}{\sigma_x\sigma_y}\cdot\frac{2\bar x\bar y}{\bar x^2+\bar y^2}\cdot\frac{2\sigma_x\sigma_y}{\sigma_x^2+\sigma_y^2}$ (korelasyon, parlaklık bozulması, kontrast bozulması) (ekrandan, 00:50:00).
  - Sonuçlar: aynı U-Net içinde varsayılan, deformable, multiscale, ARConv ve grup tabanlı konvolüsyon karşılaştırıldı. Spektral metriklerde (SAM, ERGAS) multiscale yapı, Q4'te öğrencinin yöntemi önde; hata haritasında köşe ve kenarlarda daha az hata. Grup merkezlerinin beklendiği gibi nesne merkezlerinde değil, kırpma yüzünden çoğunlukla görüntü köşelerinde toplandığı görüldü.
- Sunum 3: Mr. DETR, DETR için çok yollu eğitim
  - Nesne tespiti: sınıflandırma ve konumlandırmanın birlikte yapılması; sınırlayıcı kutu ve güven skoru.
  - Geleneksel anchor tabanlı yöntemler çok sayıda aday kutu ve NMS (non-maximum suppression) gerektirir. DETR: CNN omurga, transformer kodlayıcı-çözücü, öğrenilebilir object query'ler, Hungarian eşleme ile bire bir (one-to-one) tahmin; NMS yok, uçtan uca.
  - DETR dezavantajları: yavaş yakınsama, küçük nesnelerde güçlük, uzun eğitim, query optimizasyonunda zorluk (ekrandan, 01:15:00).
  - One-to-one: her nesneye tek tahmin, denetim sınırlı, yakınsama yavaş. One-to-many: bir nesneye birden çok tahmin, hızlı öğrenme ama yinelenen tahminler. Mr. DETR ikisini birleştirir: eğitimde ek yollar, çıkarımda yalnız one-to-one yol; ek çıkarım maliyeti yok.
  - Yapı (ekrandan, 01:20:00): route-1 (o2m, ayrı FFN), route-2 (o2o, çıkarımda kalan ana yol), route-3 (o2m instruction token ile Instructive Self-Attention). Self-attention paylaşılır, cross-attention ortak.
  - Deney: COCO 2017 doğrulama kümesi (yaklaşık 5000 görüntü), T4 GPU, hazır ağırlıklar; DETR-R50, Align-DETR ve Mr. DETR 12 ve 24 epoch. Metrikler AP, AP50, AP75, AP_S/M/L. Sonuçlar makaleyle neredeyse aynı; çok yollu eğitimle AP yaklaşık 1 puan, küçük nesnelerde de artış.
- Sunum 4: Karmaşık sahnelerde veri seti damıtma (EDF)
  - Veri seti damıtma: büyük eğitim kümesinin bilgisini çok küçük sentetik bir kümeye aktarmak. IPC (images per class): 10 sınıfta IPC=1 için 10, IPC=50 için 500 sentetik görüntü (50.000 gerçek görüntü yerine) (ekrandan, 01:30:00).
  - Temel yöntemler: rastgele seçim, gradyan eşleme, dağılım eşleme (DM; öznitelik istatistiklerini taklit eder, hızlı), yörünge eşleme (MTT; uzman modellerin eğitim yörüngelerinden tampon oluşturur, öğrenci modelin yörüngesini yaklaştırır).
  - EDF: tüm piksellere eşit önem vermek yerine ayırt edici bölgeleri vurgular. Bir modül sınıflarda ortak gereksiz desenleri (ör. uçak resimlerinde gökyüzü) düşük yörünge kaybı üzerinden eler; diğeri Grad-CAM aktivasyonlarıyla nesne bölgelerinin gradyanlarını güçlendirir.
  - Comp-DD benchmark: ImageNet-1K tabanlı, Grad-CAM ile nesnenin kapladığı alan ölçülerek 8 ana kategoride kolay (nesne belirgin ve merkezde) ve zor (nesne küçük, arka plan gürültülü) kümeler (ekrandan, 01:35:00).
  - Öğrencinin deneyi: CIFAR-10, 4 katmanlı ConvNet, IPC 1 ve 50, türevlenebilir veri artırmalı ve artırmasız, 3 bağımsız çalıştırma. Uzman tamponu 10 uzmanla sınırlı kaldığı (makalede 100) için yörünge eşleme düşük çıktı ve EDF çalıştırılamadı.
- Sunum 5: Molmo ve PixMo, açık görsel-dil modeli
  - PixMo veri seti: açıklamalar insanlardan 60-80 saniyelik sesli anlatım olarak toplanıp metne çevrildi; soru-cevap (AskModelAnything), sentetik alt kümeler (ör. Docs, Clocks) ve nokta (point) etiketleri. Kutu yerine nesne orta noktası etiketlemek saymayı belirgin iyileştirir.
  - Molmo mimarisi (ekrandan, 01:50:00): ön işleyici, ViT görüntü kodlayıcı, çok başlı dikkat tabanlı bağlayıcı (connector), yalnız çözücülü LLM. Örtüşmeli kırpma, önce düşük sonra yüksek çözünürlüklü yamaları sıralı verme, attention pooling ile yamaları tek temsilci vektöre indirme.
  - Eğitim ayrıntıları: ön eğitimde yalnız metin tokenlarında dropout (modelin dil alışkanlığına yaslanmasını önlemek için), ince ayarda dropout yok; göreve özgü stil etiketleri.
  - Ablasyonlar (ekrandan, 01:55:00): CLIP ve SigLIP benzer; yalnız görüntüyle eğitilmiş DINOv2 bile 75.6 skor; kırpmasız 46.7, örtüşmesiz kırpma 53.4, örtüşmeli kırpma 54.1; uzunluk ipucu yaklaşık 53'ten 54'e. Gürültülü çok veri yerine temiz az veri daha iyi. Point-then-count (önce işaretle sonra say) zinciri saymada büyük artış.
  - Öğrencinin deneyi: Moondream 2 PixMo'nun bir alt kümesiyle (yaklaşık 600 örnek, 5 epoch, 8 transformer bloğu açık) ince ayarlandı, ChartQA'dan 20 grafiklik yerel test kümesinde Molmo-7B-D ile karşılaştırıldı. Molmo kesin eşleşme (EM %0) ve F1'de (%2.1) geride görünürken VQA skorunda (%45) önde; sebep uzun ve doğal cevapların katı metriklerce yanlış sayılması (ekrandan, 02:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Projede katkının ne olduğu
  - Hoca her sunumda öğrencinin makaleye kendi katkısını sordu; yalnız hazır modelleri çalıştırmak ile yöntemi değiştirip karşılaştırmak arasındaki farkı öne çıkardı.
- Sonuçların makaleyle karşılaştırılması
  - Sonuçların makaledekinden belirgin biçimde düşük olduğu durumlarda sebebin (küçük veri alt kümesi, sınırlı uzman tamponu, donanım) açıkça yazılmasını ve sonuçların iyileştirilmesini istedi.
- Değerlendirme kümesi ve veri erişimi
  - Hangi veri setinde denendiği, verinin açık olup olmadığı ve makaledeki deneylerle aynı alt küme mi kullanıldığı soruldu.

## Kısa Tekrar Notları

- SAM2 belleği: sabit ilk kare + FIFO, her karede güncellenir; benzer nesnede bellek kirlenir.
- DAM4SAM: eğitimsiz, yalnız bellek yönetimi; DRM (distractor çözülmüş kareler) + RAM (son görünümler).
- DiDi: 180 sekans; Quality, Accuracy, Robustness metrikleri.
- AC-DAM4SAM: HSV histogram + Bhattacharyya kapısı (0.55), yüzdelik tabanlı uyarlanabilir IoU eşikleri.
- Pan-sharpening: MS (çok bant, düşük uzamsal) + PAN (tek bant, yüksek uzamsal).
- ARConv: piksel başına öğrenilen çekirdek yüksekliği/genişliği; bilineer örnekleme ile sabit $k_h \times k_w$ ızgara.
- Q4 = korelasyon × parlaklık × kontrast terimi; SAM açı, ERGAS ortalama spektral hata.
- DETR: object query, Hungarian eşleme, NMS yok; yavaş yakınsar.
- Mr. DETR: eğitimde o2m yollar, çıkarımda yalnız o2o; ek maliyet yok.
- Veri seti damıtma: IPC; DM, MTT; EDF ayırt edici bölgeleri vurgular.
- Molmo: örtüşmeli kırpma, attention pooling, point verisi, point-then-count; katı metrikler uzun cevapları cezalandırır.

## Detaylı Açıklamalar

- Görsel nesne takibinde asıl zorluk, hedefe benzeyen nesnelerdir. SAM2 gibi bellek tabanlı izleyiciler son karelerin görünümünü bellekte tutarak hedefi izler; ancak bellek her karede koşulsuz güncellendiği için benzer bir nesne hedefle karıştığında hatalı maskeler belleğe girer ve hata kendini besler. DAM4SAM bu sorunu modeli yeniden eğitmeden, belleğe neyin yazılacağını denetleyerek çözer. Belleğin bir kısmı son görünümleri (RAM), diğer kısmı ise etrafta benzer nesne varken hedefin doğru bulunduğu "öğretici" kareleri (DRM) tutar. Böylece model zor anlarda hedefi ayırt etmek için doğru örneklere başvurur. Sunumdaki eklenti, DRM yazma kuralındaki sabit eşiklerin her videoya uymayabileceği düşüncesiyle eşikleri son 30 karenin dağılımından (yüzdelikler) uyarlamış ve renk histogramı temelli bir görünüm tutarlılığı kapısı eklemiştir. Kazanç özellikle hedefin uzun süre kaybolup geri geldiği VOT2020 alt kümesinde görülmüştür.
- Pan-sharpening, uydu görüntülerinde spektral ve uzamsal çözünürlük arasındaki fiziksel ödünleşimi aşmaya çalışır. ARConv'un fikri, sahnedeki nesnelerin ölçeği çok değiştiği için her piksele uygun çekirdek boyutunu öğrenmektir. Uygulamada GPU'ya uygun olması için sabit sayıda örnekleme noktası, öğrenilen yükseklik ve genişliğe göre yayılır ve noktaların değerleri bilineer interpolasyonla alınır. Sunumdaki grup tabanlı değişiklik, öğrenilen boyut haritalarını daha düzgün yapmayı amaçlar. Boyut haritaları öznitelik haritası değil uzunluk değeri olduğu için düz max unpooling yerine normalize bilineer unpooling kullanılmıştır: ağırlıklı toplam, katkı veren ağırlıkların toplamına bölünür. Örnekte $a=2$ ve $b=5$ için ara hücre $(0.25\cdot 2 + 0.5\cdot 5 + 0.5\cdot 5 + 0.25\cdot 5)/(0.25+0.5+0.5+0.25) = 6.75/1.5 = 4.5$ çıkar (ara adım eklendi, python ile doğrulandı).
- DETR, nesne tespitini kümeye tahmin problemi olarak ele alır: her object query bir nesneyi temsil etmeyi öğrenir ve Hungarian eşleme ile her gerçek nesneye tek bir tahmin atanır. Bu, NMS'yi gereksiz kılar ama her nesne için yalnız bir pozitif denetim sinyali olduğundan eğitim yavaştır. One-to-many eşleme daha çok sinyal verir ama yinelenen tahmin üretir. Mr. DETR, bu iki denetimi aynı çözücü içinde farklı yollara ayırarak çatışmayı azaltır ve ek yolları çıkarımda atarak hızdan ödün vermez.
- Veri seti damıtma, binlerce gerçek görüntünün yerine sınıf başına birkaç sentetik görüntü üretip bu küçük kümeyle eğitilen modelin performansını gerçeğe yaklaştırmayı hedefler. Yörünge eşleme, gerçek veriyle eğitilmiş uzman modellerin parametre yörüngelerini taklit eder; bu yüzden uzman tamponunun büyüklüğü sonuç için kritiktir. EDF ise karmaşık sahnelerde arka planın sentetik görüntüye bilgi taşımasını engellemek için ayırt edici bölgeleri Grad-CAM ile vurgular.
- Molmo çalışması, kapalı modellere yakın başarının iyi toplanmış ve açık bir veri setiyle elde edilebileceğini gösterir. Sesli anlatımla toplanan ayrıntılı açıklamalar, nokta etiketleri ve önce işaretleyip sonra sayma stratejisi başarının ana kaynaklarıdır. Sunumdaki deney ayrıca değerlendirme metriği seçiminin önemini gösterdi: doğru ama uzun cevap veren bir model, kesin eşleşme ve F1 gibi metriklerde haksız biçimde düşük, VQA ya da sayısal toleranslı metriklerde ise yüksek görünür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
