# Ders 5 Genişletilmiş Notu: Kayıp Fonksiyonu, Optimizasyon, Düzenlileştirme ve Tespit/Bölütleme Kavramları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin çerçevesi ve kaynağı
- 2. Yapay sinir ağlarında eğitim döngüsü
- 3. Doğrusal sınıflandırıcı ve skor fonksiyonu
- 4. Kayıp fonksiyonu: çok sınıflı SVM (hinge) kaybı
- 5. Optimizasyon: SGD, momentum, AdaGrad, Adam
- 6. Eğitim hatasının ötesi: aşırı öğrenme
- 7. Düzenlileştirme terimi
- 8. Dropout
- 9. Veri artırma
- 10. Transfer öğrenme
- 11. AlexNet'te boyut ve parametre hesabı
- 12. Bilgisayarla görmede görevler
- 13. Anlamsal bölütleme ve ağ içinde yukarı örnekleme
- 14. Sınıflandırma + konumlandırma ve nesne tespiti
- 15. Ders sonu soru-cevaplar

## 1. Dersin çerçevesi ve kaynağı

Bu derste önceki haftada başlanan evrişimli sinir ağları (CNN) konusunun devamı olarak derin öğrenmede optimizasyon, düzenlileştirme, dropout, veri artırma ve transfer öğrenme işlendi; ardından nesne tespiti ve bölütleme kavramlarına genel bir giriş yapıldı. Hoca, derin öğrenme bölümünün Stanford Üniversitesi'nin CS231n "Convolutional Neural Networks for Visual Recognition" dersinin herkese açık materyalleri üzerinden hazırlandığını belirtti. Bu ders Fei-Fei Li tarafından verilir; Andrej Karpathy ve Justin Johnson gibi doktora öğrencilerinden oluşan kalabalık bir ekip içerik hazırlar. Slaytlardaki şekil ve örnekler bu kaynaktan alınmıştır.

> **Hocanın vurgusu:** Derin öğrenme tarafında bir modelin evrişim katmanlarına göre çıkış boyutlarının ve parametre sayısının elle hesaplanabilmesi önemlidir. Klasik tarafta da küçük görüntüler üzerinde konvolüsyon, yoğunluk dönüşümü, histogram eşitleme ve morfolojik işlemler (örneğin küçük bir görüntü matrisi ve yapı elemanıyla aşındırma/genişletme) kağıt üzerinde hesaplanabilmelidir.

## 2. Yapay sinir ağlarında eğitim döngüsü

Yapay sinir ağlarında eğitim bir çevrim olarak işler. Etiketli verinin bir grubu, yani bir batch, modele girdi olarak verilir. Model bu batch için tahminler (predictions) üretir. Elimizde verinin gerçek sınıf etiketleri (target values) olduğu için tahmin ile gerçek değer arasındaki fark alınarak bir hata hesaplanır. Bu hata geri yayılım (backpropagation) ile ağa geri gönderilir ve ağın parametreleri, yani ağırlıkları güncellenir. Güncellemeden sonra döngü başa döner: model yeniden tahmin üretir, hata yeniden hesaplanır, ağırlıklar yeniden güncellenir. Bu iterasyonlarla en uygun modele ulaşılması hedeflenir.

Bu süreç bir optimizasyon problemidir. Bir amaç fonksiyonu (objective function) tanımlanmışsa maksimize, bir maliyet fonksiyonu (cost function) tanımlanmışsa minimize edilir. Hata söz konusu olduğunda hata minimize edilir. Hatanın türü önemlidir; farklı hata hesaplama yolları kayıp fonksiyonu (loss function) içinde tanımlanır. Ardından gradyan iniş (gradient descent) gibi bir algoritma kullanılarak kaybı azaltacak yönde parametreler güncellenir. Stokastik gradyan iniş, momentum ve adaptif gradyan gibi farklı algoritmalar vardır.

Hoca, bir matematiksel modelin minimumunu bulmak için türevin alınıp sıfıra eşitlendiğini hatırlattı. Türev tabanlı arama zaman zaman yerel minimumlara (local minimum) takılabilir. Bu yüzden bu tür algoritmalar farklı başlangıç koşullarıyla birden çok kez çalıştırılarak yerel minimum yerine küresel minimum (global minimum) bulunmaya çalışılır. SGD'yi daha önce çalışmamış olanlara anlatım videolarını incelemelerini önerdi.

## 3. Doğrusal sınıflandırıcı ve skor fonksiyonu

### 3.1 Skor fonksiyonu $f(x, W) = Wx$

Başlangıç noktası, hiçbir evrişim işlemi olmadan girdi görüntüsünü doğrudan sınıf skorlarına dönüştüren en basit sınıflandırıcıdır (ekrandan, 00:25:00). CIFAR-10 veri setinden alınan bir görüntü $32 \times 32 \times 3$ boyutludur: 32'ye 32 piksel ve üç renk kanalı (RGB), her kanal 1 bayt. Görüntü düzleştirilerek (flatten) tek bir sütun vektörüne yerleştirilir:

$$32 \cdot 32 \cdot 3 = 3072$$

Yani $x$, 3072 satır ve bir sütundan oluşan bir vektördür; her renk kanalından gelen 0-255 aralığındaki değerler arka arkaya dizilir. Slaytta bu "array of numbers 0...1" olarak gösterilir ve çıktı "10 numbers, indicating class scores" diye tanımlanır.

$W$ ağırlık matrisinin boyutu şöyle belirlenir:

- Satır sayısı sınıf sayısı kadardır. CIFAR-10'da 10 sınıf olduğu için 10 satır.
- Sütun sayısı, çarpılacağı $x$ vektörünün uzunluğu kadardır: 3072.

Dolayısıyla $W$ $10 \times 3072$ boyutundadır ve $Wx$ çarpımı $10 \times 1$ boyutunda bir skor vektörü verir. Her satır bir sınıfın skorudur; en büyük skoru alan sınıf, modelin tahminidir. $W$'nin içindeki değerler modelin öğreneceği parametrelerdir. Hoca, matematikte büyük ve kalın harflerin matrisi, küçük harflerin vektörü gösterdiğini hatırlattı. Tüm renk kanallarını tek vektöre koyup doğrudan bir ağırlık matrisiyle çarpmanın pratikte çok kullanılan bir biçim olmadığını, yalnız kavramı anlatmak için seçildiğini de belirtti.

### 3.2 Küçük sayısal örnek: 4 pikselli görüntü, 3 sınıf

Gerçek boyutlar ekranda işlem yapmak için çok büyük olduğundan örnek küçültülür (ekrandan, 00:30:00). Görüntü 4 pikselli gri seviyeli bir görüntü gibi düşünülür ve $x_i$ 4 satırlık vektöre dönüştürülür. Sınıf sayısı cat, dog ve ship olmak üzere 3'e indirilir. Böylece $W$ $3 \times 4$ olur. Ayrıca bir sapma (bias) vektörü $b$ eklenir; hoca, yapay sinir ağlarıyla yapılan bütün çözümlerde böyle bir sapma değerinin eklendiğini belirtti.

$$W = \begin{bmatrix}0.2 & -0.5 & 0.1 & 2.0\\ 1.5 & 1.3 & 2.1 & 0.0\\ 0 & 0.25 & 0.2 & -0.3\end{bmatrix},\quad x_i = \begin{bmatrix}56\\231\\24\\2\end{bmatrix},\quad b = \begin{bmatrix}1.1\\3.2\\-1.2\end{bmatrix}$$

Skor $f(x_i; W, b) = W x_i + b$ ile satır satır hesaplanır: $W$'nin birinci satırı $x_i$ ile çarpılıp $b$'nin birinci elemanı eklenince cat skoru, ikinci satırla dog skoru, üçüncü satırla ship skoru bulunur.

- Cat: $0.2\cdot56 + (-0.5)\cdot231 + 0.1\cdot24 + 2.0\cdot2 + 1.1 = 11.2 - 115.5 + 2.4 + 4 + 1.1 = -96.8$ (ara adım eklendi).
- Dog: $1.5\cdot56 + 1.3\cdot231 + 2.1\cdot24 + 0\cdot2 + 3.2 = 84 + 300.3 + 50.4 + 3.2 = 437.9$ (ara adım eklendi).
- Ship: slaytta $61.95$.

Girdi bir kedi görüntüsü olduğu halde en büyük skor dog sınıfında, en küçük skor cat sınıfındadır. Demek ki seçilen başlangıç ağırlık matrisi iyi çalışmıyor ve çok büyük bir kayıpla sonuç üretiyor. Bu yüzden $W$'nin içindeki parametreler, üretilen kayıpla orantılı olarak güncellenmelidir.

> **Ders sonrası not:** Slayttaki ship skoru $61.95$ verilen değerlerle tutmuyor: $0\cdot56 + 0.25\cdot231 + 0.2\cdot24 + (-0.3)\cdot2 + (-1.2) = 57.75 + 4.8 - 0.6 - 1.2 = 60.75$ (python ile doğrulandı). Cat ve dog skorları doğrudur. Bu fark derste konuşulmadı.

## 4. Kayıp fonksiyonu: çok sınıflı SVM (hinge) kaybı

### 4.1 CIFAR-10 skor tablosu

Kayıp hesabına geçmeden önce üç eğitim görüntüsü için 10 sınıfın skorları gösterilir (ekrandan, 00:35:00). Slaytın sağ tarafında iki görev yazılıdır: eğitim verisindeki skorlardan ne kadar "mutsuz" olduğumuzu ölçen bir kayıp fonksiyonu tanımlamak ve bu kaybı minimize eden parametreleri verimli biçimde bulmak (optimizasyon).

| Sınıf | Kedi görüntüsü | Araba görüntüsü | Kurbağa görüntüsü |
|---|---|---|---|
| airplane | -3.45 | -0.51 | 3.42 |
| automobile | -8.87 | **6.04** | 4.64 |
| bird | 0.09 | 5.31 | 2.65 |
| cat | **2.9** | -4.22 | 5.1 |
| deer | 4.48 | -4.19 | 2.64 |
| dog | 8.02 | 3.58 | 5.55 |
| frog | 3.78 | 4.49 | **-4.34** |
| horse | 1.06 | -4.37 | -1.5 |
| ship | -0.36 | -2.09 | -4.79 |
| truck | -0.72 | -2.93 | 6.14 |

Kedi görüntüsünde gerçek sınıfın (cat) skoru 2.9'dur, ama en büyük skor 8.02 ile dog sınıfındadır; cat'ten büyük olan bütün skorlar küçültülmelidir. Araba görüntüsünde automobile skoru 6.04 en büyüktür; bu ideal durumdur ve bu sütunun kaybı sıfır olacaktır. Kurbağa görüntüsünde frog skoru $-4.34$'tür; sütundaki büyük değerler 5.1, 5.55 ve en büyüğü truck sınıfının 6.14'üdür. Bu da kaybın çok büyük çıkacağını gösterir.

### 4.2 SVM kaybının tanımı

Bir örnek $(x_i, y_i)$ için $x_i$ görüntü, $y_i$ ise tamsayı sınıf etiketidir (örneğin cat için 1, car için 2). Skor vektörü $s = f(x_i, W)$ ile gösterilir. SVM (hinge) kaybı:

$$L_i = \sum_{j \neq y_i} \max\left(0,\; s_j - s_{y_i} + 1\right)$$

Burada $j$ veri setindeki bütün sınıfları dolaşır (10 sınıf varsa 1'den 10'a). $s_j$ görüntünün $j$ sınıfı için ürettiği tahmin skorudur, $s_{y_i}$ ise gerçek sınıfın skorudur. Toplama gerçek sınıfın satırı katılmaz ($j \neq y_i$). Her diğer sınıf için skor farkına 1 eklenir ve sıfırla karşılaştırılır: sonuç negatifse 0, pozitifse kendisi alınır. Hoca, formüldeki 1'i bir sapma değeri gibi yorumladı.

> **Ek bilgi (derste anlatılmadı):** Formüldeki 1 terimi bir "marj"dır: gerçek sınıfın skorunun diğer sınıfların skorundan en az 1 fazla olması istenir. Gerçek sınıf diğerlerini bu marjla geçiyorsa o sınıf çifti kayba katkı yapmaz.

### 4.3 Adım adım örnek: 3 eğitim örneği, 3 sınıf

Slaytta üç sınıflı küçük bir skor tablosu verilir (ekrandan, 01:00:00):

| Sınıf | Kedi görüntüsü | Araba görüntüsü | Kurbağa görüntüsü |
|---|---|---|---|
| cat | **3.2** | 1.3 | 2.2 |
| car | 5.1 | **4.9** | 2.5 |
| frog | -1.7 | 2.0 | **-3.1** |

**Kedi görüntüsü** ($y_i$ = cat, $s_{y_i} = 3.2$). Cat satırı atlanır.

$$L_1 = \max(0, 5.1 - 3.2 + 1) + \max(0, -1.7 - 3.2 + 1) = \max(0, 2.9) + \max(0, -3.9) = 2.9 + 0 = 2.9$$

Car için fark pozitif (2.9) olduğundan kendisi, frog için negatif ($-3.9$) olduğundan 0 alınır.

**Araba görüntüsü** ($y_i$ = car, $s_{y_i} = 4.9$). Car skoru diğerlerinden büyük olduğu için kaybın 0 çıkması beklenir (ekrandan, 01:05:00).

$$L_2 = \max(0, 1.3 - 4.9 + 1) + \max(0, 2.0 - 4.9 + 1) = \max(0, -2.6) + \max(0, -1.9) = 0 + 0 = 0$$

Doğru tahminin kaybının sıfır çıkması gerekir; sonuç bunu doğrular.

**Kurbağa görüntüsü** ($y_i$ = frog, $s_{y_i} = -3.1$). Gerçek sınıfın skoru en düşük olandır; kayıp büyük çıkmalıdır.

$$L_3 = \max(0, 2.2 - (-3.1) + 1) + \max(0, 2.5 - (-3.1) + 1) = \max(0, 6.3) + \max(0, 6.6) = 12.9$$

Hoca, slaytta bu satırların $\max(0, 5.3) + \max(0, 5.6) = 10.9$ olarak yazıldığını, yani "+1" teriminin unutulduğunu belirtti ve doğru değerlerin 6.3, 6.6 ve toplamın 12.9 olması gerektiğini söyledi. İşlemlerin nasıl yapıldığını görmek açısından açıklamalı örneği yine de faydalı buldu.

### 4.4 Toplam eğitim kaybı

Her görüntü için ayrı hesaplanan $L_i$'lerden, bütün eğitim örnekleri üzerinden ortalama bir kayıp (full training loss) hesaplanır:

$$L = \frac{1}{N}\sum_{i=1}^{N} L_i$$

Derste slayttaki değerlerle $L = (2.9 + 0 + 10.9)/3 = 4.6$ bulundu.

> **Ders sonrası not:** Hoca ortalamayı slayttaki hatalı 10.9 ile 4.6 olarak verdi. Kendi düzelttiği 12.9 değeriyle doğru ortalama $(2.9 + 0 + 12.9)/3 = 15.8/3 \approx 5.27$'dir (python ile doğrulandı). Ayrıca araba örneğinde hoca $1.3 - 4.9 + 1$ için "2.6 çıkıyor" dedi; işaretiyle sonuç $-2.6$'dır, bu yüzden maksimum 0 olur.

### 4.5 Vektörel NumPy kodu

Slaytta kaybın vektörel (vectorized) NumPy kodu da verildi. Hocanın anlatımına göre fonksiyon şunları yapar: $W$ matrisi ile $x$ vektörünü çarparak (10 sınıf varsa) $10 \times 1$ skor vektörü üretir; vektördeki her skordan gerçek sınıfın skorunu çıkarıp 1 ekler ve sıfırla maksimumunu alarak bir `margins` vektörü oluşturur; gerçek sınıfın ($y$) satırındaki marjı 0 yapar; marjları toplayıp $L_i$'yi döndürür.

<!-- BELİRSİZ: Bu kodun slayt karesi yok; aşağıdaki biçim hocanın anlatımından kurulmuştur, satır satır slayttan doğrulanmadı. -->

```python
import numpy as np

def L_i_vectorized(x, y, W):
    scores = W.dot(x)
    margins = np.maximum(0, scores - scores[y] + 1)
    margins[y] = 0
    loss_i = np.sum(margins)
    return loss_i
```

## 5. Optimizasyon: SGD, momentum, AdaGrad, Adam

Kaybı hesapladıktan sonraki adım, kaybı minimize edecek $W$'yi bulmaktır. Bunun için stokastik gradyan iniş (SGD) kullanılır; $W$ üzerinde türev (gradyan) alınarak ağırlıklar kaybı azaltacak yönde güncellenir. Slayttaki formüller (ekrandan, 01:10:00):

$$L(W) = \frac{1}{N}\sum_{i=1}^{N} L_i(x_i, y_i, W), \qquad \nabla_W L(W) = \frac{1}{N}\sum_{i=1}^{N} \nabla_W L_i(x_i, y_i, W)$$

Slaytın başlığı "Problems with SGD"dir: gradyanlar mini-batch'lerden geldiği için gürültülüdür. Sağdaki kayıp yüzeyi şeklinde minimuma giden yol zikzaklıdır. Hoca, Wikipedia'daki SGD sayfasında doğrusal regresyon için türevin nasıl alındığını adım adım gösteren bölümü slayta koyduğunu, bunu ders konusu olarak değil fikir vermesi için gösterdiğini söyledi: doğrusal bir denklemin tahmini $\hat{y}$ ile gerçek değer arasındaki hata hesaplanır ve bu hatayı minimize eden $w$ parametreleri aranır.

Geliştirmeler:

- **Momentumlu SGD:** Sabit adımlarla ilerlemek yerine bir momentum terimi eklenir. Hocanın anlatımıyla fark büyükken daha büyük, küçülünce daha küçük adımlarla ilerlenir ve yakınsama hızlanır.
- **Adaptive Gradient (AdaGrad):** Benzer mantıkla önerilmiş uyarlamalı yöntem.
- **Adam (Adaptive Moment Estimation):** Bugün çok kullanılan optimizasyon yöntemi; slaytta önerildiği bildiriye atıf vardır.

> **Ek bilgi (derste anlatılmadı):** Momentumlu SGD'de güncelleme, geçmiş gradyanların üstel ortalaması olan bir "hız" vektörüyle yapılır; aynı yönde süren gradyanlar adımı büyütür, yön değiştiren gradyanlar birbirini sönümler. AdaGrad her parametrenin öğrenme oranını geçmiş gradyan karelerinin toplamına göre küçültür; Adam ise momentum ile bu uyarlamalı ölçeklemeyi birleştirir.

Hoca bu yöntemler için de YouTube'daki anlatım videolarını önerdi.

## 6. Eğitim hatasının ötesi: aşırı öğrenme

Slaytta iki grafik vardır (ekrandan, 01:15:00). Soldaki "Train Loss" grafiğinde dikey eksende kayıp, yatay eksende 20 000'e kadar adım sayısı vardır; kayıp adımlar ilerledikçe azalarak sıfıra yaklaşır. Tam sıfır elde edilemez, ama olabildiğince hızlı azaltılması hedeflenir. Hoca, örneğin 5 000 ya da 10 000 adım sonunda ulaşılan noktaya bakıp o andaki parametrelerin alınabileceğini, çok fazla eğitmenin hem zaman aldığını hem de aşırı öğrenme (overfitting) endişesi doğurduğunu söyledi. Slayttaki not: daha iyi optimizasyon algoritmaları eğitim kaybını azaltmaya yardım eder.

Sağdaki "Accuracy" grafiğinde mavi eğri eğitim doğruluğu, turuncu eğri doğrulama (validation) doğruluğudur. Eğitim kaybı düşerken eğitim doğruluğu artar ve 0.7'nin üstüne çıkar; doğrulama doğruluğu ise çok az yükselir ve 0.55 civarında kalır. İki eğri arasındaki boşluk (gap) adımlarla büyür. Slayttaki soru: "Asıl önemsediğimiz yeni verideki hata; bu boşluk nasıl azaltılır?"

Hoca bu boşluğun ciddi bir problem olduğunu ve en önemli sebeplerinin eğitim verisinin küçük olması ve gürültülü olması olduğunu söyledi. Bu durum eğitilen modelin genelleme yeteneği olmadığının işaretidir. Derste üç çözüm ele alındı: düzenlileştirme terimi, dropout ve veri artırma.

## 7. Düzenlileştirme terimi

İlk çözüm, ortalama kayıp fonksiyonunun sonuna bir düzenlileştirme terimi (regularization term) eklemektir (ekrandan, 01:20:00):

$$L = \frac{1}{N}\sum_{i=1}^{N}\sum_{j \neq y_i} \max\left(0,\; f(x_i; W)_j - f(x_i; W)_{y_i} + 1\right) + \lambda R(W)$$

Yaygın kullanılan biçimler:

- L2 düzenlileştirme (weight decay): $R(W) = \sum_k \sum_l W_{k,l}^2$
- L1 düzenlileştirme: $R(W) = \sum_k \sum_l |W_{k,l}|$
- Elastic net (L1 + L2): $R(W) = \sum_k \sum_l \beta W_{k,l}^2 + |W_{k,l}|$

Hoca L2'yi şöyle anlattı: ağırlık matrisinin içindeki bütün değerlerin kareleri alınıp toplanır, bu terim bir $\lambda$ katsayısıyla çarpılıp kayba eklenir. Kayba sabit bir sayı eklemek gibi düşünülebilir, ama tam sabit değildir; $W$'nin içindeki değerlere bağlıdır. Bu çözümün başarılı olduğu görülmüştür.

## 8. Dropout

### 8.1 Fikir

İkinci çözüm dropout'tur. Eğitim sırasında her katmandaki nöronların bir kısmı rastgele silinir. Bu fikir 2014'te ortaya atıldı ve aşırı öğrenmenin önüne geçtiği görüldü. Slayttaki örnekte 4 nöronlu girdi katmanı, 4 nöronlu ve 3 nöronlu gizli katmanlar ve bir çıkış nöronu vardır. Oran %50 seçilirse 4 nöronlu katmandan rastgele 2 nöron, sonraki 4 nöronlu katmandan yine rastgele 2 nöron silinir. Silmek, o nöronların değerlerini sıfırlamak demektir.

### 8.2 Eğitim adımının kodu

Hoca bu kısmı çok beğendiğini söyleyerek kodu gösterdi (ekrandan, 01:25:00):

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

Akış şöyledir. Önce $p$ olasılığı seçilir. Birinci gizli katman $H_1$, $W_1$ ile $X$'in çarpımına $b_1$ eklenip sıfırla maksimumu alınarak bulunur. Sonra $H_1$ ile aynı boyutta, içinde 0-1 aralığında rastgele sayılar olan bir matris üretilir ve $p$ ile karşılaştırılarak 0-1'lerden oluşan birinci dropout maskesi elde edilir. $H_1$ bu maskeyle eleman eleman çarpılınca dropout uygulanmış olur. Aynı işlem $W_2$ ağırlıklarıyla ikinci gizli katman $H_2$ için ikinci maskeyle tekrarlanır. Çıkış katmanında ise maske yoktur: $H_2$, $W_3$ ile çarpılıp $b_3$ eklenir.

> **Ders sonrası not:** Slayttaki yorumda $p$ "bir birimi aktif tutma olasılığı"dır. `np.random.rand(...) < p` koşulu $p$'den küçük sayılar için doğru (1) olur, yani $p$'den küçük değerlerin olduğu nöronlar korunur, büyük olanlar sıfırlanır. Hoca $p$'den küçük olanların 0, büyük olanların 1 yapıldığını söyledi. $p = 0.5$ için silinen oran değişmez, ama genel durumda $p$ korunma olasılığıdır.

### 8.3 Anlamsal yorum ve maliyet

Slayttaki yoruma göre her nöron görüntüdeki bir parçayı tanımaya odaklanabilir; örneğin bir düğüm kulak, bir başkası kuyruk, bir başkası kürk olup olmadığına bakar. Dropout ile bu düğümlerin bir kısmını atmak, ağın tek bir parçaya bel bağlamasını engeller. Hoca bunu öğrenmede belli noktalara aşırı ağırlık verilmesinin önüne geçen bir çözüm olarak yorumladı.

Slaytta dropout'un bir başka yorumu da verilir: "Training a large ensemble of models that share parameters. Each binary mask is one model." Yani dropout, parametrelerini paylaşan çok sayıda modelden oluşan bir topluluğu eğitmek gibidir; her ikili maske ayrı bir modeldir. Hoca bunun bir yükü olduğunu da hatırlattı.

### 8.4 Test zamanı

Önemli bir soru, eğitimde uygulanan dropout'un test aşamasında nasıl kullanılacağıdır. Test aşamasında dropout maskesi kullanılmaz (ekrandan, 01:30:00):

```python
def predict(X):
    # ensembled forward pass
    H1 = np.maximum(0, np.dot(W1, X) + b1) * p  # NOTE: scale the activations
    H2 = np.maximum(0, np.dot(W2, H1) + b2) * p  # NOTE: scale the activations
    out = np.dot(W3, H2) + b3
```

Slayttaki açıklama: test zamanında bütün nöronlar her zaman aktiftir; bu yüzden aktivasyonlar ölçeklenmelidir ki her nöron için test zamanındaki çıkış, eğitim zamanındaki beklenen çıkışa eşit olsun. Hocanın özetiyle: eğitimde maske üretilip düğümler azaltılarak sonraki katmana gönderiliyordu; testte nihai ağırlık matrisi ile girdi çarpılır, maske kullanılmaz ve yalnız $p$ ile (burada %50) bir ölçekleme yapılır. Eğitimde dışarıda bırakılan düğümler testte kullanılır.

## 9. Veri artırma

Üçüncü çözüm veri artırmadır (data augmentation). Az veri aşırı öğrenmenin sebebi olduğundan, veriyi çoğaltarak daha güçlü ve gürbüz bir model eğitilebilir. Derste anılan işlemler:

- Yatay çevirme (horizontal flip): görüntünün aynalanması (ekrandan, 01:50:00).
- Rastgele kırpma ve ölçekleme (random crops and scales): görüntüden bölgeler kesilip ölçeklenerek kullanılır.
- Renk ve parlaklık değerleriyle oynamak.
- Görüntüye gürültü eklemek.
- Öteleme (translation), döndürme (rotation), germe (stretching), kaydırma (shearing).
- Lens bozulması (lens distortion): slaytta "go crazy" diye anılır; gerçekçi olmayan görüntüler üretmek gibi düşünülebilir.

## 10. Transfer öğrenme

Bir yapay sinir ağını eğitmek çok büyük miktarda veri gerektirir, ama eldeki veri her zaman o kadar çok değildir. Transfer öğrenmede önceden eğitilmiş (pre-trained) bir model alınır ve kendi veri setimize uyarlanır.

Slayttaki şema üç durumu gösterir (ekrandan, 01:55:00):

- **ImageNet ile eğitim:** ImageNet 1000 sınıflı çok büyük bir veri setidir. Ağ, girişten başlayarak Conv-64, Conv-64, MaxPool, Conv-128, Conv-128, MaxPool, Conv-256, Conv-256, MaxPool, Conv-512, Conv-512, MaxPool, Conv-512, Conv-512, MaxPool, ardından FC-4096, FC-4096 ve FC-1000 katmanlarından oluşur. Eğitim sonunda evrişim filtrelerinin katsayıları ve tam bağlantılı katmanlardaki ağırlık matrisleri ImageNet için uygun değerlere oturmuştur.
- **Küçük veri seti ($C$ sınıf):** Sınıf sayısı 1000 değil daha küçük bir $C$ ise ve örnek sayısı azsa bütün katmanlar dondurulur (freeze). Yalnız son katman FC-C olarak yeniden başlatılır (reinitialize) ve eğitilir; güncellenen tek şey bu katmanın ağırlık matrisidir.
- **Daha büyük veri seti:** Örnek sayısı biraz daha fazlaysa yalnız evrişim katmanları dondurulur, üç tam bağlantılı katman (FC-4096, FC-4096, FC-C) eldeki veriyle eğitilir. Slaytta ince ayarda öğrenme oranının düşürülmesi, özgün öğrenme oranının 1/10'unun iyi bir başlangıç noktası olduğu yazılıdır.

## 11. AlexNet'te boyut ve parametre hesabı

### 11.1 İlk katman

Hoca, önceki haftalarda işlenen çıkış hacmi boyutu hesabını AlexNet üzerinden tekrarladı. Girdi $227 \times 227 \times 3$'tür. Hoca, orijinal görüntünün $224 \times 224$ olduğunu ve dolgu (padding) ile 227'ye çıktığını "ilginç" diye belirtti. İlk evrişim katmanında 96 adet $11 \times 11$ filtre, adım (stride) 4 kullanılır.

Çıkış boyutu formülü, girdi boyutu $N$, filtre boyutu $F$, adım $S$ olmak üzere:

$$\text{çıkış} = \frac{N - F}{S} + 1 = \frac{227 - 11}{4} + 1 = 54 + 1 = 55$$

96 filtre kullanıldığı için çıkış hacmi $55 \times 55 \times 96$'dır.

> **Hocanın vurgusu:** "+1" paydada değildir; bölme yapıldıktan sonra sonuca 1 eklenir.

Bu katmandaki parametre sayısı: her filtre $11 \times 11 \times 3$ boyutludur. 3, girdinin renk kanalı sayısıdır; giriş katmanında filtre derinliğinin 3 olduğu bilinmelidir. Böylece

$$11 \cdot 11 \cdot 3 \cdot 96 = 34\,848 \approx 35 \text{ bin}$$

ağırlık gelir. Filtre sayısı kadar sapma da eklenir: $34\,848 + 96 = 34\,944$ (ara adım eklendi; hoca "35 000 artı 96" dedi).

### 11.2 Sonraki katman

Bu çıkış bir sonraki katmana girdi olur. Sonraki katmanda $5 \times 5$ filtreler kullanılırsa filtrelerin derinliği önceki çıkışın derinliği kadar olmalıdır: $5 \times 5 \times 96$.

### 11.3 Bütün mimari

Slayttaki AlexNet akışı (ekrandan, 02:00:00):

```text
227x227x3
  -> conv 11x11, s=4, P=0      -> 55x55x96
  -> max pool 3x3, s=2         -> 27x27x96
  -> conv 5x5, S=1, P=2        -> 27x27x256
  -> max pool 3x3, s=2         -> 13x13x256
  -> conv 3x3, S=1, P=1        -> 13x13x384
  -> conv 3x3, s=1, P=1        -> 13x13x384
  -> conv 3x3, S=1, P=1        -> 13x13x256
  -> max pool 3x3, s=2         -> 6x6x256
```

$3 \times 3$ max pooling adım 2 ile boyutu yaklaşık yarıya indirir: $(55 - 3)/2 + 1 = 27$ (ara adım eklendi). İkinci evrişimde dolgu 2 olduğu için girdi ve çıkış boyutu aynı kalır: $(27 + 2\cdot2 - 5)/1 + 1 = 27$ (ara adım eklendi). Bu katmanın filtreleri $5 \times 5 \times 96$ boyutundadır ve 256 filtre kullanıldığı için çıkış $27 \times 27 \times 256$ olur. Mimari, 2012'de geliştirilmiştir; sonunda iki gizli katman ve bir çıkış katmanından oluşan tam bağlantılı kısım vardır.

## 12. Bilgisayarla görmede görevler

Dersin son yarım saatinde, sonraki haftalarda ayrıntılı işlenecek konulara zemin hazırlamak için tespit, konumlandırma ve bölütleme kavramları genel olarak anlatıldı. Bu kısım da CS231n ders notlarından hazırlanmıştı.

Şimdiye kadar konuşulan görev görüntü sınıflandırmadır (ekrandan, 02:10:00): bütün görüntü verilir, CNN katmanlarıyla öznitelik çıkarılır, 4096 boyutlu vektörden tam bağlantılı katmanla 1000 sınıf skoru üretilir (örneğin Cat: 0.9, Dog: 0.05, Car: 0.01). Ancak bir görüntü yalnız kediden oluşmaz; çimen, ağaç, gökyüzü de vardır. Sınıflandırma yalnız ön plandaki (foreground) nesnenin ne olduğunu bulur.

Diğer görevler (ekrandan, 02:15:00):

- **Anlamsal bölütleme (semantic segmentation):** Görüntüdeki her piksel bir sınıfla etiketlenir. Örnekte çimen yeşile, kedi sarıya, ağaçlar mora, gökyüzü maviye boyanmıştır (GRASS, CAT, TREE, SKY). Slaytta "nesne yok, yalnız pikseller" diye tanımlanır.
- **Sınıflandırma + konumlandırma (classification + localization):** Tek nesne için hem sınıf hem de nesneyi içine alan en küçük dikdörtgen kutu (minimum bounding box) bulunur (CAT).
- **Nesne tespiti (object detection):** Birden çok nesne (multiple object) her biri ayrı kutuyla işaretlenir. Örnekte iki köpek ve bir kedi ayrı kutulardadır (DOG, DOG, CAT).
- **Örnek bölütleme (instance segmentation):** Aynı sınıftan iki köpek tek renge boyanmaz; her nesne örneği ayrı ayrı piksel düzeyinde işaretlenir.

Hoca, bu görevlerin her birinin kendi değerlendirme metrikleri olduğunu da belirtti.

## 13. Anlamsal bölütleme ve ağ içinde yukarı örnekleme

### 13.1 Kayan pencere

Anlamsal bölütlemede piksel düzeyinde karar verilir ve nesneler birbirinden ayrılmaz: birbirine değen iki inek, piksellerinin hepsi "inek" olarak etiketlenir ama ayrı ayrı işaretlenmez. İlk çözümler kayan pencere (sliding window) kullanıyordu. Görüntüden yama (patch) denen dikdörtgen bloklar, örneğin %50 ya da %20 örtüşecek şekilde çıkarılır ve her yamanın merkezinin inek mi, çimen mi, gökyüzü mü olduğuna karar verilir. Slayttaki eleştiri: bu çok verimsizdir; örtüşen yamalar arasında ortak öznitelikler yeniden kullanılmaz. Kırmızı yamada hesaplanan pikseller, onunla örtüşen mavi yamada aynı evrişim işlemleriyle tekrar hesaplanır. Bu işlem karmaşıklığını çok artırır; bunun yerine görüntünün bütününü vermek daha anlamlıdır.

### 13.2 Tam evrişimli ağ

Sonraki modellerde bütün görüntü üzerinde arka arkaya evrişim uygulanır. Girdi $H \times W \times 3$ iken çıkış $H \times W \times C$ boyutunda bir skor hacmidir; $C$ sınıf sayısıdır. Her pikselde $C$ derinliği boyunca en yüksek skoru alan sınıfın etiketi yazılarak girdiyle aynı boyutta bir tahmin haritası üretilir.

Bunun daha verimli biçiminde ağın içinde aşağı ve yukarı örnekleme yapılır (ekrandan, 02:20:00). Slayttaki yapı: girdi $3 \times H \times W$; yüksek çözünürlük $D_1 \times H/2 \times W/2$; orta çözünürlük $D_2 \times H/4 \times W/4$; düşük çözünürlük $D_3 \times H/4 \times W/4$; sonra simetrik olarak tekrar $D_2 \times H/4 \times W/4$, $D_1 \times H/2 \times W/2$ ve tahmin $H \times W$. Aşağı örnekleme pooling ya da adımlı evrişimle yapılır; yukarı örnekleme slaytta "???" ile soru olarak bırakılmıştır. Hoca bu yapıyı U biçimindeki mimari (U-Net) olarak anlattı: önce aşağıya doğru daralan bir boruyla boyut küçültülür, sonra yukarı doğru genişletilerek görüntü orijinal boyutuna döndürülür. Bu yolla işlem karmaşıklığı önceki modele göre düşer.

> **Ek bilgi (derste anlatılmadı):** Slayttaki şekil Long, Shelhamer ve Darrell'in tam evrişimli ağları (FCN) ile Noh ve arkadaşlarının dekonvolüsyon ağına atıf yapan genel bir kodlayıcı-çözücü (encoder-decoder) yapıdır. U-Net bu ailenin, daralan ve genişleyen kollar arasında atlama bağlantıları (skip connections) bulunan özel bir örneğidir.

### 13.3 Yukarı örnekleme yolları

Aşağı örneklemek kolaydır; asıl soru, küçültülen görüntünün nasıl büyütüleceğidir. Max pooling'in tersini yapmak, örneğin $2 \times 2$'lik bir matrisi $4 \times 4$'e çevirmek gerekir. Hocanın anlattığı iki basit yol (girdi $\begin{bmatrix}1 & 2\\ 3 & 4\end{bmatrix}$; bu slaytın karesi yok, değerler hocanın anlatımından):

- **En yakın komşu (nearest neighbor):** Her değer, karşılık gelen $2 \times 2$'lik bloğun dört gözüne kopyalanır:

$$\begin{bmatrix}1 & 1 & 2 & 2\\ 1 & 1 & 2 & 2\\ 3 & 3 & 4 & 4\\ 3 & 3 & 4 & 4\end{bmatrix}$$

  Mozaikli bir görüntü üretir, ama sonuca ulaşmayı engellemez. Hoca, görüntü büyütmenin klasik olarak interpolasyon işlemleriyle yapıldığını hatırlattı.

- **Bed of nails:** Her değer, karşılık gelen $2 \times 2$'lik bloğun sol üst köşesine yazılır, diğer gözler 0 yapılır:

$$\begin{bmatrix}1 & 0 & 2 & 0\\ 0 & 0 & 0 & 0\\ 3 & 0 & 4 & 0\\ 0 & 0 & 0 & 0\end{bmatrix}$$

### 13.4 Max unpooling

Max pooling'de $2 \times 2$'lik bir pencere alınır ve örttüğü alandaki en büyük sayı çıkışa taşınır (ekrandan, 02:25:00). Slayttaki girdi:

$$\begin{bmatrix}1 & 2 & 6 & 3\\ 3 & 5 & 2 & 1\\ 1 & 2 & 2 & 1\\ 7 & 3 & 4 & 8\end{bmatrix} \xrightarrow{\text{max pool } 2\times2} \begin{bmatrix}5 & 6\\ 7 & 8\end{bmatrix}$$

Max unpooling, bed of nails mantığını kullanır, ama değeri sol üst köşeye değil, max pooling sırasında en büyük değerin alındığı konuma yazar. Bunun için pooling katmanı hangi gözden değer aldığını saklar ("Remember which element was max!"). Ağın sonraki kısmından gelen $\begin{bmatrix}1 & 2\\ 3 & 4\end{bmatrix}$ girdisi bu konumlara yerleştirilir:

$$\begin{bmatrix}0 & 0 & 2 & 0\\ 0 & 1 & 0 & 0\\ 0 & 0 & 0 & 0\\ 3 & 0 & 0 & 4\end{bmatrix}$$

Örneğin sol üst blokta en büyük değer 5, ikinci satır ikinci sütundaydı; bu yüzden 1 oraya yazılır. Sağ üst blokta en büyük 6 birinci satır üçüncü sütundaydı; 2 oraya yazılır. Bu, daralan kısımdaki konum bilgisinin genişleyen kısımdaki karşılık gelen katmana aktarılması gerektiği anlamına gelir; slaytta bu "karşılıklı aşağı örnekleme ve yukarı örnekleme katman çiftleri" olarak gösterilir.

### 13.5 Transpoz evrişim

Evrişim katmanlarındaki adım (stride) parametresiyle de görüntü küçültülür. Büyütme aşamasında bu işlemin karşılığı olarak, evrişimin tersi gibi çalışan transpoz evrişim (transpose convolution) kullanılır.

## 14. Sınıflandırma + konumlandırma ve nesne tespiti

### 14.1 Çok görevli kayıp

Sınıflandırma + konumlandırmada görüntüde yalnız "kedi var" denmez, kedinin nerede olduğu da söylenir. Bu iki görevli (multitask) bir yapıdır (ekrandan, 02:30:00). CNN'den çıkan 4096 boyutlu vektörden iki tam bağlantılı kol çıkar:

- Sınıflandırma kolu: 4096'dan 1000'e tam bağlantılı katman, sınıf skorları (Cat: 0.9, Dog: 0.05, Car: 0.01, ...). Doğru etiketle (Cat) karşılaştırılarak softmax kaybı hesaplanır.
- Konumlandırma kolu: 4096'dan 4'e tam bağlantılı katman, kutu koordinatları $(x, y, w, h)$. Doğru kutu $(x', y', w', h')$ ile karşılaştırılarak L2 kaybı hesaplanır. Slayttaki not: konumlandırma bir regresyon problemi olarak ele alınır.

İki kayıp toplanarak çok görevli kayıp (multitask loss) elde edilir ve her iki kolun parametreleri bu toplamı minimize edecek şekilde güncellenir. Kutu, sol üst köşenin $(x, y)$ koordinatı ile genişlik ve yükseklik ya da sol üst ve sağ alt köşelerin koordinatları ile tanımlanabilir; bu, kullanılan tespit modeline göre değişir. Amaç bir dikdörtgen çizebilmektir.

### 14.2 Çok nesneli tespit

Nesne tespitinde görüntüde birden çok nesne vardır ve her biri ayrı bulunmalıdır. Hoca, bir anne ördek ve arkasındaki yaklaşık 12 yavru örneğini verdi: hepsi aynı sınıftan olsa da her biri ayrı bir kutuyla işaretlenmelidir. 12 yavrudan 10'u bulunursa bulunanlardan puan alınır, bulunamayan 2'den ceza alınır. 15 nesne bulunursa, yani çimen bölgeleri de yavru diye işaretlenirse, fazladan bulunanlardan da ceza alınır. Tespitin ne kadar doğru olduğu kayıp ve değerlendirme metriği üzerinden ölçülür.

### 14.3 R-CNN, Faster R-CNN ve YOLO

İlk dönemde nesne tespiti için R-CNN (Regional Convolutional Neural Network) kullanıldı (ekrandan, 02:35:00). Slayttaki akış:

```text
Girdi görüntüsü
  -> bir öneri yöntemiyle ilgi bölgeleri (RoI, ~2k)
  -> bölgeler sabit boyuta getirilir (warped image regions)
  -> her bölge ayrı ayrı ConvNet'ten geçirilir
  -> bölgeler SVM'lerle sınıflandırılır
  -> kutu kaymaları için doğrusal regresyon (Bbox reg)
```

Bu iki aşamalı çözüm önce nesne olabilecek bölgeleri önerir, sonra bu bölgelerde nesne olup olmadığına bakar. İyi sonuç verdi ama çok yavaştı; önerilen bölgeler birbiriyle çok örtüşüyor ve her biri için ayrı evrişim almak büyük maliyet getiriyordu. Faster R-CNN'de sıra değiştirildi: önce evrişim katmanlarıyla öznitelik çıkarılır, sonra bölge önerisi yapılır, ardından sınıflandırma yapılır. Hocanın aktardığı test süreleri: R-CNN 49 birim zamanda çalışırken Faster R-CNN'de bu süre 0.2'ye düşer. Faster R-CNN bugün iki aşamalı tespit yöntemleri içinde kullanılan çözümlerden biridir.

YOLO (You Only Look Once) ise bölge önerisi olmadan (detection without proposals) tek aşamada çalışır. Hoca, YOLO'nun pek çok problemde Faster R-CNN'i hem başarım hem hız bakımından geçtiğini, ama her problemde %100 daha iyi olduğunun iddia edilemeyeceğini söyledi; YOLO'nun sürekli yeni sürümlerinin çıktığını da ekledi.

> **Ek bilgi (derste anlatılmadı):** R-CNN ile Faster R-CNN arasında Fast R-CNN aşaması vardır: Fast R-CNN bütün görüntüyü bir kez evrişimden geçirip önerileri öznitelik haritası üzerinde kırpar (RoI pooling), ama önerileri hâlâ dış bir yöntemle üretir. Faster R-CNN bu önerileri de ağın içindeki bir Region Proposal Network ile üretir.

Son olarak hoca, örnek bölütleme ile aynı sınıftaki nesnelerin örnek bazında ayrılabildiğini ve görüntü altyazılama (image captioning) çözümlerinin de bulunduğunu anarak bu kavramları kapattı.

## 15. Ders sonu soru-cevaplar

**Soru:** Transfer öğrenmede kaç katmanı eğiteceğimize neye göre karar veririz?
**Cevap:** Veri çok azsa tam bağlantılı katmanlarda hiçbir değişiklik yapmadan da kullanılabilir. Bir miktar veri varsa tam bağlantılı (FC) katmanlar bu veriyle eğitilebilir. Örnekte üç FC katmanı vardı; önce üçü birden denenir, iyi sonuç vermezse yalnız çıkış katmanı denenir. Bu, veriyle deneyerek karar verilen bir aşamadır.

**Soru:** Transfer öğrenme, yanlış etiketli örneklerin hata oranını biraz düşürür mü?
**Cevap:** Veri yanlış etiketlenmişse bu verinin sağlıksız olduğu anlamına gelir. Yalnız çıkış katmanı güncellenecekse bu güncellemenin asıl amacı sınıf sayısını ayarlamaktır: ImageNet'te 1000 çıkış düğümü vardır, kendi probleminizde örneğin 10 sınıf olabilir. Bu katmanın ağırlıkları da elinizdeki veriyle şekillenir.

**Soru:** Korelasyon ile konvolüsyon arasındaki fark, konvolüsyonda maskenin yatay ve dikey olarak çevrildikten sonra görüntü üzerinde gezdirilmesi midir?
**Cevap:** Evet. Sonraki işlem birebir aynıdır: çarpımların toplanması. Konvolüsyonda maske iki boyutta kullanılıyorsa hem $x$ hem $y$ doğrultusunda çevrilmelidir (flip).

**Soru:** Faster R-CNN'de bölge önerisi için kullanılan CNN katmanlarında sınıflandırma da yapılıyor mu, yoksa yalnız öznitelik mi çıkarılıyor? Bu katmanlar veri setine göre değişiyor mu?
**Cevap:** Bölge önerisi her iki yöntemde de vardır. İlk R-CNN önce bölgeleri önerir, sonra her biri ayrı bir yama olarak evrişime sokulur; önerilen bölgeler o kadar örtüşür ki aynı yerden belki 50 farklı yama çıkar ve bu büyük maliyet getirir. İki yöntem arasında yapılan iş bakımından fark yoktur, yalnız sıra değişir: önce evrişim, sonra bölge önerisi daha hızlıdır. İkisi de önerilen bölgelerin içinde hangi nesnenin olduğuna bakarak sınıflandırma yapar.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): 4 pikselli bir görüntü için $x_i = (56, 231, 24, 2)^T$, $W = \begin{bmatrix}0.2 & -0.5 & 0.1 & 2.0\\ 1.5 & 1.3 & 2.1 & 0.0\\ 0 & 0.25 & 0.2 & -0.3\end{bmatrix}$ ve $b = (1.1, 3.2, -1.2)^T$ veriliyor. Cat, dog ve ship skorlarını hesaplayın. Görüntü kedi ise model doğru mu sınıflandırıyor?

> **Çözüm (derste verilmedi):** $Wx_i + b = (-96.8,\; 437.9,\; 60.75)^T$ (python ile doğrulandı). En büyük skor dog sınıfındadır, model yanlış sınıflandırıyor. Slayttaki ship skoru 61.95 olarak yazılmıştır, ama verilen değerlerle sonuç 60.75'tir.

**Soru 2** (ekrandan, 01:00:00 ve 01:05:00): Üç eğitim örneği ve üç sınıf için skorlar: kedi görüntüsü (cat 3.2, car 5.1, frog $-1.7$), araba görüntüsü (1.3, 4.9, 2.0), kurbağa görüntüsü (2.2, 2.5, $-3.1$). SVM kaybı $L_i = \sum_{j \neq y_i}\max(0, s_j - s_{y_i} + 1)$ ile her örneğin kaybını ve ortalama kaybı bulun.

Derste verilen çözüm: $L_1 = \max(0, 2.9) + \max(0, -3.9) = 2.9$; $L_2 = \max(0, -2.6) + \max(0, -1.9) = 0$; $L_3 = \max(0, 6.3) + \max(0, 6.6) = 12.9$ (slaytta yanlışlıkla 10.9). Ortalama: $(2.9 + 0 + 12.9)/3 \approx 5.27$ (derste slayttaki 10.9 ile 4.6 verildi; python ile doğrulandı).

**Soru 3** (ekrandan, 02:00:00): AlexNet'in ilk katmanında girdi $227 \times 227 \times 3$, 96 adet $11 \times 11$ filtre, adım 4, dolgu 0. Çıkış hacmi ve parametre sayısı nedir?

Derste verilen çözüm: $(227 - 11)/4 + 1 = 55$, çıkış $55 \times 55 \times 96$. Ağırlık sayısı $11 \cdot 11 \cdot 3 \cdot 96 = 34\,848 \approx 35$ bin, sapmayla $34\,848 + 96 = 34\,944$.

**Soru 4** (ekrandan, 02:25:00): $\begin{bmatrix}1 & 2 & 6 & 3\\ 3 & 5 & 2 & 1\\ 1 & 2 & 2 & 1\\ 7 & 3 & 4 & 8\end{bmatrix}$ girdisine $2 \times 2$ max pooling uygulayın. Ardından $\begin{bmatrix}1 & 2\\ 3 & 4\end{bmatrix}$ girdisine bu pooling katmanının konumlarıyla max unpooling uygulayın.

Slaytta verilen çözüm: max pooling çıkışı $\begin{bmatrix}5 & 6\\ 7 & 8\end{bmatrix}$; max unpooling çıkışı $\begin{bmatrix}0 & 0 & 2 & 0\\ 0 & 1 & 0 & 0\\ 0 & 0 & 0 & 0\\ 3 & 0 & 0 & 4\end{bmatrix}$.

**Soru 5** (derste sözlü, 02:02:09): Transfer öğrenmede kaç katmanın eğitileceğine neye göre karar verilir? Cevap 15. bölümdedir.

**Soru 6** (derste sözlü, 02:39:03): Korelasyon ile konvolüsyon arasındaki fark nedir? Cevap: konvolüsyonda maske iki eksende çevrilir (flip); çarpımların toplanması iki işlemde aynıdır.

## Dersin Toparlaması

Ders, en basit doğrusal sınıflandırıcıdan başlayarak bir modelin nasıl eğitildiğini adım adım kurdu. Skor fonksiyonu $f(x, W) = Wx + b$ ile her sınıfa bir skor verildi; SVM (hinge) kaybıyla bu skorların ne kadar kötü olduğu sayısallaştırıldı; SGD ve onun momentum, AdaGrad ve Adam gibi geliştirmeleriyle kaybı azaltan ağırlıklar arandı. Eğitim doğruluğu artarken doğrulama doğruluğunun geride kalması aşırı öğrenme işareti olarak tanımlandı ve buna karşı üç araç gösterildi: kayba $\lambda R(W)$ eklemek, eğitimde rastgele maskelerle nöron kapatan ve testte ölçekleme yapan dropout, ve çevirme, kırpma, renk oynama gibi veri artırma işlemleri. Az veriyle çalışırken önceden eğitilmiş bir ağdan yararlanan transfer öğrenme ve AlexNet üzerinden çıkış boyutu ve parametre sayısı hesabı da tekrar edildi.

Dersin son kısmı, sonraki haftalarda ayrıntılı işlenecek konulara giriş niteliğindeydi: anlamsal bölütleme, sınıflandırma + konumlandırma, nesne tespiti ve örnek bölütleme ayrıldı; bölütleme için kayan pencereden tam evrişimli kodlayıcı-çözücü yapılara ve en yakın komşu, bed of nails, max unpooling ve transpoz evrişim gibi yukarı örnekleme yollarına geçildi; tespit için çok görevli kayıp, R-CNN, Faster R-CNN ve tek aşamalı YOLO tanıtıldı. Hoca, sonraki derslerde tespit (YOLO mimarileri), bölütleme ve üretken modellerin ayrı ayrı ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
