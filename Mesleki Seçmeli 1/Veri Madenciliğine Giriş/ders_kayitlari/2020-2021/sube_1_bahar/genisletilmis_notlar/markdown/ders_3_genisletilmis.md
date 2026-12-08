# Ders 3 Genişletilmiş Notu: Veri İndirgeme: Öz Nitelik Seçimi, Entropi ile Sıralama, ChiMerge ve Aykırı Değer Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri indirgeme nedir ve neden yapılır?
- 2. Öz nitelik indirgeme: seçim ve birleştirme
- 3. Sınıf ortalaması ve varyansıyla öz nitelik seçimi
- 4. Sayısal örnek: X mi, Y mi daha ayırt edici?
- 5. Entropi ölçüsüyle öz nitelik sıralama: benzerlik
- 6. Entropi kavramı ve örnekleri
- 7. Benzerliğe dayalı entropi ve geriye doğru sıralama algoritması
- 8. Değer indirgeme ve ayrıklaştırma
- 9. ChiMerge algoritması ve ki-kare testi
- 10. ChiMerge örneği
- 11. Aykırı değer analizi: mesafe tabanlı yöntem
- 12. Aykırı değer analizi: ortalama ve varyans yöntemi
- 13. Örnek Sorular

## 1. Veri indirgeme nedir ve neden yapılır?

Bu derste veri madenciliğindeki ön işlemlere devam edildi. Önceki derste veri üzerinde bazı dönüşümler (normalizasyon), aykırı değer (outlier) analizi ve eksik verinin giderilmesi konuşulmuştu. Bu dersin ana konusu veri indirgeme (data reduction) oldu; bu da bir ön işlem olarak sayılabilir. Dersin sonunda, önceki derste eksik kalan iki aykırı değer tekniği de bir örnekle tamamlandı.

Veri toplarken bizi sonuca götüreceğini düşündüğümüz pek çok öz nitelik üretiriz. Ama bunların hepsi sınıfları ayırt etmede etkili olmayabilir. Etkili olan öz niteliklerin seçilmesi, sınıflamaya katkısı olmayan ve ayırt ediciliği bulunmayan öz niteliklerin veriden çıkarılması önemlidir. Böylece işlemleri daha az öz nitelikle yaparız. İndirgeme yalnız öz nitelikler üzerinde olmaz; değerler üzerinde de bir azaltma yapılır ve veri madenciliği süreçlerine daha sade bir veri gönderilir.

### 1.1 Büyük veri setlerinin üç boyutu

Veri seti bir tablo olarak düşünülür. Slayttaki anlatıma göre ön işlenmiş veri setlerinin üç ana boyutu vardır: sütunlar (öz nitelikler, features), satırlar (örnekler, cases ya da samples) ve öz niteliklerin değerleri (values) (ekrandan, 00:15:00). Tablonun her hücresinde belirli bir örneğin belirli bir öz nitelikte aldığı değer bulunur. İndirgeme bu üç parametrenin her biri üzerinde yapılabilir:

- Öz nitelik bazında indirgeme (dimensionality reduction based on features),
- Örnek bazında indirgeme (cases ya da samples),
- Değer indirgeme (reduction of values).

Aynı slaytta, uygulamada öz nitelik sayısının yüzlerce olabileceği, elde yalnız birkaç yüz örnek varsa güvenilir bir model kurmak için boyut indirgemenin gerektiği; ayrıca yüksek boyutun bazı veri madenciliği algoritmalarını uygulanamaz hale getirebileceği belirtiliyordu (ekrandan, 00:15:00).

Basit bir örnek olarak, önceki derslerde de konuşulan tıbbi bir veri seti düşünülebilir. Kişilerin boyu ve kilosu ayrı sütunlardaysa bu iki öz nitelikten vücut kitle indeksi (body mass index) türetilebilir. İki öz nitelik veri setinden çıkarılır, yerine onlardan türetilmiş tek bir öz nitelik konur. Bu, öz nitelik tarafında bir indirgeme örneğidir.

### 1.2 İndirgemenin amaçları

Veriyi neden indiririz? İndirgemede amaç verinin özünü çıkarmak, gereksiz kısımları atmaktır. Böyle temiz bir veriyle çalışmanın üç kazancı vardır:

- **Hesaplama süresi (computing time):** Daha az veriyle iş daha kısa sürede yapılır.
- **Tahmin ve tanımlama doğruluğu (predictive and descriptive accuracy):** Bizi sonuca götürmeyecek öz nitelikler atılırsa elimizde daha tanımlayıcı bir veri kalır ve sistemin tahmin başarısının artması beklenir.
- **Veri madenciliği modelinin gösterimi (representation of data mining models):** Daha az veriyle kurulan model daha kolay ifade edilir. Öz nitelik sayısı azaldığı için görselleştirmek kolaylaşır ve modelin anlaşılırlığı artar.

> **Hocanın vurgusu:** İndirgeme her zaman daha başarılı bir modele götürmez. Bir tarafta indirgenmiş veriyle, diğer tarafta verinin bütünüyle aynı işlem yapılır ve sonuçlar karşılaştırılır. Daha iyi sonuç olasılığı yüksektir, ama bunu denemek gerekir.

## 2. Öz nitelik indirgeme: seçim ve birleştirme

İlk olarak indirgemenin öz nitelikler bazında yapıldığı varsayıldı. Sütunlardaki parametrelerden hangilerinin daha seçici ve ayırt edici olduğuna karar vermemiz gerekir. Bunun iki yolu vardır (ekrandan, 00:20:00):

- **Öz nitelik seçimi (feature selection):** Diyelim ki veri setinde on öz nitelik var. Sınıf etiketli bir veride, sınıfları ayırt etme başarısına bakılarak hangilerinin daha etkili olduğu seçilir. Örneğin on öz nitelikten beş ya da altısı kullanılır, kalan dördü veri setinden silinir. Slayta göre bu seçim uygulama alanı bilgisine dayanarak elle de yapılabilir, otomatik yöntemlerle de desteklenebilir.
- **Öz nitelik birleştirme (feature composition):** On öz niteliğin tamamı kullanılarak bir dönüşüm yapılır ve yeni öz nitelikler üretilir. Aslında veri yeni bir uzaya dönüştürülür (transform). Slaytta, öz niteliklerin bu şekilde birleştirilmesinin veri madenciliği sonuçlarının kalitesinde seçilen yöntemden bile daha belirleyici olabileceği yazıyordu.

Öz nitelik birleştirmenin yöntemi temel bileşen analizidir (principal component analysis, PCA). Bu dönüşüm, verinin en belirgin olduğu yeni bir eksen takımı oluşturur. Yeni uzaya geçildiğinde ayırt edici niteliği yüksek öz nitelikler üretilebilir; ilk analizde görülemeyen ayırt edicilik dönüşümden sonra daha rahat görülebilir, sınıfları ayırt etmede etkin olmayan öz nitelikler de belirlenip atılabilir. PCA'da öz değer ve öz vektörler (eigenvalue, eigenvector) kullanılır; ayrıntısı sonraki derse bırakıldı.

Derste tahtada ve sözlü olarak yapılan sınıflandırma şöyle özetlenebilir:

```text
Veri indirgeme
├── Öz nitelik indirgeme (feature reduction)
│   ├── Öz nitelik seçimi (feature selection)
│   │   ├── Supervised: sınıf ortalaması ve varyansıyla seçim
│   │   └── Unsupervised: sıralama için entropi ölçüsü
│   └── Öz nitelik birleştirme (feature composition): PCA
├── Örnek indirgeme (sample reduction)
└── Değer indirgeme (value reduction): ayrıklaştırma, ChiMerge
```

Sınıf etiketi yoksa entropi tabanlı unsupervised teknikle öz nitelikler sıralanır (feature ranking). PCA'da da önce bir dönüşüm, arkasından sıralama yapılır.

## 3. Sınıf ortalaması ve varyansıyla öz nitelik seçimi

Öz nitelik seçiminde kullanılabilecek en basit teknik supervised bir tekniktir: her öz nitelik için sınıf bazında ortalama ve varyans hesaplanır, sonra bu öz niteliğin iki sınıftaki dağılımları karşılaştırılır. Dağılımların birbirine ne kadar geçtiği ya da ne kadar ayrık olduğu görülür; buradan öz nitelikler ayırt ediciliklerine göre sıralanır. Hoca bu tekniğe "sınıf ortalaması ve varyansıyla seçim" (selection with class mean and variance) adını verdi.

### 3.1 Dağılımlarla sezgi

Hoca tahtada iki sınıf (class A ve class B) ve iki öz nitelik için dağılım çizdi (ekrandan, 00:25:00):

- **X öz niteliği:** A sınıfının ortalaması $mean_A$, standart sapması $\sigma_A$; B sınıfının dağılımı daha dar (standart sapması daha küçük) ama ortalaması daha yüksek. İki ortalama arasında büyük bir açıklık var.
- **Y öz niteliği:** A ve B sınıflarının dağılımları neredeyse üst üste; ortalamalar birbirine çok yakın.

Bu durumda X öz niteliğiyle A sınıfını B sınıfından ayırt etmek daha kolaydır. Y'de ortalamalar yakın olduğundan dağılımlar birbirine geçer ve ayırt edicilik düşer.

### 3.2 Test formülü

Slayttaki formüller şunlardır (ekrandan, 00:25:00). A ve B iki sınıfta ölçülen öz nitelik değerleri, $n_1$ ve $n_2$ bu sınıflardaki örnek sayılarıdır:

$$SE(A-B)=\sqrt{\frac{var(A)}{n_1}+\frac{var(B)}{n_2}}$$

$$TEST:\ \frac{|mean(A)-mean(B)|}{SE(A-B)} > \text{eşik değer}$$

Kesrin üstünde ortalamalar arasındaki uzaklık vardır. Uzaklık negatif olamayacağı için mutlak değeri alınır. Kesrin altında ise varyansların (örnek sayısına bölünmüş) toplamına dayanan bir ifade vardır. Test değeri ne kadar büyükse öz nitelik A sınıfını B'den ayırt etmede o kadar etkilidir; belirli bir eşik değerinin üstündeyse öz nitelik ayırt edicidir ve seçilebilir.

Test değerinin büyük çıkması için pay büyük, payda küçük olmalıdır. Paydanın küçük olması, iki sınıfın varyansları toplamının küçük olması demektir. Varyansı küçük dağılımlar derli topludur ve birbirine geçmez.

> **Hocanın vurgusu:** Yalnız ortalamalar arasındaki uzaklığa bakmak yetmez. Ortalamaları birbirinden uzak iki dağılımdan birinin varyansı çok büyükse dağılımlar yine iç içe geçer ve ayırt edicilik azalır. Bu yüzden varyanslar da kontrol edilmeli; küçük varyans tercih edilir.

### 3.3 Sıralama ve kesim noktası

Gerçek hayatta iki değil, belki 10 ya da 20 öz nitelik vardır. Her biri için test değeri hesaplanır, değerler büyükten küçüğe sıralanır ve belli bir noktadan kesilir. Kesim noktası seçilirken değerlerdeki kırılmaya bakılabilir: örneğin 5, 4.5, 4, 3.5, 3 gibi değerlerden sonra birden 0.4'e düşüş varsa, bu büyük boşluğun olduğu yerden kesmek mantıklıdır. Birden fazla yerde boşluk varsa her senaryo için veri madenciliği süreci ayrı ayrı çalıştırılıp sonuçlar karşılaştırılabilir.

## 4. Sayısal örnek: X mi, Y mi daha ayırt edici?

Slayttaki örnekte iki öz nitelikli (X ve Y) basit bir veri seti ve iki sınıf (A ve B) vardı; C sütunu çıktı değişkenini (sınıfı) gösteriyordu. Hoca değerleri tahtada sınıflara göre düzenledi (ekrandan, 00:35:00):

| X | Y | Sınıf |
|---|---|---|
| 0.3 | 0.7 | A |
| 0.6 | 0.6 | A |
| 0.5 | 0.5 | A |
| 0.2 | 0.9 | B |
| 0.7 | 0.7 | B |
| 0.4 | 0.9 | B |

### 4.1 Görsel inceleme

Üç örnekle dağılım çizmek pek anlamlı değildir, ama yapıyı kabaca görmek için yapıldı. X için A sınıfının değerleri 0.3-0.6 arasında, B sınıfının değerleri 0.2-0.7 arasında; B'nin yayılımı A'yı tamamen kapsıyor. Y için A sınıfı 0.5-0.7 arasında, B sınıfı 0.7-0.9 arasında; dağılımlar derli toplu ve birbirinden büyük ölçüde ayrık.

**Soru (hoca sordu):** Bu dağılımlara göre A ve B'yi ayırt etmede X mi Y mi daha etkin? **Cevap (öğrenciler):** Y değişkeni.

### 4.2 X için test değeri

Tahtadaki değerler (ekrandan, 00:40:00):

- $mean(X_A)=\frac{0.3+0.6+0.5}{3}=0.4667$, $var(X_A)=0.023$
- $mean(X_B)=\frac{0.2+0.7+0.4}{3}=0.4333$

Hoca $var(X_B)$ değerini 0.633 olarak okudu ve test değerini şöyle kurdu:

$$TEST(X)=\frac{|0.4667-0.4333|}{\sqrt{\frac{0.023}{3}+\frac{0.633}{3}}}\approx 0.0735$$

Ortalamalar zaten birbirine çok yakın; B sınıfında varyansın büyük olması da ek bir sorun.

> **Ders sonrası not:** Hoca $var(X_B)=0.633$ dedi. 0.2, 0.7 ve 0.4 değerlerinin örneklem varyansı (n−1 ile) $0.0633$'tür. Bu değerle $SE=\sqrt{0.0233/3+0.0633/3}\approx 0.170$ ve $TEST(X)\approx 0.196$ olur (python ile kontrol edildi). Hocanın kullandığı 0.633 ile hesap $\approx 0.071$ verir; okunan 0.0735 büyük olasılıkla slayttaki çözümden alınmıştır. Her iki durumda da test değeri 0.5 eşiğinin altında kaldığı için sonuç değişmez.

### 4.3 Y için test değeri

Tahtadaki değerler (ekrandan, 00:45:00):

- $mean(Y_A)=0.6$, $var(Y_A)=0.01$
- $mean(Y_B)=0.833$, $var(Y_B)=0.013$

$$TEST(Y)=\frac{|0.6-0.833|}{\sqrt{\frac{0.01}{3}+\frac{0.013}{3}}}=\frac{0.233}{0.0882}\approx 2.66$$

Ortalamalar arasındaki açıklık bu öz nitelikte artmış, varyanslar da küçük. Python ile kesin değer 2.6458'dir.

### 4.4 Karar

$TEST(Y)>TEST(X)$ olduğu için Y öz niteliği seçilir, X veri setinden çıkarılır; veri tek bir öz nitelikle ifade edilebilir. Slayttaki çözümde eşik değer 0.5 alınmıştı: test değeri 0.5'ten büyük olan öz nitelikler kullanılır. Buna göre Y eşiğin üstündedir ve ayırt ediciliği yüksektir; X ise indirgeme için iyi bir adaydır (candidate for reduction).

## 5. Entropi ölçüsüyle öz nitelik sıralama: benzerlik

Öz nitelik seçimi supervised ve unsupervised olarak ikiye ayrılır. Az önceki teknikte sınıf etiketlerini bildiğimiz örneklerin sınıf içi ortalamaları ve varyansları kullanıldı, her öz nitelik için bir test değeri bulundu ve değerler büyükten küçüğe sıralandı. Unsupervised tarafta ise elimizde sınıf etiketi yoktur, yalnız örneklerin aldığı değerler vardır. Bu durumda sıralama için entropi ölçüsü (entropy measure for ranking features) kullanılır.

Slayttaki açıklamalar şöyleydi (ekrandan, 00:50:00):

- Entropi ölçüsüne dayalı unsupervised öz nitelik seçimi görece basit bir tekniktir, ama öz nitelik sayısı arttıkça karmaşıklığı ciddi biçimde artar.
- Örnekler, sınıf bilgisi olmayan öz nitelik değeri vektörleri olarak verilir.
- İlgisiz ya da gereksiz bir öz nitelik kümeden çıkarıldığında veri setinin temel karakteristiği değişmeyebilir.
- Amaç, örnekler arasındaki ayrımı hiç öz nitelik çıkarılmamış gibi koruyarak olabildiğince çok öz nitelik çıkarmaktır.
- Algoritma, iki n boyutlu örnek arasındaki D mesafesiyle ters orantılı bir S benzerlik ölçüsüne dayanır.

Bu yüzden önce örnekler arası benzerlik (similarity) hesaplanıp bir benzerlik matrisi kurulur, sonra bu matristen entropi hesaplanır. Derste iki yeni kavram işlendi: benzerlik ve entropi.

### 5.1 Mesafeden benzerliğe

Öz nitelikler sayısalsa önce bir D mesafesi hesaplanır. D ne kadar küçükse iki örnek o kadar benzerdir. Bulunan mesafe şu dönüşümle benzerliğe çevrilebilir (başka formüller de kullanılabilir, mesafe doğrudan da kullanılabilir):

$$S_{ij}=e^{-\alpha D_{ij}},\qquad \alpha=\frac{-\ln(0.5)}{\bar D}$$

Burada $\bar D$ veri setindeki örnekler arası ortalama mesafe (average distance among samples) olabilir ya da sabit bir değer seçilebilir.

<!-- BELİRSİZ: Bu slaytın karesi yok; α formülü altyazıdan ("eksi elen 0.5 bölü d") kuruldu. -->

### 5.2 Öklit mesafesi

İki örnek arasındaki uzaklık için Öklit mesafesi kullanılabilir; Öklit mesafesi uzayda iki örnek arasındaki en kısa yoldur. Hoca önce düzlemden başladı: xy düzleminde i ve j örnekleri varsa, x eksenindeki ve y eksenindeki farkların kareleri toplamının karekökü bu iki örnek arasındaki uzaklığı verir.

Genelleştirmek için m örnekli ve n boyutlu bir veri seti tarif edildi: $x_{1,1}, x_{1,2}, \dots, x_{1,n}$ birinci örneğin öz nitelikleri, $x_{m,1}, \dots, x_{m,n}$ ise m'inci örneğin öz nitelikleridir. Burada k öz niteliğin sırasını gösterir. i ve j örnekleri arasındaki Öklit mesafesi (ekrandan, 01:15:00):

$$D_{ij}=\sqrt{\sum_{k=1}^{n}(x_{ik}-x_{jk})^2}$$

### 5.3 Normalize Öklit mesafesi

Slayttaki normalize Öklit mesafesinde her öz nitelikteki fark, o öz niteliğin en büyük ve en küçük değeri arasındaki farka bölünür (ekrandan, 01:10:00):

$$D_{ij}=\left[\sum_{k=1}^{n}\left(\frac{x_{ik}-x_{jk}}{max_k-min_k}\right)^2\right]^{1/2}$$

Burada n boyut sayısı, $max_k$ ve $min_k$ k'inci boyutun normalizasyonunda kullanılan en büyük ve en küçük değerlerdir. Bu işlem, önceki derste görülen min-max normalizasyonuna benzer.

### 5.4 Kategorik öz niteliklerde benzerlik

Öz nitelikler sayısal değilse mesafe hesaplanmaz, benzerlik doğrudan ölçülür (similarity for nominal variables). Hoca bunu Hamming mesafesiyle ilişkilendirdi. Formüle göre i ve j örneklerinin k'inci öz nitelikleri aynıysa toplama 1, farklıysa 0 eklenir; toplam öz nitelik sayısı n'ye bölünür:

$$S_{ij}=\frac{\sum_{k=1}^{n}|x_{ik}=x_{jk}|}{n}$$

Kategorik öz niteliğe örnek olarak bir arabanın rengi verildi. İki arabanın rengi aynıysa bu eşitlikten toplama 1 katılır. Tüm öz nitelikler eşitse benzerlik en büyük değeri olan 1'i alır, yani yüzde yüz benzerlik vardır.

### 5.5 Örnek: benzerlik matrisi

Slayttaki veri setinde beş örnek (R1-R5) ve üç kategorik öz nitelik (F1, F2, F3) vardı (ekrandan, 01:20:00). F3'te 1, 2, 3 gibi sayılar görülse de bunlar kategorileri temsil eden kukla değişkenlerdir (dummy variable), bu yüzden üç öz nitelik de kategoriktir.

| Örnek | F1 | F2 | F3 |
|---|---|---|---|
| R1 | A | X | 1 |
| R2 | B | Y | 2 |
| R3 | C | Y | 2 |
| R4 | B | X | 1 |
| R5 | C | Z | 3 |

Benzerlik matrisi (yalnız ana köşegen ve üstü):

| | R1 | R2 | R3 | R4 | R5 |
|---|---|---|---|---|---|
| R1 | 1 | 0/3 | 0/3 | 2/3 | 0/3 |
| R2 | | 1 | 2/3 | 1/3 | 0/3 |
| R3 | | | 1 | 0/3 | 1/3 |
| R4 | | | | 1 | 0/3 |
| R5 | | | | | 1 |

Ana köşegendeki değerler 1'dir, çünkü her örnek kendisine yüzde yüz benzer. R1 ile R2 karşılaştırıldığında A-B, X-Y ve 1-2 eşleşmediği için benzerlik $0/3=0$ olur. R1 ile R4'te F1 eşleşmez (A-B), ama F2'de X-X ve F3'te 1-1 eşleşir; benzerlik $2/3$ olur.

**Soru (hoca sordu):** Matrisin diğer yarısı neden doldurulmamış? **Cevap (bir öğrenci):** Aynı çıkacağı için. Hoca bunu onayladı: matris simetriktir, bu yüzden ana köşegenin üstünde kalan bölgeyi yazmak yeterlidir.

## 6. Entropi kavramı ve örnekleri

Entropi bazı derslerde görülmüş olsa da kısa bir tekrar yapıldı. c farklı sınıf içeren bir veri setinde, $p_i$ i'inci sınıfın olma olasılığı olmak üzere:

$$E=-\sum_{i=1}^{c}p_i\log_2 p_i$$

Logaritma 2 tabanında alındığı için entropinin birimi bittir.

### 6.1 İki sınıf, eşit olasılık

İki sınıf olsun ve $p_1=p_2=\frac{1}{2}$ (ekrandan, 01:30:00):

$$E=-\left(\frac{1}{2}\log_2\frac{1}{2}\right)\times 2$$

$\log_2\frac{1}{2}=\log_2 2^{-1}=-1$ olduğundan ikiler sadeleşir ve $E=1$ bit çıkar. Öğrenciler sonucu 1 olarak verdi.

### 6.2 İki sınıf, biri kesin

$p_1=1$, $p_2=0$ olsun:

$$E=-\left(1\cdot\log_2 1+0\cdot\log_2 0\right)=0$$

$\log_2 1=0$'dır; ikinci terimdeki çarpım da sıfır alınır. Öğrenciler sonucu sıfır olarak verdi.

> **Ek bilgi (derste anlatılmadı):** $0\cdot\log_2 0$ tanımsız bir ifadedir; entropi hesaplarında $\lim_{p\to 0}p\log p=0$ olduğu için bu terim 0 kabul edilir.

### 6.3 Masadaki toplar benzetmesi

Hoca entropiyi bir masa ve üzerindeki toplarla yorumladı:

- Sınıfların olasılıkları eşitse masanın üzerine eşit sayıda kırmızı ve mavi top konmuştur. Karışık bir dağılım vardır; düzensizlik en büyüktür. Bu düzensiz yapıya (unordered/disordered configuration) karşılık gelir ve iki sınıfta entropinin en büyük değeri olan 1 bit elde edilir.
- Sınıflardan birinin olasılığı 1 ise masada yalnız tek renk top vardır. Bu düzenli bir yapıdır (ordered configuration) ve entropi sıfırdır. Sınıflama açısından tek tip olmak, kırmızıyı maviden ayırabilmiş olmak demektir.

İki sınıflı bir yapı için entropiyi $p_i$'ye göre çizersek eğri $p_i=\frac{1}{2}$'de en büyük değeri olan 1'e ulaşır, uçlarda ($p_i=0$ ve $p_i=1$) sıfırdır. Hoca bu grafiğin yalnız iki sınıflı yapı için geçerli olduğunu, çünkü birinin olasılığı $\frac{1}{4}$ ise diğerininkinin $\frac{3}{4}$ olduğunu ve eğrinin simetrik olduğunu belirtti.

### 6.4 Dört sınıf, eşit olasılık

Dört sınıf olsun ve her birinin olasılığı $\frac{1}{4}$ olsun. Bu da düzensiz yapıdır: masada dört farklı renkte top var ve hepsinden eşit sayıda var.

$$E=-\left(\frac{1}{4}\log_2\frac{1}{4}\right)\times 4$$

$\log_2\frac{1}{4}=\log_2 2^{-2}=-2$ olduğundan dörtler sadeleşir ve $E=2$ bit çıkar. Öğrenciler sonucu 2 olarak verdi. Dört sınıf için en büyük entropi 2 bittir.

> **Ek bilgi (derste anlatılmadı):** Genel olarak c sınıf eşit olasılıklıysa entropi $\log_2 c$ bittir; derste bulunan 1 bit (c = 2) ve 2 bit (c = 4) bu kuralın özel durumlarıdır.

## 7. Benzerliğe dayalı entropi ve geriye doğru sıralama algoritması

Slaytta bilgi kuramından şu bilgi aktarıldı: entropi genel (global) bir ölçüdür; düzenli yapılarda daha düşük, düzensiz yapılarda daha yüksektir (ekrandan, 01:35:00). Düzensiz yapı, masada tüm sınıflardan karışık örnekler olması; düzenli yapı ise tek tipe yakın bir yoğunluk olmasıdır.

Önerilen teknik, bir veri setinin entropisini bir öz nitelik çıkarılmadan önce ve sonra karşılaştırır. İki değer yakınsa, indirgenmiş öz nitelik kümesi orijinal kümeyi yeterince iyi temsil eder.

### 7.1 Sınıf etiketi olmadan entropi

Unsupervised durumda sınıf etiketi olmadığı için sınıf olasılıkları bilinemez. Bu yüzden olasılık yerine benzerlik kullanılır. N örnekli bir veri seti için entropi (ekrandan, 01:35:00):

$$E=-\sum_{i=1}^{N-1}\sum_{j=i+1}^{N}\left(S_{ij}\times\log S_{ij}+(1-S_{ij})\times\log(1-S_{ij})\right)$$

İndislere bakılırsa i = 1 için j 2'den başlar: önce $S_{12}$, sonra $S_{13}$, $S_{14}$ ve N'e kadar. i = 2 olduğunda j 3'ten başlar. Yani benzerlik matrisinin yalnız ana köşegenin üstündeki değerleri kullanılır. Olasılık çarpı logaritma yerine benzerlik çarpı logaritma alınır; ayrıca $1-S_{ij}$ ile benzemezlik (dissimilarity) üzerinden ikinci bir terim eklenir. Böylece sınıf etiketi olmadan, yalnız öz nitelikler üzerinden entropi hesaplanabilir.

### 7.2 Algoritmanın adımları

Slayttaki adımlar (ekrandan, 01:40:00):

1. Öz niteliklerin tam kümesi F ile başla ve bu kümenin entropisi $E_F$'yi hesapla.
2. F'deki her f öz niteliği için f'yi kümeden çıkar ve $F_f$ alt kümesini elde et. Kalan öz niteliklerle benzerlik matrisini yeniden kur, entropisini hesapla ve $E_F$ ile farkını bul. Üç öz nitelikli örnekte $(E_F-E_{F-F1})$, $(E_F-E_{F-F2})$ ve $(E_F-E_{F-F3})$ karşılaştırılır.
3. $f_k$, F'nin entropisi ile $F_{f_k}$'nın entropisi arasındaki farkı en küçük yapan öz nitelik olsun.
4. Kümeyi güncelle: $F=F-\{f_k\}$. Örneğin $(E_F-E_{F-F1})$ en küçükse indirgenmiş küme $\{F2, F3\}$ olur ve F1 sıralı listenin en sonuna yerleşir.
5. F'de tek öz nitelik kalana kadar 2-4. adımları tekrarla.

Slayta göre bu adımlar sıralı geriye doğru sıralamaya (sequential backward ranking) dayanır.

### 7.3 Neden farkı en küçük olan öz nitelik atılır?

**Soru (hoca sordu):** Farkı en küçük yapan öz nitelik neden bizim için daha az değerlidir? **Cevap (bir öğrenci):** Benzerliği daha fazla olduğu için ayırıcı bir özellik göstermez.

Hoca açıklamayı şöyle tamamladı: Tüm öz niteliklerle bir benzerlik matrisi kurulup entropi hesaplandı; bir öz nitelik çıkarılınca yeniden hesaplandı. İkisi arasındaki fark çok küçükse bu öz nitelik verinin ana yapısını pek değiştirmiyor demektir; çıkarıldığında da hemen hemen aynı sonuç elde edilir. Bu yüzden en az değerli öz nitelik olarak listenin sonuna konur, kümeden silinir ve kalan öz niteliklerle aynı değerlendirme baştan tekrarlanır.

Bu yöntem için derste sayısal bir örnek çözülmedi; çözüm çok uzun olacağı için yalnız adımlar anlatıldı.

## 8. Değer indirgeme ve ayrıklaştırma

Veri indirgeme yalnız öz nitelikler üzerinde değil, tablodaki değerler üzerinde de yapılabilir. Değer indirgemede (value reduction) bir öz niteliğin aldığı değerler belli aralıklara bölünür (feature discretization) ve her aralık onu temsil eden bir değerle ifade edilir.

Slayttaki örnekte yaş öz niteliği 0 ile 150 arasında sayısal bir değerdi (ekrandan, 01:45:00). Yaş, kişinin gelişim evrelerine göre zaten aralıklara bölünmüştür: çocukluk (yaklaşık 0-12), ergenlik (12-21), yetişkinlik, orta yaş ve yaşlılık. Burada ayrıklaştırma yapılacaksa bu bilgi kaynaklardan bulunabilir. Ama her sayısal öz nitelik baştan böyle sınırlandırılmış değildir. Bu süreçte iki temel soru vardır:

1. Kesim noktaları (cut-off points) neresi olmalı?
2. Aralıkların temsilcileri (representatives) nasıl seçilmeli?

Temsilci değer aralığın ortalaması gibi bir sayı olabilir ya da çocukluk, ergenlik, yetişkinlik gibi kategorik bir kavram olabilir. Bunun için önceki derste görülen veri yumuşatma (data smoothing) teknikleri kullanılabilir: kaç parçaya (sepete) bölüneceği belirlenip eşit sayıda ya da eşit aralıklarla bölünür, sonra aralıkları temsil eden ortalama, medyan gibi değerler seçilir.

## 9. ChiMerge algoritması ve ki-kare testi

Bu derste ayrıklaştırma yöntemi olarak ChiMerge tekniği anlatıldı. ChiMerge otomatik bir ayrıklaştırma algoritmasıdır ve ki-kare ($\chi^2$) istatistiğine dayanan bir test kullanır. Veri setinde iki sınıf olduğu kabul edildi.

### 9.1 Algoritmanın adımları

Slayttaki adımlar (ekrandan, 01:50:00):

1. Verilen öz nitelik için veriyi küçükten büyüğe sırala.
2. Başlangıç aralıklarını, öz niteliğin her değeri ayrı bir aralıkta olacak şekilde tanımla.
3. Komşu iki aralığın hiçbirinin $\chi^2$ değeri eşikten küçük kalmayana kadar tekrarla.

Her birleştirmeden sonra kalan aralıklar için $\chi^2$ testleri yeniden hesaplanır ve en küçük $\chi^2$ değerine sahip komşu iki aralık bulunur. Hesaplanan $\chi^2$ eşikten küçükse bu aralıklar birleştirilir. Birleştirme mümkün değilse ve aralık sayısı kullanıcının belirlediği en büyük sayıdan fazlaysa eşik değeri artırılır.

### 9.2 Ki-kare testi ve olasılık tablosu

Test, komşu iki aralık için kurulan 2×2'lik bir olasılık tablosuna (contingency table) dayanır:

| | Sınıf 1 | Sınıf 2 | Toplam |
|---|---|---|---|
| Aralık 1 | $A_{11}$ | $A_{12}$ | $R_1$ |
| Aralık 2 | $A_{21}$ | $A_{22}$ | $R_2$ |
| Toplam | $C_1$ | $C_2$ | $N$ |

- $A_{ij}$: i'inci aralıkta j'inci sınıfa ait örnek sayısı. Örneğin $A_{21}$ ikinci aralıktaki birinci sınıf örneklerinin sayısıdır.
- $R_i$: i'inci aralıktaki toplam örnek sayısı (satır toplamı), örneğin $R_1=A_{11}+A_{12}$.
- $C_j$: j'inci sınıfa ait toplam örnek sayısı (sütun toplamı).
- $N$: toplam örnek sayısı.
- $E_{ij}$: $A_{ij}$'nin beklenen frekansı (expected frequency), $E_{ij}=\frac{R_i\cdot C_j}{N}$.

Test değeri ($k$ sınıf sayısı):

$$\chi^2=\sum_{i=1}^{2}\sum_{j=1}^{k}\frac{(A_{ij}-E_{ij})^2}{E_{ij}}$$

> **Ders sonrası not:** Hoca, slaytlardan birinde $E_{ij}$ formülündeki bölü işaretinin eksik olduğunu, örnek slaytına aktarılan $\chi^2$ formülünde de karenin unutulduğunu belirtti. Doğrusu yukarıdaki gibidir: $E_{ij}=R_iC_j/N$ ve paydaki fark kareyle alınır.

## 10. ChiMerge örneği

Örnekte 12 örnekli bir veri seti vardı. F öz niteliğinin değerleri sıralı olarak verilmişti (algoritma sıralı veri üzerinde çalışır) ve her örneğin sınıfı (K) yanında yazıyordu (ekrandan, 01:55:00):

| Örnek | F | Sınıf |
|---|---|---|
| 1 | 1 | 1 |
| 2 | 3 | 2 |
| 3 | 7 | 1 |
| 4 | 8 | 1 |
| 5 | 9 | 1 |
| 6 | 11 | 2 |
| 7 | 23 | 2 |
| 8 | 37 | 1 |
| 9 | 39 | 2 |
| 10 | 45 | 1 |
| 11 | 46 | 1 |
| 12 | 59 | 1 |

ChiMerge insan müdahalesi olmadan veriyi ayrıklaştırır; ama aralıklar kurulurken sınıf bilgisi önemli bir ipucudur. Aralıklar büyütüldükçe aynı aralıkta olabildiğince aynı sınıftan örnekler bir arada olmalıdır.

### 10.1 Sezgisel beklenti

Hoca, hiçbir yöntem uygulamadan bölmesi istense sınıf dizisine (1, 2, 1, 1, 1, 2, 2, 1, 2, 1, 1, 1) bakarak aralıkları şöyle seçeceğini söyledi: 0-10, 10-40 ve 40-60. Böylece her aralıktaki örnekler olabildiğince aynı sınıftan olur. Algoritmanın da buna yakın bir sonuç üretmesi beklenir.

### 10.2 Başlangıç aralıkları

Her aralıkta tek bir değer olacak şekilde sınırlar, ardışık değerlerin yaklaşık orta noktalarından seçildi (ekrandan, 02:15:00): 0, 2, 5, 7.5, 8.5, 10, 17, 30, 38, 42, 45.5, 52.5, 60. Örneğin 3 ile 7 arasındaki uzaklık 4 birim olduğu için orta nokta 5; 8 ile 9 arası için 8.5; 9 ile 11 arası için 10; 11 ile 23 arası 12 birim olduğu için 11 + 6 = 17 seçildi. Hoca sınırların tam ortada olmasının şart olmadığını, ama öyle seçmekte fayda olduğunu söyledi.

Böylece [0, 2], [2, 5], [5, 7.5], ... gibi aralıklar oluştu. Sonra komşu aralıklara $\chi^2$ testi uygulanır; sonuç eşikten küçükse iki aralık birleştirilir. Derste ara adımlar gösterilmedi; algoritmanın belli bir süre çalıştırıldığı varsayılarak üç test yapıldı.

### 10.3 Test 1: [7.5, 8.5] ve [8.5, 10]

[7.5, 8.5] aralığında yalnız 8 değeri var ve birinci sınıfa ait. [8.5, 10] aralığında yalnız 9 değeri var ve o da birinci sınıfa ait (ekrandan, 02:20:00).

| | Sınıf 1 | Sınıf 2 | Toplam |
|---|---|---|---|
| [7.5, 8.5] | 1 | 0 | $R_1=1$ |
| [8.5, 10] | 1 | 0 | $R_2=1$ |
| Toplam | $C_1=2$ | $C_2=0$ | $N=2$ |

Beklenen frekanslar:

- $E_{11}=\frac{R_1C_1}{N}=\frac{1\cdot 2}{2}=1$
- $E_{12}=\frac{R_1C_2}{N}=\frac{1\cdot 0}{2}=0$
- $E_{21}=\frac{1\cdot 2}{2}=1$
- $E_{22}=\frac{1\cdot 0}{2}=0$

Burada bir sorun var: $\chi^2$ formülünde $E_{ij}$ paydadadır ve sıfır olması sıfıra bölme hatası üretir. Bu yüzden beklenen frekansı sıfır çıkan gözlere olabildiğince küçük bir değer (0.1 ya da 0.01 gibi) atanır. Derste 0.1 alındı. Bu sorun daha çok başlangıç adımlarında çıkar; ilerleyen adımlarda kalmaz.

$$\chi^2=\frac{(1-1)^2}{1}+\frac{(0-0.1)^2}{0.1}+\frac{(1-1)^2}{1}+\frac{(0-0.1)^2}{0.1}=0+0.1+0+0.1=0.2$$

Eşik değer, serbestlik derecesi $d=1$ için ki-kare dağılım tablosundan seçilen 2.706'dır; örnek boyunca bu eşik kullanıldı. $0.2<2.706$ olduğu için slayttaki sonuç şuydu: aralıkların göreli sınıf frekansları arasında anlamlı bir fark yoktur ve seçilen aralıklar birleştirilebilir. Yeni aralık [7.5, 10] olur.

### 10.4 Test 2: [0, 7.5] ve [7.5, 10]

Birkaç birleştirmeden sonra elde [0, 7.5] ve [7.5, 10] aralıkları olduğu varsayıldı. [0, 7.5] aralığında 1, 3 ve 7 değerleri var; [7.5, 10] aralığında 8 ve 9 var. Hoca tabloyu öğrencilerle birlikte doldurdu (ekrandan, 02:30:00):

| | Sınıf 1 | Sınıf 2 | Toplam |
|---|---|---|---|
| [0, 7.5] | 2 | 1 | $R_1=3$ |
| [7.5, 10] | 2 | 0 | $R_2=2$ |
| Toplam | $C_1=4$ | $C_2=1$ | $N=5$ |

Beklenen frekanslar (ara adım eklendi): $E_{11}=\frac{3\cdot 4}{5}=2.4$, $E_{12}=\frac{3\cdot 1}{5}=0.6$, $E_{21}=\frac{2\cdot 4}{5}=1.6$, $E_{22}=\frac{2\cdot 1}{5}=0.4$.

$$\chi^2=\frac{(2-2.4)^2}{2.4}+\frac{(1-0.6)^2}{0.6}+\frac{(2-1.6)^2}{1.6}+\frac{(0-0.4)^2}{0.4}=0.0667+0.2667+0.1+0.4\approx 0.834$$

$0.834<2.706$ olduğu için aralıklar birleştirilir ve [0, 10] aralığı elde edilir. Bu, baştaki sezgisel beklentiyle uyumludur.

### 10.5 Test 3: [0, 10] ve [10, 42]

Algoritmanın bir süre daha çalıştığı ve [0, 10] ile [10, 42] aralıklarının oluştuğu varsayıldı. Sınıf dağılımına bakılırsa [0, 10] daha çok birinci sınıfın, [10, 42] daha çok ikinci sınıfın örneklerini içerir; bu yüzden birleştirilmemeleri beklenir.

Tablo (ara adım eklendi): [0, 10] aralığında 1, 3, 7, 8, 9 değerleri var (sınıf 1: 4, sınıf 2: 1); [10, 42] aralığında 11, 23, 37, 39 var (sınıf 1: 1, sınıf 2: 3).

| | Sınıf 1 | Sınıf 2 | Toplam |
|---|---|---|---|
| [0, 10] | 4 | 1 | 5 |
| [10, 42] | 1 | 3 | 4 |
| Toplam | 5 | 4 | 9 |

Beklenen frekanslar: $E_{11}=25/9\approx 2.778$, $E_{12}=E_{21}=20/9\approx 2.222$, $E_{22}=16/9\approx 1.778$. Buradan $\chi^2\approx 2.72$ bulunur.

> **Ders sonrası not:** Altyazıda sonuç "0.72" diye geçiyor; aynı cümlede değerin eşikten büyük olduğu söyleniyor. Tablodan python ile hesaplanan değer 2.7225'tir ve 2.706 eşiğinin biraz üstündedir. "0.72" büyük olasılıkla "2.72"nin yanlış yazılmış halidir.

Sonuç eşikten büyük olduğu için slayttaki yorum şuydu: iki aralık arasında anlamlı bir fark vardır (significant differences between two intervals exist) ve birleştirme önerilmez (merging is not recommended).

**Soru (bir öğrenci):** Eşik değeri 2.706'yı nasıl belirledik? **Cevap:** Ki-kare dağılımında serbestlik derecesi 1 seçildiğinde tablodan alınan bir değerdir. Çalışmaya göre farklı bir değer de seçilebilir.

> **Ek bilgi (derste anlatılmadı):** 2.706, serbestlik derecesi 1 olan ki-kare dağılımında yaklaşık yüzde 90 güven düzeyine (0.10 anlamlılık düzeyine) karşılık gelen kritik değerdir. İki sınıflı bir 2×2 tabloda serbestlik derecesi $(2-1)(2-1)=1$'dir.

## 11. Aykırı değer analizi: mesafe tabanlı yöntem

Önceki derste aykırı değer analizi için boxplot analizi görülmüştü (ekrandan, 02:35:00). Boxplot tek değişkenli (univariate) bir çözümdür: her öz nitelik birbirinden bağımsız, tek tek değerlendirilir. Bu derste iki teknik daha eklendi: çok değişkenli (multivariate) ve mesafe tabanlı (distance-based) bir yöntem ile ortalama değer ve varyansa dayanan bir yöntem.

Mesafe tabanlı yöntem örnekler arasındaki uzaklığı hesapladığı için çok değişkenlidir; her öz nitelik için ayrı ayrı çalıştırılmaz.

### 11.1 Problem

İki boyutlu örneklerden oluşan X veri seti (ekrandan, 02:40:00):

$$X=\{(2,4),(3,2),(1,1),(4,3),(1,6),(5,3),(4,2)\}$$

a) Eşik mesafe 3 ($d\ge 3$) ise mesafe tabanlı teknikle aykırı değerleri bulun. Bir örneğe mesafesi 3 ya da daha büyük olan örnekler onun uzak komşusu (non-neighbor) sayılır. Bir de eşik oranı (threshold fraction) p vardır: bir örneğin uzak komşu sayısı 4 ya da daha fazlaysa, uzak komşusu çok olduğu için bu örnek aykırı değer kabul edilir.

### 11.2 Örneklerin düzlemdeki yeri

Örnekler düzleme yerleştirildi ve bir tabloya yazıldı (ekrandan, 02:45:00):

| Örnek | x | y |
|---|---|---|
| S1 | 2 | 4 |
| S2 | 3 | 2 |
| S3 | 1 | 1 |
| S4 | 4 | 3 |
| S5 | 1 | 6 |
| S6 | 5 | 3 |
| S7 | 4 | 2 |

### 11.3 Mesafe matrisi

7×7'lik bir mesafe matrisi kurulur. Matris simetrik olduğu için yalnız ana köşegen ve üstü hesaplanır. Örneğin $D_{12}$ için x'ler arasındaki fark 1, y'ler arasındaki fark 2'dir: $D_{12}=\sqrt{1^2+2^2}=\sqrt5$. $D_{13}$ için farklar 1 ve 3'tür: $D_{13}=\sqrt{10}$.

Tahtadaki matris (ekrandan, 02:50:00):

| | S1 | S2 | S3 | S4 | S5 | S6 | S7 |
|---|---|---|---|---|---|---|---|
| S1 | 0 | $\sqrt5$ | $\sqrt{10}$ | $\sqrt5$ | $\sqrt5$ | $\sqrt{10}$ | $\sqrt8$ |
| S2 | | 0 | $\sqrt5$ | $\sqrt2$ | $\sqrt{20}$ | $\sqrt5$ | 1 |
| S3 | | | 0 | $\sqrt{13}$ | 5 | $\sqrt{20}$ | $\sqrt{10}$ |
| S4 | | | | 0 | $\sqrt{18}$ | 1 | 1 |
| S5 | | | | | 0 | 5 | 5 |
| S6 | | | | | | 0 | $\sqrt2$ |
| S7 | | | | | | | 0 |

Matris python ile kontrol edildi ve tahtadaki değerlerle aynı çıktı.

### 11.4 Uzak komşuların sayılması

Her örnek için mesafesi 3 ya da daha büyük olan komşular sayılır. Bir örneğin satırına ve sütununa birlikte bakmak gerekir.

- **S1:** $\sqrt{10}\approx 3.16$ iki kez geçiyor (S3 ve S6); uzak komşu sayısı 2. Öğrenciler de 2 dedi. Toplam 7 örnek var; kendisi ve 2 uzak komşu dışında 4 yakın komşusu olduğu için aykırı değer değildir.
- **S2:** Yalnız $\sqrt{20}$ (S5) eşiği geçiyor; uzak komşu sayısı 1. Öğrenciler 1 dedi. Yakın komşu sayısı 5 olduğu için aykırı değer değildir.
- **S3:** $\sqrt{10}$ (S1), $\sqrt{13}$ (S4), 5 (S5), $\sqrt{20}$ (S6), $\sqrt{10}$ (S7); uzak komşu sayısı 5. $5\ge 4$ olduğu için **S3 aykırı değerdir**.

Ders sonunda bir öğrenci, S3'ten sonra S4, S5 ve diğerlerine de devam edilip edilmediğini sordu. Hoca aynı işlemin diğer örnekler için de yapıldığını, bir aykırı değerin daha çıkacağını söyleyip hangisi olduğunu sordu. Cevap S5 oldu: S5'in de uzak komşu sayısı 5'tir.

Python ile tüm örnekler için sayılan uzak komşu sayıları: S1: 2, S2: 1, S3: 5, S4: 2, S5: 5, S6: 3, S7: 2. Buna göre aykırı değerler S3 ve S5'tir.

### 11.5 Yöntemin değerlendirmesi

Yöntemin zor tarafı eşiklerin seçimidir: mesafe eşiğinin (burada 3) ve komşu sayısı eşiğinin neye göre seçileceği önceden veri hakkında bilgi sahibi olmayı gerektirir. Buna karşın tüm öz nitelikleri birlikte değerlendirdiği için tercih edilen, çok değişkenli bir yöntemdir ve bu açıdan boxplot analizine göre avantajlıdır.

Hoca, uzak komşular yerine yakın komşuların sayıldığı bir kural da konabileceğini söyledi. Teknik mesafeye dayalı bir yöntem olarak anlaşılmalı; hangi mesafe eşiğinin alınacağı, yakın mı uzak mı komşuların sayılacağı yapılan çalışmaya göre uyarlanabilir.

## 12. Aykırı değer analizi: ortalama ve varyans yöntemi

Üçüncü yöntem ortalama değer ve varyansa dayanır ve tek değişkenlidir: her öz nitelik ayrı ayrı değerlendirilir. Aynı veri seti üzerinde uygulandı.

Her öz nitelik için ortalama ve standart sapma hesaplanır (hoca örneklem için $\sigma$ yerine $s$ yazmanın daha doğru olduğunu belirtti):

- $m_x=2.85$, $m_y=3$
- $s_x=1.57$, $s_y=1.63$

Bir değer ortalamanın 2 standart sapma yakınında, yani $[m-2s,\ m+2s]$ aralığındaysa normal kabul edilir; bu aralığın dışındaysa aykırı değerdir.

X için: $m_x-2s_x=-0.29$ ve $m_x+2s_x\approx 5.99$. x değerleri arasında negatif değer yok, en büyük değer 5'tir; bu aralığı aşan değer olmadığı için x öz niteliğinde aykırı değer yoktur. Aynı işlem y için tekrarlandığında da aykırı değer çıkmaz.

Python ile kontrol: $m_x=2.857$, $s_x=1.574$, aralık $[-0.29,\ 6.00]$; $m_y=3$, $s_y=1.633$, aralık $[-0.27,\ 6.27]$. En büyük y değeri 6 olduğu için y'de de aykırı değer yoktur.

Mesafe tabanlı yöntem S3 ve S5'i aykırı bulurken bu yöntem hiç aykırı değer bulmadı. Hoca her yöntemin kendi parametreleriyle farklı sonuç verebileceğini, bunun beklenen bir durum olduğunu ve sorun olmadığını belirtti.

## 13. Örnek Sorular

### Soru 1: Hangi öz nitelik daha ayırt edici? (ekrandan, 00:35:00)

İki sınıflı (A, B) ve iki öz nitelikli (X, Y) veri: A = (0.3, 0.7), (0.6, 0.6), (0.5, 0.5); B = (0.2, 0.9), (0.7, 0.7), (0.4, 0.9). Sınıf ortalaması ve varyansı yöntemiyle hangi öz nitelik seçilmelidir?

> **Çözüm (derste verildi):** $TEST=|mean(A)-mean(B)|/\sqrt{var(A)/n_1+var(B)/n_2}$. Y için $|0.6-0.833|/\sqrt{0.01/3+0.013/3}\approx 2.66$. X için ortalamalar 0.4667 ve 0.4333 olduğundan test değeri çok küçüktür (doğru varyansla yaklaşık 0.196). Eşik 0.5 alınırsa Y seçilir, X indirgeme adayıdır.

### Soru 2: Benzerlik matrisinin yarısı (derste sözlü, 01:21:01)

Kategorik veriden kurulan benzerlik matrisinin ana köşegen altındaki yarısı neden doldurulmaz?

> **Çözüm (derste verildi):** $S_{ij}=S_{ji}$ olduğu için matris simetriktir; üst üçgen yeterlidir.

### Soru 3: Entropi hesapları (ekrandan, 01:30:00)

a) İki sınıf için $p_1=p_2=1/2$ ise entropi nedir? b) $p_1=1$, $p_2=0$ ise? c) Dört sınıfın her birinin olasılığı $1/4$ ise?

> **Çözüm (derste verildi):** a) 1 bit, b) 0, c) 2 bit.

### Soru 4: Farkı en küçük öz nitelik (derste sözlü, 01:39:00)

Entropiyle sıralamada, çıkarıldığında entropi farkını en küçük yapan öz nitelik neden en az değerli kabul edilir?

> **Çözüm (derste verildi):** O öz nitelik çıkarıldığında verinin entropisi, yani örnekler arası benzerlik yapısı neredeyse değişmez; öz nitelik verinin ana formuna katkı yapmıyordur.

### Soru 5: ChiMerge (ekrandan, 01:55:00 ve 02:30:00)

Sıralı F değerleri 1, 3, 7, 8, 9, 11, 23, 37, 39, 45, 46, 59 ve sınıfları 1, 2, 1, 1, 1, 2, 2, 1, 2, 1, 1, 1'dir. Eşik 2.706 iken a) [7.5, 8.5] ile [8.5, 10], b) [0, 7.5] ile [7.5, 10], c) [0, 10] ile [10, 42] birleştirilebilir mi?

> **Çözüm (derste verildi):** a) $\chi^2=0.2$ (sıfır beklenen frekanslar 0.1 alınarak), birleşir. b) $\chi^2\approx 0.834$, birleşir. c) $\chi^2\approx 2.72>2.706$, birleştirme önerilmez.

### Soru 6: Mesafe tabanlı aykırı değer (ekrandan, 02:40:00)

$X=\{(2,4),(3,2),(1,1),(4,3),(1,6),(5,3),(4,2)\}$ için $d\ge 3$ olan komşular uzak komşu sayılıyor ve uzak komşu sayısı 4 ya da daha fazla olan örnek aykırı kabul ediliyor. Aykırı değerleri bulun.

> **Çözüm (derste verildi):** Uzak komşu sayıları S1: 2, S2: 1, S3: 5 olarak derste sayıldı; S5 için 5 bulundu. Python ile tümü: S4: 2, S6: 3, S7: 2. Aykırı değerler S3 ve S5'tir.

### Soru 7: Ortalama ve varyans yöntemi (derste sözlü, 02:55:00)

Aynı veri setinde $m\pm 2s$ ölçütüyle aykırı değer var mı?

> **Çözüm (derste verildi):** X için aralık $[-0.29, 5.99]$, Y için yaklaşık $[-0.27, 6.27]$ (Y aralığı python ile hesaplandı); tüm değerler aralık içinde, aykırı değer yok.

## Dersin Toparlaması

Bu derste veri indirgemenin üç boyutu (öz nitelik, örnek, değer) ve amaçları ele alındı. Öz nitelik indirgemede seçim ve birleştirme ayrımı yapıldı. Seçim için iki teknik görüldü: sınıf etiketli veride sınıf ortalaması ve varyansına dayanan test değeri (supervised) ve sınıf etiketi olmayan veride benzerlik matrisinden hesaplanan entropiyle geriye doğru sıralama (unsupervised). Bu sırada Öklit ve normalize Öklit mesafesi, kategorik benzerlik ve entropi kavramları tekrar edildi. Değer indirgeme için ChiMerge algoritması anlatıldı ve ki-kare testiyle komşu aralıkların nasıl birleştirildiği bir örnekle gösterildi. Son olarak önceki derste başlanan aykırı değer analizine mesafe tabanlı (çok değişkenli) ve ortalama-varyans tabanlı (tek değişkenli) iki yöntem eklendi.

Öz nitelik birleştirme başlığı altındaki temel bileşen analizi (PCA) ise öz değer ve öz vektörlerle birlikte, kapsamlı bir örnek üzerinden sonraki derste anlatılacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
