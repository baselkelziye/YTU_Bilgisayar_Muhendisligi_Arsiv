# Ders 2 Genişletilmiş Notu: Veri Keşfi ve Veri Görselleştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatılmış; altyazının Türkçe çevrilmeye çalışılmış bölümlerinin çoğu anlamsız ve tekrar halüsinasyonu içeriyor. Anlatım akışı slaytlardan (5 dakikada bir alınan kareler) ve altyazının okunabilen İngilizce kısımlarından kuruldu. Hocanın bazı slaytlardaki yorumları kayıptır. -->

## İçindekiler

- 1. Veri keşfi ve görselleştirmenin önemi
- 2. Veri madenciliği süreci
- 3. Veri kümesi ve veri türleri
- 4. Özet istatistiklerin sınırı: Anscombe dörtlüsü
- 5. Aykırı değer ve hata
- 6. Tek değişkenli grafikler
- 7. İki ve daha çok değişkenli grafikler
- 8. Grafik dürüstlüğü
- 9. İyi görselleştirme ilkeleri ve grafik seçimi
- 10. Algısal doğruluk: hangi görsel kodlama daha iyi okunur?
- Örnek Sorular

## 1. Veri keşfi ve görselleştirmenin önemi

Dersin konusu, verinin kendisini tanımak ve keşfetmektir. Veri keşfi slaytında samanlıkta iğne arayan birinin karikatürü vardır: "Ne aradığımızdan her zaman emin değiliz (bulana kadar)" (ekrandan, 00:15:00). Veri madenciliğinde çoğu zaman hedefin tam olarak ne olduğu baştan belli değildir; veriye bakarak ilginç örüntüler bulunur.

Slayttaki tanıma göre görselleştirme, verinin görsel ya da tablo biçimine dönüştürülmesidir (ekrandan, 00:20:00). Görselleştirme verinin özelliklerini anlamaya, veri öğeleri ya da nitelikler arasındaki ilişkileri çözümlemeye ve raporlamaya yardım eder. Veri keşfi için en güçlü ve en çekici tekniklerden biridir, çünkü:

- İnsanlar görsel olarak sunulan büyük miktardaki bilgiyi çözümleme konusunda gelişmiş bir yeteneğe sahiptir.
- Genel örüntüler ve eğilimler fark edilebilir.
- Aykırı değerler ve olağan dışı örüntüler fark edilebilir.

Hoca, binlerce sayıya tek tek bakarak bir şey anlamanın mümkün olmadığını, ama aynı veri grafiğe dökülünce örüntülerin, eğilimlerin ve sıra dışı durumların hemen görülebildiğini söyledi. Görselleştirme veri madenciliğinde iki yerde kullanılır: birincisi veriyi keşfederken, ikincisi sonuçları sunarken.

## 2. Veri madenciliği süreci

Hoca öğrencilere bir veri madenciliği problemini çözmek için hangi adımları izleyeceklerini sordu ve cevapları birleştirerek şu sırayı kurdu:

- Veri toplama ya da veri seçme.
- Ön işleme: veri temizleme gerekip gerekmediğine bakmak; dönüştürme ya da etiketleme gerekiyorsa yapmak.
- Veri keşfi: veriyi görselleştirerek temizleme ve dönüştürme ihtiyacını görmek.
- Algoritma seçimi ve modelleme.
- Değerlendirme: algoritmanın iyi çalışıp çalışmadığı bilinmez; test yapılır, sonuç iyi değilse geri dönülüp tekrar denenir. Bu döngü zaman alır.
- Dağıtım (deployment) ya da entegrasyon: sonuçlar iyiyse model bir uygulamaya konur. Uygulama zaten varsa model ona entegre edilir; yoksa modelin sonuçlarını müşterilerin ya da ilgililerin görebileceği bir uygulama yazılır. Hoca entegrasyon ve dağıtımın burada aynı anlama geldiğini söyledi.

Slayttaki döngü diyagramı aynı süreci beş adımda verir (ekrandan, 00:25:00). Her adımın yanında sorulması gereken sorular yazılıdır:

| Adım | Sorulacak sorular |
|---|---|
| İlginç bir soru sor | Bilimsel amaç nedir? Tüm veri elinde olsa ne yapardın? Neyi tahmin etmek ya da kestirmek istiyorsun? |
| Veriyi elde et | Veri nasıl örneklendi? Hangi veri ilgili? Gizlilik sorunları var mı? |
| Veriyi keşfet | Veriyi çiz. Anomaliler var mı? Örüntüler var mı? |
| Veriyi modelle | Model kur. Modeli uydur. Modeli doğrula. |
| Sonuçları ilet ve görselleştir | Ne öğrendik? Sonuçlar anlamlı mı? Bir hikâye anlatabilir miyiz? |

Diyagramda her adımdan bir sonrakine ileri oklar, bir öncekine geri oklar ve son adımdan ilk adıma uzanan bir ok vardır. Hoca bunu şöyle açıkladı: her veri madenciliği süreci bir soru ya da problemle başlar. Amaç bir şeyi tahmin etmek mi, yoksa kümeleme yapıp segmentler ya da örüntüler bulmak mı; bilimsel bir amaç mı, iş problemi mi? Sonra bu soruyu cevaplayacak veri toplanır, örnekler incelenir, yeterli nitelik olup olmadığına bakılır. Veri keşfedilir, çizilir, örüntü ve anomaliler aranır; gerekirse dönüştürme yapılır. En sonunda sonuçlar görselleştirilip anlamlı hale getirilir, bir hikâye olarak anlatılır. Sonuç uygunsa bir uygulamaya dağıtılır. Yeni ilginç bir soru çıkınca süreç baştan başlar. Hoca görselleştirmenin bu sürecin anahtar parçası olduğunu vurguladı.

## 3. Veri kümesi ve veri türleri

Bir veri kümesi tablo gibi düşünülebilir: nesneleri ve bu nesnelerin örneklerini tanımlayan bir nitelikler kümesidir. Nesne sayısı da nitelik sayısı da çok büyük olabilir. Nitelikler metin, tam sayı, sayısal, mantıksal (boolean) ya da ikili veri türünde olabilir.

Veri türleri:

- **Kategorik veriler**
  - *Nominal:* değerler arasında sıra yoktur.
  - *Ordinal:* kategoriktir ama değerler arasında bir sıra vardır; örneğin yavaş, orta, hızlı ya da ilkokul, ortaokul, lise, üniversite.
- **Ölçüm (sayısal) değişkenleri**
  - *Sürekli:* sayılamayan, ölçülen değerler; sıcaklık, boy, kan basıncı. Hoca bu tür ölçümlerin hiçbir zaman tam kesin olmadığını, hep yaklaşık olduğunu söyledi: sıcaklığı 25,0 diye ölçsek de daha fazla basamakla ölçmek her zaman mümkündür.
  - *Kesikli:* sayılabilen değerler.

Hangi türde hangi işlemlerin anlamlı olduğu:

| Tür | Farklılık ($=$, $\neq$) | Sıra ($<$, $>$) | Aritmetik ($+$, $\times$) |
|---|---|---|---|
| Nominal | var | yok | yok |
| Ordinal | var | var | yok |
| Sayısal | var | var | var |

## 4. Özet istatistiklerin sınırı: Anscombe dörtlüsü

### 4.1 Veri

"The Trouble with Summary Stats" (özet istatistiklerin sorunu) slaytında dört veri kümesi verilir (ekrandan, 00:30:00):

| Set A X | Set A Y | Set B X | Set B Y | Set C X | Set C Y | Set D X | Set D Y |
|---|---|---|---|---|---|---|---|
| 10 | 8.04 | 10 | 9.14 | 10 | 7.46 | 8 | 6.58 |
| 8 | 6.95 | 8 | 8.14 | 8 | 6.77 | 8 | 5.76 |
| 13 | 7.58 | 13 | 8.74 | 13 | 12.74 | 8 | 7.71 |
| 9 | 8.81 | 9 | 8.77 | 9 | 7.11 | 8 | 8.84 |
| 11 | 8.33 | 11 | 9.26 | 11 | 7.81 | 8 | 8.47 |
| 14 | 9.96 | 14 | 8.1 | 14 | 8.84 | 8 | 7.04 |
| 6 | 7.24 | 6 | 6.13 | 6 | 6.08 | 8 | 5.25 |
| 4 | 4.26 | 4 | 3.1 | 4 | 5.39 | 19 | 12.5 |
| 12 | 10.84 | 12 | 9.11 | 12 | 8.15 | 8 | 5.56 |
| 7 | 4.82 | 7 | 7.26 | 7 | 6.42 | 8 | 7.91 |
| 5 | 5.68 | 5 | 4.74 | 5 | 5.73 | 8 | 6.89 |

Slaytın altında özet istatistikler ve doğrusal regresyon yazılıdır: $\mu_X = 9{,}0$, $\sigma_X = 3{,}317$, $\mu_Y = 7{,}5$, $\sigma_Y = 2{,}03$, $Y = 3 + 0{,}5X$, $R^2 = 0{,}67$ [Anscombe 73].

Bu değerler python ile her küme için ayrı hesaplandı: dört kümede de $\mu_X = 9$, $\mu_Y = 7{,}50$, örneklem standart sapması $\sigma_X = 3{,}317$, $\sigma_Y \approx 2{,}03$, regresyon kesişimi 3,00, eğimi 0,50 ve $R^2 = 0{,}67$ çıktı. Yani slayttaki değerler doğrudur.

### 4.2 Tablodan yorum

Hoca öğrencilere önce yalnız tabloya bakarak bu kümeler arasında bir örüntü, eğilim ya da anomali görüp görmediklerini sordu. Öğrenciler A, B ve C'de X değerlerinin aynı olduğunu fark etti. Bir öğrenci X büyüdükçe Y'nin de büyüdüğünü önerdi; hoca bunun tersine örnekler de bulunduğunu (X büyük ama Y küçük olan satırlar) gösterdi. Sonuç: yalnız tabloya bakarak bu kümeleri yorumlamak çok zordur.

### 4.3 Grafikten yorum

"Looking at Data" slaytında aynı dört küme saçılım grafiği olarak çizilir (ekrandan, 00:35:00):

- **Set A:** Noktalar dağınık ama genel bir artış eğilimi vardır. Ortalamada X arttıkça Y de artar; gürültülü doğrusal bir ilişki.
- **Set B:** Noktalar bir parabol üzerindedir; ilişki doğrusal değildir. Y önce artar, X yaklaşık 11 civarında tepe yapar, sonra azalır.
- **Set C:** Noktalar neredeyse kusursuz bir doğru üzerindedir; X orantılı olarak arttıkça Y de artar. Tek bir nokta (X = 13, Y = 12.74) bu doğrudan çok uzaktadır. Hoca grafikte aykırı değerin çok daha kolay fark edildiğini vurguladı.
- **Set D:** Bir nokta dışında bütün noktalarda X = 8'dir; Y bu noktalarda değişir ama X değişmez. Yani Y, X'e bağlı değildir. Tek bir nokta (X = 19, Y = 12.5) ayrı durur.

> **Hocanın vurgusu:** Bu kadar küçük bir görselle örüntüleri, eğilimleri ve aykırı değerleri çok daha kolay tarif edip yorumlayabiliyoruz. Bu yüzden veriye bakmak ve onu ayrıntılı keşfetmek önemlidir; veri görselleştirme veri madenciliğinin kritik bir parçasıdır.

> **Ek bilgi (derste anlatılmadı):** Set D'de regresyon doğrusunun eğimini neredeyse tamamen X = 19 olan tek nokta belirler; bu nokta çıkarılırsa X sabit kaldığı için eğim tanımsız olur. Bu tür noktalara regresyonda büyük olasılıkla "etkili gözlem" (influential point) denir.

## 5. Aykırı değer ve hata

Bir öğrencinin sorusu üzerine hoca aykırı değer (outlier) ile hatayı (error) ayırdı. Sınıfta 2,25 m boyunda bir basketbolcu olsaydı, sınıfın geri kalanına göre aykırı değer olurdu: normalden (sınıfın boy dağılımından) sapar ama bu değer mümkündür, gürültü ya da hata değildir. Ama veride 5,3 m gibi bir boy görülürse bu aykırı değer değil hatadır, çünkü böyle bir boy olamaz.

- **Aykırı değer:** olabilecek ama normalden sapan değer.
- **Hata:** bir sorun ya da aksaklık nedeniyle veriye girmiş, gerçekte oluşması mümkün olmayan değer.

## 6. Tek değişkenli grafikler

### 6.1 Grafik türleri

Tek değişken görselleştirilecekse kullanılan grafikler slaytta listelenir (ekrandan, 00:40:00): nokta grafiği (dot plot), kutu-bıyık grafiği (box-and-whisker plot), histogram, jitter grafiği, hata çubuğu grafiği (error bar plot) ve kümülatif dağılım fonksiyonu. İki ya da daha çok değişken için başka grafikler kullanılır; seçim ihtiyaca göre yapılır. Örnekler için boy, kilo, bel, kalça ve kan basıncı gibi sayısal niteliklerden oluşan bir veri kümesi kullanıldı.

<!-- BELİRSİZ: 00:42-00:44 arasında basit bir nokta/çizim örneği (xlim, ylim, x ve y koordinatları) anlatılmış; bu anın karesi yok, altyazı anlaşılmıyor. -->

### 6.2 Histogram

Histogram, belirli bir sayısal değişkenin dağılımını gösterir; dikey eksen sıklıktır (frekans). Slayttaki R kodu (ekrandan, 00:45:00):

```r
hist(dataset$bp.sys, col = "lightblue",
     xlab = "Systolic Blood Pressure", main = "Blood Pressure")
```

Çıkan grafikte x ekseni 80-220 arasındaki sistolik kan basıncı, y ekseni 0-1000 arası sıklıktır. 10 birimlik aralıklarla çizilen dağılım 110-120 aralığında tepe yapar (yaklaşık 970), 120-130 aralığı yaklaşık 860'tır; sağa doğru uzun bir kuyruk vardır (sağa çarpık dağılım).

Aynı veri aralık (bin) sayısı değiştirilerek tekrar çizilir (ekrandan, 00:50:00):

```r
hist(dataset$bp.sys, col = "lightblue", breaks = seq(80,220,by=2),
     xlab = "Systolic Blood Pressure", main = "Blood Pressure")
```

`breaks = seq(80,220,by=2)` aralıkları 2 birim genişliğe indirir. Bu durumda grafikte 100, 110, 120, 130, 140 gibi yuvarlak değerlerde belirgin sivri tepeler görünür (en yüksek tepe 120'de, 400'ün üstünde). Bin genişliği değiştirilince aynı verinin görünüşü belirgin şekilde değişir.

<!-- BELİRSİZ: Hocanın sivri tepeleri nasıl yorumladığı altyazıda okunamıyor. -->

> **Ek bilgi (derste anlatılmadı):** Yuvarlak değerlerdeki bu sivri tepeler büyük olasılıkla ölçümü yapanların değeri en yakın 10'a yuvarlamasından kaynaklanır ("rakam tercihi", digit preference). Geniş aralıklı histogram bu ölçüm alışkanlığını gizler, dar aralıklı histogram ortaya çıkarır.

### 6.3 Çubuk grafik (bar graph)

Çubuk grafik de tek değişkenlidir ve bir değerin görülme sıklığını gösterir; dikey eksen yine sıklıktır. Hoca histogramdan farkını sordu. Bir öğrenci histogramın bir veri dağılımı gösterdiğini, x ekseninde aralıklar bulunduğunu, çubuk grafikte ise x eksenindeki öğeler arasında bir ilişki olmadığını söyledi; hoca bunu doğruladı ve hangi tür veri için kullanıldığını sordu: çubuk grafik kategorik veri içindir (örneğin diyabet: evet / hayır).

Görsel fark şudur: çubuk grafikte her kategori arasında boşluk vardır, çünkü bunlar ayrı şeylerdir. Histogramda çubuklar arasında boşluk yoktur, çünkü veri süreklidir ve aralıklar birbirini izler.

Hoca ayrıca bir grafiğe dikdörtgen ve metin ekleyerek belirli bir bölgeyi ya da tepeyi vurgulamanın mümkün olduğunu, bunun Python'da da benzer şekilde yapılabildiğini, böylece grafiğe daha fazla bilgi gömülebileceğini söyledi.

### 6.4 Kutu grafiği (box plot)

Kutu grafiği bir değişkenin maksimum, minimum, çeyrek değerlerini ve medyanını gösterir (ekrandan, 00:55:00). Slayttaki örnekte "AGE" değişkeni için yıl ekseni 0-100 arasıdır:

- En üstteki bıyık ucu: maksimum.
- Kutunun üst kenarı: $Q_3$ (75. yüzdelik).
- Kutunun içindeki çizgi: medyan.
- Kutunun alt kenarı: $Q_1$ (25. yüzdelik).
- En alttaki bıyık ucu: minimum.
- Kutunun yüksekliği: IQR (çeyrekler arası açıklık).

**Ortalama ve medyan.** Hoca ortalama ile medyanın farkını sordu. Bir öğrencinin de söylediği gibi ortalama, değişkendeki tüm değerlerin aritmetik ortalamasıdır: herkesin boyu toplanıp kişi sayısına bölünür. Ama ortalama aykırı değerlere duyarlıdır: grupta çok uzun bir kişi varsa ortalama boy yükselir. Medyan ise değerler sıralandığında ortadaki değerdir ve aykırı değerlerden bu kadar etkilenmez; bu yüzden çoğu zaman tercih edilir.

**IQR ve aykırı değer.** $Q_3$ ile $Q_1$ arasındaki farka IQR denir:

$$IQR = Q_3 - Q_1$$

Hocanın anlatımına göre 1,5 IQR'nin üstünde ve altında kalanlar genellikle aykırı değer sayılır, aradakiler normal kabul edilir.

> **Ders sonrası not:** Hoca kuralı kısaca "1,5 IQR'nin üstü ve altı" diye söyledi. Doğrusu sınırların kutunun kenarlarından ölçülmesidir: üst sınır $Q_3 + 1{,}5 \cdot IQR$, alt sınır $Q_1 - 1{,}5 \cdot IQR$. Bu sınırların dışında kalan noktalar aykırı değer olarak tek tek çizilir; bu durumda bıyıklar minimum ve maksimuma değil, sınırların içindeki en uç değerlere kadar uzanır.

**Nitelikleri karşılaştırmak.** Kutu grafikleri nitelikleri karşılaştırmak için de kullanılır (ekrandan, 01:00:00):

```r
boxplot(dataset, col = rainbow(6), ylab = "Appropriate Units")
```

Grafikte yan yana altı kutu vardır: Height (boy), Weight (kilo), Waist (bel), Hip (kalça), bp.sys (sistolik kan basıncı), bp.dia (diyastolik kan basıncı). Kutuların dışında kalan küçük daireler aykırı değerlerdir; özellikle bp.sys'in üst tarafında çok sayıda aykırı nokta vardır.

Hoca kutu grafiğinin bir bakıma histograma benzediğini, çünkü o da bir dağılımı özetlediğini söyledi ve hangi niteliğin daha çok varyans gösterdiğini sordu. Cevap kiloydu: boy kolayca artırılıp azaltılamaz, ama kilo alınıp verilebilir, bu yüzden kilonun yayılımı (varyansı) daha büyüktür.

## 7. İki ve daha çok değişkenli grafikler

### 7.1 Saçılım grafiği (scatter plot)

İki vektörü ya da iki değişkeni çizmenin temel yolu saçılım grafiğidir. X ve Y değişkenlerinin ilişkisini gösterir: doğrusal, doğrusal olmayan ya da hiç ilişki olmayabilir; iki değişkenin birlikteliği gözlenebilir. Slayttaki örnek (ekrandan, 01:20:00):

```r
plot(dataset$Hip, dataset$Waist,
     xlab = "Hip", ylab = "Waist",
     main = "Circumference (in cm)", pch = 2, col = "blue")
```

Grafikte x ekseni kalça çevresi (yaklaşık 40-140 cm), y ekseni bel çevresidir (yaklaşık 60-130 cm). Noktaların büyük çoğunluğu 75-140 arasındaki kalça değerlerinde, sağa doğru yükselen yoğun bir bulut oluşturur: güçlü pozitif ilişki. Kalça değeri yaklaşık 40 olan tek bir nokta kırmızı daireyle "Possible Outlier" (olası aykırı değer) olarak işaretlenmiştir.

### 7.2 Çizgi grafiği (line plot)

Çizgi grafiği, grafikteki noktaları birbirine bağlar. Özellikle zaman serisi ya da sıralı veriler için yararlıdır. Slayttaki örnek bir şirketin belirli bir süredeki hisse fiyatını gösterir; noktalar sıralı olduğu için bir çizgiyle birleştirilir. Aynı grafiğe birden çok seri konarak karşılaştırma yapılabilir; örnekte iki teknoloji şirketinin hisse fiyatları aynı grafikte, bir lejantla gösterilmiştir.

<!-- BELİRSİZ: Çizgi grafiği slaytlarının karesi yok; şirket adları altyazıdan alındı. -->

### 7.3 Mozaik grafik (mosaic plot)

Mozaik grafik iki ya da üç değişkeni gösterebilir; slayttaki örnek iki değişkenlidir (ekrandan, 01:25:00). Konu, üreme çabası ile kuşlarda sıtma arasındaki ilişkidir: dişi büyük baştankaralar deneysel olarak yumurta alma işlemine tabi tutulmuş ve sıtma görülme durumu kaydedilmiştir. Olumsallık (contingency) tablosu:

|  | Kontrol grubu | Yumurta alma grubu | Satır toplamı |
|---|---|---|---|
| Sıtma | 7 | 15 | 22 |
| Sıtma yok | 28 | 15 | 43 |
| Sütun toplamı | 35 | 30 | 65 |

Mozaik grafikte iki sütun vardır (Control, Egg removal); dikey eksen göreli sıklıktır (0-1). Kontrol sütununda alttaki kırmızı (sıtma) bölüm $7/35 = 0{,}2$, yumurta alma sütununda $15/30 = 0{,}5$ yüksekliğindedir; geri kalan sarı bölüm "No malaria"dır. Sütun genişlikleri grupların büyüklüğüyle (35 ve 30) orantılıdır. Oranlar python ile kontrol edildi.

Slaytta R kodu da vardır:

```r
library(vcd)
mosaic(HairEyeColor, shade=TRUE, legend=FALSE)
```

Hoca mozaik grafiğin çubuk grafiğe, histograma ya da pasta grafiğine hangisine daha çok benzediğini sordu. Öğrenciler pasta grafiğini önerdi. Hoca da pasta grafiği gibi burada da değişkenlerin sürekli değil kategorik olduğunu (sıtma / sıtma yok), parçaların bir bütünü oluşturduğunu ve kategorilerin oran dağılımının görüldüğünü söyledi. Üç değişkenli mozaik grafiklerin de mümkün olduğunu ama okunmasının daha zor olduğunu ekledi.

## 8. Grafik dürüstlüğü

Grafikler yanlış ya da yanıltıcı bir mesaj vermek için de kullanılabilir. Hoca bu bölümde bir haber kanalının ekran görüntülerinden örnekler gösterdi.

### 8.1 Kesik eksen

"Graphical Integrity" slaytındaki grafik, bir vergi indirimi süresi dolarsa en yüksek vergi oranının nasıl değişeceğini gösterir (ekrandan, 01:30:00). İki çubuk vardır: "NOW" %35, "JAN. 1, 2013" %39,6. Ama dikey eksen 0'dan değil 34'ten başlar (34, 36, 38, 40, 42).

Hoca grafiğin türünü ve ne mesaj verdiğini sordu. Öğrenciler bunun bir çubuk grafik olduğunu ve iki oran arasındaki farkın yalnız 4,6 puan olduğunu, ama grafikte çok büyük görüldüğünü söyledi. Hoca normalde bir çubuk grafiğin sıfırdan başlaması gerektiğini, burada eksen kesildiği için küçük bir farkın büyük gösterildiğini ve görselleştirme kullanılarak belli bir mesajın verildiğini açıkladı.

Hesap (python ile kontrol edildi):

- Gerçek oran: $39{,}6 / 35 \approx 1{,}13$; ikinci değer birincinin yalnız yaklaşık %13 fazlasıdır.
- Grafikte görünen çubuk yükseklikleri eksen 34'ten başladığı için $35 - 34 = 1$ ve $39{,}6 - 34 = 5{,}6$ birimdir; ikinci çubuk birincinin yaklaşık 5,6 katı yüksek görünür.

### 8.2 Eşit olmayan zaman aralıkları

İkinci örnek, çeyrek bazında iş kaybı grafiğidir (ekrandan, 01:35:00): Aralık '07 için 7 milyon, Eylül '08 için 9 milyon, Mart '09 için 13,5 milyon, Haziran '10 için 15 milyon. Bir öğrenci grafiğin yanıltıcı olduğunu söyledi; hoca nasıl yanıltıcı olduğunu sordu ve açıkladı: x ekseni eşit ölçeklenmemiştir. Zaman aralıkları aynı değildir; belirli aylar seçilmiştir. Aralık 2007'den sonraki çeyrek Mart olmalıyken Eylül seçilmiş, aradaki fark 9 ay olmuştur; ama noktalar eksende eşit aralıklıymış gibi çizilmiştir. Bu bilerek yapılmıştır: iş kaybının düz bir doğru boyunca, doğrusal ve hızla arttığı izlenimi verilmek istenmiştir. Yani grafik insanları yanıltmak için tasarlanmıştır.

<!-- BELİRSİZ: Hocanın bu grafiğin bağlamı hakkındaki ek yorumları (01:36:53-01:38:35) altyazıda okunamıyor; siyasi bağlam nota alınmadı. -->

## 9. İyi görselleştirme ilkeleri ve grafik seçimi

### 9.1 Edward Tufte

Hoca görselleştirme alanında önemli bir isim olarak Edward Tufte'yi tanıttı (ekrandan, 01:40:00). Slaytta Tufte'nin üç kitabı vardır: *The Visual Display of Quantitative Information* (ikinci baskı), *Envisioning Information* ve *Visual Explanations: Images and Quantities, Evidence and Narrative*.

### 9.2 Chartjunk'tan kaçının

"Avoid Chartjunk" slaytında chartjunk, mesajdan dikkati dağıtan gereksiz görsel öğeler diye tanımlanır (ekrandan, 01:45:00). Örnek grafik, Ocak-Eylül aylarına ait yüzdeleri (yaklaşık %6 ile %18 arası) gösteren bir çubuk grafiktir; arka planı renklidir ve her çubuğun üstünden geçen yoğun dikey ve yatay ızgara çizgileri vardır.

Hoca grafiğin iyi mi kötü mü olduğunu ve neyin çıkarılabileceğini sordu. Grafik dağınık ve gereksiz karmaşıktır. Izgaralar ve çubukların üstündeki çizgiler kaldırılabilir; arka plan rengi de mesaja bir katkı yapmadığı için kaldırılabilir.

Ardından daha kötü örnekler gösterildi. 3B bir pasta grafiği örneğinde kırmızı alan maviden büyük görünür ama ne kadar büyük olduğu bilinemez; bir öğrencinin de belirttiği gibi renkler etiketlerle uyuşmaz (kırmızı bölüme mavi, maviye kırmızı etiket konmuştur), etiketler eksik, renklendirme kötü ve oranlar yazılmamıştır.

> **Hocanın vurgusu:** Pasta grafikten uzak durmanızı öneririm. Bir nedenle kullanmanız gerekirse en azından dağılımın oranlarını (yüzdeleri) yazın; böylece hangisinin ne kadar büyük olduğu karşılaştırılabilsin.

Bir başka örnekte birçok 3B şeklin iç içe geçtiği bir grafik vardır: hangisinin büyük, hangisinin küçük olduğu anlaşılmaz; bazı öğeler arkada gizli, bazıları yan yanadır ve etiket yoktur. Bir ihracat grafiğinde de gereksiz 3B görüntüler, amaçsız silindir şekilleri ve arka plan resmi kullanılmıştır; hoca silindir şekillerine hiç gerek olmadığını, normal bir çubuk grafiğin yeteceğini söyledi.

"eagerpies.com" slaytında (ekrandan, 02:00:00) üç kötü örnek bir arada görülür: farklı boy ve kalınlıkta, saydam renk katmanlı 3B silindirlerden oluşan bir grafik; "En sevdiğiniz 3 pasta?" anketinin gerçek bir pasta fotoğrafı üzerine çizilmiş pasta grafiği (yalnız bir dilimde %47 büyük yazılı); ve dilimleri dışarı çekilmiş 3B bir pasta grafiği. Hoca pasta fotoğrafından öğrenilebilecek tek şeyin, yenen kısmın yarıdan az olduğu olduğunu esprili bir dille söyledi. 3B pasta grafiğinde de hangi dilimin ne kadar büyük olduğu tam söylenemez. Bir öğrencinin önerisi üzerine hoca, gerekirse tek grafik yerine dört ayrı grafik kullanmanın da uygun olduğunu, her veri için tek bir grafikle sınırlı olunmadığını belirtti.

> **Hocanın vurgusu:** Genel olarak 3B şekiller her şeyi daha kötü yapar, anlamsız grafikler üretir. Oranları ve karşılaştırmaları göstermek için daha etkili yollar bulmalısınız.

### 9.3 Ne göstermek istiyorsunuz? Grafik seçimi

"Chart Suggestions — A Thought-Starter" diyagramı, ortadaki "What would you like to show?" (Ne göstermek istiyorsunuz?) sorusundan dört dala ayrılır (ekrandan, 01:50:00):

```text
Karşılaştırma (Comparison)
  Öğeler arasında (Among Items)
    Öğe başına iki değişken      -> değişken genişlikli sütun grafiği
    Öğe başına bir değişken
      Çok kategori               -> tablo ya da gömülü grafikli tablo
      Az kategori, çok öğe       -> çubuk grafik
      Az kategori, az öğe        -> sütun grafiği
  Zaman içinde (Over Time)
    Çok dönem, döngüsel veri     -> dairesel alan grafiği
    Çok dönem, döngüsel olmayan  -> çizgi grafiği
    Az dönem, tek ya da az kategori -> sütun grafiği
    Az dönem, çok kategori       -> çizgi grafiği
İlişki (Relationship)
  İki değişken                   -> saçılım grafiği
  Üç değişken                    -> kabarcık grafiği
Dağılım (Distribution)
  Tek değişken, az veri noktası  -> sütun histogramı
  Tek değişken, çok veri noktası -> çizgi histogramı
  İki değişken                   -> saçılım grafiği
  Üç değişken                    -> 3B alan grafiği
Bileşim (Composition)
  Zamanla değişen, az dönem
    Yalnız göreli farklar önemli -> yığılmış %100 sütun grafiği
    Göreli ve mutlak farklar     -> yığılmış sütun grafiği
  Zamanla değişen, çok dönem
    Yalnız göreli farklar önemli -> yığılmış %100 alan grafiği
    Göreli ve mutlak farklar     -> yığılmış alan grafiği
  Statik
    Bütünün basit payı           -> pasta grafiği
    Toplama ekleme/çıkarma       -> şelale grafiği
    Bileşenlerin bileşenleri     -> alt bileşenli yığılmış %100 sütun grafiği
```

Hoca diyagramı şöyle özetledi: dağılım gösterilecekse az veri noktası için sütun histogramı, çok veri noktası için çizgi histogramı kullanılabilir. Zaman içinde değişen sürekli bir şey karşılaştırılacaksa çizgi grafiği, döngüsel veri varsa dairesel alan grafiği seçilebilir; çok kategori varsa yine çizgi grafiği, az ya da tek kategori varsa sütun grafiği kullanılabilir. Zamanla değişen bileşim için yığılmış çubuk grafikleri kullanılabilir. Bu diyagram, görselleştirme için hangi araç ya da grafiğin kullanılacağına yön bulmak için bir başlangıç noktasıdır.

### 9.4 Çubuklar ve çizgiler

"Bars vs. Lines" slaytında aynı değerler dört grafikte gösterilir (ekrandan, 01:55:00). Üst sırada kadın (yaklaşık 45 inç) ve erkek (yaklaşık 54 inç) boyları, alt sırada 10 yaşındakiler (yaklaşık 45 inç) ve 12 yaşındakiler (yaklaşık 54 inç) vardır; her sıranın solunda çubuk grafik, sağında iki noktayı birleştiren çizgi grafiği bulunur.

Hoca hangi grafiğin daha uygun olduğunu sordu. Öğrenciler çubuk grafiği seçti. Kadın/erkek verisi için çizgi grafiği uygun değildir, çünkü veri sürekli değildir; bunlar iki ayrı kategoridir ve çizgi grafiği yalnız sürekli veri için uygundur. 10 ve 12 yaş örneği daha zordur: yaş sıralı olduğu için çizgi grafiği daha uygun gibi görünür. Ama 11 yaşındakiler hakkında hiçbir bilgi yoktur ve değişim yıl yıl izlenmemektedir; bu iki grup da birer kategori gibidir, bu yüzden burada da çubuk grafik daha iyidir.

> **Hocanın vurgusu:** Bir eğilimi, zaman içindeki değişimi görmek istiyorsanız en iyi seçenek çizgi grafiğidir. Oranlarınız varsa çizgi grafiği iyi bir fikir olmayabilir; oranları göstermek için çubuk grafik gibi grafikler daha iyidir.

## 10. Algısal doğruluk: hangi görsel kodlama daha iyi okunur?

Hoca bu bölümü öğrencilere tahmin yaptırarak işledi.

### 10.1 Uzunluk

İki çubuk (A ve B) gösterildi. B'nin daha uzun olduğu herkes için açıktı. Hoca B'nin A'dan kaç kat uzun olduğunu sordu. Öğrencilerin tahminleri 3, 3,25, 3,45, 4, 5, 6 gibi değerlerdi; çoğunluk 3 ile 4 arasında birleşti. Doğru cevap 4'tü: B, A'nın 4 katı uzunluktadır. Uzunluk oranını tahmin etmek görece kolaydır ve hata payı küçüktür.

### 10.2 Eğim

"How much steeper slope?" slaytında iki doğru parçası vardır (ekrandan, 02:10:00): A dike yakın, dik bir doğru; B yataya yakın, hafif eğimli bir doğrudur. A'nın daha dik olduğu konusunda herkes anlaştı, ama "kaç kat daha dik?" sorusuna gelen tahminler 4, 5, 6 ve 16 gibi çok dağınık değerlerdi. Hoca eğimi karşılaştırmanın uzunluktan çok daha zor olduğunu söyledi.

<!-- BELİRSİZ: Eğim sorusunun doğru cevabı altyazıda geçmiyor. -->

### 10.3 Alan

Bir sonraki örnekte iki daire (ya da alan) karşılaştırıldı. B'nin A'dan büyük olduğu konusunda uzlaşıldı, ama kaç kat büyük olduğu sorusuna 2, 3 gibi farklı cevaplar geldi. Hoca bunun daha zor olduğunu, çünkü burada tek bir boyut değil iki boyut bulunduğunu söyledi: bir şeklin diğerinden büyük olduğu görülse de alanını tahmin etmek zordur.

> **Ders sonrası not:** Hoca alan karşılaştırmasında "çapın karekökünü de hesaba katmak gerekir" dedi. Doğrusu, dairenin alanı çapın (ya da yarıçapın) karesiyle orantılıdır: $A = \pi r^2$. Çap 2 katına çıkınca alan 4 katına çıkar; bu yüzden göz alan oranını genelde olduğundan küçük tahmin eder.

<!-- BELİRSİZ: Alan sorusunun slaytı karelerde yok; şekillerin daire mi kare mi olduğu ve doğru cevap altyazıdan çıkmıyor. -->

### 10.4 Renk yoğunluğu

"How much darker?" slaytında açık gri bir daire (A) ve daha koyu gri bir daire (B) vardır (ekrandan, 02:15:00). Tahminler yine dağıldı. Hoca renk yoğunluğunun derecesini yargılayamadığımızı söyledi: oran 5 de olabilir, 50 de, 4 de. Söylenebilecek tek şey B'nin A'dan koyu olduğudur, ama ne kadar koyu olduğu bilinemez. Kırmızı, sarı, mavi, yeşil gibi farklı renkler işin içine girince karşılaştırma daha da zorlaşır. Bir renk ölçeği (skala) eklemek tahmini kolaylaştırır, ama ölçekle bile hangi değerin ne kadar büyük olduğunu okumak zordur.

### 10.5 Özet: en etkili kodlama

Hoca bölümü şöyle özetledi: bir şeyleri karşılaştırmak, oranları kesin ya da daha doğru görmek gerekiyorsa bu bilgiyi göstermenin en etkili yolu konumdur (değişkenler arasındaki konum farkı) ya da çubuk grafikteki gibi uzunluktur. Bu yüzden çizgi grafiği, nokta grafiği gibi konuma dayanan ya da çubuk grafik gibi uzunluğa dayanan grafikler en iyi seçeneklerdir. En az etkili olan renktir; açı, alan ve farklı şekiller de karşılaştırmayı zorlaştırır.

### 10.6 Pasta ve çubuk grafik

"Pie vs. Bar Charts" slaytında aynı veri iki şekilde gösterilir; başlık "Pazarın %65'ini B ve C şirketleri kontrol ediyor" der (ekrandan, 02:20:00). Soldaki pasta grafikte A-F şirketlerinin payları dilimler halinde, sağdaki yatay çubuk grafikte "Company Percentages of Total Market Share" başlığıyla %0-40 ekseninde gösterilir. Çubuk grafikte B yaklaşık %40, C yaklaşık %25, D yaklaşık %17, A yaklaşık %10, E yaklaşık %7, F yaklaşık %1'dir (değerler eksenden okunan yaklaşık değerlerdir; B + C = %65 başlıkla uyumludur).

Hoca hangisinin daha etkili olduğunu sordu. Bir öğrenci pasta grafiğin A'nın E'den ne kadar büyük olduğunu söylemediğini belirtti. Hoca bunu doğruladı: çubuk grafikte boyutlar kesin olarak karşılaştırılabilir; örneğin B'nin D'nin iki katından fazla, C'nin yaklaşık iki katı olduğu kolayca söylenebilir. Pasta grafik hangi dilimin büyük, hangisinin küçük olduğunu gösterir, ama yüzdeler yazılmadan oransal olarak ne kadar büyük ya da küçük olduğu söylenemez. Bu yüzden hoca çubuk grafiği pasta grafiğe tercih ettiğini, pasta grafik kullanılacaksa yüzdelerin mutlaka eklenmesi gerektiğini söyledi.

### 10.7 Sıralı veri için renk

Renk kullanılacaksa sıralı (ordinal) verilerde parlaklık (luminance) ve doygunluk (saturation) kademeli olarak değiştirilmelidir (ekrandan, 02:25:00). Slaytta beş renk skalası gösterilir: koyu griden açık griye, koyu maviden açık griye, bordodan açık sarıya, maviden pembeye ve koyu yeşilden açık griye uzanan kademeli tonlar (kaynak: Zeileis ve ark., 2009, "Escaping RGBland: Selecting Colors for Statistical Graphics").

Dersin sonunda hoca bir makalede kullanılmış, çok sayıda renkten oluşan bir grafik gösterdi ve öğrencilerden yorumlamalarını istedi: bu kadar çok renk varken ölçeği kullanarak bir şey anlamak neredeyse imkânsızdır; küçük bir bölümün kaç birime karşılık geldiği bile anlaşılamaz.

<!-- BELİRSİZ: Ders sonundaki makale grafiği ve hocanın bununla ilgili son örneği (02:23-02:27) karelerde yok, altyazı anlaşılmıyor. -->

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00 ve 00:35:00): Set A, B, C ve D veri kümelerinin (bkz. Bölüm 4.1) özet istatistikleri aynıdır. Bu kümelerde X ile Y arasında bir örüntü, eğilim ya da anomali görüyor musunuz? Her kümenin ilişkisini tarif edin.

> **Çözüm (derste verildi):** Tablodan yorum yapmak çok zordur. Saçılım grafiğinde A gürültülü doğrusal bir artış, B parabolik (doğrusal olmayan) bir ilişki, C neredeyse kusursuz bir doğru ve bir aykırı nokta, D ise X'in sabit olduğu (Y'nin X'e bağlı olmadığı) ve tek bir uç noktanın bulunduğu bir küme gösterir. Dördünde de $\mu_X=9$, $\mu_Y=7{,}5$, $Y=3+0{,}5X$, $R^2=0{,}67$'dir (python ile doğrulandı).

**Soru 2** (derste sözlü, 00:19:11): Bir veri madenciliği probleminiz varsa ve onu çözmek istiyorsanız hangi adımları izlersiniz?

> **Çözüm (derste verildi):** Veri toplama/seçme, ön işleme (temizleme, dönüştürme, etiketleme), veri keşfi ve görselleştirme, algoritma seçimi ve modelleme, değerlendirme (sonuç iyi değilse geri dönme), dağıtım ya da mevcut uygulamaya entegrasyon.

**Soru 3** (derste sözlü, 00:47:33): Çubuk grafik ile histogram arasındaki fark nedir?

> **Çözüm (derste verildi):** Histogram sürekli bir değişkenin dağılımını gösterir; x ekseni ardışık aralıklardır ve çubuklar arasında boşluk yoktur. Çubuk grafik kategorik verinin sıklığını gösterir; x eksenindeki öğeler arasında bir ilişki yoktur ve çubuklar arasında boşluk bırakılır.

**Soru 4** (derste sözlü, 00:53:48): Ortalama ile medyan arasındaki fark nedir?

> **Çözüm (derste verildi):** Ortalama tüm değerlerin aritmetik ortalamasıdır ve aykırı değerlere duyarlıdır (çok uzun bir kişi ortalama boyu yükseltir). Medyan sıralı değerlerin ortasındaki değerdir ve aykırı değerlerden daha az etkilenir.

**Soru 5** (ekrandan, 01:00:00): Kutu grafiklerinde boy, kilo, bel, kalça ve kan basıncı nitelikleri karşılaştırılıyor. Hangi nitelikte daha büyük varyans beklersiniz, neden?

> **Çözüm (derste verildi):** Kilo. Boy kolayca artırılıp azaltılamaz, ama kilo alınıp verilebilir; bu yüzden kilonun yayılımı daha büyüktür.

**Soru 6** (ekrandan, 01:25:00): Mozaik grafik çubuk grafiğe, histograma ya da pasta grafiğine hangisine daha çok benzer?

> **Çözüm (derste verildi):** Pasta grafiğine. İkisinde de değişkenler kategoriktir ve parçalar bir bütünü oluşturur; kategorilerin oran dağılımı görülür. Örnekteki oranlar: kontrol grubunda sıtma $7/35 = 0{,}2$, yumurta alma grubunda $15/30 = 0{,}5$.

**Soru 7** (ekrandan, 01:30:00): En yüksek vergi oranının %35'ten %39,6'ya çıkacağını gösteren çubuk grafik ne tür bir grafiktir ve neden yanıltıcıdır?

> **Çözüm (derste verildi, hesap python ile kontrol edildi):** Çubuk grafiktir. Dikey eksen 0 yerine 34'ten başlar; gerçek fark 4,6 puan (oran $39{,}6/35 \approx 1{,}13$) iken ikinci çubuk birincinin yaklaşık $5{,}6/1 = 5{,}6$ katı yüksek görünür.

**Soru 8** (ekrandan, 01:35:00): Çeyreklere göre iş kaybı grafiği (Aralık '07: 7 milyon, Eylül '08: 9 milyon, Mart '09: 13,5 milyon, Haziran '10: 15 milyon) neden yanıltıcıdır?

> **Çözüm (derste verildi):** X ekseni eşit ölçeklenmemiştir; tarihler arasındaki süreler farklı olduğu halde noktalar eşit aralıklı çizilmiştir. Bu, iş kaybının düz bir doğru boyunca doğrusal arttığı izlenimini vermek için yapılmıştır.

**Soru 9** (ekrandan, 01:45:00): "Avoid Chartjunk" slaytındaki çubuk grafik iyi mi kötü mü? Daha sade hale getirmek için ne çıkarılabilir?

> **Çözüm (derste verildi):** Grafik gereksiz karmaşıktır. Yoğun ızgara çizgileri, çubukların üstünden geçen çizgiler ve renkli arka plan mesaja katkı yapmadığı için kaldırılabilir.

**Soru 10** (ekrandan, 01:55:00): Kadın/erkek boyları ve 10/12 yaş boyları için çubuk grafik mi çizgi grafiği mi uygundur?

> **Çözüm (derste verildi):** İkisinde de çubuk grafik. Kadın/erkek ayrı kategorilerdir, veri sürekli değildir. 10 ve 12 yaş sıralı görünse de 11 yaşa ait veri yoktur ve yıllık değişim izlenmemektedir; bu iki grup da kategori gibidir.

**Soru 11** (derste sözlü, 02:07:26): İki çubuktan B, A'dan kaç kat uzundur? Aynı soruyu eğim, alan ve renk koyuluğu için de yanıtlayın (ekrandan, 02:10:00 ve 02:15:00).

> **Çözüm (derste verildi):** Uzunlukta tahminler 3-4 civarında toplandı, doğru cevap 4'tür. Eğim, alan ve renk koyuluğu sorularında tahminler çok dağıldı; bu kodlamalarda yalnız hangisinin büyük olduğu söylenebilir, kaç kat olduğu güvenilir şekilde tahmin edilemez. <!-- BELİRSİZ: Eğim, alan ve renk sorularının doğru sayısal cevapları derste söylenmedi. -->

**Soru 12** (ekrandan, 02:20:00): Aynı pazar payı verisini gösteren pasta grafik ve çubuk grafikten hangisi daha etkilidir?

> **Çözüm (derste verildi):** Çubuk grafik. Çubuk grafikte boyutlar kesin karşılaştırılabilir (örneğin B, D'nin iki katından fazladır). Pasta grafikte yüzdeler yazılmadan oransal fark söylenemez.

## Dersin Toparlaması

Bu derste veri madenciliği sürecinde veri keşfinin ve görselleştirmenin yeri işlendi. Süreç bir soruyla başlar; veri elde edilir, keşfedilir, modellenir ve sonuçlar görselleştirilerek iletilir. Her adımdan geri dönülebilir. Anscombe dörtlüsü, aynı özet istatistiklere sahip verilerin tamamen farklı yapılar gizleyebileceğini, bu yüzden veriye mutlaka grafikle bakılması gerektiğini gösterdi. Veri türleri (nominal, ordinal, sürekli, kesikli) ve aykırı değer ile hata arasındaki fark tanımlandı.

Ardından grafik türleri ele alındı: tek değişken için histogram, çubuk grafik ve kutu grafiği; iki ve daha çok değişken için saçılım, çizgi ve mozaik grafikleri. Son bölümde grafiklerin yanıltıcı kullanımı (kesik eksen, eşit olmayan zaman aralıkları), Tufte'nin chartjunk ilkesi, amaca göre grafik seçimi ve algısal doğruluk tartışıldı: oranları kesin göstermek için konum ve uzunluk en etkili, eğim, alan ve renk ise en zor okunan kodlamalardır. 3B grafiklerden kaçınılmalı, pasta grafik kullanılacaksa yüzdeler yazılmalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
