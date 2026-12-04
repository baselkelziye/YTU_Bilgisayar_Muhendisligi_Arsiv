# Ders 6 Genişletilmiş Notu: Fourier Serisi Örneği ve Fourier Dönüşümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Fourier Serisinin Hatırlatılması
- 2. Sınav Tipi Örnek: Kare Dalganın Fourier Serisi
- 3. Periyodik Olmayan İşaretler ve Fourier Dönüşümü
- 4. Fourier Dönüşümü Örnekleri
- 5. Frekans Cevabı
- 6. Fourier Dönüşümü Tabloları ve Özellikleri
- 7. Konvolüsyon Özelliği ve Filtreleme
- 8. Fourier Dönüşümüyle Diferansiyel Denklem Çözümü
- 9. Uygulamalar: Modülasyon ve Radyo Haberleşmesi
- 10. Uygulama: Makine Öğrenmesinde Öznitelik Çıkarımı
- Örnek Sorular
- Dersin Toparlaması

## 1. Fourier Serisinin Hatırlatılması

Ders, önceki derste başlanan Fourier serilerinin kısa bir tekrarıyla açıldı. Amaç bir $x(t)$ işaretini farklı sinüzoidal işaretlerin toplamı olarak yazmak, yani işareti trigonometrik bileşenlerine ayırmaktır (dekompozisyon). Her sinüzoidal bileşenin kendine ait bir genliği, frekansı ve fazı vardır. Slayttaki konuşma işareti örneğinde bu fikir şöyle yazıldı (ekrandan, 00:05:00):

$$x(t)=\sum_i A_i\cos(2\pi f_i t+\varphi_i)$$

Slayttaki "BAT" kelimesinin sesli harf bölgesi yaklaşık periyodiktir; periyodu yaklaşık $T=0{,}0065$ s'dir (ekrandan, 00:05:00).

İşaret böyle bir denklemle verilirse frekans düzlemine geçmek için Euler formülü kullanılır:

$$\cos(\omega t)=\tfrac12\left(e^{j\omega t}+e^{-j\omega t}\right),\qquad \sin(\omega t)=\tfrac{1}{2j}\left(e^{j\omega t}-e^{-j\omega t}\right)$$

Paydadaki $j$'den kurtulmak için pay ve payda $j$ ile çarpılır; bu, bileşenin faz bilgisini de açığa çıkarır. Bu açılımda her kosinüs iki üstel terime ayrıldığı için işaretin negatif frekanslı bir bileşeni de görünür. Frekans spektrumunda yatay eksen frekans, düşey eksen genlik ya da fazdır. Hoca slayttaki $A\cos(7t)$ örneğinde $7$ değerinin hertz değil açısal frekans (rad/s) olduğunu, spektrumda $+7$ ve $-7$ noktalarında birer bileşen görüldüğünü hatırlattı.

Daha karmaşık bir örnekte işaretin bir DC bileşeni (10) ve biri 100 Hz, diğeri 250 Hz olan iki sinüzoidal bileşeni vardı. Böyle bir işaret "10 artı iki kosinüs" diye yazılır; birinci kosinüsün açısal frekansı $2\pi\cdot100$'dür ve fazı da formülden okunur.

### 1.1 Denklem yerine dalga formu verilirse

Asıl soru, denklem değil yalnız periyodik bir dalga formu verildiğinde bileşenlerin nasıl bulunacağıdır. Fourier serileri burada devreye girer: $x(t)$, temel frekansın katlarındaki üstel işaretlerin $c_k$ katsayılarıyla ağırlıklı toplamı olarak yazılır. $c_k$ katsayıları, daha önce görülen $a_k$ ve $b_k$ katsayılarının genelleştirilmiş halidir. Sonunda yine temel frekansta bir $A_1$ genliği, iki katı frekansta bir $A_2$ genliği, üç katında bir $A_3$ genliği ve bunların fazları elde edilir.

Hoca katsayı hesabını bir tür konvolüsyon ya da benzerlik ölçümü gibi düşünmeyi önerdi: işaret, sinüzoidal bir işaretle çarpılıp bir periyot boyunca integrallenir. Sinüzoidal işaret ters çevrildiğinde de aynı kaldığı için ters çevirmenin bir etkisi olmaz.

Temel frekans, işarette birden fazla bileşen varsa bileşen frekanslarının en büyük ortak bölenidir (ekrandan, 00:15:00):

$$f_0=\mathrm{ebob}(f_1,f_2,f_3)$$

### 1.2 Fourier serisinin üç biçimi

Slaytta üç eşdeğer biçim ve aralarındaki dönüşümler verildi (ekrandan, 00:20:00):

- Genlik-faz biçimi ("gerçek dünya fikirlerini düşünmek için en iyisi"): $x(t)=A_0+\sum_{k=1}^{\infty}A_k\cos(k\omega_0 t+\theta_k)$
- Üstel biçim ("matematik yapmak için en iyisi", $c_k$'lar fazör gibidir): $x(t)=\sum_{k=-\infty}^{\infty}c_k e^{jk\omega_0 t}$
- Sinüs-kosinüs biçimi ("bazı özel durumlar için en iyisi"): $x(t)=a_0+\sum_{k=1}^{\infty}\left[a_k\cos(k\omega_0 t)+b_k\sin(k\omega_0 t)\right]$

Dönüşüm kuralları:

| Kaynak | Dönüşüm |
|---|---|
| üstelden genlik-faza | $A_0=c_0$, $A_k=2\lvert c_k\rvert$, $\theta_k=\angle c_k$ |
| genlik-fazdan üstele | $c_0=A_0$, $c_k=\tfrac12 A_k e^{j\theta_k}$, $c_{-k}=\tfrac12 A_k e^{-j\theta_k}$ |
| sinüs-kosinüsten üstele | $c_0=a_0$, $c_k=\tfrac12(a_k-jb_k)$, $c_{-k}=\tfrac12(a_k+jb_k)$ |
| üstelden sinüs-kosinüse | $a_0=c_0$, $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$ |
| sinüs-kosinüsten genlik-faza | $A_0=a_0$, $A_k=\sqrt{a_k^2+b_k^2}$, $\theta_k=\tan^{-1}(-b_k/a_k)$ |
| genlik-fazdan sinüs-kosinüse | $a_0=A_0$, $a_k=A_k\cos\theta_k$, $b_k=-A_k\sin\theta_k$ |

En çok bilgiyi genlik-faz biçimi verir, en kolay hesaplanan ise üstel biçimdir.

> **Hocanın vurgusu:** Bir dalga formu verildiğinde önce üstel biçimdeki $c_k$'ları hesaplayın. Ondan sonra gerçel kısmın iki katı ($a_k$) ve sanal kısmın eksi iki katı ($b_k$) alınarak sinüs-kosinüs biçimine geçmek çok kolaydır. DC bileşende $a_0$ ile $c_0$ aynıdır.

## 2. Sınav Tipi Örnek: Kare Dalganın Fourier Serisi

Hoca daha önce sınavda sorduğu bir örneği adım adım çözdü. Ekrandaki işaret kare dalgaya benzeyen periyodik bir işarettir (ekrandan, 00:15:00): $0<t<2$ aralığında $x(t)=-1$, $2<t<4$ aralığında $x(t)=4$'tür ve bu kalıp her 4 saniyede tekrar eder. Sorunun maddeleri:

- a) Temel periyot $T_0$ ve temel frekans $f_0$ nedir?
- b) DC bileşen nedir?
- c) Fourier serisi katsayıları nelerdir?
- d) Frekans spektrumunu çizin.

Hoca, sorunun özünün Fourier serisi katsayılarını bulmak olduğunu, geri kalan maddelerin bu katsayılardan kolayca çıktığını söyledi.

### 2.1 Temel periyot ve frekans

İşaret tek bir periyodik dalgadır, bu yüzden EBOB almaya gerek yoktur. İşaret $t=0$'da ve $t=4$'te aynı noktadadır, dolayısıyla $T_0=4$ s'dir. Temel frekans $f_0=1/T_0=0{,}25$ Hz, açısal frekans $\omega_0=2\pi/T_0=\pi/2$ rad/s'dir.

### 2.2 DC bileşen

DC bileşen $c_0$'dır. $c_k$ formülünde $k=0$ yazılarak bulunur; bu, bir periyottaki alanın periyoda bölünmesiyle aynıdır (ekrandan, 00:25:00):

$$c_0=\frac{1}{T_0}\int_0^{T_0}x(t)\,dt=\frac14\left(\int_0^2(-1)\,dt+\int_2^4 4\,dt\right)=\frac14\left(\left[-t\right]_0^2+\left[4t\right]_2^4\right)$$

$$c_0=\frac14\left(-2+0+16-8\right)=\frac64=\frac32$$

Alan yoluyla da aynı sonuç çıkar: ilk yarıdaki alan $2\cdot(-1)=-2$, ikinci yarıdaki alan $2\cdot4=8$, toplam $6$; $6/4=1{,}5$. Demek ki $x(t)=1{,}5+\text{kosinüsler}+\text{sinüsler}$ biçimindedir.

**Soru:** İlk integralden neden $-2$ geliyor? **Cevap:** Integrandın değeri $-1$'dir, integrali $-t$ olur; üst sınır 2 yazılınca $-2$ gelir.

### 2.3 Fourier serisi katsayıları

$k\neq0$ için katsayı formülü yazılır. $\omega_0$ yerine $2\pi/T_0$ yazılır (istenirse $2\pi f_0$ de yazılabilir):

$$c_k=\frac{1}{T_0}\int_0^{T_0}x(t)e^{-j\frac{2\pi}{T_0}kt}\,dt=\frac14\int_0^2(-1)\,e^{-j\frac{2\pi}{4}kt}dt+\frac14\int_2^4 4\,e^{-j\frac{2\pi}{4}kt}dt$$

Hoca bunun bir integral dönüşümü olduğunu vurguladı. Integralde iki değişken vardır: $k$ ve $t$. İntegral alındıktan sonra $t$ kaybolur ve sonuç yalnız $k$'ya bağlı olur. $2\pi$, $T_0$ sabittir; $x(t)$ ise her aralıkta sabit bir değer ($-1$ ya da $4$) olarak girer.

Integrandın sabit olması işi kolaylaştırır. Integrandda $t$ gibi bir çarpan olsaydı kısmi integrasyon ya da değişken dönüşümü gerekirdi. Hoca bu yüzden sınavda dalga formlarının çok zor verilmediğini, en fazla üçgen, kare ya da üstel dalga verildiğini söyledi. Üstel dalga verilmesinin nedeni de iki üstel ifadenin çarpımının üslerin toplanmasıyla kolayca hesaplanabilmesidir.

Kullanılan temel integral (ekrandan, 00:25:00):

$$\int e^{\alpha t}dt=\frac{e^{\alpha t}}{\alpha}$$

Burada $\alpha=-j\frac{\pi}{2}k$ olduğundan:

$$c_k=\frac14\left[-\frac{e^{-j\frac{\pi}{2}kt}}{-j\frac{\pi}{2}k}\Bigg|_0^2+4\,\frac{e^{-j\frac{\pi}{2}kt}}{-j\frac{\pi}{2}k}\Bigg|_2^4\right]$$

Sınırlar yerine yazılınca üslerde $e^{-j\pi k}$ ve $e^{-j2\pi k}$ ifadeleri çıkar. $\frac14$ katsayısı ile $\frac{1}{-j\frac{\pi}{2}k}$ birleştirilip pay ve payda $j$ ile çarpılınca önde $\frac{j}{2\pi k}$ kalır. Parantez içi düzenlenince:

$$c_k=\frac{j}{2\pi k}\left(1+4e^{-j2\pi k}-5e^{-j\pi k}\right)$$

Şimdi birim çember kullanılır:

- $e^{-j2\pi k}=\cos(2\pi k)-j\sin(2\pi k)$. $2\pi$'nin her katında kosinüs 1, sinüs 0'dır. Yani bu ifade her $k$ için 1'dir.
- $e^{-j\pi k}=\cos(\pi k)-j\sin(\pi k)$. Sinüs yine hep 0'dır; kosinüs $k$ tekken $-1$, çiftken $+1$'dir. Yani bu ifade $(-1)^k$'dır.

Yerine yazınca $1+4=5$ ve $-5(-1)^k$ gelir; $5$ ortak paranteze alınır (ekrandan, 00:40:00):

$$\boxed{c_k=\frac{5j\left(1-(-1)^k\right)}{2\pi k}}$$

Bu ifade daha fazla sadeleştirilemez. Artık $t$'den uzaklaşılmış, sonuç $k$'ya bağlı hale gelmiştir. $c_k$'lar, sinüzoidal (üstel) bileşenlerin önündeki katsayılardır.

### 2.4 Tek tek katsayılar

Katsayılar iki taraflıdır, bu yüzden $c_k$ bulunurken $c_{-k}$ de bulunur (ekrandan, 00:40:00):

- $k=1$: $(-1)^1=-1$, parantez $2$ olur. $c_1=\dfrac{5j\cdot2}{2\pi}=\dfrac{5j}{\pi}$. Aynı şekilde $c_{-1}=-\dfrac{5j}{\pi}$.
- $k=2$: $(-1)^2=1$, parantez $0$ olur. $c_2=c_{-2}=0$.
- $k=3$: parantez yine $2$ olur. $c_3=\dfrac{5j\cdot2}{2\pi\cdot3}=\dfrac{5j}{3\pi}$, $c_{-3}=-\dfrac{5j}{3\pi}$.

Genel olarak $k\neq0$ ve $k$ çift ($k=2n$) iken $c_k=0$'dır: $c_2$, $c_4$ ve diğer çift katsayılar sıfırdır. Tek $k$ için $c_k=\dfrac{5j}{\pi k}$'dır; yani her tek katsayı aynı değildir, $k$ ile küçülür.

Hoca bu durumu işaretin tek simetrisine bağladı: işaretin çift fonksiyon bileşeni olmadığı için kosinüslü terimlerin katsayıları sıfır çıkar.

> **Ders sonrası not:** Hoca işaretin "tek fonksiyon" olduğunu söyledi. İşaretin kendisi $3/2$'lik DC bileşen yüzünden tek değildir. DC bileşen çıkarılınca kalan $x(t)-\tfrac32$ kısmı ($t=0$ etrafında $-2{,}5$ ve $+2{,}5$ değerleri arasında gidip gelen kare dalga) tek simetrilidir. Kosinüs katsayılarının sıfır çıkması bundandır. Altyazıda çift katsayılar için "$k$'nın odd olduğu" denmiş; sıfır çıkan katsayılar çift $k$'lara aittir.

**Soru (derste soruldu):** $c_1$ mi büyük, $c_3$ mü? **Cevap:** Payları aynı olan iki kesirden paydası büyük olan küçüktür. $|c_1|=5/\pi$, $|c_3|=5/(3\pi)$'den büyüktür. Bu, slaytlardaki spektrumlarda görsel olarak görülen şeyin matematiksel doğrulamasıdır: $k$ büyüdükçe, yani frekans arttıkça genlik azalır.

### 2.5 Frekans spektrumu

Yatay eksen frekans (Hz) ya da açısal frekans (rad/s) olarak alınabilir. Temel frekans 0,25 Hz olduğundan spektrum noktaları $\pm0{,}25$, $\pm0{,}5$, $\pm0{,}75$ Hz'dir (ekrandan, 00:40:00):

| frekans (Hz) | $-0{,}75$ | $-0{,}5$ | $-0{,}25$ | $0$ | $0{,}25$ | $0{,}5$ | $0{,}75$ |
|---|---|---|---|---|---|---|---|
| $k$ | $-3$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
| $c_k$ | $-\frac{5j}{3\pi}$ | $0$ | $-\frac{5j}{\pi}$ | $\frac32$ | $\frac{5j}{\pi}$ | $0$ | $\frac{5j}{3\pi}$ |

Bu katsayılarda hem frekans, hem genlik, hem faz bilgisi vardır.

### 2.6 Sinüs-kosinüs biçimine geçiş

$c_k$ açık yazılınca $c_k=\dfrac{5j}{2\pi k}-\dfrac{5j(-1)^k}{2\pi k}$ olur. Bu ifadenin gerçel kısmı yoktur, bu yüzden:

$$a_k=2\,\mathrm{Re}\{c_k\}=0$$

$a_k$'lar kosinüslerin, yani çift bileşenlerin katsayılarıdır; işaretin (DC dışında) çift bileşeni olmadığını burada da görürüz. Sanal kısım kullanılarak:

$$b_k=-2\,\mathrm{Im}\{c_k\}=-2\cdot\frac{5\left(1-(-1)^k\right)}{2\pi k}=-\frac{5\left(1-(-1)^k\right)}{\pi k}$$

Böylece $x(t)=\frac32+\sum_{k=1}^{\infty}b_k\sin\!\left(\frac{\pi}{2}kt\right)$ olur. Hoca bunun kodunu bir önceki derste gösterdiğini hatırlattı: 1., 3. ve 5. bileşenler toplanınca, $-1$ ve $4$ seviyeleri arasında gidip gelen ilk dalga formuna çok benzeyen bir işaret elde edilir. Katsayılar ve sentez python (numpy) ile kontrol edildi: $c_0=1{,}5$, $c_1\approx1{,}5915j=5j/\pi$, $c_3\approx0{,}5305j$; 20 000 terimli toplam $t=1$'de yaklaşık $-1$, $t=3$'te yaklaşık $4$ veriyor.

## 3. Periyodik Olmayan İşaretler ve Fourier Dönüşümü

Ekrana şu kural yazıldı (ekrandan, 00:45:00): işaret periyodikse Fourier serisi (FS), değilse Fourier dönüşümü (F) kullanılır. Fourier dönüşümü, Fourier serisinin genelleştirilmiş halidir.

Fourier dönüşümünün fikri şudur: işaretin başladığı nokta $-\infty$, bittiği nokta $+\infty$ kabul edilir ve bu aralıktaki işaret tek bir periyotmuş gibi düşünülür. Bu durumda periyot sonsuz olur ve aynı işlem sonsuz periyot için yapılır.

Dönüşüm çifti (ekrandan, 00:50:00):

$$X(j\omega)=\int_{-\infty}^{\infty}x(t)e^{-j\omega t}\,dt\qquad\text{(Fourier analizi, ileri dönüşüm)}$$

$$x(t)=\frac{1}{2\pi}\int_{-\infty}^{\infty}X(j\omega)e^{j\omega t}\,d\omega\qquad\text{(Fourier sentezi, ters dönüşüm)}$$

Ters dönüşümde $\frac{1}{2\pi}$ bir normalizasyon katsayısıdır. Hoca bu integrali de işaretle sinüzoidal bir işaretin bir tür konvolüsyonu ya da korelasyonu olarak yorumladı. $e^{-j\omega t}=\cos(\omega t)-j\sin(\omega t)$ olduğundan:

$$X(j\omega)=\int_{-\infty}^{\infty}x(t)\cos(\omega t)\,dt-j\int_{-\infty}^{\infty}x(t)\sin(\omega t)\,dt$$

İçerideki $j$ yüzünden sonuç karmaşık değerlidir. $X(j\omega)$'nın genliği alınınca frekans bileşenleri, açısı alınınca faz bileşenleri elde edilir.

### 3.1 Laplace dönüşümüyle ilişki

Laplace dönüşümünde değişken $s$'dir ve çekirdek $e^{-st}$'dir. Fourier dönüşümünde ise $e^{-j\omega t}$ kullanılır. Hoca bir sonraki konuda Laplace dönüşümünün daha genelleştirilmiş bir Fourier dönüşümü olduğunun görüleceğini, çünkü Fourier dönüşümünün bazı sıkıntıları olduğunu söyledi.

### 3.2 Notasyon

Fourier serisi katsayıları $c_k$ karmaşık değerlidir ve $k$ tam sayıdır. $X(\omega)$ da karmaşık değerli bir fonksiyondur; $\omega$ ise $-\infty$ ile $+\infty$ arasında sürekli değişir. Bazı kaynaklarda $X(\omega)$, bazılarında $X(j\omega)$ yazılır; ikisi aynı şeydir. $j\omega$ yazımı karmaşıklığa vurgu yapar. Dönüşüm $\mathcal{F}\{x(t)\}=X(\omega)$ diye de yazılır; $\mathcal{F}$ Fourier operatörü, $\mathcal{F}^{-1}$ ters Fourier operatörüdür. Küçük harf zaman işaretini, büyük harf onun Fourier dönüşümünü gösterir (ekrandan, 00:55:00).

### 3.3 Sezgi: röntgen benzetmesi

Hoca Fourier dönüşümünü röntgen ya da tomografi çekmeye benzetti. Doktorun çektiği görüntüye bakmak, kişinin yüzüne bakmak gibi değildir; aynı şeye farklı bir açıdan bakmaktır. Fourier dönüşümü de işarete farklı bir açıdan bakmayı sağlar: zaman düzlemindeki bir sese frekans düzleminde, uzamsal düzlemdeki bir görüntüye de frekans karşılığında bakılır. Bu, işaretin içine bakıp hangi sinüzoidal bileşenlerin olduğunu görmek gibidir; Fourier serileri de aynı şeyi yapıyordu.

## 4. Fourier Dönüşümü Örnekleri

### 4.1 Dikdörtgen darbe

Verilen işaret genişliği $\tau$ olan dikdörtgen darbedir (ekrandan, 00:55:00):

$$p_\tau(t)=\begin{cases}1, & -\tau/2\le t\le\tau/2\\ 0, & \text{diğer}\end{cases}$$

Bu işaret periyodik değildir: $-\infty$'dan gelir, belli bir aralıkta 1 olur, sonra yine sıfırdır. İşaret aralık dışında sıfır olduğu için integralin o kısımları sıfırdır ve sınırlar $-\tau/2$ ile $\tau/2$ olur:

$$P_\tau(\omega)=\int_{-\tau/2}^{\tau/2}1\cdot e^{-j\omega t}\,dt=\frac{e^{-j\omega t}}{-j\omega}\Bigg|_{-\tau/2}^{\tau/2}=\frac{2\sin(\omega\tau/2)}{\omega}$$

Son adımda Euler formülü kullanılır. Sonuç, ilk derslerde görülen sinc fonksiyonu biçimindedir ($\sin x/x$ gibi). Payda $\sin$ $-1$ ile $1$ arasında olduğundan pay $-2$ ile $2$ arasında salınır; paydadaki $\omega$ ise genliği söndürür. Sonuçta $\omega$ ekseninde sönümlenen bir sinüzoidal dalga görülür. Bu, Fourier serisi örneğinde $c_k$'ların $k$ arttıkça küçülmesiyle aynı olgudur: frekans arttıkça genlik azalır.

$\omega=0$'da $0/0$ belirsizliği vardır. Türev alınarak (L'Hôpital kuralı), yani limit alınarak bu belirsizlik giderilir. Limit $\lim_{\omega\to0}\frac{2\sin(\omega\tau/2)}{\omega}=\tau$'dur (ara adım eklendi). Bu sonuç python ile $\tau=2$, $\omega=3$ için sayısal integralle kontrol edildi.

### 4.2 Gerçel bir dönüşümün genlik ve faz grafiği

Bulunan $P_\tau(\omega)$ gerçel değerlidir, ama Fourier dönüşümü tanım gereği karmaşık değerlidir; bu sonucun sanal kısmı yoktur. Gerçel bir sayı, sanal kısmı sıfır olan bir karmaşık sayı gibi görülerek yine genlik ve faz grafiği çizilebilir (ekrandan, 01:00:00):

- Pozitif gerçel $R$: $|R|=R$, $\angle R=0$.
- Negatif gerçel $R$: $|R|=-R$, $\angle R=\pm\pi$ (ikisi de kullanılabilir).

Bu yüzden faz grafiğinde, dönüşümün negatif olduğu bölgelerde $\pi$ kadar kaymalar görülür ve faz tek simetriye uygun çizilir. Böylece işarete üç açıdan bakılır: zamana göre işaret, frekansa göre genlik ve frekansa göre faz. Son ikisinde zaman yoktur.

### 4.3 Sağ taraflı ve sol taraflı işaretler

$u(t)$, $t\ge0$ iken 1, $t<0$ iken 0'dır. Bir işareti $u(t)$ ile çarpmak, onu yalnız $t\ge0$ için göstermek demektir; bu sağ taraflı (right-sided) işarettir. $u(-t)$ ile çarpılsaydı sol taraflı işaret elde edilirdi.

### 4.4 $e^{-at}u(t)$

İşaret (ekrandan, 01:05:00) $x(t)=e^{-at}u(t)$'dir. $u(t)$ yüzünden integralin alt sınırı 0 olur. Üstel sayıların çarpma özelliğiyle üsler birleştirilir:

$$X(j\omega)=\int_0^{\infty}e^{-at}e^{-j\omega t}\,dt=\int_0^{\infty}e^{-(a+j\omega)t}\,dt=\frac{e^{-(a+j\omega)t}}{-(a+j\omega)}\Bigg|_0^{\infty}$$

Üst sınırda $e^{-\infty}\to0$ olur. Alt sınırda $e^0=1$'dir. Eksiler birbirini götürür:

$$X(j\omega)=\frac{1}{a+j\omega}$$

Laplace tarafında $e^{\alpha t}\leftrightarrow\dfrac{1}{s-\alpha}$ idi (ekrandan, 01:05:00). $e^{-at}$ için bu $\dfrac{1}{s+a}$ olur; $s$ yerine $j\omega$ yazılınca birebir aynı sonuç çıkar. Hoca bazı durumlarda Laplace ve Fourier dönüşümlerinin bu şekilde aynı olduğunu, ayrıntısının ileride konuşulacağını söyledi.

> **Hocanın vurgusu:** Bu integralin alınabilmesi için $a>0$ olmalıdır. $a$ negatif olsaydı üst sınırda üs pozitif olur, integral sonsuza gider (ıraksar) ve dönüşüm alınamaz. Sonucun yanına "$a>0$ ise" şerhi konur.

$\omega=0$ iken değer $1/a$'dır. $\omega$ arttıkça payda büyüdüğü için genlik azalır.

> **Ders sonrası not:** Hoca $\omega=0$'daki $1/a$ değerine "temel frekansımız $1/a$ olacakmış" ve "DC bileşenimiz $1/a$ olacakmış" dedi. $1/a$ bir frekans değil, $\omega=0$'daki genliktir (DC değeri). Doğru ifade ikincisidir.

## 5. Frekans Cevabı

Dürtü cevabı $h(t)$, sistemin girişine birim dürtü (Dirac delta) uygulanınca elde edilen çıkıştır. Hoca bunun sınavda da ödevde de sorulduğunu hatırlattı. $h(t)$'nin Fourier dönüşümüne $H(\omega)$ ya da $H(j\omega)$ denir ve buna **frekans cevabı** (frequency response) adı verilir. Laplace tarafındaki transfer fonksiyonunun karşılığıdır. Zaman düzleminde dürtü cevabı neyse, frekans düzleminde frekans cevabı odur.

### 5.1 $H(j\omega)=\frac{1}{a+j\omega}$'nın genlik ve faz grafikleri

Önceki örnekteki $e^{-at}u(t)$ bir sistemin dürtü cevabı olsun (ekrandan, 01:25:00):

$$|H(j\omega)|=\left|\frac{1}{a+j\omega}\right|=\frac{1}{\sqrt{a^2+\omega^2}},\qquad \angle H(j\omega)=-\tan^{-1}\!\left(\frac{\omega}{a}\right)$$

Genlik, bileşenlerin karelerinin toplamının karekökü alınarak bulunur. Faz, devre derslerinden bilinen açı bilgisidir: $\omega/a$ oranının arktanjantının eksisi.

Genlik grafiğindeki noktalar:

| $\omega$ | $0$ | $\pm a$ | $\pm4a$ |
|---|---|---|---|
| $\lvert H\rvert$ | $\frac1a$ | $\frac{1}{a\sqrt2}$ | $\frac{1}{a\sqrt{17}}$ |

Faz grafiğindeki noktalar:

| $\omega$ | $-\infty$ yönü | $-a$ | $0$ | $a$ | $+\infty$ yönü |
|---|---|---|---|---|---|
| $\angle H$ | $\to\pi/2$ | $\pi/4$ | $0$ | $-\pi/4$ | $\to-\pi/2$ |

$\omega=a$'da $\tan^{-1}(1)=\pi/4$ olduğu için faz $-\pi/4$'tür. Hoca frekans küçükken genliğin yüksek olduğunu, frekans arttıkça azaldığını, bunun insan sesinde de böyle olduğunu söyledi. Değerler python ile kontrol edildi.

> **Ders sonrası not:** Hoca $\omega=a$ için "$a\sqrt2$", $\omega=4a$ için "$\sqrt{17}$'ye doğru" dedi; bunlar paydadaki değerlerdir. Genlik değerleri $\frac{1}{a\sqrt2}$ ve $\frac{1}{a\sqrt{17}}$'dir.

Karmaşık eşlenik notasyonu da hatırlatıldı: $a+2j$'nin eşleniği $a-2j$'dir; slaytlarda üstü çizgili ifadeler eşleniği gösterir.

### 5.2 Kare darbe ve ters dönüşüm örnekleri

Belli bir aralıkta 1, dışında 0 olan bir kare darbenin dönüşümü yine sinc biçiminde çıkar. $\omega=0$'da yine $0/0$ belirsizliği vardır ve limitle giderilir.

> **Ders sonrası not:** Hoca, darbe genişliği $T$ için $\omega=2\pi/T$ yazıldığında payın $\sin\pi$ olduğunu ve bunun 1 olduğunu ("sinüs doksan") söyledi. $\sin\pi=0$'dır; yani $\omega=2\pi/T$ dönüşümün ilk sıfır geçişidir ve sıfırlar $2\pi/T$'nin katlarında tekrar eder. Hoca büyük olasılıkla $\sin(\pi/2)=1$ ile karıştırdı.

Ters yönde, frekans düzleminde belli bir bantta 1 olan bir $X(\omega)$ verildiğinde zaman işareti ters dönüşüm formülüyle bulunur; integrand $1\cdot e^{j\omega t}$ olduğundan hesap kolaydır. Sonuç zamanda bir sinc fonksiyonudur. Yani zamanda kare darbe frekansta sinc, frekansta kare darbe zamanda sinc verir; ikisi birbirinin ikilisidir (dual).

<!-- BELİRSİZ: Ters dönüşüm örneğinin bant sınırı ve sonucu altyazıda bozuk ("13"); bu anın karesi yok. Bant $|\omega|<W$ ise sonuç $\frac{\sin(Wt)}{\pi t}$ olur. -->

### 5.3 Dirac delta ve ötelenmiş delta

$\delta(t)$ yalnız $t=0$'da sıfırdan farklıdır, bu yüzden integral yalnız o anda katkı verir (ekrandan, 01:30:00):

$$\mathcal{F}\{\delta(t)\}=\int_{-\infty}^{\infty}\delta(t)e^{-j\omega t}dt=1$$

$$\mathcal{F}\{\delta(t-t_0)\}=\int_{-\infty}^{\infty}\delta(t-t_0)e^{-j\omega t}dt=e^{-j\omega t_0}=\cos(\omega t_0)-j\sin(\omega t_0)$$

Bu, dürtünün kaydırma (öteleme) özelliğidir: zamanda $t_0$ gecikme, frekansta $e^{-j\omega t_0}$ ile çarpma demektir. $t_0=0$ yazılınca yine 1 bulunur. $A\delta(t)$'nin dönüşümü $A$'dır.

### 5.4 Frekansta ötelenmiş delta, sabit ve kosinüs

Frekans düzleminde $2\pi\delta(\omega-\omega_0)$ olan bir işaretin ters dönüşümü $e^{j\omega_0 t}$, yani karmaşık üstel (sinüzoidal) bir işarettir. Özel olarak $x(t)=1$ (sabit işaret) için dönüşüm $2\pi\delta(\omega)$'dır. Hoca sabit 1 işareti ile $\delta(t)$'nin farklı şeyler olduğunu, karıştırılmaması gerektiğini vurguladı.

Kosinüs için Euler açılımı kullanılır: $\cos(\omega_0 t)=\frac12\left(e^{j\omega_0 t}+e^{-j\omega_0 t}\right)$. Her üstel terim frekansta bir ötelenmiş deltaya karşılık gelir:

$$\cos(\omega_0 t)\leftrightarrow\pi\left[\delta(\omega-\omega_0)+\delta(\omega+\omega_0)\right]$$

Fourier serilerinde kosinüsün iki üstel bileşeni olduğu görülmüştü; burada aynı şey Fourier dönüşümüyle gösterilmiş olur. Frekans düzleminde $\pm\omega_0$'da genliği $\pi$ olan iki dürtü görülür.

## 6. Fourier Dönüşümü Tabloları ve Özellikleri

Her işaretin dönüşümünü sıfırdan integralle hesaplamak gerekmez. Laplace'ta olduğu gibi Fourier dönüşümünün de tabloları ve özellikleri vardır.

### 6.1 Tablo örnekleri

- $e^{-bt}u(t)$, $b>0$: $X(\omega)=\frac{1}{b+j\omega}$, $|X(\omega)|=\frac{1}{\sqrt{b^2+\omega^2}}$ (ekrandan, 01:35:00).
- $1\leftrightarrow2\pi\delta(\omega)$: frekans düzleminde $\omega=0$'da $2\pi$ genlikli bir dürtü.
- $\delta(t)\leftrightarrow1$, $\cos(\omega_0 t)\leftrightarrow\pi[\delta(\omega-\omega_0)+\delta(\omega+\omega_0)]$, $e^{j\omega_0 t}\leftrightarrow2\pi\delta(\omega-\omega_0)$.
- $u(t)$ için de tanımdan başlanır: $\int_0^\infty e^{-j\omega t}dt$. Hoca bunun ezberlenmesinin çok gerekmediğini söyledi.

<!-- BELİRSİZ: $u(t)$ dönüşümünün slayttaki sonucu altyazıda bozuk; bu anın karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** Standart tablolarda birim basamağın dönüşümü $u(t)\leftrightarrow\pi\delta(\omega)+\frac{1}{j\omega}$ olarak verilir. Bu, slayttaki özellik tablosundaki integral özelliğinin $x(t)=\delta(t)$ için yazılmış halidir.

$b$'nin etkisi (ekrandan, 01:35:00): $b=1$ iken spektrumun tepe değeri 1'dir ve tepe dardır; $b=10$ iken tepe değeri $0{,}1$'e iner ama spektrum çok daha geniştir. $b$ arttıkça işaret zamanda daha hızlı söner ve Fourier dönüşümünde yüksek frekanslar daha belirgin olur. Slayttaki ifadeyle kısa işaretlerin dönüşümü yüksek frekanslara daha çok yayılır. Hoca slayttaki MATLAB kodlarıyla $b$ değiştirilerek bu daralma ve genişlemenin görülebileceğini söyledi (ekrandan, 01:50:00):

```matlab
w=-100:0.2:100;
b=10;
X=1./(b+j*w);
subplot(2,1,1); plot(w,abs(X))
xlabel('Frequency \omega (rad/sec)')
ylabel('|X(\omega)| (volts)'); grid
subplot(2,1,2); plot(w,angle(X))
xlabel('Frequency \omega (rad/sec)')
ylabel('<X(\omega) (rad)'); grid
```

Slayttaki notlara göre gerçel değerli her işaret için genlik grafiği çift, faz grafiği tek simetrilidir.

### 6.2 Özellikler tablosu

Sinyallere uygulanan işlemler (öteleme, ölçekleme, tersleme, türev, integral, konvolüsyon) için Fourier dönüşümünü baştan hesaplamaya gerek yoktur. Slayttaki tablo (ekrandan, 01:40:00):

| Özellik | Zaman | Frekans |
|---|---|---|
| Doğrusallık | $ax(t)+bv(t)$ | $aX(\omega)+bV(\omega)$ |
| Zamanda öteleme | $x(t-c)$ | $e^{-j\omega c}X(\omega)$ |
| Zamanda ölçekleme | $x(at)$, $a\neq0$ | $\frac1a X(\omega/a)$ |
| Zamanda tersleme | $x(-t)$ | $X(-\omega)$; $x$ gerçelse $\overline{X(\omega)}$ |
| $t^n$ ile çarpma | $t^n x(t)$ | $j^n\frac{d^n}{d\omega^n}X(\omega)$ |
| Karmaşık üstelle çarpma | $e^{j\omega_0 t}x(t)$ | $X(\omega-\omega_0)$ |
| Sinüsle çarpma | $\sin(\omega_0 t)x(t)$ | $\frac{j}{2}[X(\omega+\omega_0)-X(\omega-\omega_0)]$ |
| Kosinüsle çarpma | $\cos(\omega_0 t)x(t)$ | $\frac12[X(\omega+\omega_0)+X(\omega-\omega_0)]$ |
| Zamanda türev | $\frac{d^n}{dt^n}x(t)$ | $(j\omega)^n X(\omega)$ |
| Zamanda integral | $\int_{-\infty}^{t}x(\lambda)d\lambda$ | $\frac{1}{j\omega}X(\omega)+\pi X(0)\delta(\omega)$ |
| Zamanda konvolüsyon | $x(t)*h(t)$ | $X(\omega)H(\omega)$ |
| Zamanda çarpma | $x(t)w(t)$ | $\frac{1}{2\pi}X(\omega)*W(\omega)$ |
| Parseval (enerji) | $\int x^2(t)dt$ | $\frac{1}{2\pi}\int\lvert X(\omega)\rvert^2 d\omega$ |
| İkilik | $X(t)$ | $2\pi x(-\omega)$ |

> **Ders sonrası not:** Slayttaki ölçekleme satırında $\frac1a$ yazıyor. Negatif $a$ da kapsanacaksa genel ifade $\frac{1}{|a|}X(\omega/a)$'dır.

Hocanın açıklamaları:

- **Doğrusallık:** Örneğin $u(t)+\delta(t)$'nin dönüşümü, ikisinin ayrı ayrı bilinen dönüşümlerinin toplamıdır. Sabit katsayılar dışarı alınır, terimler ayrışır. Nedeni integralin toplam üzerine dağılmasıdır.
- **Zamanda öteleme:** İşaret ileri ya da geri kaydırılınca frekans düzleminde $e^{-j\omega c}$ ile çarpılır.
- **Ölçekleme:** $x(2t)$ zamanda sıkıştırır, $x(t/2)$ genişletir. Zamanda sıkıştırılan işaretin dönüşümü frekansta genişler (streç edilir); zamanda daraltılan işaret frekansta yayılır.
- **Tersleme:** Yerine koyunca sonuç $X(-\omega)$ olur.
- **$t^n$ ile çarpma ve türev:** Birbirinin ikilisidir. Zamanda $t^n$ ile çarpmak frekansta türeve, zamanda türev frekansta $(j\omega)^n$ ile çarpmaya karşılık gelir. Hoca türev özelliğinin diferansiyel denklem çözümünde kullanıldığını, ama diferansiyel denklemler için daha çok Laplace kullandıklarını söyledi.
- **Karmaşık üstel, sinüs, kosinüsle çarpma:** Zamanda öteleme frekansta üstelle çarpmaydı; tersine, zamanda üstelle çarpma frekansta ötelemedir. Sinüs ve kosinüs iki üstelin toplamı olduğu için iki yöne öteleme yapılır; kosinüste $\frac12$, sinüste $\frac{j}{2}$ katsayısı ve aradaki eksi işareti gelir.
- **İntegral:** $X(\omega)$, $j\omega$'ya bölünür; ayrıca integral sabitinden kaynaklanan bir dürtü terimi eklenir.
- **Konvolüsyon:** Ayrıntısı bir sonraki bölümdedir.
- **Parseval teoremi:** İşaretin enerjisi frekans düzleminde $|X(\omega)|^2$'nin integraliyle de hesaplanabilir, yalnız $\frac{1}{2\pi}$ ile çarpılır. Frekans düzlemindeki enerji ve güç hesapları zaman düzlemindekilerin karşılığıdır.
- **İkilik (duality):** İleri ve ters dönüşüm neredeyse "aynı makinedir": $c\int f(\lambda)e^{\pm j\lambda\xi}d\lambda$. Bu yüzden zamandan frekansa her özelliğin frekanstan zamana benzer bir karşılığı vardır: öteleme ile modülasyon, $t^n$ ile çarpma ile türev, konvolüsyon ile çarpma (ekrandan, 02:00:00).

> **Hocanın vurgusu:** Fourier serisi ya da dönüşümü uygulayınca $t$ düzleminden $\omega$ (ya da $f$) düzlemine geçilir. Sonuçta $t$'ye bağlı bir şey kalmamalıdır. Sınavda cevapta $t$ görülürse işlem baştan yanlıştır ve cevap doğrudan sıfır alır.

## 7. Konvolüsyon Özelliği ve Filtreleme

### 7.1 Neden önemli?

Hoca öğrencilere ödevde yazdıkları iç içe iki döngülü konvolüsyon kodunun neden yavaş çalıştığını sordu. Cevabı şöyle verdi: bu kod $O(N^2)$ karmaşıklıktadır. 10 saniyelik ses 8000 Hz ile örneklenirse 80 000 örnek olur; dürtü cevabı da yaklaşık 4000 örnek ise çarpma sayısı çok büyür ve işlem geç biter. Hazır konvolüsyon fonksiyonları (MATLAB'deki ya da diğer dillerdeki) ise arka planda FFT (Fast Fourier Transform, hızlı Fourier dönüşümü) çalıştırır; FFT $O(N\log N)$ karmaşıklıktadır.

Yöntem şudur: $x(t)$ ve $h(t)$'nin FFT'leri hesaplanıp $X(\omega)$ ve $H(\omega)$ elde edilir, konvolüsyon integrali yerine bu ikisi çarpılır ($Y(\omega)=X(\omega)H(\omega)$), sonuca ters FFT uygulanarak $y(t)$ bulunur.

**Soru:** Çarpıp ne elde ediyoruz? **Cevap:** $y(t)$'yi. $y(t)=\mathcal{F}^{-1}\{Y(\omega)\}$'dır. Çarpma bilinen cebirsel bir çarpmadır, bu yüzden pratiktir. Fourier integralini doğrudan kodlamaya kalkınca hem $t$ hem $\omega$ üzerinde iç içe iki döngü gerekir ve bu $N^2$ karmaşıklık demektir; FFT bunu $N\log N$'de yapar.

Zamanda çarpma da frekansta konvolüsyona karşılık gelir; yani frekansta konvolüsyon yapmak yerine zamanda çarpma yapılabilir.

### 7.2 Konvolüsyon özelliği

Doğrusal ve zamanla değişmeyen (LTI) bir sisteme $x(t)$ uygulanınca çıkış, sistemin dürtü cevabı $h(t)$ ile $x(t)$'nin konvolüsyonudur. $h(t)$ de girişe $\delta(t)$ uygulanarak bulunuyordu. Zor bir giriş işaretiyle konvolüsyon integralini sürekli zamanda hesaplamak (integral sınırları, bölgeler) kolay değildir. Frekans düzlemi ise sadece çarpma yapılmasını söyler: sistemin frekans cevabını ve girişin Fourier dönüşümünü bul, ikisini çarp.

**Örnek (sinc ile alçak geçiren filtre):** Giriş bir sinc fonksiyonu, alçak geçiren filtrenin $h(t)$'si de bir sinc fonksiyonudur. Çıkış iki sincin konvolüsyonudur. Bunu zamanda ters çevirme, bölge kesiştirme gibi grafik ya da analitik yöntemlerle hesaplamak zordur. Frekans düzleminde ise girişin dönüşümü $-100$ ile $100$ arasında 1 olan, filtreninki $-200$ ile $200$ arasında 1 olan dikdörtgenlerdir. Bunlar taraf tarafa çarpılır: örneğin $\omega=150$'de $H=1$ ama $X=0$, çarpım 0'dır. Yalnız $|\omega|<100$ aralığında $1\cdot1=1$ olur. Çarpım girişin spektrumunun aynısıdır; yani çıkış girişin kendisidir.

<!-- BELİRSİZ: Girişin zaman ifadesi altyazıda "sinüs 100 pt" diye geçiyor; bu anın karesi yok. Spektrumu $|\omega|<100$ olan dikdörtgen ise zaman ifadesi $\frac{\sin(100t)}{\pi t}$ olur. -->

### 7.3 LTI sisteme kosinüs girişi

Girişe kosinüslü bir işaret uygulanırsa (ekrandan, 01:55:00):

$$Y(j\omega)=H(j\omega)X(j\omega)=H(j\omega)\left[\pi\delta(\omega-\omega_0)+\pi\delta(\omega+\omega_0)\right]=H(j\omega_0)\pi\delta(\omega-\omega_0)+H(-j\omega_0)\pi\delta(\omega+\omega_0)$$

Dürtüler yalnız $\pm\omega_0$'da sıfırdan farklı olduğu için $H$ bu noktalarda değerlendirilir. İki terim birbirinin eşleniğidir. Düzenlenince çıkışta işaretin genliği ve fazı görülür; yani elde edilen katsayılar hem frekansa göre genlik değişimini hem de faz değişimini ifade eder.

> **Ek bilgi (derste anlatılmadı):** Gerçel bir $h(t)$ için $H(-j\omega_0)=\overline{H(j\omega_0)}$ olduğundan bu ifadenin ters dönüşümü $y(t)=|H(j\omega_0)|\cos\left(\omega_0 t+\angle H(j\omega_0)\right)$'dır. Yani LTI sistem kosinüsün frekansını değiştirmez, yalnız genliğini $|H|$ ile ölçekler ve fazını $\angle H$ kadar kaydırır.

### 7.4 Filtreler

Örneğin bir ses işaretindeki gürültü giderilmek isteniyor ve gürültünün belli frekanslarda olduğu biliniyor. Alçak geçiren (low-pass) filtre belli bir frekansın altındakileri geçirip üstündekileri bastırır; yüksek geçiren (high-pass) filtre bunun tersini yapar. Filtre uygulamak, filtrenin Fourier dönüşümü ile işaretin Fourier dönüşümünü frekans düzleminde çarpmaktır. Aynı şey görüntülerden gürültü gidermek için de yapılır.

Örnek: temel frekans $\omega_0=50$ olsun ve $\pm150$ arasındaki frekanslar istenmiş olsun. $\pm175$ aralığında 1, dışında 0 olan bir filtre kurulur. İşaretin dönüşümü bu filtreyle çarpılınca dışarıdaki bileşenler yok olur, geri dönüştürünce gürültü temizlenmiş olur. Kare dalga örneğine uygulanınca, yalnız 50 ve 150'deki bileşenler (birinci ve üçüncü harmonikler; ikinci zaten sıfır) kalır; beşinci, yedinci, dokuzuncu bileşenler silinir.

Bu bir ideal filtredir: geçiş bandında tam 1, dışında tam 0'dır; bileşeni ya tamamen geçirir ya tamamen siler.

## 8. Fourier Dönüşümüyle Diferansiyel Denklem Çözümü

Türev özelliği sayesinde zaman düzlemindeki türev için ayrıca integral hesaplamaya gerek yoktur: birinci türevde $X(\omega)$ $j\omega$ ile, ikinci türevde $(j\omega)^2$ ile, $n$. türevde $(j\omega)^n$ ile çarpılır. İkilisi olarak frekans düzleminde türev almak da zamanda $t$'nin kuvvetleriyle çarpmaya karşılık gelir.

> **Hocanın vurgusu:** Bunlar önemlidir, sınavda da çıkar. Hoca derin öğrenme gibi alanların temellerinin de bu konularda olduğunu söyledi.

### 8.1 Birinci mertebeden örnek

Denklemin Fourier dönüşümü alınır: türev terimi $j\omega Y(\omega)$, $y$ terimi doğrusallıktan $2Y(\omega)$, giriş tarafı $X(\omega)$ cinsinden olur. Hoca burada $\omega$'yı ayrıca $j\omega$ olarak yazmamalarının, dönüşümden gelen $j\omega$'larla karışmasın diye olduğunu söyledi.

Frekans cevabı çıkışın girişe oranıdır, çünkü $Y(\omega)=X(\omega)H(\omega)$ idi:

$$H(\omega)=\frac{Y(\omega)}{X(\omega)}$$

$Y(\omega)$ ortak paranteze alınınca $(2+j\omega)$, $X(\omega)$ ortak paranteze alınınca $(1+j\omega)$ gelir:

$$H(\omega)=\frac{1+j\omega}{2+j\omega}$$

Basit kesirlere ayırmak için paya $2+j\omega-1$ yazılır:

$$H(\omega)=\frac{2+j\omega}{2+j\omega}-\frac{1}{2+j\omega}=1-\frac{1}{2+j\omega}$$

Tablodan $\mathcal{F}^{-1}\{1\}=\delta(t)$ ve $\mathcal{F}^{-1}\left\{\frac{1}{j\omega+2}\right\}=e^{-2t}u(t)$'dir (sağ taraflı işaret olduğu için $u(t)$ eklenir):

$$h(t)=\delta(t)-e^{-2t}u(t)$$

<!-- BELİRSİZ: Denklemin kendisi bu anın karesinde görülmedi. Altyazıdaki ortak parantezlere göre denklem büyük olasılıkla $\dot y(t)+2y(t)=\dot x(t)+x(t)$'dir. -->

### 8.2 İkinci mertebeden örnek

Kararlı doğrusal sistem (ekrandan, 02:05:00):

$$\ddot y(t)+3\dot y(t)+2y(t)=f(t)$$

Türev özelliği $\frac{d^n y}{dt^n}\leftrightarrow(j\omega)^n Y(\omega)$ uygulanınca:

$$\left[(j\omega)^2+3(j\omega)+2\right]Y(\omega)=F(\omega)$$

$$H(\omega)=\frac{Y(\omega)}{F(\omega)}=\frac{1}{-\omega^2+3j\omega+2}$$

Bundan sonra $H(\omega)$ basit kesirlere ayrılır ve ters Fourier dönüşümüyle $h(t)$ bulunur. Hoca paydanın her zaman böyle kolayca ayrılmayabileceğini, ama derste sorulan soruların genelde ayrılabilir olduğunu söyledi. Payda $(1+j\omega)(2+j\omega)$ olarak çarpanlarına ayrılır; ayrışım bir sonraki örnekte yapıldı.

### 8.3 Konvolüsyon yerine çarpma örneği

Bir sistemin girişi ve frekans cevabı veriliyor; çıkış $y(t)$ isteniyor. İşaretlerden biri $e^{-2t}u(t)$ (dönüşümü $\frac{1}{2+j\omega}$), diğeri $e^{-t}u(t)$'dir (dönüşümü $\frac{1}{1+j\omega}$). Zaman düzleminde ikisinin konvolüsyonunu hesaplamak her zaman kolay değildir. Bunun yerine dönüşümler çarpılır:

$$Y(\omega)=\frac{1}{2+j\omega}\cdot\frac{1}{1+j\omega}=\frac{1}{(2+j\omega)(1+j\omega)}$$

Bunun doğrudan ters dönüşümü zor olduğu için basit kesirlere ayrılır (önceki dönem diferansiyel denklemler dersinde görülen yöntem):

$$\frac{1}{(2+j\omega)(1+j\omega)}=\frac{A}{2+j\omega}+\frac{B}{1+j\omega}$$

Paydalar eşitlenince $A(1+j\omega)+B(2+j\omega)=1$, yani $A+Aj\omega+2B+Bj\omega=1$ olur. $j\omega$ parantezine alınınca $j\omega(A+B)+(A+2B)=1$ elde edilir. Katsayılar eşitlenir:

- $A+B=0$
- $A+2B=1$

Buradan $B=1$, $A=-1$ bulunur:

$$Y(\omega)=\frac{1}{1+j\omega}-\frac{1}{2+j\omega}\quad\Longrightarrow\quad y(t)=\left(e^{-t}-e^{-2t}\right)u(t)$$

İşaretler başlangıçta sıfır durumlu (zero state), sağ taraflı işaretler olduğu için önlerine $u(t)$ gelir. Sonuç python ile sayısal konvolüsyonla kontrol edildi ($t=1$'de yaklaşık $0{,}2325$).

<!-- BELİRSİZ: Bu örnekte hangi işaretin giriş, hangisinin dürtü cevabı olduğu altyazıdan net çıkmıyor; bu anın karesi yok. Konvolüsyon değişmeli olduğu için sonuç değişmez. -->

Hoca Fourier dönüşümünün faydalarını sıraladı: diferansiyel denklem çözümü, filtreleme (hem görüntüde hem seste) ve konvolüsyon.

## 9. Uygulamalar: Modülasyon ve Radyo Haberleşmesi

### 9.1 Modülasyon özelliği

Slaytta modülasyon özelliği "Super important!!!" diye işaretlenmişti; haberleşme ve radar gibi alanlardaki pratik sorunları anlamak için temeldir (ekrandan, 01:45:00). İki biçimi vardır:

- **Karmaşık üstel modülasyon:** Matematiği basittir, ama gerçek dünyayı doğrudan anlatmaz. $x(t)e^{j\omega_0 t}\leftrightarrow X(\omega-\omega_0)$: işareti karmaşık bir sinüzoidle çarpmak, dönüşümünü frekansta $\omega_0$ kadar kaydırır.
- **Gerçel sinüzoid modülasyonu:** Matematiği biraz daha karmaşıktır, gerçek dünyayı doğrudan anlatır.

Euler formülü ikisini bağlar, bu yüzden gerçek durumlar çoğu zaman karmaşık üstel biçimle analiz edilebilir.

Hocanın açıklaması: bir işareti bir yerden bir yere aktarmak için kanalın da o frekansı taşıyabilmesi gerekir. İnsan kulağı yaklaşık 20 kHz'e kadar duyar. Kanal (örneğin kablo) 20 kHz'lik veriyi taşıyamıyorsa ya öyle bir ortam kurulur ya da işaret ortama uygun bir frekansa dönüştürülür. Buna modülasyon denir. Örneğin kanal 2 kHz'de çalışıyorsa 20 kHz'lik işaret 2 kHz'e modüle edilir, karşı tarafta demodüle edilir. Bu sırada genlik değişmez, yalnız frekans konumu kayar. Hoca evlerdeki modemlerin de bu mantıkla çalıştığını söyledi.

Kosinüsle çarpma, Euler açılımı yüzünden bir $e^{j\omega_0 t}$, bir de $e^{-j\omega_0 t}$ ile çarpmak demektir:

$$x(t)\cos(\omega_0 t)\leftrightarrow\frac12\left[X(\omega-\omega_0)+X(\omega+\omega_0)\right]$$

Yani spektrum hem yukarı hem aşağı kaydırılır, iki kopya oluşur ve her birinin genliği yarıya iner. Sinüsle çarpmada kosinüs yerine sinüs yazılır; paydaya $2j$ gelir, aradaki işaret eksi olur ve önde $\frac{j}{2}$ çarpanı bulunur.

### 9.2 Radyo verici ve alıcısı

Slayttaki verici (ekrandan, 02:10:00) şu bloklardan oluşur:

```text
ses -> mikrofon -> yükselteç (amp) -> x(t) -> çarpıcı (multiply) -> yükselteç (amp) -> anten
                                                ^
                                                |
                                     osilatör: cos(w0 t)
```

Osilatör ve çarpıcı birlikte modülatördür. Mesaj işaretinin spektrumu $X(\omega)$ başlangıçta $\omega=0$ etrafındadır; $x(t)\cos(\omega_0 t)$'nin spektrumunda aynı biçim $+\omega_0$ ve $-\omega_0$ etrafında iki kopya olarak görülür. Verimli yayın için $f_0>10$ kHz seçilir ($\omega_0=2\pi f_0$).

Yayın frekansları (ekrandan, 02:10:00):

- AM radyo: yaklaşık 1 MHz
- FM radyo: yaklaşık 100 MHz
- Cep telefonları: yaklaşık 900 MHz, 1,8 GHz, 1,9 GHz vb.

Hoca bunun nedenini şöyle anlattı: insan kendi sesini değiştiremez, kanala göre istediği kadar bağırsa da o frekansı üretemez. Bu yüzden normal konuşmanın frekans aralığı modülasyonla kanala uygun aralığa taşınır. Hoca bunu mektubu zarfa koymaya benzetti: işaret, belli frekanstaki bir taşıyıcı işaretin "zarfına" konur. Kosinüsle çarpmak işareti iki bileşenin arasına yerleştirmek demektir.

Alıcıda (receiver) demodülasyon yapılır: gelen modüle edilmiş veri yine osilatör ve çarpıcıyla geri kaydırılır, frekans eski yerine döner ve orijinal ses duyulabilir. Modülasyon ve demodülasyon sırasında bozulmalar olabileceği için sonuç yükseltilip filtreden geçirilir, sonra hoparlöre verilir. Hoca bu filtrelemenin devre dersinde görülen RLC devrelerinin bir uygulaması olduğunu, istenmeyen frekansları bastırdığını söyledi. Telsiz hatlarına girişim yapmak da modülasyonu bozacak bir işaret işlemiyle yapılır.

Slayttaki özet (ekrandan, 02:15:00):

- Vericideki temel işlem mesaj spektrumunu yukarı kaydırmaktır. Modülatör bir osilatör ve bir çarpıcı devredir.
- Alıcıdaki temel işlem alınan spektrumu aşağı kaydırmaktır. Demodülatör de bir osilatör ve bir çarpıcı devredir.
- Fourier modülasyon teorisi "fazla spektrumdan" kurtulmak için filtre gerektiğini de gösterir. Filtreler belirli bir "sistem"dir ve dersin geri kalanının büyük kısmı sistemlerle ilgilidir.

Hoca aynı slaytta Laplace ($\int x(t)e^{-st}dt$) ile Fourier ($\int x(t)e^{-j\omega t}dt$) integrallerini yan yana yazarak Fourier dönüşümünün periyodik olmayan işaretlerde, işaret $-\infty$'dan $+\infty$'a periyodik kabul edilerek kullanıldığını ve $s$ yerine $j\omega$ yazılmış özel bir hal olduğunu hatırlattı. Laplace konusunda her işaretin Fourier dönüşümünün alınamadığı ayrıca konuşulacaktır.

## 10. Uygulama: Makine Öğrenmesinde Öznitelik Çıkarımı

Hoca son olarak Fourier dönüşümünün makine öğrenmesindeki kullanımını bir konuşma tanıma (speech recognition) örneğiyle anlattı. Üç kişinin konuştuğu düşünülür. Her kişinin sesi kaydedilir; bunlar zamana bağlı fonksiyonlardır. Örneğin 10 anahtar kelime belirlenir ("apple", "rubber", "book" gibi) ve her kişi her kelimeyi seslendirir. Böylece her kişi için 10 kayıt oluşur.

İki farklı problem çözülebilir:

- Hangi kelime söylendi? (Örneğin "rubber" mı, "book" mu?)
- Kelimeyi kim söyledi?

Zaman düzlemindeki ham veri tahmin için doğrudan kullanılamaz; konvolüsyonda bile ne kadar yavaş olduğu görülmüştü. Bu yüzden öznitelik çıkarımı (feature extraction) gerekir. En temiz yollardan biri kayıtların Fourier dönüşümünü almaktır. Artık $t$'ye değil $\omega$'ya bağlı bir şey vardır: hangi frekans bileşenlerinin olduğu, nelerin gürültü olduğu ve frekansa göre faz bilgisi görülür.

Örneğin 5 saniyelik bir seste yaklaşık 40 000 örnek vardır. Bu örneklerin özünü içeren, örneğin 100 elemanlı bir öznitelik vektörü oluşturulur: spektrumdan 100 frekans seçilir ve bu frekanslardaki genlikler vektöre yazılır. İstenirse faz için de 100 değer eklenir. Her kayda iki etiket (label) verilir: konuşan kişi ve söylenen kelime. Üç kişi ve 10 kelimeyle 30 satırlık, her satırında 100 öznitelik ve 2 etiket olan bir veri seti oluşur. Ardından KNN, yapay sinir ağları gibi algoritmalarla tahmin modelleri kurulur.

Hoca frekans uzayının zaman uzayına göre çok daha fazla bilgi içeren bir uzay olduğunu söyledi ve bu konuya bir sonraki derste devam edileceğini belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00; daha önce sınavda sorulmuş): Periyodik işaret $0<t<2$ aralığında $-1$, $2<t<4$ aralığında $4$ değerini alıyor ve 4 saniyede bir tekrar ediyor. a) $T_0$ ve $f_0$ nedir? b) DC bileşen nedir? c) Fourier serisi katsayıları nelerdir? d) Frekans spektrumunu çizin.

> **Çözüm (derste verildi):** a) $T_0=4$ s, $f_0=0{,}25$ Hz. b) $c_0=\frac14(-2+8)=\frac32$. c) $c_k=\dfrac{5j(1-(-1)^k)}{2\pi k}$; $c_{\pm1}=\pm\frac{5j}{\pi}$, $c_{\pm2}=0$, $c_{\pm3}=\pm\frac{5j}{3\pi}$; $a_k=0$, $b_k=-\frac{5(1-(-1)^k)}{\pi k}$. d) $0$'da $3/2$, $\pm0{,}25$ Hz'de $\pm5j/\pi$, $\pm0{,}75$ Hz'de $\pm5j/(3\pi)$; çift harmonikler sıfır. Ayrıntılar Bölüm 2'de.

**Soru 2** (derste sözlü, 00:37:50): Kare dalga örneğinde $c_1$ mi büyük, $c_3$ mü?

> **Çözüm (derste verildi):** Paylar aynı ($5j$), payda $\pi$'ye karşı $3\pi$'dir. Paydası büyük olan kesir küçüktür; $|c_1|=5/\pi>|c_3|=5/(3\pi)$. Frekans arttıkça genlik azalır.

**Soru 3** (ekrandan, 00:55:00): Genişliği $\tau$ olan dikdörtgen darbe $p_\tau(t)$'nin Fourier dönüşümü $P_\tau(\omega)$'yı bulun.

> **Çözüm (derste verildi):** $P_\tau(\omega)=\int_{-\tau/2}^{\tau/2}e^{-j\omega t}dt=\dfrac{2\sin(\omega\tau/2)}{\omega}$. $\omega=0$'da limitle değer $\tau$'dur (ara adım eklendi).

**Soru 4** (ekrandan, 01:05:00): $x(t)=e^{-at}u(t)$'nin Fourier dönüşümünü bulun; genlik ve faz grafiklerini çizin.

> **Çözüm (derste verildi):** $a>0$ için $X(j\omega)=\dfrac{1}{a+j\omega}$. $|X|=\dfrac{1}{\sqrt{a^2+\omega^2}}$ ($\omega=0$'da $1/a$, $\omega=\pm a$'da $1/(a\sqrt2)$), $\angle X=-\tan^{-1}(\omega/a)$ ($\omega=a$'da $-\pi/4$, $\omega=-a$'da $\pi/4$, uçlarda $\mp\pi/2$'ye yaklaşır).

**Soru 5** (ekrandan, 01:30:00): $x(t)=\delta(t-t_0)$'nin Fourier dönüşümünü bulun.

> **Çözüm (derste verildi):** $X(j\omega)=e^{-j\omega t_0}=\cos(\omega t_0)-j\sin(\omega t_0)$. $t_0=0$ için $1$.

**Soru 6** (ekrandan, 02:05:00): $\ddot y(t)+3\dot y(t)+2y(t)=f(t)$ ile verilen kararlı doğrusal sistemin frekans cevabı $H(\omega)$'yı bulun.

> **Çözüm (derste verildi):** $\left[(j\omega)^2+3j\omega+2\right]Y(\omega)=F(\omega)$, dolayısıyla $H(\omega)=\dfrac{1}{-\omega^2+3j\omega+2}$.

> **Çözüm (derste verilmedi):** Dürtü cevabı istenirse $H(\omega)=\dfrac{1}{(1+j\omega)(2+j\omega)}=\dfrac{1}{1+j\omega}-\dfrac{1}{2+j\omega}$ olduğundan $h(t)=\left(e^{-t}-e^{-2t}\right)u(t)$ bulunur. Bu ayrışım derste Bölüm 8.3'teki çarpım için yapıldı; sonuç python ile kontrol edildi.

**Soru 7** (derste sözlü, 01:52:49): Giriş spektrumu $|\omega|<100$ aralığında 1 olan bir sinc işareti, frekans cevabı $|\omega|<200$ aralığında 1 olan bir alçak geçiren filtreye uygulanıyor. Çıkış nedir?

> **Çözüm (derste verildi):** $Y(\omega)=X(\omega)H(\omega)$; yalnız $|\omega|<100$'de $1\cdot1=1$, diğer yerlerde $0$. Çarpım girişin spektrumunun aynısıdır, yani çıkış girişin kendisidir.

## Dersin Toparlaması

Ders, periyodik işaretler için Fourier serisinin bir sınav sorusu üzerinden adım adım uygulanmasıyla başladı. Kare dalganın periyodu, temel frekansı, DC bileşeni ve $c_k$ katsayıları bulundu; $c_k$'dan sinüs-kosinüs katsayılarına geçildi ve çift harmoniklerin sıfır olduğu, genliklerin $k$ ile azaldığı görüldü. Ardından periyodik olmayan işaretler için Fourier dönüşümü tanımlandı. Dikdörtgen darbe, $e^{-at}u(t)$, Dirac delta, sabit ve kosinüs işaretlerinin dönüşümleri hesaplandı; genlik ve faz grafiklerinin nasıl çizildiği gösterildi; dürtü cevabının dönüşümü olarak frekans cevabı tanımlandı.

Dersin ikinci yarısında dönüşüm tabloları ve özellikleri ele alındı. Özellikle konvolüsyonun frekansta çarpmaya dönüşmesi (ve FFT ile hızlanması), modülasyon özelliği ve türev özelliğiyle diferansiyel denklemlerin cebirsel olarak çözülmesi vurgulandı. Radyo verici-alıcı örneği, ideal filtreler ve konuşma tanımada öznitelik çıkarımı uygulama olarak gösterildi. Hoca, öznitelik çıkarımı konusuna bir sonraki derste devam edileceğini ve Laplace dönüşümüne geçildiğinde her işaretin Fourier dönüşümünün alınamadığı konusunun ayrıca ele alınacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
