# Ders 4 Çalışma Özeti

## Genel Konular

- Hough dönüşümü (Hough Transform) ve avantajları
  - Hough dönüşümü, önce kenar bulma ile elde edilen ikili (binary) kenar görüntüsü üzerinde çalışır ve doğru, çember, parabol, elips gibi düzenli eğrilerin yerini bulmak için kullanılır.
  - Avantajları: kenardaki boşluklara (gap) toleranslıdır, gürültüden görece az etkilenir, görüntüdeki kısmi örtülmeden (occlusion) etkilenmez (ekrandan, 00:21:39 civarı anlatım).
- Hough dönüşümü ile doğru bulma (straight line detection)
  - Doğru denklemi $y = mx + c$ biçiminde yazılabilir, ama bu gösterim dikey doğrularda başarısız olur (eğim sonsuza gider).
  - Bu yüzden Hesse normal formu kullanılır: $x\cos\theta + y\sin\theta = r$ (ekrandan, 00:25:00). Burada $r$ (ya da $\rho$) orijinden doğruya inen dikmenin uzunluğu, $\theta$ bu dikmenin açısıdır.
  - Bir doğru iki parametreyle, $(r, \theta)$ çiftiyle tanımlanır. Doğru üzerindeki her nokta bu denklemi sağlar.
  - Her kenar noktasından farklı açılarla sonsuz sayıda doğru geçirilebilir. Her nokta, Hough düzleminde $(\theta, r)$ için bir eğri çizer. Aynı doğru üzerindeki noktaların eğrileri tek bir $(\theta, r)$ noktasında kesişir.
  - Oylama (voting) mekanizması: $\theta$ ve $r$ ayrıklaştırılarak bir biriktirici matris (accumulator array) kurulur; her kenar noktası uygun hücrelere oy verir; en çok oy alan hücre doğrunun parametrelerini verir.
- Hough dönüşümü ile çember bulma (circle detection)
  - Çember denklemi $(x-a)^2 + (y-b)^2 = r^2$; $(a, b)$ merkez, $r$ yarıçap (ekrandan, 00:40:00).
  - Üç parametre olduğu için biriktirici matris üç boyutludur; doğru bulmaya göre daha karmaşık ve daha çok zaman alan bir işlemdir.
  - Her kenar noktası Hough uzayında bir dik dairesel koni oluşturur; konilerin kesişim noktası $a, b, r$ parametrelerini verir.
  - Örnek: madeni para görüntüsünde önce Canny kenar bulma, sonra Hough dönüşümü ile dört paranın merkezi ve yarıçapı bulunur. Python'da scikit-image kütüphanesinin transform modülünde doğru ve çember için Hough fonksiyonları vardır.
- Daugman'ın integro-diferansiyel operatörü (DIO)
  - Göz görüntüsünde iris ve göz bebeği (pupil) çemberlerini, ayrıca üst ve alt göz kapağı yaylarını bulmak için kullanılır. Hoca, yöntemi Hough'un çember bulma mantığına çok benzediği için bu konunun içinde anlattı.
  - Operatör (ekrandan, 00:45:00): $\max_{(r, x_0, y_0)} \left| G_\sigma(r) * \frac{\partial}{\partial r} \oint_{r, x_0, y_0} \frac{I(x,y)}{2\pi r}\, ds \right|$
  - $I(x,y)$ göz görüntüsü, $r$ yarıçap, $G_\sigma(r)$ Gauss yumuşatma fonksiyonu, $s$ çemberin konturudur.
  - Mantık: aday merkezler ve artan yarıçaplar ($r = 1, 2, 3, \dots$) denenir; çember üzerindeki yoğunluklar toplanıp çevreye bölünür. Karanlık iris/pupil içinde bu ortalama sıfıra yakın kalır; sınır geçildiğinde aniden büyür. Yarıçapa göre türevin en büyük olduğu yer doğru merkez ve yarıçaptır.
- Yönlendirilmiş gradyan histogramı (Histogram of Oriented Gradients, HOG)
  - İlk olarak insan tespiti (human detection) için geliştirilmiş, uzun yıllar çok kullanılmış bir öznitelik çıkarma (feature extraction) yöntemidir; 2005 tarihli bir CVPR makalesinde önerilmiştir.
  - Adımlar (ekrandan, 01:15:00): yumuşatma yapmadan merkezi yatay ve dikey gradyanları hesapla; gradyan yönü ve büyüklüğünü hesapla; görüntüyü %50 örtüşen 16×16 bloklara, her bloğu 2×2 adet 8×8 hücreye böl; gradyan yönünü 9 bölmeye (bin) nicemle; histogramları normalize edip birleştir.
  - 64×128 görüntü için 7×15 = 105 blok ve $105 \times 4 \times 9 = 3780$ boyutlu öznitelik vektörü elde edilir.
- Geleneksel yöntemlerden derin öğrenmeye geçiş
  - Geleneksel akış: girdi → öznitelik çıkarıcı (kenar bulucu, HOG gibi; öznitelik mühendisliği) → öznitelikler → geleneksel makine öğrenmesi algoritması → çıktı.
  - Derin öğrenme akışı: girdi → derin öğrenme algoritması → çıktı. Öznitelik çıkarma işini çok katmanlı evrişimli sinir ağları (CNN) üstlenir (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- $y = mx + c$ dikey doğrularda çalışmaz; doğru bulmada Hesse normal formu ve $(r, \theta)$ parametreleri kullanılır.
  - Dikey doğruda eğim tanımsız olduğu için bütün doğruları tek biçimde temsil etmek ancak $(r, \theta)$ ile mümkündür.
- Çember bulmada parametre sayısı üçe çıkar, biriktirici üç boyutlu olur.
  - Bu, hesaplama maliyetini ve süreyi belirgin biçimde artırır.
- Daugman operatörü karmaşık görünse de mantığı basittir.
  - Hoca, ders sonunda bu tür karmaşık denklemleri parçalarına ayırıp okuyabilmeyi öğrenmenin hedef olduğunu söyledi. Denklemde bir integral, bir türev ve Gauss fonksiyonuyla bir konvolüsyon birlikte kullanılır.
- HOG'da oy, gradyan büyüklüğüdür ve komşu iki bölme merkezi arasında doğrusal olarak paylaştırılır.
  - Örnek: $\theta = 85^\circ$ ise 90 bölmesine $3/4$, 70 bölmesine $1/4$ oranında oy gider (ekrandan, 01:25:00).
- Kenar bulma, kenar yönü (orientation) gibi temel konular her zaman karşımıza çıkar.
  - Hoca, derin öğrenme çağında da bu temel yöntemleri bilmenin çok önemli olduğunu vurguladı.

## Kısa Tekrar Notları

- Hough dönüşümü ikili kenar görüntüsü üzerinde oylama ile parametrik şekil bulur.
- Doğru: $x\cos\theta + y\sin\theta = r$, 2 parametre, 2 boyutlu biriktirici.
- Çember: $(x-a)^2 + (y-b)^2 = r^2$, 3 parametre, 3 boyutlu biriktirici.
- Biriktiricide en yüksek tepe (peak) aranan şeklin parametreleridir.
- Daugman DIO: çember üzerindeki normalize yoğunluk integralinin yarıçapa göre türevi, Gauss ile yumuşatılır; mutlak değeri en büyük yapan $(r, x_0, y_0)$ iris/pupil sınırıdır.
- HOG: merkezi fark filtresi $[-1, 0, 1]$; $M = \sqrt{s_x^2 + s_y^2}$, $\theta = \arctan(s_y / s_x)$.
- HOG: 0-180 derece, 9 bölme, her biri 20 derece; bölme merkezleri 10, 30, ..., 170.
- HOG: 16×16 blok, %50 örtüşme, 2×2 hücre (8×8 piksel), blok başına 36 değer.
- HOG blok normalizasyonu: $v(n) / \sqrt{\sum_{k=1}^{2 \times 2 \times 9} v(k)^2 + 1}$.
- 64×128 görüntüde HOG vektörü 3780 boyutludur; bir sınıflandırıcıyla birlikte nesne tespitinde kullanılır.
- Derin öğrenmede öznitelik mühendisliğinin yerini CNN katmanları alır.

## Detaylı Açıklamalar

- Hough dönüşümünde doğru bulma örneği
  - Slaytta üç kenar noktası için 0, 30, 60, 90, 120, 150 derecelik doğrular çizilmiş ve her birinin orijine uzaklığı tabloya yazılmıştır (ekrandan, 00:30:00). Örneğin birinci nokta için uzaklıklar sırasıyla 40; 69,6; 81,2; 70; 40,6; 0,4, ikinci nokta için 57,1; 79,5; 80,5; 60; 23,4; -19,5, üçüncü nokta için 74,6; 89,6; 80,6; 50; 6,0; -39,6'dır.
  - Üç noktanın uzaklığının birbirine en yakın olduğu açı 60 derecedir (yaklaşık 80-81). Yani üç noktadan geçen doğru $\theta \approx 60^\circ$, $r \approx 80$ parametreleriyle tanımlanır. Hough düzlemindeki grafikte üç eğrinin kesiştiği nokta da budur (ekrandan, 00:35:00).
  - Biriktirici matris kurulurken $\theta$ aralıklara bölünür (0-10, 10-20 gibi). $r$'nin alt ve üst sınırı görüntü boyutundan bilindiği için $r$ de ayrıklaştırılır. Örnekte oylar 60 derece civarındaki ve 80-85 arasındaki $r$ hücresinde toplanır ve tek bir tepe oluşur.
  - Algoritma: (1) Hough uzayını nicemle, $\rho$ ve $\theta$'nın en küçük ve en büyük değerlerini belirle. (2) Biriktirici diziyi oluştur, tüm değerleri sıfırla. (3) Her kenar noktası için $\theta$'yı (gradyan yönünden) al, denklemden $\rho$'yu hesapla, ilgili hücreyi bir artır. (4) Biriktiricideki en büyük değeri bul; o hücrenin $(\rho, \theta)$ çifti görüntüdeki doğrunun denklemini verir.
- Daugman operatörünün çalışma mantığı
  - Göz görüntüsünde irisin içindeki pek çok nokta aday merkez olarak alınır. Her aday merkez için yarıçap 1, 2, 3, ... diye artırılır ve çember üzerindeki piksellerin yoğunlukları toplanır.
  - Karanlık iris/pupil bölgesinde yoğunluklar sıfıra yakın olduğu için toplam da küçük kalır. Hocanın tahtadaki örneğinde $r = 1, 2, 3$ için sonuç sıfıra yakın, $r = 4$'te ise birden 100 civarına çıkıyor (ekrandan, 00:55:00).
  - $\partial / \partial r$ türevi, ardışık yarıçaplar arasındaki bu farkı ölçer. Farkın en büyük olduğu yarıçap ve merkez, çemberin doğru merkezi ve yarıçapıdır. Gauss yumuşatması, benzer sıçrama üreten gürültülü pikselleri bastırır.
  - Aynı yöntemle hem göz bebeğinin yeri bulunur hem de iris bir çemberle işaretlenir.
- HOG adımları
  - Gradyan: merkezi fark $\hat{f}'(x) = \frac{f(x+h) - f(x-h)}{2h}$ ile hesaplanır; x ve y yönünde $[-1, 0, 1]$ ve onun dikey hali filtre maskesi olarak kullanılır (ekrandan, 01:20:00). Prewitt ya da Sobel filtreleri de kullanılabilir. Renkli görüntüde her piksel için gradyan büyüklüğü en yüksek renk kanalı seçilir.
  - Bloklar ve hücreler: 64×128 görüntü %50 örtüşen 16×16 bloklara bölünür; yatayda 7, dikeyde 15 blok olur. Her blok 2×2 adet 8×8 hücreden oluşur.
  - Histogram: her hücre için 0-180 derece arası 9 bölmeli yön histogramı çıkarılır. Oy, pikselin gradyan büyüklüğüdür ve komşu iki bölme merkezi arasında uzaklıkla ters orantılı paylaştırılır. Blok kenarına yakın pikseller Gauss ile daha az ağırlıklandırılabilir.
  - Normalizasyon ve birleştirme: her blokta $2 \times 2 \times 9 = 36$ değer normalize edilir, sonra bütün blok histogramları uç uca eklenir. HOG görselleştirmesinde insanın silueti seçilebilir; yöntem nesnenin kaba şeklini temsil eder ve insan dışındaki nesneler için de bir sınıflandırıcıyla birlikte kullanılabilir.
- Derin öğrenmeye geçiş
  - Geleneksel çözümlerde öznitelik çıkarıcıyı insan tasarlar (öznitelik mühendisliği). İnsan düşüncesinin bir sınırı vardır: kenar, köşe, parlaklık farkı gibi gördüğümüz özellikleri kullanırız.
  - CNN'lerde art arda çok sayıda konvolüsyon katmanı, farklı boyut ve katsayılarda filtrelerle bizim göremediğimiz karmaşık öznitelikleri de öğrenir. Hocanın ifadesiyle derin öğrenme, geleneksel yöntemlere göre en az %10 daha yüksek başarı sağlayabilmektedir.
  - Bu başarının bir koşulu çok sayıda etiketli (annotated) görüntüdür; sosyal medya gibi kaynaklarla artan veri miktarı derin öğrenmeyi öne çıkarmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
