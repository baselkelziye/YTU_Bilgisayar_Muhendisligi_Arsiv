# Ders 2 Çalışma Özeti

## Genel Konular

- Kenar (edge) bulma ve kenarların önemi
  - Amaç, imgedeki parlaklık (intensity) değerlerinde ani değişimlerin olduğu yerleri bulmaktır. Bir kenar, imgenin parlaklık fonksiyonundaki hızlı bir değişimdir.
  - Kenarlar anlamsal (semantik) bilginin büyük kısmını taşır; bilgi olarak ham piksel değerlerinden daha değerlidir. Nesne tanımada ve sahnenin geometrisini çıkarmada kullanılır.
  - Kenarların kaynakları: yüzey normalindeki süreksizlik, derinlik süreksizliği (nesne ile arka plan arasındaki büyük derinlik farkı), yüzey rengindeki değişim ve aydınlatmadaki değişim (gölge vb.).
  - Bir satır boyunca çizilen parlaklık profilinde beyazdan siyaha geçiş negatif, siyahtan beyaza geçiş pozitif türev üretir; kenarlar birinci türevin uç (ekstremum) değerlerinde aranır.
- Gürültünün etkisi ve yumuşatma
  - Gürültülü bir sinyalde türev çok dalgalanır, kenarın yeri türev grafiğinden okunamaz (ekrandan, 00:20:00: $f(x)$ basamak sinyali ve gürültülü $\frac{d}{dx}f(x)$, "Where is the edge?").
  - Çözüm: önce Gauss filtresiyle yumuşatmak, sonra türev almak; kenarlar yumuşatılmış sinyalin türevinin ekstremumlarındadır.
  - Konvolüsyonun türev özelliği: $\frac{d}{dx}(f * g) = f * \frac{d}{dx}g$. Türev de bir konvolüsyon olduğu için iki konvolüsyon yerine Gauss'un türevi (Derivative of Gaussian) çekirdeğiyle tek bir konvolüsyon yapılabilir.
  - Yumuşatma ile konumlandırma arasında ödünleşim (trade-off) vardır: büyük filtre gürültüyü daha iyi bastırır ama kenarı bulanıklaştırır ve yerini belirsizleştirir; farklı filtre boyutları farklı "ölçeklerdeki" kenarları verir (ekrandan, 00:25:00: 1, 3 ve 7 piksel örnekleri).
- İyi bir kenar bulucunun ölçütleri
  - İyi tespit: gerçek kenarların hepsini bulmalı, gürültüye yanıt vermemeli.
  - İyi konumlandırma: kenarı mümkün olduğunca gerçek yerinde vermeli.
  - Tek yanıt: bir kenar için tek bir kenar noktası (ince, tek piksellik kenar) döndürmeli.
  - Kenar ipuçları: renk, parlaklık, doku değişimleri ve daha yüksek seviyeli bilgi (süreklilik, kapanış).
- Canny kenar bulucu
  - J. Canny, "A Computational Approach to Edge Detection", 1986. Canny, Gauss'un birinci türevinin sinyal-gürültü oranı ile konumlandırmanın çarpımını en iyi biçimde optimize eden operatöre çok yakın olduğunu göstermiştir.
  - Adımlar: (1) imgeyi x ve y yönlerinde Gauss türevi filtreleriyle süzmek, (2) her pikselde gradyan büyüklüğü ve yönünü hesaplamak, (3) gradyan yönü boyunca maksimum olmayanları bastırmak (non-maximum suppression), (4) histerezisli eşikleme (hysteresis thresholding).
  - Gradyan yönü $\theta = \arctan$ ile bulunur; slaytta Python için `numpy.arctan2` verilmiştir (ekrandan, 00:30:00).
  - Ayar parametresi $\sigma$: Gauss'un standart sapması. Hocanın anlatımına göre küçük $\sigma$ daha zayıf (ince) kenarları da yakalar, büyük $\sigma$ daha güçlü/büyük ölçekli kenarları verir.
  - MATLAB ve OpenCV'de hazır olarak bulunur.
- Maksimum olmayanın bastırılması (non-maximum suppression) ve interpolasyon
  - Q pikselinde gradyan yönünde bir adım ileri (P) ve bir adım geri (R) gidilir; bu noktalar piksel ızgarasının arasına düştüğü için değerleri interpolasyonla bulunur. Q'daki gradyan büyüklüğü P ve R'dekinden büyük değilse Q kenar sayılmaz.
  - Amaç kenarı tek piksel genişliğinde, ince elde etmektir.
- Interpolasyon seçenekleri (ekrandan, 00:35:00)
  - MATLAB `imresize(im, 2, interpolation_type)`, Python `cv2.resize(img, None, fx=2, fy=2, interpolation=cv2.INTER_...)`.
  - En yakın komşu (`INTER_NEAREST`): en yakın bilinen değeri kopyalar; çok hızlı ama bloklu kenarlar üretir.
  - Bilineer (`INTER_LINEAR`): en yakın dört bilinen pikselin ağırlıklı ortalaması; hızlı ve makul sonuç.
  - Bikübik (`INTER_CUBIC`): daha geniş (4×4) alanda doğrusal olmayan yumuşatma; daha yavaş, görsel olarak daha iyi, negatif piksel değerleri üretebilir.
- Bilineer interpolasyon (ekrandan, 00:40:00)
  - Önce x yönünde iki doğrusal interpolasyon (R1, R2), sonra bunların y yönünde interpolasyonu ile P noktasındaki değer bulunur.
  - Bilinen noktalar birim kare üzerindeyse: $f(x,y) \approx \begin{bmatrix}1-x & x\end{bmatrix}\begin{bmatrix}f(0,0) & f(0,1)\\ f(1,0) & f(1,1)\end{bmatrix}\begin{bmatrix}1-y\\ y\end{bmatrix}$.
  - İmgede komşu pikseller arası uzaklık 1 kabul edildiği için bu biçim doğrudan kullanılabilir.
- Histerezisli eşikleme
  - Tek eşik yerine iki eşik: düşük eşiğin altındaki pikseller atılır, yüksek eşiğin üstündekiler güçlü kenardır ve kesin kabul edilir; arada kalanlar zayıf kenardır.
  - Güçlü kenar piksellerinden başlayarak bağlı bileşenler izlenir; güçlü bir kenara bağlı zayıf kenarlar kabul edilir, hiçbir güçlü kenara bağlanmayanlar atılır (ekrandan, 00:45:00).
- Yerel özellikler, ilgi noktaları ve köşeler
  - Kenarlar global özelliktir; global özelliklerle nesne tanıma örtüşme (occlusion) ve aynı nesnenin farklı konfigürasyonları (ör. kolları açık/kapalı insan) karşısında zorlanır. Bu yüzden yerel özellikler önerilmiştir.
  - Karşılık (correspondence): farklı imgelerde birbirine denk gelen noktaların/bölgelerin bulunması; temel matris (fundamental matrix) kestirimi, hareketten yapı (structure from motion) gibi yöntemlerde kullanılır.
  - Özellik noktalarının uygulamaları (ekrandan, 00:55:00): imge hizalama, 3B geri çatma, hareket takibi, robot navigasyonu, indeksleme ve veritabanından geri getirme, nesne tanıma.
  - Literatürde ilgi noktası (interest point), anahtar nokta (keypoint) ya da özellik (feature) olarak geçer.
  - Genel akış: (1) ilgi noktalarını bul (detection), (2) her noktanın çevresindeki bölgeden bir tanımlayıcı çıkar (description), (3) tanımlayıcıları eşleştir (matching). Bu derste birinci adım işlendi.
  - Örnek uygulama: panorama birleştirme (panorama stitching).
- İyi bir özelliğin nitelikleri
  - Tekrarlanabilirlik (repeatability): aynı özellik geometrik ve fotometrik dönüşümlere rağmen farklı imgelerde bulunabilmeli; nokta bulma işlemi her imgede diğerlerinden bağımsız çalıştırılabilmeli.
  - Ayırt edicilik (distinctiveness): her nokta hangi noktayla eşleşeceği güvenilir biçimde belirlenebilecek kadar farklı olmalı (ekrandan, 01:05:00).
  - Kompaktlık ve verimlilik: piksel sayısından çok daha az özellik.
  - Yerellik: özellik küçük bir alanı kaplamalı; örtüşme ve karışmaya dayanıklı olsun.
  - Bilinen bulucular: Hessian, Harris, Laplacian, DoG; birçoğu Harris'e dayanır.
- Harris köşe bulucu
  - Temel fikir: küçük bir pencere herhangi bir yöne kaydırıldığında parlaklıkta büyük değişim oluyorsa nokta köşedir. Düz bölgede hiçbir yönde, kenarda yalnız kenara dik yönde değişim olur; köşede her yönde büyük değişim olur.
  - C. Harris ve M. Stephens, "A Combined Corner and Edge Detector", 4th Alvey Vision Conference, s. 147-151, 1988 (ekrandan, 02:05:00). Köşe çevresinde imge gradyanının iki ya da daha fazla baskın yönü vardır (ekrandan, 01:10:00).
  - Pencere görünüm değişimi: $E(u,v) = \sum_{x,y} w(x,y)\,[I(x+u, y+v) - I(x,y)]^2$ (ekrandan, 01:25:00). $w$ kutu ya da Gauss pencere fonksiyonudur.
  - Doğrudan hesap çok pahalıdır: 11×11 pencere, 11×11 kaydırma aralığı ve 600×600 imge için yaklaşık 5,3 milyar işlem, piksel başına 14.641 işlem gerekir.
  - Bu yüzden Taylor açılımıyla yaklaşık hesap yapılır: $f(a) + \frac{f'(a)}{1!}(x-a) + \frac{f''(a)}{2!}(x-a)^2 + \dots$ (ekrandan, 01:35:00).
  - $E(u,v)$'nin (0,0) çevresinde ikinci derece Taylor açılımı (ekrandan, 01:40:00): $E(u,v) \approx E(0,0) + \begin{bmatrix}u & v\end{bmatrix}\begin{bmatrix}E_u(0,0)\\ E_v(0,0)\end{bmatrix} + \frac{1}{2}\begin{bmatrix}u & v\end{bmatrix}\begin{bmatrix}E_{uu}(0,0) & E_{uv}(0,0)\\ E_{uv}(0,0) & E_{vv}(0,0)\end{bmatrix}\begin{bmatrix}u\\ v\end{bmatrix}$.
  - $E(0,0)=0$ ve $E_u(0,0)=E_v(0,0)=0$ olduğu için (fark terimi $u=v=0$'da sıfırdır) yalnız ikinci türev terimi kalır ve $E(u,v) \approx \begin{bmatrix}u & v\end{bmatrix} M \begin{bmatrix}u\\ v\end{bmatrix}$ elde edilir.
  - İkinci moment matrisi: $M = \sum_{x,y} w(x,y)\begin{bmatrix}I_x I_x & I_x I_y\\ I_x I_y & I_y I_y\end{bmatrix}$; bir noktanın komşuluğunda ortalaması alınmış 2×2 imge türevleri matrisi (ekrandan, 01:50:00). $I_x = \partial I/\partial x$, $I_y = \partial I/\partial y$.
- İkinci moment matrisinin yorumu
  - $[u\ v]\,M\,[u\ v]^T = \text{sabit}$ bir elips denklemidir. $M = R^{-1}\begin{bmatrix}\lambda_1 & 0\\ 0 & \lambda_2\end{bmatrix}R$ köşegenleştirmesinde eksen uzunluklarını özdeğerler, yönelimi $R$ belirler (ekrandan, 01:55:00).
  - En hızlı değişim yönündeki eksen uzunluğu $(\lambda_{max})^{-1/2}$, en yavaş değişim yönündeki $(\lambda_{min})^{-1/2}$'dir.
  - Özdeğerlerle sınıflandırma (ekrandan, 02:00:00): ikisi de küçükse düz bölge ($E$ her yönde neredeyse sabit); biri diğerinden çok büyükse ($\lambda_1 \gg \lambda_2$ ya da $\lambda_2 \gg \lambda_1$) kenar; ikisi de büyük ve birbirine yakınsa köşe ($E$ her yönde artar).
- Köşe yanıt fonksiyonu ve Harris algoritması
  - Özdeğer hesabı her piksel için pahalı olduğundan köşe yanıt fonksiyonu kullanılır: $R = \det(M) - \alpha\,\mathrm{trace}(M)^2 = \lambda_1\lambda_2 - \alpha(\lambda_1+\lambda_2)^2$, $\alpha \approx 0{,}04$-$0{,}06$.
  - $R$ küçükse ($|R|$ küçük) düz bölge, negatifse kenar, pozitif ve büyükse köşe.
  - Pratik adımlar: $I_x$, $I_y$ türev imgeleri; $I_x^2$, $I_y^2$, $I_xI_y$ imgeleri; bunların Gauss ile süzülmesi; her pikselde $M$'den $\det$ ve $\mathrm{trace}$ ile $R$; eşikleme; 8 komşuya göre maksimum olmayanın bastırılması (ekrandan, 02:05:00).
- Değişmezlik (invariance) ve eşdeğişkenlik (covariance)
  - Değişmez: imge dönüştürülünce köşe yerleri değişmez. Eşdeğişken: imge dönüştürülünce köşeler de aynı biçimde yer değiştirir.
  - Fotometrik dönüşümlere (kontrast, ışık) değişmezlik, geometrik dönüşümlere (öteleme, döndürme, ölçekleme) eşdeğişkenlik istenir.
  - Afin parlaklık değişimi $I \to aI + b$: türev kullanıldığı için $b$ etkisizdir, $a$ ölçeklemesi eşik nedeniyle bazı köşelerin kaybolmasına ya da yenilerinin çıkmasına yol açar; Harris kısmen değişmezdir.
  - Öteleme: türevler ve pencere fonksiyonu kaydırmaya değişmez olduğu için köşe yeri ötelemeye göre eşdeğişkendir (ekrandan, 02:15:00).
  - Döndürme: ikinci moment elipsi döner ama şekli (özdeğerleri) aynı kalır; köşe yeri döndürmeye göre eşdeğişkendir.
  - Ölçekleme: eşdeğişken değildir; yakınlaştırılan bir köşe her küçük pencerede kenar gibi görünebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kenarı türevle bulmanın gürültüye çok duyarlı olduğu
  - Gürültülü sinyalde türev çok sayıda ekstremum üretir; bu yüzden türevden önce yumuşatma şarttır ve en pratik yol tek bir Gauss türevi çekirdeğiyle konvolüsyondur.
- Yumuşatma-konumlandırma ödünleşimi
  - Filtre büyüdükçe gürültü azalır ama kenar yeri belirsizleşir, hatta tek kenar yerine iki kenar oluşabilir; farklı ölçeklerde farklı kenarlar çıkar.
- Non-maximum suppression'ın amacı
  - Kenarın tek piksel genişliğinde olmasını sağlamak; gradyan yönündeki komşu değerler interpolasyonla bulunur.
- Histerezis fikri
  - Güçlü kenarlar kesin kabul edilir; zayıf kenarlar yalnız güçlü bir kenara bağlıysa tutulur. Böylece önemsiz dokulardaki zayıf kenarlar atılırken önemli konturlardaki zayıf kısımlar korunur.
- Köşelerin ilgi noktası olarak seçilmesi
  - İmge döndürülüp bakış açısı değiştirilse bile bir köşe kolayca yeniden bulunur; kenar üzerindeki bir noktayı yeniden bulmak ise zordur.
- Özdeğer ve özvektör bilgisi
  - Hoca, özdeğer ayrışımını (eigenvalue decomposition) bilmeyenlerin bunu mutlaka öğrenmesi gerektiğini vurguladı; Harris yöntemi bu kavrama dayanır.
- Harris'in ölçeklemeye karşı eşdeğişken olmadığı
  - Öteleme ve döndürmeye eşdeğişken, ışık değişimine kısmen değişmezdir ama ölçeklemeye eşdeğişken değildir; bu sorun sonraki derslerde ele alınacaktır.

## Kısa Tekrar Notları

- Kenar: parlaklık fonksiyonundaki hızlı değişim; birinci türevin ekstremumu.
- Gürültü türevi bozar; önce Gauss ile yumuşat, ya da doğrudan Gauss türevi çekirdeği kullan: $\frac{d}{dx}(f*g) = f*\frac{d}{dx}g$.
- Büyük $\sigma$: daha az gürültü, daha kötü konumlandırma.
- İyi kenar bulucu: iyi tespit, iyi konumlandırma, tek yanıt.
- Canny: Gauss türevi (x, y) → gradyan büyüklüğü ve yönü → non-maximum suppression → histerezisli eşikleme.
- Gradyan büyüklüğü $\sqrt{I_x^2 + I_y^2}$, yönü $\arctan(I_y/I_x)$.
- İnterpolasyon: en yakın komşu (hızlı, bloklu), bilineer (4 komşu, hızlı ve makul), bikübik (4×4, yavaş, güzel).
- Yerel özellik akışı: bul → tanımla → eşleştir.
- İyi özellik: tekrarlanabilir, ayırt edici, kompakt, yerel.
- Harris: $E(u,v) = \sum w\,[I(x+u,y+v)-I(x,y)]^2 \approx [u\ v]\,M\,[u\ v]^T$.
- $M = \sum w \begin{bmatrix}I_x^2 & I_xI_y\\ I_xI_y & I_y^2\end{bmatrix}$.
- Özdeğerler: ikisi küçük → düz; biri büyük → kenar; ikisi büyük ve yakın → köşe.
- $R = \det M - \alpha\,(\mathrm{trace}\,M)^2$, $\alpha \approx 0{,}04$-$0{,}06$; $R>0$ köşe, $R<0$ kenar, $|R|$ küçük düz.
- Harris: öteleme ve döndürmeye eşdeğişken, afin parlaklığa kısmen değişmez, ölçeklemeye eşdeğişken değil.

## Detaylı Açıklamalar

- Kenarın türevle bulunması
  - Bir imgenin tek bir satırı ya da sütunu boyunca parlaklık konumun fonksiyonu olarak çizilirse bir sinyal elde edilir. Beyaz bir bölgeden siyah bir şeride geçişte parlaklık birden düşer, şeritten çıkarken birden yükselir. Türev birim değişime karşılık gelen fonksiyon değişimidir; değişimin olmadığı yerlerde sıfırdır. Bu yüzden türevin sıfırdan çok uzak olduğu yerler kenar adaylarıdır: düşüşte büyük negatif, yükselişte büyük pozitif türev görülür. Türevin mutlak değeri eşiklenirse ya da ekstremumları bulunursa kenarlar elde edilir.
  - Gerçek imgelerde gürültü bulunur. Slayttaki örnekte 0-2000 aralığında, 1000 civarında basamak yapan bir sinyale biraz Gauss gürültüsü eklendiğinde türev grafiği baştan sona dalgalı hale gelir ve kenarın yeri okunamaz (ekrandan, 00:20:00). Bu nedenle önce sinyal Gauss ile yumuşatılır; yumuşatılmış sinyalin türevi düz bölgelerde sıfıra yakın, kenarda belirgin bir tepe verir.
  - Türev de bir çekirdekle konvolüsyon olduğundan, Gauss ile konvolüsyon ve ardından türev yerine Gauss'un türevi alınıp sinyal bununla tek seferde konvolüsyona sokulabilir. Bu filtreye Gauss türevi (Derivative of Gaussian) filtresi denir.
- Canny kenar bulucu adım adım
  - İmge, Gauss türevinin x yönlü ve y yönlü versiyonlarıyla ayrı ayrı süzülür; iki türev imgesi elde edilir. Tek boyutta türev (derivative), çok boyutta gradyan denir. Her pikselde iki türev bir vektör oluşturur; bu vektörün büyüklüğü gradyan büyüklüğünü (gradient magnitude), açısı gradyan yönünü (gradient orientation) verir. Açı, tanjantın tersiyle bulunur.
  - Non-maximum suppression: Q pikselinde gradyan yönü boyunca bir piksel ileri ve bir piksel geri gidildiğinde varılan P ve R noktaları genellikle iki pikselin arasına düşer; buradaki gradyan değeri komşu piksellerin doğrusal interpolasyonuyla bulunur. Q'daki değer P ve R'dekinden büyük değilse Q bastırılır. Bu işlem her piksel için o pikseldeki gradyan yönüne göre tekrarlanır ve kalın kenar şeritleri tek piksel genişliğine iner.
  - Histerezisli eşikleme: Gradyan büyüklüğünün (önce mutlak değeri alınmış, negatif yüksek değerler de iyi kenardır) tek bir eşikle kesilmesi yerine iki eşik kullanılır. Düşük eşiğin altı doğrudan atılır. Yüksek eşiğin üstü güçlü kenardır. İki eşik arası zayıf kenardır: bunların bir kısmı gerçek konturlara aittir, bir kısmı ise yüz gibi dokulu bölgelerdeki önemsiz kenarlardır. Canny'nin gözlemine göre güçlü bir kenardan başlanıp piksel piksel yürünür; güçlü kenara bağlı zayıf kenarlar kabul edilir, bağlı olmayanlar atılır. Bir eğrinin bir kısmı güçlü ise o eğrinin zayıf kısımları da kabul edilir.
  - $\sigma$ parametresi Gauss'un standart sapmasıdır ve dedektörün en önemli ayarıdır; hangi ölçekteki kenarların bulunacağını belirler.
- Bilineer interpolasyonun sayısal örneği (ekrandan, 00:40:00)
  - Slayttaki örnekte sütun 14 ve 15, satır 20 ve 21'deki bilinen değerler şunlardır: $(20,14)=91$, $(20,15)=210$, $(21,14)=162$, $(21,15)=95$. Hoca örneğin varlığını gösterdi ama adım adım çözmedi.
  - Önce x (sütun) yönünde, sütun 14,5'te: satır 20 için $91 + 0{,}5\,(210-91) = 150{,}5$; satır 21 için $162 + 0{,}5\,(95-162) = 128{,}5$ (ekrandaki değerlerle aynı).
  - Sonra y (satır) yönünde, satır 20,2'de: $150{,}5 + 0{,}2\,(128{,}5 - 150{,}5) = 146{,}1$ (ara adım eklendi, python ile doğrulandı).
  - > **Ders sonrası not:** Karede satır 20,2 için 139,5 değeri okunuyor; 139,5 aslında 150,5 ile 128,5'in tam ortalamasıdır, yani satır 20,5'e karşılık gelir. Satır 20,2 için doğru sonuç 146,1'dir. <!-- BELİRSİZ: karedeki değer çözünürlük nedeniyle 139,5 olarak okundu -->
- Harris köşe bulucunun türetilmesi
  - Pencere $w(x,y)$'yi $(u,v)$ kadar kaydırınca pencere içindeki karşılıklı piksel değerlerinin farklarının karesi alınıp $w$ ile ağırlıklandırılarak toplanır; bu $E(u,v)$'dir. $w$ kutu fonksiyonu ise pencere içi 1, dışı 0'dır; Gauss da kullanılabilir. Köşelerde $E$ küçük kaydırmalarda bile büyük değer almalıdır.
  - Her piksel için tüm kaydırmaları tek tek hesaplamak, pencere boyutunun karesi × kaydırma aralığının karesi × imge boyutunun karesi mertebesinde işlem ister; slayttaki örnekte $11^2 \cdot 11^2 \cdot 600^2 \approx 5{,}27\cdot 10^9$ işlem eder (python ile doğrulandı).
  - Taylor açılımı, $a$ noktasındaki değer ve türevlerden yakın bir $x$ noktasındaki değeri tahmin eder; terim sayısı arttıkça yaklaşım daha uzak noktalarda da geçerli olur. Slayttaki örnek $e^x$'in $0$ çevresindeki yaklaşımıdır ($e^0 = 1$ bilinirken $e^{1{,}1}$ tahmin edilir).
  - İki boyutta ikinci derece açılımda birinci türev yerine gradyan, ikinci türev yerine $E_{uu}, E_{uv}, E_{vv}$'den oluşan simetrik matris gelir ($E_{uv} = E_{vu}$). $u$ ve $v$ zaten $x-a$ farkının karşılığıdır.
  - Türevlerin açılımı (ekrandan, 01:45:00): $E_u(u,v) = \sum 2w\,[I(x+u,y+v)-I(x,y)]\,I_x(x+u,y+v)$; $E_{uu}(u,v) = \sum 2w\,I_x I_x + \sum 2w\,[I(x+u,y+v)-I(x,y)]\,I_{xx}$; $E_{uv}(u,v) = \sum 2w\,I_y I_x + \sum 2w\,[I(x+u,y+v)-I(x,y)]\,I_{xy}$ (türevler $(x+u,y+v)$'de). $(0,0)$'da köşeli parantezli fark sıfır olduğundan $E_u = E_v = 0$ olur ve ikinci türevlerde yalnız $\sum 2w\,I_xI_x$, $\sum 2w\,I_xI_y$, $\sum 2w\,I_yI_y$ kalır; açılımdaki $\frac{1}{2}$ bu 2'leri götürür.
  - Sonuç $M$ matrisidir; buna ikinci moment matrisi denir. Toplam, Gauss pencere fonksiyonuyla süzme olarak dışarı alınabilir.
  - Özdeğer ayrışımında büyük özdeğer kısa eksene (hızlı değişim), küçük özdeğer uzun eksene (yavaş değişim) karşılık gelir.
  - > **Ders sonrası not:** Hoca eksen uzunluğunun "1 bölü özdeğerin karesi" olduğunu söyledi; slayttaki doğru ifade $(\lambda)^{-1/2}$, yani 1 bölü özdeğerin kareköküdür.
- Köşe yanıt fonksiyonu
  - $\det(M) = \lambda_1\lambda_2$ ve $\mathrm{trace}(M) = \lambda_1 + \lambda_2$ olduğundan $R$ özdeğer hesaplamadan bulunur. 2×2 matriste determinant köşegen çarpımı eksi diğer köşegen çarpımı, iz (trace) ana köşegen elemanlarının toplamıdır. Özdeğerler büyük ve birbirine yakınsa $R$ pozitif ve büyük olur.
  - > **Ders sonrası not:** Hoca algoritma özetinde "alfa değerimiz 0,4" dedi; aynı derste verdiği aralık ve yaygın kullanım $\alpha \approx 0{,}04$-$0{,}06$'dır, yani büyük olasılıkla 0,04 kastedilmiştir.
  - Uygulamada $I_x^2$, $I_y^2$, $I_xI_y$ imgeleri Gauss ile süzülür (bu, pencere fonksiyonudur); üç imgenin aynı pikseldeki değerleri $M$'yi oluşturur ve tüm imge için $R$ resmi birkaç imge işlemiyle hızla elde edilir. Ardından eşikleme ve maksimum olmayanın bastırılmasıyla her bölgeden tek, birbirine bitişik olmayan köşe noktaları kalır.
  - Slayttaki oyuncak inek örneğinde aynı nesnenin farklı ışık, kontrast, hafif döndürme ve bakış açısıyla çekilmiş iki resminde köşeler büyük ölçüde aynı yerlerde (burun, gözler vb.) çıkmıştır (ekrandan, 02:10:00).
- Değişmezlik ve eşdeğişkenlik
  - Afin parlaklık değişiminde parlaklık azalırsa bazı köşeler eşiğin altında kalabilir, artarsa daha fazla köşe çıkabilir. Bu yüzden Harris uygulamadan önce imge parlaklığını normalize etmek mantıklı olabilir.
  - Ölçeklemede küçük bir pencerede köşe görünen yapı yakınlaştırıldığında birçok pencerede kenar gibi görünür; uzaktan bakılan bulanık bir imgede köşe olmayabilir. Ölçek sorununun çözümü sonraki derslere bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
