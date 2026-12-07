# Ders 6 Çalışma Özeti

## Genel Konular

- Oturumun biçimi
  - Bu ders öğrencilerin makale sunumlarıyla yürütüldü. Hoca sunumların arasında makaleyi ekranda açtı, şekilleri ve tanımları sordu, eksik kalan matematiksel kısımları sorgularla tamamlamaya çalıştı.
  - Sunulan konular: Highway Networks, RNN/LSTM görselleştirme, Class Activation Mapping (CAM) ve Global Average Pooling, DeepLIFT, Ablation-CAM, TensorBoard ile eğitim izleme, DP-SGD'de gradyan kırpma ve Score-CAM.
- Highway Networks (2015)
  - Sorun: ağ derinleştikçe optimizasyon zorlaşır, gradyan sönümlenir (vanishing gradient).
  - Çözüm: LSTM'deki öğrenilebilir geçit fikri ileri beslemeli katmana taşınır. Katman çıktısı $y = H(x, W_H)\cdot T(x, W_T) + x \cdot C(x, W_C)$; $T$ dönüşüm (transform) geçidi, $C$ taşıma (carry) geçididir. Makalede $C = 1 - T$ alınır: $y = H(x, W_H)\cdot T(x, W_T) + x\cdot(1 - T(x, W_T))$ (ekrandan, 00:25:00).
  - Dönüşüm geçidi $T(x) = \sigma(W_T^{T}x + b_T)$ biçimindedir; $b_T$ negatif bir değerle (ör. $-1$, $-3$) başlatılarak ağ başlangıçta taşıma davranışına yöneltilir (ekrandan, 00:25:00).
  - Boyutlar uyuşmazsa sıfır dolgu (zero padding), alt örnekleme ya da boyut değiştiren sıradan bir katman kullanılır.
  - Deney: MNIST'te 10, 20, 50 ve 100 katmanlı sıradan (plain, FitNet tarzı) ve highway ağları karşılaştırılmış; highway ağlarında katman başına 50, sıradan ağlarda 71 birim kullanılmış. 20 ve daha fazla katmanda highway ağları daha düşük hataya iner ve 100 katmana kadar derinlikten etkilenmez (ekrandan, 00:15:00).
  - Görselleştirme: 50 gizli katmanlı en iyi highway ağında (ilk katman boyutu 50'ye çeviren sıradan katman, kalan 49 highway katmanı) y ekseni katman (derinlik), x ekseni blok yani gizli birimdir. Sütunlar sırasıyla dönüşüm geçidi bias'ları, 10.000 eğitim örneği üzerinden ortalama geçit çıktısı, tek bir örnek için geçit çıktısı ve blok çıktısıdır (ekrandan, 00:20:00). Bilginin birçok katmanda değişmeden aktığı "bilgi otoyolları" görülür.
- RNN ve LSTM'lerin görselleştirilmesi (2016)
  - LSTM'de unutma, girdi ve çıkış kapıları sigmoid/tanh ile kontrol edilir; hücre durumu (cell state) üzerinden toplama ile doğrusal taşıma gradyanın kaybolmasını önler.
  - Veri setleri: Savaş ve Barış romanı (WP) ve Linux çekirdek kodu (LK); karakter dağarcığı WP için 87, LK için 101 (ekrandan, 00:30:00).
  - Karşılaştırma: 1-3 katman, 64-512 gizli durum boyutu; ölçüt test çapraz entropi kaybı. En iyi sonuçlar 2-3 katmanlı LSTM ve GRU ile alınmış; WP'de 3 katmanlı, 512 boyutlu LSTM 1.082 kayıpla ve 3 katmanlı 512 boyutlu GRU 1.077 ile en iyi değerleri vermiş (ekrandan, 00:30:00).
  - Yorumlanabilir hücreler: satır uzunluğunu sayan, tırnak içini izleyen, `if` bloğunu izleyen hücreler bulunmuş. Tırnak hücresi 100 karakteri aşan bağımlılıkları da tutabilir.
  - Kapı doygunluğu: aktivasyon 0.1'den küçükse sola doygun (left saturated), 0.9'dan büyükse sağa doygun (right saturated) sayılır. Unutma kapısında sağa doygun hücrelerin çokluğu, bu hücrelerin uzun süre bilgiyi tutan entegratörler gibi çalıştığını gösterir (ekrandan, 00:35:00).
  - N-gram ile kıyas: 20-gram modeli bağlamı 20 karakterle sınırlı olduğu için uzak süslü parantezi yakalayamaz; LSTM uzak mesafede başarısını korur. Hata analizinde toplam 330.000 test karakterinde 184.000 hata (yaklaşık %56) yapılmış (ekrandan, 00:40:00).
- CAM: Learning Deep Features for Discriminative Localization (2016)
  - Zayıf denetimli nesne yerelleştirme: model yalnız sınıf etiketiyle eğitilir, eğitimde sınırlayıcı kutu (bounding box) kullanılmaz, ama nesnenin yerini bulabilir (ekrandan, 00:50:00).
  - Ağ: konvolüsyon katmanları, ardından Global Average Pooling (GAP), sonra softmax'a bağlı tek tam bağlantılı katman. Sınıf aktivasyon haritası tek ileri geçişle elde edilir.
  - Örnekler: diş fırçalayan kişide fırça, ağaç kesende testere, ayrıca GoogLeNet-GAP, VGG-GAP, AlexNet-GAP haritaları ile geri yayılım tabanlı belirginlik haritalarının karşılaştırması (ekrandan, 01:00:00).
- Global Average Pooling (Network in Network makalesi)
  - Geleneksel CNN'de son konvolüsyon katmanının öznitelik haritaları vektörleştirilip tam bağlantılı katmanlara verilir; bu katmanlar aşırı öğrenmeye yatkındır, dropout bunu azaltır.
  - GAP önerisi: son katmanda her sınıf için bir öznitelik haritası üretilir, her haritanın ortalaması alınır, elde edilen vektör doğrudan softmax'a verilir. Optimize edilecek parametresi yoktur, uzamsal bilgiyi toplayıp yok ettiği için girdinin kaymasına karşı daha dayanıklıdır, yapısal bir düzenleyici (regularizer) gibi çalışır (ekrandan, 01:05:00 ve 01:10:00).
- DeepLIFT (2017)
  - Kara kutu modelleri açıklamak için: pertürbasyon tabanlı yöntemler pahalıdır, gradyan tabanlı yöntemlerde gradyan sıfır olunca bilgi kaybolur, Grad-CAM CNN'e özgüdür ve doygunluktan etkilenir.
  - Doygunluk: sigmoid gibi fonksiyonlarda girdi çok büyük/küçükken türev sıfıra yaklaşır, önemli bir girdinin etkisi görünmez olur.
  - DeepLIFT gradyan yerine aktivasyon farklarını kullanır: her nöronun mevcut aktivasyonu ile bir referans girdideki aktivasyonu arasındaki fark, tek bir geri yayılımla girdilere dağıtılır; pozitif ve negatif katkılar ayrı tutulur (ekrandan, 01:30:00).
  - Referans seçimi kritiktir: MNIST'te tamamen siyah görüntü; CIFAR-10 gemi örneğinde bulanık arka plan referansı daha anlamlı, siyah referans daha gürültülü skorlar verir.
  - MNIST'te 8'i 3'e ya da 6'ya çevirmek için önemli piksellerin silinmesi; gradyan, guided backprop, gradient*input, integrated gradients ve DeepLIFT karşılaştırması (ekrandan, 01:35:00). Genom verisinde GATA ve TAL motiflerinin tespiti.
- Ablation-CAM (2020)
  - Grad-CAM'in gradyan doygunluğu sorununu gradyansız bir yolla aşar: her öznitelik haritası sıfırlanır (ablation), sınıf skorundaki düşüş o haritanın ağırlığı olur, haritaların ağırlıklı toplamı yerelleştirme haritasını verir.
  - Grad-CAM ile karşılaştırma tablosu (ekrandan, 01:50:00); dezavantajı her harita için ayrı ileri geçiş gerektiğinden hesaplama maliyetidir.
- TensorBoard ile eğitim izleme
  - PyTorch'ta `SummaryWriter` nesnesiyle skaler (loss, accuracy), görüntü, graf, histogram ve hiperparametre kayıtları `runs/` altındaki log dosyalarına yazılır; TensorBoard bu logları okuyup gösterir.
  - Colab'de defter içine gömülü açılır; komut satırında localhost adresi verir. HPARAMS sekmesinde tablo, paralel koordinat ve dağılım matrisi görünümleri vardır (ekrandan, 02:05:00).
- DP-SGD'de gradyan kırpma
  - Gradyan kırpma, örnek başına gradyanın L2 normu bir eşik $C$'yi aşınca gradyanı küçültür; gradyan patlamasını önler ve DP-SGD'de tek bir bireyin etkisini sınırlar.
  - DP-SGD adımları: örnek başına kırpma, Gauss gürültüsü ekleme, gürültülü gradyanla güncelleme.
  - Kırpma yanlılığı (clipping bias) optimizasyon yönünü saptırabilir. Gradyan dağılımı simetrikse yanlılık azalır; kırpmadan önce gürültü eklemek dağılımı simetrikleştirir. MNIST ve CIFAR-10 deneylerinde ilk epoch'ta asimetrik olan dağılımlar sonradan simetrikleşir (ekrandan, 02:15:00).
- Score-CAM
  - Gradyansız bir CAM yöntemi: aktivasyon haritaları girdi boyutuna büyütülür, 0-1'e normalize edilir, girdiyle çarpılarak maskeli girdiler üretilir, her maskeli girdinin hedef sınıf skoru o haritanın ağırlığı olur, haritaların ağırlıklı toplamı belirginlik haritasıdır.
  - Çoklu nesnede Grad-CAM tek nesneye odaklanırken Grad-CAM++ ve özellikle Score-CAM tüm nesneleri vurgular. Average Drop (düşük iyi) ve Average Increase (yüksek iyi) ölçütlerinde Score-CAM 31.5 ve 30.6 ile en iyi sonucu vermiş (ekrandan, 02:35:00).
  - Değerlendirmeler: deletion/insertion testleri, sanity check (parametreler rastgeleleştirilince harita değişmeli) ve yanlış sınıflandırma analizi (bisiklet üzerindeki insanın modeli yanıltması).

## Hocanın Özellikle Vurguladığı Kısımlar

- Yöntemlerin matematiği
  - Hoca bir yöntemi "Grad-CAM'e benzer ama gradyan kullanmıyor" düzeyinde bilmenin yetmediğini söyledi. Görüntü iki ya da üç boyutlu bir matristir; yöntemin bu matrislere hangi işlemleri uyguladığı ve hangi matrisleri ürettiği anlaşılmalıdır.
- Şekilleri okumak
  - Her grafikte x ekseninin, y ekseninin ve rengin ne gösterdiği açıkça söylenmelidir (highway görselleştirmesi ve LSTM doygunluk grafikleri için sordu).
- Bir yöntemin dayandığı yapı anlaşılmadan yöntem anlaşılmaz
  - CAM'i anlamak için önce GAP anlaşılmalıdır; hoca GAP'in "her öznitelik haritasının ortalaması" ifadesini tartıştı.
- Highway geçitleri
  - $T$ ve $C$ geçitlerinin, girişi doğrudan çıkışa bağlayan bir yol açtığı ve bunun derin ağların eğitimini kolaylaştırdığı; ResNet'teki atlamalı bağlantıya benzer bir fikrin katman içinde uygulanması.

## Kısa Tekrar Notları

- Highway katmanı: $y = H\cdot T + x\cdot(1-T)$; $T = \sigma(W_T^{T}x + b_T)$, $b_T$ negatif başlatılır.
- LSTM'de hücre durumu üzerinden toplama, gradyanın uzun mesafede akmasını sağlar; yorumlanabilir hücreler satır uzunluğu, tırnak ve `if` bloğu izler.
- Sol/sağ doygunluk: kapı aktivasyonu < 0.1 ya da > 0.9.
- CAM: konvolüsyon → GAP → tek FC → softmax; yalnız sınıf etiketiyle yerelleştirme.
- GAP: her öznitelik haritasının ortalaması; parametresiz, kaymaya dayanıklı, aşırı öğrenmeyi azaltır.
- DeepLIFT: referansa göre aktivasyon farkı, tek geri yayılım, referans seçimi kritik.
- Ablation-CAM: haritayı sıfırla, skor düşüşü ağırlık olur; gradyan yok, maliyet yüksek.
- Score-CAM: haritayı maske olarak kullan, maskeli girdinin skoru ağırlık olur.
- DP-SGD: örnek başına kırp, Gauss gürültüsü ekle, güncelle; kırpma yanlılığı simetrik dağılımda azalır.
- TensorBoard: `SummaryWriter` loglara yazar, TensorBoard logları okur.

## Detaylı Açıklamalar

- Highway ağları, derin ağlarda bilginin ve gradyanın katmanlar boyunca zayıflamadan akabilmesi için her katmana iki geçit ekler. Dönüşüm geçidi $T$ çıktının ne kadarının katmanın doğrusal olmayan dönüşümü $H$'den geleceğini, taşıma geçidi $C = 1 - T$ ise girdinin ne kadarının olduğu gibi aktarılacağını belirler. $T$ sıfıra yakınsa katman girdisini neredeyse aynen geçirir; bu sayede çok derin ağlarda bile bazı birimler "otoyol" gibi davranır. Bias'ın negatif başlatılması, ağın eğitimin başında çoğunlukla taşıma yapmasını, yani sığ bir ağ gibi davranmasını sağlar. Deneylerde sıradan ağların hatası derinlik arttıkça yükselirken highway ağlarının hatası 100 katmanda da düşük kalmıştır.
- Karakter düzeyinde LSTM'lerin incelendiği çalışmada, ağın bazı hücrelerinin insan tarafından yorumlanabilir işler yaptığı gösterildi. Kapı doygunluk grafiklerinde her daire bir kapıdır; konumu, zamanın ne kadarında sola ya da sağa doygun olduğunu gösterir. Birinci katman (yeşil) noktaları orijine yakın kümelenirken üst katmanlarda unutma kapısının sağa doygun olduğu hücreler artar; bu, üst katmanlarda bağlamın daha uzun süre korunduğu anlamına gelir.
- CAM ve GAP birlikte düşünülmelidir. GAP her öznitelik haritasını tek bir sayıya indirir; bu sayılar tek bir tam bağlantılı katmanla sınıf skorlarına dönüşür. Bu ağırlıklar öznitelik haritalarına geri uygulanınca hangi bölgenin o sınıfa katkı verdiği görülür. Eğitim yalnız sınıflandırma için yapılır; yerelleştirme ek bir etiket gerektirmez.
- Açıklanabilirlik yöntemleri üç aileye ayrıldı: pertürbasyon tabanlı (girdiyi değiştir, çıktıya bak), gradyan tabanlı (çıktının girdiye göre türevi) ve CAM tabanlı (öznitelik haritalarının ağırlıklı toplamı). DeepLIFT gradyan yerine referansa göre farkları yayar. Ablation-CAM ve Score-CAM ise CAM ailesinde gradyanı bırakıp ağırlığı doğrudan model skorundaki değişimden hesaplar: biri haritayı silerek, diğeri haritayı maske olarak kullanarak.
- DP-SGD'de her örneğin gradyanı ayrı ayrı kırpılır, toplamlarına Gauss gürültüsü eklenir ve öğrenme oranı $\alpha$ ile güncelleme yapılır. Kırpma tek bir verinin etkisini sınırlar ama gradyan yönünü saptırarak yanlılık doğurur. Sunulan makaleye göre gradyan dağılımı simetrik olduğunda bu yanlılık küçüktür; dağılımı simetrikleştirmek için kırpmadan önce gürültü eklemek önerilir.
<!-- BELİRSİZ: DP-SGD sunumundaki kırpma, yanlılık ve dağılım mesafesi (büyük olasılıkla Wasserstein) formülleri slaytta gösterildi ama karelerde yakalanmadı; formüller nota alınmadı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
