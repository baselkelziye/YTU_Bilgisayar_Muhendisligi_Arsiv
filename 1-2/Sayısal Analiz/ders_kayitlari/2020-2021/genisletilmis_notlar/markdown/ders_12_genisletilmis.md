# Ders 12 Genişletilmiş Notu: Sonlu Farklar ve Gregory-Newton Enterpolasyonu

> Bu not, ders kaydının altyazısından ve ekran görüntülerinden hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sonlu Farklara Neden İhtiyaç Var?
- 2. Temel Operatörler
- 3. Yüksek Dereceden Farklar
- 4. Sonlu Fark Tabloları
- 5. Polinomların Sonlu Farkları ve Bir Tablo Örneği
- 6. Fark Tablosunda Yanlışın Yayılması
- 7. Enterpolasyon Kavramı
- 8. Doğrusal Enterpolasyon
- 9. Eğrisel (Kuadratik) Enterpolasyon
- 10. Gregory-Newton İleri Fark Enterpolasyonu
- 11. Değişken Dönüşümü
- 12. Modelin Doğruluğunu Ölçmek
- Örnek Sorular

## 1. Sonlu Farklara Neden İhtiyaç Var?

Ders sonlu farklar ve enterpolasyon konularıyla başladı. Hoca bu konuların tamamen formül üzerinden işlendiğini, formüllerin ezberlenmesi gerekmediğini, önemli olanın formülü doğru uygulamak olduğunu söyledi.

Günlük hayatta ve kalkülüs derslerinde kullandığımız fonksiyonlar süreklidir. Örneğin $x^3 + 3x^2$ gibi bir fonksiyon $x$'in bütün değerleri için ya da belli bir aralıktaki bütün değerleri için tanımlıdır. Sürekli bir fonksiyonda bir $x_0$ başlangıç noktası verildiğinde "bir sonraki" değer diye bir şey yoktur, çünkü arada sonsuz tane değer vardır.

Bilgisayar sistemlerinde ise sürekli sistemler yerine ayrık sistemlerle çalışırız. Bir $x_0$ başlangıç noktasına belli bir $h$ kadar artırım ekleyince $x_1$, ona da $h$ ekleyince $x_2$ elde edilir. Böylece her noktanın bir sonraki noktası bellidir (ekrandan, 00:05:00):

$$x_1 = x_0 + h,\quad x_2 = x_0 + 2h,\quad \dots,\quad x_n = x_0 + nh.$$

Fonksiyonun formülü elimizdeyse istediğimiz bir değeri doğrudan hesaplarız. Fakat elimizde yalnız ayrık noktalar varsa iş bu kadar kolay değildir: Bu noktalardan geçen bir fonksiyon uydurmamız ve aradaki değerleri bu fonksiyonla tahmin etmemiz gerekir. Hoca burada "tahmin" kelimesinin bilerek seçildiğini vurguladı: Bulunan değerin gerçek değere yüzde yüz karşılık geldiği kesin değildir. Ama hiçbir değere sahip olmamaktansa bir tahminle sonuca ulaşmaya çalışmak daha iyidir. Bu tahmin için sonlu farklar matematiği kullanılır ve en çok enterpolasyon konusunda gerekir.

## 2. Temel Operatörler

Konunun notasyonu birkaç operatörden oluşur.

**Fark aralığı.** Ardışık iki nokta arasındaki uzaklıktır ve $h$ ile gösterilir: $h = x_{k+1} - x_k$. Bu noktaların görüntüleri $f(x_0)$, $f(x_0 + h)$, $f(x_0 + 2h)$, ... olur.

**İleri fark operatörü** (yukarı bakan üçgen, $\Delta$). Bir $x$ noktasından $h$ kadar ilerideki noktaya geçerken fonksiyonun görüntüsündeki değişimi verir (ekrandan, 00:10:00):

$$\Delta f(x) = f(x+h) - f(x).$$

Hoca bunun türevdeki farka benzediğini, sayısal türevde de ileri farkı gördüğümüzü hatırlattı.

**Geri fark operatörü** (aşağı bakan üçgen, $\nabla$). Bu kez $x$ noktasından $h$ kadar gerideki noktanın değeri çıkarılır (ekrandan, 00:10:00):

$$\nabla f(x) = f(x) - f(x-h).$$

**Merkezi fark operatörü** ($\delta$). $x$ noktasından $h/2$ kadar ileride ve gerideki iki noktanın görüntülerinin farkıdır. Bunu da türevde merkezi farklar konusunda görmüştük:

$$\delta f(x) = f\!\left(x + \tfrac{h}{2}\right) - f\!\left(x - \tfrac{h}{2}\right).$$

**Ortalama operatörü** ($\mu$). Merkezi farka benzer; $x$'ten $h/2$ uzaklıktaki iki noktanın görüntülerini toplayıp ikiye böler:

$$\mu f(x) = \frac{1}{2}\left[f\!\left(x + \tfrac{h}{2}\right) + f\!\left(x - \tfrac{h}{2}\right)\right].$$

**Kaydırma (shift) operatörü** ($E$). Fonksiyonun $x$'teki görüntüsü yerine $x+h$'teki görüntüsünü verir: $E f(x) = f(x+h)$. $f(x+h)$, $f(x)$'e ileri fark eklenerek elde edilir:

$$E f(x) = f(x+h) = f(x) + \Delta f(x) = (1 + \Delta) f(x) \quad\Rightarrow\quad E = 1 + \Delta.$$

Yani kaydırma operatörü bir birim kaydırma yapar. İki kez kaydırma $E^2$ ile gösterilir. Hoca bunun bir kare gibi algılanmaması gerektiğini özellikle söyledi: Sonlu farklarda kare, küp yoktur; $E^2$ "iki kez kaydır" demektir. Önce birinci kaydırma yapılır ($f(x+h)$), sonra sonucuna ikinci kaydırma uygulanır ($f(x+2h)$). Genel olarak:

$$E^n f(x) = f(x + nh).$$

## 3. Yüksek Dereceden Farklar

Eşit aralıklı $x_0, x_1, \dots, x_n$ noktaları ve bunlardaki $f_0, f_1, \dots, f_n$ değerleri verilmiş olsun ($f_i = f(x_i)$). İleri, geri ve merkezi farklar ikinci ya da daha yüksek dereceden de tanımlanabilir.

### 3.1 İleri farklar

Birinci derece ileri fark (ekrandan, 00:15:00):

$$\Delta f_i = f_{i+1} - f_i, \qquad i = 0, 1, \dots, n.$$

İkinci derece ileri fark, birinci derece ileri farkın tekrar ileri farkını almaktır. Operatör içeri dağıtılır:

$$\Delta^2 f_i = \Delta(\Delta f_i) = \Delta f_{i+1} - \Delta f_i = (f_{i+2} - f_{i+1}) - (f_{i+1} - f_i) = f_{i+2} - 2f_{i+1} + f_i.$$

Üçüncü derecede aynı işlem bir kez daha yapılır:

$$\Delta^3 f_i = \Delta^2 f_{i+1} - \Delta^2 f_i = f_{i+3} - 3f_{i+2} + 3f_{i+1} - f_i.$$

Hoca burada $1, -2, 1$ ve $1, -3, 3, -1$ katsayılarının bir sistematiği olduğunu söyledi ve öğrencilere bunun neyi hatırlattığını sordu. Bu katsayılar $(x - y)^n$ açılımındaki katsayılardır: ilk terimin katsayısı 1'dir, sonra işaretler sırayla değişir. Terimler de en büyük indisten başlayarak ($f_{i+2}$, $f_{i+1}$, $f_i$) sıralanır.

### 3.2 Geri farklar

Birinci derece geri fark $\nabla f_i = f_i - f_{i-1}$'dir. İkinci ve üçüncü derecede aynı yol izlenir; fark yalnız indislerdedir: $i+1$, $i+2$ yerine $i-1$, $i-2$ gelir. En büyük indisli terim yine başta yer alır:

$$\nabla^2 f_i = f_i - 2f_{i-1} + f_{i-2}, \qquad \nabla^3 f_i = f_i - 3f_{i-1} + 3f_{i-2} - f_{i-3}.$$

### 3.3 Merkezi farklar

Birinci derece merkezi fark $\delta f_i = f_{i+1/2} - f_{i-1/2}$'dir. İkinci derece (ekrandan, 00:20:00):

$$\delta^2 f_i = \delta(\delta f_i) = \delta\left(f_{i+1/2} - f_{i-1/2}\right) = f_{i+1} - f_i - (f_i - f_{i-1}) = f_{i+1} - 2f_i + f_{i-1}.$$

Üçüncü dereceden merkezi farkta da yine $1, -3, 3, -1$ katsayıları çıkar; indisler $i \pm \tfrac{1}{2}$ ve $i \pm \tfrac{3}{2}$ olur:

$$\delta^3 f_i = f_{i+3/2} - 3f_{i+1/2} + 3f_{i-1/2} - f_{i-3/2}.$$

Hoca kullanılan slaytta üçüncü derece merkezi fark ve üçüncü derece geri fark satırlarında yazım hataları olduğunu, açılımın yukarıdaki sistematikle kolayca kontrol edilebileceğini söyledi. <!-- BELİRSİZ: Üçüncü derece geri ve merkezi fark slaytlarının karesi yok; yukarıdaki açılımlar katsayı sistematiğinden yazıldı. -->

### 3.4 Genel formül ve operatörler arası ilişki

$n$. dereceden ileri fark özyinelemeli olarak tanımlanır:

$$\Delta^n f_i = \Delta^{n-1} f_{i+1} - \Delta^{n-1} f_i.$$

Üç operatör aynı nokta çiftine farklı adlar verir. Örneğin $f_{i+1} - f_i$ farkı, $i$ noktasının ileri farkı, $i+1$ noktasının geri farkı ve $i + \tfrac12$ noktasının merkezi farkıdır:

$$\Delta f_i = \nabla f_{i+1} = \delta f_{i+1/2}.$$

Hoca özellikle ileri fark ile geri fark arasındaki bu eşitliğin önemli olduğunu söyledi; $r$. derecede $\Delta^r f_i = \nabla^r f_{i+r}$ olur.

Katsayılar binom katsayıları olduğu için $k$. dereceden ileri fark doğrudan kombinasyonla yazılabilir:

$$\Delta^k f_0 = \sum_{i=0}^{k} (-1)^i \binom{k}{i} f_{k-i}, \qquad \binom{k}{i} = \frac{k!}{i!\,(k-i)!}.$$

Bu formülün $k = 5$ için açılımı Örnek Sorular bölümünde adım adım verilmiştir.

## 4. Sonlu Fark Tabloları

Hoca, sonlu farkların türetilmesinden çok sonlu fark tablolarıyla uğraşacağımızı söyledi. Elimizde $x$ değerleri ve bunlara karşı gelen $y = f(x)$ değerleri olur; bunlardan fark tablosu kurulur ve enterpolasyonda bu tablo kullanılır.

### 4.1 İleri fark tablosu

$f_0, \dots, f_4$ değerleri alt alta yazılır. $\Delta f$ sütununa ardışık iki değerin farkı yazılır: $\Delta f_0 = f_1 - f_0$, $\Delta f_1 = f_2 - f_1$, ... $f_0$'dan önce bir değer olmadığı için tablonun o hizası boş kalır. $\Delta^2 f$ sütunu $\Delta f$ sütununun ardışık farklarından, $\Delta^3 f$ sütunu $\Delta^2 f$'nin farklarından oluşur. Beş nokta varsa en fazla dördüncü dereceden farka kadar gidilebilir, çünkü sonraki sütunda çıkarılacak iki değer kalmaz.

```text
x_i   f(x_i)   Δf      Δ²f      Δ³f      Δ⁴f
x0    f0
               Δf0
x1    f1               Δ²f0
               Δf1              Δ³f0
x2    f2               Δ²f1              Δ⁴f0
               Δf2              Δ³f1
x3    f3               Δ²f2
               Δf3
x4    f4
```

Bazı kaynaklarda birinci fark $\dfrac{f_1 - f_0}{x_1 - x_0}$ biçiminde de görülür. Noktalar eşit aralıklıysa (ör. 10, 12, 14, 16) bölmeye gerek yoktur; eşit aralıklı olmayan durumlarda $f$ farkları $x$ farklarına bölünür.

### 4.2 Geri fark tablosu

Geri fark tablosu da aynı çıkarmalarla kurulur; yalnız adlandırma değişir (ekrandan, 00:30:00). $\nabla f_1 = f_1 - f_0$'dır; $f_0$'dan önce nokta olmadığı için $\nabla f_0$ yoktur. Böylece $\nabla f$ sütunu $\nabla f_1, \dots, \nabla f_4$; $\nabla^2 f$ sütunu $\nabla^2 f_2, \nabla^2 f_3, \nabla^2 f_4$; $\nabla^3 f$ sütunu $\nabla^3 f_3, \nabla^3 f_4$; $\nabla^4 f$ sütunu yalnız $\nabla^4 f_4$ olur.

### 4.3 Merkezi fark tablosu

Merkezi fark tablosu da ardışık değerlerin farklarıyla kurulur (ekrandan, 00:30:00); slayttaki tabloda sütunlar $\delta f$, $\delta^2 f$, $\delta^3 f$, $\delta^4 f$ olarak birinci, ikinci, üçüncü ve dördüncü dereceden merkezi farkları gösterir.

### 4.4 Hangi değerler kullanılır?

Hoca problemlerde, özellikle enterpolasyonda, tablonun en üstteki değerlerinin ($\Delta f_0$, $\Delta^2 f_0$, $\Delta^3 f_0$, ...) kullanılacağını söyledi. Sorulabilecek "Alttakileri niye hesapladık?" sorusunun cevabı şudur: $\Delta^3 f_0$'ı bulmak için $\Delta^2 f_0$ ve $\Delta^2 f_1$ gerekir; onlar için de daha alttaki değerler gerekir. Bu yüzden tablo tamamen doldurulur ama üst kısmı kullanılır.

## 5. Polinomların Sonlu Farkları ve Bir Tablo Örneği

Hoca bir fonksiyonun belli bir aralıktaki değerlerini içeren tablo üzerinden ileri ve geri fark tablolarını kurdu. Fonksiyonun verilmesinin nedeni, ileride enterpolasyonla bulunan sonucun gerçek değerle karşılaştırılabilmesidir; soru fonksiyon verilmeden, yalnız tabloyla da sorulabilir.

Tablo $f(x) = x^3 - 3x$ fonksiyonunun $x = -3, -2, \dots, 3$ değerlerinden oluşur (derste sözlü, 00:30:32):

| $x$ | $f(x)$ | $\Delta f$ | $\Delta^2 f$ | $\Delta^3 f$ | $\Delta^4 f$ |
|---|---|---|---|---|---|
| $-3$ | $-18$ | $16$ | $-12$ | $6$ | $0$ |
| $-2$ | $-2$ | $4$ | $-6$ | $6$ | $0$ |
| $-1$ | $2$ | $-2$ | $0$ | $6$ | $0$ |
| $0$ | $0$ | $-2$ | $6$ | $6$ | |
| $1$ | $-2$ | $4$ | $12$ | | |
| $2$ | $2$ | $16$ | | | |
| $3$ | $18$ | | | | |

<!-- BELİRSİZ: Bu anın karesi yok. Altyazıda fonksiyon "x²-3x" diye geçiyor; söylenen farklar (16, 4, -2, -2, 4; -12, -6, 0, 6; 6, 6, 6; 0, 0) ve Δ³=6 sonucu x³-3x ile uyumlu olduğundan tablo böyle kuruldu ve python ile doğrulandı. -->

Üçüncü farklar sabit 6'dır, dördüncü farklar sıfırdır; sıfır gelince daha ileri bakmaya gerek yoktur. Hoca bunun aslında bir türev alma işlemi olduğunu, sayısal türevde bir dizinin türevini alırken (ör. 6, 8, 10, 12 dizisinde ardışık değerleri çıkarmak) yaptığımız şeyin aynısı olduğunu hatırlattı.

Buradan önemli bir kural çıkar: $n$. dereceden bir polinomun $n$. dereceden sonlu farkı sabittir. Üçüncü dereceden $P(x) = a_0 x^3 + \dots$ polinomu için

$$\Delta^3 P = 6\, a_0\, h^3$$

olur. $h = 1$ ve $a_0 = 1$ için sonuç 6'dır; formülle bulunan değer fark tablosundaki değerle aynıdır.

> **Ek bilgi (derste anlatılmadı):** Genel olarak $n$. dereceden polinomda $\Delta^n P = n!\, a_0\, h^n$'dir. Bu yüzden bir tabloda belli bir fark sütunu sabitleniyorsa veriyi o dereceden bir polinomla ifade etmek mümkündür.

Aynı tablo geri farklarla kurulduğunda aynı sayılar çıkar; yalnız her sayı tabloda bir alt hizaya yazılır ve adları ($\nabla f_1$, $\nabla^2 f_2$, ...) değişir.

## 6. Fark Tablosunda Yanlışın Yayılması

Ayrık değerleri verilen bir $f(x)$ fonksiyonunda $f_3 = f(x_3)$ değerinde $\varepsilon$ gibi bir hata olduğunu varsayalım. Bu hata fark tablosuna şöyle yansır (ekrandan, 00:35:00):

| Sütun | Hatanın etkilediği girdiler |
|---|---|
| $f$ | $f_3 + \varepsilon$ |
| $\Delta f$ | $\Delta f_2 + \varepsilon$, $\Delta f_3 - \varepsilon$ |
| $\Delta^2 f$ | $\Delta^2 f_1 + \varepsilon$, $\Delta^2 f_2 - 2\varepsilon$, $\Delta^2 f_3 + \varepsilon$ |
| $\Delta^3 f$ | $\Delta^3 f_0 + \varepsilon$, $\Delta^3 f_1 - 3\varepsilon$, $\Delta^3 f_2 + 3\varepsilon$, $\Delta^3 f_3 - \varepsilon$ |
| $\Delta^4 f$ | $\Delta^4 f_0 - 4\varepsilon$, $\Delta^4 f_1 + 6\varepsilon$, $\Delta^4 f_2 - 4\varepsilon$ |
| $\Delta^5 f$ | $\Delta^5 f_0 + 10\varepsilon$, $\Delta^5 f_1 - 10\varepsilon$ |
| $\Delta^6 f$ | $\Delta^6 f_0 - 20\varepsilon$ |

Tablo incelendiğinde iki sonuç çıkar:

- $\varepsilon$'ların önündeki katsayılar binom katsayılarıdır ($1,-1$; $1,-2,1$; $1,-3,3,-1$; ...). Yani hata Pascal üçgeni biçiminde yayılır.
- En büyük yanlış, başlangıçta yanlış olan değerle aynı hizadadır.

Hoca sonlu farkların aslında çok daha geniş bir konu olduğunu, burada enterpolasyon için özet biçimde kullanıldığını ve hatanın tabloda yayıldığını bilmenin yeterli olduğunu söyledi.

## 7. Enterpolasyon Kavramı

### 7.1 Tanım ve sezgi

"Enter/inter" arada bir yer, araya girmek demektir. Elimizde bir deneyden ya da sistemden elde edilmiş bir veri kümesi vardır; şimdilik $x$ ve $y$'ye bağlı tek boyutlu bir küme düşünülür. Bu veriden, noktaların üzerinden ya da en yakınından geçen bir doğru veya eğri biçiminde bir model kurmak isteriz (ekrandan, 00:40:00). Kümede olmayan yeni bir $x$ geldiğinde, yani $N$ örnekten sonra $N+1$. örnek geldiğinde, onun $y$ değerini bu model üzerinden belli bir hatayla tahmin ederiz. Önemli olan bu doğruyu ya da eğriyi üretebilmektir. Hoca, yapay zekâ ve öğrenme yöntemlerinin de temel uğraşının iyi bir doğru, eğri ya da iki boyutta iyi bir yüzey çizmek olduğunu söyledi.

Hoca mantığı anlatmak için yapısal programlamadaki iteratif algoritma analizinden bir örnek verdi. Bir döngünün kaç işlem yaptığını $n$'e bağlı bir denklemle bulamadığınızı ve değer vererek denediğinizi düşünün (ekrandan, 00:40:00):

$$10 \to 18,\qquad 20 \to 36,\qquad 30 \to 54,\qquad 40 \to 72.$$

Her çıktı girdinin 1,8 katıdır; demek ki $y = f(x) = 1{,}8x$ ve $n$ için $1{,}8n$ denebilir. Bu örnekte ilişkiyi görmek kolaydır ama her zaman böyle değildir. $x$'ler ile $y$'ler arasındaki fonksiyonu tahmin etmek enterpolasyonun uğraştığı işlerden biridir.

Hoca ortaokul ve lisedeki örüntü sorularını da hatırlattı: 2, 8, 10, 16, ... dizisinde değerler sırayla 6 ve 2 artar, bir sonraki değer 18 olur. Gerçek problemlerde ise çok değişkenli veriler vardır ve örneğin $3x^2 + 5xy - y^2$ gibi bir ilişkiyi verinin dağılımı ortaya çıkarmalıdır.

### 7.2 Enterpolasyon fonksiyonunun türleri

Slaytta aynı veri kümesine doğrusal, logaritmik, üstel, polinom ve ortogonal polinom enterpolasyonu uygulanmış eğriler gösterildi (ekrandan, 00:40:00). Doğru çizilecekse doğrusal enterpolasyon, logaritmik bir eğri çizilecekse $\log_x$ gibi bir fonksiyon, üstel bir davranış için $f(x) = a\,b^x$ gibi bir fonksiyon, periyodik bir davranış için sinüzoidal bir fonksiyon uydurulur. Gerçek hayatta bir sistemin nasıl çalıştığına dair fonksiyon genellikle verilmez; veriler toplanır ve bu verilerden bir örüntü bulunmaya çalışılır.

Tanım slayttan şöyledir (ekrandan, 00:45:00): Basit olarak enterpolasyon, tablo halinde değerleri verilen bir değişkenin tabloda olmayan bir değerini bulmaktır. Genel anlamda enterpolasyon, bilinmeyen bir $f(x)$ fonksiyonunun $x_0, x_1, \dots, x_n$ gibi ayrık noktalarda verilen $f_0, f_1, \dots, f_n$ değerlerini kullanarak bu fonksiyonu daha basit ve bilinen bir $F(x)$ fonksiyonuyla ifade etmektir. Bulunan $F(x)$'e enterpolasyon fonksiyonu denir. Bu fonksiyon polinom, üslü bir ifade, trigonometrik fonksiyon ya da özel bir fonksiyon olabilir. Genelde polinomlar kullanılır; periyodik değerlerde trigonometrik fonksiyonlar tercih edilir. Literatürde bu iş "curve fitting" (eğri uydurma) adıyla da geçer.

Hoca, fonksiyonun bunların hepsi olabileceğini de söyledi: $F(x)$ parçalı tanımlanabilir. Örneğin $a \le x \le b$ aralığında $A x^k$ gibi üstel, $b+1 \le x \le c$ aralığında $x^n$ gibi bir polinom, başka bir aralıkta doğrusal davranabilir (ekrandan, 00:45:00). Veriyi $x$'e göre sıraladığımızda bazı grupların kendi içinde farklı davrandığı görülürse bu, parçalı bir fonksiyon olduğunu gösterir. Bu yaklaşım spline yöntemlerinde kullanılır; kübik spline, veri kümesini bütün olarak değil parça parça ele aldığı için diğer yöntemlerden genellikle daha başarılıdır. Hoca bunu integraldeki duruma benzetti: Tek parçalı integralde hata büyük çıkıyordu, aralığı daha çok parçaya bölünce hata küçülüyordu. Spline yöntemleri bu derste anlatılmadı.

### 7.3 Enterpolasyon fonksiyonu seçimi

Slayttaki iki temel teorem şöyle anlatıldı:

- $f(x)$, $[a, b]$ aralığında sürekli ise enterpolasyon fonksiyonu olarak bir polinom kullanılabilir. Örneğin üçüncü dereceden $F(x) = Ax^3 + Bx^2 + Cx + D$ seçilirse veriden $A, B, C, D$ bulunur ve yeni değerler bu fonksiyonla tahmin edilir. Bulunan fonksiyonun gerçek fonksiyondan mutlak farkı istenen bir $\varepsilon$ değerinin (ör. 0,001) altındaysa fonksiyon kullanılabilir.
- Periyodu $2\pi$ olan sürekli bir fonksiyon varsa sinüs ve kosinüs terimleriyle ifade edilebilir. Hoca bunun sinyal derslerinde Fourier serileri olarak görüleceğini, periyodik fonksiyonların bir periyodunu incelemenin yeterli olduğu için polinomlara göre daha basit davrandığını söyledi.

## 8. Doğrusal Enterpolasyon

### 8.1 İki noktadan geçen doğru

Doğrusal enterpolasyonda elimizdeki $x$, $y$ değerlerinden bir doğru üretilir. Hoca bunu bir sonraki konu olan doğrusal regresyondan şöyle ayırdı: Enterpolasyonda doğru, veri kümesindeki en az iki noktadan geçmek zorundadır. Bu, bildiğimiz iki noktası bilinen doğru denklemidir. Önce iki nokta arasındaki eğim bulunur, sonra aranan $x_3$ noktası için aynı eğim yazılır (ekrandan, 00:50:00):

$$\frac{f(x_2) - f(x_1)}{x_2 - x_1} = \frac{f(x_3) - f(x_1)}{x_3 - x_1}.$$

### 8.2 Örnek ve iki noktanın seçimi

Bu bölümün sayısal örneği Örnek Sorular kısmında çözülmüştür. Aynı $f(2)$ değeri, $x = 1, 3$ noktalarıyla yaklaşık $0{,}49$, $x = -2, 6$ noktalarıyla yaklaşık $-0{,}59$ bulunur. Hoca bu büyük farkın bu veri kümesi için normal olduğunu söyledi: Gerçek bir doğrusal ilişki yoktur, değerler dağınıktır ve yalnız iki noktayı dikkate alan doğrusal enterpolasyon diğer noktaları hiç önemsemez. Hangi iki noktanın daha doğru sonuç verdiğini de bilemeyiz. Bütün noktaları kullanarak daha iyi bir doğru bulan yöntem regresyondur.

Buna karşılık veri doğrusal bir örüntü taşıyorsa doğrusal enterpolasyon yeterlidir. Örneğin $-2 \to -4$, $-1 \to -2$, $0 \to 0$, $1 \to 2$, $3 \to 6$, $4 \to 8$, $6 \to 12$ verisinde her $y$, $x$'in iki katıdır. Bunu gözle görüp $y = 2x$ demek aslında doğrusal enterpolasyon yapmaktır; buradan $x = 5$ için $y = 10$ tahmin edilir.

### 8.3 $F(x) = Ax + B$ biçimi

Doğrusal enterpolasyon $F(x) = Ax + B$ biçiminde bir fonksiyon üretmektir; $A$ ve $B$ bulunursa enterpolasyon yapılmış olur. $x$ değişkeni $[a, b]$ aralığında bir $f(x)$'e aitse ve enterpolasyon fonksiyonu olarak $F(x) = Ax + B$ seçilirse $F(a) = f(a)$ ve $F(b) = f(b)$ bağıntılarının sağlanması gerekir (ekrandan, 01:00:00):

$$Aa + B = f(a), \qquad Ab + B = f(b).$$

Bu iki denklemden

$$A = \frac{f(a) - f(b)}{a - b}, \qquad B = \frac{b\,f(a) - a\,f(b)}{b - a}$$

bulunur (ara adım eklendi). $A$ katsayısı $x$'in önüne, $B$ sabit terim olarak yazılınca doğru denklemi elde edilir. Hoca regresyonda $A$ ve $B$'yi bulmanın üç dört farklı yolu olduğunu, onların regresyon konusunda görüleceğini söyledi.

## 9. Eğrisel (Kuadratik) Enterpolasyon

### 9.1 Üç noktadan geçen parabol

Araya hoca integraldeki duruma benzeterek başladı: Yamuk yönteminde doğru, Simpson kuralında eğri üretmiştik. Burada da verilen noktalardan üçünden geçen bir eğri üretilir ve kalan noktalar bu eğri üzerinden tahmin edilir. Neden üç nokta? Çünkü kuadratik fonksiyon $ax^2 + bx + c$ biçimindedir ve $a, b, c$ olmak üzere üç bilinmeyen vardır (ekrandan, 01:15:00).

**1. yol.** $(x_0, y_0)$, $(x_1, y_1)$, $(x_2, y_2)$ ikilileri fonksiyonda yerine konur:

$$a x_0^2 + b x_0 + c = y_0, \qquad a x_1^2 + b x_1 + c = y_1, \qquad a x_2^2 + b x_2 + c = y_2.$$

$x_0, x_1, x_2$ sabit sayılar olduğu için bu, üç bilinmeyenli üç denklemlik doğrusal bir sistemdir; çözülerek $a, b, c$ bulunur. Elde edilen $f(x) = ax^2 + bx + c$ enterpolasyon fonksiyonudur ve yeni bir $x_3$ noktası bu fonksiyonla hesaplanır.

**Soru:** Beşinci dereceden bir polinom üretmek isteseydik kaç nokta seçmemiz gerekirdi? **Cevap:** Sabit terim de sayılınca altı bilinmeyen vardır ($Ax^5 + Bx^4 + \dots$), bu yüzden veri kümesinden altı ikili seçilir ve altı bilinmeyenli altı denklem çözülür. Genel olarak $n$. dereceden polinom için $n+1$ nokta gerekir.

Hoca uygulamada kuadratik ve kübik enterpolasyonun çok kullanıldığını, kübiğin genellikle daha iyi sonuç verdiğini, ama literatürde kübiğin spline biçiminde, yani veriyi $x$'e göre sıralayıp her parçaya ayrı bir kübik uydurarak kullanıldığını söyledi. Her parçanın kendi $A, B, C, D$ takımı olur. Bu yöntemler model tabanlıdır: Koca bir veri kümesini saklamak yerine birkaç katsayı saklanır; iyi dört sayı bulunursa sistem dört sayıyla modellenmiş olur.

### 9.2 Newton biçimi

Aynı parabol şu biçimde de yazılabilir:

$$F(x) = b_0 + b_1 (x - x_0) + b_2 (x - x_0)(x - x_1).$$

Katsayılar sırayla bulunur:

- $b_0$: $x = x_0$ verilirse $(x - x_0)$ içeren terimler sıfırlanır, $b_0 = f(x_0)$ kalır.
- $b_1$: $b_0$ karşıya atılır, $x = x_1$ verilirse son terim sıfırlanır: $b_1 = \dfrac{f(x_1) - f(x_0)}{x_1 - x_0}$.
- $b_2$: $b_0$ ve $b_1$ yerine konup $b_2$ yalnız bırakılır ve üçüncü nokta $x = x_2$ kullanılır:

$$b_2 = \frac{\dfrac{f(x_2) - f(x_1)}{x_2 - x_1} - \dfrac{f(x_1) - f(x_0)}{x_1 - x_0}}{x_2 - x_0}.$$

Hoca slaytta bu formüllerin ispatının yazılmadığını, $b_0$ ve $b_1$'in kolayca görüldüğünü, $b_2$'nin de aynı mantıkla (önceki katsayıları yerine koyup $b_2$'yi yalnız bırakarak) elde edildiğini anlattı. Sayısal örnek Örnek Sorular bölümündedir. Hoca bu yapının bir anlamda Taylor serisinden çıktığını da belirtti; fonksiyon bilinmediği için türevler yazılamaz, yalnız noktalar yerine konur. Çalışmak için üçüncü dereceden bir fonksiyon üretmeyi denemeyi önerdi.

## 10. Gregory-Newton İleri Fark Enterpolasyonu

### 10.1 Formül

Sonlu farklardan yola çıkan Gregory-Newton enterpolasyonu şu biçimdedir (ekrandan, 01:30:00):

$$F(x) = f_0 + \frac{k}{1!}\Delta f_0 + \frac{k(k-1)}{2!}\Delta^2 f_0 + \frac{k(k-1)(k-2)}{3!}\Delta^3 f_0 + \dots + \frac{k(k-1)\cdots(k-n+1)}{n!}\Delta^n f_0,$$

yani $F(x) = \sum_{i=0}^{n} \binom{k}{i} \Delta^i f_0$. Burada $k$, aranan nokta ile $x_0$ arasındaki farkın artım miktarına bölümüdür:

$$k = \frac{x_i - x_0}{h}.$$

### 10.2 Taylor serisi benzerliği

Hoca formülün neyi hatırlattığını sordu; bir öğrencinin "seri" cevabı üzerine Taylor serisini hatırlattı. Mantığı şöyle gösterdi. $f(x) = ax^2 + bx + c$ olsun:

- $f(0) = c$.
- $f'(x) = 2ax + b$, dolayısıyla $f'(0) = b$.
- $f''(x) = 2a$, dolayısıyla $a = \dfrac{f''(0)}{2}$.

Üçüncü dereceden $f(x) = ax^3 + bx^2 + cx + d$ için $f'(x) = 3ax^2 + 2bx + c$, $f''(x) = 6ax + 2b$, $f'''(x) = 6a$ olur ve $a = \dfrac{f'''(0)}{6}$ bulunur. Paydalardaki 1, 1, 2, 6 sayıları $0!, 1!, 2!, 3!$'dir. Taylor açılımı

$$f(x) = \frac{f(0)}{0!} + \frac{f'(0)}{1!}x + \frac{f''(0)}{2!}x^2 + \frac{f'''(0)}{3!}x^3 + \dots$$

biçimindedir. Gregory-Newton formülü de aynı yapıdadır; türevlerin yerini sonlu farklar, $x^n$'lerin yerini $k(k-1)\cdots$ çarpımları alır. $k$'yı bulmak kolaydır, sonlu farklar da tablodan okunur.

> **Hocanın vurgusu:** $\Delta f_0 = 5$ bulunduysa $\Delta^2 f_0$ için 25 yazılmaz. $\Delta^2 f_0$ "ikinci dereceden ileri fark"tır ve tablodan okunur; $\Delta f_0$'ın karesi değildir. Sınavda böyle yazan soruyu tamamen kaybeder.

Hoca bu uyarıyı, oğlunu bir işe göndermeden önce "hata yapınca nasıl olsa döveceğim, şimdiden döveyim de belki hata yapmaz" diyen Nasreddin Hoca fıkrasıyla anlattı.

### 10.3 Açık biçim

$k$ yerine yazılınca formül şu hale gelir (ekrandan, 01:30:00):

$$F(x) = f_0 + \frac{x_i - x_0}{h}\Delta f_0 + \frac{x_i - x_0}{h}\cdot\frac{x_i - x_0 - h}{h}\cdot\frac{\Delta^2 f_0}{2!} + \frac{x_i - x_0}{h}\cdot\frac{x_i - x_0 - h}{h}\cdot\frac{x_i - x_0 - 2h}{h}\cdot\frac{\Delta^3 f_0}{3!} + \dots$$

$x_0 + h = x_1$ ve $x_0 + 2h = x_2$ olduğundan:

$$F(x) = f_0 + \frac{x - x_0}{h}\Delta f_0 + \frac{(x - x_0)(x - x_1)}{h^2}\cdot\frac{\Delta^2 f_0}{2!} + \frac{(x - x_0)(x - x_1)(x - x_2)}{h^3}\cdot\frac{\Delta^3 f_0}{3!} + \dots$$

Üçüncü derece terimde üç çarpan, dördüncüde dört çarpan olur; paydada $h, h^2, h^3, \dots$ gelir. Görünüşü karmaşık olsa da uygulamada kolaydır.

### 10.4 $x_0 = 0$, $h = 1$ özel hali

$x$ değerleri $0, 1, 2, 3, \dots$ diye gidiyorsa $h = 1$ ve $x_0 = 0$'dır; paydalar 1 olur ve $x_0$'lı terimler sıfırlanır:

$$F(x) = f_0 + x\,\Delta f_0 + \frac{x(x-1)}{2!}\Delta^2 f_0 + \frac{x(x-1)(x-2)}{3!}\Delta^3 f_0 + \dots$$

Burada $x$, değeri aranan yeni noktadır. Hoca, ezberlemek ya da sınavda hatırlamak gereken bir şey varsa bu formun yeterli olduğunu söyledi.

Uygulamada bilinmeyenler tablodan bulunur: $f_0$ tablonun ilk değeridir, $\Delta f_0$, $\Delta^2 f_0$, ... fark tablosunun en üst değerleridir, $x$ ise kullanıcıdan alınan aranan değerdir. Fark tablosu, istenen polinom derecesine kadar açılır. Bir sütun tamamen sıfır çıkarsa daha ileri açmaya gerek yoktur; o dereceden terimin katsayısı sıfır olduğu için sonraki terimler boşa gider. Bu bölümün iki sayısal örneği Örnek Sorular kısmında çözülmüştür.

## 11. Değişken Dönüşümü

Noktalar $x_0 = 0$, $h = 1$ biçiminde değilse değişken dönüşümüyle bu hale getirilir. Tabloya $z = 0, 1, 2, 3, \dots$ sütunu eklenir ve fonksiyon önce $z$ cinsinden kurulur:

$$F(z) = f_0 + z\,\Delta f_0 + \frac{z(z-1)}{2!}\Delta^2 f_0 + \frac{z(z-1)(z-2)}{3!}\Delta^3 f_0 + \frac{z(z-1)(z-2)(z-3)}{4!}\Delta^4 f_0 + \dots$$

Sonra $x$ ile $z$ arasındaki bağıntı da bir enterpolasyonla bulunur. $x$ değerleri eşit aralıklıysa $x = x_0 + z\,\Delta x$ olur (ekrandan, 01:45:00); bu bağıntıdan $z$ çekilip $F(z)$'de yerine yazılır ve $F(x)$ elde edilir.

Hoca, $x$ artımlarının eşit olmadığı bir tablo (ardışık $x$ farkları 1, 2, 5 gibi) üzerinde de dönüşümü gösterdi. Bu durumda $x$ ile $z$ arasındaki bağıntı da sonlu farklarla, $x = x_0 + z\,\Delta x + \frac{z(z-1)}{2!}\Delta^2 x + \dots$ biçiminde kurulur; $z$ bu bağıntıdan çözülür (ikinci dereceden bir bağıntıda kök alınarak) ve $F(z)$'ye yerleştirilir. <!-- BELİRSİZ: Eşit aralıklı olmayan örneğin tablosu ve sonucu ekranda görülmedi; altyazıda değerler bozuk ("z⁴-2z²+2", "x²+1" gibi parçalar geçiyor). Bu yüzden sayısal örnek nota alınmadı. -->

Hoca son olarak eşit aralıklı bir örnek ($x = 2, 4, 6, 8, 10$) üzerinde $z$ sütunu ekleyerek aynı yolu izledi (Örnek Sorular, Soru 6). $h$ sabit olduğunda ikinci bir yola gerek olmadığını, çünkü bütün durumlarda $z = (x - x_0)/h$ yazılabileceğini söyledi. Eşit aralıklı olmayan noktalar için Lagrange enterpolasyonunun da kullanılabileceğini, bunun bir sonraki derste regresyonla birlikte anlatılacağını belirtti.

## 12. Modelin Doğruluğunu Ölçmek

Gregory-Newton örneğinde $F(5) = 82$ gibi bir tahmin bulunur; ama bunun gerçekte doğru olup olmadığını bilemeyiz. Hoca bu tür uygulamalarda bir başarı ölçüsü olduğunu, buna doğruluk (accuracy) dendiğini söyledi (ekrandan, 01:40:00). Yöntem şöyledir:

- Örneğin 1000 noktalık veri kümesi rastgele ikiye ayrılır: 900 nokta (yaklaşık %90) eğitim, 100 nokta test için. Hoca bunların ilk 900 değil, rastgele seçilmiş 900 nokta olduğunu vurguladı.
- Polinom (model) eğitim noktalarıyla kurulur.
- Test noktalarında modelin verdiği değer gerçek değerle karşılaştırılır.
- Gerçek değerle tahmin arasındaki uyum yeterliyse model iyi kabul edilir ve kümede olmayan yeni noktalarda (1001., 1002. ...) kullanılır.

Bu ayrıma eğitim (train) ve test aşaması denir.

## Örnek Sorular

### Soru 1: Beşinci dereceden ileri farkın açılımı

(ekrandan, 00:25:00) $k = 5$ için ileri fark formülünü açınız: $\Delta^5 f_0 = \sum_{i=0}^{5}(-1)^i \binom{5}{i} f_{5-i}$.

**Çözüm (derste verildi):** Toplam sembolü $i = 0$'dan 5'e kadar altı terim üretir:

| $i$ | Terim | Sonuç |
|---|---|---|
| 0 | $(-1)^0 \binom{5}{0} f_5 = 1 \cdot \frac{5!}{0!\,5!} f_5$ | $f_5$ |
| 1 | $(-1)^1 \binom{5}{1} f_4 = -1 \cdot \frac{5!}{1!\,4!} f_4$ | $-5 f_4$ |
| 2 | $(-1)^2 \binom{5}{2} f_3 = 1 \cdot \frac{5!}{2!\,3!} f_3$ | $10 f_3$ |
| 3 | $(-1)^3 \binom{5}{3} f_2 = -1 \cdot \frac{5!}{3!\,2!} f_2$ | $-10 f_2$ |
| 4 | $(-1)^4 \binom{5}{4} f_1 = 1 \cdot \frac{5!}{4!\,1!} f_1$ | $5 f_1$ |
| 5 | $(-1)^5 \binom{5}{5} f_0 = -1 \cdot \frac{5!}{5!\,0!} f_0$ | $-f_0$ |

$$\Delta^5 f_0 = f_5 - 5f_4 + 10f_3 - 10f_2 + 5f_1 - f_0.$$

İlk terimin katsayısı her zaman 1'dir ve işaretler sırayla değişir; katsayılar Pascal üçgeninin 5. satırından da okunabilir.

> **Ders sonrası not:** Slaytta toplamın sol tarafı $\Delta^5 f_5$ diye yazılmıştı. Sağ taraf $f_5$'ten $f_0$'a kadar uzandığı için doğrusu $\Delta^5 f_0$'dır.

### Soru 2: Doğrusal enterpolasyon

(ekrandan, 00:55:00) Bir fonksiyonun bazı değerleri şöyle veriliyor:

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $3$ | $4$ | $6$ |
|---|---|---|---|---|---|---|---|
| $f(x)$ | $-0{,}909297$ | $-0{,}841471$ | $0$ | $0{,}841471$ | $0{,}141120$ | $-0{,}756802$ | $-0{,}279415$ |

a) $x = 1$ ve $x = 3$ kullanarak $f(2)$'yi doğrusal enterpolasyon metoduyla bulunuz.
b) $x = -2$ ve $x = 6$ kullanarak $f(2)$'yi doğrusal enterpolasyon metoduyla bulunuz.

**Çözüm (derste verildi):**

a) $f(1) = 0{,}841471$, $f(3) = 0{,}141120$. Eğim eşitliği:

$$\frac{f(3) - f(1)}{3 - 1} = \frac{f(2) - f(1)}{2 - 1} \;\Rightarrow\; \frac{0{,}141120 - 0{,}841471}{2} = \frac{f(2) - 0{,}841471}{1}.$$

Sol taraf $-0{,}3501755$'tir; $f(2) = 0{,}841471 - 0{,}3501755 = 0{,}4912955$.

b) $f(-2) = -0{,}909297$, $f(6) = -0{,}279415$:

$$\frac{f(6) - f(-2)}{6 - (-2)} = \frac{f(2) - f(6)}{2 - 6} \;\Rightarrow\; \frac{-0{,}279415 + 0{,}909297}{8} = \frac{f(2) + 0{,}279415}{-4}.$$

Pay $0{,}629882$'dir; 8'e bölünür, $-4$ ile çarpılır: $f(2) + 0{,}279415 = -0{,}314941$, buradan $f(2) \approx -0{,}594$ (ekrandaki hesap makinesinde de $-0{,}594$ görülüyor, 01:50:00). Hoca hesap sırasında işaret karışıklığı yaşadı; bir öğrencinin uyarısıyla eksi işaretinin yeri düzeltildi ve sonuç $-0{,}594$ olarak bulundu.

İki sonuç ($0{,}49$ ve $-0{,}59$) arasında yaklaşık bir birimlik fark vardır. Bu, doğrusal enterpolasyonun seçilen iki noktaya çok bağlı olduğunu ve bu dağınık veri için iyi çalışmadığını gösterir.

> **Ek bilgi (derste anlatılmadı):** Tablodaki değerler büyük olasılıkla $\sin x$ (radyan) değerleridir; gerçek değer $\sin 2 \approx 0{,}909$'dur. Bu da iki noktalı doğrusal enterpolasyonun eğri bir fonksiyonda ne kadar sapabileceğini gösterir.

### Soru 3: Eğrisel enterpolasyon

(ekrandan, 01:20:00) $(1, -2)$, $(2, -1)$ ve $(3, 4)$ noktaları veriliyor. Bu noktaları kullanarak eğrisel enterpolasyon metoduyla $x = 2{,}5$ değerine karşılık gelen $y$ değerini bulunuz.

**Çözüm (derste verildi, son değer ajan tarafından hesaplandı):** $x_0 = 1, x_1 = 2, x_2 = 3$; $f(x_0) = -2, f(x_1) = -1, f(x_2) = 4$.

- $b_0 = f(x_0) = -2$.
- $b_1 = \dfrac{-1 - (-2)}{2 - 1} = 1$.
- $b_2 = \dfrac{\frac{4 - (-1)}{3 - 2} - 1}{3 - 1} = \dfrac{5 - 1}{2} = 2$.

$$F(x) = -2 + 1\cdot(x - 1) + 2(x - 1)(x - 2) = -2 + x - 1 + 2x^2 - 6x + 4 = 2x^2 - 5x + 1.$$

$$F(2{,}5) = 2(6{,}25) - 5(2{,}5) + 1 = 12{,}5 - 12{,}5 + 1 = 1.$$

<!-- BELİRSİZ: Çözüm karesi yok. Altyazıda sonuç "x²-5x+1" diye geçiyor; hesap ve python kontrolü 2x²-5x+1 veriyor (F(1)=-2, F(2)=-1, F(3)=4). F(2,5)=1 değeri derste söylenmedi. -->

### Soru 4: Gregory-Newton, $x_0 = 0$, $h = 1$

(ekrandan, 01:35:00) Aşağıdaki tablo için Gregory-Newton enterpolasyon polinomunu bulunuz ve $F(4)$'ü hesaplayınız.

| $x$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| $f(x)$ | $-4$ | $-2$ | $14$ | $62$ | $160$ | $326$ | $578$ |

**Çözüm (derste verildi):** Fark tablosu:

- $\Delta f$: $2, 16, 48, 98, 166, 252$
- $\Delta^2 f$: $14, 32, 50, 68, 86$
- $\Delta^3 f$: $18, 18, 18, 18$
- $\Delta^4 f$: $0, 0, 0$ (daha ileri açmaya gerek yok)

En üstteki değerler: $f_0 = -4$, $\Delta f_0 = 2$, $\Delta^2 f_0 = 14$, $\Delta^3 f_0 = 18$. $x_0 = 0$, $h = 1$ olduğundan:

$$F(x) = -4 + x \cdot 2 + \frac{x(x-1)}{2}\cdot 14 + \frac{x(x-1)(x-2)}{6}\cdot 18.$$

Açılım (ara adım eklendi): $7x(x-1) = 7x^2 - 7x$; $3x(x-1)(x-2) = 3x^3 - 9x^2 + 6x$. Toplam:

$$F(x) = 3x^3 - 2x^2 + x - 4, \qquad F(4) = 192 - 32 + 4 - 4 = 160.$$

Sonuç tablodaki 160 değeriyle birebir aynıdır.

### Soru 5: Gregory-Newton, $x_0 \ne 0$, $h \ne 1$

(ekrandan, 01:40:00) Aşağıdaki tablo için enterpolasyon polinomunu bulunuz.

| $x$ | 2 | 4 | 6 | 8 | 10 |
|---|---|---|---|---|---|
| $f(x)$ | 10 | 50 | 122 | 226 | 362 |

**Çözüm (derste verildi):** $x$ ikişer arttığı için $h = 2$, $x_0 = 2$. Farklar: $\Delta f = 40, 72, 104, 136$; $\Delta^2 f = 32, 32, 32$; üçüncü farklar sıfır. Genel formül:

$$F(x) = f_0 + \frac{x - x_0}{h}\Delta f_0 + \frac{(x - x_0)(x - x_1)}{h^2}\cdot\frac{\Delta^2 f_0}{2!}.$$

Yerine yazılınca:

$$F(x) = 10 + \frac{x-2}{2}\cdot 40 + \frac{(x-2)(x-4)}{4}\cdot\frac{32}{2} = 10 + 20(x - 2) + 4(x-2)(x-4).$$

Açılım: $10 + 20x - 40 + 4x^2 - 24x + 32 = 4x^2 - 4x + 2$. Kontrol: $F(8) = 256 - 32 + 2 = 226$, tablodaki değerle aynıdır. Tahmin: $F(5) = 100 - 20 + 2 = 82$.

Hoca hesap sırasında slayttaki ifadede $2!$ paydasının eksik yazıldığını fark etti ve sonucu $2!$ ile düzeltti.

### Soru 6: Değişken dönüşümü ile Gregory-Newton

(ekrandan, 01:45:00) Aşağıdaki tablo için $z$ dönüşümüyle enterpolasyon polinomunu bulunuz.

| $x$ | 2 | 4 | 6 | 8 | 10 |
|---|---|---|---|---|---|
| $z$ | 0 | 1 | 2 | 3 | 4 |
| $f(x)$ | 3 | 7 | 19 | 39 | 67 |

**Çözüm (dönüşüm derste verildi, son sadeleştirme ekranda görülmedi):** Farklar: $\Delta f = 4, 12, 20, 28$; $\Delta^2 f = 8, 8, 8$. $x$ ile $z$ arasında $\Delta x = 2$ sabittir:

$$x = x_0 + z\,\Delta x = 2 + 2z \quad\Rightarrow\quad z = \frac{x - 2}{2}.$$

$z$ cinsinden Gregory-Newton:

$$F(z) = 3 + 4z + \frac{z(z-1)}{2!}\cdot 8 = 3 + 4z + 4z^2 - 4z = 4z^2 + 3.$$

$z = \frac{x-2}{2}$ yazılınca:

$$F(x) = 4\left(\frac{x-2}{2}\right)^2 + 3 = (x-2)^2 + 3 = x^2 - 4x + 7.$$

Kontrol: $F(2) = 3$, $F(6) = 19$, $F(10) = 67$ (python ile doğrulandı).

## Dersin Toparlaması

Bu derste önce sonlu farkların dili kuruldu: ileri, geri, merkezi fark, ortalama ve kaydırma operatörleri; bunların yüksek dereceleri ve binom katsayılarıyla genel formülü. Fark tablolarının nasıl doldurulduğu, $n$. dereceden polinomun $n$. farkının sabit olduğu ve tablodaki tek bir hatanın binom katsayılarıyla yayıldığı görüldü. Ardından enterpolasyon, ayrık verilerden bilinmeyen fonksiyonu daha basit bir $F(x)$ ile ifade etme işi olarak tanımlandı. Doğrusal enterpolasyonda iki noktanın seçiminin sonucu ne kadar değiştirdiği, kuadratik enterpolasyonda üç nokta ve Newton katsayılarıyla parabol kurulması, son olarak da fark tablosunun en üst değerlerini kullanan Gregory-Newton formülü ve $h \ne 1$, $x_0 \ne 0$ durumları için değişken dönüşümü işlendi.

Bir sonraki derste eşit aralıklı olmayan noktalar için Lagrange enterpolasyonu ve bütün noktaları kullanarak doğru uyduran regresyon konusu anlatılacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
