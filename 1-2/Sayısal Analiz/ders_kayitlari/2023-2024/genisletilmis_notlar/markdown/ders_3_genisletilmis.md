# Ders 3 Genişletilmiş Notu: Enterpolasyon: Doğrusal, Eğrisel, Gregory-Newton ve Lagrange Yöntemleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Enterpolasyona Giriş
- 2. Doğrusal Enterpolasyon
- 3. Eğrisel (Kuadratik) Enterpolasyon
- 4. Gregory-Newton Enterpolasyonu
- 5. Değişken Dönüşümü ile Gregory-Newton
- 6. Lagrange Enterpolasyonu
- 7. Python Kaynakları ve Grafik Araçları
- 8. Kök Bulma Programlarında Durma Koşulu ve Fonksiyon Gösterimi
- Örnek Sorular

## 1. Enterpolasyona Giriş

Bir önceki derste sonlu farklar konusu tamamlanmıştı. Bu ders, sonlu fark tablolarını da kullanacak olan enterpolasyon konusuna ayrıldı. Enterpolasyon ve regresyon, bir şeyi tahmin etmede, ara değer bulmada ve veri çoğaltmada kullanılan genel kavramlardır; bunların altında farklı algoritmalar vardır.

### 1.1 Sezgi: Görüntü Yakınlaştırma

Hoca konuya bir görüntü örneğiyle girdi. Telefonda ya da bilgisayarda bir fotoğrafa parmakla yakınlaştığımızda görüntü bozulur. Ekrana sığdırılmış görüntünün 500×500 piksellik bir alan kapladığını, yakınlaşınca odaklanılan bölgenin ise 150×150 piksel olduğunu düşünelim. Bu 150×150'lik bölge 500×500'lük alana sığacak şekilde enterpolasyonla büyütülür. Aradaki eksik pikseller tahmin edilerek üretilir; kötü bir algoritma kullanılırsa görüntü bozulur.

Görüntüler raster ve vektörel diye ikiye ayrılır. Vektörel görüntülerde ne kadar yakınlaşılırsa yakınlaşılsın bozulma olmaz. Gerçek hayatta çekilen fotoğraflar ise raster görüntüdür ve yakınlaşınca bozulmaları normaldir.

### 1.2 Tanım

Elimizde tablo hâlinde değerler vardır: bir $x$'e karşılık bir $y$, ya da örneğin üç girişli ($a, b, c$) bir çıkışlı bir tablo. Bu tablodan yola çıkarak bir fonksiyon tahmin edilir ve bu fonksiyonla tabloda olmayan bir değer bulunur. Buna ara değer üretimi ya da ara değer bulma denir. Slayttaki tanım şöyledir (ekrandan, 00:10:00):

- Basit olarak enterpolasyon işlemi, tablo hâlinde değerleri verilen bir değişkenin tabloda olmayan bir değerini bulma olarak tanımlanabilir.
- Genel anlamda enterpolasyon, bilinmeyen bir $f(x)$ fonksiyonunun $x_0, x_1, \ldots, x_n$ gibi ayrık noktalarda verilen $f_0, f_1, \ldots, f_n$ değerlerini kullanarak bu fonksiyonun daha basit ve bilinen bir $F(x)$ fonksiyonu ile ifade edilmesidir. Bulunan $F(x)$ fonksiyonuna **enterpolasyon fonksiyonu** denir.
- Bu fonksiyon polinom, üslü bir ifade, trigonometrik fonksiyon veya özel bir fonksiyon olabilir. Genelde enterpolasyon fonksiyonu olarak polinomlar kullanılır. Periyodik değerlerde ise trigonometrik fonksiyonlar tercih edilir.

Burada "bilinmeyen" ile kastedilen, $f(x)$'in kuralının bilinmemesidir; elimizde yalnız $x$'ler ve onlara karşılık gelen $f(x)$ değerleri vardır. Küçük $f$ gerçek fonksiyonu, büyük $F$ tahmin edilen enterpolasyon fonksiyonunu gösterir.

Enterpolasyon yalnız tahmin için kullanılmaz. Elimizde yeterli veri yoksa veri sayısını artırmak için de kullanılır. Buna veri artırımı (data augmentation) denir; "augment" bir şeyi geliştirmek, artırmak anlamındadır.

### 1.3 Hangi Fonksiyonlar Kullanılır?

En çok sevilen fonksiyonlar polinomlardır; sinüs ve kosinüs gibi sinüzoidal fonksiyonlar da sık kullanılır. Logaritmik ya da ters trigonometrik fonksiyonlar da olabilir ama daha az tercih edilir. Polinomların tercih edilme nedeni türevlerinin, integrallerinin ve köklerinin kolay bulunmasıdır. Bu yüzden mümkün olduğunca veri setleri bu fonksiyonlara uydurulmaya çalışılır.

Polinomun derecesine göre adlandırma şöyledir:

- $x$'li (birinci derece) bir fonksiyon: doğrusal (linear) enterpolasyon.
- $x^2$'li bir fonksiyon: kuadratik enterpolasyon.
- $x^3$'lü bir fonksiyon: kübik enterpolasyon.

Hoca, sayısal integralde Simpson yöntemlerinde de ikinci ve üçüncü dereceden polinomların kullanıldığını hatırlattı. Sinüs fonksiyonunun Taylor açılımı yapılırsa $x$, $x^3$, $x^5$ gibi terimler görülür; yani sinüzoidal fonksiyonlar da polinomlarla ilişkilidir. Üstel fonksiyonlar daha çok regresyonda kullanılacaktır, çünkü gerçek hayatta bazı veriler üstel dağılır. Örneğin bir salgında bir kişi bir başkasına, o da bir başkasına hastalığı bulaştırdığında $2^n$ gibi bir artış görülür.

### 1.4 İki Teorem

- **Teorem 1:** $f(x)$ fonksiyonu $[a, b]$ aralığında sürekliyse enterpolasyon fonksiyonu olarak bir polinom kullanılabilir. Bu polinom, gerçek değerlerle üretilen değerler arasındaki fark belli bir $\varepsilon$'un altında kalacak şekilde seçilmelidir.
- **Teorem 2:** $f(x)$ periyodu $2\pi$ olan sürekli bir fonksiyonsa sinüs ve kosinüsler kullanılarak ifade edilir (Fourier serisi). Burada da hata belli bir $\varepsilon$'un altında olmalıdır. Hoca bunun bu dersin konusu olmadığını, yalnızca bilinmesinin yeterli olduğunu söyledi. Dönem boyunca daha çok polinomlar kullanılacaktır.

## 2. Doğrusal Enterpolasyon

### 2.1 Sezgisel Örnek

Girdi olarak $x_1$ ve $x_2$, bunlara karşılık da $f(x_1)$ ve $f(x_2)$ verilmiştir; $f$'in kendisi bilinmez. Hoca şu örneği sordu: $2$'ye $6$, $4$'e $10$ karşılık geliyorsa $3$'e ne karşılık gelir? (ekrandan, 00:15:00)

**Soru:** 3 için 8 olabilir mi? Nasıl tahmin edildi? **Cevap:** Bir öğrenci $2x + 2$ dedi: değerler, $x$'in iki katının iki fazlası gibi görünüyor. Bu iki noktayı sağlar; o zaman $2 \cdot 3 + 2 = 8$ olur. Hoca bunun kesin olmadığını vurguladı: iki noktadan geçen başka fonksiyonlar da olabilirdi. Yapılan iş aslında iki noktası bilinen doğru denklemini kurup tahmin edilecek noktayı bu denklemde kullanmaktır.

Bu iki nokta $a$ ve $b$ olarak alınırsa $[a, b]$ aralığında süreklilik vardır; Teorem 1'e göre polinom kullanılabilir. Doğrusal enterpolasyon yaptığımız için birinci dereceden bir polinom üretiriz.

### 2.2 Eğim Üzerinden Doğru Denklemi

Bir doğru üzerindeki herhangi iki nokta arasındaki eğim aynıdır. Eğim, $y$'lerin farkının $x$'lerin farkına oranıdır. Bilinen iki nokta arasındaki eğim, doğru üzerinde seçilen yeni bir $x_3$ noktası ile bilinen noktalardan biri arasındaki eğime eşittir (ekrandan, 00:15:00):

$$\frac{f(x_2) - f(x_1)}{x_2 - x_1} = \frac{f(x_3) - f(x_1)}{x_3 - x_1}$$

Hoca aynı eşitliği $x_3$ ile $x_2$ arasındaki eğime göre de yazdı:

$$\frac{f(x_2) - f(x_1)}{x_2 - x_1} = \frac{f(x_2) - f(x_3)}{x_2 - x_3}$$

Bu eşitlikte $f(x_1)$, $f(x_2)$, $x_1$, $x_2$ bilinir; $x_3$ girdidir (input); bilinmeyen tek şey $f(x_3)$'tür ve çıktıdır (output). Her şey bilindiği için yerine koymak yeterlidir. Bu, ara değer üretmenin en basit yoludur.

### 2.3 Çok Nokta Olunca: Hangi İkili?

Veri iki noktadan fazlaysa iş karışır. Hoca şu tabloyu verdi (ekrandan, 00:20:00): $x$: 1, 3, 4, 5; $f(x)$: 6, 17, 28, 35. Aranan değer $3.5$'tir. Dört nokta varken hangi ikisine göre doğru kurulacağı belirsizdir.

**Soru:** Böyle bir problemde nasıl bir çözüm önerilebilir? **Cevap:** Bir öğrenci farklı noktalara göre doğrular kurup karşılaştırmayı, bir başkası ortalama almayı önerdi. Hoca, iki noktası bilinen doğru denklemi için dört noktanın ikili kombinasyonu kadar, yani $\binom{4}{2} = 6$ farklı durum olduğunu söyledi: 1-3, 1-4, 1-5, 3-4, 3-5, 4-5. Bu kadar doğru üretip ortalamalarını almak da bir çözümdür.

### 2.4 Parçalı Fonksiyon: Spline Enterpolasyonu

Daha iyi bir çözüm parçalı (piecewise) fonksiyon kullanmaktır. Spline Türkçeye "şerit" diye çevrilmiştir. 1'den 3'e bir doğru, 3'ten 4'e başka bir doğru, 4'ten 5'e başka bir doğru kurulur. $3.5$, 3 ile 4 arasına düştüğü için o aralığın doğrusu kullanılır. 1'den 5'e kurulan tek bir doğru, 3-4 arasındaki doğrudan çok farklı olabilir; çünkü eğimleri farklıdır. Dolayısıyla aranan nokta hangi aralıktaysa o aralığa ait parça kullanılır.

Tanımdaki "özel fonksiyon" ifadesi genellikle böyle parçalı fonksiyonları kasteder. Doğrusal parçalarla yapılırsa doğrusal spline (linear spline), kübik parçalarla yapılırsa kübik spline, kuadratik parçalarla yapılırsa kuadratik spline enterpolasyonu denir. Bunların türev koşullarından gelen başka ayrıntıları da vardır; derste yalnız fikir verildi.

### 2.5 Örnek: Aynı Noktanın İki Farklı İkiliyle Tahmini

Slayttaki örnek (ekrandan, 00:25:00): Bir $f(x)$ fonksiyonu için bazı değerler verilmiştir.

| $x$ | $f(x)$ |
|---|---|
| −2 | −0.909297 |
| −1 | −0.841471 |
| 0 | 0 |
| 1 | 0.841471 |
| 3 | 0.141120 |
| 4 | −0.756802 |
| 6 | −0.279415 |

a) $f(2)$ değerini $x = 1$ ve $x = 3$ kullanarak doğrusal enterpolasyonla bulunuz.

$$\frac{f(3) - f(1)}{3 - 1} = \frac{f(2) - f(1)}{2 - 1} \;\Rightarrow\; \frac{0.141120 - 0.841471}{2} = \frac{f(2) - 0.841471}{1}$$

$$f(2) = 0.841471 - 0.3501755 = 0.4912955$$

Hoca, bulunan değerin iki noktanın değerleri arasında kaldığını ve bunun ilk haftalarda görülen ara değer teoremini hatırlattığını belirtti.

b) $f(2)$ değerini $x = -2$ ve $x = 6$ kullanarak doğrusal enterpolasyonla bulunuz.

$$\frac{f(6) - f(-2)}{6 - (-2)} = \frac{f(2) - f(6)}{2 - 6}$$

Derste sayısal sonuç hesaplanmadı; "içler dışlar çarpımı yapılarak bulunur" denildi. Yerine koyunca (ara adım eklendi): eğim $\frac{-0.279415 + 0.909297}{8} = 0.07873525$, $f(2) = -0.279415 + (2 - 6)(0.07873525) \approx -0.594356$.

> **Ek bilgi (derste anlatılmadı):** Tablodaki değerler $\sin x$ fonksiyonunun değerleriyle aynıdır (örneğin $\sin 1 = 0.841471$, $\sin 3 = 0.141120$). Gerçek değer $\sin 2 \approx 0.909297$'dir. Yakın noktalarla yapılan (a) tahmini gerçek değere daha yakındır; birbirinden uzak noktalarla yapılan (b) tahmini işaret bile tutmaz. Bu, doğrusal enterpolasyonda aranan noktaya yakın noktaları seçmenin önemini gösterir.

### 2.6 Doğru Denklemini Harfli Kurmak

Doğrusal enterpolasyon daha sistematik bir biçimde de yapılabilir. Doğru $F(x) = Ax + B$ formundadır. Veri setinden iki nokta $a$ ve $b$ alınıp yerine konunca iki bilinmeyenli iki denklem elde edilir:

$$A\,a + B = f(a), \qquad A\,b + B = f(b)$$

Taraf tarafa çıkarılınca $B$'ler gider: $A(a - b) = f(a) - f(b)$, yani $A = \frac{f(a) - f(b)}{a - b}$. Benzer şekilde denklemler uygun sayılarla çarpılıp toplanırsa $B$ bulunur.

**Soru:** Bu biraz önceki yöntemle aynısı değil mi? **Cevap:** Evet, aynısıdır; yine iki nokta seçilir. Ancak bu yol daha sistematiktir ve ikinci dereceye genelleştirilebilir. Hoca bu yaklaşımın birazdan farklı bir yerde kullanılacağını, bu yüzden en basit hâliyle gösterdiğini söyledi.

## 3. Eğrisel (Kuadratik) Enterpolasyon

### 3.1 Birinci Yol: Denklem Sistemi

$Ax^2 + Bx + C$ gibi bir fonksiyon üretmek istersek üç noktaya ihtiyaç vardır. Elimizde $(x_0, y_0)$, $(x_1, y_1)$, $(x_2, y_2)$ tablo hâlinde verilmiştir. Bunlar polinomda yerine konur:

$$A x_0^2 + B x_0 + C = y_0, \quad A x_1^2 + B x_1 + C = y_1, \quad A x_2^2 + B x_2 + C = y_2$$

Bilinmeyenler yalnız $A$, $B$, $C$'dir. Böylece iş, üç bilinmeyenli doğrusal denklem sisteminin çözümüne dönüşür. Bunun için doğrusal denklem sistemlerinde görülen yöntemler (Cramer kuralı, Gauss yöntemleri vb.) kullanılabilir. Bu tür yöntemlere eğrisel enterpolasyon yöntemleri denir; kuadratik enterpolasyon bunlardan biridir ve doğrusala göre daha hassas sonuç verir.

### 3.2 İkinci Yol: Doğrudan Formül

İkinci yol, katsayıları doğrudan veren bir formüldür (ekrandan, 00:30:00):

$$f(x) = b_0 + b_1(x - x_0) + b_2(x - x_0)(x - x_1)$$

Bu ifade açılırsa yine $x^2$'li, $x$'li ve sabit terimli ikinci dereceden bir polinomdur. Formülde $x_2$ doğrudan görünmez; yalnız $x_0$ ve $x_1$ kullanılır. Katsayılar şöyle bulunur:

- $b_0$: $x$ yerine $x_0$ konursa ikinci ve üçüncü terim sıfır olur, geriye $b_0 = f(x_0)$ kalır.
- $b_1$: $x$ yerine $x_1$ konursa üçüncü terim sıfır olur; $b_0$ bilindiği için $b_1 = \dfrac{f(x_1) - f(x_0)}{x_1 - x_0}$ bulunur.
- $b_2$: $x$ yerine $x_2$ konur; $b_0$ ve $b_1$ bilindiği için $b_2$ yalnız bırakılır:

$$b_2 = \frac{\dfrac{f(x_2) - f(x_1)}{x_2 - x_1} - \dfrac{f(x_1) - f(x_0)}{x_1 - x_0}}{x_2 - x_0}$$

Bu yolun avantajı, denklem sistemi çözmek yerine hazır bir formüle değer koymaktır. Hoca, üç bilinmeyenli denklem sistemini çözmenin algoritmik olarak $O(n^2)$ maliyetli olduğunu, formülde ise yalnızca yerine koyma yapıldığı için karmaşıklık gerektiren bir şey olmadığını söyledi.

> **Ders sonrası not:** Hoca denklem sistemi çözümünün maliyetini $O(n^2)$ olarak verdi. Gauss eliminasyonu gibi doğrudan yöntemlerin maliyeti genel olarak $O(n^3)$'tür; ana fikir (hazır formülün denklem sistemi çözmekten ucuz olması) değişmez.

### 3.3 Örnek

Slayttaki örnek (ekrandan, 00:35:00): $(1, -2)$, $(2, -1)$ ve $(3, 4)$ noktaları veriliyor. Bu noktaları kullanarak eğrisel enterpolasyon metodu ile $x = 2.5$ değerine karşılık gelen $y$ değerini bulunuz.

Noktalar $(x_0, y_0) = (1, -2)$, $(x_1, y_1) = (2, -1)$, $(x_2, y_2) = (3, 4)$ olarak adlandırılır:

$$f(x) = b_0 + b_1(x - 1) + b_2(x - 1)(x - 2)$$

- $b_0 = f(x_0) = -2$
- $b_1 = \dfrac{-1 - (-2)}{2 - 1} = 1$
- $b_2 = \dfrac{\frac{4 - (-1)}{3 - 2} - \frac{(-1) - (-2)}{2 - 1}}{3 - 1} = \dfrac{5 - 1}{2} = 2$

$$f(x) = -2 + x - 1 + 2(x^2 - 3x + 2) = 2x^2 - 5x + 1$$

$$f(2.5) = 2(6.25) - 12.5 + 1 = 1$$

### 3.4 Daha Yüksek Dereceler ve Sorun

Aynı mantık üçüncü, dördüncü dereceye de uygulanabilir; ama $n$. dereceden bir polinom için $n+1$ bilinmeyenli denklem sistemi çözmek gerekir ve bu zordur. Ayrıca örneğin yüz nokta varken hangi üçlülerin seçileceği belli değildir. Yine spline fikri kullanılabilir: noktalar $x$'e göre sıralanır, ardışık üçlülerden parça parça eğriler kurulur (ilk üç noktadan bir eğri, sonraki üçlüden bir eğri; uçlar ortak olacak şekilde 3 noktaya 1, 5 noktaya 2, 7 noktaya 3 eğri). Yüz nokta için otuz kadar ayrı model üretmek gerekir; bu da zahmetlidir. Gregory-Newton yöntemi bu fikri, verinin genel dağılımına göre sonlu farkları kullanarak genelleştirir.

## 4. Gregory-Newton Enterpolasyonu

### 4.1 Genel Formül

Gregory-Newton enterpolasyon fonksiyonu, eşit aralıklı veriler için sonlu fark tablosunu kullanır (ekrandan, 00:40:00):

$$F(x) = f_0 + \sum_{i=1}^{n} \binom{k}{i} \Delta^i f_0, \qquad k = \frac{x - x_0}{h}$$

Burada $h$, ardışık $x$ değerleri arasındaki artış miktarıdır. $\Delta f_0$, $\Delta^2 f_0$, $\Delta^3 f_0$ ise ileri fark tablosunda birinci, ikinci, üçüncü fark sütunlarının ilk değerleridir. Binom katsayısı $\binom{k}{i} = \frac{k(k-1)\cdots(k-i+1)}{i!}$ şeklinde açılır. Toplam açılırsa:

$$F(x) = f_0 + \frac{k}{1!}\Delta f_0 + \frac{k(k-1)}{2!}\Delta^2 f_0 + \frac{k(k-1)(k-2)}{3!}\Delta^3 f_0 + \cdots + \frac{k(k-1)\cdots(k-n+1)}{n!}\Delta^n f_0$$

Hoca, $k$ sabit olduğu için kod yazarken katsayıların baştan hesaplanabileceğini söyledi.

### 4.2 Formülün Düzenlenmesi

$k$ yerine $\frac{x - x_0}{h}$ konur. İkinci terimdeki $k - 1$ ifadesinde payda eşitlenirse $\frac{x - x_0 - h}{h}$ elde edilir; üçüncüde $\frac{x - x_0 - 2h}{h}$ gelir. $h$'ler paydaya indirilir (ekrandan, 00:40:00):

$$F(x) = f_0 + \frac{x - x_0}{h}\Delta f_0 + \frac{x - x_0}{h}\cdot\frac{x - x_0 - h}{h}\cdot\frac{\Delta^2 f_0}{2!} + \frac{x - x_0}{h}\cdot\frac{x - x_0 - h}{h}\cdot\frac{x - x_0 - 2h}{h}\cdot\frac{\Delta^3 f_0}{3!} + \cdots$$

Eşit aralıklı verilerde $x_0 + h = x_1$, $x_0 + 2h = x_2$ olduğu için $x - x_0 - h = x - x_1$, $x - x_0 - 2h = x - x_2$ yazılabilir. Böylece en genel ve en kullanışlı hâl:

$$F(x) = f_0 + \frac{x - x_0}{h}\Delta f_0 + \frac{(x - x_0)(x - x_1)}{h^2}\cdot\frac{\Delta^2 f_0}{2!} + \frac{(x - x_0)(x - x_1)(x - x_2)}{h^3}\cdot\frac{\Delta^3 f_0}{3!} + \cdots$$

Üç $h$ çarpılınca $h^3$, iki $h$ çarpılınca $h^2$ gelir. Dördüncü terim $h^4$ ve $4!$ ile devam eder.

$h = 1$ ve $x_0 = 0$ alınırsa formül sadeleşir:

$$F(x) = f_0 + x\,\Delta f_0 + \frac{x(x-1)}{2!}\Delta^2 f_0 + \frac{x(x-1)(x-2)}{3!}\Delta^3 f_0 + \cdots$$

Hoca bunun genişletilmiş bir Taylor açılımına benzediğini, yalnızca türevler yerine sonlu fark parametrelerinin geldiğini söyledi.

> **Hocanın vurgusu:** Bu formül ezberlenmelidir. Ezberlenecek çok bir şey yoktur; en genel hâli ($h$ ve $x_0$ içeren) bilinirse $x_0 = 0$, $h = 1$ koyarak sade hâli elde edilir.

Ayrıca hoca, verilen noktaların arasındaki (örneğin 0 ile 6 arasındaki) bir değerin tahminine enterpolasyon, aralığın dışındaki (0'dan küçük veya 6'dan büyük) bir değerin tahminine ekstrapolasyon dendiğini belirtti. Aynı yöntemler kullanılır ama ekstrapolasyonun ayrıca dikkat edilmesi gereken yanları vardır.

### 4.3 Örnek: $x_0 = 0$, $h = 1$

Slayttaki örnek (ekrandan, 00:45:00):

| $x$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| $f(x)$ | −4 | −2 | 14 | 62 | 160 | 326 | 578 |

Burada $x_0 = 0$, $h = 1$'dir. Önce ileri fark tablosu kurulur: $\Delta f_i = f_{i+1} - f_i$ (ekrandan, 00:50:00):

- $\Delta f$: $-2-(-4) = 2$, $14-(-2) = 16$, $62-14 = 48$, $160-62 = 98$, $326-160 = 166$, $578-326 = 252$
- $\Delta^2 f$: 14, 32, 50, 68, 86 (ara adım eklendi)
- $\Delta^3 f$: 18, 18, 18, 18 (ara adım eklendi)
- $\Delta^4 f$: 0

Üçüncü farkta sütun sabitlenir, dördüncü fark sıfırdır. Hoca bunun verinin $x^3$'ten öteye geçmediğini gösterdiğini söyledi; değişim bir yerden sonra sabit kalır.

Formülde yerine konur: $f_0 = -4$, $\Delta f_0 = 2$, $\Delta^2 f_0 = 14$, $\Delta^3 f_0 = 18$:

$$F(x) = -4 + x\cdot\frac{2}{1!} + x(x-1)\cdot\frac{14}{2!} + x(x-1)(x-2)\cdot\frac{18}{3!}$$

$$F(x) = -4 + 2x + 7(x^2 - x) + 3(x^3 - 3x^2 + 2x) = 3x^3 - 2x^2 + x - 4$$

Kontrol: $F(5) = 3\cdot 125 - 2\cdot 25 + 5 - 4 = 375 - 50 + 5 - 4 = 326$, tablodaki değerle aynıdır (ekrandan, 00:50:00).

> **Hocanın vurgusu:** Sonlu farklar doğru hesaplandıysa tablodaki her değer bu polinomda aynen çıkar. Fark tablosunda bir çıkarmada küçük bir hata yapılırsa bu hata ileri sütunlara yayılır ve doğru sonuca ulaşılamaz.

**Soru:** Soruda $x_0 = 0$ değil de $2$ verilseydi birinci ileri fark değeri olarak başka bir değer mi girecekti? **Cevap:** $x_0$ zaten verilen veriden okunur; tablonun ilk $x$ değeri $x_0$, ardışık $x$'ler arasındaki fark da $h$'dir. Soru ayrıca $x_0$ vermez.

### 4.4 Örnek: $x_0 = 2$, $h = 2$

Bu örnekte $x_0$ sıfır değil, $h$ de bir değildir; formülün en genel hâli kullanılır. Fark tablosu hesaplanınca $f_0 = 10$, $\Delta f_0 = 40$, $\Delta^2 f_0 = 32$ bulunur; üçüncü fark sıfırdır (derste sözlü, 00:50:02-00:51:43).

<!-- BELİRSİZ: Bu örneğin tablosu karelerde görünmüyor. f0, ilk farklar ve kontrol değerleri altyazıdan alındı; x = 2, 4, 6, 8, 10 için f = 10, 50, 122, 226, 362 tablosuyla tutarlı oldukları python ile doğrulandı. -->

$$F(x) = 10 + \frac{x - 2}{2}\cdot 40 + \frac{(x - 2)(x - 4)}{2^2}\cdot\frac{32}{2!} + \frac{(x-2)(x-4)(x-6)}{2^3}\cdot\frac{0}{3!}$$

Son terim sıfır çarpanı yüzünden tamamen gider; yazmaya gerek yoktur. Ders sırasında hoca birinci farkı önce "on" diye okudu, bir öğrencinin uyarısıyla "kırk" olarak düzeltti.

$$F(x) = 10 + 20(x - 2) + 4(x^2 - 6x + 8) = 4x^2 - 4x + 2$$

Kontrol: $F(8) = 256 - 32 + 2 = 226$; $F(10) = 400 - 40 + 2 = 362$. Hoca, bir şey ezberlenecekse bu en genel hâlin ezberlenmesini önerdi.

**Soru:** Formülde $\Delta^2 f_0$ neden $2!$'e bölünüyor? **Cevap:** Gregory-Newton formülünün başındaki katsayı $\binom{k}{i}$ binom katsayısıdır; bu katsayı açılınca paydada $i!$ gelir. Bu yüzden ikinci fark $2!$'e, üçüncü fark $3!$'e bölünür.

## 5. Değişken Dönüşümü ile Gregory-Newton

### 5.1 Neden Gerekli?

Şimdiye kadar $h$ sabitti. $x$ değerleri sabit adımla artmıyorsa (örneğin −1'den 0'a 1, 0'dan 3'e 3, 3'ten 8'e 5, 8'den 15'e 7 artıyorsa) Gregory-Newton doğrudan uygulanamaz. Bu durumda ek bir değişken tanımlanır: $z$, $x$'i etkilesin; $x$ de $f(x)$'i etkilesin. $z$ değerleri sıfırdan başlayıp birer birer artacak şekilde seçilir (0, 1, 2, 3, ...), çünkü en basit formül $x_0 = 0$, $h = 1$ olan formüldür.

Adımlar:

- $z$ ile $x$ arasındaki ilişki $x = g(z)$, $x$ sütununun fark tablosu kullanılarak Gregory-Newton ile bulunur ve $z$ yalnız bırakılır.
- $f$ değerleri $z$'ye göre Gregory-Newton ile yazılır. Bu, $z$'ye bağlı **ara enterpolasyon formülüdür**.
- En sonda $z$ yerine $x$ cinsinden ifadesi konur.

### 5.2 Örnek

Slayttaki örnek: değişken dönüşümü yapılarak ayrık noktaların eşit aralıklı yapılması (ekrandan, 00:55:00).

| $x$ | $f(x)$ | $\Delta f$ | $\Delta^2 f$ | $\Delta^3 f$ | $\Delta^4 f$ |
|---|---|---|---|---|---|
| −1 | 2 | −1 | 10 | 36 | 24 |
| 0 | 1 | 9 | 46 | 60 | 24 |
| 3 | 10 | 55 | 106 | 84 | |
| 8 | 65 | 161 | 190 | | |
| 15 | 226 | 351 | | | |
| 24 | 577 | | | | |

Önce $z$ ile $x$ ilişkisi:

| $z$ | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| $x$ | −1 | 0 | 3 | 8 | 15 | 24 |

$\Delta x$: 1, 3, 5, 7, 9; $\Delta^2 x$: 2, 2, 2, 2; üçüncü fark sıfırdır. $h = 1$ ve başlangıç $z = 0$ olduğu için:

$$x = x_0 + z\,\Delta x_0 + \frac{z(z-1)}{2!}\Delta^2 x_0 = -1 + z + \frac{z^2 - z}{2}\cdot 2 = z^2 - 1$$

Buradan $z = \mp\sqrt{x + 1}$ bulunur (ekrandan, 01:00:00).

Sonra $f$ değerleri $z$'ye göre yazılır. Katsayılar fark tablosunun ilk satırıdır: $f_0 = 2$, $\Delta f_0 = -1$, $\Delta^2 f_0 = 10$, $\Delta^3 f_0 = 36$, $\Delta^4 f_0 = 24$:

$$f(z) = 2 - z + 10\frac{z(z-1)}{2!} + 36\frac{z(z-1)(z-2)}{3!} + 24\frac{z(z-1)(z-2)(z-3)}{4!}$$

Sadeleştirilince ara enterpolasyon formülü (ekrandan, 01:00:00):

$$f(z) = z^4 - 2z^2 + 2$$

$z = \mp\sqrt{x+1}$ yerine konur:

$$f(x) = \left(\mp\sqrt{x+1}\right)^4 - 2\left(\mp\sqrt{x+1}\right)^2 + 2 = (x+1)^2 - 2(x+1) + 2 = x^2 + 1$$

Dördüncü ve ikinci kuvvetler alındığı için işaretin artı ya da eksi olması sonucu değiştirmez. Sonuç $F(x) = x^2 + 1$'dir (ekrandan, 01:05:00). Kontrol: $8^2 + 1 = 65$, $15^2 + 1 = 226$, $24^2 + 1 = 577$.

Hoca, bu örnekte artışların 1, 3, 5, 7 gibi belli bir düzende gittiğini; düzensiz giden durumlarda tablonun ve formülün çok uzayacağını belirtti.

### 5.3 Örnek: Eşit Aralıklı Veride İki Yol

Hoca, $h$ sabit olsa bile değişken dönüşümünün uygulanabileceğini ikinci bir örnekle gösterdi (derste sözlü, 01:00:40-01:04:08). $x$: 2, 4, 6, 8, 10 değerlerine $z$: 0, 1, 2, 3, 4 karşılık getirilir. $f$ fark tablosundan $f_0 = 3$, $\Delta f_0 = 4$, $\Delta^2 f_0 = 8$ bulunur, daha fazla fark yoktur.

<!-- BELİRSİZ: Bu örneğin f tablosu karelerde görünmüyor; değerler altyazıdan alındı. -->

**Soru:** $z$ neden sıfırdan başlatıldı? **Cevap:** Sıfırdan başlamak en kolay olanıdır; istenirse başka bir değerden de başlanabilir.

**Birinci yol (değişken dönüşümü):** $x$'in farkları hep 2 olduğu için $x = 2 + 2z$, yani $z = \frac{x - 2}{2}$.

$$f(z) = 3 + 4z + 8\frac{z(z-1)}{2!} = 4z^2 + 3$$

$$f(x) = 4\left(\frac{x-2}{2}\right)^2 + 3 = (x-2)^2 + 3 = x^2 - 4x + 7$$

**İkinci yol (genel formül, $x_0 = 2$, $h = 2$):**

$$F(x) = 3 + \frac{x - 2}{2}\cdot 4 + \frac{(x-2)(x-4)}{2^2}\cdot\frac{8}{2!} = 3 + 2x - 4 + (x^2 - 6x + 8) = x^2 - 4x + 7$$

İki yol aynı sonucu verir. Bu fonksiyona 3, 3.5, 5 gibi istenen değer konarak ara değer üretilebilir.

## 6. Lagrange Enterpolasyonu

### 6.1 Fikir

Değişken dönüşümünde artışlar düzensiz olursa fark tablosu ve dolayısıyla denklemler uzar. Çok sayıda ayrık noktanın olduğu ve noktalar arasındaki aralıkların eşit olup olmadığına bakmaksızın kullanılabilecek genel yöntem Lagrange enterpolasyonudur (ekrandan, 01:20:00):

$$g(x) = \sum_{i=0}^{n} L_i(x)\, y_i, \qquad L_i(x) = \prod_{\substack{j=0 \\ j \ne i}}^{n} \frac{x - x_j}{x_i - x_j}$$

Açılırsa $g(x) = L_0(x)\,y_0 + L_1(x)\,y_1 + L_2(x)\,y_2 + \cdots$ olur. $y_i$'ler bilinen katsayılardır; bulunması gereken $L_i(x)$ polinomlarıdır.

$j \ne i$ şartı paydanın sıfır olmasını önler: $j = i$ olsaydı payda $x_i - x_i = 0$ olurdu. Payda hep $x_i$'den diğer $x_j$'lerin çıkarılmasıyla, pay ise $x$'ten diğer $x_j$'lerin çıkarılmasıyla oluşur. Hoca, $L_i$ içinde bir döngü, toplam için bir döngü daha olacağını; algoritmik karmaşıklığın biraz fazla olsa da kodlamanın kolay olduğunu söyledi. Hoca bunun da aslında sistematik bir eğim hesabına benzediğini belirtti.

### 6.2 Örnek: Üç Nokta

Slayttaki örnek (ekrandan, 01:20:00): Bir $y = f(x)$ fonksiyonunun $x_i$'ler için $y_i$ değerleri şöyle olsun:

| $i$ | $x_i$ | $y_i$ |
|---|---|---|
| 0 | 0 | −5 |
| 1 | 1 | 1 |
| 2 | 3 | 25 |

$n = 2$'dir. $L_0(x)$, $L_1(x)$, $L_2(x)$ bulunacak ve sırasıyla −5, 1 ve 25 ile çarpılacaktır.

$$L_0(x) = \frac{x - x_1}{x_0 - x_1}\cdot\frac{x - x_2}{x_0 - x_2} = \frac{x - 1}{0 - 1}\cdot\frac{x - 3}{0 - 3} = \frac{1}{3}(x - 1)(x - 3)$$

$$L_1(x) = \frac{x - x_0}{x_1 - x_0}\cdot\frac{x - x_2}{x_1 - x_2} = \frac{x - 0}{1 - 0}\cdot\frac{x - 3}{1 - 3} = -\frac{1}{2}(x^2 - 3x)$$

$L_2(x)$'in açık hâli altyazıda tam okunmuyor; aynı kuralla (ara adım eklendi):

$$L_2(x) = \frac{x - x_0}{x_2 - x_0}\cdot\frac{x - x_1}{x_2 - x_1} = \frac{x - 0}{3 - 0}\cdot\frac{x - 1}{3 - 1} = \frac{1}{6}(x^2 - x)$$

$$g(x) = -5\,L_0(x) + 1\cdot L_1(x) + 25\,L_2(x)$$

Sadeleştirilince (ara adım eklendi, python ile doğrulandı):

$$g(x) = -\frac{5}{3}(x^2 - 4x + 3) - \frac{1}{2}(x^2 - 3x) + \frac{25}{6}(x^2 - x) = 2x^2 + 4x - 5$$

Kontrol: $g(0) = -5$, $g(1) = 1$, $g(3) = 25$.

### 6.3 Örnek: Dört Nokta, Düzensiz Aralık

Veri sayısı artırıldığında (ekrandan, 01:35:00):

| $i$ | $x_i$ | $y_i$ |
|---|---|---|
| 0 | 3 | 1 |
| 1 | 7 | −8 |
| 2 | 15 | −22 |
| 3 | 22 | −9 |

$i$ sütunu girdiyle ilgili değildir, yalnızca satır numarasıdır. Artışlar 4, 8, 7'dir; hiçbir düzen yoktur. $n = 3$ olduğu için $g(x) = \sum_{i=0}^{3} L_i(x)\,y_i$:

$$L_0(x) = \frac{x - x_1}{x_0 - x_1}\cdot\frac{x - x_2}{x_0 - x_2}\cdot\frac{x - x_3}{x_0 - x_3} = -\frac{1}{912}(x - 7)(x - 15)(x - 22)$$

Payda: $(3-7)(3-15)(3-22) = (-4)(-12)(-19) = -912$.

$$L_1(x) = \frac{x - x_0}{x_1 - x_0}\cdot\frac{x - x_2}{x_1 - x_2}\cdot\frac{x - x_3}{x_1 - x_3} = \frac{1}{480}(x - 3)(x - 15)(x - 22)$$

$$L_2(x) = \frac{x - x_0}{x_2 - x_0}\cdot\frac{x - x_1}{x_2 - x_1}\cdot\frac{x - x_3}{x_2 - x_3} = -\frac{1}{672}(x - 3)(x - 7)(x - 22)$$

$$L_3(x) = \frac{x - x_0}{x_3 - x_0}\cdot\frac{x - x_1}{x_3 - x_1}\cdot\frac{x - x_2}{x_3 - x_2} = \frac{1}{1995}(x - 3)(x - 7)(x - 15)$$

Paydadaki düzen: $L_0$ için paydada hep $x_0$ vardır ve ondan $x_1$, $x_2$, $x_3$ sırayla çıkarılır; payda ise $x$'ten $x_0$ dışındaki bütün $x_j$'ler çıkarılır. $L_1$ için paydada hep $x_1$ vardır, vb.

$$g(x) = 1\cdot L_0(x) - 8\,L_1(x) - 22\,L_2(x) - 9\,L_3(x)$$

Bu ifade oldukça uzundur. Derste $x = 4$ ya da $x = 10$ gibi değerler yerine konarak tahmin yapılabileceği söylendi. Python ile hesaplanınca (ara adım eklendi): $g(4) \approx -1.0297$, $g(10) \approx -14.9737$.

> **Ders sonrası not:** Hoca $x = 4$ için "bu bir interpolasyon değil, aslında ekstrapolasyon yapıyoruz" dedi. $4$, verilen $[3, 22]$ aralığının içinde olduğu için bu bir enterpolasyondur; ekstrapolasyon aralığın dışındaki bir değer (örneğin $x < 3$ veya $x > 22$) için yapılır.

Hoca, Lagrange enterpolasyonunun daha genelleştirilmiş ve doğrudan kodlanması daha kolay bir yöntem olduğunu söyledi.

## 7. Python Kaynakları ve Grafik Araçları

Hoca, enterpolasyonun iki boyutlu görüntüler üzerinde de yapılabildiğini ve konuyla ilgili ek araştırmalar yapılabileceğini belirterek bazı kaynaklar gösterdi.

- **SciPy:** Python'daki SciPy kütüphanesi doğrusal, kübik, kübik spline ve monoton kübik spline gibi enterpolasyon fonksiyonlarını hazır sağlar. Gösterilen örnekte orijinal $x$, $y$ verisi ve bunlardan geçen farklı enterpolasyon eğrileri karşılaştırılıyordu.
- **Enterpolasyonun temel özelliği:** Enterpolasyon fonksiyonu, belirlenen (verilen) noktaların üzerinden geçmek zorundadır. Aradaki noktalarda gerçek fonksiyonla aynı olmak zorunda değildir.
- **Bir üniversitenin açık "Python Numerical Methods" kitabı:** Önce Python temellerini, sonra sayısal analiz konularını anlatır (ekrandan, 01:30:00). Doğrusal enterpolasyon bölümünde örneğin $x$: 0, 1, 2 verisine doğru uydurulup $x = 1.5$ tahmin ediliyor. Lagrange bölümünde temel polinomlar adım adım hesaplanıyor, katsayılarla çarpılıp toplanıyor; ayrıca SciPy'nin hazır fonksiyonuyla tek satırda yapılıyor:

```python
from scipy.interpolate import lagrange
f = lagrange(x, y)
```

- Aynı kaynakta Newton polinom enterpolasyonu (doğrusal ve kuadratik enterpolasyonun sonlu farklarla genelleştirilmiş hâli), kök bulma (ikiye bölme, Newton-Raphson), sayısal türev ve sayısal integral (Riemann, yamuk, Simpson) bölümleri de vardır. Hoca, ödev yaparken ve diğer konularda bu kaynakları karıştırmanın faydalı olacağını söyledi.
- **Desmos:** Grafik çizdirmek için kullanılabilir. Değişken ve ifade tanımlanır (örneğin $x^3$'lü bir polinom, üstel bir bileşen, logaritma eklenerek); grafiğin sıfırı kestiği noktalar görülerek bulunan kökler kontrol edilebilir.

## 8. Kök Bulma Programlarında Durma Koşulu ve Fonksiyon Gösterimi

Dersin sonundaki sorularda kök bulma algoritmalarının programlanmasıyla ilgili teknik noktalar konuşuldu.

**Soru:** İkiye bölme (bisection) yönteminde durma koşullarının da kodlanması gerekiyor mu? **Cevap:** Durma koşulu sağlanmalıdır. Kullanıcıdan "kaç iterasyon çalışsın" diye sabit bir sayı istenmemelidir. Önerilen kriter: kullanıcıdan bir $\varepsilon$ (örneğin $0.0001$) alınır; $(n+1)$. iterasyondaki kök ile $n$. iterasyondaki kök arasındaki farkın mutlak değeri bu $\varepsilon$ ile karşılaştırılır:

$$|x_{n+1} - x_n| < \varepsilon$$

Bu koşul sağlanınca algoritma durdurulur. Hem doğrusal olmayan denklemlerin kökünü bulmada hem de doğrusal denklem sistemlerinin iteratif çözümünde bu kriter kullanılabilir. Önemli olan, köke yaklaşıldığını gösteren bir fark ölçüsü kullanmaktır (ekranda bu koşul $|x_{n+1} - x_n| < \varepsilon$ olarak yazıldı, ekrandan, 01:35:00).

**Soru:** Fonksiyonu tutmak için yapı (struct) kullanmak gerekli mi? **Cevap:** Basit bir polinom dizilerle ya da matrislerle tutulabilir; ama sinüs, kosinüs, logaritma, üstel gibi terimler bu şekilde modellenemez ve dinamik bellek kullanımı da sınırlı kalır. Kullanıcıdan alınan fonksiyon metni (örneğin logaritma, üstel ve trigonometrik terimler içeren bir ifade) ayrıştırılırken (parse) her terim türü için yapılar oluşturulup bunlara atanmalıdır. Fonksiyon bu şekilde tutulursa herhangi bir $x$ için değeri hesaplamak (evaluate) ve kök bulma adımları kolaylaşır. Önce bu tasarım yapılmalıdır.

**Soru:** Fonksiyon yazım biçimi (sözdizimi) belli mi? **Cevap:** Belirlenmiş bir sözdizimi vardır: logaritmanın tabanı alt çizgiyle, üs şapka (`^`) işaretiyle yazılır; sinüs gibi fonksiyonların argümanı parantez içinde verilir. Belirsizliği önlemek için her parça parantez içine alınabilir. Ekranda örnek olarak şu ifade yazıldı (ekrandan, 01:40:00):

```text
F(x) = Log_(x)_(5x)^(2x) + sin(e^(5x))
```

**Soru:** Newton-Raphson'da analitik türev mi kullanılmalı? **Cevap:** Analitik türev de sayısal türev de kullanılabilir. Karmaşık bir fonksiyonun türevini kullanıcıdan almak kolay değildir; bu durumda sayısal türev kullanılabilir. İki seçenek sunulabilir: analitik türev seçilirse türev kullanıcıdan alınır, diğer seçenekte sayısal türev hesaplanır. Bir öğrenci türevi sembolik olarak programın kendisinin hesapladığını söyledi; hoca, bütün fonksiyon türlerini destekliyorsa bunun çok iyi bir çözüm olduğunu belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): $x$: −2, −1, 0, 1, 3, 4, 6 için $f(x)$: −0.909297, −0.841471, 0, 0.841471, 0.141120, −0.756802, −0.279415 veriliyor. a) $f(2)$ değerini $x = 1$ ve $x = 3$ kullanarak doğrusal enterpolasyon metodu ile bulunuz. b) $f(2)$ değerini $x = -2$ ve $x = 6$ kullanarak doğrusal enterpolasyon metodu ile bulunuz.

> **Çözüm (a, derste verildi):** $\frac{0.141120 - 0.841471}{2} = \frac{f(2) - 0.841471}{1}$, $f(2) = 0.4912955$.

> **Çözüm (b, derste verilmedi):** $\frac{-0.279415 - (-0.909297)}{8} = \frac{f(2) - (-0.279415)}{2 - 6}$; eğim $0.07873525$, $f(2) = -0.279415 - 4(0.07873525) \approx -0.594356$ (python ile doğrulandı).

**Soru 2** (ekrandan, 00:35:00): $(1, -2)$, $(2, -1)$ ve $(3, 4)$ noktaları veriliyor. Bu noktaları kullanarak eğrisel enterpolasyon metodu ile $x = 2.5$ değerine karşılık gelen $y$ değerini bulunuz.

> **Çözüm (derste verildi):** $b_0 = -2$, $b_1 = 1$, $b_2 = 2$; $f(x) = 2x^2 - 5x + 1$; $f(2.5) = 1$.

**Soru 3** (ekrandan, 00:45:00): $x$: 0, 1, 2, 3, 4, 5, 6 için $f(x)$: −4, −2, 14, 62, 160, 326, 578 veriliyor. Gregory-Newton enterpolasyon fonksiyonunu bulunuz.

> **Çözüm (derste verildi):** $\Delta f_0 = 2$, $\Delta^2 f_0 = 14$, $\Delta^3 f_0 = 18$; $F(x) = -4 + 2x + 7x(x-1) + 3x(x-1)(x-2) = 3x^3 - 2x^2 + x - 4$; $F(5) = 326$.

**Soru 4** (ekrandan, 00:55:00): $x$: −1, 0, 3, 8, 15, 24 için $f(x)$: 2, 1, 10, 65, 226, 577 veriliyor. Değişken dönüşümü yaparak enterpolasyon fonksiyonunu bulunuz.

> **Çözüm (derste verildi):** $x = z^2 - 1$, $z = \mp\sqrt{x+1}$; $f(z) = z^4 - 2z^2 + 2$; $F(x) = x^2 + 1$.

**Soru 5** (ekrandan, 01:20:00): $x_i$: 0, 1, 3 için $y_i$: −5, 1, 25 veriliyor. Lagrange enterpolasyon fonksiyonunu bulunuz.

> **Çözüm (derste $L_0$ ve $L_1$ verildi; sadeleştirme derste verilmedi):** $L_0 = \frac{1}{3}(x-1)(x-3)$, $L_1 = -\frac{1}{2}(x^2 - 3x)$, $L_2 = \frac{1}{6}(x^2 - x)$; $g(x) = -5L_0 + L_1 + 25L_2 = 2x^2 + 4x - 5$ (python ile doğrulandı).

**Soru 6** (ekrandan, 01:35:00): $x_i$: 3, 7, 15, 22 için $y_i$: 1, −8, −22, −9 veriliyor. Lagrange enterpolasyon fonksiyonunu kurunuz.

> **Çözüm (derste $L_i$'ler verildi; sayısal değerler derste verilmedi):** $g(x) = -\frac{1}{912}(x-7)(x-15)(x-22) - \frac{8}{480}(x-3)(x-15)(x-22) + \frac{22}{672}(x-3)(x-7)(x-22) - \frac{9}{1995}(x-3)(x-7)(x-15)$. Python ile $g(4) \approx -1.0297$, $g(10) \approx -14.9737$.

## Dersin Toparlaması

Bu derste enterpolasyon, tablo hâlinde verilen ayrık noktalardan bilinmeyen fonksiyonu daha basit bir $F(x)$ ile ifade edip tabloda olmayan ara değerleri üretmek olarak tanımlandı. Önce iki noktadan geçen doğruyla doğrusal enterpolasyon, çok nokta olduğunda parçalı (spline) yaklaşım, ardından üç noktadan geçen ikinci dereceden polinomla eğrisel enterpolasyon ve katsayılarını doğrudan veren formül görüldü. Daha sonra eşit aralıklı veriler için sonlu fark tablosunu kullanan Gregory-Newton formülü en genel ($x_0$, $h$ içeren) ve sade ($x_0 = 0$, $h = 1$) hâlleriyle türetildi ve örneklerle uygulandı.

Eşit aralıklı olmayan veriler için önce yardımcı bir $z$ değişkeniyle değişken dönüşümü, sonra aralıklardan bağımsız çalışan Lagrange enterpolasyonu anlatıldı. Dersin sonunda SciPy ve açık kaynak sayısal yöntemler kitabı gibi araçlar gösterildi; kök bulma programlarında $|x_{n+1} - x_n| < \varepsilon$ durma koşulunun kullanılması ve fonksiyonların yapı tabanlı tutulması önerildi. Hoca, enterpolasyonun regresyonla ilişkisine ileride değinileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
