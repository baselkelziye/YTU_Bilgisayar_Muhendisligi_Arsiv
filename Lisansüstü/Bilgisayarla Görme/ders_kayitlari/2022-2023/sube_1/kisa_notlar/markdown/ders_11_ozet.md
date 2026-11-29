# Ders 11 Çalışma Özeti

## Genel Konular

- Bilgisayarla görmede derin öğrenme görevleri (ekrandan, 00:05:00)
  - Semantik bölütleme (semantic segmentation): nesne kavramı yoktur, yalnız pikseller vardır; her piksel bir kategoriye (çimen, kedi, ağaç, gökyüzü gibi) etiketlenir.
  - Sınıflandırma + konumlandırma (classification + localization): tek bir nesne için hem sınıf hem sınırlayıcı kutu (bounding box) verilir.
  - Nesne tespiti (object detection): birden çok nesnenin her biri doğru yere çizilmiş bir kutu ve doğru bir etiketle işaretlenir; yani iki parçalı bir iştir.
  - Örnek bazlı bölütleme (instance segmentation): aynı sınıftaki her nesne (örneğin her köpek) ayrı renge boyanır. Çoğu problemde aranan nihai çözüm budur.
  - Giriş slaytı Stanford CS231n dersinin 2018 slaytlarındandır; bu slaytlar tavsiye edildi.
- U-Net: biyomedikal görüntü bölütleme yöntemi
  - 2015'te Ronneberger, Fischer ve Brox tarafından bir konferans bildirisinde önerildi (MICCAI 2015, ekrandan, 00:20:00). Çok yüksek atıf sayısına sahip bir çalışmadır.
  - Adını U şeklindeki mimarisinden alır. Temelde bir kodlayıcı-kodçözücü (encoder-decoder) ağıdır; farkı, daralan yoldaki çıktıları genişleyen yola aktarmasıdır.
  - Aynı ekip sonradan farklı U-Net modelleri ve 3B U-Net de önerdi.
- Semantik bölütleme ile U-Net (ekrandan, 00:15:00)
  - Tanım (slayttan): bir görüntüdeki her pikselin ayrı bir sınıfa kategorize edilmesinin amaçlandığı bilgisayarla görme işlemi.
  - Slayt örneği dört sınıflıdır: gökyüzü, su, insan, yer. Her piksel bu sınıflardan birine atanır.
  - Derin öğrenmeden önce bölütleme bir nesnenin sınırlarını bulmaya odaklanıyordu; şimdi bütün pikseller sınıflandırılır, sınırlar bundan kendiliğinden çıkar (basit bir kenar bulma işlemiyle bulunabilir).
  - İkili (binary) ve çok sınıflı (multi-class) problemlere uygulanabilir.
  - Eğitimde modele iki girdi verilir: orijinal RGB ya da gri seviye görüntüler ve bunlara karşılık gelen piksel etiketleri. Piksel etiketlemek zahmetlidir; bunun için etiketleme araçları vardır.
  - Anlatılan yöntemler denetimli (supervised) yöntemlerdir.
- U-Net'in kullanım alanları (ekrandan, 00:20:00)
  - Biyomedikal görüntüler (ISBI 2015 hücre izleme/bölütleme yarışmasında önceki yöntemlere göre belirgin üstünlük), topraktaki kökler, asfalt çatlakları, tarımsal ürünler (yeşil elma), yapısal olmayan ortam görüntüleri, yollar, uydu görüntüsü (arazi örtüsü), kanalizasyon borusu kusurları, el bölütleme, maden cevheri görüntüleri.
- Daralan yol (contracting path, kodlama)
  - Her blokta art arda iki $3\times3$ konvolüsyon + ReLU, ardından $2\times2$ maksimum havuzlama (max pooling) vardır. Havuzlamadan önce dropout uygulanabilir (ekrandan, 00:25:00).
  - ReLU: $f(x) = \max(0, x)$.
  - Konvolüsyon örneği (ekrandan, 00:25:00): $5\times5$ öznitelik matrisi, $3\times3$ filtre, adım (stride) 2 ile $2\times2$ çıktı $\begin{bmatrix}2 & 5\\ -1 & 3\end{bmatrix}$ elde edilir (python ile doğrulandı).
  - Kodlamanın iki faydası: hız (konvolüsyon küçük görüntüde daha ucuzdur) ve başarım (ayrıntı azalır, aynı sınıftan benzer özellikler daha kolay çıkarılır).
- Ders örneğinin boyutları (ekrandan, 00:35:00)
  - Giriş $128\times128\times1$; her havuzlamada uzamsal boyut yarıya iner, filtre sayısı iki katına çıkar: $128\to64\to32\to16\to8$, filtre sayısı $64\to128\to256\to512\to1024$.
  - Dip noktası $8\times8\times1024$; genişleyen yolda $2\times2$ up-conv ile boyut ikiye katlanır, sonunda $128\times128\times1$ çıktı ($1\times1$ konvolüsyon + sigmoid) üretilir. Eğitim 25 epoch.
- Genişleyen yol (expanding path, kodçözme) ve atlama bağlantıları
  - Up-convolution ile görüntü kademe kademe büyütülür ve konvolüsyonlarla özellik çıkarılmaya devam edilir.
  - Daralan yoldaki her bloğun çıktısı, genişleyen yolda aynı seviyedeki bloğa kopyalanıp birleştirilir (copy and crop / concatenate). Kodlarken kaybolan bilgi, kodçözme sırasında yol gösterici olarak geri verilir; sonuç daha iyi bir bölütlemedir.
- Dropout
  - Eğitim sırasında bir katmandaki nöronların bir kısmı devre dışı bırakılır. Orijinal U-Net'te yoktur ama çoğu çalışmada kullanılır; birkaç puanlık başarım artışı, daha kararlı ağ ve aşırı öğrenmeye (overfitting) karşı yardım sağlar.
- U-Net'in avantajları
  - Yüksek bölütleme başarımı (özellikle medikal görüntülerde), çok sınıflı problemlere uygunluk, basit ve tekrarlayan blok yapısı, kolay uygulanma (Keras ve PyTorch uygulamaları hazır).
  - En önemlisi: az eğitim verisiyle başarılı çalışır; bu, az sayıda anotasyon (ground truth) görüntüsü gerektiği anlamına da gelir.
  - Ölçeklenebilir ve kolay değiştirilebilir mimari: giriş boyutu (örneğin $512\times512$), blok sayısı, filtre sayısı değiştirilebilir; bloklar arasına ek girdiler eklenebilir.
- U-Net varyantları (ekrandan, 00:40:00)
  - Attention U-Net, Inception U-Net, Residual U-Net, Dense U-Net, U-Net++, Adversarial U-Net. Kaynak olarak 2021 tarihli bir derleme makalesi (Siddique ve ark., IEEE Access) gösterildi.
- Keras ile U-Net kodu (anlatımdan)
  - Ağırlıkların ilk değerleri için rastgele tohum (random seed) sabitlenmelidir; aksi hâlde her çalıştırmada farklı başarım görülebilir.
  - Konvolüsyon katmanları `Conv2D` ile kurulur; aktivasyon, padding ve kernel initializer seçilebilir. Model `Model` sınıfıyla derlenir.
- Eğitim, doğrulama ve test (ekrandan, 00:45:00)
  - Doğrulama (validation) kümesi ayar kümesidir: modeli eğit, doğrulama kümesinde değerlendir, sonuca göre parametreleri ayarla, en iyi modeli seç, sonucu test kümesinde doğrula.
  - Yaygın oranlar: %80/%10/%10, %70/%15/%15, %60/%20/%20 (eğitim/doğrulama/test).
  - Veri çok azsa birini-dışarıda-bırak çapraz doğrulama (leave-one-out cross validation) mantıklı bir seçenektir.
- Nesne tespiti: temel tanımlar (ekrandan, 01:25:00)
  - Görüntü sınıflandırma: görüntüye bir sınıf etiketi atanması; aynı zamanda görüntüdeki bir bölgenin sınıfını tahmin etmek.
  - Nesnenin yerini belirleme (object localization): bir ya da daha çok nesnenin etrafına sınırlayıcı kutu çizip yerini belirlemek (merkez koordinatları, genişlik, yükseklik).
  - Nesne tespiti: her nesnenin etrafına kutu çizip ona bir sınıf etiketi atamak; yani konumlandırma + sınıflandırma.
- Nesne tespitinin tarihsel gelişimi (ekrandan, 01:30:00)
  - Geleneksel yöntemler: Viola-Jones (2001), HOG (Dalal, 2005), DPM (Felzenszwalb, 2008-2010). El ile özellik çıkarma + sınıflandırıcı (örneğin Viola-Jones'ta AdaBoost) kullanılırdı ("feature engineering").
  - 2012 AlexNet sonrası derin öğrenme: özellikler ağın içinde öğrenilir, uğraş ağ tasarımına kayar ("network engineering").
  - İki kademeli: R-CNN (2014), SPPNet (2014), Fast R-CNN (2015), Faster R-CNN (2015), FPN (2017). Tek kademeli: YOLO (2016), SSD (2016), RetinaNet (2017), CornerNet (2018), CenterNet (2019), DETR (2020).
- İki kademeli ve tek kademeli tespit ediciler (ekrandan, 01:40:00)
  - İki kademeli: (1) seçmeli arama ya da bölgesel öneri ağı (region proposal network) bir dizi ilgi bölgesi önerir (sınıfsız kutular, nesnelik olasılığı ve kutu regresyonu); (2) önerilen bölgeler kırpılır ve bir sınıflandırıcıda sınıflandırılır.
  - Tek kademeli: görüntü doğrudan ağa verilir; ağ tek işlemde hem kutuları hem sınıf etiketlerini üretir.
  - Çapa (anchor) tabanlı tespit ediciler görüntüye önceden belirlenmiş kutular yerleştirir ve bu kutularda nesne olup olmadığını sorgular; bu tespiti hızlandırır. Çapasız (anchor-free) yöntemler de vardır.
- Başlıca mimariler
  - R-CNN (ekrandan, 01:45:00): giriş görüntüsü, bölge önerileri, boyutu eşitlenmiş (warped) ilgi bölgesi, CNN, SVM sınıflandırıcı ve kutu regresörü.
  - Fast R-CNN: özellikler önce bütün görüntü için konvolüsyonla çıkarılır, öneriler özellik haritası üzerinde işlenir.
  - Faster R-CNN: öneriler ağın içindeki bölgesel öneri ağıyla üretilir; farklı boyuttaki öneriler RoI havuzlama katmanıyla aynı boyuta indirilip sınıflandırıcıya verilir.
  - YOLO: görüntüyü ızgaralara (grid) böler, her hücre için nesne skorları hesaplar, sınıf haritalarıyla birleştirir.
  - SSD: farklı konvolüsyon katmanlarından gelen özellik haritaları ayrı ayrı sınıflandırıcıya ve kutu regresörüne gider.
- Hız ve doğruluk (ekrandan, 01:50:00)
  - mAP değerleri yıllar içinde belirgin arttı: VOC07'de DPM-v1 (2008) için 21,0'dan 80'lerin üzerine; COCO mAP@[.5, .95] ölçütünde 19,7'den 57,7'ye.
  - FPS değeri 30'un üzerinde olan tespit ediciler (YOLO sürümleri, SSD vb.) gerçek zamanlı çalışabilir; R-CNN, SPP-Net, Fast R-CNN gibi yöntemlerin FPS'i çok düşüktür. Hızlı yöntemlerin doğruluğu genelde daha düşüktür; seçim uygulamanın ihtiyacına göre yapılır.
- Başarım ölçütleri (ekrandan, 01:55:00)
  - Hız için FPS; doğruluk için kesinlik (precision) ve duyarlılık (recall). En yaygın ölçüt mAP'dir (mean Average Precision).
  - $IoU = \dfrac{\text{Kesişim alanı}}{\text{Birleşim alanı}}$; gerçek kutu ile tahmin edilen kutu üst üste konur.
  - IoU eşiğin (genelde 0,5) üzerindeyse doğru pozitif (TP), altındaysa yanlış pozitif (FP); var olan bir nesne hiç tespit edilmezse yanlış negatif (FN).
  - $Precision = \dfrac{TP}{TP + FP}$ (tespit ettiklerimin ne kadarı doğru), $Recall = \dfrac{TP}{TP + FN}$ (bütün nesnelerin ne kadarını buldum).
- Nesne tespitinde zorluklar (ekrandan, 02:00:00)
  - İdeal bir tespit edici hem doğru hem verimli olmalıdır: sınıf içi değişimlere dayanıklılık (aydınlatma, poz, deformasyon, ölçek, örtme/kapanma, iç içe geçme, bulanıklık, hareket), sınıflar arası ayırt edicilik (birbirine çok benzeyen farklı sınıflar), zaman/bellek/depolama verimliliği.
  - Örnekler: çok küçük görünen uzaktaki koyunlar (ölçek), otobüsün arkasında kalan araçlar (örtme), farklı görünümlü sandalye ve koltuklar (yüksek sınıf içi varyans), köpek ve kurt (düşük sınıflar arası varyans).
- Uygulama alanları (ekrandan, 02:05:00)
  - Araç tespiti ve takibi, trafikte yaya tespiti, hayvan tespiti ve sayımı, askeri uygulamalar, sağlık (hücre ve organ tespiti), otonom araçlar (trafik levhası, yaya), güvenlik ve gözetim, ulaşım. Yayın sayısı 2021'de yılda yaklaşık 3500'e ulaştı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Semantik bölütleme ile örnek bazlı bölütleme farkı
  - Semantik bölütlemede aynı sınıftaki nesneler ayrılmaz; örnek bazlıda her nesne ayrı etiketlenir. Çoğu problemde istenen örnek bazlı bölütlemedir.
- Kodlamanın (boyut küçültmenin) neden yapıldığı
  - Derste soru olarak soruldu: hız ve daha iyi özellik çıkarma, yani daha iyi sınıflandırma.
- Atlama bağlantılarının faydası
  - Kodlarken kaybolan bilgi kodçözme sırasında geri verilir; küçük boyuttan büyüğe dönülürken görüntünün bambaşka bir şeye dönüşmesi engellenir.
- Az veriyle çalışabilmesi
  - U-Net'in en önemli avantajı; medikal alanda veri ve anotasyon azdır, U-Net bu zahmeti azaltır.
- Doğrulama kümesinin önemi
  - Doğrulama kümesi kullanmadan doğrudan eğitip test etmek sakıncalıdır; parametre ayarı doğrulama kümesiyle yapılır.
- Kavramların karıştırılmaması
  - Sınıflandırma, konumlandırma ve tespit farklı işlerdir; tespit = konumlandırma + sınıflandırma.
- Hız-doğruluk dengesi
  - Gerçek zamanlı bir uygulamada (otonom araç gibi) hızlı tespit edici seçilir; doğruluk öncelikliyse yavaş ama başarılı olan seçilir.
- IoU eşiği uygulamaya göre değişebilir
  - Genelde 0,5 (mAP@0.50) kullanılır, ama bazı senaryolarda nesneyi bir ucundan yakalamak bile (örneğin %10 kesişim) başarı sayılabilir.

## Kısa Tekrar Notları

- Semantik bölütleme: her piksele sınıf; örnek bazlı bölütleme: her nesneye ayrı etiket.
- U-Net (2015): U şekilli kodlayıcı-kodçözücü + atlama bağlantıları.
- Daralan yol: $2\times$ ($3\times3$ conv + ReLU) + $2\times2$ max pool; boyut yarıya, filtre sayısı iki katına.
- Genişleyen yol: $2\times2$ up-conv + birleştirme + konvolüsyonlar; sonda $1\times1$ conv + sigmoid.
- Örnek: $128\times128\times1 \to 8\times8\times1024 \to 128\times128\times1$.
- Dropout: eğitimde nöronların bir kısmını kapatma, aşırı öğrenmeye karşı.
- U-Net az veriyle başarılı; varyantlar: Attention, Inception, Residual, Dense, U-Net++, Adversarial.
- Veri bölme: %80/%10/%10 gibi; az veride leave-one-out çapraz doğrulama.
- Tespit = konumlandırma + sınıflandırma.
- İki kademeli: R-CNN, SPPNet, Fast R-CNN, Faster R-CNN, FPN. Tek kademeli: YOLO, SSD, RetinaNet, CornerNet, CenterNet, DETR.
- Çapa kutuları tespiti hızlandırır.
- FPS > 30: gerçek zamanlı.
- $IoU$ = kesişim / birleşim; eşik genelde 0,5. TP, FP, FN tanımları.
- Precision = TP/(TP+FP), Recall = TP/(TP+FN); en yaygın ölçüt mAP.
- Zorluklar: aydınlatma, ölçek, örtme, iç içe geçme, bulanıklık, sınıf içi yüksek / sınıflar arası düşük varyans.

## Detaylı Açıklamalar

Bu derste derin öğrenme ile iki görev ele alındı: semantik bölütleme ve nesne tespiti. Önce CS231n slaytından görevlerin farkı gösterildi. Semantik bölütlemede nesne yoktur, yalnız pikseller vardır ve her piksel bir sınıfa atanır. Sınıflandırma + konumlandırmada tek bir nesnenin sınıfı ve kutusu bulunur. Nesne tespitinde görüntüdeki birden çok nesnenin her biri doğru kutu ve doğru etiketle işaretlenir. Örnek bazlı bölütlemede ise aynı sınıftaki her nesne ayrı ayrı boyanır.

U-Net, semantik bölütleme için önerilmiş bir kodlayıcı-kodçözücü ağıdır. Daralan yolda (contracting path) her blok iki $3\times3$ konvolüsyon ve ReLU ile başlar, sonra $2\times2$ maksimum havuzlama ile uzamsal boyut yarıya iner. Ders örneğinde $128\times128\times1$ giriş önce $128\times128\times64$ özelliklere dönüşür; ardından $64\times64\times128$, $32\times32\times256$, $16\times16\times512$ ve en dipte $8\times8\times1024$ elde edilir (ekrandan, 00:35:00). Kodlamanın iki faydası derste soru olarak tartışıldı: konvolüsyon büyük görüntüde pahalıdır, küçük görüntüde hızlanır; ayrıca ayrıntı azaldıkça aynı sınıftan görüntülerde benzer özellikler daha kolay yakalanır.

Konvolüsyon katmanı slaytındaki örnekte (ekrandan, 00:25:00) $5\times5$ ikili bir öznitelik matrisi üzerinde $3\times3$ boyutlu $\begin{bmatrix}1&3&2\\1&0&0\\-1&-4&0\end{bmatrix}$ filtresi adım 2 ile gezdirilir. Her konumda eleman eleman çarpım yapılıp toplanır ve $2\times2$ çıktı $\begin{bmatrix}2&5\\-1&3\end{bmatrix}$ bulunur. Çıktı haritası python ile doğrulandı; slayttaki ara blokların ikisinde yazım hatası vardır (genişletilmiş nota bakın).

Genişleyen yolda (expanding path) $2\times2$ up-convolution ile boyut her adımda ikiye katlanır. U-Net'i sıradan kodlayıcı-kodçözücü ağlardan ayıran şey, daralan yoldaki her bloğun çıktısının genişleyen yolda aynı seviyedeki bloğa kopyalanıp birleştirilmesidir. Örneğin dipten gelen up-conv çıktısı, daralan yoldaki $16\times16\times512$ çıktıyla birleşir ve $16\times16\times1024$ olur. Bu sayede kodlama sırasında kaybolan ayrıntı, görüntü büyütülürken yol gösterici olarak kullanılır. Son katmanda $1\times1$ konvolüsyon ve sigmoid ile $128\times128\times1$ bölütleme haritası elde edilir.

U-Net'in en önemli avantajı az veriyle iyi çalışmasıdır. Medikal görüntülerde, özellikle nadir hastalıklarda veri toplamak ve her pikseli etiketlemek çok zordur. Az veri, aynı zamanda az anotasyon demektir. Mimari ölçeklenebilir: giriş boyutu, blok ve filtre sayısı değiştirilebilir; bu yüzden Attention, Inception, Residual, Dense, U-Net++ gibi pek çok varyant önerilmiştir. Keras ile uygulamada rastgele tohumu sabitlemek tekrarlanabilir sonuçlar için önemlidir.

Model eğitiminde doğrulama kümesi parametre ayarı için kullanılır: model eğitim kümesinde eğitilir, doğrulama kümesinde değerlendirilir, ayar yapılır ve en iyi model test kümesinde doğrulanır. Veri büyükse %80/%10/%10 gibi oranlar, çok az veri varsa leave-one-out çapraz doğrulama önerildi: her seferinde bir hasta test için ayrılır, kalanlarla model eğitilir ve sonuçların ortalaması alınır.

İkinci bölümde nesne tespiti işlendi. Tespit, konumlandırma ve sınıflandırmanın birleşimidir. 2012'ye kadar özellikler elle tasarlanıp (Viola-Jones, HOG, SIFT) klasik sınıflandırıcılara veriliyordu. Derin öğrenmeyle özellikler ağın içinde öğrenilmeye başlandı. Derin öğrenme tabanlı tespit ediciler iki gruba ayrılır. İki kademeli olanlar (R-CNN ailesi) önce bölge önerir, sonra bu bölgeleri sınıflandırır. Tek kademeli olanlar (YOLO, SSD) görüntüyü doğrudan işleyip kutuları ve etiketleri tek adımda üretir. R-CNN'de bölge önerileri aynı boyuta getirilip bir CNN'den geçirilir; sonra SVM ile sınıflandırılır ve kutu regresörüyle düzeltilir. Faster R-CNN önerileri ağın içindeki bölgesel öneri ağıyla üretir ve RoI havuzlamayla aynı boyuta indirir. YOLO görüntüyü ızgaraya böler. SSD farklı katmanlardaki özellik haritalarını kullanarak farklı ölçeklerdeki nesneleri yakalar.

Başarım ölçümünde gerçek kutu ile tahmin edilen kutunun kesişim/birleşim oranı (IoU) hesaplanır. Eşik genelde 0,5'tir: üzerindeyse TP, altındaysa FP sayılır; tespit edilemeyen nesne FN'dir. Bunlardan precision ve recall, onlardan da mAP hesaplanır. Hız FPS ile ölçülür; 30 FPS'in üzeri gerçek zamanlı kabul edilir. Hızlı yöntemlerin doğruluğu genelde daha düşüktür, seçim uygulamaya göre yapılır. Son olarak gerçek dünyadaki zorluklar (aydınlatma, ölçek, örtme, iç içe geçme, bulanıklık, sınıf içi ve sınıflar arası varyans) ve uygulama alanları özetlendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
