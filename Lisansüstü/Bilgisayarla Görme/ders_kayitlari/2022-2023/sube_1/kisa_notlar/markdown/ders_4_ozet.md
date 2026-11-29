# Ders 4 Çalışma Özeti

## Genel Konular

- Uzamsal keskinleştirme (sharpening spatial filters)
  - Keskinleştirmenin temel amacı parlaklıktaki geçişleri (değişimleri) vurgulamaktır (ekrandan, 00:10:00).
  - Ortalama (averaging, alçak geçiren) filtre komşulukta ortalama aldığı için bulanıklaştırır; ortalama integrale benzer, bu yüzden keskinleştirme uzamsal türevle (farkla) yapılır. Bulanıklık yalnız ortalama filtresinden değil başka sebeplerden de gelebilir.
  - Keskinleştirme birinci ve ikinci türev operatörleriyle görüntü uzayında (spatial domain) yapılır.
- Bir boyutlu işarette birinci ve ikinci türev
  - Görüntünün bir satırı (scan line) bir boyutlu işaret gibi ele alındı (ekrandan, 00:15:00): `6 6 6 6 5 4 3 2 1 1 1 1 1 1 6 6 6 6 6`. Bu satırda sabit parlaklık (constant intensity), rampa (ramp, 5'ten 1'e yavaş azalma) ve basamak (step, 1'den 6'ya ani çıkış) bölgeleri var.
  - Birinci türev: $f'(x) = f(x+1) - f(x)$, yani sağdaki pikselden soldaki çıkarılır. Rampa boyunca $-1$, basamakta $5$, sabit bölgelerde $0$ çıkar.
  - İkinci türev: $f''(x) = f(x+1) + f(x-1) - 2f(x)$. Rampanın başında $-1$, sonunda $+1$, rampa boyunca $0$; basamakta $+5, -5$ çifti (sıfır geçişi, zero crossing) çıkar.
  - Özellikler (ekrandan, 00:20:00):
    - Birinci türev: sabit bölgede sıfır; basamak ya da rampanın başlangıcında sıfırdan farklı; rampa boyunca sıfırdan farklı.
    - İkinci türev: sabit bölgede sıfır; basamak ya da rampanın başlangıcında ve bitişinde sıfırdan farklı; sabit eğimli rampa boyunca sıfır.
  - İkinci türev bir kenarda iki işaret üretir (kenarın başladığı ve bittiği yer, sıfırlarla ayrılmış bir piksel kalınlığında çift kenar). Bu yüzden ince ayrıntıya daha duyarlıdır ve keskinleştirmede tercih edilir.
- Laplasyen operatörü (ikinci türev)
  - $\nabla^2 f = \dfrac{\partial^2 f}{\partial x^2} + \dfrac{\partial^2 f}{\partial y^2}$; her doğrultuda ayrı türev alınıp toplanır.
  - $\dfrac{\partial^2 f}{\partial x^2} = f(x+1,y) + f(x-1,y) - 2f(x,y)$, $y$ doğrultusu için benzeri. Toplanınca $\nabla^2 f = f(x+1,y)+f(x-1,y)+f(x,y+1)+f(x,y-1)-4f(x,y)$.
  - Laplasyen izotropik bir filtredir: döndürmeden bağımsızdır (rotation invariant). Görüntüyü önce döndürüp sonra filtrelemek, önce filtreleyip sonra döndürmekle aynı sonucu verir.
  - Maskeler (ekrandan, 00:30:00):

    | Maske | Satır 1 | Satır 2 | Satır 3 |
    |---|---|---|---|
    | (a) 4 komşu | 0 1 0 | 1 −4 1 | 0 1 0 |
    | (b) çapraz yönler dahil | 1 1 1 | 1 −8 1 | 1 1 1 |
    | (c) (a)'nın işaret tersi | 0 −1 0 | −1 4 −1 | 0 −1 0 |
    | (d) (b)'nin işaret tersi | −1 −1 −1 | −1 8 −1 | −1 −1 −1 |

  - (b) maskesi ara yönleri (kuzeydoğu, kuzeybatı, güneydoğu, güneybatı) de kullandığı için iyileştirilmiş maskedir.
- Laplasyenle keskinleştirme
  - $g(x,y) = f(x,y) + c\,\nabla^2 f(x,y)$. Merkez katsayısı negatif maske kullanılıyorsa $c = -1$, pozitif maske kullanılıyorsa $c = +1$.
  - Mantık: ikinci türev kenarın başladığı ve bittiği noktalarda işaret üretir; bu çıkış orijinal görüntüyle birleştirilince kenarlar keskinleşir.
  - Örnek: Ayın kuzey kutbu görüntüsü (bulanık görüntü, ölçeksiz Laplasyen çıkışı, ölçeklenmiş Laplasyen, −4 ve −8 merkezli maskelerle keskinleştirilmiş görüntüler).
- Keskin olmayan maskeleme (unsharp masking) ve yüksek artırımlı süzgeç (highboost filtering)
  - Adımlar: (1) orijinal görüntüyü bulanıklaştır; (2) bulanık görüntüyü orijinalden çıkar, fark maske olur; (3) maskeyi orijinale ekle.
  - $g_{mask}(x,y) = f(x,y) - \bar f(x,y)$, $g(x,y) = f(x,y) + k\,g_{mask}(x,y)$.
  - Bir boyutlu gösterim (ekrandan, 00:35:00): orijinal işaret, bulanık işaret, keskin olmayan maske (kenar başında ve sonunda küçük çukur ve tepe), keskinleştirilmiş işaret.
  - Laplasyenden farkı: maske basit bir çıkarma ile elde edilir.
- Birinci türevle keskinleştirme: gradyan
  - $\nabla f = \begin{bmatrix} g_x \\ g_y \end{bmatrix} = \begin{bmatrix} \partial f/\partial x \\ \partial f/\partial y \end{bmatrix}$ (ekrandan, 00:40:00).
  - Büyüklük: $M(x,y) = \sqrt{g_x^2 + g_y^2}$, değişimin miktarını verir. Yön: $\alpha(x,y) = \tan^{-1}(g_y / g_x)$.
  - Büyüklük ve yön kenar bulmada da kenarın şiddeti ve yönelimi için kullanılır.
  - İki gözlü fark maskesi yerine üç gözlü merkezi (centered) türev daha doğrudur: merkez pikselin sağındaki pikselden solundaki çıkarılır, sonuç merkeze yazılır.
- Gradyan maskeleri (ekrandan, 00:45:00)
  - Roberts çapraz gradyan (2×2): $\begin{bmatrix}-1&0\\0&1\end{bmatrix}$, $\begin{bmatrix}0&-1\\1&0\end{bmatrix}$; çapraz değişimler için, pek kullanılmaz.
  - Prewitt: $\begin{bmatrix}-1&-1&-1\\0&0&0\\1&1&1\end{bmatrix}$ (yatay çizgiler), $\begin{bmatrix}-1&0&1\\-1&0&1\\-1&0&1\end{bmatrix}$ (dikey çizgiler).
  - Sobel: $\begin{bmatrix}-1&-2&-1\\0&0&0\\1&2&1\end{bmatrix}$, $\begin{bmatrix}-1&0&1\\-2&0&2\\-1&0&1\end{bmatrix}$. Merkeze yakın komşuların katsayısı iki katına çıkarılır; Prewitt'ten tek farkı budur ve yaygın kullanılan maskedir.
  - Bir maskenin hangi yöndeki çizgiyi bulduğu, katsayıların dizilişinden okunur.
- Python uygulaması (Jupyter, "Lect2-5 Image Sharpening")
  - `building.tif` görüntüsü (tuğla duvar ve kiremit çizgileri) Sobel yatay ve dikey çekirdekleriyle `scipy.ndimage.convolve` ile konvolüsyona sokuldu (ekrandan, 00:50:00). İki sonucun büyüklüğünü alarak birleştirmek önerildi.
- Marr-Hildreth kenar bulucu (LoG, Laplacian of Gaussian)
  - Marr ve Hildreth'e göre: (1) parlaklık değişimleri görüntü ölçeğinden bağımsız değildir, farklı boyutta operatör gerekir; (2) ani bir değişim birinci türevde tepe ya da çukur, ikinci türevde sıfır geçişi oluşturur (ekrandan, 01:10:00).
  - Laplasyen gibi kenar operatörleri gürültüye çok duyarlıdır; bu yüzden önce alçak geçiren (ortalama ya da Gauss) filtre, sonra kenar bulma yapılır.
  - İki konvolüsyon yerine Gauss fonksiyonunun ikinci türevi tek bir maske olarak hesaplanır ve tek konvolüsyonla uygulanır.
  - $G(x,y) = e^{-\frac{x^2+y^2}{2\sigma^2}}$, $\dfrac{\partial G}{\partial x} = -\dfrac{x}{\sigma^2} e^{-\frac{x^2+y^2}{2\sigma^2}}$, $\nabla^2 G = \left(\dfrac{x^2+y^2-2\sigma^2}{\sigma^4}\right) e^{-\frac{x^2+y^2}{2\sigma^2}}$.
  - Şekli "Meksika şapkası"dır; slayttaki 3B çizim LoG'un negatifidir. Sıfır geçişleri arasındaki uzaklık $2\sqrt{2}\sigma$ (ekrandan, 01:15:00).
  - 5×5 yaklaşık maske (ekrandan, 01:15:00): merkez 16, merkezin dört komşusu −2, çapraz komşular −1, dış halkanın ana yönleri −1, kalanlar 0.
  - $\sigma$ küçükken ayrıntılar ve gürültü de kenar olarak çıkar; $\sigma$ büyüdükçe yumuşatma artar, kaba hatlar (coarse lines) kalır. $\sigma$ büyüdükçe maske boyutu da büyümelidir (en az $\pm 2.5$-$3\sigma$).
  - Canny kenar bulucu da $\sigma$'ya bağlı farklı seviyelerde kenar verir; gürültülü bir karede $\sigma = 1$'de gürültü kenar gibi çıkarken $\sigma = 3$'te yalnız karenin kenarları kaldı (ekrandan, 01:20:00).
- Eşikleme ve bölütleme (thresholding and segmentation)
  - Gri seviye eşikleme en basit bölütleme yöntemidir; amaç arka plan (background) ile ön planı (foreground) ayırmaktır. Hesaplama maliyeti düşük ve hızlıdır, özel donanımla gerçek zamanlı yapılabilir (ekrandan, 01:25:00).
  - Eşik küçük seçilirse aşırı bölütleme (over-segmentation), büyük seçilirse eksik bölütleme (under-segmentation) olur.
- Global eşikleme algoritması (iteratif) (ekrandan, 01:30:00)
  - 1. Başlangıç $T$ seç; önerilen değer görüntüdeki en küçük ve en büyük parlaklığın orta noktasıdır.
  - 2. Görüntüyü $T$ ile böl: $G_1$ ($\geq T$) ve $G_2$ ($< T$).
  - 3. $G_1$ ve $G_2$'nin ortalama parlaklıkları $\mu_1$ ve $\mu_2$'yi hesapla.
  - 4. Yeni eşik: $T = \dfrac{\mu_1 + \mu_2}{2}$.
  - 5. Ardışık $T$ değerleri arasındaki fark önceden belirlenen $T_0$'dan küçük olana kadar 2-4. adımları tekrarla.
  - Amaç histogramdaki vadiyi (valley) bulmaktır; vadi tam ortada olmayabilir, $T$ her adımda sağa ya da sola kayar ve birkaç adımda yakınsar.
  - Otsu eşikleme ayrı bir algoritmadır, kütüphanelerde hazır bulunur ve hızlı olduğu için yaygın kullanılır.
- Bağlantılı bileşen etiketleme (connected component labeling)
  - İkili görüntüde birbirine bağlı piksellere aynı etiket (1, 2, 3, ...) verilir (ekrandan, 01:40:00). Örnekteki 8×8 ikili görüntüde 5 bileşen etiketlendi.
  - 4 komşuluk yalnız ana yönlere, 8 komşuluk çaprazlara da bakar. Çapraz değen iki bölge 8 komşulukta bir, 4 komşulukta iki bileşen sayılır; komşuluk bir parametredir.
  - Özyinelemeli (recursive) etiketleme algoritması (ekrandan, 01:45:00): `LB := negate(B)` ile 1'ler −1 yapılır; görüntü taranır, −1 bulununca etiket bir artırılır ve `search` çağrılır; `search` pikseli etiketler ve −1 olan komşuları için kendini çağırır. Tek tarama yeterlidir; büyük görüntüde yığın taşması (stack overflow) olabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Laplasyen operatörü ikinci türevin genel adıdır; birinci türev gradyan operatörü diye geçer. Kavramlar doğru yerleştirilmelidir.
- İkinci türevin kenarın başında ve sonunda çift işaret üretmesi, keskinleştirmede onu faydalı yapan özelliktir.
- Hazır maskeyi kullanmak yetmez; türev, Laplasyen ve LoG'un matematiksel arka planı anlaşılmalıdır. Hazır fonksiyonları kendiniz kodlamak, örneğin LoG'da $\sigma$'nın etkisini bilinçli yorumlamayı sağlar.
- Sobel ile Prewitt'in tek farkı merkeze yakın komşuların iki kat ağırlığıdır; yaygın kullanılan Sobel'dir.
- Arka planın 0 ve ön planın 1 olması uygulamaya göre değişir (parmak izinde arka plan beyaz, iz siyahtır); ezbere gidilmemelidir.
- 4 ve 8 komşuluk farkı etiketleme sonucunu değiştirir (yedi bölümlü gösterge örneği).

## Kısa Tekrar Notları

- Birinci türev: $f(x+1)-f(x)$; ikinci türev: $f(x+1)+f(x-1)-2f(x)$.
- Rampada birinci türev sıfırdan farklı, ikinci türev sıfır; rampanın başında ve sonunda ikinci türev sıfırdan farklı.
- Laplasyen maskeleri: merkez −4 (4 komşu) ya da −8 (8 komşu); işaret tersleri de kullanılır.
- Keskinleştirme: $g = f + c\nabla^2 f$, negatif merkezde $c=-1$.
- Unsharp masking: $g = f + k(f - \bar f)$.
- Gradyan büyüklüğü $\sqrt{g_x^2+g_y^2}$, yönü $\tan^{-1}(g_y/g_x)$.
- Roberts 2×2 çapraz, Prewitt 3×3, Sobel 3×3 (merkez komşu ağırlığı 2).
- LoG = Gauss'un Laplasyeni; tek maske ile yumuşatma ve kenar bulma; büyük $\sigma$ kaba, küçük $\sigma$ ince kenar.
- Global eşikleme: $T \leftarrow (\mu_1+\mu_2)/2$, fark $T_0$'ın altına inene kadar.
- Bağlantılı bileşen: 4/8 komşuluk; özyinelemeli tek taramalı algoritma.

## Detaylı Açıklamalar

- Türevin fark olarak tanımı. Sayısal görüntüde türev komşu pikseller arasındaki farktır. Örnek satırda (ekrandan, 00:15:00) sabit 6'lar bölgesinde birinci türev 0'dır; 6, 5, 4, 3, 2, 1 rampasında her adım −1 verir; 1'lerden sonra 6'ya çıkışta tek bir 5 oluşur. İkinci türev birinci türevin farkıdır: rampanın başladığı yerde −1, bittiği yerde +1, rampa içinde 0; basamakta ise +5 ve −5 yan yana gelir ve aralarında sıfır geçişi olur. Bu sonuçlar ders sonrasında python ile yeniden hesaplandı ve ekrandaki tabloyla aynı çıktı.
- Laplasyen maskesinin kurulması. Hoca tablette bir satırı $f(x-1), f(x), f(x+1)$ diye çizip iki birinci türev farkının farkını aldı: $[f(x+1)-f(x)] - [f(x)-f(x-1)] = f(x+1)+f(x-1)-2f(x)$ (ekrandan, 00:25:00). Bu, $x$ doğrultusunda $[1, -2, 1]$ katsayılarıdır; $y$ doğrultusunda aynısı dikey yazılır. İkisi 3×3 maskede toplanınca merkez −4, kuzey-güney-doğu-batı 1, köşeler 0 olur. Köşelere de 1 konarak çapraz yönler eklenince merkez −8 olur.
- Keskinleştirmenin sezgisi. Laplasyen çıkışı yalnız kenarların başlangıç ve bitişinde değer taşır. Bu çıkış uygun işaretle orijinale eklendiğinde kenarın iki yanındaki fark büyür, kenar keskinleşir. Ay yüzeyi örneğinde −8 merkezli maskeyle krater kenarları daha belirgin hale geldi; hoca sonucu eş yükselti (izohips) haritasına benzetti.
- Unsharp masking. Orijinal işaretten bulanığı çıkarınca elde yalnız köşelerdeki farklar kalır (kenarın başında küçük bir çukur, sonunda küçük bir tepe). Bu fark orijinale eklenince kenarın iki ucunda aşma ve inme oluşur, kenar keskin görünür (ekrandan, 00:35:00).
- Gradyan maskelerinin yön mantığı. Yatay bir çizgide çizginin üstündeki piksel −1, altındaki +1 ile çarpılıp fark alınırsa yatay çizgi bulunur; bu yüzden üst satırı −1, alt satırı +1 olan maske yatay kenarları, sol sütunu −1, sağ sütunu +1 olan maske dikey kenarları bulur (ekrandan, 00:45:00).
- LoG'un türetilmesi. Hoca $e^{-(x^2+y^2)/2\sigma^2}$'nin $x$'e göre türevinde iç türevden $-2x/2\sigma^2 = -x/\sigma^2$ çarpanı geldiğini gösterdi; ikinci türevde çarpım kuralıyla $x^2/\sigma^4$ ve $-1/\sigma^2$ terimleri çıkar. $x$ ve $y$ ikinci türevleri toplanınca $\nabla^2 G = \frac{x^2+y^2-2\sigma^2}{\sigma^4} e^{-(x^2+y^2)/2\sigma^2}$ olur. <!-- BELİRSİZ: Ekrandaki son ifadenin karesi yakalanmadı; yazılan ifade altyazıdaki adımlardan kuruldu ve ders sonrasında sayısal türevle doğrulandı. -->
- Global eşiklemede neden tekrar? Bir öğrenci ilk adımda $T$ bulunduğuna göre tekrarın neden gerektiğini sordu. Hoca, $\mu_1$ ve $\mu_2$ bölge ortalamaları olduğu için yeni $T$'nin dağılımın şekline göre sağa ya da sola kaydığını, birkaç adımda histogramdaki vadiye yerleştiğini anlattı. Bloklar örneğinde 0-255 orta noktası 128 iken ideal eşik 95'tir.
- Bağlantılı bileşen etiketlemenin kullanımı. Bir nesnenin bütün bağlı piksellerini işaretlemek, o nesne üzerinde bölge bazlı işlem yapmayı sağlar. Etiketli bölgeler farklı gri ya da renklerle boyanarak gösterilebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
