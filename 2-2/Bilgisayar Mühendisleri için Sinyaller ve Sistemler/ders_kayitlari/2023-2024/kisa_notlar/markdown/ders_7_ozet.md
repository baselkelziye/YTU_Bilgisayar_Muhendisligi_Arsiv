# Ders 7 Çalışma Özeti

## Genel Konular

- Asıl ders yaklaşık 00:02'de başlar. 01:06 ile 01:18 arası teneffüstür. Ders çevrim içi (Zoom) yapılmıştır; slaytlar ve ders kitabının PDF'i ekrandan gösterilir.
- Laplace dönüşümünün tekrarı ve yakınsaklık bölgesi (ROC)
  - Fourier dönüşümü, Dirichlet şartları sağlanmadığında (işaret mutlak integrallenebilir değilse, sınırlı aralıkta sonsuz sayıda maksimum/minimum ya da süreksizlik varsa) çalışmaz. Laplace dönüşümü bunun genelleştirilmiş hâlidir: $X(s)=\int_{-\infty}^{\infty}x(t)e^{-st}\,dt$, $s=\sigma+j\omega$.
  - $s$'nin gerçel kısmı sıfırsa ($s=j\omega$) Laplace dönüşümü Fourier dönüşümüne eşit olur.
  - Örnek: $x(t)=e^{-bt}u(t)$ için $X(s)=\int_0^{\infty}e^{-(s+b)t}dt=\dfrac{-1}{s+b}\left[\lim_{t\to\infty}e^{-(s+b)t}-1\right]$ (ekrandan, 00:05:00). Limit ancak $\mathrm{Re}(s+b)>0$, yani $\sigma>-b$ iken sıfıra gider. Sonuç $X(s)=\dfrac{1}{s+b}$, ROC: $\sigma>-b$.
  - $b>0$ ise ROC $j\omega$ eksenini içerir; hem Fourier hem Laplace dönüşümü vardır. $b<0$ ise ROC $j\omega$ eksenini içermez; yalnız Laplace dönüşümü vardır.
  - Aynı cebirsel ifade iki farklı işarete karşılık gelebilir (ekrandan, 00:10:00):
    - $e^{-\alpha t}u(t)\leftrightarrow \dfrac{1}{s+\alpha}$, $\sigma>-\alpha$ (sağ taraflı işaret).
    - $-e^{-\alpha t}u(-t)\leftrightarrow \dfrac{1}{s+\alpha}$, $\sigma<-\alpha$ (sol taraflı işaret).
    - Bu yüzden ters dönüşümde ROC bilgisi mutlaka gerekir. Laplace tablolarında dönüşümün yanında ROC da verilir.
  - Tablodan hatırlatılanlar: $\delta(t)\leftrightarrow 1$, $u(t)\leftrightarrow 1/s$, $t^n u(t)\leftrightarrow \dfrac{n!}{s^{n+1}}$ (örneğin $t\leftrightarrow 1/s^2$).
- Laplace ile konvolüsyon
  - $y(t)=x(t)*h(t)\ \Rightarrow\ Y(s)=X(s)H(s)$.
  - Örnek: $x(t)=u(t)$, $h(t)=e^{-4t}u(t)$ için $Y(s)=\dfrac{1}{s}\cdot\dfrac{1}{s+4}=\dfrac{1/4}{s}-\dfrac{1/4}{s+4}$, $y(t)=\tfrac14\left(1-e^{-4t}\right)u(t)$.
- Birden çok terimde ROC: kesişim
  - $x(t)=e^{-t}u(t)+e^{2t}u(-t)$: $e^{-t}u(t)\leftrightarrow\dfrac{1}{s+1}$, $\sigma>-1$; $e^{2t}u(-t)\leftrightarrow-\dfrac{1}{s-2}$, $\sigma<2$. Toplamın ROC'u kesişimdir: $-1<\sigma<2$ (ekrandan, 00:15:00).
  - Ters dönüşümde kural: ROC bir kutbun sağındaysa o kutbun terimi sağ taraflıdır ($u(t)$), solundaysa sol taraflıdır ($-\ldots u(-t)$, önüne eksi gelir).
- Transfer fonksiyonu
  - Frekans cevabı $H(\omega)=Y(\omega)/X(\omega)$ idi. Laplace tarafında $H(s)=Y(s)/X(s)$'ye transfer fonksiyonu denir.
  - Bir elektrik devresinde çıkışın girişe $s$ düzlemindeki oranıdır.
  - MATLAB'de `sys = tf(num, den)` komutuyla oluşturulur; `num` ve `den`, $s$'nin azalan kuvvetlerine göre pay ve payda katsayılarıdır (ekrandan, 00:20:00). Bu araçlar sıfırları, kutupları, kararlılığı ve ters dönüşümü verebilir.
- İki taraflı Laplace dönüşümünün özellikleri (Fourier'e benzer)
  - Doğrusallık; zamanda öteleme $x(t-t_0)\leftrightarrow e^{-st_0}X(s)$; $s$'de öteleme $e^{s_0t}x(t)\leftrightarrow X(s-s_0)$.
  - Türev $\dot x(t)\leftrightarrow sX(s)$, integral $\int_{-\infty}^{t}x(\lambda)d\lambda\leftrightarrow \tfrac1s X(s)$; türev $s$ ile çarpma, integral $s$'ye bölmedir (ekrandan, 00:25:00).
  - Zamanda ölçekleme, $t^n$ ile çarpma ($(-1)^n$ ile çarpılmış $n$. türev), sinüsle çarpma (frekansta öteleme), konvolüsyon.
- Kısmi kesirlerle ters Laplace dönüşümü
  - Ters dönüşüm integrali karmaşık sınırlar içerdiği için pratikte kısmi kesirlere ayırma ve tablo kullanılır.
  - Ayrık (katsız) gerçel kökler: $Y(s)=\sum_i \dfrac{K_i}{s-p_i}\Rightarrow y(t)=\sum_i K_ie^{p_it}$ (ROC'a göre $u(t)$ ya da $-u(-t)$).
  - Kalıntı (residue) bulma: $K_i=\left[(s-p_i)Y(s)\right]_{s=p_i}$. Örneğin $\dfrac{3s-1}{(s+1)(s+2)}=\dfrac{-4}{s+1}+\dfrac{7}{s+2}$.
  - Doğrudan terim (direct term): $Y(s)=\dfrac{2}{s+3}+\dfrac{4}{s+5}+2$ ifadesindeki sabit $2$ (ekrandan, 00:30:00). Ortak paydada pay ikinci dereceden olur, ters dönüşümde $2\delta(t)$ verir.
  - Örnek: $H(s)=\dfrac{10s}{(s+4)(s+9)}$, $\sigma>-4$: $K_1=-8$, $K_2=18$, $h(t)=\left(-8e^{-4t}+18e^{-9t}\right)u(t)$ (ekrandan, 00:35:00).
  - Katlı kök: $H(s)=\dfrac{10s}{(s+4)^2(s+9)}=\dfrac{K_{12}}{(s+4)^2}+\dfrac{K_{11}}{s+4}+\dfrac{K_2}{s+9}$, $\sigma>-4$. $K_{12}=-8$, $K_{11}=18/5$, $K_2=-18/5$; $h(t)=\left(-8te^{-4t}+\tfrac{18}{5}e^{-4t}-\tfrac{18}{5}e^{-9t}\right)u(t)$ (ekrandan, 00:40:00).
  - Karmaşık kökler: paydada tam kareye tamamlanır ve $s$'de öteleme kullanılır (ekrandan, 00:45:00):
    - $\dfrac{s+1}{s^2+2s+17}=\dfrac{s+1}{(s+1)^2+4^2}\to e^{-t}\cos(4t)$.
    - $\dfrac{s-3}{s^2-6s+34}=\dfrac{s-3}{(s-3)^2+5^2}\to e^{3t}\cos(5t)$.
    - $\dfrac{2}{s^2-6s+13}=\dfrac{2}{(s-3)^2+2^2}\to e^{3t}\sin(2t)$.
- Diferansiyel denklemlerin Laplace ile çözümü
  - Adımlar: iki tarafın Laplace dönüşümü alınır, özellikler uygulanır, $Y(s)$ için cebirsel denklem çözülür, ters dönüşüm alınır (ekrandan, 00:50:00).
  - Genel birinci dereceden denklem $\dfrac{dy}{dt}+ay(t)=bx(t)$: $H(s)=\dfrac{b}{s+a}$, $h(t)=be^{-at}u(t)$.
  - Tek taraflı dönüşümde başlangıç koşulları girer: $\mathcal{L}\{\dot y\}=sY(s)-y(0^-)$, $\mathcal{L}\{\ddot y\}=s^2Y(s)-sy(0^-)-\dot y(0^-)$.
  - RC devresi $\dfrac{dy}{dt}+\dfrac{1}{RC}y=\dfrac{1}{RC}x$, $y(0^-)=V_{IC}$, $x(t)=u(t)$: $y(t)=V_{IC}e^{-t/RC}u(t)+\left(1-e^{-t/RC}\right)u(t)$; ilk terim sıfır giriş cevabı, ikinci terim sıfır durum cevabıdır. $RC=0{,}5$ s, $V_{IC}=5$ V grafiği: toplam cevap 5 V'tan başlayıp yaklaşık 2 s içinde 1 V'a oturur (ekrandan, 00:55:00).
  - İkinci dereceden $\ddot y+a_1\dot y+a_0y=b_1\dot x+b_0x$ için $H(s)=\dfrac{b_1s+b_0}{s^2+a_1s+a_0}$ doğrudan yazılabilir (ekrandan, 01:00:00).
- Sıfırlar, kutuplar ve sıfır-kutup diyagramı
  - Payı sıfır yapan değerler sıfır (zero, "o"), paydayı sıfır yapan değerler kutup (pole, "x") olarak $s$ düzleminde gösterilir.
  - $Y(s)$ toplam biçiminde verildiyse sıfırlar görünmez; önce tek bir kesir hâline getirilmelidir.
  - Örnek: $H(s)=\dfrac{2s^2+12s+20}{s^3+6s^2+10s+8}=\dfrac{2(s+3-j)(s+3+j)}{(s+4)(s+1-j)(s+1+j)}$; sıfırlar $-3\pm j$, kutuplar $-4$ ve $-1\pm j$. Gerçel katsayılı polinomlarda karmaşık kökler eşlenik çiftler hâlinde gelir (ekrandan, 01:05:00).
- Nedensellik ve kararlılık (ders kitabından)
  - Sağ taraflı (nedensel) işarette ROC en sağdaki kutbun sağındadır: $\mathrm{Re}(s)>\sigma_{max}$. Sol taraflıda en soldaki kutbun solunda, iki taraflıda iki kutup arasında bir şerittir.
  - LTI sistem BIBO kararlıysa ROC $j\omega$ eksenini içerir. Nedensel ve kararlı sistemde bütün kutuplar sol yarı düzlemdedir.
  - Örnek: $x(t)=e^{-2t}u(t)+e^{-3t}u(t)$: $X(s)=\dfrac{2s+5}{(s+2)(s+3)}$, sıfır $-5/2$, kutuplar $-2$, $-3$, ROC $\sigma>-2$; ROC $j\omega$ eksenini içerir.
  - Örnek: $H(s)=\dfrac{2s}{s+3}=2-\dfrac{6}{s+3}$, $h(t)=2\delta(t)-6e^{-3t}u(t)$; $x(t)=e^{-t}u(t)$ için $Y(s)=-\dfrac{1}{s+1}+\dfrac{3}{s+3}$, $y(t)=\left(-e^{-t}+3e^{-3t}\right)u(t)$ (ekrandan, 01:30:00).
- Ayrık zamanlı Fourier dönüşümü (DTFT), kısa giriş
  - $X(\Omega)=\sum_{n=-\infty}^{\infty}x[n]e^{-j\Omega n}$. İşaret ayrık olduğu hâlde frekans düzlemindeki görüntü süreklidir ve $2\pi$ ile periyodiktir.
  - İki örnekli bir işaret için $X(\Omega)=x[0]+x[1]e^{-j\Omega}$ (ekrandan, 01:35:00).
  - Laplace'ın sürekli zamandaki Fourier'i genelleştirmesi gibi, Z dönüşümü de DTFT'yi genelleştirir.
- Z dönüşümü
  - $X(z)=\sum_n x[n]z^{-n}$; zaman, frekans ($e^{j\hat\omega}$) ve $z$ olmak üzere üç düzlem vardır. Sonuç polinomdur; polinomlarla çalışmak kolaydır.
  - $x[n]=\{2,4,6,4,2\}$ ($n=0..4$) için $X(z)=2+4z^{-1}+6z^{-2}+4z^{-3}+2z^{-4}$ (ekrandan, 01:45:00).
  - $x[n]=(0{,}8)^nu[n]$: geometrik seri, $X(z)=\dfrac{1}{1-0{,}8z^{-1}}=\dfrac{z}{z-0{,}8}$.
  - $\delta[n]\leftrightarrow 1$, $\delta[n-k]\leftrightarrow z^{-k}$: bir birim gecikme $z^{-1}$ ile çarpmadır.
  - FIR filtre $y[n]=6x[n]-5x[n-1]+x[n-2]$: $\{b_k\}=\{6,-5,1\}$, $H(z)=6-5z^{-1}+z^{-2}$ (ekrandan, 01:50:00). Bu, yankı (eko) üreten bir fark denklemine benzer.
  - Konvolüsyon $z$ düzleminde polinom çarpımıdır: $y[n]=x[n]*h[n]\Rightarrow Y(z)=X(z)H(z)$.
  - Seri bağlı sistemler: $H_1(z)=1-z^{-1}$, $H_2(z)=1+z^{-1}$, $H(z)=1-z^{-2}$, yani $y[n]=x[n]-x[n-2]$ (ekrandan, 01:55:00).
  - $H(z)$'nin sıfırında değeri $0$, kutbunda sonsuzdur (ekrandan, 02:00:00). $z$ düzleminde kararlılık birim çembere göre incelenir (ayrıntısı bu dersin konusu değildir).
- Örnekleme ve örtüşme (aliasing)
  - Düzgün örnekleme: $t=nT_s=n/f_s$, $x[n]=x(nT_s)$ (ekrandan, 02:05:00). Örtüşme olmaması için $f_s>2f_{max}$.
  - $\cos(1000\pi t)$, $f_s=500$ Hz ile örneklenirse $\cos(2\pi n)=1$ olur: işaret $1,1,1,\ldots$ dizisine döner.
  - Dijital frekans $\hat\omega=\omega T_s=2\pi f/f_s$. 100 Hz kosinüs 1 kHz'de örneklenirse spektrum çizgileri $\pm0{,}2\pi$'dedir (ekrandan, 02:15:00).
  - Kosinüs $2\pi$'nin katları eklenince değişmediği için $\cos(0{,}4\pi n)=\cos(2{,}4\pi n)$. $\cos(400\pi t)$ ve $\cos(2400\pi t)$ 1000 Hz'de örneklenince aynı diziyi verir; bu örtüşmedir. $f_{max}=1200$ Hz olduğundan $f_s=2400$ Hz alınırsa diziler $\cos(\pi n/6)$ ve $\cos(\pi n)$ olur, örtüşme olmaz.
  - CD kalitesi: saniyede 44 100 örnek, 16 bit, iki kanal; bir dakikalık kayıt $60\cdot44100\cdot4$ bayttır.

## Hocanın Özellikle Vurguladığı Kısımlar

- ROC bilgisi olmadan ters Laplace dönüşümü tek değildir
  - $1/(s+5)$ hem $e^{-5t}u(t)$ hem $-e^{-5t}u(-t)$ olabilir. Hoca en çok hatanın ROC'un dikkate alınmamasında yapıldığını söyler.
- Katlı kökte $t$ çarpanı
  - Paydada $(s+4)^2$ gibi bir terim varsa ters dönüşüme mutlaka $t$ çarpanı gelir: $\dfrac{1}{(s+a)^2}\to te^{-at}u(t)$.
- Sıfırları bulmadan önce tek kesre çevirme
  - Toplam biçimindeki $Y(s)$'de pay ve paydanın kökleri görünmez; payda eşitlenip polinom/polinom biçimine getirilmelidir. Hoca bunun sık yapılan bir hata olduğunu vurgular.
- Final tipi soru kalıbı
  - Diferansiyel denklem ya da bir eşitlik verilip $H(s)$'yi bulma, $h(t)$'ye geçme, sıfır-kutup diyagramını çizme ve sistemin kararlılığını diyagram üzerinden yorumlama gibi birkaç maddeli sorular.
- Örneklemede iki kat kuralı
  - $f_s$, en yüksek frekansın iki katından büyük seçilirse farklı bileşenler örnekleme sonrası çakışmaz.

## Kısa Tekrar Notları

- $X(s)=\int x(t)e^{-st}dt$, $s=\sigma+j\omega$; $\sigma=0$ iken Fourier dönüşümü.
- $e^{-\alpha t}u(t)\leftrightarrow\frac{1}{s+\alpha}$, $\sigma>-\alpha$; $-e^{-\alpha t}u(-t)\leftrightarrow\frac{1}{s+\alpha}$, $\sigma<-\alpha$.
- Birden çok terimde ROC kesişimdir. ROC kutbun sağındaysa $u(t)$, solundaysa $-u(-t)$.
- $Y(s)=X(s)H(s)$; $H(s)=Y(s)/X(s)$ transfer fonksiyonudur.
- Kısmi kesir: $K_i=[(s-p_i)Y(s)]_{s=p_i}$; katlı kökte $t e^{-at}$ terimi gelir; karmaşık kökte tam kareye tamamla ($e^{-at}\cos$, $e^{-at}\sin$).
- Tek taraflı dönüşüm: $\dot y\to sY-y(0^-)$, $\ddot y\to s^2Y-sy(0^-)-\dot y(0^-)$.
- Sıfır: payın kökü (o); kutup: paydanın kökü (x). Nedensel ve kararlı: bütün kutuplar sol yarı düzlemde.
- DTFT: $X(\Omega)=\sum x[n]e^{-j\Omega n}$; Z: $X(z)=\sum x[n]z^{-n}$; $\delta[n-k]\to z^{-k}$.
- Z düzleminde konvolüsyon polinom çarpımıdır; seri bağlı sistemlerin $H(z)$'leri çarpılır.
- $\hat\omega=2\pi f/f_s$; $f_s>2f_{max}$; $\cos(\hat\omega n)=\cos((\hat\omega+2\pi l)n)$ örtüşmenin kaynağıdır.

## Detaylı Açıklamalar

- **ROC neden gerekli?** $e^{-bt}u(t)$'nin Laplace integralinin üst sınırında $e^{-(s+b)t}$ terimi kalır. $\mathrm{Re}(s+b)<0$ ise üs pozitif sonsuza gider ve integral yakınsamaz; $\mathrm{Re}(s+b)>0$ ise terim sıfıra gider. Böylece dönüşüm yalnız $\sigma>-b$ bölgesinde tanımlıdır. Sol taraflı $-e^{-bt}u(-t)$ işaretinde aynı cebirsel ifade bu kez $\sigma<-b$ bölgesinde geçerlidir. Bu yüzden $1/(s+b)$ ifadesinden işareti geri bulmak için ROC'a bakılır. Birden çok terimli işarette her terimin ROC'u ayrı bulunur ve kesişim alınır; hoca bunu çok dereceli eşitsizliklerde kurulan işaret tablosuna benzetir. Örneğin $-1<\sigma<2$ şeridi verilen $\dfrac{1}{s+1}-\dfrac{1}{s-2}$ ifadesinde, $\sigma$ $-1$'in sağında olduğu için ilk terim $e^{-t}u(t)$, $2$'nin solunda olduğu için ikinci terim $e^{2t}u(-t)$ olur. <!-- BELİRSİZ: 00:18'deki ikinci örnek (4/(s+3) ve s−6 paydalı, 10 katsayılı terim) karede görülmedi; altyazıya göre üç ayrı ROC durumu için sağ/sol taraflı ters dönüşüm tartışılıyor. -->
- **Kısmi kesirler.** Paydası farklı birinci dereceden çarpanlara ayrılan ifadede her katsayı, ilgili çarpanı sıfırlayan $s$ değeri yerine konarak bulunur. $\dfrac{10s}{(s+4)(s+9)}$ için $s=-4$ verilince $K_1=\dfrac{-40}{5}=-8$, $s=-9$ verilince $K_2=\dfrac{-90}{-5}=18$ çıkar. ROC $\sigma>-4$ hem $-4$ hem $-9$ kutbunun sağında olduğundan iki terim de sağ taraflıdır. Katlı kökte $(s+4)^2$ için iki terim yazılır: $\dfrac{K_{12}}{(s+4)^2}$ ve $\dfrac{K_{11}}{s+4}$. $\dfrac{1}{s^2}\leftrightarrow t$ ve $s$'de öteleme özelliği birlikte kullanılınca $\dfrac{1}{(s+4)^2}\leftrightarrow te^{-4t}u(t)$ olur. Hoca, uzun kısmi kesir işlemleri yerine bazı durumlarda polinom bölmesinin de kullanılabileceğini gösterir; payın derecesi paydanınkine eşitse bölmeden bir sabit (ters dönüşümde $\delta(t)$) çıkar. <!-- BELİRSİZ: 00:40:57'deki polinom bölmesi örneğinin H(s)'si karede görülmedi; altyazıda 10δ(t), e^{-4t} için −32 ve e^{-9t} için 162 katsayıları okunuyor, işaretler doğrulanamadı. -->
- **Karmaşık kökler.** Payda gerçel çarpanlara ayrılmıyorsa $s^2+2as+c=(s+a)^2+(c-a^2)$ biçiminde tam kareye tamamlanır. $\dfrac{s}{s^2+\omega_0^2}\leftrightarrow\cos(\omega_0t)$ ve $\dfrac{\omega_0}{s^2+\omega_0^2}\leftrightarrow\sin(\omega_0t)$ çiftleri, $s$ yerine $s+a$ yazılınca $e^{-at}$ ile çarpılmış kosinüs ve sinüse dönüşür. Payda $s+a$ varsa kosinüs, sabit varsa sinüs çıkar; sabit $\omega_0$'a eşit değilse dışarı çarpan olarak alınır. Hoca, payda $s^2$ gibi daha yüksek dereceli terim varsa başka yöntemlerin gerektiğini söyler. <!-- BELİRSİZ: 00:45:25'teki G(s) örneği karede görülmedi; altyazıya göre bir terimi 3/2 katsayılı üstel, diğer terimleri s^2−4s+5=(s−2)^2+1 paydalı olup e^{2t}cos t ve (5/2)e^{2t}sin t biçiminde terimler veriyor. -->
- **RC devresi.** Kondansatörün $t=0$ anındaki gerilimi başlangıç koşuludur. Tek taraflı Laplace dönüşümüyle $sY(s)-y(0^-)+\tfrac{1}{RC}Y(s)=\tfrac{1}{RC}X(s)$ yazılır; birim basamak giriş için $X(s)=1/s$ konunca $Y(s)=\dfrac{y(0^-)}{s+1/RC}+\dfrac{1/RC}{s(s+1/RC)}$ bulunur. İkinci terim kısmi kesirle $\dfrac1s-\dfrac{1}{s+1/RC}$ olur. Sonuç, başlangıç gerilimiyle sönen bir terim ile 1'e yükselen bir terimin toplamıdır. Fiziksel bir devre $t=0$'da çalışmaya başladığı için sonuçlar $u(t)$ ile yazılır.
- **Sıfır-kutup diyagramı ve kararlılık.** Paydayı sıfır yapan değerde $H(s)$ sonsuza, payı sıfır yapan değerde sıfıra gider. Kutupların konumu ROC hakkında bilgi verir: nedensel bir sistemde ROC en büyük gerçel kısımlı kutbun sağındadır. ROC $j\omega$ eksenini içeriyorsa sistem BIBO kararlıdır ve Fourier dönüşümü vardır. Ders kitabındaki örnekte $e^{-2t}u(t)+e^{-3t}u(t)$ işaretinin kutupları $-2$ ve $-3$, sıfırı $-5/2$'dir; ROC $\sigma>-2$ olduğundan $j\omega$ eksenini içerir.
- **Z dönüşümü ve konvolüsyon.** Ayrık konvolüsyon tablo yöntemiyle yapılabilir; örneğin $\{1,2,3\}*\{1,1\}=\{1,3,5,3\}$. Z düzleminde aynı işlem polinom çarpımıdır: $(1+2z^{-1}+3z^{-2})(1+z^{-1})=1+3z^{-1}+5z^{-2}+3z^{-3}$. Her $z^{-k}$ terimi $k$ birim gecikmiş bir dürtüye karşılık geldiği için çarpım sonucu doğrudan $y[n]$'yi verir. Seri bağlı sistemlerde her blokta $x$ yerine $\delta$ yazılarak $H_i(z)$ bulunur ve bunlar çarpılır.
- **Örtüşme.** Örnekleme $t$ yerine $n/f_s$ yazmaktır; $\cos(2\pi f t)$ dizisi $\cos(2\pi (f/f_s) n)$ olur. Açıya $2\pi$'nin katı eklemek kosinüsü değiştirmediği için, dijital frekansları $2\pi$'nin katı kadar farklı olan iki bileşen örnekleme sonrası ayırt edilemez. Hoca günlük örnek olarak telefon kamerasıyla ekran çekildiğinde görülen çizgileri, uçak pervanesinin ters dönüyormuş gibi görünmesini ve fotoğraflardaki dokuların bozulmasını verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
