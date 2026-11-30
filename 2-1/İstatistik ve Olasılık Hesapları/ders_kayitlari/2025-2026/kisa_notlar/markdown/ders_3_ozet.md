# Ders 3 Çalışma Özeti

## Genel Konular

- Neden ortak dağılım?
  - Gerçek hayatta çoğu zaman birden fazla rastgele değişkenle ilgileniriz ve bunlar birbiriyle ilişkili olabilir. Örnek olarak bir ailedeki kişi sayısı, aile geliri ve aile bireylerinin yaşı verildi. Bu değişkenleri birlikte incelemek için ortak (joint) dağılım kullanılır.
  - Ders, olaylar için daha önce görülen kavramların (koşullu olasılık, bağımsızlık, toplam olasılık) önce kesikli, sonra sürekli rastgele değişkenlere taşınması olarak kurgulandı.
- Kesikli ortak dağılım: ortak PMF (ekrandan, 00:10:00)
  - Ortak PMF: $P_{XY}(x,y) = P(X=x, Y=y)$. Olasılıklar negatif değildir ve toplamları 1'dir. Ortak değer kümesi $R_{XY}$ tanımlanır.
  - Ortak PMF üç boyutlu uzayda, $(x,y)$ noktalarına yerleştirilmiş nokta kütleleri olarak düşünülebilir.
- Marjinal PMF (ekrandan, 00:10:00)
  - Tek bir değişkenin PMF'sine, ortak dağılım bağlamında marjinal denir.
  - $P_X(x) = \sum_{y_j \in R_Y} P_{XY}(x, y_j)$, $P_Y(y) = \sum_{x_i \in R_X} P_{XY}(x_i, y)$.
  - Marjinal, diğer değişken üzerinden toplanarak ("summing out") elde edilir; bu, toplam olasılık yasasıyla ilişkilidir. Ekrandaki örnek: $P_X(1) = \sum_y P_{XY}(1,y)$.
- Ortak CDF ve dikdörtgen olasılığı
  - $F_{XY}(x,y) = P(X \le x, Y \le y)$. Dikdörtgen olasılık formülü önceki derste görülmüştü, burada hatırlatıldı (formül sürekli kısımda ekrandan aşağıda).
- Koşullu PMF (ekrandan, 00:15:00)
  - $P_{X|Y}(x_i|y_j) = P(X=x_i \mid Y=y_j) = \dfrac{P_{XY}(x_i,y_j)}{P_Y(y_j)}$.
  - Sabit bir $y_j$ için $\sum_{x_i} P_{X|Y}(x_i|y_j) = 1$; yani her $y_j$ için geçerli bir PMF elde edilir.
  - Yorumu: $Y = y_j$ gözlendikten sonra $X$ hakkındaki bilgimizi günceller.
- Bağımsızlık
  - $Y$'nin değerini bilmek $X$'in olasılığını değiştirmiyorsa (ya da tersi) $X$ ve $Y$ bağımsızdır.
  - Eşdeğer biçim: her $x$ ve her $y$ için $P_{XY}(x,y) = P_X(x)\,P_Y(y)$. "Her $x$, her $y$ için" koşulu önemlidir.
- Koşullu beklenen değer
  - $E[X \mid Y=y] = \sum_{x_i} x_i \, P_{X|Y}(x_i|y)$.
  - $E[X|Y]$ bir rastgele değişkendir ve $Y$'nin fonksiyonudur. $Y=y$ bilindiğinde $X$ için en iyi tahmin olarak düşünülebilir.
- Toplam olasılık ve toplam beklenen değer yasaları (ekrandan, 00:20:00)
  - $P(X \in A) = \sum_{y_j \in R_Y} P(X \in A \mid Y=y_j)\, P_Y(y_j)$.
  - Yinelenen beklenen değer: $E[X] = E\big[E[X|Y]\big]$.
- Uygulama: geometrik dağılımın beklenen değeri (ekrandan, 00:20:00)
  - $X \sim \text{Geometric}(p)$: ilk başarıya (ilk yazıya, H) kadar yapılan atış sayısı. İlk atışa koşullanır.
  - $E[X] = E[X|H]\,P(H) + E[X|T]\,P(T) = 1 \cdot p + (1 + E[X])(1-p)$, buradan $E[X] = \dfrac{1}{p}$.
  - İlk atış tura gelirse bir atış harcanmıştır ve hafızasızlık özelliği sayesinde geri kalan bekleme yine aynı dağılıma sahiptir.
- Koşullu varyans ve toplam varyans yasası (ekrandan, 00:30:00)
  - $\mathrm{Var}(X|Y=y) = E[X^2|Y=y] - \big(E[X|Y=y]\big)^2$.
  - $\mathrm{Var}(X) = E\big[\mathrm{Var}(X|Y)\big] + \mathrm{Var}\big(E[X|Y]\big)$.
  - Sezgi: ilk terim grupların içindeki ortalama varyans, ikinci terim grup ortalamaları arasındaki varyanstır.
  - Örnek veri: $X$ boy (cm), $Y$ ülke. A: $\{164,165,166\}$, $E[X|A]=165$; B: $\{174,175,176\}$, $E[X|B]=175$; C: $\{184,185,186\}$, $E[X|C]=185$. Varyansların hesabı ve formülün kontrolü evde yapılmak üzere bırakıldı.
- İki rastgele değişkenin fonksiyonu (ekrandan, 00:35:00)
  - $Z = g(X,Y)$ ise $P_Z(z) = \sum_{(x_i,y_j) \in A_z} P_{XY}(x_i,y_j)$, burada $A_z = \{(x_i,y_j) : g(x_i,y_j) = z\}$.
  - İki değişkenli LOTUS: $E[g(X,Y)] = \sum_{(x_i,y_j) \in R_{XY}} g(x_i,y_j)\, P_{XY}(x_i,y_j)$.
  - Beklenen değerin doğrusallığı: $E[X+Y] = E[X] + E[Y]$, bağımsızlıktan bağımsız olarak her zaman doğrudur.
- Örnek: maksimum ve minimum
  - $X$, $Y$ bağımsız kesikli, $Z = \max(X,Y)$, $W = \min(X,Y)$.
  - $F_Z(z) = P(\max(X,Y) \le z) = P(X \le z, Y \le z) = F_X(z)\,F_Y(z)$ (bağımsızlıktan). Minimum öğrencinin kendi araştırmasına bırakıldı.
- Sürekli ortak dağılımlar (ekrandan, 00:40:00)
  - Kesikliden sürekliye geçişte PMF yerine PDF, toplam yerine integral, $P(X=x)$ yerine $f_X(x)\,dx$ gelir.
  - Ortak süreklilik: $P((X,Y) \in A) = \iint_A f_{XY}(x,y)\,dx\,dy$.
  - Özellikler: $f_{XY}(x,y) \ge 0$ ve $\iint_{\mathbb{R}^2} f_{XY}(x,y)\,dx\,dy = 1$.
  - Ortak yoğunluk iki boyutlu düzlem üzerinde bir yüzeydir; bir bölge üzerindeki çift katlı integral o bölgenin olasılığını verir.
- Marjinal ve koşullu PDF, bağımsızlık (ekrandan, 00:45:00)
  - $f_X(x) = \int_{-\infty}^{\infty} f_{XY}(x,y)\,dy$, $f_Y(y) = \int_{-\infty}^{\infty} f_{XY}(x,y)\,dx$.
  - $f_{X|Y}(x|y) = \dfrac{f_{XY}(x,y)}{f_Y(y)}$, $f_{Y|X}(y|x) = \dfrac{f_{XY}(x,y)}{f_X(x)}$.
  - $X$ ve $Y$ bağımsız $\iff$ $f_{XY}(x,y) = f_X(x)\, f_Y(y)$.
- Sürekli örnekler
  - Olasılık hesabı: $f_{XY} = x + cy$ ($0 \le x,y \le 1$), $c = \tfrac{2}{3}$ alınarak $P(0 \le X \le \tfrac12, 0 \le Y \le \tfrac12)$ (ekrandan, 01:05:00).
  - Üçgen bölge: $f_{XY} = c x^2 y$, $0 \le y \le x \le 1$; $c = 10$ ve marjinaller (ekrandan, 01:10:00).
  - Koşullu yoğunluk, bağımsızlık testi, toplam beklenen değer ve iki değişkenli LOTUS örnekleri (ayrıntılar aşağıda).
- Ortak CDF (ekrandan, 01:15:00)
  - $F_{XY}(x,y) = P(X \le x, Y \le y) = \int_{-\infty}^{y}\int_{-\infty}^{x} f_{XY}(u,v)\,du\,dv$; $u$, $v$ kukla (dummy) değişkenlerdir.
  - $f_{XY}(x,y) = \dfrac{\partial^2}{\partial x \partial y} F_{XY}(x,y)$.
  - Özellikler: $F_X(x) = F_{XY}(x,\infty)$, $F_Y(y) = F_{XY}(\infty,y)$, $F_{XY}(\infty,\infty)=1$, $F_{XY}(-\infty,y) = F_{XY}(x,-\infty) = 0$, $F_{XY}$ iki argümanında da süreklidir.
  - Dikdörtgen olasılığı: $P(x_1 < X \le x_2, y_1 < Y \le y_2) = F_{XY}(x_2,y_2) - F_{XY}(x_1,y_2) - F_{XY}(x_2,y_1) + F_{XY}(x_1,y_1)$ <!-- BELİRSİZ: karede formülün yalnız ilk iki terimi görünüyor, son iki terim standart formülden tamamlandı -->
- Koşullu PDF ve CDF (ekrandan, 01:20:00)
  - $f_{X|Y}(x|y) = \dfrac{f_{XY}(x,y)}{f_Y(y)}$, $f_Y(y) > 0$ koşuluyla.
  - $P(X \in A | Y=y) = \int_A f_{X|Y}(x|y)\,dx$; $F_{X|Y}(x|y) = \int_{-\infty}^{x} f_{X|Y}(u|y)\,du$.
  - $E[X|Y=y] = \int_{-\infty}^{\infty} x\, f_{X|Y}(x|y)\,dx$; $\mathrm{Var}(X|Y=y) = E[X^2|Y=y] - (E[X|Y=y])^2$.
- Sürekli değişkenlerde bağımsızlık (ekrandan, 01:25:00)
  - $f_{XY} = f_X f_Y$ her $x,y$ için; eşdeğer olarak $F_{XY} = F_X F_Y$.
  - Sonuçlar: $f_{X|Y}(x|y) = f_X(x)$, $f_{Y|X}(y|x) = f_Y(y)$, $E[XY] = E[X]E[Y]$, $E[g(X)h(Y)] = E[g(X)]E[h(Y)]$.
  - Hızlı test: $f_{XY}(x,y) = f_1(x) f_2(y)$ biçiminde ayrışıyorsa bağımsızdır. Karşı örnek: bölge değişkenleri birbirine bağlıyorsa (ör. $0 < x < y < 1$) bağımsız değildir.
- Sürekli toplam yasalar (ekrandan, 01:30:00)
  - $P(A) = \int_{-\infty}^{\infty} P(A|X=x) f_X(x)\,dx$.
  - $E[Y] = \int_{-\infty}^{\infty} E[Y|X=x] f_X(x)\,dx = E[E[Y|X]]$.
  - $\mathrm{Var}(Y) = E[\mathrm{Var}(Y|X)] + \mathrm{Var}(E[Y|X])$.
- Sürekli iki değişkenli LOTUS: $E[g(X,Y)] = \iint g(x,y) f_{XY}(x,y)\,dx\,dy$.

## Hocanın Özellikle Vurguladığı Kısımlar

- İntegral sınırları
  - Formüller $-\infty$ ile $+\infty$ arasında yazılır, ama gerçek uygulamada yoğunluğun tanımlı olduğu bölge dikkate alınmalıdır; sınırlar $0$, $1$ ya da başka bir değer olabilir. Yanlış sınır en sık yapılan hatadır. Ders özeti slaytında da "integral sınırları kritiktir, ortak PDF'nin tanım bölgesine dikkat edin" uyarısı vardır (ekrandan, 01:35:00).
  - Üçgen bölge örneğinde iç integralin sınırı ($y$ için $0$'dan $x$'e, $x$ için $y$'den $1$'e) çözümün anahtarıdır.
- Marjinal yoğunluk parçalı yazılmalıdır
  - Bulunan marjinal yalnız tanım aralığında geçerlidir; dışarıda 0 olduğu belirtilmelidir.
- Aynı fikirler üç kez tekrar ediyor
  - Olaylar, kesikli rastgele değişkenler ve sürekli rastgele değişkenler için aynı yapı (ortak, marjinal, koşullu, bağımsızlık, toplam yasalar) kurulur; yalnız toplam ile integral yer değiştirir.
- Bağımsızlık için pratik ipucu
  - Bölge değişkenleri birbirine bağlıyorsa (ör. $y \le x$) değişkenler bağımsız değildir.
- Kitaptan çalışma
  - Ders yalnız özet ve genel bakıştır; kitaptan çalışmak ve alıştırmaları çözmek gerekir.

## Kısa Tekrar Notları

- Ortak PMF: $P_{XY}(x,y) = P(X=x,Y=y)$; ortak PDF: $P((X,Y)\in A) = \iint_A f_{XY}\,dx\,dy$.
- Marjinal: diğer değişken üzerinden topla (kesikli) ya da integral al (sürekli).
- Koşullu: ortak / marjinal. Sabit koşul için geçerli bir PMF/PDF verir.
- Bağımsızlık: ortak = marjinallerin çarpımı (her $x,y$ için).
- $E[X] = E[E[X|Y]]$; $\mathrm{Var}(X) = E[\mathrm{Var}(X|Y)] + \mathrm{Var}(E[X|Y])$.
- Geometrik dağılım: ilk atışa koşullanarak $E[X] = 1/p$.
- $E[X+Y] = E[X]+E[Y]$ her zaman; $E[XY] = E[X]E[Y]$ yalnız bağımsızlıkta (slaytta bağımsızlığın sonucu olarak).
- $\max$ için CDF: $F_Z(z) = F_X(z)F_Y(z)$ (bağımsız $X,Y$).
- Ortak CDF'den yoğunluk: $f_{XY} = \partial^2 F_{XY} / \partial x \partial y$.
- Çözüm stratejisi (ekrandan, 01:35:00): ortak PDF ve bölgeyi belirle, gerekirse normalleştirme sabitini bul, marjinalleri integralle bul, gerekirse bağımsızlığı kontrol et, koşullu olasılık kurallarını uygula, toplam olasılık yasalarını kullan.

## Detaylı Açıklamalar

- Kesikli durumda marjinal PMF
  - Ortak PMF bireysel dağılımlar hakkındaki bütün bilgiyi içerir. $X$'in marjinalini bulmak için, sabit bir $x$ değerinde $y$'nin bütün değerleri üzerinden ortak olasılıklar toplanır. Bu, $Y$'nin değerlerinin örneklem uzayını parçaladığı toplam olasılık yasasının rastgele değişken biçimidir.
- Koşullu beklenen değer neden rastgele değişkendir?
  - $E[X|Y=y]$ sabit bir $y$ için bir sayıdır. $y$ değiştikçe bu sayı değişir; bu yüzden $E[X|Y]$, $Y$'nin bir fonksiyonu, dolayısıyla bir rastgele değişkendir. Toplam beklenen değer yasası bu rastgele değişkenin beklenen değerinin $E[X]$ olduğunu söyler.
- Geometrik dağılım için koşullama hilesi
  - Doğrudan tanımla ($\sum k (1-p)^{k-1} p$) hesap geometrik seri gerektirir. Bunun yerine ilk atışa koşullanır: ilk atış yazıysa ($p$ olasılıkla) $X = 1$'dir. İlk atış turaysa ($1-p$ olasılıkla) bir atış harcanmıştır ve hafızasızlık özelliğinden dolayı kalan atış sayısının beklenen değeri yine $E[X]$'tir; bu yüzden $1 + E[X]$ yazılır. $E[X] = p + (1+E[X])(1-p)$ denkleminden $p\,E[X] = 1$, yani $E[X] = 1/p$ çıkar (ekrandan, 00:20:00).
- Toplam varyans yasasının boy örneği
  - Derste yalnız veri ve koşullu ortalamalar verildi; hesap evde yapılacaktı. Her ülkeden üç kişi olduğu ve dokuz kişinin eşit olasılıklı olduğu varsayımıyla (ajan hesabı, python ile doğrulandı): her grubun içindeki varyans $2/3$, dolayısıyla $E[\mathrm{Var}(X|Y)] = 2/3$; grup ortalamaları $165, 175, 185$ olduğundan $\mathrm{Var}(E[X|Y]) = 200/3$; toplam $\mathrm{Var}(X) = 202/3 \approx 67{,}33$. Dokuz değerin doğrudan varyansı da $67{,}33$'tür.
- Maksimumun CDF'si
  - Maksimum alışılmış bir fonksiyon olmadığından tanımdan gitmek gerekir: $\max(X,Y) \le z$ olması, hem $X \le z$ hem $Y \le z$ olması demektir. Bağımsızlık ortak olasılığı marjinallerin çarpımına çevirir ve her çarpan bir CDF değeridir.
- Olasılık hesabı örneği (ekrandan, 01:05:00)
  - $c = 2/3$ alınarak $P = \int_0^{1/2}\int_0^{1/2} \left(x + \tfrac{2}{3}y\right) dx\,dy$. Önce $x$ üzerinden: $\left[\tfrac{x^2}{2} + \tfrac{2xy}{3}\right]_{x=0}^{x=1/2} = \tfrac18 + \tfrac{y}{3}$; $x$ ortadan kalkar. Sonra $y$ üzerinden: $\left[\tfrac{y}{8} + \tfrac{y^2}{6}\right]_0^{1/2} = \tfrac{1}{16} + \tfrac{1}{24} = \tfrac{5}{48}$ (python ile doğrulandı). <!-- BELİRSİZ: karede son sonucun yalnız payı (3) görünüyor, paydası kesik; hesaplanan değer 5/48 -->
  - Ders sonrası not: $x + cy$ yoğunluğunun birim karede integrali $\tfrac12 + \tfrac{c}{2}$ olduğundan normalleştirme $c = 1$ verir; $c = 2/3$ için toplam olasılık $5/6$ olur. Hoca "diyelim ki $c$'yi bulduk" diyerek $c$'yi büyük olasılıkla slayttaki değer olarak verdi; bu örnekte değer yalnız integral tekniğini göstermek için kullanılmıştır.
- Marjinal yoğunluk örneği
  - $f_{XY} = x + \tfrac{2}{3}y$, $0 \le x,y \le 1$. $f_X(x) = \int_0^1 \left(x + \tfrac23 y\right) dy = x + \tfrac13$ ($0 \le x \le 1$), dışarıda 0; $f_Y(y) = \tfrac12 + \tfrac23 y$ ($0 \le y \le 1$). (Sonuçlar ajan tarafından hesaplandı; derste yalnız yöntem anlatıldı ve $f_Y$ atlandı.)
- Üçgen bölge örneği (ekrandan, 01:10:00)
  - $f_{XY} = c x^2 y$, $0 \le y \le x \le 1$. Bölge $y = x$ doğrusunun altında kalan üçgendir. $1 = \int_0^1 \int_0^x c x^2 y\,dy\,dx = \int_0^1 \tfrac{c x^4}{2}\,dx = \tfrac{c}{10}$, dolayısıyla $c = 10$.
  - $f_X(x) = \int_0^x 10x^2 y\,dy = 5x^4$ ($0 \le x \le 1$); $f_Y(y) = \int_y^1 10 x^2 y\,dx = \tfrac{10}{3}y(1-y^3)$ ($0 \le y \le 1$). Kare yalnız integralleri gösteriyor; son ifadeler ajan hesabıdır ve ikisinin integrali de 1'dir.
- Koşullu yoğunluk örneği
  - Altyazıya göre ortak yoğunluk $x \in [0,1]$, $y \in [0,2]$ bölgesinde tanımlı ve $x^2$, $y^2$ ve $xy$ terimleri içeriyordu. Yöntem: önce $x$ üzerinden integral alınarak $f_Y(y)$ bulunur, sonra $f_{X|Y} = f_{XY}/f_Y$ yazılır ve istenen koşullu olasılık bu koşullu yoğunluğun $x$ üzerinden integraliyle hesaplanır. <!-- BELİRSİZ: yoğunluğun tam ifadesi, koşul değeri ve integral sınırları karede yok; altyazıdaki biçim ("3x²/2 + 3y² + 2xy") birim olasılığa normalize olmuyor -->
- Bağımsızlık testi örneği
  - $x, y > 0$ için üstel bir ortak yoğunluk verildi; marjinaller birim basamak fonksiyonu $u(\cdot)$ ile yazıldı ve çarpımları ortak yoğunluğu verdiği için değişkenler bağımsız bulundu. İkinci örnekte bölge değişkenleri birbirine bağladığı için bağımlılık sonucuna varıldı. <!-- BELİRSİZ: altyazıda "2e^{-x-y}" geçiyor, bu ifade (0,∞)² üzerinde 2'ye integrallenir; yoğunluğun tam biçimi karede doğrulanamadı -->
- Toplam beklenen değer örneği
  - $X \sim \text{Uniform}(1,2)$, $Y | X \sim \text{Exponential}(X)$. $E[Y|X] = 1/X$ olduğundan $E[Y] = \int_1^2 \tfrac{1}{x}\,dx = \ln 2$ (derste söylendi).
  - Varyans (derste sonucu verilmedi, ajan hesabı): $E[\mathrm{Var}(Y|X)] = E[1/X^2] = \int_1^2 x^{-2}\,dx = \tfrac12$, $\mathrm{Var}(E[Y|X]) = \tfrac12 - (\ln 2)^2$, toplam $\mathrm{Var}(Y) = 1 - (\ln 2)^2 \approx 0{,}5195$.
- İki değişkenli LOTUS örneği
  - $f_{XY} = x + y$, $0 \le x,y \le 1$; $E[XY] = \int_0^1\int_0^1 xy(x+y)\,dx\,dy = \tfrac16 + \tfrac16 = \tfrac13$ (sonuç derste söylenmedi, python ile doğrulandı).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
