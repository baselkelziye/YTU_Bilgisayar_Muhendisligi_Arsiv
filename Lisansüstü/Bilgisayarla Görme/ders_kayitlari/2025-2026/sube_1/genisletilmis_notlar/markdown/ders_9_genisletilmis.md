# Ders 9 Genişletilmiş Notu: OCRNet Makale Sunumu: Dinamik Ortamda CNN-GRU ile Karakter Tanıma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Problem: Görme Engelliler için Dinamik Ortamda OCR
- 3. Önceki Çalışmalar
- 4. OCRNet Yöntem Akışı
- 5. Ön İşleme
- 6. CNN ile Öznitelik Çıkarma ve Ayrılabilir Evrişim
- 7. Sıralı İşleme: GAP ve GRU
- 8. Veri Seti ve Donanım
- 9. Sonuçlar ve Ablasyon Çalışması
- 10. Çalışmanın Değerlendirilmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Dönemin konuları önceki derslerde bitirilmişti. Bu son oturum, sunum yapmamış öğrencilerin sunumlarını yapabilmesi için açıldı. Bir öğrenci, optik karakter tanıma (Optical Character Recognition, OCR) üzerine 2025 yılında Scientific Reports dergisinde yayımlanmış "OCRNet: A Robust Deep Learning Framework for Alphanumeric Character Recognition to Assist the Visually Impaired" başlıklı makaleyi anlattı (ekrandan, 00:30:00). Hoca sunum sırasında sorular sordu, makalenin bazı tablolarına birlikte bakıldı ve sonunda çalışma değerlendirildi.

## 2. Problem: Görme Engelliler için Dinamik Ortamda OCR

OCR, dışarıda bir tabelada, bir ekranda ya da bir kâğıtta gördüğümüz yazıları otomatik olarak algılayıp metne çeviren sistemlerin genel adıdır. Bunların farklı dil modelleriyle geliştirilmiş biçimleri de vardır.

Makalenin hedefi, görme engelli kişilerin sokakta yürürken ya da günlük hayatın herhangi bir anında, okumak istedikleri bir yere cihazı tuttuklarında orada ne yazdığını sesli olarak söyleyen bir sistemdir. Görüntü tanındıktan sonra çıkan metin Raspberry Pi üzerinde işlenir ve hoparlör aracılığıyla kullanıcıya sesli olarak aktarılır.

Bilgisayarda görünen metinler ya da düzenli belgeler için çok iyi çalışan OCR sistemleri vardır. Ancak bunlar dinamik ortamda aynı başarıyı gösteremeyebilir. Gerçek hayatta karşılaşılan sorunlar şunlardır:

- Işık değişimleri ve gölgeler,
- gürültü,
- ince yazılmış ya da birbirine karışmış harfler.

Makale, bu koşullarda da etkili çalışan ve gerçek zamanlı bir yardımcı sistem olarak bir uç cihaza (edge device) yerleştirilebilen bir model arar. Sunucuya göre ilk dönem sistemler Google'ın Tesseract modelleri ve daha basit algoritmik yöntemlerle kurulmuştu ve çok gelişmiş değildi; günümüz sistemleri CNN, RNN, Vision Transformer ve metin transformer'ları kullandıkları için çok daha başarılıdır. OCRNet, CNN ile GRU'yu hibrit biçimde birleştiren derin öğrenme tabanlı bir modeldir.

## 3. Önceki Çalışmalar

Makaledeki Tablo 1, OCR için önceki çalışmaları özetler (ekrandan, 00:10:00):

| Yıl | Algoritma | Sınıflar | Doğruluk (%) | Veri seti |
|---|---|---|---|---|
| 2022 | Improved ResNet based separable convolution | 10 rakam + Yi dili rakamları | 99.82 (MNIST), 98.79 (YHDD) | MNIST, YHDD |
| 2022 | SE-ResNeXt | Bangla el yazısı birleşik karakterler (50 temel, 24 birleşik, 10 rakam) | 99.82 | Bangla Lekha-Isolated 2 |
| 2022 | CNN | Alfanümerik karakterler | 81.4 | ICDAR |
| 2023 | Hybrid CNN-SVM | Büyük harf (A-Z) + rakamlar | 98.45 | Özel veri seti |
| 2023 | Self-Organised operational Neural Network | 47 Chakma karakteri | 99.84 | Ethnic data |
| 2023 | Vanilla CNN, AlexNet, ResNet, VGG-16, DenseNet | 36 etiket (harf ve rakam) + 5000+ kelime görüntüsü | 95.63, 97.50, 98.16, 97.83, 97.91 | Chars 74K ve IIIT 5K-word |
| 2024 | Deep CNN | Tamil 156 sınıf, İngilizce 26 sınıf | 65, 85 | MNIST, - |
| 2025 | Custom CNN (3 Conv + Dense + Softmax) | Büyük harf (A-Z) | 98.42 | MNIST, EMNIST |
| 2025 | DenseNet121 | Büyük harf, küçük harf ve rakamlar | 94.16 | - |

Sunucu, bu yöntemlerin hangi test koşullarından geçtiğinin bilinmediğini, OCRNet için önemli olanın dinamik koşullarda çalışabilmesi olduğunu söyledi. Tablodaki veri setlerinin birbirinden farklı olması, ileride hocanın da dikkat çektiği bir noktadır (Bölüm 9.3).

## 4. OCRNet Yöntem Akışı

Önerilen sistemin akışı şöyledir:

```text
Girdi görüntüsü
  -> Ön işleme (ikilileştirme, genişletme, aşındırma, normalizasyon)
  -> CNN ile öznitelik çıkarma (6 evrişim bloğu)
  -> Öznitelik vektörü (global ortalama havuzlama)
  -> GRU katmanları (sıralı işleme)
  -> Tam bağlı katman ve çıktı katmanı (sınıflandırma)
  -> Metin
  -> Raspberry Pi üzerinde metinden sese dönüştürme ve hoparlör
```

Önceden eğitilmiş, ağırlıkları ve bias değerleri belirlenmiş model görüntüyü alır, karakterleri tahmin eder ve metin olarak verir. Sunumda gösterilen mimari şemada bölümler "input layer, feature extraction, sequential processing, classification" olarak adlandırılıyordu. Hoca, şemadaki öznitelik çıkarma kısmının alt bloklarını yakınlaştırarak sordu; sunucu her blokta evrişim, batch normalization, max pooling ve dropout bulunduğunu ve max pooling çıktılarının boyutunun bloklar ilerledikçe küçüldüğünü anlattı. <!-- BELİRSİZ: Mimari şema ve blok ayrıntıları (filtre sayıları, çekirdek boyutları) karelerde görülmedi. -->

## 5. Ön İşleme

Ekrandan alınan görüntüde arka plan ile metin arasındaki piksel farklarından yararlanılarak arka plan çıkarılır ve yalnız metin bırakılır. Ardından şu işlemler uygulanır.

### 5.1 İkilileştirme (binarization)

Her piksel bir eşikle karşılaştırılır. Eşiği geçen piksel 1, geçmeyen 0 değerini alır. 1 değeri harfin temelini oluşturan bir pikseli, 0 ise arka planı gösterir; böylece arka plan atılır. Eşik sabit değildir: sistem her görüntü için eşiği otomatik olarak belirler. Sunucunun anlatımına göre olası her eşik denenir, eşiğin iki yanında kalan pikseller arasındaki fark hesaplanır ve en uygun eşik seçilir. <!-- BELİRSİZ: Eşik formülü karelerde görülmedi; sunucu hem "en yüksek" hem "argmin" ifadesini kullandı. -->

> **Ek bilgi (derste anlatılmadı):** Görüntüye göre otomatik eşik seçmenin en bilinen yolu Otsu yöntemidir. Otsu, olası her eşik için pikselleri ön plan ve arka plan diye ikiye ayırır ve iki sınıf arasındaki varyansı en büyük yapan (eşdeğer olarak sınıf içi varyansı en küçük yapan) eşiği seçer. Bu yüzden aynı yöntem "argmax" ya da "argmin" biçiminde yazılabilir. Makalenin büyük olasılıkla bu türden bir yöntem kullandığı düşünülebilir.

### 5.2 Genişletme ve aşındırma (dilation, erosion)

Harfler arasındaki bağlantılar çok zayıf olabilir ya da çizgiler çok incelip silinmiş olabilir. Genişletme bu inceleri kalınlaştırır ve kopan yerleri tamamlar. Aşındırma ise arka planda kalan gereksiz küçük gürültüleri temizler. Sunucu bunların maksimum ve minimum işlemleriyle yapıldığını söyledi.

> **Ek bilgi (derste anlatılmadı):** İkili ya da gri seviyeli morfolojide genişletme, yapı elemanının kapsadığı komşulukta maksimum almaya; aşındırma ise minimum almaya karşılık gelir. Genişletme beyaz bölgeleri büyütür, aşındırma küçültür; bu ikisi art arda uygulanarak açma (opening) ve kapama (closing) işlemleri elde edilir.

### 5.3 Normalizasyon

Son olarak piksel değerleri normalize edilir. Sunumda makaledeki bir şekil üzerinden aynı örnek görüntünün özgün, ikilileştirilmiş, genişletilmiş, aşındırılmış ve normalize edilmiş halleri sırayla gösterildi.

## 6. CNN ile Öznitelik Çıkarma ve Ayrılabilir Evrişim

### 6.1 Evrişim blokları

CNN kısmında her konum için ağırlık ve bias değerleriyle evrişim uygulanır, ardından aktivasyon fonksiyonundan geçirilir. Havuzlama (pooling) görüntüyü küçültür ve işlemi hızlandırır; uygun pikseller korunarak daha verimli bir temsil elde edilir. Her giriş kanalı için ayrı filtreler vardır.

Makaleye göre blok 1-4 düşük ve orta seviye uzamsal öznitelikleri (kenarlar, temel şekiller), blok 5 ve 6 ise daha soyut, üst seviye örüntüleri yakalar (ekrandan, 00:15:00). Deneyler, model performansının dördüncü bloktan sonra yaklaşık %92-93 doğrulukta doyuma ulaştığını gösterdi. Hem doğruluğu hem hesap verimliliğini artırmak için blok 5 ve 6 derinlemesine ayrılabilir evrişimle (depthwise separable convolution) kuruldu.

### 6.2 Derinlemesine ayrılabilir evrişim

Ayrılabilir evrişim, standart evrişimi iki işleme ayırır (ekrandan, 00:15:00).

Derinlemesine evrişim (depthwise convolution), her giriş kanalına tek bir $D_k \times D_k$ filtre uygular:

$$F_{dw}(x,y,c) = \sum_{j=0}^{D_k-1}\sum_{k=0}^{D_k-1} I(x+j,\,y+k,\,c)\cdot w_{dw}(j,k,c)$$

Burada her kanal $c$ yalnız kendi filtresiyle işlenir; kanallar arasında karışma olmaz.

Noktasal evrişim (pointwise convolution), $1\times 1$ filtrelerle tüm kanalların çıktısını birleştirir:

$$F_{pw}(x,y,c_{out}) = \sum_{c=1}^{c_{in}} F_{dw}(x,y,c)\cdot w_{pw}(c,c_{out}) + b_{pw}(c_{out})$$

Bu ayrıştırma, hesap maliyetini standart evrişimdeki $D_k^2\cdot c_{in}\cdot c_{out}$ değerinden ayrılabilir evrişimdeki $D_k^2\cdot c_{in} + c_{in}\cdot c_{out}$ değerine indirir. Böylece parametre ve işlem sayısı ciddi biçimde azalır, çıkarım hızlanır ve model uç cihazlara uygun hale gelir; öğrenme kapasitesinden de önemli bir şey kaybedilmez.

## 7. Sıralı İşleme: GAP ve GRU

### 7.1 Global ortalama havuzlama

Uzamsal boyutu daha da azaltmak ve önemli öznitelikleri korumak için global ortalama havuzlama (Global Average Pooling, GAP) uygulanır (ekrandan, 00:15:00). $M\times N$ boyutlu ve $C$ kanallı bir öznitelik haritası $F(x,y,c)$ için GAP, her kanalın uzamsal haritadaki bütün piksellerinin ortalamasını alır ve $1\times 1\times C$ boyutlu sıkışık bir öznitelik vektörü üretir:

$$G(c) = \frac{1}{M\times N}\sum_{x=1}^{M}\sum_{y=1}^{N}F(x,y,c)$$

Bu vektör sıralı örüntüleri ve zamansal bağımlılıkları modellemek için GRU'ya verilir.

### 7.2 GRU katmanları

GRU (Gated Recurrent Unit) iki kapı kullanır: sıfırlama kapısı (reset gate) ve güncelleme kapısı (update gate). Bunlarla birlikte tanh fonksiyonuyla hesaplanan bir aday gizli durum ve çıktı gizli durumu vardır. GRU katmanlarından çıkan değerler tam bağlı katmanda işlenir ve çıktı katmanında karakter sınıfı tahmin edilir. <!-- BELİRSİZ: Makaledeki GRU denklemleri karelerde görülmedi. -->

> **Ek bilgi (derste anlatılmadı):** Standart GRU'da güncelleme kapısı $z_t = \sigma(W_z x_t + U_z h_{t-1})$, sıfırlama kapısı $r_t = \sigma(W_r x_t + U_r h_{t-1})$, aday durum $\tilde h_t = \tanh(W x_t + U(r_t \odot h_{t-1}))$ ve yeni durum $h_t = (1-z_t)\odot h_{t-1} + z_t \odot \tilde h_t$ olarak yazılır (bias terimleri atlandı). Sıfırlama kapısı geçmişin ne kadarının unutulacağını, güncelleme kapısı yeni bilginin ne kadar alınacağını belirler. LSTM'e göre daha az parametre kullanır.

## 8. Veri Seti ve Donanım

### 8.1 Veri seti

Model 62 alfanümerik karakter sınıfı üzerinde eğitildi: 10 rakam, 26 büyük harf ve 26 küçük harf ($10+26+26=62$). Ağ 43 katmanlıdır. Görüntüler çok sayıda farklı yazı tipiyle üretilmiş; sunumda örnek olarak Calibri, Times New Roman, Garamond ve Baskerville gibi yazı tipleri gösterildi. Veri, gerçek dünya koşullarına uygun olsun diye farklı aydınlatma ve gölge koşullarını da içerir. <!-- BELİRSİZ: Sunucu yazı tipi sayısını bir yerde 3475, bir yerde "1300'e yakın" olarak söyledi; sınıf başına örnek sayısı (örneğin sıfır rakamı için 1374) karelerde görülmedi. -->

**Soru:** Sistem el yazısında mı, bilgisayarla yazılmış karakterlerde mi çalışıyor? **Cevap:** Sokaktaki levhalarda, market tabelalarında gösterilen yazıları okumak düşüncesiyle geliştirilmiş bir uygulama; el yazısı kapsamda değil.

### 8.2 Donanım

Sistem Raspberry Pi 4 Model B üzerinde çalışır; Raspberry Pi'ye kamera ve hoparlör eklenir.

**Soru:** Bu model nasıl bir donanım istiyor, bir cep telefonunda çalışabilir mi? **Cevap:** Raspberry Pi 4 Model B'nin özelliklerine bakıldı: 2, 4 ve 8 GB RAM'li sürümleri ve dört çekirdekli bir ARM Cortex işlemcisi vardır. Hoca, modern bir cep telefonunun bu iş için yeterli olacağını, modelin çok büyük donanım istemediğini belirtti. Makalede hem OCR hem metinden sese dönüştürme bu küçük cihaz üzerinde yapılacak düzeye getirilmiştir. <!-- BELİRSİZ: İşlemci modeli altyazıda "Cortex A7-A8" olarak geçiyor; Raspberry Pi 4 Model B'nin işlemcisi büyük olasılıkla Cortex-A72'dir. -->

## 9. Sonuçlar ve Ablasyon Çalışması

### 9.1 Genel başarım

Sunucunun aktardığına göre OCRNet genel olarak %95 doğruluk, %94 kesinlik (precision), %95 duyarlılık (recall) ve %96 F1 skoru elde etti. Kesinlik, modelin pozitif dediği örneklerden gerçekten doğru olanların oranıdır. F1 skoru kesinlik ile duyarlılığın harmonik ortalamasıdır: pay kısmında ikisinin çarpımı (iki katı), payda kısmında toplamı bulunur:

$$F1 = \frac{2\cdot P\cdot R}{P+R}$$

> **Ders sonrası not:** $P = 0.94$ ve $R = 0.95$ alınırsa $F1 = \frac{2\cdot 0.94\cdot 0.95}{1.89} \approx 0.945$ çıkar (python ile kontrol edildi). Harmonik ortalama iki değerden büyüğünü geçemeyeceği için bu P ve R ile F1 %96 olamaz. Aktarılan %96 değeri büyük olasılıkla sınıf ya da kat başına hesaplanıp ortalanmış değerlerden gelmektedir.

Eğitim ve doğrulama kayıp (loss) eğrileri ile doğruluk eğrileri de gösterildi. Model yaklaşık 15 milyon parametreye sahiptir; karşılaştırılan modellerden SqueezeNet, DenseNet ve MobileNet daha az parametreli olsa da diğerlerine göre oldukça küçüktür. Eğitim süresi ortalama düzeydedir.

### 9.2 Beş katlı çapraz doğrulama

Makaledeki Tablo 7 beş katlı çapraz doğrulama sonuçlarını sınıf grubuna göre verir (ekrandan, 00:25:00). Karede görülen kısım aşağıdadır; ilk sütun sunucunun aktardığı doğruluk değerleridir. <!-- BELİRSİZ: Tablonun sütun başlıkları karede görünmüyor; ikinci-dördüncü sütunlar büyük olasılıkla diğer başarım ölçütleridir. Büyük harf grubunun 1. ve 2. kat satırları karede yok. -->

| Kat | Sütun 1 | Sütun 2 | Sütun 3 | Sütun 4 |
|---|---|---|---|---|
| Büyük harf, 3 | 0.95 | 0.98 | 0.94 | 0.96 |
| Büyük harf, 4 | 0.94 | 0.97 | 0.93 | 0.95 |
| Büyük harf, 5 | 0.95 | 0.98 | 0.94 | 0.96 |
| **Büyük harf ortalama** | **0.95** | **0.97** | **0.94** | **0.96** |
| Küçük harf, 1 | 0.96 | 0.97 | 0.96 | 0.96 |
| Küçük harf, 2 | 0.95 | 0.97 | 0.95 | 0.95 |
| Küçük harf, 3 | 0.96 | 0.98 | 0.96 | 0.96 |
| Küçük harf, 4 | 0.95 | 0.97 | 0.95 | 0.95 |
| Küçük harf, 5 | 0.96 | 0.98 | 0.96 | 0.96 |
| **Küçük harf ortalama** | **0.96** | **0.97** | **0.96** | **0.96** |
| Rakam, 1 | 0.94 | 0.97 | 0.95 | 0.97 |
| Rakam, 2 | 0.93 | 0.97 | 0.94 | 0.96 |
| Rakam, 3 | 0.94 | 0.98 | 0.95 | 0.97 |
| Rakam, 4 | 0.93 | 0.97 | 0.94 | 0.96 |
| Rakam, 5 | 0.94 | 0.98 | 0.95 | 0.97 |
| **Rakam ortalama** | **0.94** | **0.97** | **0.95** | **0.97** |

Sunucu bu tabloyu şöyle özetledi: büyük harflerde doğruluk %95, küçük harflerde %96, rakamlarda %94. Küçük harf ve rakam satırlarının ortalamaları python ile hesaplandığında (0.956, 0.974, 0.956, 0.956) ve (0.936, 0.974, 0.946, 0.966) çıkar; iki basamağa yuvarlanınca tablodaki ortalamalarla uyuşur.

### 9.3 Önceki yöntemlerle karşılaştırma

Sunucu, OCRNet'in önceki yöntemlere göre daha iyi göründüğünü söyledi.

**Soru:** Bu yöntemlerin hepsi aynı veri seti üzerinde test edilmemiş gibi görünüyor, değil mi? **Cevap:** Evet, veri setleri farklı. Hoca bunu tuhaf buldu; yazarların büyük olasılıkla veri setlerini de vererek yalnızca bir fikir vermek istediğini söyledi. Sunucu ise kendi veri setlerinin oldukça kaliteli olduğunu, çok sayıda yazı tipi farklılığı denendiğini ekledi.

> **Hocanın vurgusu:** Farklı veri setlerinde ölçülen doğruluk değerleri aynı tabloda yan yana konsa da doğrudan karşılaştırılamaz.

### 9.4 Ablasyon çalışması

Hoca, makalenin ablasyon çalışmasında (ablation study) ne yapıldığını sordu. Makalede her evrişim bloğunun OCRNet başarımına katkısı katman katman analiz edilmiş ve sonuçlar Tablo 11'de verilmiştir. Makale metnine göre (ekrandan, 00:30:00):

- Yalnız blok 1-4 kullanıldığında doğrulama doğruluğu dördüncü bloktan sonra yaklaşık %92-93'te doyuma ulaştı; bu bloklar tek başına sınırlı iyileşme sağladı.
- Beşinci ve altıncı evrişim blokları eklenince ağın temsil kapasitesi belirgin biçimde arttı ve daha karmaşık metin öznitelikleri yakalandı. Bu iki blok standart evrişimle kurulduğunda doğruluk %94'e çıktı.
- Bu iki blok derinlemesine ayrılabilir evrişimle değiştirilince doğruluk %95'e çıktı; aynı zamanda modelin parametre sayısı ve çıkarım gecikmesi azaldı.

Sunucu Tablo 11'de doğruluk ve F1 değerleri arttıkça çıkarım süresinin de biraz uzadığını söyledi. Hoca tabloyu şöyle yorumladı: her blok eklendikçe başarımdaki artış gösterilerek yeni katmanın katkısı ortaya konmuş. Bu sonuç, son katmanlarda ayrılabilir evrişim kullanma kararını doğrular; hem başarımı artırır hem hesap verimliliği sağlar, bu da Raspberry Pi gibi uç cihazlara yerleştirme için özellikle uygundur. <!-- BELİRSİZ: Tablo 11'in kendisi karelerde görülmedi; tablo değerleri altyazıda bozuk okunuyor. -->

> **Ek bilgi (derste anlatılmadı):** Ablasyon çalışması, bir modelin bileşenlerini tek tek çıkarıp ya da değiştirip başarımın nasıl değiştiğini ölçerek her bileşenin katkısını gösteren deney türüdür. Bir tasarım kararının (burada ayrılabilir evrişim) gerçekten işe yaradığını göstermenin standart yoludur.

## 10. Çalışmanın Değerlendirilmesi

Sunucu, çalışmanın CNN ile GRU'yu hibrit biçimde birleştirerek %95 doğruluk ve %96 F1 skoruyla görme engelli kişiler için hızlı ve dinamik hayat koşullarına uygun bir ürün ortaya koyduğunu söyleyerek sunumu bitirdi.

Hoca çalışmayı şöyle değerlendirdi: Model yeni ya da çok büyük bir model değildir; onu değerli kılan, Raspberry Pi gibi basit ve ucuz bir makinede çalışabilmesidir. Bir Raspberry Pi ile bir kamera birleştirilerek bir cihaz yapılabilir ve görme engelli bir kişi bununla normal kitapları okuyabilir, yolda tabelaları ve trafik levhalarını okutabilir.

> **Hocanın vurgusu:** Böyle bir çalışmayı yapmak için çok büyük bir donanıma ihtiyaç yoktur. Hedef zaten küçük bir donanımda çalışmak olduğu için geliştirme ve test de küçük donanımda yapılabilir; büyük bir dil modelinin yeni sürümünü geliştirmek gibi büyük yatırım gerektirmez.

Hoca bir adım ötesini de tarif etti: yalnız yazıyı okumak değil, çevreyi algılayıp anlatan, kullanıcının kulağının dibinde bir yardımcı köpek gibi çalışan bir asistan. Örneğin "5 metre sonra ana yola çıkıyoruz", "şu anda kırmızı ışık yanıyor, dur", "önümüzde aşağı inen bir merdiven var", "önümüzde iki düğmeli bir asansör var, elini biraz yukarı götür, basabilirsin" gibi yönlendirmeler yapabilir. Bir öğrenci de metro çıkışlarındaki 1, 2, 3 gibi numaraları ve altlarındaki durak adlarını okuyarak doğru çıkışı tarif eden bir algoritma yapılabileceğini önerdi. Hoca, dünyanın her yerindeki işaret ve yazıları okuyabilmenin görme engelli kişilerin hareket kabiliyetini ve imkânlarını artırdığını söyledi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:18:14): OCRNet el yazısıyla mı, yoksa basılı (bilgisayarla yazılmış) karakterlerle mi çalışıyor?

> **Cevap (derste verildi):** Sokak levhaları ve market tabelaları gibi basılı yazıları okumak için tasarlanmıştır; el yazısı kapsamda değildir.

**Soru 2** (derste sözlü, 00:19:44): Bu sistem nasıl bir donanım istiyor; bir cep telefonunda da çalışabilir mi?

> **Cevap (derste verildi):** Raspberry Pi 4 Model B (2/4/8 GB RAM, dört çekirdekli ARM işlemci) üzerinde çalışıyor; model yaklaşık 15 milyon parametreli ve büyük donanım istemiyor, bu yüzden modern bir cep telefonu da yeterli görüldü.

**Soru 3** (derste sözlü, 00:25:32): Tablodaki önceki yöntemlerin hepsi aynı veri seti üzerinde test edilmiş mi?

> **Cevap (derste verildi):** Hayır, veri setleri farklıdır. Bu yüzden tablodaki doğruluk değerleri doğrudan karşılaştırılamaz; tablo yalnızca bir fikir verir.

**Soru 4** (derste sözlü, 00:27:01): Makalenin ablasyon çalışmasında ne yapılmış?

> **Cevap (derste verildi):** Evrişim blokları tek tek eklenerek her bloğun katkısı ölçülmüş: blok 1-4 ile yaklaşık %92-93, standart evrişimli blok 5-6 ile %94, derinlemesine ayrılabilir evrişimli blok 5-6 ile %95 doğruluk; ayrılabilir evrişim parametre sayısını ve gecikmeyi de azaltmış (ekrandan, 00:30:00).

## Dersin Toparlaması

Bu son oturumda bir öğrencinin sunduğu OCRNet makalesi üzerinden derste görülen birçok konu bir arada uygulanmış oldu: eşikleme ile ikilileştirme, genişletme ve aşındırma gibi morfolojik işlemler, normalizasyon, CNN ile öznitelik çıkarma, derinlemesine ayrılabilir evrişimle hesap maliyetinin $D_k^2 c_{in} c_{out}$ düzeyinden $D_k^2 c_{in} + c_{in} c_{out}$ düzeyine indirilmesi, global ortalama havuzlama ve sıralı bilgiyi işleyen GRU. Sonuçlar kısmında beş katlı çapraz doğrulama ve ablasyon çalışmasının nasıl okunacağı, farklı veri setlerinde ölçülmüş sonuçların neden doğrudan karşılaştırılamayacağı tartışıldı.

Hoca çalışmanın asıl değerinin, görme engelli kişiler için küçük ve ucuz bir donanımda gerçek zamanlı çalışabilmesi olduğunu vurguladı ve bu tür sistemlerin çevreyi bütünüyle algılayıp anlatan yardımcı asistanlara doğru geliştirilebileceğini söyledi. Hoca, derste hedeflenen bütün konuların işlendiğini belirterek dönemi kapattı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
