# Ders 6 Genişletilmiş Notu: Proje İlerleme Sunumları: Beyin Tümörü, Histopatoloji, Meme MR ve Graf Dikkat Ağları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin biçimi
- 2. MR görüntülerinden beyin tümörü sınıflandırması
- 3. Akciğer ve kolon kanseri histopatolojik görüntüleri: veri seti ve örnek kodlar
- 4. Kapsül ağları, literatür ve Vision Transformer
- 5. Meme kanseri MR veri seti (Duke) ile sınıflandırma
- 6. MATLAB ile kolorektal doku sınıflandırması ve bellek sorunu
- 7. Graf dikkat ağlarıyla hücre çekirdeği bölütlemesi
- 8. Xception ile akciğer ve kolon kanseri sınıflandırması
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin biçimi

Bu ders, bir önceki haftada başlayan dönem projesi ilerleme oturumlarının devamı olarak çevrim içi (Zoom) yapıldı. Hoca dersi, her öğrencinin problemini, kullandığı yöntemleri, bulduğu sonuçları ve nasıl ilerlediğini anlatacağı küçük bir yüksek lisans projesi sunumu gibi kurguladı. Öğrenciler sırayla ekran paylaşarak veri seti incelemelerini, okudukları makaleleri ve çalıştırdıkları kodları gösterdi; hoca her sunumun ardından veri, yöntem ve değerlendirme üzerine yönlendirme yaptı. Bu notta sunumların teknik içeriği ve hocanın geri bildirimleri sunanların adları olmadan aktarılmıştır. Sunumların ikisi İngilizce yapıldı; bu bölümlerin altyazısı bozuk olduğu için içerik büyük ölçüde ekrandan kurulmuştur.

## 2. MR görüntülerinden beyin tümörü sınıflandırması

### 2.1 Veri seti ve ilk sonuçlar

İlk sunum, önceki haftada konuşulan transfer öğrenmesi önerisi üzerine yapılan çalışmayı anlattı. Kullanılan Kaggle veri seti dört sınıflıdır: gliom, meningiom, hipofiz (pituitary) tümörü ve tümör yok. Ekrandaki istatistik slaytına göre (ekrandan, 00:15:00):

| Özellik | Değer |
|---|---|
| Eğitim örneği | 2870 |
| Test örneği | 394 |
| Dosya türü | Farklı boyutlu JPEG |
| Toplam boyut | 89 MB |

Grafikte gliom, meningiom ve hipofiz sınıflarının her birinde eğitimde yaklaşık 800'ü aşkın, "tümör yok" sınıfında ise yaklaşık 400 örnek; testte her sınıfta 70-115 arası örnek görülmektedir.

Öğrenci, zaten üzerinde çalıştığı bir Kaggle CNN'inin yanında MobileNet ve VGG örnekleri denediğini, MobileNet'te ağın tamamını eğitilebilir (trainable) bıraktığını ve bir eğitimin 3-4 saat sürdüğünü söyledi. Elde edilen doğruluk yaklaşık %31'di. Öğrencinin de belirttiği gibi dört sınıflı bir problemde rastgele tahmin bile yaklaşık %25 verdiği için bu sonuç anlamlı bir öğrenme göstermez.

Ekranda gösterilen Keras kodunun ilgili kısmı şöyledir (ekrandan, 00:05:00):

```python
classifier.add(Dense(units=4, activation="sigmoid"))
classifier.compile(optimizer="adam", loss="CategoricalCrossentropy", metrics=["accuracy"])

train_datagen = ImageDataGenerator(rescale=1./255, shear_range=0.2,
                                   zoom_range=0.2, horizontal_flip=True)
test_datagen = ImageDataGenerator(rescale=1./255)

training_dataset = train_datagen.flow_from_directory(dataset_path + 'Training\\',
        target_size=(512, 512), batch_size=64, class_mode='categorical')
testing_dataset = test_datagen.flow_from_directory(dataset_path + 'Testing\\',
        target_size=(512, 512), batch_size=64, class_mode='categorical')

classifier.fit(training_dataset, steps_per_epoch=44, epochs=100,
               validation_data=testing_dataset, validation_steps=8)
```

Kod, eğitim görüntülerini 0-1 aralığına ölçekleyip rastgele kesme, yakınlaştırma ve yatay çevirmeyle artırır; test verisine yalnız ölçekleme uygular. 64'lük yığınlarla 44 adım, 2870 eğitim görüntüsünün yaklaşık tamamına karşılık gelir ($44 \times 64 = 2816$). Eğitim sonunda model yapısı JSON, ağırlıklar HDF5 dosyası olarak kaydedilmektedir.

> **Ders sonrası not:** Çıkış katmanında 4 sınıf için `sigmoid` aktivasyonu `CategoricalCrossentropy` kaybıyla birlikte kullanılmıştır. Her görüntünün tek bir sınıfa ait olduğu bu problemde büyük olasılıkla `softmax` aktivasyonu daha uygundur. Ayrıca 394 test görüntüsü 64'lük yığınlarla yaklaşık 6,2 yığın eder; `validation_steps=8` bu sayıyı aşmaktadır. Bu noktalar derste konuşulmadı.

### 2.2 Ön işleme ve çekim açısı sorunu

Önceki haftada önerilen ön işleme konusunda öğrenci, mevcut kodda bir kırpma mekanizması bulunduğunu, bunun kafatasının sınırına kadar kesecek biçimde iyileştirilebileceğini, ancak henüz uygulamadığını söyledi. Veri setini incelediğinde görüntülerin farklı açılardan çekildiğini fark etmişti: bir kısmı yandan (sagital), bir kısmı üstten (aksiyel) alınmış kesitlerdi. İnsan gözüyle bile bu iki görünüm arasında belirgin fark olduğu için ikisini aynı sisteme besleyip iyi sonuç beklemek mantıklı görünmüyordu. Öğrencinin fikri, önce görüntünün çekim açısını ayıran bir ara sınıflandırıcı kurup bunun sonucunu da ana ağa vermekti.

### 2.3 Hocanın önerileri: bölütlemeye geçiş

Hoca, ikinci bir veri seti olarak BraTS'i (beyin tümörü bölütleme yarışması) önerdi. BraTS her yıl yeniden yayımlanır (2015, 2018, 2019, 2020, 2021 sürümleri anıldı) ve verileri kalitelidir; ancak bir bölütleme veri setidir, sınıflandırma için başka MR verileri gerekir. Ekranda incelenen bir makale (Classification of Brain Tumours in MR Images using Deep Spatiospatial Models, 2021) da konuşuldu (ekrandan, 00:10:00). Hoca son dönemde Transformer tabanlı, özellikle Visual Transformer tabanlı tümör bölütleme yöntemlerinin çok yaygınlaştığını, bu yöne kaymanın tümörün yerini bulmak açısından daha mantıklı olabileceğini söyledi.

İki aşamalı bir proje kurgusu da önerdi:

- Birinci aşama: tümör bölütlenir ve konumu bulunur.
- İkinci aşama: bölütlenen tümörün merkezini alan sabit boyutlu (örneğin 256 x 256) bir kutu kesilir ve dört sınıflı sınıflandırma ağına verilir.

Bir proje için bölütleme yeterlidir; çalışma bir dergi yayınına dönüştürülmek istenirse ikinci aşama eklenebilir. Ancak bu durumda bulunan tümörlerin sınıflandırma sonucunu karşılaştıracak bir referans (etiket) olmayacaktır.

### 2.4 Sınıflandırmada kalınırsa: hiyerarşik transfer öğrenmesi

Öğrenci sınıflandırmada kalmayı tercih edince hoca ikinci bir yol tarif etti. Kaggle'da yalnız "tümör var / tümör yok" etiketli küçük (yaklaşık 9 MB) bir veri seti de vardır. Önerilen adımlar:

1. İkinci veri setiyle tümör var/yok ayıran ikili bir ağ eğitilir.
2. Kendi veri setinde gliom, meningiom ve hipofiz tümörü 1, "tümör yok" 0 yapılarak dört sınıf iki sınıfa indirgenir ve ağ bu veriye uyarlanır.
3. Tümör var denen örnekler kendi içinde üç sınıfa ayrılacak biçimde ayrıca eğitilir.

Böylece hem iki aşamalı test yapılabilir hem de alt sınıfları bulma başarısı sayısal olarak ölçülebilir.

**Soru:** Bu bir topluluk öğrenmesi (ensemble learning) sayılır mı?
**Cevap:** Hayır. Bu, bir ağda öğrenilen yapının ikinci bir veri setine uyarlandığı bir transfer öğrenmesidir; dört sınıf önce "tümör yok" ve "tümör var" olarak ikiye ayrılır, sonra tümörlüler kendi içinde sınıflandırılır.

### 2.5 Veri miktarı ve çalışma ortamı

Öğrenci %31'lik sonucun görüntülerin gri tonlu olup ağın RGB görüntüler için tasarlanmış olmasından kaynaklanıp kaynaklanmadığını sordu. Hoca asıl sorunun veri miktarı olduğunu söyledi: sınıf başına yaklaşık 800 görüntü gerçekten düşüktür. Uygulama biraz daha incelenmeli; başarım yükseltilemezse doğrudan bölütlemeye geçilmelidir. Hoca ayrıca aynı veri setini kullanan önceki çalışmaların sonuçlarının ve veriyi nasıl anlattıklarının taranmasını, kaynakların bir LaTeX dosyasında toplanmasını istedi. Eğitimin kişisel bilgisayarda değil, hem daha hızlı sonuç almak hem de bilgisayarı meşgul etmemek için Google Colab'de yapılmasını tavsiye etti.

> **Ek bilgi (derste anlatılmadı):** Gri tonlu MR görüntüleri ImageNet ile önceden eğitilmiş ağlara verilirken genelde tek kanal üç kez kopyalanarak üç kanallı hale getirilir. Bu dönüşüm ağı çalıştırmak için yeterlidir; asıl başarım farkı çoğunlukla veri miktarı, ön işleme ve ince ayar stratejisinden gelir.

## 3. Akciğer ve kolon kanseri histopatolojik görüntüleri: veri seti ve örnek kodlar

### 3.1 Motivasyon ve kanser türleri

İkinci sunum, akciğer ve kolon kanseri histopatolojik görüntülerinin sınıflandırılmasıydı. Motivasyon olarak tıpta makine öğrenmesinin yaygınlaştığı, doktorların elle yaptığı ayrımın bilgisayar desteğiyle hızlandığı ve kanserde erken teşhisin hayat kurtardığı vurgulandı.

Akciğer kanserinin üç yaygın türü anlatıldı: adenokarsinom (akciğer kanserlerinin yaklaşık %40-50'si), skuamöz hücreli karsinom (yaklaşık %30) ve daha nadir görülen büyük hücreli karsinom. Karsinom, kötü huylu epitel kaynaklı tümörü ifade eder. Veri setinde akciğer için adenokarsinom, skuamöz hücreli karsinom ve iyi huylu (benign) doku örnekleri bulunur (ekrandan, 00:20:00). Kolon kanseri dünyada en sık görülen üçüncü kanser türüdür ve erken teşhiste hayatta kalma oranı yaklaşık %90'dır; veri setinde kolon adenokarsinomu ve iyi huylu kolon dokusu olmak üzere iki sınıf vardır.

**Soru (hoca):** Akciğer adenokarsinomu ile kolon adenokarsinomu birbirinden çok farklı mı? Çalışmalar 5 sınıflı mı, yoksa akciğer ve kolon için ayrı ayrı 3 + 2 sınıflı mı yapılmış?
**Cevap:** Literatürde ve Kaggle örneklerinde genelde ya yalnız akciğer ya yalnız kolon çalışılmış; ikisini birlikte kullananlar da 5 sınıf olarak değil, 3 ve 2 sınıf olarak ayrı ayrı değerlendirmiştir.

Hoca görüntülerin nasıl ayırt edilebileceğine kabaca değindi: normal (iyi huylu) dokularda hücrelerin morfolojisi ve yuvarlaklığı daha düzenlidir; karsinomla birlikte hücrelerde deformasyon başlar, şekiller bozulur ve parçalı yapılar birleşmeye başlar.

### 3.2 Veri seti

| Özellik | Değer |
|---|---|
| Toplam görüntü | 25.000 |
| Sınıf sayısı | 5 (3 akciğer, 2 kolon) |
| Akciğer / kolon | 15.000 / 10.000 |
| Sınıf başına | 5000 |
| Çözünürlük ve biçim | 768 x 768, JPEG |
| Boyut | Yaklaşık 2 GB |
| Yayın yılı | 2019 |

Asıl veri sınıf başına 250 görüntüden oluşur; veri artırma ile 20 katına (sınıf başına 5000) çıkarılmıştır.

> **Ek bilgi (derste anlatılmadı):** Bu tanım literatürde LC25000 olarak bilinen veri setine uyar. Artırılmış görüntüler aynı asıl görüntülerden türediği için, eğitim ve test kümeleri rastgele ayrıldığında aynı kaynaktan gelen görüntüler iki kümeye birden düşebilir; bu durum büyük olasılıkla bildirilen çok yüksek doğrulukları kısmen şişirir.

### 3.3 Kaggle ve GitHub örnekleri

Ekrandaki slaytlara göre incelenen örnekler (ekrandan, 00:25:00):

| Örnek | Çerçeve ve model | Veri | Bölme | Epok | Sonuç |
|---|---|---|---|---|---|
| Kaggle 1 | TensorFlow/Keras, önceden eğitilmiş ResNet-50 | Akciğer | Eğitim 12.000, doğrulama 3000, test 15.000 | 20 | Test doğruluğu %71,7 |
| Kaggle 2 | PyTorch, önceden eğitilmiş ResNet-18 / ResNet-152 | Akciğer ve kolon | Eğitim %70, doğrulama %30 | 5 | Doğrulama: akciğer %94,6, kolon %99,1; test sonucu yok |
| GitHub 1 | Keras, 3 evrişim-havuzlama bloğu ve bir gizli katman | Kolon (10.000) | 8000 / 1000 / 1000 | 10 | Test doğruluğu yaklaşık %88 |
| GitHub 2 | Keras, benzer yapı, görüntüler 80 x 80'e küçültülmüş | Akciğer | %80 / %10 / %10 | 25 | Yaklaşık %92 |

Hoca ilk örnekte 15.000 görüntünün 12.000'inin eğitim, 3000'inin doğrulama için kullanıldığını, geriye test için bir şey kalmadığını ve testin aynı görüntülerle yapıldığını belirterek bunu acemice bir çalışma olarak değerlendirdi. İkinci örnekte de ayrı bir test kümesi bırakılmamış, yalnız doğrulama doğruluğu raporlanmıştır.

> **Hocanın vurgusu:** Veriyi %70-%30 gibi sabit bir oranla bir kez ayırıp tek bir sonuç vermek doğru değildir. k katlı çapraz doğrulama yapılıp sonuçların ortalaması alınmalıdır.

Hocanın tarif ettiği yöntem şudur: 15.000 görüntülük set 5 parçaya bölünür; 3 parça eğitim, 1 parça doğrulama, 1 parça test olarak kullanılır (ya da 4 parça eğitim, 1 parça test). Parçaların rolleri değiştirilerek deneme tekrarlanır ve başarımların ortalaması alınır. Böylece model hiç görmediği test parçalarında ortalama bir başarımla değerlendirilmiş olur. Öğrenci ayrıca örneklerin makaleden değil Kaggle'dan alındığını, bu yüzden profesyonel bir yaklaşım beklenmemesi gerektiğini belirtti; hoca epok sayılarının da düşük tutulduğunu ekledi.

## 4. Kapsül ağları, literatür ve Vision Transformer

### 4.1 Kapsül ağı (Capsule Network)

Literatürdeki çalışmalarda kapsül ağları kullanıldığı için sunuma bir açıklama slaytı eklenmişti. Kapsül ağı 2017'de Geoffrey Hinton ve ekibi tarafından önerildi. Temel gözlem şudur: CNN'deki havuzlama (pooling) katmanı bilgi kaybına yol açar; ağ bir nesneyi doğru sınıflandırsa bile nesnenin görüntüdeki konumu değiştiğinde sınıflandırma bozulabilir. Kapsül ağı bu kaybı önlemek için havuzlama katmanını kaldırıp yerine kapsülleri koyar ve aktivasyon olarak ReLU yerine "squashing" denen bir fonksiyon kullanır.

Sunumda verilen sezgisel örnek insan yüzüdür: klasik CNN göz, kaş, ağız gibi parçaların yalnız var olup olmadığıyla ilgilenir; kapsül ağı bu parçaların konum ilişkisini de tutar, bu yüzden parçaları yanlış yerleştirilmiş bir yüzü gerçek yüzden ayırabilir.

> **Ek bilgi (derste anlatılmadı):** Squashing fonksiyonu kapsülün çıkış vektörünün yönünü korur, uzunluğunu 0-1 aralığına sıkıştırır: $v = \dfrac{\lVert s \rVert^2}{1 + \lVert s \rVert^2} \dfrac{s}{\lVert s \rVert}$. Vektörün uzunluğu ilgili varlığın bulunma olasılığını, yönü ise konum ve poz gibi özelliklerini temsil eder.

### 4.2 Literatürdeki çalışmalar

Bu veri setini kullanan ve 2021'de yayımlanan dört çalışma incelendi (ekrandan, 00:30:00):

- **Çok girişli çift akışlı kapsül ağı:** Kapsül ağındaki evrişim kısmı iki bloğa bölünür: evrişim katmanları bloğu (CLB) ve ayrılabilir evrişim katmanları bloğu (SCLB). Birine ham görüntü, diğerine ön işlenmiş görüntü verilir; iki bloğun çıktısı birincil kapsüllere gider. Ön işleme: renk dengeleme, gama düzeltmesi, görüntü keskinleştirme ve çok ölçekli füzyon. Bildirilen genel doğruluk %99,58.
- **DHS-CapsNet (çift yatay squash kapsül ağı):** Yine kapsül ağı tabanlıdır, akciğer ve kolon verisinin ikisini birlikte kullanır; genel doğruluk %99,23, geleneksel kapsül ağıyla %85,55. Bu çalışma, aynı yıl içinde ilk çalışma tarafından geçilmiştir.
- **CNN modellerinin karşılaştırması:** Akciğer verisinden üretilmiş üç alt veri seti kullanılmıştır.
- **Farklı bir CNN uygulaması:** Genel doğruluk %99,75 bildirilmiştir.

Üçüncü çalışmadaki alt veri setleri konuşulurken hoca bunların yeniden boyutlandırma değil, büyük görüntüden parça (yama) kesme yoluyla üretildiğini düşündü ve şu hesabı yaptı: 768 x 768'lik bir görüntüden 384 x 384'lük $(768/384)^2 = 4$ yama çıkar; 5000 görüntüden $5000 \times 4 = 20.000$ yama elde edilir. 192 x 192'lik yamalarla $(768/192)^2 = 16$ yama, yani $80.000$ görüntü çıkması gerekir. Sayı daha azsa, büyük olasılıkla yağ dokusu gibi bilgi taşımayan bölgeler elenmiştir.

### 4.3 Yöntem seçimi ve umut vadeden konular

Öğrenci yöntem olarak Vision Transformer'ı seçtiğini söyledi; derin çekirdek öğrenmesi (deep kernel learning) de ilgisini çekmişti ama daha uzun çalışma gerektirdiği için kısa sürede ilerletebileceği ViT'i tercih etti. Hoca, konunun değiştirilebileceğini ve derin çekirdek öğrenmesinin henüz tam aydınlatılmamış, çalışılmaya değer bir alan olduğunu kabul etti. Bütün sınıfa yönelik olarak umut vadeden konular arasında Vision Transformer'ları ve Bayesçi derin öğrenmeyi saydı.

### 4.4 Vision Transformer (ViT)

Transformer kavramı 2017'de doğal dil işleme için ortaya atıldı. Ekrandaki slayta göre ViT (ekrandan, 00:35:00):

- ICLR 2021'de yayımlandı (makale: Dosovitskiy ve ark., "An image is worth 16x16 words: Transformers for image recognition at scale", 2020).
- Doğal dil işlemede yaygın, bilgisayarlı görüde ilgi görmeye başlamış bir modeldir.
- Eğitim için çok büyük veri setine ihtiyaç duyar: CNN'i geçmesi için en az yaklaşık 14 milyon görüntüyle eğitilmesi gerekir; aksi halde ResNet ya da EfficientNet gibi ağlarda kalmak daha mantıklıdır.
- Google, ImageNet ve ImageNet-21k ile önceden eğitilmiş bir model yayımlamıştır; ImageNet doğruluğu %85,99'dur. PyTorch ve Keras için farklı uygulamalar da bulunur.

> **Ders sonrası not:** Slaytta ViT'in CNN'i "hesaplama verimliliği ve doğrulukta 4 kat geçtiği" yazıyor, sunumda da doğruluğun 4 katına çıkabildiği söylendi. ViT makalesindeki iddia büyük olasılıkla doğruluğun 4 katı olması değil, en iyi CNN'lerle benzer ya da daha iyi doğruluğa yaklaşık 4 kat daha az ön eğitim hesabıyla ulaşılmasıdır.

ViT'in çalışma mantığı şöyle anlatıldı:

1. Görüntü yamalara (patch) bölünür.
2. Her yama düzleştirilerek (flatten) bir vektöre dönüştürülür.
3. Her yama, cümleyi oluşturan bir kelime (token) gibi düşünülür.
4. Yamalar sıralı bir dizi olarak değil bir küme olarak, ama her biri sıra numarasıyla (konum bilgisiyle) birlikte Transformer kodlayıcısına verilir. Böylece kodlayıcı yamanın görüntüdeki konumunu kaybetmez.

Kelimeleri kodlamanın üç yolu karşılaştırıldı: her kelimeyi birim vektörle (çoğu sıfırdan oluşan, gereksiz büyük tablolar) göstermek; her kelimeye benzersiz bir sayı (1, 2, 3, ...) vermek, ki bu durumda kelimeler arasında anlamsal ilişki kurulamaz; ve Transformer'da kullanılan, öğeleri konum numaralarıyla birlikte kodlama yaklaşımı.

Sonraki adımlar ViT'in Python'da uygulanması ve hiperparametre ayarıyla sonuçların iyileştirilmesi olarak belirlendi (ekrandan, 00:40:00). Hoca, ViT'in kişisel bilgisayarda zor çalışacağını, Google Colab'in ücretli sürümünün (ayda yaklaşık 10 dolar) bu iş için yararlı olacağını söyledi.

## 5. Meme kanseri MR veri seti (Duke) ile sınıflandırma

### 5.1 Veri setinin yapısı

Üçüncü sunum, hocanın önceki haftada önerdiği büyük meme kanseri MR veri setinin incelenmesiydi. Veri seti The Cancer Imaging Archive (TCIA) ile birlikte paylaşılmaktadır ve temel makalesi "A machine learning approach to radiogenomics of breast cancer: a study of 922 subjects and 529 DCE-MRI features" (British Journal of Cancer, 2018) çalışmasıdır (ekrandan, 00:55:00).

- 922 hasta vardır ve görüntüler MR'dır.
- Her hastanın klasöründe farklı kontrastlarda alınmış seriler bulunur: T1 ağırlıklı, yağ baskılı ve kontrast sonrası faz serileri (sunumda "farklı kontrast seviyeleri" diye anlatıldı).
- Görüntüler DICOM biçimindedir; her seri bir dizi kesitten (slice) oluşur.
- Toplam boyut yaklaşık 360 GB'tır.

Bir tabloda her hasta için çok sayıda özellik (feature) vardır: tümör boyutu, tipi ve karakteristiğiyle ilgili özellikler. Bu özellikler birden fazla çalışmadan derlenmiştir (örneğin bir çalışmadan 80, diğerinden 50 özellik), bu yüzden hepsini incelemek başlı başına zaman alır. Ekrandaki klinik tabloda tümör karakteristikleri şöyle kodlanmıştır (ekrandan, 00:45:00):

| Sütun | Kodlama |
|---|---|
| ER | 0 = negatif, 1 = pozitif |
| PR | 0 = negatif, 1 = pozitif |
| HER2 | 0 = negatif, 1 = pozitif, 2 = sınırda |
| Moleküler alt tip | 0 = luminal benzeri, 1 = ER/PR pozitif ve HER2 pozitif, 2 = HER2, 3 = üçlü negatif |
| Oncotype skoru | Sayısal (bazı hastalarda yok) |
| Evre (tümör boyutu) | Sayısal |

> **Ek bilgi (derste anlatılmadı):** ER (östrojen reseptörü), PR (progesteron reseptörü) ve HER2 (insan epidermal büyüme faktörü reseptörü 2), meme tümörlerinin tedavi seçimini belirleyen biyobelirteçlerdir. Üçlü negatif (TNBC), üç reseptörün de negatif olduğu ve hormon tedavisine yanıt vermeyen alt tiptir.

### 5.2 Veri boyutu sorunu ve hocanın çözümü

Öğrenci veri setinin boyutunun saklama ve işleme açısından çok büyük olduğunu belirtti. Hoca indirme işinin okulun ağından yapılabileceğini, birkaç yüz GB'ın bir sabit diske sığacağını, sonra bir alt kümeyle çalışılacağını söyledi. DICOM görüntüler PNG ya da BMP'ye çevrilip gerekirse yeniden boyutlandırılabilir; veriyi temizleyip çalışılabilir hale getirmek başlı başına değerli bir iştir.

Literatürde bu veriyle yapılan bazı çalışmalarda yaklaşık 260 hastalık bir alt kümenin kullanıldığı, alt küme seçiminin tıbbi bir gerekçeye dayandığı, ancak hangi hastaların seçildiğinin açık olmadığı belirtildi. Hoca eksik sınıf ya da özellik bilgisi olan hastaların elenebileceğini, örneğin önemli bir parametreyse yalnız Oncotype skoru bulunan hastalarla çalışılabileceğini söyledi. Literatürde farklı kontrast serileri ayrı ağlarla eğitilmiştir (örneğin 4 seri varsa 4 ağ).

### 5.3 Tümör kutusu (bounding box) anotasyonu

Veri setinde piksel düzeyinde bölütleme maskesi yoktur; bunun yerine ayrı bir anotasyon tablosu her hasta için tümörü saran kutunun başlangıç ve bitiş satırını, başlangıç ve bitiş sütununu ve tümörün göründüğü başlangıç ve bitiş kesitini verir (ekrandan, 00:50:00).

Hocanın ana fikri şudur: bir hastanın bütün kesitleri gerekli değildir, yalnız tümörün göründüğü kesitler alınmalıdır. Örneğin ekranda incelenen bir hastada tümör 97 ile 121. kesitler arasında görünür ve kutunun sınırları satırlarda 328-374, sütunlarda 404-446'dır. Hoca birlikte kesitlere bakarak tümörün bu aralıkta göründüğünü, sonrasında kaybolduğunu gösterdi. Bu kesitler seçilip PNG olarak kaydedilirse veri boyutu çok düşer ve elde etiketli, değerli bir veri seti oluşur.

Kutu boyutları hastadan hastaya değişir. Hoca iki örnekten genişlik hesapladı: $374 - 328 = 46$ ve $193 - 172 = 21$ piksel. Değişken boyutlu kutular için bir üst sınır boyutu belirlenip kırpılan bölgeler CNN'lere verilebilir.

**Soru:** Kaggle örneklerinde ground truth siyah-beyaz maske olarak verilmiş; burada kutu bilgisiyle nasıl çalışılacak?
**Cevap:** Burada bölütleme yapılmayacak. Kutu yalnız tümörlü kesitleri ve bölgeyi seçmek için kullanılır; problem bir sınıflandırma problemidir.

### 5.4 Sınıflar ve sınıflandırma kurgusu

Hoca makalenin deney kısmını ekranda birlikte okudu: görüntüleme özelliklerinin farklı tümör alt tiplerini ayırt edebildiği belirtiliyordu. Makaledeki Table 3, eğitim ve test kümelerindeki hasta dağılımını verir (ekrandan, 01:00:00):

| Moleküler belirteç | Ayrıntı | Eğitim | Test |
|---|---|---|---|
| Moleküler alt tip ($N = 461$ / $461$) | Luminal A | 305 (%66,16) | 290 (%62,91) |
| | Luminal B | 47 (%10,20) | 57 (%12,36) |
| | HER2 | 27 (%5,86) | 32 (%6,94) |
| | TNBC | 82 (%17,79) | 82 (%17,79) |
| ER durumu ($461$ / $461$) | Pozitif | 341 (%73,97) | 345 (%74,84) |
| | Negatif | 120 (%26,03) | 116 (%25,16) |
| PR durumu ($461$ / $461$) | Pozitif | 306 (%66,38) | 292 (%63,34) |
| | Negatif | 155 (%33,62) | 169 (%36,66) |
| HER2 durumu ($461$ / $461$) | Pozitif | 74 (%16,05) | 89 (%19,31) |
| | Negatif | 387 (%83,95) | 372 (%80,69) |
| Ki-67 ($246$ / $204$) | Yüksek | 153 (%62,20) | 155 (%75,98) |
| | Düşük | 93 (%37,80) | 49 (%24,02) |

Aynı sayfadaki Table 4, test kümesinde eğitilmiş çok değişkenli modellerin AUC değerlerini verir (ekrandan, 01:00:00):

| Görev | Test AUC (%95 GA) | p-değeri |
|---|---|---|
| Luminal A ve diğer alt tipler | 0,697 (0,647-0,746) | < 0,0001 |
| Luminal B ve diğerleri | 0,566 (0,494-0,638) | 0,13 |
| HER2 ve diğerleri | 0,633 (0,539-0,727) | 0,03 |
| TNBC ve diğerleri | 0,654 (0,589-0,720) | < 0,0001 |
| ER pozitif ve negatif | 0,649 (0,591-0,705) | < 0,0001 |
| PR pozitif ve negatif | 0,622 (0,569-0,674) | < 0,001 |
| HER2 pozitif ve negatif | 0,500 (0,433-0,567) | 0,81 |
| Yüksek ve düşük Ki-67 | 0,624 (0,531-0,718) | 0,01 |

Tabloların yüzdeleri sayılarla tutarlıdır (örneğin $305/461 = \%66{,}16$). Hoca bu tablolara dayanarak sınıflandırmanın tek bir model değil, ER, PR, HER2 durumu ve moleküler alt tip (Luminal A, Luminal B, HER2, TNBC) için ayrı ayrı modellerle yapılacağını söyledi; reseptör durumlarına göre pozitif/negatif ayrımı bile başlı başına bir sonuçtur. Eğitim kümesi 461 hastadır, ancak her hastanın tümörlü kesitlerinin her biri bir eğitim örneği olacağından örnek sayısı hasta sayısının çok üstüne çıkar.

### 5.5 Yöntem önerisi

Öğrenci önceki haftada konuşulan U-Net türevlerini (U-Net, U-Net++, Trans U-Net, Swin U-Net) incelemişti. Hoca bu problemde sınıflandırma yapılacağı için standart transfer öğrenmesiyle, yani ResNet, DenseNet, Inception ve Xception gibi önceden eğitilmiş CNN'lerle başlanmasının yeterli olduğunu söyledi. Bu projede zor kısım veridir; yöntem baştan zorlaştırılmadan adım adım ilerlenmelidir. Önce elde görüntü ve sınıf bilgisi eşleşmeleri oluşturulmalı, sonra ayrıştırılıp ayrıştırılamadığına bakılmalıdır.

## 6. MATLAB ile kolorektal doku sınıflandırması ve bellek sorunu

Bu sunum İngilizce yapıldı; altyazı büyük ölçüde bozuk olduğundan içerik ekrandan ve okunabilen kısımlardan kurulmuştur. Öğrenci MATLAB'de transfer öğrenmesi yapıyordu: ağı MATLAB'in ağ tasarım aracında (Deep Network Designer) açıp son katmanları kendi veri setine göre değiştiriyor, ardından kendi kodunu yazıyordu. Veri seti 7 sınıflı bir kolorektal doku sınıflandırma setidir; görüntüler 224 x 224'e küçültülmüş PNG ve JPG klasörleri olarak hazırlanmıştı (ekrandan, 01:05:00).

NASNet-Mobile ile doğrulama frekansı 10 ya da 50 seçilerek 5 katlı çapraz doğrulama yapıldı; her katın sonucu ve genel sonuç ayrı ayrı gösterildi. Ortalama doğruluk yaklaşık %70-74'tü.

Asıl sorun bellekti. Hocanın önerileri şunlardır:

- Veriyi küçük alt kümelerle eğitmek: örneğin 1000 örnekle eğitip ağ ayarlarını kaydetmek, sonra sonraki 1000 örnekle eğitime devam etmek ("çalıştır, kaydet, çalıştır, kaydet"). Bu yol da zaman alıcıdır.
- Python'a geçmek.
- MATLAB Online kullanmak. Ancak MATLAB Drive sınırı 5 GB, PNG veri seti ise yaklaşık 12 GB'tı.
- PNG daha çok yer kapladığı için veri setini JPG'ye çevirmek; bu, boyutu yaklaşık 2,6 GB'a indirdi.

Hoca yalnız NASNet ile kalınmamasını, başka transfer öğrenmesi ağlarıyla (DenseNet, ResNet-50, Inception, Xception) karşılaştırma yapılmasını istedi.


## 7. Graf dikkat ağlarıyla hücre çekirdeği bölütlemesi

### 7.1 Veri setinin graf biçimine getirilmesi

Bu sunum, önceki haftada kararlaştırılan graf evrişim ağları (GCN) ve dikkat (attention) mekanizması tabanlı bir mimari üzerine bir haftalık ilerlemeyi anlattı. Ekrandaki "Week 1" slaytına göre (ekrandan, 01:10:00): graf dikkat ağı (GAT) eğitimleri ve dokümantasyonu incelendi; PyTorch Geometric için veri seti oluşturucu (dataset generator) uygulaması sürüyor; ağ oluşturma Colab'de yapılıyor.

Amaç, elde bulunan MoNuSeg (çok organlı hücre çekirdeği bölütleme) veri setini PyTorch Geometric'in tanıyacağı biçime getirmekti. Takılınan nokta şuydu: veri setinin nasıl kurulacağı seçilecek yönteme bağlıdır.

- Süperpiksel tabanlı bir yöntem seçilirse: görüntü (her bant için) süperpiksellere ayrılır, her süperpiksel bir düğüm olarak düşünülür ve graf bu düğümler üzerinden kurulur.
- Piksellerin komşuluk ilişkisine dayalı bir yöntem seçilirse: veri seti oluşturucusu buna göre yazılmalıdır.

Öğrenci her iki seçeneğe de uyacak şekilde veriyi okuyup belleğe uygun biçimde yükleyecek kadar kodu yazmıştı.

### 7.2 İncelenen mimariler

**GCN + CNN füzyonu:** Aynı görüntü üzerinde hem graf evrişim ağı hem CNN çalıştırılır, çıktılar bir füzyon ağıyla birleştirilip sınıflandırma yapılır. Avantajı, grafların birbirinden uzak nesneleri temsil etme yeteneğiyle standart evrişim ağlarının yerel bölgelerdeki iyi tahmin yeteneğini bir araya getirmesidir. Bu yaklaşım sınıflandırma için önerilmiştir, bölütlemeye çevrilebilir.

**Spektral Piramit Graf Dikkat Ağı (SPGAT):** Hiperspektral uydu görüntülerinin sınıflandırılması için önerilmiş bir yöntemdir (arXiv 2001.07108) (ekrandan, 01:15:00). Ekrandaki şemaya göre yapı şöyledir:

```text
Hiperspektral küp
  -> 4 kol: Conv3D [3x1x1], genişleme (dilation) 1, 12, 24, 36  + 1 kol: spektral havuzlama
  -> her kolda: 2 artık blok -> iki Conv2D [1x1] -> çarpım -> softmax (dikkat)
  -> her koldan bir graf (düğümler ve kenarlar)
  -> spektral dikkat bloklarıyla kollar birleştirilir
  -> Conv2D -> sınıflandırma haritası
```

Öğrenci bu yapıyı 3B evrişim yerine 2B evrişimle kendi veri setine uyarlayabileceğini düşündü. Hoca her iki yaklaşımı da iyi buldu.

### 7.3 Süperpiksel yerine öğrenen bir yapı

Öğrenci süperpiksel kullanmak istemediğini açıkladı: süperpiksel, birbirine yakın piksel değerlerini elle ayarlanan bir parametreye bağlı olarak ilişkilendirmek demektir. Bunun yerine bu ilişkiyi ağın kendisinin öğrendiği, daha yalın bir çözüm tercih edildi. Hedef, SPGAT'a benzeyen, bir graf kolu ve bir CNN kolu olup sonra füzyon yapan kompakt modeli çalışır hale getirmek, ardından dikkat kısmına katkılar ekleyerek yeni bir yöntem önermektir.

## 8. Xception ile akciğer ve kolon kanseri sınıflandırması

Son sunum da İngilizce yapıldı ve altyazısı büyük ölçüde bozuktur. Konu yine akciğer ve kolon kanseri histopatolojik görüntüleriydi ve yöntem MATLAB'de transfer öğrenmesiydi (ekrandan, 01:20:00). Ekrandaki slayta göre Xception ağı eğitilirken eğitim ilerleme grafiklerinde doğruluk dalgalı seyretmiş, komut penceresinde GPU belleğinin düşük olduğu ve cihazda belleğin tükendiği uyarıları alınmıştır; MATLAB önerisi `MiniBatchSize` değerini küçültmektir (ekrandan, 01:25:00). Veri yaklaşık %80 eğitim ve %20 test olarak bölünmüştü <!-- BELİRSİZ: bölme oranı bozuk altyazıdan çıkarıldı --> ve epok sayısı düşük tutulmuştu (yaklaşık 10).

Hoca k katlı çapraz doğrulamayı anlattı (bkz. Örnek Sorular), daha iyi sonuç için epok sayısının artırılması gerektiğini, yerel bilgisayarda sorun olursa MATLAB Online'a ya da Python'a geçilebileceğini söyledi. Görüntülerin büyük çözünürlüğü (768 x 768 civarı <!-- BELİRSİZ: altyazıda "780" geçiyor -->) bellek sorununu artırdığı için ilk aşamada yeniden boyutlandırma yapılabilir. Öğrenci ayrıca bütün katmanları değiştirebilmek için ağı kodla kurmaya çalıştığını söyledi; hoca yöntemin temelde transfer öğrenmesi olduğunu ve farklı ağların denenmesi gerektiğini hatırlattı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:23:53): Akciğer veri setinde 15.000 görüntü vardır. Bir örnekte 12.000 görüntü eğitim, 3000 görüntü doğrulama için kullanılmıştır. Test için ne kalır ve doğru değerlendirme nasıl yapılmalıdır?

> **Çözüm (derste verildi):** $12.000 + 3000 = 15.000$ olduğundan test için hiç görüntü kalmaz; testin aynı görüntülerle yapılması yanıltıcıdır. Doğrusu k katlı çapraz doğrulamadır: set 5 parçaya bölünür (her parça 3000 görüntü), 3 parça eğitim, 1 parça doğrulama, 1 parça test olarak kullanılır; roller değiştirilerek deneme tekrarlanır ve başarımların ortalaması verilir.

**Soru 2** (derste sözlü, 00:32:43): 768 x 768'lik bir görüntüden 384 x 384'lük kaç yama çıkarılabilir? 5000 görüntüden kaç yama elde edilir? Yama boyutu 192 x 192 olursa ne olur?

> **Çözüm (derste verildi):** $(768/384)^2 = 2^2 = 4$ yama; $5000 \times 4 = 20.000$. 192'lik yamalarla $(768/192)^2 = 16$ yama; $5000 \times 16 = 80.000$. Bildirilen sayı daha azsa bilgi taşımayan (örneğin yağ dokusu) yamaların elendiği düşünülebilir.

**Soru 3** (derste sözlü, 00:15:44): Dört sınıflı beyin tümörü veri setinde %31 doğruluk elde edildi. Bu bir başarı mıdır?

> **Çözüm (derste verildi):** Hayır. Dört sınıfta rastgele tahmin bile yaklaşık $1/4 = \%25$ verir; %31 anlamlı bir öğrenme göstermez. Hocaya göre temel neden sınıf başına yaklaşık 800 görüntüyle verinin az olmasıdır; başarım yükseltilemezse bölütlemeye geçilmelidir.

**Soru 4** (derste sözlü, 00:51:53): Anotasyon tablosundaki tümör kutuları sabit boyutlu mudur? Satır sınırları 328-374 olan bir kutu ile 172-193 olan bir kutunun yüksekliği nedir?

> **Çözüm (derste verildi):** Kutular değişken boyutludur: $374 - 328 = 46$ ve $193 - 172 = 21$ piksel. Bu yüzden bir üst sınır boyutu seçilip kutular bu boyutta kırpılarak ağa verilebilir.

**Soru 5** (derste sözlü, 01:21:24): 100 örneklik bir veri setinde 5 katlı çapraz doğrulama nasıl yapılır?

> **Çözüm (derste verildi, ara adım eklendi):** Veri 5 parçaya bölünür, her parça $100/5 = 20$ örnektir. Her denemede 4 parça (80 örnek) eğitim, kalan 1 parça (20 örnek) test olarak kullanılır. İşlem her parça bir kez test olacak şekilde 5 kez tekrarlanır ve sistemin başarımı 5 sonucun ortalaması olarak verilir.

**Soru 6** (derste sözlü, 00:21:11): Akciğer adenokarsinomu ile kolon adenokarsinomu çok farklı mıdır; bu veri setinde çalışmalar 5 sınıflı mı yoksa 3 + 2 sınıflı mı yapılmıştır?

> **Çözüm (derste verildi):** İncelenen çalışmalar genelde iki organı ayrı ayrı (akciğer için 3, kolon için 2 sınıf) ele almıştır. Görsel ayrımda hücre morfolojisi önemlidir: iyi huylu dokuda hücreler daha düzenli ve yuvarlaktır, karsinomda şekil bozulur.

## Dersin Toparlaması

Bu derste beş farklı tıbbi görüntü projesinin ilerlemesi ele alındı: MR'dan beyin tümörü sınıflandırması, akciğer ve kolon kanseri histopatolojisi (ViT ve Xception ile iki ayrı çalışma), Duke meme kanseri MR veri setiyle reseptör durumu ve moleküler alt tip sınıflandırması, MATLAB'de kolorektal doku sınıflandırması ve graf dikkat ağlarıyla hücre çekirdeği bölütlemesi. Bütün sunumlarda hocanın ortak mesajı aynıydı: önce önceden eğitilmiş ağlarla transfer öğrenmesi yapılarak bir temel sonuç alınmalı, değerlendirme sabit bir ayırma yerine k katlı çapraz doğrulamayla yapılmalı, test verisi eğitimde asla kullanılmamalıdır. Az veride büyük ağların zorlandığı, gerektiğinde problemin bölütlemeye ya da hiyerarşik bir transfer öğrenmesi kurgusuna çevrilebileceği gösterildi.

Büyük veri setlerinde (Duke meme MR gibi) asıl işin veriyi hazırlamak olduğu vurgulandı: anotasyon bilgisine göre yalnız ilgili kesitleri seçmek veriyi küçültür ve değerli bir etiketli set üretir. Kapsül ağları, Vision Transformer'lar, GCN-CNN füzyonu ve SPGAT gibi güncel yöntemler, temel sonuç alındıktan sonra uyarlanacak adaylar olarak konuşuldu; hoca ayrıca Bayesçi derin öğrenmeyi umut vadeden bir araştırma yönü olarak andı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
