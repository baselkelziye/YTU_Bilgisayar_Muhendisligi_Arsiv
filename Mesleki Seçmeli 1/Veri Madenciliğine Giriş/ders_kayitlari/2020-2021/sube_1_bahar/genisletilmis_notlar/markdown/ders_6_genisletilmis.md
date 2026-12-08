# Ders 6 Genişletilmiş Notu: Naive Bayes, K-En Yakın Komşu ve Dengesiz Veri Problemi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Koşullu Olasılık ve Bayes Teoremi
- 3. Bayes Teoreminin Sınıflamada Kullanılması
- 4. Naive Bayes Sınıflayıcı ve Bağımsızlık Varsayımı
- 5. Olasılıkların Veriden Kestirilmesi
- 6. Kredi Örneğinin Tam Çözümü
- 7. Tahtada Örnek: Araç Çalınma Riski ve Laplace Düzeltmesi
- 8. Slayttaki Sıfır Olasılık Örneği
- 9. Memeli Sınıflama Örneği
- 10. Öz Nitelik Ağırlıklandırma Sorusu
- 11. K-En Yakın Komşu Sınıflayıcı
- 12. KNN'de k Seçimi, Ölçekleme ve Verimlilik
- 13. Dengesiz Sınıf Problemi ve Değerlendirme Ölçüleri
- 14. ROC Eğrisi
- Örnek Sorular

## 1. Dersin Planı

Önceki derste karar ağaçlarıyla sınıflama öğrenilmişti. Bu derste ikinci sınıflayıcı olarak Naive Bayes sınıflayıcı, ardından üçüncü ve çok basit bir sınıflayıcı olarak k-en yakın komşu (k-nearest neighbor, KNN) yöntemi anlatıldı. Dersin son bölümünde sınıflardan birinin örnek sayısının diğerinden çok fazla olduğu dengesiz veri (imbalanced data) durumunda sınıflayıcıların nasıl değerlendirileceği ele alındı. Anlatım ders kitabının yayınevinin paylaştığı slaytlar ve çevrim içi bir beyaz tahta üzerinden yapıldı.

## 2. Koşullu Olasılık ve Bayes Teoremi

### 2.1 Koşullu olasılık

Verilen bir $X$ için $Y$'nin olma olasılığı, birleşik olasılığın $X$'in olasılığına oranıdır:

$$P(Y \mid X) = \frac{P(X, Y)}{P(X)}$$

Aynı şekilde, $Y$ verildiğinde $X$'in olma olasılığı $P(X \mid Y) = \dfrac{P(X, Y)}{P(Y)}$ biçiminde yazılır.

### 2.2 Bayes teoremi

Bayes teoremi bu iki ifadeyi birleştirir ve bize kolaylık sağlar: $X$ verildiğinde $Y$'nin olasılığı, $Y$'nin olasılığı çarpı $Y$ verildiğinde $X$'in olasılığı bölü $X$'in olasılığıdır.

$$P(Y \mid X) = \frac{P(X \mid Y)\,P(Y)}{P(X)}$$

Bayes sınıflayıcı (Bayes classifier) doğrudan bu teoreme dayanır.

### 2.3 Menenjit örneği

Slayttaki örnek şudur (ekrandan, 00:15:00):

- Bir doktor, menenjitin vakaların %50'sinde ense sertliğine (stiff neck) yol açtığını biliyor: $P(S \mid M) = 0.5$.
- Herhangi bir hastanın menenjit olma önsel olasılığı (prior) $P(M) = 1/50000$.
- Herhangi bir hastada ense sertliği görülme olasılığı $P(S) = 1/20$.

Soru: Ense sertliği olan bir hastanın menenjit olma olasılığı nedir?

$$P(M \mid S) = \frac{P(S \mid M)\,P(M)}{P(S)} = \frac{0.5 \times 1/50000}{1/20} = 0.0002$$

Yorum: Herhangi bir kişinin menenjit olma olasılığı 50 binde 1 iken, ense sertliği olan bir kişide bu olasılık 10 binde 2'ye çıkar. Belirti hastalıkla ilişkili olduğu için olasılık artmıştır. (Hoca "stiff neck" için önce "boyun tutulması" demişti; bir öğrenci Türkçe tıbbi karşılığının "ense sertliği" olduğunu belirtti.)

## 3. Bayes Teoreminin Sınıflamada Kullanılması

Elimizdeki veri setinde öz nitelikler ve bir sınıf etiketi (class label) vardır. $d$ boyutlu bir veri setinde öz nitelikler $X_1, X_2, \dots, X_d$'dir. Bize bir test örneği (test sample) verilir: bu kaydın bütün öz niteliklerinin değerlerini biliriz, ama sınıf etiketini bilmeyiz. Amaç, bu örneğin hangi sınıfa ait olduğunu bulmaktır. Koşullu olasılık diliyle aranan şey $P(Y \mid X_1, X_2, \dots, X_d)$'dir.

Bayes yaklaşımında diğer sınıflayıcılardan farklı bir nokta vardır: karar ağacında bütün eğitim verisi kullanılarak bir model kurulur ve test örnekleri bu modelden geçirilir. Naive Bayes'te ise her test örneği için hesap yeniden yapılır; çıktı örnek tabanlıdır.

### 3.1 Kredi veri seti

Derste kullanılan eğitim verisi 10 kayıttan oluşur (ekrandan, 00:35:00):

| Tid | Refund | Marital Status | Taxable Income | Evade |
|---|---|---|---|---|
| 1 | Yes | Single | 125K | No |
| 2 | No | Married | 100K | No |
| 3 | No | Single | 70K | No |
| 4 | Yes | Married | 120K | No |
| 5 | No | Divorced | 95K | Yes |
| 6 | No | Married | 60K | No |
| 7 | Yes | Divorced | 220K | No |
| 8 | No | Single | 85K | Yes |
| 9 | No | Married | 75K | No |
| 10 | No | Single | 90K | Yes |

Üç öz nitelik ve bir sınıf etiketi vardır. Veri kredi çeken müşterilere aittir. Marital Status medeni durumu (evli, bekar, boşanmış), Taxable Income vergilendirilebilir yıllık geliri gösterir. Evade sınıf etiketidir: No, müşterinin krediyi sonuna kadar ödeyeceğini; Yes, işi yarı yolda bırakacağını gösterir. Refund sütununu hoca ödemelerde düzensizlik olup olmadığı biçiminde yorumladı ve bu sütunun anlamının kendisinin de kafasını karıştırdığını söyledi. <!-- BELİRSİZ: Refund sütununun anlamı derste net açıklanmadı; slaytta yalnız Yes/No değerleri var. -->

Test kaydı: $X = (\text{Refund} = \text{No}, \text{Divorced}, \text{Income} = 120K)$.

### 3.2 İki koşullu olasılık

İki sınıf olduğu için iki koşullu olasılık hesaplanır ve karşılaştırılır:

$$P(\text{Yes} \mid X) = \frac{P(X \mid \text{Yes})\,P(\text{Yes})}{P(X)}, \qquad P(\text{No} \mid X) = \frac{P(X \mid \text{No})\,P(\text{No})}{P(X)}$$

Hangisi büyükse çıktı etiketi o olur.

**Soru:** İki seçenek olduğuna göre birinin olasılığı diğerinin bir eksiği olmaz mı? **Cevap:** Doğru, ama Naive Bayes'te bazı işlemleri atlayacağız ve hepsini yapmayacağız; bu yüzden ikisini ayrı ayrı hesaplıyoruz (atlanan işlem, aşağıda anlatılan payda hesabıdır).

Asıl soru, kesrin payındaki $P(X \mid Y)$ olasılığının nasıl hesaplanacağıdır. Hoca slaytta $X$'in boyutu için $n$ yazıldığını, bunun $d$ olması gerektiğini de belirtti.

## 4. Naive Bayes Sınıflayıcı ve Bağımsızlık Varsayımı

### 4.1 Koşullu bağımsızlık

Naive Bayes'te sınıf verildiğinde öz niteliklerin birbirinden bağımsız olduğu varsayılır ("assume independence among attributes $X_i$ when class is given"). Bu varsayımla ortak koşullu olasılık tek tek olasılıkların çarpımına dönüşür (ekrandan, 00:30:00):

$$P(X_1, X_2, \dots, X_d \mid Y_j) = P(X_1 \mid Y_j)\,P(X_2 \mid Y_j) \cdots P(X_d \mid Y_j)$$

Artık her $X_i$ ve $Y_j$ birleşimi için $P(X_i \mid Y_j)$ eğitim verisinden kestirilebilir. Yeni bir nokta, $P(Y_j)\prod_i P(X_i \mid Y_j)$ en büyük olan $Y_j$ sınıfına atanır. Verinin böyle bir özelliğe sahip olduğu varsayılır; yöntemin "naive" (saf) adı da bu varsayımdan gelir.

Slaytta koşullu bağımsızlık için kol uzunluğu ve okuma becerisi örneği vardı: bu iki öz nitelik yaş verildiğinde koşullu bağımsızdır. Hoca bu kısmın istatistik konusu olduğunu söyleyerek ayrıntısına girmedi.

> **Ek bilgi (derste anlatılmadı):** Kol uzunluğu ile okuma becerisi çocuklarda birlikte artar, çünkü ikisi de yaşla ilişkilidir. Yaş sabit tutulduğunda aralarındaki ilişki kaybolur. "Koşullu bağımsız" ifadesi bu durumu anlatır.

### 4.2 Test örneğine uygulanması

Kredi örneğinde çarpım şöyle yazılır (ekrandan, 00:35:00):

$$P(X \mid \text{Yes}) = P(\text{Refund}=\text{No} \mid \text{Yes}) \times P(\text{Divorced} \mid \text{Yes}) \times P(\text{Income}=120K \mid \text{Yes})$$

$$P(X \mid \text{No}) = P(\text{Refund}=\text{No} \mid \text{No}) \times P(\text{Divorced} \mid \text{No}) \times P(\text{Income}=120K \mid \text{No})$$

Hoca tahtada sınıf olasılıklarından başladı: veri setinde 10 kayıt vardır, 3'ü Yes (Tid 5, 8, 10), 7'si No'dur. Buna göre $P(\text{Evade}=\text{Yes}) = 3/10$, $P(\text{Evade}=\text{No}) = 7/10$.

Ardından sayarak koşullu olasılıklar bulundu:

- Yes sınıfındaki 3 kaydın 3'ünde de Refund = No'dur: $P(\text{Refund}=\text{No} \mid \text{Yes}) = 3/3 = 1$.
- Yes sınıfındaki 3 kaydın 1'i Divorced'dır: $P(\text{Divorced} \mid \text{Yes}) = 1/3$.
- No sınıfındaki 7 kaydın 4'ünde Refund = No'dur: $P(\text{Refund}=\text{No} \mid \text{No}) = 4/7$.
- No sınıfındaki 7 kaydın 1'i Divorced'dır: $P(\text{Divorced} \mid \text{No}) = 1/7$.

Gelir sayısal bir öz nitelik olduğu için sayılarak bulunmaz; ayrıca ele alındı.

## 5. Olasılıkların Veriden Kestirilmesi

### 5.1 Kategorik öz nitelikler

Kategorik öz nitelik için olasılık sınıf içi sayma ile bulunur: $Y_k$ sınıfında $X_i$ değerini taşıyan örneklerin sayısı, $Y_k$ sınıfındaki toplam örnek sayısına bölünür. Örneğin No sınıfındaki 7 kaydın 4'ü evlidir, bu yüzden $P(\text{Status}=\text{Married} \mid \text{No}) = 4/7$'dir.

Hoca 10 kayıtlık bir veriden bu istatistikleri çıkarmanın çok anlamlı görünmeyebileceğini, ama çok daha büyük veri setlerinde yapıyı modellemek için bu olasılıkların son derece iyi bir gösterge olduğunu söyledi.

### 5.2 Sürekli öz nitelikler

Vergilendirilebilir gelir sürekli (continuous) bir değişkendir. Örneğin "No sınıfında gelirin 120 bin olma olasılığı" nasıl bulunur? İki yol vardır (ekrandan, 00:45:00):

- **Ayrıklaştırma (discretization):** Değer aralığı bölmelere ayrılır, örneğin 40 bine kadar, 40–80 bin arası, 80–120 bin arası gibi. Sürekli değer, aralığı temsil eden bir değerle (ör. düşük, orta, yüksek gelir) değiştirilir. Öz nitelik sürekliden sıralı (ordinal) hale gelir ve kategorik gibi işlenir.
- **Olasılık yoğunluğu kestirimi (probability density estimation):** Doğadaki pek çok olayı modellemek için normal (Gauss) dağılım kullanılır. Öz niteliğin normal dağıldığı varsayılır ve dağılımın parametreleri (ortalama ve standart sapma) veriden kestirilir. Dağılım bilinince koşullu olasılık $P(X_i \mid Y)$ formülden hesaplanır.

Hoca tahtaya çan eğrisini çizip Gauss dağılımının formülünü yazdı: ortalaması $m$, standart sapması $\sigma$ olan dağılım için

$$g(x) = \frac{1}{\sqrt{2\pi}\,\sigma}\, e^{-\frac{(x - m)^2}{2\sigma^2}}$$

$\sigma$ kökün dışında yazılmıştır; içine alınırsa $\sqrt{2\pi\sigma^2}$ olur.

Dağılım formülü bilindikten sonra herhangi bir $x$ değeri formülde yerine konarak bir olabilirlik (likelihood) değeri bulunur. Önemli nokta, dağılımın sınıf bazında kurulmasıdır: Evade = No olan grup için ayrı, Yes olan grup için ayrı bir dağılım oluşturulur. Slayttaki formül (ekrandan, 00:50:00):

$$P(X_i \mid Y_j) = \frac{1}{\sqrt{2\pi\sigma_{ij}^2}}\, e^{-\frac{(X_i - \mu_{ij})^2}{2\sigma_{ij}^2}}$$

Burada $\mu_{ij}$ ve $\sigma_{ij}^2$, $j$ sınıfındaki $i$. öz niteliğin ortalaması ve varyansıdır; her $(X_i, Y_j)$ çifti için bir dağılım vardır. Hoca üsteki eksi işaretine dikkat çekti.

### 5.3 No sınıfı için gelir olasılığı

No sınıfındaki 7 kaydın gelirleri 125, 100, 70, 120, 60, 220 ve 75 bindir. Bu değerlerden:

- Örneklem ortalaması: $\mu = 110$
- Örneklem varyansı: $\sigma^2 = 2975$, yani $\sigma \approx 54.54$

Test değeri 120 formülde yerine konur (ekrandan, 00:50:00):

$$P(\text{Income}=120 \mid \text{No}) = \frac{1}{\sqrt{2\pi}\,(54.54)}\, e^{-\frac{(120-110)^2}{2(2975)}} = 0.0072$$

Aynı işlem Yes sınıfı için de yapılır. Yes sınıfında gelirler 95, 85 ve 90 bindir; ortalama 90, varyans 25'tir (ekrandan, 00:55:00). Buradan $P(\text{Income}=120 \mid \text{Yes}) = 1.2 \times 10^{-9}$ bulunur. 120, Yes sınıfının ortalamasından 6 standart sapma uzakta olduğu için değer çok küçüktür (ara adım eklendi).

**Soru:** Gelir için Gauss yaklaşımı kullandık; 10 örnekte biri 120K, biri 125K gibi yakın değerler olduğu halde bulunan değer çok küçük. Daha gerçekçi bir sonuç için çok daha fazla örnek mi gerekir? **Cevap:** Örnek sayısı kesinlikle çok belirleyicidir ve bu örnekte çok az örnek var. Olasılık gerçekten küçük çıkar, ama aynı durum iki sınıf için de geçerlidir: her iki tarafta da Gauss dağılımından olabilirlik değeri kullanıldığı için karşılaştırma yine anlamlıdır. Hoca "likelihood probability" kavramı hakkında ek okuma yapılmasını önerdi.

## 6. Kredi Örneğinin Tam Çözümü

### 6.1 Bütün koşullu olasılıklar

Slaytta alıştırma olsun diye test örneğinde gerekmeyen olasılıklar da hesaplanmıştı (ekrandan, 00:55:00):

| Olasılık | Değer |
|---|---|
| $P(\text{Refund}=\text{Yes} \mid \text{No})$ | 3/7 |
| $P(\text{Refund}=\text{No} \mid \text{No})$ | 4/7 |
| $P(\text{Refund}=\text{Yes} \mid \text{Yes})$ | 0 |
| $P(\text{Refund}=\text{No} \mid \text{Yes})$ | 1 |
| $P(\text{Status}=\text{Single} \mid \text{No})$ | 2/7 |
| $P(\text{Status}=\text{Divorced} \mid \text{No})$ | 1/7 |
| $P(\text{Status}=\text{Married} \mid \text{No})$ | 4/7 |
| $P(\text{Status}=\text{Single} \mid \text{Yes})$ | 2/3 |
| $P(\text{Status}=\text{Divorced} \mid \text{Yes})$ | 1/3 |
| $P(\text{Status}=\text{Married} \mid \text{Yes})$ | 0 |

Gelir için: No sınıfında ortalama 110, varyans 2975; Yes sınıfında ortalama 90, varyans 25.

Test örneği için yalnız Refund = No, Divorced ve Income = 120K satırları gerekir.

### 6.2 Paydanın atlanması

Tahtada iki olasılık yan yana yazıldı ve karşılaştırıldı (ekrandan, 01:00:00):

$$P(\text{Yes} \mid X) = \frac{P(X \mid \text{Yes})\,P(\text{Yes})}{P(X)} \quad \text{ile} \quad P(\text{No} \mid X) = \frac{P(X \mid \text{No})\,P(\text{No})}{P(X)}$$

İki kesrin paydasında da aynı $P(X)$ vardır. Bu değer karşılaştırmanın sonucunu değiştirmeyeceği için hesaplanmaz; daha az işlem yapmak için yalnız paydaki çarpımlar hesaplanır ve karşılaştırılır.

> **Hocanın vurgusu:** Bu şekilde bulunan değerler sınıfın olma olasılığı değildir. Payda hesaplanmadığı için bunlar yalnız karşılaştırma için kullanılır.

### 6.3 Çarpımlar ve karar

Slayttaki sonuç (ekrandan, 00:55:00):

$$P(X \mid \text{No}) = \frac{4}{7} \times \frac{1}{7} \times 0.0072 = 0.0006$$

$$P(X \mid \text{Yes}) = 1 \times \frac{1}{3} \times 1.2 \times 10^{-9} = 4 \times 10^{-10}$$

$P(X \mid \text{No})P(\text{No}) > P(X \mid \text{Yes})P(\text{Yes})$ olduğundan $P(\text{No} \mid X) > P(\text{Yes} \mid X)$'tir ve karar **Class = No**'dur. Sınıf olasılıklarıyla çarpıldığında da ($0.0006 \times 0.7 \approx 4.1\times10^{-4}$ ile $4\times10^{-10} \times 0.3 = 1.2\times10^{-10}$) No çok daha büyüktür (ara adım eklendi; python ile doğrulandı).

> **Ders sonrası not:** Hoca tahtada Yes sınıfının çarpımını yazarken gelir olasılığı için de 0.0072 dedi. 0.0072 No sınıfının değeridir; slayttaki ve hesaplanan Yes sınıfı değeri $1.2 \times 10^{-9}$'dur.

## 7. Tahtada Örnek: Araç Çalınma Riski ve Laplace Düzeltmesi

Aradan sonra hoca beyaz tahtada çok basit bir örnek çözdü. Örnekte iki sorun birden vardı: biri sayısal bir öz nitelik, diğerini öğrencilerin bulması istendi.

### 7.1 Veri ve test örneği

Veri (ekrandan, 01:20:00): araçların yaşı (Age), araç türü (Car Type) ve çalınma riski (Risk; L düşük, H yüksek). İki girdi değişkeni ve bir çıktı değişkeni vardır.

| Age | Car Type | Risk |
|---|---|---|
| 25 | sports | L |
| 20 | vintage | H |
| 25 | sports | L |
| 45 | SUV | H |
| 20 | sports | H |
| 25 | SUV | H |

Test örneği: $X = (\text{age} = 23, \text{car type} = \text{truck})$. Sınıf nedir?

**Soru (hoca sordu):** Bu test örneğinde bir sorun görüyor musunuz? **Cevap (bir öğrenci):** Verilen araç türlerinde truck yok. Hoca ikinci sorunun bu olduğunu doğruladı: eğitim verisinde hiç kamyon olmamasına rağmen test örneğinde bu tür vardır.

### 7.2 Sayısal öz nitelik: yaş

Yaşlar sınıflara göre gruplandı:

- Low sınıfı: 25, 25. Ortalama $\mu_L = 25$, standart sapma $\sigma_L = 0$.
- High sınıfı: 20, 45, 20, 25. Ortalama $\mu_H = 27.5$, standart sapma $\sigma_H \approx 10.31$.

<!-- BELİRSİZ: High sınıfı standart sapması altyazıda bozuk ("onlattı 31"); 10.31 değeri, 4'e bölünen (popülasyon) standart sapmayla tutarlıdır ve python ile doğrulandı. -->

Low sınıfında iki örnek de aynı değerdedir, bu yüzden standart sapma sıfırdır. Hoca bunun gerçek hayatta karşılaşılacak bir durum olmadığını, örneğin çok küçük olmasından kaynaklandığını söyledi. Bu durumda $P(\text{age}=23 \mid L)$ sıfır alındı. High sınıfı için parametreler Gauss formülünde yerine konunca $P(\text{age}=23 \mid H) \approx 0.035$ bulundu.

> **Ek bilgi (derste anlatılmadı):** Standart sapma sıfır olunca Gauss formülündeki $\sigma$ paydada kaldığı için formül tanımsız olur. Pratikte bu durumda varyansa çok küçük bir değer eklenir. Derste olasılık doğrudan sıfır kabul edildi.

### 7.3 Kategorik öz nitelik: araç türü ve Laplace düzeltmesi

Tahtada sınıflara göre araç türü sayıları çıkarıldı; sayılar öğrencilere soruldu (ekrandan, 01:25:00):

| Araç türü | High (sayı) | Low (sayı) |
|---|---|---|
| sports | 1 | 2 |
| vintage | 1 | 0 |
| SUV | 2 | 0 |
| truck | 0 | 0 |

Truck hiç olmadığı için $P(\text{truck} \mid H) = 0$ olur ve çarpımın tamamı sıfıra iner. **Laplace düzeltmesi (Laplace adjustment)** bu soruna çok basit bir çözümdür: her sınıftaki her kategori sayısına 1 eklenir. Hoca adının "çok havalı" olduğunu, ama yöntemin kendisine göre komik derecede basit olduğunu söyledi.

| Araç türü | High (+1) | Low (+1) |
|---|---|---|
| sports | 2 | 3 |
| vintage | 2 | 1 |
| SUV | 3 | 1 |
| truck | 1 | 1 |
| Toplam | 8 | 6 |

Olasılıklar artık yeni toplamlar üzerinden hesaplanır:

- $P(\text{truck} \mid H) = 1/8$
- $P(\text{truck} \mid L) = 1/6$
- $P(\text{sports} \mid L) = 3/6$

**Soru:** Yüzlerce örnek olsaydı da yine 1 mi eklenecekti? **Cevap:** Evet, o kadar basit bir işlem. Amaç çarpmadaki sıfırdan, yani sıfırın yutan eleman olmasından kurtulmaktır; payda olasılıklar çarpım olarak yazıldığı için bu sorun ortaya çıkar.

Hoca, yaş için Low sınıfında yine bir sıfırla çarpma olacağını, ama standart sapmanın sıfır çıktığı bir durumu gerçek sayısal öz nitelikte düşünemediği için orada düzeltme gerekmediğini söyledi.

### 7.4 Karar

Sınıf olasılıkları: 6 örneğin 4'ü High, 2'si Low'dur; $P(H) = 4/6$, $P(L) = 2/6$.

$$P(H \mid X) \propto P(\text{age}=23 \mid H)\,P(\text{truck} \mid H)\,P(H) = 0.035 \times \frac{1}{8} \times \frac{4}{6}$$

$$P(L \mid X) \propto P(\text{age}=23 \mid L)\,P(\text{truck} \mid L)\,P(L) = 0 \times \frac{1}{6} \times \frac{2}{6} = 0$$

Hoca $0.035 \times 1/8 \approx 0.0044$ değerini verdi ve sınıf olasılığıyla çarpımı öğrencilere bıraktı: $0.0044 \times 4/6 \approx 0.0029$ (ara adım eklendi; python ile doğrulandı). Low tarafı yaş olasılığı sıfır olduğu için ne olursa olsun sıfırdır; bu yüzden test örneğinin sınıfı **High**'dır. Hoca bu örnekte asıl dikkat çekmek istediği noktanın Laplace düzeltmesi olduğunu söyledi.

## 8. Slayttaki Sıfır Olasılık Örneği

Slaytta aynı sorunu gösteren bir örnek daha vardı: kredi verisinden Tid = 7 kaydı silinirse ne olur? (ekrandan, 01:35:00). Tid 7 (Refund = Yes, Divorced, 220K, No) silinince No sınıfında 6 kayıt kalır. Slayttaki değerler:

- $P(\text{Refund}=\text{Yes} \mid \text{No}) = 2/6$, $P(\text{Refund}=\text{No} \mid \text{No}) = 4/6$
- $P(\text{Refund}=\text{Yes} \mid \text{Yes}) = 0$, $P(\text{Refund}=\text{No} \mid \text{Yes}) = 1$
- $P(\text{Status}=\text{Single} \mid \text{No}) = 2/6$, $P(\text{Status}=\text{Divorced} \mid \text{No}) = 0$, $P(\text{Status}=\text{Married} \mid \text{No}) = 4/6$
- $P(\text{Status}=\text{Single} \mid \text{Yes}) = 2/3$, $P(\text{Status}=\text{Divorced} \mid \text{Yes}) = 1/3$, $P(\text{Status}=\text{Married} \mid \text{Yes}) = 0/3$
- Gelir: No sınıfında ortalama 91, varyans 685; Yes sınıfında ortalama 90, varyans 25.

Test örneği burada $X = (\text{Refund}=\text{Yes}, \text{Divorced}, 120K)$'dir:

$$P(X \mid \text{No}) = \frac{2}{6} \times 0 \times 0.0083 = 0, \qquad P(X \mid \text{Yes}) = 0 \times \frac{1}{3} \times 1.2 \times 10^{-9} = 0$$

İki çarpım da sıfır olduğu için "Naive Bayes X'i Yes ya da No diye sınıflayamaz." Çözüm olarak slaytta Laplace düzeltmesi ve m-estimate verilmişti; hoca derste yalnız Laplace'ı anlattığını ve bunu bilmenin yeterli olduğunu söyledi.

> **Ders sonrası not:** Slaytta iki gelir satırı da "If class = No" diye yazılmış; hoca ikincisinin Yes sınıfı olması gerektiğini belirtti. Ayrıca kalan altı No gelirinden (125, 100, 70, 120, 60, 75) ortalama yaklaşık 91.7 ve örneklem varyansı yaklaşık 746.7 çıkar; slayttaki 685 değeri büyük olasılıkla farklı bir hesaptan gelmektedir.

## 9. Memeli Sınıflama Örneği

Slayttaki daha büyük bir örnekte 20 canlı vardır ve sınıf etiketi memeli (mammals) ya da memeli olmayan (non-mammals) şeklindedir (ekrandan, 01:40:00). Öz nitelikler Give Birth (doğurur mu), Can Fly (uçabilir mi), Live in Water (suda yaşar mı) ve Have Legs (bacağı var mı) olmak üzere dörttür. Tabloda insan, piton, somon, balina, kurbağa, yarasa gibi canlılar vardır.

Test örneği: Give Birth = yes, Can Fly = no, Live in Water = yes, Have Legs = no. Kısaltmalar: $A$ öz nitelikler, $M$ memeliler, $N$ memeli olmayanlar.

$$P(A \mid M) = \frac{6}{7} \times \frac{6}{7} \times \frac{2}{7} \times \frac{2}{7} = 0.06$$

$$P(A \mid N) = \frac{1}{13} \times \frac{10}{13} \times \frac{3}{13} \times \frac{4}{13} = 0.0042$$

$$P(A \mid M)P(M) = 0.06 \times \frac{7}{20} = 0.021, \qquad P(A \mid N)P(N) = 0.004 \times \frac{13}{20} = 0.0027$$

$P(A \mid M)P(M) > P(A \mid N)P(N)$ olduğu için sonuç **memeli**dir. 20 örnek ve 4 öz nitelikten oluşan eğitim verisiyle bir test örneğinin sınıf etiketine karar verilmiş olur. Değerler python ile doğrulandı.

## 10. Öz Nitelik Ağırlıklandırma Sorusu

**Soru:** Bayes teoreminde 1'den $d$'ye kadar bütün öz niteliklerin olasılıklarını doğrudan çarptık. Veri setinin özelliğine göre çıktıyı daha çok etkileyen öz nitelikleri tespit edip bir ağırlıklandırma yapabilir miyiz? **Cevap:** Naive Bayes, sınıfların geçme sıklığından gelen olasılığı zaten kullanır, ama öz niteliklerin ayırt ediciliğine göre bir ağırlık vermez. Örneğin kredi verisinde yıllık gelirin medeni durumdan daha etkili olduğuna dair bir bilginiz varsa bunu katıp bir ağırlıklandırma yapabilirsiniz. Bunlar denemeye açık, yaratıcı uygulamalardır; UCI veri deposundaki veri setleri indirilip denenebilir.

## 11. K-En Yakın Komşu Sınıflayıcı

### 11.1 Örnek tabanlı öğrenme

Üçüncü sınıflayıcı, örnek tabanlı (instance based) sınıflayıcılar altındaki en yakın komşu (nearest neighbor) yöntemidir. Sınıflama, test örneğine en yakın $k$ noktadan yararlanılarak yapılır. Slayttaki esprili sezgi şudur: "Ördek gibi yürüyorsa ve ördek gibi vaklıyorsa, büyük olasılıkla ördektir." Yürüme, vaklama gibi öz nitelikler açısından test örneğinin eğitim kayıtlarından hangisine daha çok benzediğine bakılır.

### 11.2 Yöntemin adımları

Slayttaki çizimde (ekrandan, 01:50:00) iki boyutlu bir düzlemde pozitif (+) ve negatif (−) etiketli eğitim örnekleri ve kırmızıyla işaretlenmiş bilinmeyen bir kayıt (test örneği) vardır. Eğitim örneklerinin hem düzlemdeki yeri hem sınıf etiketi bilinir. Test örneğinin de öz nitelikleri bilindiği için düzlemdeki yeri bellidir.

Yöntem üç şey ister:

- Etiketli kayıtlar kümesi
- Kayıtlar arasındaki uzaklığı hesaplayacak bir uzaklık ölçüsü
- Bakılacak en yakın komşu sayısı $k$

Bilinmeyen bir kaydı sınıflamak için:

1. Test örneğinin bütün eğitim örneklerine uzaklığı tek tek hesaplanır. Bu maliyetli bir iştir; boyut 3, 4, 5 oldukça karmaşıklık daha da artar.
2. Uzaklıklar küçükten büyüğe sıralanır.
3. En yakın $k$ komşu belirlenir ve onların sınıf etiketlerinin çoğunluk oyu (majority vote) ile test örneğinin sınıfı bulunur.

Sezgisel olarak test örneğinin etrafına bir çember çizilip içinde $k$ örnek kalana kadar büyütüldüğü düşünülebilir. Örneğin $k = 3$ için çemberde 3 örnek kalınca durulur ve çoğunluğa bakılır. $k = 5$ seçilirse çember biraz daha genişler; içinde 4 pozitif ve 1 negatif örnek varsa test örneği pozitif sınıfa atanır.

> **Hocanın vurgusu:** İki sınıflı (binary) bir sınıflayıcıda komşu sayısı tek olmalıdır (3, 5, 7 gibi), çünkü iki sınıf arasında karar verirken eşitlik çıkmamalıdır. Sınıf sayısı ikiden fazlaysa bu kural o kadar geçerli değildir.

Hoca KNN'in yaklaşık beş dakikada anlatılabilecek kadar basit, yalnız uzaklığa dayanan geometrik bir yöntem olduğunu söyledi. Slaytta 1, 2 ve 3 en yakın komşu örnekleri de vardı.

### 11.3 Voronoi diyagramı

1-en yakın komşu için Voronoi diyagramı gösterildi (ekrandan, 01:55:00). Düzlemdeki her nokta (her piksel) için eğitim örneklerine uzaklıklar hesaplanır ve nokta en yakın eğitim örneğinin bölgesine atanır. Böylece düzlem, her biri bir eğitim örneğine ait bölgelere ayrılır. Bölgeler bilindikten sonra gelen her örneğin hangi eğitim örneğinin bölgesinde olduğu söylenebilir. Hoca bunun güzel ama çok maliyetli bir yapı olduğunu, daha çok yöntemin sunduğu imkanları göstermek için kullanılabileceğini söyledi.

### 11.4 Uzaklık ve ağırlıklı oylama

İki nokta $p$ ve $q$ arasındaki uzaklık için en yaygın ölçü Öklid uzaklığıdır (ekrandan, 02:00:00):

$$d(p, q) = \sqrt{\sum_{i} (p_i - q_i)^2}$$

Burada toplam, $i = 1$'den $n$'e kadar bütün öz nitelikler üzerindendir. (Hoca slaytta $d$ harfi uzaklık için kullanıldığından boyut sayısına $n$ dedi.)

Sınıf, en yakın komşu listesinden iki yolla belirlenir:

- **Çoğunluk oyu:** $k$ komşunun sınıf etiketlerinden çoğunlukta olan seçilir. Tahtadaki örnekte 3 komşudan 2'si pozitif, 1'i negatif olduğu için sınıf pozitiftir.
- **Ağırlıklı oylama (weighted voting):** Her eğitim örneğinin oyu, test örneğine uzaklığına göre ağırlıklandırılır. Ağırlık uzaklıkla ters orantılıdır: $w = 1/d^2$. Yakın noktaların oyu daha fazla, uzak noktaların oyu daha azdır.

Hoca sınıra yakın bir test örneği çizdi: en yakın üç komşudan ikisi pozitif, biri negatifse çoğunluk oyu pozitif der; ağırlıklı oylamada ise her komşunun uzaklığı da hesaba katılır. Hoca ağırlıklı oylamanın yöntemi iyileştirmek için kullanılabilecek önemli bir teknik olduğunu söyledi.

## 12. KNN'de k Seçimi, Ölçekleme ve Verimlilik

### 12.1 k değerinin seçimi

$k$ çok küçük seçilirse (1 ya da 3 en yakın komşu gibi) yöntem o bölgedeki gürültülü noktalara duyarlı olur. $k$ çok büyük seçilirse çember o kadar büyür ki içine diğer sınıfa ait noktalar girmeye başlar. Hoca 5–7'nin iyi olabileceğini söyledi. $k$ genellikle ayrılmış bir veri üzerinde seçilir: eğitim verisinin bir bölümü bu parametre seçimi için doğrulama verisi (validation data) olarak kullanılır. Bu verinin test kümesinden bağımsız olması tercih edilir.

### 12.2 Ölçekleme sorunu

Yöntem bir uzaklık ölçüsüne dayandığı için öz niteliklerin belli bir aralığa ölçeklenmesi gerekir; aksi halde uzaklık öz niteliklerden birinin baskısı altında kalır (ekrandan, 02:15:00). Slayttaki örnek:

- Bir kişinin boyu 1.5 m ile 1.8 m arasında değişebilir.
- Kilosu 90 lb ile 300 lb arasında değişebilir.
- Yıllık geliri 10 bin dolar ile 1 milyon dolar arasında değişebilir.

Bu üç öz nitelik eksenlere dizilince boyun değişim aralığı çok küçük, gelirinki çok büyüktür. Uzaklık hesaplanırken büyük sayılar alan gelir öz niteliği baskın hale gelir. Bunu önlemek için KNN'de bütün öz nitelikler başta 0–1 aralığına normalize edilir; bu, bütün öz niteliklere eşit şans vermek demektir. Slayttaki ikili öz nitelik örneği geçildi.

### 12.3 KNN'in özellikleri

Slayttaki yorumlar:

- KNN bir tembel öğrenicidir (lazy learner): veriden açıkça bir model kurmaz, yalnız örnek tabanlı çalışır. Weka'da da KNN genellikle "lazy" sınıflayıcılar altında yer alır.
- Bilinmeyen kayıtların sınıflanması görece maliyetlidir, çünkü her test örneği için bütün eğitim örneklerine uzaklık hesaplanır.
- Voronoi diyagramında görüldüğü gibi keyfi biçimli karar sınırları üretebilir.
- Kararlar yerel bilgiye dayandığı için değişkenler arası etkileşimleri ele alması kolaydır.
- Doğru yakınlık ölçüsünün seçilmesi esastır.

Hoca son maddelerin fazla ayrıntı olduğunu söyleyerek geçti.

### 12.4 Verimliliği artırma

Bütün eğitim örneklerine uzaklık hesaplama maliyetinden kurtulmak için slaytta şu yollar vardı (ekrandan, 02:20:00):

- Çok boyutlu erişim yöntemleri (k-d ağaçları)
- Hızlı yaklaşık benzerlik araması
- Locality Sensitive Hashing (LSH)
- Yoğunlaştırma (condensing): aynı başarımı veren daha küçük bir örnek kümesi belirlemek
- Düzenleme (editing): verimliliği artırmak için bazı örnekleri çıkarmak

Hoca yalnız k-d ağacı fikrini iki boyutta anlattı: düzlemin $x$ ve $y$ eksenlerindeki en büyük değerler bilindiği için düzlem sınırlanabilir ve eşik değerleriyle bölgelere ayrılabilir. En basitinden dört bölge alınırsa, her eğitim örneğinin hangi bölgede olduğu $x$ ve $y$ eşiklerinden büyük ya da küçük olmasına göre baştan bilinir. Test örneği hangi bölgedeyse yalnız o bölgedeki örneklere uzaklık hesaplanır; işlem maliyeti kabaca dörtte birine iner. Gerçek yapı komşu bölgelerde de arama yapacak şekilde düzenlenir.

**Soru:** Eğitim verileri çok uç yerlerdeyse, geniş bir grup oluşturduktan sonra yeniden bir ayrıma gidilmesi gibi bir durum var mı? **Cevap:** Hoca soruyu, test örneğinin uzak bölgelerdeki eğitim örneklerine neden uzaklık hesaplanması gerektiği, yani arama uzayının nasıl küçültüleceği olarak yorumladı ve cevabın yukarıdaki bölgelere ayırma fikri olduğunu söyledi: test örneğinin yalnız yakın çevresindeki komşulara uzaklık hesaplanarak maliyet azaltılır. Soran öğrenci sorusunun tam bu olmadığını, ama anlatılanlardan cevabı aldığını söyledi.

## 13. Dengesiz Sınıf Problemi ve Değerlendirme Ölçüleri

### 13.1 Dengesiz veri nerede görülür?

Pek çok sınıflama probleminde sınıflar çarpıktır (skewed): bir sınıftan diğerinden çok daha fazla kayıt vardır (ekrandan, 02:25:00). Hoca dağılımın bir tarafa yatmış gibi göründüğünü bir çizimle gösterdi. Örnekler:

- **Kredi kartı sahteciliği (credit card fraud):** Kredi kartıyla milyonlarca işlem yapılır, ama sahte (fraud) işlem sayısı çok azdır.
- **Saldırı tespiti (intrusion detection):** Ağ üzerinde normal kullanıcıların yaptığı yüzlerce işlemin yanında saldırı sayısı çok azdır.
- **Üretim bandında kusurlu ürünler:** Kalite kontrolde kusurlu ürünlerin sayısı her zaman daha azdır.

Bu durumda accuracy gibi ölçüler dengesiz sınıflar için uygun değildir; yalnız accuracy'ye bakarak bir modelin başarılı olduğunu söylemek yanlıştır.

### 13.2 Karışıklık matrisi

İki sınıflı (binary) bir problem için sınıf karışıklık matrisi (class confusion matrix) kullanılır. Satırlar gerçek sınıfı (actual class), sütunlar sınıflayıcının tahminini (predicted class) gösterir. Literatürde yes/no yerine pozitif/negatif denir.

| | Tahmin: Pozitif | Tahmin: Negatif |
|---|---|---|
| Gerçek: Pozitif | TP (a) | FN (b) |
| Gerçek: Negatif | FP (c) | TN (d) |

- **True positive (TP):** Gerçekte pozitif olup sınıflayıcının da pozitif dediği örnekler.
- **False positive (FP):** Gerçek sınıfı negatif olduğu halde sınıflayıcının pozitif dediği örnekler.
- **False negative (FN):** Gerçek sınıfı pozitif olduğu halde sınıflayıcının negatif dediği örnekler.
- **True negative (TN):** Gerçekte negatif olup negatif denen örnekler.

Doğruluk (accuracy):

$$\text{Accuracy} = \frac{TP + TN}{TP + TN + FP + FN}$$

### 13.3 Accuracy'nin sorunu

Slayttaki örnekte iki sınıflı bir problemde 10.000 test örneği vardır; Class 0'dan 9990, Class 1'den yalnız 10 örnek vardır (ekrandan, 02:30:00). Binde bir oranında azınlık sınıfı demektir.

Hoca aynı fikri 990'a 10 örnekle, toplam 1000 örnek üzerinden anlattı: Hiçbir sınıflayıcı çalıştırmadan, dağılımı bildiğim için gelen her örneğe "No" dersem sınıflayıcı yalnız 10 hata yapar, 990 örneği doğru sınıflar ve doğruluk %99 olur. Hiç iş yapmadan %99 doğrulukla çalışan bir sınıflayıcı yapılmış görünür. Ama nadir örnekli sınıf çoğu zaman en önemli sınıftır: sahtecilik tespitinde 10 sahte işlemin 10'u da kaçırılmıştır. Demek ki özellikle dengesiz dağılımda bir sınıflayıcının iyi olup olmadığına yalnız accuracy'ye bakarak karar verilemez.

> **Ders sonrası not:** Hoca önce "doğruluk %90'dır" dedi, hemen ardından %99 dedi. Doğrusu $990/1000 = \%99$'dur.

### 13.4 Precision, recall ve F-ölçüsü

Matristeki $a, b, c, d$ gösterimiyle:

$$\text{Precision}\ (p) = \frac{a}{a + c} = \frac{TP}{TP + FP}$$

Precision, doğru tahmin edilen pozitiflerin sınıflayıcının pozitif dediği bütün örneklere oranıdır.

$$\text{Recall}\ (r) = \frac{a}{a + b} = \frac{TP}{TP + FN}$$

Recall, gerçekte pozitif olan örneklerin ne kadarının bulunabildiğini gösterir. Hoca recall'ın çok daha önemli olduğunu söyledi.

İki ölçüyü ayrı ayrı izlemek zor olabilir: biri artarken diğeri düşebilir ve hangisinin daha iyi olduğuna karar vermek zorlaşır. Bu durumda precision ve recall'ın harmonik ortalaması olan F-ölçüsü (F-measure) kullanılır:

$$F = \frac{2rp}{r + p}$$

### 13.5 Örnekler

**Birinci örnek** (ekrandan, 02:35:00):

| | Tahmin: Yes | Tahmin: No |
|---|---|---|
| Gerçek: Yes | 10 | 0 |
| Gerçek: No | 10 | 980 |

Gerçek pozitiflerin sayısı 10, gerçek negatiflerin sayısı 990, toplam 1000 örnek vardır.

- Precision $= \dfrac{10}{10 + 10} = 0.5$
- Recall $= \dfrac{10}{10 + 0} = 1$; on pozitifin onu da doğru bulunmuştur.
- F-ölçüsü $= \dfrac{2 \cdot 1 \cdot 0.5}{1 + 0.5}$
- Accuracy $= \dfrac{990}{1000} = 0.99$ (köşegen toplamı)

> **Ders sonrası not:** Slaytta F-ölçüsü 0.62 yazıyor; $\frac{2 \cdot 1 \cdot 0.5}{1.5}$ kesrinin değeri yaklaşık 0.67'dir (python ile doğrulandı).

**İkinci örnek** (derste sözlü, 02:36:50): Yine 990 negatif ve 10 pozitif örnek vardır. Bu sınıflayıcı 10 pozitiften yalnız birini doğru sınıflamış, kalan dokuzuna negatif demiştir. Precision, "evet dediklerimin kaçı gerçekten evet" sorusunun cevabıdır ve burada %100'dür. Ama precision burada iyi bir ölçü değildir, çünkü kaçırılan 9 örneği göstermez. Bunu gösteren ölçü recall'dır: pozitif sınıftaki 10 örneğin yalnız biri bulunmuştur, recall %10'dur. F-ölçüsü birinci örneğe göre belirgin biçimde düşer. Accuracy açısından bu sınıflayıcı daha iyi görünse de aslında birinci örnekteki model daha başarılıdır. <!-- BELİRSİZ: Bu slaytın karesi yok; tablo değerleri ve slayttaki F ve accuracy değerleri okunamadı. -->

> **Ek bilgi (derste anlatılmadı):** Anlatılan sayılarla yanlış pozitif sıfır kabul edilirse (precision %100 olduğu için) matris TP = 1, FN = 9, FP = 0, TN = 990 olur; F-ölçüsü $\frac{2 \cdot 1 \cdot 0.1}{1.1} \approx 0.18$, accuracy $991/1000 = 0.991$ çıkar.

**Üçüncü ve dördüncü örnekler** (ekrandan, 02:40:00):

| | Tahmin: Yes | Tahmin: No |
|---|---|---|
| Gerçek: Yes | 40 | 10 |
| Gerçek: No | 10 | 40 |

Gerçek pozitif ve negatif sayıları 50'ye 50 eşittir ve iki sınıfta da eşit sayıda (10'ar) hata yapılmıştır. Bu dengeli bir veridir: precision = recall = F = accuracy = 0.8.

| | Tahmin: Yes | Tahmin: No |
|---|---|---|
| Gerçek: Yes | 40 | 10 |
| Gerçek: No | 1000 | 4000 |

Pozitif örnek sayısı 50, negatif örnek sayısı 5000'dir; pozitifler negatiflerin %1'i kadardır. Precision $= 40/1040 \approx 0.04$ (hoca sordu, bir öğrenci 1040 diye cevapladı), recall $= 40/50 = 0.8$, F-ölçüsü yaklaşık 0.08, accuracy yaklaşık 0.8'dir. Hoca örnek sayıları farklı olduğu için iki modeli birbiriyle kıyaslamadı.

> **Ders sonrası not:** Slayttaki "F ≈ 0.08" değeri büyük olasılıkla yuvarlanmış precision (0.04) ile hesaplanmıştır; $p = 40/1040$ ile F yaklaşık 0.073 çıkar (python ile doğrulandı).

### 13.6 Diğer ölçüler

Accuracy, precision ve recall dışında başka ölçüler de vardır:

- Hata oranı (error rate) $= 1 - \text{Accuracy}$
- Özgüllük (specificity), diğer adıyla true negative rate
- False positive rate
- False negative rate

> **Hocanın vurgusu:** Precision, recall ve accuracy'yi "gözünüz kapalı" söyleyebilmeniz gerekir. Diğer ölçülerin formüllerine bakabilirsiniz.

## 14. ROC Eğrisi

### 14.1 Tanım

Sınıflayıcının başarısını ölçmek için kullanılan bir başka değerlendirme yöntemi ROC (Receiver Operating Characteristic) eğrileridir. Hoca bunların 1950 yılında geliştirildiğini söyledi. ROC eğrisi iki eksen üzerinde çizilir: yatayda false positive rate (FPR), dikeyde true positive rate (TPR). Her model ROC düzleminde bir nokta olarak temsil edilir.

$$TPR = \frac{TP}{TP + FN}, \qquad FPR = \frac{FP}{FP + TN}$$

TPR, daha önce tanımlanan recall'dur.

Slayttaki özel noktalar (ekrandan, 02:45:00):

- (TPR, FPR) = (0, 0): her şeyi negatif sınıf ilan et
- (1, 1): her şeyi pozitif sınıf ilan et
- (1, 0): ideal
- Köşegen: rastgele tahmin (random guessing)
- Köşegenin altı: tahmin gerçek sınıfın tersidir

Eksenler 0 ile 1 arasında değiştiği için eğrinin altında kalan alan en fazla 1 olabilir. Bu alan 1'e ne kadar yakınsa sınıflayıcı model o kadar başarılıdır. Amaç, eğrinin olabildiğince sol üst köşeye yaslanmasıdır.

### 14.2 ROC eğrisi nasıl çizilir?

Slayttaki adımlar:

1. Her örnek için sürekli değerli bir skor (pozitif sınıfa ait olma skoru, ör. 0.95) üreten bir sınıflayıcı kullanılır.
2. Örnekler skora göre azalan sırada sıralanır.
3. Skorun her benzersiz değerinde bir eşik uygulanır.
4. Her eşikte TP, FP, TN ve FN sayıları bulunur, buradan TPR ve FPR hesaplanır.

Slayttaki tablo (ekrandan, 02:50:00); 10 örnek, 5 pozitif ve 5 negatif. "Eşik ≥" satırı, skoru bu değere eşit ya da büyük olan örneklerin pozitif sayıldığını gösterir:

| Sınıf | + | − | + | − | − | − | + | − | + | + | |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Eşik ≥ | 0.25 | 0.43 | 0.53 | 0.76 | 0.85 | 0.85 | 0.85 | 0.87 | 0.93 | 0.95 | 1.00 |
| TP | 5 | 4 | 4 | 3 | 3 | 3 | 3 | 2 | 2 | 1 | 0 |
| FP | 5 | 5 | 4 | 4 | 3 | 2 | 1 | 1 | 0 | 0 | 0 |
| TN | 0 | 0 | 1 | 1 | 2 | 3 | 4 | 4 | 5 | 5 | 5 |
| FN | 0 | 1 | 1 | 2 | 2 | 2 | 2 | 3 | 3 | 4 | 5 |
| TPR | 1 | 0.8 | 0.8 | 0.6 | 0.6 | 0.6 | 0.6 | 0.4 | 0.4 | 0.2 | 0 |
| FPR | 1 | 1 | 0.8 | 0.8 | 0.6 | 0.4 | 0.2 | 0.2 | 0 | 0 | 0 |

Hoca 0.25 eşiğinde başladı: skoru 0.25 ve üzerinde olan bütün örnekler pozitif sayıldığı için 5 pozitifin hepsi doğru (TP = 5), 5 negatifin hepsi yanlış pozitif (FP = 5) olur. Hoca bu noktada yorulduğunu söyleyerek tablonun ve eğrinin çizimini sonraki derse bıraktı; anlatım burada tamamlanmadı.

> **Ek bilgi (derste anlatılmadı):** Tabloda 0.85 skoru üç örnekte ortaktır; slayt bu üç örneği tek tek ayrı eşik gibi işlediği için üç ayrı sütun vardır. Her sütundaki (FPR, TPR) çifti eğrinin bir noktasıdır; noktalar sırayla birleştirilince slayttaki merdiven biçimli ROC eğrisi elde edilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Bir doktor menenjitin vakaların %50'sinde ense sertliğine yol açtığını biliyor. Bir hastanın menenjit olma önsel olasılığı 1/50000, ense sertliği olma olasılığı 1/20'dir. Ense sertliği olan bir hastanın menenjit olma olasılığı nedir?

> **Çözüm (derste verildi):** $P(M \mid S) = \dfrac{P(S \mid M)P(M)}{P(S)} = \dfrac{0.5 \times 1/50000}{1/20} = 0.0002$.

**Soru 2** (ekrandan, 00:35:00): Kredi veri setindeki 10 kayıt kullanılarak Naive Bayes ile $X = (\text{Refund}=\text{No}, \text{Divorced}, \text{Income}=120K)$ test kaydının Evade sınıfını bulun.

> **Çözüm (derste verildi):** $P(\text{Yes}) = 3/10$, $P(\text{No}) = 7/10$. No sınıfı: $4/7 \times 1/7 \times 0.0072 = 0.0006$ (gelir için $\mu = 110$, $\sigma^2 = 2975$). Yes sınıfı: $1 \times 1/3 \times 1.2\times10^{-9} = 4\times10^{-10}$ (gelir için $\mu = 90$, $\sigma^2 = 25$). $P(X \mid \text{No})P(\text{No}) > P(X \mid \text{Yes})P(\text{Yes})$, sonuç: Class = No.

**Soru 3** (ekrandan, 01:20:00): Veri (Age, Car Type, Risk): (25, sports, L), (20, vintage, H), (25, sports, L), (45, SUV, H), (20, sports, H), (25, SUV, H). Test örneği $X = (\text{age} = 23, \text{car type} = \text{truck})$. Sınıf nedir? Bu test örneğinde hangi sorun vardır?

> **Çözüm (derste verildi, son çarpım öğrencilere bırakıldı):** Sorun, truck türünün eğitim verisinde hiç olmamasıdır; Laplace düzeltmesiyle her sayıya 1 eklenir: $P(\text{truck} \mid H) = 1/8$, $P(\text{truck} \mid L) = 1/6$. Yaş için High sınıfında $\mu = 27.5$, $\sigma \approx 10.31$, $P(\text{age}=23 \mid H) \approx 0.035$; Low sınıfında $\sigma = 0$ olduğu için olasılık sıfır alındı. High: $0.035 \times 1/8 \times 4/6 \approx 0.0029$; Low: $0$. Sonuç: High risk.

**Soru 4** (derste sözlü, 01:25:21): Araç örneğinde High sınıfındaki 4 aracın kaçı sports, kaçı vintage, kaçı SUV, kaçı truck'tır? Low sınıfında durum nedir?

> **Çözüm (derste verildi):** High: sports 1, vintage 1, SUV 2, truck 0. Low: sports 2, diğerleri 0. Laplace düzeltmesinden sonra High toplamı 8, Low toplamı 6 olur; $P(\text{sports} \mid L) = 3/6$.

**Soru 5** (ekrandan, 01:35:00): Kredi verisinden Tid = 7 kaydı silinirse $X = (\text{Refund}=\text{Yes}, \text{Divorced}, 120K)$ için Naive Bayes ne sonuç verir?

> **Çözüm (derste verildi):** $P(X \mid \text{No}) = 2/6 \times 0 \times 0.0083 = 0$ ve $P(X \mid \text{Yes}) = 0 \times 1/3 \times 1.2\times10^{-9} = 0$. İki çarpım da sıfır olduğu için Naive Bayes X'i sınıflayamaz; çözüm Laplace düzeltmesi (ya da m-estimate) kullanmaktır.

**Soru 6** (ekrandan, 01:40:00): Memeli verisinde Give Birth = yes, Can Fly = no, Live in Water = yes, Have Legs = no olan canlının sınıfı nedir?

> **Çözüm (derste verildi):** $P(A \mid M) = (6/7)(6/7)(2/7)(2/7) = 0.06$, $P(A \mid N) = (1/13)(10/13)(3/13)(4/13) = 0.0042$; $P(A \mid M)P(M) = 0.06 \times 7/20 = 0.021 > P(A \mid N)P(N) = 0.004 \times 13/20 = 0.0027$. Sonuç: memeli.

**Soru 7** (ekrandan, 02:35:00): Gerçek Yes satırında 10 ve 0, gerçek No satırında 10 ve 980 olan karışıklık matrisi için precision, recall, F-ölçüsü ve accuracy nedir?

> **Çözüm (derste verildi):** Precision $= 10/20 = 0.5$, recall $= 10/10 = 1$, accuracy $= 990/1000 = 0.99$. F-ölçüsü $= 2 \cdot 1 \cdot 0.5/1.5 \approx 0.67$ (slaytta 0.62 yazıyor; bkz. Bölüm 13.5).

**Soru 8** (ekrandan, 02:40:00): Gerçek Yes satırında 40 ve 10, gerçek No satırında 1000 ve 4000 olan karışıklık matrisinde precision ve recall nedir?

> **Çözüm (derste verildi):** Precision $= 40/(40 + 1000) = 40/1040 \approx 0.04$, recall $= 40/50 = 0.8$. Accuracy yaklaşık 0.8 olsa da precision çok düşüktür.

**Soru 9** (ekrandan, 02:50:00): Skorları ve gerçek sınıfları verilen 10 örnek için her eşikte TP, FP, TN, FN, TPR ve FPR değerlerini bulun ve ROC eğrisini çizin.

> **Çözüm (derste verilmedi):** Derste yalnız 0.25 eşiği açıklandı (TP = 5, FP = 5, TN = 0, FN = 0, TPR = FPR = 1); tablonun geri kalanı slaytta hazır olarak gösterildi ve anlatım sonraki derse bırakıldı. Slayttaki değerler Bölüm 14.2'deki tablodadır; bağlı skorlar (0.85) tek eşik sayıldığında o eşikte TP = 3, FP = 3, TPR = FPR = 0.6 olur, diğer sütunlar python ile hesaplananla aynıdır. Eğri, (FPR, TPR) noktalarının (0, 0)'dan (1, 1)'e sırayla birleştirilmesiyle çizilir.

## Dersin Toparlaması

Bu derste sınıflama için iki yeni yöntem öğrenildi. Naive Bayes, Bayes teoremini kullanır ve sınıf verildiğinde öz niteliklerin bağımsız olduğunu varsayarak her sınıf için koşullu olasılıkların çarpımını hesaplar. Kategorik öz nitelikler sayarak, sürekli öz nitelikler ise ayrıklaştırma ya da sınıf bazında normal dağılım kestirimiyle ele alınır. Payda olan $P(X)$ bütün sınıflarda ortak olduğu için hesaplanmaz. Eğitim verisinde görülmeyen bir değer çarpımı sıfırlarsa Laplace düzeltmesiyle her sayıya 1 eklenir. K-en yakın komşu yöntemi ise model kurmayan, test örneğinin eğitim örneklerine uzaklığına göre çoğunluk ya da ağırlıklı oylamayla karar veren tembel bir öğrenicidir; $k$ seçimi, öz niteliklerin normalize edilmesi ve hesaplama maliyeti bu yöntemin temel konularıdır.

Son bölümde dengesiz veride accuracy'nin yanıltıcı olduğu, bunun yerine karışıklık matrisinden precision, recall ve F-ölçüsüne bakılması gerektiği görüldü. ROC eğrisinin tanımı ve özel noktaları anlatıldı; eşik tablosundan ROC eğrisinin nasıl çizileceği bir sonraki derse bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
