# Ders 8 Genişletilmiş Notu: Optimizasyon, Düzenlileştirme, Dropout, Veri Artırma ve Transfer Öğrenme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yeri ve Kaynak
- 2. Ağın Eğitimi: Genel Döngü
- 3. Doğrusal Skor Fonksiyonu ve Boyutlar
- 4. Küçük Sayısal Örnek: Üç Sınıflı Skor Hesabı
- 5. Kayıp Fonksiyonu ve SVM Kaybı
- 6. Optimizasyon: Gradyan ve SGD Türevleri
- 7. Eğitim Hatasının Ötesi: Aşırı Öğrenme
- 8. Düzenlileştirme Terimi: L1, L2 ve Elastic Net
- 9. Dropout
- 10. Veri Artırma
- 11. CNN ile Transfer Öğrenme
- 12. AlexNet Üzerinden Boyut Hesapları ve Tekrar Edilecek Konular
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yeri ve Kaynak

Ders hibrit yapıldı: hoca sınıftaydı, ekranı bir tablet üzerinden uzak masaüstü bağlantısıyla yönetti ve slaytları Zoom ile çevrimiçi katılımcılarla paylaştı. Tahta yerine tablet kullanılmasının nedeni, uzaktan bağlananların da yazılanları rahat görebilmesiydi; slaytların üzerine kalemle işaretler yapıldı.

Önceki derste evrişimli sinir ağları (CNN), öznitelik çıkarma, tam bağlı katman, aktivasyon fonksiyonları ve max pooling konuşulmuştu. Bu derste derin öğrenmeye devam edildi: modelin eğitilmesi, kayıp fonksiyonu ve optimizasyon, düzenlileştirme, dropout, veri artırma (data augmentation) ve transfer öğrenme. Slaytın kapağında konuların sırası "Optimization, Regularization, Dropout, Data Augmentation, Transfer Learning" olarak verilmiştir (ekrandan, 00:05:00).

Hoca bu bölümde Stanford Üniversitesi'nin derin öğrenme ile görme dersinden çok faydalandığını, o dersin videolarının, ödevlerinin ve ders notlarının paylaşıldığını ve merak edenlerin oradaki sunumları izleyebileceğini söyledi. Slayt kapağında notların Stanford CS231n dersine dayandığı yazıyor (ekrandan, 00:05:00).

> **Ders sonrası not:** Altyazıda dersin kodu "CS-281" olarak geçiyor; slayt kapağında "CS231" yazdığı için doğrusu CS231n'dir.

## 2. Ağın Eğitimi: Genel Döngü

Hoca önce eğitim örnekleriyle modelin eğitilmesini ve model parametrelerinin güncellenmesini özetledi. Slayttaki döngü dört kutudan oluşur (ekrandan, 00:10:00):

- Etiketli verinin bir alt kümesini (batch) al.
- Bunu ağdan ileri geçir, tahminleri elde et.
- Hataları geriye yay (backpropagate).
- Ağ ağırlıklarını güncelle; başa dön.

Etiketli veri, problemin türüne göre değişir: sınıflandırmada her örneğin sınıf etiketi, nesne tespitinde ise sınırlayıcı kutular (bounding box) ve onların etiketleri vardır. Başlangıçta güncellemek istediğimiz parametreleri tutan bir ağırlık matrisi $W$ vardır. Bu matris giriş vektörüyle çarpılarak bir tahmin elde edilir, tahmin etiketli verinin gerçek sonucuyla karşılaştırılarak hata hesaplanır. Hatanın geriye yayılımıyla model parametreleri güncellenir; bu işlemler belirli sayıda tekrarlanınca model işi öğrenir.

Slaytta "bir amaç/maliyet fonksiyonu $J(\theta)$'yı optimize et (minimize ya da maksimize)" yazar. Hoca bunu şöyle açıkladı: hata hesaplanıyorsa hata minimize edilir, bir amaç fonksiyonu varsa maksimize edilir; derste hep hata üzerinden gidilecek ve amaç hatayı minimize etmektir. Hata sinyali, tahminlerle hedef değerler arasındaki farkı ölçer. Bu sinyal ağırlıkları değiştirip daha doğru tahminler almak için kullanılır: gradyanın bir kesrini çıkarmak, maliyet fonksiyonunun (yerel) minimumuna doğru ilerletir. Slaytta ayrıca bir yüzey üzerinde SGD, Momentum, NAG, Adagrad, Adadelta ve RMSprop yöntemlerinin izlediği yolları gösteren bir şekil ve bir eğriye teğet doğrunun eğimini gösteren bir çizim vardır (ekrandan, 00:10:00).

## 3. Doğrusal Skor Fonksiyonu ve Boyutlar

Hoca, önceki derslerden hatırlanan ağırlık matrisi $W$ ve giriş vektörü $x$ ile skor hesabını tekrar etti. Giriş görüntüsü bir vektöre taşınarak $x$ elde edilir. CIFAR-10'daki gibi $32\times32\times3$'lük bir görüntü düzleştirilince (flatten)

$$32 \cdot 32 \cdot 3 = 3072$$

elemanlı, yani $3072\times1$'lik bir $x$ vektörü elde edilir. CIFAR-10 veri setinde 10 kategori olduğundan her sınıf için bir skor üretmek gerekir; bu yüzden $W$ 10 satırlıdır ve boyutu $10\times3072$'dir. Matris-vektör çarpımının sonucu $10\times1$'lik skor vektörüdür; her satırı bir sınıfın tahmini değeridir ve bu değer $\hat{y}$ (y şapka, tahmini çıktı) diye de gösterilir.

Eğitim aşamasında verilen her giriş görüntüsünün gerçek etiketi $y$ bilinir. Gerçek $y$ ile tahmini $\hat{y}$ karşılaştırılarak hata hesaplanır.

## 4. Küçük Sayısal Örnek: Üç Sınıflı Skor Hesabı

İşlemi tahtada gösterilebilecek kadar küçültmek için slaytta problem 3 sınıfa ve 4 piksellik bir görüntüye indirilmiştir (ekrandan, 00:15:00). Giriş görüntüsü tek bir sütuna "gerilince" (stretch pixels into single column) $x_i$ $4\times1$'lik bir vektör olur. Bu durumda:

- $W$'nin satır sayısı sınıf sayısıdır (3), sütun sayısı $x$'in boyutudur (4); yani $W$ $3\times4$'tür.
- Çarpımın ardından sapma (bias) vektörü $b$ eklenir: $f(x_i; W, b) = Wx_i + b$. Çıktı sınıf sayısı kadar satırlı olacağı için $b$ de $3\times1$'dir.

Hoca, matrislerin büyük harfle, vektörlerin küçük harfle gösterildiğini hatırlattı. Slayttaki değerler:

| | $W$ sütun 1 | sütun 2 | sütun 3 | sütun 4 | $b$ | skor |
|---|---|---|---|---|---|---|
| cat | 0,2 | $-0{,}5$ | 0,1 | 2,0 | 1,1 | $-96{,}8$ |
| dog | 1,5 | 1,3 | 2,1 | 0,0 | 3,2 | 437,9 |
| ship | 0 | 0,25 | 0,2 | $-0{,}3$ | $-1{,}2$ | 61,95 |

Giriş vektörü $x_i = [56,\ 231,\ 24,\ 2]^T$'dir. $W$'nin birinci satırıyla $x_i$ çarpılıp $b$'nin birinci elemanı eklenince cat skoru, ikinci satırla dog skoru elde edilir:

$$s_{cat} = 0{,}2\cdot56 + (-0{,}5)\cdot231 + 0{,}1\cdot24 + 2{,}0\cdot2 + 1{,}1 = 11{,}2 - 115{,}5 + 2{,}4 + 4{,}0 + 1{,}1 = -96{,}8$$

$$s_{dog} = 1{,}5\cdot56 + 1{,}3\cdot231 + 2{,}1\cdot24 + 0{,}0\cdot2 + 3{,}2 = 84 + 300{,}3 + 50{,}4 + 0 + 3{,}2 = 437{,}9$$

(ara adımlar eklendi; python ile doğrulandı)

> **Ders sonrası not:** Slayttaki ship skoru 61,95'tir, ama aynı değerlerle $0\cdot56 + 0{,}25\cdot231 + 0{,}2\cdot24 + (-0{,}3)\cdot2 + (-1{,}2) = 57{,}75 + 4{,}8 - 0{,}6 - 1{,}2 = 60{,}75$ çıkar (python ile kontrol edildi). Bu fark derste konuşulmadı; büyük olasılıkla kaynak slayttaki bir yazım hatasıdır. Sonuç değişmez: en büyük skor yine dog'dadır.

Giriş görüntüsü bir kedi olduğu hâlde en büyük skor dog sınıfında çıkmış, en düşük skor ise cat sınıfına verilmiştir. Bu, yapılan hatayı gösterir. Sistemin, doğru sonucu ya da doğruya en yakın sonucu verecek şekilde $W$'yi güncellemesi gerekir.

## 5. Kayıp Fonksiyonu ve SVM Kaybı

### 5.1 On Sınıflı Skor Tablosu

Kayıp fonksiyonunun ve optimizasyonun nasıl yapıldığını göstermek için örnek yeniden 10 sınıfa döner (ekrandan, 00:20:00). Başlangıçta rastgele atanan bir $W$ ile üç görüntünün (kedi, araba, kurbağa) $Wx_i$ skorları şöyledir:

| sınıf | kedi görüntüsü | araba görüntüsü | kurbağa görüntüsü |
|---|---|---|---|
| airplane | $-3{,}45$ | $-0{,}51$ | 3,42 |
| automobile | $-8{,}87$ | **6,04** | 4,64 |
| bird | 0,09 | 5,31 | 2,65 |
| cat | **2,9** | $-4{,}22$ | 5,1 |
| deer | 4,48 | $-4{,}19$ | 2,64 |
| dog | 8,02 | 3,58 | 5,55 |
| frog | 3,78 | 4,49 | **$-4{,}34$** |
| horse | 1,06 | $-4{,}37$ | $-1{,}5$ |
| ship | $-0{,}36$ | $-2{,}09$ | $-4{,}79$ |
| truck | $-0{,}72$ | $-2{,}93$ | 6,14 |

Kalın değerler doğru sınıfın skorudur. Kedi görüntüsü için hedef, doğru sınıfın skorunu en büyük yapmak ve diğer sınıflar için yapılan hatayı azaltmaktır; ama en büyük skor dog'dadır. Araba görüntüsünde en büyük skor automobile'dadır, yani doğru sonuç yakalanmıştır. Kurbağa görüntüsünde doğru sınıfın skoru $-4{,}34$'tür, en büyük skor ise truck'tadır. Sonuçta üç görüntüden yalnız biri doğru sınıflandırılmıştır.

> **Ders sonrası not:** Altyazıda kurbağanın doğru sınıf skoru "eksi 4,24" diye geçiyor; slaytta $-4{,}34$ yazıyor.

Slayttaki yapılacaklar listesi iki maddedir: (1) eğitim verisi üzerindeki skorlardan ne kadar memnuniyetsiz olduğumuzu ölçen (quantifies our unhappiness) bir kayıp fonksiyonu tanımlamak; (2) bu kayıp fonksiyonunu minimize eden parametreleri verimli biçimde bulmanın bir yolunu bulmak, yani optimizasyon.

### 5.2 SVM Kaybının Tanımı

Bir örnek $(x_i, y_i)$ verilsin; $x_i$ görüntü, $y_i$ tam sayı olarak sınıf etiketidir. Skor vektörü kısaca $s = f(x_i, W)$ diye yazılır. Farklı kayıp fonksiyonları kullanılabilir; slaytta SVM kaybı gösterilmiştir (ekrandan, 00:25:00):

$$L_i = \sum_{j \neq y_i} \max(0,\ s_j - s_{y_i} + 1)$$

Hoca formülü adım adım okudu: $y_i$ doğru (çıktı) sınıfıdır. Ondan farklı her $j$ sınıfı için, $j$ sınıfına üretilen skor ile doğru sınıfın skoru arasındaki fark alınır, buna 1 eklenir, sonuç 0 ile karşılaştırılıp büyük olan alınır. Her sınıf için bulunan değerler üst üste toplanır. Bu, yalnız tek bir giriş görüntüsünün kaybıdır.

> **Hocanın vurgusu:** Formüldeki maksimum seçme işlemine ve $+1$ terimine dikkat edin; toplama doğru sınıf girmez.

### 5.3 Üç Örnek Üzerinde Hesap

Slaytta üç eğitim örneği ve üç sınıf (cat, car, frog) vardır; skorlar şöyledir (ekrandan, 00:25:00):

| sınıf | kedi görüntüsü | araba görüntüsü | kurbağa görüntüsü |
|---|---|---|---|
| cat | **3,2** | 1,3 | 2,2 |
| car | 5,1 | **4,9** | 2,5 |
| frog | $-1{,}7$ | 2,0 | **$-3{,}1$** |

**Kedi görüntüsü.** Doğru sınıf cat'tir, skoru 3,2. $j$ cat'i almaz, car ve frog için hesap yapılır:

$$L_1 = \max(0,\ 5{,}1 - 3{,}2 + 1) + \max(0,\ -1{,}7 - 3{,}2 + 1) = \max(0,\ 2{,}9) + \max(0,\ -3{,}9) = 2{,}9 + 0 = 2{,}9$$

Car için fark artı bir 2,9 olur; 0 ile karşılaştırılınca 2,9 büyüktür, toplama girer. Frog için sonuç $-3{,}9$'dur; maksimum seçildiği için 0 gelir. Bu görüntünün kaybı 2,9'dur.

**Araba görüntüsü.** Hoca bu örneğe özellikle dikkat çekti: doğru sınıf (car) en büyük skoru almıştır, bu durumda kaybın sıfır çıkması gerekir ve formül bunu sağlar.

$$L_2 = \max(0,\ 1{,}3 - 4{,}9 + 1) + \max(0,\ 2{,}0 - 4{,}9 + 1) = \max(0,\ -2{,}6) + \max(0,\ -1{,}9) = 0$$

(ara adımlar eklendi) Doğru sınıf zaten en büyük skora sahip olduğu için farklar negatif çıkar; $+1$ eklense bile negatif kalır ve kayıp 0 olur.

**Kurbağa görüntüsü.** Doğru sınıfın skoru $-3{,}1$'dir. Slaytta hesap şöyle yazılmıştır (ekrandan, 00:30:00):

$$\max(0,\ 2{,}2 - (-3{,}1) + 1) + \max(0,\ 2{,}5 - (-3{,}1) + 1) = \max(0,\ 5{,}3) + \max(0,\ 5{,}6) = 5{,}3 + 5{,}6 = 10{,}9$$

Hoca burada öğrencilere "bir işlem hatası yok mu, kontrol edin" diye sordu ve kendisinin de o gün fark ettiğini söyleyerek iki terimde de $+1$'in eksik kaldığını, sonucun 12,9 olması gerektiğini belirtti.

$$L_3 = \max(0,\ 2{,}2 + 3{,}1 + 1) + \max(0,\ 2{,}5 + 3{,}1 + 1) = 6{,}3 + 6{,}6 = 12{,}9$$

(python ile doğrulandı)

### 5.4 Tüm Eğitim Verisinin Kaybı

Tüm eğitim kümesinin kaybı, örnek kayıplarının ortalamasıdır ("full training loss is the mean over all examples"):

$$L = \frac{1}{N}\sum_{i=1}^{N} L_i$$

Burada $N$ eğitim örneği sayısıdır. Slayt bu örnekte ortalama kaybı 4,6 olarak verir.

> **Ders sonrası not:** Slayttaki 4,6, hatalı 10,9 değeriyle hesaplanmıştır: $(2{,}9 + 0 + 10{,}9)/3 = 4{,}6$. Hocanın düzelttiği 12,9 ile ortalama $(2{,}9 + 0 + 12{,}9)/3 \approx 5{,}27$ olur (python ile kontrol edildi).

### 5.5 Vektörel Python Uygulaması

Hoca slayttaki Python uygulamasını çok pratik bulduğunu söyledi. Fonksiyon girdi olarak $x$ vektörünü, $y$ etiketini ve $W$ matrisini alır; önce $W$ ile $x$'in iç çarpımıyla skorları hesaplar. Sonra "skor eksi doğru sınıfın skoru artı bir" işlemini 0 ile karşılaştırıp maksimumu, bir döngü yazmadan skor vektörünün bütün bileşenleri için birden alır. Formül doğru sınıf dışındaki sınıflar üzerinden toplandığı için, ardından yalnız doğru sınıfın ($y$) gözü sıfırlanır: o sınıf için de değer hesaplanmıştır ama yerine 0 yazılarak toplamın dışında bırakılır. Son olarak değerler toplanır.

<!-- BELİRSİZ: SVM kaybının Python kodunun bulunduğu slaytın karesi yok; kodun anlatımı altyazıdan alındı, satırlar birebir aktarılmadı. -->

## 6. Optimizasyon: Gradyan ve SGD Türevleri

Böylece bir eğitim örneği için kaybın ve eğitim veri seti için ortalama kaybın nasıl hesaplandığı görülmüş olur. Sonraki adım bu kaybı minimize etmektir. Kayıp $L(W)$ $W$'ye bağlıdır; $W$ burada değişkendir. Kaybı minimize etmek için $W$'ye göre türevi alınır ve stokastik gradyan inişi (stochastic gradient descent, SGD) ile hata en uygun yoldan azaltılarak $W$ matrisi elde edilir.

Hoca slaytlara bu konuyla ilgili eklemeler yaptığını, başka derslerde de anlatıldığı için bunları öğrencilerin kendilerinin okumasını istediğini söyledi. Slaytlarda SGD'ye sonradan yapılan iyileştirmeler özetlenmiştir: momentum ekleme, Adagrad ve son zamanlarda yaygın kullanılan Adam (Adaptive Moment Estimation) optimizasyonu; hepsi Python kodlarıyla birlikte verilmiştir.

<!-- BELİRSİZ: SGD, momentum, Adagrad ve Adam slaytlarının karesi yok; derste ayrıntısı anlatılmadı. -->

> **Ek bilgi (derste anlatılmadı):** SGD her adımda ağırlıkları $W \leftarrow W - \eta \nabla_W L$ ile günceller; $\eta$ öğrenme oranıdır. Momentum, önceki adımların yönünü bir hız terimiyle biriktirerek salınımı azaltır. Adagrad her parametrenin öğrenme oranını geçmiş gradyan karelerinin toplamına göre küçültür. Adam, momentum ile gradyan karelerinin hareketli ortalamasını birlikte kullanır.

## 7. Eğitim Hatasının Ötesi: Aşırı Öğrenme

"Beyond Training Error" slaytında iki grafik vardır (ekrandan, 00:35:00). Soldaki eğitim kaybı (train loss) grafiğinde mavi noktalar her iterasyondaki kaybı, yatay eksen iterasyonları gösterir; beklenen, kaybın yavaş yavaş düşmesidir. Sağdaki doğruluk (accuracy) grafiğinde mavi eğri eğitim verisinin doğruluğudur ve epoch arttıkça yaklaşık 0,5'ten 0,75'e kadar yükselir; turuncu doğrulama (validation) eğrisi ise 0,5 ile 0,55 arasında kalır, büyük bir artış göstermez. Slayttaki notlar: daha iyi optimizasyon algoritmaları eğitim kaybını azaltmaya yardım eder; ama asıl önemsenen, yeni veri üzerindeki hatadır; aradaki açıklık (gap) nasıl azaltılır?

Hoca amacın eğitim ile doğrulama ya da test verisi arasındaki bu uçurumu azaltmak, ikisini birbirine yaklaştırmak olduğunu söyledi. Açıklığın büyümesi bir sorundur ve bir aşırı öğrenme (overfitting) problemi olabilir. Bunun üstesinden gelmenin bir yolu eğitim verisini artırmaktır; dersin kalan bölümünde anlatılan kavramlar (kayıp fonksiyonuna düzenlileştirme terimi eklemek, dropout, veri artırma) da bu açıklığı kapatmak içindir.

## 8. Düzenlileştirme Terimi: L1, L2 ve Elastic Net

Kayıp fonksiyonunun sonuna düzenlileştirme terimi (regularization term) denen yeni bir terim eklenerek aşırı öğrenme probleminin üstesinden gelmek mümkündür. Slayttaki ifadenin ilk kısmı az önceki SVM kaybıdır; başına yalnız $i = 1$'den $N$'ye ortalama ifadesi eklenmiştir. İkinci kısım düzenlileştirme terimidir:

$$L(W) = \frac{1}{N}\sum_{i=1}^{N}\sum_{j\neq y_i}\max\left(0,\ f(x_i; W)_j - f(x_i; W)_{y_i} + 1\right) + \lambda R(W)$$

Hoca ilk kısımda matris çarpımının ve gerçek sınıfla farkın, artı 1 ile birlikte yer aldığını gösterdi. Yaygın kullanılan düzenlileştiriciler:

- **L2 düzenlileştirme:** $W$ matrisinin (ağırlıkları tutan matrisin) elemanlarının kareleri toplanıp eklenir: $R(W) = \sum_k\sum_l W_{k,l}^2$.
- **L1 düzenlileştirme:** $W$'nin bütün değerlerinin mutlak değerleri toplanır: $R(W) = \sum_k\sum_l |W_{k,l}|$.
- **Elastic net (L1 + L2):** ikisi birlikte kullanılır; L2 teriminin başına bir $\beta$ katsayısı konur: $R(W) = \sum_k\sum_l \beta W_{k,l}^2 + |W_{k,l}|$.

Hoca bunu uzaklık hesaplarıyla ilişkilendirdi: L1 ve L2 uzaklıklarında olduğu gibi, Öklid uzaklığında karelerin alınması, diğerinde mutlak değerlerin toplanması vardır. Slaytta bunlar yaygın kullanılan biçimler (in common use) olarak sıralanmış ve elastic net'in daha başarılı sonuçlar verdiği belirtilmiştir.

<!-- BELİRSİZ: Düzenlileştirme slaytının karesi yok; formüller altyazıdaki anlatımdan ve CS231n'deki standart gösterimden kuruldu. "Elastic net daha başarılı" ifadesi altyazıdan alındı. -->

## 9. Dropout

### 9.1 Fikir

Kayıp fonksiyonuna düzenlileştirme terimi eklemek, aşırı öğrenmeyi engellemek, daha hızlı yakınsamak ve eğitim ile doğrulama arasındaki açıklığı kapatmak için kullanılan yollardan biridir. Bir diğeri dropout'tur (ekrandan, 00:40:00).

Slayttaki ifade: her ileri geçişte bazı nöronlar rastgele sıfırlanır; atılma olasılığı bir hiperparametredir ve 0,5 yaygındır. Soldaki şekilde tam bağlı katmanlardan (ya da gizli katmanlardan) oluşan, tek çıkışlı bir ağ vardır; her gizli katmanda dört düğüm bulunur. Sağdaki şekilde içine çarpı atılmış düğümler atılan (drop edilen) düğümlerdir: birinci katmandaki dört düğümden ikisi, sonraki katmanda da iki düğüm dışarıda bırakılmıştır. Hangi düğümlerin dışarıda bırakılacağı rastgele belirlenir. Kaynak olarak Srivastava ve arkadaşlarının "Dropout: A simple way to prevent neural networks from overfitting" (JMLR 2014) makalesi verilmiştir.

### 9.2 Eğitimde Dropout Kodu

Hoca bu kodların optimum kod yazma açısından incelenmesinin çok faydalı olduğunu söyledi. Slayttaki üç katmanlı ağ örneği (ekrandan, 01:00:00):

```python
p = 0.5  # probability of keeping a unit active. higher = less dropout

def train_step(X):
  """ X contains the data """

  # forward pass for example 3-layer neural network
  H1 = np.maximum(0, np.dot(W1, X) + b1)
  U1 = np.random.rand(*H1.shape) < p  # first dropout mask
  H1 *= U1  # drop!
  H2 = np.maximum(0, np.dot(W2, H1) + b2)
  U2 = np.random.rand(*H2.shape) < p  # second dropout mask
  H2 *= U2  # drop!
  out = np.dot(W3, H2) + b3

  # backward pass: compute gradients... (not shown)
  # perform parameter update... (not shown)
```

İlk satırda $W_1$ ile $X$ çarpılıp $b_1$ eklenir ve ReLU (sıfırla maksimum) uygulanır. Sonra rastgele sayı üreticisiyle $H_1$ boyutunda bir $U_1$ maskesi hazırlanır: üretilen değer $p$'den küçükse 1, değilse 0 olur. Bu maske $H_1$ ile çarpılarak atma işlemi tek satırda yapılır. Aynı işlem ikinci katmanda $U_2$ ile tekrarlanır. Hoca, maskenin işlemden önce uygulanacağını düşündüğünü, ama kodda $W$ ile çarpım ve maksimum seçme işleminden sonra elde edilen vektöre uygulandığını ilginç bulduğunu söyledi. Kodda $H_1$ büyük harfle yazılmış olsa da bir vektördür.

> **Ders sonrası not:** Kodda `p` bir birimi aktif tutma olasılığıdır (slayttaki yorum: "probability of keeping a unit active"); atılma olasılığı $1-p$'dir. $p = 0{,}5$ olduğunda ikisi aynıdır.

### 9.3 Dropout Neden İşe Yarar

Slaytta dropout'a bir anlam yükleniyor: her düğüm görüntü üzerinde bazı özellikleri öğrenir; örneğin bir düğüm kulağı olup olmadığını, biri kuyruğu, biri kürkü öğrenir. Bunlardan bazıları kapatılınca ağ belirli özelliklere bağımlı kalmaz; kediyi ya da başka bir hayvanı tanımak için hangi özelliklerin daha önemli olduğuna bakarak skor üretir. Hoca dropout'un denemeye değer olduğunu ve gerçekten başarıyı artırdığını söyledi.

Atma oranı da öğrenilmesi (ayarlanması) gereken bir parametredir: düğümlerin yüzde ellisi atılacaksa bunun farklı kombinasyonları vardır ve en iyisi veri üzerinde denenerek aranmalıdır; bu yüzden sisteme bir model parametresi olarak eklenir.

### 9.4 Test Sırasında Dropout

Eğitimde yapılan dropout test aşamasında dışarıda bırakılır. Slayttaki test fonksiyonu (ekrandan, 01:05:00):

```python
def predict(X):
  # ensembled forward pass
  H1 = np.maximum(0, np.dot(W1, X) + b1) * p  # NOTE: scale the activations
  H2 = np.maximum(0, np.dot(W2, H1) + b2) * p  # NOTE: scale the activations
  out = np.dot(W3, H2) + b3
```

Slayttaki açıklama: test sırasında bütün nöronlar her zaman aktiftir; bu yüzden aktivasyonlar, her nöronun test çıktısı eğitim sırasındaki beklenen çıktısına eşit olacak şekilde ölçeklenmelidir. Eğitimdeki maske satırları buradan çıkarılmış, $p$ yalnız bir ölçek katsayısı olarak kullanılmıştır. Özet slaytında (ekrandan, 01:10:00) eğitim fonksiyonundaki maske satırları "drop in forward pass", test fonksiyonundaki `* p` kısmı "scale at test time" diye işaretlenmiştir. Aynı slaytın başlığında bu yazımın "vanilla dropout" olduğu ve önerilen uygulama olmadığı notu da vardır.

**Soru:** Testte hangi düğümlerin silineceği nasıl belirlenir, bunun bir karşılığı olmalı değil mi? **Cevap:** Testte düğüm silinmez, bütün düğümler kullanılır. Eğitimdeki silme oranının karşılığı $p$ parametresiyle sağlanır: tam bağlı katmanın çıktısı üretilirken bütün çıktılar $p$ ile ölçeklenir.

Hoca bunun düzenlileştirme terimi eklemeye benzediğini, ikisinin de aynı amaçla yapıldığını söyledi. Dropout'un eğitimde kullanılıp testte kullanılmamasının açıklaması da, eğitimdeki amacın ağın ezberlemesinin önüne geçmek olmasıdır.

> **Ek bilgi (derste anlatılmadı):** Eğitimde bir nöron $p$ olasılıkla aktif kaldığından beklenen çıktısı $p\cdot x$'tir; testte $x$ ile çarpmak yerine $p\cdot x$ kullanılarak bu beklenti korunur. Uygulamada yaygın olan "inverted dropout"ta ölçekleme eğitim sırasında maskeyi $p$'ye bölerek yapılır, test kodu değişmeden kalır.

## 10. Veri Artırma

Düzenlileştirme için üçüncü yöntem veri artırmadır (data augmentation). Önce kayıp fonksiyonuna terim eklendi, sonra dropout ile bazı düğümler kapatıldı; üçüncü olarak eğitim verisi çoğaltılır. Derin öğrenmede modellerin iyi öğrenebilmesi için çok fazla örnek gerekir. Bunu sağlamanın bir yolu, eldeki etiketli veriyi eğip bükerek, gürültü ekleyerek çoğaltmaktır. Derste sayılan yöntemler:

- Görüntüyü dönüştürmek: ayna görüntüsü, yani yatay çevirme (horizontal flip).
- Rastgele kırpma ve ölçekleme (random crops and scales): ölçek farklılıkları ve görüntünün farklı parçalarının sisteme verilmesi.
- Renk üzerinde değişik oynamalar.
- Dersin ilk haftalarında görülen afin dönüşümler: öteleme (translation), döndürme (rotation), ölçekleme (scaling), germe (stretching), kesme (shearing).
- Lens bozulması (lens distortion).
- Görüntüye piksel bazında gürültü ya da başka bir görüntü ekleyerek onu bozmak.

<!-- BELİRSİZ: Veri artırma slaytlarının karesi yok; liste altyazıdan alındı. -->

## 11. CNN ile Transfer Öğrenme

Artık hemen her çerçevenin (framework) hazır eğitilmiş modelleri vardır. Bu modeller önceden eğitilmiş (pretrained) model olarak kullanılabilir: sıfırdan başlamak yerine modelin öğrendiği parametrelerden başlanır, böylece eldeki veriyle daha hızlı yakınsanır. Konvolüsyonel ağları eğitmek için çok veri gerekir; az veri varsa önceden eğitilmiş ağlarla bu az örnekle de bir model geliştirmek mümkündür.

Slayttaki model ImageNet üzerinde eğitilmiştir (ekrandan, 01:15:00). Aşağıdan yukarıya katmanlar:

```text
Image
Conv-64, Conv-64, MaxPool
Conv-128, Conv-128, MaxPool
Conv-256, Conv-256, MaxPool
Conv-512, Conv-512, MaxPool
Conv-512, Conv-512, MaxPool
FC-4096, FC-4096, FC-1000
```

Yani iki konvolüsyon ve bir max pooling'den oluşan bloklar tekrarlanır, en üstte iki tam bağlı katman ve bir çıkış katmanı vardır. ImageNet'te 1000 kategori olduğu için çıkış katmanı 1000 çıktı üretir.

- **Küçük veri seti (C sınıf):** Çıkış katmanında yalnız C çıktı olacaktır. Bu yüzden yalnız son katman (FC-C) yeniden başlatılıp eğitilir ("reinitialize this and train"), geri kalan bütün katmanlar dondurulur ("freeze these"). Sınıf sayısına göre çıkış katmanı çerçevede güncellenir.
- **Daha büyük veri seti:** Tam bağlı katmanları içine alan üst bölüm yeni veri setiyle eğitilebilir. Öznitelikleri oluşturan alttaki CNN katmanları yalnız dondurulur. Yine sınıf sayısı ona göre düzenlenmelidir.

<!-- BELİRSİZ: "Daha büyük veri seti" durumunun slayt karesi yok; dondurulan ve eğitilen katman aralığı altyazıdan alındı. -->

Slayttaki kaynaklar: Donahue ve arkadaşları, "DeCAF: A Deep Convolutional Activation Feature for Generic Visual Recognition" (ICML 2014) ve Razavian ve arkadaşları, "CNN Features Off-the-Shelf: An Astounding Baseline for Recognition" (CVPR Workshops 2014).

## 12. AlexNet Üzerinden Boyut Hesapları ve Tekrar Edilecek Konular

Hoca, ilk mimari örneklerden AlexNet'in art arda kullandığı konvolüsyon ve tam bağlı katmanları gösteren slayta döndü (ekrandan, 01:20:00). Slayttaki akış:

| katman | işlem | çıktı |
|---|---|---|
| giriş | | $227\times227\times3$ |
| conv | $11\times11$, $s=4$, $P=0$ | $55\times55\times96$ |
| max pool | $3\times3$, $s=2$ | $27\times27\times96$ |
| conv | $5\times5$, $S=1$, $P=2$ | $27\times27\times256$ |
| max pool | $3\times3$, $s=2$ | $13\times13\times256$ |
| conv | $3\times3$, $S=1$, $P=1$ | $13\times13\times384$ |
| conv | $3\times3$, $S=1$, $P=1$ | $13\times13\times384$ |
| conv | $3\times3$, $S=1$, $P=1$ | $13\times13\times256$ |
| max pool | $3\times3$, $s=2$ | $6\times6\times256$ |

Önceki derste filtre sayısı, filtre boyutu ve formüle göre çıktı boyutunun nasıl hesaplandığı anlatılmıştı. Hoca bunların artık gözü kapalı yapılabilmesi gerektiğini söyledi.

> **Hocanın vurgusu:** Tekrar edilmesi gereken pratik hesaplar: verilen giriş görüntüsünden belirli bir çıktı elde etmek için hangi boyutta filtre gerektiği; verilen filtre ve girişten çıkış görüntüsünün boyutu; bir konvolüsyon katmanındaki eğitilebilir parametre sayısı; büyük filtre ($7\times7$, $9\times9$, $11\times11$) kullanmak ile art arda küçük ($3\times3$) filtreler kullanmak arasındaki fark; bir konvolüsyon filtresinin katsayıları verildiğinde basit bir görüntü üzerinde üreteceği çıktı; tam bağlı katmanın ürettiği skorların softmax çıkışında olasılığa (yüzdeye) nasıl dönüştürüldüğünün sayısal hesabı. Derin öğrenmenin yanında dersin başındaki geleneksel bilgisayarla görme konuları da (histogram işleme, kontrast iyileştirme, kenar bulma vb.) tekrar edilmelidir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $W = \begin{bmatrix} 0{,}2 & -0{,}5 & 0{,}1 & 2{,}0 \\ 1{,}5 & 1{,}3 & 2{,}1 & 0{,}0 \\ 0 & 0{,}25 & 0{,}2 & -0{,}3 \end{bmatrix}$, $x = [56,\ 231,\ 24,\ 2]^T$, $b = [1{,}1;\ 3{,}2;\ -1{,}2]^T$ ile cat, dog ve ship skorlarını hesaplayın. Görüntü bir kedi ise sınıflandırma doğru mudur?

> **Çözüm (derste verildi; python ile doğrulandı):** $s = Wx + b$: cat $-96{,}8$, dog $437{,}9$, ship $60{,}75$ (slaytta 61,95 yazıyor; hesap 60,75 verir). En büyük skor dog'dadır, kedi en düşük skoru almıştır; sınıflandırma yanlıştır ve $W$ güncellenmelidir.

**Soru 2** (ekrandan, 00:25:00): Skorlar kedi görüntüsü için (cat 3,2; car 5,1; frog $-1{,}7$), araba görüntüsü için (1,3; 4,9; 2,0) ve kurbağa görüntüsü için (2,2; 2,5; $-3{,}1$) olsun. Her örneğin SVM kaybını ve ortalama kaybı bulun.

> **Çözüm (derste verildi; python ile doğrulandı):** $L_1 = \max(0, 2{,}9) + \max(0, -3{,}9) = 2{,}9$; $L_2 = \max(0, -2{,}6) + \max(0, -1{,}9) = 0$; $L_3 = \max(0, 6{,}3) + \max(0, 6{,}6) = 12{,}9$. Ortalama $(2{,}9 + 0 + 12{,}9)/3 \approx 5{,}27$.

**Soru 3** (ekrandan, 00:30:00 ve derste sözlü, 00:29:14): Slayttaki kurbağa hesabı $\max(0, 5{,}3) + \max(0, 5{,}6) = 10{,}9$ olarak verilmiştir. Bu hesapta bir işlem hatası var mı?

> **Çözüm (derste verildi):** Evet. İki terimde de $+1$ unutulmuştur: $2{,}2 - (-3{,}1) + 1 = 6{,}3$ ve $2{,}5 - (-3{,}1) + 1 = 6{,}6$; kayıp $12{,}9$ olmalıdır. Bu yüzden slayttaki ortalama kayıp (4,6) da hatalıdır.

**Soru 4** (derste sözlü, 01:17:55; ekrandan, 01:20:00): Böyle bir girdi ve böyle bir filtre verildiğinde çıkış görüntüsü hangi boyutta olur? AlexNet slaytındaki katmanlara uygulayın.

> **Çözüm (derste verilmedi; python ile doğrulandı):** Çıktı $= (N - F + 2P)/S + 1$. Conv1: $(227 - 11 + 0)/4 + 1 = 55 \Rightarrow 55\times55\times96$ (derinlik filtre sayısıdır). Pool1: $(55 - 3)/2 + 1 = 27$. Conv2: $(27 - 5 + 4)/1 + 1 = 27 \Rightarrow 27\times27\times256$. Pool2: $(27 - 3)/2 + 1 = 13$. $3\times3$, $P=1$, $S=1$ konvolüsyonlar boyutu korur ($13$). Son pool: $(13 - 3)/2 + 1 = 6 \Rightarrow 6\times6\times256$. Sonuçlar slayttaki değerlerle aynıdır.

## Dersin Toparlaması

Bu derste bir sinir ağının nasıl eğitildiği baştan sona izlendi. Skorlar doğrusal bir fonksiyonla ($Wx + b$) üretilir; SVM kaybı, doğru sınıfın skorunun diğer sınıflardan en az 1 marjla büyük olmasını isteyerek bu skorlardan ne kadar memnuniyetsiz olduğumuzu ölçer ve tüm veri için örnek kayıplarının ortalaması alınır. Kayıp $W$'ye göre türevlenip SGD ve türevleri (momentum, Adagrad, Adam) ile minimize edilir. Slayttaki kurbağa örneğinde $+1$'lerin unutulduğu bir hesap hatası derste düzeltildi.

Eğitim kaybının düşmesi tek başına yeterli değildir; yeni veri üzerindeki başarı önemlidir. Eğitim ile doğrulama arasındaki açıklığı kapatmak için üç düzenlileştirme yolu görüldü: kayıp fonksiyonuna L1, L2 ya da elastic net terimi eklemek; eğitimde rastgele nöronları kapatan ve testte aktivasyonları ölçekleyen dropout; çevirme, kırpma, renk ve afin dönüşümlerle veri artırma. Az veri olduğunda ImageNet üzerinde önceden eğitilmiş bir ağın son katmanı ya da tam bağlı katmanları yeniden eğitilerek transfer öğrenme yapılır. Ders, AlexNet üzerinden konvolüsyon boyut hesaplarının tekrarıyla kapandı; hoca sonraki derslerde iki derin öğrenme uygulamasından büyük olasılıkla U-Net (altyazıda "unit") ve YOLO mimarilerinin konuşulabileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
