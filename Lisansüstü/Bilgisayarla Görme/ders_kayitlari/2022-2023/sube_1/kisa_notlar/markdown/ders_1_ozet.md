# Ders 1 Çalışma Özeti

## Genel Konular

- Bilgisayarla görmenin amacı
  - Kamerayla alınmış görüntüler üzerinden, insan gözünün (ve beynin) yaptığı gibi nesneleri algılayan, tanıyan, sınıflandıran ve bölütleyen (segmentasyon) algoritmalar geliştirmek; kısacası bir makineye görme duyusu kazandırmak.
  - Uygulama yelpazesi bir doktorun tıbbi bir görüntü ya da işarete bakarak verdiği karardan otonom araçlara kadar uzanır.
- Dersin konu akışı (ekrandan, 00:25:00)
  - Dersin ilk yarısı klasik görüntü işleme yöntemlerine, ikinci yarısı derin öğrenme yöntemlerine ayrılır. Hocaya göre görüntü işlemenin temelleri bilinmeden doğrudan derin öğrenmeye geçmek eksik kalır.
  - Bilgisayarla görmeye giriş; Python NumPy kullanımı, görüntü oluşumu (image formation) ve görüntü dosyası biçimleri.
  - Görüntüyü anlama, parlaklık dönüşümü (intensity transformation), uzamsal filtreleme (spatial filtering) ve gürültü azaltma.
  - Uzamsal filtrelerle keskinleştirme (image sharpening): birinci türev (gradyan operatörü) ve ikinci türev (Laplace operatörü).
  - Global eşikleme, bağlantılı bileşen etiketleme (connected component labeling), matematiksel morfoloji, doğru ve çember bulmak için Hough dönüşümü, integro-diferansiyel operatör.
  - 2B dönüşümler, sınır takibi (boundary following), bölge özellikleri (region properties).
  - İlgi noktası bulma (Harris köşe dedektörü, HOG öznitelikleri; SIFT gibi operatörler).
  - Evrişimli sinir ağları (CNN), derin ağlar ve max pooling; aktivasyon fonksiyonları, tam bağlantılı katman ve softmax.
  - Derin öğrenmede optimizasyon, düzenlileştirme, dropout, veri artırma (data augmentation) ve transfer öğrenme.
  - Kaynak kitaplar: Gonzalez ve Woods, *Digital Image Processing*; Szeliski, *Computer Vision: Algorithms and Applications* (ekrandan, 00:20:00). İnternet de önemli bir kaynaktır.
- Bilgisayarla görme sisteminin bileşenleri (ekrandan, 01:20:00)
  - Aydınlatma (lighting), sahne (scene), kamera ve bilgisayar. Işık sahnedeki nesnelere düşer, yansıyan ışık kameraya ulaşır, görüntü (durağan görüntü ya da video) bilgisayara aktarılır ve sahnenin yorumlanması (scene interpretation) bilgisayarda yapılır.
- Dijital görüntü: örnekleme ve nicemleme
  - Gri seviyeli görüntüde her piksel 8 bitle kodlanır, değeri 0 ile 255 arasındadır; görüntü bir sayı matrisidir.
  - Örnekleme (sampling): 2B uzayın düzenli bir ızgara üzerinde örneklenmesi; görüntünün kaç satır ve kaç sütundan oluştuğu, yani çözünürlük. Çözünürlük arttıkça mozaik etkisi azalır, görüntü kalitesi artar.
  - Nicemleme (quantization): her örneğin kaç bitle kodlanacağı. 8 bitte $2^8 = 256$ seviye vardır; örneklenen parlaklık, mevcut seviyelerden en yakın olana yuvarlanır.
  - Matriste $i$ satır, $j$ sütun indeksidir; sol üst köşe $(0,0)$ kabul edilir.
  - Görüntü türleri: ikili (binary), gri seviyeli, gerçek renkli (true color), indeksli renkli (indexed color).
- Görüntü işlemenin adımları (ekrandan, 01:25:00)
  - Görüntü edinme (acquisition) → iyileştirme (enhancement) → renkli görüntü işleme → onarma (restoration) → sıkıştırma (compression) → bölütleme (segmentation) → temsil ve betimleme (representation, description) → sınıflandırma ve tanıma. Hepsi ortadaki bir bilgi tabanıyla (knowledge base) etkileşir.
- Parlaklık dönüşümü ve gamma düzeltmesi (ekrandan, 01:35:00)
  - Dönüşüm $s = c\,r^{\gamma}$ ($c = 1$); yatay eksen giriş parlaklığı $r$, dikey eksen çıkış parlaklığı $s$, aralık $0$ ile $L-1$.
  - $\gamma = 1$ birim (identity) dönüşümdür; $\gamma > 1$ görüntüyü koyulaştırır, $\gamma < 1$ aydınlatır.
  - Aşırı aydınlık bir hava fotoğrafında büyük gamma değerleri (3, 4, 5) seçilerek arka plandaki ayrıntılar görünür hale getirilir.
- Histogram ve kontrast (ekrandan, 01:40:00)
  - Histogram, her parlaklık değerinin görüntüde kaç kez kullanıldığını gösterir (yatay eksen 0 siyah ile 255 beyaz arası).
  - Karanlık görüntüde histogram sola, aydınlık görüntüde sağa yığılır; düşük kontrastlı görüntü yalnız ortadaki dar bir aralığı kullanır (hiç tam siyah ve tam beyaz yoktur); yüksek kontrastlı görüntü bütün aralığa yayılır ve ayrıntılar seçilir.
- Uygulama alanları
  - Akıllı belge tanıma: taranmış formda OCR ile görüntüden metne geçiş, ardından tarih gibi alanların bulunup çıkarılması; robotik süreç otomasyonu.
  - Biyometrik tanıma: parmak izi, iris, yüz, ses, el şekli, imza ve el yazısı. Kimliklendirme (identification, 1'e N) ve kimlik doğrulama (authentication, 1'e 1) (ekrandan, 01:45:00).
  - Hava fotoğrafları ve coğrafi bilgi sistemleri, trafik izleme (ekrandan, 01:50:00), spor analitiği, Kinect gibi derinlik kameraları.
  - Yüz bulma, yüz tanıma ve yüz ifadesi tanıma; el duruşu ve el hareketi tanıma (işaret dili, harf heceleme) (ekrandan, 01:55:00); insan aktivitesi tanıma.
  - Tıbbi uygulamalar: cilt kanseri ve mamografide meme kanseri tespiti (ekrandan, 02:00:00), beyin BT'de inme bölütlemesi, dijital patoloji.
- Nesne tanımanın tarihçesi
  - Geleneksel öznitelikler: SIFT, yaya tespiti için HOG (2005, CVPR).
  - Pascal VOC yarışması: 20 nesne sınıfı, 2006-2012 (ekrandan, 02:05:00).
  - ImageNet (ILSVRC): 1000 sınıf; top-1 ve top-5 değerlendirme. 2012'de AlexNet ile derin öğrenme hata oranını belirgin biçimde düşürdü; 2015'te ResNet hatayı %3,57'ye indirdi.
  - Nesne tespiti ve görüntü altyazılama (image captioning) (ekrandan, 02:10:00); CNN'de art arda konvolüsyon, ReLU ve pooling katmanları.

## Hocanın Özellikle Vurguladığı Kısımlar

- Temelden başlamak
  - Klasik görüntü işleme yöntemleri artık "geleneksel" sayılsa da bu yöntemlerdeki fikirler ileride farklı problemlerde işe yarar; bu yüzden ders temelden başlar.
- Sınıflandırma, tespit ve bölütleme farkı
  - Sınıflandırma: görüntünün bütünü için etiket (ör. akciğer görüntüsü hastalıklı mı). Tespit (object detection): ilgili bölgenin sınırlayıcı kutuyla (bounding box) işaretlenmesi. Bölütleme: bölgenin piksel bazında işaretlenmesi.
- Gamma eğrisini okumak
  - Giriş değeri eğriyle kesiştirilir, çıkış ekseninde nereye düştüğüne bakılır. $\gamma = 5$ için orta gri ($L/2$) sıfıra çok yakın bir değere taşınır, yani koyulaşma olur.
- Identification ve authentication farkı
  - Biyometrik kimlik doğrulama kimlik kartından daha güvenlidir, çünkü tanımlayıcı kişinin üzerindedir ve başkası onun yerine kullanamaz.
- Veri her şeyden önce gelir
  - Bir işe girmeden önce etiketli, kaliteli veri olup olmadığına bakılmalıdır; tıbbi verinin hazırlanması tek başına bir yıl sürebilir. Sağlık alanında çözülmeyi bekleyen çok problem vardır.
- Sıkıştırma kararı
  - Eğlence amaçlı fotoğraflarda sıkıştırma yaygındır; sağlık görüntülerinde sıkıştırma kullanılmaz. Çok büyük görüntüler ilgi bölgelerine (ROI) ya da yamalara (patch) bölünerek işlenir.

## Kısa Tekrar Notları

- Bilgisayarla görme: makineye görme duyusu kazandırmak (algılama, tanıma, sınıflandırma, bölütleme).
- Sistem bileşenleri: aydınlatma, sahne, kamera, bilgisayar.
- Örnekleme = çözünürlük (satır × sütun); nicemleme = piksel başına bit sayısı (8 bit → 256 seviye).
- Görüntü işleme adımları: edinme, iyileştirme, renk işleme, onarma, sıkıştırma, bölütleme, temsil/betimleme, tanıma; ortada bilgi tabanı.
- Gamma: $s = c\,r^{\gamma}$; $\gamma>1$ koyulaştırır, $\gamma<1$ aydınlatır, $\gamma=1$ değiştirmez.
- Histogram: karanlık → sola yığılma, aydınlık → sağa yığılma, düşük kontrast → dar orta bant, yüksek kontrast → tüm aralık.
- Identification: 1'e N eşleştirme, "Ben kimim?" sorusu, çıktı kimlik. Authentication: 1'e 1 eşleştirme, "Söylediğim kişiyim", çıktı evet/hayır.
- Sınıflandırma (görüntü etiketi), tespit (bounding box), bölütleme (piksel maskesi).
- SIFT ve HOG geleneksel öznitelikler; CNN öznitelikleri otomatik öğrenir.
- Pascal VOC: 20 sınıf; ImageNet: 1000 sınıf; AlexNet (2012) derin öğrenmenin çıkışı; ResNet (2015) %3,57 hata.

## Detaylı Açıklamalar

- Görüntü edinme ve iyileştirme
  - Görüntüyü kendiniz topluyorsanız sahnenin aydınlatması, kameraya uzaklık, arka plan ve çerçeveye neyin gireceği gibi her şey baştan tasarlanmalıdır. Örneğin işaret dili tanıma için video kaydında, iskelet bilgisi kullanan bir derinlik kamerası (Kinect) kişinin bütün bedenini görmek zorunda olduğundan çekim buna göre kurgulanır. Gerçek hayattaki görüntüler bu ideal koşulları sağlamadığından eğitim ve test görüntülerinin önce iyileştirilmesi (gürültü azaltma, parlaklık düzeltme) gerekebilir.
- Renkli görüntü işleme ve onarma
  - Renkli görüntüde her renk kanalı (RGB) üzerinde ayrı işlem yapılabilir; HSV, CIELAB gibi renk uzayları arasında dönüşümler gerekebilir. Görüntü onarma (restoration), örneğin eski yazılardaki bozulmaların giderilmesi gibi, iyileştirmeye benzer ama ondan farklı problemler içerir.
- Sıkıştırma ve büyük tıbbi görüntüler
  - Sıkıştırılmış görüntü ile ham görüntü arasındaki farkların çoğu insan gözünün algılayamayacağı ayrıntılardır; bu yüzden günlük fotoğraflarda sıkıştırma yaygındır. Sağlık görüntülerinde ise sıkıştırma kullanılmaz. Bir patoloji camının 40 kat büyütmeyle taranmasıyla elde edilen tam slayt görüntüsü (whole slide image) yaklaşık 38 GB olabilir; bu görüntüler ilgi bölgelerine ya da yamalara bölünerek işlenir.
  - Ders sonrası not: Hoca görüntüde yapılan bütün sıkıştırma işlemlerinin kayıplı olduğunu söyledi; doğrusu, kayıpsız (lossless) görüntü sıkıştırma yöntemleri de vardır (ör. PNG). Tıbbi görüntülerde kaçınılan, büyük olasılıkla kayıplı sıkıştırmadır.
- Gamma düzeltmesi ayrıntısı (ekrandan, 01:35:00)
  - Eğriler $s = c\,r^{\gamma}$ denkleminin $c = 1$ için çizimidir ve hepsi $0$ ile $L-1$ aralığına ölçeklenmiştir. Normalize edilmiş biçimde $s = (L-1)\left(\frac{r}{L-1}\right)^{\gamma}$ yazılırsa, $L = 256$ ve $r = 127{,}5$ (orta gri) için $\gamma = 5$ ile $s \approx 8$, $\gamma = 0{,}4$ ile $s \approx 193$ elde edilir (python ile hesaplandı). Birinci değer koyulaşmayı, ikincisi aydınlanmayı gösterir.
  - Ders sonrası not: Hoca anlatırken bir yerde koyulaştıran eğrileri "gamma 1'in altında kalan", aydınlatanları "gamma 1'in üstünde kalan (0,65, 0,40 gibi)" diye andı; doğrusu slayttaki gibi koyulaştıran eğriler $\gamma > 1$, aydınlatanlar $\gamma < 1$ olanlardır. Ayrıca beyaz $L/2$ değil $L-1$ (8 bitte 255) değeridir.
- Biyometrik tanımada iki senaryo (ekrandan, 01:45:00)
  - Kimliklendirmede kişinin kim olduğu bilinmez; alınan parmak izi veri tabanındaki $N$ parmak iziyle karşılaştırılır ve eşleşen kimlik bulunur (ör. olay yerinden toplanan bir parmak izinin kayıtlı izlerle karşılaştırılması). Kimlik doğrulamada kişi önce kim olduğunu (ad ya da kimlik numarası) söyler; sistem yalnız o kişiye ait kayıtlı izle 1'e 1 karşılaştırma yapıp evet/hayır döndürür. Bu işlem daha kısa sürer; iş yeri girişleri ve oylama gibi, birinin başkasının yerine işlem yapmasının istenmediği yerlerde kullanılır.
- Yüz ve el hareketi tanımadaki zorluklar
  - Yüz tanıma; saç şekli, gözlük, sakal ve bıyık gibi hızlı değişebilen etkenler yüzünden zorludur. Yüz ifadesi tanımada mutlu, şaşkın ve kızgın gibi ifadeler görece kolay ayrılırken tiksinme, üzüntü ve bezginlik gibi ifadeler birbirine çok benzer; hoca sese dayalı bilginin eklenmesinin başarıyı artırabileceğini düşündüğünü söyledi.
  - İşaret dili ülkeden ülkeye değişir; her kelimenin bir hareket karşılığı vardır, özel adlar ise harf heceleme (fingerspelling) ile anlatılır. Bu sistemler işitme engelli bireylerle iletişimi kolaylaştıran akıllı insan-bilgisayar arayüzlerine (çeviri) dönüşebilir.
- Tıbbi görüntüde veri kaynakları
  - Yarışma verileri sağlık alanında bir kapıdır: grand-challenge.org sitesindeki yarışma verilerinin büyük çoğunluğu sağlık alanındandır ve küçük ölçekli kavram kanıtlama (proof of concept) çalışmaları için uygundur. Sağlık Bakanlığı açık veri portalında Teknofest 2021 inme (stroke) veri seti yayımlanmıştır; beyin BT kesitlerinde inme bölgesinin piksel bazında bölütlenmesi için radyologlarca işaretlenmiştir. Bölütleme gibi işler eğiticili (supervised) öğrenme, yani etiketli veri gerektirir.
- Geleneksel yöntemlerden derin öğrenmeye
  - SIFT gibi yöntemler dönmeden ve bakış açısından bağımsız öznitelikler çıkarmayı hedefler ama yavaştır. HOG öznitelikleri yaya tespiti için 2005'te CVPR'da yayımlanmıştır; hoca bu yöntemi ilerleyen haftalarda ayrıntılı anlatacağını söyledi.
  - Ders sonrası not: Hoca SIFT'in açılımını "Shift-Invariant" diye söyledi; doğrusu Scale-Invariant Feature Transform. Ayrıca HOG çalışmasını "neredeyse 10 sene önce" diye andı; 2005'ten derse kadar büyük olasılıkla yaklaşık 18 yıl geçmiştir.
  - ImageNet yarışmasında görüntünün doğru etiketi tek tahminle (top-1) ya da beş tahminden birinde (top-5) bulunursa doğru sayılır. 2012'de AlexNet hata oranını yaklaşık %25'ten %16'ya düşürdü; sonra VGGNet, GoogLeNet ve 2015'te ResNet (%3,57) geldi.
  - CNN'lerde art arda uygulanan konvolüsyon, ReLU ve pooling katmanları, insanın elle tasarlayamayacağı karmaşık öznitelikleri öğrenir; bu yüzden geleneksel özniteliklerden daha başarılıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
