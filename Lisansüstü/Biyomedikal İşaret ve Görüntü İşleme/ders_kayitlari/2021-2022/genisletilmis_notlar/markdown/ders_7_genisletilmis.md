# Ders 7 Genişletilmiş Notu: Proje İlerleme Sunumları: Beyin MR, Metrik Öğrenme, PanNuke, Mamografi, SCG-Net ve Meme MR

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. Beyin MR sınıflandırması: ince ayar ve bölütleme önerisi
- 3. Derin metrik öğrenme ile histopatolojik görüntü sınıflandırması
- 4. PanNuke veri seti: doku tipi ve hücre tipi
- 5. Graf evrişim ağları ile PanNuke denemesi ve görev seçimi
- 6. Mamografide kitle sınıflandırması (MIAS)
- 7. SCG-Net ile hücre çekirdeği bölütlemesi
- 8. Duke meme MR veri seti ile sınıflandırma
- 9. Sonuçların raporlanması: k katlı çapraz doğrulama
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu ders, önceki iki haftada süren dönem projesi ilerleme oturumlarının son kısmıdır ve çevrim içi (Zoom) yapıldı. Öğrenciler sırayla ekran paylaşarak bir haftada yaptıklarını gösterdi: yazdıkları kodlar, eğitim çıktıları, karışıklık matrisleri, okudukları makaleler. Hoca her sunumdan sonra veri seti seçimi, yöntem ve sonuçların nasıl raporlanacağı üzerine yönlendirme yaptı. Bu notta sunumların teknik içeriği ve hocanın geri bildirimleri, sunanların adları olmadan aktarılmıştır. Ortak çerçeve önceki derslerdeki gibidir: önce hazır (önceden eğitilmiş) ağlarla transfer öğrenmesi yapılarak bir temel sonuç alınır, sonra farklı ağlar karşılaştırılır ve sonuçlar k katlı çapraz doğrulamayla verilir.

## 2. Beyin MR sınıflandırması: ince ayar ve bölütleme önerisi

### 2.1 MobileNetV2 ile ince ayar

İlk sunum, önceki haftada transfer öğrenmesiyle yaklaşık %30'da kalan beyin MR sınıflandırmasının devamıydı. Bu hafta MobileNet'in bazı kısımları eğitilebilir yapıldı, bazı kısımları kilitli (dondurulmuş) bırakıldı. Bu işleme ince ayar (fine tuning) denir. Özellikle son katmanlar eğitime açılınca ağın bir kısmı öğrenmeye başladı ve başarım %80'in üzerine, MobileNetV2 ile yaklaşık %80-81 bandına çıktı. Hangi katmanların eğitilmesi gerektiği daha iyi belirlenirse başarımın daha da artabileceği düşünülüyor.

> **Ek bilgi (derste anlatılmadı):** Önceden eğitilmiş bir ağda ilk katmanlar kenar, doku gibi genel öznitelikleri, son katmanlar ise eğitildiği veri setine özgü öznitelikleri öğrenir. Bu yüzden ince ayarda genellikle ilk katmanlar dondurulur, son katmanlar yeni veriye göre yeniden eğitilir. Tıbbi görüntüler doğal görüntülerden farklı olduğu için son katmanları eğitmek çoğu zaman belirgin bir kazanç sağlar.

### 2.2 Hazır kodlardaki başarım iddiaları

Öğrencinin başlangıçta temel aldığı Kaggle'daki hazır bir CNN kodu %93 başarım bildiriyordu. İnceleme sonunda bu değerin eğitim (training) doğruluğu olduğu, kodun gerçek test başarımının yaklaşık %50'de kaldığı görüldü. Yani bildirilen sayı gerçek bir başarım değildi.

Yaklaşık 100 epokluk eğitimde test seti doğrulama verisi olarak verilip gidişat izlendi; bazı epoklarda %94'e kadar test başarımı görüldü. Doğru anda geri çağırma (callback) ile eğitimi kesip o noktadaki model kullanılırsa bu başarıma ulaşılabileceği düşünülüyor. İlk iterasyonlarda başarımın kötü ilerlemesinin nedeni verinin karıştırılmamasıydı (shuffle); karıştırma yapılınca düzeldi.

<!-- BELİRSİZ: Eğitim ve test örneği sayıları altyazıda çelişkili: önce eğitimde 2800 örnek, sonra toplam 2400 eğitim ve yaklaşık 300-400 test denmiş. -->

**Soru (hoca):** K katlı çapraz doğrulama yapıp sonuçların ortalamasını aldın mı? **Cevap:** Çapraz doğrulama yapılmamış, yalnız veri karıştırılmış. Hoca k katlı çapraz doğrulama yapılıp ortalamasına bakılmasını istedi.

> **Ders sonrası not:** Test setini doğrulama verisi olarak izleyip en iyi epokta durmak, büyük olasılıkla test setine göre model seçmek anlamına gelir ve test başarımını iyimser gösterir. Durdurma kararı ayrı bir doğrulama kümesiyle verilmeli, test seti yalnız en sonda kullanılmalıdır.

### 2.3 Bölütlemeyi ön işleme olarak kullanmak

Öğrenci, sınıflandırma iyi gitmezse bölütlemeye geçme seçeneğini araştırmaya başlamıştı. Hoca ikisini birleştiren bir akış önerdi:

- BraTS 2021 veri setiyle (bölütleme maskeleri içerir) bir bölütleme modeli eğitilir. U-Net ve U-Net++ için internette ve GitHub'da çok sayıda hazır uygulama vardır; özgün bir bölütleme yaklaşımı gerekmez, iyi bölütleme yapan hazır kod kullanılabilir.
- Eğitilen bölütleme modeli öğrencinin kendi veri setine (bölütleme maskesi yok) uygulanır; beynin, yani kafatası içinin bulunduğu bölge bulunur ve çevresinden belirli büyüklükte bir bölge alınır. Böylece veri bir anlamda temizlenir; ön işleme de derin öğrenmeyle yapılmış olur.
- Bu bölgeler sınıflandırıcıya giriş olarak verilir. MobileNet dışında Inception, Xception, NASNet, DenseNet, ResNet gibi transfer öğrenme ağları denenip hepsinin karşılaştırmalı sonucu verilir.

Ekranda BraTS 2021 verisinin `.tar` arşivleri olarak indirildiği görülüyor (ekrandan, 00:10:00). Arşivlerin içinde NIfTI (`.nii`, nörolojik görüntü biçimi) dosyaları vardır. Hoca bu biçimi açan araçların bulunduğunu, gerekirse başka bir ortamda açılıp Keras'a aktarılabileceğini söyledi.

## 3. Derin metrik öğrenme ile histopatolojik görüntü sınıflandırması

### 3.1 Yöntemin mantığı

İkinci sunumun konusu derin metrik öğrenme (deep metric learning) ile görüntü sınıflandırmasıydı. Öğrenci önceki veri setinde iyi sonuç alamadığı için PanNuke veri setine geçti.

Normal eğitimde `model.fit` fonksiyonuna $X$ (görüntüler) ve $Y$ (etiketler) verilir. Metrik öğrenmede ise her sınıftan iki görüntü verilir ve ağ, aynı sınıftan gelen görüntülerin temsilleri birbirine yakın olacak biçimde güncellenir. Görüntüler çok boyutludur; benzerliği hesaplamak için ağ her görüntüyü 16 birim uzunluğunda bir vektöre dönüştürür. Eğitimde bu vektörlerin benzerlikleri hesaplanarak bir benzerlik matrisi oluşur; aynı sınıfa ait görüntüler birbirine yaklaştırılır, farklı sınıflarınkiler uzaklaştırılır.

### 3.2 Veri üreteci

Keras'ın `Sequence` sınıfı aşırı yüklenerek (override) her yığında her sınıftan bir çapa (anchor) ve bir pozitif örnek üreten bir veri üreteci yazıldı. Ekrandaki kod (ekrandan, 00:20:00):

```python
class AnchorPositivePairs(keras.utils.Sequence):
    def __init__(self, num_batchs):
        self.num_batchs = num_batchs

    def __len__(self):
        return self.num_batchs

    def __getitem__(self, _idx):
        x = np.empty((2, num_classes, IMG_SIZE, IMG_SIZE, 3), dtype=np.float32)
        for class_idx in range(num_classes):
            examples_for_class = class_idx_to_train_idxs[class_idx]
            anchor_idx = random.choice(examples_for_class)
            positive_idx = random.choice(examples_for_class)
            while positive_idx == anchor_idx:
                positive_idx = random.choice(examples_for_class)
            x[0, class_idx] = x_train[anchor_idx]
            x[1, class_idx] = x_train[positive_idx]
        return x
```

Çıktı dizisinin ilk ekseni çapa/pozitif ayrımıdır, ikinci ekseni sınıflardır: yığının her satırında her sınıftan bir çapa ve ondan farklı bir pozitif görüntü bulunur. `class_idx_to_train_idxs` sözlüğü, her sınıfa ait eğitim örneklerinin indekslerini tutar. Eğitimin nasıl yapılacağı, `keras.Model`'den türetilen ve `train_step` yöntemi yeniden yazılan bir `EmbeddingModel` sınıfında tanımlanmıştır.

### 3.3 Sonuçlar

İlk veri setinde kayıp hiç azalmadı, model öğrenmeye başlamadı. Sorunun veride mi modelde mi olduğunu anlamak için model CIFAR-10 ile denendi: kayıp azaldı ve sınıflandırma doğru yapıldı; epok sayısı arttıkça başarı da artıyordu. Bu deneme yalnız modelin çalıştığını görmek içindi.

Testte şu yol izlendi: eğitimden sonra model her görüntüye bir vektör veren hale gelir. Eğitim ve test görüntüleri modele yeniden verilip vektörleri bulundu. Her test görüntüsü için en yakın 50 eğitim vektörü (KNN, en yakın komşular) bulunup bu komşuların çoğunluk sınıfı test görüntüsüne atandı; ardından karışıklık matrisi oluşturuldu. PanNuke'ün birinci katlamasında (fold) 19 sınıfta yaklaşık %50 başarım alındı. Veri seti dengesizdir: meme ve kolon görüntüleri çok fazladır. PanNuke üç katlama halinde yayımlanmıştır; üç katlama birleştirilerek de deneme yapıldı.

Hoca, sınıflandırılan şeyin hücre tipi değil dokunun alındığı organ (adrenal, mesane, meme, serviks vb.) olduğunu netleştirdi. Bu dokular birbirinden çok iyi ayrışmayabilir. Bu yüzden aynı tipte verilerden oluşan ve az sınıflı bir veri seti önerdi: kolorektal kanser (CRC) histopatoloji veri setleri.

### 3.4 Önerilen veri setleri

Hoca ekranında Warwick Üniversitesi TIA (Tissue Image Analytics) merkezinin CRC-TP veri seti sayfasını gösterdi (ekrandan, 00:30:00). Sayfadaki özete göre, kanser histolojisi görüntülerinde dokuları hücresel bileşimlerine göre sınıflandırma, tümör mikroçevresinin hesaplamalı patoloji araçlarıyla profillenmesinde önemli bir adımdır. Çalışmada önce derin bir ağ hücre tespiti ve beş hücresel bileşene sınıflandırma için eğitilir; tespit edilen çekirdekler düğüm kabul edilir ve hücreler arası bağlantılar Delaunay üçgenlemesiyle kurularak hücre düzeyinde bir graf oluşturulur. Veri seti, 20 tam slayt görüntüsünden (H&E boyalı) çıkarılmış yedi doku fenotipine ait 280 bin yamadan oluşur.

Hoca ayrıca hücre tipleri etiketli bir çekirdek veri setini (CRCHistoPhenotypes) ve NuCLS adlı bir veri setini önerdi. Hocaya göre bu veri setinde epitel, fibroblast, inflamatuvar gibi 4 hücre tipi vardır; ekranda okunan açıklamaya göre her sınıftan 100 örnek bulunur. Veri setinin indirme bağlantısı kurum dışından oturum açmayı gerektirdiği için hoca dosyaları kendi bulut sürücüsünden paylaştı.

<!-- BELİRSİZ: Dördüncü hücre tipinin adı altyazıda geçmiyor; "her sınıftan 100 örnek" bilgisinin hangi veri setine ait olduğu net değil. -->

> **Ek bilgi (derste anlatılmadı):** CRCHistoPhenotypes veri seti büyük olasılıkla epitel, inflamatuvar, fibroblast ve "diğer" (miscellaneous) olmak üzere dört çekirdek sınıfı içerir ve hem çekirdek tespiti hem çekirdek sınıflandırması için etiketlidir.

## 4. PanNuke veri seti: doku tipi ve hücre tipi

Üçüncü sunum da PanNuke ile çalışıyordu ve aynı karışıklığı yaşamıştı: öğrenci `types` dosyasını Python'da açıp benzersiz değerlere baktığında görüntülerin 19 farklı etiketi olduğunu görmüş ve sınıflandırmayı bunlara göre yapmıştı. Hoca iki ayrı etiket düzeyi olduğunu açıkladı:

- **Doku tipi:** görüntünün alındığı organ (19 tip).
- **Hücre tipi:** görüntüdeki çekirdeklerin türü. Örneğin neoplastik hücre hem meme kanserinde hem pankreasta görülebilir.

Hücre tipleri maske dosyasında her biri ayrı bir kanal (ayrı bir görüntü) olarak tutulur. Ekrandaki slayta göre (ekrandan, 00:35:00):

| Kanal | Sınıf |
|---|---|
| 0 | Neoplastik hücreler |
| 1 | İnflamatuvar hücreler |
| 2 | Bağ dokusu / yumuşak doku hücreleri |
| 3 | Ölü hücreler |
| 4 | Epitel hücreleri |
| 5 | Arka plan |

Arka plan kanalı bütün hücreleri toplar; ikili bölütleme yapacaklar için hazırlanmıştır, sınıflandırmada dikkate alınmaz. Böylece neoplastik, inflamatuvar, bağ dokusu, ölü hücre ve epitele göre 5 sınıf kalır. Hoca, ölü hücre sınıfında örnek sayısı çok düşükse (sınıflar arasında dengesiz bir dağılım varsa) bu sınıfın çıkarılıp 4 hücre tipiyle çalışılabileceğini söyledi. Doku tipini sınıflandırmanın ise zor olabileceğini, çünkü birbirine çok benzeyen dokular yüzünden başarımın %50-60'larda takılabileceğini ekledi.

## 5. Graf evrişim ağları ile PanNuke denemesi ve görev seçimi

### 5.1 Yapılan denemeler

Aynı sunumun asıl konusu graf evrişim ağlarıydı (Graph Convolutional Network, GCN). Öğrenci önce başka bir veri setiyle basit bir GCN kodu çalıştırdı. Ardından konuyu anlamak için ResNet-34 omurgalı bir U-Net ile bölütleme denedi; veri seti belleğe sığmayacak kadar büyük olduğu için küçük bir kısmıyla çalıştı ve U-Net bir bölütleme tahmini üretti.

GCN iki girdi ister: bir komşuluk matrisi ve düğümler (ve kenarlar) için öznitelik vektörleri. Bunları üretmek için süperpiksel yöntemiyle bir hücre görüntüsünün grafı çıkarıldı. Bu grafta kenarlar (bağlantılar) bellidir; düğüm özniteliği olarak hücrelerin RGB yakınlığına dayanan bir değer verilir.

### 5.2 Hocanın yönlendirmesi

**Soru (hoca):** Graf evrişim ağlarıyla bölütleme yapılabiliyor mu? Hoca bunu birlikte aradı: "deep graph network segmentation" araması kapılı graf evrişimiyle bölütleme (gated graph convolutional), zayıf denetimli semantik bölütleme için derin graf kesme ağı (deep graph cut network), derin semantik bölütleme ağı ile GCN'i birleştiren çalışmalar ve hücre bölütlemesi için graf evrişim ağları gibi sonuçlar verdi (ekrandan, 00:40:00). Yani evet, graf ağları bölütlemede de kullanılır.

Hoca daha sonra görevin veriyle uyumlu olması gerektiğini vurguladı. Sınıflandırma ile bölütleme farklı görevlerdir. Sınıflandırma için her görüntünün ve onun sınıfının olması gerekir. PanNuke'te bir hücre görüntüsünün içinde çok sayıda ve farklı tipte hücre bulunur; aynı görüntüde birkaç hücre tipi olunca görüntü düzeyinde sınıflandırma karışır. Bunun için iki yol önerdi:

- **Yama düzeyinde sınıflandırma:** her hücrenin (örneğin neoplastik hücrelerin) çevresinden onu kapsayan küçük bir çerçeve, örneğin 32 x 32'lik bir yama alınır ve "bu bir neoplastik yaması", "bu bir inflamatuvar yaması" diye etiketlenir; model bu yamalarla eğitilir.
- **Sınıflandırmaya uygun veri seti:** CRC-TP gibi her görüntünün tek sınıfı olan bir veri setine geçilir; standart GCN sınıflandırma akışı (görüntü verilir, sınıfı tahmin edilir) kullanılır.

Sonuçta hoca, PanNuke ile çalışacak olanların bölütleme, CRC verisiyle çalışacak olanların sınıflandırma yapmasını önerdi. GCN'ler her iki görevde de kullanılabilir. Düğüm ve kenar özniteliklerinin nasıl çıkarılacağı makaleden makaleye değişir: histogram, morfolojik yapı ya da başka öznitelikler kullanılmıştır.

## 6. Mamografide kitle sınıflandırması (MIAS)

### 6.1 Veri ve ön işleme

Dördüncü sunumda MIAS mamografi veri setiyle meme kanseri sınıflandırması yapıldı. Üç sınıf vardır: kitle olmayan (normal) mamogramlar, iyi huylu (benign) kitle içerenler ve kötü huylu (malignant) kitle içerenler. Veri, bilgi dosyasından okunur (ekrandan, 01:00:00):

| Sütun | Anlamı (ekrandaki değerlerle) |
|---|---|
| REFNUM | Görüntü kimliği (mdb001, mdb002, ...) |
| BG | Arka plan doku tipi (F, G, D) |
| CLASS | Anormallik sınıfı (CIRC, NORM, MISC, ...) |
| SEVERITY | Ciddiyet: B (iyi huylu), M (kötü huylu); normalde boş |
| X, Y | Anormallik merkezinin koordinatları |
| RADIUS | Anormalliği çevreleyen dairenin yarıçapı |

Etiketler ciddiyet sütunundan 0 (normal), 1 (iyi huylu), 2 (kötü huylu) olarak üretildi. Veri %70 eğitim, %30 test olarak bölündü.

> **Ek bilgi (derste anlatılmadı):** MIAS bilgi dosyasında BG sütunu büyük olasılıkla F (yağlı), G (yağlı-bezsel) ve D (yoğun-bezsel) doku tiplerini gösterir. X, Y, RADIUS bilgisiyle kitlenin çevresinden bir ilgi bölgesi kesilerek, görüntünün tamamı yerine yalnız kitle bölgesiyle sınıflandırma yapılabilir.

### 6.2 DenseNet-121 sonuçları

DenseNet-121 ile 25 epokta model bazı sınıfları hiç öğrenemedi; tahminlerin hepsi aynı sınıfa (sıfıra) gitti. Hoca bunun aşırı öğrenme (overfitting) değil, modelin hiç öğrenememesi olduğunu belirtti; epok sayısı az olduğu için model veriyi ayrıştıramamıştı. Öğrenci bunu yetersiz öğrenme (underfitting) olarak tanımladı.

Ardından 20 epokta 10 katlı çapraz doğrulama uygulandı. Model her sınıfa biraz tahmin vermeye başladı ama doğruluk yaklaşık %61'de kaldı; iyi huylu sınıf neredeyse hiç bulunamadı. Hoca 10 yerine 5 katlama önerdi; 10 katlamada her test parçasına çok az örnek düşer. MIAS'ta örnek sayısı az olduğundan modelin iyi eğitilemediğini, veri setinin değiştirilmesini önerdi.

### 6.3 Başka ağlar ve başka veri seti

Başka bir veri setinde sonuçlar daha iyiydi: bir modelde yaklaşık %80 doğruluk, ResNet ile yaklaşık %94 doğruluk alındı; ancak ResNet'te sınıf sayısı 2'ye inmişti. Üç sınıflı denemelerde ResNet ve DenseNet hata verdi. VGG19 ile 3 sınıfta (iyi huylu, kötü huylu, normal) yaklaşık %93 doğruluk alındı.

Ekrandaki VGG19 model özeti (ekrandan, 01:05:00):

| Katman | Çıkış boyutu | Parametre |
|---|---|---|
| vgg19 (Functional) | (None, 3, 3, 512) | 20.024.384 |
| dropout | (None, 3, 3, 512) | 0 |
| flatten | (None, 4608) | 0 |
| batch_normalization | (None, 4608) | 18.432 |
| dense | (None, 1024) | 4.719.616 |
| batch_normalization_1, activation, dropout_1 | (None, 1024) | 4.096 |
| dense_1 | (None, 1024) | 1.049.600 |
| batch_normalization_2, activation_1, dropout_2 | (None, 1024) | 4.096 |
| dense_2 | (None, 1024) | 1.049.600 |
| batch_normalization_3, activation_2, dropout_3 | (None, 1024) | 4.096 |
| dense_3 | (None, 3) | 3.075 |

Giriş 100 x 100 x 3'tür. Parametre sayıları şöyle doğrulanabilir (python ile kontrol edildi): düzleştirme $3 \cdot 3 \cdot 512 = 4608$; batch normalization her öznitelik için 4 parametre tutar, $4 \cdot 4608 = 18.432$; ilk tam bağlı katman $4608 \cdot 1024 + 1024 = 4.719.616$; 1024'ten 1024'e katman $1024 \cdot 1024 + 1024 = 1.049.600$; çıkış $1024 \cdot 3 + 3 = 3075$. Toplam $26.876.995$ parametre eder.

### 6.4 Hocanın çıkarımı

Hoca VGG19 sonucundan şu sonucu çıkardı: sınıflar ayrışabiliyor demektir. VGG de DenseNet de ResNet de birer sınıflandırma ağıdır; biri yapabiliyorken diğerleri yapamıyorsa model uygulamasında (implementasyonda) bir sorun vardır. Önerileri:

- DenseNet ve ResNet uygulamaları gözden geçirilip düzeltilsin (çıkış katmanı 3 sınıfa ayarlanmasına rağmen hata veriyordu).
- Epoklar artırılsın. Bazı modeller erken kesilmişti; kısa süren modeller daha çok epokla (örneğin 100-200) çalıştırılabilir.
- k katlı çapraz doğrulamada $k = 5$ seçilip her model için ortalama verilsin.
- Hocanın paylaştığı ikinci veri setinde de aynı modeller denensin.

## 7. SCG-Net ile hücre çekirdeği bölütlemesi

### 7.1 Önceki seçenekler

Beşinci sunum, görüntü verisini grafa çevirip bölütleme yapma hedefinin devamıydı. Önceki hafta incelenen yöntemler şunlardı:

- **Çift akışlı füzyon ağı:** bir akışta görüntü yamalarından graflar kurulup mini-batch GCN (miniGCN) uygulanır, diğer akışta CNN çalışır; iki akışın öznitelikleri toplama, çarpma ya da birleştirme (concatenation) füzyonuyla birleştirilip sınıflandırma yapılır (ekrandan, 01:10:00). Bu yaklaşım yakın bulunmuştu, ancak grafı kurarken süperpiksel tabanlı bir teknik kullanıyordu.
- **Dikkat tabanlı yöntemler:** evrişim ağlarının çıktısını grafa çevirip dikkat (attention) katmanlarıyla yeniden bölütleme elde eden yöntemler.

Öğrenci, parametreye daha az bağımlı, grafı ağın kendisinin öğrendiği bir yöntem istiyordu.

### 7.2 SCG-Net'in yapısı

Seçilen yöntem SCG-Net'tir (Self-Constructing Graph Neural Networks for Semantic Segmentation, arXiv 2009.01599) (ekrandan, 01:15:00). Akış şöyledir:

```text
Giriş görüntüsü
  -> CNN omurgası (önceden eğitilmiş ResNet): 2B öznitelik haritası
  -> SCG modülü: 2B haritayı gizli bir graf yapısına dönüştürmeyi öğrenir
       G = (V, E); kenarlar global bağlam ilişkileri (e_ij),
       düğümlere öznitelik vektörleri (x_i) atanır
  -> k katmanlı GNN: düğüm gömmeleri graf kenarları boyunca (k-1) adım güncellenir,
       k'inci GNN düğüm etiketlerini Z(k) tahmin eder
  -> Düğüm etiketleri özgün 2B düzleme geri yansıtılır
  -> Bölütleme sonucu
```

Öğrencinin anlatımıyla: kendini kuran katman, iki boyutlu uzaydaki bilgiyi graf üzerine eşlemeyi öğrenir, yani resimden grafa çevrimi model kendisi yapar. Graf oluştuktan sonra GNN devreye girer ve graf üzerindeki öğrenmeyle bölgeler arasındaki ilişkileri kurar. Son olarak her düğümün temsil ettiği bölge yeniden iki boyutlu uzaya eşlenir ve bölütleme sonucu elde edilir.

### 7.3 Yapılanlar ve plan

Bu hafta yapılanlar: bir kod deposu oluşturuldu; PyTorch ile MoNuSeg veri seti için bir veri yükleyici (DataLoader) sınıfı yazıldı; makaledeki SCG ve GNN katmanları uygulandı; önceden eğitilmiş ResNet modelleri bulunan bir kütüphaneden omurga alındı. Henüz eğitim yapılmadı. Şu an MoNuSeg 2018 kullanılıyor, MoNuSAC 2020 de seçenek. Sonraki adım modeli eğitmek, ardından modele bir dikkat mekanizması ekleyerek farklı bir yaklaşım sunmaktır.

## 8. Duke meme MR veri seti ile sınıflandırma

### 8.1 Verinin küçültülmesi

Son sunumda Duke meme kanseri MR veri seti kullanıldı. Veri seti yaklaşık 350 GB'tır ve görüntüler 3 boyutludur: bir hasta için tek görüntü değil, örneğin 170 kesit vardır. Önceki hafta hoca belirli kesit aralıklarının alınmasını önermişti. Model kurulana kadar 20 hastalık bir alt kümeyle çalışıldı: bu 20 hasta yaklaşık 7 GB tutuyor; tümörün bulunmadığı baş ve son kesitler atılınca yaklaşık 1 GB'a iniyor. Bu da veri setinin tamamıyla çalışılabilecek bir boyut demektir.

### 8.2 Sınıflar

Sınıflar, klinik özellik tablosundaki tümör özelliklerinden gelir: ER, PR ve HER2 durumlarının pozitif/negatif olmasına göre dört sınıf oluşur. Ekrandaki tabloda kodlama şöyledir (ekrandan, 01:20:00):

| Sütun | Kodlama |
|---|---|
| ER | 0 = negatif, 1 = pozitif |
| PR | 0 = negatif, 1 = pozitif |
| HER2 | 0 = negatif, 1 = pozitif, 2 = sınırda |
| Moleküler alt tip | 0 = luminal benzeri, 1 = ER/PR pozitif ve HER2 pozitif, 2 = HER2, 3 = üçlü negatif |

Tabloda ayrıca uzak metastaz durumu, Oncotype skoru ve tümör boyutu/lenf nodu evresi sütunları vardır. Görüntü klasöründeki post 1, post 2, post 3 serileri aynı hastaya ait, farklı kontrast fazlarında alınmış MR görüntüleridir; kesitlerin bazı noktalarında farklılıklar görülür. Mevcut çalışmalarda her görüntüleme serisi için ayrı modeller eğitilmiştir; bu çalışmada bunlardan biri kullanıldı.

### 8.3 DICOM ve parlaklık

Veri setindeki DICOM uzantılı görüntüler PNG'ye çevrildi. DICOM görüntüleyen bir web sitesindeki görünümle kendi çevrilen görüntü arasında genliklerin (parlaklığın) farklı göründüğü fark edildi.

**Soru:** Bu parlaklık farkı için ek bir ön işleme gerekir mi? **Cevap:** Hayır. Görüntüleyici büyük olasılıkla parlaklığı ayarlamıştır. Ağ sayısal değerlerle doğrusal olarak işlem yapacağı için orijinal değerler kullanılabilir; bir ön işleme yapmaya gerek yoktur.

### 8.4 ResNet-50 sonuçları

Transfer öğrenmesi önceden eğitilmiş ağırlıklarla ResNet-50 üzerinden yapıldı; mimariye ek bir şey eklenmedi, yalnız çıkış katmanı değiştirildi. 30 epokluk eğitimin son epoklarında eğitim doğruluğu yaklaşık 0,86-0,94, doğrulama doğruluğu 0,96-1,00 arasında çıktı; en iyi doğrulama doğruluğu 1,00, eğitim süresi yaklaşık 20 dakikadır (ekrandan, 01:25:00). Hoca yüksek çıkmasında bir sorun görmedi; epokların artırılmasını, VGG19, DenseNet, ResNet, MobileNet, NASNet gibi güncel transfer öğrenme ağlarının karşılaştırmalı olarak denenmesini istedi.

> **Ek bilgi (derste anlatılmadı):** 20 hastalık küçük bir alt kümede doğrulama doğruluğunun 1,00 çıkması, büyük olasılıkla doğrulama kümesinin çok küçük olmasından ya da aynı hastanın komşu kesitlerinin hem eğitim hem doğrulama kümesine düşmesinden kaynaklanabilir. Kesit düzeyinde değil hasta düzeyinde bölme yapmak bu sızıntıyı önler.

## 9. Sonuçların raporlanması: k katlı çapraz doğrulama

Hoca neredeyse her sunumda aynı noktaya döndü: tek bir eğitim-test bölmesinden alınan sonuç yeterli değildir, k katlı çapraz doğrulama yapılıp ortalama verilmelidir. Önerdiği değer $k = 5$'tir. Her katlamada veri döndürülür; 5 katlama sonunda 5 başarım değeri çıkar (hocanın örneğiyle 88, 90, 92 gibi değerler). Bu 5 uzunluklu dizinin ortalaması ve standart sapması "ortalama ± standart sapma" biçiminde yazılırsa sonuç daha bilimsel bir şekilde ifade edilmiş olur. Her model için bu yapılır ve modeller bu ortalamalarla karşılaştırılır.

> **Hocanın vurgusu:** K katlı çapraz doğrulama yapıp k'yi 5 seçin, her model için katlamaların ortalamasına bakın ve standart sapmayla birlikte verin.

Hoca kapanışta, standart bir veri setini alıp işleyip bırakmanın yeterli olmadığını; veri seti üzerine hangi yeniliğin konabileceğini, sonuçların nasıl iyileştirilebileceğini ve başka hangi yaklaşımlarla karşılaştırılabileceğini öğrencilerin kendilerinin de düşünmesi gerektiğini söyledi.

## Örnek Sorular

**1. (derste sözlü, 00:08:29)** Bir sınıflandırma modelinin başarımını tek bir eğitim-test bölmesiyle raporlamak yerine ne yapılmalıdır?

> **Cevap (derste verildi):** K katlı çapraz doğrulama yapılır ($k = 5$ önerildi), her katlamanın test başarımı hesaplanır ve bunların ortalaması standart sapmayla birlikte (ortalama ± standart sapma) verilir.

**2. (derste sözlü, 00:38:27)** Graf evrişim ağlarıyla bölütleme yapılabilir mi?

> **Cevap (derste verildi):** Evet. GCN'ler hem sınıflandırmada hem bölütlemede kullanılır; kapılı graf evrişimiyle bölütleme, derin graf kesme ağı ve SCG-Net gibi çalışmalar vardır. Sınıflandırma için görüntü-sınıf çifti olan bir veri seti, bölütleme için piksel düzeyinde maskeli bir veri seti gerekir.

**3. (derste sözlü, 00:35:17)** PanNuke veri setinde 19 farklı etiket ile 6 maske kanalı arasındaki fark nedir?

> **Cevap (derste verildi):** 19 etiket görüntünün alındığı doku tipidir (organ). Maske kanalları ise hücre tipleridir: neoplastik, inflamatuvar, bağ dokusu, ölü hücre, epitel ve arka plan. Aynı hücre tipi farklı dokularda bulunabilir.

**4. (derste sözlü, 01:01:51)** Bir model test verisindeki her örneğe aynı sınıfı veriyorsa bu aşırı öğrenme midir?

> **Cevap (derste verildi):** Hayır. Model hiç öğrenememiştir (yetersiz öğrenme, underfitting). Önce epok sayısı artırılmalı, sonra uygulama kontrol edilmelidir.

**5. (derste sözlü, 01:05:15)** VGG19 aynı veride üç sınıfı ayırabiliyorken DenseNet ve ResNet ayıramıyorsa bundan ne sonuç çıkar?

> **Cevap (derste verildi):** Sınıflar ayrışabilir demektir. Üç ağ da sınıflandırma ağı olduğuna göre, ayıramayan modellerin uygulamasında (çıkış katmanı, kayıp fonksiyonu, veri hazırlama) bir sorun vardır.

**6. (derste sözlü, 01:23:39)** DICOM'dan PNG'ye çevrilen bir MR görüntüsü bir görüntüleyicide daha parlak görünüyorsa, eğitimden önce parlaklık düzeltmesi gerekir mi?

> **Cevap (derste verildi):** Gerekmez. Görüntüleyicinin gösterim ayarı ağ için önemli değildir; ağ sayısal değerlerle çalışır, orijinal değerler kullanılabilir.

## Dersin Toparlaması

Bu son ilerleme oturumunda beş farklı biyomedikal görüntü problemi üzerinden aynı yöntemsel dersler tekrarlandı. Önceden eğitilmiş ağlarla ince ayar, tümüyle dondurulmuş bir ağa göre belirgin kazanç sağlayabilir. Bölütleme, sınıflandırma öncesinde ilgi bölgesini ayıran bir ön işleme adımı olarak kullanılabilir. Görev ile veri seti uyumlu seçilmelidir: görüntü düzeyinde sınıflandırma her görüntünün tek sınıfı olduğu verilerde anlamlıdır; bir görüntüde birden çok hücre tipi varsa bölütleme ya da yama düzeyinde sınıflandırma gerekir. Graf sinir ağlarında grafın nasıl kurulduğu yöntemin merkezindedir; SCG-Net bu grafı ağın kendisinin öğrenmesini sağlar.

Değerlendirme tarafında hocanın sürekli vurguladığı noktalar şunlardır: eğitim doğruluğunu test başarımı sanmamak, hiç öğrenemeyen bir modelde önce epok sayısını ve uygulamayı kontrol etmek, birden çok transfer öğrenme ağını karşılaştırmak ve sonuçları 5 katlı çapraz doğrulamayla ortalama ± standart sapma olarak vermek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
