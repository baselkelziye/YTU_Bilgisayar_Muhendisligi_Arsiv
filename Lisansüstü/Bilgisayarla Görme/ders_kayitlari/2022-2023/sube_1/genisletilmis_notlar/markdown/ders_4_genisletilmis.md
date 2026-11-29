# Ders 4 Genişletilmiş Notu: Uzamsal Keskinleştirme, Kenar Bulma (Gradyan, Laplasyen, LoG), Global Eşikleme ve Bağlantılı Bileşen Etiketleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uzamsal Keskinleştirmenin Amacı
- 2. Bir Boyutlu İşarette Birinci ve İkinci Türev
- 3. Laplasyen Operatörü
- 4. Laplasyen ile Görüntü Keskinleştirme
- 5. Keskin Olmayan Maskeleme ve Yüksek Artırımlı Süzgeç
- 6. Birinci Türev: Gradyan Operatörü
- 7. Roberts, Prewitt ve Sobel Maskeleri
- 8. Python Uygulaması: Sobel ile Kenar Bulma
- 9. Marr-Hildreth Kenar Bulucu (LoG Filtresi)
- 10. Eşikleme ve Bölütleme
- 11. İteratif Global Eşikleme
- 12. Bağlantılı Bileşen Etiketleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Uzamsal Keskinleştirmenin Amacı

Önceki derste uzamsal filtreler, ortalama (averaging) ve Gauss filtreleri işlenmişti. Bu ders, o konunun devamı olan uzamsal keskinleştirme filtreleri (sharpening spatial filters) ile açıldı. Slaytta keskinleştirmenin temel amacı "parlaklıktaki geçişleri vurgulamak" diye verildi (ekrandan, 00:10:00).

Hoca, alçak geçiren filtre (low pass filter) diye de anılan ortalama filtresinin bulanıklaşma sorunu yarattığını hatırlattı. Ortalama alma komşuluktaki piksellerin toplanmasıdır ve integrale benzer. Slayttaki akıl yürütme şudur: bulanıklaştırma komşulukta ortalama almakla, yani integrale benzeyen bir işlemle yapılıyorsa, keskinleştirme bunun tersi olan uzamsal türevle (differentiation) yapılabilir. Türev bir çıkarma, integral bir toplama işlemine karşılık gelir.

Elimizdeki görüntünün bulanıklığı yalnız bir ortalama filtresinden kaynaklanmayabilir; görüntü zaten bulanık çekilmiş olabilir. Her iki durumda da amaç, görüntüyü görüntü uzayında (spatial domain) birinci ve ikinci türev operatörleriyle daha keskin hale getirmektir. Hoca türev operatörünün görüntü işlemede çok kullanılan bir araç olduğunu, temel mantığı bir boyutlu işarette anlaşılırsa pek çok yerde farklı amaçlarla kullanılabileceğini söyledi.

## 2. Bir Boyutlu İşarette Birinci ve İkinci Türev

### 2.1 Örnek tarama satırı

Hoca bir görüntünün tek bir satırını, yani taranmış satırı (scan line) bir boyutlu işaret olarak ele aldı. Satırdaki piksellerin parlaklık (intensity) değerleri slaytta şöyledir (ekrandan, 00:15:00):

```text
Tarama satırı : 6  6  6  6  5  4  3  2  1  1  1  1  1  1  6  6  6  6  6
```

Bu satırda üç tür bölge vardır:

- Sabit parlaklık (constant intensity): başta değişmeden giden 6'lar ve ortadaki 1'ler.
- Rampa (ramp): 6'dan 5, 4, 3, 2, 1'e yavaş yavaş azalan bölge.
- Basamak (step): 1'den 6'ya keskin, ani çıkış.

### 2.2 Birinci türev

Birinci türev, sağdaki pikselin parlaklığından soldakinin çıkarılması ve sonucun soldaki pikselin altına yazılmasıyla bulunur:

$$f'(x) = f(x+1) - f(x)$$

Satıra uygulandığında sabit bölgede fark 0'dır. Rampa doğrusal bir hızla değiştiği için rampa boyunca her fark $-1$ çıkar. Basamakta $6 - 1 = 5$ elde edilir, sonra yine 0'lar gelir.

### 2.3 İkinci türev

İkinci türev, birinci türevin sonuçları giriş kabul edilerek bir kez daha türev alınmasıdır. Ara adım olarak iki ardışık birinci türev farkının farkı alınır:

$$f''(x) = [f(x+1) - f(x)] - [f(x) - f(x-1)] = f(x+1) + f(x-1) - 2f(x)$$

Slayttaki türev satırları şöyledir (ekrandan, 00:15:00; tablo hizası için başlangıç bölümü kısaltıldı):

| Bölge | Birinci türev | İkinci türev |
|---|---|---|
| Sabit 6'lar | 0 | 0 |
| Rampanın başı | −1 | −1 |
| Rampa boyunca | −1, −1, −1, −1 | 0, 0, 0, 0 |
| Rampanın sonu (1'lere geçiş) | 0 | +1 |
| Sabit 1'ler | 0 | 0 |
| Basamak (1 → 6) | 5 | +5, −5 |
| Sabit 6'lar | 0 | 0 |

Python ile yeniden hesaplanan tam diziler şunlardır ve ekrandaki satırlarla uyumludur:

```text
Birinci türev : 0  0  0 -1 -1 -1 -1 -1  0  0  0  0  0  5  0  0  0  0
İkinci türev  :    0  0 -1  0  0  0  0  1  0  0  0  0  5 -5  0  0  0
```

Slaytın alt grafiğinde birinci ve ikinci türevin değişimi birlikte çizilmiştir. Basamakta ikinci türevin $+5$'ten $-5$'e geçtiği yer sıfır geçişi (zero crossing) diye işaretlenmiştir.

### 2.4 Türevlerin özellikleri

Hoca yorumları slayttaki listeyle toparladı (ekrandan, 00:20:00):

- Birinci türev:
  - Sabit parlaklık bölgelerinde sıfır olmalıdır.
  - Bir basamağın ya da rampanın başlangıcında (onset) sıfırdan farklı olmalıdır.
  - Rampa boyunca sıfırdan farklı olmalıdır.
- İkinci türev:
  - Sabit bölgelerde sıfır olmalıdır.
  - Bir basamağın ya da rampanın başlangıcında ve bitişinde sıfırdan farklı olmalıdır.
  - Sabit eğimli rampa boyunca sıfır olmalıdır.

Hoca rampa üzerindeki sıfırdan farklı değerin her zaman $-1$ olmak zorunda olmadığını, örnekte değişim sabit olduğu için hep $-1$ çıktığını, başka bir rampada $-2, -3, -4$ gibi değerler de görülebileceğini belirtti.

İkinci türevdeki önemli ayrım, sıfırdan farklı değerin değişimin hem başladığı hem bittiği noktada oluşmasıdır. Hoca tablette açıktan gittikçe koyulaşan bir bölge çizdi: böyle bir kenar geçişinde ikinci türev iki yerde işaret üretir, aradaki sabit eğimli kısımda ise sıfırdır. Slayttaki ifadeyle ikinci türev, sıfırlarla ayrılmış bir piksel kalınlığında çift kenar (double edge) üretir. Bu, ikinci türevin bir hassasiyetidir ve daha ayrıntılı kenar bilgisi verir.

Bu bakış açısı keskinleştirme için çok faydalıdır: kenarın başladığı ve bittiği noktalar güçlendirilebilirse görüntüde aranan netleşme sağlanır. Bu yüzden keskinleştirme için önce ikinci türeve odaklanıldı.

## 3. Laplasyen Operatörü

### 3.1 Tanım ve izotropi

İki boyutlu bir görüntü $f(x,y)$ için ikinci türev operatörü Laplasyen (Laplacian) diye adlandırılır:

$$\nabla^2 f = \frac{\partial^2 f}{\partial x^2} + \frac{\partial^2 f}{\partial y^2}$$

Her doğrultuda ayrı türev alınır ve sonuçlar toplanır. Hoca bu filtrenin izotropik (isotropic) olduğunu ve izotropik filtrenin önemli özelliğinin döndürmeden bağımsızlık (rotation invariance) olduğunu anlattı. Bunun anlamı şudur: giriş görüntüsü önce örneğin 45 ya da 90 derece döndürülüp sonra Laplasyen uygulanırsa, sonuç önce filtreyi uygulayıp sonra döndürmekle aynıdır.

> **Ders sonrası not:** Hoca izotropiyi bir yerde "eksenlerden bağımsız olarak her değişken için ayrı ayrı türev alabilme" diye de tarif etti. Büyük olasılıkla burada iki ayrı özellik karışmıştır: doğrultu doğrultu türev alıp toplamak Laplasyenin tanımıdır, izotropi ise filtre tepkisinin yönden bağımsız olması, yani döndürmeden bağımsızlıktır.

> **Hocanın vurgusu:** Laplasyen operatörü ikinci türevin genel adıdır. Birinci türev ise gradyan operatörü diye geçer; kavramlar doğru yerleştirilmelidir.

### 3.2 Maskenin türetilmesi

Hoca tablette bir satırı $f(x-1)$, $f(x)$, $f(x+1)$ diye çizdi (ekrandan, 00:25:00). Birinci türevler $f(x) - f(x-1)$ ve $f(x+1) - f(x)$'tir. İkinci türev bu ikisinin farkıdır; iki tane $-f(x)$ toplanır ve $-2f(x)$ olur:

$$\frac{\partial^2 f}{\partial x^2} = f(x+1,y) + f(x-1,y) - 2f(x,y)$$

Burada $y$ sabit tutulmuştur. Filtre katsayısı olarak yazılırsa merkez $-2$, sol ve sağ komşular $+1$'dir. $y$ doğrultusunda da merkezi $-2$, üst ve altı $+1$ olan dikey bir katsayı dizisi elde edilir:

$$\frac{\partial^2 f}{\partial y^2} = f(x,y+1) + f(x,y-1) - 2f(x,y)$$

> **Ders sonrası not:** Hoca katsayıları sözlü anlatırken bir yerde merkez katsayısını "2" dedi; türetmede ve slaytta görüldüğü gibi doğrusu $-2$'dir.

İki filtre toplanırsa 3×3 bir maske elde edilir: merkezde $-4$, kuzey, güney, doğu ve batı komşularında $1$, ara yönlerde $0$:

$$\nabla^2 f(x,y) = f(x+1,y) + f(x-1,y) + f(x,y+1) + f(x,y-1) - 4f(x,y)$$

### 3.3 Laplasyen maskeleri

Slayttaki dört maske şunlardır (ekrandan, 00:30:00):

| Maske | Satır 1 | Satır 2 | Satır 3 | Açıklama |
|---|---|---|---|---|
| (a) | 0 1 0 | 1 −4 1 | 0 1 0 | Yalnız ana yönler |
| (b) | 1 1 1 | 1 −8 1 | 1 1 1 | Çapraz yönler de dahil |
| (c) | 0 −1 0 | −1 4 −1 | 0 −1 0 | (a)'nın işaret tersi |
| (d) | −1 −1 −1 | −1 8 −1 | −1 −1 −1 | (b)'nin işaret tersi |

(a) maskesi yalnız ana yönlerdeki farkları kullanır. Filtre, kuzeydoğu, kuzeybatı, güneydoğu ve güneybatı yönlerini de içine alacak şekilde geliştirilirse (b) maskesi elde edilir; bütün yönler kullanıldığı için merkez $-8$ olur ve ara yönlere de $1$ eklenir. Bu, iyileştirilmiş Laplasyen maskesidir.

Maskeler işaretleri ters çevrilerek de kullanılabilir: merkez $+8$, diğerleri $-1$. Hocaya göre hepsi çalışır; en iyisi ara yönleri de kullandığı için (b) ya da onun işaret tersi (d) maskesidir.

## 4. Laplasyen ile Görüntü Keskinleştirme

### 4.1 Keskinleştirme formülü

Amaç, Laplasyen operatöründen yararlanarak keskinleştirme yapmaktır. Görüntü Laplasyen operatöründen geçirilir ve sonuç orijinal görüntü $f(x,y)$ ile birleştirilir; elde edilen $g(x,y)$ keskinleştirilmiş görüntüdür (sharpened image):

$$g(x,y) = f(x,y) + c\,\nabla^2 f(x,y)$$

Merkez katsayısı negatif olan maske ($-4$ ya da $-8$) kullanılıyorsa $c = -1$, pozitif olan kullanılıyorsa $c = +1$ alınır. <!-- BELİRSİZ: Formülün yazıldığı slaytın karesi yakalanmadı; formül altyazıdaki anlatımdan ve c işareti kuralından kuruldu. -->

Mantık şudur: ikinci türev, görüntü geçişlerinde kenarın başladığı ve bittiği noktalarda işaret üretir. Bu işaret giriş görüntüsüyle birleştirilince kenarların başlangıç ve bitiş noktaları güçlenir, kenarlar daha keskin hale gelir.

### 4.2 Ay görüntüsü örneği

Slaytta ayın kuzey kutbuna ait bir örnek gösterildi:

- (a) Bulanık görüntü (blurred image).
- (b) Ölçeklenmemiş Laplasyen çıkışı (Laplacian without scaling).
- (c) Laplasyen çıkışının ölçeklenmiş hali.
- (d) ve (e) Keskinleştirilmiş görüntüler: hocaya göre biri merkezi $-4$ olan maskeyle, diğeri merkezi $-8$ olan maskeyle elde edilmiştir.

Hoca bulanık görüntüyle en alttaki keskinleştirilmiş görüntünün karşılaştırılmasını istedi. Öğrenciler $-4$ maskesiyle farkın çok belirgin olmadığını, $-8$ maskesiyle görüntünün daha net olduğunu söyledi. Bir öğrenci ay yüzeyindeki çukurların (kraterlerin) kenarlarının çok keskinleştiğini belirtti. Hoca da bazı bölgelerde sonucun eş yükselti (izohips) haritalarına benzediğini söyledi.

## 5. Keskin Olmayan Maskeleme ve Yüksek Artırımlı Süzgeç

### 5.1 Bir boyutlu gösterim

Hoca bu konuyu, kavramı anlamak için çok faydalı bulduğu bir boyutlu bir örnekle anlattı. Slaytta dört grafik vardır (ekrandan, 00:35:00):

- (a) Orijinal işaret: sabit parlaklık, yavaş yükselen bir rampa ve yine sabit parlaklık.
- (b) Bulanık işaret: köşelerdeki keskin geçişler yumuşamıştır; orijinal kesikli çizgiyle gösterilmiştir.
- (c) Keskin olmayan maske (unsharp mask): rampanın başında küçük bir çukur, sonunda küçük bir tepe.
- (d) Keskinleştirilmiş işaret: (c)'nin (a)'ya eklenmesiyle elde edilir; rampanın başında bir inme, sonunda bir aşma oluşur.

Orijinal işarete $f(x)$, bulanık haline $\bar f(x)$ denirse, ikisi arasındaki fark alındığında elde yalnız iki grafiğin ayrıştığı köşe bölgeleri kalır. Buradaki maske, Laplasyen filtreden değil, basit bir çıkarma işleminden elde edilir.

### 5.2 Algoritma

Slayttaki adımlar şunlardır:

- 1. Orijinal görüntüyü bulanıklaştır (blur the original image).
- 2. Bulanık görüntüyü orijinalden çıkar; elde edilen farka maske (mask) denir.
- 3. Maskeyi orijinal görüntüye ekle.

Formülle:

$$g_{mask}(x,y) = f(x,y) - \bar f(x,y)$$

$$g(x,y) = f(x,y) + k \cdot g_{mask}(x,y)$$

Burada $g$ çıkış, $f$ giriş görüntüsüdür. Hoca, slaytta $k$'nın 1'den büyük ya da küçük olmasına göre farklı etkiler elde edilebildiğinin belirtildiğini söyledi. Bu yöntem Laplasyen filtreye bir alternatiftir.

> **Ders sonrası not:** Hoca maske $k$ ile çarpılıp orijinale eklendiğinde "bulanık (blurred) bir görüntü" elde edildiğini söyledi; doğrusu keskinleştirilmiş görüntüdür, slaytta da (d) grafiği "Sharpened signal" diye adlandırılmıştır.

> **Ek bilgi (derste anlatılmadı):** Gonzalez-Woods kitabındaki tanıma göre $k = 1$ seçimi keskin olmayan maskeleme (unsharp masking), $k > 1$ seçimi yüksek artırımlı süzgeç (highboost filtering) adını alır. $k < 1$ seçildiğinde maskenin katkısı azaltılmış olur.

> **Hocanın vurgusu:** Lisansta görüntü işleme dersi alınmış olabilir, ama bu derste işin matematiksel tarafı incelenmelidir. "Sobel maskesini al, birinci türevi elde et" demek yetmez; yapılan işin matematiksel arka planı anlaşılmalıdır. Bu, özellikle yüksek lisans ve doktora öğrencilerine çok şey kazandırır.

## 6. Birinci Türev: Gradyan Operatörü

### 6.1 Gradyan vektörü

Hoca başa dönüp birinci türevi ayrıntılı ele aldı. Slaytın başlığı "birinci türevle (doğrusal olmayan) görüntü keskinleştirme: gradyan"dır (ekrandan, 00:40:00). Görüntü işlemede birinci türev, gradyanın büyüklüğü kullanılarak uygulanır. $f(x,y)$ fonksiyonunun $(x,y)$ noktasındaki gradyanı iki boyutlu bir sütun vektördür:

$$\nabla f \equiv \text{grad}(f) = \begin{bmatrix} g_x \\ g_y \end{bmatrix} = \begin{bmatrix} \dfrac{\partial f}{\partial x} \\[2mm] \dfrac{\partial f}{\partial y} \end{bmatrix}$$

Gradyan operatörü de iki boyutlu işarette her değişken için ayrı türev alır: $x$ doğrultusunda $g_x$, $y$ doğrultusunda $g_y$.

### 6.2 Büyüklük ve yön

Bu vektörün büyüklüğü (magnitude) değişimin miktarını, yönü (direction) değişimin doğrultusunu verir. İki boyutlu bir vektörün büyüklüğü bileşenlerin karelerinin toplamının karekökü, yönü ise $g_y / g_x$'in arktanjantıdır:

$$M(x,y) = \sqrt{g_x^2 + g_y^2}$$

$$\alpha(x,y) = \tan^{-1}\left(\frac{g_y}{g_x}\right)$$

Slaytta büyüklük formülünün yeri boş kalmıştı; hoca formülü sözlü olarak verdi ve yön formülünün de slayta eklenmesi gerektiğini belirtti. Slayttaki tanıma göre $M(x,y)$, gradyan vektörü doğrultusundaki değişim hızının $(x,y)$'deki değeridir. Gradyan operatörü kenar bulmada (edge detection) da kullanılır; orada kenarın yönelimi ve büyüklüğü hakkında bilgi verir.

### 6.3 İki gözlü ve merkezi fark

Gradyan, sağdaki pikselden soldakinin çıkarılmasıyla elde edilir. Bu işlem $x$ ve $y$ doğrultularında iki gözlü bir maskenin katsayılarıyla ($-1$, $+1$) ifade edilebilir. Ancak iki gözlü maske yerine üç gözlü bir maske kullanıp merkezi (centered) türev almak daha doğrudur. Merkezi işlemde merkez piksel için, merkezin sağındaki pikselden solundaki çıkarılır ve sonuç merkez pikselin yerine yazılır.

## 7. Roberts, Prewitt ve Sobel Maskeleri

### 7.1 Maskeler

Slaytta 3×3 bir görüntü bölgesi $z_1, \dots, z_9$ ile gösterilmiş ve $z_5$ noktasındaki gradyanı hesaplayan maskeler verilmiştir (ekrandan, 00:45:00):

| Operatör | Birinci maske | İkinci maske |
|---|---|---|
| Roberts (2×2) | $\begin{bmatrix}-1&0\\0&1\end{bmatrix}$ | $\begin{bmatrix}0&-1\\1&0\end{bmatrix}$ |
| Prewitt | $\begin{bmatrix}-1&-1&-1\\0&0&0\\1&1&1\end{bmatrix}$ | $\begin{bmatrix}-1&0&1\\-1&0&1\\-1&0&1\end{bmatrix}$ |
| Sobel | $\begin{bmatrix}-1&-2&-1\\0&0&0\\1&2&1\end{bmatrix}$ | $\begin{bmatrix}-1&0&1\\-2&0&2\\-1&0&1\end{bmatrix}$ |

### 7.2 Bir maskenin hangi yönü bulduğu

Hoca maskenin yönünü bir çizgi üzerinden açıkladı. Yatay bir çizgi düşünülsün. Çizginin üstündeki bir piksel $-1$ ile, çizginin içindeki bir piksel $+1$ ile çarpılıp fark alınırsa, yani üst satırı $-1$, alt satırı $+1$ olan maske kullanılırsa yatay doğrultudaki çizgilerin varlığı tespit edilir. Dikey bir çizgide ise çizginin dışındaki piksel $-1$ ile, içindeki $+1$ ile çarpılır; sol sütunu $-1$, sağ sütunu $+1$ olan maske dikey çizgileri bulur. Bir maskeye bakarak, hangi yöndeki doğruyu ya da değişimi algıladığı bu mantıkla çözümlenebilir.

### 7.3 Prewitt ile Sobel farkı

Yukarıdaki Prewitt maskesi birinci türevi hesaplar. Sobel ise şunu düşünür: merkez piksel için işlem yapılırken ve amaç yatay çizgileri bulmaksa, kuzey ve güney komşuları ara yönlerdeki komşulara göre merkeze daha yakındır; bu yüzden onların katsayıları daha güçlü olmalıdır. Sobel bu nedenle kuzey-güney yönündeki katsayıları iki katına çıkarır. Prewitt ile Sobel arasındaki tek fark budur.

Hocaya göre ikisi aşağı yukarı aynı yıllarda ortaya atılmıştır; maske mantığını ilk oturtan Prewitt'tir, ama katsayıları merkeze yakınlığa göre iki katına çıkaran Sobel'in filtresi daha meşhur olmuştur. Prewitt maskesi pek kullanılmaz; yatay ve dikey değişimleri bulmak için daha çok Sobel maskesi kullanılır.

Çapraz değişimleri bulmak için de maskeler vardır; slayttaki 2×2 Roberts çapraz gradyan operatörü (Roberts cross gradient operator) bunun örneğidir. Ancak 2×2 maskeler pek kullanılmaz; yaygın kullanılan Sobel'in iki maskesidir.

## 8. Python Uygulaması: Sobel ile Kenar Bulma

Teorik anlatımdan sonra hoca, haftanın paylaşılan Jupyter defterini ("Lect2-5 Image Sharpening") gösterdi (ekrandan, 00:50:00). Örnek görüntü `building.tif` bir binadır; duvarları ince tuğlalarla örüldüğü ve çatısında kiremit çizgileri olduğu için hem yatay hem dikey çizgileri görmek açısından güzel bir örnektir. Ekrandaki kodun okunan kısmı şöyledir:

```python
%matplotlib inline
import matplotlib.pyplot as plt
import numpy as np
from skimage import io
import scipy.ndimage as ndi

image = io.imread('TestImages/building.tif')
plt.imshow(image, cmap='gray')

horizontal_kernel = np.array([
    [1, 2, 1],
    [0, 0, 0],
    [-1, -2, -1]
])
gradient_horizontal = ndi.convolve(image.astype(float),
                                   horizontal_kernel)
fig, ax = plt.subplots()
ax.imshow(gradient_horizontal, cmap='gray');

vertical_kernel = np.array([
    [1, 0, -1],
    # ... (kalan satırlar karede görünmüyor)
```

<!-- BELİRSİZ: Dikey çekirdeğin kalan iki satırı karede görünmüyor; büyük olasılıkla [2, 0, -2] ve [1, 0, -1] satırlarıdır. -->

Yatay çekirdekle okunan görüntü arasında konvolüsyon yapılınca yatay değişimler, dikey çekirdekle dikey değişimler belirginleşir. Hoca bu kodun incelenmesini, farklı örneklerin denenmesini ve iki sonucun büyüklüğü alınarak (bkz. 6.2) birleştirilmesini tavsiye etti.

## 9. Marr-Hildreth Kenar Bulucu (LoG Filtresi)

### 9.1 Neden böyle bir filtreye ihtiyaç var?

Aradan sonra hoca Marr-Hildreth kenar bulucuyu anlattı; diğer adı LoG filtresidir, yani Gauss'un Laplasyeni (Laplacian of Gaussian), Gauss filtresinin ikinci türevi (ekrandan, 01:10:00). Slayttaki iki tez şudur:

- (1) Parlaklık değişimleri görüntü ölçeğinden bağımsız değildir; bu yüzden onları bulmak farklı boyutlarda operatörler gerektirir.
- (2) Ani bir parlaklık değişimi birinci türevde bir tepe ya da çukura, ikinci türevde ise sıfır geçişine yol açar.

Çıkış fikri şudur: amaç kenar bulmaktır, ama Laplasyen gibi kenar operatörleri gürültüye çok duyarlıdır, resimdeki her gürültüyü kenar olarak algılar. Bu yüzden kenar bulmadan önce genellikle bir yumuşatma (smoothing) yapılır. Hoca slayta şu akışı çizdi:

```text
Giriş görüntüsü  -->  Alçak geçiren filtre  -->  Kenar bulma
                     (ortalama ya da Gauss)     (Laplasyen)
```

Alçak geçiren filtre yüksek frekansları süzer. Bu filtre ortalama filtresi ya da onun iyileştirilmiş hali olan Gauss filtresi olabilir; Gauss filtresi istenen $\sigma$ değerine göre büyütülüp küçültülebilir. Gürültüden arındırılmış görüntüye sonra Laplasyen, yani ikinci türev uygulanır.

Araştırmacılar, giriş görüntüsüne iki ayrı konvolüsyon uygulamak yerine bu iki aşamayı birleştirmeyi önerdi: Gauss filtresinin ikinci türevi alınır, bundan bir maske üretilir ve işlem tek konvolüsyonla yapılır.

### 9.2 Gauss fonksiyonunun türevleri

Gauss filtresi önünde bir normalleştirme katsayısı bulunan şu ifadedir; hoca katsayıyı sabit kabul etti:

$$G(x,y) = e^{-\frac{x^2+y^2}{2\sigma^2}}$$

> **Ders sonrası not:** Hoca katsayıyı "bir bölü karekök içinde iki pi sigma" diye söyledi. Bu bir boyutlu Gauss'un katsayısıdır ($1/\sqrt{2\pi}\sigma$); iki boyutlu Gauss için katsayı büyük olasılıkla $1/(2\pi\sigma^2)$'dir. LoG maskesinde katsayı yalnız ölçeği değiştirdiği için türetmeyi etkilemez.

Hoca Gauss filtresinin de ayrılabilir (separable) olduğunu, $x$ ve $y$ doğrultularındaki işlemlerin ayrı ayrı yapılabileceğini söyledi. $x$'e göre birinci türev alınırken üstel ifadenin iç türevinden $-2x / 2\sigma^2$ gelir; ikiler sadeleşince:

$$\frac{\partial G}{\partial x} = -\frac{x}{\sigma^2}\, e^{-\frac{x^2+y^2}{2\sigma^2}}, \qquad \frac{\partial G}{\partial y} = -\frac{y}{\sigma^2}\, e^{-\frac{x^2+y^2}{2\sigma^2}}$$

Laplasyen ikinci türev olduğu için bir kez daha türev alınır. Bu kez ifade iki $x$'li çarpandan oluştuğu için çarpım kuralı kullanılır: birincinin türevi çarpı ikinci artı ikincinin türevi çarpı birinci. Böylece $x^2/\sigma^4$ ve $-1/\sigma^2$ terimleri çıkar ve üstel ifade ortak çarpan olarak dışarı alınır:

$$\frac{\partial^2 G}{\partial x^2} = \left(\frac{x^2}{\sigma^4} - \frac{1}{\sigma^2}\right) e^{-\frac{x^2+y^2}{2\sigma^2}}$$

Aynı işlem $y$ için yapılıp iki sonuç toplanınca LoG ifadesi elde edilir:

$$\nabla^2 G(x,y) = \left(\frac{x^2 + y^2 - 2\sigma^2}{\sigma^4}\right) e^{-\frac{x^2+y^2}{2\sigma^2}}$$

<!-- BELİRSİZ: Ekranda gösterilen son ifadenin karesi yakalanmadı; ifade altyazıdaki adımlardan kuruldu ve ders sonrasında sonlu farklarla sayısal olarak doğrulandı. -->

> **Ders sonrası not:** Hoca Gauss filtresinin izotropik olduğunu söyleyip bunu "ayrılabilir filtre" diye açıkladı. İki boyutlu Gauss hem izotropik (dairesel simetrik) hem ayrılabilirdir, ama bunlar büyük olasılıkla farklı özelliklerdir: ayrılabilirlik $G(x,y) = G(x)\,G(y)$ biçiminde çarpanlara ayrılmayı, izotropi yönden bağımsızlığı anlatır.

### 9.3 Meksika şapkası ve 5×5 maske

LoG fonksiyonu $x$ ve $y$'ye göre iki boyutlu çizdirilirse "Meksika şapkası" (Mexican hat) denen şekil çıkar; kenarlarda aşağı doğru negatif loblar vardır (ekrandan, 01:15:00). Hoca slayttaki 3B çizimin aslında LoG'un $-1$ ile çarpılmış hali olduğunu belirtti: orijinal fonksiyon çizdirilirse şapka aşağı bakar, önüne $-1$ konursa yukarı döner. Slayttaki şekil açıklaması da çizimin LoG'un negatifi olduğunu söyler. Kesit grafiğinde iki sıfır geçişi arasındaki uzaklık $2\sqrt{2}\sigma$ diye işaretlenmiştir.

> **Ek bilgi (derste anlatılmadı):** $2\sqrt{2}\sigma$ değeri LoG ifadesinden çıkar: çarpan $x^2+y^2-2\sigma^2$, $r = \sqrt{x^2+y^2} = \sqrt{2}\sigma$'da sıfır olur; merkezin iki yanındaki sıfır geçişleri arasındaki uzaklık bu yüzden $2\sqrt{2}\sigma$'dır.

Slayttaki 5×5 yaklaşık maske şudur (ekrandan, 01:15:00):

$$\begin{bmatrix} 0 & 0 & -1 & 0 & 0 \\ 0 & -1 & -2 & -1 & 0 \\ -1 & -2 & 16 & -2 & -1 \\ 0 & -1 & -2 & -1 & 0 \\ 0 & 0 & -1 & 0 & 0 \end{bmatrix}$$

Merkezde 16, kuzey, güney, doğu ve batı komşularında $-2$ vardır; dıştaki $-1$'ler negatif lobları gösterir. Maskenin katsayıları toplamı 0'dır (ders sonrasında hesaplandı). Slayttaki açıklamaya göre bu maske (a)'daki şekle, yani LoG'un negatifine yaklaşıktır ve uygulamada onun negatifi kullanılabilir. Bu maskeyle görüntü arasında konvolüsyon yapılarak kenar bulunur.

### 9.4 $\sigma$'nın etkisi ve Canny örneği

Hoca haftanın paylaşılan "Lect3-Edge Detection" defterini gösterdi. Defterde gradyan operatörü, büyüklük ve yön, yatay ve dikey kenarlar, Sobel uygulamaları ve Gauss ile yumuşatıp birinci türevle kenar bulma örneği vardır; LoG filtresi örneğinin kodu yoktur, öğrencilerin yazması istendi.

Hoca, en yaygın kullanılan kenar bulucunun Canny kenar bulucu olduğunu, iki aşamalı bir yapısı bulunduğunu, defterde yalnız nasıl kullanıldığının gösterildiğini ve kodunun incelenmesini tavsiye ettiğini söyledi. Canny de LoG gibi farklı seviyelerde kenar bulmayı sağlar.

Gauss filtresinin şeklinin standart sapmaya göre değiştiği önceki derste anlatılmıştı: $\sigma$ büyüdükçe maske boyutu da büyümelidir. Defterdeki örnekte gürültülü bir görüntünün ortasında beyaz bir kare vardır (ekrandan, 01:20:00). Beklenen yalnız karenin kenarlarının bulunmasıdır, ama etraftaki nokta nokta gürültüler de kenar gibi görünebilir:

- $\sigma = 1$ ile yumuşatma yeterli olmaz; gürültüler temizlenmez ve küçük değişimler de birer çizgi gibi görünür.
- $\sigma = 3$ ile gürültüler büyük ölçüde temizlenir ve yalnız karenin kaba hatları (coarse lines) kalır.

Yani $\sigma$ küçükken daha fazla ayrıntı ve çizgi, $\sigma$ büyüdükçe nesnenin kaba hatları görülür; ince çizgiler ve gürültüler silinir. LoG filtresinin mantığı da buna dayanır.

Hoca LoG maskesini kendi kodlarken, $\sigma$'ya bağlı katsayıların türetilen formülden üretilmesini ve maskenin en az $\pm 2.5$-$3\sigma$'ya kadar uzatılmasını önerdi. $\sigma$ büyüyünce maske büyür; daha geniş bir alanda ortalama alındığı için bulanıklık artar ama gürültü daha çok bastırılır.

## 10. Eşikleme ve Bölütleme

Keskinleştirme ve kenar bulmadan sonra ikili görüntü işleme (binary image processing) bölümüne geçildi. Hoca bu bölümde global eşikleme ve bağlantılı bileşen etiketlemeyi anlatacağını, matematiksel morfolojiye bu hafta girmeyeceğini söyledi.

Önceki derste eşikleme tanıtılmıştı. Gri seviye bir görüntüde gri seviye eşikleme (gray level thresholding), en basit bölütleme (segmentation) yöntemidir. Bölütleme, arka planı (background) öndeki nesneden (foreground, object) ayırt etmektir. Slayttaki maddeler şunlardır (ekrandan, 01:25:00):

- Gri seviye eşikleme en basit bölütleme işlemidir.
- Birçok nesne ya da görüntü bölgesi, yüzeylerinin sabit yansıtıcılığı ya da ışık soğurması ile karakterize edilir.
- Eşikleme hesaplama açısından ucuz ve hızlıdır.
- Eşikleme özel donanım kullanılarak kolayca gerçek zamanlı yapılabilir.

Eşik değeri $T$'den büyük ya da eşit pikseller 1 (beyaz), küçük olanlar 0 (siyah) yapılır. Önceki dersteki bloklar örneğinde ideal eşik 95'tir. Asıl sorun eşik değerinin nasıl bulunacağıdır: eşik küçük seçilirse aşırı bölütleme (over-segmentation), büyük seçilirse eksik bölütleme (under-segmentation) olur.

## 11. İteratif Global Eşikleme

### 11.1 Algoritma

Gonzalez'in görüntü işleme kitabındaki global eşikleme, $T$'yi bulmak için önerilmiş basit ve iteratif bir yöntemdir. Hoca bir histogram çizdi: yatay eksende görüntüdeki en küçük (min) ve en büyük (max) parlaklık işaretlendi. Bunlar ölçeğin 0 ve 255 uçları değil, o görüntüde gerçekten görülen en düşük ve en yüksek parlaklıktır. Slayttaki adımlar şunlardır (ekrandan, 01:30:00):

- 1. $T$ için bir başlangıç tahmini seç. Önerilen başlangıç, görüntüdeki en küçük ve en büyük parlaklığın orta noktasıdır ($T_{init}$).
- 2. Görüntüyü $T$ ile böl. İki piksel grubu oluşur: $G_1$, parlaklığı $\geq T$ olan piksellerden; $G_2$, parlaklığı $< T$ olan piksellerden oluşur.
- 3. $G_1$ ve $G_2$ bölgelerindeki piksellerin ortalama parlaklıkları $\mu_1$ ve $\mu_2$'yi hesapla.
- 4. Yeni eşiği hesapla: $T = \dfrac{\mu_1 + \mu_2}{2}$.
- 5. Ardışık iterasyonlardaki $T$ farkı önceden belirlenen $T_0$ parametresinden küçük olana kadar 2-4. adımları tekrarla.

Hoca bu yöntemin oldukça basit olduğunu söyledi ve iki iterasyonun kağıt üzerinde hesaplanacağı küçük bir alıştırmanın dersin duyuru sayfasına konacağını belirtti.

### 11.2 Neden tekrar ediliyor?

**Soru:** İlk adımda $T$ zaten bulunuyor; tekrarlamanın ne faydası var, sonucu çok etkileyeceğini düşünmüyorum.

**Cevap:** $T$ değişir. Ortada başlangıç olarak işaretlenen $T$'nin yeri sağa ya da sola kayar. Birinci iterasyonun sonunda $\mu_1$ ve $\mu_2$ bölge bazlı hesaplandığı için yeni $T$ dağılımın şekline bağlıdır. Histogramda görülmesi beklenen şey bir vadidir (valley); bu vadi arka planı ve nesneleri birbirinden ayırır. Başlangıçta orta nokta seçilir, ama dağılımın bir tarafı dar ise $T$ o yöne kayar. Aynı kalmayacağı kesindir; iki üç adımda ideal $T$'ye ulaşılır. Amaç, tam ortada olmayan, biraz sağa ya da sola kaymış o vadiyi bulmaktır. Bloklar örneğinde 0-255 aralığının orta noktası 128'dir, ama ideal eşik 95'tir; bunu bulmak için iki üç iterasyon gerekir.

Hoca tablette sarı kalemle iki tepeli bir histogram çizip $T$'nin başlangıçtan vadiye doğru kaydığını gösterdi (ekrandan, 01:35:00). Bloklar örneğinin histogramında vadi bir dip olarak görülebilir; ama bazı blokların gri ve koyu tonlarda olması işi zorlaştırır ve vadi çok belirgin değildir. Global eşikleme çok ilkel bir çözümdür, ama hızlı yakınsar.

### 11.3 Otsu eşikleme

En çok kullanılan ve bilinen eşikleme yöntemi Otsu eşiklemedir. Hocaya göre Otsu'nun iddiası en doğru eşiği bulmak değil, hızlı yakınsaması ve daha az işlemle sonuca ulaşmasıdır; iyi çalıştığı ve hızlı olduğu için yaygın kullanılır ve hazır kütüphanelerde bulunur.

**Soru:** Otsu global eşiklemeden mi sayılır?

**Cevap:** Hayır, ikisi farklı algoritmalardır, farklı çözümlerdir.

**Soru:** Global eşiklemenin hazır fonksiyonu var mı?

**Cevap:** Sanıyorum yok; bu Gonzalez'in kitabındaki algoritmalardan biridir. Global eşikleme adımlarının elle yazılması gerekir.

> **Ek bilgi (derste anlatılmadı):** Otsu yöntemi iteratif değildir; histogramdaki her olası $T$ için iki sınıf arasındaki varyansı (between-class variance) hesaplar ve bunu en büyük yapan $T$'yi seçer. Histogram üzerinden çalıştığı için hesaplaması hızlıdır. Bu yüzden "hızlı yakınsama" yerine büyük olasılıkla "histogram üzerinden hızlı hesaplama" demek daha doğrudur.

## 12. Bağlantılı Bileşen Etiketleme

### 12.1 Tanım ve örnek

Bağlantılı bileşen etiketlemede (connected component labeling) bir ikili görüntü verilir ve birbirine bağlı pikseller bulunur. Hoca slayttaki 8×8 ikili görüntü üzerinden anlattı (ekrandan, 01:40:00). Bu örnekte 0'lar siyah arka plan, 1'ler beyaz ön plandır.

> **Hocanın vurgusu:** Arka plan ve ön planın hangi değer olduğu resme ve uygulamaya göre değişir. Örneğin parmak izi, parmak boyaya basılıp beyaz kağıda vurularak alınır; o zaman arka plan beyaz, ön plan siyahtır. Ezbere gidilmemelidir.

Birbirine bağlı her bileşen aynı etiketle işaretlenir; etiketler 1, 2, 3, 4, ... diye numaralandırılır. Slayttaki etiketlenmiş görüntü şudur (ekrandan, 01:40:00):

```text
1 1 0 1 1 1 0 2
1 1 0 1 0 1 0 2
1 1 1 1 0 0 0 2
0 0 0 0 0 0 0 2
3 3 3 3 0 4 0 2
0 0 0 3 0 4 0 2
5 5 0 3 0 0 0 2
5 5 0 3 0 2 2 2
```

Sol üstteki bölgeye 1, sağdaki uzun bölgeye 2, ortadaki bölgeye 3, iki piksellik bölgeye 4, sol alttaki dört piksellik bölgeye 5 etiketi verilmiştir. Bu etiketleme ders sonrasında 4 komşulukla yazılan özyinelemeli bir python koduyla yeniden üretildi ve aynı sonuç çıktı.

Bu işlem çok işe yarar: bir nesnenin birbirine bağlı bütün pikselleri işaretlenerek kapalı bir alan elde edilir ve o nesne üzerinde işlem yapılabilir. Slaytta etiketlenmiş alanlar farklı gri tonlarla boyanarak gösterilmiştir; RGB renklerle gösterilirse sonuç çok daha etkili olur.

### 12.2 4 komşuluk ve 8 komşuluk

Neyin bağlantılı sayılacağı önemlidir. Yalnız ana yönlere (kuzey, güney, doğu, batı) bakılırsa 4 komşuluk, çapraz yönlere de bakılırsa 8 komşuluk kullanılır. Hoca iki taralı bölgenin yalnız köşeden (kuzeydoğu çaprazından) değdiği bir örnek çizdi: 8 komşulukta bu iki bölge bağlantılıdır, 4 komşulukta pikselin kuzeydoğu komşusu kontrol edilmediği için bağlantılı çıkmayabilir.

Hoca bir de yedi bölümlü gösterge (seven segment display) örneğini hatırlattı: yalnız ana yönlere bakılınca bölümler bağlantılı çıkmazken sekiz yöne bakılınca bağlantılı çıkabilir. Komşuluk türü bu yüzden bir parametre olarak karşımıza çıkar.

> **Hocanın vurgusu:** 4 komşuluk ve 8 komşuluk farkı önemli bir örnektir; komşuluk türü etiketleme sonucunu değiştirir.

### 12.3 Özyinelemeli etiketleme algoritması

Özyinelemeli (recursive) etiketleme algoritmasında fonksiyon kendi içinden kendini çağırır. Böylece görüntü tek bir taramayla etiketlenebilir; özyinelemeli olmayan bir algoritmada görüntünün iki kez taranması gerekebilir. Slayttaki sözde kod şudur (ekrandan, 01:45:00):

```text
Compute the connected components of a binary image.
B is the original image.
LB will be the labeled connected component image.

procedure recursive_connected_components(B, LB);
{
  LB := negate(B);
  label := 0;
  find_components(LB, label);
  print(LB);
}

procedure find_components(LB, label);
{
  for L := 0 to MaxRow
    for P := 0 to MaxCol
      if LB[L,P] == -1 then
      {
        label := label + 1;
        search(LB, label, L, P);
      }
}

procedure search(LB, label, L, P);
{
  LB[L,P] := label;
  Nset := neighbors(L, P);
  for each [L',P'] in Nset
  {
    if LB[L',P'] == -1
    then search(LB, label, L', P');
  }
}
```

Algoritmanın işleyişi şöyledir:

- `negate(B)` ile ikili görüntünün negatifi alınıp `LB`'ye yazılır. Görüntü 0 ve 1'lerden oluştuğu için bu işlemin sonunda ön plan pikselleri `LB` içinde $-1$ olur; $-1$ "henüz etiketlenmemiş ön plan" anlamına gelir.
- Etiket 0'dan başlar ve `find_components` çağrılır. Bu prosedür satır $L$ ve sütun $P$ üzerinden bütün görüntüyü tarar; $-1$ olan bir piksel bulunca etiketi bir artırır ve `search` prosedürünü `LB`, etiket ve mevcut koordinatlarla çağırır.
- `search`, `LB[L,P]`'ye etiketi yazar ve bu merkez noktasının komşularını `Nset` dizisine alır. `Nset`'e 4 komşu ya da 8 komşu konabilir; bu yazılan koda bağlıdır.
- Komşular tek tek kontrol edilir; $-1$ olan varsa `search` o komşu için yeniden çağrılır. Özyinelemeli yapı buradan doğar.

Bu özyinelemeli yapı yığını (stack) çok kullanır. Görüntü çok büyükse bazı platformlarda yığın taşması (stack overflow) sorunu çıkabilir. Hoca bunun MATLAB'da çokça karşılaşılan bir sorun olduğunu, Python'da sorun olmayacağını sandığını söyledi.

> **Ders sonrası not:** Python'da varsayılan özyineleme sınırı büyük olasılıkla 1000 çağrıdır; büyük bir bileşende `RecursionError` alınabilir. Bu durumda `sys.setrecursionlimit` ile sınır artırılabilir ya da özyineleme yerine açık bir yığın veya kuyruk kullanılabilir.

Hoca bir sonraki konunun ikili görüntü morfolojisi olduğunu, ama bu hafta girmeyeceğini söyledi. Ardından hazır kütüphane fonksiyonlarını kendi kodlamanın amacını açıkladı: Jupyter Notebook ve Python platformuna ısınmak ve görüntü işlemenin temel fonksiyonlarını kodlayarak daha iyi öğrenmek. Örneğin LoG filtresinde $\sigma$ büyüyünce kaba çizgilerin, küçülünce ince çizgi ve ayrıntıların bulunduğu ancak işlemin arka planda nasıl yapıldığı bilinirse bilinçli yorumlanabilir.

## Örnek Sorular

### Soru 1: Tarama satırının birinci ve ikinci türevi

(ekrandan, 00:15:00) Bir görüntü satırının parlaklık değerleri `6 6 6 6 5 4 3 2 1 1 1 1 1 1 6 6 6 6 6` olsun. Birinci türevi $f(x+1)-f(x)$, ikinci türevi $f(x+1)+f(x-1)-2f(x)$ ile hesaplayın ve sabit, rampa ve basamak bölgelerindeki davranışı yorumlayın.

> **Çözüm (derste slaytta verildi):** Birinci türev `0 0 0 -1 -1 -1 -1 -1 0 0 0 0 0 5 0 0 0 0`, ikinci türev (ikinci pikselden başlayarak) `0 0 -1 0 0 0 0 1 0 0 0 0 5 -5 0 0 0` olur. Sabit bölgede ikisi de sıfırdır. Rampa boyunca birinci türev $-1$, ikinci türev $0$'dır; ikinci türev yalnız rampanın başında ($-1$) ve sonunda ($+1$) sıfırdan farklıdır. Basamakta birinci türev $5$, ikinci türev $+5, -5$ çiftidir ve aralarında sıfır geçişi vardır. Değerler ders sonrasında python ile doğrulandı.

### Soru 2: Ay görüntüsünde $-4$ ve $-8$ maskeleri

(derste sözlü, 00:33:59) Bulanık ay görüntüsü ile Laplasyen kullanılarak keskinleştirilmiş görüntüler karşılaştırıldığında nasıl bir fark görülüyor?

> **Cevap (derste verildi):** Merkezi $-4$ olan maskeyle fark çok belirgin değildir; merkezi $-8$ olan maske ara yönleri de kullandığı için görüntü daha net ve keskindir. Kraterlerin kenarları belirgin biçimde keskinleşir.

### Soru 3: Bağlantılı bileşenleri etiketleme

(ekrandan, 01:40:00) Aşağıdaki 8×8 ikili görüntünün bağlantılı bileşenlerini 4 komşulukla etiketleyin (1: ön plan, 0: arka plan).

```text
1 1 0 1 1 1 0 1
1 1 0 1 0 1 0 1
1 1 1 1 0 0 0 1
0 0 0 0 0 0 0 1
1 1 1 1 0 1 0 1
0 0 0 1 0 1 0 1
1 1 0 1 0 0 0 1
1 1 0 1 0 1 1 1
```

> **Çözüm (derste slaytta verildi):** Beş bileşen vardır; etiketli görüntü 12.1'deki tablodur (sol üst 1, sağ kenar ve sağ alt 2, orta 3, iki piksellik dikey parça 4, sol alt 4 piksel 5). Ders sonrasında özyinelemeli algoritmayla hem 4 hem 8 komşulukla denendi; bu örnekte çapraz değen ayrı bölge olmadığı için iki durumda da 5 bileşen çıktı.

### Soru 4: LoG filtresini hazır fonksiyon kullanmadan yazma

(derste sözlü, 01:21:28) LoG filtresinin katsayılarını, Gauss fonksiyonunun ikinci türev formülünden $\sigma$'ya bağlı olarak kendiniz üretin (maskeyi en az $\pm 2.5$-$3\sigma$'ya kadar alın), görüntüye uygulayın ve $\sigma$ değiştikçe sonuçları yorumlayın.

> **Çözüm (derste verilmedi):** Aşağıdaki kod ders sonrasında yazıldı ve ortası beyaz kare olan 20×20 yapay bir görüntüde denendi; $\sigma = 1$ için 7×7 maske üretildi, maske toplamı 0'a çekildi ve 10. satırda sıfır geçişleri karenin kenarlarında (5. ve 13. sütun sınırlarında) bulundu.
>
> ```python
> import numpy as np
>
> def log_kernel(sigma):
>     r = int(np.ceil(3 * sigma))                 # +-3 sigma
>     x, y = np.meshgrid(np.arange(-r, r + 1), np.arange(-r, r + 1))
>     q = x**2 + y**2
>     k = (q - 2 * sigma**2) / sigma**4 * np.exp(-q / (2 * sigma**2))
>     return k - k.mean()                         # katsayı toplamı 0
>
> def conv2(img, k):
>     r = k.shape[0] // 2
>     p = np.pad(img, r, mode='edge')
>     kf = k[::-1, ::-1]
>     out = np.zeros(img.shape)
>     for i in range(img.shape[0]):
>         for j in range(img.shape[1]):
>             out[i, j] = (p[i:i + k.shape[0], j:j + k.shape[1]] * kf).sum()
>     return out
> ```
>
> Kenarlar, çıkışın işaret değiştirdiği pikseller (sıfır geçişleri) olarak alınır. $\sigma$ büyüdükçe maske büyür, gürültü bastırılır ve yalnız kaba kenarlar kalır; $\sigma$ küçükken ince ayrıntılar ve gürültü de kenar olarak görünür.

## Dersin Toparlaması

Bu derste keskinleştirmenin türevle yapıldığı ve türevin sayısal görüntüde komşu piksel farkı olduğu bir boyutlu bir tarama satırı üzerinden gösterildi. Birinci türev rampa boyunca sıfırdan farklıdır; ikinci türev ise yalnız kenarın başında ve sonunda işaret üretir ve basamakta sıfır geçişi verir. Bu özellikten yola çıkılarak Laplasyen maskeleri ($-4$ ve $-8$ merkezli ve işaret tersleri) türetildi ve $g = f + c\nabla^2 f$ ile keskinleştirme yapıldı. Laplasyene alternatif olarak bulanık görüntünün orijinalden çıkarılmasıyla elde edilen keskin olmayan maskeleme anlatıldı. Birinci türev tarafında gradyan vektörü, büyüklüğü ve yönü ile Roberts, Prewitt ve Sobel maskeleri incelendi ve Sobel'in Python'da bir bina görüntüsüne uygulanışı gösterildi.

Aradan sonra gürültüye duyarlı Laplasyenin önce Gauss ile yumuşatmayla birleştirilmesi fikrinden Marr-Hildreth (LoG) filtresi türetildi; $\sigma$'nın kaba ve ince kenarlar arasındaki dengeyi nasıl kurduğu Canny örneğiyle gösterildi. Son bölümde ikili görüntü işlemeye geçildi: iteratif global eşikleme algoritması, Otsu ile ilişkisi, 4 ve 8 komşulukla bağlantılı bileşen etiketleme ve özyinelemeli etiketleme algoritması anlatıldı. Bir sonraki konunun ikili görüntü morfolojisi olacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
