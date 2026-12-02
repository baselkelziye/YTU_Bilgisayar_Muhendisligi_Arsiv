# Ders 2 Genişletilmiş Notu: Sinir Ağları, Geri Yayılım ve Evrişimli Sinir Ağlarına Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki Dersten Bağlantı
- 2. Doğrusal Sınıflayıcıdan Sinir Ağına
- 3. Aktivasyon Fonksiyonları
- 4. Ağ Mimarisi Terimleri ve Ağ Büyüklüğü
- 5. Biyolojik Esin
- 6. Kayıp Fonksiyonu ve Gradyan Problemi
- 7. Geri Yayılım: Basit Bir Örnek
- 8. Gradyan Akışındaki Kalıplar
- 9. Modüler Uygulama
- 10. Vektörlerle ve Matrislerle Geri Yayılım
- 11. Evrişimli Sinir Ağlarına Giriş
- 12. Evrişim Katmanı
- 13. Evrişim Filtreleri Ne Öğrenir?
- 14. Uzamsal Boyutlar, Dolgu, Algı Alanı ve Adım
- 15. Parametre ve İşlem Sayısı
- 16. PyTorch'ta Evrişim Katmanı ve Diğer Boyutlar
- 17. Havuzlama Katmanları ve Öteleme Eşdeğişkenliği
- Örnek Sorular
- Dersin Toparlaması

## 1. Önceki Dersten Bağlantı

Ders, Stanford CS231n (2025) dersinin "Lecture 4" slaytları üzerinden ilerledi; ikinci yarıda "Lecture 5" slaytlarına geçildi. Kayıt, hocanın paylaştığı ekranın kaydıdır (Zoom).

Önceki derste optimizasyon işlenmişti: gradyan inişi (gradient descent), stokastik gradyan inişi (SGD), SGD'nin momentum eklenmiş sürümleri, RMSProp, Adam ve adım boyunun (öğrenme oranının) zamanla azaltılması yöntemleri. Bu derste sinir ağlarına ve geri yayılıma (backpropagation) geçildi. Hoca, sinir ağlarının bugün resim üretmek gibi çok ilginç işler yaptığını, ama konuya en baştan başlanacağını söyledi.

## 2. Doğrusal Sınıflayıcıdan Sinir Ağına

### 2.1 İki katmanlı ağ

Doğrusal sınıflayıcıda giriş $x$, ağırlık matrisi $W$ ile çarpılıp bir skor vektörü elde ediliyordu. İki katmanlı ağda iki sınıflayıcı art arda konur (ekrandan, 00:15:00):

$$\text{(Önce) doğrusal skor: } f = Wx \qquad \text{(Şimdi) 2 katmanlı ağ: } f = W_2 \max(0, W_1 x)$$

$$x \in \mathbb{R}^{D},\quad W_1 \in \mathbb{R}^{H\times D},\quad W_2 \in \mathbb{R}^{C\times H}$$

İlk çarpımın sonucu doğrusal olmayan bir fonksiyondan geçirilir. Bu örnekteki fonksiyon değerleri sıfırla karşılaştırır: sıfırdan büyük olanları olduğu gibi bırakır, küçük olanlar için sıfır döndürür. Elde edilen vektör artık yeni bir "giriş" gibidir ve $W_2$ ile çarpılarak sonuç skorlar bulunur. Slayttaki dipnota göre uygulamada her katmana öğrenilebilir bir bias da eklenir.

### 2.2 Neden doğrusal olmayan fonksiyon?

Önceki derslerde görüldüğü gibi doğrusal sınıflayıcılar doğrusal olmayan problemlerde sorun yaşar. Örneğin iç içe dağılmış kırmızı ve mavi noktalar tek bir doğruyla ayrılamaz. Slayttaki örnekte veri Öklid koordinatlarından kutupsal koordinatlara geçirildiğinde iki sınıf rahatlıkla bir doğruyla ayrılabilir hale gelir. Sinir ağındaki doğrusal olmayan katman, böyle bir dönüşümü öğrenmenin aracıdır.

### 2.3 Üç katmanlı ağ

Problem daha karmaşıksa bir katman daha eklenir. Fikir aynıdır: ikinci katmanın çıktısı yine doğrusal olmayan bir fonksiyondan geçirilir ve bir matrisle daha çarpılır. Böylece daha karmaşık problemler çözülebilir.

### 2.4 Matris boyutları

Matris çarpımlarında boyutlara dikkat etmek gerekir (ekrandan, 00:20:00). Örnekte resim 3072 boyutludur (tüm pikseller, $32\times32\times3$) ve 10 sınıfa ayrılacaktır:

| Katman | Boyut |
|---|---|
| Giriş $x$ | 3072 |
| Gizli katman $h$ | 100 |
| Çıktı skorları $s$ | 10 |
| $W_1$ | $100 \times 3072$ |
| $W_2$ | $10 \times 100$ |

Her matrisin bir boyutu giriş sayısıyla, diğeri çıkış sayısıyla ilgilidir. Aradaki 100 bir hiperparametredir: gizli çıktının kaç boyutlu olacağının kesin bir kuralı yoktur, deneme yanılmayla bulunur.

### 2.5 Aktivasyonsuz ağın doğrusallığı

Bu doğrusal olmayan fonksiyona aktivasyon fonksiyonu denir. Kullanılmazsa kaç katman konursa konsun sonuçta matrisler birbiriyle çarpılmış olur; matrislerin çarpımı yine bir matristir. Ağ, katman sayısından bağımsız olarak yine doğrusal bir sınıflayıcıdır ve yeni bir güç ya da karmaşıklık katmaz.

> **Hocanın vurgusu:** Doğrusal olmama (non-linearity) şarttır; aktivasyon olmadan çok katmanlı ağ tek bir doğrusal sınıflayıcıya indirgenir.

## 3. Aktivasyon Fonksiyonları

Tarih boyunca çeşitli aktivasyon fonksiyonları denenmiş ve geliştirilmiştir.

- **ReLU:** az önce kullanılan $\max(0, x)$ fonksiyonudur ve özel adı ReLU'dur. Oldukça başarılı sonuçlar verdiği için popüler olmuştur; doğrudan ReLU ile başlanabilir.
- **ReLU sürümleri:** ReLU üzerinde iyileştirmeler yapılarak geliştirilmiştir: Leaky ReLU, ELU, GELU, SiLU.
- **Sigmoid ve tanh:** bu işler ilk çıktığında kullanılıyordu. Deneylerde günümüzde çok iyi sonuç vermedikleri görüldüğü için artık pek kullanılmazlar.

> **Ek bilgi (derste anlatılmadı):** Sigmoid $\sigma(x) = 1/(1+e^{-x})$, tanh ise $(-1, 1)$ aralığında değer veren hiperbolik tanjanttır. Her ikisi de büyük girişlerde doyuma girip türevi sıfıra yaklaştığından derin ağlarda gradyanın sönmesine yol açabilir; ReLU pozitif bölgede türevi 1 olduğu için bu sorunu azaltır.

## 4. Ağ Mimarisi Terimleri ve Ağ Büyüklüğü

### 4.1 Katman adları

Ağ mimarisinde katmanların adlandırılma biçimi vardır (ekrandan, 00:25:00):

- **Giriş katmanı (input layer):** giriş $x$ aslında bir katman değildir ama ona da katman denildiği olur.
- **Çıkış katmanı (output layer):** sınıf skorlarının bulunduğu son katman.
- **Gizli katman (hidden layer):** aradaki katmanlar.

Slayttaki ikinci ağda giriş dahil 4 katman sayılabilir, ama giriş ayrı tutulur. Bu yüzden bir gizli katmanlı ağa "2-layer Neural Net" ya da "1-hidden-layer Neural Net", iki gizli katmanlı ağa "3-layer Neural Net" ya da "2-hidden-layer Neural Net" denir.

### 4.2 Tam bağlantılı katman

Slayttaki katmanlar tam bağlantılıdır (fully connected). Bu, her giriş bileşeninin her çıkış bileşenine bağlı olduğu, yani her çıkış bileşeninin formülde hesaplanmasında her giriş bileşeninin etkili olduğu anlamına gelir. Hoca ileride böyle olmayan mimarilerin de görüleceğini söyledi.

### 4.3 Bias terimi

Formüllerde çoğu zaman yalnız $Wx$ yazılır, ama bias terimi her zaman vardır; formülü kalabalıklaştırdığı için gösterilmez. Her katmanda $b_1, b_2, b_3$ gibi bir bias vektörü eklenir. $h_1$ kaç bileşenliyse $b_1$ de o kadar bileşenli bir vektördür, böylece bileşen bileşen toplama yapılabilir.

> **Hocanın vurgusu:** Formülde yazmasa bile bias'ı her zaman düşünün ve ekleyin.

### 4.4 Ağ büyüklüğü ve düzenlileştirme

Kaç katman olacağı ve her katmanda kaç bileşen olacağı formülü olmayan şeylerdir. "Nöron" terimi biyolojiden gelir; burada bir gizli katman vektöründeki bileşen sayısını anlatır. Örneğin 100 boyutlu $h$, 100 nöronlu bir katmandır. Daha çok nöron, daha büyük ağ ve daha çok kapasite demektir; ağ daha karmaşık problemler için daha karmaşık karar sınırları çizebilir.

Slayttaki öğüdü hoca şöyle yorumladı: daha büyük ve daha çok katmanlı ağ daha karmaşık bir yapıdır, oysa Occam'ın usturası ilkesine göre basit modeller tercih ediliyordu. Ancak tavsiye, ağı basit (küçük) seçmeye çalışmamak, bunun yerine düzenlileştirme (regularization) terimini güçlü kullanmaktır. Günümüz sinir ağları çok büyük olduğundan onları düzenlileştirme terimleriyle kısıtlamak gerekir.

## 5. Biyolojik Esin

Sinir ağı fikri biyolojiden, beyindeki nöronlardan gelir; ilk çalışmalarda beyindeki sinir hücreleri modellenmeye çalışılmıştır. Slaytta biyolojik nöronların karmaşık bağlantı desenleri ile yapay sinir ağındaki nöronların hesaplama verimliliği için düzenli katmanlar halinde örgütlenmesi karşılaştırılır (ekrandan, 00:35:00).

Biyolojik yapıyı daha ayrıntılı taklit etmeye, beyne daha uyumlu yapılar kurmaya çalışan pek çok çalışma vardır. Ancak bu derste biyolojik benzerlik üzerinden gidilmez. Ders düzenli yapısı olan, matris çarpımı gibi basit matematiğe oturmuş yapılarla çalışır: matematik, karar sınırları ve optimizasyon.

## 6. Kayıp Fonksiyonu ve Gradyan Problemi

Önceki derste görülen optimizasyon sistemi sinir ağlarında da birebir kullanılır. Slayttaki formüller (ekrandan, 00:40:00):

$$s = f(x; W_1, W_2) = W_2 \max(0, W_1 x) \qquad \text{(doğrusal olmayan skor fonksiyonu)}$$

$$L_i = \sum_{j \ne y_i} \max(0,\ s_j - s_{y_i} + 1) \qquad \text{(tahminler üzerinde menteşe kaybı)}$$

$$R(W) = \sum_k W_k^2 \qquad \text{(düzenlileştirme)}$$

$$L = \frac{1}{N}\sum_{i=1}^{N} L_i + \lambda R(W_1) + \lambda R(W_2) \qquad \text{(toplam kayıp: veri kaybı + düzenlileştirme)}$$

Menteşe kaybında her yanlış sınıfın skorundan doğru sınıfın skoru çıkarılır, 1 eklenir ve sonuç $\max(0, \cdot)$ fonksiyonundan geçirilir. Her örnek için bir kayıp bulunur; bunların ortalaması veri kaybıdır. İki ağırlık matrisi için ayrı ayrı düzenlileştirme terimi eklenir.

$\partial L/\partial W_1$ ve $\partial L/\partial W_2$ hesaplanabilirse $W_1$ ve $W_2$ gradyan inişiyle öğrenilebilir. Sorun, katman katman ilerledikçe fonksiyonun çok karmaşık hale gelmesidir (günümüzde 150 katmanlı ağlar vardır); gradyanları analitik olarak elle türetmek çok zordur. Bunun yerine hesaplama grafları (computational graph) üzerinde geri yayılım (backpropagation) algoritması kullanılır. Bütün modern ağlarda geri yayılım kullanılır.

## 7. Geri Yayılım: Basit Bir Örnek

### 7.1 Hesaplama grafı

Örnek fonksiyon $f(x,y,z) = (x+y)z$'dir (ekrandan, 00:45:00). Bu fonksiyon bir hesaplama grafı verir: $x$ ile $y$ bir toplama düğümünde toplanır, sonuca $q$ denir; $q$ ile $z$ bir çarpma düğümünde çarpılır ve sonuç $f$ elde edilir.

### 7.2 İleri geçiş

Değerler $x = -2$, $y = 5$, $z = -4$ olsun (ekrandan, 00:50:00):

- $q = x + y = -2 + 5 = 3$
- $f = q \cdot z = 3 \cdot (-4) = -12$

> **Ders sonrası not:** Hoca anlatırken "12 bulduk" dedi; slayttaki ve doğru değer $f = -12$'dir.

### 7.3 Yerel türevler

Her düğümün kendi türevi kolaydır:

- $q = x + y$: $\dfrac{\partial q}{\partial x} = 1,\ \dfrac{\partial q}{\partial y} = 1$
- $f = qz$: $\dfrac{\partial f}{\partial q} = z,\ \dfrac{\partial f}{\partial z} = q$

İstenen, en sondaki çıktının en baştaki girdilere göre türevleridir: $\partial f/\partial x$, $\partial f/\partial y$, $\partial f/\partial z$.

### 7.4 Geri geçiş ve zincir kuralı

Geri yayılım zincir kuralını kullanarak bu türevleri iteratif olarak, adım adım hesaplar:

1. $\dfrac{\partial f}{\partial f} = 1$.
2. $\dfrac{\partial f}{\partial z} = q = 3$.
3. $\dfrac{\partial f}{\partial q} = z = -4$. Gradyanlar yukarıdan aşağıya, geriye doğru hesaplana hesaplana gider.
4. $\dfrac{\partial f}{\partial y} = \dfrac{\partial f}{\partial q}\cdot\dfrac{\partial q}{\partial y} = (-4)\cdot 1 = -4$. Burada daha önce hesaplanmış $\partial f/\partial q$ yeniden kullanılır.
5. $\dfrac{\partial f}{\partial x} = \dfrac{\partial f}{\partial q}\cdot\dfrac{\partial q}{\partial x} = (-4)\cdot 1 = -4$ (ara adım eklendi).

Sonuçlar python ile doğrulandı: $q=3$, $f=-12$, $\partial f/\partial x = \partial f/\partial y = -4$, $\partial f/\partial z = 3$.

### 7.5 Terimler

$\dfrac{\partial f}{\partial y} = \dfrac{\partial f}{\partial q}\dfrac{\partial q}{\partial y}$ çarpımında:

- **Upstream gradient (yukarıdan gelen gradyan):** $\partial f/\partial q$, düğüme çıkıştan gelen türev.
- **Local gradient (yerel gradyan):** $\partial q/\partial y$, düğümün kendi girişine göre türevi.
- **Downstream gradient (aşağıya giden gradyan):** çarpımın sonucu; bir önceki düğüm için upstream gradyan olur.

Analitik kısım hep basittir, çünkü yalnız yerel türevlere bakılır. Bir kez hesaplanan türev bellekte tutulur ve sonraki adımda yeniden hesaplanmadan kullanılır; bu yüzden yöntem oldukça hızlı çalışır.

### 7.6 Daha karmaşık örnek ve sigmoid düğümü

Slaytta daha karmaşık bir örnek, sigmoid fonksiyonunu içeren bir graf da gösterildi. Yine önce ileri geçiş hesaplanır, sonra geriye doğru adım adım gidilir. Bu yaklaşımın güzel bir tarafı vardır: grafın bir parçasının sigmoid fonksiyonu olduğu biliniyorsa ve sigmoidin analitik türevi biliniyorsa, o ara düğümler kaldırılıp yerine tek bir sigmoid düğümü konabilir ve onun türevi kullanılabilir.

<!-- BELİRSİZ: Sigmoid örneğinin graf değerleri ve slayttaki türev formülü incelenen karelerde görünmedi. -->

> **Ek bilgi (derste anlatılmadı):** Sigmoidin türevi kendisi cinsinden yazılabilir: $\dfrac{d\sigma(x)}{dx} = (1-\sigma(x))\,\sigma(x)$. Bu nedenle ileri geçişte hesaplanan $\sigma(x)$ değeri geri geçişte doğrudan kullanılabilir.

## 8. Gradyan Akışındaki Kalıplar

Gradyanlar akarken bazı durumlarla çok sık karşılaşılır; bunlara ad verilmiş ve nasıl çalıştıkları incelenmiştir (ekrandan, 00:55:00):

| Kapı | Adı | İleri geçiş (slayt) | Geri geçiş (slayt) |
|---|---|---|---|
| Toplama (add) | gradyan dağıtıcı | $3 + 4 = 7$ | upstream 2, iki girişe de 2 |
| Çarpma (mul) | "swap multiplier" | $2 \times 3 = 6$ | upstream 5; birinci girişe $5\cdot3 = 15$, ikinciye $2\cdot5 = 10$ |
| Kopyalama (copy) | gradyan toplayıcı | 7 iki kola kopyalanır | kollardan 4 ve 2 gelir, girişe $4+2 = 6$ |
| Maksimum (max) | gradyan yönlendirici | $\max(4, 5) = 5$ | upstream 9; 5'li girişe 9, 4'lü girişe 0 |

- Toplama kapısı upstream gradyanı aynen aşağıya dağıtır.
- Çarpma kapısında her girişin gradyanı, upstream gradyan ile diğer girişin değerinin çarpımıdır; çarpanların yeri değişmiş olur.
- Kopyalama kapısı ileri geçişte bir değeri iki kola kopyalar; geri geçişte kollardan gelen gradyanlar toplanır.
- Maksimum kapısında gradyan yalnız ileri geçişte büyük olan girişe geçer; diğer girişin gradyanı 0 olur. Yani gradyan yönlendirilir.

Hoca bunun gradyan işinin temeli olduğunu söyledi. Gradyanların nasıl aktığı sinir ağı tasarımında çok önemlidir: gradyanlar patlıyor mu (exploding gradients), sönüp yok oluyor mu (vanishing gradients), bir kolda çok akarken başka bir yerde hiç akmıyor mu? Hocanın gözlemine göre mimarilerin birçoğu gradyan akışını düzenlemeye çalışır; bunlar ileride mimarilerde görülecektir.

> **Hocanın vurgusu:** Gradyanların nasıl aktığı sinir ağı tasarımında çok önemlidir.

## 9. Modüler Uygulama

### 9.1 Numpy ile iki katmanlı ağ

Numpy ile iki katmanlı bir ağın tam eğitimi yaklaşık 20 satırda yazılabilir (ekrandan, 00:30:00):

```python
import numpy as np
from numpy.random import randn

N, D_in, H, D_out = 64, 1000, 100, 10
x, y = randn(N, D_in), randn(N, D_out)
w1, w2 = randn(D_in, H), randn(H, D_out)

for t in range(2000):
  h = 1 / (1 + np.exp(-x.dot(w1)))
  y_pred = h.dot(w2)
  loss = np.square(y_pred - y).sum()
  print(t, loss)

  grad_y_pred = 2.0 * (y_pred - y)
  grad_w2 = h.T.dot(grad_y_pred)
  grad_h = grad_y_pred.dot(w2.T)
  grad_w1 = x.T.dot(grad_h * h * (1 - h))

  w1 -= 1e-4 * grad_w1
  w2 -= 1e-4 * grad_w2
```

Slayttaki bölümler: ağın tanımı (ilk satırlar), ileri geçiş (sigmoid gizli katman, kare hata kaybı), analitik gradyanların hesabı ve ağırlıkların güncellenmesi. Bu örnekte bias ve ReLU yerine sigmoid kullanılmıştır. İleri geçişten sonra gradyanlar hesaplanır; amaç doğru $W$'ları bulmak olduğundan gradyanlar yardımıyla $W$'lar biraz değiştirilir, yani gradyan inişi yapılır (son iki satır).

### 9.2 Düğüm sınıfları ve PyTorch

Adımları alt alta yazmak yerine yazılım mühendisliği açısından daha modüler bir yapı kurulabilir. PyTorch böyle yapar: örneğin çarpma için bir sınıf vardır ve her işlemin bir `forward` ve bir `backward` metodu vardır. İleri geçişte geri geçiş için gereken değerler saklanır. Düğümler iyi kodlanırsa birleştirilerek çok büyük sistemler kurulabilir.

PyTorch'ta bu tarz pek çok düğüm (işlem) tanımlanmıştır. Slaytta sigmoid uygulamasına bakılmıştır: hız için altyapıda C++ kullanılmış, forward ve backward farklı yerlerde tanımlanmıştır, ama mantık aynıdır.

## 10. Vektörlerle ve Matrislerle Geri Yayılım

### 10.1 Vektör türevleri

Skalerlerle geri yayılım kolaydır, ama fonksiyonlarda vektörler ve matrisler çarpılır. Önce türev kavramları hatırlanır (ekrandan, 01:00:00):

| Durum | Uzaylar | Türev | Anlamı |
|---|---|---|---|
| Skalerden skalere | $x \in \mathbb{R}, y \in \mathbb{R}$ | sıradan türev, $\frac{\partial y}{\partial x} \in \mathbb{R}$ | $x$ biraz değişirse $y$ ne kadar değişir? |
| Vektörden skalere | $x \in \mathbb{R}^N, y \in \mathbb{R}$ | gradyan, $\frac{\partial y}{\partial x} \in \mathbb{R}^N$, $\left(\frac{\partial y}{\partial x}\right)_n = \frac{\partial y}{\partial x_n}$ | $x$'in her elemanı biraz değişirse $y$ ne kadar değişir? |
| Vektörden vektöre | $x \in \mathbb{R}^N, y \in \mathbb{R}^M$ | Jacobian, $\frac{\partial y}{\partial x} \in \mathbb{R}^{N\times M}$, $\left(\frac{\partial y}{\partial x}\right)_{n,m} = \frac{\partial y_m}{\partial x_n}$ | $x$'in her elemanı biraz değişirse $y$'nin her elemanı ne kadar değişir? |

Gradyanın her bileşeni, çıktının o giriş bileşenine göre türevidir. Hem giriş hem çıkış vektörse türev bir matrise, Jacobian'a dönüşür; hoca bunu her çıkış bileşeninin gradyanının alınıp alt alta dizilmesi gibi düşündürdü. Bileşenlerin içine bakıldığında hem gradyanda hem Jacobian'da yine sıradan skaler türevlerle karşılaşılır; bunlar skaler türevlerin vektör ya da matris halinde düzenlenmesidir.

### 10.2 Vektörlerle geri yayılım

Bir $f$ düğümüne $D_x$ boyutlu $x$ ve $D_y$ boyutlu $y$ girer, $D_z$ boyutlu $z$ çıkar (ekrandan, 01:20:00). Kayıp $L$ yine skalerdir. Bu yüzden:

- Upstream gradyan $\partial L/\partial z$ bir vektördür ve $z$'nin boyutundadır ($D_z$). Anlamı: $z$'nin her elemanı $L$'yi ne kadar etkiler?
- Downstream gradyanlar $\partial L/\partial x$ ve $\partial L/\partial y$, $x$ ve $y$'nin boyutundadır.
- Yerel gradyanlar $\partial z/\partial x$ ve $\partial z/\partial y$ Jacobian matrisleridir.

$$\frac{\partial L}{\partial x} = \frac{\partial z}{\partial x}\frac{\partial L}{\partial z}, \qquad \frac{\partial L}{\partial y} = \frac{\partial z}{\partial y}\frac{\partial L}{\partial z}$$

### 10.3 ReLU örneği ve örtük çarpım

Aktivasyon olarak ReLU kullanılınca bazı basitleşmeler olur (ekrandan, 01:25:00). Girişte 4 boyutlu $x$, çıkışta eleman eleman $f(x) = \max(0, x)$ vardır:

| $x$ | $z = \max(0,x)$ | upstream $\partial L/\partial z$ | $\partial L/\partial x$ |
|---|---|---|---|
| 1 | 1 | 4 | 4 |
| -2 | 0 | -1 | 0 |
| 3 | 3 | 5 | 5 |
| -1 | 0 | 9 | 0 |

Negatif değerler sıfır olur, pozitifler aynen kalır. İçerideki Jacobian $\partial z/\partial x$ şöyledir:

$$\frac{\partial z}{\partial x} = \begin{bmatrix} 1 & 0 & 0 & 0 \\ 0 & 0 & 0 & 0 \\ 0 & 0 & 1 & 0 \\ 0 & 0 & 0 & 0 \end{bmatrix}$$

Bir çıkış bileşenini yalnız karşılık gelen giriş bileşeni etkiler; diğer bileşenlerin etkisi yoktur. Bu yüzden köşegen dışındaki bütün elemanlar sıfırdır, sıfır olmayanlar ise (pozitif girişlerde) 1'dir. Jacobian ile upstream gradyan çarpılınca yapılan iş, pozitif girişlere karşılık gelen upstream bileşenleri seçmektir; köşegen bir sütun vektörüne çevrilip bileşen bileşen çarpım yapılmış olur. Sonuç python ile doğrulandı: $[4, 0, 5, 0]$.

Modern ağlarda bileşen sayısı çok olduğu için Jacobian çok büyüktür; Jacobian çarpımını sıradan matris çarpımıyla yapmak çok zaman alır. Bunun farkında olup köşegeni bir vektör olarak alıp bileşen çarpımı yapmak çok daha hızlıdır. Slayttaki ifadeyle: Jacobian seyrektir, köşegen dışı hep sıfırdır; Jacobian asla açıkça kurulmamalı, onun yerine örtük çarpım (implicit multiplication) kullanılmalıdır.

<!-- BELİRSİZ: Altyazıda hoca Jacobian'ı açıkça kurmaya ve kurmadan çarpmaya ikisine de "eksplisit" diyor; slayttaki doğru terim açık (explicit) kurma ile örtük (implicit) çarpımdır. -->

### 10.4 Matrislerle (tensörlerle) geri yayılım

Matris iki boyutludur; üç, dört ya da daha çok boyutlu yapılara tensör denir. Şimdi $x$ bir $D_x\times M_x$ matrisi, $y$ bir $D_y\times M_y$ matrisi, çıktı $z$ bir $D_z\times M_z$ matrisidir. $L$ hâlâ skalerdir; bu yüzden upstream gradyan $z$'nin boyutunda ($D_z\times M_z$), downstream gradyanlar da $x$ ve $y$'nin boyutundadır.

Yerel gradyanlar yine Jacobian matrisleridir, ama bir boyutları girişin toplam eleman sayısı ($D_x M_x$), diğer boyutları çıkışın toplam eleman sayısı ($D_z M_z$) kadardır. Çünkü çıkış matrisinin her bileşeninin giriş matrisinin her bileşenine göre türevini içerirler.

### 10.5 Matris çarpımı örneği

Slayttaki örnek (ekrandan, 01:30:00): $x$ bir $N\times D$ matrisi ($2\times3$), $w$ bir $D\times M$ matrisi ($3\times4$), çıktı $y = xw$ bir $N\times M$ matrisi ($2\times4$):

$$y_{n,m} = \sum_d x_{n,d}\, w_{d,m}$$

$$x = \begin{bmatrix} 2 & 1 & -3 \\ -3 & 4 & 2 \end{bmatrix},\quad w = \begin{bmatrix} 3 & 2 & 1 & -1 \\ 2 & 1 & 3 & 2 \\ 3 & 2 & 1 & -2 \end{bmatrix},\quad \frac{\partial L}{\partial y} = \begin{bmatrix} 2 & 3 & -3 & 9 \\ -8 & 1 & 4 & 6 \end{bmatrix}$$

Slaytta çıktı $y = \begin{bmatrix} 13 & 9 & -2 & -6 \\ 5 & 2 & 17 & 1 \end{bmatrix}$ olarak verilmiştir. Hoca önce sütun sayısını 3 diye okuyup çıktı boyutunu yanlış yorumladığını, $w$'nin 4 sütunlu olduğunu düzeltti; çıktı $2\times4$'tür.

> **Ders sonrası not:** Slayttaki $x$ ve $w$ ile $y = xw$ python ile hesaplandığında $\begin{bmatrix} -1 & -1 & 2 & 6 \\ 5 & 2 & 11 & 7 \end{bmatrix}$ çıkıyor; slayttaki $y$ değerleri (13, 9, ...) büyük olasılıkla slayttaki bir hatadır. Örneğin amacı (boyutlar ve hangi elemanın neyi etkilediği) bundan etkilenmez.

Jacobian boyutları (01:30:41 civarı):

- $\partial y/\partial x$: $x$'in 6 elemanı, $y$'nin 8 elemanı var; Jacobian $6\times8 = 48$ eleman.
- $\partial y/\partial w$: $w$'nin $3\cdot4 = 12$ elemanı, $y$'nin 8 elemanı var; Jacobian $12\times8 = 96$ eleman.

Daha büyük bir ağda örneğin $N = 64$, $D = M = 4096$ olabilir. O zaman tek bir matris çarpımının Jacobian'ı 256 GB bellek ister (python ile doğrulandı: $(64\cdot4096)^2$ eleman, eleman başına 4 bayt, $2^{30}$ ile bölünce 256). Sıradan bir bilgisayarda bu kadar bellek bulunmadığından Jacobian kurulmadan örtük çalışmak zorunludur: Jacobian çarpımının her elemanının nasıl oluştuğu düşünülüp eleman eleman hesaplanmalıdır.

### 10.6 Jacobian kurmadan türev

Slayttaki soru (ekrandan, 01:35:00): $x$'in tek bir elemanı $y$'nin hangi kısımlarını etkiler? Cevap: $x_{n,d}$ yalnız $y$'nin $n$. satırını ($y_{n,:}$) etkiler. Örneğin $x$'in birinci satırındaki bir eleman matris çarpımında yalnız $y$'nin birinci satırı hesaplanırken kullanılır ($w$'nin ilgili satırıyla çarpılır). Bu yüzden $L$'nin bu elemana göre türevinde de yalnız $\partial L/\partial y$'nin birinci satırı rol oynar:

$$\frac{\partial L}{\partial x_{n,d}} = \sum_m \frac{\partial L}{\partial y_{n,m}}\,\frac{\partial y_{n,m}}{\partial x_{n,d}} = \sum_m \frac{\partial L}{\partial y_{n,m}}\, w_{d,m}$$

Böylece Jacobian kurulmadan bileşenleri tek tek hesaplanabilir. Bunlar matris biçiminde toplanınca:

$$\frac{\partial L}{\partial x} = \frac{\partial L}{\partial y}\, w^T \quad (N\times D), \qquad \frac{\partial L}{\partial w} = x^T\, \frac{\partial L}{\partial y} \quad (D\times M)$$

$\partial L/\partial y$ zaten upstream'den doğrudan gelir. İki matris birbiriyle çarpılarak Jacobian atlanmış ve downstream gradyanlar bulunmuş olur. Aynı yaklaşım toplama, kopyalama gibi diğer önemli işlemler için de matrisler üzerinden düşünülerek türetilebilir ve doğrudan kullanılabilir.

> **Ek bilgi (derste anlatılmadı):** Slayttaki değerlerle bu formüller uygulandığında (python ile) $\partial L/\partial x = \begin{bmatrix} 0 & 16 & -9 \\ -24 & 9 & -30 \end{bmatrix}$ bulunur. Formülün boyut kontrolü kolaydır: $\partial L/\partial x$ her zaman $x$ ile, $\partial L/\partial w$ her zaman $w$ ile aynı boyutta olmalıdır.

## 11. Evrişimli Sinir Ağlarına Giriş

Bu bölümle sinir ağlarına giriş tamamlandı ve evrişimli sinir ağlarına (Convolutional Neural Networks, CNN) geçildi. Şimdiye kadar doğrusal sınıflayıcı, optimizasyon, sinir ağları ve matris/vektörlerle geri yayılım görülmüştü. Yeni ağları zenginleştirecek yapılar evrişim katmanı (convolution layer) ve havuzlama katmanıdır (pooling layer). CNN'ler doğrudan görüntüler için tasarlanmıştır.

Görüntü tanıma ve sınıflandırma üzerine CNN'lerden çok önce de çalışmalar vardı. Öne çıkan bir yaklaşımda görüntüden küçük yamalar (patch) alınır, bu yamalardan öznitelik çıkarılır ve yamaların konumları modellenirdi. CNN'ler de aslında yamalar üzerinden çalışır; bu yaklaşım bir anlamda sinir ağı altyapısına taşınmıştır.

Tarihçe açısından 2020'ye kadar CNN'ler hemen her bakımdan en iyi sonucu veren ağlardı. 2021'den itibaren Transformer'lar öne çıkmaya başladı; bunlar ileride (CS231n "Lecture 8") görülecek. Ancak oraya giden yolda CNN'ler vardır.

## 12. Evrişim Katmanı

### 12.1 Tam bağlantılı katman ile karşılaştırma

Tam bağlantılı katmanda görüntü tek bir vektöre çevrilir (örneğin 3072 piksellik bir vektör), bir ağırlık matrisiyle çarpılır, sonuç bir aktivasyon fonksiyonundan geçirilir ve 10 sınıfın skorları elde edilir.

### 12.2 Filtre ve aktivasyon haritası

Evrişim katmanında filtreler vardır. Görüntü $32\times32\times3$, filtre $5\times5\times3$ olsun. Filtre görüntü üzerinde kaydırılır; her konumda karşılık gelen bileşenler çarpılıp toplanır ve tek bir sonuç verir. Sonra filtre bir yana kayar ve işlem tekrarlanır. Böylece görüntüden yeni bir görüntü elde edilir; bu yeni görüntüye aktivasyon haritası (activation map) denir.

Evrişim sırasında boyutta biraz kayıp olur: $32\times32$ giriş $28\times28$ olur. Derinlik ise filtrenin derinliği girişinkiyle aynı (3) olduğu için 1'e düşer; aktivasyon haritası $28\times28\times1$'dir.

<!-- BELİRSİZ: Altyazıda hoca filtreyi bir yerde "3'e 3'lük" diyor; slayttaki filtre 5x5x3'tür, derinliğin 3 olduğu kastediliyor olmalı. -->

Başka bir filtre başka bir aktivasyon haritası verir. 6 farklı filtre gezdirilirse 6 aktivasyon haritası elde edilir; bu, bir sonraki katman için yeni "görüntü" olur ve işlemeye devam edilir. Bias burada da vardır: 6 filtre için 6 boyutlu bir bias vektörü bulunur; evrişimden sonra her filtrenin bias değeri eklenir.

### 12.3 Toplu işlem ve dört boyutlu tensörler

İki görüntü olduğunu düşünelim; her biri için 6 çıktı kanalı oluşur. Bir görüntü yığını (batch) bir çıktı yığını verir (ekrandan, 02:00:00):

| Nesne | Boyut |
|---|---|
| Görüntü yığını | $2\times3\times32\times32$ |
| Filtreler | $6\times3\times5\times5$ |
| Bias vektörü | 6 |
| Çıktı yığını | $2\times6\times28\times28$ |

Görüntü üç boyutluydu (iki uzamsal boyut ve renk için bir kanal boyutu). Yığın sayısı yüzünden bir boyut daha girer ve dört boyutlu bir tensör olur. Çıktı da filtreler de dört boyutlu tensörlerdir. Boyutların adları:

- Giriş: $N$ (yığındaki görüntü sayısı), $C_{in}$ (giriş kanal sayısı; renkli görüntüde 3), $H$, $W$ (yükseklik, genişlik).
- Filtre: $C_{out}$ (kaç kanal çıktı isteniyor; örnekte 6), $C_{in}$ (girişle aynı olmalı), $K_h$, $K_w$ (filtre boyutu).
- Çıktı: $N$ girişle aynıdır (2 görüntü girerse 2 çıktı çıkar); çıktıdaki $H$ ve $W$ girişteki $H$, $W$'ye eşit değildir ama onlarla ilişkilidir.

Ağı katman katman kurarken bu boyutların birbirine uyması gerekir: bir katmanın çıktısı neyse, bir sonrakinin girişi ona uygun olmalıdır.

### 12.4 Evrişim katmanlarının dizilmesi

Bir CNN, evrişim katmanlarının art arda konmasıyla oluşur. Aralarda aktivasyon fonksiyonları kullanılır: evrişim yapılır, sonuç ReLU'dan geçirilir, ardından bir sonraki katman gelir. ReLU yeni bir katman sayılmaz; katmanın yaptığı bir iştir ve her bileşen ayrı ayrı ReLU'dan geçirilir.

## 13. Evrişim Filtreleri Ne Öğrenir?

Doğrusal sınıflayıcıda her sınıfın $W$ satırı görselleştirildiğinde, o sınıfın ortalama görüntüsüne benzeyen bir şablon öğrendiği görülmüştü (MLP: bütün görüntü şablonlarından oluşan bir banka; ekrandan, 02:05:00). Benzer analizler evrişimli ağlar için de yapılmıştır.

Evrişimli ağda $W$ filtrelerdir. Hoca bunun bir kafa karışıklığı olabildiğini söyledi: evrişimli ağın neyi optimize ettiği, neyi değiştirdiği, neyi öğrendiği sorusunun cevabı, ideal filtre ve bias değerleridir.

> **Hocanın vurgusu:** Evrişimli ağ filtre ve bias değerlerini öğrenir.

Filtreler görselleştirildiğinde:

- Son katmanlara doğru filtreler görüntülere benzer şekiller alır; bir anlamda arabayı tanıyan, kuşu tanıyan filtreler ortaya çıkar.
- İlk katmanlardaki filtreler basit öznitelik çıkarıcılara dönüşür. Sinir ağlarından önce bu işler kenar bulma (edge detection), nokta bulma, Harris noktaları, Hessian blobları, Gabor filtreleri ve Sobel kenar bulucusu gibi yöntemlerle yapılırdı. İlk katman filtrelerinin bazıları art arda kenarlara benzeyen Gabor filtrelerine, bazıları Sobel gibi kenar bulma filtrelerine çok benzer.
- Daha derin ağlarda görselleştirmek zorlaşır. Başta basit kenar ve noktalar vardır; ileri katmanlarda örneğin gözleri bulan daha karmaşık filtreler ortaya çıkar. Aşağıdan yukarıya gidildikçe filtrelerin öğrendiği şeyler karmaşıklaşır.

## 14. Uzamsal Boyutlar, Dolgu, Algı Alanı ve Adım

### 14.1 Uzamsal boyutlar ve dolgu

Kanal boyutu bir kenara bırakılıp yalnız uzamsal boyutlara ($x$ ve $y$) bakılsın. Giriş $7\times7$, filtre $3\times3$ olsun. Filtrenin ortası her çıktı konumu gibi düşünülürse, giriş görüntüsünün kenarları için çıktı alınamaz. Bu yüzden $7\times7$ giriş $5\times5$ çıktıya dönüşür; çıktı biraz küçülür.

Çözüm olarak filtre uygulanmadan önce giriş dolgu (padding) ile büyütülür; böylece küçüldüğünde yine $7\times7$ olur.

> **Ek bilgi (derste anlatılmadı):** Giriş boyutu $W$, çekirdek boyutu $K$, dolgu $P$ ve adım $S$ için çıktı boyutu $(W - K + 2P)/S + 1$ formülüyle bulunur. $7\times7$ giriş, $K=3$, $P=0$, $S=1$ için $5$; $32$, $K=5$, $P=0$ için $28$; $32$, $K=5$, $P=2$ için $32$ çıkar. Boyutu korumak için adım 1'de $P = (K-1)/2$ seçilir.

### 14.2 Algı alanı

Çıkıştaki her hücre girişte belirli bir alandan elde edilir; katman tam bağlantılı değildir. Bu alana algı alanı (receptive field) denir. Slayttaki tanım (ekrandan, 02:10:00): çekirdek boyutu $K$ olan evrişimde çıktıdaki her eleman girişteki $K\times K$'lık bir algı alanına bağlıdır.

Evrişimli ağlarda bu katmanlar art arda konulduğu için her çıkışın geriye doğru nereden elde edildiği izlenebilir: bir çıkış hücresi bir önceki katmanda bir alana, o alandaki hücreler de daha önceki katmanda daha geniş bir alana bağlıdır. Sonuçta bu hücre girişteki daha büyük bir alanın tamamını "görmüş" olur. Slaytta bunun için bir formül verildi.

<!-- BELİRSİZ: Algı alanının katman sayısıyla büyümesini veren slayt formülü altyazıda okunmadı ve incelenen karelerde görünmedi. -->

Algı alanından söz ederken neyin kastedildiğine dikkat etmek gerekir: bir önceki katmandaki alan mı, en baştaki girişteki alan mı?

### 14.3 Adımlı evrişim

Küçük filtre kullanılırken görüntüler büyüdükçe, çıktıdaki her pikselin girişteki her pikselden etkilenmesi isteniyorsa katman sayısının artırılması gerekir. Bunun için bazı çözümler vardır; örneğin adımlı evrişimde (strided convolution) filtre ikişer ikişer atlar (stride 2, kaydırma 2 piksel). Bunun matematiği biraz farklıdır: kaydırma arttığı için çıktı daha da küçülür.

## 15. Parametre ve İşlem Sayısı

Hoca bu tür soruların önemli olduğunu, hesaplamaların yapılabilmesi gerektiğini söyledi. Örnek (ekrandan, 02:15:00):

- Giriş hacmi: $3\times32\times32$
- 10 adet $5\times5$ filtre, adım 1, dolgu 2

**Çıktı boyutu:** dolgu 2 ile uzamsal boyut korunur, 10 filtre 10 kanal verir: $10\times32\times32$. Çıktıdaki eleman sayısı $10\cdot32\cdot32 = 10.240$'tır.

**Öğrenilebilir parametre sayısı:** öğrenilen parametreler filtreler ve bias'lardır.

- Filtre başına: $3\cdot5\cdot5 + 1 = 75 + 1 = 76$ (1 bias için).
- 10 filtre: $10\cdot76 = 760$.

**Çarpma-toplama sayısı:** çıktının her elemanı bir filtre ile karşılık gelen giriş bölgesinin iç çarpımından gelir; bu $3\cdot5\cdot5 = 75$ çarpma demektir. Bias toplaması ihmal edilmiştir. Toplam: $10.240\cdot75 = 768.000$ çarpma-toplama işlemi.

Bütün sayılar python ile doğrulandı.

Parametre sayısı önemlidir: ne kadar çok parametre varsa ağ o kadar güçlüdür, ama eğitimi o kadar yavaş olur ve o kadar çok veri gerekir. İşlem sayısı da önemlidir; eğitilebilir kalması için işlem sayısı düşük tutulmaya çalışılır. Mimari tasarlanırken kaç öğrenilebilir parametre ve kaç hesaplama adımı olduğunu bilmek, ağın eğitiminin ne kadar zor ve karmaşıklığının ne olduğu hakkında fikir verir.

> **Hocanın vurgusu:** Verilen giriş boyutları için kaç işlem gerektiği ve kaç parametre olduğu hesaplanabilmelidir.

## 16. PyTorch'ta Evrişim Katmanı ve Diğer Boyutlar

PyTorch'ta evrişim doğrudan vardır (ekrandan, 02:20:00):

```python
torch.nn.Conv2d(in_channels, out_channels, kernel_size, stride=1, padding=0,
                dilation=1, groups=1, bias=True, padding_mode='zeros',
                device=None, dtype=None)
```

Parametreler dersteki gösterime çok benzer: `in_channels` $C_{in}$, `out_channels` $C_{out}$'tur; `stride` adım, `padding` dolgudur. `dilation` ve `groups` derste işlenmedi (slaytta da "We didn't talk about groups or dilation" yazar). `bias` bias kullanılıp kullanılmayacağını belirtir. `padding_mode`: dolgu her zaman sıfırla yapılmayabilir, başka stratejiler de vardır. `device` GPU ya da CPU'yu, `dtype` veri tipini belirtir.

Slayttaki tanım: giriş boyutu $(N, C_{in}, H, W)$ ve çıktı boyutu $(N, C_{out}, H_{out}, W_{out})$ olan katmanın çıktısı

$$\text{out}(N_i, C_{out_j}) = \text{bias}(C_{out_j}) + \sum_{k=0}^{C_{in}-1} \text{weight}(C_{out_j}, k) \star \text{input}(N_i, k)$$

Şimdiye kadar iki boyutlu evrişim görüldü, ama evrişim genel bir işlemdir: bir ve üç boyutlu evrişim de tanımlanabilir. Genel fikir aynıdır: bir filtre nesnenin üzerine konur, karşılık gelen yerler çarpılıp toplanır (iç çarpım), sonuç bir sonraki katmana yazılır ve filtre kaydırılır.

## 17. Havuzlama Katmanları ve Öteleme Eşdeğişkenliği

### 17.1 Havuzlama

Doğrudan evrişim olmayan ama çok kullanılan, boyutu indirgeyen ve dayanıklılık (robustness) veren bir başka katman havuzlama (pooling) katmanıdır. En basit haliyle $224\times224$'lük bir girişte satırların biri alınıp biri bırakılır, sütunlarda da aynısı yapılır; boyutlar $224$'ten $112$'ye düşer. Hoca slaytta boyutların karıştırıldığını, örneğin bir yerde $224$ olması gerektiğini, alttaki gösterimin ise doğru anlattığını söyledi.

Daha gelişmiş biçimde bir çekirdek tanımlanır, örneğin $2\times2$. Çekirdek görüntü üzerinde gezdirilir; adım genelde çekirdeğin iki konumu çakışmayacak şekilde ayarlanır. Maksimum havuzlamada (max pooling) çekirdeğin içindeki en büyük değer alınır. Slayttaki örnek (ekrandan, 02:25:00; tek derinlik dilimi, $2\times2$ çekirdek, adım 2):

$$\begin{bmatrix} 1 & 1 & 2 & 4 \\ 5 & 6 & 7 & 8 \\ 3 & 2 & 1 & 0 \\ 1 & 2 & 3 & 4 \end{bmatrix} \longrightarrow \begin{bmatrix} 6 & 8 \\ 3 & 4 \end{bmatrix}$$

Sol üst pencerede $\{1,1,5,6\}$'nın en büyüğü 6, sağ üstte $\{2,4,7,8\}$'in en büyüğü 8, sol altta $\{3,2,1,2\}$'nin en büyüğü 3, sağ altta $\{1,0,3,4\}$'ün en büyüğü 4'tür (python ile doğrulandı). Benzer şekilde ortalama havuzlama (average pooling) da tanımlanabilir: pencere içindeki değerlerin ortalaması alınır.

Havuzlamanın güzellikleri:

- Küçük uzamsal kaymalara ($x$ ve $y$ yönünde) karşı değişmezlik verir: görüntü hafifçe kaydırıldığında sonuç çok değişmez, çünkü 6 pencere içinde nerede olursa olsun en büyük değerdir.
- Öğrenilecek yeni parametre eklemez; öğrenilmesi gereken bir çekirdek içeriği yoktur.

Bu katmanlarda da boyutlar önemlidir.

### 17.2 Öteleme eşdeğişkenliği

Slayttaki "translation equivariance" kavramı: önce evrişim (ve havuzlama) alıp sonra ötelemek ile önce öteleyip sonra evrişim (ve havuzlama) almak aynı sonuca götürür. Nesnenin yeri değişebilir, ama içeriğinin temsili değişmez. Bu güzel bir özelliktir, çünkü görüntülerin öznitelikleri konumdan bağımsız olmalıdır: aynı nesne parçası görüntünün her yerinde aynı parçadır.

Hoca, slaytların yıldan yıla değiştiğini ve eski slaytların ek (appendix) bölümüne konduğunu, isteyenin bakabileceğini söyledi. Sonraki slayt dosyasındaki CNN mimarileri bir sonraki derse bırakıldı.

## Örnek Sorular

**Soru 1** (ekrandan, 02:15:00; derste sözlü olarak da soruldu, 02:13:25): Giriş hacmi $3\times32\times32$, adım 1 ve dolgu 2 olan 10 adet $5\times5$ filtre kullanılıyor. Çıktı hacminin boyutu nedir? Kaç öğrenilebilir parametre vardır? Kaç çarpma-toplama işlemi gerekir?

> **Çözüm (derste verildi):** Çıktı $10\times32\times32$ (10.240 eleman). Filtre başına parametre $3\cdot5\cdot5+1 = 76$, toplam $10\cdot76 = 760$. Her çıktı elemanı 75 çarpma ister: $10.240\cdot75 = 768.000$ çarpma-toplama (bias ihmal edildi).

**Soru 2** (ekrandan, 01:35:00): $y = xw$ matris çarpımında ($x$: $N\times D$, $w$: $D\times M$) $x$'in tek bir elemanı $y$'nin hangi kısımlarını etkiler? Buradan $\partial L/\partial x$ nasıl bulunur?

> **Çözüm (derste verildi):** $x_{n,d}$ yalnız $y$'nin $n$. satırını etkiler. Bu yüzden $\dfrac{\partial L}{\partial x_{n,d}} = \sum_m \dfrac{\partial L}{\partial y_{n,m}} w_{d,m}$; matris biçiminde $\partial L/\partial x = (\partial L/\partial y)\,w^T$. Benzer şekilde $\partial L/\partial w = x^T(\partial L/\partial y)$.

**Soru 3** (ekrandan, 00:50:00): $f(x,y,z) = (x+y)z$, $x=-2$, $y=5$, $z=-4$ için ileri geçişi yapın ve $\partial f/\partial x$, $\partial f/\partial y$, $\partial f/\partial z$'yi geri yayılımla bulun.

> **Çözüm (derste verildi):** $q = 3$, $f = -12$. $\partial f/\partial z = q = 3$, $\partial f/\partial q = z = -4$, $\partial f/\partial x = \partial f/\partial y = -4\cdot1 = -4$.

**Soru 4** (derste sözlü, 02:04:34): Evrişimli bir sinir ağı neyi öğrenir, neyi optimize eder?

> **Çözüm (derste verildi):** Filtre ağırlıklarını ve bias değerlerini öğrenir; eğitim ideal filtre ve bias değerlerini bulur.

## Dersin Toparlaması

Bu derste doğrusal sınıflayıcıdan çok katmanlı sinir ağına geçildi. Doğrusal olmayan aktivasyonun (özellikle ReLU) ağa güç kattığı, katman boyutlarının birbirine uyması gerektiği ve ağ büyüklüğünün güçlü düzenlileştirmeyle dengelenmesi gerektiği görüldü. Ağın eğitimi için gereken gradyanlar, hesaplama grafı üzerinde zincir kuralıyla adım adım çalışan geri yayılımla bulunur: her düğümde upstream gradyan yerel gradyanla çarpılır. Toplama, çarpma, kopyalama ve maksimum kapılarının gradyanı nasıl dağıttığı, ve vektör/matris durumunda Jacobian'ı açıkça kurmadan örtük çarpımla $\partial L/\partial x = (\partial L/\partial y)w^T$, $\partial L/\partial w = x^T(\partial L/\partial y)$ formüllerine nasıl ulaşıldığı incelendi.

İkinci bölümde evrişimli sinir ağlarına giriş yapıldı: evrişim katmanının filtreleri görüntü üzerinde kaydırarak aktivasyon haritaları üretmesi, dört boyutlu tensör boyutları, filtrelerin ilk katmanlarda kenar ve Gabor benzeri öznitelikler öğrenmesi, dolgu, algı alanı, adım, parametre ve işlem sayısı hesabı, PyTorch `Conv2d` katmanı ve havuzlama katmanları ele alındı. CNN mimarileri bir sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
