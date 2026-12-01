# Ders 5 Çalışma Özeti

## Genel Konular

- Dürtü yanıtının tekrarı
  - Bir sistemin girişine dürtü uygulandığında çıkışta elde edilen fonksiyon dürtü yanıtıdır: sistem denkleminde $x$ yerine $\delta$, $y$ yerine $h$ yazılır.
  - Örnek: $y[n]=4x[n]+6x[n-2]$ için $h[n]=4\delta[n]+6\delta[n-2]$; $n=0$'da 4, $n=2$'de 6 genlikli iki dürtü (ekrandan, 00:15:00).
  - Dürtü yanıtı sağ yanlıysa ($t<0$ ya da $n<0$ için sıfırsa) sistem nedenseldir.
  - Dürtü yanıtı sisteme özgüdür; sistemi karakterize eder.
- Zamanla değişmezlik ve doğrusallık (LTI)
  - Zamanla değişmez sistemde dürtü $\tau$ kadar geciktirilirse yanıt da aynı biçimde $\tau$ kadar gecikir: $h_\tau(t)=h(t-\tau)$ (ekrandan, 00:20:00).
  - Genişletilmiş doğrusallık: $\sum_k a_k x_k[n]$ girişinin çıkışı $\sum_k a_k y_k[n]$ olur.
  - Konvolüsyon tanımı yalnız doğrusal ve zamanla değişmez (LTI) sistemler için geçerlidir.
- Bir sinyalin dürtülerin ağırlıklı toplamı olarak yazılması
  - Ayrık zamanda: $x[n]=\sum_{k=-\infty}^{\infty}x[k]\,\delta[n-k]$ (ekrandan, 00:30:00).
  - Sürekli zamanda: $x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau$.
- Konvolüsyon integralinin türetilmesi
  - $\delta(t)\to h(t)$, $a_0\delta(t)\to a_0h(t)$, $\delta(t-\tau)\to h(t-\tau)$, $x(\tau)\delta(t-\tau)\to x(\tau)h(t-\tau)$; hepsi toplanınca (integral) çıkış elde edilir (ekrandan, 00:40:00).
  - $y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau = x(t)*h(t)$.
  - Ayrık karşılığı konvolüsyon toplamıdır: $y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k]$.
- Çıkışı bulmanın üç yolu
  - Zaman domeninde konvolüsyon: $y(t)=x(t)*h(t)$.
  - Laplace dönüşümü: $Y(s)=X(s)H(s)$; $H(s)$ transfer fonksiyonudur; ters Laplace ile $y(t)$ bulunur.
  - Fourier dönüşümü: $Y(\omega)=X(\omega)H(\omega)$; $H(\omega)$ frekans yanıtıdır; ters Fourier ile $y(t)$ bulunur.
  - Ayrık zamanda Laplace yerine Z dönüşümü kullanılır: $Y(z)=X(z)H(z)$.
- Nedensel sistem ve nedensel girişte integral sınırları
  - Nedensel sistem: üst sınır $t$ olur. Nedensel giriş: alt sınır $0$ olur. İkisi birden: $y(t)=\int_0^t x(\tau)h(t-\tau)\,d\tau$.
- Konvolüsyonun özellikleri (ekrandan, 01:05:00)
  - Değişme, birleşme (kaskat sistemlerin sırası değiştirilebilir), dağılma (paralel sistemler), türev ve integral özellikleri.
- Birim basamak yanıtı
  - $\delta(t)=\dfrac{du(t)}{dt}$ olduğundan dürtü yanıtı birim basamak yanıtının türevidir: $h(t)=\dfrac{ds(t)}{dt}$.
- Grafiksel konvolüsyon adımları ve bir çözümlü örnek
  - Adımlar: $\tau$ cinsinden yaz, kısa sinyali tersle, kenarları bul, $t$ kadar kaydır, örtüşme bölgelerini bul, her bölgede çarpıp integral al, sonucu birleştir.
  - Örnek: $x(t)=2$ ($0\le t\le 2$), $h(t)=3$ ($0\le t\le 1$); sonuç yamuk biçimli bir çıkış.
- MATLAB simülasyonları
  - Sürekli ve ayrık konvolüsyonu gösteren hazır demo programlarıyla terslenen sinyalin kaydırılması ve çıkışın oluşumu izlendi.
- Konvolüsyonel sinir ağları (CNN) ile bağlantı
  - Görüntü iki boyutlu bir sinyaldir; CNN katmanları ayrık konvolüsyon uygular.

## Hocanın Özellikle Vurguladığı Kısımlar

- Konvolüsyon yalnız LTI sistemler için tanımlıdır
  - Türetmede hem doğrusallık hem zamanla değişmezlik kullanıldığı için bu özelliklerden biri yoksa konvolüsyon kullanılamaz.
- Dürtü yanıtını iyi oturtmak
  - Bütün konvolüsyon hesabı dürtü yanıtı üzerinden yürür; dürtü yanıtını bilen sistemi bilir.
- Çıkışı bulmanın birden fazla yolu var
  - Dürtü yanıtı, transfer fonksiyonu ve frekans yanıtı sistemi karakterize eden üç kavramdır; konvolüsyon zor gelirse dönüşüm yolları kullanılabilir.
- İlk üç özellik önemli
  - Değişme, birleşme ve dağılma özellikleri sorularda kullanılır; türev ve integral özellikleri daha az kullanılır.
- Bölgeleri ayırmak
  - Çıkışın her noktası için ayrı integral almak yerine örtüşme bölgeleri belirlenir; sınavda bölgelerin gösterilmesi beklenir.
  - Her iki sinyal de sınırlı süreliyse genelde beş bölge vardır; iki uç bölgede çıkış sıfırdır.
- Kısa sinyali terslemek
  - Değişme özelliği nedeniyle hangi sinyalin terslendiği sonucu değiştirmez, ama kısa olanı terslemek işlemi kolaylaştırır.

## Kısa Tekrar Notları

- $h$: dürtü yanıtı; denklemde $x\to\delta$, $y\to h$.
- Sağ yanlı dürtü yanıtı $\Rightarrow$ nedensel sistem.
- $x(t)=\int x(\tau)\delta(t-\tau)\,d\tau$, $x[n]=\sum x[k]\delta[n-k]$.
- $y(t)=x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$; $y[n]=\sum_k x[k]h[n-k]$.
- $Y(s)=X(s)H(s)$, $Y(\omega)=X(\omega)H(\omega)$, $Y(z)=X(z)H(z)$.
- Nedensel sistem + nedensel giriş: $\int_0^t$.
- $x*h=h*x$; $(x*h_1)*h_2=x*(h_1*h_2)$; $x*(h_1+h_2)=x*h_1+x*h_2$.
- $h(t)=ds(t)/dt$.
- $h(t-\tau)$'da $t$ artınca terslenmiş sinyal sağa kayar.
- Örnek sonuç: $y=0$ ($t<0$), $6t$ ($0\le t\le1$), $6$ ($1<t\le2$), $-6t+18$ ($2<t\le3$), $0$ ($t>3$).

## Detaylı Açıklamalar

- **Dürtü yanıtı ve nedensellik.** Bir sistemin dürtü yanıtını bulmak için sistem denkleminde giriş yerine $\delta$ yazılır, çıkış $h$ olarak adlandırılır. $y[n]=4x[n]+6x[n-2]$ sisteminde $h[n]=4\delta[n]+6\delta[n-2]$ bulunur; grafikte $n=0$'da 4, $n=2$'de 6 genlikli iki dürtü vardır (ekrandan, 00:15:00). Sistem, çıkışı yalnız girişin şimdiki ve geçmiş değerlerine bağlı olduğu için nedenseldir. Aynı sonuç dürtü yanıtından da okunur: $h[n]$ yalnız $n\ge 0$ için değer alır, yani sağ yanlıdır. Sağ yanlı dürtü yanıtı nedensel sistem demektir.
- **Zamanla değişmezlik.** Slayttaki zamanla değişen sistem örneğinde, $\tau$ anında verilen dürtünün yanıtı $t=0$'daki yanıtın kaydırılmış hali değildir; bu yüzden sistem zamanla değişir. Zamanla değişmez sistemde ise $h_\tau(t)=h(t-\tau)$ olur: dürtü ne kadar gecikirse yanıt da o kadar gecikir (ekrandan, 00:20:00). Hoca bunu bir butona basınca bir saniye ses çalan bir sistemle anlattı: butona on saniye sonra basılırsa aynı ses on saniye sonra başlar.
- **Sinyali dürtülerle yazmak.** Beyaz tahtada $x[1]=2$, $x[2]=1$, $x[3]=2$ olan bir sinyal $x[n]=2\delta[n-1]+1\cdot\delta[n-2]+2\delta[n-3]$ olarak yazıldı. Katsayılar sinyalin o noktadaki değeridir: $x[n]=x[1]\delta[n-1]+x[2]\delta[n-2]+x[3]\delta[n-3]$. Genel hali $x[n]=\sum_{k}x[k]\delta[n-k]$'dır (ekrandan, 00:30:00). Sürekli zamanda toplam integrale dönüşür.
- **Konvolüsyon integralinin türetilmesi.** LTI bir $H$ sisteminde $\delta(t)\to h(t)$ olduğu biliniyor. Doğrusallıktan $3\delta(t)\to 3h(t)$ ve genel olarak $a_0\delta(t)\to a_0h(t)$. Zamanla değişmezlikten $\delta(t-\tau)\to h(t-\tau)$. $x(\tau)$, $t$'ye bağlı olmayan sabit bir katsayı gibi davrandığından $x(\tau)\delta(t-\tau)\to x(\tau)h(t-\tau)$; bu, $t=\tau$ anındaki tek bir dürtüdür. Sinyalin tamamı bu dürtülerin integrali olduğundan doğrusallık gereği çıkış da integral olur (ekrandan, 00:40:00):
  $$y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau = x(t)*h(t)$$
  Ayrık zamanda integral yerine toplam gelir: $y[n]=\sum_{k=-\infty}^{\infty}x[k]h[n-k]$ (konvolüsyon toplamı).
- **Çıkışı bulmanın üç yolu.** (1) Zaman domeninde $y(t)=x(t)*h(t)$. (2) Laplace dönüşümüyle $Y(s)=X(s)H(s)$, ardından ters Laplace; $H(s)$ transfer fonksiyonudur (ekrandan, 00:50:00). (3) Fourier dönüşümüyle $Y(\omega)=X(\omega)H(\omega)$, ardından ters Fourier; $H(\omega)$ frekans yanıtıdır. Dönüşüm domeninde konvolüsyon sıradan çarpıma dönüşür. Dönüşümler büyük harfle, sinyaller küçük harfle gösterilir. Ayrık zamanda aynı şema Z dönüşümüyle ($Y(z)=X(z)H(z)$) ve ayrık Fourier dönüşümüyle kurulur (ekrandan, 02:05:00).
- **Nedensellik ve integral sınırları.** Nedensel sistemde $t<0$ için $h(t)=0$, dolayısıyla $\tau>t$ için $h(t-\tau)=0$ olur ve üst sınır $t$'ye iner (ekrandan, 00:55:00). Giriş nedenselse $\tau<0$ için $x(\tau)=0$ olur ve alt sınır $0$'a çıkar. İkisi birden geçerliyse sınırlar $0$ ile $t$ arasıdır.
- **Özellikler.** Değişme: $x*h=h*x$; sistemin dürtü yanıtı ile girişin rolleri değiştirilebilir. Birleşme: $[x*h_1]*h_2=x*[h_1*h_2]$; kaskat (seri) iki sistem tek bir $h_1*h_2$ sistemi gibi düşünülebilir ve sıraları değiştirilebilir. Dağılma: $x*[h_1+h_2]=x*h_1+x*h_2$; paralel bağlı sistemler toplam $h_1+h_2$ dürtü yanıtlı tek sistem gibidir. Türev: $\frac{d}{dt}[x*v]=\dot x*v=x*\dot v$. İntegral: $\int_{-\infty}^t y(\lambda)d\lambda=\left[\int_{-\infty}^t x(\lambda)d\lambda\right]*h(t)=x(t)*\left[\int_{-\infty}^t h(\lambda)d\lambda\right]$ (ekrandan, 01:05:00).
- **Birim basamak yanıtı.** Pratikte çok kısa ve yüksek genlikli bir darbe uygulamak zordur; giriş genliği sınırlı olduğunda kısa darbe çok az enerji taşır (ekrandan, 01:15:00). Bunun yerine birim basamak yanıtı $s(t)$ ölçülür. $u(t)$'nin türevi $\delta(t)$ olduğundan ve türev ile sistem sırası değiştirilebildiğinden $h(t)=ds(t)/dt$.
- **Grafiksel konvolüsyon örneği.** $x(t)=2$ ($0\le t\le2$), $h(t)=3$ ($0\le t\le1$) (ekrandan, 01:35:00). Kısa olan $h$ terslenir; $h(-\tau)$, $[-1,0]$ aralığında 3 genlikli olur. $h(t-\tau)$'nun kenarları $t-1$ ve $t$'dir. Bölgeler (ekrandan, 01:40:00–01:55:00):
  - $t<0$: örtüşme yok, $y(t)=0$.
  - $0\le t\le1$: kısmi örtüşme, $y(t)=\int_0^t 6\,d\tau=6t$.
  - $1<t\le2$: tam örtüşme, $y(t)=\int_{t-1}^t 6\,d\tau=6$.
  - $2<t\le3$: kısmi örtüşme, $y(t)=\int_{t-1}^2 6\,d\tau=-6t+18$.
  - $t>3$: örtüşme yok, $y(t)=0$.
  Sonuç rampayla 6'ya çıkan, $1$–$2$ arasında sabit kalan, sonra rampayla inen bir yamuktur. MATLAB demosunda $t=0{,}5$ için yarı örtüşmeyle $0{,}5\times6=3$ değeri görüldü. Sonuçlar ajan tarafından python ile sayısal olarak doğrulandı.
- **Ayrık konvolüsyon demosu.** 2 genlikli, $n=0$'dan $9$'a kadar süren bir darbe ile her adımda yarıya inen üstel bir dürtü yanıtı ($1, 0{,}5, 0{,}25, \dots$) konvolüsyona sokuldu (ekrandan, 02:10:00). $y[0]=2\cdot1=2$, $y[1]=2\cdot1+2\cdot0{,}5=3$, $y[2]=2(1+0{,}5+0{,}25)=3{,}5$. Çıkış tam örtüşme bitene kadar artışı azalarak büyür, sonra azalır. Ayrık zamanda integral yerine karşılıklı çarpımların toplamı alındığı için hesap daha kolaydır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
