# Ders 12 Çalışma Özeti: Sonlu Farklar ve Gregory-Newton Enterpolasyonu

## Genel Konular

- Sonlu farklar ve ayrık noktalar
  - Günlük matematikte kullanılan fonksiyonlar süreklidir; bilgisayar sistemlerinde ise ayrık noktalarla çalışılır. $x_0$ başlangıç noktasına $h$ kadar artırım eklenerek $x_1 = x_0 + h$, $x_2 = x_0 + 2h$, ... elde edilir.
  - Fonksiyonun kendisi bilinmiyor, yalnız ayrık noktalardaki değerleri biliniyorsa aradaki bir değer ancak bu noktalardan geçen bir fonksiyon uydurularak tahmin edilebilir. Sonlu farklar bu tahminin (enterpolasyonun) altyapısıdır.
- Temel operatörler (ekrandan, 00:10:00)
  - Fark aralığı: ardışık iki nokta arasındaki uzaklık, $h = x_{k+1} - x_k$.
  - İleri fark: $\Delta f(x) = f(x+h) - f(x)$.
  - Geri fark: $\nabla f(x) = f(x) - f(x-h)$.
  - Merkezi fark: $\delta f(x) = f(x + h/2) - f(x - h/2)$.
  - Ortalama operatörü: $\mu f(x) = \frac{1}{2}\left[f(x + h/2) + f(x - h/2)\right]$.
  - Kaydırma (shift) operatörü: $E f(x) = f(x+h)$. $f(x+h) = f(x) + \Delta f(x)$ olduğundan $E = 1 + \Delta$ bulunur. $E^2 f(x) = f(x+2h)$, genel olarak $E^n f(x) = f(x+nh)$.
- Yüksek dereceden farklar
  - Birinci derece ileri fark: $\Delta f_i = f_{i+1} - f_i$ (ekrandan, 00:15:00).
  - İkinci derece: $\Delta^2 f_i = \Delta(\Delta f_i) = f_{i+2} - 2f_{i+1} + f_i$.
  - Üçüncü derece: $\Delta^3 f_i = f_{i+3} - 3f_{i+2} + 3f_{i+1} - f_i$.
  - Geri farkta aynı katsayılar $i, i-1, i-2, \dots$ indisleriyle gelir: $\nabla^2 f_i = f_i - 2f_{i-1} + f_{i-2}$.
  - Merkezi farkta: $\delta f_i = f_{i+1/2} - f_{i-1/2}$, $\delta^2 f_i = f_{i+1} - 2f_i + f_{i-1}$ (ekrandan, 00:20:00).
  - Genel ileri fark (binom açılımı): $\Delta^k f_0 = \sum_{i=0}^{k} (-1)^i \binom{k}{i} f_{k-i}$.
- Fark tabloları
  - $x_i$, $f(x_i)$ sütunlarının yanına birinci, ikinci, üçüncü ... dereceden fark sütunları eklenir; her sütun bir öncekinin ardışık farklarından oluşur.
  - İleri fark tablosunda her sütunun en üstteki değeri ($\Delta f_0, \Delta^2 f_0, \dots$), geri fark tablosunda en alttaki değeri kullanılır. Üstteki değeri bulmak için alttakilerin de hesaplanması gerekir, bu yüzden tablo tamamen doldurulur.
  - Eşit aralıklı olmayan noktalarda bazı kaynaklar farkı $(f_1 - f_0)/(x_1 - x_0)$ biçiminde de yazar.
- Polinomların sonlu farkı
  - $n$. dereceden bir polinomun $n$. dereceden farkı sabittir, daha yüksek dereceden farkları sıfırdır. Üçüncü dereceden polinomda $\Delta^3 P = 6 a_0 h^3$ olur.
- Fark tablosunda yanlışın yayılması (ekrandan, 00:35:00)
  - $f_3$ değerinde $\varepsilon$ kadar bir hata varsa bu hata sonraki sütunlara binom katsayılarıyla ve değişen işaretlerle yayılır: $\pm\varepsilon$, $\varepsilon, -2\varepsilon, \varepsilon$, $\varepsilon, -3\varepsilon, 3\varepsilon, -\varepsilon$, ...
  - En büyük hata, başlangıçta hatalı olan değerle aynı hizada görülür.
- Enterpolasyon kavramı
  - Tablo halinde değerleri verilen bir değişkenin tabloda olmayan bir değerini bulmaktır. Genel anlamda, bilinmeyen $f(x)$'in ayrık noktalardaki değerlerini kullanarak onu daha basit ve bilinen bir $F(x)$ (enterpolasyon fonksiyonu) ile ifade etmektir (ekrandan, 00:45:00).
  - $F(x)$ polinom, üstel, logaritmik, trigonometrik ya da özel bir fonksiyon olabilir; parçalı da tanımlanabilir. Genelde polinom kullanılır; periyodik verilerde trigonometrik fonksiyonlar tercih edilir.
  - Literatürde "curve fitting" (eğri uydurma) olarak da geçer. Parçalı tanım spline yöntemlerinin temelidir; kübik spline bu derste anlatılmadı.
- Doğrusal enterpolasyon
  - İki noktadan geçen doğru kullanılır: $\dfrac{f(x_2)-f(x_1)}{x_2-x_1} = \dfrac{f(x_3)-f(x_1)}{x_3-x_1}$ (ekrandan, 00:50:00).
  - $F(x) = Ax + B$ seçilirse $F(a)=f(a)$, $F(b)=f(b)$ koşullarından $A = \dfrac{f(b)-f(a)}{b-a}$, $B = \dfrac{b\,f(a)-a\,f(b)}{b-a}$ bulunur.
- Eğrisel (kuadratik) enterpolasyon
  - $F(x) = ax^2 + bx + c$ için üç nokta gerekir; üç bilinmeyenli üç denklem kurulup $a, b, c$ bulunur (ekrandan, 01:15:00). $n$. dereceden polinom için $n+1$ nokta gerekir.
  - Newton biçimi: $F(x) = b_0 + b_1(x-x_0) + b_2(x-x_0)(x-x_1)$; $b_0 = f(x_0)$, $b_1 = \dfrac{f(x_1)-f(x_0)}{x_1-x_0}$, $b_2 = \dfrac{\frac{f(x_2)-f(x_1)}{x_2-x_1} - \frac{f(x_1)-f(x_0)}{x_1-x_0}}{x_2-x_0}$.
- Gregory-Newton (ileri fark) enterpolasyonu
  - $F(x) = f_0 + \dfrac{k}{1!}\Delta f_0 + \dfrac{k(k-1)}{2!}\Delta^2 f_0 + \dfrac{k(k-1)(k-2)}{3!}\Delta^3 f_0 + \dots$, burada $k = \dfrac{x - x_0}{h}$ (ekrandan, 01:30:00).
  - Açık biçim: $F(x) = f_0 + \dfrac{x-x_0}{h}\Delta f_0 + \dfrac{(x-x_0)(x-x_1)}{h^2\,2!}\Delta^2 f_0 + \dfrac{(x-x_0)(x-x_1)(x-x_2)}{h^3\,3!}\Delta^3 f_0 + \dots$
  - $x_0 = 0$, $h = 1$ ise: $F(x) = f_0 + x\,\Delta f_0 + \dfrac{x(x-1)}{2!}\Delta^2 f_0 + \dfrac{x(x-1)(x-2)}{3!}\Delta^3 f_0 + \dots$
- Değişken dönüşümü
  - Noktalar $x_0 = 0$, $h = 1$ biçiminde değilse $z = 0, 1, 2, \dots$ sütunu eklenir, formül $z$ üzerinden kurulur ve sonra $z = (x - x_0)/h$ yazılarak $x$'e dönülür.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sonlu farklarda üs kuvvet değildir
  - $\Delta^2 f_0$ "ileri farkın ileri farkı" demektir, $(\Delta f_0)^2$ değildir. $\Delta f_0 = 5$ iken $\Delta^2 f_0$'a 25 yazmak bütün soruyu götürür. $E^2$ de iki kez kaydırma demektir.
- Katsayılar binom katsayılarıdır
  - $1, -2, 1$ ve $1, -3, 3, -1$ katsayıları $(x-y)^n$ açılımını ve Pascal üçgenini hatırlatır; fark tablosunda hata da aynı katsayılarla yayılır.
- Gregory-Newton'da tablonun en üstteki değerleri kullanılır
  - Fark tablosu tamamen doldurulur ama formüle her sütunun en üstteki değeri girer.
  - Fark sütunu sıfırlandığında daha ileri açmaya gerek yoktur; o terimlerin katsayısı sıfırdır.
- Formüller ezber değildir
  - Bu konular formül üzerinden işlenir; önemli olan formülü doğru uygulamaktır. Özellikle Gregory-Newton'un $x_0 = 0$, $h = 1$ biçimi bilinirse işi görür.
- Gregory-Newton ile Taylor serisi benzerliği
  - $\frac{1}{1!}, \frac{1}{2!}, \frac{1}{3!}$ katsayıları Taylor serisindeki türev katsayılarıyla aynı yapıdadır; burada türevlerin yerini sonlu farklar alır.
- Doğrusal enterpolasyonun sınırı
  - Seçilen iki noktaya göre sonuç çok değişebilir; doğrusal olmayan verilerde iyi çalışmaz. Bütün noktaları kullanan regresyon bu açıdan daha iyidir.

## Kısa Tekrar Notları

- $\Delta f(x) = f(x+h) - f(x)$, $\nabla f(x) = f(x) - f(x-h)$, $\delta f(x) = f(x+h/2) - f(x-h/2)$, $E = 1 + \Delta$.
- $\Delta^2 f_i = f_{i+2} - 2f_{i+1} + f_i$; $\Delta^3 f_i = f_{i+3} - 3f_{i+2} + 3f_{i+1} - f_i$.
- $\Delta^5 f_0 = f_5 - 5f_4 + 10f_3 - 10f_2 + 5f_1 - f_0$.
- $n$. dereceden polinomun $n$. farkı sabit, sonrakiler sıfır; kübikte $\Delta^3 P = 6 a_0 h^3$.
- Tabloda $\varepsilon$ hatası binom katsayılarıyla yayılır; en büyük hata hatalı değerin hizasındadır.
- Doğrusal enterpolasyon: iki nokta, eğim eşitliği. Kuadratik: üç nokta. $n$. derece: $n+1$ nokta.
- Gregory-Newton: $F(x) = f_0 + k\Delta f_0 + \frac{k(k-1)}{2!}\Delta^2 f_0 + \dots$, $k = (x-x_0)/h$.
- $h$ ya da $x_0$ standart değilse $z = (x-x_0)/h$ dönüşümü yapılır.
- Model doğruluğu: veri rastgele eğitim (ör. %90) ve test (ör. %10) kümelerine ayrılır, model eğitimle kurulur, testle ölçülür (accuracy).

## Detaylı Açıklamalar

- **Neden sonlu farklar?** Sürekli bir fonksiyonun formülü biliniyorsa istenen her noktadaki değer doğrudan hesaplanır. Gerçek hayatta ise genellikle formül yoktur; bir deneyden ya da sistemden toplanmış ayrık veriler vardır. Bu verilerden geçen bir fonksiyon uydurulursa tabloda olmayan bir noktanın değeri tahmin edilebilir. Bu bir tahmindir, kesin değildir; ama hiç değer olmamasından iyidir. Sonlu farklar bu tahmini yapan enterpolasyon formüllerinin yapı taşıdır.

- **Operatörler ve yüksek dereceler.** İleri fark bir noktadan $h$ ilerideki değere olan değişimi, geri fark $h$ gerideki değerden olan değişimi verir. Bu, sayısal türevdeki ileri ve geri farka benzer. İkinci derece ileri fark, birinci farkın tekrar ileri farkının alınmasıdır:
  $$\Delta^2 f_i = \Delta f_{i+1} - \Delta f_i = (f_{i+2} - f_{i+1}) - (f_{i+1} - f_i) = f_{i+2} - 2f_{i+1} + f_i.$$
  Aynı işlem bir kez daha uygulanınca $1, -3, 3, -1$ katsayıları çıkar. Geri ve merkezi farklarda da katsayılar aynıdır; yalnız indisler değişir. Genel ileri fark formülü $k = 5$ için uygulandığında (ekrandan, 00:25:00): $i = 0$'dan $5$'e kadar $(-1)^i\binom{5}{i} f_{5-i}$ terimleri $f_5, -5f_4, 10f_3, -10f_2, 5f_1, -f_0$ olur ve toplam $\Delta^5 f_0 = f_5 - 5f_4 + 10f_3 - 10f_2 + 5f_1 - f_0$ bulunur.

- **Fark tablosu örneği (derste sözlü, 00:30:32).** $f(x) = x^3 - 3x$ fonksiyonunun $x = -3, \dots, 3$ noktalarındaki değerleri $-18, -2, 2, 0, -2, 2, 18$'dir. Birinci farklar $16, 4, -2, -2, 4, 16$; ikinci farklar $-12, -6, 0, 6, 12$; üçüncü farklar $6, 6, 6, 6$; dördüncü farklar $0$'dır. Üçüncü fark sabittir ve $6 a_0 h^3 = 6 \cdot 1 \cdot 1^3 = 6$ formülüyle aynıdır. Bu işlem bir dizinin sayısal türevini almaya benzer. <!-- BELİRSİZ: Bu anın karesi yok; altyazıda fonksiyon "x²-3x" diye geçiyor, tablo farkları ve Δ³=6 sonucu x³-3x ile uyumlu olduğu için böyle yazıldı. x aralığı farklardan çıkarıldı. -->

- **Yanlışın yayılması (ekrandan, 00:35:00).** $f_3$ yerine $f_3 + \varepsilon$ yazılmışsa birinci farklarda $\Delta f_2 + \varepsilon$, $\Delta f_3 - \varepsilon$; ikinci farklarda $+\varepsilon, -2\varepsilon, +\varepsilon$; üçüncü farklarda $+\varepsilon, -3\varepsilon, +3\varepsilon, -\varepsilon$; dördüncü farklarda $-4\varepsilon, +6\varepsilon, -4\varepsilon$; beşinci farklarda $+10\varepsilon, -10\varepsilon$; altıncı farkta $-20\varepsilon$ görülür. Hata katsayıları binom katsayılarıdır ve sütun ilerledikçe büyür.

- **Enterpolasyonun mantığı.** Hoca bir algoritmanın çalışma sayısını $n$'e bağlı bulamayan bir öğrencinin değer vererek tahmin yapmasını örnek verdi (ekrandan, 00:40:00): $10 \to 18$, $20 \to 36$, $30 \to 54$, $40 \to 72$ değerlerinden $y = 1{,}8x$ ilişkisi görülür ve $n$ için $1{,}8n$ denir. Her zaman bu kadar kolay değildir; enterpolasyonun işi bu ilişkiyi, yani fonksiyonu bulmaktır. Yapay zekâ yöntemlerinin de temel uğraşı veriye iyi bir doğru, eğri ya da yüzey uydurmaktır.

- **Doğrusal enterpolasyon örneği (ekrandan, 00:55:00).** $x = 1$ ve $x = 3$ kullanılarak $f(2)$: $\frac{0{,}141120 - 0{,}841471}{2} = \frac{f(2) - 0{,}841471}{1}$ ise $f(2) = 0{,}4912955$. $x = -2$ ve $x = 6$ kullanılarak: $\frac{-0{,}279415 + 0{,}909297}{8} = \frac{f(2) + 0{,}279415}{-4}$ ise $f(2) \approx -0{,}594$. İki sonuç arasındaki büyük fark, doğrusal enterpolasyonun hangi iki noktanın seçildiğine çok bağlı olduğunu gösterir. Veri doğrusal bir örüntü taşıyorsa (ör. her $y$, $x$'in iki katı) doğrusal enterpolasyon yeterlidir.

- **Kuadratik enterpolasyon örneği (ekrandan, 01:20:00).** $(1,-2)$, $(2,-1)$, $(3,4)$ noktaları için $b_0 = -2$, $b_1 = \frac{-1-(-2)}{2-1} = 1$, $b_2 = \frac{\frac{4-(-1)}{3-2} - 1}{3-1} = 2$. Böylece $F(x) = -2 + (x-1) + 2(x-1)(x-2) = 2x^2 - 5x + 1$ ve $F(2{,}5) = 1$. <!-- BELİRSİZ: Çözüm karesi yok; altyazıda sonuç "x²-5x+1" diye geçiyor, hesap 2x²-5x+1 veriyor (python ile doğrulandı). F(2,5) değeri derste söylenmedi. -->

- **Gregory-Newton örneği, $x_0 = 0$, $h = 1$ (ekrandan, 01:35:00).** $x = 0, \dots, 6$ için $f = -4, -2, 14, 62, 160, 326, 578$. Farklar: $\Delta f = 2, 16, 48, 98, 166, 252$; $\Delta^2 f = 14, 32, 50, 68, 86$; $\Delta^3 f = 18, 18, 18, 18$; $\Delta^4 f = 0$. Formül: $F(x) = -4 + 2x + \frac{x(x-1)}{2}\cdot 14 + \frac{x(x-1)(x-2)}{6}\cdot 18 = 3x^3 - 2x^2 + x - 4$ ve $F(4) = 160$, tablodaki değerle aynıdır.

- **Gregory-Newton örneği, $x_0 = 2$, $h = 2$ (ekrandan, 01:40:00).** $x = 2, 4, 6, 8, 10$ için $f = 10, 50, 122, 226, 362$; $\Delta f = 40, 72, 104, 136$; $\Delta^2 f = 32, 32, 32$. Formül: $F(x) = 10 + \frac{x-2}{2}\cdot 40 + \frac{(x-2)(x-4)}{4}\cdot\frac{32}{2!} = 4x^2 - 4x + 2$. $F(8) = 226$ tabloyla aynıdır; $F(5) = 82$ tahmindir.

- **Değişken dönüşümü örneği (ekrandan, 01:45:00).** $x = 2, 4, 6, 8, 10$ için $f = 3, 7, 19, 39, 67$. $z = 0, 1, 2, 3, 4$ sütunu eklenir; $x = x_0 + z\,\Delta x = 2 + 2z$, yani $z = \frac{x-2}{2}$. Farklar: $\Delta f = 4, 12, 20, 28$; $\Delta^2 f = 8, 8, 8$. $F(z) = 3 + 4z + \frac{z(z-1)}{2!}\cdot 8 = 4z^2 + 3$; $z = \frac{x-2}{2}$ yazılınca $F(x) = x^2 - 4x + 7$ olur. <!-- BELİRSİZ: Son sadeleştirme ekranda görülmedi; F(z) ve F(x) ajan tarafından python ile hesaplandı. -->

- **Değerlendirme.** Bulunan polinomun gerçekten iyi olup olmadığı bilinmez. Uygulamada veri rastgele ikiye ayrılır (ör. 900 eğitim, 100 test); model eğitim verisiyle kurulur, test verisinde gerçek ve tahmin edilen değerler karşılaştırılır. Doğruluk yeterliyse model yeni gelen değerlerde kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
