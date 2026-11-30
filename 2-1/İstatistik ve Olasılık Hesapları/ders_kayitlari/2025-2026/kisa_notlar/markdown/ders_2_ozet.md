# Ders 2 Çalışma Özeti

## Genel Konular

- Sürekli rastgele değişkenlerin tekrarı
  - Kesikli değişkenlerde olasılık kütleleri tek tek noktalardadır; sürekli değişkenlerde ise tek bir noktanın olasılığı yoktur, bunun yerine bir yoğunluk (PDF) vardır.
  - Yoğunluk, birikimli dağılım fonksiyonunun (CDF) türevidir: $f_X(x) = \frac{d}{dx}F_X(x)$.
  - Toplamın yerini integral alır: $\int_{-\infty}^{\infty} f_X(x)\,dx = 1$, $P(a \le X \le b) = \int_a^b f_X(x)\,dx$, $F_X(x) = \int_{-\infty}^{x} f_X(u)\,du$.
  - Beklenen değer $E[X] = \int_{-\infty}^{\infty} x f_X(x)\,dx$, varyans $\mathrm{Var}(X) = E[(X-\mu_X)^2] = E[X^2] - \mu_X^2$, bir fonksiyonun beklenen değeri $E[g(X)] = \int_{-\infty}^{\infty} g(x) f_X(x)\,dx$.
  - Dönüşüm yöntemi kısaca hatırlatıldı: $Y = g(X)$ ise $Y$'nin yoğunluğu, $g$ monoton olduğunda türevin mutlak değeriyle bölünerek, monoton olmadığında parçalar üzerinden toplanarak bulunur. <!-- BELİRSİZ: Dönüşüm formülünün anlatıldığı kısım (00:16–00:18) altyazıda bozuk; formül karede görülmedi. -->
- Önemli sürekli dağılımlar
  - Düzgün dağılım $\mathrm{Uniform}(a,b)$: $a<x<b$ için $f_X(x) = \frac{1}{b-a}$, diğer yerlerde 0; CDF $a \le x < b$ aralığında $\frac{x-a}{b-a}$ doğrusudur (ekrandan, 00:15:00).
  - Üstel dağılım $\mathrm{Exponential}(\lambda)$: $x>0$ için $f_X(x) = \lambda e^{-\lambda x}$, diğer yerlerde 0; $E[X] = 1/\lambda$, $\mathrm{Var}(X) = 1/\lambda^2$, $F_X(x) = 1 - e^{-\lambda x}$ ($x \ge 0$) (ekrandan, 00:20:00).
  - Normal dağılım $N(\mu,\sigma^2)$: $f_X(x) = \frac{1}{\sigma\sqrt{2\pi}}\exp\left(-\frac{(x-\mu)^2}{2\sigma^2}\right)$; $E[X] = \mu$, $\mathrm{Var}(X) = \sigma^2$, $\mu$ etrafında simetrik (ekrandan, 00:25:00).
  - Standart normal $Z \sim N(0,1)$ ve CDF'si $\Phi(x) = P(Z \le x) = \int_{-\infty}^{x} \frac{1}{\sqrt{2\pi}} e^{-t^2/2}\,dt$ (ekrandan, 00:25:00).
  - Gama dağılımı $\mathrm{Gamma}(\alpha,\lambda)$: $x>0$ için $f_X(x) = \frac{\lambda^\alpha x^{\alpha-1} e^{-\lambda x}}{\Gamma(\alpha)}$, $\Gamma(\alpha) = \int_0^\infty t^{\alpha-1}e^{-t}\,dt$; $E[X] = \alpha/\lambda$, $\mathrm{Var}(X) = \alpha/\lambda^2$; özel durumlar $\mathrm{Gamma}(1,\lambda) = \mathrm{Exponential}(\lambda)$ ve $\mathrm{Gamma}(n/2, 1/2) = \chi^2_n$ (ekrandan, 00:35:00).
- Karışık (mixed) rastgele değişkenler
  - CDF'si hem sürekli hem kesikli bileşen içerir: $F_X(x) = C(x) + D(x)$; $C(x)$ sürekli, $D(x)$ basamak fonksiyonudur (ekrandan, 00:40:00).
  - Beklenen değer iki bileşenin katkılarının toplamıdır: $E[X] = \int_{-\infty}^{\infty} x\,c(x)\,dx + \sum_i x_i P(X = x_i)$.
  - Örnek: $X$, 0.3 olasılıkla 0, 0.7 olasılıkla $\mathrm{Uniform}(0,1)$; CDF $x=0$'da 0.3 sıçrar, sonra 1'e kadar doğrusal artar.
- Dirac delta "fonksiyonu"
  - Birim basamak fonksiyonunun türevi olarak düşünülür: $\delta(x) = \frac{d}{dx}u(x)$, $u(x) = 1$ ($x \ge 0$), $0$ ($x<0$) (ekrandan, 00:55:00).
  - $\delta(x) = 0$ ($x \ne 0$), $x=0$'da "sonsuz"; her $\varepsilon>0$ için $\int_{-\varepsilon}^{\varepsilon}\delta(x)\,dx = 1$.
  - Çalışma tanımı: her sürekli $g$ ve her $x_0$ için $\int_{-\infty}^{\infty} g(x)\delta(x-x_0)\,dx = g(x_0)$.
  - $\sum_k a_k \delta(x-x_k)$ biçimindeki doğrusal birleşimler nokta kütlelerini modeller.
- Genelleştirilmiş PDF
  - Kesikli değişken: $f_X(x) = \sum_k p_k \delta(x-x_k)$; böylece $P(X \in B) = \int_B f_X(x)\,dx = \sum_{x_k \in B} p_k$ ve $E[X] = \int x f_X(x)\,dx = \sum_k x_k p_k$ (ekrandan, 01:05:00).
  - Karışık değişken: $f_X(x) = \sum_k a_k \delta(x-x_k) + g(x)$; ilk kısım kesikli sıçramalar, $g(x)$ sürekli kısım.
  - Slayt örneği: $F_X(x) = 0$ ($x<0$), $\frac14 + \frac12(1-e^{-x})$ ($0 \le x < 1$), $1$ ($x \ge 1$). Sıçramalar 0 ve 1'dedir, değişken karışıktır. $P(X>0.5) = 1 - F_X(0.5) = \frac14 + \frac12 e^{-0.5} \approx 0.553$ (ekrandan, 01:10:00).
- Dağılımların gerçek dünya uygulamaları (ekrandan, 01:55:00)
  - Düzgün: rastgele sayı üretimi, GPS koordinatları, yuvarlama hataları.
  - Üstel: bekleme süreleri (müşteri, çağrı), radyoaktif bozunma, bileşen ömrü.
  - Normal: boy, kilo, IQ puanları, ölçüm hataları, yaklaşık hisse getirileri; merkezi limit teoremi.
  - Gama: yağış miktarları, sigorta talepleri, güvenilirlik analizi.
- Ortak dağılımlar (iki rastgele değişken)
  - Ortak PMF: $P_{XY}(x,y) = P(X=x, Y=y)$; virgül "ve" demektir. $P_{XY}(x,y) \ge 0$ ve tüm çiftler üzerindeki toplam 1'dir. Ortak değer kümesi $R_{XY} = \{(x,y) \mid P_{XY}(x,y) > 0\}$ (ekrandan, 02:05:00).
  - Marjinal PMF diğer değişken üzerinden toplanarak bulunur: $P_X(x) = \sum_{y} P_{XY}(x,y)$.
  - Ortak CDF: $F_{XY}(x,y) = P(X \le x, Y \le y)$; $0 \le F_{XY} \le 1$, $F_{XY}(-\infty,y) = F_{XY}(x,-\infty) = 0$, $F_{XY}(\infty,\infty) = 1$; marjinal CDF'ler $F_X(x) = F_{XY}(x,\infty)$, $F_Y(y) = F_{XY}(\infty,y)$ (ekrandan, 02:15:00).
  - Dikdörtgen olasılığı: $P(x_1 < X \le x_2, y_1 < Y \le y_2) = F_{XY}(x_2,y_2) - F_{XY}(x_1,y_2) - F_{XY}(x_2,y_1) + F_{XY}(x_1,y_1)$ (ekrandan, 02:25:00).
  - Koşullu PMF: $P_{X|Y}(x_i|y_j) = \frac{P_{XY}(x_i,y_j)}{P_Y(y_j)}$; sabit $y_j$ için $\sum_{x_i} P_{X|Y}(x_i|y_j) = 1$ (ekrandan, 02:30:00).
  - Bağımsızlık: her $(x,y)$ çifti için $P_{XY}(x,y) = P_X(x)P_Y(y)$; denk koşullar $F_{XY}(x,y) = F_X(x)F_Y(y)$ ve $P_{X|Y}(x|y) = P_X(x)$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sürekli durumda toplam yerine integral alınır
  - Olasılık, beklenen değer, varyans ve CDF'nin hepsi yoğunluğun integraliyle bulunur. Yoğunluk 1'den büyük olabilir; olasılık yoğunluk eğrisinin altındaki alandır.
- Normal dağılımın kapalı biçimli bir CDF'si yoktur
  - Bu yüzden değerler standart normal için tablolaştırılmıştır; standart normalin CDF'si bilinirse her normal dağılımın değeri elde edilir. Standart normalin CDF'si özel olarak $\Phi$ ile gösterilir.
  - CDF integralinde sınırda $x$ kullanıldığı için integral değişkeni $u$, $t$ gibi başka bir harfle yazılır; bu bir kukla değişkendir.
- Üstel dağılımın belleksizlik özelliği
  - $P(X > s+t \mid X > s) = P(X > t)$: şimdiye kadar beklenmiş olması kalan bekleme süresinin dağılımını değiştirmez.
- Dirac deltanın amacı
  - CDF'deki sıçrama noktalarında fonksiyon sürekli olmadığı için normal türev tanımlanamaz; Dirac delta bu basamakların türevini modelleyerek kesikli ve sürekli değişkenleri tek bir "yoğunluk" çatısında birleştirir.
- Bağımsızlık için bütün çiftler kontrol edilmelidir
  - Tanımdaki "her $x$, $y$ için" şartı yüzünden tek bir çiftte eşitliğin sağlanması yetmez.
- Normal dağılım ve merkezi limit teoremi
  - Normal dağılım ve ileride görülecek merkezi limit teoremi çok önemlidir ve sonraki konularda sık kullanılacaktır.

## Kısa Tekrar Notları

- PDF = CDF'nin türevi; CDF = PDF'nin $-\infty$'dan $x$'e integrali.
- Uniform$(a,b)$: $f = 1/(b-a)$ ($a<x<b$), CDF bu aralıkta doğrusal.
- Exponential$(\lambda)$: $f = \lambda e^{-\lambda x}$, $E = 1/\lambda$, $\mathrm{Var} = 1/\lambda^2$, $F = 1-e^{-\lambda x}$, belleksiz.
- $N(\mu,\sigma^2)$: $E = \mu$, $\mathrm{Var} = \sigma^2$, simetrik; standart normal $Z \sim N(0,1)$, CDF $\Phi$.
- Gamma$(\alpha,\lambda)$: $E = \alpha/\lambda$, $\mathrm{Var} = \alpha/\lambda^2$; $\alpha = 1$ üstel dağılımdır; gama fonksiyonu tam sayılarda faktöriyele çok benzer.
- Karışık değişken: $F = C + D$; sıçrama = nokta kütlesi.
- $\int g(x)\delta(x-x_0)\,dx = g(x_0)$; nokta kütleleri $\sum_k a_k\delta(x-x_k)$.
- Ortak PMF tablosunda marjinal = satır/sütun toplamı; koşullu = ortak / marjinal.
- Dikdörtgen olasılığı dört köşedeki ortak CDF değerleriyle: $F(x_2,y_2) - F(x_1,y_2) - F(x_2,y_1) + F(x_1,y_1)$.
- Bağımsızlık: $P_{XY} = P_X P_Y$ bütün çiftlerde.

## Detaylı Açıklamalar

- **Düzgün ve üstel dağılım.** Düzgün dağılımda yoğunluk $a$ ile $b$ arasında sabittir ve içinde $x$ geçmez; bu yüzden CDF bu aralıkta bir doğrudur. Üstel dağılım yalnız pozitif $x$ için tanımlıdır ve değer $x$ büyüdükçe üstel olarak azalır; slayttaki grafikte $\lambda = 1$, $2$ ve $0.5$ için eğriler gösterildi ($\lambda$ büyüdükçe eğri 0'da daha yüksekten başlayıp daha hızlı düşer). Üstel dağılımın CDF'si kapalı biçimde bilindiği için olasılıklar her seferinde integral almadan, CDF değerleri çıkarılarak hesaplanabilir: $P(a < X \le b) = F(b) - F(a)$. Ortalama, varyans ve CDF'yi integral alarak kendiniz bulmanız alıştırma olarak önerildi.
- **Normal dağılım.** Çan biçimli eğrinin merkezi $\mu$'dür; varyans eğrinin ne kadar yayıldığını gösterir. Slayttaki grafikte mavi eğri $N(0,1)$, kırmızı eğri aynı varyanslı ama ortalaması 1 olan normal dağılımdır (ortalama değişince tepe noktası kayar). Yeşil eğri ise ortalaması $-1$, varyansı 1'den büyük, daha basık ve yayık bir normal dağılımdır. Normal dağılımın CDF'si kapalı biçimde yazılamadığı için standart normalin CDF'si $\Phi$ tablolaştırılır. Bu tanım yalnızca CDF kuralının $\mu = 0$, $\sigma^2 = 1$ alınarak uygulanmasıdır, ayrıca ezberlenmesi gerekmez.
- **Gama dağılımı.** İki parametresi ($\alpha$, $\lambda$) değiştikçe çok farklı şekiller alır. Bu esneklik yüzünden geniş bir uygulama alanı vardır. $\alpha = 1$ alınırsa üstel dağılım elde edilir; gama, üstel değişkenlerin toplamıyla ilişkilidir ve ki-kare dağılımıyla da bağlantılıdır. Adı, tam sayılarda faktöriyele benzeyen gama fonksiyonundan gelir.
- **Karışık değişkenin CDF'si.** Kesikli bir örnekle başlandı: $X$; $-1$, $0$, $2$ değerlerini 0.2, 0.5, 0.3 olasılıklarıyla alsın. CDF $-1$'e kadar 0'dır, $-1$'de 0.2'ye, $0$'da 0.7'ye, $2$'de 1'e sıçrar ve aralarda sabittir; yani bir basamak fonksiyonudur. Karışık değişkende CDF bu basamaklı kısımla sürekli bir kısmın toplamıdır. Slayt örneğinde ($X$: 0.3 olasılıkla 0, 0.7 olasılıkla $\mathrm{Uniform}(0,1)$) CDF 0'a kadar 0'dır, 0'da 0.3 sıçrar (kesikli kısım), 0 ile 1 arasında doğrusal artar (sürekli kısım) ve 1'den sonra 1'dir.
- **Dirac delta.** Birim basamak $u(x)$ iki parçalıdır; her iki parçada da sabit olduğu için türevi 0'dır. Yalnız $x = 0$'da değer bir anda 0'dan 1'e çıkar; bu anlık değişim türevi "sonsuz" yapar. Negatif bir değerden pozitif bir değere integral alınırsa bu basamak geçilir ve sonuç 1 olur. $\int g(x)\delta(x-x_0)\,dx$ integralinde delta $x_0$ dışında her yerde 0 olduğundan geriye yalnız $g(x_0)$ kalır.
- **Genelleştirilmiş PDF örneği.** $F_X(x) = \frac14 + \frac12(1-e^{-x})$ ($0 \le x < 1$) olan örnekte $x = 0$'da CDF 0'dan $\frac14$'e sıçrar, bu yüzden 0'daki nokta kütlesi $\frac14$'tür. Sürekli kısmın yoğunluğu CDF'nin türevidir: $\frac{d}{dx}\left[\frac12(1-e^{-x})\right] = \frac12 e^{-x}$; $u(x)$ çarpanı bu ifadenin $x<0$ için geçerli olmadığını gösterir. Slayttaki genelleştirilmiş PDF $f_X(x) = \frac14\delta(x) + \frac14\delta(x-1) + \frac12 e^{-x}u(x)$, $P(X > 0.5) \approx 0.553$, $E[X] = \frac34$ ve $\mathrm{Var}(X) = \frac{11}{16}$ olarak verilmişti (ekrandan, 01:10:00).
  - **Ders sonrası not:** Derste $x \to 1^-$ için CDF değeri bir öğrenci tarafından yaklaşık 0.56 diye hesaplandı; hoca aradan sonra bu değerin yanlış olduğunu söyledi. Python ile kontrol: $F_X(1^-) = \frac14 + \frac12(1-e^{-1}) \approx 0.566$, yani öğrencinin değeri doğrudur. Dolayısıyla 1'deki sıçrama $1 - 0.566 = \frac14 + \frac12 e^{-1} \approx 0.434$'tür, slayttaki $\frac14$ değil (hocanın ilk düşüncesi doğruydu). Verilen CDF'ye uygun genelleştirilmiş PDF $f_X(x) = \frac14\delta(x) + \left(\frac14 + \frac12 e^{-1}\right)\delta(x-1) + \frac12 e^{-x}[u(x) - u(x-1)]$ olmalıdır; burada $-u(x-1)$ terimi gereklidir, çünkü sürekli kısım 1'de biter. Bu PDF ile $E[X] \approx 0.566$, $\mathrm{Var}(X) \approx 0.194$ çıkar. Slayttaki $\frac34$ ve $\frac{11}{16}$ değerleri, sürekli kısmı sonsuza uzanan slayt PDF'sine aittir ve verilen CDF ile tutarlı değildir. $P(X > 0.5) \approx 0.553$ değeri ise doğrudur.
- **Ortak PMF örneği (Example 5.1).** Ortak PMF tablosu: $P(0,0) = \frac16$, $P(0,1) = \frac14$, $P(0,2) = \frac18$, $P(1,0) = \frac18$, $P(1,1) = \frac16$, $P(1,2) = \frac16$ (ekrandan, 02:10:00). Çözüm: $P(X=0, Y\le1) = P_{XY}(0,0) + P_{XY}(0,1) = \frac16 + \frac14 = \frac{5}{12}$; olaylar ayrık olduğu için olasılıklar toplanır. Marjinal PMF'ler ve bağımsızlık kontrolü alıştırma olarak bırakıldı.
- **Ortak CDF'den marjinal CDF.** $F_X(x) = F_{XY}(x,\infty)$ şöyle görülür: $F_{XY}(x,\infty) = \int_{-\infty}^{x}\int_{-\infty}^{\infty} f_{XY}(k,y)\,dy\,dk$. İç integral $y$'yi "dışarı integre eder" ve $X$'in marjinal yoğunluğunu verir; dış integral de onun CDF'sidir. Sürekli ortak değişkenlerde olasılık hesabı iki boyutta alan (üç değişkende hacim) hesabına benzer; dikdörtgen formülü bu alanı dört köşedeki CDF değerleriyle verir.
- **Koşullu PMF.** $Y = y_j$ gözlendikten sonra $X$ hakkındaki bilgi güncellenir; her sabit $y_j$ için koşullu PMF geçerli bir olasılık kütle fonksiyonudur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
