# Ders 5 Genişletilmiş Notu: Öğrenci Makale Sunumları: ABINet, PyTracking, SlowFast, GAN ile Beyin MR Üretimi, PointRend ve CenterTrack

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Biçimi
- 2. ABINet: Sahne Metni Tanıma
- 3. PyTracking: Görsel Nesne Takibi Çerçevesi
- 4. SlowFast: Video Hareket Tanıma
- 5. Çekişmeli Üretici Ağlarla Beyin MR Görüntüsü Üretimi
- 6. PointRend: Segmentasyonu Render Gibi Düşünmek
- 7. Çoklu Nesne Takibi ve CenterTrack
- 8. Sunum Hazırlama Üzerine Hocanın Önerileri
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun Biçimi

Bu ders, öğrencilerin dönem boyunca inceledikleri bilgisayarla görme makalelerini sundukları bir oturumdur. Her öğrenci makalenin problemini, yöntemini ve sonuçlarını anlattı; çoğu, makalenin kodunu ya da benzer bir örnek kodu da gösterdi. Hoca sunumların arasında ve sonunda sorular sordu. GAN sunumunda geçen beklenen değer kavramını ise ekranı kendisi paylaşarak açıkladı. Aşağıda altı sunum, sunulduğu sırayla ve teknik içeriğiyle anlatılmıştır. Değerlendirmeye ilişkin konuşmalar nota alınmamıştır.

## 2. ABINet: Sahne Metni Tanıma

### 2.1 Problem: metin tanıma nedir?

İlk sunum, CVPR 2021'de yayımlanan ve sunum yapıldığı tarihte alanın en iyi sonuçlarını veren metin tanıma modeli ABINet üzerineydi. Sunucu önce alanı tanıttı, çünkü metin tanıma, sınıflandırma gibi alanlara göre daha az çalışılan bir konudur.

Bir fotoğraftaki yazıyı okumak genellikle iki ayrı modelle yapılır. Tespit (detection) modeli görüntüdeki kelimeleri bulur ve her birini bir sınırlayıcı kutuya (bounding box) alır. Tanıma (recognition) modeli bu kutuları alır ve içinde ne yazdığını söyler. ABINet ikinci aşamanın, yani tanımanın modelidir.

### 2.2 Veri kümeleri

Metin tanımada iki tür veri kümesi vardır. Sentetik veri kümeleri eğitim için, gerçek dünya veri kümeleri ise test için kullanılır.

En çok kullanılan iki sentetik veri kümesi şunlardır:

- **SynthText:** Gerçek bir arka plan görüntüsü üzerinde segmentasyon ve derinlik (depth) kestirimiyle yüzeyler belirlenir. Rastgele seçilen kelimeler rastgele fontlarla uygun yüzeylere yerleştirilir, sonra bu bölgeler kırpılır.
- **MJSynth:** Önce kelime seçilir ve render edilir. Ardından kenarlık, gölge ve renk rastgele değiştirilir, arka planla birleştirilir, döndürme ve hizalama bozulmaları uygulanır.

Görüntü bir kelimeden üretildiği için içinde ne yazdığı baştan bilinir. Böylece milyonlarca etiketli örnek üretilebilir.

Gerçek dünya veri kümeleri ICDAR yarışmalarıyla başlamıştır; en çok kullanılanlar ICDAR 2013 ve ICDAR 2015'tir. Bu veri kümeleri iki türdür. Düzenli (regular) veri kümelerinde yazı düz bir hizada durur. Düzensiz (irregular) veri kümelerinde yazı döndürülmüş, eğilmiş, ışığa maruz kalmış ya da kısmen kapanmış olabilir. Sunumdaki tablo (ekrandan, 00:10:00):

| Veri kümesi | Tipi |
|---|---|
| ICDAR 2013 | regular |
| ICDAR 2015 | irregular |
| IIIT 5K-Words | regular |

Düzensiz veri kümelerinde bazı kelimeler insan için bile zor okunur; modeller en çok burada zorlanır. ABINet bu zorluğa çözüm amacıyla geliştirilmiştir.

### 2.3 Genel mimari

Önceki modeller tek bir ağla tanıma yapıyordu. ABINet ise birlikte çalışan alt modellerden oluşur. Yazarlar fikri insan algısından aldıklarını söyler: görme yetisini kaybetmiş biri de dili geliştirebilir; yani dil bilgisi, görmeden bağımsız bir bilgidir. Bu yüzden model üç parçaya ayrılır:

- **Görme modeli (Vision Model):** Görüntüden öznitelik çıkarır ve ilk karakter tahminlerini üretir.
- **Dil modeli (Language Model):** Görme modelinin olasılık çıktısını alır ve dilin yapısını kullanarak düzeltir.
- **Füzyon modeli (Fusion Model):** İki modelin çıktısını ağırlıklandırarak son tahmini üretir.

### 2.4 Görme modeli

Görme modelinin omurgası (backbone) bir ResNet'tir. Standart ResNet'te 4 ana katman bloğu varken burada özelleştirilmiş 5 katmanlı bir ResNet kullanılır. Bu yapı için hazır ön eğitimli model yoktur; yazarlar onu sentetik verilerle kendileri eğitmiştir.

ResNet özniteliklerinin üzerine bir Transformer, yani çok başlı dikkat (multi-head attention) yapısı konur. Bunun temeli "Attention Is All You Need" makalesindeki ölçekli nokta çarpımı dikkatidir (scaled dot-product attention): sorgu (query) ile anahtar (key) matris çarpımına sokulur, öznitelik boyutuyla ölçeklenir, gerekirse maskelenir (maskeleme çoğunlukla NLP tarafında kullanılır), softmax'tan geçirilir ve sonuç değerle (value) çarpılır.

> **Ek bilgi (derste anlatılmadı):** Bu işlemin formülü $\text{Attention}(Q,K,V) = \text{softmax}\left(\frac{QK^\top}{\sqrt{d_k}}\right)V$ biçimindedir. Burada $d_k$ anahtar vektörlerinin boyutudur; karekökle bölmek, çarpımların büyüyüp softmax'ı doyurmasını önler.

Dikkat mekanizması sıra bilgisini kendiliğinden tutmadığı için önce konum kodlaması (positional encoding) eklenir.

Ardından modelin kendi önerdiği **konum dikkati (position attention)** gelir. Metin uzunluğu baştan bilinmez; 10 karakter de olabilir 20 de. Yazarlar en fazla 25 karakter okunacağını varsaymıştır, yani model 25 karakterden uzun kelimeleri tahmin edemez. Konum dikkatinde sorgular, karakter konumlarının 0'dan 25'e kadar kodlamasıdır. Anahtarlar, ResNet + Transformer özniteliklerinin bir U-Net'ten geçirilmesiyle elde edilir. Bu dikkat işlemi, her karakter konumu için o karakterin bulunduğu öznitelikleri öne çıkarır, diğerlerini geri plana atar. En sonda doğrusal katman ve softmax ile olasılıklar elde edilir.

Katmanların girdi ve çıktı boyutları (ekrandan, 00:15:00):

| Katman | Girdi boyutu | Çıktı boyutu |
|---|---|---|
| Input | - | Batch×3×32×128 |
| ResNet | Batch×3×32×128 | Batch×512×8×32 |
| Positional Encoder | Batch×512×8×32 | 256×Batch×512 |
| Transformer (Multi-Head Attention) | 256×Batch×512 | Batch×512×8×32 |
| Position Attention | Batch×512×8×32 | Batch×26×512 |
| Fully Connected Layer | Batch×26×512 | Batch×26×37 |

Çıktıdaki 26, 25 karakter konumu ile bir dizi sonu (end of string) konumudur. 37 ise sınıf sayısıdır.

> **Ders sonrası not:** Sunucu sözlü anlatımda sınıf sayısını önce 36 diye hesapladı. Doğrusu tablodaki gibi 37'dir: 26 İngilizce harf + 10 rakam + 1 dizi sonu karakteri. Sunucu dil modeli kısmında 26×37'yi doğru kullandı.

Görme modelinin olasılık matrisi aslında ilk tahmindir; ama doğrudan kullanılmaz, dil modeline verilir.

### 2.5 Dil modeli

Dil modeli görme modelinin olasılık vektörlerini girdi olarak alır. Önce tam bağlı katmanla 26×37'lik girdiyi 512 boyuta çıkarır, sonra yine sıra bilgisi kaybolmasın diye konum kodlaması ekler. Ardından NLP'de klasik olan blok gelir: çok başlı dikkat, artık bağlantı (residual connection) ve normalizasyon, ileri beslemeli (feed-forward) katman ve yeniden normalizasyon. Bu blok $N$ kez tekrarlanır.

ABINet'i önceki modellerden ayıran nokta şudur: görme modeli ile dil modeli arasındaki gradyan akışı kesilmiştir. Yani dil modelinin kaybı görme modelini etkilemez. Yazarlar bunun sayesinde dil modelinin girdi görüntüsünden bağımsız olarak, eğitildiği dilin özelliklerini öğrenmeye itildiğini savunur.

Sunumdaki örnekte görüntüde "showing" yazmaktadır, ama parlama yüzünden "w" harfinin bir kısmı görünmez ve harf "v" gibi durur. Görme modelinin burada "v" tahmin etmesi beklenir. Dil modeli ise dilin yapısını öğrendiği için böyle bir kelime olmadığını bilir ve "w" olasılığını artırır.

### 2.6 Füzyon modeli

Füzyon modeli iki modelin çıktılarını birleştirir (ekrandan, 00:20:00):

$$\mathbf{G} = \sigma([\mathbf{F}_v, \mathbf{F}_l]\mathbf{W}_f)$$

$$\mathbf{F}_f = \mathbf{G} \odot \mathbf{F}_v + (1 - \mathbf{G}) \odot \mathbf{F}_l$$

Burada $\mathbf{F}_v$ görme modelinin, $\mathbf{F}_l$ dil modelinin özniteliğidir. İkisi yan yana birleştirilir (concat), öğrenilen bir $\mathbf{W}_f$ matrisiyle çarpılır ve sigmoid'den geçirilir. Elde edilen $\mathbf{G}$ değerleri 0 ile 1 arasındadır ve bir kapı (gate) gibi davranır: her boyutta görme modeline mi dil modeline mi daha çok güvenileceğini belirler. $\odot$ eleman eleman çarpımdır.

Sunucu makale ile kod arasında küçük bir fark buldu. Makalede $\mathbf{F}_v$ ve $\mathbf{F}_l$ olasılık matrisleri olarak tanımlanır; kodda ise olasılık matrisinden bir önceki 512 boyutlu öznitelikler kullanılır. Sunucuya göre yazarlar bunun daha başarılı olduğunu görmüştür.

Füzyon katmanlarının boyutları (ekrandan, 00:20:00):

| Katman | Girdi boyutu | Çıktı boyutu |
|---|---|---|
| Input (öznitelik vektörleri) | - | Batch×26×512, Batch×26×512 |
| Concat | Batch×26×512, Batch×26×512 | Batch×26×1024 |
| $W_f$ ağırlığı ile çarpım | Batch×26×1024 | Batch×26×512 |
| Sigmoid | Batch×26×512 | Batch×26×512 |
| $G$ fonksiyonu | Batch×26×512 | Batch×26×512 |
| $F_f$ fonksiyonu | Batch×26×512 | Batch×26×512 |
| Fully Connected Layer | Batch×26×512 | Batch×26×37 |

Sonuçta görme modelinin çıktısı düzeltilmiş olur: "showing" örneğinde "v", "w"ye çevrilir.

### 2.7 Yinelemeli düzeltme, kayıp ve öz-eğitim

Düzeltme bir kez değil, yinelemeli yapılır. Görme modelinin çıktısı dil modeline, dil ve görme çıktıları füzyona verilir ve ilk sonuç elde edilir. Sonra füzyonun çıktısı yeniden dil modeline verilir, dil modeli yeni bir çıktı üretir, bu da yeniden füzyona girer. Makalede yineleme sayısının ikiden büyük olmasının başarıyı artırdığı söylenir; uygulamada bu sayı 3'tür.

Kayıp fonksiyonu, görme, dil ve füzyon modellerinin çapraz entropi (cross-entropy) kayıplarının toplamıdır. Her biri bir hiperparametre ($\lambda$) ile ağırlıklandırılır; dil ve füzyon kayıpları $M$ yineleme boyunca toplanır.

Modelde ayrıca öz-eğitim (self-training) uygulanır. Amaç etiketsiz veriyi de kullanarak başarıyı artırmaktır:

- Önce model etiketli veriyle eğitilir.
- Eğitilen model etiketsiz veriyi etiketler. Bu etiketlere sözde etiket (pseudo label) denir.
- Güven (confidence) değeri belli bir eşiğin üstünde kalan örnekler doğru kabul edilir.
- Bu örneklere gürültü eklenip model yeniden eğitilir.

Sunucunun aktardığına göre bu yöntem başarıyı yaklaşık %1-2 artırır.

### 2.8 Sonuçlar ve sınırlar

Sunucunun aktardığına göre ABINet, düzenli ICDAR 2013'te %97,7 ile o güne kadarki en yüksek başarıyı almış, zor olan ICDAR 2015'te ise %86,9 ile önceki modele göre yaklaşık 2-3 puan fark yaratmıştır. Sunucu, insan için bile zor okunan örnekleri modelin doğru okuyabildiğini gösterdi.

Sunucu kendi çektiği fotoğraflardan kırptığı kelimelerle de deneme yaptı (kitap kapağı, bilet, kart). Bu denemelerde modelin açıkları da görüldü. Model dilin özelliklerini kullandığı için bozulma arttıkça yanlış bir kelimeye kayabilir. İngilizce için eğitilmiş bir model, bozulması fazla olan Türkçe bir kelimeyi İngilizce bir kelimeye yaklaştırır; örneğin "ü" üzerindeki noktaları bozulma gibi görebilir. Sunucu Türkçe için bir veri kümesi bulamadığını, bu yüzden yazarların paylaştığı ön eğitimli ağırlıkları kullandığını söyledi.

Demo kodu kısaydı: model başlatılır, ön eğitimli ağırlıklar yüklenir, görüntü okunup modele verilir, son işleme (post-process) yapılır ve tahmin yazdırılır.

**Soru:** Görme modelinin çıktısı neden doğrudan kullanılmıyor da dil modeline veriliyor? **Cevap:** Görme modelinin tahmini anlamlı bir kelime olmayabilir. "Showing" örneğinde parlama yüzünden "w"nin öznitelikleri çıkarılamaz ve görme modeli "v" der. Böyle bir kelime olmadığı için dil modeli onu doğru kelimeye yorar. Füzyon modeli de iki modelin çıktısını öğrenilen bir kapıyla ağırlıklandırarak son tahmini üretir.

**Soru:** Kapı $\mathbf{G}$ hesaplanırken de $\mathbf{F}_l$ kullanılıyor mu? **Cevap:** Evet. $\mathbf{F}_v$ ve $\mathbf{F}_l$ önce kapıyı hesaplamak, yani hangisinin daha önemli olduğunu bulmak için kullanılır. Sonra bu kapıyla ağırlıklandırılarak önemli bulunan öne çıkarılır.

## 3. PyTracking: Görsel Nesne Takibi Çerçevesi

### 3.1 Çerçevenin tanıtımı

İkinci sunum PyTracking üzerineydi. PyTracking, PyTorch tabanlı, görsel nesne takibi (visual object tracking) ve video nesne segmentasyonu (VOS) için genel bir Python çerçevesidir. Model eğitimi için LTR adlı kütüphane kullanılır. Sunucuya göre LTR, öznitelik çıkarmak için CNN, bunları birleştirmek için Transformer kullanır ve GPU üzerinde yaklaşık 40 FPS hıza ulaşır.

Çerçevede altı takip modeli uygulanmıştır: KeepTrack, LWL, KYS, PrDiMP, DiMP ve ATOM.

### 3.2 Modeller

**KeepTrack (ICCV 2021).** Görsel takipte en büyük zorluklardan biri, hedefe çok benzeyen dikkat dağıtıcı (distractor) nesnelerdir. Çoğu yöntem yalnız hedefi takip etmeye çalışırken KeepTrack hedefe benzeyen nesneleri de kareden kareye takip eder. Böylece hedefle karıştırılabilecek nesnelerin kimliklerini korur. Sunucuya göre LaSOT'ta %67,1 AUC skoru almıştır.

**LWL (ECCV 2020).** Bir video nesne segmentasyonu yöntemidir; video nesne segmentasyonu, videoda ön plandaki nesneyi arka plandan ayırmaktır. LWL, ilk karedeki açıklamayı kullanarak hedef model parametrelerini tahmin eden, türevlenebilir bir az örnekle öğrenen (few-shot learner) modül içerir. Hedef model tahmini ile doğru etiket arasındaki hatayı açıkça optimize edecek şekilde tasarlanmıştır (ekrandan, 00:45:00). Karşılaştırmalarda Jaccard benzerliği (J) ve F skoru kullanılmış, sunucuya göre G değerinde 81,5 ile rakiplerinden (STM, SiamR-CNN vb.) yüksek sonuç almıştır.

**KYS.** Klasik görünüm tabanlı takipten farklı olarak, dizi boyunca sahne bilgisini taşır. Yalnız hedefin görünüm modeline güvenmek yerine çevredeki diğer nesnelerin varlığını ve konumunu da bilir. Sahne bilgisi, her bölgeyi hedef, arka plan ya da dikkat dağıtıcı olarak kodlayan yoğun durum vektörleriyle temsil edilir. GOT-10k, OTB ve NFS (Need for Speed) üzerinde DiMP-50, ATOM gibi yöntemlerle karşılaştırılmıştır.

**PrDiMP.** DiMP çerçevesini olasılıksal bir regresyon formülasyonuyla genişletir. Bir girdi görüntüsü verildiğinde hedef durumunun koşullu olasılık yoğunluğunu tahmin eder; ağ, Kullback-Leibler ıraksamasını doğrudan küçülterek eğitilir. Sunucuya göre LaSOT'ta %59,8 AUC, TrackingNet'te %75,8 başarı almıştır.

**DiMP.** Hedef model tahmini için hem hedef hem arka plan görünüm bilgisinden yararlanan uçtan uca bir takip mimarisidir. Birkaç yinelemede güçlü bir model tahmin edebilen özel bir optimizasyon süreci kullanır. PrDiMP bunun gelişmiş hâlidir. Sunucuya göre OTB-100'de %68,4 AUC, VOT2018'de 0,440 skor almıştır.

**ATOM (CVPR 2019, Accurate Tracking by Overlap Maximization).** ATOM iki modüle dayanır (ekrandan, 00:50:00):

- Çevrimdışı eğitilen **hedef tahmin modülü:** Hedef ile bir sınırlayıcı kutu tahmini arasındaki kesişim/birleşim (IoU) örtüşmesini tahmin etmek için eğitilmiştir.
- Çevrimiçi eğitilen **hedef sınıflandırma modülü:** Hedef nesneyi arka plandan ayırmak için özel optimizasyon teknikleriyle takip sırasında öğrenilir.

Sunucuya göre VOT2018'de 0,401 skor almıştır.

### 3.3 Çalıştırma

PyTracking GitHub'dan indirildiğinde bütün modellerin kodu içinde gelir. Farklı veri türleri için ayrı betikler vardır:

- **Webcam:** `run_webcam.py` betiğine takipçi adı (örneğin `atom`, `keep_track`) ve parametre adı verilir. Betik bir argüman ayrıştırıcı (argument parser) oluşturur; takipçi adı, hata ayıklama seviyesi ve Visdom kullanılıyorsa sunucu ve port bilgisi buradan alınır. Sonra bir takipçi nesnesi oluşturulur ve `run_webcam` metodu çağrılır.
- **Veri kümesi:** `run_tracker.py` betiğine takipçi adı, parametre adı ve veri kümesi verilir. Birden fazla takipçi ya da veri kümesi aynı anda çalıştırılabilir; sunumdaki örnekte DiMP, ATOM ve ECO bir liste olarak UAV veri kümesine uygulanmıştır.
- **Kayıtlı video:** `run_video.py` betiğine takipçi ve video dosyasının yolu verilir.

Bütün takipçiler hata ayıklama ve görselleştirme için Visdom'u destekler. Visdom, verilerin görselleştirmelerini oluşturmak, düzenlemek ve paylaşmak için esnek bir araçtır; takip edilen kare, skor haritası ve eğitim kaybı tarayıcıda izlenebilir (ekrandan, 00:55:00).

Sunucu kodu çalıştırmadığını, yalnız yapısını gösterdiğini belirtti.

## 4. SlowFast: Video Hareket Tanıma

### 4.1 Fikir

Üçüncü sunum, Facebook araştırmacılarının 2019'da yayımladığı "SlowFast Networks for Video Recognition" makalesi üzerineydi. Makale, videolardaki hareketleri tespit etmek ve sınıflandırmak için yeni bir yaklaşım önerir. Çıkış noktası, videodaki uzay ve zaman faktörlerini ayrı ayrı işleyerek daha etkin bir hareket tanıma yapmaktır.

Bunun için iki paralel yol (pathway) çalıştırılır ve çıktıları birleştirilir:

- **Yavaş yol (slow pathway):** Anlamsal ve uzaysal özelliklere odaklanarak nesne tanıma yapar.
- **Hızlı yol (fast pathway):** Hareketi takip ederek hareket tanıma yapar.

### 4.2 Yavaş yol

Bir sahnede hangi nesnelerin olduğunu bulmak için bütün karelere bakmaya gerek yoktur. Saniyede 60 kare olan bir videoda nesneleri birkaç kareden tanımak mümkündür. Yazarlar bunu uzaysal özellikleri kullanmak diye yorumlar. Bu yüzden yavaş yolda kare alma adımı (stride) yüksektir: stride 16, yani her 16 kareden biri alınır. Saniyede 30 kare olan bir videoda bu, saniyede yaklaşık 2 kare demektir ($30/16 \approx 1{,}9$).

### 4.3 Hızlı yol

Hareketi anlamak için daha çok kareye bakmak gerekir. Bu yüzden hızlı yolda stride 2'dir, yani her iki kareden biri alınır. Böylece yavaş yola göre 8 kat fazla kare incelenir.

Yazarlar bunun hesaplama maliyetini 8 kat artırıp artırmadığını incelemiş ve toplam maliyetin yalnızca yaklaşık %20'sinin hızlı yola ait olduğunu bulmuştur. Bunun nedeni hızlı yolda bütün kanalların kullanılmamasıdır. Örneğin koşan bir insanın koştuğunu anlamak için görüntünün renkli olmasına gerek olmayabilir. Hızlı yol, yavaş yolun kanal sayısının 1/8'i kadar kanal kullanır.

### 4.4 İki yolun birleştirilmesi

İki yol birbirinden tamamen bağımsız değildir. Hızlı yoldan yavaş yola yanal bağlantılarla (lateral connections) bilgi aktarılır. Slayttaki üç yöntem (ekrandan, 01:20:00):

- **Time-to-channel:** Hızlı yolda $[\alpha T, S^2, \beta C]$ biçiminde olan zamanla ilgili bilgi, yavaş yola $[T, S^2, \alpha\beta C]$ biçiminde, yani kanal bilgisi olarak beslenir.
- **Time-strided sampling:** $[\alpha T, S^2, \beta C]$ biçimindeki $\alpha$ kareden yalnız biri yavaş yola $[T, S^2, \beta C]$ biçiminde beslenir.
- **Time-strided convolution:** Adımı $\alpha$ olan 5 çekirdekli (kernel) bir konvolüsyon uygulanır ve çıkışları beslenir; bu, $2\beta C$ kanala denk gelir.

Burada $T$ yavaş yoldaki kare sayısı, $S^2$ kare boyutu (örneğin 224×224), $C$ yavaş yolun kanal sayısı, $\alpha$ iki yol arasındaki kare oranı ve $\beta$ kanal oranıdır.

İki yolun çıktıları global ortalama havuzlama (global average pooling) katmanından geçirilir, elde edilen iki öznitelik vektörü tam bağlı katmana verilir ve sınıflandırma yapılır.

### 4.5 Örnek mimari

Saniyede 64 kare içeren, 224×224 boyutlu bir video klibi düşünelim. Yavaş yol bu klipten 4 kare alır ($64/16$), hızlı yol 8 kat fazla, yani 32 kare alır ($64/2$). Kare boyutu iki yolda da aynıdır. Her iki yolda konvolüsyon, havuzlama ve ResNet omurgası uygulanır. Yavaş yolda 64 kanal kullanılırken hızlı yolda bu 8'e düşürülür ($64 \times 1/8$). Kanal sayısındaki bu düşüş, hızlı yolda fazladan hesaplama maliyeti oluşmamasını sağlar.

### 4.6 Deneyler ve sonuçlar

Yöntem Kinetics-400, Kinetics-600, Charades ve AVA veri kümelerinde test edilmiştir. Veri kümelerinden rastgele eğitim ve test klipleri oluşturulmuş, doğruluk (accuracy) ve mAP hesaplanmıştır. Yazarlar ImageNet ön eğitimi kullanmadıklarını özellikle belirtir. Sunucuya göre doğruluk %80 civarında, mAP 30-40 aralığındadır ve en iyi yöntemlerle hemen hemen aynı başarı elde edilmiştir.

Örnek çıktılarda her kişi için bir kutu ve hareket etiketleri olasılıklarıyla gösterilir; örneğin bir kişi için "stand" 1,00, "carry object" 0,98, "talk to person" 0,69 ve "watch person" 0,70 (ekrandan, 01:25:00). Etiketin yanındaki sayı, o hareketin yapıldığına dair modelin olasılığıdır.

Kod Facebook Research grubunun GitHub sayfasında yayımlanmıştır; sunucu çok sayıda sınıf olduğu için çalıştırmaya vakit bulamadığını söyledi.

**Soru:** Burada "kanal" ne demek? Tüm kanalları kullanmak ne anlama geliyor? **Cevap:** Sunucu, RGB videoda her karede 3 renk kanalı olduğunu, internette 64 kanal olabileceğini okuduğunu ama ayrıntısını bilmediğini söyledi.

> **Ders sonrası not:** Buradaki kanal, videonun renk kanalı değil, konvolüsyon katmanlarının ürettiği öznitelik haritalarının kanal sayısıdır. Yavaş yolda bir katmanın 64 öznitelik kanalı varsa, hızlı yolun karşılık gelen katmanında 8 kanal bulunur.

**Soru:** mAP nedir? **Cevap:** Sunucu, nesnenin kutusunun ne kadar doğru çizildiğiyle ilgili olduğunu düşündüğünü söyledi.

> **Ders sonrası not:** mAP (mean average precision), her sınıf için kesinlik-duyarlılık eğrisinden hesaplanan ortalama kesinliğin (average precision) sınıflar üzerinden ortalamasıdır. Tespit görevlerinde bir tahminin doğru sayılması için kutunun gerçek kutuyla belli bir IoU eşiğini geçmesi gerekir; kutunun doğruluğu bu yolla ölçüte girer, ama mAP'nin kendisi bir kutu doğruluğu ölçüsü değildir.

## 5. Çekişmeli Üretici Ağlarla Beyin MR Görüntüsü Üretimi

### 5.1 Amaç

Dördüncü sunum, çekişmeli üretici ağlarla (Generative Adversarial Networks, GAN) beyin MR görüntüsü üreten bir çalışma üzerineydi. Amaç, üretilen görüntülerle teşhis güvenilirliğini artırmak, bilgisayar destekli teşhiste ve doktor eğitiminde veri artırımına katkı sağlamaktır. Çalışma iki soruya odaklanır: tıbbi görüntü üretmek için hangi GAN mimarisi daha uygundur ve üretilen görüntüler tıbbi veriyi nasıl zenginleştirebilir?

### 5.2 GAN nedir?

GAN, 2014'te Ian Goodfellow tarafından önerilen, gerçeğe benzer görüntüler üretmeyi amaçlayan bir modeldir. Birbirine karşı çalışan iki sinir ağından oluşur:

- **Üretici (generator):** Gerçeğe benzer görüntüler üretmeye çalışır.
- **Ayırt edici (discriminator):** Kendisine verilen görüntünün gerçek mi sahte mi olduğunu tahmin eder.

Üreticinin ürettiği veri ayırt edicide sınıflandırıldıktan sonra bir hata hesaplanır ve ağlar güncellenir. Her epoktan sonra güncellendikçe üretici daha gerçekçi görüntüler üretmeye başlar. Sunucu 2014'ten 2019'a kadar GAN'larla üretilen yüzlerin yıllar içinde nasıl gerçekçileştiğini gösterdi.

### 5.3 GAN'ın amaç fonksiyonu

Slayttaki hata fonksiyonu (ekrandan, 01:35:00):

$$\min_G \max_D L(G,D) = \mathbb{E}_{x \sim p_r(x)}[\log D(x)] + \mathbb{E}_{z \sim p_z(z)}[\log(1 - D(G(z)))]$$

$$= \mathbb{E}_{x \sim p_r(x)}[\log D(x)] + \mathbb{E}_{x \sim p_g(x)}[\log(1 - D(x))]$$

Slayttaki terimler:

- $\mathbb{E}_x$: tüm gerçek veriler üzerindeki ortalama değer.
- $p_r$: gerçek veri $x$ üzerindeki dağılım.
- $D(x)$: ayırt edicinin gerçek veri $x$'in gerçek olduğuna dair tahmin olasılığı.
- $\mathbb{E}_z$: üretici tarafından üretilen tüm sahte verilerin ortalama değeri.
- $p_z$: gürültü girdisi $z$ üzerindeki dağılım.
- $G(z)$: gürültü $z$ iken üreticinin ürettiği veri.
- $D(G(z))$: ayırt edicinin üretilen verinin gerçek olup olmadığına dair tahmin olasılığı.
- $p_g$: üreticinin veri $x$ üzerindeki dağılımı.

Hoca denklemi açtırıp sınıfa sordu. Ayırt edici $D$ üzerinden maksimizasyon yapılır: $D$ gerçek verilere yüksek, sahte verilere düşük olasılık vererek $L$'yi büyütmeye çalışır. Üretici $G$ üzerinden minimizasyon yapılır: $G$, $D(G(z))$'yi büyütüp ikinci terimi küçülterek $L$'yi küçültmeye çalışır. $D(x)$ ayırt edici ağın çıktısıdır.

### 5.4 Beklenen değer (hocanın açıklaması)

Hoca beklenen değerin tanımını hatırlayan olup olmadığını sordu, sonra ekranı paylaşıp kendisi açıkladı (01:39:24). Ekranda gösterilen tanım (ekrandan, 01:40:00):

$$E[X] = \sum_{i=1}^{k} x_i p_i = x_1 p_1 + x_2 p_2 + \dots + x_k p_k$$

Burada $p_i$, $x_i$ değerinin olasılığıdır ve $p_1 + p_2 + \dots + p_k = 1$'dir. Yani beklenen değer, $x_i$ değerlerinin olasılıklarla ağırlıklandırılmış toplamıdır.

Elimizde $x_i$'nin kendisi değil de bir fonksiyonu olduğunda benzer bir formül kullanılır:

$$E[g(X)] = \sum_{i=1}^{k} g(x_i)\, p_i$$

Hoca bunu şöyle bağladı: elimizde veri olduğunda her verinin fonksiyon değeri, o verinin olasılığıyla çarpılıp toplanır. Bütün değerler eşit olasılıklıysa bu, basit aritmetik ortalamaya dönüşür. Pratikte bu bir ortalamaya benzer. Örneğin 100 veri varsa ve ikisi aynıysa, o verinin olasılığı iki katına çıkar ve toplamda iki kat ağırlık alır. GAN kaybındaki $\mathbb{E}_{x \sim p_r}[\log D(x)]$ terimi de tüm gerçek $x$'ler üzerinden $\log D(x)$'in $p_r(x)$ ile çarpılıp toplanmasıdır. $\mathbb{E}_{z}[\log(1 - D(G(z)))]$ ise tüm gürültü girdileri $z$ için $\log(1 - D(G(z)))$'nin o $z$'nin olasılığıyla çarpılıp toplanmasıdır. Hocaya göre ifade karmaşık görünse de bunun nedeni yalnızca bu beklenen değer gösterimidir.

Hoca ayrıca "law of the unconscious statistician" adlı sonucu gösterdi. Orada formül integralle yazılır; integral yerine toplam düşünülürse yukarıdaki $E[g(X)]$ formülünün aynısıdır.

> **Ek bilgi (derste anlatılmadı):** Sürekli bir rastgele değişken için aynı sonuç $E[g(X)] = \int g(x) f_X(x)\, dx$ biçimindedir; burada $f_X$ olasılık yoğunluk fonksiyonudur. Pratikte GAN eğitiminde beklenen değer, bir mini yığındaki örnekler üzerinden alınan ortalamayla yaklaşık olarak hesaplanır.

### 5.5 DCGAN ve WGAN

Çalışmada iki GAN türü kullanılmıştır.

**DCGAN (derin konvolüsyonel GAN).** Üretici ağ dekonvolüsyonel, ayırt edici ağ konvolüsyonel bir yapıya sahiptir.

- Üreticideki işlemler: transpoze konvolüsyon (konvolüsyonun tersi gibi çalışıp boyutu büyütür), batch normalization, ara katmanlarda ReLU ve son katmanda tanh aktivasyonu.
- Ayırt edicideki işlemler: konvolüsyon, ara katmanlarda ReLU yerine LeakyReLU, sonda düzleştirme (flatten) ve tanh yerine sigmoid.

**WGAN (Wasserstein GAN).** Hata fonksiyonu Wasserstein uzaklığından türetilmiştir. Makalede ayırt edicinin artık kritik bir rol oynamaktan çok bu Wasserstein ölçüsünün uygulanabilmesi için yardımcı bir konumda olduğu belirtilir.

### 5.6 Veri kümesi ve yöntem

Çalışmada BRATS 2016 veri kümesi kullanılmıştır (ekrandan, 01:45:00). Veri kümesinde iki tür vaka vardır:

- **Yüksek dereceli glioma (HGG):** 3. ve 4. derece beyin tümörü içeren vakalar; 220 örnek.
- **Düşük dereceli glioma (LGG):** 2. derece beyin tümörü içeren vakalar; 54 örnek.

Her vaka için dört tür MR görüntüsü vardır: T1 ağırlıklı, kontrastlı T1 ağırlıklı (T1c), T2 ağırlıklı ve FLAIR. Tıbbi açıdan her biri farklı dokuları görmeye yarar.

Ön işleme adımında 80'den 149'a kadar olan dilimler seçilmiştir; sunucu bunu görüntünün anlamlı kısmını almak olarak yorumladı. Görüntüler 64×64 ve 128×128'e yeniden boyutlandırılmış, toplam 15.400 görüntü elde edilmiştir.

İki GAN türüyle altı tür görüntü üretilmiştir: dört MR türü ile bunların birleşimi olan concat görüntü (iki farklı boyutta). Böylece boyutun performansa etkisi de incelenmiştir.

Uygulama ayrıntıları:

| | DCGAN | WGAN |
|---|---|---|
| Filtre boyutu | 4×4 | - |
| Batch size | 64 | 64 |
| Optimizer | Adam | RMSProp |
| Öğrenme oranı | $2\times10^{-4}$ | $5\times10^{-5}$ |

Sonuçlarda WGAN'ın DCGAN'a göre çok daha gerçekçi görüntüler ürettiği görülmüştür.

### 5.7 Görsel Turing testi

Çalışmanın sonunda uzman doktorlara 50 gerçek ve 50 sentetik MR görüntüsü rastgele verilmiş ve hangisinin gerçek olduğunu tahmin etmeleri istenmiştir. Tablodaki en önemli sütun, sahte olduğu hâlde gerçek sanılan görüntülerin sayısıdır. Sunucuya göre en iyi performans WGAN ile üretilen concat görüntülerde alınmış, bu gruptaki 15 sahte görüntünün 15'i de gerçek sanılmıştır. Sonuç olarak GAN'ların, uzman bir doktorun bile gerçeğinden ayırt edemediği beyin MR görüntüleri üretebildiği, bunun veri artırma ve doktor eğitimi gibi klinik uygulamalara katkı sağlayabileceği gösterilmiştir.

### 5.8 Kod örneği: Fashion MNIST üzerinde DCGAN

Sunucu, makalenin değil farklı bir veri kümesinin (Fashion MNIST) üzerinde çalışan bir DCGAN örneği gösterdi; batch size 32'dir. Üretici, gürültüden bir görüntü üretir; eğitilmemiş üreticinin ilk çıktısı gürültü gibi görünür.

Ayırt edici model (ekrandan, 01:50:00):

```python
discriminator = keras.models.Sequential([
    keras.layers.Conv2D(64, (5,5), (2,2), padding="same", input_shape=[28, 28, 1]),
    keras.layers.LeakyReLU(0.2),
    keras.layers.Dropout(0.3),
    keras.layers.Conv2D(128, (5,5), (2,2), padding="same"),
    keras.layers.LeakyReLU(0.2),
    keras.layers.Dropout(0.3),
    keras.layers.Flatten(),
    keras.layers.Dense(1, activation='sigmoid')
])
```

Eğitilmemiş ayırt edici, üretilen görüntü için $0{,}4984$ değerini, yani %50'nin biraz altında bir olasılık verdi (ekrandan, 01:50:00).

Eğitim döngüsü (ekrandan, 01:55:00):

```python
from tqdm import tqdm
def train_dcgan(gan, dataset, batch_size, num_features, epochs=5):
    generator, discriminator = gan.layers
    for epoch in tqdm(range(epochs)):
        print("Epoch {}/{}".format(epoch + 1, epochs))
        for X_batch in dataset:
            noise = tf.random.normal(shape=[batch_size, num_features])
            generated_images = generator(noise)
            X_fake_and_real = tf.concat([generated_images, X_batch], axis=0)
            y1 = tf.constant([[0.]] * batch_size + [[1.]] * batch_size)
            discriminator.trainable = True
            discriminator.train_on_batch(X_fake_and_real, y1)
            noise = tf.random.normal(shape=[batch_size, num_features])
            y2 = tf.constant([[1.]] * batch_size)
            discriminator.trainable = False
            gan.train_on_batch(noise, y2)
            # Üretilen görüntüleri ekrana yazdırıp doyaya kaydedelim
        display.clear_output(wait=True)
        generate_and_save_images(generator, epoch + 1, seed)

    display.clear_output(wait=True)
    generate_and_save_images(generator, epochs, seed)
```

Hoca kodu satır satır okuttu. Adımlar şöyledir:

- `gan.layers` iki katmandan oluşur: üretici ve ayırt edici. Birleşik GAN modeli, bu ikisinin ardışık (sequential) olarak bağlanmasıdır; özel bir yapısı yoktur.
- `tqdm` yalnızca konsola ilerleme çubuğu yazdırmak için kullanılır.
- Her yığın için önce `batch_size` kadar gürültü üretilir ve üreticiye verilir; üretici `batch_size` kadar görüntü üretir.
- Üretilen görüntüler gerçek yığın `X_batch` ile birleştirilir. Böylece yarısı sahte, yarısı gerçek küçük bir veri kümesi oluşur.
- `y1` bu küçük veri kümesinin etiketleridir: sahtelere 0, gerçeklere 1.
- Ayırt edici eğitilebilir yapılır ve bu veriyle eğitilir.
- Sonra yeni gürültü üretilir ve hepsi 1 olan `y2` etiketleri hazırlanır.
- Ayırt edici dondurulur (`trainable = False`) ve birleşik GAN modeli bu gürültü ve etiketlerle eğitilir. Bu adımda yalnız üretici güncellenir ve ayırt ediciye "gerçek" dedirtecek görüntüler üretmeye itilir.

Sunucu modeli 10 epok eğitti; eğitim yaklaşık 12 dakika sürdü ve sonda giysiye benzeyen görüntüler elde edildi.

## 6. PointRend: Segmentasyonu Render Gibi Düşünmek

### 6.1 Temel kavramlar

Beşinci sunum PointRend üzerineydi. Render, bilgisayar grafiğinde bir modelin görüntüye dönüştürülmesidir. Görüntü segmentasyonu ise nesnelerin sınıfını sınırlayıcı kutuyla değil, sınırlarını izleyen maskelerle belirtmektir. İki türü vardır:

- **Semantik segmentasyon:** Her pikseli bir sınıfa atar; aynı sınıftaki nesneleri ayırmaz. Bir görüntüdeki beş-altı kişinin hepsi "person" olarak maskelenir.
- **Örnek segmentasyonu (instance segmentation):** Aynı sınıftaki nesneleri de tek tek ayırır: person 1, person 2 gibi.

Örnek segmentasyonunda temel yöntem Mask R-CNN'dir. Mask R-CNN, Faster R-CNN mimarisini ve bölge öneri ağını (Region Proposal Network, RPN) kullanır, omurgası ResNet'tir. Sunucuya göre bölge önerisi beş kısımdan oluşur: RPN kafası, çapa (anchor) üretimi, gerçek etiketlerin hazırlanması, kayıp hesabı ve öneri seçimi.

### 6.2 PointRend'in fikri

PointRend, nesne ve sahnelerin yüksek kaliteli segmentasyonu için önerilmiş bir yöntemdir. Piksel etiketleme görevlerinde karşılaşılan aşırı ve yetersiz örnekleme sorununa çözüm getirir. Bir sinir ağı modülü kullanır ve uyarlamalı alt bölme (adaptive subdivision) algoritmasına dayanır.

Mask R-CNN'in varsayılan maske kafası 28×28 boyutunda kaba bir maske üretir. Bu yüzden sınırlar pürüzlü kalır; örneğin bir tenisçinin parmakları maskede görünmez. PointRend, Mask R-CNN'in maske kafasının yerine kullanıldığında çok daha ayrıntılı sonuç verir. Çıkarım sırasında tahmini yinelemeli hesaplar: her adımda düzgün bölgelerde çift doğrusal (bilinear) üst örnekleme yapar, nesne sınırlarında olması muhtemel, uyarlamalı olarak seçilmiş az sayıda noktada ise daha yüksek çözünürlüklü tahmin yapar. Çözünürlük 28×28 → 56×56 → 112×112 → 224×224 diye artar (ekrandan, 02:15:00). Omurga olarak FPN ve ResNet-50 kullanılmıştır.

### 6.3 Çıkarımda uyarlamalı alt bölme

Bu teknik bilgisayar grafiğinden gelir. Yüksek çözünürlüklü görüntü render edilirken değer yalnızca komşularından belirgin biçimde farklı olma olasılığı yüksek noktalarda hesaplanır; diğer noktalarda önceden hesaplanmış değerlerin enterpolasyonu kullanılır. PointRend de maskeyi kabadan inceye yinelemeli işler. En kaba tahmin düzenli bir grid üzerinde yapılır. Her yinelemede önceki tahmin büyütülür ve en belirsiz noktalar yeniden tahmin edilir.

Sunucu bunu bir üçgen örneğiyle anlattı. Üçgeni 2×2'lik bir gridle maskelemek istersek üçgenin değdiği 3 kareyi maskeleriz. 4×4'lük gridde, bir alt adımda, üçgenin dışında kalan kısımları maskeden çıkarabiliriz. 8×8'de maske üçgene daha çok benzemeye başlar, 16×16'da neredeyse tam bir üçgen şeklini alır. Mask R-CNN ise ilk adımdaki kaba grid gibi bir sonuçta kalabilir.

> **Ders sonrası not:** Sunucu bir yerde grid boyutlarının "düşürüldüğünü", bir yerde de büyük gridden küçüğe gidildiğini söyledi. Kastedilen, grid hücrelerinin küçülmesi, yani çözünürlüğün 28×28'den 224×224'e artmasıdır.

### 6.4 Eğitimde nokta seçimi

Eğitimde de PointRend'in nokta kafasının hangi noktalarda eğitileceği seçilmelidir. Prensipte çıkarımdaki alt bölme stratejisi kullanılabilir. Ama eğitimi verimli kılmak için bölge başına yalnızca az sayıda nokta, hafif taraflı bir stratejiyle örneklenir. Slaytta aynı kaba tahmin için farklı stratejilerle örneklenen $N = 14^2$ nokta gösterilmiştir (ekrandan, 02:20:00):

- **a) Düzenli grid (regular grid):** Noktalar düzenli aralıklarla konur.
- **b) Düzgün (uniform), $k=1, \beta=0{,}0$:** Noktalar rastgele dağılır.
- **c) Hafif taraflı (mildly biased), $k=3, \beta=0{,}75$:** Noktalar ağırlıkla sınırlarda, belirsiz bölgelerde toplanır, bir kısmı yine rastgele kalır.
- **d) Ağır taraflı (heavily biased), $k=10, \beta=0{,}75$:** Noktalar neredeyse yalnız sınırlarda toplanır.

Sunucuya göre en başarılı strateji c'dir; d'de başarı biraz düşer.

> **Ek bilgi (derste anlatılmadı):** PointRend makalesinde bu örnekleme büyük olasılıkla şöyle yapılır: önce $kN$ aday nokta düzgün dağılımla seçilir, bunlardan en belirsiz $\beta N$ tanesi alınır, kalan $(1-\beta)N$ nokta yine düzgün dağılımla eklenir. $k=1, \beta=0$ tamamen düzgün örneklemedir.

### 6.5 Nokta öznitelikleri ve nokta kafası

Seçilen her nokta için iki tür öznitelik birleştirilir:

- **İnce taneli öznitelikler (fine-grained features):** İnce ayrıntıları yakalamak için CNN öznitelik haritasından çıkarılır. Nokta koordinatları gerçel sayı olduğu için öznitelik haritası üzerinde çift doğrusal enterpolasyon yapılır. Tek bir haritadan ya da hiperkolon (hypercolumn) yöntemiyle birden çok haritadan alınabilir.
- **Kaba tahmin öznitelikleri (coarse prediction features):** İnce taneli öznitelikler bölgeye özgü bilgi içermez. İki nesnenin kutusunun örtüştüğü bir nokta, iki bölge için de aynı ince özniteliklere sahip olur; ama nokta yalnızca birinin ön planında olabilir. Bu yüzden her bölge için kaba maske tahmini de noktaya eklenir. Semantik segmentasyonda bu kaba tahmin DeepLabV3 ya da Semantic FPN'den gelebilir.

Bu birleşik öznitelik, tüm noktalarda ağırlıkları paylaşılan küçük bir çok katmanlı algılayıcıya (MLP) verilir. Bu, bir grafik evrişimine ya da PointNet'e benzer. Segmentasyon etiketi tahmin edildiği için standart segmentasyon kayıplarıyla eğitilebilir.

### 6.6 Deneyler

Maskeler ortalama kesinlik (Average Precision, AP) ile değerlendirilmiştir. PointRend, 4× conv maske kafasının (standart Mask R-CNN kafası) aksine 224×224 çıktı üretebilir (ekrandan, 02:25:00):

| Maske kafası | Çıktı çözünürlüğü | FLOPs | Aktivasyon sayısı |
|---|---|---|---|
| 4× conv | 28×28 | 0,5B | 0,5M |
| 4× conv | 224×224 | 34B | 33M |
| PointRend | 224×224 | 0,9B | 0,7M |

Yani standart kafayı 224×224'e çıkarmak maliyeti yaklaşık 68 kat artırırken, PointRend aynı çözünürlüğü 28×28 kafasına yakın bir maliyetle sağlar.

> **Ders sonrası not:** Sunucu FLOPs'u "kesişim üzerine birleşim işlem sayısı" diye açıkladı. Doğrusu, kayan noktalı işlem sayısıdır; slayttaki şekil altyazısında da çarpma-ekleme sayısı olarak geçer. Sayının düşük olması daha az hesaplama demektir.

Diğer bulgular:

- Daha yüksek çıktı çözünürlüğü AP'yi artırır. Her alt bölme adımındaki nokta sayısını artırmanın getirisi hızla doyar, ama karmaşık nesnelerde görsel kalite artmaya devam eder.
- Cityscapes ve COCO üzerinde PointRend, örnek segmentasyonunda Mask R-CNN'den daha başarılıdır.
- Kutu başına $14^2$ nokta ile eğitim varsayılandır; $7^2$, $28^2$ ya da $56^2$ de denenmiştir. Tamamen düzgün ya da düzenli grid örnekleme daha kötü sonuç verir; hafif taraflı örnekleme (c) en iyi sonucu vermiştir.
- R50-FPN, R101-FPN ve X101-FPN omurgalarının hepsinde ve daha uzun eğitimde PointRend daha başarılıdır.
- Semantik segmentasyonda DeepLabV3'e ve Semantic FPN'e PointRend eklendiğinde başarı artar ve sınırlar daha düzgün çıkar.

### 6.7 Kod

Sunucu Detectron2 kütüphanesini kurup kendi bilgisayarında Jupyter'de çalıştırdığı bir defter gösterdi (ekrandan, 02:30:00):

- COCO veri kümesinden bir uçak görüntüsü girdi olarak indirilir.
- Bir Detectron2 config dosyası ve `DefaultPredictor` oluşturulur. Önce standart bir Mask R-CNN modeli (`mask_rcnn_R_50_FPN_3x`, skor eşiği 0,5) ile tahmin yapılır.
- Aynı görüntü PointRend ile işlenir. Mask R-CNN'in uçak kuyruğu çevresinde dalgalı bir sınır çizdiği, PointRend'in ise kuyruğa tam oturan bir maske ürettiği görülür.
- Nokta örnekleme süreci görselleştirilir: eğitimde kaba tahminin belirsiz olduğu noktalar seçilir; `oversample ratio` ve `importance sample ratio` parametreleriyle bu seçim değiştirilebilir.
- Çıkarımda tahmin 7×7'lik kaba bir maskeden başlar, sonra 28×28, 56×56, 112×112 ve 224×224'e çıkar. 7×7'de neresinin maskeli olduğu belli değildir; adım adım uçağın kenarları belirginleşir, 224×224'te en belirgin şeklini alır.

## 7. Çoklu Nesne Takibi ve CenterTrack

### 7.1 Takibin zorlukları ve veri kümeleri

Son sunum, çoklu nesne takibi (multi-object tracking, MOT) alanında 2020'de çıkan CenterTrack çalışması üzerineydi. Sunucu önce alanın gelişimini anlattı.

Takipteki başlıca zorluklar:

- **Hız:** Takip algoritmalarının çoğunlukla gerçek zamanlı çalışması gerekir.
- **Arka plan:** Tespit kutusunun içine arka planın çok girmesi işi zorlaştırır.
- **Örtüşme (occlusion):** Aynı sınıftan iki nesne birbirini kapatabilir. Bu da kimlik değişimine (ID switch) yol açar. Takibin asıl amacı, her benzersiz nesneye ayrı bir kimlik atayıp nesne kareden çıkana kadar doğru takip etmektir.

Başlıca veri kümeleri:

- **MOT:** Yalnız insanlar vardır; sabit kamerayla çekilmiş kalabalık yaya görüntüleridir. Çalışmaların çoğu bu veri kümesi üzerinde yapılır.
- **KITTI:** İnsanlar ve araçlar.
- **UA-DETRAC:** Yalnız araçlar.
- **TAO:** Yaklaşık 1200 sınıflı, çok büyük (sunucuya göre yaklaşık 400 GB) bir veri kümesi; eğitimi zor olduğu için az çalışılır.

### 7.2 Başarı ölçütleri

**IoU (Intersection over Union).** Takipte, takipçinin bir sonraki kare için tahmin ettiği kutu ile tespitten gelen kutunun örtüşmesi karşılaştırılır. Örtüşmeye bir eşik konur. IoU yalnız başarı ölçümünde değil takibin kendisinde de kullanılır: Kalman filtresi gibi bir hareket tahminiyle bulunan konumun önceki nesneyle yüksek oranda örtüşmesi beklenir.

**MOTA (Multiple Object Tracking Accuracy).** Hem tespit hem takip başarısını ölçer (ekrandan, 02:40:00):

$$\text{MOTA} = 1 - \frac{\sum_t (FN_t + FP_t + IDS_t)}{\sum_t GT_t}$$

- Kaçırılan tespit: gerçek etikette (ground truth) var ama tespit algoritması bulamamış.
- Yanlış pozitif: gerçek etikette yok ama algoritma tespit etmiş. Örneğin bir şemsiyeye insan denirse, şemsiye kareden çıkana kadar takip edilir.
- Uyuşmazlık (mismatch, IDS): gerçek etiketteki kimlik ile tahmin edilen kimlik uyuşmuyor.
- $GT$: gerçek nesne sayısı.

Bütün hatalar toplanıp gerçek nesne sayısına bölünür ve 1'den çıkarılır. MOTA yüksekse takip başarılı sayılır; literatürdeki tablolar genelde MOTA'ya göre sıralanır. Sunucu yine de MOTA'yı biraz "sallantılı" bir ölçüt olarak gördüğünü söyledi.

> **Ders sonrası not:** Slaytta FN "False Negative", FP ise "Missing Detection" diye yazılmıştı. Doğrusu: FN (false negative) kaçırılan tespittir (missing detection), FP (false positive) ise yanlış alarmdır. Sunucunun sözlü anlatımı doğruydu.

**MOTP (Multiple Object Tracking Precision).** Takipten çok tespitin başarısını ölçer. Gerçek kutu ile tespit kutusu arasındaki IoU uzaklıklarının toplamı, doğru eşleşme sayısına bölünür. Uzaklık kullanıldığı için bu tanımda MOTP'nin düşük olması daha iyidir.

**Mostly tracked / partially tracked / mostly lost.** Bir kişi 100 kare boyunca görüntüdeyse ve ona bir kimlik atanmışsa:

- Kimlik en az 80 karede (en az %80) değişmeden kalıyorsa **mostly tracked**,
- %20 ile %80 arasında korunuyorsa **partially tracked**,
- %20'den az takip edilebiliyorsa **mostly lost**'tur.

İlk iki değerin yüksek, mostly lost'un düşük olması istenir. Sunucuya göre mostly tracked, MOTA'dan daha önemli bir ölçüttür.

### 7.3 İki yaklaşım

Kutu, nokta ve güven skorlarını kullanarak kareler arasında eşleştirme yapan algoritmalara çoklu nesne takibi algoritmaları denir. Günümüzdeki çalışmalar ikiye ayrılır:

- **Tespit ile takip (tracking-by-detection):** Aslında "tespitten sonra takip"tir. Tespit algoritması ayrı bir modül olarak çalışır ve kutuları güven değerleriyle verir. Sonra bu kutular eşleştirme (association) ile birleştirilir ve kimlik atanır.
- **Ortak tespit ve takip (joint detection and tracking):** Baştan sona tek bir ağ kurulur. Ağa ardışık iki kare verilir, ağ hem tespit kutularını hem kimlikleri döndürür.

### 7.4 Tespit ile takip: SORT, DeepSORT ve diğerleri

**SORT.** Yalnız hareket tahmini (motion prediction) üzerinden çalışır. Kutunun içinden öznitelik çıkarmaz. Kalman filtresiyle tahmin edilen sonraki konumu tespitten gelen kutuyla karşılaştırır; örtüşme yüksekse aynı kimliği, değilse yeni bir kimlik verir.

**DeepSORT.** SORT'tan bir yıl sonra aynı konferansta yayımlanmıştır ve bütün algoritmaların kendini karşılaştırdığı temel algoritmadır. Tespitten gelen kutuların hepsi MARS Re-ID veri kümesine göre 64×128 boyutuna getirilir ve hepsinden öznitelik çıkarılır. Öznitelikler arasındaki uzaklığa kosinüs benzerliğiyle bakılır ve benzer olanlar önce bu yolla eşleştirilir. Bunu Kalman ile hareket tahmininin üstüne eklenmiş bir katman gibi düşünmek gerekir: yüksek güvenli kutular önce görünüm öznitelikleriyle, eşleşmeyenler Kalman ile eşleştirilir, böylece daha sağlam bir sistem kurulur.

**UniTrack (2021).** Öznitelik çıkarmak için ResNet kullanır. Uzaklık için kosinüs yerine yazarların geliştirdiği bir yeniden yapılandırma benzerliği ölçütünü (reconstruction similarity metric, RSM) kullanır. Basit bir dikkat mekanizması vardır: bir sonraki karede bir kişinin yalnız belden yukarısı tespit edilebildiyse, önceki kutuda da aynı bölgeler karşılaştırılır. Kutu küçülse de örtüşen yerlerin uzaklığına bakılır.

**ByteTrack (2021).** SORT ile aynı yapıyı kullanır, ama tespit tarafını geliştirir. Görünürlüğü düşük insanların kutuları da tam tahmin edilince eşleştirme kolaylaşır.

### 7.5 Tespit ile takibin genel mimarisi

Sunucunun kendi çizdiği şemada adımlar şöyledir (ekrandan, 02:45:00):

- Kareye nesne tespiti (object detection) uygulanır. Tespit edilen $N$ nesne, öznitelik ağının girdisine göre $N \times w_{\text{resized}} \times w_{\text{resized}}$ boyutuna getirilir.
- Bir öznitelik çıkarma ağı (ResNet ya da bir Re-ID ağı) her kutu için öznitelik vektörü çıkarır: $N \times \text{feat\_dim}_1 \times \text{feat\_dim}_2 \times \dots$
- Öznitelik uzaklıkları (feature distances) ve Kalman IoU uzaklıkları (Kalman IoU distances) eşleştirme (association) modülüne verilir.
- Eşleştirme modülü kimlikleri (output IDs) üretir. Öznitelikleri eşleşen kutulara aynı kimlik verilir, eşleşmeyenler Kalman ile tahmin edilen konuma göre örtüşme uzaklığıyla eşleştirilir.

Öznitelik boyutu kullanılan benzerlik ölçütüne bağlıdır. Kosinüs benzerliğinde, örneğin 15 kutu varsa 15×512 boyutlu bir öznitelik matrisi çıkarılabilir.

**Kalman filtresi.** 1960'ta önerilmiş bir filtredir ve takipte hareket tahmini için kullanılır. Hiç öznitelik kullanmadan da yalnız Kalman ile eşleştirme yapılabilir. Temeli sabit hız (constant velocity) varsayımıdır: bir insan sağa doğru belli bir hızla yürüyorsa sonraki karedeki yeri tahmin edilebilir. Filtre bir belirsizlik (kovaryans) matrisiyle başlar. Tahmin edilen durum kutunun merkez koordinatları $(x, y)$, en-boy oranı $a$ ve yüksekliği $h$ ile bunların hızlarıdır. Kişi kameradan uzaklaşıyorsa kutu küçülür, yaklaşıyorsa büyür; bu yüzden boyutlar da tahmin edilir. Hareket sabit hızlıysa tahmin başarılı, tutarsızsa başarısız olur.

Çevrimiçi (online) yöntemlerde eldeki bilgi önceki kare ve oradaki tespitlerdir. Kalman, önceki karedeki bilgilerle bütün kutuların şu anki yerini tahmin eder. Şu anki karede de tespit algoritması çalıştırılır. Tespit kutuları ile tahmin kutuları arasındaki IoU uzaklığına bakılır ve en çok örtüşen tespite önceki karedeki kimlik verilir.

DeepSORT mimarisinde tespit için YOLOv4 yazılmıştır, ama YOLO, SSD ya da Faster R-CNN gibi herhangi bir tespit algoritması kullanılabilir. Önemli olan tespit kutularının gelmesidir, çünkü tespit ile takip yapan bütün algoritmalar bir tespit modülüne ihtiyaç duyar. Ardından Kalman tahmini ile derin görünüm tanımlayıcısının (deep appearance descriptor), yani öznitelik vektörlerinin listesine bakılarak eşleştirme yapılır.

### 7.6 Ortak tespit ve takip

Bu yaklaşım, iki adımda çalışan algoritmaların dezavantajlarından yola çıkılarak ortaya atılmıştır; ilk örneği JDE (Joint Detection and Embedding) algoritmasıdır. Tespit ve takip ayrı modüller olursa birinin başarısı diğerine bağlanır: tespit bütün kutuları bulamıyorsa takip de bulamaz. Ayrıca iki ayrı sinir ağı çalıştırıldığı için (biri tespit, biri öznitelik çıkarma) hız yaklaşık yarıya düşer. Bunu ortadan kaldırmak için tek bir ağ kurulur. Ağa tek kare değil ardışık iki kare verilir, ağ hem kutuları hem kimlikleri döndürür. Bu alandaki en başarılı modeller JDE, CenterTrack ve FairMOT'tur (ekrandan, 02:50:00).

### 7.7 CenterTrack

CenterTrack, daha önce yayımlanmış bir tespit yöntemine (CenterNet, merkez noktası tespiti) dayanır. Bu yöntem tespiti anahtar noktalar (keypoint) üzerinden yapar: önce nesnelerin merkez noktası tahmin edilir, sonra bu merkezden regresyonla kutuya genişletilir. CenterTrack'e ardışık iki kare verildiği için ağ, her merkez için bir de **offset** değeri tahmin eder. Offset, optik akış gibi, nesnenin bir sonraki karede ne kadar ve hangi yöne ilerleyeceğini gösterir. Eşleştirme bu offset üzerinden yine basit bir uzaklıkla yapılır.

Bu yöntem eğitimde takip çıktılarını da kullanır (tracking-conditioned detection). Yalnız nesnelerin sınıfları değil hareket yönleri de tespit kısmına verilir; böylece tespit algoritması bir süre sonra nesneyi hangi tarafta arayacağını da öğrenir.

En büyük dezavantajı, yalnız ardışık iki kareye bakmasıdır. Nesne kareden çıkıp geri döndüğünde ya da 2-3 kare boyunca kaybedildiğinde, önceki karede olmadığı için aynı kimliği veremez. Yani uzun menzilli eşleştirmeyi göz ardı eder. DeepSORT'ta ise takip edilen kutuların son 100 karedeki öznitelikleri saklanır ve şu anki kare bunların hepsiyle karşılaştırılır. Bu sayede 30 FPS'lik bir videoda kişi 3 saniye kaybolsa bile ona aynı kimlik verilebilir. Sunucuya göre aynı kare içinde de tespit bir kişiyi kısa süre kaçırırsa CenterTrack'te kimlik değişecektir; bu da takibin en önemli işinin yapılamaması demektir.

### 7.8 Karşılaştırma ve sonuç

MOT16 ve MOT17 tablolarında DeepSORT (2017), CenterTrack ve FairMOT karşılaştırıldı. Sunucunun tabloyu aldığı tarihte en başarılı model FairMOT'tu; o tarihten sonra ByteTrack yayımlanmıştır. FairMOT da aynı fikre dayanır: ardışık iki kare ve arkasında merkez noktası tespiti. Sunucuya göre CenterTrack, kareden çıkıp giren ya da kare içinde kaybolan nesneleri kapsamadığı için pratikte çok kullanışlı değildir. Hem ortak tespit ve takip alanında CenterTrack'ten, hem tespit ile takip alanında DeepSORT'tan daha başarılı algoritmalar vardır.

Sunucunun vardığı sonuç şuydu: takibin belki de en önemli parçası tespittir. Tespit iyiyse takip iyi olur, kötüyse ne yapılırsa yapılsın başarılı olunamaz. İyi bir öznitelik çıkarma ağı hem sınıflar arası hem sınıf içi uzaklığı ayırt edebildiği için takibe çok yardımcı olur. Takipten beklenen, hem insanları araçlardan ve hayvanlardan, hem de insanları birbirinden ayırabilmesidir; yani içinde bir yeniden tanıma (re-identification) görevi vardır.

### 7.9 Demo

Sunucu, COCO üzerinde eğitilmiş ön eğitimli ağırlıklarla CenterTrack'i YouTube'dan alınmış bir yaya caddesi videosu üzerinde çalıştırdı (ekrandan, 02:55:00). COCO'nun 80 sınıfı modelde vardır; yazarlar MOT için yalnız insanları tespit eden ağırlıklar da yayımlamıştır. Ekranda her kişinin üstünde kimliği (person60, person61 gibi) ve merkez noktasındaki offset ile hareket yönü görünüyordu. Bir kişinin önünden başka biri geçip onu bir süre kapatırsa kimliğin değiştiği görülür. Model çok az görünen insanları bile tespit edebiliyordu ve yaklaşık 27 FPS ile gerçek zamanlı çalışıyordu.

## 8. Sunum Hazırlama Üzerine Hocanın Önerileri

Hoca sunumlar boyunca iki genel öneri verdi.

Birincisi, birçok makaleyi hızla geçmek yerine tek bir makaleye yoğunlaşıp onu düzgün anlatmak gerekir. PyTracking sunumunda altı model art arda geçilince hoca, dinleyenlerin pek bir şey anlamadığını, altı makaleyi birden incelemenin de zor olduğunu söyledi.

İkincisi, sunum, bir konuyu insanlara kısaca anlatmak içindir. Makaleden paragraf paragraf kopyalanan slaytlar anlatmayı kolaylaştırmaz, zorlaştırır; dinleyici sunum sırasında paragraf okuyamaz.

> **Hocanın vurgusu:** Sunumda "7×7 kuralı" iyi bir ölçüdür: bir slaytta en çok yedi cümle, her cümlede en çok yedi kelime. Mümkünse olay vurucu resimlerle anlatılmalıdır.

Hoca ayrıca sunumlarda kodun gerçekten çalıştırılmasını ve çıktının gösterilmesini istedi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:29:57): ABINet'in ICDAR 2015'teki %86,9 başarısı nasıl hesaplanıyor? Harf harf mi, yoksa kelimenin tamamen doğru tahmin edilmesi mi gerekiyor?

> **Cevap (derste verildi):** Kelime düzeyinde birebir eşleşme gerekir. Örneğin doğru kelime "AB" ise "AC" tahmini yanlış sayılır. Yalnız tam eşleşen tahminler doğru (correct) sayılır ve doğruluk bu şekilde hesaplanır.

**Soru 2** (derste sözlü, 01:25:17): SlowFast'in örnek çıktısında etiketlerin yanındaki 0,98, 0,97 gibi değerler nedir?

> **Cevap (derste verildi):** Modelin, o kişinin o hareketi yaptığına dair tahmin olasılığıdır. Örneğin bir kişi için "stand" %98, bir başkası için "watch person" %82 gibi. Sunucuya göre görselleştirmede büyük olasılıkla yalnız belli bir eşiğin üstündeki olasılıklar yazdırılmıştır.

**Soru 3** (derste sözlü, 01:26:43): SlowFast'te iki yolun her biri ayrı bir kayıp mı döndürüyor, yoksa bir noktada birleştirilip tek kayıpla mı eğitiliyor?

> **Cevap (derste verildi):** Yavaş ve hızlı yoldan alınan çıktılar havuzlanıp tek bir öznitelik vektörü olarak tam bağlı katmana verilir. Sınıflandırma tek bir model çıktısıymış gibi yapılır.

**Soru 4** (derste sözlü, 01:27:39): SlowFast'te düşük kare hızlı yol ne yapmaya çalışıyor, yüksek kare hızlı yol ne yapmaya çalışıyor?

> **Cevap (derste verildi):** Düşük kare hızlı (yavaş) yol nesne tanımaya, yani uzaysal özelliklere odaklanır; nesneyi tanımak için o saniyedeki bütün karelere bakmak gerekmez. Yüksek kare hızlı (hızlı) yol hareketi, yani zamansal özellikleri bulur; bunun için daha çok kare gerekir. Ama renk gibi bütün bilgilere gerek olmadığı için kanal sayısı düşük tutulur ve maliyet azalır. Örneğin 64 karelik bir saniyede yavaş yol 4, hızlı yol 32 kareye bakar.

**Soru 5** (derste sözlü, 01:35:35): Bir olasılık dağılımında beklenen değerin denklemi nedir? GAN kaybındaki $\mathbb{E}$ nasıl okunur?

> **Cevap (derste verildi):** Kesikli bir rastgele değişken için $E[X] = \sum_{i=1}^{k} x_i p_i$ ve bir $g$ fonksiyonu için $E[g(X)] = \sum_{i=1}^{k} g(x_i) p_i$'dir. GAN kaybında $\mathbb{E}_{x \sim p_r}[\log D(x)]$, bütün $x$ değerleri için $\log D(x)$'in $p_r(x)$ ile çarpılıp toplanmasıdır. Olasılıklar eşitse bu, aritmetik ortalamadır.

**Soru 6** (ekrandan, 01:40:00): Hilesiz altı yüzlü bir zar atılıyor. Üstte gelen sayı $X$ olsun. $X$'in beklenen değeri nedir?

> **Cevap (ekranda verildi):** Her değerin olasılığı $1/6$'dır. $E[X] = 1\cdot\frac{1}{6} + 2\cdot\frac{1}{6} + 3\cdot\frac{1}{6} + 4\cdot\frac{1}{6} + 5\cdot\frac{1}{6} + 6\cdot\frac{1}{6} = \frac{21}{6} = 3{,}5$. Zar çok kez atılıp ortalama alınırsa, atış sayısı arttıkça ortalama 3,5'e yakınsar (büyük sayılar yasası).

**Soru 7** (derste sözlü, 01:50:10): GAN kodunda ilk adımda üretilen gürültü gibi görüntü nedir? Burada üretici kullanılıyor mu?

> **Cevap (derste verildi):** Evet, üretici kullanılıyor. Üretici bir girdi-çıktı ağıdır, bu yüzden bir girdiye ihtiyaç duyar; bu girdi gürültüdür. Eğitilmemiş üreticinin gürültüden ürettiği görüntü de gürültü gibi görünür. Eğitim ilerledikçe üretici bu gürültülerden anlamlı görüntü oluşturmayı öğrenir. Gürültü, üreticinin başlangıç noktası gibi düşünülebilir.

**Soru 8** (derste sözlü, 01:53:59; ekrandan, 01:55:00): Eğitim döngüsündeki `y1 = tf.constant([[0.]] * batch_size + [[1.]] * batch_size)` satırı ne üretiyor?

> **Cevap (derste verildi):** Ayırt edicinin eğitileceği küçük veri kümesinin etiketlerini üretir. `X_fake_and_real` içinde önce `batch_size` tane sahte, sonra `batch_size` tane gerçek görüntü vardır. Buna göre ilk `batch_size` etiket 0 (sahte), sonraki `batch_size` etiket 1 (gerçek) olur.

**Soru 9** (derste sözlü, 01:57:03): Döngüde neden iki ayrı eğitim yapılıyor? Önce ayırt edici, sonra GAN'ın tamamı mı eğitiliyor?

> **Cevap (derste verildi):** Evet. Önce ayırt edici sahte ve gerçek görüntülerle eğitilir. Sonra ayırt edici dondurulur ve üretici ile ayırt edicinin birleşimi olan GAN modeli, hepsi 1 etiketli gürültüyle eğitilir. Bu ikinci adımda yalnız üretici güncellenir.

**Soru 10** (derste sözlü, 02:45:45): Çoklu nesne takibinde öznitelik vektörleri özel bir algoritmayla mı yoksa sinir ağıyla mı çıkarılıyor?

> **Cevap (derste verildi):** Sinir ağıyla. 2021 çalışmalarının çoğunda ResNet-18, 50 ya da 101 gibi sınıflandırma ağlarının son katmanı çıkarılıp öznitelik çıkarma kısmı kullanılır. Ya da insan veya araç için eğitilmiş Re-ID ağlarının öznitelikleri arasındaki uzaklığa bakılır.

**Soru 11** (derste sözlü, 02:47:05): Takip şemasındaki eşleştirme (association) modülü ne yapıyor?

> **Cevap (derste verildi):** Uzaklıkları hesaplayıp eşleştirme yapar. Sunucuya göre bu açgözlü (greedy) bir eşleştirmedir: uzaklığı en düşük olanlar eşleştirilir.

> **Ders sonrası not:** CenterTrack gerçekten açgözlü eşleştirme kullanır. SORT ve DeepSORT ise büyük olasılıkla atamayı Macar algoritmasıyla (Hungarian algorithm) yapar; DeepSORT buna önce yakın zamanda görülen izleri eşleştiren kademeli bir eşleştirme ekler.

**Soru 12** (derste sözlü, 02:55:51): CenterTrack demosu gerçek zamanlı mı çalışıyor?

> **Cevap (derste verildi):** Evet. Sunucunun makinesinde yaklaşık 27 FPS ile çalışıyordu; bu gerçek zamanlı sayılır.

## Dersin Toparlaması

Bu oturumda bilgisayarla görmenin farklı alt alanlarından altı çalışma incelendi. ABINet, sahne metni tanımada görsel tahmini bağımsız eğitilmiş bir dil modeliyle düzeltmenin ve iki kaynağı öğrenilen bir kapıyla birleştirmenin gücünü gösterdi. PyTracking, tek nesne takibinde KeepTrack'ten ATOM'a uzanan bir model ailesini ortak bir çerçevede topladı. SlowFast, videoda uzay ve zamanı farklı kare hızlarında çalışan iki yolla ayırarak hareket tanımayı ucuza yapmanın yolunu gösterdi. GAN sunumu üretici-ayırt edici oyununu ve bunun tıbbi görüntü üretimindeki karşılığını anlattı. Hoca da bu sırada kayıp fonksiyonundaki beklenen değer gösterimini olasılıkla ağırlıklandırılmış toplam olarak açıkladı. PointRend, segmentasyonu bir render problemi gibi ele alıp hesaplamayı yalnız belirsiz sınır noktalarına harcayarak düşük maliyetle yüksek çözünürlüklü maske üretti. CenterTrack sunumu ise çoklu nesne takibinin ölçütlerini, tespit ile takip yaklaşımını, Kalman filtresini ve ortak tespit-takip modellerini özetledi.

Sunumların ortak dersi şudur: her yöntemde bir bileşenin başarısı ötekine bağlıdır. Takipte tespitin, ABINet'te görme modelinin, PointRend'de kaba maskenin kalitesi sonucu belirler. Hocanın sunum önerileri de bir makaleyi derinlemesine anlamanın ve kısa, görsel slaytlarla anlatmanın önemini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
