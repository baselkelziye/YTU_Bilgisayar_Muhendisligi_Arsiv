# Ders 12 Çalışma Özeti

## Genel Konular

- Dersin biçimi: öğrenci makale sunumları
  - Bu ders tamamen öğrenci makale sunumlarına ayrıldı. Dokuz öğrenci, çoğu güncel bilgisayarla görme konferanslarında (CVPR gibi) yayımlanmış birer makaleyi yaklaşık 10-15 dakikalık sunumlarla anlattı. Her sunumun ardından hoca ve öğrenciler soru sordu.
  - Konular: görü dönüştürücülerinin (Vision Transformer, ViT) ölçeklenmesi, MetaFormer/PoolFormer, anlamsal görünüm aktarımı (Splice), çok büyük görüntülerde küçük nesne sınıflandırması (Zoom-In Network), sıfır atışlı görüntüden metin üretimi (ZeroCap), açıklama (atıf) yöntemlerinin değerlendirilmesi, öğrenilebilir saldırı stratejili çekişmeli eğitim (LAS-AT), öğretmen bilgisiyle veri artırma (TeachAugment) ve maskelenmiş otokodlayıcılar (MAE).
- Görü dönüştürücülerinin ölçeklenmesi (Scaling Vision Transformers)
  - Model boyutu, eğitim görüntüsü sayısı ve eğitim süresi (hesaplama) değiştirilerek ViT başarımının nasıl değiştiği incelenir. JFT-300M ve JFT-3B veri kümeleri kullanılır.
  - Ekrandaki ölçekleme eğrileri (ekrandan, 00:15:00): ImageNet ince ayar hatası için $E = 0.09 + 0.26\,(C + 0.01)^{-0.35}$, ImageNet 10 atışlık (sınıf başına 10 örnek) hata için $E = 0.12 + 0.63\,(C + 0.52)^{-0.32}$; $C$ hesaplama (TPUv3 çekirdek-gün). Hata oranı hesaplama arttıkça azalır ama sıfıra inmez (doygunluk).
  - En büyük model ViT-G/14 ile ImageNet'te sınıf başına 10 örnekle %84,86 doğruluk elde edildiği aktarıldı. Yeterli veri varsa büyük modeller daha verimlidir.
  - İyileştirmeler (ekrandan, 00:20:00): ağırlık azaltma (weight decay; gövde ve MLP başı ayrı ele alınır), bellek tasarrufu (sınıf belirteci yerine küresel ortalama havuzlama ya da çok başlı dikkat havuzlama), bellek optimizasyonu (Adam'ın sakladığı momentum ve kare gradyan yükünü azaltma, Adafactor türü optimize edici).
- MetaFormer ve PoolFormer
  - Soru: ViT'in başarısının sırrı dikkat (attention) bloğu mu, yoksa genel mimari mi? Dikkat bloğu yerine MLP ya da Fourier dönüşümü konan modeller de rekabetçi sonuç vermiştir.
  - MetaFormer genel yapısı (ekrandan, 00:35:00): Girdi gömme → Norm → Belirteç karıştırıcı (token mixer) → artık bağlantı → Norm → Kanal MLP'si → artık bağlantı. Transformer'da karıştırıcı dikkat, MLP benzeri modelde uzamsal MLP, PoolFormer'da havuzlamadır.
  - PoolFormer'da havuzlamanın öğrenilebilir parametresi yoktur; her belirteç komşu belirteçlerin ortalamasını alır. Dört aşamalı yapı; küçük modellerde gömme boyutları 64, 128, 320, 512, orta boy modellerde 96, 192, 384, 768'dir.
  - ImageNet sınıflandırma, COCO nesne tespiti (omurga olarak, AP ölçütü) ve ADE20K semantik bölütlemede rekabetçi sonuç verir. Sonuç: başarı belirteç karıştırıcıdan değil, genel MetaFormer mimarisinden gelir.
- Anlamsal görünüm aktarımı (Splice)
  - Amaç: bir görselin görünümünü (renk, doku) diğer görselin yapısına (şekil, uzamsal düzen) aktarmak. Eğitim tek bir görsel çifti üzerinde, veri artırmayla yapılır.
  - Önceden eğitilmiş DINO-ViT kullanılır: görünüm CLS belirteciyle, yapı anahtarlar (keys) arasındaki öz-benzerlik (self-similarity) ile temsil edilir.
  - Kayıp (ekrandan, 00:50:00): $L_{splice} = L_{app} + \alpha L_{structure} + \beta L_{id}$. $L_{app}$ görünüm hatasını (CLS belirteçleri arası ortalama kare hata), $L_{structure}$ yapı hatasını (öz-benzerlik matrisleri arası ortalama kare hata) ölçer, $L_{id}$ düzenlileştirme görevi görür.
  - Ablasyon: görünüm kaybı çıkarılınca yapı görseli neredeyse aynı kalır; yapı kaybı çıkarılınca yapı bozulur; özdeşlik kaybı çıkarılınca sonuç daha az gerçekçi olur.
  - Değerlendirme: nicel metrik olmadığından Amazon Mechanical Turk ile insan tercihi ve Mask R-CNN bölütleme haritaları üzerinden IoU kullanılmıştır. Sınır: görseller anlamsal olarak ilgili ve gerçekçi olmalıdır.
- Çok büyük görüntülerde küçük nesne sınıflandırması (Zoom-In Network)
  - Sorun: uydu, patoloji ve trafik işareti görüntülerinde nesne görüntünün çok küçük bir kısmıdır; tüm görüntüyü CNN'e vermek hem bellek hem başarım sorunu yaratır, ölçeklemek çözünürlük kaybettirir.
  - Mevcut yaklaşımlar: görüntüyü parçalara bölme, gradyan kontrol noktası (gradient checkpointing), dikkat örneklemesi (yumuşak/sert dikkat), yamalama, ölçekleme.
  - Dikkat örneklemesi (ekrandan, 01:15:00): ölçeklenmiş görüntüde her $(i,j)$ için CNN ile skor bulunur ve $a_{ij} / \sum_{i,j} a_{ij}$ ile normalleştirilir; dağılıma göre seçilen $N$ yama orijinal görüntüden kesilir, CNN ile öznitelik çıkarılır. $\alpha = a_\Theta(V(x, s_1))$, $\Psi_\Theta(x) = g_\Theta\left(\sum_c \alpha_c f_\Theta(T_{s_1}(x, c))\right)$.
  - Önerilen yöntem dikkat örneklemesini iki aşamalı hiyerarşik yapar: önce kaba ölçekte en önemli bölge bulunur, sonra o bölgede yeniden örnekleme yapılır. Doğruluk ve bellekte üstün, sürede biraz dezavantajlıdır.
- Sıfır atışlı görüntüden metin üretimi (ZeroCap)
  - Eşleme yerine yeni açıklama (caption) üretir, ek eğitim gerektirmeden birçok alanda sıfır atışlı (zero-shot) çalışır.
  - GPT-2 dil modeli cümle üretir; CLIP, görüntüyle ilgili belirteçlere doğru yönlendirme (guidance) yapar (CLIP kaybı). Ek bir kayıp terimi, üretilen belirteç dağılımının özgün dil modeline yakın kalmasını sağlar (ekrandan, 01:30:00).
  - Görsel-anlamsal aritmetik: görüntü ve metin gömmeleri toplanıp çıkarılabilir (ekrandan, 01:35:00): kahvaltı görüntüsü + ("gece görüntüsü" − "gündüz görüntüsü") → gece akşam yemeği sahnesi; Fransa bayrağı + ("Tokyo görüntüsü" − Japonya bayrağı) → Paris. Çıkarma simetrik değildir.
  - Supervised metriklerde geride, çeşitlilik (diversity) ve sözcük dağarcığı metriklerinde öndedir. Sınırlar: CLIP ve önceden eğitilmiş modellerin sınırlarını devralır, eğitim verisi batı merkezlidir.
- Açıklama (atıf) yöntemlerinin değerlendirilmesi
  - Açıklama yöntemleri: geri yayılım tabanlı (çıktının girdiye göre türevi), aktivasyon tabanlı (Grad-CAM gibi) ve pertürbasyon tabanlı (RISE gibi).
  - Grid Pointing Game: farklı sınıflardan görüntüler $n \times n$ ızgarada birleştirilir; lokalizasyon skoru, hedef hücredeki pozitif atıfların tüm pozitif atıflara oranıdır. İdealde 1, düzgün dağılımda $1/n^2$ olur (ekrandan, 01:50:00).
  - Önerilen metrikler: DiFull (ızgara hücreleri modelden ayrı ayrı geçirilir, birbirini etkilemez), AggAtt (veri kümesindeki atıf haritaları lokalizasyon skoruna göre sıralanıp yüzdelik dilimlerde ortalanır), ML-Att (yöntemler aynı katmanda karşılaştırılır).
  - Silme ve ekleme (deletion/insertion) metrikleri (ekrandan, 01:55:00): silmede AUC düşük, eklemede yüksek olmalıdır. Aynı sınıftan iki nesne varsa silme skoru yanıltıcı biçimde kötüleşir (tek tavşanda silme AUC 0,004, iki kelebekte 0,072).
- Öğrenilebilir saldırı stratejili çekişmeli eğitim (LAS-AT)
  - Makine öğrenmesi modelleri çekişmeli (adversarial) saldırılara karşı savunmasızdır. Saldırılar hedefli/hedefsiz, beyaz kutu/kara kutu olabilir.
  - Klasik çekişmeli eğitimde saldırı stratejisi elle seçilir. LAS-AT'de bir strateji ağı, hedef modele göre saldırı stratejisini her iterasyonda öğrenir; hedef model temiz ve çekişmeli örneklerle eğitilir (ekrandan, 02:15:00).
  - Tiny ImageNet (PreActResNet18) sonuçlarında LAS-AWP en iyidir: temiz 45,26, PGD-50 23,42, C&W 19,88, AA 18,42 (ekrandan, 02:20:00).
- Öğretmen bilgisiyle veri artırma (TeachAugment)
  - Amaç: etiketi koruyan (öğretmen modelin tanıyabildiği) ama hedef model için zorlayıcı artırılmış örnekler üretmek.
  - Üç model: hedef model, öğretmen model, artırma modeli (renk ve geometrik dönüşüm). Artırma modeli, öğretmenin kaybını küçük, hedef modelin kaybını büyük tutacak biçimde güncellenir; iki adım dönüşümlü tekrarlanır.
  - Yardımcı teknikler: deneyim tekrarı (experience replay), etiket yumuşatma, GAN kökenli doymayan kayıp, renk düzenlemesi.
  - Öğretmen seçenekleri: önceden eğitilmiş aynı mimari, daha büyük mimari, hedef modelin üstel hareketli ortalaması (EMA). EMA en iyi sonuç verir (CIFAR-100 hata %20,3) (ekrandan, 02:30:00).
  - Sınırlar: yalnız renk ve geometrik artırma; cutout, mix-up gibi yöntemlerle karşılaştırılmamış; yalın eğitimden yaklaşık üç kat uzun sürer.
- Maskelenmiş otokodlayıcılar (MAE)
  - Görüntünün rastgele yamalarının %75'i maskelenir, kalan %25 ile eksik pikseller yeniden oluşturulur. Asimetrik kodlayıcı-kod çözücü: ViT kodlayıcı yalnız görünür yamalarda çalışır, hafif kod çözücü maske belirteçleriyle tam görüntüyü kurar (ekrandan, 02:45:00).
  - Kayıp: piksel uzayında ortalama kare hata. Yama başına normalleştirilmiş piksel hedefi doğruluğu artırır; renk titremesi sonuçları bozar (ekrandan, 02:50:00).
  - Maskeleme oranı grafiği (ekrandan, 02:55:00): ince ayarda en iyi yaklaşık %85,0 (%60-75 civarı), doğrusal yoklamada (linear probing) en iyi %73,5 (%75'te).
  - ImageNet-1K üzerinde ViT-Huge ile %87,8 doğruluk elde edildiği aktarıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Görü dönüştürücüleri son zamanlarda oldukça başarılı; eğitim örneği sayısının yüksek olması avantaj sağlıyor. Az veriyle başarı sorusu açık bir konudur.
- Görünüm aktarımının uygulama alanları: eğlence, filtre uygulamaları, sinema (örneğin bir insana kaplan görünümü giydirmek).
- Patoloji gibi çok büyük görüntülerde uzmanın seçtiği ilgi bölgesi (ROI) bile çok büyüktür; ilgili alanın model tarafından bulunabilmesi değerlidir.
- CVPR konferansları çok güncel çalışmaları sunar; takip edilmesi faydalıdır.
- Veri artırmayı yalnız renk ve geometrik dönüşümlerle sınırlamak bir eksikliktir; mix-up oldukça iyi bir artırma yöntemidir. Görmede artırma teknikleri performansı çok etkiler.
- MAE'de doğrusal yoklamada en iyi sonucun %75 civarı maskelemede çıkması ilk bakışta şaşırtıcıdır; MAE veri artırmada da kullanılabilir.

## Kısa Tekrar Notları

- ViT ölçeklemesi: hata, hesaplama arttıkça doygunluğa giden bir güç yasasıyla azalır; büyük model + çok veri daha verimli.
- MetaFormer: Norm + belirteç karıştırıcı + Norm + kanal MLP, artık bağlantılarla. PoolFormer'da karıştırıcı parametresiz havuzlama.
- Splice: DINO-ViT CLS belirteci = görünüm, öz-benzerlik = yapı; $L_{splice} = L_{app} + \alpha L_{structure} + \beta L_{id}$.
- Zoom-In Network: iki aşamalı hiyerarşik dikkat örneklemesi; büyük görüntüde küçük nesne için bellek ve doğruluk kazancı.
- ZeroCap: GPT-2 + CLIP yönlendirmesi, sıfır atışlı açıklama, görsel-anlamsal aritmetik.
- Atıf değerlendirme: lokalizasyon skoru, DiFull, AggAtt, ML-Att; silme AUC düşük, ekleme AUC yüksek olmalı.
- LAS-AT: strateji ağı saldırı stratejisini öğrenir; hedef model temiz + çekişmeli örneklerle eğitilir.
- TeachAugment: öğretmen tanısın, hedef zorlansın; en iyi öğretmen EMA.
- MAE: %75 rastgele maskeleme, asimetrik kodlayıcı-kod çözücü, piksel MSE kaybı.

## Detaylı Açıklamalar

- Görü dönüştürücülerinin ölçeklenmesi
  - Sunumda ViT'in model boyutu, veri boyutu ve hesaplama ile ölçeklenmesi anlatıldı. Ekrandaki grafikler ImageNet ince ayar ve 10 atışlık hata oranlarının hesaplamaya göre azaldığını, en büyük modellerin (G/14) en düşük hatayı verdiğini gösterir. Eğrilere oturtulan formüllerdeki sabit terim (0,09 ve 0,12) hata için bir taban oluşturur; bu yüzden hata hiçbir zaman sıfıra inmez.
  - Küçük ve büyük modeller aynı hata oranına ulaşmak için çok farklı sayıda görüntü gerektirir; yeterli görüntü varsa büyük modeller tercih edilmelidir.
  - Bellek tarafında sınıf belirteci yerine küresel ortalama havuzlama ya da çok başlı dikkat havuzlama kullanılması, Adam optimize edicisinin sakladığı ek durumların azaltılması ve Adafactor türü bir optimize edicinin kullanılması anlatıldı. Öğrenme oranı çizelgesi ile model boyutu ve eğitim süresi arasındaki ilişki de incelenmiştir. <!-- BELİRSİZ: momentum için yapılan değişikliğin ayrıntısı ve kullanılan öğrenme oranı çizelgesinin adı altyazıda bozuk. -->
  - Sunucu çalışmayı ViT kullanan üç tıbbi görüntü çalışmasıyla (meme ultrason, mamografi, histopatoloji) karşılaştırdı (ekrandan, 00:25:00).
  - Ders sonrası not: sunumda "Pareto sınırı" 80-20 kuralı olarak açıklandı. Makaledeki Pareto sınırı büyük olasılıkla belirli bir hesaplama bütçesinde ulaşılabilen en düşük hatayı veren modellerin oluşturduğu sınırdır; 80-20 kuralı (Pareto ilkesi) farklı bir kavramdır. Ayrıca GFLOPs işlemcinin hızını değil, modelin hesaplama maliyetini (milyar kayan nokta işlemi) gösterir.
- MetaFormer ve PoolFormer
  - Makale, dikkat yerine MLP ya da Fourier dönüşümü kullanan modellerin de iyi sonuç vermesinden yola çıkarak başarının asıl kaynağını sorgular. PoolFormer'da belirteç karıştırıcı yalnız bir havuzlama işlemidir; buna rağmen CNN'lerle ve diğer MetaFormer türü modellerle rekabet edebilir. Bu, genel mimarinin (karıştırıcı blokları, normalleştirme, kanal MLP'si ve artık bağlantılar) belirleyici olduğunu gösterir.
  - Nesne tespitinde ResNet ve PoolFormer omurga olarak karşılaştırılır; AP, tespit kutularının ortalama kesinliğidir. Semantik bölütlemede (ADE20K) görüntü örneğin gökyüzü, cadde ve insan bölgelerine ayrılır.
- Splice
  - CLS belirtecinin neyi temsil ettiğini görmek için öznitelik tersine çevirme (feature inversion) yapılır: sığ katmanlarda renk ve doku, derin katmanlarda şekil bilgisi de belirir. Öz-benzerlik matrisine PCA uygulandığında bölütlemeye benzeyen bir yapı ortaya çıkar; model bu yapıyı korumaya çalışır.
  - Benzer yöntemlerle (Swapping Autoencoder, STROTSS, WCT2) karşılaştırmada Splice görünümü daha doğru aktarır; diğerlerinde görünümün aktarılamaması, taşma ya da bölgenin yanlış boyanması görülür.
- Zoom-In Network
  - Tipik CNN girdileri küçüktür (örneğin 512x512), patoloji görüntüleri ise on binlerce piksel boyutundadır. Dikkat örneklemesinde seçilen yama sayısı $N$ bir hiper parametredir: arttıkça başarı artar ama bellek kullanımı da artar.
  - Dikkat mekanizması anlatımı: girdiler öğrenilebilir matrislerle çarpılarak sorgu, anahtar ve değer elde edilir; sorgu ile anahtarların çarpımından skorlar bulunur, normalleştirilir ve değerlerle ağırlıklı toplam alınır.
  - Ders sonrası not: altyazıda tipik CNN girdi boyutu "216x216" geçiyor; yaygın değer büyük olasılıkla 224x224'tür.
- ZeroCap
  - Önceki görüntü açıklama yöntemleri (RNN, LSTM, CLIP tabanlı ClipCap, CLIP-VL, VinVL) eşleme ya da denetimli eğitimle çalışır. ZeroCap'te GPT-2 her adımda önceki kelimelere ve CLIP yönlendirmesine bakarak sonraki kelimeyi üretir (otoregresif üretim): anlamlılığı dil modeli, görüntüyle ilgiyi CLIP sağlar.
  - Yetenekler: daha ayrıntılı açıklama, OCR (görseldeki yazıyı okuma), dünya bilgisi (şehir, popüler kültür), toplama/çıkarma aritmetiği ve ağırlıklı çok terimli işlemler.
  - <!-- BELİRSİZ: sözcük dağarcığı karşılaştırmasındaki sayılar altyazıda çelişkili ("8600" ve "120000"); ZeroCap'in dağarcığının diğerlerinden çok büyük olduğu söylendi. -->
- Atıf yöntemlerinin değerlendirilmesi
  - İnsan değerlendirmesi zahmetli ve masraflıdır; tek görüntü için doğruluk ölçen sayısal metrik bulmak zordur, çünkü model nesne yerine arka plana bakmayı öğrenmiş olabilir.
  - ML-Att örneğinde normalde yalnız girdi katmanını açıklayan Input Gradient yöntemi son katmanı açıklayacak biçimde değiştirilince Grad-CAM'den çok farklı olmadığı görülür.
  - Ders sonrası not: AggAtt anlatımında hem %0-2 hem %98-100 dilimi için "en yüksek lokalizasyon skoru" dendi; sıralama büyükten küçüğe olduğundan %98-100 dilimi büyük olasılıkla en düşük skorları içerir.
- LAS-AT
  - Slayta göre klasik çekişmeli eğitimde elle seçilmiş saldırı stratejisi ile çekişmeli örnek üretilir; LAS-AT'de strateji ağı otomatik saldırı stratejisi üretir, hedef model sınıflandırma kaybını ve çekişmeli örneklere uzaklığı en aza indirir. CIFAR-10 (10 sınıf), CIFAR-100 (100 sınıf) ve Tiny ImageNet (200 sınıf) üzerinde en iyi yöntemlerden daha iyi dayanıklılık elde edilmiştir. <!-- BELİRSİZ: sunumun İngilizce kısımları altyazıda büyük ölçüde bozuk; yöntem ayrıntıları slayttan alındı. -->
- TeachAugment
  - Artırma modeli, öğretmenin tanıyabileceği ama hedef modelin zorlanacağı örnekler üretir; aşırı dönüşümle etiketi bozan örneklerden kaçınılır. Hedef modelin zaten kolayca tanıdığı örnekleri tekrar vermenin faydası azdır.
  - CIFAR-10, CIFAR-100 ve ImageNet üzerinde genelde diğer yöntemlerden iyi sonuç verir.
- MAE
  - Dil ile görme farkı: dil anlamsal olarak yoğun, görüntü uzamsal olarak fazlalıklı bir sinyaldir; bu yüzden görmede çok yüksek oranda maskeleme işe yarar. Literatürde genelde %20-50 maskeleme yapılırken MAE %75 kullanır.
  - Adımlar: her yama için belirteç oluşturulur, liste karıştırılır, son kısmı atılır; kodlayıcı görünür belirteçleri işler; maske belirteçleri eklenip liste eski sırasına getirilir; kod çözücü tam listeyi işler ve son katmanı yama piksel sayısı kadar çıkışlı doğrusal izdüşümdür.
  - Rastgele maskeleme, blok ve ızgara maskelemeden daha iyi sonuç verir. Rastgele maskeler her iterasyonda farklı olduğundan veri artırma rolünü de üstlenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
