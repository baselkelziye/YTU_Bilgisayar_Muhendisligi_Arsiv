# Ders 2 Çalışma Özeti

## Genel Konular

- Lagrange enterpolasyonu (kısa tekrar)
  - $n+1$ noktalı bir tablo için $n+1$ tane $L_i(x)$ polinomu yazılır ve her biri ilgili $y_i$ ile çarpılıp toplanır: $P(x)=\sum_{i=0}^{n} y_i L_i(x)$.
  - $L_i(x)$'in payında $x_i$ dışındaki bütün $(x-x_j)$ çarpanları, paydasında $(x_i-x_j)$ farkları bulunur. Paydalar gerçel sayılardır.
  - Ara bir değer (örneğin $x=2{,}5$) için elde edilen polinomda yalnız $x$ yerine bu değer konur.
- Enterpolasyondan regresyona geçiş
  - Enterpolasyonda bulunan fonksiyon verilen bütün noktalardan geçer. Nokta sayısı polinomun derecesinden bir fazladır.
  - Veri çok olduğunda (örneğin 40 nokta) yüksek dereceli polinom ya da çok uzun bir Lagrange ifadesi gerekir. Bu pratik değildir.
  - Regresyonda (sayısal yaklaşım) fonksiyonun bütün noktalardan geçmesi zorunlu değildir. Veriyi en iyi temsil eden, genel eğilimi yakalayan bir doğru ya da eğri aranır.
- Hata tanımı ve en küçük kareler
  - Her nokta için gerçek değer $y_i$ ile tahmin $\hat y_i$ arasındaki fark bir hatadır ($\varepsilon_i$ ya da $d_i$).
  - Hataları doğrudan toplamak yanıltıcıdır: pozitif ve negatif farklar birbirini götürür.
  - Mutlak değer de kullanılabilir, ama türevi zordur. Bu yüzden hataların karelerinin toplamı (SSE) kullanılır: $S=\sum_{i=1}^{n}(y_i-\hat y_i)^2$.
  - Katsayılar, $S$'nin her katsayıya göre kısmi türevi sıfıra eşitlenerek bulunur (birinci türeve dayalı optimizasyon).
- Kısmi türev hatırlatması
  - $z=x^3y^2+xy^2+y^2$ için $\partial z/\partial x=3x^2y^2+y^2$, $\partial z/\partial y=2x^3y+2xy+2y$ (derste sözlü).
  - Toplam sembolü toplama üzerine dağılır: $\sum(x_i+y_i)=\sum x_i+\sum y_i$. Sabit dışarı çıkar: $\sum_{i=1}^{n}A=nA$, $\sum Bx_i=B\sum x_i$.
- Doğrusal regresyon $y=A+Bx$
  - $S=\sum_{i=1}^{n}(y_i-A-Bx_i)^2$ (ekrandan, 00:30:00).
  - Normal denklemler (ekrandan, 00:40:00):
    $$\begin{bmatrix} n & \sum x_i \\ \sum x_i & \sum x_i^2 \end{bmatrix}\begin{bmatrix} A \\ B \end{bmatrix}=\begin{bmatrix} \sum y_i \\ \sum x_i y_i \end{bmatrix}$$
  - Derste iki sayısal örnek çözüldü; sonuçlar yaklaşık $y=1{,}99x+1{,}38$ ve $y\approx 3x+1{,}5$ olarak söylendi. <!-- BELİRSİZ: Bu iki örneğin veri tabloları karelerde yok; değerler yalnız altyazıdan. -->
- Orijinden geçen doğru $y=ax$
  - $S=\sum(y_i-ax_i)^2$, $\dfrac{dS}{da}=-2\sum x_i(y_i-ax_i)=0 \Rightarrow a=\dfrac{\sum x_i y_i}{\sum x_i^2}$ (ekrandan, 00:45:00).
- İkinci dereceden polinom (parabol) $y=A+Bx+Cx^2$
  - Üç kısmi türev sıfıra eşitlenir; $3\times 3$ sistem çıkar (ekrandan, 00:50:00):
    $$\begin{bmatrix} n & \sum x & \sum x^2 \\ \sum x & \sum x^2 & \sum x^3 \\ \sum x^2 & \sum x^3 & \sum x^4 \end{bmatrix}\begin{bmatrix} A \\ B \\ C \end{bmatrix}=\begin{bmatrix} \sum y \\ \sum xy \\ \sum x^2y \end{bmatrix}$$
  - Daha yüksek derece için aynı düzen sürer: her satır ve sütunda $x$'in kuvveti bir artar, sağ tarafta $y$ bir kat daha $x$ ile çarpılır.
- Fonksiyon seçimi
  - Polinom derecesine sonlu fark tablosuyla karar verilebilir.
  - Grafikte $y$ eksenine göre simetri varsa belirli kuvvetler, periyodik değişim varsa trigonometrik, çok hızlı artış varsa üstel fonksiyon seçilir. Farklı aralıklarda farklı davranış varsa parçalı regresyon yapılabilir.
  - Üstel fonksiyon yeterince büyük $x$ için her polinomu geçer ($x^7$ ile $7^x$ karşılaştırması).
- Doğrusal olmayan fonksiyonların logaritmayla doğrusallaştırılması (ekrandan, 01:10:00)
  - $y=a\,b^x$: $\ln y=\ln a + x\ln b$, yani $Y=A+Bx$; sonra $a=e^A$, $b=e^B$.
  - $y=a\,x^b$: $\ln y=\ln a + b\ln x$; $a=e^A$, $b$ aynen kalır.
  - $y=a\,e^{bx}$: $\ln y=\ln a + bx$; $a=e^A$, $b=B$.
  - Tabloda $y$ yerine $\ln y$ (ve gerekirse $x$ yerine $\ln x$) kullanılır.
- Trigonometrik fonksiyonla yaklaşım (ekrandan, 01:20:00)
  - $y=a_0+a_1\cos x+b_1\sin x$ gibi bir model için $a_0$, $a_1$, $b_1$'e göre kısmi türevler alınır; sistemde $\sum\cos x$, $\sum\sin x$, $\sum\cos^2x$, $\sum\sin x\cos x$, $\sum y\cos x$ gibi toplamlar çıkar.
  - Çok terimli hâli Fourier serisine götürür; terim çoğaldıkça bu yol zahmetli olur.
- Çoklu regresyon (ekrandan, 01:30:00)
  - $Q=a_0 D^{a_1} S^{a_2}$ logaritmayla $\log Q=\log a_0 + a_1\log D + a_2\log S$, yani $y=a_0+a_1x_1+a_2x_2$ olur.
  - $S=\sum(y_i-a_0-a_1x_{1i}-a_2x_{2i})^2$'nin üç kısmi türevi $3\times3$ bir sistem verir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Formüllerin nasıl türetildiğini bilmek
  - Hoca normal denklemleri ezberletmek yerine kısmi türevle türetilişini gösterdi. Bu birinci türeve dayalı optimizasyon fikri ileride başka derslerde de karşılaşılacak bir yaklaşımdır.
- $n$ veri sayısıdır
  - En sık hata, matristeki $n$ yerine son $x$ değerini yazmaktır. $n$ tablodaki nokta sayısıdır.
- Normal denklemlerdeki düzen
  - Doğrusal ve parabol için matrislerin düzenini anlarsanız üçüncü, dördüncü derece için de sistemi doğrudan yazabilirsiniz.
- Neden kare, neden mutlak değer değil?
  - Mutlak değerin türevi için kritik noktanın iki yanına ayrı ayrı bakmak gerekir; kodlarken bu zordur. Kare hata kolayca türevlenir.
- Logaritma dönüşümünden sonra geri dönüş
  - Doğrusal sistemden bulunan büyük $A$, $B$ asıl katsayılar değildir; $a=e^A$ gibi geri dönüşüm unutulmamalıdır.

## Kısa Tekrar Notları

- Enterpolasyon bütün noktalardan geçer; regresyon geçmek zorunda değildir, hataların kareleri toplamını en aza indirir.
- $S=\sum(y_i-\hat y_i)^2$; her katsayıya göre $\partial S/\partial(\cdot)=0$.
- $y=A+Bx$: $nA+B\sum x=\sum y$, $A\sum x+B\sum x^2=\sum xy$.
- $y=ax$: $a=\sum xy/\sum x^2$.
- $y=A+Bx+Cx^2$: $3\times3$ sistem, $\sum x^0\ldots\sum x^4$ ve $\sum y,\sum xy,\sum x^2y$.
- $y=ab^x$, $y=ax^b$, $y=ae^{bx}$: logaritma al, doğrusal regresyon yap, $e$ üssüyle geri dön.
- $y=a_0+a_1\cos x$: $na_0+a_1\sum\cos x=\sum y$, $a_0\sum\cos x+a_1\sum\cos^2x=\sum y\cos x$.
- Çoklu regresyon: $Q=a_0D^{a_1}S^{a_2}$ logaritmayla $y=a_0+a_1x_1+a_2x_2$ olur.

## Detaylı Açıklamalar

- **Örnek: $y=ax$ doğrusu (ekrandan, 00:45:00).** Veri: $x=3,4,5,6,7$; $y=2{,}25;\,3;\,3{,}75;\,4;\,5{,}75$. $x^2$ değerleri $9,16,25,36,49$, toplam $\sum x^2=135$. $xy$ değerleri $6{,}75;\,12;\,18{,}75;\,24;\,40{,}25$, toplam $\sum xy=101{,}75$. Sonuç $a=101{,}75/135\approx0{,}7537$, yani $y\approx0{,}7537x$ (python ile doğrulandı).
  - Ders sonrası not: Hoca bu formülde $x_i$'lerin sadeleşip sonucun $\sum y_i/\sum x_i$ oranına eşit olacağını söyledi. Doğrusu: genelde $\sum x_iy_i/\sum x_i^2\neq\sum y_i/\sum x_i$. Bu örnekte birincisi $0{,}7537$, ikincisi $18{,}75/25=0{,}75$ çıkar; değerler yakın ama eşit değil.
- **Örnek: parabol (ekrandan, 00:50:00).** Veri: $x=2,3,5,6,8$; $y=1,6,22,33,61$. Toplamlar: $n=5$, $\sum x=24$, $\sum y=123$, $\sum x^2=138$, $\sum x^3=888$, $\sum x^4=6114$, $\sum xy=816$, $\sum x^2y=5700$. Cramer kuralıyla $\Delta=8316$, $\Delta_A=-24948$, $\Delta_B=0$, $\Delta_C=8316$; böylece $A=-3$, $B=0$, $C=1$ ve $y=x^2-3$ bulunur. Bütün noktalar bu parabolün üzerindedir (python ile doğrulandı).
- **Örnek: $y=ab^x$ (ekrandan, 01:15:00).** Veri: $x=0,2,3,4,5$; $y=5{,}2;\ 56{,}628;\ 186{,}872;\ 616{,}679;\ 2035{,}040$. $\ln y=1{,}649;\ 4{,}037;\ 5{,}230;\ 6{,}424;\ 7{,}618$. Toplamlar: $n=5$, $\sum x=14$, $\sum x^2=54$, $\sum\ln y=24{,}958$, $\sum x\ln y=87{,}550$. Sistem $5A+14B=24{,}958$, $14A+54B=87{,}550$; $\Delta=5\cdot54-14^2=74$, $\Delta_A=122{,}032$, $\Delta_B=88{,}338$. Buradan $A\approx1{,}649$, $B\approx1{,}194$; $a=e^A\approx5{,}20$, $b=e^B\approx3{,}30$ ve $y\approx5{,}2\cdot3{,}3^x$ (python ile doğrulandı).
- **Örnek: $y=ax^b$ (altyazıdan, 01:16:34).** Hoca $\ln x$, $(\ln x)^2$, $\ln y$, $\ln x\ln y$ sütunlarıyla aynı işlemi yaptı ve sonucu yaklaşık $a=3{,}0$, $b=1{,}49$, yani $y\approx3x^{1{,}5}$ olarak söyledi. <!-- BELİRSİZ: Bu örneğin tablosu karelerde yok. -->
- **Örnek: $y=a_0+a_1\cos x$ (ekrandan, 01:25:00).** Veri: $x=0^\circ,15^\circ,30^\circ,45^\circ,60^\circ,75^\circ$; $y=-0{,}400;\,-0{,}332;\,-0{,}132;\,0{,}186;\,0{,}600;\,1{,}082$. Toplamlar: $\sum y=1{,}004$, $\sum\cos x=4{,}298$, $\sum\cos^2x=3{,}5$, $\sum y\cos x=-0{,}123$. Sistem $6a_0+4{,}298a_1=1{,}004$, $4{,}298a_0+3{,}5a_1=-0{,}123$; çözüm $a_0\approx1{,}6$, $a_1\approx-2{,}00$, yani $y=1{,}6-2\cos x$ (python ile doğrulandı).
  - Ders sonrası not: Hoca $\sqrt2$'yi yaklaşık $1{,}3$ diye söyledi. Doğrusu $\sqrt2\approx1{,}414$; $\cos45^\circ\approx0{,}707$ ve $y(45^\circ)=1{,}6-1{,}414=0{,}186$ tablodaki değerle aynıdır.
- **Örnek: çoklu regresyon (altyazıdan, 01:31:34).** Bir kanaldaki akış miktarı $Q$, boru çapı $D$ ve eğim $S$ ile $Q=a_0D^{a_1}S^{a_2}$ biçiminde modellenir. Logaritma alınıp doğrusal sistem çözülür, sonra ters dönüşüm yapılır. Hoca sonucu $Q\approx1{,}7475\,D^{2{,}62}S^{0{,}54}$ olarak okudu. <!-- BELİRSİZ: Veri tablosu karelerde yok; katsayılar yalnız altyazıdan. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
