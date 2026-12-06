# Ders 8 Genişletilmiş Notu: Proje Sunumları: DarkIR, MCADS Decoder, nnWNet ve GCNet

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Sunum 1: Düşük Işıkta Görüntü Onarımı (DarkIR)
- 3. Sunum 2: Tıbbi Görüntü Bölütlemede Çözücü Tasarımı (MCADS Decoder)
- 4. Sunum 3: Biyomedikal Bölütlemede Paralel Hibrit Mimari (nnWNet)
- 5. Sunum 4: Gerçek Zamanlı Anlamsal Bölütleme (GCNet)
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders, dönem projelerinin sunulduğu bir oturumdur. Her öğrenci güncel bir bilgisayarla görme bildirisi seçti, bildirinin problemini ve yöntemini anlattı, sonra yöntemi kendi ortamında yeniden üretmeye (reproduction) çalıştı ve elde ettiği sonuçları bildirideki sonuçlarla karşılaştırdı. Dört sunum yapıldı: biri düşük ışıkta görüntü onarımı, ikisi tıbbi görüntü bölütleme, biri gerçek zamanlı anlamsal bölütleme üzerineydi. Hoca her sunumdan sonra yöntemin eğitim verisini, sonuç tablolarının nasıl okunacağını ve yeniden üretimdeki farkların nedenini sordu.

## 2. Sunum 1: Düşük Işıkta Görüntü Onarımı (DarkIR)

### 2.1 Problem

Düşük ışıklı görüntü onarımı ilk bakışta yalnız parlaklığı artırma problemi gibi görünür, ama daha karmaşıktır. Düşük ışıkta aynı anda üç bozulma oluşur (ekrandan, 00:05:00): düşük aydınlatma, gürültü ve hareket bulanıklığı. Kamera yeterli ışık alamayınca pozlama süresi uzar; özellikle tripod kullanılmadan elde yapılan çekimlerde bu uzun pozlama hareket bulanıklığına yol açar. Sensör az ışık aldığı için de gürültü artar.

Problemi zorlaştıran asıl nokta bu bozulmaların birbirinden bağımsız olmamasıdır. Görüntünün parlaklığı artırılınca gürültü daha görünür hâle gelir. Bulanıklık giderilmeye çalışılırken doğal olmayan kenarlar ve yapay ayrıntılar üretilebilir. Bu yüzden başarılı bir model yalnız görüntüyü aydınlatmamalı, yapıları, ayrıntıları ve görsel kaliteyi de korumalıdır. DarkIR bu nedenle problemi bir düşük ışık iyileştirme problemi olarak değil, daha genel bir görüntü onarımı (image restoration) problemi olarak ele alır: hedef, daha parlak olmanın yanında daha temiz, daha keskin ve hedef görüntüye yapısal olarak daha yakın bir çıktıdır.

Bu bakıştan iki ihtiyaç doğar: karanlık görüntüden daha anlamlı bir temsil çıkarmak ve bu temsilden görüntüyü yeniden kurarken ayrıntıları olabildiğince korumak. Kodlayıcı-çözücü (encoder-decoder) yapısı bu iki ihtiyaca göre kurulmuştur: kodlayıcı temsil çıkarmaya ve aydınlatmayı düzeltmeye, çözücü temsili görüntüye dönüştürüp ayrıntıyı geri kazanmaya odaklanır.

**Soru:** Bu modeli eğitirken karanlık görüntünün yanında aydınlık ve keskin karşılığının (eşli görüntünün) bulunması gerekiyor mu? Yöntemler bu açıdan ikiye ayrılıyor. **Cevap:** Evet, bu çalışmada her girdi için bir hedef görüntü (ground truth) vardır ve eğitimde kullanılır.

### 2.2 Genel Mimari

DarkIR, U-Net benzeri bir kodlayıcı-çözücü yapısındadır. Girişte düşük kaliteli bir RGB görüntü vardır. Kodlayıcı görüntüyü öznitelik uzayına taşır; çözünürlüğü azaltırken kanal sayısını artırır. Bunun amacı modelin yalnız küçük piksel bölgelerine değil, görüntünün daha geniş bir kısmına bakarak karar vermesidir. Çözücü bu temsili tekrar yüksek çözünürlüklü görüntüye dönüştürür ve hem aydınlatılmış hem bulanıklığı giderilmiş bir çıktı üretir. Atlama bağlantıları (skip connection) çözücünün görüntünün yapısal özelliklerinden haberdar olmasını sağlar. Kodlayıcıdaki bloklara EBlock, çözücüdeki bloklara DBlock denir.

### 2.3 Kodlayıcı Bloğu (EBlock)

EBlock iki modülden oluşur (ekrandan, 00:10:00):

- SpAM modülü (Spatial Attention Module): LN, 3×3 derinlemesine (depthwise) evrişim, 1×1 evrişim, 3×3 derinlemesine evrişim, Simple Gate, SCA, 1×1 evrişim ve girişle toplanan bir artık (residual) bağlantı.
- MLP modülü (Frequency MLP): LN, FFT; genlik (amplitude) kolu 1×1 evrişim, Leaky ReLU ve 1×1 evrişimden geçer; faz (phase) kolu değiştirilmeden taşınır; iki kol IFFT ile uzamsal alana döner; ardından bir çarpma ve artık toplama gelir.

SpAM uzamsal bilgiyi işler: piksel komşuluklarını ve görüntü içindeki yapısal ilişkileri öğrenir. İçindeki Simple Gate kanalları iki parçaya böler ve iki parçayı eleman eleman çarpar; böylece kanal sayısı yarıya iner. Klasik bir aktivasyon fonksiyonu gibi çalışır, ama daha hafif bir kapılama (gating) mekanizmasıdır. Basitleştirilmiş kanal dikkati (Simplified Channel Attention, SCA) hangi kanalın daha önemli olduğunu öğrenir; böylece her kanal eşit kullanılmaz, örneğin bir kanal aydınlatmayla, bir başkası yapısal özellikle ilişkili olabilir.

EBlock'un en önemli parçası frekans MLP modülüdür, çünkü aydınlatmayla ilgili işlem burada yapılır. Öznitelik Fourier uzayına dönüştürülünce genlik ve faz olmak üzere iki bileşen elde edilir. Çalışma, aydınlatma bilgisinin daha çok genlikle ilişkili olduğunu varsayar; bu yüzden yalnız genlik işlenir, faz olduğu gibi bir sonraki katmana iletilir. Sonuç olarak kodlayıcı çözünürlüğü düşüren klasik bir bölüm değil, düşük ışık koşullarında anlamlı ve kullanılabilir bir temsil öğrenen bir yapıdır.

> **Ek bilgi (derste anlatılmadı):** Bir görüntünün Fourier dönüşümünde genlik spektrumu daha çok genel parlaklık ve kontrast gibi küresel özellikleri, faz spektrumu ise kenarların ve yapıların konumunu taşır. Bu yüzden fazı koruyup genliği değiştirmek, yapıyı bozmadan parlaklığı düzeltmenin bilinen bir yoludur.

### 2.4 Çözücü Bloğu (DBlock)

Kodlayıcı tarafında daha çok aydınlatma problemi çözülür; çözücü tarafında temsil yüksek çözünürlüğe getirilir ve bulanıklık azaltılır. Ama yalnız çözünürlüğü artırmak yetmez; görüntünün ayrıntıları, kenarları ve yapısal özellikleri de geri kazanılmalıdır.

DBlock içinde DiSpAM yapısı vardır. DiSpAM farklı genişleme (dilation) oranlarına sahip derinlemesine evrişim dallarını kullanır. Amaç, modelin farklı ölçeklerde çevre bilgisi toplayabilmesidir: küçük genişleme oranları yerel ayrıntıyı, büyük genişleme oranları daha geniş ölçekteki ilişkileri yakalar. Onarım probleminde bu önemlidir, çünkü bazı bozulmalar yalnız yakın komşuluk bilgisiyle giderilemez; model hem küçük ölçekli ayrıntıya hem geniş sahne yapısına bakmalıdır.

Çözücüde ayrıca Gated FFN kullanılır: önce kanal boyutu genişletilir, ardından Simple Gate ile seçici bir dönüşüm uygulanır, sonra kanal boyutu tekrar azaltılır. Böylece çözücü gelen temsili doğrudan büyütmek yerine daha kontrollü ve seçici bir biçimde görüntüye dönüştürür.

### 2.5 Kayıp Fonksiyonu

Tek bir kayıp yerine birden fazla bileşenli bir kayıp kullanılır, çünkü görüntü onarımında tek bir kayıp görüntü kalitesini tam temsil edemez. Yalnız piksel farkını azaltmak görsel olarak iyi bir çıktıyı garanti etmez; piksel farkı daha çok renk ve parlaklıkla ilgilidir, yapısal özellikleri korumayı sağlamaz. Kayıp şöyledir (ekrandan, 00:15:00):

$$L=\lambda_p L_{pixel}+\lambda_{pe}L_{percep}+\lambda_{ed}L_{edge}+L_{lol},\qquad \lambda_p=1,\ \lambda_{pe}=10^{-2},\ \lambda_{ed}=50$$

- Piksel kaybı ($L_{pixel}$): çıktı ile hedef arasındaki piksel düzeyindeki farkı azaltır; renk, parlaklık ve yoğunluk değerlerinin hedefe yaklaşmasını sağlar.
- Algısal kayıp ($L_{percep}$, perceptual loss): iki görüntünün üst düzey öznitelikler bakımından benzemesini hedefler; yalnız piksel değerlerine değil algısal benzerliğe katkı verir.
- Kenar kaybı ($L_{edge}$): kenar bilgisinin ve ince ayrıntıların korunmasına yardım eder.
- $L_{lol}$: kodlayıcının ara çıktısını denetler. Böylece kodlayıcı yalnız soyut öznitelik üretmez, onarım açısından anlamlı bir ara temsil de üretir.

Bu kayıplar birlikte modelin piksel doğruluğu, yapısal kalite ve algısal görünüm açısından dengeli öğrenmesini sağlar.

### 2.6 Veri Seti ve Deney Kurulumu

Veri seti LOLBlur'dur. Girdiler düşük ışıklı, gürültülü ve bulanık; hedefler daha aydınlık ve keskin referans görüntülerdir. 10.200 eğitim ve 1.800 test görüntüsü vardır; doğrulama için eğitim verisinin bir kısmı ayrıldı. Veri setinin önemli tarafı problemle uyumlu olmasıdır: yalnız karanlık görüntüyü aydınlatmayı hedefleyen bir veri seti değildir, içinde bulanıklık da vardır.

Yeniden üretim Google Colab'de, A100 ve zaman zaman daha yeni bir GPU ile yapıldı. Hedef, bildirideki orta boy modele (DarkIR-m) olabildiğince yakın bir kurulumdu. Görüntülerden rastgele 384×384 kırpmalar alındı ve döndürme gibi temel veri çoğaltma yöntemleri kullanıldı; böylece model döndürülmüş görüntülere karşı daha dayanıklı olur. Bildirideki gibi AdamW optimizasyon algoritması ve kosinüs öğrenme oranı planlayıcısı (cosine scheduler) kullanıldı; öğrenme oranı iterasyon arttıkça kademeli olarak düştü.

### 2.7 Karışık Duyarlıkta Taşma Sorunu

Otomatik karışık duyarlık (AMP) ile FP32 işlemler FP16 olarak çalıştırılıp eğitim hızlandırılabilir. Ancak frekans MLP modülündeki Fourier işlemlerinde taşma oluştu ve NaN değerler ortaya çıktı. Çözüm, bu bileşeni FP32'de hesaplayıp geri kalan işlemleri FP16'da yapmaktı; böylece hem hız kazanıldı hem NaN ve taşma sorunu giderildi.

### 2.8 Metrikler ve Sonuçlar

Eğitim boyunca doğrulama kümesinde PSNR ve SSIM izlendi. PSNR, çıktının hedefe piksel düzeyinde ne kadar yakın olduğunu ölçer; yüksek PSNR düşük piksel hatası demektir. SSIM yapısal benzerliği, yani parlaklık, kontrast ve yapı açısından benzerliği ölçer. Eğitimde SSIM düzenli arttı, PSNR ise dalgalı seyretti. Bu beklenebilir, çünkü küçük parlaklık ve renk farkları PSNR değerini kolayca değiştirir.

> **Ek bilgi (derste anlatılmadı):** PSNR, $\mathrm{PSNR}=10\log_{10}\left(\mathrm{MAX}^2/\mathrm{MSE}\right)$ ile tanımlanır; ortalama karesel hataya dayandığı için tüm görüntüye yayılan küçük bir parlaklık kayması bile değeri belirgin biçimde düşürür. SSIM ise yerel pencerelerde ortalama, varyans ve kovaryansı karşılaştırdığı için böyle küresel kaymalara daha az duyarlıdır.

Sonuçlar (ekrandan, 00:20:00):

| Yöntem | Param. (M) | PSNR ↑ | SSIM ↑ |
|---|---|---|---|
| LEDNet | 7,40 | 25,74 | 0,850 |
| FFTformer | 16,60 | 26,86 | 0,819 |
| Restormer | 26,10 | 27,27 | 0,838 |
| DarkIR-m (bildiri) | 3,31 | 27,00 | 0,885 |
| DarkIR-m (yeniden üretim, 90K iterasyon) | 3,30 | 26,58 | 0,868 |

Yeniden üretilen model yaklaşık 3,30M parametrelidir, bildirideki 3,31M'ye çok yakındır. 90K iterasyonla 26,58 PSNR ve 0,868 SSIM elde edildi; bildiride 27,00 ve 0,885 vardır. Bildiride 200K iterasyon yapılmıştır; yani yeniden üretimde bildirinin yarısından az iterasyon yapılabildi ($200/90\approx 2{,}2$). Eğitim 24 saati aştığı için daha fazlası yapılamadı ve fark büyük olasılıkla buradan kaynaklanır.

Görsel sonuçlarda solda girdi, ortada model çıktısı, sağda hedef görüntü vardı. İyileşme belirgindi, ama bazı çıktılarda hafif bulanıklık kaldı. Üç satırdaki görüntüler aynı modelin, bir videodan alınmış ve birbirine çok benzeyen test karelerindeki çıktılarıdır.

Hoca sonuçları yorumlarken modelin SSIM'de tabloda ikinci sırada olduğunu belirtti. Tabloda en üstteki LEDNet yaklaşık iki kat ($7{,}40/3{,}30\approx 2{,}2$), FFTformer yaklaşık beş kat parametreye sahiptir. Yaklaşık 3M parametreli yeniden üretilen model, LEDNet'i iki metrikte de geçmiş; FFTformer'a göre PSNR'de biraz geride, SSIM'de öndedir.

### 2.9 Ablasyon Deneyleri

İki kayıp değişikliği denendi:

- Frekans kaybı: model zaten Fourier dönüşümünden sonra frekans bileşenini işlediği için, kayba bir frekans bileşeni eklemenin bu tarafı daha iyi öğreteceği düşünüldü. Sonuç tersine çıktı: temel modele göre PSNR, SSIM ve LPIPS kötüleşti; hipotez doğrulanmadı.
- Charbonnier kaybı: bazı bölümlerde kaybın daha yumuşak azalmasını sağladı ve PSNR temel modele yakın çıktı. Süre kısıtı nedeniyle yalnız 30K iterasyon yapılabildi; daha uzun eğitimle temel modeli geçebileceği düşünülüyor.

> **Ek bilgi (derste anlatılmadı):** Charbonnier kaybı $\sqrt{(x-y)^2+\varepsilon^2}$ biçimindedir; sıfır civarında karesel, büyük hatalarda L1 gibi davranan, türevlenebilir bir L1 yaklaşımıdır. LPIPS ise derin ağ özniteliklerine dayalı bir algısal uzaklıktır ve küçüldükçe iyidir.

## 3. Sunum 2: Tıbbi Görüntü Bölütlemede Çözücü Tasarımı (MCADS Decoder)

### 3.1 Tıbbi Bölütlemenin Zorlukları

Bu bildiri, tıbbi bölütleme modelleri için önerilmiş yeni bir çözücü (decoder) türünü, MCADS'i anlatır. Tıbbi tarafta dört temel problem vardır:

- Veri azlığı: piksel düzeyinde maske hazırlamak pahalıdır, bu yüzden veri setleri az örnek içerir.
- Belirsiz sınırlar: bazı yapıların sınırları birbirine çok yakındır ve her örnekte net değildir.
- Sınıf dengesizliği: örneğin elektron mikroskobu (EM) veri setinde yalnız mitokondri maskelenmiştir, ama arka planda çok sayıda hücre içi yapı vardır; model arka plana kayabilir.
- Alan (domain) farkı: histopatoloji ve elektron mikroskobu görüntüleri benzer görünse de yapıları ve görüntü karakteristikleri farklıdır.

### 3.2 Bildirinin Fikri ve Mimari

Bildiri çözücüye farklı bir bakış getirir. Çözücü, kodlayıcıdan aldığı bilgiyle yalnız görüntüyü büyüten bir katman değil, bilgiyi seçen, önem sırasına göre filtreleyen ve sonuca katkı veren bir katman olarak düşünülür. Böylece özellikle sınır ayrıntılarının daha iyi geri kazanılması hedeflenir. Temel bir çözücü daha çok çözünürlüğü geri kazandırır; MCADS ise önemli öznitelikleri seçer, kodlayıcıdan gelen bilgiyi buna göre düzenler ve çözünürlüğü geri kazandırır.

Mimari iki parçadan oluşur (ekrandan, 00:30:00): değiştirilmiş bir U²-Net kodlayıcı ve MCADS çözücü. Kodlayıcı beş aşamalıdır (Stage 0-4; çözünürlük 1/2, 1/4, 1/8, 1/16 ve 1/32'ye iner). Çözücü DSUB, EUB, CASAB ve RLAB bloklarından oluşur ve her seviyede bir 1×1 evrişimle ara çıktı (D1-D5) üretir:

- RLAB: kodlayıcıdan atlama bağlantısıyla gelen bilgiyi, çözücüde daha önceki seviyelerden gelen bilgiyle daha uyumlu hâle getirir. Karede içinde bir dikkat (V, Q, K ve softmax) yapısı görünür.
- CASAB: kanal dikkati (CAM) ve uzamsal dikkat (SAM) bölümleriyle özellikle sınır bilgisi için daha önemli öznitelikleri öne çıkarır.
- DSUB ve EUB: büyütme (upsampling) blokları; DSUB derinlikten uzaya (depth-to-space) dönüşüm, EUB 2 kat büyütme kullanır.

Bildiride kodlayıcı tarafı ayrıntılı anlatılmamıştır; U²-Net tabanlı kodlayıcıya çözücüyle uyum için küçük değişiklikler yapılmıştır.

### 3.3 Veri Setleri ve Metrikler

Bildiride dört veri seti vardır. Üçü hem eğitim hem test için kullanılır, TNBC yalnız test içindir:

- MoNuSeg: H&E (hematoksilen-eozin) boyalı patoloji görüntüleri, hedef hücre çekirdeği.
- DSB2018: boyalı görüntüler ve boyasız, gri tonlu mikroskop görüntüleri; hedef yine hücre çekirdeği.
- EM: yalnız elektron mikroskobu görüntüleri, boyasız; hedef mitokondri.
- TNBC: MoNuSeg gibi boyalı ve hedefi çekirdek olan bir veri seti; diğer veri setleriyle eğitilen modeller burada test edilir.

Bildiri kendi çözücüsünü U-Net, DeepLab ve U-Net++ gibi çözücülerle ve en iyi bilinen (SOTA) sonuçlarla karşılaştırmış, neredeyse her metrikte daha iyi çıkmıştır. Özellikle Hausdorff uzaklığında bütün yöntemlerden düşük değer almıştır. Bu metrik sınır hassasiyetini ölçer ve bildirinin asıl amacı da bu metrikteki iyileşmedir. Sunumda her metrik için bildirinin sonucu o metriğin en iyi rakibiyle karşılaştırıldı.

**Soru:** Hausdorff uzaklığı ne kadar küçükse o kadar mı iyi? Dice ve IoU ise büyüdükçe iyi; o zaman tablodaki pozitif farklar modelin diğerlerinden ne kadar iyi olduğunu mu gösteriyor? **Cevap:** Evet. Hausdorff uzaklığı küçüldükçe, Dice ve IoU büyüdükçe sonuç iyidir; sağdaki uzaklık metriklerinde de model daha başarılıdır.

> **Ek bilgi (derste anlatılmadı):** Hausdorff uzaklığı, tahmin edilen sınırdaki her noktanın gerçek sınıra en yakın uzaklıkları arasındaki en kötü durumu ölçer; HD95 aykırı noktaların etkisini azaltmak için en büyük değer yerine 95. yüzdelik değeri kullanır. ASD (ortalama yüzey uzaklığı) ise bu uzaklıkların ortalamasıdır.

### 3.4 Yeniden Üretim: Veri Besleme Protokolleri

Yeniden üretimde ResNet-18 kodlayıcı ile üç farklı çözücü (U-Net, U-Net++, DeepLabV3+) kullanıldı. Amaç, farklı eğitim ve test protokollerinde sonuçların nasıl değiştiğini görmekti. Görüntülerin bir kısmı 1024×1024 ve daha büyük olduğu için ekran kartının belleğine sığmıyordu. İki protokol denendi (ekrandan, 00:35:00):

- Resize: görüntüler büyük kenarı 256 olacak şekilde küçültüldü (hepsi kare değildi). Eğitimde döndürme gibi çevrim içi veri çoğaltma kullanıldı. Testte iki yol ayrı değerlendirildi:
  - Direct: küçük görüntülerle eğitilen model, tam boyutlu (örneğin 1024×1024) test görüntüsüne doğrudan uygulandı.
  - Resize-restore: test görüntüsü de 256 ölçeğine küçültüldü, çıktı aynı oranla tekrar büyütülüp asıl boyutta maskeyle karşılaştırıldı.
- Patch: 256×256 yama, stride 128 ile kaydırılarak eğitim yapıldı; testte görüntü olduğu gibi verildi. Amaç yerel ayrıntıyı koruyup daha yüksek ve kararlı sonuç almaktı.

Deney akışı önce basit resize kurulumu, sonra performansı artırmak için patch protokolüdür.

### 3.5 Sonuçlar ve Yorumu

Resize protokolünde resize-restore, direct kullanıma göre sonuçları belirgin biçimde artırdı. Buradan, model eğitildikten sonra nasıl kullanıldığının da çok önemli olduğu görülür. En dikkat çekici değişim EM veri setindeydi: direct kullanımda IoU yaklaşık 14,77 iken resize-restore ile yaklaşık 62'ye çıktı (değerler altyazıdan). EM görüntülerinde mitokondriler maskelenmiştir ama arka plan yoğun ve karmaşıktır. MoNuSeg'de ise hücre çekirdekleri görüntünün büyük bir kısmını kaplar ve arka planda çekirdekler dışında pek bir şey yoktur; DSB2018'de de arka plan çekirdeklerden belirgin biçimde ayrılır.

Hoca burada küçük nesne meselesine dikkat çekti: bulunmaya çalışılan çekirdekler ve mitokondriler zaten küçük nesnelerdir. 1024×1024 görüntüyü 4 kat küçültünce bu nesnelerin alanı da çok küçülür ve tanıma başarısı düşer. Bu yüzden görüntüyü yamalara bölüp vermek daha doğrudur.

> **Hocanın vurgusu:** Küçük nesneler bulunacaksa görüntüyü küçültmek alanlarını yok edecek kadar daraltır; yama tabanlı eğitim daha doğru bir seçimdir.

Gerçekten en iyi sonuçlar patch protokolünde alındı (ekrandan, 00:40:00):

| Veri seti | Model | IoU | Dice | HD95 | ASD |
|---|---|---|---|---|---|
| MoNuSeg | U-Net | 70,05 | 82,33 | 9,95 | 2,55 |
| MoNuSeg | U-Net++ | 70,24 | 82,46 | 9,85 | 2,56 |
| MoNuSeg | DeepLabV3+ | 68,07 | 80,95 | 10,34 | 2,72 |
| DSB2018 | U-Net | 85,71 | 92,03 | 5,77 | 1,38 |
| DSB2018 | U-Net++ | 85,96 | 92,19 | 5,91 | 1,38 |
| DSB2018 | DeepLabV3+ | 83,98 | 90,99 | 6,24 | 1,50 |
| EM | U-Net | 86,32 | 92,61 | 28,10 | 6,16 |
| EM | U-Net++ | 87,30 | 93,18 | 19,03 | 4,98 |
| EM | DeepLabV3+ | 80,60 | 89,22 | 42,05 | 7,32 |

EM'de resize ile yaklaşık 14,77 olan IoU, patch ile 87'ye kadar çıktı. Resize çıktılarında yanlış işaretlemeler, özellikle DeepLabV3+ çıktısında, göze batıyordu; patch çıktıları maskeye çok daha yakındı.

TNBC üzerinde zero-shot testte en yüksek değerler MoNuSeg ile eğitilen modelden alındı (en iyisi patch protokolü ve U-Net çözücüyle yaklaşık 64,08 IoU, altyazıdan), çünkü iki veri seti de boyalıdır ve birbirine çok benzer. EM ile eğitilen modeller ise hangi çözücüyle olursa olsun neredeyse hiçbir şey bulamadı: hedef yapı (çekirdek ve mitokondri) ve görüntü türü (elektron mikroskobu ve H&E boyalı histopatoloji) farklıdır.

Bildirinin sonuçlarıyla karşılaştırıldığında bildiri her metrikte daha iyiydi. <!-- BELİRSİZ: sunumda bildiri ile yeniden üretim arasındaki ortalama fark için söylenen "+380" ve "-799" değerleri altyazıdan anlaşılamadı; ilgili kare yok. --> IoU ve Dice değerleri bildiriye görece yakın olsa da sınır metriklerinde fark büyüktü; bu da bildirinin asıl katkısının sınır hassasiyetinde olduğunu doğrular. Sunumun genel çıkarımları şunlardır: test ve eğitim protokolü, çözücüden bağımsız olarak sonucu çok değiştirir; zero-shot başarısında mimariden önce kaynak ve hedef alanın benzerliği belirleyicidir; hedef yapı farklıysa mimari ne olursa olsun sonuç sıfıra yakındır.

**Soru:** Daha başka ne yapılabilirdi? **Cevap:** Bildirinin kendi kodlayıcısı ve MCADS çözücüsüyle deney yapılıp bunun üzerine geliştirme yapılabilirdi; farklı çözücülerle birlikte aynı karşılaştırma tekrarlanabilirdi.

## 4. Sunum 3: Biyomedikal Bölütlemede Paralel Hibrit Mimari (nnWNet)

### 4.1 Biyomedikal Bölütleme ve Problem

Bildirinin başlığı "Biyomedikal Görüntü Bölütlemede Transformer Kullanımının Yeniden Düşünülmesi"dir (ekrandan, 00:50:00). Biyomedikal görüntü bölütleme, görüntüdeki her pikselin organ, tümör, damar ya da hücre zarı gibi bir sınıfa otomatik olarak atanmasıdır. Bir radyoloğun saatler süren bu işi otomatik bir yöntem çok daha kısa sürede yapar; ayrıca insan hatasını azaltarak ölçüm doğruluğunu artırır.

Mimari evrim üç aşamada özetlenir: önce saf CNN mimarileri, sonra seri (sıralı) hibrit CNN-Transformer modelleri, son olarak bu bildirideki gibi paralel hibrit modeller. Bildiri iki sorunu ele alır:

- Aktarım çelişkisi: seri hibritlerde evrişim katmanından Transformer katmanına, sonra tekrar evrişime geçilir. Evrişim katmanı bir önceki evrişim çıktısını almak ister, Transformer katmanı ise daha ham veriye ilişkin bir girdi bekler. Bu geçişlerde yerel ve küresel özniteliklerin akışı kesintiye uğrar.
- Güvenilmez karşılaştırma: farklı bildirilerde farklı yama boyutları, veri bölünmeleri ve veri çoğaltma teknikleri kullanıldığı için sonuçları yan yana koymak sağlıklı değildir. Bildiri bu yüzden bütün modelleri aynı koşullarda yeniden eğitir.

### 4.2 Literatür

Karşılaştırılan modeller (ekrandan, 00:55:00):

- Saf CNN / U-Net ailesi:
  - nnUNet: otomatik yapılandırma (batch boyutu, yeniden örnekleme, kayıp fonksiyonu gibi hiperparametreleri kendisi belirler), güçlü bir temel yöntem.
  - U²Net: her bloğun içinde daha küçük bir U-Net bulunan iç içe U yapısı; farklı ölçeklerdeki öznitelikleri yakalamaya yarar.
  - BCUNet: iki kanallı U-Net; kodlayıcıda daha büyük çekirdek ve ReLU yerine GELU gibi değişiklikler; yaklaşık 102M parametre.
  - CMUNet: çok ölçekli evrişim; örneğin 3×3 ile birlikte 11×11 filtreler kullanarak hem küçük hem büyük ölçekte öznitelik yakalar.
- Sıralı hibrit ve Transformer modelleri:
  - SwinUNet: saf Swin Transformer tabanlı; hiç evrişim içermediği için yerel öznitelikleri yakalamakta zorlanır.
  - H2Former: hiyerarşik hibrit Transformer; evrişim ve Transformer sırayla gelir, yani aktarım çelişkisi problemi bunun için geçerlidir.
  - ConvFormer: öz dikkat mekanizmasını evrişim tabanlı kurar.
  - DuAT: iki toplama (aggregation) Transformer yapısı içerir.

Bildiride geçmeyen iki çalışma da sunuldu: M2SNet, öznitelik füzyonunda toplama yerine çıkarma kullanır; bir hibrit CNN-Transformer çalışmasında CNN kolu ile Transformer kolu paralel çalışır. Literatür karşılaştırmasında nnWNet bildiri içinde Dice'ta çok küçük bir farkla en iyiydi; M2SNet biraz daha yüksek görünse de farklı bir veri setinde ölçülmüştü.

### 4.3 nnWNet Mimarisi

nnWNet W şeklindedir; iki U-Net'in birleştirilmiş hâli gibi düşünülebilir. Önce örtüşmeli yama gömme (overlap patch embedding) ile alt örnekleme yapılır; bu katmanlar 3×3 evrişimlerden oluşur ve girdiyi çok ölçekli öznitelik haritalarına dönüştürür. Bu haritalar yerel ve küresel kapsam bloklarına aktarılır:

- LSB (yerel kapsam bloğu): 3×3 evrişimlerle yerel öznitelikleri yakalar.
- GSB (küresel kapsam bloğu): öz dikkat mekanizmasıyla uzak pikseller arasındaki ilişkiyi, yani küresel öznitelikleri yakalar.

Her ölçekte LSB ve GSB aynı anda (paralel) çalışır ve çıktıları bir bilgi alışverişi füzyonu (information exchange fusion) ile birleştirilir. Füzyon için eleman eleman çarpma, toplama ve kanal birleştirme denenmiş, en iyi sonucu kanal birleştirme verdiği için o seçilmiştir. Öznitelikler sürekli aktarıldığı ve paralel işlendiği için akış kesintisi ve aktarım çelişkisi ortadan kalkar.

Bildirinin "Neden nnWNet?" sorusuna verdiği dört cevap şunlardır (ekrandan, 01:00:00):

- Parametre verimliliği: yaklaşık 7M parametre; BCUNet (102M), nnUNet (92M) ve ConvFormer (116M) modellerine göre 3-15 kat daha küçük. Klinik kullanımda kritik bir avantaj; eğitim ve çıkarım süresi de kısalır.
- Sürekli akış: LSB ve GSB her ölçekte paralel çalışır ve birbirini sürekli besler; aktarım çelişkisi yapısal olarak imkânsız hâle gelir.
- Tamamlayıcı etkin alıcı alanlar (ERF): LSB'nin küçük alıcı alanı yerel ayrıntıyı, GSB'nin büyük alıcı alanı küresel bağlamı yakalar.
- Ortak ölçüt: tüm modeller nnUNet v2.3.1 çerçevesinde sıfırdan eğitilir; 5 katlı çapraz doğrulama ile istatistiksel güvenilirlik sağlanır.

### 4.4 Veri Setleri

Dört 2B ve dört 3B veri seti kullanılmıştır:

- 2B:
  - DRIVE: gözün renkli fundus fotoğrafları, retina damarı bölütleme. Görüntü sayısı azdır; damarlar 1-3 piksel genişliğinde olduğu için zordur.
  - ISIC-2017: dermoskopi görüntülerinde deri lezyonu bölütleme. Örnekten örneğe boyut çeşitliliği ve renk tutarsızlığı zorluk yaratır; görüntüler 256×256'ya yeniden boyutlandırılır.
  - Kvasir-SEG: polip bölütleme; çözünürlük değişkendir, 256×256'ya yeniden boyutlandırılır. Zorluk küçük ve büyük poliplerin birlikte bulunması ve düşük kontrasttır.
  - CREMI: sinaptik nöron zarının bölütlenmesi; DRIVE gibi 1-2 piksel genişliğinde yapılar içerir, 256×256'ya yeniden boyutlandırılır.
- 3B:
  - Parse2022: 100 bilgisayarlı tomografi hacmi, pulmoner arter damar sisteminin bölütlenmesi; ince ve karmaşık damar yapısı zorluk yaratır.
  - AMOS22: BT ve MR görüntüleri, 15 abdominal organın eş zamanlı bölütlenmesi; görüntüleme türleri arası alan değişimi de bir zorluktur.
  - BTCV: BT görüntülerinde organ bölütleme, 512×512 aksiyel kesitler.
  - ImageCAS: koroner arterlerin tam damar ağı bölütlemesi; çok küçük damarları yakalamak zordur.

3B veri setlerinde nnWNet'in nnUNet'e göre istatistiksel olarak anlamlı biçimde daha iyi olduğu t-testiyle gösterilmiştir.

### 4.5 Deney Kurulumu ve Sonuçlar

Bildirideki eğitimler tek bir yüksek bellekli GPU ile (altyazıda "RTX A6000" olarak geçtiği düşünülüyor), 5 katlı çapraz doğrulamayla yapılmıştır. <!-- BELİRSİZ: epoch sayısı altyazıda önce "200 ya da 500 (2B ya da 3B olmasına göre)", sonra "200-300" diye geçiyor; kesin değer doğrulanamadı. --> Ön eğitim kullanılmamıştır. Veri çoğaltmada nnUNet'in kendi otomatik yöntemlerinin yanında döndürme, ölçekleme, yansıtma ve Gauss gürültüsü gibi işlemler vardır. Kayıp olarak büyük olasılıkla nnUNet'in varsayılanı olan Dice ve çapraz entropi kaybı birlikte kullanılmıştır (altyazıda bozuk geçiyor). Değerlendirme metrikleri Jaccard, Dice, HD95 ve ASD'dir.

Sonuç tablosunda yeşil renk nnUNet'ten daha iyi, turuncu nnUNet'ten daha kötü performansı, kırmızı eğitim başarısızlığını ya da önemli ölçüde performans düşüşünü, kalın yazı tüm modeller arasında en iyi sonucu gösterir (ekrandan, 01:05:00). nnWNet'in 2B veri setlerindeki değerleri karede şöyle okunur:

| Veri seti | Jaccard ↑ | Dice ↑ | HD95 ↓ | ASD ↓ |
|---|---|---|---|---|
| DRIVE | 69,86 ± 1,26 | 82,18 ± 0,97 | 4,47 ± 1,19 | 1,07 ± 0,12 |
| ISIC-2017 | 82,62 ± 0,71 | 89,44 ± 0,59 | 12,73 ± 0,84 | 5,11 ± 0,41 |
| Kvasir-SEG | 84,58 ± 1,89 | 89,98 ± 1,72 | 18,17 ± 2,43 | 4,73 ± 0,86 |
| CREMI | 79,86 ± 0,25 | 88,43 ± 0,20 | 2,75 ± 0,14 | 0,69 ± 0,04 |

<!-- BELİRSİZ: tablo karede küçük yazıyla görünüyor; değerler dikkatle okundu ama tek tek rakamlarda okuma hatası olabilir. -->

Karede 3B veri setleri için nnWNet'in 56M parametreli olduğu görülür. Sonuçların yorumu şöyledir: nnWNet en küçük model olmasına rağmen başarılıdır. Bazı veri setlerinde başka modeller daha iyi sonuç üretebilmiştir. Ablasyon çalışması, seri bağlantıların sonucu olumsuz etkilediğini gösterir. SwinUNet, Kvasir-SEG ve CREMI'de başarısız olmuştur: saf Transformer olduğu için yerel öznitelikleri yakalamakta zorlanır ve bu veri setlerinde 1-3 piksellik yapılar vardır; ya eğitimi istenen sürede tamamlayamaz ya da istenen başarıya ulaşamaz. İstatistiksel anlamlılık DRIVE, CREMI ve ISIC'te nnUNet'e göre görülmüş, Kvasir-SEG'de sınırda kalmıştır.

### 4.6 Yeniden Üretim

Yeniden üretimde bildirideki hiperparametreler olabildiğince korundu; temel farklar GPU ve epoch sayısıydı (60 epoch). Sıfırdan eğitim ve ImageNet ön eğitimli transfer öğrenme ile sonuçlar alındı ve nnWNet ile karşılaştırıldı. 3B veri setleri eğitim çok uzun süreceği için kullanılmadı; DRIVE herkese açık olmadığı için dışarıda kaldı. Kvasir-SEG ve ISIC'te bildiriye neredeyse yakın sonuçlar alındı. CREMI'de büyük fark kaldı; bu veri setinde ince zar yapıları yakalanmaya çalışıldığı için az epoch nedeniyle büyük olasılıkla yetersiz öğrenme (underfitting) oluştu. Hoca da 2B veri setlerinde sonuçların bildiriye oldukça yakın olduğunu, yalnız CREMI'de belirgin fark bulunduğunu belirtti.

## 5. Sunum 4: Gerçek Zamanlı Anlamsal Bölütleme (GCNet)

### 5.1 Problem ve Literatür

Bildiri "Golden Cudgel Network for Real-Time Semantic Segmentation"dır; Shenzhen Üniversitesi ve Zhejiang Teknoloji Üniversitesi araştırmacılarınındır (ekrandan, 01:10:00). Anlamsal bölütleme (semantic segmentation), bir görüntüdeki her piksele bir kategori atama problemidir. Otonom sürüş gibi uygulamalarda her pikseli doğru etiketlemek ve bunu çok hızlı yapmak gerekir. Her piksel için hesap yapmanın maliyeti yüksektir; doğruluk-hız (accuracy-speed) dengesi bu yüzden önemlidir.

Literatürdeki yaklaşımlar şöyle özetlendi:

- Gerçek zamanlı olmayan yüksek doğruluklu modeller: Transformer tabanlı güçlü omurgalar kullanır; doğruluk yüksektir ama yavaştır.
- Tek dallı gerçek zamanlı modeller: tek bir evrişimsel dal üzerinde hızlı tahmin yapar, ama doğruluk sınırlıdır.
- Çok dallı gerçek zamanlı modeller: bir dal genel bağlamı, bir başka dal ayrıntıları öğrenir; doğruluk artar ama yapı karmaşıklaştığı için hız düşebilir.
- Dış modele dayanan yaklaşımlar: eğitimde ön eğitimli büyük bir modelden bilgi aktarır, çıkarımda o modeli kullanmaz; hızlıdır, ama başka bir modele bağımlılık ve maliyet getirir.

### 5.2 GCNet'in Fikri ve Mimarisi

GCNet, eğitim aşamasında kendi kendine büyüyen ve karmaşıklaşan, çıkarım aşamasında ise her bloğu tek bir 3×3 evrişime indirerek küçülen bir yapı önerir. Adını Çin mitolojisindeki Maymun Kral'ın büyüyüp küçülebilen silahından alır.

Eğitim yapısında başta basit öznitelik çıkarımı yapılır, sonra ağ iki dala ayrılır:

- Semantik dal: daha düşük çözünürlüklü girdi alıp çıktı üretir; genel bağlamı ve büyük yapıları öğrenir.
- Ayrıntı dalı: ince yapıları, sınırları ve küçük nesneleri öğrenir.

İki dal arasında bilateral füzyon kullanılır; burada da karmaşık yapılar yerine basit evrişimsel yapılar tercih edilmiştir. İki daldan alınan çıktı bölütleme başlığından (segmentation head) geçirilerek kayba verilir; kayıp olarak OHEM (Online Hard Example Mining) çapraz entropi kullanılır. Eğitimde ayrıca yardımcı bir bölütleme başlığı vardır; aradaki önemli bilgiyi kaçırmamak için ara özniteliklerden de kayıp hesaplanır. Çıkarımda yardımcı başlık kaldırılır, tek başlık kalır ve bütün bloklardaki çok yollu yapılar tek bir 3×3 evrişime indirilir.

### 5.3 Yeniden Parametrelendirme: Çok Yoldan Tek 3×3 Evrişime

Eğitimdeki blokta üç tür yol vardır (ekrandan, 01:15:00): 3×3 evrişimi izleyen 1×1 evrişim (bu yoldan N tane olabilir), 1×1 evrişimi izleyen 1×1 evrişim ve boyutlar uyuşuyorsa artık (residual) yol; stride 1'dir. Yolların içinde ara aktivasyon yoktur. Bu kritik bir tasarım kararıdır: arada doğrusal olmayan bir işlem olsaydı, ardışık evrişimler tek bir doğrusal işleme indirgenemezdi. Bu yüzden aktivasyon bloğun sonunda tek bir kez uygulanır.

3×3→1×1 yolu tek 3×3 evrişime şöyle iner (ekrandan, 01:15:00):

$$
\begin{aligned}
y &= W_{1\times1}\cdot I_2\big(W_{3\times3}\cdot I_1(x)\big) + W_{1\times1}\cdot B_{3\times3} + B_{1\times1}\\
  &= W_{1\times1}\cdot W_{3\times3}\cdot I_1(x) + W_{1\times1}\cdot B_{3\times3} + B_{1\times1}\\
  &= (W_{1\times1}\cdot W_{3\times3})\cdot I_1(x) + (W_{1\times1}\cdot B_{3\times3} + B_{1\times1})\\
  &= W'_{3\times3}\cdot I_1(x) + B'_{3\times3}
\end{aligned}
$$

Yani 1×1 ağırlıkları 3×3 ağırlıklarla çarpılarak yeni bir 3×3 çekirdek, sapmalar da benzer biçimde yeni bir sapma elde edilir.

1×1→1×1 yolunda ilk 1×1 çekirdek sıfırla doldurularak (zero padding) merkezinde $w$, çevresinde 0 olan bir 3×3 çekirdeğe çevrilir:

$$
[w] \;\rightarrow\; \begin{bmatrix}0&0&0\\0&w&0\\0&0&0\end{bmatrix}
$$

Bundan sonra yukarıdaki 3×3→1×1 birleştirmesi uygulanabilir. Artık yolda girdi doğrudan çıktıya eklendiği için bu yol bir birim (identity) evrişim olarak yazılabilir; o da sıfır dolgusuyla 3×3 çekirdeğe çevrilir. Bütün yollar 3×3 evrişime dönüştürüldükten sonra ağırlıklar ve sapmalar toplanarak tek bir 3×3 evrişim elde edilir.

Bu üç dönüşümün eşdeğerliği küçük rastgele tensörlerle python'da sayısal olarak doğrulandı (ara adım eklendi): 3×3→1×1 yolu, sıfır dolgulu 1×1→1×1 yolu ve birim çekirdekli artık yol, birleştirilmiş 3×3 evrişimle aynı çıktıyı verir.

### 5.4 Bildirideki Deneyler

Bildiride üç veri seti vardır. Ana veri seti Cityscapes'tir ve herhangi bir dış ön eğitim olmadan sıfırdan eğitilir. Buradaki en iyi ağırlıklar CamVid ve Pascal VOC'de ince ayar (fine-tuning) için kullanılır; bu iki veri seti sıfırdan eğitilmez. Cityscapes ve CamVid birbirine benzer, ikisi de kentsel sınıflar içerir ve otonom sürüşe uygundur. Pascal VOC daha geneldir: kentsel sınıfların yanında kedi, köpek, sandalye, koltuk gibi sınıflar da vardır.

Üç model önerilir: GCNet-S, GCNet-M ve GCNet-L; karmaşıklık ve doğruluk sırayla artar, farklı senaryolarda farklı model kullanılabilir. FPS'leri adil karşılaştırmak için diğer gerçek zamanlı modeller de aynı koşullarda yeniden eğitilmiştir. GCNet-S, FPS açısından çoğu modelden hızlıyken doğrulukta da yüksek sonuç alır ve doğruluk-hız dengesinde öne çıkar. GCNet-L'nin FPS'i düşüktür ama en yüksek doğruluğa sahiptir. Kendi kendine büyüyüp küçülmenin katkısı da gösterilmiştir: eğitimde yüksek olan GFLOP ve parametre sayısı çıkarımda yarıya ve daha aşağı iner, FPS ise 4-5 kat artar. Görsel sonuçlarda benzer parametreli modellerle karşılaştırıldığında GCNet-S işaretli bölgelerde hedef etikete daha çok yaklaşır. CamVid ve Pascal VOC'de de GCNet-S doğruluk-hız dengesinde iyi, GCNet-L en yüksek doğruluklu modeldir.

### 5.5 Yeniden Üretim

Yeniden üretim bildirinin resmî GitHub deposundaki kodla, Kaggle'da 2× Tesla T4 GPU ile yapıldı (ekrandan, 01:20:00). Cityscapes'i sıfırdan eğitmek, bildiri yazarlarının güçlü GPU'larla bile saatler sürdüğünü belirttiği bir işti; diğer veri setleri bile daha uzun sürdüğü için Cityscapes ve GCNet-L eğitilmedi. Deneyler CamVid ve Pascal VOC 2012 üzerinde, GCNet-S ve GCNet-M ile yapıldı. Depoda bulunan hazır Cityscapes ağırlıkları (checkpoint) kullanıldı; sıfırdan eğitim de denendi ama iyi sonuç vermedi.

GCNet-S için depodaki resmî VOC ve CamVid yapılandırmaları kullanıldı. GCNet-M için bu veri setlerinin yapılandırması yoktu; GCNet-S'in veri işleme hattı ile GCNet-M'in Cityscapes omurga ve başlık yapılandırması birleştirilerek yeni bir yapılandırma kuruldu.

Pascal VOC'de iki modelin sonuçları da bildiriye yaklaşamadı. Yapılandırmada değişiklik gerekmesi, eğitimlerin uzun sürmesi ve Kaggle ortamındaki hatalar bunun nedeni olabilir; bu veri setinde iterasyon sayısı da daha fazladır. Sınıf bazında geniş piksel alanı kaplayan sınıflarda sonuç iyi, küçük ve öğrenmesi zor sınıflarda kötüydü; bu sınıflar Cityscapes ağırlıklarının daha önce görmediği sınıflar olduğu için bu beklenen bir durumdur. GCNet-M, GCNet-S'ten de kötü sonuç verdi; nedeni bulunamadı, en yüksek mIoU 47,3 oldu. CamVid'de daha az sınıf vardır ve sınıflar Cityscapes ile uyumludur; burada bildiriyle neredeyse birebir aynı sonuç alındı. Trafik işaretleri ve kenardaki çitler gibi sınıflarda sonuç daha düşüktü.

Sonuç olarak GCNet önerdiği mimariyle doğruluk-hız dengesini sağlamaktadır ve yeniden üretim de bunu CamVid'de doğruladı. FPS karşılaştırması zaman yetmediği için yapılamadı. Eğitim aşamasında parametre sayısı ve hesaplama maliyeti yüksek olduğu için, kaynakları ve depolama alanı kısıtlı cihazlarda eğitimin hâlâ zor olduğu düşünülmektedir; bildiri de daha fazla iyileştirme gerektiğini belirtir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:06:49): DarkIR gibi bir modeli eğitirken karanlık ve bulanık girdinin yanında aydınlık ve keskin hedef görüntünün bulunması gerekiyor mu? Bu hedef eğitimde kullanılıyor mu?

Cevap (öğrenci): Evet. Bu çalışmada her girdi için bir hedef görüntü (ground truth) vardır ve eğitimde kullanılır; LOLBlur veri seti bu eşleri içerir. Hoca, yöntemlerin bu açıdan ikiye ayrıldığını belirtti.

**Soru 2** (derste sözlü, 00:20:40): Yeniden üretimde 90 bin iterasyon yapıldı; bildiride kaç iterasyon yapılmıştı?

Cevap (öğrenci): 200 bin. Hoca, bunun yeniden üretimdekinin iki katından fazla olduğunu belirtti ($200/90\approx 2{,}2$); sonuçlardaki küçük fark büyük olasılıkla buradan gelir.

**Soru 3** (derste sözlü, 00:21:32): Görsel sonuçlardaki üç satır farklı modellerin çıktıları mı?

Cevap (öğrenci): Hayır. Üç satır da aynı modelin farklı test karelerindeki çıktılarıdır: solda girdi, ortada model çıktısı, sağda hedef görüntü. Kareler bir videodan alındığı için birbirine çok benzer.

**Soru 4** (derste sözlü, 00:33:38): Hausdorff uzaklığı ne kadar küçükse o kadar mı iyidir? Tablodaki farklar nasıl okunmalı?

Cevap (öğrenci): Evet. Hausdorff uzaklığı küçüldükçe, Dice ve IoU büyüdükçe sonuç iyidir; bu yüzden tablodaki farklar her metriğin yönüne göre okunur ve önerilen çözücü uzaklık metriklerinde de daha başarılıdır.

**Soru 5** (derste sözlü, 00:38:15): EM veri setinde resize protokolüyle IoU neden bu kadar düşük çıkıyor?

Cevap (hoca): Bulunmaya çalışılan çekirdek ve mitokondri gibi yapılar zaten küçük nesnelerdir. 1024×1024 görüntü 4 kat küçültülünce bu nesnelerin alanı çok küçülür ve tanıma başarısı düşer. Görüntüyü yamalara bölüp vermek daha doğrudur; nitekim patch protokolünde EM IoU değeri 87'ye kadar çıktı.

**Soru 6** (derste sözlü, 00:45:25 ve 00:47:06): Zero-shot testte hangi modeller kullanıldı? TNBC'de test edilen modeller TNBC'yi hiç görmeden mi eğitildi?

Cevap (öğrenci): Evet. Modeller MoNuSeg, DSB2018 ve EM ile eğitildi; eğitilmiş model hiç TNBC görmeden TNBC'de test edildi. Örneğin MoNuSeg ile patch protokolünde eğitilen model TNBC'de en iyi sonucu verdi.

**Soru 7** (derste sözlü, 00:47:49): Tabloya göre elektron mikroskobu verisiyle eğitilen modeller TNBC'de neredeyse tamamen başarısız oluyor. Neden?

Cevap (öğrenci): Hem görüntü türü farklıdır (elektron mikroskobu ile H&E boyalı histopatoloji) hem hedef yapı farklıdır (mitokondri ile hücre çekirdeği). TNBC, MoNuSeg'e çok benzer; bu yüzden en iyi zero-shot sonucu MoNuSeg ile eğitilen model verir.

**Soru 8** (derste sözlü, 01:08:41): nnWNet yeniden üretiminde son veri setinde (CREMI) bildiriyle büyük bir fark var, değil mi?

Cevap (öğrenci): Evet. Yeniden üretimde bildirideki epoch sayısının çok altında (60 epoch) eğitim yapılabildiği için model büyük olasılıkla yetersiz öğrendi (underfitting); bu veri setindeki 1-2 piksellik ince yapıları yakalamak daha uzun eğitim gerektirir.

## Dersin Toparlaması

Bu oturumda dört bildiri ve yeniden üretim deneyi sunuldu. DarkIR, düşük ışıkta birlikte oluşan karanlık, gürültü ve bulanıklığı tek bir onarım problemi olarak ele alır. Kodlayıcıda Fourier genliğini işleyip fazı koruyarak aydınlatmayı düzeltir, çözücüde farklı genişleme oranlı evrişimlerle ayrıntıyı geri kazanır. MCADS, çözücüyü bilgiyi seçen ve sınırı koruyan bir katman olarak yeniden tasarlar; yeniden üretim deneyi, küçük nesnelerde görüntüyü küçültmek yerine yama tabanlı eğitimin ve zero-shot başarısında alan benzerliğinin ne kadar belirleyici olduğunu gösterdi. nnWNet, yerel (evrişim) ve küresel (öz dikkat) blokları her ölçekte paralel çalıştırarak seri hibritlerdeki aktarım çelişkisini giderir ve aynı çerçevede adil bir karşılaştırma sunar. GCNet ise eğitimde çok yollu, çıkarımda tek 3×3 evrişime indirgenen yapısıyla doğruluk-hız dengesini kurar; bunun dayanağı, ara aktivasyon olmadığında ardışık ve paralel evrişimlerin tek bir doğrusal evrişimle ifade edilebilmesidir.

Sunumların ortak dersi, bir yöntemi yeniden üretirken iterasyon ya da epoch sayısının, veri besleme ve test protokolünün, donanım kısıtlarının ve sayısal duyarlığın sonuçları belirgin biçimde etkilediğidir. Hoca da sonuçları değerlendirirken bu farkların nedenini ve metriklerin doğru yönde okunmasını özellikle sordu.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
