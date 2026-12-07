# Ders 4 Genişletilmiş Notu: Hough Dönüşümü, Daugman'ın İntegro-Diferansiyel Operatörü ve HOG Öznitelikleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Hough Dönüşümü ve Avantajları
- 3. Hough Dönüşümü ile Doğru Bulma
- 4. Hough Dönüşümü ile Çember Bulma
- 5. Daugman'ın İntegro-Diferansiyel Operatörü
- 6. Yönlendirilmiş Gradyan Histogramı (HOG)
- 7. Geleneksel Bilgisayarla Görmeden Derin Öğrenmeye
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Planı

Ders iki bölümden oluşur. Birinci bölümde Hough dönüşümü (Hough Transform) anlatılır: önce avantajları, sonra Hough ile doğru bulma (straight line detection) ve çember bulma (circle detection), en sonda da çember bulmaya çok benzeyen Daugman'ın integro-diferansiyel operatörü. İkinci bölümde bir öznitelik çıkarma (feature extraction) yöntemi olan yönlendirilmiş gradyan histogramı (Histogram of Oriented Gradients, HOG) işlenir. Slayttaki konu listesi şöyledir (ekrandan, 00:20:00):

- Advantages of Hough Transform
- Hough Transform for Straight Line Detection
- Hough Transform for Circle Detection
- Integro Differential Operation

Ders büyük ölçüde İngilizce anlatıldı; bazı toparlamalar Türkçe yapıldı.

## 2. Hough Dönüşümü ve Avantajları

Hough dönüşümü doğrudan ham görüntü üzerinde değil, kenar bulma ile elde edilen ikili (binary) görüntü üzerinde çalışır. Bu ikili kenar görüntüsü kullanılarak doğru, çember, parabol ya da elips gibi düzenli eğrilerin yeri bulunur.

Hocanın saydığı avantajlar şunlardır:

- Kenardaki boşluklara (gaps in the edge) toleranslıdır. Kenar bulucu bir doğruyu kesik kesik bulmuş olsa da parçalar aynı parametrelere oy verdiği için doğru yine bulunur.
- Gürültüden görece az etkilenir (relatively unaffected by noise).
- Görüntüdeki örtülmeden (occlusion) etkilenmez; nesnenin bir kısmı başka bir şeyin arkasında kalsa da görünen kısımlar yeterli oy üretir.

## 3. Hough Dönüşümü ile Doğru Bulma

### 3.1 Doğrunun gösterimi

Bir doğru genel olarak $y = mx + c$ biçiminde yazılabilir. Ancak bu gösterim dikey doğrularda başarısız olur, çünkü dikey bir doğrunun eğimi tanımsızdır (sonsuzdur). Bu yüzden daha kullanışlı bir gösterim olan Hesse normal formu kullanılır (ekrandan, 00:25:00):

$$x\cos\theta + y\sin\theta = r$$

Burada $r$ (slaytta ve anlatımda $\rho$ olarak da geçer) orijinden doğruya inen dikmenin uzunluğu, $\theta$ ise bu dikmenin yatay eksenle yaptığı açıdır. Doğru üzerindeki her nokta bu denklemi sağlamalıdır. Böylece bir doğru iki parametreyle, $(r, \theta)$ çiftiyle tanımlanır; bu iki parametre bulunduğunda görüntüdeki doğru da bulunmuş olur.

Slayttaki şekilde solda özgün koordinat düzleminde aynı doğru üzerinde 1, 2, 3 numaralı üç nokta, sağda ise Hough düzleminde bu üç noktaya karşılık gelen üç eğri vardır. Üç eğri tek bir noktada kesişir (ekrandan, 00:25:00).

### 3.2 Oylama fikri ve sayısal örnek

Bir noktadan sonsuz sayıda doğru geçirilebilir. Hoca bunu sınırlı sayıda açıyla gösterdi: her noktadan $\theta$ = 0, 30, 60, 90, 120 ve 150 derecelik doğrular çizilir ve her doğru için orijine dik uzaklık hesaplanır. Bu işlem üç noktanın her biri için tekrarlanır. Slayttaki tablolar şöyledir (ekrandan, 00:30:00):

| Açı (derece) | 1. nokta uzaklık | 2. nokta uzaklık | 3. nokta uzaklık |
|---|---|---|---|
| 0 | 40 | 57,1 | 74,6 |
| 30 | 69,6 | 79,5 | 89,6 |
| 60 | 81,2 | 80,5 | 80,6 |
| 90 | 70 | 60 | 50 |
| 120 | 40,6 | 23,4 | 6,0 |
| 150 | 0,4 | -19,5 | -39,6 |

Tabloya bakıldığında yalnız 60 derecelik doğrular için üç noktanın uzaklıkları aynı ya da çok yakındır (yaklaşık 80-81). Fikir şudur: bir doğru üzerinde üç nokta var ve her nokta için birçok doğru çizildi; bunlardan yalnız biri üç nokta için aynı uzaklığı verir. Bu doğru, üç noktadan geçen doğrudur ve parametreleri $\theta \approx 60^\circ$, $r \approx 80$'dir.

> **Ders sonrası not:** Tablonun 0 ve 90 derece satırlarından noktalar büyük olasılıkla (40, 70), (57,1, 60) ve (74,6, 50) koordinatlarındadır. Bu koordinatlarla python ile hesaplanan uzaklıklar tablodakilerle uyuşur; yalnız 1. noktanın 60 derecedeki değeri 81,2 değil yaklaşık 80,6 çıkar. Fark büyük olasılıkla slayttaki koordinatların yuvarlanmasından kaynaklanır ve sonucu değiştirmez.

### 3.3 Hough düzlemi ve biriktirici matris

Aynı örneğin grafiğinde yatay eksende açı, dikey eksende uzaklık vardır. Her nokta bu düzlemde bir eğri çizer; 60 derecede üç eğri kesişir (ekrandan, 00:35:00). Slayttaki açıklamaya göre eğrilerin kesiştiği nokta bir uzaklık ve bir açı verir; bu uzaklık ve açı, test edilen noktaların hepsinden geçen doğruyu gösterir. Grafikteki kesişim noktası, üstteki diyagramlarda üç noktadan da geçen doğruya karşılık gelir.

Bu grafiksel gösterim pratikte bir biriktirici matrise (accumulator matrix) taşınır. Matrisin bir ekseni $\theta$, öbür ekseni $r$'dir:

- $\theta$ değerleri ayrık aralıklara bölünür, örneğin 0-10, 10-20 derece gibi.
- $r$ de ayrıklaştırılır. Görüntünün boyutu bilindiği için $r$'nin alabileceği değerlerin sınırları da bilinir.
- Her kenar noktası için uygun $(\theta, r)$ hücresine bir oy verilir.

Örnekte $\theta$ 50-70 aralığında (merkezi 60) ve $r$ 80-85 aralığında olan hücre en çok oyu alır. Sonuçta matriste tek bir $(r, \theta)$ çifti için bir tepe (peak) oluşur ve bu tepe doğruyu tanımlar. Hangi uzaklık değeri daha çok oy alıyorsa doğrunun parametresi odur.

### 3.4 Doğru bulma algoritması

Hocanın slayttan okuduğu algoritma adımları şunlardır (altyazıdan):

1. Hough uzayını nicemle (quantize): $\rho$ ve $\theta$'nın en küçük ve en büyük değerlerini belirle.
2. Bir biriktirici dizi (accumulator array) oluştur; bu, $\rho$ ve $\theta$ değerlerinden oluşan bir matristir. Başlangıçta bütün değerleri sıfırla.
3. Bütün kenar noktaları için $\theta$'yı gradyan yönünden al, denklemden $\rho$'yu hesapla ve biriktiricide o $(\rho, \theta)$ hücresini bir artır.
4. Bütün pikseller bitince biriktiricideki en büyük değeri bul. O hücrenin $(\rho, \theta)$ çifti, görüntüdeki doğrunun denklemini verir.

<!-- BELİRSİZ: Algoritma slaytı karelerde görünmüyor; adımlar altyazıdan kurulmuştur. -->

## 4. Hough Dönüşümü ile Çember Bulma

### 4.1 Çember denklemi ve parametreler

Hough dönüşümü benzer biçimde çemberleri bulmak için de kullanılır. Çemberin parametrik denklemi şöyledir (ekrandan, 00:40:00):

$$(x-a)^2 + (y-b)^2 = r^2$$

Burada $(a, b)$ çemberin merkezi, $r$ yarıçapıdır; $x$ ve $y$ çember üzerindeki piksellerin koordinatlarıdır. Çember üzerindeki bütün pikseller bu denklemi sağlamalıdır.

Doğru denkleminde yalnız iki parametre ($\theta$ ve $r$) vardı; burada üç parametre ($a$, $b$, $r$) vardır. Bu yüzden biriktirici matris bu uygulamada üç boyutludur. Slayta göre her kenar noktasının Hough uzayında oluşturduğu eğri bir dik dairesel konidir (right circular cone); konilerin kesişim noktası $a, b, r$ parametrelerini verir. Hoca, yöntemin iyi çalıştığını, ancak doğru bulmaya göre daha karmaşık olduğunu ve çok daha fazla zaman aldığını belirtti.

### 4.2 Madeni para örneği ve Python

Slayttaki örnekte özgün görüntüde birkaç madeni para vardır ve hepsinin çemberi bulunmuştur. İşlem sırası şöyledir:

- Önce Canny kenar bulma uygulanır; beyaz pikseller kenarları gösterir.
- Sonra Hough dönüşümü uygulanır ve dört paranın merkez noktası ile yarıçapı bulunur.

Python'da scikit-image kütüphanesinin `transform` modülünde hem doğru hem çember için Hough dönüşümü fonksiyonları vardır. Slayttaki kod örneğinde yapay (sentetik) olarak üretilmiş bir görüntüde çemberin merkezi ve yarıçapı bulunur.

<!-- BELİRSİZ: Madeni para örneği ve Python kodu slaytları karelerde görünmüyor; fonksiyon adları ve kodun ayrıntısı doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** scikit-image'de bu fonksiyonlar büyük olasılıkla `skimage.transform.hough_line` ve `skimage.transform.hough_circle` adlarıyla bulunur; tepe değerleri `hough_line_peaks` ve `hough_circle_peaks` ile seçilir. `hough_circle` her aday yarıçap için ayrı bir biriktirici katmanı üretir; bu, üç boyutlu biriktiricinin pratikteki karşılığıdır.

## 5. Daugman'ın İntegro-Diferansiyel Operatörü

### 5.1 Amaç ve denklem

Hoca, Daugman'ın iris tespiti üzerine makalesinde kullandığı integro-diferansiyel operatörü (Integro-differential Operator, DIO) bu bölüme ekledi, çünkü bu operatör kendi görüşüne göre Hough dönüşümüyle çember bulmaya çok benzer bir mantıkla çalışır. Slayta göre Daugman bu operatörü dairesel iris ve göz bebeği (pupil) bölgelerinin, ayrıca üst ve alt göz kapaklarının yaylarının yerini bulmak için kullanır. Amaç, iris çemberini ve göz bebeği bölgesini bulmaktır. Operatör şöyledir (ekrandan, 00:45:00):

$$\max_{(r, x_0, y_0)} \left| G_\sigma(r) * \frac{\partial}{\partial r} \oint_{r, x_0, y_0} \frac{I(x,y)}{2\pi r}\, ds \right|$$

Burada $I(x, y)$ göz görüntüsü, $r$ yarıçap, $G_\sigma(r)$ Gauss yumuşatma fonksiyonu ve $s$ çemberin konturudur.

> **Hocanın vurgusu:** Denklem çok karmaşık görünür ama aslında çok kolaydır. Bu dersin sonunda bu tür karmaşık denklemleri okuyup anlamayı öğrenmiş olmalısınız.

### 5.2 Denklemin adım adım okunuşu

Hoca denklemi içten dışa doğru tahtada açıkladı (ekrandan, 00:50:00 ve 00:55:00):

1. **Aday merkezler:** İrisin bulunduğu bölgede pek çok nokta aday merkez $(x_0, y_0)$ olarak düşünülür. Her aday merkezin çevresinde yarıçapı 1, 2, 3, ... olan çemberler olabileceği varsayılır. Bütün aday merkezler ve farklı yarıçaplar denenir.
2. **Çember integrali:** Belirli bir merkez ve yarıçap için çember üzerindeki her noktanın yoğunluk değeri toplanır ($\oint I(x,y)\, ds$). $2\pi r$ ile bölmek, toplamı çember çevresine göre normalize eder; yani çember üzerindeki ortalama yoğunluk elde edilir. Bu ifade, $(x_0, y_0)$ merkezli ve $r$ yarıçaplı çember üzerindeki yoğunluk görüntüsünü temsil eder.
3. **Yarıçapı büyütme:** Gerçek merkez seçildiğinde, iris ve göz bebeği karanlık bölgeler olduğu için çember üzerindeki yoğunluklar siyaha, yani sıfıra yakındır. Yarıçap büyütülüp tekrar kontrol edilir; hâlâ iris içindeysek sonuç yine sıfıra yakındır. Tahtadaki örnekte $r = 1$, $r = 2$ ve $r = 3$ için sonuç sıfıra yakın kalır, $r = 4$'te ise çember irisin dışına taşar ve sonuç birden 100 civarına çıkar.
4. **Türev:** $\partial / \partial r$ türev operatörü, farklı $r$ değerleri için integral sonuçlarını karşılaştırır. Ardışık yarıçaplar arasında böyle büyük bir fark elde edildiğinde, o $r$ doğru merkez $(x_0, y_0)$ için doğru yarıçaptır.
5. **Maksimum:** Farkın en büyük olduğu $(r, x_0, y_0)$ üçlüsü, çemberin doğru merkezini ve yarıçapını verir.
6. **Gauss yumuşatması:** $G_\sigma(r)$ ile konvolüsyon, benzer sonuç üreten gürültülü pikselleri eler; böylece iris doğru biçimde konumlandırılır.

Sonuçta aynı yöntemle hem göz bebeğinin yeri bulunur hem de iris bir çemberle işaretlenir. Hocanın Türkçe toparlamasına göre denklemde bir integral, bir türev ve bir Gauss fonksiyonuyla konvolüsyon vardır; bunlar bir arada kullanılarak hem göz bebeğinin yerini bulma hem de irisin bir çemberle işaretlenmesi için güzel bir çözüm sunulmuştur.

> **Ek bilgi (derste anlatılmadı):** Hough dönüşümü kenar piksellerinin oylarını sayarken, Daugman operatörü kenar görüntüsü çıkarmadan doğrudan gri seviye görüntü üzerinde çalışır; çember boyunca ortalama parlaklığın yarıçapa göre en hızlı değiştiği yeri arar. İki yöntem de üç parametreli $(x_0, y_0, r)$ uzayında arama yaptığı için benzerdir.

## 6. Yönlendirilmiş Gradyan Histogramı (HOG)

### 6.1 Neden HOG?

Dersin ikinci bölümünde yalnız bir konu işlendi: HOG. Slaytlardaki ilgi noktası tespiti (interest point detection) ve köşe tespiti (corner detection) konuları atlandı. Hocaya göre bu tür öznitelik mühendisliğini (feature engineering) elle yapmaya, yani hangi özniteliği çıkaracağımızı tek tek düşünmeye artık eskisi kadar ihtiyaç yoktur. Ancak HOG çok güzel fikirler içeren ve çok kullanılmış bir öznitelik çıkarıcıdır; nasıl çalıştığının görülmesi istenmiştir. HOG ilk olarak insan tespiti (human detection) için geliştirilmiştir ve 2005 tarihli bir CVPR makalesinde önerilmiştir.

### 6.2 HOG adımlarının özeti

Slayttaki adımlar şöyledir (ekrandan, 01:15:00):

1. Yumuşatma yapmadan merkezi (centered) yatay ve dikey gradyanları hesapla.
2. Gradyan yönünü ve büyüklüğünü hesapla. Renkli görüntüde her piksel için gradyan büyüklüğü en yüksek olan renk kanalını seç.
3. Örnek olarak 64×128 boyutlu bir görüntü al.
4. Görüntüyü %50 örtüşmeli 16×16 bloklara böl: toplam 7×15 = 105 blok.
5. Her blok 8×8 boyutlu 2×2 hücreden oluşsun.
6. Gradyan yönünü 9 bölmeye (bin) nicemle:
   - Oy, gradyan büyüklüğüdür.
   - Oylar komşu bölme merkezleri arasında çift doğrusal (bi-linearly) olarak paylaştırılır.
   - Oy ayrıca bir Gauss ile ağırlıklandırılarak blok kenarlarına yakın piksellerin etkisi azaltılabilir.
7. Histogramları birleştir (öznitelik boyutu: 105×4×9 = 3780).

Yatay ve dikey gradyan, yatay ve dikey kenarlar demektir. "Yumuşatma yapmadan" ifadesi, gradyan hesaplanmadan önce görüntüye Gauss gibi bir yumuşatma filtresi uygulanmadığını belirtir.

### 6.3 Gradyan, büyüklük ve yön

Merkezi fark türevi ve filtreler slayttan şöyledir (ekrandan, 01:20:00):

$$\hat{f}'(x) = \lim_{h \to 0} \frac{f(x+h) - f(x-h)}{2h}$$

> **Ders sonrası not:** Slaytta limit $\lim_{k \to \infty}$ olarak yazılmıştır; merkezi fark türevinin doğru yazımı $\lim_{h \to 0}$ biçimindedir.

- x yönü için merkezi filtre maskesi: $[-1, 0, 1]$
- y yönü için aynı maskenin dikey hali: $[-1, 0, 1]^T$
- Gradyan büyüklüğü: $M = \sqrt{s_x^2 + s_y^2}$
- Gradyan yönü: $\theta = \arctan\left(\frac{s_y}{s_x}\right)$

Hoca bu tek boyutlu filtreler yerine Prewitt ya da Sobel filtrelerinin de kullanılabileceğini söyledi. x ve y yönündeki gradyanlar bilindiğinde görüntüdeki her piksel için büyüklük ve yön hesaplanabilir. Slayttaki kedi görüntüsü örneğinde büyüklüğün yüksek olduğu pikseller büyüklük görüntüsünde beyaz görünür; yanında yön görüntüsü de verilmiştir.

### 6.4 Bloklar ve hücreler

Görüntü 16×16 bloklara bölünür ve her blok 8×8 boyutlu hücrelere ayrılır. Slayttaki şekilde kırmızı kare blokları, yeşil kareler hücreleri gösterir; her blokta dört hücre vardır. 64×128 görüntüde %50 örtüşmeli 16×16 bloklar tanımlanınca 105 blok elde edilir. Hesap şöyledir (ara adım eklendi):

- Blok 16 piksel, kaydırma adımı %50 örtüşme nedeniyle 8 pikseldir.
- Yatayda blok sayısı: $(64 - 16)/8 + 1 = 7$.
- Dikeyde blok sayısı: $(128 - 16)/8 + 1 = 15$.
- Toplam: $7 \times 15 = 105$ blok.

Her 8×8 hücre için bir yönlendirilmiş gradyan histogramı hesaplanır.

### 6.5 Yönün 9 bölmeye nicemlenmesi

Gradyan yönü 0-180 derece aralığındadır ve bu aralık 9 bölmeye ayrılır; yani her 20 derece için bir bölme tanımlanır (ekrandan, 01:25:00). Bölme merkezleri histogramın alt kısmında 10, 30, 50, 70, 90, 110, 130, 150, 170 olarak yazılıdır. Oy, gradyan büyüklüğüdür ve komşu bölme merkezleri arasında doğrusal olarak paylaştırılır.

Slayttaki örnek: $\theta = 85^\circ$ olan bir piksel.

- Verilen: $\theta = 85^\circ$, komşu bölme merkezleri 70 ve 90.
- 70 bölmesine uzaklık: $85 - 70 = 15$ derece; 90 bölmesine uzaklık: $90 - 85 = 5$ derece.
- Oranlar: $5/20 = 1/4$ ve $15/20 = 3/4$.
- Ağırlık, bölme merkezine uzaklıkla ters orantılıdır: yakın olan 90 bölmesi büyüklüğün $3/4$'ünü (%75), 70 bölmesi $1/4$'ünü (%25) alır.

Yani piksel oyunu yalnız 90 bölmesine vermez; gradyan büyüklüğünü iki bölmeye, merkezlere uzaklıklarına göre ağırlıklandırarak böler. Slayttaki histogramda 85 değerinden 70 sütununa $1/4$, 90 sütununa $3/4$ ok gösterilmiştir. Oy ayrıca bir Gauss ile ağırlıklandırılarak blok kenarına yakın piksellerin katkısı azaltılabilir.

### 6.6 Normalizasyon ve birleştirme

Histogramlar hesaplandıktan sonra normalize edilmeleri gerekir. Slayttaki normalizasyon şöyledir (ekrandan, 01:30:00):

$$v(n) = \frac{v(n)}{\sqrt{\left(\sum_{k=1}^{2 \times 2 \times 9} v(k)^2\right) + 1}}$$

Burada $v$ her yönün büyüklüğüdür; blok (2×2 hücre) %50 örtüşmeyle kaydırılır. Paydaki toplam bir bloğun $2 \times 2 \times 9 = 36$ değerinin tamamı üzerindedir; yani her değer, bulunduğu bloğun toplam büyüklüğüne göre normalize edilir.

Normalizasyondan sonra bütün histogramlar uç uca eklenerek (concatenate) bir öznitelik vektörü oluşturulur. 64×128 görüntü için boyut $105 \times 4 \times 9 = 3780$'dir.

> **Ek bilgi (derste anlatılmadı):** Paydaki $+1$ terimi büyük olasılıkla sıfıra bölmeyi önlemek için konmuş küçük bir sabittir (literatürde genelde $\epsilon^2$ olarak yazılır). Bu normalizasyon, aydınlatma ve kontrast değişimlerinin etkisini azaltır; örtüşen bloklar sayesinde aynı hücre farklı bloklarda farklı biçimde normalize edilerek vektöre birden çok kez girer.

### 6.7 HOG'un kullanımı

Bu öznitelik vektörü bir görüntüde insan şekillerini tespit etmek için kullanılabilir. Slayttaki görselleştirmede HOG özniteliklerine bakıldığında insan silueti açıkça seçilir. HOG bir nesnenin kaba şeklini (rough shape) temsil edebilir. Yalnız insan tespiti için değil, başka nesne tespiti işlemleri ve farklı dokular için de kullanılabilir: önce HOG öznitelikleri çıkarılır, sonra bir sınıflandırıcı (classifier) uygulanır. Hoca, yöntemin yayımlandığı dönemde iyi bir çözüm olduğunu belirtti.

> **Ek bilgi (derste anlatılmadı):** Bu yöntem büyük olasılıkla Dalal ve Triggs'in 2005 CVPR makalesidir; orada HOG öznitelikleri doğrusal bir SVM sınıflandırıcıyla birlikte, kayan pencere (sliding window) yaklaşımıyla yaya tespiti için kullanılmıştır.

## 7. Geleneksel Bilgisayarla Görmeden Derin Öğrenmeye

HOG ile geleneksel bilgisayarla görme çözümlerinin anlatımı tamamlandı; dersin bundan sonraki kısmı derin öğrenme algoritmalarıyla devam edecek. Slaytta iki akış karşılaştırılır (ekrandan, 01:35:00):

```text
Geleneksel makine öğrenmesi akışı:
Input -> Feature Extractor -> Features -> Traditional ML Algorithm -> Output

Derin öğrenme akışı:
Input -> Deep Learning Algorithm -> Output
```

Geleneksel çözümlerde girdi görüntüsünden kenar bulucular ya da HOG öznitelikleri gibi öznitelik çıkarıcılarla öznitelikler elde edilir; buna öznitelik mühendisliği denir. Bu öznitelikler daha sonra sınıflandırma ya da bölütleme (segmentation) gibi işlemlerde kullanılır. Günümüzde ise öznitelik çıkarma işi için evrişimli sinir ağları (CNN) kullanılır. CNN'de çok sayıda katman vardır ve milyonlarca parametreyle art arda konvolüsyon işlemleri yapılır; bu da çok karmaşık öznitelikler üretir ve uygulamada daha iyi performans sağlar.

Hocanın Türkçe toparlamasında vurguladığı noktalar şunlardır:

- Derin öğrenme çatılarındaki CNN katmanı aslında bir konvolüsyon katmanıdır. Birden fazla konvolüsyon işlemi art arda, çok farklı boyutlarda ve farklı katsayılarla filtrelerle yapıldığı için çok daha karmaşık öznitelikler çıkarılabilir.
- İnsan düşüncesinin bir sınırı vardır: bir nesneyi algılamak için görüntüde gördüğümüz kenarı, köşeyi, parlaklık farkını kullanırız. CNN ise bizim göremediğimiz başka karmaşık özellikleri de bulabilir. Çok katmanlı yapılarda başarının bu kadar yüksek çıkmasının nedeni budur.
- Hocanın ifadesine göre derin öğrenmeyle geleneksel yöntemlerin performansının en az %10 fazlası elde edilebilmektedir. Bu yüzden artık nesne tespiti, hatta basit bir çember bulma işlemi için bile bir derin öğrenme ağı tasarlanıp kullanılabilmektedir.
- Bu sistemlerin çok sayıda görüntüyle beslenmesi gerekir. Herkesin sosyal medyada ürettiği verilerle, ihtiyaç duyulan işaretli (annotated) girdi görüntülerine daha kolay ulaşılabilmekte ve sisteme eğitim için daha çok görüntü verilebilmektedir. Bütün bunlar derin öğrenme algoritmalarını birdenbire öne çıkarmıştır.

> **Hocanın vurgusu:** "Geleneksel" denmesine bakmayın; kenar bulma, yatay ve dikey doğrultudaki kenarların bulunması, kenarların yönünün (orientation) bulunması gibi çözümler her zaman karşımıza çıkar. Bu temel konuları bilmeniz çok önemlidir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): Aynı doğru üzerinde olduğu bilinen üç kenar noktası için 0, 30, 60, 90, 120 ve 150 derecelik doğruların orijine dik uzaklıkları aşağıdaki gibi hesaplanmıştır. Üç noktadan geçen doğrunun Hough parametreleri nedir?

| Açı | 1. nokta | 2. nokta | 3. nokta |
|---|---|---|---|
| 0 | 40 | 57,1 | 74,6 |
| 30 | 69,6 | 79,5 | 89,6 |
| 60 | 81,2 | 80,5 | 80,6 |
| 90 | 70 | 60 | 50 |
| 120 | 40,6 | 23,4 | 6,0 |
| 150 | 0,4 | -19,5 | -39,6 |

> **Çözüm (derste verildi):** Üç noktanın uzaklığının (neredeyse) aynı olduğu tek açı 60 derecedir; uzaklıklar 80,5-81,2 arasındadır. Biriktirici matriste $\theta$ = 60 civarındaki ve $r$ = 80 civarındaki hücre 3 oy alarak tepe olur. Doğrunun parametreleri $\theta \approx 60^\circ$, $r \approx 80$'dir; denklemi $x\cos 60^\circ + y\sin 60^\circ \approx 80$.

**Soru 2** (ekrandan, 01:25:00): HOG'da gradyan yönü 0-180 derece aralığında 9 bölmeye nicemleniyor. Gradyan yönü $\theta = 85^\circ$ olan bir pikselin oyu (gradyan büyüklüğü) hangi bölmelere, hangi oranlarda dağıtılır?

> **Çözüm (derste verildi):** Bölme merkezleri 10, 30, ..., 170'tir; 85'in komşu merkezleri 70 ve 90'dır. Uzaklıklar 15 ve 5 derecedir. Oranlar $5/20 = 1/4$ ve $15/20 = 3/4$ olur. Yakın olan 90 bölmesi büyüklüğün %75'ini, 70 bölmesi %25'ini alır.

**Soru 3** (ekrandan, 01:15:00): 64×128 boyutlu bir görüntüde %50 örtüşmeli 16×16 bloklar, blok başına 2×2 adet 8×8 hücre ve 9 yön bölmesi kullanılırsa blok sayısı ve HOG öznitelik vektörünün boyutu ne olur?

> **Çözüm (derste verildi):** Kaydırma adımı 8 pikseldir. Yatayda $(64-16)/8 + 1 = 7$, dikeyde $(128-16)/8 + 1 = 15$ blok vardır; toplam $7 \times 15 = 105$ blok. Her blokta 4 hücre, her hücrede 9 bölme olduğundan boyut $105 \times 4 \times 9 = 3780$'dir (ara adımlar eklendi, sonuç slayttaki değerle aynı).

## Dersin Toparlaması

Bu derste önce Hough dönüşümü ele alındı. Hough dönüşümü, ikili kenar görüntüsündeki noktaların parametre uzayındaki bir biriktirici matrise oy vermesi fikrine dayanır. Doğru bulmada dikey doğruları da temsil edebilmek için Hesse normal formu $x\cos\theta + y\sin\theta = r$ kullanılır ve iki boyutlu bir biriktiricide en çok oy alan $(r, \theta)$ hücresi doğruyu verir. Çember bulmada parametre sayısı üçe ($a, b, r$) çıkar; biriktirici üç boyutlu olur ve işlem daha pahalıdır. Daugman'ın integro-diferansiyel operatörü de benzer biçimde aday merkez ve yarıçapları tarar; çember boyunca normalize yoğunluk integralinin yarıçapa göre türevini Gauss ile yumuşatarak, en büyük sıçramanın olduğu yerde iris ve göz bebeği sınırını bulur.

İkinci bölümde HOG öznitelik çıkarıcısı adım adım işlendi: merkezi farkla gradyan, büyüklük ve yön; 16×16 bloklar ve 8×8 hücreler; 9 bölmeli, doğrusal oy paylaştırmalı yön histogramları; blok normalizasyonu ve birleştirme. 64×128 görüntüde 3780 boyutlu bir vektör elde edilir. Ders, bu geleneksel öznitelik mühendisliği yaklaşımının yerini CNN tabanlı derin öğrenmeye bırakmasıyla kapandı; derin öğrenmede öznitelikleri ağ kendisi öğrenir. Bir sonraki aşamada CNN ve diğer derin öğrenme çözümlerine geçilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
