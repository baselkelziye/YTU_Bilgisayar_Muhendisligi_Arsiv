# Ders 6 Çalışma Özeti

## Genel Konular

- İki boyutlu dönüşümler ve eşleme (2D transformations for matching)
  - Amaç: görüntüler ile haritalar, görüntüler ile modeller ve görüntüler ile başka görüntüler arasında karşılık (correspondence) kurmak; bütün işlemler iki boyutta yapılır (ekrandan, 00:05:00).
  - Kullanım örneği: üretim bandında kamerayla alınan bir parçanın görüntüsü ile parçanın model çizimi arasında ilişki kurulur. Böylece robotun parçayı modelde bilinen kavrama bölgesinden tutması sağlanabilir.
  - 2B veri kaydı (registration): model $M$ ile görüntü $I$ arasındaki eşleme tersinirdir (ekrandan, 00:10:00):
    - $M[x,y] \cong I[g(x,y), h(x,y)]$
    - $I[r,c] \cong M[g^{-1}(x,y), h^{-1}(x,y)]$
  - Görüntü kaydı, aynı sahnenin benzer bakış açılarından alınmış iki görüntüsünün noktalarının, karşılık gelen öznitelik noktaları dönüşümden sonra aynı koordinatlara düşecek şekilde geometrik olarak dönüştürülmesidir.
- Homojen koordinatlar
  - Bir nokta yalnız $(x, y)$ ile değil, ek bir üçüncü bileşenle birlikte saklanır. Böylece öteleme de dahil bütün dönüşümler $3\times 3$ matrislerle yazılabilir.
- Afin eşleme fonksiyonları: ölçekleme, döndürme, öteleme
  - Ölçekleme (scaling): $x$ ve $y$ bileşenleri ayrı ayrı çarpılır; doğrusal (linear) bir dönüşümdür ve her boyutta ayrı uygulanabilir (separability).
  - Python'da ölçekleme (ekrandan, 00:15:00): `skimage.transform.rescale` ile `rescale(image, 0.1)` ve `rescale(image, 0.5)`.
  - Döndürme (rotation): $P=[x,y]$ noktası orijin etrafında saat yönünün tersine $\theta$ kadar döndürülür (ekrandan, 00:20:00). Birim vektörler $[1,0] \to [\cos\theta, \sin\theta]$ ve $[0,1] \to [-\sin\theta, \cos\theta]$ olur; buradan
    $$\begin{bmatrix} x' \\ y' \end{bmatrix} = \begin{bmatrix} \cos\theta & -\sin\theta \\ \sin\theta & \cos\theta \end{bmatrix} \begin{bmatrix} x \\ y \end{bmatrix}$$
  - Python'da döndürme: `skimage.transform.rotate` ile görüntü 45 derece döndürüldü.
  - Öteleme (translation): noktaların sabit bir miktar kaydırılmasıdır; koordinat sisteminin orijinini değiştirmeye denktir. Orijini kendisine götürmediği için $2\times 2$ matrisle yazılamaz, doğrusal bir işlem değildir (ekrandan, 00:30:00). Homojen koordinatlarda:
    $$\begin{bmatrix} x' \\ y' \\ 1 \end{bmatrix} = \begin{bmatrix} 1 & 0 & x_0 \\ 0 & 1 & y_0 \\ 0 & 0 & 1 \end{bmatrix} \begin{bmatrix} x \\ y \\ 1 \end{bmatrix}$$
  - Bu biçimde ölçekleme, döndürme ve öteleme önceden çarpılarak tek bir matrise gömülür ve tek bir matris-vektör çarpımıyla uygulanır.
- Bir nokta etrafında döndürme alıştırması (ekrandan, 00:35:00)
  - $[5,8]$ noktası etrafında $\pi/2$ döndürmeyi veren $3\times 3$ matris: $D_{5,8}\, R_{\pi/2}\, D_{-5,-8}$. Önce noktalar $(-5,-8)$ ötelenerek merkez orijine taşınır, sonra döndürülür, sonra $(5,8)$ ile geri ötelenir.
  - Sonuç matrisi (python ile doğrulandı): $\begin{bmatrix} 0 & -1 & 13 \\ 1 & 0 & 3 \\ 0 & 0 & 1 \end{bmatrix}$. Kontrol: $[5,8] \to [5,8]$, $[6,8] \to [5,9]$, $[5,9] \to [4,8]$.
- Döndürme, ölçekleme ve öteleme birleşimi (ekrandan, 01:00:00)
  - Düzlemsel bir çalışma alanına dik bakan kare pikselli bir kameranın görüntüsü $I[r,c]$ ile dünya koordinatları $W[x,y]$ arasındaki dönüşüm: ${}^{W}P_j = D_{x_0,y_0}\, S_s\, R_\theta\, {}^{I}P_j$.
  - $\theta$, ölçek $s$ ve kayma $(x_0, y_0)$ iki düzlemde de yeri bilinen iki nokta eşleştirilerek hesaplanabilir.
- HOG (Histogram of Oriented Gradients)
  - 2005'te insan tespiti için önerildi (CVPR). Sonra doku analizinde ve başka nesnelerin tespitinde de yaygın kullanıldı.
  - Yedi adım (ekrandan, 01:25:00):
    - 1) Yumuşatma yapmadan merkezli yatay ve dikey gradyanlar hesaplanır.
    - 2) Gradyan yönelimi ve büyüklüğü hesaplanır; renkli görüntüde her piksel için gradyan büyüklüğü en yüksek kanal seçilir.
    - 3) $64\times 128$ boyutlu bir görüntü için:
    - 4) Görüntü %50 örtüşen $16\times 16$ bloklara bölünür: $7\times 15 = 105$ blok.
    - 5) Her blok $8\times 8$ boyutlu $2\times 2$ hücreden oluşur.
    - 6) Gradyan yönelimi 9 kutuya (bin) nicemlenir; oy gradyan büyüklüğüdür, komşu kutu merkezleri arasında doğrusal paylaştırılır, blok kenarına yakın pikseller Gauss ile daha az ağırlıklandırılabilir.
    - 7) Histogramlar art arda eklenir: öznitelik boyutu $105 \times 4 \times 9 = 3780$.
  - Gradyan: büyüklük $\sqrt{G_x^2 + G_y^2}$, yönelim $\arctan(G_y / G_x)$.
  - Oy paylaştırma örneği (ekrandan, 01:35:00): $\theta = 85^\circ$; 70 ve 90 kutu merkezlerine uzaklıklar 15 ve 5 derece; oranlar $5/20 = 1/4$ (70 kutusu) ve $15/20 = 3/4$ (90 kutusu).
  - Blok normalizasyonu: blok içindeki dört hücrenin histogramları bloğun toplamıyla normalize edilir.
  - Son öznitelik vektörü 3780 uzunluklu tek boyutlu bir dizidir; bir SVM gibi bir sınıflandırıcıya verilir (ekrandan, 01:40:00).
- İlgi noktası tespiti (interest point detection) (ekrandan, 01:45:00)
  - Yerel özniteliklerin üç bileşeni: 1) tespit (ilgi noktalarını bulmak), 2) tanımlama (her noktanın çevresinden öznitelik vektörü çıkarmak), 3) eşleme (iki görünümdeki tanımlayıcılar arasında karşılık kurmak).
  - Tekrarlanabilirlik (repeatability) sorunu: aynı nesnenin iki görüntüsünde aynı noktalar bulunamazsa eşleme yapılamaz.
  - İyi bir dedektör: gerçek ilgi noktalarını bulmalı, doğru yerde bulmalı (konumlandırma), gürültüye karşı dayanıklı olmalı.
- Harris köşe dedektörü (ekrandan, 01:50:00)
  - Köşe bir pencere içinde tanınabilir; pencere hangi yöne kaydırılırsa kaydırılsın parlaklıkta büyük değişim olmalıdır.
  - Düz bölge: hiçbir yönde değişim yok. Kenar: kenar boyunca kaydırınca değişim yok, dik yönde var. Köşe: her yönde değişim var.
  - `skimage.feature` altında Harris köşe fonksiyonları hazır bulunur.
- Derin öğrenmeye ve CNN'e giriş
  - Geleneksel akış: girdi → öznitelik çıkarıcı (elle tasarlanmış) → öznitelikler → geleneksel ML algoritması (SVM, karar ağacı, k-NN) → çıktı. Derin öğrenme akışı: girdi → derin öğrenme algoritması → çıktı (ekrandan, 01:55:00).
  - Erken bir CNN örneği: $32\times 32$ girdi, $6$ adet $28\times 28$ özellik haritası (dolgusuz $5\times 5$ filtre), ardından $14\times 14$'e alt örnekleme.
  - Aynı desen görüntünün farklı yerlerinde çıkabilir; aynı küçük dedektör (ör. "gaga dedektörü") görüntü üzerinde gezdirilir, parametreler paylaşılır (ekrandan, 02:00:00).
  - Simetrik bir çekirdekte konvolüsyon ve korelasyon aynı sonucu verir; asimetrik çekirdekte farklıdır.
  - $6\times 6$ ikili görüntü, $3\times 3$ köşegen filtre, adım 1: çıktı $4\times 4$; en büyük değer (3) köşegen desenle örtüşen yerlerde çıkar (ekrandan, 02:05:00).
  - RGB görüntüde her filtre $3\times 3\times 3$ olur; kanallar üzerinden toplanır ve her filtre tek bir çıktı kanalı üretir (ekrandan, 02:10:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Formülleri ezberlemek yerine nasıl çıkarıldığını anlamak
  - Döndürme matrisi birim vektörlerin dönüşünden türetildi; aynı mantıkla üç boyuta ve saat yönünde döndürmeye genişletilebilir.
- Homojen koordinatların asıl kazancı
  - Ölçekleme, döndürme ve öteleme tek bir $3\times 3$ matrise birleştirilip tek çarpımla uygulanır. Matrisler önceden çarpılmalıdır.
- HOG'daki oy paylaştırma
  - Hoca bu kısmı "çok güzel bir matematik" diye vurguladı: oy yalnız en yakın kutuya değil, iki komşu kutuya uzaklıkla ters orantılı paylaştırılır.
- Blok ve hücre kavramları karıştırılmamalı
  - Blok $16\times 16$, hücre $8\times 8$; her blokta $2\times 2$ hücre vardır.
- CNN'de filtre ve çıktı boyutları
  - Hoca ileride filtre boyutları ve çıktı boyutlarını sık soracağını, ezbere gitmemek gerektiğini söyledi.
- Elle tasarlanan öznitelikler ile CNN farkı
  - İnsanın tasarlayabileceği filtreler sınırlıdır; CNN çok sayıda katsayı deneyerek en iyi filtreyi kendisi öğrenir ve daha karmaşık öznitelikler çıkarır.

## Kısa Tekrar Notları

- Döndürme (saat yönü tersi): $\begin{bmatrix} \cos\theta & -\sin\theta \\ \sin\theta & \cos\theta \end{bmatrix}$.
- Öteleme doğrusal değildir; homojen koordinatlarla $3\times 3$ matrisin üçüncü sütununa yazılır.
- Bir nokta etrafında döndürme: $D_{p}\, R_\theta\, D_{-p}$.
- $[5,8]$ etrafında $\pi/2$: $\begin{bmatrix} 0 & -1 & 13 \\ 1 & 0 & 3 \\ 0 & 0 & 1 \end{bmatrix}$.
- Model ile görüntü arasında $\theta$, $s$, $(x_0,y_0)$ için iki nokta eşleşmesi yeter.
- HOG: $64\times128$ görüntü, $16\times16$ blok (%50 örtüşme), $8\times8$ hücre, 9 kutu (0-180°, 20° aralık), $105\times4\times9 = 3780$.
- HOG oy paylaştırma: $85^\circ$ → 70 kutusuna 1/4, 90 kutusuna 3/4.
- İlgi noktası: tespit, tanımlama, eşleme; temel sorun tekrarlanabilirlik.
- Harris: pencereyi her yönde kaydırınca büyük değişim varsa köşe.
- $N\times N$ girdi, $F\times F$ filtre, dolgusuz, adım 1: çıktı $(N-F+1)\times(N-F+1)$. $32\to28$ için $F=5$; $6\to4$ için $F=3$.
- RGB'de filtre derinliği 3'tür; her filtre bir çıktı kanalı verir.

## Detaylı Açıklamalar

- **Neden dönüşüm?** Üretim bandındaki bir parçanın kameradan alınmış görüntüsü ile model çizimi farklı konum, açı ve ölçektedir. Model üzerindeki bir noktanın görüntüdeki yerini ya da görüntüdeki bir noktanın modeldeki yerini bulmak için iki yönlü (tersinir) bir eşleme gerekir. Bu eşleme ölçekleme, döndürme ve öteleme işlemlerinin birleşimidir. Kamera düzleme dik baktığında bu üç işlemin parametreleri ($\theta$, $s$, $x_0$, $y_0$) iki düzlemde de yeri bilinen iki nokta ile hesaplanabilir; bu konu "matching ve registration" başlığı altında geçer.
- **Döndürme matrisinin türetilmesi:** $x$ eksenindeki birim vektör $[1,0]$ saat yönünün tersine $\theta$ kadar döndürülürse, yeni noktadan $x$ eksenine dikme indirilerek oluşan dik üçgenden yeni koordinatlar $[\cos\theta, \sin\theta]$ bulunur. Aynı şekilde $[0,1]$ vektörü $[-\sin\theta, \cos\theta]$ olur. Bu iki vektör döndürme matrisinin sütunlarıdır. Derste bir öğrenci saat yönünde döndürmenin nasıl hesaplanacağını sordu; hoca bunu türetme mantığıyla yapılabilecek bir alıştırma olarak bıraktı.
- **Bir nokta etrafında döndürme:** Bilinen döndürme orijine göredir. $[5,8]$ etrafında $\pi/2$ döndürmek için önce bütün noktalar $(-5,-8)$ kadar ötelenir (merkez orijine gelir), sonra $R_{\pi/2}$ uygulanır ($\cos(\pi/2)=0$, $\sin(\pi/2)=1$), sonra $(5,8)$ kadar geri ötelenir. Üç matris önceden çarpılarak tek bir dönüşüm matrisi elde edilir; bu matris $[5,8]$'i yerinde bırakır, $[6,8]$'i $[5,9]$'a, $[5,9]$'u $[4,8]$'e götürür.
- **Görüntü döndürmede pratik not:** Bir öğrencinin sorusu üzerine hoca, elde nesneye ait bir maske varsa yalnız o piksellerin döndürülmesinin yeteceğini, bütün görüntü döndürülecekse her pikselin hesaplanması gerektiğini söyledi. Yeni hesaplanan koordinatlar arasında boşluklar (örtüşme/aliasing sorunları) oluşabilir.
- **HOG:** Her piksel için $[-1, 0, 1]$ biçiminde merkezli farkla (sağ komşu eksi sol komşu) yatay ve dikey türev alınır, yumuşatma yapılmaz. Büyüklük ve yönelim hesaplanır. $64\times 128$ görüntü %50 örtüşen $16\times16$ bloklara bölünür: kısa kenar boyunca $(64-16)/8+1 = 7$, uzun kenar boyunca $(128-16)/8+1 = 15$ blok, toplam 105. Her blok dört $8\times 8$ hücreye ayrılır. Her hücrede 64 pikselin her biri, yönelimine göre 20 derecelik 9 kutudan oluşan (0-180°) histograma gradyan büyüklüğü kadar oy verir. Oy iki komşu kutu merkezine, uzaklıkla ters orantılı paylaştırılır. Sonra blok içindeki hücre histogramları bloğun toplamıyla normalize edilir ve bütün histogramlar art arda eklenerek 3780 boyutlu vektör elde edilir. Bu vektör, kenarların yönelim bilgisini taşıdığı için insan siluetini (baş, omuz, bacak) yakalayabilir.
- **Harris ve elle tasarlanan özniteliklerin sonu:** Harris dedektörü pencereyi yukarı-aşağı ve sağa-sola kaydırıp parlaklık farkına bakar. Arka planda fark sıfıra yakındır; kenarda yalnız kenara dik yönde fark çıkar; köşede her yönde fark çıkar. Hoca bu tür elle tasarlanmış özniteliklerin işlem maliyeti yüksek olduğu ve tekrarlanabilirlik sorunları taşıdığı için artık CNN'lerin tercih edildiğini anlattı.
- **CNN'e giriş:** CNN fikri eskidir, ama o dönemin donanımı üretilen öznitelikleri işleyecek güçte değildi. Bugün güçlü donanım ve çok sayıda etiketli veri sayesinde CNN'ler başarılıdır. Konvolüsyon katmanındaki filtrelerin katsayıları başta rastgele verilir ve eğitimle en iyi değerler bulunur. $6\times6$ ikili görüntüde köşegen filtre uygulandığında köşegen desenin bulunduğu iki yerde en büyük değer (3) çıkar; filtre aradığı desene uyan bölgede en büyük yanıtı üretir. Renkli görüntüde her filtre $3\times3\times3$ olur, üç kanal üzerinden toplanır ve her filtre tek bir $4\times4$ çıktı üretir; iki filtre kullanılırsa çıktı $4\times4\times2$ olur. <!-- BELİRSİZ: hoca çıktının ne olacağını sınıfa sordu; cevap kayıtta net duyulmuyor, buradaki sonuç kanallar üzerinden toplama anlatımından çıkarıldı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
