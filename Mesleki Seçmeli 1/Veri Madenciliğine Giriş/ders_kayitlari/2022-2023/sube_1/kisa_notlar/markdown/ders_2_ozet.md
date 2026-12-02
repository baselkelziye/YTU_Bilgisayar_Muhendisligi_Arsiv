# Ders 2 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatılmış, altyazının Türkçe çevrilmeye çalışılan bölümleri çoğunlukla anlamsız. Konu akışı karelerden (slaytlardan) ve altyazının İngilizce kısımlarından kurulmuştur. -->

## Genel Konular

- Veri madenciliği sürecinde görselleştirmenin yeri
  - Görselleştirme, veriyi görsel ya da tablo biçimine dönüştürmektir. Verinin özelliklerini ve nitelikler arasındaki ilişkileri anlamaya yardım eder (ekrandan, 00:20:00).
  - İnsanlar görsel sunulan büyük miktardaki bilgiyi iyi çözümler; görsellerde genel örüntüler, eğilimler, aykırı değerler ve olağan dışı örüntüler kolayca fark edilir.
  - Görselleştirme süreçte iki yerde kullanılır: veriyi keşfederken ve sonuçları sunarken.
- Veri madenciliği adımları
  - Derste sözlü olarak sıralanan adımlar: veri toplama/seçme, ön işleme (temizleme, dönüştürme, etiketleme), veri keşfi ve görselleştirme, algoritma seçimi ve modelleme, değerlendirme (gerekirse başa dönme), dağıtım (deployment) ya da mevcut uygulamaya entegrasyon.
  - Slayttaki döngü (ekrandan, 00:25:00): ilginç bir soru sor, veriyi elde et, veriyi keşfet, veriyi modelle, sonuçları ilet ve görselleştir. Her adımdan bir öncekine dönülebilir; süreç yeni bir soruyla yeniden başlar.
- Veri kümesi ve veri türleri
  - Veri kümesi, nesneleri (örnekleri) tanımlayan nitelikler kümesidir; satırlar nesne, sütunlar niteliktir.
  - Kategorik veriler: nominal (değerler arasında sıra yok) ve ordinal (sıralı kategoriler; örneğin yavaş, orta, hızlı ya da ilkokul, ortaokul, lise, üniversite).
  - Sayısal veriler: sürekli (sıcaklık, boy, kan basıncı gibi ölçülen ve hep yaklaşık olan değerler) ve kesikli (sayılabilen değerler).
  - Nominalde yalnız farklılık (eşit / eşit değil), ordinalde farklılık ve sıra, sayısal niteliklerde ayrıca aritmetik işlemler anlamlıdır.
- Özet istatistiklerin yetersizliği: Anscombe dörtlüsü
  - Dört veri kümesinin ortalaması, standart sapması, regresyon doğrusu ve $R^2$ değeri aynıdır, ama saçılım grafikleri tamamen farklıdır (ekrandan, 00:30:00 ve 00:35:00).
- Aykırı değer ile hata farkı
  - Aykırı değer, olası ama normalden sapan bir değerdir (2,25 m boyunda bir basketbolcu). Hata, oluşması mümkün olmayan, bir sorun yüzünden veriye girmiş değerdir (5,3 m boy).
- Tek değişkenli grafikler
  - Slayttaki liste (ekrandan, 00:40:00): nokta grafiği, kutu-bıyık grafiği, histogram, jitter grafiği, hata çubuğu grafiği, kümülatif dağılım fonksiyonu.
  - Histogram: sayısal bir değişkenin dağılımını gösterir; dikey eksen sıklıktır. Aralık (bin) genişliği değişince görünen dağılım değişir (ekrandan, 00:45:00 ve 00:50:00).
  - Çubuk grafik: kategorik verinin sıklığını gösterir; çubuklar arasında boşluk vardır, çünkü kategoriler birbirinden ayrıdır. Histogramda boşluk yoktur, çünkü x ekseni sürekli aralıklardır.
  - Kutu grafiği: minimum, Q1, medyan, Q3, maksimum; IQR = Q3 − Q1 (ekrandan, 00:55:00). Nitelikleri karşılaştırmak için de kullanılır (ekrandan, 01:00:00).
- İki ve daha çok değişkenli grafikler
  - Saçılım grafiği: iki değişken arasındaki doğrusal, doğrusal olmayan ya da hiç olmayan ilişkiyi ve olası aykırı değerleri gösterir (ekrandan, 01:20:00).
  - Çizgi grafiği: noktaları birleştirir; zaman serisi ve sıralı veri için uygundur. Aynı grafikte birden çok seri (örneğin iki şirketin hisse fiyatı) lejantla karşılaştırılabilir.
  - Mozaik grafik: iki ya da üç kategorik değişkenin oranlarını gösterir; pasta grafiğine benzer şekilde parçalar bir bütünü oluşturur (ekrandan, 01:25:00).
- Grafik dürüstlüğü ve iyi görselleştirme ilkeleri
  - Kesik eksenle farkı abartmak, zaman eksenini eşit aralıklı çizmemek gibi yanıltıcı grafik örnekleri (ekrandan, 01:30:00 ve 01:35:00).
  - Edward Tufte ve "chartjunk": mesaja katkısı olmayan ızgara, arka plan, 3B şekil ve resimlerden kaçınmak (ekrandan, 01:40:00 ve 01:45:00).
  - Ne göstermek istediğine göre grafik seçimi: karşılaştırma, ilişki, dağılım, bileşim (ekrandan, 01:50:00).
  - Çubuk ve çizgi seçimi: çizgi yalnız sürekli/sıralı veri için uygundur; ayrı kategorilerde çubuk kullanılır (ekrandan, 01:55:00).
- Algısal doğruluk
  - Uzunluk ve konum oranları kolay tahmin edilir; eğim, alan ve renk yoğunluğu oranları zor tahmin edilir (ekrandan, 02:10:00 ve 02:15:00).
  - Pasta ve çubuk grafik karşılaştırması: çubuk grafikte oranlar daha kesin karşılaştırılır (ekrandan, 02:20:00).
  - Sıralı (ordinal) veride renk kullanılacaksa parlaklık ve doygunluk kademeli değiştirilir (ekrandan, 02:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Görselleştirme veri madenciliğinin kritik bir adımıdır
  - Anscombe örneğinde aynı özet istatistiklere sahip veriler grafiğe dökülünce bambaşka örüntüler gösterdi; bu yüzden veriye mutlaka bakmak gerekir.
- Ortalama aykırı değerlere duyarlıdır, medyan değildir
  - Çok uzun bir kişi grubun ortalama boyunu yükseltir; kutu grafiği medyanı gösterir.
- Q3 + 1,5·IQR üstü ve Q1 − 1,5·IQR altı değerler genelde aykırı sayılır
  - Ders sonrası not: Hoca bunu kısaca "1,5 IQR'nin üstü ve altı aykırıdır" diye söyledi; doğrusu sınırların kutunun kenarlarından ölçülmesidir: üst sınır $Q3 + 1{,}5\cdot IQR$, alt sınır $Q1 - 1{,}5\cdot IQR$.
- Histogram ile çubuk grafik farkı
  - Histogram sürekli aralıklar, çubuk grafik ayrı kategoriler içindir; çubuklar arasındaki boşluk bu farkı gösterir.
- 3B grafikler her şeyi kötüleştirir
  - 3B şekiller, gereksiz renkler ve arka plan resimleri oranları okunmaz yapar. Hoca pasta grafikten mümkünse uzak durmayı, kullanılacaksa yüzdeleri yazmayı önerdi.
- Kesin karşılaştırma için konum ve uzunluk kullanılmalı
  - En etkili kodlama konum ve uzunluktur (nokta, çizgi, çubuk grafik); en az etkili olan renktir.

## Kısa Tekrar Notları

- Görselleştirme: veriyi görsel ya da tablo biçimine dönüştürme; örüntü, eğilim ve aykırı değer bulmaya yarar.
- Süreç: soru, veri, keşif, model, sonuç iletme; her adımdan geri dönülebilir.
- Nominal: yalnız eşit/eşit değil. Ordinal: ayrıca sıra. Sayısal: ayrıca aritmetik.
- Sürekli değişken ölçülür ve yaklaşıktır; kesikli değişken sayılır.
- Anscombe: dört küme, aynı $\mu_x=9$, $\mu_y=7{,}5$, $\sigma_x=3{,}317$, $\sigma_y=2{,}03$, $Y=3+0{,}5X$, $R^2=0{,}67$; grafikleri farklı.
- Aykırı değer olası ama nadirdir; hata imkânsız değerdir.
- Histogram: sürekli veri, bitişik çubuklar, bin genişliği görüntüyü değiştirir.
- Çubuk grafik: kategorik veri, aralıklı çubuklar.
- Kutu grafiği: min, Q1, medyan, Q3, max; IQR = Q3 − Q1.
- Saçılım: iki değişken ilişkisi. Çizgi: zaman serisi. Mozaik: kategorik oranlar.
- Kesik eksen ve eşit olmayan zaman aralıkları grafiği yanıltıcı yapar.
- Chartjunk: gereksiz ızgara, arka plan, 3B, resim.
- Algı sırası: konum/uzunluk en iyi, eğim/alan zor, renk en kötü.

## Detaylı Açıklamalar

- **Anscombe dörtlüsü.** Slayttaki dört kümenin (A, B, C, D) her birinde 11 nokta vardır. A, B ve C'de X değerleri aynıdır (10, 8, 13, 9, 11, 14, 6, 4, 12, 7, 5); D'de 10 nokta $X=8$, bir nokta $X=19$'dur. Özet istatistikler dördünde de aynıdır: $\mu_x=9{,}0$, $\sigma_x=3{,}317$, $\mu_y=7{,}5$, $\sigma_y=2{,}03$, regresyon $Y=3+0{,}5X$, $R^2=0{,}67$ (ekrandan, 00:30:00). Bu değerler python ile kontrol edildi ve doğrulandı. Grafiğe dökülünce (ekrandan, 00:35:00) A gürültülü doğrusal bir artış, B parabol biçiminde doğrusal olmayan bir ilişki, C neredeyse kusursuz bir doğru ve bir aykırı nokta, D ise X'in sabit olduğu (Y'nin X'e bağlı olmadığı) tek bir aykırı noktanın regresyonu belirlediği bir küme gösterir. Ders, tabloya bakarak bu farkların görülemediğini, grafikle hemen görüldüğünü göstermek için bu örneği kullandı.
- **Histogram ve bin genişliği.** Slayttaki R kodu `hist(dataset$bp.sys, col = "lightblue", xlab = "Systolic Blood Pressure", main = "Blood Pressure")` sistolik kan basıncının dağılımını çizer; dağılım 110-120 civarında tepe yapan, sağa çarpık bir biçimdedir (ekrandan, 00:45:00). Aynı veri `breaks = seq(80,220,by=2)` ile 2 birimlik aralıklarla çizilince yuvarlak değerlerde (100, 110, 120, 130, 140) belirgin sivri tepeler ortaya çıkar (ekrandan, 00:50:00). <!-- BELİRSİZ: Hocanın bu sivri tepeleri nasıl yorumladığı altyazıda okunamıyor. -->
- **Kutu grafiği.** Kutunun alt kenarı Q1 (25. yüzdelik), üst kenarı Q3 (75. yüzdelik), ortadaki çizgi medyandır; bıyıklar minimum ve maksimuma uzanır (ekrandan, 00:55:00). Q3 − Q1 farkına IQR denir. Kutu grafikleri birden çok niteliği yan yana karşılaştırmak için de kullanılır: slayttaki `boxplot(dataset, col = rainbow(6), ylab = "Appropriate Units")` çıktısında boy, kilo, bel, kalça, sistolik ve diyastolik kan basıncı yan yana görülür (ekrandan, 01:00:00). Hoca, kilonun boya göre daha geniş bir yayılım gösterdiğini, çünkü boyun kolay değişmediğini ama kilonun alınıp verilebildiğini söyledi.
- **Saçılım grafiği.** `plot(dataset$Hip, dataset$Waist, xlab = "Hip", ylab = "Waist", main = "Circumference (in cm)", pch = 2, col = "blue")` kalça ve bel çevresi arasında güçlü pozitif bir ilişki gösterir; kalça değeri 40 civarında olan tek nokta olası aykırı değer olarak işaretlenmiştir (ekrandan, 01:20:00).
- **Mozaik grafik.** Örnekte büyük baştankara dişilerinde yumurta alma deneyi ile sıtma görülmesi ilişkisi vardır. Kontrol grubunda 35 kuştan 7'si (oran 0,2), yumurta alma grubunda 30 kuştan 15'i (oran 0,5) sıtmalıdır; toplam 65 kuş (ekrandan, 01:25:00). Mozaik grafikte sütun genişlikleri grup büyüklüğünü, sütun içindeki bölünme sıtma oranını gösterir. Slaytta R kodu: `library(vcd)` ve `mosaic(HairEyeColor, shade=TRUE, legend=FALSE)`.
- **Yanıltıcı grafikler.** Birinci örnekte en yüksek vergi oranı %35'ten %39,6'ya çıkıyor, ama dikey eksen 34'ten başladığı için ikinci çubuk birincinin yaklaşık 5,6 katı yüksek görünüyor; gerçek oran yalnız yaklaşık 1,13 kat (ekrandan, 01:30:00; oranlar python ile hesaplandı). İkinci örnekte çeyrek bazında iş kaybı grafiğinde x ekseninde Aralık '07, Eylül '08, Mart '09, Haziran '10 eşit aralıklıymış gibi çizilmiş; böylece artış düz bir doğru gibi görünüyor (ekrandan, 01:35:00).
- **Grafik seçimi.** "Chart Suggestions" diyagramı (ekrandan, 01:50:00) dört amaca ayrılır: karşılaştırma (öğeler arasında ya da zaman içinde; çubuk, sütun, çizgi, dairesel alan grafiği), ilişki (iki değişken için saçılım, üç değişken için kabarcık grafiği), dağılım (az veri noktası için sütun histogramı, çok veri noktası için çizgi histogramı, iki değişken için saçılım, üç değişken için 3B alan grafiği) ve bileşim (zamanla değişen için yığılmış sütun/alan grafikleri, statik için pasta, şelale ve yığılmış %100 sütun grafiği).
- **Algısal doğruluk.** Hoca öğrencilerden iki çubuğun uzunluk oranını tahmin etmelerini istedi; tahminler 3-4 arasında toplandı, doğru cevap 4'tü. Eğim, alan ve renk koyuluğu sorularında tahminler çok dağıldı. Sonuç: oranları kesin göstermek için konum ve uzunluk en etkili, renk en az etkili kodlamadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
