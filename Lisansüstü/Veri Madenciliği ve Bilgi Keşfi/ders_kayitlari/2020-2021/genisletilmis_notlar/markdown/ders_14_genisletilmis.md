# Ders 14 Genişletilmiş Notu: Öğrenci Proje Sunumları III: Veri Madenciliği Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı
- 2. Rastgele alt küme öznitelik seçimiyle sınıflandırma başarısının iyileştirilmesi
- 3. Korelasyon tabanlı öznitelik ağırlıklandırmalı Naive Bayes
- 4. EEG verisinden derin öğrenmeyle Parkinson tespiti
- 5. Kalp hastalığı tahmininde makine öğrenmesi yöntemlerinin karşılaştırılması
- 6. Öneri sistemlerinde yeni ve tekrar eden öğelerin tüketimi
- 7. Sosyal ulaşım için büyük veri
- 8. Araç ağları için makine öğrenmesi
- 9. Kısa sohbet mesajlarında duygu analizi
- Örnek Sorular

## 1. Oturumun Yapısı

Bu ders, dönem sonundaki proje sunumu haftalarının üçüncüsü ve sonuncusudur. Her öğrenci veri madenciliğiyle ilgili bir makaleyi yaklaşık 15 dakikada tanıttı; hoca süreyi kronometreyle tuttu. Bazı öğrenciler makaledeki yöntemi açık bir veri setinde kendisi de denedi, bazıları uygun veri bulamadığı için yalnız makaleyi anlattı. Oturumda sekiz sunum yapıldı. Hoca her sunumdan sonra veri setinin erişilebilirliği, veri bölmesi, karşılaştırmanın adil olup olmadığı ve sonuçların yorumu üzerine sorular sordu ve öneriler verdi.

Sunumların konuları dönem boyunca görülen konuların uygulamalarıdır: öznitelik seçimi (RSFS), öznitelik ağırlıklandırma ve Naive Bayes (CFW-NB), sınıflandırma yöntemlerinin karşılaştırılması ve değerlendirme ölçütleri (kalp hastalığı), derin öğrenme (EEG ile Parkinson tespiti), öneri sistemleri ve matris ayrıştırma, sosyal ulaşım verisinin madenciliği, araç ağlarında makine öğrenmesi ve metinden duygu analizi.

> **Hocanın vurgusu:** Bir makaleyi okuyup anlatmanın ötesinde yöntemi kendi kodunla uygulamak, konuyu her yönüyle anlamayı sağlar. Hoca uygulama yapan öğrencileri bu yüzden ayrıca övdü; uygulama yapamayanlara da "uygulama tarafı olsa daha güzel olurdu" dedi.

## 2. Rastgele Alt Küme Öznitelik Seçimiyle Sınıflandırma Başarısının İyileştirilmesi

### 2.1 Makalenin konusu

Sunulan makalenin başlığı "Classification Performance Improvement Using Random Subset Feature Selection Algorithm for Data Mining", yani veri madenciliğinde rastgele alt küme öznitelik seçimi algoritmasıyla sınıflandırma performansının iyileştirilmesidir (ekrandan, 00:10:00). RSFS (Random Subset Feature Selection) algoritması büyük bir veri setindeki işe yarar öznitelikleri seçerek boyutu azaltır. Sınıflandırma için standart k-en yakın komşu (kNN) sınıflandırıcısı kullanılır. Algoritmanın temelinde rastgele orman fikri vardır: tek tek değil, rastgele alt kümeler üzerinden çok sayıda deneme yapılır.

Çalışmada genelde bilimsel, özellikle kanserle ilgili veri setleri kullanılmış; öznitelik sayıları 4'ten 22.283'e kadar uzanıyor. Veri setleri büyük ölçüde UCI Machine Learning deposundan alınmış.

### 2.2 Makalede karşılaşılan sorunlar

Sunan öğrenci, yöntemi sıfırdan uygulamaya çalışırken makalede birkaç sorunla karşılaştığını anlattı:

- Algoritmadaki bazı ifadeler önceki çalışmalardan neredeyse aynen alınmış.
- Bazı hesaplamalar yanlış; öğrenci kendi hesapladığında tablodaki değerlerden farklı sonuç buldu.
- Akış şeması ile sözde kod birbirinden farklı.
- Aynı şeyi ifade eden değişkenlerin adı makale içinde değişiyor (bir yerde "separate array", başka yerde "final array").
- Algoritmanın bazı kısıtları (örneğin durma koşulu) açık tanımlanmamış; öğrenci bunları deneme yanılmayla buldu.

### 2.3 Mevcut RSFS'nin sorunu ve önerilen iyileştirme

Makaleye göre mevcut RSFS algoritması öznitelik sayısı orta ve yüksek olan veri setlerinde iyi çalışır; ama öznitelik sayısı 9.000'in üzerine çıktığında sınıflandırma başarısı düşer (ekrandan, 00:20:00). Yani öznitelik sayısı yine azalır ama başarıda kayıp olur.

Önerilen iyileştirme, veriyi algoritmaya vermeden önce eğitim ve test olarak ayırmaktır. Rastgele öznitelik seçimi eğitim verisinde yapılır, sınıflandırma başarısı test verisinde ölçülür. Yazarlara göre bu daha tutarlı bir sınıflandırma sağlar ve sonunda seçilen öznitelik sayısı mevcut yönteme göre daha azdır.

### 2.4 Algoritmanın adımları

Algoritma üç ana aşamadan oluşur: ön işleme, rastgele öznitelik seçimi ve seçilen alt kümeyle sınıflandırma. Öğrencinin kendi düzenlediği sözde koda göre adımlar şöyledir:

1. Veri seti eğitim ve test olmak üzere 2/3 ve 1/3 oranında ayrılır.
2. Öznitelikler normalize edilir: her öznitelik sıfır ortalamalı ve birim standart sapmalı olacak biçimde ölçeklenir.
3. Öznitelikler arasından rastgele bir alt küme seçilir. Alt küme boyutu, öznitelik sayısının karekökünün yuvarlanmışıdır.
4. Veri seti seçilen alt kümeye göre daraltılır ve kNN sınıflandırıcısıyla bir performans ölçütü hesaplanır. Makalede bu ölçüt recall değerine dayanır.
5. Alt kümedeki her özniteliğin ilgi düzeyi (relevance) güncellenir: o anki performans ile beklenen performans arasındaki fark, bir önceki adımdaki ilgi düzeyine eklenir.
6. 3-5 arası adımlar 1000 iterasyon tekrarlanır. Sonunda bütün öznitelikler için bir ilgi düzeyi tablosu oluşur.
7. İlgi düzeyleri kümülatif normal dağılımla normalize edilir ve bir değişim ölçüsüne ("delta val") bakılır.
8. Bu değer 0,05'ten küçükse seçilecek öznitelik kalmamıştır ve algoritma durur. Değilse normalize değeri 0,99 olasılığın üstünde olan öznitelikler arasından en üstteki iki öznitelik son öznitelik kümesine eklenir.
9. Eklenen öznitelikler, tekrar seçilmesinler ve "delta val" hesabına katılmasınlar diye seçim havuzundan çıkarılır. Sonra döngü tekrar eder.

<!-- BELİRSİZ: "delta val" değerinin tam tanımı altyazıda net değil; öğrenci normalize değerlerin varyasyon katsayısına bakıldığını söylüyor, formül karelerde görünmüyor. -->

Öğrenci 9. adımın makalede verilmediğini anlattı: ilk yazdığı kod sekiz öznitelik seçtikten sonra durmuyor, yeni öznitelik de seçmeden aynı sekiz öznitelikle çalışmaya devam ediyordu. Seçilen öznitelikleri havuzdan çıkarınca değer 0,05'in altına düşüp algoritma durdu.

> **Ek bilgi (derste anlatılmadı):** Burada "ilgi düzeyi" bir özniteliğin, içinde yer aldığı rastgele alt kümelerin ortalamanın üstünde ya da altında başarı vermesine göre biriken puanıdır. Çok sayıda rastgele alt kümede iyi sonuç veren öznitelik, tek başına değerlendirilmese bile yüksek puan toplar. Bu, rastgele ormandaki öznitelik önemi fikrine benzer: her denemede küçük bir alt küme kullanılır, önem bütün denemelerin toplamından çıkar.

### 2.5 Forest veri setinde adım adım uygulama

Öğrenci yöntemi UCI'daki Forest veri setinde (orman tipleriyle ilgili) kendisi uyguladı ve slaytlara kendi ekran görüntülerini koydu (ekrandan, 00:25:00):

- Veri seti: 523 örnek, 27 öznitelik, 4 sınıf. Veri (2/3, 1/3) oranında ayrılıyor.
- Öznitelikler normalize ediliyor. Min-max normalizasyonu ile standart sapma normalizasyonu farklı öznitelikler seçtiriyor.
- Alt küme boyutu: $\sqrt{27} \approx 5{,}2$ yuvarlanınca 5.

> **Ders sonrası not:** Altyazıda örnek sayısı 520 olarak geçiyor, slaytta 523 yazıyor. Sınıflandırma raporundaki test desteklerinin toplamı $54 + 48 + 37 + 59 = 198$'dir (ekrandan, 00:30:00); bu, 523'ün üçte biri olan yaklaşık 174'ten farklıdır. Büyük olasılıkla veri setinin kendi hazır eğitim/test bölmesi kullanılmıştır (ekranda 325 satırlık bir tablo görünüyor).

İlk adımda algoritma rastgele 17, 26, 1, 3 ve 7 numaralı öznitelikleri seçti ve bu özniteliklerle kNN çalıştırdı. Sonuçta örneğin 0 etiketli sınıf için 7 doğru, 47 yanlış sınıflandırma görüldü. Toplamlar kümülatif tutulduğu için her adımda üst üste eklenir. Sıfırıncı adımda başka bir değer olmadığından beklenen performans ile o anki performans aynıdır (yaklaşık %54), bu yüzden ilgi düzeyleri sıfır olarak başlar; ama bu adımda beklenen performans değeri oluşmuş olur.

İkinci adımda seçilen öznitelikler 22, 24, 9, 1 ve 25 oldu. Beklenen değer yaklaşık %56'ya, o anki performans %58'e çıktı; performans beklenenden yüksek olduğu için bu özniteliklerin ilgi düzeyleri pozitif yönde güncellendi.

<!-- BELİRSİZ: ikinci adımdaki yeni ilgi düzeyi değeri altyazıda "6, 2" diye geçiyor; slayt karesi yok, tam değer okunamadı. -->

Dördüncü adımdan sonraki ilgi düzeyi matrisinde, örneğin 6. özniteliğin ilgi düzeyi diğerlerine göre yüksekti; algoritma bu özniteliğin seçilebilir olduğunu söylüyordu. Bin iterasyon sonunda beklenen değer 70, performans 84 düzeyine çıktı (toplamlar kümülatif tutulduğu için). Son "delta val" hesabıyla 27 öznitelik 8'e indi.

### 2.6 Sonuçların karşılaştırılması

Öğrenci makalede seçilen öznitelikleri ve kendi bulduğu öznitelikleri aynı kNN ile karşılaştırdı (ekrandan, 00:30:00):

| Öznitelik kümesi | Sınıf 0 F1 | Sınıf 1 F1 | Sınıf 2 F1 | Sınıf 3 F1 | Doğruluk |
|---|---|---|---|---|---|
| Makale: {1, 2, 3, 5, 10, 11, 14, 15} | 0,94 | 0,79 | 0,93 | 0,85 | 0,88 |
| Öğrencinin bulduğu: {0, 1, 2, 4, 5, 9, 13, 14} | 0,88 | 0,94 | 0,79 | 0,94 | 0,90 |

Her iki tabloda test desteği 54, 48, 37, 59 (toplam 198). Recall değerleri makale kümesi için 0,98, 0,67, 0,89, 0,95; öğrencinin kümesi için 0,98, 0,92, 0,68, 0,95'tir. Doğruluk, desteklerle ağırlıklı recall ortalamasına eşittir: $(0{,}98 \cdot 54 + 0{,}92 \cdot 48 + 0{,}68 \cdot 37 + 0{,}95 \cdot 59)/198 \approx 0{,}900$ ve makale kümesi için $\approx 0{,}879$ (ara adım eklendi); ekrandaki 0,90 ve 0,88 ile tutarlıdır.

Öğrenci, 27 özniteliğin hepsiyle elde edilen doğruluktan daha yüksek bir doğruluğu 8 öznitelikle bulduğunu, öznitelik azalırken doğruluğun artmasının nedenini tam anlayamadığını söyledi.

İki kümenin farklı sınıflarda güçlü olduğu tablodan görülüyor: makale kümesi 0. ve 2. sınıfta, öğrencinin kümesi 1. ve 3. sınıfta daha yüksek F1 veriyor. Öğrenci bu yüzden iki modelden bir topluluk (ensemble) model kurulursa başarının artabileceğini önerdi.

### 2.7 Gelecek çalışmalar

- Sistemin başarısı temelde sınıflandırıcının başarısına bağlıdır; kNN'deki k değerinin 2 ya da 5 seçilmesi bile sonucu değiştiriyor. Farklı sınıflandırıcılarla deneme yapılabilir.
- Normalizasyon yöntemi seçilen öznitelikleri değiştirdiği için normalizasyonun alt küme seçimine ve başarıya etkisi incelenebilir.

## 3. Korelasyon Tabanlı Öznitelik Ağırlıklandırmalı Naive Bayes

### 3.1 Sunumun akışı ve temel önerme

Bu sunum korelasyon tabanlı öznitelik ağırlıklandırmalı Naive Bayes algoritmasını (CFW-NB) anlattı. Hoca sunumun başında bir terim düzeltmesi yaptı.

> **Hocanın vurgusu:** Veri madenciliğinde "feature" için "özellik" yerine "öznitelik" denmesi daha doğru ve daha anlaşılırdır.

Naive Bayes, sınıf etiketli eğitim örneklerinden bir sınıflandırıcı kuran Bayes ağı tabanlı bir öğrenicidir; basitliği, verimliliği ve etkinliği nedeniyle veri madenciliği ve makine öğreniminde en iyi algoritmalardan biri sayılır. Çalışmanın önermesi şudur: Naive Bayes için en öngörücü öznitelikler sınıfla yüksek oranda ilişkili (karşılıklı alakası en büyük), ama diğer özniteliklerle ilişkisiz (karşılıklı artıklığı en küçük) olanlardır. Bu önermeye dayanan korelasyon tabanlı öznitelik ağırlıklandırma (CFW) filtresi öğrenme başarısını artırır (ekrandan, 00:35:00).

### 3.2 Naive Bayes'in hatırlatılması

$A_1, A_2, \dots, A_m$ öznitelik değişkenleri olsun ve bir test örneği $x$, $(a_1, a_2, \dots, a_m)$ öznitelik vektörüyle gösterilsin; $a_i$, $A_i$ özniteliğinin değeridir. $x$ için tahmin edilen sınıf:

$$c(x) = \arg\max_{c \in C} P(c)\, P(a_1, a_2, \dots, a_m \mid c)$$

$\arg\max$ bütün sınıflar üzerinde arama yapar ve ifadeyi en büyük yapan sınıfı seçer. Koşullu bileşik olasılık $P(a_1, \dots, a_m \mid c)$'yi doğrudan hesaplamak zordur. Öznitelikler sınıf verildiğinde birbirinden bağımsızsa

$$P(a_1, a_2, \dots, a_m \mid c) = \prod_{i=1}^{m} P(a_i \mid c)$$

yazılabilir ve sınıflandırıcı $c(x) = \arg\max_{c} P(c)\prod_{i} P(a_i \mid c)$ biçimine sadeleşir. $P(c)$ ve $P(a_i \mid c)$ eğitim örneklerinden kolayca tahmin edildiği için Naive Bayes'in öğrenilmesi kolay ve etkilidir.

Öğrenci bağımsızlık ile ilişkisizlik arasındaki farkı da hatırlattı: rastgele değişkenler bağımsızsa ilişkisizdir, ama ilişkisiz olmaları bağımsız oldukları anlamına gelmez.

### 3.3 Naive Bayes'i iyileştirme yaklaşımları

Gerçek hayatta öznitelikler çoğu zaman bağımsız değildir. Literatürdeki iyileştirmeler altı gruba ayrılır: yapı genişletme, örnek seçimi, öznitelik seçimi, örnek ağırlıklandırma, ince ayar ve öznitelik ağırlıklandırma. Sunum öznitelik ağırlıklandırmaya odaklandı. Öznitelik ağırlıklandırma, daha az öngörücü özniteliklerden çok daha öngörücü olanlara önem verir.

### 3.4 Öznitelik ağırlıklı Naive Bayes

Öznitelik ağırlıklandırma yaklaşımı öngörücü öznitelikleri önemlerine göre farklı ağırlıklandırır; ortaya çıkan model Öznitelik Ağırlıklı Naive Bayes (FWNB) diye adlandırılır. Öznitelikler bağımsız değilse eşitlik bozulur ve ağırlıklar devreye girer (ekrandan, 00:40:00):

$$P(a_1, a_2, \dots, a_m \mid c) \neq P(a_1 \mid c)\,P(a_2 \mid c) \cdots P(a_m \mid c)$$

$$P(a_1, a_2, \dots, a_m \mid c) \approx P(a_1 \mid c)^{W_1}\,P(a_2 \mid c)^{W_2} \cdots P(a_m \mid c)^{W_m}$$

Slayttaki soru şudur: koşullu bileşik olasılığı bireysel koşullu olasılıkların çarpımı biçiminde yazabilmek için $W_1, W_2, \dots, W_m$ ağırlıkları ne olmalıdır? Bu ağırlıklar öznitelik-öznitelik ve öznitelik-sınıf korelasyonlarıyla hesaplanır.

### 3.5 Korelasyon tabanlı ağırlık

CFW'de bir özniteliğin ağırlığı, öznitelik-sınıf korelasyonu (karşılıklı alaka) ile ortalama öznitelik-öznitelik korelasyonu (ortalama karşılıklı artıklık) arasındaki farkın sigmoid dönüşümüdür (ekrandan, 00:35:00; 00:50:00):

$$W_i = \frac{1}{1 + e^{-D_i}}$$

Burada $D_i$, $A_i$ özniteliğinin sınıf $C$ ile normalize korelasyonundan, $A_i$'nin diğer özniteliklerle ortalama normalize korelasyonunun çıkarılmasıyla bulunur. $D_i$ çok büyükse $W_i$ 1'e, çok küçükse 0'a yaklaşır. Hem öznitelik-sınıf hem öznitelik-öznitelik korelasyonu formülde bir normalizasyon işleminden geçirilir; korelasyon değerleri eğitim verisinden kolayca hesaplanır.

<!-- BELİRSİZ: D_i ve normalize korelasyonların slayttaki tam formülleri 00:41-00:43 arasında anlatıldı; bu anların karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** CFW makalesinde korelasyon büyük olasılıkla karşılıklı bilgiyle ölçülür: $I(A_i; C) = \sum_{a_i}\sum_{c} P(a_i, c)\log\frac{P(a_i, c)}{P(a_i)P(c)}$. Büyük olasılıkla $D_i = NI(A_i; C) - \frac{1}{m-1}\sum_{j \neq i} NI(A_i; A_j)$ biçimindedir; $NI$, karşılıklı bilginin bütün öznitelikler üzerindeki ortalamaya bölünerek normalize edilmiş hâlidir. Sigmoid, farkı $(0, 1)$ aralığına taşıyıp ağırlığın negatif olmasını önler.

### 3.6 Deneyler

Makalede 36 UCI veri setinde CFW; Naive Bayes ve yedi ağırlıklandırma filtresiyle (KLMFW: Kullback-Leibler, GRFW: kazanç oranı, DTFW: karar ağacı, DFW: derin öznitelik ağırlıklandırma, DEFW: diferansiyel evrim, CLLFW: koşullu log olabilirlik, MSEFW: ortalama kare hata tabanlı) karşılaştırılmış (ekrandan, 00:45:00):

| Yöntem | CFW | NB | KLMFW | GRFW | DTFW | DFW | DEFW | CLLFW | MSEFW |
|---|---|---|---|---|---|---|---|---|---|
| Ortalama doğruluk | 84,41 | 83,31 | 82,17 | 82,70 | 83,37 | 83,61 | 84,37 | 85,07 | 85,12 |
| W/T/L (CFW'ye göre) | - | 12/24/0 | 15/21/0 | 14/22/0 | 8/25/3 | 8/28/0 | 2/29/5 | 1/27/8 | 0/29/7 |

Ortalamaya göre Naive Bayes sınıfı %83,31, CFW %84,41 doğrulukla tespit ediyor. CLLFW ve MSEFW ortalamada biraz daha yüksek (85,07 ve 85,12), ama bu iki filtrenin işlem yükü ve karmaşıklığı çok fazla, hesaplamaları çok zaman alıyor; CFW daha az karmaşıklıkla yüksek başarı verdiği için tercih edilir.

Tablodaki işaretler istatistiksel karşılaştırmayı gösterir: dolu daire, CFW'nin o veri setinde o yöntemden anlamlı olarak daha iyi olduğunu; boş daire daha kötü olduğunu; işaretsiz hücre beraberliği gösterir. Örneğin vote veri setinde CFW 92,11, NB 90,21 (dolu daire, CFW daha iyi); KLMFW (93,01) ve GRFW (yaklaşık 93) işaretsiz, yani değerler yakın olduğu için beraberlik sayılmış; DTFW (95,40), DEFW (95,10), CLLFW (95,56) ve MSEFW (95,52) boş daireyle işaretli, yani bu yöntemler CFW'den daha iyi. W/T/L satırı kazanma, beraberlik ve kayıp sayılarıdır; her sütunda toplam 36'dır (örneğin $12 + 24 + 0 = 36$).

> **Hocanın vurgusu:** Bu kazanma/beraberlik/kayıp değerlendirmesi çok güzel bir değerlendirmedir. Tezlerde ve bildirilerde ortalama başarının yanında yöntemin kaç veri setinde kazanıp kaç tanesinde kaybettiğinin istatistiğini de vermek gerekir.

Makalede ayrıca 15 metin veri setinde (doküman ve kelime sayılarıyla) multinomial Naive Bayes ve complement Naive Bayes'e CFW uygulanmış; CFW uygulanmış hâli her veri setinde daha başarılı çıkmış.

### 3.7 Kısıt ve öğrencinin denemesi

CFW'nin bir dezavantajı vardır: öznitelikler nominal olmalıdır. Özniteliklerden biri bile sayısal ise filtre olduğu gibi kullanılamaz; sayısal değerlerin nominale dönüştürülmesi (ayrıklaştırma) gerekir. Bu hem işlem maliyeti getirir hem veri kaybına yol açabilir. 1993 tarihli "Multi-Interval Discretization of Continuous-Valued Attributes for Classification Learning" makalesi bu dönüşüm için MDL tabanlı bir yöntem önerir; öğrenci bu karmaşık algoritmayı henüz uygulayamadığını söyledi.

Vote veri seti yalnız nominal öznitelik içerir ve iki sınıflıdır (kişinin demokrat mı cumhuriyetçi mi olduğu). Öğrenci WEKA ile yöntemi uyguladı ve makaledeki %92,11 değerinin aynısını elde etti. Gelecek çalışma olarak ağırlık hesabında sigmoid yerine hiperbolik tanjant, ReLU, parametrik ReLU, softmax gibi başka fonksiyonların başarıma etkisini incelemeyi önerdi.

### 3.8 Hocanın değerlendirmesi

Hoca, öznitelik seçmenin ayrı bir yaklaşım olduğunu, bu çalışmanın ise özniteliklere ağırlık vererek çözüm aradığını ve bunun mantıklı olduğunu söyledi.

> **Hocanın vurgusu:** Ağırlık vermenin yanında, paralelinde öznitelikleri eleme ve azaltma da denenip hangisinin daha verimli olduğu karşılaştırılmalıdır. Hoca yazarlardan böyle bir karşılaştırma isteyeceğini söyledi.

## 4. EEG Verisinden Derin Öğrenmeyle Parkinson Tespiti

### 4.1 EEG ve problem

EEG beyindeki elektriksel aktiviteyi ölçer. Genellikle epilepsi için kullanılır, ama Alzheimer, Parkinson ve uyku bozuklukları gibi hastalıklarda da kullanılır. Kafa derisine çok sayıda elektrot yerleştirilir; elektrot sayısı 14, 40 ya da 64 olabilir. Bu çalışmada 14 elektrot kullanılmış. Parkinson hastalığının henüz kesin bir tanı ve tedavi yöntemi yoktur; klinik yolla konan teşhisin biyoişaretler ve görüntüleme yöntemleriyle kolaylaştırılıp kolaylaştırılamayacağı araştırılmaktadır.

Çalışma 2018 tarihlidir ve bu alanda derin öğrenmeyle yapılmış ilk çalışmadır. EEG yapısı gereği karmaşık olduğu için alandaki çalışma sayısı sınırlıdır; Parkinson için genelde ses kaydı veri setleri kullanılır.

### 4.2 Veri seti ve ön işleme

Veri bir üniversite hastanesinden etik kurul onayıyla alınmış. İki grup var: Parkinson hastaları ve sağlıklı kontrol grubu, her grupta 20 kişi. Grupların yaş ortalamaları ve kadın-erkek sayıları yakın seçilmiş (ilk grupta 10 kadın 10 erkek, sağlıklı grupta 9 erkek 11 kadın); sağlıklı grupta daha önce nörolojik ya da ruhsal bozukluk olmamasına dikkat edilmiş; iki grubun mini mental durum muayenesi sonuçları normal aralıkta ve birbirine yakın. Örnek EEG kayıtlarında Parkinson hastasının işaretinde daha fazla dalgalanma görülüyor.

Ön işleme (ekrandan, 00:55:00):

- EEG dinlenme durumunda, gözler kapalı çekilmiştir. Göz kırpma etkilerini gidermek için ±100 µV'yi aşan sinyal genlikleri bir eşik tekniğiyle atılmıştır.
- Örnekleme: 128 Hz.
- Kanal sayısı: 14.
- 1-49 Hz frekans aralığını filtrelemek için 6. dereceden bant geçiren (Butterworth) filtre.
- Ön işleme sonucunda 1588 epoch daha fazla analiz için kullanılmıştır.

> **Ders sonrası not:** Altyazıda epoch sayısı "1508", hocanın okuduğu frekans aralığı "1-46 Hz" olarak geçiyor; slaytta 1588 epoch ve 1-49 Hz yazıyor.

### 4.3 CNN mimarisi ve eğitim

Kullanılan mimari 13 katmanlı bir evrişimli sinir ağıdır (CNN): evrişim, max pooling, dropout ve tam bağlı katmanlar. 14 elektrot olduğu için başlangıç girdisi 256 × 14 boyutundadır. Sinyaller ön işlemeden sonra doğrudan modele verilir; çıkış normal ve Parkinson olmak üzere iki sınıflıdır. Filtre sayısı kaba kuvvetle (brute force) denenerek en iyi değer olan 5 seçilmiş.

**Soru:** Girdi katmanındaki 256 neyin uzunluğu? **Cevap:** 14 elektrot var; belirli bir frekans aralığı Butterworth filtresiyle süzüldükten sonra 256 × 14 boyutunda bir işaret elde edilmiş. Hoca bunun, daha önce gösterilen dalgalı EEG grafikleri gibi ham bir işaret olduğunu söyledi; kaydın kaç saniyelik olduğu sunumda cevaplanmadı.

Eğitim (ekrandan, 01:00:00):

- 10 katlı çapraz doğrulama: 9 kat eğitim, 1 kat test; işlem 10 kez tekrarlanır.
- Eğitim verisinin %20'si doğrulama kümesi.
- Öğrenme oranı 0,0001.
- Optimizasyon: Adam.
- Aktivasyon: her katmanda ReLU, son katmanda softmax.

Sonuçlar: %88 doğruluk, %91 duyarlılık (sensitivity) ve %84 özgüllük (specificity). Makalede dropout katmanlı ve dropout'suz model de karşılaştırılmış: dropout olmadığında bazı yerlerde eğitim başarısı artarken doğrulama başarısı düşüyor, yani aşırı öğrenme (overfitting) görülüyor; bu yüzden dropout katmanı kullanılmış.

### 4.4 Önceki çalışmalar ve önerilen tanı sistemi

Makalede verilen önceki çalışmalar sınıflandırmadan çok öznitelik çıkarımına odaklanmış: normal grup ile Parkinson grubunun EEG'lerini ayırmak için istatistiksel yöntemler (yüksek dereceli istatistikler), spektrum analizi ve dalgacık paket entropisi gibi öznitelikler kullanılmış. Öğrencinin eklediği 2020 tarihli çalışmada derin yinelemeli sinir ağı kullanılmış; doğruluk verilmemiş, %84 duyarlılık ve %91 özgüllük bildirilmiş.

Makale ayrıca web tabanlı bir tanı sistemi öneriyor: kliniğin sunucusunda saklanan EEG kayıtları buluta entegre edilmiş modele gönderilir, teşhis kliniğe geri döner ve hastaya mesajla iletilebilir; amaç klinisyenlerin iş yükünü azaltmaktır.

Avantaj: derin öğrenme kullanıldığı için ayrıca öznitelik çıkarma ya da seçme gerekmemiş ve az sayıda katılımcıyla iyi sonuç alınmış. Dezavantaj: tıbbi veri olduğu için denek sayısı az.

### 4.5 Öğrencinin denemesi

Makalenin verisi açık olmadığı için öğrenci internette başka bir EEG veri seti buldu: dinlenme durumunda çekilmiş 15 hasta ve 16 sağlıklı, toplam 31 katılımcı. Bu veride Parkinson grubu için ilaç alınarak (on) ve ilaç bırakılarak (off) çekilmiş iki durum var; bu, işi karmaşıklaştırıyor.

Ön işleme (ekrandan, 01:05:00): epoch'lar bulunup ortalamaları alınarak olaya ilişkin potansiyel (ERP) hesaplandı; kötü kanalları dışlamak için bağımsız bileşen analizi (ICA) uygulandı (kötü kanal çıkmadı); 6. dereceden bant geçiren filtre ve 128 Hz örnekleme kullanıldı. Literatüre göre Parkinson için alfa, beta, teta ve delta bantlarına odaklanmak gerektiği için her kanalda bu bantların ortalama ve medyan değerleri hesaplanıp tablo biçiminde bir veri seti oluşturuldu. Planı, standart sapma gibi başka öznitelikler eklemek ve öznitelik çıkarmadan ham sinyalleri doğrudan derin öğrenmeye vermek.

Ayrıca Parkinson'da en çok çalışılan ses kaydı verisini de denedi: 26 öznitelikli bu veri seti işlemesi kolay bir veri ve birkaç yöntemde çok yüksek sonuç verdi (epoch 100, büyük olasılıkla batch boyutu 32, sigmoid aktivasyon).

**Soru:** Ses verisi kolay ayrıştırılabilir gibi görünüyor, öyle mi? **Cevap:** Evet, EEG'ye göre çok daha kolay bir veri seti.

> **Hocanın vurgusu:** Makaledeki veri açık değilse, yazara e-posta atıp akademik çalışma için kullanılacağını belirterek veriyi talep etmek denenebilir.

## 5. Kalp Hastalığı Tahmininde Makine Öğrenmesi Yöntemlerinin Karşılaştırılması

### 5.1 Makale ve veri seti

Sunulan makale "Performance evaluation of different machine learning techniques for prediction of heart disease" başlıklı, tek yazarlı bir çalışmadır (ekrandan, 01:10:00). Altı makine öğrenmesi yöntemi sekiz performans ölçütüyle karşılaştırılıyor. Girişte kalp hastalıklarının yaygın ölüm nedeni olduğu ve teşhisin zaman, emek ve maliyet gerektirdiği, bu yüzden doktorlara yardım edecek otomatik bir mekanizmanın yararlı olacağı anlatılıyor.

Veri seti UCI'daki Statlog kalp hastalığı veri setidir. 13 öznitelik vardır: yaş, cinsiyet, göğüs ağrısı tipi, dinlenme tansiyonu, serum kolesterolü, açlık kan şekerinin 120'den büyük olup olmaması, ulaşılan en yüksek kalp hızı, egzersizle tetiklenen anjin, elektrokardiyografik sonuçlar, thal gibi. Yaş, tansiyon, kolesterol ve en yüksek kalp hızı gerçel sayı; cinsiyet, açlık kan şekeri ve egzersiz anjini ikili (0-1); göğüs ağrısı tipi (1-4 arası dört değer), EKG sonuçları (0, 1, 2) ve thal (3 normal, 6 kalıcı bozukluk, 7 geri döndürülebilir bozukluk) nominaldir. Sınıf etiketinde hastalığın yokluğu 1, varlığı 2 ile gösterilmiştir.

Veri setinde 270 örnek vardır: 120'si kalp hastalığı olan, 150'si olmayan ($120 + 150 = 270$). Çalışmada hastalığı olan örnekler negatif, olmayanlar pozitif sınıf olarak alınmış.

**Soru:** Burada pozitif sınıf dediği sınıf, kalp hastalığı var demek değil mi? **Cevap:** Hayır, tersi kullanılmış; pozitif sınıf kalp hastalığı olmayan sınıftır. Hoca bunun garip olduğunu söyledi.

Yazar önce her iki sınıf için özniteliklerin korelasyon matrisini incelemiş; köşegen 1'dir. Örneğin hastalık yok sınıfında yaş, cinsiyet ve ulaşılan en yüksek kalp hızıyla negatif, diğerleriyle pozitif korelasyonludur. Veri tıbbi olduğu için boyut indirgeme ya da başka bir ön işleme yapılmamış.

### 5.2 Yöntemler ve ölçütler

Altı yöntem (ekrandan, 01:15:00): yapay sinir ağları, destek vektör makineleri, lojistik regresyon, k-en yakın komşu, sınıflandırma ağacı ve Naive Bayes. Performans karşılaştırması için karışıklık matrisi ve ROC eğrileri kullanılmış. Çalışmanın güzel yanlarından biri, her yöntemin parametrelerinin tablonun altında verilmesidir: örneğin yapay sinir ağında 10 gizli nöron ve 2000 epoch, kNN'de 5 komşu ve öklid uzaklığı. Değerlendirme 10 katlı çapraz doğrulamayla yapılmış.

Sekiz ölçüt: doğruluk (accuracy), duyarlılık (sensitivity), özgüllük (specificity), kesinlik (precision), negatif öngörü değeri, yanlış pozitif oranı, yanlış sınıflandırma oranı ve F1 skoru. Tip 1 hata kalp hastalığı olanın olmayan diye, tip 2 hata olmayanın olan diye tahmin edilmesidir. F1 skoru precision ile recall'un harmonik ortalamasıdır.

> **Ek bilgi (derste anlatılmadı):** $F_1 = \dfrac{2 \cdot \text{precision} \cdot \text{recall}}{\text{precision} + \text{recall}}$. Harmonik ortalama iki değerden küçük olana yakın kalır; bu yüzden precision ya da recall'dan biri düşükse F1 de düşük çıkar.

### 5.3 Sonuçlar

Karışıklık matrislerine göre gerçek pozitif sayısı (hastalık yok sınıfının doğru tahmini) en yüksek lojistik regresyonda (133); gerçek negatif sayısı (hastalığı olanın doğru tahmini) en yüksek destek vektör makinelerinde. Gerçek negatife göre en kötü sonuçlar sınıflandırma ağacı ve kNN'de. Doğrulukta lojistik regresyon ve yapay sinir ağları önde (0,85 ve 0,84). Özgüllük en yüksek SVM'de olduğu için, yazara göre kalp hastalığı olan örnekleri yakalamak isteniyorsa SVM kullanılmalıdır.

ROC eğrisinin altındaki alan 1'e ne kadar yakınsa sınıflayıcı o kadar iyidir. Hastalık var durumu için yapay sinir ağları, hastalık yok durumu için destek vektör makineleri 1'e en yakın eğriyi veriyor.

Sonuç (ekrandan, 01:20:00): en iyi sonuç %85 doğruluk, %89 duyarlılık ve %81 özgüllükle lojistik regresyon. Yazara göre çalışma daha farklı ve ayrıntılı verilerle genişletilebilir.

### 5.4 Öğrencinin bulduğu tutarsızlık ve denemesi

Öğrenci, makaledeki ölçüt tablosu ile aynı değerlerin görselleştirildiği ikinci tablonun birbirini tutmadığını gösterdi: örneğin negatif öngörü değeri kNN için birinde 0,85, diğerinde 0,79. Gerçek pozitif sayılarından kendisi yeniden hesap yapıp ilk tablonun doğru olduğunu buldu; değerler ikinci tabloda büyük olasılıkla kaymış. Yazarın kNN'nin en yüksek yanlış sınıflandırma oranına sahip olduğu yorumu bu hatalı tabloya dayanıyor.

Veri temiz olduğu için öğrenci de ön işleme yapmadı. Yazarın parametreleriyle benzer sonuçlar aldı (lojistik regresyonda 0,84, SVM'de 0,82). Klasik olmayan iki yöntem de denedi: Random Forest 0,78, Gradient Boosting 0,80 doğruluk verdi; sinir ağının gizli katman ve iterasyon sayısını değiştirse de 0,85'i geçemedi.

## 6. Öneri Sistemlerinde Yeni ve Tekrar Eden Öğelerin Tüketimi

### 6.1 Davranış analizi ve öneri sistemleri

Davranış analizi, müşterilerin geçmiş davranışlarına bakarak geleceğe dönük tahmin yapar; veri davranışlar, tercihler ve geçmiş gibi çok sayıda bilgi içerebilir. Bilinen yöntemler arasında bulanık kümeleme, birliktelik kuralları ve pazar sepeti analizi var.

Öneri sistemlerinde üç yaklaşım vardır: içerik tabanlı, işbirlikçi filtreleme ve ikisini birleştiren hibrit yaklaşım. İşbirlikçi filtreleme ikiye ayrılır: bellek tabanlı (kullanıcı tabanlı ya da öğe tabanlı) ve model tabanlı (kümeleme, matris ayrıştırma yöntemleri ve diğerleri). Makale matris ayrıştırma yöntemleriyle ilgileniyor.

İşbirlikçi filtreleme ilk kez 1992'de önerilmiş ve öneri sistemlerinde en çok kullanılan yaklaşımdır. Temel fikri, bir grup kullanıcının tercih ve seçimlerinin benzer kullanıcılara öneri olarak verilmesidir: önce kullanıcıların benzerlikleri hesaplanır, sonra benzer kullanıcıların yüksek puan verdiği öğeler önerilir. Büyük sorun, matrislerin çok büyük ve çok seyrek olmasıdır.

### 6.2 Matris ayrıştırma

Matris ayrıştırma (ekrandan, 01:35:00):

- Seyrek kullanıcı × öğe matrisleri üzerinde çalışmayı sağlayan bir tekniktir.
- Kullanıcıları ve öğeleri, öğe puanlarından türetilen faktör vektörleriyle tanımlar.
- Gerçek zamanlı açık (explicit) geri bildirim seyrekliğe yol açar.
- Matris ayrıştırma; arama geçmişi, satın alma geçmişi, arama örüntüleri gibi verilerden çıkarılan örtük (implicit) geri bildirimi de hesaba katar.

### 6.3 Yeni ve tekrar eden öğeler

Makale iki tür tüketime odaklanıyor. Yeni (novel) öğe, kullanıcının bir öğeyi ilk kez tüketmesidir (örneğin yeni bir şarkıyı ilk kez dinlemek); bu keşif (exploration) olarak adlandırılır. Tekrar eden (repeated) öğe, daha önce tüketilen öğenin yeniden tüketilmesidir (daha önce dinlenen şarkıyı tekrar dinlemek); bu sömürü (exploitation) olarak adlandırılır. Keşfe örnek yeni bir kitap okumak, haber okumak, film izlemek; sömürüye örnek aynı telefon uygulamasını sürekli açmak ya da market alışverişinde hep aynı yere gidip aynı ürünleri almaktır.

Makalenin öne çıkardığı bir nokta, öneri sistemlerinde insan davranışının hiçbir zaman optimal olmamasıdır: beş kullanıcının keşif oranları çizildiğinde bazıları hiç keşif yapmıyor, bazıları çok keşif yapıyor. Bütün insanlar aynı yapıya sokulamaz.

### 6.4 Veri setleri

Veri Reddit (iki veri seti), Last.fm, Twitter (iki veri seti) ve Gowalla'dan toplanmış; toplam altı-yedi veri seti var. Reddit'te bir kullanıcının bir alt sayfaya (subreddit) yorum bırakması, Last.fm'de bir kullanıcının bir sanatçıyı dinlemesi, Twitter'da bir konumdan tweet atılması, Gowalla'da bir konumda check-in yapılması matris elemanı olarak alınmış.

Matrislerin yoğunluğu genelde çok düşük; yalnız Last.fm'de yoğunluk görece yüksek. Tekrar tüketim oranı Reddit'te ve Last.fm'de yüksek, konum verilerinde düşük. Açıklama şudur: bir şarkıyı ya da bir sayfayı tekrar ziyaret etmek kolaydır, ama fiziksel bir konuma tekrar tekrar gitmek daha düşük olasılıklıdır. Dijital dünya keşif için çok olanak sunsa da insanlar bildikleri yerde kalmayı tercih ediyor. Last.fm'de tekrar yüksek olmasına rağmen keşif de fazladır; müzik keşfetmek yeni bir Reddit sayfası keşfetmekten daha kolay ve daha çok tercih edilen bir davranış olarak açıklanıyor.

### 6.5 Karşılaştırılan modeller ve önerilen karışım modeli

Karşılaştırılan modeller (ekrandan, 01:40:00):

- **Global model:** her öğenin genel popülerliğini olasılık olarak kullanan temel (baseline) model.
- **NMF (negatif olmayan matris ayrıştırma):** matris elemanlarının hiçbirinin negatif olmamasını sağlar.
- **HBPF (hiyerarşik Bayes Poisson modeli):** çarpık ve seyrek veri için uygundur.
- **LDA:** faktör vektörlerini üreterek Bayesçi biçimde matris ayrıştırma yapar.
- **MPE (ortalama sonsal kestirim):** önsel ve düzleştirme kullanarak sonsal bir kestirim çıkarır.
- **Önerilen karışım (mixture) modeli:** MPE üzerine kurulur.

Karışım modeli her matris elemanı için iki bileşen hesaplar: bireysel bileşen kullanıcının kendi geçmişine, popülasyon bileşeni bütün kullanıcıların tercihlerine bakar. İki bileşen bir ağırlıkla birleştirilir ve sonuçta bir olasılık verilir. Ağırlık beta önseliyle hesaplanır; formülasyon, kullanıcı hakkında hiç veri yoksa ağırlığın varsayılan bir önsel değer alacağı biçimde kurulmuştur.

<!-- BELİRSİZ: karışım modeli ve beta önseli formülleri 01:41 civarında gösterildi; bu anın karesi yok. -->

### 6.6 Değerlendirme ölçütleri ve sonuçlar

İki ölçüt kullanılmış:

- **Ortalama log olasılık:** modelin gelecekteki veriyi tahmin edebilme yeteneğidir; her kullanıcı-öğe tüketimi için ortalama log olasılık hesaplanır. Log kayıp ne kadar düşükse model o kadar başarılıdır.
- **Recall@K:** yazarların önerdiği bir recall ölçüsüdür; öğeler azalan skora göre sıralanır ve gerçekte tüketilen öğelerin ilk K içinde olup olmadığına bakılır. Değer ne kadar yüksekse model o kadar başarılıdır.

Yani iki ölçüt ters yönde çalışır: recall yüksek, log kayıp düşük olmalıdır. Sonuçlarda önerilen karışım modeli genelde daha iyi çıkıyor; MPE bazı yerlerde biraz daha iyi sonuç verse de yazarlar kendi modellerini öne çıkarmış.

### 6.7 Öğrencinin denemesi ve eleştirisi

Öğrenciye, kendi modelin hem recall hem log olasılıkta öne çıkması garip geldi ve veriyi inceledi. Veri yalnız hazır matris biçiminde verilmiş (örneğin Last.fm'de kullanıcı kimliği, sanatçı kimliği ve dinleme sayısı); verinin özgün hâli ve üretici süreçteki faktörlerin nasıl alındığı bilinmiyor. Yalnız yazarların kendi modelinin kodu yayımlanmış, karşılaştırılan diğer modellerin kodu yok; yazarlar onları da kendileri uyguladığını söylüyor. Ayrıca kod Python 2 ile yazılmış, güncel sürümlerde çok hata veriyor ve paketlerdeki hesaplama farkları sonuçları değiştirebiliyor.

Öğrenci hazır verilen eğitim, doğrulama ve test dosyalarının rollerini değiştirerek modeli iki veri setinde (Last.fm ve Reddit) çalıştırdı (ekrandan, 01:45:00):

| Rol sırası (eğitim - doğrulama - test) | 1. veri seti LogP | 1. veri seti Recall | 2. veri seti LogP | 2. veri seti Recall |
|---|---|---|---|---|
| train - valid - test | -6,3525 | 0,4884 | -3,3686 | 0,8201 |
| train - test - valid | -6,0569 | 0,5844 | -2,7882 | 0,8509 |
| valid - train - test | -6,3525 | 0,4884 | -3,3686 | 0,8201 |
| valid - test - train | -7,3248 | 0,4081 | -4,5022 | 0,6491 |
| test - train - valid | -6,0569 | 0,5844 | -2,7882 | 0,8509 |
| test - valid - train | -7,03248 | 0,4081 | -4,5022 | 0,6491 |

Tablodan görüldüğü gibi sonucu yalnız hangi dosyanın test olarak kullanıldığı belirliyor: üçüncü sıradaki dosya aynıysa, ilk iki dosyanın yerleri değişse de değerler aynı çıkıyor. Öğrenci, başka bir veriyle eğitildiğinde farklı sonuç beklediğini, bunun yöntemin yazarların lehine ayarlandığı izlenimini verdiğini söyledi.

> **Ders sonrası not:** Birinci veri setinde "valid - test - train" ve "test - valid - train" satırlarının recall değerleri aynı (0,4081), log olasılıkları ise -7,3248 ve -7,03248 olarak yazılmış; büyük olasılıkla ikisi de aynı değerdir ve slaytta yazım hatası vardır. Ekranda hangi tablonun Last.fm, hangisinin Reddit olduğu yazmıyor.

**Soru:** Eğitim, doğrulama ve test kümelerinin büyüklükleri ne kadardı? **Cevap:** Yaklaşık olarak eğitim %33, doğrulama %45-47, test %20.

Hoca doğrulama kümesinin eğitim kümesinden büyük olmasını ilginç bir bölme olarak değerlendirdi. Ayrıca bu veri setlerinin çok eski olduğunu, güncel ve daha zengin veri setlerine geçmek gerektiğini, öneri sistemlerinin popülerliği yüksek ve yapılacak çok şey olan bir konu olduğunu söyledi.

## 7. Sosyal Ulaşım İçin Büyük Veri

### 7.1 Sosyal sinyaller

Sosyal ulaşım için büyük veri, mevcut ulaşım sorunlarını çözmek ve yeni nesil akıllı ulaşım sistemlerini tasarlamak için kullanılabilir. Algılama, bilgi işlem ve ağ teknolojileri geliştikçe sosyal medya ve mobil cihazlar neredeyse gerçek zamanlı olarak büyük hacimli sosyal sinyaller üretir hâle geldi. Sürücülerin GPS koordinatlarından cep telefonu kayıtlarına, sosyal medyadaki mesajlardan beğenilen fotoğraflara kadar her şey sosyal sinyal kapsamına girer. Bu sinyaller mekânsal, zamansal ve duygusal bilgileri kaydederek sosyal ulaşım araştırmasının veri temelini oluşturur. Toplanan verinin hepsi işe yaramadığı için önce analiz edilip gereksiz veriler ayrılmalıdır.

Sosyal ulaşım verisinin analizi akıllı ulaşım sistemlerinin performansını iyileştirir, kullanıcı duygularını öğrenerek farklı kesimlerin davranışını modellemeyi sağlar; çevrim içi platformlardaki mesajlar doğal dil işleme ve veri madenciliğiyle analiz edilip ulaşım sorunları ilgili kurumlara aktarılabilir.

Analiz yaklaşımları üç kategoridir:

- **İstatistiksel analiz:** verilerin toplanması, analizi, yorumlanması ve açıklanmasından oluşan bütün.
- **Veri madenciliği:** büyük bir veri kümesinde örüntü keşfetmenin hesaplama süreci; sınıflandırma ve anormallik tespiti gibi yöntemler.
- **Görsel analitik:** etkileşimli görsel arayüzlerle desteklenen analitik akıl yürütme.

### 7.2 Trafik ve ulaşım analitiği

İnsan hareketliliği (örneğin evden işe gitmek) çalışmalarından insan hareketliliği modelleri ve başlangıç-varış matrisleri çıkarılabilir; bunlarla trafik akışı mevcut trafik atama yaklaşımlarıyla tahmin edilebilir. GPS verileri seyahat süresini tahmin etmek, trafik sıkışıklığını tespit etmek (harita uygulamalarında olduğu gibi) ve taksi paylaşım platformları kurmak için kullanılır.

Toplu taşıma kartları gerçek zamanlı ve büyük hacimli sosyal sinyaller üretir; bu sinyaller yolcuların mekânsal-zamansal bilgisini kaydeder ve toplu taşıma sistemlerini incelemek ve geliştirmek için kullanılır (ekrandan, 01:55:00). Yoğunluğa göre ek sefer konabilir ya da farklı ulaşım araçları tasarlanabilir. Bir çalışmada 2013'te bir günde 5 milyondan fazla yolcunun kart verisiyle yolcu akış dağılımları analiz edilmiş ve bazı yolcuları başka rotalara yönlendirerek metrodaki tıkanıklığı önleyen bir tıkanıklıktan kaçınma modeli geliştirilmiş. İnsanlar trafik kazası gibi olayları anında sosyal medyaya aktardığı için sosyal platformlar trafik bilgisi toplamak için yeni kanallar hâline gelmiştir; bir çalışmada çevrim içi sohbet mesajları doğal dil işleme ve veri madenciliğiyle analiz edilerek trafik sıkışıklıkları incelenmiş.

### 7.3 Kitle kaynak kullanımı ve web tabanlı etmenler

Kitle kaynak kullanımı (crowdsourcing), çevrim içi büyük topluluklar aracılığıyla bir grup insanın tek bir sorunu çözmek için bir araya gelmesidir; beyin fırtınasına benzetilebilir. Tek bir programın ya da tek bir insanın çözemeyeceği karmaşık ve maliyetli problemler için uygundur; ulaşım böyle bir alandır.

Etmen (agent), bir yazılım bütününde görev alan küçük bir yazılım parçası olarak tanımlanabilir ve ulaşım kontrolü ve yönetiminde yaygın kullanılır. Örnekler: sürüş sırasında telefonu daha güvenli kullanmak için araç içi telefon arayüzleri, öndeki araçların hareketini analiz edip olası kazada uyarı veren kameralı dikiz aynaları (telematik). ABS, ACC, ESP, şeritten ayrılma uyarısı ve engelden kaçınma gibi donanım ve yazılım sistemleri de sürücüyle paralel çalışan araç robotları olarak görülebilir. Sürüş sırasında sürücü ve araç durumunu izlemek ve ortamın güvenliğini değerlendirmek için daha fazla yazılım robotu geliştirmek gerekir; bunun için daha açık bir platforma, spesifik protokollere ve bu robotları kapsamlı biçimde doğrulayabilecek güvenilir testlere ihtiyaç vardır (ekrandan, 02:00:00).

### 7.4 Anahtar teknolojiler ve önerilen model

Akıllı ulaşım sistemlerinin anahtar teknolojileri: araçsal tasarsız ağlar, araçtan altyapıya (V2I) iletişim, trafik sinyal kontrolü, akıllı altyapı ve akıllı araçlar. Araçsal tasarsız ağda önceden kurulu bir altyapı yoktur; iletişim gerektiğinde çevredeki iletişim kanallarıyla o anda özel bir ağ oluşturulur.

Makale (2016) gelecek araştırma alanı olarak 2015 tarihli bir çalışmada önerilen akıllı araçların interneti ve paralel sürüş fikrini destekliyor: bir araç, V2I ve araçtan araca (V2V) iletişimle ulaşım bulut hizmetlerine erişerek sahip olmadığı yeni işlevler kazanır. ACP yaklaşımında A yapay sistemleri (karmaşık modeller kurmak için sanal sistemler), C hesaplamalı deneyleri (doğru analiz ve değerlendirme), P paralel yürütmeyi (yenilikçi karar verme) gösterir. Siber-fiziksel-sosyal sistem (CPSS) tabanlı paralel sürüş sistemi; akıllı araç, trafik yönetimi ve kontrol teknolojilerini siber, fiziksel ve sosyal alanlardaki bilgilerden yararlanarak bir araya getirir.

CPSS tabanlı sürüş sistemi modeli katmanlı bir yapıdır (ekrandan, 02:05:00):

```text
Ulaşımla ilgili CPSS (bulut)  <->  Sürücü etmeni, Trafik yöneticisi, Kişisel etmenler

Sürücü etmeni (Driver Agent):
  Yerel yol planlama, V2I arayüzü, hareket planlama,
  MDF ayrıştırıcı + yerel navigasyon, yerel sensörler,
  algılama modülü, araç kontrol modülü

Trafik yöneticisi (Traffic Manager):
  Yol ve hareket planlama
  Trafik ön işleme -> Trafik simülatörü -> Son işleme
  Simülatör çıktısı: ret nedeni ya da izin/kısıt (Grant, Restriction)

Kişisel etmen (Personal Agent, birden fazla):
  P2I arayüzü, navigasyon, trafik tercihleri,
  hedef, zaman ve maliyet beklentisi
```

Akış şöyledir: sürücü etmenleri ve kişisel etmenler, yolda yapacakları hareket için trafik yöneticisine önceden istekte bulunur. CPSS tabanlı ulaşım bulutunda daha önce toplanmış sosyal verilerle birlikte gerekli bilgiler trafik yöneticisine gönderilir. Trafik yöneticisi bu verileri trafik simülatörüne sokar ve "güvenli" ya da "güvenli değil" sonucunu alır. Sonuç olumluysa isteği kabul eder ve sürücü etmenine kılavuzluk eden bir dosya gönderir; bu dosya MDF ayrıştırıcıyla çözümlenip kullanılır. Olumsuzsa isteği reddeder ve simülatörden olumlu sonuç çıkıp aracın hareketine izin verilene kadar etmenler arasındaki iletişim sürer.

Öğrencinin verdiği örnek: otonom araçların en büyük sorunlarından biri karmaşık yollarda, birçok araçla bir araya geldiği alanlarda nasıl güvenli hareket edeceğine karar vermektir. Bu sistemde daha önce elde edilen sonuçların tutulduğu bir veri tabanı vardır; başka bir araç aynı koşullara girerse sonuç oradan çekilerek aracın sonraki hareketi planlanabilir. Sistem hâlâ tasarım aşamasındadır.

## 8. Araç Ağları İçin Makine Öğrenmesi

### 8.1 Otonom sistemler

Otonom sistemler kendi hedefleri doğrultusunda karar verebilen, buna uygun hareket edebilen, değişen ortam şartlarına uyum sağlayabilen ve diğer sistemlerle etkileşim kurabilen sistemlerdir.

Otomasyon ile otonomi arasındaki fark: bir otomasyon sistemi sınırlı bir çalışma kapsamında kesin tanımlanmış talimatları yerine getirir. Klasik kontrol döngüsü algılama, analiz ve hareket aşamalarına ayrılır; örneğin motor çok hızlı çalışınca kontrolör akımı azaltır. Otonom sistem bilinmeyen ve öngörülemeyen durumları da kapsayan bir seviye ekler: otonom araç bir engelle karşılaşınca tehlikeyi anlayıp hız ve yönü kendi belirler; insan kontrolü olmadan, önceden tanımlanmış stratejiler doğrultusunda tek başına karar alır.

Faydaları: verimlilik ve etkinliğin artması, hata ve risklerin azalması, maliyetin düşmesi, tehlikeli işlerde güvenli ortam, rutin işleri üstlenerek insanları stratejik alanlara yönlendirmesi ve hızlı tedarik. Tarihçe: ilk fikir 1925'te radyo kontrollü araçlarla ortaya çıkmış; ardından 2004'te DARPA Grand Challenge, 2009'da Google, 2013'te büyük otomobil üreticileri bu alanda ilk örnekleri vermiş.

### 8.2 Otonom araçlarda makine öğrenmesi

Otonom sistemler yazılım ve donanım olarak birçok makine öğrenmesi ve derin öğrenme algoritması ve sensör kullanan yapay zekâ sistemleri olarak tasarlanır. Derin öğrenme, bir veya daha fazla gizli katman içeren yapay sinir ağları ve benzeri algoritmaları kapsar. LiDAR, radar, kamera, GPS ve ultrasonik sensörlerden gelen veriler birlikte analiz edilerek daha az hatalı sistemler kurulabilir.

Makalede kullanılan modeller şu tabloda özetleniyor (ekrandan, 02:15:00):

| Kategori | Görev | Algoritmalar | Uygulama örnekleri |
|---|---|---|---|
| Denetimli öğrenme | Sınıflandırma | Sinir ağları, karar ağacı, SVM | Saldırı/arıza/anomali tespiti |
| Denetimli öğrenme | Regresyon | Lojistik regresyon, SVR, Gauss süreci regresyonu | Verim (throughput) tahmini, kanal parametresi regresyonu |
| Denetimsiz öğrenme | Kümeleme | k-means, spektral kümeleme | Tıkanıklık kontrolü, hiyerarşik yönlendirme |
| Denetimsiz öğrenme | Boyut indirgeme | Manifold öğrenme, LLE, ISOMAP | Veri birleştirme |
| Pekiştirmeli öğrenme | Politika öğrenme | Q-öğrenme | Kaynak yönetimi, yönlendirme |

Makale konulara çok genel değiniyor ve bir veri seti kullanmıyor; öğrenci trafik akışı tahmini için veri seti aradığını ama bulamadığını, bu yüzden uygulama yapamadığını söyledi.

### 8.3 Araç ağlarında veriye dayalı karar verme

- **Trafik akışı tahmini:** trafik akışı bilgisinin zamanında ve doğru çözümlenmesi akıllı ulaşım sisteminin hayati bir unsurudur; tıkanıklığın hafifletilmesi, yakıt tüketiminin azalması ve konum tabanlı hizmetler için temel oluşturur. Geleneksel yöntemlerle zor elde edilen yüksek doğruluk için makine öğrenmesi kullanılır, ama makalede hangi modelin ne doğrulukla kullanıldığı verilmemiş.
- **Yerel veri depolama:** yol durumu ve kamera bilgisi gibi veriler bölgeye özgüdür ve kullanıcı davranışına dayalı ayarlama için kullanılabilir; veriler ağdaki farklı birimlerde ya da uzak bulutta saklanabilir.
- **Ağ tıkanıklığı kontrolü:** kavşaklarda araç yoğunluğu arttığında iletişim ağındaki tıkanıklık, iletim verisi, mesaj boyutu, mesaj geçerliliği ve yol kenarı altyapısı bilgisi gibi öznitelikler üzerinde k-means kümelemeyle ele alınabilir.
- **Akıllı kaynak yönetimi:** genel yaklaşım bir optimizasyon problemi kurup en uygun çözümü bulmaktır; ama araç ağları sürekli değişen kanallar ve topolojiler nedeniyle dinamiktir. Pekiştirmeli öğrenme bilinmeyen çevreyle etkileşip değişime uyum sağladığı için etkili bir çözüm sunar.

Hoca, uygun veri bulunamazsa yazarlardan e-postayla veri istenebileceğini hatırlattı; öğrenci makalenin 2018 tarihli olduğunu ve makalenin kendisinde böyle bir uygulama bulunmadığını, kaynakçadaki çalışmaların 2013 verisi kullandığını söyledi.

## 9. Kısa Sohbet Mesajlarında Duygu Analizi

### 9.1 Problem ve zorluklar

Çalışma, kısa sohbet mesajlarındaki duyguları anlamayı amaçlıyor. Yazılı metinden duygu çıkarılıyor; konuşmanın duyguları eşleşmediğinde ya da kötüye gittiğinde platform yeni bir konu öneriyor. Sohbetler resmî ve gayriresmî olmak üzere ikiye ayrılır; çalışma yalnız gayriresmî sohbetleri ele alıyor. Gayriresmî sohbetlerin analizi zordur: yapısal olarak düzgün değildir, kısadır, konuşma dilini yansıtır ve kelimelerin anlamı normal anlamından farklı olabilir; bu yüzden standart dille eğitilmiş modellerle uyuşmayabilir.

Çalışmanın dört odak noktası: bir kelime için farklı duygu olasılıklarını vermek; her mesaj için bir duygu dağılımı oluşturmak (bir mesaj birden fazla duygu taşıyabilir); bir kümeleme prosedürü kurmak; bütün sohbetin genel duygusunu çıkarmak.

### 9.2 Arka plan: metinden duygu tanıma

Metinden duygu tanıma iki ana grupta incelenir (ekrandan, 02:25:00):

- **Dil işleme tabanlı yöntemler:** kelime tabanlı modeller her kelimenin kutupluluk (polarity) değerini hesaplar ve toplam skora göre sınıflandırır; anlam tabanlı modeller SentiWordNet ve SenticNet gibi kaynaklarla duyguyu anlamsal olarak çıkarır.
- **Makine öğrenmesi tabanlı yöntemler:** öznitelik seçimi (metin ön işleme, belirteçleme, sözcük türü etiketleme, öznitelik çıkarma) ve model oluşturma. En yüksek doğruluğu Naive Bayes ve SVM vermiş; bu modeller etiketsiz kelimeleri etiketlemek için kullanılmış.

Duygular valence (olumluluk) ve arousal (yoğunluk) eksenlerinden oluşan iki boyutlu bir uzayda modellenir; örneğin "disappointed" orta yoğunlukta olumsuz bir duygudur.

### 9.3 Duygu sözlüğünün kurulması

Sistem çerçevesi iki katmanlıdır: arka plan işleme katmanı ve ön yüz. Duygu sözlüğü bir mesajlaşma platformunun verisiyle kuruluyor; bu platformda mesajlar genellikle emojilerle gönderiliyor. Önce 114 emoji insanlara oylatılıp valence-arousal uzayına yerleştirilmiş. Sonra cümleler kelimelere ayrılmış (örneğin "Today's a very sunny day" dört kelimeye bölünür) ve kelimelerle emojiler arasındaki ilişki noktasal karşılıklı bilgiyle (PMI) ölçülmüş (ekrandan, 02:30:00):

$$PMI(\text{word}, \text{tag}) = \log_2 \frac{p(\text{word}, \text{tag})}{p(\text{word}) \cdot p(\text{tag})}$$

Burada "word" ölçülen kelime, "tag" ölçülen emojidir; $p(\text{word})$ kelimenin toplanan cümlelerde görülme olasılığı, $p(\text{tag})$ emojinin bu cümlelerde görülme olasılığı, $p(\text{word}, \text{tag})$ kelime ile emojinin aynı cümlede birlikte görülme olasılığıdır.

Örnekte "sunny" kelimesi bütün cümlelerde 7281 kez, hafif gülümseyen emoji bir milyonu aşkın kez, ikisi birlikte 997 kez geçmiş.

<!-- BELİRSİZ: örnekteki PMI değeri altyazıda "1784" diye geçiyor; toplam cümle sayısı verilmediği için doğrulanamadı, slayt karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** PMI, iki olayın birlikte görülme olasılığının, bağımsız olsalardı beklenecek olasılığa oranının logaritmasıdır. Değer pozitifse kelime ile emoji beklenenden sık birlikte görülür, sıfırsa bağımsızdır, negatifse birbirinden kaçınır. Bölüm 3'teki karşılıklı bilgi, PMI'ın bütün değer çiftleri üzerindeki olasılık ağırlıklı ortalamasıdır.

Böylece her kelimenin valence-arousal uzayında nereye düştüğü bulunur. Analiz 3 milyondan fazla sohbet mesajı için yapıldığından hızlandırma gerekmiş: çok kullanılan kelimeler ve emojiler önceden hesaplanmış, Sphinx adlı tam metin arama motoru kullanılmış.

### 9.4 Duygu dağılımı ve kümeleme

Bir mesajın duygu noktaları kümelenir. Küme sayısını belirlemek için küme içi kareler toplamı (within-cluster sum of squares) yöntemi kullanılmış: küme sayısı arttıkça kümelerin iç dağılımı hesaplanır ve iyileşme bir eşiğin altına inince durulur. Örnek olarak "Explain clearly, are you calling me" cümlesi olumsuz bir cümle olarak değerlendirilmiş ve en uygun küme sayısı 4 bulunmuş; 4 kümeden sonra fazla bir fark çıkmıyor. Bu cümlenin duygusu genel olarak yoğun ve olumsuz yöne gitmiş.

### 9.5 Bağlam ve duygu takibi

Konuşmanın gidişatı da hesaba katılmış. Her mesaj geldiğinde valence-arousal uzayına bir nokta konur ve böylece zamanla değişen bir duygu yörüngesi elde edilir. Bu yörünge valence-zaman ve arousal-zaman olmak üzere iki ayrı diziye bölünür (ekrandan, 02:35:00). Bağlamın duyguya etkisi için bir formül kurulmuş: şu anki duygu durumu, önceki duygu durumlarının ağırlıklı toplamından elde ediliyor. Zaman geçtikçe konuşmanın başındaki bir duygunun sonraki duygular üzerindeki etkisi azalıyor.

<!-- BELİRSİZ: duygu durumu güncelleme formülü 02:33-02:34 arasında anlatıldı; altyazıda net değil, slayt karesi yok. -->

İki kişinin (sohbeti başlatan ve partneri) duygu dizileri arasındaki öklid uzaklığından zaman içindeki duygu benzerliği hesaplanır. Benzerlik azaldığında kişiler farklı duygularla, arttığında aynı duygularla konuşuyor demektir. Araştırmacılar bu bilgiyi sohbetin konusunu değiştirmeyi önermek için kullanmış.

### 9.6 Deneyler ve sonuçlar

İlk deneyde katılımcılara önceden tanımlı sekiz rol oynatılmış; hazır metni yazıp duygularını oylamaları istenmiş. Belirleme katsayısı ($R^2$) valence için yüksek, arousal için çok düşük çıkmış: algoritma valence'ı doğru tahmin ediyor ama arousal'ı edemiyor.

<!-- BELİRSİZ: arousal için R kare değeri altyazıda "yüzde üç" ve "yüzde üç nokta sekiz" diye geçiyor; tam değer okunamadı. -->

Yazarlar bunun nedeni olarak katılımcılardan toplanan arousal değerlerinin çok kişisel olabileceğini ve ortak değerlendirilemeyeceğini düşünmüş. Bağlamın hesaba katıldığı ve katılmadığı durumlar karşılaştırıldığında bağlam katıldığında duygular daha iyi tahmin edilmiş.

İkinci değerlendirmede çevrim içi kullanıcılar davet edilip yalnız mesajlaşmaları istenmiş; toplam 1274 mesaj toplanmış. Kişiler kendi duygularını etiketlemiş; duygu durumu analizinin ortalama skoru 4,43, duygu benzerliğinin 4,12 çıkmış, yani sistem büyük oranda doğru etiketlemiş.

Sonuç olarak hesaplamalı bir yaklaşımla yüksek doğrulukta duygu analizi yapılabiliyor. Kullanıcı eşleştirme sorunu bir ikilem olarak kalıyor: kullanıcılar doğru eşleştirilmezse duygular doğru çıkarılamayabiliyor. Arousal'daki düşüklüğün korelasyonun yanlış hesaplanmasından kaynaklandığı ve sonuçları etkilediği düşünülmüş. İleride kelime ve duygu sözlüklerinin yeni popüler kelimelerle genişletilmesi önerilmiş.

Öğrenci uygun bir veri seti bulamadığı için çalışmayı uygulayamadı; emojileri insanlara valence-arousal uzayında oylatarak kendi grup sohbeti verisinde benzer bir deneme yapmayı düşündüğünü söyledi.

> **Hocanın vurgusu:** Veri hazırlama bu tür işlerin en zahmetli ve en çok zaman alan kısmıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00): Öznitelikler birbirinden bağımsız değilken $P(a_1, a_2, \dots, a_m \mid c)$ koşullu bileşik olasılığını $P(a_i \mid c)$, $i = 1, \dots, m$ bireysel koşullu olasılıklarının çarpımı biçiminde, $P(a_1, \dots, a_m \mid c) \approx \prod_i P(a_i \mid c)^{W_i}$ olarak yazabilmek için $W_1, W_2, \dots, W_m$ ağırlıkları ne olmalıdır?

> **Çözüm (derste verilen):** CFW'de her ağırlık, öznitelik-sınıf korelasyonu (karşılıklı alaka) ile ortalama öznitelik-öznitelik korelasyonu (ortalama karşılıklı artıklık) arasındaki farkın sigmoid dönüşümüdür: $W_i = 1/(1 + e^{-D_i})$. Sınıfla yüksek, diğer özniteliklerle düşük ilişkili özniteliklerin $D_i$'si büyük olduğu için ağırlıkları 1'e yaklaşır.

**Soru 2** (derste sözlü, 00:57:10): EEG-Parkinson çalışmasında CNN'in girdi katmanındaki 256 × 14 boyutu neyi gösterir; kayıt parçası kaç saniyeliktir?

> **Çözüm (derste verilen kısım):** 14, elektrot (kanal) sayısıdır; 256, filtrelenmiş işaretin her kanaldaki örnek sayısıdır.
>
> **Çözüm (derste verilmedi):** Örnekleme frekansı 128 Hz olduğundan bir parçanın süresi büyük olasılıkla $256 / 128 = 2$ saniyedir.

**Soru 3** (derste sözlü, 01:17:27): Kalp hastalığı çalışmasında pozitif sınıf, kalp hastalığı var demek midir?

> **Çözüm (derste verilen):** Hayır. Çalışmada pozitif sınıf kalp hastalığı olmayan sınıftır, hastalığı olanlar negatif sınıftır. Bu yüzden gerçek pozitif sayısı "hastalık yok" sınıfının doğru tahminini, özgüllük ise hastalığı olanları yakalama başarısını gösterir.

**Soru 4** (ekrandan, 00:45:00): 36 veri setinde CFW'nin Naive Bayes'e karşı kazanma/beraberlik/kayıp değeri 12/24/0, ortalama doğrulukları 84,41 ve 83,31'dir. Bu iki bilgiden ne sonuç çıkar?

> **Çözüm (derste verilen):** CFW ortalamada NB'den yaklaşık 1,1 puan daha iyidir; 12 veri setinde anlamlı olarak kazanmış, 24'ünde berabere kalmış, hiçbirinde kaybetmemiştir ($12 + 24 + 0 = 36$). Hoca, ortalamanın yanında bu tür bir kazanma/kayıp istatistiğinin verilmesinin değerlendirmeyi güçlendirdiğini vurguladı.

**Soru 5** (derste sözlü, 01:46:42): Öneri sistemi denemesinde eğitim, doğrulama ve test kümelerinin büyüklükleri ne kadardı?

> **Çözüm (derste verilen):** Yaklaşık eğitim %33, doğrulama %45-47, test %20. Hoca doğrulama kümesinin eğitim kümesinden büyük olmasını alışılmadık bir bölme olarak değerlendirdi.

## Dersin Toparlaması

Bu son proje oturumunda sunumlar dönem boyunca görülen konuları gerçek makaleler üzerinden tekrar etti. Öznitelik seçimi tarafında RSFS, rastgele alt kümelerle kNN performansından özniteliklerin ilgi düzeyini çıkaran bir yöntem olarak anlatıldı; öznitelik ağırlıklandırma tarafında CFW-NB, Naive Bayes'in bağımsızlık varsayımını sınıfla ilişkili ama birbiriyle ilişkisiz özniteliklere büyük ağırlık vererek yumuşattı. Sınıflandırma yöntemlerinin karşılaştırılmasında karışıklık matrisi, duyarlılık, özgüllük, F1 ve ROC eğrisi gibi değerlendirme ölçütleri ve pozitif sınıfın seçiminin önemi öne çıktı. Derin öğrenme EEG sinyallerinde, kümeleme ve PMI duygu analizinde, matris ayrıştırma öneri sistemlerinde, denetimli, denetimsiz ve pekiştirmeli öğrenme araç ağlarında kullanıldı.

Hocanın sunumlar boyunca tekrarladığı ortak ders, bir makalenin sonuçlarını sorgulamak ve mümkünse kendi uygulamasıyla doğrulamaktır: veri açık mı, karşılaştırılan yöntemlerin kodu verilmiş mi, veri nasıl bölünmüş, yalnız ortalama mı verilmiş yoksa kazanma/kayıp istatistiği de var mı. Dönemin sonunda hoca ayrıca birliktelik kurallarında Apriori'nin bir iterasyondan diğerine geçerken aday üretme ve budama (pruning) adımlarının, dengesiz veri dağılımının ve model başarısının ölçülmesinin önemli konular olduğunu hatırlattı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
