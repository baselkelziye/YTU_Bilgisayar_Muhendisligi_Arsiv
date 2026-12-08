# Ders 7 Çalışma Özeti: Cholesky (LU) Yöntemi, Jacobi ve Gauss-Seidel İterasyonları, Doğrusal Olmayan Denklem Takımları ve Sayısal Türeve Giriş

## Genel Konular

- Doğrusal denklem sistemlerinin çözüm yöntemlerine genel bakış (ekrandan, 00:10:00)
  - Dolaysız (doğrudan) yöntemler tam çözümü (exact solution) verir: Cramer, yok etme (Gauss eliminasyonu, Gauss-Jordan) ve yoğunlaştırılmış yok etme (Cholesky).
  - Dolaylı (iteratif) yöntemler yaklaşık çözüm (approximate solution) üretir: Jacobi ve Gauss-Seidel.
- Önceki yöntemlerin kısa tekrarı
  - Gauss eliminasyonu katsayılar matrisinin alt üçgenini sıfırlar, sonra çözüm aşağıdan yukarıya geri yerine koyarak bulunur.
  - Gauss-Jordan hem alt hem üst üçgeni sıfırlar, katsayılar matrisi birim matrise dönüşür.
  - Cramer yönteminde $x_i = \det(A_i)/\det(A)$ olur. $A_i$, $A$'nın $i$. sütunu yerine sağ taraf vektörü yazılarak elde edilir.
- Cholesky yöntemi (matris ayrıştırma, LU decomposition)
  - Karmaşık bir matris daha basit (alt üçgen ve üst üçgen) matrislerin çarpımı olarak yazılır: $[A] = [L][U]$ (ekrandan, 00:35:00).
  - $L$ alt üçgendir, köşegen dahil elemanları bilinmeyendir. $U$ üst üçgendir, köşegeni 1'dir.
  - $LU$ çarpımı $A$ ile eleman eleman eşitlenerek $L$ ve $U$'nun elemanları sırayla bulunur.
  - Çözüm iki adımda yapılır: önce $[L][Y] = [C]$ yukarıdan aşağıya çözülür, sonra $[U][X] = [Y]$ aşağıdan yukarıya çözülür. $Y$ yalnız geçici bir ara vektördür.
- Jacobi iterasyon yöntemi (ekrandan, 00:50:00)
  - 1. adım: her sütunda mutlak değerce en büyük katsayı köşegene getirilir (gerekirse satırlar yer değiştirir).
  - 2. adım: $i$. denklemden $x_i$ çekilerek yalnız bırakılır.
  - 3. adım: başlangıç değerleriyle iterasyon başlar. Her iterasyon yalnız bir önceki iterasyonun değerlerini kullanır.
  - Durma koşulu: bütün bilinmeyenler için $|x_j^{(i+1)} - x_j^{(i)}| < \varepsilon$.
- Gauss-Seidel iterasyon yöntemi (ekrandan, 01:20:00)
  - İterasyona kadar her şey Jacobi ile aynıdır.
  - Fark: bir değişken için bulunan en son değer aynı iterasyondaki sonraki denklemde hemen kullanılır. Bu yüzden Jacobi'den daha hızlı yakınsar.
- Doğrusal olmayan denklem takımları (Newton yöntemi)
  - $f(x,y)=0$ ve $g(x,y)=0$ denklemlerini birlikte sağlayan $x, y$ aranır.
  - İki değişkenli Taylor serisi açılır, ikinci ve daha yüksek dereceli terimler atılır, ifade sıfıra eşitlenir.
  - Sonuç doğrusal bir sistemdir: kısmi türevler matrisi çarpı $[\Delta x, \Delta y]^T$ eşittir $-[f, g]^T$. Doğrusal olmayan problem her adımda doğrusal bir probleme dönüştürülür.
  - Üç (ya da daha çok) değişkenli durumda aynı yapı $3\times3$ (ya da $n\times n$) matrisle kurulur.
- Optimizasyon ve benchmark fonksiyonları
  - Doğrusal olmayan sistemlerin çözümü bir optimizasyon konusudur. Yapay zeka arama algoritmaları (yapay arı kolonisi, karınca kolonisi, genetik algoritma, parçacık sürü optimizasyonu) Eggholder gibi benchmark fonksiyonlarında karşılaştırılır.
- Sayısal türeve giriş
  - Türev, bağımlı bir değişkenin bağımsız bir değişkene göre değişme miktarıdır; özünde bir fark işlemidir.
  - Sürekli durumda diferansiyel (differential), ayrık durumda fark (difference) denir.
  - Analitik türevin çok zor ya da imkansız olduğu durumlarda sayısal türev kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çözümler algoritmaya uygun olarak adım adım gösterilmelidir.
  - Bir değerin nasıl elde edildiği ara adımlarıyla yazılmalıdır, tıpkı bilgisayarda bir algoritmayı kodlar gibi.
- Cholesky'de $Y$ ara (geçici) bir vektördür.
  - Denklem sistemindeki $y$ değişkeniyle karıştırılmamalıdır. $[L][Y]=[C]$ yukarıdan aşağıya, $[U][X]=[Y]$ aşağıdan yukarıya çözülür.
  - Örnekte slayttaki ilk sistemde yanlışlıkla $L$ yerine $A$ matrisi yazılmıştı. Bir öğrencinin uyarısıyla düzeltildi: $Y$, $L$ matrisiyle çözülür.
- Jacobi ile Gauss-Seidel arasındaki tek fark güncelleme zamanıdır.
  - Jacobi değerleri toplu (batch) olarak bir sonraki iterasyonda kullanır. Gauss-Seidel yeni değeri hemen kullanır.
  - Örnekte Jacobi yaklaşık 13 iterasyonda, Gauss-Seidel 8 iterasyonda durdu.
- Köşegene en büyük katsayıları getirmek çözüme daha hızlı ulaşmak içindir. Bu yapılmadan da iterasyon yapılabilir, ama çözüme daha yavaş yaklaşılır.
- Kısmi türevde diğer değişkenler sabit kabul edilir.
  - $y$, $x$'in fonksiyonu değildir. $x^2 + y$'nin $x$'e göre kısmi türevi $2x$, $y$'ye göre kısmi türevi $1$'dir.
- Türevin özü farktır. Hoca bunu "ayran bir yoğurt türevidir" benzetmesiyle anlattı: yoğurda su eklemek bir değişim, ayrandan suyu çıkarıp yoğurda dönmek ters işlemdir (integral).

## Kısa Tekrar Notları

- Dolaysız yöntemler: Cramer, Gauss, Gauss-Jordan, Cholesky; tam çözüm verir.
- Dolaylı yöntemler: Jacobi, Gauss-Seidel; yaklaşık çözüm, hata eşiğiyle durur.
- Cholesky: $A = LU$; $L_{11}=a_{11}$, $U_{12}=a_{12}/a_{11}$, $U_{13}=a_{13}/a_{11}$, $L_{21}=a_{21}$, $L_{22}=a_{22}-L_{21}U_{12}$ (ekrandan, 00:40:00).
- Önce $LY = C$ (ileri yerine koyma), sonra $UX = Y$ (geri yerine koyma).
- Jacobi: köşegen baskın düzenle, her denklemden bir bilinmeyen çek, önceki iterasyonun değerleriyle hesapla.
- Gauss-Seidel: aynı denklemler, ama en son bulunan değer hemen kullanılır; daha az iterasyon.
- Durma koşulu: bütün $j$ için $|\Delta x_j| < \varepsilon$.
- Newton (doğrusal olmayan takım): $\begin{bmatrix} f_x & f_y \\ g_x & g_y \end{bmatrix}\begin{bmatrix}\Delta x\\ \Delta y\end{bmatrix} = -\begin{bmatrix} f\\ g\end{bmatrix}$, sonra $x_{i+1}=x_i+\Delta x$, $y_{i+1}=y_i+\Delta y$.
- Türev: $f'(x) = \lim_{\Delta x\to 0} \dfrac{f(x+\Delta x)-f(x)}{\Delta x}$; sayısal türevde $\Delta x$ küçük ama sonlu tutulur.

## Detaylı Açıklamalar

- **Cholesky yöntemi örneği (ekrandan, 00:45:00).** Katsayılar matrisi $A = \begin{bmatrix} 3{,}6 & 2{,}4 & -1{,}8 \\ 4{,}2 & -5{,}8 & 2{,}1 \\ 0{,}8 & 3{,}5 & 6{,}5 \end{bmatrix}$, sağ taraf $C = [6{,}3;\ 7{,}5;\ 3{,}7]$.
  - $LU$ çarpımı $A$ ile eşitlenince $L = \begin{bmatrix} 3{,}6 & 0 & 0 \\ 4{,}2 & -8{,}6 & 0 \\ 0{,}8 & 2{,}96 & 8{,}4 \end{bmatrix}$ ve $U = \begin{bmatrix} 1 & 0{,}67 & -0{,}5 \\ 0 & 1 & -0{,}49 \\ 0 & 0 & 1 \end{bmatrix}$ bulunur.
  - $LY = C$ yukarıdan aşağıya çözülür: $y_1 = 6{,}3/3{,}6 = 1{,}75$, $y_2 = -0{,}02$, $y_3 = 0{,}28$.
  - $UX = Y$ aşağıdan yukarıya çözülür: $x_3 = 0{,}28$, $x_2 = 0{,}12$, $x_1 = 1{,}81$.
  - Python ile doğrulandı: tam değerler $L_{32} \approx 2{,}967$, $L_{33} \approx 8{,}349$, $U_{23} \approx -0{,}488$; çözüm $x \approx (1{,}811;\ 0{,}120;\ 0{,}282)$, slayttaki yuvarlanmış sonuçla uyumlu.
- **Jacobi örneği (ekrandan, 01:15:00).** Sistem $-x + 4y - 3z = -8$, $3x + y - 2z = 9$, $x - y + 4z = 1$.
  - Birinci sütunda en büyük katsayı 3 olduğu için ilk iki denklem yer değiştirir. Sonra köşegende 3, 4, 4 bulunur.
  - Yalnız bırakılan biçim: $x = (9 - y + 2z)/3$, $y = (-8 + x + 3z)/4$, $z = (1 - x + y)/4$.
  - Sıfır başlangıçla ilk iterasyon $x=3$, $y=-2$, $z=0{,}25$ verir. Derste tablo $(1,1,1)$ başlangıcıyla verildi: ilk iterasyon $3{,}33;\ -1;\ 0{,}25$; farklar $2{,}33;\ 2;\ 0{,}75$.
  - İterasyonlar çözüm $x = 3$, $y = -2$, $z = -1$'e yakınsar.
- **Gauss-Seidel örneği (ekrandan, 01:25:00).** Aynı sistem, başlangıç $(1,1,1)$, hata 0,001.
  - $x = (9 - 1 + 2)/3 = 3{,}33$; bu değer hemen kullanılır: $y = (-8 + 3{,}33 + 3)/4 = -0{,}417$; sonra $z = (1 - 3{,}33 - 0{,}417)/4 = -0{,}688$.
  - 8. iterasyonda bütün farklar 0,001 ve altına iner; çözüm $x=3$, $y=-2$, $z=-1$.
  - Ders sonrası not: slayt tablosunda 3. satırda $|\Delta x| = 0{,}348$ yazıyor; $3{,}330 - 2{,}680$ farkı 0,650'dir. 5. satırda $z = -0{,}983$ yazıyor; komşu satırlar ve $|\Delta z| = 0{,}010$ ile uyumlu değer $-0{,}993$'tür (python ile kontrol edildi). Bunlar büyük olasılıkla slayttaki yazım hatalarıdır.
- **Doğrusal olmayan denklem takımı örneği (ekrandan, 01:45:00 ve 01:50:00).** $x^2 + y - 3 = 0$, $x + y^2 - 5 = 0$; $x_0 = 0{,}7$, $y_0 = 1{,}7$; hata 0,08.
  - Kısmi türev matrisi $\begin{bmatrix} 2x & 1 \\ 1 & 2y \end{bmatrix}$. Başlangıçta $\begin{bmatrix} 1{,}4 & 1 \\ 1 & 3{,}4 \end{bmatrix}$, sağ taraf $-[-0{,}81;\ -1{,}41]$.
  - Slaytta $\Delta x = 0{,}31$, $\Delta y = 0{,}38$, yeni değerler $x = 1{,}01$, $y = 2{,}08$ yazıyor. İkinci adımda $\Delta x = -0{,}01$, $\Delta y = -0{,}08$, $x = 1$, $y = 2$ bulunur ve durulur.
  - Ders sonrası not: ilk adımın sistemi python ile çözüldüğünde $\Delta x \approx 0{,}357$, $\Delta y \approx 0{,}310$ çıkar, slayttaki 0,31 ve 0,38 değil. Hoca da slaytta sonucun doğrudan yazıldığını belirtti. Yöntem yine $x=1$, $y=2$ köküne yakınsar ($1 + 2 - 3 = 0$, $1 + 4 - 5 = 0$).
  - Ders sonrası not: hoca $x=1$, $y=2$'de kurulan $2\Delta x + \Delta y = 0$, $\Delta x + 4\Delta y = 0$ sistemi için "çözüm çıkmıyor" dedi. Doğrusu: matrisin determinantı $7 \ne 0$ olduğu için tek çözüm $\Delta x = \Delta y = 0$'dır; yani düzeltme sıfırdır ve kök bulunmuştur.
- **Sayısal türeve giriş (ekrandan, 01:55:00 ve 02:05:00).** Newton'un ikinci yasası örneği: hız konumun zamana göre değişimidir, $V = dX/dt$. Bobin ve kondansatör için $V_L = L\,di_L/dt$, $i_c = C\,dv_c/dt$.
  - Hoca yıllara göre öğrenci sayısı örneğini verdi (80, 80, 85, 90, 100): değişim yoksa türev sıfır, her yıl 5 artıyorsa sabit bir değişim var; beklenenden farklı bir değer gelince tahmin revize edilir. Türev bu yüzden geleceğe yönelik tahmin için önemlidir.
  - Geometrik olarak türev, eğrinin bir noktadaki teğetinin eğimidir. Sayısal türevde $\dfrac{\Delta f(x)}{\Delta x} = \dfrac{f(x_i+\Delta x) - f(x_i)}{\Delta x}$ ile kiriş eğimi kullanılır.
  - İleri fark, geri fark ve Taylor serisine dayalı yöntemler sonraki derse bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
