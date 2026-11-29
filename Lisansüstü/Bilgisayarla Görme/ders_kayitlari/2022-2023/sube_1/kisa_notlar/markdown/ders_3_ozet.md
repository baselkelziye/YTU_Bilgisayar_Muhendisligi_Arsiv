# Ders 3 Çalışma Özeti

## Genel Konular

- Görüntü formatları
  - İkili görüntü (binary image): her piksel 1 bit ile kodlanır; 0 siyah, 1 beyazdır. Siyah-beyaz (black and white) görüntü diye de anılır. Faks iletişiminde kullanılan bir formattır.
  - Gri seviye görüntü (grayscale image): $M \times N$ boyutlu görüntüde her piksel 8 bit ile kodlanır, değerler 0 ile 255 arasındadır; 0 siyah, 255 beyazdır, aradaki değerler gri tonlardır.
  - İndeksli renkli görüntü (index color image): dosya başlığında (file header) bir renk haritası (color map) bulunur (ekrandan, 00:25:00). Görüntüde yaygın kullanılan renkler seçilir, her rengin R, G, B değerleri 8'er bitten 24 bit olarak tabloda tutulur. Piksel artık 24 bit renk yerine tablodaki indeksini (0-255, 8 bit) saklar; böylece 8 bit/piksel ile bir çeşit sıkıştırma yapılmış olur.
  - Gerçek renkli görüntü (true color image): her piksel 3 renk kanalı ile 24 bit/piksel olarak ifade edilir, ayrı bir renk haritasına gerek yoktur. Sıkıştırmasız en belirgin örneği BMP (bitmap) formatıdır; JPEG sıkıştırma ile renk bilgisini azaltır ve kayıplıdır.
  - Dosya başlığında standart olarak çözünürlük (satır ve sütun sayısı) ve renk derinliği (color depth, piksel başına bit sayısı) yer alır.
  - İnsan gözünün ayırt edebildiği renk sayısı sınırlı olduğu için 256 renkle oluşturulmuş görüntü aslına çok benzer görünür. Tıbbi görüntülerde kayıp istenmediği için görüntüler ham hâlde saklanır.
- Görüntü matrisi üzerinde temel işlemler (Jupyter defteri "Lect1-Image Understanding")
  - Koordinat düzeni: ilk indeks satır, ikinci indeks sütun numarasıdır. MATLAB'da indeksler 1'den, Python'da 0'dan başlar.
  - Okuma ve gösterme: `skimage.io.imread` ile okunan `balloon.jpg` görüntüsü 300 × 225 boyutludur (ekrandan, 00:30:00), `uint8` tiplidir, değer aralığı 0-255'tir.
  - Dilimleme (slicing) ile küçültme (`[::2, ::2]`), ters çevirme (flip, `[::-1, ::-1]`) ve kırpma (crop, `image2[330:760, 330:760]`, 430 × 430 bölge) yapılabilir (ekrandan, 00:35:00). Gri seviye görüntü gösterilirken `cmap='gray'` yazılmalıdır.
  - Yeniden ölçekleme için dilimleme yerine `skimage.transform.rescale`, `resize`, `downscale_local_mean` kullanılmalıdır. Kenar yumuşatma (anti-aliasing) kapalıyken küçültülen görüntüde mozaiklenme ve zikzaklı çizgiler görülür; açıkken zikzaklar kaybolur ama görüntü biraz bulanıklaşır.
  - Kaydetme: `io.imsave('yeni.jpg', image, quality=...)` ile JPEG kalite faktörü (0-100) verilebilir (ekrandan, 00:40:00). Kalite 20 ile kaydedilen dosya yaklaşık 6 KB, 80 ile 16 KB, varsayılanla 13 KB tuttu; kütüphanenin varsayılan kalitesi 75'tir.
  - RGB kanallarını ayırma: `image[:,:,0]`, `[:,:,1]`, `[:,:,2]` ile kırmızı, yeşil ve mavi kanallar ayrı gri görüntüler olarak çizdirilir (ekrandan, 00:45:00).
  - RGB'den gri seviyeye dönüşüm: $Y = 0.2126R + 0.7152G + 0.0722B$ (ekrandan, 00:50:00). Sonuç `skimage.color.rgb2gray` ile karşılaştırıldı; hazır fonksiyon 0-1 aralığında, elle yazılan formül 0-255 aralığında sonuç verir.
- Parlaklık dönüşümleri (intensity transformation)
  - Uzamsal alanda (spatial domain) yapılır: $g(x,y) = T[f(x,y)]$; nokta bazında ise $s = T(r)$, $r$ giriş, $s$ çıkış parlaklığıdır.
  - Birim (identity) dönüşüm girişi aynen verir; negatif dönüşüm 0'ı maksimuma, maksimumu 0'a taşır.
  - Gama düzeltmesi: $s = c\,r^{\gamma}$ ($c = 1$, $r$ 0-1 aralığına normalize). $\gamma > 1$ görüntüyü koyulaştırır, $\gamma < 1$ aydınlatır (ekrandan, 01:00:00). Örnek: çok aydınlık bir hava görüntüsü `exposure.adjust_gamma` ile $\gamma = 2.5$ seçilerek koyulaştırıldı.
- Histogram ve histogram eşitleme
  - Histogram, gri seviye görüntüdeki her parlaklık değerinin görüntüde kaç kez (ne oranda) bulunduğunu gösterir. Koyu, açık ve düşük kontrastlı görüntülerin histogramı dar bir bölgeye yığılır; ideal görüntü tüm aralığı kullanır.
  - Örnek görüntüde değerler 90-140 arasına sıkışmıştır (düşük kontrast).
  - Histogram eşitleme 3 bitlik (0-7) bir örnekle elle yapıldı (ekrandan, 01:25:00 ve 01:30:00): yüzdeler, kümülatif toplam, 7 ile çarpma ve yuvarlama. Sonuç eşleme $0\to1$, $1\to3$, $2\to5$, $3\to6$, $4\to6$, $5,6,7\to7$ oldu. Hazır fonksiyon: `exposure.equalize_hist`.
- Eşikleme (thresholding)
  - Gri seviye görüntü bir eşik değeriyle ikili görüntüye çevrilir; amaç nesne ile arka planı ayırmaktır. Örnekte doğru eşik $T = 95$ (ekrandan, 01:35:00).
  - Eşik çok düşük ($T = 25$) olursa nesne çevresindeki pikseller de nesne sayılır (aşırı bölütleme, over-segmentation); çok yüksek ($T = 225$) olursa nesne pikselleri arka plan sayılır (eksik bölütleme, under-segmentation).
  - Eşik histogramdan elle ya da Otsu gibi yöntemlerle otomatik seçilebilir. Uygulama örneği: zemindeki metal paraları ayırmak ($T = 100$ ve $150$ denendi), sonra büyüklük ve yüzeyden paranın değerini bulmak.
- Uzamsal filtreler (Jupyter defteri "Lect2-Spatial Filters")
  - Filtreleme belli frekans bileşenlerini geçirmek ya da reddetmektir. Frekans alanındaki çarpma, uzamsal alanda konvolüsyona karşılık gelir; dönüşüm maliyeti olmadığı için uzamsal alan tercih edilir.
  - Alçak geçiren filtre (low pass) yüksek frekansları atar; etkisi bulanıklaştırmadır. Düz duvar düşük frekanslı, zebra deseni ve tuz-biber gürültüsü yüksek frekanslıdır.
  - Filtre maskesi (genelde tek boyutlu, örn. 3 × 3) görüntü üzerinde kaydırılır; merkez $w(0,0)$, komşular $w(-1,-1) \ldots w(1,1)$ (ekrandan, 01:45:00).
  - Ortalama maskesi: $\frac{1}{9}$ ile çarpılmış tümü 1 olan 3 × 3 maske. Ağırlıklı ortalama maskesi: $\frac{1}{16}\begin{bmatrix}1&2&1\\2&4&2\\1&2&1\end{bmatrix}$, merkeze daha yüksek ağırlık verir.
  - Korelasyon ve konvolüsyon: korelasyonda maske doğrudan kullanılır; konvolüsyonda maske hem alttan üste hem sağdan sola çevrilir (180° döndürülür). Birim dürtü örneğinde korelasyon maskenin ters hâlini, konvolüsyon maskenin kendisini üretir (ekrandan, 01:50:00). Simetrik maskelerde ikisi aynı sonucu verir.
  - Elle konvolüsyon: 7 × 6 görüntü, dolgu (padding) olmadan 3 × 3 maskeyle 5 × 4 çıktı verir (ekrandan, 02:00:00).
  - 7 × 7 sıfır matrisin ortasına 3 × 3 birler konup ortalama filtresi uygulandığında beyaz bölge dağılıp genişler, merkezdeki değer korunur, kenarlarda $n/9$ değerleri çıkar (ekrandan, 02:05:00).
  - Gauss filtresi: bir boyutlu $g(x) = \frac{1}{\sqrt{2\pi\sigma^2}}\,e^{-\frac{(x-x_0)^2}{2\sigma^2}}$, iki boyutlu (sıfır ortalamalı) $G(x,y) = \frac{1}{2\pi\sigma^2}\,e^{-\frac{x^2+y^2}{2\sigma^2}}$ (ekrandan, 02:20:00). Ağırlıklı ortalama alan, daha yumuşak bir alçak geçiren filtredir.
  - $\sigma$ küçükken eğri dar ve yüksek (σ = 1'de tepe ≈ 0.40), büyükken basık ve geniştir (σ = 2'de tepe ≈ 0.20) (ekrandan, 02:35:00).
  - Medyan filtre: maske (örnekte yarıçapı 2 olan disk) altındaki değerler sıralanıp medyan alınır. Kenar koruyan (edge preserving) bir filtredir, özellikle tuz-biber gürültüsünde başarılıdır (ekrandan, 02:40:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- JPEG kalite faktörü
  - Kaydederken kalite parametresi verilmezse varsayılan değer kullanılır. Özellikle tıbbi görüntülerde kırpılıp kaydedilen bölgeler sıkıştırma yüzünden detay kaybedebilir; çalışmanın türüne göre yüksek kalitede saklamak gerekir.
- Kanal görüntülerini yorumlamak
  - Kırmızı kanalda beyaz görünen şekerler orijinalde kırmızıdır, çünkü beyaz 255'e, yani o kanalın en yüksek değerine karşılık gelir. Ezberlemek yerine ilişki kurarak yorum yapılmalıdır.
- Yeşilin gri dönüşümdeki büyük katsayısı
  - İnsan gözü en çok yeşil tonlarını ayırt eder, mavide en zayıftır; katsayılar bu algıdan gelir.
- Histogram eşitleme ve konvolüsyon kâğıt üzerinde yapılabilmeli
  - Bir görüntü matrisi ve maske verildiğinde sonucu elle bulabilmek gerekir; hoca bu tür hesapların sorulabileceğini söyledi.
- Konvolüsyonda maskenin çevrilmesi
  - Maskeler çoğunlukla simetrik olduğu için korelasyonla fark gözden kaçar, ama yapılan işlem konvolüsyondur ve maske çevrilmelidir (CNN'lerde de konvolüsyon yapılır).
- Gauss maskesinin boyutu σ'ya bağlıdır
  - σ büyüdükçe maske de büyütülmelidir; idealde ortalamanın iki yanında $\pm 3\sigma$ alınır. σ = 2 ve birer birim örneklemede en az 13 × 13 maske gerekir. Büyük σ daha geniş alanda ortalama alır, bulanıklık artar.
- σ'nın etkisini şekilden yorumlayabilmek
  - İki Gauss eğrisi karşılaştırıldığında hangisinin σ'sının büyük olduğu görülebilmelidir.

## Kısa Tekrar Notları

- Binary: 1 bit/piksel; gri: 8 bit (0-255); indeksli: renk haritası + 8 bit indeks; true color: 24 bit/piksel.
- Python'da indeks 0'dan, MATLAB'da 1'den başlar; ilk indeks satır, ikincisi sütun.
- Dilimleme: `[::2, ::2]` küçültme, `[::-1, ::-1]` ters çevirme, `[a:b, c:d]` kırpma.
- Anti-aliasing kapalı: mozaik/zikzak; açık: zikzak yok, hafif bulanıklık.
- JPEG kalitesi düştükçe dosya küçülür ve kayıp artar.
- $Y = 0.2126R + 0.7152G + 0.0722B$.
- $s = c\,r^{\gamma}$: $\gamma > 1$ koyu, $\gamma < 1$ aydınlık.
- Histogram eşitleme: $p(r_k) = n_k/MN$ → kümülatif toplam → $(L-1)$ ile çarp → yuvarla.
- Eşik düşük: over-segmentation; eşik yüksek: under-segmentation.
- Korelasyon: maske doğrudan; konvolüsyon: maske 180° çevrilir; simetrik maskede fark yok.
- Dolgusuz 3 × 3 konvolüsyon her kenardan bir piksel kaybettirir ($7\times6 \to 5\times4$).
- Ortalama maskesi $\frac{1}{9}$, ağırlıklı maske $\frac{1}{16}[1\,2\,1; 2\,4\,2; 1\,2\,1]$.
- Gauss: σ büyük → geniş, basık eğri, daha büyük maske, daha çok bulanıklık; maske $\pm 3\sigma$ kapsamalı.
- Medyan filtre: sıralama + medyan, kenar korur, tuz-biber gürültüsünde etkili.

## Detaylı Açıklamalar

- İndeksli renkli görüntü, renkleri bir tabloya taşıyarak yer kazanır. Görüntüde en sık kullanılan en fazla 256 renk seçilir, her birinin R, G, B bileşenleri 8'er bit olmak üzere 24 bitlik bir satırda tutulur. Görüntü verisinde her piksel için yalnız bu tablodaki satırın indeksi saklanır. İndeks 0-255 aralığında olduğu için 8 bitle kodlanır; böylece 24 bit/piksel yerine 8 bit/piksel kullanılır (ekrandan, 00:25:00). Gerçek renkli görüntüde ise renk haritası yoktur, her piksel 3 kanalda 24 bit taşır. JPEG dosyası açıldığında da pikseller 24 bit olarak ifade edilir, fakat saklanırken sıkıştırma uygulanmış ve renk bilgisi kaybedilmiştir.
- Görüntü matrisi ile çalışmada NumPy dilimleme işlemleri doğrudan kullanılır. `image[::-1, ::-1]` son satırdan ilk satıra ve son sütundan ilk sütuna ters adımla gider; görüntü hem baş aşağı hem sağ-sol çevrilmiş olur. 1024 × 1024 boyutlu gül görüntüsünde `image2[330:760, 330:760]` ifadesi tam ortadan 430 × 430 boyutlu bir bölge kırpar (ekrandan, 00:35:00). Bunlar basit egzersizlerdir; yeniden ölçekleme için hazır fonksiyonlar önerilir.
- Kanal ayrıştırmada `image[:,:,0]` kırmızı, `image[:,:,1]` yeşil, `image[:,:,2]` mavi bileşeni verir. Her kanal gri seviye görüntü gibi çizildiğinde, o kanaldaki değeri 255'e yakın pikseller beyaz görünür. Bu yüzden kırmızı kanalda beyaz görünen şekerler kırmızı, yeşil kanalda beyaz olanlar yeşil, mavi kanalda beyaz olanlar mavi şekerlerdir.
- Gama eğrileri 0-1 aralığına normalize edilmiş $r$ ile çizilir. Ortadaki $L/2$ giriş değeri $\gamma = 2.5$ eğrisiyle $L/4$'ün de altına, yani siyaha yakın bir değere taşınır; bu görüntüyü koyulaştırır. Aynı giriş $\gamma = 0.2$ eğrisiyle $L/2$'nin üstüne, beyaza yakın bir değere taşınır; bu görüntüyü aydınlatır (ekrandan, 01:00:00).
- Histogram eşitleme örneğinde 3 bitlik bir görüntünün sayıları $n_k$ = 790, 1023, 850, 656, 329, 245, 122, 81 ve oranları 0.19, 0.25, 0.21, 0.16, 0.08, 0.06, 0.03, 0.02'dir (ekrandan, 01:25:00). Kümülatif toplamlar 0.19, 0.44, 0.65, 0.81, 0.89, 0.95, 0.98, 1'dir. Bunlar $L-1 = 7$ ile çarpılınca 1.33, 3.08, 4.55, 5.67, 6.23, 6.65, 6.86, 7 bulunur ve yuvarlanarak 1, 3, 5, 6, 6, 7, 7, 7 elde edilir (ekrandan, 01:30:00; python ile kontrol edildi). Koyu tarafa yığılmış değerler aydınlık tarafa kaydırılmış olur. Bu işlem için yalnız $r_k$ ve $n_k$ sütunları yeterlidir: toplam piksel sayısı $n_k$'ların toplamından bulunur (burada 4096). 4 bitlik çıkış istenseydi 15 ile çarpılırdı.
- Elle konvolüsyon örneğinde 3 bit/piksel bir görüntü matrisi ve $\frac{1}{16}[1\,2\,1; 2\,4\,2; 1\,2\,1]$ maskesi kullanıldı (ekrandan, 02:00:00). Sol üstteki 3 × 3 pencere $[3\,2\,1; 2\,1\,0; 5\,4\,2]$ için çarpımlar $3+4+1+4+4+0+5+8+2 = 31$, sonuç $31/16 \approx 1.94$ olur ve çıktı matrisinin ilk gözüne yazılır. Sonra maske bir sütun kaydırılarak işlem tekrarlanır. Maske simetrik olduğu için çevirme sonucu değiştirmez.
- Gauss filtresinde σ, eğrinin ortalamadan ne kadar yayıldığını gösterir. $\pm 1\sigma$ alanın yaklaşık %68'ini kapsar. Maske Gauss fonksiyonundan örneklenerek oluşturulduğu için σ büyüdükçe maske boyutu da büyümelidir; aksi hâlde fonksiyonun yalnız tepe kısmı alınmış olur. σ = 2 için $\pm 3\sigma$ = 6 birim sağa ve sola gidilir, merkezle birlikte en az 13 × 13 maske gerekir.
- Ortalama filtresi kenar geçişlerini de yumuşatır. Medyan filtre ise sıralama yaptığı için tuz (beyaz) ve biber (siyah) gürültü değerlerini dizinin uçlarına iter, medyanı seçerek bunlardan kurtulur ve keskin kenarları korur. Para görüntüsü üzerinde disk boyutu 10 olan ortalama filtresi görüntüyü çok bulanıklaştırırken medyan filtrede bulanıklık belirgin değildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
