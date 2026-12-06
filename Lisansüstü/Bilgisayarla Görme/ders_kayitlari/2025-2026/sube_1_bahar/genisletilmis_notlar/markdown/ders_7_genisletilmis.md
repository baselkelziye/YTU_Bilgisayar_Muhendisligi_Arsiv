# Ders 7 Genişletilmiş Notu: Proje Sunumları: HVI Renk Uzayı, Proto-RSet, MOTIP, Spektral Yapay Görüntü Tespiti, VGGT ve SegEarth-OV

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Düşük Işıkta Görüntü İyileştirme için HVI Renk Uzayı ve CIDNet
- 3. Proto-RSet: Prototip Tabanlı Modellerde Yeniden Eğitimsiz Kullanıcı Geri Bildirimi
- 4. MOTIP: Çoklu Nesne Takibini Kimlik Tahmini Olarak Kurmak
- 5. Yapay Zekâ Üretimi Görüntülerin Spektral Öğrenmeyle Tespiti
- 6. VGGT: Çok Görüntüden Tek Geçişte 3B Yeniden Oluşturma
- 7. SegEarth-OV: Uydu Görüntülerinde Açık Sözlüklü Anlamsal Bölütleme
- 8. VGGT için CLAHE ile Ön İşleme
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders bir proje sunumu oturumudur. Her öğrenci bir bilgisayarla görme bildirisi seçti. Sunumda konuyu neden seçtiğini söyledi, bildirinin problemini, yöntemini ve deneylerini özetledi, sonra bildiri üzerine kendi yaptığı uygulamayı anlattı. Hoca her sunumdan sonra sorular sordu ve geliştirme önerileri verdi. Kayıtta altı sunum vardır: düşük ışıkta görüntü iyileştirme, yorumlanabilir prototip ağları, çoklu nesne takibi, yapay zekâ üretimi görüntü tespiti, çok görüntüden 3B yeniden oluşturma (iki öğrenci aynı bildiriyi seçti) ve uydu görüntülerinde açık sözlüklü bölütleme.

## 2. Düşük Işıkta Görüntü İyileştirme için HVI Renk Uzayı ve CIDNet

### 2.1 Problem ve literatür

Düşük ışıkta çekilen görüntülerde gürültü, renk sapması ve düşük parlaklık görülür. Düşük ışık iyileştirme (low-light image enhancement) yöntemleri bu bozulmuş görüntülerden yüksek kaliteli görüntü elde etmeye çalışır. Sunumda literatür üç gruba ayrıldı:

- **Geleneksel yöntemler:** Matematiksel modellere dayanır. Gri seviye dönüşümü ve histogram eşitleme bütün görüntüye aynı şekilde etki ettiği için renk geçişlerini bozabilir ve aşırı parlaklığa yol açabilir. Retinex tabanlı yöntemler görüntüyü aydınlatma ve yansıma bileşenlerine ayırır. Daha doğal sonuç verir, ama renk bozulmaları oluşabilir.
- **Makine öğrenmesi yöntemleri:** Düşük ışıklı görüntünün özelliklerini analiz eder, eğitim verisiyle aydınlatma yapar.
- **Derin öğrenme yöntemleri:** Görüntüyü katman katman işler. Ayrıntıları korurken ışık dengesini ve renk dengesini birlikte iyileştirebilir.

### 2.2 RGB ve HSV uzaylarının sorunları

Çoğu yöntem RGB uzayında çalışır. RGB'de renk ve parlaklık iç içe olduğu için iyileştirme renk sapmasına ve parlaklık bozulmasına yol açar. Son yöntemler HSV uzayına geçer: H (hue) renk tonunu, S (saturation) renk doygunluğunu, V (value) parlaklığı gösterir. Böylece parlaklık ile renk ayrılmış olur. Ama HSV iki yeni sorun getirir:

- **Kırmızı renk süreksizliği:** Ton bir açıdır ve $[0^\circ, 360^\circ)$ aralığında temsil edilir. $0^\circ$ ile $360^\circ$ aynı kırmızıyı gösterir, ama model bu iki değeri birbirinden çok uzak iki renk olarak algılar. Bu da renk geçişlerinde bozulmaya ve yapay görüntülere yol açar.
- **Siyah düzlem gürültüsü:** Siyaha çok yakın RGB piksellerde ton ve doygunluk kararsızdır. Bu pikseller HSV'ye çevrildiğinde gürültü oluşur.

Hoca, renk uzayı şeklindeki etiketlerde bir karışıklık fark etti: en altta "blue" yazan yerin aslında "red", "red" yazan yerin de "blue" olması gerektiğini söyledi. Öğrenci şekli bildiriden değil dış bir kaynaktan aldığını belirtti.

### 2.3 Önerilen yöntem: HVI uzayı ve CIDNet

Bildiri, kutupsallaştırılmış HS haritası ve öğrenilebilir yoğunluk kullanan HVI (Horizontal–Vertical–Intensity) renk uzayını ve bu uzayda çalışan, renk ile yoğunluğu ayrıştıran CIDNet ağını önerir.

**Adım 1: RGB'den HSV'ye geçiş** (ekrandan, 00:10:00). Her pikselde parlaklık en büyük RGB değeridir:

$$I_{max}(x) = \max_{c\in\{R,G,B\}} I_c(x) \qquad (1)$$

$$s = \begin{cases} 0, & I_{max}(x) = 0 \\ \dfrac{\Delta}{I_{max}(x)}, & I_{max}(x)\neq 0 \end{cases} \qquad (2)$$

$$\Delta = I_{max}(x) - \min(I_c) \qquad (3)$$

$$h = \begin{cases} 0, & s = 0 \\ \dfrac{I_G - I_B}{\Delta} \bmod 6, & I_{max}(x) = I_R \\ 2 + \dfrac{I_B - I_R}{\Delta}, & I_{max}(x) = I_G \\ 4 + \dfrac{I_R - I_G}{\Delta}, & I_{max}(x) = I_B \end{cases} \qquad (4)$$

Yani parlaklık bulunurken kanalların en büyüğü alınır. Doygunluk, parlaklık sıfırsa sıfırdır, değilse her pikseldeki en büyük ve en küçük RGB değerlerinin farkının en büyük değere oranıdır.

**Adım 2 ve 3: HSV'den HVI'ya geçiş.** Kırmızı süreksizliğini gidermek için ton ve doygunluk (denklem 5) kutupsal koordinat sistemine taşınır. Böylece $0^\circ$ ile $360^\circ$ aynı noktaya düşer. Denklem 6'da, öğrenilebilir bir $k$ parametresi yardımıyla düşük ışıklı karanlık bölgeler sıkıştırılır, aydınlık bölgeler korunur. $k$ büyüdükçe karanlık bölgeler daha güçlü sıkıştırılır. Denklem 7'deki çarpımlarla HVI uzayına geçilir.

<!-- BELİRSİZ: Denklem 5-7 yaklaşık 00:11:00'de ekrandaydı; bu ana ait kare yok, açık biçimleri doğrulanamadı. -->

**CIDNet mimarisi.** CIDNet iki dallı bir ağdır. HV dalı rengi, I dalı parlaklığı iyileştirir. HVI dönüşümünden sonra elde edilen parlaklık haritası ve renk haritası 3×3 evrişim katmanlarından geçirilerek öznitelikler çıkarılır. Öznitelikler U-Net tabanlı bir mimariye girer. Mimari atlama bağlantıları içerir. Bloklardaki çapraz dikkat (cross attention) ile parlaklık dalı ve renk dalı birbiriyle haberleşir. Çıkışta düzeltilmiş I haritası ve renk haritası elde edilir. Öğrenmeyi kolaylaştırmak için girişteki HVI haritası da çıkışa eklenir.

**Adım 4: Algısal ters HVI dönüşümü (PHVIT)** (ekrandan, 00:15:00). Ters dönüşümde sıkıştırılmış bölgeler yeniden açılır, ton açısı, doygunluk ve parlaklık bulunur:

$$\hat h = \frac{\hat H}{C_k + \varepsilon}, \quad \hat v = \frac{\hat V}{C_k + \varepsilon} \qquad (8)$$

$$H = \arctan\left(\frac{\hat v}{\hat h}\right) \bmod 1 \qquad (9)$$

$$S = \alpha_S \sqrt{\hat h^2 + \hat v^2} \qquad (10)$$

$$V = \alpha_I \hat I \qquad (11)$$

Burada $\alpha_S$ ve $\alpha_I$, doygunluğu ve parlaklığı ayarlamak için kullanılan parametrelerdir.

**Adım 5: Kayıp fonksiyonu** (ekrandan, 00:15:00):

$$L = \lambda \cdot l(\hat I_{HVI}, I_{HVI}) + l(\hat I, I) \qquad (12)$$

Kayıp her iki uzayda hesaplanır. Yalnız HVI uzayındaki kayıp kullanıldığında öğrenilebilir $k$ parametresi optimum değerine ulaşmaz. Bu yüzden RGB uzayındaki kayıp da eklenmiştir.

### 2.4 Veri setleri, metrikler ve bildiri sonuçları

Bildiride 10 veri seti kullanılmıştır. Beşi eşleştirilmiş veri setidir, yani her sahnenin hem karanlık hem aydınlık hâli vardır. Bunlarda referanslı metrikler PSNR, SSIM ve LPIPS kullanılır. Diğer beşi eşleştirilmemiştir, aydınlık referans görüntüleri yoktur. Bunlarda referanssız metrikler BRISQUE ve NIQE kullanılır.

LOL v1 ve LOL v2 veri setlerinde CIDNet, diğer gelişmiş yöntemlerden ve renk uzaylarından daha iyi sonuç vermiştir. Model 1,88 milyon öğrenilebilir parametreye sahiptir ve 7,57 GFLOPs hesaplama gerektirir. SICE ve Sony Total Dark veri setlerinde de en iyi sonuç CIDNet'indir. LOL v2 Real ile eğitilen model eşleştirilmemiş beş veri setinde test edildiğinde CIDNet NIQE'de en iyidir. BRISQUE'te RetinexNet daha iyi değer almıştır, ama örnek görüntülerde RetinexNet daha yapay, CIDNet daha doğal bir görüntü üretmiştir.

**Ablasyon çalışması.** Yöntemin bileşenleri tek tek çıkarılarak her bileşenin katkısı ölçülmüştür:

- Renk uzayı: RGB, HSV, yalnız kutupsallaştırılmış HVI ve kutupsallaştırılmamış HVI. Gerçeğe en yakın görüntüyü HVI vermiştir, diğerlerinde gürültü ve renk kaymaları vardır.
- Ağ yapısı: yalnız U-Net tabanlı, yalnız öz dikkat ve çift dal ile öz dikkat birlikte.
- Kayıp fonksiyonu: yalnız HVI uzayında ve yalnız RGB uzayında kayıp.

Bütün bileşenlerin bulunduğu tam model en iyi sonucu vermiştir.

### 2.5 Öğrencinin uygulaması

Öğrenci LOL v2 Real veri setiyle eğitim yaptı. Eğitimde görüntüleri 128×128 parçalara böldü ve modeli 100 epoch eğitti. Testte görüntüleri 256×256 parçalara bölerek verdi. Bildiri ise eğitimde 400×400 parçalar kullanır, testte görüntünün tamamını verir. Parçalara bölme yüzünden her parça farklı derecede aydınlatıldı. Parçalar birleştirildiğinde birleşim yerleri çizgi hâlinde görünür kaldı. Eğitim yaklaşık 12 saat sürdü.

Eğitilen ağırlıklarla eşleştirilmemiş 58 görüntüde referanssız metrikler hesaplandı (ekrandan, 00:20:00):

| Yöntem | BRISQUE | NIQE |
|---|---|---|
| CIDNet test sonuçları (öğrencinin modeli) | 43.0764 | 4.1149 |
| CLAHE test sonuçları | **17.2678** | 3.3154 |
| LIME test sonuçları | 31.7314 | 4.1208 |
| SciNet test sonuçları | 18.6809 | **3.1546** |
| Yayındaki CIDNet sonuçları | 23.521 | 3.523 |

İki metrikte de küçük değer daha iyidir. BRISQUE'te en iyi değeri CLAHE, NIQE'de en iyi değeri SCINet aldı. Öğrenciye göre CLAHE ve LIME geleneksel yöntemlerdir, SCINet ise CNN tabanlıdır. Görsel olarak CLAHE çok az aydınlatma yaptı, LIME'ın renkleri yapaydı, SCINet de yayındaki CIDNet'e göre daha az aydınlattı. Öğrenci SCINet metriklerde iyi çıkınca onu LOL v2 test görüntülerinde PSNR, SSIM ve LPIPS ile de denedi. Burada yine yayındaki CIDNet sonuçları en iyisiydi.

**Soru:** Neden parçalara bölme (patch'leme) ihtiyacı duydun? **Cevap:** Görüntünün tamamı verildiğinde bellek hatası alındı, bölmek zorunda kalındı. Bildiri de eğitimde 400×400 parçalar kullanıyor ama testte görüntünün tamamını veriyor. Öğrenci hem eğitimde hem testte böldü.

**Soru:** CLAHE iyi çıktı dedin, son tabloda (eşleştirilmiş veri) CLAHE'yi denedin mi? **Cevap:** Hayır. CLAHE görüntüleri çok karanlık bıraktığı için LOL v2 testini yalnız SCINet ile yaptım. CLAHE histogram eşitleme tabanlı, SCINet ise CNN tabanlı olduğu için onu seçtim.

Hoca, parçalara bölmeden denemenin daha iyi sonuç verebileceğini önerdi.

## 3. Proto-RSet: Prototip Tabanlı Modellerde Yeniden Eğitimsiz Kullanıcı Geri Bildirimi

### 3.1 Problem: yorumlanabilirlik

Görüntü sınıflandırmada derin modeller çok yüksek başarıma ulaşıyor. Ama doğru tahmin her zaman yeterli değildir, modelin hangi görsel ipucuna dayandığını da bilmek isteriz. Sağlık, güvenlik ve savunma gibi kararın kritik olduğu alanlarda bu daha da önemlidir. Örneğin bir cilt lezyonu sınıflandırıcısının "bu görüntü kötü huylu olabilir" demesi tek başına yeterli değildir. Model gerçekten lezyona mı, yoksa bir ışık farkına mı baktı, bunu bilmemiz gerekir. Amaç, yalnız "model ne tahmin etti?" sorusuna değil, "neden bu tahmini yaptı?" sorusuna da cevap verebilmektir.

### 3.2 Prototip tabanlı modeller ve ProtoPNet

Prototip tabanlı modellerin mantığı sezgiseldir. Model bir görüntüyü sınıflandırırken onu daha önce öğrendiği örnek görüntü parçalarıyla (prototiplerle) karşılaştırır ve "bu görüntü şu prototipe benziyor" diye karar verir. ProtoPNet bu yaklaşımın en bilinen örneğidir. Açıklama mantığı, ilk bildirinin başlığındaki gibi "This Looks Like That" (bu, şuna benziyor) olarak özetlenir. Görüntüdeki bir bölge bir sınıfın prototiplerine benziyorsa model o sınıf lehine karar verir.

ProtoPNet üç temel bileşenden oluşur:

- **Omurga ağ (backbone):** Genellikle VGG, ResNet ya da DenseNet gibi bir evrişimli ağdır. Giriş görüntüsünden öznitelik haritası çıkarır.
- **Prototip katmanı:** Öznitelik haritasındaki yerel bölgelerle öğrenilmiş prototipler arasındaki benzerliği hesaplar. Bunun için L2 uzaklığı kullanılır ve logaritması alınarak benzerlik skoruna çevrilir. Yani görüntünün hangi parçasının hangi prototipe ne kadar benzediği ölçülür.
- **Sınıflandırma katmanı:** Prototip benzerlik skorlarını kullanarak sınıf tahmini üretir.

Akış şöyledir: görüntü özniteliklere dönüştürülür, öznitelikler prototiplerle karşılaştırılır, sonunda sınıf tahmini elde edilir. Bu yapı, karar sürecinin belirli ölçüde görsel olarak izlenmesini sağlar.

Sunumda literatürden ProtoPDebug yaklaşımı da anlatıldı. Prototip tabanlı modeller verideki yanıltıcı ipuçlarını (confounder) öğrenebilir. ProtoPDebug'da insan kullanıcılar model açıklamasına bakarak hangi prototiplerin unutulması ya da korunması gerektiğini belirtir. Model bu kavramsal geri bildirimle yeniden ince ayar (fine-tune) edilir.

### 3.3 Etkileşim darboğazı

Bildirinin vurguladığı sınırlılık şudur: yorumlanabilirlik modelin hatasını görmemizi sağlar, ama hatayı o anda düzeltmeyi otomatik olarak sağlamaz. Örneğin kullanıcı bir prototipin kuşun kendisine değil arka plandaki bir dala odaklandığını fark edebilir ve bu prototipin karar için kullanılmamasını isteyebilir. Klasik durumda bunun için parametrelerin yeniden düzenlenmesi ve modelin yeniden eğitilmesi gerekir. Genellikle bir makine öğrenmesi uzmanının eğitim sürecini yeniden ayarlaması gerekir. Birden çok geri bildirim turu olduğunda bu çok zaman alır. Bildiri buna **etkileşim darboğazı** (interaction bottleneck) der: hata tespit edilir ama gerçek zamanlı düzeltilemez.

### 3.4 Rashomon etkisi ve Proto-RSet

**Rashomon etkisi**, aynı problem için benzer başarıma sahip birden fazla model bulunabileceği fikrine dayanır. Tek bir en iyi model olmak zorunda değildir. Doğrulukları yakın, ama farklı karar mekanizmaları kullanan birçok model olabilir. Biri bir prototipe daha çok dayanırken diğeri başka bir prototipe dayanabilir (ekrandan, 00:30:00).

Proto-RSet'in önerisi şudur: geri bildirim geldiğinde tek bir modeli yeniden eğitmek yerine, benzer performanslı alternatif ProtoPNet modellerinden oluşan bir Rashomon kümesi baştan hesaplanır. Kullanıcı "bu prototip kullanılmasın" dediğinde bu kümeden kısıtları sağlayan uygun bir model hemen seçilir. Slayttaki şekilde dışta "kabul edilemez performans" bölgesi, içte "iyi modeller kümesi" ve bu kümenin içinde optimum $w^*$ çevresindeki alternatif modeller gösterilmiştir (ekrandan, 00:30:00). Bildiriye göre Rashomon etkisi daha önce tablo verisi ve ikili öznitelikler üzerinde incelenmiş, bilgisayarlı görüde ilk kez bu çalışmada kullanılmıştır.

### 3.5 Rashomon kümesinin hesaplanması

Tanım olarak Rashomon kümesi, eğitim kaybı bir eşiğin ($\theta$) altında kalan bütün iyi ProtoPNet modelleridir. Ama omurga, prototip katmanı ve son katmanın hepsini birlikte ele almak hesaplama açısından çok zordur. Yöntem bu yüzden şu sadeleştirmeyi yapar:

- Omurga ve prototip katmanı sabitlenir, arama yalnız son katman ağırlıkları üzerinde yapılır. Böylece problem çok sınıflı lojistik regresyona indirgenir.
- Optimum son katman ağırlığı bulunur. Bu noktanın çevresinde kayıp fonksiyonu ikinci dereceden Taylor açılımıyla yaklaşık olarak yazılır. Optimumda gradyan sıfır olduğu için geriye Hessian matrisiyle verilen ikinci dereceden terim kalır.
- İkinci dereceden ifade geometrik olarak bir elipsoit tanımlar. Proto-RSet, bu elipsoidin içinde kalan ve eğitim kaybı $\theta$'yı aşmayan alternatif iyi modellerin kümesidir.

> **Ek bilgi (derste anlatılmadı):** Optimum $w^*$ çevresinde $L(w) \approx L(w^*) + \tfrac12 (w-w^*)^\top H (w-w^*)$ yazılır. $L(w)\le\theta$ koşulu $(w-w^*)^\top H (w-w^*) \le 2(\theta - L(w^*))$ biçimini alır. $H$ pozitif tanımlıysa bu bir elipsoittir.

### 3.6 Kullanıcı etkileşimleri

Proto-RSet bir çerçeve (framework) olarak sunulur. Kullanıcıyla etkileşim iki temel işlemle tanımlanır:

- **Prototip kaldırma:** Kullanıcı bir prototipin kullanılmamasını isterse o prototipe ait son katman ağırlığının sıfır olması kısıtı konur. Matematiksel olarak bu, elipsoit biçimli Rashomon kümesinin bir hiperdüzlemle kesişimidir ve sonuç yine bir elipsoittir. Kesişim boş değilse prototip kaldırılır ve model kabul edilebilir performans sınırında kalır.
- **Prototipi zorunlu kılma:** Kullanıcı bir prototipin kararda etkili olmasını isterse ağırlık için bir alt sınır tanımlanır. Bu, Rashomon kümesinin bir yarı uzayla kesişimidir.

Çerçevenin önemli bir avantajı şudur: kullanıcı kısıtı karşılanamıyorsa sistem, bu isteğin performansı düşüreceğini kullanıcıya bildirir. Yani "kaldırmak istediğin prototip aslında model için önemli; kaldırırsan performans düşecek, kabul ediyor musun?" diye bir seçenek sunar.

### 3.7 Deneyler

Yöntem üç veri setinde değerlendirilmiştir: CUB-200 (200 kuş türü), Stanford Cars (araçlar) ve Stanford Dogs (köpek ırkları). Her birinde altı farklı sabit omurga denenmiştir: VGG-16, VGG-19, ResNet-34, ResNet-50, DenseNet-121, DenseNet-161. Toplam 18 kombinasyon vardır.

**Hesaplama süresi.** Proto-RSet bütün kombinasyonlarda 20 dakikadan kısa sürede hesaplanmıştır. Grafikte bu süre, ProtoPNet'in geri bildirim sonrası yeniden eğitim süresiyle karşılaştırılmıştır. Kümenin ilk hesaplanması birkaç dakika sürebilir, ama sonrasında kullanıcı geri bildirimleri saniyeler içinde uygulanır.

**Soru (hoca):** VGG-16 ve VGG-19 daha az katmanlı ağlar. Grafikte ResNet-34 ve ResNet-50'ye geçildiğinde süre derinlikle tutarlı değişmiyor gibi. Bu grafik doğrudan yayından mı alındı? **Cevap:** Evet, yayından alındı. Yazarlar parametre sayısıyla bir karşılaştırma yapmamış, yalnız sürenin kısa olduğunu göstermeye odaklanmışlar. Hoca, bildirinin verdiği sonuçların yalnız kendi iddiasını destekler nitelikte olduğunu belirtti.

**Doğruluk.** Modellerden rastgele prototipler kaldırılmış ve yöntemlerin doğruluğu nasıl koruduğu ölçülmüştür (ekrandan, 00:35:00). Karşılaştırılan yöntemler:

- Proto-RSet.
- Naif kaldırma (yeniden eğitimsiz): kaldırılan prototipin son katman ağırlığı doğrudan sıfırlanır.
- Yeniden eğitimli naif kaldırma: sıfırlamadan sonra son katman ağırlıkları yeniden eğitilir.
- Sert kaldırma (hard removal, yeniden eğitimli): istenmeyen prototip modelden tamamen çıkarılır.
- ProtoPDebug.

Grafikte (test doğruluğu ile kaldırılan prototip sayısı, 0'dan 100'e) Proto-RSet'in eğrisi hemen hemen düz kalır, yani doğruluk büyük ölçüde korunur. Naif kaldırma hızlıdır ama doğruluk düşer. Yeniden eğitimli naif kaldırma doğruluğu daha iyi korur ama zaman maliyeti vardır. ProtoPDebug bu deneyde en kötü performansı göstermiştir. Bildiri bu deney için sayısal tablo vermemiş, yalnız grafiği vermiştir.

**Kullanıcı çalışması.** CUB-200'ün eğitim bölümüne sentetik renkli kareler eklenmiştir: ilk 100 sınıfa sınıfa özgü renkli kareler yerleştirilmiş, son 100 sınıf değiştirilmemiştir. Amaç, modelin kuşun gerçek özellikleri yerine bu yapay kareleri öğrenip öğrenmediğini görmek ve bu prototiplerin kaldırılmasını test etmektir. Bu veride VGG-19 omurgalı bir ProtoPNet eğitilmiştir. Prolific platformundan 31 kullanıcıdan, bir arayüz üzerinden renkli karelere odaklanan prototipleri bulup kaldırmaları istenmiştir. Kullanıcılar ortalama 80 yanıltıcı prototip kaldırmıştır. Sonuçlar:

- Naif yöntem zaman almaz ama doğrulukta ciddi düşüş yaratır.
- ProtoPDebug doğruluğu korur ama ince ayar gerektirdiği için yaklaşık 94 dakika sürer. Etkileşimli kullanım için uygun değildir.
- Yeniden eğitimli naif kaldırma doğruluk kaybını azaltır ama yine yeniden eğitim gerektirir.
- Proto-RSet aynı işlemi yaklaşık 2 dakikada, doğruluğu neredeyse koruyarak yapar.

### 3.8 Öğrencinin uygulaması

Öğrencinin ilk planı birden çok CNN modelinden bir model kümesi kurmaktı. Ama Colab ortamındaki kısıtlar yüzünden deney senaryosunu sadeleştirdi. Amaç, sentetik yanıltıcı ipuçlarının bir sınıflandırıcının kararlarını nasıl etkilediğini ve açıklanabilirlik yöntemlerinin bu etkiyi nasıl görünür kıldığını incelemekti. Deney akışı (ekrandan, 00:40:00):

```text
1. Veri seti: CUB-200-2011
2. Model eğitimi: ResNet-18, 200 sınıfa uyarlanarak eğitildi
3. Confounder ekleme: eğitim görüntülerine sınıfa özgü renkli kareler (bu kez 200 sınıfın hepsine)
4. Test ve değerlendirme: üç test tipi
   - temiz test görüntüleri
   - renkli kareli test görüntüleri
   - aynı kare bölgesi maskelenmiş test görüntüleri
5. Grad-CAM analizi: modelin odaklandığı bölgeler görselleştirildi
6. Confounder Focus Ratio: CFR = confounder bölgesindeki dikkat / toplam dikkat
7. Feedback-retraining: yanıltıcı bölge maskelenerek model yeniden eğitildi (1. adıma dönüş)
```

Grad-CAM, kullanıcı geri bildirimini simüle etmek ve otomatikleştirmek için seçildi. CFR yüksek çıkan sınıflar için "bu bölgeye bakma" geri bildirimi verilmiş sayıldı ve bu sınıflar maskelenerek model yeniden eğitildi.

Sonuçlar:

- Başlangıç modelinin eğitimi yaklaşık 5 dakika, maskeleme sonrası yeniden eğitim de yaklaşık 5 dakika sürdü. Tek bir geri bildirim bile toplam süreyi 10 dakikaya çıkardı. Öğrenci bunu, bildirideki etkileşim darboğazının küçük ölçekte gözlenmesi olarak yorumladı.
- Renkli kareli test görüntüleri ile aynı bölgesi maskelenmiş test görüntüleri arasındaki tahmin değişim oranı: temiz görüntülerle eğitilmiş modelde %2,3, renkli karelerle eğitilmiş (confounded) modelde %16,9, maskeli veriyle yeniden eğitilen modelde %1,8. Yani confounded model sınıfa özgü renkli karelerden belirgin biçimde etkilenmiş, yeniden eğitim bu bağımlılığı azaltmıştır.
- Grad-CAM örneklerinde confounded modelin renkli kareye yakın bölgelere odaklandığı, yeniden eğitilen modelin ise kuşun kendisine odaklanıp doğru tahmin yaptığı görüldü.

Öğrencinin genel değerlendirmesine göre Proto-RSet üç açıdan önemlidir: yorumlanabilirliği pasif bir açıklama aracından kullanıcının müdahale edebildiği bir araca çevirir, bu müdahaleyi yeniden eğitim olmadan yapar ve kullanıcı kısıtının karşılanıp karşılanamayacağını bildirerek modelin kontrolsüz bozulmasını önler (ekrandan, 00:45:00).

Hoca, konunun iyi araştırıldığını, sonuçların kötü olmadığını, ama sürecin yavaş olduğunu ve bunun çalışma ortamının altyapısıyla ilgili olduğunu söyledi.

## 4. MOTIP: Çoklu Nesne Takibini Kimlik Tahmini Olarak Kurmak

### 4.1 Problem

Çoklu nesne takibi (multiple object tracking), çok sayıda hareketli nesnenin zaman boyunca konumlarını izlemek ve kimliklerini karıştırmadan korumaktır. Otonom araçlar, spor analizi, savunma ve İHA sistemleri gibi alanlarda kullanılır.

Probleme dair zorluklar (ekrandan, 00:50:00):

- **Örtüşme ve kaybolma:** Nesneler birbirinin arkasında kalabilir veya kısa süreliğine görüntüden çıkabilir.
- **Kimlik değişimi:** Benzer görünüme sahip nesneler karıştırılabilir ve ID switch oluşabilir.
- **Kalabalık sahneler:** Çok sayıda nesnenin yakın hareket etmesi ilişkilendirmeyi zorlaştırır.
- **Görünüm değişimi:** Nesnenin poz, ışık, ölçek veya yön değişimi takip performansını etkiler.
- **Parçalanmış yörüngeler:** Bir nesnenin takibi kopabilir ve aynı nesne yeni bir kimlikle başlatılabilir.

Örnek görüntü DanceTrack veri setindendi: aynı kıyafetli dansçılar, kenardakiler daha az ışık alıyor. Hoca, herkesin aynı kıyafeti giydiği bu veri setinin problemi çok zorlaştırdığını belirtti.

### 4.2 Yöntem

Bazı yöntemler nesneleri öğrenilmiş sabit etiketler üzerinden ayırt etmeye çalışır. Test sırasında model daha önce görmediği bir nesne ya da hareketle karşılaşınca genelleme sorunu yaşar. MOTIP'te (Multiple Object Tracking as ID Prediction) takip, bağlam içinde kimlik tahmini (in-context ID prediction) olarak kurulur. Nesnenin geçmiş yörüngesi ve görünüm öznitelikleri bağlam olarak kullanılır ve mevcut karedeki tespitler uygun kimliklerle eşleştirilir.

Mimarinin parçaları:

- **ID sözlüğü (ID dictionary):** $K$ adet öğrenilebilir, $C$ boyutlu kimlik gömmesi içerir. Ayrıca görüntüye yeni giren nesneye atanacak özel bir "newborn" tokenı vardır.
- **Dedektör:** DETR tabanlıdır. CNN omurga görüntü özniteliklerini üretir, kodlayıcı bunları işler, çözücü her tespit için bir çıkış gömmesi üretir.
- **Tracklet oluşturma:** Geçmiş karelerdeki ($t-T$'den $t-1$'e kadar) tespit gömmeleri, onlara atanmış kimlik gömmeleriyle birleştirilir (concat). Bu birleşik vektörler tarihsel yörünge (historical trajectory) tokenlarıdır.
- **ID çözücü** (ekrandan, 00:55:00): Bağlamsal yörüngeler farklı uzunlukta ve sayıda olabileceği için transformer çözücü kullanılır. Geçmiş yörüngelere ait tracklet'ler key ve value, mevcut karedeki aktif tespit tracklet'leri query olarak verilir. Çözücü mevcut nesnelerin geçmiş yörüngelerle ilişkisini dikkat mekanizmasıyla öğrenir. Çıkış gömmesi doğrusal bir sınıflandırıcıya aktarılır ve her nesne için bağlam içindeki uygun ID etiketi tahmin edilir.

### 4.3 Veri seti ve metrikler

Bildiride DanceTrack, SportsMOT ve başka veri setleri kullanılmıştır. Öğrenci yalnız DanceTrack ile çalışabildi. Bu veri setinde 100 video vardır: 40 eğitim, 25 doğrulama, 35 test. Eğitim Colab'de yaklaşık 4-5 gün sürdü.

Metrikler:

- **IDF1:** Tahmin edilen kimliklerin gerçek kimliklerle ne kadar tutarlı olduğunu ölçer.
- **HOTA:** Nesne takibi için güncel bir metriktir. Tespit başarısını ve kimlik ilişkilendirme başarısını birlikte değerlendirir.
- **DetA:** HOTA'nın tespit bileşenidir, nesnelerin ne kadar doğru tespit edildiğini ölçer.
- **AssA:** HOTA'nın ilişkilendirme bileşenidir, tespit edilen nesnelerin zaman boyunca doğru yörüngeyle ilişkilendirilip ilişkilendirilmediğini ölçer.
- **MOTA:** Tespit ve takip hatalarını birlikte değerlendiren kapsamlı bir metriktir.
- **Frag (fragmentation):** Takip sırasında yörüngede kopma olup olmadığını ölçer.

Öğrencinin kendi eğitim sonuçları bildirideki DanceTrack sonuçlarına yakın çıktı.

### 4.4 Öğrencinin önerisi ve hocanın itirazı

Öğrenci Markov zincirindeki gibi her adımın önceki adımlardan bilgi taşıdığı fikrinden yola çıktı. Teoride bir nesne çok farklı hareket edebilir, ama pratikte (dans gibi) hareketler sınırlı sayıdadır. Bu yüzden eğitimde, $t$ mevcut kare olmak üzere gelecekteki $t+\Delta$ karesini de kullanmayı önerdi. Geçmiş bağlamdaki her karenin gömmeleri bir LSTM kodlayıcıya verildi, bir bağlam vektörü üretildi ve gelecekteki kareyle çapraz dikkat uygulanarak ek bir kayıp hesaplandı.

> **Hocanın vurgusu:** Akış içinde, zamanda geçmişe dönük kareleri kullanma hakkımız var, ama geleceğe dönük kareleri kullanma hakkımız yok. Gelecekteki kareyi kullanmak modele ipucu vermek gibidir ve fiziksel olarak yapılan işe aykırıdır. Öğrenci bunu yalnız eğitimde kullandığını söyledi; hoca yine de bunun uygun olmadığını belirtti.

Doğrulama sonuçları (ekrandan, 01:00:00):

| Metrik | Base MOTIP | Proposed MOTIP | Fark |
|---|---|---|---|
| HOTA | 63.970 | **64.096** | +0.126 |
| DetA | **75.203** | 74.645 | -0.558 |
| AssA | 54.672 | **55.303** | +0.631 |
| MOTA | **84.407** | 84.268 | -0.139 |
| IDF1 | 68.397 | **68.931** | +0.534 |
| TP | 205071 | **205830** | +759 |
| FN | 20077 | **19318** | -759 |
| FP | **12326** | 13478 | +1152 |
| IDSW | 2704 | **2624** | -80 |
| Frag | **4352** | 4431 | +79 |

Fark sütunu python ile kontrol edildi, tutarlıdır. Doğrulamada tespitte (DetA, MOTA) küçük gerileme, kimlik takibinde (AssA, IDF1, IDSW) küçük iyileşme vardır. TP artmış, FN azalmıştır, ama FP de artmıştır: model kutu atamada daha "cesur" davranmıştır. Frag artmıştır, yani takipte daha çok kopma olmuştur. Test setinde ise model temel modele göre daha kötü sonuç vermiş, yeterince genelleme yapamamıştır.

Öğrencinin tartışma önerileri: gelecekten tek bir kare yerine birkaç karenin özniteliğini birleştirmek; bildiride sade tutulduğu belirtilen ID gömmesi ile DETR gömmesi arasındaki concat yerine başka bir birleştirme yöntemi kullanmak; FP artışı için eşik (threshold) parametrelerini ayarlamak.

Hoca, nesne takibinin, özellikle birbirine çok benzeyen nesneler varken çok zor olduğunu, veri setinin de işi zorlaştırdığını söyledi ve nasıl iyileştirilebileceği üzerine düşünmeye devam etmeyi önerdi.

## 5. Yapay Zekâ Üretimi Görüntülerin Spektral Öğrenmeyle Tespiti

### 5.1 Problem: genelleme sorunu

Çalışmanın amacı, herhangi bir çözünürlükteki görüntünün yapay zekâ tarafından üretilip üretilmediğini tespit etmektir. Gözle bakıldığında üretilmiş görüntü ile gerçek görüntü ayırt edilemeyebilir.

Eski yöntemlerin hatası (ekrandan, 01:20:00): araştırmacılar dedektörleri "bak bu Midjourney'nin hatası, bunu ezberle; bak bu DALL-E'nin hatası, bunu da ezberle" diye eğitiyordu. Piyasaya yepyeni bir model çıktığında (örneğin Flux veya SD3) dedektör bu modelin izini hiç görmediği için onu tanıyamıyor ve "bu resim gerçek" diyordu. Buna makine öğrenmesinde genelleştirme sorunu denir.

### 5.2 Yaklaşım: gerçek görüntülerin spektral yapısını öğrenmek

Bildiri, üreticilerin izlerini ezberlemek yerine gerçek fotoğrafların doğasını öğretir. Model Fourier dönüşümüyle elde edilen frekans gösteriminde gerçek görüntülerin neye benzediğini öğrenir. Bu yapıya uymayan bir görüntü, yeni bir üretici modelden gelse bile yapay olarak işaretlenir. Öğrencinin örneklerinde gerçek bir görüntünün 2B ayrık Fourier dönüşümü pürüzsüz bir yapı gösterirken, üretilmiş bir görüntünün spektrumunda belirgin spektral izler görülüyordu.

Görüntü $X$, yüksekliği $H$ ve genişliği $W$ olan bir dizi olarak alınır ve 2B ayrık Fourier dönüşümüne sokulur.

<!-- BELİRSİZ: Bildirideki 2B DFT formülü yaklaşık 01:22:45'te ekrandaydı; bu ana ait kare yok, slayttaki gösterim doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** Standart 2B ayrık Fourier dönüşümü $F(u,v)=\sum_{x=0}^{H-1}\sum_{y=0}^{W-1} f(x,y)\, e^{-j2\pi\left(\frac{ux}{H}+\frac{vy}{W}\right)}$ biçimindedir. Genlik spektrumu gösterilirken sıfır frekans genellikle merkeze kaydırılır; düşük frekanslar merkezde, yüksek frekanslar kenarlarda olur. Bu yüzden merkezdeki daire düşük frekansları seçer.

### 5.3 Frekans maskeleme

Maskeleme için dairesel bir maske kullanılır. İçi boş bir karton gibi düşünülebilir. Bildiride yarıçap 16'dır, öğrenci görselleştirme için yarıçapı 30 aldı (ekrandan, 01:25:00). Şekilde 200×200'lük bir ızgarada merkezi (100, 100) olan bir daire vardı:

- **Düşük frekans maskesi $(1-M)$:** dairenin içi 1, dışı 0.
- **Yüksek frekans maskesi $M$:** dairenin içi 0, dışı 1.

Frekans matrisi $X$ ile delikli maske matrisi $M$ noktasal (eleman eleman) çarpılır. Yüksek frekanslı görüntü $X \odot M$'nin ters Fourier dönüşümüyle, düşük frekanslı görüntü $X\odot(1-M)$'nin ters Fourier dönüşümüyle elde edilir. Hangi maskenin kullanılacağı rastgele seçilir (öğrencinin anlatımına göre binom dağılımıyla).

### 5.4 Eğitim ve test

Eğitimde yalnız gerçek kameralardan çıkmış görüntüler kullanılır ve öz denetimli öğrenme uygulanır. Sistem bu görüntülerin düşük ya da yüksek frekanslarını rastgele maskeler ve modelden eksik kısmı tahmin etmesini ister. Kullanılan model bir Vision Transformer'dır; görüntüyü bir bütün olarak değil yamalar hâlinde görür. Kayıp küçülene kadar eğitim sürer. Sonunda model gerçek bir görüntünün yapısını öğrenmiş olur.

Testte görüntü gerçekse model onu öğrendiği yapıya uyduğu için gerçek kabul eder. Görüntü yapaysa, hangi üreticiden gelirse gelsin, benzerlik düşük çıkar ve yapay olarak sınıflandırılır.

Eğitim süreci (ekrandan, 01:30:00):

- **Ön eğitilmiş model:** Asıl spektral model (ViT-B/16 Transformer), ImageNet üzerindeki 1,2 milyon resimle önceden eğitilmiş hazır bir model olarak alınıp dondurulmuştur. Yazarlar yalnız kendi ekledikleri SRS, SCV ve SCA modüllerini eğitmiştir.
- **Eğitim döngüsü:** Toplam 35 epoch.
- **Batch boyutu ve optimizasyon:** Batch boyutu 72, AdamW algoritması, $5\times10^{-4}$ öğrenme oranı.
- **Veri çeşitlendirme:** Ezberlemeyi önlemek için rastgele boyutlandırma, kırpma, döndürme, Gauss bulanıklığı, Gauss gürültüsü ve JPEG sıkıştırması.

Test verisinde 360.000 görüntü vardır: 180.000 yapay zekâ üretimi, 180.000 gerçek. Yapay görüntüler 13 farklı üreticiden, gerçek görüntüler 5 farklı kaynaktan gelir. Eğitimde 48 GB'lık bir NVIDIA GPU kullanılmıştır. Bildiriye göre AUC metriğinde yaklaşık %5,5'lik bir artış sağlanmıştır.

### 5.5 Öğrencinin denemesi

Öğrenci hazır modeli Colab'de iki görüntüyle denedi. Gerçek bir fotoğraf 0,36 yapay zekâ skoru alarak gerçek sınıfına, yapay zekâ ile üretilmiş bir görüntü 0,74 skorla yapay sınıfına atandı. Gerçek görüntünün skoru biraz yüksek olsa da sınıflandırma doğruydu.

**Soru:** Görüntüleri neden siyah-beyaz veriyorsun? Model yalnız siyah-beyaz görüntülerle mi çalışıyor? **Cevap:** Veri setinde muhtemelen renkli görüntüler de var. Siyah-beyaz kullanım yalnız öğrencinin Fourier spektrumunu kendi görselleştirmesi içindi.

> **Hocanın vurguları:** İki görüntüyle test yapınca her şey çok güzel görünür; yöntemi çok daha fazla görüntüyle sınamak gerekir. Fourier dönüşümü gibi matematiksel kısımlar hızlı kavranabilir, eksik kalan kodlama tarafı adım adım geliştirilmelidir.

## 6. VGGT: Çok Görüntüden Tek Geçişte 3B Yeniden Oluşturma

### 6.1 Problem

VGGT (Visual Geometry Grounded Transformer), Meta ile Oxford'un ortak çalışmasıdır. Problem bilinen bir problemdir: elimizde bir sahnenin birçok görüntüsü vardır ve sahnenin 3B modelini çıkarmak isteriz. Görüntüler 3B dünyanın 2B izdüşümüdür. Tek fotoğraftan geri dönülemez, ama farklı açılardan çekilmiş çok sayıda fotoğraf varsa teoride sahnenin 3B modeli kurulabilir.

$N$ görüntü vardır, ama hangi kameradan, hangi konumdan ve hangi açıyla çekildikleri bilinmez. Aranan iki şey vardır: cisimleri belirleyen kritik noktaların (köşeler gibi) uzaydaki konumları ve kameraların uzaydaki konumları ile yönelimleri.

### 6.2 Klasik yöntem ve öğrenme yaklaşımı

Klasik yöntem COLMAP'tir. Birkaç görüntüyü alır, sahneye özel geometrik (matematiksel) işlemlerle analiz eder ve 3B sonuç çıkarır. Dezavantajı, her yeni sahne için optimizasyonun baştan yapılması gerektiği ve bunun yavaş olmasıdır. VGGT, görüntüleri alıp doğrudan 3B sonuç veren tek bir fonksiyon $f_\theta$ (bir sinir ağı) öğrenir. Sunumda eğitim aşaması değil, ileri besleme (çıkarım) aşaması anlatıldı.

### 6.3 Matematiksel çerçeve

Aranan kamera pozu (ekrandan, 01:40:00): her kamera bir dönüş $R$ ve bir konum $t$ ile tanımlanır, $(R,t)\in SE(3)$. Slaytta bir sahnenin çevresinde $(R_1,t_1)$, $(R_2,t_2)$, $(R_3,t_3)$ pozlarıyla üç kamera gösterildi. Kamera uzayda üç farklı eksende dönebilir: sağa-sola, yukarı-aşağı ve kendi ekseni etrafında. Bu üç açı $R$ ile, öteleme vektörü $t$ ile gösterilir.

Üçüncü bileşen nokta kimliğidir. Bir kamera bir noktayı gördüğünde, diğer kamerada aynı noktanın hangi piksele düştüğünü anlayabilmek için noktaya bir kimlik vermek gerekir.

Öğrencinin kullandığı veri seti boru görüntülerinden oluşuyordu. Veri seti yalnız görüntüleri değil, kamera konumlarını ve lazer taramasıyla ölçülmüş bütün noktaların konumlarını da veriyordu. Modelin sonucu başka bir koordinat sisteminde çıktığı için iki koordinat sistemi arasında bir dönüşüm bulmak gerekti.

**Soru (hoca):** Kameralar hareketli mi? **Cevap:** Her görüntü ayrı bir konumdan çekilmiş, bitmiş görüntüler elimizde. Aynı sahnenin farklı açılardan çekilmiş $N$ görüntüsü var.

**Soru (hoca):** Sahne dinamik mi? **Cevap:** Hayır, sahnenin statik olduğu kabul edilir. Görüntüler aynı sahnenin farklı yerlerine bakar.

Hoca, kameranın konumu da değiştiği için görüntülerin büyük olasılıkla bir robot üzerindeki kamerayla çekildiğini söyledi. Öğrenci, aynı kameranın farklı yerlerden çekim yapmış olabileceğini belirtti.

### 6.4 İleri besleme akışı

**1. Görüntüyü parçalara böl** (ekrandan, 01:45:00). Görüntü bir piksel ızgarasıdır. Yamalara bölünür, genelde 14×14 piksellik yamalar kullanılır. Bir yama $14 \times 14$ piksel ve 3 renk kanalı olduğu için $14\cdot 14\cdot 3 = 588$ sayıdır. Bu sayılar bir $W$ dönüşümüyle bir token vektörüne çevrilir. Token bir anlam vektörüdür: örneğin yamada parmak varsa ya da parmağın yarısı ve arka plan varsa bunu temsil eder. Öğrenciye göre daha küçük yama daha çok ayrıntı verir ama aşırı uyuma yol açabilir; 14×14 pratikte yaygın bir seçimdir.

**2. Özel tokenlar.** Görüntü tokenlarına her görüntü için bir kamera tokenı ve iki yardımcı ("müsvedde", register) token eklenir. Kamera tokenı, farklı açılardan çekilmiş görüntüler arasındaki ilişkiyi yakalamaya yarar: bir açıda yakın görünen iki cisim başka bir açıda uzak olabilir. Yardımcı tokenlar ise ağırlıklı ortalama işlemlerinin "yazılacağı" ek yerlerdir. Öğrencinin örneğine göre, boş bir duvarı temsil eden bir token çok dolu bölgelerin tokenlarına bakıp onların ağırlıklı ortalamasını alırsa "boş duvar" özelliğini kaybeder; yardımcı tokenlar bu bozulmayı önler.

**3. Dikkat mekanizması.** Her token diğer tokenlara bakar ve onlarla ne kadar ilişkili olduğunu öğrenir. Örneğin parmak tokenları birbirine yüksek ağırlık verir, parmağın bittiği yerdeki ilgisiz bölgeye düşük ağırlık verilir. İlişki yalnız komşu parçalar arasında değil, uzak parçalar arasında da olabilir. Dikkat önce bir görüntünün içinde, sonra farklı görüntüler arasında uygulanır.

> **Ek bilgi (derste anlatılmadı):** Dikkat mekanizmasında her token için sorgu $Q$, anahtar $K$ ve değer $V$ vektörleri üretilir ve çıktı $\mathrm{softmax}(QK^\top/\sqrt{d})\,V$ olarak hesaplanır. Yani her token, diğer tokenların değerlerinin benzerlikle ağırlıklandırılmış ortalamasıdır; yukarıdaki "boş duvar" örneği bu ağırlıklı ortalamadan kaynaklanır.

**4. Çıktılar.**

- Kameralar: her birinin konumu $t$ ve 3B dönüşü $R$.
- Derinlik haritası: her görüntü için piksel başına derinlik.
- Nokta bulutu: kritik noktaların uzaydaki konumları.
- Nokta izleri (tracks): bir kamerada belli bir piksele düşen noktanın diğer kamerada hangi piksele düştüğü. Böylece noktalara kimlik verilmiş olur.

Hazır model ağırlıkları yaklaşık 5 GB'tır ve milyonlarca görüntüyle eğitilmiştir. Öğrenci modeli indirip yalnız çıkarım için kullandı.

> **Ders sonrası not:** Öğrenci 14×14 yamalarla "196 token" elde edildiğini söyledi. 14×14 yamanın piksel boyutudur; token sayısı görüntü boyutuna bağlıdır (görüntü kenarı / 14 değerlerinin çarpımı). 196 değeri büyük olasılıkla 14×14'lük bir yama ızgarasına karşılık gelir ve VGGT'nin kullandığı görüntü boyutunda token sayısı büyük olasılıkla bundan farklıdır.

### 6.5 Sonuçlar

Derinlik haritaları (ekrandan, 01:50:00): üç boru görüntüsü için VGGT'nin tahmin ettiği derinlik haritaları gösterildi. Öğrencinin anlatımına göre uzak bölgeler kırmızı, yakın bölgeler mavi görünüyordu. Duvar yaklaştıkça mavi koyulaşıyor, boruların arasındaki boşluk kırmızı (uzak) görünüyordu. Böylece borular ve aralarındaki boşluk ayırt edilmişti.

> **Ders sonrası not:** Slayttaki metin "sıcak = yakın, soğuk = uzak" diyordu. Ama renk çubuklarında kırmızı en büyük derinlik değerine karşılık geliyordu (üçüncü görüntüde koridorun sonundaki kırmızı bölge 2,5 civarındaydı). Öğrencinin sözlü anlatımı (kırmızı = uzak) renk çubuklarıyla uyumludur; slayttaki ifade büyük olasılıkla ters yazılmıştır.

COLMAP ile karşılaştırma: veri setindeki 80.000 noktanın 3B haritası çıkarıldı. Sahnenin yukarıdan görünümünde VGGT, boşluğu ve boruların bulunduğu bölgeyi ayırt eden bir 3B yapı üretti. COLMAP'te noktalar daha seyrek kaldı.

### 6.6 Tartışma

Öğrenci konuyu, Kaggle yarışmalarında sürekli karşısına çıkan güncel bir araştırma konusu olduğu için seçtiğini söyledi.

Hoca, bölümdeki robotik grubunun otonom robotlarla keşif ve bina haritası çıkarma çalışmalarının buna çok benzediğini söyledi: derinlik haritası çıkararak robot hareketini engelleyecek nesneleri algılamak, etrafından dolaşmak ve ortamın haritasını çıkarmak. Öğrenci yöntemin otonom araçlar gibi risk faktörü yüksek uygulamalar için henüz yeterli olmadığını, iç mekânda ise kullanılabileceğini düşündüğünü söyledi. Hoca bu problemde bilinmeyenin çok olduğunu vurguladı: kameranın konumu ve açısı da bulunmaya çalışılıyor. Robot uygulamalarında ise robot kendi konumunu bilir ve kamera açısını kendisi ayarladığı için onu da bilir; duvarları tespit ederek derinlik haritası üzerinden odaların haritasını çıkarmaya çalışır. Hoca örnek olarak otomatik robot süpürgeleri verdi.

Hoca son olarak öğrencinin konuyu anladığını, ama hazır modeli indirip kullandığını, yöntem üzerine bir uygulama geliştirmediğini belirtti.

## 7. SegEarth-OV: Uydu Görüntülerinde Açık Sözlüklü Anlamsal Bölütleme

### 7.1 Problem ve motivasyon

Bildiri, uydu görüntülerinde açık sözlüklü (open-vocabulary) anlamsal bölütleme yaparak arazi sınıflarını ayırmayı ele alır. Öğrencinin kullandığı veri seti LoveDA'dır ve 7 sınıf içerir. Gerçek dünyada çok daha fazla sınıf vardır ve her zaman yalnız tarla, orman, yol diye ayrım yapılmaz.

Kapalı sözlüklü yöntemlerde önce etiketli veriyle eğitim gerekir. Öğrencinin örneğine göre, bir bölgede arazi sınıflandırması yapmak için eğitilen model başka bir coğrafyada kullanılmak istendiğinde, oradaki koşullar farklı olduğu için verinin yeniden etiketlenmesi ve modelin yeniden eğitilmesi gerekir. Bu zaman ve maliyet demektir. Bildirinin amacı eğitim yapmadan, zaten eğitilmiş modeller üzerinde çalışarak açık sözlüklü bölütleme yapmak ve modelin ilk kez karşılaştığı bir şeyi de en yakın sınıfa atayabilmesini sağlamaktır.

### 7.2 CLIP ve sorunları

CLIP, internetteki çok sayıda görüntüyü onlarla eşleşen metinlerle birlikte kullanarak eğitilmiş bir modeldir. Örneğin bir köpek fotoğrafı ile ona ait metni eşleştirir ve gömme uzayındaki uzaklıklarına bakarak sınıfa karar verir. Etiketsiz verilerden internet ölçeğinde öğrendiği için açık sözlük için uygundur. Ama doğal görüntüler için tasarlanan bu yöntemler uzaktan algılamada yetersiz kalır. Üç temel sorun (ekrandan, 02:00:00):

- **Düşük çözünürlüklü özellik haritası:** ViT patch tokenları kaba ölçeklidir (ViT-B/16'da görüntünün 1/16'sı). İnce sınırlar ve küçük nesneler kaybolur.
- **Bozuk nesne sınırları:** Bina, yol ve su kıyıları gürültülü, dağınık ve gerçek şekle oturmayan biçimde tahmin edilir.
- **Global bias:** CLIP görüntü düzeyinde eğitildiği için patch tokenları yalnız kendi yerel içeriğini değil, bütün sahnenin genel semantik bilgisini de taşır. Bu, özellikle küçük nesnelerde ve karmaşık bölgelerde yanlış sınıflandırmaya yol açabilir.

Uydu görüntülerinde bulutlar, binalar, su ve kıyılar gürültülü görüntülere neden olabilir.

### 7.3 Genel akış

CLIP patch–metin benzerliğine dayalı akış (ekrandan, 02:05:00):

```text
Giriş görüntüsü (CLIP ViT kodlayıcı)
  -> Patch token'ları (+ global CLS token)
  -> Sınıf adları -> metin (prompt + embedding)
  -> Kosinüs benzerliği (her patch <-> her sınıf)
  -> argmax -> maske (piksel sınıf tahmini)
```

CLIP'in öğrenme düzeyi görüntü seviyesindedir, piksel seviyesinde değildir. Bu yüzden bölütleme için görüntü patch'lere ayrılır. Her patch tokenı, sınıf adlarından elde edilen metin temsilleriyle kosinüs benzerliği üzerinden karşılaştırılır. En yüksek benzerlik skorunu veren sınıf o patch'in etiketi olarak atanır.

Yöntemin basamakları (ekrandan, 02:05:00):

- **MaskCLIP:** Ham patch–metin benzerliği. Basit, eğitimsiz bir başlangıç.
- **ClearCLIP:** Son blokta FFN ve artık (residual) bağlantı kaldırılır, daha temiz patch temsilleri elde edilir.
- **Global bias giderme:** Patch temsilinden CLS tokenının yönü çıkarılır, daha yerel bir temsil elde edilir. Çıkarılan miktar bir $\lambda$ katsayısıyla ayarlanır.
- **SimFeatUp:** Düşük çözünürlüklü öznitelikleri yükseltir ve küçük parçalara bölmeden kaynaklanan kayıpları azaltır. Bina, yol, su gibi ince sınırlı sınıfların yüksek çözünürlükte bulunmasını sağlar. Öğrenci bu modülü uygulayamadı.

### 7.4 Değerlendirme ölçütü

Başarı, kesişim/birleşim oranı (IoU) ile ölçülür. Her sınıf için tahmin edilen bölge ile gerçek bölgenin kesişiminin birleşimine oranı hesaplanır. Sınıflar üzerinden ortalaması mIoU'dur (mean Intersection over Union). Öğrenci hesabında doğru pozitifleri, yanlış pozitifleri ve yanlış negatifleri kullandığını anlattı.

> **Ek bilgi (derste anlatılmadı):** Bir sınıf için $\mathrm{IoU}=\dfrac{TP}{TP+FP+FN}$ yazılır. Doğru negatifler bu formüle girmez.

### 7.5 Öğrencinin uygulaması ve sonuçları

Öğrenci ViT'yi farklı patch boyutlarıyla (16, 14 ve daha küçük) denedi. Daha küçük patch'lerle daha iyi sonuç bekliyordu, ama en iyi sonucu 16'lık patch verdi. Daha küçük patch'lerde küçük nesneler ve kenarlar kayboldu, doğruluk düştü.

<!-- BELİRSİZ: Öğrenci denediği patch boyutlarını bir yerde "16, 14 ve 8", başka bir yerde "32, 16 ve 14" olarak söyledi; hangisinin doğru olduğu altyazıdan anlaşılmıyor. -->

Global bias katsayısı $\lambda$ bildiride 0,3'tür. Öğrencide başta 0 çıktı, çünkü ham veriyle çalışılmıştı. Gömmeler normalize edildikten sonra en iyi değer yaklaşık 0,8 çıktı ve örnek sayısı değiştirilse de pek değişmedi. Öğrenci farkın, uygulayamadığı SimFeatUp'tan ve normalizasyon farkından kaynaklanabileceğini düşündü. Çalışma Colab'de A100 ve T4 GPU'larla yapıldı.

Nitel karşılaştırma (ekrandan, 02:10:00): LoveDA üzerinde sütunlar sırasıyla orijinal görüntü, gerçek maske, MaskCLIP, ClearCLIP ve SegEarth-OV benzeri çıktıydı. MaskCLIP çıktıları çok parçalı ve gürültülüydü; ClearCLIP ve SegEarth-OV benzeri çıktılar daha bütünlüklüydü ama baskın sınıflara (yol, tarım) kayıyordu. Tarım alanı en net sınıflandırılan bölgeydi, binalar ve kentsel sahneler daha zordu.

Sınıf bazlı IoU (ekrandan, 02:15:00):

| Sınıf | MaskCLIP | ClearCLIP | SegEarth-OV |
|---|---|---|---|
| background | 11.3 | 1.3 | 1.0 |
| building | 3.3 | 7.5 | 7.9 |
| road | 3.6 | 13.3 | 13.4 |
| water | 17.5 | 30.9 | 31.2 |
| barren | 1.3 | 12.9 | 12.9 |
| forest | 3.0 | 24.4 | 24.7 |
| agriculture | 24.2 | 43.5 | 43.7 |

Slayttaki yoruma göre ClearCLIP ve SegEarth-OV benzeri yöntem water, forest ve agriculture sınıflarında MaskCLIP'i açık ara geçiyor. Building ve background hâlâ düşük: küçük nesneler kaba patch'lerde kayboluyor, background ise net bir sınıf değil. Karışıklık matrisinde tahminler baskın sınıflara (road, agriculture) kayıyor.

Öğrencinin son durumda elde ettiği mIoU yaklaşık 22,18, bildirideki değer ise 36,9'dur. Öğrenci kendi iyileştirmeleriyle değeri yaklaşık 16'dan 22'ye çıkardığını, bildirinin SimFeatUp ile 36'ya ulaştığını söyledi.

> **Ders sonrası not:** Tablodaki SegEarth-OV sütununun yedi sınıf ortalaması python ile 19,26, background hariç altı sınıf ortalaması 22,30 çıkar. Öğrencinin söylediği 22,18 değeri büyük olasılıkla background hariç bir ortalamaya ya da farklı bir ayara karşılık gelir; altyazıdan kesinleştirilemedi.

Ek olarak, farklı bakış açılarındaki uydu görüntülerinde yukarıdan bakılan (top-down) görüntülerde daha iyi sonuç alındığı gösterildi.

**Soru (hoca):** Bunlar intersection over union mı gösteriyor? **Cevap:** Evet. Hoca grafikte birimin ve metrik adının yazılmadığını belirtti.

**Soru (hoca):** Kendi çalışmanla bildiriyi çok ayırmıyorsun; bunlar makalenin mi, senin çalışmanın mı sonuçları? **Cevap:** Gösterilen sonuçlar öğrencinin kendi uygulamasının sonuçlarıdır. Bildiriden farklı olarak SimFeatUp uygulanamadı, gömmeler normalize edildi, farklı ViT'ler denendi ve $\lambda$ taraması yapıldı.

> **Hocanın vurgusu:** Sunumda kendi sonucunla bildirinin sonucu yan yana ve açıkça ayrılarak gösterilmeli. Grafiklerde metriğin adı ve birimi yazılmalı. Hoca, elde edilen örtüşme değerlerinin bildirinin oldukça altında kaldığını da belirtti.

## 8. VGGT için CLAHE ile Ön İşleme

### 8.1 Bildirinin özeti

İkinci VGGT sunumu bildiriyi daha kısa özetledi. Klasik 3B yeniden oluşturmada yinelemeli bir süreç vardır: pikseller arasında eşleşme kurulur, hata oranları ve geometrik tutarlılık hesaplanır, yeterli değilse işlem tekrarlanır. Bu süreç kırılgan ve yavaştır. VGGT hepsini tek bir ileri beslemeli sinir ağında eş zamanlı üretir. Bildirinin hedefleri:

- Metrik ve ölçeklenebilir yoğun derinlik haritası üretmek.
- Kamera görüntüleri arasında göreli pozu bulmak.
- Fotoğraflardan 3B ortamda birbirine karşılık gelen noktaları bulmak.
- Nokta bulutu modeli oluşturmak.

Akış: giriş görüntüleri sabit boyutlu yamalara bölünür (genelde 14×14). Öznitelik çıkarıcı olarak DINOv2 kullanılır; bu, güçlü bir semantik ve geometrik başlangıç sağlar. Transformer blokları iki ardışık katmandan oluşur: kare içi dikkat (intra-frame attention) ve kareler arası dikkat (inter-frame attention). Sonunda çıktılar regresyonla hesaplanır. Öğrenci kayıp fonksiyonunun derinlik, kamera pozu ve izdüşüm terimlerinden oluştuğunu anlattı.

<!-- BELİRSİZ: Kayıp fonksiyonu yaklaşık 02:29:11'de ekrandaydı; bu ana ait kare yok, terimlerin açık biçimi doğrulanamadı. -->

Bildirideki örnekler (ekrandan, 02:30:00): tek görüntü, iki görüntü ve 32 görüntü girişleri için VGGT ("Ours") ile DUSt3R karşılaştırıldı. Tek görüntüden bile VGGT belirli bir derinlik katarken diğer model görüntüyü düz bir resim gibi algılayabiliyor. İki görüntüde VGGT görüntülerin farklı noktalardan çekildiğini anlayıp birleştirebiliyor. Görüntü sayısı arttıkça daha kararlı modeller oluşuyor; 32 görüntüde gerçeğe yakın sonuç alınırken diğer modelde sivri tepelerde hatalar görülüyor. Model doğrudan 3B model değil, nokta bulutu üretir; 3B modele geçiş ek adımlarla yapılır. CoTracker gibi modellerle birlikte kullanıldığında hareketli noktaların akışı da izlenebilir.

### 8.2 Tespit edilen boşluk ve öneri

Öğrenciye göre bildirinin kritik boşluğu düşük kontrast kırılganlığıdır. Örnekler ideal koşullarda çekilmiş iyi fotoğraflardan oluşur. Gerçek dünyada çoğu fotoğrafta çok aydınlık ve çok karanlık bölgeler bir arada bulunur.

Model 1,2 milyar parametreli olduğu için yeniden eğitmek mümkün görünmedi. Bunun yerine modele verilen fotoğrafları iyileştirmek için CLAHE (Contrast Limited Adaptive Histogram Equalization) kullanıldı. Derste görülen düz histogram eşitleme seçilmedi, çünkü aşırı parlak fotoğraflarda parlamayı daha da artırabilir. CLAHE fotoğrafı parçalara bölüp her parçada kontrastı bir sınırla eşitler; böylece gürültüyü artırmadan aşırı parlamayı önler ve gölgelerde kalan dokuları VGGT için daha görünür kılar. Öğrencinin beklentisi, ön işlemenin çıkarım süresine yalnız milisaniyeler eklemesiydi.

Uygulama adımları:

```text
1. RGB görüntü LAB uzayına çevrilir
   - L: parlaklık, A ve B: rengin iki boyutlu düzlemdeki konumu
2. Yalnız L kanalı alınır (parlaklık izole edilir)
3. L kanalına CLAHE uygulanır: clip limit = 3, ızgara = 8x8
   (VGGT'deki gibi 14x14 ızgara da kullanılabilir)
4. İyileştirilmiş görüntüler VGGT'ye verilir
```

### 8.3 Sonuçlar

Öğrenci kendi çektiği, farklı açılardan bir deniz kabuğu fotoğraflarını kullandı. CLAHE uygulanmış fotoğraf insan gözüne daha az doğal görünse de derinlik ve keskinlik açısından sistem için daha iyiydi. Derinlik haritası karşılaştırmasında (ekrandan, 02:35:00) orijinal hatta düşük kontrastlı bölgelerde bulanık kenarlar, CLAHE destekli hatta keskin sınır hatları ve daha fazla doku vardı. Ancak derinlik ortalamaları arasındaki fark yaklaşık 0,04 ile beklenenden küçüktü. Doku (texture) uygulanamadığı için nokta bulutları yalnız noktalar olarak gösterildi.

Çalışma süresi ölçümleri (ekrandan, 02:40:00):

| Ölçüm | Orijinal | CLAHE |
|---|---|---|
| Test 1 | 24.6 sn | 21.4 sn |
| Test 2 (çoklu çalıştırma ortalaması) | 25.11 sn | 23.6 sn |
| Test 3 (sıra değiştirilerek, önce CLAHE) | 21.8 sn | 16.8 sn |

Slaytta üç kutunun da "Test 1" diye etiketlendiği görülüyordu; sıralama öğrencinin anlatımından kuruldu. Öğrenci önce tek ölçüm yaptı, CLAHE daha hızlı çıkınca 5-10 tekrarlı ortalamaya geçti. Sonra önbellek etkisini dışlamak için çalıştırma sırasını değiştirdi. Her durumda CLAHE'li akış daha kısa sürdü. Öğrencinin yorumu, modelin iyileştirilmiş görüntülerden özellik çıkarımını daha kolay yaptığı ve bu yüzden daha az süre harcadığıdır.

> **Ders sonrası not:** Öğrenci hızlanmayı %20-25 olarak özetledi. Ekrandaki ölçümlerden hesaplanan süre azalmaları sırasıyla %13,0, %6,0 ve %22,9'dur (python ile). Yalnız üçüncü ölçüm bu aralığa yakındır; öğrencinin kendisi de sonucu doğrulamak için daha fazla test yapmayı düşündüğünü söyledi.

**Soru (hoca):** Bildiride CLAHE kullanılmadan mı yapılmıştı? **Cevap:** Evet, CLAHE'yi öğrenci ekledi; katkısı bu ön işleme adımıdır.

**Soru (hoca):** Sonuçları tek bir resim üzerinden mi verdiniz? **Cevap:** Hayır, her test farklı açılardan çekilmiş birden çok fotoğraftan 3B model oluşturan bir testtir; bir modelin oluşması yaklaşık 25 saniye sürer.

**Soru (hoca):** Deniz kabuğu görüntüsü ışık koşullarından dolayı iyi çıkmamış gibi; orijinal fotoğraf zaten çok net olsaydı CLAHE'nin etkisi yine bu kadar belirgin olur muydu? Bildirideki veri setindeki görüntülerle denediniz mi? **Cevap:** Hayır, gerçek koşullarda CLAHE gerektiğini düşündüğü için kendi fotoğraflarını çekti. Hoca bildirinin veri setiyle de karşılaştırma yapmasını önerdi.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi. Aşağıdaki sorular hocanın sunumlar sırasında sözlü olarak sorduklarıdır.

**1.** (derste sözlü, 00:19:47) Düşük ışık iyileştirme uygulamasında test görüntülerini neden parçalara (patch) böldünüz? Bunun sonuca etkisi ne oldu?

> **Cevap (derste verildi):** Görüntünün tamamı belleğe sığmadığı için bölündü. Her parça farklı derecede aydınlatıldı ve birleşim yerlerinde çizgiler kaldı. Bildiri ise testte görüntünün tamamını kullanır. Hoca bölmeden denemeyi önerdi.

**2.** (derste sözlü, 00:35:07) Proto-RSet'in hesaplama süresi grafiğinde VGG ağlarından ResNet ağlarına geçerken süre ağ derinliğiyle tutarlı değişmiyor gibi. Bunun nedeni nedir?

> **Cevap (derste verildi):** Grafik doğrudan yayından alınmıştır. Yazarlar parametre sayısı ya da derinlikle bir karşılaştırma yapmamış, yalnız sürenin 20 dakikanın altında kaldığını göstermeye odaklanmıştır.

**3.** (derste sözlü, 00:58:17) Çoklu nesne takibinde eğitim sırasında gelecekteki $t+\Delta$ karesini kullanmak uygun mudur?

> **Cevap (derste verildi):** Hayır. Akış içinde geçmiş kareler kullanılabilir, gelecekteki kareler kullanılamaz. Gelecekteki kareyi kullanmak modele ipucu vermek gibidir ve gerçek çalışma koşuluna aykırıdır.

**4.** (derste sözlü, 01:23:50) Fourier spektrumlarını neden siyah-beyaz gösteriyorsunuz? Model yalnız gri tonlu görüntülerle mi çalışıyor?

> **Cevap (derste verildi):** Siyah-beyaz gösterim yalnız öğrencinin kendi görselleştirmesi içindi; veri setinde renkli görüntüler de vardır.

**5.** (derste sözlü, 01:42:06 ve 01:43:06) VGGT probleminde kameralar hareketli mi, sahne dinamik mi?

> **Cevap (derste verildi):** Her görüntü farklı bir konumdan çekilmiştir, yani kamera pozu görüntüden görüntüye değişir. Sahne ise statik kabul edilir.

**6.** (derste sözlü, 02:13:15) Bölütleme sonuç grafiğindeki değerler hangi metriği gösteriyor?

> **Cevap (derste verildi):** Kesişim/birleşim oranını (IoU) gösteriyor. Hoca grafikte metrik adının ve birimin yazılması gerektiğini belirtti.

**7.** (derste sözlü, 02:39:58) Orijinal fotoğraf zaten iyi aydınlatılmış ve net olsaydı, CLAHE ön işlemesinin VGGT sonucuna etkisi yine belirgin olur muydu?

> **Çözüm (derste verilmedi):** Öğrenci bunu denemediğini söyledi. Hoca bildirinin kendi veri setindeki görüntülerle de karşılaştırma yapılmasını önerdi. Soruyu kesinleştirmek için aynı sahnelerin iyi ve kötü ışıklı sürümlerinde CLAHE'li ve CLAHE'siz derinlik ile poz hataları ölçülmelidir.

## Dersin Toparlaması

Bu derste altı öğrenci güncel bilgisayarla görme bildirilerini ve kendi uygulamalarını sundu. Konular düşük seviyeli görüntü iyileştirmeden (HVI renk uzayı ve CIDNet, CLAHE) yorumlanabilir sınıflandırmaya (ProtoPNet ve Rashomon kümesine dayalı Proto-RSet), zamansal ilişkilendirmeye (MOTIP ile kimlik tahmini olarak nesne takibi), spektral analize (Fourier maskelemeyle yapay görüntü tespiti), çok görüntülü geometriye (VGGT ile kamera pozu, derinlik ve nokta bulutu) ve görüntü–metin modelleriyle açık sözlüklü bölütlemeye (CLIP tabanlı SegEarth-OV) kadar geniş bir alanı kapsadı. Ortak bir tema, büyük önceden eğitilmiş modellerin yeniden eğitilmeden kullanılması ya da yalnız küçük bir bölümünün uyarlanmasıydı: Proto-RSet yalnız son katmanda çalışıyor, SegEarth-OV CLIP'i eğitimsiz kullanıyor, spektral dedektör dondurulmuş bir ViT üzerine modül ekliyor, CLAHE önerisi ise 1,2 milyar parametreli VGGT'ye dokunmadan girdiyi iyileştiriyor.

Hocanın sunumlar boyunca verdiği yöntemsel uyarılar da dersin önemli bir parçasıdır: takipte gelecekteki bilgiyi kullanmamak, sonuçları yeterince çok örnekle sınamak, ön işlemenin etkisini temiz veride de karşılaştırmak, kendi sonuçlarını bildirinin sonuçlarından açıkça ayırmak ve grafiklerde metrik ile birimi yazmak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
