# Ders 12 Genişletilmiş Notu: Öğrenci Makale Sunumları: ViT Ölçekleme, PoolFormer, Splice, Zoom-In Network, ZeroCap, Atıf Değerlendirme, LAS-AT, TeachAugment ve MAE

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Biçimi
- 2. Görü Dönüştürücülerinin Ölçeklenmesi
- 3. MetaFormer ve PoolFormer
- 4. Anlamsal Görünüm Aktarımı: Splice
- 5. Çok Büyük Görüntülerde Küçük Nesne Sınıflandırması: Zoom-In Network
- 6. Sıfır Atışlı Görüntüden Metin Üretimi: ZeroCap
- 7. Açıklama (Atıf) Yöntemlerinin Değerlendirilmesi
- 8. Öğrenilebilir Saldırı Stratejili Çekişmeli Eğitim: LAS-AT
- 9. Öğretmen Bilgisiyle Veri Artırma: TeachAugment
- 10. Maskelenmiş Otokodlayıcılar: MAE
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Biçimi

Bu ders tamamen öğrenci makale sunumlarına ayrıldı. Dokuz öğrenci, bilgisayarla görme alanında yayımlanmış birer makaleyi (çoğu CVPR gibi güncel konferanslardan) yaklaşık 10-15 dakikalık sunumlarla anlattı. Her sunumdan sonra hoca ve diğer öğrenciler soru sordu. Aşağıda her sunum ayrı bir bölüm olarak, sunulduğu sırayla verilmiştir. Sayısal değerler ve formüller mümkün olduğunca ekrandaki slaytlardan alınmıştır. İki sunum İngilizce yapıldı; bu sunumların altyazısı büyük ölçüde bozuk olduğu için içerikleri ağırlıkla slaytlardan kurulmuştur.

## 2. Görü Dönüştürücülerinin Ölçeklenmesi

İlk sunumda görü dönüştürücülerinin (Vision Transformer, ViT) ölçeklenmesini inceleyen makale anlatıldı. Dikkat (attention) tabanlı yöntemler son yıllarda görüntü tanıma ve nesne tanıma gibi birçok alanda yaygınlaşmış ve derin öğrenme yöntemleriyle yarışacak sonuçlar vermiştir. Makalenin sorusu, ViT'ten daha iyi başarım almak için hangi parametrelerin nasıl değiştirilmesi gerektiğidir.

### 2.1 Ölçekleme eğrileri

Makalede ViT mimarisinin boyutu, eğitimde kullanılan görüntü sayısı ve eğitim süresi değiştirilerek başarım incelenmiştir. Ekrandaki birinci şekil (ekrandan, 00:15:00) üç grafikten oluşur:

- Solda ImageNet ince ayar (fine-tune) hata oranı, sağda ImageNet 10 atışlık (10-shot) hata oranı, yatay eksende hesaplama (TPUv3 çekirdek-gün) vardır. Eğriler 30M, 300M, 1B ve 3B görüntülük veri boyutları ve s/28'den G/14'e kadar farklı model boyutları için çizilmiştir.
- Sağ küçük grafikler hatanın model boyutuna (GFLOPs) ve veri kümesi boyutuna göre değişimini gösterir.
- Eğrilere oturtulan formüller:

$$E_{\text{ince ayar}} = 0.09 + 0.26\,(C + 0.01)^{-0.35}$$

$$E_{\text{10 atış}} = 0.12 + 0.63\,(C + 0.52)^{-0.32}$$

Burada $C$ hesaplamadır. 10 atışlık değerlendirme, her sınıftan yalnız 10 görüntüyle yapılan değerlendirmedir. Sunucu, hata oranının giderek sıfıra yaklaştığını ama hiçbir zaman sıfır olmadığını, daha büyük veriyle denendiğinde bile sıfıra inmediğini vurguladı. Bu davranış makalede "çifte doygunluk" (double saturating) güç yasası olarak adlandırılır: çok küçük hesaplamada da çok büyük hesaplamada da eğri doygunluğa gider.

> **Ek bilgi (derste anlatılmadı):** Formüldeki sabit terim (0,09 ve 0,12) hatanın inebileceği tabanı gösterir; $C$ çok büyüdüğünde ikinci terim sıfıra gider ve hata bu değere yaklaşır.

> **Ders sonrası not:** Sunucu, şekildeki "Pareto sınırı"nı 80-20 kuralı olarak açıkladı. Makaledeki Pareto sınırı büyük olasılıkla belirli bir hesaplama bütçesinde ulaşılabilen en düşük hatayı veren modellerin oluşturduğu sınırdır (siyah kesikli eğri); "olayların %80'inin nedenlerin %20'sinden kaynaklandığı" ilkesi farklı bir kavramdır.

### 2.2 Büyük modellerin verimliliği

İkinci şekilde toplam görüntü sayısına göre hata oranları verilmiştir. Üç ayrı grafik farklı ince ayar düzenlerine karşılık gelir. 10 sınıflık testlerde küçük model (Ti/16) ile büyük model arasında aynı hata oranına ulaşmak için gereken görüntü sayısında yaklaşık 100 katlık fark vardır; ince ayardan sonra bu fark azalır. Sonuç: yeterli miktarda görüntü varsa büyük modeller tercih edilmelidir, çünkü örnek başına daha verimli öğrenirler. En büyük model ViT-G/14 ile ImageNet'te sınıf başına 10 örnekle %84,86 doğruluk elde edilmiştir.

### 2.3 Modelde kullanılan iyileştirmeler

Ekrandaki listeye göre üç iyileştirme incelendi (ekrandan, 00:20:00):

- Ağırlıkların azaltılması (weight decay): JFT-300M veri kümesiyle eğitilen modelde MLP başı (head) ve gövde (ViT'in geri kalanı) için ağırlık azaltma ayrı ayrı denenmiş, uygun ağırlık azaltma ile daha iyi sonuç alınmıştır. Ağırlık azaltma aşırı öğrenmeyi önleyen ve modelin karmaşıklığını azaltan bir düzenlileştirmedir.
- Bellek tasarrufu: ViT'te son sonucu üretmek için ek bir sınıf belirteci (class token) vardır ve bu TPU donanımında %50'ye varan ek yüke yol açar. Bunun yerine küresel ortalama havuzlama (global average pooling) ve çok başlı dikkat havuzlama (multihead attention pooling) denenmiş, ikincisinin daha verimli olduğu görülmüştür.
- Bellek optimizasyonu: model yaklaşık 2 milyar parametrelidir. Adam optimize edicisi her parametre için iki ek değer (momentum ve kare gradyanlar) sakladığı için belleği yaklaşık iki kat artırır. Momentum tarafında yapılan değişiklikle ve doğal dil işlemede kullanılan Adafactor türü bir optimize ediciyle bellek yükü azaltılmıştır. <!-- BELİRSİZ: momentum için yapılan değişikliğin adı ve "1,5 kat" azalma ifadesi altyazıda bozuk. -->

JFT-300M ve JFT-3B veri kümeleri karşılaştırıldığında veri ölçeklendiğinde yaklaşık %1 kazanç sağlanmıştır. Öğrenme oranı çizelgesi (learning rate schedule), eğitim boyunca öğrenme oranının nasıl değiştiğini belirler; makalede çizelge ile eğitim süresi ve model boyutu arasındaki ilişki doğrulama skoru üzerinden incelenmiştir. <!-- BELİRSİZ: hangi çizelgenin daha iyi olduğu altyazıda net değil. -->

Model boyutları tablosunda ad, genişlik, derinlik, MLP boyutu, başlık sayısı ve GFLOPs sütunları vardır; en iyi sonuçlar G/14 ve g/14 modellerinden alınmıştır.

> **Ders sonrası not:** Sunucu GFLOPs değerini "mikroişlemcilerin hız performansı" olarak açıkladı; GFLOPs burada modelin bir ileri geçişteki hesaplama maliyetini (milyar kayan nokta işlemi) gösterir.

### 2.4 Karşılaştırma

Sunucu sonuçları ViT kullanan üç tıbbi görüntü çalışmasıyla karşılaştırdı (ekrandan, 00:25:00): meme ultrason görüntülerinin sınıflandırılması (yaklaşık %86,7), dijital kraniokaudal mamografi görüntüleriyle Inception-V3 ve ViT (yaklaşık %76) ve histopatolojik görüntülerde Fourier ViT (yaklaşık %87). Sunucu ayrıca bir trafik ışığı görüntüsüne aşınma (erosion) ve genişletme (dilation) uyguladığı bir örnek ile Keras'ta bir ViT mimarisi gösterdi.

## 3. MetaFormer ve PoolFormer

İkinci sunum İngilizce yapıldı ve "MetaFormer Is Actually What You Need for Vision" (CVPR 2022) makalesini anlattı.

### 3.1 Transformer'lara giriş

Sunum "Attention Is All You Need" makalesiyle başladı (ekrandan, 00:30:00): Transformer'lar birçok doğal dil işleme görevinde en iyi sonuçları vermiştir; ChatGPT ve DALL-E 2 gibi modeller Transformer tabanlıdır. Kodlayıcı-kod çözücü yapısında öz-dikkat (self-attention) girdinin belirteçleri arasındaki ilişkiyi, çapraz dikkat ise kodlanmış ve kod çözülen belirteçler arasındaki ilişkiyi hesaplar. Bilgisayarla görmede görüntü yamalara bölünüp belirteç gibi işlenir.

Yaygın kanı başarının dikkat bloğundan geldiğiydi. Ancak dikkat bloğunu tamamen MLP'lerle değiştiren modeller de neredeyse aynı başarımı vermiş, sonra belirteç karıştırmayı Fourier dönüşümüyle yapan bir çalışma da iyi sonuç almıştır. MetaFormer makalesi buradan "başarının sırrı nedir?" sorusunu sorar.

### 3.2 MetaFormer genel mimarisi ve PoolFormer

Ekrandaki şekle göre (ekrandan, 00:35:00) dört blok yan yana gösterilir. Hepsinde ortak yapı aşağıdan yukarıya şöyledir:

```text
Girdi gömme (Input Emb.)
  -> Norm -> Belirteç karıştırıcı -> (+ artık bağlantı)
  -> Norm -> Kanal MLP'si          -> (+ artık bağlantı)
```

| Model | Belirteç karıştırıcı |
|---|---|
| MetaFormer (genel mimari) | Herhangi bir karıştırıcı |
| Transformer (ör. DeiT) | Dikkat (attention) |
| MLP benzeri model (ör. ResMLP) | Uzamsal MLP |
| PoolFormer | Havuzlama (pooling) |

Slayttaki açıklamalar:

- Belirteç karıştırıcı olarak havuzlama kullanılır. Bu işlecin öğrenilebilir parametresi yoktur; her belirteç komşu belirteçlerin özniteliklerini ortalama olarak toplar.
- Girdi görüntüsünün yama gömmeleri PoolFormer bloğuna verilir.
- İki tür model tasarlanmıştır: dört aşamaya karşılık gelen gömme boyutları 64, 128, 320, 512 olan küçük modeller ve 96, 192, 384, 768 olan orta boy modeller.

Sunucuya göre PoolFormer dört aşamalı bloklardan oluşur. $L$ blok sayısıdır; örneğin 24 bloklu bir modelde ilk dört blok birinci aşamada uygulanır. Her aşamada havuzlama katmanlarından sonra uzamsal boyut küçülür ve son aşamanın çıktısı sınıflandırıcıya verilir.

### 3.3 Deneyler ve sonuç

Birinci deney ImageNet sınıflandırmasıdır (A100 GPU'larla eğitim). İkinci deney COCO nesne tespitidir: ResNet ve PoolFormer omurga olarak karşılaştırılmış, PoolFormer daha iyi sonuç vermiştir. AP, tespit kutularının ortalama kesinliğidir (average precision). Üçüncü deney ADE20K semantik bölütlemedir: örneğin caddede yürüyen bir insanın görüntüsü gökyüzü, cadde ve insan bölgelerine ayrılır. Burada da PoolFormer daha az parametreyle daha iyi sonuç vermiştir.

Sonuç: basit bir havuzlama karıştırıcısına rağmen PoolFormer, CNN'ler ve diğer MetaFormer türü modellerle rekabet edebilir. Görü dönüştürücülerinin başarısının sırrı öz-dikkat bloğu değil, belirteç karıştırıcı, normalleştirme ve MLP bloklarından oluşan genel mimaridir. Sunucu sonunda Colab'de PoolFormer ile örnek görüntüler (kedi, yılan) üzerinde bir tahmin demosu çalıştırdı (ekrandan, 00:40:00).

## 4. Anlamsal Görünüm Aktarımı: Splice

Üçüncü sunum anlamsal görünüm aktarımı için ViT özniteliklerini kullanan çalışmayı anlattı.

> **Ek bilgi (derste anlatılmadı):** Makale büyük olasılıkla Tumanyan ve arkadaşlarının "Splicing ViT Features for Semantic Appearance Transfer" başlıklı çalışmasıdır (CVPR 2022).

### 4.1 Amaç ve veri

Model iki görsel alır: bir görselin görünümünü (renk, doku) diğer görselin yapısına aktarmayı hedefler. Örneğin bir hayvan görselinin yapısı korunurken başka bir görselin görünümüyle boyanır. Üç veri kümesi kullanılmıştır: hayvan yüzlerinden oluşan Animal Faces HQ, Flickr'dan toplanmış dağ görüntüleri ve araştırmacıların doğadan topladığı 25 görsel çiftinden oluşan Wild Pairs. Çiftler anlamsal olarak birbiriyle ilgili görsellerden seçilmiştir, çünkü amaç ilgili görseller arasında aktarım yapmaktır.

### 4.2 Model

Transformer (kodlayıcı-kod çözücü) mimarisi önce doğal dil işlemede öne çıkmış, son zamanlarda bilgisayarla görmede de etkinleşmiştir. ViT'teki öz-dikkat mekanizması görselin önemli bölgelerinin öne çıkarılmasını sağlar. Bu çalışmada önceden eğitilmiş DINO-ViT modeli kullanılır. Eğitim bir veri kümesi yerine tek bir görsel çifti üzerinde yapılır; veri sayısı veri artırma yöntemleriyle çoğaltılır.

- Görünüm bilgisi için görselin rengini ve dokusunu temsil eden CLS belirteci kullanılır.
- Yapı bilgisi için görselden çıkarılan anahtar (key) değerleri arasındaki öz-benzerlik (self-similarity) hesaplanır.

CLS belirtecinin neyi temsil ettiğini görmek için öznitelik tersine çevirme (feature inversion) yapılmıştır: CLS belirtecinden orijinal görsel yeniden üretilmeye çalışılır. Sığ katmanlarda renk ve doku, derin katmanlarda şekil bilgisi de görülür. Farklı denemelerde farklı yapılar çıkması, görünüm bilgisinin farklı yapılara uygulanabileceğini gösterir. Öz-benzerlik değerlerine temel bileşen analizi (PCA) ile boyut indirgeme uygulandığında bölütlemeye benzeyen bir görüntü elde edilir; modelin korumaya çalıştığı yapı budur.

### 4.3 Kayıp fonksiyonları ve ablasyon

Ekrandaki kayıp (ekrandan, 00:50:00):

$$L_{splice} = L_{app} + \alpha L_{structure} + \beta L_{id}$$

- $L_{app}$ görünüm hatalarını ölçer: çıktı görseli ile hedef görünüm görselinin CLS belirteçleri arasındaki ortalama kare hata, $L_{app}(CLS_t, CLS_o)$.
- $L_{structure}$ yapı hatalarını ölçer: kaynak yapı görseli ile çıktının öz-benzerlik değerleri arasındaki ortalama kare hata, $L_{structure}(\text{Self-Sim}_s, \text{Self-Sim}_o)$.
- $L_{id}$ düzenlileştirme görevi görür; modelin daha kaliteli ve gerçekçi çıktı üretmesini sağlar.

Şemada üreteç $G_\theta$ yapı görselini alıp çıktıyı üretir; hedef görünüm görseli, yapı görseli ve çıktı önceden eğitilmiş DINO-ViT'ten geçirilerek kayıplar hesaplanır.

Ablasyonda her kayıp sırayla çıkarılmıştır: görünüm kaybı çıkarılınca çıktı yapı görseliyle neredeyse aynı kalır; yapı kaybı çıkarılınca görünüm aktarılır ama yapı bozulur (meyvenin kenarları gibi); özdeşlik kaybı çıkarılınca gölgelendirme ve kenarlar daha az doğal olur.

### 4.4 Karşılaştırma ve sınırlar

Doğrudan karşılaştırılabilecek bir yöntem yoktur, ama benzer çalışmalar vardır: GAN ile eğitilmiş Swapping Autoencoder (doku ve yapıyı gerçekçi biçimde değiştirmeye odaklanır), bir stil aktarımı yöntemi olan STROTSS ve özellikle renk aktarımı yapan WCT2. Swapping Autoencoder kaliteli görseller üretir ama görünümü aktaramadığı örnekler vardır (bulut yerine kar benzeri görünüm). STROTSS boyamada taşmalar yapar (kedinin içine çimen karışması). WCT2 bazen bölgeyi tümüyle yanlış boyar (kedinin çimen gibi boyanması). Splice çıktıları ayrıntılı ve uygun biçimde aktarılmıştır.

Nicel bir metrik olmadığından Amazon Mechanical Turk üzerinde kullanıcılara iki çıktı gösterilip hangisinin daha doğru birleştirildiği sorulmuş, Splice daha çok oy almıştır. Ayrıca Mask R-CNN ile bölütleme haritaları çıkarılıp IoU değerleri hesaplanmıştır: Splice, Swapping Autoencoder ve STROTSS'un önünde, WCT2'nin gerisindedir. Araştırmacılar bunu doğal karşılar, çünkü WCT2 yapı değiştirmeyi değil yalnız renk aktarımını hedefler.

Sınırlar: görseller hem anlamsal olarak ilgili hem de gerçekçi olmalıdır. Örneğin kedinin başındaki halka bölgesine hangi görünümün aktarılacağını model bilememiştir; görseller benzer ama ilgisizse sonuçlar iyi olmayabilir. Sunucu demo olarak eğitimi canlı başlattı; eğitim ilerledikçe çıktının iyileştiği görüldü.

## 5. Çok Büyük Görüntülerde Küçük Nesne Sınıflandırması: Zoom-In Network

Dördüncü sunum "Efficient Classification of Very Large Images with Tiny Objects" makalesini anlattı (ekrandan, 01:10:00).

### 5.1 Problem

CNN mimarileri, nesnenin görüntünün büyük bir kısmını kapladığı durumlar için tasarlanmıştır. Uydu görüntüleri, patolojik görüntüler ve trafik işareti tespiti gibi alanlarda ise nesne çok küçüktür. İki sorun vardır:

- Bellek: CNN'lerde genelde 512x512 piksel gibi küçük girdiler kullanılır; patolojik görüntüler ise 45.000'den 217.000 piksele kadar boyutlara sahiptir ve tamamını işleyebilecek GPU belleği yoktur.
- Gürültü: görüntünün büyük kısmı sınıflandırma için anlamsızdır, bu da genelleme yeteneğini ve başarıyı düşürür.

> **Ders sonrası not:** Altyazıda tipik CNN girdi boyutu "216x216" olarak geçiyor; yaygın değer büyük olasılıkla 224x224'tür.

### 5.2 Mevcut yöntemler

- Görüntüyü parçalara bölüp farklı CNN'lere verme ve sonuçları birleştirme.
- Gradyan kontrol noktası (gradient checkpointing): bellekten tasarruf için bazı ara değerleri yeniden hesaplama.
- Dikkat örneklemesi (attention sampling): sınıflandırmayı etkileyen bölgeyi bulur. Yumuşak dikkatte bölge bulunduktan sonra görüntünün geri kalanı bulanıklaştırılır; sert dikkatte önemli bölge doğrudan kesilip kullanılır.
- Yamalama (patching): büyük görüntü parçalara ayrılıp tek tek CNN'e verilir; özellikle bölütlemede kullanılır.
- Ölçekleme: görüntü küçültülüp sınıflandırılır. Bu yöntemlerde ya maliyet çok yüksek olur ya da çözünürlükten büyük fedakârlık yapılır.

Trafik işareti örneğinde görüntü ölçeklenip işaret kesilirse elde edilen küçük parçadan tanıma yapılamaz; ama bakılacak yer bilinip yüksek çözünürlüklü görüntüden kesilirse CNN sınıfı kolayca bulabilir.

### 5.3 Dikkat örneklemesinin çalışması

Ekrandaki şemaya göre (ekrandan, 01:15:00):

```text
Orijinal görüntü -> ölçeklenmiş görüntü
  -> her (i, j) için CNN ile skor a_ij, normalleştirme: a_ij / sum(a_ij)
  -> skor dağılımı
Orijinal görüntü -> dağılıma göre N yama kesilir
  -> CNN ile öznitelik çıkarımı -> öznitelik vektörleri
  -> ağırlıklarla çarpılıp toplanır -> sınıflandırıcı
```

Seçilen yama sayısı $N$ bir hiper parametredir: arttıkça başarının artması beklenir ama bellek kullanımı da artar. Makaledeki gösterim:

$$\alpha = a_\Theta\big(V(x, s_1)\big)$$

$$\Psi_\Theta(x) = g_\Theta\Big(\sum_c \alpha_c\, f_\Theta\big(T_{s_1}(x, c)\big)\Big)$$

Burada $x$ orijinal görüntü, $V(x, s_1)$ görüntünün $s_1$ oranında ölçeklenmiş hali, $a_\Theta$ ağırlıkları (dikkat skorlarını) çıkaran CNN, $T_{s_1}(x, c)$ görüntüyü $c$ konumunda keserek yama çıkaran fonksiyon, $f_\Theta$ öznitelik çıkarıcı ve $g_\Theta$ sınıflandırıcıdır.

### 5.4 Dikkat mekanizması

Sunucu dikkat skorlarının nasıl üretildiğini de özetledi. Girdiler (yamalar) öğrenilebilir matrislerle çarpılarak sorgu (query), anahtar (key) ve değer (value) elde edilir; bu matrisler başta rastgele başlatılır ve eğitimle öğrenilir. Her girdinin sorgusu diğer girdilerin anahtarlarıyla çarpılarak skorlar bulunur, skorlar normalleştirilir ve değerlerle çarpılıp toplanarak yeni bir temsil elde edilir.

### 5.5 Önerilen yöntem ve sonuçlar

Gigapiksel görüntülerde tek aşamalı dikkat örneklemesi bile bellek açısından ağırdır. Önerilen yöntem iki aşamalı hiyerarşik dikkat örneklemesidir: görüntü önce büyük oranda ölçeklenip kaba bir dikkat haritası çıkarılır, en yüksek skorlu bölge seçilir, sonra bu bölge üzerinde yeniden dikkat örneklemesi yapılır. Böylece küçük bir pencereyi bütün görüntüde gezdirmenin işlem ve bellek yükünden kaçınılır.

Deneyler kolon kanseri, Camelyon (kesilmiş bölümleri), trafik işareti ve uydu görüntüsü veri kümeleri üzerinde yapılmıştır. İki omurga kullanılmıştır. Doğruluk, bellek ve kayan nokta işlemi sayısında Zoom-In Network daha iyidir; yalnız sürede milisaniyeler düzeyinde dezavantajlıdır. Tam Camelyon görüntülerinde de piksel düzeyinde etiket yoksa en başarılı yöntemdir; piksel düzeyinde etiket kullanan model yaklaşık %1 daha doğru ama 5-6 kat daha fazla bellek kullanır. Araştırmacılar böyle bir ağı uçtan uca eğiten ilk çalışma olduklarını belirtir.

## 6. Sıfır Atışlı Görüntüden Metin Üretimi: ZeroCap

Beşinci sunum "ZeroCap: Zero-Shot Image-to-Text Generation for Visual-Semantic Arithmetic" makalesini anlattı (Tel Aviv Üniversitesi, 2022).

### 6.1 Metinden görüntüye ve görüntüden metne

Metinden görüntüye üretimde modele bir açıklama verilir ve ona uygun görsel üretilir. Görüntüden metne üretimde görsel verilir ve model bir açıklama (caption) üretir. ZeroCap görüntüden metne çalışır.

Yenilikleri:

- Eski modeller görüntü ve açıklamaları eşleyerek (matching) açıklama bulur; ZeroCap açıklamayı baştan üretir.
- Bu sayede birçok alanda ek eğitim gerektirmeden sıfır atışlı (zero-shot) çalışır. Eşleme yapan yöntemler yeni veride ince ayar gerektirir ve veri kümesinin boyutuyla sınırlıdır.
- Görsel analoji (visual-semantic arithmetic) problemini çözer.
- Çıkarım zamanında çalıştığını iddia eder; sunucu kendi denemesinde çıkarımın beklediğinden uzun sürdüğünü belirtti.

Önceki görüntü açıklama çalışmaları: RNN'ler, LSTM'ler, CLIP (Contrastive Language-Image Pre-training) ve yarı denetimli yöntemler.

### 6.2 Kullanılan modeller ve yöntem

Yazarlar yeni bir model önermemiş, bir dil modeli ile CLIP'i birleştirmiştir:

- GPT-2: önceki kelimelere bakarak sonraki kelimeyi üreten üretken dil modeli.
- CLIP: görüntüleri ve açıklamalarını karşıtlıklı (contrastive) öğrenmeyle hizalar. Metin bir Transformer ile, görüntü ViT ya da CNN ile kodlanır; iki kodlama hizalanır. Örneğin "bir ... görüntüsü" kalıbındaki boşluk görüntü kodlamasıyla "köpek" olarak tamamlanabilir.

CLIP, GPT-2'nin ürettiği açıklamayı yönlendirir. Örneğin GPT-2 "bir adam görüntüsü" üretirken görselde kartal varsa CLIP kaybı dil modelini görsele uygun kelimeye yönlendirir. Yalnız CLIP de kartalı bulabilirdi; dil modelinin kullanılma nedeni daha özgün ve çeşitli (diverse) cümleler üretmektir.

Ekrandaki adımlar (ekrandan, 01:30:00):

- CLIP yönlendirmesi: girdi görüntüsüyle en ilgili belirteçler bulunur ve dil modelini yönlendirmek için kullanılır (CLIP kaybı, $L_{CLIP}$).
- GPT-2 dil modelleme: Transformer tabanlı GPT-2 açıklayıcı cümleleri üretir.
- Dil özelliklerinin korunması: CLIP yönlendirmesiyle birlikte, üretilen belirteç dağılımının özgün dil modeline yakın kalması için ek bir kayıp terimi ($L_{CE}$) amaç fonksiyonunu düzenlileştirir.

Otoregresif üretimde GPT-2 her yeni kelimeyi hem önceki kelimelere hem CLIP yönlendirmesine bakarak üretir: anlamlılığı dil modeli, görüntüyle ilgiyi CLIP sağlar.

### 6.3 Yetenekler

- Görsel-anlamsal aritmetik: bir kadın görüntüsünün kodlamasına "kral − erkek" eklenince "genç bir kraliçe" çıktısı alınır; tavuktan yumurta çıkarılıp inek eklenince "inek sütü" elde edilir.
- Ayrıntılı açıklama: diğer modeller "yatak odasında bir tuvalet" derken ZeroCap tuvaletin çatıda olduğunu, banyodaki resimlerin portre olduğunu ya da yemeğin uçak yemeği olduğunu söyleyebilir.
- OCR: görseldeki yazıları okuyabilir; dil modeli harfleri anlamlı bir bütüne oturtur.
- Dünya bilgisi: animasyon dizilerini, şehirleri, oyunları tanır.
- Çıkarma: karikatürize uçaktan normal uçak çıkarılınca "karikatür" vurgusu kalır; çok sayıda basket topundan tek top çıkarılınca topluluk bilgisi kalır. Çıkarma simetrik değildir: kaykay yapan kişiden kaykay çıkarmak anlamlı, tersi anlamsız sonuç verir.
- Toplama: koşan adama polis şapkası eklenince "polis memuru", insana hâkim tokmağı eklenince "yargıç" çıkar.
- Çok kipli aritmetik (ekrandan, 01:35:00): kahvaltı görüntüsü + ("gece görüntüsü" − "gündüz görüntüsü") → "gece akşam yemeği sahnesi"; Fransa bayrağı + ("Tokyo görüntüsü" − Japonya bayrağı) → "Paris". Metin ve görüntü aynı gömme uzayında birlikte kullanılabilir.
- Ağırlıklı çok terimli işlemler: her terime katsayı verilerek birden çok görüntü toplanıp çıkarılabilir (örneğin bir ülke liderinden ülkesini çıkarıp başka bir ülke eklemek).

### 6.4 Karşılaştırma ve sınırlar

ZeroCap, CLIP'i önek (prefix) olarak kullanan ClipCap, CLIP'i görsel kodlayıcı olarak kullanan CLIP-VL ve nesne tespitine dayanan VinVL ile karşılaştırılmıştır. Sunucu, yazarların kendilerine en yakın çalışmaları seçip geride kaldıkları yerleri de göstermesini adil buldu. Denetimli (supervised) metriklerde diğer yöntemler öndedir, çünkü ZeroCap denetimli eğitim yapmaz. Çeşitlilik metriklerinde (üretilen açıklamaların özgünlüğü ve sözcük dağarcığı) ve denetimsiz metrikte ZeroCap çok öndedir. <!-- BELİRSİZ: sözcük dağarcığı sayıları altyazıda çelişkili ("8600" ve "120000"); ZeroCap'in dağarcığının diğerlerinden çok büyük olduğu söylendi. -->

Görsel örneklerde ZeroCap şapkanın hangi takıma ait olduğunu, pastanın üzerindeki yazıyı, trafik lambasındaki "Walk" yazısından yaya lambası olduğunu, arka plandaki maçı fark eder; bazen yanlış ama daha çeşitli ifadeler de üretir (caddede yatan ineğin "dinlendiğini" söylemesi gibi).

Sınırlar: sıfır atışlı olduğu ve CLIP kullandığı için CLIP'in sınırlarını devralır; önceden eğitilmiş modellere (GPT-2) bağımlıdır; kaynak ve veri az olduğundan denetimli yöntemler bazı metriklerde önde kalır; eğitim verisi batı merkezli olduğu için batı popüler kültürünü daha iyi bilir.

Sunucunun kendi denemelerinde model bazı manzaraları doğru konumlandırdı, bazı yerel doğal oluşumları tanıyamadı; süslü yazı tipindeki yazıların harflerinin çoğunu ve bir "dur" tabelasındaki harfleri okuyabildi.

## 7. Açıklama (Atıf) Yöntemlerinin Değerlendirilmesi

Altıncı sunum, bir görevi çözen model eğitmek yerine eğitilmiş modellerin kararlarını açıklayan yöntemlerin nasıl değerlendirileceğini inceleyen makaleyi anlattı.

> **Ek bilgi (derste anlatılmadı):** Makale büyük olasılıkla Rao, Böhle ve Schiele'nin "Towards Better Understanding Attribution Methods" başlıklı çalışmasıdır (CVPR 2022).

### 7.1 Derin modelleri açıklamak

Sınıflandırma modeli bir görüntüye belirli oranda "köpek" ya da "kedi" der ama hangi piksellere bakarak karar verdiğini göstermez. Açıklama (atıf) yöntemleri bunu ısı haritasıyla gösterir: köpek sınıfı açıklanırken köpeğin pikselleri yüksek skor (kırmızı) alır. Sunucunun örneğinde köpek açıklamasında köpek dışındaki alanlar düşük skor (mavi) alırken kedi açıklamasında kedi dışındaki pikseller orta değerli (sarı) skor almıştır; bu, modelin köpeği daha iyi ayırt ettiği şeklinde yorumlanabilir.

Açıklama yöntemleri üç gruptur:

- Geri yayılım tabanlı: modelin çıktı skorunun girdi görüntüsüne göre türevinden açıklama üretilir.
- Aktivasyon tabanlı: bir katmandaki düğümlerin aktivasyonlarının görüntünün hangi kısımlarında yüksek olduğuna göre açıklama üretilir (Grad-CAM gibi).
- Pertürbasyon tabanlı: görüntü bozulur (bazı kısımları sıfır değerli piksellerle kapatılır ya da görüntü değiştirilir) ve modelin tepkisine göre açıklama haritası çıkarılır (RISE gibi).

### 7.2 Değerlendirme yaklaşımları

- İnsan değerlendirmesi: modelin baktığı yerin insanın baktığı yerle uyuşması beklenir. Zahmetli ve masraflıdır, gelişmeyi yavaşlatır.
- Nicel (sayısal) metrikler: tek görüntü için doğruluğu gösteren metrik bulmak zordur. Model veri kümesine göre köpeğin oturduğu zemine bakmayı öğrenmiş olabilir; bu illa yanlış öğrenme değildir, ama açıklamayı yanlış diye puanlamak doğru bir değerlendirme olmaz.
- Nitel metrikler: modelin tek bir görüntüye değil, tüm veri kümesine karşı davranışını açıklamaya yöneliktir.

### 7.3 Grid Pointing Game ve DiFull

Grid Pointing Game'de açıklanmak istenen görüntü farklı sınıflardan görüntülerle $n \times n$ ızgarada birleştirilir (ekrandan, 01:50:00; ekranda köpek, fil, yılan ve kedi ile 2x2 ızgara). Model bu birleşik görüntüyü açıkladığında pozitif skorların yalnız hedef sınıfın hücresinde kalması beklenir.

Lokalizasyon skoru, hedef hücredeki pozitif atıfların tüm pozitif atıflara oranıdır. İdeal durumda 1 olur. Atıflar diğer hücrelere de düzgün dağılmışsa (rastgele açıklama) $1/n^2$ olur; ekrandaki 2x2 ızgarada bu 0,25'tir. Elde edilen skorun bu aralıkta nereye düştüğüne bakılarak başarı yorumlanır.

DiFull (Disconnected Full) yönteminde birleşik görüntü modele tek parça verilmez: hücreler ayrı ayrı modelden geçirilip öznitelik haritaları elde edilir, sonra sınıflandırıcıdan geçirilir. Amaç, ortak öznitelik taşıyan görüntülerin (örneğin kedinin ve köpeğin gözleri) birbirini etkilemesini önlemektir.

### 7.4 AggAtt ve ML-Att

AggAtt (Aggregated Attributions): veri kümesindeki görüntüler ızgarada birleştirilip açıklama haritaları çıkarılır, haritalar lokalizasyon skoruna göre büyükten küçüğe sıralanır ve yüzdelik dilimlere ayrılır; her dilimdeki haritaların ortalaması alınır. Amaç başarılı ve başarısız açıklamalar arasındaki farkı görmektir. %0-2 diliminde pozitif skorlar hedef sınıfta toplanmıştır; yüksek yüzdeliklerde pozitif skorlar hedef sınıfın dışına taşar.

> **Ders sonrası not:** Sunumda hem %0-2 hem %98-100 dilimi için "en yüksek lokalizasyon skoru" dendi. Sıralama büyükten küçüğe olduğundan %98-100 dilimi büyük olasılıkla en düşük skorları içerir.

ML-Att (Multi-Layer Attributions): açıklama yöntemleri modelin farklı katmanlarını açıklar (kimi girdi katmanını, kimi sınıflandırıcıdan önceki son katmanı). Bu, işin zorluğunu değiştirdiği için yöntemlerin aynı katmanda karşılaştırılması gerekir. Örnekte normalde yalnız girdi katmanını açıklayan Input Gradient yöntemi son katmanı açıklayacak biçimde değiştirildiğinde, son katmanı açıklayan Grad-CAM'den çok farklı olmadığı görülmüştür.

### 7.5 Silme ve ekleme metrikleri

Literatürde sık kullanılan iki metrik daha anlatıldı (ekrandan, 01:55:00):

- Silme (deletion): pikseller açıklama haritasındaki önem sırasına göre sırayla sıfır değerli piksellerle değiştirilir; her adımda görüntü modele verilip aynı sınıfı bulma başarısı kaydedilir. Eğrinin altındaki alan (AUC) düşük olmalıdır.
- Ekleme (insertion): bulanıklaştırılmış, modelin tanıyamadığı bir görüntüden başlanır; önem sırasına göre orijinal pikseller geri konur. AUC yüksek olmalıdır.

Ekrandaki örnek:

| Görüntü | Silme AUC | Ekleme AUC |
|---|---|---|
| Tavşan (tek nesne) | 0,004 | 0,711 |
| Kral kelebeği (iki nesne) | 0,072 | 0,977 |

Tavşanın yüzü çıkarıldığında başarı hızla düştüğü için silme AUC'si çok düşüktür. İki kelebekli görüntüde ise önemli kelebek çıkarılsa bile görüntüde bir kelebek kaldığından model sınıfı hâlâ tanır ve silme skoru daha yüksek (daha kötü) çıkar. Oysa insan gözüyle iki açıklama da kabul edilebilirdir. Bu sorun önerilen metriklerde yoktur.

Makalenin katkıları: insan yardımı olmadan sayısal değerlendirme, iyi ve kötü açıklamalar arasındaki farkları görme ve açıklama yöntemlerinin daha adil karşılaştırılması.

## 8. Öğrenilebilir Saldırı Stratejili Çekişmeli Eğitim: LAS-AT

Yedinci sunum İngilizce yapıldı ve LAS-AT (Learnable Attack Strategy Adversarial Training) yöntemini anlattı.

### 8.1 Çekişmeli saldırılar

Makine öğrenmesi modelleri görüntü sınıflandırma, doğal dil işleme ve konuşma tanıma gibi görevlerde çok başarılıdır ama çekişmeli (adversarial) saldırılara karşı savunmasızdır (ekrandan, 02:10:00). Çekişmeli örnek, girdiye küçük ve özenle hazırlanmış değişiklikler yapılarak modeli yanıltan örnektir.

- Hedefli saldırı modelin saldırganın istediği belirli bir sonucu üretmesini, hedefsiz saldırı yalnız yanlış sonuç üretmesini amaçlar.
- Beyaz kutu saldırıda saldırgan model parametrelerine erişebilir; kara kutu saldırıda erişemez ve deneme-yanılmayla modeli kandırmaya çalışır.

### 8.2 Yöntem

Ekrandaki şemaya göre (ekrandan, 02:15:00):

- Klasik çekişmeli eğitimde (conventional AT) elle seçilmiş bir saldırı stratejisi ile çekişmeli örnek üreteci (AE generator) temiz örnekten ($x_{clean}$) çekişmeli örnek ($x_{adv}$) üretir; hedef ağ bu örneklerle eğitilir.
- LAS-AT'de bir strateji ağı (strategy net) eğitim sırasında modele özel saldırı stratejisini otomatik olarak öğrenir ve çekişmeli örnekleri modelin parametrelerine göre üretir.
- Ana model sınıflandırma kaybını ve çekişmeli örneklere olan uzaklığı en aza indirecek biçimde optimize edilir.
- Saldırı stratejisi ağı her iterasyonda güncellenir; böylece modelin savunmalarına uyum sağlar.

Sunucuya göre hedef model temiz ve çekişmeli örneklerin birleşimiyle eğitilir ve böylece çekişmeli örneklere dayanıklı öznitelikler öğrenir. Ağ dönüşümlü olarak eğitilir: önce çekişmeli örnek üreteci, ardından hedef ağ güncellenir. <!-- BELİRSİZ: sunumun İngilizce kısımları altyazıda büyük ölçüde bozuk; çekişmeli örnek üretecinin kodlayıcı-kod çözücü gibi çalıştığı söyleniyor ama bu kısım net değil. -->

### 8.3 Sonuçlar

Tiny ImageNet, PreActResNet18 ile test dayanıklılığı (%) (ekrandan, 02:20:00):

| Yöntem | Temiz | PGD-50 | C&W | AA |
|---|---|---|---|---|
| PGD-AT | 43,98 | 19,98 | 17,6 | 13,78 |
| TRADES | 39,16 | 15,74 | 12,92 | 12,32 |
| AWP | 41,48 | 22,51 | 19,02 | 17,34 |
| LAS-AT | 44,86 | 22,16 | 18,54 | 16,74 |
| LAS-TRADES | 41,38 | 18,36 | 14,5 | 14,08 |
| LAS-AWP | 45,26 | 23,42 | 19,88 | 18,42 |

CIFAR-10 ve CIFAR-100 dayanıklılığı (%):

| Veri kümesi | Hedef ağ | Yöntem | Temiz | AA |
|---|---|---|---|---|
| CIFAR-10 | WRN70-16 | Gowal ve ark. | 85,29 | 57,20 |
| CIFAR-10 | WRN70-16 | LAS-AWP | 85,66 | 57,61 |
| CIFAR-100 | WRN34-20 | LBGAT | 62,55 | 30,20 |
| CIFAR-100 | WRN34-20 | LAS-AWP | 67,31 | 31,92 |

Tiny ImageNet tablosunun dört sütununda da en yüksek değer LAS-AWP'dedir (python ile kontrol edildi). CIFAR-10'da 10, CIFAR-100'de 100, Tiny ImageNet'te 200 sınıf vardır; yöntem üç veri kümesinde de en iyi yöntemlerden iyi sonuç vermiş ve daha iyi genelleme potansiyeli göstermiştir. CIFAR-10'da WRN34-10 ile hiper parametre arama yöntemleriyle (PGD-AT, rastgele, OHL, AdvHP) karşılaştırmada da LAS-PGD-AT, PGD-50, C&W ve AA saldırılarında en yüksek dayanıklı doğruluğu vermiştir.

## 9. Öğretmen Bilgisiyle Veri Artırma: TeachAugment

Sekizinci sunum "TeachAugment: Data Augmentation Optimization Using Teacher Knowledge" makalesini anlattı.

### 9.1 Motivasyon

Derin öğrenmenin başarısının temel nedeni daha çok veriyle başarımın artmasıdır. Veri toplamak ise maliyetli olabilir, etiketlemek zordur. Daha kolay yol veri artırmadır (data augmentation): mevcut veriler değiştirilerek etiketi koruyan yeni veriler üretilir (ekrandan, 02:25:00). Ekrandaki örnekte bir kelebek görüntüsünden dokusuz, renksiz, kenarı güçlendirilmiş, belirgin kenar haritası ve çevrilmiş/döndürülmüş kopyalar üretilir.

Önceki yöntemlerin sorunu: çok fazla gürültü eklendiğinde görüntü bozulur ve tanınamaz hale gelebilir; iyi örnek üretmeye yönelik yöntemler de çok zaman alır. TeachAugment hem tanınabilir hem de hedef model için zorlayıcı örnekler üretmeyi amaçlar.

### 9.2 Algoritma

Algoritma iki adımdır ve dönüşümlü tekrarlanır:

- Birinci adım yalın (vanilla) eğitimdir: görüntü artırma modelinden geçirilir ve hedef modelin ağırlıkları kaybı en aza indirecek biçimde güncellenir.
- İkinci adımda artırma modeli güncellenir: üretilen örnek öğretmen model için kaybı düşük (tanınabilir), hedef model için kaybı yüksek (zor) olmalıdır. Örneğin köpek görüntüsü hedef modelin köpek diyemeyeceği ama öğretmenin hâlâ köpek diyebileceği biçimde değiştirilir.

Toplam üç model vardır: hedef model (başarımını artırmak istediğimiz, genelde sınıflandırma modeli), öğretmen model ve artırma modeli. Artırma olarak renk ve geometrik dönüşüm kullanılır; her biri belli bir olasılıkla uygulanır, nasıl uygulanacağı sinir ağıyla belirlenir. Görüntü hiç değiştirilmeden, ikisi birden ya da biri uygulanarak çıkabilir.

Yardımcı teknikler:

- Deneyim tekrarı (experience replay): pekiştirmeli öğrenmeden alınmıştır; işe yarayan önceki örnekler bir tamponda tutulup oradan örnekleme yapılır.
- Etiket yumuşatma (label smoothing): olasılığın bir kısmını diğer sınıflara dağıtarak modelin çok büyük güncellemeler yapmasını önleyen düzenlileştirme.
- GAN'larda tanıtılan doymayan (non-saturating) kayıp: çok büyük kayıp değerlerinde modelin aşırı hareket etmesini önler.
- Renk düzenlemesi: girdi ve çıktı görüntülerinin renk dağılımları ölçülür, çok farklıysa birbirine yaklaştırılır.

### 9.3 Öğretmen modelin seçimi

Üç seçenek önerilir: önceden eğitilmiş ve öğrenciyle aynı mimariye sahip model, öğrenciden daha büyük bir mimari ya da EMA modeli. EMA, eğitilen hedef modelin ağırlıklarının üstel hareketli ortalamasıdır: her epokta değişen ağırlıkların ağırlıklı ortalaması öğretmen olarak kullanılır. EMA en iyi sonucu verir ve öğretmen mimarisi seçme sorununu ortadan kaldırır.

WideResNet-40-2'nin farklı öğretmenlerle eğitilmesinde hata oranları (%) (ekrandan, 02:30:00):

| Öğretmen | WRN-40-2 | WRN-28-10 | EMA |
|---|---|---|---|
| CIFAR-10 | 4,4 | 3,7 | 3,7 |
| CIFAR-100 | 21,3 | 21,6 | 20,3 |

### 9.4 Sonuçlar ve sınırlar

CIFAR-10, CIFAR-100 ve ImageNet üzerindeki görüntü sınıflandırma deneylerinde (ImageNet için top-5, diğerleri için top-1) TeachAugment genelde diğer yöntemlerden başarılıdır; AutoAugment'ın daha iyi çıktığı durum, o yöntemin mini yığında daha fazla artırma yapmasıyla açıklanmıştır. Bölütleme ve denetimsiz öğrenmede de başarılı olduğu belirtilmiştir.

Sınırlar: yalnız renk ve geometrik artırma kullanılmış, cutout ve mix-up gibi daha modern yöntemlerle karşılaştırılmamıştır; yalın eğitimden yaklaşık üç kat uzun sürer (diğer artırma yöntemleriyle yaklaşık aynı süre). Yazarlar hesaplama gücü arttığı için bunu ihmal edilebilir bulur; sunucu üç kat sürenin ciddi bir dezavantaj olduğunu düşündüğünü söyledi.

## 10. Maskelenmiş Otokodlayıcılar: MAE

Son sunum "Masked Autoencoders Are Scalable Vision Learners" makalesini anlattı.

### 10.1 Özet ve arka plan

Makale, maskelenmiş otokodlayıcıların bilgisayarla görme için ölçeklenebilir, kendi kendini denetleyen (self-supervised) öğreniciler olduğunu gösterir. Girdi görüntüsünün rastgele yamaları maskelenir ve eksik pikseller yeniden oluşturulur. İki temel tasarım vardır:

- Asimetrik kodlayıcı-kod çözücü: kodlayıcı yalnız görünür yamalarda çalışır; hafif bir kod çözücü gizli temsil ile maske belirteçlerinden orijinal görüntüyü yeniden kurar.
- Yüksek maskeleme oranı: görüntünün %75'i maskelenir, kalan %25 kodlayıcıya verilir.

Bu iki tasarım eğitimi hızlandırır ve doğruluğu artırır. Yalnız ImageNet-1K verisini kullanan yöntemler arasında en iyi doğruluğu yalın bir ViT-Huge modeli elde eder; aşağı akış görevlerinde aktarım başarımı denetimli ön eğitimden iyidir.

Doğal dil işlemede GPT'nin otoregresif dil modellemesi ve BERT'in maskelenmiş otokodlaması, verinin bir kısmını kaldırıp kaldırılan içeriği tahmin etmeyi öğrenir. Görmede otokodlayıcıların gelişimi NLP'nin gerisinde kalmıştır. Görme ile dil arasındaki farklar:

- Mimari: konvolüsyonlar düzenli ızgaralarda çalışır; maske belirteci ya da konumsal gömme eklemek kolay değildir. Bu engel ViT ile kalkmıştır.
- Bilgi yoğunluğu: dil anlamsal olarak yoğun, insan üretimi bir sinyaldir; görüntüler ise uzamsal fazlalığı yüksek doğal sinyallerdir. Bu yüzden rastgele yamaların çok büyük bir bölümünü maskelemek görmede iyi çalışır (ekrandan, 02:40:00). Literatürde genelde %20-50 maskeleme yapılır.
- Kod çözücünün rolü: görmede kod çözücü pikselleri yeniden oluşturur, çıktısı tanıma görevlerine göre daha düşük anlamsal düzeydedir.

Otokodlama temsil öğrenmenin klasik yöntemidir: kodlayıcı girdiyi gizli temsile, kod çözücü temsili girdiye eşler. Makalede PCA ve K-Means'in de otokodlayıcı olarak görülebileceği belirtilir. Gürültü giderici otokodlayıcılar (denoising autoencoders) girdiyi gürültüyle bozar; MAE'de ise görüntü eksik verilir.

### 10.2 Yöntem

- Maskeleme: ViT'te olduğu gibi görüntü düzenli ve örtüşmeyen yamalara bölünür; düzgün dağılımla, yerine koymadan rastgele bir alt küme seçilir, kalanlar maskelenir (kaldırılır). Yüksek oranlı rastgele maskeleme fazlalığı ortadan kaldırır ve görünür komşu yamalardan kolayca tahmin edilemeyen bir görev oluşturur.
- Kodlayıcı (ekrandan, 02:45:00): kodlayıcı bir ViT'tir ama yalnız görünür, maskesiz yamalarda çalışır. Standart ViT'teki gibi yamaları eklenen konumsal gömmelerle doğrusal izdüşümle gömer ve bir dizi Transformer bloğuyla işler. Tüm kümenin yalnız küçük bir alt kümesinde (%25) çalışır; maskelenmiş yamalar kaldırılır ve hiç maske belirteci kullanılmaz. Bu, çok büyük kodlayıcıların hesaplama ve belleğin yalnız bir kısmıyla eğitilmesini sağlar.
- Kod çözücü: girdisi kodlanmış görünür yamalar ile maske belirteçlerinden oluşan tam belirteç kümesidir. Maske belirteci, tahmin edilecek eksik bir yamayı gösteren, paylaşılan ve öğrenilmiş bir vektördür. Tam kümedeki bütün belirteçlere konumsal gömme eklenir; aksi halde maske belirteçleri görüntüdeki konumlarını bilemez. Kod çözücünün kendine ait bir dizi Transformer bloğu vardır.
- Yeniden kurma hedefi: kod çözücü çıktısındaki her öğe bir yamanın piksel değerleri vektörüdür. Son katman, çıkış kanalı sayısı bir yamadaki piksel sayısına eşit olan doğrusal izdüşümdür; çıktı yeniden şekillendirilerek görüntü elde edilir. Kayıp, piksel uzayında yeniden kurulan ve orijinal görüntü arasındaki ortalama kare hatadır.

> **Ek bilgi (derste anlatılmadı):** MAE makalesinde kayıp büyük olasılıkla yalnız maskelenmiş yamalar üzerinde hesaplanır; görünür yamalar kayba katılmaz.

Uygulama adımları: her girdi yaması için bir belirteç oluşturulur, belirteç listesi rastgele karıştırılır ve maskeleme oranına göre listenin son kısmı atılır (yerine koymadan örneklemeye eşdeğer). Kodlayıcıdan sonra kodlanmış listeye maske belirteçleri eklenir, liste hedeflerle hizalanacak biçimde eski sırasına döndürülür ve kod çözücü bu tam listeye uygulanır. Özel işlem gerektirmeyen basit bir uygulamadır.

### 10.3 Deneyler

Maskeleme oranının etkisi (ekrandan, 02:55:00):

| Maskeleme oranı (%) | 10 | 20 | 30 | 40 | 50 | 60 | 70 | 75 | 80 | 90 |
|---|---|---|---|---|---|---|---|---|---|---|
| İnce ayar doğruluğu | 83,2 | 83,4 | 83,4 | 84,7 | 84,9 | 85,0 | 84,9 | 84,9 | 84,5 | 83,0 |
| Doğrusal yoklama doğruluğu | 54,6 | 58,9 | 61,7 | 67,0 | 69,9 | 71,8 | 73,2 | 73,5 | 71,8 | 66,1 |

İnce ayarda geniş bir aralıkta (%40-80) başarı yüksektir; doğrusal yoklamada (linear probing) en iyi değer %75'tedir. Maskeleme bundan fazla artarsa doğruluk düşer.

Diğer bulgular (ekrandan, 02:50:00):

- Yama başına normalleştirilmiş pikselleri hedef olarak kullanmak doğruluğu artırır; normalleştirme kontrastı yerel olarak artırır. Yama uzayında PCA yapıp en büyük PCA katsayılarını hedef almak doğruluğu azaltır. Bu, yüksek frekanslı bileşenlerin yararlı olduğunu gösterir.
- Renk titremesi (color jitter) eklemek sonuçları bozduğu için kullanılmamıştır. MAE veri artırma kullanmasa bile iyi davranır; veri artırmanın rolünü esas olarak rastgele maskeleme üstlenir, çünkü maskeler her iterasyonda farklıdır ve yeni eğitim örnekleri oluşturur.
- Rastgele maskeleme, blok ve ızgara maskelemeden daha iyi sonuç verir: blok maskelemede sonuç bulanık, ızgarada ızgara izleri görülür.
- Eğitim uzadıkça başarı artar; yazarlar 1600 epokta durmuştur.
- ImageNet-1K'de DINO, MoCo v3 ve BEiT ile karşılaştırmada en yüksek doğruluk elde edilmiş (ViT-Huge ile %87,8); nesne tespiti ve bölütlemede de öndedir.

Sonuç: MAE, ImageNet'te ve aktarım öğrenmesinde ölçeklenebilir faydalar sağlar. Görmede kendi kendini denetleyen öğrenme NLP'dekine benzer bir yola giriyor olabilir; ancak görüntü ile dil farklı nitelikte sinyallerdir. Görüntüler kelimelerin görsel karşılığına anlamsal ayrışması olmayan kaydedilmiş ışıktır; MAE nesneleri değil, anlamsal bütün oluşturmayan rastgele yamaları kaldırır. Buna rağmen karmaşık ve bütünsel yeniden kurmalar üretir; bunun zengin bir gizli temsil sayesinde olduğu varsayılır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:27:12): Görü dönüştürücülerinde eğitim örneği sayısının yüksek olması avantaj sağlıyor. Eğitim örneği az olduğunda da başarı elde edilebilir mi?

> **Cevap (derste verilen):** Sunucuya göre az örnekle de başarı elde edilebilir; makaledeki modellerin çoğu transfer öğrenmesiyle kurulduğu için az veri durumunda sorun görülmüş olabilir. ViT sıfırdan eğitildiğinde az örnekle de iyi sonuç alınabildiği, mobil ViT türevlerinin ise zayıf kalabildiği belirtildi.

**Soru 2** (derste sözlü, 00:56:20): Anlamsal görünüm aktarımı (Splice) eğlence sektörü dışında nerede kullanılabilir?

> **Cevap (derste verilen):** Filtre uygulamaları ve sosyal medya. Hoca sinema gibi platformları ekledi: örneğin bir insana kaplan görünümü giydirmek.

**Soru 3** (derste sözlü, 02:33:19): TeachAugment'ın artırmayı yalnız geometrik ve renk dönüşümleriyle sınırlaması bir eksiklik değil mi? Mix-up gibi yöntemler neden dışarıda kalmış?

> **Cevap (derste verilen):** Evet, makale mix-up gibi yöntemleri karşılaştırmaya eklememiştir. Hoca mix-up'ın oldukça iyi bir artırma yöntemi olduğunu, ama farklı bir işlem yaptığı için dışarıda bırakılmış olabileceğini söyledi.

**Soru 4** (derste sözlü, 02:53:44; ekrandaki grafik 02:55:00): MAE'de doğrusal yoklama (linear probing) neden %75 civarı maskelemede en iyi sonucu veriyor? Maskeleme oranı düşük olduğunda daha iyi sonuç beklemez miydik?

> **Cevap (derste verilen):** Makaleye göre maskeleme oranı düşük olursa model ezberlemeye yatkın olur; komşu yamalardan kolayca tahmin yapılabildiği için ilişkileri ezberleyerek ilerler ve daha düşük sonuç verebilir.

**Soru 5** (derste sözlü, 02:55:00): MAE nerede kullanılabilir?

> **Cevap (derste verilen):** Sunucu, görüntü aktarımında hız gerektiğinde eksik görüntüleri tamamlamak ya da doğruluğunu kontrol etmek için kullanılabileceğini söyledi. Hoca veri artırmada da kullanılabileceğini ekledi.

## Dersin Toparlaması

Bu derste dokuz makale sunumuyla güncel bilgisayarla görme araştırmalarının geniş bir kesiti görüldü. Görü dönüştürücüleri birçok sunumun ortak paydasıydı: ViT'in model, veri ve hesaplamayla nasıl ölçeklendiği; başarısının dikkat bloğundan değil genel MetaFormer mimarisinden geldiği (PoolFormer); DINO-ViT özniteliklerinin görünüm ve yapıyı ayırarak görünüm aktarımında kullanılması (Splice); CLIP ile dil modelinin birleştirilerek sıfır atışlı açıklama ve görsel-anlamsal aritmetik yapılması (ZeroCap) ve ViT kodlayıcıyla maskelenmiş otokodlamanın ölçeklenebilir bir öz denetimli öğrenme yöntemi olması (MAE).

Diğer sunumlar pratik sorunlara odaklandı: çok büyük görüntülerde küçük nesneleri iki aşamalı dikkat örneklemesiyle verimli sınıflandırma (Zoom-In Network), açıklama yöntemlerini insan yardımı olmadan ve adil biçimde değerlendirme (DiFull, AggAtt, ML-Att), çekişmeli saldırılara karşı saldırı stratejisini öğrenen eğitim (LAS-AT) ve öğretmen modelle zorlayıcı ama etiketi koruyan veri artırma (TeachAugment). Hoca, CVPR gibi konferansların güncel çalışmaları takip etmek için değerli olduğunu ve görmede veri artırma tekniklerinin başarımı çok etkilediğini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
