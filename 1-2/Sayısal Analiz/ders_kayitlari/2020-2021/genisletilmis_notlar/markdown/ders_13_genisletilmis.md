# Ders 13 Genişletilmiş Notu: Lagrange Enterpolasyonu, Regresyon ve En Küçük Kareler Yöntemi

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Doğrusal Enterpolasyonun Sınırları
- 2. Parçalı Yaklaşım, Spline ve Aşırı Uydurma
- 3. Gregory-Newton Enterpolasyonunun Tekrarı
- 4. Lagrange Enterpolasyonu
- 5. Enterpolasyon Ne İşe Yarar? Soru-Cevaplar
- 6. Regresyona Giriş
- 7. Enterpolasyonun Uygulamaları: Ses ve Görüntü
- 8. Regresyonda Hata ve Hatanın Küçültülmesi
- 9. En Küçük Kareler Yöntemi
- 10. Model Türünü Seçmek
- 11. Doğrusal Olmayan Fonksiyonların Doğrusallaştırılması
- Örnek Sorular

## 1. Doğrusal Enterpolasyonun Sınırları

Ders, önceki derste başlanan enterpolasyon konusunun bir değerlendirmesiyle açıldı. Hoca, birazdan regresyona geçileceğini, bu yüzden enterpolasyonun neyi iyi neyi kötü yaptığını görmek gerektiğini söyledi.

### 1.1 İki nokta ile doğru kurmak

Doğrusal enterpolasyonda model $Ax + B$ biçimindedir ve bulunması gereken iki katsayı $A$ ile $B$'dir. Bunun için veri setinden en az iki nokta seçilir ve bu iki noktadan geçen doğru denklemi kurulur. Bunu illa eğim formülüyle yapmak gerekmez; noktaları modelde yerine koymak da yeterlidir. Ekrandaki tabloda $x = 0, 1, 2$ için $y = 3, 6, 8$ değerleri vardı. Hoca tabloya bir de $(5, 17)$ noktasını ekledi. $(1, 6)$ ve $(5, 17)$ seçilirse

$$A + B = 6, \qquad 5A + B = 17$$

denklemleri elde edilir (ekrandan, 00:10:00). Aynı slaytta eğim üzerinden doğru denklemi de verilmişti:

$$\frac{f(x_2) - f(x_1)}{x_2 - x_1} = \frac{f(x_3) - f(x_1)}{x_3 - x_1}.$$

### 1.2 Sorun ne?

Hoca sınıfa bu yöntemin sorununu sordu. Bir öğrenci, doğrusal olmayan veride hatanın çok büyüyeceğini söyledi. Hoca bunu doğruladı: Veri dağılımı doğrusal değilse hata büyür. Asıl sorun ise şudur: Elimizde 100, 1000 ya da bir milyon örnek olsa bile doğrusal enterpolasyon yalnız iki tanesine bakar, geri kalanını yok sayar. Hoca bunu öğrenmeye benzetti. Amaç bir sistem kurmak, yani veriden öğrenmektir. İki örneğe bakarak bir konuyu öğrenmeye çalışan kişinin hatası yüksek olur.

### 1.3 Algoritmik bir iyileştirme

Hocanın önerdiği ilk çözüm şudur: 1000 noktalık veri setinden birbirinden farklı rastgele nokta çiftleri seçilerek 500 ayrı $Ax + B$ doğrusu üretilir. Bu 500 $A$ değerinin ve 500 $B$ değerinin ortalaması alınarak yeni bir $\bar{A}x + \bar{B}$ modeli kurulur. Bu modelin hatası tek tek doğruların hatasından çok daha az olur (ekrandan, 00:15:00).

Bir modelin hatası şöyle ölçülür: İki nokta seçilip doğru kurulduktan sonra kalan $N - 2$ noktada modelin hesapladığı değer $y_c$ ile gerçek değer $y_a$ karşılaştırılır. Bazı farklar pozitif, bazıları negatif çıkacağı için farkların karesi alınıp toplanır:

$$E = \sum_{i=0}^{N-2} (y_c - y_a)^2.$$

Seçilen iki nokta toplama katılsa da sorun olmaz, çünkü o noktalarda hata zaten sıfırdır. Bu toplam her zaman pozitiftir ve ne kadar küçükse model o kadar iyidir.

**Soru:** Hatayı azaltmak için başka ne yapılabilir? (Bir öğrenci üstel ya da logaritmik fonksiyon kullanmayı, bir başkası Taylor serisi fikrinden yola çıkarak parçalara bölmeyi önerdi.) **Cevap:** Hoca hâlâ doğrusal kalmak istediğini söyledi ve parçalara bölme fikrini geliştirdi (bkz. Bölüm 2).

## 2. Parçalı Yaklaşım, Spline ve Aşırı Uydurma

### 2.1 Parçalı fonksiyon

Veri x eksenine göre sıralanırsa noktaların genel olarak tek bir doğru üzerinde durmadığı görülür. Bunun yerine veri parçalara bölünür ve her parçaya ayrı bir doğru uydurulur. Parçalar iki türlü oluşturulabilir:

- Parametrik: her parça eşit sayıda nokta içerir (üçer, üçer, üçer).
- Adaptif: parça büyüklüğü verinin dağılımına göre değişir (bir yerde 3 nokta, başka yerde 1, başka yerde 5).

Sonuç parçalı bir fonksiyondur. Sayısal integralde aralığı daha çok parçaya bölmek hatayı nasıl azaltıyorsa burada da parça sayısı arttıkça hata azalır.

### 2.2 Spline

Literatürde doğrusal ve eğrisel (özellikle kuadratik ve kübik) enterpolasyondan türetilen birçok değişiklik vardır. Bunlardan biri spline (şerit) yöntemidir: Veri belli parçalara ayrılır. Parçalar doğrusal, uyarlamalı ya da üstel büyüyen (1, 2, 4, 8 gibi) olabilir. Spline yöntemleri sinyal işlemede de kullanılır. Hepsinin amacı modele daha fazla noktayı katmaktır. Veri seti boşuna toplanmamıştır; yalnız iki nokta yetseydi iki nokta toplanırdı. Regresyonda ise bir adım daha ileri gidilip bütün noktalar modele katılacaktır.

### 2.3 Aşırı uydurma (overfitting)

Enterpolasyonda kurulan fonksiyon seçilen noktaların hepsinden geçmek zorundadır. Örneğin $ax^7 + bx^6 + \dots$ gibi 7. dereceden bir model için 8 nokta seçilir ve eğri bu 8 noktanın hepsinden geçer. Hoca bir çizimle şunu gösterdi: 1000 noktadan 6'sı seçilip 5. dereceden bir eğri kurulursa kalan 994 nokta arasında eğrinin hiç yakalamadığı yoğun bölgeler olabilir. Eğri seçilen noktaları "ezberler" ama gerçek eğilimi kaçırır. Buna aşırı uydurma (overfitting) ya da ezberleme denir. Özellikle makine öğrenmesinde ve yapay zekâda sık karşılaşılan bir sorundur.

Eğrisel enterpolasyon ikinci dereceden olduğu için 3 nokta ister. $n$. dereceden enterpolasyon $n + 1$ nokta ister. Bu noktalar daha büyük bir veri setinin alt kümesidir.

## 3. Gregory-Newton Enterpolasyonunun Tekrarı

Hoca önceki dersin konusunu hızlıca tekrar etti.

### 3.1 Formül

Gregory-Newton ileri fark enterpolasyonu şöyle verilir (ekrandan, 00:20:00):

$$F(x) = f_0 + \sum_{i=1}^{n} \binom{k}{i} \Delta^i f_0 = f_0 + \binom{k}{1}\Delta f_0 + \binom{k}{2}\Delta^2 f_0 + \dots + \binom{k}{n}\Delta^n f_0$$

$$k = \frac{x - x_0}{h}, \qquad \binom{k}{i} = \frac{k(k-1)(k-2)\cdots(k-i+1)}{i!}.$$

Açık yazımda $\Delta f_0$ terimi birinci farktan, $\frac{k(k-1)}{2!}\Delta^2 f_0$ terimi ikinci farktan gelir ve böyle devam eder. Adım $h = 1$ ise $k = x - x_0$ olur. $x_0 = 0$ da alınırsa formül daha da sadeleşir. Hoca sınavda bir soru gelirse bu genel formülden yola çıkmanın daha güvenli olduğunu söyledi.

### 3.2 Fark tablosu ne zaman biter?

Bir öğrenci daha önce fark tablosunun hangi sütunda sabitlendiğini sormuştu. Hoca bunu türevle açıkladı: $x^4$'ün türevi alınırsa $4x^3$, sonra $x^2$'li, sonra $x$'li, sonra sabit bir terim gelir ve beşinci türev sıfırdır. Fark tablosu da sayısal türev almaya benzer. Türevin tanımı $\frac{f(x+h) - f(x)}{h}$'dir; adım 1 olduğunda bu yalnız $f(x+1) - f(x)$ farkına dönüşür. Bir sütundaki değerlerin hepsi eşitlendiğinde bir sonraki sütun sıfır olur ve tablo orada durur.

### 3.3 Örnek: $h = 1$

$x = 0, 1, \dots, 6$ ve $f(x) = -4, -2, 14, 62, 160, 326, 578$ verilmiş, $x_0 = 0$, $h = 1$ (ekrandan, 00:25:00). Fark tablosu:

| $x$ | $f(x)$ | $\Delta f$ | $\Delta^2 f$ | $\Delta^3 f$ |
|---|---|---|---|---|
| 0 | -4 | 2 | 14 | 18 |
| 1 | -2 | 16 | 32 | 18 |
| 2 | 14 | 48 | 50 | 18 |
| 3 | 62 | 98 | 68 | 18 |
| 4 | 160 | 166 | 86 | |
| 5 | 326 | 252 | | |
| 6 | 578 | | | |

Tablonun ilk satırındaki değerler formüle konur:

$$F(x) = -4 + 2x + 14\,\frac{x(x-1)}{2!} + 18\,\frac{x(x-1)(x-2)}{3!}.$$

Açılırsa $F(x) = 3x^3 - 2x^2 + x - 4$ olur (ara adım eklendi). Hoca $x = 4$'ü yerine koyup $160$ bulduğunu ve bunun tablodaki değerle aynı olduğunu gösterdi.

### 3.4 Örnek: $h = 2$

Sonraki örnekte $x$ değerleri ikişer ikişer artıyordu. $h \ne 1$ olduğu için formüldeki paydalarda $h$, $h^2$, $h^3$ kuvvetleri yer alır. $x_0 = 2$, $f_0 = 10$, $\Delta f_0 = 40$, $\Delta^2 f_0 = 32$ ile

$$F(x) = 10 + \frac{x - 2}{2}\cdot 40 + \frac{(x-2)(x-4)}{2!\cdot 2^2}\cdot 32 = 4x^2 - 4x + 2$$

bulunur ve $F(8) = 226$ olur. <!-- BELİRSİZ: Bu örneğin tablosu karede görünmüyor; değerler altyazıdan alındı ve python ile tutarlı olduğu doğrulandı. -->

### 3.5 Örnek: değişken dönüşümü

Adım sabit değilse, örneğin $x$ değerleri 1, 3, 5, 7, 9 artıyorsa, $h$ sabitlenmek üzere yeni bir değişken eklenir. Bu örnekte (ekrandan, 00:30:00):

| $z$ | $x$ | $f(x)$ |
|---|---|---|
| 0 | -1 | 2 |
| 1 | 0 | 1 |
| 2 | 3 | 10 |
| 3 | 8 | 65 |
| 4 | 15 | 226 |
| 5 | 24 | 577 |

İlk adım $x$ sütununun kendisi için fark tablosu kurmaktır, $f(x)$ için değil. $\Delta x = 1, 3, 5, 7, 9$ ve $\Delta^2 x = 2$ sabit olduğu için $x$, $z$'nin ikinci dereceden fonksiyonudur:

$$x = x_0 + z\,\Delta x_0 + \frac{z(z-1)}{2}\Delta^2 x_0 = -1 + z + z(z-1) = z^2 - 1 \;\Rightarrow\; z = \mp\sqrt{x + 1}.$$

İkinci adım $f$ için fark tablosudur: $\Delta f_0 = -1$, $\Delta^2 f_0 = 10$, $\Delta^3 f_0 = 36$, $\Delta^4 f_0 = 24$ (dördüncü farklar sabit). Artık $z$ birer birer arttığı için $h = 1$ formülü kullanılır:

$$f(z) = 2 - z + 10\,\frac{z(z-1)}{2} + 36\,\frac{z(z-1)(z-2)}{6} + 24\,\frac{z(z-1)(z-2)(z-3)}{24} = z^4 - 2z^2 + 2.$$

Bu, ara (geçici) enterpolasyon formülüdür. Son adımda $z$ yerine $\mp\sqrt{x+1}$ konur:

$$F(x) = (\mp\sqrt{x+1})^4 - 2(\mp\sqrt{x+1})^2 + 2 = (x+1)^2 - 2(x+1) + 2 = x^2 + 1.$$

> **Hocanın vurgusu:** Sınavda size doğrudan düzgün aralıklı bir tablo verilmeyebilir. Gregory-Newton ile çözün denir ve $x$ bir yerde 2, bir yerde 5 artıyorsa aklınıza gelmesi gereken şey değişken dönüşümüdür. Lagrange sorulursa değişken dönüşümüne gerek yoktur.

Hoca bir de $x$ değerleri ikişer ikişer artan bir örneğe baktı. Burada $h$ sabit olduğu için değişken dönüşümü zorunlu değildir, ama $z = \frac{x - 2}{2}$ dönüşümüyle de çözülebilir. Fark tablosu birinci adımda sabitleniyordu ve $f(z)$ önce $z$'ye bağlı bulundu, sonra $z$ yerine $x$ ifadesi konuldu. Hoca aynı sonucun $h = 2$ formülüyle doğrudan da bulunabileceğini, iki yolun birbirini doğrulamak için kullanılabileceğini söyledi. <!-- BELİRSİZ: Bu örneğin tablosu ve sonucu karede görünmüyor, altyazıda katsayılar net değil. -->

Hoca sınav sorularının genellikle çıplak bir veri tablosu olarak değil, arkasında bir hikâye olan bir problem olarak geleceğini ve bu hikâyeyi anlamlandırmak gerekeceğini ekledi.

## 4. Lagrange Enterpolasyonu

### 4.1 Tanım

Hoca, Gregory-Newton gibi fark tablosuna dayanan yöntemlerin yüksek dereceden farklar sayesinde verinin daha büyük bir kısmını dolaylı olarak kullandığını, bu yüzden doğrusal ya da kuadratik enterpolasyondan daha başarılı olduğunu söyledi. Veri doğrusal ise bu yöntemlerden zaten doğrusal bir sonuç çıkar.

Lagrange enterpolasyonu da benzer bir yöntemdir ama aralıklara bakmaz (ekrandan, 00:35:00): $f(x)$ fonksiyonunun $x_0, x_1, \dots, x_n$ ayrık noktalarındaki $y_0, y_1, \dots, y_n$ değerleri biliniyorsa, bu noktaların aralıkları eşit olsun ya da olmasın, enterpolasyon fonksiyonu

$$g(x) = \sum_{i=0}^{n} L_i(x)\, y_i$$

şeklindedir. Burada $n$ polinomun derecesidir. Katsayılar (ekrandan, 00:40:00):

$$L_i(x) = \prod_{\substack{j=0 \\ j \ne i}}^{n} \frac{x - x_j}{x_i - x_j}.$$

$j = i$ olsaydı payda $x_i - x_i = 0$ olurdu. Sıfır paydalı bir terim tanımsızdır ve çarpımın tamamını tanımsız yapar. Bu yüzden çarpımda $j \ne i$ şartı vardır. Lagrange'dan $n = 1$ için doğrusal, $n = 2$ için kuadratik enterpolasyon formülü elde edilir. Hoca bunun ispatına girmedi.

### 4.2 Formülü algoritma gibi okumak

Hoca, $L_i$'yi $g(x)$'te yerine yazarak tek bir formül kurdu (ekrandan, 00:40:00):

$$g(x) = \sum_{i=0}^{n} \left\{ \prod_{\substack{j=0 \\ j \ne i}}^{n} \frac{x - x_j}{x_i - x_j} \right\} y_i.$$

Çarpım bir iç döngü, toplam bir dış döngüdür. İç döngü $j = i$ durumunu bir `if` ile atlar. Dış döngü her turda iç döngünün sonucunu $y_i$ ile çarpıp toplama ekler.

$n = 1$ için (ekrandan, 00:50:00):

- $i = 0$: $j = 0$ atlanır, $j = 1$ için $\dfrac{x - x_1}{x_0 - x_1}$ hesaplanır ve $y_0$ ile çarpılır.
- $i = 1$: $j = 0$ için $\dfrac{x - x_0}{x_1 - x_0}$ hesaplanır, $j = 1$ atlanır ve sonuç $y_1$ ile çarpılır.
- İki terim toplanır.

$n = 2$ için:

- $i = 0$: $\dfrac{(x - x_1)(x - x_2)}{(x_0 - x_1)(x_0 - x_2)}\, y_0$
- $i = 1$: $\dfrac{(x - x_0)(x - x_2)}{(x_1 - x_0)(x_1 - x_2)}\, y_1$
- $i = 2$: $\dfrac{(x - x_0)(x - x_1)}{(x_2 - x_0)(x_2 - x_1)}\, y_2$

Hoca buradaki düzeni gösterdi: $y_i$ ile çarpılan terimde payda hiçbir zaman $x - x_i$ bulunmaz; paydada ise her zaman $x_i$'den diğer bütün $x_j$'ler çıkarılır. Bu düzen görülünce formüle bakmadan yazılabilir. Her terimde iki birinci dereceden çarpan olduğu için her biri $x^2$'li bir ifade verir. Toplandıklarında $Ax^2 + Bx + C$ biçiminde ikinci dereceden bir polinom çıkar.

**Soru:** Çarpımlarda hep $x^2$'li terim çıktı; $x$'li terim nereden geliyor? **Cevap:** Örneğin $(x - 3)(x - 6)$ çarpılırsa $x^2 - 9x + 18$ çıkar. Hoca yalnız derecenin nereden geldiğini göstermek için $x^2$'lere odaklanmıştı; açılımda birinci dereceden ve sabit terimler de gelir.

### 4.3 Örnek: üç nokta

Verilen tablo (ekrandan, 00:55:00 ve 01:00:00):

| $i$ | $x_i$ | $y_i$ |
|---|---|---|
| 0 | 0 | -5 |
| 1 | 1 | 1 |
| 2 | 3 | 25 |

Üç nokta olduğu için $n = 2$:

$$L_0(x) = \frac{(x - 1)(x - 3)}{(0 - 1)(0 - 3)} = \frac{1}{3}(x - 1)(x - 3)$$

$$L_1(x) = \frac{(x - 0)(x - 3)}{(1 - 0)(1 - 3)} = -\frac{1}{2}(x^2 - 3x)$$

$$L_2(x) = \frac{(x - 0)(x - 1)}{(3 - 0)(3 - 1)} = \frac{1}{6}(x^2 - x)$$

$$g(x) = -5\,L_0(x) + 1\cdot L_1(x) + 25\,L_2(x) = 2x^2 + 4x - 5.$$

Hoca polinom toplamasını slayttaki sonuçtan okudu. Elde edilen denklemle tabloda olmayan değerler tahmin edilir: $g(2) = 8 + 8 - 5 = 11$.

> **Ders sonrası not:** Hoca $g(1) = 1$ değerini de tabloda olmayan bir değerin sorgulanması gibi gösterdi. Oysa $x = 1$ tabloda vardır ve enterpolasyon polinomu tablo noktalarından geçtiği için $g(1) = y_1 = 1$ olması zorunludur. Gerçek tahmin örneği $g(2) = 11$'dir.

**Soru:** $x_{i+1}$'in $x_i$'den büyük olması gerekir mi? **Cevap:** Veriler genellikle $x$'e göre artan sırada verilir ama Lagrange için bu gerekmez. Satırların yeri değiştirilse de her $L_i$'de aynı çarpanlar yer alır, bu yüzden aynı polinom bulunur. Hoca bunu denemeyi önerdi.

### 4.4 Örnek: dört nokta

Verilen tablo (ekrandan, 01:05:00):

| $i$ | $x_i$ | $y_i$ |
|---|---|---|
| 0 | 3 | 1 |
| 1 | 7 | -8 |
| 2 | 15 | -22 |
| 3 | 22 | -9 |

Aralıklar eşit değildir (4, 8, 7) ama Lagrange buna bakmaz. $n = 3$ olduğu için $L_0, L_1, L_2, L_3$ bulunur:

$$L_0(x) = \frac{(x - 7)(x - 15)(x - 22)}{(3 - 7)(3 - 15)(3 - 22)} = -\frac{1}{912}(x - 7)(x - 15)(x - 22)$$

$$L_1(x) = \frac{(x - 3)(x - 15)(x - 22)}{(7 - 3)(7 - 15)(7 - 22)} = \frac{1}{480}(x - 3)(x - 15)(x - 22)$$

$$L_2(x) = \frac{(x - 3)(x - 7)(x - 22)}{(15 - 3)(15 - 7)(15 - 22)} = -\frac{1}{672}(x - 3)(x - 7)(x - 22)$$

$$L_3(x) = \frac{(x - 3)(x - 7)(x - 15)}{(22 - 3)(22 - 7)(22 - 15)} = \frac{1}{1995}(x - 3)(x - 7)(x - 15)$$

$$g(x) = 1\cdot L_0(x) - 8\,L_1(x) - 22\,L_2(x) - 9\,L_3(x).$$

Hoca slayttaki iki yazım hatasını düzeltti: $L_1$'in paydası $(x_1 - x_0)(x_1 - x_2)(x_1 - x_3)$, $L_2$'nin payı ise $(x - x_0)(x - x_1)(x - x_3)$ olmalıdır. Bir öğrenci $L_0$'da üstü çizili $\frac{x - x_0}{x_0 - x_0}$ teriminin neden yazıldığını sordu. Hoca bu terimin zaten yazılmaması gerektiğini, slaytta yalnız neden atıldığını göstermek için yer aldığını açıkladı.

Her $L_i$ üç birinci dereceden çarpandan oluştuğu için $x^3$'lü terimler verir; toplamda üçüncü dereceden bir polinom çıkar. Slaytta $g(4) = -1.0296854$ ve $g(10) = -14.973684$ hesaplanmıştı. Bu değerler $x = 3$ ile $x = 22$ arasında, tabloda olmayan noktalarda yapılan tahminlerdir. Gerçek değerler bilinseydi hata hesabı yapılabilirdi.

> **Ders sonrası not:** Polinom python ile yeniden hesaplandığında $g(4) \approx -1.029699$ ve $g(10) \approx -14.973684$ çıktı. Slayttaki $g(4)$ değerinin son basamaklarındaki fark büyük olasılıkla yuvarlamadan kaynaklanıyor.

## 5. Enterpolasyon Ne İşe Yarar? Soru-Cevaplar

**Soru:** Lagrange için nasıl bir problem sorulabilir? **Cevap:** Hoca iki örnek verdi. Birincisi bir elektrik devresidir: Değeri bilinmeyen bir direnç içeren devreye farklı giriş gerilimleri verilip çıkış gerilimleri ölçülür. Elimizde yalnız gözlemler vardır ve devrenin karakteristiği, ölçülmemiş girişlerdeki çıkışı tahmin etmek için enterpolasyonla bulunur.

İkinci örnek bir algoritmanın çalışma süresidir. Veri boyutu $n = 10$ iken 100, $n = 20$ iken 800 işlem gözlenmiş olsun. Boyut 2 katına çıkınca süre 8 katına çıktığı için $n^3$'lü bir ilişki akla gelir. Kod elde olsaydı algoritma analiziyle işlem sayısı sayılırdı. Kod yoksa gözlemlerden, örneğin Lagrange ile üçüncü dereceden bir polinom uydurulur ve $n = 30$ için süre tahmin edilir. Bu tahminin bir hatası olabilir.

Hoca "inter" kelimesinin "araya koymak" anlamına geldiğini hatırlattı: 10 ile 40 arasındaki 30 için yapılan tahmin enterpolasyondur. Veri aralığının dışında, örneğin 50 ya da 5 için yapılan tahmin ise ekstrapolasyondur. Ekstrapolasyon için ayrı yöntemler vardır ve bu dersin kapsamında değildir.

Polinomun genel biçimi

$$P(x) = a_0 x^n + a_1 x^{n-1} + a_2 x^{n-2} + \dots + a_n x^0$$

şeklindedir. $n + 1$ nokta varsa en fazla $n$. dereceden polinom kurulabilir; örneğin 10 noktadan en fazla 9. dereceden polinom elde edilir.

**Soru:** Bu polinom Lagrange olmadan bulunamaz mı? **Cevap:** Bulunur ama iş uzar. Her nokta polinomda yerine konarak (örneğin $100 = a_0 \cdot 10^n + a_1 \cdot 10^{n-1} + \dots$) her nokta için bir denklem yazılır. 10 nokta için 10 bilinmeyenli bir doğrusal denklem sistemi çıkar ve daha önce görülen yöntemlerle çözülür. Lagrange aynı polinomu daha kısa yoldan verir.

**Soru:** Bir öğrenci sonucu $x^2 \cdot 1 + x^2 \cdot 2 + x^2 \cdot 4$ gibi hep $x^2$'li terimlerden oluşan bir ifade olarak düşünmüştü. **Cevap:** Bir polinomda $x^2$'li terim tek olur; birden fazla $x^2$'li terim toplanıp tek terime iner (örneğin $3x^2$). Sonuç $x^2 + 5x + 4$ gibi bir biçimde çıkar. Bütün terimler $x^2$'li çıkıyorsa diğer terimlerin katsayıları sıfır demektir. Hoca bunun için bir alıştırma verdi (bkz. Örnek Sorular).

> **Hocanın vurgusu:** Lagrange ve ardından Gregory-Newton hem quizde hem sınavda çıkar. Elinizi alıştırırsanız Lagrange kolaydır.

Bir öğrencinin sabit karmaşıklıklı algoritma sorusu üzerine hoca, $O(1)$ karmaşıklığın girdi boyutu ne olursa olsun sabit sayıda işlem anlamına geldiğini söyledi. Örnek olarak kart numarası kontrolünde kullanılan algoritmayı (16 haneli sabit uzunluk) ve kimlik numarasının son hanelerini hesaplayan algoritmayı gösterdi: İkisinde de işlem sayısı sabittir.

## 6. Regresyona Giriş

### 6.1 Enterpolasyondan regresyona

Enterpolasyonda belli noktalar dikkate alındığı için aşırı uydurma söz konusudur. Regresyon ise bütün noktaları dikkate alır ve doğrusal, kuadratik, üstel, kübik gibi modeller sunar. İstatistikte çok kullanılan bir yaklaşımdır. Bütün noktalardan geçen bir denklem bulmak her veri setinde mümkün değildir. Regresyon, noktaların eğilimini görüp onları en iyi temsil eden, bazılarının üzerinden, çoğunun yakınından geçen bir denklem bulur.

Slayttaki maddeler (ekrandan, 01:25:00):

- Enterpolasyon, ayrık noktalarda değerleri bilinen bir fonksiyonun, bu noktalardan geçen bir polinom veya başka bir fonksiyon ile yaklaşık olarak hesaplanabilme işlemidir.
- Enterpolasyon işlemi sırasında polinomlar için alınan nokta sayısı, kullanılan polinomun üssünden bir fazla olmalıdır.
- Çok sayıda değerin bilindiği bazı problemlerde ise bu değerlerin tümünün kullanılması iyi bir çözüm için gereklidir.

Hoca bunu sayılarla açıkladı: 1000 noktadan $n + 1$ tanesini seçmek şansa bağlıdır. 30. dereceden bir polinom için 1000'in 30'lu kombinasyonlarından en iyisini aramak gerekir. Bu en iyi seçimi bulma olasılığı çok düşüktür. Regresyon ise $N$ noktanın $N$'sini de kullanır.

Ayrıca enterpolasyon fonksiyonu yalnız verilen aralıkta iyi çalışır. Aralığın öncesinde ya da sonrasında tahmin yapmakta hata çok artar. Regresyon aralık dışındaki noktalarda daha iyi sonuç verir. Hocanın örneği hava tahminidir: Yalnız önceki günlerin sıcaklığına bakılarak yarının sıcaklığı tahmin edilecekse ve son 5 yılın $5 \times 365$ günlük verisi varsa, bu verinin tamamından kurulan bir model daha iyidir. Yarının sıcaklığı aralığın dışında olduğu için bu iş enterpolasyon değil ekstrapolasyondur.

### 6.2 Eğitim ve test

Bir regresyon modelinin gücünü (robustluğunu) kanıtlamak için verinin tamamı modele verilmez. Örneğin 1000 verinin 900'ü ile model kurulur (train), kalan 100'ü ile test edilir. Test verisinin gerçek $y$ değerleri bilindiği için modelin hatası ölçülür. Hata belli bir $\epsilon$ değerinin altındaysa model testi geçmiş sayılır.

**Soru:** Regresyon her zaman enterpolasyondan daha mı iyidir? Bilimsel bir formül çıkarılacaksa enterpolasyon daha iyi değil midir? **Cevap:** İkisi de bir denklem üretir ve ikisinde de hata vardır. Doğrusal enterpolasyon ile doğrusal regresyon karşılaştırılırsa, regresyonda toplam hata (örneğin $y$'nin hesaplanan ve gerçek değerleri arasındaki mutlak hata) daha azdır, çünkü enterpolasyon 1000 noktadan yalnız 2'sini, regresyon 1000'inin hepsini kullanır. Ama regresyonun herhangi bir modeli ile spline enterpolasyonları karşılaştırılırsa enterpolasyonun öne geçtiği durumlar da vardır.

Hoca bunu bir çizimle gösterdi: Bütün noktalardan geçen enterpolasyon eğrisinin bu noktalardaki hatası sıfırdır; aynı noktalara uydurulan regresyon doğrusunun hatası ise büyük görünür. Ama bu henüz yeni verilerle test edilmemiştir. Yeni bir örnek geldiğinde enterpolasyon eğrisinin o noktadaki değeri bulamadığı görülebilir.

Hoca seçim yapmak zorunda kalsa regresyonu tercih edeceğini, çünkü verinin hepsini göz önüne aldığını söyledi. Ama veri düzgün dağılıyorsa (düzgün artış ya da azalış), daha hızlı bir işlem ya da daha basit bir model gerekiyorsa enterpolasyon da uygundur, çünkü regresyonda maliyetli işlemler vardır. Burada bir ödünleşim (trade-off) vardır; hangisi işe yarıyorsa o seçilir.

## 7. Enterpolasyonun Uygulamaları: Ses ve Görüntü

### 7.1 Ses örnekleme

Enterpolasyon ara değer üretmek için kullanılır. Hoca bir müzik kaydı örneği açtı. Ses sinyali bir örnekleme frekansıyla kaydedilir: Bir saniyede orijinal sinyalden kaç örnek alındığını gösterir. CD kalitesinde saniyede 44.100 örnek alınır; bir saniyelik ses 44.100 sayılık bir dizidir, 10 saniyelik ses $44.100 \times 10$ sayıdır.

Kaydı yeniden yapma imkânı yoksa ses sayısal işaret işleme yöntemleriyle iyileştirilir; eski filmlerin restorasyonu da buna benzer. Yöntemlerden biri örnek sayısını artırmaktır. Örneğin 44.100 örnek 88.200'e çıkarılacaksa ardışık her iki örneğin arasına yeni bir örnek konur: 0. örnek yerinde kalır, eski 1. örnek 2. sıraya geçer ve aradaki yeni değerin ne olacağı bulunmalıdır.

**Soru:** Aradaki yeni örnek ne olabilir? **Cevap:** Bir öğrenci iki komşunun ortalamasını önerdi. Hoca ortalamanın bir çözüm olduğunu ama gürültüye duyarlı olduğunu söyledi: İki komşudan biri gürültülüyse gürültü yeni örneğe de geçer. Bunun yerine çevredeki $n$ örnekten bir polinom kurulur ve yeni değer bu polinomdan hesaplanırsa gürültünün etkisi azalır ve daha kaliteli bir sonuç elde edilir.

### 7.2 Görüntü büyütme

Aynı fikir görüntü işlemede de vardır. 300×300'lük bir resim 600×600'e büyütülecekse eskiden yan yana duran iki pikselin arasına yeni bir piksel eklemek gerekir. İki pikselin ortalaması alınabilir ama yine gürültü yeni piksele geçer ve resim bulanıklaşabilir. Hoca basit bir resim düzenleyicide bir resmi büyüttü; sonuçta bozulmalar görüldü. Bu, büyütmenin iyi bir algoritmayla yapılmadığını gösterir.

MATLAB'ın görüntü yeniden boyutlandırma fonksiyonu enterpolasyon yöntemini parametre olarak alır. En yakın komşu (nearest) yöntemi iki nokta arasında en yakın değeri kullanır. Doğrusal (bilinear) yöntem doğrusal bir yaklaşımla değer üretir. Kübik (bicubic) yöntem ise tek bir komşuya değil, pikselin çevresindeki bir kutuya bakarak yeni değerleri doldurur.

### 7.3 Kübik spline

Kübik spline enterpolasyonu üçüncü dereceden polinomlar bulan bir yöntemdir. Sinyali, sayısal integraldeki gibi parça parça böler ve her parçaya ayrı bir kübik polinom uydurur. Hoca daha önce paylaştığı bir kaynakta kübik spline, Lagrange ve Newton yöntemlerinin birlikte gösterildiğini belirtti. Derste görülmeyen tek yöntem kübik spline'dır.

**Soru:** Bu derste öğrendiğimiz yöntemler eski yöntemler değil mi? **Cevap:** Bunlar en temel yöntemlerdir ve hâlâ kullanılır. Doğrusal regresyon yapay zekâda kullanılan bir algoritmadır. Elbette geliştirilmiş biçimleri de vardır; dersin başındaki 500 doğrunun ortalamasını alma fikri bir iyileştirme örneğidir. Karınca kolonisi, parçacık sürü optimizasyonu gibi doğadan esinlenen optimizasyon algoritmalarının arka planında da bu sayısal yaklaşımlar yatar. Bu alanda yalnız sayısal yöntemler üzerine çalışan lisansüstü programlar vardır. Gelecek tahmini gerektiği için iktisat ve işletme alanlarında da çok kullanılır.

**Soru:** İş dünyasında bu temel bilgiler kullanılıyor mu? **Cevap:** Hazır araçlar (WEKA, RapidMiner) ya da hazır kütüphanelerle yapılan işlerde ayrıntıya pek girilmez. Ama varsayılan enterpolasyon yöntemini, kübik mi kuadratik mi spline mı olduğunu bilmeden kullanmak kötü sonuç verebilir. Başarıyı bir adım ileri taşımak için yöntemin iç yapısını ve parametrelerini bilmek gerekir. Hoca, yalnız enterpolasyon yöntemini değiştirmenin bile bir görüntü işleme probleminde daha iyi sonuç verdiği bir örnekten söz etti.

**Soru:** Yapay zekâ yeni bir teknoloji gibi görünüyor ama temelleri eski değil mi? **Cevap:** Evet. Yeni çalışmalar eski fikirlerin üzerine kurulur. 1940'larda yapay nöron (perceptron) ile bir ayırıcı doğru bulunuyordu; tek katmanlı perceptron aslında doğrusal regresyonla aynı işi yapar. Bu yaklaşım Gauss-Seidel'e benzer: Bir başlangıç noktasından başlanır, değerler iteratif olarak güncellenir ve model belli bir noktaya oturur. Sonra çok katmanlı ağlar, destek vektör makineleri ve derin öğrenme geldi. Derin öğrenmede kullanılan dropout mekanizmasında her eğitim iterasyonunda bazı işlem elemanları kapatılır. Bu, insan beyninde öğrenme sırasında bütün nöronların aynı anda aktif olmamasından esinlenmiştir ve başarıyı artırmıştır.

## 8. Regresyonda Hata ve Hatanın Küçültülmesi

Regresyonda elimizde gerçek $y_i$ değerleri ve modelin hesapladığı $f(x_i)$ değerleri vardır. Aralarındaki farklar $\epsilon_i$ hatalarıdır. Hoca OneNote'ta noktalar üzerinden bir doğru çizdi; bazı noktalar doğrunun üstünde, bazıları altında, bazıları tam üzerindeydi. Her noktanın doğruya olan dikey uzaklığını $\epsilon_1, \epsilon_2, \dots, \epsilon_7$ diye adlandırdı (ekrandan, 01:50:00). Toplam hata

$$\epsilon = \sum_{i=0}^{n} |\epsilon_i|$$

olarak yazılır. Hatalar birbirini götürmesin diye mutlak değer ya da kare alınır. Modelin amacı, doğrusal, kuadratik ya da kübik olsun, bu toplam hatayı en küçük yapmaktır.

> **Ders sonrası not:** Hoca bir yerde "toplam hatayı maksimize etmek istiyorum" dedi; hemen ardından anlattığı gibi doğrusu hatayı minimize etmektir.

Doğrusal model $f(x) = ax + b$ için hata $\sum (y_i - (ax_i + b))$ ifadesine bağlıdır. $x_i$ ve $y_i$ gözlemlerdir, değiştirilemez. Değiştirilebilen tek şey $a$ ve $b$'dir.

**Soru:** Hatayı ne oluşturuyor? **Cevap:** Bir öğrencinin cevabıyla: $a$ ve $b$. O halde $a$ ve $b$ öyle seçilmelidir ki hata en küçük olsun. Bunun için hatanın $a$'ya göre ve $b$'ye göre kısmi türevleri ayrı ayrı sıfıra eşitlenir ve buradan $a$ ile $b$ bulunur. Kuadratik bir model ($ax^2 + bx + c$) için aynı iş $a$, $b$ ve $c$'ye göre yapılır. Sıfır hata gerekmez, en küçük hata aranır; çünkü veri çok farklı dağılmış olabilir ya da yanlış bir model seçilmiş olabilir.

Hoca ayrıca $ax + b$ modelinden, iki tarafın logaritması alınarak üstel ve logaritmik modellerin de türetilebileceğini, bunun dersin sonunda gösterileceğini söyledi.

## 9. En Küçük Kareler Yöntemi

### 9.1 Neden formül?

Slayttaki giriş (ekrandan, 02:10:00): Fiziksel olayların çoğunda iki veya daha fazla birbirine bağlı değişken bulunur. Bir olayın deneysel sonucunun analitik olarak incelenmesi olayın formüle bağlanması ile mümkündür. Yani deney ve gözlem yapılır, sonra bunlardan bir formül üretilir ve gelecekteki değerler bu formülle tahmin edilir.

Hoca bunu algoritma analizindeki bilimsel yöntemle örnekledi. Bilimsel yöntemde önce gözlem yapılır, sonra hipotez kurulur, hipotezle tahmin yapılır; tahminler tutmazsa hipotez yeniden kurulur. 3-sum probleminin kaba kuvvet çözümü için farklı $n$ değerlerinde süre ölçülmüş: $n$ iki katına çıkınca süre yaklaşık 8 katına çıkıyor. Ölçümler çizildiğinde kübik bir eğri görülür. İki tarafın logaritması alınınca bir doğru elde edilir ve buradan yaklaşık $n^{2.9}$, yani yaklaşık $n^3$ bulunur. Kodun analizi de aynı sonucu verir: iç içe üç döngü $n \cdot n \cdot n$ işlem yapar. Böylece kod okunmadan, yalnız deney ve gözlemle algoritmanın karmaşıklığı için bir fonksiyon kurulmuş olur. <!-- BELİRSİZ: Altyazıda ölçüm değerleri 1K için 70, 2K için 528, 4K için 4039 diye geçiyor; birim ve değerler karede doğrulanamadı. -->

> **Ders sonrası not:** Hoca bir yerde "bir şey 2 katına çıkınca çıktısı 3 katına çıkıyor" dedi. Kübik ilişkide girdi 2 katına çıkınca çıktı $2^3 = 8$ katına çıkar; hocanın da hemen önce söylediği budur.

### 9.2 Doğru uydurma

Zamana göre değişen bir olayda değişik aralıklarla ölçülen $n$ adet $f(x)$ değeri olsun. Gözlenen olayın doğrusal bir değişim göstermesi bekleniyorsa beklenen doğru denklemi $y = A + BX$ olarak yazılabilir. Gözlemdeki $x_G$ değerinden hesaplanan $A + Bx_G$ ile gözlemle elde edilen $y_G$ arasındaki $y_G - (A + Bx_G)$ farkı minimum olacak şekilde bir doğru denklemi aranır. $i$. gözlemdeki fark (ekrandan, 02:15:00):

$$d_i = y_i - A - Bx_i.$$

Hoca, $x$'in kendisinin de zamana bağlı olabileceğini ekledi: Örneğin sıcaklık zamanla değişir ve sıcaklık da başka bir sistemin çalışmasını etkiler. Regresyonla böyle bir ilişki için de fonksiyon kurulup geleceğe yönelik tahmin yapılabilir.

Hataların bir kısmı negatif, bir kısmı pozitif olacağı için mutlak değer ya da kare alınır. Kare alınmasının nedeni bir sonraki adımdaki türev işlemini kolaylaştırmaktır; mutlak değer fonksiyonunun türevini almak daha zordur. Toplam hata

$$S = \sum_{i=1}^{n} (y_i - A - Bx_i)^2.$$

### 9.3 Normal denklemlerin türetilmesi

$S$'nin $A$'ya ve $B$'ye göre kısmi türevleri sıfıra eşitlenir (ekrandan, 02:20:00):

$$\frac{\partial S}{\partial A} = \sum_{i=1}^{n} 2(A + Bx_i - y_i) = \sum 2A + \sum 2Bx_i - \sum 2y_i = 0$$

$$\frac{\partial S}{\partial B} = \sum_{i=1}^{n} 2(A + Bx_i - y_i)\,x_i = \sum 2Ax_i + \sum 2Bx_i^2 - \sum 2x_i y_i = 0$$

Türevde kare başa 2 olarak iner, parantezin içi aynen yazılır, sonra içerinin türevi ile çarpılır. $A$'ya göre içerinin türevi sabittir; $B$'ye göre ise $x_i$ gelir ve bu $x_i$ parantezin içine dağıtılınca $Bx_i^2$ ve $x_i y_i$ terimleri oluşur. $y_i$ gözlemden gelen sabit bir değerdir, bu yüzden $A$'ya göre türevi sıfırdır.

2'ler sadeleştirilip toplam sembolleri açılınca: $\sum_{i=1}^{n} A = nA$ ve $\sum Bx_i = B\sum x_i$ olur. Böylece

$$nA + B\sum x_i = \sum y_i, \qquad A\sum x_i + B\sum x_i^2 = \sum x_i y_i$$

elde edilir. Burada $n$, $\sum x_i$, $\sum x_i^2$, $\sum y_i$ ve $\sum x_i y_i$ tablodan kolayca hesaplanan sayılardır. Hoca bunu $AC_1 + BC_2 = C_3$, $AC_4 + BC_5 = C_6$ biçiminde yazarak iki bilinmeyenli iki denklem olduğunu gösterdi. Matris biçimi:

$$\begin{bmatrix} n & \sum x_i \\ \sum x_i & \sum x_i^2 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} \sum y_i \\ \sum x_i y_i \end{bmatrix}$$

> **Hocanın vurgusu:** Doğrusal regresyonun ispatını yapın diye sorulmayacak, ama mantığını öğrenmek diğer yöntemlerin mantığını çözmek için çok önemli. Bilinmesi gereken formül esasen bu matris denklemidir.

Model kuadratik olsaydı ($Ax^2 + Bx + C$) hatanın $A$, $B$ ve $C$'ye göre değişimi için üç ayrı kısmi türev alınıp sıfıra eşitlenirdi.

### 9.4 Örnek: doğru

Altı noktalık veri (ekrandan, 02:25:00):

| $i$ | $x_i$ | $y_i$ | $x_i^2$ | $x_i y_i$ |
|---|---|---|---|---|
| 0 | 0 | 1.0 | 0 | 0 |
| 1 | 2 | 5.1 | 4 | 10.2 |
| 2 | 4 | 9.0 | 16 | 36.0 |
| 3 | 6 | 13.0 | 36 | 78.0 |
| 4 | 8 | 17.0 | 64 | 136.0 |
| 5 | 10 | 21.0 | 100 | 210.0 |
| Toplam | 30 | 66.1 | 220 | 470.2 |

İki nokta seçilmedi, bütün noktalar kullanıldı. Sistem:

$$\begin{bmatrix} 6 & 30 \\ 30 & 220 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} 66.1 \\ 470.2 \end{bmatrix}$$

Slaytta sistem Cramer kuralıyla çözülmüştü:

- $\Delta = 6 \cdot 220 - 30 \cdot 30 = 1320 - 900 = 420$
- $\Delta A = 66.1 \cdot 220 - 30 \cdot 470.2 = 14542 - 14106 = 436$
- $\Delta B = 6 \cdot 470.2 - 30 \cdot 66.1 = 2821.2 - 1983 = 838.2$
- $A = 436 / 420 = 1.03809$, $B = 838.2 / 420 = 1.99571$

Sonuç $y = 1.03809 + 1.99571x$ olur. Hoca önce slaytta $Bx + A$ bulunmuş gibi göründüğünü söyledi, sonra modelin $A + Bx$ biçiminde yazıldığını, bir hata olmadığını belirtti. Doğrusal denklem sistemleri için daha önce görülen yöntemler burada işe yarar.

> **Ek bilgi (derste anlatılmadı):** Cramer kuralında $2 \times 2$ sistemin çözümü $A = \Delta A / \Delta$, $B = \Delta B / \Delta$ şeklindedir. $\Delta A$, katsayı matrisinin birinci sütunu sağ taraf vektörüyle değiştirilerek; $\Delta B$ ise ikinci sütun değiştirilerek hesaplanan determinanttır. Altyazıda bu kural "servis kuralı" diye bozuk geçiyor.

Bulunan model 0 ile 10 arasında en küçük hatayla kurulmuştur. Bu aralıktaki tahminler en küçük hatayla bulunur. Aralık dışındaki $-5$ ya da $-15$ gibi değerler de hesaplanabilir ama belli bir hatayla.

Hoca 10 noktalık ikinci bir örneğe de baktı. Yöntem aynıdır: $x_i^2$ ve $x_i y_i$ sütunları ile toplamlar hesaplanıp sistemde yerine konur. <!-- BELİRSİZ: Bu örneğin tablosu karede görünmüyor; altyazıda sonuç "1.48 ... 2.96 x" diye geçiyor. -->

### 9.5 Örnek: sabit terimsiz doğru $y = ax$

Slayttaki örnek: Verilen noktalardan $y = ax$ doğrusunu geçiriniz (ekrandan, 02:30:00). Bu modelde sabit terim yoktur.

$$d_i = y_i - ax_i, \qquad S = \sum_{i=1}^{n} d_i^2 = \sum_{i=1}^{n} (y_i - ax_i)^2 \;\to\; \min.$$

$$\frac{\partial S}{\partial a} = -2\sum_{i=1}^{n} x_i(y_i - ax_i) = 0 \;\Rightarrow\; \sum x_i y_i = a\sum x_i^2 \;\Rightarrow\; a = \frac{\sum x_i y_i}{\sum x_i^2}.$$

Hoca bunun lise matematiği düzeyinde olduğunu, yalnız kısmi türev operatörünün yeni görünebileceğini söyledi. $y_i$ $a$'ya göre değişmediği için türevi sıfırdır; $y_i$ $a$'ya bağlı olsaydı (örneğin $a^2 x_i^2$ gibi) türevine de bakmak gerekirdi. Derste örnek veri için $a = 0.7520$ bulundu. <!-- BELİRSİZ: Bu örneğin veri tablosu karede görünmüyor. -->

**Soru:** Önceki örnekte neden $y = ax$ değil de $y = ax + b$ bulduk? **Cevap:** Bir öğrenci "daha doğru olması için" dedi. Hoca bunu genişletti: $ax + b$ daha kapsayıcı bir fonksiyondur, çünkü $x = 0$'daki durumu, yani sabit terimi de içerir. Ondan daha kapsayıcı olan $ax^2 + bx + c$'dir, çünkü $bx + c$ kısmı $ax + b$'yi zaten içerir. Kare terim gerekip gerekmediğini anlamak için daha yüksek dereceli modellere bakılır. En basit model istenirse $y = ax$ da iş görür.

### 9.6 Parabol

Slayttaki başlık "En Küçük Karelerde Polinom Yaklaşımı" idi (ekrandan, 02:35:00): Verilen noktalardan $F(x) = A + Bx + Cx^2$ parabolü geçirilmek istenirse hata kareleri toplamının minimum olması için

$$S = \sum_{i=1}^{n} \left[(A + Bx_i + Cx_i^2) - y_i\right]^2$$

$$\frac{\partial S}{\partial A} = \sum 2\left[A + Bx_i + Cx_i^2 - y_i\right] = 0$$

$$\frac{\partial S}{\partial B} = \sum 2\left[x_i\right]\left[A + Bx_i + Cx_i^2 - y_i\right] = 0$$

$$\frac{\partial S}{\partial C} = \sum 2\left[x_i^2\right]\left[A + Bx_i + Cx_i^2 - y_i\right] = 0$$

Toplamlar dağıtılınca:

$$\begin{bmatrix} n & \sum x_i & \sum x_i^2 \\ \sum x_i & \sum x_i^2 & \sum x_i^3 \\ \sum x_i^2 & \sum x_i^3 & \sum x_i^4 \end{bmatrix} \begin{bmatrix} A \\ B \\ C \end{bmatrix} = \begin{bmatrix} \sum y_i \\ \sum x_i y_i \\ \sum x_i^2 y_i \end{bmatrix}$$

Hoca buradaki düzene dikkat çekti: Katsayı matrisinde önce $n$, sonra $x_i$'lerin, karelerinin, küplerinin ve dördüncü kuvvetlerinin toplamları; sağ tarafta $\sum y_i$, $\sum x_i y_i$, $\sum x_i^2 y_i$ gelir. Bu düzenle üçüncü ve daha yüksek dereceden regresyon modelleri de kurulabilir. Bilinmeyenler yalnız $A$, $B$ ve $C$'dir; geri kalan her şey tablodan hesaplanır ve üç bilinmeyenli üç denklem çözülür.

Doğrusal regresyonda daha kısa bir yol da vardır: $y = ax + b$'deki $a$ eğimdir ve türev de eğim anlamına gelir. Bu eğim istatistikteki varyans ve kovaryans ile de bulunabilir. Hoca bunun için daha önce paylaştığı kaynağa işaret etti ama dersin genel yoldan gideceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Doğrusal regresyonda eğim $B = \dfrac{\mathrm{Cov}(x, y)}{\mathrm{Var}(x)} = \dfrac{\sum (x_i - \bar{x})(y_i - \bar{y})}{\sum (x_i - \bar{x})^2}$, sabit terim ise $A = \bar{y} - B\bar{x}$ olarak bulunur. Bu formül yukarıdaki normal denklemlerin çözümüyle aynı sonucu verir.

Derste çözülen 5 noktalı örnekte toplamlar $n = 5$, $\sum x_i = 24$, $\sum x_i^2 = 138$, $\sum x_i^3 = 888$, $\sum y_i = 123$, $\sum x_i y_i = 816$, $\sum x_i^2 y_i = 5700$ idi. Sistem determinantlarla çözüldü ve $A = -3$, $B = 0$, $C = 1$, yani $y = x^2 - 3$ bulundu. Hoca sonucu tablodaki noktalarla kontrol etti: $2^2 - 3 = 1$, $3^2 - 3 = 6$, $5^2 - 3 = 22$. Model tabloda olmayan $x = 4$ için $16 - 3 = 13$ tahminini verir. <!-- BELİRSİZ: Bu örneğin tablosu karede görünmüyor. Altyazıda x^4 toplamı "614" diye geçiyor. Toplamlarla ve hocanın kontrol ettiği noktalarla tutarlı veri x = 2, 3, 5, 6, 8 olur; bu veri için sum x^4 = 6114 ve sistem python ile A = -3, B = 0, C = 1 veriyor. -->

Hoca eğitim-test ayrımını yineledi: Veri setinin bir kısmı modeli kurmak (train), bir kısmı test için kullanılır. Örneğin yüzde 90 ve üzeri başarı ölçütü konmuşsa ve model testte bunu sağlıyorsa, artık ne eğitimde ne testte görülmemiş yeni verilerde kullanılabilir.

## 10. Model Türünü Seçmek

$y = ax + b$'den başka modeller de türetilebilir. Hangi tür modelin uygun olduğunu anlamak için birkaç yol vardır:

- Fark tabloları incelenir. Hangi sütunda farklar sabitleniyorsa polinomun derecesi hakkında fikir verir.
- Grafik çizilip simetriye bakılır. $y$ eksenine göre simetri varsa fonksiyon çifttir; terimler $x^{2k+2}$ gibi çift kuvvetlerden oluşur. Model $c_1 x^2 + c_2 x^4 + c_3 x^6$ gibi bir biçimde kurulabilir.
- Değerler periyodik değişiyorsa sinüs ve kosinüs gibi trigonometrik fonksiyonlar kullanılır. Sinüs ve kosinüs doğal ve periyodik fonksiyonlardır. Hoca müzik örneğindeki spektrum grafiğini göstererek sesin arka planda farklı frekanslardaki sinüslerden oluştuğunu söyledi (ekrandan, 02:40:00). Bir kosinüs dalgasına frekansı daha yüksek bir kosinüs eklendiğinde yine periyodik bir dalga çıkar; $n$ tane sinüzoidal bileşen üst üste toplanınca kare dalgaya yaklaşılır.
- Veriler çizildiğinde logaritmik ya da üstel bir değişim görülüyorsa logaritmik ya da üstel bir fonksiyon uydurulur.
- Veri parçalara bölünüp her parçaya farklı türde (bir kısmına doğrusal, bir kısmına sinüzoidal, bir kısmına logaritmik) model uydurulabilir.

> **Ek bilgi (derste anlatılmadı):** Fourier serisi, periyodik bir fonksiyonu farklı frekanslardaki sinüs ve kosinüslerin toplamı olarak yazar. Örneğin kare dalganın açılımında yalnız tek katlı frekanslar bulunur: $\frac{4}{\pi}\left(\sin x + \frac{1}{3}\sin 3x + \frac{1}{5}\sin 5x + \dots\right)$. Terim sayısı arttıkça toplam kare dalgaya yaklaşır.

## 11. Doğrusal Olmayan Fonksiyonların Doğrusallaştırılması

### 11.1 Fikir

Slayttaki açıklama (ekrandan, 02:45:00): Bazı durumlarda deneylerden elde edilen değerlere bir polinom uyduramıyorsak fonksiyonları

$$F(x, a, b) = a\, e^{bx} \quad \text{(üstel)}, \qquad F(x, a, b) = a\, x^b \quad \text{(kuvvet)}$$

gibi katsayılar bakımından doğrusal olmayan başka şekillerde tanımlayabiliriz. Bu denklemlerin çözümü güç olduğundan logaritmaları alınarak doğrusal yapılabilir. Bulunacak parametreler $a$ ve $b$'dir; $e$ sabittir.

### 11.2 $y = a b^x$

İki tarafın doğal logaritması alınır:

$$\ln y = \ln a + x \ln b.$$

$Y = \ln y$, $A = \ln a$, $B = \ln b$ denirse $Y = A + Bx$ olur. Yani $y$ görülen her yere $\ln y$ yazılarak doğrusal regresyon yapılır: tabloya $\ln y$ ve $x \ln y$ sütunları eklenir, sistemin sağ tarafında $\sum \ln y_i$ ve $\sum x_i \ln y_i$ kullanılır. $A$ ve $B$ bulunduktan sonra geri dönüşüm yapılır:

$$a = e^A, \qquad b = e^B.$$

Derste çözülen örnekte $\sum x_i = 14$, $\sum x_i^2 = 54$ idi ve $A \approx 1.64$ bulundu. Hoca $e^{1.64}$'ü hesap makinesiyle bulmaya çalıştı. <!-- BELİRSİZ: Bu örneğin tablosu karede görünmüyor. Altyazıda sonuç "5.202" diye geçiyor; e^1.64 yaklaşık 5.155 eder, A'nın tam değeri bilinmiyor. -->

### 11.3 $y = a x^b$ (kuvvet eğrisi)

İki tarafın logaritması alınır:

$$\ln y = \ln a + b \ln x.$$

Bu kez $x$ üstten aşağı indiği için $x$ yerine $\ln x$ kullanılır: $Y = \ln y$, $X = \ln x$, $A = \ln a$, $B = b$. Böylece $a = e^A$ ve $b = B$ olur.

Örnek (ekrandan, 02:50:00):

| $x$ | $y$ | $\ln x$ | $\ln y$ | $(\ln x)^2$ | $\ln x \ln y$ |
|---|---|---|---|---|---|
| 1 | 3 | 0 | 1.099 | 0 | 0 |
| 3 | 15.588 | 1.099 | 2.747 | 1.208 | 3.019 |
| 5 | 33.541 | 1.609 | 3.513 | 2.589 | 5.652 |
| Toplam | | 2.708 | 7.359 | 3.797 | 8.671 |

$$\begin{bmatrix} n & \sum \ln x \\ \sum \ln x & \sum (\ln x)^2 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} \sum \ln y \\ \sum \ln x \ln y \end{bmatrix} \;\Rightarrow\; \begin{bmatrix} 3 & 2.708 \\ 2.708 & 3.797 \end{bmatrix} \begin{bmatrix} A \\ B \end{bmatrix} = \begin{bmatrix} 7.359 \\ 8.671 \end{bmatrix}$$

Sistemin çözümü $A \approx 1.099$, $B \approx 1.50$ verir (ara adım eklendi). $a = e^{1.099} \approx 3$, $b \approx 1.5$ olduğundan sonuç yaklaşık $y = 3x^{1.5}$ olur. Gerçekten $3 \cdot 3^{1.5} \approx 15.588$ ve $3 \cdot 5^{1.5} \approx 33.541$'dir.

Logaritmanın tabanı önemli değildir; 10 tabanında ya da başka bir tabanda da aynı işlemler yapılır, çünkü $\log(a x^b) = \log a + b \log x$ her tabanda geçerlidir. Üstel modelde ise doğal logaritma kullanmak daha pratiktir, çünkü $\ln e^{bx} = bx$ olur ve $e$'den kolayca kurtulunur.

### 11.4 $y = a e^{bx}$

$\ln y = \ln a + bx$ olur; $Y = \ln y$, $A = \ln a$, $B = b$ denir. Doğrusal regresyon için $\sum x_i$, $\sum x_i^2$, $\sum \ln y_i$ ve $\sum x_i \ln y_i$ gerekir. $A$ bulunduktan sonra $a = e^A$ hesaplanır, $b$ doğrudan $B$'dir. Derste çözülen örnekte bu yolla iki katsayı yaklaşık $0.93$ ve $0.89$ bulundu. <!-- BELİRSİZ: Bu örneğin tablosu ve hangi değerin a, hangisinin b olduğu karede görünmüyor. -->

Hoca, paylaştığı kaynakta doğrusal olmayan regresyonun ve doğrusallaştırmanın ayrıntılı anlatıldığını, ters fonksiyonlar ve trigonometrik fonksiyonlarla en küçük kareler yaklaşımının bir sonraki derste işleneceğini söyledi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): $x = 0, 1, 2, 3, 4, 5, 6$ için $f(x) = -4, -2, 14, 62, 160, 326, 578$ veriliyor. $x_0 = 0$, $h = 1$ alarak Gregory-Newton enterpolasyon polinomunu bulunuz.

> **Çözüm:** Fark tablosunda $\Delta f_0 = 2$, $\Delta^2 f_0 = 14$, $\Delta^3 f_0 = 18$ ve üçüncü farklar sabit. $F(x) = -4 + 2x + 7x(x-1) + 3x(x-1)(x-2) = 3x^3 - 2x^2 + x - 4$. Kontrol: $F(4) = 192 - 32 + 4 - 4 = 160$.

**Soru 2** (ekrandan, 00:30:00): $x = -1, 0, 3, 8, 15, 24$ için $f(x) = 2, 1, 10, 65, 226, 577$ veriliyor. Aralıklar eşit olmadığına göre değişken dönüşümüyle enterpolasyon polinomunu bulunuz.

> **Çözüm:** $z = 0, \dots, 5$ alınır. $x$'in farkları $1, 3, 5, 7, 9$, ikinci farkları $2$ olduğundan $x = z^2 - 1$. $f$'nin farkları: $\Delta f_0 = -1$, $\Delta^2 f_0 = 10$, $\Delta^3 f_0 = 36$, $\Delta^4 f_0 = 24$. $f(z) = z^4 - 2z^2 + 2$. $z^2 = x + 1$ konunca $F(x) = (x+1)^2 - 2(x+1) + 2 = x^2 + 1$.

**Soru 3** (ekrandan, 00:55:00): $x_i = 0, 1, 3$ için $y_i = -5, 1, 25$ veriliyor. Lagrange enterpolasyonuyla $g(x)$'i bulunuz ve $g(2)$'yi tahmin ediniz.

> **Çözüm:** $L_0 = \frac{1}{3}(x-1)(x-3)$, $L_1 = -\frac{1}{2}(x^2 - 3x)$, $L_2 = \frac{1}{6}(x^2 - x)$. $g(x) = -5L_0 + L_1 + 25L_2 = 2x^2 + 4x - 5$. $g(2) = 11$.

**Soru 4** (ekrandan, 01:05:00): $x = 3, 7, 15, 22$ için $y = 1, -8, -22, -9$ veriliyor. Lagrange enterpolasyonuyla $g(4)$ ve $g(10)$'u bulunuz.

> **Çözüm:** $L_0 = -\frac{1}{912}(x-7)(x-15)(x-22)$, $L_1 = \frac{1}{480}(x-3)(x-15)(x-22)$, $L_2 = -\frac{1}{672}(x-3)(x-7)(x-22)$, $L_3 = \frac{1}{1995}(x-3)(x-7)(x-15)$. $g(x) = L_0 - 8L_1 - 22L_2 - 9L_3$. Slayttaki sonuçlar $g(4) = -1.0296854$, $g(10) = -14.973684$. Python ile yeniden hesaplanınca $g(4) \approx -1.029699$, $g(10) \approx -14.973684$ çıkıyor.

**Soru 5** (derste sözlü, 01:15:25): Veri seti $(1, 1), (2, 4), (3, 9), (4, 16)$ olsun. Buradan ikinci dereceden bir polinom bulmaya çalışınız. Sonuçta $x^2$'nin yanında başka terim kalıyor mu?

> **Çözüm (derste verilmedi):** İlk üç nokta ile Lagrange: $L_0 = \frac{(x-2)(x-3)}{2}$, $L_1 = -(x-1)(x-3)$, $L_2 = \frac{(x-1)(x-2)}{2}$. $g(x) = 1\cdot L_0 + 4L_1 + 9L_2$; açılınca $x^2$ katsayısı $\frac{1}{2} - 4 + \frac{9}{2} = 1$, $x$ katsayısı $-\frac{5}{2} + 16 - \frac{27}{2} = 0$, sabit terim $3 - 12 + 9 = 0$. Yani $g(x) = x^2$ olur, başka terim kalmaz. Dördüncü nokta da $4^2 = 16$ ile bu polinomu sağlar.

**Soru 6** (derste sözlü, 00:09:10): Doğrusal enterpolasyon algoritmik olarak kolaydır. Bu yöntemin problemi nedir?

> **Çözüm:** Veri doğrusal değilse hata büyür. Daha önemlisi, binlerce noktalık veri setinden yalnız iki nokta kullanılır, geri kalan bilgi yok sayılır. Çözüm olarak çok sayıda nokta çiftinden kurulan doğruların ortalaması, parçalı (spline) yaklaşım ya da bütün veriyi kullanan regresyon önerildi.

**Soru 7** (ekrandan, 02:25:00): $x_i = 0, 2, 4, 6, 8, 10$ ve $y_i = 1.0, 5.1, 9.0, 13.0, 17.0, 21.0$ noktalarına en küçük kareler yöntemiyle $y = A + Bx$ doğrusunu uydurunuz.

> **Çözüm:** $n = 6$, $\sum x_i = 30$, $\sum x_i^2 = 220$, $\sum y_i = 66.1$, $\sum x_i y_i = 470.2$. $\Delta = 420$, $\Delta A = 436$, $\Delta B = 838.2$. $A = 1.03809$, $B = 1.99571$; $y = 1.03809 + 1.99571x$.

**Soru 8** (derste sözlü, 02:30:44): Önceki örnekte $y = ax$ de bulunabilirdi. Neden $y = ax + b$ bulundu?

> **Çözüm:** $ax + b$ sabit terimi de içerdiği için daha kapsayıcıdır; $ax$ onun $b = 0$ olan özel halidir. Daha da kapsayıcı model $ax^2 + bx + c$'dir.

**Soru 9** (ekrandan, 02:50:00): $x = 1, 3, 5$ için $y = 3, 15.588, 33.541$ veriliyor. $y = ax^b$ eğrisini geçiriniz.

> **Çözüm:** $\ln y = \ln a + b\ln x$. $\sum \ln x = 2.708$, $\sum \ln y = 7.359$, $\sum (\ln x)^2 = 3.797$, $\sum \ln x \ln y = 8.671$, $n = 3$. Sistem $A \approx 1.099$, $B \approx 1.50$ verir. $a = e^A \approx 3$, $b = 1.5$; $y \approx 3x^{1.5}$.

## Dersin Toparlaması

Ders, enterpolasyonun güçlü ve zayıf yanlarını tartışarak başladı. Doğrusal enterpolasyonun iki noktaya dayanması, yüksek dereceli enterpolasyonun ise seçilen noktalardan geçmek zorunda olduğu için aşırı uydurmaya yol açması, daha fazla veriyi kullanan yöntemlere ihtiyaç doğurur. Gregory-Newton yönteminin tekrarında eşit aralıklı olmayan veride değişken dönüşümünün nasıl yapıldığı görüldü. Ardından aralıklara bakmayan Lagrange enterpolasyonu formül, algoritma yapısı ve iki örnekle işlendi. Enterpolasyonun ses ve görüntü büyütme gibi ara değer üretme problemlerinde nasıl kullanıldığı da gösterildi.

Dersin ikinci yarısında regresyona geçildi. Regresyon bütün noktaları kullanır ve hata kareleri toplamını en küçük yapan katsayıları arar. Bu katsayılar hatanın her katsayıya göre kısmi türevi sıfıra eşitlenerek bulunur; doğru için $2 \times 2$, parabol için $3 \times 3$ bir doğrusal denklem sistemi çıkar. Üstel ve kuvvet fonksiyonları logaritma alınarak doğrusal hale getirilir ve aynı yöntemle çözülür. Bir sonraki derste ters fonksiyonlar ile trigonometrik fonksiyonlarla en küçük kareler yaklaşımı işlenecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
