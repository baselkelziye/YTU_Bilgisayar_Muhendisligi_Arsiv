# Ders 7 Çalışma Özeti

## Genel Konular

- CNN çalışmalarında sık kullanılan iki veri seti
  - CIFAR-10 (ekrandan, 00:15:00): 10 sınıf (airplane, automobile, bird, cat, deer, dog, frog, horse, ship, truck), 50.000 eğitim ve 10.000 test görüntüsü, toplam 60.000 örnek; her görüntü $32\times32\times3$ (RGB). 100 sınıflı sürümü de vardır.
  - MNIST: 0-9 el yazısı rakamlar, 10 sınıf, $28\times28$ gri seviyeli görüntüler, piksel başına 8 bit. Hoca "programlamanın hello world'ü varsa makine öğrenmesinin de MNIST'i var" ifadesini aktardı. El yazısı olduğu için bazı rakamlar birbirine benzer (örneğin ezilmiş bir 3'e benzeyen 5).
  - Her MNIST görüntüsü $28\cdot28 = 784$ uzunluklu bir vektöre açılabilir; bütün veri seti bir matris olarak tutulabilir, bu da işlemleri daha verimli yapar. Gri seviyeli olduğu için RGB görüntüye göre daha kolaydır.
- Konvolüsyon katmanı (ekrandan, 00:20:00)
  - $32\times32\times3$ görüntüye $5\times5\times3$ filtre uygulanır: filtre bütün renk kanallarını kapsayan üç boyutlu bir konvolüsyon yapar. $5\cdot5\cdot3 = 75$ göz çarpılıp toplanır ve tek bir değer olarak çekirdeğin merkez noktasının çıktısına yazılır.
  - Dolgu yapılmadığı için her kenardan 2 piksel kaybedilir: çıktı $28\times28\times1$. Bu tek filtrenin çıktısına aktivasyon haritası (activation map) denir.
  - 6 adet $5\times5$ filtre 6 ayrı aktivasyon haritası üretir; üst üste konunca $28\times28\times6$ yeni bir "görüntü" elde edilir.
  - Filtrenin derinliği girişin derinliğine eşit olmalıdır: RGB girdide filtre $5\times5\times3$ olur, her renk kanalı için katsayılar ayrıdır.
- Konvolüsyon katmanlarının art arda dizilmesi (ekrandan, 00:25:00)
  - ConvNet, aralarına aktivasyon fonksiyonları konmuş konvolüsyon katmanları dizisidir: $32\times32\times3 \xrightarrow{\text{CONV, ReLU; 6 adet } 5\times5\times3} 28\times28\times6 \xrightarrow{\text{CONV, ReLU; 10 adet } 5\times5\times6} 24\times24\times10 \to \dots$
  - İlk katman düşük seviyeli öznitelikler (kenar, köşegen ve dikey çizgiler gibi, elle tasarlanan özniteliklere benzer), sonrakiler orta ve yüksek seviyeli, daha karmaşık öznitelikler üretir.
  - Filtre katsayıları ağın eğitimde aradığı parametrelerdir: başta rastgele verilir, eğitimle daha iyi değerlere güncellenir.
- Adım (stride) ve çıktı boyutu (ekrandan, 00:30:00)
  - $7\times7$ girdi, $3\times3$ filtre: adım 1 ile çıktı $5\times5$, adım 2 ile çıktı $3\times3$.
  - Genel formül: çıktı $= (N - F)/S + 1$. Sondaki $+1$, çekirdeğin merkez noktasını hesaba katmak içindir.
  - $N=7, F=3$: $S=1 \Rightarrow 5$, $S=2 \Rightarrow 3$, $S=3 \Rightarrow 2{,}33$; tam sayı çıkmadığı için filtre görüntüye tam oturmaz, bu adım kullanılamaz.
- Sıfır dolgu (zero padding) (ekrandan, 00:35:00)
  - $P=1$: $7\times7$ girdi $9\times9$ olur; $3\times3$ filtreyle çıktı $7\times7$, yani girişle aynı boyut.
  - Boyutu korumak için dolgu $P = (F-1)/2$: $F=3 \Rightarrow P=1$, $F=5 \Rightarrow P=2$, $F=7 \Rightarrow P=3$. Filtreler merkez piksele göre simetri için tek boyutludur.
- Parametre sayısı alıştırması (ekrandan, 00:40:00)
  - Girdi $32\times32\times3$, 10 adet $5\times5\times3$ filtre, adım 1, dolgu 2: çıktı $32\times32\times10$.
  - Parametre sayısı: $10\cdot(5\cdot5\cdot3) = 750$ ağırlık $+ 10$ sapma (bias) $= 760$. Her filtreye konvolüsyonun sonunda bir sabit (bias) eklenir.
  - Bu çıktının üstüne $7\times7$ filtre konursa filtre $7\times7\times10$ olmalı, boyutun korunması için dolgu 3 alınmalıdır.
- Konvolüsyon katmanı özeti (ekrandan, 00:45:00)
  - Girdi $W_1\times H_1\times D_1$; dört hiperparametre: filtre sayısı $K$, filtre boyutu $F$, adım $S$, dolgu $P$.
  - Çıktı $W_2\times H_2\times D_2$: $W_2 = (W_1 - F + 2P)/S + 1$, $H_2 = (H_1 - F + 2P)/S + 1$, $D_2 = K$.
  - Parametre paylaşımı: filtre başına $F\cdot F\cdot D_1$ ağırlık; toplam $(F\cdot F\cdot D_1)\cdot K$ ağırlık ve $K$ sapma.
- $1\times1$ konvolüsyon
  - $56\times56\times64$ girdiye 32 adet $1\times1$ filtre (her biri $1\times1\times64$) uygulanınca çıktı $56\times56\times32$ olur. Uzamsal boyut korunur, derinlik filtre sayısına iner; her filtre bir pikselin bütün derinliğini katsayılarla çarpıp toplar.
- Katmanlardaki özniteliklerin görselleştirilmesi (ekrandan, 01:10:00)
  - VGG-16 Conv1_1 (düşük seviye: yönlü çizgiler, renk lekeleri), Conv3_2 (orta seviye: desenler), Conv5_3 (yüksek seviye: gözle anlamlandırılamayan karmaşık desenler), ardından doğrusal ayrılabilir sınıflandırıcı.
  - CIFAR-10 üzerinde CONV-ReLU-POOL dizisi ve tam bağlı katmandan sonra 10 sınıfın skorları: örnek görüntüde en yüksek skor otomobil, ikinci kamyon.
- Max pooling (ekrandan, 01:15:00)
  - Gösterimi küçültür ve daha yönetilebilir yapar; her aktivasyon haritasına bağımsız uygulanır. Bir tür alt örnekleme (subsampling): $2\times2$ bloktan en büyük değer seçilir, görüntü küçülür ama nesne hâlâ tanınabilir; daha az parametreyle temsil edilir.
  - Önceki dersteki $4\times4$ konvolüsyon çıktılarına $2\times2$ max pooling: Filtre 1 için $\begin{bmatrix}3&0\\3&1\end{bmatrix}$, Filtre 2 için $\begin{bmatrix}-1&1\\0&3\end{bmatrix}$ (python ile doğrulandı).
- Aktivasyon fonksiyonları (ekrandan, 01:20:00)
  - Sigmoid $f(x) = \dfrac{1}{1+e^{-x}}$: girdiyi $(0,1)$ aralığına sıkıştırır, $f(0)=0{,}5$. Doygunluk bölgelerinde gradyan neredeyse sıfırdır ("kill gradients"), ağ zor öğrenir; ilk ağırlıklar büyükse çoğu nöron doygunluğa girer.
  - Tanjant hiperbolik: sigmoide benzer, ölçeklenmiş bir biçimidir.
  - ReLU: pozitif girdide çıktı girdiye eşit, negatifte 0. Daha hızlı eğitilir (daha az epok), hesaplaması ucuzdur, kaybolan gradyan sorununu önler.
  - Leaky ReLU: negatif bölgede girdiyi küçük bir katsayıyla (örneğin $0{,}01$) çarparak az da olsa geçirir.
- Düzleştirme (flatten): matris değerlerini satır satır (ya da sütun sütun) bir vektöre dizmek.
- Tam bağlı katman (ekrandan, 01:25:00)
  - $32\times32\times3$ girdi $3072$ uzunluklu vektöre açılır, $10\times3072$ ağırlık matrisiyle çarpılır, 10 sınıfın skorunu veren 10 uzunluklu çıktı elde edilir.
  - Slayttaki $x_{(1\times3072)}$ gösterimi matris-vektör çarpımına uymaz; $x$ $3072\times1$ olmalı ve çıktı $10\times1$ olur (bir öğrencinin sorusu üzerine düzeltildi).
- Basit sinir ağı ve parametre sayısı (ekrandan, 01:30:00)
  - $h = \sigma(W_1x + b_1)$, $y = \sigma(W_2h + b_2)$; 3 girdi, 4 gizli, 2 çıkış nöronu.
  - $4+2 = 6$ nöron (girdiler sayılmaz), $[3\times4]+[4\times2] = 20$ ağırlık, $6$ sapma: $26$ öğrenilebilir parametre.
  - Eğitim: etiketli veriden bir küme (batch) alınır, ağdan ileri geçirilip tahmin yapılır, tahminle gerçek etiket arasındaki fark (kayıp/maliyet) hesaplanır, ağırlıklar bu hatayı azaltacak yönde güncellenir; temel yöntem gradyan iniş.
- Tek ileri geçiş örneği (ekrandan, 01:35:00): $Wx + b$ ile $[0{,}95;\ 3{,}89;\ 0{,}15;\ 0{,}37]$; en büyük skor "positive" sınıfı. Ham skorlar olasılık değildir, softmax gerekir.
- Softmax (ekrandan, 01:40:00)
  - $P(Y=k \mid X=x_i) = \dfrac{e^{s_k}}{\sum_j e^{s_j}}$, $s = f(x, W)$.
  - Skorlar $[3{,}2;\ 5{,}1;\ -1{,}7]$ → üstel $[24{,}5;\ 164{,}0;\ 0{,}18]$ → normalize $[0{,}13;\ 0{,}87;\ 0{,}001]$ (python ile doğrulandı).
- ImageNet yarışması ve CNN mimarileri
  - AlexNet (2012) ile CNN tabanlı ilk kazanan; sonraki yıllarda hata oranı hızla düştü; ResNet (2015) insanın yaklaşık %5'lik hatasının altına indi.
  - AlexNet (ekrandan, 01:45:00): girdi $227\times227\times3$; ilk katman 96 adet $11\times11$ filtre, adım 4; çıktı $(227-11)/4+1 = 55 \to 55\times55\times96$; parametre $(11\cdot11\cdot3)\cdot96 \approx 35\text{K}$.
  - VGGNet (ekrandan, 01:50:00): küçük ($3\times3$) filtreler, daha çok katman. Adım 1'li üç $3\times3$ katmanın etkin alıcı alanı tek bir $7\times7$ katmanınkiyle aynıdır, ama daha derindir, daha çok doğrusal olmayanlık içerir ve daha az parametre gerektirir: $3\cdot(3^2C^2) = 27C^2$ ile $7^2C^2 = 49C^2$.
  - GoogLeNet: Inception modülü ve $1\times1$ konvolüsyonlar. ResNet: 152 katman; artık (residual) blokta iki konvolüsyon katmanının çıktısına bloğun girdisi eklenir (atlamalı bağlantı).
  - Karşılaştırma grafiği: daire büyüklüğü parametre sayısı, yatay eksen işlem miktarı, dikey eksen başarı; Inception ve ResNet modelleri dengeli görünür. Günümüzde EfficientNet ailesi az parametreyle yüksek başarı sağlar.
- Keras: Python ile yazılmış, TensorFlow, CNTK ya da Theano üzerinde çalışan yüksek seviyeli bir sinir ağı API'si (ekrandan, 01:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Renkli görüntüde filtrenin derinliği girişin derinliğine eşit olmalı
  - $32\times32\times3$ girdi için filtre $5\times5\times3$ olur; her renk kanalı için katsayılar ayrıdır. Konvolüsyon üç boyutludur ve tek bir değer üretir.
- Çıktı boyutu formülü ve dolgu kuralı
  - $(N - F + 2P)/S + 1$ ve boyut korumak için $P=(F-1)/2$; CNN tasarlarken çıktıyı önceden hesaplamayı pratik hale getirir. Hoca bu tür hesapları ve verilen çekirdek-girdi için çıktı bulmayı sınav sorusu örneği olarak gösterdi.
- Parametre sayısında sapmalar unutulmamalı
  - Konvolüsyon gösterimlerinde bias görünmez ama parametre hesabında her filtre için bir sapma eklenir ($750 + 10 = 760$).
- Derinliğin faydası
  - Katman sayısı arttıkça insanın gözle algılayamadığı, daha yüksek seviyeli öznitelikler yakalanabilir; derin ağların başarısının bir nedeni budur.
- Softmax ham skorları olasılığa çevirir
  - $[3{,}2;\ 5{,}1]$ gibi skorlar tek başına az anlam taşırken %87 ve %13 gibi değerler sonucu belirginleştirir. Hoca bunu sınav sorusu olabilecek bir hesap olarak gösterdi.
- Küçük filtre, çok katman
  - Üç $3\times3$ katman bir $7\times7$ katmanla aynı alanı kapsar, ama daha az parametreyle; az parametre daha az karmaşık ağ demektir.

## Kısa Tekrar Notları

- CIFAR-10: 10 sınıf, 50.000 + 10.000 görüntü, $32\times32\times3$. MNIST: el yazısı rakamlar, 10 sınıf, $28\times28$ gri seviye.
- Filtre derinliği = girdi derinliği; çıktı derinliği = filtre sayısı.
- Çıktı: $(N - F + 2P)/S + 1$; aynı boyut için $P=(F-1)/2$.
- Parametre: $(F\cdot F\cdot D_1)\cdot K + K$.
- $1\times1$ konvolüsyon derinliği değiştirir, uzamsal boyutu korur.
- Max pooling $2\times2$, adım 2: blok içindeki en büyük değer, boyut yarıya iner.
- Sigmoid ve tanh doyar, gradyanı öldürür; ReLU hızlı ve ucuzdur; Leaky ReLU negatifte küçük eğim bırakır.
- Tam bağlı katman: $W_{10\times3072}\,x_{3072\times1}$ → 10 skor.
- 3-4-2 ağ: 20 ağırlık + 6 sapma = 26 parametre.
- Softmax: $e^{s_k}/\sum_j e^{s_j}$.
- AlexNet ilk katman çıktısı $55\times55\times96$; VGG $3\times3$ filtreler; GoogLeNet Inception; ResNet atlamalı bağlantı, 152 katman.

## Detaylı Açıklamalar

- Bu derste önceki derste başlanan evrişimli sinir ağları konusu sürdürüldü. Önce CNN örneklerinde çok kullanılan iki veri seti tanıtıldı. CIFAR-10, farklı ortamlarda çekilmiş 10 kategoriden küçük renkli fotoğraflardan oluşur ve yeni geliştirilen modelleri denemek için uygundur. MNIST ise el yazısı rakamlardan oluşan, gri seviyeli ve renk kanalına ihtiyaç duymayan, bu yüzden vektör ve matris biçiminde kolayca temsil edilebilen bir veri setidir.
- Konvolüsyon katmanında filtre, girdinin bütün derinliği boyunca uzanır. $5\times5\times3$ filtre bir konumda 75 çarpım yapar ve bunları toplayıp tek bir sayı üretir; filtre bütün konumlarda kaydırılınca bir aktivasyon haritası çıkar. Kaç filtre kullanılırsa o kadar aktivasyon haritası üretilir ve bunlar yan yana konarak bir sonraki katmanın girdisi olan hacmi (volume) oluşturur. Hoca üç boyutlu girdilere artık "hacim" dendiğini belirtti.
- Çıktı boyutu formülü örneklerle kuruldu. $7\times7$ girdi ve $3\times3$ filtre için adım 1'de 5, adım 2'de 3 çıkar; adım 3'te bölme tam sayı vermez, filtre görüntünün sonuna tam oturmaz. Dolgu eklendiğinde formüle $2P$ girer; tek boyutlu filtreler için $(F-1)/2$ kadar dolgu çıktıyı girişle aynı boyutta tutar. Bu kurallar sayesinde bir katmanın ayarları baştan, hesap yaparak seçilebilir: $32\times32\times10$ hacme $7\times7$ filtre konacaksa filtrenin $7\times7\times10$, dolgunun 3 olması gerektiği hemen söylenebilir.
- $1\times1$ konvolüsyon ilk bakışta anlamsız görünür, ama derin bir girdide her pikselin bütün kanal değerlerini katsayılarla birleştirir ve derinliği istenen sayıya indirir. Bu yapı GoogLeNet ve ResNet gibi mimarilerde de görülür.
- Max pooling, aktivasyon haritalarını küçültür; $2\times2$ blok ve adım 2 ile örtüşme olmadan her bloktan en büyük değer alınır. Bir kuş görüntüsü bu şekilde küçültüldüğünde nesne hâlâ tanınabilir; görüntü daha az parametreyle temsil edilir.
- Aktivasyon fonksiyonları konvolüsyon ya da tam bağlı katman çıktısını belli bir aralığa sıkıştırmak için kullanılır. Sigmoid ve tanh, çok büyük negatif ya da pozitif girdileri sınır değerlere sıkıştırır ve bu bölgelerde türev neredeyse sıfır olduğundan öğrenmeyi zorlaştırır. ReLU ise negatifleri sıfırlayıp pozitifleri olduğu gibi geçirir; basit bir karşılaştırmadan ibaret olduğu için ucuzdur ve eğitimi hızlandırır.
- Öznitelik çıkarımı bittikten sonra hacim düzleştirilir ve tam bağlı katmana verilir. Burada ağırlık matrisi ile girdi vektörünün çarpımı ve sapmanın eklenmesi skorları üretir. Örneğin 3-4-2 yapısındaki küçük bir ağda 26 öğrenilebilir parametre vardır. Eğitimde bir veri kümesi ileri geçirilir, kayıp hesaplanır ve ağırlıklar gradyan inişle güncellenir; ayrıntılar sonraki derse bırakıldı. Ham skorlar softmax ile olasılıklara çevrilir.
- Dersin sonunda ImageNet yarışması üzerinden mimarilerin gelişimi özetlendi: AlexNet büyük filtreler ($11\times11$) ve az katmanla başladı; VGG küçük filtreler ve daha derin yapı kullandı; GoogLeNet Inception modülünü, ResNet ise bir katmanın çıktısını sonraki bir katmana ekleyen artık blokları getirdi. Hoca, slaytların büyük ölçüde Stanford Üniversitesi'nin bilgisayarla görme dersinden alındığını, oradaki ödevlerin çalışmak için çok faydalı olduğunu söyledi. Son olarak Keras kütüphanesi tanıtıldı ve hazır çerçeveleri, içindeki adımların farkında olarak kullanmanın önemi vurgulandı.

<!-- BELİRSİZ: ImageNet yarışmasındaki yıllık hata oranları altyazıda bozuk; yalnız AlexNet için %16,4, GoogLeNet için 6,7 ve ResNet'in insan hatasının (%5) altına indiği anlaşılıyor. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
