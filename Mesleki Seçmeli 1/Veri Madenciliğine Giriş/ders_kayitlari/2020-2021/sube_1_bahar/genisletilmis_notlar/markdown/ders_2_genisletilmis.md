# Ders 2 Genişletilmiş Notu: Veri Ön İşleme: Normalizasyon, Veri Yumuşatma, Eksik Veri, Zaman Serisi ve Boxplot ile Aykırı Değer Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin hedefleri
- 2. Ham verinin gösterimi: örnekler, öz nitelikler ve veri tipleri
- 3. Ham verinin özellikleri ve sorunları
- 4. Dönüşüm 1: Normalizasyon
- 5. Normalizasyon örneği
- 6. Dönüşüm 2: Veri yumuşatma (data smoothing)
- 7. Dönüşüm 3: Farklar ve oranlar
- 8. Eksik veri
- 9. Zamana bağlı veri
- 10. Aykırı değer analizi ve boxplot
- Örnek Sorular

## 1. Dersin hedefleri

Bu hafta veri madenciliğinde ön işleme (data preparation) konusu işlenir. Hoca anlatımı slaytlar ve çevrim içi bir beyaz tahta üzerinde yazıp çizerek yürütür. Slayttaki bölüm hedefleri şunlardır (ekrandan, 00:15:00):

- Ham ve büyük veri setlerinin temel gösterimlerini ve özelliklerini analiz etmek.
- Nümerik öz niteliklere farklı normalizasyon tekniklerini uygulamak.
- Öz nitelik dönüşümü dahil, veri hazırlamanın farklı tekniklerini tanımak.
- Eksik değerlerin giderilmesi için farklı yöntemleri karşılaştırmak.
- Zamana bağlı verinin tek tip gösterimi için bir yöntem kurmak.
- Aykırı değer tespiti için farklı yöntemleri karşılaştırmak.

Hoca nümerik veri için üç normalizasyon tekniğini birbirine göre avantajlarıyla anlatacağını, dönüşüm (transformation) işlemlerinden, eksik verinin giderilmesinden (elimination of missing values), zaman serisi verisinin düzenlenmesinden ve aykırı değer (outlier) tespitinden söz edeceğini belirtir. Zaman serisi bu dersin asıl konusu değildir, yalnız temel düzeyde ele alınır.

## 2. Ham verinin gösterimi: örnekler, öz nitelikler ve veri tipleri

### 2.1 Tablo yapısı

Veri madenciliğinde ilgilenilen veri bir tablo biçiminde gelir. Tablonun her satırı bir örneği (sample) gösterir. Önceki dersteki tıbbi veri setinde her satır bir hastanın şikayetlerini, bir sütun da alan uzmanının koyduğu teşhisi içeriyordu. Farklı kaynaklarda örnek yerine instance, case ya da tuple da denir; hepsi bir kaydı anlatır.

Her örneğin birkaç öz niteliği (feature) vardır; bazı kaynaklar attribute der. Bunlar eş anlamlıdır. Tıbbi örnekte hastaya sorulan her soru bir öz niteliktir. Tablonun her gözü, ilgili örneğin ilgili öz niteliğinde aldığı değeri gösterir. Bu değerler farklı veri tiplerinde olabilir.

### 2.2 Nümerik veri

Nümerik öz nitelik örnekleri bir insanın yaşı, bir aracın en yüksek hızı, bir şeyin uzunluğu, boy ve kilodur. Nümerik değerler iki ilişkiyi destekler:

- **Sıralama ilişkisi (order relation):** Biri diğerinden küçük ya da büyüktür denebilir (ör. iki kişinin yaşı).
- **Uzaklık ilişkisi (distance relation):** İki örneğin öz nitelik değerleri arasında uzaklık hesaplanabilir. Bu yalnız nümerik veri için yapılabilir.

### 2.3 Kategorik veri

Kategorik (slaytta "symbolic" diye de geçer) veri örnekleri bir otomobilin rengi, cinsiyet ve vatandaşlık bilgisidir. Kategorik değişkenler bu iki ilişkinin hiçbirini desteklemez. İki kategorik değer yalnız eşit ya da eşit değildir: yalnız eşitlik ilişkisi vardır (slayttaki örnek: Blue = Blue, Red ≠ Black) (ekrandan, 00:20:00). Aynı olma durumu benzerliği, farklı olma durumu benzemezliği gösterir ve benzerlik (similarity) hesabında kullanılır.

Veri setlerinde ve veri tabanlarında kategorik öz nitelikler bazen kodlarla tutulur. Slayttaki örnekte dört renk (black, blue, green, brown) için ikilik kodlar üretilmiştir; 1, 2, 3, 4 gibi onluk kodlar da olabilirdi. Kategorik bir değişkenin böyle sayısal bir kodla gösterilmesine dummy değişken denir. Bu kod yalnız bir kategoriyi temsil eder.

> **Hocanın vurgusu:** Tabloda sayı görmek, değişkenin nümerik olduğu anlamına gelmez. Kategoriyi temsil eden bu sayılar arasında uzaklık hesaplamak ya da büyüklük-küçüklük ilişkisi kurmak doğru değildir; yalnız eşitlik kontrol edilir. Her öz niteliğin açıklaması okunup incelenmelidir.

### 2.4 Sürekli ve kesikli değişkenler

Veri, nümerik ve kategorik ayrımı dışında sürekli (continuous) ve kesikli (discrete) değişken diye de sınıflandırılabilir. Kesikli değişkenler kendi içinde nominal ya da ordinal olabilir. Hoca bu iki slaytın ayrıntılı olduğunu, okunmasını tavsiye ettiğini ama derste üzerinde durmayacağını söyler.

> **Ek bilgi (derste anlatılmadı):** Nominal değişkenlerde değerler arasında sıra yoktur (ör. renk). Ordinal değişkenlerde bir sıra vardır ama aralıklar anlamlı değildir (ör. "düşük, orta, yüksek").

## 3. Ham verinin özellikleri ve sorunları

Kaynağından alınan veriye ham veri (raw data) denir. Veri madenciliği süreçlerine hazırlamak için önce bu verideki sorunlar giderilmelidir. Slayttaki sorunlar şunlardır (ekrandan, 00:25:00):

- **Eksik değerler (missing values):** Bir değer kaydedilmemiş ya da ölçülmemiş olabilir; tabloda boş gözler oluşur.
- **Bozulmalar (distortions):** Görülmesi beklenmeyen değerler.
- **Yanlış kayıt (misrecording):** Ör. 2 yazılacakken fazladan bir rakama basılıp 25 yazılması.
- **Yetersiz örnekleme (inadequate sampling):** Ör. hava sıcaklığı saatte bir ölçülmüş ama her 5 dakikada bir ölçülmesi gerekiyordu.

Slaytta ayrıca bu sorunların hiçbirini göstermeyen ham verinin şüphe uyandırması gerektiği yazar: verinin bu kadar temiz olmasının tek gerçek nedeni, analistten önce temizlenmiş ve ön işlenmiş olmasıdır (ör. doğru tasarlanmış bir veri ambarı).

İlginç bir nokta şudur: kullanılan yöntemlerin bazıları eksik gözler olsa da sorunsuz çalışır, bazı algoritmalarda ise boş gözler sorun yaratır. Bu yüzden kullanılan algoritmanın boşluklara duyarlı olup olmadığına bakılarak eksikler giderilir. Hoca, sorunların neden oluştuğu yerine veri madenciliği tarafında nasıl çözüleceğine odaklanacağını söyler.

## 4. Dönüşüm 1: Normalizasyon

### 4.1 Neden normalizasyon?

Tablodaki sütunlar $n$ öz nitelikten oluşan $n$ boyutlu bir uzay (n-dimensional space) tanımlar. Özellikle uzaklık temelli (distance based) tekniklerde nümerik veri tanımlı bir aralığa, ör. $[-1, 1]$ ya da $[0, 1]$ aralığına ölçeklenmelidir (ekrandan, 00:30:00). Örneğin yaş öz niteliği için bütün örneklerdeki en küçük ve en büyük yaşa bakılır ve bu aralık $[0, 1]$'e ölçeklenir.

Normalizasyon yapılmazsa, iki örnek arasında uzaklık ölçülürken değişim aralığı (range) büyük olan öz nitelikler ölçülen mesafeye baskın gelir. Hocanın örneği: bir bankada hesap açan müşterilerin yaşı 18 ile 95 arasında değişsin; başka bir sütunda yıllık gelir ya da yatırım hesabındaki para miktarı olsun. İki müşteri arasında benzerlik ya da uzaklık hesaplandığında rakamları büyük olan gelir sütunu uzaklığa baskın gelir. Bunu aşmak için bütün nümerik öz nitelikler sabit bir aralığa dönüştürülür ve uzaklık normalize değerler üzerinden hesaplanır.

> **Hocanın vurgusu:** Her algoritmada normalizasyona gerek yoktur. Ama iki örnek arasında uzaklık hesaplayan algoritmalarda normalizasyon kesinlikle yapılmalıdır.

Slayttaki üç teknik en basitten en karmaşığa doğru şunlardır: decimal scaling, min-max normalizasyonu ve standart sapma normalizasyonu.

### 4.2 Decimal scaling

Decimal scaling ondalık noktayı kaydırır ama özgün rakamların çoğunu korur; tipik hedef aralık $[-1, 1]$'dir. Formül (ekrandan, 00:35:00):

$$v'(i) = \frac{v(i)}{10^k}$$

Burada $v(i)$, $i$. örneğin mevcut değeri, $v'(i)$ normalize değeridir. $k$, $\max |v'(i)| < 1$ koşulunu sağlayan en küçük tam sayıdır. Uygulamada öz niteliğin mutlak değerce en büyük değerine ve onun basamak sayısına bakılır.

Slayttaki örnek: kümedeki en büyük değer 455, en küçük değer $-834$'tür. Mutlak değerce en büyük değer 834 olup üç basamaklıdır; $k = 3$ seçilir ve bütün değerler $10^3 = 1000$'e bölünür. Yeni değerler $-0.834$ ile $+0.455$ arasında değişir.

> **Hocanın vurgusu:** Decimal scaling veriyi istenen aralığa sıkıştırır ama aralığı verimli kullanmaz. Hedef $[-1, 1]$ iken yalnız $[-0.834, 0.455]$ bölümü kullanılmış, geri kalanı boş kalmıştır. Bu yüzden normalizasyon tekniği olsa da iyi bir yöntem sayılmaz.

### 4.3 Min-max normalizasyonu

Veri setindeki en küçük ve en büyük değer bulunur. $[0, 1]$ aralığı için en küçük değer 0'a, en büyük değer 1'e gidecek şekilde dönüşüm yapılır:

$$v' = \frac{v - \min}{\max - \min}$$

Bu yöntem hedef aralığın tamamını kullandığı için decimal scaling'den daha etkilidir. Min-max normalizasyonu $[-1, 1]$ aralığı için de kullanılabilir; hangi aralık isteniyorsa ona göre seçilir. Hoca bunu doğrusal bir dönüşüm olarak gösterir: yatay eksende $v$, dikey eksende $v'$ vardır; en küçük değer hedef aralığın alt ucuna, en büyük değer üst ucuna giden doğrunun denklemi dönüşümü verir.

### 4.4 Standart sapma (z-score) normalizasyonu

Her öz nitelik için önce ortalama, sonra standart sapma hesaplanır. Dönüşüm (ekrandan, 00:40:00):

$$v'(i) = \frac{v(i) - \text{mean}(v)}{\text{sd}(v)}$$

Buna z-score normalizasyonu da denir. Slayttaki küçük örnek: $v = \{1, 2, 3\}$ için ortalama 2, standart sapma 1'dir ve normalize değerler $\{-1, 0, 1\}$ olur. Slayta göre bu yöntem uzaklık ölçüleriyle genellikle iyi çalışır, ama veriyi özgün halinden tanınmayacak bir biçime getirir.

Hoca formülü şöyle yorumlar: değer ortalamaya eşitse payda 0 çıkar; yani ortalama ve ona yakın değerler 0'a taşınır. Değer ortalamadan bir standart sapma uzaktaysa ($\text{mean} + \sigma$), ortalama çıkarılınca $\sigma$ kalır, standart sapmaya bölününce 1 çıkar. Böylece $v'$, değerin ortalamadan standart sapmanın kaç katı uzakta olduğunu gösterir. Hoca bu tekniğin çok iyi sonuç veren ve veri madenciliği sonuçlarını olumlu etkileyen en iyi çözümlerden biri olduğunu söyler.

## 5. Normalizasyon örneği

Hoca üç tekniği bir örnek üzerinde gösterir (ekrandan, 00:45:00). Tek bir öz niteliğin 7 örnekteki değerleri verilmiştir:

$$\text{Data} = \{70, 90, 85, 95, 70, 90, 60\}$$

İstenen, normalizasyon tekniklerini uygulayıp 65 ve 85 değerlerinin yeni karşılıklarını bulmaktır: (i) min-max $[0, 1]$, (ii) min-max $[-1, 1]$, (iii) standart sapma normalizasyonu. Decimal scaling çok basit olduğu için soruya konmamıştır.

### 5.1 Min-max, $[0, 1]$

En küçük değer 60, en büyük değer 95'tir. Dönüşüm, $(60, 0)$ ve $(95, 1)$ noktalarından geçen doğrudur:

$$v' = \frac{v - 60}{95 - 60} = \frac{v - 60}{35}$$

- $v = 65$: $v' = 5/35 \approx 0.143$
- $v = 85$: $v' = 25/35 \approx 0.714$

Hoca kesirleri $5/35$ ve $25/35$ olarak bırakır; ondalık değerler python ile hesaplanmıştır.

### 5.2 Min-max, $[-1, 1]$

Bu kez en küçük değer $-1$'e, en büyük değer $+1$'e taşınır (ekrandan, 00:50:00). Dönüşüm $(60, -1)$ ve $(95, +1)$ noktalarından geçen doğrunun denklemidir. Hoca iki noktası bilinen doğrunun denklemini hatırlatır ve bu kısmın sonucunu öğrencilere bırakır. Çözüm Örnek Sorular bölümündedir.

### 5.3 Standart sapma normalizasyonu

7 örneğin ortalaması $m = 80$'dir. Standart sapma örnek uzayında (sample space) hesaplanır (ekrandan, 00:55:00):

$$s = \sqrt{\frac{\sum_{i=1}^{7} (x_i - m)^2}{n - 1}} = \sqrt{\frac{1050}{6}} \approx 13.23$$

Farkların kareleri $100 + 100 + 25 + 225 + 100 + 100 + 400 = 1050$'dir (ara adım eklendi). Dönüşüm formülü:

$$v' = \frac{v - 80}{13.23}$$

Hoca tahtada 13.22 yazar; doğru yuvarlama 13.23'tür ve hoca konuşurken de "13.23 küsur" der. 65 ve 85 için sonuçları öğrencilere bırakır (bkz. Örnek Sorular).

> **Hocanın vurgusu:** Bu ders kapsamında bütün standart sapma ve varyans hesaplarında $n - 1$ kullanılmalıdır, çünkü örnek uzayında (sample space) çalışılmaktadır.

### 5.4 Hangi normalizasyon?

Hangi normalizasyonun seçileceği çalışılan probleme ve veri setine göre değişir. Örneğin görüntü işleme problemlerinde min-max iyi sonuç vermezken standart sapma normalizasyonunun çok iyi sonuç verdiği durumlar olabilir. Hangisinin başarılı olduğunu görmek için hepsi denenir ve sonuçlar karşılaştırılır.

## 6. Dönüşüm 2: Veri yumuşatma (data smoothing)

### 6.1 Fikir

Bir veri setinde bir öz nitelik birbirinden farklı çok sayıda nümerik değer (many distinct values) alabilir. Yumuşatma, bu çok sayıdaki değeri onları temsil eden daha az değere indirmektir; başarılı sonuç veriyorsa tercih edilir. En basit örnekte bir F öz niteliğinin değerleri 0.93, 1.01, 1.001, 3.02 gibi gerçek sayılardır. Bazıları 1'e, bazıları 3'e, bazıları 5'e çok yakındır. Bu sayılar en yakın tam sayıya yuvarlanırsa daha az farklı değerle gösterilir. Ama yumuşatma yalnız yuvarlama demek değildir.

### 6.2 Yöntemler

Slayttaki yöntemler şunlardır (ekrandan, 01:30:00):

- **Binning:** Veri önce sıralanır, sonra kutulara (bin) bölünür. Her kutu ortalamasıyla (smooth by bin means), medyanıyla (smooth by bin median) ya da sınır değerleriyle (smooth by bin boundaries) temsil edilir.
- **Regresyon:** Veri regresyon fonksiyonlarına oturtularak yumuşatılır.
- **Kümeleme (clustering):** Veri kümelendikten sonra kümeyi temsil eden bir değerle yumuşatılır; slayta göre aykırı değerleri bulup çıkarmaya da yarar. Kümeleme ilerleyen haftalarda işlenecektir.
- **Bilgisayar ve insanın birlikte incelemesi:** Şüpheli değerler bulunur ve bir insan (alan uzmanı) kontrol eder. Çok büyük veride genellikle işlemler tamamen otomatik yapılmak istenir.

### 6.3 Bölme (partitioning) türleri

Hoca "bin" kelimesinin sözlük anlamının sele, sepet olduğunu söyler (zeytin selesi gibi) ve kutulara "sepet" der.

- **Eşit genişlik (equal width partitioning):** Değer aralığı $N$ eşit genişlikte aralığa bölünür. $A$ en küçük, $B$ en büyük değerse aralık genişliği $W = (B - A)/N$'dir.
- **Eşit derinlik ya da frekans (equal depth / equal frequency partitioning):** Her kutuya eşit sayıda örnek düşecek şekilde bölünür. Tam bölünmüyorsa bir kutuda bir fazla ya da eksik örnek olabilir; büyük veride bu önemli değildir.

### 6.4 Örnek: eşit derinlikle binning

Bir mağazada satılan ürünlerin dolar cinsinden fiyatları sıralı olarak verilmiştir (ekrandan, 01:35:00):

$$4, 8, 9, 15, 21, 21, 24, 25, 26, 28, 29, 34$$

12 değer 3 kutuya bölünecektir; her kutuya 4 değer düşer. Sıralı dizinin ilk 4'ü birinci kutuya, sonraki 4'ü ikinci kutuya, son 4'ü üçüncü kutuya konur. 13 değer olsaydı son kutuya beşinci bir eleman gelebilirdi.

| Kutu | Değerler | Ortalamayla (slayt) | Sınırlarla (slayt) |
|---|---|---|---|
| 1 | 4, 8, 9, 15 | 9, 9, 9, 9 | 4, 4, 4, 15 |
| 2 | 21, 21, 24, 25 | 23, 23, 23, 23 | 21, 21, 25, 25 |
| 3 | 26, 28, 29, 34 | 29, 29, 29, 29 | 26, 26, 26, 34 |

Ortalamayla yumuşatmada her kutunun bütün değerleri kutu ortalamasıyla değiştirilir. Birinci kutunun ortalaması 9'dur.

> **Ders sonrası not:** Slayttaki 23 ve 29 yuvarlanmış değerlerdir. İkinci kutunun gerçek ortalaması $(21+21+24+25)/4 = 22.75$, üçüncününki $(26+28+29+34)/4 = 29.25$'tir (python ile doğrulandı).

Sınırlarla yumuşatmada kutunun başlangıç ve bitiş değerleri sınır değeridir ve olduğu gibi kalır. Aradaki her değer hangi sınıra daha yakınsa o sınırla temsil edilir. Birinci kutuda 8'in sol sınıra (4) uzaklığı 4, sağ sınıra (15) uzaklığı 7'dir; bu yüzden 4 olur. 9 da sol sınıra daha yakındır ve 4 olur.

Yumuşatma bir hata da doğurur. Hata, gerçek değerle onu temsil eden değer arasındaki farktan hesaplanır. Üç kutudaki toplam hata örnek sayısına bölünürse ortalama bir hata bulunur. Hocaya göre sınır değerleriyle temsil, ortalamayla temsile göre daha düşük hata verir. Bu örnekte toplam mutlak hata ortalamayla 28.5, sınırlarla 15'tir (python ile hesaplandı).

### 6.5 Örnek: aynı veriyle eşit genişlik

Aynı veri bu kez eşit genişlikte 3 kutuya bölünür (ekrandan, 01:40:00). En küçük değer 4, en büyük 34'tür; toplam aralık 30 birim, her kutunun genişliği $30/3 = 10$ birimdir. Kutular 4–14, 14–24 ve 24–34 olur:

- Kutu 1: 4, 8, 9
- Kutu 2: 15, 21, 21, 24
- Kutu 3: 25, 26, 28, 29, 34

Sınırlarla yumuşatma:

- Kutu 1: sınırlar 4 ve 9; 8, 9'a daha yakındır → 4, 9, 9.
- Kutu 2: sınırlar 15 ve 24; 21'in 15'e uzaklığı 6, 24'e uzaklığı 3'tür → 15, 24, 24, 24.
- Kutu 3: sınırlar 25 ve 34; 26 ve 28 sol sınıra yakındır (28 için 3 birim), 29'un sol sınıra uzaklığı 4, sağ sınıra 5 birimdir → 25, 25, 25, 25, 34.

> **Ders sonrası not:** Altyazıda hoca ikinci kutunun sınırlarını söylerken "25 ve sağ tarafta 24" der. İkinci kutunun sınırları 15 ve 24'tür; 21'in 24 ile temsil edilmesi sonucu doğrudur.

**Soru:** Bir değer iki sınıra eşit uzaklıktaysa hangisine dahil edilir? **Cevap:** Çok önemli değildir; sağdaki ya da soldaki komşu sınıra dahil edilebilir. Hesaplanan hata iki durumda da aynı olduğu için fark etmez.

## 7. Dönüşüm 3: Farklar ve oranlar

Öz niteliklerdeki küçük değişiklikler bile veri madenciliği başarımında önemli iyileşme sağlayabilir (ekrandan, 01:45:00). Slayta göre fark (differences) ve oran (ratios) gibi basit dönüşümler, özellikle çıktı öz niteliklerine uygulandığında hedef tanımını iyileştirebilir.

Hocanın açıklaması şudur: sütunlardaki değerlerin birbirine oranı ya da farkıyla yeni öz nitelikler üretilebilir ve bu yeni öz nitelik bazen işleme katılan öz niteliklerin yerine geçer. Örnek, tıbbi veri setlerindeki beden kitle indeksidir (body mass index). Veri setinde kişilerin boyu metre, kilosu kilogram cinsinden yer alsın. Bu ikisini ayrı ayrı değerlendirmek yerine

$$\text{BMI} = \frac{\text{kilo (kg)}}{\text{boy (m)}^2}$$

hesaplanıp hasta bu indeksle temsil edilirse, oran üzerinden üretilen bu öz nitelik çok daha anlamlı ve bilgi taşıyan bir öz nitelik olur. Tıbbi veri setlerinde iki değerin farkıyla üretilen öz nitelikler de çok faydalı olabilir.

> **Hocanın vurgusu:** Fark ya da oran alarak yeni öz nitelik üretmek alan uzmanının yönlendirmesiyle yapılır. Rastgele iki değerin oranı ya da farkı hiçbir zaman alınmaz.

## 8. Eksik veri

### 8.1 Otomatik doldurma seçenekleri

Veri setindeki eksiklerin otomatik olarak giderilmesi tercih edilir. Slayttaki seçenekler şunlardır (ekrandan, 01:50:00):

1. **Tek bir global sabit:** Bütün eksikler seçilen bir sabit sayıyla doldurulur. Sabitin seçimi uygulamaya çok bağlıdır; alan uzmanı önerebilir.
2. **Öz niteliğin ortalaması:** Hangi sütunda eksik varsa o öz niteliğin ortalaması alınıp eksik göze yazılır. Bu daha akıllıca bir seçenektir.
3. **Verilen sınıf için öz nitelik ortalaması:** Verinin sınıf etiketi varsa (hangi örneğin A, hangisinin B sınıfına ait olduğu biliniyorsa) her sınıfın ortalaması ayrı alınır ve eksik göz kendi sınıfının ortalamasıyla doldurulur. Bu yalnız örneklerin önceden sınıflandığı sınıflama problemlerinde mümkündür.

Üç seçeneğin en akıllısı üçüncüsüdür ama sınıf etiketli veri gerektirir. Sınıf etiketi yoksa ikinci seçenek kullanılır. Ortalama yerine medyan da kullanılabilir.

### 8.2 Sıfırıncı adım: çok eksikli öz nitelik ya da örnekleri silmek

Hoca slaytta olmayan bir adımı en başa, "sıfırıncı adım" olarak ekler: önce veri setindeki eksik miktarına bakılır. Bir sütunun yarısından fazlası eksikse o öz nitelik veri setinden tamamen silinebilir. Bu çok radikal bir karardır ama eksik giderme tekniklerinde vardır. Silme iki yönde yapılabilir: sütun doğrultusunda (öz nitelik) ve satır doğrultusunda (örnek).

Hocanın verdiği örnek: bir bireysel emeklilik sistemi veri setinde müşterilerin eğitim durumu alanı isteğe bağlı bırakılmıştır. Kimisi ilkokul, kimisi lise ya da yüksekokul yazmış, ama çoğu hiç girmemiştir. Yarıdan fazlası eksik olan böyle bir alan bilgi taşımaz ve veri setinden çıkarılmak zorunda kalınabilir.

### 8.3 Eksik veri örneği

Slayttaki tabloda 20 örnek ve 5 öz nitelik (V1–V5) vardır (ekrandan, 01:55:00). Boş gözler "–" ile gösterilmiştir:

| Örnek | V1 | V2 | V3 | V4 | V5 | Eksik sayısı | Eksik % |
|---|---|---|---|---|---|---|---|
| 1 | 1.3 | 9.9 | 6.7 | 3.0 | 2.6 | 0 | 0 |
| 2 | 4.1 | 5.7 | – | – | 2.9 | 2 | 40 |
| 3 | – | 9.9 | – | 3.0 | – | 3 | 60 |
| 4 | .9 | 8.6 | – | 2.1 | 1.8 | 1 | 20 |
| 5 | .4 | 8.3 | – | 1.2 | 1.7 | 1 | 20 |
| 6 | 1.5 | 6.7 | 4.8 | – | 2.5 | 1 | 20 |
| 7 | .2 | 8.8 | 4.5 | 3.0 | 2.4 | 0 | 0 |
| 8 | 2.1 | 8.0 | 3.0 | 3.8 | 1.4 | 0 | 0 |
| 9 | 1.8 | 7.6 | – | 3.2 | 2.5 | 1 | 20 |
| 10 | 4.5 | 8.0 | – | 3.3 | 2.2 | 1 | 20 |
| 11 | 2.5 | 9.2 | – | 3.3 | 3.9 | 1 | 20 |
| 12 | 4.5 | 6.4 | 5.3 | 3.0 | 2.5 | 0 | 9 |
| 13 | – | – | – | – | 2.7 | 4 | 80 |
| 14 | 2.8 | 6.1 | 6.4 | – | 3.8 | 1 | 20 |
| 15 | 3.7 | – | – | 3.0 | – | 3 | 60 |
| 16 | 1.6 | 6.4 | 5.0 | – | 2.1 | 1 | 20 |
| 17 | .5 | 9.2 | – | 3.3 | 2.8 | 1 | 20 |
| 18 | 2.8 | 5.2 | 5.0 | – | 2.7 | 1 | 20 |
| 19 | 2.2 | 6.7 | – | 2.6 | 2.9 | 1 | 20 |
| 20 | 1.8 | 9.0 | 5.0 | 2.2 | 3.0 | 0 | 0 |
| Öz nitelik başına eksik | 2 | 2 | 11 | 6 | 2 | toplam 23 | %23 |
| Öz nitelik başına % | 10 | 10 | 55 | 30 | 10 | | |

> **Ders sonrası not:** Tabloda 12. örneğin eksik yüzdesi 9 yazılmıştır; o satırda eksik olmadığı için doğrusu 0'dır, büyük olasılıkla slayttaki bir yazım hatasıdır. Diğer sayılar python ile doğrulanmıştır.

Sağdaki sütunlar her örnek (missing data by case) için eksik sayısını ve yüzdesini verir: 1. örnekte eksik yoktur, 2. örnekte 5 değerden 2'si eksiktir (%40). Alttaki satırlar aynı analizi öz nitelikler için yapar: V1'de 20 değerden 2'si (%10), V3'te 11'i (%55), V4'te 6'sı (%30) eksiktir. Tablonun 100 gözünden 23'ü boştur.

Hoca adımları sırayla uygular:

- **Sıfırıncı adım:** V3'ün %50'den fazlası eksik olduğu için V3 veri setinden silinir.
- **Satır doğrultusunda silme:** Slayttaki çözüm 3., 13. ve 15. örneklerin de silinebileceğini söyler. 3. örneğin %60'ı eksiktir (5 öz nitelikten 3'ü); 13. örnekte yalnız V5 vardır. Bu tür silme, binlerce örnek varken rahatsız edici değildir.
- **Doldurma:** Kalan boşluklar dolgu teknikleriyle giderilir.

**Soru:** Satır doğrultusunda silmeden önce ortalama alınsa daha iyi olmaz mı? **Cevap:** Mantıklıdır; silinecek örneklerin değerleri ortalamada kullanılabilir. Örnek sayısı azsa bu işe yarar. Ama örnek sayısı zaten çoksa (satır silme de o zaman yapılır) tek bir örneğin ortalamaya etkisi küçüktür.

**Soru:** Sınıfa göre ortalama ile genel ortalama arasında hangisinin daha iyi olduğuna dair kesin bir çıkarım var mı? Sınıf içi ortalama küçük bir alt kümeye dayanır, genel ortalama ise dağılımı daraltabilir. **Cevap:** A ve B sınıfları için tıbbi bir veri seti düşünülsün: A sağlıklı grup, B hasta grup olsun. Hasta grupta bazı değerler belirgin biçimde yükselir (pik yapar), sağlıklı grup kendi içinde daha tutarlıdır. Bu tür durumlarda boş gözleri sınıf içi ortalamayla doldurmak daha faydalıdır.

## 9. Zamana bağlı veri

Pratik veri madenciliği uygulamaları güçlü zaman bağımlılığı olanlardan hiç olmayanlara kadar uzanır; zaman bağımlı gerçek problemler özel hazırlık ve dönüşüm ister (ekrandan, 02:15:00). En basit durum zaman içinde ölçülen tek bir öz niteliktir: saat başı ölçülen hava sıcaklığı ya da her gün kaydedilen ürün satışı. Bu klasik tek değişkenli zaman serisi problemidir; bir andaki değerin önceki değerlerle ilişkili olması beklenir. Seri sabit zaman birimlerinde ölçüldüğü için

$$X = \{t(1), t(2), t(3), \dots, t(n)\}$$

diye yazılır; $t(n)$ en son değerdir.

Elde $n$ ölçüm varsa amaç genellikle $t(n+1)$'i tahmin etmektir. Bunun için bir eğitim verisi gerekir. Örnek olarak bir borsa endeksinin günlük kapanış değerleri bir yıl boyunca izlenip ertesi günün kapanış değeri tahmin edilebilir. Ölçüm aralıklarının nasıl seçildiği önemlidir; örneğin saat başı sıcaklıkta gece ve gündüz farkları veri düzenlenirken dikkate alınmalıdır.

### 9.1 Pencere (window, time lag)

Zaman serisi, pencere tekniğiyle veri madenciliğinde kullanılan örnek tablosuna dönüştürülür. Pencerenin kaç ölçüm alacağına (time lag) karar verilmelidir; 24 saat boyunca alınan sıcaklıklar için 24 uzunluklu bir pencere mantıklı olur.

Slayttaki örnekte $t(0)$'dan $t(10)$'a kadar 11 ölçüm vardır ve pencere 5'tir (ekrandan, 02:20:00). İlk 5 ölçüm girdi değişkenleri (M1–M5), $t(5)$ bir sonraki değer (next value, outcome) olur; böylece birinci örnek oluşur. Pencere bir birim kaydırılır: $t(1)$–$t(5)$ girdi, $t(6)$ çıktı olur. Bu böyle sürer:

| Örnek | M1 | M2 | M3 | M4 | M5 | Sonraki değer |
|---|---|---|---|---|---|---|
| 1 | t(0) | t(1) | t(2) | t(3) | t(4) | t(5) |
| 2 | t(1) | t(2) | t(3) | t(4) | t(5) | t(6) |
| 3 | t(2) | t(3) | t(4) | t(5) | t(6) | t(7) |
| 4 | t(3) | t(4) | t(5) | t(6) | t(7) | t(8) |
| 5 | t(4) | t(5) | t(6) | t(7) | t(8) | t(9) |
| 6 | t(5) | t(6) | t(7) | t(8) | t(9) | t(10) |

> **Ders sonrası not:** Slayttaki tabloda 4. örneğin sonraki değeri t(7) yazılmıştır; pencere mantığına göre doğrusu t(8)'dir. Yukarıdaki tablo düzeltilmiş haldir.

Bütün bu değerler veri setinde zaten bilindiği için bu 6 örnek etiketli bir eğitim (train) veri setidir. Çıktı değişkeni nümeriktir (numeric output variable). 11 ölçümden 6 eğitim örneği üretilmiş olur. Sonra $t(6)$–$t(10)$ kullanılarak $t(11)$ tahmin edilmeye çalışılır; bu da test örneğidir. Böylece zaman serisi, veri madenciliğinin veri yapısına dönüştürülmüş olur.

Verinin türüne göre pencere seçilir: gün içinde saat başı alınan veride bir gün 24 saat olduğu için pencere 24 seçilebilir ve mevsimsellik etkisi incelenebilir. Tahmin edilen değer her zaman bir sonraki değer olmayabilir; hava tahmininde 5 gün sonraki sıcaklık da merak edilir. Slayttaki ikinci örnekte $t(0)$–$t(4)$ girdi, 3 birim sonraki değer çıktı olarak alınır ve pencere kaydırılarak sonraki örnekler oluşturulur. Tahmin ufku uzadıkça hata artabilir.

## 10. Aykırı değer analizi ve boxplot

### 10.1 Aykırı değer nedir?

Verinin doğasına ve genel akışına uymayan beklenmedik değerlere aykırı değer (outlier) denir. Ön işleme olarak bu sorunlu değerler tespit edilip temizlenmelidir: önce tespit edilir (detect), sonra veriden çıkarılır ve temizlenmiş veri veri madenciliği sürecine alınır. Aykırı değer analizi yalnız temizlik için kullanılmaz: kredi kartı işlemleri izlenirken bir aykırı değer kart sahteciliği demektir; bu tür durumları yakalamak için de kullanılır.

### 10.2 Görselleştirme ile tespit

Veri seti iki boyutluysa (iki öz nitelik) veri düzlemde görselleştirilip aykırı değerler gözle bulunabilir. Slayttaki 7 örnek şu koordinatlardadır (ekrandan, 02:25:00):

| Örnek | x | y |
|---|---|---|
| s1 | 2 | 4 |
| s2 | 3 | 2 |
| s3 | 1 | 1 |
| s4 | 4 | 3 |
| s5 | 1 | 6 |
| s6 | 5 | 3 |
| s7 | 4 | 2 |

Birbirine yakın öbeklenen örnekler normal bölgeyi temsil eder. Dağılımın merkezinden uzakta kalan s3 ve s5 slaytta okla işaretlenmiştir; bunlar aykırı değerlerdir.

Bu yaklaşım iki, belki üç boyutta işe yarar. Ama kullanılan veri setlerinde 10, 15 öz nitelik olabilir; o zaman görselleştirme teknikleri yetmez ve aykırı değerleri bulmak için matematiksel teknikler gerekir.

### 10.3 Boxplot analizi

Hoca birinci yöntem olarak boxplot analizini anlatır. Slayttaki tanımlar şunlardır (ekrandan, 02:30:00):

- **Çeyrekler (quartiles):** $Q_1$ 25. yüzdelik, $Q_3$ 75. yüzdelik değerdir.
- **Çeyrekler arası açıklık:** $\text{IQR} = Q_3 - Q_1$.
- **Beş sayı özeti (five number summary):** min, $Q_1$, medyan ($M$), $Q_3$, max.
- **Boxplot:** Kutunun uçları çeyreklerdir, medyan işaretlenir, bıyıklar (whiskers) çizilir ve aykırı değerler tek tek gösterilir.
- **Aykırı değer:** Genellikle $Q_3$'ün $1.5 \times \text{IQR}$ üstünde ya da $Q_1$'in $1.5 \times \text{IQR}$ altında kalan değer.

Boxplot tek değişkenli (univariate) bir yöntemdir; analiz her öz nitelik için ayrı yapılır. Bir öz nitelik seçilir ve sıralı veride en küçük ve en büyük değer bulunur. Sonra medyan bulunur ve veri medyana göre iki parçaya ayrılır. Minimumdan medyana kadar olan parçanın medyanı $Q_1$, medyandan maksimuma kadar olan parçanın medyanı $Q_3$'tür.

Çizimde dikey bir ölçek üzerinde medyan, $Q_1$ ve $Q_3$ işaretlenir; kutu $Q_1$ ile $Q_3$ arasındadır ve içindeki çizgi medyandır. $Q_1$'den aşağıya $1.5\,\text{IQR}$ inilerek normal kabul edilen bölgenin alt sınırı çizilir; bu sınırın altı aykırı değer bölgesidir. Veri setindeki en küçük değer bu sınırın üstündeyse alt tarafta aykırı değer yoktur ve bıyığın alt ucu kapatılır. Aynı işlem $Q_3$'ten yukarıya $1.5\,\text{IQR}$ çıkılarak üst taraf için yapılır: sınırın üstünde kalan bütün değerler aykırı değerdir. Katsayı bazı uygulamalarda 2 olabilir; derste ortak olması için hep 1.5 kullanılacaktır.

### 10.4 Boxplot örneği

Bir veri setindeki yaş öz niteliğinin değerleri sıralı olarak verilmiştir (ekrandan, 02:40:00):

$$13, 15, 16, 16, 19, 20, 20, 21, 22, 22, 25, 25, 25, 25, 30, 33, 33, 35, 35, 35, 35, 36, 40, 45, 46, 52, 70$$

Hoca değerleri tek tek sayarak 27 değer olduğunu doğrular.

1. **Min ve max:** Veri sıralı olduğu için doğrudan okunur: min 13, max 70.
2. **Medyan:** 27 değer tek sayıdır; medyan 14. elemandır: $M = 25$.
3. **$Q_1$:** Medyanın solunda medyan hariç 13 eleman kalır; bunların ortası 7. elemandır: $Q_1 = 20$.
4. **$Q_3$:** Medyanın sağındaki 13 elemanın 7. elemanı: $Q_3 = 35$.
5. **IQR:** $35 - 20 = 15$; $1.5 \times 15 = 22.5$.
6. **Alt sınır:** $Q_1 - 22.5 = -2.5$. Veri setinde negatif değer yoktur; en küçük değer 13 bu sınırın içinde kaldığı için alt tarafta aykırı değer yoktur ve bıyık 13'te kapatılır.
7. **Üst sınır:** $Q_3 + 22.5 = 57.5$. 52'den sonraki tek değer olan 70 bu sınırın üstündedir. Bu yüzden 70 aykırı değerdir ve işaretlenmelidir (ekrandan, 02:50:00).

Bütün değerler python ile doğrulanmıştır. Sınırın üstünde 58, 60 ve 70 gibi değerler olsaydı üçü de aykırı değer olarak işaretlenecekti.

> **Ders sonrası not:** Hoca tahtada üst bıyığı sınır değeri olan 57.5'te kapatır. Yaygın çizim kuralında bıyık, sınırın içinde kalan en büyük veri değerine (burada büyük olasılıkla 52) kadar uzatılır. Aykırı değer kararı iki çizimde de aynıdır.

### 10.5 Boxplot'un dezavantajı

Boxplot her öz nitelik için ayrı ayrı hesaplanır. Bir örneğin yalnız bir öz niteliği aykırı çıkıp diğerleri tutarlıysa o örneğin veri setinden silinip silinmeyeceği sorusu doğar. Öz nitelik bazlı tespit edilen aykırı değerler, o örnek veri setinden çıkarılarak temizlenebilir. Ama bütün öz nitelikleri birlikte değerlendiren çok değişkenli (multivariate) çözümler aykırı değer analizinde daha avantajlı ve daha kıymetlidir.

Aykırı değer analizi bu derste bitmez. Sonraki derste iki teknik daha işlenecektir: biri çok değişkenli (bütün değişkenleri birlikte değerlendiren), diğeri yine tek değişkenli bir yöntem.

## Örnek Sorular

### Soru 1: Decimal scaling

(ekrandan, 00:35:00) Bir öz niteliğin kümedeki en büyük değeri 455, en küçük değeri $-834$'tür. Decimal scaling ile normalize edin.

**Çözüm (derste):** Mutlak değerce en büyük değer 834'tür; $\max|v'| < 1$ için $k = 3$ seçilir ve bütün değerler $1000$'e bölünür. Yeni değerler $[-0.834, 0.455]$ aralığındadır. Hedef aralık $[-1, 1]$'in bir kısmı kullanılmaz.

### Soru 2: Üç normalizasyon tekniği

(ekrandan, 00:45:00) $\text{Data} = \{70, 90, 85, 95, 70, 90, 60\}$. Normalizasyon tekniklerini uygulayıp 65 ve 85'in yeni değerlerini bulun: (i) min-max $[0, 1]$, (ii) min-max $[-1, 1]$, (iii) standart sapma normalizasyonu.

**Çözüm (derste, i):** $\min = 60$, $\max = 95$; $v' = (v - 60)/35$. $65 \to 5/35 \approx 0.143$, $85 \to 25/35 \approx 0.714$.

> **Çözüm (derste verilmedi, ii):** $(60, -1)$ ve $(95, 1)$ noktalarından geçen doğru $v' = -1 + 2\,\dfrac{v - 60}{35}$'tir. $65 \to -1 + 10/35 \approx -0.714$, $85 \to -1 + 50/35 \approx 0.429$ (python ile hesaplandı).

> **Çözüm (derste verilmedi, iii):** Derste $m = 80$ ve $n - 1$ ile $s \approx 13.23$ bulundu ve $v' = (v - 80)/13.23$ yazıldı. $65 \to -15/13.23 \approx -1.134$, $85 \to 5/13.23 \approx 0.378$ (python ile hesaplandı).

### Soru 3: Eşit derinlik ve eşit genişlik ile binning

(ekrandan, 01:35:00 ve 01:40:00) Sıralı fiyatlar: 4, 8, 9, 15, 21, 21, 24, 25, 26, 28, 29, 34. Veriyi 3 kutuya (a) eşit derinlikle, (b) eşit genişlikle bölüp yumuşatın.

**Çözüm (derste):**

- (a) Kutular: 4, 8, 9, 15 / 21, 21, 24, 25 / 26, 28, 29, 34. Ortalamayla (slayt): 9, 9, 9, 9 / 23, 23, 23, 23 / 29, 29, 29, 29. Sınırlarla: 4, 4, 4, 15 / 21, 21, 25, 25 / 26, 26, 26, 34.
- (b) Genişlik $(34 - 4)/3 = 10$. Kutular: 4, 8, 9 / 15, 21, 21, 24 / 25, 26, 28, 29, 34. Sınırlarla: 4, 9, 9 / 15, 24, 24, 24 / 25, 25, 25, 25, 34.

### Soru 4: Eksik veri tablosunda ilk adım ve doldurma

(ekrandan, 01:55:00; derste sözlü, 01:53:40 ve 01:56:44) 8.3'teki tablo için eksikleri gidermede ilk işlem ne olmalıdır? V3 silindikten sonra 2. örneğin V4 değeri nasıl doldurulur? İlk 10 örnek A sınıfına, sonraki 10 örnek B sınıfına aitse nasıl doldurulur?

**Çözüm (derste):** İlk işlem sıfırıncı adımdır: V3'ün %55'i eksik olduğu için V3 silinir. 2. örneğin V4 değeri, sınıf etiketi yoksa V4 sütunundaki bütün değerlerin ortalamasıyla (ya da medyanıyla) doldurulur. Sınıf bilgisi varsa en akıllıca çözüm, V4'ün yalnız ilk 10 örnekteki (A sınıfı) ortalamasıyla doldurmaktır.

> **Çözüm (derste verilmedi):** V4'ün dolu 14 değerinin ortalaması $40.0/14 \approx 2.857$, medyanı 3.0'tır. İlk 10 örnekte V4'ün dolu 8 değeri (3.0, 3.0, 2.1, 1.2, 3.0, 3.8, 3.2, 3.3) vardır; ortalamaları $22.6/8 = 2.825$'tir (python ile hesaplandı). Bu ortalamalar satır silme yapılmadan önceki tabloya göredir; 3. örnek silinirse A sınıfı ortalaması değişir.

### Soru 5: Boxplot ile aykırı değer tespiti

(ekrandan, 02:40:00) Yaş öz niteliğinin değerleri 13, 15, 16, 16, 19, 20, 20, 21, 22, 22, 25, 25, 25, 25, 30, 33, 33, 35, 35, 35, 35, 36, 40, 45, 46, 52, 70'tir. Aykırı değer var mıdır?

**Çözüm (derste):** Beş sayı özeti: min 13, $Q_1 = 20$, $M = 25$, $Q_3 = 35$, max 70. $\text{IQR} = 15$, $1.5\,\text{IQR} = 22.5$. Alt sınır $-2.5$ olduğu için alt tarafta aykırı değer yoktur. Üst sınır 57.5'tir; 70 bu sınırın üstünde kaldığı için aykırı değerdir.

## Dersin Toparlaması

Bu derste ham verinin tablo gösterimi, nümerik ve kategorik veri tipleri ve ham verinin tipik sorunları ele alındı. Ardından üç dönüşüm işlendi. Normalizasyonda decimal scaling, min-max ve standart sapma (z-score) teknikleri karşılaştırıldı; uzaklık temelli algoritmalarda normalizasyonun zorunlu olduğu ve standart sapmada $n - 1$ kullanılacağı vurgulandı. Veri yumuşatmada binning yöntemi, eşit derinlik ve eşit genişlik bölmeleriyle ve ortalama ya da sınır değerleriyle temsil üzerinden örneklendi. Fark ve oranlarla yeni öz nitelik üretimi beden kitle indeksi örneğiyle gösterildi.

Eksik veride önce çok eksikli sütun ve satırların silinmesi, sonra sabit, öz nitelik ortalaması ya da sınıf içi ortalama ile doldurma anlatıldı. Zaman serileri pencere (time lag) tekniğiyle standart örnek tablosuna dönüştürüldü. Son olarak aykırı değer analizine giriş yapıldı ve tek değişkenli boxplot yöntemi bir yaş örneği üzerinde çözüldü. Sonraki derste aykırı değer tespiti için biri çok değişkenli, biri tek değişkenli iki yöntem daha işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
