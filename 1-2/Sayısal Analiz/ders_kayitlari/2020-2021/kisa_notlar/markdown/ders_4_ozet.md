# Ders 4 Çalışma Özeti: Kök Bulma: İkiye Bölme, Regula Falsi, Newton-Raphson ve Secant Yöntemleri

## Genel Konular

- Quiz sorularının çözümü (hata analizi, kayan nokta, Taylor serisi)
  - Kesme hatası sorusu: $\sin x$ serisinin ilk beş terimiyle $\sin(0{,}5) \approx 0{,}479425$ bulunur; mutlak hata $0{,}000001$, bağıl hata $0{,}000002$ (ekrandan, 00:05:00).
  - Normalize kayan nokta: $0{,}001625 = 0{,}1625 \times 10^{-2}$, $333{,}045 = 0{,}333045 \times 10^{3}$; virgülden sonraki ilk basamak anlamlı olur.
  - Hassasiyet: 50000 kg'lık ölçümde 100 kg hata ile 5 g'lık ölçümde 0,01 g hata aynı bağıl hatayı verir ($\%0{,}2$); iki ölçüm aynı hassasiyettedir.
  - Taylor serisi sorusu: $f(x)=\ln(x+1)$ fonksiyonunun $x=1$ çevresindeki açılımında $f^{(n)}(x) = (x+1)^{-n}(-1)^{n+1}(n-1)!$ olur; işareti $(-1)^n$ yazan şık yanlıştır (ekrandan, 00:10:00).
- Grafik yönteminin tekrarı
  - $x_0$ noktasından $\Delta x$ adımlarla ilerlenir; $f(x_1)\cdot f(x_2) < 0$ olduğunda (sıfır geçişi) aralıkta en az bir kök vardır.
  - Sonra bir önceki noktaya dönülür, $\Delta x$ yarıya indirilir ve arama sürer.
  - Örnek: $f(x)=x^2-6x+5$, $x_0=1{,}5$, $\Delta x = 0{,}75$; kök $\approx 5$ (ekrandan, 00:20:00).
  - $\sin x$ gibi fonksiyonların sonsuz kökü olabilir; her arama tek bir kök bulur, diğerleri için başka aralık seçilir.
- Kapalı ve açık yöntem ayrımı
  - Kapalı (bracketing) yöntem: $[a,b]$ aralığı verilir ve arama bu aralığın dışına çıkmaz.
  - Açık yöntem: arama sırasında bulunan değerler aralığın dışına çıkabilir, sonuç ıraksayabilir.
- İkiye bölme (bisection) yöntemi
  - Sürekli, doğrusal olmayan, analitik çözümü zor tek bilinmeyenli denklemler için kullanılır.
  - Önce $f(a)\cdot f(b) < 0$ ile aralıkta kök olduğu gösterilir; sonra $c = (a+b)/2$ alınır, işaret değişiminin olduğu yarı tutulur.
  - Durma koşulu: $\dfrac{b-a}{2^n} < \varepsilon$ ya da $|x_{n+1}-x_n| < \varepsilon$ ya da $f(c) \approx 0$.
  - Örnek: $f(x)=x^3-7x^2+14x-6$, $[0,1]$, $\varepsilon=0{,}01$; dört iterasyonda $x \approx 0{,}5625$ (ekrandan, 00:30:00).
- Regula falsi (yanlış nokta, doğrusal interpolasyon) yöntemi
  - Orta nokta yerine $(a,f(a))$ ve $(b,f(b))$ noktalarından geçen doğrunun $x$ eksenini kestiği nokta alınır:
    - $c = \dfrac{b\,f(a) - a\,f(b)}{f(a) - f(b)}$ (ekrandan, 00:50:00).
  - $f(a)\cdot f(c) < 0$ ise $b=c$, $> 0$ ise $a=c$; $f(a)\cdot f(b)=0$ ise $a$ ya da $b$ köktür.
  - Formül doğru denkleminden ya da iki üçgenin benzerliğinden çıkarılabilir.
  - Örnek: $f(x)=x^3-2x^2-5$, $[2,3]$; $x_1 = 23/9 \approx 2{,}556$, $x_2 \approx 2{,}669$, $x_3 \approx 2{,}687$; kök $\approx 2{,}69$ (ekrandan, 00:55:00 ve 01:00:00).
- Arama algoritmalarıyla bağlantı
  - Grafik yöntemi sıralı dizide doğrusal (sequential) aramaya, ikiye bölme ikili aramaya (binary search), regula falsi interpolasyon aramasına karşılık gelir.
  - İkili aramada orta indis $m = (l+r)/2$; interpolasyon aramasında $m = \dfrac{r\cdot A[l] - l\cdot A[r]}{A[l]-A[r]}$ (ekrandan, 01:30:00).
- Newton-Raphson yöntemi (açık yöntem)
  - $x_n$ noktasındaki teğetin $x$ eksenini kestiği nokta bir sonraki tahmindir: $x_{n+1} = x_n - \dfrac{f(x_n)}{f'(x_n)}$.
  - Tek başlangıç değeri yeter; verilmemişse aralığın alt sınırı önerilir. Çok hızlı yakınsar ama ıraksayabilir ve türev gerektirir.
  - Formül Taylor serisinin ilk iki terimi sıfıra eşitlenerek de çıkarılır.
  - Örnek 1: $x^3-7x^2+14x-6=0$, $[0,1]$, $x_0=0$: $x_1 \approx 0{,}43$, $x_2 \approx 0{,}57$, ...
  - Örnek 2 (kutu problemi): $V = (6-2x)^2 x = x^3-6x^2+9x$ (sadeleştirilmiş); $V'=0$ denkleminin kökü Newton-Raphson ile $x \approx 1$, en büyük hacim 16 (ekrandan, 01:50:00).
- Secant (kiriş) yöntemi
  - Türevi almak zor olduğunda türev, iki noktadan geçen kirişin eğimiyle yaklaşık hesaplanır:
    - $x_{k+1} = x_k - \dfrac{(x_{k-1}-x_k)\,f(x_k)}{f(x_{k-1}) - f(x_k)}$ (ekrandan, 02:00:00).
  - İki başlangıç değeri gerekir. Örnek: $f(x) = \dfrac{e^x}{x} - \dfrac{\sin x}{x^2} + 2x - 10$, $x_{-1}=10$, $x_0=5$: $x_1 \approx 4{,}931924$ (ekrandan, 02:05:00).
- Tekrarlama (sabit nokta) yöntemine giriş
  - Denklemden bir $x$ terimi yalnız bırakılarak yardımcı bir fonksiyon kurulur ve arama bu fonksiyon üzerinden yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yöntemler birbirinin eksiğini kapatır
  - Grafik yöntemi → ikiye bölme → regula falsi → Newton-Raphson → secant sırası, her birinin bir öncekinin zorluğunu nasıl aştığını gösterir. Daha iyisini anlamak için daha kötüsünü görmek gerekir.
- Kökün aralıkta olduğunun ispatı
  - Kapalı yöntemlerde her şeyden önce $f(a)\cdot f(b) < 0$ gösterilmelidir. Değilse aralık değiştirilir.
- Formül ezberi gerekmez
  - Regula falsi formülünün mantığı (doğru denkleminde $y=0$ koymak) bilinmelidir; formülün kendisini ezberlemek önemli değildir.
- Newton-Raphson'un riskleri
  - $f(x_n)/f'(x_n)$ oranının işareti yüzünden kökten uzaklaşılabilir (ıraksama). Türevi zor fonksiyonlarda yöntem zorlaşır, bu yüzden secant kullanılır.
- Kodlama
  - C'de sembolik türev almak zordur; sayısal türev konusu görülene kadar Newton-Raphson yerine secant kodlanabilir. İkiye bölme ve regula falsi doğrudan kodlanabilir.

## Kısa Tekrar Notları

- Kök varlığı: $f(a)\cdot f(b) < 0$.
- İkiye bölme: $c=(a+b)/2$; yarılama oranı sabit $1/2$.
- Regula falsi: $c = \dfrac{b f(a) - a f(b)}{f(a)-f(b)}$; oran her adımda değişir.
- Newton-Raphson: $x_{n+1} = x_n - f(x_n)/f'(x_n)$; tek başlangıç, türev gerekir, ıraksayabilir.
- Secant: $f'(x_k) \approx \dfrac{f(x_{k-1})-f(x_k)}{x_{k-1}-x_k}$; iki başlangıç, türev gerekmez.
- Durma koşulları: $|x_{n+1}-x_n| < \varepsilon$, $|f(c)| < \varepsilon$, en çok iterasyon sayısı ya da (gerçek kök biliniyorsa) mutlak/bağıl hata.
- Kapalı yöntem aralık dışına çıkmaz; açık yöntem çıkabilir.
- Doğrusal arama ↔ grafik yöntemi, ikili arama ↔ ikiye bölme, interpolasyon araması ↔ regula falsi.

## Detaylı Açıklamalar

Derse önceki haftanın quiz sorularıyla başlandı. Kesme hatası sorusunda $\sin x = x - \frac{x^3}{3!} + \frac{x^5}{5!} - \frac{x^7}{7!} + \frac{x^9}{9!}$ serisinin ilk beş terimiyle $\sin(0{,}5) = 0{,}5 - 0{,}020833 + 0{,}000260 - 0{,}000002 + 0 = 0{,}479425$ bulunur; mutlak hata $|x_{\text{gerçek}} - x_{\text{yaklaşık}}|$, bağıl hata bunun gerçek değere oranıdır. Hata tanımında kaynaklar farkı iki yönde de yazabilir; mutlak değer alındığında sonuç değişmez.

<!-- BELİRSİZ: Soruda gerçek değer ekranda 0,47926 yazıyor; bu değerle mutlak hata 0,000165 çıkar. Cevaptaki 0,000001 için gerçek değer büyük olasılıkla 0,479426 olmalıydı (sin 0,5 = 0,4794255). -->

Taylor serisi sorusunda $f(x)=\ln(x+1)$ için türevler $f'(x)=(x+1)^{-1}$, $f''(x)=-(x+1)^{-2}$, $f'''(x)=2(x+1)^{-3}$, $f^{(4)}(x)=-6(x+1)^{-4}$, $f^{(5)}(x)=24(x+1)^{-5}$ olarak bulunur. Katsayılar $(n-1)!$ biçiminde büyür, işaret $(-1)^{n+1}$ ile değişir. Böylece $f^{(n)}(1) = 2^{-n}(-1)^{n+1}(n-1)!$ ve seri $\sum_{n=1}^{\infty} \frac{(-1)^{n+1}(x-1)^n}{2^n\, n}$ olur (ekrandan, 00:10:00).

- **Ders sonrası not:** Bu açılımda $n=0$ terimi $f(1)=\ln 2$ dir; tam seri $\ln 2 + \sum_{n=1}^{\infty} \frac{(-1)^{n+1}(x-1)^n}{2^n n}$ olur. Derste bir öğrencinin bir hesap aracında gördüğü "$\ln 2$" terimi bu yüzden doğrudur.

Asıl konu doğrusal olmayan denklemlerin kök bulma yöntemleridir. Grafik yönteminde $f(x)=x^2-6x+5$ için $x_0=1{,}5$ ve $\Delta x=0{,}75$ ile ilerlenir; $4{,}5$ noktasında $f=-1{,}75$, $5{,}25$ noktasında $f=+1{,}0625$ olduğundan kök bu aralıktadır. Sonra $\Delta x$ sırasıyla $0{,}375$, $0{,}1875$, $0{,}094$, $0{,}047$, $0{,}0235$ yapılarak aralık daraltılır ve kök $\approx 5$ bulunur (ekrandan, 00:20:00).

İkiye bölme yönteminde $f(x)=x^3-7x^2+14x-6$, $[0,1]$, $\varepsilon=0{,}01$ örneği çözülür (ekrandan, 00:30:00): $f(0)=-6$, $f(1)=2$; $c=0{,}5$, $f(0{,}5)=-0{,}625$ → $[0{,}5;\,1]$; $c=0{,}75$, $f(0{,}75)=0{,}9844$ → $[0{,}5;\,0{,}75]$; $c=0{,}625$, $f(0{,}625)=0{,}2598$ → $[0{,}5;\,0{,}625]$; $c=0{,}5625$, $f(0{,}5625)=-0{,}1618$. Hata ölçütü sağlandığı için $x \approx 0{,}5625$ alınır. Kaç iterasyon gerektiği $\frac{b-a}{2^n} < \varepsilon$ eşitsizliğinin logaritması alınarak önceden hesaplanabilir.

- **Ders sonrası not:** Ekranda hata her adımda o anki aralık genişliği $2^n$'e bölünerek hesaplanmış (örneğin $\frac{0{,}625-0{,}5}{2^4}$). Ölçüt büyük olasılıkla ilk aralıkla kurulmalıdır: $\frac{b_0-a_0}{2^n} < \varepsilon$, yani $n > \log_2\frac{b-a}{\varepsilon}$. Burada $n > \log_2 100 \approx 6{,}64$, yani 7 iterasyon gerekir. Gerçek kök $2-\sqrt{2} \approx 0{,}5858$ olduğu için $0{,}5625$'in hatası yaklaşık $0{,}023$'tür. Derste yazılan $\frac{\log(b-a)}{\log \varepsilon} < n$ dönüşümü de doğru değildir; doğrusu $n > \frac{\log(b-a) - \log\varepsilon}{\log 2}$.

Regula falsi'de sabit $1/2$ oranı yerine $(a,f(a))$ ve $(b,f(b))$ noktalarından geçen doğru kullanılır. Eğim $m = \frac{f(b)-f(a)}{b-a}$, doğru $y - f(b) = m(x-b)$; $y=0$ konunca $c = \frac{b f(a) - a f(b)}{f(a)-f(b)}$ çıkar. Aynı sonuç $\frac{-f(a)}{c_1-a} = \frac{f(b)}{b-c_1}$ üçgen benzerliğinden de elde edilir (ekrandan, 01:05:00). $f(x)=x^3-2x^2-5$ örneğinde $f(2)=-5$, $f(3)=4$; $x_1 = \frac{2\cdot 4 - 3\cdot(-5)}{4+5} = \frac{23}{9} \approx 2{,}556$, $f(2{,}556) \approx -1{,}3676$ olduğundan $a=2{,}556$ olur; $x_2 \approx 2{,}669124$, $f(2{,}669)\approx -0{,}2341$; $x_3 \approx 2{,}687318$. Ekrandaki ölçüt $\frac{3-2{,}687318}{2^4} = 0{,}019542$ (ekranda $< 0{,}01$ yazılı) ile durulmuş ve kök $\approx 2{,}69$ alınmıştır (ekrandan, 01:00:00).

- **Ders sonrası not:** $0{,}019542$ değeri $0{,}01$'den küçük değildir; hoca da bir iterasyon daha gitmenin daha doğru olacağını söyledi. Bir adım daha ($x_4 \approx 2{,}6901$) ölçütü sağlar. Python ile kontrol edilen kök yaklaşık $2{,}6906$'dır.

Bu yöntemler dizide aramaya da çevrildi. Sıralı bir dizide doğrusal arama `while (l <= r && A[l] != key) l++;` biçimindedir; koşul sırası önemlidir, çünkü önce sınır kontrolü yapılmazsa dizinin dışına erişilir. İkili aramada $m = (l+r)/2$ alınır; `A[m] > key` ise `r = m-1`, `A[m] < key` ise `l = m+1` yapılır ve $m$ yeniden hesaplanır. Orta indisi $\frac{r\cdot A[l] - l\cdot A[r]}{A[l]-A[r]}$ ile hesaplamak interpolasyon aramasıdır (ekrandan, 01:30:00). 1000 sayfalık bir kitapta 300. sayfayı aramak benzetmesiyle: sayfa sayfa bakmak doğrusal arama, ortadan bölmek ikili arama, kitabı yaklaşık doğru yerden açmak interpolasyon aramasıdır.

Newton-Raphson'da $x_0$ noktasındaki teğetin eğimi $f'(x_0)$'dır; $y - f(x_0) = f'(x_0)(x - x_0)$ doğrusunda $y=0$ konunca $x_1 = x_0 - \frac{f(x_0)}{f'(x_0)}$ bulunur (ekrandan, 01:40:00). Aynı formül Taylor serisinde $f(x_1) \approx f(x_0) + f'(x_0)(x_1-x_0) = 0$ yazılarak da çıkar (ekrandan, 01:55:00). Kutu probleminde $V=(6-2x)^2 x = 4x^3-24x^2+36x$, 4'e bölünerek $x^3-6x^2+9x$ alınır; $V'=3x^2-12x+9=0$ ise $x^2-4x+3=0$ olur. Newton-Raphson $f(x)=x^2-4x+3$, $f'(x)=2x-4$, $x_0=0$ ile $0{,}75 \to 0{,}975 \to 0{,}9997 \to \dots \to 1$ verir. $x=3$'te kutunun tabanı sıfır olacağından $x=1$ alınır ve hacim $(6-2)^2\cdot 1 = 16$ olur.

Secant yönteminde türev, $x_k$ ile ona yakın $x_{k-1}$ noktalarından geçen kirişin eğimiyle değiştirilir. Bu yüzden iki başlangıç değeri gerekir. $f(x)=\frac{e^x}{x}-\frac{\sin x}{x^2}+2x-10$ örneğinde $x_{-1}=10$, $x_0=5$ ile ilk adım $x_1 = 5 - \frac{f(5)(10-5)}{f(10)-f(5)} \approx 4{,}931924$ olur. İterasyonlar ilerledikçe ardışık değerlerin farkı sıfıra yaklaşır ve algoritma durdurulur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
