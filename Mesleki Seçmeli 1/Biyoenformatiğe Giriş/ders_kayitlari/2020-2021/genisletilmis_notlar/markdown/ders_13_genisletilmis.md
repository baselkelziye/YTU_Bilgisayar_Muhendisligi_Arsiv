# Ders 13 Genişletilmiş Notu: Biyoenformatikte İstatistiksel Veri Analizi: Betimsel İstatistik, Dağılımlar ve Çıkarımsal Yöntemler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Veri analizinin kategorileri ve istatistik
- 2. Betimsel ve çıkarımsal istatistik
- 3. Veri analizi sürecinde yöntem seçimi ve analiz ilkeleri
- 4. Popülasyon, örneklem, parametre ve istatistik
- 5. Veri keşfi, görselleştirme ve istatistiksel çıkarım
- 6. Veri türleri
- 7. Kategorik değişkenlerin keşfi
- 8. Sayısal değişkenler ve histogram
- 9. Merkezî eğilim ölçüleri
- 10. Yayılım ölçüleri
- 11. Veri dönüşümü, standartlaştırma ve normalleştirme
- 12. Değişkenler arası ilişkiler
- 13. Olasılık ve dağılımlar
- 14. Parametre kestirimi ve hipotez testi
- 15. Regresyon ve kümeleme

## 1. Veri analizinin kategorileri ve istatistik

Ders, veri analizinin türleriyle başlar. Slaytta veri analizi üç kategoride verilir (ekrandan, 00:10:00):

- Anlatısal (narrative) analiz: hukuk, sanat gibi alanlar.
- Betimsel (descriptive) analiz: sosyal bilimler.
- İstatistiksel/matematiksel analiz: temel ve uygulamalı bilimler.

Araştırmalarda çoğunlukla bu üç kategori kullanılır; ses ve görüntü verisinin analizi gibi daha özel türler de vardır. Dersin konusu istatistiksel analizdir. İstatistik, bir nesne ya da olgu örneklemi üzerinden anlamlı nicelikler elde etmek olarak tanımlanır. Bu alanda çok terim vardır, ama en önemli yönlerden biri **örneklemedir**: örneklem, genel popülasyonu temsil eder.

İstatistik birçok alanda kullanılır ve makine öğrenmesi, yapay zekâ ve veri bilimi gibi popüler konulara bakışın temelidir. Örneğin bir makine öğrenmesi modelinde kullanılacak özellikleri üretmek için ham veri üzerinde kapsamlı istatistik yapmak gerekir. Hoca bu konuların tek başına bir dönemlik ders olabileceğini, burada özetlenerek geçileceğini söyler.

## 2. Betimsel ve çıkarımsal istatistik

İstatistiğin iki ana kategorisi vardır. **Betimsel istatistik** olguyu ya da veriyi betimler: örneklem bilgisini popülasyondaki "olguyu" açıklamak ya da soyutlamak için kullanır (ekrandan, 00:15:00). **Çıkarımsal istatistik** ise veriden, yani örneklemden popülasyon hakkında bir şey çıkarır.

### 2.1 Seçim örneği

Hoca popülasyon kavramını bir seçim örneğiyle anlatır. İstanbul'da iki ay sonra bir seçim olacağını ve sonucu tahmin etmek istediğimizi düşünelim. En doğru yol, oy kullanma hakkı olan herkesin görüşünü sormaktır. İstanbul'da yaklaşık 20 milyon kişi varsa, en az yarısının, yani yaklaşık 10 milyon kişinin oy hakkı vardır. Bu 10 milyon kişinin hepsine sorulursa elde edilen şey bir tahmin değil, kesin sonuçtur; seçimde olan da budur: herkes oyunu kullanır, oylar sayılır ve sonuç belli olur.

Bir kamuoyu araştırma şirketi için bu imkânsızdır. Şirketler bunun yerine rastgele ya da belirli algoritmalarla popülasyonu temsil eden bir alt küme seçer. Bu alt kümeye **örneklem** denir. On milyon kişi yerine birkaç bin kişiye sorulur ve sonuç **tahmin** edilir.

### 2.2 Popülasyondaki olgular

Popülasyonda aranan ortak olgular ilişki (association), eğilim, nedensellik, trend, örüntü, yayılım ve açıklık gibi istatistiksel özelliklerdir. Hoca bu özelliklerin ki-kare, t testi gibi yöntemlerde kullanıldığını, ama hepsinin bu derste işlenmeyeceğini söyler.

### 2.3 Çıkarımsal istatistik ve neden-sonuç ilişkisi

Çıkarımsal istatistik, betimsel istatistikle elde edilen özellikleri kullanarak popülasyon parametreleri hakkında çıkarım yapar. En yaygın olgu neden-sonuç ilişkisidir ve üç biçimde matematiksel model olarak yazılır (ekrandan, 00:20:00):

- Tek yönlü ilişki: $Y = f(X)$
- Çok yönlü ilişki: $Y_1 = f(Y_2, X, e_1)$ ve $Y_2 = f(Y_1, Z, e_2)$; iki çıktı birbirini etkiler.
- Özyinelemeli ilişki: $Y_1 = f(X, e_1)$ ve $Y_2 = f(Y_1, Z, e_2)$; birinci çıktı ikinci denklemin girdisidir.

Hangisinin kullanılacağı araştırmanın niteliğine bağlıdır. Amaç betimlemekse betimsel, tahmin yapmak ya da ilişki bulmaksa çıkarımsal istatistik kullanılır. Ancak çoğu durumda birini seçme lüksü yoktur; yapay zekâ, makine öğrenmesi ve veri bilimi gibi modern yöntemlerde ikisi birlikte kullanılır. Herhangi bir model geliştirmeden önce doğru özellikleri çıkarmak için verinin kapsamlı bir betimsel analizi yapılmalıdır.

## 3. Veri analizi sürecinde yöntem seçimi ve analiz ilkeleri

### 3.1 Yöntem seçimi

Veri analizinde araştırma problemi ve literatür birlikte değerlendirilmeli, doğru yöntem belirlenmelidir. Bunun için okumak gerekir. Bir problemi çözmek için genelde birden fazla yöntem vardır. Literatürden en doğru yöntem belirlenemezse bir yöntem kümesi seçilir, hepsi probleme uygulanır, sonuçlar karşılaştırılır ve en iyisi seçilir.

"En iyi" önceliğe göre değişir: en yüksek doğruluğu veren yöntem mi, en hızlı çalışan yöntem mi? Bazen en iyi sonucu veren algoritma hesaplama karmaşıklığı yüzünden uygulanabilir olmaz. Hoca şu örneği verir:

- Gömülü ya da mobil bir uygulamada doğruluktan bir miktar fedakârlık edilip daha basit ve hızlı algoritma seçilebilir.
- Güç tüketimi sorunu olmayan bir süper bilgisayarda en iyi doğruluğu veren algoritma seçilir.

Bilen insanlara danışmak ve yöntemi test etmek de önemlidir. Yapay zekâ ve derin öğrenme algoritmalarında **eğitim, test ve doğrulama** adımları vardır: eğitimde model bilinen bir veri kümesiyle iyileştirilir; testte modelin önceden analiz edilmemiş bir veriye ne kadar uyduğuna bakılır; doğrulamada model tamamen farklı ve bilinmeyen veri kümelerine uygulanır.

### 3.2 Analizin amacı ve ilkeleri

Analizin amacı bir olgunun neden-sonuç ilişkisini açıklamak, araştırmayı gerçek dünya olaylarıyla ilişkilendirmek, gerçek dünya olgularını tahmin etmek, belirli bir probleme cevap bulmak, sonuç çıkarmak ya da ders almaktır. Hoca bunu "veri kendi kendine konuşmaz; onu analizle konuşturmamız gerekir" diye özetler.

Analiz bilimsel akıl yürütme ve argüman içerir. Analizdeki temel eylemler tanımlamak, yorumlamak, değerlendirmek, göstermek, tartışmak, açıklamak, netleştirmek, karşılaştırmak ve zıtlıklarını ortaya koymaktır. Analizin yapısı:

- Veri: analizle bilgi çıkarılır ("ne?" sorusu).
- Bilimsel akıl yürütme: ne, kim, nerede, nasıl, ne oldu soruları.
- Bulgular: sonuçlar.
- Dersler ve sonuçlar: "öyleyse", "bu nedenle" gibi bağlaçlarla anlatılan çıkarımlar.

İlkeler şunlardır: analiz anlatı değildir; araştırma sorusuna dönülmeli, kısa hedef ve sorulara bölünmelidir; beklenen cevaplar hizalanmalı ve cevaplar veriyle doğrulanmalıdır. Her sürecin sonunda bir test ve doğrulama aşaması vardır. Veriyle desteklenmeyen bir şey söylenmemelidir. Analizde nesnel, doğru ve dürüst olunmalı, olgular ile görüşler ayrılmalıdır: bir görüşünüz olabilir, ama olgular onu destekleyene kadar kendinize saklamalısınız. Olgularla desteklenen görüş dinleyiciye aktarılabilir; desteksiz görüş savunulamaz. Mantıksız (non sequitur) argümanlardan kaçınılmalı ve yorumda hata olmadığından emin olunmalıdır.

## 4. Popülasyon, örneklem, parametre ve istatistik

**Popülasyon**, özellikleri analiz edilecek bireylerin bütünüdür ve özellikleri pratikte hiçbir zaman tam bilinemez. Bu yüzden örneklem kullanılır. **Örneklem**, popülasyondan belirli yollarla seçilen bir alt kümedir.

Önemli olan, örneklemin popülasyonu temsil edecek biçimde **nesnel** seçilmesidir. Seçim örneğine dönülürse: bir şehrin farklı bölgelerinin siyasi eğilimleri farklı olabilir. Örneklem yalnız bir bölgeden seçilirse kestirim yanlı olur. Her bölgeden yeterli sayıda temsilci alınmalıdır. Seçim tahmini yapan şirketlerden bazıları çok doğru, bazıları değildir; doğru olmayanların temel nedeni genelde örneklemin popülasyonu iyi temsil etmemesidir.

> **Hocanın vurgusu:** Örnekleme çok önemlidir; temsil gücü zayıf örneklemle yapılan kestirim yanlıdır.

Terimler:

- **Parametre:** popülasyonun bir özelliğini betimleyen sayısal değer. İleri veri analizinde bazen özellik (feature) de denir.
- **İstatistik:** örneklemin bir özelliğini betimleyen sayısal ölçüm.
- İstatistik, parametre hakkında çıkarım yapmak için kullanılır.

## 5. Veri keşfi, görselleştirme ve istatistiksel çıkarım

### 5.1 Veri keşfi

Ham veri toplandıktan sonra istatistiksel çıkarım ve karar vermeye giden bir sonraki adım **veri keşfidir**: veriyi önce görselleştirmek ve özetlemek. Özetleme basit betimsel istatistiklerle, görselleştirme ise veri üzerinde istatistiksel analiz yapıp sonuçlarını göstermekle olur.

Görselleştirme önemlidir, çünkü hocaya göre bir yetişkinde algının ve öğrenmenin yaklaşık %80'i görme yoluyla olur. İnsanın beş duyusu (görme, işitme, dokunma, tat, koku) içinde, görme engeli yoksa bilginin çoğu görsel algıdan gelir.

### 5.2 Veri indirgeme

Veriyi daha yönetilebilir kılmak için bilgi miktarı anlamlı biçimde azaltılmalıdır. Bir olgu için bir milyon veri kaydedildiğini düşünelim. Algoritmada bu bir milyon veriyi kullanmak yerine, verinin bir özelliğini tek bir sayısal değer olarak çıkarabiliriz; örneğin ortalamasını. Artık bir milyon örnek yerine onları temsil eden tek bir değer vardır. Buna **veri indirgeme** denir ve her veri analizinde istenen bir adımdır: veri boyutu, doğruluktan fedakârlık etmeden olabildiğince küçültülmelidir.

Özet istatistikler ve veri keşfi yöntemleriyle bir değişkenin **dağılımı** öğrenilir: alabileceği değerler, bu değerlerin gözlenme olasılığı ve popülasyondan alınan rastgele bir örneklemde ne sıklıkla görüleceği. Veri keşfiyle bilinmeyen örüntü ve ilişkiler de fark edilebilir.

### 5.3 Aykırı değerler

Veri keşfi olası veri sorunlarını da gösterir. Bunların başında beklenmedik ya da olağandışı ölçümler, yani **aykırı değerler** (outlier) gelir. Ana analiz algoritmasından önce aykırı değerlerle ilgilenilmelidir: çıkarılır, düzeltilir ya da nedeni araştırılır. En basit yaklaşım onları belirleyip ana analizden çıkarmaktır.

> **Hocanın vurgusu:** Veri keşfiyle veri sorunlarını, özellikle aykırı değerleri, ana analizden önce bulmak çok önemlidir.

### 5.4 İstatistiksel çıkarım ve belirsizlik

Slayttaki örnekte Mackowiak ve arkadaşları (1992), bütün popülasyonun normal vücut sıcaklığını öğrenmek için 148 kişinin vücut sıcaklığını ölçer (ekrandan, 00:45:00). Bu durumda bilinmeyen popülasyon ortalaması **kestirilmektedir**; popülasyonun gerçek özellikleri ve ilişkileri ise bilinmez kalır.

Kestirilen değer kesin değil, belirli bir aralık içinde bir beklenen değerdir. Bu yüzden her kestirimde bir belirsizlik ya da hata payı vardır. İstatistikte bu belirsizliği ele almanın matematiksel aracı **olasılıktır**. Veriyi kullanarak bütün popülasyon hakkında sonuç çıkarırken bulguların belirsizlik derecesini de kabul etmeye **istatistiksel çıkarım** denir. İstatistiksel çıkarımla veriden elde edilen bilgi, veriye dayanarak karar vermeyi sağlar. Hoca, dönem başında veri, enformasyon ve bilgi (knowledge) arasında yapılan ayrımı hatırlatır.

## 6. Veri türleri

Hoca derslerine her zaman veri türleriyle başladığını söyler. Toplanan verinin türü şunları belirler (ekrandan, 00:50:00):

- kullanılabilecek istatistiksel analiz türünü,
- hangi hipotezlerin test edilebileceğini,
- tahmin için hangi modelin kullanılabileceğini.

> **Hocanın vurgusu:** Analize başlamadan önce verinin türünü bilmek çok önemlidir; analiz yöntemini büyük ölçüde o belirler.

**Soru (derste sözlü, 00:49:39):** Veri kabaca hangi ana türlere ayrılır? **Cevap:** Hoca bir süre bekledikten sonra kategorik ve nicel (quantitative) veri olarak cevaplar.

> **Ders sonrası not:** Hoca soruyu sorarken "üç ana tür" der; slaytta "iki ana tür" yazar (ekrandan, 00:50:00) ve verilen cevap da iki türdür: kategorik ve nicel.

Hoca bilgisayar bilimi açısından da bir bağlantı kurar: dönem başında verinin bilgisayarda temsilinde nicel veri için tamsayılar, işaretli tamsayılar ve kayan noktalı sayılar; kategorik veri için kodlama kullanıldığı anlatılmıştı.

### 6.1 Kategorik (nitel) veri

Kategorik veride sonuç etiketler ya da kategorilerdir: cinsiyet, etnik köken, renk gibi. İki alt türü vardır:

- **Nominal:** kategoriler arasında doğal bir sıra yoktur. Mavi, gri, siyah renkler arasında sıralama yoktur.
- **Ordinal:** kategoriler sıralanabilir. Sağlık çalışmalarında "sağlıklı, çok sağlıklı, sağlıksız" ya da "az ağrılı, ağrılı, çok ağrılı" gibi sonuçlar ordinal değişkenlerdir.

### 6.2 Nicel veri

Nicel veri, sayıların etiket değil bir ölçek değeriyle ilişkili olduğu sayısal ölçümlerdir. İki alt türü vardır (ekrandan, 00:55:00):

- **Kesikli nicel veri:** sonlu ya da sayılabilir sayıda olası değeri olan sayısal değişkenler. Veri sayım ise kesiklidir; örnekler hane büyüklüğü ya da bir batında doğan yavru kedi sayısıdır.
- **Sürekli nicel veri:** boşluksuz, sürekli reel sayılar. Uzunluk, hacim, zaman, kütle gibi fiziksel olarak ölçülebilen nicelikler genelde sürekli kabul edilir.

### 6.3 Veri türü ve sayıya çevirme

Kategorik veri genelde her kategorideki gözlemlerin frekansı ya da oranıyla özetlenir. Veri türünü bilmenin önemi burada görülür: çoğu algoritma sayısal değerlerle çalışır, bu yüzden kategorik verinin sayısal değere çevrilmesi gerekir. Bunun en yaygın yolu frekans ya da oran kullanmaktır. Veri nicelse merkez, yayılım ve açıklık gibi betimsel istatistikler doğrudan kullanılır.

### 6.4 Betimsel istatistiklerin türlere göre dağılımı

Betimsel istatistikler bir veri kümesini önemli özellikleriyle betimleyen sayılardır (ekrandan, 01:00:00):

- Kategorik veri her gruptaki birey sayısıyla (frekans) ve yüzdesiyle (göreli frekans) özetlenir.
- Sayısal veri, sayıların gerçek bir anlamı olduğu ölçüm ya da sayımlardır; daha çok özellik özetlenebilir: merkez ölçüleri, yayılım ölçüleri ve iki değişken arasındaki ilişki ölçüleri.
- Bazı betimsel istatistikler diğerlerinden daha iyi ya da daha uygundur; veri analisti veri türüne göre uygun olanı seçebilmelidir.

İstatistikçiler veriyi iki yolla betimler: resimlerle (görselleştirme) ve sayılarla (istatistikler). Pasta grafikler oranları göstermek için, çubuk grafikler grupların miktarını görmek için iyidir. Sayısal veri için temel grafik türü **histogramdır**. Çubuk grafik ile histogram benzer görünür ama farklıdır: çubuk ve pasta grafik kategorik veri, histogram sayısal veri içindir.

## 7. Kategorik değişkenlerin keşfi

Kategorik veriyi özetlemenin basit yolu, her kategorinin kaç kez gözlendiğini gösteren bir tablo yapmaktır. Bir kategorinin gözlenme sayısına **frekans** denir ve $c$ kategorisi için $n_c$ ile gösterilir. Bütün kategorilerin frekansları toplamı örneklem büyüklüğüne eşittir (ekrandan, 01:05:00):

$$\sum_c n_c = n$$

Hoca bunu sözlü bir örnekle açıklar: toplam 100 gözlem farklı kategorilere dağılmışsa, kategorilerin frekansları toplandığında 100 elde edilir.

**Göreli frekans**, kategorinin oranıdır:

$$p_c = \frac{n_c}{n}$$

Bu değer 0 ile 1 arasındadır; 100 ile çarpılınca yüzde olur. Bütün göreli frekansların toplamı 1'dir. Örneğin A, B, C, D adlı dört kategori için $p_A, p_B, p_C, p_D$ hesaplanır, toplamları 1'dir ve her kategorinin oranını gösteren dört çubuklu bir çubuk grafik çizilir.

## 8. Sayısal değişkenler ve histogram

### 8.1 Konum ve yayılım

Sayısal değişkenlerde dağılımın iki yönü özellikle ilgi çeker:

- **Konum (merkezî eğilim):** değerlerin çoğunun etrafında toplandığı nokta.
- **Yayılım (dağılım):** değerlerin konum etrafında ne kadar saçıldığı.

### 8.2 Histogram

Histogram, sayısal değişkenleri görselleştirmek için yaygın kullanılan bir frekans dağılımıdır. Değişkenin değerleri sonlu sayıda, örtüşmeyen ve genelde eşit genişlikte aralıklara (bölmelere, bins) ayrıldıktan sonra çizilen çubuk grafiğe benzer (ekrandan, 01:10:00). $X_{min}$ ile $X_{max}$ arasında değişen $N$ örnek $x_i$ bölmelere yerleştirilir. Bölme sayısı genellikle verinin niteliğine göre 7 ile 14 arasındadır; ayrıca bölme başına en az 3 örnek beklenir. Bölme başına bir örnek düşerse histogram verinin kendisinden farksız olur; amaç genel eğilimi görmektir.

Hoca bölme sayısı için ampirik bir kural verir. <!-- BELİRSİZ: Formül altyazıda "k = 1 + 2.2 log m" gibi bozuk duyuluyor (01:10:22) ve o anın karesi yok; $k$ bölme sayısı, $m$ (ya da $N$) örnek sayısıdır. -->

> **Ek bilgi (derste anlatılmadı):** Bu amaçla en çok bilinen kural büyük olasılıkla Sturges kuralıdır: $k = 1 + \log_2 N \approx 1 + 3{,}322 \log_{10} N$. Örneğin $N = 1000$ için $k \approx 11$ çıkar ve bu, slayttaki 7-14 aralığına düşer.

Histogramın her bölmesi bir alt sınır, orta nokta ve üst sınırla tanımlanır; yatay eksen örnek değerlerini, dikey eksen her bölmeye düşen örnek sayısını gösterir. Hoca ardından ortalaması 0, standart sapması 1 olan normal dağılımdan çekilmiş 1000 örneğin histogramını örnek olarak gösterir. Histogramı betimlemek için bir ya da birkaç bölmedeki mutlak frekans ya da göreli frekans kullanılır.

### 8.3 Histogram biçimleri

Histogram çeşitli biçimler alabilir:

- **Simetrik:** normal dağılıma uyar.
- **Çarpık (skewed):** histogram sola ya da sağa uzanır. Sola uzanana sola çarpık, sağa uzanana sağa çarpık denir (ekrandan, 01:15:00). Karedeki örnekte sola çarpık dağılımın tepesi yaklaşık 102-103'te, kuyruğu 96'ya doğru uzanır; sağa çarpık dağılımın tepesi yaklaşık 101'de, kuyruğu 108'e doğru uzanır.
- **İki tepeli (bimodal).**

Bu biçim, sonraki analizde hangi istatistiğin seçileceğini belirler. Dağılım normalse basit istatistikler yeterlidir; değilse daha ileri istatistikler gerekir ve basit istatistikler en iyi sonucu vermez. Bu yüzden analiz başında sayısal verinin histogramını çizmek önemlidir.

**İki tepeli dağılım:** Analizden önce böyle bir dağılım görülürse veri kümesinde aslında farklı özelliklere sahip iki ayrı popülasyon vardır. Bu analizden önce görülmeli ve veri buna göre analiz edilmelidir; muhtemelen önce iki popülasyonu ayıracak bir kümeleme algoritması gerekir.

### 8.4 Yoğunluk histogramı

Çubuk yüksekliği frekans yerine göreli frekans ya da yüzde olabilir. **Yoğunluk histogramında** ise yoğunluk kullanılır: yoğunluk, birim aralık başına göreli frekanstır ve göreli frekansın aralık genişliğine bölünmesiyle bulunur. $c$ aralığının genişliği $w_c$ ise yükseklik $p_c / w_c$'dir. Böylece her çubuğun alanı

$$\frac{p_c}{w_c} \times w_c = p_c$$

olur, yani ilgili aralığın göreli frekansıdır. Göreli frekansların toplamı 1 olduğundan, yoğunluk histogramındaki çubukların toplam alanı 1'dir.

### 8.5 Histogram ve olasılık yoğunluk fonksiyonu

Histogram önemlidir, çünkü örneklerin geldiği gerçek olasılık yoğunluk fonksiyonunun (ya da olasılık dağılımının) kaba bir kestirimidir. Olasılık yoğunluk fonksiyonu, bir değerin olasılığını nicel olarak veren fonksiyondur. Altta yatan değişken kesikliyse buna **olasılık kütle fonksiyonu** denir.

## 9. Merkezî eğilim ölçüleri

Merkezî eğilim, bir olasılık dağılımı için merkezî ya da tipik değerdir; dağılımın merkezi ya da konumu da denir. Merkezî eğilim ölçülerine genelde **ortalamalar** denir. Bunlar örneklem ortalaması, örneklem medyanı ve örneklem modudur (ekrandan, 01:35:00).

Hangisinin kullanılacağı dağılıma bağlıdır. Bu yüzden ilk adımda görselleştirme önemlidir; seçilen ölçü sonraki analizde indirgenmiş bir özellik olarak kullanılır.

### 9.1 Aritmetik ortalama

Matematikte ortalamanın bağlama göre birkaç tanımı vardır. Olasılık ve istatistikte ortalama ile beklenen değer aynıdır. Kesikli bir $X$ rastgele değişkeninde ortalama, her olası değerin olasılığıyla çarpılıp toplanmasıdır. $n$ örnekli bir kümede her örneğin olasılığı eşit, $1/n$ ise ortalama bütün değerlerin toplamının $n$'e bölümüdür:

$$\bar{x} = \frac{1}{n}x_1 + \frac{1}{n}x_2 + \cdots + \frac{1}{n}x_n = \frac{1}{n}\sum_{i=1}^{n} x_i$$

Aritmetik ortalama, matematiksel beklenti ve ortalama aynı merkezî eğilim niceliğini anlatır. **Örneklem ortalaması** ile **popülasyon ortalaması** ayrılmalıdır: popülasyon ortalaması hiçbir zaman bilinmez; örneklem ortalaması onu kestirmek için kullanılır.

Aritmetik ortalama, verinin orta noktanın iki yanına yaklaşık eşit yayıldığı durumlarda, yani Gauss (normal) dağılımında kullanılır. Veri normal dağılmışsa merkezî eğilimin en uygun temsili aritmetik ortalamadır; hesaplaması en kolay merkezî eğilim ölçüsü olduğu için o seçilmelidir.

> **Hocanın vurgusu:** Veri normal dağılmışsa başka ortalama türü kullanmayın; en basit ve en ucuz olan aritmetik ortalamayı seçin.

### 9.2 Geometrik ortalama

Geometrik ortalama, büyüme oranları gibi çarpımlarıyla yorumlanan pozitif sayı kümeleri için yararlı bir ortalamadır (ekrandan, 01:40:00):

$$\bar{x} = \sqrt[n]{x_1 \times x_2 \times \cdots \times x_n}$$

Böyle bir veri varsa geometrik ortalama daha uygundur, ama hesaplaması aritmetik ortalamadan çok daha karmaşıktır. Bu yüzden gerçekten gerekliyse kullanılmalı, değilse aritmetik ortalama tercih edilmelidir.

### 9.3 Harmonik ortalama

Harmonik ortalama, hız gibi bir birime göre tanımlanan sayılar için yararlı bir ortalamadır. Aritmetik ortalamada baskın hâle gelen aykırı ya da aşırı büyük değerler varsa harmonik ortalama daha iyidir, çünkü örneklerin kendisini değil terslerini kullanır ve aykırı değerin etkisini azaltır. Hocanın örneğinde değerler 1 ile 10 arasında değişirken $x_1 = 100$ ise, 100'ün tersi küçük olduğundan bu değerin etkisi azalır.

> **Ek bilgi (derste anlatılmadı):** Harmonik ortalamanın tanımı $H = \dfrac{n}{\sum_{i=1}^{n} 1/x_i}$ biçimindedir; derste formül karesi görülmedi.

### 9.4 Ortalamalar arasındaki ilişki

Hoca aritmetik (AO), geometrik (GO) ve harmonik (HO) ortalamalar arasında iki ilişki verir:

- $AO \times HO = GO^2$
- $AO \ge GO \ge HO$; üçü yalnız veri kümesindeki bütün değerler aynıysa eşittir, aksi hâlde eşitsizlik vardır.

> **Ders sonrası not:** $AO \times HO = GO^2$ eşitliği yalnız iki sayı için geçerlidir (örneğin 4 ve 9 için $6{,}5 \times 5{,}538 = 36 = 6^2$). Üç ya da daha çok sayıda genelde sağlanmaz: 1, 2, 10 için $AO \times HO \approx 8{,}13$, $GO^2 \approx 7{,}37$ bulunur (python ile kontrol edildi). Sıralama ilişkisi ($AO \ge GO \ge HO$) ise pozitif sayılar için her zaman geçerlidir.

### 9.5 Hangi ortalama ne zaman?

Hocanın verdiği basit kurallar:

- Aritmetik ortalama: veri çarpık değilse, dağılım normale yakınsa ve örnekler birbirinden bağımsızsa (her örneğin olasılığı eşitse).
- Geometrik ortalama: veriler birbiriyle ilişkiliyse.
- Harmonik ortalama: değerlerin çoğunun düzgün dağıldığı ama birkaç aykırı yüksek değerin bulunduğu büyük popülasyonlarda.

<!-- BELİRSİZ: Üçüncü kuralda altyazı "Arithmetic is best used..." diyor (01:43:11); bağlam ve aykırı değer vurgusu harmonik ortalamayı gösteriyor, slayt karesi yok. -->

### 9.6 Ağırlıklı aritmetik ortalama

Aynı popülasyondan alınmış, büyüklükleri farklı örneklemlerin ortalamaları birleştirilmek istendiğinde kullanılır (ekrandan, 01:45:00):

$$\bar{x} = \frac{\sum_{i=1}^{n} w_i \times x_i}{\sum_{i=1}^{n} w_i}$$

Ağırlıklar $w_i$ farklı örneklemlerin büyüklüklerini temsil eder. Başka uygulamalarda ilgili değerlerin ortalamaya etkisinin güvenilirliğini gösteren bir ölçüdür. Hoca konuşma işleme ve tıbbi veri analizini örnek verir: Doppler ultrasonda ortalama kan akışını kestirmek için kan akışı verisinin Fourier dönüşümü alınır ve ortalama frekans, ağırlıklı ortalama ile kestirilir.

### 9.7 Kuvvet ortalaması

Daha genel ortalama tanımları da vardır. Kuvvet ortalaması (power mean) bir parametreye sahiptir; parametrenin değerine göre veri kümesinin minimumunu, harmonik ortalamayı, geometrik ortalamayı, aritmetik ortalamayı ya da karesel ortalamayı (root mean square) verir. Hoca, ortalamanın matematikte kendi başına büyük bir konu olduğunu söyleyerek ayrıntıya girmez.

### 9.8 Medyan

Medyan (orta değer) bir başka merkezî eğilim ölçüsüdür. Aykırı değerler varken ve veri simetrik değilken kullanılır. Histogramda verinin sola ya da sağa çarpık olduğu görülürse merkezî eğilimi temsil etmek için en iyi ölçü muhtemelen medyandır; özellik kümesinde aritmetik ortalama yerine medyan seçilir.

Medyan çeyreklerle birlikte kutu-bıyık grafiğinde (box-and-whisker plot) gösterilir. Bu grafikte birinci çeyrek, medyan (ikinci çeyrek) ve üçüncü çeyrek kullanılır; sıfırıncı çeyrek minimum, dördüncü çeyrek maksimum değerdir.

### 9.9 Mod

Mod, bir olaylar kümesinde en sık görülen değeri temsil eder. En temsilî olay için bir etiket gerektiğinde kullanılır.

### 9.10 Ortalama, medyan ve mod karşılaştırması

Dağılım Gauss (normal) dağılıma yaklaştıkça ortalama, medyan ve mod aynı noktayı gösterir. O zaman merkezî eğilimi temsil etmek için hesaplaması en verimli yöntem seçilmelidir. Dağılım değişip çarpıklaşırsa medyan ortalamadan daha iyi olur. Doğru temsili seçmek için veri görselleştirilmelidir.

## 10. Yayılım ölçüleri

### 10.1 Varyans ve standart sapma

Yayılımı ölçmek için en yaygın iki özet istatistik **örneklem varyansı** ve **örneklem standart sapmasıdır** (ekrandan, 01:50:00). Çeyrekler arası açıklık da kullanılır.

$$s^2 = \frac{\sum_{i=1}^{n}(x_i - \bar{x})^2}{n-1}, \qquad s = \sqrt{s^2}$$

Hocanın anlatımıyla: her örneğin ortalamaya uzaklığının karesi alınır, bu kare uzaklıklar toplanır, $n-1$'e bölünür; bunun karekökü standart sapmadır.

Standart sapma, normal dağılmış verinin ortalama etrafında ne kadar yayıldığını gösterir. Normal dağılımda:

- $\bar{x} \pm s$ aralığı değerlerin yaklaşık %68,2'sini,
- $\bar{x} \pm 2s$ aralığı yaklaşık %95,4'ünü,
- $\bar{x} \pm 3s$ aralığı yaklaşık %99,7'sini kapsar.

Bu yüzdeler python ile kontrol edildi (%68,27, %95,45, %99,73).

> **Ders sonrası not:** Altyazıda %99,7 için de "artı eksi 2 standart sapma" geçiyor (01:51:26); bu kapsam üç standart sapmaya aittir. Hoca hemen ardından (01:52:12) "3 standart sapma yaklaşık %99,7" diye doğrusunu söyler.

Standart sapmayı yorumlarken yararlı özellikler:

- Standart sapma hiçbir zaman negatif olamaz, çünkü varyansın kareköküdür ve varyans karelerin toplamından gelir.
- En küçük değeri 0'dır; 0 olması için veri kümesindeki bütün sayıların tamamen aynı olması gerekir.
- Standart sapma aykırı değerlerden etkilenir, çünkü her örneğin ortalamaya uzaklığına dayanır.
- Standart sapmanın birimi verinin birimiyle aynıdır. <!-- BELİRSİZ: Bu madde altyazıda bozuk ("same in need and the origin", 01:53:34); birim özelliği büyük olasılıkla kastediliyor. -->

Örneklem ortalaması ve standart sapması, veri kümesini bir özellik olarak karakterize eder. İki popülasyonu karşılaştırmak için bu iki popülasyondan elde edilen örneklem ortalaması ve standart sapmasını bilmek yeterlidir.

### 10.2 Kantiller

Kantil (quantile) sözcüğü "nicelik" (quantity) kelimesinden gelir. Kantil, bir örneklemin eşit büyüklükte, bitişik alt gruplara bölündüğü yerlerdir; kantile fraktil de denir (ekrandan, 01:55:00). Olasılık dağılımını eşit olasılıklı alanlara bölmek anlamına da gelebilir.

- **Çeyrekler (quartile):** örneklemi dört gruba böler.
- **Yüzdelikler (percentile):** yüz eşit parçaya böler.
- **Ondalıklar (decile):** on eşit parçaya böler.

Yüzdelik, bir sayının veri kümesindeki göreli konumunu bildirmek için kullanılır: veri kümesinde o sayının altında kalan bireylerin yüzdesidir. Örneğin sınav puanınız 90. yüzdelikteyse, sınava girenlerin %90'ı sizden düşük, %10'u yüksek almıştır.

### 10.3 Çeyrekler

Örneklem verisinde medyan ikinci çeyrektir ($Q_2$). $Q_2$ bilindiğinde:

- Birinci çeyrek $Q_1$, $Q_2$'nin altında kalan örneklerin medyanıdır.
- Üçüncü çeyrek $Q_3$, $Q_2$'nin üstünde kalan örneklerin medyanıdır.

Yüzdeliklerle ifade edilirse $Q_1$ 25., $Q_2$ 50., $Q_3$ 75. yüzdeliktir.

> **Ders sonrası not:** Altyazıda birinci çeyrek için "75. yüzdelik" ve üçüncü çeyrek için "$Q_2$" geçiyor (01:57:17-01:57:33); bunlar söyleme ya da Whisper hatasıdır. Doğrusu $Q_1$ = 25. yüzdelik ve üçüncü çeyrek $Q_3$'tür.

### 10.4 Beş sayı özeti, açıklık ve çeyrekler arası açıklık

Veri kümesi basitçe **beş sayı özetiyle** özetlenebilir:

- minimum (0 kantil),
- $Q_1$ (25. yüzdelik),
- $Q_2$ ya da medyan (50. yüzdelik),
- $Q_3$ (75. yüzdelik),
- maksimum (1 kantil).

Kantil olarak bunlar 0; 0,25; 0,5; 0,75 ve 1 kantilleridir.

Beş sayı özetinden yayılım ölçüleri türetilir (ekrandan, 02:00:00):

- **Açıklık (range):** en büyük gözlenen değer ile en küçük gözlenen değerin farkı, $\max - \min$.
- **Çeyrekler arası açıklık (IQR):** $IQR = Q_3 - Q_1$, yani 75. yüzdelik eksi 25. yüzdelik. IQR büyüdükçe yayılım büyür.

> **Ders sonrası not:** Hoca "üç yayılım ölçüsü" türetildiğini söyler; slayt başlığında "iki yayılım ölçüsü" yazar (ekrandan, 02:00:00) ve derste de açıklık ile IQR anlatılır.

### 10.5 Kutu grafiği ve aykırı değerler

Beş sayı özeti kutu grafiğini (box plot) çizmek için de kullanılır; kutu grafiği dikey ya da yatay olabilir ve yayılımı görselleştirir. Kutu grafiğiyle aykırı değer bulma kuralları:

- **Kesin aykırı değer:** $Q_3 + 3 \times IQR$ değerinin üstünde ya da $Q_1 - 3 \times IQR$ değerinin altında kalan değer.
- **Olası aykırı değer:** $Q_3 + 1{,}5 \times IQR$ ile $Q_1 - 1{,}5 \times IQR$ sınırlarının dışında kalan değer; kesin değil, olası aykırı sayılır.

Hoca bunu grafik üzerinde anlatır: IQR 3 ile çarpılıp üçüncü çeyreğe eklenir; bulunan noktanın ötesinde kalan maksimum değer aykırı kabul edilir. Aynı şey birinci çeyrekten $3 \times IQR$ çıkarılarak alt taraf için yapılır.

### 10.6 Değişim katsayısı

Birimden bağımsız bir yayılım ölçüsü olarak **değişim katsayısı** kullanılır: standart sapmanın örneklem ortalamasına bölümü, $CV = s / \bar{x}$.

## 11. Veri dönüşümü, standartlaştırma ve normalleştirme

### 11.1 Neden dönüşüm?

Veri dönüşümü veri analizinde sık kullanılır (ekrandan, 02:05:00). Hoca iki ana neden verir:

1. Ham verinin bir alanda görünmeyen bazı özellikleri, veri başka bir alana dönüştürülünce belirgin hâle gelebilir.
2. Bir algoritmanın hesaplama karmaşıklığı, veri bir alandayken başka bir alana göre çok daha yüksek olabilir. Dönüşüm hesaplama karmaşıklığını azaltmak için yapılır.

İkinci nedene örnekler:

- Sinyal işlemede konvolüsyon ve korelasyon hesaplama açısından pahalıdır. Veri Fourier dönüşümüyle frekans alanına taşınınca konvolüsyon örnek örnek çarpmaya dönüşür.
- Çarpma, logaritma alanında toplamaya; hesaplama açısından pahalı olan bölme ise çıkarmaya dönüşür.

Dönüşüm aşırı değerlerin etkisini azaltmak için de kullanılabilir. İstatistiksel veri analizinde dönüşüm ayrıca:

- Normal dağılmayan veriyi normale yaklaştırarak basit istatistiklerin uygulanabilmesini sağlar.
- Daha bilgilendirici grafikler çizmeye yarar: çok küçük ve çok büyük sayılar içeren bir veri kümesinde doğrusal ölçekte ayrıntılar görülmez, logaritmik ölçekte görülür.

Bu amaçlarla en yaygın dönüşümler logaritma ve kareköktür; başka birçok dönüşüm de vardır.

Ölçekleme ve kaydırma işlemlerinin bu ölçüler üzerindeki etkisi slaytta yer alır (ekrandan, 02:10:00), ama hoca üzerinde durmaz.

### 11.2 Değişken standartlaştırma

Değişken standartlaştırma yaygın bir **doğrusal dönüşümdür**: gözlenen değerlerden örneklem ortalaması $\bar{x}$ çıkarılır ve sonuç örneklem standart sapması $s$'ye bölünür. Amaç ortalamayı sıfıra kaydırmak ve standart sapmayı 1 yapmaktır (ekrandan, 02:15:00):

$$y_i = \frac{x_i - \bar{x}}{s}$$

Bu dönüşüm özellikle regresyon analizinde ve kümelemede yaygındır. Ortalamayı çıkarmak örneklem ortalamasını sıfıra kaydırır ama standart sapmayı değiştirmez; $s$'ye bölmek ise standart sapmayı 1 yapar.

Hoca önemini şöyle anlatır: ortalamaları ve değer aralıkları farklı veri kümeleriniz olsun. Algoritmayı bir veri kümesiyle eğitip başka tür bir veri kümesini analiz etmek isterseniz, standartlaştırma yapmadan muhtemelen başarılı olamazsınız. En iyi yol önce değişkenleri standartlaştırıp algoritmayı eğitmek, başka bir veri kümesini analiz ederken de önce onu standartlaştırıp sonra algoritmayı uygulamaktır.

> **Hocanın vurgusu:** Veri kümesi değişecekse önce standartlaştırın, sonra eğitin ve uygulayın.

### 11.3 Normalleştirme

Standartlaştırmaya benzeyen bir başka kavram **normalleştirmedir**. Birkaç türü vardır; temelde verinin aralığını $[0, 1]$ ya da $[-1, 1]$ aralığına (ihtiyaca göre $[-1, 0]$ aralığına) dönüştürür. Değerleri bir minimum ile maksimum arasında değişen veri, kullanılan normalleştirmeye göre bu aralıklardan birine taşınır. Hocanın sözlü verdiği biçimler:

- $\dfrac{x - x_{min}}{x_{max} - x_{min}}$: değerleri $[0, 1]$ aralığına taşır.
- $\dfrac{x - x_{max}}{x_{max} - x_{min}}$: değerleri $[-1, 0]$ aralığına taşır.

<!-- BELİRSİZ: Normalleştirme slaytının karesi yok; formüller altyazıdan (02:14:46-02:15:18) kuruldu. -->

## 12. Değişkenler arası ilişkiler

### 12.1 İki sayısal değişken: saçılım grafiği

İki sayısal değişken arasındaki ilişkiyi görsel olarak incelemek için **saçılım grafiği** (scatter plot) kullanılır: bir değişken y ekseninde, diğeri x ekseninde gösterilir. Hocanın gösterdiği örneklerde:

- Noktalar birlikte artan bir desen gösteriyorsa pozitif ilişki vardır.
- Biri artarken diğeri azalıyorsa negatif ilişki vardır.
- Belirgin desen yoksa ilişki yok denecek kadar azdır.
- Bazı grafiklerde karmaşık (doğrusal olmayan) ilişkiler görülür.

### 12.2 Korelasyon

İlişkiyi sayısal olarak ölçmek için **korelasyon** kullanılır; iki değişkenin benzerliğini sayıyla verir. Pearson korelasyon katsayısında her değişkenin ortalamaya uzaklıkları kullanılır ve sonuç iki değişkenin standart sapmalarına bölünür. Katsayı $-1$ ile $+1$ arasında değişir:

- $+1$: en güçlü pozitif ilişki; iki değişken aynı deseni izler.
- $-1$: en güçlü negatif ilişki; desen aynıdır ama aralarında 180 derecelik faz farkı vardır.
- $0$: hiçbir ilişki yoktur.
- Aradaki değerler belirli bir ilişki derecesini gösterir.

Çapraz korelasyon ve özilinti (otokorelasyon) de vardır ve istatistik dışında, örneğin haberleşmede de uygulanır. Fourier dönüşümünde korelasyon da konvolüsyon gibi çarpmaya dönüşür. <!-- BELİRSİZ: Hocanın özilintinin kullanıldığı haberleşme sistemi olarak verdiği örnek altyazıda "cdmf" diye bozuk (02:19:08); büyük olasılıkla CDMA. -->

### 12.3 Örneklem kovaryansı

Pearson korelasyon katsayısının paydasındaki standart sapmalar kaldırılırsa elde edilen istatistiğe **örneklem kovaryansı** denir (ekrandan, 02:20:00):

$$v_{xy} = \frac{\sum_{i=1}^{n}(x_i - \bar{x})(y_i - \bar{y})}{n-1}$$

Dolayısıyla korelasyon katsayısı kovaryans cinsinden şöyle yazılır:

$$r_{xy} = \frac{v_{xy}}{s_x s_y}$$

### 12.4 İki kategorik değişken: kontenjans tabloları

İki kategorik değişken arasındaki ilişkiyi incelemek için **kontenjans tabloları** kullanılır; birden çok kategorik değişken arasındaki ilişkiyi özetlerler. Bu tablolardan oranlar hesaplanabilir. Derste gösterilen örnekte kalp krizi geçirenlerin oranı bir grupta yaklaşık %1,7, ikinci grupta yaklaşık %0,9'dur. <!-- BELİRSİZ: Tablonun karesi yok; grupların adı altyazıda bozuk ("best herbal group", 02:20:40). -->

İlişkinin gücünü ölçmenin bir yolu **oranlar farkını** hesaplamaktır. Kontenjans tabloları için yaygın bir başka özet istatistik **odds** (olasılık oranı, bir olayın gerçekleşme olasılığının gerçekleşmeme olasılığına oranı) ve **odds oranıdır**. Örnekte iki grubun odds değerleri bulunur ve odds oranıyla karşılaştırılır:

- Odds oranı 1 ise iki grup arasında ilişki yoktur.
- 1'den uzaklaştıkça ilişki güçlenir.

### 12.5 Bir sayısal ve bir kategorik değişken

Bir sayısal ve bir kategorik değişken arasındaki ilişkiyi incelemek için kategorilere göre yan yana çizilen kutu grafikleri iyi bir yoldur. <!-- BELİRSİZ: Bu kısmın altyazısı büyük ölçüde bozuk (02:22:29-02:22:57); başka grafik türleri de anılıyor ama okunamıyor. -->

## 13. Olasılık ve dağılımlar

### 13.1 Olasılık bir belirsizlik ölçüsüdür

Örneklemden popülasyon parametreleri kestirilirken her zaman bir belirsizlik vardır; olasılık bu belirsizliği temsil eder. Hoca bu kısmı hızlı geçer. Tanımlar:

- Sonucu kesin olarak belirlenemeyen bir olguya **rastgele** denir.
- Bütün olası sonuçların kümesine **örnek uzayı** ($S$) denir.
- Her olası sonuca, o sonucun gerçekleşmesinden ne kadar emin olduğumuzu gösteren bir olasılık atanır. Bir sonucun olasılığı $P$ ile gösterilir ve 0 ile 1 arasındadır.
- Örnek uzayındaki bütün sonuçların olasılıkları toplamı her zaman 1'dir.

Slaytta ayrıca şunlar yer alır (ekrandan, 02:25:00):

- **Olay**, örnek uzayı $S$'nin bir alt kümesidir; $E$ olayının olasılığı $P(E)$ ile gösterilir.
- Bir olayın olasılığı, o olayın içerdiği bütün tekil sonuçların olasılıkları toplamıdır.
- Bir $E$ olayının **tümleyeni** $E^c$, $S$'de olup $E$'de olmayan bütün sonuçların kümesidir.

> **Ek bilgi (derste anlatılmadı):** Karede tümleyen olayın olasılığının formülü görünmüyor; standart sonuç $P(E^c) = 1 - P(E)$ biçimindedir.

### 13.2 Birleşik, marjinal ve koşullu olasılık

Hoca olayların birleşimi ve kesişimi, birleşik ve marjinal olasılıkları anar. İki olay hiçbir zaman birlikte gerçekleşmiyorsa **ayrık** (mutually exclusive) olaylardır. **Koşullu olasılık** biyoenformatikte de yoğun kullanılır. **Bayes teoremi** (Bayes kuralı), iki olay $E_1$ ve $E_2$ için koşullu olasılıklar ile olayların olasılıkları arasındaki ilişkiyi verir; hoca genel biçiminin de slaytta olduğunu belirtir.

> **Ek bilgi (derste anlatılmadı):** Bayes kuralı iki olay için $P(E_1 \mid E_2) = \dfrac{P(E_2 \mid E_1)\,P(E_1)}{P(E_2)}$ biçimindedir; slayt karesi bu anda yoktur.

### 13.3 Göreli frekans yorumu

Bir rastgele olgu tekrar tekrar gözlenebiliyorsa her gözleme **deneme** denir. Böyle bir olguda bir olayın olasılığı göreli frekans olarak yorumlanabilir. Bu yorum iki önemli varsayım gerektirir:

1. Olayın olasılığı bir denemeden diğerine değişmez.
2. Bir denemenin sonucu diğer denemenin sonucunu etkilemez.

### 13.4 Dağılımlar

**Gauss (normal) dağılımı** en yaygın dağılımdır; parametreleri ortalama ve standart sapmadır. Hocaya göre günlük hayattaki birçok olgu normal dağılıma uyar.

**Poisson dağılımı** bir başka dağılım türüdür; örneğin bir sayaçtan geçen radyoaktif bozunmaların sayısının olasılığını ya da nadir olayların görülme sıklığını betimler. <!-- BELİRSİZ: Poisson örneğinin ayrıntısı ve formülü altyazıda bozuk (02:28:04-02:28:46), karesi yok. -->

## 14. Parametre kestirimi ve hipotez testi

Parametreler hakkında çıkarım yapma yöntemleri iki kategoriye ayrılır (ekrandan, 02:30:00): ilgilenilen popülasyon parametresinin değerini **kestirmek** ve parametrenin değeri hakkında bir **hipotezi test etmek**. Bulduğumuz şeyin popülasyonun gerçek temsili olduğundan hiçbir zaman emin olamayız; bu yüzden modelin doğru olup olmadığı hipotez testiyle sınanır.

### 14.1 Kestirim

Kestirim, gözlenen veriyi (örneklemi) kullanarak bir parametrenin bilinmeyen değerini tahmin etme sürecidir. Bunun için bir **kestirici** kullanılır; kestirici bir istatistiktir ve istatistik yalnız gözlenen verinin bir fonksiyonudur.

- **Nokta kestirimi:** parametre için tek bir değer verilir. Nokta kestirimi belirsizliği yansıtmaz; tek değer üzerinden kestirdiğimiz parametreden hep emin olamayız.
- **Aralık kestirimi:** bu sorunu gidermek için kestirim olası değerler aralığı olarak verilir.

### 14.2 Hipotez testi

**Hipotez**, iki ya da daha çok değişken arasındaki ilişki hakkında test edilebilir bir ifadedir; bilimsel bir deneydeki olgu için önerilen açıklamadır. Araştırmacının çalışmanın bulgularına dair kısa tahminidir ve sonuçlarla desteklenebilir ya da desteklenmeyebilir. Hipotez testi bilimsel yöntemin özüdür. Hipotezleri değerlendirmek için kestiriciler, örnekleme dağılımları ve gözlenen veriden hesaplanan test istatistikleri kullanılır.

- **Sıfır hipotezi ($H_0$):** ilgilenilen konuda "bir şey yok" durumunu yansıtır.
- **Alternatif hipotez.**

$H_0$'a karşı yeterli kanıt varsa $H_0$ reddedilir. Yoksa $H_0$ kabul edilir; daha doğru ifadeyle "$H_0$'ı reddetmek için yeterli kanıt yok" denir. Slaytta popülasyon ortalaması için hipotez testi de yer alır (ekrandan, 02:35:00), ama hoca bu kısmı atlar.

## 15. Regresyon ve kümeleme

### 15.1 Regresyon analizi

Neden-sonuç ilişkisini belirlemek için **regresyon analizi** yaygın kullanılır. Bir yanıt değişkeni ile bir açıklayıcı değişkenler kümesi arasındaki ilişkiyi modeller. Regresyon modeli, ölçümlerle toplanan bir veri kümesinden gelecekte verilecek girdiler için olası çıktıyı kestirmeye yarar.

Hocanın örneği: son üç ayın altın fiyatları elinizde olsun ve iki ay sonraki fiyatı kestirmek isteyin. Gözlenen veriye dayalı basit ya da başka bir regresyon modeli kurarak birkaç ay sonraki altın fiyatını kestirebilirsiniz. Regresyon modeli, açıklayıcı değişkenler değiştiğinde yanıt değişkenine ne olduğunu incelemeyi sağlar ve tahmin ile öngörüde çok kullanılır.

Basit doğrusal regresyon denkleminde her zaman bir **hata terimi** vardır, çünkü model gözlenen değerlere dayanır ve kesin değerleri hiçbir zaman vermez.

Makine öğrenmesi bağlamında regresyon **denetimli öğrenmeye** örnektir: yanıt değişkeninin merkezî bir rolü vardır ve model, yanıt değişkenindeki değişimi açıklamaya göre kurulur.

### 15.2 Kümeleme

**Denetimsiz öğrenmenin** iyi örneği kümeleme algoritmalarıdır. Kümelemede bir popülasyon içindeki alt gruplar bulunmaya çalışılır. Örneğin bir dağılım iki tepeli ya da çok tepeli (örneğin üç tepeli) ise bu alt gruplar kümelemeyle belirlenebilir. Kümeleme, filogenetik ağaç kurulumu anlatılırken de kullanılmıştı.

Kümeleme yöntemleri, aynı gruptaki gözlemler farklı gruplardaki gözlemlerden daha benzer olacak biçimde veriyi alt gruplara ayırır. Her küme analizinin temel kavramı **benzerlik ve benzemezliktir**; benzemezlik genelde bir uzaklıkla ölçülür (kare uzaklık ya da mutlak uzaklık). Kategorik ve sayısal değişkenler için farklı uzaklıklar vardır; hoca Mahalanobis ve Öklid uzaklıklarını anar ve filogenetik kurulumda uzaklıkların kullanıldığını hatırlatır (Uzaklık ölçüsü slaytı, ekrandan, 02:40:00).

İki kümeleme algoritması anılır:

- **k-ortalamalar (k-means):** grup içindeki ağırlıkları (merkezleri) yinelemeli olarak iyileştirmeye dayanan çok basit bir kümeleme algoritmasıdır. <!-- BELİRSİZ: Altyazıda "10 years clustering" (02:40:58); bağlam k-ortalamaları gösteriyor. -->
- **Hiyerarşik kümeleme:** filogenetik ağaç kurulum algoritmalarında görülmüştü. Sonucu bir **dendrogramdır**; filogenetik ağacı betimlemek için kullanılan dendrogram bununla kurulur. Kümelemede yukarıdan aşağı ya da aşağıdan yukarı (birleştirici, agglomerative) yaklaşımlar vardır.

> **Ders sonrası not:** Altyazıda birleştirici (agglomerative) hiyerarşik kümeleme için "flat clustering method" geçiyor (02:41:25); hiyerarşik kümeleme düz (flat) değil, iç içe kümeler üreten bir yöntemdir. Bu büyük olasılıkla söyleme ya da Whisper hatasıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:49:39): Veri genel olarak hangi ana türlere ayrılır?

> **Cevap (derste verildi):** Kategorik (nitel) ve nicel (sayısal) veri. Kategorik veri nominal ve ordinal, nicel veri kesikli ve sürekli olarak ikiye ayrılır (ekrandan, 00:50:00 ve 00:55:00).

## Dersin Toparlaması

Bu derste biyoenformatikte ve genel olarak veri biliminde kullanılan istatistiksel veri analizinin temelleri özetlendi. Betimsel istatistik veriyi özetler ve özellik çıkarır; çıkarımsal istatistik bu özelliklerden popülasyon hakkında belirsizliği kabul eden sonuçlar çıkarır. Bunun için örneklemin nesnel seçilmesi, verinin türünün bilinmesi ve analizden önce verinin görselleştirilmesi gerekir: histogram dağılımın biçimini gösterir, bu biçim de hangi merkezî eğilim ölçüsünün (aritmetik, geometrik, harmonik ortalama, medyan, mod) ve hangi yayılım ölçüsünün (standart sapma, IQR) kullanılacağını belirler. Aykırı değerler kutu grafiği kurallarıyla bulunur; standartlaştırma ve normalleştirme farklı veri kümelerinde algoritmaların çalışmasını sağlar.

Dersin sonunda değişkenler arası ilişkiler (korelasyon, kovaryans, kontenjans tabloları ve odds oranı), olasılığın temel kavramları ve dağılımlar, kestirim ve hipotez testi ile regresyon ve kümelemeye kısaca değinildi. Hoca, kümelemeyi ve uzaklık ölçülerini daha önce işlenen filogenetik ağaç kurulumuna bağladı ve bu istatistiksel yöntemlerin biyoenformatikte yoğun kullanıldığını vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
