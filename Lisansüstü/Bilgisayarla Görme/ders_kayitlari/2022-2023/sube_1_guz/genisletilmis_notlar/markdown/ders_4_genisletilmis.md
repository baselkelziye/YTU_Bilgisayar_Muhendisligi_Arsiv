# Ders 4 Genişletilmiş Notu: Sinir Ağlarının Eğitimi: Aktivasyon Fonksiyonları, Veri Ön İşleme, Ağırlık Başlatma ve Düzenlileştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Çerçevesi
- 2. Aktivasyon Fonksiyonları
- 3. Veri Ön İşleme
- 4. Ağırlık Başlatma
- 5. Aşırı Öğrenme ve Düzenlileştirme
- 6. Dropout
- 7. Veri Artırma
- 8. Diğer Düzenlileştirme Yöntemleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Çerçevesi

Ders, bir önceki derste görülen CNN mimarilerinin (AlexNet, ZFNet, VGG, GoogLeNet, ResNet) ardından sinir ağlarının nasıl eğitileceğine geçer. Hoca dersi açık ders slaytları (Justin Johnson, Lecture 10) üzerinden yürütür ve slaytları okuyup yorumlar; bazı slaytları ilk kez gördüğünü, emin olmadığı yerlerde öğrencilerin ilgili makalelere bakmasını söyler.

Slaytta eğitim konusu üç başlığa ayrılır (ekrandan, 00:10:00):

- Tek seferlik kurulum: aktivasyon fonksiyonları, veri ön işleme, ağırlık başlatma, düzenlileştirme. Bu ders yalnız bu başlığı işler.
- Eğitim dinamikleri: öğrenme oranı planları, büyük yığınla eğitim, hiperparametre optimizasyonu.
- Eğitim sonrası: model toplulukları (ensemble), transfer öğrenme.

## 2. Aktivasyon Fonksiyonları

### 2.1 Yapay nöron

Yapay sinir ağındaki birim, biyolojik sinir hücresine benzetilir. Nörona başka nöronlardan ya da doğrudan girişten değerler gelir; her giriş kendi ağırlığıyla çarpılır, nöronun içinde bu çarpımlar toplanır ve bir bias eklenir. Toplam doğrusal olmayan bir fonksiyondan geçirilir ve sonucu nöronun çıktısı olur. Bu doğrusal olmayan fonksiyona aktivasyon fonksiyonu denir. Önceki derslerde ReLU görülmüştü; literatürde ayrıca sigmoid, tanh, Leaky ReLU, ELU, SELU, GELU gibi pek çok aktivasyon vardır.

### 2.2 Sigmoid

Sigmoid $\sigma(x)=1/(1+e^{-x})$ olarak tanımlanır ve değerleri $(0,1)$ aralığına sıkıştırır (ekrandan, 00:15:00). Belli bir noktadan sonra iki yanda da hızla düzleşir. Popüler olmasının nedeni, gerçek sinir hücrelerindeki "ateşleme oranına" (sinyal gönderme oranına) benzetilebilmesi, yani biyolojik olarak makul görünmesidir. Zamanla eğitimde üç sorunu fark edilmiştir.

**Sorun 1: Gradyanı öldürmesi.** Geri yayılımda önce ileri yönde hesap yapılır, sonra gradyanlar geriye dağıtılır. Bir kapıdan aşağı gönderilen gradyan, yukarıdan gelen gradyan ile kapının yerel gradyanının çarpımıdır:

$$\frac{\partial L}{\partial x}=\frac{\partial \sigma}{\partial x}\,\frac{\partial L}{\partial \sigma}$$

$x=-10$ civarında sigmoidin eğimi çok düşüktür, yani $\partial\sigma/\partial x\approx0$. Bu yüzden aşağı giden gradyan da sıfıra yakın olur ve sigmoidin altındaki bütün katmanlara giden gradyanlar küçülür. Gradyanın büyüklüğü optimizasyonda ne kadar hareket edileceğini belirlediği için ağırlıklar pek değişmez. $x=10$'da da eğri düzleştiği için aynı durum vardır. $x=0$ civarında ise eğri yaklaşık doğrusal çalışır ve gradyan akar. Pratikteki asıl sorun budur: doygun bölgelerde gradyanlar yok olur ve ağın ilk katmanları eğitilemez.

**Sorun 2: Sıfır merkezli olmaması.** Slayt, doğrusal olmayan fonksiyonun hep pozitif olduğu durumu inceler (ekrandan, 00:20:00):

$$h_i^{(\ell)}=\sum_j w_{i,j}^{(\ell)}\,\sigma\!\left(h_j^{(\ell-1)}\right)+b_i^{(\ell)}$$

Burada $h_i^{(\ell)}$, $\ell$. katmandaki gizli vektörün aktivasyondan önceki $i$. elemanıdır; $w^{(\ell)}$ ve $b^{(\ell)}$ o katmanın ağırlık ve bias'ıdır. Bir önceki katmanın çıktıları da aynı aktivasyondan geçtiği için hep pozitiftir. Bir ağırlığın türevi, yerel gradyan (pozitif olan $\sigma(h_j^{(\ell-1)})$) ile yukarıdan gelen gradyanın çarpımıdır. Dolayısıyla bu katmandaki tüm $w_{i,j}$ gradyanları yukarıdan gelen $\partial L/\partial h_i^{(\ell)}$ ile aynı işaretlidir; işareti yalnız yukarıdan gelen gradyan belirler.

Hoca bunu bir boyutlu bir gradyan inişi çizimiyle açıklar: başlangıç noktasından optimuma doğru yavaş yavaş, doğru yönde adım atmak isteriz. Gradyanların izinli yönleri kısıtlıysa bir bu yöne bir öbür yöne giderek, "iki ileri bir geri" gibi ilerleriz. Slayttaki iki boyutlu çizimde izinli güncelleme yönleri yalnız "hepsi pozitif" ve "hepsi negatif" çeyreklerdir; optimal ağırlık vektörü başka bir yöndeyse güncellemeler zigzag çizer.

Slayt sonra bunun çok da kötü olmadığını söyler: bu durum tek bir görüntüyle eğitimde ortaya çıkar; sinir ağı eğitiminde genelde mini-batch kullanıldığı için zigzag azalır. Batch normalization da bu sorunun çözümüne yardımcı olur ve kuvvetle tavsiye edilir.

**Sorun 3: Üstel fonksiyonun maliyeti.** $e^{-x}$ hesabı biraz pahalıdır. Ancak GPU'larda işlem hızını belirleyen asıl etkenin işlemlerin maliyeti değil GPU belleğine erişim olduğu gözlemlenmiştir; bu yüzden GPU kullanılıyorsa bu maliyet önemsizdir, çok basit cihazlarda sorun olabilir.

### 2.3 Tanh

Tanh değerleri $[-1,1]$ aralığına sıkıştırır ve sıfır merkezlidir (ekrandan, 00:25:00). Ancak yine doygunlukta gradyanı öldürür: $x$ büyük değerler aldığında gradyanlar sıfırlanır, aşağı doğru tüm gradyanlar sıfır gider ve eğitim zorlaşır.

> **Ders sonrası not:** Hoca tanh'ı "sigmoidin yarım birim aşağı alınmış hali" olarak tarif etti. Tanh yalnız aşağı kaydırılmış değil, aynı zamanda ölçeklenmiş bir sigmoiddir: $\tanh(x)=2\sigma(2x)-1$.

### 2.4 ReLU

ReLU (Rectified Linear Unit) $f(x)=\max(0,x)$ olarak tanımlanır: $x\le0$ iken $f(x)=0$, $x>0$ iken $f(x)=x$ (ekrandan, 00:30:00). Özellikleri:

- Pozitif bölgede doymaz (sigmoid gibi belli bir değerde düzleşmez).
- Hesabı çok kolaydır: bir matristeki negatif değerlere sıfır atamak yeterlidir.
- Pratikte sigmoid ve tanh'a göre çok daha hızlı yakınsar. Bu yüzden önerilen fonksiyondur; sigmoid ve tanh artık pek kullanılmaz.
- Çıktısı sıfır merkezli değildir.

Hoca türevi parçalı fonksiyon üzerinden yazar:

$$f(x)=\begin{cases}x, & x>0\\ 0, & x\le 0\end{cases}\qquad f'(x)=\begin{cases}1, & x>0\\ 0, & x<0\end{cases}$$

$x$ pozitifken sorun yoktur. Negatifken ise sigmoiddeki sorun burada da vardır: aşağı giden gradyanlar sıfır olur. $x=0$'da fonksiyonun kırığı vardır ve türev tanımsızdır; hoca pratikte türevin sıfır atanıp geçildiğini düşündüğünü söyler.

Negatif bölgede gradyan sıfır olduğu için bazı nöronların hiç güncellenmeme şüphesi vardır ("ölü ReLU"). Bunu önlemek için ReLU nöronları küçük pozitif bias'larla başlatılabilir: $Wx+b$'deki $b$ biraz pozitif seçilirse ReLU'ya giren değerlerin daha çoğu pozitif olur.

### 2.5 Leaky ReLU ve Parametrik ReLU

Leaky ReLU, ReLU'daki sıfırlanma sorunu için geliştirilmiştir: $f(x)=\max(\alpha x,x)$; $\alpha$ bir hiperparametredir ve sıklıkla $\alpha=0.1$ seçilir (ekrandan, 00:35:00). Negatif bölgede gradyan sıfır değil $\alpha$'dır, dolayısıyla nöron "ölmez". Slayttaki özellikler: doymaz, hesabı verimlidir, pratikte sigmoid/tanh'tan çok daha hızlı yakınsar (ör. 6 kat), ölmez.

Hoca önce $\alpha$'nın negatif olması gerektiğini düşünür, sonra grafikte $x=-10$'da $y=-1$ olduğunu görür: negatif bölgedeki eğim de pozitiftir. Fonksiyon her yerde pozitif eğimlidir; negatif değerleri yine negatif değerlere, ama 0.1 gibi küçük bir eğimle küçülterek eşler.

"Neden 0.1, neden 0.2 değil?" sorusuna bir cevap Parametrik ReLU'dur (PReLU): formül aynıdır, ama $\alpha$ bir parametre yapılır ve geri yayılımla öğrenilir. Hoca, slaytlarda her yöntem için ilgili makalenin verildiğini, ayrıntılara oradan bakılabileceğini hatırlatır.

### 2.6 ELU ve SELU

ELU (Exponential Linear Unit) yine ReLU'ya benzer, ama negatif bölgede sıfıra yapışmak yerine üstel bir eğriyle doyar. Böylece çıktıların ortalaması sıfıra daha yakındır, çıktılar her zaman pozitif değildir. Negatif doygunluk bölgesi gürültüye karşı dayanıklılık sağlar; hoca bunu "negatif değerler iyi olmayan çıktılar gibi düşünülebilir" diye yorumlar. Sıfırda kırık yoktur, her yerde türevlenebilir. Negatif bölgedeki üstel hesap biraz pahalıdır.

SELU (Scaled Exponential Linear Unit) ELU'ya çok benzer. ELU'da $\alpha=1$ alınmıştır, ama bu sonuçta bir hiperparametredir. SELU'yu öneren çalışmada $\lambda$ ve $\alpha$ parametreleri için derin ağlarda daha iyi sonuç veren özel değerler bulunmuştur; bu değerlerle batch normalization'a gerek kalmadan "Deep SELU Network" denen ağlar eğitilebilir. Hoca, bu sonucun türetilmesinin makalede 91 sayfa sürdüğünü aktarır.

> **Ek bilgi (derste anlatılmadı):** ELU genelde $f(x)=x$ ($x>0$), $f(x)=\alpha(e^x-1)$ ($x\le0$) olarak yazılır. SELU bunun $\lambda$ ile ölçeklenmiş halidir; önerilen değerler büyük olasılıkla $\alpha\approx1.6733$ ve $\lambda\approx1.0507$'dir. Bu değerler, katmandan katmana aktivasyonların ortalamasını 0'a ve varyansını 1'e doğru çeken ("self-normalizing") bir yapı verir.

### 2.7 GELU

GELU (Gaussian Error Linear Unit) grafiği ReLU'ya benzer, ama sıfırın hemen solunda biraz aşağı iner, sonra yükselir ve bir noktadan sonra doğruya dönüşür (ekrandan, 00:40:00). Fikri şudur: girişi rastgele 0 ya da 1 ile çarpmak; büyük değerlerin 1 ile, küçük değerlerin 0 ile çarpılma olasılığı daha yüksektir. Buna veriye bağlı dropout (data-dependent dropout) denir. Sonra bu rastgeleliğin beklenen değeri alınır:

$$X\sim N(0,1),\qquad \mathrm{gelu}(x)=x\,P(X\le x)=\frac{x}{2}\left(1+\mathrm{erf}\!\left(\frac{x}{\sqrt2}\right)\right)\approx x\,\sigma(1.702x)$$

Yani standart normal dağılımdan çekilen bir $X$'in $x$'ten küçük olma olasılığı $x$ ile çarpılır. GELU Transformer mimarilerinde (BERT, GPT, ViT) çok yaygındır. Hoca bu slayt üzerinde biraz daha araştırma yapılması gerektiğini, erf fonksiyonundan da emin olmadığını söyler ve öğrencilere konuya kendilerinin bakmasını önerir.

> **Ek bilgi (derste anlatılmadı):** $\mathrm{erf}$, Gauss hata fonksiyonudur ve standart normal dağılımın birikimli dağılım fonksiyonu $\Phi(x)=\frac12\left(1+\mathrm{erf}(x/\sqrt2)\right)$ biçiminde yazılır; bu yüzden $\mathrm{gelu}(x)=x\,\Phi(x)$'tir. Yaklaşım $x\sigma(1.702x)$ tam değere yakındır: python ile $x=1$ için tam değer 0.8413, yaklaşık değer 0.8458 çıkar.

### 2.8 Aktivasyonların karşılaştırılması

Bir çalışmada (Ramachandran ve ark., 2018) CIFAR-10 üzerinde ResNet, Wide ResNet ve DenseNet ağları ReLU, Leaky ReLU, Parametric ReLU, Softplus, ELU, SELU, GELU ve Swish ile eğitilmiştir (ekrandan, 00:45:00). Slayttaki doğruluklar (%):

| Ağ | ReLU | Leaky ReLU | PReLU | Softplus | ELU | SELU | GELU | Swish |
|---|---|---|---|---|---|---|---|---|
| ResNet | 93.8 | 94.2 | 94.1 | 94.6 | 94.1 | 93.0 | 94.3 | 94.7 |
| Wide ResNet | 95.3 | 95.6 | 95.1 | 94.9 | 94.1 | 93.2 | 95.5 | 95.5 |
| DenseNet | 94.8 | 94.7 | 94.5 | 94.7 | 94.4 | 93.9 | 94.8 | 94.8 |

Hoca öğrencilere kesin bir kazanan görüp görmediklerini sorar: kesin bir kazanan yoktur; bir ağda Swish, bir başkasında Softplus ya da Leaky ReLU önde çıkar.

> **Hocanın vurgusu:** Özetle bu konuya çok kafa yormaya gerek yok: ReLU kullanın. Çok küçük bir iyileştirme bile sizin için çok önemliyse diğer türevleri tek tek deneyebilirsiniz. Yeni mimariler ReLU yerine biraz GELU kullanıyor, ama kazanımlar çok büyük değil.

## 3. Veri Ön İşleme

### 3.1 Sıfır merkezleme ve normalizasyon

Veri $N\times D$ boyutlu bir matris olarak düşünülür: $N$ gözlem (her satır bir gözlem, ör. bir görüntü) ve her gözlemde $D$ boyut. İlk adım, her sütunun (boyutun) ortalamasını hesaplayıp tüm veriden çıkarmaktır; veri böylece sıfır merkezli olur. İkinci adım her boyutu kendi standart sapmasına bölmektir; buna normalize edilmiş veri denir. Hoca bunu istatistikteki standart normal dağılıma dönüştürmeye benzetir: ortalama çıkarılır, standart sapmaya bölünür; verinin dağınıklığı normalize olur.

Neden sıfır ortalamalı veri istenir? Slayt 2.2'deki durumu hatırlatır (ekrandan, 00:50:00): bir nörona giriş hep pozitifse ağırlıkların gradyanları ya hep pozitif ya hep negatif olur. İlk katmanın girişi veridir; veri sıfır ortalamalı değilse aynı sorun ilk katmanda ortaya çıkar.

### 3.2 PCA ve beyazlatma

Bazen PCA (Principal Component Analysis) uygulanır. PCA verideki doğal eksenleri bulur; veri bu eksenlere izdüşürülür ve bu eksenler sanki $x$ ve $y$ eksenleriymiş gibi çalışılır. Böylece verideki korelasyon yok edilir; çok boyutlu problemlerde daha önemli boyutlar seçilebilir. Hoca bunun klasik bilgisayarlı görmede kullanıldığını, derin öğrenmede pek görmediğini söyler. Beyazlatma (whitening), kovaryans matrisini birim matrise çevirmektir; hoca nasıl yapıldığını bilmediğini ve bakılabileceğini söyler.

> **Ek bilgi (derste anlatılmadı):** Beyazlatma genelde PCA'nın devamıdır: sıfır merkezli veri kovaryans matrisinin özvektörlerine izdüşürülür (ilişkisizleştirme), sonra her boyut ilgili özdeğerin kareköküne bölünür. Sonuçta her boyutun varyansı 1, boyutlar arası kovaryans 0 olur; yani kovaryans matrisi birim matristir.

### 3.3 Normalizasyon optimizasyonu neden kolaylaştırır?

Normalizasyon yapılmamış veri, örneğin tamamen negatif bölgede, orijinden uzakta durabilir. Ağırlık matrisi değişince sınıflayıcının (karar doğrusunun) yeri değişir; orijin yakınındaki küçük bir dönme, uzaktaki veri bölgesinde kocaman bir kaymaya denk gelir. Yani ağırlıkta küçük bir değişiklik kaybı çok değiştirir ve optimizasyon zorlaşır. Normalize edilmiş veri merkeze yaklaşır; ağırlıklardaki küçük değişikliklere kayıp daha az duyarlı olur.

### 3.4 Görüntüler için ön işleme

Slayt CIFAR-10'daki $[32,32,3]$ görüntüleri örnek alır (ekrandan, 00:55:00):

- Ortalama görüntüyü çıkarma (ör. AlexNet): eğitim kümesinin ortalama görüntüsü bir $[32,32,3]$ dizisidir; her görüntüden çıkarılır.
- Kanal başına ortalamayı çıkarma (ör. VGGNet): her renk kanalı için bir ortalama, yani 3 sayı.
- Kanal başına ortalamayı çıkarıp kanal başına standart sapmaya bölme (ör. ResNet): yine 3'er sayı.
- PCA ya da beyazlatma görüntülerde yaygın değildir.

Hoca kanalın, ağdaki ara görüntülerden (kanallardan) her biri olduğunu hatırlatır; ResNet'teki işlem, kanalın bütün piksellerinden kanal ortalamasını çıkarıp kanal standart sapmasına bölmektir.

> **Hocanın vurgusu:** Eğitimde ortalama görüntüyü çıkardıysanız, modeli kullanırken bunu unutmamalısınız: test görüntüsünden de aynı ortalama görüntüyü çıkarmalı, aynı işlemleri yapmalısınız ki aynı sonucu bulasınız.

> **Ders sonrası not:** Hoca "AlexNet'te 32×32×3'lük CIFAR-10 veri seti" dedi. Slaytta CIFAR-10 yalnız örnektir ("e.g. consider CIFAR-10 example"); AlexNet büyük olasılıkla ImageNet üzerinde eğitilmişti ve ortalama görüntü o veri kümesinden hesaplanmıştı.

## 4. Ağırlık Başlatma

### 4.1 Sıfırla ve küçük rastgele sayılarla başlatma

Slaytın sorusu: tüm ağırlıkları ve bias'ları sıfır başlatırsak ne olur? Tüm çıkışlar sıfır olur, tüm gradyanlar aynı olur; simetri kırılmaz (nöronlar birbirinden farklılaşamaz). Bu iyi bir fikir değildir.

İkinci fikir, küçük rastgele sayılar atamaktır: ortalaması 0, standart sapması 0.01 olan Gauss dağılımından. Python'da `W = 0.01 * np.random.randn(Din, Dout)` yazılır; `randn` istenen satır ve sütun sayısında standart normal değerler üretir, 0.01 ile çarpmak standart sapmayı 0.01 yapar. Bu küçük ağlarda çalışır, ama derin ağlarda sorun çıkarır.

### 4.2 Aktivasyon istatistikleri deneyi

Sorunu görmek için slayt şu programı verir (ekrandan, 01:15:00):

```python
dims = [4096] * 7      # Forward pass for a 6-layer net with hidden size 4096
hs = []
x = np.random.randn(16, dims[0])
for Din, Dout in zip(dims[:-1], dims[1:]):
    W = 0.01 * np.random.randn(Din, Dout)
    x = np.tanh(x.dot(W))
    hs.append(x)
```

Hoca kodu satır satır açıklar:

- `[4096] * 7`, her biri 4096 olan 7 elemanlı bir liste üretir; 7 boyut 6 katmanı tanımlar.
- `hs` boş bir listedir; ara katman çıktıları istatistik için buraya eklenir.
- `x`, 16 satır ve 4096 sütunlu rastgele bir giriştir. Hoca `randn`'ın belgesine bakarak ilk argümanın satır, ikincisinin sütun sayısı olduğunu doğrular.
- `zip(dims[:-1], dims[1:])` iki listeyi yan yana dizer; ardışık katmanların $(D_{in},D_{out})$ çiftleri elde edilir.
- Her katmanda 0.01 standart sapmalı `W` üretilir, `x.dot(W)` alınır ve tanh'tan geçirilir. Matematikte $Wx$ yazılır ve $x$ bir sütun vektörüdür; burada ise veri kümesinin her satırı bir gözlem olduğu için $x$ satır matrisidir ve çarpım `x.dot(W)` biçiminde yazılır, aynı hesaba gelir.

Katman çıktılarının istatistikleri (ekrandan, 01:20:00):

| Katman | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Ortalama | 0.00 | 0.00 | 0.00 | 0.00 | 0.00 | 0.00 |
| Std | 0.49 | 0.29 | 0.18 | 0.11 | 0.07 | 0.05 |

Ortalama hep sıfırdır, ama standart sapma katman katman küçülür; ara katman değerleri sıfıra doğru evrilir.

> **Hocanın vurgusu:** Bu önemli bir nokta, not alın: derin ağ katmanlarında tüm aktivasyonlar sıfıra gider. Aktivasyonlar çok küçükse gradyanlar $dL/dW$ da sıfıra yakın olur ve öğrenme olmaz.

Daha büyük bir standart sapma (0.05) denendiğinde bu kez aktivasyonlar doygunluk bölgelerine (−1 ve 1'e) yığılır ve yine öğrenme olmaz. Doğru sayıyı tutturmak gerekir.

Hoca öğrencilere bu kodu kendilerinin de yazıp denemelerini önerir.

### 4.3 Xavier başlatma

Önerilen yöntem Xavier başlatmadır (Glorot ve Bengio, 2010): standart sapma $1/\sqrt{D_{in}}$ alınır, yani giriş boyutuna (özellik sayısına) bağlıdır (ekrandan, 01:25:00):

```python
W = np.random.randn(Din, Dout) / np.sqrt(Din)
```

Bu durumda katman çıktılarının standart sapması 0.63, 0.49, 0.41, 0.36, 0.32, 0.30 olur; aktivasyonlar tüm katmanlarda güzel ölçeklenir ve dağılımlar daha uzun süre geniş kalır.

Konvolüsyon katmanında $D_{in}$ yerine $K^2\cdot C_{in}$ (çekirdek boyutunun karesi çarpı giriş kanalı sayısı) konur. Örnek: RGB görüntüde $5\times5$ konvolüsyon için $D_{in}=3\cdot5\cdot5=75$.

**Türetme.** Amaç, girişteki değerlerin varyansının çıkıştaki değerlerin varyansına eşit olmasıdır. $y=\sum_{i=1}^{D_{in}}x_iw_i$ için her iki tarafın varyansı alınır. $x_i$ ve $w_i$ bağımsız ve sıfır ortalamalı varsayılırsa:

$$\mathrm{Var}(y)=D_{in}\,\mathrm{Var}(x_iw_i)=D_{in}\,\mathrm{Var}(x)\,\mathrm{Var}(w)$$

$\mathrm{Var}(w)=1/D_{in}$ seçilirse $\mathrm{Var}(y)=\mathrm{Var}(x)$ olur.

> **Ders sonrası not:** Hoca, "sabit sayı varyansın dışına karesiyle çıkar" diye düşünerek burada $D_{in}$'in karesi olması gerektiğini söyledi. Doğrusu: $D_{in}$ bir çarpan değil, toplanan bağımsız terim sayısıdır; bağımsız terimlerin varyansları toplanır ve sonuç $D_{in}\mathrm{Var}(x)\mathrm{Var}(w)$ olur. Slayttaki $\mathrm{Var}(w)=1/D_{in}$, yani $\mathrm{std}=1/\sqrt{D_{in}}$ doğrudur.

### 4.4 Kaiming / MSRA başlatma

Xavier, sıfır merkezli bir aktivasyon fonksiyonu (tanh gibi) varsayılarak türetilmiştir. ReLU negatif değerleri sıfırladığı için giriş-çıkış varyansı eşitliğini korumak üzere 2015'te bir düzeltme önerilmiştir (He ve ark.): $\mathrm{std}=\sqrt{2/D_{in}}$ (ekrandan, 01:30:00). Slayttaki ReLU'lu deneyde (`x = np.maximum(0, x.dot(W))`) tüm katmanlarda ortalama 0.55-0.57, standart sapma 0.81-0.83 civarında kalır; aktivasyonlar güzel ölçeklenir.

> **Ek bilgi (derste anlatılmadı):** Kaiming slaytındaki kodda `W` satırı hâlâ `/ np.sqrt(Din)` olarak görünüyor; başlıktaki düzeltmeye uygun kod büyük olasılıkla `W = np.random.randn(Din, Dout) * np.sqrt(2 / Din)` olmalıdır. Faktör 2'nin sezgisi: ReLU girişlerin yaklaşık yarısını sıfırladığı için çıkışın ikinci momenti yarıya iner; ağırlık varyansı iki katına çıkarılarak bu telafi edilir.

### 4.5 Artık (residual) ağlarda başlatma

Artık ağlarda bloğun çıkışına girişi ($x$) de eklenir. Bu yüzden çıkışın varyansı girişinkinden büyüktür ve her blokta varyans büyür. 2019'daki bir çalışmanın önerisi: bloktaki ilk konvolüsyonu MSRA ile, ikinci konvolüsyonu sıfırla başlatmak. Böylece blok başlangıçta birim fonksiyon gibi davranır ve girişteki varyans çıkıştakine eşit olur.

Genel ders: yeni bir sinir ağı mimarisi tasarlıyorsanız varyansı katmanlar boyunca sabit tutacak şekilde başlatma yapmanız gerekir. Hoca, doğru başlatmanın 2010'dan beri süren bir araştırma alanı olduğunu (slaytta "All you need is a good init" gibi çalışmalar listelenir) ve yüksek lisans/doktora yapan öğrenciler için bir araştırma konusu ya da konunun bir parçası olabileceğini söyler.

## 5. Aşırı Öğrenme ve Düzenlileştirme

### 5.1 Aşırı öğrenme ve doğrulama kümesi

Model artık eğitilebiliyor ama aşırı öğreniyor (overfit). Aşırı öğrenme, modelin eğitim kümesinde çok iyi sonuç verip yeni verilerde genelleyememesidir; ağ veriyi ezberler. Veri kümesi eğitim, doğrulama (validation) ve test kısımlarına bölünür (ekrandan, 01:35:00). Hocanın gördüğü kadarıyla doğrulama kümesi iki amaçla kullanılır:

- Hiperparametre optimizasyonu: örneğin Leaky ReLU'daki $\alpha$'nın ya da katman sayısının en iyi değerini seçmek.
- Aşırı öğrenmeyi izlemek: eğitim kümesindeki başarı artarken doğrulama kümesiyle arasındaki fark gittikçe açılıyorsa ağ ezberliyordur.

Slaytta iki grafik vardır: eğitim kaybı ve doğruluk (ekrandan, 01:40:00). Eğitim kaybı grafiği bir saçılım grafiğidir: yatay eksende yineleme sayısı (0-20000), her nokta bir mini-batch'in kaybıdır. Doğruluk grafiğinde eğitim doğruluğu 0.5'ten yaklaşık 0.74'e çıkarken doğrulama doğruluğu yaklaşık 0.55'te kalır; aradaki büyük fark aşırı öğrenmeyi gösterir ve düzenlileştirme gerektirir. Hoca, doğruluk eğrisindeki her noktanın son birkaç mini-batch'in ortalaması olabileceğini düşündüğünü ama emin olmadığını belirtir.

### 5.2 Kayba düzenlileştirme terimi

Düzenlileştirme (regularization), aşırı öğrenmeyi engellemek için yapılan uygulamalardır. Bunlardan biri, normal kayıp fonksiyonuna ağırlıkların bir fonksiyonu ile bir katsayının çarpımından oluşan bir terim eklemektir:

$$L=\frac1N\sum_{i=1}^{N}L_i\big(f(x_i,W),y_i\big)+\lambda R(W)$$

- L2 düzenlileştirme: $R(W)=\sum_k\sum_l W_{k,l}^2$; tüm ağırlıkların kareleri toplanır. Buna weight decay de denir ve çok sık kullanılır.
- L1 düzenlileştirme: $R(W)=\sum_k\sum_l |W_{k,l}|$; ağırlıkların mutlak değerleri toplanır.
- Elastic net: L1 ile L2'nin birleşimi; biri doğrudan, diğeri bir $\beta$ katsayısıyla ağırlıklandırılıp eklenir.

## 6. Dropout

### 6.1 Eğitim zamanı

Dropout'ta her ileri geçişte (her çıkış hesabında) bazı nöronların çıkışları rastgele sıfıra eşitlenir. Bunun için bir olasılık hiperparametresi kullanılır; 0.5 çok yaygındır, yani her ileri geçişte nöronların yaklaşık yarısı kullanılmaz. Slayttaki ağ çiziminde çarpıyla işaretli nöronlar susturulmuştur.

Slayttaki örnek kod (ekrandan, 01:45:00):

```python
p = 0.5  # probability of keeping a unit active. higher = less dropout

def train_step(X):
  """ X contains the data """
  # forward pass for example 3-layer neural network
  H1 = np.maximum(0, np.dot(W1, X) + b1)
  U1 = np.random.rand(*H1.shape) < p  # first dropout mask
  H1 *= U1  # drop!
  H2 = np.maximum(0, np.dot(W2, H1) + b2)
  U2 = np.random.rand(*H2.shape) < p  # second dropout mask
  H2 *= U2  # drop!
  out = np.dot(W3, H2) + b3
  # backward pass: compute gradients... (not shown)
  # perform parameter update... (not shown)
```

Hocanın açıklaması: önce $W_1$ ile $X$'in çarpımı alınır, bias eklenir ve ReLU (maksimum) uygulanarak $H_1$ elde edilir. Sonra çıkışların bir kısmını yok etmek için bir maske oluşturulur: `np.random.rand` 0 ile 1 arasında değerler döndürür; değer $p$'den küçükse maskede 1 (doğru), değilse 0 (yanlış) olur. Çıkış maskeyle çarpılınca sıfırlılar gider, birliler kalır. Aynı işlem ikinci katmanda yapılır; son katmanda ReLU yoktur, doğrusal bir katmanla çıkış alınır.

> **Hocanın vurgusu:** Bu tarz programlama çok iyi bir tarzdır ve modern Python'da kullanılmalıdır. Bunu iki iç içe for döngüsüyle bütün pikselleri dolaşıp olasılıkla sıfır vererek yapmayın; bir maske hazırlayıp maskeyle işlem yapın. Belirli bir olasılıkla değer seçmek için güzel bir örnektir.

> **Ders sonrası not:** Slayttaki kodda $p$ "bir birimi aktif tutma olasılığı" olarak tanımlıdır (büyük $p$ daha az dropout demektir); hoca yer yer $p$'yi "dışta kalma olasılığı" diye andı. $p=0.5$ iken iki tanım aynı sonucu verir.

### 6.2 Dropout neden işe yarar?

Slayttaki iki yorum:

- Ağ yedekli (redundant) bir temsil öğrenmeye zorlanır: aynı özellik birkaç farklı yerde öğrenilir. Bu, özelliklerin birbirine bağımlı biçimde birlikte uyum sağlamasını (co-adaptation) engeller.
- Dropout, ağırlıkları paylaşan büyük bir model topluluğunu (ensemble) eğitmek gibidir. Topluluk yöntemlerinde aynı eğitim kümesinde örneğin 10 farklı model eğitilir, test görüntüsü 10 modele de verilir ve çıktılar birleştirilir: sınıflamada en çok oyu alan sınıf, regresyonda ortalama gibi. Dropout'ta her ileri geçişte farklı nöronlar düştüğü için her seferinde farklı bir alt ağ eğitilir; sonuçta çok sayıda ağ içeren bir topluluk eğitilmiş olur.

### 6.3 Test zamanı

Eğitimde ağın rastgele bir kısmı kullanılmadığı için çıktı rastgeledir: $y=f_W(x,z)$, burada $z$ rastgele maskedir. Testte bu rastgeleliğin ortalaması alınmalıdır: $y=f(x)=E_z[f(x,z)]=\int p(z)f(x,z)\,dz$. Sürekli olasılıkta beklenen değer, fonksiyonun olasılıkla çarpılıp integralinin alınmasıdır. Bu integral doğrudan alınmadan yaklaşılmak istenir; bunun için tek bir nörona bakılır.

**İki girişli nöron örneği** ($p=0.5$). Nöronun toplamı $a=w_1x+w_2y$'dir.

- Test zamanında: $E[a]=w_1x+w_2y$.
- Eğitim zamanında dört durum vardır ve her biri 1/4 olasılıklıdır:

$$E[a]=\frac14(w_1x+w_2y)+\frac14(w_1x+0y)+\frac14(0x+0y)+\frac14(0x+w_2y)=\frac12(w_1x+w_2y)$$

Yani eğitimde nöronun çıktısının ortalamada yarısı alınır. Bu yüzden test zamanında aktivasyonlar dropout olasılığıyla çarpılır (ekrandan, 01:55:00):

```python
def predict(X):
  # ensembled forward pass
  H1 = np.maximum(0, np.dot(W1, X) + b1) * p  # NOTE: scale the activations
  H2 = np.maximum(0, np.dot(W2, H1) + b2) * p  # NOTE: scale the activations
  out = np.dot(W3, H2) + b3
```

Slayttaki kural: testte tüm nöronlar her zaman aktiftir; aktivasyonlar, her nöron için "test zamanındaki çıktı = eğitim zamanındaki beklenen çıktı" olacak şekilde ölçeklenmelidir.

### 6.4 Inverted dropout

Daha sık kullanılan biçim inverted dropout'tur: ölçekleme test yerine eğitimde yapılır. Maske oluşturulurken $p$'ye bölünür; $p=0.5$ için bu, kalan değerleri 2 ile çarpmak demektir (değerlerin yarısı atıldığı için). Ölçekleme eğitimde yapıldığı için test zamanında ağ doğrudan, dropout düşünülmeden kullanılabilir.

### 6.5 Dropout hangi mimarilerde kullanılır?

AlexNet ve VGG'de parametrelerin çoğu tam bağlantılı katmanlardadır ve dropout genelde orada uygulanır (ekrandan, 02:00:00). Slayttaki grafik AlexNet ile VGG-16'nın katman başına parametre sayılarını gösterir; parametreler büyük ölçüde fc6 ve fc7'de toplanır ve "Dropout here!" diye işaretlidir. Sonraki mimariler (GoogLeNet, ResNet vb.) son katmanlarda işlemi hızlandırmak için tam bağlantılı katman yerine global ortalama havuzlama kullanır ve dropout kullanmaz. Bu yüzden dropout bugün popülerliğini biraz yitirmiştir; ama tam bağlantılı bir katman kullanacaksanız önemli bir araçtır.

### 6.6 Genel düzenlileştirme kalıbı

Düzenlileştirmenin genel yaklaşımı: eğitimde bir rastgelelik eklemek (dropout'ta rastgele nöronları atmak gibi), testte bu rastgeleliğin ortalamasını almak. ResNet ve sonrasında dropout kullanılmaz, ama L2 weight decay ve batch normalization kullanılır. Batch normalization'da mini-batch içinde ortalama sıfıra, standart sapma bire yaklaştırılır; "yaklaşık" denmesinin nedeni, normalize edilen değerlerin sonra öğrenilen parametrelerle tekrar çarpılması, böylece ağın sıfırdan ve birden biraz uzaklaşmasına izin verilmesidir. Batch normalization da eğitimde mini-batch istatistiklerine bağlı bir rastgelelik taşır ve testte sabit istatistikler kullanır, yani bu kalıba uyar.

> **Hocanın vurgusu:** Bir tür batch normalization ve L2 gibi bir weight decay uygulamak çok standarttır; bunları uygulamanız gerekir.

## 7. Veri Artırma

### 7.1 Temel fikir

Hoca "augmentation" teriminin Türkçesinin "veri büyütme" olarak geçtiğini söyler. Normal eğitimde görüntü ve etiketi ("kedi") yüklenir, CNN'e verilir ve kayıp hesaplanır (ekrandan, 02:15:00). Veri artırmada orijinal verinin yanında ona uygulanan dönüşümler de kullanılarak veri miktarı artırılır. CNN gibi modeller zaten veriye açtır; ayrıca farklı verilerle eğitildiği için ağ daha iyi genelleme yapar.

Örnekler:

- Yatay çevirme: kedi görüntüsünü sağdan sola çevirmek. İnsan birini kedi olarak tanıyorsa çevrilmişini de kedi olarak tanır.
- Rastgele kırpma ve ölçekleme: orijinal görüntünün rastgele bölgeleri kesilip yine "kedi" etiketiyle eğitime sokulur; insan kedinin yalnız bir kısmını görse de kedi olduğunu bilir.
- Parlaklık ve kontrast değişimi, küçük dönmeler.

### 7.2 ResNet'teki kırpma ve ölçekleme

ResNet eğitiminde:

- $[256,480]$ aralığında rastgele bir $L$ seçilir.
- Görüntü kısa kenarı $L$ olacak şekilde yeniden boyutlandırılır.
- İçinden rastgele $224\times224$ boyutlu bir parça alınır.

Test zamanında görüntü 5 ölçekte yeniden boyutlandırılır; her ölçek için 10 tane $224\times224$ kırpma kullanılır: 4 köşe, merkez ve bunların yatay çevrilmişleri. Bütün bu kırpmalar ağa verilir ve sonuçların ortalaması cevap olarak alınır; bu da bir tür topluluktur.

> **Ders sonrası not:** Hoca eğitim kırpmasını önce "244×244" diye okudu, testte "224×224" dedi. ResNet'te kullanılan boyut büyük olasılıkla her iki durumda da $224\times224$'tür.

### 7.3 Renk bozma

Color jitter, renkleri biraz bozarak yapılan veri artırmadır: basit olarak parlaklık ve kontrast rastgeleleştirilir; daha karmaşık olarak renk uzayında PCA uygulanabilir. Bunlar AlexNet ve ResNet'te kullanılmıştır.

### 7.4 RandAugment

RandAugment (Cubuk ve ark., NeurIPS 2020), dönüşümlerin rastgele birleşimlerini uygular (ekrandan, 02:20:00):

- Geometrik: döndürme, öteleme, kaydırma (shear).
- Renk: keskinleştirme, kontrast, parlaklık, solarize, posterize, renk.

Slayttaki kod:

```python
transforms = [
'Identity', 'AutoContrast', 'Equalize',
'Rotate', 'Solarize', 'Color', 'Posterize',
'Contrast', 'Brightness', 'Sharpness',
'ShearX', 'ShearY', 'TranslateX', 'TranslateY']

def randaugment(N, M):
  """Generate a set of distortions.

    Args:
      N: Number of augmentation transformations to
         apply sequentially.
      M: Magnitude for all the transformations.
  """
  sampled_ops = np.random.choice(transforms, N)
  return [(op, M) for op in sampled_ops]
```

Fonksiyon dönüşüm listesinden `np.random.choice` ile $N$ tanesini rastgele seçer ve her birini $M$ büyüklüğüyle döndürür; bu dönüşümler sonra veri kümesine uygulanır. Slayttaki örnek görüntülerde aynı orijinal görüntüye farklı büyüklüklerde kaydırma (shear), kontrast ve otomatik kontrast uygulanmıştır. Hoca, elinizdeki veriye göre hayal gücünüzü kullanarak farklı veri artırımları uygulayabileceğinizi söyler.

### 7.5 Veri artırma ve değişmezlik

Veri artırma modelde değişmezlikleri (invariance) kodlar. Kedinin sola ve sağa dönük hallerini verirseniz model kediyi yönünden bağımsız öğrenir. Tasarım sorusu şudur: girişteki hangi değişiklikler ağın çıktısını değiştirmemeli? O değişiklikler veri artırma olarak veri kümesine eklenir. Farklı uygulamalarda farklı değişmezlikler istenebilir.

## 8. Diğer Düzenlileştirme Yöntemleri

Şimdiye kadar düzenlileştirme olarak dropout, batch normalization ve veri artırma görüldü. Slayt şu yöntemleri de listeler (ekrandan, 02:35:00):

### 8.1 DropConnect

DropConnect (2013) nöronlar yerine rastgele ağırlıkları yok eder. Ağırlık matrisiyle aynı boyutta, 0 ve 1'lerden oluşan bir maske oluşturulur ve ağırlık matrisiyle eleman eleman çarpılır; 0 ile çarpılan ağırlıklar o geçişte yok olur.

### 8.2 Fractional Max Pooling

Fractional Max Pooling (2014, Benjamin Graham) normal max pooling'in bir çeşididir. Normal max pooling'de giriş $n\times n$ alt bölgelere bölünür (çoğu kez $2\times2$) ve boyut tam sayı bir faktörle küçültülür. Fractional max pooling'de küçültme oranının tam sayı olması gerekmez; havuzlama bölgelerinin boyutları rastgele belirlenir ama oldukça düzgün dağılır. Hoca bunu "$2\times2$ yerine bazen $3\times3$, ortalamada $2.5\times2.5$ gibi" diye özetler; yani farklı büyüklükte havuzlamaya dayanan bir düzenlileştirmedir. Hoca, bu yöntemin TensorFlow'da doğrudan bir fonksiyonu olduğunu da aktarır.

### 8.3 Stochastic Depth

Stochastic Depth (2016) eğitim sırasında ResNet'teki bazı artık blokları atlar: bazı katmanlar olduğu gibi devre dışı bırakılır. Testte tüm ağ kullanılır; hoca, dropout'taki gibi bir olasılıkla ölçekleme yapıldığını tahmin ettiğini ve ayrıntılar için makaleye bakılması gerektiğini söyler. Slayta göre 2019-2021 arasındaki yeni mimarilerde giderek daha çok kullanılmaktadır; sinir ağı eğitecekseniz tavsiye edilebilir.

### 8.4 Cutout

Cutout'ta görüntünün rastgele bölgeleri doğrudan sıfırlanır (silinir) ve eğitim bu görüntülerle yapılır; testte orijinal görüntüler kullanılır.

### 8.5 Mixup

Mixup'ta farklı sınıflardan görüntüler üst üste konarak (harmanlanarak) yeni görüntüler elde edilir ve eğitimde kullanılır. Örneğin yeni görüntünün %40'ı kediden, %60'ı köpekten alınmışsa, sınıflamada kullanılan one-hot kodlamada kedinin yerine 0.4, köpeğin yerine 0.6 hedeflenir.

Harmanlama oranı Beta dağılımından gelir. Hoca Beta dağılımının parametreleri küçük seçildiğinde 0 ve 1'e yakın değerlerde büyük, ortada küçük olasılık verdiğini açıklar. $p$ kedi oranıysa köpek oranı $1-p$'dir ve $p\approx0.5$ olasılığı düşüktür; yani harmanlamaların çoğunda görüntünün büyük kısmı tek bir sınıftan, küçük kısmı diğerinden gelir. Hoca Mixup'ın neden işe yaradığını sezgisel olarak pek anlamlı bulmadığını söyler.

### 8.6 CutMix

CutMix (2019) görüntüleri saydam biçimde harmanlamak yerine bir görüntünün rastgele bir parçasını diğer görüntünün parçasıyla değiştirir; örneğin kedi görüntüsünün bir bölgesine köpek konur (ekrandan, 02:35:00). Etiket, piksellerin kaçının hangi görüntüden geldiğine göre verilir: slayttaki örnekte piksellerin %60'ı kediden, %40'ı köpekten geldiği için hedef etiket kedi: 0.6, köpek: 0.4'tür. Eğitimde harmanlanmış görüntüler, testte orijinal görüntüler kullanılır. Hoca CutMix'i Mixup'tan daha mantıklı bulur; birden fazla nesne içeren görüntülerin sınıflamasına da yardımcı olabileceğini düşünür.

### 8.7 Label smoothing

Standart eğitimde hedef dağılım one-hot'tur: örneğin kedi %100, köpek %0, balık %0. Label smoothing'de $K$ sınıf ve $\epsilon\in(0,1)$ için hedef dağılım şöyle konur:

- Doğru sınıf: $1-\frac{K-1}{K}\epsilon$
- Diğer her sınıf: $\frac{\epsilon}{K}$

Kayıp, tahmin edilen dağılım ile bu hedef dağılım arasındaki çapraz entropidir. $\epsilon$ bir hiperparametredir.

**Örnek** ($K=10$, $\epsilon=0.1$; hoca formülü bu değerlerle okumaya başladı, ara adımlar eklendi):

- Doğru sınıf: $1-\frac{9}{10}\cdot0.1=1-0.09=0.91$
- Diğer dokuz sınıfın her biri: $0.1/10=0.01$
- Kontrol: $0.91+9\cdot0.01=1$ (python ile doğrulandı).

> **Ders sonrası not:** Hoca label smoothing'i ilk bakışta "Mixup'taki gibi, ama iki yerine üç görüntünün harmanlanması" diye yorumladı. Label smoothing'de görüntüler harmanlanmaz; yalnız hedef etiket dağılımı yumuşatılır, giriş görüntüsü aynı kalır.

### 8.8 Düzenlileştirme özeti

Slaytın tavsiyeleri:

- Büyük tam bağlantılı katmanlarınız varsa dropout kullanın.
- Veri artırma her zaman iyi bir fikirdir, deneyin.
- CNN'lerde batch normalization kullanın, ama ViT'lerde (Vision Transformer) kullanmayın. Hoca ViT'lere aşina olmadığını belirtir.
- Performansı biraz daha artırmak uğraşmaya değerse cutout, mixup, CutMix, stochastic depth ve label smoothing denenebilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Sigmoid kapısı için $\frac{\partial L}{\partial x}=\frac{\partial\sigma}{\partial x}\frac{\partial L}{\partial\sigma}$ veriliyor. $x=-10$, $x=0$ ve $x=10$ olduğunda ne olur?

> **Çözüm:** $x=\pm10$'da sigmoid doygundur, yerel gradyan $\partial\sigma/\partial x$ sıfıra yakındır; aşağı giden gradyan da sıfıra yakın olur ve alt katmanlar öğrenemez. $x=0$ civarında eğri yaklaşık doğrusaldır ve gradyan akar.

> **Çözüm (derste verilmedi, sayısal değerler):** $\sigma'(x)=\sigma(x)(1-\sigma(x))$; $x=0$'da $0.25$ (en büyük değer), $x=\pm10$'da yaklaşık $4.5\times10^{-5}$ (python ile hesaplandı).

**Soru 2** (ekrandan, 00:30:00): ReLU kapısı ($\sigma(x)=\max(0,x)$) için $x=-10$, $x=0$ ve $x=10$ olduğunda ne olur?

> **Çözüm:** $x=10$'da yerel gradyan 1'dir, gradyan olduğu gibi aşağı geçer. $x=-10$'da yerel gradyan 0'dır, aşağı giden gradyan sıfırlanır (ölü ReLU riski). $x=0$'da türev tanımsızdır; pratikte bir değer (ör. 0) atanır.

**Soru 3** (ekrandan, 00:20:00): Doğrusal olmayan fonksiyon her zaman pozitifse, $h_i^{(\ell)}=\sum_j w_{i,j}^{(\ell)}\sigma(h_j^{(\ell-1)})+b_i^{(\ell)}$ için $w^{(\ell)}$ üzerindeki gradyanlar hakkında ne söylenebilir?

> **Çözüm:** Tüm $w_{i,j}^{(\ell)}$ gradyanları yukarıdan gelen gradyan $\partial L/\partial h_i^{(\ell)}$ ile aynı işaretlidir (hepsi pozitif ya da hepsi negatif). Güncellemeler yalnız bazı yönlere gidebilir; başka yönlere ilerlemek için zigzag gerekir. Bu, sıfır ortalamalı veri istenmesinin de nedenidir (ekrandan, 00:50:00).

**Soru 4** (ekrandan, 01:20:00): 6 katmanlı, gizli boyutu 4096 olan tanh ağında ağırlıklar `0.01 * np.random.randn(Din, Dout)` ile başlatılıyor ve aktivasyonların standart sapması katman katman 0.49'dan 0.05'e düşüyor. Gradyanlar $dL/dW$ neye benzer?

> **Çözüm:** Derin katmanlarda aktivasyonlar sıfıra gider; bir katmanın ağırlık gradyanı o katmanın girişiyle orantılı olduğu için gradyanlar da sıfıra yakın olur ve öğrenme olmaz.

**Soru 5** (derste sözlü, 01:10:19): Tüm ağırlıklar ve bias'lar sıfır olarak başlatılırsa ne olur?

> **Çözüm:** Tüm çıkışlar sıfır, tüm gradyanlar aynı olur; simetri kırılmaz ve nöronlar farklılaşamaz.

**Soru 6** (derste sözlü, 01:53:02): $p=0.5$ ile dropout uygulanan, iki girişli ($a=w_1x+w_2y$) bir nöronun eğitim zamanındaki beklenen çıktısı nedir? Test zamanında ne yapılmalıdır?

> **Çözüm:** Dört eşit olasılıklı durumun ortalaması $E[a]=\frac12(w_1x+w_2y)$'dir. Testte tüm nöronlar açık olduğu için aktivasyonlar $p$ ile çarpılmalıdır (ya da inverted dropout'ta eğitimde $p$'ye bölünür). Sonuç python ile rastgele değerlerle kontrol edildi.

**Soru 7** (ekrandan, 00:45:00): CIFAR-10'da ResNet, Wide ResNet ve DenseNet üzerinde sekiz aktivasyonun doğrulukları verilmiştir (bölüm 2.8'deki tablo). Kesin bir kazanan var mı?

> **Çözüm:** Hayır. ResNet'te en iyisi Swish (94.7), Wide ResNet'te Leaky ReLU (95.6), DenseNet'te ReLU, GELU ve Swish (94.8) çıkar; farklar küçüktür. Pratik tavsiye ReLU kullanmaktır.

## Dersin Toparlaması

Bu derste sinir ağı eğitiminin "tek seferlik kurulum" adımları işlendi. Aktivasyon fonksiyonlarında sigmoid ve tanh'ın doygunlukta gradyanı öldürdüğü, sigmoidin sıfır merkezli olmadığı için zigzag güncellemelere yol açtığı görüldü; ReLU ve türevleri (Leaky ReLU, PReLU, ELU, SELU, GELU) karşılaştırıldı ve pratik tavsiyenin ReLU olduğu vurgulandı. Veri ön işlemede sıfır merkezleme ve normalizasyonun nedenleri, görüntüler için ortalama görüntü ya da kanal ortalaması çıkarma yöntemleri anlatıldı. Ağırlık başlatmada küçük rastgele değerlerin derin ağlarda aktivasyonları sıfıra götürdüğü bir deneyle gösterildi; giriş ve çıkış varyansını eşit tutan Xavier ve ReLU için Kaiming/MSRA başlatma, artık ağlarda son konvolüsyonu sıfırla başlatma anlatıldı.

Dersin ikinci yarısında aşırı öğrenme ve düzenlileştirme ele alındı: L2/L1 ağırlık cezaları, dropout ve test zamanındaki ölçekleme, inverted dropout, veri artırma (çevirme, kırpma, renk bozma, RandAugment) ve DropConnect, fractional max pooling, stochastic depth, cutout, Mixup, CutMix ve label smoothing gibi yöntemler. Eğitim dinamikleri (öğrenme oranı planları, hiperparametre optimizasyonu) ve eğitim sonrası adımlar (model toplulukları, transfer öğrenme) slayt serisinin bir sonraki dersinin konusudur; hoca bu kısma vakit kalmadığını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
