# Ders 1 Genişletilmiş Notu: Doğrusal Sınıflayıcılarla Görüntü Sınıflandırma, Düzenlileştirme ve Optimizasyon

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kaynağı
- 2. Görüntü Sınıflandırma Problemi
- 3. En Yakın Komşu ve K-En Yakın Komşu Sınıflayıcı
- 4. Hiperparametreler ve Veri Bölme
- 5. Doğrusal Sınıflayıcı
- 6. Kayıp Fonksiyonu ve Softmax Sınıflayıcı
- 7. Çalışma Ortamı: Jupyter Defterleri
- 8. Düzenlileştirme
- 9. Optimizasyon ve Gradyan İnişi
- 10. SGD'nin Sorunları ve Gelişmiş Optimizasyon Yöntemleri
- 11. Öğrenme Oranı Takvimleri
- 12. İkinci Derece Optimizasyon
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kaynağı

Ders, Stanford Üniversitesi'nin CS231n "Deep Learning for Computer Vision" dersinin kaynakları üzerinden yürütülür. Ekranda dersin Spring 2025 sitesi açıktı; üst menüde Schedule, Assignments, Project, Lecture Videos ve Useful Notes bölümleri görünüyordu (ekrandan, 00:10:00). Schedule bölümünde her dersin slaytları ve yanında okunabilecek materyaller, Useful Notes bölümünde ise konuları ayrıntılı anlatan yazılar vardır. Dersin güncel videoları yalnız Stanford öğrencilerine açıktır, ama eski yılların videoları YouTube'da bulunur. Hoca bu videoları takip etmeyi tavsiye etti; slaytlar yıldan yıla değişse de büyük ölçüde (hocanın tahminiyle yaklaşık %70) aynıdır.

Hoca, böyle bir kaynağın hazırlanmasının çok büyük bir emek istediğini, dersin yıllar içinde birçok öğretim üyesi tarafından geliştirildiğini belirtti. Bu kayıtta CS231n'in Lecture 2 (Image Classification with Linear Classifiers) ve Lecture 3 (Regularization and Optimization) slaytları işlendi. Hoca bu yıl slaytlardan daha hızlı geçeceğini, ayrıntıları öğrencilerin kendilerinin tekrar etmesini ve bilmedikleri terimleri araştırmasını istediğini söyledi.

## 2. Görüntü Sınıflandırma Problemi

Görüntü (imge) sınıflandırmada elimizde bir görüntü ve olası etiketlerden (label) oluşan bir küme vardır: köpek, kedi, kamyon, uçak gibi. Sınıflayıcı görüntüyü alır ve bu etiketlerden birini döndürür.

Bu iş göründüğünden zordur. Görüntü bilgisayar için yalnızca bir sayı matrisidir; bilgisayarın bu sayılardan "kedi" kavramına ulaşması gerekir. Hoca zorlukları şöyle sıraladı:

- **Bakış açısı:** Aynı kediye başka bir kamera açısından bakıldığında tüm piksel değerleri değişir.
- **Aydınlatma:** Işığın değişmesi bütün pikselleri büyük ölçüde değiştirir.
- **Arka plana karışma:** Nesne arka planla benzer renk ve dokuda olabilir.
- **Örtülme (occlusion):** Birçok görüntüde nesnenin önünde başka şeyler vardır, nesnenin yalnız küçük bir kısmı görünür.
- **Deformasyon:** Birçok nesne farklı şekillere girebilir.
- **Sınıf içi çeşitlilik:** Aynı sınıfın örnekleri birbirinden çok farklı olabilir.
- **Bağlam (context):** Yalnızca nesneye bakmak bazen yanıltıcıdır; nesnenin çevresindeki bağlamın da kullanılması gerekir.

Modern bilgisayarla görme algoritmaları bu zorlukların üstesinden gelebilmektedir. Python'da `classify_image(image)` gibi bir fonksiyon yazdığımızı düşünelim: görüntüyü alıp bir sınıf etiketi döndürecek. Bu fonksiyonun içini elle yazılmış kurallarla (hardcoded) doldurmak başarılı olmamıştır. Derin öğrenme öncesinde görüntüdeki kenarları, köşeleri bulup bunlardan sınıfa ulaşmak gibi birçok yaklaşım denenmiş, ama çok başarılı olunamamıştır.

Bunun yerine **veri güdümlü (data-driven) yaklaşım** kullanılır:

- Sınıflanacak görüntülerden ve etiketlerinden oluşan bir veri seti toplanır.
- Sınıflayıcı bu veri setiyle makine öğrenmesi algoritmalarıyla eğitilir.
- Sınıflayıcı yeni görüntülerde test edilerek ne kadar başarılı olduğu ölçülür.

Hoca, bugün başarılı olan yolun bu olduğunu vurguladı.

## 3. En Yakın Komşu ve K-En Yakın Komşu Sınıflayıcı

### 3.1 En yakın komşu sınıflayıcı

Makine öğrenmesi sınıflayıcıları içinde en basiti en yakın komşu (nearest neighbor) sınıflayıcısıdır. Eğitim aşamasında bütün veriyi hafızasına alır, yani ezberler. Tahmin aşamasında test görüntüsünü hafızadaki her görüntüyle karşılaştırır ve seçilen bir uzaklığa göre en yakın görüntünün etiketini döndürür.

Uzaklık olarak örneğin **L1 uzaklığı** kullanılabilir: test ve eğitim görüntüleri piksel piksel birbirinden çıkarılır, farkların mutlak değerleri alınır ve hepsi toplanır:

$$d_1(I_1,I_2)=\sum_p \left|I_1^p - I_2^p\right|$$

Slayttaki Python kodu şöyledir (ekrandan, 00:25:00):

```python
import numpy as np

class NearestNeighbor:
  def __init__(self):
    pass

  def train(self, X, y):
    """ X is N x D where each row is an example. Y is 1-dimension of size N """
    # the nearest neighbor classifier simply remembers all the training data
    self.Xtr = X
    self.ytr = y

  def predict(self, X):
    """ X is N x D where each row is an example we wish to predict label for """
    num_test = X.shape[0]
    # lets make sure that the output type matches the input type
    Ypred = np.zeros(num_test, dtype = self.ytr.dtype)

    # loop over all test rows
    for i in xrange(num_test):
      # find the nearest training image to the i'th test image
      # using the L1 distance (sum of absolute value differences)
      distances = np.sum(np.abs(self.Xtr - X[i,:]), axis = 1)
      min_index = np.argmin(distances) # get the index with smallest distance
      Ypred[i] = self.ytr[min_index] # predict the label of the nearest example

    return Ypred
```

> **Ek bilgi (derste anlatılmadı):** Slayttaki `xrange` Python 2'ye aittir; Python 3'te bunun yerine `range` kullanılır.

$N$ eğitim örneği varsa eğitim ne kadar hızlıdır, tahmin ne kadar hızlıdır? Eğitim $O(1)$'dir: aslında eğitim yoktur. Hocanın ifadesiyle, görüntüleriniz bir dizinde duruyorsa "al sana eğitim". Tahmin ise $O(N)$'dir, çünkü test görüntüsü her eğitim görüntüsüyle karşılaştırılmalıdır. Bir milyon görüntüyle eğitilmiş bir sınıflayıcı her soruda bir milyon karşılaştırma yapar ve çok yavaş cevap verir.

İstenen bunun tam tersidir. Eğitimin yavaş olması kabul edilebilir, çünkü önceden bir yerde yapılabilir. Ama sınıflayıcı üretim (production) sistemine konduğunda bir görüntü geldiğinde hemen cevap vermelidir.

> **Hocanın vurgusu:** Tahmin zamanında hızlı, eğitim zamanında yavaş olabilen sınıflayıcılar isteriz; en yakın komşu bu bakımdan sorunludur.

En yakın komşu aramasının hızlandırılmış hâlleri vardır: yaklaşık en yakın komşu (approximate nearest neighbor) algoritmaları aramayı oldukça hızlı yapar ve kodlanmış hâlleri mevcuttur. Hoca, bugün büyük dil modelleri (LLM) için vektörlerin birbirine uzaklığını bulmanın da bir tür en yakın komşu araması olduğunu ve bunun hızlı yapıldığını belirtti. Yine de bu yöntem görüntü sınıflandırma için ideal değildir.

### 3.2 K-en yakın komşu

Bir en yakın komşu (1-NN) yalnız tek bir komşuya bakar. K-en yakın komşuda (K-NN) $K$ tane en yakın komşu bulunur ve etiket bunların çoğunluk oyuyla (majority vote) belirlenir; örneğin 3-NN'de üç komşu, 5-NN'de beş komşu oylanır.

Nesneler iki boyutlu vektörler olarak düşünüldüğünde, sınıflayıcı düzlemi bölgelere ayırır ve bölgeler arasında sınıflama sınırları (karar sınırları) oluşur. Bu sınırlar belirlendiğinde sınıflayıcı hazır olmuş olur; K-NN'in yaptığı da aslında budur.

### 3.3 Uzaklık ölçüleri

L1 uzaklığına Manhattan uzaklığı da denir. L2 ise bildiğimiz Öklid uzaklığıdır: bileşenler birbirinden çıkarılır, her farkın karesi alınır, toplanır ve karekökü alınır:

$$d_2(I_1,I_2)=\sqrt{\sum_p \left(I_1^p - I_2^p\right)^2}$$

Slayttaki örnek (ekrandan, 00:30:00):

- L1, "kare bloklu bir şehirde sokaklar boyunca yürüme" gibi ızgara çizgileri boyunca ölçer. $O(0,0)$, $A(1,0)$, $B(0.5,0.5)$ için:
  - $d_1(O,A)=|0-1|+|0-0|=1$
  - $d_1(O,B)=|0-0.5|+|0-0.5|=0.5+0.5=1$
  - Yani $d_1(O,A)=d_1(O,B)=1$. Orijine L1 uzaklığı 1 olan noktalar köşeleri eksenler üzerinde olan bir kare (eşkenar dörtgen) çizer.
- L2, "kuş uçuşu" düz çizgi uzaklığını ölçer. $A(1,0)$ ve $B(1/\sqrt2,1/\sqrt2)$ için:
  - $d_2(O,A)=\sqrt{(0-1)^2+(0-0)^2}=1$
  - $d_2(O,B)=\sqrt{(0-1/\sqrt2)^2+(0-1/\sqrt2)^2}=\sqrt{1/2+1/2}=1$
  - Orijine L2 uzaklığı 1 olan noktalar bir çember çizer.

Hoca, farklı ölçülerin sınıflamaya etkisini gösteren slaytı büyüterek açıkladı. Manhattan uzaklığında karar sınırları yalnız dikey, yatay ya da 45 derecelik çapraz parçalardan oluşur; daha "nüanslı" sınırlara izin vermez. Öklid uzaklığında sınırlar farklı açılarda oluşabilir. Bu yüzden hangi uzaklık ölçüsünün kullanılacağı önemlidir. Bununla birlikte hoca, yeni yöntemlerde ne Öklid ne de Manhattan uzaklığının doğrudan çok kullanıldığını, ileride buna bakılacağını söyledi. Slaytlarda verilen bağlantıdan etkileşimli demolar denenebilir.

## 4. Hiperparametreler ve Veri Bölme

### 4.1 Hiperparametre nedir?

K-NN kullanırken $K$'nın 1, 3, 5 ya da 7 mi olacağı, uzaklık ölçüsünün Manhattan mı Öklid mi olacağı gibi seçimlere **hiperparametre** denir. Hangi değerin en iyi olduğu probleme ve veri setine bağlıdır; bazı verilerde biri, bazılarında diğeri iyi çalışır. Belirli bir problem üzerinde çalışılıyorsa bunlar denenerek bulunmalıdır.

### 4.2 Denemeyi nasıl yapmalı?

Slaytta üç fikir karşılaştırılır (ekrandan, 00:35:00):

- **Fikir 1:** Eğitim verisinde en iyi çalışan hiperparametreleri seç. Kötü: $K=1$ eğitim verisinde her zaman mükemmel çalışır, çünkü her eğitim örneğinin en yakın komşusu kendisidir.
- **Fikir 2:** Veriyi eğitim ve test olarak böl, test verisinde en iyi çalışanı seç. Kötü: algoritmanın yeni veride nasıl başarı göstereceği hakkında hiçbir fikir edinilemez.
- **Fikir 3:** Veriyi eğitim, doğrulama (validation) ve test olarak üçe böl; hiperparametreleri doğrulama setinde seç, en sonda test setinde değerlendir. Daha iyi.

Tavsiye edilen standart üçüncüsüdür. Model eğitim setiyle eğitilir, doğrulama setindeki sonuçlara bakılarak hiperparametreler değiştirilir. En iyi hiperparametrelerle elde edilen model en sonda test setinde bir kez çalıştırılır ve başarı o sonuçla raporlanır.

### 4.3 Çapraz doğrulama

Özellikle veri az olduğunda **çapraz doğrulama (cross validation)** kullanılır. K-katlı (K-fold) çapraz doğrulamada, örneğin 5 katta, veri (test seti ayrıldıktan sonra) beş parçaya bölünür. Her denemede katlardan biri doğrulama seti, geri kalanı eğitim seti yapılır. Deney beş kez tekrarlanır ve sonuç bu beş denemenin istatistikleriyle (ortalama, en küçük değer vb.) verilir. Derin öğrenmede veri çok büyük olduğu ve çapraz doğrulama süreyi katlarca artırdığı için pek kullanılmaz.

### 4.4 CIFAR-10 ve $K$ seçimi

CIFAR-10, bu işlere başlamak için çok bilinen bir veri setidir. İçinde 10 sınıf (uçak, otomobil, kuş, kedi, geyik, köpek, kurbağa, at, gemi, kamyon) vardır; 50.000 görüntü eğitim, 10.000 görüntü test için ayrılmıştır. Slaytta CIFAR-10 üzerinde $K$ için çapraz doğrulama yapılmış, çapraz doğrulama doğruluğu $K$'ya göre çizilmiştir; $K$'nın 7 civarında iyi sonuç verdiği görülmüştür.

### 4.5 Ham piksel uzaklığının sorunu

K-NN'de ya da diğer sınıflayıcılarda doğrudan piksel uzaklıkları kullanılmaz, çünkü pikseller çok kolay değişir. Slaytta orijinal bir yüz görüntüsünün yanında üç değiştirilmiş görüntü vardır: bir piksel kaydırılmış (shifted), üzerine renk katmanı eklenmiş (tinted) ve ağız, göz gibi bölgeleri kapatılmış (boxed). Üçü de orijinal görüntüye aynı L2 uzaklığındadır. Oysa algısal olarak kapatılmış görüntü orijinalden çok farklı görünür; bir piksel kaydırılmış görüntüde ise neredeyse hiçbir şey değişmemiştir. Yani piksel uzaklığı algıyı yansıtmaz.

Özetle K-NN üzerinden anlatılan genel yaklaşım geçerlidir: hiperparametreleri doğrulama setiyle bul, en iyi sonucu veren modeli en sonda test setinde bir kez çalıştırıp başarıyı raporla.

## 5. Doğrusal Sınıflayıcı

K-NN pek kullanılmadığı için ders doğrusal (linear) sınıflayıcılarla devam eder. Hoca, doğrusal sınıflayıcıların üzerine adım adım ekleme yaparak derin modellere kadar gidileceğini söyledi.

### 5.1 Parametrik yaklaşım

Giriş görüntüsü $x$ ve bir parametre kümesi $W$ ile bir $f(x,W)$ fonksiyonu tanımlanır; bu fonksiyon görüntünün hangi sınıfa ait olduğunu gösteren skorları verir. Doğrusal sınıflayıcıda fonksiyon, parametre matrisi ile girdi vektörünün matris çarpımıdır:

$$f(x,W)=Wx+b$$

Matris çarpımı doğrusal bir işlem olduğu için bu sınıflayıcıya doğrusal sınıflayıcı denir. İşlemciler matris çarpımını çok hızlı yapabildiği için bu yöntem hızlıdır.

Boyutlar şöyle belirlenir (ekrandan, 00:45:00):

- Görüntü $32\times32\times3$'tür (renkli olduğu için 3 kanal); toplam $32\cdot32\cdot3=3072$ sayıdır. Görüntü $3072\times1$'lik tek sütunlu bir matrise, yani bir vektöre çevrilir.
- Matris çarpımının tanımlı olması için $W$'nin 3072 sütunu olmalıdır.
- Çıktı olarak her sınıf için bir skor, yani 10 sayı istenir. Bu skor doğrudan olasılık değildir, ama o sınıfın "gücünü" gösterir. Dolayısıyla $W$'nin 10 satırı olmalıdır: $W$ $10\times3072$'dir.
- Bias $b$ çıktıya eklendiği için onun da $10\times1$ olması gerekir; matrisler bileşen bileşen toplanır.

Hoca biasın rolünü doğru benzetmesiyle açıkladı: doğrusal bir sınıflayıcı bir doğru gibidir. Bias konmazsa tüm doğrular orijinden geçer. Doğrunun merkez dışından da geçebilmesi için bias eklenir.

Doğrusal sınıflayıcılar katman katman üst üste konarak sinir ağları elde edilir. Büyük ağların sonunda bugün de doğrusal sınıflayıcılar kullanılmaktadır.

### 5.2 Cebirsel bakış ve sayısal örnek

Görselleştirmeyi kolaylaştırmak için slaytta giriş görüntüsü 4 pikselli alınmıştır ($2\times2$: üst satır 56, 231; alt satır 24, 2) ve üç sınıf vardır: kedi, köpek, gemi. Görüntü düzleştirilerek $x=[56,231,24,2]^\top$ vektörü elde edilir. $W$ 3 satır (3 sınıf) ve 4 sütundan (4 piksel) oluşur.

$W$'nin her satırı ayrı bir küçük matris gibi düşünülebilir: her sınıfın kendi ağırlık satırı ve kendi biası vardır. O sınıfın satırı görüntüyle bileşen bileşen çarpılıp toplanır, sınıfın biası eklenir ve skor elde edilir. Slayttaki değerler (ekrandan, 00:50:00):

| Sınıf | $W$ satırı | $b$ | Hesap | Skor |
|---|---|---|---|---|
| Kedi | $[0.2,\,-0.5,\,0.1,\,2.0]$ | 1.1 | $11.2-115.5+2.4+4.0+1.1$ | $-96.8$ |
| Köpek | $[1.5,\,1.3,\,2.1,\,0.0]$ | 3.2 | $84.0+300.3+50.4+0+3.2$ | $437.9$ |
| Gemi | $[0,\,0.25,\,0.2,\,-0.3]$ | $-1.2$ | $0+57.75+4.8-0.6-1.2$ | $60.75$ |

> **Ders sonrası not:** Slaytta gemi skoru 61.95 olarak yazıyor. Python ile yapılan kontrolde doğru değer $60.75$ çıktı; 61.95, büyük olasılıkla $-1.2$'lik bias eklenmeden bulunmuş değerdir. Kedi ve köpek skorları slayttakiyle aynıdır.

### 5.3 Görsel bakış

CIFAR-10 üzerinde en iyi sonucu veren ağırlıklar bulunup her sınıfın $W$ satırı yeniden $32\times32\times3$ görüntü biçimine getirilerek çizilmiştir (ekrandan, 00:50:00). Görülen şudur: en iyi sonucu veren ağırlık matrisi giriş görüntülerine benzer. Araba satırında bir araba silueti seçilir. At satırında iki başlı bir at görünür; hocanın yorumuyla, eğitim görüntülerinin bir kısmında atın başı bir yöne, bir kısmında öbür yöne baktığı için. Bu bakışa göre doğrusal sınıflayıcı, elindeki her sınıf şablonuyla giriş görüntüsünün benzerliğine bakarak skor verir.

### 5.4 Geometrik bakış

Doğrusal sınıflayıcılar hiperdüzlemler oluşturur. Hiperdüzlem, uzayı ikiye bölen doğrunun çok boyutlu karşılığıdır. Arabaları en iyi sınıflayan $W$ satırı ve bias bir hiperdüzlem tanımlar; uzayın bir tarafındakilere "araba", diğer tarafındakilere "araba değil" der. Uçak ve geyik sınıflayıcıları da uzayı kendi hiperdüzlemleriyle ikiye böler.

Bu bakış, bazı sınıf dağılımlarının doğrusal sınıflayıcıyla ayrılamayacağını da gösterir. Hoca slayttaki örnekleri anlattı:

- Kırmızılar ve maviler, çapraz dörtte birlik bölgelere dağılmışsa (biri birinci ve üçüncü, diğeri ikinci ve dördüncü bölgede) hangi doğru çizilirse çizilsin her iki tarafta da iki sınıftan örnekler kalır.
- Bir sınıf diğerini simit (halka) biçiminde çevreliyorsa tek bir doğruyla ayrılamaz.
- Bir sınıf birden fazla ayrık bölgeye (mod) dağılmışsa yine tek bir bölmeyle ayrılamaz.

Bu durumlarda uzay doğrusal sınıflamaya uygun değildir.

## 6. Kayıp Fonksiyonu ve Softmax Sınıflayıcı

### 6.1 İyi $W$'yi nasıl bulacağız?

Asıl iş iyi ağırlığı, yani iyi $W$'yi bulmaktır. Yaklaşım şudur: elde edilen skorların ne kadar kötü olduğunu ölçen bir **kayıp (loss) fonksiyonu** tanımlanır, sonra bu kayıp en aza indirilecek şekilde $W$'nin içeriği değiştirilir. Böylece problem bir optimizasyon problemine dönüşür.

Slayttaki örnekte 3 eğitim örneği (kedi, araba, kurbağa görüntüleri) ve 3 sınıf vardır; bir $W$ ile hesaplanan skorlar şöyledir (ekrandan, 00:55:00):

| | Kedi görüntüsü | Araba görüntüsü | Kurbağa görüntüsü |
|---|---|---|---|
| cat | 3.2 | 1.3 | 2.2 |
| car | 5.1 | 4.9 | 2.5 |
| frog | -1.7 | 2.0 | -3.1 |

Notasyon: veri seti $\{(x_i,y_i)\}_{i=1}^{N}$ biçiminde gösterilir. $x_i$ giriş görüntüsü, $y_i$ etiketidir; matematik yapabilmek için etiket bir tam sayı olarak kodlanır. Veri setinin kaybı, her örneğin kaybının ortalamasıdır:

$$L=\frac{1}{N}\sum_{i}L_i\big(f(x_i,W),y_i\big)$$

### 6.2 Skorlardan olasılığa: softmax

Softmax sınıflayıcısına çok terimli (multinomial) lojistik regresyon da denir. Sınıflayıcının verdiği skorların olasılık olarak yorumlanması istenir. Hocanın açıklamasıyla, olasılık teorisi çok iyi bilinen, araştırılmış ve birçok alanda işe yaradığı görülmüş geniş bir teoridir; skorlar olasılık olarak yorumlanabilirse önümüzde birçok yol açılır.

Kedi görüntüsü için sınıflayıcı şu skorları vermiştir (ekrandan, 01:00:00 ve 01:05:00): kedi 3.2, araba 5.1, kurbağa $-1.7$. Bunlar olasılık değildir. Adım adım:

- **Pozitif yapma:** Olasılıklar sıfır ya da pozitiftir, negatif olasılık olmaz. Bu yüzden her skorun üsteli alınır: $e^{3.2}=24.5$, $e^{5.1}=164.0$, $e^{-1.7}=0.18$. Bunlara normalleştirilmemiş olasılıklar denir.
- **Normalleştirme:** Toplam $24.5+164.0+0.18\approx188.7$'dir. Her değer bu toplama bölünür: $0.13$, $0.87$, $0.00$. Hepsi pozitif ve toplamları 1 olduğu için artık olasılıktır.
- **Kayıp:** Doğru sınıf kedi olduğu için $L_i=-\log(0.13)=2.04$.

Sonuçlar python ile doğrulandı (logaritma doğal logaritmadır).

Hoca üstel fonksiyonun rastgele bir seçim olmadığını vurguladı: türevi kolay alınır, monotondur, yani büyük sayının üsteli de büyüktür ve sıralama bozulmaz; bunun yanında başka birçok güzel özelliği vardır.

Bu işleme **softmax fonksiyonu** denir:

$$s=f(x_i;W),\qquad P(Y=k\mid X=x_i)=\frac{e^{s_k}}{\sum_j e^{s_j}}$$

Burada $s$ skorlardan oluşan vektördür (3 elemanlı tek sütunlu matris). $k$ etiket değerlerinden biridir (1, 2, 3). Formül, giriş görüntüsü $x_i$ olduğunda sınıfın $k$ olma olasılığını verir: $k$'nın skorunun üsteli, tüm $j$'ler için $e^{s_j}$ toplamına bölünür. Kedi için $24.5/188.7\approx0.13$'tür. Softmax genel bir araçtır: elinizdeki bir vektörü olasılık dağılımına çevirmek istediğinizde kullanılabilir. Ham skorlara **logit** ya da normalleştirilmemiş log-olasılıklar, üstel alınmış değerlere normalleştirilmemiş olasılıklar denir.

### 6.3 Kayıp: negatif log-olasılık

Kayıp fonksiyonu (maliyet fonksiyonu) olarak doğru sınıfın olasılığının negatif logaritması alınır:

$$L_i=-\log P(Y=y_i\mid X=x_i)$$

Hocanın açıklamasıyla, olasılık "iyiliği" gösterirken maliyet "kötülüğü" gösterir; bu yüzden negatifi alınır. Hoca bu seçimlerin de rastgele olmadığını, parçaların "Lego parçaları gibi" birbirine uyacak şekilde seçildiğini söyledi. Slaytta bu kaybın en çok olabilirlik kestirimiyle (maximum likelihood estimation) ilişkisi belirtilir: ağırlıklar gözlenen verinin olabilirliğini en büyük yapacak şekilde seçilir (ekrandan, 01:05:00).

Hoca, slaytın ilk hâlinde logaritmayı fark etmediğini, ama logaritmanın baştan beri formülde olduğunu belirtti.

### 6.4 One-hot kodlama ve çapraz entropi

Eğitim sırasında görüntünün gerçek sınıfı bilinir. Bunu tahminle karşılaştırabilmek için doğru sınıf da bir vektör olarak ifade edilir: kediye 1, diğer sınıflara 0. Buna **one-hot kodlama** denir: yalnız bir değer 1'dir, gerisi 0'dır ve 1 olan yer sınıfı gösterir. Sınıflayıcılarda çok kullanılan bir kodlamadır.

Bu şekilde iki vektör kolayca karşılaştırılabilir. İki vektörü karşılaştırmanın birçok yolu vardır (Öklid, Manhattan uzaklığı gibi). Ama burada iki vektör de birer olasılık dağılımıdır ve iki olasılık dağılımını karşılaştırmanın ünlü yöntemi **Kullback-Leibler (KL) ıraksaması** $D_{KL}$'dir. KL ıraksamasından çapraz entropiye geçilir ve biraz "masajlanarak" daha basit bir karşılaştırmaya, yani $-\log$'a ulaşılır. Slayttaki ilişki (ekrandan, 01:10:00):

$$H(P,Q)=H(p)+D_{KL}(P\Vert Q)$$

Burada tahmin edilen olasılıklar $[0.13,\,0.87,\,0.00]$, doğru olasılıklar $[1.00,\,0.00,\,0.00]$'dır. Bu $-\log$ kaybına **çapraz entropi (cross-entropy) kaybı** denir. Her giriş için bir kayıp elde edilir; tüm girişlerin kayıpları toplanıp ortalaması alınarak veri setinin ortalama kaybı bulunur.

> **Ek bilgi (derste anlatılmadı):** Doğru dağılım $P$ one-hot olduğunda entropisi $H(p)=0$'dır ve $H(P,Q)=-\sum_k P_k\log Q_k=-\log Q_{y_i}$ olur. Yani çapraz entropi, doğru sınıfa verilen olasılığın negatif logaritmasına indirgenir; softmax kaybı tam olarak budur.

Slaytta softmax kaybının en küçük ve en büyük değeri, başlangıçta tüm skorlar yaklaşık eşitse kaybın ne olacağı gibi analiz soruları vardır (Örnek Sorular bölümüne bakın).

> **Hocanın vurgusu:** Bu tarz soruları kağıt kalemle, biraz düşünerek çözmeye çalışın; hoca sınavda bu tarz sorular sorduğunu söyledi.

### 6.5 SVM kaybı

Slaytlarda SVM kaybı "Reading Assignment – SVM Loss" olarak okuma ödevi bırakılmıştır (ekrandan, 01:15:00). Hoca, CS231n'in eski videolarında SVM kaybının da derste anlatıldığını, slayt sayısı arttığı için artık okumaya bırakıldığını söyledi ve öğrencilerin bunu kendilerinin çalışmasını istedi.

## 7. Çalışma Ortamı: Jupyter Defterleri

CS231n'in programlama ödevleri Jupyter defterleri (`.ipynb`) olarak verilir. İlk ödev paketinde `knn.ipynb`, `softmax.ipynb`, `two_layer_net.ipynb`, `features.ipynb`, `FullyConnectedNets.ipynb` gibi defterler bulunur (ekrandan, 01:20:00 ve 01:25:00). Defterlerde açıklamalar ve kodlar vardır; kodların bazı yerleri boş bırakılmıştır ve doldurulması gerekir. Bazı hücrelerde de yazılı cevap istenen sorular vardır ("Your Answer: fill this in" gibi).

Hoca defterlerin yerelde nasıl çalıştırılacağını canlı olarak gösterdi (Linux üzerinde; Windows'ta adımlar biraz farklı olabilir):

- `python3 -m venv` ile bir sanal ortam (virtual environment) kurulur ve etkinleştirilir; komut satırının başında ortamın adı görünür.
- Bir `requirements.txt` dosyasına gerekli paketler yazılır ve `pip3 install -r requirements.txt` ile kurulur.
- Hoca önce `jupyter notebook knn.ipynb` biçiminde çalıştırmayı denedi; çalışmayınca Jupyter'in kurulum sayfasına baktı, JupyterLab'i kurup `jupyter lab` komutuyla başlattı (ekrandan, 01:35:00). Açılan arayüzden defter dosyasına tıklanarak çalışılır.
- Defterler Google Colab'e yüklenerek de çalıştırılabilir.

Hoca paket yönetimi için şu notu verdi: makine öğrenmesi paketleri Conda ile daha iyi yönetilir ve Conda'da makine öğrenmesiyle ilgili her şey bulunur, ama Conda biraz yavaştır. Bu yavaşlık nedeniyle Pixi adlı yeni bir araç çıkmıştır ve Conda'nın yerine geçebilir. Önemli paketler artık `pip` ile de geldiği için hoca önce `pip3`'ü denedi; `pip3` işinizi görmezse Conda kullanılabilir.

Python'u bilen öğrencilere NumPy'ı da bilmeleri gerektiğini hatırlatan hoca, CS231n'in "Python NumPy review" oturumunu ve Python/NumPy/Matplotlib eğitimini (tutorial) önerdi. Bu eğitimde NumPy dizileri, Matplotlib ile grafik ve görüntü çizdirme gösterilir; hoca NumPy'ı bilenlerin bile bu eğitime bir göz atmasını tavsiye etti.

## 8. Düzenlileştirme

### 8.1 Kayba düzenlileştirme terimi eklemek

Her eğitim örneği $i$ için kayıp $L_i$ hesaplanır; bunların ortalaması veri seti üzerindeki kayıptır (veri kaybı, data loss). Bazen model eğitim verisinde aşırı iyi sonuç verir ama test setinde iyi genelleme yapamaz. Bunu önlemek için kayba bir **düzenlileştirme (regularization)** terimi eklenir (ekrandan, 02:10:00):

$$L(W)=\underbrace{\frac{1}{N}\sum_{i=1}^{N}L_i\big(f(x_i,W),y_i\big)}_{\text{veri kaybı}}+\underbrace{\lambda R(W)}_{\text{düzenlileştirme}}$$

- Veri kaybı: model tahminleri eğitim verisiyle uyuşmalıdır.
- Düzenlileştirme: modelin eğitim verisinde "fazla" iyi olmasını engeller.
- $\lambda$: düzenlileştirme gücü; bir hiperparametredir ve ne kadar güçlü düzenlileştirme istendiğini ayarlar.

### 8.2 Sezgi: basit model daha iyi genelleştirir

Slaytta basit bir eğitim seti ve buna uydurulmuş iki fonksiyon vardır: $f_1$ ve $f_2$. $f_1$ eğitim setindeki her noktaya tam uyar, karmaşık bir eğridir. Oysa noktalara şöyle bir bakıldığında düz bir çizginin ($f_2$) daha iyi bir uyum olduğu görülür. $f_1$ her noktaya uymaya çalıştığı için kötü bir fonksiyon olmuştur.

Düzenlileştirme bunu engellemeye çalışır ve daha basit modeller elde etmeyi hedefler. Basit modeller genelde yalnız eğitim setinde değil test setinde de daha iyi sonuç verir. Bunun sebebi eğitim verisinde çoğu zaman gürültü bulunmasıdır:

- Ölçümler her zaman hatalıdır.
- Görüntü çekilirken sayısallaştırma (digitization) yapılır; sayısal ortama aktarırken nicemleme ve JPEG gibi sıkıştırmalar uygulanır. Veri idealinden biraz farklılaşır, gürültülü bir hal alır.
- Aynı kedi biraz sağdan, biraz soldan çekilmiş; ışık koşulları farklı olabilir.

Model bütün bu ayrıntıları tam olarak öğrenmeye çalışırsa öğrenmesi gereken özü kaçırabilir.

Bu fikir **Occam'ın usturası (Occam's Razor)** ilkesiyle ifade edilir: birden fazla hipotez arasından seçim yapılacaksa en basiti seçilmelidir. İlke William of Ockham'a dayanır. Hocanın özetiyle: basit gidin, basit düşünün.

### 8.3 Düzenlileştirme türleri

Slayttaki basit örnekler (ekrandan, 02:10:00):

- **L2 düzenlileştirmesi:** $R(W)=\sum_k\sum_l W_{k,l}^2$. Ağırlık matrisinin her bileşeninin karesi alınıp toplanır. Öklid uzaklığına benzer, ama karekök alınmamıştır; Öklid normunun karesidir.
- **L1 düzenlileştirmesi:** $R(W)=\sum_k\sum_l |W_{k,l}|$. Bileşenlerin mutlak değerleri toplanır; Manhattan uzaklığına karşılık gelir.
- **Elastic net (L1 + L2):** $R(W)=\sum_k\sum_l \beta W_{k,l}^2+|W_{k,l}|$. İkisi ağırlıklandırılarak birleştirilmiştir.

Kayıp en aza indirilmeye çalışıldığından, ağırlık bileşenleri bu şekilde kayba katılınca matrisin içindeki sayısal değerler küçülür. Yani bu yaklaşımlar ağırlıkları küçültür. Hoca, düzenlileştirmenin ders boyunca bir tema olarak tekrar tekrar karşımıza çıkacağını ve kayba eklenen terim dışında başka düzenlileştirme yöntemlerinin de görüleceğini söyledi.

### 8.4 L2 hangi ağırlığı tercih eder?

Slayttaki örnekte iki ağırlık vektörü vardır; ikisi de aynı girişe uygulandığında aynı skoru verir. Altyazıdan çıkan değerler $w_1=[1,0,0,0]$ ve $w_2=[0.25,0.25,0.25,0.25]$'tir. <!-- BELİRSİZ: Bu slaytın karesi yok; giriş vektörü ve ağırlıklar altyazıdaki hesaptan kuruldu. Giriş büyük olasılıkla x = [1,1,1,1]'dir. --> Hoca öğrencilerden hangisinin tercih edileceğini sohbete yazmalarını istedi; cevaplar ikiye bölündü. Hesap:

- $R(w_1)=1^2+0+0+0=1$
- $R(w_2)=4\cdot(1/4)^2=4\cdot\frac{1}{16}=\frac14$

Minimizasyon yapıldığı için düzenlileştirme terimi daha küçük olan $w_2$ tercih edilir. Buradan çıkan sonuç: L2 düzenlileştirmesi ağırlıkların küçük olmasını ve tüm girişlere yayılmasını teşvik eder.

> **Ders sonrası not:** Hoca hesaptan sonra bir an "V1, V2'yi tercih edecek" dedi, hemen ardından "V2 daha küçük bir değer veriyor" diyerek açıkladı. Doğrusu: L2 düzenlileştirmesi $R(w_2)=0.25<R(w_1)=1$ olduğu için $w_2$'yi tercih eder.

L1'in hangisini tercih edeceği sorusunu hoca öğrencilere bıraktı (Örnek Sorular bölümüne bakın).

### 8.5 Akışın özeti

Hoca buraya kadar olanı şöyle bağladı: matris ile giriş çarpılarak skorlar elde edilir; üstel alınarak negatiflikten kurtulunur; normalleştirilerek olasılık yapılır; negatif logaritma alınarak tek bir giriş için softmax kaybı bulunur. Tüm girişlerin ortalaması veri kaybını verir ve buna düzenlileştirme terimi eklenir. Şimdi soru, en iyi $W$'nin nasıl bulunacağıdır.

## 9. Optimizasyon ve Gradyan İnişi

### 9.1 Dağ benzetmesi

En iyi $W$ optimizasyonla bulunur. Slayttaki benzetme: bir dağın tepesindesiniz (ekrandan, 02:15:00) ve inebileceğiniz en çukur yere inmek istiyorsunuz. Ama optimizasyonda çevreyi insan gözüyle göremezsiniz; gözleriniz bağlıdır ve yalnız ayaklarınızla yoklayabilirsiniz. Bir ayağınız bulunduğunuz yerde dururken diğer ayağınızla çevreyi yoklarsınız; daha çukur bir yer bulursanız oraya ilerlersiniz. Bu, **yinelemeli (iteratif) optimizasyondur**.

### 9.2 Strateji 1: Rastgele arama

Rastgele aramada (random search) arama uzayında tamamen rastgele noktalar seçilir, her noktada fonksiyonun değeri hesaplanır ve en uygun olana gidilir. Benzetmeyle: gözleriniz yine bağlı, ama elinizde sizi istediğiniz noktaya ışınlayan (teleport) bir makine var. Rastgele noktalara ışınlanıp her birinde yüksekliği ölçersiniz; adım adım ilerlemek yerine sıçrayarak ölçersiniz.

Arama uzayı çok büyük olduğunda bu iyi bir fikir değildir. Slaytta yapılan bir testte rastgele arama yaklaşık %16 civarında başarı göstermiş, bu konudaki en iyi yöntemler (state of the art, SOTA) ise %100'e yaklaşmıştır. <!-- BELİRSİZ: Slaytın karesi yok; SOTA değeri altyazıda "%99.97" olarak geçiyor. -->

### 9.3 Strateji 2: Eğimi izle

Hocanın tarif ettiği strateji eğimi izlemektir: gözler kapalıyken ayakla sağı, solu, önü, arkayı yoklayıp yokuş aşağı olan yöne, eğimin gösterdiği yöne doğru hareket etmek.

Tek boyutta eğim sayısal olarak bulunabilir; bir fonksiyonun türevi şöyle tanımlanır (ekrandan, 02:20:00):

$$\frac{df(x)}{dx}=\lim_{h\to0}\frac{f(x+h)-f(x)}{h}$$

Çok boyutta bu işlem her boyut için yapılır ve kısmi türevlerden oluşan **gradyan vektörü** elde edilir. Herhangi bir yöndeki eğimi bulmak için yön vektörü birim uzunluğa getirilir (normalleştirilir) ve gradyanla iç çarpımı (dot product) alınır. Eğimlerden en diki istenir; ama gradyan yokuş yukarıyı gösterir. Aşağı inmek istendiği için **negatif gradyan** kullanılır: en dik iniş yönü negatif gradyandır.

### 9.4 Sayısal gradyan

Gradyan sayısal olarak da hesaplanabilir. Slayttaki fikir: mevcut $W$ düzleştirilir, birinci, ikinci, üçüncü... bileşene sırayla küçük bir $h$ eklenir ve kaybın ne kadar değiştiğine bakılır. Slayttaki örnekte $h=0.0001$ eklendiğinde kayıp yaklaşık 1.25347'den 1.25322'ye düşer; bu bileşen için gradyan $(1.25322-1.25347)/0.0001=-2.5$ bulunur. Başka bir bileşen için gradyan $0.6$ çıkar. <!-- BELİRSİZ: Slaytın karesi yok; kayıp değerleri altyazıda "bir nokta bilmem 347" ve "322" olarak geçiyor, 1.25347 ve 1.25322 değerleri ile h = 0.0001 farktan (-2.5) geriye doğru kuruldu. --> Bu yöntem her boyut için ayrı kayıp hesabı gerektirdiğinden çok yavaştır.

### 9.5 Analitik gradyan

Kayıp zaten $W$'nin bir fonksiyonu olarak tanımlandığına göre tek tek uğraşmak yerine kaybın gradyanı doğrudan bulunabilir: $\nabla_W L$. Bu, kaybın $W$'ye göre (çok boyutlu) türevidir; $W$ değiştikçe kaybın nasıl değiştiğini gösterir. Bu yönteme **analitik gradyan** denir.

> **Hocanın vurgusu:** Programınızda analitik gradyanı kullanın; sayısal gradyan çok yavaştır, ama yazdığınız programın doğru çalışıp çalışmadığını kontrol etmek için kullanılmalıdır (gradyan kontrolü).

### 9.6 Gradyan inişi

Gradyan fikri **gradyan inişi (gradient descent)** algoritmasını verir. Kayıp fonksiyonunun gradyanı mevcut ağırlıklarda hesaplanır, bu gradyan bir adım büyüklüğüyle (step size) çarpılıp mevcut ağırlıklardan çıkarılır ve ağırlıklar doğru yönde biraz değiştirilir (ekrandan, 02:25:00):

```python
# Vanilla Gradient Descent

while True:
  weights_grad = evaluate_gradient(loss_fun, data, weights)
  weights += - step_size * weights_grad # perform parameter update
```

> **Hocanın vurgusu:** Gradyan inişi çok önemli ve son derece basit bir algoritmadır. Bugün sinir ağı eğitiminde herkes prensip olarak bunun "boyanmış, cilalanmış, masajlanmış" hâllerini kullanmaktadır.

### 9.7 Stokastik gradyan inişi (SGD)

Gerçek gradyan inişinde her adımda tüm veri modele sokulup tüm veri üzerinden kayıp hesaplanmalıdır ($i=1$'den $N$'ye kadar toplam). Günümüzde eğitim setlerinde milyarlarca görüntü vardır; her küçük ağırlık değişikliği için milyarlarca görüntüyü işlemek eğitimi çok yavaşlatır.

Bunun yerine eğitim setinden rastgele bir yığın (batch) seçilir, örneğin rastgele $K$ görüntü. Kayıp bu yığın üzerinden hesaplanır, ağırlıklar bununla güncellenir; sonra başka bir rastgele yığın seçilir ve böyle devam edilir. Seçim rastgele olduğu için yönteme **stokastik** denir; bu yığınlara **mini-batch** denir. Sıkça 32, 64, 128'lik mini-batch'ler kullanılır.

## 10. SGD'nin Sorunları ve Gelişmiş Optimizasyon Yöntemleri

### 10.1 Sorun 1: Kötü koşullanma

Kayıp bir yönde hızlı, diğer yönde yavaş değişiyorsa ne olur (ekrandan, 02:30:00)? Arama uzayının eş yükselti eğrileri daire değil de ince uzun elipsler gibiyse, yani uzun bir vadi varsa, kenardan başlayan gradyan inişinde en dik iniş yönü hedefi göstermez. En dik iniş yönü eş yükselti eğrilerine diktir; algoritma vadinin bir yamacından diğerine atlar, sonra geri atlar. Sonunda hedefe ulaşır, ama bir sürü gereksiz zikzak yaparak. Slayt bunu "sığ boyut boyunca çok yavaş ilerleme, dik yön boyunca titreşim (jitter)" diye özetler. Hoca bunun teorik olarak da ispatlandığını, optimizasyon derslerinde gradyan inişinin bu özelliğinin ayrıntılı analiz edildiğini belirtti.

> **Ek bilgi (derste anlatılmadı):** Bu duruma "kötü koşullanma" (poor conditioning) denir: kaybın Hessian matrisinin en büyük ve en küçük özdeğerleri arasındaki oran (koşul sayısı) büyükse eş yükselti eğrileri uzun elipslere dönüşür.

### 10.2 Sorun 2: Yerel minimum ve eyer noktası

Gradyan inişi gradyana bağlı çalışır. Bir yerel minimumda gradyan sıfırdır. Yerel minimumun iki yanından da başlansa ters gradyan hep o çukuru gösterir; algoritma o yerel minimumda takılıp kalır ve öbür taraftaki daha derin çukura geçemez.

Eyer noktalarında (saddle point) da gradyan sıfıra çok yakındır. Bilgisayar ve GPU çalışmaya devam eder, ama ağırlıklar pek değişmez ve eğitim olduğu yerde kalır. İki boyutta bir eyer noktası, bir boyutta minimum diğer boyutta maksimum olan noktadır. Yüksek boyutlu uzaylarda eyer noktalarının çok yaygın olduğu fark edilmiştir; derin öğrenmede ise milyarlarca boyutla çalışılır.

### 10.3 Sorun 3: Gürültülü gradyan

Mini-batch kullanıldığı için gradyan değerleri mükemmel değildir; SGD gerçek gradyanla değil gradyan tahminleriyle çalışır.

### 10.4 SGD + Momentum

Bu üç soruna farklı çözümler geliştirilmiştir; hocanın ifadesiyle bunlar gradyan inişinin "masajlanmış" hâlleridir. İlk fikir SGD'ye **momentum** eklemektir. Momentumla, yukarıdan aşağı inen cisim sanki bir hız kazanır:

- Küçük bir yerel minimum ya da aşılması gereken küçük bir yokuş varsa, cisim bu hızla yokuşu çıkıverir ve oraya takılıp kalmaz.
- Eyer noktalarında da kendi hızı olduğu için oradan geçip kurtulabilir.

Kötü koşullanmaya nasıl yardımcı olduğunu hoca ders sırasında yüksek sesle düşünerek açıkladı: hız bir vektördür. Zikzak yapan yöndeki (y) hız bileşenleri sürekli yön değiştirdiği için birbirini söndürür, ilerleme yönündeki (x) bileşen ise hep aynı yönde olduğu için birikir ve güçlenir. Formüle bakınca bu tahminin doğrulandığını söyledi.

Düz SGD'de güncelleme $x_{t+1}=x_t-\alpha\nabla f(x_t)$'dir; burada $x$ ağırlıklar, $\alpha$ öğrenme oranıdır (learning rate) ve ne kadar çıkarılacağını belirler. Momentumda yalnız konum değil bir de hız değişkeni $v$ tutulur. Slayttaki iki eşdeğer formülasyon (ekrandan, 02:40:00):

Birinci biçim:

$$v_{t+1}=\rho v_t+\nabla f(x_t),\qquad x_{t+1}=x_t-\alpha v_{t+1}$$

```python
vx = 0
while True:
  dx = compute_gradient(x)
  vx = rho * vx + dx
  x -= learning_rate * vx
```

İkinci biçim:

$$v_{t+1}=\rho v_t-\alpha\nabla f(x_t),\qquad x_{t+1}=x_t+v_{t+1}$$

```python
vx = 0
while True:
  dx = compute_gradient(x)
  vx = rho * vx - learning_rate * dx
  x += vx
```

Önce hız, mevcut hız $\rho$ ile ağırlıklandırılıp gradyanla toplanarak güncellenir; sonra konum bu yeni hızla güncellenir. İkinci biçimde $\alpha$ hızın içine alınmıştır. Slaytta belirtildiği gibi iki formülasyon eşdeğerdir ve aynı $x$ dizisini verir; farklı makalelerde farklı biçimleriyle karşılaşılabilir. Slayttaki kaynak: Sutskever ve diğerleri, "On the importance of initialization and momentum in deep learning", ICML 2013.

### 10.5 RMSProp

Momentumdan bir adım ileri gidildiğinde **RMSProp**'a gelinir. Fikir: gradyan, her boyutta gradyanın geçmişteki karelerinin toplamıyla (üstel hareketli ortalamasıyla) bileşen bileşen ölçeklenir. Hocanın slayttan anlattığı adımlar:

- Gradyan `dx` normal şekilde hesaplanır.
- Kenarda takip edilen `grad_squared` değişkeni güncellenir: `grad_squared = decay_rate * grad_squared + (1 - decay_rate) * dx * dx`. Burada `decay_rate` bir parametredir.
- Güncelleme: `x -= learning_rate * dx / (np.sqrt(grad_squared) + 1e-7)`. Karekök sıfıra yaklaşırsa sıfıra bölme olmasın diye paydaya çok küçük bir değer (epsilon) eklenir.

<!-- BELİRSİZ: RMSProp slaytının karesi yok; kod satırları altyazıdaki anlatıma ve aynı slayt destesindeki Adam kodunun (ekrandan, 02:45:00) ikinci moment satırına göre kuruldu. Epsilon değeri Adam slaytındaki 1e-7 ile aynı varsayıldı. -->

Buradaki fikir, ağırlıktaki her bileşen için ayrı bir öğrenme oranı tutmaktır. Neden işe yarar? Zikzaka neden olan dik yönlerde gradyan büyük olduğu için bölen büyür ve adım küçülür; daha düz yönlerde bölen küçük olduğu için adım büyür. Yani dik yönler yavaşlar, düz yönler hızlanır.

### 10.6 Adam

**Adam** çok kullanılan bir yöntemdir ve iki momenti birlikte kullanır: birinci moment momentum, ikinci moment RMSProp'tur. Tam biçiminde ayrıca bias düzeltmesi (bias correction) vardır. Slayttaki kod (ekrandan, 02:45:00):

```python
first_moment = 0
second_moment = 0
for t in range(1, num_iterations):
  dx = compute_gradient(x)
  first_moment = beta1 * first_moment + (1 - beta1) * dx            # Momentum
  second_moment = beta2 * second_moment + (1 - beta2) * dx * dx     # AdaGrad / RMSProp
  first_unbias = first_moment / (1 - beta1 ** t)                    # Bias correction
  second_unbias = second_moment / (1 - beta2 ** t)                  # Bias correction
  x -= learning_rate * first_unbias / (np.sqrt(second_unbias) + 1e-7))   # AdaGrad / RMSProp
```

> **Ders sonrası not:** Slayttaki son satırın sonunda fazladan bir kapanış parantezi vardır; doğru yazımı `x -= learning_rate * first_unbias / (np.sqrt(second_unbias) + 1e-7)` biçimindedir.

Bias düzeltmesi, birinci ve ikinci moment tahminlerinin sıfırdan başlamasını telafi eder. Slayttaki öneri: $\beta_1=0.9$, $\beta_2=0.999$ ve öğrenme oranı $10^{-3}$ ya da $5\cdot10^{-4}$ ile Adam birçok model için harika bir başlangıç noktasıdır. Kaynak: Kingma ve Ba, "Adam: A method for stochastic optimization", ICLR 2015.

Bunlar da hiperparametredir; doğrulama setiyle en iyi değerleri aranmalıdır, ama bu değerlerle başlanabilir. Adam'ın daha yeni bir sürümü **AdamW**'dir; hoca AdamW'yi öğrencilerin araştırmasına bıraktı. Hocaya göre bugün başlanacaksa AdamW ya da Adam ile başlanabilir; bunlar şu an en popüler gradyan inişi sürümleridir.

> **Ek bilgi (derste anlatılmadı):** AdamW, L2 düzenlileştirmesini kaybın gradyanına eklemek yerine ağırlık azaltmayı (weight decay) Adam güncellemesinden ayrı olarak doğrudan ağırlıklara uygular. Böylece düzenlileştirmenin etkisi, Adam'ın parametre başına ölçeklemesinden etkilenmez.

## 11. Öğrenme Oranı Takvimleri

### 11.1 Öğrenme oranının etkisi

Öğrenme oranı (adım büyüklüğü) parametresinin doğru seçilmesi çok önemlidir. Slaytta epoch'a göre kayıp eğrileri farklı öğrenme oranları için karşılaştırılır:

- **İyi öğrenme oranı:** kayıp düzgünce azalır (slayttaki kırmızı eğri).
- **Yüksek öğrenme oranı:** çok hızlı bir iyileşme olur, ama sonra erken durağanlaşır (hocanın ifadesiyle erken yakınsama, early convergence); optimizasyon daha iyiye gitmez.
- **Düşük öğrenme oranı:** çok yavaş ilerler.
- **Çok yüksek öğrenme oranı:** kayıp önce biraz azalır, sonra yukarı fırlar ve daha da kötüleşir.

Hoca yatay eksendeki epoch'un veri seti üzerinden bir kez geçmek anlamına geldiğini, eğitimde veri seti üzerinden birden fazla kez geçildiğini belirtti ve bunun araştırılmasını istedi.

### 11.2 Takvim türleri

İyi bir öğrenme oranı için çeşitli fikirler geliştirilmiştir:

- **Adım (step) azaltma:** belirli bir yüksek oranla başlanır ve belirli aşamalarda oran azaltılır. Çok başarılı ve popüler bir model olan ResNet'te öğrenme oranı her 30 epoch'ta 0.1 ile çarpılır.
- **Fonksiyona göre azaltma:** 30 epoch'ta bir sıçramak yerine oran belirli bir fonksiyona göre düzgünce indirilir. Slayttaki formülde $t$ epoch, $\alpha_0$ başlangıç öğrenme oranı, $\alpha_t$ ise $t$ epoch'unda kullanılacak öğrenme oranıdır. <!-- BELİRSİZ: Formülün karesi yok; CS231n slayt sırasına göre bu büyük olasılıkla kosinüs azaltmadır: alpha_t = (1/2) alpha_0 (1 + cos(t pi / T)). -->
- **Doğrusal azaltma:** oran doğrusal olarak indirilir. Hoca bunun çok popüler bir dil modeli olan BERT'te kullanıldığını söyledi.
- **Ters karekök azaltma:** karekök yardımıyla indirilir; "Attention is all you need" makalesinde kullanılmıştır. <!-- BELİRSİZ: Formülün karesi yok; büyük olasılıkla alpha_t = alpha_0 / sqrt(t). -->
- **Doğrusal ısınma (linear warmup):** öğrenme oranı önce çok küçük başlatılıp belirli bir değere kadar yükseltilir, sonra oradan indirilir; bunun daha iyi sonuç verdiği görülmüştür (ekrandan, 02:50:00).

Doğrusal ısınma slaytındaki bilgiler (ekrandan, 02:50:00): yüksek başlangıç öğrenme oranları kaybı patlatabilir; öğrenme oranını ilk yaklaşık 5.000 yinelemede 0'dan doğrusal olarak artırmak bunu önleyebilir. Deneysel bir kural: yığın boyutu $N$ kat artırılırsa başlangıç öğrenme oranı da $N$ kat artırılmalıdır. Grafikte öğrenme oranı 0'dan yaklaşık 0.57'ye hızla çıkıyor, sonra 100. epoch'ta yaklaşık 0.1'e iniyor. Kaynak: Goyal ve diğerleri, "Accurate, Large Minibatch SGD: Training ImageNet in 1 Hour", arXiv 2017. Bu çalışmada büyük bir veri seti olan ImageNet üzerinde bir saatte eğitim yapılmıştır.

## 12. İkinci Derece Optimizasyon

### 12.1 Birinci ve ikinci derece

Gradyan inişi birinci derecedendir (first order), yani yalnız birinci türevi kullanır. Yukarıda görülen sorunların bir kısmı sürümlerle hafifletilse de altyapısında var olan teorik sorunlar vardır. Gradyan inişi bir noktada fonksiyona bir doğru (çok boyutta bir hiperdüzlem) uydurur ve bu doğrusal yaklaşım üzerinde daha iyi bir noktaya gider.

İkinci derece türev kullanılırsa o noktada fonksiyona bir kuadratik eğri uydurulur. Bu kuadratik eğrinin minimumuna doğru gidilirse, en azından teorik olarak, daha iyi sonuçlar elde edilir. Buna **ikinci derece optimizasyon** denir.

### 12.2 Hessian

İkinci derece vektör türevine **Hessian** denir. Birinci derece türev bir vektör (gradyan) verir. Gradyanın her bileşeninin bir kez daha vektör türevi alınınca bir matris elde edilir; bu matris Hessian matrisidir.

İkinci derece Taylor açılımı (ekrandan, 02:55:00):

$$J(\theta)\approx J(\theta_0)+(\theta-\theta_0)^\top\nabla_\theta J(\theta_0)+\frac12(\theta-\theta_0)^\top H(\theta-\theta_0)$$

Kritik nokta için çözüldüğünde Newton parametre güncellemesi bulunur:

$$\theta^*=\theta_0-H^{-1}\nabla_\theta J(\theta_0)$$

Hoca önce buradaki $J$'yi Jacobian sandığını, sonra $J$'nin fonksiyonun kendisi olduğunu düzeltti. Güncellemede birinci türev (gradyan) ile ikinci türev matrisinin tersi birlikte kullanılır ve teorik olarak daha hızlı optimizasyon sağlanır.

### 12.3 Neden derin öğrenmede kötü?

Slayttaki soru "Bu neden derin öğrenme için kötü?" (ekrandan, 02:55:00). Derin öğrenmede milyarlarca boyuttan (parametreden) söz edilir. Hessian $N\times N$ olduğundan milyar çarpı milyar elemanlı bir matris olur; hafızada saklanması korkunç büyük yer ister. Üstelik tersinin alınması gerekir ve matris tersi yavaş bir işlemdir. Yani yöntem teorik olarak güzeldir, ama çok boyutlu problemlerde uygulanması sorunludur.

### 12.4 Pratik öneriler

Slayttaki özet önerileri hoca şöyle aktardı:

- Pratikte Adam ya da AdamW tavsiye edilir.
- SGD + momentum bazen Adam'dan daha iyi olabilir.
- Hesaplama gücünüz çok fazlaysa ya da probleminiz küçükse ikinci derece (Hessian'lı) yöntemler denenebilir.

Slayt destesinin geri kalanı ek (appendix) bölümüdür ve derste işlenmedi.

## Örnek Sorular

### Soru 1 (ekrandan, 00:25:00)

En yakın komşu sınıflayıcıda $N$ örnek varsa eğitim ve tahmin ne kadar hızlıdır?

> **Çözüm (slaytta verildi):** Eğitim $O(1)$, tahmin $O(N)$. Bu kötüdür: tahminde hızlı sınıflayıcılar isteriz, eğitimin yavaş olması kabul edilebilir.

### Soru 2 (ekrandan, 01:05:00)

Bir kedi görüntüsü için sınıflayıcı skorları kedi 3.2, araba 5.1, kurbağa $-1.7$'dir. Softmax olasılıklarını ve doğru sınıf kedi iken softmax kaybını bulunuz.

> **Çözüm (derste verildi):** Üsteller $e^{3.2}=24.5$, $e^{5.1}=164.0$, $e^{-1.7}=0.18$; toplam $\approx188.7$. Olasılıklar $0.13$, $0.87$, $0.00$. Kayıp $L_i=-\log(0.13)=2.04$ (doğal logaritma; python ile doğrulandı).

### Soru 3 (derste sözlü, 01:11:14)

Softmax kaybının en küçük ve en büyük değeri nedir? Başlangıçta tüm skorlar $s_j$ yaklaşık eşitse kayıp ne olur? (Hoca bu soruları slayttan okudu ve öğrencilerin kağıt kalemle düşünmesini istedi.)

> **Çözüm (derste verilmedi):** Doğru sınıfın olasılığı $(0,1]$ aralığındadır, bu yüzden $L_i=-\log P$ en küçük 0 (doğru sınıfa olasılık 1 verilirse; pratikte ancak sınırda ulaşılır), en büyük ise sınırsızdır ($P\to0$ iken $L_i\to\infty$). Tüm skorlar eşitse her sınıfın olasılığı $1/C$ olur ve $L_i=-\log(1/C)=\log C$'dir. Örnekteki 3 sınıf için $\log 3\approx1.10$, CIFAR-10'un 10 sınıfı için $\log10\approx2.30$ (python ile hesaplandı). Eğitimin başında kaybın bu değere yakın çıkması, kodun doğru çalıştığının bir göstergesidir.

### Soru 4 (derste sözlü, 02:10:55)

Aynı girişe uygulandığında aynı skoru veren iki ağırlık vektörü $w_1=[1,0,0,0]$ ve $w_2=[0.25,0.25,0.25,0.25]$ verilmiştir. L2 düzenlileştirmesi hangisini tercih eder? L1 hangisini tercih eder? <!-- BELİRSİZ: Slayt karesi yok; ağırlıklar altyazıdaki hesaptan kuruldu, giriş büyük olasılıkla x = [1,1,1,1]. -->

> **Çözüm (L2 kısmı derste verildi):** $R_{L2}(w_1)=1$, $R_{L2}(w_2)=4\cdot\frac{1}{16}=\frac14$. Kayıp en aza indirildiği için L2, $w_2$'yi tercih eder; L2 ağırlıkların küçük olmasını ve girişlere yayılmasını teşvik eder.

> **Çözüm (L1 kısmı derste verilmedi):** $R_{L1}(w_1)=|1|=1$, $R_{L1}(w_2)=4\cdot0.25=1$. İki vektörün L1 cezası eşittir; bu örnekte L1 ikisi arasında bir tercih yapmaz (python ile hesaplandı). Genel olarak L1, ağırlıkların çoğunu sıfıra çeken seyrek (sparse) çözümlere yatkındır.

### Soru 5 (derste sözlü, 02:35:20)

Momentum, kötü koşullanma (eş yükselti eğrilerinin uzun elips olması) durumunda neden işe yarar?

> **Çözüm (derste kısmen verildi):** Hız bir vektördür. Zikzak yapılan dik yöndeki gradyan bileşenleri her adımda işaret değiştirdiği için hızda birbirini söndürür; sığ yöndeki bileşenler hep aynı işarette olduğu için birikir. Sonuçta dik yöndeki salınım azalır, ilerleme yönündeki hız artar.

### Soru 6 (ekrandan, 02:55:00)

Newton güncellemesi $\theta^*=\theta_0-H^{-1}\nabla_\theta J(\theta_0)$ neden derin öğrenme için kötüdür?

> **Çözüm (derste verildi):** Derin ağlarda parametre sayısı milyarlar mertebesindedir. Hessian $N\times N$ olduğu için hafızada saklanamayacak kadar büyüktür ve tersini almak çok yavaş bir işlemdir.

### Soru 7 (ekrandan, 01:36:23)

K-NN defterinde, test ve eğitim görüntüleri arasındaki uzaklık matrisi görselleştirildiğinde bazı satırlar belirgin şekilde parlak görünür. Verideki hangi durum bu parlak satırlara neden olur? Sütunlara ne neden olur?

> **Çözüm (derste verilmedi):** Uzaklık matrisinde satırlar test görüntülerine, sütunlar eğitim görüntülerine karşılık gelir ve parlak renk büyük uzaklık demektir. Parlak bir satır, tüm eğitim görüntülerine uzak olan bir test görüntüsünü gösterir (örneğin alışılmadık renk, arka plan ya da parlaklığa sahip bir görüntü). Parlak bir sütun ise tüm test görüntülerine uzak olan bir eğitim görüntüsünü gösterir.

## Dersin Toparlaması

Bu derste görüntü sınıflandırma probleminden yola çıkılarak öğrenen bir sınıflayıcının temel parçaları kuruldu. En yakın komşu ve K-NN ile veri güdümlü yaklaşım, uzaklık ölçüleri ve hiperparametre seçimi için eğitim/doğrulama/test bölmesi görüldü. Ardından ham piksel uzaklığının yetersizliğinden doğrusal sınıflayıcıya ($f(x,W)=Wx+b$) geçildi ve bu sınıflayıcı cebirsel, görsel ve geometrik açılardan yorumlandı. Softmax fonksiyonuyla skorlar olasılığa çevrildi, çapraz entropi kaybı tanımlandı ve kayba L1, L2 ya da elastic net düzenlileştirmesi eklenerek basit modellerin tercih edilmesi sağlandı.

İkinci bölümde en iyi $W$'nin optimizasyonla nasıl bulunacağı ele alındı: rastgele aramanın yetersizliği, gradyanın tanımı, sayısal ve analitik gradyan, gradyan inişi ve mini-batch'lerle SGD. SGD'nin kötü koşullanma, yerel minimum/eyer noktası ve gürültülü gradyan sorunları için momentum, RMSProp, Adam ve AdamW anlatıldı; öğrenme oranı takvimleri ve ikinci derece (Newton) optimizasyonun neden derin öğrenmede pratik olmadığı tartışıldı. Hoca, daha karmaşık modellerin nasıl kurulacağına ilerleyen derslerde bakılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
