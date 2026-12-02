# Ders 10 Genişletilmiş Notu: Proje Sunumları: Uydu Görüntüsü Altyazılama, Bölgesel Altyazılama ve Açıklanabilir Yaprak Hastalığı Sınıflandırma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. Proje 1: Uzaktan Algılama Görüntüleri için Dikkat Mekanizmalı Altyazılama
- 3. Proje 2: Visual Genome Üzerinde YOLO + BLIP ile Bölgesel Altyazılama
- 4. Proje 3: Yaprak Hastalığını Sınıflandıran ve Açıklayan Sistem
- 5. Sunum Hazırlama Üzerine Hocanın Önerileri
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders, öğrencilerin dönem projelerini sunduğu bir oturumdur. Üç proje sunuldu. Üçünün ortak noktası, bir görüntüden doğal dilde açıklama üretmek (görüntü altyazılama, image captioning) ya da bir modelin kararını açıklamaktır. Her sunumun sonunda hoca öğrencinin kodunu açtırdı, kullanılan kütüphane ve katmanların ne olduğunu sordu ve mimari üzerine öneriler verdi. Aşağıda her proje, sunulduğu sırayla ve teknik içeriğiyle anlatılmıştır.

## 2. Proje 1: Uzaktan Algılama Görüntüleri için Dikkat Mekanizmalı Altyazılama

### 2.1 Problem ve motivasyon

Uzaktan algılama teknolojisindeki gelişmelerle çok yüksek çözünürlüklü ve çok büyük hacimli uydu görüntüleri üretilmektedir. Bu görüntülerin elle analiz edilmesi hem zaman alır hem de insan hatasına açıktır. Afet tespiti, arazi kullanımı ve şehirleşme analizi gibi uygulamalar bu görüntülerden otomatik anlamsal bilgi çıkarılmasını gerektirir; görüntü açıklama sistemleri karar destek süreçlerine de katkı sağlar. Öte yandan uydu görüntüleri standart fotoğraflara göre çok daha karmaşık sahneler içerir, bu da modellemeyi zorlaştırır.

### 2.2 Literatür

İlk görüntü altyazılama çalışmaları CNN kodlayıcı ve LSTM çözücüden oluşan kodlayıcı-çözücü (encoder-decoder) mimarileri kullanıyordu: CNN görüntüden öznitelik çıkarır, LSTM metni kelime kelime üretir. Bu yapıda görüntü tek bir global öznitelik vektörüyle temsil edildiği için sahnenin farklı noktalarındaki ayrıntılar kaybolur. Bunun üzerine dikkat (attention) mekanizması geliştirildi: model her kelime üretim adımında görüntünün farklı bölgelerine odaklanır; tek global vektör yerine uzamsal öznitelikler kullanılır ve daha tutarlı cümleler üretilir.

Slayttaki kaynaklar (ekrandan, 00:10:00):

- O. Vinyals vd., "Show and tell: A neural image caption generator", CVPR 2015.
- X. Lu vd., "RSICD: A large-scale remote sensing image captioning dataset", Remote Sensing 2017.

Uzaktan algılama alanında en önemli adım RSICD veri setinin oluşturulmasıdır. Alandaki çalışmalar genellikle attention tabanlı altyazılama modellerini bu veri setine uyarlar. Uydu görüntülerinin çok ölçekli, yüksek çözünürlüklü ve karmaşık yapısı dil üretimini zorlaştırır ve aşırı uyum (overfitting) riskini artırır. Bu projenin amacı yeni bir yöntem önermek değil, literatürde yaygın attention tabanlı kodlayıcı-çözücü yaklaşımının uydu görüntülerindeki başarısını ve sınırlamalarını analiz etmektir (ekrandan, 00:10:00).

### 2.3 Veri seti ve ön işleme

RSICD, havaalanı, liman, yerleşim alanı, tarım arazisi ve doğal alan gibi kategorilerde yüksek çözünürlüklü uydu görüntülerinden oluşur. Her görüntü, insanlarca yazılmış beş farklı referans açıklamayla tanımlanmıştır. Bölünme şöyledir: 8734 eğitim, 1000 doğrulama, 1093 test görüntüsü. Görüntüler ayrı dosyalar değil, CSV dosyası içinde bayt dizisi olarak gömülüdür; bu yüzden ilk adımda bayt dizileri RGB görüntüye çevrildi.

Metin ön işleme adımları:

- Açıklamalar CSV'de tek bir metin olarak geliyordu ve bazen birleşikti: bir cümle noktayla bitip boşluk olmadan yenisi başlıyordu. Bunlar düzenli ifadeyle (regex) ayrılıp ayrı eğitim örneklerine dönüştürüldü.
- Bütün harfler küçük harfe çevrildi, noktalama işaretleri ve gereksiz boşluklar temizlendi.
- Aynı biçime getirilince anlamca aynı olan cümleler ortaya çıktı; aşırı uyumu azaltmak için bu yinelenen cümleler elendi (deduplication).
- Eğitim kümesindeki tüm açıklamalar taranarak kelime frekanslarına göre bir sözlük (vocabulary) oluşturuldu ve her kelimeye bir indeks atandı.

Ekrandaki ön işleme kodunun çıktısına göre yinelenenler elendikten sonra eğitim kümesinde 29.719 açıklama satırı kaldı; doğrulama ve test için satır sayıları 5051 ve 5093 olarak yazdırıldı (ekrandan, 00:30:00). Öğrencinin açıklamasına göre eleme olmasaydı eğitim kümesinde 40.000'den fazla açıklama olacaktı; gerçekten de $8734 \times 5 = 43.670$ eder (ara adım eklendi). Kod, rastgele seçilen görüntülerin kaç açıklaması kaldığını da yazdırarak ön işlemeyi denetliyordu.

Görüntü ön işleme adımları:

- Görüntüler 224×224 boyutuna getirildi, çünkü kodlayıcı olarak kullanılan ResNet-50 bu boyutta girdi bekler.
- Tüm görüntüler 3 kanallı standart RGB uzayına dönüştürüldü.
- ResNet-50 ImageNet üzerinde eğitildiği için görüntüler ImageNet'in ortalama ve standart sapma değerleriyle normalize edildi. Amaç aydınlatma ve kontrast farklarını azaltıp ön eğitimli ağırlıklardan daha verimli yararlanmaktır.
- Veri artırma (data augmentation) uygulanmadı.

### 2.4 Mimari

Genel akış slaytta şöyledir (ekrandan, 00:15:00):

```text
Input Image -> ResNet Encoder -> Feature Maps -> Attention -> Context Vector -> LSTM Decoder -> Output Word
                                                    ^                                |
                                                    +---------- (gizli durum) -------+
```

- **Kodlayıcı:** ImageNet üzerinde ön eğitimli ResNet-50. Son sınıflandırma katmanı çıkarıldı; amaç görüntüyü tek bir etiketle değil, uzamsal bilgiyi koruyan öznitelik haritalarıyla temsil etmektir. Projede öznitelik haritası $49 \times 2048$ boyutlu bir matristir.
- **Dikkat mekanizması:** 49 farklı bölgeye ayrı ayrı bakar. Kodlayıcıdan gelen öznitelikler ile çözücünün gizli durumu kullanılarak her bölge için bir uyum skoru üretilir. Bu skorlar softmax ile normalize edilerek dikkat ağırlıklarına dönüştürülür; ağırlıklar hangi bölgenin ne kadar önemli olduğunu gösterir. Görsel öznitelikler dikkat ağırlıklarıyla çarpılıp toplanınca bağlam (context) vektörü oluşur. Bu vektör her zaman adımında yeniden hesaplanır: model "ağaç" kelimesini üretirken yeşil alanlara, "yol" kelimesini üretirken gri şeritlere odaklanır.
- **LSTM çözücü:** üç bilgiyle beslenir: önceki kelimenin gömmesi (word embedding), bağlam vektörü ve ağın önceki gizli durumu. Çıktı olarak kelime olasılık dağılımı üretilir, en yüksek olasılıklı kelime seçilir ve bir sonraki adım için döngüye sokulur. Bu süreç cümle sonu belirteci `<eos>` üretilene kadar devam eder (ekrandan, 00:15:00).

> **Ek bilgi (derste anlatılmadı):** ResNet-50 girdiyi toplamda 32 kat küçültür; 224×224 girdi için son evrişim bloğunun çıktısı $7 \times 7 \times 2048$ olur. $7 \times 7 = 49$ uzamsal konum, attention'ın baktığı 49 bölgeye karşılık gelir. Bu yapı büyük olasılıkla "Show, Attend and Tell" (Xu vd., 2015) türü yumuşak dikkat (soft attention) modeline dayanır.

Bağlam vektörü sembollerle şöyle yazılabilir (ara adım eklendi): $a_i$ ($i = 1..49$) bölge öznitelikleri, $h_{t-1}$ önceki gizli durum olmak üzere $e_{t,i} = f(a_i, h_{t-1})$, $\alpha_{t,i} = \mathrm{softmax}_i(e_{t,i})$ ve $c_t = \sum_i \alpha_{t,i} a_i$.

### 2.5 Eğitim stratejisi

- İki aşamalı eğitim: önce kodlayıcı donduruldu ve yalnız çözücü eğitildi; sonra kodlayıcının üst katmanları serbest bırakılarak düşük öğrenme oranıyla veri setine ince ayar (fine-tuning) yapıldı.
- Adam optimizer, batch boyutu 32, çapraz entropi kaybı; kodlayıcı ve çözücü için farklı öğrenme oranları.
- Erken durdurma (early stopping): aşırı uyum riski yüksek olduğu için eğitim kayba göre değil, en önemli metrik kabul edilen CIDEr skoruna göre sürdürüldü ya da durduruldu. Kayıp düşmeye devam etse de bir noktadan sonra CIDEr düşmeye başlar, yani anlamsal başarı azalır.

### 2.6 Sonuçlar

Nicel sonuçlar (sözlü): CIDEr yaklaşık 0,698, METEOR 0,420; BLEU skorları BLEU-1'de 0,6 dolayından BLEU-4'te 0,2 dolayına iner. <!-- BELİRSİZ: BLEU değerlerinin tamamı ve metrik tablosu karede yok; yalnız sözlü değerler aktarıldı. --> Metriklerin anlamı:

- **CIDEr:** sahneye özgü ayırt edici başarıyı gösteren en kritik metrik.
- **METEOR:** kelime köklerini ve eş anlamlılığı da dikkate alır.
- **BLEU:** üretilen metni referans metinle karşılaştırır; tekli, ikili, üçlü ve dörtlü kelime (n-gram) eşleşmelerine bakar.

Test sonuçları doğrulama kümesindeki sonuçlara yakın ve dengelidir; öğrenciye göre bu, aşırı uyumun kontrol altında olduğunu gösterir.

Nitel örnekler: köprü ve göl bulunan bir görüntü için model "many green trees are on two sides of river with bridge over it", limanlı bir görüntü için "many buildings are located on both sides of a road" benzeri açıklamalar üretti. Demoda test kümesinden her çalıştırmada 6 rastgele görüntü seçildi; örnek çıktılar "a small bridge is on river with many boats on it", "a playground is surrounded by many green trees and several buildings", "many cars and several green trees are around a church near a road" oldu. Bir örnekte model görüntüde olmayan bir nehirden söz ederek hata yaptı.

### 2.7 Güçlü ve zayıf yönler, gelecek çalışmalar

Güçlü yanlar: attention ile ayrıntı odaklı öğrenme (model tüm sahne yerine o kelimeyle ilgili bölgeye odaklanır ve bilgi kaybını azaltır); CIDEr sonuçları modelin sahnenin ana yapısını ve baskın nesneleri yakaladığını gösterir.

Zayıf yanlar: model aşırı uyuma eğilimlidir (erken durdurmayla önlenmeye çalışıldı); veri sınırlı olduğu için nadir nesnelerde çok genel ifadeler üretir; baskın nesneleri bulsa bile karmaşık uzamsal ilişkileri ve küçük ayrıntıları ifade etmekte zorlanır.

Sonuç slaytına göre (ekrandan, 00:20:00) dikkat mekanizmalı LSTM tabanlı yaklaşım uydu görüntülerinden anlamlı ve tutarlı açıklamalar üretmek için etkili bir temel yöntemdir; CIDEr sonuçları ayırt edici görsel yapıların ve baskın nesnelerin yakalandığını gösterir; geniş alan ve çoklu nesne içeren görüntülerde anlamlı bölgeler seçilebilmiştir; ön eğitimli temsillerin kontrollü ince ayarı genellemeyi artırmıştır.

Gelecek çalışmalar: Transformer tabanlı mimariler ya da çok başlı dikkat (multi-head attention) (bunlar daha büyük veri ve donanım ister); daha büyük ve çeşitli uydu veri setleri; açıklama üretiminin arazi sınıflandırma ve değişim tespiti gibi görevlerle birlikte çalıştığı bütünleşik sistemler.

### 2.8 Kod üzerine sorular

Hoca demo sırasında koddaki `df` ve `pd` ifadelerini sordu. `pd`, Python'daki pandas kütüphanesinin geleneksel kısaltmasıdır (`import pandas as pd`), `df` ise CSV'den okunan tabloyu tutan DataFrame nesnesidir (ekrandan, 00:25:00 ve 00:30:00). Demo defterinin başında Drive bağlanır, `pycocoevalcap` ve `nltk` kurulur, `torch`, `torchvision`, `pandas`, `PIL` içe aktarılır, en büyük açıklama uzunluğu `MAX_LEN = 22` olarak tanımlanır, CIDEr'e göre kaydedilmiş en iyi model ve test CSV'si yüklenir (ekrandan, 00:25:00). Model eğitimi ayrı bir defterde yapılmıştı; gösterilen defter yalnız modeli yükleyip tahmin yapıyordu.

> **Ek bilgi (derste anlatılmadı):** pandas, Python'da tablo biçimli veriyle çalışmak için kullanılan bir veri analizi kütüphanesidir; temel veri yapısı satır ve sütunlardan oluşan DataFrame'dir. `pd.read_csv` bir CSV dosyasını DataFrame olarak okur. `pycocoevalcap`, BLEU, METEOR, CIDEr gibi altyazı metriklerini hesaplayan COCO değerlendirme paketidir.

## 3. Proje 2: Visual Genome Üzerinde YOLO + BLIP ile Bölgesel Altyazılama

### 3.1 Problem

Görüntü altyazılamada sahneye ait genel bir özet çıkarılır. Ancak tek bir çerçevede bütün görüntüyü açıklamaya çalışmak bilgi kaybına yol açar. Bu projede görüntüdeki dikkat çekici bölgelerin ayrı ayrı tespit edilip her biri için doğal dilde açıklama üretilmesi (bölgesel, nesne tabanlı altyazılama) önerildi.

### 3.2 Literatür

Slayttaki çalışmalar (ekrandan, 00:35:00):

- Vinyals vd.: görüntü altyazılama uçtan uca eğitilebilir tek bir mimariyle yapılmıştır; kodlayıcıda öznitelik çıkaran bir CNN, çözücüde doğal dilde cümle üreten LSTM tabanlı bir RNN vardır.
- Zhou vd.: BLIP-2 mimarisi (ViT-g ve OPT 2.7B dil modeli) temel alınarak büyük modellerin tıbbi görüntü altyazılamaya nasıl uyarlanabileceği incelenmiştir.
- Limbu ve Banerjee: radyoloji görüntüleri üzerinde BLIP modeline ince ayar yapılmış; dondurulmuş bir kodlayıcıyla yalnız çözücünün eğitilmesinin tam ince ayara göre çok daha kısa sürede güçlü bir performans verdiği saptanmıştır.

### 3.3 Önerilen iki aşamalı hibrit mimari

Görüntü önce ön işlenip bir YOLO modeline verilir ve nesneler tespit edilir. YOLO'nun sınırlayıcı kutularıyla (bounding box) görüntü kırpılır; kırpılan parçalar, bölge açıklamaları ve soru-cevap çiftleriyle birlikte BLIP modeline verilerek bölge altyazıları üretilir. Üç farklı ince ayar denendi; ayrıca karşılaştırma için büyük bir çok modlu dil modeli (LLaMA) denendi.

Hoca bu bölümde öğrencinin grafik üzerinde fareyle nereye bakılması gerektiğini göstererek anlatmasını beğendi.

### 3.4 Veri seti

Visual Genome çok büyük bir veri setidir: görüntü sayısı, görüntü başına nesne sayısı, nesneler arası ilişki sayısı ve görüntü başına soru-cevap çifti sayısı fazladır. Donanım kısıtları nedeniyle 2554 görüntü kullanıldı. Veri setinde öznitelikler, nesneler, ikili ilişkiler, bölge açıklamaları ve soru-cevap çiftleri için ayrı JSON dosyaları vardır; bu projede bölge açıklamaları ve soru-cevap çiftleri girdi olarak alındı. Soru-cevap çiftleri modelin yapısına pek uygun değildi, yalnız bölge açıklamalarının yetersiz kalabileceği düşünülerek denendi. Veri %80 eğitim, %10 doğrulama, %10 test olarak ayrıldı; görüntü kimlikleriyle JSON dosyaları senkronize edilip küçültüldü.

### 3.5 Kullanılan modeller

**BLIP:** Çok modlu kodlayıcı-çözücü karışımı (multimodal mixture of encoder-decoder) yapısındadır. Bir görsel transformer (ViT) görüntüyü görüntü gömmesine (image embedding) çevirir. Metin için tek modlu bir kodlayıcı, görsel bilgiyi metne enjekte eden görüntüye dayalı metin kodlayıcısı (image-grounded text encoder) ve metni üreten görüntüye dayalı metin çözücüsü (image-grounded text decoder) bulunur. <!-- BELİRSİZ: altyazıda son bileşen de "Image Grounded Text Encoder" diye geçiyor; metni üreten bileşen BLIP'te çözücüdür, öyle yazıldı. -->

**YOLO11:** Öznitelik çıkaran bir omurga (backbone), öznitelikleri birleştiren bir boyun (neck) ve tahmini yapan bir tespit başı (detection head) içerir. Girdiden çok ölçekli öznitelikleri hızlı çıkarmak için C3k2 blokları kullanılır; nesne boyutundaki değişimlere dayanıklılığı artıran SPPF katmanı ve çok ölçekli füzyon mekanizması vardır. Tespit başı nesnenin olasılığını hesaplar, yani nesneyi bulur ve sınıflandırır.

> **Ek bilgi (derste anlatılmadı):** SPPF, "Spatial Pyramid Pooling - Fast" ifadesinin kısaltmasıdır. Aynı öznitelik haritasına art arda birkaç küçük max pooling uygulayıp çıktıları birleştirerek farklı alıcı alanlardan (receptive field) bilgi toplar; böylece farklı boyuttaki nesneler için çok ölçekli bağlam sağlar. SPP'nin daha hızlı bir uygulamasıdır.

**Çok modlu LLaMA** (ekrandan, 00:40:00):

- Görsel kodlayıcı, hiyerarşik bir yapıda düzenlenmiş 32 katmanlı standart vizyon kodlayıcıları ve ardından gelen 8 katmanlı küresel (global) vizyon kodlayıcılarından oluşur.
- Giriş görüntüsü önce bir Conv2d (evrişimli) katmanından geçirilerek temel görsel özellikler elde edilir.
- Mimari görüntünün hem yerel ayrıntılarını hem genel bağlamını eş zamanlı işler.
- Yerel ve küresel çıktılar birleştirildikten sonra görsel veriyi dil modelinin anlayabileceği biçime dönüştüren çok modlu bir projektör birimine aktarılır.
- Görsel kodlayıcıdan gelen bilgiler (anahtar ve değer) LLaMA katmanları arasındaki çapraz dikkat (cross attention) katmanlarına enjekte edilir; böylece metinsel istem ile görsel veri ilişkilendirilir. Görsel ve metinsel verinin tüm katmanlarda işlenmesiyle görüntünün doğal dildeki betimlemesi üretilir.

### 3.6 Deneyler

Önce ön eğitimli BLIP yerelde denendi: YOLO'nun kutularıyla kırpılmış görüntüler BLIP'e verildi. Sonuç genelde iyi olsa da bazı yerlerde görüntüde olmayan ayrıntılar üretildi (örneğin görüntüde olmayan "a man in a blue jacket"). Bu yüzden ince ayar yapılmasına karar verildi.

Üç ince ayarın karşılaştırması (ekrandan, 00:45:00):

| | İnce Ayar 1 | İnce Ayar 2 | İnce Ayar 3 |
|---|---|---|---|
| Eğitim kayıp değeri | 2.7297 | 3.1254 | 0.1819 |
| Validasyon kayıp değeri | 3.1552 | 3.4560 | 1.0101 |

- **İnce Ayar 1:** hem görme hem metin katmanlarını içeren 24 katmanlı yapıda 1e-5 öğrenme oranı; 3 epoch, batch boyutu 4. Model sürekli aynı kelimeyi tekrarlayan metinler üretti. Düşük epoch sayısı nedeniyle tam öğrenme sağlanamadı.
- **İnce Ayar 2:** görme kodlayıcısı donduruldu, yalnız 12 katmanlı metin çözücüsü eğitildi; öğrenme oranı 5e-5'e yükseltildi, epoch sayısı 5'e çıkarıldı. Batch boyutu artırılmasına rağmen en yüksek validasyon kaybı (3.4560) bu aşamada görüldü; bu, dondurulmuş ağırlıkların yeni veri tipine uyum sağlamakta zorlandığını gösterir. Bazı görüntüler için yalnız "photo of" yazıp boş bıraktı.
- İlk iki denemede hem bölge açıklamaları hem soru-cevap çiftleri JSON dosyası girdi olarak verilmişti.
- **İnce Ayar 3:** eğitim 10 epoch'a çıkarıldı, bölgesel kırpma yerine görüntünün bütünsel bağlamı girdi olarak verildi; yalnız görüntü ve bölge açıklamaları kullanıldı. Eğitim kaybı 0.1819'a, validasyon kaybı 1.0101'e indi; en kararlı sonuç buydu. Model kırmızı arabayı, bir kişinin kısa saçını, tişört üzerindeki yazıyı fark eden cümleler üretti.

Kodda veri seti sınıfı, JSON dosyasındaki her girdinin bölgelerini dolaşır; her bölge için görüntü yolunu ve "phrase" alanındaki açıklamayı bir örnek olarak saklar. `__getitem__` görüntüyü RGB olarak açar ve işlemciye (processor) görüntü ile metni `padding="max_length"`, `truncation=True`, `max_length=32` ayarlarıyla verir (ekrandan, 00:50:00). Eğitim fonksiyonunda görme kodlayıcısı dondurulup metin kısmı aktif bırakıldı; öğrenme oranı ve ağırlık azaltma (weight decay) için varsayılan değerler kullanıldı ve öğrenme oranının dalgalanmadan değişmesi için bir zamanlayıcı fonksiyon eklendi.

LLaMA için bir istem (prompt) hazırlanıp YOLO'nun kutu koordinatları da verildi; ancak model koordinatlara bakmaya gerek duymadan görüntüdeki her şeyi başarıyla tanımlayabildi. YOLO ile kırpılmış görüntüler üçüncü ince ayarlı BLIP modeline tek tek verildiğinde de model her nesnenin ne yaptığını ve dokusunu anlatabildi; demoda bir aracın plakası ve dış mekan sahnesi tanındı.

### 3.7 Değerlendirme

Yalnız üçüncü model metriklerle değerlendirildi. Öğrenciye göre metrik 0,5'ten küçükse başarısız ya da orta, büyükse çok başarılı sayılır; elde edilen değere göre model orta bir performans sergiledi. <!-- BELİRSİZ: hangi metriğin kullanıldığı ve değeri altyazıda ve karelerde yok. -->

YOLO'nun kutularıyla kırpılan görüntülerle hesaplanan metrikler daha düşük çıktı. Olası sebep: Visual Genome'daki nesne sınıfları ile ön eğitimli YOLO'nun sınıfları uyuşmuyor, çünkü YOLO farklı bir veri setiyle eğitilmiş. Öneri: YOLO da Visual Genome nesneleriyle eğitilirse kırpılan bölgelerin doğruluğu artar.

Gelecek çalışmalar: YOLO'nun bu veri setinde eğitilmesi; LLaMA gibi büyük modellerin alternatif olarak kullanılması (ancak donanım ihtiyacı yüzünden gerçek zamanlı kullanılamayabilir). Bu tür modellerin iyi sonuç vermesi otonom navigasyon ve görsel asistanlar gibi uygulamaları akla getirir.

## 4. Proje 3: Yaprak Hastalığını Sınıflandıran ve Açıklayan Sistem

### 4.1 Amaç

Derin öğrenmeyle yapraktan hastalık sınıflandıran çok çalışma vardır, ama bunlar çoğunlukla yalnız etiketi verir ve neden o etiketi verdiğini söylemez. Örneğin bir model "black rot" dediğinde bunu nereden anladığı belli değildir. Bu projede amaç, kararını açıklayan bir sistem kurmaktır. Girdi tek bir yaprak görüntüsüdür; çıktılar sınıf etiketi, Türkçe açıklama cümlesi ve Grad-CAM ısı haritasıdır; amaç teşhisin görsel ve sözel olarak açıklanmasıdır (ekrandan, 01:00:00). Böylece model çıktısı daha anlaşılır ve kullanıcı için daha ikna edici olur, model kara kutu olmaktan çıkar.

### 4.2 Veri seti

PlantVillage, bu tür projelerde çok kullanılan, kontrollü ve temiz bir veri setidir: farklı bitki türlerinden düzgün çekilmiş sağlıklı ve hastalıklı yaprak fotoğrafları içerir (elma, üzüm, mısır, domates, patates gibi). 38 sınıf vardır. RGB sürümü kullanıldı, tüm görüntüler 224×224 piksele ölçeklendi, veri %80 eğitim, %10 doğrulama, %10 test olarak bölündü.

### 4.3 Mimari

Yaprak görüntüsü önce ortak bir kodlayıcıya (ResNet-18) gider. Kodlayıcıdan çıkan öznitelikler bir kolda tam bağlantılı (fully connected) katmana verilip hastalık sınıfına dönüştürülür; ikinci kolda LSTM tabanlı bir çözücüye gidip Türkçe açıklama üretilir. Sınıflandırma başlığından Grad-CAM hesaplanıp modelin yaprak üzerinde en çok dikkat ettiği bölgeler ısı haritası olarak gösterilir.

**Sınıflandırıcı:** ImageNet üzerinde ön eğitimli ResNet-18. Son katman PlantVillage'ın sınıf sayısına göre değiştirildi; önce yalnız bu katman eğitildi, diğerleri donduruldu. Adam optimizer, çapraz entropi kaybı, toplam 5 epoch. Doğrulama kümesinde en iyi makro F1'i veren model kaydedildi. Test sonuçları (sözlü): kayıp yaklaşık 0,36, doğruluk yaklaşık %91, makro F1 yaklaşık %88. Bu temiz veri seti için literatüre yakın, makul sonuçlardır; bu yüzden kodlayıcı sabitlenip açıklama modeline geçildi. Daha fazla epoch'un aşırı uyuma yol açabileceği düşünüldü.

**Açıklayıcı:** ResNet-18'den gelen öznitelik vektörü LSTM çözücüye başlangıç olarak verilir. PlantVillage yalnız sınıf etiketi verdiği için her sınıf için birer Türkçe şablon cümle tanımlandı (örneğin turunçgil yeşillenme hastalığı için "portakal yaprağında bu hastalık görülmektedir" benzeri bir cümle). Bu cümleler eğitimde hedef dizi olarak kullanıldı ve token düzeyinde çapraz entropiyle eğitildi. Amaç yaratıcı cümle değil, kısa ve net bir teşhis cümlesidir.

**Grad-CAM:** ResNet'in son katmanından seçilen sınıfa ait gradyanlar alınarak ısı haritası oluşturulur ve orijinal yaprağın üzerine bindirilir. Yaprakta koyu lekeler varsa ısı haritasının en yoğun kırmızıyı o bölgelerde göstermesi beklenir.

> **Ek bilgi (derste anlatılmadı):** Grad-CAM'de hedef sınıf skorunun son evrişim katmanındaki öznitelik haritalarına göre gradyanları alınır, her kanal için bu gradyanların uzamsal ortalaması kanal ağırlığı olarak kullanılır. Öznitelik haritalarının bu ağırlıklarla toplamına ReLU uygulanır ve sonuç görüntü boyutuna büyütülerek ısı haritası elde edilir. Bu yüzden Grad-CAM her zaman bir sınıflandırıcının katmanlarına bağlıdır.

### 4.4 Demo ve hocanın mimari sorusu

Demoda her sınıftan rastgele seçilen yapraklar verildi. Sağlıklı bir kiraz yaprağı için model sınıfı doğru buldu ve "bu bitkinin yaprağında hastalık belirtisi görülmemektedir, yaprak sağlıklı görünmektedir" açıklamasını üretti. Black rot hastalıklı bir elma yaprağında sınıf ile cümle eşleşti, ama Grad-CAM hastalığın başladığı bölge yerine bambaşka bir yeri işaretledi; öğrenciye göre Grad-CAM bu sistemde çok iyi çalışmıyor.

**Soru:** Bu üç çıktı paralel ve ayrı mı, yoksa birbirinin girdisi mi? Açıklayıcı hem yaprağı hem tahmin edilen sınıfı mı alıyor, yalnız resmi mi?
**Cevap:** Açıklayıcı yalnız yaprak görüntüsünü alıyor; tahmin edilen sınıfı ya da Grad-CAM'i almıyor. Yani birbiriyle iletişim kurmayan üç ayrı ağ var. Öğrenci sonuçları sonradan karşılaştırıp eşleştiklerini gördüğünü, ama eşleşmeme sorununu nasıl çözeceğini bilemediğini söyledi.

Hocanın önerisi:

- Bu modellerin birbirine bağlanması ya da üçünü birden yapan tek bir model kurulması, çalışmayı ileri seviyeye taşımak için mantıklı olur.
- Önce sınıflandırma yapılmalı. Sınıflandırıcı zaten Grad-CAM'i de üretir, çünkü Grad-CAM sınıflandırıcı ağın katmanlarından oluşturulur.
- Sonra açıklayıcıya gerçek görüntü, bulunan sınıf ve Grad-CAM görüntüsü üçü birden verilmelidir. Bunun için BLIP gibi bir model alınıp biraz değiştirilip ince ayar yapılabilir.
- Çok kolay bir yol: üretilen sınıf adını bir resmin içine yazı olarak yazmak; Grad-CAM'in ürettiği resmi, orijinal resmi ve sınıf yazısının resmini tek bir resimde birleştirmek (concatenation); bu tek resmi "bunu açıkla" diye BLIP gibi bir modele vermek. Hocaya göre büyük olasılıkla güzel bir açıklama elde edilir.

Öğrenci bu yolla Grad-CAM'in doğruluğundan da daha emin olabileceğini belirtti.

### 4.5 Sonuçlar, güçlü ve zayıf yönler

Metin üretiminde BLEU skoru yaklaşık %95 çıktı. Ancak her sınıf için temsilci tek bir şablon cümle kullanıldığından bu yüksek BLEU beklenen bir sonuçtur. Değerlendirmede sayısal bir karşılaştırma yerine gerçek şablon cümle ile modelin ürettiği cümle yan yana kıyaslandı.

Güçlü yanlar: basit bir mimariyle sınıf etiketi, cümle ve Grad-CAM'in birlikte sunulması ve birbirini desteklemesi; ResNet-18 hafif olduğu için kısa eğitim süresi ve etkileşimli çalışan bir demo.

Kısıtlar: veri kontrollü olduğu için gerçek tarla görüntülerindeki gürültü ve ışık farkları işi zorlaştıracaktır; şablon tabanlı metinler gerçek bir altyazı modeline göre esneksizdir; Grad-CAM tek bir katmana bakar, daha gelişmiş açıklanabilir yapay zeka yöntemleri daha yararlı olabilir.

Gelecek çalışmalar: gerçek hayata yakın tarla fotoğraflarıyla ince ayar; şablon cümle yerine veriye dayalı, Transformer tabanlı daha güçlü bir altyazı modeli; farklı açıklanabilirlik yöntemleri ve farklı katmanlardan ısı haritalarıyla karşılaştırmalı analiz.

## 5. Sunum Hazırlama Üzerine Hocanın Önerileri

> **Hocanın vurgusu:** Slayta kendine yönelik notlar ve uzun metinler konmaz. Anlatırken bakılacak notlar ayrı bir kağıda yazılır. Slayt yazıyla doldurulursa dinleyici hem konuşmacıyı dinleyip hem metni okumak zorunda kalır ve anlatılanı takip edemez.

- Görsel ağırlıklı slaytlar kullanılmalı; bir grafik üzerinde fareyle nereye bakılacağını göstererek anlatmak iyi bir yaklaşımdır.
- Slaytlar arasında sık ileri geri atlamak dinleyicinin algısını parçalar; anlatım görsel tarafta tutulmalıdır.
- Kodda kullanılan kütüphanelerin, kısaltmaların ve katmanların (pandas, DataFrame, SPPF gibi) ne olduğu bilinmelidir. Hoca yapay zeka araçlarıyla yazılan kodun da anlaşılması gerektiğini, öğrencinin işi kendisi yapıp öğrenmesinin esas olduğunu söyledi.
- Bir projede farklı yöntemlerin ya da sürümlerin karşılaştırılması ve çalışan bir demo uygulaması, işin değerini artıran unsurlardır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:53 ve 00:22:32): Koddaki `pd.read_csv` satırında `pd` nedir, `df` neyi tutar? Pandas ne kütüphanesidir?

> **Çözüm (derste verilmedi):** `pd`, `import pandas as pd` ile içe aktarılan pandas kütüphanesinin kısaltmasıdır. Pandas, Python'da tablo biçimli veriyle çalışmak için kullanılan veri analizi kütüphanesidir. `pd.read_csv(yol)` CSV dosyasını okuyup bir DataFrame döndürür; `df` bu DataFrame'i (satır ve sütunlardan oluşan tabloyu) tutan değişkendir. Projede RSICD'nin CSV dosyaları bu şekilde okunup görüntü baytları ve açıklamalar sütunlardan alınmıştır.

**Soru 2** (derste sözlü, 00:39:08): YOLO11 mimarisindeki SPPF katmanı nedir?

Öğrenci açılımını hatırlamadı, yalnız küçük boyutlu nesnelerin tespitini desteklediğini söyledi.

> **Çözüm (derste verilmedi):** SPPF, "Spatial Pyramid Pooling - Fast" demektir. Omurganın sonunda yer alır; aynı öznitelik haritasına art arda aynı boyutlu (büyük olasılıkla 5×5) max pooling işlemleri uygulanır ve girdi ile her pooling çıktısı kanal boyunca birleştirilir. Art arda uygulanan pooling'ler giderek büyüyen alıcı alanlara karşılık geldiği için farklı ölçekte bağlam toplanır. Bu, farklı boyuttaki nesnelere dayanıklılığı artırır; SPP'nin paralel farklı boyutlu pooling'ine eşdeğer sonucu daha hızlı verir.

**Soru 3** (derste sözlü, 01:06:07): Yaprak hastalığı sisteminde sınıflandırıcı, açıklayıcı ve Grad-CAM paralel ve ayrı mı çalışıyor? Açıklayıcı tahmin edilen sınıfı da alıyor mu?

Cevap derste verildi: açıklayıcı yalnız görüntüyü alıyordu, üç ayrı ağ vardı. Hocanın önerdiği çözüm: önce sınıflandırıcı çalıştırılır; sınıflandırıcının katmanlarından Grad-CAM üretilir; açıklayıcıya orijinal görüntü, bulunan sınıf ve Grad-CAM görüntüsü birlikte verilir. Kolay uygulama: sınıf adı bir resme yazı olarak yazılır, üç resim tek resimde birleştirilir (concatenation) ve BLIP gibi bir modele "açıkla" diye verilir (bkz. Bölüm 4.4).

**Soru 4** (derste sözlü, 01:09:42): Grad-CAM görüntüsü hangi ağdan üretilir?

Derste verilen cevap: Grad-CAM, sınıflandırıcı ağın katmanlarından (ResNet'in son evrişim katmanından, seçilen sınıfın gradyanlarıyla) üretilir; bu yüzden sınıflandırıcıdan bağımsız bir açıklayıcının kararıyla doğrudan ilişkili değildir.

## Dersin Toparlaması

Bu oturumda üç proje, görüntüden dil üretmenin ve model kararını açıklamanın farklı yönlerini gösterdi. Birinci proje klasik ResNet-50 + attention + LSTM yapısını uydu görüntülerine uyguladı ve uzamsal dikkatin baskın nesneleri yakalamada etkili olduğunu, ama aşırı uyum ve küçük ayrıntılar konusunda zorlandığını gösterdi; erken durdurmanın kayba değil CIDEr'e göre yapılması önemli bir ayrıntıdır. İkinci proje nesne tespiti (YOLO11) ile ön eğitimli bir görsel-dil modelini (BLIP) birleştirerek bölgesel altyazılama yaptı; ince ayar deneyleri, doğru girdi seçiminin (yalnız bölge açıklamaları) ve yeterli eğitimin kaybı belirgin biçimde düşürdüğünü, hazır tespit modelinin farklı sınıf kümesiyle eğitilmiş olmasının ise kırpma kalitesini düşürdüğünü gösterdi. Üçüncü proje sınıflandırma, şablon cümle üretimi ve Grad-CAM'i bir araya getirdi.

Hocanın en önemli teknik katkısı, açıklanabilir bir sistemde bileşenlerin birbirine bağlı olması gerektiğidir: açıklama, sınıflandırıcının kararına ve Grad-CAM haritasına dayanmalıdır; bunun en basit yolu görüntüleri birleştirip bir görsel-dil modeline vermektir. Sunum açısından ise görsel ağırlıklı, sade slaytlar ve kullanılan kodun her parçasına hakimiyet vurgulandı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
