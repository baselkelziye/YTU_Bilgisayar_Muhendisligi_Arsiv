# Ders 3 Çalışma Özeti

## Genel Konular

- Enterpolasyonun tanımı ve kullanım alanları
  - Enterpolasyon, tablo hâlinde değerleri verilen bir değişkenin tabloda olmayan bir değerini bulmaktır (ara değer üretimi). Genel anlamda, bilinmeyen bir $f(x)$ fonksiyonunun $x_0, x_1, \ldots, x_n$ ayrık noktalarındaki $f_0, f_1, \ldots, f_n$ değerleri kullanılarak bu fonksiyon daha basit ve bilinen bir $F(x)$ fonksiyonuyla ifade edilir. $F(x)$'e enterpolasyon fonksiyonu denir (ekrandan, 00:10:00).
  - $F(x)$ polinom, üslü ifade, trigonometrik ya da özel (örneğin parçalı) bir fonksiyon olabilir. Genelde polinom kullanılır; periyodik değerlerde trigonometrik fonksiyonlar tercih edilir.
  - Polinomlar tercih edilir, çünkü türevleri, integralleri ve kökleri kolay bulunur.
  - Kullanım alanları: ara değer tahmini, veri çoğaltma (data augmentation), görüntü yakınlaştırma. Telefonda bir görüntüye yakınlaşınca küçük bir bölge (örneğin 150×150 piksel) büyük bir alana (500×500) enterpolasyonla sığdırılır; hissedilen bozulma buradan gelir. Vektörel görüntülerde yakınlaşma bozulma yaratmaz, raster görüntülerde yaratır.
  - Polinomun derecesine göre adlandırma: birinci derece doğrusal (linear), ikinci derece kuadratik, üçüncü derece kübik enterpolasyon.
  - Teorem 1: $f$, $[a,b]$ aralığında sürekliyse enterpolasyon fonksiyonu olarak polinom kullanılabilir; gerçek ve üretilen değerler arasındaki fark belli bir $\varepsilon$'un altında kalmalıdır.
  - Teorem 2: $f$ periyodu $2\pi$ olan sürekli bir fonksiyonsa sinüs ve kosinüslerle (Fourier serisi) ifade edilir. Bu dersin konusu değildir.
  - Verilen noktalar dışında ($[x_0, x_n]$ aralığının dışında) tahmin yapmaya ekstrapolasyon denir.
- Doğrusal enterpolasyon
  - İki noktadan geçen doğrunun üzerindeki her nokta çiftinin eğimi aynıdır: $\frac{f(x_2)-f(x_1)}{x_2-x_1} = \frac{f(x_3)-f(x_1)}{x_3-x_1}$ (ekrandan, 00:15:00). Bilinmeyen tek şey $f(x_3)$'tür.
  - Sezgisel örnek: $2 \to 6$, $4 \to 10$ verilirse $3$ için tahmin $2\cdot 3 + 2 = 8$ olur. Bu kesin değildir; iki noktadan geçen başka fonksiyonlar da olabilir.
  - Çok nokta varsa (örneğin $x$: 1, 3, 4, 5; $f$: 6, 17, 28, 35 ve aranan $3.5$) hangi iki noktanın seçileceği sorun olur. Bütün ikilileri ($\binom{4}{2}=6$ doğru) deneyip ortalama almak bir çözümdür.
  - Daha iyi çözüm parçalı (piecewise) fonksiyon, yani spline enterpolasyonudur: her ardışık aralık için ayrı doğru kurulur, aranan nokta hangi aralıktaysa o doğru kullanılır. Doğrusal, kuadratik ve kübik spline vardır.
  - Doğru denklemi yoluyla: $F(x) = Ax + B$ yazılır, iki nokta yerine konur, iki bilinmeyenli denklem çözülür: $A\,a + B = f(a)$, $A\,b + B = f(b)$, buradan $A = \frac{f(a)-f(b)}{a-b}$.
- Eğrisel (kuadratik) enterpolasyon
  - 1. yol: $F(x) = Ax^2 + Bx + C$ alınır, üç nokta yerine konur ve üç bilinmeyenli doğrusal denklem sistemi (Cramer, Gauss vb.) çözülür.
  - 2. yol (doğrudan formül): $f(x) = b_0 + b_1(x-x_0) + b_2(x-x_0)(x-x_1)$ (ekrandan, 00:30:00)
    - $b_0 = f(x_0)$
    - $b_1 = \dfrac{f(x_1)-f(x_0)}{x_1-x_0}$
    - $b_2 = \dfrac{\frac{f(x_2)-f(x_1)}{x_2-x_1} - \frac{f(x_1)-f(x_0)}{x_1-x_0}}{x_2-x_0}$
  - Katsayılar, uygun $x$ değerleri yerine konarak terimler sıfırlanıp sırayla bulunur ($x=x_0$ koyunca $b_0$, $x=x_1$ koyunca $b_1$). Denklem sistemi çözmek yerine hazır formüle yerine koymak yeterlidir.
- Gregory-Newton enterpolasyonu (eşit aralıklı veri)
  - Genel formül: $F(x) = f_0 + \sum_{i=1}^{n} \binom{k}{i}\Delta^i f_0$, $k = \frac{x - x_0}{h}$ (ekrandan, 00:40:00).
  - Açık hâli: $F(x) = f_0 + \frac{x-x_0}{h}\Delta f_0 + \frac{(x-x_0)(x-x_1)}{h^2}\frac{\Delta^2 f_0}{2!} + \frac{(x-x_0)(x-x_1)(x-x_2)}{h^3}\frac{\Delta^3 f_0}{3!} + \cdots$
  - $x_0 = 0$ ve $h = 1$ ise sade hâli: $F(x) = f_0 + x\,\Delta f_0 + \frac{x(x-1)}{2!}\Delta^2 f_0 + \frac{x(x-1)(x-2)}{3!}\Delta^3 f_0 + \cdots$
  - Katsayılar ileri fark tablosundaki her sütunun ilk değeridir. Bir sütun sabitlenince sonraki sütun sıfır olur; o terimden sonrası yazılmaz. Polinomun derecesi sabitlenen sütunun derecesidir.
  - Formül, sonlu farklarla genişletilmiş bir Taylor açılımına benzer.
- Değişken dönüşümü ile Gregory-Newton (eşit aralıklı olmayan $x$)
  - $x$ değerleri sabit adımla artmıyorsa, $0, 1, 2, \ldots$ diye artan yardımcı bir $z$ değişkeni tanımlanır. Önce $x = g(z)$ ilişkisi (x sütununun fark tablosuyla) bulunur, sonra $f$ değerleri $z$'ye göre Gregory-Newton ile yazılır (ara enterpolasyon formülü), en son $z$ yerine $x$ cinsinden ifadesi konur.
- Lagrange enterpolasyonu
  - Aralıklar eşit olsun olmasın kullanılabilir: $g(x) = \sum_{i=0}^{n} L_i(x)\,y_i$, $L_i(x) = \prod_{j=0,\ j\ne i}^{n} \dfrac{x - x_j}{x_i - x_j}$ (ekrandan, 01:20:00).
  - $j \ne i$ şartı paydanın sıfır olmasını önler. $L_i$ paydasında hep $x_i$ vardır; paydan $x_i$ dışındaki bütün $x_j$'ler çıkarılır.
  - Kodlaması kolaydır: iç içe iki döngü (çarpım ve toplam).
- Python ve araçlar
  - SciPy kütüphanesinde doğrusal, kübik, kübik spline gibi enterpolasyon fonksiyonları ve `scipy.interpolate.lagrange` hazırdır (ekrandan, 01:30:00).
  - Enterpolasyon fonksiyonu verilen noktalardan geçmek zorundadır; noktalar arasında ise gerçek fonksiyonla örtüşmek zorunda değildir.
  - Grafik çizmek ve kökleri gözle kontrol etmek için Desmos gibi bir grafik aracı kullanılabilir.
- Kök bulma algoritmalarında durma koşulu
  - Kullanıcıdan sabit iterasyon sayısı istemek yerine kullanıcıdan bir $\varepsilon$ alınır ve ardışık iki kök tahmini arasındaki fark izlenir: $|x_{n+1} - x_n| < \varepsilon$ olunca durulur.
  - Newton-Raphson'da türev analitik (kullanıcıdan alınan ya da sembolik hesaplanan) ya da sayısal türev olarak kullanılabilir. Karmaşık fonksiyonlarda sayısal türev pratik bir seçenektir.
  - Bir fonksiyon metnini (logaritma, üstel, trigonometrik, polinom terimleri) ayrıştırıp yapı (struct) tabanlı bir veri yapısında tutmak, fonksiyonu herhangi bir $x$ için hesaplamayı kolaylaştırır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Gregory-Newton formülünün en genel hâli ($h$ ve $x_0$ içeren) ezberlenmelidir
  - Hoca formülün bilinmesi gerektiğini söyledi. $x_0 = 0$, $h = 1$ alınınca sade hâli kendiliğinden çıkar.
- Fark tablosu doğru hesaplanırsa bulunan polinom tablodaki her değeri tam verir
  - Kontrol için tablodan bir nokta yerine konmalıdır. Fark tablosunda yapılan küçük bir hata ileri sütunlara yayılır ve sonucu bozar.
- Faktöriyeller binom katsayısından gelir
  - $\Delta^2 f_0$ teriminin $2!$'e, $\Delta^3 f_0$ teriminin $3!$'e bölünmesi $\binom{k}{i} = \frac{k(k-1)\cdots(k-i+1)}{i!}$ katsayısından kaynaklanır.
- Enterpolasyon fonksiyonu verilen noktalardan mutlaka geçer.
- Durma koşulu olarak sabit iterasyon sayısı kullanılmamalıdır
  - Ardışık iki tahmin arasındaki farkın mutlak değeri kullanıcıdan alınan $\varepsilon$ ile karşılaştırılmalıdır.

## Kısa Tekrar Notları

- Enterpolasyon: tabloda olmayan ara değeri, tablodan kurulan $F(x)$ ile bulmak. Aralık dışı tahmin: ekstrapolasyon.
- Doğrusal: eğim eşitliği $\frac{f(x_2)-f(x_1)}{x_2-x_1} = \frac{f(x_3)-f(x_1)}{x_3-x_1}$.
- Çok nokta varsa parçalı (spline) enterpolasyon: aranan noktanın aralığındaki parça kullanılır.
- Kuadratik doğrudan formül: $b_0 = f(x_0)$, $b_1$ birinci bölünmüş fark, $b_2$ ikinci bölünmüş fark.
- Gregory-Newton: $F(x) = f_0 + \frac{x-x_0}{h}\Delta f_0 + \frac{(x-x_0)(x-x_1)}{2!\,h^2}\Delta^2 f_0 + \cdots$; katsayılar fark tablosunun ilk satırı.
- Eşit aralıklı olmayan $x$: yardımcı $z = 0, 1, 2, \ldots$; önce $x(z)$, sonra $f(z)$, en son $z \to x$.
- Lagrange: $g(x) = \sum L_i(x) y_i$, $L_i(x) = \prod_{j\ne i}\frac{x-x_j}{x_i-x_j}$; eşit aralık gerekmez.
- Örnek sonuçlar: $f(x) = 2x^2 - 5x + 1$, $f(2.5) = 1$; $F(x) = 3x^3 - 2x^2 + x - 4$; $F(x) = 4x^2 - 4x + 2$; $F(x) = x^2 + 1$; $F(x) = x^2 - 4x + 7$; $g(x) = 2x^2 + 4x - 5$.

## Detaylı Açıklamalar

- **Doğrusal enterpolasyon örneği (ekrandan, 00:25:00):** Tablo $x$: −2, −1, 0, 1, 3, 4, 6; $f(x)$: −0.909297, −0.841471, 0, 0.841471, 0.141120, −0.756802, −0.279415.
  - a) $f(2)$, $x=1$ ve $x=3$ ile: $\frac{0.141120 - 0.841471}{2} = \frac{f(2) - 0.841471}{1}$, buradan $f(2) = 0.4912955$.
  - b) $f(2)$, $x=-2$ ve $x=6$ ile: $\frac{f(6)-f(-2)}{6-(-2)} = \frac{f(2)-f(6)}{2-6}$. Sonuç derste hesaplanmadı; yerine koyunca $f(2) \approx -0.594356$ çıkar (ajan hesabı).
  - Uzak noktalar seçildiğinde tahmin çok değişir; bu yüzden aranan noktaya en yakın noktaları seçmek önemlidir.
- **Kuadratik örnek (ekrandan, 00:35:00):** $(1,-2)$, $(2,-1)$, $(3,4)$ noktaları, $x = 2.5$ isteniyor.
  - $b_0 = -2$, $b_1 = \frac{-1-(-2)}{2-1} = 1$, $b_2 = \frac{\frac{4-(-1)}{3-2} - \frac{-1-(-2)}{2-1}}{3-1} = \frac{5-1}{2} = 2$.
  - $f(x) = -2 + (x-1) + 2(x-1)(x-2) = 2x^2 - 5x + 1$, $f(2.5) = 1$.
- **Gregory-Newton, $x_0 = 0$, $h = 1$ (ekrandan, 00:45:00 ve 00:50:00):** $x$: 0..6; $f$: −4, −2, 14, 62, 160, 326, 578.
  - $\Delta f$: 2, 16, 48, 98, 166, 252; $\Delta^2 f$: 14, 32, 50, 68, 86; $\Delta^3 f$: 18, 18, 18, 18 (sabit, ara adım eklendi); $\Delta^4 f = 0$.
  - $F(x) = -4 + 2x + \frac{x(x-1)}{2!}14 + \frac{x(x-1)(x-2)}{3!}18 = 3x^3 - 2x^2 + x - 4$.
  - Kontrol: $F(5) = 375 - 50 + 5 - 4 = 326$.
- **Gregory-Newton, $x_0 = 2$, $h = 2$ (derste sözlü, 00:49:17-00:52:21):** $f_0 = 10$, $\Delta f_0 = 40$, $\Delta^2 f_0 = 32$, $\Delta^3 f_0 = 0$.
  - $F(x) = 10 + \frac{x-2}{2}\cdot 40 + \frac{(x-2)(x-4)}{2^2}\cdot\frac{32}{2!} = 4x^2 - 4x + 2$.
  - Kontrol: $F(8) = 226$, $F(10) = 362$. <!-- BELİRSİZ: Bu örneğin tablosu karelerde görünmüyor; f0, ilk farklar ve kontrol değerleri altyazıdan alındı ve python ile tutarlı bulundu (x = 2, 4, 6, 8, 10 için 10, 50, 122, 226, 362). -->
- **Değişken dönüşümü örneği (ekrandan, 00:55:00 ve 01:05:00):** $x$: −1, 0, 3, 8, 15, 24; $f$: 2, 1, 10, 65, 226, 577.
  - $f$ fark tablosu: $\Delta f$: −1, 9, 55, 161, 351; $\Delta^2 f$: 10, 46, 106, 190; $\Delta^3 f$: 36, 60, 84; $\Delta^4 f$: 24, 24.
  - $z$: 0..5 için $x$ tablosu: $\Delta x$: 1, 3, 5, 7, 9; $\Delta^2 x$: 2, 2, 2, 2. Buradan $x = -1 + z + \frac{z(z-1)}{2}\cdot 2 = z^2 - 1$, yani $z = \mp\sqrt{x+1}$.
  - $f(z) = 2 - z + 10\frac{z(z-1)}{2!} + 36\frac{z(z-1)(z-2)}{3!} + 24\frac{z(z-1)(z-2)(z-3)}{4!} = z^4 - 2z^2 + 2$ (ara enterpolasyon formülü).
  - $f(x) = (\mp\sqrt{x+1})^4 - 2(\mp\sqrt{x+1})^2 + 2 = x^2 + 1$. Çift kuvvetler nedeniyle işaret önemsizdir.
- **Eşit aralıklı veri, iki yol (derste sözlü, 01:00:40-01:04:08):** $x$: 2, 4, 6, 8, 10; $f_0 = 3$, $\Delta f_0 = 4$, $\Delta^2 f_0 = 8$.
  - Değişken dönüşümüyle: $x = 2 + 2z$, $z = \frac{x-2}{2}$; $f(z) = 3 + 4z + 8\frac{z(z-1)}{2} = 4z^2 + 3$; $f(x) = (x-2)^2 + 3 = x^2 - 4x + 7$.
  - Doğrudan genel formülle: $F(x) = 3 + \frac{x-2}{2}\cdot 4 + \frac{(x-2)(x-4)}{2^2}\cdot\frac{8}{2!} = x^2 - 4x + 7$. İki yol aynı sonucu verir. <!-- BELİRSİZ: Bu örneğin f tablosu karelerde görünmüyor; değerler altyazıdan alındı. -->
- **Lagrange, üç nokta (ekrandan, 01:20:00):** $x_i$: 0, 1, 3; $y_i$: −5, 1, 25; $n = 2$.
  - $L_0(x) = \frac{(x-1)(x-3)}{(0-1)(0-3)} = \frac{1}{3}(x-1)(x-3)$
  - $L_1(x) = \frac{(x-0)(x-3)}{(1-0)(1-3)} = -\frac{1}{2}(x^2 - 3x)$
  - $L_2(x) = \frac{(x-0)(x-1)}{(3-0)(3-1)} = \frac{1}{6}(x^2 - x)$ (ara adım eklendi)
  - $g(x) = -5L_0(x) + 1\cdot L_1(x) + 25L_2(x) = 2x^2 + 4x - 5$ (ajan tarafından sadeleştirildi ve python ile doğrulandı).
- **Lagrange, dört nokta (ekrandan, 01:35:00):** $x_i$: 3, 7, 15, 22; $y_i$: 1, −8, −22, −9; $n = 3$.
  - $L_0 = -\frac{1}{912}(x-7)(x-15)(x-22)$, $L_1 = \frac{1}{480}(x-3)(x-15)(x-22)$, $L_2 = -\frac{1}{672}(x-3)(x-7)(x-22)$, $L_3 = \frac{1}{1995}(x-3)(x-7)(x-15)$.
  - $g(x) = 1\cdot L_0 - 8L_1 - 22L_2 - 9L_3$; python ile $g(4) \approx -1.0297$, $g(10) \approx -14.9737$.
  - Ders sonrası not: Hoca $x = 4$ için "interpolasyon değil, ekstrapolasyon" dedi; $4$, $[3, 22]$ aralığında olduğu için bu bir enterpolasyondur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
