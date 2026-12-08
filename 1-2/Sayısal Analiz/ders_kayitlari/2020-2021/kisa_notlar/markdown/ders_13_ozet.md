# Ders 13 Çalışma Özeti: Lagrange Enterpolasyonu, Regresyon ve En Küçük Kareler Yöntemi

## Genel Konular

- Doğrusal enterpolasyonun sınırları
  - $Ax + B$ biçimindeki doğru, veri setinden seçilen iki nokta ile kurulur. Örnek tabloda $(1, 6)$ ve $(5, 17)$ noktaları $A + B = 6$, $5A + B = 17$ denklemlerini verir (ekrandan, 00:10:00).
  - Bin noktalık bir veri setinde yalnız iki noktaya bakmak verinin geri kalanını yok saymaktır. Veri doğrusal değilse hata büyür.
  - Bir iyileştirme fikri: rastgele seçilen farklı nokta çiftlerinden çok sayıda doğru (örneğin 500 tane) üretip $A$ ve $B$ katsayılarının ortalamasını almak. Bu modelin hatası tek bir doğrunun hatasından çok daha küçük olur.
  - Modelin hatası, seçilmeyen noktalarda hesaplanan değer ile gerçek değer farkının kareleri toplamıyla ölçülür: $\sum_{i=0}^{N-2} (y_c - y_a)^2$ (ekrandan, 00:15:00).
- Parçalı (spline) yaklaşım ve aşırı uydurma
  - Veri x eksenine göre sıralanıp parçalara bölünebilir. Parçalar eşit sayıda noktadan oluşursa yaklaşım parametrik, verinin dağılımına göre değişirse adaptif olur. Her parçaya ayrı bir doğru uydurulur ve parçalı bir fonksiyon elde edilir.
  - Spline (şerit) yöntemleri bu fikre dayanır. Parça sayısı arttıkça, sayısal integralde olduğu gibi, hata azalır.
  - Enterpolasyon fonksiyonu seçilen noktaların hepsinden geçmek zorundadır. Örneğin 1000 noktadan 6'sını seçip 5. dereceden bir eğri kurmak kalan 994 noktadaki eğilimi kaçırabilir. Buna aşırı uydurma (overfitting, ezberleme) denir.
- Gregory-Newton enterpolasyonunun tekrarı
  - $F(x) = f_0 + \sum_{i=1}^{n} \binom{k}{i} \Delta^i f_0$, $k = \dfrac{x - x_0}{h}$, $\binom{k}{i} = \dfrac{k(k-1)\cdots(k-i+1)}{i!}$ (ekrandan, 00:20:00).
  - Fark tablosunda bir sütunun bütün değerleri eşitlenince bir sonraki fark sıfır olur ve tablo orada biter. Bu işlem sayısal türev almaya benzer: $x^4$ beş kez türetilince sıfıra iner.
  - Adım sabit ama 1'den farklıysa formüldeki $h$ kuvvetleri hesaba katılır. Adım sabit değilse değişken dönüşümü yapılır, önce $z$'ye bağlı geçici formül bulunur, sonra $x$'e geri dönülür.
- Lagrange enterpolasyonu
  - Noktalar arasındaki aralıkların eşit olması gerekmez. $g(x) = \sum_{i=0}^{n} L_i(x)\, y_i$, $L_i(x) = \prod_{j=0,\ j \ne i}^{n} \dfrac{x - x_j}{x_i - x_j}$ (ekrandan, 00:35:00 ve 00:40:00).
  - $j = i$ durumu paydayı sıfır yapacağı için çarpımdan çıkarılır.
  - $n+1$ nokta ile en fazla $n$. dereceden polinom kurulur. $n = 1$ doğrusal, $n = 2$ kuadratik enterpolasyon formülünü verir.
- Regresyon
  - Bütün noktalardan geçmeye çalışmak yerine noktaların eğilimini en iyi temsil eden fonksiyon bulunur. Enterpolasyondaki gibi bir aşırı uydurma doğrudan oluşmaz.
  - Amaç hataların (mutlak değer ya da kare) toplamını en küçük yapmaktır. Hatayı belirleyen tek şey model katsayılarıdır.
- En küçük kareler yöntemi
  - Doğru: $S = \sum (y_i - A - Bx_i)^2$ fonksiyonunun $A$'ya ve $B$'ye göre kısmi türevleri sıfıra eşitlenir. Sonuç iki bilinmeyenli bir denklem sistemidir.
  - Sabit terimsiz doğru $y = ax$ için $a = \dfrac{\sum x_i y_i}{\sum x_i^2}$ (ekrandan, 02:30:00).
  - Parabol $A + Bx + Cx^2$ için üç kısmi türev ve $3 \times 3$ sistem kurulur (ekrandan, 02:35:00).
- Doğrusal olmayan fonksiyonların doğrusallaştırılması
  - $y = a e^{bx}$, $y = a b^x$ ve $y = a x^b$ gibi modeller logaritma alınarak $Y = A + BX$ biçimine getirilir, doğrusal regresyonla çözülür, sonra geri dönüşüm yapılır (ekrandan, 02:45:00).
- Uygulama alanları
  - Ses ve görüntü büyütme (yeni örnek ya da piksel üretme), algoritmanın çalışma süresini deney verisinden tahmin etme, sıcaklık tahmini, devre karakteristiği çıkarma.

## Hocanın Özellikle Vurguladığı Kısımlar

- Gregory-Newton sorusunda $x$ değerleri eşit aralıklı değilse akla gelmesi gereken ilk şey değişken dönüşümüdür.
  - Lagrange yönteminde ise değişken dönüşümüne gerek yoktur, çünkü Lagrange aralıklara bakmaz ve daha genel bir yöntemdir.
- Lagrange ve Gregory-Newton sınavda sorulabilecek konulardır. Elin alışması için örnekleri tekrar tekrar çözmek gerekir.
- Lagrange formülünü ezberlemek gerekmez. $L_i$ yazılırken payında hiçbir zaman $x - x_i$ terimi olmaz, paydada her zaman $x_i$'den diğer bütün $x_j$'ler çıkarılır. Bu düzen görülünce formül kendiliğinden yazılır.
- Enterpolasyonda veri setinden yalnız $n+1$ nokta kullanılır. Bin noktadan uygun alt kümeyi seçmek şansa kalır. Regresyon bütün veriyi kullanır.
- Regresyonun türetilmesi (ispat) sınavda istenmez. Ama mantığı, yani hatanın katsayılara göre kısmi türevlerinin sıfıra eşitlenmesi, diğer yöntemleri anlamak için önemlidir.
- Hatanın karesinin alınma nedeni türev almayı kolaylaştırmaktır. Mutlak değer fonksiyonunun türevi daha zordur.
- Gerçek uygulamada veri eğitim (train) ve test kümelerine ayrılır. Model, hiç görmediği test verisinde yeterli başarıyı gösterirse yeni verilerde kullanılır.
- Bir yöntemi arka planını bilmeden, varsayılan ayarlarla kullanmak kötü sonuç verebilir. Hangi enterpolasyon türünün kullanıldığını bilmek önemlidir.

## Kısa Tekrar Notları

- Doğrusal enterpolasyon: 2 nokta, $Ax + B$. Kuadratik: 3 nokta. $n$. derece: $n+1$ nokta.
- Enterpolasyon fonksiyonu seçilen noktaların hepsinden geçer. Bu da aşırı uydurmaya yol açabilir.
- Gregory-Newton: eşit aralık gerekir. Eşit değilse değişken dönüşümü yapılır.
- Lagrange: $g(x) = \sum L_i(x) y_i$, $L_i(x) = \prod_{j \ne i} \frac{x - x_j}{x_i - x_j}$. Eşit aralık gerekmez.
- Veri sırası Lagrange sonucunu değiştirmez.
- Enterpolasyon aralık içinde tahmin yapar. Aralık dışındaki tahmin ekstrapolasyondur.
- Regresyon: hata kareleri toplamı $S$'yi en küçük yapan katsayıları bulur.
- Doğrusal regresyon normal denklemleri:
  - $nA + B\sum x_i = \sum y_i$
  - $A\sum x_i + B\sum x_i^2 = \sum x_i y_i$
- Parabol için sisteme $\sum x_i^3$, $\sum x_i^4$ ve $\sum x_i^2 y_i$ eklenir.
- $y = ax$: $a = \sum x_i y_i / \sum x_i^2$.
- $y = ab^x$: $\ln y = \ln a + x \ln b$. $y = ax^b$: $\ln y = \ln a + b \ln x$. Doğrusal regresyondan sonra $a = e^A$.

## Detaylı Açıklamalar

### Doğrusal enterpolasyonun zayıflığı

Doğrusal enterpolasyonda model $Ax + B$'dir ve iki nokta seçilerek $A$ ile $B$ bulunur. Tabloda $x = 0, 1, 2$ için $y = 3, 6, 8$ değerleri ve ek olarak $(5, 17)$ noktası varken, $(1, 6)$ ve $(5, 17)$ seçilirse $A + B = 6$ ve $5A + B = 17$ denklemleri elde edilir (ekrandan, 00:10:00). Bu yöntem algoritmik olarak kolaydır ama veri setinin geri kalanını kullanmaz. Hoca bunu öğrenmeye benzetti: İki örneğe bakarak bir konuyu öğrenmeye çalışmak yetersizdir.

İlk iyileştirme, rastgele farklı nokta çiftleriyle çok sayıda doğru kurup katsayıların ortalamasını almaktır. İkinci iyileştirme, veriyi x eksenine göre sıralayıp parçalara bölmek ve her parçaya ayrı doğru uydurmaktır (parçalı fonksiyon, spline). Daha yüksek dereceden bir enterpolasyon, örneğin 6 noktadan geçen 5. dereceden bir eğri, seçilen noktaların hepsinden geçer ama aradaki yoğun nokta gruplarını kaçırabilir. Buna aşırı uydurma denir ve makine öğrenmesinde sık karşılaşılan bir sorundur.

### Gregory-Newton tekrarı

Eşit aralıklı ve $h = 1$ olan örnekte $x = 0, \dots, 6$ için $f(x) = -4, -2, 14, 62, 160, 326, 578$ verilir. Fark tablosunda $\Delta f_0 = 2$, $\Delta^2 f_0 = 14$, $\Delta^3 f_0 = 18$ bulunur ve üçüncü farklar sabittir (ekrandan, 00:25:00). Buna göre

$$F(x) = -4 + 2x + 14\,\frac{x(x-1)}{2!} + 18\,\frac{x(x-1)(x-2)}{3!} = 3x^3 - 2x^2 + x - 4$$

olur ve $F(4) = 160$ tablodaki değerle aynıdır.

Eşit aralıklı olmayan örnekte $x = -1, 0, 3, 8, 15, 24$ ve $f(x) = 2, 1, 10, 65, 226, 577$ verilir. $z = 0, 1, \dots, 5$ değişkeni eklenir. $x$ değerlerinin fark tablosundan $x = z^2 - 1$ bulunur. $f$ fark tablosu $\Delta f_0 = -1$, $\Delta^2 f_0 = 10$, $\Delta^3 f_0 = 36$, $\Delta^4 f_0 = 24$ verir. Geçici enterpolasyon formülü $f(z) = z^4 - 2z^2 + 2$ olur. $z = \mp\sqrt{x+1}$ yerine konunca $F(x) = x^2 + 1$ elde edilir (ekrandan, 00:30:00).

### Lagrange enterpolasyonu

Lagrange, $x_0, \dots, x_n$ noktalarında bilinen $y_0, \dots, y_n$ değerlerinden, aralıklar eşit olsun olmasın, enterpolasyon polinomu $g(x)$'i kurar. Her $L_i$ bir iç döngü (çarpım), toplam ise dış döngüdür. Bu yüzden yöntem kolay kodlanır. $n = 2$ için yapı şudur: $L_0$'ın payında $(x - x_1)(x - x_2)$, paydasında $(x_0 - x_1)(x_0 - x_2)$ bulunur. $L_1$ ve $L_2$ aynı düzenle yazılır. Her terim ikinci derecedendir, toplamları $Ax^2 + Bx + C$ biçiminde bir polinom verir (ekrandan, 00:50:00).

Örnek 1: $x = 0, 1, 3$ ve $y = -5, 1, 25$ (ekrandan, 00:55:00 ve 01:00:00).

- $L_0(x) = \dfrac{(x-1)(x-3)}{(0-1)(0-3)} = \dfrac{1}{3}(x-1)(x-3)$
- $L_1(x) = \dfrac{(x-0)(x-3)}{(1-0)(1-3)} = -\dfrac{1}{2}(x^2 - 3x)$
- $L_2(x) = \dfrac{(x-0)(x-1)}{(3-0)(3-1)} = \dfrac{1}{6}(x^2 - x)$
- $g(x) = -5L_0 + 1 \cdot L_1 + 25L_2 = 2x^2 + 4x - 5$. Buradan $g(2) = 11$ tahmin edilir.

Örnek 2: $x = 3, 7, 15, 22$ ve $y = 1, -8, -22, -9$, $n = 3$ (ekrandan, 01:05:00). Paydalar $-912$, $480$, $-672$ ve $1995$ çıkar. Sonuçta üçüncü dereceden bir polinom elde edilir. Slayttaki $g(4) \approx -1{,}0297$ ve $g(10) \approx -14{,}9737$ değerleri tablo aralığındaki tahminlerdir. Hoca slayttaki $L_1$ paydası ile $L_2$ payında yanlış yazılmış indisleri derste düzeltti.

### Regresyon ve en küçük kareler

Regresyonda $i$. gözlemdeki fark $d_i = y_i - A - Bx_i$'dir (ekrandan, 02:15:00). Toplam hata $S = \sum (y_i - A - Bx_i)^2$ olarak tanımlanır. $x_i$ ve $y_i$ sabit gözlem değerleri olduğu için $S$'yi yalnız $A$ ve $B$ değiştirir. $\partial S / \partial A = 0$ ve $\partial S / \partial B = 0$ yazılınca normal denklemler çıkar (ekrandan, 02:20:00):

$$\begin{bmatrix} n & \sum x_i \\ \sum x_i & \sum x_i^2 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} \sum y_i \\ \sum x_i y_i \end{bmatrix}$$

Örnek: $x = 0, 2, 4, 6, 8, 10$ ve $y = 1.0, 5.1, 9.0, 13.0, 17.0, 21.0$. Toplamlar $\sum x_i = 30$, $\sum y_i = 66.1$, $\sum x_i^2 = 220$, $\sum x_i y_i = 470.2$ çıkar. Cramer kuralıyla $\Delta = 420$, $\Delta A = 436$, $\Delta B = 838.2$ bulunur. Sonuç $y = 1.03809 + 1.99571x$ olur (ekrandan, 02:25:00).

Parabol için aynı mantıkla üç kısmi türev alınır. Katsayı matrisinde $n, \sum x_i, \sum x_i^2, \sum x_i^3, \sum x_i^4$, sağ tarafta $\sum y_i, \sum x_i y_i, \sum x_i^2 y_i$ yer alır (ekrandan, 02:35:00). Derste çözülen 5 noktalı örnekte toplamlar $\sum x_i = 24$, $\sum x_i^2 = 138$, $\sum x_i^3 = 888$, $\sum y_i = 123$, $\sum x_i y_i = 816$, $\sum x_i^2 y_i = 5700$ idi ve sonuç $y = x^2 - 3$ çıktı. <!-- BELİRSİZ: Bu örneğin tablosu karede görünmüyor. Altyazıda x^4 toplamı "614" diye geçiyor. Toplamlarla tutarlı veri x = 2, 3, 5, 6, 8 olur, buna göre sum x^4 = 6114. -->

### Doğrusallaştırma

$y = ab^x$ modelinde doğal logaritma alınınca $\ln y = \ln a + x \ln b$ olur. $Y = \ln y$, $A = \ln a$, $B = \ln b$ denirse $Y = A + Bx$ doğrusal regresyonla çözülür. Sonra $a = e^A$ ve $b = e^B$ hesaplanır (ekrandan, 02:45:00). $y = ax^b$ modelinde $\ln y = \ln a + b \ln x$ olur. Burada $x$ yerine $\ln x$ kullanılır, $a = e^A$ ve $b = B$ bulunur. Derste $x = 1, 3, 5$ ve $y = 3, 15.588, 33.541$ verisiyle $y \approx 3x^{1.5}$ elde edildi (ekrandan, 02:50:00). Logaritmanın tabanı sonucu değiştirmez. Üstel modelde $e$'den kurtulmak için doğal logaritma kullanmak daha pratiktir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
