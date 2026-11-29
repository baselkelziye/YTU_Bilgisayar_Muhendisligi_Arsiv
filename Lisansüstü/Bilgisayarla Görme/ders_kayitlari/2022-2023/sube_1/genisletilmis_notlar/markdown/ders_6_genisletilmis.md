# Ders 6 Genişletilmiş Notu: 2B Dönüşümler, HOG, İlgi Noktaları ve CNN'e Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı ve Dönüşümlere Neden İhtiyaç Var
- 2. 2B Veri Kaydı ve Homojen Koordinatlar
- 3. Ölçekleme (Scaling)
- 4. Döndürme (Rotation)
- 5. Öteleme (Translation)
- 6. Alıştırma: Bir Nokta Etrafında Döndürme
- 7. Döndürme, Ölçekleme ve Öteleme Birleşimi
- 8. HOG: Yönlü Gradyan Histogramları
- 9. İlgi Noktası Tespiti
- 10. Harris Köşe Dedektörü
- 11. Derin Öğrenmeye Geçiş
- 12. Evrişimli Sinir Ağları (CNN) ve Konvolüsyon Örneği
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Planı ve Dönüşümlere Neden İhtiyaç Var

Önceki derste morfolojik işlemler, Hough dönüşümü ve Daugman'ın integro-diferansiyel operatörü işlenmişti. Bu ders hibrit yapıldı: hoca sınıftaydı, slaytlar Zoom üzerinden çevrimiçi katılımcılarla da paylaşıldı. Dersin ilk bölümünde iki boyutlu dönüşümler (2D transformations for matching), aradan sonraki bölümde elle tasarlanan özniteliklerden HOG, ilgi noktası tespiti ve Harris köşe dedektörü, son olarak da evrişimli sinir ağlarına (CNN) giriş anlatıldı.

Ölçekleme, döndürme, öteleme ve bükme (warp) gibi işlemlerin hepsine dönüşüm (transformation) denir (ekrandan, 00:05:00 slayt listesi: Scaling, Rotation, Translation, Warp). Hoca işlemleri iki boyutta anlatacağını, ama mantık anlaşılırsa $z$ ekseni eklenerek üç boyuta kolayca genişletilebileceğini söyledi. Bu yüzden matematiği ezber olarak değil, nasıl çıkarıldığını göstererek anlattı.

Giriş slaytındaki amaç şudur (ekrandan, 00:05:00): görüntüler ile haritalar, görüntüler ile modeller ve görüntüler ile başka görüntüler arasında karşılıkların (correspondences) nasıl kurulacağı ve kullanılacağı. Bütün işler iki boyutta yapılır.

İhtiyacın kaynağı şöyle anlatıldı: elimizde bir nesnenin model çizimi ve üretim bandı gibi bir ortamda kamerayla alınmış görüntüsü vardır. Üretilen parçanın neye benzediğini biliyoruz, çünkü orijinal model elimizdedir. Örneğin bir robot üretilen parçayı belli bir bölgesinden kavrayıp başka bir yere koyacaksa, kavramaya uygun bölgenin neresi olduğu modelde tanımlıdır. Robotun bu bölgeyi kameradan alınan görüntüde bulabilmesi için görüntü ile model arasında bir ilişki kurmak gerekir. Bu dönüştürme işlemi için afin dönüşümler (affine transformations) kullanılır.

## 2. 2B Veri Kaydı ve Homojen Koordinatlar

### 2.1 Tersinir eşleme

"Registration of 2D Data" slaytında solda bir model $M$, sağda bir görüntü $I$ çizilidir; modeldeki bir nokta görüntüdeki karşılığına bir eğriyle bağlanmıştır (ekrandan, 00:10:00). Formüller:

$$M[x,y] \cong I[g(x,y),\, h(x,y)]$$

$$I[r,c] \cong M[g^{-1}(x,y),\, h^{-1}(x,y)]$$

Slayttaki açıklamaya göre bu denklem ve şekil, bir modelin noktaları ile bir görüntünün noktaları arasındaki tersinir bir eşlemeyi gösterir. $M$ ve $I$ herhangi bir 2B koordinat uzayı olabilir; her biri bir harita, bir model ya da bir görüntü temsil edebilir. Eşleme tersinirdir: $g^{-1}$ ve $h^{-1}$ fonksiyonları vardır.

Hoca bunu iki yönlü bir soru olarak özetledi: görüntüde bildiğim bir noktanın modeldeki koordinatı nedir, modelde bildiğim bir noktanın görüntüdeki koordinatı nedir? İki yönde de dönüşüm gerekir; buna tersinir eşleme (invertible mapping) denir.

Slayttaki ikinci tanım görüntü kaydıdır (image registration): aynı sahnenin benzer bakış açılarından alınmış iki görüntüsünün noktaları, iki görüntüdeki karşılık gelen öznitelik noktaları dönüşümden sonra aynı koordinatlara düşecek şekilde geometrik olarak dönüştürülür.

### 2.2 Homojen koordinatlar

Bu karşılığı kurabilmek için homojen koordinat sistemine ihtiyaç vardır. Normalde bir nokta yalnız $(x, y)$ koordinatlarıyla tutulur. Homojen koordinat sisteminde nokta, $x$ ve $y$'ye ek olarak bir üçüncü parametreyle birlikte saklanır. Hoca bu sayede bütün dönüşümlerin (öteleme dahil) tek tip matrisler üzerinde gösterilebileceğini söyledi. <!-- BELİRSİZ: homojen koordinatın tam yazımı (ör. [sx, sy, s] ya da [x, y, 1]) altyazıda bozuk; ilgili slayt karelerde yok. Öteleme bölümündeki matrislerde üçüncü bileşen 1 olarak kullanılır. -->

## 3. Ölçekleme (Scaling)

Afin eşleme fonksiyonları başlığı altında üç işlem anlatıldı: ölçekleme, döndürme ve öteleme. Ölçekleme en kolayıdır: slayttaki örnekte bir üçgenin köşe koordinatları bir ölçek çarpanıyla çarpılarak büyütülür. <!-- BELİRSİZ: slayttaki üçgen örneğinin koordinatları ve ölçek çarpanı altyazıda okunmuyor ("iki" gibi bir çarpan geçiyor), ilgili slayt karelerde yok. -->

Ölçekleme doğrusal (linear) bir dönüşümdür. $x$ ve $y$ bileşenleri üzerinde işlem ayrı ayrı yapılır ve sonuç bir bütün olarak düşünülür. Hoca bunu ayrılabilirlik (separability) özelliğiyle ilişkilendirdi: doğrusal dönüşüm her boyutta ayrı ayrı uygulanabilir.

> **Ek bilgi (derste anlatılmadı):** Standart gösterimde ölçekleme matrisi $\begin{bmatrix} s_x & 0 \\ 0 & s_y \end{bmatrix}$ biçimindedir; $s_x = s_y$ ise ölçekleme düzgündür (uniform). Homojen koordinatlarda bu matris $3\times3$'e genişletilir ve sağ alt köşeye 1 yazılır.

Python'daki ölçekleme kodu slaytta şöyledir (ekrandan, 00:15:00):

```python
from skimage import data
from skimage.transform import rescale
image = data.camera()

image01=rescale(image, 0.1)
image05=rescale(image, 0.5)

plt.subplot(1,2,1)
plt.imshow(image01)

plt.subplot(1,2,2)
plt.imshow(image05)
```

Kod `camera` örnek görüntüsünü 0.1 ve 0.5 oranlarında küçültüp yan yana gösterir (slayttaki kodda `matplotlib.pyplot` içe aktarımı görünmüyor).

## 4. Döndürme (Rotation)

### 4.1 Türetme

Slayttaki tanım (ekrandan, 00:20:00): ikinci yaygın işlem 2B uzayda bir nokta etrafında döndürmedir. Şekil, $P=[x,y]$ noktasının orijin etrafında saat yönünün tersine $\theta$ açısıyla döndürülerek yeni $P'=[x',y']$ noktasının elde edilişini gösterir. Sağdaki ikinci şekil temel vektörlerin $\theta$ kadar döndürülmesidir: $[1,0]$ vektörü $[\cos\theta, \sin\theta]$'ya, $[0,1]$ vektörü $[-\sin\theta, \cos\theta]$'ya gider.

Hoca türetmeyi şöyle anlattı. $x$ ekseni üzerindeki birim vektör $[1,0]$ saat yönünün tersine $\theta$ kadar döndürülür. Yeni bulunan noktadan $x$ eksenine bir dikme indirilir. Oluşan dik üçgende hipotenüs 1 olduğundan $\sin\theta = y'/1$, $\cos\theta = x'/1$ olur; yani yeni nokta $[\cos\theta, \sin\theta]$'dır. Benzer işlem $y$ eksenindeki birim vektör $[0,1]$ için yapılır: vektör $\theta$ kadar döndürülür, bu kez $y$ eksenine dikme çizilir ve dik üçgenden yeni koordinatlar $[-\sin\theta, \cos\theta]$ bulunur.

Bu iki sonuç matris biçiminde yazılır. Sol taraftaki $P'$ yeni noktayı, ortadaki kare matris döndürme matrisinin bileşenlerini, sağdaki $[x, y]$ noktanın mevcut koordinatını gösterir; matris-vektör çarpımı yeni koordinatı verir:

$$\begin{bmatrix} x' \\ y' \end{bmatrix} = \begin{bmatrix} \cos\theta & -\sin\theta \\ \sin\theta & \cos\theta \end{bmatrix} \begin{bmatrix} x \\ y \end{bmatrix}$$

<!-- BELİRSİZ: matrisin yazıldığı slayt (slayt 11) karelerde okunmuyor; matris, karede görülen temel vektör dönüşümlerinden ([cos, sin] ve [-sin, cos]) kuruldu. -->

Hoca, bu türetme anlaşıldıktan sonra $z$ boyutu eklenerek aynı işlemlerin üç boyutta da yapılabileceğini hatırlattı.

### 4.2 Python'da döndürme

Python kodunda bu kez `skimage.transform` altından `rotate` fonksiyonu içe aktarılır ve görüntü doğrudan 45 derece döndürülür. Hoca kodu deneyerek sonucu görmeyi önerdi.

### 4.3 Saat yönünde döndürme sorusu

**Soru:** Döndürmeyi saat yönünde yapsaydık matris nasıl hesaplanırdı? **Cevap:** Hoca soruyu sınıfa geri yöneltti ve türetmenin aynı mantıkla yapılabileceğini, bunun güzel bir alıştırma olduğunu söyledi. Sınıftan gelen öneri, formüldeki negatif işaretin yer değiştireceği yönündeydi; hoca bunu onayladı. (Matris için Örnek Sorular bölümüne bakın.)

## 5. Öteleme (Translation)

Ötelemede yapılan iş kaydırmaktır: düzlemde koordinatı bilinen bir nokta $x$ yönünde, $y$ yönünde ya da iki yönde aynı anda belli bir miktar kaydırılır. Slayttaki açıklama (ekrandan, 00:30:00):

- Çoğu zaman nokta koordinatlarının sabit bir miktar kaydırılması gerekir; bu, koordinat sisteminin orijinini değiştirmeye denktir.
- Öteleme orijini $[0,0]$ kendisine götürmediği için, ölçekleme ve döndürmede yapıldığı gibi basit bir $2\times2$ matrisle modellenemez. Başka bir deyişle öteleme doğrusal bir işlem değildir.

Homojen koordinatların asıl faydası burada ortaya çıkar. Öteleme genelde $D$ ile gösterilir. Kaydırma miktarları matrisin üçüncü sütununa yazılır ve öteleme basit bir matris çarpımıyla ifade edilir:

$$\begin{bmatrix} x' \\ y' \\ 1 \end{bmatrix} = \begin{bmatrix} 1 & 0 & x_0 \\ 0 & 1 & y_0 \\ 0 & 0 & 1 \end{bmatrix} \begin{bmatrix} x \\ y \\ 1 \end{bmatrix} = \begin{bmatrix} x + x_0 \\ y + y_0 \\ 1 \end{bmatrix}$$

<!-- BELİRSİZ: öteleme matrisinin yazıldığı slayt (slayt 15) karelerde yalnız küçük önizleme olarak görünüyor; matris altyazıdaki "kaydırma matrisin 3. sütununa yazılır" anlatımına göre yazıldı. -->

Bu biçimin avantajı şudur: ölçekleme, döndürme ve öteleme tek bir matrisin içine gömülebilir ve tek bir matris çarpımıyla uygulanabilir. Ama matrislerin önceden birleştirilmesi (çarpılması) gerekir.

**Soru:** (Bir öğrenci görüntüyü döndürürken bütün piksellerin mi hesaplanması gerektiğini sordu.) **Cevap:** Elinde bir nesne ya da maske varsa ve yalnız nesneye ait pikselleri biliyorsan, yalnız onları döndürmen yeterlidir; arkadaki arka plan üzerinde işlem yapman gerekmez. Ama bir görüntünün tamamına bakıyorsan elbette bütününü döndürmen gerekir. Ayrıca yeni hesaplanan koordinatlar arasında boşluklar oluşabilir (hoca bunu aliasing sorunu olarak andı).

## 6. Alıştırma: Bir Nokta Etrafında Döndürme

### 6.1 Problem

Slayttaki alıştırma (ekrandan, 00:35:00):

- Düzlemi $[5,8]$ noktası etrafında $\pi/2$ döndüren $3\times3$ matrisi verin.
- İpucu: önce $[5,8]$ noktasını yeni bir koordinat çerçevesinin orijinine taşıyan $D_{-5,-8}$ matrisini türetin. İstenen matris $D_{5,8}\, R_{\pi/2}\, D_{-5,-8}$ birleşimi olacaktır.
- Matrisinizin $[5,8]$, $[6,8]$ ve $[5,9]$ noktalarını doğru dönüştürdüğünü kontrol edin.

### 6.2 Çözüm yolu

Zorluk şudur: şimdiye kadarki bütün döndürmeler orijine, yani $(0,0)$'a göre yapıldı. Burada merkez $[5,8]$'dir. Hocanın anlattığı yol: önce $[5,8]$ noktası orijine taşınır (bütün noktalar $x$'te $-5$, $y$'de $-8$ kaydırılır), döndürme ona göre yapılır, döndürme bitince bütün noktalar $+5$, $+8$ kaydırılarak eski yerine götürülür. Üç matris sırayla çarpılabilir ya da ideal olan, üç matris önceden çarpılıp tek bir dönüşüm matrisine indirgenir ve bütün noktalar bununla çarpılır.

> **Ders sonrası not:** Altyazıda bir yerde öteleme "eksi beş, eksi iki" diye geçiyor (00:47:36); slayttaki ve hocanın diğer anlatımlarındaki değer $(-5,-8)$'dir. Bu büyük olasılıkla Whisper hatası ya da dil sürçmesidir.

Hoca hesaplamayı sınıfa bıraktı ve $\cos(\pi/2) = 0$, $\sin(\pi/2) = 1$ olduğunu hatırlattı. Tahtadaki yazım bir öğrencinin çektiği fotoğrafla çevrimiçi katılımcılarla paylaşıldı. Tahta karelerde görünmüyor; aşağıdaki ara adımlar slayttaki birleşimden kuruldu (ara adım eklendi) ve python ile doğrulandı.

Üç matris:

$$D_{-5,-8} = \begin{bmatrix} 1 & 0 & -5 \\ 0 & 1 & -8 \\ 0 & 0 & 1 \end{bmatrix}, \quad R_{\pi/2} = \begin{bmatrix} 0 & -1 & 0 \\ 1 & 0 & 0 \\ 0 & 0 & 1 \end{bmatrix}, \quad D_{5,8} = \begin{bmatrix} 1 & 0 & 5 \\ 0 & 1 & 8 \\ 0 & 0 & 1 \end{bmatrix}$$

Önce $R_{\pi/2}\, D_{-5,-8}$:

$$R_{\pi/2}\, D_{-5,-8} = \begin{bmatrix} 0 & -1 & 8 \\ 1 & 0 & -5 \\ 0 & 0 & 1 \end{bmatrix}$$

Sonra soldan $D_{5,8}$ ile:

$$M = D_{5,8}\, R_{\pi/2}\, D_{-5,-8} = \begin{bmatrix} 0 & -1 & 13 \\ 1 & 0 & 3 \\ 0 & 0 & 1 \end{bmatrix}$$

Yani $x' = -y + 13$, $y' = x + 3$.

### 6.3 Sağlama

Hoca sonucu üç noktayla kontrol etmeyi, matrisle bulunan koordinatların noktaları gerçekten 90 derece döndürerek bulunanlarla aynı olup olmadığına bakmayı istedi:

- $[5,8] \to [-8+13,\; 5+3] = [5,8]$: merkez yerinde kalır.
- $[6,8] \to [-8+13,\; 6+3] = [5,9]$: merkezin bir sağındaki nokta, saat yönünün tersine 90 derece dönünce merkezin bir üstüne gelir.
- $[5,9] \to [-9+13,\; 5+3] = [4,8]$: merkezin bir üstündeki nokta, merkezin bir soluna gelir.

## 7. Döndürme, Ölçekleme ve Öteleme Birleşimi

Slayttaki yaygın durum şudur (ekrandan, 01:00:00): kare pikselli bir kamera düzlemsel bir çalışma alanına $W[x,y]$ dik olarak bakar ve $I[r,c]$ görüntüsünü alır. Görüntü koordinatlarından dünya koordinatlarına dönüşüm bir döndürme $R$, bir ölçekleme $S$ ve bir öteleme $D$ birleştirilerek yapılır:

$${}^{W}P_j = D_{x_0,y_0}\, S_s\, R_\theta\, {}^{I}P_j$$

Slayttaki şekilde dünya eksenleri $X_w$, $Y_w$ (0-400 arası ölçekli), görüntünün satır ($X_i$, row) ve sütun ($Y_i$, col) eksenleri ise $O_i$ noktasından başlayan ve $X_w$ ile $\theta$ açısı yapan döndürülmüş eksenlerdir; $P_j$ ve $P_2$ gibi noktalar iki koordinat sisteminde gösterilir.

Hoca bunu dersin başındaki model-görüntü ilişkisine bağladı: görüntü koordinatı ile gerçek dünya (model) koordinatı arasında belli bir kayma, belli bir açı ve belli bir ölçek farkı vardır. Bu farklar bilinirse görüntüde bilinen bir noktanın dünyadaki koordinatı, dünyada bilinen bir noktanın da görüntüdeki yeri hesaplanabilir. $\theta$ açısını, kayma miktarını $(x_0, y_0)$ ve ölçeği hesaplamak için iki noktanın iki düzlemde de nereye düştüğünü bilmek yeterlidir. Örneğin model üzerinde belli bir nokta, üretimden çıkan gerçek parça üzerinde de karşılığı olan belirgin bir yer vardır; bu iki nokta eşleştirilir (gerekirse işaret konarak) ve dönüşüm formülleri kurulur.

Bu konular "matching ve registration" başlığı altında geçer; hoca ilgilenenlerin kalan slaytları inceleyebileceğini söyledi.

## 8. HOG: Yönlü Gradyan Histogramları

### 8.1 Tarihçe ve kullanım

Aradan sonra hoca elle tasarlanan (handcrafted) özniteliklere geçti ve HOG (Histogram of Oriented Gradients) üzerinde özellikle duracağını, çünkü buradaki matematiğin ve fikrin çok güzel olduğunu söyledi. Yöntem 2005'te insan tespiti (human detection) için geliştirildi: video kareleri, örneğin güvenlik kamerası görüntüleri üzerinde insan siluetini arar; bir sahnedeki kişi sayısını saymak için bile kullanıldı. Yöntem bu alanın en önemli ve seçici konferanslarından biri olan CVPR'da (Computer Vision and Pattern Recognition) sunuldu. Daha sonra yalnız insan figürlerini bulmak için değil, doku analizinde ve pek çok farklı nesnenin tespitinde de kullanılan başarılı bir öznitelik çıkarma yöntemi oldu. Derste makalenin Google Akademik'teki atıf sayısına da bakıldı (o tarihte 41 binin üzerinde).

### 8.2 Yedi adım

"HOG feature extraction steps" slaytı (ekrandan, 01:25:00):

1. Yumuşatma yapmadan merkezli yatay ve dikey gradyanları hesapla (Compute centered horizontal and vertical gradients with no smoothing).
2. Gradyan yönelimini ve büyüklüklerini hesapla. Renkli görüntüde her piksel için gradyan büyüklüğü en yüksek renk kanalını seç.
3. $64\times128$ boyutlu bir görüntü için:
4. Görüntüyü %50 örtüşen $16\times16$ bloklara böl; toplam $7\times15 = 105$ blok.
5. Her blok $8\times8$ boyutlu $2\times2$ hücreden oluşmalıdır.
6. Gradyan yönelimini 9 kutuya (bin) nicemle. Oy, gradyan büyüklüğüdür. Oylar komşu kutu merkezleri arasında çift doğrusal (bi-linearly) enterpolasyonla paylaştırılır. Oy ayrıca bloğun kenarına yakın pikselleri daha az ağırlıklandırmak için Gauss ile ağırlıklandırılabilir.
7. Histogramları art arda ekle (öznitelik boyutu: $105\times4\times9 = 3780$).

### 8.3 Gradyan, büyüklük ve yönelim

Birinci adımda hem yatay ($x$) hem dikey ($y$) doğrultuda birinci türev alınır. Gradyan çekirdeği üç gözlüdür: merkez piksel için sağdaki pikselden soldaki piksel çıkarılır ve sonuç merkezin yerine yazılır; dikey gradyan aynı işin üst ve alt komşularla yapılmasıdır.

Türev vektörünün büyüklüğü (magnitude), $x$ ve $y$ doğrultusundaki türevlerin karelerinin toplamının karekökü, yönelimi ise $y$'deki türevin $x$'teki türeve bölümünün arktanjantıdır:

$$|G| = \sqrt{G_x^2 + G_y^2}, \qquad \theta = \arctan\!\left(\frac{G_y}{G_x}\right)$$

Bu işlem bütün pikseller için yapılır. Slaytta görüntünün yanında birinci türev sonucu ve yönelim görüntüleri gösterildi.

### 8.4 Bloklar ve hücreler

$64\times128$ bir görüntü %50 örtüşen $16\times16$ bloklara bölünür. Hoca blok sayısını şöyle açıkladı: %50 örtüşme olduğu için bloklar 8 piksel adımla ilerler, bu da kenarı 8'e bölmek gibidir; ama baştan ve sondan bir tane kaybedilir. Bu yüzden 64 piksellik kenar boyunca 7, 128 piksellik kenar boyunca 15 blok vardır (ara adım eklendi):

$$\frac{64-16}{8} + 1 = 7, \qquad \frac{128-16}{8} + 1 = 15, \qquad 7 \times 15 = 105$$

Her $16\times16$ blok, $8\times8$ boyutlu dört hücreye (cell) bölünür; yani $2\times2$ hücre. Hoca kavramların karışmaması için blok ve hücre farkını vurguladı. Görsel örnekte kırmızı çizgiler $16\times16$ blokları, ince çizgiler $8\times8$ hücreleri gösterir; blokların birbiriyle %50 örtüştüğü de görülür.

**Soru:** Bloklar hem yatayda hem dikeyde mi örtüşüyor? **Cevap:** Evet, her blok hem üsttekiyle hem sağdakiyle örtüşerek ilerler; $7\times15$ hesabı da buna göre yapılmıştır.

### 8.5 Yönelimin 9 kutuya nicemlenmesi ve oy paylaştırma

Yönelim açısı 0 ile 180 derece arasındadır. 180 derecelik aralık 9 parçaya bölünür, her kutu 20 derecedir (0-20, 20-40, 40-60, ...). Her hücrenin içindeki $8\times8 = 64$ piksel bu kutulara oy verir. Örneğin bir pikselin açısı 10 derece ise 0-20 kutusuna oy verir. Oyun miktarı o pikselin gradyan büyüklüğü kadardır. Böylece kenarların yöneliminden bir histogram üretilir; yöntemin adı da buradan gelir.

Hocanın "lütfen burayı dikkatli dinleyin, gerçekten çok güzel bir matematik" dediği kısım oyun paylaştırılmasıdır. Slayttaki açıklama (ekrandan, 01:35:00):

- Her blok $8\times8$ boyutlu $2\times2$ hücreden oluşur.
- Gradyan yönelimi 9 kutuya (0-180) nicemlenir.
- Oy, gradyan büyüklüğüdür; oylar komşu kutu merkezleri arasında doğrusal olarak paylaştırılır.
- Örnek: $\theta = 85$ derece ise 70 ve 90 kutu merkezlerine uzaklıklar sırasıyla 15 ve 5 derecedir. Buna göre oranlar $5/20 = 1/4$ ve $15/20 = 3/4$'tür.
- Oy ayrıca bloğun kenarına yakın pikselleri daha az ağırlıklandırmak için Gauss ile ağırlıklandırılabilir.

Slayttaki histogram çubuklarının altında kutu merkezleri 10, 30, 50, 70, 90, 110, 130, 150, 170 olarak yazılıdır ve 85 derecelik oy 70 kutusuna 1/4, 90 kutusuna 3/4 olarak bölünmüş gösterilir.

Hocanın açıklaması: 85 derece 80-100 aralığındadır ama kutu merkezleri düşünülürse 70 ve 90 merkezli iki kutu arasındadır. Yöntem "90 kutusuna yakın, oraya oy atarım" demez; oyu yakın iki kutuya, uzaklıkla orantılı olarak böler. Nereye daha yakınsa oraya daha çok oy verir. 85'in 90'a uzaklığı 5, 70'e uzaklığı 15'tir; toplam uzaklık 20'dir. Yakın olan 90 kutusu oyun $15/20 = 3/4$'ünü, uzak olan 70 kutusu $5/20 = 1/4$'ünü alır (ara adım eklendi):

$$w_{90} = 1 - \frac{5}{20} = \frac{3}{4}, \qquad w_{70} = 1 - \frac{15}{20} = \frac{1}{4}$$

Pikselin gradyan büyüklüğü $|G|$ ise 90 kutusuna $\tfrac{3}{4}|G|$, 70 kutusuna $\tfrac{1}{4}|G|$ eklenir.

> **Hocanın vurgusu:** Bu oy dağıtma mantığı çok başarılı ve güzel düşünülmüş bir fikirdir. Bu yöntemler yaklaşık on yıl boyunca doku tanımada ve şekil tanımada çok büyük ipuçları verdi ve çok kullanıldı.

### 8.6 Blok normalizasyonu

Histogram her hücre için çıkarılır. Sonra her bloğun içindeki dört hücrenin histogramları birlikte normalize edilir. Slayttaki formülde toplamın üst sınırında $2\times2\times9$ yazılıdır: bloktaki bütün hücrelerin bütün kutularındaki oy miktarları kullanılarak bloğun her histogram değeri kendi içinde normalize edilir, yani blok içindeki toplam oy miktarına bölünür. Hoca bunun yöntemin önemli noktalarından biri olduğunu söyledi. <!-- BELİRSİZ: normalizasyon formülünün slaytı karelerde yok; altyazıda oy miktarlarının "karelerinin" alındığı anlaşılıyor olabilir (L2 normu), kesin değil. -->

> **Ek bilgi (derste anlatılmadı):** Dalal ve Triggs'in özgün çalışmasında yaygın kullanılan blok normalizasyonu L2 normudur: blok vektörü $v$ (burada $2\times2\times9 = 36$ boyutlu) için $v / \sqrt{\|v\|_2^2 + \epsilon^2}$. Normalizasyon, aydınlatma ve kontrast değişimlerine karşı dayanıklılık sağlar.

### 8.7 Son öznitelik vektörü

Normalize edilen blok histogramları art arda eklenir (concatenate) ve tek bir görüntüden uzun bir öznitelik vektörü üretilir. Slayttaki ifade: histogramları birleştir, 3780 uzunluklu tek boyutlu bir matris yap (ekrandan, 01:40:00). Boyut hesabı: 105 blok, her blokta 4 hücre, her hücrede 9 kutu:

$$105 \times 4 \times 9 = 3780$$

Görselleştirme slaytında iki yaya görüntüsünün yanında HOG görüntüleri vardır: her hücrede baskın kenar yönelimleri çizgilerle gösterilir. Hoca, kenarların yönelim bilgisinin insanın baş, omuz ve bacak gibi biçimlerini yakalayabildiğini, yöntemin bu fikirden yola çıktığını anlattı.

HOG öznitelikleri daha sonra bir sınıflandırıcıya verilerek sınıflama yapılır; bu bir SVM sınıflandırıcısı ya da başka bir sınıflandırıcı olabilir. Python'da `skimage` altında HOG için hazır fonksiyon vardır; hoca kodu paylaştığını söyledi.

## 9. İlgi Noktası Tespiti

### 9.1 Yerel özniteliklerin bileşenleri

Elle hazırlanmış öznitelikler arasında HOG'un yanında SIFT (scale invariant feature transform) gibi yöntemler de vardır. İlgi noktaları (interest points) görüntü üzerinde köşe, kenar gibi nesneyi vurgulayan önemli noktalardır. Bunları bulan algoritmalar (kenar bulma, köşe bulma algoritmaları) kullanılarak ilgi noktası tespiti yapılır.

"Interest Point Detection" slaytı yerel özniteliklerin üç ana bileşenini sıralar (ekrandan, 01:45:00):

1. Tespit (Detection): ilgi noktalarını belirle.
2. Tanımlama (Description): her ilgi noktasının çevresinden bir öznitelik vektörü tanımlayıcısı çıkar.
3. Eşleme (Matching): iki görünümdeki tanımlayıcılar arasında karşılık belirle.

Slayttaki örnekte bir dağın iki farklı görüntüsünde bulunan noktalar çizgilerle eşleştirilmiştir. Noktalar bulunduktan sonra, noktanın çevresindeki piksellerden (surrounding pixels) bir öznitelik türetilir. Elde farklı bakış açılarından çekilmiş iki görüntü varsa, eşleşen nokta sayısına bakılarak iki görüntünün benzerliği ölçülür ya da bir nesnenin orada olup olmadığı söylenir.

### 9.2 Tekrarlanabilirlik sorunu

Bu yaklaşımın zorluklarından biri ilgi operatörünün tekrarlanabilirliğidir (interest operator repeatability). Bir görüntüde ilgi noktası olarak belli noktalar bulunur; aynı nesnenin diğer görüntüsünde aynı yerler bulunamaz, başka noktalar bulunur. Tekrarlanabilirlik yoksa noktalar eşleştirilemez. Ya da eşleştirilebilir nokta sayısı çok az olur: biri on nokta bulur, öbürü üç nokta bulur ve bu üçün belki yalnız ikisi eşleşir. Hoca bu sorunlar yüzünden bu yolla çok fazla ilerlenemediğini söyledi.

Köşe dedektörüyle bir görüntüde bulunan noktalar gösterildi: Harris köşe dedektörü nesnenin belirgin köşelerinin yanında başka yerlerde de köşe bulabilir.

### 9.3 İyi bir ilgi noktası dedektörünün özellikleri

Slayttaki özelliklerden altyazıda geçenler: gerçek ilgi noktalarının hepsini bulmak (detect all), noktaları doğru yerde bulmak (iyi konumlandırma), gürültüye karşı dayanıklı olmak (robust with respect to noise). Hoca bunların ne kadar sağlanabildiğinin önemli bir sorun olduğunu söyledi. <!-- BELİRSİZ: özellikler slaytı karelerde yok; maddelerin tam listesi altyazıdan çıkmıyor. -->

## 10. Harris Köşe Dedektörü

"Harris Corner Detector" slaytı (ekrandan, 01:50:00):

- Köşe noktası bir pencere içinde tanınabilir.
- Pencereyi herhangi bir yönde kaydırmak parlaklıkta büyük bir değişim vermelidir.

Slayttaki şekilde gri bir arka plan üzerinde kırık bir çizginin köşeleri kırmızı dairelerle işaretlenmiştir.

Hocanın anlatımı: bir pencere (window) tanımlanır ve görüntü üzerinde yukarı-aşağı, sağa-sola belli doğrultularda kaydırılır. Pencerenin mevcut yeri ile bir sonraki yeri arasındaki parlaklık değerlerinin farkı alınır.

- Pencere arka plana denk gelmişse, kaydırıldığında herhangi bir değişiklik olmaz; önceki ve sonraki yerde okunan parlaklık değerleri yakın çıkar, fark sıfır ya da sıfıra yakın olur.
- Pencere bir kenar üzerindeyse ve kenar doğrultusunda kaydırılırsa fark yine çok küçük çıkar, çünkü aynı doğrultuda gidilir. Kenara dik yönde kaydırılınca fark elde edilir. Bir yönde değişim olup öbür yönde olmaması kenar olduğunu gösterir.
- Pencere köşeye denk gelmişse, yukarı-aşağı da sağa-sola da kaydırıldığında hep fark çıkar. Bu, köşeyi tespit etmeyi sağlar.

Yöntem adını geliştiren araştırmacıdan (Harris) alır ve köşe bulmak için en iyi algoritmalardan biriydi. Hoca, artık bu tür ilgi noktalarını bulmaya ihtiyaç duyulmadığını, çünkü CNN'lerin konuşulacağını söyledi: elle tasarlanan bu öznitelikler hem çok zaman alır hem de işlem maliyeti getirir. Python'da `skimage.feature` altında Harris köşe fonksiyonları hazır olarak kullanılabilir; hoca denemeyi tavsiye etti. <!-- BELİRSİZ: altyazıda içe aktarılan fonksiyon adları bozuk ("Harris Corner, Uptics Corner"); büyük olasılıkla corner_harris ve corner_peaks ya da corner_subpix. -->

> **Ek bilgi (derste anlatılmadı):** Harris yönteminde pencere kaydırmasının yarattığı değişim, görüntü türevlerinden kurulan $2\times2$ yapı tensörü $M = \sum w \begin{bmatrix} I_x^2 & I_xI_y \\ I_xI_y & I_y^2 \end{bmatrix}$ ile yaklaşık hesaplanır. Köşe yanıtı $R = \det(M) - k\,(\operatorname{tr} M)^2$ ile bulunur ($k \approx 0.04$-$0.06$); $R$ büyük pozitifse köşe, negatifse kenar, küçükse düz bölge kabul edilir. Slayt listesinde "Harris Detector: Mathematics" slaytları bulunuyor ama derste bu kısma girilmedi.

## 11. Derin Öğrenmeye Geçiş

"Deep Learning" slaytı iki akışı karşılaştırır (ekrandan, 01:55:00):

- Geleneksel makine öğrenmesi akışı: Girdi → Öznitelik Çıkarıcı → Öznitelikler → Geleneksel ML Algoritması → Çıktı.
- Derin öğrenme akışı: Girdi → Derin Öğrenme Algoritması → Çıktı.

Geleneksel yöntemlerde verilen bir giriş görüntüsünden öznitelik çıkarma işi elle yapılır. HOG öznitelikleri ya da Harris köşeleri gibi noktaların çevresindeki piksellerin parlaklık değişimleri öznitelik olarak alınır ve art arda eklenerek bir öznitelik vektörü hazırlanır. Bu öznitelikler destek vektör makineleri (SVM), karar ağacı, k-NN gibi geleneksel eğiticili öğrenme algoritmalarına verilerek sınıflandırma yapılır.

Son zamanlarda ise derin öğrenme yapısının girişinde evrişimli sinir ağları kullanılarak karmaşık öznitelikler çıkarılıyor. Çıkarılan özniteliklerin devamında tam bağlantılı katmanlar (fully connected layers) ile sınıflandırma, tespit (detection) ya da bölütleme (segmentation) gibi işlemler yapılabiliyor.

### 11.1 Erken bir CNN örneği

Hoca CNN yapısının aslında çok önce önerildiğini, ama o günün hesaplama platformlarının üretilen öznitelikleri işleyebilecek güçte olmadığını söyledi. <!-- BELİRSİZ: altyazıda yıl "28'li yıllarda" diye bozuk geçiyor; slayttaki ağ büyük olasılıkla LeNet-5 (1998). --> Bugünün en büyük avantajları: bu yöntemlerle çok karmaşık öznitelikler üretilebiliyor ve bu öznitelikleri işleyebilecek güçte makineler var. Bunun için çok fazla veriye, yani çok sayıda örneğe ihtiyaç var; bu örnekler de internet sayesinde, kullanıcılara farkında olmadan, oyunlaştırılarak veri etiketlettirme yoluyla çoğaltılabiliyor.

Slayttaki ağda girdi $32\times32$ boyutlu bir görüntüdür. İlk konvolüsyon katmanında 6 adet $28\times28$ özellik haritası üretilir; bu, 6 farklı filtre kullanıldığı anlamına gelir. Ardından $14\times14$ boyutuna alt örnekleme yapılır; ağın sonunda softmax çıkışı vardır.

**Soru (hocanın sınıfa sorusu):** Girdi $32\times32$, çıktı $28\times28$ ise filtre kaça kaçtır? **Cevap:** Dolgu (padding) yapılmadığı, görüntü küçüldüğü için filtre boyutu küçülme miktarından bulunur. Görüntü sağdan iki, soldan iki, üstten ve alttan ikişer piksel küçülmüştür. Filtrenin merkez noktası görüntü pikseline oturtulduğu için merkezden her yöne iki piksel taşan filtre $5\times5$'tir (ara adım eklendi):

$$32 - F + 1 = 28 \;\Rightarrow\; F = 5$$

## 12. Evrişimli Sinir Ağları (CNN) ve Konvolüsyon Örneği

### 12.1 Küçük dedektörlerin paylaşımı

CNN'in fikri şöyle anlatıldı: görüntünün içinde belli bir bölge, örneğin bir kuşun gagası aranır. Bu şekli algılayabilecek bir konvolüsyon filtresine ihtiyaç vardır. Filtreye başta rastgele değerler verilir; eğitim boyunca en iyi katsayıların hangileri olduğu bulunur ve filtre farklı resimlerde benzer şekli görür hale gelir.

Slayttaki ifade (ekrandan, 02:00:00): aynı desen farklı yerlerde görünür, bu yüzden sıkıştırılabilir. Bu tür "küçük" dedektörlerden çok sayıda eğitip her dedektörün görüntü üzerinde gezinmesini sağlamaya ne dersiniz? Slaytta iki kuş görüntüsü vardır: birinde gaga sol üstte ("sol üst gaga dedektörü"), diğerinde ortadadır ("orta gaga dedektörü"). Bu iki dedektör aynı parametrelere sıkıştırılabilir.

### 12.2 Konvolüsyon ve korelasyon

Hoca konvolüsyonun dersin ilk haftalarında anlatıldığını ve korelasyonla farkının konuşulduğunu hatırlattı. Konvolüsyonda çekirdek hem $x$'te hem $y$'de çevrilir, yani 180 derece döndürülür. Çekirdeğin katsayıları simetrikse döndürme sonucu değiştirmez ve korelasyon ile konvolüsyon aynı sonucu verir. Katsayılar asimetrikse sonuç değişir.

### 12.3 $6\times6$ ikili görüntü örneği

Örnekte $6\times6$ ikili bir görüntü ve iki filtre verilir. Birinci filtrenin köşegeninde 1'ler vardır ve köşegen çizgileri algılamaya elverişlidir; ikinci filtrenin orta sütunu 1'dir ve dikey çizgileri algılamaya elverişlidir. Görüntü ve filtreler (ekrandan, 02:05:00 ve 02:10:00):

Görüntü:

$$\begin{bmatrix} 1&0&0&0&0&1 \\ 0&1&0&0&1&0 \\ 0&0&1&1&0&0 \\ 1&0&0&0&1&0 \\ 0&1&0&0&1&0 \\ 0&0&1&0&1&0 \end{bmatrix}$$

$$\text{Filtre 1} = \begin{bmatrix} 1&-1&-1 \\ -1&1&-1 \\ -1&-1&1 \end{bmatrix}, \qquad \text{Filtre 2} = \begin{bmatrix} -1&1&-1 \\ -1&1&-1 \\ -1&1&-1 \end{bmatrix}$$

Adım (stride) 1 alınır: filtre görüntü üzerinde birer piksel kaydırılarak uygulanır. Filtre 1 sol üst köşeye yerleştirildiğinde örtüşen pencere $\begin{bmatrix}1&0&0\\0&1&0\\0&0&1\end{bmatrix}$'dir; köşegendeki üç 1 filtrenin köşegenindeki 1'lerle çarpılır, diğer gözler 0 olduğundan katkı vermez ve sonuç $3$ olur. Filtre bir sağa kaydırılınca sonuç $-1$ olur. Hoca adımları sınıfla birlikte hesapladı (slayttaki animasyon tam çalışmadı).

$6\times6$ girdi üzerine $3\times3$ maske oturtulduğunda her kenardan birer piksel kaybedilir ve çıktı $4\times4$ olur. Filtre 1'in sonucu (ekrandan, 02:05:00; python ile doğrulandı):

$$\begin{bmatrix} 3&-1&-3&-1 \\ -3&1&0&-3 \\ -3&-3&0&1 \\ 3&-2&-2&-1 \end{bmatrix}$$

En büyük değer olan iki 3 (sol üst ve sol alt), görüntüde filtreyle örtüşen köşegen desenin bulunduğu bölgelerdir. Filtre, aradığı desene uyumlu bölgede en büyük yanıtı üretir; köşegen çizgi aranıyorsa bu filtre iyi sonuç verir.

Aynı işlem diğer filtre için de yapılınca ikinci bir $4\times4$ çıktı elde edilir. Böylece iki filtre ile $6\times6$ görüntü iki adet $4\times4$ çıktıya dönüşür; dolgu yapılmadığı için şekil küçülür.

> **Ek bilgi (derste anlatılmadı):** Filtre 2'nin sonucu karelerde görünmüyor; python ile hesaplandığında $\begin{bmatrix} -1&-1&-1&-1 \\ -1&-1&-2&1 \\ -1&-1&-2&1 \\ -1&0&-4&3 \end{bmatrix}$ çıkar. En büyük değer (3), görüntünün sağ alt kısmındaki dikey 1 dizisine denk gelir. (Burada çekirdek çevrilmeden, korelasyon biçiminde uygulanmıştır; CNN'lerde yaygın kullanım budur.)

Hoca bu örneği elle tasarlanan özniteliklerle karşılaştırdı: filtreler elle düzenlenirse insanın aklına gelenler sınırlıdır; bu, elle tasarlanan öznitelikler için de geçerlidir. CNN ise filtrenin içine çok sayıda farklı katsayı deneyerek hangisinin en iyi olduğunu bulmaya çalışır. Maskeyi elle hazırlamak sınırlı başarı getirirken, ağın arayarak bulması daha büyük başarı getirir. Bu yüzden CNN, öznitelik çıkarmada insandan daha iyi, insanın görebileceğinden daha karmaşık öznitelikler yakalayabilir.

### 12.4 Renkli görüntüde konvolüsyon

Renkli görüntüde RGB olmak üzere üç renk kanalı vardır. İkili görüntü için $3\times3$'lük maske kullanılırken, renkli görüntüde her renk kanalı için bir $3\times3$ maske gerekir; bu yüzden filtreler $3\times3\times3$ olur (ekrandan, 02:10:00). Slaytta Filtre 1 ve Filtre 2'nin üç katmanlı biçimleri ile kırmızı, yeşil ve mavi kanallardan oluşan renkli görüntü ve üç katmanlı $6\times6$ matris gösterilir. Hoca filtre boyutunu girişin özelliğine göre seçtiğimizi, kaç adet filtre kullanılacağını da bizim belirlediğimizi söyledi; örnekte iki filtre vardır.

**Soru (hocanın sınıfa sorusu):** Her renk kanalı için bir tane olan $3\times3$ filtre kaç çıktı üretir; üç tane mi? Girdi $6\times6$ ve RGB, iki adet $3\times3\times3$ filtre uygulanıyorsa çıktı ne olur? **Cevap:** Hoca kanalların bağımsız işlenmediğini, üç boyutlu bir konvolüsyon yapıldığını ve sonucun kanallar üzerinden toplandığını söyledi. Bu derste çıktının tam boyutu açıkça söylenmedi; hoca filtre boyutları ve çıktı boyutlarının sonraki derslerde örneklerle ayrıntılı işleneceğini ve sık sorulacağını belirtti. <!-- BELİRSİZ: sınıftan gelen cevaplar altyazıda anlaşılmıyor. -->

> **Hocanın vurgusu:** Filtre boyutları ve ürettikleri çıktının boyutu sıklıkla sorulacak; ezbere gidilmemeli.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Düzlemi $[5,8]$ noktası etrafında $\pi/2$ döndüren $3\times3$ matrisi verin. İpucu: önce $[5,8]$ noktasını yeni bir koordinat çerçevesinin orijinine taşıyan $D_{-5,-8}$ matrisini türetin; istenen matris $D_{5,8}\, R_{\pi/2}\, D_{-5,-8}$ birleşimidir. Matrisinizin $[5,8]$, $[6,8]$ ve $[5,9]$ noktalarını doğru dönüştürdüğünü kontrol edin.

> **Çözüm (derste tahtada yapıldı, tahta karelerde görünmüyor; python ile doğrulandı):** $M = \begin{bmatrix} 0 & -1 & 13 \\ 1 & 0 & 3 \\ 0 & 0 & 1 \end{bmatrix}$. Kontrol: $[5,8]\to[5,8]$, $[6,8]\to[5,9]$, $[5,9]\to[4,8]$. Ara adımlar bölüm 6.2'dedir.

**Soru 2** (derste sözlü, 00:29:58): Döndürme saat yönünün tersine değil de saat yönünde yapılsaydı döndürme matrisi ne olurdu?

> **Çözüm (derste verilmedi):** Saat yönünde $\theta$ kadar döndürmek, saat yönünün tersine $-\theta$ kadar döndürmektir. $\cos(-\theta)=\cos\theta$, $\sin(-\theta)=-\sin\theta$ olduğundan matris $\begin{bmatrix} \cos\theta & \sin\theta \\ -\sin\theta & \cos\theta \end{bmatrix}$ olur; negatif işaret alt satıra geçer. Aynı sonuç birim vektörlerden de türetilir: $[1,0]\to[\cos\theta, -\sin\theta]$, $[0,1]\to[\sin\theta, \cos\theta]$.

**Soru 3** (derste sözlü, 01:57:12): Bir konvolüsyon katmanının girdisi $32\times32$, çıktısı 6 adet $28\times28$ özellik haritasıdır. Dolgu yapılmadığına göre filtreler kaça kaçtır?

> **Çözüm (derste verildi):** Görüntü her kenardan 2 piksel küçülmüştür: $32 - F + 1 = 28 \Rightarrow F = 5$. Filtreler $5\times5$'tir ve 6 farklı filtre kullanılmıştır.

**Soru 4** (ekrandan, 02:05:00): $6\times6$ ikili görüntüye (bölüm 12.3) Filtre 1 $\begin{bmatrix} 1&-1&-1 \\ -1&1&-1 \\ -1&-1&1 \end{bmatrix}$ adım 1 ile uygulanırsa çıktı ne olur?

> **Çözüm (ekrandan; python ile doğrulandı):** Çıktı $4\times4$'tür: $\begin{bmatrix} 3&-1&-3&-1 \\ -3&1&0&-3 \\ -3&-3&0&1 \\ 3&-2&-2&-1 \end{bmatrix}$. En büyük değerler (3) köşegen desenin bulunduğu sol üst ve sol alt konumlardadır.

**Soru 5** (derste sözlü, 02:08:02): Girdi $6\times6$ RGB görüntü ve iki adet $3\times3\times3$ filtre uygulanırsa çıktı ne olur?

> **Çözüm (derste verilmedi):** Her filtre üç kanal üzerinden toplanan tek bir $4\times4$ harita üretir (dolgusuz, adım 1: $6-3+1=4$). İki filtre ile çıktı $4\times4\times2$ olur.

## Dersin Toparlaması

Dersin ilk yarısında model ile görüntü arasında karşılık kurmak için gereken iki boyutlu afin dönüşümler türetildi. Ölçekleme ve döndürme $2\times2$ matrislerle yazılabilen doğrusal işlemlerdir; öteleme ise orijini kendisine götürmediği için doğrusal değildir ve homojen koordinatlara geçilerek $3\times3$ matrisle ifade edilir. Bu sayede bütün dönüşümler önceden çarpılıp tek bir matrise birleştirilebilir; bir nokta etrafında döndürme de "merkezi orijine taşı, döndür, geri taşı" mantığıyla $D_{5,8} R_{\pi/2} D_{-5,-8}$ örneğinde gösterildi. Kamera düzleme dik baktığında görüntü ile dünya arasındaki dönüşümün parametreleri iki nokta eşleşmesiyle bulunabilir.

İkinci yarıda elle tasarlanan özniteliklerden HOG adım adım incelendi (gradyan, $16\times16$ bloklar, $8\times8$ hücreler, 9 kutulu histogram, oyların komşu kutulara paylaştırılması, blok normalizasyonu, 3780 boyutlu vektör). Ardından ilgi noktası tespiti, tekrarlanabilirlik sorunu ve Harris köşe dedektörünün pencere kaydırma fikri anlatıldı. Son olarak geleneksel öznitelik çıkarma + sınıflandırıcı akışı ile derin öğrenme akışı karşılaştırıldı ve CNN'e giriş yapıldı: küçük filtrelerin görüntü üzerinde gezdirilmesi, çıktı boyutunun filtre boyutuna bağlı olarak küçülmesi ve renkli görüntülerde üç boyutlu filtreler. Hoca bir sonraki derste evrişimli sinir ağları, derin sinir ağları ve maksimum havuzlama (max pooling) konularını, filtre boyutlarına göre çıktı boyutlarının hesabıyla birlikte ayrıntılı işleyeceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
