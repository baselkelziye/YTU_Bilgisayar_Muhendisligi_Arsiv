# Ders 7 Genişletilmiş Notu: Üretken Modeller: Otoregresif Modeller, VAE, GAN ve Difüzyon

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersin Tekrarı: Öz-Denetimli Temsil Öğrenme
- 2. Denetimli ve Denetimsiz Öğrenme
- 3. Ayırt Edici, Üretken ve Koşullu Üretken Modeller
- 4. Üretken Modellere Neden İhtiyaç Var?
- 5. Üretken Modellerin Taksonomisi
- 6. Otoregresif Modeller
- 7. Varyasyonel Otokodlayıcılar (VAE)
- 8. Gizli Uzayın Anlamı
- 9. Üretici Çekişmeli Ağlar (GAN)
- 10. Difüzyon Modelleri ve Rectified Flow
- 11. Koşullu Üretim ve Sınıflandırıcısız Rehberlik
- 12. Gürültü Takvimleri, Gizli Difüzyon ve Diffusion Transformer
- 13. Metinden Görüntü, Metinden Video ve Damıtma
- 14. Genelleştirilmiş Difüzyon ve Üç Matematiksel Bakış
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki Dersin Tekrarı: Öz-Denetimli Temsil Öğrenme

Bu oturum öğrenci sunumlarıyla yürütüldü. Sunumlarda Stanford CS231n dersinin üretken modellere ayrılmış 13. ve 14. ders slaytları kullanıldı (ekrandan, 00:20:00 ve 01:40:00). Hoca sunumların arasında sorular sordu ve açıklamalar ekledi.

İlk sunum önceki dersin konusu olan temsil öğrenmeyi hatırlatarak başladı. Öz-denetimli öğrenmede (self-supervised learning) etiketlenmemiş bir veri kümesinden görevleri ve etiketleri kendimiz üretiriz. Bir kodlayıcı (encoder) veriden anlamlı bir temsil öğrenir; bu temsil daha sonra bir kod çözücü, sınıflandırıcı ya da regresör tarafından farklı görevlerde kullanılır. Önemli nokta, etiketlerin dışarıdan verilmemesi, veriden otomatik çıkarılmasıdır.

Bahane görevleri (pretext tasks) görüntü dönüşümlerine dayanır: döndürme (rotation), boşluk doldurma (inpainting), parçaları yeniden sıralama ve renklendirme. Bazı yöntemler (MAE gibi) görüntünün maskelenmiş kısımlarını yeniden oluşturmayı öğrenir.

Karşıtlık temelli (contrastive) temsil öğrenmede etiket kullanılmadan benzer örnekler birbirine yaklaştırılır, farklı örnekler uzaklaştırılır.

- **SimCLR:** Her görüntünün iki farklı rastgele artırılmış (augmented) versiyonu oluşturulur ve kodlayıcıdan geçirilir. Aynı görüntünün iki versiyonu pozitif çifttir; diğer tüm görüntüler negatiftir. Negatif sayısı arttıkça öğrenme iyileşir; negatif sayısı batch boyutuna bağlı olduğundan çok büyük batch gerekir. Bu yöntemin dezavantajıdır.
- **MoCo:** Negatif örnekleri büyük bir kuyrukta (queue) saklar. Gradyan yalnız sorgu (query) tarafındaki kodlayıcıdan akar; anahtar (key) tarafı momentum kodlayıcısıdır ve gradyansız (no_grad) çalışıp yavaşça güncellenir: $\theta_k \leftarrow m\theta_k + (1-m)\theta_q$ (ekrandan, 00:05:00). Böylece batch boyutuna bağlı kalmadan çok sayıda negatifle öğrenilebilir.
- **CPC:** Zaman bilgisinden yararlanır.
- **DINO:** Etiket kullanmayan öğretmen-öğrenci yapısıyla, negatif örneğe ihtiyaç duymadan, özellikle Vision Transformer'larda güçlü temsiller öğrenir. DINOv2, DINO'nun daha büyük veriyle ölçeklendirilmiş ve güçlendirilmiş hâlidir; öğrenilen öznitelikler pratikte yaygın kullanılır.

## 2. Denetimli ve Denetimsiz Öğrenme

Bu derste artık yalnız sınıflandırma değil, verinin dağılımını öğrenip yeni örnekler üretebilen modeller incelendi. Bir görüntüyü açıklayan cümle üretmekten yeni bir görüntü oluşturmaya kadar pek çok görevin temelinde üretken modeller vardır.

### 2.1 Denetimli öğrenme

Elimizde $(x, y)$ giriş-çıkış çiftleri vardır; model $x$'ten doğru $y$'yi üreten bir fonksiyon öğrenir. Öğrenme tamamen etiketli veriye dayanır. Örnekler:

- **Sınıflandırma:** Bir kedi görüntüsü verilir, model "kedi" etiketini üretmeyi öğrenir.
- **Görüntü altyazılama (image captioning):** Model yalnız "bu nedir" sorusunu yanıtlamaz, görüntüyü tam bir cümleyle açıklar. Slayttaki örnekte valizin içinde oturan bir kedi için doğru çıktı "A cat is sitting on a suitcase on the floor." cümlesidir. Model nesneleri tanımayı ve aralarındaki ilişkileri doğal bir cümleye dökmeyi öğrenir.
- **Nesne tespiti:** Model iki köpeği ve bir kediyi hem sınıflandırır hem de her birinin etrafına sınırlayıcı kutu çizer; eğitimde hem sınıf etiketi hem koordinatlar verilir.
- **Anlamsal bölütleme:** Her pikselin hangi sınıfa (çimen, kedi, ağaç, gökyüzü) ait olduğu öğrenilir; etiketleme piksel düzeyindedir.

### 2.2 Denetimsiz öğrenme

Yalnız $x$ vardır, etiket yoktur. Amaç verideki gizli yapıları, doğal gruplamaları ya da örüntüleri bulmaktır.

- **Kümeleme (K-means):** Model veri noktalarını benzerliklerine göre gruplar; slayttaki örnekte mavi, kırmızı ve yeşil üç küme bulunur.
- **Boyut indirgeme (PCA):** Üç boyutlu veri, en çok varyansı taşıyan eksenlere göre yeniden ifade edilir ve iki boyutlu bir gösterim elde edilir. Hem görselleştirme kolaylaşır hem verinin temel yapısı daha kompakt temsil edilir.
- **Yoğunluk kestirimi (density estimation):** Verinin hangi dağılımdan geldiği, yani $p(x)$ modellenir. Bir boyutlu örnekte noktalara en iyi uyan sürekli bir eğri bulunur; iki boyutlu örnekte yoğun bölgeler yüksek tepeler, seyrek bölgeler düşük değerler olarak öğrenilir. Yoğunluk kestirimi üretken modellerin temelidir; $p(x)$ öğrenildiğinde o dağılımdan yeni örnekler üretilebilir.

## 3. Ayırt Edici, Üretken ve Koşullu Üretken Modeller

Slayttaki tanımlar şöyledir (ekrandan, 00:20:00):

- **Ayırt edici model (discriminative):** $p(y \mid x)$ dağılımını öğrenir. "Bu görüntü bir kedi mi?" sorusunu yanıtlar.
- **Üretken model (generative):** $p(x)$ dağılımını öğrenir. Verinin kendisinin nasıl oluştuğunu modeller.
- **Koşullu üretken model (conditional generative):** $p(x \mid y)$ dağılımını öğrenir. Örneğin "kedi" etiketi verildiğinde kedi örneği üretilir.

Hoca burada bir ekleme yaptı: ayırt edici model tüm $x$ değerleri için tüm $y$'lerin olasılığını, üretken model tüm $x$'lerin olasılığını, koşullu üretken model ise tüm $y$'ler için tüm $x$'lerin olasılığını verir. Elimizde böyle bir dağılım olduğunda ondan bir örnek seçebiliriz; seçtiğimiz örnek yeni bir örnektir, kedilerle ilgili bir dağılımsa yeni bir kedi olur.

### 3.1 Olasılık yoğunluğu ve rekabet

Yoğunluk fonksiyonu $p(x)$ her olası $x$'e pozitif bir sayı atar; değer büyüdükçe $x$'in gerçekleşme olasılığı artar. Fonksiyon normalizedir:

$$\int p(x)\,dx = 1$$

Toplam olasılık sabit olduğundan bir $x$'in yoğunluğu arttığında diğerlerininki görece azalmak zorundadır.

**Ayırt edici modelde** rekabet bir görüntünün olası etiketleri arasındadır. Kedi görüntüsünde "cat" olasılığı yüksekken "dog" olasılığı doğal olarak düşer; olasılıkların toplamı 1'dir. Farklı görüntüler birbiriyle rekabet etmez; her görüntünün dağılımı kendisine aittir. Bunun bir sınırlaması vardır: model hiçbir gerçek nesne içermeyen anlamsız, renkli bir görüntü görse bile bir etiket dağılımı üretmek zorundadır. Görüntü ne kadar saçma olursa olsun en yakın gördüğü kategorilere olasılık atar.

**Üretken modelde** rekabet tüm olası görüntüler arasındadır. Kedi, köpek, maymun ve anlamsız görüntü aynı $p(x)$ üzerinde olasılık kütlesinden (probability mass) pay alır. Model "hangi etiket doğru?" yerine "hangi görüntüler daha olası?" sorusunu yanıtlar. Bu yüzden üretken modellemek zordur: model gerçek dünyayı anlamalıdır. Bir köpeğin oturmasının mı ayakta durmasının mı daha olası olduğunu, üç bacaklı bir köpeğin mi üç kollu bir maymunun mu daha olası olduğunu ayırt edebilmelidir. Buna karşılık model anlamsız bir girdiye çok düşük olasılık vererek onu reddedebilir.

**Koşullu üretken modelde** her etiket tüm olası görüntüler üzerinde ayrı bir rekabet başlatır (ekrandan, 00:20:00: "Each possible label induces a competition across all possible images"). "Cat" koşulunda yalnız kediye benzeyen görüntüler yüksek olasılık alır; "dog" koşulunda köpeğe benzeyenler olasılık kütlesi için yarışır.

### 3.2 Bayes kuralı ile bağlantı

Üç model türü Bayes kuralıyla birbirine bağlıdır:

$$p(x \mid y) = \frac{p(y \mid x)\,p(x)}{p(y)}$$

Elimizde bir ayırt edici model ($p(y|x)$) ve bir üretken model ($p(x)$) varsa, $p(y)$ etiketlerin ön dağılımı olmak üzere, bunlar birleştirilerek koşullu üretken model elde edilebilir. Teoride üç model böyle bağlıdır, ama pratikte bu birleşimi doğrudan yapıp koşullu üretken model kurmak yaygın değildir.

> **Ders sonrası not:** Sunumda formül sözlü okunurken koşullu olasılıkların yönü karıştı ("y'nin x'e göre koşullu olasılığı" ile hem $p(y|x)$ hem $p(x|y)$ kastedildi). Doğru yazım yukarıdaki gibidir: koşullu üretken model $p(x|y)$'dir. Hoca da hemen ardından $p(x \mid y)$'nin "Y koşulu altında X" ya da "Y'ye göre X" diye okunması gerektiğini belirtti (Örnek Sorular, Soru 1).

### 3.3 Karşılaştırma

- Ayırt edici modeller veriye etiket atar ve etiketle öğrenir.
- Üretken modeller aykırı ve olası olmayan örnekleri tespit edebilir, etiketsiz öğrenir ve örnekleme yaparak yeni veri üretebilir.
- Koşullu üretken modeller etiket atarken olası olmayan örnekleri reddedebilir ve etiketten yeni veri üretebilir.

Literatürde "üretken model" denildiğinde hem $p(x)$ hem $p(x|y)$ öğrenen iki aile birden kastedilir. Modern uygulamalarda en çok koşullu üretken modeller kullanılır, çünkü üretimi etiket ya da başka bir koşulla yönlendirmeye izin verirler.

## 4. Üretken Modellere Neden İhtiyaç Var?

Bunu anlamanın en iyi yolu belirsizliği düşünmektir. Bir girdiye karşılık birden fazla geçerli çıktı varsa model tek bir çıktı değil, $p(x \mid y)$ gibi bir dağılım öğrenmelidir.

- **Dil modeli:** Model her yeni kelimeyi (token), kendinden önce üretilmiş tüm kelimelere koşullu bir dağılımdan örnek seçerek belirler. Slayttaki kısa şiir, modelin öğrendiği dağılımdan örnek çekerek hem yapılı hem özgür üretimler yapabildiğini gösterir. Dil modellemesi tamamen bir üretken model problemidir.
- **Metinden görüntü:** Bir metin verilir ve ona uygun bir görüntü üretilir.
- **Görüntüden video:** Bir görüntü verilir ve "bir sonraki karede ne olur?" sorusu yanıtlanır. Slayttaki örnekte bir kutuya ayakkabı koyan bir el vardır; model hareketin devamını tahmin ederek video üretir. Bu, üretken modellerin zaman boyunca gelişen süreçleri de modelleyebildiğini gösterir.

## 5. Üretken Modellerin Taksonomisi

Üretken model büyük bir şemsiyedir. Slayttaki ağaç şöyledir (ekrandan, 00:30:00):

```text
Üretken modeller
├── Açık yoğunluk (explicit density): model p(x)'i hesaplayabilir
│   ├── İzlenebilir yoğunluk (tractable): p(x) gerçekten hesaplanır
│   │   └── Otoregresif modeller
│   └── Yaklaşık yoğunluk (approximate): p(x) yaklaşık hesaplanır
│       └── Varyasyonel otokodlayıcı (VAE)
└── Örtük yoğunluk (implicit density): p(x) hesaplanamaz ama ondan örnek çekilebilir
    ├── Doğrudan örnekleme: GAN
    └── Dolaylı (yinelemeli) örnekleme: difüzyon modelleri
```

- **Açık yoğunluk modelleri** yalnız örnek üretmekle kalmaz, bir örneğin ne kadar olası olduğunu sayısal olarak söyleyebilir.
  - İzlenebilir yoğunluk modellerinde $p(x)$ tam hesaplandığından eğitimde log-olabilirlik doğrudan optimize edilebilir.
  - Yaklaşık yoğunluk modelleri $p(x)$'i tam hesaplayamaz. En bilinen örnek VAE'dir: gerçek $p(x)$ yerine optimize edilebilir bir alt sınırı kullanarak dolaylı yoldan bir olasılık modeli öğrenir.
- **Örtük yoğunluk modelleri** bir görüntünün olasılığını hesaplayamaz ama dağılımdan örnek çekerek yeni görüntüler üretir.
  - GAN doğrudan örnekleme yapar: "bu örnek şu olasılıkla geldi" demez ama doğrudan çok gerçekçi örnekler üretir.
  - Difüzyon modelleri dolaylı yöntemlerdir: veriyi gürültü ekleyerek bozar, sonra bu süreci adım adım tersine çevirip gürültüden yeni örnek üretir. Üretim tek adımda değil, çok sayıda küçük gürültü giderme adımıyla olur.

## 6. Otoregresif Modeller

Otoregresif modellerin temel fikri basittir: veri (bir görüntü ya da cümle) parça parça, sırayla üretilir. Her yeni parça daha önce üretilenlere bağlıdır; "bir sonraki piksel ne?" ya da "bir sonraki kelime ne?" sorusu tekrarlanarak tam veri oluşturulur. Hoca, RNN ve LSTM gibi modellerin de aslında otoregresif olduğunu hatırlattı.

- **Avantaj:** $p(x)$ birebir hesaplanır; tam bir olasılık modeli verir.
- **Dezavantaj:** Her adım sırayla yapılmak zorunda olduğundan üretim yavaştır. Dil modelleri ve eski görüntü modellerinin çoğu bu sınıftadır.

### 6.1 En büyük olabilirlik kestirimi

Slayttaki amaç (ekrandan, 00:35:00): $p(x) = f(x, W)$ biçiminde açık bir fonksiyon yazmak. $W$ modelin ayarlanan parametreleridir (sinir ağının ağırlıkları). $x^{(1)}, x^{(2)}, \dots, x^{(N)}$ veri kümesi verildiğinde model şu problemle eğitilir:

$$W^* = \arg\max_W \prod_i p(x^{(i)})$$

Bu, eğitim verisinin olasılığını en büyük yapmaktır (maximum likelihood estimation).

Hoca bu formülü açtı. $\arg\max_W$ "en iyi $W$'yu ver" demektir; en iyi $W$, tüm $x^{(i)}$'lerin olasılıklarının çarpımını en büyük yapan $W$'dur. Çarpım yazılabilmesinin nedeni örneklerin birbirinden bağımsız varsayılmasıdır: bağımsız örneklerden oluşan $x^{(1)}, \dots, x^{(N)}$ kümesinin olasılığı tek tek olasılıkların çarpımıdır. Böylece birleşik olasılık (joint probability) büyütülmüş olur.

### 6.2 Log hilesi

Çarpımı büyütmek zor olduğundan log alınır; log çarpımı toplamaya çevirir:

$$W^* = \arg\max_W \sum_i \log p(x^{(i)}) = \arg\max_W \sum_i \log f(x^{(i)}, W)$$

Son adımda $p(x)$ yerine modelin hesapladığı $f(x, W)$ yazılır; bu ifade kayıp fonksiyonu olur ve gradyan yöntemleriyle optimize edilir.

Hoca log kullanmanın üç faydasını vurguladı:

- **Türev kolaylığı:** En büyük değeri bulmak için türev alınıp sıfıra eşitlenir. Toplamanın türevi her terimin ayrı türevidir. Çarpımın türevi ise "birincinin türevi çarpı diğerleri, artı ikincinin türevi çarpı diğerleri..." biçiminde çok karmaşıklaşır.
- **En iyi $W$ değişmez:** Log tekdüze artan bir fonksiyon olduğundan, fonksiyonu en büyük yapan $W$ ile logunu en büyük yapan $W$ aynıdır.
- **Sayısal kararlılık:** Olasılıklar 0 ile 1 arasındadır; çok sayıda olasılık çarpılırsa sonuç hızla sıfıra gider. Hoca, $1/2$'yi bin kez çarpınca çoğu makinede sonucun özel bir kütüphane kullanılmazsa sıfır olacağını söyledi. Log alıp toplamaya çevirince bu sorun ortadan kalkar.

> **Ders sonrası not:** Hocanın örneği python ile denendi. 64 bitlik kayan noktada $0.5^{1000} \approx 9.33 \times 10^{-302}$ hâlâ gösterilebilir; sonuç 1075. çarpımda sıfıra düşer. 32 bitlik kayan noktada ise 150. çarpımda sıfır olur. Yani sorun gerçektir ama 64 bitte tam bin çarpımda değil, biraz sonra ortaya çıkar.

### 6.3 Zincir kuralı

$x$'in bir dizi olduğu varsayılır: $x = (x_1, x_2, \dots, x_T)$. Olasılığın zincir kuralıyla (ekrandan, 00:40:00):

$$p(x) = p(x_1, x_2, x_3, \dots, x_T) = p(x_1)\,p(x_2 \mid x_1)\,p(x_3 \mid x_1, x_2) \cdots = \prod_{t=1}^{T} p(x_t \mid x_1, \dots, x_{t-1})$$

Tüm dizinin olasılığını doğrudan hesaplamak zor olduğundan zincir kuralı onu küçük koşullu parçalara ayırır.

- **RNN ile:** Her adımda bir gizli durum $h_t$ üretilir ve bu durum o adımdaki öğenin olasılığını verir ($h_1 \to p(x_1)$, $h_2 \to p(x_2|x_1)$, ...). Her adım önceki bilgiyi taşıyarak sonraki öğeyi tahmin eder; dil modellemenin temeli budur.
- **Transformer ile:** Maskeleme kullanılır; her konum yalnız kendinden önceki konumları görür. Böylece RNN'deki gibi $x_t$ yalnız önceki öğelere bakılarak tahmin edilir.

### 6.4 Otoregresif görüntü modelleri

Görüntü soldan sağa, yukarıdan aşağı taranan bir değer dizisi gibi düşünülür. Her küçük kutu bir alt piksel (sub-pixel) değeridir. Değer 8 bit olduğundan model her adımda 0 ile 255 arasında 256 sınıftan birini seçer; yani üretim her alt pikselin önceki tüm alt piksellere bağlı olarak sırayla tahmin edilmesidir. RNN'de bu bağımlılık ardışık gizli durumlarla, Transformer'da maskeli öz-dikkatle (masked self-attention) kurulur.

Sorun maliyettir: yüksek çözünürlüklü bir görüntüyü bu şekilde modellemek için yaklaşık 3 milyon alt pikselin sırayla tahmin edilmesi gerekir. Çözüm, alt piksel düzeyinde tahmin yerine görüntüyü küçük parçalara (patch) bölüp bu parçaları sıralı bir yapı olarak modellemektir; böylece milyonlarca adım yerine çok daha az sayıda blok tahmini yapılır.

> **Ek bilgi (derste anlatılmadı):** "Yaklaşık 3 milyon" sayısı büyük olasılıkla $1024 \times 1024$ boyutlu bir RGB görüntüden gelir: $1024 \times 1024 \times 3 = 3\,145\,728$ alt piksel.

## 7. Varyasyonel Otokodlayıcılar (VAE)

İkinci sunum VAE ile devam etti. VAE'ler girdilerin varyasyonları biçiminde yeni veri üretmek için kullanılan üretken modellerdir; diğer otokodlayıcılar gibi gürültü giderme gibi görevleri de yapabilirler. Slayttaki tanıma göre VAE, otokodlayıcıların olasılıksal bir versiyonudur (ekrandan, 00:45:00):

1. Ham veriden gizli öznitelikleri ($z$) öğrenmek.
2. Modelden örnekleme yaparak yeni veri üretmek.

### 7.1 Gizli değişken varsayımı

Eğitim verisi $\{x^{(i)}\}_{i=1}^{N}$'nin gözlenemeyen (latent) bir temsil $z$'den üretildiği varsayılır (ekrandan, 00:50:00). Üst simge $i$, $x$'in farklı bağımsız örneklerini gösterir. Veri üretme süreci önce $z$'yi, sonra $z$'den $x$'i üretir. Sezgisel olarak $x$ bir görüntü, $z$ o görüntü hakkında bilinmesi gereken her şeyi taşıyan gizli bir temsildir; ama $z$'ler hiçbir zaman gözlenemez ve onlara ait bir veri kümesi yoktur.

Eğitimden sonra örnek üretebilmek için $z$'nin bilinen bir dağılımdan geldiği varsayılır. Bu önsel (prior) varsayımında neredeyse her zaman birim Gauss dağılımı seçilir. Eğitimden sonra yeni veri şöyle üretilir (ekrandan, 00:50:00): önselden $z$ örneklenir ($p_{\theta^*}(z)$), sonra koşullu dağılımdan $x$ örneklenir ($p_{\theta^*}(x \mid z^{(i)})$).

### 7.2 Marjinalleştirme ve integral sorunu

Temel fikir yine en büyük olabilirliktir. $x$ ve $z$ çiftlerinden oluşan bir veri kümemiz olsaydı $p(x \mid z)$ doğrudan eğitilebilirdi. $z$ gözlenmediği için marjinalleştirilir (ekrandan, 00:50:00):

$$p_\theta(x) = \int p_\theta(x, z)\,dz = \int p_\theta(x \mid z)\,p_\theta(z)\,dz$$

$p_\theta(x \mid z)$'yi kod çözücü ağ hesaplayabilir, $p(z)$ için Gauss önsel varsayılmıştır. Sorun integraldir: $p_\theta(x|z)$ bir sinir ağıyla modellenen çok karmaşık bir fonksiyondur ve $z$'nin tüm uzayı üzerinde analitik integral almanın yolu yoktur. Sonlu örneklemeyle yaklaşık hesap denenebilir, ama $z$ çok yüksek boyutlu olabileceğinden eğitimde sayısal integral iyi bir fikir değildir.

Bayes kuralı başka bir yazım verir:

$$p_\theta(x) = \frac{p_\theta(x \mid z)\,p(z)}{p_\theta(z \mid x)}$$

Burada integral yoktur, ama $p_\theta(z \mid x)$ terimini hesaplamanın iyi bir yolu yoktur; onu hesaplamak için de bir integral gerekir. Çözüm: bu terimi yaklaşık hesaplayan, farklı $\phi$ ağırlıklarına sahip ikinci bir sinir ağı $q_\phi(z \mid x)$ eğitmektir. Slayttaki ifadeyle, $q_\phi(z \mid x) \approx p_\theta(z \mid x)$ sağlanırsa (ekrandan, 00:55:00):

$$p_\theta(x) \approx \frac{p_\theta(x \mid z)\,p(z)}{q_\phi(z \mid x)}$$

### 7.3 Kodlayıcı ve kod çözücü

İki sinir ağı birlikte eğitilir (ekrandan, 00:55:00):

- **Kod çözücü (decoder):** Girdisi gizli kod $z$, çıktısı $x$ üzerinde bir dağılımdır: $p_\theta(x \mid z) = N(\mu_{x|z}, \sigma^2)$. Ağ yalnız ortalamayı $\mu_{x|z}$ verir; varyans $\sigma^2$ sabit varsayılır.
- **Kodlayıcı (encoder):** Girdisi $x$, çıktısı $z$ üzerinde bir dağılımdır: $q_\phi(z \mid x) = N(\mu_{z|x}, \Sigma_{z|x})$. Ağ bir ortalama vektörü ve kovaryansın köşegenini temsil eden ikinci bir vektör verir.

Bir sinir ağından olasılık dağılımı elde etmenin yolu, ağın bir (köşegen) Gauss dağılımının ortalamasını ve standart sapmasını çıktı olarak vermesidir. Köşegen varsayımı önemlidir: $H \times W$ piksellik bir görüntüde tam kovaryans matrisi piksel çiftleri arasındaki tüm ilişkileri modelleyebilir, ama bunun için $(HW)^2$ girdili çok büyük bir matris gerekir. Köşegen kovaryans ise verinin kendisiyle aynı boyutta bir vektördür; piksel değerleri arasındaki korelasyon göz ardı edilir. $\mu_{z|x}$ ve $\Sigma_{z|x}$, $z$ ile aynı şekilli iki vektördür.

Kod çözücüde sabit $\sigma$ ile en büyük olabilirlik uygulamak L2 kaybına denktir: köşegen boyunca sabit varyanslı bir Gauss'un log-olabilirliğini büyütmek, ortalama ile $x$ arasındaki L2 uzaklığını küçültmekle aynıdır. Kod çözücünün her piksel için ayrı bir varyans modellemesi denenebilir, ama pikseller arası kovaryans modellenemediğinden ortalamaya piksel başına bağımsız gürültü eklemek anlamlı olmaz. Bu yüzden pratikte kod çözücünün dağılımından örnek alınmaz; her zaman ortalama çıktı olarak kullanılır.

### 7.4 ELBO türetmesi

Amaç $\log p_\theta(x)$'i büyütmektir. Bayes kuralıyla yazılan ifadenin payı ve paydası $q_\phi(z|x)$ ile çarpılır ve terimler yeniden düzenlenir (ekrandan, 01:05:00 ve 01:10:00):

$$\log p_\theta(x) = \log \frac{p_\theta(x \mid z)\,p(z)}{p_\theta(z \mid x)} = \log \frac{p_\theta(x \mid z)\,p(z)\,q_\phi(z \mid x)}{p_\theta(z \mid x)\,q_\phi(z \mid x)}$$

$$= \log p_\theta(x \mid z) - \log \frac{q_\phi(z \mid x)}{p(z)} + \log \frac{q_\phi(z \mid x)}{p_\theta(z \mid x)}$$

Buraya kadar hepsi tam eşitliktir. $\log p_\theta(x)$ aslında $z$'ye bağlı değildir (ifadedeki $z$'ler birbirini götürür). $z$'ye bağlı olmayan bir şeyin herhangi bir dağılıma göre beklentisi kendisine eşittir, bu yüzden ifade $z \sim q_\phi(z|x)$ üzerinden bir beklentiye sarılabilir (ekrandan, 01:05:00):

$$\log p_\theta(x) = E_{z \sim q_\phi(z|x)}[\log p_\theta(x)]$$

Böylece:

$$\log p_\theta(x) = E_z[\log p_\theta(x \mid z)] - E_z\!\left[\log \frac{q_\phi(z|x)}{p(z)}\right] + E_z\!\left[\log \frac{q_\phi(z|x)}{p_\theta(z|x)}\right]$$

$$= E_{z\sim q_\phi(z|x)}[\log p_\theta(x \mid z)] - D_{KL}\big(q_\phi(z \mid x), p(z)\big) + D_{KL}\big(q_\phi(z \mid x), p_\theta(z \mid x)\big)$$

Son iki terim KL (Kullback-Leibler) ıraksamasıdır; iki olasılık dağılımı arasındaki farklılığın ölçüsüdür. Üç terimin anlamı:

- **Yeniden yapılandırma terimi:** $x$ kodlayıcıya verilir, $q_\phi(z|x)$'ten bir $z$ örneklenir, $z$ kod çözücüden geçirilir ve $x$'in log-olabilirliği büyütülür. Yani veri yeniden yapılandırılır.
- **Önsel terimi:** Kodlayıcının gizli uzayda tahmin ettiği dağılım ile önceden seçilen basit Gauss önsel arasındaki KL ıraksamasıdır. Modelin öğrendiği gizli uzayın önsele ne kadar uyduğunu ölçer.
- **Üçüncü terim:** $q_\phi(z|x)$ ile $p_\theta(z|x)$ arasındaki KL'dir. Hesaplanamaz, çünkü baştan beri sorun $p_\theta(z|x)$'i hesaplayamamaktı.

KL ıraksaması her zaman sıfır ya da pozitiftir. Bu yüzden üçüncü terim atılır ve gerçek log-olabilirliğe bir alt sınır elde edilir (ekrandan, 01:10:00):

$$\log p_\theta(x) \ \ge\ E_{z\sim q_\phi(z|x)}[\log p_\theta(x \mid z)] - D_{KL}\big(q_\phi(z \mid x), p(z)\big)$$

Bu VAE'nin eğitim amacıdır. Buna kanıt alt sınırı (Evidence Lower BOund, ELBO) denir. Kodlayıcı $q$ ve kod çözücü $p$, ELBO'yu büyütmek için birlikte eğitilir; alt sınır büyütüldükçe, tam olarak yapılamasa da gerçek log-olabilirlik de büyütülmüş olur.

> **Hocanın vurgusu:** Bu türetme matematiksel olarak ağırdır; VAE, otokodlayıcılara ve GAN'lara göre matematiği en zor konudur. Slaytlarda VAE kısa sürede anlatıldığından atlanan adımlar anlamayı zorlaştırır; ayrıntılı ve adım adım anlatımlarda VAE'ye birkaç tam ders ayrılır.

### 7.5 Eğitim prosedürü

1. $x$ kodlayıcıdan geçirilir ve $z$ üzerinde bir dağılım (ortalama ve köşegen standart sapma) elde edilir.
2. Tahmin edilen dağılıma KL (önsel) terimi uygulanır; bu terim tahmin edilen ortalamanın 0'a, standart sapmaların 1'e yaklaşmasını teşvik eder.
3. Yeniden parametrelendirme (reparameterization) hilesiyle tahmin edilen dağılımdan $z$ örneklenir; bu yöntem örneklemeye rağmen geri yayılımı mümkün kılar.
4. $z$ kod çözücüden geçirilir; kod çözücünün tahmin ettiği dağılıma yeniden yapılandırma terimi uygulanır.

İki kayıp birbirine karşı "savaşır" ve modeli gizli uzay $z$ üzerinden bir darboğaza zorlar. Yeniden yapılandırma terimi $\sigma$'ların sıfır olmasını ve her $x$ için $\mu_{z|x}$'in benzersiz bir vektör olmasını ister; böyle olsaydı her veri noktası mükemmel yeniden yapılandırılırdı. Önsel terimi ise tüm $\sigma$'ların 1 olmasını ister, çünkü birim Gauss'a uyum ister. VAE eğitimi, veriyi iyi yeniden yapılandırmak ile gizli uzayı önsele yakın tutmak arasında bir dengedir.

> **Ek bilgi (derste anlatılmadı):** Yeniden parametrelendirme hilesinde $z$ doğrudan örneklenmez; $\epsilon \sim N(0, I)$ çekilir ve $z = \mu_{z|x} + \sigma_{z|x} \odot \epsilon$ hesaplanır. Rastgelelik $\epsilon$'a taşındığından $\mu$ ve $\sigma$'ya göre gradyan alınabilir.

### 7.6 Üretim ve ayrıştırma (disentangling)

Eğitimden sonra önselden $z$ örneklenip kod çözücüden geçirilerek yeni örnek üretilir. Köşegen önsel $p(z)$, $z$'nin boyutlarının bağımsız olmasını sağlar; buna "değişim etkenlerini ayrıştırma" (disentangling factors of variation) denir (ekrandan, 01:15:00). Slayttaki örnekte el yazısı rakamlarla eğitilmiş bir VAE'de gizli uzayın iki boyutu ($z_1$ dikey, $z_2$ yatay) değiştirildikçe üretilen rakamlar düzgünce birbirine dönüşür (örneğin 6, 0, 2, 3, 5, 8, 9, 7, 1 arasında geçişler görülür).

## 8. Gizli Uzayın Anlamı

Sunumun sonunda hoca VAE'nin farkını özetledi. Otoregresif modeller yalnız $x$'in olasılık dağılımını modeller; VAE ise ek olarak bir gizli uzay $z$ verir. $z$, $x$'i etkileyen ama hiçbir zaman gözle görülemeyen bir şeydir.

**Soru:** Z'lerin değiştirilmesiyle sonucun değişmesi tam olarak ne anlama geliyor?
**Cevap:** $z$'ler sonucu etkilediği için $z$ değiştirildiğinde sonuç da değişir. Bir insan yüzünü düşünelim: görüntüyü yaş, cinsiyet, etnik köken, ten rengi, kilo, ciltteki sivilceler gibi birçok etken belirler. $x$ gördüğümüz yüz görüntüsüdür, $z$ bu etkenlerdir. Sayılan on etken dışında farkında olmadığımız yüzlerce, belki on binlerce etken vardır. Bunları veriden bir $z$ vektörü olarak çıkarırız; boyutların adı olmayabilir. Belki bir boyut etnik kökene karşılık gelir, belki gelmez; ama her boyut görüntüyü etkiler. Slaytta $z$ iki boyutludur, gerçek problemlerde çok daha fazla boyutlu olur.

Gizli uzayın faydaları:

- **Yön bulma:** Yüz görüntülerinin $z$'leri elde edildikten sonra, örneğin yaşlanma yönü bulunur; o yönde gidildikçe yüz yaşlanır, ters yönde gençleşir. Yüz yaşlandırma ve gençleştirme bu yolla yapılabilir.
- **Gizli uzay aritmetiği:** Gülen bir kadın yüzünün $z$'sinden nötr kadın yüzünün $z$'si çıkarılırsa "gülme"nin $z$ uzayındaki karşılığı bulunur. Bu, nötr bir erkek yüzünün $z$'sine eklenirse erkek de o kadın gibi güler. Böyle toplama ve çıkarmalarla ilginç işlemler yapılabilir.

Zorluk ise şudur: VAE'de yalnız $x$ değil $z$ de modellenmelidir; ELBO gibi teorik güçlükler ve onları aşmak için yapılan yaklaşıklıklar buradan gelir.

## 9. Üretici Çekişmeli Ağlar (GAN)

Aradan sonraki sunum önce kısa bir tekrar yaptı: açık yoğunluk modelleri verinin olasılığını hesaplar, örtük yoğunluk modelleri olasılık dağılımından örnek çeker. Otoregresif modeller ve VAE en büyük olabilirlik tabanlıdır; VAE bunun için gizli bir değişken tanıtır.

### 9.1 Kurulum

Slayttaki kurulum (ekrandan, 01:40:00):

- **Kurulum:** $p_{data}(x)$ dağılımından çekilmiş $x_i$ verisi vardır; $p_{data}$'dan örnek çekmek istiyoruz.
- **Fikir:** Basit bir önsel $p(z)$ (örneğin birim Gauss) ile gizli değişken $z$ tanıtılır. $z \sim p(z)$ örneklenir ve üretici ağa (generator) verilir: $x = G(z)$. $x$, üretici dağılımı $p_G$'den bir örnektir. İstenen $p_G = p_{data}$'dır.

İki ağ vardır:

- **Üretici ağ $G$:** $z$'yi alıp $p_G$'den örneklenmiş sahte veri üretir; amacı ayırt ediciyi kandırarak sahte verinin gerçek diye sınıflandırılmasını sağlamaktır.
- **Ayırt edici ağ $D$:** Hem gerçek veriyi hem üreticinin sahte verisini alır; girdinin gerçek mi sahte mi olduğunu doğru sınıflandırmaya çalışır.

İki ağ birlikte (jointly) eğitilir; umulan, $p_G$'nin $p_{data}$'ya yakınsamasıdır.

### 9.2 Minimax amaç

$G$ ve $D$ bir minimax oyunla eğitilir (ekrandan, 01:45:00):

$$\min_G \max_D \Big( E_{x \sim p_{data}}[\log D(x)] + E_{z \sim p(z)}[\log(1 - D(G(z)))] \Big)$$

$D(x)$, $x$'in gerçek olma olasılığıdır: $D(x)=0$ sahte, $D(x)=1$ gerçek demektir.

- **$D$ ifadeyi büyütmek ister:** sınıflandırma doğruluğunu artırmak için gerçek veride $D(x)=1$, sahte veride $D(G(z))=0$ ister. $D(G(z)) \to 0$ olduğunda ikinci terim $\log(1-0) = \log 1 = 0$ olur, ifade büyür.
- **$G$ aynı ifadeyi küçültmek ister:** sahte verisinin gerçek sınıflandırılmasını, yani $D(G(z))=1$ olmasını ister. Bu durumda $\log(1-1) = \log 0 \to -\infty$ olur.

Eğitimde alternatif gradyan güncellemeleri yapılır: bir adımda $D$ güncellenirken $G$ sabit tutulur, sonraki adımda $G$ güncellenirken $D$ sabit tutulur. $D$ güncellenirken gradyan yönünde hareket edilir (gradyan çıkışı, toplama), $G$ güncellenirken gradyanın ters yönünde hareket edilir (gradyan inişi, çıkarma).

GAN'larda klasik öğrenmedeki gibi küçültülen tek bir genel kayıp fonksiyonu yoktur; eğitimin ilerleyişini değerlendirecek bir kayıp eğrisi de yoktur.

### 9.3 Kaybolan gradyan ve amaç değişikliği

Slayttaki grafikte yatay eksen $D$'nin $G$'nin çıktısına verdiği gerçeklik olasılığı $D(G(z))$, dikey eksen $G$'nin amacındaki terimdir. Eğitimin başında $G$ çok kötüdür; $D$ gerçeği sahteden kolayca ayırır ve sahte görüntüye düşük gerçeklik olasılığı verir. Bu bölgede $\log(1-D(G(z)))$ eğrisinin türevi sıfıra yakındır; $G$'nin gradyan inişiyle öğrenmesi durur. Bu kaybolan gradyan (vanishing gradient) sorunudur. Çözüm olarak $G$'nin amacındaki terim değiştirilir (slayttaki maviden turuncuya); yeni terimde başlangıçta gradyan dik olduğundan $G$ güçlü gradyanlarla hızlı öğrenmeye başlar.

> **Ek bilgi (derste anlatılmadı):** Bu değişiklik büyük olasılıkla Goodfellow ve arkadaşlarının önerdiği "doymayan" (non-saturating) amaçtır: $G$, $\log(1-D(G(z)))$'yi küçültmek yerine $-\log D(G(z))$'yi küçültür. $D(G(z))$ sıfıra yakınken bu terimin eğimi çok büyüktür.

### 9.4 Amacın neden iyi olduğu

Herhangi bir $p_G$ için iç amacı en büyük yapan ayırt edici (ekrandan, 01:45:00):

$$D_G^*(x) = \frac{p_{data}(x)}{p_{data}(x) + p_G(x)}$$

Bu optimal $D$ amaca konduğunda dış amaç $p_G(x) = p_{data}(x)$ olduğunda en küçük olur. Slayttaki uyarılar:

1. Sabit kapasiteli sinir ağları optimal $D$ ve $G$'yi temsil edemeyebilir.
2. Sonuç, sonlu veriyle çözüme yakınsama hakkında hiçbir şey söylemez.

### 9.5 DCGAN ve StyleGAN

- **DCGAN (Deep Convolutional GAN):** Yüksek çözünürlüklü veriler üzerinde çalışan ilk GAN mimarilerinden biridir.
- **StyleGAN:** Üretici ağın katmanlarına gürültü enjekte edilir; stili kontrol etmek için bir haritalama ağı (mapping network) kullanılır. Stil, yüksek çözünürlüklü görüntüdeki özellikleri kontrol eden parametrelerdir. Haritalama ağı girişteki rastgele gürültü $z$'yi tam bağlı katmanlarla işleyip sentez ağına (synthesis network) girdi olacak stile dönüştürür. StyleGAN'lar yüksek çözünürlüklü sentetik veri üretiminde, örneğin küçük bir veri kümesinde veri artırma için kullanılabilir.
- **Pürüzsüz gizli uzay:** İki gizli vektör arasında yapılan interpolasyon, üretilen görüntüler arasında kesintisiz ve yumuşak bir geçiş sağlar.

### 9.6 Artılar ve eksiler

- **Artı:** Üretici ve ayırt ediciyi birlikte eğitmek iyi görüntü kalitesi sağlar.
- **Eksi:** Yorumlanabilir bir kayıp eğrisi yoktur; eğitimin başında kararsızlıklar olabilir; bu yüzden büyük modellere ve büyük veriye ölçeklemek zordur.

Hoca GAN'ların uzun süre üretken model denince ilk akla gelen yöntem olduğunu, ilk başarılı görüntü üretiminin GAN'larla yapıldığını ve StyleGAN'ların bir devrim gibi göründüğünü söyledi. GAN'ların mod çökmesi (mode collapse) gibi sorunları ve zor eğitimi vardır; son dönemde difüzyon modelleri onları yakalamış görünmektedir.

## 10. Difüzyon Modelleri ve Rectified Flow

Tüm üretken modellerde olduğu gibi difüzyonda da amaç, bir gürültü dağılımından gelen örnekleri veri dağılımına dönüştürmektir. GAN'da üretici $z$'yi doğrudan $x$'e götüren deterministik bir yaklaşım kullanır; difüzyonda ise daha örtük ve dolaylı bir yol izlenir. Sunucu, difüzyon literatüründe terminoloji ve notasyonun çok karışık olduğunu belirtti.

### 10.1 Temel fikir

Difüzyonda bir kısıt vardır: gürültü dağılımı $z$ her zaman veriyle aynı şekle sahip olmalıdır. Veri bir görüntüyse gürültü de aynı boyutta bir görüntüdür.

Elimizdeki veri örneğinin (örneğin bir kedi fotoğrafının) artan seviyelerde gürültüyle bozulmuş birçok versiyonu düşünülür. Gürültü seviyesi $t \in [0, 1]$:

- $t = 0$: gürültü yok, temiz veri.
- $t = 1$: tam gürültü; örnek doğrudan gürültü dağılımından gelir.

$t$, veri dağılımı ile gürültü dağılımı arasında düzgün bir geçiş sağlar.

Küçük bir gürültü giderme (denoising) yapan sinir ağı eğitilir: ağ belli bir ara gürültü seviyesiyle bozulmuş bir örnek alır ve gürültünün yalnız küçük bir kısmını temizlemeye çalışır. Çıkarım (inference) yinelemelidir: önce $p_z$'den bir gürültü örneği çekilir, sonra ağ tekrar tekrar uygulanarak her seferinde biraz gürültü kaldırılır. İlk uygulamada ağ tamamen gürültüden küçük bir yapı "hayal etmeye" zorlanır; sonraki her adımda örnek biraz daha temiz olur. Kaç adım atılacağı sabit bir hiperparametredir.

### 10.2 Rectified flow: eğitim

Rectified flow bir difüzyon modeli kategorisidir. Slayttaki tanım (ekrandan, 01:55:00):

- Basit bir $p_{noise}$ (örneğin Gauss) ve $p_{data}$'dan örnekler vardır.
- Her eğitim iterasyonunda örneklenir: $z \sim p_{noise}$, $x \sim p_{data}$, $t \sim \text{Uniform}[0, 1]$.
- $x_t = (1-t)\,x + t\,z$ ve $v = z - x$ konur.

$p_{noise}$'dan örnek çekilebilir, çünkü kontrol ettiğimiz basit bir dağılımdır; veri dağılımından örnek çekmek de sorun değildir, çünkü sonlu bir eğitim kümemiz vardır. $v$, veri örneği $x$'ten gürültü örneği $z$'ye uzanan vektördür; bir akış alanının hızı (velocity) olarak düşünülür. $x_t$, $x$ ile $z$ arasındaki doğrusal interpolasyon noktasıdır.

Parametreleri $\theta$ olan bir sinir ağı $f_\theta$ eğitilir; girdisi gürültülü örnek $x_t$ ve gürültü seviyesi $t$'dir, hedefi $v$'yi tahmin etmektir. Kayıp, gerçek $v$ ile tahmin arasındaki ortalama kare hatasıdır. Kavramlar karışık görünse de kod çok basittir: veri kümesi üzerinde döngü kurulur, her iterasyonda $x$ ile aynı şekilli bir Gauss $z$ ve $[0,1]$'den uniform bir $t$ çekilir, $x_t$ hesaplanır, $(x_t, t)$ modele verilir ve kayıp hesaplanır.

### 10.3 Rectified flow: örnekleme

Eğitimden sonra GAN'da çıkarım kolaydır: $z$ çekilir, üreticiden geçirilir. Rectified flow'da tek bir $v$ tahmini kullanışlı değildir; yinelemeli bir prosedür gerekir. Slayttaki algoritma (ekrandan, 02:00:00):

```text
Adım sayısı T seçilir (çoğunlukla T = 50)
x ~ p_noise örneklenir
t, [1, 1 - 1/T, 1 - 2/T, ..., 0] üzerinde ilerlerken:
    v_t = f_theta(x_t, t) hesaplanır
    x = x - v_t / T
x döndürülür
```

Slayttaki kod:

```python
sample = torch.randn(x_shape)
for t in torch.linspace(1, 0, num_steps):
    v = model(sample, t)
    sample = sample - v / num_steps
```

Sunucu, rectified flow modelleri için 50 adımın iyi bir başlangıç olduğunu, bazen 30'a indirilip kötü sonuç almadan idare edilebildiğini söyledi. Geometrik olarak: $v$ tek başına bizi temiz örneğe götürmez, bizi doğru yörüngeye koyar. Tahmin edilen $v$ boyunca küçük bir adım atılır, örnek $x_{2/3}$ gibi biraz daha az gürültülü bir noktaya gelir; model yeniden çalıştırılır, yeni bir $v$ alınır ve $x_{1/3}$'e, sonunda hiç gürültü kalmayan $x_0$'a ulaşılır (ekrandan, 02:00:00). $x_0$, difüzyon modelinden alınan örnektir. Bu küçük iterasyonlar gradyan inişindeki adımlara benzer.

> **Ders sonrası not:** Algoritma python ile denendi. Model her adımda tek bir $(x, z)$ çifti için kesin $v = z - x$'i verseydi, $z$'den başlanıp 50 adımda $v/50$ çıkarılarak tam olarak $x$'e ulaşılır. Gerçek modelde $v$ her adımda yeniden tahmin edildiği için yol düz olmayabilir; küçük adımlar bu yüzden gereklidir.

## 11. Koşullu Üretim ve Sınıflandırıcısız Rehberlik

### 11.1 Koşullu rectified flow

Veri dağılımının alt parçalara ayrıldığı düşünülebilir; slayttaki örnekte veriler kareler ve üçgenler olarak ikiye ayrılmıştır (ekrandan, 02:05:00). Artık veri kümesinde $(x, y)$ çiftleri vardır ve model $y$'yi ek bir girdi olarak alır. Örnekleme sırasında da $v$ tahmin edilirken modele $y$ verilir. $y$, kullanıcının kontrol edebildiği bir koşul sinyalidir (conditioning signal): bir metin istemi, bir girdi görüntüsü ya da çıkarımda kullanıcının vereceği başka bir şey olabilir. Böylece model pratikte kontrol edilebilir ve işe yarar hâle gelir.

### 11.2 Sınıflandırıcısız rehberlik (Classifier-Free Guidance, CFG)

Sorun: modelin koşul sinyaline ne kadar dikkat ettiğini ayarlayabilir miyiz? Modeller olduğu gibi eğitilirse çoğu zaman koşul sinyalini yeterince takip etmezler. Çözüm CFG'dir.

Eğitimde her iterasyonda adeta yazı tura atılır: %50 olasılıkla koşul bilgisi silinir ($y = y_{null}$). Slayttaki eğitim kodu (ekrandan, 02:05:00):

```python
for (x, y) in dataset:
    z = torch.randn_like(x)
    t = random.uniform(0, 1)
    xt = (1 - t) * x + t * z
    if random.random() < 0.5: y = y_null
    v = model(xt, y, t)
    loss = (z - x - v).square().sum()
```

Böylece model iki tür hız vektörü öğrenir:

- $v^{\varnothing}$: koşul silindiğinde, tüm veri dağılımına doğru işaret eden hız.
- $v^{y}$: gerçek bir koşul verildiğinde, o koşulun tanımladığı koşullu veri dağılımına doğru işaret eden hız.

Örneklemede skaler bir hiperparametre $w$ seçilir ve doğrusal birleşim kullanılır (derste sözlü, 02:03:13):

$$v^{cfg} = (1 + w)\,v^{y} - w\,v^{\varnothing}$$

Bu vektör, veri dağılımının tamamından çok koşullu dağılıma işaret eder. Örnekleme sırasında modelin ham tahmini yerine $v^{cfg}$ yönünde adım atılır. $w = 0$ olduğunda tam olarak koşullu model elde edilir; $w$ büyüdükçe model koşul sinyaline daha fazla ağırlık vermeye zorlanır.

"Sınıflandırıcısız" adı tarihseldir: önceki çalışmalarda rehberlik için ayrı bir sınıflandırıcı kullanılıyordu, daha sonraki bir makale bu sınıflandırıcıyı kaldırdı ve ad böyle kaldı. CFG yüksek kaliteli çıktı için pratikte çok önemlidir ve difüzyon modellerinde her yerde kullanılır. Tek dezavantajı örnekleme maliyetini iki katına çıkarmasıdır, çünkü her iterasyonda model iki kez (koşullu ve koşulsuz) çalıştırılır.

### 11.3 Optimal tahmin

Slayttaki soru: "Ağ için optimal tahmin nedir?" (ekrandan, 02:05:00). Model, aynı $x_t$'yi üretebilecek tüm olası $(x, z)$ çiftlerinin ortalamasını tahmin eder. Ortalama kare hatası altında en iyi tahmin koşullu ortalamadır; bu yüzden buna optimal denir. Modelin görevi "bu $x_t$ nereden gelmiş olabilir?" sorusuna en olası ortalama cevabı vermektir.

## 12. Gürültü Takvimleri, Gizli Difüzyon ve Diffusion Transformer

### 12.1 $t$ dağılımının ayarlanması

Ham rectified flow'da $t$ uniform dağılımdan örneklenir; bu, tüm gürültü seviyelerine eşit ağırlık vermek demektir. Ancak:

- Tam gürültüde ($t = 1$) optimal tahmin veri dağılımının ortasına doğru işaret eder.
- Gürültü sıfırken ($t = 0$) optimal tahmin gürültü dağılımının ortasına doğru işaret eder.

Bu iki uçta problem kolaydır; model temel olarak iki dağılımın ortalarını öğrenir. Ortalarda ise işler zorlaşır: bir $x_t$'yi üretebilecek birden fazla $(x, z)$ çifti olabilir ve ağ bunların hepsini ortalayan optimal yönü bulmalıdır, yani bir beklenti problemi çözer.

Bu yüzden farklı gürültü takvimleri (noise schedule) kullanılır:

- **Logit-normal örnekleme:** Kabaca Gauss'a benzeyen bir dağılımdır; 0 ve 1'e az, orta seviyelere çok ağırlık verir.
- **Kaydırılmış (shifted) takvimler:** Asimetriktir, ağırlığı bir tarafa kaydırır. Yüksek çözünürlüğe ölçeklemede önemlidir: yüksek çözünürlüklü görüntülerde komşu pikseller arasında çok güçlü korelasyon vardır, düşük çözünürlükte bu korelasyon daha zayıftır. Korelasyonun gücüne göre bilgiyi düzgün bozmak için farklı gürültü seviyeleri gerekir.

### 12.2 Gizli difüzyon modelleri (LDM)

Bu formülasyonlar yüksek çözünürlüğü doğrudan çalıştırmakta zorlanır; çözüm gizli difüzyon modelleridir. Slayttaki üç aşama (ekrandan, 02:10:00):

1. **Kodlayıcı + kod çözücü eğitilir:** $H \times W \times 3$ görüntü, kodlayıcıyla $H/D \times W/D \times C$ boyutlu bir gizli tensöre (latent) dönüştürülür, kod çözücü geri çevirir. Gizli uzay görüntüyü uzamsal olarak $D$ kadar küçültür ve 3 kanal yerine $C$ kanala çıkarır. Bu kodlayıcı-kod çözücüler genelde CNN'dir; son makalelerde ViT tabanlıları da denenmektedir.
2. **Difüzyon modeli gizli uzayda eğitilir (kodlayıcı donmuştur):** Bir görüntü kodlayıcıdan geçirilir, gizli tensöre gürültü eklenir ve difüzyon modeli bu gürültülü gizli tensörün gürültüsünü gidermeyi öğrenir. Kodlayıcıya gradyan geri yayılmaz; yalnız gizli tensör çıkarmak için kullanılır.
3. **Eğitimden sonra:** Rastgele bir gizli tensör örneklenir, difüzyon modeli defalarca uygulanarak temiz bir gizli tensör elde edilir, kod çözücü son görüntüyü üretir.

Slayttaki not: gizli difüzyon bugün en yaygın biçimdir.

**Soru:** Kodlayıcı ve kod çözücü nasıl eğitilir?
**Cevap:** Pratikte bu kodlayıcı-kod çözücü çoğu zaman bir VAE'dir. Ancak VAE'lerin ürettiği görüntüler bulanıktır; darboğaz yüzünden bulanık yeniden yapılandırmalar kabul edilemez. Kaliteyi düzeltmek için kod çözücünün arkasına bir GAN ayırt edicisi eklenir. Sonuçta dört bileşen eğitilir: görüntüyü gizli uzaya kodlayan bir kodlayıcı, gizli tensörden görüntüye giden bir kod çözücü, gerçek/sahte ayrımı yapan bir ayırt edici ve gizli uzayda çalışan bir difüzyon modeli. Böylece önceki haftalarda görülen VAE, GAN ve difüzyon bilgilerinin hepsi bir arada kullanılmış olur.

### 12.3 Diffusion Transformer (DiT)

Son yıllarda görece basit Transformer'ların difüzyon modellerinde çok iyi çalıştığı görüldü; bunlara Diffusion Transformer denir. İçlerinde özel bir formül yoktur, standart Transformer bloklarından oluşurlar. Mimarideki asıl soru, koşul bilgisinin (zaman adımı $t$, metin ya da başka bir koşul) nasıl enjekte edileceğidir:

- **Ölçek ve kaydırma tahmini:** Difüzyon bloğundaki bazı ara aktivasyonlar için ölçek ve kaydırma (scale/shift) değerleri tahmin edilir. Zaman adımını enjekte etmek için standart yöntemdir.
- **Diziye ekleme:** Transformer diziler üzerinde çalıştığından zaman adımı, metin ve başka koşullar tek bir diziye konabilir; bu çapraz dikkat (cross-attention) ya da ortak dikkat (joint attention) ile yapılabilir. İkisi birden de kullanılabilir.

Güncel DiT'lerde genelde zaman adımı ölçek/kaydırma mekanizmasıyla, metin ve diğer koşullar dizi birleştirmeyle verilir.

## 13. Metinden Görüntü, Metinden Video ve Damıtma

### 13.1 Metinden görüntü

Slayttaki işlem hattı (ekrandan, 02:15:00):

```text
Metin istemi
  -> önceden eğitilmiş metin kodlayıcı (ör. T5, CLIP) -> metin gömmeleri (D x L)
Gürültülü gizli tensör (h x w x c) + metin gömmeleri + difüzyon zaman adımı (skaler)
  -> Diffusion Transformer (yinelemeli) -> temiz gizli tensör (h x w x c)
  -> kod çözücü -> çıktı görüntüsü (H x W x 3)
```

Metin kodlayıcı önceden eğitilmiş ve dondurulmuştur. Sunucu açık kaynak bir model örneği olarak, T5 ve CLIP metin kodlayıcılarını kullanan, 8×8 küçültmeli gizli tensörler üzerinde 12 milyar parametreli bir Transformer eğiten bir modelden (FLUX) söz etti.

### 13.2 Metinden video

İşlem hattı hemen hemen aynıdır: metin önceden eğitilmiş bir metin kodlayıcıdan geçirilir, gürültülü gizli tensörler elde edilir. Tek fark gizli tensörlerin iki uzamsal boyuta ek olarak bir zaman boyutu taşımasıdır. Kod çözücü de uzamsal-zamansal bir otokodlayıcıdır: hem uzayda hem zamanda küçültür, sonra büyüterek video piksellerini üretir.

Kritik nokta maliyettir. Yüksek FPS, yüksek çözünürlük ve çok kare istendiğinde token sayısı çok artar. Sunucunun aktardığına göre metinden görüntü modelinde Transformer yaklaşık 1024 görüntü tokeni üzerinde çalışırken, metinden video modelinde mimari benzer olsa da yaklaşık 76-80 bin video tokeni işlenir; maliyet buradan gelir.

### 13.3 Difüzyon damıtma (distillation)

Difüzyon modellerinin bir sorunu örneklemenin yavaş olmasıdır: yinelemeli prosedür çalıştırılır, modeller onlarca milyar parametreli olabilir ve çok uzun diziler üzerinde çalışır. Rectified flow ile bile onlarca adım gerekir. Damıtma algoritmaları normalde 30, 50 ya da 100 adım isteyen bir modeli değiştirerek çok daha az adımda benzer kalitede örnek üretmesini sağlar. Çoğu zaman kaliteden biraz ödün verilir; temel sorun, kalite kaybını en aza indirirken adım sayısını azaltmaktır. Bazı yöntemler tek adımlı örneklemeyi hedefler.

## 14. Genelleştirilmiş Difüzyon ve Üç Matematiksel Bakış

### 14.1 Genelleştirilmiş difüzyon

Farklı makalelerde ifadeler çok farklıdır ve $t$'nin fonksiyonu olan hiperparametreleri seçmek ayrı bir derttir. Slayt rectified flow'u daha genel bir çerçeveye yerleştirir (ekrandan, 02:20:00):

| Adım | Rectified flow | Genelleştirilmiş difüzyon |
|---|---|---|
| Örnekleme | $x \sim p_{data}$, $z \sim p_{noise}$ | $x \sim p_{data}$, $z \sim p_{noise}$ |
| $t$ örnekleme | $t \sim p_t$ | $t \sim p_t$ |
| Gürültülü girdi | $x_t = (1-t)x + tz$ | $x_t = a(t)x + b(t)z$ |
| Hedef | $v_{gt} = z - x$ | $y_{gt} = c(t)x + d(t)z$ |
| Tahmin | $v_{pred} = f_\theta(x_t, t)$ | $y_{pred} = f_\theta(x_t, t)$ |
| Kayıp | $\lVert v_{gt} - v_{pred} \rVert_2^2$ | $\lVert y_{gt} - y_{pred} \rVert_2^2$ |

Rectified flow, $a(t) = 1 - t$, $b(t) = t$, $c(t) = -1$, $d(t) = 1$ seçimine karşılık gelir.

### 14.2 Üç bakış açısı

Hangi seçimin yapılacağını kestirmek kolay değildir; bunun için üç farklı matematiksel formalizm kullanılır:

1. **Gizli değişken modeli:** Temiz veri örnekleri $x_0$ vardır; bunlara karşılık gelen, giderek gürültülenmiş bir örnek dizisi gizli değişkenlerdir. Bunlar gözlenemez ama var oldukları varsayılır. Bu VAE'ye benzer: orada da $z$ görülemiyordu. Benzer bir numarayla veri olasılığının varyasyonel alt sınırı büyütülür; bu, difüzyona gizli değişkenli model yorumu verir.
2. **Skor fonksiyonu:** Veri dağılımının skor fonksiyonu log-olasılığın $x$'e göre türevidir, $\nabla_x \log p_{data}(x)$. Her noktada yüksek olasılıklı bölgeleri gösteren bir vektör alanıdır. Bu bakışta difüzyon, farklı gürültü seviyeleri için bir skor fonksiyonu ailesi öğrenir; farklı bir formalizm olsa da benzer algoritmaya götürür.
3. **Stokastik diferansiyel denklemler:** Gürültü dağılımından veri dağılımına örnek taşıyan, sonsuz küçük adımlarla tanımlanmış bir diferansiyel denklem yazılır. Çıkarımda sinir ağı bu denklemi sayısal çözen bir integratörün parçası gibi davranır. Bu bakış, çıkarımda farklı sayısal integratörlerin kullanılmasına kapı açar. Rectified flow'daki gradyan inişine benzeyen adım, bu açıdan bakıldığında ileri Euler (forward Euler) integratörüdür.

> **Ek bilgi (derste anlatılmadı):** İleri Euler yönteminde $dx/dt = v(x, t)$ denklemi $x_{t - \Delta t} \approx x_t - \Delta t \cdot v(x_t, t)$ biçiminde adım adım çözülür. Rectified flow örneklemesinde $\Delta t = 1/T$ olduğundan bu, $x \leftarrow x - v_t/T$ güncellemesiyle aynıdır.

Sunumun sonunda özet olarak GAN'lar, difüzyon modelleri ve gizli difüzyon modelleri ele alındığı hatırlatıldı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:06): Koşullu üretken modelin öğrendiği $p(x \mid y)$ nasıl okunur ve neyi verir?

> **Cevap (derste verildi):** "Y koşulu altında X'in olasılığı" ya da "Y'ye göre X" diye okunur. $y$ bilinir (örneğin etiket "köpek"), model resim uzayındaki her resmin olasılığını verir. Hoca resim uzayının büyüklüğünü şöyle örnekledi: 24×24 boyutlu, 256 gri seviyeli basit bir resimde 576 piksel vardır, her piksel 256 değer alabilir. Bu kadar farklı resmin her birine bir olasılık atanır.
>
> Uzayın büyüklüğü (ara adım eklendi): $256^{24 \times 24} = 256^{576} = 2^{4608}$; bu sayı 1388 basamaklıdır (python ile hesaplandı).

**Soru 2** (ekrandan, 00:50:00): Slayttaki $p_\theta(x) = \int p_\theta(x, z)\,dz$ ifadesinde neden integral alınıyor?

> **Cevap (derste verildi):** Slayttaki sembol bozuk göründüğü için soruldu; integraldir. $z$ gözlenmediği için $z$ üzerinden integral alınarak marjinalleştirilir ve $x$'in olasılığı elde edilir.

**Soru 3** (ekrandan, 01:05:00): ELBO türetmesinde $\log p_\theta(x)$ neden $E_{z\sim q_\phi(z|x)}[\cdot]$ beklentisine sarılabiliyor?

> **Cevap (derste verildi):** Slayttaki gerekçe, $\log p_\theta(x)$'in $z$'ye bağlı olmamasıdır; $z$'ye bağlı olmayan bir ifadenin herhangi bir $z$ dağılımına göre beklentisi kendisine eşittir. Derste ayrıca eğitimin bir veri kümesi üzerinden yapıldığı ve beklentinin bu örnekler üzerinden alınabileceği yorumu da yapıldı.
>
> > **Ders sonrası not:** Derste yapılan "veri kümesi üzerinden beklenti" yorumu bu adımın gerekçesi değildir. Beklenti $x$ üzerinden değil, sabit bir $x$ için $z \sim q_\phi(z|x)$ üzerinden alınır; geçerli olmasının nedeni slayttaki gibi ifadenin $z$'ye bağlı olmamasıdır.

**Soru 4** (ekrandan, 01:45:00): GAN amacı neden iyi bir amaçtır? İç amacı en büyük yapan $D$ nedir?

> **Cevap (derste verildi, kanıtsız):** Herhangi bir $p_G$ için $D_G^*(x) = \dfrac{p_{data}(x)}{p_{data}(x) + p_G(x)}$; bu $D$ yerine konduğunda dış amaç $p_G = p_{data}$ iken en küçük olur. Slaytta kanıt verilmedi.

> **Çözüm (derste verilmedi):** İç amaç $\int \big[p_{data}(x)\log D(x) + p_G(x)\log(1 - D(x))\big]dx$ biçiminde yazılır. Her $x$ için $a = p_{data}(x)$, $b = p_G(x)$ olmak üzere $f(D) = a\log D + b\log(1-D)$ fonksiyonunun türevi $a/D - b/(1-D) = 0$ yapılırsa $D = a/(a+b)$ bulunur. Python ile $a = 0.3$, $b = 0.7$ için sayısal en büyük noktanın $D \approx 0.3 = a/(a+b)$ olduğu doğrulandı.

**Soru 5** (ekrandan, 02:05:00): Rectified flow eğitiminde ağ için optimal tahmin nedir?

> **Cevap (derste verildi):** Ortalama kare hatası altında en iyi tahmin koşullu ortalamadır: ağ, aynı $x_t$'yi üretebilecek tüm $(x, z)$ çiftleri için $v = z - x$'in ortalamasını, yani $E[z - x \mid x_t]$'yi tahmin eder. Tam gürültüde bu yön veri dağılımının ortasına, gürültüsüz uçta gürültü dağılımının ortasına işaret eder; ara seviyelerde birden fazla çift aynı $x_t$'yi verebildiğinden problem zorlaşır.

**Soru 6** (derste sözlü, 02:10:25): Gizli difüzyon modelinde kodlayıcı ve kod çözücü nasıl eğitilir?

> **Cevap (derste verildi):** Çoğu zaman bir VAE olarak eğitilir. VAE'nin bulanık yeniden yapılandırmalarını düzeltmek için kod çözücünün arkasına bir GAN ayırt edicisi eklenir. Böylece kodlayıcı, kod çözücü, ayırt edici ve gizli uzayda çalışan difüzyon modeli birlikte kullanılır.

## Dersin Toparlaması

Bu derste üretken modellerin temel mantığı ve dört ana ailesi işlendi. Ayırt edici modeller $p(y|x)$, üretken modeller $p(x)$, koşullu üretken modeller $p(x|y)$ öğrenir. Üretken modelde olasılık kütlesi için rekabet tüm görüntüler arasındadır; model anlamsız girdileri düşük olasılıkla reddedebilir. Taksonomi açık yoğunluk (otoregresif modeller tam, VAE yaklaşık) ve örtük yoğunluk (GAN doğrudan, difüzyon yinelemeli örnekleme) diye ikiye ayrılır. Otoregresif modeller zincir kuralı ve en büyük olabilirlikle tam olasılık verir ama yavaştır. VAE, hesaplanamayan $p_\theta(z|x)$ yerine bir kodlayıcı $q_\phi(z|x)$ öğrenir ve log-olabilirliğe bir alt sınır olan ELBO'yu büyütür; gizli uzay $z$ yorumlanabilir işlemlere izin verir. GAN, üretici ile ayırt edicinin minimax oyunudur; teoride $p_G = p_{data}$'ya ulaşır ama eğitimi kararsızdır.

Difüzyon modelleri gürültüyü adım adım gidererek örnek üretir. Rectified flow'da ağ $x_t = (1-t)x + tz$ noktasında $v = z - x$ hızını tahmin eder ve örnekleme küçük Euler adımlarıyla yapılır. CFG ile koşula uyum güçlendirilir; gizli difüzyon modelleri işlemi bir VAE+GAN kodlayıcısının gizli uzayında yaparak yüksek çözünürlüğü mümkün kılar; Diffusion Transformer'lar metinden görüntü ve metinden video sistemlerinin temelini oluşturur. Sunumlarda sonraki haftada görme ve dil (vision and language) konularının işleneceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
