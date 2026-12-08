# Ders 14 Çalışma Özeti: Regresyon Tekrarı, Trigonometrik ve Çoklu Regresyon, Dersin Genel Değerlendirmesi

## Genel Konular

- İnterpolasyon, ekstrapolasyon ve regresyon farkı
  - İnterpolasyon, verilen noktalardan geçen bir fonksiyon üretip ara değerleri tahmin eder. Ekstrapolasyon, verilen aralığın dışındaki (örneğin 1 ile 5 arası verildiyse 1'den küçük ya da 5'ten büyük) değerleri tahmin eder.
  - Regresyon bütün noktalardan geçmez. Bütün veriyi hesaba katar ve hataların karelerinin toplamını en küçük yapan fonksiyonu bulur.
  - 1000 noktalık veride kübik interpolasyon için 4 nokta yeter, geri kalan veri kullanılmaz. Regresyon ise bütün örnekleri görür.
- Eğitim ve test ayrımı
  - Veri seti genellikle %90 eğitim (train), %10 test olarak ikiye bölünür (ekrandan, 00:10:00).
  - Eğitimde karesel hata en iyi modeli bulmak için, testte ise modelin hiç görmediği veri üzerindeki başarısını ölçmek için kullanılır.
- Doğrusal regresyon tekrarı
  - $y = a + bx$ için normal denklemler: $na + b\sum x_i = \sum y_i$ ve $a\sum x_i + b\sum x_i^2 = \sum x_i y_i$.
  - Örnek ($n = 6$, $\sum x = 30$, $\sum x^2 = 220$, $\sum y = 66.1$, $\sum xy = 470.2$): $a \approx 1.038$, $b \approx 1.996$. <!-- BELİRSİZ: bu örneğin karesi yok; sayılar altyazıdan alındı ve python ile tutarlı çıktı. -->
  - Sabit terimsiz doğru $y = ax$: $a = \dfrac{\sum x_i y_i}{\sum x_i^2}$ (ekrandan, 00:15:00).
- İkinci dereceden (parabol) regresyon
  - $y = A + Bx + Cx^2$ için katsayı matrisi $n, \sum x, \sum x^2, \sum x^3, \sum x^4$ ile, sağ taraf $\sum y, \sum xy, \sum x^2 y$ ile dolar.
  - Ekrandaki örnekte Cramer kuralıyla $A = -3$, $B = 0$, $C = 1$, yani $y = x^2 - 3$ bulundu (ekrandan, 00:20:00).
- Model seçimi
  - Polinom derecesi sonlu farklarla tespit edilebilir.
  - $y$ eksenine göre simetri varsa çift (ikinci dereceden) fonksiyon, periyodik değişim varsa sinüs/kosinüs, logaritmik görünüm varsa logaritmik ya da üstel model seçilir. Bunlar parçalı (hibrit) olarak da birleştirilebilir.
- Doğrusal olmayan modellerin doğrusallaştırılması
  - $y = a b^x$: $\ln y = \ln a + x \ln b$. Örnekte $a \approx 5.202$, $b \approx 3.299$ (ekrandan, 00:25:00).
  - $y = a x^b$: $\ln y = \ln a + b \ln x$. Örnekte $y \approx 3x^{1.5}$ (ekrandan, 00:30:00).
- Trigonometrik (Fourier tipi) regresyon
  - Model $F(x) = a_0 + a_1\cos x + b_1 \sin x + a_2 \cos 2x + b_2 \sin 2x + \dots$ (ekrandan, 00:35:00).
  - Hatanın $a_0$, $a_1$, $b_1$'e göre kısmi türevleri sıfıra eşitlenir, $3 \times 3$ (terim artınca $5 \times 5$) bir doğrusal sistem elde edilir.
  - $y = a_0 + a_1\cos x$ örneğinde $a_0 = 1.6$, $a_1 = -2$, yani $y = 1.6 - 2\cos x$ (ekrandan, 00:50:00).
  - $a_0$ işaretin DC bileşeni, $a_1$ ve $b_1$ sinüzoidal (AC) bileşenlerin katsayılarıdır.
- Çoklu regresyon
  - Birden fazla girişli sistem: $Q = a_0 D^{a_1} S^{a_2}$ (akış miktarı $Q$, boru çapı $D$, eğim $S$).
  - Logaritma alınarak $y = a_0 + a_1 x_1 + a_2 x_2$ biçimine getirilir, normal denklemler çözülür. Sonuç $Q \approx 55.9\, D^{2.62} S^{0.54}$ (ekrandan, 01:30:00).
- Dersin genel değerlendirmesi ve ileri konular
  - Derste anlatılmayan diferansiyel denklemlerin sayısal çözümü (Euler, Runge-Kutta) ve optimizasyon tanıtıldı.
  - Kaotik sistemlerin (Lorenz) Runge-Kutta ile çözümünden şifreleme anahtarı üretme örneği gösterildi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Formüllerin ispatı sorulmaz; ispatın sonunda elde edilen formülü doğru işletmek yeterlidir.
- Regresyonun güzelliği, bütün veri noktalarının işin içine katılmasıdır.
- Doğrusal olmayan modellerde ($a e^{bx}$, $a b^x$, $a x^b$) logaritma alıp doğrusal regresyona dönmek, doğrudan kısmi türev almaktan çok daha kolaydır. Hoca bu konulardan soru gelebileceğini söyledi.
- Hatanın kısmi türevi alınırken kural hep aynıdır: üs başa gelir, içerisi aynen yazılır, içerinin ilgili katsayıya göre türevi ile çarpılır.
- Bu dersteki konular birbirine bağlıdır: regresyon, doğrusal denklem sistemlerinin çözümünü, türevi ve Taylor mantığını kullanır.
- Yapay sinir ağlarının eğitimi de aynı mantıkla, ağırlıkların kısmi türevlerle güncellenmesiyle yapılır.

## Kısa Tekrar Notları

- İnterpolasyon: noktalardan geçer. Regresyon: hata kareleri toplamını en küçük yapar, noktalardan geçmek zorunda değildir.
- Ekstrapolasyon: verilen aralığın dışını tahmin etmek.
- Eğitim/test: genellikle %90 / %10.
- $y = a + bx$: $\begin{bmatrix} n & \sum x \\ \sum x & \sum x^2 \end{bmatrix}\begin{bmatrix} a \\ b \end{bmatrix} = \begin{bmatrix} \sum y \\ \sum xy \end{bmatrix}$.
- $y = ax$: $a = \sum xy / \sum x^2$.
- Parabol: matris $n, \sum x, \dots, \sum x^4$; sağ taraf $\sum y, \sum xy, \sum x^2 y$.
- $y = a x^b \Rightarrow \ln y = \ln a + b \ln x$; $y = a b^x \Rightarrow \ln y = \ln a + x \ln b$.
- Trigonometrik regresyon: $a_0$ = DC bileşen, $a_k$ kosinüs, $b_k$ sinüs katsayıları.
- Çoklu regresyon: $Q = a_0 D^{a_1} S^{a_2} \Rightarrow \log Q = \log a_0 + a_1 \log D + a_2 \log S$.
- Diferansiyel denklemlerin sayısal çözümü: Euler, Runge-Kutta (en yaygını 4. derece).

## Detaylı Açıklamalar

- **Regresyonun mantığı.** İnterpolasyonda polinomun derecesi kullanılan nokta sayısıyla belirlenir; kübik bir polinom için dört nokta yeter ve bin noktalık verinin geri kalanı kullanılmaz. Regresyon ise bütün noktaları hesaba katar. Gerçek değer ile modelin verdiği değer arasındaki farkların kareleri toplanır ve bu toplam en küçük yapılır. Model eğitim verisiyle kurulur, test verisiyle hiç görmediği örneklerdeki başarısı ölçülür.

- **Doğrusal regresyon.** $y = a + bx$ modelinde bilinmeyenler $a$ ve $b$'dir; $n$, $\sum x_i$, $\sum x_i^2$, $\sum y_i$, $\sum x_i y_i$ tablodan hesaplanır. Bu iki bilinmeyenli iki denklem determinant, Cramer kuralı ya da önceki konulardaki doğrusal denklem çözüm yöntemleriyle çözülür. Sabit terimsiz $y = ax$ modeli orijinden geçen doğrudur ve tek katsayısı $a = \sum x_i y_i / \sum x_i^2$ ile bulunur. Hoca bunun sezgisel olarak $y$'lerin $x$'lere oranına, yani eğime benzediğini söyledi.

- **Parabol örneği (ekrandan, 00:20:00).** Veri: $x = 2, 3, 5, 6, 8$; $y = 1, 6, 22, 33, 61$. Toplamlar: $\sum x = 24$, $\sum x^2 = 138$, $\sum x^3 = 888$, $\sum x^4 = 6114$, $\sum y = 123$, $\sum xy = 816$, $\sum x^2 y = 5700$. Sistem:

  $$\begin{bmatrix} 5 & 24 & 138 \\ 24 & 138 & 888 \\ 138 & 888 & 6114 \end{bmatrix}\begin{bmatrix} A \\ B \\ C \end{bmatrix} = \begin{bmatrix} 123 \\ 816 \\ 5700 \end{bmatrix}$$

  $\Delta = 8316$, $\Delta_A = -24948$, $\Delta_B = 0$, $\Delta_C = 8316$; buradan $A = -3$, $B = 0$, $C = 1$ ve $y = x^2 - 3$. Bu veride model noktaları birebir sağlar ($x = 3$ için $9 - 3 = 6$). Her veride böyle olmaz; çoğu zaman küçük hatalar kalır.

- **Trigonometrik regresyon.** Periyodik verilerde model sinüs ve kosinüslerin toplamı olarak kurulur. $F(x_i) = a_0 + a_1 \cos x_i + b_1 \sin x_i$ için hata fonksiyonunun kısmi türevleri sıfıra eşitlenince şu normal denklemler çıkar (ekrandan, 00:35:00):

  $$\begin{aligned} n a_0 + a_1 \textstyle\sum \cos x_i + b_1 \sum \sin x_i &= \textstyle\sum y_i \\ a_0 \textstyle\sum \cos x_i + a_1 \sum \cos^2 x_i + b_1 \sum \sin x_i \cos x_i &= \textstyle\sum y_i \cos x_i \\ a_0 \textstyle\sum \sin x_i + a_1 \sum \sin x_i \cos x_i + b_1 \sum \sin^2 x_i &= \textstyle\sum y_i \sin x_i \end{aligned}$$

  Terim sayısı arttıkça ($a_2$, $b_2$ eklenince) matris $5 \times 5$ olur (ekrandan, 00:45:00). Kosinüs örneğinde ($x = 0^\circ, 15^\circ, \dots, 75^\circ$) $6a_0 + 4.298a_1 = 1.004$ ve $4.298a_0 + 3.5a_1 = -0.123$ sistemi çözülür; $y = 1.6 - 2\cos x$ bulunur (ekrandan, 00:50:00).

- **Çoklu regresyon (ekrandan, 01:20:00 ve 01:30:00).** İki girişli, bir çıkışlı sistemde $Q = a_0 D^{a_1} S^{a_2}$ modelinin logaritması alınır: $\log Q = \log a_0 + a_1 \log D + a_2 \log S$. $y = \log Q$, $x_1 = \log D$, $x_2 = \log S$ denirse model $y = a_0' + a_1 x_1 + a_2 x_2$ olur ve $3 \times 3$ normal denklem sistemi çözülür. 9 örnekli tabloda $a_0' = 1.7475$, $a_1 = 2.62$, $a_2 = 0.54$ bulunur; ters dönüşümle $Q \approx 55.9\, D^{2.62} S^{0.54}$.
  - Ders sonrası not: Ekrandaki matriste $\sum x_1^2$ yerine $0.924$ yazılmıştı; hoca bunun hatalı olduğunu söyledi. Tablodan hesaplanan doğru değer $0.954$'tür (sonuç bu değerle elde edilmiştir). Ayrıca $\sum \log Q$ tabloda $11.695$, matriste $11.691$ yazılmıştı; doğrusu $11.691$'dir.

- **Dersin değerlendirmesi.** Hoca bu dersi, algoritma bilgisini matematikle birleştiren, yapay zekâ, sinyal işleme ve görüntü işleme gibi alanlara hazırlayan bir ders olarak değerlendirdi. Derste işlenmeyen konular olarak diferansiyel denklemlerin sayısal çözümünü (Euler, Runge-Kutta) ve optimizasyonu (genetik algoritma, karınca/arı kolonisi, sürü optimizasyonu gibi esinlenmiş algoritmalar) tanıttı. Kaotik bir sistemin Runge-Kutta ile çözümünden elde edilen sayıların bitlerinin, şifrelemede XOR anahtarı olarak kullanılabileceğini gösterdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
