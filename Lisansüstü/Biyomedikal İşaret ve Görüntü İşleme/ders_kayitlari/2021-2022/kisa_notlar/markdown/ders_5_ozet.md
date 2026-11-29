# Ders 5 Çalışma Özeti

## Genel Konular

- Dersin biçimi: proje ilerleme sunumları
  - Öğrenciler seçtikleri tıbbi görüntü veri setlerini, inceledikleri makaleleri ve kullanmayı düşündükleri yöntemleri sırayla sundu; hoca her sunumdan sonra yöntem, veri seti ve değerlendirme önerileri verdi.
  - Ortak çerçeve: önce standart transfer öğrenmesiyle bir temel sonuç alınır, sonra güncel bir yöntem (topluluk öğrenmesi, graf sinir ağları, metrik öğrenme, sözlük öğrenmesi, Transformer vb.) uyarlanarak sonuçlar karşılaştırılır.
- MR görüntülerinden beyin tümörü sınıflandırması
  - Veri setinde dört sınıf vardır: tümör yok, hipofiz (pituitary), meningiom ve gliom. Eğitim ve test ayrılmış, toplam 3000'den fazla JPEG görüntü (yaklaşık 89 MB).
  - İncelenen Kaggle örneği Keras/PyTorch tabanlıdır; ekrandaki özete göre 3 x (2D-CNN + Max pooling) katmanı, görüntü ön işleme ve daha derin bir PyTorch sürümü içerir, vaat edilen başarım %93,3'tür (ekrandan, 00:10:00). Aynı kod yeniden çalıştırıldığında daha düşük (yaklaşık %88) sonuç alınmış, fark rastgelelikle açıklanmıştır.
  - Literatürdeki çalışmaların çoğu iki sınıflıdır (tümör var/yok); bu yüzden başarımları dört sınıflı problemle doğrudan karşılaştırılamaz.
  - Literatürden başka fikirler: tümör sınıflandırmada genetik algoritma ve MR verisinde çok seviyeli topluluk transfer öğrenmesi (ekrandan, 00:15:00).
- Graf sinir ağlarına (GNN) giriş
  - Izgara (görüntü) ile graf farkı (ekrandan, 00:20:00): ızgarada $y_j = w_1 x_{j,1} + \dots + w_4 x_{j,4}$, komşu sayısı sabit ve sıralıdır; grafta $y_j = w_1 x_{j,5} + \dots + w_5 x_{j,2}$, komşu sayısı değişkendir ve komşuların sırası yoktur.
  - Temel işlemler: komşulardan bilgi toplama (aggregate) ve düğümün durumunu güncelleme (update).
  - Görev seviyeleri: düğüm seviyesi, kenar (bağlantı) seviyesi ve graf seviyesi tahmin.
  - Araçlar: PyTorch Geometric ve Deep Graph Library (PyTorch, TensorFlow ve MXNet ile çalışabilir).
- Görüntü düzeyinde ve yama düzeyinde sınıflandırma
  - Bazı veri setlerinde her görüntü tek bir sınıfa aittir. Bazılarında ise bir görüntünün içindeki yamalar ya da çekirdekler farklı sınıflara aittir (ekrandan, 00:25:00).
  - PanNuke gibi setlerde hem segmentasyon hem sınıflandırma birlikte kurgulanabilir.
- Derin metrik öğrenme (deep metric learning)
  - Metrik, iki nokta arasındaki uzaklığı ya da benzerliği veren bir fonksiyondur. Negatif değildir, simetriktir ve üçgen eşitsizliğini sağlar.
  - Metrik öğrenmenin amacı, girdiyi doğru sınıfına yakın, yanlış sınıflara uzak gösteren bir dönüşüm öğrenmektir; triplet loss örneği pozitif örneği yaklaştırır, negatif örneği uzaklaştırır.
  - Örnek veri seti: Blood Cell Images, beyaz kan hücrelerinin 4 sınıfı, yaklaşık 12.000 görüntü (ekrandan, 00:30:00).
- Graf sinir ağlarıyla hücre çekirdeği segmentasyonu
  - Graf verisinin görüntüden farkları (ekrandan, 00:40:00): boyut ve şekil bağımsızlığı, izomorfizm (permütasyon değişmezliği) ve ızgara yapısının olmaması (Öklid dışı uzay).
  - Grafın temsili: komşuluk matrisi (adjacency matrix) ve düğüm/kenar gömmeleri (embedding). Mesaj geçirme (message passing) katmanları her adımda düğüme komşularından bilgi taşır.
  - GNN varyantları tablosu (ekrandan, 00:45:00): ChebNet, GCN, GraphSAGE, GAT, GGNN vb.
  - Otokodlayıcı, kodlayıcı-çözücü ve U-Net yapıları segmentasyon için değerlendirildi.
  - Örnek çalışma (ekrandan, 00:50:00): SAR görüntüsünde süperpiksel bölgelerinden öznitelik çıkarılıp graf kurulur, dikkat katmanı ve iki graf konvolüsyon katmanıyla bölge sınıfları bulunur.
  - Veri seti: MoNuSeg (farklı organ dokularından çekirdek segmentasyonu).
  - Dikkat mekanizması: $e_{ij} = a(Wh_i, Wh_j)$ dikkat katsayısı (ekrandan, 00:55:00).
- Histopatolojik meme tümörü sınıflandırması
  - BreaKHis verisi (cerrahi açık biyopsi örnekleri) üzerinde CNN ve önceden eğitilmiş modellerle sınıflandırma; literatürde VGG16 ile transfer öğrenmesi ve LeNet, AlexNet, CSDCNN karşılaştırmaları (ekrandan, 01:10:00).
- Dermoskopik görüntülerle cilt kanseri sınıflandırması (ISIC)
  - Sınıflar: melanom, nevüs, bazal hücreli karsinom, skuamöz hücreli karsinom, aktinik keratoz, pigmentli iyi huylu keratoz, dermatofibrom ve vasküler lezyon (ekrandan, 01:15:00).
  - İki görev birlikte önerildi: melanom / melanom olmayan ve çok sınıflı sınıflandırma. Yöntem önerisi: sözlük öğrenmesi (dictionary learning) ve seyrek öğrenme (sparse learning).
- Akciğer ve kolon kanseri histopatolojik görüntüleri
  - 25.000 görüntü, 5 sınıf (her sınıfta 5.000): akciğer iyi huylu doku, akciğer adenokarsinomu, akciğer skuamöz hücreli karsinomu, kolon adenokarsinomu, kolon iyi huylu doku (ekrandan, 01:20:00). Görüntüler 768x768 piksel, JPEG.
  - Akciğer ve kolon verisi ayrı klasörlerde olduğu için ayrı ayrı sınıflandırılabilir.
- Kolorektal kanser (CRC) histoloji görüntülerinde doku fenotipleme
  - Sınıflar: iyi huylu, kompleks stroma, debris, inflamatuvar, kas, stroma ve tümör (ekrandan, 01:35:00). Transfer öğrenmesi (NASNet-Mobile) MATLAB'de uygulanıyor.
- Beyin tümörü ve meme MR segmentasyonu
  - Önerilen modeller: U-Net, UNet++, TransUNet, Swin-UNet ve DeepLab. Segmentasyonda topluluk öğrenmesi (ensemble) bir araştırma yönü olarak önerildi.
- Mamografi ile meme kanseri sınıflandırması (MIAS)
  - MIAS: 322 mamogram, 1024x1024 piksel; arka plan dokusu, anormallik sınıfı, şiddet (iyi/kötü huylu), anormallik merkezinin koordinatları ve yaklaşık yarıçap bilgisi içerir (ekrandan, 02:00:00).
  - Karşılaştırma için INbreast ve DDSM setleri; VGG-16, Inception, ResNet gibi transfer öğrenmesi modelleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Değerlendirme metrikleri tabloyla verilmeli
  - Sınıflandırma yapan herkes genel doğruluk (overall accuracy), kesinlik (precision), duyarlılık (recall) ve F-ölçüsü değerlerini tablo hâlinde vermelidir. Segmentasyonda bunlara kesişim/birleşim (IoU) eklenir.
  - Ders sonrası not: Hoca IoU için "bu F-measure oluyor" dedi. Doğrusu, piksel düzeyinde F1'e eşit olan Dice katsayısıdır; IoU (Jaccard) ondan farklıdır ve $\text{Dice} = 2\,\text{IoU}/(1+\text{IoU})$ bağıntısı vardır.
- Segmentasyon ile sınıflandırma ayrı görevlerdir
  - SegNet bir segmentasyon ağıdır; sınıflandırma projesinde sınıflandırma ağlarına odaklanılmalıdır.
- İki sınıflı ile çok sınıflı sonuçlar doğrudan karşılaştırılmaz
  - Literatürde iki sınıflı çalışmaların başarımı doğal olarak daha yüksek çıkar; dört sınıflı problemde aynı sayılar beklenmemelidir.
- Salt transfer öğrenmesi yetmez
  - Transfer öğrenmesi temel sonuçtur; üzerine çıkmak için topluluk (ensemble) yöntemleri ya da güncel bir yöntem gerekir.
- Ön işleme başarımı artırır
  - MR görüntülerinde kafatası çıkarma (skull stripping), yalnız ilgili bölgeyi kırpma, ölçek düzeltme ve döndürmeyle veri artırma önerildi.
  - Döndürülerek artırılmış görüntülerde kenarlarda oluşan boş bölgelerin etkisi giderilmelidir.
- Önce derleme (review) makaleleri
  - Bir alana girerken baştan sona okumak gerekmez; derleme makalelerinin taksonomileri genel resmi verir.
- Birden fazla veri seti ve güncel çalışmalarla karşılaştırma
  - Kullanılan setin dışında, alanda kıyas (benchmark) olarak kullanılan bir iki set daha eklenmeli; aynı seti kullanan en güncel çalışmaların hangi sınıflandırmayı yaptığı incelenmelidir.

## Kısa Tekrar Notları

- Izgara verisinde komşu sayısı sabit ve sıralıdır; grafta değişken ve sırasızdır.
- GNN katmanı: komşulardan topla (aggregate), düğümü güncelle (update); $k$ katman, $k$ adım uzaklıktaki komşulardan bilgi taşır.
- Graf verisi boyuttan bağımsızdır, permütasyon değişmezdir ve Öklid dışı uzaydadır.
- GAT'ta komşuların katkısı öğrenilen dikkat katsayılarıyla ağırlıklandırılır.
- Metrik: negatif olmama, simetri, üçgen eşitsizliği. Triplet loss: pozitifi yaklaştır, negatifi uzaklaştır.
- Otokodlayıcı girdiyi darboğazdan (latent uzay) geçirip yeniden üretir; kayıp girdi ile çıktı farkıdır. U-Net kodlayıcı-çözücüdür ve aynı seviyedeki katmanlar arasında atlamalı bağlantılar vardır.
- MobileNet mobil cihazlar için küçültülmüş (daha az bağlantılı) bir ağdır.
- Önceden eğitilmiş CNN sabit öznitelik çıkarıcı olarak kullanılıp yalnız son katman eğitilebilir.
- MIAS anormallik sınıfları: CALC, CIRC, SPIC, MISC, ARCH, ASYM, NORM.
- Merkez ve yarıçap bilgisi olan veri, sınıflandırmanın yanında tespit (detection) problemine de dönüştürülebilir.
- Değerlendirme: accuracy, precision, recall, F-ölçüsü; segmentasyonda IoU ve Dice.

## Detaylı Açıklamalar

- Dersin tamamı öğrencilerin dönem projesi ilerleme sunumlarıyla geçti. Notta yalnız sunumların teknik içeriği ve hocanın yöntemsel önerileri, sunanların adları olmadan aktarılmıştır.

- **Beyin tümörü sınıflandırması.** Karar destek sistemleri doktorların hata yapabileceği ya da belirsiz kaldığı durumlarda yardımcı olur. Literatürde iki tür çalışma vardır: yalnız tümör var/yok ayrımı yapanlar ve tümörün tipini de belirleyenler. Seçilen Kaggle setinde dört sınıf vardır ve tümörlü görüntülerde farklı bölgelerdeki yoğunluk farkları gözle bile ayırt edilebilir. CNN'ler uzaysal bilgiyi iyi işlediği için bu setlerde en çok kullanılan yöntemdir. Hoca, ImageNet ağırlıklarıyla standart transfer öğrenmesi (DenseNet, ResNet, Inception, MobileNet) denenmesini, ardından transfer öğrenmesi modellerinin topluluk (ensemble) hâlinin incelenmesini istedi. MR görüntüleri düzenli olmayabildiği için önce yalnız kafatası içini alan bir ön segmentasyon yapılması ve ölçeğin düzeltilmesi önerildi. Kafatası çıkarma için bir araştırma grubunun paylaştığı "brain segmentation and skull stripping" kodu gösterildi; aynı sayfada meme kanseri MR veritabanı, dijital meme tomosentezi veritabanı, abdominal MR veritabanı ve düşük dereceli gliom işaretlemeleri de paylaşılmaktadır (ekrandan, 01:40:00).

- **Graf sinir ağları.** Görüntülerde konvolüsyon, sabit komşulukta (sağ, sol, üst, alt) bir filtreyi kaydırarak öznitelik çıkarır. Graflarda ise her düğümün komşu sayısı farklıdır ve komşuların bir sırası yoktur; bu yüzden konvolüsyon, komşulardan bilgi toplayan bir toplama (aggregate) ve düğümü yenileyen bir güncelleme (update) fonksiyonuyla genellenir. Tahmin üç seviyede yapılabilir: düğüm seviyesi (bir sosyal ağda bir kişinin bir özelliğini tahmin etme), kenar seviyesi (iki öğe arasındaki ilişkiyi, örneğin izlenecek sonraki videoyu tahmin etme) ve graf seviyesi (bir molekülün bütün olarak bir özelliğini tahmin etme, ilaç geliştirme). Biyomedikal örneklerde histopatoloji görüntüsündeki çekirdekler önce segmentasyonla bulunur, sonra çekirdeklerden bir graf kurulup GCN ile sınıflandırılır.

- **Graf verisinin temsili ve mesaj geçirme.** Graf düğümlerden, kenarlardan ve bütünün oluşturduğu global bağlamdan oluşur (örneğin atomlar, bağlar ve bunların oluşturduğu molekül). Kenarlar yönlü ya da yönsüz olabilir. Düğümler arasındaki bağlantılar komşuluk matrisinde 1 (bağlantı var) ve 0 (yok) olarak tutulur; her düğümün ve kenarın özelliklerini taşıyan bir gömme vektörü vardır. Her mesaj geçirme adımında bir düğüm, komşularının gömmelerini toplar ve kendi gömmesiyle birleştirip günceller; katman sayısı arttıkça daha uzak düğümlerden bilgi gelir. Matris biçiminde komşuluk matrisi, öznitelik matrisi ve öğrenilebilir ağırlık matrisi çarpılarak bir sonraki adımın gömmeleri elde edilir.

- **GNN varyantları.** Ekrandaki tabloda (kaynak: "Graph Neural Networks: A Review of Methods and Applications") spektral yöntemler (ChebNet, birinci derece model, tek parametreli model, GCN), spektral olmayan yöntemler (Neural FPs, DCNN, GraphSAGE), dikkat tabanlı GAT ve kapılı GGNN listelenir (ekrandan, 00:45:00). Örneğin GCN'de toplama $N = \tilde{D}^{-1/2}\tilde{A}\tilde{D}^{-1/2}X$, güncelleme $H = N\Theta$ biçimindedir.

- **Dikkat (attention) ve GAT.** "The children play in the garden" cümlesinde "play" kelimesi için "children", "the" kelimesinden daha önemlidir. Benzer şekilde segmentasyonda bir pikselin ya da çekirdeğin hangi komşularla daha ilişkili olduğu önemlidir. Dikkat katsayısı $e_{ij} = a(Wh_i, Wh_j)$ ile iki düğümün gömmelerinden hesaplanır (ekrandan, 00:55:00), normalize edilip komşuların katkısını ağırlıklandırır. Hoca, süperpiksel ile ön bölütleme yapıp bölgelerden graf kuran ve dikkat katmanı kullanan SAR segmentasyon çalışmasının hücre bölütlemeye uyarlanmasının ilginç olacağını söyledi.

- **Derin metrik öğrenme.** Denetimli öğrenme girdiyi doğru çıktıya eşleyen bir fonksiyon arar; metrik öğrenme ise girdiyi doğru sınıfa yakın, yanlış sınıflara uzak gösteren bir uzay öğrenir. K-NN'de Öklid uzaklığı kullanılırken metrik öğrenmede bu uzaklığı biçimlendiren kayıp fonksiyonları kullanılır. Görüntü kümesi sınıflandırması için çok manifoldlu derin metrik öğrenme çalışmasında her sınıfa olan kayıp hesaplanır ve en küçük kayıplı sınıf seçilir. Hoca, sınıfların dengeli olup olmadığını sordu, veri train/test olarak ayrılmamışsa k-katlı çapraz doğrulama, ayrılmışsa eğitim içinden doğrulama kümesi ayrılmasını önerdi; derin metrik öğrenmenin standart yöntemlerle (örneğin K-NN) karşılaştırılmasını istedi.

- **Değerlendirme.** Hoca bütün gruplardan genel doğruluk, kesinlik, duyarlılık ve F-ölçüsünü tablo hâlinde istedi; segmentasyon yapanlar için IoU da eklenmeli. Segmentasyon çalışmasının planında ayrıca Hausdorff uzaklığı, kesinlik-duyarlılık eğrisi, ROC eğrisi, mIoU, DSC, mAP ve mAR gibi metrikler listelenmişti (ekrandan, 01:45:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
