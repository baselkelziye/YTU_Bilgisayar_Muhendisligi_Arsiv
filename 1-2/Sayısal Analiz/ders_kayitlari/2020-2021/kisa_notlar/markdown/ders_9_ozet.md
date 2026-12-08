# Ders 9 Çalışma Özeti: Sayısal Türev ve Sayısal İntegral (Sonlu Farklar, Taylor Serisiyle Türev, Trapez ve Simpson Kuralları)

## Genel Konular

- Ara sınav sorularının çözüm üzerinden tekrarı
  - Gauss-Seidel: bir problem metninden üç bilinmeyenli doğrusal denklem takımı kurulur, her bilinmeyen kendi denkleminden yalnız bırakılır ve en güncel değerlerle iterasyon yapılır (ekrandan, 00:20:00 ve 00:25:00).
  - Köşegene mutlak değerce en büyük katsayıları getirmek (elementer satır işlemleriyle) zorunlu değildir; yakınsamayı hızlandırmak içindir.
  - Newton-Raphson ile $\sqrt{3}$: köklü ifadeden kurtulmak için $f(x)=x^2-3$, $f'(x)=2x$ alınır (ekrandan, 00:30:00).
  - Durma koşulu her iterasyonda $|x_{n+1}-x_n|<\varepsilon$ ile kontrol edilir; aranan gerçek değerle karşılaştırma yapılmaz.
- Sayısal türevin anlamı
  - Türev, bir noktadaki teğetin eğimidir; $f'(x)=\lim_{h\to0}\frac{f(x+h)-f(x)}{h}$.
  - Analitik türev kurallarla yeni bir fonksiyon bulur; sayısal türev bir noktadaki türev değerini yaklaşık hesaplar.
  - Türevi zor alınan fonksiyonlarda (örneğin Newton-Raphson'daki $f'(x)$ yerine) sayısal türev kullanılabilir.
- Basit sonlu fark formülleri
  - Geri fark: $f'(x_i)\approx\frac{f(x_i)-f(x_i-h)}{h}$ (ekrandan, 00:45:00).
  - İleri fark: $f'(x_i)\approx\frac{f(x_i+h)-f(x_i)}{h}$.
  - Merkezi fark: $f'(x_i)\approx\frac{f(x_i+h)-f(x_i-h)}{2h}$; genelde daha iyi sonuç verir.
- Taylor serisiyle sayısal türev formülü türetme
  - $f(x_i+h)$ ve $f(x_i+2h)$ Taylor serisine açılır, istenmeyen türev terimi uygun katsayıyla çarpılıp toplanarak yok edilir.
  - Birinci türev (ileri, üç nokta): $f'_i=\frac{1}{2h}\left[-3f_i+4f_{i+1}-f_{i+2}\right]$ (ekrandan, 01:05:00).
  - İkinci türev (ileri, üç nokta): $f''_i=\frac{1}{h^2}\left[f_i-2f_{i+1}+f_{i+2}\right]$ (ekrandan, 01:20:00).
  - Taylor serisi, bir fonksiyonu polinom olarak yazmanın temelidir: $k$. katsayı $\frac{f^{(k)}(0)}{k!}$ olur.
- Dizilerin (ayrık verinin) türevi
  - Bir dizinin türevi ardışık elemanların farkıdır: $d_i=a_{i+1}-a_i$; adım en az 1'dir (merkezi farkta 2).
  - Ayrık zamanlı işaretlerin türev ve integralinde aynı yaklaşım kullanılır.
- Sayısal integral
  - Belirli integralin ($\int_a^b f(x)\,dx$) yaklaşık değeri, fonksiyonu parça parça polinomlarla değiştirip alan hesaplayarak bulunur (Newton-Cotes yaklaşımı).
  - Trapez (yamuk) kuralı: doğru (1. derece) uydurur.
  - Simpson 1/3 kuralı: üç noktadan parabol (2. derece) uydurur.
  - Simpson 3/8 kuralı: dört noktadan kübik polinom (3. derece) uydurur.
  - Aralık ne kadar çok parçaya bölünürse sonuç gerçek değere o kadar yaklaşır.
- İki katlı integralin sayısal çözümü
  - Önce içteki integral, sonra dıştaki integral aynı kurallarla hesaplanır.
- MATLAB ile türev
  - `diff(y)` sayısal (ayrık) fark alır; `syms x` ve `diff(x^2)` sembolik türev verir (ekrandan, 02:40:00 ve 02:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Durma koşulu her iterasyonda kontrol edilmelidir
  - Newton-Raphson'da ilk iterasyonlarda kontrol etmeyip bir anda durmak ya da sonucu bilinen gerçek değerle karşılaştırmak yanlıştır; ardışık iki kök tahmini arasındaki farka bakılır.
  - Gauss-Seidel'de durma koşulunu bütün değişkenler sağlamalıdır; tek bir değişkenin farkı eşiğin altına inince durulmaz.
- Aranan değer formülün içinde kullanılmaz
  - $\sqrt{3}$ aranırken $f(x)=x-\sqrt{3}$ yazmak hatadır; çünkü hesaplanmak istenen değer fonksiyonun içinde zaten kullanılmış olur.
- Sayısal türev ve integral yaklaşıktır
  - Hiçbir yöntem tam değeri garanti etmez; merkezi fark ya da Simpson daha hassas olabilir ama yine yaklaşıktır.
- Formüller ezberlenmez, kullanılır
  - Bu iki konu formül üzerinden ilerler; ispatlar yerine formülde doğru değerleri yerine koymak önemlidir.
- Kodlama
  - Trapez ve Simpson kuralları tek bir döngü ve tek/çift indis kontrolüyle kolayca kodlanır; farklı $n$ değerleriyle denemek önerildi.

## Kısa Tekrar Notları

- Geri fark: $\frac{f_i-f_{i-1}}{h}$, ileri fark: $\frac{f_{i+1}-f_i}{h}$, merkezi fark: $\frac{f_{i+1}-f_{i-1}}{2h}$.
- $f(x)=e^x$, $x=1$, $h=0.1$: ileri $\approx2.86$, geri $\approx2.59$, merkezi $\approx2.72$, analitik $2.7183$.
- $f(x)=x^2$, $x=1$, $h=0.1$: geri $1.9$, ileri $2.1$, merkezi $2.0$, analitik $2$.
- Taylor ile: $f'_i=\frac{-3f_i+4f_{i+1}-f_{i+2}}{2h}$, $f''_i=\frac{f_i-2f_{i+1}+f_{i+2}}{h^2}$.
- Dizinin türevi: $[4,8,3,7,10]\to[4,-5,4,3]$.
- Trapez: $I\approx\frac{h}{2}\left[y_0+2(y_1+\dots+y_{n-1})+y_n\right]$.
- Simpson 1/3 ($n$ çift): $I\approx\frac{h}{3}\left[y_0+y_n+4\sum_{\text{tek}}y_k+2\sum_{\text{çift}}y_k\right]$.
- Simpson 3/8 (tek parça): $I\approx(b-a)\frac{f(a)+3f(x_1)+3f(x_2)+f(b)}{8}$, $x_1=a+\frac{b-a}{3}$, $x_2=a+2\frac{b-a}{3}$.
- $\int_0^1\frac{dx}{1+x^2}$, trapez $n=4$: $0.78279$; gerçek $\pi/4=0.78539$; hata $0.0026$ ($n=9$ ile $0.00051$).
- Negatif bölgede alan hesaplanırken eğrinin $x$ ekseni altında kalan kısmının mutlak değeri alınır.

## Detaylı Açıklamalar

Derse ara sınav sorularının çözümüyle başlandı. Birinci soru bir üretim probleminden doğrusal denklem takımı kurmayı istiyordu. Üç paket türü için bilinmeyenler $x$, $y$, $z$ alınınca denklemler $2x+6y+10z=270$, $x+3y+4z=130$, $x+y+3z=85$ olur (ekrandan, 00:25:00). Gauss-Seidel için her bilinmeyen bir denklemden yalnız bırakılır: $x=85-y-3z$, $y=(130-x-4z)/3$, $z=(270-2x-6y)/10$. Başlangıç $(49,19,4)$ ile ilk iterasyon $x=54$, $y=20$, $z=4.2$ verir (ekrandan, 00:20:00). Her yeni değer bir sonraki denklemde hemen kullanılır. Değişimlerin hepsi $0.1$'in altına dokuzuncu iterasyon civarında iner. Hoca hesapları bir tablolama programında hücre formülleriyle yaptı ve hesap makinesi yerine böyle bir araç kullanmayı önerdi. Ders sonrası not: Altyazıda yuvarlanmış sonuç "50, 20 ve 4" diye geçiyor. Denklemlerin tam çözümü $(50, 20, 5)$'tir ve yineleme $z$ için 5'e yaklaşır (python ile denetlendi).

İkinci soruda $\sqrt{3}$ Newton-Raphson ile bulunuyordu ($x_0=0.5$, hata $0.005$). Önce $x^2=3$ yazılıp $f(x)=x^2-3$, $f'(x)=2x$ elde edilir ve $x_{n+1}=x_n-\frac{f(x_n)}{f'(x_n)}$ uygulanır. Sık yapılan iki hata anlatıldı. Birincisi durma koşulunu yalnız son adımda ve gerçek $\sqrt{3}$ değerine göre kontrol etmektir. Doğrusu her adımda ardışık tahminlerin farkına bakmaktır. İkincisi $f(x)=x-\sqrt{3}$ kurmaktır. Bu durumda $f'(x)=1$ olur, ama $f(x)$ hesabı aranan değeri zaten kullanır.

Sayısal türev, türevin limit tanımından gelir. Bir $x_i$ noktasından $h$ kadar ileri ya da geri gidilir, $y$'deki değişim $x$'teki değişime bölünür. Örneğin $f(x)=4x$, $x_i=5$, $h=0.05$ için geri fark $\frac{f(5)-f(4.95)}{0.05}=4$ olur (ekrandan, 00:45:00). Merkezi fark noktanın iki yanına bakar ve $2h$'ye böler. Bükülme noktaları olan, hızlı değişen fonksiyonlarda iki yana bakmak daha hassastır. $x^3$ için çizilen grafiklerde ileri ve geri farklar analitik türevin iki yanında kalır, merkezi fark ise neredeyse üstüne oturur. $h$ küçüldükçe hepsi analitik türeve yaklaşır.

Daha yüksek mertebeden türevler için Taylor serisi kullanılır. $f(x_i+h)=f(x_i)+hf'(x_i)+\frac{h^2}{2!}f''(x_i)+\dots$ ve $f(x_i+2h)$ açılımlarında $h$ küçük olduğu için yüksek kuvvetli terimler atılır. Birinci türevi çekmek için ilk açılım $-4$ ile çarpılıp ikincisiyle toplanır, $f''$ terimleri yok olur ve $f'_i=\frac{1}{2h}[-3f_i+4f_{i+1}-f_{i+2}]$ bulunur. İkinci türev için ilk açılım $-2$ ile çarpılır, $f'$ terimleri yok olur ve $f''_i=\frac{1}{h^2}[f_i-2f_{i+1}+f_{i+2}]$ elde edilir (ekrandan, 01:05:00 ve 01:20:00). Aynı yol geri farklarla ($x_i-h$, $x_i-2h$) ve daha fazla terimle de izlenebilir.

Bir C dizisinin türevi de aynı mantıkla alınır. İleri farkta `a[i+1]-a[i]`, merkezi farkta `(a[i+1]-a[i-1])/2` hesaplanır. Ayrık dünyada adım en az 1'dir. Bu yaklaşım ayrık zamanlı işaretlerde (ses, görüntü) de kullanılır.

Sayısal integralde fonksiyon parça parça polinomla değiştirilir. Trapez kuralında komşu iki nokta doğruyla birleştirilir ve yamuk alanları toplanır. İç noktalar iki yamukta ortak olduğu için iki kez sayılır. Simpson 1/3 kuralında $[-h,h]$ üzerinde $p(x)=ax^2+bx+c$ parabolünün integrali $\frac{h}{3}(2ah^2+6c)$ olur. $y_0+y_2=2ah^2+2c$ ve $y_1=c$ kullanılınca $S=\frac{h}{3}(y_0+4y_1+y_2)$ bulunur. Parçalar birleşince tek indisli değerler 4, iç çift indisli değerler 2 katsayı alır. Simpson 3/8 kuralı aralığı üç eşit parçaya böler. Böylece dört nokta elde edilir ve bu noktalardan kübik polinom ($Ax^3+Bx^2+Cx+D$) uydurulur (ekrandan, 02:25:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
