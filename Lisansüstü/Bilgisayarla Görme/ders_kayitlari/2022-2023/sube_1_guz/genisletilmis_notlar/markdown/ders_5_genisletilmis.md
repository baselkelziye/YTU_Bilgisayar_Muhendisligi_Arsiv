# Ders 5 Genişletilmiş Notu: Öğrenci Proje Sunumları: İris Tanıma, Hiperspektral Sınıflandırma, PULSE, MNIST Toplulukları ve Donut

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Daugman Algoritmasıyla İris Bölütleme
- 3. Hiperspektral Görüntülerin Yarı Denetimli Sınıflandırılması (X-GPN)
- 4. PULSE: Üretken Modelin Gizli Uzayında Arama ile Yüz İyileştirme
- 5. Basit CNN Topluluklarıyla MNIST Rakam Tanıma
- 6. Donut: OCR Kullanmadan Doküman Anlama
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Bu ders, dönem projesi kapsamında öğrencilerin seçtikleri makaleleri ve bu makalelerin kodlarını sunmalarına ayrıldı. Beş öğrenci sırayla ekranını paylaşıp sunum yaptı; hoca sunumların arasında ve sonunda sorular sordu. Hocanın sunumlar boyunca tekrar ettiği beklenti şuydu: kodun bütün satırlarını okumak yerine makaledeki temel denklemin kodda nerede ve nasıl gerçekleştirildiğini, ağın nasıl tanımlandığını ve yöntemin neden çalıştığını göstermek.

> **Hocanın vurgusu:** Bir makaleyi anlatırken önce önceki çalışmaların ne yaptığı, sonra bu çalışmanın amacı ve getirdiği yenilik açıklanmalıdır. Yöntem hazır bir modelin üzerine kuruluysa o model de anlaşılmalı ve anlatılmalıdır.

## 2. Daugman Algoritmasıyla İris Bölütleme

### 2.1 Problem ve motivasyon

İlk sunum, iris biyometrisiyle kimlik doğrulama üzerineydi. Göz bebeği gözün ortasındaki siyah bölge, iris ise onu çevreleyen renkli halkadır. İris tanıma sistemleri bu iki sınırı daire biçiminde bularak irisi görüntüden ayırır. Bu tür sistemler bazı ülkelerde bankacılıkta ve havaalanlarında pasaport kontrolünde kullanılmaya başlanmıştır; sahte pasaport kullanımını engellemeye yardım eder.

Slayttaki gerekçeler (ekrandan, 00:10:00):

- İris desenleri kişiye özgüdür.
- İris desenleri yaşla değişmez.
- Temassız bir yaklaşımdır.
- Uygulaması basit ve kolaydır.

Desenin yaşla değişmediğine örnek olarak, 12 yaşında fotoğraflanan ve 18 yıl sonra yeniden fotoğraflanan bir kişinin iris görüntülerinin bu algoritmayla karşılaştırılıp aynı kişiye ait olduğunun doğrulandığı tarihsel vaka anlatıldı.

Tarihçe (ekrandan, 00:10:00): iris tanıma sistemi ilk olarak 1987'de Flom ve Safir tarafından önerildi; 1994'te John Daugman iris analizine dayalı biyometrik kimlik sisteminin patentini aldı.

### 2.2 Algoritmanın adımları

Algoritma dört aşamadan oluşur: kamerayla görüntü alma, bölütleme, normalizasyon ve veri tabanına kayıt ile karşılaştırma. Bölütlemede önce görüntü iyileştirilir: göz bebeğine düşen ışık beyaz bir parlama oluşturur ve algoritmayı yanıltabilir, bu yüzden eşikleme ve delik doldurma (MATLAB'da `imfill` ile) uygulanır. Ardından integro-diferansiyel operatör iki kez çalıştırılır: önce göz bebeği, sonra iris sınırı için.

### 2.3 İntegro-diferansiyel operatör

Slayttaki formül (ekrandan, 00:15:00):

$$\max_{(r,\,x_0,\,y_0)} \left| G_\sigma(r) * \frac{\partial}{\partial r} \oint_{r,\,x_0,\,y_0} \frac{I(x,y)}{2\pi r}\, ds \right|$$

Hoca formülün anlamını sorduğunda birlikte şu yorum yapıldı: $(x_0,y_0)$ merkezli ve $r$ yarıçaplı bir çember boyunca görüntü parlaklığı $I(x,y)$ toplanır ve çevreye ($2\pi r$) bölünerek ortalama alınır; $ds$ çember üzerindeki yay elemanıdır. Bu ortalamanın yarıçapa göre türevi alınır, türev $G_\sigma(r)$ Gauss çekirdeğiyle konvolüsyona sokularak yumuşatılır. Mutlak değeri en büyük olan $(r,x_0,y_0)$ üçlüsü, parlaklığın en keskin değiştiği çemberdir; göz bebeği ile iris, iris ile göz akı arasındaki sınır bu şekilde bulunur. Hoca, $r$'ye göre türev alındığı için yöntemin aslında kutupsal koordinatlarda çalıştığını, $s$'nin açıya karşılık geldiğini belirtti.

Arama aralığı iris yarıçapına bağlı olarak sınırlanır (ekrandan, 00:15:00):

- $R_{min} = R_{IR}\times 0.1$
- $R_{max} = R_{IR}\times 0.8$

Slayttaki açısal çizimde açı adımı $\theta=10^\circ$ ve örnek nokta sayısı $n=36$'dır ($360/10=36$).

### 2.4 Kod

Öğrenci, aynı algoritmanın MATLAB ve Python sürümlerini yan yana karşılaştırmıştı (MATLAB'daki `find` yerine NumPy'de `np.where` gibi). Python kodunun başında yardımcı fonksiyonlar tanımlanır (ekrandan, 00:20:00):

```python
rgb2gray  = lambda x: np.dot(x[..., :3], [0.2989, 0.5870, 0.1140])
im2double = lambda im: im.astype(np.float) / np.iinfo(im.dtype).max

def irisSeg(filename, rmin, rmax, view_output=False):
    image = cv2.imread(filename, -1)
    ...
```

Ana döngüde her aday merkez $(X[j],Y[j])$ için `partialDerivative` çağrılır; en büyük bulanık türev ve onu veren yarıçap saklanır, sonra en büyük değerin bulunduğu nokta merkez seçilir (ekrandan, 00:25:00):

```python
for j in np.arange(0, N):
    max_blur, max_blur_radius, blur = partialDerivative(image, [X[j], Y[j]], rmin, ...)
    maxBlur[X[j], Y[j]] = max_blur
    maxRadius[X[j], Y[j]] = max_blur_radius

x, y = np.where(maxBlur == (maxBlur.max()).max())
```

`partialDerivative` içinde her yarıçap için çizgi integrali hesaplanıp bir diziye yazılır, `diff` ile ardışık yarıçaplar arasındaki fark (yani türev) alınır ve Gauss ile yumuşatılır.

### 2.5 Çizgi integrali neden toplamdır?

Hoca, "integral bir tür toplama olduğuna göre burada da toplama benzeri bir şey yapılması lazım" dedi. Gerçekten de çizgi integrali fonksiyonunda çember $n$ açıya bölünür (kodda $n=600$), her açıdaki noktanın koordinatı hesaplanır ve o noktadaki piksel değerleri toplanır. Toplama yalnız belirli açı aralıklarında yapılır (ekrandan, 00:30:00):

```python
for i in np.arange(_round(3 * n / 8) + 1, _round((5 * n / 8))):
    val = image[_round(x[i]), _round(y[i])]
    s += val

for i in np.arange(np.round((7 * n / 8)).astype(np.uint8) + 1, n - 1):
    val = image[_round(x[i]), _round(y[i])]
    s += val

line = (2 * s) / n
return line
```

Bunlardan önce gelen ilk döngü $1$'den $n/8$'e kadar olan açıları toplar. Hoca bu aralıkların neden seçildiğini sordu; öğrenci kesin bir açıklama veremedi, kod üstündeki yorumda örtüşme (occlusion) nedeniyle ortalamanın yalnız belirli bölgelerden alındığı yazıyordu. Hocanın yorumu, açısal bir histogram gibi belirli açı bölgelerindeki değerlerin toplandığı yönündeydi.

> **Ek bilgi (derste anlatılmadı):** Seçilen aralıklar çemberin sağ ve sol yanlarına karşılık gelir; üst ve alt kısımlar göz kapakları ve kirpiklerle örtüldüğü için büyük olasılıkla dışarıda bırakılır. $n=600$ için üç aralıkta toplam yaklaşık 297 nokta, yani yaklaşık $n/2$ nokta toplanır; bu yüzden $2s/n$ yaklaşık olarak ortalama parlaklığı verir.

Kod çalıştırıldığında göz bebeği ve iris sınırları çember olarak çizildi. Öğrenci kodun çok yavaş çalıştığını, iki iç içe döngü yerine başka bir yöntem bulunursa sürenin bir saniyenin altına düşeceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu tür iç içe piksel döngüleri NumPy'de dizi indeksleme ile vektörleştirildiğinde (tüm açılar için koordinatları tek seferde hesaplayıp `image[xs, ys].sum()` almak gibi) genellikle çok hızlanır.

## 3. Hiperspektral Görüntülerin Yarı Denetimli Sınıflandırılması (X-GPN)

### 3.1 Hiperspektral görüntüleme

Hiperspektral görüntüleme bir uzaktan algılama teknolojisidir. RGB görüntüde yalnız üç bant varken hiperspektral görüntüde çok sayıda dar bant vardır ve insan gözünün göremediği bilgiler de kaydedilir. Toprak, su, ağaç gibi her malzemenin kendine özgü bir spektral imzası vardır. Sınıflandırma, piksellerin spektral imzalarının birbirine benzerliğine göre piksel düzeyinde yapılır. Kullanım alanları: deprem sonrası hasar tespiti gibi çevresel uygulamalar, arazide askeri araç ya da tehlike tespiti, madencilik, tıpta erken teşhis.

### 3.2 Yarı denetimli öğrenme

Denetimsiz öğrenmede hiç etiket yoktur ve makinenin hangi pikselin hangi sınıfa ait olduğunu bulması zordur. Denetimli öğrenmede bütün verinin etiketli olması gerekir; hiperspektral veride etiketleme uzun ve zahmetli olduğu için bu da pek tercih edilmez. Yarı denetimli öğrenme ikisinin artı yönlerini birleştirir (ekrandan, 00:40:00): az sayıda etiketli veriyle model eğitilir, model etiketsiz verilere sözde etiket (pseudo-label) verir, sonra etiketli ve sözde etiketli verilerle model yeniden eğitilir. Slayttaki tipik yarı denetimli yöntemler: model oluşturma algoritmaları, yarı denetimli destek vektör makineleri, graf tabanlı yarı denetimli algoritmalar, kendi kendine eğitim (self-training), işbirlikçi eğitim (co-training) ve üçlü eğitim (tri-training).

### 3.3 Veri kümesi: Pavia Üniversitesi

Veri kümesi bilgi taşımayan pikseller kırpıldıktan sonra $610\times340$ pikseldir ve 103 spektral banttan oluşur. Bunu bir küp gibi düşünmek gerekir: $x$ ve $y$ boyutları $610\times340$, derinlik 103'tür. Veri 9 sınıf içerir (asfalt, ağaç vb.). <!-- BELİRSİZ: toplam etiketli örnek sayısı ve sınıf başına örnek sayıları altyazıda bozuk ("42.276", "6.671"); o anın karesi yok. Pavia Üniversitesi için yaygın verilen değerler büyük olasılıkla toplam 42 776, asfalt 6 631 ve ağaç 3 064'tür. --> Slaytta üç görüntü vardı: yanlış renkli (false color) görüntü, bütün etiketleri gösteren zemin gerçeği (ground truth) ve her sınıftan seçilen standart eğitim örnekleri. Model az sayıda eğitim örneğiyle eğitilir, doğruluk zemin gerçeğine göre ölçülür.

### 3.4 X-GPN mimarisi

Kullanılan yöntem Çapraz Ölçekli Grafik Prototip Ağı'dır (Cross-scale Graph Prototypical Network, X-GPN). Mimari şemadaki akış (ekrandan, 00:45:00):

```text
Hiperspektral görüntü
  -> Çok ölçekli komşuluk matrislerinin oluşturulması
  -> Her ölçek için (3 kol):
       G-Conv -> BatchNorm -> ReLU -> 1-D-Conv -> ReLU
  -> Ölçekler arası birleştirme (Concat, çapraz bağlantılar)
  -> Her kolda: G-Conv -> BatchNorm -> ReLU -> Dropout
  -> Self-branch Attentional Addition (öz dallı dikkatli toplama)
  -> Prototypical Layer (prototip katmanı)
  -> Sınıflandırma haritası
```

Makalede bir ile beş arasında farklı ölçek sayıları denenmiş, en iyi sonuç üç ölçekle alınmıştır. Graf konvolüsyonundan sonra batch normalization ve ReLU uygulanır; graf konvolüsyonunun yakalayamadığı bilgileri tamamlamak için ayrıca 1B konvolüsyon yapılır. Dropout aşırı öğrenmeyi önlemek için bazı bağlantıları rastgele düşürür.

Sunumda batch normalization'ın amacı "bir sonraki katmanın sonuçlarını beklemeden eğitime izin vermesi" diye açıklandı.

> **Ders sonrası not:** Öğrencinin batch normalization açıklaması doğru değil. Batch normalization her yığında katman girdilerini ortalama ve varyansa göre normalize eder; bu, eğitimi kararlı hâle getirip daha yüksek öğrenme oranlarıyla daha hızlı yakınsamaya yardım eder. Katmanların birbirini beklemesiyle ilgili değildir.

### 3.5 Parametre ayarları

Slayttaki tablo (ekrandan, 00:50:00):

| Bileşen | Parametre | Değer |
|---|---|---|
| Komşuluk matrisleri | ölçekler | $3\times3$, $5\times5$, $7\times7$ |
| Komşuluk matrisleri | $\tau$ | 0,01 |
| G-Conv | gizli birimler | 32, 16 |
| 1-D-Conv | çekirdek boyutu | $1\times3$ |
| SSBA | gizli düğümler | 10 |
| Dropout | dropout oranı | 0,2 (KSC için 0,3) |
| Optimizasyon | öğrenme oranı | 0,01 |
| Optimizasyon | epoch sayısı | 1000 |
| Prototip katmanı | $\alpha$, $\beta$ | 1, 10 |

1000 epoch'luk eğitim yaklaşık 2,5-3 saat sürmüştür. Dropout oranı 0 ile 1 arasında verilir; 1 olursa bütün bağlantılar kopar, çok büyük değerler hataya yol açar, dengeli bir değer seçilmelidir.

### 3.6 Kod

Kod, TensorFlow 1.13 sürümüne bağlı olduğu için ders sırasında çalıştırılamadı. Ağ tanımında her ölçek için iki graf konvolüsyon katmanı ve dropout kullanılır, ölçek çıktıları toplanıp softmax ile sınıf olasılıklarına çevrilir (ekrandan, 00:55:00):

```python
for i in range(num_scale):
    H = GraphConvolution(units1, support, normalization=True, activation='relu')([X_in] + G[i * support:(i + 1) * support])
    Encg = GraphConvolution(units2, support, normalization=True, activation='relu')([H] + G[i * support:(i + 1) * support])
    Encg = Dropout(0.2)(Encg)
    Y += [Encg]
...
output = Lambda(lambda x: tf.nn.softmax(x[0] + x[1] + x[2]))(Y)
```

Graf konvolüsyon katmanı Keras üzerine yazılmış özel bir katmandır; dropout ve diğer katmanlar Keras'tan gelir. Öğrenci veri hazırlığı için her sınıftan rastgele belirli sayıda (örneğin 25) etiketli piksel seçen bir kod yazmıştı; seçilen pikseller eğitim kümesini, kalanlar test kümesini oluşturur, ikisinin birleşimi zemin gerçeğidir.

## 4. PULSE: Üretken Modelin Gizli Uzayında Arama ile Yüz İyileştirme

### 4.1 Motivasyon

Üçüncü sunumun konusu 2020'de yayımlanan "PULSE: Self-Supervised Photo Upsampling via Latent Space Exploration of Generative Models" makalesiydi. Tıp, askeri uygulamalar, uzay bilimi ve film sektöründe donanım ya da fiziksel koşullar nedeniyle her zaman yüksek çözünürlüklü görüntü elde edilemez. Düşük çözünürlüklü görüntüyü yazılımla yüksek çözünürlüğe çıkarmak donanım maliyetini azaltabilir.

### 4.2 Klasik yöntemlerin sorunu

Klasik denetimli CNN süper çözünürlük yöntemleri, piksel piksel ortalama hatayı küçülterek düşük çözünürlükten yüksek çözünürlüğe gider. Bunun sonucu bulanıklıktır: keskinlik ve netlik kaybolur, çünkü başlangıç noktası düşük çözünürlüklü görüntüdür.

PULSE bunu tersine çevirir: yüksek çözünürlüklü görüntülerden yola çıkar ve hangisinin küçültüldüğünde verilen düşük çözünürlüklü görüntüye benzediğini arar. Böylece makul çözümler arasında gerçekçi ve keskin bir görüntü bulmayı hedefler.

### 4.3 GAN ve StyleGAN

Slayttaki şema (ekrandan, 01:05:00): gizli rastgele değişken üretece (generator) girer, üreteç sahte örnekler üretir; gerçek veri örnekleri ve sahte örnekler ayırt ediciye (discriminator) verilir; ayırt edicinin doğru karar verip vermediğine göre ince ayar eğitimi yapılır. Eğitim ilerledikçe ayırt edici gerçek ile sahteyi ayıramaz hâle gelir; bu noktada üreteç gerçek veri dağılımına istatistiksel olarak en yakın verileri üretebilir. GAN 2014'te önerilmiştir. Projede NVIDIA'nın 2018'de önerdiği StyleGAN'ın önceden eğitilmiş modeli kullanılır; model yaklaşık 30 000 yüksek çözünürlüklü yüz görüntüsünden oluşan bir veri kümesiyle (CelebA-HQ) eğitilmiştir.

### 4.4 Yöntem akışı

- Yüz tespiti ve hizalama (`align_face`): girdi görüntüsünde yüz çerçevesi bulunur.
- Çözünürlük düşürme: varsayılan faktör 32, 64 de olabilir.
- PULSE optimizasyonu: önceden eğitilmiş StyleGAN'ın gizli uzayında, küçültülmüş çıktısı girdiye benzeyen görüntü aranır.
- Kayıp: üretilen görüntü ile referans arasındaki farkın karesinin ortalaması (L2) ve mutlak değerinin ortalaması (L1).

Demoda öğrenci yüksek çözünürlüklü bir fotoğraf yükledi. Hoca, yöntemin düşük çözünürlükten yüksek çözünürlüğe gittiğini, neden yüksek çözünürlüklü bir görüntü verildiğini sordu; öğrenci, kodun girdiyi önce kendisinin küçülttüğünü, modelin asıl girdisinin bu küçültülmüş görüntü olduğunu açıkladı. Çıktıda birbirine benzeyen ama farklı beş yüksek çözünürlüklü yüz üretildi.

Hoca yöntemi şöyle yorumladı: model on binlerce yüzle eğitildiği için "hafızasında" çok sayıda yüz bilgisi vardır; PULSE piksellere değil bu bilgiye bakar ve gizli uzayda düşük çözünürlüklü görüntüye uyan yüzleri bulur, yüzler arasında bir tür interpolasyon yapar.

### 4.5 Kod

Kodda sentez ağı ve eşleme ağı önceden eğitilmiş ağırlıklarla indirilir, ağırlıklar dondurulur ve LeakyReLU kullanılır (ekrandan, 01:15:00):

```python
self.synthesis = G_synthesis().cuda()
...
for param in self.synthesis.parameters():
    param.requires_grad = False

self.lrelu = torch.nn.LeakyReLU(negative_slope=0.2)
...
latent = torch.randn((1000000, 512), dtype=torch.float32, device="cuda")
```

Birlikte kod incelenirken şu adımlar görüldü: rastgele gizli tensörler ve gürültü tensörleri üretilir, bir optimizasyon algoritması (SGD, Adam vb.) ve öğrenme oranı planı kurulur, her adımda görüntü üretilip kayıp hesaplanır, en küçük kayıplı görüntü saklanır (ekrandan, 01:20:00):

```python
gen_im = (self.synthesis(latent_in, noise) + 1) / 2
loss, loss_dict = loss_builder(latent_in, gen_im)
if (loss < min_loss):
    min_loss = loss
    best_im = gen_im.clone()
```

> **Hocanın vurgusu:** Bu makale StyleGAN bilinmeden anlaşılamaz. StyleGAN'ın gizli uzayında arama yapmak yüzlerle ilgili pek çok işlemde kullanılır; çünkü bu gizli uzay on binlerce yüzün bilgisini taşır ve yeni yüzler üretmeye izin verir.

### 4.6 Değerlendirme

Slayttaki değerlendirme maddeleri (ekrandan, 01:10:00):

- PULSE herhangi bir eğitim yapmaz; önceden eğitilmiş GAN'ı kullanır.
- Yüz tanıma için uygun değildir: üretilen yüzler gerçek bir kişiyi değil, GAN'ın ürettiği gerçekçi yüzleri temsil eder.
- Yan pozlarda çalışmaz; yüz karşıdan görünmelidir.
- Gürültüye karşı dayanıklıdır: Gauss gürültüsü (std=25 ve 50), hareket bulanıklığı (l=100) ve tuz-biber gürültüsü (d=0.05) eklenmiş düşük çözünürlüklü girdilerden de keskin yüzler üretebilir.

Yöntem eğitim verisi değiştirilirse yüz dışındaki alanlarda (tıp, savunma vb.) da kullanılabilir.

## 5. Basit CNN Topluluklarıyla MNIST Rakam Tanıma

### 5.1 Problem

Dördüncü sunum, basit CNN modellerinin topluluklarıyla MNIST rakam tanımada çok yüksek doğruluk elde edilebileceğini gösteren bir makale üzerineydi. MNIST $28\times28$ boyutlu el yazısı rakamlardan oluşur (ekrandan, 01:40:00). SVM, k-NN, rastgele orman gibi basit yöntemlerle yüzde 90-97'ye kolayca ulaşılır; yüzde 98-99 bir eşiktir ve modelleri karmaşıklaştırmadan bu eşiği aşmak zordur. Makalenin hedefi 10 000 test görüntüsünde 100'den az hata yapmaktı.

### 5.2 Topluluk (ensemble) modelleri

Topluluk modeli birden çok modelin bir arada kullanılmasıdır. Homojen toplulukta aynı model (aynı ya da farklı parametrelerle), heterojen toplulukta farklı modeller kullanılır. Makalede üç model (M3, M5, M7) tek başına, homojen toplulukta ve heterojen toplulukta denenmiştir. Ortak özellikleri: dropout yok, havuzlama (pooling) yok, her konvolüsyondan sonra batch normalization var. Veri artırma olarak görüntülerin bir kısmına rastgele döndürme ve öteleme uygulanmıştır. Eğitim 50 ile 150 epoch arasında sürmüştür; tek model olarak en iyi sonuç M3 ile yüzde 99,82'dir.

### 5.3 Heterojen topluluk sonuçları ve güven aralığı

Slayttaki tablo (ekrandan, 01:45:00):

| Yapılandırma | %95 güven aralığı | En iyi doğruluk |
|---|---|---|
| M3 + M3 + M3 | $99.7901 \pm 0.0014$ | 99,86 |
| M5 + M5 + M5 | $99.7925 \pm 0.0014$ | 99,86 |
| M7 + M7 + M7 | $99.7874 \pm 0.0014$ | 99,85 |
| M3 + M5 + M7 | $99.8014 \pm 0.0015$ | 99,87 |

Hoca bu tabloda iki konuya dikkat çekti. Birincisi, en iyi yapılandırma ile diğerleri arasındaki farkın çok küçük olmasıdır: yüzde birin yüzde biri mertebesinde, yani on binde bir civarında bir iyileşmeden söz edilmektedir. Hoca böyle bir sonucun şüpheyle karşılanması gerektiğini, algoritmalar yeniden çalıştırıldığında başka bir yapılandırmanın daha iyi çıkabileceğini söyledi.

İkincisi, güven aralığının ne anlama geldiğidir. Öğrenci önce bunu sınıflandırıcının çıktı olasılığının yüzde 95'in üstünde olması diye yorumladı. Hoca bunun doğru olmadığını gösterdi:

- Verilen: M3+M5+M7 için $99.8014 \pm 0.0015$, en iyi doğruluk 99,87.
- İşlem: aralığın alt ve üst sınırları $99.8014 - 0.0015 = 99.7999$ ve $99.8014 + 0.0015 = 99.8029$.
- Sonuç: 99,87 bu aralığın içinde değildir. Dolayısıyla aralık tek bir denemenin değil, çok sayıda tekrarlı denemenin ortalama doğruluğunun güven aralığıdır. Ortalama doğruluk yaklaşık 99,80'dir; 99,87 denemelerden birinde elde edilmiş en iyi sonuçtur.

Fark büyüklüğü için (ara adım eklendi): M3+M5+M7 ile M5+M5+M5 ortalamaları arasındaki fark $99.8014 - 99.7925 = 0.0089$ yüzde puandır; bu, 10 000 test görüntüsünde ortalama yaklaşık 0,9 görüntülük farka karşılık gelir.

> **Hocanın vurgusu:** Güven aralığı (confidence interval) hesapları istatistik kitaplarında anlatılır. Çok küçük doğruluk farkları rapor edilirken bu farkın istatistiksel olarak anlamlı olup olmadığına bakılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Ortalama için %95 güven aralığı genellikle $\bar{x} \pm 1.96\, s/\sqrt{N}$ ile hesaplanır; burada $s$ denemelerin standart sapması, $N$ deneme sayısıdır. Deneme sayısı büyüdükçe aralık daralır; bu yüzden tek denemelerin dağılımı geniş olsa bile ortalamanın aralığı çok dar çıkabilir.

### 5.4 Topluluk toplulukları ve ablasyon deneyleri

Topluluk topluluklarında (ensemble of ensembles) üçlü toplulukların on tanesi birleştirilmiş; en iyi denemede 10 000 test görüntüsünden yalnız 9'u yanlış sınıflandırılmıştır (yüzde 99,91). Ayrıca:

- Havuzlama: havuzlama kullanan başka modellerle karşılaştırılarak havuzlamasız modellerin daha iyi sonuç verdiği gösterilmiştir. Öğrenci, karşılaştırmanın aynı modele havuzlama eklenerek değil farklı modellerle yapıldığını not etti.
- Batch normalization: her katmandan sonra kullanmak, yalnız son katmanda kullanmaktan ve hiç kullanmamaktan daha iyidir.
- Veri artırma: $28\times28$ gibi küçük görüntülerde yumuşatma ya da gürültü görüntüyü tamamen değiştirebileceği için yalnız basit döndürme ve öteleme kullanılmıştır; ikisinin birlikte kullanımı en iyi sonucu vermiştir.

Sonuç slaytındaki iki ana mesaj topluluğun önemi ve derin öğrenmede deneyselliktir (ekrandan, 01:55:00): sonuçlar çok sayıda tekrarlı eğitimle bulunmuştur ve küçük modellerin birleşimi çok etkili olabilir.

### 5.5 Kod

Modellerde her konvolüsyondan sonra batch normalization vardır, kanal sayısı katman katman 16'nın katları olarak artar ve son katmandan sonra düzleştirme ile doğrusal katmana geçilir. Hoca `get_logits` metodunu sordu; bunun PyTorch'un değil yazarların kendi tanımladığı, `forward` içinde kullanılan ve katmanları sırayla birbirine bağlayan bir yardımcı metot olduğu görüldü. Çıkışta log-softmax kullanılır.

Veri kümesi sınıfı (ekrandan, 02:00:00):

```python
def __len__(self):
    return len(self.x_data)

def __getitem__(self, idx):
    x = Image.fromarray(self.x_data[idx].reshape(28, 28))
    y = torch.tensor(np.array(self.y_data[idx]))
    if self.transform:
        x = self.transform(x)
    x = transforms.ToTensor()(np.array(x)/255)
    return x, y
```

`__len__` veri kümesindeki toplam örnek sayısını, `__getitem__` verilen indeksteki örneği döndürür. Eğitimde en fazla 20 derecelik rastgele döndürme uygulanır, yığın boyutu 120'dir; 60 000 eğitim görüntüsü için bu her epoch'ta 500 yığın demektir (ara adım eklendi). Her yığında gradyanlar sıfırlanır, çıktı ve kayıp hesaplanır, geri yayılım ve optimizer adımı yapılır.

Test aşaması (ekrandan, 02:05:00):

```python
train_loss /= len(train_loader.dataset)
...
model.eval()
with torch.no_grad():
    for data, target in test_loader:
        output = model(data)
        test_loss += F.nll_loss(output, target, reduction='sum').item()
        pred = output.argmax(dim=1, keepdim=True)
        correct += pred.eq(target.view_as(pred)).sum().item()
    if (max_correct < correct):
        torch.save(model.state_dict(), MODEL_FILE)
        max_correct = correct
```

Hoca eğitim kaybının neden veri kümesi boyutuna bölündüğünü sordu. Kayıp her yığında üzerine eklenerek epoch boyunca birikir; epoch sonunda toplam, veri kümesi boyutuna bölünerek kümülatif kayıp yerine örnek başına ortalama kayıp elde edilir. `torch.no_grad()` test sırasında gradyan hesaplanmamasını sağlar. En çok doğru tahmini yapan model dosyaya kaydedilir.

## 6. Donut: OCR Kullanmadan Doküman Anlama

### 6.1 Klasik görsel doküman anlama

Son sunum, Ekim 2022'de ECCV'de sunulan "OCR-free Document Understanding Transformer" (Donut) makalesi üzerineydi. Görsel doküman anlamada amaç doküman görüntüsünden anlamlı bilgi çıkarmaktır: doküman sınıflandırma ya da dokümanı tamamen ayrıştırıp içindeki bütün bilgileri almak. Klasik yöntemde önce metin bölgeleri algılanır (detection), sonra tanınır (recognition); bu iki adıma birlikte OCR denir (ekrandan, 02:10:00). Ardından hazır bir OCR motorunun çıktısı bir dönüştürücü (transformer) omurgasıyla ayrıştırılır ve yapılandırılmış sonuç elde edilir.

Klasik yöntemin dezavantajları:

- Yüksek hesaplama maliyeti.
- OCR'ın dile ve doküman tipine göre esnek olmaması.
- El yazısı dokümanlarda hatalı sonuçlar.
- OCR hatalarının sonraki adımlara yayılması.

### 6.2 Donut modeli

Donut, bütün süreci kapsayan uçtan uca bir modeldir. Görüntü bir dönüştürücü kodlayıcıya (Swin Transformer) girer, kod çözücü (BART) çıktıyı bir belirteç dizisi olarak üretir ve bu dizi istenen formatta JSON'a çevrilir. Ön eğitimde model, dokümandaki metni sol üstten sağ alta doğru okumayı öğrenir (ekrandan, 02:20:00). Farklı diller ve doküman türleri için yeterli eğitim verisi toplamak zor olduğundan yazarlar bir sentetik doküman üreteci (SynthDoG) geliştirmiştir; üretilen dokümanların metni bilindiği için doğruluk kolayca ölçülebilir. Kayıp fonksiyonu çapraz entropidir.

Hoca kod çözücünün nasıl çalıştığını şöyle açıkladı: ayrıştırma bir başlangıç belirteciyle başlar; model önce bir alan belirtecini (örneğin ürün) üretir, bu belirteç tekrar girdi olarak verilir ve sıradaki belirteç (örneğin ad, sonra değer) üretilir. Bu, RNN ve LSTM gibi ağlarla metin üretimine benzer: ağa bir harf verilir, sıradaki harfi üretir, üretilen harf tekrar verilir ve bu şekilde uzun bir metin oluşturulabilir. Çıktı dizisi XML benzeri etiketli bir yapıda olduğu için JSON'a çevirmek kolaydır.

### 6.3 Deneyler

Makalede el yazısı formlar, fişler, kartvizitler gibi farklı aşağı akış veri kümelerinde sınıflandırma ve ayrıştırma denenmiş; Donut'ın genel amaçlı OCR motorlarını kullanan yöntemlerden hem daha doğru hem daha hızlı olduğu bildirilmiştir. Bir el yazısı örneğinde OCR tabanlı yöntem bir adı ve telefon numarasındaki bir rakamı yanlış okurken Donut doğru okumuştur. Eğitim verisindeki fişlerde kişisel bilgi içeren adres gibi alanlar bulanıklaştırılmıştır.

### 6.4 Demo

Demoda Gradio arayüzüyle bir market fişi modele verildi. Model ürün adlarını ve fiyatlarını iç içe bir JSON yapısına yerleştirdi; ancak fiş tarihini ad, fiş numarasını fiyat alanı olarak etiketledi ve bazı satırları atladı. Türkçeye özgü "Ç" harfini eğitim verisinde görmediği için okuyamadığı, bu harfle başlayan satırları atlayıp yanlış yazdığı görüldü. Hoca iç içe yapının, modelin dokümanın yapısını (bir öğenin içinde hangi alanlar olduğunu) çıkarmaya çalışmasından kaynaklandığını söyledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:51-00:20:44): Daugman'ın integro-diferansiyel operatöründe ne hesaplanmaktadır? $ds$ neye göre integral alındığını gösterir?

> **Cevap:** $(x_0,y_0)$ merkezli, $r$ yarıçaplı çember boyunca normalize edilmiş parlaklık integrali alınır, bu integralin $r$'ye göre türevi Gauss ile yumuşatılır ve mutlak değeri en büyük olan çember seçilir. Hoca, $r$'ye göre türev alındığı için yöntemin kutupsal koordinatlarda düşünüldüğünü, $s$'nin çember üzerindeki açıya karşılık geldiğini söyledi.

**Soru 2** (derste sözlü, 00:26:10 ve 00:29:40): Kodda çizgi integrali nasıl gerçekleştirilmiştir ve toplama neden yalnız belirli açı aralıklarında yapılmaktadır?

> **Cevap:** Ayrık görüntüde integral toplamaya karşılık gelir; çember üzerindeki noktaların piksel değerleri toplanır. Toplama $1..n/8$, $3n/8..5n/8$ ve $7n/8..n$ aralıklarında yapılır ve $2s/n$ ile ortalamaya çevrilir. Kod yorumuna göre neden örtüşmedir.

> **Çözüm (derste verilmedi):** Bu aralıklar çemberin sağ ve sol yanlarına denk gelir; göz kapakları ve kirpikler üst ve alt bölgeleri örttüğü için büyük olasılıkla bu bölgeler dışarıda bırakılır. $n=600$ için toplam yaklaşık 297 nokta toplanır ($\approx n/2$), bu yüzden $2s/n$ ortalama parlaklığa yaklaşır.

**Soru 3** (derste sözlü, 01:10:59-01:11:23): PULSE düşük çözünürlüklü bir görüntüden yüksek çözünürlüklü görüntü elde ediyorsa demoda neden yüksek çözünürlüklü bir fotoğraf yüklenmektedir?

> **Cevap:** Kod girdiyi önce yüz tespiti ve hizalamadan geçirip kendisi küçültür (faktör 32 ya da 64). Modelin asıl girdisi bu düşük çözünürlüklü görüntüdür; PULSE daha sonra GAN'ın gizli uzayında, küçültüldüğünde bu görüntüye benzeyen yüksek çözünürlüklü yüzleri arar.

**Soru 4** (ekrandan, 01:45:00; derste sözlü, 01:44:37-01:50:48): M3+M5+M7 yapılandırması için %95 güven aralığı $99.8014 \pm 0.0015$, en iyi doğruluk 99,87 olarak verilmiştir. En iyi doğruluk bu aralığın içinde midir? Güven aralığı neyi ifade etmektedir?

> **Cevap:** Aralık $[99.7999,\ 99.8029]$'dur; 99,87 bu aralığın dışındadır. Bu yüzden aralık tek bir denemeyi değil, tekrarlı denemelerin ortalama doğruluğunu gösterir; ortalama yaklaşık 99,80, 99,87 ise denemelerden birinde elde edilen en iyi değerdir. Hoca, yapılandırmalar arasındaki on binde bir mertebesindeki farkın tek başına güçlü bir kanıt sayılmaması gerektiğini de vurguladı.

**Soru 5** (derste sözlü, 02:03:48-02:04:43): Eğitim döngüsünde `train_loss` neden `len(train_loader.dataset)` değerine bölünmektedir?

> **Cevap:** Kayıp her yığında üzerine eklenerek epoch boyunca birikir ve sıfırlanmaz. Epoch sonunda toplam, veri kümesindeki örnek sayısına bölünerek kümülatif kayıp yerine örnek başına ortalama kayıp elde edilir.

**Soru 6** (derste sözlü, 02:19:08-02:19:33): Donut'ta hangi kısımlar hazır alınmıştır?

> **Cevap:** Kodlayıcı olarak Swin Transformer, kod çözücü olarak BART kullanılmıştır; ayrıntıları makalenin ekinde verilmiştir.

## Dersin Toparlaması

Bu derste beş öğrenci sunumu üzerinden bilgisayarla görmenin farklı alanları görüldü. İris bölütlemede klasik bir yöntem olan Daugman'ın integro-diferansiyel operatörü, çember boyunca alınan ortalama parlaklığın yarıçapa göre türevinin en büyük olduğu yeri arıyordu; ayrık görüntüde bu integralin piksel toplamıyla gerçekleştirildiği görüldü. Hiperspektral sınıflandırmada az etiketli veriyle çalışmak için yarı denetimli öğrenme ve çok ölçekli graf konvolüsyon ağı (X-GPN) incelendi. PULSE, önceden eğitilmiş bir GAN'ın gizli uzayında arama yaparak bulanık olmayan yüksek çözünürlüklü yüzler üretiyordu. MNIST sunumunda basit CNN'lerin topluluklarıyla çok yüksek doğruluk elde edilebileceği görüldü; hoca sonuçlar arasındaki çok küçük farkların güven aralıklarıyla değerlendirilmesi gerektiğini vurguladı. Donut ise OCR'ı tamamen ortadan kaldırarak doküman görüntüsünden doğrudan yapılandırılmış çıktı üreten uçtan uca bir dönüştürücü modeldi.

Sunumlar boyunca hocanın genel beklentisi, makalenin amacını, önceki çalışmalara göre yeniliğini ve temel denklemin kodda nasıl gerçekleştirildiğini açıkça gösterebilmekti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
