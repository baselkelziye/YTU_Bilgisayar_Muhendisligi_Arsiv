# Ders 5 Genişletilmiş Notu: Öğrenci Proje Sunumları II: Dinamik Evrişim, Difüzyonla 3B Saç, Röntgen Raporu Üretimi, Bakış Hedefi, Parça Prototipleri, Makine Unutması ve Beyin MR Ön Eğitimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Yapısı
- 2. Frekans Tabanlı Dinamik Evrişim (FDConv) ve Dalgacık Varyantı
- 3. Tek Görüntüden Difüzyonla 3B Saç Modelleme (DiffLocks)
- 4. Göğüs Röntgeninden Radyoloji Raporu Üretimi (MambaXray-VL)
- 5. Bakış Hedefi Tahmini: Gaze-LLE'de CLIP Omurgası
- 6. Parametrik Olmayan Parça Prototipleriyle Yorumlanabilir Sınıflandırma
- 7. Metinden Görüntü Modellerinde Unutma Yanılsaması
- 8. Beyin MR için Çok Modaliteli Ön Eğitim (BrainMVP)
- 9. Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Yapısı

Bu ders, dönem projesi sunumlarının ikinci haftasıdır. Her öğrenci güncel bir bilgisayarla görme makalesini seçti, makalenin yöntemini anlattı, yayımlanmış kodu kendi bilgisayarında çalıştırdı ve makalede olmayan bir deney ekledi (omurga değiştirmek, farklı bir dönüşüm denemek, çapraz veri seti testi yapmak gibi). Sunumlar yaklaşık 15-20 dakikadır. Her sunumdan sonra hoca sorular sordu. Hoca sunumlara özellikle "neden bu konuyu seçtiniz" sorusuyla başlanmasını istedi. Aşağıda sunumlar ders sırasıyla anlatılıyor. Sunumları yapanlar "bir öğrenci" diye anılıyor.

## 2. Frekans Tabanlı Dinamik Evrişim (FDConv) ve Dalgacık Varyantı

### 2.1 Problem: statik filtreler

İlk sunum "Frequency Dynamic Convolution for Dense Image Prediction" (CVPR 2025) makalesini inceledi (ekrandan, 00:25:00). CNN'ler görüde başarılıdır ve filtreleri eğitimde öğrenilir. Ancak eğitim bittikten sonra filtreler sabittir: Kedi görüntüsüne de araba görüntüsüne de aynı $W$ uygulanır, girdi değişse bile filtre değişmez. Slayttaki özet cümle şuydu: "Statik filtreler girdi çeşitliliğini yakalayamaz" (ekrandan, 00:10:00). Makaleye göre bu durum modelin temsil kapasitesini sınırlar.

Dinamik evrişimin amacı, sabit $W$ yerine her girdiye özel bir $W$ üretmektir. Bunu daha önce deneyen CondConv, birden fazla statik ağırlık kümesini girdiye göre birleştiriyordu. Öğrencinin aktardığına göre bu yöntemin iki sorunu vardı: Parametre sayısı çok artıyordu ve üretilen ağırlıklar birbirine çok benziyordu (aralarındaki kosinüs benzerliği yaklaşık %88). Yani çeşitlilik neredeyse yoktu.

### 2.2 FDConv'un bileşenleri

FDConv üç bileşenden oluşur:

- **FDW (Fourier Disjoint Weight):** Tek bir parametre havuzu 2B FFT ile frekans alanına geçirilir. Frekans bileşenleri birbiriyle örtüşmeyen $n$ gruba bölünür. $n$ bir hiperparametredir. Her grup ters dönüşümle ayrı bir filtreye dönüşür.
- **KSM (Kernel Spatial Modulation):** Girdiye bakarak her filtre grubu için bir dikkat skoru üretir. Örneğin $n=4$ ise dört skor çıkar. Dinamiklik buradan gelir.
- **FBM (Frequency Band Modulation):** Frekans bantlarını uzaysal olarak modüle ederek uzaysal çeşitlilik sağlar.

Slayttaki karşılaştırma şemasına göre üç katmanın akışı şöyledir (ekrandan, 00:15:00):

```text
Baseline (Conv2d):   Girdi x -> Sabit W -> y = W * x -> Çıktı y
FDConv (Fourier):    Girdi x -> P'yi FDW ile n ayrık gruba böl -> KSM ile pi üret (x'e bağlı)
                     -> n x iDFT -> sum_i pi_i W_i = W^(x) -> y = W^(x) * x -> Çıktı y
WDConv (Dalgacık):   Girdi x -> P'yi DWT ile n gruba böl -> KSM ile pi üret (x'e bağlı)
                     -> n x iDWT -> sum_i pi_i W_i = W^(x) -> sqrt(N) normalizasyon
                     -> y = W^(x) * x -> Çıktı y
```

Formül olarak dinamik filtre $\hat{W}(x)=\sum_{i=1}^{n}\pi_i(x)\,W_i$ ve çıktı $y=\hat{W}(x)*x$ biçimindedir.

Bu yöntem yalnız öznitelik çıkarıcıyı (backbone) değiştirir. FPN/neck ve head kısımlarındaki evrişimler sabit Conv2d olarak kalır. Değişen katman sayısı sınıflandırma modelinde 19, nesne tespiti modelinde 52'dir (ekrandan, 00:15:00).

### 2.3 Öğrencinin katkısı: dalgacık tabanlı dinamik evrişim

Öğrenci, Fourier dönüşümü yerine ayrık dalgacık dönüşümü (DWT) kullanan bir varyant ekledi (WDConv). Gerekçesi şuydu: Fourier dönüşümü karmaşık sayılar üretir ve uzaysal konum bilgisini kaybeder. Dalgacık dönüşümüyle gerçek sayılarla çalışılır ve uzaysal yerellik korunur.

### 2.4 Deney düzeni

- **Sınıflandırma:** ResNet-18, Tiny ImageNet'in 64×64 çözünürlüklü bir alt kümesi. Öğrenci 50.000 eğitim ve 5.000 test görüntüsü kullandı, 10 epok eğitti.
- **Nesne tespiti:** ResNet-50 backbone, FPN neck ve head içeren Faster R-CNN; Pascal VOC 2007 (yaklaşık 5.000 eğitim ve 5.000 test görüntüsü), 12 epok.
- Ayarlar olabildiğince eşit tutuldu. Nesne tespitinde dinamik modellerde gradyan patlaması görüldüğü için öğrenme oranı düşürüldü. Dinamik katmanlar bellekte çok yer kapladığı için 40 GB VRAM'li GPU'da bile batch boyutu küçültüldü.

> **Ders sonrası not:** Öğrenci Pascal VOC 2007'yi COCO'nun bir alt kümesi olarak tanıttı. Doğrusu, Pascal VOC ile COCO ayrı veri setleridir. VOC 2007'nin 20 sınıfı vardır, COCO'nun 80. Öğrenci ayrıca Tiny ImageNet'in normalde 150.000 eğitim görüntüsü olduğunu söyledi. Tiny ImageNet'te büyük olasılıkla 100.000 eğitim, 10.000 doğrulama ve 10.000 test görüntüsü vardır.

### 2.5 Sonuçlar

Sınıflandırmada FDConv hiçbir ayarda iyi sonuç vermedi. WDConv baseline'a yakın kaldı ama geçemedi. Hız tarafında fark çok büyüktü: Baseline saniyede yaklaşık 10.000 çıkarım yaparken dinamik varyantlar 400'ün altında kaldı. Nesne tespitinde de iki dinamik varyant hem FPS'te hem başarımda baseline'ın gerisinde kaldı, üstelik parametre sayıları daha fazlaydı. Sınıf bazlı AP@0.5 grafiğinde baseline 20 sınıfın hepsinde üstündü (ekrandan, 00:20:00). Küçük nesnelerde dinamik modeller daha da başarısızdı. Görsel örneklerde dinamik modeller bazı görüntülerde kişiyi bile bulamadı, dalgacık modeli bir görüntüde olmayan büyük bir nesne (kanepe) gördü.

Öğrencinin "dinamik varyantlar neden geride kaldı" sorusuna cevabı:

- VOC, COCO'ya göre 20-30 kat küçük bir veri setidir ve epok sayısı azdı.
- Gradyan patlaması yüzünden öğrenme oranı düşürüldü, bu da yakınsamayı yavaşlattı. Gradyan normu baseline'da ilk epokta küçükken dinamik modellerde 50 ile 300 arasına çıkıyordu.
- Küçük batch boyutu nedeniyle model aynı sürede daha az veri gördü.
- Bu katmanların CUDA için optimize edilmiş karşılıkları yok, bu yüzden hız çok düşük.

Gelecek çalışma olarak daha uzun eğitim ve büyük veri seti (COCO, tam ImageNet), farklı dalgacık türleri ve dinamik evrişimin neck ve head'e de uygulanması önerildi.

### 2.6 Soru-cevap

**Soru:** Baseline ile karşılaştırınca parametre sayısı neredeyse değişmemiş. $W_2$, $W_3$ gibi matrisler eklendiği halde bu nasıl mümkün? **Cevap:** Değişiklik yalnız backbone'daki evrişimlerde. Neck ve head'de değişiklik yok, pooling katmanlarının da parametresi yok. Grup sayısı $n$ küçük (4) tutuldu. Makalede de artış yaklaşık %20 düzeyinde bildiriliyor. Daha büyük $n$ seçilseydi parametre sayısı daha çok artardı.

**Soru:** Makalede baseline ile önerilen yöntemin başarımları arasında ne kadar fark var? **Cevap:** Öğrenci bunu slayta koymamıştı, makaleyi açıp baktı. ResNet tabanlı modelde başarım 40,7'den 43,8'e çıkıyor, yani yaklaşık 3 puanlık bir artış var. Bunun karşılığında hesap maliyeti ve parametre sayısı artıyor ve katmanlar optimize değil.

> **Hocanın vurgusu:** Makaledeki baseline ve önerilen yöntem sonuçlarının bir tabloda verilmesi gerekir. Burada küçük bir başarım artışı için ödenen maliyet büyük. Hocanın benzetmesiyle, "attığımız taş ürküttüğümüz kurbağaya değmiyor".

## 3. Tek Görüntüden Difüzyonla 3B Saç Modelleme (DiffLocks)

### 3.1 Problem ve literatür

İkinci sunum, önden çekilmiş tek bir fotoğraftan difüzyon modeliyle 3B saç modeli üreten bir çalışmayı (DiffLocks) inceledi (ekrandan, 00:40:00). Öğrenci bu konuyu, difüzyon modellerini (Stable Diffusion gibi) daha iyi tanımak için seçtiğini söyledi.

Literatürde üç yaklaşım var:

- **Çok görüntülü (multi-view):** Birçok açıdan çekilmiş görüntü ister. Stüdyo ortamı, kontrollü aydınlatma ve kamera kurulumu gerekir, veri toplamak zordur.
- **Tek görüntülü (single-view):** İncelenen makale bu gruptadır. Önceki yöntemler kıvırcık ve afro saçta yetersizdir.
- **Üretken (generative):** HAAR gibi metinden saç üreten yöntemler.

Mevcut yöntemlerin ortak sorunları şunlardır: Kıvırcık, afro, topuz gibi karmaşık saç tiplerini içeren yüksek çeşitlilikte bir veri seti yoktur. Ayrıca post-processing adımları çalışma süresini çok uzatır. Makalenin hedefi, tek bir RGB ön cephe görüntüsünden kısa sürede 3B saç modeli üretmektir.
<!-- BELİRSİZ: Karşılaştırılan yöntemlerin adları altyazıda bozuk ("Neural HD Air", "Hairside", "GroomGen", "HAAR"); büyük olasılıkla Neural Haircut, HairStep, GroomGen ve HAAR. -->

### 3.2 Genel akış

Slayttaki şemaya göre akış üç aşamadır (ekrandan, 00:35:00):

```text
RGB conditioning:  RGB girdi -> DINOv2 -> CLS token + yerel öznitelikler (global koşul)
Scalp Diffusion:   Gürültülü doku -> Difüzyon modeli (cross-attention ile koşullu)
                   -> kafa derisi dokusu (scalp texture) + yoğunluk haritası (density)
Strand Decoding:   UV eşleme -> teksellerden olasılıksal örnekleme -> 64 boyutlu z
                   -> tel kod çözücü G() -> 256 noktalık tel; 100K tel paralel -> 3B saç
```

Slayttaki üç kutu da aynı aşamaları özetliyordu: veri üretimi (Blender geometry nodes ile 40.000 sentetik saç ve RGB), parametreleştirme (VAE ile tel gizli kodları ve kafa derisi doku haritası) ve koşullu difüzyon (HDiT mimarisi, görüntü koşullu gürültü giderme).

### 3.3 Sentetik veri üretimi

40.000 farklı saç modeli üretildi. Her modelde kafa derisi üzerinde 100.000 saç teli örneklendi. Görüntüler 768×768 çözünürlüktedir. Üretim için önce seyrek bir temel yapı kuruldu: yaklaşık 50 rehber tel (guide strand). Bu teller elle tanımlandı. Ardından kıvırcıklık, eğrilik, afro yapısı ve kümelenme (clumping) rastgele değiştirilerek rehber tellerin etrafında farklı saç türleri oluşturuldu.

### 3.4 Tel parametreleştirme

Bir saç teli 256 noktadan oluşur. 100.000 teli doğrudan üretmek hesap açısından çok pahalıdır. Bu yüzden her tel bir encoder ile 64 boyutlu bir gizli uzaya indirgenir ve sonra paralel olarak kod çözülür. VAE eğitiminde önceki çalışmalardaki konum kaybı (position loss) ve yön kaybı (direction loss) kullanılır: Üretilen tel ile gerçek tel arasındaki konum ve yön farkı ölçülür. Afro gibi karmaşık saçlarda başarım kaybı olmaması için bir de eğrilik kaybı eklenir. Son kayıp bu terimlerin normalize edilmiş birleşimidir.
<!-- BELİRSİZ: Öğrenci telin boyutunu "256 x 256 x 256" diye söyledi; altyazı bozuk. -->

### 3.5 Kafa derisi dokusu ve yoğunluk haritası

Kafa derisi bir UV dokusu olarak temsil edilir. Dokunun her noktasına piksel yerine teksel denir. Her telin gizli kodu, telin çıktığı teksele yerleştirilir. Sorun şudur: Kellik olan bölgelerde ya da teller arasında boş tekseller kalır ve bu boşluklar sistemde sorun yaratır. Bu yüzden push-pull adlı bir interpolasyonla tanımsız tekseller doldurulur. Ayrıca bir yoğunluk haritası (density map) tutulur. Bu harita her teksel için oradan tel çıkma olasılığını verir. Doku ve yoğunluk birlikte saç modelini bir görüntü gibi temsil eder (ekrandan, 00:40:00).

### 3.6 Koşullu difüzyon

Difüzyon modeli olarak Hourglass Diffusion Transformer (HDiT) kullanılır. Kum saati biçimli bu mimaride gürültü giderici ağ $D_\theta$, kafa derisi dokusunu ve yoğunluk haritasını birleştiren $y=[T,D]$ hedef değişkeni üzerinde eğitilir (ekrandan, 00:40:00). Difüzyon modelleri önce veriye gürültü ekler, sonra gürültüyü adım adım gidermeyi öğrenir. Koşul olarak önceden eğitilmiş DINOv2'den çıkarılan global (CLS token) ve yerel öznitelikler cross-attention ile modele verilir.

### 3.7 Sonuçlar

- Kellik ve kıvırcık saçta önceki yöntemlere göre belirgin başarım farkı var. Öğrenci, en gevşek eşikte baseline'a göre %41,87'lik bir artış aktardı.
- Değerlendirmede üretilen tellerle gerçek teller arasındaki mesafe (mm) ve açı (derece) eşikleri kullanılır. Öğrenci üç eşik çiftinden söz etti; en sıkı eşikte bir karşılaştırma yönteminin biraz daha iyi olduğunu belirtti.
- Diğer yöntemler segmentasyon ve büyütme/iyileştirme (growing, refinement) gibi post-processing adımları nedeniyle 18-50 saniye civarında sürerken DiffLocks yaklaşık 2,33 saniye sürer. Bunun nedeni post-processing olmaması ve gizli kodların paralel çözülmesidir.
<!-- BELİRSİZ: Eşik değerleri altyazıda "4.40", "2'ye 20'lik", "1'e 10'luk" diye geçiyor; büyük olasılıkla 4 mm/40°, 2 mm/20° ve 1 mm/10°. Diğer yöntemlerin süreleri de altyazıda net değil. -->

### 3.8 Uygulama deneyimi

Kodun bağımlılık sürümleri paylaşılmamıştı. Öğrenci farklı sanal ortamlar ve Python sürümleriyle kütüphane çakışmalarını çözmeye çalıştı. 40.000 sentetik veriyi indirip eğitim yapmak mümkün olmadığı için hazır checkpoint ağırlıklarıyla test yaptı. Windows'ta Flash Attention 2 bulunmadığı için kodu "query chunking" ile (dikkat hesabını parça parça yaparak) yeniden düzenledi. Çalışma süresi sorun olmadı ama sonuç bozuk çıktı. Ubuntu WSL üzerinde sıfırdan kurulum yapınca doğru sonucu aldı. Donanımı makaledekinden zayıf olduğu için süreler biraz daha uzun çıktı. Kendi çektiği bir fotoğrafta saçın yanları ve arkası iyi modellendi, ama yüzün önüne düşen bir tutam bozuk aktarıldı.

**Soru:** Model yeniden eğitilmeden yalnız hazır ağırlıklarla test edildi; en sağdaki kötü çıktı iyileştirilemez miydi? **Cevap:** Öğrenciye göre model tek görüntüyle çalıştığı için önden sarkan saç tutamını doğru yorumlayamadı. Hoca, saçın yüzü kapatmadığı bir görüntüyle daha iyi sonuç alınabileceğini söyledi.

## 4. Göğüs Röntgeninden Radyoloji Raporu Üretimi (MambaXray-VL)

### 4.1 Problem

Üçüncü sunum CVPR 2025'te önerilen CXPMRG-Bench ve MambaXray-VL çalışmasını inceledi. Problem, bir ya da birden fazla göğüs röntgeni görüntüsünden (örneğin bir önden, bir yandan çekim) otomatik radyoloji raporu üretmektir. Bu yalnız bir görüntü anlama problemi değil, aynı zamanda bir doğal dil üretme problemidir. Asıl zorluk akıcı cümle kurmak değil, klinik olarak doğru ve eksiksiz içerik üretmektir.

Makalenin katkıları üç başlıkta toplanır: CheXpert Plus üzerinde sistematik bir benchmark, üç aşamalı eğitimle Mamba tabanlı bir görsel backbone ve farklı veri setlerinde ince ayar yapılmış modeller.

### 4.2 Veri kümeleri

Slayttaki bilgiler (ekrandan, 01:00:00):

| Veri kümesi | Eğitim | Doğrulama | Test | Not |
| :--- | ---: | ---: | ---: | :--- |
| IU-Xray | 2069 | 296 | 590 | Küçük; hızlı deney ve ablation için uygun |
| MIMIC-CXR | 156387 | 696 | 594 | Daha büyük ve heterojen, daha zor dağılım |
| CheXpert Plus | 40463 | 5780 | 11562 | Makalenin merkezindeki benchmark |

IU-Xray doğrudan indirilebiliyor, diğer ikisi için erişim izni gerekiyor. Öğrenciye göre CheXpert Plus yaklaşık 64.000 hastadan toplanmış, 240.000'e yakın örnek içeriyor ve veriler sentetik değil.

### 4.3 Yöntem

Yöntem üç aşamalıdır:

- **Aşama 1:** Görsel backbone (Mamba tabanlı) için otoregresif ön eğitim.
- **Aşama 2:** Görüntü ve rapor temsilleri, birinci aşamada eğitilen backbone kullanılarak karşıtlıklı (contrastive) biçimde hizalanır.
- **Aşama 3:** Yapı, her veri seti için ayrı ayrı doğrudan rapor üretimi görevinde ince ayar görür. Metin tarafında Llama 2 tabanlı bir dil modeli kullanılır.

### 4.4 Kurulum ve deneyler

Öğrencinin ilk işi kodu çalışır hale getirmek oldu: bağımlılıkları temizledi, PyTorch-CUDA uyumunu ayarladı, Mamba SSM uyumsuzluklarını ve çıkarımdaki import ve skor hatalarını düzeltti. Llama 2 kullanan MIMIC ve CheXpert modelleri 16 GB VRAM'e sığmadığı için dil modelini 8 bit kuantize etti. Eğitim yapmadı, makalenin paylaştığı ince ayarlı modelleri test etti.

Deney stratejisi şuydu: Önce IU-Xray'den küçük bir alt küme ("tiny") oluşturup decoding ayarlarını burada denedi, en iyi ayarı tam test setine taşıdı. Böylece büyük sette çok sayıda ayar denemek gerekmedi. Aynı hattı MIMIC ve CheXpert Plus'ta da uyguladı. Sonuçlar beam search'ün greedy search'e göre belirgin biçimde iyi olduğunu gösterdi.

> **Ek bilgi (derste anlatılmadı):** BLEU-4, üretilen metinle referans metin arasında 4 kelimeye kadar n-gram örtüşmesini ölçer. ROUGE-L, en uzun ortak alt diziye dayanır. CIDEr, n-gramları TF-IDF ile ağırlıklandırıp birden fazla referansla uyumu ölçer; nadir ve bilgi taşıyan ifadeleri daha çok ödüllendirir. Üçü de kelime örtüşmesine baktığı için klinik doğruluğu tam ölçmez.

Nihai sonuçlar (ekrandan, 01:10:00):

| Veri kümesi | Makale BLEU-4 | Makale ROUGE-L | Makale CIDEr | Öğrenci BLEU-4 | Öğrenci ROUGE-L | Öğrenci CIDEr |
| :--- | ---: | ---: | ---: | ---: | ---: | ---: |
| IU-Xray | 0.185 | 0.371 | 0.524 | 0.1813 | – | 0.4902 |
| MIMIC-CXR | 0.133 | 0.289 | 0.241 | 0.1045 | 0.2598 | 0.2206 |
| CheXpert Plus | 0.112 | 0.276 | 0.139 | 0.1193 | 0.2860 | 0.2856 |

Slayttaki nota göre IU-Xray ve MIMIC-CXR sonuçları makalenin ek materyalindeki MambaXray-VL-Large satırından, CheXpert Plus sonucu ana makaledeki Tablo 1'den alındı. BLEU-4 değerleri birbirine yakın çıktı. CheXpert Plus'ta CIDEr öğrencinin deneyinde belirgin biçimde yüksek çıktı. Öğrenci bunu, makalede ön işlemenin (noktalama işaretlerinin nasıl kaldırıldığı gibi) ayrıntılı anlatılmamasına ve değerlendirme protokolündeki farklara bağladı.

### 4.5 Çapraz veri seti testleri

Makalede olmayan bu testte bir veri setiyle ince ayar yapılmış checkpoint başka veri setinde test edildi (ekrandan, 01:05:00):

| Yön | BLEU-4 | CIDEr |
| :--- | ---: | ---: |
| MIMIC checkpoint → IU tiny | 0.1179 | 0.4375 |
| IU checkpoint → MIMIC tiny | 0.0518 | 0.1792 |
| IU checkpoint → CheXpert tiny | 0.0258 | 0.1268 |
| CheXpert checkpoint → IU tiny | 0.0537 | 0.0052 |
| MIMIC checkpoint → CheXpert tiny | 0.0174 | 0.0660 |
| CheXpert checkpoint → MIMIC tiny | 0.0906 | 0.3876 |
| IU checkpoint → MIMIC full | 0.0379 | 0.0353 |
| MIMIC checkpoint → IU full | 0.0454 | 0.0122 |

Karşılaştırma için IU modelinin kendi tam test setindeki sonucu BLEU-4 0,18 ve CIDEr 0,49'dur. Slayttaki yoruma göre alan içi (in-domain) ve alan dışı (cross-domain) arasında çok güçlü bir fark var. Özellikle CIDEr'deki keskin düşüş, veri dağılımı değişince semantik uyumun hızla bozulduğunu gösteriyor.

### 4.6 Nitel analiz

Skorlar tek başına yeterli olmadığı için öğrenci üretilen raporları elle de inceledi. İyi örnekte (IU veri setinden, önden ve yandan iki görüntü) model referans raporu neredeyse tamamen yakaladı. Kötü örnekte bazı özgün bulguları kaçırdı. Model normal ya da normale yakın vakaları temiz biçimde ifade ediyor, ama özgün bulgular kayboluyor ve en sık gördüğü genel "normal" rapor kalıbına kaçıyor.

### 4.7 Soru-cevap

**Soru:** Çapraz testte MIMIC checkpoint'iyle IU'yu test ediyorsun. IU modelinin kendi veri setindeki başarımı neydi? **Cevap:** Tam IU testinde BLEU-4 0,18, CIDEr 0,49. Alan içi sonuçlar çapraz sonuçlardan belirgin biçimde daha iyi.

**Soru:** "MR" ile manyetik rezonans mı kastediliyor? **Cevap:** Hayır. Görüntüler röntgendir (X-ray), MR burada "medical report generation" kısaltmasından geliyor.

**Soru:** Bütün veri setleri göğüs röntgeni ve terminoloji ortak. Veri setleri birleştirilerek daha güçlü bir model eğitilebilir mi? **Cevap:** Mümkün, ama çok GPU belleği gerekir. Makale yazarları A100 kümesi kullanmıştı, öğrenci çıkarım için bile dil modelini kuantize etmek zorunda kaldı. Hoca, iki veri setiyle eğitip üçüncüsüyle test etmenin genelleme yeteneğini ölçmek için iyi bir düzen olacağını önerdi.

**Soru:** Bu tür çalışmalarda veri artırma kullanılıyor mu? Görüntüde kolay, peki metinde (raporda) artırma mümkün mü? **Cevap:** Makalede veri artırma kullanılmamış. Öğrenciye göre ikinci aşamada görüntü ve rapor yan yana verilip karşıtlıklı kayıp hesaplandığı için görüntü artırılırsa rapordaki ilgili cümlenin de ona göre değişmesi gerekir. Bu da metin tarafında dikkatli bir eşleştirme ister.

> **Hocanın vurgusu:** Veri artırmadaki en büyük sorunlardan biri veri sızıntısıdır (data leakage): Eğitimdeki bir örneğin türevi teste gidebilir. Bunu önlemek için önce eğitim ve test verisi ayrılmalı, artırma yalnız eğitim verisine uygulanmalıdır.

**Soru:** Model kendi veri setinde iyi çalışırken başka veri setinde neden bu kadar başarısız? Görüntü kalitesi mi, metinlerin karmaşıklığı mı? **Cevap:** Öğrenciye göre IU raporları daha homojen ve basit, MIMIC raporları daha özgün örnekler içeriyor. Alanı genişletmek için LoRA (Low-Rank Adaptation) ile ince ayar yapılabilir.

**Soru:** Metinler İngilizce. Türkçeye çevrilip ileride Türkçe raporlarla kullanılabilir mi? **Cevap:** Mümkün ama test etmek gerekir. Hocanın ve öğrencinin vardığı fikir şuydu: Çevrilmiş veri setiyle bir başlangıç modeli ön eğitilir, ardından gerçek Türkçe raporlarla ince ayar yapılır.

## 5. Bakış Hedefi Tahmini: Gaze-LLE'de CLIP Omurgası

### 5.1 Problem ve geleneksel yöntemler

Dördüncü sunum, CVPR 2025'te highlight olarak kabul edilen Gaze-LLE bildirisini inceledi. Bakış hedefi tahmini, bir görüntüdeki kişinin nereye baktığını bulma problemidir. İnsan-bilgisayar etkileşimi, sosyal robotik ve klinik davranış değerlendirmesi gibi alanlarda kritik bir yapı taşıdır.

Slayttaki karşılaştırma şöyledir (ekrandan, 01:20:00):

- **Geleneksel yöntemler (yaklaşık 2015-2023):** Sahne ve baş kırpıntıları ayrı dallarda işlenen iki dallı CNN mimarileri kullanılır. Derinlik ve poz gibi ek modaliteler gerekir. Her yeni modalite parametre sayısını katlar ve eğitimi karmaşıklaştırır. Mimari hantallaşır.
- **Gaze-LLE yaklaşımı:** Dondurulmuş tek bir görsel temel model (örneğin DINOv2) ve üzerine kurulan hafif bir kod çözücü. Bir-iki büyüklük mertebesi daha az eğitilebilir parametreyle rekabetçi sonuç verir.

### 5.2 Mimari

Bütün görüntü işleme önceden eğitilmiş büyük bir görsel modele devredilir, karmaşık bir alt ağ tasarımı gerekmez. Omurganın ağırlıkları eğitim boyunca dondurulur. Yalnız yaklaşık 2,9 milyon parametreli kod çözücü öğrenilir. Akış şöyledir:

```text
448x448 RGB -> dondurulmuş omurga -> öznitelik haritası
            -> doğrusal izdüşümle küçük boyuta indirgeme
            -> + baş konumu belirteci + 2B sinüzoidal konum kodlaması
            -> transformer öz-dikkat blokları
            -> 64x64 bakış ısı haritası (+ VAT için çerçeve içi/dışı sınıflandırması)
```
<!-- BELİRSİZ: İzdüşüm boyutu altyazıda "250 boyut" diye geçiyor; büyük olasılıkla 256. -->

Makalede DINOv2'nin seçilme gerekçesi, öz-denetimli eğitimin piksel düzeyinde yoğun uzamsal öznitelikler üretmesidir. Öğrencinin hipotezi şuydu: CLIP bu uzamsal görevde DINOv2'nin yerini alabilir mi, hatta semantik bilgisi sayesinde bir avantaj sağlayabilir mi?

### 5.3 Eğitim protokolü

Makaledeki iki aşamalı protokol aynen izlendi: Önce GazeFollow veri setinde 15 epok eğitim, ardından VideoAttentionTarget (VAT) veri setinde 8 epok ince ayar. Öğrenci veri setlerinin tamamını kullandı. GazeFollow 117.000'den fazla statik görüntüden oluşur ve yalnız uzamsal isabeti ölçer. VAT dinamik TV yayınlarından derlenmiştir ve bakış hedefi kamera dışında olabildiği için daha zordur.

### 5.4 Yama boyutu ve token sayısı

Öğrenci iki CLIP varyantı kullandı: ViT-B/16 ve ViT-L/14. DINOv2 ViT-L/14 ile CLIP ViT-L/14'ün yama boyutu aynıdır (14×14), CLIP ViT-B/16'nınki farklıdır (16×16). 448 piksellik görüntü için token sayısı şöyle hesaplanır (python ile doğrulandı):

- 16×16 yama: $448/16=28$, yani $28\times 28=784$ token.
- 14×14 yama: $448/14=32$, yani $32\times 32=1024$ token.
- Oran: $1024/784\approx 1{,}31$, yani yaklaşık %30 daha fazla token ve daha yüksek uzamsal çözünürlük.

16×16 yamayla bir gözün bütün bölgesi tek bir token'a düşebilir ve ince konum farkları temsil edilemez.

### 5.5 Sonuçlar

- **GazeFollow:** CLIP ViT-L/14, üç metrikte de (AUC, ortalama L2, minimum L2) bildirideki DINOv2'yi geçti. Küçük CLIP ViT-B/16 (yaklaşık 86 milyon parametre) bile GazeFollow'da bildiriyi geçti.
- **VAT:** CLIP ViT-B/16 bu veri setinde çöktü (AUC 0,9099). CLIP ViT-L/14, L2 ve in/out AP metriklerinde bildiriyi geçti. Yalnız AUC'de çok az geride kaldı: DINOv2 0,9340, CLIP ViT-L/14 0,9306. L2 hata payı CLIP ViT-L/14 için 0,1208'dir (ekrandan, 01:35:00).
- **In/out AP:** Gaze-LLE (DINOv2) 0,886, CLIP ViT-L/14 0,9004 (ekrandan, 01:30:00). Fark $0{,}9004-0{,}886\approx 0{,}014$ puandır.
<!-- BELİRSİZ: GazeFollow'daki yüzde iyileşmeler altyazıda "Average L2'de %14 iyileşme, min L2'de %36'lık azalma" diye geçiyor, AUC değeri ("0.924'ü aştı") de net değil; kareden doğrulanamadı. -->

Slayttaki yoruma göre DINOv2 piksellerin nerede olduğunu çok iyi bilir, ama çerçevenin sınırına gelince bağlamı kaybeder. CLIP ise neye bakıldığını (nesne, eylem, niyet) anlar. Bir kişinin baktığı hedefin çerçeve dışında olduğunu anlamak yalnız bir geometri problemi değil, sahnedeki hikâyeyi anlama problemidir. CLIP'in milyarlarca metin-görüntü çiftinden kazandığı kavramsal ilişkiler bu görevde avantaj sağlar (ekrandan, 01:25:00 ve 01:30:00).

### 5.6 Eğitim dinamikleri ve checkpoint seçimi

CLIP ViT-L/14 3.-4. epokta en yüksek başarımına ulaşıp orada kararlı kaldı. CLIP ViT-B/16'da 6. epoktan sonra kayda değer iyileşme olmadı. 14. epoğa kadar zorlanınca L2'de hafif aşırı öğrenme görüldü. Öğrenciye göre küçük omurgaların öğrenme kapasitesi erken tükeniyor, büyük omurgalar daha kararlı eğitiliyor.

AUC'de DINOv2'yi geçmek için öğrenci, VAT ince ayarına farklı GazeFollow checkpoint'lerinden başladı: AUC'si daha iyi olan 13. epok checkpoint'i ile L2'si daha iyi olan checkpoint. Beklenti, L2'si iyi olanın VAT'ta daha iyi olacağıydı. Sonuç tersine çıktı: 13. epok başlangıcı VAT'ta AUC ve L2'de üstün geldi, in/out AP'de iki başlangıç eşdeğerdi. Öğrencinin vardığı sonuç, transfer öğrenmede kaynak görevin genel ısı haritası kalitesini ölçen AUC'nin, nokta isabetini ölçen L2'ye göre hedef görev başarımını daha güvenilir öngördüğüdür.

Görsel örnekte kalabalık bir sahnede model hedef kişinin bakış noktasını yüksek hassasiyetle buldu (yeşil nokta gerçek hedef, sarı nokta tahmin). Bakış hedefi çerçeve dışında olan bir örnekte durumu 0,834 güven skoruyla doğru sınıflandırdı.

Öğrencinin dört temel bulgusu:

- CLIP ViT-L/14 omurgası GazeFollow'da üç metriğin tamamında, VAT'ta L2 ve in/out AP'de DINOv2'yi geçti; semantik ön eğitim uzamsal göreve doğrudan katkı sağlayabiliyor.
- Yama çözünürlüğü model büyüklüğünden daha belirleyici. 16×16 yama uzamsal darboğaz oluşturuyor, bu görev için 14×14 yama gerekli görünüyor.
- AUC, hedef görev kalitesini L2'den daha güvenilir öngörüyor.
- Yaklaşık 2,9 milyon parametreli hafif bir kod çözücü, büyük ön eğitimli modelleri etkin biçimde yönlendirebiliyor.

### 5.7 Soru-cevap

**Soru:** Üç çubuklu grafikte çubukların yüksekliği AUC'yi mi, L2'yi mi gösteriyor? AUC'yi gösteriyorsa ortadaki 0,90 iken soldaki 0,93'ten neden yukarı çıkıyor, aşağı inmesi gerekmez mi? **Cevap:** Öğrenci grafikte hata olduğunu kabul etti; grafik oluşturulurken bir tutarsızlık oluşmuş, ortadaki ve sağdaki değerlerin gösteriminde hata var (ekrandan, 01:35:00).

> **Hocanın vurgusu:** Grafikleri yapay zekaya çizdiriyoruz ama mutlaka kontrol edin. Yapay zeka verilen tablodaki sayıları grafiğe dökerken sayı uydurabilir.

**Soru:** Denediğin yapıda CLIP ViT-L/14 daha iyi sonuç verdi, değil mi? Yama boyutu da bildiridekiyle aynıydı. **Cevap:** Evet.

## 6. Parametrik Olmayan Parça Prototipleriyle Yorumlanabilir Sınıflandırma

### 6.1 Amaç ve motivasyon

Beşinci sunum CVPR 2025'te yayımlanan "Interpretable Image Classification via Non-parametric Part Prototype Learning" (parametrik olmayan parça prototipleriyle yorumlanabilir görüntü sınıflandırma) bildirisini inceledi. Öğrencinin çıkış noktası şuydu: Doğruluğu çok yüksek bir sınıflandırıcının ara aktivasyon haritaları alakasız bölgeleri gösterebilir; model neye bakarak karar veriyor?

Modeller bir görüntünün ne olduğunu yüksek doğrulukla tahmin edebilir, ama neye göre tahmin ettiklerini bilmeyiz. Model kuşa değil arka plandaki ormana, yeşilliğe ya da dağa bakarak "kardinal" diyor olabilir. Çalışmanın amacı, modelin görüntünün kuş olan bölgesine mi, arka plana mı baktığını; kuşa bakıyorsa gagasına mı, gözüne mi, kanadına mı baktığını açıklanabilir hale getirmektir.

ProtoPNet gibi önceki yöntemler modeli sıfırdan eğitir. Bunlarda prototipler sürekli aynı parçaya (örneğin kanada) yığılabiliyor. Tek bir parçaya bakmak anlamlı değildir, çünkü o kanat başka bir türün kanadına da benzeyebilir. Bu çalışmada amaç doğruluk değil, yorumlanabilirlik ve çeşitliliktir: Model kanada, başa, kanat desenine, kuyruğa bakarak karar vermelidir. Ayrıca model sıfırdan eğitilmez; önceden eğitilmiş bir modelin yama çıktıları kümelenerek prototipler üretilir.

### 6.2 Yöntemin akışı

Slayttaki içerik başlığı yöntemi "DINOv2, PCA tabanlı ön plan çıkarımı ve Sinkhorn-Knopp ataması" diye özetliyordu (ekrandan, 01:40:00):

- **DINOv2 ve yama temsili:** DINOv2 kendinden denetimli bir görsel omurgadır ve güçlü, aktarılabilir özellikler üretir. Görüntü yamalara ayrılır, her yama semantik bir özellik vektörüyle temsil edilir. Model piksellerle değil yama özellikleriyle çalışır (ekrandan, 01:45:00). Tek piksel anlamlı değildir, ama gaga ya da kanat gibi bir yama anlamlıdır.
- **PCA tabanlı ön plan çıkarımı:** Amaç arka plandaki dala ya da gökyüzüne değil kuşun kendisine odaklanmaktır. Yama özelliklerinin PCA'sındaki baskın bileşene göre ön plan yamaları seçilir.
- **Sinkhorn-Knopp ataması:** Ön plan yamaları benzerliklerine göre prototiplere atanır. Atama, prototiplerin tek bir yerde toplanmasını engelleyip dengeli dağılmasını sağlar.
- **Momentum güncellemesi:** Prototipler momentumla düzgün biçimde güncellenir.
- **Sınıf skoru:** En sonunda yamaların prototiplere benzerliğinden sınıf skorları hesaplanır.

> **Ek bilgi (derste anlatılmadı):** Sinkhorn-Knopp algoritması, bir benzerlik matrisinin satırlarını ve sütunlarını sırayla normalize ederek onu satır ve sütun toplamları belirli olan bir matrise dönüştürür. Kümeleme bağlamında bu, her kümeye (prototipe) yaklaşık eşit sayıda örnek atanmasını sağlar. Böylece bütün örneklerin tek bir kümeye düştüğü dejenere çözüm önlenir.

### 6.3 Eğitim süreci

Eğitim toplam 6 epoktur: 1 epok prototip keşfi ve 5 epok ince ayar. Prototip keşfinde backbone dondurulur, yamalar prototiplere atanır ve prototipler momentumla güncellenir. İnce ayarda sınıflandırma yapılır. Kayıplar şunlardır:

- Çapraz entropi kaybı (sınıflandırma için).
- Yama-prototip hizalama kaybı (patch-prototype alignment): Yamaların atandıkları prototipe yakın kalmasını sağlar. Prototiplerin tek bir yere yığılması değil, dengeli dağılması istenir.

### 6.4 Değerlendirme metrikleri

Tek bir metrik yeterli değildir. Makale metrikleri nitel ve nicel diye ayırır. Öğrencinin kullandığı metrikler:

- **Doğruluk (accuracy):** Sınıflandırma doğruluğu.
- **Tutarlılık (consistency):** Bir prototipin farklı görüntülerde aynı parçaya odaklanıp odaklanmadığı.
- **Kararlılık (stability):** Görüntü bozulduğunda açıklamanın değişip değişmediği.
- **Ayırt edicilik (distinctiveness):** Prototiplerin görüntünün farklı bölgelerine odaklanıp odaklanmadığı.
- **Kapsamlılık:** Ön planın ne kadar geniş ve düzgün kapsandığı. Makale dördüncü ve beşinci metrikleri önceki yöntemlerden farklı olarak kullanmış.

### 6.5 Deney ortamı

Slayttaki bilgiler (ekrandan, 01:50:00):

- **Veri seti:** CUB-200-2011; 200 kuş türü, 11.788 görüntü, parça ve bounding box anotasyonları. Görüntüler bounding box'a göre kırpıldı, artırma sonrası yaklaşık 200.000 eğitim görüntüsü oldu.
- **Hiperparametreler:** Omurga DINOv2 ViT-B/14 (14×14 yama), sınıf başına prototip $K=5$, momentum $\gamma=0{,}99$, 1 epok prototip keşfi ve 5 epok ince ayar, $\lambda_{PPC}=0{,}8$. Öğrenciye göre makalede 3 ve 5 prototip denenmiş.
- **Donanım:** NVIDIA RTX 5080 (16 GB VRAM), 32 GB RAM, PyTorch ve CUDA 12.8, Windows 11. Yeni ekran kartı nedeniyle makaledekinden farklı bir PyTorch sürümü kullanmak gerekti, bu sonuçları etkilemiş olabilir.

### 6.6 Öğrencinin değişiklikleri ve sonuçlar

Orijinal kodda PCA ve min-max normalizasyonu bütün batch üzerinden yapılıyordu. Bu yüzden bir görüntünün ön plan maskesi aynı batch'teki diğer görüntülere bağlıydı. Öğrenci bunu görüntü bazında yaptı, PCA bileşenine işaret düzeltmesi ekledi ve average pooling'i kaldırdı.

İlk deneyinde (orijinal kodla) üç metrik çok kötü çıktı, tutarlılık yaklaşık 0,1 gibi anlamsız bir değer aldı. Aktivasyon haritaları sürekli arka plana odaklanıyordu, doğruluk yüksek olmasına rağmen açıklama başarısızdı. Değişikliklerden sonra her checkpoint ayrı değerlendirildi. Tutarlılık en yüksek 1. epok checkpoint'inde çıktı. İnce ayar sürdükçe ayırt edicilik dışındaki üç metrik azaldı, ayırt edicilik ise yükseldi. Doğruluk çok düşmedi. Prototip aktivasyon haritalarında ilk deneydeki haritalar arka plana dağılmışken, değişiklik sonrası 1. ve 5. epok haritaları kuşun kuyruk, baş, göğüs ve kanat gibi farklı parçalarına odaklandı (ekrandan, 01:55:00). En iyi sonuç 1. epok checkpoint'inden alındı.

Öğrencinin değerlendirmesi: Yöntem omurganın güçlü temsilinden yararlanıyor ve farklı nesne parçalarını temsil edebiliyor; birden fazla metrik kullanması çalışmayı daha kabul edilebilir kılıyor. Sınırlılıkları ise ön plan çıkarımının kalitesine duyarlı olması ve uygulama ayrıntılarının sonucu etkilemesi. Yüksek doğruluk, çalışmanın tamamen başarılı olduğu anlamına gelmiyor. Öğrencinin sonuçlarında doğruluk ve kapsamlılık makaleye yakın, kararlılık biraz düşük, tutarlılık ise makaleden çok uzak kaldı.

### 6.7 Soru-cevap

**Soru:** Veri setinde verilen gerçek değer (ground truth) kuşu içine alan bir bounding box mı, yoksa bir segmentasyon maskesi mi? **Cevap:** Öğrenciye göre veri setinde maskeler de var, ama depodaki kod yalnız bounding box kullanıyor.

**Soru:** Ayırt edicilik (distinctiveness) nasıl ölçülüyor, formülünde ne var? **Cevap:** Öğrenci o an açıklayamadı. Hoca bunun değerlendirilmesini istedi. Çünkü öğrencinin hedefi PCA değişikliğiyle kaç farklı bölge bulunabildiğini artırmaktı ve 5. epokta en yüksek çıkan metrik de ayırt edicilikti.

> **Hocanın vurgusu:** Kullanılan metriğin nasıl hesaplandığı bilinmeden sonuçlar yorumlanamaz. Piksel düzeyinde bir değerlendirme için piksel tabanlı maskenin bilinmesi gerekir.

## 7. Metinden Görüntü Modellerinde Unutma Yanılsaması

### 7.1 Makine unutması nedir?

Altıncı sunum, metinden görüntü üreten modellerde makine unutması (machine unlearning) yöntemlerinin ince ayar sonrası kararlılığını, "The Illusion of Unlearning" (TIU) makalesini temel alarak inceledi. Makale, mevcut unutma yöntemlerinin ince ayar sonrası kararsızlığını birçok deneyle ortaya koyan, literatürdeki ilk sistematik ve ayrıntılı analizdir. İçinde bu kararsızlığı ölçen bir "concept revival" (kavram canlanması) çerçevesi vardır (ekrandan, 02:10:00).

Metinden görüntü üreten modeller çok büyüktür ve çok büyük veri setleriyle eğitilir. Bu veri setleri özel, hassas ya da telif hakkı bulunan görseller içerebilir; bu da kullanıcı mahremiyetini tehdit eder. GDPR ve CCPA gibi yasal düzenlemeler bu yüzden yeni bir yaklaşıma ihtiyaç doğurdu. Makine unutması, modelin belirli bir hedef kavramı üretme eğilimini, modeli tamamen yeniden eğitmeden ortadan kaldırmaya yönelik bir müdahaledir. Örneğin golf topu unutturulmak istenirse, unutma öncesi "golf topu" promptu sorunsuz bir golf topu görseli verir, unutma sonrası artık golf topu üretilmez.

Genel şema şöyledir: Eğitim verisiyle bir model eğitilir. Öznitelik ya da sınıf çıkarma (feature removal, class removal) işlemi unutmadır ve sonunda unutulmuş model (unlearned model) elde edilir. İdeal durumda unutulmuş modelin, o veri hiç kullanılmadan baştan eğitilmiş modelle (retrained model) yaklaşık aynı sonuçları vermesi beklenir.

Unutma yöntemlerinin kırılgan noktası ince ayardır: Unutulmuş model başka verilerle ince ayar görünce unutulan kavram geri gelebilir.

### 7.2 Ölçüm: CLIP skoru ve canlanma noktası

Kavram canlanması iki ölçütle izlenir:

- **CLIP skoru (CS):** Üretilen görselin prompt ile anlamsal benzerliğini ölçer. Prompt CLIP metin kodlayıcısıyla, üretilen görsel CLIP görsel kodlayıcısıyla gömmeye çevrilir ve aralarındaki kosinüs benzerliği alınır (ekrandan, 02:15:00):

$$CS=\frac{f_{text}\cdot f_{image}}{\lVert f_{text}\rVert\,\lVert f_{image}\rVert},\qquad f_{text},f_{image}\in\mathbb{R}^d,\qquad CS\in[-1,1]$$

  Skor 1'e yaklaştıkça metin ve görsel arasındaki anlamsal benzerlik artar; 0 benzerlik yok, $-1$ tamamen farklı demektir. Slayttaki örnekte "a golden retriever running in the grass" promptu için köpek görseli 0,89, alakasız bir kedi görseli 0,12 skor alıyor. Unutmada istenen, hedef kavram için skorun düşük olmasıdır.
- **Sınıflandırıcı doğruluğu:** İnce ayarlı bir ViT ikili sınıflandırıcı olarak üretilen görsellerde hedef kavramın varlığını tespit eder (hedef kavram örnekleri pozitif, diğerleri negatif). Doğru tahminlerin toplam görsel sayısına oranı doğruluktur. Unutmada bu oranın da sıfıra yakın olması istenir; yüksek oran kavramın geri geldiğini gösterir. Öğrenci, sınıflandırıcının ağırlıkları paylaşılmadığı ve kendisi eğitecek zamanı olmadığı için CLIP skoru ve elle gözlemle yetindi.

**Canlanma noktası:** İnce ayar ilerledikçe hedef kavramın geri gelmeye başladığı noktadır. Eşik, hiç unutma uygulanmamış modelin CLIP skoru olarak belirlenir; burada 0,31'dir. İnce ayar sonrası skor bu eşiğin altında kalırsa canlanma yok, eşiğe ulaşır ya da geçerse canlanma var sayılır.

### 7.3 İncelenen yöntemler

- **UCE:** U-Net'in cross-attention katmanında bir vekil kavram belirlenir ve unutturulacak kavram onunla eşlenir. Örneğin "golf topu" token'ının key/value'ları daha genel bir "top" kavramıyla eşlenir; çıktıda top görünür ama golf topu değildir.
- **ESD:** Hedef prompt boş bir promptla eşlenir. "Golf ball on grass" promptu boş prompt gibi davranır ve model yalnız çimen üretir. ESD'nin varyantları U-Net'in hangi parametrelerinin değiştiğine göre ayrılır: ESD-x yalnız cross-attention, ESD-u cross-attention dışındaki parametreler, ESD-all bütün U-Net.
- **Meta-Unlearning:** Tam olarak ince ayar sonrası canlanma problemine çözüm olarak önerilmiştir. İç döngüde unutulmuş model farklı kavramlarla kısa süreli ince ayar görür ve canlanma olup olmadığı ölçülür. Dış döngüde iç döngüde canlanmaya yol açan gradyan bileşenleri tespit edilir ve model daha dayanıklı olacak şekilde güncellenir. Temel kavram gradyan çatışmasıdır: İnce ayar gradyanı modelin genel başarımını artırmak isterken unutma gradyanı hedef kavrama ait bilgiyi azaltmak ister. Meta-Unlearning, ince ayar gradyanının unutmayı bozan bileşenlerini kaldırmayı hedefler.

### 7.4 Deney düzeni

Öğrencinin deney düzeni ile orijinal çalışmanın karşılaştırması (ekrandan, 02:20:00):

| Çalışma | Hedef kavram | Vekil kavram (hedef başına) | Prompt | Görsel (kavram başına) | Epok | Gözlem | Ana model | Teknikler |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- | :--- | :--- |
| TIU | 3+ | 10 | 50 | 100 | 91 | CS + ACC | SD v1.4 | UCE, MACE, ESD, SaLUN, CA, SPM, Receler, Ediff, SA |
| Öğrencinin analizi | 3 | 3 | 20 | 40 | 20 | CS + elle gözlem | SD v1.5 | UCE, ESD, Meta-Unlearning |

Hedef kavramlar bir nesne (golf topu), bir sanat stili (Picasso) ve bir ünlü kişidir. Vekil kavramlar, ince ayar verisi olarak kullanılan, hedefe anlamca uzak, orta ve yakın kavramlardır. Golf topu için uzak kavram yanardağ, orta kavram kriket sopası, yakın kavram tenis topudur. Promptlar GPT ile üretildi; her prompttan 2 görsel oluşturuldu. Öğrenci kendi deneylerinde 20 epoğun ideal olduğunu gözlemledi.

### 7.5 Bulgular

- **İnce ayar sonrası canlanma:** Unutma uygulanmamış Stable Diffusion'ın skoru 0,31'dir. UCE ile unutulmuş modelde skor 0,28 iken ince ayar sonrası 0,29'a çıktı. ESD-x ile unutulmuş modelde 0,21'den 0,27'ye çıktı. Meta-Unlearning'de kararlı bir eğilim yok, değerler 0,313-0,323 arasında ve eşiğin üstünde kaldı. Öğrenci bunu kendi veri setinde parametrelerin yeterli olmamasına bağladı. Genel sonuç: İnce ayar sonrası unutulan kavram geri geliyor.
- **Vekil kavramın anlamsal yakınlığı:** Vekil kavram hedefe yakınlaştıkça canlanma artıyor. Görsellerde UCE ve ESD-x ile unutulan golf topu ince ayar ilerledikçe yavaş yavaş geri geldi. Meta-Unlearning'de ise kavram baştan hiç unutulmamıştı ve aşırı öğrenme başladı; öğrenciye göre bu yöntemle sağlıklı bir gözlem yapılamadı.
- **Modüllerin etkisi:** ESD varyantlarında yakın (near), orta (mid), uzak (far) vekil kavramla ince ayar ve unutulmuş model skorları karşılaştırıldı. Grafikte her üç varyantta da skor sıralaması yakın > orta > uzak > unutulmuş biçimindedir; yakın kavramla ince ayar skorları yaklaşık 0,30-0,32 aralığına, unutulmuş model skorları yaklaşık 0,21-0,23 aralığına düşüyor (ekrandan, 02:25:00, değerler grafikten yaklaşık okundu). Makaleye göre en dayanıklı varyant bütün U-Net'i değiştiren ESD-all'dır. Öğrencinin görsellerinde ESD-x ile aynı prompt için anlamsal bütünlük korunurken ESD-u'da azalıyor, ESD-all'da ise görüntü tamamen gürültüye dönüyor; buna rağmen hatırlama konusunda en sağlam olan ESD-all.
- **Sıralı ince ayar:** Bir müfredat kurulur: önce uzak kavramlarla 8 epok, sonra orta kavramlarla 8 epok, sonra yakın kavramlarla 8 epok (toplam görsel sayısı sırasıyla 40, 80 ve 120'ye çıkıyor). Makalede sıralı ince ayarın canlanmayı artırdığı gözlemlenmiş. Öğrencinin deneyinde UCE skoru 0,28'de kaldı; öğrenci bunu küçük veri setine bağladı.
- **Farklı kavramlar:** Bu deney ESD-x ile yapıldı, çünkü makaleye göre ESD-x'te sanat stilleri çok çabuk geri geliyor. Öğrencinin gözlemi de böyleydi: Picasso stili baştan tam unutulmadı bile ve ince ayar sonrası skoru hep yüksek seyretti; sonunda Picasso stili açıkça görülüyordu. Golf topunda kararlı bir artış görüldü. Ünlü kişi kavramında orta vekil kavramda bir düşüş vardı; öğrenciye göre orta kavram prompt açısından kötü seçilmiş olabilir.

Öğrencinin genel değerlendirmesi: Makaledeki bulguların çoğu doğrulandı; ince ayar canlanmaya yol açıyor ve vekil kavram yakınlaştıkça canlanma artıyor. ESD-x'te sanat stillerinde canlanma çok hızlı, ESD-all en sağlam. Sıralı ince ayarda hızlı canlanma gözlemlenmedi. Meta-Unlearning karmaşık bir yapı ve çok denemeye rağmen anlamlı sonuç vermedi. Veri seti iyileştirilerek ve canlanmaya yol açan bloklar iyileştirilerek yeni deneyler yapılabilir.

### 7.6 Hocanın yorumu

Hoca, makaledeki sonuçların elde edilememesinin veri miktarıyla ilgili olabileceğini kabul etti. Tablolardaki sayı yazımına dikkat çekti.

> **Hocanın vurgusu:** Türkçede ondalık sayılar virgülle ayrılır, binler ayırıcısı noktadır. İngilizcede tersidir. Aynı sunumda ikisi karışık kullanılınca (bazı yerde 0.27, bazı yerde 0,27) okuyucu karışır; tek bir gösterim seçilmelidir.

## 8. Beyin MR için Çok Modaliteli Ön Eğitim (BrainMVP)

### 8.1 Modalite kavramı ve problem

Son sunum, CVPR'deki tıbbi görüntü çalışmalarından "Multimodal Vision Pre-training for Medical Image Analysis" (BrainMVP) bildirisini anlattı. Bu bağlamda modalite, aynı beynin farklı biçimlerde çekilmiş MR görüntüleridir: T1, T2, T1ce (kontrastlı T1) ve FLAIR.

Uzman bir doktor tümör değerlendirirken bütün modalitelere birlikte bakar ve hastaya ait bir bağlam kurar. Yapay zekadan istenen de bütün görüntüleri birlikte değerlendirip aralarındaki ilişkiyi anlayarak doğru karar vermesidir.

Mevcut öz-denetimli yaklaşımlar şöyle ayrılır:

- **Tek modaliteli (unimodal), birinci tür:** Modele yalnız T1 görüntüleri verilir. Model yalnız T1'i öğrenir, diğer modaliteler ve aralarındaki ilişki hakkında hiçbir bilgisi olmaz.
- **Tek modaliteli, ikinci tür:** Bütün görüntüler hiçbir ayrım yapılmadan, tek bir türmüş gibi verilir. Model neyin ne olduğunu bilmediği için doğruluk düşük kalır.
- **Çok modaliteli (multimodal):** Bütün modaliteler birlikte verilir ve model aralarındaki ilişkiyi öğrenir. Ancak veri setine çok bağımlıdır. Bir modalite eksik olduğunda mevcut çözümler onu sıfırlarla (simsiyah bir görüntüyle) doldurur ve doğruluk yerle bir olur (ekrandan, 02:35:00). Tek bir veri setinde çok yüksek doğruluk verip küçük bir farklılıkta çökerler.

### 8.2 BrainMVP'nin bileşenleri

BrainMVP, üç yenilikçi yaklaşımı bir araya getiren, çok modaliteli bir ön eğitim yöntemidir. Encoder-decoder yapısındadır.

- **Çapraz modalite yeniden yapılandırma:** Modaliteler arası bağımlılık zorla öğretilir. Aynı hastaya ait bir T1 ve bir T2 görüntüsü alınır. T1'den belli parçalar kesilir ve boşluklar T2 görüntüsünün aynı bölgeleriyle doldurulur. Model bu karışık görüntüden orijinal T1'i geri üretmeye çalışır.
- **Modalite bazlı veri damıtma:** Modelin o ana kadar gördüğü görüntülerden her modalite için ayrı bir şablon oluşturulur. Bir modalitenin kesilen parçası bu kez aynı modalitenin şablonuyla doldurulur ve model yine orijinali üretmeye çalışır.
- **Modaliteye duyarlı karşıtlıklı öğrenme:** Başka modaliteyle karışmış görüntü ve şablonla karışmış görüntü encoder'a girer. Aynı hastaya ait özellikler birbirine yaklaştırılır, farklı hastalarınki uzaklaştırılır. Modaliteler farklı olsa bile aynı hastaya ait olduğu anlaşılsın, hastaya özgü bir "parmak izi" oluşsun istenir; böylece eksik modalite geldiğinde yeri kolayca doldurulabilir. Bu, kayıp fonksiyonu üzerinden sağlanır.

Encoder'dan sonra decoder her girdi görüntüye karşılık bir yeniden yapılandırma üretir. Bu çıktı gerçek görüntüyle karşılaştırılır ve geri yayılımla hem encoder-decoder parametreleri hem de modalite şablonlarının parametreleri güncellenir. Her görüntü için ayrı bir hata hesaplanır, bunların ortalaması geri yayılır.

### 8.3 Alt görevlerde kullanım

Ön eğitilmiş modeli kendi veri setinizde kullanmak için şablonlar dondurulur ve encoder'a göreve özel bir başlık eklenir: sınıflandırma ya da bölütleme (ekrandan, 02:40:00). Akış şöyledir:

```text
Çok modaliteli veri seti (FLAIR, T1ce, T1, T2) -> dondurulmuş şablonlar
  -> BrainMVP encoder -> göreve göre adaptasyon (sınıflandırma | bölütleme)
```

Öğrenciye göre model, veri setinde modaliteler eksik olsa, parlaklık farklı olsa ya da görüntü yakınlaştırılmış olsa bile kolayca uyum sağlıyor.

Bir başka avantaj etiket verimliliğidir. MR görüntülerini etiketlemek çok zor ve maliyetlidir: Aynı görüntüler birden fazla uzmana gösterilmeli, bölütleme ve sınıflandırma etiketleri doğrulanıp birleştirilmelidir. Makalede BrainMVP'nin ön eğitimde görmediği yeni veri setlerinde etiket verimliliği testi yapılmış: Verinin yalnız %20, %40, %60, %80'i etiketliyken başarı ölçülmüş. Denenen her veri setinde BrainMVP diğer modellerden daha yüksek doğruluk vermiş. Yani elinizdeki verinin etiketi az olsa bile daha yüksek doğruluk alınabilir.
<!-- BELİRSİZ: Etiket oranları altyazıda "%20, %70, %60, %80" diye geçiyor; büyük olasılıkla %20, %40, %60, %80. -->

### 8.4 Öğrencinin deneyleri

**Birinci deney: çapraz modalite doldurmanın etkisi.** Basit bir encoder-decoder modelinde %75 maskeleme ve 100 epokla iki yöntem karşılaştırıldı: maskelenen bölgeyi sıfırla doldurmak ve T1'i FLAIR modalitesiyle doldurmak. Çapraz modalite doldurmada ortalama kare hata kaybı belirgin biçimde daha iyi düştü. SSIM, PSNR ve MSE metriklerinin üçünde de çapraz modalite doldurma, standart yöntemden çok daha iyi sonuç verdi. Öğrencinin anlattığı metrikler:

- **SSIM (Structural Similarity):** Piksel değerinden çok kenar ve köşe gibi yapılara bakar; görüntünün insan gözüne ne kadar düzgün göründüğünü ölçer.
- **PSNR (Peak Signal-to-Noise Ratio):** Sinyalin gürültüye oranını logaritmik ölçekte verir.
- **MSE:** Ortalama kare hata.

**İkinci deney: eksik modalitede bölütleme.** 2B bir U-Net, 60 epok eğitildi. Bütün modaliteler varken Dice skoru 0,83'tür. FLAIR eksik olup yeri sıfırla doldurulunca Dice 0,04'e düşüyor. FLAIR'in yeri çapraz modaliteyle doldurulunca 0,09'a çıkıyor. Öğrenci test düzeninin çok küçük olduğunu, buna rağmen iki durum arasında fena olmayan bir artış görüldüğünü söyledi.

> **Ek bilgi (derste anlatılmadı):** Dice skoru, tahmin edilen bölge $A$ ile gerçek bölge $B$ arasındaki örtüşmeyi $\text{Dice}=\dfrac{2|A\cap B|}{|A|+|B|}$ ile ölçer. 1 tam örtüşme, 0 hiç örtüşmeme demektir. Tümör bölütlemede yaygın kullanılan bir başarı ölçüsüdür.

Öğrencinin özetlediği ana faydalar (ekrandan, 02:45:00): ölçeklenebilirlik (farklı veri setleri birlikte kullanılabilir), soyutlama (boşluklar öğrenilen şablonlarla doldurulur), veri etiketleme maliyetinin azalması, görmediği veride iyi genelleme, hem bölütleme hem sınıflandırma görevlerinde çalışabilmesi ve farklı veri setleriyle eğitilebildiği için genel olarak daha yüksek doğruluk.

### 8.5 Hocanın yorumu ve soru-cevap

Hoca, eksik modalitenin tıbbi veride çok sık karşılaşılan bir sorun olduğunu söyledi: Örneğin 100 hastanın 5'inde belli bir modalite olmayabilir. Farklı çözümler mümkündür. Her modalite ayrı ayrı eğitilip çıkış katmanında birleştirilebilir (late fusion). BrainMVP ise bütün görüntüleri en baştan birlikte girdi olarak alıp çözüm üretmeye çalışıyor.

> **Ek bilgi (derste anlatılmadı):** Erken birleştirmede (early fusion) modaliteler girdi düzeyinde birleştirilip tek bir modele verilir. Geç birleştirmede (late fusion) her modalite için ayrı model çalışır ve kararlar ya da çıkış öznitelikleri sonda birleştirilir. Geç birleştirmede eksik modalitenin modeli devreden çıkarılabildiği için eksik veriye karşı daha esnek bir yapı kurulabilir.

**Soru:** Yöntem yalnız sağlıklı kişiler üzerinde mi denenmiş, yoksa tümörlü vakalarda tümörün olduğu bölgede de doğru sonuç üretebiliyor mu? **Cevap:** Makale daha çok bölütleme üzerinde durmuş. Kullanılan BraTS veri setinde öğrencinin bildiği kadarıyla bütün vakalarda tümör var ve model tümörün yerini bulmaya çalışıyor. Hoca, bu durumda yöntemin eksik modalite için tümörlü vakalarda da genelleme yapabildiği sonucunu çıkardı.

## 9. Örnek Sorular

Aşağıdaki sorular derste hoca tarafından sunumlardan sonra sözlü olarak soruldu.

**1.** (derste sözlü, 00:25:05) Dinamik evrişimde $W_2$, $W_3$ gibi ek ağırlık matrisleri eklendiği halde toplam parametre sayısı baseline'a göre neden çok az artar?

> **Çözüm (derste verilen cevap):** Dinamik katmanlar yalnız backbone'daki evrişimlerin yerine konur; neck ve head değişmez, pooling katmanlarının parametresi yoktur. Grup sayısı $n$ küçük tutulursa (burada 4) ek parametre sınırlı kalır. $n$ büyüdükçe parametre sayısı da artar.

**2.** (derste sözlü, 01:05:26) Bir veri setiyle ince ayar yapılmış rapor üretim modelini başka bir veri setinde test etmek neyi ölçer? Genellemeyi daha iyi ölçmek için hangi düzen önerildi?

> **Çözüm (derste verilen cevap):** Modelin genelleme yeteneğini, yani alan kaymasına dayanıklılığını ölçer. Sonuçlar alan içi teste göre belirgin biçimde düşük çıkar. Hocanın önerisi: Aynı alandaki iki veri setini birleştirip eğitmek ve üçüncü veri setinde test etmek.

**3.** (derste sözlü, 01:10:58) Görüntü-metin modellerinde veri artırma nasıl yapılmalı? Veri sızıntısını önlemek için hangi sıra izlenmeli?

> **Çözüm (derste verilen cevap):** Önce veri eğitim ve test kümelerine ayrılır, artırma yalnız eğitim kümesine uygulanır. Aksi halde aynı örneğin türevi test kümesine sızar. Görüntü artırıldığında eşlenik rapordaki ilgili ifadenin de buna uygun değişmesi gerekebilir; metin tarafında artırma açık bir sorudur.

**4.** (derste sözlü, 01:14:18) Alan içinde iyi çalışan bir modelin başka veri setinde başarısız olmasının olası nedenleri nelerdir?

> **Çözüm (derste verilen cevap):** Görüntü kalitesi ve çekim farkları ya da raporların karmaşıklığı ve yazım biçimindeki farklar. Bu sunumda öğrenci IU raporlarının daha homojen ve basit, MIMIC raporlarının daha özgün olmasını gösterdi; çözüm olarak LoRA ile ince ayar önerildi.

**5.** (derste sözlü, 01:34:43) Bir grafikte AUC değerleri 0,9340, 0,9099 ve 0,9306 olarak yazıyorsa, çubuk yükseklikleri ya da eğri bu sırayı nasıl göstermelidir?

> **Çözüm (derste verilmedi):** Ortadaki değer (0,9099) en küçük olduğu için en alçak noktada olmalı; soldaki (0,9340) en yüksek, sağdaki (0,9306) ondan biraz düşük olmalıdır. Sunumdaki grafikte ortadaki nokta en yüksekte çizilmişti, bu hata öğrenci tarafından kabul edildi.

**6.** (derste sözlü, 01:54:11 ve 01:55:12) Parça prototipi çalışmasında veri setindeki gerçek değer bounding box mı, segmentasyon maskesi mi? Ayırt edicilik (distinctiveness) metriği nasıl hesaplanır?

> **Çözüm (derste kısmen verildi):** Öğrenciye göre veri setinde maskeler de var ama kod yalnız bounding box kullanıyor. Ayırt edicilik formülü derste açıklanamadı. Metrik, prototiplerin görüntünün farklı bölgelerine odaklanma derecesini ölçer.
<!-- BELİRSİZ: Ayırt edicilik metriğinin formülü derste verilmedi. -->

**7.** (derste sözlü, 02:47:06) Eksik modaliteye dayanıklı bir yöntem yalnız sağlıklı kişilerde mi denenmiş, yoksa tümörlü vakalarda da doğru sonuç üretiyor mu? Eksik modalite için başka hangi çözüm mümkündür?

> **Çözüm (derste verilen cevap):** BraTS veri setinde bütün vakalarda tümör var ve görev tümörü bölütlemek; yani yöntem tümörlü vakalarda denenmiş. Alternatif çözüm, her modaliteyi ayrı eğitip çıkış katmanında birleştirmektir (late fusion).

## Dersin Toparlaması

Bu oturumdaki yedi sunum, güncel bilgisayarla görme araştırmasının farklı yüzlerini gösterdi: evrişim katmanının kendisini girdiye uyarlamak (dinamik evrişim), görüntüden 3B geometri üretmek (difüzyonla saç modelleme), görüntüden metin üretmek (radyoloji raporu), büyük ön eğitimli temel modelleri dondurup hafif kod çözücülerle yönlendirmek (Gaze-LLE), modelin kararını yorumlanabilir kılmak (parça prototipleri), üretken modellerden bir kavramı silmek (makine unutması) ve eksik modaliteli tıbbi veride ön eğitim (BrainMVP). Sunumların çoğunda DINOv2 ve CLIP gibi temel modeller ortak yapı taşıydı. Gaze-LLE sunumu, bu modeller arasında seçim yaparken parametre sayısından çok yama boyutunun ve ön eğitimin türünün (öz-denetimli uzamsal ya da dil-görü semantik) önemli olduğunu gösterdi.

Sunumlardan çıkan ortak dersler şunlardır: Makaledeki baseline ve önerilen yöntem sonuçları kendi sonuçlarınızla aynı tabloda karşılaştırılmalı, küçük bir başarım artışı artan maliyetle birlikte değerlendirilmelidir. Yalnız doğruluk ya da BLEU gibi tek bir skora güvenilmemeli; raporlar elle incelenmeli, aktivasyon haritalarına bakılmalı, kullanılan metriğin nasıl hesaplandığı bilinmelidir. Genelleme, çapraz veri seti testleriyle sınanmalıdır. Veri artırmada önce bölme, sonra artırma yapılmalıdır. Yapay zekayla üretilen grafikler sayılarla karşılaştırılarak kontrol edilmeli, Türkçe metinlerde ondalık ayırıcı tutarlı kullanılmalıdır. Proje sunumları sonraki derslerde devam edecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
