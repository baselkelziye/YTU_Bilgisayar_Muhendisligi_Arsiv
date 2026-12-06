# Ders 2 Genişletilmiş Notu: Kenar Bulma (Canny) ve Harris Köşe Bulucu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kenar Nedir, Neden Önemlidir?
- 2. Kenarı Türevle Bulmak ve Gürültü Sorunu
- 3. İyi Bir Kenar Bulucunun Ölçütleri
- 4. Canny Kenar Bulucu
- 5. Ara Konu: Interpolasyon
- 6. Histerezisli Eşikleme ve Canny Özeti
- 7. Yerel Özellikler ve İlgi Noktaları
- 8. Harris Köşe Bulucu: Fikir
- 9. Harris Köşe Bulucu: Matematik
- 10. İkinci Moment Matrisinin Yorumu
- 11. Köşe Yanıt Fonksiyonu ve Harris Algoritması
- 12. Değişmezlik ve Eşdeğişkenlik
- Örnek Sorular
- Dersin Toparlaması

## 1. Kenar Nedir, Neden Önemlidir?

Dersin ilk konusu kenar (edge) bulmadır. Amaç, imgedeki parlaklık (intensity) değerlerinde ani değişimlerin olduğu yerleri bulmaktır. Bilgisayarla görmede yaygın bir düşünceye göre bir imgedeki anlamsal (semantik) bilginin, yani orada ne olduğuna dair bilginin büyük kısmı kenarlarla kodlanır. Bu açıdan kenar bilgisi tek tek piksel değerlerinden daha değerlidir. Kenarlar nesne tanımada kullanılabildiği gibi sahnenin geometrisini çıkarmak gibi başka bilgileri elde etmek için de kullanılır.

Kenarların birkaç kaynağı vardır:

- Yüzey normalindeki ani değişim (ör. bir kutunun iki yüzünün birleştiği yer).
- Derinlikteki ani değişim: önde bir nesne, arkasında büyük bir derinlik farkı.
- Yüzey rengindeki değişim.
- Aydınlatmadaki değişim (gölgeler gibi).

Slayttaki örnekte bir binanın önündeki nöbetçi kulübesinin küçük bir bölgesi yakınlaştırılmıştır (ekrandan, 00:15:00). Yakından bakınca açık renkli duvarın, kulübenin kenarının ve koyu kapı boşluğunun birbirinden kenarlarla ayrıldığı görülür. Bu gözlemlerden şu tanım çıkar: bir kenar, imgenin parlaklık fonksiyonundaki hızlı bir değişimdir.

## 2. Kenarı Türevle Bulmak ve Gürültü Sorunu

### 2.1 Parlaklık profili ve türev

İmgenin bir satırı boyunca parlaklık değerleri çizildiğinde bir parlaklık profili elde edilir. Beyaz bir bölgede değer yüksektir; siyah bir şeride gelindiğinde değer birden düşer, şerit bitince birden yeniden yükselir. Böyle bir profilde iki kenar vardır.

Bu ani değişimler birinci türevle yakalanır. Türev, birim değişime karşılık gelen fonksiyon değeri değişimidir. Değişimin olmadığı yerlerde türev sıfırdır; dolayısıyla türevin sıfırdan çok uzak olduğu noktalar kenar olabilecek yerlerdir. Profilin türevi alındığında beyazdan siyaha geçişte (yüksekten alçağa) büyük negatif, siyahtan beyaza geçişte büyük pozitif türev görülür. İlk bakışta türevin mutlak değerine bir eşik koymak ya da türevin ekstremumlarını bulmak kenarları bulmak için yeterli görünür.

### 2.2 Gürültünün etkisi

Pratikte durum böyle değildir. Slayttaki örnekte imgenin tek bir satırı ele alınmış, parlaklık konumun fonksiyonu olarak çizilmiştir (ekrandan, 00:20:00). Üstteki $f(x)$ grafiği 0-2000 aralığında, 1000 civarında alçak değerden yüksek değere sıçrayan, üzerine biraz Gauss gürültüsü eklenmiş bir basamak sinyalidir. Alttaki $\frac{d}{dx}f(x)$ grafiği ise baştan sona yoğun biçimde iniş çıkış yapar; slaytta "Where is the edge?" diye sorulur. Normalde kenar 1000 civarındadır ama türev grafiğinde bu değişim göze çarpmaz. Sinyal gürültülüyse türevi çok daha gürültülü olur, çok sayıda ekstremum oluşur ve bunları kullanmak zorlaşır.

### 2.3 Çözüm: önce yumuşatma

Çözüm, türevden önce sinyali yumuşatmaktır. Gürültülü fonksiyon bir Gauss filtresiyle yumuşatılırsa aşırı titreşimler ortadan kalkar. Yumuşatılmış sinyalin türevi alındığında düz bölgelerde türev sıfıra yakın çıkar, asıl değişimin olduğu yerde belirgin bir tepe oluşur. Böylece temel yaklaşım şudur: yumuşatılmış imgenin türevinin ekstremumlarına bakmak.

### 2.4 Konvolüsyonun türev özelliği ve Gauss türevi filtresi

Burada iki işlem vardır: önce Gauss ile süzmek, sonra türev almak. Ancak türev de bir çekirdekle (kernel) konvolüsyon olarak hesaplanır. Konvolüsyonun türev özelliği (derivative theorem of convolution) şudur:

$$\frac{d}{dx}(f * g) = f * \frac{d}{dx} g$$

Yani Gauss çekirdeği önce türev çekirdeğiyle konvolüsyona sokulup tek bir çekirdek elde edilebilir ve imge yalnız bu çekirdekle süzülür. İki konvolüsyon yerine tek konvolüsyon yapılmış olur. Tek boyutlu Gauss'un türevi, bir tarafı pozitif bir tarafı negatif tepe yapan bir fonksiyondur. Bu filtreye Gauss türevi filtresi (Derivative of Gaussian) denir ve sinyale uygulandığında yumuşat-sonra-türev al işlemiyle aynı sonucu verir.

### 2.5 Yumuşatma ile konumlandırma arasındaki ödünleşim

Filtre ne kadar büyük tutulursa imge o kadar yumuşak olur, ama bu bir ödünleşimdir (trade-off): konumlandırma (localization) kaybedilir. Kenarların yeri belirsizleşir; tek bir kenar beklenen yerde neredeyse iki kenar oluşabilir. Slayttaki zebra örneğinde aynı imge 1, 3 ve 7 piksellik yumuşatmayla türevlenmiştir (ekrandan, 00:25:00). Slayttaki not şudur: yumuşatılmış türev gürültüyü giderir ama kenarı bulanıklaştırır; ayrıca kenarları farklı "ölçeklerde" bulur. Hocanın benzetmesiyle, yakından bakınca bazı kenarlar, biraz uzaktan bakınca başka kenarlar, daha uzaktan bakınca yine başka kenarlar görülür.

## 3. İyi Bir Kenar Bulucunun Ölçütleri

İyi bir kenar bulucu tasarlamak için şu ölçütler konur:

- İyi tespit (detection): gerçek kenarların hepsini bulmalı, gürültüden sahte kenar üretmemeli.
- İyi konumlandırma (localization): kenarı mümkün olduğunca doğru yerde vermeli.
- Tek yanıt: bir kenar için tek bir kenar noktası döndürmeli; geniş bir geçiş bölgesi için tek bir nokta vermeli.

Kenar tespitinde yararlanılabilecek ipuçları renk değişimleri, parlaklık değişimleri, doku değişimleri ve daha yüksek seviyeli bilgilerdir (ör. konturların sürekliliği ve kapanması).

## 4. Canny Kenar Bulucu

### 4.1 Tarihçe

Kenar bulucular arasında en bilineni Canny kenar bulucusudur. Orijinal makale J. Canny'nin 1986'da yayımlanan "A Computational Approach to Edge Detection" makalesidir. Canny bu çalışmada teorik olarak Gauss'un birinci türevinin, sinyal-gürültü oranı ile konumlandırmanın çarpımını en iyi biçimde optimize ettiğini (en iyiye çok yakın olduğunu) göstermiştir. Hoca, slaytların yetmediği yerlerde Canny kenar bulucunun Wikipedia sayfasındaki açıklamayı önerdi.

### 4.2 Gradyan büyüklüğü ve yönü

Orijinal imge, Gauss türevi filtresinin x yönlü ve y yönlü versiyonlarıyla ayrı ayrı süzülür; iki türev imgesi elde edilir. Bu iki türevin birleştirilmesi gerekir. Tek boyutta türev (derivative), birden fazla boyutta gradyan (gradient) denir. Her pikselde x yönündeki ve y yönündeki türev bir vektör oluşturur. Bu vektörün büyüklüğü alınınca her piksel için gradyan büyüklüğü (gradient magnitude) imgesi elde edilir:

$$\|\nabla I\| = \sqrt{I_x^2 + I_y^2}$$

Vektörün yönü de bulunabilir; buna gradyan yönü (gradient orientation) denir ve tanjantın tersiyle hesaplanır:

$$\theta = \arctan\left(\frac{I_y}{I_x}\right)$$

Böylece her pikselde bir büyüklük ve bir açı bilinir. Slaytta önce en düşük düzeyde bir eşik uygulanıp sonra yön alındığı, yönlerin renklerle gösterildiği bir imge vardır; Python için `numpy.arctan2(x,y)` yazılmıştır (ekrandan, 00:30:00).

> **Ders sonrası not:** NumPy'da fonksiyonun imzası `numpy.arctan2(y, x)` biçimindedir; ilk argüman y bileşeni (burada $I_y$), ikincisi x bileşenidir (burada $I_x$). Slayttaki argüman sırası ters yazılmıştır.

### 4.3 Maksimum olmayanın bastırılması (non-maximum suppression)

Canny'nin üçüncü adımı, her gradyan yönü için maksimum olmayan pikselleri bastırmaktır. Q pikselinde olduğumuzu ve bu pikselde gradyanın belli bir yönü gösterdiğini düşünelim. Gradyan yönünde bir piksel kadar ilerlenince varılan nokta (P) genellikle iki pikselin arasına düşer; buradaki gradyan değeri bu iki pikselin doğrusal interpolasyonuyla bulunur. Aynı şekilde gradyanın ters yönünde ilerlenince varılan nokta (R) için de interpolasyon yapılır. Q'daki gradyan büyüklüğü P'dekinden ve R'dekinden büyük değilse Q atılır: bu piksel gradyan yönünde bir maksimum değildir, o yönde P ya da R daha güçlü yanıt vermiştir. Bu kontrol her piksel için, o pikseldeki gradyan yönüne göre yapılır.

Amaç kenarın tek piksel genişliğinde, dar olmasıdır. Non-maximum suppression uygulandıktan sonra kalın kenar şeritleri tek piksel genişliğinde ince çizgilere dönüşür.

## 5. Ara Konu: Interpolasyon

### 5.1 Interpolasyon seçenekleri

Non-maximum suppression'da kullanılan interpolasyon için slaytta bir ara bölüm vardır (ekrandan, 00:35:00). MATLAB'da `imx2 = imresize(im, 2, interpolation_type)`, Python'da OpenCV ile `cv2.resize(img, None, fx=2, fy=2, interpolation=cv2.INTER_(TYPE))` kullanılır; interpolasyon tipi `cv2.INTER_...` sabitleriyle seçilir.

- En yakın komşu ("nearest", `INTER_NEAREST`): bulunacak noktanın en yakınındaki dört bilinen değerden en yakın olanı kopyalanır. Böylece her bilinen pikselin çevresindeki kare bir alan o pikselin değerini alır. Çok hızlıdır ama bloklu kenarlar üretir.
- Bilineer ("bilinear", `INTER_LINEAR`): noktanın içinde bulunduğu en yakın dört bilinen pikselin ağırlıklı ortalaması alınır. Hızlıdır ve makul sonuç verir.
- Bikübik ("bicubic", varsayılan, `INTER_CUBIC`): daha geniş bir alanda (4×4, yani 16 komşu) doğrusal olmayan yumuşatma yapar. Görsel olarak daha güzel sonuç verir ama daha yavaştır ve negatif piksel değerleri üretebilir.

### 5.2 Bilineer interpolasyon

Slayttaki Wikipedia örneğinde $Q_{11}, Q_{12}, Q_{21}, Q_{22}$ kırmızı noktalarında fonksiyon değerleri (parlaklık ya da gradyan gibi hangi fonksiyon interpolasyona sokulacaksa) bilinir; yeşil $P$ noktasındaki değer bulunmak istenir (ekrandan, 00:40:00). Fikir, önce x yönünde, sonra y yönünde doğrusal interpolasyon yapmaktır. Üstteki iki kırmızı nokta arasında x yönünde interpolasyonla mavi $R_2$, alttaki iki kırmızı nokta arasında $R_1$ bulunur. Sonra iki mavi nokta arasında, uzaklıklara bağlı olarak y yönünde interpolasyon yapılarak $P$'deki değer elde edilir.

Bilinen noktalar birim kare üzerindeyse, yani koordinatlar $(0,0), (0,1), (1,0), (1,1)$ ise, şu matris biçimi doğrudan kullanılabilir (ekrandan, 00:40:00):

$$f(x,y) \approx \begin{bmatrix}1-x & x\end{bmatrix}\begin{bmatrix}f(0,0) & f(0,1)\\ f(1,0) & f(1,1)\end{bmatrix}\begin{bmatrix}1-y\\ y\end{bmatrix}$$

Hoca, imge işlemede komşu pikseller arasındaki uzaklığın 1 kabul edildiğini, dolayısıyla uygun koordinat seçimiyle bu biçimin pratikte de kullanılabileceğini belirtti.

Slayttaki sayısal örnek ve adım adım çözümü Örnek Sorular bölümündedir.

## 6. Histerezisli Eşikleme ve Canny Özeti

### 6.1 Histerezisli eşikleme

Canny'nin son adımı histerezisli eşiklemedir (hysteresis thresholding). Bu işlem non-maximum suppression'dan sonra yapılır. Normalde gradyan büyüklüğüne tek bir eşik uygulanır ve üstündekiler kenar sayılır. Bundan önce mutlak değer alınır, çünkü negatif yöndeki büyük değerler de iyi kenardır.

Canny ise iki eşik kullanır (ekrandan, 00:45:00: "Threshold at low/high levels to get weak/strong edge pixels"):

- Düşük eşiğin altındaki pikseller doğrudan atılır.
- Yüksek eşiğin üstündeki pikseller güçlü kenardır (strong edge) ve kesin kabul edilir.
- İki eşik arasındakiler zayıf kenardır (weak edge).

Sorun zayıf kenarlardır: Canny bunların bir kısmının işe yaradığını, bir kısmının yaramadığını gözlemlemiştir. Örneğin yüz gibi dokulu bölgelerde kurtulmak istenen bir sürü kenar oluşur. Çözüm: güçlü kenar piksellerinden başlayıp piksel piksel yürümek, güçlü kenarlardan devam eden zayıf kenarları kabul etmek, hiçbir güçlü kenara bağlı olmayan zayıf kenarları atmaktır (slaytta: "Do connected components, starting from strong edge pixels"). Bir eğrinin bir kısmı güçlü ise o eğrideki zayıf kenarlar da kabul edilir. Sonuçta yüzdeki önemsiz zayıf kenarlar atılırken önemli konturlardaki zayıf kısımlar kalır ve daha temiz bir kenar haritası elde edilir.

### 6.2 Canny özeti ve $\sigma$ parametresi

Canny kenar bulucu özetle:

1. İmgeyi Gauss türevi filtresiyle x ve y yönlerinde süzerek türevleri alır.
2. Gradyan büyüklüğünü ve yönünü bulur.
3. Interpolasyon yardımıyla non-maximum suppression uygular.
4. İki eşikli histerezis uygular: yüksek eşiğin üstündeki değerlerden başlar, onlara bağlı zayıf kenarları kabul eder, diğerlerini atar.

Bu dedektör MATLAB'da ve OpenCV'de hazır gelir. Dedektörün temel ayarı $\sigma$'dır. Hoca öğrencilere $\sigma$'nın neyin sigması olduğunu sordu: Gauss türevi filtresindeki Gauss'un standart sapmasıdır. Hocanın anlatımına göre $\sigma$ değiştirilerek kenarların "kuvveti" ayarlanır: küçük $\sigma$'da daha zayıf kenarlar da kabul edilirken büyük $\sigma$'da daha güçlü kenarlar alınır.

> **Ek bilgi (derste anlatılmadı):** $\sigma$ esasen kenarların bulunduğu ölçeği belirler. Küçük $\sigma$ ince ayrıntıları ve keskin kenarları korur ama gürültüye daha duyarlıdır; büyük $\sigma$ gürültüyü ve ince dokuyu bastırarak yalnız büyük ölçekli belirgin kenarları bırakır, karşılığında kenar konumu daha az kesinleşir.

## 7. Yerel Özellikler ve İlgi Noktaları

### 7.1 Global özelliklerin sorunu

Asıl amaç nesneleri tanımaktır. Kenarlar yararlıdır ama global bir özelliktir. Global özelliklerle nesne tanımaya çalışmak büyük sorunlar doğurur. En büyüğü örtüşme (occlusion) sorunudur. Ayrıca aynı nesnenin farklı konfigürasyonları tanınamaz: kollarını açmış bir insan ile kollarını indirmiş bir insanı birbiriyle eşleştirmek çok zordur. Bu yüzden araştırmacılar önce yerel özellikler bulmaya, sonra yerel özelliklerden nesneleri tanımaya yöneldi. Bu derste ilgi noktaları (interest points) ve köşeler, sonraki bölümlerde ilgi bölgeleri ve özellikleri işlenecektir.

### 7.2 Karşılık (correspondence)

Karşılık, farklı imgelerde birbirine denk gelen şeylerin bulunmasıdır. Slayttaki iki "STOP" levhası örneğinde "TO" harflerini içeren bölgeler birbirine çok benzer; buradan iki levhanın aynı ya da çok benzer nesneler olduğu çıkarılabilir. Bu fikirle bölgeler ve kenarlar eşleştirilerek iki imgeyi ilişkilendiren temel matris (fundamental matrix) kestirimi ya da hareketten yapı (structure from motion) gibi yöntemler geliştirilebilir. Temel fikir, farklı imgelerde karşılık gelen yerel özellikleri (küçük bir alandaki özellikleri) bulup eşleştirmektir. Hoca bu fikrin sinir ağları yaygınlaşmadan önce doğrudan kullanıldığını, derin öğrenme yöntemlerinin de aynı fikri katmanlara yerleştirerek kullandığını belirtti.

### 7.3 Özellik noktaları ve uygulamaları

Farklı imgelerde aynı fiziksel noktaya karşılık gelen noktalara özellik noktası (feature point) denir; örneğin bir heykelin aynı noktası iki fotoğrafta görülür. Literatürde ilgi noktası (interest point), anahtar nokta (keypoint) ya da kısaca özellik (feature) adlarıyla da geçer. Uygulamaları (ekrandan, 00:55:00):

- İmge hizalama (image alignment)
- 3B geri çatma (3D reconstruction)
- Hareket takibi (motion tracking)
- Robot navigasyonu
- İndeksleme ve veritabanından geri getirme
- Nesne tanıma

Bu bölüm slaytlarda "Interest Points and Corners" başlığıyla gelir; kaynak olarak Szeliski'nin kitabının 4.1. bölümü önerilir (ekrandan, 00:50:00).

### 7.4 Hangi noktayı seçerdiniz?

Hoca şu düşünce deneyini yaptı: Orijinal bir resimde bir noktaya tıklayıp onu seçiyorsunuz. Sonra resim biraz döndürülüyor, afin dönüşüme sokuluyor, yukarıdan aşağıdan basılıyor, bakış açısı değiştiriliyor; manzara aynı ama resim değişmiş. Seçtiğiniz noktayı yeniden bulmanız isteniyor. Hangi noktayı seçerdiniz? Cevap büyük olasılıkla köşelerdir. Bir kenar üzerinde aynı yeri yeniden bulmak çok zordur ama bir köşe hemen bulunur; bir kenarın ucu da köşe gibi düşünülebilir. Resim bozulduğunda kolayca yeniden bulunabilen bu noktalara ilgi noktaları (bölgeleri) denir.

### 7.5 Genel akış

İlgi noktaları şöyle kullanılır: birinci resimde önemli ilgi noktaları bulunur, ikinci resimde de bulunur. Her ilgi noktası çevresinde bir alan belirlenir ve bu alandan özellikler çıkarılır. Sonra özellikler eşleştirilir: bu alan şuradaki alana yeterince yakın mı? Böylece iki imgedeki benzer bölgeler bulunur; ardından resimler birleştirilebilir, aynı nesneler bulunabilir, takip yapılabilir.

İlgi noktalarından istenen, tekrar tekrar bulunabilmeleri (repeatable) ve ayırt edici (distinctive) olmalarıdır. Değişmez yerel özellikler (invariant local features) yaklaşımında imge içeriği yerel özellik koordinatlarına dönüştürülür; bu koordinatlar öteleme, döndürme, ölçekleme ve bazı diğer bozulmalara dayanıklıdır. Bölgeler bu koordinatlara getirildikten sonra eşleştirilir; örneğin bir kamyon başka bir resimde bulunabilir.

Bir başka örnek panorama birleştirmedir (panorama stitching): aynı manzaranın kısmen örtüşen iki imgesinden daha geniş bir görüntü elde etmek. İlgi noktaları bulunur, çevrelerinden özellikler çıkarılır, birbirine en yakın özelliklerin aynı nokta olduğu varsayımıyla eşleştirilir ve imgeler birleştirilir.

Ana işlemler üç adımdır:

1. Tespit (detection): ilgi noktalarını bulmak.
2. Tanımlama (description): her noktanın çevresini bir tanımlayıcıyla betimlemek.
3. Eşleştirme (matching): tanımlayıcıları eşleştirmek.

Bu derste birinci adım işlendi; tanımlama ve eşleştirme sonraki derslere bırakıldı.

### 7.6 İyi bir özelliğin nitelikleri

- Tekrarlanabilirlik (repeatability): aynı özellik, geometrik ve fotometrik dönüşümlere rağmen farklı imgelerde bulunabilmelidir. Slayttaki örnekte bir imgede bulunan noktaların çoğu diğer imgede bulunamamıştır; yeterince eşleşen nokta olmadığı için hiçbir şey yapılamaz. Ayrıca nokta bulma işlemi her imgede diğer imgelerden bağımsız olarak çalıştırılabilmelidir.
- Ayırt edicilik (distinctiveness, saliency): hangi noktanın hangisiyle eşleştiği güvenilir biçimde belirlenebilmelidir (ekrandan, 01:05:00). Slayttaki dağ örneğinde soldaki bir nokta sağdaki birkaç adayla eşleşebilecek gibidir; nokta kendisine benzemeli, diğerlerinden farklı olmalıdır.
- Kompaktlık ve verimlilik: 1000×1000 bir imgede bir milyon piksel vardır; işlemin hızlı olması için çok daha az sayıda nokta olmalıdır.
- Yerellik (locality): özellik yeterince küçük bir alanı kaplamalıdır; böylece örtüşmeye ve özelliklerin birbirine karışmasına dayanıklı olur.

Birçok nokta bulucu vardır: Hessian, Harris, Laplacian, DoG. Hoca slaytlardaki listenin 2004 itibarıyla güncel olduğunu, daha yeni bulucular bulunabileceğini ama birçoğunun temel olan Harris bulucusuna dayandığını, bu yüzden Harris'in işleneceğini söyledi.

## 8. Harris Köşe Bulucu: Fikir

Harris bulucusu bir köşe bulucusudur. Temel fikir, noktanın küçük bir pencereye bakılarak kolayca tanınabilmesidir: pencere herhangi bir yöne kaydırıldığında imge parlaklığında büyük bir değişim olmalıdır.

- Düz bölge: pencere hangi yöne kaydırılırsa kaydırılsın büyük parlaklık değişimi olmaz.
- Kenar: pencere kenara dik yönde hareket ettirilirse büyük yanıt gelir, kenar boyunca hareket ettirilirse büyük değişim olmaz.
- Köşe: pencere hangi yöne hareket ettirilirse ettirilsin büyük yanıt alınır.

Bu mantığı kullanan yöntem C. Harris ve M. Stephens'ın "A Combined Corner and Edge Detector" makalesidir (Proceedings of the 4th Alvey Vision Conference, s. 147-151, 1988) (ekrandan, 01:10:00 ve 02:05:00). Ana özellik: bir köşenin çevresindeki bölgede imge gradyanının iki ya da daha fazla baskın yönü vardır. Canny'de kullanılan türev fikri burada da kullanılır. Bu yöntemle elde edilen köşeler tekrarlanabilir ve ayırt edicidir.

## 9. Harris Köşe Bulucu: Matematik

### 9.1 Pencere kaydırmasıyla değişim: $E(u,v)$

İmge $I(x,y)$ fonksiyonudur. $w(x,y)$ penceresi $[u,v]$ kadar kaydırıldığında görünümdeki değişim şöyle tanımlanır (ekrandan, 01:25:00):

$$E(u,v) = \sum_{x,y} w(x,y)\,\big[I(x+u, y+v) - I(x,y)\big]^2$$

Örneğin pencere bir birim yukarı ve bir birim sağa kaydırılırsa $E(1,1)$ hesaplanır; $E(0,0)$ hiç kaydırma olmayan durumdur. Kaydırılmış penceredeki ve orijinal penceredeki karşılıklı imge değerleri çıkarılır, farkın karesi alınır ve toplanır. $I(x+u,y+v)$ kaydırılmış parlaklık, $I(x,y)$ orijinal parlaklıktır. $w$ pencere fonksiyonudur: kutu çekirdek gibi düşünülürse pencere içindeki değerler 1, dışındakiler 0 olur ve $w$ ile çarpma pencere dışındaki değerleri hesaptan çıkarır. Teorik olarak pencere fonksiyonu her yönde sonsuza uzanabilir, pratikte sıfır olmadığı yerler hesaba katılır. Pencere olarak Gauss da (ya da onun bir yaklaşımı) kullanılabilir. Farklı $(u,v)$ değerleri için hesap yapılınca her piksel için bir $E(u,v)$ yüzeyi elde edilir.

Slayttaki gösterimde imgenin bir bölgesi üzerinde kırmızı bir pencere ve bu pencere için hesaplanmış $E(u,v)$ haritası vardır (ekrandan, 01:25:00 ve 01:30:00). Amaç, bu fonksiyonun küçük kaydırmalarda nasıl davrandığını anlamaktır: köşelerde $E$ küçük $(u,v)$ değerlerinde bile yüksek olmalıdır.

### 9.2 Doğrudan hesaplamanın maliyeti

$E(u,v)$'yi her piksel ve her kaydırma için tek tek hesaplamak tam değeri verir ama çok yavaştır: karmaşıklık pencere boyutunun karesi × kaydırma aralığının karesi × imge boyutunun karesi mertebesindedir. Slayttaki örnekte 11×11 pencere, 11×11 kaydırma aralığı ve 600×600 imge için:

- Piksel başına: $11^2 \cdot 11^2 = 14.641$ işlem ("14 bin").
- Toplam: $14.641 \cdot 600^2 = 5.270.760.000 \approx 5{,}3$ milyar işlem ("5 milyar") (python ile doğrulandı).

Modern imgeler bundan çok daha büyüktür. Bu yüzden Taylor serisine dayanan bir yaklaşım kullanılır.

### 9.3 Hatırlatma: Taylor serisi

Bir $f$ fonksiyonunun $a$ noktasındaki değeri ve türevleri biliniyorsa, $a$'ya yakın bir $x$ noktasındaki değeri şöyle tahmin edilebilir (ekrandan, 01:35:00):

$$f(x) \approx f(a) + \frac{f'(a)}{1!}(x-a) + \frac{f''(a)}{2!}(x-a)^2 + \frac{f'''(a)}{3!}(x-a)^3 + \cdots$$

Ne kadar çok terim alınırsa yaklaşım o kadar doğru olur ve $x$ $a$'dan o kadar uzak alınabilir; ama maliyet de artar. Az terimle $x$'in $a$'ya çok yakın olması gerekir. Slayttaki animasyonda $f(x)=e^x$ fonksiyonu $0$ çevresinde yaklaşılır; mavi gerçek fonksiyon, kırmızı yaklaşımdır. $n=0$ yalnız $f(0)$ değerini, $n=1$ birinci türevi, $n=2$ ikinci türevi de kullanır. $e^0 = 1$ bilinirken $e^{1{,}1}$ gibi bir değer bu açılımla tahmin edilebilir.

### 9.4 $E(u,v)$'nin ikinci derece Taylor açılımı

Taylor açılımı birden fazla boyutta da yazılabilir. "Second order", ikinci türevlere kadar kullanmak demektir. $E(u,v)$'nin $(0,0)$ (sıfır kaydırma) çevresindeki yerel ikinci derece yaklaşımı (ekrandan, 01:40:00):

$$E(u,v) \approx E(0,0) + \begin{bmatrix}u & v\end{bmatrix}\begin{bmatrix}E_u(0,0)\\ E_v(0,0)\end{bmatrix} + \frac{1}{2}\begin{bmatrix}u & v\end{bmatrix}\begin{bmatrix}E_{uu}(0,0) & E_{uv}(0,0)\\ E_{uv}(0,0) & E_{vv}(0,0)\end{bmatrix}\begin{bmatrix}u\\ v\end{bmatrix}$$

Tek boyutlu açılımla karşılaştırınca: ilk terim orijinal fonksiyon değeridir. Birinci türevin yerini gradyan alır: bir bileşeni $u$ yönünde, diğeri $v$ yönünde türevdir. $(x-a)$'nın yerini $[u\ v]$ alır, çünkü $u$ ve $v$ zaten değişim miktarlarıdır. Bu çarpım tek bir sayı verir ama x ve y yönlerine bağlı iki terimin toplamıdır. İkinci türev terimi için x yönündeki türevin bir kez daha x yönünde türevi alınarak $E_{uu}$, y yönünde türevi alınarak $E_{uv}$, y yönündeki türevin y yönünde türevi alınarak $E_{vv}$ elde edilir. $E_{uv}$ ile $E_{vu}$ aynıdır; türev alma sırası fark etmez, matris simetriktir. $\frac{1}{2}$ çarpanı $2!$'den gelir.

### 9.5 Hangi terimler kalır?

- $E(0,0)$ her zaman sıfırdır: kaydırma yoksa imge kendisinden çıkarılır, farkların hepsi sıfırdır.
- Birinci türevler de sıfırdır. Hoca bunun nedenini derste slayttaki açılımdan çıkardı (ekrandan, 01:45:00):

$$E_u(u,v) = \sum_{x,y} 2w(x,y)\big[I(x+u,y+v) - I(x,y)\big]\,I_x(x+u,y+v)$$

$u=v=0$'da köşeli parantez içindeki fark sıfır olduğundan bütün toplam sıfırdır; $E_v$ için de aynısı geçerlidir.

- İkinci türevler:

$$E_{uu}(u,v) = \sum_{x,y} 2w(x,y)\,I_x(x+u,y+v)\,I_x(x+u,y+v) + \sum_{x,y} 2w(x,y)\big[I(x+u,y+v) - I(x,y)\big]\,I_{xx}(x+u,y+v)$$

$$E_{uv}(u,v) = \sum_{x,y} 2w(x,y)\,I_y(x+u,y+v)\,I_x(x+u,y+v) + \sum_{x,y} 2w(x,y)\big[I(x+u,y+v) - I(x,y)\big]\,I_{xy}(x+u,y+v)$$

$(0,0)$'da ikinci toplamlardaki fark yine sıfırdır; yalnız ilk toplamlar kalır. Geriye pencere fonksiyonu, orijinal imgenin x yönündeki türevi $I_x$, y yönündeki türevi $I_y$ ve bir 2 çarpanı kalır:

$$E_{uu}(0,0) = \sum 2w\,I_x^2,\quad E_{vv}(0,0) = \sum 2w\,I_y^2,\quad E_{uv}(0,0) = \sum 2w\,I_xI_y$$

Açılımdaki $\frac{1}{2}$ bu 2'leri götürür.

### 9.6 İkinci moment matrisi

Sonuçta ikinci derece yaklaşım bir $M$ matrisiyle yazılır:

$$E(u,v) \approx \begin{bmatrix}u & v\end{bmatrix} M \begin{bmatrix}u\\ v\end{bmatrix}, \qquad M = \sum_{x,y} w(x,y)\begin{bmatrix}I_x I_x & I_x I_y\\ I_x I_y & I_y I_y\end{bmatrix}$$

$M$'ye ikinci moment matrisi (second moment matrix) denir; bir noktanın komşuluğunda ortalaması alınmış 2×2 imge türevleri matrisidir (ekrandan, 01:50:00). Elemanları o pikseldeki x yönlü türevin karesi, y yönlü türevin karesi ve iki türevin çarpımıdır; bunlar pencere fonksiyonuyla ağırlıklandırılıp toplanır. Pencere fonksiyonu, komşuluktaki her pikselin ne ağırlıkla hesaba katıldığını belirler. Toplam, Gauss pencere fonksiyonuyla süzme olarak dışarı alınabilir; aynı şey imge gradyanının kendi transpozuyla çarpımının toplamı olarak da yazılabilir.

Gösterim (ekrandan, 01:50:00): $I_x \Leftrightarrow \frac{\partial I}{\partial x}$, $I_y \Leftrightarrow \frac{\partial I}{\partial y}$, $I_xI_y \Leftrightarrow \frac{\partial I}{\partial x}\frac{\partial I}{\partial y}$. Slayttaki basit şekiller imgesinde $I_x$, $I_y$ ve $I_xI_y$ imgeleri gösterilir: $I_x$ dikey kenarlarda, $I_y$ yatay kenarlarda, $I_xI_y$ ise çapraz kenarlarda belirgindir. Hoca, alt simgeyle yazılan $I_x$'in İngilizce makalelerde yaygın, kolaylık sağlayan bir gösterim olduğunu belirtti.

## 10. İkinci Moment Matrisinin Yorumu

### 10.1 Elips olarak yorum

$[u\ v]\,M\,[u\ v]^T = \text{sabit}$ eşitliği kurulursa bu bir elips denklemidir (ekrandan, 01:55:00). Sabite farklı değerler (0, 1, 2, 10...) verildikçe farklı elipsler elde edilir. $M$ köşegenleştirilebilir:

$$M = R^{-1}\begin{bmatrix}\lambda_1 & 0\\ 0 & \lambda_2\end{bmatrix} R$$

Bu özdeğer ayrışımıdır: matrisin iki özdeğeri bulunup köşegene yazılır, diğer elemanlar sıfırdır; $R$ ve $R^{-1}$ ile çarpılınca orijinal $M$ geri elde edilir. Elipsin eksen uzunluklarını özdeğerler, yönelimini $R$ belirler. Slayttaki şekilde en hızlı değişim yönündeki (kısa) eksen $(\lambda_{max})^{-1/2}$, en yavaş değişim yönündeki (uzun) eksen $(\lambda_{min})^{-1/2}$ uzunluğundadır. Elipsin kısa olduğu yönde değişim hızlıdır ve orada özdeğer büyüktür; uzun eksen yönünde değişim yavaştır, özdeğer küçüktür. Özvektör yönü, özdeğer ise o yöndeki değişimin miktarını gösterir.

> **Ders sonrası not:** Hoca eksen uzunluğunu "1 bölü özdeğerin karesi" diye okudu; slayttaki $(\lambda)^{-1/2}$ ifadesi 1 bölü özdeğerin kareköküdür.

İkinci moment matrisleri her piksel için elips olarak çizdirilebilir; elips o pikselin komşuluğunun "şeklini" gösterir ve ilgi noktalarının yerini göstermek için kullanılabilir.

Bu sırada hoca öğrencilere özdeğer ve özvektörü duyup duymadıklarını sordu ve şunu vurguladı:

> **Hocanın vurgusu:** Özdeğer (eigenvalue) ve özvektör (eigenvector) kavramlarını ve özdeğer ayrışımını (eigenvalue decomposition) bilmiyorsanız mutlaka öğrenin; bir matris özdeğer ayrışımıyla özdeğerlerine ve özvektörlerine ayrılabilir, her özdeğere karşılık gelen bir özvektör vardır.

> **Ek bilgi (derste anlatılmadı):** $M$ simetrik ve yarı-pozitif tanımlı bir matris olduğu için özdeğerleri gerçek ve negatif olmayan sayılardır; özvektörleri birbirine diktir. Bu yüzden $R$ bir döndürme matrisidir ve $R^{-1} = R^T$ olur.

### 10.2 Özdeğerlerle piksel sınıflandırması

Harris, özdeğerlerin büyüklüğüne göre pikselleri sınıflandırır (ekrandan, 02:00:00):

- $\lambda_1$ ve $\lambda_2$ ikisi de küçükse $E$ her yönde neredeyse sabittir: düz bölge (flat region); ne köşe ne kenar vardır.
- Biri küçük, diğeri çok büyükse ($\lambda_1 \gg \lambda_2$ ya da $\lambda_2 \gg \lambda_1$): kenar (dikey ya da yatay).
- İkisi de büyük ve birbirine yakınsa ($\lambda_1 \sim \lambda_2$): $E$ her yönde artar, köşe.

## 11. Köşe Yanıt Fonksiyonu ve Harris Algoritması

### 11.1 Köşe yanıt fonksiyonu

Özdeğer hesabı biraz pahalıdır ve her piksel için yapılması gerekir. Bu yüzden Harris benzer bilgiyi veren bir köşe yanıt fonksiyonu (corner response function) tanımlar:

$$R = \det(M) - \alpha\,\mathrm{trace}(M)^2 = \lambda_1\lambda_2 - \alpha(\lambda_1 + \lambda_2)^2$$

Bir matrisin determinantı özdeğerlerinin çarpımına, izi (trace, ana köşegendeki elemanların toplamı) özdeğerlerinin toplamına eşittir. Toplamın karesi bir $\alpha$ katsayısıyla çarpılıp çarpımdan çıkarılınca, özdeğerlerin büyük ve birbirine yakın olduğu durumlarda pozitif değerler elde edilir. 2×2 matriste determinant ve iz çok ucuz hesaplanır. $\alpha$ deneysel bir sabittir; $0{,}04$ ile $0{,}06$ arasında alınır.

- $|R|$ küçükse: düz bölge.
- $R$ negatifse: kenar.
- $R$ pozitif ve büyükse: köşe.

Derste hoca izin tanımını öğrencilere sordu ("Trace neydi?") ve ana köşegendeki değerlerin toplamı olduğunu hatırlattı.

### 11.2 Harris köşe bulucu algoritması

Slayttaki özet (ekrandan, 02:05:00):

1. Her imge penceresi için $M$ matrisini hesaplayıp köşelik (cornerness) skorunu bulmak.
2. Çevresindeki pencere büyük köşe yanıtı veren noktaları bulmak ($R$ > eşik). Küçük $R$ değerli pikseller köşe olamaz.
3. Yerel maksimumları almak, yani non-maximum suppression: birbirine bitişik birkaç büyük yanıt olabilir; bir pikselin yanıtı sekiz komşusununkinden büyük değilse alınmaz. Böylece bitişik noktalar engellenir.

Pratikte adımlar şöyledir:

1. Orijinal imgenin x yönünde türevi alınarak $I_x$, y yönünde türevi alınarak $I_y$ türev imgeleri elde edilir.
2. $I_x^2$, $I_y^2$ ve $I_xI_y$ imgeleri hesaplanır (4 çarpımdan ikisi aynı olduğu için 3 imge).
3. Bu imgeler Gauss ile süzülür; bu, pencere fonksiyonunun uygulanmasıdır.
4. Her pikselde bu üç imgenin değerleriyle $M$ oluşturulur; özdeğerler bulunmaz, determinant ve iz hesaplanır:

$$\det(M) = S_{xx}S_{yy} - S_{xy}^2, \qquad \mathrm{trace}(M) = S_{xx} + S_{yy}$$

(burada $S_{xx}, S_{yy}, S_{xy}$, Gauss ile süzülmüş $I_x^2, I_y^2, I_xI_y$ imgeleridir). Böylece $R$ resmi, imgeler arasında birkaç çarpma ve çıkarma işlemiyle hızla elde edilir.

5. Eşikleme yapılır: küçük değerler sıfırlanır, pozitif büyük değerler kalır.
6. Non-maximum suppression ile her bölgeden tek, birbirine bitişik olmayan köşe pikselleri elde edilir.

> **Ders sonrası not:** Hoca pratik adımları özetlerken "alfa değerimiz 0,4" dedi; aynı derste verdiği aralık $0{,}04$-$0{,}06$ olduğu için büyük olasılıkla $0{,}04$ kastedilmiştir.

### 11.3 Oyuncak inek örneği

Slaytta aynı oyuncak ineğin farklı bir açıdan, farklı ışıklandırma ve kontrastla, hafif döndürülmüş ve bakış açısı değişmiş iki resmi üzerinde Harris köşeleri gösterilir (ekrandan, 02:10:00). Köşeler büyük ölçüde aynı yerlerde çıkar: burundaki köşe iki resimde de vardır, gözdeki iki köşe de iki resimde de vardır. Harris bulucuyu yararlı kılan budur.

## 12. Değişmezlik ve Eşdeğişkenlik

### 12.1 Tanımlar

- Değişmezlik (invariance): imge dönüştürüldüğünde köşe yerleri değişmez, hâlâ aynı yerde çıkar.
- Eşdeğişkenlik (covariance): aynı imgenin iki farklı biçimde dönüştürülmüş versiyonunda köşeler de buna uygun biçimde yer değiştirir; yani karşılık gelen yerlerde bulunur.

Fotometrik dönüşümlere (kontrastın değişmesi, ışığın farklı açıdan gelmesi) göre değişmezlik, geometrik dönüşümlere (döndürme, ölçekleme, öteleme) göre eşdeğişkenlik istenir.

### 12.2 Afin parlaklık değişimi

Afin parlaklık değişiminde $I \to aI + b$ olur. Hoca, $R$ fonksiyonunun bu tür parlaklık değişimlerinde aynı köşeleri büyük ölçüde yine bulduğunu, ama eşik kullanıldığı için parlaklık azalınca bazı köşelerin kaybolabildiğini, artınca daha fazla köşe bulunabildiğini anlattı. Yani imgenin genel parlaklığı önemlidir; bu yüzden Harris uygulamadan önce imge parlaklığını standart hale getirmek (normalize etmek) mantıklı olabilir. Sonuç: Harris afin parlaklık değişimine kısmen (nispeten) değişmezdir.

> **Ek bilgi (derste anlatılmadı):** Yalnız türevler kullanıldığı için $b$ (sabit kayma) $I_x$ ve $I_y$'yi değiştirmez; $a$ ile çarpma ise türevleri $a$ katına, $M$'yi ve dolayısıyla $R$'yi $a^2$ ve $a^4$ mertebesinde ölçekler. Eşik sabit kaldığında bu ölçekleme, eşiğe yakın noktaların kazanılmasına ya da kaybedilmesine yol açar.

### 12.3 Öteleme ve döndürme

- Öteleme: türevler ve pencere fonksiyonu kaydırmaya değişmezdir (shift-invariant); bu yüzden köşe yeri ötelemeye göre eşdeğişkendir (ekrandan, 02:15:00).
- Döndürme: imge döndürüldüğünde ikinci moment elipsi döner ama şekli (özdeğerleri) aynı kalır; köşe yeri döndürmeye göre eşdeğişkendir.

### 12.4 Ölçekleme

Ölçekleme, imgeye yakınlaştırarak (zoom in) ya da uzaklaştırarak (zoom out) farklı ölçeklerde bakmaktır. Küçük bir pencerede köşe olarak görünen bir yapı yakınlaştırıldığında büyük bir alana yayılır ve küçük pencerelerin her birinde kenar gibi görünür. Uzaktan bakılan bulanık bir imgede ise köşe olmayabilir. Dolayısıyla köşe yeri ölçeklemeye göre eşdeğişken değildir; bunun çözümüne sonraki derslerde bakılacaktır.

> **Hocanın vurgusu:** Harris köşe bulucu öteleme ve döndürmeye göre eşdeğişken, ışık değişimlerine göre nispeten değişmezdir; ama ölçeklemeye göre eşdeğişken değildir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): Sütun 14 ve 15, satır 20 ve 21'deki piksel değerleri $(20,14)=91$, $(20,15)=210$, $(21,14)=162$, $(21,15)=95$ olarak veriliyor. Bilineer interpolasyonla satır 20,2, sütun 14,5'teki değeri bulun.

> **Çözüm (derste verilmedi):** Hoca slaytta bu sayısal örneğin bulunduğunu gösterdi ama çözmedi. Önce sütun (x) yönünde, sütun 14,5'te interpolasyon: satır 20 için $91 + 0{,}5\cdot(210-91) = 150{,}5$; satır 21 için $162 + 0{,}5\cdot(95-162) = 128{,}5$ (ekrandaki ara değerlerle aynı). Sonra satır (y) yönünde, satır 20,2'de: $150{,}5 + 0{,}2\cdot(128{,}5 - 150{,}5) = 150{,}5 - 4{,}4 = 146{,}1$. Sonuç: $146{,}1$ (python ile doğrulandı). Karede bu nokta için 139,5 okunuyor; bu değer 150,5 ile 128,5'in tam ortalamasıdır ve satır 20,5'e karşılık gelir, yani satır 20,2 için doğru değer 146,1'dir. <!-- BELİRSİZ: karedeki değer çözünürlük nedeniyle 139,5 olarak okundu -->

**Soru 2** (derste sözlü, 00:47:42): Canny kenar bulucudaki $\sigma$ neyin sigmasıdır?

**Cevap:** Gauss türevi filtresindeki Gauss'un standart sapmasıdır. Hocanın anlatımına göre $\sigma$ değiştirilerek hangi kuvvette kenarların alınacağı ayarlanır: küçük $\sigma$'da daha zayıf kenarlar da kabul edilir, büyük $\sigma$'da daha güçlü kenarlar alınır.

**Soru 3** (derste sözlü, 00:56:17): Bir resimde bir nokta seçiyorsunuz; resim döndürülüyor, afin dönüşüme sokuluyor, bakış açısı değiştiriliyor. Aynı noktayı yeniden bulmanız gerekiyorsa hangi noktayı seçerdiniz?

**Cevap:** Köşeleri. Kenar üzerindeki bir noktayı yeniden bulmak zordur, çünkü kenar boyunca her nokta birbirine benzer; köşe ise her yönde farklılaştığı için hemen yeniden bulunur. Resim bozulduğunda kolayca yeniden bulunabilen bu noktalara ilgi noktaları denir.

**Soru 4** (derste sözlü, 02:02:14): Bir matrisin izi (trace) nedir ve köşe yanıt fonksiyonunda neden kullanılır?

**Cevap:** İz, ana köşegendeki elemanların toplamıdır ve özdeğerlerin toplamına eşittir; determinant da özdeğerlerin çarpımına eşittir. Bu sayede $R = \det(M) - \alpha\,\mathrm{trace}(M)^2$ özdeğerler hesaplanmadan bulunur.

**Soru 5** (derste sözlü, 00:49:11 ve 02:17:55, alıştırma): Canny kenar bulucuyu kendiniz uygulayın. Harris köşe bulucuyu uygulayın ve aynı sahnenin dönüştürülmüş resimlerinde (ör. slayttaki oyuncak inek resimlerinde) bulunan köşeleri gösterin.

> **Çözüm (derste verilmedi):** Derste kod yazılmadı. Aşağıdaki Harris uygulaması dersteki pratik adımları izler ve ajan tarafından yalnız NumPy ile yazılıp test edilmiştir: 40×40 siyah zemin üzerinde $[10,30)$ aralığındaki beyaz kare için dört köşeyi $(11,11)$, $(11,28)$, $(28,11)$, $(28,28)$ konumlarında buldu.

```python
import numpy as np

def gauss_cekirdekleri(sigma):
    r = int(3 * sigma)
    x = np.arange(-r, r + 1, dtype=float)
    g = np.exp(-x**2 / (2 * sigma**2)); g /= g.sum()
    dg = -x / sigma**2 * g                       # Gauss'un türevi
    return g, dg

def ayrik_konv(img, kx, ky):                     # önce satırlar (x), sonra sütunlar (y)
    t = np.apply_along_axis(lambda s: np.convolve(s, kx, mode='same'), 1, img)
    return np.apply_along_axis(lambda s: np.convolve(s, ky, mode='same'), 0, t)

def harris(img, sigma_d=1.0, sigma_w=2.0, alpha=0.05, esik_orani=0.01):
    img = img.astype(float)
    g, dg = gauss_cekirdekleri(sigma_d)
    Ix = ayrik_konv(img, dg, g)                  # x yönünde Gauss türevi
    Iy = ayrik_konv(img, g, dg)                  # y yönünde Gauss türevi
    gw, _ = gauss_cekirdekleri(sigma_w)          # pencere fonksiyonu w
    Sxx = ayrik_konv(Ix * Ix, gw, gw)
    Syy = ayrik_konv(Iy * Iy, gw, gw)
    Sxy = ayrik_konv(Ix * Iy, gw, gw)
    R = (Sxx * Syy - Sxy**2) - alpha * (Sxx + Syy)**2
    P = np.pad(R, 1, constant_values=-np.inf)    # 8 komşulu NMS
    komsular = [P[1 + dy:P.shape[0] - 1 + dy, 1 + dx:P.shape[1] - 1 + dx]
                for dy in (-1, 0, 1) for dx in (-1, 0, 1) if (dy, dx) != (0, 0)]
    kose = (R > np.max(komsular, axis=0)) & (R > esik_orani * R.max())
    return np.argwhere(kose), R
```

Canny için aynı `Ix`, `Iy` imgelerinden büyüklük `np.hypot(Ix, Iy)` ve yön `np.arctan2(Iy, Ix)` hesaplanır; ardından gradyan yönünde interpolasyonlu non-maximum suppression ve güçlü kenarlardan başlayan bağlı bileşen izlemesiyle histerezis uygulanır (bu kısım için kod yazılmadı).

## Dersin Toparlaması

Bu derste önce kenar bulma işlendi. Kenar, parlaklık fonksiyonundaki hızlı değişimdir ve birinci türevin ekstremumlarında aranır; ancak gürültü türevi bozduğu için önce Gauss ile yumuşatmak, daha pratik olarak da doğrudan Gauss türevi çekirdeğiyle tek bir konvolüsyon yapmak gerekir. Yumuşatma miktarı ($\sigma$) gürültü bastırma ile konumlandırma arasında bir ödünleşimdir. Canny kenar bulucu bu fikirleri birleştirir: Gauss türeviyle gradyan büyüklüğü ve yönü, interpolasyonlu non-maximum suppression ile ince kenarlar, histerezisli eşikleme ile güçlü kenarlara bağlı zayıf kenarların korunması. Interpolasyon yöntemleri (en yakın komşu, bilineer, bikübik) de bu bağlamda ele alındı.

Dersin ikinci yarısında global kenar özelliklerinden yerel özelliklere geçildi. İlgi noktalarının tekrarlanabilir, ayırt edici, kompakt ve yerel olması gerektiği; yerel özellik akışının tespit, tanımlama ve eşleştirme adımlarından oluştuğu anlatıldı. Harris köşe bulucu, pencere kaydırmasıyla değişim fonksiyonu $E(u,v)$'nin ikinci derece Taylor açılımından ikinci moment matrisi $M$'ye, oradan özdeğer yorumuna ve köşe yanıt fonksiyonu $R = \det M - \alpha\,\mathrm{trace}(M)^2$'ye kadar türetildi. Harris'in öteleme ve döndürmeye eşdeğişken, parlaklık değişimine kısmen değişmez ama ölçeklemeye eşdeğişken olmadığı gösterildi. Ölçek sorununun çözümü, ilgi noktalarının tanımlanması ve eşleştirilmesi sonraki derslerin konusu olarak bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
