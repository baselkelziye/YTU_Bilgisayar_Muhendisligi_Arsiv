# Ders 1 Genişletilmiş Notu: Veri Keşfi ve Görselleştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri Keşfi Neden Önemli?
- 2. Veri Bilimi Sürecinde Görselleştirmenin Yeri
- 3. Veri ve Değişken Türleri
- 4. Özet İstatistiklerin Yetersizliği: Anscombe Dörtlüsü
- 5. Görselleştirme Araçlarına Genel Bakış
- 6. Tek Değişkenli Grafikler: Histogram, Bar, Pasta ve Kutu Grafiği
- 7. İki ve Daha Çok Değişkenli Grafikler
- 8. Etkili Görselleştirmenin Beş İlkesi
- 9. Grafik Dürüstlüğü
- 10. Sadelik
- 11. Doğru Grafik Türünü Seçmek
- 12. Algısal Doğruluk Deneyleri
- 13. Rengin Stratejik Kullanımı ve Renk Körlüğü
- 14. Uygulama: Aynı Veriyi Farklı Grafiklerle Göstermek
- Örnek Sorular

## 1. Veri Keşfi Neden Önemli?

Ders, veri madenciliği kapsamında veri keşfi (data exploration) ve görselleştirmenin önemiyle başladı (00:01:27). Hoca dersin planını şöyle çizdi: veri keşfi nedir ve neden önemlidir, verinin kendisi nedir, görselleştirme veri keşfinde neden önemlidir, hangi görselleştirme yöntemleri vardır ve bunları etkili kılan şeyler nelerdir.

Günümüzde analiz edilen verilerdeki temel problem verinin azlığı değil, çokluğudur (00:02:36). Bu kadar çok verinin içinden neye ihtiyaç duyulduğunu, hangi şablonların (pattern) bulunduğunu baştan bilmek çoğu zaman mümkün değildir; hatta aranan şey bulunana kadar onun aranan şey olduğunu fark etmek bile zor olabilir. Hoca bunu "samanlıkta iğne aramaya" benzetti.

Örnek olarak bir şirkette müşteri analizi yapıldığını düşünelim: hangi müşterilerin dolandırıcılık (fraud) yapacağı ya da hangilerinin şirketten ayrılacağı (churn) tahmin edilmek isteniyor (00:03:16). Bu problemi çözmek için hangi değişkenlerin gerektiğini baştan bilmek zordur, çünkü standart bir şirket müşteriler hakkında yüzlerce değişken toplar: demografik bilgiler, operasyonel işlemler, transferler, satın almalar vb. Bunlar yüzlerle, belki binlerle ifade edilen veri noktalarıdır. Zor olan, bu adaylar arasından probleme gerçekten çözüm olacak değişkenleri bulmaktır.

Görselleştirme burada anahtar rol oynar: bir değişken ya da veri şablonu hakkında hızlıca genel bir kanıya varmayı, varsa şablonları çok daha hızlı tespit etmeyi sağlar (00:04:48). Bunun nedeni insanların görsel örüntüleri yakalamakta çok başarılı, sayısal örüntüleri yakalamakta ise başarısız olmasıdır. Hoca bunu şöyle açıkladı: bir milyon satırlık bir Excel dosyasında örüntü ya da anomali olup olmadığını söylemek çok zordur, ama aynı bir milyon nokta bir grafiğe yansıtılırsa çoğu kişi örüntüyü fark eder. Bir fotoğrafa bakınca araba, bisikletli insan, ağaç, trafik işareti ya da sokaktaki bir kedi hemen tanınır; bu iş bilgisayarlar için zordur. Buna karşılık insanlar için soyut sayısal değerlerde trend yakalamak zordur (00:05:57).

Slayttaki tanıma göre (ekrandan, 00:05:00):

- Görselleştirme, verinin görsel ya da tablo biçimine dönüştürülmesidir.
- Görselleştirme verinin özelliklerini anlamaya yardım eder; veri öğeleri ya da nitelikleri arasındaki ilişkiler analiz edilebilir ya da raporlanabilir.
- Veri görselleştirme, veri keşfi için en güçlü ve en çekici tekniklerden biridir: insanlar görsel sunulan büyük miktarda bilgiyi analiz etme yeteneğine sahiptir, genel örüntüleri ve trendleri, aykırı değerleri ve olağandışı örüntüleri yakalayabilir.

## 2. Veri Bilimi Sürecinde Görselleştirmenin Yeri

Bir veri bilimi problemi ilginç bir soruyla başlar (00:06:52). Bu soru bir analitik soru olabilir: kimler dolandırıcılığa yatkındır, kimler şirketi terk edecektir, kimler ürünlerinizi almaya daha meyillidir? Soru yalnız müşterilerle ilgili olmak zorunda değildir: bir fotoğrafta kanser hücresi var mı, otonom bir aracın çektiği fotoğrafta yola bir taş düşmüş mü? Her şey bir problemle başlar; bu bir tahmin, sınıflandırma ya da birliktelik analizi problemi olabilir.

Süreç şöyle ilerler:

- **Soru/problem:** Tahmin edilmek istenen şey belirlenir.
- **Veriyi bulmak ve anlamak:** Hangi verilerle bu sorunun cevaplanabileceği araştırılır. Veri hazır toplanmış olabilir ya da nereden elde edileceği incelenir. İlk başta bütün veri yerine bir örneklem üzerinde istatistiksel çıkarımlar yapılarak verinin, alan bilgisiyle birlikte, probleme çözüm olup olmayacağı bir prototiple denenir (00:08:08). Bu anlama aşamasına veri keşfi denir. Bu aşamada hangi özelliklerin işe yarayacağı, hangilerinin daha önemli, hangilerinin alakasız olduğu keşfedilir.
- **Model eğitimi:** Bulunanlardan yola çıkılarak bir model eğitilir.
- **Test ve doğrulama:** Model test edilir, doğrulanır.
- **Paylaşma:** Model canlı sisteme alınır ya da üst yönetimle paylaşılır; "ne öğrendik, bunun hikâyesi ne?" sorularının cevabı görsellerle aktarılır.

> **Hocanın vurgusu:** Model eğitimi veri biliminin belki de yalnız %10'luk bir kısmıdır. Model oluşturma önemlidir ama en önemli şey değildir; en önemli şey doğru veriyi bulmak ve modellemeye hazır hale getirmektir. Veri temizleme, seçme, dönüştürme ve keşif aşamaları sıkıcı görünse de veri biliminin yaklaşık %70'idir. Veri kaliteli değilse, düzgün toplanmamış ve dönüştürülmemişse modeller anlamsız sonuçlar üretir ve yanlış yönlendirir (00:09:45).

Görselleştirme bu süreçte iki yerde önemlidir: veri keşfinde ve sonuçların iletişiminde, yani bulguların aksiyona dönüştürülüp uygulanabilmesi için (00:11:10).

## 3. Veri ve Değişken Türleri

### 3.1 Tablo biçimli veri

Derste "veri" denince tablo (tabular) biçiminde tutulan veri kastedildi (00:11:31). Satırlar nesnelerdir (örneğin her biri bir müşteri ya da her biri ayrı bir fotoğraf karesi), sütunlar ise bu nesnelerin nitelikleridir (attribute). Nitelikler kategorik, sayısal ya da sürekli olabilir. Veri boyutu daha çok özellik ya da satır içerebilir, bu ilkeyi değiştirmez.

### 3.2 Değişken türleri

Slayttaki sınıflandırma şöyledir (ekrandan, 00:15:00):

- **Tanımlayıcı (kategorik) değişkenler**
  - Nominal (değerler arasında sıra yok): cinsiyet, göz rengi, ırk grubu. Göz rengi mavi, yeşil ya da siyah olabilir ama aralarında bir sıralama yoktur.
  - Ordinal (değerler arasında doğal bir sıra var): tedaviye yanıt (none, slow, moderate, fast). Hoca ayrıca küçük/orta/büyük beden ölçüsü ve eğitim düzeyi (ilkokul, ortaokul, lise, üniversite) örneklerini verdi.
- **Ölçüm değişkenleri**
  - Sürekli: boy, kilo, tansiyon; hoca kan şekeri ve sıcaklığı da ekledi. Bunlar en yakın tam sayıya yuvarlanabilir ama sıcaklığı hiçbir zaman tam olarak bir tam sayı olarak ölçmek mümkün değildir.
  - Kesikli (değerler tam sayıdır): kardeş sayısı, bir kişinin hastaneye yatış sayısı. "Bir buçuk kardeş" ya da "beş buçuk kez hastaneye gitmek" olmaz.

### 3.3 Değişken türüne göre kullanılabilen işlemler

Değişkenin türüne göre farklı operatörler kullanılabilir (00:15:31):

- **Nominal:** Yalnız eşitlik (eşittir/değildir). Göz rengi siyahtır ya da değildir. Sıralama, çarpma, bölme yapılamaz.
- **Ordinal:** Eşitliğe ek olarak sıralama. "İlkokul ortaokuldan öncedir" denebilir.
- **Sayısal:** Farklılık, eşitlik, büyüklük-küçüklük ve toplama, çıkarma, çarpma, bölme gibi cebirsel işlemlerin hepsi.

## 4. Özet İstatistiklerin Yetersizliği: Anscombe Dörtlüsü

### 4.1 Sayısal tablo

Hoca öğrencilere dört küçük veri seti gösterdi. Her biri 11 satır ve iki değişkenden ($X$, $Y$) oluşur (ekrandan, 00:20:00):

| Set A $X$ | Set A $Y$ | Set B $X$ | Set B $Y$ | Set C $X$ | Set C $Y$ | Set D $X$ | Set D $Y$ |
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

Slaytın altındaki özet istatistikler (Anscombe, 1973): $\mu_X = 9{,}0$, $\sigma_X = 3{,}317$, $\mu_Y = 7{,}5$, $\sigma_Y = 2{,}03$, regresyon doğrusu $Y = 3 + 0{,}5X$, $R^2 = 0{,}67$. Bu değerlerin dört sette de aynı olduğu python ile doğrulandı (her sette $\bar{x}=9$, $\bar{y}=7{,}50$, örneklem standart sapması $s_x=3{,}317$, $s_y\approx2{,}03$, eğim $\approx0{,}50$, kesişim $\approx3{,}00$, $R^2\approx0{,}67$).

Hoca bu tabloya bakarak bir şablon, trend ya da anomali görülüp görülmediğini sordu (00:16:56). Öğrenciler D setinde $X$ değerlerinin neredeyse hep 8 olduğunu, yalnız birinin 19 olduğunu fark etti. Bir öğrenci genel olarak $X$ arttıkça $Y$'nin arttığını söyledi; hoca bunun ters örnekleri de olduğunu gösterdi (örneğin bazı satırlarda $X$ artarken $Y$ azalıyor). A, B ve C setleri için belirgin bir şey söylenemedi. Hoca, yalnız 11 satırda bile sayılar arasındaki ilişkiyi görmenin zor olduğunu, binlerce ya da yüz binlerce satırda bunun imkânsız olacağını vurguladı (00:20:31).

### 4.2 Aynı veri grafikle

Aynı veriler noktalar halinde çizildiğinde (ekrandan, 00:25:00) yorum yapmak çok kolaylaştı:

- **Set A:** Noktalar dalgalı olsa da genel bir pozitif korelasyon vardır; ortalamadan geçen bir doğru çizilebilir. Bu veri bir doğrusal regresyona makul biçimde uyar, bazı hatalar olsa da büyük oranda pozitif ilişki vardır (00:22:13).
- **Set B:** Bir öğrencinin dediği gibi değer bir noktaya kadar artıyor, tepe yapıyor, sonra azalıyor. İlişki doğrusal değildir ama polinom biçiminde belirgin bir örüntü vardır (00:23:33). Hoca buna iki örnek verdi: kampanya SMS'leri önce indirim olarak işe yarar, belli bir noktadan sonra rahatsız etmeye başlar ve firma hakkında olumsuz düşünce oluşturur; insan boyu çocukluktan belli bir yaşa kadar artar, yaşlılıkta kemik erimesiyle biraz kısalır.
- **Set C:** Neredeyse mükemmel bir doğrusal ilişki vardır; $X$ artınca $Y$ doğrusal olarak artar. Tek bir istisna vardır; bu nokta bir aykırı değer (outlier) ya da anomalidir ve grafikte hemen görülür (00:21:35).
- **Set D:** İki değişken arasında doğrudan bir korelasyon yoktur; $X$'teki değişim $Y$'yi açıklamaz. Ayrıca diğerlerinden çok farklı, belirgin bir ayrık değer vardır (00:25:05).

Hoca buradan şu sonucu çıkardı: tablo halinde bakınca görülemeyen şablonlar, aynı veri görsel olarak gösterilince hızlıca yakalandı. Veri boyutu büyüse de görselden örüntüyü yakalama imkânı değişmez. Bu yüzden görselleştirme, veriyi anlamak ve veri keşfi açısından kritik bir aşamadır (00:25:42).

## 5. Görselleştirme Araçlarına Genel Bakış

### 5.1 Değişken sayısına göre grafik türleri

Hoca keşfedilen değişken sayısına göre kullanılabilecek grafikleri sıraladı (00:26:52):

- **Tek değişken:** Dot plot, box plot, histogram, jitter plot, error plot, kümülatif dağılım fonksiyonu (CDF) grafiği.
- **İki değişken:** Bar chart, scatter plot, line plot, log-log plot.
- **İkiden fazla değişken:** Scatter plot matrisi, paralel koordinat grafiği gibi grafikler.

### 5.2 Veri bir vektör olarak

Veri, bir tablo, bir Excel dosyası ya da bir veri çerçevesi (data frame) olarak düşünülebilir (00:27:44). Bu nesne herhangi bir programlama diliyle analiz edilip görselleştirilebilir: Python ya da R kullanılabilir, Tableau gibi hazır araçlar da vardır. Hoca analitik modelleme yapılacaksa programlama arayüzlerinin daha avantajlı olduğunu söyledi. Python'da matplotlib ya da seaborn gibi kütüphanelerle, R'da yerleşik `plot` fonksiyonuyla çizim yapılır.

Bir veri setinin bir sütunu çizildiğinde aslında bir vektör görselleştirilmiş olur; bir veri çerçevesinin her sütunu kendi başına bir vektördür (00:28:57).

### 5.3 `plot()` parametreleri

Basit bir grafikte değiştirilebilecek parametreler: ana başlık (`main`), $x$ ekseni etiketi (`xlab`), $y$ ekseni etiketi (`ylab`) ve eksen sınırları (`xlim`, `ylim`). Slayttaki R örneği (ekrandan, 00:30:00):

```r
plot(sort(dataset$Height), ylim = c(120,200),
     ylab = "Height (in cm)", xlab = "Rank", main = "Distribution of Heights")
```

Bu örnekte boy değerleri önce sıralanmış (`sort`), sonra sıra numarasına (Rank) göre çizilmiştir. Grafikte yaklaşık 4000 kişinin boyu 130-195 cm arasında, ortada yavaş, uçlarda hızlı artan bir eğri oluşturur. Hoca Python'da da benzer bir sözdizimi olduğunu, çizimden önce sıralama gibi dönüşümler uygulanabileceğini söyledi.

> **Ders sonrası not:** Slaytta `ylim` için "x ekseninin aralığını", `xlim` için "y ekseninin aralığını" verir yazıyor. Doğrusu büyük olasılıkla tersidir: `xlim` $x$ ekseninin, `ylim` $y$ ekseninin aralığını belirleyen iki elemanlı vektördür (koddaki `ylim = c(120,200)` de $y$ eksenini 120-200 cm ile sınırlar).

## 6. Tek Değişkenli Grafikler: Histogram, Bar, Pasta ve Kutu Grafiği

### 6.1 Histogram

Histogram, bir değişkenin dağılımını gösteren ve veri keşfi açısından çok kullanışlı bir grafiktir (00:30:21). Her aralık için $y$ ekseninde frekans, yani o aralıkta kaç değer görüldüğü gösterilir. Hocanın gösterdiği örnekte 80-90 arasında yaklaşık 50, 90-100 arasında 220 değer vardı.

Histogram yanılsamaya yol açabilir (00:31:15). Örnekteki histogramda 110-120 aralığındaki bütün değerlerin aşağı yukarı eşit (yaklaşık 1000 civarında) dağıldığı izlenimi doğuyordu. Ama aralıklar onar birimlik değil ikişer birimlik barlarla çizilince, aslında 118-120 aralığında çok yüksek bir frekans olduğu, diğer aralıkların daha düşük kaldığı ortaya çıktı. Bu yüzden barların genişliği önemlidir; R'da bu genişlik `breaks` parametresiyle belirlenir.

### 6.2 Bar grafiği ve histogramdan farkı

Hoca bar grafiğinin histogramdan farkını sordu (00:32:35). Sohbetten gelen cevap şuydu: histogram sayısal değerleri gösterir, bar grafiğinde ise kategorik etiketler vardır ve her birinin ne kadar tekrarlandığı gösterilir. Hoca bu cevabı doğruladı.

Slayttaki örnek, 1999'da ABD'de 15-19 yaş arasındaki gençlerin en sık on ölüm nedenidir (ekrandan, 00:35:00):

| Ölüm nedeni | Frekans |
|---|---|
| Accidents | 6.688 |
| Homicide | 2.093 |
| Suicide | 1.615 |
| Malignant tumor | 745 |
| Heart disease | 463 |
| Congenital abnormalities | 222 |
| Chronic respiratory disease | 107 |
| Influenza and pneumonia | 73 |
| Cerebrovascular diseases | 67 |
| Other tumor | 52 |
| All other causes | 1.653 |

Toplam ölüm sayısı $n = 13.778$'dir (python ile toplandı, tutarlı). Burada her bar farklı bir kategoridir (kaza, cinayet, intihar...); aynı sayısal değişkenin devamı değildir. Histogramda ise her bar sayısal bir değer aralığıdır ve bir sürekli değişkenin dağılımını gösterir; hocanın örneğindeki histogram normal dağılıma oldukça yakın bir şekle sahipti (00:33:58).

Görsel fark da vardır: bar grafiğinde barlar birbirinden ayrıktır, çünkü kategoriler birbirinden bağımsızdır. Histogramda barlar bitişik çizilir, çünkü aralıklar birbirinin devamıdır; histogramda boşluk varsa bu, o aralıkta değer olmadığı içindir (00:34:50).

Uygulamada bir fark daha vardır (00:35:27). Bir veri çerçevesinde frekans hazır değildir. Bar grafiği çizmek için önce her kategorinin kaç satırda geçtiği sayılmalıdır; R'da `table` fonksiyonu bunu yapar, sonra `barplot` ile çizilir. Python'da da önce sayım yapılıp sayılar frekans olarak verilir. Histogramda buna gerek yoktur, araç aralıklara düşen değerleri kendisi sayar (00:36:31).

### 6.3 Grafikte bir bölgeyi vurgulamak

Özellikle bulguları başkalarına aktarırken belli bir bölgeyi öne çıkarmak faydalıdır (00:36:39). Hocanın örneğinde normal dağılıma benzeyen bir kilo histogramında yüksek kilolu, yüksek riskli bölge vurgulanıyordu. Bunun için histogramın üzerine bir dikdörtgen (rectangle) ve tepesine "riskli bölge" gibi bir metin eklemek yeterlidir.

### 6.4 Pasta grafiği

Hoca pasta grafiğinin nitelik olarak histograma mı bar grafiğine mi benzediğini sordu (00:37:44). Öğrenciler bar grafiği dedi, gerekçe olarak da kategorik olmasını gösterdi. Hoca bunu doğruladı: dilimler 1, 2, 3 diye numaralanınca sayısal değer gibi algılanabilir, ama aslında elma, armut, portakal gibi bağımsız kategorilerdir. Pasta grafiği bar grafiğiyle aynı şeyi ifade eder; tek fark, pastanın bütününün %100'ü temsil etmesidir. Hoca bu grafik türünü genel olarak tavsiye etmediğini baştan söyledi.

### 6.5 Kutu grafiği (box plot)

Hoca kutu grafiğinin histograma mı bar grafiğine mi benzediğini sordu (00:39:12). Bir öğrenci histogram dedi; hoca gerekçeyi şöyle tamamladı: kutu grafiği de histogram gibi tek bir sürekli değişkenin dağılımını gösterir.

Slayttaki kutu grafiğinde (ekrandan, 00:40:00) yaş değişkeni için şu öğeler işaretlidir:

- **Minimum ve maksimum:** Bıyıkların (whisker) uçları.
- **$Q_1$:** Kutunun alt kenarı (birinci çeyrek).
- **Medyan ($Q_2$):** Kutunun içindeki çizgi. Tam ortada olmak zorunda değildir.
- **$Q_3$:** Kutunun üst kenarı (üçüncü çeyrek).
- **IQR:** Kutunun yüksekliği.

Medyan, bütün değerler sıralandığında ortadaki (ortanca) değerdir (00:40:36). Ortalamada (mean) sorun şudur: az sayıda uç değer ortalamayı orta noktadan kaydırabilir. Medyan sıralanmış verinin ortasındaki değer olduğu için aykırı değerlere karşı daha tutarlıdır (00:41:03).

IQR (interquartile range, çeyrekler açıklığı) şöyle tanımlanır:

$$IQR = Q_3 - Q_1$$

Hoca yaş üzerinden sayısal bir canlandırma yaptı (00:42:09): minimum 0, $Q_1$ yaklaşık 19-20, medyan 33, $Q_3$ 50, maksimum 82 olsun. Bu durumda IQR, 50 ile $Q_1$ arasındaki farktır.

IQR aykırı değer tespitinde kullanılır: belirli bir sınırın dışında kalan değerler potansiyel aykırı değer sayılır. Hoca bunun genel bir istatistiksel yaklaşım olduğunu, aykırı değer tespitinde otomatik olarak kullanıldığını, ama her zaman böyle olmak zorunda olmadığını söyledi (00:43:42).

> **Ders sonrası not:** Hoca sınırı "medyandan $\pm 1{,}5 \times IQR$" diye anlattı (00:42:52). Yaygın kullanılan (Tukey) kural büyük olasılıkla şudur: $Q_1 - 1{,}5 \times IQR$'nin altında ya da $Q_3 + 1{,}5 \times IQR$'nin üstünde kalan değerler olası aykırı değerdir. Hocanın örneğinde ($Q_1 \approx 20$, $Q_3 = 50$) $IQR = 30$, sınırlar $20 - 45 = -25$ ve $50 + 45 = 95$ olur.

Kutu grafiği, histogramın dikey bir versiyonu gibi düşünülebilir ve birden çok değişken için yan yana çizilip karşılaştırma yapılabilir (00:43:55). Slayttaki örnek (ekrandan, 00:45:00):

```r
boxplot(dataset, col = rainbow(6), ylab = "Appropriate Units")
```

Grafikte altı değişken vardır: Height, Weight, Waist, Hip, bp.sys, bp.dia. Hoca hangi değişkende en az varyasyon olduğunu sordu. Bir öğrenci açık mavi kutuyu (Hip) gösterdi, çünkü değerler birbirine yakın, dar bir aralığa sıkışmıştı (00:44:34). Hoca, kutunun ($Q_1$ ile $Q_3$ arası) dar olmasının varyasyonun düşük olduğunu gösterdiğini, kutusu geniş olan değişkenlerin varyasyonunun daha yüksek olduğunu açıkladı.

**Soru:** Varyasyonu değerlendirirken aykırı değerlere de bakmamız gerekmez mi? **Cevap:** Aslında aykırı değerlere de bakmak gerekir; çok sayıda aykırı değer varyansı artırabilir. Ama genel bir kanı edinmek için $Q_1$-$Q_3$ arasının genişliği varyans ve sapma hakkında fikir vermeye yeterlidir (01:01:46).

## 7. İki ve Daha Çok Değişkenli Grafikler

### 7.1 Scatter plot

İki değişken kullanılıyorsa scatter plot (serpme grafiği) uygun bir örnektir (01:02:32). Hoca hangi tür verilerin scatter plot'ta çizilebileceğini sordu. Cevap: iki değişken de sayısal olmalıdır. Kesikli değerler de olabilir, sürekli değerler de; önemli olan noktalarla ifade edilebilmeleridir. Kategorik değerler scatter plot'ta gösterilemez (01:03:13).

Scatter plot'un avantajı, ayrık değerleri, anomalileri ve iki değişken arasındaki ilişkiyi görmeyi sağlamasıdır. Slayttaki örnekte (ekrandan, 01:00:00) kalça ve bel çevresi çizilmiştir:

```r
plot(dataset$Hip, dataset$Waist,
     xlab = "Hip", ylab = "Waist",
     main = "Circumference (in cm)", pch = 2, col = "blue")
```

Grafikte iki değişken arasında pozitif bir korelasyon vardır ve sol altta "Possible Outlier" (olası aykırı değer) olarak işaretlenmiş tek bir nokta görülür. Hoca ayrıca eksenlerin illa sıfırdan başlamak zorunda olmadığını belirtti (01:04:13).

### 7.2 Line plot

Line plot (çizgi grafiği) de iki sayısal değişkeni gösterir, ama farkı vardır (01:04:32). Bir öğrencinin dediği gibi sinyal ya da zaman verisi gibi sürekli ve sıralı değerler içindir. Line plot'ta her $x$ değerine yalnız bir $y$ değeri karşılık gelmelidir (01:05:14). Scatter plot için bu bir zorunluluk değildir: aynı $x_1$ değerine $y_1$, $y_2$, $y_3$ gibi birden çok nokta düşebilir. Böyle bir veride çizgi çizilirse anlamsız şekiller oluşur.

Line plot özellikle sinyal, sıralı veri ve zaman serileri için güçlüdür, çünkü bir değişkenin zaman üzerindeki değişimini gösterir. Slayttaki örnek (ekrandan, 01:05:00) bir hisse senedinin kapanış fiyatıdır:

```r
plot(t1, D2$DELL, type="l", main='Dell Closing Stock Price',
     xlab='Time', ylab='Price $')
```

Birden çok seri aynı grafiğe eklenip lejant konabilir; böylece serilerin hangi noktalarda örtüştüğü, hangi noktalarda ayrıştığı ya da zıt yönde hareket ettiği karşılaştırılabilir (01:06:56).

### 7.3 Mozaik grafiği

Mozaik grafiği (mosaic plot) kategorik değerlerin frekans dağılımını göstermek için kullanılır (01:07:52). İki ya da üç değişkenle çizilebilir, ama çoğunlukla iki değişkenle kullanılır. Hocanın örnekleri: aşı olanlarla olmayanların hastalığı geçirme oranlarının karşılaştırılması; kontrol grubu ve tedavi grubunda sıtmaya yakalanma oranlarının karşılaştırılması. Üçüncü bir kategori eklenebilir, ama grafik karışır ve verimli olmaz (01:08:41).

### 7.4 Scatter plot matrisi

Bazen bütün veri setini birlikte görmek istenir (01:08:53). Bunun için değişkenlerin ikili scatter plot'ları bir matris olarak çizilir: yaş-kilo, yaş-boy, kilo-boy ilişkileri aynı anda görülür. Matrisin köşegenin bir tarafı diğer tarafının transpozudur. Bu tür genel bakışlar faydalı olabilir.

## 8. Etkili Görselleştirmenin Beş İlkesi

Hoca, görselleştirmenin kendi başına bir şey ifade etmediğini, etkili olması için bazı konulara dikkat etmek gerektiğini söyledi (01:09:51). Veri keşfi ya da iletişim bağlamında etkili bir görselleştirmenin beş temel özelliği vardır (ekrandan, 01:10:00):

- 1. Grafik dürüstlüğü (have graphical integrity)
- 2. Basit tutmak (keep it simple)
- 3. Doğru gösterimi kullanmak (use the right display)
- 4. Rengi stratejik kullanmak (use color strategically)
- 5. Veriyle hikâye anlatmak (tell a story with data)

Son ilke için hoca şunu söyledi: görsellerle aslında verinin hikâyesi anlatılmaya çalışılır; bu hikâyeyi tanımlayıp görseli düzgün biçimde hikâyeleştirmek, mesajın etkili aktarılmasına katkı sağlar (01:10:15).

## 9. Grafik Dürüstlüğü

### 9.1 Kesik eksenli bar grafiği

İlk örnek, Ocak 2013'te vergi indirimleri kalkarsa en yüksek vergi oranının ne olacağını gösteren bir haber grafiğiydi (01:10:59). Bir öğrenci, %35'ten %39,6'ya geçişin çok devasa bir fark gibi gösterildiğini, oysa farkın yaklaşık 4,6 puan olduğunu söyledi. Hoca bunun bir "algı operasyonu" olduğunu belirtti: barların boyutlarına bakınca fark sanki 5 ya da 10 kat artmış gibi görünüyor.

Hoca grafiğin türünü sordu; cevap bar grafiğiydi (01:12:29). Bar grafiği frekans ya da oran gösterdiği için ekseni sıfırdan başlamalıdır; yüzde gösteriliyorsa eksen genellikle 0-100 arasında olmalıdır. Bu grafikte eksen 34'ten başlıyordu. Eksen sıfırdan başlatılınca %35 ile %39,6 arasındaki farkın o kadar dramatik olmadığı görüldü (01:13:56).

> **Hocanın vurgusu:** Böyle grafikler çok risklidir. Bariz bir ajandanız olduğu belli olunca güven kaybolur; bir kez güven kaybedildikten sonra yaptığınız bütün analitik sonuçlara ve veriyle ilgili çıkarımlara da güven kalmaz (01:13:27).

### 9.2 Eşit olmayan zaman aralıkları

İkinci örnek "Job Loss by Quarter" (çeyreklere göre iş kaybı) başlıklı bir haber grafiğiydi (ekrandan, 01:15:00). Grafikteki noktalar şunlardı: Aralık 2007'de 7 milyon, Eylül 2008'de 9 milyon, Mart 2009'da 13,5 milyon, Haziran 2010'da 15 milyon. Öğrenciler zaman ekseninde eşit olmayan atlamalar olduğunu fark etti (01:14:43). Hoca başlığın "çeyreklik" dediğini, ama noktaların çeyreklere karşılık gelmediğini, aynı aylar bile seçilmediğini gösterdi (01:15:02). Noktalar eşit aralıklıymış gibi yerleştirilince iş kaybı sürekli ve doğrusal artıyormuş gibi görünüyor. Gerçek veride ise artış hızı dönemden döneme farklıdır: önce yavaş, sonra çok hızlı bir artış, ardından belirgin bir yavaşlama vardır (01:16:55).

> **Hocanın vurgusu:** Görselleştirmede de istatistikte de veriyi istediğiniz yöne bükebilirsiniz, ama bu doğru olduğu anlamına gelmez. Veri ne söylüyorsa onu göstermek gerekir; bazen istemediğiniz şeyleri gösterebilir, ama gerçeği yansıtmak lazımdır. Araştırmada sonuçları rakip çalışmalardan iyi göstermek için farklı noktalardan veri seçmek gerçeği değiştirmez ve sonradan ciddi sorunlara yol açar (01:18:25).

## 10. Sadelik

Hoca, görselleştirmede mümkün olduğunca sadeleştirme gerektiğini, ne kadar basitse o kadar iyi olduğunu söyledi ve bu konuda Edward Tufte'nin çalışmalarını önerdi (01:19:36).

### 10.1 Üç boyutlu bar grafiği

İlk örnek, üç boyutlu çizilmiş bir bar grafiğiydi (01:20:37). Hoca üç boyutun veriyi anlamaya katkısı olup olmadığını sordu; bir öğrenci yalnız okumayı zorlaştırdığını söyledi. Barların yatayda hangi değere karşılık geldiğini okumak zorlaşır. Aynı grafik iki boyutlu çizildiğinde hiçbir anlam kaybı olmaz, hatta değerler daha iyi okunur (01:21:19).

> **Hocanın vurgusu:** Genel bir prensip olarak üç boyutlu görsellerden kesinlikle kaçınmak lazım. Ne kadar sadeleştirebiliyorsanız görsel o kadar iyidir (01:21:28).

### 10.2 Üç boyutlu pasta grafiği

İkinci örnek, iki dilimli üç boyutlu bir pasta grafiğiydi (01:21:42). Hoca dilimlerin yüzde kaç olduğunu sordu: yarıya yakın görünüyor ama %50 mi, %49 mu, %40 mı, belli değil. Düzeltmek için öğrencilerle birlikte şunlar sayıldı:

- İki boyutlu çizmek.
- Yüzdeleri yazmak (örneğin %45 ve %55).
- Etiketleri doğru yerleştirmek: grafikte kırmızı dilime "mavi pikseller", mavi dilime "kırmızı pikseller" yazılmıştı (01:23:00).

### 10.3 Gereksiz ızgara ve renkler

Üçüncü örnekte barların arkasında yoğun dikey çizgiler vardı (01:23:33). Bir öğrenci bu çizgilerin anlam katmadığını, gözü yorduğunu söyledi. Hoca bu çizgilerin kaldırılabileceğini, turkuaz rengin de anlamsız olduğunu gösterdi. Sadeleştirilmiş grafik çok daha hızlı anlaşılıyordu; üzerine ince yatay çizgiler eklenince seviyeleri okumak daha da kolaylaştı (01:24:19).

> **Hocanın vurgusu:** Çıkarabiliyorsanız ve bir anlam kaybı olmuyorsa çıkarın (01:24:59).

### 10.4 Süslü ve anlamsız grafikler

Hoca internetten bulunmuş gerçek örnekler gösterdi: önde arkada üst üste binen ve bazı değerleri hiç görünmeyen üç boyutlu grafikler, hediye kutusu şeklinde barlar, yatay silindirler, arka planına muz resmi konmuş bir grafik, iç içe ve farklı yükseklikte pasta dilimleri (01:25:09). Bunların hiçbirinden bir sayı ya da çıkarım elde edilemiyordu. Bir öğrencinin önerisi doğrultusunda düzeltme yolu şuydu: üç-dört değişkeni tek bir üç boyutlu görsele yığmak yerine farklı veri noktalarını ayrı grafiklerle göstermek. Ayrıca yatay barların dikey barlardan daha zor okunduğu belirtildi (01:27:26).

## 11. Doğru Grafik Türünü Seçmek

### 11.1 Grafik seçim şeması

Etkili kullanımın bir koşulu da grafiğin veri tipiyle uyumlu olmasıdır (01:29:30). Hoca bunun için bir şema gösterdi (ekrandan, 01:30:00). Şemanın merkezinde "Ne göstermek istiyorsunuz?" sorusu vardır:

| Amaç | Durum | Önerilen grafik |
|---|---|---|
| Karşılaştırma, nesneler arasında | Öğe başına iki değişken | Variable width column chart |
| Karşılaştırma, nesneler arasında | Öğe başına bir değişken, çok kategori | Table with embedded charts |
| Karşılaştırma, nesneler arasında | Öğe başına bir değişken, az kategori | Bar chart (çok öğe), column chart (az öğe) |
| Karşılaştırma, zaman içinde | Çok periyot | Circular area chart (döngüsel veri), line chart (döngüsel olmayan veri) |
| Karşılaştırma, zaman içinde | Az periyot | Column chart (tek ya da az kategori), line chart (çok kategori) |
| İlişki | İki değişken | Scatter chart |
| İlişki | Üç değişken | Bubble chart |
| Dağılım | Tek değişken | Column histogram (az veri noktası), line histogram (çok veri noktası) |
| Dağılım | İki değişken | Scatter chart |
| Dağılım | Üç değişken | 3D area chart |
| Bileşim (composition) | Zamanla değişen, az periyot | Stacked 100% column chart, stacked column chart |
| Bileşim | Zamanla değişen, çok periyot | Stacked 100% area chart, stacked area chart |
| Bileşim | Durağan | Pie chart (bütünün basit payı), waterfall chart (birikim ya da bütünden çıkarma), stacked 100% column chart with subcomponents |

Hoca ilişki ve korelasyon ölçmek için scatter plot'un, üçüncü değişkeni nokta büyüklüğüyle gösteren bubble chart'ın uygun olduğunu söyledi (01:31:07). Üç boyutlu alan grafiği şemada olsa da hoca iki boyuttan yukarı çıkmamaya özen gösterilmesini önerdi (01:31:59).

### 11.2 Bar mı, line mı?

Hoca aynı veriyi bar ve line chart olarak gösteren iki örnek verdi (ekrandan, 01:35:00):

- Üstte: kadın ve erkeklerin ortalama boyu (inç).
- Altta: 10 yaşındakilerin ve 12 yaşındakilerin ortalama boyu (inç).

Kadın-erkek örneği için öğrenciler bar chart'ın doğru olduğunu söyledi, çünkü iki ayrık, birbirinden bağımsız kategori söz konusudur (01:33:32). Line chart sürekli bir değişkeni ifade eder; kadın-erkek verisini çizgiyle bağlamak, sanki "kadın"dan "erkek"e doğru devam eden bir değişken varmış algısı yaratır. Bu gösterim kesinlikle yanlıştır (01:34:25).

Yaş örneğinde bir öğrenci, yaş ilerledikçe boyun da arttığını, bu yüzden çizginin kabul edilebileceğini söyledi. Hoca bunun kabul edilebilir bir yaklaşım olduğunu, ama 10 ve 12 yaşındakilerin de farklı kategoriler olduğunu, hatta aynı kişilerin ortalaması bile olmayabileceğini belirtti (01:35:01). Amaç ortalamada ne kadar artış olduğunu göstermekse (örneğin 10'dan 12'ye hızlı, 12'den 14'e yavaş bir artış) çizgi kullanılabilir; aksi halde bar chart daha uygundur.

### 11.3 Trend için line chart

Bir hisse senedinin zamana göre fiyatı gibi bir trend gösteriliyorsa line chart uygundur (01:36:26). Bu bir zaman serisidir; aynı değişkenin zamana göre nasıl değiştiği tek bir grafikte kolayca görülür. Bar chart burada kullanılmaz, çünkü veri kategorik değildir. Line chart sıralı ve sürekli değerlerdeki trend ve değişimleri görmek için faydalıdır, ama kategorik değerleri göstermek için anlamsızdır.

### 11.4 Pasta grafiğinden ne okunabilir?

Hoca yenmiş ve yenmemiş kısmı gösteren bir pasta grafiği gösterip ne söylenebileceğini sordu (01:37:16). Bir öğrenci göz kararı bir şey söylenebileceğini, ama net bir rakam çıkarılamayacağını söyledi. Hoca, kesin söylenebilecek tek şeyin yarıdan azının yendiği olduğunu, göz kararıyla çeyrekten biraz fazlası denebileceğini, ama oranın %25 ile %50 arasında herhangi bir değer olabileceğini belirtti (01:38:06). Kesin değer gerekiyorsa pasta grafiği uygun değildir; bar chart ile düzeyler çok daha kolay ölçülür. Pasta grafiği mecburen kullanılıyorsa oranlar mutlaka sayıyla yazılmalıdır. Üç boyutlu pasta grafiğinde, öndeki ya da yukarıdaki bir dilim gerçekte küçük olduğu halde daha büyük görünebilir (01:39:49).

### 11.5 Yığılmış bar grafiği

Son örnek, aylara göre Central, West, East ve South bölgelerinin yığılmış (stacked) bar grafiğiydi (01:40:20). Hoca bu grafiğin sorununu sordu. Bir öğrenci, alt kırılımlar üzerinden (örneğin yalnız Central bölgesi için) kesin bir çıkarım yapmanın zor olduğunu, grafiği ayırmanın daha mantıklı olacağını söyledi (01:41:28). Hoca bunu doğruladı: bu grafikte yalnız toplamlar karşılaştırılabilir (hangi ay toplamda en yüksek, hangisi en düşük); bölgelerin birbirine göre büyüklüğü okunamaz (01:42:13).

Çözüm olarak her ay için dört bölgenin yan yana barları ya da her bölge için ayrı bir grafik çizilebilir; gerekirse toplam için de ayrı bir bar grafiği eklenir (01:42:51).

> **Hocanın vurgusu:** Her şeyi tek bir grafikte birleştirmek zorunda değilsiniz. Detaylar kayboluyorsa birleştirmenin katkısı yoktur; istediğiniz kadar grafik üretebilirsiniz. Önemli olan iletişimdir: görsel anlaşılıyor mu, buradan bir karar alınabilir mi (01:43:12)?

## 12. Algısal Doğruluk Deneyleri

### 12.1 İlişki için scatter plot ve üç boyut uyarısı

İlişki ya da korelasyon gösterilecekse en uygun yol scatter plot'tur; ilişkinin pozitif, negatif ya da hiç olmadığı bununla görülebilir (01:59:55). Hoca örnek olarak meyvelerin yenilebilirliği ile lezzetini noktalarla gösteren basit bir grafik verdi. Üç boyutlu scatter plot'lardan ise, renkleri ve noktaları iç içe geçtiği için bir çıkarım yapılamaz; scatter plot her zaman iki boyutlu ve iki değişkenle çizilmelidir (02:01:37).

**Soru:** Üç boyutlu grafikler gradyanları gözlemlemek için kullanılamaz mı? **Cevap:** Orada haklılık payı var. Gradyanın hangi yoldan aktığını, yerel optimuma mı global optimuma mı gittiğini anlamak için üç boyutlu yüzey kullanılabilir. O örnekte amaç birimleri karşılaştırmak değil, akışın yönünü görmektir. Ama genel olarak, değerlerin karşılaştırılması gereken durumlarda üç boyutlu şekiller uygun değildir (02:01:48).

### 12.2 Uzunluk, eğim, alan ve koyuluk

Hoca algısal olarak hangi görsel kodlamanın ne kadar verimli olduğunu bir dizi soruyla gösterdi (02:03:23):

- **Uzunluk:** İki bardan (A ve B) B'nin A'nın kaç katı olduğu soruldu (ekrandan, 02:05:00). Tahminler 3-4 arasındaydı; gerçek değer 4'tür. Tahminler oldukça tutarlıydı.
- **Eğim:** İki doğrudan A'nın B'den kaç kat daha dik olduğu soruldu. Tahminler 2,5 ile 5 arasında dağıldı; gerçek değer 4'tür. Öğrenciler bunun öncekinden zor olduğunda hemfikirdi (02:06:14).
- **Alan:** İki daireden B'nin alanının A'nın kaç katı olduğu soruldu. Tahminler 3,5 ile 9 arasında çok geniş dağıldı; gerçek değer 8'dir. Alan yalnız bir değişkene değil, yarıçapın karesine bağlı olduğu için tahmin daha zordur (02:08:06).
- **Koyuluk:** İki gri daireden B'nin A'dan kaç kat koyu olduğu soruldu (ekrandan, 02:10:00). Bu sorunun net bir cevabı bile yoktur, çünkü koyuluğun neye göre ölçüleceği belirsizdir (02:09:44).
- **Renk skalası:** Bir renk skalasına göre kodlanmış iki değerin oranı soruldu; skala verilse bile rengin skalada tam nereye düştüğünü kestirmek zordur (02:10:24).

Buradan çıkan genel prensip (02:11:24): konum, yükseklik ya da uzunlukla yapılan karşılaştırmalar (bar chart, scatter plot, line chart) kolay algılanır ve etkilidir. Eğim ve açıya geçince zorlaşır, alanda daha da zorlaşır; yoğunluk, koyuluk, renk ve şekil en verimsiz kodlamalardır. İçi boş halka (donut) grafikleri, hem dilimi hem boşluğu değerlendirmeyi gerektirdiği için işi daha da zorlaştırır (02:12:51).

### 12.3 Pasta mı, bar mı?

Aynı pazar payı verisi hem pasta hem bar grafiği olarak gösterildi (02:13:08). Öğrencilerin hepsi bar grafiğinin daha kolay anlaşıldığını söyledi. Bar grafiğinde örneğin B şirketinin pazar payının C'den yaklaşık 15 puan fazla olduğu hemen görülebiliyordu. Pasta grafiğinde ise yalnız sıralama (B > C > D) söylenebiliyor, aradaki farkın büyüklüğü okunamıyordu.

### 12.4 Renkli harita

Renkler, haritalarda genel bir resim edinmek için kullanılabilir (02:14:36). Hocanın gösterdiği harita, ABD'de 1971-2000 döneminde yağışın buharlaşma-terleme (evapotranspirasyon) ile kaybedilen tahmini oranını gösteriyordu (ekrandan, 02:15:00); slaytın başlığı "Least Effective" idi. Haritada 0,1'lik aralıklarla 13 ayrı renk sınıfı vardı. Hangi bölgelerde değerin yüksek, hangilerinde düşük olduğu genel olarak söylenebiliyordu, ama tek bir bölgenin değerini okumak ya da iki bölgeyi birebir karşılaştırmak neredeyse imkânsızdı.

## 13. Rengin Stratejik Kullanımı ve Renk Körlüğü

### 13.1 Renk sayısı ve paletler

Hoca bir makaleden alınmış, kromozomlara göre çok sayıda renkle boyanmış bir grafik gösterdi (02:15:59). Birinci kromozomda kırmızının oranı, kırmızının yeşile oranı ya da morun oranı gibi hiçbir çıkarım yapılamıyordu. İki sorun vardı: çok sayıda renk ayırt etmeyi imkânsızlaştırıyordu ve renkler arasındaki oranlar okunamıyordu.

> **Hocanın vurgusu:** Renk ya da şekil kullanıyorsanız sayısı en fazla 5, en çok 8 olmalı; 3-5 renk uygundur. 5'in üstüne çıktıkça algılamak zorlaşır, 8'in üstü neredeyse imkânsızdır (02:17:11).

Renk mutlaka kullanılacaksa, değerin şiddetinin artıp azalmasını göstermek için gökkuşağı renkleri yerine aynı rengin farklı tonlarından oluşan paletler kullanmak daha uygundur (02:17:46).

### 13.2 Renk körlüğü

Renk körlüğü çoğu zaman fark edilmeyen ama önemli bir sorundur (02:18:48). Hoca, istatistiklere göre dünyadaki erkeklerin yaklaşık %10'unun renk körü olduğunu söyledi; 3,5 milyar erkek varsayımıyla bu en az 350 milyon kişi eder ($0{,}10 \times 3{,}5 \times 10^9 = 3{,}5 \times 10^8$).

Slayttaki türler (ekrandan, 02:20:00):

- **Protanop ve deuteranop:** Kırmızı/yeşil eksikliği. Aynı fotoğrafı bambaşka renklerde görürler.
- **Tritanop:** Mavi/sarı eksikliği. Kırmızıyı görür ama yeşilimsi tonları göremez.

Bu yüzden "mavi şunu gösteriyor" denildiğinde, karşıdaki kişi maviyi görmüyor olabilir; renk kullanımı titizlikle yapılmalıdır (02:20:14).

> **Ek bilgi (derste anlatılmadı):** Renk körlüğünün erkeklerdeki sıklığı kaynaklarda büyük olasılıkla %8 civarında verilir; hocanın verdiği %10 yuvarlanmış bir değerdir. Renk körleri için güvenli paletler (örneğin viridis) hem ton hem parlaklık değiştirdiği için bu kişilerce de ayırt edilebilir.

## 14. Uygulama: Aynı Veriyi Farklı Grafiklerle Göstermek

Dersin sonunda hoca küçük bir uygulama yaptı (02:20:49). Senaryo, öğrencilere dersi almadan önce ve aldıktan sonra "Veri madenciliği hakkında ne düşünüyorsunuz?" diye bir anket yapılmasıydı. Tahtaya yazılan veri (ekrandan, 02:25:00):

| Cevap | Before (önce) | After (sonra) |
|---|---|---|
| No idea | 10 | 12 |
| Love it | 3 | 7 |
| Like it | 20 | 15 |
| Hate it | 17 | 16 |

Her iki sütunun toplamı 50'dir (python ile kontrol edildi). Görev, bu veriyi kalitesine bakmadan olabildiğince çok farklı grafik türüyle göstermekti (02:23:03).

Öğrencilerin ve hocanın birlikte bulduğu gösterimler (02:30:21 - 02:35:56):

- Yan yana (gruplanmış) bar grafiği: her cevap için önce ve sonra barları.
- Aynısının transpozu: önce ve sonra grupları içinde dört cevabın barları.
- Yığılmış (stacked) bar grafiği: önce ve sonra için birer sütun, içinde cevapların payları.
- Önce ve sonra için ayrı ayrı pasta grafiği (yüzdelik dağılım).
- Çizgi grafiği: her cevabın öncesinden sonrasına değişimi.
- Mozaik grafiği: $x$ ekseninde cevaplar, her birinin içinde önce/sonra renkleri.
- Üç boyutlu nokta grafiği: eksenler önce/sonra, cevap kategorisi ve sayı.
- Isı haritası (heatmap): mozaik grafiğine benzer biçimde.

Bir öğrenci, çizgi grafiğinin yalnız iki zaman noktasıyla ne kadar anlamlı olduğundan emin olmadığını, veri daha çok periyoda bölünseydi daha uygun olacağını belirtti (02:29:22). Hoca, amacın burada en iyi grafiği seçmek değil çeşitliliği görmek olduğunu söyledi: basit bir veri bile çok farklı yollarla görselleştirilebilir ve bunların arasından uygun olanı seçmek ayrı bir beceridir (02:35:56).

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Aşağıdaki dört veri setinde (Set A-D, her biri 11 satır) bir şablon, trend ya da anomali görüyor musunuz? Görüyorsanız hangisinde ne görüyorsunuz? (Tablo için Bölüm 4.1'e bakın.)

> **Çözüm:** Sayısal tablodan yalnız D setinde $X$'in neredeyse hep 8 olduğu (biri 19) söylenebilir. Grafikle bakınca: A'da pozitif, yaklaşık doğrusal ilişki; B'de artıp tepe yapan ve azalan eğrisel ilişki; C'de neredeyse kusursuz doğrusal ilişki ve tek bir aykırı değer; D'de doğrudan ilişki yok ve belirgin bir aykırı nokta. Dört setin ortalaması, standart sapması, regresyon doğrusu ($Y = 3 + 0{,}5X$) ve $R^2 = 0{,}67$ değeri aynıdır.

**Soru 2** (derste sözlü, 00:32:35): Bar grafiği ile histogram arasındaki fark nedir?

> **Çözüm:** Bar grafiği kategorik bir değişkenin her kategorisinin frekansını gösterir; barlar ayrıktır ve frekans önceden sayılmalıdır. Histogram sürekli bir değişkenin değer aralıklarındaki frekansını gösterir; barlar bitişiktir ve frekansı araç kendisi hesaplar.

**Soru 3** (derste sözlü, 00:37:44 ve 00:39:12): Pasta grafiği ve kutu grafiği nitelik olarak histograma mı, bar grafiğine mi benzer?

> **Çözüm:** Pasta grafiği bar grafiğine benzer, çünkü kategorik değerleri gösterir. Kutu grafiği histograma benzer, çünkü tek bir sürekli değişkenin dağılımını gösterir.

**Soru 4** (ekrandan, 00:45:00): Altı değişkenin (Height, Weight, Waist, Hip, bp.sys, bp.dia) kutu grafiklerine bakarak en az varyasyonun hangi değişkende olduğunu söyleyin.

> **Çözüm:** Hip. Kutusu ($Q_1$ ile $Q_3$ arası, yani IQR) en dar olan değişkendir; değerler birbirine yakındır.

**Soru 5** (derste sözlü, 01:02:32 ve 01:04:32): Scatter plot'ta hangi tür değişkenler çizilebilir? Line plot'un scatter plot'tan farkı nedir?

> **Çözüm:** Scatter plot'ta iki sayısal (kesikli ya da sürekli) değişken çizilir, kategorik değişken çizilmez. Line plot sıralı/zaman serisi veriler içindir ve her $x$ değerine tek bir $y$ değeri düşmelidir; scatter plot'ta aynı $x$'e birden çok $y$ düşebilir.

**Soru 6** (derste sözlü, 01:11:07): %35'ten %39,6'ya çıkışı gösteren ve ekseni 34'ten başlayan bar grafiğinde ne yanlıştır?

> **Çözüm:** Bar grafiğinin ekseni sıfırdan başlamalıdır. Eksen kesildiği için yaklaşık 4,6 puanlık fark birkaç kat artış gibi görünür; bu bir grafik dürüstlüğü ihlalidir.

**Soru 7** (ekrandan, 01:15:00): "Job Loss by Quarter" başlıklı grafikte (Aralık 2007: 7 milyon, Eylül 2008: 9 milyon, Mart 2009: 13,5 milyon, Haziran 2010: 15 milyon) ne yanlıştır?

> **Çözüm:** Noktalar çeyreklere karşılık gelmiyor ve aralarındaki süreler eşit değil, ama eksende eşit aralıklı çizilmişler. Bu, artışın sürekli ve doğrusal olduğu yanılgısını yaratır; gerçekte artış hızı dönemden döneme değişir.

**Soru 8** (ekrandan, 01:35:00): Kadın-erkek ortalama boyu ile 10 yaş-12 yaş ortalama boyu bar chart ile mi line chart ile mi gösterilmelidir?

> **Çözüm:** Kadın-erkek bağımsız kategoriler olduğu için bar chart; line chart burada kesinlikle yanlıştır. Yaş gruplarında da bar chart daha uygundur; yalnız artış hızını vurgulamak amaçlanıyorsa çizgi kabul edilebilir.

**Soru 9** (ekrandan, 02:05:00): B barı A barının kaç katı uzunluğundadır? Benzer soru eğim, alan ve koyuluk için de soruldu.

> **Çözüm:** Uzunluk oranı 4, eğim oranı 4, alan oranı 8; koyuluk sorusunun net bir cevabı yoktur. Uzunlukta tahminler 3-4 arasında toplanırken eğimde 2,5-5, alanda 3,5-9 arasına dağıldı. Algı kolaylığı sırası: konum/uzunluk, eğim/açı, alan, koyuluk/renk.

**Soru 10** (derste sözlü, 01:41:21): Aylara göre dört bölgenin yığılmış bar grafiğinde ne sorun vardır ve nasıl düzeltilir?

> **Çözüm:** Yalnız toplamlar karşılaştırılabilir; bölgelerin birbirine göre büyüklüğü okunamaz. Her ay için bölgeleri yan yana barlarla göstermek ya da her bölge için ayrı grafik çizmek (gerekirse toplam için ayrı bir bar grafiği eklemek) daha uygundur.

**Soru 11** (ekrandan, 02:25:00): Önce/sonra anket verisini (No idea 10/12, Love it 3/7, Like it 20/15, Hate it 17/16) kaç farklı grafik türüyle gösterebilirsiniz?

> **Çözüm:** Derste şunlar bulundu: gruplanmış bar grafiği ve transpozu, yığılmış bar grafiği, önce ve sonra için ayrı pasta grafikleri, çizgi grafiği, mozaik grafiği, üç boyutlu nokta grafiği ve ısı haritası.

## Dersin Toparlaması

Bu derste veri keşfinin veri madenciliği sürecindeki yeri ve görselleştirmenin bu süreçteki rolü işlendi. Çok değişkenli büyük verilerde hangi özelliklerin önemli olduğunu baştan bilmek zordur. Anscombe dörtlüsü, özet istatistikleri aynı olan verilerin tamamen farklı yapılar gizleyebileceğini ve grafiğin bu yapıları hemen ortaya çıkardığını gösterdi. Ardından değişken türleri (nominal, ordinal, sürekli, kesikli) ve bunlara uygun grafikler ele alındı: sürekli değişkenler için histogram ve kutu grafiği, kategorik değişkenler için bar grafiği, iki sayısal değişkenin ilişkisi için scatter plot, sıralı veri için line plot, kategorik değişkenlerin birlikte frekansı için mozaik grafiği.

Dersin ikinci yarısında etkili görselleştirmenin ilkeleri gerçek hayattan kötü örneklerle tartışıldı. Eksen sıfırdan başlamalı ve zaman aralıkları dürüst gösterilmelidir; üç boyut ve süslemelerden kaçınılmalıdır; grafik türü veri türüne uymalıdır; karşılaştırma için konum ve uzunluk kullanılmalı, alan, renk ve koyuluktan kaçınılmalıdır; renk az sayıda ve renk körlüğü göz önünde tutularak kullanılmalıdır. Son uygulama, basit bir veri setinin bile birçok farklı grafikle gösterilebileceğini ve aralarından doğru olanı seçmenin ayrı bir beceri olduğunu gösterdi. Hoca, ilerleyen derslerde makine öğrenmesi algoritmalarının yalnız kullanımının değil, matematiksel çalışma prensiplerinin de işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
