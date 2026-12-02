# Ders 3 Genişletilmiş Notu: CNN Mimarileri ve CNN Eğitimi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Normalizasyon Katmanları
- 2. Dropout
- 3. Aktivasyon Fonksiyonları
- 4. ImageNet Yarışması ve Derinliğin Tarihi
- 5. AlexNet ve VGG
- 6. ResNet
- 7. Ağırlık Başlatma
- 8. Düzenlileştirme ve Veri Ön İşleme
- 9. Veri Çoğaltma
- 10. Aktarımlı Öğrenme
- 11. Hiperparametre Seçimi
- Örnek Sorular
- Dersin Toparlaması

## 1. Normalizasyon Katmanları

Önceki derste CNN'lerin yapı taşları olan konvolüsyon katmanı ve havuzlama (pooling) katmanı görülmüştü. Bu derste CNN mimarileri ve CNN'lerin eğitimi ele alındı; ilk olarak normalizasyon katmanları ve dropout gibi ek katman türlerine bakıldı. Ders, Stanford CS231n dersinin "Training CNNs and CNN Architectures" başlıklı 6. ders slaytları üzerinden işlendi (ekrandan, 00:20:00).

### 1.1 Normalizasyonun temel fikri

Veriyi normalize etmek makine öğrenmesinin hemen her alanında işe yarar. En yaygın biçimde verinin ortalaması ($\mu$) veriden çıkarılır ve sonuç verinin standart sapmasına ($\sigma$) bölünür. Bu istatistikler eğitim sırasında eğitim veri kümesinden hesaplanır. Test sırasında aynı işlem yapılmalıdır ki test verisi eğitim verisiyle aynı uzaya indirgensin; bunun için eğitimde bulunan $\mu$ ve $\sigma$ hatırlanır ve testte aynen kullanılır.

Burada asıl soru $\mu$ ve $\sigma$'nın neyin üzerinden hesaplanacağıdır. Girdi matrisinin her satırı ayrı bir girdi (örneğin bir görüntü) olsun. İstatistikler her satır için ayrı ayrı alınabilir, her piksel tüm örnekler üzerinden normalize edilebilir ya da başka gruplamalar seçilebilir. Bu seçimler farklı normalizasyon yaklaşımlarını doğurur. Ayrıca normalizasyondan sonra kullanılan ölçek ve kaydırma parametrelerinin sinir ağı içinde öğrenilmesi de mümkündür.

Hoca, slaytların önceki yıllardaki sürümlerinde Batch Normalization, Layer Normalization, Instance Normalization ve Group Normalization'ın tek tek ayrıntılı anlatıldığını, bu yıl ise hızlı geçildiğini belirtti ve ayrıntıyı öğrencilere bıraktı.

### 1.2 LayerNorm örneği

Slaytta örnek olarak LayerNorm gösterildi (ekrandan, 00:25:00). Üst düzey fikir, girdiyi ölçeklememizi ve kaydırmamızı sağlayan parametreleri öğrenmektir:

- Girdiyi normalize et.
- Öğrenilen parametrelerle ölçekle ve kaydır.

Boyutlar şöyledir: $x: N \times D$; her örnek için hesaplanan istatistikler $\mu, \sigma: N \times 1$; her örneğe uygulanan öğrenilen parametreler $\gamma, \beta: 1 \times D$. Çıktı

$$y = \gamma \frac{x - \mu}{\sigma} + \beta$$

biçimindedir. Slayttaki kaynak Ba, Kiros ve Hinton'ın "Layer Normalization" (arXiv 2016) çalışmasıdır.

## 2. Dropout

### 2.1 Eğitim sırasında dropout

Dropout'ta ağ eğitilirken her eğitim adımında bileşenlerin (nöronların) bir kısmı yok sayılır. Genellikle $p = 1/2$ gibi bir olasılık kullanılır: düğümlerin yaklaşık yarısı rastgele, her adımda farklı olacak biçimde görmezden gelinir. Bu basit fikrin daha başarılı sonuçlar verdiği görülmüştür.

### 2.2 Neden işe yarar: topluluk yorumu

Slayttaki soru "Bu nasıl iyi bir fikir olabilir?" idi (ekrandan, 00:30:00). Bir yorum topluluk (ensemble) modelleridir. Topluluk modellerinde birçok zayıf sınıflayıcı aynı veri üzerinde eğitilir, sonra hepsinin yardımıyla (örneğin ortalamaları alınarak) karar verilir. Dropout da bir topluluk modeli gibi görülebilir: her seferinde bazı düğümler atıldığında geriye kalanlar yeni, küçük bir model oluşturur ve bu modellerin hepsi birlikte kullanılmış olur. Slayta göre dropout, parametrelerini paylaşan çok büyük bir model topluluğunu eğitmektir ve her ikili maske bir modeldir. 4096 birimli bir FC katmanında $2^{4096} \approx 10^{1233}$ olası maske vardır; evrendeki atom sayısı ise yalnız yaklaşık $10^{82}$'dir (ekrandan, 00:30:00).

### 2.3 Test zamanında ölçekleme

Testte dropout yapılmaz, ağın bütün düğümleri kullanılır. Bu durumda doğrudan kullanılırsa eğitimdeki ağ ile testteki ağ aynı ağ olmaz ve çıktılar farklı olur. Örneğin her iterasyonda düğümlerin yarısı atıldıysa, eğitimde katmanın çıktısı aslında yarıya düşmüştür. Testte düğümler atılmadığı için çıktının buna göre ayarlanması gerekir: her dropout katmanının çıktısı aynı olasılık $p$ ile çarpılır.

Slayttaki numpy kodu (ekrandan, 00:35:00) üç katmanlı bir ağ için bunu gösterir:

```python
p = 0.5  # bir birimi etkin tutma olasılığı; büyük p = daha az dropout

def train_step(X):
    # 3 katmanlı ağ için ileri geçiş
    H1 = np.maximum(0, np.dot(W1, X) + b1)
    U1 = np.random.rand(*H1.shape) < p  # birinci dropout maskesi
    H1 *= U1  # düşür
    H2 = np.maximum(0, np.dot(W2, H1) + b2)
    U2 = np.random.rand(*H2.shape) < p  # ikinci dropout maskesi
    H2 *= U2  # düşür
    out = np.dot(W3, H2) + b3
    # geri yayılım ve parametre güncelleme (gösterilmedi)

def predict(X):
    # topluluk ileri geçişi
    H1 = np.maximum(0, np.dot(W1, X) + b1) * p  # aktivasyonları ölçekle
    H2 = np.maximum(0, np.dot(W2, H1) + b2) * p  # aktivasyonları ölçekle
    out = np.dot(W3, H2) + b3
```

Hoca adımları şöyle açıkladı: numpy ile 0-1 arasında rastgele değerlerden oluşan bir matris (`U1`) üretilir; $p = 1/2$ ise $1/2$'den küçük olanlar 1, büyük olanlar 0 olur. Önce katmanın çıktısı normal hesaplanır, sonra bu dropout maskesiyle çarpılır; böylece çıktıların rastgele yarısı sıfırlanmış, yani kullanılmamış olur. Dropout bu kadar kolay uygulanır; ama test zamanında $p$ ile çarpmayı unutmamak gerekir. Slayt bu "vanilla" uygulamanın önerilmediğini de not eder.

> **Ek bilgi (derste anlatılmadı):** Pratikte yaygın olan "inverted dropout"ta ölçekleme eğitim sırasında yapılır (maske uygulandıktan sonra çıktı $p$'ye bölünür); böylece test kodu hiç değişmeden kullanılabilir. Slayttaki "önerilmez" notu büyük olasılıkla bu nedenledir.

## 3. Aktivasyon Fonksiyonları

### 3.1 Neden doğrusal olmayanlık

Aktivasyon fonksiyonlarının amacı ağa doğrusal olmayanlık katmaktır. Yalnız doğrusal fonksiyonlar kullanılırsa sınıflama yüzeyi yalnız doğrusal olarak bölünebilir; bu birçok problem için yeterli değildir. XOR problemi gibi en basit problemler bile doğrusal olarak çözülemez; teorik olarak bu şekilde çözülemeyen problemler vardır.

### 3.2 Sigmoid

Tarihsel olarak ilk kullanılan fonksiyon sigmoiddir:

$$\sigma(x) = \frac{1}{1 + e^{-x}}$$

Çok büyük $x$ değerlerinde 1'e, çok küçük değerlerde 0'a gider. $x = 0$'da $e^0 = 1$ olduğundan değer $1/2$'dir. Orta bölgede neredeyse doğrusal bir büyüme vardır. Sinir ağları biyolojiden esinlenerek ortaya çıktığı için sigmoid biyolojideki ateşleme oranına (firing rate) benzer ve bu yüzden onunla başlanmıştır.

Zamanla sigmoidin sorunları görüldü. Çok katmanlı derin ağlarda sigmoidler üst üste konduğunda gradyanların giderek küçüldüğü ve yok olduğu gözlendi. Grafiğin iki ucunda gradyan neredeyse sıfırdır; yalnız ortadaki bölgede anlamlı bir gradyan vardır.

### 3.3 ReLU

Zaman içinde birçok fonksiyon denendi ve ReLU'nun (Rectified Linear Unit) çok başarılı olduğu görüldü (ekrandan, 00:40:00):

$$f(x) = \max(0, x)$$

$x = 0$'a kadar değer 0'dır, sonrasında doğrusaldır. Değer 0'dan büyükse aynen verilir, küçükse 0 atanır. Slayttaki özellikleri:

- Pozitif bölgede doymaz (saturate olmaz); gradyanların sıfıra gitme sorunu yoktur.
- Hesaplaması çok verimlidir: sigmoidde üstel ve bölme vardır, burada yalnız sıfırdan büyük mü küçük mü diye bakılır.
- Pratikte sigmoidden çok daha hızlı, örneğin yaklaşık 6 kat hızlı yakınsar (slayttaki kaynak Krizhevsky ve arkadaşları, 2012).

ReLU'nun sorunları da vardır. Çıktısı sıfır merkezli değildir. $x < 0$ olduğunda hem çıktı hem gradyan sıfırdır; bu bölgeye düşen nöronlar eğitime hiçbir katkı yapmaz, bir anlamda "ölü"dür. Ayrıca sıfır noktasında bir kırılma vardır, yani tam $x = 0$'da türevi yoktur.

### 3.4 ReLU'nun türevleri

ReLU başarılı olunca birçok türevi geliştirildi. Slayttaki "aktivasyon fonksiyonu hayvanat bahçesi" (ekrandan, 00:45:00):

| Fonksiyon | Tanım |
|---|---|
| ReLU | $\max(0, x)$ |
| Leaky ReLU | $\max(0.1x, x)$ |
| ELU | $x \ge 0$ için $x$; $x < 0$ için $\alpha(e^x - 1)$ |
| GELU | $x \cdot \Phi(x)$ |
| SiLU | $f(x) = x \cdot \sigma(x)$ |

- **GELU:** Sıfır noktasında türevi vardır, ReLU'daki gibi bir süreksizlik yoktur ve eğrisi pürüzsüzdür. Slayta göre bu pürüzsüzlük pratikte eğitime yararlıdır. Hesaplaması ReLU'dan daha pahalıdır ve negatif gradyanlar yüzünden yine ölü hücrelere yol açabilir. Hoca $\Phi$'nin ne olduğunu slaytta göremediğini, öğrencilerin bakmasını söyledi.
- **Leaky ReLU:** Negatif değerlere doğrudan 0 atamaz, $0.1x$ verir. Böylece negatif bölgeden de bilgi gelir; amaç büyük olasılıkla ölü hücre sorununu hafifletmektir.
- **ELU:** ReLU'nun sıfırdaki süreksizliğini (kırılmasını) çözmeye çalışır.
- **SiLU:** GELU'ya benzer; $x$ ile sigmoid fonksiyonunun çarpımıdır.

> **Ek bilgi (derste anlatılmadı):** GELU'daki $\Phi(x)$, standart normal dağılımın birikimli dağılım fonksiyonudur (CDF). Yani GELU, girişi "standart normal bir değişkenin $x$'ten küçük olma olasılığı" ile ağırlıklandırır.

## 4. ImageNet Yarışması ve Derinliğin Tarihi

Derin öğrenme patlamasından önce az katmanlı, yani sığ (shallow) ağlar kullanılıyordu ve bunların oldukça başarısız olduğu görülüyordu. ImageNet çok büyük bir veri kümesidir ve her yıl bir konferansta bu veri kümesi üzerinde yarışma (ILSVRC) yapılıyordu. Slayttaki grafik (ekrandan, 00:50:00) kazananların hata oranlarını gösterir:

| Yıl | Model | Hata (%) | Derinlik |
|---|---|---|---|
| 2010 | Lin ve ark. | 28.2 | sığ |
| 2011 | Sanchez ve Perronnin | 25.8 | sığ |
| 2012 | Krizhevsky ve ark. (AlexNet) | 16.4 | 8 katman |
| 2013 | Zeiler ve Fergus | 11.7 | 8 katman |
| 2014 | Simonyan ve Zisserman (VGG) | 7.3 | 19 katman |
| 2014 | Szegedy ve ark. (GoogLeNet) | 6.7 | 22 katman |
| 2015 | He ve ark. (ResNet) | 3.6 | 152 katman |
| 2016 | Shao ve ark. | 3 | 152 katman |
| 2017 | Hu ve ark. (SENet) | 2.3 | 152 katman |
| — | İnsan (Russakovsky ve ark.) | 5.1 | — |

2010'larda hata %28 civarındaydı, yani başarı yaklaşık %70'ti. O dönemde sinir ağlarıyla dalga geçilmeye başlanmış, kullanımları azalmıştı. 2012'de ilk derin ağ AlexNet hatayı birden %16'ya düşürünce herkes derin öğrenme çalışmaya başladı. 2014'te VGG ve Google'ın GoogLeNet'i geldi. 2015'te ResNet katman sayısını 22'den 152'ye çıkardı.

Katman sayısını artırmak "150 olduysa ben de 500 yapayım" diyerek yapılamaz. Katman eklendikçe eğitim zorlaşır, gradyan akışı zorlaşır; çözülmesi gereken problemler vardır. Bu yüzden ResNet devrim niteliğinde bir başarıdır ve hatayı %3'lere indirmiştir. Sonrasında SENet ile %2'lere inildi; bu veri kümesinde insan başarımının yaklaşık %5 olduğu görüldüğünden ağlar insanı geçmiş oldu. Hocaya göre ImageNet artık küçük kalmıştır, yarışması yapılmamaktadır ve veri kümesi Kaggle'a taşınmıştır; günümüz ağları ve veri kümeleri çok daha büyüktür.

## 5. AlexNet ve VGG

### 5.1 AlexNet

Slayttaki şemaya göre (ekrandan, 00:55:00) AlexNet'in katmanları girişten çıkışa şöyledir:

```text
Input
11x11 conv, 96
5x5 conv, 256
Pool
3x3 conv, 384
Pool
3x3 conv, 384
3x3 conv, 256
Pool
FC 4096
FC 4096
FC 1000
Softmax
```

Giriş önce 96 tane 11×11 konvolüsyon çekirdeğinden, sonra 256 tane 5×5 çekirdekten geçirilir. Havuzlama katmanı boyutu yarıya düşürür. Ardından 3×3 konvolüsyonlar (384, 384, 256 filtre) ve havuzlamalar gelir. Sonda tam bağlı (fully connected, FC) katmanlar vardır; bunlar CNN gibi değil MLP gibi çalışır, her nöron önceki katmanın bütün nöronlarına bağlıdır. İki FC katmanı 4096 boyutludur. ImageNet'te 1000 sınıf olduğu için son FC katmanı çıktı sayısını 1000 yapar ve softmax ile bu değerler olasılıklara çevrilir.

AlexNet'in sorunları:

- Tasarımın gerekçesi yoktur: neden 11×11, neden 7×7 değil, neden 5×5 sorularının bir mantığı yoktur.
- Çıkıştaki FC katmanları iki katman arasında çok sayıda ağırlık, dolayısıyla çok sayıda parametre getirir. Bu kadar parametreyi eğitmek zaman ve bellek ister; çok fazla işlem yapılır.

### 5.2 VGG

VGG (Simonyan ve Zisserman, 2014) bu soruna düzenli bir tasarımla yaklaşır. Bütün konvolüsyonlar 3×3'tür. Şemada (ekrandan, 00:55:00 ve 01:00:00) giriş önce iki adet 64 filtreli 3×3 konvolüsyondan geçer, sonra havuzlama ile boyut yarıya iner; bir sonraki aşamada filtre sayısı 128'e, sonra 256'ya ve 512'ye çıkar. Son aşamalarda 512 filtreli 3×3 konvolüsyonlar art arda gelir, aralarda havuzlama vardır. Sonda AlexNet'teki gibi FC 4096, FC 4096, FC 1000 ve softmax yer alır. Bu yapı VGG16'da 16 katman eder; VGG19 bundan çok farklı değildir.

Tasarımın mantığı hacmi sabit tutmaktır. Havuzlama görüntünün $x$ ve $y$ uzamsal boyutlarını yarıya indirir. Her çekirdek bir çıktı kanalı ürettiğinden çekirdek sayısını iki katına çıkarmak kanal sayısını iki katına çıkarır; böylece katmanların hacmi yaklaşık sabit kalır.

> **Ders sonrası not:** Hoca 3×3 konvolüsyonun "olabilecek en küçük konvolüsyon" olduğunu, "girdinin aynısını verdiğini" söyledi. Büyük olasılıkla kastedilen, 3×3'ün sol-sağ, üst-alt ve merkez komşuluğunu yakalayabilen en küçük çekirdek olduğudur. 1×1 konvolüsyon da vardır, ama uzamsal komşuluğa bakmaz, yalnız kanalları karıştırır.

### 5.3 Neden küçük filtreler

Slayttaki soru "Neden daha küçük filtreler (3×3 conv) kullanılır?" idi (ekrandan, 01:00:00). Hocanın açıklaması:

- Konvolüsyonlar üst üste kondukça alıcı alan (receptive field) zaten büyür. Bu yüzden filtreleri büyük almaya gerek yoktur; en küçük filtre kullanılıp katman sayısı artırılırsa istenen alıcı alana ulaşılır.
- Daha derin ağ daha başarılıdır, çünkü her katman yeni bir doğrusal olmayanlık ekler. Daha çok doğrusal olmayanlık daha karmaşık problemlerin çözülebilmesi demektir.
- Parametre sayısı azalır: 7×7'lik bir filtrenin gerektirdiği işlem sayısı, aynı alıcı alanı 3×3 filtrelerle elde etmenin gerektirdiğinden fazladır.

Hocanın bu iki iddiası sayısal olarak şöyle doğrulanır (ara adım eklendi): adım 1 olan üç 3×3 konvolüsyonun alıcı alanı $1 + 2 + 2 + 2 = 7$, yani 7×7'dir. Giriş ve çıkış kanal sayısı $C$ ise tek bir 7×7 katmanın ağırlık sayısı $49C^2$, üç 3×3 katmanınki $3 \cdot 9C^2 = 27C^2$'dir. $C = 64$ için bu $200704$'e karşı $110592$ eder.

### 5.4 Önceden eğitilmiş VGG'nin kullanımı

VGG16 bugün de kullanılmaktadır. Eğitilen modellerin ağırlıkları çöpe atılmaz, yayımlanır; VGG16'nın ağırlıkları internette bulunur. Bu modelleri eğitmek çok zaman aldığı için hazır, eğitilmiş bir model alınıp doğrudan kullanılabilir. Ayrıca baştan itibaren belirli sayıda katman alınıp son katmanlar atılabilir; kalan kısım bir özellik çıkarıcı olur. Bu özellikler başka bir sınıflayıcıya verilebilir ya da üstüne yeni bir katman eklenip eğitilerek aktarım yapılabilir.

## 6. ResNet

### 6.1 Derin düz ağların sorunu

ResNet'ten önce katman sayısı 19-22 civarındaydı. Araştırmacılar düz (plain) ağlarda yaklaşık 20 katmandan sonra başarının düştüğünü gördüler; o zamana kadar katman sayısının 20 civarında kalmasının nedeni de büyük olasılıkla budur. Daha derin model daha başarılı değil, daha kötüydü. Ancak bunun aşırı öğrenme (overfitting) yüzünden olmadığını fark ettiler. Hoca, bunun nasıl anlaşıldığını ve grafiklerin tam anlamını hatırlamadığını, öğrencilerin bakmasını söyledi.

Slayttaki tespit ve hipotez (ekrandan, 01:05:00):

- Olgu: Derin modeller sığ modellerden daha fazla temsil gücüne (daha fazla parametreye) sahiptir.
- Hipotez: Sorun bir optimizasyon problemidir; derin modelleri optimize etmek daha zordur.

> **Ek bilgi (derste anlatılmadı):** ResNet makalesinde 56 katmanlı düz ağın 20 katmanlı düz ağa göre yalnız test hatası değil eğitim hatası da daha yüksek çıkmıştır. Eğitim hatası da arttığı için sorun aşırı öğrenmeyle açıklanamaz; aşırı öğrenmede eğitim hatası düşük, test hatası yüksek olurdu.

### 6.2 Artık blok

Soru şudur: daha derin modelin en az sığ model kadar başarılı olması, yani katman eklendikçe başarının düşmemesi nasıl garanti edilir? Bir çözüm şudur: sığ modelde öğrenilen katmanlar olduğu gibi kopyalanır, ek katmanlar ise birim eşleme (identity mapping) yapar, yani girişi aynen çıkışa verir. Böyle bir derin model en az sığ model kadar iyidir.

Bu fikirden artık blok (residual block) geliştirildi (ekrandan, 01:10:00). Giriş $x$ bir konvolüsyondan, bir ReLU'dan ve bir konvolüsyondan daha geçer. İkinci ReLU'dan önce $x$ olduğu gibi getirilip bu çıktıya eklenir, sonra toplam ReLU'dan geçirilir:

$$H(x) = F(x) + x$$

Burada $F(x)$, iki konvolüsyon katmanının hesapladığı kısımdır. $F(x) = 0$ olursa $H(x) = x$ olur, yani blok birim eşleme yapar. Ağ istenen eşlemeyi ($H(x)$) doğrudan öğrenmek yerine artık (residual) eşlemeyi öğrenir:

$$F(x) = H(x) - x$$

Hocanın ifadesiyle ağ, çıktıyı doğrudan öğrenmek yerine çıktıyla giriş arasındaki farkı öğrenmiş olur.

### 6.3 Tam ResNet mimarisi

ResNet blokları üst üste konarak ResNet mimarisi elde edilir. Slayttaki özet (ekrandan, 01:15:00):

- Artık bloklar üst üste konur.
- Her artık blokta iki 3×3 konvolüsyon katmanı vardır.
- Belirli aralıklarla filtre sayısı iki katına çıkarılır ve adım (stride) 2 ile uzamsal boyut azaltılır (her boyutta yarıya iner).
- Başta ek bir konvolüsyon katmanı vardır (gövde, stem).

Şemada giriş önce 7×7'lik bir konvolüsyondan ve havuzlamadan geçer. Ardından 64 filtreli 3×3 konvolüsyonlu standart ResNet blokları gelir; birkaç bloktan sonra "/2" ile işaretli katmanda uzamsal boyut yarıya iner ve hacmi sabit tutmak için kanal sayısı 128'e çıkar. Bu düzen 256 ve 512 kanala kadar sürer. En sonda havuzlama yapılır; 1000 sınıf istendiği için FC 1000 ile sınıf sayısı ayarlanır ve softmax ile olasılıklara çevrilir.

Hoca örnek azaltmayı (downsampling) şöyle açıkladı: satırların yarısı atılır (biri bırakılır, biri atılır), aynısı sütunlara da uygulanır; havuzlamaya benzer bir küçültmedir. Gövdedeki 7×7 konvolüsyonun neden böyle seçildiği slaytta açıklanmamıştır. Makalede 18, 34, 50, 101 ve 152 katmanlı ResNet'ler gösterilmiştir. ResNet o yıl girdiği bütün sınıflama ve nesne tespiti yarışmalarında (ImageNet ve COCO 2015) birinci olmuştur.

ResNet de VGG gibi bugün hâlâ kullanılır: kayıtlı ağırlıklar alınır, son katman atılır, probleme gereken sınıf sayısı kadar çıkışlı yeni bir FC katmanı eklenir ve biraz eğitilerek kullanılır.

## 7. Ağırlık Başlatma

Ağırlıklar iteratif bir optimizasyonla öğrenilir: belirli bir noktadan başlanır ve ağırlıklar yavaş yavaş değiştirilir. Başlatma biçiminin nasıl olması gerektiği araştırılmıştır.

### 7.1 Çok küçük başlatma

Slayttaki deney 4096 gizli boyutlu, 6 katmanlı bir ağda ileri geçiştir (ekrandan, 01:20:00 ve 01:35:00):

```python
dims = [4096] * 7
hs = []
x = np.random.randn(16, dims[0])
# ReLU aktivasyonlu ileri geçiş
for Din, Dout in zip(dims[:-1], dims[1:]):
    W = 0.01 * np.random.randn(Din, Dout)  # küçük ağırlık başlatma
    x = np.maximum(0, x.dot(W))  # ReLU aktivasyonu
    hs.append(x)
```

Her katmandaki aktivasyonların histogramı çizildiğinde aktivasyonların gittikçe küçüldüğü ve yok olduğu görülür. Slayttaki değerler:

| Katman | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| Ortalama | 0.26 | 0.12 | 0.05 | 0.02 | 0.01 | 0.00 |
| Std | 0.37 | 0.17 | 0.08 | 0.03 | 0.02 | 0.01 |

Aktivasyonların yok olması ağın yavaş yavaş öğrenmeyi bırakması demektir. Kod python ile çalıştırıldığında aynı değerler elde edildi.

> **Ders sonrası not:** Hoca ağırlıkların "0 ile 1 arasındaki değerlerle başlatılıp 0 ile 0.01 arasına çekildiğini" söyledi. Slayttaki kodda `np.random.randn` kullanılır; bu, ortalaması 0, standart sapması 1 olan normal dağılımdan (negatif değerler de dahil) örnekler. 0.01 ile çarpınca standart sapma 0.01 olur.

### 7.2 Çok büyük başlatma ve doğru ölçek

Katsayı 0.01 yerine 0.05 alındığında bu kez aktivasyonların, ortalamalarının ve standart sapmalarının katman katman büyüdüğü görülür. Bu da istenmez; aktivasyonların düzgün bir aralıkta kalması istenir.

Çözüm, ölçeği katmanın boyutuyla ilişkilendirmektir. Hoca formülü altyazıda net olmayan biçimde "iki bölü $D_{in}$" ve "karekök" diye aktardı; slayttaki sonuçlarla (ortalama yaklaşık 0.57, standart sapma yaklaşık 0.8) tutarlı olan ReLU için önerilen başlatma

$$W = \text{randn}(D_{in}, D_{out}) \cdot \sqrt{2 / D_{in}}$$

biçimindedir. Bu başlatmayla 6 katmanın hepsinde aktivasyonların ortalaması yaklaşık 0.56-0.57, standart sapması yaklaşık 0.82-0.83 düzeyinde kalır (python ile doğrulandı). Hoca başka çözümlerin de olabileceğini belirtti.

<!-- BELİRSİZ: Bu slaytın karesi okunmadı; formül altyazıdaki anlatım ve python sonucuyla eşleştirilerek yazıldı. -->

> **Ek bilgi (derste anlatılmadı):** Bu başlatma He (Kaiming) başlatması olarak bilinir. ReLU negatif yarıyı sıfırladığı için varyansın yarısı kaybolur; $2$ katsayısı bunu telafi eder.

## 8. Düzenlileştirme ve Veri Ön İşleme

### 8.1 Veri ön işleme

Slayttaki özet: her kanal için merkezle ve ölçekle. Merkezlemek ortalamayı çıkarmak, ölçeklemek standart sapmaya bölmektir. Bütün modern modeller bunu yapar: kanal başına ortalama ve standart sapma kullanılır. Bu değerler veri kümesi için önceden hesaplanmalıdır.

### 8.2 Düzenlileştirmenin ortak kalıbı

Bu derse kadar birkaç farklı düzenlileştirme (regularization) görülmüştür. İlk olarak düzenlileştirme terimleri doğrudan kayıp fonksiyonuna ekleniyordu (L1 ve L2 düzenlileştirme). Dropout da bir düzenlileştirmedir. Genel olarak ağırlıklar eğitim dışında bir yöntemle bir yöne doğru kaydırılıyor, örneğin daha küçük değerler ya da daha az yayılım elde edilmeye çalışılıyorsa buna düzenlileştirme denebilir. Normalizasyon da genel olarak bir düzenlileştirme sayılır.

Slayttaki ortak kalıp (ekrandan, 01:40:00):

- **Eğitim:** Bir tür rastgelelik eklenir: $y = f_W(x, z)$.
- **Test:** Rastgeleliğin ortalaması alınır (bazen yaklaşık olarak):

$$y = f(x) = E_z[f(x, z)] = \int p(z) f(x, z)\, dz$$

Dropout bunun örneğidir: eğitimde düğümler belirli bir olasılıkla atılır, testte aynı olasılıkla çarpılarak bu rastgelelik bir anlamda yok edilir.

## 9. Veri Çoğaltma

Bir başka düzenlileştirme veri çoğaltmadır (data augmentation). Veri rastgelelikle biraz değiştirilerek çoğaltılır. Örneğin bir kedi görüntüsünün dönüştürülmüş hâli de veri kümesine konur. Böylece veri kümesi büyür ve kedinin farklı sürümleri bulunduğu için model bunların hepsini öğrenir, daha gürbüz (robust) hâle gelir. Genel ilke şudur: eğitim sırasında gürültü eklenirse model o gürültüyle baş etmeyi öğrenir.

Çoğaltma yöntemleri hayal gücüne kalmıştır:

- Yatay çevirme (flip).
- Rastgele kırpma ve ölçekleme: görüntünün rastgele bölümleri alınır, her bölüm ayrı bir görüntüymüş gibi eğitime konur.
- Renk değişimleri: kontrast ve parlaklık rastgele değiştirilir.
- Görüntünün rastgele bir kısmını kapatma (cutout): küçük veri kümelerinde çok iyi çalışır, büyük veri kümelerinde pek kullanılmaz.

### 9.1 ResNet'te rastgele kırpma ve test zamanı çoğaltma

Test zamanında eğitimdeki rastgeleliğe karşılık bir şey yapmak gerekir. ResNet'in uygulaması (ekrandan, 01:45:00):

Eğitim (rastgele kırpma ve ölçekler):

- $[256, 480]$ aralığında rastgele bir $L$ seç.
- Eğitim görüntüsünü kısa kenarı $L$ olacak biçimde yeniden boyutlandır.
- Rastgele bir 224×224 yama al.

Test zamanı çoğaltma (sabit bir kırpma kümesinin ortalaması):

- Görüntüyü 5 ölçekte yeniden boyutlandır: {224, 256, 384, 480, 640}.
- Her ölçek için 10 adet 224×224 kırpma kullan: 4 köşe + merkez, ve bunların çevrilmiş hâlleri.

Böylece bir test görüntüsü için $5 \times 10 = 50$ kırpma değerlendirilir. Hepsi test edilir, sonuçların ortalaması alınır ya da oylama yapılır; bu, eğitimdeki rastgeleliğin ortalamasının alınmasıdır.

## 10. Aktarımlı Öğrenme

### 10.1 Filtreler ne öğreniyor

CNN eğitmek için çok veri gerekir. Yeterli veri yoksa ne yapılacağı sorusuna yanıt için başarılı ağların içine bakılmıştır. AlexNet'in ilk katmanında 64 tane 3 kanallı 11×11 filtre vardır (64×3×11×11; ekrandan, 01:50:00). CNN'lerde öğrenilen şey bu filtrelerdir. Filtreler görüntü gibi görselleştirildiğinde, ağın girişe yakın katmanlarındaki filtrelerin noktalar, köşeler ve çeşitli açılardaki çizgiler gibi basit özelliklere karşılık geldiği görülmüştür. Bunlar tek başına pek bir şey ifade etmeyen ama piksel düzeyinde anlam taşıyan desenlerdir. Üst katmanlara çıkıldıkça (örneğin bir fil görüntüsünde) daha karmaşık yapılar öğrenildiği görülür. Yani filtreler alttan yukarı basitten karmaşığa doğru öğrenilir.

Alttaki basit filtreler birçok farklı problemde kullanılabilir; örneğin araba tanırken de önce kenarları bulmak faydalıdır. Bu yüzden önceden eğitilmiş bir modelin alt katmanları sabit tutulur (dondurulur), son katmanlar yeniden başlatılıp eğitilir. Buna aktarımlı öğrenme (transfer learning) denir. Slayttaki şemada alt katmanlar "daha genel", üst katmanlar "daha özel" diye işaretlenmiştir (ekrandan, 01:55:00).

### 10.2 Ne zaman nasıl kullanılır

Slayttaki tablo (ekrandan, 01:55:00) ve hocanın soru işaretli hücreler için açıklaması:

| | Çok benzer veri kümesi | Çok farklı veri kümesi |
|---|---|---|
| Çok az veri | Son katmanda doğrusal sınıflayıcı kullan | Slaytta "?"; hocaya göre bu modeli kullanmak pek mantıklı olmayabilir |
| Oldukça çok veri | Tüm model katmanlarına ince ayar yap | Slaytta "?"; hocaya göre tüm ağ eğitilebilir ya da sıfırdan eğitilebilir |

- Veri az ve problem önceden eğitilmiş modelin problemine benziyorsa yalnız son katmanı değiştirmek yeterlidir.
- Veri çoksa alt katmanlar dondurulmaz; ağ önceden eğitilmiş ağırlıklarla başlatılır, yalnız son katman probleme göre değiştirilir ve bütün ağ eğitilir. Bunun için daha çok veri ve daha güçlü donanım gerekir.
- Problem ve veri kümesi özgün modelinkinden bambaşkaysa ve veri azsa aktarımlı öğrenme pek mantıklı olmayabilir. İki seçenek vardır: daha benzer bir veri kümesinde eğitilmiş bir model bulmak ya da daha çok veri toplamak.
- Yeterince veri varsa tüm ağ yine eğitilebilir ya da aktarımlı öğrenmeden vazgeçilip sıfırdan eğitilebilir.

Sayısal bir ölçüt olarak, eldeki görüntü sayısı bir milyondan azsa benzer bir veri kümesinde eğitilmiş benzer bir modelle aktarımlı öğrenme yapmak mantıklıdır. Bugün model hayvanat bahçeleri (model zoo) vardır; PyTorch'un kendi model hayvanat bahçesi ve önceden eğitilmiş modellerle dolu Hugging Face sitesi bunun örnekleridir. Önceden eğitilmiş model bulmak artık zor değildir. Aktarımlı öğrenmeye bugün ince ayar (fine-tuning) da denmektedir.

## 11. Hiperparametre Seçimi

### 11.1 Önerilen adımlar

Slayttaki adımlar (ekrandan, 02:00:00):

- Adım 1: Başlangıç kaybını kontrol et.
- Adım 2: Küçük bir örneklemde aşırı öğren (overfit).
- Adım 3: Kaybı düşüren bir öğrenme oranı (LR) bul. Önceki adımdaki mimari ile tüm eğitim verisini kullan, küçük bir ağırlık azaltma (weight decay) aç ve kaybı yaklaşık 100 iterasyon içinde belirgin biçimde düşüren bir öğrenme oranı bul. Denenecek iyi öğrenme oranları: 1e-1, 1e-2, 1e-3, 1e-4, 1e-5.

Hoca bunların bilimden çok deneyim, hatta sanat olduğunu vurguladı; veri çok olduğu ve eğitim uzun sürdüğü için bu tür önerilere ihtiyaç vardır.

Sonraki adımlarda hiperparametreler için kaba bir ızgara (grid) tanımlanır: hiperparametrenin geçerli olduğu aralık donanımın gücüne göre 4, 5, 6 ya da 10 gibi eşit parçaya bölünür. Her kombinasyon 1-5 epok gibi kısa bir süre eğitilir ve en iyi hiperparametreler seçilir. Sonra ızgara inceltilir: örneğin bir hiperparametre için 5 ile 6 arası iyi sonuç veriyorsa bu aralık yeniden 10 parçaya (5.1, 5.2, 5.3, …) bölünür ve daha uzun eğitimlerle seçim yapılır.

### 11.2 Kayıp ve doğruluk eğrileri

Bu sırada kayıp ve doğruluk eğrilerine bakılmalıdır. Eğitim kümesinin yanında ondan ayrı bir doğrulama (validation) kümesi tutulur ve eğitim ilerledikçe ikisindeki doğruluk izlenir. Her epokta veri baştan sona bir kez verilir, sonra karıştırılıp yeniden verilir.

- Her iki doğruluk da hâlâ artıyorsa model yakınsamamıştır, eğitime devam etmek gerekir.
- Eğitim doğruluğu artarken doğrulama doğruluğu düşmeye başlıyorsa aşırı öğrenme vardır (ekrandan, 02:05:00). Model veri kümesini ezberlemeye başlamıştır, yeni verilere genelleyemez, aşırı özelleşmiştir. Slayta göre büyük eğitim/doğrulama farkı aşırı öğrenme demektir; düzenlileştirme artırılmalı ya da daha çok veri eklenmelidir.
- Eğitim ve doğrulama eğrileri birbirine çok yakınsa eksik öğrenme (underfitting) olabilir. Daha fazla katman kullanmak ya da eğitimi daha uzun sürdürmek mantıklı olabilir; ileride aradaki fark açılabilir.

Eğitim ve doğrulama arasındaki fark bu yüzden çok bilgi verir. Bu incelemeden sonra hiperparametreler (katman sayısı gibi mimari seçimler de birer hiperparametredir) değiştirilir ve döngü tekrarlanır. Amaç en iyi hiperparametreleri ve en iyi mimariyi bulmaktır.

### 11.3 Rastgele arama ve ızgara araması

Izgara araması anlatılmış olsa da rastgele aramanın (random search) daha iyi sonuç verdiğini gösteren çalışmalar vardır (Bergstra ve Bengio, 2012; ekrandan, 02:10:00). Basitlik için iki hiperparametre olsun; biri önemli, biri önemsiz. Izgara aramasında $3 \times 3 = 9$ kombinasyon denenir; ama bu 9 kombinasyonda önemli parametre yalnız 3 farklı değer alır, her değer üçer kez tekrarlanır. Sonucu asıl etkileyen önemli parametre olduğundan 6 deneme bir anlamda boşa gider. Rastgele aramada ise her denemede önemli parametre farklı bir değer alır. Toplam deneme sayısı yine 9'dur, ama önemli parametrenin 3 yerine 9 farklı değeri denenmiş olur. Bu durum her zaman ortaya çıkmayabilir, ama çıkabileceği için belirli bir aralık seçip bu aralıktan rastgele değerler almak daha mantıklıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:39:07): Sigmoid fonksiyonunun hangi bölgelerinde gradyan küçüktür?

> **Cevap:** Çok büyük pozitif ve çok büyük negatif $x$ değerlerinde fonksiyon 1'e ve 0'a doyar; bu iki uçta gradyan neredeyse sıfırdır. Kayda değer gradyan yalnız $x = 0$ çevresindeki orta bölgededir.

**Soru 2** (ekrandan, 00:30:00): Dropout nasıl olup da iyi bir fikir olabilir?

> **Cevap:** Dropout, parametrelerini paylaşan çok büyük bir model topluluğunu eğitmek gibidir; her ikili maske ayrı bir modeldir. 4096 birimli bir FC katmanında $2^{4096} \approx 10^{1233}$ olası maske vardır. Testte tüm düğümler kullanılıp aktivasyonlar $p$ ile ölçeklenerek bu topluluğun ortalaması yaklaşık olarak alınır.

**Soru 3** (ekrandan, 01:00:00): VGG'de neden daha küçük filtreler (3×3 conv) kullanılır?

> **Cevap:** Üst üste konan 3×3 konvolüsyonlar büyük bir filtreyle aynı alıcı alana ulaşır (üç tanesi 7×7). Aradaki her katman yeni bir doğrusal olmayanlık ekler. Parametre sayısı da azalır: $C$ kanal için tek 7×7 katman $49C^2$, üç 3×3 katman $27C^2$ ağırlık gerektirir.

**Soru 4** (ekrandan, 01:55:00): Aktarımlı öğrenme tablosunda "çok farklı veri kümesi" sütunundaki "?" hücreleri için ne yapılmalıdır?

> **Cevap:** Veri azsa bu modeli kullanmak pek mantıklı olmayabilir; daha benzer bir veri kümesinde eğitilmiş bir model bulunmalı ya da daha çok veri toplanmalıdır. Veri çoksa tüm ağ eğitilebilir ya da sıfırdan eğitim yapılabilir.

## Dersin Toparlaması

Bu derste CNN'lerin eğitimi ve önemli CNN mimarileri ele alındı. Normalizasyon katmanları ve dropout, eğitim ve test arasında tutarlılık gerektiren ek katmanlardır: normalizasyonda eğitimin istatistikleri testte de kullanılır, dropout'ta testte $p$ ile ölçekleme yapılır. Aktivasyon fonksiyonlarında sigmoidin doyma sorunundan ReLU'ya ve onun Leaky ReLU, ELU, GELU, SiLU gibi türevlerine geçildi. ImageNet yarışmasının tarihçesi üzerinden derinliğin başarıya etkisi görüldü. AlexNet'ten VGG'nin düzenli 3×3 tasarımına ve ResNet'in artık bağlantılarla 152 katmana çıkmasına uzanan gelişme incelendi.

Ardından eğitimin pratik ayrıntılarına geçildi: ağırlık başlatmanın katman boyutuyla ölçeklenmesi, eğitimde rastgelelik ekleyip testte ortalama alma kalıbıyla düzenlileştirme, veri çoğaltma ve test zamanı çoğaltma, aktarımlı öğrenme (ince ayar) ve hiperparametre seçimi. Hiperparametre seçiminde eğitim ve doğrulama eğrileri arasındaki farkın aşırı ve eksik öğrenmeyi gösterdiği, rastgele aramanın ızgara aramasından daha verimli olabileceği vurgulandı. Hoca, sonraki derste RNN'lere, ardından dikkat (attention) mekanizması ve Transformer'lara geçileceğini söyledi. Daha sonraki konular nesne tespiti, görüntü bölütleme, ağın iç yapısının görselleştirilmesi, video anlama, öz denetimli öğrenme, üretici modeller (VAE, GAN, otoregresif modeller), 3B görme, görme ve dil ile robot öğrenmesidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
