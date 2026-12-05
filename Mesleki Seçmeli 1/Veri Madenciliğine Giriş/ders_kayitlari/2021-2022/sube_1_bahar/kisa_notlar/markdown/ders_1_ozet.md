# Ders 1 Çalışma Özeti

## Genel Konular

- Veri keşfinin (data exploration) veri madenciliğindeki yeri
  - Günümüzde temel sorun verinin azlığı değil, çokluğudur. Bir şirkette müşteri hakkında yüzlerce, hatta binlerce değişken toplanır; hangi değişkenin problemi (örneğin dolandırıcılık ya da müşteri kaybı/churn tahmini) çözeceğini baştan bilmek çoğu zaman mümkün değildir. Bu durum "samanlıkta iğne aramaya" benzetildi.
  - Bir veri bilimi projesi bir soruyla başlar (tahmin, sınıflandırma, birliktelik analizi vb.), sonra verinin bulunması, anlaşılması (veri keşfi), ön işleme, model eğitimi, test/doğrulama ve sonuçların paylaşılması gelir.
  - Hocaya göre model eğitimi işin yaklaşık %10'udur; veri temizleme, seçme, dönüştürme ve keşif aşamaları işin yaklaşık %70'ini oluşturur. Veri kaliteli değilse modeller anlamsız sonuç üretir.
  - Görselleştirme iki aşamada kritiktir: veri keşfinde (örüntü, trend, anomali bulma) ve sonuçların iletişiminde (yöneticilere aktarma, aksiyona dönüştürme).
- Görselleştirmenin tanımı ve gücü (ekrandan, 00:05:00)
  - Görselleştirme, verinin görsel ya da tablo biçimine dönüştürülmesidir; verinin özelliklerini ve öğeler/nitelikler arasındaki ilişkileri anlamaya yardım eder.
  - İnsanlar görsel örüntüleri yakalamakta çok başarılıdır, ama bir milyon satırlık bir tabloda örüntü ya da anomali bulamaz. Bilgisayar için durum tersidir.
- Veri ve değişken türleri (ekrandan, 00:15:00)
  - Tablo biçimli (tabular) veride satırlar nesneleri (müşteri, fotoğraf vb.), sütunlar nitelikleri (attribute) gösterir.
  - Tanımlayıcı (kategorik) değişkenler: nominal (sırasız: cinsiyet, göz rengi) ve ordinal (sıralı: tedaviye yanıt none/slow/moderate/fast, eğitim düzeyi, S/M/L beden).
  - Ölçüm değişkenleri: sürekli (boy, kilo, tansiyon, sıcaklık) ve kesikli/discrete (kardeş sayısı, hastaneye yatış sayısı).
  - Kullanılabilen işlemler: nominalde yalnız eşitlik; ordinalde eşitlik ve sıralama; sayısal değişkenlerde ayrıca toplama, çıkarma, çarpma, bölme.
- Özet istatistiklerin yetersizliği: Anscombe dörtlüsü (ekrandan, 00:20:00 ve 00:25:00)
  - Dört veri setinin (A, B, C, D) ortalaması, standart sapması, regresyon doğrusu ve $R^2$ değeri aynıdır, ama grafikleri tamamen farklıdır.
- Tek değişkenli, iki değişkenli ve çok değişkenli grafik türleri
  - Tek değişken: dot plot, box plot, histogram, jitter plot, error plot, kümülatif dağılım (CDF) grafiği.
  - İki değişken: bar chart, scatter plot, line plot, log-log plot.
  - İkiden fazla: scatter plot matrisi, paralel koordinat grafiği vb.
- R'da `plot()` parametreleri (ekrandan, 00:30:00): `main`, `xlab`, `ylab`, `xlim`, `ylim`; çizimden önce `sort` gibi dönüşümler yapılabilir.
- Histogram, bar grafiği, pasta grafiği ve kutu grafiği (box plot)
  - Histogram sürekli değişkenin dağılımını gösterir; kutu genişliği (R'da `breaks`) yanlış seçilirse dağılım yanıltıcı görünebilir.
  - Bar grafiği kategorik değişkenin frekansını gösterir; barlar ayrıktır ve frekans önceden hesaplanmalıdır (R'da `table`).
  - Pasta grafiği de kategorik veriyi gösterir; hoca genel olarak önermediğini söyledi.
  - Box plot: minimum, $Q_1$, medyan, $Q_3$, maksimum ve $IQR = Q_3 - Q_1$; aykırı değer tespiti ve değişkenlerin varyasyonunu karşılaştırmak için kullanılır.
- Scatter plot, line plot, mozaik grafiği ve scatter plot matrisi
  - Scatter plot iki sayısal değişken arasındaki ilişkiyi, korelasyonu ve aykırı değerleri gösterir.
  - Line plot sıralı/zaman serisi veriler içindir; her $x$ değerine tek bir $y$ değeri düşmelidir.
  - Mozaik grafiği iki (nadiren üç) kategorik değişkenin birlikte frekans dağılımını gösterir.
- Etkili görselleştirmenin beş ilkesi (ekrandan, 01:10:00)
  - Grafik dürüstlüğü (graphical integrity), sadelik, doğru grafik türü, rengin stratejik kullanımı, veriyle hikâye anlatma.
- Algısal doğruluk deneyleri
  - Uzunluk/konum en kolay, eğim daha zor, alan daha da zor, renk koyuluğu ve ton en zor karşılaştırılan görsel kodlamalardır.
- Renk kullanımı ve renk körlüğü
  - Fazla renk (5'in üstü, hele 8'in üstü) ayırt etmeyi zorlaştırır; gökkuşağı yerine aynı rengin tonlarından oluşan paletler tercih edilmelidir.
  - Renk körlüğü türleri: protanop ve deuteranop (kırmızı/yeşil), tritanop (mavi/sarı) (ekrandan, 02:20:00).
- Uygulama: aynı küçük veri setini olabildiğince çok grafik türüyle gösterme (ekrandan, 02:25:00)

## Hocanın Özellikle Vurguladığı Kısımlar

- Görselleştirme veri keşfinin anahtarıdır
  - Anscombe örneğinde öğrenciler sayısal tabloda belirgin bir örüntü göremedi; aynı veri grafikle gösterilince doğrusal ilişki, eğrisel (polinom) ilişki ve aykırı değerler hemen fark edildi.
- Model kurmak işin küçük bir parçasıdır
  - Doğru veriyi bulmak ve hazırlamak en önemli adımdır; kalitesiz veriyle kurulan model yanlış yönlendirir.
- Grafik dürüstlüğü hayati önemdedir
  - Bar grafiğinin ekseni sıfırdan başlamalıdır. Ekseni kesip %35 ile %39,6 arasındaki farkı devasa göstermek bir "algı operasyonudur". Bir kez güven kaybedilirse yapılan bütün analizlere güven kaybolur.
  - Zaman ekseninde eşit olmayan aralıklar seçmek de yanıltıcıdır ("çeyreklik iş kaybı" başlıklı grafikte noktalar çeyrek değildi).
  - Veri ne söylüyorsa o gösterilmelidir; araştırmada sonuçları iyi göstermek için veriyi bükmek sonradan ciddi sorun çıkarır.
- Üç boyutlu grafiklerden kesinlikle kaçının
  - 3B bar, 3B pasta ve 3B scatter plot okunmayı zorlaştırır, yanlış oran algısı yaratır. Anlam katmayan her öğe (dikey ızgara çizgileri, gereksiz renkler, süslemeler) çıkarılmalıdır.
- Grafik türü veri türüyle uyumlu olmalıdır
  - Kategorik veride line chart kullanılmaz; kadın-erkek boy karşılaştırması line chart ile çizilirse iki kategori birbirinin devamıymış gibi görünür.
  - Trend/zaman serisi için line chart, kategoriler arası karşılaştırma için bar chart, ilişki için scatter plot kullanılır.
- Pasta grafiği yerine bar grafiği
  - Pasta grafiğinden kesin oran okunamaz; mecbursa iki boyutlu çizilmeli ve yüzdeler yazılmalıdır.
- Yığılmış (stacked) bar grafiğinde alt kategoriler karşılaştırılamaz
  - Gerekirse ayrı grafikler çizilmeli; grafik sayısında sınır yoktur, önemli olan iletişimdir.

## Kısa Tekrar Notları

- Veri keşfi = görselleştirme ve özet istatistikle veriyi anlamak; örüntü, trend, anomali, önemli/alakasız özellikleri bulmak.
- Nominal: sırasız kategori; ordinal: sıralı kategori; sürekli: ölçülen gerçek sayı; kesikli: sayılan tam sayı.
- Anscombe: dört setin hepsinde $\bar{x}=9$, $\bar{y}=7{,}5$, $\sigma_x=3{,}317$, $\sigma_y\approx2{,}03$, $Y=3+0{,}5X$, $R^2=0{,}67$; grafikler farklı.
- Histogram: sürekli değişken, bitişik barlar, kutu genişliği önemli. Bar grafiği: kategorik değişken, ayrık barlar, frekans önceden sayılır.
- Box plot: medyan aykırı değerlere ortalamadan daha dayanıklıdır; kutu ne kadar darsa varyasyon o kadar düşüktür.
- Scatter plot: iki sayısal değişken, aynı $x$'e birden çok $y$ olabilir. Line plot: sıralı veri, her $x$'e tek $y$.
- Mozaik grafiği: kategorik değişkenlerin birlikte frekansları.
- Etkili görselleştirme: dürüstlük, sadelik, doğru tür, az ve bilinçli renk, hikâye.
- Algı kolaylığı sırası: konum/uzunluk > eğim/açı > alan > koyuluk/renk.
- Renk sayısı 3-5 civarında tutulmalı; renk körlüğü dikkate alınmalı.
- 3B grafik yok; pasta grafiği yerine bar grafiği.

## Detaylı Açıklamalar

- **Neden veri keşfi?** Bir müşteri analizinde demografik bilgiler, işlemler, transferler, satın almalar gibi yüzlerce değişken bulunur. Hangi değişkenin problemi çözdüğünü test etmek zordur ve aday çok fazladır. Görselleştirme, bir değişken ya da değişken çifti hakkında hızlıca genel bir kanı edinmeyi sağlar. İlk aşamada bütün veri yerine bir örneklem üzerinde istatistiksel çıkarımlar yapılarak, alan bilgisiyle birlikte bir prototip kurulabilir.

- **Anscombe dörtlüsü.** Slayttaki dört setin her biri 11 satır ve iki değişkenden ($X$, $Y$) oluşur. Sayısal tabloda öğrenciler yalnız D setinde $X$ değerlerinin neredeyse hep 8 olduğunu (biri 19) ve genel olarak $X$ artınca $Y$'nin arttığını, ama ters örneklerin de bulunduğunu söyleyebildi. Grafikte ise: A setinde gürültülü ama pozitif doğrusal bir ilişki; B setinde önce artan, tepe yapıp azalan eğrisel (polinom) bir ilişki; C setinde neredeyse mükemmel doğrusal ilişki ve tek bir aykırı değer; D setinde $X$ ile $Y$ arasında doğrudan ilişki olmaması ve belirgin bir aykırı nokta görüldü. Hoca B setine sezgi için iki örnek verdi: art arda gelen kampanya SMS'lerinin önce işe yarayıp sonra müşteriyi rahatsız etmesi ve insan boyunun yaşla önce artıp yaşlılıkta azalması. Özet istatistiklerin aynı olduğu python ile doğrulandı (dört sette de $\bar{x}=9$, $\bar{y}=7{,}5$, $Y=3+0{,}5X$, $R^2=0{,}67$).

- **R'da çizim.** Bir veri çerçevesinin her sütunu bir vektördür; bir sütunu çizmek bir vektörü görselleştirmektir. Slayttaki örnek (ekrandan, 00:30:00):

  ```r
  plot(sort(dataset$Height), ylim = c(120,200),
       ylab = "Height (in cm)", xlab = "Rank", main = "Distribution of Heights")
  ```

  Python'da matplotlib ve seaborn benzer işlevler sunar; Tableau gibi hazır araçlar da vardır, ama hoca programlama arayüzlerini daha avantajlı buldu.

- **Histogram ve bar grafiği farkı.** Histogramda her bar sayısal bir değer aralığıdır ve barlar bitişiktir (boşluk varsa o aralıkta değer yoktur); frekansı araç kendisi hesaplar. Bar grafiğinde her bar ayrı bir kategoridir (slayttaki örnek: 15-19 yaş arası ölüm nedenleri, toplam $n = 13.778$; ekrandan, 00:35:00) ve barlar ayrık çizilir. Bar grafiği için önce her kategorinin kaç kez geçtiği sayılmalıdır (R'da `table`, Python'da count). Histogramda kutu genişliği 10 birim yerine 2 birim alınınca, düz görünen bir bölgede aslında belirli bir aralıkta çok yüksek frekans olduğu ortaya çıktı; bu yüzden kutu sayısı/genişliği bilinçli seçilmelidir.

- **Box plot.** Kutunun alt kenarı $Q_1$, üst kenarı $Q_3$, içindeki çizgi medyandır ($Q_2$); bıyıklar minimum ve maksimuma uzanır (ekrandan, 00:40:00). Medyan, değerler sıralanınca ortadaki değerdir; ortalama birkaç uç değerle kayabildiği için medyan daha dayanıklıdır. $IQR = Q_3 - Q_1$ aykırı değer tespitinde kullanılır.
  - Ders sonrası not: Hoca aykırı değer sınırını "medyandan $\pm 1{,}5 \cdot IQR$" diye anlattı (00:42:52). Yaygın (Tukey) kuralı büyük olasılıkla şudur: $Q_1 - 1{,}5\cdot IQR$'nin altındaki ve $Q_3 + 1{,}5\cdot IQR$'nin üstündeki değerler olası aykırı değerdir.
  - Altı değişkenin yan yana kutu grafiğinde (`boxplot(dataset, col = rainbow(6), ylab = "Appropriate Units")`, ekrandan, 00:45:00) en düşük varyasyonun "Hip" değişkeninde olduğu, çünkü kutunun en dar olduğu söylendi.

- **Scatter ve line plot.** Scatter plot iki sayısal değişken içindir (kategorik değişken bu grafikte gösterilmez); aynı $x$ değerine birden çok $y$ düşebilir. Örnek kod: `plot(dataset$Hip, dataset$Waist, xlab = "Hip", ylab = "Waist", main = "Circumference (in cm)", pch = 2, col = "blue")` (ekrandan, 01:00:00); grafikte pozitif korelasyon ve bir olası aykırı değer işaretliydi. Line plot sıralı veri, sinyal ve zaman serisi içindir ve her $x$'e tek $y$ düşmelidir (örnek: `plot(t1, D2$DELL, type="l", ...)`, ekrandan, 01:05:00).

- **Grafik türü seçimi.** Gösterilmek istenen şey karşılaştırma, ilişki, dağılım ya da bileşim (composition) olabilir (ekrandan, 01:30:00). Zaman içindeki karşılaştırmada line/column chart, kategoriler arası karşılaştırmada bar chart, iki değişkenli ilişkide scatter, üç değişkende bubble chart, tek değişkenli dağılımda histogram, bileşimde stacked bar/area veya (gerekirse) pasta grafiği kullanılır.

- **Algısal doğruluk.** Derste dört soru soruldu: iki barın uzunluk oranı (gerçek oran 4; tahminler 3-4), iki doğrunun eğim oranı (gerçek 4; tahminler 2,5-5), iki dairenin alan oranı (gerçek 8; tahminler 3,5-9) ve iki dairenin koyuluk oranı (net bir cevap yok). Tahminlerin dağınıklığı arttıkça kodlamanın verimsizleştiği görüldü. Bu yüzden karşılaştırma gerekiyorsa konum ve uzunluğa dayalı grafikler (bar, scatter, line) seçilmelidir; renkli harita gibi gösterimler yalnız genel bir resim verir.

- **Renk.** Renk sayısı en fazla 5-8 olmalı, 3-5 idealdir. Değerin şiddetini göstermek için aynı rengin tonları kullanılmalıdır. Dünyadaki erkeklerin yaklaşık %10'unun renk körü olduğu söylendi (yaklaşık 3,5 milyar erkek için yaklaşık 350 milyon kişi).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
