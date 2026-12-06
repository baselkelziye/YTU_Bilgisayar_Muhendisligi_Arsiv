# Ders 1 Genişletilmiş Notu: Yapay Sinir Ağlarına Giriş: İleri Yayılım, Softmax Kaybı, Geri Yayılım ve SGD

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Gözetimli Öğrenme ve Örnek Görevler
- 2. Sinir Ağı: Fonksiyonların Bileşimi
- 3. İleri Yayılım ve Yanlılık
- 4. Alternatif Gösterimler
- 5. Neden Doğrusal Olmayan Fonksiyon, Neden Çok Katman?
- 6. Gizli Birimlerin Yorumu ve Ağ Tasarımı
- 7. Ağ Ne Kadar İyi? Softmax ve Negatif Log-Olabilirlik
- 8. Eğitim ve Gradyan İnişi
- 9. Geri Yayılım
- 10. Optimizasyon: SGD, Momentum ve Mini-Batch
- 11. Matlab Oyuncak Kodu: Sinir Ağı Eğitici
- Örnek Sorular
- Dersin Toparlaması

Dersin slaytları, internette erişilebilen bir derin öğrenme eğitim sunumundan alınmıştır (slayt altbilgisinde "Ranzato" yazar). Ders, bir önceki derste başlanan sinir ağları konusunu hızlıca tekrar ederek başladı ve geri yayılım ile optimizasyona kadar ilerledi.

## 1. Gözetimli Öğrenme ve Örnek Görevler

Sinir ağları bir gözetimli öğrenme (supervised learning, "eğitimli öğrenme") yöntemidir. Elimizde $x_i$ girişleri ve her girişin $y_i$ etiketi vardır; $i = 1, \dots, P$, yani $P$ tane gözlem vardır. Bu kümeye eğitim kümesi (training dataset) denir. Modelin parametreleri vardır ve bunlar öyle eğitilmelidir ki model $x$ verildiğinde doğru $y$'yi üretsin.

Slaytta üç örnek görev gösterildi (ekrandan, 00:10:00):

| Görev | Giriş | Çıkış | Türü |
|---|---|---|---|
| Classification | Köpek resmi | "dog" | Sınıflandırma |
| Denoising | Gürültülü biber resmi | Temiz resim | Regresyon |
| OCR | El yazısı rakamlar | "2 3 4 5" | Yapılandırılmış tahmin |

Sınıflandırmada resmin tamamına tek bir etiket verilir: "burada köpek var, yanında çim var" denmez, bütün resme "köpek" denir. Regresyon, çıktının bir ya da birden çok sayı olmasıdır. Gürültü gidermede (denoising) her piksel için karşılık gelen pikselde doğru sayının üretilmesi istenir; resimler sayılardan oluştuğu için bu bir regresyon problemi olarak düşünülebilir. Çıktıda 2, 3, 4, 5 gibi birden çok parçanın olduğu daha ayrıntılı uygulamalara yapılandırılmış tahmin (structured prediction) denir; OCR bunun bir örneğidir.

"Derin" (deep) denince akla katman sayısı çok olan sinir ağları gelir: 16, 100, 200 ya da daha fazla katmanlı yapılar. Bu yapılarla yapılan öğrenmeye genelde derin öğrenme denir.

## 2. Sinir Ağı: Fonksiyonların Bileşimi

Varsayımlar şunlardır: giriş imgesi vektöre çevrilmiştir (satırlar art arda dizilerek tek bir vektör yapılmıştır) ve hedef etiket ayrıktır (köpek, kedi gibi). Giriş verip çıkış aldığımız için sinir ağı bir fonksiyondur. Sinir ağlarında basit fonksiyonların bileşiminden oluşan bir sistem tercih edilir ve bu bileşim doğrusal değildir.

Slayttaki örnek ağ (ekrandan, 00:15:00):

```text
x --> [ max(0, W1 x) ] --> h1 --> [ max(0, W2 h1) ] --> h2 --> [ W3 h2 ] --> o
```

- $x$: giriş
- $h^1$: 1. katman gizli birimleri
- $h^2$: 2. katman gizli birimleri
- $o$: çıkış

Her kutu bir katmanı temsil eder. $x$ dikey bir vektör olarak düşünülür ve $W^1$ matrisiyle çarpılır. Bir sonraki katmanın kaç boyutlu olmasını istiyorsak $W$'nin satır sayısı ona göre ayarlanır.

### 2.1 Boyut örneği

Hoca slayt üzerine şu örneği yazdı (ekrandan, 00:15:00):

- Verilen: giriş $400 \times 400$ piksel, çıkış 10 sınıf.
- Giriş boyutu: $400 \times 400 = 160\,000$.
- 160 000'den 10'a adım adım inmek için ara bir değer seçilir: $h^1$ 80 000 boyutlu olsun. Bunun için $W^1$'in satır sayısı 80 000, sütun sayısı 160 000 olmalıdır.
- $W^1x$ çarpımı 80 000 satırlı bir vektör verir. Ama bu henüz $h^1$ değildir: sonuç doğrusal olmayan fonksiyondan (ReLU, $\max(0, \cdot)$) geçirilir ve $h^1$ elde edilir.
- $h^2$ 40 000 boyutlu olsun: $W^2$ $40\,000 \times 80\,000$ olur, yine ReLU uygulanır.
- Son katmanda 40 000'den 10'a inmek için $W^3$ $10 \times 40\,000$ olur. Son katmanda doğrusal olmayan fonksiyon yoktur; sonuç doğrudan çıkış $o$ olarak verilir.
- (ara adım eklendi) $W^1$'in eleman sayısı $80\,000 \times 160\,000 = 1{,}28 \times 10^{10}$'dur (python ile doğrulandı).

Slayttaki açıklamaya göre bu, "2 gizli katmanlı sinir ağı" ya da giriş ve çıkış da sayıldığında "4 katmanlı ağ"dır. Bazıları giriş katmanını da bir katman sayar.

Kullanılan doğrusal olmayan fonksiyon ReLU'dur: değer negatifse 0, değilse değerin kendisi. Başka doğrusal olmayan fonksiyonlar da kullanılabilir; önemli olan bir doğrusal olmayan fonksiyon kullanmaktır, ama farklı seçeneklerin başarısı farklı olabilir.

## 3. İleri Yayılım ve Yanlılık

$x$'ten başlayıp $o$'yu elde etmeye ileri yayılım (forward propagation) denir. Slaytta ilk katman için boyutlar ve formül şöyledir (ekrandan, 00:20:00):

$$x \in \mathbb{R}^D, \quad W^1 \in \mathbb{R}^{N_1 \times D}, \quad b^1 \in \mathbb{R}^{N_1}, \quad h^1 \in \mathbb{R}^{N_1}$$

$$h^1 = \max(0, W^1x + b^1)$$

$W^1$ birinci katmanın ağırlık matrisi, $b^1$ birinci katmanın yanlılıklarıdır (bias). $u = \max(0, v)$ fonksiyonuna derin öğrenme literatüründe ReLU denir. Her çıkış gizli birimi önceki katmandaki bütün birimleri giriş olarak alır; böyle bir katmana "tam bağlı" (fully connected) denir.

### 3.1 Yanlılığın görevi

İlk örnekte söylenmeyen, ihmal edilen bir şey vardı: yanlılık. Uydurduğumuz fonksiyonda yanlılık olmazsa fonksiyon her zaman merkezden geçmek zorundadır. Yanlılık eklenince fonksiyon aşağı ya da yukarı kaydırılabilir. Bu yüzden katmanlar aslında $W^1x + b^1$, $W^2h^1 + b^2$, $W^3h^2 + b^3$ biçimindedir.

Bazen yanlılık doğrudan $W$'nin içine alınır; slaytlarda bazen yazılmamasının sebebi bu olabilir. Örnekte 160 000 boyutlu $x$ yerine 160 001 boyutlu bir $x$ düşünülür: ilk 160 000 eleman resmin pikselleri, son eleman 1'dir. Bu durumda $W^1$ matrisine son sütun olarak $b^1$ değerleri eklenir:

$$\begin{bmatrix} W^1 & b^1 \end{bmatrix} \begin{bmatrix} x \\ 1 \end{bmatrix} = W^1x + b^1$$

Böylece yanlılık $W$'nin bir parçasıymış gibi ele alınabilir. Ardından $x$'ten $h^1$, $h^1$'den $h^2$, $h^2$'den $o$ elde edilir.

## 4. Alternatif Gösterimler

Aynı işlemler farklı gösterimlerle çizilebilir (ekrandan, 00:25:00):

- Sol üst: tek blok, $h^k \to \max(0, W^{k+1}h^k) \to h^{k+1}$.
- Sağ üst: ağırlık bloğu $W^{k+1}$ ve ardından ayrı bir ReLU bloğu.
- Sol alt: vektörün her bileşeni bir nokta, iki katman arasında tek bir $W^{k+1}$ bağlantısı.
- Sağ alt: her bileşen bir nokta ($h^k_1, \dots, h^k_4$ ve $h^{k+1}_1, \dots, h^{k+1}_3$), noktalar arasında çizgiler. Her çizgi $W$ matrisinin bir elemanıdır, örneğin $w^{k+1}_{1,1}$ ya da $w^{k+1}_{3,4}$.

Nokta ve çizgi gösterimi, sinir ağlarının biyolojik benzerliğinden gelir: beyindeki sinir hücreleri ve aralarındaki sinapslar. Sinir ağları ilk başta bu benzetmeden yola çıkılarak ortaya çıktı. Zamanla bu benzerlikten çok, olayın küçük fonksiyonların bileşimi olması ve hatanın türev ile geriye yayılması öne çıktı. 3-5 girişli bir örnekte nokta gösterimi kullanışlıdır, ama 160 000 girişli bir resmi bu şekilde çizmek mümkün değildir; blok gösterim daha mantıklıdır.

## 5. Neden Doğrusal Olmayan Fonksiyon, Neden Çok Katman?

### 5.1 Doğrusal bileşim doğrusaldır

Slayttaki soru (ekrandan, 00:30:00): Katmanlar arasındaki eşleme neden doğrusal olamaz? Cevap: doğrusal fonksiyonların bileşimi yine doğrusal bir fonksiyondur; sinir ağı (tek katmanlı) lojistik regresyona indirgenir.

Hoca bunu tahtada şöyle gösterdi: doğrusal olmayan fonksiyon olmasaydı $o = W^3W^2W^1x$ olurdu. Bütün bu matrislerin çarpımı yine bir matristir, yani $o = Wx$. Bu da orijinal $x$'i tek bir matrisle çarpmak demektir.

Doğrusal bir fonksiyonla her şey sınıflandırılamaz. Hocanın çizdiği örnekte artılar ve daireler çapraz yerleşmiştir; tek bir doğruyla birbirinden ayrılamazlar. İki boyutta ayraç bir doğrudur, üç boyutta bir düzlemdir, daha yüksek boyutlarda hiperdüzlemdir. Yirmi boyutta bile hâlâ "düz" bir şeydir. Problem doğrusal olarak ayrılamıyorsa doğrusal bir ayraçla çözülemez; doğrusal olmayan bir fonksiyon gerekir.

### 5.2 ReLU ne yapar?

Slayttaki ikinci soru: ReLU katmanları ne sağlar? Cevap: parçalı doğrusal döşeme (piece-wise linear tiling); eşleme yerel olarak doğrusaldır (ekrandan, 00:30:00).

ReLU sıfıra kadar sıfır, sıfırdan sonra $y = x$ olarak devam eden bir fonksiyondur. Birkaç ReLU birleştirilerek uzay birden çok parçaya bölünebilir. ReLU sevilir, çünkü yerel olarak doğrusaldır ve türevi basittir: negatif tarafta 0, pozitif tarafta sabit 1. Sıfır noktasında türevi tanımlı değildir. Bunu sürekli hale getiren bazı versiyonları vardır, ama sonuçta ReLU ve benzerleri kullanılır.

> **Ders sonrası not:** Hoca ReLU'nun sıfırda bir "discontinuity" (süreksizlik) taşıdığını söyledi; ReLU fonksiyonunun kendisi süreklidir, sıfırda sıçrama yapan türevidir (türev 0'dan 1'e atlar). Sıfırda tanımsız olan da bu yüzden türevdir.

### 5.3 Neden çok katman?

Katmanlar hiyerarşik bir yapı kurmayı sağlar. Slayttaki ifadeye göre derin mimariler, sınıflar arasında paylaşılan dağıtık temsiller (distributed representations) kullandıkları için de verimlidir. Hoca bunu şöyle yorumladı: örneğin tekerlek hem kamyonlarda hem motosikletlerde vardır. Slaytta (ekrandan, 00:35:00) motosiklet ve kamyon için ikili özellik vektörleri gösterilir:

```text
motorbike: [1 1 0 0 0 1 0 1 0 0 0 0 1 1 0 1 ...]
truck:     [0 0 1 0 0 0 0 1 0 0 1 1 0 0 1 0 ...]
```

İki vektörde de aynı konumdaki 1, tekerlek özelliğine karşılık gelir; bu özellik hem kamyon hem motosiklet için faydalıdır. Katmanlardan birinde büyük bir değer tekerin varlığı anlamına gelebilir.

Hiyerarşik yapıda yukarı katmanlara çıktıkça daha karmaşık bileşenler ortaya çıkar. Evrişimli sinir ağlarında (ileride görülecek) ilk katmanların çıktıları düzenlenip bakıldığında Sobel filtresi gibi kenar bulma filtrelerine benzer. Orta katmanlarda tekerlek, daireler, yaylar, yarım daireler ve dikdörtgen gibi yapılar ortaya çıkmaya başlar. Son katmanlarda daha üst düzey özellikler bir araya gelir.

## 6. Gizli Birimlerin Yorumu ve Ağ Tasarımı

Slayttaki sorular ve cevaplar (ekrandan, 00:40:00):

- Bir gizli birim ne yapar? Bir sınıflayıcı ya da bir özellik bulucu olarak düşünülebilir.
- Kaç katman, kaç gizli birim? Cevap çapraz doğrulama (cross-validation) ya da hiperparametre arama yöntemleridir. Genel olarak ağ ne kadar geniş ve derinse eşleme o kadar karmaşıktır.
- Ağırlık matrisleri nasıl belirlenir? Ağırlıklar ve yanlılıklar öğrenilir. Önce mevcut eşlemenin kalitesini ölçen bir ölçüt tanımlanmalı, sonra parametreleri ayarlayan bir yöntem tanımlanmalıdır.

### 6.1 Özellik bulucu olarak gizli katmanlar

K en yakın komşu ya da yapay sinir ağlarının ilk versiyonları özellikler (feature) üzerinde çalışırdı. Klasik yaklaşımda resimden özellik çıkarılır: dersin önceki bölümünde görülen Harris bölgeleri bulunur, bu bölgelerden 128×1 boyutlu SIFT özellikleri çıkarılır ve bunlar bir sınıflayıcıya (hocanın tahtaya yazdığı SVM, KNN ya da YSA) verilir. Bu derste ise sinir ağına imge olduğu gibi verildi. O zaman aradaki özellik çıkarmayı sinir ağının gizli katmanları yapar. Popüler mimarilerin son katmanlarına bakıldığında çoğu zaman bildiğimiz klasik YSA görülür; sanki özellikler çıkarılıp bir YSA'ya veriliyormuş gibi bir durum oluşur.

Katman ve gizli birim sayısının kesin bir cevabı yoktur. Problemin zorluğuna ve veri miktarına bağlıdır. Hocaya göre burası biraz sanatçılığa, ustalığa dönüşür: deneyimle, çalışa çalışa, püf noktaları öğrenilerek bilinir.

### 6.2 Başlangıç değerleri

$W$ ve $b$ değerleri başlangıçta rastgele, küçük, sıfıra yakın (ama sıfır olmayan) değerlerle atanır. Sonra sinir ağı geri yayılım sayesinde bu değerleri günceller, yani öğrenir.

## 7. Ağ Ne Kadar İyi? Softmax ve Negatif Log-Olabilirlik

Öğrenme, başlangıç değerlerini birazcık birazcık değiştirmek demektir. Bunun için önce bir kalite ölçütü gerekir: $x$ verildiğinde çıkan $o$ ne kadar iyi? Sonra bu iyiliğe bağlı olarak $W$ ve $b$'yi güncelleyen bir yöntem gerekir. İyilik bir kayıp (loss) fonksiyonuyla ölçülür. Kayıp tek bir $x$ için tahminin ne kadar iyi olduğunu söyler; $P$ örneğin hepsinin kaybı toplanır ve bu toplam en küçüklenmeye çalışılır.

Farklı kayıp fonksiyonları kullanılabilir. Hoca ilk akla gelenin bileşen bileşen farkların karelerinin toplamının karekökü, yani Öklid uzaklığı olduğunu söyledi ($L = \sqrt{(y_1 - o_1)^2 + \dots}$, ekrandan, 00:50:00). Ancak yıllar içinde sinir ağlarında hangi doğrusal olmayan fonksiyonun ve hangi kayıp fonksiyonunun başarılı olduğu çok araştırıldı. Sınıflandırmada negatif log-olabilirlik (negative log-likelihood) kaybının iyi sonuç verdiği görüldü. Slayta göre bu kayıp az sayıda sınıfın sınıflandırılması için iyidir (ekrandan, 00:50:00).

### 7.1 Etiket ve çıktı

Etiket şu şekilde temsil edilir: $C$ sınıf varsa (örnekte 10), $y$ vektöründe doğru sınıfın yerinde 1, diğerlerinde 0 bulunur:

$$y = [0\;0 \dots 0\;1\;0 \dots 0]$$

Çıktı $o$ da 10 değerlidir (160 000 giriş 10 değere indirilmişti). Ama bunlar kesin 0 ve 1 olmaz; negatif, pozitif, 1000 ya da 100 000 gibi büyük ya da küçük değerler olabilir. Ağ iyi çalışıyorsa doğru sınıfa karşılık gelen değer diğerlerine göre büyük gelir. Bu yüzden karar en büyük değerin (maksimumun) hangi sınıfa ait olduğuna bakılarak verilebilir: maksimum köpek konumundaysa "bu imge köpektir" denir. Ama önce bir hata fonksiyonu tanımlanmalıdır.

### 7.2 Softmax: değerleri olasılığa çevirmek

Çıktı değerleri olasılığa dönüşecek şekilde değiştirilir. Olasılığın özellikleri şunlardır:

- Olasılık negatif olamaz; değerler pozitiftir.
- Örneklem uzayındaki bütün olasılıkların toplamı 1'dir. Hocanın örneğinde hava için örneklem uzayı $\Omega = \{\text{güneşli}, \text{yağmurlu}, \text{bulutlu}\}$ olsun; üç olasılığın toplamı 1'dir.

Bunlara bir üçüncü istek eklenir: doğru tahmin edildiyse en büyük değer hâlâ doğru sınıfa ait olmalıdır.

Slayttaki softmax formülü (ekrandan, 00:50:00):

$$p(c_k = 1 \mid x) = \frac{e^{o_k}}{\sum_{j=1}^{C} e^{o_j}}$$

Adım adım:

1. Her $o_k$'nin üsteli alınır. Üstel fonksiyon her zaman pozitiftir. Hocanın sorusu: $x = -2$ için $e^{-2}$ nedir? Cevap $1/e^2 \approx 0{,}135$'tir (python ile doğrulandı). $x$ negatif yönde büyüdükçe $e^x$ hızla sıfıra yaklaşır ama negatif olmaz; $e^{-1000}$ sıfıra çok yakın ama pozitiftir. Sıfırda $e^0 = 1$'dir. Pozitif tarafta çok hızlı büyür; $e^{1000}$ çok büyük bir pozitif sayıdır.
2. Üstel fonksiyon monoton artandır: $o_k$ en büyükse $e^{o_k}$ da en büyüktür. Hatta fark doğrusal ölçekten öte açılır; büyük değer daha da büyük olur.
3. Bütün üstel değerler toplanır ($\sum_{j=1}^{C} e^{o_j}$) ve her eleman bu toplama bölünür. Böylece $p_1 + \dots + p_{10} = 1$ olur.

Artık bu sayılar olasılık olarak okunabilir: ilk değer resmin uçak olma olasılığı, ikinci değer kedi olma olasılığı gibi. Resim gerçekten köpekse köpek olasılığının en büyük olması istenir.

### 7.3 Koşullu olasılık gösterimi

Formüldeki dikey çizgi koşullu olasılığı gösterir. Hocanın örneği (ekrandan, 01:10:00): sabah perdeyi açmadan önce bugün yağmur yağma olasılığı $P(\text{yağmur})$ diyelim ki 0,50'dir. Perdeyi açıp kara bulutlar görünce yağmur olasılığı artar: $P(\text{yağmur} \mid \text{bulut}) = 0{,}80$. Dikey çizgi "verildiğinde" anlamına gelir.

Buna göre $p(c_k = 1 \mid x)$, "$x$ girişi verildiğinde $k$ sınıfının 1 olma olasılığı" diye okunur. $y$'de yalnız 0 ve 1 olduğu için bu, örneğin "köpek olma olasılığı" demektir. Hoca bu çizginin bazen bir olasılık fonksiyonunun parametrelerini ayırmak için de kullanıldığını gördüğünü ekledi.

### 7.4 Negatif log-olabilirlik kaybı

Slayttaki örnek başına kayıp (ekrandan, 00:50:00):

$$L(x, y; \theta) = -\sum_j y_j \log p(c_j \mid x)$$

Softmax ile bir $p$ vektörü elde edilir; her eleman karşılık gelen sınıfın olasılığıdır. Şimdi bu vektörden, $y$ ile $p$ arasındaki uzaklığı veren tek bir sayı elde edilmelidir. Bunun için $p$'nin logaritması alınıp $y$ ile eleman eleman çarpılır ve toplanır. $y$'de yalnız doğru sınıfın yeri 1 olduğu için diğer bütün terimler sıfırlanır; geriye yalnız doğru sınıfın $\log p$ değeri kalır.

Olasılık 0 ile 1 arasında olduğundan logaritma da bu aralıkta incelenir: $\log 1 = 0$ ve $x$ sıfıra yaklaştıkça $\log x$ hızla eksi sonsuza iner. Başındaki eksi işaretiyle $-\log p$, $p = 1$'de 0 olan ve $p$ küçüldükçe hızla büyüyen bir fonksiyondur. Kayıp bir uzaklık gibi düşünülür: tahmin doğruysa ve $p = 1$ ise kayıp 0'dır; iki değer birbirine yakınsa küçük, uzaksa büyük çıkar.

> **Ders sonrası not:** Hoca grafiği çizerken bir ara "tam sıfırda logaritma birdir" dedi. Doğrusu $\log 1 = 0$'dır; $x \to 0^+$ iken $\log x \to -\infty$, dolayısıyla $-\log x \to +\infty$ olur. Hoca daha sonra değerlerin 0 ile 1 arasında olduğunu hatırlatarak grafiği bu şekilde düzeltti.

Formüldeki $\theta$, bütün $W^1, W^2, W^3$ ve $b^1, b^2, b^3$ parametrelerini içeren bir vektör gibi düşünülebilir; öğrenmede değiştirilecek olan bunlardır.

## 8. Eğitim ve Gradyan İnişi

### 8.1 Eğitim problemi

Slayttaki eğitim tanımı (ekrandan, 00:45:00): Öğrenme, kaybın (artı bir düzenlileştirme teriminin) bütün eğitim kümesi üzerinde parametrelere göre en küçüklenmesidir.

$$\theta^* = \arg\min_\theta \sum_{n=1}^{P} L(x^n, y^n; \theta)$$

Kayıp bütün girişler için hesaplanıp toplanır ve bu toplamı en küçükleyen $\theta$, yani $W$ ve $b$'ler bulunur. Böylece model eğitilmiş olur. Kullanım zamanında test $x$'i verilip bulunan $W$ ve $b$'lerle işlem yapılır ve sonuç elde edilir. Optimizasyon terminolojisinde yıldız (*) optimum değeri gösterir.

Fonksiyon son derece karmaşıktır: $x$ $W^1$ ile çarpılır, ReLU'dan geçer, sonra $W^2$ ile çarpılır ve böyle devam eder. Slayttaki soru: Parametrelerin karmaşık bir fonksiyonu nasıl en küçüklenir? Cevap: zincir kuralı, diğer adıyla geri yayılım (ekrandan, 01:15:00).

### 8.2 Türev ve yinelemeli optimizasyon

Türev, optimizasyonda kullanıldığı için işin içine girer. Yinelemeli optimizasyonda rastgele bir $x_0$ ile başlanır ve $x_0$'daki türev bulunur. Türev, fonksiyona o noktada teğet olan doğrunun eğimidir (ekrandan, 01:20:00):

$$\frac{dy}{dx} = \lim_{\Delta x \to 0} \frac{\Delta y}{\Delta x}$$

Eğim pozitifse türev pozitif, negatifse türev negatiftir. Bu, yinelemeli optimizasyona fikir verir: türev pozitifse $x_0$'dan türevin bir miktarı çıkarılırsa minimuma doğru gidilir. Bu miktarı ayarlamak için bir ağırlık parametresi konur (hoca buna $\eta$, "nü" dedi):

$$x_1 = x_0 - \eta \frac{dy}{dx}$$

Bu işlem bir döngü içinde tekrarlanırsa adım adım minimuma ulaşılır. Buna gradyan inişi (gradient descent) optimizasyonu denir. Çok boyutta türev yerine gradyan kullanılır; iki boyutlu bir çukurda zikzaklarla yavaş yavaş dibe inilir. İki değişkenli bir fonksiyon için gradyan, kısmi türevlerden oluşan vektördür:

$$\nabla f(x_1, x_2) = \left( \frac{\partial f}{\partial x_1}, \frac{\partial f}{\partial x_2} \right)$$

Gradyanın eksi yönünde gidilirse fonksiyonun azalacağı mantığı burada da geçerlidir.

Sinir ağında en küçüklenecek fonksiyon toplam kayıptır (hoca buna $S$ dedi). $S$'nin gradyanı $\theta$'ya göre alınır: $\nabla_\theta S$, örneğin $W^1$'in ilk elemanına, $W^2$'nin ikinci elemanına, $b^3$'ün onuncu elemanına göre kısmi türevler gibi, eğitilecek bütün parametrelere göre türevlerden oluşan bir vektördür. Sorun burada ortaya çıkar: basit bir fonksiyonun türevi kolayca alınır, ama son derece karmaşık bir fonksiyonun gradyanı nasıl alınır? Cevabı 1986'da Rumelhart ve arkadaşlarının "Learning internal representations by back-propagating errors" makalesi verdi; bu fikir türevin zincir kuralıyla adım adım alınmasını sağlar.

## 9. Geri Yayılım

### 9.1 Softmax girişine göre türev

Geri yayılım önce kaybın $o$'ya göre türevini bulmakla başlar. Slaytta (ekrandan, 01:50:00) softmax formülü kayıp formülüne yerleştirilip $o$'ya göre türev alınınca şu sonuç verilir:

$$\frac{\partial L}{\partial o} = p(c \mid x) - y$$

Hoca bu türevin analitik çıkarılışını tahtada denedi. İki sınıf için kayıp şöyle yazıldı (ekrandan, 01:55:00):

$$L = -y_1 \log p(c_1 \mid x) - y_2 \log p(c_2 \mid x), \qquad p(c_1 \mid x) = \frac{e^{o_1}}{e^{o_1} + e^{o_2}}$$

Logaritmanın özelliğiyle ilk terim $-y_1\left(\log e^{o_1} - \log(e^{o_1} + e^{o_2} + \dots)\right) = -y_1\left(o_1 - \log(e^{o_1} + e^{o_2} + \dots)\right)$ olur. $o_1$'e göre türev alınırken ikinci terimde zincir kuralı gerekir; sonunda olasılık ifadesi yeniden ortaya çıkar. Hoca türetmeyi derste tamamlamadı ve bunun kâğıt kalemle çıkarılabileceğini, modern sinir ağı kütüphanelerinin bu türevleri zaten otomatik hesapladığını söyledi.

> **Ek bilgi (derste anlatılmadı):** Türetmenin tamamı şöyledir: $L = -\sum_j y_j o_j + \left(\sum_j y_j\right)\log\sum_i e^{o_i}$ ve $\sum_j y_j = 1$ olduğundan $\partial L/\partial o_k = -y_k + e^{o_k}/\sum_i e^{o_i} = p_k - y_k$. Sonuç, sonlu farklarla hesaplanan sayısal gradyanla python'da karşılaştırılarak doğrulandı.

Hoca bir de toplam kaybın $S = L_1 + L_2 + \dots + L_P$ her $L_i$'ye göre türevinin 1 olduğunu, bu yüzden $\partial S/\partial L$'nin birlerden oluşan bir vektör olduğunu ve çarpımda etkisiz kaldığı için slaytta ayrıca yazılmadığını düşündüğünü söyledi.

### 9.2 Zincir kuralıyla geriye doğru

Bir sonraki adımda $L$'nin $W^3$'e ve $h^2$'ye göre türevleri gerekir. Zincir kuralına göre:

$$\frac{\partial L}{\partial W^3} = \frac{\partial L}{\partial o}\frac{\partial o}{\partial W^3}, \qquad \frac{\partial L}{\partial h^2} = \frac{\partial L}{\partial o}\frac{\partial o}{\partial h^2}$$

Güzel taraf şudur: $\partial L/\partial o$ bir önceki adımda zaten hesaplanmıştı. Bu katmanda yalnız yerel hesaplama, yani $\partial o/\partial W^3$ ve $\partial o/\partial h^2$ gerekir. Aynı şekilde $\partial L/\partial h^1$ ve $\partial L/\partial W^2$ bulunurken $\partial L/\partial h^2$ kullanılır, $\partial L/\partial W^1$ için de bir üst katmandan gelen türev kullanılır. Türev ifadeleri geriye doğru dağıtılır; "backward propagation" adı buradan gelir. Sonunda kaybın bütün parametrelere göre türevi elde edilmiş olur.

### 9.3 Geri yayılım hakkında sorular

Slayttaki sorular ve cevaplar (ekrandan, 02:00:00):

- Geri yayılım yalnız ReLU katmanlarıyla mı çalışır? Hayır; hemen her yerde (a.e.) türevlenebilir her dönüşüm çalışır. ReLU yerine başka fonksiyonlar da kullanılabilir, ama deneysel çalışmalarda ReLU'nun iyi sonuç verdiği görülmüştür.
- Geri yayılımın hesaplama maliyeti nedir? Yaklaşık iki ileri yayılım kadardır (her katmanda hem girişe hem parametrelere göre gradyan hesaplanır). Bu çok düşük bir maliyettir; geri yayılımın asıl özelliği türevleri çok hızlı hesaplamasıdır.
- Not: İleri ve geri yayılım birbirinin eşidir (dual):

| İşlem | İleri yayılım (FPROP) | Geri yayılım (BPROP) |
|---|---|---|
| SUM | İki giriş toplanır, tek çıkış | Gelen türev iki kola kopyalanır |
| COPY | Tek giriş iki kola kopyalanır | İki koldan gelen türevler toplanır |

## 10. Optimizasyon: SGD, Momentum ve Mini-Batch

Parametrelerin yeni değeri, kaybın o parametreye göre türevi (gradyan) bir sayıyla ağırlıklandırılıp çıkarılarak bulunur. Slayttaki formüller (ekrandan, 02:05:00):

Stochastic Gradient Descent (mini-batch'ler üzerinde):

$$\theta \leftarrow \theta - \eta \frac{\partial L}{\partial \theta}, \qquad \eta \in (0, 1)$$

Stochastic Gradient Descent with Momentum:

$$\theta \leftarrow \theta - \eta \Delta, \qquad \Delta \leftarrow 0{,}9\,\Delta + \frac{\partial L}{\partial \theta}$$

Gradyan doğrudan çıkarılırsa adımlar çok büyük olur: minimumun karşı tarafına geçilir, gereksiz ileri geri atlamalar olur. Bu yüzden küçük adımlarla gidilmek istenir ve $\eta$ küçük bir sayı seçilir. Hoca pratikte kullanılan değeri tam hatırlamadığını söyledi. <!-- BELİRSİZ: hocanın pratikte kullanılan öğrenme oranı için söylediği değer altyazıda "0-25" olarak geçiyor; değer anlaşılamadı. -->

Slaytın da belirttiği gibi güncelleme kuralının birçok farklı varyantı vardır. Hoca momentum formülündeki $\Delta$'nın ne olduğunu öğrencilere sordu ve kendisi bunu zaman içinde değişen, bir nevi hız gibi davranan bir katsayı olarak yorumladı.

> **Ders sonrası not:** Momentumlu SGD'de $\Delta$ bir katsayı değil, geçmiş gradyanların üstel ağırlıklı birikimidir (hız, velocity). Her adımda eski $\Delta$'nın 0,9'u korunup yeni gradyan eklenir; parametre bu birikmiş yönde güncellenir. Böylece tutarlı yönlerde adımlar büyür, salınımlar sönümlenir.

### 10.1 Mini-batch

Güncellemenin hangi sıklıkla yapılacağı da çok çalışılmıştır. Diyelim ki $P$ = 1 milyon imge var. Bütün 1 milyon imge ağdan geçirildikten sonra mı $\theta$ güncellenmeli, yoksa her imgeden sonra mı? Pratikte veri mini-batch'lere ayrılır; örneğin 1000'lik batch'ler. 1000 imge ağdan geçirilir, ardından gradyan güncellemesi yapılır. Buna mini-batch'ler üzerinde stokastik gradyan inişi denir.

## 11. Matlab Oyuncak Kodu: Sinir Ağı Eğitici

Slaytta formüllerin Matlab'da yazılmış bir "oyuncak kodu" (toy code) gösterildi (ekrandan, 02:10:00):

```matlab
% F-PROP
for i = 1 : nr_layers - 1
  [h{i} jac{i}] = nonlinearity(W{i} * h{i-1} + b{i});
end
h{nr_layers-1} = W{nr_layers-1} * h{nr_layers-2} + b{nr_layers-1};
prediction = softmax(h{l-1});

% CROSS ENTROPY LOSS
loss = - sum(sum(log(prediction) .* target)) / batch_size;

% B-PROP
dh{l-1} = prediction - target;
for i = nr_layers - 1 : -1 : 1
  Wgrad{i} = dh{i} * h{i-1}';
  bgrad{i} = sum(dh{i}, 2);
  dh{i-1} = (W{i}' * dh{i}) .* jac{i-1};
end

% UPDATE
for i = 1 : nr_layers - 1
  W{i} = W{i} - (lr / batch_size) * Wgrad{i};
  b{i} = b{i} - (lr / batch_size) * bgrad{i};
end
```

Hoca kodu satır satır şöyle yorumladı:

- **F-PROP:** Her katmanda o katmanın $W$'si bir önceki katmanın $h$'si ile çarpılır, yanlılık eklenir ve doğrusal olmayan fonksiyona (ReLU) verilir. Fonksiyon katmanın çıktısı $h$'yi ve `jac`'ı döndürür. `jac` Jacobian'dır: bir vektörün bir vektöre göre türevi bir matristir, yani türev matrisi. Geri yayılımda gereken yerel türev böylece ileri yayılım sırasında saklanır. Döngü 1'den başladığı için ilk adımda `h{0}` kullanılır; bu giriş $x$'tir (kod sözde kod gibi yazılmıştır). Son katman doğrusal olmayan fonksiyon olmadan yeniden hesaplanır (son katmanda ReLU yoktu) ve softmax'e verilir. Softmax'in çıktısı aslında $o$ değil, olasılık vektörü $p$'dir; kodda buna `prediction` denmiştir.
- **Kayıp:** Tahminin logaritması alınır, hedefle (`target`, yani $y$) eleman eleman çarpılır. İki kez `sum` alınmasından, bunun bir matris olduğu (her sütun bir örnek) anlaşılır. Sonuç batch boyutuna (örneğin 1000) bölünür ve ortalama kayıp elde edilir.
- **B-PROP:** Geri yayılım `prediction - target` ile başlar; bu, 9.1'deki $\partial L/\partial o = p - y$ sonucudur. Matlab'da `nr_layers - 1 : -1 : 1` geriye doğru tek tek gitme gösterimidir. Ağırlık gradyanı `dh{i}` ile `h{i-1}`'in transpozunun çarpımıdır. Bir alt katmana aktarılacak türev, $W$'nin transpozu ile `dh{i}`'nin çarpımının bir önceki katmanın Jacobian'ıyla eleman eleman (`.*`) çarpımıdır.
- **UPDATE:** `lr` öğrenme oranıdır (formüldeki $\eta$). Gradyan `lr / batch_size` ile ağırlıklandırılıp $W$ ve $b$'den çıkarılır.

Hoca, `bgrad` hesabındaki `sum(dh{i}, 2)` içindeki 2'nin nereden geldiğini derste çözemediğini söyledi ve bunun kâğıt kalemle denklemlerle ilişkilendirilerek anlaşılması gerektiğini belirtti. Ayrıca kodu Python'a çevirmenin konuyu oturtmak için faydalı olacağını söyledi.

> **Ders sonrası not:** Matlab'da `sum(A, 2)` ikinci boyut boyunca, yani her satırın sütunlarını toplar. `dh{i}` matrisinde her sütun mini-batch'teki bir örneğe karşılık geldiği için `sum(dh{i}, 2)`, yanlılık gradyanının batch'teki bütün örnekler üzerinden toplanmasıdır (büyük olasılıkla slaytın kastettiği budur). Yanlılık her örneğe aynı şekilde eklendiği için gradyanı örneklerin gradyanlarının toplamıdır; `lr / batch_size` ölçeklemesiyle bu toplam ortalamaya çevrilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): Katmanlar arasındaki eşleme neden doğrusal olamaz?

> **Cevap (derste verildi):** Doğrusal fonksiyonların bileşimi doğrusaldır: $W^3W^2W^1x = Wx$. Ağ tek katmanlı lojistik regresyona indirgenir ve doğrusal ayrılamayan problemleri çözemez.

**Soru 2** (ekrandan, 00:30:00): ReLU katmanları ne sağlar?

> **Cevap (derste verildi):** Parçalı doğrusal bir döşeme; eşleme yerel olarak doğrusaldır. Birkaç ReLU birleştirilerek uzay doğrusal olmayan biçimde bölünebilir.

**Soru 3** (ekrandan, 00:40:00): Bir gizli birim ne yapar? Kaç katman ve kaç gizli birim kullanılmalıdır? Ağırlık matrisleri nasıl belirlenir?

> **Cevap (derste verildi):** Gizli birim bir sınıflayıcı ya da özellik bulucu olarak görülebilir. Katman ve birim sayısı çapraz doğrulama ya da hiperparametre aramasıyla seçilir; ağ genişleyip derinleştikçe eşleme karmaşıklaşır. Ağırlıklar ve yanlılıklar öğrenilir: önce bir kalite ölçütü (kayıp), sonra parametreleri ayarlayan bir yöntem (geri yayılım + gradyan inişi) tanımlanır.

**Soru 4** (derste sözlü, 00:53:26): Negatif bir sayının, örneğin $-2$'nin üsteli nedir?

> **Cevap (derste verildi):** $e^{-2} = 1/e^2 \approx 0{,}135$. Üstel fonksiyon negatif tarafta sıfıra yaklaşır ama hep pozitif kalır; bu yüzden softmax'te değerleri pozitife çevirmek için kullanılır.

**Soru 5** (ekrandan, 01:15:00): Parametrelerin karmaşık bir fonksiyonu nasıl en küçüklenir?

> **Cevap (derste verildi):** Zincir kuralıyla, yani geri yayılımla. Geri yayılım, çok katmanlı bir sinir ağında kaybın parametrelere göre gradyanını hesaplama yöntemidir; gradyan bulunduktan sonra gradyan inişiyle parametreler güncellenir.

**Soru 6** (ekrandan, 02:00:00): Geri yayılım yalnız ReLU katmanlarıyla mı çalışır? Hesaplama maliyeti nedir?

> **Cevap (derste verildi):** Hayır, hemen her yerde türevlenebilir her dönüşümle çalışır. Maliyeti yaklaşık iki ileri yayılım kadardır, çünkü her katmanda hem girişe hem parametrelere göre gradyan hesaplanır.

**Soru 7** (derste sözlü, 02:03:09): Momentumlu SGD formülündeki $\Delta$ nedir?

> **Çözüm (derste verilmedi):** Derste kesin bir cevap verilmedi. $\Delta$, geçmiş gradyanların üstel ağırlıklı birikimidir: $\Delta \leftarrow 0{,}9\,\Delta + \partial L/\partial\theta$. Parametre $\theta \leftarrow \theta - \eta\Delta$ ile bu birikmiş yönde güncellenir; 0,9 eski bilginin ne kadar korunacağını belirler.

**Soru 8** (derste sözlü, 02:19:03): Oyuncak koddaki `bgrad{i} = sum(dh{i}, 2)` satırında 2 nereden gelir?

> **Çözüm (derste verilmedi):** Matlab'da `sum(A, 2)` ikinci boyut boyunca toplar. `dh{i}`'nin her sütunu batch'teki bir örnek olduğundan bu satır, yanlılık gradyanını batch'teki örnekler üzerinden toplar. Bir örnek için $\partial L/\partial b^i = \partial L/\partial (W^ih^{i-1} + b^i)$ olduğundan, batch için bu türevlerin toplamı alınır.

## Dersin Toparlaması

Bu derste sinir ağlarının temel çalışma mantığı baştan sona işlendi. Bir sinir ağı, giriş vektörünü ağırlık matrisleriyle çarpıp yanlılık ekleyen ve sonucu ReLU gibi doğrusal olmayan fonksiyonlardan geçiren katmanların bileşimidir. Doğrusal olmayan fonksiyon olmadan ağ tek bir doğrusal modele indirgenir. Çok katman ise kenarlardan nesne parçalarına uzanan hiyerarşik ve sınıflar arasında paylaşılan özellikler öğrenmeyi sağlar; gizli katmanlar klasik yöntemlerdeki elle özellik çıkarmanın (Harris + SIFT) yerini alır.

Ağın kalitesi, çıktıları softmax ile olasılığa çevirip negatif log-olabilirlik kaybıyla ölçülür. Eğitim, bütün eğitim kümesi üzerindeki toplam kaybı en küçükleyen parametreleri bulmaktır. Gradyan geri yayılımla hesaplanır: $\partial L/\partial o = p - y$'den başlayıp zincir kuralıyla katman katman geriye gidilir ve her adımda bir önceki türev yeniden kullanılır. Parametreler mini-batch'ler üzerinde SGD ya da momentumlu SGD ile küçük adımlarla güncellenir. Matlab oyuncak kodu bu adımların hepsini birkaç satırda bir araya getirir. Sıradaki konu evrişimli sinir ağlarıdır (convolutional neural networks).

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
