# Ders 7 Genişletilmiş Notu: Yinelemeli Sinir Ağları (RNN) ve Görüntü Altyazılama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kaynağı ve Konunun Yeri
- 2. Dizi İşleme Mimarileri
- 3. RNN'in Temel Fikri ve Açılmış Yapı
- 4. Gizli Durum Güncellemesi ve Vanilla RNN
- 5. Somut Örnek: Art Arda Gelen 1'leri Bulan RNN
- 6. RNN Hesaplama Grafiği
- 7. Zamanda Geri Yayılım
- 8. Karakter Düzeyinde Dil Modeli
- 9. RNN'in Avantajları ve Dezavantajları
- 10. Görüntü Altyazılama
- 11. Diğer Uygulamalar ve RNN Türevleri
- 12. Görme ile Doğal Dil İşlemenin Birleşmesi
- Örnek Sorular

## 1. Dersin Kaynağı ve Konunun Yeri

Bu ders çevrim içi yapıldı ve yaklaşık bir saatlik kısa bir blok ders olarak planlandı. Konu, dersin önceki yıllarında anlatılmayan ama görme ile bağlantılı olduğu için bu yıl eklenen yinelemeli sinir ağlarıdır (Recurrent Neural Networks, RNN). Kaynak, dersin daha önce de sık kullandığı Stanford Üniversitesi CS231n (Deep Learning for Computer Vision) dersinin 7. hafta slaytlarıdır: "Lecture 7: Recurrent Neural Networks" (ekrandan, 00:15:00). Hoca slayt akışında ders düzenine ait kısımları ve bazı ayrıntıları atladı.

Hoca, konunun ilerleyen haftalarda işlenecek nesne tespiti (object detection) ve bölütleme (segmentation) konularından önce, görüntüden metin üretme gibi uygulamaları anlamak için önemli olduğunu belirtti.

## 2. Dizi İşleme Mimarileri

"Recurrent Neural Networks: Process Sequences" slaytı dört yapıyı yan yana gösterir (ekrandan, 00:20:00). Her yapıda pembe kutular girdiyi, yeşil kutular gizli katmanı, mavi kutular çıktıyı temsil eder.

### 2.1 One to one

En basit yapı bir girdi ve bir çıktıdan oluşur; buna "vanilla" sinir ağı denir. Hoca bunu daha önce görülen sınıflandırma modelleriyle ilişkilendirdi: CIFAR-10 veri setinde 10 farklı sınıfa ait görüntüler vardır. Bir görüntü modele girdi olarak verilir, model bu görüntünün hangi sınıfa ait olduğunu (kedi mi, otomobil mi) söyler.

### 2.2 One to many

Bir girdiden birden fazla çıktı üretilir. Örnek, görüntü altyazılamadır (image captioning): bir görüntüyü bir kelime grubuyla tarif eden bir model eğitilir. Modelin girdisi bir görüntü, çıktısı bir kelime dizisidir (sequence of words).

### 2.3 Many to one

Birden fazla girdiden tek çıktı üretilir. Örnek, eylem tahminidir (action prediction). Modele koşan ya da zıplayan bir kişinin videosu verilir ve kişinin hangi hareketi yaptığı (koşmak, yürümek, oturmak, zıplamak) bulunur. Video kareleri art arda verildiği için girdi çoktur, çıktı ise tek bir eylem etiketidir.

### 2.4 Many to many

Hem girdi hem çıktı çoktur. Slayttaki örnek video altyazılamadır: "Sequence of video frames -> caption" (ekrandan, 00:20:00). Görüntü altyazılamada tek bir görüntüden kelime dizisi üretiliyordu; burada art arda gelen video karelerinden bir altyazı üretilir. Many to many'nin bir başka örneği olarak kare düzeyinde video sınıflandırma (video classification on frame level) verildi; burada her kare için bir çıktı üretilir.

### 2.5 Ortak nokta

Hoca bütün bu yapılarda şu noktaya dikkat çekti: model ikinci ya da üçüncü çıktıyı üretirken yalnız o andaki girdiyi değil, birinci ve ikinci girdiden gelen bilgiyi de kullanır. Yani geçmişe bakarak sonuç üretir. "Recurrent" (tekrarlayan) adı buradan gelir.

## 3. RNN'in Temel Fikri ve Açılmış Yapı

Bir RNN'de bir $x$ girdisinden $y$ çıktısı üretilirken gizli katmanın ürettiği durum (state) kendi içine yeniden girdi olarak verilir. Slaytta bu, RNN kutusundan çıkıp yine kendine dönen bir okla gösterilir. $x$ art arda gelen bir sayı dizisi olabilir; gizli katmanın bir önceki girdi için ürettiği değer, bir sonraki girdiyle birlikte kullanılabilecek bir girdiye dönüşür.

Slaytın ana fikri: "RNNs have an internal state that is updated as a sequence is processed" (RNN'lerin, dizi işlendikçe güncellenen bir iç durumu vardır). Bu iç durum bir sonraki adımda girdi olarak kullanılır.

### 3.1 Açılmış (unrolled) RNN

Tek döngülü yapı zaman adımlarına açılınca ardışık çalışma daha kolay anlaşılır (ekrandan, 00:25:00). Çizimde $x_1, x_2, x_3, \dots, x_t$ girdileri ayrı ayrı RNN kutularına girer, her kutu bir $y_1, y_2, y_3, \dots, y_t$ çıktısı üretir ve her kutu sağındaki kutuya bir ok gönderir. Bu ok, gizli katmanın ürettiği değerin bir sonraki zaman adımına girdi olarak aktarılmasıdır.

Hoca bunu video kareleriyle örneklendirdi: $t = 1$, $t = 2$, $t = 3$ anlarında art arda kareler gelir. Model bir kareyi değerlendirirken önceki kareler için ürettiği sonucu da girdi olarak kullanır. Girdiler art arda gelen kelimeler de olabilir.

## 4. Gizli Durum Güncellemesi ve Vanilla RNN

### 4.1 Genel güncelleme

Her zaman adımında gizli durum şu şekilde güncellenir:

$$h_t = f_W(h_{t-1}, x_t)$$

Burada $x_t$ belirli bir zaman adımındaki girdi vektörü, $h_{t-1}$ bir önceki adımdaki gizli durumdur; slaytta "old state" diye adlandırılır. $f_W$ ağırlık matrisi $W$ ile çarpma içeren bir fonksiyondur ve sonucu $h_t$, yani yeni durumdur ("new state").

Çıktı, yeni durumun bir ağırlık matrisiyle çarpılmasıyla üretilir:

$$y_t = f_y(W_{hy} h_t)$$

$y_t$, $t$ anındaki çıktıdır. Açılmış yapıda $x_1$ girdisinin geldiği adımda önceki durum $h_0$, $x_2$ girdisinin geldiği adımda önceki durum $h_1$ olur.

> **Hocanın vurgusu:** "The same function and the same set of parameters are used at every time step." Her zaman adımında aynı fonksiyon ve aynı parametreler kullanılır, yani $W$ matrisi değişmez. Hoca bunun önemli bir nokta olduğunu söyledi.

### 4.2 Vanilla (Elman) RNN

Slayt, durumun tek bir gizli vektör $h$'den oluştuğu en basit RNN'i şöyle verir (ekrandan, 00:30:00):

$$h_t = \tanh(W_{hh} h_{t-1} + W_{xh} x_t), \qquad y_t = W_{hy} h_t$$

Slaytta bu yapıya "Vanilla RNN" ya da Prof. Jeffrey Elman'a atfen "Elman RNN" dendiği ve çoğu zaman ayrıca bir çıktı fonksiyonu $f_y$ bulunduğu yazar. Yanında $\tanh(x) = \frac{e^x - e^{-x}}{e^x + e^{-x}}$ fonksiyonunun $-1$ ile $1$ arasında değişen grafiği çizilidir. Hoca bu slaytı, "tanh yerine genelde ReLU kullanıyoruz" diyerek atladı.

> **Ders sonrası not:** ReLU'nun yaygın tercih olması CNN'ler için geçerlidir. Klasik vanilla/Elman RNN'lerde gizli durum için büyük olasılıkla en yaygın seçim yine tanh'tır. Bir sonraki bölümdeki elle kurulmuş örnek ise ReLU kullanır.

## 5. Somut Örnek: Art Arda Gelen 1'leri Bulan RNN

Hoca, RNN mantığını anlatmak için bu örneği "çok aydınlatıcı" ve "gerçekten güzel seçilmiş" bulduğunu söyledi. Lisans derslerinde (bilgisayar organizasyonu, ayrık matematik) görülen durum diyagramı ve durum makinesi kavramına benzeyen bir yapı kurulur.

### 5.1 Problem

Slaytın başlığı "Vanilla(-ish) RNN: Concrete Example", alt başlığı "Manually creating a recurrent network for detecting repeated 1s"tir (ekrandan, 00:35:00). Amaç, art arda gelen 1'leri tespit eden bir RNN'i elle tasarlamaktır. $x$ bir zaman dizisidir; $t = 0$ anında 0 gelir ve dizi devam eder. Slayttaki tablo:

| Adım | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|---|---|
| $X$ | 0 | 1 | 0 | 1 | 1 | 1 | 0 | 1 | 1 |
| $Y$ | 0 | 0 | 0 | 0 | 1 | 1 | 0 | 0 | 1 |

Girdi 0 ise çıktı 0'dır. Girdi 1 ama önceki girdi 0 ise çıktı yine 0'dır. Bir 1 geldiğinde önceki adımda da 1 varsa ("repeated ones" durumu) çıktı 1 olur. Hoca şunu vurguladı: ancak önceki durumda ne olduğunu bilirsem art arda gelen 1'leri tanıyabilirim. Bu, bir many to many dizi modelleme görevidir ve slaytta yine $h_t = f_W(h_{t-1}, x_t)$ ve $y_t = f_y(W_{hy} h_t)$ yazılıdır.

### 5.2 Gizli durum neyi tutmalı?

Slayt iki soru sorar: "How could we create an RNN to do this?" ve gizli durumda hangi bilginin tutulması gerektiği. Cevap slaytta kırmızıyla verilmiştir: "Previous input and current value for x" (ekrandan, 00:35:00). Yani model, hem bir önceki girdiye hem de şu anki $x$ değerine bakarak karar verebilir.

### 5.3 Gizli durum vektörü ve başlangıç

Gizli durum üç satırlı bir sütun vektörü olarak tanımlanır (ekrandan, 00:40:00):

$$h_t = \begin{pmatrix} \text{current} \\ \text{previous} \\ 1 \end{pmatrix}$$

İlk satır o anki girdiyi, ikinci satır $x$'ten bir önceki adımda gelen değeri tutar, üçüncü satır her zaman 1'dir. İlk girdi geldiğinde önceki gizli durumun ne olduğu bilinmez; bu yüzden bir başlangıç vektörü verilir: $h_0 = [0, 0, 1]^T$. Sonraki adımlarda vektör yukarıdaki düzeni korur.

### 5.4 Ağırlıklar ve güncelleme

Slayttaki denklemler ReLU kullanır:

$$h_t = \mathrm{ReLU}(W_{hh} h_{t-1} + W_{xh} x_t), \qquad y_t = \mathrm{ReLU}(W_{hy} h_t)$$

Slayttaki kod (ekrandan, 00:40:00):

```python
w_xh = np.array([[1], [0], [0]])

w_hh = np.array([[0, 0, 0],
                 [1, 0, 0],
                 [0, 0, 1]])

w_yh = np.array([1, 1, -1])

x_seq = [0, 1, 0, 1, 1, 1, 0, 1, 1]

h_t_prev = np.array([[0], [0], [1]])

for t, x in enumerate(x_seq):
    h_t = relu(w_hh @ h_t_prev + (w_xh @ x))
    y_t = relu(w_yh @ h_t)
    h_t_prev = h_t
```

Her ağırlığın görevi şudur:

- $W_{xh} = [1, 0, 0]^T$: yeni girdi $x_t$'yi gizli durumun ilk satırına ("current") yazar.
- $W_{hh}$: ilk satırı $[0,0,0]$ olduğu için eski "current" değeri yeni "current"a karışmaz. İkinci satırı $[1,0,0]$, eski durumun "current" değerini yeni durumun "previous" satırına kopyalar. Slayttaki kırmızı not bunu söyler: "Copy over 'current' value from previous hidden state to be 'previous'". Üçüncü satırı $[0,0,1]$, sabit 1'i korur.
- $W_{yh} = [1, 1, -1]$: çıktıyı $\mathrm{ReLU}(\text{current} + \text{previous} - 1)$ yapar. Bu ifade yalnız iki değer de 1 iken 1, diğer durumlarda 0 olur.

### 5.5 Adım adım çalışma

Hoca kodun tamamını açıp çalıştırdı ve $X$ dizisinin altına üretilen $Y$ dizisinin yazıldığını, art arda iki 1 geldiğinde ikinci 1'in hizasında çıktının 1 olduğunu gösterdi. Aşağıdaki adımlar slayttaki koda eksik parçalar (`import numpy as np` ve `relu = lambda v: np.maximum(v, 0)`) eklenerek Python ile hesaplandı (ara adımlar eklendi):

| $t$ | $x_t$ | $h_t = [\text{cur}, \text{prev}, 1]$ | $y_t$ |
|---|---|---|---|
| 0 | 0 | $[0, 0, 1]$ | 0 |
| 1 | 1 | $[1, 0, 1]$ | 0 |
| 2 | 0 | $[0, 1, 1]$ | 0 |
| 3 | 1 | $[1, 0, 1]$ | 0 |
| 4 | 1 | $[1, 1, 1]$ | 1 |
| 5 | 1 | $[1, 1, 1]$ | 1 |
| 6 | 0 | $[0, 1, 1]$ | 0 |
| 7 | 1 | $[1, 0, 1]$ | 0 |
| 8 | 1 | $[1, 1, 1]$ | 1 |

Örneğin $t = 4$'te: eski durum $[1, 0, 1]$, $W_{hh} h_3 = [0, 1, 1]$, $W_{xh} x_4 = [1, 0, 0]$; toplam $[1, 1, 1]$, ReLU sonrası değişmez. Çıktı $1 + 1 - 1 = 1$. Üretilen $Y$ dizisi slayttaki tabloyla birebir aynıdır.

Hoca bu örnekle eski durumun yeni durumu hesaplarken nasıl kullanıldığının görüldüğünü söyledi. Slayttaki kodun eksik parçaları olduğu, tamamının slayttaki bağlantıda bulunduğu belirtilir.

## 6. RNN Hesaplama Grafiği

### 6.1 Temel grafik

"RNN: Computational Graph" slaytında $h_0$, $f_W$ kutusuna girer; $x_1$ de aynı kutuya girer ve $h_1$ üretilir. Ardından $h_1$ ile $x_2$ bir sonraki $f_W$ kutusundan $h_2$'yi üretir (ekrandan, 00:45:00). Bu da açılmış bir çizimdir.

> **Hocanın vurgusu:** Yapıda gerçekte art arda yazılmış gizli katmanlar yoktur. Kodda görüldüğü gibi aynı modül bir döngü içinde tekrar tekrar çağrılır. Bu, sistemin yavaş çalışmasına da yol açar.

Grafiğin tamamı gösterilirken bir nokta daha vurgulanır: "Re-use the same weight matrix at every time step." Girdi değişir, eski durum değişir, ama $W$ bütün adımlarda aynıdır.

### 6.2 Many to many

Her adımdaki girdi-çıktı çifti ayrı gösterildiğinde many to many yapı elde edilir. Her çıktının bir kayıp değeri vardır ($L_1, L_2, L_3, \dots$). Bu kayıplar birleştirilerek (toplanarak) tek bir kayıp elde edilir; hoca bunu ortalama bir kayıp olarak da ifade etti.

### 6.3 Many to one

Aynı $W$ matrisi bütün çarpma işlemlerinde kullanılır ama yalnız sonda tek bir $y$ çıktısı üretilir. Bu tek çıktıya, dolaylı yoldan da olsa, önceki bütün durumlardan katkı gelir.

### 6.4 One to many

Başta görülen görüntü altyazılama yapısıdır: tek bir girdi görüntüsü $x$ vardır ve art arda kelimeler ($y$ çıktıları) üretilir. Yine aynı $W$ kullanılır. Hoca burada bir soru sordu: ilk adımdan sonra her $f_W$ kutusuna eski durumdan başka hangi girdi verilecek, boş mu kalacak? Slayttaki cevap (ekrandan, 00:50:00): bir önceki adımın çıktısı verilir. Çizimde $x$'ten sonraki girdiler $y_1, y_2, \dots, y_{T-1}$'dir ve $W$ bütün $f_W$ kutularına bağlanır. Sıfır da verilebilir, ama ideali şudur: $y_1$ bir sonraki adımın girdisi olur ve $y_2$ üretilir; $y_2$ eski durumla birleştirilip $y_3$ üretilir.

Hoca bu yapının, bir kelimeyi bilince arkasından gelecek kelimeyi ya da harfi tahmin etmeye, yani doğal dil işlemeye bağlandığını söyledi.

## 7. Zamanda Geri Yayılım

Kayıp hesaplanırken bütün girdiler baştan sona verilip hepsi üzerinden bir kayıp hesaplanabilir. Ardından hata geriye yayılır (backpropagation) ve bütün ağırlıklar güncellenir. Bu, zamanda geri yayılımdır (backpropagation through time).

Bu iş parçalara bölünerek de yapılabilir. Hoca 20 girdili bir diziyi (örneğin 20 karelik bir video dizisini) örnek verdi: 20 karenin hepsi bir kerede verilebilir ya da dizi parçalanıp kesilmiş zamanda geri yayılım (truncated backpropagation through time) uygulanabilir. Önce ilk parça için işlem yapılır, sonra ikinci ve üçüncü parça eklenir; bütün üçe bölünerek tamamlanır.

> **Ek bilgi (derste anlatılmadı):** Kesilmiş zamanda geri yayılımda gizli durum parçalar arasında ileri yönde taşınmaya devam eder, ama gradyan yalnız o parçanın içinde geri yayılır. Böylece çok uzun dizilerde bellek ve hesaplama maliyeti sınırlı tutulur.

## 8. Karakter Düzeyinde Dil Modeli

Görüntü altyazılamada bir görüntüden kelime dizisi üretildiği için konu doğal dil işlemedeki dil modellerine bağlanır. Slayttaki örnek "hello" kelimesidir (ekrandan, 00:55:00).

### 8.1 Girdi gösterimi

Sözlük $[h, e, l, o]$'dur. Her harf dört satırlı (dört bitlik) bir vektörle gösterilir: ilk satır 1 ise "h", ikinci satır 1 ise "e", üçüncü satır 1 ise "l". "hello"daki iki "l" art arda yine üçüncü satırı 1 olan vektörle verilir. Eğitim dizisinin harfleri sırayla girdi katmanına verilir, gizli katmana ve oradan çıkış katmanına ulaşır.

### 8.2 Bir sonraki harfi tahmin etmek

Çıkış katmanında bir sonraki harf tahmin edilir. Birinci harf "h" bilinir, ikinci harf tahmin edilmeye çalışılır. İkinci adımda "e" girdi olarak bilinir; ayrıca gizli durumdan gelen bağlantıyla ilk harfin "h" olduğu da bilinir. Böylece iki harf bilinerek üçüncü harf ("l") tahmin edilir. Önceki durumun bilgisi sonraki adıma aktarıldığı için iki harf bilinerek üçüncüsü, üç harf bilinerek dördüncüsü tahmin edilir.

### 8.3 Softmax ile örnekleme

Çıkış katmanına birden fazla katman ve bir softmax eklenerek sonuçlar olasılık (yüzde) olarak ifade edilebilir; bu, görüntü sınıflandırmada da yapılıyordu. Slayttaki "Example: Character-level Language Model Sampling" çiziminde test zamanında karakterlerin tek tek örneklendiği ve modele geri verildiği yazar ("At test-time sample characters one at a time, feed back to model"). Slayttaki değerler (ekrandan, 00:55:00):

| Girdi | Gizli katman | Çıkış katmanı | Softmax | Örneklenen |
|---|---|---|---|---|
| "h" | $[0.3, -0.1, 0.9]$ | $[1.0, 2.2, -3.0, 4.1]$ | $[0.03, 0.84, 0.00, 0.13]$ | "e" |
| "e" | $[1.0, 0.3, 0.1]$ | $[0.5, 0.3, -1.0, 1.2]$ | $[0.25, 0.20, 0.50, 0.05]$ | "l" |
| "l" | $[0.1, -0.5, -0.3]$ | $[0.1, 0.5, 1.9, -1.1]$ | $[0.11, 0.17, 0.68, 0.03]$ | "l" |
| "l" | $[-0.3, 0.9, 0.7]$ | $[0.2, -1.5, -0.1, 2.2]$ | $[0.11, 0.02, 0.08, 0.79]$ | "o" |

Hoca ilk iki adımı açıkladı. "h" girdisinde softmax çıktısının en büyük değeri 0,84 ile ikinci satırdadır; ikinci satırın 1 olması "e" demektir, yani model "h"den sonra "e" üretir. "h" ve "e" geldiğinde model önceki harfin "h" olduğunu eski durum-yeni durum bağlantısı sayesinde bilir ve mevcut harfe de bakarak bir sonraki harfi "l" olarak tahmin eder; softmax çıktısında en büyük değer 0,50 ile üçüncü satırdır. İlk adımda gizli katmanın bir önceki durumu olmadığı için çizimde o bağlantı gösterilmemiştir.

> **Ders sonrası not:** Slayttaki softmax değerleri, çıkış katmanı değerlerinin doğrudan softmax'i değildir (örneğin ilk sütunda en büyük çıkış değeri 4,1 dördüncü satırdadır, ama en büyük olasılık 0,84 ikinci satıra yazılmıştır). Slayt büyük olasılıkla örnekleme mantığını göstermek için temsili sayılar kullanır; okunacak nokta, örneklenen harfin bir sonraki adımın girdisi olmasıdır.

### 8.4 Gömme katmanı

Hoca doğal dil işleme ile çalışanların bu yapıya kelime gömmelerini (word embedding) de ekleyebileceğini söyledi. Slaytta one-hot girdi ile gizli katman arasına bir gömme katmanı (embedding layer) eklenmiş hali gösterildi. Bu yapı görme tarafında özellikle görüntü altyazılama için kullanılır.

## 9. RNN'in Avantajları ve Dezavantajları

"RNN tradeoffs" slaytı (ekrandan, 01:00:00) şunları sıralar.

Avantajlar:

- Her uzunluktaki girdiyi işleyebilir (bağlam uzunluğu sınırı yoktur).
- $t$ adımındaki hesap (teoride) çok geride kalan adımların bilgisini kullanabilir; çünkü önceki durumdan gelen bağlantı vardır.
- Daha uzun girdi için model boyutu artmaz. Hoca bunun bazı açılardan avantaj, bazı açılardan dezavantaj olduğunu söyledi: aynı hesaplama birimi art arda kullanılır.
- Her zaman adımında aynı ağırlıklar uygulanır; girdilerin işlenişinde simetri vardır. Hoca bunun işlemi kolaylaştırdığını belirtti.

Dezavantajlar:

- Yinelemeli hesaplama yavaştır. Hoca bunun mimari tasarımdan kaynaklandığını açıkladı: kodu küçük tutmak için aynı modül art arda tekrar tekrar kullanılır; bu, paralel işlemenin önüne geçer ve hızı düşürür.
- Slaytta ikinci bir madde de yazılıdır: pratikte çok geride kalan adımların bilgisine erişmek zordur ("In practice, difficult to access information from many steps back"). Hoca bu maddeyi okumadı.

## 10. Görüntü Altyazılama

### 10.1 Mimari

Girdi görüntüsü önce bir CNN'den geçirilir; CNN evrişim katmanlarıyla görüntüden öznitelik çıkarır. Bu öznitelikler düzleştirilip (flatten) tam bağlı (fully connected) katmanlara verilir. Son tam bağlı katmanda elde edilen vektör RNN'e girdi olarak bağlanır.

Slayttaki örnekte (ekrandan, 01:05:00) test görüntüsü hasır şapkalı bir kişidir. CNN şu katmanlardan oluşur: conv-64, conv-64, maxpool; conv-128, conv-128, maxpool; conv-256, conv-256, maxpool; conv-512, conv-512, maxpool; conv-512, conv-512, maxpool; FC-4096, FC-4096. Hoca bir farka dikkat çekti: ImageNet'te 1000 sınıf için çıktı üreten son katmanlar dışarıda bırakılır, son FC-4096 katmanındaki öznitelik vektörü alınıp RNN'in ilk gizli durumuna ($h_0$) bağlanır.

### 10.2 Kelime kelime üretim

1. İlk girdi $x_0$, başlangıç belirteci `<START>`'tır. $h_0$ hem bu girdiyi hem CNN'den gelen bilgiyi taşır; ilk çıktı $y_0$ birinci kelimedir: "straw" (hasır).
2. "straw" bir sonraki adımın girdisi olur. Önceki durumdan gelen bilgiyle birleştirilerek "hat" (şapka) üretilir. Model hem "straw"u hem de CNN'den gelen bilgiyi bildiği için "hat" kelimesini bulur.
3. "hat" girdi olarak verilir ve model altyazının bittiğini belirten `<END>` belirtecini üretir.

### 10.3 Başarılı örnekler

Slaytta sunulan başarılı örnekler arasında yerde duran bir valizin içinde oturan kedi, "A cat is sitting on a tree branch" (ağaç dalında oturan kedi) ve "A dog is running in the grass with a frisbee" (çimde frizbiyle koşan köpek) vardır. Hoca bu modellerin çok büyük veri setleriyle eğitildiğini ve böylece görmediği test örnekleri için de tahmin yapabildiğini söyledi.

**Soru:** Hasır şapka örneğinde iki kelime üretildi. Üç kelime üretilebilir mi, örneğin şapkanın rengi de söylenebilir mi? Kelime sayısını biz mi belirliyoruz, algoritma mı? **Cevap:** Model bulabildiklerini getirir ve başka bir şey üretemediği yerde durur; kullanıcı bir uzunluk tanımlamaz. Örneğin arka plandaki deniz de söylenebilirdi ama model bunu eklememiştir. Hoca bu konuda çok emin olmadığını da belirtti.

**Soru:** Bu durumda doğruluk nasıl ölçülür? Biri şapkanın rengini de yazsa ne olur? **Cevap:** Her görüntü için yazılmış metinler vardır. Görüntü örneğin 10 kişiye gösterilir ve her birinden görüntüyü bir cümleyle anlatması istenir. Modelin ürettiği cümle bu cümlelerle karşılaştırılır; kaç kelimenin örtüştüğüne bakılarak bir skor hesaplanır. Örneğin bir kişi 10 şey yazmış, model bunların 5'ini bulmuşsa yaklaşık %50 başarı alınır. Örtüşmeyen, modelin fazladan bulduğu kelimeler (örneğin yanlışlıkla bulunan "kedi") için de ceza puanı vardır. Hoca METEOR gibi metriklerin ayrıntısının doğal dil işleme dersinde görüldüğünü söyledi.

> **Ek bilgi (derste anlatılmadı):** Görüntü altyazılamada yaygın kullanılan otomatik metrikler arasında BLEU, METEOR, ROUGE ve CIDEr vardır. Hepsi üretilen cümleyi birden çok insan referansıyla karşılaştırır; ölçtükleri şey kelime ya da kelime grubu örtüşmesinin farklı biçimleridir.

### 10.4 Başarısız örnekler

"Image Captioning: Failure Cases" slaytı (ekrandan, 01:10:00) modelin yanıldığı durumları gösterir:

- "A woman is holding a cat in her hand": görüntüde kürk giyen bir kadın vardır; hoca kürkün kedi olarak algılanmış olabileceğini söyledi.
- "A person holding a computer mouse on a desk": kişi aslında elinde cep telefonu tutmaktadır.
- "A woman standing on a beach holding a surfboard": görüntüde göl kıyısında amuda kalkmış bir kişi vardır.
- "A bird is perched on a tree branch": görüntüde dalda bir örümcek ağı vardır.
- "A man in a baseball uniform throwing a ball": oyuncu topu fırlatmıyor, büyük olasılıkla yakalamaya çalışıyor.

## 11. Diğer Uygulamalar ve RNN Türevleri

### 11.1 Görsel soru cevaplama ve diyalog

Görsel soru cevaplamada (Visual Question Answering) modele bir görüntüyle ilgili soru sorulur ve model cevap üretir. Slaytta doğru cevaplar yeşil, yanlışlar kırmızıyla gösterilir. Hoca bunların çok yeni çalışmalar olmadığını, 2016'da sunulduğunu belirtti. <!-- BELİRSİZ: Altyazıda "TVPR'da 2016" geçiyor; büyük olasılıkla CVPR 2016 kastediliyor, ilgili slayt karesi yok. --> Visual Dialog ("Conversation about images") çalışmasında ise görüntüyle ilgili sorular sorulur ve bilgisayar diyalog biçiminde cevap verir.

### 11.2 LSTM

"RNN Variants" başlığıyla LSTM'e (Long Short-Term Memory) geçilir. LSTM kavramı ilk olarak 1997'de Neural Computation dergisinde yayımlanan bir çalışmayla sunulmuştur. Hoca bu çalışmaların doğal dil işlemeye ve büyük dil modellerine uzandığını söyledi, ama derste LSTM'in ayrıntısına girmedi.

> **Ek bilgi (derste anlatılmadı):** LSTM, gizli duruma ek olarak bir hücre durumu ve bu durumu denetleyen kapılar (unutma, giriş, çıkış) kullanır. Bu yapı, vanilla RNN'in çok geride kalan bilgiye erişmekte zorlanması sorununu hafifletmek için geliştirilmiştir.

## 12. Görme ile Doğal Dil İşlemenin Birleşmesi

Hoca dersi şu değerlendirmeyle kapattı: bugün bilgisayarlı görmeyi tek başına kullanmak yerine doğal dil işlemeyle birleştirip sonucu metne dökmek en çok istenen çalışmaların başında gelir. Sağlık alanında bu açıkça görülür: radyologlar artık yalnız tomografi görüntüsü üzerinde lezyonlu bölgeleri işaretleyen bir model değil, radyoloğun yazdığı raporu yazabilen bir yapay zekâ modeli beklemektedir.

> **Hocanın vurgusu:** Görme tarafında yapılan iş doğal dil işleme ile metne dökülmelidir; iki alanda çalışanların birlikte çalışması ve bu alanların kaynaştırılması gerekir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00): Girdi dizisi $X = 0, 1, 0, 1, 1, 1, 0, 1, 1$ için art arda gelen 1'leri tespit eden ve $Y = 0, 0, 0, 0, 1, 1, 0, 0, 1$ üreten bir RNN nasıl kurulur? Gizli durumda hangi bilgi tutulmalıdır?

> **Çözüm (derste slayttan verildi):** Gizli durum önceki girdiyi ve şu anki $x$ değerini tutmalıdır. $h_t = [\text{current}, \text{previous}, 1]^T$, $h_0 = [0,0,1]^T$; $W_{xh} = [1,0,0]^T$, $W_{hh}$ satırları $[0,0,0]$, $[1,0,0]$, $[0,0,1]$; $W_{yh} = [1,1,-1]$. $h_t = \mathrm{ReLU}(W_{hh} h_{t-1} + W_{xh} x_t)$, $y_t = \mathrm{ReLU}(W_{yh} h_t) = \mathrm{ReLU}(\text{current} + \text{previous} - 1)$. Adım adım tablo Bölüm 5.5'tedir; Python ile çalıştırıldığında çıktı istenen $Y$ dizisiyle aynıdır.

**Soru 2** (derste sözlü, 00:48:43): One to many yapıda (görüntü altyazılama) ilk adımdan sonra her adıma eski durumdan başka hangi girdi verilir, boş mu kalır?

> **Cevap (derste verildi):** Bir önceki adımın çıktısı girdi olarak verilir ($y_1 \to$ ikinci adım, $y_2 \to$ üçüncü adım). Sıfır da verilebilir, ama önceki çıktıyı vermek idealdir (ekrandan, 00:50:00).

**Soru 3** (ekrandan, 00:55:00): "hello" örneğinde sözlük $[h, e, l, o]$'dur. "h" girdisi için softmax çıktısı $[0.03, 0.84, 0.00, 0.13]$, "e" girdisi için $[0.25, 0.20, 0.50, 0.05]$ ise model hangi harfleri üretir?

> **Cevap (derste verildi):** İlk adımda en büyük olasılık 0,84 ile ikinci satırdadır, yani "e". İkinci adımda en büyük olasılık 0,50 ile üçüncü satırdadır, yani "l". Örneklenen harf bir sonraki adımın girdisi olur.

**Soru 4** (derste sözlü, 01:06:46): Görüntü altyazılamada üretilen kelime sayısını kim belirler ve üretilen altyazının doğruluğu nasıl ölçülür?

> **Cevap (derste verildi):** Uzunluk kullanıcı tarafından tanımlanmaz; model üretebildiği kadar kelime üretir ve `<END>` ile durur. Doğruluk, aynı görüntü için birkaç kişinin yazdığı referans cümlelerle örtüşmeye bakılarak ölçülür; örtüşmeyen fazla kelimeler ceza getirir (METEOR gibi metrikler).

## Dersin Toparlaması

Bu derste RNN'lerin sıralı veriyi, gizli durumu bir adımdan sonrakine taşıyarak işlediği görüldü. Dört dizi mimarisi (one to one, one to many, many to one, many to many) görme uygulamalarıyla eşleştirildi. Gizli durum güncellemesi $h_t = f_W(h_{t-1}, x_t)$ ve her adımda aynı $W$'nin kullanılması temel ilke olarak öne çıktı. Art arda gelen 1'leri bulan elle kurulmuş ağ, eski durumun yeni kararlarda nasıl kullanıldığını somut biçimde gösterdi. Hesaplama grafiği, zamanda geri yayılım ve kesilmiş geri yayılım eğitim tarafını; karakter düzeyinde dil modeli ise örneklenen çıktının yeniden girdi yapılması fikrini anlattı.

Son bölümde CNN ile RNN'in birleştiği görüntü altyazılama mimarisi, başarılı ve başarısız örnekleri ve değerlendirme mantığı incelendi; görsel soru cevaplama, Visual Dialog ve LSTM'e kısaca değinildi. Hoca, görme sonuçlarını doğal dil işleme ile metne dökmenin bugün en çok aranan çalışma alanlarından biri olduğunu vurguladı. Bir sonraki derste derin öğrenme ile nesne tespiti ve bölütleme konuları işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
