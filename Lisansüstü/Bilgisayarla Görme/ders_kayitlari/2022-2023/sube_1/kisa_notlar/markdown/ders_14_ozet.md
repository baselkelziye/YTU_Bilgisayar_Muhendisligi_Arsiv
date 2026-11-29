# Ders 14 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci makale sunumları (son bölüm)
  - Dönemin son dersi de öğrenci makale sunumlarına ayrıldı. Dokuz öğrenci, çoğu CVPR 2022 ve 2023'te yayımlanmış birer makaleyi anlattı; sunumların ardından hoca sorular sordu ve yorum yaptı.
  - Konular: ölçek tahmini (ScaleNet), veri güdümlü şerit tanımlayıcıları (Eigenlanes), otonom araçlar için şerit tabanlı yol planı tahmini, esnek yama boyutlu görüntü dönüştürücüsü (FlexiViT), MR görüntülerinden kortikal yüzey çıkarımı (Vox2Cortex), tek görünümden NeRF öğrenme (LOLNeRF), prototip tabanlı anlamsal bölütleme (ProtoSeg), stil artırma ve ikili normalleştirme ile çapraz modalite tıbbi görüntü bölütleme, Dynamic Sparse R-CNN.
- ScaleNet: ölçek tahmini için sığ bir mimari
  - Problem: aynı sahnenin farklı uzaklık ve açılardan çekilmiş iki görüntüsü arasındaki ölçek farkını kestirip ilgi noktalarının (interest point, keypoint) eşleşmesini artırmak. Ölçek tahmini olasılık dağılımı olarak yapılır.
  - Kullanım alanları: kamera konumu ve derinlik kestirimi, otonom araçlarda uzaktaki ve yakındaki nesneleri tanıma, farklı pozlardan 3B yeniden oluşturma.
  - Temel kavramlar: uzamsal piramit eşleme (görüntüyü 4'e, sonra daha küçük parçalara bölüp her parçada öznitelik histogramı alma; tek histogramı aynı olan iki görüntü bu yolla ayırt edilir) ve SIFT.
  - SIFT (David Lowe, 1999): ilgi noktası, dedektör ve tanımlayıcı. İyi bir ilgi noktası yerel olarak zengin içerikli ve tekil olmalı, dönme, ölçek ve ışıktan etkilenmemeli, belirgin bir imzası (signature) olmalı (ekrandan, 00:10:00). Görüntü giderek bulanıklaştırılır, Gauss farkları (Laplacian of Gaussian yaklaşıklığı) alınır ve ölçek uzayında uç noktalar aranır.
  - SIFT ölçek, dönme ve kısmi örtüşmede (clutter) başarılıdır; yalnız küçük bakış açısı değişikliklerinde iyi çalışır, bu yüzden derinlik içeren işlemlerde yetersiz kalır (ekrandan, 00:15:00).
  - CNN ile çok ölçekli tespitte görüntü piramidi ve kayan pencere pahalıdır; evrişimi doğrudan öznitelik haritasına uygulamak tek geçişte bütün pencere konumlarının sonucunu verir ve örtüşen bölgelerin tekrar hesaplanmasını önler.
  - İlgili çalışmalar: ASIFT, MODS, çok ölçekli yöntemler, AffNet, sahneye özgü yöntemler (ekrandan, 00:20:00).
  - ScaleNet, genişletilmiş (dilated) evrişimli atrous uzamsal piramit havuzlama, öz ve çapraz korelasyon katmanları kullanır; çıktı, iki görüntü arasındaki ölçek oranının olasılık dağılımıdır. Tek başına değil, SIFT, SuperPoint, R2D2, D2-Net, Key.Net gibi eşleme yöntemlerinin önüne eklenen bir katman olarak eşleşme sayısını artırır.
- Eigenlanes: yapısal olarak çeşitli şeritler için veri güdümlü şerit tanımlayıcıları
  - Virajlı, az görünen ve karmaşık şeritlerde önceki yöntemlerin (LaneATT vb.) zayıflığını hedefler; yeni bir veri kümesi (SDLane) de önerilir.
  - Her şerit $N$ dikey örnek noktasındaki $x$ koordinatlarıyla $\mathbf{x}=[x_1,\dots,x_N]^T$ olarak, $L$ şerit $\mathbf{A}=[\mathbf{x}_1,\dots,\mathbf{x}_L]$ matrisiyle temsil edilir ve $\mathbf{A}=\mathbf{U}\boldsymbol{\Sigma}\mathbf{V}^T$ tekil değer ayrışımı uygulanır (ekrandan, 00:30:00). İlk $M$ sol tekil vektör (eigenlane) şerit uzayını oluşturur; her şerit bunların doğrusal birleşimidir.
  - SIIC-Net: kodlayıcı-kod çözücü (ResNet-50), öz şerit tanıma (SI) ve şeritler arası korelasyon (IC) modülleri. IC modülü $\mathbf{R}=\phi_1(Y_a)\times\phi_2(Y_a)^T$ ile şerit çiftleri arasında ilişki puanı üretir; en iyi şerit kümesi maksimum ağırlıklı küme seçimi (MWCS) ile bulunur (ekrandan, 00:35:00).
  - Değerlendirme: TuSimple, CULane ve SDLane; kesinlik (precision), duyarlılık (recall) ve F-ölçüsü.
- Otonom araçlar için şerit tabanlı yol planı tahmini
  - Hareket tahmini (motion forecasting): kendi yolunu planlamak için çevredeki araçların gelecekteki yörüngesini kestirmek.
  - Şerit bilgisini vermenin gerekçesi: her şerit segmenti ayrıntılı bir plan temsil eder, model şerit-araç etkileşimini yakalar, şerit tabanlı planlar araçlar arasında paylaşılabilir (ekrandan, 00:45:00).
  - Ortam, kuş bakışı görüntü yerine graf olarak temsil edilir; öz dikkat ve çapraz dikkat kullanılır; birden çok olası yörünge açıkça üretilir.
  - Yöntem akışı: harita ve ajan alt grafları, şekil kodlayıcı, etkileşim kodlayıcı ($\sigma(QK^T/\sqrt{d_k})V$ biçiminde dikkat), sınıflandırma ve yörünge regresyonu başlıkları, NMS (ekrandan, 00:50:00).
- FlexiViT: esnek yama boyutlu görüntü dönüştürücüsü
  - ViT görüntüyü yamalara böler, doğrusal izdüşümle gömme vektörlerine çevirir, öğrenilebilir sınıf (CLS) belirteci ve konum gömmeleri ekler, dönüştürücü kodlayıcıdan geçirir (ekrandan, 01:15:00).
  - Yama boyutu doğruluk ile hesaplama/çıkarım süresi arasında bir ödünleşimdir. FlexiViT eğitimde her yığın için yama boyutunu 48 ile 8 arasında rastgele seçer; tek model bütün yama boyutlarında iyi çalışır.
  - ImageNet-1k'da sabit yama boyutlu ViT yalnız eğitildiği boyutta en iyi sonucu verirken FlexiViT bütün boyutlarda yakın doğruluk verir (ekrandan, 01:20:00).
- Vox2Cortex: 3B MR taramalarından kortikal yüzey çıkarımı
  - Klasik araçlar (FreeSurfer vb.) bir görüntü için saatler sürer. Vox2Cortex 3B CNN (U-Net benzeri) ile bölütleme yapıp öznitelikleri bir GNN'e aktarır ve bir şablon ağı (mesh) deforme ederek sol/sağ pial ve beyaz madde yüzeylerini birlikte çıkarır (ekrandan, 01:30:00).
  - Eğriliğe göre ağırlıklandırılmış Chamfer kaybı kıvrımları daha keskin yakalar.
  - Tutarlılık testinde ortalama yüzey uzaklığı 0,228 mm, çıkarım süresi 18,0 s (hızlı sürüm 2,1 s); FreeSurfer 4 saatten uzun sürer (ekrandan, 01:35:00).
  - Sınırlılık: hasar ya da tümör gibi anormallikleri düzleştirip yok gibi gösterebilir; bu yüzden tanı/sınıflandırma için değil görüntüleme için önerilir.
- LOLNeRF: tek görünümden NeRF öğrenme
  - Amaç: çok görüntülü kurulum yerine bir nesne sınıfının tek görünümlü görüntülerinden 3B yapı öğrenmek. Her görüntü için gizli kod öğrenilir; ön plan ve arka plan NeRF'leri ayrıdır.
  - Kamera konumu, 2B yüz işaret noktalarının kanonik 3B işaret noktalarına en küçük kareler hizalamasıyla kestirilir.
  - 3DMM gibi örgü tabanlı yöntemler saç ve gözlük gibi ayrıntılarda zorlanır (ekrandan, 01:45:00).
- ProtoSeg: anlamsal bölütlemeye prototip bakışı
  - Mevcut yöntemler (FCN/dikkat ağı ile parametrik softmax ya da sorgu vektörleri) "parametrik prototip öğrenme" olarak yorumlanır (ekrandan, 02:10:00).
  - Önerilen yöntem, piksel özniteliklerini kümeleme ile elde edilen, öğrenilemeyen (parametrik olmayan) sınıf prototiplerine benzerlikle sınıflandırır.
  - FCN, HRNet, Swin ve SegFormer omurgalarında ADE20K, Cityscapes ve COCO-Stuff veri kümelerinde (ekrandan, 02:15:00) mIoU'yu yaklaşık 0,6 ile 1,5 puan artırır.
- Stil artırma ve ikili normalleştirme ile çapraz modalite tıbbi görüntü bölütleme
  - Amaç: tek bir kaynak modalitesiyle (örneğin MR) eğitilip yeniden eğitim olmadan görülmemiş hedef modaliteye (örneğin BT) genellenebilen bölütleme (ekrandan, 02:30:00).
  - Bezier eğrisiyle gri ton dönüşümü yapılarak kaynağa benzer ve benzemeyen görüntüler üretilir; iki ayrı toplu normalleştirme (ikili normalleştirme) kullanılır; testte stil tabanlı yol seçimi yapılır.
  - BraTS'ta T2 kaynaklı deneyde ortalama Dice %54,44, karşılaştırılan en iyi yöntemde %35,17 (ekrandan, 02:35:00).
- Dynamic Sparse R-CNN
  - R-CNN ailesi: R-CNN, Fast, Faster, Mask, Sparse R-CNN (ekrandan, 02:45:00). Sparse R-CNN sabit sayıda öğrenilmiş öneriyle çalışır ve eşleştirmede Macar algoritmasını kullanır.
  - Yenilikler: dinamik etiket atama (DLA), dinamik öneri üretimi (DPG) ve uzman ağırlıklarını üreten merdiven yapısı (ekrandan, 02:50:00).
  - COCO 2017'de her aşamada Sparse R-CNN'den yüksek AP (6. aşamada 45,0'a karşı 47,2) (ekrandan, 02:55:00); eğitim süresi daha uzun (37 saate karşı 27 saat).

## Hocanın Özellikle Vurguladığı Kısımlar

- Klasik yöntemlerin yeniden değerlendirilmesi
  - SIFT ve görüntü piramitleri gibi klasik yöntemler CNN'lerle birlikte geri plana itilmişti; bunları CNN tabanlı bir çalışmada yeniden kullanan bir CVPR bildirisini görmek hocaya ilginç geldi.
- Problemi ortaya koyma biçimi
  - Şerit tabanlı yol planı tahmini sunumunda hoca, çözülen problemin ve onu ortaya koyuş şeklinin ilginç olduğunu belirtti.
- Tıbbi görüntülemede uzmanlarla çalışma
  - Bu tür çalışmalarda hekimlerle bir arada olmak ve onların neye odaklandığını görmek, problemi doğru tanımlamak için çok önemlidir.
- Kazancın bedeli
  - Bir yöntemin getirdiği başarı artışı için ödenen hesaplama süresi ve donanım bedeli de raporlanmalıdır; ProtoSeg sunumunda bunun eksikliği soruldu.
- Grafiklerin eksenlerini açıklamak
  - FlexiViT sunumunda hoca grafiklerin yatay ve dikey eksenlerini ayrıntılı olarak sordu; sonuç grafiklerinin neyi gösterdiği açıkça anlatılmalıdır.

## Kısa Tekrar Notları

- Ölçek tahmini, iki görüntü arasındaki ölçek oranını kestirip öznitelik eşlemesini iyileştirir. ScaleNet bunu olasılık dağılımı olarak verir ve başka eşleme yöntemlerine eklenir.
- SIFT: ölçek uzayında Gauss farkı uç noktaları, yönelim ve gradyan histogramı tanımlayıcısı. Küçük bakış açısı değişikliklerinde başarılı, büyük 3B bakış açısı değişikliklerinde yetersizdir.
- Evrişimi öznitelik haritasına doğrudan uygulamak, kayan pencerenin her konumu için ağı ayrı çalıştırma maliyetini kaldırır.
- Eigenlanes: şerit matrisinin SVD'si ile elde edilen birkaç temel şerit (eigenlane), şeritleri düşük boyutta temsil eder.
- Hareket tahmininde şerit graf temsili ve dikkat mekanizması, araç-şerit ve araç-araç etkileşimini yakalar; birden çok yörünge üretilir, NMS ile elenir.
- FlexiViT: eğitimde rastgele yama boyutu, tek modelle farklı hız-doğruluk noktaları.
- Vox2Cortex: CNN + GNN, şablon ağ deformasyonu, eğrilik ağırlıklı Chamfer kaybı; saniyeler düzeyinde kortikal yüzey.
- LOLNeRF: tek görünümlü görüntü koleksiyonundan, görüntü başına gizli kodla NeRF.
- ProtoSeg: kümeleme ile parametrik olmayan prototipler; mevcut bölütleme modellerine eklenti gibi küçük ama tutarlı mIoU artışı.
- Çapraz modalite genelleme: Bezier gri ton artırma + ikili BN + stil tabanlı yol seçimi.
- Dynamic Sparse R-CNN: dinamik etiket atama ve dinamik öneri üretimi ile Sparse R-CNN'den yüksek AP, daha uzun eğitim.

## Detaylı Açıklamalar

- Uzamsal piramit eşleme ve SIFT. Tek bir öznitelik histogramı uzamsal düzeni kaybettiği için farklı görüntülerin histogramı aynı çıkabilir. Görüntü dörde, sonra daha küçük parçalara bölünüp her parçada histogram alınırsa hangi özniteliğin nerede yoğunlaştığı da karşılaştırmaya girer. SIFT'te görüntü giderek bulanıklaştırılır (yakınlaşıp uzaklaşmaya benzer), komşu ölçeklerin Gauss farkları alınır ve uç değerler bulunur. Bulunan noktanın hangi ölçekte en güçlü olduğu, iki görüntü arasındaki ölçek oranını verir; örneğin oran 1/3 çıkarsa bir görüntüye 3 kat yakınlaşınca diğeri elde edilir. Tanımlayıcılar L2 uzaklığı, normalize korelasyon ya da histogram kesişimi ile karşılaştırılabilir.
- Görüntü piramidi ve kayan pencere. Sabit giriş boyutlu bir CNN ile farklı boyuttaki nesneleri bulmak için görüntü farklı ölçeklere getirilir ve her ölçekte pencere gezdirilir; nesneye yakınlaşınca büyük nesneler, uzakta küçük nesneler bulunur. Bu çok pahalıdır. Tam bağlı katman yerine evrişim öznitelik haritasına uygulanırsa çıktı haritasının her hücresi bir pencere konumunun sonucuna karşılık gelir; böylece tek geçişte bütün konumlar hesaplanır ve pencerelerin örtüşen bölgeleri tekrar tekrar hesaplanmaz.
- ScaleNet mimarisi. Görüntü piramidini gezmek yerine genişletme oranı farklı (sunumda 2, 3 ve 4) evrişimler kullanılır; bu, görüntünün farklı ölçeklerinden örnek almaya benzer. Öz korelasyon her görüntünün kendi içinde, çapraz korelasyon iki görüntü arasında uygulanır ve sonunda ölçek oranları için olasılık dağılımı üretilir. Eğitim için sentetik çiftler (bozma ve perspektif değişimi) ve MegaDepth'ten en az %10 örtüşen gerçek çiftler kullanılır. 3B yeniden oluşturmada eşleşme sayısı artar, ama daha uzun izler yüzünden hata da biraz artar. Zor ölçek farklarında kazanç daha büyüktür.
- Eigenlanes ve SIIC-Net. Şerit matrisinin SVD'sinde $\mathbf{U}$ $N$ boyutlu sol tekil vektörleri, $\mathbf{V}$ $L$ boyutlu sağ tekil vektörleri, $\boldsymbol{\Sigma}$ ise $N\times L$ köşegen tekil değer matrisini içerir (ekrandan, 00:30:00). Tekil değerler küçüldükçe ilgili bileşenler önemini yitirir; ilk $M$ bileşen alınarak veri sıkıştırılır. Sunumda $M=4$ için ilk eigenlane düz bir çizgi, sonrakiler giderek kıvrımlı, dördüncüsü S biçimindedir. SI modülü her şerit adayı için şerit olma olasılığı, bitiş noktası ve ofset verir; en güvenilir $T$ aday (varsayılan 10) seçilir. IC modülü şeritlerin ufuk noktasında birleşmesi gibi yapısal kısıtları kullanarak şerit çiftleri arasında korelasyon matrisi üretir ve MWCS ile en iyi küme seçilir.
- Şerit tabanlı yol planı tahmini. Yol ve araç geçmişleri vektörlerle temsil edilir: başlangıç ve bitiş konumu, yön açısı, vektör uzunluğu, yol tipi ya da araç tipi ve zaman bilgisi. Şekil kodlayıcı çok katmanlı algılayıcı, maksimum havuzlama ve birleştirme ile segment özniteliklerini çıkarır. Etkileşim kodlayıcı öz ve çapraz dikkatle hem harita hem ajan gömmelerini üretir. Sınıflandırma başlığı hangi şeridin izleneceğini, regresyon başlığı yörüngeleri verir; birden çok aday NMS ile elenip 6 yörünge seçilir. Değerlendirmede 6 tahminin gerçek yörüngeye ortalama uzaklığı kullanılır.
- FlexiViT. Orijinal ViT 32, 16 ve 14 yama boyutlarıyla çalışmıştır, sonraki modeller çoğunlukla 16 kullanır. Sabit yama boyutlu bir model başka boyutta kullanılırsa doğruluk düşer. FlexiViT 240×240 girişte her yığında 48 ile 8 arasında rastgele yama boyutu seçerek eğitilir. Sonuç grafiğinde yatay eksen TPUv3'te görüntü başına çıkarım süresi (ms/img), dikey eksen ImageNet-1k doğruluğudur (ekrandan, 01:20:00). Alt grafiklerde FlexiViT-B ile ViT-B/30 ve ViT-B/16'nın sınıflandırma, panoptik bölütleme, nesne tespiti, görüntü-metin erişimi ve anlamsal bölütleme gibi aşağı akış görevlerindeki başarımları karşılaştırılır; "/30" ve "/16" yama boyutunu gösterir.
- Vox2Cortex. Klasik yöntemler beyaz madde ve pial yüzeyleri ayrı ayrı çıkarır; Vox2Cortex dört yüzeyi (sol/sağ pial, sol/sağ beyaz madde) birlikte çıkarır. CNN'in katmanlarından alınan öznitelikler (f1-f9) GNN aşamalarına aktarılır ve şablon ağ adım adım deforme edilir (ekrandan, 01:30:00). Kayıp; voksel bölütleme kaybı, Chamfer ve eğrilik ağırlıklı Chamfer kayıpları gibi bileşenlerden oluşur. Standart Chamfer yalnız noktalar arası uzaklığa bakar; ağırlıklı sürüm komşu noktaların eğriliğini de hesaba katar. ADNI ve OASIS veri kümeleri ile 120 MR görüntülük test-tekrar test verisi kullanılmıştır.
- LOLNeRF. NeRF, ışın boyunca örneklenen noktalardaki yoğunluk ve renkten hacimsel işleme ile piksel rengi hesaplar. LOLNeRF, bir sınıfın tek görünümlü görüntüleriyle bir üretici model eğitir; yaklaşık kamera konumları verildiği sürece çok görünümlü denetime gerek kalmaz. Ön plan ve arka plan ayrı modellenir, sert yüzey kaybı yoğunluğun boş alandan katıya keskin geçmesini teşvik eder. FFHQ, CelebA-HQ, AFHQ ve SRN Cars gibi veri kümelerinde π-GAN gibi yöntemlerle karşılaştırılır.
- ProtoSeg. Prototip öğrenme, örneği en yakın prototipe atar (sunumda k-NN örneği); metrik öğrenme ise sunumda kümelemeyle (k-means) ilişkilendirildi. Yöntem ağın çıkardığı yoğun öznitelikleri, kümeleme ile bulunan prototiplere göre sınıflandırır; kümeleme etiket gerektirmediği için prototipler öğrenilen parametre değildir. Deneyler 8 adet 32 GB'lık V100 GPU ile yapılmıştır. Başarım artışı küçük ama bütün veri kümesi ve omurga birleşimlerinde tutarlıdır.
- İkili normalleştirme. MR ve BT gibi modaliteler arasındaki fark çoğunlukla gri ton dağılımı farkıdır; örneğin T2'de tümör çevresinden parlak, T1'de daha koyudur. Bezier eğrisiyle yapılan monoton gri ton dönüşümleri kaynağa benzer, ters eğriler kaynağa benzemeyen görüntüler üretir. İki görüntü grubu için ayrı BN katmanları kullanılır; BN istatistikleri stil bilgisi olarak saklanır ve testte hedef görüntünün stiline en yakın yol seçilir. BraTS'ta T2 kaynaklı deneyde önerilen yöntemin T1 ve T1CE Dice değerleri 49,36 ve 38,09 iken karşılaştırılan yöntemlerde %15'in altındadır (ekrandan, 02:35:00).
- Dynamic Sparse R-CNN. Sparse R-CNN öneri bölgelerini gerçek nesnelerle eşleştirmek için maliyet matrisi üzerinde Macar algoritmasını kullanır. Sunumda dinamik etiket atamanın eşleştirmeyi yinelemeli olarak güncellediği anlatıldı. Dinamik öneri üretimi, FPN düzeylerinden (P2-P5) merdiven yapısıyla elde edilen özniteliklerden uzman ağırlıkları üretir ve dört öneri uzmanının ağırlıklı toplamıyla görüntüye özgü öneriler oluşturur (ekrandan, 02:50:00). COCO 2017'de (118 bin eğitim, 5 bin doğrulama, 80 sınıf) Sparse R-CNN'den yüksek AP elde edilir, ama parametre sayısı ve eğitim süresi artar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
