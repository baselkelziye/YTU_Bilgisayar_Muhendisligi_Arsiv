# Ders 13 Genişletilmiş Notu: Öğrenci Makale Sunumları: FLAG, Az Örnekli Nesne Tespiti, MulT, SSA-GAN, MILe, AdaFace, TransGeo, SketchEdit ve Feature Graph Network

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Graflarda Çekişmeli Veri Artırma: FLAG
- 3. Az Örnekli Nesne Tespiti: Label, Verify, Correct
- 4. Çok Görevli Öğrenme Dönüştürücüsü: MulT
- 5. Metinden Görüntü Üretimi: SSA-GAN
- 6. Tek Etiketten Çok Etiketli Yinelemeli Öğrenme: MILe
- 7. Görüntü Kalitesine Uyarlanan Yüz Tanıma: AdaFace
- 8. Çapraz Görüş Coğrafi Konumlandırma: TransGeo
- 9. Maskesiz Çizim Tabanlı Yerel Görüntü Düzenleme: SketchEdit
- 10. Özellik Çizgesiyle Yaşam Boyu Graf Öğrenme
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Bu ders, bir önceki haftada başlayan öğrenci makale sunumlarının devamıdır. Dokuz öğrenci, bilgisayarla görme ve yakın alanlarda yayımlanmış birer makaleyi yaklaşık 15 dakikalık sunumlarla anlattı. Her sunumdan sonra hoca kısa yorumlar yaptı ve soru sordu. Aşağıda her sunum ayrı bir bölüm olarak, sunulduğu sırayla verilmiştir. Sayısal değerler, tablolar ve formüller mümkün olduğunca ekrandaki slaytlardan alınmıştır. Bir sunum İngilizce yapıldı; bu sunumun altyazısı büyük ölçüde bozuk olduğu için içeriği ağırlıkla slaytlardan kurulmuştur.

Hoca, sunumların değerli olduğunu düşündüğünü söyledi: bir öğrenci bir makaleyi anlamak için çaba harcayıp bunu diğerlerine anlatıyor, dolayısıyla diğer sunumları dinlemek de herkes için faydalıdır.

## 2. Graflarda Çekişmeli Veri Artırma: FLAG

İlk sunumda "Robust Optimization as Data Augmentation for Large-scale Graphs" makalesi anlatıldı. Makale, graf sinir ağlarında (GNN) aşırı uyum (overfitting) sorununu ele alır ve çözüm olarak FLAG adlı bir veri artırma yöntemi önerir. Deneyler OGB (Open Graph Benchmark) veri kümeleri üzerinde yapılmıştır.

### 2.1 Veri artırma neden gerekli?

Derin öğrenme uygulamalarında büyük ve çeşitli veri kümeleriyle çalışmak model başarımı için çok önemlidir. Veri az ya da yeterince çeşitli değilse model aşırı uyuma girer. Veri artırma (data augmentation), elimizdeki verileri çeşitli yöntemlerle değiştirerek yeni, sentetik veriler oluşturma işlemidir. Sunucu bunu el yazısı bir "6" rakamıyla örnekledi: başarılı bir modelin bu rakamı hangi biçimde yazılmış olursa olsun tanıması beklenir, ama veri kümesinde her biçim bulunmayabilir. Bu yüzden var olan örnekler değiştirilerek çeşitlilik artırılır. Görüntülerde döndürme (rotation) ve çevirme (flip), metinlerde eş anlamlı kelime ekleme, ses verilerinde de benzer dönüşümler kullanılır.

### 2.2 FLAG'in fikri

FLAG'in açılımı "Free Large-scale Adversarial Augmentation on Graphs"tır. Ekrandaki slayta göre (ekrandan, 00:10:00):

- Overfitting probleminin üstesinden gelmek için FLAG önerilmiştir.
- Mevcut literatür veri kümelerini artırmak için graf yapılarını değiştirmeye odaklanırken, FLAG graf yapıları değişmeden giriş düğümü özelliklerine çekişmeli (adversarial) pertürbasyonlar ekleyerek tamamen düğüm özellik uzayında çalışır.
- FLAG, "free" çekişmeli eğitim (free adversarial training) yöntemlerinden yararlanır.
- Çekişmeli eğitimin ana fikri, eğitilen modelin gelecekteki çekişmeli örnekleri doğru sınıflandırabilmesi için eğitim setine çekişmeli örnekler eklemektir.

Yani kenar ekleme ya da çıkarma gibi yapısal değişiklikler yapılmaz; yalnız düğümlerin öznitelik vektörlerine küçük, modeli yanıltmaya yönelik bozulmalar eklenir.

> **Ek bilgi (derste anlatılmadı):** "Free" çekişmeli eğitimde, pertürbasyonu güncellemek için hesaplanan gradyan aynı geri yayılımda model parametrelerini güncellemek için de kullanılır. Böylece çekişmeli örnek üretmenin ek maliyeti büyük ölçüde ortadan kalkar; adındaki "free" bundan gelir.

### 2.3 Avantajlar ve katkılar

Sunucu FLAG'in avantajlarını şöyle sıraladı: basittir (modele birkaç satır kod eklenerek kullanılır), geneldir (birçok GNN modeline kolayca entegre edilir), çok yönlüdür (düğüm, bağlantı ve graf düzeyindeki görevlerde çalışır) ve verimlidir (fazla maliyet gerektirmeden modeli iyileştirir). Makaleye göre bu yöntem, graf verileri için ilk genel amaçlı, özellik tabanlı veri artırma yöntemidir. Literatürde de çekişmeli eğitimin, özellikle veri seyrekse, genelleme üzerinde olumlu etkisi olduğu gösterilmiştir.

### 2.4 Deneysel sonuçlar

Deneyler büyük ölçekli OGB veri kümelerinde, herkesin erişebileceği uygulamalarla yapılmış; farklı rastgele tohumlarla 10 çalıştırmanın ortalaması ve standart sapması raporlanmıştır. FLAG; GCN, GraphSAGE, GAT ve GIN gibi temel GNN modellerine ve DeeperGCN'e uygulanmıştır. Sadelik için $M = 3$ yükselme (ascent) adımı kullanılmıştır; sunucu bu parametrenin makalede ayrıntılı açıklanmadığını belirtti.

Üç görev incelenmiştir:

- Düğüm özellik tahmini: FLAG genelde test doğruluğunu artırır. Bir veri kümesinde artış görülmemiştir; bunun sebebi veri kümesinde girdi düğüm özelliklerinin bulunmamasıdır.
- Bağlantı (link) özellik tahmini: artış daha belirgindir; sunucuya göre bir modelde yaklaşık %14'e varan artış görülmüştür.
- Graf özellik tahmini: dört veri kümesinde beş modele FLAG eklenmiş, genelde küçük ama tutarlı iyileşmeler elde edilmiştir.

Graf özellik tahmini tablosu (ekrandan, 00:20:00), seçilmiş satırlar:

| Omurga | ogbg-molhiv ROC-AUC | ogbg-molpcba AP | ogbg-ppa Acc | ogbg-code F1 |
|---|---|---|---|---|
| GCN | 76,06 | 20,20 | 68,39 | 31,63 |
| +FLAG | 76,83 | 21,16 | 68,38 | 32,09 |
| GIN-Virtual | 77,07 | 27,03 | 70,37 | 32,04 |
| +FLAG | 77,48 | 28,34 | 72,45 | 32,96 |
| DeeperGCN | 78,58 | 27,81 | 77,12 | - |
| +FLAG | 79,42 | 28,42 | 77,52 | - |

Slayttaki örnekte GIN-Virtual ile ogbg-molpcba test AP değeri 27,03'ten 28,34'e çıkar: $28{,}34 - 27{,}03 = 1{,}31$ puanlık mutlak artış (python ile doğrulandı).

Ardından FLAG, graflar için diğer veri artırma yöntemleriyle (PGD gibi) karşılaştırılmış ve en yüksek sonuç yine FLAG ile alınmıştır.

### 2.5 Ablasyon ve analizler

Makine öğrenmesinde öğrenmeyi etkileyen birçok faktör olduğu için, her bileşenin başarıma etkisini ölçmek amacıyla ablasyon çalışması yapılmıştır. İncelenen bileşenler: toplu normalleştirme ile uyum (temiz ve çekişmeli örnekler için ayrı, ikili BN kullanımı), ağırlıklı pertürbasyon, mini-batch eğitimi (maliyet ve zaman kazancı için veri kümesini bölme), dropout ile uyum ve "free" eğitim. Hepsinin FLAG'e olumlu katkı sağladığı aktarıldı.

Düğüm özelliği olmayan veri kümesindeki başarısızlık için bir çözüm de önerilmiştir: ilk düğüm özellikleri, düğüme bağlı kenarların özelliklerinin toplamı ya da ortalaması alınarak oluşturulur; toplam alındığında daha başarılı sonuç elde edilmiştir.

Sonuç olarak FLAG, daha iyi GNN genellemesi için basit ve ölçeklenebilir bir veri artırma yöntemidir, herhangi bir GNN modeline kolayca eklenebilir ve diğer graf artırma yöntemlerinden daha iyi iyileştirme sağlar.

## 3. Az Örnekli Nesne Tespiti: Label, Verify, Correct

İkinci sunumda "Label, Verify, Correct: A Simple Few Shot Object Detection Method" makalesi İngilizce anlatıldı. Altyazının büyük bölümü bozuk olduğundan bu bölüm ağırlıkla slaytlardan ve okunabilen cümlelerden kurulmuştur.

### 3.1 Nesne tespiti ve iki aşamalı dedektörler

Sunucu önce nesne tespiti ve az örnekli öğrenme (few-shot learning) hakkında genel bilgi verdi. Tek aşamalı (one-stage) ve iki aşamalı (two-stage) dedektörler vardır. Faster R-CNN iki aşamalı bir dedektördür: birinci aşamada bölge önerisi yöntemi olası nesne önerilerini, yani ilgi bölgelerini (region of interest, RoI) üretir; ikinci aşamada bu öneriler sınıflandırılır.

### 3.2 Az örnekli nesne tespiti protokolü

Slayttaki şekle göre (ekrandan, 00:30:00) protokol, temel sınıf "bisiklet", yeni sınıf "insan" ve $K = 1$ örneğiyle şöyledir:

- 1. Temel eğitim (base training): temel sınıfların bütün eğitim kutularıyla eğitim yapılır.
- 2. Az örnekli ince ayar (few-shot fine-tuning): her temel ve yeni sınıf için yalnız $K$ eğitim kutusuyla eğitim yapılır (destek kümesi).
- 3. Az örnekli değerlendirme: test görüntülerinde hem temel hem yeni sınıflar tahmin edilir ve bütün test kutularıyla değerlendirilir.

Slaytta anılan güncel yöntemler: referans ağırlıklandırmalı az örnekli tespit (FSRW), iki aşamalı ince ayar (TFA), karşıtsal gömmeli az örnekli tespit (FSCE) ve ayrıştırılmış az örnekli tespit ağı (DeFRCN).

### 3.3 Önerilen yöntem

Yöntemin adı üç adımını anlatır:

- Etiketleme (label): sözde etiketleme (pseudo-labelling) ya da aday kaynaklama ile yeni sınıflara ait örnekler eğitim görüntülerinden madenlenir.
- Doğrulama (verify): aday tespitlerin hassasiyetini artırmak için yanlış sınıf etiketli adaylar elenir.
- Düzeltme (correct): doğrulanmış adayların öznitelikleri bir regresörden geçirilerek sınırlayıcı kutular düzeltilir; bunun için R-CNN türü bir kutu regresörü kullanılır.

<!-- BELİRSİZ: doğrulama adımında kullanılan modelin ayrıntısı ve kutu düzeltmede geçen "30, 50 ve 70" değerlerinin neye karşılık geldiği altyazıda okunamıyor. -->

### 3.4 Sonuçlar

MS-COCO az örnekli tespit tablosu (ekrandan, 00:35:00), seçilmiş satırlar (nAP: yeni sınıflarda ortalama hassasiyet; 10 ve 30 atış):

| Yöntem | Omurga | nAP 10 | nAP 30 | nAP50 10 | nAP50 30 |
|---|---|---|---|---|---|
| Önerilen (temel) | ResNet-50 | 11,4 | 16,6 | 21,2 | 30,9 |
| Önerilen (sözde etiketleme) | ResNet-50 | 17,6 | 25,5 | 30,9 | 42,0 |
| DeFRCN | ResNet-101 | 18,5 | 22,6 | - | - |
| Önerilen (sözde etiketleme) | ResNet-101 | 17,8 | 24,5 | 30,9 | 41,1 |
| Önerilen (sözde etiketleme) | Swin-S | 19,0 | 26,8 | 34,1 | 45,8 |

ResNet-50 ile sözde etiketleme, temel modele göre nAP'yi 10 atışta $17{,}6 - 11{,}4 = 6{,}2$, 30 atışta $25{,}5 - 16{,}6 = 8{,}9$ puan artırır. Sunucu, ikinci veri kümesinin üç yeni sınıf bölünmesinde de önerilen yöntemin literatüre göre en iyi ya da ikinci en iyi sonucu verdiğini, etiket doğrulamanın nitel örneklerde çoğu durumda doğru çalıştığını aktardı.

## 4. Çok Görevli Öğrenme Dönüştürücüsü: MulT

Üçüncü sunumda "MulT: An End-to-End Multitask Learning Transformer" makalesi anlatıldı.

### 4.1 Amaç ve sorular

MulT'in amacı iki boyutlu, üç boyutlu ve anlamsal alanları kapsayan birden fazla görme görevini birbirine bağlayarak tek modelde öğrenmektir. Dönüştürücü yapısı görmede daha önce DETR (Detection Transformer) ve ViT (Vision Transformer) gibi modellerde kullanılmıştır, ama bunlar çok görevli değildir. ViT'te görüntü yamaları konum bilgisiyle birlikte kodlayıcıya verilir; DETR'de ileri beslemeli bir ağla nesne algılanır. MulT bunlardan farklı olarak görevler arası anlamsal ilişkileri dikkat mekanizmasıyla öğrenir.

Makale üç soruyu ele alır:

- Ortaklaşa eğitilen bir dönüştürücü, tek görevli dönüştürücülere göre başarıyı artırabilir mi?
- Görevler arası bağımlılıklar dönüştürücü tabanlı modelde kodlanabilir mi?
- Çok görevli dönüştürücü görülmemiş alanlara genellenebilir mi?

### 4.2 Mimari ve paylaşılan dikkat

Model bir kodlayıcı-kod çözücü yapısıdır. Sunucunun gösterdiği mimaride kodlayıcı (yeşil) ve kod çözücüler (mavi) U-Net mantığıyla çalışır: kodlama sırasında giderek küçülen bir temsil oluşur, sonra her görev için ayrı kod çözücü genişleyen bir yapıyla çıktıyı üretir. Sunucu, U-Net yapısının iki hafta önceki derste anlatıldığını hatırlattı.

Kodlayıcı bütün görevler için paylaşılır; aynı mimariye sahip ama her göreve özel kod çözücüler vardır. Kilit bileşen paylaşılan dikkattir (shared attention). Sıradan öz dikkatte (self-attention) sorgu ve anahtar vektörleri aynı yapının çıktısından elde edilir. Paylaşılan dikkatte ise sorgular ve anahtarlar bir önceki aşamanın çıktısından elde edilir; böylece görevler arasındaki bağımlılıklar modele taşınır. Ardından her görevde öz dikkatle kod çözme yapılır.

Ekrandaki slayta göre (ekrandan, 00:45:00):

- Çok görevli öğrenme, girdi olarak paylaşılan bir kodlayıcıdan birden fazla çıktı almayı temsil eder.
- Dönüştürücüler nesne algılama, görüntü sınıflandırma ve bölütleme gibi problemlerin çözümünde CNN'lerin yerini almıştır.
- Görevler arası bağımlılıkların öğrenilmesi: CNN yerine tasarlanan MulT sayesinde görme görevleri arasındaki bağımlılıklar öğrenilir.
- Dikkat mekanizması: önceki çok görevli öğrenme yöntemlerinde dikkat yoktur; bu MulT ile sağlanır.

MulT altı görevi birlikte öğrenir: anlamsal bölütleme, derinlik, yüzey normalleri, kenar tespiti, anahtar nokta tespiti ve yeniden gölgelendirme (reshading). Sunucu ayrıca yüksek çözünürlüklü, kaliteli görüntülerde daha sığ bir kodlayıcının yeterli olduğunu, çünkü bu görüntülerin daha kolay ayrıştırılabildiğini belirtti.

### 4.3 Temel modeller ve ilgili çalışmalar

Karşılaştırma için U-Net benzeri CNN tabanlı bir temel ve Swin Transformer tabanlı tek görevli dönüştürücü kullanılır. Swin Transformer (Shifted Window Transformer), ardışık katmanlar arasında kaydırılan pencerelerle öğrenen bir yapıdır. İlgili çalışmalar olarak Taskonomy (görevler arası transfer ilişkilerini inceleyerek birlikte ve ayrı eğitilecek görevleri belirler) ve çapraz görev tutarlılığı (cross-task consistency; ortak öğrenme için tutarlılık kısıtı koyar) anıldı.

### 4.4 Sonuçlar

Niceliksel karşılaştırmada sütunlarda test edilen görevler, satırlarda eğitimde birlikte kullanılan diğer görevler yer alır. Sunucuya göre anahtar nokta tespiti ve yüzey normalleri birlikte eğitildiğinde yüksek başarı (%91,2) elde edilmiştir. Altı görevle ortaklaşa eğitilen MulT, tek görevli Swin dönüştürücüden ve tek görevli CNN'den daha iyi sonuç verir. Altı görevli model beş görevliden, beş görevli de dört görevliden daha başarılıdır.

Yeni alanlara genelleme tablosu (ekrandan, 00:50:00), hata değerleri (düşük daha iyi):

| Alan | Görüntü sayısı | İnce ayarlı MulT | İnce ayarlı CT | İnce ayarlı TG | İnce ayarsız MulT | İnce ayarsız CT | İnce ayarsız TG |
|---|---|---|---|---|---|---|---|
| Blur (Taskonomy) | 128 | 12,6 | 17,4 | 21,9 | 27,0 | 46,2 | 55,1 |
| Blur (Taskonomy) | 16 | 17,5 | 22,2 | 26,3 | 27,0 | 46,2 | 55,1 |
| CocoDoom | 128 | 13,3 | 18,5 | 25,3 | 39,3 | 54,3 | 67,7 |
| CocoDoom | 16 | 20,9 | 27,1 | 39,9 | 39,3 | 54,3 | 67,7 |

(CT: çapraz görev tutarlılığı, TG: görev gruplama.) Hem ince ayarlı hem ince ayarsız durumda MulT'in hatası en düşüktür. Nitel sonuçlarda da ince ayarlı modeller daha iyi; kenar tespiti, bölütleme ve gölgelendirmede MulT çapraz görev yöntemlerinden daha iyi ayrım yapar. Paylaşılan dikkat, MulT'in hem diğer dönüştürücülerin hem CNN'lerin önüne geçmesinde kilit noktadır.

### 4.5 Sınırlar

MulT, CNN tabanlı modellerden başarılı olsa da sınırlı veriyle aynı başarımı veremez; çok veri gerekir. Ayrıca CNN tabanlı çok görevli modeller gibi eşleştirilmiş etiketli veri ister, denetimsiz ortamda çalışmaz.

> **Hocanın vurgusu:** Birden fazla görevi tek bir modelle çözmeye çalışmak gerçekten zor bir iştir; MulT daha başarılı sonuç veriyor, ama verinin çok olması şartıyla. "Her şey veriye dayanıyor."

## 5. Metinden Görüntü Üretimi: SSA-GAN

Dördüncü sunumda metin açıklamalarından görüntü üreten SSA-GAN (Semantic-Spatial Aware GAN) anlatıldı.

### 5.1 Problem

Metinden görüntü üretimi (text-to-image), bilgisayarla görme ile doğal dil işleme arasındaki boşluğu doldurduğu ve bir görseli tanıtmak için metin kullanmak insanların en doğal betimleme yöntemi olduğu için ilgi görmektedir. Zorluk, üretilen görüntünün verilen metinle hem bütünsel hem de bölgesel olarak anlamca tutarlı olmasıdır. Sunucunun örneğinde, bir kuş açıklamasındaki "white crown" ifadesi akla beyaz bir taç getirir, ama kuş veri kümesinde kuşun başının tepesinin beyaz olduğu anlamına gelir.

Mevcut yöntemler koşullu üretken çekişmeli ağlar (GAN) kullanır: cümle gömmesiyle gürültüden bir başlangıç görüntüsü üretilir, sonra kelime gömmeleriyle özellikler aşamalı olarak iyileştirilir. Bu yöntemler yüksek çözünürlüklü görüntü sentezinde etkilidir ama yüksek hesaplama gerektirir, eğitimleri istikrarsızdır ve önceki üreticinin kalitesi son çıktıyı belirler: erken çıktılar kötüyse sonraki üreticiler bunu düzeltemez. Bu sorunu gidermek için 2020'de tek üretici-ayırıcı çiftli bir yaklaşım tanıtılmış, bu çalışma da o çizgide ilerlemiştir.

### 5.2 Önerilen yöntem

SSA-GAN tek aşamalı bir çerçevedir; çok aşamalılara göre daha az hesaplama gerektirir, daha verimli ve istikrarlı eğitilir. Sentez sırasında yalnız cümle gömmesi kullanılır. Yeni SSA bloğu, piksel düzeyinde metne uyarlanabilir afin dönüşümlere rehberlik edecek bir anlamsal maske tahmin ederek metin ve görüntü özelliklerini daha derin birleştirir.

Mimari (ekrandan, 01:10:00):

```text
Girdi metni --> Metin kodlayıcı --> cümle öznitelikleri ----+
                                                            |
z ~ N(0,1), z in R^100 --> FC --> Yeniden şekil 4x4x512 --> SSACN blokları (x7) --> Conv --> tanh --> 256x256 RGB görüntü
                                                                                                   |
Ayırıcı: Conv --> DownBlock (x6) --> [cümle özniteliği uzamsal çoğaltılıp eklenir] --> Conv --> Conv --> L_A
```

Slayttaki açıklamaya göre SSA-GAN, metin temsillerini öğrenen bir metin kodlayıcıya, metin-görüntü birleştirmesini derinleştirmek ve çözünürlüğü iyileştirmek için 7 SSA bloğuna sahip bir üreticiye ve oluşturulan görüntünün metinle anlamca tutarlı olup olmadığını inceleyen bir ayırıcıya sahiptir. Girdi olarak bir metin açıklaması ve normal dağılımlı gürültü vektörü $z \in \mathbb{R}^{100}$ alır, $256 \times 256$ boyutunda RGB görüntü verir.

Metin kodlayıcı çift yönlü bir LSTM'dir ve gerçek görüntü-metin çiftleriyle önceden eğitilmiştir.

> **Ek bilgi (derste anlatılmadı):** Altyazıda bozuk geçen "derin dikkatli çok modlu benzerlik modeli" büyük olasılıkla DAMSM'dir (Deep Attentional Multimodal Similarity Model). AttnGAN ile tanıtılan bu model, görüntü ve metin gömmelerini aynı uzaya taşıyarak metin kodlayıcının önceden eğitiminde kullanılır.

### 5.3 SSA bloğu ve zayıf denetim

SSA bloğu, bir önceki bloktan gelen görüntü özellik haritalarını ve kodlanmış metin vektörünü alır, metin özellikleriyle daha iyi kaynaşmış görüntü özellik haritaları üretir. İçindeki zayıf denetimli maske tahmincisi, yukarı örneklenmiş görüntü özellik haritasını girdi olarak alıp bir anlamsal maske haritası tahmin eder. Maskenin her yükseklik-genişlik konumundaki değeri, metne bağlı dönüşümün o konumda ne kadar uygulanacağını belirler; yani hangi bölgelerin hâlâ metin bilgisiyle güçlendirilmesi gerektiğini gösterir. Böylece iyileştirilmiş özellik haritaları metinle anlamca daha tutarlı olur.

Maske için ayrı bir kayıp fonksiyonu yoktur; bütün ağ birlikte eğitilir ve tek denetimci ayırıcı olduğu için süreç zayıf denetimlidir. Ayırıcı, üretilen görüntüden çıkan özellikleri metin vektörüyle birleştirir ve iki evrişim katmanıyla çekişmeli kaybı hesaplar; bu, üreticiyi metinle daha tutarlı ve gerçekçi görüntüler üretmeye yönlendirir.

### 5.4 Deneyler

SSA-GAN yedi güncel GAN yöntemiyle karşılaştırılmıştır. İki veri kümesi kullanılmıştır: CUB kuş veri kümesi (eğitimde 150 tür 8.855 görüntü, testte 50 tür yaklaşık 2.900 görüntü) ve görsel sahneleri daha karmaşık olan COCO (80 bin eğitim, 40 bin test görüntüsü). Değerlendirme ölçütleri Inception Score (IS) ve Fréchet Inception Distance'tır (FID); her modelden rastgele seçilen metinlerle 30 bin görüntü üretilmiştir. Önceki çalışmalarda IS'nin COCO'da iyi çalışmadığı görüldüğü için COCO'da IS raporlanmamıştır. Önerilen yöntem çoğu durumda en iyi ya da ikinci en iyi sonucu vermiştir.

Nitel sonuçlarda (ekrandan, 01:15:00) CUB için SSA-GAN'ın metinle anlamca tutarlı, daha canlı ayrıntılı ve daha net arka planlı görüntüler ürettiği görülür. Slayttaki örnek: "Turuncu gagalı, gri tepeli ve göğüslü küçük bir kuş" metni verildiğinde SSA-GAN bütün özellikleri taşıyan bir görüntü üretir, DF-GAN'ın görüntüsünde ise gri tepe ve göğüs yoktur. Benzer biçimde "parlak kırmızı gözlü" kuş isteğini DF-GAN karşılayamamıştır. COCO'da SSA-GAN birden fazla nesne ve uygun arka planla karmaşık sahneler üretebilmiş; örneğin nehirden geçen bir fil sürüsü isteğinde DM-GAN'ın görüntüsünde sürü belirgin değilken önerilen yöntemde hem arka plan hem nesne daha iyidir.

> **Hocanın vurgusu:** "Bir resim bin kelimeye bedeldir." Bir resmi anlatmak kolay değildir; bu yüzden bu alanda veri kümesinin hazırlanması da başarının ölçülmesi de ayrıca zordur.

## 6. Tek Etiketten Çok Etiketli Yinelemeli Öğrenme: MILe

Beşinci sunumda "Multi-label Iterated Learning for Image Classification with Label Ambiguity" (MILe) makalesi anlatıldı.

### 6.1 Problem: etiket belirsizliği

Önceden eğitilmiş büyük modellerden transfer öğrenmesi birçok bilgisayarla görme görevi için gerekli hâle gelmiştir. Ancak son çalışmalar ImageNet gibi veri kümelerinin zayıf etiketlendiğini göstermiştir: birden çok nesne içeren görüntüler tek bir etiketle açıklanmıştır. Bu belirsizlik modeli tek bir tahmine yönlendirir ve verilerde birlikte görünme eğiliminde olan sınıfların bastırılmasına yol açabilir.

İlgili çalışmalarda bir grup araştırmacı ImageNet doğrulama setini yeniden etiketlemiş ve bir görüntüye atanabilecek birden çok etiketi hesaba katan ReaL adlı yeni bir doğruluk ölçütü önermiştir. Ancak veri kümeleri büyüdükçe yeniden etiketlemenin maliyeti artar; bu yüzden tek etiketli veri kümelerinden çok etiketli açıklamaları otomatik ve yinelemeli üreten bir yönteme ihtiyaç vardır.

### 6.2 Yöntem

MILe iki değişiklik getirir: softmax yerine çok etiketli ikili (sigmoid) tahmin kullanılır ve bu ikili tahminler nesiller arasında, sınırlı eğitimle iletilir. Süreç birbirini izleyen öğretmen ve öğrenci ağı nesilleriyle yürür:

- Öğretmen, tek etiketli verilerle sınırlı sayıda iterasyon eğitilir (model geliştirme); sınırlama, ikili sınıflandırıcının tek etikete aşırı uymasını önler.
- Öğretmenin sigmoid çıktıları eşiklenerek çok etiketli sözde etiketler elde edilir; aksi belirtilmedikçe eşik 0,25'tir.
- Yeni bir öğrenci bu sözde etiketlerle eğitilir (model taklidi).
- Öğrenci öğretmen olur, süreç tekrarlanır. Öğretmenin parametreleri bir sonraki yinelemede öğrencinin parametreleriyle başlatılır.

Öğretmen ve öğrenci aynı veri kümesi üzerinde eğitilir. Sunucunun örneğinde yalnız "ev" etiketli bir görüntü için model "ev" ve "araba" etiketlerini üretmiştir.

<!-- BELİRSİZ: öğretmenin olasılık maksimizasyonu formülü (C sınıf sayısı, B örnek sayısı) slaytta gösterildi, ama o ana ait kare yok; formül nota alınmadı. -->

Sunucu, sigmoidin iki sınıflı (ikili) sınıflandırmada, softmax'in çok sınıflı problemlerde kullanıldığını ve softmax'in sigmoidin bir genellemesi olduğunu hatırlattı.

### 6.3 Deneyler

Veri kümeleri ImageNet (slayta göre 14 milyondan fazla görüntülü büyük bir görsel veri tabanı; ResNet-50 bu veri kümesinde eğitilmiş 50 katmanlı bir ağdır, ekrandan, 01:25:00) ve WebVision'dır. Ölçütler doğruluk ve ReaL F1'dir.

- Nitel örnekler: MILe, insanların ReaL'de verdiği etiketlerin çoğunu bulur, hatta bazen etiketlenmemiş alternatifleri de bulur. Bir örnekte ReaL'de "laptop" ve "balta" etiketleri varken MILe bunlara ek olarak "notebook" etiketini de tahmin etmiştir.
- ResNet-50 ve ResNet-18 ile, ImageNet'in farklı oranlarıyla 100 dönem eğitilen modellerde en iyi doğruluk ve ReaL F1 MILe ile alınmıştır. Etiket kapsamında (label coverage) ise sigmoid temelli modelle başa baştır. Sunucu, bu noktanın kafasını karıştırdığını ve makalenin eleştirilerde ilginç ama çok yenilikçi bulunmadığını aktardı.
- WebVision-1000'de eğitilip WebVision ve ImageNet'te doğrulanan modellerde de en iyi sonuçlar genelde MILe ile alınmıştır.
- Eşik karşılaştırması: 0,25 eşiği 0,5'e göre daha yüksek sonuç vermiştir.

### 6.4 Sonuç

Slayttaki sonuçlara göre (ekrandan, 01:30:00) MILe tek etiketli sınıflandırma problemini çok etiketli ikili sınıflandırmaya indirger; öğretmenin çıktılarından sözde etiket üretmek için kullanılan eşik değerine bağlıdır. Yinelemeli öğrenme, zayıf etiketli verilerle eğitilen modellerin başarımını artırır, etiket belirsizliği ve gürültüyle ilgili sorunları hafifletir. Gelecekte nesne algılama, bölütleme ve çoklu örnek öğrenme gibi görevlere uygulanabileceği ve web'den toplanan büyük miktarda zayıf etiketli verinin kullanımına kapı açacağı umulmaktadır.

> **Hocanın vurgusu:** ImageNet görüntülerinde birden fazla nesne olduğu hâlde yalnız ana nesne etiketlenmiştir; MILe bu açıdan bir tür zenginleştirilmiş veri kümesi oluşturur.

## 7. Görüntü Kalitesine Uyarlanan Yüz Tanıma: AdaFace

Altıncı sunumda "AdaFace: Quality Adaptive Margin for Face Recognition" bildirisi anlatıldı. Sunucuya göre bu çalışma ArcFace'in geliştirilmiş bir hâlidir.

### 7.1 Motivasyon

Derin öğrenme yöntemleri ve büyük verileri işleyebilecek hesaplama gücü sayesinde yüz tanımada başarım çok artmıştır; özellikle CNN'ler ve onlardan esinlenen algoritmalar öne çıkmıştır. Ancak literatürde kullanılan veri kümeleri genellikle yüksek kaliteli görüntülerden oluşur; gerçek hayatta gelen görüntüler her zaman kaliteli değildir. AdaFace'in asıl katkısı, görüntü kalitesini bir parametre olarak içeren uyarlanabilir, marj tabanlı bir kayıp fonksiyonudur; hedef düşük kaliteli veri kümelerinde daha yüksek başarımdır.

### 7.2 Yüz tanıma sistemleri

Yüz tanımada amaç, yüzdeki ayırt edici noktalardan öznitelik çıkarmak ve bunlar üzerinden "eşleşme var" ya da "eşleşme yok" kararı vermektir; temelde ikili bir sınıflandırma olarak görülebilir. Öznitelik çıkarımında yer işareti (landmark) noktaları önemlidir; literatürde en çok kullanılan nokta sayısı 68'dir.

İki işlem vardır:

- Doğrulama (verification): sisteme gelen kişinin iddia ettiği kişi olup olmadığı bire bir karşılaştırmayla kontrol edilir.
- Tanımlama (identification): gelen kişi veri tabanındaki herkesle karşılaştırılır. Sunucunun örneğinde okul öğrencisi olduğunu iddia eden biri, okuldaki bütün öğrencilerin görüntüleriyle karşılaştırılır. Daha fazla görüntüye bakıldığı için daha maliyetlidir ve gecikme gibi etmenler devreye girer. Sıralama (ranking) da kullanılır: örneğin en benzer 5 kişi bulunur ve benzerlik bir eşiğin üstündeyse kabul edilir.

Genel akış:

- Görüntü sisteme gelir.
- Ön işleme: yeniden boyutlandırma, histogram çıkarma ve histogram işleme teknikleri vb.
- Öznitelik çıkarma (derin ağlarda bu adım ağın içinde otomatik yapılır).
- Sınıflandırıcı veri tabanındaki örneklerle karşılaştırır ve ikili sonuç verir: eşleşme var ya da yok.

### 7.3 Görüntü kalitesi

Slayta göre (ekrandan, 01:40:00) yüz tanımada veri tabanına kaydedilen ve doğrulama için alınan örneklerin görüntü kalitesi büyük önem taşır; kalite düşükse bazı ayırt edici öznitelikler elde edilemeyebilir ya da hatalı elde edilebilir. Görüntüler kalite bakımından tanınması kolay, zor ve imkansız olarak üç sınıfa ayrılır; birçok çalışma tanınması kolay verilerle çalışarak yüksek başarım yakalar. Yüksek kaliteli görüntüler genelde kolay ya da zor tanınır; düşük kaliteli görüntüler ise zor ya da neredeyse imkansızdır. AdaFace, tanınması imkansız görüntülere daha düşük ağırlık vererek etkilerini azaltır.

Kaliteyi etkileyen etmenler:

- Aydınlatma: görüntü çok karanlık ya da çok parlaksa öznitelikler çıkarılamayabilir; histogram eşitleme gibi ön işlemlerle düzeltme yapılabilir (sunucu, histogram eşitlemenin derste görüldüğünü hatırlattı).
- Örtme (occlusion): atkı, maske ya da güneş gözlüğü gibi nesneler öznitelikleri gizler; çok büyük bir sorundur.
- Çözünürlük, yüz ifadesi, poz.
- Gürültü: sinyal-gürültü oranı (SNR) ile tanımlanabilir.

### 7.4 Kayıp fonksiyonları

Literatürde marj tabanlı kayıplar, çapraz entropi, uyarlanabilir kayıplar ve softmax türevleri kullanılır. Kayıp fonksiyonu eğitim sürecinde parametrelerin optimizasyonunu sağlar.

- Marj tabanlı kayıplar ikili sınıflandırmaya uygundur ve yapı olarak destek vektör makinelerine benzer. Yüzden çıkarılan öznitelikler birer vektördür; vektörler arası mesafe bir eşikle karşılaştırılarak eşleşme kararı verilir. Farklı kişilere ait örneklerde vektörler arası mesafe büyüktür.
- Uyarlanabilir kayıplar genelde düşük kaliteli veri kümelerinde başarımı artırmak için kullanılır, çünkü istenen bir parametreyi ağırlıklandırmaya izin verir; bu çalışmada ağırlıklandırılan parametre görüntü kalitesidir. Aykırı değerlere karşı en dayanıklı fonksiyon olduğu da belirtilmiştir.

> **Ek bilgi (derste anlatılmadı):** ArcFace, sınıf merkezi ile öznitelik vektörü arasındaki açıya sabit bir açısal marj ekler. AdaFace bu marjı sabit tutmaz; öznitelik vektörünün normunu görüntü kalitesinin bir göstergesi olarak kullanır ve marjı her örneğin kalitesine göre değiştirir. Böylece kaliteli zor örneklere daha çok, tanınamaz örneklere daha az önem verilir.

### 7.5 Sonuçlar

Yüksek ve karışık kaliteli veri kümelerinde karşılaştırma tablosu (ekrandan, 01:45:00), seçilmiş satırlar:

| Yöntem | Eğitim verisi | LFW | AgeDB | Ortalama (yüksek kalite) | IJB-B | IJB-C |
|---|---|---|---|---|---|---|
| ArcFace (m = 0,50) | MS1MV2 | 99,83 | 98,28 | 96,78 | 94,25 | 96,03 |
| BroadFace | MS1MV2 | 99,85 | 98,38 | 97,25 | 94,97 | 96,38 |
| AdaFace (m = 0,4) | MS1MV2 | 99,82 | 98,05 | 97,19 | 95,67 | 96,89 |
| AdaFace (m = 0,4) | MS1MV3 | 99,83 | 98,17 | 97,40 | 95,84 | 97,09 |
| AdaFace (m = 0,4) | WebFace4M | 99,80 | 97,90 | 97,51 | 96,03 | 97,39 |

LFW (Labeled Faces in the Wild) çok kullanılan bir veri kümesidir; AdaFace burada 99,82 elde eder, en yüksek değer BroadFace'in 99,85'idir (fark 0,03 puan). Karışık kaliteli IJB-B ve IJB-C'de ise AdaFace her eğitim kümesinde en iyidir. Slayta göre MS1MV2 85 bin kişiye ait 3,5 milyon görüntü, MS1MV3 100 binden fazla kişiye ait 10 milyon görüntü, WebFace4M 4 bin kişiye ait 4 milyon görüntü içerir ve bu kümeler genelde yüksek kaliteli ve çeşitlidir.

Düşük kaliteli, güvenlik kamerası ya da akıllı şehir kameralarına benzer görüntülerin olduğu kümelerde tanımlama başarımı Rank-1, Rank-5 ve %1 ölçütleriyle verilmiş; en yüksek başarım yine AdaFace'te görülmüştür. Sonuç olarak AdaFace, düşük kaliteli görüntülerin ağırlıkta olduğu veri kümelerinde başarımı artırırken yüksek kaliteli kümelerde başarımdan ödün vermez.

> **Hocanın vurgusu:** Düşük kaliteli görüntülerde kimliklendirme oldukça zor bir problemdir.

## 8. Çapraz Görüş Coğrafi Konumlandırma: TransGeo

Yedinci sunumda "TransGeo: Transformer Is All You Need for Cross-view Image Geo-localization" makalesi anlatıldı.

### 8.1 Problem

Araçların şehir içinde konumunu kestirmek için kullanılan GNSS, çevredeki yapıların neden olduğu sinyal bozulmaları yüzünden iyi çalışmayabilir. Daha yüksek doğruluk için sokak düzeyindeki görüntüyü havadan (uydu) görüntüyle eşleştirerek konum belirleyen yaklaşımlar geliştirilmiştir. Slaytta SIFT tabanlı bir eşleştirme yaklaşımı ve uydu görüntüsünde nesne tespitine dayanan bir yaklaşım örnek olarak gösterildi.

### 8.2 Önceki çalışma: VIGOR

Slayta göre (ekrandan, 02:05:00) VIGOR'dan önceki çalışmalar iyi hizalanmış sokak ve havadan görsellere odaklanmıştır; bu çalışmalar gerçek ortamlar için uygun sonuç vermez. Önceki veri kümelerinde sokak görüntüsü uydu görüntüsünün tam merkezine karşılık gelir; gerçekte ise sokak görüntüsü merkezde olmayabilir. VIGOR, sokak ve havadan görsellerin iyi hizalanmadığı gerçekçi durumlar için görüntü içi kalibrasyon tekniği sunar ve uydu görüntülerini pozitif ve yarı pozitif olarak ayırır.

VIGOR'un akışı: panoramik sokak görüntüsü (sunucu, önceki yöntemlerde balık gözü/panoramik görüntüye polar dönüşüm uygulandığını belirtti) ve havadan görüntü ayrı CNN omurgalarına (ResNet benzeri) verilir; SAFA (scale-aware feature aggregation) blokları farklı ölçeklerdeki özellik haritalarını birleştirir (uzamsal farkındalıklı gömme ve öznitelik birleştirme); metrik öğrenme kaybıyla eğitilir ve bir MLP enlem ile boylam ofsetini tahmin eder.

### 8.3 Neden dönüştürücü?

CNN ve koordinat tabanlı yaklaşımlar küresel korelasyonu iyi modelleyemez. CNN'lerde ilk katmanlarda çekirdek boyutu nedeniyle yerel bilgiye odaklanılır, küresel bilgi ancak üst katmanlarda öğrenilir; bu durum CNN'lere bir tümevarımsal yanlılık (inductive bias) avantajı da sağlar. Dönüştürücülerde ise konum kodlaması (positional encoding) geometrik temsilleri öğrenebilir ve çok başlı dikkat, bütün yamalar arasındaki uzun menzilli korelasyonu modeller. Bu yüzden küresel bilgiyi çıkarmada dönüştürücü tabanlı yöntem tercih edilmiştir.

### 8.4 Yöntem

Makalenin amacı, sokak görüntüsü ile ona karşılık gelen havadan görüntünün eşleşebildiği bir gömme uzayı (embedding space) oluşturmaktır. Slayta göre (ekrandan, 02:10:00):

- Görüntüler 16x16'lık yamalara bölünür ve ayrı dönüştürücü kodlayıcılarına verilir ("An Image is Worth 16x16 Words" makalesindeki ViT temel alınmıştır). Yamalar doğrusal izdüşümden geçirilir, konum gömmesi ve sınıf belirteci eklenir. Sunucu, sınıflandırma yapılmadığı için kodda sınıf belirtecinin önemsenmediğini gözlemlediğini söyledi.
- Kodlayıcı bloğu: Katman normalleştirme → çok başlı dikkat → artık bağlantı → katman normalleştirme → MLP → artık bağlantı ($L$ kez tekrar). Çok başlı dikkat girdileri Q, K ve V olarak alır ve görüntüler arasındaki küresel ilişkiyi modeller.
- Kodlayıcı çıktısı MLP başından geçirilerek gömme elde edilir.
- Yumuşak marjlı üçlü kayıp (soft-margin triplet loss) uygulanır: benzer öğeler yakınlaştırılır, farklı öğeler uzaklaştırılır:

$$L_{triplet} = \log\left(1 + e^{\alpha(d_{pos} - d_{neg})}\right)$$

Burada $d_{pos}$ ve $d_{neg}$ sırasıyla girdinin pozitif ve negatif örnek çiftleri arasındaki L2 normalize mesafelerdir ve $\alpha$ formüldeki katsayıdır.

İki aşamalı eğitim:

- Aşama 1: sokak ve havadan görüntü kodlayıcıları üçlü kayıpla eğitilir.
- Aşama 2: ağırlıklar paylaşılır; birinci aşamadaki havadan kodlayıcının dikkat haritası kullanılarak havadan görüntü düzgün olmayan biçimde kırpılır (non-uniform crop) ve bilgi vermeyen bölgeler atılır; kalan önemli bölgeler daha yüksek çözünürlükte (yakınlaştırılarak) yeniden işlenir.

Dikkatle yönlendirilen düzgün olmayan kırpma (attention-guided non-uniform cropping) şöyle çalışır: son aşamadan alınan dikkat haritası yeniden boyutlandırılır ve ikili hâle getirilir, sonra kırpma yapılır. İsim, insanların önce önemli bölgeye bakıp sonra odaklanarak yakınlaşmasından gelir. Önemli bölgeler genelde görüntünün her yerine dağılmış olduğundan, CNN'lerde kullanılan dikdörtgen kırpma bu dağınık bölgeleri çıkarmak için yeterli değildir. Bu yaklaşım hem küresel korelasyonu hem de odaklanmış bilgiyi korur ve hesaplama maliyetini düşürür.

### 8.5 Veri kümeleri ve sonuçlar

CVUSA veri kümesinde eğitim için 35.532, test için 8.884 görüntü çifti kullanılmıştır; VIGOR veri kümesi de kullanılmıştır. Sonuç tablosu (ekrandan, 02:15:00), VIGOR aynı bölge (same-area) ayarı:

| Yöntem | R@1 | R@5 | R@10 | R@1% | Hit |
|---|---|---|---|---|---|
| Siamese-VGG | 18,69 | 43,64 | 55,36 | 97,55 | 21,90 |
| SAFA | 33,93 | 58,42 | 68,12 | 98,24 | 36,87 |
| SAFA+Mining | 38,02 | 62,87 | 71,12 | 97,63 | 41,81 |
| VIGOR | 41,07 | 65,81 | 74,05 | 98,37 | 44,71 |
| TransGeo | 61,48 | 87,54 | 91,88 | 99,56 | 73,09 |

R@k, doğru uydu görüntüsünün en yakın $k$ aday arasında bulunma oranıdır. TransGeo, VIGOR'a göre R@1'de $61{,}48 - 41{,}07 = 20{,}41$, R@5'te $87{,}54 - 65{,}81 = 21{,}73$ puan artış sağlar. Çapraz bölge (cross-area) ayarında da TransGeo öndedir (R@1 18,99, VIGOR 11,00). Metre düzeyinde konum doğruluğu grafiklerinde TransGeo'nun özellikle 15 metrenin üstündeki eşiklerde belirgin üstünlüğü görülür.

Hesaplama maliyeti (CVUSA, SAFA ile karşılaştırma):

| Yöntem | GFLOPs | GPU belleği | Toplu çıkarım süresi | R@1 |
|---|---|---|---|---|
| SAFA | 42,24 | 10,82 GB | 111 ms | 89,84 |
| TransGeo | 11,32 | 9,85 GB | 99 ms | 94,08 |

TransGeo yaklaşık 3,7 kat daha az işlem yapar, yaklaşık 1 GB daha az bellek kullanır ve daha hızlıdır.

> **Ders sonrası not:** Sunumda çıkarım süresi kazancı "10 ms" diye söylendi; tabloya göre $111 - 99 = 12$ ms'dir.

Sonuç olarak TransGeo, veri artırma ya da polar dönüşüme gerek duymayan ilk saf dönüştürücü tabanlı yaklaşımdır; havadan görüntülerde bilgi vermeyen alanları dikkatle yönlendirilen kırpmayla atarak maliyeti azaltır ve doğruluğu artırır. Sunucu GitHub'daki kodu çalıştırıp eğitim aşamasını gösterdi: kodlayıcı çıktısı her test görüntüsü için 128 boyutlu bir gömme vektörüdür; öğrenme oranı 0,03 gibi standart ViT hiper parametreleri kullanılmış, kayıp yüzeyinde yerel minimumlara takılmayı önlemek için ASAM kullanılmıştır; sunucu bunun popüler bir yaklaşım olduğunu söyledi.

## 9. Maskesiz Çizim Tabanlı Yerel Görüntü Düzenleme: SketchEdit

Sekizinci sunumda "SketchEdit: Mask-Free Local Image Manipulation with Partial Sketches" makalesi (ek materyaliyle birlikte) anlatıldı.

### 9.1 Fikir

Çalışma, fotoğraflar üzerinde elle çizim yaparak görüntüyü yerel olarak değiştirmeyi konu alır; bir tür veri doldurma olarak da düşünülebilir. Klasik yöntemlerde çizimle birlikte değiştirilecek bölgeyi gösteren bir maske de girdi olarak verilmelidir. SketchEdit'te ise yalnız kısmi bir çizim yeterlidir; maske derin öğrenmeyle tahmin edilir.

Yerel düzenlemelerde orijinal görüntünün içeriği korunmalı ve yalnız çizimin çevresindeki ilgili bölge değişmelidir. Bu yüzden:

- Bir maske tahmincisi değiştirilecek bölgeyi tahmin eder.
- Bir üreteç bu bölgedeki yeni içeriği sentezler.
- Düzenlenmiş görüntü, tahmin edilen maskeyle üretecin çıktısı orijinal görüntüye karıştırılarak elde edilir.
- Sentezlenen içeriğin orijinal görüntünün stilini korurken çizimi izlemesi için, giriş görüntüsünün değiştirilecek bölgesi bir stil kodlayıcıyla stil vektörüne kodlanır.

Sistem, stil vektörü ve çizimlerden hedef bölgeyi yeniden oluşturmayı öğrenerek öz denetimli biçimde eğitilebilir. Katkılar: yalnız kısmi çizim gerektiren maskesiz yerel görüntü düzenleme için yeni bir paradigma; bunu sağlayan mimari, veri toplama ve eğitim stratejisi; çeşitli veri kümelerinde üstünlük.

### 9.2 Veri kümeleri

Slayta göre (ekrandan, 02:25:00) model CelebHQ veri kümesi üzerinde eğitilmiştir; CelebHQ 1024x1024 boyutunda 30.000 ünlü yüzü görüntüsünden oluşur. Deneyler farklı sahnelerdeki gerçek dünya görüntülerini içeren Cityscapes, COCO-Stuff ve ADE20K üzerinde yapılmıştır. Gerçek kullanım başarımını yansıtmak için yapay örneklerin yanı sıra SketchImg ve SketchFace adlı iki test seti oluşturulmuştur: kullanıcıların çizdiği 100 doğal ve 400 yüz görüntüsü ile karşılık gelen çizimler ve değiştirilecek bölgeyi işaretleyen maskeler.

### 9.3 Eğitim verisinin üretimi

Eğitim için bozulmuş (düzenlenmiş) görüntü sürümleri üretilir. Genel görüntülerde ve yüz görüntülerinin arka planında bükme (warping) algoritması kullanılır: değiştirme alanındaki köşe noktaları rastgele kaydırılarak görüntü bozulur. Yüz bölgesinde sonucun görsel olarak geçerli olması için yer işareti yönlendirmeli sürükleme (landmark-guided dragging) ve karışım şekli yönlendirmeli sürükleme (blendshape-guided dragging) ile ifade varyasyonları üretilir. Örneklerde çizilen bir çukurla bir tepenin boyutu küçültülmüş, bir pencere değiştirilmiş, yüzlerde ağız açılıp kapatılmıştır.

Yöntem iki aşamalıdır: kullanıcı önce değiştirmek istediği bölgeyi seçip üzerine çizer, sonra değişim önceden eğitilmiş bir model ile yapılır. Sunucuya göre makalede bunun için uzamsal uyarlanabilir normalleştirme (SPADE) tabanlı bir model kullanılmıştır.

### 9.4 Sonuçlar ve sınırlar

Maske tahmin doğruluğu, kullanıcı tarafından çizilmiş gerçek (ground truth) maskelerle tahmin edilen maskeler arasında precision, recall ve mIoU ile ölçülmüştür (maske eşiği 0,5). Precision çok yüksek değildir, recall daha iyidir. Farklı çizimler çok farklı sonuçlara yol açabilir; maske ne kadar iyi tahmin edilirse sonuç o kadar doğru olur.

Sınırlar: düzenlenmiş görüntünün orijinal kenarlardan ne kadar sapabileceğini ölçmek için farklı standart sapmalarla sentetik veri dizileri oluşturulmuştur; sapma arttıkça ortalama karesel hata artar. Ayrıca yöntem bütün görüntüyü girdi olarak kullandığından değiştirilmesi gereken bölgedeki orijinal görünümü fazla koruyabilir; örneğin kaş şekli ya da dudak rengi değiştirilmek istendiğinde değişim yeterince belirgin olmayabilir.

Sunucu yazarların demosunu canlı olarak gösterdi: bir yüzde saç ve bir doğa resminde yeşillik artırıldı, düzenlenmiş bölgenin ayırt edilebilirliğinin düşük olduğu görüldü. Daha büyük boyutlu bir görüntüde ise düzenleme kötü sonuç verdi ve oynanan bölge dışında bulanıklıklar oluştu. Sunucu, demodaki görüntülerin hep 1024x1024'ten küçük olduğunu, sistemin küçük görüntülerde daha etkili olduğunu belirtti (bkz. Örnek Sorular).

Sunucuya göre yöntem düzgün çizimlerle kısıtlı veriler için, örneğin sağlık alanında, bir tür veri artırma da sağlayabilir; ama orada doğruluk büyük önem taşır. Hoca, yakın zamanda internette benzer bir demo gördüğünü anlattı: bir köpeğin burnu ile ağzı arasına iki nokta konup sürüklenerek köpeğin ağzı açılabiliyor. Bu alanda ciddi çalışmalar olduğunu belirtti.

## 10. Özellik Çizgesiyle Yaşam Boyu Graf Öğrenme

Günün son sunumunda "Lifelong Graph Learning" makalesi anlatıldı. Makale, yaşam boyu öğrenmenin graf verilerine nasıl uygulanacağı sorusunu çözer ve yeni bir graf topolojisi olarak özellik çizgesini (feature graph) önerir.

### 10.1 Graf sinir ağlarının temelleri

Sunucu, makalenin GNN'leri bilinen kabul ettiği için kendi hazırladığı arka plan slaytlarını ekledi. Çevremizdeki birçok problem graf olarak temsil edilebilir: moleküller, metinler, sosyal ağlardaki arkadaşlık ilişkileri. GNN'lerin mantığı, problemin doğasındaki graf yapısını bozmadan sinir ağını bu yapı üzerinde çalıştırmaktır.

Bir grafta düğümler (nodes), kenarlar (edges) ve her düğümün öznitelikleri (features) bulunur. Düğüm ve kenar sayıları değişebilir, kenarlar yönlü ya da yönsüz olabilir, düğümler aynı ya da farklı türde olabilir. GNN'de bir düğüm, bir sonraki iterasyonda komşu düğümlerinden gelen bilgileri toplayarak (aggregation) ve kendi eski bilgisiyle birleştirerek (update) yeni öznitelik vektörünü elde eder.

Graf evrişimi, CNN'deki evrişimin uyarlamasıdır: CNN'de 3x3'lük bir çekirdekte orta pikselin çevresindeki komşu pikseller alınıp birleştirilir; graf evrişiminde de bir düğümün komşularından bilgi toplanır. Toplama ve güncelleme fonksiyonlarının seçimine göre farklı ağlar elde edilir. Slayta göre (ekrandan, 02:45:00):

- Graf evrişim ağı (GCN), yerel komşuluklarda aşırı uyumu hafifletmiştir.
- Komşuluk özniteliklerinin önemini belirlemek için graf dikkat ağı (GAT), GCN'e dikkat mekanizması eklemiştir. GAT'te kenarların ağırlıkları vardır: bir düğümün başka bir düğüm için ne kadar önemli olduğunu gösteren dikkat katsayıları hesaplanır.
- GNN'i mini-batch'lerle eğitmek için bir örnekleme yöntemi olan GraphSAGE önerilmiştir.
- Diğerleri: GIN, JK-Net, Fast-GCN.

Graf problemleri üç türdür: birden çok graf arasında graf sınıflandırması, büyük bir grafta düğüm sınıflandırması (sosyal ağlar gibi) ve kenar tahmini.

### 10.2 Yaşam boyu öğrenme

Klasik öğrenmede eğitim verisi sabittir; eğitim biter ve model test edilir. Yaşam boyu öğrenmede (lifelong, continual ya da incremental learning) eğitim bittikten sonra da, insanın sürekli deneyim kazanması gibi, küçük yeni verilerle modelin bilgisi güncellenir. "Artımlı" (incremental) adı, öğrenmenin yeni verilerle artırılarak devam etmesinden gelir.

- Tekrar olmayan (non-rehearsal) yöntemler eski verileri saklamaz.
- Tekrar (rehearsal) yöntemleri eski verilerden örnekleri saklayıp yeni verilerle birlikte yeniden eğitime katar.

### 10.3 Özellik çizgesi (feature graph)

Slayta göre (ekrandan, 02:50:00) gerçek graflarda düğüm sayısı dinamik olarak artar, ama düğüm özniteliklerinin sayısı sabittir. Sunucunun örneğinde bir sosyal ağda her kişi bir düğümdür ve yaş, cinsiyet gibi öznitelikleri vardır; ağa katılan kişi sayısı artabilir ama öznitelik vektörünün boyutu sabittir. Bu gözlemden hareketle:

- Öznitelik → düğüm: bir düğümün her özniteliği yeni grafta bir düğüm olur.
- Düğüm → graf: özgün graftaki her düğüm ayrı bir grafa (bir örneğe) dönüşür.

Şekilde, özgün graftaki $a$ düğümü (öznitelikleri ve komşuları $b, c, d, e$ ile) özellik grafında $a_1, a_2, a_3, a_4$ düğümlerinden oluşan bir grafa dönüşür ve bu graftan $a$ için $z_a$ temsili elde edilir. Kenarlar yine kenar olarak kalır, ama her graf bir örnek hâline gelir. Sonuç olarak düğüm sınıflandırması problemi graf sınıflandırması problemine dönüşür.

Özellik grafının komşuluk matrisi, düğümün ve komşularının ilgili kanaldaki (öznitelikteki) değerleri çarpılarak $F \times F$ boyutunda kurulur ($F$ öznitelik sayısı). Düğüm sayısı artık öznitelik sayısına eşit ve sabit olduğundan hesaplama ve parametre sayısı azalır. Sunucuya göre makale, yaşam boyu öğrenmeyi özellik grafı üzerinde uygulamanın düzenli grafa göre daha kolay olduğunu savunur: düzenli grafta her örnek için düğüm, komşuları ve çıktılar ayrı ayrı tutulmalıdır, özellik grafında ise bunlar tek bir yapıda birleşir.

Özellik grafında GNN uygulamak için üç katman türü tanımlanmıştır (özellik yayın katmanı vb.); bunlar komşuluk öznitelikleri, düğümün kendi öznitelikleri ve ağırlıklar birleştirilip doğrusal olmayan bir fonksiyondan geçirilerek bir sonraki katmanı hesaplar. Gerekirse komşuluk matrisinin boyutunu küçülten bir katman da eklenir. Deneylerin çoğunda yalnız iki yayın katmanı kullanılmıştır.

<!-- BELİRSİZ: katman formülleri slaytta gösterildi ama o anlara ait kare yok ve altyazı formülleri aktarmıyor; formüller nota alınmadı. -->

### 10.4 Deneyler

Üç deney stratejisi vardır.

Birinci deney, tek ve büyük bir graftan oluşan atıf (citation) grafları Cora, Citeseer, Pubmed ve ogbn-arXiv'de düğüm sınıflandırmasıdır. Üç ayar karşılaştırılır: R (düzenli, değişiklik yok), D (veri artımlı) ve C (sınıf artımlı). Veri artımlı ayarda eklenen verinin sınıfı önemli değildir, örnekler rastgele karışık eklenir. Sınıf artımlı ayarda ise veriler sınıf sınıf gelir: önce birinci sınıfın verileri biter, sonra ikinci sınıfa geçilir.

Sonuç tablosu (ekrandan, 02:55:00), seçilmiş satırlar:

| Yöntem | Ayar | Cora | Citeseer | Pubmed | ogbn-arXiv |
|---|---|---|---|---|---|
| GAT | R | 0,877 | 0,776 | 0,872 | 0,619 |
| FGN | R | 0,887 | 0,785 | 0,884 | 0,631 |
| GAT | D | 0,857 | 0,735 | 0,847 | 0,512 |
| FGN | D | 0,870 | 0,762 | 0,872 | 0,555 |
| GAT | C | 0,833 | 0,698 | 0,833 | 0,409 |
| FGN | C | 0,853 | 0,733 | 0,857 | 0,494 |

Parametre sayıları: MLP 37.888, GCN 37.888, SAGE 37.932, GAT 38.700, APPNP 38.184, FGN 21.872. FGN üç ayarda da en iyi sonucu verirken parametre sayısını GAT'e göre yaklaşık %43 azaltır ($1 - 21.872/38.700 \approx 0{,}435$).

> **Ders sonrası not:** Sunumda diğer modellerin parametre sayısı "35 bin" diye söylendi; slayttaki tabloda 37.888 ile 38.700 arasındadır.

İkinci deney, dağıtık eylem tanımadır: beş giyilebilir sensör (kollar, bel ve ayaklar) beş veri akışı verir, her sınıf için 25 örnek alınır ve büyüyen bir graf kurulur. Yaşam boyu öğrenmede unutma oranı (forgetting rate) önemli bir ölçüttür; sunucuya göre 13 eylem durumunun hepsinde genel olarak en düşük unutma oranı FGN'dedir. Düzenli ve artımlı öğrenmede hassasiyet (precision) değerleri de verilmiştir.

Üçüncü deney, TartanAir veri kümesinde görüntü özellik eşleştirmedir (ekrandan, 03:00:00). TartanAir, iç ve dış mekân, doğal ve yapay sahneler içeren büyük bir SLAM veri kümesidir. Graf dikkat eşleştirmesi ile FGN karşılaştırılmış, piksel düzeyinde ortalama hata ölçülmüş ve FGN daha düşük hata vermiştir. Sunucu ayrıca küçük bir sol-sağ görüntü çiftinde SIFT ile özellik eşleştirme denediğini gösterdi.

### 10.5 Sonuç ve sınırlar

Makalenin en önemli katkısı, düğüm sınıflandırmasını graf sınıflandırmasına dönüştüren yeni özellik çizgesi topolojisidir; bu sayede düzenli yaşam boyu öğrenme yöntemleri graflara daha kolay uygulanır ve veri artımlı ile sınıf artımlı görevlerde uygulanabilirlik gösterilmiştir. Sınırlar: komşu sayısı değişebildiği için hesaplama maliyeti etkilenebilir; ayrıca kenar ağırlıklarının hep skaler olduğu varsayılmıştır, oysa birçok gerçek grafta kenar özellikleri vektör olabilir ve bunun için düzenleme gerekir.

> **Hocanın vurgusu:** Problemi graf tarafından çözmek ayrı bir bakış açısıdır. Buradaki başarı artışları çok çarpıcı değildir, ama parametre sayısının azalması önemlidir; süreyi kısalttığı için mutlaka bir avantaj sağlar.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:38:43): Az örnekli nesne tespiti yöntemi Faster R-CNN ile karşılaştırıldığında nasıldır? Makalede böyle bir karşılaştırma var mı?

> **Cevap (derste verilen):** Sunucu, az örnekli nesne tespitinin R-CNN'den daha hızlı olduğunu düşündüğünü, ancak makalede doğrudan böyle bir karşılaştırma bulunmadığını söyledi.

**Soru 2** (derste sözlü, 01:48:12): Düşük kaliteli görüntülerde kimliklendirme zor bir problemdir. AdaFace'te çözüm yalnız kayıp fonksiyonu mu?

> **Cevap (derste verilen):** Sunucuya göre derin öğrenme kullanılırsa, ağın kendi otomatik öznitelik çıkarımı sayesinde kayıp fonksiyonuna bu kadar bağımlı kalınmaz. AdaFace, uyarlanabilir marj tabanlı bir kaybı ArcFace ile birleştirir; sunucunun kendi görüşüne göre derin öğrenme algoritmaları burada hâlâ daha yüksek başarım verebilir, ama bu çalışma da oldukça başarılıdır.

**Soru 3** (derste sözlü, 02:18:53): TransGeo konumu daha hassas ölçmeyi sağlayacak bir iyileştirme mi sunuyor?

> **Cevap (derste verilen):** Evet. Metre düzeyindeki doğruluk grafiklerinde, özellikle 15 metrenin üstündeki eşiklerde önceki yöntemlere göre belirgin iyileşme görülür.

**Soru 4** (derste sözlü, 02:35:57): SketchEdit demosunda büyük boyutlu bir görüntüde düzenleme kötü sonuç verdi. Görüntü yeniden boyutlandırılıp küçültülerek verilirse sonuç daha iyi olur mu?

> **Cevap (derste verilen):** Sunucuya göre evet; yazarların demoda paylaştığı görüntülerin hepsi 1024x1024'ten küçüktür, denenen görüntü ise daha büyüktü. Hoca, görüntünün bir görüntü düzenleyicide küçültülerek kaydedilip yeniden denenmesini önerdi. Denemenin sonucu kayıtta yer almıyor.

## Dersin Toparlaması

Bu derste dokuz makale sunumuyla güncel bilgisayarla görme araştırmalarının farklı yüzleri görüldü. Veri ve etiket sorunları birkaç sunumun ortak temasıydı: graflarda yapıyı değiştirmeden düğüm özelliklerine çekişmeli pertürbasyon ekleyen veri artırma (FLAG), az sayıda etiketli örnekten sözde etiketleme, doğrulama ve kutu düzeltmeyle yeni sınıfları tespit etme (Label, Verify, Correct) ve tek etiketli veri kümelerinden öğretmen-öğrenci yinelemesiyle çok etiketli temsiller üretme (MILe). Hoca, görmede verinin önemini birkaç kez vurguladı.

Dönüştürücüler yine öne çıktı: görevler arası bağımlılıkları paylaşılan dikkatle öğrenen çok görevli model (MulT) ve sokak ile uydu görüntülerini ViT kodlayıcıları, üçlü kayıp ve dikkatle yönlendirilen kırpmayla eşleştiren coğrafi konumlandırma (TransGeo). Üretken modeller tarafında metinle bölgesel tutarlılığı anlamsal maskeyle sağlayan tek aşamalı SSA-GAN ve yalnız kısmi çizimle maskesiz yerel düzenleme yapan SketchEdit anlatıldı. Uygulamaya dönük iki sunum, görüntü kalitesine uyarlanan marjla düşük kaliteli yüzlerde başarımı artıran AdaFace ve düğüm sınıflandırmasını graf sınıflandırmasına çevirerek yaşam boyu öğrenmeyi kolaylaştıran ve parametre sayısını azaltan özellik çizgesi yaklaşımıydı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
