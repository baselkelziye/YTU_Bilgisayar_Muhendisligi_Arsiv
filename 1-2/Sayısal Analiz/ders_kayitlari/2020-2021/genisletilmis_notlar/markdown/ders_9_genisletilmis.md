# Ders 9 Genişletilmiş Notu: Sayısal Türev ve Sayısal İntegral (Sonlu Farklar, Taylor Serisiyle Türev, Trapez ve Simpson Kuralları)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ara sınav sorularının çözüm üzerinden tekrarı
- 2. Sayısal türevin anlamı
- 3. Basit sonlu farklar: geri, ileri ve merkezi fark
- 4. Taylor serisiyle sayısal türev formülü türetme
- 5. Dizilerin ve ayrık işaretlerin türevi
- 6. Sayısal integrale giriş
- 7. Trapez (yamuk) kuralı
- 8. Simpson 1/3 kuralı
- 9. Simpson 3/8 kuralı
- 10. İki katlı integralin sayısal çözümü
- 11. MATLAB ile sayısal ve sembolik türev
- Örnek Sorular
- Dersin Toparlaması

## 1. Ara sınav sorularının çözüm üzerinden tekrarı

Ders, ara sınavda sorulan üç sorunun çözümüyle başladı. Hoca hem doğru çözüm yolunu gösterdi hem de kâğıtlarda sık görülen yöntem hatalarını anlattı.

### 1.1 Gauss-Seidel ile üretim problemi

Soruda bir fabrika maske, dezenfektan ve sabun kullanarak üç farklı içerikte hijyen paketi üretiyordu. Paketlerin içerikleri bir tabloda verilmişti (ekrandan, 00:25:00):

| Paket | maske | dezenfektan | sabun |
|---|---|---|---|
| ferdi | 2 | 1 | 1 |
| aile | 6 | 3 | 1 |
| xl-aile | 10 | 4 | 3 |

Eldeki stok 270 bin maske, 130 bin dezenfektan ve 85 bin sabundu. Bilinmeyenler paket sayılarıdır: ferdi $=x$, aile $=y$, xl-aile $=z$. Her ürün için bir denklem yazılır:

$$2x+6y+10z=270,\qquad x+3y+4z=130,\qquad x+y+3z=85$$

Gauss-Seidel için her bilinmeyen bir denklemden yalnız bırakılır:

$$x=85-y-3z,\qquad y=\frac{130-x-4z}{3},\qquad z=\frac{270-2x-6y}{10}$$

Başlangıç değerleri $(x,y,z)=(49,19,4)$ idi. İlk adımda $x$ denkleminde $y=19$, $z=4$ yazılır: $x=85-19-12=54$. Bu yeni $x$ hemen $y$ denkleminde kullanılır: $y=(130-54-16)/3=20$. Sonra yeni $x$ ve $y$ ile $z=(270-108-120)/10=4.2$ bulunur (ekrandan, 00:20:00). Sonraki adımlarda da her denklem o ana kadarki en güncel değerleri kullanır.

Hoca hesabı bir tablolama programında yaptı. İlk satıra başlangıç değerleri yazıldı. Her hücreye ilgili denklem formül olarak girildi ve formül aşağı doğru çekildi. Yanındaki sütunlarda ardışık iki satırın farkının mutlak değeri (`=abs(B4-B3)` gibi) hesaplandı. Ekrandaki tablonun ilk satırları şöyledir (ekrandan, 00:20:00):

| İterasyon | $x$ | $y$ | $z$ | $\lvert\Delta x\rvert$ | $\lvert\Delta y\rvert$ | $\lvert\Delta z\rvert$ |
|---|---|---|---|---|---|---|
| 0 | 49 | 19 | 4 | | | |
| 1 | 54 | 20 | 4.2 | 5.0 | 1.0 | 0.2 |
| 2 | 52.4 | 20.267 | 4.36 | 1.6 | 0.27 | 0.16 |
| 3 | 51.653 | 20.302 | 4.488 | 0.75 | 0.04 | 0.13 |
| 9 | 50.384 | 20.096 | 4.866 | 0.10 | 0.02 | 0.03 |

Dördüncü iterasyon civarında $y$ ve $z$ değişimleri $0.1$'in altına iner, ama $x$'teki değişim hâlâ $0.4$'tür. Bu yüzden işlem burada bitmez. Durma koşulunu üç değişkenin hepsi sağlamalıdır. Bu da dokuzuncu iterasyon civarında olur. Sık yapılan bir hata, bir değişkenin değerini hiç güncellemeden sabit bırakmaktı. Oysa yineleme, her değişkenin her adımda daha iyi bir değere oturması demektir.

> **Ders sonrası not:** Altyazıda yuvarlanmış sonuç "50, 20 ve 4" diye geçiyor. Denklemlerin tam çözümü $(x,y,z)=(50,20,5)$'tir ($2\cdot50+6\cdot20+10\cdot5=270$). Yineleme $z$ için 5'e yaklaşır (python ile denetlendi).

Hoca köşegen baskınlığını da hatırlattı. Mutlak değerce en büyük katsayıları köşegene getirmek zorunlu değildir, yalnız algoritmayı hızlandırabilir. Bu soruda satırlar 3 ve 2 ile çarpılıp yer değiştirilerek köşegene 3, 6, 10 getirilebilir. Hocanın denemesinde bu düzenleme iterasyon sayısını belirgin biçimde değiştirmedi.

**Soru:** Soruda başlangıç değerleri maske, dezenfektan ve sabun için verilmişken bunları paket bilinmeyenlerine (ferdi, aile, xl-aile) başlangıç değeri olarak koymak doğru mu? **Cevap:** Evet. Denklem kurulduktan sonra başka bir bilinmeyen yoktur. Verilen üç sayı $x$, $y$, $z$ için başlangıç değeridir. Ayrı bir denklem kurmaya gerek yoktur.

**Soru:** Köşegene büyük katsayıları getirerek başladığımda kök çok geç geldi; neden? **Cevap:** Düzenleme zorunlu değildir, yalnız hızlandırma amaçlıdır. Bu örnekte iki yol da hemen hemen aynı iterasyonda bitiyor. Başka katsayılarla çarpılarak da köşegen büyütülebilir.

### 1.2 Newton-Raphson ile $\sqrt{3}$

İkinci soruda $x=\sqrt{3}$ değeri Newton-Raphson ile bulunacaktı ($x_0=0.5$, hata $0.005$; ekrandan, 00:25:00). Önce köklü ifadeden kurtulmak gerekir: $x^2=3$, yani $f(x)=x^2-3$ ve $f'(x)=2x$ (ekrandan, 00:30:00). Yineleme formülü:

$$x_{n+1}=x_n-\frac{f(x_n)}{f'(x_n)}$$

Hoca iki tür hata anlattı:

- **Durma koşulunu yanlış yerde kontrol etmek:** Bazı çözümlerde ilk dört iterasyonda hiçbir kontrol yapılmamış, beşinci iterasyonda birden sonucun gerçek $\sqrt{3}\approx1.73$ değerine yaklaştığı görülüp durulmuştu. Gerçek değeri bilmiyoruz, onu arıyoruz. Doğrusu her iterasyonda $|x_{n+1}-x_n|<\varepsilon$ koşuluna bakmaktır. Fark, iterasyonlar ilerledikçe küçülür ve bir noktada $\varepsilon$'un altına iner.
- **Aranan değeri fonksiyona koymak:** $f(x)=x-\sqrt{3}$, $f'(x)=1$ kurulmuştu. Bu durumda $f(x_0)=0.5-\sqrt{3}$ hesap makinesiyle bulunur. Ama $\sqrt{3}$ zaten aranan değerdir, onu kullanmak soruyu baştan çözmüş saymaktır (ekrandan, 00:35:00).

> **Hocanın vurgusu:** Durma koşulu her adımda kontrol edilir. Kod yazarken de beşinci adımda bakmak gibi bir yapı kurulamaz.

### 1.3 Hesap aracı olarak tablolama programı

**Soru:** Tablodaki ondalık ayırıcı neden virgül; bir standardı var mı? **Cevap:** Uluslararası standartta ondalık ayırıcı noktadır. Türkiye'de ondalık için virgül, basamak ayırmak için nokta kullanılır. Programlar bunu bilgisayarın bölgesel ayarlarından alır. Sayfa ayarı değiştirilirse nokta kullanmak gerekir. MATLAB gibi araçlarda ondalık ayırıcı her zaman noktadır.

## 2. Sayısal türevin anlamı

Sayısal analiz eskiden yüksek lisans düzeyinde verilen bir dersti, çünkü hesaplama araçları gelişmemişti. Türev ve integral hesabı matematikçilerin ve bilgisayar bilimcilerinin yoğun çalıştığı bir konudur. Sayısal türeve şu durumda ihtiyaç duyulur: türevi analitik olarak alınması zor bir fonksiyonla karşılaşılabilir. Örneğin Newton-Raphson'da $f'(x)=2x$ yazılamasaydı, $f'(x_n)$ yerine sayısal türev sonucu kullanılabilirdi.

Türevin geometrik anlamı teğetin eğimidir. Bir $x_0$ noktasından çok küçük bir ileri ya da geri artım yapıldığında, $y$'deki değişimin $x$'teki değişime oranı türevi verir. Tanım şöyledir:

$$f'(x)=\lim_{h\to0}\frac{f(x+h)-f(x)}{h}$$

Hoca bir sinüs dalgası üzerinde düşündürdü: $0^\circ$'den $180^\circ$'ye her noktada türev alınıp sonuçlar art arda dizilirse kosinüs dalgası oluşur. Yani türev almak yeni bir fonksiyon üretir. Bir noktada türev almak ise türev fonksiyonunun o noktadaki değerini bulmaktır.

Analitik türev, kurallarla yeni bir fonksiyon bulmaktır. Örneğin $y=2x^2$ için $y'=4x$ yazılır. Sayısal türev ise bir noktadaki türev değerini, fonksiyon değerleri üzerinden yaklaşık hesaplar.

## 3. Basit sonlu farklar: geri, ileri ve merkezi fark

### 3.1 Geri fark

Bir $x_i$ noktasından $h$ kadar geri gidilir ve bu noktaya $x_{i-1}$ denir. İki noktadaki fonksiyon değerlerinin farkı aradaki $x$ farkına bölünür (ekrandan, 00:45:00):

$$f'(x_i)\approx\frac{f(x_i)-f(x_{i-1})}{x_i-x_{i-1}}=\frac{f(x_i)-f(x_i-h)}{h}$$

**Örnek:** $f(x)=4x$, $x_i=5$, $h=0.05$ için geri farkla türev (ekrandan, 00:45:00):

- $x_{i-1}=5-0.05=4.95$.
- $f(5)=20$, $f(4.95)=19.8$.
- $f'(5)\approx\frac{20-19.8}{0.05}=4$.

Analitik çözüm $f'(x)=4$'tür. Doğrusal bir fonksiyonda sonuç tam çıkar. Genelde ise sayısal türev yaklaşık bir değer verir.

### 3.2 İleri fark

Bu kez $x_i$'den $h$ kadar ileri gidilir:

$$f'(x_i)\approx\frac{f(x_{i+1})-f(x_i)}{h}=\frac{f(x_i+h)-f(x_i)}{h}$$

### 3.3 Merkezi fark

Noktanın hem ilerisine hem gerisine bakılır. Aradaki uzaklık $2h$ olur:

$$f'(x_i)\approx\frac{f(x_i+h)-f(x_i-h)}{2h}$$

Merkezi farkın genelde daha net sonuç verdiği söylenir, ama bu fonksiyona göre değişebilir. Fonksiyon çok hareketliyse, özellikle bükülme noktaları varsa, noktanın iki yanına bakmak daha başarılı olur.

### 3.4 Yöntemlerin grafikte karşılaştırılması

Hoca $f(x)=x^3$ için yapılmış bir karşılaştırmayı anlattı. Analitik türev $3x^2$ siyah eğridir. Değerler $-10$'dan $10$'a kadar küçük adımlarla hesaplanıp çizdirildiğinde ileri fark eğrisi (mavi) ve geri fark eğrisi (kırmızı) analitik eğrinin iki yanında kalır. Merkezi fark ise neredeyse analitik eğrinin üstüne oturur. $h$ küçüldükçe (örneğin $0.001$) ileri ve geri farklar da analitik türeve yaklaşır. $h=0.2$ gibi daha büyük adımlarda sapma artar. <!-- BELİRSİZ: x^3 karşılaştırma grafiğinin karesi yok; renkler ve adım değerleri yalnız altyazıdan. -->

Aynı karşılaştırma $f(x)=e^x$ için de slaytta gösterildi (ekrandan, 00:50:00). Grafikte ileri fark analitik eğrinin üstünde, geri fark altında kalıyor, merkezi fark ise analitik eğriyle neredeyse çakışıyor.

**Örnek:** $f(x)=e^x$'in $x=1$'deki türevi, $h=0.1$ (ekrandan, 00:50:00):

- Analitik: $(e^x)'=e^x$, $f'(1)=e\approx2.7183$.
- İleri fark: $\frac{e^{1.1}-e^{1}}{0.1}\approx2.86$.
- Geri fark: $\frac{e^{1}-e^{0.9}}{0.1}\approx2.59$.
- Merkezi fark: $\frac{e^{1.1}-e^{0.9}}{0.2}\approx2.72$.

Merkezi fark gerçek değere en yakındır, ama o da bir miktar hata içerir.

> **Hocanın vurgusu:** Hiçbir yöntem tam değere ulaşır diye düşünmeyin. Yöntemler yalnız daha hassas yaklaşık sonuç sağlar.

**Örnek:** $f(x)=x^2$'nin $x=1$'deki türevi, $h=0.1$ (ekrandan, 00:55:00):

- Analitik: $f'(x)=2x$, $f'(1)=2$.
- Geri fark: $\frac{1-0.81}{0.1}=1.9$.
- İleri fark: $\frac{1.21-1}{0.1}=2.1$.
- Merkezi fark: $\frac{1.21-0.81}{0.2}=2.0$.

Burada formüllerde hiç $2x$ geçmez, yalnız $f$ değerleri kullanılır. Hoca $1.9$ ve $2.0$ sonuçlarını derste tablolama programıyla hesapladı.

> **Ek bilgi (derste anlatılmadı):** İleri ve geri farkların hatası $h$ ile orantılıdır ($O(h)$), merkezi farkın hatası $h^2$ ile orantılıdır ($O(h^2)$). $x^2$ örneğinde merkezi farkın tam 2 vermesi bundandır. İkinci dereceden bir polinomda merkezi farkın hata terimi sıfır olur.

## 4. Taylor serisiyle sayısal türev formülü türetme

### 4.1 Polinom katsayıları ve Taylor açılımı

Hoca Taylor serisinin mantığını bir polinomla açıkladı (ekrandan, 01:00:00). Karmaşık bir fonksiyon (örneğin $x^2\sin x$ ya da $x^2 e^x$) bir polinom olarak yazılmak istensin: $f(x)=A_0x^n+A_1x^{n-1}+\dots+A_nx^0$. İkinci derece için $p(x)=Ax^2+Bx+C$ alınırsa:

- $x=0$ yazılınca $p(0)=C$, sabit terim bulunur.
- Bir kez türev alınırsa $p'(x)=2Ax+B$, buradan $p'(0)=B$.
- Bir kez daha türev alınırsa $p''(x)=2A$, buradan $A=\frac{p''(0)}{2}$.

Üçüncü derece $Ax^3+Bx^2+Cx+D$ için üç kez türev alınınca $6A$ kalır, yani $A=\frac{p'''(0)}{6}$. Paydalarda sırasıyla $0!,1!,2!,3!,\dots$ belirir. Taylor açılımı bu düşünceye dayanır. Bir $x_i$ noktası etrafındaki açılım şöyledir:

$$f(x_i+\Delta x)=f(x_i)+\frac{\Delta x}{1!}f'(x_i)+\frac{\Delta x^2}{2!}f''(x_i)+\frac{\Delta x^3}{3!}f'''(x_i)+\dots$$

$h$ genelde 0 ile 1 arasında küçük bir değer olduğu için kuvveti arttıkça terim küçülür. Önemli olanlar ilk terimlerdir. Bu yüzden açılım ihtiyaç duyulan türeve kadar yazılır, kalan terimler atılır.

### 4.2 Birinci türev (ileri, üç nokta)

$f(x_i+h)$ ve $f(x_i+2h)$ ikinci kuvvete kadar açılır (ekrandan, 01:05:00):

$$f(x_i+h)=f(x_i)+hf'(x_i)+\frac{h^2}{2!}f''(x_i)$$

$$f(x_i+2h)=f(x_i)+2hf'(x_i)+\frac{(2h)^2}{2!}f''(x_i)$$

Birinci türev aranıyor, ikinci türev bilinmiyor. Bu yüzden $f''$ terimleri yok edilmelidir. İlk açılım $-4$ ile çarpılır:

$$-4f(x_i+h)=-4f(x_i)-4hf'(x_i)-2h^2f''(x_i)$$

$$f(x_i+2h)=f(x_i)+2hf'(x_i)+2h^2f''(x_i)$$

İki ifade toplanınca $f''$ terimleri gider: $-4f(x_i+h)+f(x_i+2h)=-3f(x_i)-2hf'(x_i)$. Buradan $f'$ çekilir:

$$f'(x_i)=\frac{1}{2h}\left[-3f(x_i)+4f(x_i+h)-f(x_i+2h)\right]\quad\Longrightarrow\quad f'_i=\frac{1}{2h}\left[-3f_i+4f_{i+1}-f_{i+2}\right]$$

Bu da bir ileri fark formülüdür, ama iki yerine üç nokta kullanır.

Derste bir öğrenci $4h^2$ teriminin nasıl $2h^2$ olduğunu sordu. **Cevap:** $(2h)^2=4h^2$ olur ve $2!$'e bölününce $2h^2$ kalır. İlk açılımda $-4\cdot\frac{h^2}{2}=-2h^2$ olur. Böylece iki terim birbirini götürür.

$x_i+2h$ yerine $x_i+3h$ ya da daha fazla nokta kullanılırsa aynı yolla başka formüller elde edilir. Hepsi geçerli sayısal türev formülleridir. Belirli bir formülü kullanmak zorunlu değildir.

### 4.3 İkinci türev (ileri, üç nokta)

Aynı iki açılım kullanılır, ama bu kez birinci türev terimleri yok edilmelidir (ekrandan, 01:20:00). İlk açılım $-2$ ile çarpılır:

$$-2f(x_i+h)=-2f(x_i)-2hf'(x_i)-h^2f''(x_i)$$

$$f(x_i+2h)=f(x_i)+2hf'(x_i)+2h^2f''(x_i)$$

Toplanınca $f'$ terimleri gider: $-2f(x_i+h)+f(x_i+2h)=-f(x_i)+h^2f''(x_i)$. Buradan:

$$f''(x_i)=\frac{1}{h^2}\left[f(x_i)-2f(x_i+h)+f(x_i+2h)\right]\quad\Longrightarrow\quad f''_i=\frac{1}{h^2}\left[f_i-2f_{i+1}+f_{i+2}\right]$$

Basit ileri ve geri farklarla ikinci türev bulmak için önce birinci türevi, sonra onun türevini hesaplamak gerekir. Bu zahmetlidir. Taylor serisinden çıkan formül doğrudan sonuç verir.

**Örnek:** $f(x)=x^2$, $x_i=4$, $h=0.1$ için ikinci türev (derste sözlü, 01:20:17):

- $f_i=f(4)=16$.
- $f_{i+1}=f(4.1)=16.81$.
- $f_{i+2}=f(4.2)=17.64$.
- $f''(4)\approx\frac{16-2\cdot16.81+17.64}{0.01}=2$ (son adım eklendi).

> **Ders sonrası not:** Hoca anlatırken noktaları "4.01" ve "4.02" diye söyledi. $h=0.1$ için doğru noktalar $4.1$ ve $4.2$'dir.

### 4.4 Geri farklarla Taylor formülleri

Aynı yöntem $x_i-h$ ve $x_i-2h$ noktalarıyla da uygulanır. Taylor açılımında $h$ yerine $-h$ gelir. Uygun katsayıyla çarpıp toplayarak istenmeyen türev yok edilir. Sonuç formülde $f_{i-1}$ ve $f_{i-2}$ terimleri yer alır. Örneğin $x_i=4$, $h=0.1$ için $3.9$ ve $3.8$ noktalarına bakılır. İleri durumda ise $4.1$ ve $4.2$ noktalarına bakılmıştı.

> **Ek bilgi (derste anlatılmadı):** Geri yönde aynı türetmeyle büyük olasılıkla şu formüller elde edilir: $f'_i=\frac{1}{2h}[3f_i-4f_{i-1}+f_{i-2}]$ ve $f''_i=\frac{1}{h^2}[f_i-2f_{i-1}+f_{i-2}]$. Kendi kitap tablonuzla karşılaştırın.

<!-- BELİRSİZ: Geri fark Taylor slaytının karesi yok; hangi mertebeden türevin türetildiği ve çarpan ("iki ile çarpmamız gerekiyor") altyazıdan net değil. -->

Hoca Taylor serisiyle formül üretmeyi gösteren bir tablonun kitapta bulunduğunu ve paylaşılacağını söyledi.

## 5. Dizilerin ve ayrık işaretlerin türevi

Hoca bir C dizisinin (örneğin 50 elemanlı bir `int` ya da `double` dizi) türevinin nasıl alınacağını sordu. Dizide bir fonksiyonun ardışık değerleri saklanıyor gibi düşünülür.

**Soru:** Dizinin türevi için nasıl bir kod yazılır? **Cevap (bir öğrenci):** İleri fark için `a[i+1]`'den `a[i]` çıkarılır ve 1'e bölünür. Bir `for` döngüsüyle sonuçlar başka bir diziye yazılırsa dizinin türevi elde edilir. Merkezi fark için `a[i+1]-a[i-1]` hesaplanıp 2'ye bölünür.

**Soru:** Neden burada $0.1$ ya da $0.2$ değil de 1 ve 2'ye bölünüyor? **Cevap:** Dizi ayrık bir yapıdır. İndisler arasındaki en küçük artım 1'dir (ileri ya da geri fark). Merkezi farkta bu 2 olur. İkinci terim de katılırsa 3 gibi değerler gelir. Ama hiçbir zaman $0.1$ gibi bir artım olmaz.

**Örnek:** Hoca günlük vaka sayısı gibi bir değişimin artış ve azalışlarını incelemek için diziye türev almayı önerdi. Dizi $[4,8,3,7,10]$ için ileri farklar (derste sözlü, 01:30:07):

- $8-4=4$.
- $3-8=-5$ (ters yönde değişim).
- $7-3=4$.
- $10-7=3$.

Sonuç $[4,-5,4,3]$'tür. Sonuç dizisi bir eleman kısadır. Bir fark 0 çıksaydı, o iki gün arasında değişim olmadığını gösterirdi.

Dizi de aslında bir fonksiyondur, çünkü $a[i]$ değeri $i$'ye bağlı olarak değişir. İşaret işleme derslerinde zamana bağlı sürekli bir $x(t)$ işareti, ayrık zamanda $x[n]$ olarak yazılır. Kaydedilen ses ya da görüntü de bir dizi ya da matristir. Bu yaklaşımla türev ve integral ayrık işaretlere de uygulanır.

Sayısal türev uygulamalarında genel düzen şudur: bir fonksiyon, bir $h$ değeri ve türevin hesaplanacağı $x$ değeri alınır. Seçilen yöntemin (ileri, geri, merkezi) formülü uygulanır.

## 6. Sayısal integrale giriş

Sayısal integral, $\int_a^b f(x)\,dx$ biçimindeki belirli bir integralin yaklaşık değerini bulmak için kullanılan yöntemlerin adıdır. Belirsiz integral başka bir fonksiyon üretir. Burada ise fonksiyon değil, sayısal bir değer aranır.

Temel düşünce, fonksiyonu bir polinommuş gibi ele almaktır. Polinomun integrali kolay alınır: üs bir artırılır ve yeni üsse bölünür. Yöntemler Newton-Cotes başlığı altında toplanır:

- $n=1$: doğru (linear) uydurulur, trapez kuralı.
- $n=2$: parabol uydurulur, Simpson 1/3 kuralı.
- $n=3$: kübik eğri uydurulur, Simpson 3/8 kuralı.

Her durumda polinomun katsayıları belirlenir ve sınırlar kullanılarak sayısal sonuç bulunur.

Belirli integral, $a$ ile $b$ arasında eğrinin altında kalan alandır. Hoca bunu Riemann toplamıyla ilişkilendirdi. $a$ noktasında genişliği küçük bir dikdörtgen alınır, alanı genişlik çarpı $f(a)$'dır. Sonra $a+\Delta$, $a+2\Delta$, ... noktalarında aynı alanlar eklenir. Toplam sembolü birer birer artışı anlatır. İntegral ise $\Delta$'nın sıfıra yaklaştığı, aradaki bütün değerlerin hesaba katıldığı durumdur.

## 7. Trapez (yamuk) kuralı

### 7.1 Tek yamuk

$a$ ve $b$ noktalarında $f(a)$ ve $f(b)$ arasında bir doğru çizilir. Aradaki alan bir yamuğun alanı gibi hesaplanır: (alt taban + üst taban) × yükseklik / 2.

$$I\approx\frac{f(a)+f(b)}{2}(b-a)$$

Bu yaklaşım hata içerir. Eğrinin bir kısmı doğrunun üstünde, bir kısmı altında kalır. Bu hatalar birbirini kısmen telafi eder ve sonuç gerçek değere yakın olur.

Hassasiyeti artırmak için $a$ ile $b$'nin orta noktası $c$ alınır ve iki yamuk kullanılır. Daha da bölünürse dört yamuk ya da istenen sayıda parça kullanılır. Parça sayısı sonsuza giderse integralin kendisine ulaşılır.

### 7.2 Bileşik trapez formülü

$[a,b]$ aralığı $n$ eşit parçaya bölünür: $x_0=a$, $x_n=b$, $h=x_{i+1}-x_i$, $y_i=f(x_i)$ (ekrandan, 01:45:00). Her parçanın yamuk alanı toplanır:

$$I\approx\frac{h}{2}(y_0+y_1)+\frac{h}{2}(y_1+y_2)+\dots+\frac{h}{2}(y_{n-1}+y_n)$$

İç noktalardaki değerler iki komşu yamukta ortak olduğu için iki kez gelir. Yalnız $y_0$ ve $y_n$ birer kez sayılır:

$$I\approx\frac{h}{2}\left[y_0+2(y_1+y_2+\dots+y_{n-1})+y_n\right]$$

> **Ders sonrası not:** Hoca yamuk alanını yazarken bir yerde "$f(x_0)$ çarpı $f(x_1)$" dedi. Doğrusu $f(x_0)+f(x_1)$, yani toplamdır.

**Örnek:** $\int_0^1\frac{1}{1+x^2}dx$, $n=4$ ile trapez kuralı (ekrandan, 01:50:00):

- $h=\frac{1-0}{4}=0.25$, noktalar $0,\ 0.25,\ 0.5,\ 0.75,\ 1$.
- Değerler: $y_0=1$, $y_1\approx0.9412$, $y_2=0.8$, $y_3=0.64$, $y_4=0.5$.
- $I\approx\frac{0.25}{2}\left[1+2(0.9412+0.8+0.64)+0.5\right]=0.125\cdot6.2624\approx0.78279$.
- Gerçek değer: $\tan^{-1}x\Big|_0^1=\frac{\pi}{4}\approx0.78539$.
- Hata: $|0.78539-0.78279|=0.0026$.
- $n=9$ alınsaydı $I=0.78488$ ve hata $0.00051$ olurdu.

Analitik çözüm burada yalnız yöntemin etkinliğini göstermek için hesaplanır.

Kodlamada $a$'dan $b$'ye $h$ adımlarla giden tek bir döngü yeterlidir. Uçtaki değerler bir kez, diğerleri iki kez eklenir ve toplam $h/2$ ile çarpılır.

## 8. Simpson 1/3 kuralı

### 8.1 Tek parabol

$a$, $b$ ve orta nokta $c=\frac{a+b}{2}$ alınır. Bu üç noktadan geçen bir parabol uydurulur. Üç nokta ve $f(a)$, $f(c)$, $f(b)$ değerleri bilindiği için parabolün üç katsayısı bulunur. Bilinmeyen bir fonksiyon yerine parabolün integrali alınır, bu da analitik olarak kolaydır. Aralık iki ya da dört parabole bölünürse sonuç daha hassas olur.

### 8.2 Formülün türetilmesi

Hoca türetmeyi kısaca gösterdi. Parabol $p(x)=ax^2+bx+c$ olsun ve $[-h,h]$ aralığında integrali alınsın:

$$S=\int_{-h}^{h}(ax^2+bx+c)\,dx=\left[\frac{ax^3}{3}+\frac{bx^2}{2}+cx\right]_{-h}^{h}=\frac{h}{3}\left(2ah^2+6c\right)$$

$b$'li terimler birbirini götürür, $a$ ve $c$'li terimler ikiye katlanır. Şimdi $a$ ve $c$ noktalardaki değerlerden bulunur:

- $x=-h$: $y_0=ah^2-bh+c$.
- $x=0$: $y_1=c$.
- $x=h$: $y_2=ah^2+bh+c$.

$y_0+y_2=2ah^2+2c$, buradan $2ah^2=y_0-2y_1+y_2$. Yerine yazılınca:

$$S=\frac{h}{3}\left(y_0-2y_1+y_2+6y_1\right)=\frac{h}{3}\left(y_0+4y_1+y_2\right)$$

> **Ders sonrası not:** Altyazıda bir yerde "$y_0+4y_1+4y_2$" geçiyor. Doğru formül $\frac{h}{3}(y_0+4y_1+y_2)$'dir.

### 8.3 Bileşik Simpson 1/3 formülü

Fonksiyon birden çok parabolle kaplanırsa her parabol için aynı formül yazılır. İkinci parçanın başlangıç değeri birinci parçanın son değeridir: ilk parça $y_0,y_1,y_2$, ikinci parça $y_2,y_3,y_4$, üçüncü parça $y_4,y_5,y_6$ olur (ekrandan, 01:55:00).

**Soru (hocanın sorusu):** Üçüncü parçanın formülü nedir? **Cevap:** $\frac{h}{3}(y_4+4y_5+y_6)$.

Bütün parçalar toplanınca tek indisli değerler ($y_1,y_3,y_5,\dots$) 4 katsayıyla, iç çift indisli değerler ($y_2,y_4,\dots$) iki parçada ortak olduğu için 2 katsayıyla gelir. Uçlar birer kez sayılır:

$$I\approx\frac{h}{3}\left[f(x_0)+f(x_n)+4\sum_{k=1,3,5}^{n-1}f(x_0+kh)+2\sum_{k=2,4,6}^{n-2}f(x_0+kh)\right]$$

Bunun için $n$ çift olmalıdır (ekrandan, 02:15:00).

> **Ek bilgi (derste anlatılmadı):** Simpson 1/3 kuralı parabol uydurduğu hâlde kübik polinomlar için de tam sonuç verir. Aşağıdaki iki örnekte sonucun tam çıkması bundandır.

### 8.4 Örnek: $y=x^3$ eğrisi altındaki alan

Soru: $y=x^3$ eğrisinin $x=-1$, $x=2$ ve $Ox$ ekseni ile sınırlı bölgenin alanı nedir? (ekrandan, 02:00:00)

Eğri $[-1,0]$ aralığında eksenin altında kalır. Bu yüzden alan iki parçada hesaplanır: $S_1$ ($[-1,0]$, mutlak değerle) ve $S_2$ ($[0,2]$). Her parçada $n=4$ alınır.

$S_1$: $h=0.25$, noktalar $-1,-0.75,-0.5,-0.25,0$. $|x^3|$ değerleri $1,\ 0.4219,\ 0.125,\ 0.0156,\ 0$:

$$S_1\approx\frac{0.25}{3}\left[1+0+4(0.4219+0.0156)+2(0.125)\right]=0.25$$

Slaytta sonuç $0.2499$ olarak yazılmış (yuvarlama).

$S_2$: $h=0.5$, noktalar $0,0.5,1,1.5,2$. $x^3$ değerleri $0,\ 0.125,\ 1,\ 3.375,\ 8$:

$$S_2\approx\frac{0.5}{3}\left[0+8+4(0.125+3.375)+2(1)\right]=4$$

Toplam alan $S_1+S_2=4.25$ birim karedir (ara adımlar eklendi, python ile denetlendi).

**Soru:** Eksenin altındaki bölgede integral negatif çıkar; alanın üst tarafını, yani mutlak değerini almak gerekmez mi? **Cevap:** Evet. Alan eksenle yapılan bölge üzerinden hesaplanır. Slayttaki çizimde bu kısım hatalı gösterilmiş, hoca bunu not etti.

### 8.5 Örnek: $\int(x^2-1)(x+2)\,dx$, Simpson ve trapez karşılaştırması

Slaytta $S_T=\int_{-2}^{1}(x^2-1)(x+2)\,dx$ yazıyor, $n=4$ ve $h=\frac{-1-(-2)}{4}=0.25$ alınmış. Yani hesap $[-2,-1]$ aralığında yapılıyor (ekrandan, 02:15:00):

| | $x$ | $f(x)$ |
|---|---|---|
| $x_0$ | $-2$ | $0$ |
| $x_1$ | $-1.75$ | $0.5156$ |
| $x_2$ | $-1.50$ | $0.625$ |
| $x_3$ | $-1.25$ | $0.4218$ |
| $x_4$ | $-1$ | $0$ |

$$S_S=\frac{0.25}{3}\left[(0+0)+2(0.625)+4(0.5156+0.4218)\right]\approx0.4166\ \text{br}^2$$

Aynı aralıkta trapez kuralı $0.391$ verir. Simpson daha hassastır.

> **Ders sonrası not:** Slayttaki işlem satırında $4\cdot(0.4218+0.0156)$ yazıyor. Tablodaki değerlere göre doğrusu $4\cdot(0.5156+0.4218)$'dir. Sonuç ($0.4166$) doğrudur. Gerçek integral $[-2,-1]$'de $5/12\approx0.41667$'dir. Slayttaki üst sınır "1" büyük olasılıkla "$-1$" olmalıdır, derste bir öğrenci de bunu fark etti (python ile denetlendi).

Hoca slayttaki ikinci toplamın indisinin de karışık yazıldığını ($k$ ve $i$) belirtti.

### 8.6 Neden parçalara bölüyoruz

**Soru:** Aralığı iki parçaya bölmemizin nedeni neydi? **Cevap:** Daha hassas sonuç almak. Aralık tek bir doğruyla birleştirilirse büyük hata oluşur. Birkaç doğru ya da parabol kullanılırsa her parçadaki hata küçülür. Parçalara ayrı polinom uydurmaya "spline" denir. Aralık sıfıra yaklaşacak kadar küçültülürse integralin kendisi elde edilir.

**Soru:** $[-1,2]$ aralığı üç parçaya bölünebilir mi? **Cevap:** Evet, eşit parçalara bölmek yeterlidir. $n$ ne kadar büyükse (3, 5, 10, 100) gerçek değere o kadar yaklaşılır. Yalnız fonksiyonun süreksizlik noktalarına dikkat edilmelidir. Örneğin $\frac{1}{x-1}$ gibi rasyonel bir fonksiyonda $x=1$ çevresinde aralıklar dikkatle seçilmelidir. Belirsizlik noktası olan integrallerde limitle birlikte integral alınır.

### 8.7 Kodlama önerisi

Simpson formülü tek bir `for` döngüsü ve bir `if` kontrolüyle yazılabilir. Döngü 1'den başlar ve $n-1$'de biter, yani $0$ ve $n$ ayrıca eklenir. İndis tekse değer 4 ile, çiftse 2 ile çarpılır. Hoca $x^3$ gibi bir fonksiyonu önce az, sonra daha çok parçaya bölerek denemeyi ve sonucun gerçek değere yaklaşmasını izlemeyi önerdi.

## 9. Simpson 3/8 kuralı

Simpson 3/8 kuralı fonksiyonu üçüncü dereceden bir polinomla ($f_3(x)=Ax^3+Bx^2+Cx+D$) değiştirir (ekrandan, 02:25:00). Dört katsayı için dört nokta gerekir. Bu yüzden $[a,b]$ aralığı üç eşit parçaya bölünür:

$$h=\frac{b-a}{3},\qquad x_1=a+\frac{b-a}{3},\qquad x_2=a+2\cdot\frac{b-a}{3}$$

Tek parça ($n=1$) için formül:

$$\int_a^b f(x)\,dx\approx\int_a^b f_3(x)\,dx=(b-a)\cdot\frac{f(a)+3f(x_1)+3f(x_2)+f(b)}{8}$$

Hoca ispatın uzun olduğunu, formülün doğrudan kullanılabileceğini söyledi.

**Soru:** Neden üç parçaya bölüyoruz? **Cevap:** Üçüncü dereceden polinomun $A,B,C,D$ olmak üzere dört katsayısı vardır. Bunları bulmak için dört nokta gerekir. Aralığı üç eşit parçaya bölmek dört nokta verir. Simpson 1/3 kuralında ikinci, 3/8 kuralında üçüncü dereceden polinom kullanılır.

İki parça ($n=2$) için aralık $c=\frac{a+b}{2}$ noktasından ikiye ayrılır: $\int_a^c f\,dx+\int_c^b f\,dx$. Her parça kendi içinde üçe bölünür. İkinci parçada $a$ yerine $c$, $x_1$ yerine $c+h$, $x_2$ yerine $c+2h$ ve $b$ yazılır. Burada $h=\frac{b-c}{3}$'tür. Derste bu adımlar öğrencilere sorularak kuruldu. İki parçanın toplamı tek parçalı çözümden daha hassastır.

**Örnek:** Bir fonksiyonun $0$'dan $6$'ya integrali, $n=1$ ve $n=2$ için Simpson 3/8 ile (derste sözlü, 02:25:05):

- $n=1$: $a=0$, $b=6$, $h=\frac{6-0}{3}=2$, $x_1=2$, $x_2=4$. Formül $(6-0)\cdot\frac{f(0)+3f(2)+3f(4)+f(6)}{8}$ olur ve sonuç yaklaşık $0.8917$ çıkar.
- $n=2$: $[0,3]$ ve $[3,6]$ parçaları, her birinde $h=1$. İlk parça $(3-0)\cdot\frac{f(0)+3f(1)+3f(2)+f(3)}{8}$, ikinci parça $(6-3)\cdot\frac{f(3)+3f(4)+3f(5)+f(6)}{8}$. Toplam yaklaşık $1.0192$ çıkar.
- İki sonuç arasında belirgin fark vardır. Gerçek değer hesaplanarak hata karşılaştırılabilir.

<!-- BELİRSİZ: Bu örneğin integrand fonksiyonu kayıtta görünmüyor (kare yok, altyazıda söylenmiyor); 0.8917 ve 1.0192 sonuçları yalnız altyazıdan, denetlenemedi. -->

## 10. İki katlı integralin sayısal çözümü

İki katlı integralde önce içteki integral, sonra dıştaki integral çözülür. Slayttaki örnekte aralık $n=4$ parçaya bölünmüş. Dış değişken $2$'den $3$'e $h=\frac{3-2}{4}=0.25$ adımlarla ilerliyor: $2,\ 2.25,\ 2.5,\ 2.75,\ 3$. Her dış nokta için içteki integral aynı kuralla hesaplanıyor. İlk adımlarda iç integral değerleri sırasıyla yaklaşık $182$, $360$, $665$, $1154$ bulunuyor. Beşinci adım da hesaplandıktan sonra bu değerlerle dış integral alınıyor. Analitik çözüm $790.55$, yaklaşık çözüm $790.451$ çıkıyor. Hoca bunun yeni bir şey olmadığını, aynı kuralların iki kez uygulanması olduğunu söyledi.

<!-- BELİRSİZ: İki katlı integral örneğinin integrandı ve iç değişkenin sınırları kayıtta görünmüyor; sayılar yalnız altyazıdan. -->

## 11. MATLAB ile sayısal ve sembolik türev

### 11.1 Ayrık türev: `diff`

MATLAB vektör tabanlıdır, değişkenler varsayılan olarak dizi olarak saklanır. Ondalık ayırıcı noktadır. Hoca şu adımları gösterdi (ekrandan, 02:40:00):

```matlab
X = [1 2 3 4 5];
x = 0:0.1:5;      % 0'dan 5'e 0.1 adımla 51 eleman
y = sin(x);
plot(x, y)        % sürekli gibi görünen çizim
stem(x, y)        % gerçekte elde edilen ayrık değerler
Y = diff(y);      % ardışık farklar (birinci türev)
plot(x, y, 'r')
hold on
```

`plot` çizimi süreklidir gibi görünür. Ama $0$ ile $0.1$ arasındaki değerler yoktur, bu yüzden hoca buna "hayali" süreklilik dedi. Gerçekte elde edilen ayrık değerleri `stem` gösterir. `diff(y)` ayrık türev alır. İkinci parametre kaçıncı türevin alınacağını belirtir, varsayılan birinci türevdir. Sonuç dizisinin bir eleman kısa (50 eleman) olması, ilk elemanın önceki bir değeri olmamasındandır. Hoca bu farkı başa bir eleman ekleyerek kapattı ve iki grafiği üst üste çizdi. Sinüs eğrisinin türevinin kosinüs biçiminde olduğu görüldü.

> **Ek bilgi (derste anlatılmadı):** `diff(y)` yalnız farkları verir, $h$'ye bölmez. Gerçek türev değerleri için `diff(y)/0.1` yazılmalıdır. Ekrandaki türev eğrisinin genliğinin yaklaşık $0.1$ olması bundandır.

### 11.2 Sembolik türev: `syms`

Sembolik araç kutusuyla değişken tanımlanır ve türev doğrudan formül olarak alınır (ekrandan, 02:45:00):

```matlab
syms x
diff(x^2)               % 2*x
diff(x^2, 2)            % 2
diff(x^2, 3)            % 0
diff(x^2 + 3*x^3)       % 9*x^2 + 2*x
diff(x^2 * sin(x^3))    % 2*x*sin(x^3) + 3*x^4*cos(x^3)
```

Son örnekte çarpımın türevi uygulanır: birincinin türevi çarpı ikinci ($2x\sin x^3$), artı birinci çarpı ikincinin türevi. İkincinin türevinde iç fonksiyonun türevi $3x^2$ gelir ve $x^2\cdot3x^2\cos x^3=3x^4\cos x^3$ olur. Sembolik fonksiyonlar tanımlanıp belirli noktalarda hesaplanabilir ve çizdirilebilir. Benzer bir sembolik kütüphane Python'da da vardır.

## Örnek Sorular

**Soru 1 (ekrandan, 00:25:00).** Hijyen malzemeleri üreten bir fabrika maske, dezenfektan ve sabun ürünlerinden ferdi, aile ve xl-aile adlı üç farklı içerikte hijyen paketi üretmektedir. Önümüzdeki hafta için 270 bin maske, 130 bin dezenfektan ve 85 bin sabun kullanarak kaç kutu ferdi, aile ve xl-aile paketi üretilebilir? Çözüme 0,1 hata ile ulaşmak için Gauss-Seidel yöntemini kullanınız. Başlangıç değerleri sırasıyla 49, 19 ve 4'tür. İçerikler: ferdi (2, 1, 1), aile (6, 3, 1), xl-aile (10, 4, 3); sıra maske, dezenfektan, sabun. Değerler bin olarak değil, 270, 130 ve 85 olarak alınabilir.

> **Çözüm:** Bölüm 1.1'de verildi. Denklemler $2x+6y+10z=270$, $x+3y+4z=130$, $x+y+3z=85$. İlk iterasyon $(54,\ 20,\ 4.2)$. Bütün değişimler 9. iterasyon civarında $0.1$'in altına iner: $(50.38,\ 20.10,\ 4.87)$. Tam çözüm $(50,\ 20,\ 5)$.

**Soru 2 (ekrandan, 00:25:00).** $x=\sqrt{3}$ değerini Newton-Raphson yöntemini kullanarak bulunuz. Başlangıç değeri $x_0=0.5$, hata $0.005$.

> **Çözüm:** $f(x)=x^2-3$, $f'(x)=2x$, $x_{n+1}=x_n-\frac{x_n^2-3}{2x_n}$. İterasyonlar (ara adımlar eklendi, python ile denetlendi): $x_1=3.25$, $x_2\approx2.0865$, $x_3\approx1.7622$, $x_4\approx1.7323$, $x_5\approx1.73205$. Farklar $2.75$, $1.16$, $0.32$, $0.030$, $0.00026$. Fark ancak 5. adımda $0.005$'in altına iner, ama bu her adımda kontrol edilerek görülmelidir. Sonuç $\sqrt{3}\approx1.7321$.

**Soru 3 (ekrandan, 00:25:00).** $\cos\left(\frac{\pi}{5}\right)$'in değerini 4. dereceden Maclaurin serisi açılımı yaparak hesaplayınız. Ortaya çıkan kesme hatasını bulunuz. Hesaplamalarınızda 4 ondalık basamak kullanınız.

> **Çözüm (derste verilmedi):** $\cos x\approx1-\frac{x^2}{2!}+\frac{x^4}{4!}$, $x=\frac{\pi}{5}\approx0.6283$. $\frac{x^2}{2}\approx0.1974$, $\frac{x^4}{24}\approx0.0065$. Sonuç $1-0.1974+0.0065=0.8091$. Gerçek değer $\cos(\pi/5)\approx0.8090$, kesme hatası yaklaşık $0.0001$ (python ile denetlendi).

**Soru 4 (ekrandan, 00:45:00).** $f(x)=4x$ fonksiyonunun $x_i=5$ noktasındaki türevini $h=0.05$ aralıkla geri farklar yöntemiyle bulunuz.

> **Çözüm:** $\frac{f(5)-f(4.95)}{0.05}=\frac{20-19.8}{0.05}=4$.

**Soru 5 (ekrandan, 00:50:00).** $f(x)=e^x$ fonksiyonunun $x=1$ noktasındaki türevini $h=0.1$ kullanarak her üç yöntemle hesaplayınız.

> **Çözüm:** İleri $\approx2.86$, geri $\approx2.59$, merkezi $\approx2.72$, analitik $2.7183$.

**Soru 6 (ekrandan, 00:55:00).** $f(x)=x^2$ fonksiyonunun $x=1$ noktasındaki türevini $h=0.1$ kullanarak her üç yöntemle hesaplayınız.

> **Çözüm:** Geri $1.9$, ileri $2.1$, merkezi $2.0$, analitik $2$.

**Soru 7 (derste sözlü, 01:24:01).** Taylor serisini üçüncü dereceden türeve göre (dördüncü kuvvete kadar) açıp bir fonksiyonun üçüncü mertebeden türevinin sayısal formülünü ispatlayınız.

<!-- BELİRSİZ: Çalışma sorusunun slaytındaki hedef formül görünmüyor. -->

> **Çözüm (derste verilmedi):** $f(x_i+h)$, $f(x_i+2h)$, $f(x_i+3h)$ açılır. $f'$ ve $f''$ terimleri yok edilecek biçimde sırasıyla $3$, $-3$ ve $1$ katsayılarıyla birleştirilir ve $-f(x_i)$ eklenir. Sonuç: $f'''_i\approx\frac{1}{h^3}\left[-f_i+3f_{i+1}-3f_{i+2}+f_{i+3}\right]$. Örneğin $f=\sin x$, $x=1$, $h=0.01$ için $-0.528$ verir, gerçek değer $-\cos1\approx-0.540$ (python ile denetlendi).

**Soru 8 (ekrandan, 01:25:00).** $f(x)=2x^2+1$ fonksiyonunun $x=2$'deki yaklaşık türevini gördüğünüz tüm yöntemlerle hesaplayınız. $h=0.1$, analitik çözüm $f'(2)=8$. (a) Basit ileri farkla, (b) Taylor serisiyle iki noktalı ileri farkla.

> **Çözüm (derste verilmedi):** $f(2)=9$, $f(2.1)=9.82$, $f(2.2)=10.68$, $f(1.9)=8.22$. (a) İleri fark: $\frac{9.82-9}{0.1}=8.2$. (b) Taylor: $\frac{-3(9)+4(9.82)-10.68}{0.2}=\frac{1.6}{0.2}=8$. Geri fark $7.8$, merkezi fark $8.0$ (python ile denetlendi).

**Soru 9 (derste sözlü, 01:20:17).** $f(x)=x^2$ için $x=4$ noktasında, $h=0.1$ ile Taylor serisinden çıkan ileri formülü kullanarak ikinci türevi hesaplayınız.

> **Çözüm:** $\frac{16-2(16.81)+17.64}{0.01}=2$ (son adım eklendi).

**Soru 10 (derste sözlü, 01:29:28).** Bir dizide $[4,8,3,7,10]$ değerleri olsun. Dizinin birinci mertebeden (ileri fark) türevini bulunuz.

> **Çözüm:** $[4,-5,4,3]$.

**Soru 11 (ekrandan, 01:50:00).** $\int_0^1\frac{1}{1+x^2}dx$ integralini $n=4$ alarak trapez yöntemiyle hesaplayınız ve gerçek değerle karşılaştırınız.

> **Çözüm:** $0.78279$; gerçek $\pi/4=0.78539$; hata $0.0026$. $n=9$ için $0.78488$, hata $0.00051$.

**Soru 12 (ekrandan, 02:00:00).** $y=x^3$ eğrisinin $x=-1$, $x=2$ ve $Ox$ ekseni ile sınırlı bölgenin alanı nedir? (Simpson, her parçada $n=4$)

> **Çözüm:** $S_1=0.25$, $S_2=4$, toplam $4.25$ birim kare.

**Soru 13 (ekrandan, 02:15:00).** $(x^2-1)(x+2)$ fonksiyonunun $[-2,-1]$ aralığındaki integralini $n=4$ ile Simpson yöntemiyle hesaplayınız.

> **Çözüm:** $0.4166$ birim kare. Trapez kuralı $0.391$ verir.

## Dersin Toparlaması

Ders, ara sınavdaki Gauss-Seidel ve Newton-Raphson sorularının çözümüyle başladı. Bu çözümler durma koşulunun her iterasyonda ve bütün değişkenler için kontrol edilmesi gerektiğini gösterdi. Ardından sayısal türev işlendi. Basit ileri, geri ve merkezi farklar, türevin limit tanımından gelir. Taylor serisi kullanılarak üç noktalı birinci ve ikinci türev formülleri türetildi. Aynı fark mantığı dizilere ve ayrık işaretlere uygulandı.

İkinci bölümde sayısal integral, fonksiyonu parça parça polinomlarla değiştirme düşüncesiyle anlatıldı. Trapez kuralı doğru, Simpson 1/3 kuralı parabol, Simpson 3/8 kuralı kübik polinom uydurur. Aralık ne kadar çok parçaya bölünürse sonuç gerçek değere o kadar yaklaşır. İki katlı integral aynı kuralların iç içe uygulanmasıyla çözülür. Son olarak MATLAB'de `diff` ile ayrık türev ve `syms` ile sembolik türev gösterildi. Sonraki konu interpolasyon ve regresyondur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
