# Ders 3 Genişletilmiş Notu: Konvolüsyonel Sinir Ağlarının Ayrıntıları ve CNN Mimarileri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tam Bağlantılı Katmandan Konvolüsyon Katmanına
- 2. Aktivasyon Haritaları, Bias ve Görüntü Yığınları
- 3. Art Arda Konvolüsyonlar ve Doğrusal Olmama
- 4. Filtreler Ne Öğrenir?
- 5. Uzamsal Boyutlar: Dolgu, Algılama Alanı ve Adım
- 6. Parametre ve İşlem Sayısı Hesabı
- 7. 1x1 Konvolüsyon ve Konvolüsyon Özeti
- 8. 1B ve 3B Konvolüsyon, PyTorch Konvolüsyon Katmanı
- 9. Havuzlama ve LeNet-5
- 10. Normalizasyon Katmanları
- 11. CNN Mimarileri: AlexNet'ten VGG'ye
- 12. GoogLeNet ve ResNet
- 13. ResNet Sonrası Mimariler ve Verimli Ağlar
- 14. Hangi Mimariyi Kullanmalı?
- Örnek Sorular
- Dersin Toparlaması

## 1. Tam Bağlantılı Katmandan Konvolüsyon Katmanına

Ders, bir önceki derste başlanan konvolüsyonel sinir ağlarına daha ayrıntılı bakmak için farklı bir slayt seti üzerinden ilerledi. Slaytlar, Justin Johnson'ın "Deep Learning for Computer Vision" dersine aittir (ekrandan, 00:15:00). Hoca bu bölümün bir kısmının önceki dersin tekrarı olacağını, ama farklı bir bakış açısı da getireceğini söyledi.

### 1.1 Tam bağlantılı katman

Konvolüsyon kullanmayan standart bir sinir ağında elimizde $32\times32\times3$ boyutlu bir görüntü olsun; 3 kanal RGB'den gelir, görüntü $32\times32$ boyutludur. Bu görüntü önce tek bir vektöre düzleştirilir: $32\cdot32\cdot3=3072$, yani $3072\times1$ boyutlu bir $x$ vektörü elde edilir. Bu vektör ağırlık matrisiyle çarpılır ve yeni bir vektör elde edilir. 10 sınıf varsa bu vektörün 10 elemanı olur. Her eleman o sınıfın normalize edilmemiş log-olasılığı gibi yorumlanır.

Hoca burada "katman" (layer) kavramının önemini vurguladı: modern ağlar birçok katmandan oluşur; bu katmanların bir kısmı konvolüsyon katmanı, bir kısmı tam bağlantılı (fully connected) katmandır. Tam bağlantılı katmanlar bugün de kullanılır.

### 1.2 Konvolüsyon katmanı

Konvolüsyon katmanında aynı görüntü düzleştirilmez; uzamsal yapı, yani x ve y'deki yapı korunur. Hocaya göre bu yaklaşımın güzelliği buradadır. Filtrenin üçüncü boyutu görüntünün kanal sayısıyla eşleşir: 3 kanallı bir görüntü için filtrenin de 3 kanalı olur. Slayttaki ifadeyle filtreler her zaman giriş hacminin bütün derinliğini kapsar (ekrandan, 00:15:00):

- Görüntü: $3\times32\times32$ (derinlik/kanal 3, yükseklik 32, genişlik 32)
- Filtre: $3\times5\times5$
- İşlem: filtre görüntü üzerinde uzamsal olarak kaydırılır ve her konumda iç çarpım hesaplanır.

Filtrenin her konumdaki sonucu, çıkış görüntüsünde tek bir piksel verir. Bu da daha önceki çarpıma benzer: görüntünün ilgili parçasına $x$, filtreye $w$ denirse karşılık gelen elemanlar birebir çarpılıp toplanır, yani $w^Tx$ iç çarpımı hesaplanır. Buna bir de bias terimi $b$ eklenir: $w^Tx+b$.

$3\times5\times5$ bir filtrede 75 eleman vardır. Bu elemanlar görüntünün 75 elemanıyla çarpılır ve toplanır. Yani tek bir çıkış elemanı için 75 çarpma ve toplama yapılır (toplamanın sayısı 74 de denebilir), ardından bias eklenir.

## 2. Aktivasyon Haritaları, Bias ve Görüntü Yığınları

### 2.1 Aktivasyon haritası

Filtre görüntü üzerinde kaydırıla kaydırıla konvolüsyon yapılınca yeni bir görüntü, ya da bir ara özellik, oluşur. Buna aktivasyon haritası (activation map) ya da özellik haritası (feature map) denir. $32\times32$ girişten $28\times28$ bir aktivasyon haritası elde edilir. Bunun nedeni, filtre merkezinin görüntünün kenarlarındaki piksellere yerleşememesidir. Kenarları da filtrelemek için sıfır dolgu (zero padding) gerekir; burada dolgu kullanılmadığı için çıkış küçülür. $5\times5$ filtre her kenardan 2 piksel, bir boyutta toplam 4 piksel kaybettirir: $32\to28$.

### 2.2 Birden çok filtre

Tek bir filtre kullanılmaz. Örneğin ikinci bir filtre ikinci bir aktivasyon haritası verir. 6 filtre kullanılırsa 6 aktivasyon haritası olur. Her aktivasyon haritasını oluşturan bir çekirdek (kernel) vardır; bu konvolüsyon katmanında 6 tane $3\times5\times5$ filtre bulunur. 6 harita bir araya getirilince $6\times28\times28$ boyutlu bir hacim oluşur.

Her filtre için bir bias terimi vardır; bu yüzden 6 boyutlu bir bias vektörü bulunur. Eğitim sırasında öğrenilen şeyler, çekirdeklerin değerleri ve bias değerleridir.

### 2.3 Görüntü yığını (batch)

Eğitim tek bir görüntüyle yapılmaz; bir görüntü yığınıyla (batch of images) yapılır. Hoca "batch" için Türkçe karşılık aradı ve "yığın" sözcüğünü tercih etti. NumPy'da diziler çok boyutlu olabilir; eğitimde kullanılan yapı da böyledir. Birinci boyut görüntü indeksi, ikinci boyut kanal (RGB), sonra satır ve sütun gelir. PyTorch'ta da aynı yapı kullanılır.

Slayttaki gösterim şöyledir (ekrandan, 00:25:00):

- Giriş (görüntü yığını): $N\times C_{in}\times H\times W$. $N$ görüntü sayısı, $C_{in}$ giriş kanal sayısı, $H$ yükseklik, $W$ genişlik.
- Filtreler: $C_{out}\times C_{in}\times K_w\times K_h$.
- Bias: $C_{out}$ boyutlu vektör.
- Çıkış (çıkış yığını): $N\times C_{out}\times H'\times W'$. $N$ yine aynıdır; $C_{out}$ kullanılan çekirdek sayısına, $H'$ ve $W'$ filtre boyutuna bağlıdır.

Örnekte $C_{out}=6$, $C_{in}=3$ olduğundan filtre tensörü $6\times3\times K_w\times K_h$ boyutludur. Hoca, slaytta çekirdek için yükseklik ve genişlik sırasının görüntüdekinden farklı yazılmış olabileceğini, bunun üzerinde durmaya gerek olmadığını söyledi.

## 3. Art Arda Konvolüsyonlar ve Doğrusal Olmama

Bir konvolüsyon katmanının çıktısı yeniden bir konvolüsyon katmanına verilebilir. Örnekte birinci katmanın $6\times28\times28$ çıkışı ikinci katmanın girişi olur. İkinci katmanda 10 çıkış kanalı istenmiştir; demek ki 10 filtre vardır ve her filtre 6 kanallıdır, çünkü girişte 6 kanal vardır. Bu filtreler $3\times3$'tür; $3\times3$ filtre aşağıdan ve yukarıdan birer piksel kaybettirdiği için $28$'lik boyut $26$'ya düşer. Sonra bir sonraki katmana geçilir; slaytta üçüncü katmanda 12 filtre vardır.

Her filtre için yalnız bir skaler bias kullanılır: 6 filtrede 6, 10 filtrede 10, 12 filtrede 12 bias terimi olur.

Slaytta şu soru sorulur: iki konvolüsyon katmanı art arda konursa ne olur? Cevap: yine bir konvolüsyon elde edilir, çünkü konvolüsyon doğrusal bir operatördür. Doğrusal operatörler art arda uygulanınca sonuç yine doğrusaldır. Daha önceki derslerde konuşulduğu gibi karmaşık uzaylar yalnız doğrusal bir çizgiyle ayrılamaz; doğrusal olmama gerekir. Bu yüzden katmanlar arasına ReLU konur:

$$f(x)=\max(0,x)$$

## 4. Filtreler Ne Öğrenir?

Hoca, Justin Johnson'ın 2017 (Stanford) ve 2019 videolarını, bilgisayarla görme çalışacak öğrencilere baştan sona izlemelerini tavsiye etti.

Önceki slaytlarda konvolüsyonsuz sinir ağlarıyla görüntü tanıma denenmişti. Orada giriş $x$ bir ağırlık matrisi $W$ ile çarpılır. $W$'nin her sınıfa ait satırı görüntü boyutuna ($32\times32$) getirilip resim olarak çizilince CIFAR-10 veri setinde geyik, köpek, kurbağa, at, gemi, kamyon gibi sınıflar için birer şablon (template) görülür. Doğrusal sınıflayıcı her sınıf için ortalama değere benzer büyük bir şablon öğrenir.

Konvolüsyon filtrelerine de aynı şekilde bakılabilir. $3\times5\times5$ boyutundaki çekirdekler doğrudan resim olarak çizilebilir. AlexNet'in birinci katmanı $11\times11$ çekirdeklerden oluştuğu için doğrudan resimlenebilir. Bu çekirdekler kenar çıkaran filtrelere benzer; hoca bunları eski Gabor filtrelerine çok benzettiğini söyledi. Bazıları tek noktaları, bazıları lekeleri (blob) ya da alanları, bazıları belirli desenleri bulur. Yani ilk katmanda alt seviye özellikleri çıkaran filtreler öğrenilir.

## 5. Uzamsal Boyutlar: Dolgu, Algılama Alanı ve Adım

### 5.1 Dolgusuz çıkış boyutu

$7\times7$ giriş ve $3\times3$ filtre örneği incelendi (ekrandan, 00:35:00). Giriş $W\times W$ ($W=7$), çekirdek boyutu $K$ ($K=3$) ise çıkış:

$$W-K+1 = 7-3+1 = 5$$

yani $5\times5$ olur. Burada çekirdeğin ve girişin kare olduğu varsayılır; değilse her boyut için ayrı hesap yapılır. Hoca bu hesabı kafadan da yaptığını anlattı: filtre genellikle tek sayılı boyutta alınır; $3\times3$ filtre yukarıdan bir, aşağıdan bir piksel kaybettirir. Ama ağ kurarken matematiksel hesap önemlidir.

### 5.2 Sıfır dolgu

Bu küçülme bazen istenmez. Örneğin küçük bir görüntü çok derin bir ağa verilirse görüntü küçüle küçüle elde çalışacak görüntü kalmayabilir. Bu yüzden görüntü boyutunu korumak için sıfır dolgu yapılır. Dolgu $P$ ile çıkış:

$$W-K+2P+1$$

$W=7$, $K=3$, $P=1$ için $7-3+2+1=7$; çıkış $7\times7$ olur ve giriş boyutu korunur. Boyutu sabit tutmak için genellikle

$$P=\frac{K-1}{2}$$

seçilir: $3\times3$ filtrede $(3-1)/2=1$, yani yukarıdan bir, aşağıdan bir piksel. İstenen başka bir çıkış boyutu varsa $P$ ona göre ayarlanabilir.

### 5.3 Algılama alanı (receptive field)

Çıkıştaki her piksel girişte bir alanı "görür"; o alanın işlenmesi sonucunda elde edilmiştir. Çekirdek boyutu $K$ ise, örneğin $3\times3$'te, her çıkışın algılama alanı $3\times3$'tür. Konvolüsyonlar art arda yapılınca çıkıştaki bir piksel önceki katmanda $3\times3$ bir alana bağlıdır, o alan da bir önceki katmanda daha büyük bir alana bağlıdır. Her art arda konvolüsyon algılama alanına $K-1$ ekler. $L$ katman varsa:

$$\text{algılama alanı} = 1 + L\,(K-1)$$

Burada aynı boyutlu çekirdekler varsayılır. Derste slayttaki şekil üzerinden hesap yapıldı: $K=3$, katman sayısı 3 alındı (hoca hangi katmanların sayılacağını bir an tartıştı ve 3 konvolüsyon katmanı olduğuna karar verdi). $1+3\cdot(3-1)=7$; slayttaki girişteki alan da $7\times7$'dir.

Bu hesap neden önemli? Büyük bir görüntü, örneğin 1024 piksellik bir görüntü, birkaç konvolüsyon sonra belirli bir küçüklüğe indirilip sınıflandırılır. Algılama alanı her katmanda yalnız $K-1$ büyüdüğü için bu küçülme yavaştır ve çok fazla katman gerekir. Bu yüzden ek bir boyut küçültme işlemi yapılır. Bir seçenek adımlı (strided) konvolüsyondur.

### 5.4 Adımlı konvolüsyon

Varsayılan adım (stride) 1'dir. Stride 2 ise filtre ikişer ikişer atlar: bir konumda konvolüsyon yapıldıktan sonra filtre iki sağa geçer, aşağı inerken de iki aşağı iner. Slayttaki genel formül (ekrandan, 00:45:00):

- Giriş: $W$, filtre: $K$, dolgu: $P$, adım: $S$
- Çıkış: $(W-K+2P)/S+1$

Slayttaki örnekte $7\times7$ giriş, $3\times3$ filtre, stride 2 ve dolgu yok: $(7-3)/2+1=3$, çıkış $3\times3$ (ekrandan, 00:45:00).

Hoca ayrıca dolgu $P=1$ ile hesap yaptı: $W=7$, $K=3$, $P=1$, $S=2$.

> **Ders sonrası not:** Hoca bu durumda çıkışı 5 olarak hesapladı ("4, 2 daha 6, 2'ye böldün ... 1 ekledin 5"). Doğrusu $(7-3+2\cdot1)/2+1 = 6/2+1 = 4$, yani çıkış $4\times4$'tür (python ile kontrol edildi).

## 6. Parametre ve İşlem Sayısı Hesabı

Hoca bu hesapları yapabilmenin önemli olduğunu, formülleri akılda tutmak gerektiğini söyledi. Slayttaki örnek (ekrandan, 00:50:00):

- Giriş hacmi: $3\times32\times32$
- 10 tane $5\times5$ filtre, stride 1, pad 2

**Çıkış boyutu:** $(32+2\cdot2-5)/1+1 = 32$. Çıkış $10\times32\times32$ olur; uzamsal boyut sabit kalır.

**Öğrenilecek parametre sayısı:** $5\times5=25$; 10 filtre $250$ eder. 3 kanal olduğu için $3\cdot250=750$ ağırlık vardır. 10 bias eklenince $750+10=760$ parametre olur. Slayttaki değer de 760'tır.

**Çarpma-toplama sayısı:** Hoca neden bu sayının sorulduğunu açıkladı: modern CPU ve GPU'lar bir çarpma ve bir toplamayı tek bir işlem döngüsünde yapabilir. Bir çarpma ve bir toplamaya birlikte bir FLOP (floating point operation) denir. Bir sinir ağı eğitiminin kaç FLOP alacağı önemlidir ve ağ boyutundan hesaplanabilmelidir.

- Çıkış eleman sayısı: $10\cdot32\cdot32 = 10\,240$.
- Her çıkış iki $3\times5\times5$ tensörün (75 eleman) iç çarpımıdır.
- Toplam: $75\cdot10\,240 = 768\,000$ çarpma-toplama (ekrandan, 00:50:00).

Hoca iç çarpımın tam olarak 75 çarpma-toplama olduğunu bir döngüyle açıkladı: toplayıcı sıfırdan başlar; her adımda bir eleman çarpılıp toplayıcıya eklenir. Slayttaki hesapta her pikseli elde ederken eklenen bias toplamaları hesaba katılmamıştır; bias küçük bir sayıdır.

## 7. 1x1 Konvolüsyon ve Konvolüsyon Özeti

### 7.1 1x1 konvolüsyon

Ağlarda $1\times1$ konvolüsyon katmanlarına rastlanabilir; hoca bunun şaşırtmaması gerektiğini söyledi. Slayttaki örnek (ekrandan, 00:55:00):

- Giriş: $64\times56\times56$
- $1\times1$ CONV, 32 filtre (her filtre $1\times1\times64$ boyutlu ve 64 boyutlu bir iç çarpım yapar)
- Çıkış: $32\times56\times56$

$1\times1$ konvolüsyonlar kanal sayısını azaltmaya ya da artırmaya yarar. Her piksel konumunda giriş vektörü bir çekirdekle çarpılır, bias eklenir ve ReLU'ya verilir. ReLU olduğu için buna doğrusal değil, tam bağlantılı denir: her piksel konumunda birbirinden bağımsız tam bağlantılı ağlar (bir tür çok katmanlı algılayıcı) çalışıyormuş gibi olur. Ağlarda genellikle kanal sayısını azaltmak için kullanılır.

### 7.2 Konvolüsyon özeti

Slayttaki özet (ekrandan, 01:00:00):

- Giriş: $C_{in}\times H\times W$
- Hiperparametreler: çekirdek boyutu $K_H\times K_W$, filtre sayısı $C_{out}$, dolgu $P$, adım $S$
- Ağırlık matrisi: $C_{out}\times C_{in}\times K_H\times K_W$, yani $C_{in}\times K_H\times K_W$ boyutlu $C_{out}$ filtre
- Bias vektörü: $C_{out}$
- Çıkış boyutu: $C_{out}\times H'\times W'$; $H'=(H-K+2P)/S+1$, $W'=(W-K+2P)/S+1$

Yaygın ayarlar:

| Ayar | Anlamı |
|---|---|
| $K_H=K_W$ | Küçük kare filtreler |
| $P=(K-1)/2$ | "Same" dolgu, boyut korunur |
| $C_{in}, C_{out}$ = 32, 64, 128, 256 | 2'nin kuvvetleri |
| $K=3, P=1, S=1$ | $3\times3$ konvolüsyon |
| $K=5, P=2, S=1$ | $5\times5$ konvolüsyon |
| $K=1, P=0, S=1$ | $1\times1$ konvolüsyon |
| $K=3, P=1, S=2$ | 2 kat örnek seyreltme |

Hoca bu ayarların, sinir ağlarını pratikte yoğun kullanan araştırmacıların deneyimle bildiği ipuçları olduğunu söyledi.

## 8. 1B ve 3B Konvolüsyon, PyTorch Konvolüsyon Katmanı

### 8.1 1B konvolüsyon

Şimdiye kadar iki boyutlu konvolüsyon görüldü. Bir boyutlu konvolüsyon genellikle tek boyutlu sinyallerde kullanılır: ses işleme ya da metin tanıma gibi. 2B'de giriş $C_{in}\times H\times W$, ağırlık $C_{out}\times C_{in}\times K_H\times K_W$'dir. 1B'de giriş $C_{in}\times W$, ağırlık $C_{out}\times C_{in}\times K$ olur; çekirdeğin uzamsal olarak yalnız bir boyutu vardır. Hoca, metin örneğinde her kanalın tek bir satır gibi düşünülebileceğini, bu konuyu kendisinin kullanmadığını belirtti.

### 8.2 3B konvolüsyon

Üç boyutlu konvolüsyonda hayal etmek zorlaşır, çünkü tensörler beş boyuta çıkar. Giriş $C_{in}\times H\times W\times D$ (yükseklik, genişlik, üçüncü uzamsal boyut ve giriş kanalı) olur; çekirdek üç boyutludur. Girişteki her kanal için bir 3B çekirdek, çıkıştaki her kanal için de bir çekirdek kümesi gerekir.

### 8.3 PyTorch

Slayttaki PyTorch sınıfı (ekrandan, 01:05:00):

```python
torch.nn.Conv2d(in_channels, out_channels, kernel_size, stride=1, padding=0,
                dilation=1, groups=1, bias=True, padding_mode='zeros')
```

Giriş boyutu $(N, C_{in}, H, W)$, çıkış boyutu $(N, C_{out}, H_{out}, W_{out})$ olan katmanın çıkışı:

$$\text{out}(N_i, C_{out_j}) = \text{bias}(C_{out_j}) + \sum_{k=0}^{C_{in}-1} \text{weight}(C_{out_j}, k) \star \text{input}(N_i, k)$$

Notasyon derstekiyle hemen hemen aynıdır: `in_channels` $C_{in}$, `out_channels` $C_{out}$, `kernel_size` $K$, `padding` $P$, `stride` $S$. Dilation ve groups parametrelerine derste girilmedi. Sıfır dolgu dışında başka dolgu türleri de kullanılabilir. Çıkış boyutu formülü önceki formüllere denktir. PyTorch'ta Conv1d ve Conv3d sınıfları da vardır.

## 9. Havuzlama ve LeNet-5

### 9.1 Havuzlama (pooling)

Boyutu daha hızlı indirmek için havuzlama yapılır. Havuzlamada bir filtre varmış gibi düşünülür. Max pooling'de pencerenin en büyük değeri seçilip çıkışa yazılır. Derste $2\times2$ çekirdek ve stride 2 örneği anlatıldı: ilk pencerenin maksimumu 8, diğer pencerelerinki 6, 3 ve 4 olarak çıkışa yazılır.

Havuzlama, görüntüdeki nesnelerin küçük yer değiştirmelerine karşı değişmezlik (invariance) sağlar: 6 değeri pencerenin hangi köşesinde olursa olsun çıkışa yine 6 gelir. Bu, algoritmaya uzamsal bir sağlamlık katar. Havuzlamada öğrenilen parametre yoktur. Genellikle max pooling kullanılır; average pooling de vardır. Yaygın ayar kernel 3, stride 2'dir; AlexNet'te de böyledir.

### 9.2 LeNet-5

Klasik mimari (ekrandan, 01:10:00):

$$[\text{Conv}, \text{ReLU}, \text{Pool}]\times N,\ \text{flatten},\ [\text{FC}, \text{ReLU}]\times N,\ \text{FC}$$

Örnek LeNet-5'tir (LeCun vd., "Gradient-based learning applied to document recognition", 1998). Girişten konvolüsyonlarla görüntü haritaları elde edilir, alt örnekleme (subsampling, yani havuzlama) yapılır, tekrar konvolüsyon ve alt örnekleme gelir, sonunda tam bağlantılı katmanlarla çıkışa bağlanılır. Mimari 1998'de önerilmiş ama yeterli veri ve hesaplama gücü olmadığı için büyük başarı elde edememiştir.

> **Ders sonrası not:** Hoca önce derin öğrenme patlamasının 2006 civarında başladığını söyledi, ders ilerleyince bunu 2012 (AlexNet) olarak düzeltti.

Ağ boyunca ilerledikçe uzamsal boyut azalır, kanal sayısı artar (1, 3, 6 kanal gibi). Hocaya göre tasarımda toplam hacmin yaklaşık sabit kalmasına dikkat edilmiştir. Her katmanın ağırlık ve çıkış boyutları önceki formüllerle hesaplanabilir.

## 10. Normalizasyon Katmanları

Hoca derste daha önce yerel kontrast normalizasyonunu (local contrast normalization) gördüklerini hatırlattı; burada daha ayrıntılı normalizasyonlar anlatıldı.

### 10.1 Batch normalization

Batch normalization (Ioffe ve Szegedy, ICML 2015) türevlenebilir bir fonksiyondur; geri yayılıma (backpropagation) katılabilir. Oldukça popülerdir ve derin ağların eğitiminde çok faydalıdır.

Giriş $x\in\mathbb{R}^{N\times D}$ olsun (ekrandan, 01:15:00). Hoca örnekte yığın boyutunu $N=1000$, her görüntünün değer sayısını $D=3\cdot32\cdot32=3072$ aldı. Örneğin bir milyon görüntü varsa eğitim biner biner yapılır. Her sütun boyunca:

$$\mu_j = \frac{1}{N}\sum_{i=1}^{N} x_{i,j} \qquad \text{(kanal başına ortalama, boyutu } D)$$

$$\sigma_j^2 = \frac{1}{N}\sum_{i=1}^{N} (x_{i,j}-\mu_j)^2 \qquad \text{(kanal başına varyans, boyutu } D)$$

$$\hat x_{i,j} = \frac{x_{i,j}-\mu_j}{\sqrt{\sigma_j^2+\varepsilon}} \qquad \text{(normalize } x\text{, boyutu } N\times D)$$

$\varepsilon$ sıfıra bölmeyi engelleyen çok küçük bir sayıdır.

Batch normalization ortalamayı sıfır, varyansı bir yapar; bu büyük bir kısıt olabilir. Bu yüzden öğrenilebilir ölçek ve kaydırma parametreleri $\gamma,\beta\in\mathbb{R}^D$ eklenir (ekrandan, 01:20:00):

$$y_{i,j} = \gamma_j\,\hat x_{i,j} + \beta_j \qquad \text{(çıkış, boyutu } N\times D)$$

$\gamma$ ve $\beta$ veriye göre öğrenilir. Slayta göre $\gamma=\sigma$, $\beta=\mu$ öğrenilirse (beklenen değerde) özdeşlik fonksiyonu geri elde edilir. Hoca bunu, önce normalize edip sonra öğrenilmiş ortalama ve standart sapmayla işlemi bir tür tersine çevirmek olarak yorumladı.

### 10.2 Test zamanı sorunu

Slayttaki problem: tahminler mini yığına bağlıdır; test zamanında bu yapılamaz (ekrandan, 01:20:00). Eğitimde binlik yığınların ortalaması alınır; ama kullanım zamanında tek bir görüntü gelir ve ağın yine aynı işlemleri yapması gerekir. Çözüm: eğitim sırasında görülen ortalamaların ortalaması ve varyansların ortalaması bir kenara kaydedilir ve testte bunlar kullanılır. Hoca, aynı görüntüler her epokta tekrar verildiği için bunun pratikte bütün eğitim kümesinin ortalaması ve standart sapması gibi düşünülebileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Yaygın uygulamalarda (örneğin PyTorch'ta) bu değerler büyük olasılıkla eğitim boyunca yığın istatistiklerinin üstel hareketli ortalamasıyla (running mean / running variance) güncellenir.

Test zamanında $\mu$ ve $\sigma$ sabit sayılar olduğu için işlem doğrusal hâle gelir. Bu yüzden önceki tam bağlantılı ya da konvolüsyon katmanının ağırlıklarına katılabilir ve test işlemi hızlanır.

### 10.3 Konvolüsyonel ağlarda batch normalization

Slayttaki karşılaştırma (ekrandan, 01:25:00):

| | Tam bağlantılı ağlar | Konvolüsyonel ağlar (Spatial Batchnorm, BatchNorm2D) |
|---|---|---|
| Giriş | $x: N\times D$ | $x: N\times C\times H\times W$ |
| $\mu,\sigma$ | $1\times D$ | $1\times C\times1\times1$ |
| $\gamma,\beta$ | $1\times D$ | $1\times C\times1\times1$ |
| Çıkış | $y=\dfrac{x-\mu}{\sigma}\gamma+\beta$ | $y=\dfrac{x-\mu}{\sigma}\gamma+\beta$ |

Tam bağlantılı örnekte $\mu$ ve $\sigma$ $3072\times1$ boyutludur, öğrenilecek $\gamma,\beta$ de 3072'şer tanedir. Konvolüsyonel ağlarda her kanal için bir $\mu$ ve bir $\sigma$ elde edilir; bu hesap yığındaki bütün görüntüler ve bütün uzamsal konumlar ($H$, $W$) üzerinden yapılır. Hoca bunu 2 görüntü ve 6 kanallı bir örnekle açıkladı: $N$, $H$ ve $W$ boyutları üzerinden ortalama alınır, yalnız kanal bilgisi kalır ve 6 değerlik bir $\mu$ elde edilir.

Batch normalization genellikle tam bağlantılı ya da konvolüsyon katmanından sonra, doğrusal olmayan fonksiyondan önce, yani işlemler henüz doğrusalken eklenir.

### 10.4 Yararları ve sakıncaları

Deneylerde şunlar görülmüştür:

- Derin ağlar çok daha kolay eğitilir.
- Daha yüksek öğrenme hızları (learning rate) kullanılabilir, yakınsama hızlanır.
- Ağ farklı başlangıç değerlerine (initialization) karşı daha sağlam olur.
- Eğitim sırasında düzenlileştirme (regularization) yapar, aşırı uyumu (overfitting) azaltabilir.
- Test zamanında konvolüsyona katıldığı için ek işlem maliyeti sıfırdır.

Derste incelenen grafikte Inception ağının normal eğitimiyle batch normalization'lı sürümleri karşılaştırılıyordu. Hocaya göre asıl kazanç doğrulukta değil eğitim süresindedir: normal eğitimin yaklaşık 30 milyon iterasyonda ulaştığı başarıya batch norm ile belki 5 milyon iterasyonda ulaşılıyor.

> **Hocanın vurgusu:** Sinir ağlarıyla tez yapacak öğrencilerin batch normalization kullanması gerekli görünüyor.

Sakıncaları: neden bu kadar iyi çalıştığı henüz tam anlaşılmamıştır. Eğitim ve test sırasında farklı işlemler yapıldığı için kodlama da farklı olmalıdır; uygulayıcılar bu yüzden sık kodlama hatası yapar.

### 10.5 Layer, instance ve group normalization

Layer normalization RNN'lerde ve Transformer'larda kullanılır. Hoca slayttaki boyutların batch norm'dan farkını derste tam çıkaramadığını, bunun için Johnson'ın videosuna bakmayı ya da araştırmayı önerdi.

> **Ek bilgi (derste anlatılmadı):** Layer normalization'da ortalama ve varyans büyük olasılıkla her örnek için kendi özellikleri üzerinden hesaplanır ($x: N\times D$ için $\mu,\sigma: N\times1$, $\gamma,\beta: 1\times D$). Yığına bağlı olmadığı için eğitimde ve testte aynı şekilde çalışır.

Instance normalization (konvolüsyonel ağlar için): batch norm'da istatistikler kanal sayısına indirilirken instance norm'da $H$ ve $W$ boyutları ortadan kaldırılır; her görüntü ve her kanal için ayrı bir değer hesaplanır. Bütün bu yöntemlerde kullanım aynıdır; değişen, ortalama ve varyansın hangi boyutlar üzerinden alındığıdır.

Group normalization (2018) instance normalization'dan türetilmiştir: kanallar gruplanır ve her grup için ortalama ve varyans çıkarılır. Slayttaki karşılaştırma şeklinde her yöntemin ortalama aldığı bölge mavi ile gösterilir; eksenler kanal, yükseklik-genişlik ve yığın boyutudur. Hoca şeklin nasıl çizildiğine takılmamak gerektiğini, önemli olanın önceki slaytlardaki hesaplar olduğunu söyledi.

## 11. CNN Mimarileri: AlexNet'ten VGG'ye

Aradan sonra CNN mimarilerine geçildi. Slaytlar mimarileri ImageNet sınıflandırma yarışması üzerinden ele alır. ImageNet yaklaşık bin sınıflı, büyük ve zor bir veri setidir. 2010 ve 2011'de sığ (shallow) yöntemler kazanmıştır; hatalar %28,2 ve %25,8'dir (ekrandan, 02:30:00).

### 11.1 AlexNet (2012)

AlexNet ile hata birden büyük ölçüde düşer ve derin öğrenme bu noktadan sonra patlar. LeNet 1998'de önerilmişti; yani mimari yaklaşık 14 yıl önce geliştirilmiş ama başarıya ulaştırılamamıştı.

Orijinal makaledeki şeklin üst yarısı kesiktir. Bunun nedeni modelin iki GPU kullanacak şekilde tasarlanmasıdır: üst kısım alt kısmın aynısı olduğu için şeklin yarısı konmamıştır. Bugün modeller genellikle bu şekilde GPU'lara bölünmez; bunun yerine veri paralelliği kullanılır: görüntülerin bir kısmı bir GPU'da, bir kısmı başka bir GPU'da işlenir. AlexNet'te ise görüntünün kendisi iki GPU'ya bölünerek işlenmiştir.

Slayttaki özellikler (ekrandan, 01:55:00):

- $227\times227$ giriş
- 5 konvolüsyon katmanı
- Max pooling
- 3 tam bağlantılı katman
- ReLU doğrusal olmayan fonksiyonları
- "Local response normalization" kullanılmış; artık kullanılmıyor
- İki GTX 580 GPU üzerinde eğitilmiş; her birinde yalnız 3 GB bellek var, model iki GPU'ya bölünmüş

Hoca, bugün Colab'ın bile bundan fazla bellek sunduğunu ve AlexNet makalesinin derin öğrenmeyi başlatan makale olarak çok yüksek atıf aldığını anlattı.

Katman katman hafıza, parametre ve FLOP tablosu hızlıca incelendi. Gereken hafıza katmanlar ilerledikçe azalır, parametre sayısı artar. Konvolüsyon katmanlarında işlem sayısı milyonlarca FLOP düzeyinde ve büyüktür ama parametre sayısı nispeten azdır. Tam bağlantılı katmanlarda ise parametre çok fazladır (hoca ilk FC katmanı için tablodaki "37.000 civarı" değeri okudu).

<!-- BELİRSİZ: AlexNet tablosu karelerde görünmüyor; hocanın okuduğu "37.000" değerinin tabloda bin cinsinden yazılmış olup olmadığı (yani yaklaşık 37 milyon parametre) doğrulanamadı. -->

Çekirdekler neden $11\times11$, $5\times5$, $3\times3$? Stride ve dolgu neden böyle? Hocaya göre bunun bir mantığı yoktur; araştırmacılar deneme yanılmayla en iyisini bulmuştur.

> **Hocanın vurgusu:** AlexNet'te hafızanın çoğu ilk konvolüsyon katmanlarında, parametrelerin çoğu son tam bağlantılı katmanlarda, işlemlerin çoğu konvolüsyon katmanlarında harcanır. Mimariler daha az hafıza, daha az parametre ve daha az işlemle daha başarılı olacak şekilde tasarlanır.

### 11.2 ZFNet (2013)

2013'te neredeyse bütün katılımcılar derin öğrenme kullandı. En iyi sonucu Zeiler ve Fergus'un modeli verdi. Slayttaki başlık: "ZFNet: A Bigger AlexNet" (ekrandan, 02:00:00).

- CONV1: ($11\times11$, stride 4) yerine ($7\times7$, stride 2)
- CONV3, 4, 5: 384, 384, 256 filtre yerine 512, 1024, 512 filtre
- ImageNet top-5 hata: %16,4'ten %11,7'ye
- Slayttaki yorum: daha fazla deneme yanılma

Hocaya göre burada da bir mantık yoktur; ağ deneme yanılmayla optimize edilmiştir. Ama hatada büyük bir düşüş vardır.

### 11.3 VGG (2014)

VGG hatayı yaklaşık %7'ye indirdi. Bu tasarımın bir mantığı vardır. VGG tasarım kuralları (ekrandan, 02:05:00):

- Bütün konvolüsyonlar $3\times3$, stride 1, pad 1 (pad 1 ile görüntü boyutu sabit kalır).
- Bütün max pool'lar $2\times2$, stride 2.
- Her pool'dan sonra kanal sayısı iki katına çıkar.

Artık "aşama" (stage) kavramı kullanılır. Bir aşama iki konvolüsyon ve bir pooling'den oluşur. Birinci, ikinci ve üçüncü aşamalar 2 konvolüsyon + pool'dur. Dördüncü ve beşinci aşamalar VGG16'da 3 konvolüsyon + pool, VGG19'da 4 konvolüsyon + pool'dur.

**Neden yalnız $3\times3$?** Algılama alanı bölümünde görüldüğü gibi konvolüsyon katmanları arttıkça bir pikselin algılama alanı $3\times3$, sonra $5\times5$, sonra $7\times7$ olur. Büyük filtrelerin etkisi zaten elde edildiği için $11\times11$ gibi filtrelere gerek yoktur. Bir $5\times5$ konvolüsyon yerine iki $3\times3$ konvolüsyon kullanılırsa ($C$ kanal, $H\times W$ boyut):

| | Bir $5\times5$ konvolüsyon | İki $3\times3$ konvolüsyon |
|---|---|---|
| Parametre | $25C^2$ | $2\cdot9C^2=18C^2$ |
| FLOP | $25C^2HW$ | $18C^2HW$ |
| Algılama alanı | $5\times5$ | $5\times5$ |

Yani daha küçük konvolüsyonlarla daha az parametre ve daha az işlem kullanılır, iki katmanla aynı algılama alanına ulaşılır. Ayrıca her konvolüsyondan sonra bir ReLU geldiği için ağa daha fazla doğrusal olmama eklenir.

**Neden pool'dan sonra kanal ikiye katlanır?** Slayttaki hesap (ekrandan, 02:05:00): giriş $C\times2H\times2W$, katman Conv($3\times3$, $C\to C$) ise

- Hafıza: $4HWC$
- Parametre: $9C^2$
- FLOP: $36HWC^2$

Pool'dan sonra boyut $H\times W$'ye iner, kanal $2C$ olur. Hocanın anlattığına göre bu durumda hafıza yarıya düşer, parametre sayısı $9C^2$'den $36C^2$'ye çıkar, FLOP sayısı sabit kalır.

> **Ek bilgi (derste anlatılmadı):** Giriş $2C\times H\times W$ ve Conv($3\times3$, $2C\to2C$) için hafıza $2C\cdot H\cdot W=2HWC$, parametre $9\cdot(2C)^2=36C^2$, FLOP $36C^2\cdot HW=36HWC^2$ olur; bu, hocanın söylediği değerlerle tutarlıdır.

Amaç her aşamanın işlem miktarını sabit tutarak düzenli (regular) bir tasarım elde etmektir.

AlexNet ile VGG16 karşılaştırması (hocanın okuduğu değerler): hafıza yaklaşık 2 MB'a karşı 48 MB, parametre yaklaşık 60 milyona karşı 140 milyon, işlem yaklaşık 1 GFLOP'a karşı 14 GFLOP. Gereken işlem gücü neredeyse 20 katına çıkmıştır, ama aradaki sürede işlemci gücü ve bellekler de hızla artmıştır.

## 12. GoogLeNet ve ResNet

### 12.1 GoogLeNet (2014)

2014'teki diğer önemli çalışma GoogLeNet'tir. Hoca, VGG'nin akademide küçük bir ekip çalışması olduğunu, GoogLeNet ile Google'ın büyük bir ekiple işin içine girdiğini anlattı. Google mobil cihazlarda da çalışabilecek ağlar istediği için verimliliğe odaklanmış ve birçok yenilik getirmiştir:

- **Agresif başlangıç (stem):** Ağın başında görüntünün uzamsal boyutu hızla düşürülür, çünkü hafızanın büyük kısmı ilk katmanlarda harcanır.
- **Inception modülü:** Çekirdek boyutunun ne olması gerektiği sorusuna cevap olarak paralel dallar kullanılır (ekrandan, 02:10:00). Önceki katmandan gelen giriş dört dala ayrılır: $1\times1$ konvolüsyon; $1\times1$ konvolüsyon ardından $3\times3$ konvolüsyon; $1\times1$ konvolüsyon ardından $5\times5$ konvolüsyon; $3\times3$ max pooling ardından $1\times1$ konvolüsyon. Dalların çıkışları "filter concatenation" ile birleştirilir. Bu yerel yapı ağ boyunca birçok kez tekrarlanır. Hoca bunu, farklı boyutlu konvolüsyonlarla bir tür ölçek uzayı (scale space) oluşturmaya benzetti.
- **$1\times1$ darboğaz (bottleneck):** Kanal sayısını azaltarak verimliliği artırır.
- **Global average pooling:** Sınıflandırmadan hemen önce tam bağlantılı katman yerine global ortalama havuzlama kullanılır. Parametrelerin çok büyük kısmı tam bağlantılı katmanlarda olduğu için çok büyük bir özellik hacmini sınıf sayısına (örneğin 10) indirmek bu yolla çok daha ucuzdur.
- **Yardımcı sınıflayıcılar (auxiliary classifiers):** Gradyanların derin ağlarda iyi yayılmadığı görüldüğü için ara katmanlara ek sınıflayıcılar konur ve geri yayılım üçünden birden gelir. Batch normalization o zaman bulunmamıştı; bugün batch norm ile bunlara gerek kalmadığı görülmüştür.

> **Ders sonrası not:** Hoca "filter concatenation" işleminin dalların çıkışlarını toplayıp toplamadığından emin olmadığını söyledi. Inception modülünde dalların çıkışları büyük olasılıkla toplanmaz; kanal boyutunda art arda eklenir (concatenation), yani çıkış kanal sayısı dalların kanal sayılarının toplamıdır.

### 12.2 ResNet (2015)

2015'te ResNet (Residual Network) çıktı ve devrim niteliğindeydi. O zamana kadar katman sayısı 8, 19, 22 gibi giderken ResNet 152 katmana çıktı ve hata %3,6'ya indi (ekrandan, 02:30:00). Hoca, insanların bu veri setindeki hatasının yanlış hatırlamıyorsa %5 civarında olduğunu, sınıflayıcıların artık insanla rekabet edip onu geçmeye başladığını söyledi.

**Sorun:** Batch normalization ile onlu katman sayılarına kadar gidilebiliyordu, ama daha derin ağlar daha iyi sonuç vermiyordu. Slayttaki mantık (ekrandan, 02:15:00):

- Daha derin bir model daha sığ bir modeli taklit edebilir: sığ modelin katmanlarını kopyalar, fazla katmanları özdeşlik yapar.
- Bu yüzden derin modeller en az sığ modeller kadar iyi olmalıdır.
- Hipotez: bu bir optimizasyon problemidir. Derin modelleri optimize etmek daha zordur; özellikle sığ modelleri taklit etmek için gereken özdeşlik fonksiyonunu ($f(x)=x$) öğrenemezler.

**Çözüm: artık blok.** Ağ, özdeşlik fonksiyonunu kolayca öğrenecek şekilde kurulur. Normal blokta giriş bir konvolüsyondan, ReLU'dan ve ikinci bir konvolüsyondan geçer. Artık blokta giriş $x$, iki konvolüsyonun çıkışına ikinci ReLU'dan önce eleman eleman toplanır. Buna toplamalı kısa yol (additive shortcut) denir. Buradaki güzellik şudur: $x$ doğrudan çıkışa eklendiği için konvolüsyonların ağırlıkları sıfır yapılırsa geriye özdeşlik fonksiyonu kalır.

Ağ artık bu bloklardan oluşur. VGG gibi düzenli bir tasarımdır: $3\times3$ konvolüsyonlar, aşamalar. Her aşamanın ilk bloğu çözünürlüğü yarıya indirir (her boyutta yarı, alanda dörtte bir) ve kanal sayısını iki katına çıkarır; bu VGG fikridir. GoogLeNet'ten de iki fikir alınmıştır: başta uzamsal boyutu hızla düşüren bir stem ve sonda tam bağlantılı katman yerine global average pooling.

Slayttaki iki örnek (ekrandan, 02:20:00):

| | ResNet-18 | ResNet-34 |
|---|---|---|
| Stem | 1 konvolüsyon katmanı | 1 konvolüsyon katmanı |
| Aşama 1 (C=64) | 2 artık blok = 4 konv | 3 artık blok = 6 konv |
| Aşama 2 (C=128) | 2 artık blok = 4 konv | 4 artık blok = 8 konv |
| Aşama 3 (C=256) | 2 artık blok = 4 konv | 6 artık blok = 12 konv |
| Aşama 4 (C=512) | 2 artık blok = 4 konv | 3 artık blok = 6 konv |
| Son | Linear | Linear |
| ImageNet top-5 hata | 10,92 | 8,58 |
| GFLOP | 1,8 | 3,6 |

Hoca, ResNet'lerin VGG'ye benzer hatalara çok daha az işlemle ulaştığını belirtti.

**Darboğaz bloğu.** Daha da iyileştirmek için bloklara $1\times1$ darboğaz konvolüsyonları eklenir: blokta iki değil üç konvolüsyon vardır; baştaki ve sondaki $1\times1$, ortadaki $3\times3$'tür. Baştaki $1\times1$ konvolüsyon kanal sayısını dörtte bire indirir, sondaki geri dört katına çıkarır. Hoca, $3\times3$ konvolüsyonun $9HWC^2$ FLOP gerektirdiğini, $1\times1$ konvolüsyonların ise $4HWC^2$ FLOP gerektirdiğini; böylece daha fazla katmanla daha az işlem yapıldığını anlattı.

> **Ek bilgi (derste anlatılmadı):** $4C$ kanallı girişte iki $3\times3$ konvolüsyonlu temel blok yerine $1\times1$ ($4C\to C$, $4HWC^2$), $3\times3$ ($C\to C$, $9HWC^2$) ve $1\times1$ ($C\to4C$, $4HWC^2$) konvolüsyonlarından oluşan darboğaz bloğunun toplam maliyeti $4+9+4=17$, yani $17HWC^2$ olur. Hocanın andığı $9HWC^2$ ve $4HWC^2$ değerleri büyük olasılıkla bu katmanların tek tek maliyetleridir.

Bu darboğaz bloklarıyla ResNet-50, ResNet-101 ve ResNet-152 oluşur; daha doğru sonuç verirler ama daha fazla işlem gerektirirler. ResNet o yıl ImageNet yarışmalarında ve Microsoft'un COCO veri setindeki yarışmalarda birinci olmuştur. O noktadan sonra ResNet bir temel karşılaştırma ağıdır (baseline): yeni bir ağ önerildiğinde ResNet ile karşılaştırılması beklenir.

Sonraki çalışmalarda blok tasarımıyla oynanmıştır; örneğin ikinci ReLU'nun artık yolun içine alınmasıyla oluşan "pre-activation" ResNet blokları (2016). Biraz iyileşme görülmüş, ResNet-200 gibi daha derin ağlar eğitilebilmiştir ama pratikte çok kullanılmamıştır.

## 13. ResNet Sonrası Mimariler ve Verimli Ağlar

### 13.1 Karmaşıklık karşılaştırması

Hoca mimarilerin ne mantıkla oluşturulduğunu şöyle özetledi: özellikle işlem miktarı çok önemlidir; daha az işlem ve daha az hafızayla başarı elde edilmek istenir. Ama parametre sayısı çok azaltılmak istenmez, çünkü parametre ağın öğrenme gücü demektir.

Slayttaki grafikte (Canziani vd., 2017) yatay eksende işlem sayısı (G-Ops), dikey eksende top-1 doğruluk, daire büyüklüğünde parametre sayısı gösterilir (ekrandan, 02:25:00):

- AlexNet: az işlem, düşük doğruluk (yaklaşık %55).
- VGG-16 ve VGG-19: çok fazla işlem (yaklaşık 30 ve 40 G-Ops), çok fazla parametre, yaklaşık %71 doğruluk.
- ResNet-50: az işlemle yüksek doğruluk (yaklaşık %76); hocaya göre işlem gücü ve başarı açısından oldukça iyi bir yerde.
- ResNet-152 ve Inception-v4: en yüksek doğruluklar (yaklaşık %78-80).

Google Inception üzerinde çalışmaya devam etmiş ve Inception'a ResNet fikirlerini katmıştır.

### 13.2 ImageNet'in son yılları

- 2016: Shao vd. yine 152 katmanla hatayı 3'e indirir. Başarılı olan aslında bir model topluluğudur (ensemble): önceki başarılı modellerin sonuçları oylama gibi yöntemlerle birleştirilir.
- ResNeXt: paralel artık bloklar (ResNet bloklarının paralel dalları birleştirilir); PyTorch bunu da destekler.
- 2017: SENet (Squeeze-and-Excitation Networks) hatayı 2,3'e indirir (ekrandan, 02:30:00). Her artık bloğa bir "squeeze-and-excite" dalı eklenir: global pooling, tam bağlantılı katmanlar, sigmoid ile doğrusal olmama ve ölçekleme. Ölçekleme, bu dalın çıkışının özellik haritasıyla çarpılması demektir; ardından orijinal $x$ yine toplanır. Bu dal, artık bloğa global bağlam (global context) ekler.

Slayta göre yıllık ImageNet yarışması 2017'den sonra yapılmamış ve Kaggle'a taşınmıştır (ekrandan, 02:30:00). Hoca, hatanın %2'lere inmesiyle veri setinin bir anlamda ömrünü doldurduğunu, ama yeni bir mimari öneren makalelerde ImageNet üzerinde deneme yapılmasının hâlâ beklendiğini söyledi.

### 13.3 DenseNet

Yoğun bağlantılı (densely connected) ağlarda her konvolüsyonun çıktısı katmanın çıktısına yeni bir kanal olarak eklenir. Bu ekleme yalnız bir sonraki katmana değil, sonraki bütün katmanlara yapılır. Böylece önceki bilgiler hep korunur; ileriki katmanlarda orijinal görüntü bile bir kanal olarak bulunur. Çok fazla kanal oluşmasını önlemek için araya $1\times1$ konvolüsyonlar konur ve kanal sayısı azaltılır. Bu yapı özelliklerin tekrar tekrar kullanılmasını (feature reuse) sağlar. Hoca, DenseNet'in çok kompakt bir ağ sayılmayabileceğini ekledi.

### 13.4 Küçük ağlar: MobileNet ve ShuffleNet

Gömülü sistemler ve mobil cihazlar için daha da küçük ağlar düşünülür: başarı idare eder olsun, verimlilik çok yüksek olsun. Konvolüsyon bloğu yerine ayrılabilir (separable) konvolüsyonlar kullanılır. Hoca, $3\times3$ bir Gauss filtresinin iki tane 1B filtreye ayrılabildiğini hatırlattı: 9 çarpım yerine 6 çarpım gerekir.

Slayttaki MobileNet karşılaştırması (ekrandan, 02:35:00):

- **Standart konvolüsyon bloğu:** Conv($3\times3$, $C\to C$), Batch Norm, ReLU. Toplam maliyet: $9C^2HW$.
- **Depthwise separable konvolüsyon:** Önce Conv($3\times3$, $C\to C$, groups=$C$), yani "depthwise convolution" ($9CHW$), Batch Norm, ReLU; sonra Conv($1\times1$, $C\to C$), yani "pointwise convolution" ($C^2HW$), Batch Norm, ReLU. Toplam maliyet: $(9C+C^2)HW$.
- **Hızlanma:**

$$\frac{9C^2}{9C+C^2} = \frac{9C}{9+C} \;\to\; 9 \quad (C\to\infty)$$

Yeni ağların tasarımında iki amaç vardır: başarıyı artırmak ve FLOP sayısını, yani maliyeti azaltmak. Ağ küçük olacaksa parametre sayısını da azaltmak gerekir, çünkü parametrelerin mobil cihazın belleğine sığması gerekir. ShuffleNet ve MobileNet bu tür ağlardır.

### 13.5 Sinir ağı mimari araması

Sinir ağı mimarisinin otomatik olarak aranması (neural architecture search) çalışmaları da vardır. Bu çok pahalı bir işlemdir: hocanın anlattığına göre ilk yayında arama 800 GPU üzerinde 28 gün sürmüştür. Sonradan aramalar daha verimli hâle getirilmiştir; slaytta otomatik öğrenilen ağlar kırmızıyla gösterilir.

## 14. Hangi Mimariyi Kullanmalı?

Slayttaki son soru, hangi mimarinin kullanılması gerektiğidir. Hocanın cevabı:

- Birçok problem için kendi mimarinizi tasarlamak yerine ResNet-50 ya da ResNet-101 gibi doğruluğu iyi, kabul görmüş bir ağı kullanmak daha mantıklıdır.
- Verimlilik gerekiyorsa (gerçek zamanlı çalışma, mobil cihaz) MobileNet ya da ShuffleNet gibi ağlar seçilir.
- Daha önce konuşulan transfer öğrenmeyle hazır bir ağ (örneğin ResNet) kendi probleminize uyarlanabilir. Pratikte birçok kişi transfer öğrenme kullanır ya da hiç uyarlamaya gerek bırakmayan hazır ağları doğrudan kullanır.

Yeni bir model önermek zordur: modelinizin ResNet'ten iyi olduğunu göstermek için onu çok uzun süre eğitmeniz gerekir. ResNet (Microsoft Research Asia) ve GoogLeNet (Google) gibi ağlar büyük firmaların çok güçlü donanımlarında eğitilmiştir. Bu yüzden birçok araştırmacı yeni mimari icat etmek yerine mevcut mimarilerle transfer öğrenme yapar ya da mevcut üretici ağların gizli uzayında (latent space) arama gibi farklı araştırma yönlerine gider.

Hoca ders sonunda Stanford CS231n (2017) ve Justin Johnson'ın Michigan "Deep Learning for Computer Vision" (2019) video derslerini ve Ian Goodfellow ve arkadaşlarının "Deep Learning" kitabını, derin öğrenmede sağlam bir temel oluşturmak için şiddetle tavsiye etti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:50:00): Giriş hacmi $3\times32\times32$'dir. Stride 1 ve pad 2 ile 10 tane $5\times5$ filtre uygulanıyor. (a) Çıkış hacminin boyutu nedir? (b) Öğrenilecek parametre sayısı kaçtır? (c) Kaç çarpma-toplama işlemi gerekir?

> **Çözüm (derste verildi):** (a) $(32-5+2\cdot2)/1+1=32$, çıkış $10\times32\times32$. (b) Her filtre $3\cdot5\cdot5=75$ ağırlık; $10\cdot75+10$ bias $=760$. (c) $10\cdot32\cdot32=10\,240$ çıkış, her biri 75 elemanlı iç çarpım: $75\cdot10\,240=768\,000$ (bias toplamaları hariç).

**Soru 2** (ekrandan, 00:45:00): Giriş $7\times7$, filtre $3\times3$, stride 2 ise çıkış boyutu nedir? Genel formül nedir?

> **Çözüm (derste verildi):** Genel formül $(W-K+2P)/S+1$. Dolgusuz: $(7-3)/2+1=3$, çıkış $3\times3$. Derste ayrıca $P=1$ durumu soruldu; doğru sonuç $(7-3+2)/2+1=4$, yani $4\times4$'tür (hoca 5 buldu, bkz. Bölüm 5.4).

**Soru 3** (derste sözlü, 00:41:41): $3\times3$ çekirdekli 3 konvolüsyon katmanı art arda konursa çıkıştaki bir pikselin girişteki algılama alanı ne kadardır?

> **Çözüm (derste verildi):** $1+L(K-1)=1+3\cdot2=7$, yani $7\times7$.

**Soru 4** (derste sözlü, 00:28:20): İki konvolüsyon katmanı arka arkaya konursa ne olur?

> **Çözüm (derste verildi):** Konvolüsyon doğrusal bir operatör olduğu için sonuç yine bir konvolüsyondur. Ağın ifade gücünü artırmak için katmanlar arasına ReLU gibi doğrusal olmayan bir fonksiyon konur.

**Soru 5** (ekrandan, 00:55:00): $64\times56\times56$ boyutlu bir girişe 32 filtreli $1\times1$ konvolüsyon uygulanırsa her filtrenin boyutu ve çıkış boyutu nedir?

> **Çözüm (derste verildi):** Her filtre $1\times1\times64$ boyutludur ve 64 boyutlu bir iç çarpım yapar; çıkış $32\times56\times56$'dır.

**Soru 6** (derste sözlü, 02:36:45): Bir problem için hangi CNN mimarisi kullanılmalıdır?

> **Çözüm (derste verildi):** Çoğu durumda kendi mimarinizi tasarlamak yerine ResNet-50/101 gibi kabul görmüş bir ağ, verimlilik gerekiyorsa MobileNet ya da ShuffleNet kullanılır ve gerekirse transfer öğrenmeyle uyarlanır.

## Dersin Toparlaması

Bu derste konvolüsyonel sinir ağlarının yapı taşlarına önceki derstekinden daha ayrıntılı bakıldı. Konvolüsyon katmanının bir görüntü yığınını nasıl işlediği, filtre ve bias boyutları, dolgu, adım ve algılama alanı formülleri, parametre ve FLOP hesapları, $1\times1$ konvolüsyon, havuzlama ve batch normalization başta olmak üzere normalizasyon katmanları formülleriyle incelendi. Hoca özellikle çıkış boyutu, parametre ve işlem sayısı hesaplarının ağ tasarlarken bilinmesi gerektiğini vurguladı.

İkinci bölümde ImageNet yarışması üzerinden CNN mimarilerinin gelişimi izlendi: deneme yanılmayla tasarlanan AlexNet ve ZFNet, düzenli tasarım kurallarıyla VGG, verimlilik yenilikleriyle GoogLeNet ve artık bağlantılarla çok derin ağları mümkün kılan ResNet. Ardından SENet, DenseNet, MobileNet ve mimari araması gibi sonraki çalışmalara kısaca değinildi. Pratik sonuç olarak kendi mimarisini tasarlamak yerine kabul görmüş bir ağın transfer öğrenmeyle kullanılması önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
