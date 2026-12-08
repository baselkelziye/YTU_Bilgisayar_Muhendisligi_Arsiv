# Ders 5 Genişletilmiş Notu: Karar Ağaçları, Bilgi Kazancı ve Aşırı Öğrenme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sınıflama Modeli Kurmanın Genel Yaklaşımı
- 2. Karar Ağacının Yapısı
- 3. Kökte Farklı Öz Niteliklerle Kısmi Ağaçlar
- 4. Karar Ağaçlarının Tarihi ve Random Forest
- 5. Öz Nitelik Türüne Göre Dallanma
- 6. Karar Ağacı Kurma Algoritması
- 7. Entropi ve Bilgi Kazancı
- 8. Bilgisayar Alma Örneği: Kök Düğümün Seçimi
- 9. Bilgisayar Alma Örneği: Tam Karar Ağacı
- 10. Dört Sınıflı Örnek: Hafta Sonu Etkinliği
- 11. Nümerik Öz Nitelik İçin Bölme Noktası
- 12. Aşırı Öğrenme (Model Overfitting)
- 13. Doğrulama Kümesi ve Genelleştirme Hatası
- 14. Çapraz Doğrulama
- Örnek Sorular

## 1. Sınıflama Modeli Kurmanın Genel Yaklaşımı

Veri ön işleme konuları bitti ve bu derste ilk sınıflama (classification) algoritması olarak karar ağaçları ele alındı. Dersin son bölümünde de karar ağaçlarıyla yakından ilişkili olan aşırı öğrenme (overfitting) konusu anlatıldı.

Bir sınıflama modeli kurmak için iki veri bloğuna ihtiyaç vardır: eğitim kümesi (training set) ve test kümesi (test set). Bu kümeleri biz oluştururuz. Ekrandaki örnekte eğitim kümesinde 1'den 10'a kadar numaralanmış 10 örnek vardır. Her örneğin üç öz niteliği (Attrib1, Attrib2, Attrib3) ve dördüncü sütunda "Yes" ya da "No" değerini alan bir sınıf etiketi (Class) bulunur (ekrandan, 00:20:00).

Eğitim kümesi bir öğrenme algoritmasına (learning algorithm) verilir; bu derste bu algoritma karar ağacıdır. Algoritma veriden bir model öğrenir (induction). Kurulan model bir ağaçtır ve pozitif sınıfı negatif sınıftan ayırt etmeye odaklanır.

Test kümesinde 11'den 15'e kadar numaralanmış 5 örnek vardır. Bu örneklerin bütün öz nitelikleri bilinir, sınıf etiketi ise "?" ile gösterilir. Model test örneklerine uygulanır (deduction) ve her örneğin sınıfı tahmin edilir. Aslında test kümesini de biz oluşturduğumuz için gerçek etiketleri biliriz. Amaç, modelin verdiği kararı gerçek etiketle karşılaştırıp modelin test kümesinde ne kadar doğru, ne kadar yanlış sınıflama yaptığını görmektir. Bütün sınıflama modellerinde çalışma mantığı budur.

## 2. Karar Ağacının Yapısı

Karar ağacı yapı olarak bir akış diyagramına benzer (flow-chart like tree). Ağacı kurabilmek için sınıf etiketi olan eğitim örneklerine (class-labeled training instances) ihtiyaç vardır.

Ağaçta iki tür düğüm bulunur:

- **İç düğümler (internal node):** Üzerinde test yapılan öz niteliği tutar. Örneğin "arabanın rengi kırmızı mı, mavi mi?" ya da "bu nümerik değişken 3'ten küçük mü, büyük mü?" gibi testler yapılır. Testin sonucuna göre örnekler gruplara ayrılır; örneğin koşulu sağlayanlar sola, sağlamayanlar sağa yerleştirilir.
- **Yaprak düğümler (leaf node, terminal node):** Ağacın çıkış düğümleridir ve sınıf kararını verir.

En tepedeki düğüm (topmost node) kök düğümdür (root node). Yapının en önemli noktası, kök düğüme hangi öz niteliğin yerleştirileceğine karar vermektir. Köke, öz nitelikler içinde en ayırt edici olan, yani pozitif sınıfı negatif sınıftan ayırmada en etkili olan öz nitelik konmalıdır.

## 3. Kökte Farklı Öz Niteliklerle Kısmi Ağaçlar

Hoca, köke rastgele bir öz nitelik konduğunda ağacın nasıl dallandığını göstermek için daha önceki derslerden tanıdık olan kredi kartı promosyonu veri setini kullandı (ekrandan, 00:25:00). Çıktı değişkeni (output variable) hayat sigortası promosyonudur (Life Insurance Promotion). Diğer öz nitelikler girdidir: gelir aralığı (Income Range), kredi kartı sigortası (Credit Card Insurance) ve cinsiyet (Sex) kategorik; yaş (Age) nümeriktir. Tabloda 15 kayıt vardır:

| Income Range | Life Insurance Promotion | Credit Card Insurance | Sex | Age |
|---|---|---|---|---|
| 40-50K | No | No | Male | 45 |
| 30-40K | Yes | No | Female | 40 |
| 40-50K | No | No | Male | 42 |
| 30-40K | Yes | Yes | Male | 43 |
| 50-60K | Yes | No | Female | 38 |
| 20-30K | No | No | Female | 55 |
| 30-40K | Yes | Yes | Male | 35 |
| 20-30K | No | No | Male | 27 |
| 30-40K | No | No | Male | 43 |
| 30-40K | Yes | No | Female | 41 |
| 40-50K | Yes | No | Female | 43 |
| 20-30K | Yes | No | Male | 29 |
| 50-60K | Yes | No | Female | 39 |
| 40-50K | No | No | Male | 55 |
| 20-30K | Yes | Yes | Female | 19 |

### 3.1 Kök: Gelir aralığı

Gelir aralığı dört değer alır: 20-30K, 30-40K, 40-50K, 50-60K. Bu yüzden ağaç dört dala ayrılır ve her örnek gelir aralığına göre ilgili dala gider. Her dalda sınıf dağılımı sayılır (ekrandan, 00:25:00):

- **20-30K:** 4 örnek; 2 Yes, 2 No. İki sınıf eşit olduğu için bu dala bir etiket seçilemez.
- **30-40K:** 5 örnek; 4 Yes, 1 No. Etiket vermek gerekse çoğunluk sınıfı seçilir: "gelir 30-40K ise hayat sigortası promosyonuna evet der".
- **40-50K:** 4 örnek; 1 Yes, 3 No. Çoğunluk "No" olduğu için etiket "No" olur.
- **50-60K:** 2 örnek; ikisi de Yes. Bu dal tek tiptir.

Her dal, veri setinin bir alt kümesini (subset) oluşturur. Amaç, her alt kümenin içinde sınıfların olabildiğince ayrışmasıdır. Burada hiçbir hesap yapılmadı; yalnız sıradaki ilk öz nitelik köke konduğunda ağacın nasıl görüneceğine bakıldı. Ağaç yalnız tek seviye çizildiği için buna kısmi karar ağacı (partial decision tree) denir.

<!-- BELİRSİZ: 40-50K dalının anlatıldığı yerde altyazı tekrar halüsinasyonuyla bozulmuş; dal sayıları kareden alındı. -->

### 3.2 Kök: Kredi kartı sigortası

Bu kez köke kredi kartı sigortası konur. Öz nitelik "No" ya da "Yes" değerini alır (ekrandan, 00:30:00):

- **No:** 12 örnek; 6 Yes, 6 No. Her iki sınıftan eşit sayıda örnek düştüğü için bu dal iyi bir ayırt etme sağlamaz.
- **Yes:** 3 örnek; 3'ü de Yes. Bu dalda iyi bir ayırt edicilik vardır ama yalnız 3 örneğe dayanır.

> **Ders sonrası not:** Hoca "No" dalı için "6 tanesi evet, 3 tanesi hayır" dedi; ekrandaki ağaçta ve tabloda doğrusu 6 Yes, 6 No'dur (12 örnek).

Aynı şekilde cinsiyet ve yaş da köke konarak değerlendirilebilir.

### 3.3 Kök: Yaş (nümerik öz nitelik)

Yaş nümerik bir öz niteliktir; en küçük değeri 19, en büyük değeri 55'tir. Nümerik öz nitelik için bir bölme değeri (split value, splitting point, kırılma noktası) bulunmalıdır. Bu değer eğitim kümesindeki sınıf etiketlerine bakılarak seçilir; nasıl seçildiği dersin ilerleyen bölümünde gösterildi (Bölüm 11). Bölme değerinin 43 bulunduğu varsayılırsa, yaşı 43'e eşit ve küçük olanlar sol dala, büyük olanlar sağ dala yerleştirilir. Böylece veri iki alt kümeye ayrılır ve her alt kümede sınıfların ne kadar ayrıştığına bakılır.

<!-- BELİRSİZ: Bölme değerinin 43 olarak verildiği cümlenin başı altyazıda tekrar halüsinasyonuyla kaybolmuş; 43'ün varsayım olarak alındığı sonraki cümleden anlaşılıyor. -->

Köke hangi öz niteliğin konacağına bu derste gördüğümüz gibi gözle değil, matematiksel bir işlemle karar verilir.

## 4. Karar Ağaçlarının Tarihi ve Random Forest

Karar ağaçları oldukça eski bir algoritmadır. 1970'lerin sonunda makine öğrenmesi araştırmacısı Ross Quinlan, ID3 (Iterative Dichotomiser) adlı karar ağacı algoritmasını geliştirdi. Bu çalışma daha sonra genişletilerek C4.5 algoritması olarak sunuldu ve yeni eğitmenli öğrenme algoritmalarının karşılaştırıldığı bir ölçüt (benchmark) haline geldi (ekrandan, 00:35:00).

Karar ağaçları makine öğrenmesi ve veri madenciliğinde temel öğrenici (base learner) olarak anılır. Yeni çıkan her algoritmanın bu temel öğrenicilerden daha başarılı olup olmadığına bakılır.

Günümüzde karar ağaçlarının topluluk öğrenmesi (ensemble learning) biçimi olan random forest (karar ormanları) algoritması, tek bir karar ağacına göre çok daha başarılı sonuç verir. Random forest içinde çok sayıda karar ağacı vardır ve her ağacın girdisi rastgele değiştirilir. Örneğin veri setinde 10 öz nitelik varsa, bunlardan rastgele seçilenlerle bir ağaç kurulur; ikinci ağaç yine rastgele seçilen başka öz niteliklerle kurulur. Bu yüzden ağaçlar birbirinden farklıdır. Nihai karar, ağaçların çoğunluğunun verdiği karara göre üretilir.

## 5. Öz Nitelik Türüne Göre Dallanma

Test düğümüne konan $A$ öz niteliğinin türüne göre üç durum vardır:

- **Ayrık değerli (discrete-valued):** Öz niteliğin her değeri için bir dal açılır. Örneğin arabanın rengi (kırmızı, yeşil, mavi) ya da kişinin gelir düzeyi (low, medium, high).
- **Sürekli değerli (continuous-valued):** İki dal açılır. Bir bölme noktası hesaplanır; bölme noktasına eşit ve küçük olan değerler sol dala, büyük olanlar sağ dala konur. Örneğin gelir nümerik ise ve bölme noktası 42K seçildiyse, 42K'ya eşit ve küçük olanlar sola, 42K'dan büyük olanlar sağa gider.
- **Ayrık değerli ve ikili ağaç (discrete-valued, binary):** Düğümden yalnız iki dal çıkar: evet/hayır ya da 0/1. Örneğin "renk {kırmızı, yeşil} kümesinin bir elemanı mı?" sorusunun cevabı yalnız evet ya da hayır olabilir.

> **Hocanın vurgusu:** Sürekli öz nitelikte bölme noktasına eşit ve küçük olanların sol dala, büyük olanların sağ dala konması bir kuraldır; bu standart her zaman böyle kullanılır.

## 6. Karar Ağacı Kurma Algoritması

Algoritma dört adımdan oluşur (ekrandan, 00:40:00):

1. $T$ eğitim örnekleri kümesi olsun (içinde 50 ya da 100 gibi sayıda örnek bulunur).
2. $T$'deki örnekleri en iyi ayırt eden (best differentiates) öz niteliği seç.
3. Değeri seçilen öz nitelik olan bir ağaç düğümü oluştur.
   - Bu düğümden, her biri öz niteliğin bir değerini temsil eden çocuk dallar aç.
   - Dal değerlerini kullanarak örnekleri alt sınıflara (subclass) ayır.
4. 3. adımda oluşan her alt sınıf için:
   - Alt sınıftaki örnekler önceden belirlenmiş ölçütü sağlıyorsa ya da bu yol için kullanılacak öz nitelik kalmadıysa, bu yolu izleyen yeni örnekler için sınıfı belirle (yaprak).
   - Ölçüt sağlanmıyorsa ve yolu bölmek için en az bir öz nitelik kalmışsa, $T$'yi bu alt sınıfın örnekleri yap ve 2. adıma dön.

Durma koşulları altyazıda şöyle açıklandı: Alt kümenin tamamı aynı sınıftan örneklerden oluşuyorsa yeniden bölmeye gerek yoktur. Veri setindeki bütün öz nitelikler kullanıldıysa ve değerlendirmeye alınacak öz nitelik kalmadıysa da yeni işlem yapılamaz.

Bu bölümün en önemli sorusu 2. adımdır: en ayırt edici öz nitelik hangisidir? Bunun için entropi ve bilgi kazancı (information gain) kavramları kullanılır.

## 7. Entropi ve Bilgi Kazancı

### 7.1 Entropi

Entropi kavramına önceki haftalarda giriş yapılmıştı. Entropi, keyfi bir örnek kümesinin saflığını ya da saf olmama durumunu (purity / impurity) karakterize eder. Pozitif ve negatif örnekler içeren bir $S$ kümesi için entropi şöyledir (ekrandan, 00:45:00):

$$Entropy(S) = -(p_+ \log_2 p_+ + p_- \log_2 p_-)$$

Burada $S$ eğitim örneklerinden bir kümedir, $p_+$ pozitif örneklerin oranı, $p_-$ negatif örneklerin oranıdır. Formüldeki öndeki eksi işareti unutulmamalıdır. Entropi, bir eğitim örnekleri kümesindeki karışıklığın (impurity) ölçüsüdür.

### 7.2 Öz nitelik seçme ölçüsü: Bilgi kazancı

Öz nitelik seçme ölçüsü (attribute selection measure) olarak bilgi kazancı kullanılır; ID3 ve C4.5 bu ölçüyü kullanır. Bilgi kazancı en yüksek olan öz nitelik seçilir. Hesap üç adımdır (ekrandan, 00:50:00):

**1. Verinin bütününün entropisi.** $p_i$, $D$ içindeki keyfi bir örneğin $C_i$ sınıfına ait olma olasılığıdır ve $p_i = |C_{i,D}| / |D|$ ile tahmin edilir. $|D|$ toplam örnek sayısı, $|C_{i,D}|$ ise $D$ içinde $i$. sınıfa ait örnek sayısıdır. Bir örneği sınıflamak için gereken beklenen bilgi (entropi):

$$Info(D) = -\sum_{i=1}^{m} p_i \log_2(p_i)$$

Burada $m$ sınıf sayısıdır. Pozitif ve negatif gibi iki sınıf varsa $i$ 1'den 2'ye kadar gider; sınıf sayısı daha fazlaysa ona göre değer alır.

**2. $A$ öz niteliğine göre bölündükten sonraki entropi.** Kök düğüme $A$ öz niteliği konduğunu ve bu düğümden $v$ tane dal çıktığını varsayalım. $D_j$, $j$. daldaki alt kümedir:

$$Info_A(D) = \sum_{j=1}^{v} \frac{|D_j|}{|D|} \times I(D_j)$$

Burada $\frac{|D_j|}{|D|}$ o daldaki örnek sayısının toplam örnek sayısına oranıdır, yani ağacın o dalının olma olasılığıdır. $I(D_j)$ ise o dal üzerindeki alt kümenin entropisidir (entropy of subset $D_j$). Her dal için bu çarpım yapılır ve bütün dallar için toplanarak $A$ öz niteliğinin entropisi bulunur.

**3. Bilgi kazancı.**

$$Gain(A) = Info(D) - Info_A(D)$$

Verinin bütününün entropisinden $A$ öz niteliği için hesaplanan entropi çıkarılır.

### 7.3 Saf dal ve kazanç

Hoca bir yorum yaptı: Bir dalda örneklerin hepsi aynı sınıftansa (örneğin 6 pozitif, 0 negatif), o dalın entropisi ne olur?

**Soru:** Tek tip dağılımda entropi kaç çıkıyordu? **Cevap:** Bir öğrenci "düzensizlik olmadığı için sıfır" dedi; hoca doğruladı.

Dalların entropisi sıfıra yaklaştıkça bilgi kazancı yükselir. Kazanç ne kadar büyükse öz nitelik o kadar ayırt edicidir.

> **Ders sonrası not:** Hoca burada "bu fark minimum çıkar" dedi, hemen ardından "gain yüksek çıkar" dedi. Doğrusu: saf dalın entropisi 0 olduğunda $Info_A(D)$ küçülür; $Info(D) - Info_A(D)$ farkı, yani bilgi kazancı büyür.

## 8. Bilgisayar Alma Örneği: Kök Düğümün Seçimi

### 8.1 Veri seti

Veri seti, bilgisayar alan müşterilerin özelliklerini inceler. Dört öz nitelik vardır: yaş (age), gelir (income), öğrenci olup olmama (student) ve kredi değerlendirmesi (credit_rating). Sınıf buys_computer'dır (ekrandan, 01:10:00 ve 01:20:00):

| # | age | income | student | credit_rating | buys_computer |
|---|---|---|---|---|---|
| 1 | <=30 | high | no | fair | no |
| 2 | <=30 | high | no | excellent | no |
| 3 | 31...40 | high | no | fair | yes |
| 4 | >40 | medium | no | fair | yes |
| 5 | >40 | low | yes | fair | yes |
| 6 | >40 | low | yes | excellent | no |
| 7 | 31...40 | low | yes | excellent | yes |
| 8 | <=30 | medium | no | fair | no |
| 9 | <=30 | low | yes | fair | yes |
| 10 | >40 | medium | yes | fair | yes |
| 11 | <=30 | medium | yes | excellent | yes |
| 12 | 31...40 | medium | no | excellent | yes |
| 13 | 31...40 | high | yes | fair | yes |
| 14 | >40 | medium | no | excellent | no |

**Soru:** Veri setinde kaç örnek var? **Cevap:** Bir öğrenci 14 dedi; doğru.

### 8.2 Pozitif sınıfın seçimi

Bu veri setinde odaklanılan grup bilgisayar alanlardır (buys_computer = yes). Bir e-ticaret sitesi ya da mağaza sahibi, hangi özellikteki kişilerin bilgisayar aldığını öğrenmek ister. Bu yüzden buys_computer = "yes" sınıfına Class P (pozitif), "no" sınıfına Class N (negatif) denir.

Hoca bunu bir müşteri kaybı (churn) analizi örneğiyle de açıkladı. Bireysel emeklilik sisteminde müşterilerin sistemden çıkması sık görülür ve şirket ayrılacak müşterileri önceden tahmin etmek ister. Bu durumda ayrılacak müşteriler (churn sınıfı) pozitif sınıftır.

> **Hocanın vurgusu:** Çalışmaya başlarken neye odaklandığınıza, neyi bulmaya çalıştığınıza dikkat edin. Bulmaya çalıştığınız sınıfa pozitif sınıf denir.

### 8.3 Verinin bütününün entropisi

14 örneğin 5'i "no", 9'u "yes" sınıfındadır. Hoca, sınıf dağılımını $I(9,5)$ gibi kısaltmayla yazmayı tavsiye etti; ilk sayı pozitif, ikinci sayı negatif örnek sayısıdır ve entropi hesabını çok kolaylaştırır.

$$Info(D) = I(9,5) = -\frac{9}{14}\log_2\left(\frac{9}{14}\right) - \frac{5}{14}\log_2\left(\frac{5}{14}\right) = 0.940$$

(ekrandan, 01:10:00)

### 8.4 Yaş öz niteliği

Yaş üç aralık alır: $\le 30$, 31-40 ve $> 40$. Önce her aralıktaki örneklerin sınıf dağılımı bir tabloya yazılır; bu tablo sonraki hesabı kolaylaştırır (ekrandan, 01:20:00):

| age | $p_i$ | $n_i$ | $I(p_i, n_i)$ |
|---|---|---|---|
| <=30 | 2 | 3 | 0.971 |
| 31...40 | 4 | 0 | 0 |
| >40 | 3 | 2 | 0.971 |

- $\le 30$: 5 örnek; 2 pozitif, 3 negatif.
- 31-40: 4 örnek; 4'ü de pozitif. Hepsi aynı sınıftan olduğu için entropi 0'dır.
- $> 40$: 5 örnek; 3 pozitif, 2 negatif.

$I(2,3)$ ile $I(3,2)$ aynıdır, ikisini ayrı hesaplamaya gerek yoktur:

$$I(3,2) = -\left(\frac{3}{5}\log_2\frac{3}{5} + \frac{2}{5}\log_2\frac{2}{5}\right) = 0.971$$

Her dalın olasılığıyla çarpıp toplarsak:

$$Info_{age}(D) = \frac{5}{14}I(2,3) + \frac{4}{14}I(4,0) + \frac{5}{14}I(3,2) = 0.694$$

$\frac{5}{14}I(2,3)$ ifadesi, "age $\le 30$" dalının 14 örnekten 5'ini taşıdığını ve bu 5 örneğin 2'sinin yes, 3'ünün no olduğunu anlatır. Bilgi kazancı:

$$Gain(age) = Info(D) - Info_{age}(D) = 0.940 - 0.694 = 0.246$$

### 8.5 Gelir öz niteliği (tahtada birlikte yapıldı)

Hoca slaytta yalnız sonucu verilen gelir için hesabı öğrencilerle birlikte tahtada yaptı. Gelir high, medium ya da low değerini alır. Öğrencilerin yardımıyla sayılan tablo (ekrandan, 01:30:00):

| Income | Yes (P) | No (N) | Toplam |
|---|---|---|---|
| High | 2 | 2 | 4 |
| Medium | 4 | 2 | 6 |
| Low | 3 | 1 | 4 |

Ağaç üç dala ayrılır:

$$Info_{income}(D) = \frac{4}{14}I(2,2) + \frac{6}{14}I(4,2) + \frac{4}{14}I(3,1)$$

**Soru:** $I(2,2)$ nedir, eşit dağılımda ne oluyordu? **Cevap:** Bir öğrenci 1 dedi; hoca doğruladı. İki sınıflı bir veri setinde sınıflar eşit dağıldığında entropi en büyük değerini, yani 1'i alır. Bu yüzden $I(2,2)$ doğrudan 1 yazılır.

$I(4,2)$ ise hesaplanır:

$$I(4,2) = -\left(\frac{4}{6}\log_2\frac{4}{6} + \frac{2}{6}\log_2\frac{2}{6}\right)$$

Hesap makinesinde 2 tabanında logaritma tuşu olmadığı için 10 tabanına geçilir:

$$\log_2 a = \frac{\log_{10} a}{\log_{10} 2}$$

Ya da küçük bir Python kodu yazılarak bu işlemler hemen yapılabilir.

Ara değerleri hoca yazmadı (ara adım eklendi, python ile doğrulandı): $I(4,2) = 0.918$, $I(3,1) = 0.811$,

$$Info_{income}(D) = \frac{4}{14}(1) + \frac{6}{14}(0.918) + \frac{4}{14}(0.811) = 0.911$$

$$Gain(income) = Info(D) - Info_{income}(D) = 0.940 - 0.911 = 0.029$$

### 8.6 Bütün öz niteliklerin karşılaştırılması

Aynı şekilde öğrenci ve kredi değerlendirmesi için de kazanç hesaplanır (ekrandan, 01:20:00):

| Öz nitelik | Bilgi kazancı |
|---|---|
| age | 0.246 |
| income | 0.029 |
| student | 0.151 |
| credit_rating | 0.048 |

Bilgi kazancı en yüksek öz nitelik yaştır. Bu yüzden yaş, ağacın kök düğümüne yerleştirilir.

## 9. Bilgisayar Alma Örneği: Tam Karar Ağacı

Kök düğüm yaş olduktan sonra tam karar ağacı (complete decision tree) çizilir. Yaş dışında kalan öz nitelikler (income = I, student = S, credit_rating = Cr) ve sınıf ile her dal için alt küme tabloları yazılır. Hoca bu tabloları öğrencilere tek tek okutarak tahtaya doldurdu (ekrandan, 01:45:00):

**age $\le 30$ dalı**

| I | S | Cr | Class |
|---|---|---|---|
| high | no | fair | no |
| high | no | excellent | no |
| medium | no | fair | no |
| low | yes | fair | yes |
| medium | yes | excellent | yes |

**age 31-40 dalı**

| I | S | Cr | Class |
|---|---|---|---|
| high | no | fair | yes |
| low | yes | excellent | yes |
| medium | no | excellent | yes |
| high | yes | fair | yes |

**age $> 40$ dalı**

| I | S | Cr | Class |
|---|---|---|---|
| medium | no | fair | yes |
| low | yes | fair | yes |
| low | yes | excellent | no |
| medium | yes | fair | yes |
| medium | no | excellent | no |

Kökteki test sınıfları ayırmak için henüz yeterli değildir. Yalnız 31-40 dalı tek tiptir: 4 örneğin hepsi "yes" olduğu için bu dal "class = pozitif" yaprağı olur ve 4 örnekle desteklenir.

$\le 30$ dalında 3 "no", 2 "yes" vardır ve sınıflar henüz ayrışmamıştır. Ancak örnek sayısı artık gözle takip edilebilecek kadar azdır.

**Soru:** Bu alt kümede "no" sınıfını "yes" sınıfından ayırmak için hangi öz nitelik daha seçici görünüyor? **Cevap:** Öğrenciler "student" dedi. Student = no ise sınıf negatiftir (3 örnek), student = yes ise sınıf pozitiftir (2 örnek). Alt küme tamamen ayrıldığı için ağaca yeni bir seviye eklemeye gerek yoktur.

$> 40$ dalında 3 "yes", 2 "no" vardır.

**Soru:** Bu dalda sınıfları ayırmada hangi öz nitelik etkili görünüyor? **Cevap:** Öğrenciler "credit rating" dedi. Kredi değerlendirmesi fair olanlar bilgisayar alıyor (pozitif, 3 örnek), excellent olanlar almıyor (negatif, 2 örnek). Hoca bunu ilginç bulduğunu söyledi.

Hoca test düğümlerini her zaman elips olarak gösterdi. Sonuçta ağaç şöyledir:

```text
age
├── <=30   → student
│            ├── no  → buys_computer = no   (3 örnek)
│            └── yes → buys_computer = yes  (2 örnek)
├── 31..40 → buys_computer = yes             (4 örnek)
└── >40    → credit_rating
             ├── fair      → buys_computer = yes  (3 örnek)
             └── excellent → buys_computer = no   (2 örnek)
```

Bu tam karar ağacı, eğitim kümesindeki bütün örneklerin sınıf etiketini doğru ayırt eder.

**Soru:** Alt kümeler bu şekilde ayrılmasaydı devam mı edecektik? **Cevap:** Evet. Alt kümedeki öz nitelik ayırt etmede yeterli olmuyorsa bir seviye daha eklenir.

**Soru:** Bu durumda kökte hesaplanan kazançlara göre öz nitelikleri doğrudan mı sıralayacaktık? **Cevap:** Hayır. Her yeni alt küme için entropi ve bilgi kazancı yeniden hesaplanır, çünkü alt kümede koşullar değişir.

> **Ek bilgi (derste anlatılmadı):** Bu derste alt düğümlerdeki öz nitelikler gözle seçildi. Aynı seçim hesapla da doğrulanabilir: $\le 30$ alt kümesinde student öz niteliği iki saf dal ürettiği için $Info_{student} = 0$ olur ve kazanç alt kümenin tüm entropisine, yani $I(2,3) = 0.971$'e eşit çıkar; bu, o alt kümede alınabilecek en büyük kazançtır.

## 10. Dört Sınıflı Örnek: Hafta Sonu Etkinliği

### 10.1 Veri seti

Bu örnekte 10 örnek ve üç öz nitelik vardır: hava (Weather), ebeveynlerin yanında olup olmama (Parents) ve para durumu (Money). Karar (Decision) sütunu kişinin hafta sonu etkinliğidir: sinema, tenis, evde kalma ya da alışveriş. Yani dört sınıf vardır (ekrandan, 01:50:00):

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

Kişi bu kararı havaya, ailesinin yanında olup olmamasına ve cebindeki paraya göre verir. Köke ne konacağını bulmak için Weather, Parents ve Money öz niteliklerinin her biri için bilgi kazancı hesaplanmalıdır.

### 10.2 Verinin bütününün entropisi

10 hafta sonunun 6'sında sinemaya gidilmiş, 2'sinde tenis oynanmış, 1'inde evde kalınmış, 1'inde alışverişe gidilmiş (ekrandan, 01:55:00). Bazı kaynaklarda entropi $H$ ile gösterilir; derste çoğunlukla $E$ ya da $Info$ kullanılır. Dört sınıf olduğu için toplam $i = 1$'den $4$'e kadardır:

$$H(T) = -\frac{6}{10}\log_2\frac{6}{10} - \frac{2}{10}\log_2\frac{2}{10} - \frac{1}{10}\log_2\frac{1}{10} - \frac{1}{10}\log_2\frac{1}{10} = 1.571$$

**Soru:** Sınıf sayısı 4 ise entropi en fazla kaç çıkabilir ve bu hangi durumda olur? **Cevap:** Bir öğrenci 2 dedi; hoca doğruladı. Bütün sınıfların olasılıkları birbirine eşitse ($p_1 = p_2 = p_3 = p_4$) entropi en büyük değerini alır ve 2 bit olur.

> **Hocanın vurgusu:** Verinin alabileceği en büyük entropiyi bilirseniz, işlem hatası yaptığınızı fark edebilirsiniz. Burada 1.571 değeri 2'yi geçmediği için hesabın doğru olduğu söylenebilir. Bu bir sağlama yoludur.

### 10.3 Hava öz niteliği

Hava sunny, windy ve rainy değerlerini alır; ağaç üç dala ayrılır. Her dal için dört sınıfın dağılımı (sinema, tenis, alışveriş, evde kalma sırasıyla) yazılır (ekrandan, 02:00:00):

- **Sunny:** 3 hafta sonu; 1 sinema, 2 tenis → $I(1,2,0,0)$
- **Windy:** 4 hafta sonu; 3 sinema, 1 alışveriş → $I(3,0,1,0)$
- **Rainy:** 3 hafta sonu; 2 sinema, 1 evde kalma → $I(2,0,0,1)$

Hoca önce yalnız iki sayı yazdı, sonra düzeltip bütün sınıfların dağılımını yazmak gerektiğini gösterdi:

$$Entropy_{weather} = \frac{3}{10}I(1,2,0,0) + \frac{4}{10}I(3,0,1,0) + \frac{3}{10}I(2,0,0,1)$$

Slayttaki dal entropileri:

- $Entropy(T_{sunny}) = -\frac{1}{3}\log_2\frac{1}{3} - \frac{2}{3}\log_2\frac{2}{3} = 0.918$
- $Entropy(T_{windy}) = -\frac{3}{4}\log_2\frac{3}{4} - \frac{1}{4}\log_2\frac{1}{4} = 0.811$
- $Entropy(T_{rainy}) = -\frac{2}{3}\log_2\frac{2}{3} - \frac{1}{3}\log_2\frac{1}{3} = 0.918$

$$Gain(T, weather) = 1.571 - \left(\frac{3}{10}(0.918) + \frac{4}{10}(0.811) + \frac{3}{10}(0.918)\right) = 0.70$$

Ağırlıklı toplam 0.875'tir (ara adım eklendi, python ile doğrulandı). Hoca bu örneği, öncekine çok benzediği hâlde sınıf sayısı 4 olduğu için ek bir örnek olarak verdi; Parents ve Money öz nitelikleri için kazanç derste hesaplanmadı.

## 11. Nümerik Öz Nitelik İçin Bölme Noktası

### 11.1 Veri seti

Bu örnekte A1 ve A3 kategorik, A2 nümerik bir öz niteliktir. İki sınıf vardır: CLASS1 ve CLASS2 (ekrandan, 02:15:00):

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

9 örnek CLASS1'e, 5 örnek CLASS2'ye aittir. Bölmeden önceki entropi önceki örnekle aynıdır: $Info(T) = 0.940$ bit. Kategorik öz nitelikler için kazançlar slaytta verilmiştir (ekrandan, 02:15:00):

- $Gain(A1) = 0.940 - 0.694 = 0.246$ bit
- $Gain(A3) = 0.940 - 0.892 = 0.048$ bit

### 11.2 Bölme noktasının bulunması

A2'nin (hoca bunu bir yaş öz niteliği gibi düşünmeyi önerdi) en küçük değeri 65, en büyük değeri 96'dır. Değerler küçükten büyüğe sıralanır ve her değerin altına sınıfı yazılır (ara adım eklendi, kareden derlendi):

| A2 | 65 | 70 | 70 | 70 | 75 | 78 | 80 | 80 | 80 | 85 | 90 | 90 | 95 | 96 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Sınıf | C1 | C1 | C1 | C2 | C1 | C1 | C2 | C1 | C1 | C2 | C2 | C1 | C2 | C1 |

Aranan şey, öyle bir kesme yeridir ki sol taraftaki örnekler çoğunlukla bir sınıfa, sağ taraftakiler çoğunlukla diğer sınıfa ait olsun. Gözle bakıldığında 80'den kesmek uygun görünür:

- $A2 \le 80$: 9 örnek; 7 CLASS1, 2 CLASS2.
- $A2 > 80$: 5 örnek; 2 CLASS1, 3 CLASS2.

Sol tarafta çoğunluk CLASS1, sağ tarafta çoğunluk CLASS2 olur. Ancak bilgisayar bunu gözle yapmaz; algoritma şöyle çalışır:

1. Veri setindeki bütün olası kırılma noktaları işaretlenir (65, 70, 75, 78, 80, ...).
2. Her aday kırılma değeri için entropi ve bilgi kazancı hesaplanır.
3. Bilgi kazancı en yüksek olan kırılma noktası seçilir.

Bu hesap yapıldığında, gözle bulunan 80 değeri ($\le 80$ / $> 80$) en yüksek kazancı verir. 80 bölme noktası seçildiğinde A2'nin bilgi kazancı 0.103'tür.

> **Ders sonrası not:** Python ile hesaplandığında $A2 \le 80$ kesmesinin kazancı 0.102 çıkar; 0.103 yuvarlama farkıdır. Diğer adaylardan 78 için 0.090, 65 ve 95 için 0.048 bulunur; 80 gerçekten en büyük kazançtır.

### 11.3 Sonuç

Üç öz niteliğin kazançları karşılaştırılır: A1 için 0.246, A2 için 0.103, A3 için 0.048. En ayırt edici öz nitelik A1 olduğu için kök düğüme A1 yerleştirilir.

## 12. Aşırı Öğrenme (Model Overfitting)

Hoca karar ağaçlarıyla çok ilişkili olduğu için model overfitting konusunu burada anlattı ve dikkatle dinlenmesini istedi. Slaytlar dersin ders kitabından alınmıştır. Bu bölümde eğitim hatası (training error), test hatası (test error) ve genelleştirme hatası (generalization error) kavramları ele alındı.

### 12.1 Sentetik veri seti

İki sınıflı bir problem için sentetik veri üretilmiştir (ekrandan, 02:25:00):

- **"+" sınıfı (mavi):** 5200 örnek. Bunların 5000'i merkezi $(x_1, x_2) = (10, 10)$ olan bir Gauss dağılımından üretilmiştir; örnekler merkezde yoğun, merkezden uzaklaştıkça seyrektir. Buna 200 gürültülü örnek (noisy instances) eklenmiştir; bunlar yüzeyin uzak bölgelerinde dağınık görülen mavi noktalardır.
- **"o" sınıfı (kırmızı):** 5200 örnek, düzgün dağılımdan (uniform distribution) üretilmiştir; bütün yüzeye eşit dağılır, bir bölgede yoğunlaşmaz.

Toplam 10400 örneğin yarısı bir, yarısı diğer sınıftandır. Verinin %10'u eğitim, %90'ı test için kullanılmıştır. Hoca bu oranın kötü seçildiğini, eğitim için ayrılan örnek miktarının çok az olduğunu ve bunun bazı sorunlara yol açacağını belirtti.

### 12.2 Düğüm sayısı ve eğitim hatası

Karar ağacının düğüm sayısı adım adım artırılır ve yatay ekseni düğüm sayısı (number of nodes), dikey ekseni eğitim hatası olan bir grafik çizilir. Düğüm sayısı 1, 2, 3, 4 diye arttıkça hata hızla düşer; belli bir noktadan sonra düğüm sayısı artsa da hata çok yavaş azalır (ekrandan, 02:30:00).

4 düğümlü karar ağacı (decision tree with 4 nodes) şöyledir (ekrandan, 02:30:00):

```text
x1 < 6.45956 ?
├── evet  → o
└── hayır → x1 < 13.1086 ?
            ├── hayır → o
            └── evet  → x2 < 7.03548 ?
                        ├── evet  → o
                        └── hayır → x2 < 14.3129 ?
                                    ├── evet  → +
                                    └── hayır → o
```

Yani $x_1 < 6.45$ bölgesi ve $x_1 > 13.10$ bölgesi "o" sınıfıdır. Aradaki şeritte $x_2 < 7.03$ olan alt bölge "o", $7.03 \le x_2 < 14.31$ olan orta kare "+" sınıfı, üstü yine "o" sınıfıdır. Ağaçta yalnız dört test düğümü vardır ve veri dağılımına göre güzel bir ayırma yapar; eğitim hatası yaklaşık 0.1'e iner.

### 12.3 50 düğümlü ağaç ve aşırı öğrenme

Aynı veri 50 düğümlü bir karar ağacıyla modellenirse, ağaç gri ile gösterilen orta bölgenin içindeki ve dışındaki gürültü noktalarını da doğru sınıflamaya çalışır. Model veriye uydurulmaya başlar ve eğitim hatası yaklaşık 0.08'e düşer.

Bu işlemin adı aşırı öğrenmedir (overfitting): verinin ezberlenmesi. Model, veri içindeki gürültüyü bile modele yansıtmaya çalıştığı için hataya yol açar.

<!-- BELİRSİZ: 50 düğümlü ağacın slaydı karelerde yok; 0.08 değeri yalnız altyazıdan alındı. -->

Hoca şunu sordu: 4 düğümlü ağaç mı, yoksa hatayı 0.08'e indiren 50 düğümlü ağaç mı daha iyi bir modeldir? Cevap, eğitim ve test hatasının birlikte çizildiği grafikle verildi.

### 12.4 Eğitim ve test hatası

Model çok karmaşıksa eğitim hatası küçük, test hatası büyük olur. Grafikte mavi eğri eğitim hatasını, kırmızı eğri test hatasını gösterir. Belli bir noktadan sonra eğitim hatası çok yavaş azalmaya devam ederken test hatası artmaya başlar (ekrandan, 02:35:00). Bunun nedeni, çok karmaşık bir modelin verideki gürültüyü bile ayırt etmeye çabalamasıdır.

Diğer sorun yetersiz uydurmadır (underfitting). Örneğin 4 düğümle doğru ayırma mümkünken ağaç 2 düğümde bırakılırsa yetersiz bir model kurulmuş olur.

### 12.5 Az eğitim verisinin etkisi

Slaytta iki gözlem vardır (ekrandan, 02:35:00):

- Eğitim verisi temsil gücü düşükse (under-representative), düğüm sayısı arttıkça test hatası artar, eğitim hatası azalır. Under-representative, eldeki eğitim örneklerinin veri dağılımını modellemek için yetersiz olması demektir; bu örnekte verinin yalnız %10'u eğitime ayrılmıştır.
- Eğitim verisinin boyutunu artırmak, belirli bir düğüm sayısında eğitim ve test hatası arasındaki farkı azaltır. Eğitim örnekleri iki katına çıkarıldığında (%10 yerine %20) model karmaşıklığı artsa bile test hatası eğitim hatasına yakın seyreder; iki eğri arasındaki açıklık çok büyümez.

Aşırı öğrenme iki şekilde önlenebilir:

1. Varsa eğitim örneklerinin miktarını artırmak.
2. Etiketli veri azsa ve artırılamıyorsa ağacın karmaşıklığını düşürmek, yani daha az düğümlü bir ağaç kullanmak. Grafikte sola gidip örneğin 8-10 düğüm civarında durmak bir çözüm olabilir.

> **Hocanın vurgusu:** Overfitting çok önemli bir konudur; neden oluştuğunu ve nasıl aşılabileceğini bilmek gerekir.

### 12.6 Aşırı öğrenme üzerine notlar

Slayttaki notlar (ekrandan, 02:40:00):

- Aşırı öğrenme, gerektiğinden karmaşık (daha çok düğümlü) karar ağaçlarına yol açar.
- Eğitim hatası, ağacın daha önce görmediği kayıtlarda ne kadar iyi çalışacağının iyi bir tahmini değildir. Eğitim hatasındaki azalma, test sonuçlarının da aynı şekilde iyi olacağını her zaman göstermez.
- Genelleştirme hatasını tahmin etmenin yollarına ihtiyaç vardır.

## 13. Doğrulama Kümesi ve Genelleştirme Hatası

### 13.1 Doğrulama kümesi

Karar ağaçlarında yalnız eğitim ya da test hatasına bakılmaz; model karmaşıklığını da bir parametre olarak işin içine katan genelleştirme hatası hesaplanır. Bunu tahmin etmenin bir yolu doğrulama kümesi (validation set) kullanmaktır.

Veri en başta eğitim ve test kümesi olarak ikiye ayrılıyordu. Bu yöntemde eğitim kümesi tekrar ikiye bölünür: bir kısmı eğitim kümesi, diğer kısmı doğrulama kümesi olur. Dezavantajı (drawback), eğitim kümesi zaten küçükse onu bir de bölmenin eğitime daha az veri bırakmasıdır.

Bu yaklaşım özellikle derin öğrenmede de kullanılır: model eğitim kümesiyle kurulur, hangi parametrelerin daha uygun olduğuna doğrulama kümesiyle karar verilir. Doğrulama kümesi bir tür test işlevi görür; hangi parametreler doğrulama kümesinde daha iyi çalışıyorsa onlarla devam edilir. Test aşamasında bir daha parametre seçimiyle uğraşılmaz. Örneğin ağacın kaç düğümden oluşacağına test verisine bakarak değil, doğrulama verisine bakarak karar verilir.

### 13.2 Kötümser hata tahmini

Genelleştirme hatası iki terimden oluşur: modelin eğitim verisi üzerindeki hatası ve bir katsayıyla çarpılmış model karmaşıklığı. Model karmaşıklaştıkça ikinci terim genelleştirme hatasını artırır. $k$ yapraklı bir $T$ karar ağacı için kötümser hata tahmini (pessimistic error estimate) (ekrandan, 02:45:00):

$$err_{gen}(T) = err(T) + \Omega \times \frac{k}{N_{train}}$$

- $err(T)$: bütün eğitim kayıtları üzerindeki hata oranı.
- $\Omega$: ödünleşim hiperparametresi (trade-off hyper-parameter, $\alpha$'ya benzer); bir yaprak düğüm eklemenin göreli maliyeti. Model karmaşıklığının hataya etkisinin ne oranda olacağını belirler.
- $k$: yaprak düğüm sayısı.
- $N_{train}$: toplam eğitim kaydı sayısı.

### 13.3 Örnek: İki karar ağacının karşılaştırılması

İki ağaç verilmiştir: soldaki $T_L$ ve sağdaki $T_R$. Soldaki üç seviyeli olduğu için sağdaki iki seviyeli ağaçtan daha karmaşıktır. Yapraklardaki eğitim örneği dağılımları şöyledir (ekrandan, 02:50:00):

| Ağaç | Yapraklar (+, -) |
|---|---|
| $T_L$ | (3,1), (2,1), (0,2), (1,2), (3,0), (3,1), (0,5) |
| $T_R$ | (5,2), (1,4), (3,0), (3,6) |

**Soru:** Bir yaprak homojen değilse ve bir sınıf etiketi atamak zorunda kalırsak neye göre atarız? **Cevap:** Bir öğrenci "sayısı fazla olana göre" dedi; hoca doğruladı. Yaprağa çoğunluk sınıfının etiketi atanır. Örneğin 3 pozitif, 1 negatif örnekli yaprağa pozitif etiket verilir ve 1 örnek yanlış sınıflanmış olur.

**Soru:** Soldaki ağacın eğitim hata oranı nedir? **Cevap:** Bir öğrenci 4 yanlış sınıflama dedi; doğru. Yapraklara çoğunluk etiketi verildiğinde (3,1), (2,1), (1,2) ve (3,1) yapraklarının her birinde 1 örnek yanlış sınıflanır. Toplam örnek sayısı 24 olduğu için:

$$err(T_L) = \frac{4}{24}$$

**Soru:** Sağdaki ağacın hata oranı nedir? **Cevap:** Bir öğrenci 6 yanlış dedi; hoca doğruladı. (5,2) yaprağına "+" atanır ve 2 hata olur; (1,4) yaprağına "-" atanır ve 1 hata olur; (3,6) yaprağına "-" atanır ve 3 hata olur. Toplam 6 hata:

$$err(T_R) = \frac{6}{24}$$

Soldaki ağaç daha az hatayla çalışır ama daha karmaşıktır. Hoca bir noktaya dikkat çekti: Soldaki ağaçta bir test düğümü yapılmasına rağmen iki dalına da pozitif etiket veriliyor; başka bir test düğümünde de iki dala negatif etiket veriliyor. Bu iki test düğümü gereksizdir. Ağaç sağdaki forma indirgenirse bir miktar hata artar ama karmaşıklık azalır.

$\Omega = 1$ alınarak genelleştirme hatası hesaplanır:

**Sol ağaç:** 7 yaprak vardır (bir öğrenci 7 dedi).

$$err_{gen}(T_L) = \frac{4}{24} + 1 \times \frac{7}{24} = \frac{11}{24} = 0.458$$

**Sağ ağaç:** 4 yaprak vardır.

$$err_{gen}(T_R) = \frac{6}{24} + 1 \times \frac{4}{24} = \frac{10}{24} = 0.417$$

Genelleştirme hatası ölçüt alındığında sağdaki ağaç tercih edilir; model karmaşıklığı düşük olduğu için daha iyi sonuç verir.

Hoca kalan slaytlardaki minimum açıklama uzunluğu (minimum description length) ve budama sonrası (post-pruning) kavramlarına öğrencilerin kendilerinin göz atmasını istedi; bunlar derste anlatılmadı.

## 14. Çapraz Doğrulama

Veriyi eğitim ve test kümesine ayırmanın en yaygın yollarından biri çapraz doğrulamadır (cross-validation). 3 katlı çapraz doğrulama örneği (ekrandan, 02:55:00):

- Veri setinde 75 örnek olduğunu varsayalım. Veri üç parçaya ($S_1$, $S_2$, $S_3$) bölünür; her parçada 25 örnek vardır.
- **Run 1:** $S_1$ test, $S_2$ ve $S_3$ eğitim kümesidir. Üçte ikiyle model eğitilir, üçte birle test edilir.
- **Run 2:** Test parçasının yeri değiştirilir; $S_2$ test, $S_1$ ve $S_3$ eğitim olur.
- **Run 3:** $S_3$ test, $S_1$ ve $S_2$ eğitim olur.

Test parçasının yeri her turda değiştirildiği için veri setindeki her örnek bir kez teste girer. Bu yöntem özellikle eldeki örnek sayısı az olduğunda kullanışlıdır. Modellerin ürettiği doğruluk (accuracy) ve diğer ölçülerin ortalaması alınarak modelin performansı hesaplanır.

> **Ders sonrası not:** Hoca "yüzde 25'le test ediyoruz" dedi; test parçası 25 örnektir, yani verinin üçte biri (yaklaşık %33).

## Örnek Sorular

**1. (derste sözlü, 00:50:40)** Bir karar ağacı dalındaki örneklerin hepsi aynı sınıftansa (örneğin 6 pozitif, 0 negatif) o dalın entropisi kaçtır?

> **Çözüm:** $I(6,0) = -1 \cdot \log_2 1 = 0$. Dalda düzensizlik yoktur.

**2. (ekrandan, 01:30:00)** buys_computer veri setinde gelir (income) öz niteliğinin high, medium ve low değerleri için pozitif ve negatif örnek sayılarını içeren tabloyu doldurun ve $Gain(income)$ değerini bulun.

> **Çözüm:** High (2,2), Medium (4,2), Low (3,1). $Info_{income}(D) = \frac{4}{14}I(2,2) + \frac{6}{14}I(4,2) + \frac{4}{14}I(3,1) = \frac{4}{14}(1) + \frac{6}{14}(0.918) + \frac{4}{14}(0.811) = 0.911$. $Gain(income) = 0.940 - 0.911 = 0.029$.

**3. (derste sözlü, 01:28:08)** $I(2,2)$ kaçtır?

> **Çözüm:** İki sınıf eşit dağıldığında entropi en büyük değerini alır: $I(2,2) = -2 \cdot \frac{1}{2}\log_2\frac{1}{2} = 1$.

**4. (derste sözlü, 01:29:47)** Hesap makinesinde 2 tabanında logaritma yoksa $\log_2 a$ nasıl hesaplanır?

> **Çözüm:** $\log_2 a = \dfrac{\log_{10} a}{\log_{10} 2}$.

**5. (ekrandan, 01:45:00)** Kökü yaş olan buys_computer ağacında $\le 30$ ve $> 40$ alt kümelerini ayırmak için hangi öz nitelikler kullanılmalıdır?

> **Çözüm:** $\le 30$ alt kümesinde student (no → no, 3 örnek; yes → yes, 2 örnek), $> 40$ alt kümesinde credit_rating (fair → yes, 3 örnek; excellent → no, 2 örnek). İki alt küme de tamamen saf dallara ayrılır.

**6. (derste sözlü, 01:55:57)** Dört sınıflı bir veri setinde entropi en fazla kaç olabilir ve bu hangi durumda olur?

> **Çözüm:** Bütün sınıfların olasılığı eşitse ($p_i = 1/4$): $-4 \cdot \frac{1}{4}\log_2\frac{1}{4} = 2$ bit. Genel olarak $m$ sınıfta en büyük entropi $\log_2 m$'dir. Hafta sonu örneğinde bulunan 1.571 bu sınırın altında kaldığı için makuldür.

**7. (ekrandan, 02:50:00)** $T_L$ ağacının yapraklarında (3,1), (2,1), (0,2), (1,2), (3,0), (3,1), (0,5); $T_R$ ağacının yapraklarında (5,2), (1,4), (3,0), (3,6) pozitif ve negatif eğitim örneği vardır. Her yaprağa çoğunluk sınıfı atanırsa iki ağacın eğitim hata oranı nedir? $\Omega = 1$ için genelleştirme hataları nedir, hangi ağaç tercih edilir?

> **Çözüm:** $err(T_L) = 4/24$, $err(T_R) = 6/24$. $err_{gen}(T_L) = 4/24 + 7/24 = 0.458$, $err_{gen}(T_R) = 6/24 + 4/24 = 0.417$. Genelleştirme hatası daha küçük olan $T_R$ tercih edilir.

## Dersin Toparlaması

Bu derste ilk sınıflama algoritması olarak karar ağaçları öğrenildi. Bir ağaçta iç düğümler öz nitelik testlerini, dallar test sonuçlarını, yapraklar sınıf kararlarını temsil eder. Ağacın en kritik kararı köke hangi öz niteliğin konacağıdır. Bu karar entropiye dayanan bilgi kazancıyla verilir: verinin bütününün entropisinden, öz niteliğe göre bölündükten sonraki ağırlıklı entropi çıkarılır ve kazancı en büyük öz nitelik seçilir. buys_computer örneğinde kök yaş oldu ve alt kümeler student ile credit_rating ile tamamen ayrıldı. Hafta sonu örneği aynı hesabın dört sınıfa nasıl genişletildiğini, nümerik öz nitelik örneği ise bütün aday kesme noktalarının denenerek en yüksek kazançlı noktanın seçildiğini gösterdi.

Dersin son bölümünde, gerektiğinden karmaşık ağaçların eğitim verisini, hatta gürültüyü bile ezberlediği aşırı öğrenme sorunu ele alındı. Eğitim hatasının düşmesi test başarısını garanti etmez. Çözüm, eğitim verisini artırmak ya da ağacın karmaşıklığını sınırlamaktır. Karmaşıklık; doğrulama kümesiyle ya da yaprak sayısını cezalandıran genelleştirme hatası formülüyle kontrol edilebilir. Modelin başarısını ölçmek için veriyi eğitim ve test kümelerine ayırmanın yaygın yolu olan çapraz doğrulamaya da giriş yapıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
