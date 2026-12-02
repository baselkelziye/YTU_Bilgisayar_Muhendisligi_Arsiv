# Ders 5 Genişletilmiş Notu: Video Anlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Görüntü Görevlerinden Videoya
- 2. Videoların Boyut Sorunu ve Klip Örnekleme
- 3. Video Sınıflandırma: Tek Kare, Geç ve Erken Birleştirme
- 4. 3B CNN ve Üç Yaklaşımın Karşılaştırılması
- 5. Veri Kümeleri ve C3D
- 6. Hareketten Eylem Tanıma: Optik Akış ve İki Akışlı Ağlar
- 7. Uzun Süreli Zamansal Yapı: CNN + RNN ve Tekrarlayan CNN
- 8. Öz-Dikkat ve Yerel Olmayan Blok
- 9. 2B Ağlardan 3B Ağlara: Şişirme ve Önceden Eğitim
- 10. Video İçin Görü Dönüştürücüleri
- 11. Diğer Video Anlama Görevleri
- 12. Görüntüden Metin Üretme ile Sınıflandırma Ayrımı
- Örnek Sorular
- Dersin Toparlaması

## 1. Görüntü Görevlerinden Videoya

Bu ders bir öğrenci sunumu olarak işlendi. Sunumda Stanford CS231n dersinin "Video Understanding" başlıklı 10. ders slaytları anlatıldı (ekrandan, 00:10:00). Sunum, önceki derslerde görülen görüntü görevlerinin kısa bir hatırlatmasıyla başladı.

Görüntü sınıflandırmada bir görüntü verilir ve hedef, görüntünün önceden belirlenmiş sınıflardan hangisine ait olduğunu bulmaktır (örneğin "kedi"). Ancak bilgisayarla görmede yalnız sınıflandırma problemleri yoktur:

- **Semantik bölütleme:** Görüntüdeki her piksel bir sınıfa atanır. Böylece kedinin yalnız varlığı değil, görüntüde nerede olduğu da piksel düzeyinde bulunur; çimen, ağaç gibi diğer bölgeler de etiketlenir.
- **Nesne tespiti:** Nesne bir sınırlayıcı kutu (bounding box) içine alınır. Bu, örneğin tıbbi görüntülerde ya da "bu bir araçtır" demek için çok kullanışlıdır. Kutunun içindeki nesne ayrıca tanınabilir.
- **Örnek bölütleme (instance segmentation):** Semantik bölütleme gibi piksel düzeyindedir, ama aynı sınıftaki her nesneyi ayrı ayrı ayırt eder ("bu köpek", "bu kedi"). Semantik bölütlemede bir gruptaki bütün insanlara yalnız "insan" denir; örnek bölütlemede her insan ayrı bir örnek olarak, ayrı renkle işaretlenir. Sınırlayıcı kutu yaklaşımının piksel düzeyinde gelişmiş hâli gibi düşünülebilir.

Videoya geçildiğinde temel fark zaman eksenidir. Bir karede görülen sahne sonraki karede kayabilir, değişebilir ya da tamamen başka bir sahneye geçebilir (örneğin bir dizide sahne değişimi). Tek bir görüntü genişlik, yükseklik ve RGB kanallarından oluşan 3 boyutlu bir yapıdır; buna zaman ($T$) eklenince video 4 boyutlu bir tensör olur. Slayttaki gösterimle giriş videosu $T \times 3 \times H \times W$ boyutludur (ekrandan, 00:10:00). $T$, saniye sayısı ile saniyedeki kare sayısının (fps) çarpımı olarak düşünülebilir.

Video sınıflandırmada amaç, görüntü sınıflandırmadaki gibi, videoda hangi eylemin (koşma, zıplama, yüzme vb.) olduğunu tahmin etmektir. Temel fikir aynıdır ama zaman ekseni yüzünden yöntemlerin geliştirilmesi gerekir.

## 2. Videoların Boyut Sorunu ve Klip Örnekleme

### 2.1 Videolar büyüktür

Slayttaki bilgiler (ekrandan, 00:10:00):

- Videolar yaklaşık 30 kare/saniyedir (fps).
- Sıkıştırılmamış videonun boyutu (piksel başına 3 bayt):
  - SD (640 × 480): dakikada yaklaşık 1.5 GB
  - HD (1920 × 1080): dakikada yaklaşık 10 GB

Hesap (ara adım eklendi): SD için $640 \cdot 480 \cdot 3 \cdot 30 \cdot 60 \approx 1.66 \cdot 10^9$ bayt ≈ 1.54 GiB; HD için $1920 \cdot 1080 \cdot 3 \cdot 30 \cdot 60 \approx 11.2 \cdot 10^9$ bayt ≈ 10.4 GiB. Değerler python ile kontrol edildi ve slayttaki yaklaşık değerlerle tutarlıdır.

Yani hem çözünürlük hem fps arttıkça veri çok hızlı büyür. Görüntülerle model eğitmek zaten uzun sürerken videoda bu yük katlanır.

### 2.2 Çözüm: kısa ve düşük fps'li klipler

Ham video uzun ve yüksek fps'lidir. Her kareyi almak gerekmez, çünkü ardışık kareler arasında (sahne değişimi yoksa) büyük bir değişiklik olmaz; örneğin 60 fps'lik bir videoda arka arkaya gelen kareler neredeyse aynıdır. Bu yüzden eğitimde videodan belirli aralıklarla örneklenmiş kısa klipler alınır. Örneğin 20 kareden yalnız 5'i alınırsa boyuttan ciddi kazanç sağlanır.

Test aşamasında videonun farklı bölümlerinden alınan kliplerin her birinde ayrı tahmin yapılır ("burada hangi eylem var", "şurada hangi eylem var") ve tahminlerin ortalaması alınarak nihai sonuca ulaşılır.

## 3. Video Sınıflandırma: Tek Kare, Geç ve Erken Birleştirme

### 3.1 Tek kare CNN

En basit yaklaşımda klipteki her kare ayrı ayrı bir 2B CNN'e verilir ve her kare için bir sınıf tahmini alınır. Sonra kare tahminleri birleştirilerek (örneğin ortalanarak) videonun tahmini yapılır: yedi karenin hepsinde kişi koşuyorsa video "koşma" diye etiketlenir. Slayttaki örnekte düz bir yolda ileri doğru koşan bir kişi vardır; böyle bir videoda her kare tek başına da eylemi gösterdiği için bu yöntem iyi çalışabilir. Basit olmasına rağmen güçlü bir taban çizgisidir.

### 3.2 Geç birleştirme (late fusion)

Geç birleştirmede yine her kare ayrı ayrı CNN'den geçirilir, ancak her karenin ayrı tahmini alınmaz. Bunun yerine her CNN'in ürettiği öznitelik vektörleri birleştirilir ve tek bir çıktı üretilir:

- Düzleştirme (flatten) ile birleştirme: kare öznitelikleri art arda eklenip çok katmanlı algılayıcıya (MLP) verilir ve sınıf skorları elde edilir.
- Havuzlama ile birleştirme: kare öznitelikleri üzerinde ortalama havuzlama (average pooling) yapılır, yani her CNN'den gelen bilginin ortalaması alınarak tahmin yapılır.

"Geç" denmesinin sebebi, önce her kareden öznitelikler çıkarılması, birleştirmenin ise sonda yapılmasıdır. Sorun: CNN her kareye bütün olarak baktığı için kareler arasındaki düşük seviyeli hareketleri (örneğin ayakların bir kareden diğerine nasıl hareket ettiği) karşılaştırmak zordur.

### 3.3 Erken birleştirme (early fusion)

Erken birleştirmede kareler en başta birleştirilir ve tek bir CNN'e verilir (ekrandan, 00:15:00):

- Sezgi: kareler en ilk konvolüsyon katmanında karşılaştırılır, ondan sonrası normal bir 2B CNN'dir.
- Giriş $T \times 3 \times H \times W$ biçimindedir ve $3T \times H \times W$ olarak yeniden şekillendirilir (kareler kanal ekseninde üst üste konur).
- İlk 2B konvolüsyon bütün zamansal bilgiyi çöker: giriş $3T \times H \times W$, çıkış $D \times H \times W$.
- Ağın geri kalanı standart 2B CNN'dir ve sonunda $C$ sınıf skoru üretir.

Kaynak: Karpathy vd., "Large-scale Video Classification with Convolutional Neural Networks", CVPR 2014 (ekrandan, 00:15:00).

Geç ve erken birleştirmenin farkı, birleştirmenin yapıldığı noktadır. Erken birleştirmede bütün zamansal bilgi tek bir katmanda bir anda birleştirildiği için zamandaki akış iyi yakalanamaz.

## 4. 3B CNN ve Üç Yaklaşımın Karşılaştırılması

### 4.1 2B konvolüsyonun hatırlatması

2B konvolüsyonda filtre görüntü üzerinde dolaştırılır. Örneğin 5×5'lik bir filtre, merkezi görüntünün sol üst köşesine konarak başlatılırsa, dolgu yapılmadığında soldan 2 ve sağdan 2 piksel kaybedilir. Sunumda çıktı genişliği 28 olarak anıldı; bu, büyük olasılıkla 32 genişlikli bir giriş içindir (ara adım eklendi: $32 - 5 + 1 = 28$). Filtre bir satırı bitirince bir alt satıra geçer ve tüm görüntü taranır.

### 4.2 3B konvolüsyon

3B CNN'de filtre yalnız sağa-sola ve yukarı-aşağı değil, zaman ekseninde de (ileri-geri) dolaştırılır. Örneğin RGB'den gelen 3 kanal yerine 20 kare (20 tane 3 kanallı kare) üst üste düşünülürse, filtre bu eksende de kaydırılır. Böylece model zamandan da öğrenir. Ancak filtrenin üç eksende hareket etmesi hesaplama maliyetini çok artırır.

3B CNN'de katmanlar ilerledikçe filtreler daha ayrıntılı bilgileri yakalar ve sonunda sonuçlar tam bağlantılı bir katmanda toplanarak sınıf skoru üretilir.

### 4.3 Karşılaştırma tablosu

Slaytta aynı küçük mimari üç yaklaşımla karşılaştırıldı (ekrandan, 00:20:00). Slaytın notuna göre bunlar küçük örnek mimarilerdir, pratikte çok daha büyükleri kullanılır.

| Yaklaşım | Katman | Boyut ($C \times T \times H \times W$) | Alıcı alan ($T \times H \times W$) |
|---|---|---|---|
| Geç birleştirme | Giriş | 3×20×64×64 | |
| | Conv2D(3×3, 3→12) | 12×20×64×64 | 1×3×3 |
| | Pool2D(4×4) | 12×20×16×16 | 1×6×6 |
| | Conv2D(3×3, 12→24) | 24×20×16×16 | 1×14×14 |
| | GlobalAvgPool | 24×1×1×1 | 20×64×64 |
| Erken birleştirme | Giriş | 3×20×64×64 | |
| | Conv2D(3×3, 3·20→12) | 12×64×64 | 20×3×3 |
| | Pool2D(4×4) | 12×16×16 | 20×6×6 |
| | Conv2D(3×3, 12→24) | 24×16×16 | 20×14×14 |
| | GlobalAvgPool | 24×1×1 | 20×64×64 |
| 3B CNN | Giriş | 3×20×64×64 | |
| | Conv3D(3×3×3, 3→12) | 12×20×64×64 | 3×3×3 |
| | Pool3D(4×4×4) | 12×5×16×16 | 6×6×6 |
| | Conv3D(3×3×3, 12→24) | 24×5×16×16 | 14×14×14 |
| | GlobalAvgPool | 24×1×1 | 20×64×64 |

Slayttaki yorumlar:

- Geç birleştirme: uzayda yavaş yavaş birleştirir, zamanda en sonda tek seferde.
- Erken birleştirme: uzayda yavaş yavaş birleştirir, zamanda en başta tek seferde.
- 3B CNN: uzayda da zamanda da yavaş yavaş birleştirir ("slow fusion").

Tablonun okunuşu (sunumda anlatılan): Geç birleştirmede giriş üzerinde 12 filtreyle 2B konvolüsyon yapılır, sonra 4×4 havuzlama ile 64×64 uzamsal boyut 16×16'ya iner; sonra yeniden konvolüsyonla (12 → 24 filtre) öznitelikler daha anlamlı hâle getirilir; en sonda global ortalama havuzlama ile birleştirilip tahmin yapılır. Zaman ekseni (20) global ortalama havuzlamaya kadar korunur ve ancak orada birleşir. Erken birleştirmede ise zaman ekseni ilk konvolüsyonda kaybolur. 3B CNN'de konvolüsyon yalnız yükseklik ve genişlikte değil, zamanda da yapılır.

Alıcı alan hesabı (ara adım eklendi): 3×3 konvolüsyonun alıcı alanı 3'tür. 4×4 havuzlama bunu $3 + (4 - 1) \cdot 1 = 6$ yapar. Havuzlamadan sonra her konum girişte 4 piksel adım karşılığı olduğundan, sonraki 3×3 konvolüsyon alıcı alanı $6 + (3 - 1) \cdot 4 = 14$ yapar. 3B CNN'de aynı hesap zaman ekseni için de geçerlidir: 3 → 6 → 14; zaman uzunluğu ise 4'lük havuzlamayla 20'den 5'e iner. Değerler python ile kontrol edildi.

> **Ders sonrası not:** Sunumda havuzlama için "max pooling ise 4×2" gibi bir ifade geçti; slayttaki havuzlama 4×4'tür (2B) ve 4×4×4'tür (3B). Ayrıca altyazıda "Öldü Fusion" diye geçen yer "Early Fusion"dır.

### 4.4 2B ile 3B konvolüsyonun farkı: zamansal kaydırmaya karşı değişmezlik

Sunumda 16 karelik bir klip örneği verildi. 2B konvolüsyonda filtre zaman ekseninin tamamını (16 kare) kapsar ve zamanda kaydırılmaz. Şimdi iki klip düşünelim: birinde kişi önce alkışlamıyor, klibin sonuna doğru alkışlamaya başlıyor; diğerinde başta alkışlıyor, sonra kesiyor. İki klipte de sınıflandırılacak eylem "alkışlama"dır. Ancak 2B filtrenin bu iki klipten ürettiği çıktılar farklıdır, çünkü hareket zamanın farklı yerlerindedir. Sonuç olarak aynı hareket için farklı zamanlar adına ayrı filtreler öğrenmek gerekir; 2B konvolüsyonun zamansal kaydırmaya karşı değişmezliği yoktur.

3B konvolüsyonda filtrenin zaman boyutu küçüktür (örneğin 3) ve filtre zamanda kaydırılır. Alkışlama hareketi klibin başında da olsa sonunda da olsa aynı filtre onu, filtrenin kaydığı ilgili zaman diliminde yakalar. Böylece tek bir filtre yapısı kullanılabilir ve model zamansal kaymadan etkilenmez. Bu 3B konvolüsyonun önemli bir avantajıdır.

## 5. Veri Kümeleri ve C3D

### 5.1 Sports-1M

Sports-1M veri kümesinde yaklaşık 1 milyon YouTube videosu vardır ve videolar 487 farklı spor sınıfına göre etiketlenmiştir. Videoların çözünürlüğü genellikle düşüktür ve uzunlukları çok farklıdır. Sunan öğrencinin aktardığına göre videolarda eylem çoğu zaman aniden başlar: kişi dururken bir anda diş fırçalamaya, yürürken bir anda dans etmeye geçebilir. Bu yüzden zor bir veri kümesidir; ama 1 milyon etiketli video olduğu için gerçek etiketler (ground truth) bilinir ve model doğru tahmini öğrenmeye çalışır.

Bu veri kümesindeki karşılaştırmada 3B CNN, tek kare, erken birleştirme ve geç birleştirmeden daha başarılı çıkmıştır; erken ve geç birleştirme birbirine yakındır, tek kare de çok kötü değildir. Bu beklenen bir sonuçtur; dezavantajı 3B CNN'in yavaş olmasıdır. Buna rağmen Sports-1M üzerindeki başarı oranları görece düşük kalmıştır ve veri kümesi üzerinde hâlâ çalışılmaktadır. <!-- BELİRSİZ: Karşılaştırma slaytındaki doğruluk değerleri karede görülmedi. -->

### 5.2 C3D: 3B CNN'lerin VGG'si

C3D, VGG'nin her yerde 3×3 konvolüsyon kullanmasına benzer şekilde her yerde 3×3×3 konvolüsyon kullanan bir 3B CNN'dir (ekrandan, 00:25:00):

- Bütün konvolüsyonlar 3×3×3, bütün havuzlamalar 2×2×2'dir; yalnız Pool1 1×2×2'dir (ilk katmanda zaman ekseni küçültülmez).
- Sports-1M üzerinde önceden eğitilmiş modeli yayımlanmıştır; birçok kişi bunu video öznitelik çıkarıcısı olarak kullanmıştır.
- Sorun: 3×3×3 konvolüsyon çok pahalıdır. AlexNet 0.7 GFLOP, VGG-16 13.6 GFLOP, C3D 39.5 GFLOP'tur (VGG'nin 2.9 katı).

Kaynak: Tran vd., "Learning Spatiotemporal Features with 3D Convolutional Networks", ICCV 2015 (ekrandan, 00:25:00).

Slayttaki katman tablosu:

| Katman | Boyut | Son sütun |
|---|---|---|
| Giriş | 3×16×112×112 | |
| Conv1 (3×3×3) | 64×16×112×112 | 1.04 |
| Pool1 (1×2×2) | 64×16×56×56 | |
| Conv2 (3×3×3) | 128×16×56×56 | 11.10 |
| Pool2 (2×2×2) | 128×8×28×28 | |
| Conv3a (3×3×3) | 256×8×28×28 | 5.55 |
| Conv3b (3×3×3) | 256×8×28×28 | 11.10 |
| Pool3 (2×2×2) | 256×4×14×14 | |
| Conv4a (3×3×3) | 512×4×14×14 | 2.77 |
| Conv4b (3×3×3) | 512×4×14×14 | 5.55 |
| Pool4 (2×2×2) | 512×2×7×7 | |
| Conv5a (3×3×3) | 512×2×7×7 | 0.69 |
| Conv5b (3×3×3) | 512×2×7×7 | 0.69 |
| Pool5 | 512×1×3×3 | |
| FC6 | 4096 | 0.51 |
| FC7 | 4096 | 0.45 |
| FC8 | C | 0.05 |

> **Ders sonrası not:** Slaytta son sütunun başlığı "MFLOPs" olarak yazılmış, fakat konvolüsyon satırlarındaki değerler çarp-topla işlem sayısının milyar (GFLOP) cinsinden karşılığıdır. Örneğin Conv1 için $64 \cdot 16 \cdot 112 \cdot 112$ çıktı ve her çıktı için $3 \cdot 27 = 81$ çarpma vardır: $\approx 1.04 \cdot 10^9$. Conv2, Conv3a, Conv4a, Conv5a satırları da aynı hesapla tutar ve sütunun toplamı yaklaşık 39.5 eder; bu, C3D için verilen 39.5 GFLOP ile tutarlıdır (python ile kontrol edildi).

Sunumda, zaman ekseninde 3'lük alınan filtrelerle aslında 3×3×3'lük bir filtrenin dolaştırıldığı ve bunun çok ağır ama daha yüksek başarı veren bir model olduğu anlatıldı. Burada bir ödünleşim vardır: eğitimde çok daha kapsamlı ve zor bir model eğitilir, karşılığında başarı artar. Sunan öğrenci C3D'nin büyük olasılıkla Facebook tarafından önerildiğini hatırladığını söyledi.

> **Hocanın vurgusu:** C3D özellikle önceden eğitilmiş model olarak çok kullanıldı. Slaytta "released model pretrained" denmesinin anlamı budur: C3D'nin ağırlıkları alınıp doğrudan kullanılabilir ya da biraz ince ayar (fine-tuning) yapılarak aktarımlı öğrenmeyle kullanılabilir.

## 6. Hareketten Eylem Tanıma: Optik Akış ve İki Akışlı Ağlar

### 6.1 Optik akış

Bir hareketten eylem tanımlanabilir mi sorusunun en temel aracı optik akıştır. Optik akış piksel düzeyinde çalışır: $t$ anındaki kare ile $t+1$ anındaki kare karşılaştırılır. İki varsayım yapılır:

- $t$ ve $t+1$ anları birbirine çok yakındır.
- Bu iki an arasında sahne değişmemiştir.

Slayttaki örnekte ok ve yay ile atış yapan bir kişi vardır. Kişinin kolu bir konumdan diğerine geldiğinde, koldaki (ten rengine yakın) piksel dağılımı korunur ama konumu değişir. Örneğin koyu renkli bir nesnedeki bir pikselin değeri 50 civarındaysa, aynı değer bir sonraki karede başka bir konumda görülür. Hareketin az olduğu yerlerde fark küçük, çok olduğu yerlerde büyüktür. İki kare arasındaki bu farka bakarak her pikselin yer değiştirmesi (displacement) bulunur; bu, optik akış alanıdır. Akışın yatay ($x$) ve dikey ($y$) bileşenleri ayrı ayrı incelenebilir.

### 6.2 İki akışlı ağlar (two-stream networks)

İki akışlı ağlar iki bilgi kaynağını birleştirir:

- **Uzamsal akış:** Tek bir kare (görünüş) bir CNN'e verilir. CNN, örneğin "bu bir ok atma görüntüsüdür" der.
- **Zamansal akış:** Üst üste konmuş optik akış alanları ayrı bir CNN'e verilir. Bu CNN de "bu akış bir ok atma akışıdır" der.

İki akışın sınıf skorları birleştirilerek (füzyon) nihai tahmin elde edilir. Yani hem görünüş hem hareket değerlendirilir.

Başarı karşılaştırması daha basit ve daha hafif bir veri kümesi olan UCF-101 (101 sınıf) üzerinde yapılmıştır. Burada iki akışlı yaklaşım, önceki 3B CNN sonuçlarından çok daha başarılıdır. İki akışın skorlarını SVM ile birleştirmek, ortalama ile birleştirmekten daha başarılıdır. Yalnız uzamsal ya da yalnız zamansal akış da iyi sonuç verir, ama ikisi birleştirildiğinde başarı belirgin biçimde artar. <!-- BELİRSİZ: UCF-101 doğruluk değerleri karede görülmedi. -->

## 7. Uzun Süreli Zamansal Yapı: CNN + RNN ve Tekrarlayan CNN

### 7.1 Sorun

Şimdiye kadarki bütün zamansal CNN'ler yalnız 2-5 saniyelik çok kısa kliplerdeki kareler arası yerel hareketi modeller (ekrandan, 00:30:00). Slayttaki şekilde zaman ekseninde bir "birinci olay" ve ondan uzakta bir "ikinci olay" vardır; 3B CNN ise yalnız yaklaşık 5 saniyelik bir pencereyi görür. Video bir akış, bir hikâye olduğunda bu uzun süreli yapının nasıl öğrenileceği önemli bir sorudur.

### 7.2 CNN + RNN

Bu noktada tekrarlayan ağlar (RNN) devreye girer. Videodan aralıklarla klipler alınır, her klipten CNN ile bir öznitelik vektörü çıkarılır. Geç birleştirmeden farkı şudur: bu öznitelikler artık birbirinden bağımsız sayılmaz, bir akışın parçası oldukları bilinir. Her adım, önceki adımlardan gelen bilgiyi de hesabına katar; bunun en bilinen örneği LSTM'dir. Örneğin ikinci kareye gelindiğinde, birinci karenin bilgisi de kullanılarak tahmin yapılır.

Tahminin nasıl yapılacağına göre iki yaklaşım vardır:

- **Çoktan bire (many-to-one):** Bütün adımların bilgisi birleştirile birleştirile sonda, videonun sonunda tek bir tahmin yapılır.
- **Çoktan çoğa (many-to-many):** Her adımda bir çıktı üretilir. Geç birleştirmeye benzer, ama buradaki her çıktı önceki adımlardan da etkilenir; son çıktı hepsinden etkilenir.

Adım sayısı çok olduğunda bellek sorunu doğar. <!-- BELİRSİZ: Altyazıda "don'tpecprop" diye geçen ifade, slayttaki bellek ile ilgili bir notu (büyük olasılıkla bütün adımlar boyunca geri yayılım yapmama) anlatıyor; sunan öğrenci de emin olmadığını söyledi ve slayt karede görülmedi. -->

CNN'ler videodan yerel olarak öğrenir; RNN'ler ise önceki bilgileri de kullanır. Slayttaki karşılaştırma (ekrandan, 00:35:00):

- RNN: sonsuz zamansal kapsam (tam bağlantılı).
- CNN: sonlu zamansal kapsam (konvolüsyonel).
- Tekrarlayan CNN (recurrent CNN): sonsuz zamansal kapsam (konvolüsyonel).

Kaynaklar (ekrandan, 00:35:00): Baccouche vd., "Sequential Deep Learning for Human Action Recognition", 2011; Donahue vd., "Long-term recurrent convolutional networks for visual recognition and description", CVPR 2015; Ballas vd., "Delving Deeper into Convolutional Networks for Learning Video Representations", ICLR 2016.

### 7.3 Tekrarlayan CNN

Tekrarlayan CNN'de bir ızgara yapısı vardır: dikeyde katmanlar, yatayda zaman adımları. Her katmandaki her öznitelik haritası hem bir önceki katmandan hem de bir önceki zaman adımından bilgi alır. Katmanlar arası bilgi aktarımı zaten bildiğimiz derin ağ yapısıdır; yeni olan, zamana doğru (sağa doğru) da bilgi aktarılmasıdır. Nihai tahmin son katmanın bütün çıktılarına göre ya da yalnız son çıktısına göre yapılabilir.

2B konvolüsyonda filtre uzayda dolaştırılarak çıktı özniteliği elde edilir. Tekrarlayan CNN'de ise çıktı, önceki katmanın özniteliklerinin ve önceki zaman adımının özniteliklerinin her biri üzerinde yapılan konvolüsyonların birleştirilmesiyle elde edilir.

Bu yöntemin sorunu yavaş olmasıdır: paralelleştirilemez. Son adımın çıktısını almak için bilginin sırayla bütün adımlardan geçmesini beklemek gerekir.

## 8. Öz-Dikkat ve Yerel Olmayan Blok

RNN'lerin yavaşlık ve paralelleştirilememe sorununu öz-dikkat (self-attention) mekanizması çözer. Öz-dikkat bütün girdileri alır, aynı anda işler ve hangisine daha çok dikkat edilmesi gerektiğini belirler.

- Her girdinin bir **değer** (value) vektörü vardır.
- Girdilerin birbiriyle ilişkisini hesaplamak için **sorgu** (query) ve **anahtar** (key) vektörleri kullanılır.

Sezgi için sunumda dilden bir örnek verildi: bir cümlenin fiili ile öznesi arasındaki ilişki aranırken, özne cümlenin başında, fiil sonunda olabilir; aradaki sözcükler o an önemli değildir. Sorgu "neyi öğrenmek istiyoruz, cümlenin öznesini mi?" sorusudur; anahtarlarla birleşerek dikkat ağırlıklarını oluşturur ve dikkat mekanizması "cümlenin başına dikkat et" der. Ardından değerler bu ağırlıklarla birleştirilir.

Sonra artık (residual) bağlantı ile girdi öznitelikleri dikkat çıktısına eklenir; böylece nereye dikkat edileceği öğrenilirken öznitelikler kaybedilmez. Bu blok yerel değil, yerel olmayan (non-local) bir bloktur, çünkü her konum diğer bütün konumlardan etkilenir. Bu bloklar art arda eklenerek nihai çıktıya ulaşılır.

> **Ek bilgi (derste anlatılmadı):** Yerel olmayan blok (Wang vd., "Non-local Neural Networks", CVPR 2018) büyük olasılıkla slaytta 3B CNN'lerin arasına eklenen bir blok olarak gösterilmiştir. Dikkat ağırlıkları $\mathrm{softmax}(QK^\top)$ biçiminde hesaplanır ve değerlerin ağırlıklı toplamı alınır; sonuç bir doğrusal katmandan geçip girdiye eklenir.

## 9. 2B Ağlardan 3B Ağlara: Şişirme ve Önceden Eğitim

Görüntüler için çok büyük veri kümeleri ve çok sayıda önceden eğitilmiş model vardır ve bunlar daha kolay işlenir. Buradaki soru, görüntülerden öğrenilen bu bilginin videolarda kullanılıp kullanılamayacağıdır. Slaytta bu fikir "şişirme" (inflating) olarak sunuldu.

Sunumda şişirme, videodan farklı uzunluklarda (örneğin 1, 2, 3, 5 saniyelik) örnekler alıp örnek sayısını artırmak ve bunları birleştirmek olarak açıklandı.

> **Ders sonrası not:** Sunumdaki açıklama büyük olasılıkla slayttaki fikirle örtüşmüyor. CS231n'deki "Inflating 2D Networks to 3D" (I3D, Carreira ve Zisserman, CVPR 2017) yaklaşımında, iyi çalışan bir 2B CNN mimarisinin $K_h \times K_w$ boyutlu her 2B konvolüsyon ve havuzlama katmanı $K_t \times K_h \times K_w$ boyutlu 3B katmana dönüştürülür. Önceden eğitilmiş 2B filtrenin ağırlıkları zaman ekseninde $K_t$ kez kopyalanıp $K_t$'ye bölünür; böylece sabit bir videoda 3B ağ, 2B ağla aynı çıktıyı verir. Bu, görüntüyle önceden eğitilmiş modellerin videoya aktarılmasını sağlar.

Başarı karşılaştırmasında önceden eğitilmiş modellerden başlamak, sıfırdan eğitmeye göre her durumda daha yüksek başarı vermiştir. Yani görüntülerden öğrenilen büyük bilgi birikimini 3B modellerde kullanmak faydalıdır.

## 10. Video İçin Görü Dönüştürücüleri

Slaytta görü dönüştürücülerine (Vision Transformer, ViT) yalnız bir giriş yapıldı; ayrıntılarının sonraki derslerde işleneceği belirtildi. Temel fikir şudur: görüntü ya da video yamalara (patch) bölünür, her yama ayrı bir bilgi parçası (token) olarak ele alınır, yamalar sıralı bir diziye çevrilir ve her birine konum bilgisi verilir. Dikkat mekanizması bu token'lar arasında çalışır. Videoya uyarlanmış hâli ViViT'tir (Video Vision Transformer).

Slayttaki üç yaklaşım (ekrandan, 00:40:00):

- **Çarpanlara ayrılmış dikkat (factorized attention):** Dikkat uzay ve zaman üzerinde ayrı ayrı uygulanır. Şekilde video "embed to tokens" ile token'lara çevrilir, konum ve token gömmesi eklenir, $L$ katmanlı dönüştürücü kodlayıcıdan (Layer Norm, çok başlı nokta çarpımı dikkat, MLP) geçer ve MLP başı sınıfı verir. Kaynaklar: Bertasius vd., "Is Space-Time Attention All You Need for Video Understanding?", ICML 2021; Arnab vd., "ViViT: A Video Vision Transformer", ICCV 2021; Neimark vd., "Video Transformer Network", ICCV 2021.
- **Havuzlama modülü: token sayısını azaltma.** $THW \times D$ boyutlu $X$ girdisi üç doğrusal katmanla $\hat{Q}, \hat{K}, \hat{V}$'ye dönüştürülür; her biri havuzlanarak ($\mathrm{Pool}_Q$, $\mathrm{Pool}_K$, $\mathrm{Pool}_V$) $\hat{T}\hat{H}\hat{W} \times D$ boyutuna indirilir; $Q$ ile $K$ çarpılıp ölçeklenir (MatMul & Scale), softmax uygulanır ($\hat{T}\hat{H}\hat{W} \times \hat{T}\hat{H}\hat{W}$), $V$ ile çarpılır; artık yoldaki girdi de $\mathrm{Pool}_Q$ ile havuzlanıp "Add & Norm" ile eklenir. Kaynaklar: Fan vd., "Multiscale Vision Transformers", ICCV 2021; Li vd., "MViTv2", CVPR 2022.
- **Video maskeli otokodlayıcılar: verimli ve ölçeklenebilir önceden eğitim.** Videonun bir kısmı maskelenir (tüp maskeleme), kodlayıcı görünen kısmı işler, kod çözücü maskelenen kısmı yeniden kurmaya çalışır. Kaynaklar: Tong vd., "VideoMAE", NeurIPS 2022; Feichtenhofer vd., "Masked autoencoders as spatiotemporal learners", NeurIPS 2022; Wang vd., "VideoMAE V2", CVPR 2023.

Sunumda bunun çok güncel bir çalışma alanı olduğu ve video maskeli otokodlayıcılarla başarının çok arttığı belirtildi. Slayttaki karşılaştırmada, en baştaki kare başına CNN yaklaşımına göre başarının yaklaşık 1.5 kat arttığı; LSTM gibi tekrarlayan yapıların başarıyı biraz, önceden eğitimin daha fazla, dönüştürücü yapılarının ise çok daha belirgin biçimde artırdığı aktarıldı. <!-- BELİRSİZ: Bu karşılaştırma slaytının değerleri karede görülmedi. -->

## 11. Diğer Video Anlama Görevleri

### 11.1 Görünüş, yavaş ve hızlı hareketten eylem tanıma

Bir slaytta bir eylemin üç temsili gösterildi: görünüş (tek kare), yavaş hareketlerden oluşan değişim ve hızlı hareketlerden oluşan değişim. Sunan öğrenci sınıfa bu temsillere bakarak hareketi tahmin edip edemeyeceklerini sordu (bkz. Örnek Sorular). Birinci örnek halter kaldırma, ikinci örnek makyaj yapma idi. Hareketin olmadığı durum, az olduğu durum ve hızlı olduğu durum birlikte kullanılarak tahmin yapılabilir; bu, yalnız modelin değil insan gözünün de az çok yapabildiği bir şeydir.

### 11.2 Zamansal eylem yerelleştirme

Uzun ve sahnesi değişen videolarda yalnız eylemin ne olduğu değil, nerede başlayıp nerede bittiği de bulunur: "koşma şurada başladı, şurada bitti", "zıplama şurada başladı, şurada bitti". Bir video içinde birden çok eylem olabilir ve bunların başlangıç ve bitiş anları tespit edilir. Bu konudaki başlangıç çalışmalarından biri 2018 tarihli bir makaledir ve üzerine birçok gelişme yapılmıştır.

### 11.3 Uzay-zamansal eylem tespiti

Burada eylem hem zamanda hem uzayda yerelleştirilir: kişi bir sınırlayıcı kutu içine alınır ve "telefonla konuşuyor", "telefona bakıyor", "telefonu cevaplıyor" gibi eylemler kutuyla birlikte verilir.

### 11.4 Görsel-işitsel video anlama

Bir başka çalışma alanı, hem ses hem görüntü işleyerek kimin konuştuğunu ayırt etmektir: model "şu an ikisi de konuşuyor", "şu an yalnız soldaki konuşuyor" diyebilir ve konuşmacıların seslerini ayırabilir (ekrandan, 00:45:00: Gao vd., VisualVoice, CVPR 2021). Benzer şekilde müzik videolarında hangi enstrümanın çaldığı ya da sesin hangi enstrümandan geldiği ayırt edilebilir. Bu yapıların içinde çeşitli kodlayıcı-kod çözücü mimarileri bulunur.

> **Ders sonrası not:** Sunumda CVPR "görüntü işleme dergisi" olarak anıldı; CVPR bir dergi değil, bilgisayarla görme alanının önde gelen konferansıdır.

### 11.5 Verimli video modelleri

Videoyu verimli işlemek için tasarlanmış modeller de vardır; slaytta örnek olarak MoViNets anıldı.

### 11.6 Birinci şahıs çok kipli video anlama

İnsanın taktığı bir gözlükteki kameradan alınan birinci şahıs (egocentric) videolarla eylem tahmini, konuşan kişiyi analiz etme, kişileri tanıma ya da sahne hakkında bilgi verme gibi görevler çalışılmaktadır. Sürekli bir akış olduğu için bunu tek tek görüntülerle yapmak yeterli başarı vermez; video olarak işlemek gerekir. Bu çalışmalar büyük dil modelleriyle de desteklenmektedir (slayttaki örnek 2024 tarihlidir). Sunan öğrenci bunu dönem projesine benzetti: projede görüntüden metin üretilecekti; videolardan da dil modelleriyle metin üretmek mümkündür.

## 12. Görüntüden Metin Üretme ile Sınıflandırma Ayrımı

Sunumdan sonra hoca, dönem projesi önerileri üzerinden görüntüden metin üretme (image captioning) problemine ilişkin bazı akademik noktaları tartıştı.

### 12.1 Metin üretme mi, sınıflama mı?

Bir görüntüdeki kuşun türünü 200 sabit sınıftan biri olarak bulmak bir sınıflama problemidir, metin üretme problemi değildir. Metin üretmede çıktı sabit bir kümeden seçilmez; model cümleyi kendisi kurar.

> **Hocanın vurgusu:** Önce sınıflayıp sonra bu sınıfa göre sabit bir kalıptan cümle oluşturuluyorsa, bu metin üretme sayılmaz. Cümleyi model yazıyorsa metin üretme olur.

**Soru:** Kuş veri kümesinde her görüntü için 4-5 açıklama varsa (tür, kanat rengi, gaga vb.), model bu özellikleri anlatan bir açıklama üretirse bu da metin üretme sayılır mı?
**Cevap:** Görüntüden kanat uzunluğu gibi ölçüleri çıkarmak zordur, ama renk, şekil gibi özellikleri anlatan bir açıklama olabilir. Bunun için eğitim verisi olarak bu bilgiler karıştırılarak verilebilir: birinci örnekte "kanat uzunluğu, cins, renk" sırasıyla, ikincisinde "renk, kanat uzunluğu, cins" sırasıyla. Çıktı modelin kendi kurduğu bir cümle olursa bu kabul edilebilir.

Benzer şekilde, görüntüden bir açıklama üretip sonra bu açıklamanın duygu analiziyle sınıflanması ve sınıfa göre bir öneri seçilmesi de sınıflama adımları içerir; metin üretme projesi için görüntüden metin üretmek yeterlidir.

### 12.2 Daha ilginç metin üretme problemleri

- **Zaman içinde görüntülerden özet:** Bir gün boyunca çekilen fotoğraflardan o gün ne yapıldığının bir kaydı (log) çıkarılabilir. Model elindeki özet metnini her yeni görüntü geldikçe güncelleyebilir; bu durumda girdi hem metin hem görüntü, çıktı metindir.
- **Uzaktan algılamada değişim yorumlama:** Aynı yerin farklı zamanlarda çekilmiş uydu görüntüleri varsa, aradaki farkların yorumlanması (ormanların azalması, çölleşme, gecekondulaşma gibi) yalnız görüntüyü betimlemekten daha ilginç bir problemdir.

### 12.3 Veri kümesi ve önceden eğitilmiş model

Bir metin üretme modelini eğitebilmek için görüntüler ve onlara ait açıklamalar (caption) gerekir; örneğin Flickr tabanlı veri kümeleri (Flickr30k gibi) bu amaçla kullanılır. Hoca şu iki soruya bakılmasını önerdi:

- Veri kümesi var mı?
- Önceden eğitilmiş bir model var mı, ince ayar (fine-tuning) yaparak işin içinden çıkılabilir mi?

Birkaç GB'lık bir görüntü veri kümesiyle sıfırdan eğitim sıradan bir bilgisayarı zorlayabilir.

Aynı veri kümesi farklı çalışmalarda kullanılabilir, ama çalışmanın dayandırıldığı makale ve uygulama farklı olmalıdır; herkes aynı makaleyi temel alırsa ortaya aynı proje çıkar.

## Örnek Sorular

**1.** (ekrandan, 00:20:00) Aşağıdaki üç küçük mimari arasındaki fark nedir? Geç birleştirme: Conv2D(3×3, 3→12) → Pool2D(4×4) → Conv2D(3×3, 12→24) → GlobalAvgPool; erken birleştirme: Conv2D(3×3, 3·20→12) → Pool2D(4×4) → Conv2D(3×3, 12→24) → GlobalAvgPool; 3B CNN: Conv3D(3×3×3, 3→12) → Pool3D(4×4×4) → Conv3D(3×3×3, 12→24) → GlobalAvgPool. Giriş $3 \times 20 \times 64 \times 64$.

> **Çözüm (slayttan):** Fark, zamansal bilginin ne zaman birleştirildiğidir. Geç birleştirme uzayda yavaş yavaş, zamanda en sonda (global havuzlamada) tek seferde birleştirir: alıcı alan $1\times3\times3 \to 1\times6\times6 \to 1\times14\times14 \to 20\times64\times64$. Erken birleştirme zamanda en başta tek seferde birleştirir: $20\times3\times3 \to 20\times6\times6 \to 20\times14\times14$. 3B CNN hem uzayda hem zamanda yavaş yavaş birleştirir ("slow fusion"): $3\times3\times3 \to 6\times6\times6 \to 14\times14\times14$; zaman uzunluğu 20'den 5'e iner. Alıcı alan değerleri python ile kontrol edildi.

**2.** (derste sözlü, 00:41:34) Bir eylemin görünüşü (tek kare), yavaş hareketlerden ve hızlı hareketlerden oluşan değişimi gösteriliyor. Bu temsillere bakarak hangi hareket olduğunu tahmin edebilir misiniz?

> **Cevap (derste verildi):** Birinci örnek halter kaldırma, ikinci örnek makyaj yapmadır. Hareketin olmadığı, az olduğu ve hızlı olduğu durumlar birlikte kullanılarak tahmin yapılabilir.

**3.** (derste sözlü, 01:29:38) Bir veri kümesinde her kuş görüntüsü için tür, kanat rengi, gaga gibi özellikleri anlatan açıklamalar varsa, kuşun özelliklerini anlatan bir açıklama üretmek metin üretme problemi sayılır mı?

> **Cevap (derste verildi):** Önce sınıflayıp sonra sabit kalıptan cümle oluşturuluyorsa sayılmaz. Özellik bilgileri eğitim verisinde farklı sıralarla karıştırılarak verilir ve çıktı modelin kendi kurduğu cümle olursa sayılır.

## Dersin Toparlaması

Bu derste görüntü anlama yöntemlerinin videoya nasıl genişletildiği incelendi. Video, zaman ekseni eklenmiş 4 boyutlu bir tensördür ve çok büyük olduğu için düşük fps'li kısa kliplerle çalışılır. Video sınıflandırma için tek kare CNN, geç birleştirme, erken birleştirme ve 3B CNN yaklaşımları karşılaştırıldı; aralarındaki temel fark zamansal bilginin ne zaman birleştirildiğidir. 3B konvolüsyon zamansal kaydırmaya karşı değişmezlik sağlar ama pahalıdır (C3D, VGG-16'nın yaklaşık 2.9 katı işlem ister). Hareket bilgisini açıkça kullanmak için optik akış ve iki akışlı ağlar, kısa kliplerin ötesindeki uzun süreli yapı için CNN + RNN, tekrarlayan CNN ve öz-dikkat tabanlı yerel olmayan bloklar ele alındı. Görüntüyle önceden eğitilmiş modellerin videoya aktarılması ve video görü dönüştürücüleri (çarpanlara ayrılmış dikkat, MViT, VideoMAE) ile başarının belirgin biçimde arttığı görüldü.

Son olarak zamansal eylem yerelleştirme, uzay-zamansal tespit, görsel-işitsel konuşmacı ayırma ve birinci şahıs video anlama gibi güncel görevlere değinildi. Hocanın proje tartışmasında ise görüntüden metin üretmenin, çıktıyı sabit bir kümeden seçen sınıflamadan ayrıldığı; cümleyi modelin kendisinin üretmesi gerektiği vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
