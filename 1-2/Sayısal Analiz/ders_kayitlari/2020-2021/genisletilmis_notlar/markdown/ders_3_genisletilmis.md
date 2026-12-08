# Ders 3 Genişletilmiş Notu: Doğrusal Olmayan Denklemlerin Çözümü ve Grafik Yöntemi

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki konunun tekrarı: yuvarlama, kesme ve Taylor açılımı
- 2. Doğrusal ve doğrusal olmayan denklemler
- 3. Analitik çözüm ve sınırları
- 4. İteratif arama, hata ve yakınsama
- 5. Sıfır geçişi (zero crossing) teoremi
- 6. Kök bulma yöntemlerinin sınıflandırılması
- 7. Anlamlı rakam üzerine bir ek açıklama
- 8. Ortalama değer teoremi
- 9. Ara değer teoremi ve kök varlığı
- 10. Süreklilik ve süreksizlik
- 11. Grafik yöntemi
- 12. Grafik yöntemi örneği
- 13. Durma ölçütleri
- Örnek Sorular

## 1. Önceki konunun tekrarı: yuvarlama, kesme ve Taylor açılımı

### 1.1 Yuvarlama ve kesme hatası

Ders, önceki haftalarda işlenen hata kavramlarına kısa bir dönüşle başladı. Sayısal analizde ileride görülecek hemen her yöntemde hassasiyet (decimal point ve anlamlı rakam, significant figure) karşımıza çıkar.

Bir öğrenci önceki dersteki $\pi$ örneğinde yuvarlama hatasının nasıl hesaplandığını sordu. **Soru:** Yuvarlama hatası için gerçek değerden yuvarlanmış değeri mi çıkaracağız? **Cevap:** Evet, hata her zaman gerçek değerden çıkarılarak bulunur. Aynı gerçek değerden (ör. $3.14159\dots$) bir kez yuvarlanmış değer, bir kez kesilmiş (truncation) değer çıkarılırsa iki ayrı hata elde edilir: biri yuvarlama hatası, diğeri kesme hatasıdır. Hatanın işaretinin (pozitif ya da negatif olmasının) burada çok önemi yoktur; kaç basamak isteniyorsa ona göre hesaplanır.

### 1.2 Taylor ve Maclaurin açılımı

Taylor serisi, bir fonksiyonu bilinen terimler cinsinden yazmaktır; bir tür ayrıştırmadır (decomposition). Ekranda gösterilen tanımlar şöyledir (ekrandan, 00:10:00):

- $f(x)$ fonksiyonunun $x=x_0$ noktasındaki seri açılımına Taylor açılımı denir:

$$f(x)=f(x_0)+f'(x_0)(x-x_0)+\frac{f''(x_0)(x-x_0)^2}{2!}+\frac{f'''(x_0)(x-x_0)^3}{3!}+\dots$$

- $x=0$ noktasındaki açılıma Maclaurin açılımı denir:

$$f(x)=f(0)+f'(0)x+\frac{f''(0)x^2}{2!}+\frac{f'''(0)x^3}{3!}+\dots$$

Sonsuz terim toplanınca fonksiyonun kendisi elde edildiği için fonksiyonun sonsuz kez türevlenebilir olması gerekir. $e^x$ böyle bir fonksiyondur. Bilgisayarda sonsuz terim alınamaz; bu sonsuzluk sürekli (kontinü) dünyaya ait bir kavramdır. Açılım bir yerde kesildiğinde kesme hatası oluşur.

### 1.3 Dördüncü dereceden bir polinomla Taylor örneği

Fonksiyon sonsuz kez türevlenemiyorsa ne olur? Dördüncü dereceden bir polinomda en yüksek terim $x^4$ olduğundan dördüncü türevden sonra bütün türevler sıfırdır. Derste $x=0$'dan başlayıp $h=1$ adımıyla $f(1)$ değeri dördüncü dereceye kadar yaklaşık hesaplandı. <!-- BELİRSİZ: Örneğin polinomu karede görünmüyor; altyazıdaki değerler büyük olasılıkla $f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$ fonksiyonuna aittir. -->

- Sıfırıncı terim: $f(0)=1.2$. Bu, Taylor serisinin ilk terimidir.
- Birinci türev $x=0$'da $f'(0)=-0.25$ verir; açılım $f(0)+f'(0)\,h$ olur.
- İkinci, üçüncü ve dördüncü türevler sırayla alınıp $x=0$'da hesaplanır ve $\frac{f''(0)h^2}{2!}$, $\frac{f'''(0)h^3}{3!}$, $\frac{f^{(4)}(0)h^4}{4!}$ terimleri eklenir.
- Bütün terimler toplanınca $0.2$ bulunur; gerçek değer de $0.2$'dir.

Fonksiyon dördüncü dereceden olduğu ve açılım dördüncü türeve kadar yapıldığı için kesme hatası oluşmadı. Üçüncü dereceye kadar açılsaydı kesme hatası olacaktı. Bu örnek, Taylor serisinin terim sayısı arttıkça fonksiyonun kendisini verdiğini gösterir. Aynı işlemin Maclaurin açılımıyla da denenmesi önerildi.

## 2. Doğrusal ve doğrusal olmayan denklemler

### 2.1 Doğrusallık

Doğrusallık, gelecek dönem sinyaller ve sistemler dersinde de karşılaşılacak önemli bir kavramdır. Bu derste doğrusallık analitik geometrideki doğru ailesiyle ilişkilidir: $y=ax+b$ biçimindeki fonksiyonlar doğrusaldır. $ax^2+bx+c$, $e^x$, $\sin x$ ve bunların toplamları, çarpımları gibi daha karmaşık fonksiyonlar doğrusal olmayan fonksiyonlardır.

Fonksiyon ile eşitlik arasındaki fark şudur: $y=f(x)$ bir fonksiyondur; bunu $ax+b=0$ gibi sıfıra eşitlenmiş biçimde yazınca eşitlik olur (büyüktür, küçüktür ile eşitsizlik de yazılabilir). Bir eşitliği çözmek, fonksiyonun köklerini bulmak demektir. Doğrusal olmayan denklemlerde bilinen analitik yöntemler çoğu zaman yetersiz kalır.

### 2.2 Sayısal analizin kullanıldığı üç alan

Ekrandaki "Lineer Olmayan Bir Bilinmeyenli Denklem Nedir? (Nonlinear Equations in One Variable)" slaytında sayısal analizin analitik çözümü olmayan problemler için kullanıldığı üç alan gösterildi (ekrandan, 00:15:00 ve 00:25:00):

- Diferansiyel denklemler
- Belirli integral
- Lineer olmayan bir, iki, ... bilinmeyenli denklemler

**Diferansiyel denklemler.** Diferansiyel denklemler doğrusal ve doğrusal olmayan diye ikiye ayrılır. $y''+ay'+y=0$ gibi bir denklemde katsayılar sabitse ve terimler ikinci, üçüncü kuvvetlerde değil birinci derecedeyse denklem doğrusaldır ve kendine özgü yöntemlerle çözülür (ekrandan, 00:25:00). Terimlerin kuvvetleri girince doğrusallık bozulur.

Bu denklemlerin neden önemli olduğu mühendislik açısından açıklandı. Bir yerin sıcaklığını kontrol etmek, bir robotu kontrol etmek ya da bir şeyin davranışını modellemek için sistemin modeli bulunmalıdır. İlk haftada gösterilen akıllı sera örneğindeki gibi model bir denklem (diferansiyel ya da başka bir doğrusal olmayan denklem) ortaya koyar. Bu denklem olmadan sistemin gelecekteki değerleri üzerine analiz yapılamaz.

**Belirli integral.** $\int_a^b \cos x\, e^x\,dx$ gibi bir integral kısmi integrasyonla (integration by parts) hesaplanabilir ve alan verir. Ama integrand çok terimli ve karmaşık hâle gelince integral analitik olarak çözülemez olur.

**Bir ve iki bilinmeyenli denklemler.** İki bilinmeyenli doğrusal bir sistemi çözmek için en az iki denklem gerekir:

$$a_1x+b_1y+c_1=0,\qquad a_2x+b_2y+c_2=0$$

Ayrıca katsayılar arasında oransal bir ilişki olmamalı, yani $a_1/a_2$, $b_1/b_2$ ve $c_1/c_2$ birbirinden farklı olmalıdır. Bu tür denklemlere denklem takımı denir.

## 3. Analitik çözüm ve sınırları

### 3.1 Doğrusal denklem: $4x-16=0$

Ekrandaki ilk örnek $4x-16=0$ doğrusal bir bilinmeyenli denklemdir (ekrandan, 00:30:00). Klasik çözümde $4x=16$ yazılır, iki taraf $x$'in katsayısına bölünür: $\frac{4x}{4}=\frac{16}{4}$, $x=4$. Fonksiyon olarak çizildiğinde doğru $y$ eksenini $-16$'da keser, $x$ eksenini $x=4$'te keser. Böylece denklemin kökü bulunmuş olur.

Hoca burada bir algoritma sorusu sordu: Bu denklem bilgisayarda (C'de) klavyeden girilirse "x'i yalnız bırak" işlemi nasıl tarif edilir?

**Soru:** $x$'e 1'den başlayarak değer verip sonuç 0 olana kadar artırsak olur mu? **Cevap:** Bu denklem için çalışabilir, ama neden 1'den başlanıyor? Ayrıca $4x-17=0$ olsaydı birer birer artırarak köke hiçbir zaman tam ulaşılamazdı. Genel bir denklem düşünülmelidir. Yine de belli bir sayıdan başlayıp değer vererek arama fikri, ileride görülecek sayısal yöntemlerin çıkış noktasıdır.

**Soru:** İlkokulda bu nasıl çözülür? **Cevap:** "Neyden 16 çıkarırsak 0 kalır" diye önce $4x$'in 16 olduğu bulunur, sonra 4'e bölünür. Programlamada da sabit terim alınıp işareti değiştirilir (bir anlamda $4x$ yalnız bırakılır), sonra $x$'in katsayısına bölünür. Bu, fonksiyonun tersini almayı kodlamak gibidir.

### 3.2 Analitik çözülebilen doğrusal olmayan denklem

$x^2-4x=0$ doğrusal olmayan bir bilinmeyenli denklemdir, ancak analitik olarak çözülür: $x(x-4)=0$, buradan $x=0$ ya da $x=4$ (ekrandan, 00:35:00). Ortak çarpan yoksa diskriminant kullanılır:

$$\Delta=b^2-4ac,\qquad x_{1,2}=\frac{-b\pm\sqrt{\Delta}}{2a}$$

$\pm\sqrt{\Delta}$ iki kök olabileceğini gösterir. $\Delta=0$ ise tek kök vardır. Kökler gerçek ya da karmaşık olabilir. Bu da bir analitik çözümdür.

### 3.3 Analitik çözümü olmayan denklemler

Ekranda "Lineer Olmayan ve Analitik Çözümü Olmayan Bir Bilinmeyenli Denklemler" başlığı altında $x^4-5x^3+7x+1=0$, $x=?$ denklemi verildi (ekrandan, 00:35:00).

Üçüncü ve dördüncü dereceden denklemler için bazı teknikler vardır, ama ikinci derece formülü gibi her zaman sonuç vermezler. Bilinen bir yol, sabit terimin çarpanlarını ($\pm1$) yerine koyup sıfır çıkıp çıkmadığına bakmaktır. Bu denklemde $x=-1$ yazınca $1+5-7+1=0$ olur, yani $x=-1$ bir köktür (python ile doğrulandı). Denklem bu köke göre yeniden yazılıp üçüncü dereceye indirilebilir, ama kalan üç kökü bulmak zordur ve gerçek kökler dışında karmaşık kök olup olmadığı ayrı bir sorundur. $x^2=t$ gibi değişken dönüşümleri de köklü ifadelere yol açar ve sonuç vermez.

Slaytta bu karşılaştırma şöyle özetlendi:

- Sayısal analiz → yaklaşık sonuç verir.
- Analitik yöntemler → tam sonuç verir.

Tam sonuç, herhangi bir hata içermeyen sonuçtur. Belli bir hatayla yaklaşık sonuç istendiğinde sayısal analiz yöntemleri kullanılır.

Ekranda başka örnekler de vardı (ekrandan, 00:40:00):

- $x^2+\sin x+e^{3x}=0$ (lineer olmayan bir bilinmeyenli denklem), $x=?$
- $x^3+e^x\tan x+1/x=0$ (lineer olmayan bir bilinmeyenli denklem), $x=?$
- $x+\sin y=0$ (lineer olmayan iki bilinmeyenli denklem), $x=?$, $y=?$

İlk denklem için sinüsü üstel biçimde yazmak denendi: $\sin x=\frac{e^{jx}-e^{-jx}}{2j}$. Bu da karmaşık sayılı bir ifadeye götürür ve işin içinden çıkmak kolay değildir.

> **Ders sonrası not:** Ekranda Euler formülü $e^{jx}=\cos x-j\sin x$ diye yazıldı; doğrusu $e^{jx}=\cos x+j\sin x$'tir. Yazılan $\sin x=\frac{e^{jx}-e^{-jx}}{2j}$ ifadesi doğrudur.

## 4. İteratif arama, hata ve yakınsama

Analitik yöntemlerle çözülemeyen denklemlerde sayısal analiz kullanılır ve bu, ilk derslerde söylendiği gibi iteratif bir süreçtir. $x$'e (iki bilinmeyenli denklemde $y$'ye de) bir değer verilir ve arama başlar. Aramanın temel koşulu şudur: $t+1$. iterasyonda elde edilen sonuç, $t$. iterasyondakinden daha iyi olmalı, yani hata giderek azalmalıdır.

**Soru:** İterasyon sayısı arttıkça hata–iterasyon grafiği nasıl olmalı? **Cevap:** Öğrenciler hatanın azalacağını, belki logaritmik biçimde azalacağını söyledi. Genel durumda hata belli bir değerden başlar, başta bir dalgalanma yapar, sonra azalarak sıfıra yaklaşır. Hata belli bir $\varepsilon$ değerine ulaşınca arama kesilir (ekrandan, 00:40:00).

Baştaki dalgalanmanın nedeni, parametrelerin ilk başta tam oturmamasıdır. Kaba bir benzetmeyle: $x$'e 5 verilir, çok fazla olduğu görülür; 1'e indirilir, bu sefer az kalır; sonra 3'e getirilir. İnce ayar (fine tuning) ancak sonra başlar. Bir sistem hedef çıkışa ulaşmaya çalışırken de önce büyük hatalar yapar, hatalar giderek küçülür.

Sayısal analizde her başlık altında onlarca yöntem vardır. Bunun nedeni, birinin bir yöntemde bir eksik bulup (sonuca ulaşamama, daha fazla hata, daha uzun süre gibi) onu iyileştirmesi ve yeni yönteme kendi adını vermesidir. Örneğin Newton-Raphson yönteminden türetilen yöntemler vardır; biri bir sonuca üç iterasyonda ulaşırken diğeri bir iterasyonda ulaşabilir. Derste en genel yöntemler ve metodoloji anlatılacaktır.

## 5. Sıfır geçişi (zero crossing) teoremi

### 5.1 Teorem

Ekrandaki teorem şöyledir (ekrandan, 00:45:00):

> Eğer $f(x)$, $x=a$ ve $x=b$ aralığında sürekli ve $f(a)$, $f(b)$ ters işaretli iseler $(a,b)$ aralığında en az bir gerçek kök vardır.

> **Hocanın vurgusu:** Bu teorem mutlaka bilinmelidir, çünkü neredeyse bütün kök bulma yöntemleri buradan türetilmiştir. Çoğu kişi buna "ters işaretli" der, ama bilgisayar mühendisinin bilmesi gereken kavram zero crossing (sıfır geçişi) işlemidir.

"Cross" karşıdan karşıya geçmek anlamındadır. Fonksiyon bir $a$ noktasından başlayıp adım adım ilerlerken değerleri pozitif, pozitif, pozitif giderken bir yerde negatife geçer. Atlaya atlaya gidildiği için sıfır noktası tam yakalanamayabilir, ama son pozitif ve ilk negatif nokta arasında bir kök olduğu kesindir.

### 5.2 Aralığı daraltma

Çözüm bulunurken iki nokta belirlenir (sorularda bu iki nokta genellikle verilir; verilmediği durumlar da ileride görülecek) ve bu iki nokta arasındaki aralık küçültülür. Her daraltmada hâlâ işaret değişimi olup olmadığına bakılır. İşaret değişimi sürdükçe köke yaklaşıldığı anlaşılır.

Ekrandaki ikinci grafikte $a$ ile $b$ arasında birden fazla kök vardır. Teorem "en az bir" kök olduğunu söyler; algoritma sürdürülerek diğer kökler de bulunabilir. Geçişler ne kadar dikkatli taranırsa o kadar fazla kök bulma olasılığı vardır. Sınavlarda ya da kod yazarken verilecek fonksiyonlar çok karmaşık olmaz, çünkü denklemleri string işlemleriyle ele almak kolay değildir.

### 5.3 Sürekliliğin şart olması

Ekrandaki üçüncü grafikte $f(a)$ ve $f(b)$ ters işaretli olduğu hâlde fonksiyon aralıkta sürekli olmadığı (arada dikey asimptot olduğu) için bu aralıkta kök yoktur (ekrandan, 00:45:00). Ayrıca iki nokta arasında hiç işaret değişimi yoksa aralık sonsuza kadar daraltılsa bile sıfır geçişi bulunamaz. Bu yüzden iki özellik birlikte aranır:

- Aralıkta süreklilik
- Aralığın uçlarında işaret değişimi (sıfır geçişi)

Verilen aralıkta fonksiyon sürekli olmalıdır; değilse o denklemin çözümü bu yolla bulunamaz.

## 6. Kök bulma yöntemlerinin sınıflandırılması

### 6.1 Yöntem seçerken dikkat edilenler

Doğrusal olmayan denklem ya da denklem takımı verildiğinde bir kök ya da bütün kökler aranır. Her yöntem her probleme uygulanmaz. Yöntem seçerken şunlara bakılır:

- Köklerin gerçek ya da sanal olması
- Kökler için yaklaşık bir değerin bilinip bilinmemesi
- Tek bir denklem mi, denklem takımı mı çözüldüğü (bazı yöntemler tek denkleme, bazıları denklem takımlarına daha uygundur)

### 6.2 Kapalı ve açık yöntemler

Ekrandaki "Doğrusal (Lineer) Olmayan Eşitliklerin Çözümü" slaytı (ekrandan, 00:50:00):

- **Kapalı Yöntemler (Bracketing Methods)**
  - Grafik Yöntemi
  - Aralık Yarılama (Bisection)
  - Regula-Falsi (False Position / Yanlış Nokta / Lineer İnterpolasyon)
- **Açık Yöntemler**
  - Newton-Raphson
  - Basit İterasyon
  - Secant (Kiriş)

Kapalı yöntemlerde kökler bir alt ve bir üst sınırla belirlenen bir aralığın içindedir. Bu yöntemlerin tekrarlanmasıyla kökün gerçek değerinin yaklaşık tahmini yapılır. Bunlar aslında arama algoritmalarıdır; bir dizinin en büyük ya da en küçük elemanını aramaya benzer, ama burada her adımda fonksiyon hesaplanıp sıfıra ulaşılıp ulaşılmadığına bakılır. İterasyon sayısı arttıkça gerçek değere daha fazla yaklaşıldığından bu yöntemlere yakınsak yöntemler de denir. Hata grafiği başta dalgalanıp sonra sıfıra yaklaşır; bu yaklaşmaya yakınsama (convergence) denir. Artık iyileşme sağlanmayan ve hatanın neredeyse sıfır olduğu noktada arama durdurulur.

Açık yöntemler $x$'in yalnız bir başlangıç değerine gerek duyan ya da kökü kıskaca almayan iki başlangıç değeri gerektiren formüllerden oluşur. Bu yöntemler hesaplama sırasında bazen ıraksar ve gerçek değerden uzaklaşır; ancak yakınsadıklarında kapalı yöntemlerden daha hızlı çalışırlar.

### 6.3 Adım büyüklüğü ve gradient descent benzetmesi

Tek başlangıç değeriyle çalışırken $x$'e bir $\Delta x$ artırım miktarı verilip arama yapılır. İterasyonlar boyunca hata küçülüyorsa $\Delta x$ iyidir. Bir noktada $\Delta x$ işe yaramaz olursa güncellenir (ör. yarısı alınır).

Bu fikir için gradient descent (ekranda "steepest descent" yazıldı) animasyonu gösterildi (ekrandan, 00:55:00). Benzetme şöyledir: Bir çöldesiniz ve su en derin noktada, yani minimum noktada. Arama öyle yapılmalı ki fonksiyonun minimum noktası bulunsun. Animasyonda global minimuma önce büyük bir adımla gelinir, sonra adımlar yavaş yavaş küçülür. Adımların küçülmesi daha hassas arama yapıldığını gösterir. Gradient descent türev kullanır ve yapay sinir ağlarında, yapay zekâda kullanılır. Grafik yönteminde de $\Delta x$ önce büyük bir değerdir, çözüme yaklaştıkça küçülür ve ince ayarla arama yapılır.

## 7. Anlamlı rakam üzerine bir ek açıklama

Aradan sonra bir öğrencinin önceki dersteki anlamlı rakam (significant figure) sorusuna dönüldü. Sıfırla başlayan ondalık bir sayıda virgülün sağındaki baştaki sıfırların anlamlı rakam sayılıp sayılmadığı konusunda kaynaklar arasında tam bir uzlaşma yoktur. Çoğu kaynak bu sıfırları anlamlı saymaz; bazı kaynaklar ise sayı birimle ifade edildiğinde bu sıfırların da anlamlı olduğunu kabul eder. Derste, dersin slaytında ve izlenen kitapta kullanılan yaklaşımın esas alınabileceği söylendi. <!-- BELİRSİZ: Altyazıda örnek sayı (0.0347 / 0.034 / 0.347) ve slayttaki yorumun hangisi olduğu net değil. -->

> **Ek bilgi (derste anlatılmadı):** Yaygın kabule göre $0.0347$ gibi bir sayıda baştaki sıfırlar yalnız ondalık noktanın yerini gösterir ve anlamlı değildir; bu sayının 3 anlamlı rakamı (3, 4, 7) vardır. Sondaki sıfırlar ise (ör. $0.3470$) ölçüm hassasiyetini gösterdiği için anlamlı sayılır.

## 8. Ortalama değer teoremi

### 8.1 Teorem

Ortalama değer teoremi, ileride kullanılacak tekniklerin çoğunda karşımıza çıkacak mantıksal bir dayanaktır. $[a,b]$ aralığında sürekli bir fonksiyon için görüntüdeki değişim $f(b)-f(a)$, tanımdaki değişim $b-a$'dır ve oranları ortalama değişimi, yani kirişin eğimini verir. Bu eğim, aralıktaki bir $c$ noktasında fonksiyonun türevine (teğetin eğimine) eşittir (ekrandan, 01:05:00):

$$f'(c)=\frac{f(b)-f(a)}{b-a},\qquad c\in(a,b)$$

$c$'nin tam yeri bilinmez, ama $a$ ile $b$ arasındadır. Bu teorem, kök ararken arama için bir yön ve yol gösterir.

> **Ek bilgi (derste anlatılmadı):** Ortalama değer teoreminin tam ifadesi, fonksiyonun $[a,b]$'de sürekli ve $(a,b)$'de türevlenebilir olmasını ister.

### 8.2 Örnek: $f(x)=x^2+5$, $[1,5]$

Soru: $f(x)=x^2+5$ fonksiyonunun $[1,5]$ aralığında ortalama değer teoremini sağlayan değerlerini bulunuz (ekrandan, 01:05:00).

- Ortalama değer: $\frac{f(5)-f(1)}{5-1}=\frac{30-6}{4}=6$.
- Türev: $f'(x)=2x$, buradan $f'(c)=2c=6$.
- Sonuç: $c=3$. $3\in[1,5]$ olduğu için bu nokta teoremi sağlar.

Derste, bazı fonksiyonlarda aralıkta birden fazla $c$ noktası (ör. üç tane) bulunabileceği de söylendi; her biri kirişe paralel bir teğete karşılık gelir.

### 8.3 Örnek: $f(x)=x^3+2x-5$, $[-1,1]$

Soru: $f(x)=x^3+2x-5$ fonksiyonunun $[-1,1]$ aralığında ortalama değer teoremini sağlayan noktalarını bulunuz (ekrandan, 01:10:00).

- 1. adım: $f(x)=x^3+2x-5$, $[-1,1]$ aralığında süreklidir.
- 2. adım: Ortalama değer $=\frac{f(1)-f(-1)}{1-(-1)}=\frac{-2-(-8)}{2}=3$. Burada $f(1)=1+2-5=-2$, $f(-1)=-1-2-5=-8$ (ara adım eklendi).
- $f'(x)=3x^2+2$ olduğundan $f'(c)=3c^2+2=3$.
- $c^2=\frac13$, buradan $c=\frac{1}{\sqrt3}$ veya $c=-\frac{1}{\sqrt3}$.
- $\frac{1}{\sqrt3},\,-\frac{1}{\sqrt3}\in[-1,1]$ olduğu için iki nokta da teoremi sağlar.

## 9. Ara değer teoremi ve kök varlığı

### 9.1 Teorem

Ara değer teoremi doğrudan söylenebilecek kadar mantıklı bir sonuçtur. $[a,b]$ aralığında sürekli bir fonksiyon için $f(a)<f(b)$ ise aradaki bir $c$ noktasında $f(a)<f(c)<f(b)$ olacak değerler vardır; $f(a)>f(b)$ ise bu sefer $f(b)<f(c)<f(a)$ olur. Yani fonksiyon iki uç değer arasındaki her değeri aralıkta bir yerde alır.

Bu teoremle denklemler çözülürken aranan değer genellikle sıfırdır. Bir fonksiyonun kökü, $f(x)=0$ yapan $x$ değeridir. $f(a)\cdot f(b)<0$ ise (yani bir sıfır geçişi varsa) iki durum olabilir: $f(a)$ negatif ve $f(b)$ pozitif, ya da $f(a)$ pozitif ve $f(b)$ negatif. Her iki durumda da $a$ ile $b$ arasında $f(x)=0$ yapan en az bir $x$ vardır.

Kök ararken $a$'dan $b$'ye doğru gidilebilir ya da iki uçtan birden başlanıp ortada buluşulabilir. Bir $\Delta$ miktarıyla aranırken bu miktar sürekli güncellenir ve aradaki sıfır noktasına ulaşılmaya çalışılır. Bütün bu yöntemler bir arama algoritmasıdır; sıralı arama (sequential search) gibi düşünülebilir.

### 9.2 Örnek: $x^3-5x+1=0$, $[1,3]$

Soru: $x^3-5x+1=0$ fonksiyonunun $[1,3]$ aralığında en az bir kökü olduğunu ispatlayınız (ekrandan, 01:15:00).

- 1. adım: $f(x)=x^3-5x+1$ fonksiyonu her $x$ reel sayı değeri için süreklidir: tanımsızlık yoktur, parçalı fonksiyon değildir, $(-\infty,+\infty)$'da süreklidir. Dolayısıyla $[1,3]$ aralığında da süreklidir.
- 2. adım: $f(1)=1-5+1=-3<0$ ve $f(3)=27-15+1=13>0$.
- Sonuç: $f(1)\cdot f(3)<0$ olduğundan $[1,3]$ aralığında en az bir kök vardır.

Başta aralıkta tanımsızlık, süreksizlik ve parçalı fonksiyon olmadığını kabul etmek gerekir, çünkü sıfır geçişi yalnız sürekli durumda geçerlidir. Tanımsızlık yaratan değerler, rasyonel fonksiyonda paydayı sıfır yapan değerler ve köklü ifadede kök içini negatif yapan değerlerdir. Bu derste uğraşılacak fonksiyonların çoğu sürekli olacaktır.

## 10. Süreklilik ve süreksizlik

### 10.1 Parçalı fonksiyon

Parçalı fonksiyon, belli bir kesim değerinin öncesinde ve sonrasında farklı davranış gösteren fonksiyondur. Ekrandaki örnek (ekrandan, 01:20:00):

$$f(x)=\begin{cases}2x-1, & x>5\\ x+1, & x\le5\end{cases}$$

Kesim noktasının iki yanında ayrı formül çalışır. Kesim noktası üzerinde sayısal analiz yapmak pek mümkün değildir, ama kesim noktasından küçük değerler için bir teknik, büyük değerler için başka bir teknik uygulanabilir; çünkü her parça kendi bölgesinde süreklidir. Derste parçaların kökleri de konuşuldu: $2x+1$ gibi bir parçanın gerçek kökü vardır (ör. $-1$), başka bir parçanın kökü ise sanal çıkabilir. <!-- BELİRSİZ: Sözlü anlatımdaki parça formülleri ve kökleri (2x+1 için "eksi bir", diğer parça için "j") ekrandaki örnekle tutarlı değil; anlatım karışık. -->

### 10.2 Bir noktada süreklilik

Bir noktadan başlayıp başka bir noktaya kalemi kaldırmadan ulaşılabiliyorsa ve arada tanımsız bir değer ya da kesinti yoksa fonksiyon süreklidir. Ekrandaki "Bir Noktada Süreklilik Olma Şartı" şemasında üç durum vardır (ekrandan, 01:20:00):

- Her yerde sürekli bir eğri.
- Bir noktada boşluk (tanımsız nokta) olan eğri: süreksiz.
- Bir noktada sıçrama olan eğri: süreksiz.

Limitle ilişkisi şöyle gösterildi:

- Sürekli: limit var.
- Sürekli değil, limit var (noktada değer eksik ya da farklı).
- Limit yok, sürekli değil (sağdan ve soldan limitler farklı).

Süreklilik koşulu:

$$\lim_{x\to a^+}f(x)=\lim_{x\to a^-}f(x)=f(a)$$

> **Hocanın vurgusu:** Limit gerekli şarttır ama yeterli değildir.

### 10.3 Süreksizlik nerede görülür?

Ekrandaki şemaya göre süreksizlik iki yerde görülür (ekrandan, 01:20:00):

- **Tanımsızlıklarda:** $f(x)=\frac{2x-1}{x-3}$ için $f(3)$ yoktur; $x=3$ tanımsızdır ve süreksizdir. Bunlar kesin süreksiz noktalardır.
- **Parçalı fonksiyonların parçalanma noktasında:** Yukarıdaki parçalı fonksiyonda $\lim_{x\to5^+}f(x)=9$, $\lim_{x\to5^-}f(x)=6$, $f(5)=6$. Sağdan ve soldan limitler farklı olduğu için süreksizlik olabilir.

$f(x)=2x-1$ fonksiyonunu tanımsız yapan hiçbir $x$ yoktur ve parçalı fonksiyon değildir; dolayısıyla her yerde süreklidir. Her noktada süreklilik, her noktada bir aralığın kontrol edilebilmesini ve türev alınabilmesini sağlar (türev için süreklilik ön şarttır). Gradient descent gibi arama algoritmaları her noktada sürekli fonksiyonları dikkate alır; diğer durumlarda bazı kısıtlar ortaya çıkar.

## 11. Grafik yöntemi

### 11.1 Yöntemin mantığı

Grafik yöntemi, belli bir değerden başlayarak bir fonksiyonun köklerini bulmayı sağlayan yöntemlerden biridir. Bu yöntemin mantığı anlaşılırsa sonraki derslerde görülecek, aralarında küçük farklar olan diğer yöntemler de kolayca anlaşılır. Yöntem iteratiftir ve doğrudan kodlanabilir.

Ekrandaki algoritma şöyledir (ekrandan, 01:25:00):

```text
Grafik yöntemi: f(x) = ...
1) x0 = A          -> f(x0) hesapla, işaretine bak (+/-)
2) f(x0 + Δx)      -> işaretine bak (+/-)
   f(x0) · f(x0 + Δx) < 0 ise (x0, x0 + Δx) aralığında kök olabilir
   -> Δx güncellenir (Δx = Δx / 2)
3) İşaret değişimi yoksa f(x0 + 2Δx), f(x0 + 3Δx), ... ile devam
Stopping criteria (durma koşulu): ε (ör. ε = 0.001)
```

Başlangıçta bir fonksiyon, bir $x_0$ başlangıç değeri ve bir $\Delta x$ artırım değeri vardır; $x_0$ ve $\Delta x$ reel sayılardır. $f(x_0)$ ile $f(x_0+\Delta x)$ arasında işaret değişimi varsa bu iki nokta arasında bir kök vardır. Daha önce bir öğrencinin önerdiği "belli bir sayıdan başlayıp değer vererek arama" fikri tam olarak budur.

### 11.2 Soru-cevaplar

**Soru:** $\Delta x$ neden güncelleniyor? **Cevap:** $x_0$ ile $x_0+\Delta x$ arasındaki uzaklık $\Delta x$'tir. $f(x_0)$ pozitif, $f(x_0+\Delta x)$ negatifse kök bu aralıktadır ve arama artık bu aralıktaki değerlerde yapılmalıdır. Aynı $\Delta x$ ile devam edilirse bir uçtan öbür uca atlanır, aradaki değerlere hiç ulaşılamaz. Bu yüzden daha küçük bir $\Delta x$ seçilir; grafik yönteminde $\Delta x=\Delta x/2$ alınır. Örneğin $\Delta x=5$ ise $2.5$ olur. Sonra işaret değişiminin başladığı noktadan yeni $\Delta x$ ile bakılır; işaret değişimi bulunan yarıda aramaya devam edilir. Bu, ikili arama (binary search) algoritmasına benzer.

**Soru:** $\Delta x$'i ikiye bölüp üçüncü adımda yine ikiyle çarparsak aynı şey olmaz mı? **Cevap:** Hayır. Güncelleme yapıldıysa kullanılan, güncellenmiş $\Delta x$'tir. İşaret değişimi yoksa güncel $\Delta x$ ile birer adım ilerlenir ($x_0+2\Delta x$, $x_0+3\Delta x$, ...).

**Soru:** $\varepsilon$ nedir? **Cevap:** $\varepsilon$ bir hata eşiğidir. Birinci adımdan ikinciye, ikinciden üçüncüye bulunan değişimler ($\varepsilon_1,\varepsilon_2,\varepsilon_3,\dots$) giderek azalır. Bu değişim belirlenen sayısal değerin altına düşünce arama durdurulur.

> **Hocanın vurgusu:** $\Delta x$ bir fonksiyon değil, sabit bir sayıdır (constant). Aralık da değildir; 3, 5, 10 gibi bir sayıdır.

**Soru:** Bu yöntem açık yöntem mi? **Cevap:** Kapalı yöntemdir. $x_0$ ile $x_0+\Delta x$ arasında, iki taraftan sıkıştırarak bakılır; bu iki nokta $a$ ve $b$ noktalarıdır. Başta iki nokta verilmediği için açık yöntem gibi görünebilir, ama iki nokta görecelidir.

## 12. Grafik yöntemi örneği

### 12.1 Problem

$f(x)=x^2-6x+5$ fonksiyonunda $x_0=1.5$ noktasından başlayarak $\Delta x=0.75$ artırımlarla denklemin kökü aranıyor (ekrandan, 01:35:00).

Fonksiyon $(x-5)(x-1)$ olarak çarpanlarına ayrılır; gerçek kökleri $x=5$ ve $x=1$'dir. Aramada $1.5$'tan ileriye gidildiği için şimdilik tek kök bulunacaktır.

Aşağıdaki tablolar ekrandan alındı (ekrandan, 01:35:00 ve 01:45:00); değerler python ile doğrulandı.

### 12.2 Birinci iterasyon ($\Delta x=0.75$)

| $x$ | $f(x)$ |
|---|---|
| 1.5 | $-1.75$ |
| 2.25 | $-3.43$ |
| 3 | $-4$ |
| 3.75 | $-3.43$ |
| 4.5 | $-1.75$ |
| 5.25 | $+1.0625$ |

$1.5$'tan başlanır, $f(1.5)=-1.75$. $0.75$ eklenince $2.25$, $f=-3.43$; işaret değişimi yok. $3$'te $-4$, $3.75$'te $-3.43$ bulunur. Değerlerin $-4$'ten sonra yeniden artması, fonksiyonun parabol olduğunu ve bir dönüm noktası geçildiğini gösterir. $4.5$'ta $-1.75$, $5.25$'te $+1.0625$ bulunur: negatiften pozitife işaret değişimi oldu. Demek ki $4.5$ ile $4.5+\Delta x=5.25$ arasında bir sıfır geçişi vardır.

İkinci iterasyondan önce $\Delta x$ güncellenir: $\Delta x=\Delta x/2=0.75/2=0.375$.

### 12.3 İkinci iterasyon ($\Delta x=0.375$)

| $x$ | $f(x)$ |
|---|---|
| 4.5 | $-1.75$ |
| 4.875 | $-0.4844$ |
| 5.25 | $+1.0625$ |

Arama işaret değişiminin başladığı $4.5$'tan sürer. $4.875$'te işaret değişimi yoktur; $5.25$'te işaret değişir. Kök artık $4.875$ ile $5.25$ arasındadır. Önce $0.75$'lik bir aralıkta bakılırken şimdi aralık yarıya inmiştir.

### 12.4 Üçüncü iterasyon ($\Delta x=0.375/2=0.1875$)

| $x$ | $f(x)$ |
|---|---|
| 4.875 | $-0.4844$ |
| 5.0625 | $0.2539$ |

$4.875$'ten $0.1875$ ilerlenince $5.0625$'te işaret değişir. Yeni arama $4.875$'ten başlayacaktır.

### 12.5 Dördüncü iterasyon ($\Delta x=0.1875/2\approx0.094$)

| $x$ | $f(x)$ |
|---|---|
| 4.875 | $-0.4844$ |
| 4.969 | $-0.1230$ |
| 5.063 | $0.2559$ |

$4.969$'da işaret değişimi yoktur; bir $\Delta x$ daha eklenince (yani $4.875+2\Delta x$) $5.063$'te işaret değişir.

**Soru:** İşaret değişimi olana kadar aramayı hangi döngüyle ifade edersiniz? **Cevap:** Bir `while` döngüsüyle: işaret değişimi olmadığı sürece $\Delta x$ ekleyip fonksiyonu test etmeye devam et; değişim olunca döngüden çık, $\Delta x$'i güncelle ve işaret değişiminin başladığı noktadan yeni bir aramaya başla. Bu, iç içe bir döngüdür: içteki döngünün çıkış koşulu işaret değişimidir, dıştaki döngünün çıkış koşulu ise durma ölçütüdür.

### 12.6 Beşinci iterasyon ($\Delta x=0.094/2=0.047$)

| $x$ | $f(x)$ |
|---|---|
| 4.969 | $-0.1230$ |
| 5.016 | $0.064$ |

$4.969$'dan bir adımda $5.016$'ya gelinir ve işaret değişir. Arama $4.5$'tan başlamıştı; değerler kök olan $5$'e yaklaşmaktadır.

### 12.7 Altıncı iterasyon ($\Delta x=0.047/2=0.0235$)

| $x$ | $f(x)$ |
|---|---|
| 4.969 | $-0.1230$ |
| 4.9925 | $-0.0299$ |
| 5.016 | $0.0640$ |

$4.9925$'te değer hâlâ negatiftir; bir adım daha ($5.016$) işaret değişimini verir. Kök $4.9925$ ile $5.016$ arasındadır.

> **Ders sonrası not:** Ekrandaki el yazısında altıncı iterasyonun bazı rakamları güç okunuyor. Değerler altyazı ve hesapla doğrulandı: ilk satır $4.969$'dur ve $f(4.9925)=4.9925^2-6\cdot4.9925+5\approx-0.0299$'dur (python ile hesaplandı).

### 12.8 Durdurma ve sonuç

Hoca soruda bir durma ölçütünün verilmesinin iyi olacağını belirtti ve bu örnek için $\varepsilon=0.0236$ seçti (ekrandan, 01:55:00). $\Delta x$ değerleri sırasıyla $0.75$, $0.375$, $0.1875$, $0.094$, $0.047$ iken $\varepsilon$'un üstündedir ve durulmaz. Altıncı iterasyonda $\Delta x=0.0235$ olur ve $\varepsilon$'un altına düşer; algoritma burada durdurulur. Bulunan kök yaklaşık $5.0$'dır (ekrandan, 01:50:00). Daha ilerlenseydi yaklaşık $0.01$'lik adımlarla zaten $5$ civarında bir değere ulaşılacaktı.

Sorularda sonucun kaç anlamlı rakamla ya da kaç ondalık basamakla verileceği, ya da tam sayıya yuvarlanacağı belirtilebilir; kök buna göre yazılır.

Diğer kök ($x=1$) nasıl bulunur? Bir öğrenci bunu sordu. $1.5$'tan ileriye gidince bir kök bulundu; geriye doğru gidilebilir ($1.5$'tan $\Delta x$ çıkararak) ya da farklı bir $x_0$ ve $\Delta x$ seçilerek $5$'ten farklı kök aranabilir. Bu yöntemin bir sıkıntısı budur: seçilen aralığa göre kökler kaçırılabilir; başka bir aralık seçilseydi belki ikisi de yakalanacaktı. Altıncı dereceden bir polinom varsa altı farklı kök bulunana kadar arama sürdürülebilir.

## 13. Durma ölçütleri

**Soru:** Bu algoritmada başka hangi durma koşulları önerilebilir? Derste tartışılan ölçütler ekrandaki "Stopping criteria" listesinde toplandı:

- **1. İterasyon sayısı (number of iterations given by user).** Kullanıcı tarafından verilir, ör. $n=10$ ya da $20$. Algoritmik olarak bir `for` döngüsüyle yazılabilir. Ancak sonuca ne kadar ulaşıldığının garantisi yoktur; büyük bir hatayla durulabilir.
- **2. $\Delta x$'in bir eşiğe inmesi.** `while (Δx > ε1)` döngüsü: $\Delta x$, $\varepsilon_1$'den büyük olduğu sürece dön; $\varepsilon_1$'e ulaşınca dur. Bu, hedefe çok yakın bir noktaya gelindiğini gösterir ve iterasyon sayısından daha hassastır.
- **3. $f(x)$'in sıfıra yakınlığı.** Bir öğrenci $f(x)$'in sıfıra ne kadar yaklaştığına bakılabileceğini önerdi; hoca bunu iyi buldu. Hedef (target) çıktı sıfırdır, elde edilen çıktı $f(x)$'tir. Hata

$$E=\frac{|0-f(x)|}{\varepsilon_2}$$

  biçiminde tanımlanabilir. Bağıl hatada gerçek değere bölünür, ama burada gerçek değer sıfır olduğu için sıfıra bölünemez; bu yüzden $0.0001$ gibi küçük bir $\varepsilon_2$ kullanılır. İstenirse $\times100$ ile yüzdeye çevrilir. `while (E > ε3)` olduğu sürece aramaya devam edilir.

**Soru:** Mutlak hata daha mantıklı değil mi? Sonuç tam sıfır değil, $0.01$ de olabilir. **Cevap:** Olur. $5.001$ civarındaysak hata bir işaretle, $4.99$ civarındaysak öbür işaretle çıkar; bu yüzden farkın mutlak değeri alınır ve istenirse yüzde cinsinden yazılır.

Bir öğrenci fonksiyonu yukarı ya da aşağı ötelemeyi ($f(x)+1$ gibi) önerdi; hoca bunun da denenebileceğini söyledi. Hangi ölçüt kullanılırsa kullanılsın, iterasyon sayısı bir sayaçla tutularak kaç adımda sonuca ulaşıldığı da hesaplanabilir.

> **Hocanın vurgusu:** Yöntem zor değildir. Python ve MATLAB'da hazır kodları vardır, ama kodu C'de kendiniz yazmanız hem programlama dersine hem bu dersin içeriğine fayda sağlar.

## Örnek Sorular

### Soru 1: Dördüncü dereceden polinomun Taylor açılımı (derste sözlü, 00:11:22)

$x=0$ noktasından başlayıp $h=1$ adımıyla $f(1)$ değerini dördüncü dereceye kadar Taylor açılımıyla yaklaşık hesaplayınız. <!-- BELİRSİZ: Fonksiyon karede görünmüyor; altyazıdaki değerler büyük olasılıkla $f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$ içindir. -->

> **Çözüm (derste verilmedi, ayrıntılar ajan tarafından python ile hesaplandı):** Bu fonksiyon için $f(0)=1.2$, $f'(0)=-0.25$, $f''(0)=-1$, $f'''(0)=-0.9$, $f^{(4)}(0)=-2.4$. Açılım: $1.2-0.25-\frac{1}{2}-\frac{0.9}{6}-\frac{2.4}{24}=1.2-0.25-0.5-0.15-0.1=0.2$. Derste de sonuç $0.2$ bulundu ve gerçek değere eşit olduğu, kesme hatası oluşmadığı söylendi.

### Soru 2: Doğrusal bir denklemi çözen algoritma (derste sözlü, 00:28:45; ekrandan, 00:30:00)

$4x-16=0$ denklemi bilgisayarda klavyeden girilirse $x$'i yalnız bırakma işlemi nasıl tarif edilir?

Cevap derste konuşuldu: sabit terim alınıp işareti değiştirilir ($4x=16$), sonra $x$'in katsayısına bölünür ($x=4$). Bu, fonksiyonun tersini kodlamaya benzer. Değer vererek arama ($x=1,2,3,\dots$) bu denklemde çalışsa da $4x-17=0$ gibi bir denklemde birer birer artırarak köke ulaşılamaz.

### Soru 3: Analitik çözümü olmayan denklem (ekrandan, 00:35:00)

$x^4-5x^3+7x+1=0$, $x=?$

Derste sabit terimin çarpanlarını deneyerek bir kök bulunabileceği gösterildi: $x=-1$ için $1+5-7+1=0$. Kalan kökler analitik olarak zor bulunur; sayısal analiz yaklaşık sonuç verir.

> **Çözüm (derste verilmedi):** Python (`numpy.roots`) ile kökler yaklaşık $x\approx-1$, $x\approx-0.1451$, $x\approx1.4760$, $x\approx4.6691$ bulunur; dördü de gerçektir.

### Soru 4: Hata–iterasyon grafiği (derste sözlü, 00:38:28)

İterasyon sayısı arttıkça hata nasıl değişmelidir? Grafiği nasıl çizersiniz?

Cevap derste verildi: hata belli bir değerden başlar, başta parametreler oturmadığı için dalgalanır, sonra azalarak sıfıra yaklaşır; belli bir $\varepsilon$ değerinde arama kesilir (yakınsama).

### Soru 5: Ortalama değer teoremi (ekrandan, 01:05:00)

$f(x)=x^2+5$ fonksiyonunun $[1,5]$ aralığında ortalama değer teoremini sağlayan değerlerini bulunuz.

Çözüm derste verildi: $\frac{f(5)-f(1)}{5-1}=\frac{30-6}{4}=6$; $f'(c)=2c=6$; $c=3\in[1,5]$.

### Soru 6: Ortalama değer teoremi (ekrandan, 01:10:00)

$f(x)=x^3+2x-5$ fonksiyonunun $[-1,1]$ aralığında ortalama değer teoremini sağlayan noktalarını bulunuz.

Çözüm derste verildi: fonksiyon aralıkta süreklidir; $\frac{f(1)-f(-1)}{2}=\frac{-2-(-8)}{2}=3$; $3c^2+2=3$; $c=\pm\frac{1}{\sqrt3}$, ikisi de $[-1,1]$ içindedir.

### Soru 7: Kök varlığının ispatı (ekrandan, 01:15:00)

$x^3-5x+1=0$ fonksiyonunun $[1,3]$ aralığında en az bir kökü olduğunu ispatlayınız.

Çözüm derste verildi: fonksiyon polinom olduğu için her yerde süreklidir (tanımsızlık yok, parçalı değil). $f(1)=-3<0$, $f(3)=13>0$, $f(1)\cdot f(3)<0$; dolayısıyla $[1,3]$'te en az bir kök vardır.

> **Çözüm (derste verilmedi):** Python ile bu aralıktaki kök $x\approx2.1284$ bulunur.

### Soru 8: Grafik yöntemiyle kök bulma (ekrandan, 01:35:00, 01:45:00 ve 01:55:00)

$f(x)=x^2-6x+5$ fonksiyonunda $x_0=1.5$ noktasından başlayarak $\Delta x=0.75$ artırımlarla grafik yöntemiyle denklemin kökünü bulunuz ($\varepsilon=0.0236$).

Çözüm derste verildi (Bölüm 12): altı iterasyonda $\Delta x$ sırasıyla $0.75$, $0.375$, $0.1875$, $0.094$, $0.047$, $0.0235$ olur; son iterasyonda kök $4.9925$ ile $5.016$ arasında kalır ve $\Delta x<\varepsilon$ olduğu için durulur. Kök $\approx5.0$.

### Soru 9: İşaret değişimi için döngü (derste sözlü, 01:41:10)

Grafik yönteminde işaret değişimi olana kadar aramayı hangi döngüyle ifade edersiniz?

Cevap derste verildi: işaret değişimi olmadığı sürece dönen bir `while` döngüsüyle; değişim olunca döngüden çıkılır, $\Delta x$ güncellenir ve yeni arama başlar. Dışta durma ölçütüne bağlı ikinci bir döngü vardır.

### Soru 10: Durma ölçütü önerisi (derste sözlü, 01:48:42)

Grafik yönteminde iterasyon sayısı ve $\Delta x\le\varepsilon$ dışında hangi durma koşulu önerilebilir?

Cevap derste verildi: $f(x)$'in sıfıra yakınlığı. Hedef sıfır olduğu için $|0-f(x)|$ farkı hata olarak alınır, sıfıra bölünemediği için küçük bir eşik ($\varepsilon$) kullanılır ve hata bu eşiğin altına düşene kadar arama sürdürülür.

## Dersin Toparlaması

Bu derste doğrusal olmayan denklemlerin çözümüne giriş yapıldı. Önce analitik çözümün nerede tıkandığı görüldü: doğrusal denklemler ve ikinci derece denklemler formülle çözülürken, dördüncü dereceden polinomlar ya da üstel ve trigonometrik terimlerin karıştığı denklemler analitik olarak çözülemez. Bu durumda sayısal yöntemler belli bir hatayla yaklaşık sonuç verir ve iteratif olarak çalışır; hata başta dalgalanıp sonra sıfıra yakınsar.

Bütün kök bulma yöntemlerinin dayanağı sıfır geçişi teoremidir: sürekli bir fonksiyonun iki uç değeri ters işaretliyse arada en az bir gerçek kök vardır. Ortalama değer teoremi ve ara değer teoremi bu fikri destekler; süreklilik ise vazgeçilmez bir şarttır. Yöntemler kapalı (Grafik, Bisection, Regula-Falsi) ve açık (Newton-Raphson, Basit İterasyon, Secant) olarak ikiye ayrılır. İlk kapalı yöntem olan grafik yönteminde bir başlangıç noktasından sabit $\Delta x$ adımlarla ilerlenir, işaret değişimi görülünce $\Delta x$ yarıya indirilir ve durma ölçütü sağlanana kadar arama sürdürülür. Kapalı yöntemlerin diğerleri sonraki derste işlenecek. Pratik için kendi seçtiğiniz üçüncü dereceden bir fonksiyonun üç kökünü belli bir $x_0$ ve $\Delta x$ ile önce kâğıtta, sonra programla bulmanız önerildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
