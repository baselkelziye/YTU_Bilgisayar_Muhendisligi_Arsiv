# Ders 7 Çalışma Özeti

## Genel Konular

- Oturumun biçimi
  - Bu ders öğrencilerin makale ve proje sunumlarından oluşur. Yedi sunum yapıldı; çoğunun ortak teması derin ağların içini görünür kılmak (görselleştirme ve açıklanabilirlik) ve modern görme mimarileridir.
- Metin işleyen derin sinir ağlarının görselleştirilmesi (TNNVis) <!-- BELİRSİZ: sistemin adı altyazıda TNMVis, TNLVS, TNVis gibi bozuk geçiyor; karelerde adı görünmüyor -->
  - Tam bağlı ağ (her katman sonraki katmana tam bağlı) ve metin için CNN (karakter gömmeleri, evrişim, max pooling, tam bağlı katmanlar) hatırlatıldı. Örnek görev kelime türü etiketleme (part-of-speech, POS); 27 etiket.
  - Sistem düğüm-bağlantı (node-link) diyagramını ve bir matris gösterimini birlikte kullanır.
  - Beş temel işlev (ekrandan, 00:10:00): renklendirme (pozitif aktivasyon kırmızı, negatif mavi), eşikleme (belirli aralık dışındaki düğüm ve kenarları gizleme), inceleme (tek bir düğümün gelen ve giden bağlantıları), içgörü sorgusu (hangi karakter ya da kelimenin bir düğümü en çok etkinleştirdiğini geri izleme), ipucu kutuları (ağırlık, bias, aktivasyon değerleri).
  - Üç mod: girdi modu (tek girdi), animasyon modu (bir girdi kümesi sırayla verilir), karşılaştırma modu (iki aktivasyon deseni yan yana).
  - Ölçeklenebilirlik: evrişim katmanında k-means ile benzer öznitelik haritalarını kümeleme, benzer satırları sıkıştırma, benzer düğümleri ve katmanları özetleme.
  - Kullanım senaryoları: tam bağlı POS modelinde gizli katman ağırlıklarının çoğu negatif (model kelimenin ne olduğunu seçmekten çok ne olmadığını eliyor); CNN POS modelinde isim ve fiil farkı en çok max pooling katmanında beliriyor, son katmanda az sayıda düğüm ayrımı yapıyor; büyük bir CNN'de öznitelik haritalarının çoğu sıfır aktivasyon veriyor, yani model gereğinden büyük olabilir (ekrandan, 00:15:00).
- Transformer modellerde karar sürecini açıklama (dikkat haritaları ve ilgililik yayılımı)
  - Görüntü parçalara (patch) bölünür, her parça vektöre çevrilip gömme olarak kullanılır; dikkat matrisleri sorgu, anahtar ve değer matrislerinin çarpımından hesaplanır.
  - Karşılaştırılan yöntemler: ham dikkat (raw attention), rollout, katman bazlı ilgililik yayılımı (LRP) ve makalenin önerdiği yöntem.
  - Ham dikkat: bir dikkat haritasına ya da bir katmandaki haritaların ortalamasına dayanır. Kısıtları (ekrandan, 00:25:00): derin katmanlardaki anlamsal bilgiyi göz ardı eder, sınıfa özgü değildir, basit ortalama önemli sinyalleri bulanıklaştırabilir.
  - Rollout: kafaların ortalaması alınan dikkat matrisleri katmanlar boyunca matris çarpımıyla birleştirilir. Hızlıdır ama negatif katkıları ayırt edemez.
  - LRP: çıktıdaki ilgililiği geriye doğru yayar; sınıfa özgü değildir ve negatif-pozitif katkıları ayıramaz.
  - Önerilen yöntem: atlamalı bağlantılar ve matris çarpımı gibi iki tensörü karıştıran işlemlerde ilgililiği iki girdiye de yayar ve korunumu sağlamak için normalleştirme uygular (formül ekrandan, 00:30:00).
- Kararsız 3B akışların doku tabanlı görselleştirilmesi
  - Sorunlar: 3B ızgarada hesaplama yükü ve görsel algı (parçacık izlerinin örtüşmesi, derinlik algısı).
  - Çözüm bileşenleri: GPU tabanlı doku adveksiyonu (3B mantıksal belleğin bir arama tablosuyla 2B fiziksel belleğe haritalanması), hacimsel aydınlatma (gradyan tabanlı ve çizgi tabanlı), özellik tabanlı görselleştirme ve algı odaklı ipuçları (sıcak-soğuk gölgelendirme, hale efekti, derinlik ipuçları) (ekrandan, 00:35:00).
- Bir öğrenci projesi: Manim ile sinir ağı eğitiminin görselleştirilmesi
  - MNIST üzerinde 784 → 1024 → 512 → 256 → 10 ağ (ekrandan, 00:45:00); ileri yayılım $a = w x + b$ biçiminde, geri yayılımla "7" girdisinin önce "1" sanılıp güncellemelerle "7"ye yöneldiği animasyon.
  - Bir kayıp yüzeyi üzerinde top benzetmesiyle gradyan inişi, momentumsuz ve momentumlu karşılaştırma.
- ConvNeXt: 2020'ler için bir ConvNet
  - AlexNet (2012) ile başlayan ConvNet dönemi, 2020'de Vision Transformer (ViT), ardından kaydırmalı pencereli Swin Transformer (ekrandan, 00:50:00).
  - ViT'de ConvNet'lerdeki öteleme eşdeğerliliği gibi yerleşik önyargılar yoktur; bu, nesne algılama gibi görevlerde zorluk yaratır.
  - ConvNeXt, standart bir ResNet'ten başlayıp makro tasarım, ResNeXt tarzı gruplandırılmış evrişim, ters darboğaz (inverted bottleneck) ve 7×7 gibi büyük çekirdeklerle modernleştirilir; dikkat mekanizması kullanılmaz.
  - ImageNet sonuçlarında %87,8 doğruluk; Mask R-CNN ve Cascade Mask R-CNN ile nesne algılama (AP box) ve bölütlemede (AP mask) Swin'i birçok durumda geçer.
- ViperGPT: muhakeme için Python yürütme yoluyla görsel çıkarım
  - Metin sorgusu bir kod üreten dil modeline verilir; model, hazır görme modüllerinin (GLIP, MiDaS, X-VLM, BLIP-2) arayüzünü kullanan bir Python fonksiyonu yazar, kod çalıştırılınca sorgu cevaplanır (kod örneği ekrandan, 01:00:00).
  - Değerlendirme görevleri: görsel temellendirme (visual grounding), bileşimsel görüntü soru-cevap, dış bilgiye dayalı görüntü soru-cevap, videoda nedensel ve zamansal muhakeme.
  - Avantajlar: her adım açık kod olduğu için yorumlanabilir ve hata ayıklanabilir, modülerdir, eğitim gerektirmez. Sınırlar: gerçek zaman için yavaş, karmaşık programlarda dil modeli yetersiz kalabilir.
- Talaşlı üretimde maliyet tahmini için açıklanabilir yapay zekâ
  - 1006 3B CAD parçası, 34 kategori; mesh → nokta bulutu ya da voksel; min-max ve logaritmik normalleştirme; malzeme bilgisi one-hot.
  - 6 mimari × 2 normalleştirme × 3 kayıp (MSE, MAE, MSLE) × 3 girdi birleşimi = 108 model (ekrandan, 01:10:00).
  - Önerilen model: voksel girdisi 3×3×3 filtreli beş evrişim katmanından geçer, malzeme ve hacim bilgisiyle birleşip tam bağlı katmanlara gider; Xavier başlatma, Leaky ReLU ($\alpha = 0{,}1$), Adam, öğrenme oranı 0,0001, batch 16.
  - Açıklama 3B Grad-CAM ile yapılır: hedef katmandaki öznitelik haritalarının gradyanları ortalanarak ağırlık bulunur, haritalar bu ağırlıklarla toplanır, sonuç girdi boyutuna interpolasyonla büyütülür.
  - Girdi birleşimine göre MAPE (ekrandan, 01:15:00): yalnız voksel %42,76; voksel+hacim %41,12; voksel+malzeme %21,33; üçü birden %8,76.
- Derin görselleştirmeyle sinir ağlarını anlamak (2015)
  - Veri seti merkezli (eğitilmiş ağ + veri seti; ör. Zeiler ve Fergus'un dekonvolüsyon yöntemi) ve ağ merkezli (yalnız ağ; sentetik görüntü üretme) yaklaşımlar.
  - Katkılar: canlı aktivasyon gösteren bir yazılım aracı (Deep Visualization Toolbox) ve düzenlileştirilmiş optimizasyon.
  - conv5 katmanındaki 151. kanal, eğitim kümesinde yüz sınıfı olmamasına rağmen insan ve hayvan yüzlerine tepki verir; ölçek, poz ve ışık değişimine dayanıklıdır (ekrandan, 01:25:00).
  - Dört düzenlileştirme: L2 bozunumu, Gauss bulanıklaştırma, küçük normlu pikselleri kırpma, küçük katkılı pikselleri kırpma. Parametreler abartılırsa görüntü anlamsızlaşır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunulan çalışmanın ne hakkında olduğunu açıkça söylemek
  - Hoca 3B akış sunumundan sonra makalenin ne hakkında olduğunu ve akışkanlar fiziği gibi alanlarda kullanılıp kullanılamayacağını sordu. <!-- BELİRSİZ: sorunun ifadesi altyazıda bozuk -->
- Görselleştirilen şeyin kaynağı
  - Gradyan inişi animasyonunda hoca yüzeyin neyin yüzeyi olduğunu ve öğrencinin kendi ağından mı geldiğini sordu; cevap, yüzeyin kaybı temsil ettiği ama rastgele değerlerle üretildiğiydi.
- ViperGPT'nin özü
  - Hoca buradaki asıl meselenin açıklanabilirlik olup olmadığını sordu: kod yazıldığı için her adım görülebilir.

## Kısa Tekrar Notları

- Ağ görselleştirmede temel işlevler: renklendirme, eşikleme, inceleme, girdiye geri izleme, ipucu kutusu.
- Büyük ağlarda görselleştirme için kümeleme, sıkıştırma ve özetleme gerekir.
- Ham dikkat ve rollout gradyan kullanmaz, sınıfa özgü değildir; LRP negatif katkıları ayıramaz; önerilen yöntem ilgililiği iki girdili işlemlerde de yayıp normalleştirir.
- 3B akış görselleştirmede GPU adveksiyonu ve hacimsel aydınlatma hem hızı hem derinlik algısını iyileştirir.
- Momentum, gradyan inişinde hareketi korur ve eyer noktalarından kaçmaya yardım eder.
- ConvNeXt: dikkat kullanmadan ResNet'i modernleştirerek Swin ile yarışan saf ConvNet.
- ViperGPT: dil modeli + görme modülleri + üretilen Python kodu; eğitim gerektirmez, yorumlanabilir.
- Maliyet tahmininde malzeme bilgisi hacim bilgisinden çok daha fazla katkı sağlar.
- Erken evrişim katmanları basit desenleri, son katmanlar karmaşık ve sınıfa yakın yapıları temsil eder.

## Detaylı Açıklamalar

- Metin ağlarının görselleştirilmesi: düğüm-bağlantı diyagramı katman yapısını gösterir ama çok sayıda düğüm ve kenarda karmaşıklaşır. Bu yüzden eşikleme ile yalnız belirli aralıktaki bağlantılar gösterilir, inceleme ile tek bir düğüme odaklanılır. Animasyon modunda yüz kelimelik bir küme sırayla verilip aktivasyonların benzer girdilerde tutarlı olup olmadığı görülür. Büyük bir CNN'de öznitelik haritalarının çoğunun hiç etkinleşmemesi modelde gereksiz parametre olduğu yorumuna götürür.
- Transformer açıklanabilirliği: dikkat haritaları modelin neye önem verdiğini doğrudan gösterdiği için açıklamada kullanılır. Ancak katmanların basit ortalaması, sona doğru biriken anlamsal bilgiyi kaybeder. Bir resimde hem kedi hem köpek varsa sınıfa özgü olmayan yöntemler ikisini ayrı ayrı gösteremez. Ekranda gösterilen normalleştirme, iki girdinin ilgililiklerini kendi toplamlarının mutlak değerleriyle oranlar ve önceki katmanın toplam ilgililiğine ölçekler; böylece her katmanda toplam ilgililik korunur (ekrandan, 00:30:00):
  - $\bar{R}_j^{u^{(n)}} = R_j^{u^{(n)}} \dfrac{\left|\sum_j R_j^{u^{(n)}}\right|}{\left|\sum_j R_j^{u^{(n)}}\right| + \left|\sum_k R_k^{v^{(n)}}\right|} \cdot \dfrac{\sum_i R_i^{(n-1)}}{\sum_j R_j^{u^{(n)}}}$
  - $\bar{R}_k^{v^{(n)}}$ aynı biçimdedir ($u$ ile $v$, $j$ ile $k$ yer değiştirir).
- Manim projesi: girişte $28 \times 28 = 784$ piksel, çıkışta 10 rakam vardır. Geri yayılım animasyonunda çıktı olasılıkları her güncellemede doğru sınıfa kayar. Kayıp yüzeyi animasyonunda top yüksek kayıptan başlayıp en düşük noktaya iner; momentumlu sürümde top hareketini korur, adım büyüklüğü değiştikçe yol da çok değişir.
- ConvNeXt: Swin Transformer'ın başarısının bir kısmı ConvNet'lerden alınan kaydırmalı pencere fikrinden gelir. ConvNeXt bu yönü tersinden izler: ConvNet'i Transformer tasarım kararlarıyla (büyük çekirdek, ters darboğaz vb.) günceller. 7×7 çekirdek, Transformer'ın geniş bağlamına benzer bir etki sağlar. Varyantlar T, S, B, L, XL boyutlarındadır.
- ViperGPT kod örneği (ekrandan, 01:00:00): "What did the boy do after he dropped the sparkles on the floor?" sorgusu için üretilen fonksiyon videoyu kare kare dolaşır, çocuğun ve maytabın birlikte göründüğü ve düşürme olayının yaşandığı kareyi bulur, bir sonraki karede çocuğu kırpıp ne yaptığını sorar ve seçeneklerden cevabı seçer. Sonuç "pick it up" olur.
- Maliyet tahmini: voksel temsil parçanın hacimsel bilgisini taşır. Malzeme eklemek MAPE'yi %42,76'dan %21,33'e indirir (yaklaşık yarıya), hacim eklemek ise yalnız %41,12'ye indirir. Grad-CAM haritalarında ilk evrişim katmanları kenar ve yüzeyleri, sonraki katmanlar dişli dişleri ve delikler gibi maliyetli bölgeleri vurgular. Derinlik arttıkça ve köşe yuvarlama yarıçapı küçüldükçe tahmin edilen maliyet artar.
- Derin görselleştirme: araç, bir görüntü ya da canlı kamera girdisi için bütün katmanlardaki birimleri gösterir; seçilen birim için veri setinde en çok etkinleştiren dokuz görüntü ve gradyan çıkışıyla üretilmiş görüntü görülebilir. conv5 katmanı 256 kanaldan oluşur ve her kanal 13×13 boyutundadır (ekrandan, 01:30:00); 256 kanal 16×16 ızgarada gösterilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
