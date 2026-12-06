# Ders 2 Genişletilmiş Notu: Lagrange Tekrarı ve En Küçük Kareler Regresyonu (Doğrusal, Polinom, Üstel, Trigonometrik, Çoklu)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Lagrange Enterpolasyonu: Kısa Tekrar
- 2. Enterpolasyondan Regresyona
- 3. Hata Ölçüsü ve En Küçük Kareler Fikri
- 4. Kısmi Türev ve Toplam Sembolü Hatırlatması
- 5. Doğrusal Regresyon: Normal Denklemlerin Türetilmesi
- 6. Doğrusal Regresyon Örnekleri
- 7. Orijinden Geçen Doğru: y = ax
- 8. İkinci Dereceden Polinom Regresyonu
- 9. Fonksiyon Biçimini Seçmek
- 10. Logaritmayla Doğrusallaştırma: Üstel ve Kuvvet Fonksiyonları
- 11. Trigonometrik Fonksiyonla Yaklaşım
- 12. Çoklu Regresyon
- 13. Neden Mutlak Değer Değil de Kare?
- Örnek Sorular
- Dersin Toparlaması

## 1. Lagrange Enterpolasyonu: Kısa Tekrar

Hoca derse, önceki derste kalınan Lagrange enterpolasyonuyla ilgili kısa bir açıklamayla başladı. Formülün mantığı basittir. Size kaç satırlık bir tablo verildiyse Lagrange polinomu o kadar terim içerir. Formülde toplam $0$'dan $n$'e kadar gider, yani $n+1$ terim vardır. Her terim için bir $L_i(x)$ polinomu üretilir, bu polinom tablodaki çıktı değeri $y_i$ ile çarpılır ve bütün terimler toplanır:

$$P(x)=\sum_{i=0}^{n} y_i\,L_i(x),\qquad L_i(x)=\prod_{j\neq i}\frac{x-x_j}{x_i-x_j}$$

Üç noktalı bir tabloda üç polinom vardır: $L_0$, $L_1$, $L_2$. $L_0$ yazılırken payda $x$'ten $x_1$ ve $x_2$ çıkarılır, $x_0$ çıkarılmaz. Paydada ise $x_0$'dan $x_1$ ve $x_2$ çıkarılır; $x_0-x_0$ zaten sıfır olacağı için bu terim bulunmaz:

$$L_0(x)=\frac{(x-x_1)(x-x_2)}{(x_0-x_1)(x_0-x_2)},\quad L_1(x)=\frac{(x-x_0)(x-x_2)}{(x_1-x_0)(x_1-x_2)},\quad L_2(x)=\frac{(x-x_0)(x-x_1)}{(x_2-x_0)(x_2-x_1)}$$

Paydaki çarpanlar polinomun bilinmeyen değişkenini taşır; paydadaki farklar ise gerçel sayılardır. Bu üç polinom sırasıyla $y_0$, $y_1$, $y_2$ ile çarpılıp toplanınca Lagrange polinomu elde edilir. Sonra örneğin $x=2{,}5$ için değer isteniyorsa elde edilen ifadede yalnız $x$ yerine $2{,}5$ konur; diğer bütün değerler tablodan zaten bellidir.

## 2. Enterpolasyondan Regresyona

Dersin asıl konusu, dönemin son konusu olan regresyondur. Hoca konuya enterpolasyonla karşılaştırarak girdi.

Enterpolasyonda elimizdeki noktaların hepsinden geçen bir polinom (ya da başka bir fonksiyon) üretilir. Hangi yöntem kullanılırsa kullanılsın fonksiyon bütün noktaları sağlar. Ekrandaki slayta göre enterpolasyon, ayrık noktalarda değerleri bilinen bir fonksiyonun bu noktalardan geçen bir polinom ya da başka bir fonksiyonla yaklaşık hesaplanmasıdır ve kullanılan nokta sayısı polinomun üssünden bir fazla olmalıdır (ekrandan, 00:20:00).

Bu, veri çok olduğunda uygulanabilir değildir. 40 noktamız varsa doğrudan polinom uydurmak için 40 bilinmeyenli bir sistem çözmek gerekir. Lagrange kullanılırsa bu kez 40 tane $L$ polinomu yazılır ve ifade çok uzar. Regresyon, daha hızlı ve daha basit hesaplama sağlayan bir yaklaşım yöntemidir. Regresyonda bulunan fonksiyonun verilerin hepsinden geçme zorunluluğu yoktur. Amaç, verileri en iyi şekilde yansıtacak, onları optimum biçimde karakterize edecek bir eşitlik bulmaktır.

Hoca bunu bir çizimle anlattı (ekrandan, 00:25:00). Altı noktalık bir veri kümesi düşünelim. Enterpolasyonda ya hepsinden geçen bir eğri çizilir ya da noktalar parça parça doğrularla birleştirilir; ikisi de pek uygun değildir. Belli bir hata kabul edilebiliyorsa ve verinin genel dağılımı bir doğruya benziyorsa, bazı noktalardan geçen bazılarından geçmeyen tek bir doğru çizilir. Her noktanın doğruya olan dikey uzaklığı bir hatadır: $\varepsilon_1,\varepsilon_2,\ldots,\varepsilon_6$. Amaç bu hataların toplamını olabildiğince sıfıra yaklaştıran doğruyu bulmaktır. Enterpolasyon noktaları sağlamak zorunda olduğu için genel eğilimi (trendi) bu kadar iyi öğrenemez; regresyonda böyle bir zorunluluk olmadığından yapılan tahminler genel eğilimi çoğu zaman daha iyi yansıtır. Bulunan şey bir doğru, bir eğri, hatta kapalı (çembersel) bir karar sınırı olabilir.

## 3. Hata Ölçüsü ve En Küçük Kareler Fikri

Hoca doğru denklemini öğrencilere sordu. Bir doğru $y=mx+n$ biçiminde yazılır; $m$ eğim, $n$ ise $x=0$ anında $y$'nin aldığı değerdir. Sonsuz sayıda $m$ ve $n$ seçilebilir, yani sonsuz doğru çizilebilir. Amaç, noktaların her birinden olabildiğince uygun geçen doğruyu bulmaktır.

Gerçek değerler $y_i$, doğrunun ürettiği (tahmin edilen) değerler $\hat y_i=mx_i+n$ olsun. Hata, gerçek değerle tahmin arasındaki farktır: $\varepsilon_i=y_i-\hat y_i$. Bu farkları doğrudan toplamak sorun çıkarır: bazı hatalar pozitif, bazıları negatif olur ve toplandıklarında birbirini götürerek yanlış biçimde sıfıra yaklaşırlar. Bu yüzden ya farkın mutlak değeri (mutlak hata) ya da daha kullanışlı olan karesi alınır. Kare almak bütün hataları pozitife çeker:

$$E=\sum_{i=1}^{n}\left(y_i-\hat y_i\right)^2=\sum_{i=1}^{n}\left(y_i-(mx_i+n)\right)^2$$

Bu toplamı en aza indirmek için hatayı oluşturan değişkenlere, yani $m$ ve $n$'ye göre ayrı ayrı kısmi türev alınıp sıfıra eşitlenir. Hoca bunu dönemin ilk haftalarındaki karton örneğine bağladı: kartonun köşelerinden $x$ kadar katlayıp en büyük hacmi bulmaya çalışırken tek değişken $x$ idi. Burada ise hem $m$'yi hem $n$'yi ayarlamamız gerekir. Doğru yerine $Ax^2+Bx+C$ gibi bir eğri uydurulacaksa bu kez $A$, $B$, $C$ katsayıları bulunur. Hataların karelerinin toplamını en aza indiren bu yaklaşıma en küçük kareler yaklaşımı denir; toplamın adı hataların kareleri toplamıdır (sum of squared errors, SSE).

> **Hocanın vurgusu:** Bu formüllerin hem nasıl türetildiğini hem mantığını bilin. Birkaç değişkenin sonucu etkilediği bir problemde (maliyeti en aza, kazancı en çoğa indirmek gibi) o değişkenlere göre türev alıp sıfıra eşitlemek birinci türeve dayalı optimizasyondur; bu yaklaşım ileride başka derslerde de karşınıza çıkacak.

## 4. Kısmi Türev ve Toplam Sembolü Hatırlatması

Hoca türetmeye geçmeden kısmi türevi hatırlattı. $z=f(x,y)=x^3y^2+xy^2+y^2$ olsun. $x$ ile $y$ birbirinden bağımsızdır, ikisi de $z$'yi değiştirir. $z$'nin $x$'e göre kısmi türevi alınırken $y$ sabit sayılır:

$$\frac{\partial z}{\partial x}=3x^2y^2+y^2,\qquad \frac{\partial z}{\partial y}=2x^3y+2xy+2y$$

Kareli bir ifadenin türevi zincir kuralıyla alınır: üs başa gelir, ifade bir derece düşürülerek aynen yazılır ve içerinin türeviyle çarpılır. Örneğin $(y_i-A-Bx_i)^2$'nin $A$'ya göre türevinde $y_i$ ve $Bx_i$, $A$ ile ilgisiz olduğu için sıfır; $-A$'nın türevi $-1$ olur. Toplam sembolü türev boyunca korunmalıdır, yoksa hata yapılır.

Toplam sembolünün iki özelliği kullanılır. Toplama üzerine dağılır: $\sum_{i=1}^{n}(x_i+y_i)=\sum_{i=1}^{n}x_i+\sum_{i=1}^{n}y_i$. Sabit bir sayı toplamın dışına çıkar: $\sum_{i=1}^{n}A=nA$ ve $\sum_{i=1}^{n}Bx_i=B\sum_{i=1}^{n}x_i$ (ekrandan, 00:40:00). $x_i$ ve $y_i$ değerleri tablo olarak verildiği için bu toplamlar ayrı ayrı hesaplanabilir.

## 5. Doğrusal Regresyon: Normal Denklemlerin Türetilmesi

Slayttaki gösterimde doğru $y=A+Bx$ olarak yazılır, noktanın doğruya uzaklığı $d_i=y_i-A-Bx_i$ diye anılır. Slayta göre farklar pozitif ya da negatif olabileceği için farkların kendisi yerine karelerinin toplamını en küçük yapan fonksiyon aranır ve bu, $A$ ile $B$ katsayılarının bulunmasıyla olur (ekrandan, 00:30:00):

$$S=\sum_{i=1}^{n}d_i^2=d_1^2+d_2^2+\cdots+d_n^2=\sum_{i=1}^{n}\left(y_i-A-Bx_i\right)^2$$

$S$, $A$ ve $B$'nin değişkeni olarak değişir. $S$'nin $A$ ve $B$'ye göre türevleri sıfıra eşitlenirse $S$ en küçük değerine indirilmiş olur (ekrandan, 00:35:00):

$$\frac{\partial S}{\partial A}=\sum_{i=1}^{n}2\left(A+Bx_i-y_i\right)=\sum 2A+\sum 2Bx_i-\sum 2y_i=0$$

$$\frac{\partial S}{\partial B}=\sum_{i=1}^{n}2\left(A+Bx_i-y_i\right)x_i=\sum 2Ax_i+\sum 2Bx_i^2-\sum 2x_iy_i=0$$

Burada içerideki $(y_i-A-Bx_i)$ ile türevden gelen $-1$ (ya da $-x_i$) çarpılarak işaretler $(A+Bx_i-y_i)$ biçimine getirilmiştir. Eşitliğin sağ tarafı sıfır olduğu için baştaki $2$ çarpanları atılabilir. $\sum A=nA$ ve sabitlerin dışarı çıkması kullanılınca iki denklem kalır (ekrandan, 00:40:00):

$$nA+B\sum_{i=1}^{n}x_i=\sum_{i=1}^{n}y_i$$

$$A\sum_{i=1}^{n}x_i+B\sum_{i=1}^{n}x_i^2=\sum_{i=1}^{n}x_iy_i$$

$A$ ve $B$ ortak terimler olduğu için bu sistem matris biçiminde yazılır:

$$\begin{bmatrix} n & \sum x_i \\ \sum x_i & \sum x_i^2 \end{bmatrix}\begin{bmatrix} A \\ B \end{bmatrix}=\begin{bmatrix} \sum y_i \\ \sum x_iy_i \end{bmatrix}$$

Böylece iki bilinmeyenli iki denklem elde edilir. Bunun çözümü doğrusal denklem sistemleri konusunda (Gauss eliminasyonu, Gauss-Seidel) görülmüştü; hesap makinesiyle ya da determinantla (Cramer) da çözülebilir. Üçüncü bir katsayı olsaydı üç bilinmeyenli üç denklem çözülecekti. Hoca bu dersteki regresyon problemlerinin en fazla üçüncü ya da dördüncü dereceden, yani en fazla $4\times4$ bir sisteme varacağını söyledi.

> **Hocanın vurgusu:** Doğrusal regresyonda $a$ ve $b$'yi bulacağımız denklem budur, bunu bilmeniz lazım. İlk satırda $n$, sonra iki kez $\sum x_i$, sonra $\sum x_i^2$; sağ tarafta $\sum y_i$ ve $\sum x_iy_i$.

## 6. Doğrusal Regresyon Örnekleri

Hoca slayttaki iki örneği hızlıca geçti. Birincisinde verilen veri kümesi için $y=ax+b$ doğrusunun katsayıları isteniyordu. Tablodan $\sum x_i$, $\sum y_i$, $\sum x_i^2$ ve $\sum x_iy_i$ hesaplanıp matrise yerleştirilir. Hoca sonucu yaklaşık $1{,}38$ ve $1{,}99$ olarak okudu ve doğruyu $y\approx1{,}99x+1{,}38$ diye yorumladı; verinin dağılımı aşağı yukarı $y=2x$'e benziyordu. Bundan sonra herhangi bir $x$ (örneğin $1{,}8$ ya da $3{,}17$) yerine konarak tahmin yapılabilir.

İkinci örnekte 10 veri noktası vardı ve sonuç yaklaşık $y=3x+1{,}5$ olarak söylendi.

<!-- BELİRSİZ: İki örneğin veri tabloları ve kesin katsayıları karelerde yok (ekran yalnız 5 dakikada bir kaydedilmiş); değerler yalnız altyazıdan alındı ve doğrulanamadı. -->

> **Hocanın vurgusu:** En sık yapılan hata matristeki $n$ yerine tablonun son $x$ değerini yazmaktır. $n$ veri sayısıdır: altı nokta varsa $6$, on nokta varsa $10$ yazılır.

## 7. Orijinden Geçen Doğru: y = ax

Daha kolay bir durum, $x=0$ noktasında orijinden geçen ve yalnız eğimi $a$ olan bir doğru aramaktır. Slayttaki örnek (ekrandan, 00:45:00): Aşağıda verilen noktalardan $y=ax$ doğrusunu geçiriniz.

Uzaklık $d_i=y_i-ax_i$ ve en küçük yapılacak toplam $S=\sum_{i=1}^{n}(y_i-ax_i)^2$'dir. Tek değişken $a$ olduğu için yalnız ona göre türev alınır:

$$\frac{dS}{da}=\sum_{i=1}^{n}2\left(y_i-ax_i\right)\left(-x_i\right)=-2\sum_{i=1}^{n}x_i\left(y_i-ax_i\right)=0$$

$$\sum x_iy_i=a\sum x_i^2\quad\Rightarrow\quad a=\frac{\sum x_iy_i}{\sum x_i^2}$$

Tablo ve hesap şöyledir:

| $x_i$ | $y_i$ | $x_i^2$ | $x_iy_i$ |
|---|---|---|---|
| 3 | 2,25 | 9 | 6,75 |
| 4 | 3 | 16 | 12 |
| 5 | 3,75 | 25 | 18,75 |
| 6 | 4 | 36 | 24 |
| 7 | 5,75 | 49 | 40,25 |
| Toplam | | 135 | 101,75 |

$$a=\frac{101{,}75}{135}\approx0{,}7537\quad\Rightarrow\quad y\approx0{,}7537\,x$$

Bu sonuç python ile doğrulandı.

Hoca bu formülü, bir öğrencinin daha önce önerdiği "$y$'leri topla, $x$'leri topla, birbirine oranla" fikrine bağladı ve formül açıldığında $x_i$'lerin sadeleşeceğini, sonucun $\sum y_i/\sum x_i$ oranına benzeyeceğini söyledi.

> **Ders sonrası not:** Hoca $\sum x_iy_i/\sum x_i^2$ ifadesinde $x_i$'lerin birbirini götürüp aynı noktaya varılacağını söyledi; doğrusu bu iki oran genelde eşit değildir, çünkü toplamın içindeki çarpanlar sadeleşmez. Bu örnekte en küçük kareler sonucu $0{,}7537$, basit oran ise $\sum y_i/\sum x_i=18{,}75/25=0{,}75$ çıkar; yakın ama farklıdır.

## 8. İkinci Dereceden Polinom Regresyonu

Doğru yerine ikinci dereceden bir parabol $\hat y=A+Bx+Cx^2$ uydurulmak istenirse hata $S=\sum(y_i-A-Bx_i-Cx_i^2)^2$ olur ve bu kez $A$, $B$, $C$'ye göre üç kısmi türev alınır. Her türevde $2$ başa gelir ve içerinin aynısı yazılır; içerinin $A$'ya göre türevi $1$ (işaretle $-1$), $B$'ye göre $x_i$, $C$'ye göre $x_i^2$'dir. İkiler atılıp terimler düzenlenince ortak katsayılara göre şu sistem çıkar:

$$\begin{bmatrix} n & \sum x_i & \sum x_i^2 \\ \sum x_i & \sum x_i^2 & \sum x_i^3 \\ \sum x_i^2 & \sum x_i^3 & \sum x_i^4 \end{bmatrix}\begin{bmatrix} A \\ B \\ C \end{bmatrix}=\begin{bmatrix} \sum y_i \\ \sum x_iy_i \\ \sum x_i^2y_i \end{bmatrix}$$

Bu matrisin düzenli bir yapısı vardır. Sol üstte $n=\sum x_i^0$ bulunur; sağa ya da aşağı her adımda $x$'in kuvveti bir artar ve ters köşegen boyunca aynı toplam tekrarlanır. Sağ tarafta $y_i$'ler sırasıyla $x_i^0$, $x_i^1$, $x_i^2$ ile çarpılarak toplanır. Üçüncü dereceden bir polinom için sistem $4\times4$ olur: ters köşegenlerde dördüncü, beşinci, altıncı kuvvetlerin toplamları gelir ve sağ tarafa $\sum x_i^3y_i$ eklenir. Her derece için ispatı yeniden yapmaya gerek yoktur; formül bu düzenle genelleştirilir. Doğrusal hâl bu sistemin daha basit, sol üst $2\times2$ parçasıdır.

> **Hocanın vurgusu:** Bu düzenin mantığını anlarsanız sınavda çok rahat edersiniz. Doğrusal ve ikinci dereceden hâli bilen, diğerlerini kendisi genelleştirebilir.

### 8.1 Örnek: Parabol Uydurma

Slayttaki örnek (ekrandan, 00:50:00): Aşağıdaki noktalardan $y=A+Bx+Cx^2$ parabolünü geçiriniz.

| $x$ | $y$ | $x^2$ | $x^3$ | $x^4$ | $xy$ | $x^2y$ |
|---|---|---|---|---|---|---|
| 2 | 1 | 4 | 8 | 16 | 2 | 4 |
| 3 | 6 | 9 | 27 | 81 | 18 | 54 |
| 5 | 22 | 25 | 125 | 625 | 110 | 550 |
| 6 | 33 | 36 | 216 | 1296 | 198 | 1188 |
| 8 | 61 | 64 | 512 | 4096 | 488 | 3904 |
| Toplam: 24 | 123 | 138 | 888 | 6114 | 816 | 5700 |

Nokta sayısı $n=5$'tir. Sistem:

$$\begin{bmatrix} 5 & 24 & 138 \\ 24 & 138 & 888 \\ 138 & 888 & 6114 \end{bmatrix}\begin{bmatrix} A \\ B \\ C \end{bmatrix}=\begin{bmatrix} 123 \\ 816 \\ 5700 \end{bmatrix}$$

Slaytta sistem Cramer kuralıyla (determinantlarla) çözülmüştür. Katsayı matrisinin determinantı $\Delta=8316$'dır. İlgili sütun sağ taraf vektörüyle değiştirilerek:

$$\Delta_A=\begin{vmatrix} 123 & 24 & 138 \\ 816 & 138 & 888 \\ 5700 & 888 & 6114 \end{vmatrix}=-24948\Rightarrow A=\frac{-24948}{8316}=-3$$

$$\Delta_B=\begin{vmatrix} 5 & 123 & 138 \\ 24 & 816 & 888 \\ 138 & 5700 & 6114 \end{vmatrix}=0\Rightarrow B=0,\qquad \Delta_C=\begin{vmatrix} 5 & 24 & 123 \\ 24 & 138 & 816 \\ 138 & 888 & 5700 \end{vmatrix}=8316\Rightarrow C=1$$

Sonuç $y=x^2-3$ parabolüdür. Kontrol: $2^2-3=1$, $3^2-3=6$, $5^2-3=22$, $6^2-3=33$, $8^2-3=61$; bu veri tam olarak parabolün üzerindedir. Bütün toplamlar, determinantlar ve çözüm python ile doğrulandı.

<!-- BELİRSİZ: Karede x^2y sütunundaki dördüncü değer ve ΔA değeri el yazısı nedeniyle tam okunmuyor; değerler (1188 ve -24948) toplam 5700 ve A = -3 ile tutarlı biçimde python ile hesaplandı. -->

## 9. Fonksiyon Biçimini Seçmek

Teneffüsten sonra hoca, her zaman doğrusal ya da polinom bir fonksiyon seçmenin mantıklı olmayabileceğini anlattı. Veri görselleştirildiğinde dağılım logaritmik ya da sinüzoidal bir fonksiyona daha uygun görünebilir; böyle bir veriye polinom uydurmaya çalışmak zordur.

Seçim için şu ipuçları verildi:

- Polinom seçilecekse kaçıncı dereceden olacağına sonlu fark tablosuyla karar verilebilir.
- Grafik $y$ eksenine göre simetrikse belirli kuvvetlerden oluşan bir polinom (hocanın ifadesiyle $x^3$, $x^5$ gibi terimler) düşünülebilir.
- Periyodik bir değişim varsa trigonometrik fonksiyonlar kullanılır, çünkü bunlar periyodiktir.
- Dağılım logaritmik ya da üstel görünüyorsa logaritmik ya da üstel fonksiyon seçilir.
- Veri bazı aralıklarda doğrusal, bazı aralıklarda başka biçimde davranıyorsa parçalı regresyon yapılabilir: bir aralıkta doğrusal, bir aralıkta ikinci dereceden, başka bir aralıkta logaritmik.

> **Ek bilgi (derste anlatılmadı):** Fonksiyonun $y$ eksenine göre simetrik olması (çift fonksiyon) genelde çift kuvvetlerle ($x^2$, $x^4$), orijine göre simetrik olması (tek fonksiyon) ise tek kuvvetlerle ($x^3$, $x^5$) ilişkilidir. Hocanın verdiği $x^3$, $x^5$ örneği büyük olasılıkla orijine göre simetriyi kastediyordu.

### 9.1 Polinom mu Üstel mi?

Hoca öğrencilere $x^7$ mi yoksa $7^x$ mi daha hızlı büyür diye sordu. Belli bir noktaya kadar $x^7$ daha büyük görünebilir; ama belli bir $k$ değerinden sonra ($x>k$) $7^x$ daima $x^7$'den büyüktür ve çok daha hızlı artar (ekrandan, 01:10:00, tahtaya $x^7<7^x$, $x>k$ yazıldı). Örneğin $x=2$ için $2^7=128>7^2=49$, ama $x=10$ için $10^7$ ile $7^{10}\approx2{,}8\times10^8$ karşılaştırıldığında üstel olan çok öndedir. Çok hızlı artan bir veriyi polinomla temsil etmek için $x^{100}$ gibi bir terim gerekebilir; bunun için de $101$ katsayı bulmak gerekir. Bunun yerine üstel biçimler kullanılır.

> **Ek bilgi (derste anlatılmadı):** $x^7=7^x$ eşitliği $x=7$'de sağlanır; $x>7$ için her zaman $7^x>x^7$'dir. Hocanın sözünü ettiği $k$ bu örnekte $7$'dir (python ile kontrol edildi).

## 10. Logaritmayla Doğrusallaştırma: Üstel ve Kuvvet Fonksiyonları

Slayta göre deneysel verilere bir polinom uydurulamıyorsa fonksiyonlar $F(x,a,b)=a\,e^{bx}$ ya da $F(x,a,b)=a\,x^b$ gibi katsayılar bakımından doğrusal olmayan biçimlerde tanımlanabilir. Bu denklemlerin doğrudan çözümü güç olduğundan logaritmaları alınarak doğrusal yapılır (ekrandan, 01:10:00). $a\,x^b$ biçimi bir anlamda $x^3$, $x^5$ gibi kuvvetleri içeren polinomlara da benzer.

### 10.1 y = a b^x

Her iki tarafın doğal logaritması alınırsa eşitlik bozulmaz. Logaritmada çarpım toplamaya dönüşür ve üs başa iner:

$$y=a\,b^x\ \Rightarrow\ \ln y=\ln a+x\ln b\ \Rightarrow\ Y=A+Bx$$

Burada $Y=\ln y$, $A=\ln a$, $B=\ln b$'dir; $x$ girdidir ve değişmez. Bu artık doğrusal regresyon biçimidir. Normal denklemlerde $\sum y$ yerine $\sum\ln y$, $\sum xy$ yerine $\sum x\ln y$ kullanılır; $n$, $\sum x$, $\sum x^2$ aynen kalır. Büyük $A$ ve $B$ bulunduktan sonra geri dönüş için iki tarafın $e$ tabanında üssü alınır: $a=e^A$, $b=e^B$. Hoca $e$ yerine $10$ ya da başka bir tabanda logaritma alınabileceğini, o zaman geri dönüşte o tabanın üssünün alınacağını söyledi.

Hoca bu dönüşümün neden yapıldığını da açıkladı: $a\,b^x$'in doğrudan $a$'ya ve $b$'ye göre türevini alıp sıfıra eşitlemek işleri zorlaştırır; logaritmayla iş doğrusal regresyona indirgenir.

**Örnek (ekrandan, 01:15:00):** $y=a\,b^x$ eğrisini aşağıdaki veriye uydurunuz.

| $x$ | $y$ | $\ln y$ | $x^2$ | $x\ln y$ |
|---|---|---|---|---|
| 0 | 5,2 | 1,649 | 0 | 0 |
| 2 | 56,628 | 4,037 | 4 | 8,074 |
| 3 | 186,872 | 5,230 | 9 | 15,690 |
| 4 | 616,679 | 6,424 | 16 | 25,696 |
| 5 | 2035,040 | 7,618 | 25 | 38,090 |
| Toplam: 14 | | 24,958 | 54 | 87,550 |

Sistem:

$$\begin{bmatrix} 5 & 14 \\ 14 & 54 \end{bmatrix}\begin{bmatrix} A \\ B \end{bmatrix}=\begin{bmatrix} 24{,}958 \\ 87{,}550 \end{bmatrix}$$

$$\Delta=5\cdot54-14^2=74,\qquad \Delta_A=\begin{vmatrix} 24{,}958 & 14 \\ 87{,}550 & 54 \end{vmatrix}=122{,}032,\qquad \Delta_B=\begin{vmatrix} 5 & 24{,}958 \\ 14 & 87{,}550 \end{vmatrix}=88{,}338$$

$$A=\frac{122{,}032}{74}\approx1{,}649,\qquad B=\frac{88{,}338}{74}\approx1{,}194$$

$$a=e^{A}\approx5{,}20,\qquad b=e^{B}\approx3{,}30\quad\Rightarrow\quad y\approx5{,}2\cdot3{,}3^{x}$$

Slaytta ara değerler $A=1{,}649081$, $B=1{,}1937567$, $a=5{,}2021972$, $b=3{,}2994532$ olarak yazılmıştır; farklar logaritmaların üç basamağa yuvarlanmasındandır. Veri tam olarak $5{,}2\cdot3{,}3^x$'ten üretilmiştir (örneğin $5{,}2\cdot3{,}3^2=56{,}628$). Hesap python ile doğrulandı. Altyazıda hocanın "a'yı 122, b'yi 88 bulmuşuz" dediği yerde kastedilen bu determinant değerleridir.

### 10.2 y = a x^b

Aynı mantıkla iki tarafın logaritması alınır:

$$y=a\,x^b\ \Rightarrow\ \ln y=\ln a+b\ln x\ \Rightarrow\ Y=A+BX$$

Bu kez girdi de dönüşür: $X=\ln x$. Tabloda $\ln x$, $(\ln x)^2$, $\ln y$ ve $\ln x\cdot\ln y$ sütunları gerekir. Geri dönüş daha basittir: $a=e^A$ ve $b=B$. Hoca bu örnekte sonucu yaklaşık $a=3{,}0$, $b=1{,}49$, yani $y\approx3x^{1{,}5}$ olarak okudu.

<!-- BELİRSİZ: y = a x^b örneğinin veri tablosu karelerde yok; katsayılar yalnız altyazıdan. -->

### 10.3 y = a e^{bx}

Bu biçim daha da kolaydır:

$$y=a\,e^{bx}\ \Rightarrow\ \ln y=\ln a+bx\ \Rightarrow\ Y=A+Bx$$

Tabloda yine $n$, $\sum x$, $\sum x^2$, $\sum\ln y$, $\sum x\ln y$ gerekir. Sonunda yalnız $a=e^A$ dönüşümü yapılır, $b=B$ kalır. Hoca, böyle bir soruda verinin $y=a\,e^{bx}$ ya da $y=a\,b^x$ biçimine getirilmesinin istenebileceğini söyledi.

## 11. Trigonometrik Fonksiyonla Yaklaşım

Veri sinüzoidal ise, yani sinüs ve kosinüsler cinsinden yazılabiliyorsa terimlerin katsayıları tahmin edilir. Slaytta $\sin x$, $\sin2x$, $\sin3x$ eğrilerinin toplamının başka bir şekil oluşturduğu gösterilmiştir ve genel model şöyledir (ekrandan, 01:20:00):

$$y=a_0+a_1\cos x+a_2\cos2x+\cdots+a_n\cos nx+b_1\sin x+b_2\sin2x+\cdots+b_n\sin nx=a_0+\sum_{k=1}^{n}\left(a_k\cos kx+b_k\sin kx\right)$$

Bu modelde terim sayısının önceden verilmesi gerekir. Hoca bunun Fourier serisi olduğunu, herhangi bir işaretin sonsuz sayıda sinüs ve kosinüsün toplamı olarak yazılabileceğini söyledi. Bir benzetme olarak osiloskopta kare dalga örneğini verdi: elektronik olarak tam kare dalga üretmek kolay değildir; birkaç sinüzoidal bileşen toplanarak kare dalgaya yakın bir işaret elde edilir. Tahtaya kare dalgaya benzeyen bir çizim de yaptı.

En basit hâlde bir kosinüs, bir sinüs ve bir sabit terim alınır: $y=a_0+a_1\cos x+b_1\sin x$. Slayttaki hata hesabı şöyledir (ekrandan, 01:20:00):

$$\Delta y_i=y_i-\left(a_0+a_1\cos x_i+b_1\sin x_i\right),\qquad i=1,\ldots,n$$

Hataların kareleri toplamının $a_0$, $a_1$, $b_1$'e göre kısmi türevleri alınır. Her türevde $2$ başa gelir ve içerinin aynısı yazılır; içerinin $a_0$'a göre türevi $1$, $a_1$'e göre $\cos x_i$, $b_1$'e göre $\sin x_i$'dir. $\cos x_i$ ve $\sin x_i$ değerleri hesap makinesiyle bulunabilen bilinen sayılardır. Düzenleyince sistemde $\sum\cos x_i$, $\sum\sin x_i$, $\sum\cos^2x_i$, $\sum\sin x_i\cos x_i$, $\sum\sin^2x_i$ ve sağ tarafta $\sum y_i$, $\sum y_i\cos x_i$, $\sum y_i\sin x_i$ toplamları çıkar; matris kendi içinde bir desen izler.

Terim sayısı arttıkça (örneğin $a_1,b_1,a_2,b_2,a_3,b_3$ ile altı bilinmeyen) bu yol sürdürülemez hâle gelir. Hoca, birçok sinüs-kosinüs çarpımının sıfıra gittiği için matrisin büyük ölçüde sıfırlarla dolu olduğunu ve bu yüzden katsayıların daha kolay hesaplandığını söyledi. Çok terimli durumda Fourier serileri bu işi integral hesabıyla yapar.

> **Ek bilgi (derste anlatılmadı):** Sıfırların bolluğu, sinüs ve kosinüs fonksiyonlarının bir tam periyot üzerinde eşit aralıklı örneklendiğinde birbirine dik (ortogonal) olmasından gelir; bu durumda $\sum\sin kx_i\cos mx_i$ gibi çapraz toplamlar sıfır olur. Dersteki örnekte veri bir tam periyodu kapsamadığı için bu sadeleşme orada geçerli değildir.

### 11.1 Örnek: y = a_0 + a_1 cos x

Slayttaki örnek (ekrandan, 01:25:00): $x$ değerleri derece cinsindendir; $y=a_0+a_1\cos x$ fonksiyonunu geçiriniz. Hoca önce $a_0+a_1\sin x$ biçimli bir benzer örnekten de söz etti, sonra kosinüslü örneğin tablosunu gösterdi.

| $x$ | $y$ | $\cos x$ | $\cos^2x$ | $y\cos x$ |
|---|---|---|---|---|
| $0^\circ$ | $-0{,}400$ | 1 | 1 | $-0{,}400$ |
| $15^\circ$ | $-0{,}332$ | 0,966 | 0,933 | $-0{,}321$ |
| $30^\circ$ | $-0{,}132$ | 0,866 | 0,750 | $-0{,}114$ |
| $45^\circ$ | 0,186 | 0,707 | 0,500 | 0,132 |
| $60^\circ$ | 0,600 | 0,500 | 0,250 | 0,300 |
| $75^\circ$ | 1,082 | 0,259 | 0,067 | 0,280 |
| Toplam | 1,004 | 4,298 | 3,5 | $-0{,}123$ |

Normal denklemler:

$$na_0+a_1\sum\cos x=\sum y,\qquad a_0\sum\cos x+a_1\sum\cos^2x=\sum y\cos x$$

$$6a_0+4{,}298\,a_1=1{,}004,\qquad 4{,}298\,a_0+3{,}5\,a_1=-0{,}123$$

Çözüm $a_0\approx1{,}6$, $a_1\approx-2{,}00$ ve model $y=1{,}6-2\cos x$'tir. Kontrol: $x=0^\circ$ için $1{,}6-2=-0{,}4$; $x=45^\circ$ için $1{,}6-2\cdot0{,}707=0{,}186$; veri bu fonksiyondan üretilmiştir. Python ile doğrulandı.

Hoca $45^\circ$ satırını göstererek sonucun tabloyla uyumunu kontrol etmeye çalıştı.

> **Ders sonrası not:** Hoca $\sqrt2$'yi yaklaşık $1{,}3$ diye söyledi; doğrusu $\sqrt2\approx1{,}414$'tür. Böylece $\cos45^\circ=\sqrt2/2\approx0{,}707$, $2\cos45^\circ\approx1{,}414$ ve $y(45^\circ)=1{,}6-1{,}414=0{,}186$ olur; bu tablodaki değerle aynıdır.

<!-- BELİRSİZ: Altyazıda geçen a_0 + a_1 sin x örneğinin tablosu ve katsayıları karelerde yok. -->

## 12. Çoklu Regresyon

Şimdiye kadar tek bir girdi $x$ ve bir çıktı $y$ vardı. Birden fazla girdi olduğunda çoklu regresyon yapılır. Örneğin girdileri $a$, $b$, $c$ olan bir $f(a,b,c)$ fonksiyonu düşünülebilir; bu fonksiyon kendi içinde kuadratik, kübik ya da logaritmik olabilir. Hoca bunlara genellikle "sistem" dendiğini söyledi: iki girdi (örneğin ortamın sıcaklığı ve basınç) verilir, bir çıktı elde edilir. İki değişkenli bir polinom terimi olarak tahtaya $5x^2y^3$ yazdı.

Slayta göre çoklu regresyon temelde diğer eğri uydurma yöntemlerine benzer; farkı değişken sayısının birden fazla olmasıdır. Aranan katsayıların $Q=a_0D^{a_1}S^{a_2}$ yapısında olduğu düşünülerek yöntem uygulanır (ekrandan, 01:30:00). Görünüşte karmaşık olsa da bu bir polinomdur; birinci değişkenin derecesi $a_1$, ikincisininki $a_2$'dir. Logaritmanın çarpımı toplamaya çevirmesi burada da avantajdır:

$$\log Q=\log a_0+a_1\log D+a_2\log S$$

$\log Q=y$, $\log a_0$ sabit terim, $\log D=x_1$ ve $\log S=x_2$ denirse:

$$y=a_0+a_1x_1+a_2x_2$$

(Burada $a_0$, dönüştürülmüş sabit terimi gösterir.) $F(x)=a_0+a_1x_1+a_2x_2$ kabul edilir ve en küçük kareler uygulanır (ekrandan, 01:30:00):

$$S=\sum_{i=1}^{n}\left(y_i-\left(a_0+a_1x_{1i}+a_2x_{2i}\right)\right)^2$$

$a_0$'a göre türevde $2$ başa gelir, içerinin aynısı yazılır ve içerinin türevinden $-1$ gelir. $a_1$'e göre türevde çarpan $x_{1i}$, $a_2$'ye göre türevde $x_{2i}$ olur. Bunlar matrise taşınınca $n$, $\sum x_{1i}$, $\sum x_{2i}$, $\sum x_{1i}^2$, $\sum x_{1i}x_{2i}$, $\sum x_{2i}^2$ terimlerinden oluşan $3\times3$ bir sistem çıkar. Hoca bunun biraz karmaşık göründüğünü ama bununla sürekli uğraşan birinin genel matris biçimini kendisi çıkarabileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Bu sistemin açık hâli şöyledir: $\begin{bmatrix} n & \sum x_1 & \sum x_2 \\ \sum x_1 & \sum x_1^2 & \sum x_1x_2 \\ \sum x_2 & \sum x_1x_2 & \sum x_2^2 \end{bmatrix}\begin{bmatrix} a_0 \\ a_1 \\ a_2 \end{bmatrix}=\begin{bmatrix} \sum y \\ \sum x_1y \\ \sum x_2y \end{bmatrix}$. Doğrusal regresyondaki $2\times2$ sistemin iki girdili genellemesidir.

### 12.1 Örnek: Kanal Akışı

Dersin son örneğinde bir kanal içindeki akış düzeneğinde borudan akan su miktarının $Q$, borunun çapına $D$ (diameter) ve eğimine $S$ (slope) bağlı olduğu söyleniyordu. Bu tür sorularda veriyle birlikte uydurulacak fonksiyon da verilir. Model $Q=a_0D^{a_1}S^{a_2}$ olarak verilmiştir. Logaritma alınıp doğrusal sistem çözülür, sonra ters logaritmayla (üs alarak) geri dönülür. Hoca sonucu şöyle okudu:

$$Q\approx1{,}7475\,D^{2{,}62}\,S^{0{,}54}$$

Böylece iki girdiye karşılık çıktıyı veren bir model elde edilir. Hoca bunun birinci sınıf sayısal analiz dersi için en ileri seviye olduğunu, iki ya da üç boyutlu durumlarda da mantığın tamamen aynı ilerlediğini söyledi.

<!-- BELİRSİZ: Kanal akışı örneğinin veri tablosu ve ara hesapları karelerde yok; katsayılar yalnız altyazıdan. -->

## 13. Neden Mutlak Değer Değil de Kare?

Hoca derse dair bir soruyu sınıfa ve çevrimiçi katılanlara yöneltti: Mutlak değer de gerçek değerle üretilen değer arasındaki farkı pozitif olarak verir; o hâlde neden sürekli en küçük kareler kullanıyoruz?

Katsayılar türev alınıp sıfıra eşitlenerek bulunur. Kareli bir fonksiyonun türevi kolaydır: üs başa gelir, ifade bir derece düşer, içerinin türevi ile çarpılır. Mutlak değerli bir fonksiyonun türevi ise daha zordur. Örneğin $|x-3|$'ün türevi için kritik nokta analizi yapılır, kritik noktanın sol ve sağ tarafı ayrı ayrı düşünülür. Bunu veri üzerinde analiz yapan bir programda kodlamak için kritik noktaları ayrıca belirlemek gerekir. Amaç hatanın sayısal değeri üzerinden işlem yapmaktır; kare de mutlak değer de hata verir, ama türevi kolay olduğu için karesel hatayla ilerlenir. Mutlak değerle de çözüm yapılabilir, yalnız daha zahmetlidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:22:13): Bir doğru denklemi nasıl ifade edilir ve katsayıları ne anlama gelir?

> **Cevap (derste verildi):** $y=mx+n$; $m$ eğim, $n$ ise $x=0$ iken $y$'nin aldığı değerdir. Regresyonda $m$ ve $n$, hataların kareleri toplamını en küçük yapacak biçimde seçilir.

**Soru 2** (derste sözlü, 00:30:41): $z=x^3y^2+xy^2+y^2$ fonksiyonunun $x$'e ve $y$'ye göre kısmi türevlerini bulunuz.

> **Cevap (derste verildi):** $\partial z/\partial x=3x^2y^2+y^2$, $\partial z/\partial y=2x^3y+2xy+2y$.

**Soru 3** (ekrandan, 00:45:00): $x=3,4,5,6,7$ ve $y=2{,}25;\,3;\,3{,}75;\,4;\,5{,}75$ noktalarından $y=ax$ doğrusunu geçiriniz.

> **Cevap (derste verildi):** $\sum x_i^2=135$, $\sum x_iy_i=101{,}75$, $a=101{,}75/135\approx0{,}7537$; $y\approx0{,}7537x$.

**Soru 4** (ekrandan, 00:50:00): $x=2,3,5,6,8$ ve $y=1,6,22,33,61$ noktalarına $y=A+Bx+Cx^2$ parabolünü uydurunuz.

> **Cevap (derste verildi):** $3\times3$ normal denklem sistemi Cramer kuralıyla çözülür: $\Delta=8316$, $A=-3$, $B=0$, $C=1$; $y=x^2-3$.

**Soru 5** (derste sözlü, 01:07:47): $x^7$ mi yoksa $7^x$ mi daha hızlı büyür?

> **Cevap (derste verildi):** Küçük $x$ değerlerinde $x^7$ büyük olabilir, ama belli bir $k$ değerinden sonra ($x>k$) $7^x$ daima daha büyüktür ve çok daha hızlı artar.

**Soru 6** (ekrandan, 01:15:00): $x=0,2,3,4,5$ ve $y=5{,}2;\ 56{,}628;\ 186{,}872;\ 616{,}679;\ 2035{,}040$ verisine $y=a\,b^x$ eğrisini uydurunuz.

> **Cevap (derste verildi):** $\ln y$ alınarak $Y=A+Bx$ doğrusal regresyonu kurulur: $5A+14B=24{,}958$, $14A+54B=87{,}550$. $\Delta=74$, $A\approx1{,}649$, $B\approx1{,}194$; $a=e^A\approx5{,}2$, $b=e^B\approx3{,}3$; $y\approx5{,}2\cdot3{,}3^x$.

**Soru 7** (ekrandan, 01:25:00): $x=0^\circ,15^\circ,\ldots,75^\circ$ ve $y=-0{,}400;\,-0{,}332;\,-0{,}132;\,0{,}186;\,0{,}600;\,1{,}082$ verisine $y=a_0+a_1\cos x$ fonksiyonunu uydurunuz.

> **Cevap (derste verildi):** $6a_0+4{,}298a_1=1{,}004$, $4{,}298a_0+3{,}5a_1=-0{,}123$; $a_0\approx1{,}6$, $a_1\approx-2{,}00$; $y=1{,}6-2\cos x$.

**Soru 8** (derste sözlü, 01:27:47): Mutlak değer de pozitif bir fark verirken neden en küçük kareler kullanılıyor?

> **Cevap (derste verildi):** Katsayılar türev alınarak bulunur. Kareli ifadenin türevi kolaydır; mutlak değerin türevi için kritik noktanın iki yanına ayrı ayrı bakmak gerekir ve bu, özellikle kodlarken zordur.

**Soru 9** (derste sözlü, 01:03:46): Bir öğrenci teneffüste ileri farklarla türev sorusunda, beş noktalı formülün $f_{10}$'dan geriye doğru mu yoksa başlangıç noktasından ileri doğru mu uygulanacağını sordu.

> **Cevap (derste verildi):** Formüldeki $k=5$, beş noktalı türev formülü anlamına gelir; başlangıç noktası $f_0$'dır ve ileri farklarda bu noktadan sonraki noktalara bakılır. <!-- BELİRSİZ: Soru-cevap kayıtta kısmen duyuluyor; sorunun tam metni ve tablo ekranda yok. -->

## Dersin Toparlaması

Ders, Lagrange enterpolasyonunun kısa bir tekrarından sonra regresyona, yani sayısal yaklaşım yöntemlerine geçti. Enterpolasyonun bütün noktalardan geçme zorunluluğu çok veride pratik olmadığı için regresyonda veriyi en iyi temsil eden fonksiyon aranır. Hataların kareleri toplamı $S$ tanımlanır ve her katsayıya göre kısmi türevi sıfıra eşitlenir. Bu yolla doğrusal regresyonun $2\times2$, parabolün $3\times3$ normal denklem sistemleri türetildi ve matrislerin daha yüksek dereceye genellenebilen düzeni gösterildi. Orijinden geçen doğru için $a=\sum xy/\sum x^2$ formülü elde edildi.

İkinci bölümde doğrusal olmayan modeller ele alındı. $a\,b^x$, $a\,x^b$ ve $a\,e^{bx}$ biçimleri logaritmayla doğrusal regresyona indirgenip katsayılar $e$ üssüyle geri dönüştürüldü. Periyodik veri için sinüs-kosinüs terimli model ve onun Fourier serisiyle bağlantısı, birden fazla girdili veri için çoklu regresyon ($Q=a_0D^{a_1}S^{a_2}$) anlatıldı. Son olarak mutlak değer yerine karenin seçilme nedeni, türevin kolaylığıyla açıklandı. Hoca bununla dersin konularının bittiğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
