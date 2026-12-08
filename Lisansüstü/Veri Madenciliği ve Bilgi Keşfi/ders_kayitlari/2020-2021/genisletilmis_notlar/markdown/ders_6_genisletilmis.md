# Ders 6 Genişletilmiş Notu: Karar Ağaçları ile Sınıflama ve Aşırı Öğrenme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Naive Bayes uygulamasına dair hatırlatmalar
- 2. Sınıflama modeli kurmanın genel yaklaşımı
- 3. Karar ağaçlarının yapısı ve kredi kartı promosyonu örneği
- 4. Bölme senaryoları ve karar ağacı oluşturma adımları
- 5. Entropi ve bilgi kazancı
- 6. Örnek 1: buys_computer veri seti
- 7. Örnek 2: dört sınıflı hafta sonu örneği
- 8. Örnek 3: nümerik öz nitelikli veri
- 9. Aşırı öğrenme (overfitting)
- 10. Model seçimi ve genelleme hatasının tahmini
- 11. İstatistiksel sınır ile bölme kararı
- Örnek Sorular

## 1. Naive Bayes Uygulamasına Dair Hatırlatmalar

Ders, bir önceki hafta görülen ilk sınıflama algoritması Naive Bayes sınıflayıcının uygulamasıyla ilgili hatırlatmalarla başladı. Kullanılan örnek veri, müşterilerin bölge, yaş, medeni durum, gelir, cinsiyet gibi bilgilerinden bir müşteri kategorisinin tahmin edildiği bir veri setiydi. Verinin %80'i eğitim, %20'si test için ayrılıyor; test örnekleri üzerinde doğru sınıflama oranı (başarı) hesaplanıyor.

Veri setindeki öz niteliklerin bir kısmı kategoriktir. Hazır kütüphane sınıfı bütün öz nitelikleri nümerik varsayarak çalışır. Hocanın önerdiği yaklaşım şöyledir:

- **Nümerik öz nitelikler:** Normal dağılım fonksiyonunun denklemi yazılır; her sınıf için o öz niteliğin ortalaması ve standart sapması verilerek olabilirlik (likelihood) değeri hesaplanır.
- **Kategorik öz nitelikler:** Normal dağılım kullanılmaz; olasılık eğitim verisi içinde sayma yoluyla bulunur. Öz nitelikler birbirinden bağımsız varsayıldığı için bu hesap kolaydır.

Öz niteliklerin yarısına yakını devre dışı bırakılıp yalnız birkaç nümerik öz nitelik kullanıldığında başarının düşük çıkması doğaldır. Kategorik öz nitelikler gerçek kategorik öz nitelik gibi (sayarak) modele katıldığında başarının ne kadar arttığına bakılabilir.

Python ile çalışmanın kolaylığı da vurgulandı: notebook ortamı bir yorumlayıcı gibi hızlı sonuç verir ve kodu açıklamalarla birlikte paylaşmayı sağlar. Jupyter, Spyder ya da Google Colab gibi ortamların hepsi kullanılabilir.

**Soru:** Naive Bayes için normalize edilmiş veriyi kullanmak şart mı? Normalize edilmemiş veriyle de çok yakın sonuç çıkıyor. **Cevap:** Naive Bayes mesafeye dayalı bir yöntem değildir; her öz nitelik sonuçta 0 ile 1 arasında bir olasılığa dönüştürülür. Bu yüzden normalizasyon burada kilit bir rol oynamaz. Mesafeye dayalı bir algoritma çalıştırılsaydı normalizasyon yapılmadan olmazdı.

## 2. Sınıflama Modeli Kurmanın Genel Yaklaşımı

Naive Bayes'ten sonra ikinci sınıflama yöntemi olarak karar ağaçlarına geçildi. Dersin ilk iki saati üç örnekle karar ağaçlarına, son saati aşırı öğrenme kavramına ayrıldı.

Slayttaki genel şemada (ekrandan, 00:25:00) on satırlık bir eğitim kümesi (Attrib1, Attrib2, Attrib3 ve Class sütunları) bir öğrenme algoritmasına verilir; algoritma bir model öğrenir (induction). Sınıfı "?" olan beş satırlık test kümesine bu model uygulanarak etiketler tahmin edilir (deduction).

Veri genellikle eğitim ve test diye ikiye ayrılır. Bazı çalışmalarda üçüncü bir küme, doğrulama (validation) kümesi gerekir. Doğrulama kümesi, kullanılan yöntemin ihtiyaç duyduğu parametrelerin hangi değerleri alması gerektiğine karar vermek için kullanılır. Test kümesi ise diğer ikisinden bağımsız olmalı, hiçbir şekilde örtüşmemelidir.

Sistemin başarısını ölçmek için test kümesinin gerçek etiketleri (ground truth) de bilinir. Modelin tahmin ettiği etiket gerçek etiketle karşılaştırılarak başarı hesaplanır.

## 3. Karar Ağaçlarının Yapısı ve Kredi Kartı Promosyonu Örneği

### 3.1 Yapı

Karar ağacı akış diyagramına benzeyen bir ağaç yapısıdır ve sınıf etiketi bilinen eğitim örnekleriyle oluşturulur.

- **Ara düğümler (internal node):** Test işleminin yapıldığı düğümlerdir; testte veri setinin öz nitelikleri kullanılır.
- **Yapraklar (leaf node, terminal node):** Tahmin edilen sınıf etiketini gösterir. Bir test örneği hangi yaprağa düşerse o yaprağın etiketini alır.
- **Kök düğüm (root node):** Ağacın en üstteki düğümüdür.

Kök düğüme hangi öz niteliğin yerleştirileceği ve öz niteliklerin hangi sırayla kullanılacağı çalışma için büyük önem taşır; bu seçim belli algoritmalarla yapılır.

### 3.2 Kredi kartı promosyonu örneği

Slayttaki veri setinde (ekrandan, 00:30:00) çıktı değişkeni hayat sigortası promosyonudur (Life Insurance Promotion, Yes/No). Giriş öz nitelikleri yıllık gelir aralığı (Income Range), kredi kartı sigortası (Credit Card Insurance), cinsiyet (Sex) ve yaştır (Age); tabloda 15 örnek vardır.

Gelir aralığı kök düğüme konursa dört dal oluşur:

| Dal | Yes | No | Toplam |
|---|---|---|---|
| 20-30K | 2 | 2 | 4 |
| 30-40K | 4 | 1 | 5 |
| 40-50K | 1 | 3 | 4 |
| 50-60K | 2 | 0 | 2 |

Amaç her dalın olabildiğince homojen, tek tip olmasıdır; buna saflık (purity) da denebilir. 50-60K dalında yalnız "evet" örnekleri vardır, saflığı en yüksek dal budur. 20-30K dalında ise saflık hiç yoktur, iki sınıftan eşit sayıda örnek vardır.

Kök düğüme kredi kartı sigortası konursa: "No" dalında 12 örnek vardır ve 6 evet, 6 hayır olarak tamamen karışıktır; "Yes" dalındaki 3 örneğin üçü de evettir. Küçük dal ideal olsa da büyük dal ayrıştırılamadığı için bu öz niteliği köke koymak iyi bir fikir değildir. Bu kararı gözle değil, birazdan görülecek hesapla veririz. Homojenliği ölçen kavram entropidir.

Yaş, bu veri setindeki tek nümerik öz niteliktir. Kök düğüm yapılırsa bir bölme noktası (splitting point, splitting value) gerekir: bu eşikten küçük veya eşit olanlar sol dala, büyük olanlar sağ dala yerleştirilir. Klasik algoritmada tek bir bölme noktası seçilir; çalışmayı genişletmek için bölme noktası sayısı artırılabilir. Standartta "küçük veya eşit" koşulu sol daldadır.

### 3.3 Algoritmanın kökeni

Algoritma ID3 adıyla geliştirilmiş, sonra iyileştirilip genişletilerek C4.5'e dönüşmüştür; farklı türevleri vardır. Karar ağaçları eğiticili öğrenmede temel (baseline) yöntemlerdendir ve yeni çıkan pek çok algoritmanın başarısı karar ağaçlarıyla karşılaştırılır.

> **Ek bilgi (derste anlatılmadı):** ID3 ve C4.5 algoritmaları büyük olasılıkla J. Ross Quinlan'a aittir. C4.5, ID3'e sürekli öz nitelikleri işleme, eksik değerlerle çalışma ve budama gibi yetenekler ekler.

## 4. Bölme Senaryoları ve Karar Ağacı Oluşturma Adımları

### 4.1 Üç bölme senaryosu

Slaytta (ekrandan, 00:35:00) bir $A$ öz niteliğine göre bölmenin üç durumu verilmiştir:

- **(a) $A$ ayrık değerli:** $A$ kaç farklı değer alıyorsa ($a_1, a_2, \dots, a_v$) düğümden o kadar dal çıkar. Örnekler: renk (red, green, blue, purple, orange) ve gelir (low, medium, high).
- **(b) $A$ sürekli değerli:** İki dal oluşur: $A \le \text{split\_point}$ ve $A > \text{split\_point}$. Örnek: gelir $\le 42{,}000$ ve $> 42{,}000$.
- **(c) $A$ ayrık değerli ve ikili ağaç isteniyor:** Düğümde $A \in S_A$? testi yapılır; yes ve no olmak üzere iki dal çıkar. Örnek: color $\in$ {red, green}?

### 4.2 Adımlar

1. Bir eğitim veri setine ihtiyaç vardır.
2. Veri setindeki öz niteliklerden sınıfları birbirinden ayırt etmede en etkili olanı belirlenir.
3. Veri bu öz niteliğe göre bölünür ve alt kümelere (subset) ayrılır.
4. Bölme işlemi, ağacın her dalında oluşan yeni alt kümeler ve kalan öz niteliklerle tekrarlanır.

Hangi öz niteliğin kök düğümde, hangilerinin sırayla ara düğümlerde yer alacağına bilgi kazancı (information gain) hesaplanarak karar verilir. Bu, entropiye dayanan bir yöntemdir.

## 5. Entropi ve Bilgi Kazancı

### 5.1 Entropi

Slayttaki tanıma göre entropi, rastgele bir örnek topluluğunun saflığını ya da saf olmayışını (impurity) karakterize eder. Pozitif ve negatif örnekler içeren bir $S$ kümesi için (ekrandan, 00:40:00):

$$\mathrm{Entropy}(S) = -(p_+ \log_2 p_+ + p_- \log_2 p_-)$$

Burada $S$ eğitim örneklerinden oluşan küme, $p_+$ pozitif örneklerin oranı, $p_-$ negatif örneklerin oranıdır.

Önceki derslerde düzenli ve düzensiz yapılar üzerinden tartışıldığı gibi: sınıfların olasılıkları eşit dağılmışsa entropi en büyük değerini alır; bir sınıf baskınlaştıkça entropi sıfıra iner. Saflığın göstergesi entropinin sıfıra yakın ya da sıfır olmasıdır.

### 5.2 Bilgi kazancı (ID3/C4.5)

Slayttaki tanımlar (ekrandan, 00:45:00):

- $p_i$: $D$ içindeki rastgele bir örneğin $C_i$ sınıfına ait olma olasılığı; $|C_{i,D}|/|D|$ ile tahmin edilir. $|D|$ kümenin eleman sayısını (cardinality), $|C_{i,D}|$ ise $D$ içinde $i$. sınıfa ait örnek sayısını gösterir.
- Bölmeden önce bir örneği sınıflamak için gereken beklenen bilgi (expected information, entropi):

$$\mathrm{Info}(D) = -\sum_{i=1}^{m} p_i \log_2(p_i)$$

- $A$ öz niteliğiyle $D$, $v$ parçaya bölündükten sonra gereken bilgi:

$$\mathrm{Info}_A(D) = \sum_{j=1}^{v} \frac{|D_j|}{|D|} \times I(D_j)$$

- $A$ üzerinde dallanmayla kazanılan bilgi:

$$\mathrm{Gain}(A) = \mathrm{Info}(D) - \mathrm{Info}_A(D)$$

$\mathrm{Info}_A(D)$ formülünde $j$, $A$'nın aldığı farklı değerler (dallar) üzerinde gezer. Kredi kartı promosyonu örneğinde gelir dört dala ayrıldığı için $j = 1, \dots, 4$ olur. $|D_j|/|D|$ o dalın olma olasılığıdır; $I(D_j)$ o daldaki alt kümenin sınıflara dağılımından hesaplanan entropidir.

Kazancın büyük olması için çıkarılan $\mathrm{Info}_A(D)$ teriminin küçük olması, bunun için de her daldaki entropinin küçük olması gerekir. Entropi, dallar tek tip (saf) olduğunda sıfıra yakın çıkar. Bilgi kazancını en yüksek yapan öz nitelik kök düğüme yerleştirilir.

## 6. Örnek 1: buys_computer Veri Seti

### 6.1 Veri

Slayttaki veri seti (ekrandan, 00:50:00):

| age | income | student | credit_rating | buys_computer |
|---|---|---|---|---|
| <=30 | high | no | fair | no |
| <=30 | high | no | excellent | no |
| 31...40 | high | no | fair | yes |
| >40 | medium | no | fair | yes |
| >40 | low | yes | fair | yes |
| >40 | low | yes | excellent | no |
| 31...40 | low | yes | excellent | yes |
| <=30 | medium | no | fair | no |
| <=30 | low | yes | fair | yes |
| >40 | medium | yes | fair | yes |
| <=30 | medium | yes | excellent | yes |
| 31...40 | medium | no | excellent | yes |
| 31...40 | high | yes | fair | yes |
| >40 | medium | no | excellent | no |

Derste öğrencilere soruldu: 14 örnek ve 4 öz nitelik vardır; öz niteliklerin hepsi kategoriktir. Yaş bile $\le 30$, 31-40, $> 40$ aralıkları biçiminde tanımlandığı için ayrık değerlidir. Gelir high, medium, low; student yes, no; credit_rating fair, excellent değerlerini alır.

### 6.2 Pozitif sınıfın seçimi

Slaytta Class P: buys_computer = "yes", Class N: buys_computer = "no" olarak tanımlanmıştır. Bu isimlendirme gelişigüzel yapılmaz. Çalışma bir işletme için yapılmaktadır ve işletme kimlerin bilgisayar alacağını merak eder; bu yüzden pozitif sınıf "yes"tir.

Hocanın ikinci örneği: bir firma için churn (müşteri kaybı) analizi yapılıyorsa pozitif sınıf ayrılan (churn) müşterilerdir. Kavram olarak ters gelebilir, ama firmanın öğrenmek istediği şey ayrılma eğilimindeki müşterilerin tarifidir.

> **Hocanın vurgusu:** Pozitif sınıf, problemi çalışan kurum için önemli olan, öğrenilmek istenen sınıftır; buna her zaman dikkat edilmelidir.

### 6.3 Bölmeden önceki entropi

9 yes, 5 no vardır. Hoca, sayıları formüle dökmeden önce bir kenara $I(9,5)$ biçiminde yazmayı özellikle tavsiye etti; bu, sayma hatası yapılmadığını kontrol etmeyi sağlar.

$$\mathrm{Info}(D) = I(9,5) = -\frac{9}{14}\log_2\left(\frac{9}{14}\right) - \frac{5}{14}\log_2\left(\frac{5}{14}\right) = 0.940$$

İki sınıflı bir veri setinde entropi en fazla 1 olur. Sınıf sayısı dört olduğunda, sabit uzunluklu kodlamada (fixed length coding) dört durum 2 bitle kodlandığından entropi en fazla 2 olur. Bulunan 0.940 değeri 1'i geçmediği için işlem sonucu makuldür.

> **Hocanın vurgusu:** Sağlama yaparken entropinin üst sınırları (iki sınıfta 1, dört sınıfta 2) mutlaka akla gelmelidir.

### 6.4 Yaş öz niteliği için kazanç

Slayttaki sayım tablosu:

| age | $p_i$ | $n_i$ | $I(p_i, n_i)$ |
|---|---|---|---|
| <=30 | 2 | 3 | 0.971 |
| 31...40 | 4 | 0 | 0 |
| >40 | 3 | 2 | 0.971 |

Hoca tablodaki örnekleri tek tek saydırdı: yaşı $\le 30$ olan 5 örneğin 2'si evet, 3'ü hayır; 31-40 olan 4 örneğin hepsi evet; $> 40$ olan 5 örneğin 3'ü evet, 2'si hayır. Satır toplamları $5 + 4 + 5 = 14$ eder.

> **Hocanın vurgusu:** Böyle bir tablo mutlaka oluşturulmalı ve sayıların toplamının toplam örnek sayısına eşit olduğu kontrol edilmelidir; sayarken hata yapmak kolaydır.

$\le 30$ dalının entropisi 0.971'dir, yani 1'e çok yakındır, çünkü iki sınıftan da örnek vardır ve saflık düşüktür. 31-40 dalı %100 saftır, entropisi 0'dır.

$$\mathrm{Info}_{age}(D) = \frac{5}{14}I(2,3) + \frac{4}{14}I(4,0) + \frac{5}{14}I(3,2) = 0.694$$

Slayttaki açıklamaya göre $\frac{5}{14}I(2,3)$ terimi, "age $\le 30$" dalında 14 örnekten 5'inin bulunduğunu, bunların 2'sinin yes, 3'ünün no olduğunu anlatır. $I(4,0)$ terimi sıfırdır.

$$\mathrm{Gain}(age) = \mathrm{Info}(D) - \mathrm{Info}_{age}(D) = 0.940 - 0.694 = 0.246$$

### 6.5 Diğer öz nitelikler ve kök seçimi

Aynı işlem diğer öz nitelikler için tekrarlandığında (ekrandan, 00:50:00):

- $\mathrm{Gain}(income) = 0.029$
- $\mathrm{Gain}(student) = 0.151$
- $\mathrm{Gain}(credit\_rating) = 0.048$

En yüksek kazanç yaştadır; yaş kök düğüme yerleştirilir. Python ile yapılan kontrolde kazançlar 0.247, 0.029, 0.152 ve 0.048 çıktı; farklar yalnız yuvarlamadandır.

### 6.6 Ağacın tahtada tamamlanması

Hoca ağacı tahtada çizdi (ekrandan, 01:05:00 ve 01:10:00). Kök düğüm yaş olduğundan üç dal vardır: $\le 30$, 31-40 ve $> 40$. Yaş kullanıldığı için her dalın altına yalnız kalan sütunlar (income, student, credit_rating, buys_computer) yazıldı.

$\le 30$ dalındaki 5 örnek:

| Income | Student | Credit | Buys |
|---|---|---|---|
| high | no | fair | no |
| high | no | excellent | no |
| medium | no | fair | no |
| low | yes | fair | yes |
| medium | yes | excellent | yes |

31-40 dalındaki 4 örneğin hepsi pozitif sınıftadır; saflık tam olduğu için bu dal doğrudan "buys_computer = yes" yaprağı olur.

$> 40$ dalındaki 5 örnek:

| Income | Student | Credit | Buys |
|---|---|---|---|
| medium | no | fair | yes |
| low | yes | fair | yes |
| low | yes | excellent | no |
| medium | yes | fair | yes |
| medium | no | excellent | no |

Saflık sağlanmamış iki dal için normalde kalan öz niteliklerin her biri için yeniden entropi ve kazanç hesaplanır. Hoca bunu öğrencilerin sezgisiyle buldurdu:

- Sol dalda **student** sınıfları tam ayırır: student = no ise buys_computer = no (3 örnek), student = yes ise buys_computer = yes (2 örnek).
- Sağ dalda **credit_rating** sınıfları tam ayırır: fair ise yes (3 örnek), excellent ise no (2 örnek).

Böylece kökü yaş olan, tamamlanmış bir ağaç elde edilir:

```text
age?
├── <=30   → student?
│           ├── no  → buys_computer = no   (3)
│           └── yes → buys_computer = yes  (2)
├── 31..40 → buys_computer = yes           (4)
└── >40    → credit_rating?
            ├── fair      → buys_computer = yes (3)
            └── excellent → buys_computer = no  (2)
```

Python ile kontrol: $\le 30$ dalında student için kazanç 0.971 (income 0.571, credit_rating 0.020); $> 40$ dalında credit_rating için 0.971 (income ve student 0.020). Sezgiyle yapılan seçimler hesapla da doğrulanıyor.

Bu örnekte hiç nümerik öz nitelik olmadığından değerlendirme kolaydı.

## 7. Örnek 2: Dört Sınıflı Hafta Sonu Örneği

### 7.1 Veri

Bu örnekte bir kişinin on hafta sonunda havanın durumuna, ailesinin yanında olup olmamasına ve cebindeki paraya göre hangi aktiviteyi seçtiği verilmiştir (ekrandan, 01:25:00). Önceki örnekten tek farkı sınıf sayısının iki değil dört olmasıdır; öz nitelikler yine kategoriktir.

| Weekend | Weather | Parents | Money | Decision |
|---|---|---|---|---|
| W1 | Sunny | Yes | Rich | Cinema |
| W2 | Sunny | No | Rich | Tennis |
| W3 | Windy | Yes | Rich | Cinema |
| W4 | Rainy | Yes | Poor | Cinema |
| W5 | Rainy | No | Rich | Stay in |
| W6 | Rainy | Yes | Poor | Cinema |
| W7 | Windy | No | Poor | Cinema |
| W8 | Windy | No | Rich | Shopping |
| W9 | Windy | Yes | Rich | Cinema |
| W10 | Sunny | No | Rich | Tennis |

6 hafta sonu sinema, 2 hafta sonu tenis, 1 hafta sonu evde oturma, 1 hafta sonu alışveriş vardır. Amaç kişinin kararlarını modellemek ve sonraki hafta sonlarında nasıl davranacağını tahmin etmektir.

### 7.2 Bölmeden önceki entropi

Dört sınıf olduğu için entropi en fazla 2 olabilir. Sinema baskın, diğer sınıflarda az örnek olduğundan değer 2'den küçüktür: 1.571.

### 7.3 Öz niteliklerin kazancı

- **Weather:** 3 hafta sonu güneşli, 4 rüzgârlı, 3 yağmurlu. Güneşliyken daha çok tenis, rüzgârlıyken çoğunlukla sinema (bir kez alışveriş), yağmurluyken evde oturma ya da sinema seçilmiş. Her dalın olasılığı dalın entropisiyle çarpılıp toplanır ve 1.571'den çıkarılır: $\mathrm{Gain} = 0.70$.
- **Parents:** 5 hafta sonu ailesi yanında, 5 hafta sonu yanında değil. Ailesi yanındayken çoğunlukla sinemaya gitmiş. $\mathrm{Gain} = 0.61$.
- **Money:** Slayttaki hesap (ekrandan, 01:30:00):
  - Rich = 7 (3 Cinema, 2 Tennis, 1 Shopping, 1 Stay in), Entropy($T_{rich}$) = 1.842
  - Poor = 3 (3 Cinema), Entropy($T_{poor}$) = 0
  - $\mathrm{Gain}(T, money) = \mathrm{Entropy}(T) - (P(rich)\,\mathrm{Entropy}(T_{rich}) + P(poor)\,\mathrm{Entropy}(T_{poor})) = 0.2816$

> **Ders sonrası not:** Slayttaki ara satırda "$1.571 - ((5/10)\mathrm{Entropy}(T_{rich}) + (5/10)\mathrm{Entropy}(T_{poor}))$" yazıyor. Dal büyüklüklerine göre ağırlıklar $7/10$ ve $3/10$ olmalıdır; slaytın verdiği 0.2816 sonucu da zaten $1.571 - 0.7 \times 1.842$ ile elde edilir. Python ile kazançlar weather 0.696, parents 0.610, money 0.281 çıktı.

En yüksek kazanç weather'dadır; hafta sonu aktivitesinin seçiminde hava daha etkilidir. Veri Sunny, Windy ve Rainy dallarına bölünür.

### 7.4 Bir öz niteliğin alt seviyede tekrar kullanılması

Hoca elle yapılan çözümlerde şu standardı izlediklerini söyledi: kullanılan bir öz nitelik (burada weather) ağacın alt seviyelerinde tekrar kullanılmaz; seçim kalan öz nitelikler arasında yapılır. Bu, el çözümünü basitleştirir. Mevcut algoritmalarda ise öz niteliklerin tekrar kullanılabildiği görülebilir.

### 7.5 Sunny dalı

Sunny dalında 3 örnek vardır (W1: cinema, W2 ve W10: tennis). Parents = yes ise sinema, parents = no ise tenis seçilmiş; yani ailenin yanında olması belirleyicidir. Money ise üç hafta sonunda da "rich" olduğu için hiçbir ayırt edicilik taşımaz. Slayttaki hesapta money için kazanç 0, parents için 0.918 çıkmıştır. Böylece ağaç iki seviyeli olur: birinci seviyede weather, en sol dalda parents; parents'ın altında sinema ve tenis yaprakları yer alır. Diğer dallarda hangi öz niteliğin kullanılacağı tekrar hesaplanarak bulunmalıdır.

### 7.6 Çizim standardı

Slayttaki çizimde test düğümleri de dikdörtgen çizilmişti. Hoca şu gösterimi tavsiye etti: test düğümleri elipsle, sınıf etiketlerini taşıyan yapraklar dikdörtgenle çizilir. Bu örnekte parents elips, sinema ve tenis dikdörtgen olmalıdır.

## 8. Örnek 3: Nümerik Öz Nitelikli Veri

### 8.1 Veri

Üçüncü örnekte bir nümerik öz nitelik vardır (ekrandan, 01:35:00). 14 örnek, 3 öz nitelik (A1, A2, A3) ve iki sınıf (CLASS1, CLASS2) bulunur.

| A1 | A2 | A3 | Class |
|---|---|---|---|
| A | 70 | True | CLASS1 |
| A | 90 | True | CLASS2 |
| A | 85 | False | CLASS2 |
| A | 95 | False | CLASS2 |
| A | 70 | False | CLASS1 |
| B | 90 | True | CLASS1 |
| B | 78 | False | CLASS1 |
| B | 65 | True | CLASS1 |
| B | 75 | False | CLASS1 |
| C | 80 | True | CLASS2 |
| C | 70 | True | CLASS2 |
| C | 80 | False | CLASS1 |
| C | 80 | False | CLASS1 |
| C | 96 | False | CLASS1 |

A1 öz niteliği A, B, C değerlerini; A2 nümerik değerleri (en küçük 65, en büyük 96); A3 True/False değerlerini alır.

### 8.2 Kategorik öz niteliklerin kazancı

9 örnek CLASS1'e, 5 örnek CLASS2'ye aittir. Dağılım düzgün dağılıma yakın olduğundan entropi yüksektir: $\mathrm{Info}(T) = 0.940$ bit.

- $\mathrm{Gain}(A1) = 0.940 - 0.694 = 0.246$ bit
- $\mathrm{Gain}(A3) = 0.940 - 0.892 = 0.048$ bit

Slaytta bu satırlar "0.940-694" ve "0.940-892" diye yazılmıştı; hoca dersin sonunda bunların 0.694 ve 0.892 olarak düzeltileceğini söyledi. Python kontrolü: $\mathrm{Gain}(A1) = 0.247$, $\mathrm{Gain}(A3) = 0.048$.

### 8.3 Nümerik öz nitelik için bölme noktası

A2 değerleri küçükten büyüğe sıralanır ve her değerin altına sınıf etiketi yazılır (ekrandan, 01:40:00):

| A2 | 65 | 70 | 70 | 70 | 75 | 78 | 80 | 80 | 80 | 85 | 90 | 90 | 95 | 96 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Sınıf | C1 | C1 | C1 | C2 | C1 | C1 | C2 | C1 | C1 | C2 | C2 | C1 | C2 | C1 |

Sıralamadan sonra olası bölme noktaları {65, 70, 75, 78, 80, 85, 90, 95} kümesidir. 96 olamaz, çünkü "96'dan küçük veya eşit" denirse 14 örneğin hepsi sol dala gider ve sağ dal boş kalır. Bu sekiz değerden en uygun olanı seçilmelidir.

Hoca aday değerleri tek tek gezdi:

- 65 seçilirse sol dalda yalnız bir örnek kalır; mantıklı bir bölme olmaz.
- 70 seçilirse sol dalda 4 örnek (3 C1, 1 C2) kalır, sağ dal ise çok kalabalık ve karışıktır.
- Sınıfların dağılımına bakıldığında C1'lerin sol tarafta yoğunlaştığı görülür; ideal kesme noktası 80 gibi görünür.

> **Ders sonrası not:** Hoca 65 noktası için "sağ tarafta 15 örnek" dedi; 14 örnekten biri sola gittiğinde sağda 13 örnek kalır.

Bölme noktası 80 için (A2 $\le$ 80 ve A2 $>$ 80): sol dalda 9 örnek (7 C1, 2 C2), sağ dalda 5 örnek (2 C1, 3 C2) vardır. Her iki alt kümede de saflık daha iyidir.

$$\mathrm{Info}_{A2}(T) = \frac{9}{14}\left(-\frac{7}{9}\log_2\frac{7}{9} - \frac{2}{9}\log_2\frac{2}{9}\right) + \frac{5}{14}\left(-\frac{2}{5}\log_2\frac{2}{5} - \frac{3}{5}\log_2\frac{3}{5}\right) = 0.837$$

$$\mathrm{Gain}(A2) = 0.940 - 0.837 = 0.103 \text{ bit}$$

Bilgisayarla yapılırken tablodaki bütün nümerik değerler olası bölme noktası olarak denenir ve kazancın en yüksek çıktığı seçilir. Hoca, 65'ten 95'e kadar bütün değerler denendiğinde en yüksek kazancın büyük olasılıkla 80'de çıkacağını söyledi. Python ile bütün adaylar denendi:

| Bölme noktası | Sol dal (C1, C2) | Kazanç |
|---|---|---|
| 65 | (1, 0) | 0.048 |
| 70 | (3, 1) | 0.015 |
| 75 | (4, 1) | 0.045 |
| 78 | (5, 1) | 0.090 |
| 80 | (7, 2) | 0.102 |
| 85 | (7, 3) | 0.025 |
| 90 | (8, 4) | 0.010 |
| 95 | (8, 5) | 0.048 |

En yüksek kazanç gerçekten 80'dedir (slayttaki 0.103, yuvarlanmış ara değerlerden gelir). Üç öz nitelik karşılaştırıldığında en yüksek kazanç A1'dedir (0.246); kök düğüme A1 yerleştirilir.

### 8.4 Ağacın tahtada tamamlanması

Kök A1 olduğunda üç dal oluşur (ekrandan, 01:50:00).

A1 = A dalında 5 örnek vardır:

| A2 | A3 | Class |
|---|---|---|
| 70 | True | C1 |
| 90 | True | C2 |
| 85 | False | C2 |
| 95 | False | C2 |
| 70 | False | C1 |

**Soru:** Bu dalda etkili olan öz nitelik nedir; "70'ten küçük olma durumu" denebilir mi? **Cevap:** Evet. A3 burada kullanılamaz, çünkü C1'i C2'den ayırt etmede A2 kadar başarılı değildir. A2 için bölme noktası 70 seçilir: $\le 70$ olan 2 örnek Class1, $> 70$ olan 3 örnek (85, 90, 95) Class2'dir.

A1 = B dalındaki 4 örneğin hepsi Class1'dir; doğrudan yaprak olur.

A1 = C dalında 5 örnek vardır:

| A2 | A3 | Class |
|---|---|---|
| 80 | True | C2 |
| 70 | True | C2 |
| 80 | False | C1 |
| 80 | False | C1 |
| 96 | False | C1 |

**Soru:** Bu dal A2 ile bölünebilir mi? **Cevap:** Hayır. 80 değeri hem C1 hem C2 sınıfından örneklerde geçtiği için A2 ayırma işlemini yapamaz. Ayırıcı öz nitelik A3'tür: True ise 2 örnek, Class2; False ise 3 örnek, Class1.

```text
A1?
├── A → A2?
│       ├── <=70 → Class1 (2)
│       └── >70  → Class2 (3)
├── B → Class1 (4)
└── C → A3?
        ├── True  → Class2 (2)
        └── False → Class1 (3)
```

Hoca her yaprağın altına o yapraktaki örnek sayısının yazılmasını özellikle tavsiye etti: bu sayı, yaprağın temsil ettiği hipotezin ne kadar desteklendiğini gösterir.

## 9. Aşırı Öğrenme (Overfitting)

### 9.1 Kaynak ve hata türleri

Bu bölümün slaytları Tan, Steinbach, Karpatne ve Kumar'ın "Introduction to Data Mining, 2nd Edition" kitabından alınmıştır (ekrandan, 02:05:00).

- **Eğitim hatası (training error):** Model eğitim örneklerinde ne kadar doğru, ne kadar hatalı sınıflama yapıyor.
- **Test hatası (test error):** Aynı model test kümesinde ne kadar örneği yanlış sınıflıyor.
- **Genelleme hatası (generalization error):** Aynı dağılıma sahip veri üzerinde modelin beklenen hatası.

### 9.2 Sentetik veri

İki sınıflı bir problem için sentetik veri üretilmiştir:

- Artı sınıfı (mavi artılar): 5200 örnek, merkezi $(x_1, x_2) = (10, 10)$ olan bir Gauss dağılımından üretilmiş; dağılım ortalamada tepe yapar, standart sapmaya göre yayılır. Ayrıca 200 gürültülü örnek (noisy instance) eklenmiş; bunlar dağılımın dışında, rastgele yerlerde görülen artılardır.
- O sınıfı (kırmızı O'lar): 5200 örnek, düzgün (uniform) dağılımdan üretilmiş; düzlemin hemen her yerinde eşit sıklıkta görülür.

Verinin %10'u eğitim, %90'ı test için kullanılmıştır. Hoca bunun çok iyi bir ayrım olmadığını, bu tür oranların genelde ayrılması çok kolay veri setlerinde kullanıldığını belirtti.

### 9.3 Düğüm sayısı arttıkça eğitim hatası

Karar ağacındaki düğüm sayısı artırıldıkça eğitim hatası 0.5 civarından başlayıp birkaç düğümde 0.1'e kadar keskin biçimde düşer; bu noktadan sonra çok yavaş azalır, 150 düğüm civarında sıfıra iner (ekrandan, 02:10:00).

> **Ders sonrası not:** Hoca yatay ekseni ağacın seviye sayısı olarak yorumladı; slayttaki eksen etiketi "Number of Nodes", yani ağaçtaki düğüm sayısıdır.

Dört seviyeli ağaç şu testleri kullanır:

- Kökte $x_1 < 6.45$: küçükse O sınıfı.
- Sağ dalda $x_1 < 13.108$: büyükse O sınıfı.
- Kalan bölgede $x_2 < 7.035$: küçükse O sınıfı.
- Sonra $x_2 < 14.31$: küçükse artı sınıfı, büyükse O sınıfı.

Sonuçta artı sınıfının yoğun olduğu merkezi bölge bir dikdörtgenle ayrılır. Eğitim hatasının kırılma yaptığı nokta da burasıdır.

### 9.4 50 düğümlü ağaç

**Soru:** 50 düğümlü ağaç ne yapıyor? **Cevap (bir öğrenci):** Ezberlemiş; istenen sonuca yaklaşmak için sürekli kesmiş, eğitim verisiyle çok uyumlu ama gerçek hayatta o kadar başarılı olmayabilir. **Hocanın açıklaması:** O sınıfının bölgesinde tek tük görülen artılar gürültü olarak eklenmiş örneklerdi. Model onları da öğrenebilmek için karmaşık bir hale getirilmiş (ekrandan, 02:15:00). Ezberlemek budur: eğitim hatasını daha da azaltmak için daha karmaşık bir model kurulur. Bu boşa bir çabadır, çünkü gürültü öğrenilmektedir ve genelleme yeteneği azalır. Test verisinde o küçük bölgelere artı örnek gelmeyecektir; oraya düşen O örnekleri artı diye etiketlenir ve test hatası artar. Dört seviyeli ağaç ideal görünürken düğüm sayısını artırmak test başarısını düşürür.

### 9.5 Eğitim ve test hatası birlikte

Slayttaki sol grafikte (ekrandan, 02:20:00) eğitim hatası (mavi) yavaş yavaş azalmaya devam ederken test hatası (kırmızı) yaklaşık 0.1'den sonra artmaya başlar; bu sağ taraf aşırı öğrenmedir (overfitting). Grafiğin sol başında iki hata birlikte yüksektir: model yeterince uymamıştır (underfitting).

Sağdaki grafik, eğitim örneği sayısı iki katına çıkarıldığında aynı deneyi gösterir. Test hatası artık belirgin biçimde yükselmez; eğitim ve test hataları birbirine yakın kalır. Slayttaki maddeler:

- Eğitim verisi yeterince temsil edici değilse, düğüm sayısı arttıkça test hatası artar, eğitim hatası azalır.
- Eğitim verisinin büyütülmesi, belli bir düğüm sayısında eğitim ve test hataları arasındaki farkı azaltır.

### 9.6 Aşırı öğrenmenin nedeni

Karar ağaçlarında ihtiyaç duyulandan daha karmaşık bir ağaç yapısı kullanmak aşırı öğrenmeye yol açar. Eğitim hatası, ağacın daha önce görmediği kayıtlarda nasıl performans göstereceğinin iyi bir tahmini değildir (training error does not provide a good estimate of how well the tree will perform on previously unseen records). Bu yüzden genelleme hatasını tahmin ederek ilerlemek gerekir.

## 10. Model Seçimi ve Genelleme Hatasının Tahmini

### 10.1 Doğrulama kümesi

Model seçimi model kurulurken yapılır. Aşırı öğrenmeden kaçınmak için çok karmaşık olmayan bir yapı tercih edilir ve bunun için genelleme hatası tahmin edilir.

Bir yol, ayrı bir doğrulama kümesi kullanmaktır. Test kümesi ayrı tutulur; eğitim verisi eğitim kümesi ve doğrulama kümesi diye ikiye bölünür. Doğrulama kümesi, genelleme hatasını en küçük yapan ağaç seviyesinin ne olduğunu, ağacın nerede durması gerektiğini söyler. Sakıncası (drawback), eğitim verisi ikiye bölündüğü için eğitime kalan örneklerin azalmasıdır (less data available for training); az örnekli veri setlerinde bu bir problem olabilir.

**Soru:** Eğitim verisi eşit oranda mı bölünür, yoksa büyük kısım eğitime mi ayrılır? **Cevap:** Eğitim verisinin büyük bölümü yine eğitim için kullanılır; doğrulama kümesi için %20-30, genelde %20 civarı idealdir.

### 10.2 Model karmaşıklığını hesaba katmak

Slayttaki gerekçe Occam'ın usturasıdır (ekrandan, 02:25:00):

- Benzer genelleme hatasına sahip iki modelden basit olan, karmaşık olana tercih edilmelidir.
- Karmaşık bir modelin verideki hatalara tesadüfen uydurulmuş olma olasılığı daha yüksektir.
- Bu yüzden bir model değerlendirilirken karmaşıklığı da hesaba katılmalıdır.

$$\text{Gen. Error(Model)} = \text{Train. Error(Model, Train. Data)} + \alpha \times \text{Complexity(Model)}$$

> **Hocanın vurgusu:** Bu denklem not alınmalıdır: genelleme hatası bulunurken eğitim verisindeki hataya ve modelin karmaşıklığına bakılır.

Karar ağacında karmaşıklık, hocanın anlatımına göre $\Omega \times k / N_{train}$ biçiminde ifade edilir:

- $k$: yaprak düğüm sayısı (number of leaf nodes),
- $N_{train}$: toplam eğitim kaydı sayısı (total number of training records),
- $\Omega$: bir yaprak eklemenin göreli maliyeti (relative cost of adding a leaf node); $\alpha$'ya benzer bir ödünleşim (trade-off) parametresi.

Eğitim hatası ile bu terimin toplamı genelleme hatasının tahminini verir.

<!-- BELİRSİZ: Karmaşıklık formülünün gösterildiği slaytın karesi yok; formül altyazıdaki anlatımdan kuruldu. -->

### 10.3 Örnek: $T_L$ ve $T_R$ ağaçları

Slaytta iki karar ağacı verilmiştir (ekrandan, 02:30:00). Her yaprakta o yapraktaki pozitif ve negatif örnek sayıları yazılıdır.

| Ağaç | Yapraklar (+, −) |
|---|---|
| $T_L$ (3 seviye) | (3, 1), (2, 1), (0, 2), (1, 2), (3, 0), (3, 1), (0, 5) |
| $T_R$ (2 seviye) | (5, 2), (1, 4), (3, 0), (3, 6) |

Hoca önce sağdaki ağacın eğitim hatasını sordu: kaç örnek yanlış etiketlenmiştir? Bir öğrenci 6 dedi ve gerekçesini "büyük sayılar sınıfı, küçük sayılar hataları verir" diye açıkladı. Her yaprağa çoğunluk sınıfının etiketi atanır. (5, 2) yaprağına "pozitif" denirse 2 örnek yanlış sınıflanır; (1, 4) yaprağına "negatif" denirse 1 örnek; (3, 0) yaprağında hata yoktur; (3, 6) yaprağında 3 örnek yanlış sınıflanır. $T_R$'nin toplam hatası $2 + 1 + 0 + 3 = 6$'dır.

Soldaki daha karmaşık ağaç için aynı soru sorulduğunda cevap 4'tür: $1 + 1 + 0 + 1 + 0 + 1 + 0 = 4$.

Toplam eğitim örneği 24'tür; $T_L$'nin eğitim hatası $4/24$, $T_R$'ninki $6/24$'tür. $\Omega = 1$ alınır. $T_L$'de 7, $T_R$'de 4 yaprak vardır.

$$e_{gen}(T_L) = \frac{4}{24} + 1 \times \frac{7}{24} = \frac{11}{24} = 0.458$$

$$e_{gen}(T_R) = \frac{6}{24} + 1 \times \frac{4}{24} = \frac{10}{24} = 0.417 \text{ (ara adım eklendi)}$$

Eğitim hatası daha düşük olan karmaşık ağacın tahmini genelleme hatası daha yüksek çıkar; basit ağaç tercih edilir. Hoca sağdaki değerin daha düşük çıktığını söyledi; 0.417 değeri python ile hesaplandı.

## 11. İstatistiksel Sınır ile Bölme Kararı

Slaytta bir düğümün bölünüp bölünmemesine karar veren bir örnek vardır (ekrandan, 02:35:00). Hata için karamsar (üst sınır) bir tahmin kullanılır:

$$e'(N, e, \alpha) = \frac{e + \dfrac{z_{\alpha/2}^2}{2N} + z_{\alpha/2}\sqrt{\dfrac{e(1-e)}{N} + \dfrac{z_{\alpha/2}^2}{4N^2}}}{1 + \dfrac{z_{\alpha/2}^2}{N}}$$

**Bölmeden önce:** Düğümde 7 örnek vardır, 5'i pozitif, 2'si negatif. Bölünmezse düğüme "pozitif" etiketi konur ve hata $e = 2/7$ olur.

$$e'(7, 2/7, 0.25) = 0.503, \qquad e'(T) = 7 \times 0.503 = 3.521$$

**Bölmeden sonra:** Sol dal (3 pozitif, 1 negatif) ve sağ dal (2 pozitif, 1 negatif). İki dalın etiketi de pozitiftir.

$$e(T_L) = 1/4, \quad e'(4, 1/4, 0.25) = 0.537$$

$$e(T_R) = 1/3, \quad e'(3, 1/3, 0.25) = 0.650$$

$$e'(T) = 4 \times 0.537 + 3 \times 0.650 = 4.098$$

Python ile $z_{\alpha/2} \approx 1.150$ alınarak bu değerler doğrulandı (0.503, 0.537, 0.650; toplamlar 3.521 ve 4.098).

Bölmeden önceki değer (3.521) bölmeden sonrakinden (4.098) küçük olduğu için bölmeden ilerlemek daha iyidir. Dikkat çeken bir nokta da sol ve sağ dalda kullanılan etiketin ikisinde de pozitif olmasıdır; yani bölme sınıflamayı değiştirmez ve ağacı daha fazla seviyelendirmenin anlamı yoktur.

Hoca bu tür bir durma ölçütünün minimum description length (en kısa tanım uzunluğu) adıyla da anıldığını, ağacın kaç seviye olması gerektiğini gösteren bir ölçü olduğunu söyledi; ilgili slaytlar derste gösterilmedi.

> **Ek bilgi (derste anlatılmadı):** $\alpha = 0.25$ için $z_{\alpha/2} = z_{0.125} \approx 1.15$'tir. Bu tür karamsar hata tahmini, C4.5'in budama (pruning) adımında kullanılan yaklaşıma benzer; düğümdeki örnek sayısı azaldıkça üst sınır gözlenen hatadan belirgin biçimde büyür.

## Örnek Sorular

**Soru 1** (ekrandan, 00:50:00; derste sözlü, 00:47:42): buys_computer veri setinde kaç örnek ve kaç öz nitelik vardır, öz nitelikler kategorik mi nümerik mi?

> **Çözüm:** 14 örnek, 4 öz nitelik vardır. Hepsi kategoriktir; yaş da aralıklar ($\le 30$, 31-40, $> 40$) biçiminde tanımlandığı için ayrık değerlidir.

**Soru 2** (ekrandan, 00:50:00): buys_computer veri setinde kök düğüme hangi öz nitelik yerleştirilir?

> **Çözüm:** $\mathrm{Info}(D) = I(9,5) = 0.940$. $\mathrm{Info}_{age}(D) = \frac{5}{14}(0.971) + \frac{4}{14}(0) + \frac{5}{14}(0.971) = 0.694$, $\mathrm{Gain}(age) = 0.246$. $\mathrm{Gain}(income) = 0.029$, $\mathrm{Gain}(student) = 0.151$, $\mathrm{Gain}(credit\_rating) = 0.048$. Kök düğüm: age.

**Soru 3** (derste sözlü, 01:08:15; ekrandan, 01:10:00): Yaş kök düğüme konduktan sonra $\le 30$ ve $> 40$ dallarında hangi öz nitelikler sınıfları ayırt etmede etkindir?

> **Çözüm:** $\le 30$ dalında student (no → no (3), yes → yes (2)); $> 40$ dalında credit_rating (fair → yes (3), excellent → no (2)). İki seçimde de dal içi kazanç 0.971'dir ve yapraklar tamamen saftır.

**Soru 4** (ekrandan, 01:25:00 ve 01:30:00): Hafta sonu veri setinde kök düğüm hangi öz niteliktir? Sunny dalında hangi öz nitelik kullanılır?

> **Çözüm:** Bölmeden önceki entropi 1.571. Kazançlar: weather 0.70, parents 0.61, money 0.2816. Kök: weather. Sunny dalında (cinema, tennis, tennis) parents için kazanç 0.918, money için 0; parents = yes → cinema, no → tennis.

**Soru 5** (derste sözlü, 01:33:14): Hafta sonu ağacında Windy ve Rainy dallarında hangi öz nitelikler kullanılmalıdır?

> **Çözüm (derste verilmedi):** Python ile hesaplandı. Windy dalı (W3, W7, W8, W9: cinema, cinema, shopping, cinema): parents için kazanç 0.311, money için 0.123; parents seçilir. Parents = yes dalı (W3, W9) iki sinemadır; parents = no dalında (W7 poor → cinema, W8 rich → shopping) money tam ayırır. Rainy dalı (W4, W5, W6: cinema, stay in, cinema): parents ve money ikisi de 0.918 kazanç verir ve dalı tam ayırır; örneğin parents = yes → cinema, parents = no → stay in.

**Soru 6** (ekrandan, 01:35:00 ve 01:40:00): Nümerik öz nitelik A2 için olası bölme noktaları nelerdir, 80 noktası için bilgi kazancı nedir? Kök düğüm hangisidir?

> **Çözüm:** Sıralı değerler 65-96; olası bölme noktaları {65, 70, 75, 78, 80, 85, 90, 95} (96, bütün örnekleri sola attığı için olamaz). 80 için sol 9 örnek (7 C1, 2 C2), sağ 5 örnek (2 C1, 3 C2); $\mathrm{Info}_{A2}(T) = 0.837$, $\mathrm{Gain}(A2) = 0.103$. $\mathrm{Gain}(A1) = 0.246$ ve $\mathrm{Gain}(A3) = 0.048$ ile karşılaştırıldığında kök A1'dir.

**Soru 7** (derste sözlü, 01:46:35 ve 01:48:47; ekrandan, 01:50:00): A1 kök olduğunda A ve C dallarında hangi öz nitelikle bölme yapılır? C dalında A2 kullanılabilir mi?

> **Çözüm:** A dalında A2, bölme noktası 70: $\le 70$ → Class1 (2), $> 70$ → Class2 (3). C dalında A2 kullanılamaz, çünkü 80 değeri hem C1 hem C2'de görülür; A3 kullanılır: True → Class2 (2), False → Class1 (3). B dalı doğrudan Class1 (4) yaprağıdır.

**Soru 8** (derste sözlü, 02:14:46; ekrandan, 02:15:00): 50 düğümlü karar ağacı ne yapıyor?

> **Çözüm:** Gürültü örneklerini de öğrenmek için çok parçalı karar sınırları çizerek eğitim verisini ezberliyor. Eğitim hatası düşüyor, ama genelleme yeteneği azalıyor ve test hatası artıyor (overfitting).

**Soru 9** (ekrandan, 02:30:00; derste sözlü, 02:27:48 ve 02:29:53): $T_R$ ve $T_L$ ağaçlarının eğitim hataları nedir? $\Omega = 1$ için genelleme hatalarını hesaplayın; hangi ağaç tercih edilir?

> **Çözüm:** Çoğunluk etiketiyle $T_R$'de 6, $T_L$'de 4 örnek yanlış sınıflanır; toplam 24 örnek. $e_{gen}(T_L) = 4/24 + 7/24 = 0.458$, $e_{gen}(T_R) = 6/24 + 4/24 = 0.417$. Daha basit olan $T_R$ tercih edilir.

**Soru 10** (ekrandan, 02:35:00): (5+, 2−) düğümü (3+, 1−) ve (2+, 1−) dallarına bölünmeli mi? ($\alpha = 0.25$)

> **Çözüm:** Bölmeden önce $e'(T) = 7 \times 0.503 = 3.521$; bölmeden sonra $e'(T) = 4 \times 0.537 + 3 \times 0.650 = 4.098$. Bölmeden önceki değer daha küçük olduğu için bölünmez; ayrıca iki dalın etiketi de pozitif kalır.

## Dersin Toparlaması

Bu derste karar ağaçlarıyla sınıflama baştan sona işlendi. Karar ağacında ara düğümler öz nitelik testleri, yapraklar sınıf etiketleridir. Hangi öz niteliğin köke ve ara düğümlere yerleşeceğine entropiye dayanan bilgi kazancıyla karar verilir: dalları en saf yapan, yani $\mathrm{Info}_A(D)$'yi en küçük yapan öz nitelik seçilir. Üç örnek çözüldü. buys_computer veri setinde yaş kök oldu ve ağaç student ile credit_rating dallarıyla tamamlandı. Dört sınıflı hafta sonu örneğinde weather seçildi. Nümerik öz nitelikli örnekte değerler sıralanıp aday bölme noktaları denendi; 80 en iyi bölme noktası olsa da kökte A1 kullanıldı. Ayrıca $I(p,n)$ gösterimi, sayım tablosu ve entropinin üst sınırı gibi sağlama alışkanlıkları vurgulandı.

İkinci bölümde aşırı öğrenme ele alındı. Gereğinden karmaşık bir ağaç gürültüyü öğrenir: eğitim hatası düşerken test hatası artar. Bundan kaçınmak için model basit tutulur ya da eğitim verisi artırılır. Genelleme hatası bir doğrulama kümesiyle ya da eğitim hatasına bir karmaşıklık cezası eklenerek tahmin edilir. $T_L$/$T_R$ örneğinde bu cezayla basit ağaç tercih edildi; istatistiksel sınır örneğinde ise bölmenin gereksiz olduğu gösterildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
