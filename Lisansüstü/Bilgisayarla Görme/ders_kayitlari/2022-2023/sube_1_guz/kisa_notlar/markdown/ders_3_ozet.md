# Ders 3 Çalışma Özeti

## Genel Konular

- Tam bağlantılı katmandan konvolüsyon katmanına geçiş
  - Tam bağlantılı (fully connected) ağda $3\times32\times32$ boyutlu bir RGB görüntü önce $3072\times1$ boyutlu bir vektöre düzleştirilir, ağırlık matrisiyle çarpılır ve örneğin 10 sınıf için 10 elemanlı bir çıktı (normalize edilmemiş log-olasılıklar) elde edilir.
  - Konvolüsyon katmanında görüntünün uzamsal (x, y) yapısı korunur. Filtre her zaman girişin bütün derinliğini (kanal sayısını) kapsar: $3\times32\times32$ görüntü için $3\times5\times5$ filtre (ekrandan, 00:15:00).
  - Filtrenin her konumdaki sonucu, filtre ile görüntü parçasının iç çarpımı artı bir bias terimidir: $w^T x + b$. $3\times5\times5$ filtrede tek bir çıkış pikseli için 75 çarpma-toplama yapılır.
- Aktivasyon haritaları, filtre sayısı ve yığın (batch) yapısı
  - Bir filtrenin görüntü üzerinde kaydırılmasıyla bir aktivasyon haritası (feature map) oluşur. 6 filtre kullanılırsa 6 aktivasyon haritası, yani $6\times28\times28$ boyutlu bir hacim elde edilir (dolgu yoksa $32\to28$).
  - Her filtrenin tek bir skaler bias'ı vardır; 6 filtre için 6 boyutlu bir bias vektörü olur. Eğitimde filtre değerleri ve bias'lar öğrenilir.
  - Eğitim bir görüntü yığınıyla yapılır. Giriş $N\times C_{in}\times H\times W$, çıkış $N\times C_{out}\times H'\times W'$; filtreler $C_{out}\times C_{in}\times K_w\times K_h$, bias $C_{out}$ boyutludur (ekrandan, 00:25:00).
  - Konvolüsyon katmanları art arda bağlanabilir: $6\times28\times28$ girişe 10 tane $6\times3\times3$ filtre uygulanınca $10\times26\times26$ çıkış elde edilir.
- Doğrusal olmama (non-linearity)
  - Konvolüsyon doğrusal bir işlemdir; iki konvolüsyon katmanı art arda konursa yine bir konvolüsyon elde edilir. Karmaşık uzayları ayırabilmek için araya ReLU, $f(x)=\max(0,x)$ gibi doğrusal olmayan fonksiyonlar konur.
- Filtreler ne öğrenir
  - Doğrusal sınıflayıcının ağırlıkları her sınıf için bir şablon (template) gibi görünür.
  - AlexNet'in ilk katmanındaki $11\times11$ çekirdekler resim olarak çizildiğinde kenar bulan, Gabor filtresine benzeyen, nokta ve leke (blob) bulan alt seviye özellik filtreleri görülür.
- Çıkış boyutu, dolgu ve adım (stride)
  - Dolgusuz: çıkış $= W-K+1$. Örnek: $7\times7$ giriş, $3\times3$ filtre: $5\times5$ (ekrandan, 00:35:00).
  - Sıfır dolgu (zero padding) ile: $W-K+2P+1$. $W=7, K=3, P=1$ ise çıkış $7\times7$ olur; boyut korunur. Boyutu korumak için $P=(K-1)/2$ seçilir.
  - Adımlı konvolüsyon: çıkış $=(W-K+2P)/S+1$ (ekrandan, 00:45:00).
- Algılama alanı (receptive field)
  - Çıkıştaki her piksel girişte bir bölgeyi "görür". Tek katmanda bu alan $K\times K$'dır.
  - Aynı boyutlu çekirdeklerle $L$ katman art arda konursa algılama alanı $1+L(K-1)$ olur. $K=3$, $L=3$ için $1+3\cdot2=7$.
  - Büyük görüntülerde bu büyüme yavaş olduğu için çok katman gerekir; bu yüzden adımlı konvolüsyon ya da havuzlama ile boyut ek olarak küçültülür.
- Konvolüsyon örneği: parametre ve işlem sayısı (ekrandan, 00:50:00)
  - $3\times32\times32$ giriş, 10 tane $5\times5$ filtre, stride 1, pad 2: çıkış $10\times32\times32$, öğrenilecek parametre $10\cdot(3\cdot5\cdot5)+10=760$, çarpma-toplama sayısı $10\,240\cdot75=768\,000$.
  - Modern işlemciler bir çarpma ve bir toplamayı tek işlemde yapar; buna FLOP denir. Ağın eğitim maliyeti bu sayılardan hesaplanır.
- $1\times1$ konvolüsyon (ekrandan, 00:55:00)
  - $64\times56\times56$ girişe 32 tane $1\times1\times64$ filtre uygulanınca $32\times56\times56$ çıkış elde edilir. Her filtre 64 boyutlu bir iç çarpım yapar.
  - Kanal sayısını azaltmak (ya da artırmak) için kullanılır; her piksel konumunda bağımsız çalışan bir tam bağlantılı ağ (çok katmanlı algılayıcı) gibi davranır.
- Konvolüsyon özeti ve yaygın ayarlar (ekrandan, 01:00:00)
  - Ağırlık matrisi $C_{out}\times C_{in}\times K_H\times K_W$, bias $C_{out}$; $H'=(H-K+2P)/S+1$, $W'=(W-K+2P)/S+1$.
  - Yaygın ayarlar: kare küçük filtreler ($K_H=K_W$), "same" dolgu $P=(K-1)/2$, kanal sayıları 2'nin kuvvetleri (32, 64, 128, 256); $K=3,P=1,S=1$; $K=5,P=2,S=1$; $K=1,P=0,S=1$; $K=3,P=1,S=2$ (2 kat örnek seyreltme).
- 1B ve 3B konvolüsyon, PyTorch
  - 1B konvolüsyon ses ve metin gibi tek boyutlu sinyallerde kullanılır; giriş $C_{in}\times W$, ağırlık $C_{out}\times C_{in}\times K$.
  - 3B konvolüsyonda giriş $C_{in}\times H\times W\times D$, çekirdek de üç boyutludur.
  - PyTorch'ta `torch.nn.Conv2d(in_channels, out_channels, kernel_size, stride=1, padding=0, dilation=1, groups=1, bias=True, padding_mode='zeros')` sınıfı kullanılır (ekrandan, 01:05:00). Conv1d ve Conv3d de vardır.
- Havuzlama (pooling)
  - Boyutu hızlıca küçültmek için kullanılır; öğrenilen parametresi yoktur. Max pooling'de pencerenin en büyük değeri alınır; $2\times2$ çekirdek, stride 2 örneği anlatıldı.
  - Küçük kaymalara karşı değişmezlik (invariance) sağlar. Yaygın ayar: kernel 3, stride 2 ya da $2\times2$, stride 2.
- Klasik mimari: LeNet-5 (ekrandan, 01:10:00)
  - [Conv, ReLU, Pool] $\times N$, flatten, [FC, ReLU] $\times N$, FC.
  - Ağ boyunca uzamsal boyut azalır, kanal sayısı artar.
- Normalizasyon
  - Batch normalization (2015): $N\times D$ girişte her sütun (özellik) için yığın ortalaması $\mu_j$ ve varyansı $\sigma_j^2$ hesaplanır, $\hat x_{i,j}=(x_{i,j}-\mu_j)/\sqrt{\sigma_j^2+\varepsilon}$ ile normalize edilir (ekrandan, 01:15:00).
  - Ardından öğrenilen $\gamma,\beta\in\mathbb{R}^D$ ile $y_{i,j}=\gamma_j\hat x_{i,j}+\beta_j$ uygulanır; $\gamma=\sigma,\beta=\mu$ öğrenilirse özdeşlik fonksiyonu geri elde edilir (ekrandan, 01:20:00).
  - Test zamanında yığın yoktur; eğitimde görülen ortalama ve varyansların ortalaması kullanılır. Bu durumda işlem doğrusal olur ve önceki konvolüsyon ya da FC katmanına katılabilir.
  - Konvolüsyonel ağlarda (BatchNorm2D): $x: N\times C\times H\times W$, $\mu,\sigma,\gamma,\beta: 1\times C\times1\times1$ (ekrandan, 01:25:00).
  - Genellikle FC ya da konvolüsyon katmanından sonra, doğrusal olmayan fonksiyondan önce konur.
  - Layer, instance ve group normalization: ortalama ve varyansın hangi boyutlar üzerinden alındığı değişir.
- CNN mimarileri (ImageNet yarışması üzerinden)
  - AlexNet (2012): $227\times227$ giriş, 5 konvolüsyon, max pooling, 3 FC katman, ReLU, local response normalization; iki GTX 580 GPU (3 GB) üzerine bölünmüş model (ekrandan, 01:55:00).
  - ZFNet (2013): daha büyük bir AlexNet; CONV1 $11\times11$ stride 4 yerine $7\times7$ stride 2, CONV3-5 filtreleri 384, 384, 256 yerine 512, 1024, 512; top-5 hata %16,4'ten %11,7'ye (ekrandan, 02:00:00).
  - VGG (2014): bütün konvolüsyonlar $3\times3$, stride 1, pad 1; bütün max pool'lar $2\times2$, stride 2; her pool'dan sonra kanal sayısı iki katına çıkar (ekrandan, 02:05:00).
  - GoogLeNet (2014): agresif başlangıç (stem), Inception modülü, $1\times1$ darboğaz (bottleneck), global average pooling, yardımcı sınıflayıcılar (ekrandan, 02:10:00).
  - ResNet (2015): artık (residual) bloklar ve kısa yol (shortcut) bağlantısıyla 152 katmana kadar çıkılır; top-5 hata %3,6.
  - Sonrakiler: ensemble (2016), ResNeXt, SENet (2017, %2,3), DenseNet, MobileNet, ShuffleNet, sinir ağı mimari araması.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çıkış boyutu, parametre sayısı ve FLOP hesaplarını yapabilmek
  - Hoca bu hesapların ağ kurarken önemli olduğunu, formülleri not alıp kullanmak gerektiğini birkaç kez söyledi.
- Konvolüsyonun doğrusal olması
  - Art arda konvolüsyonlar tek bir konvolüsyona denk olduğu için araya ReLU gibi doğrusal olmayan fonksiyonlar gerekir.
- Batch normalization'ın yararları
  - Derin ağları eğitmeyi kolaylaştırır, daha yüksek öğrenme hızına izin verir, daha hızlı yakınsar, başlangıç değerlerine karşı daha sağlamdır, eğitimde düzenlileştirme (regularization) etkisi yapar, testte maliyeti sıfırdır. Hoca, tezlerinde sinir ağı kullanacak öğrencilerin bunu kullanması gerektiğini söyledi.
  - Olumsuz yanları: neden çalıştığı tam anlaşılmamıştır; eğitim ve testte farklı davrandığı için kodlama hatalarına açıktır.
- Mimari tasarımın amacı
  - Daha az hafıza, daha az işlem ve kabul edilebilir parametre sayısıyla daha yüksek başarı. Parametre sayısı öğrenme gücü demek olduğu için çok azaltılmak istenmez.
  - AlexNet'te hafızanın çoğu ilk konvolüsyon katmanlarında, parametrelerin çoğu son FC katmanlarında, işlemlerin çoğu konvolüsyon katmanlarındadır.
- Hangi mimari kullanılmalı
  - Çoğu problemde kendi mimarinizi tasarlamak yerine ResNet-50/101 gibi kabul görmüş bir ağı (verimlilik gerekiyorsa MobileNet, ShuffleNet) alıp transfer öğrenmeyle uyarlamak daha mantıklıdır. Yeni bir mimariyi ResNet ile karşılaştırılabilir hâle getirmek çok büyük donanım gerektirir.

## Kısa Tekrar Notları

- Filtre derinliği = giriş kanal sayısı; filtre sayısı = çıkış kanal sayısı.
- Çıkış boyutu: $(W-K+2P)/S+1$; "same" dolgu: $P=(K-1)/2$.
- Parametre sayısı: $C_{out}\cdot C_{in}\cdot K_H\cdot K_W + C_{out}$.
- Çarpma-toplama sayısı (bias hariç): (çıkış eleman sayısı) $\times$ ($C_{in}K_HK_W$).
- $L$ katman, $K\times K$ çekirdek: algılama alanı $1+L(K-1)$.
- $1\times1$ konvolüsyon kanal sayısını değiştirir, uzamsal boyutu korur.
- Max pooling: parametresiz, küçük kaymalara karşı değişmezlik.
- Batch norm: normalize et, sonra öğrenilen $\gamma,\beta$ ile ölçekle ve kaydır; testte sabit ortalama/varyans.
- İki $3\times3$ konvolüsyon bir $5\times5$ ile aynı algılama alanını verir; parametre $25C^2$ yerine $18C^2$.
- ResNet bloğu: $F(x)+x$; konvolüsyonlar sıfırlanırsa özdeşlik kalır.
- Depthwise separable konvolüsyon maliyeti $(9C+C^2)HW$, standart $3\times3$ konvolüsyon $9C^2HW$.

## Detaylı Açıklamalar

- **Konvolüsyon katmanının hesabı.** $3\times32\times32$ bir görüntüye $3\times5\times5$ bir filtre uygulandığında filtre her konumda görüntünün $3\times5\times5$ bölgesiyle eleman eleman çarpılıp toplanır ve bias eklenir. Dolgu kullanılmazsa filtre merkezi kenardaki 2 piksele yerleşemez; her boyutta toplam 4 piksel kaybedilir ve çıkış $28\times28$ olur. 6 farklı filtre 6 aktivasyon haritası üretir; bunlar üst üste konunca $6\times28\times28$ hacim oluşur. Bu hacme 10 tane $6\times3\times3$ filtre uygulanırsa her boyutta 2 piksel kaybedilir ve $10\times26\times26$ çıkış elde edilir. Her filtre için tek bir skaler bias vardır.

- **Dolgu ve adım.** $7\times7$ girişe $3\times3$ filtre dolgusuz uygulanırsa $7-3+1=5$, yani $5\times5$ çıkış elde edilir. $P=1$ dolgu ile $7-3+2+1=7$ olur ve boyut korunur. Stride 2 ile filtre ikişer piksel atlar; dolgusuz $(7-3)/2+1=3$, yani $3\times3$ çıkış elde edilir (ekrandan, 00:45:00).
  - **Ders sonrası not:** Hoca $W=7,K=3,P=1,S=2$ için çıkışı 5 olarak hesapladı. Doğrusu $(7-3+2\cdot1)/2+1=6/2+1=4$, yani $4\times4$'tür.

- **Konvolüsyon örneği.** $3\times32\times32$ girişe 10 tane $5\times5$ filtre (stride 1, pad 2) uygulanırsa çıkış boyutu $(32-5+2\cdot2)/1+1=32$ olur, yani $10\times32\times32$. Her filtrede $3\cdot5\cdot5=75$ ağırlık vardır; 10 filtre 750 ağırlık eder, 10 bias ile toplam 760 parametre öğrenilir. Çıkışta $10\cdot32\cdot32=10\,240$ eleman vardır ve her biri iki $3\times5\times5$ tensörün (75 eleman) iç çarpımıdır; toplam $75\cdot10\,240=768\,000$ çarpma-toplama işlemi yapılır (ekrandan, 00:50:00). Bias toplamaları bu sayıya katılmamıştır.

- **Batch normalization ayrıntısı.** Yığında 1000 görüntü ve her görüntüde $3\cdot32\cdot32=3072$ değer varsa giriş $1000\times3072$ boyutludur. Her sütun için ortalama ve standart sapma hesaplanır; $\mu,\sigma$ ve $\gamma,\beta$ $1\times3072$ boyutludur. Konvolüsyonel ağlarda ise her kanal için tek bir ortalama ve varyans hesaplanır; bu hesap yığındaki bütün görüntüler ve bütün uzamsal konumlar üzerinden yapılır. Örneğin 2 görüntü ve 6 kanal varsa 6 ortalama değeri elde edilir. Derste Inception ağında batch norm kullanıldığında aynı doğruluğa çok daha az eğitim iterasyonuyla ulaşıldığını gösteren grafik incelendi.

- **VGG'nin tasarım mantığı.** Bir $5\times5$ konvolüsyon yerine iki $3\times3$ konvolüsyon kullanmak aynı algılama alanını verir. Parametre sayısı $25C^2$ yerine $18C^2$, FLOP sayısı $25C^2HW$ yerine $18C^2HW$ olur; ayrıca araya ek bir ReLU girer. $C\times2H\times2W$ girişte $3\times3$ konvolüsyon (C→C) için hafıza $4HWC$, parametre $9C^2$, FLOP $36HWC^2$'dir (ekrandan, 02:05:00). Pool'dan sonra kanal sayısı ikiye katlanınca hafıza yarıya iner, parametre $36C^2$'ye çıkar, FLOP sabit kalır. Böylece her aşamanın işlem maliyeti sabit tutulur.

- **ResNet.** Daha derin bir model, sığ bir modelin katmanlarını kopyalayıp fazla katmanları özdeşlik yaparak onu taklit edebilir; bu yüzden en az onun kadar iyi olmalıdır. Ama derin ağlar daha kötü sonuç veriyordu. Hipotez: bu bir optimizasyon problemidir; derin modeller özdeşlik fonksiyonunu ($f(x)=x$) öğrenemez (ekrandan, 02:15:00). Çözüm, iki konvolüsyonun çıkışına girişin doğrudan, ikinci ReLU'dan önce toplanmasıdır (additive shortcut). ResNet-18: stem, her biri 2 artık bloklu 4 aşama (C=64, 128, 256, 512), linear; top-5 hata 10,92, 1,8 GFLOP. ResNet-34: 3, 4, 6, 3 blok; top-5 hata 8,58, 3,6 GFLOP (ekrandan, 02:20:00). Darboğaz bloğunda $1\times1$ konvolüsyonlarla kanal sayısı dörtte bire indirilip geri çıkarılır; bu yapı ResNet-50, 101 ve 152'yi oluşturur.

- **MobileNet.** Standart $3\times3$ konvolüsyon bloğunun maliyeti $9C^2HW$'dir. Depthwise separable konvolüsyonda önce kanal başına $3\times3$ konvolüsyon (depthwise, $9CHW$), sonra $1\times1$ konvolüsyon (pointwise, $C^2HW$) yapılır; toplam $(9C+C^2)HW$. Hızlanma $9C^2/(9C+C^2)=9C/(9+C)$ olur ve $C$ büyüdükçe 9'a yaklaşır (ekrandan, 02:35:00). Hoca bunu, $3\times3$ Gauss filtresinin iki 1B filtreye ayrılmasına (9 yerine 6 çarpım) benzetti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
