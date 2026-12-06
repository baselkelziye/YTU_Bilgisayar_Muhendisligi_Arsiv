# Ders 5 Çalışma Özeti

## Genel Konular

- Sonlu farkların hatırlatılması
  - Sonlu farklar, girdi-çıktı ($x$, $y$) biçiminde verilen ve aralarındaki bağıntı bilinmeyen verilerde değişimi ifade eden işlemlerdir. Bu bağıntıyı tahmin etmeye ve ileriye dönük tahmin yapmaya yarar.
  - Birinci derece ileri fark: $\Delta f_i = f_{i+1} - f_i$, $i = 0, 1, \ldots, n$ (ekrandan, 00:10:00). Geri farkta $f_i$'den $f_{i-1}$ çıkarılır.
  - $k$'ıncı derece ileri fark kombinasyonlarla doğrudan yazılabilir: $\Delta^k f_0 = \sum_{i=0}^{k} (-1)^i \binom{k}{i} f_{k-i}$. Örneğin $\Delta^6 f_0$ için katsayılar $1, 6, 15, 20, 15, 6, 1$'dir ve işaretler $+,-,+,\ldots$ diye değişir.
  - Sonlu fark tablosunda farklar bir derecede sabitlenir, bir sonraki derecede sıfır olur. Bu tablo enterpolasyonda doğrudan kullanılır.
- Enterpolasyonun tanımı ve sezgisi
  - Basit tanım: tablo hâlinde değerleri verilen bir değişkenin tabloda olmayan bir değerini bulmak. Genel tanım: bilinmeyen bir $f(x)$ fonksiyonunun $x_0, x_1, \ldots, x_n$ ayrık noktalarında verilen $f_0, \ldots, f_n$ değerlerini kullanarak onu daha basit ve bilinen bir $F(x)$ fonksiyonuyla ifade etmek. $F(x)$'e enterpolasyon fonksiyonu denir (ekrandan, 00:25:00).
  - $F(x)$ polinom, üstel ifade ($A^{bx}$), trigonometrik fonksiyon ($A\cos(2\pi f t + \varphi)$) ya da özel/parçalı bir fonksiyon olabilir. Genelde polinom, periyodik verilerde trigonometrik fonksiyon tercih edilir (ekrandan, 00:30:00).
  - Amaç noktaların hepsinden geçmek değil, hepsine en yakın geçmektir. Her nokta için tahmin ile ölçüm arasındaki fark $\varepsilon_i$ ise $\sum |\varepsilon_i|$ ya da $\sum \varepsilon_i^2$ en küçük olacak şekilde, örneğin $y = ax + b$ doğrusunun $a$ ve $b$'si seçilir (ekrandan, 00:20:00).
  - Kullanım örnekleri: ses sinyalinde dijitalden analoğa dönüşümde (DAC) örnekler arasının doldurulması; bir fotoğrafa yakınlaşmada ya da görüntüyü yeniden boyutlandırmada piksellerin arasının doldurulması; veri artırma.
  - Teorem: $f(x)$ $[a, b]$ aralığında sürekliyse enterpolasyon fonksiyonu olarak polinom kullanılabilir. Periyodik verilerde sinüs ve kosinüs toplamları kullanılır. Üstel modeller regresyon konusunda ele alınacaktır.
- Doğrusal enterpolasyon
  - İki noktadan geçen doğru denklemi: eğim $m = \dfrac{f(x_2) - f(x_1)}{x_2 - x_1}$, sonra $n = y - mx$. Örnek: $(2, 8)$ ve $(3, 11)$ noktalarından $y = 3x + 2$ bulunur.
  - Çok nokta varsa hangi iki noktanın seçileceğinin kuralı yoktur; $n$ noktadan $\binom{n}{2}$ farklı doğru çıkar (6 noktada 15).
  - Spline (şerit) enterpolasyonu: ardışık her iki nokta arasında ayrı bir doğru kurularak parçalı fonksiyon elde edilir. Uzaktaki iki noktayı seçmekten daha hassastır.
- Eğrisel (polinom) enterpolasyon
  - İkinci derece için Newton biçimi: $F(x) = b_0 + b_1(x - x_0) + b_2(x - x_0)(x - x_1)$. $x = x_0$ konunca $b_0$, sonra $x = x_1$ ile $b_1$, $x = x_2$ ile $b_2$ sırayla bulunur; denklem sistemi çözmeye gerek kalmaz.
  - $k$ nokta en fazla $(k-1)$'inci dereceden polinom belirler. Binlerce nokta için doğrudan denklem sistemi kurmak uygulanabilir değildir.
- Gregory-Newton (ileri fark) enterpolasyonu
  - $F(x) = f_0 + \sum_{i=1}^{n} \binom{k}{i} \Delta^i f_0$, $k = \dfrac{x - x_0}{h}$, $\binom{k}{i} = \dfrac{k(k-1)\cdots(k-i+1)}{i!}$ (ekrandan, 00:50:00).
  - Açık hâli: $F(x) = f_0 + \dfrac{x - x_0}{h}\dfrac{\Delta f_0}{1!} + \dfrac{(x - x_0)(x - x_1)}{h^2}\dfrac{\Delta^2 f_0}{2!} + \dfrac{(x - x_0)(x - x_1)(x - x_2)}{h^3}\dfrac{\Delta^3 f_0}{3!} + \cdots$ (ekrandan, 01:20:00).
  - Sonlu farklar sıfırlandığı yerde seri biter; denklem sistemi çözülmez, nokta seçimi yapılmaz ve verinin tamamı hesaba katılır. Şart: $h$ (adım) sabit olmalıdır.
- Değişken dönüşümlü Gregory-Newton enterpolasyonu
  - $x$'ler sabit adımla artmıyor ama düzenli artıyorsa (ör. artışlar 1, 3, 5, 7) $0, 1, 2, \ldots$ diye artan geçici bir $z$ değişkeni tanımlanır. Önce $x(z)$, sonra $f(z)$ Gregory-Newton ile bulunur, en sonunda $z$ yerine $x$ cinsinden ifadesi konur.
- Lagrange enterpolasyonu
  - $g(x) = \sum_{i=0}^{n} L_i(x)\, y_i$, $L_i(x) = \prod_{j=0,\ j \ne i}^{n} \dfrac{x - x_j}{x_i - x_j}$ (ekrandan, 01:30:00). Noktaların eşit aralıklı olması gerekmez.
  - $j = i$ alınırsa payda $x_i - x_i = 0$ olur; bu yüzden $j \ne i$ şartı vardır.
- Sınav sorularının çözümü (Newton-Raphson ile optimizasyon, sayısal türev, doğrusal olmayan sistemde Newton yöntemi, Gauss-Seidel, Simpson 1/3)

## Hocanın Özellikle Vurguladığı Kısımlar

- Enterpolasyon fonksiyonu noktaların hepsinden geçmek zorunda değildir; toplam hata ($\sum |\varepsilon_i|$ ya da $\sum \varepsilon_i^2$) en küçük olmalıdır. Mutlak değer ya da kare alınmasının sebebi pozitif ve negatif hataların birbirini götürmesini önlemektir.
- Doğrusal enterpolasyonda gelişigüzel iki nokta seçmek verinin genelini yansıtmaz; ardışık noktalarla parçalı (spline) enterpolasyon daha hassastır.
- Ezberlenmesi gereken asıl formül, $x_0 \ne 0$ ve $h \ne 1$ olan genel Gregory-Newton formülüdür. $x_0 = 0$, $h = 1$ özel hâli her veriye uymaz.
- Gregory-Newton'ın şartı sabit adımdır. Adım sabit değilse araya sıfırdan başlayıp birer artan bir $z$ değişkeni konur.
- Enterpolasyonla tablodaki bir değeri yeniden bulmak amaç değildir; asıl amaç $f(3{,}5)$, $f(7{,}5)$ gibi ara değerleri tahmin etmektir.
- Lagrange sistematik ve kolay bir algoritmadır, ama her noktanın diğer bütün noktalarla farkına baktığı için hesap yükü $n^2$ mertebesindedir ve çok veride derecesi çok yüksek (40 noktada $x^{39}$'lu) polinomlar çıkar. Gregory-Newton'da farklar sıfırlandığında seri kısa kalır.
- Sınav çözümlerinde öne çıkan hatalar: istenen yöntem yerine başka yöntem kullanmak (Newton-Raphson yerine ikiye bölme ya da sabit nokta), Newton-Raphson'da türevi alınacak fonksiyonu yanlış seçmek, Gauss-Seidel'de sistemi köşegen baskın yapmamak ve her adımda en güncel değeri kullanmamak.

## Kısa Tekrar Notları

- $\Delta f_i = f_{i+1} - f_i$; $\nabla f_i = f_i - f_{i-1}$; $\Delta^k f_0 = \sum_{i=0}^{k} (-1)^i \binom{k}{i} f_{k-i}$.
- Doğrusal enterpolasyon: $\dfrac{f(x) - f(x_1)}{x - x_1} = \dfrac{f(x_2) - f(x_1)}{x_2 - x_1}$.
- Eğrisel (Newton biçimi): $F(x) = b_0 + b_1(x - x_0) + b_2(x - x_0)(x - x_1)$; $b_0 = f_0$, $b_1 = \dfrac{f_1 - f_0}{x_1 - x_0}$, $b_2$ $x_2$ konarak bulunur.
- Gregory-Newton: $F(x) = f_0 + \sum_i \dfrac{\prod_{m=0}^{i-1}(x - x_m)}{h^i\, i!}\Delta^i f_0$; $h$ sabit olmalı.
- Adım sabit değilse: $z = 0, 1, 2, \ldots$ → $x(z)$ ve $f(z)$ → $z$ yerine $x$.
- Lagrange: $g(x) = \sum_i y_i \prod_{j \ne i} \dfrac{x - x_j}{x_i - x_j}$; eşit aralık gerekmez.
- Ders örnekleri: $(1, -2), (2, -1), (3, 4)$ → $F(x) = 2x^2 - 5x + 1$, $F(2{,}5) = 1$; Gregory-Newton tablo örneği → $3x^3 - 2x^2 + x - 4$; $h = 2$ örneği → $4x^2 - 4x + 2$; değişken dönüşümü örnekleri → $x^2 + 1$ ve $x^2 - 4x + 7$; Lagrange 3 nokta → $2x^2 + 4x - 5$.
- Newton-Raphson ile en küçük değer: $A'(r) = 0$ kökü aranır, $r_{n+1} = r_n - A'(r_n)/A''(r_n)$.
- Sayısal türev: ileri $\dfrac{f_{i+1} - f_i}{h}$, geri $\dfrac{f_i - f_{i-1}}{h}$, merkezi $\dfrac{f_{i+1} - f_{i-1}}{2h}$.
- Simpson 1/3: $A = \dfrac{h}{3}\left[f_0 + 4(f_1 + f_3 + \cdots) + 2(f_2 + f_4 + \cdots) + f_n\right]$; eğrisel verilerde yamuk yönteminden daha az hatalıdır.

## Detaylı Açıklamalar

- **Sonlu farklar ve kombinasyon formülü.** Derse sonlu farklar hatırlatılarak başlandı. Bir $x$-$y$ tablosunda $i$ noktasındaki ileri fark bir sonraki değerden o anki değerin çıkarılmasıyla bulunur. Yüksek dereceli farklar iç içe hesaplanabilir, ama doğrudan kombinasyonla da yazılabilir. $\Delta^6 f_0$ için: $\binom{6}{0}f_6 - \binom{6}{1}f_5 + \binom{6}{2}f_4 - \binom{6}{3}f_3 + \binom{6}{4}f_2 - \binom{6}{5}f_1 + \binom{6}{6}f_0 = f_6 - 6f_5 + 15f_4 - 20f_3 + 15f_2 - 6f_1 + f_0$. Hoca $\binom{6}{2} = \frac{6 \cdot 5}{2 \cdot 1} = 15$ ve $\binom{6}{3} = \frac{6 \cdot 5 \cdot 4}{3 \cdot 2 \cdot 1} = 20$ olduğunu, katsayıların simetrik olduğunu gösterdi.
- **Enterpolasyonun amacı.** Slayttaki dağılım grafiğinde (enlem-boylam verisi) doğrusal, logaritmik, üstel ve polinom uyumlar birlikte gösterildi (ekrandan, 00:15:00). Altı noktanın hepsinden tek bir doğru geçmez, çünkü bir doğru iki noktayla belirlenir ve diğer noktaların aynı doğrultuda olması gerekir. Bu yüzden her noktanın doğruya olan farkı $\varepsilon_1, \ldots, \varepsilon_6$ diye adlandırıldı ve $\sum_{i=1}^{6} |\varepsilon_i| \approx 0$ ya da $\sum_{i=1}^{6} \varepsilon_i^2 \approx 0$ hedeflendi (ekrandan, 00:20:00). Herhangi iki nokta seçilerek $a$ ve $b$ bulunabilir: $(2, 6)$ ve $(6, 18)$ noktalarından $6 = 2a + b$, $18 = 6a + b$ çözülür ve $a = 3$, $b = 0$, yani $y = 3x$ çıkar. Ama 6 noktadan $\binom{6}{2} = 15$ farklı doğru kurulabilir; parabol için $\binom{6}{3}$ seçim gerekir. Bu deneme yanılma yerine sistematik yöntemler gerekir.
- **Analog-dijital örneği.** Konuşma sürekli (analog) bir dalgadır. Bilgisayar onu ayrık örneklere çevirir (ADC). Karşı tarafta örnekler arası enterpolasyonla doldurularak yeniden sürekli sinyal üretilir (DAC). Aynı şekilde bir ekran görüntüsüne yakınlaşıldığında piksel sayısı aynı kalır; aradaki görüntü enterpolasyonla üretilir.
- **Trigonometrik model.** $A\cos(2\pi f t + \varphi)$'de $A$ genlik (dalganın ulaştığı tepe), $f$ frekans (periyodun tersi, $f = 1/T$), $\varphi$ fazdır ($t = 0$ anında dalganın nereden başladığı) (ekrandan, 00:30:00). Veri dağılımı kosinüse uygunsa böyle bir fonksiyon bulunmalıdır.
- **Doğrusal enterpolasyon örneği** (ekrandan, 00:35:00 ve 00:40:00). Tablo: $x = -2, -1, 0, 1, 3, 4, 6$ için $f(x) = -0{,}909297;\ -0{,}841471;\ 0;\ 0{,}841471;\ 0{,}141120;\ -0{,}756802;\ -0{,}279415$. a) $x = 1$ ve $x = 3$ ile: $\frac{0{,}141120 - 0{,}841471}{2} = \frac{f(2) - 0{,}841471}{1}$ → $f(2) = 0{,}4912955$. Hoca bunun 0,84 ile 0,14 arasında olduğu için makul olduğunu söyledi. b) $x = -2$ ve $x = 6$ kullanılırsa aradaki noktalar hiç hesaba katılmaz. Bu iki yolun ortak sorunu verinin genelini yansıtmamasıdır.
- **Eğrisel enterpolasyon örneği** (ekrandan, 00:45:00). $(1, -2), (2, -1), (3, 4)$: $b_0 = -2$, $b_1 = \frac{-1 - (-2)}{2 - 1} = 1$, $4 = -2 + 1 \cdot 2 + b_2 \cdot 2 \cdot 1$ → $b_2 = 2$. $F(x) = -2 + (x - 1) + 2(x - 1)(x - 2) = 2x^2 - 5x + 1$. $F(2{,}5) = -2 + 1{,}5 + 2 \cdot 1{,}5 \cdot 0{,}5 = 1$.
- **Gregory-Newton, $x_0 = 0$, $h = 1$** (ekrandan, 00:55:00 ve 01:00:00). Tablo: $x = 0, \ldots, 6$; $f = -4, -2, 14, 62, 160, 326, 578$. $\Delta f$: $2, 16, 48, 98, 166, 252$; $\Delta^2 f$: $14, 32, 50, 68, 86$; $\Delta^3 f$: $18, 18, 18, 18$; $\Delta^4 f = 0$. $F(x) = -4 + 2x + \frac{x(x-1)}{2} \cdot 14 + \frac{x(x-1)(x-2)}{6} \cdot 18 = 3x^3 - 2x^2 + x - 4$. $F(4) = 3 \cdot 64 - 2 \cdot 16 + 4 - 4 = 160$ tablodaki değerle aynıdır.
- **Gregory-Newton, $x_0 = 2$, $h = 2$** (ekrandan, 01:20:00). $x = 2, 4, 6, 8, 10$; $f = 10, 50, 122, 226, 362$; $\Delta f$: $40, 72, 104, 136$; $\Delta^2 f$: $32, 32, 32$. $F(x) = 10 + \frac{x-2}{2} \cdot 40 + \frac{(x-2)(x-4)}{4} \cdot \frac{32}{2!} = 10 + 20(x-2) + 4(x-2)(x-4) = 4x^2 - 4x + 2$ (son sadeleştirme python ile doğrulandı).
- **Değişken dönüşümü örnekleri.** (1) Artışları $1, 3, 5, 7, \ldots$ olan $x$'ler için $z = 0, 1, 2, \ldots$ alınır; $x(z) = -1 + z \cdot 1 + \frac{z(z-1)}{2!} \cdot 2 = z^2 - 1$ bulunur. $f$ tablosunun farkları ($\Delta f_0 = -1$, $\Delta^2 f_0 = 10$, $\Delta^3 f_0 = 36$, $\Delta^4 f_0 = 24$) ile $f(z) = z^4 - 2z^2 + 2$ çıkar; $z^2 = x + 1$ konunca $f(x) = x^2 + 1$ olur. <!-- BELİRSİZ: bu örneğin tablosu karede yok; x değerleri (-1, 0, 3, 8, 15, ...) ve f değerleri (2, 1, 10, 65, 226, ...) altyazıdaki farklardan geriye kuruldu ve python ile tutarlı bulundu. --> (2) $x = 2, 4, 6, 8, 10$, $f = 3, 7, 19, 39, 67$ (ekrandan, 01:25:00): $x = 2 + 2z$ → $z = \frac{x-2}{2}$; $f(z) = 3 + 4z + \frac{z(z-1)}{2} \cdot 8 = 4z^2 + 3$; yerine koyunca $f(x) = x^2 - 4x + 7$. Burada adım sabit olduğu için genel formül de doğrudan kullanılabilir.
- **Lagrange örnekleri.** (1) $(0, -5), (1, 1), (3, 25)$: $L_0 = \frac{(x-1)(x-3)}{3}$, $L_1 = -\frac{x(x-3)}{2}$, $L_2 = \frac{x(x-1)}{6}$; $g(x) = 2x^2 + 4x - 5$, $g(2) = 11$. <!-- BELİRSİZ: bu örneğin tablosu karede yok; noktalar altyazıdaki katsayılar (-5, 25) ve sonuçtan geriye kuruldu, python ile tutarlı. --> (2) $x = 3, 7, 15, 22$; $y = 1, -8, -22, -9$ (ekrandan, 01:35:00): $L_0 = -\frac{1}{912}(x-7)(x-15)(x-22)$, $L_1 = \frac{1}{480}(x-3)(x-15)(x-22)$, $L_2 = -\frac{1}{672}(x-3)(x-7)(x-22)$, $L_3 = \frac{1}{1995}(x-3)(x-7)(x-15)$; $g(x) = 1 \cdot L_0 - 8L_1 - 22L_2 - 9L_3$.
- **Sınav soruları.** Ayrıntılı çözümler genişletilmiş nottadır. Kısaca: (1) $A(r) = 2\pi r^2 + \frac{1000}{r}$ yüzey alanını en küçük yapan $r$: $A'(r) = 4\pi r - \frac{1000}{r^2}$'nin kökü Newton-Raphson ile, $A''(r) = 4\pi + \frac{2000}{r^3}$; $r_0 = 4$ ile $r \approx 4{,}301$ (ekrandan, 01:40:00). (2) Konum tablosundan $t = 1{,}2$'de hız: ileri 22, geri 16, merkezi 19 m/s (ekrandan, 01:45:00). (3) Doğrusal olmayan iki denklemli sistemde kısmi türevlerle Jacobi matrisi kurulup bir Newton adımı. (4) Kırtasiye problemi Gauss-Seidel ile, önce köşegen baskın hâle getirilerek (ekrandan, 01:50:00). (5) Nehir kesit alanı Simpson 1/3 ile $A \approx 24{,}4\ \text{m}^2$ (ekrandan, 01:55:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
