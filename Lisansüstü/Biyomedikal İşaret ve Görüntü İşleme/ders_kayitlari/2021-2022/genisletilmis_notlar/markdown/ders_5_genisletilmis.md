# Ders 5 Genişletilmiş Notu: Proje İlerleme Sunumları: Graf Sinir Ağları, Metrik Öğrenme ve Transfer Öğrenmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. MR görüntülerinden beyin tümörü sınıflandırması
- 3. Graf sinir ağlarına giriş ve PanNuke veri seti
- 4. Derin metrik öğrenme ve kan hücresi görüntüleri
- 5. Graf sinir ağlarıyla hücre çekirdeği segmentasyonu
- 6. Histopatolojik meme tümörü sınıflandırması
- 7. Cilt kanseri sınıflandırması ve sözlük öğrenmesi
- 8. Akciğer ve kolon kanseri histopatolojik görüntüleri
- 9. Kolorektal kanserde doku fenotipleme ve değerlendirme metrikleri
- 10. Beyin tümörü ve meme MR segmentasyonu
- 11. Mamografi ile meme kanseri sınıflandırması (MIAS)
- 12. Yöntem seçimi için kısa öneriler
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu ders, dönem projelerinin ilerleme oturumu olarak çevrim içi (Zoom) yapıldı. Bir önceki hafta proje konuları seçilmişti; bu derste öğrenciler sırayla ekran paylaşarak seçtikleri veri setini, okudukları makaleleri ve düşündükleri yöntemi anlattı. Hoca her sunumdan sonra veri seti, yöntem ve değerlendirme önerileri verdi. Bu notta sunumların teknik içeriği ve hocanın yönlendirmeleri sunanların adları olmadan, konu sırasıyla aktarılmıştır.

Bütün projeler için ortak çerçeve şuydu: önce standart transfer öğrenmesi yöntemleriyle bir temel sonuç alınır, ardından güncel bir yöntem (topluluk öğrenmesi, graf sinir ağları, metrik öğrenme, sözlük öğrenmesi, Vision Transformer gibi) uyarlanır ve sonuçlar karşılaştırılır. Hoca ayrıca literatür taramasının, yöntemin ve veri setinin baştan bir makale taslağı biçiminde (LaTeX ile) yazılmasını önerdi; sonuçlar eklendiğinde çalışma bir yayına dönüşebilir.

## 2. MR görüntülerinden beyin tümörü sınıflandırması

### 2.1 Problemin önemi

İlk sunum, MR görüntülerinden beyin tümörlerinin sınıflandırılmasıydı. Bu sınıflandırmayı uzman doktorlar da yapabilir; ancak insan hata yapabilir ve belirsiz durumlarda bir karar destek sistemine ihtiyaç duyulabilir. Bu yüzden bu sistemler çoğunlukla doktora yardımcı karar destek sistemi olarak çalışır.

Literatürde iki tür çalışma vardır:

- Görüntüyü yalnız "tümör yok" ve "tümör var" olarak gruplayan iki sınıflı çalışmalar.
- Tümörün tipini de belirleyen çok sınıflı çalışmalar. Taranan literatürde bu türden daha az örnek bulunmuştur.

### 2.2 Veri seti

Seçilen Kaggle veri setinde dört sınıf vardır: tümör yok (no tumor), hipofiz tümörü (pituitary), meningiom ve gliom. Eğitim ve test için ayrılmış klasörler vardır; toplam 3000'den fazla örnek bulunur, görüntüler JPEG biçimindedir ve toplam boyut yaklaşık 89 MB'tır. Setin üzerinde çok sayıda paylaşılmış kod örneği bulunması, üzerinde çok çalışılmış ve kararlı bir set olduğunu gösterir. Tümörsüz görüntülerde belirgin bir şey görülmezken tümörlü görüntülerde farklı bölgelerde yoğunluk farkları tıbbi bilgi olmadan bile gözle seçilebilmektedir. CNN'ler bu tür uzaysal bilgiyi işlemede çok iyi olduğu için bu setlerde en çok CNN kullanılmıştır.

### 2.3 Kaggle örneği (ekrandan, 00:10:00)

Ekranda gösterilen örneğin özeti:

- Keras/PyTorch tabanlıdır.
- 2D CNN kullanılır: 3 x (2D-CNN + Max pooling).
- Görüntülere ön işleme uygulanır.
- Daha derin bir ağ ve PyTorch sürümü de vardır.
- Vaat edilen başarım: %93,3.

Sözlü anlatımda konvolüsyon ve max pooling katmanlarından "ikişer" tane olduğu söylendi, slaytta ise "3 x" yazıyor <!-- BELİRSİZ: katman sayısı iki mi üç mü; slaytta 3 x yazıyor -->. Katmanlardan sonra düzleştirme (flatten) yapılır, üzerine tam bağlantılı katmanlar eklenir ve çıktıda sınıf değeri alınır. Bu örnekte transfer öğrenmesi yoktur, önceden eğitilmiş bir ağ kullanılmamıştır. Aynı kod yeniden çalıştırıldığında yaklaşık %88 başarım alınmış; aradaki fark büyük olasılıkla rastgele başlatma ve veri karıştırma gibi rastgelelik kaynaklarından gelmektedir. MobileNet ile yapılan bir başka örnekte başarım biraz daha yüksek çıkmıştır.

### 2.4 Hocanın önerileri

Hoca önce standart transfer öğrenmesinin denenmesini istedi: ImageNet ağırlıkları yüklenir ve DenseNet, ResNet, Inception, MobileNet gibi gelişkin ağ yapılarıyla başarımın ne kadar çıktığına bakılır. Bu ağlar hem PyTorch'ta hem TensorFlow/Keras'ta hazır bulunur.

Ön işleme için önerisi şuydu: MR görüntüleri çok düzenli olmayabilir. Bu yüzden önce yalnız kafatası içini, yoğunlaşılacak bölgeyi alan bir ön segmentasyon yapılabilir, görüntüler belli bir ölçeğe getirilebilir. Sunumda da literatürde verinin önce temizlendiği, kafatasının bittiği yerden kırpıldığı ve görüntülerin çeşitli açılarla döndürülerek artırıldığı, bunların başarımı yükselttiği belirtildi. Hoca, kafatası çıkarma (skull stripping) için bir araştırma grubunun paylaştığı kodları gösterdi.

> **Hocanın vurgusu:** Kaggle setinin dışında literatürde kıyas (benchmark) olarak kullanılan güncel bir iki beyin görüntüsü setini de çalışmaya muhakkak koyun.

Sunumda literatürdeki örneklerin çoğunun iki sınıflı olduğu, dört sınıflı problemde başarımın doğal olarak daha düşük olacağı belirtildi. Hoca, ikiden fazla sınıf barındıran yeni örneklere de bakılmasını istedi.

### 2.5 Transfer öğrenmesi ve topluluk öğrenmesi

Literatürden bir örnekte iki sınıflı problemde transfer öğrenmesiyle yaklaşık %96 başarım elde edilmiş, burada büyük olasılıkla MobileNetV2 kullanılmıştır. Hoca MobileNet'in nispeten küçük bir ağ olduğunu açıkladı: mobil telefonlarda çalışabilmesi için derinliği ve bağlantı sayısı azaltılmıştır, buna rağmen iyi sonuç vermiştir.

Literatürde ayrıca şu fikirler bulundu (ekrandan, 00:15:00):

- Tümör sınıflandırmada genetik algoritma.
- MR verisinde çok seviyeli topluluk transfer öğrenmesiyle (multi-level ensemble transfer learning) beyin tümörü tespiti ve sınıflandırması.

> **Hocanın vurgusu:** Salt bir transfer öğrenmesi sizi tatmin etmeyecektir. Üzerine çıkmak istiyorsanız topluluk (ensembling) yöntemlerine, yani transfer öğrenmesi modellerinin birleştirilmesine bakın.

Hocanın sıralaması şuydu: önce bütün önceden eğitilmiş ağlarla transfer öğrenmesi, sonra bunların topluluk hâli, en sonda graf sinir ağları.

## 3. Graf sinir ağlarına giriş ve PanNuke veri seti

### 3.1 Araçlar

İkinci sunum, graf konvolüsyon ağlarının (GCN) biyomedikal görüntülere uygulanmasıyla ilgiliydi. İki araç tanıtıldı:

- **PyTorch Geometric:** PyTorch üzerinde graf sinir ağı kurmayı sağlayan eklenti.
- **Deep Graph Library (DGL):** Çerçeveden bağımsız (agnostik) bir kütüphane; PyTorch, TensorFlow ve MXNet ile çalışabilir.

### 3.2 Izgara ile graf arasındaki fark (ekrandan, 00:20:00)

Ekrandaki slayt iki yapıyı karşılaştırıyordu. Izgarada (görüntü) $j$ pikselinin çıktısı sabit dört komşusundan hesaplanır:

$$y_j = w_1 x_{j,1} + \dots + w_4 x_{j,4}$$

- Komşu sayısı sabittir.
- Komşuların sırası sabittir.

Grafta ise $j$ düğümünün komşuları değişkendir:

$$y_j = w_1 x_{j,5} + \dots + w_5 x_{j,2}$$

- Komşu sayısı düğümden düğüme değişir.
- Komşuların bir sırası yoktur.

Görüntülerde komşuluk bellidir; filtre sağdan, soldan, üstten, alttan değerleri toplayarak veriyi analiz eder. Graflarda çok daha farklı yapılar kullanılabilir ve bu yapılar Öklid dışı (non-Euclidean) uzaydaki verileri daha iyi temsil eder. Graf sinir ağının çekirdeğinde iki fonksiyon vardır: çevreden bilgiyi toplayan toplama (aggregate) ve bunu düğümün durumuna işleyen güncelleme (update). Farklı GNN türlerinde değişen şey bu fonksiyonların formülüdür.

### 3.3 Graf görevleri

- **Düğüm seviyesi:** Örneğin bir sosyal ağda daha önce bilinmeyen bir kişinin bir özelliği (örnekte sigara içip içmediği) tahmin edilir.
- **İlişki (kenar) seviyesi:** Örneğin izlenecek sonraki videonun tahmini.
- **Graf seviyesi:** Bütün graf için tahmin; örneğin moleküller üzerinden ilaç geliştirme.

Görüntüden karakter hareketlerinin çıkarılması da bir uygulama alanı olarak geçti.

### 3.4 Biyomedikal literatürden örnekler

- Prostat verisinde çekirdekler önce segmentasyonla bulunur, sonra grafa çevrilir; GCN ile işlendikten sonra sınıflandırmaya aktarılır. Hoca bunu basit ve doğrudan bir çalışma olarak niteledi.
- BT görüntülerinde kodlayıcı-çözücü ve GCN ile gürültü giderme (denoising). Hoca, projede sınıflandırma yapılacağı için bunun uygun olmadığını söyledi.

Hoca önce en basit graf sinir ağının uyarlanmasını, sonra daha karmaşık varyantlara geçilmesini istedi.

### 3.5 PanNuke ve sınıflandırma düzeyi (ekrandan, 00:25:00)

Kullanılması düşünülen PanNuke seti üç parçaya bölünmüştür; ilk parçada yaklaşık 2600 adet 256x256 görüntü ve görüntünün hangi dokudan alındığını gösteren tip bilgisi vardır. Hoca beyaz tahtada iki farklı sınıflandırma kurgusunu çizdi:

```text
Görüntü düzeyi:   [C1 görüntüsü] -> sınıf 1
                  [C2 görüntüsü] -> sınıf 2
                  [C3 görüntüsü] -> sınıf 3

Yama düzeyi:      tek bir büyük görüntü
                  içinde farklı sınıflara ait yamalar/çekirdekler
```

Bazı veri setlerinde her görüntü tek bir sınıfa aittir (sınıf 1, sınıf 2, sınıf 3). Bazılarında ise görüntünün içinden yamalar alınmıştır ve sınıflandırılan şey görüntünün kendisi değil, içindeki alt yamalar ya da farklı çekirdek tipleridir. PanNuke'ta segmentasyon etiketleri de bulunduğundan hem segmentasyon hem sınıflandırma birlikte kurgulanabilir; hangisinin yapılacağı hemen netleştirilmelidir.

## 4. Derin metrik öğrenme ve kan hücresi görüntüleri

### 4.1 Metrik nedir

Metrik, iki nokta arasındaki uzaklığı, yakınlığı ya da benzerliği gösteren bir değerdir. Bir $d$ fonksiyonunun metrik olması için:

- Negatif olmama: $d(x,y) \ge 0$.
- Simetri: $d(x,y) = d(y,x)$.
- Üçgen eşitsizliği: $d(x,z) \le d(x,y) + d(y,z)$; arada bir nokta varsa doğrudan uzaklık, iki parçanın toplamından küçük ya da ona eşittir.

Örnek olarak Öklid metriği ve ayrık (discrete) metrik verildi; bunlar yalnız kavramı anlatmak içindir.

### 4.2 Metrik öğrenme

Denetimli bir makine öğrenmesi algoritmasının amacı, girdiyi doğru çıktıyla eşleştiren bir model ya da fonksiyon elde etmektir. Metrik öğrenme ise girdiyi doğru çıktısına yakın, yanlış çıktılarına uzak gösteren bir fonksiyon öğrenir. K-NN'de Öklid uzaklığı kullanılır; metrik öğrenmede bunun yerine bu uzaklığı biçimlendiren kayıp fonksiyonları kullanılır. Örneğin bir kedi resmi verildiğinde kayıp kediler sınıfında düşük, diğer sınıflarda yüksek çıkar. En çok kullanılan kayıplardan biri olan triplet loss, örneği pozitif örneğe yaklaştırırken negatif örnekten uzaklaştırır.

İncelenen makalelerden ikisi doğrudan görüntü sınıflandırmasıyla ilgiliydi. Birincisi derin metrik öğrenmeye ek bir istatistiksel yöntem ekleyerek bazı veri setlerinde görüntü sınıflandırma başarısını artırmıştır. İkincisi "Multi-manifold Deep Metric Learning for Image Set Classification" çalışmasıdır; burada sınıflandırma, örneğin her sınıfa olan kaybının hesaplanıp en küçüğünün seçilmesiyle yapılır.

### 4.3 Kan hücresi veri seti (ekrandan, 00:30:00)

Seçilen veri seti Kaggle'daki Blood Cell Images setidir: beyaz kan hücrelerine ait 4 sınıf ve yaklaşık 12.000 görüntü (Kaggle başlığında 12.500 görüntü yazıyor). Kandaki beyaz kan hücrelerinin türünü bilmek birçok hastalığın teşhisinde önemlidir; örneğin nötrofil sayısının yüksek olması bakteriyel bir enfeksiyona, başka türlerin artması viral hastalıklar gibi farklı durumlara işaret edebilir. Sınıflar dengelidir, her birinde yaklaşık 3000 görüntü vardır. Görüntülerin bir kısmı daha az sayıdaki özgün görüntüden döndürme gibi işlemlerle artırılarak (augmentation) üretilmiştir.

Hocanın önerileri:

- Veri train/test olarak ayrılmamışsa k-katlı çapraz doğrulama yapılır ve bir kısım mutlaka test olarak ayrılır. Ayrılmışsa buna gerek yoktur; eğitim kümesinin içinden doğrulama (validation) kümesi ayrılabilir.
- Döndürülmüş görüntülerin kenarlarında oluşan etkinin giderilmesi gerekir.
- Bu sette zorlanılırsa derste paylaşılan diğer sınıflandırma setleriyle (cilt kanseri, BreaKHis, PanNuke, kolorektal kanser) çalışılabilir.
- Derin metrik öğrenmenin K-NN gibi standart makine öğrenmesi yöntemleriyle karşılaştırılıp karşılaştırılmadığına bakılmalı; derin metrik öğrenmenin standart metrik öğrenmeden farkı makaleye yazılmalıdır.

Sunumda Keras'ın paylaştığı bir derin metrik öğrenme örneğinin karışıklık matrisinde sonucun oldukça başarılı göründüğü, ancak sayısal değer verilmediği belirtildi.

## 5. Graf sinir ağlarıyla hücre çekirdeği segmentasyonu

Bu sunumda amaç, MoNuSeg veri setinde çekirdek segmentasyonunu graf sinir ağlarıyla yapmaktı. Sunum planı (ekrandan, 00:35:00) graflar, otokodlayıcı, veri seti, çerçeve ve Graph Attention Networks başlıklarından oluşuyordu. Hoca graf kısmının hızlı geçilmesini, yöntemin neden seçildiğine, standart CNN'den farkına ve avantajına odaklanılmasını istedi.

### 5.1 Graflar nerelerde kullanılır

Graflar hayatın birçok yerindedir: moleküller, sosyal medya ya da insanlar arasındaki ilişkiler bilgisayarda graf olarak modellenebilir.

- Bir edebi metindeki karakterlerin birbirleriyle kurduğu ilişkiler, satır ve sütunları karakterler olan simetrik bir komşuluk matrisiyle (ilişki var/yok) gösterilebilir.
- Bir kafein molekülü atomlar ve bağlarla graf olarak temsil edilir.
- Bir görüntü, piksel değerleri düğümlerde, pikseller arası ilişkiler kenarlarda tutularak graf olarak temsil edilebilir; metinler de benzer şekilde.
- Atıf ağı (citation network): bir makale veri setindeki her makalenin atıf yaptığı makaleleri tutan çok büyük bir graf. Bir makalenin hangi makalelere atıf yapması gerektiği tahmin edilebilir.

### 5.2 Graf nedir

Graf, düğümlerden (node) ve düğümler arasındaki bağlantılardan (link, edge) oluşan bir modeldir. Bilgi üç yerde tutulabilir: düğümlerde, bağlantılarda ve bunların bir araya gelerek oluşturduğu global bağlamda. Örneğin bir molekülde her atomun kendi özellikleri vardır; ama atomlar birleşince bir su molekülünü oluşturur ve bu global seviyedeki bilgidir. Düğümler arasındaki ilişki yönlü ya da yönsüz olabilir ve bu grafın yapısını değiştirir.

Görevler üç seviyededir:

- **Graf seviyesi:** Görüntüde "kedi var mı yok mu" sınıflandırmasına benzer şekilde bütün graf sınıflandırılır.
- **Düğüm seviyesi:** Her düğümün neye ait olduğu bulunur; segmentasyon bu seviyededir.
- **Kenar seviyesi:** Düğümler arasındaki ilişkinin ne olduğu tahmin edilir. Bu daha çok görüntü sahnesi anlama (image scene understanding) problemlerinde kullanılır: görüntüdeki her nesneden öznitelik çıkarıldıktan sonra nesneler arasındaki ilişki kurulur (örneğin "biri kavga ediyor, diğerleri izliyor").

### 5.3 Graf verisinin farkları (ekrandan, 00:40:00)

Ekrandaki slayt üç farkı gösteriyordu:

- **Fark 1, boyut ve şekil:** Görüntülerin boyutu sabittir ve modele sabit boyutta verilebilir. Grafların yapısı ise birbirinden çok farklı olabilir (her molekülün yapısı farklıdır). Bu yüzden graf verisi boyuttan bağımsızdır (size independent).
- **Fark 2, izomorfizm:** Bir kedi resmini ters çevirince bambaşka bir resim elde edilir. Bir grafı ters çevirince aynı graf elde edilir. Komşuluk matrisinde düğümlerin yeri değişince matris farklı görünür ama graf aynıdır. Bu özelliğe permütasyon değişmezliği (permutation invariance) denir; slaytta bu yüzden komşuluk matrisinin doğrudan girdi olarak kullanılmasının üzeri çizilmişti.
- **Fark 3, ızgara yapısı:** Görüntünün x ve y eksenleri vardır ve bu eksenler üzerinde anlamlı biçimde gezilebilir. Graflarda eksen yoktur; bu yüzden graf verisinin Öklid dışı uzayda olduğu söylenir.

### 5.4 Temsil ve mesaj geçirme

Graf verisi komşuluk matrisiyle temsil edilir: satır ve sütunlar düğümlere karşılık gelir, 1 bağlantı var, 0 yok demektir. Ayrıca her düğümün ve kenarın özelliklerini taşıyan gömme (embedding) vektörleri vardır.

Gömmeler ağa verilir ve ağdan çıktığında değişmiş gömmeler elde edilir. Bu gömmeler göreve göre işlenir:

- Düğüm seviyesinde, gömme örneğin bir sigmoid fonksiyonuna verilerek düğümün hidrojen mi oksijen mi olduğu bulunur.
- Kenar seviyesinde, kenar gömmesi bir aktivasyon ve karar fonksiyonundan geçirilerek bağın türü bulunur.
- Graf seviyesinde, bütün gömmeler havuzlama (pooling) ile bir araya getirilir.

Gömmelerin graf üzerinde nasıl işlendiği mesaj geçirme katmanlarıyla (message passing layers) açıklanır. Görüntüde çekirdek kaydırılarak öznitelik çıkarılır; grafta aynı iş mesaj geçirmeyle yapılır. Örnekte 1 numaralı düğümün komşuları 2, 3 ve 4'tür. Her mesaj geçirme adımında $k$ anındaki komşu gömmeleri $h_2^{(k)}, h_3^{(k)}, h_4^{(k)}$ ve düğümün kendi gömmesi $h_1^{(k)}$ bir toplama fonksiyonuyla birleştirilir, güncelleme fonksiyonu bunu $h_1^{(k+1)}$ hâline getirir. Böylece 1 numaralı düğüm komşularından bilgi öğrenir. Katman sayısı artırıldıkça her düğüm daha uzak düğümler hakkında bilgi sahibi olur; global gömmeden de ilişkilerin bütününün ne ifade ettiği çıkarılabilir.

Matris biçiminde komşuluk matrisi, düğüm öznitelik matrisi ve ağın öğrendiği öğrenilebilir ağırlık matrisi çarpılarak bir sonraki adımdaki gömme matrisi elde edilir.

> **Ek bilgi (derste anlatılmadı):** Bu çarpımın yaygın biçimi GCN katmanıdır: $H^{(k+1)} = \sigma\left(\tilde{D}^{-1/2}\tilde{A}\tilde{D}^{-1/2} H^{(k)} W^{(k)}\right)$. Burada $\tilde{A} = A + I$ düğümün kendisini de komşu sayan komşuluk matrisi, $\tilde{D}$ onun derece matrisi, $W^{(k)}$ öğrenilebilir ağırlık, $\sigma$ aktivasyon fonksiyonudur. Normalizasyon, çok komşulu düğümlerin değerlerinin büyümesini önler.

### 5.5 GNN varyantları (ekrandan, 00:45:00)

Ekranda "Graph Neural Networks: A Review of Methods and Applications" makalesinden bir taksonomi ve bir tablo gösterildi. Taksonomi graf türleri (yönlü, heterojen, kenar bilgili, dinamik graflar), eğitim yöntemleri ve yayılım adımlarına (konvolüsyonel toplayıcı, dikkat toplayıcı, kapı güncelleyici, atlamalı bağlantı, hiyerarşik graf) ayrılıyordu. Tablodaki başlıca satırlar:

| Grup | Varyant | Toplayıcı (aggregator) | Güncelleyici (updater) |
|---|---|---|---|
| Spektral | ChebNet | $N_k = T_k(\tilde{L})X$ | $H = \sum_{k=0}^{K} N_k\Theta_k$ |
| Spektral | GCN | $N = \tilde{D}^{-1/2}\tilde{A}\tilde{D}^{-1/2}X$ | $H = N\Theta$ |
| Spektral olmayan | GraphSAGE | $h_{N_v}^t = \text{AGGREGATE}_t(\{h_u^{t-1}, \forall u \in N_v\})$ | $h_v^t = \sigma(W^t \cdot [h_v^{t-1} \Vert h_{N_v}^t])$ |
| Dikkat | GAT | $\alpha_{vk}$ ağırlıklı komşu toplamı | $h_v^t = h_{N_v}^t$ |
| Kapılı | GGNN | $h_{N_v}^t = \sum_{k \in N_v} h_k^{t-1} + b$ | GRU benzeri kapılarla güncelleme |

Tabloda ayrıca birinci derece model, tek parametreli model, Neural FPs ve DCNN satırları vardı. GAT satırında dikkat katsayısı şu biçimdedir:

$$\alpha_{vk} = \frac{\exp\left(\text{LeakyReLU}\left(a^T [W h_v \Vert W h_k]\right)\right)}{\sum_{j \in N_v} \exp\left(\text{LeakyReLU}\left(a^T [W h_v \Vert W h_j]\right)\right)}, \qquad h_{N_v} = \sigma\left(\sum_{k \in N_v} \alpha_{vk} W h_k\right)$$

<!-- BELİRSİZ: tablo karede küçük ve bulanık; formüller okunabildiği kadarıyla ve makaledeki standart biçimleriyle aktarıldı -->

### 5.6 Otokodlayıcı, kodlayıcı-çözücü ve U-Net

GNN'ler otokodlayıcılar ya da GAN'lar gibi farklı yapılarla genişletilebilir. Otokodlayıcı, girdi olarak verilen şeyi çıktıda yeniden üretmeye çalışan bir ağdır. Ortada bir darboğaz (bottleneck) vardır: örneğin bir kedi resmi katmanlardan geçirilerek gizli uzayda (latent space) daha sıkışık bir biçimde ifade edilir, sonra ters yönde büyütülerek aynı resim elde edilmeye çalışılır. Eğitimde girdi ile çıktı arasındaki fark kayıptır ve bu kayıp en aza indirilir. Otokodlayıcılar daha çok bir görüntüde anomali olup olmadığını bulmak için kullanılır; birden fazla sınıflı segmentasyonda tek başına işi görmeyebilir. Bu yüzden segmentasyon için kodlayıcı-çözücü (encoder-decoder) ağları da incelendi: görüntü kodlayıcıda daha düşük boyutlu bir vektörle temsil edilir, çözücü bunu segmentasyon maskesi biçiminde üretir.

Hoca, U-Net modellerinin de bir otokodlayıcı yapısında olduğunu ekledi: bir tarafta kodlar, öbür tarafta çözer ve aynı seviyedeki katmanlar arasında bağlantılar vardır; standart derin öğrenmede bu şekilde kullanılır. Hoca için yeterli olan, graf sinir ağlarının segmentasyonda kullanılması ve varyantlarının karşılaştırılmasıdır; graf ile ilgili her tür segmentasyon modeli kullanılabilir.

### 5.7 SAR görüntüsünde graf tabanlı segmentasyon (ekrandan, 00:50:00)

Literatürden gösterilen şekil şu akışı veriyordu:

```text
SAR görüntüsü (süperpiksel bölgelerine ayrılmış)
  -> öznitelik çıkarıcı (feature extractor)
  -> graf yapılı veri: düğümler x1, x2, x3, x4
  -> dikkat katmanı: kenar ağırlıkları a31, a32, a34
  -> graf konvolüsyon katmanı 1
  -> graf konvolüsyon katmanı 2: z1, z2, z3, z4
  -> segmentasyon sonucu: kentsel, tarım alanı, nehir, arka plan, görüntü dışı
```

Görüntüden önce öznitelik çıkarıcıyla belli bölgeler öznitelik olarak alınıp bir graf kurulur, sonra bu graf üzerinden segmentasyon yapılır. Sunumda öznitelik çıkarıcının büyük olasılıkla bir CNN olduğu söylendi. Hoca, ilk görüntüdeki karemsi olmayan bölgelerin bir süperpiksel algoritmasıyla yapılmış ön bölütleme gibi göründüğünü, bölgelerin kendine has özelliklerinin çıkarıldığını belirtti ve bu sistemin hücre bölütlemeye uyarlanmasının çok iyi olacağını söyledi. Öznitelik çıkarıcı kullanmak ya da doğrudan pikseller arası benzerliğe göre graf kurmak, ikisi de mümkündür.

### 5.8 MoNuSeg veri seti ve çerçeve

MoNuSeg, farklı organ dokularından alınmış görüntülerde çekirdeklerin segmente edildiği bir veri setidir; dokulardan yaklaşık 1000x1000 boyutlu görüntüler alınıp etiketlenmiştir. Sunumda eğitimde 21.623, testte 7.223 değer bulunduğu söylendi; bunlar büyük olasılıkla işaretlenmiş çekirdek sayılarıdır <!-- BELİRSİZ: altyazıda iki sayı da "training" olarak geçiyor -->. Bu seti kullanan Transformer tabanlı Medical Transformer çalışması, Papers with Code'da bu sette en iyi sonuçlardan biri olarak görünmektedir; veri okuma ve ağ kurma kısımları buradan alınabilir. Çerçeve olarak PyTorch Geometric seçildi. Hoca, Medical Transformer / Vision Transformer konusunun henüz konu seçmemiş bir öğrenciye verilebileceğini de belirtti.

### 5.9 Dikkat mekanizması (ekrandan, 00:55:00)

Dikkat ağlarının seçilme nedeni şudur: segmentasyonda bir pikselin ya da çekirdeğin çevresindeki hangi piksellerle daha fazla ilişkili olduğu çok önemlidir. Öznitelik çıkarıcı kullanılsa da kullanılmasa da komşu düğümler arasındaki ilişkinin önem derecesini anlamlandırmak faydalıdır. Dikkat, iki düğüm arasındaki ilişkinin ne kadar önemli olduğunu ifade eden bir bilgiyi kenar üzerinde tutar.

Slayttaki örnek "The children play in the garden." cümlesiydi: "play" kelimesi için "children" kelimesi "the" kelimesinden daha önemlidir. Dikkat katsayısı iki düğümün dönüştürülmüş gömmelerinden hesaplanır:

$$e_{ij} = a(W h_i, W h_j)$$

Slayttaki grafta 1 numaralı düğümün 2 ve 3 numaralı komşularıyla $e_{12}$ ve $e_{13}$ katsayıları farklı büyüklükteydi. Öz dikkat (self-attention) katmanı, iki düğümün gömmelerini girdi olarak alıp ReLU ve softmax işlemlerinden geçirerek bu iki düğümün birbiriyle ne kadar ilişkili olduğunu çıktı olarak verir. Maskelenmiş dikkat değerleri (yalnız komşular için) önceki matris çarpımına eklenince her düğüm, komşularından önemli olanlardan daha fazla bilgi alır ve daha iyi sınıflandırılır. Hoca bu yaklaşımın doğru düşünülmüş olduğunu söyledi.

## 6. Histopatolojik meme tümörü sınıflandırması

Bir sunumda CNN ile meme tümörü sınıflandırması anlatıldı. Veri, cerrahi açık biyopsiyle toplanmış meme tümörü örneklerinden oluşan BreaKHis setidir. Model konvolüsyon, havuzlama, tam bağlantılı katmanlar ve çıktı katmanından oluşur; yüksek sonuç için önceden eğitilmiş modeller kullanılacak ve veri setinin bazı özelliklerinin değişmesinin etkisi incelenecektir.

Literatürden iki örnek (ekrandan, 01:10:00):

- 2018 tarihli "Deep Convolution Neural Networks for Medical Image Analysis" çalışmasında BreaKHis 400X verisinde VGG16 transfer öğrenmesiyle kullanılmış; veri artırma, ön işleme ve dengesiz veri için alt örnekleme (undersampling) uygulanmış, %98 doğruluk bildirilmiştir.
- 2017 tarihli "Breast Cancer Multi-classification from Histopathological Images with Structured Deep Learning Model" çalışmasında LeNet, AlexNet ve CSDCNN ağları ham ve artırılmış veriyle transfer öğrenmesi kapsamında denenmiş, en yüksek doğruluk %93,2 olmuştur.

Hocanın önerileri: daha güncel transfer öğrenmesi modelleri (Xception, Inception, MobileNet, NASNet) uygulanmalı; aynı biçimde sınıflandırma için bir iki veri seti daha eklenmeli. Histopatoloji görüntü sınıflandırma setleri aramayla kolayca bulunabilir. Transfer öğrenmesi makalelerinde kullanılan farklı veri setlerinden ikisi indirilip denenebilir ve makalelerin sonuçlarıyla karşılaştırılabilir.

## 7. Cilt kanseri sınıflandırması ve sözlük öğrenmesi

Bir sunumda uluslararası ISIC dermoskopi veri seti ve ona bağlı yarışma tanıtıldı; set her yıl yenilenmektedir ve kullanılan sürümde yaklaşık 2500 fotoğraf vardır. Ekrandaki örneklerde şu sınıflar görülüyordu (ekrandan, 01:15:00): vasküler lezyon, nevüs, pigmentli iyi huylu keratoz, melanom, dermatofibrom, aktinik keratoz, bazal hücreli karsinom ve skuamöz hücreli karsinom.

Sunumda melanomun kötü huylu bir cilt kanseri olduğu, diğerlerinin çoğunun iyi huylu sayılabileceği söylendi ve çok sınıflı mı yoksa melanom / melanom olmayan biçiminde mi sınıflandırma yapılması gerektiği soruldu. Hoca ikisini de istedi: melanom / melanom olmayan ikili sınıflandırma ve alt sınıfların belirlenmesi.

Yöntem olarak sözlük öğrenmesi (dictionary learning) önerildi: sınıflandırmada kullanılan güncel sözlük öğrenmesi yöntemlerine ve onunla iç içe geçmiş seyrek öğrenme (sparse learning) kavramına bakılmalı; özellikle bunların derin sürümleriyle karşılaştırılması iyi bir sonuç çıkarabilir. Hoca, histopatolojik görüntülere uygulanmış güncel bir yöntemin cilt görüntülerine uyarlanmasının, özellikle cilt görüntüsü sınıflandırmasında daha önce kullanılmamışsa, iyi bir katkı olacağını söyledi.

> **Ek bilgi (derste anlatılmadı):** Sözlük öğrenmesinde her örnek, öğrenilen bir "sözlüğün" az sayıda atomunun doğrusal birleşimi olarak, yani seyrek bir katsayı vektörüyle temsil edilir. Sınıflandırmada sınıfa özgü sözlükler öğrenilip örnek en küçük yeniden oluşturma hatasını veren sınıfa atanabilir ya da seyrek katsayılar öznitelik olarak kullanılabilir.

## 8. Akciğer ve kolon kanseri histopatolojik görüntüleri

Bir sunumda akciğer ve kolon kanseri histopatolojik görüntü seti tanıtıldı (ekrandan, 01:20:00). Histopatoloji, "doku", "hastalık" ve "inceleme" anlamlarındaki kelimelerden türemiştir ve hastalığın belirtilerini incelemek için dokuların mikroskopla incelenmesidir. Sette 25.000 görüntü ve her biri 5.000 görüntülü beş sınıf vardır:

- Akciğer iyi huylu doku
- Akciğer adenokarsinomu
- Akciğer skuamöz hücreli karsinomu
- Kolon adenokarsinomu
- Kolon iyi huylu doku

Görüntüler 768x768 piksel ve JPEG biçimindedir; özgün akciğer ve kolon doku görüntülerinden veri artırmayla 25.000'e çıkarılmıştır. Altyazıda özgün sayılar 700 akciğer ve 500 kolon görüntüsü olarak geçiyor <!-- BELİRSİZ: akciğer görüntü sayısı; setin yayımlanan açıklamasında büyük olasılıkla 750 -->.

Literatürden örnekler:

- Bir çalışmada veri %80 eğitim, %10 test, %10 doğrulama olarak ayrılmış; giriş, konvolüsyon, havuzlama, düzleştirme, tam bağlantılı (dense) ve dropout katmanlarından oluşan bir CNN Google Colab'de eğitilmiş, her model yaklaşık 45 dakikada eğitilmiştir. Bildirilen doğruluklar akciğerde eğitim %97,92, doğrulama %97,90; kolonda eğitim %96,95, doğrulama %96,61'dir (ekrandan, 01:25:00).
- İkinci çalışmada SegNet kullanılmıştır. SegNet tam bağlantılı katman yerine onun aynası gibi bir çözücü kullanan bir segmentasyon ağıdır.
- Üçüncü çalışmada önceden eğitilmiş CNN sabit bir öznitelik çıkarıcı olarak kullanılmış, yalnız son katmanın ağırlıkları güncellenmiştir; ResNet ve DenseNet ile transfer öğrenmesi yapılmıştır.
- Bir diğerinde çok girdili kapsül ağı (capsule network) kullanılmıştır.

> **Hocanın vurgusu:** SegNet bir segmentasyon ağıdır. Segmentasyon ve sınıflandırma iki farklı konudur; sınıflandırma projesinde sınıflandırma ağlarına odaklanın.

Hoca önce sınıflandırma makalelerinin daha çok okunmasını, transfer öğrenmesi yöntemleriyle başlanmasını, kodların dikkatle uygulanmasını istedi; bu kısım hızlı biterse güncel sınıflandırma yaklaşımlarının da denenebileceğini söyledi. Dersin sonunda bu setle ilgili bir soru da geldi (bkz. Örnek Sorular): akciğer ve kolon görüntüleri ayrı klasörlerde olduğu için ayrı ayrı sınıflandırılabilir; güncel yayınların bu seti nasıl kullandığına bakılıp aynı biçimde ilerlenebilir.

## 9. Kolorektal kanserde doku fenotipleme ve değerlendirme metrikleri

### 9.1 Problem ve veri

Bir sunum, transfer öğrenmeli CNN ile kolorektal kanser (CRC) histoloji görüntülerinde doku fenotiplemesiyle (tissue phenotyping) ilgiliydi. Histopatolojide biyopsi örneklerine kimyasal boyalar uygulanır; görüntülerde görülen pembe ve mor renkler bu boyamadan gelir. Sınıflar tümör, stroma, kompleks stroma, düz kas, iltihabi hücreler, debris gibi doku tipleridir. Ekrandaki karışıklık matrisinde yedi sınıf vardı: iyi huylu (benign), kompleks stroma, debris, inflamatuvar, kas, stroma ve tümör (ekrandan, 01:35:00).

### 9.2 Yöntem

Transfer öğrenmesi için NASNet-Mobile gibi ağlar MATLAB'de kullanıldı; bellek sınırı nedeniyle her sınıftan sınırlı sayıda (yaklaşık 200) örnek alındı. Ekrandaki eğitim ayarları şöyleydi (ekrandan, 01:35:00):

```matlab
options = trainingOptions('sgdm',...
    'MaxEpochs',5,'MiniBatchSize',16,...
    'Shuffle','every-epoch', ...
    'ExecutionEnvironment','GPU',...
    'InitialLearnRate',0.01, ...
    'ValidationData',augtestimds, ...
    'ValidationFrequency',10,...
    'Verbose',false, ...
    'Plots','training-progress');
```

Bu ayarlar momentumlu stokastik gradyan inişi (sgdm), 5 dönem (epoch), 16'lık mini yığın, her dönemde karıştırma, GPU üzerinde eğitim, 0,01 başlangıç öğrenme oranı ve her 10 yinelemede bir doğrulama anlamına gelir. Hoca, yerel bilgisayarın GPU belleği yetmiyorsa daha fazla örnek kullanabilmek için MATLAB Online'ın denenebileceğini söyledi. Önerdiği modeller Inception, Xception, DenseNet, ResNet ve NASNet'tir.

### 9.3 Sonuçların raporlanması

> **Hocanın vurgusu:** Sınıflandırma ve segmentasyon yapan herkes sonuçlarını bulduğunda genel doğruluk (overall accuracy), kesinlik (precision), duyarlılık (recall) ve F-ölçüsü değerlerini tablo hâlinde vermeli. Çalışma segmentasyon içeriyorsa kesişim/birleşim (intersection over union, IoU) de eklenmeli. Böylece sonuçlar kolayca değerlendirilebilir.

Bu metrikler bir sınıf için doğru pozitif (TP), yanlış pozitif (FP) ve yanlış negatif (FN) sayılarıyla şöyle tanımlanır:

$$\text{Precision} = \frac{TP}{TP+FP}, \qquad \text{Recall} = \frac{TP}{TP+FN}, \qquad F_1 = \frac{2\,\text{Precision}\cdot\text{Recall}}{\text{Precision}+\text{Recall}}$$

$$\text{IoU} = \frac{|A \cap B|}{|A \cup B|} = \frac{TP}{TP+FP+FN}, \qquad \text{Dice} = \frac{2|A \cap B|}{|A|+|B|} = \frac{2TP}{2TP+FP+FN}$$

> **Ders sonrası not:** Hoca IoU için "bu F-measure oluyor" dedi. Piksel düzeyinde F1'e eşit olan ölçü Dice katsayısıdır; IoU (Jaccard indeksi) ondan farklıdır. İkisi arasında $\text{Dice} = 2\,\text{IoU}/(1+\text{IoU})$ bağıntısı vardır; örneğin IoU = 0,5 iken Dice yaklaşık 0,667'dir.

## 10. Beyin tümörü ve meme MR segmentasyonu

### 10.1 Veri seti seçimi

Bir sunumda beyin tümörü bölgelerinin derin bölütleme yöntemleriyle tespiti hedefleniyordu; literatürde daha çok kullanıldığı için BT yerine MR veri setine geçilmişti. Beyin tümörü üzerinde başka öğrenciler de çalıştığı için hoca farklılık açısından meme kanseri MR veritabanının kullanılmasını önerdi ve paylaştığı kaynakları gösterdi (ekrandan, 01:40:00). Bu sayfada şu veri setleri paylaşılıyordu: meme kanseri MR veritabanı, dijital meme tomosentezi veritabanı, abdominal MR veritabanı ve düşük dereceli gliom işaretlemeleri. Paylaşılan kodlar arasında beyin segmentasyonu ve kafatası çıkarma, meme MR'ında tümör segmentasyonu ve meme MR'larının normalizasyonu vardı. Meme MR veri setiyle ilgili yayın 2018 tarihlidir. Sunumda beyin tümörü için BraTS setlerinin (2013, 2015, 2017, 2018 sürümleri) de bilindiği belirtildi.

### 10.2 Literatür taraması ve derleme makaleleri

Sunumda 21 çalışma üç grupta toplanmıştı: derleme (review) makaleleri, beyin tümörü segmentasyonu çalışmaları ve beyin tümörü içermeyen genel segmentasyon çalışmaları. Her çalışma için kullanılan veri seti ve model gibi noktalar çıkarılmıştı.

> **Hocanın vurgusu:** Bir alana girerken önce derleme makalelerinden başlayın. Baştan sona okumanız gerekmez; genel yaklaşımı ve taksonomileri görmeniz yeterlidir.

Hoca, derin öğrenmeyle güncel segmentasyon yöntemlerini anlatan bir derleme makalesini önerdi; büyük olasılıkla Minaee ve diğerlerinin "Image Segmentation Using Deep Learning: A Survey" çalışmasıdır <!-- BELİRSİZ: altyazıda yalnız yazarlardan birinin adı bozuk geçiyor -->.

### 10.3 Önerilen modeller

Hoca uyarlanacak segmentasyon modellerini sıraladı: U-Net, UNet++, TransUNet, Swin-UNet ve ayrıca DeepLab. Sunumdaki planda da literatürde ağırlıklı olarak U-Net tabanlı CNN'lerin ve ResNet gibi yöntemlerin kullanıldığı not edilmişti.

Sunumdaki model önerileri belgesi (ekrandan, 01:45:00) şunları içeriyordu:

- Önerilecek yöntemin U-Net tabanlı olması.
- Döndürme ve yeniden boyutlandırma dışında farklı veri artırma yöntemleri.
- Öznitelik çıkarma: veri setindeki T1/T2 bantlarındaki görüntülerden her öznitelik için ayrı bir temel öğrenici (base learner) eğitmek; görüntüleri Hough ya da Fourier dönüşümüyle farklı uzaylara aktarmak.
- Literatürde tıbbi teşhis amacıyla segmentasyonun yanında sınıflandırma da yapıldığı için iki model eğitmek.
- Performans metrikleri: Hausdorff uzaklığı, kesinlik/duyarlılık eğrisi ve F1, ROC eğrisi, mIoU, DSC, mAP, mAR.
- Topluluk (kolektif) öğrenme: birden çok temel öğrenicinin sonuçlarını birleştirmek; hangi öznitelik için hangi temel öğrenicinin kullanılacağını bir Random Forest ile seçmek; dönem (epoch) ağırlıkları arasında bir yol oluşturup bu yoldaki en başarılı noktadan devam etmek.

Hoca, Random Forest gibi klasik yöntemlerle segmentasyon yapılacaksa öznitelik çıkarılıp piksel piksel sınıflandırma yapılması gerektiğini hatırlattı. Temel öğrenicilerin kararlarının örneğe göre ağırlıklandırılarak birleştirilmesi fikrine ise "segmentasyonda topluluk yapabilmek güzel olur" dedi ve "ensemble segmentation deep learning" gibi anahtar kelimelerle araştırma yapılmasını önerdi.

## 11. Mamografi ile meme kanseri sınıflandırması (MIAS)

### 11.1 Literatür

Bir sunumda transfer öğrenmesi ve MIAS veri setiyle meme kanseri sınıflandırması anlatıldı. Literatürde kullanılan yöntemler arasında CNN ile sınıflandırma, tespit ve segmentasyon (INbreast setinde), YOLO (INbreast), Inception V3, Faster R-CNN (DDSM ve bir üniversite setinde), VGG16 ile LSTM, AlexNet ve Mask R-CNN vardı.

Meme kanserleri histolojik olarak yerinde (in situ) ve invaziv karsinomlar olarak iki gruba ayrılır. Yerinde karsinomda kötü huylu epitel hücreleri bazal membranla çevrili kanal ve asinuslar içinde sınırlı kalır; invaziv karsinomda neoplastik hücreler bazal membranı aşarak stromaya yayılır.

### 11.2 Transfer öğrenmesi ve VGG-16

Transfer öğrenmesi, bir problemi çözerken elde edilen bilginin saklanıp farklı bir probleme uygulanmasıdır: önce temel veri kümesi ve görev üzerinde bir ağ eğitilir, öğrenilen özellikler yeni bir hedef kümeye aktarılır. Görüntü verisinde ImageNet ile önceden eğitilmiş ağırlıklar yaygın biçimde kullanılır. Üç ana model ailesi anıldı: Oxford VGG, Google Inception ve Microsoft ResNet; bunların alt modelleri ve DenseNet, NASNet gibi daha yeni modeller vardır.

Ekrandaki VGG-16 slaytı (ekrandan, 01:55:00):

- Çok fazla hiperparametre yerine daha sade bir yapı kullanır.
- Sinir ağı mimarisini sadeleştirir.
- "16", parametreli 16 katmanı olduğu anlamına gelir.
- 138 milyon parametresi vardır; bu, normale göre oldukça fazladır.
- VGG-19 kadar iyi olduğundan çok kullanılır.
- Konvolüsyon katmanlarının filtre sayıları 2'nin katları olarak ilerler.

> **Ek bilgi (derste anlatılmadı):** VGG-16'da 13 konvolüsyon ve 3 tam bağlantılı katman vardır; filtre sayısı bloklar boyunca 64, 128, 256, 512 şeklinde ikiye katlanarak artar ve bütün konvolüsyonlarda 3x3 çekirdek kullanılır.

Hoca yalnız VGG-16 kullanılmamasını, Inception (V1, V2, V3), ResNet (34, 50 ve daha derin sürümler), VGG-16/19 gibi modellerin hepsinin denenmesini, ardından modelin geliştirilmesini ve ikinci bir veri setinin eklenmesini istedi.

### 11.3 Veri setleri

- Bir mamografi setinde 3103 taranmış mamogram vardır ve görüntüler iyi huylu (benign) ve kötü huylu (malignant) olarak ayrılmıştır <!-- BELİRSİZ: setin adı altyazıda bozuk (DDSM türevi olabilir) -->.
- INbreast: 410 mamogram, 115 vaka; iyi huylu ve kötü huylu olarak ayrılmıştır.
- MIAS: 322 mamogram, taranmış filmlerden oluşturulmuştur.

Hoca bu setlerin hepsinin karşılaştırma için kullanılmasını istedi.

### 11.4 MIAS'ın yapısı (ekrandan, 02:00:00)

Veri setinin açıklama dosyası sütunlar hâlinde düzenlenmiştir:

- 1. sütun: veritabanı referans numarası.
- 2. sütun: arka plan dokusunun karakteri (yağlı, yağlı-bezsel, yoğun bezsel).
- 3. sütun: mevcut anormallik sınıfı:
  - CALC: kalsifikasyon
  - CIRC: iyi tanımlanmış/sınırlı kitleler
  - SPIC: dikenli (spiküle) kitleler
  - MISC: diğer, kötü tanımlanmış kitleler
  - ARCH: mimari bozulma
  - ASYM: asimetri
  - NORM: normal
- 4. sütun: anormalliğin şiddeti (iyi huylu / kötü huylu).
- 5. ve 6. sütunlar: anormallik merkezinin görüntü koordinatları.
- 7. sütun: anormalliği çevreleyen dairenin yaklaşık yarıçapı.

Ek noktalar: liste, her çiftin tek bir hastanın sol ve sağ mamogramlarını temsil ettiği film çiftleri hâlinde düzenlenmiştir; bütün görüntüler 1024x1024 pikseldir. Kalsifikasyonlarda merkez ve yarıçap tek tek kalsifikasyonlar için değil kümeler için verilmiştir; kalsifikasyonların görüntü boyunca geniş biçimde dağıldığı durumlarda merkez ve yarıçap uygun olmadığından verilmemiştir.

Hoca bu yapıdan şu sonuçları çıkardı: sınıflandırma ikiden fazla sınıfla yapılabilir. İki aşamalı bir kurgu düşünülebilir: önce iyi huylu / kötü huylu, sonra alt sınıflar. Ayrıca anormalliğin yeri (merkez ve yarıçap) verildiği için problem bir tespit (detection) problemine de dönüştürülebilir. Bu setin kullanıldığı en güncel çalışmaların hangi sınıflandırmayı yaptığına bakılarak yol haritası netleştirilmelidir.

> **Ek bilgi (derste anlatılmadı):** MIAS'ın yaygın kullanılan açıklamasına göre 322 görüntünün büyük olasılıkla 207'si normal, 63'ü iyi huylu ve 52'si kötü huylu anormallik içerir ($63 + 52 = 115$, $322 - 115 = 207$).

## 12. Yöntem seçimi için kısa öneriler

Son sunumlardan birinde akciğer-kolon ya da kolorektal kanser setleri üzerinde güncel bir yöntem uygulanması konuşuldu. Hoca güncel yöntem seçenekleri olarak derin çekirdek öğrenmesi (deep kernel learning), yarı denetimli öğrenme (semi-supervised learning), Bayesçi derin öğrenme ve Vision Transformer'ı saydı. Derin çekirdek öğrenmesinde kaynak az bulunursa Vision Transformer'ın daha kolay bir alternatif olacağını belirtti.

Hocanın bütün gruplara genel önerileri şunlardı: literatür, yöntem ve veri seti şimdiden bir makale taslağı olarak yazılmalı; sonraki aşamada modeller değiştirilip sonuçlar alınmalı ve kodlar çalışır hâlde gösterilebilmelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:30:19): Blood Cell Images setinde 4 sınıf ve yaklaşık 12.000 görüntü varsa sınıflar dengeli midir, her sınıfta kaç görüntü vardır?

> **Cevap (derste verildi):** Dengelidir, her sınıfta yaklaşık $12000 / 4 = 3000$ görüntü vardır. Hoca bu durumda, veri ayrılmamışsa k-katlı çapraz doğrulama, ayrılmışsa eğitimin içinden bir doğrulama kümesi önerdi.

**Soru 2** (derste sözlü, 00:32:35): Derin metrik öğrenmenin standart metrik öğrenmeden farkı nedir?

> **Çözüm (derste verilmedi):** Standart metrik öğrenme genellikle sabit öznitelikler üzerinde doğrusal bir dönüşüm (örneğin Mahalanobis uzaklığındaki $M$ matrisi) öğrenir: $d_M(x,y) = \sqrt{(x-y)^T M (x-y)}$. Derin metrik öğrenme ise bir derin ağ $f_\theta$ ile ham görüntüden doğrusal olmayan bir gömme öğrenir ve uzaklığı bu gömme uzayında ölçer: $d(x,y) = \lVert f_\theta(x) - f_\theta(y) \rVert$. Öznitelik çıkarma ve metrik birlikte, triplet loss gibi kayıplarla uçtan uca eğitilir.

**Soru 3** (derste sözlü, 00:35:23): Graf sinir ağları neden kullanılır, standart CNN'den farkı ve avantajı nedir?

> **Cevap (derste verildi):** CNN sabit sayıda ve sıralı komşusu olan ızgara verisinde çalışır. Graf verisinde komşu sayısı değişkendir, sıra yoktur, veri boyuttan bağımsızdır ve permütasyon değişmezdir; eksen olmadığı için Öklid dışı uzaydadır. GNN'ler mesaj geçirmeyle bu yapıda düğüm, kenar ve graf seviyesinde öğrenme yapabilir; segmentasyonda çekirdekler ya da bölgeler arasındaki ilişkiyi açıkça modelleyebilir.

**Soru 4** (derste sözlü, 00:49:34): Gösterilen SAR segmentasyon çalışmasında öznitelik çıkarıcı olarak ne kullanılmış? Önce bölgeler mi tanımlanmış, yoksa görüntü kareler hâlinde mi bölünmüş?

> **Cevap (derste verildi):** Sunumda öznitelik çıkarıcının büyük olasılıkla bir CNN olduğu söylendi. Hoca, ilk görüntüdeki karemsi olmayan bölgelerin bir süperpiksel algoritmasıyla yapılmış ön bölütleme olduğunu, sonra bu bölgelerin kendine has özniteliklerinin çıkarıldığını yorumladı.

**Soru 5** (derste sözlü, 01:57:13): MIAS'taki 322 mamogramın bir kısmı iyi huylu ve kötü huylu olarak etiketliyse geri kalanlar nedir? Bu durumda kaç sınıf vardır?

> **Cevap (derste verildi):** Geri kalanlar normal (anormallik içermeyen) görüntülerdir; bu durumda sınıflandırma üç sınıflıdır: normal, iyi huylu, kötü huylu. Altyazıda etiketli görüntü sayısı 109 olarak geçiyor <!-- BELİRSİZ: sayı altyazıdan; yaygın açıklamada 115 -->; yaygın açıklamaya göre büyük olasılıkla $322 - (63+52) = 207$ görüntü normaldir.

**Soru 6** (derste sözlü, 02:02:27): MIAS'ta anormalliğin merkez koordinatları ve yarıçapı verilmişse problem başka nasıl kurgulanabilir?

> **Cevap (derste verildi):** Anormalliğin yeri bilindiği için problem sınıflandırmanın yanında bir tespit (detection) problemine dönüştürülebilir.

**Soru 7** (derste sözlü, 02:07:40): Akciğer ve kolon kanseri setinde sınıflandırma bütün sınıflar birlikte mi, yoksa önce kolon sonra akciğer olarak ayrı ayrı mı yapılmalı?

> **Cevap (derste verildi):** Akciğer ve kolon görüntüleri iki ayrı klasör hâlindedir; bu yüzden ayrı ayrı sınıflandırılabilir. Güncel yayınların bu seti nasıl kullandığına bakılıp sınıflandırma aynı biçimde kurgulanabilir.

## Dersin Toparlaması

Bu derste dönem projelerinin ilk ilerleme sunumları yapıldı ve tıbbi görüntü analizinde kullanılan güncel yöntemlerin geniş bir haritası çıktı. Sınıflandırma tarafında beyin MR'ı, histopatoloji (meme, akciğer-kolon, kolorektal), dermoskopi ve mamografi setleri üzerinde önce transfer öğrenmesiyle temel sonuç alınması, sonra topluluk öğrenmesi, derin metrik öğrenme, sözlük öğrenmesi ya da Vision Transformer gibi bir yöntemle üzerine çıkılması istendi. Segmentasyon tarafında graf sinir ağları (mesaj geçirme, GCN, GAT ve dikkat), süperpiksel tabanlı graf kurma, otokodlayıcı/U-Net yapıları ve U-Net ailesi modeller öne çıktı.

Hocanın bütün gruplar için ortak beklentisi şuydu: görevin (sınıflandırma, segmentasyon ya da tespit) ve sınıf yapısının netleştirilmesi, birden fazla kıyas veri setinin kullanılması, sonuçların genel doğruluk, kesinlik, duyarlılık, F-ölçüsü (segmentasyonda IoU ve Dice) ile tablo hâlinde raporlanması ve en güncel çalışmalarla karşılaştırılması.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
