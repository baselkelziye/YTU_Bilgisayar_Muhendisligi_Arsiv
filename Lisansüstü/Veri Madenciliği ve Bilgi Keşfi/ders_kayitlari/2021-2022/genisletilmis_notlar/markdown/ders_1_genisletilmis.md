# Ders 1 Genişletilmiş Notu: Veri İndirgeme: Boyutlar, Öz Nitelik Seçimi ve Entropi Tabanlı Sıralamaya Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri Ön İşlemenin Tekrarı
- 2. Aykırı Değer Analizi ve Kutu Grafiği
- 3. Veri İndirgemeye Giriş
- 4. Büyük Veri Setlerinin Boyutları
- 5. Veri İndirgeme Neden Gerekli?
- 6. Öz Nitelik İndirgemenin İki Yolu
- 7. Ortalama ve Varyansa Dayalı Öz Nitelik Seçimi
- 8. Sayısal Örnek: X mi, Y mi?
- 9. Entropi Tabanlı Öz Nitelik Sıralamaya Giriş
- 10. Benzerlik, Uzaklık ve Normalize Öklit Uzaklığı
- Örnek Sorular

## 1. Veri Ön İşlemenin Tekrarı

Ders, önceki derste başlanan veri ön işleme (data preprocessing) konusunun kısa bir tekrarıyla açıldı. Verinin yapısı ve sayısal (nümerik) ile kategorik veri türleri konuşulmuştu. Ham veride çeşitli sorunlar olabilir ve bu sorunların üstesinden gelmek için belirli işlem adımları uygulanır.

Tekrar edilen başlıklar şunlardı:

- **Normalizasyon:** Özellikle sayısal veri için çok önemli bir adım; farklı normalizasyon yöntemleri görülmüştü.
- **Veri yumuşatma (data smoothing):** Yöntemi ve çeşitleri.
- **Yeni öz nitelik türetme:** Ham verinin dönüştürülmesinde, farklar ve oranlar üzerinden yeni öz nitelikler türetilebilir. Bu bir öz nitelik çıkarma tekniği gibi de düşünülebilir. Örnek olarak vücut kitle indeksi (Body Mass Index) verilmişti.
- **Eksik veri:** Eksik değerlerin tamamlanması ve giderilmesi için kullanılan teknikler.
- **Zamana bağlı veri:** Bu tür verinin nasıl işlenebileceği.
- **Aykırı değer analizi:** Verinin yapısına ve doğasına uymayan değerlerin tespit edilip veri setinden temizlenmesi.

## 2. Aykırı Değer Analizi ve Kutu Grafiği

Aykırı değer (outlier) analizinde kullanılan tekniklerden biri kutu grafiği (boxplot) tekniğidir. İzlenen yol şöyledir:

- Veri seti sıralanır.
- Sıralı dizinin ortanca elemanı, yani medyan $M$ bulunur.
- Veri medyana göre iki parçaya ayrılır: medyandan küçükler bir diziye, büyükler başka bir diziye alınır.
- Bu iki dizinin her birinin medyanı yeniden hesaplanır; bunlara $Q_1$ ve $Q_3$ denir.
- Sıralı dizinin en küçük ve en büyük elemanları da bilindiğine göre veri beş sayıyla özetlenebilir.

Slayttaki tanımlar (ekrandan, 00:10:00):

- **Çeyrekler:** $Q_1$ (25. yüzdelik), $Q_3$ (75. yüzdelik).
- **Çeyrekler açıklığı:** $IQR = Q_3 - Q_1$.
- **Beş sayılık özet:** min, $Q_1$, $M$, $Q_3$, max.
- **Kutu grafiği:** Kutunun uçları çeyreklerdir, medyan işaretlenir, bıyıklar çizilir ve aykırı değerler tek tek gösterilir.
- **Aykırı değer:** Genellikle $1.5 \times IQR$'dan daha yüksek ya da daha düşük olan değer. Yaygın kural: üçüncü çeyreğin en az $1.5 \times IQR$ üstünde ya da birinci çeyreğin en az $1.5 \times IQR$ altında kalan değerler şüpheli aykırı değer sayılır.

Hoca, 1.5 katsayısının değişebileceğini, istenirse 1 ya da 2 de kullanılabileceğini, derste 1.5 kullanılacağını söyledi. Çizilen şekilde ortadaki çizgi medyanı, kutunun üst çizgisi $Q_3$'ü, alt çizgisi $Q_1$'i gösterir; minimum ve maksimum değerlerin bu sınırlar içinde olup olmadığına bakılarak aykırı değer analizi yapılır.

> **Ders sonrası not:** Altyazıda $Q_1$ için "%75. eleman" denmiş görünüyor; slayta göre $Q_1$ 25. yüzdelik, $Q_3$ 75. yüzdeliktir. Bu karışıklık büyük olasılıkla ses tanıma kaynaklıdır.

Kutu grafiği analiziyle ilgili iki yöntem daha sayısal bir problem üzerinden tahtada anlatılacağı için bu derste tamamlanmadı.

## 3. Veri İndirgemeye Giriş

Veri madenciliğinde amaç odaklı veri toplanır: doğal dil işleme problemi, müşteri kaybı (churn) analizi ya da e-postaların spam olup olmadığını tespit etme gibi. Bütün bu çalışmalarda konuya girdi olabilecek parametreler belirlenir ve bunlar öz nitelik olarak veri setine eklenir. Fakat bazı uygulamalarda öz nitelik sayısı çok fazla olabilir; örneğin bir churn analizinde her örnek için 150'ye yakın öz nitelik üretilebilir.

Üretilen öz niteliklerin hepsi sınıfı belirlemede gerçekten etkili midir? Buna karar verip önemsiz olanları veri setinden elemek gerekir. Bu yüzden veri indirgeme (data reduction) denince akla ilk gelen, öz nitelikleri azaltmaktır.

Bölümün hedefleri slaytta şöyle sıralanmıştı (ekrandan, 00:15:00):

- Öz niteliklere, örneklere (cases) ve değerlere dayalı boyutluluk farkını ve değer indirgeme tekniklerini tanımak.
- Veri madenciliği sürecinin ön işleme aşamasında veri indirgemenin avantajlarını açıklamak.
- İlgili istatistiksel yöntemlerle öz nitelik seçimi ve öz nitelik birleştirmenin temel ilkelerini anlamak.
- Öz nitelik sıralama için entropi tabanlı tekniği ve temel bileşen analizini uygulamak ve karşılaştırmak.
- Ayrık değerlerin indirgenmesi için ChiMerge ve bin tabanlı tekniklerin ilkelerini anlamak ve uygulamak.
- İndirgemenin artımlı (incremental) ve ortalama örneklere dayandığı yaklaşımları ayırt etmek.

Hoca, sınıf etiketi varsa ve yoksa farklı tekniklerin kullanıldığını, etiketsiz veride entropi tabanlı tekniklerin devreye girdiğini, ayrıca ChiMerge tekniğiyle sayısal bir verinin aralıklarla ifade edilen bir veriye dönüştürülebileceğini söyledi. Kapsamı geniş olan bu konu yaklaşık iki hafta sürecek.

## 4. Büyük Veri Setlerinin Boyutları

"Büyük veri setlerinin boyutları" denince söz edilen boyut nedir? Öz niteliklerin sayısı bir boyuttur; veri içindeki örnek (sample) sayısı da bir boyuttur. Ön işlenmiş bir veri setinde üç boyuttan söz edilir:

- **Öz nitelikler:** Tablonun sütunları.
- **Örnekler:** Tablonun satırları.
- **Değerler:** Her örneğin ilgili öz nitelik için aldığı değer.

Örneğin bir hastanedeki hastaları gösteren bir veri setinde her satıra bir hasta yerleştirilir; her satır bir örnektir. Her hastanın tetkik sonuçları ayrı sütunlara yazılır; bunlar öz niteliklerdir. Tablonun hücrelerinde de belirli değerler bulunur.

Veri indirgeme bu üç alanda da yapılabilir. Ancak yaygın olan öz nitelik indirgemedir. Örnek sayısını azaltmaya çok başvurulmaz; çok tutarsız veriler ya da çok sayıda örnek varsa kullanılabilir. Öz nitelikleri azaltmanın gerekçesi şudur: Değersiz, sonuca götürmeyen parametrelerin veri setinde bulunması işi gereksiz yere uzatır; bunların çıkarılması işin daha hızlı yapılmasını sağlar.

Hoca güzel bir örnek verdi: Boy ve kilonun tutulduğu bir sağlık veri setinde bu iki öz niteliği ayrı ayrı kullanmak yerine bunlardan üretilmiş vücut kitle indeksini tek başına kullanmak çok daha iyi bir gösterge olabilir. İki öz nitelik bire, tek bir sayıya düşürüldüğü için bu da bir veri indirgemedir.

## 5. Veri İndirgeme Neden Gerekli?

Öz nitelik, değer ya da örnek azaltmanın avantajları slaytta üç başlıkta verildi (ekrandan, 00:20:00). Satır, sütun ya da değer silme gibi işlemlerle neyin kazanılıp neyin kaybedildiği şu parametrelerle değerlendirilir:

- **Hesaplama süresi (computing time):** Daha basit veri, daha hızlı işlenebilir veri demektir; böylece daha hızlı sonuç alınır.
- **Tahmin/betimleme doğruluğu (predictive/descriptive accuracy):** Çoğu veri madenciliği modeli için baskın ölçüdür. Daha ayırt edici öz nitelikler kullanılarak daha güvenilir, başarımı daha yüksek modeller üretilir. Gereksiz öz nitelikler modeli hedeften saptırabilir.
- **Veri madenciliği modelinin gösterimi (representation):** Çok öz nitelikli bir veriyi ifade etmek ve görselleştirmek zordur. Veriyi sadeleştirip yalnız önemli öz nitelikleri bırakmak, onu daha anlaşılır ve kolay görselleştirilebilir hale getirir. Slayta göre gösterimin sadeliği artarsa doğrulukta görece küçük bir düşüş kabul edilebilir.

## 6. Öz Nitelik İndirgemenin İki Yolu

İndirgeme önce öz nitelikler tarafında yapılacak. Öz nitelik indirgeme iki şekilde yapılabilir.

### 6.1 Öz nitelik seçimi

Etiketli bir veri setinde 10 öz nitelik olduğunu varsayalım. Bu öz nitelikler incelenerek hangilerinin sınıflamada daha etkin olduğuna karar verilir ve 10 öz nitelik arasından en başarılı 4 ya da 5 tanesi seçilir. Yani mevcut öz nitelikler arasından en ayırt edici olanlar seçilir.

### 6.2 Öz nitelik birleştirme

Öz nitelik birleştirmede (feature composition) öz nitelikler birleştirilerek yeni öz nitelikler türetilir ve bunlardan sonuca götürecek en başarılı olanlar seçilir. Bu şöyle de düşünülebilir: Üç öz nitelik varsa değerlendirme üç boyutlu bir uzayda yapılır. Bu uzaydaki koordinat sistemi farklı bir koordinat sistemine taşınarak veri daha anlaşılır ve daha ayrıştırılabilir bir forma getirilir. Bunun için temel bileşen analizi (Principal Component Analysis, PCA) kullanılır. PCA bir dönüşüm yapar; bu dönüşüm daha ayrıştırıcı öz nitelikleri belirlemede yol gösterir. PCA'nın ayrıntısı sonraki derste anlatılacak.

### 6.3 Etiketli ve etiketsiz veri

Öz nitelik indirgemede gözetimli (supervised) ve gözetimsiz (unsupervised) çözümler vardır. Veri setinin etiketli ya da etiketsiz olması hangi yöntemin kullanılacağını belirler: etiketli veride ortalama-varyans modeli, etiketsiz veride entropi tabanlı sıralama.

## 7. Ortalama ve Varyansa Dayalı Öz Nitelik Seçimi

Öz nitelik seçiminin amacı, bütün öz nitelik kümesiyle karşılaştırılabilir veri madenciliği başarımı veren bir öz nitelik alt kümesi bulmaktır (ekrandan, 00:25:00). Olası tekniklerden biri ortalamaların ve varyansların karşılaştırılmasına dayanır. Bir öz niteliğin değer dağılımını özetlemek için ortalama ve varyans hesaplanır.

Bu yöntemde sınıf bilgisinin elimizde olduğu, yani bütün örneklerin hangi sınıfa ait olduğunun baştan bilindiği kabul edilir. Ortalama ve varyans hesaplanırken sınıf içi ortalamalara ve sınıf içi varyanslara bakılır.

Slayttaki diğer noktalar:

- Yöntemin temel zayıflığı, öz niteliğin dağılımının bilinmemesidir. Normal dağılım varsayılırsa istatistikler çok iyi çalışır, ama bu zayıf bir varsayım olabilir.
- Öz nitelik değerlerinin ortalamaları varyanslarıyla normalize edilir ve karşılaştırılır. Ortalamalar birbirinden uzaksa öz niteliğe ilgi artar, çünkü iki sınıfı ayırma potansiyeli vardır. Ortalamalar ayırt edilemiyorsa ilgi azalır.
- Sezgisel ve optimal olmayan bir yaklaşımdır, ama pek çok veri madenciliği uygulamasındaki pratik deneyimle tutarlıdır.

### 7.1 Test formülü

$A$ ve $B$ iki farklı sınıf için ölçülen öz nitelik değerlerinin kümeleri, $n_1$ ve $n_2$ de bu sınıfların örnek sayılarıdır (ekrandan, 00:30:00):

$$SE(A-B) = \sqrt{\frac{\mathrm{var}(A)}{n_1} + \frac{\mathrm{var}(B)}{n_2}}$$

$$\mathrm{TEST}: \quad \frac{|\mathrm{mean}(A) - \mathrm{mean}(B)|}{SE(A-B)} > \text{eşik değer}$$

Her öz nitelik için ayrı ayrı şu yapılır: $A$ sınıfındaki ve $B$ sınıfındaki örneklerin o öz nitelikteki varyansları ve ortalamaları hesaplanır. Kesrin payı iki sınıfın ortalamaları arasındaki uzaklıktır; bu uzaklık ne kadar büyükse öz niteliğin ayırt ediciliği o kadar yüksektir. Payda ise varyansların örnek sayılarına bölünüp toplanmasının karekökünü özetler. Bir sınıfın varyansı büyüdükçe payda büyür, skor küçülür; bu da öz niteliği değersizleştirir.

Hocanın tarif ettiği ölçüt: Test ifadesinin büyük çıkması için kesrin üstündeki sayının büyük, altındaki sayının küçük olması istenir. Skoru belirli bir eşiğin üstünde olan öz nitelikler seçilir.

> **Hocanın vurgusu:** Bu eşitlik not alınmalı: ortalamalar arasındaki uzaklık bölü $\sqrt{\mathrm{var}(A)/n_1 + \mathrm{var}(B)/n_2}$. Test skoru ne kadar büyükse öz nitelik o kadar değerli ve ayırt edicidir.

Hoca, $SE(A-B)$ adındaki "$A-B$"nin bir çıkarma işlemi olmadığını, $A$ ile $B$'nin varyanslarını birlikte gösteren ifadenin adı olduğunu ayrıca belirtti.

## 8. Sayısal Örnek: X mi, Y mi?

### 8.1 Veri seti

Ekranda küçük bir veri seti gösterildi. Öğrencilere kaç örnek olduğu soruldu; cevap 6 idi. Öz nitelik sayısı sorulduğunda cevap iki oldu: Slaytta "üç öz nitelikli veri seti" yazmasına rağmen son sütun $C$ sınıf etiketidir, bu yüzden iki sayısal öz nitelik ($X$ ve $Y$) vardır. Amaç, öz nitelik sayısını azaltmak için ikisinden hangisinin $A$ sınıfını $B$ sınıfından ayırmada daha etkin olduğuna karar vermektir.

<!-- BELİRSİZ: veri setinin satır satır tablosu karelerde görünmüyor; aşağıdaki sınıf bazlı değerler örnek slaytından alındı. -->

### 8.2 Sınıflara ayırma ve gözle inceleme

Her öz nitelik için $A$ sınıfına ait örneklerin değerleri bir yere, $B$ sınıfına ait üç örneğin değerleri başka bir yere yazılır (ekrandan, 00:35:00):

| Küme | Değerler | Ortalama | Varyans (slayt) |
|---|---|---|---|
| $X_A$ | 0.3, 0.6, 0.5 | 0.4667 | 0.0233 |
| $X_B$ | 0.2, 0.7, 0.4 | 0.4333 | 0.6333 |
| $Y_A$ | 0.7, 0.6, 0.5 | 0.6 | 0.01 |
| $Y_B$ | 0.9, 0.7, 0.9 | 0.833 | 0.0133 |

Hoca önce gözle incelemeyi önerdi. Bir $X$ ekseni çizip değerleri sıralı yazarsak: 0.2 $B$, 0.3 $A$, 0.4 $B$, 0.5 $A$, 0.6 $A$, 0.7 $B$. $A$ ve $B$ örnekleri iç içe geçmiştir; $X$ değerlerine bakarak $A$'yı $B$'den kolayca ayıramayız. Nitekim iki sınıfın $X$ ortalamaları (0.4667 ve 0.4333) birbirine çok yakındır.

$Y$ için ise $A$ sınıfının değerleri 0.5 ile 0.7 arasında, $B$ sınıfının değerleri 0.7 ile 0.9 arasındadır; iç içe geçmemişlerdir. Ortalamalar 0.6 ve 0.833'tür, aradaki fark çok daha büyüktür. Gözle inceleme $Y$'nin daha etkin olduğunu söyler; şimdi bunu matematiksel model de doğrulamalıdır.

### 8.3 Test skorlarının hesabı

Slayttaki hesap (ekrandan, 00:40:00):

$$SE(X_A - X_B) = \sqrt{0.0233/3 + 0.6333/3} = 0.4678$$

$$SE(Y_A - Y_B) = \sqrt{0.01/3 + 0.0133/3} = 0.0875$$

$$\mathrm{TEST}_X = |0.4667 - 0.4333| / 0.4678 = 0.0735 < 0.5$$

$$\mathrm{TEST}_Y = |0.6 - 0.8333| / 0.0875 = 2.6667 > 0.5$$

Eşik değer 0.5 alınırsa $X$ eşiğin altında kalır. Slayttaki yoruma göre $X$, ortalamaları birbirine yakın olduğu ve test skoru eşiğin altında kaldığı için indirgeme adayıdır; $Y$ ise eşiğin belirgin biçimde üstündedir ve iki sınıfı ayırt etme potansiyeli olduğu için indirgeme adayı değildir.

> **Ders sonrası not:** Slayttaki $\mathrm{Var}(X_B) = 0.6333$ değeri hatalıdır; $\{0.2, 0.7, 0.4\}$ kümesinin örneklem varyansı (paydası $n-1$) $0.0633$'tür (python ile kontrol edildi). Doğru değerle $SE(X_A - X_B) = \sqrt{0.0233/3 + 0.0633/3} \approx 0.1700$ ve $\mathrm{TEST}_X \approx 0.196$ bulunur. Ayrıca slayttaki sayılarla bile $0.0334/0.4678 \approx 0.0714$ çıkar, 0.0735 değil. $Y$ için doğru değerler $SE \approx 0.0882$ ve $\mathrm{TEST}_Y \approx 2.646$'dır. Bu düzeltmeler kararı değiştirmez: $X$ yine 0.5'in altında, $Y$ yine çok üstündedir.

### 8.4 Eşik değer ve sıralama

Eşiği önceden koymak kolay değildir. Bu yüzden test skorları büyükten küçüğe sıralanır. Bu örnekte yalnız iki öz nitelik olduğu için fark çok açıktır: biri 2.66, öbürü 0.07. On öz nitelik olsaydı her biri için aynı test yapılır, skorlar sıralanır ve belli bir noktada kesilerek o noktanın altındaki öz nitelikler veri setinden silinirdi. Her öz nitelik için kendi sütunu doğrultusunda $A$ ve $B$ sınıfına ait örnekler ayrılıp test aynı şekilde uygulanır.

**Soru:** Ortalamalar birbirine yakın olduğu halde varyanslar çok farklıysa ne yapılır?
**Cevap:** Bunu test sonucu söyler. Karar gözle değil matematiksel modelle verilir; model varyansı da hesaba kattığı için öz nitelikler arasında sıralama yapmaya imkan verir.

**Soru:** Bulunan 2.66 ya da 0.07 gibi değerlerin bir adı var mı?
**Cevap:** Bunlara test skoru denir. Ortalamalar arasındaki farkın varyanslara dayalı $SE$ ifadesine bölünmesiyle elde edilir ve sağ tarafta bir eşik değerle karşılaştırılır.

**Soru:** Eşik değeri belirlemek için farklı yöntemler var mı, yoksa skorlar sıralanıp ortalarda bir değer mi seçiliyor?
**Cevap:** Skorlar büyükten küçüğe sıralanır. Örneğin skorlar 2.66, 2.5, 2 diye gidip sonra 0.4'e düşüyorsa, birbirine benzer değerlerin büyük bir sıçrama yaptığı, aralığın büyüdüğü yere eşik konabilir. Bu karar, veri setleriyle uğraştıkça kazanılan deneyimle verilir.

## 9. Entropi Tabanlı Öz Nitelik Sıralamaya Giriş

Elimizde etiketsiz veri varsa ortalama-varyans modeli kullanılamaz, çünkü sınıf içi ortalama ve varyans hesaplanamaz. Alternatif çözüm, bir entropi ölçüsü kullanıp öz nitelikleri bununla sıralamaktır. Bu yöntemi konuşabilmek için önce entropinin ne olduğu, sonra entropinin ölçüleceği benzerlik (similarity) kavramı anlatılmalı; ardından tekniğin öz nitelik sıralamada nasıl kullanıldığı gösterilebilir.

Slayttaki ana fikirler (ekrandan, 00:45:00):

- Entropi ölçüsüne dayalı gözetimsiz öz nitelik seçimi ya da sıralama görece basit bir tekniktir, ama öz nitelik sayısı çok olduğunda karmaşıklığı ciddi biçimde artar.
- Temel varsayım, bütün örneklerin çıktı sınıfı olmadan öz nitelik değerlerinden oluşan vektörler olarak verilmesidir.
- Yaklaşım şu gözleme dayanır: İlgisiz (irrelevant) ya da gereksiz (redundant) bir öz niteliği ya da ikisini birden kümeden çıkarmak veri setinin temel özelliklerini değiştirmeyebilir.
- Amaç, olabildiğince çok öz nitelik çıkarırken örnekler arasındaki ayrım düzeyini hiç öz nitelik çıkarılmamış gibi korumaktır.
- Algoritma, iki $n$ boyutlu örnek arasındaki uzaklık $D$ ile ters orantılı bir benzerlik ölçüsü $S$'ye dayanır.

## 10. Benzerlik, Uzaklık ve Normalize Öklit Uzaklığı

### 10.1 Benzerlik ve uzaklığın ilişkisi

Benzerlik denince iki örneğin birbirine ne kadar benzediğini ölçmekten söz edilir. Sınıf etiketi olmayan bir veride yapılabilecek tek şey, örneklerin birbirine benzerliği üzerinden bir sonuç bulmaktır. Benzerliği hesaplamak için önce uzaklıktan söz etmek gerekir: Sayısal bir veri setinde iki örnek arasında örneğin Öklit uzaklığı ölçülür, sonra bu uzaklık $D$ bir dönüşümden geçirilerek benzerlik olarak ifade edilir.

Uzaklık ve benzerlik ters orantılı iki kavramdır.

> **Hocanın vurgusu:** İki örnek arasındaki uzaklık ne kadar azsa benzerlik o kadar çoktur. Uzaklığın küçük olması, benzerliğin büyük olması demektir.

Slayttaki tanım (ekrandan, 01:10:00): Uzaklık ölçüsü $D$ yakın örnekler için küçük (sıfıra yakın), birbirinden farklı çiftler için büyüktür (bire yakın). Öz nitelikler sayısalsa iki örneğin benzerliği şöyle tanımlanabilir:

$$S_{ij} = e^{-\alpha D_{ij}}$$

Burada $D_{ij}$, $x_i$ ve $x_j$ örnekleri arasındaki uzaklıktır; $\alpha$ şöyle ifade edilen bir parametredir:

$$\alpha = -\frac{\ln 0.5}{\bar{D}}$$

$\bar{D}$ veri setindeki örnekler arasındaki ortalama uzaklıktır; dolayısıyla $\alpha$ veriden belirlenir. Slayta göre başarılı bir pratik uygulamada sabit $\alpha = 0.5$ değeri kullanılmıştır. Bulunan $\alpha$ üstteki denklemde yerine yazılarak $i$ ve $j$ örnekleri arasındaki uzaklık bu iki örnek arasındaki benzerliğe çevrilir. Hoca, bu dönüşümün zorunlu olmadığını, farklı dönüşüm formüllerinin de kullanılabildiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** $\alpha = -\ln 0.5 / \bar{D}$ seçildiğinde, uzaklığı tam ortalama uzaklığa eşit olan iki örneğin benzerliği $e^{\ln 0.5} = 0.5$ olur. Yani ortalama uzaklık, benzerlik ölçeğinin ortasına denk getirilmiş olur ($-\ln 0.5 \approx 0.693$).

### 10.2 Veri seti bir matristir

$x_i$ ve $x_j$ iki örnektir; $i$ ve $j$ örnek numaralarıdır, $X$ ise veri setidir. Formülde $x_{i,k}$ ve $x_{j,k}$ yazdığı için veri seti iki boyutlu bir matris olarak düşünülmelidir: matrisin satırları örnekleri, sütunları öz nitelikleri gösterir. İlk indis satır numarası (örnek kimliği), ikinci indis $k$ sütun numarasıdır (öz nitelik). Örneğin $x_{1,3}$, birinci örneğin üçüncü öz niteliğinin değeridir.

### 10.3 Kategorik öz nitelikler

**Soru:** Bir örneğin öz nitelikleri arasında sayısal olmayan veriler varsa yakınlık ve uzaklık nasıl hesaplanır? Kodlayıp dönüştürmek mi gerekir?
**Cevap:** Veri seti tamamen kategorik öz niteliklerden oluşuyorsa benzerlik doğrudan hesaplanabilir; Hamming uzaklığı, Jaccard benzerliği gibi ölçüler vardır ve orada uzaklık hesaplanmaz. Bunlar yalnız bütün öz nitelikler kategorikken kullanılır. Veri setinde hem sayısal hem kategorik öz nitelikler varsa, örneğin gelir durumu low, medium, high gibi üç değer alıyorsa, one-hot encoding ile bu üç farklı değer (distinct value) birer yeni sütun olarak açılır ve veri sayısal hale getirilir.

### 10.4 Normalize Öklit uzaklığı

İki örnek $x_i$ ve $x_j$ arasındaki uzaklık $D_{ij}$, normalize Öklit uzaklığıyla hesaplanır (ekrandan, 01:15:00):

$$D_{ij} = \left[\sum_{k=1}^{n} \left(\frac{x_{ik} - x_{jk}}{\max_k - \min_k}\right)^2\right]^{1/2}$$

Burada $n$ boyut (öz nitelik) sayısı, $\max_k$ ve $\min_k$ ise $k$. boyutun normalizasyonunda kullanılan en büyük ve en küçük değerlerdir.

> **Ek bilgi (derste anlatılmadı):** Her boyuttaki farkın o boyutun değer aralığına bölünmesi, ölçeği büyük olan bir öz niteliğin (örneğin yaş) ölçeği küçük olanları (örneğin 0-1 arası bir oran) bastırmasını önler; böylece her farkın katkısı 0 ile 1 arasında kalır.

Kayıt bu noktada, hocanın bağlantısının kopmasıyla sona eriyor; entropi ölçüsünün tanımı ve öz nitelik sıralama algoritması bu kayıtta anlatılmadı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:35:00 ve 00:40:00): İki sınıflı ($A$, $B$), 6 örnekli bir veri setinde öz nitelik değerleri sınıflara göre $X_A = \{0.3, 0.6, 0.5\}$, $X_B = \{0.2, 0.7, 0.4\}$, $Y_A = \{0.7, 0.6, 0.5\}$, $Y_B = \{0.9, 0.7, 0.9\}$ olarak verilmiştir. Ortalama-varyans testini eşik 0.5 ile uygulayarak hangi öz niteliğin indirgeme adayı olduğunu bulun.

> **Çözüm (derste verildi, slayttaki hata düzeltildi):** Ortalamalar $\bar{X}_A = 0.4667$, $\bar{X}_B = 0.4333$, $\bar{Y}_A = 0.6$, $\bar{Y}_B = 0.8333$. Örneklem varyansları $0.0233$, $0.0633$, $0.01$, $0.0133$. $SE_X = \sqrt{0.0233/3 + 0.0633/3} \approx 0.1700$, $\mathrm{TEST}_X \approx 0.0333/0.1700 \approx 0.196 < 0.5$. $SE_Y = \sqrt{0.01/3 + 0.0133/3} \approx 0.0882$, $\mathrm{TEST}_Y \approx 0.2333/0.0882 \approx 2.646 > 0.5$. Sonuç: $X$ indirgeme adayıdır, $Y$ korunur. (Slaytta $\mathrm{Var}(X_B)$ 0.6333 yazıldığı için $\mathrm{TEST}_X = 0.0735$, $\mathrm{TEST}_Y = 2.6667$ verilmişti; karar aynıdır.)

**Soru 2** (derste sözlü, 00:30:13): Ekrandaki veri setinde kaç örnek ve kaç öz nitelik vardır?

> **Cevap (derste verildi):** 6 örnek ve 2 öz nitelik ($X$, $Y$); $C$ sütunu sınıf etiketidir, öz nitelik sayılmaz.

## Dersin Toparlaması

Bu derste veri ön işlemenin kısa tekrarı ve kutu grafiğiyle aykırı değer analizinin hatırlatılmasından sonra veri indirgeme konusuna girildi. Veri setinin üç boyutu (öz nitelik, örnek, değer), indirgemenin hesaplama süresi, doğruluk ve gösterim açısından kazandırdıkları anlatıldı. Öz nitelik indirgemenin iki yolu olan öz nitelik seçimi ve öz nitelik birleştirme (PCA) ayrıldı. Etiketli veri için ortalama-varyans testi formülüyle ve sayısal bir örnekle işlendi: ortalamaları uzak, varyansları küçük olan öz nitelik yüksek test skoru alır ve seçilir; eşik için skorlardaki büyük sıçrama kullanılabilir.

Etiketsiz veri için entropi tabanlı sıralamaya giriş yapıldı: uzaklık ile benzerlik arasındaki ters ilişki, $S_{ij} = e^{-\alpha D_{ij}}$ dönüşümü ve normalize Öklit uzaklığı tanımlandı. Entropi ölçüsünün kendisi ve sıralama algoritması, ayrıca temel bileşen analizi ve kutu grafiğine ilişkin iki ek yöntem sonraki derslere kaldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
