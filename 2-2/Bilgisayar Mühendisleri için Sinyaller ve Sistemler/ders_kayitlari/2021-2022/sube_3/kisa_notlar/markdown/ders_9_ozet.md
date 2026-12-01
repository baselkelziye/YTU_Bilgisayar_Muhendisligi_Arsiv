# Ders 9 Çalışma Özeti

## Genel Konular

- Fourier dönüşümünün kısa tekrarı
  - Fourier dönüşümü periyodik olmayan işaretlerin frekans spektrumunu çıkarmak için kullanılır: $X(\omega)=\int_{-\infty}^{\infty}x(t)\,e^{-j\omega t}\,dt$ (ekrandan, 00:15:00).
  - Zamanda konvolüsyon, frekansta doğrudan çarpmaya karşılık gelir: $x(t)*h(t)\leftrightarrow X(\omega)H(\omega)$.
  - Bu derste görülen dönüşüm sürekli zamanlı işaretler içindir. Sürekli zamanda daha genel hali Laplace dönüşümü, ayrık zamanda karşılığı ayrık zamanlı Fourier dönüşümü (frekans değişkeni büyük $\Omega$), onun da genel hali Z dönüşümüdür.
- Diferansiyel denklemden frekans yanıtı bulma
  - Türev özelliği: $\dfrac{d^n x(t)}{dt^n}\leftrightarrow (j\omega)^n X(\omega)$ (ekrandan, 00:25:00).
  - Frekans yanıtı (transfer fonksiyonu) çıkışın girişe oranıdır: $H(\omega)=\dfrac{Y(\omega)}{X(\omega)}$. Laplace tarafında aynı kavram $H(s)$ olarak geçer.
  - Örnek 1: $y'(t)+2y(t)=x(t)+x'(t)$ için $H(\omega)=\dfrac{1+j\omega}{2+j\omega}=1-\dfrac{1}{2+j\omega}$ ve $h(t)=\delta(t)-e^{-2t}u(t)$ (ekrandan, 00:25:00).
  - Birinci mertebeden, sabit katsayılı bir diferansiyel denklemi çözmeden yalnız Fourier özellikleriyle sistem çözülebilir.
- Fourier dönüşümüyle çıkış hesabı
  - Örnek 2: $\dfrac{dy(t)}{dt}+2y(t)=x(t)$ için $H(\omega)=\dfrac{1}{2+j\omega}$, $h(t)=e^{-2t}u(t)$ (ekrandan, 00:40:00).
  - $x(t)=e^{-t}u(t)$ girişinde $Y(\omega)=\dfrac{1}{(2+j\omega)(1+j\omega)}=\dfrac{1}{1+j\omega}-\dfrac{1}{2+j\omega}$, buradan $y(t)=(e^{-t}-e^{-2t})u(t)$.
  - Yol: girişin Fourier dönüşümünü al, $H(\omega)$ ile çarp, basit kesirlere ayır, tablodan ters dönüşüm al. Konvolüsyon integralinden daha kolaydır.
- Örnekleme (sampling)
  - Amaç, sürekli zamanlı işareti bilgisayarda işlenebilecek ayrık zamanlı bir sayı dizisine çevirmektir: $x(t)\rightarrow$ A/D $\rightarrow x[n]\rightarrow$ bilgisayar $\rightarrow y[n]\rightarrow$ D/A $\rightarrow y(t)$ (ekrandan, 00:50:00).
  - Düzgün (uniform) örneklemede $t$ yerine $nT_s$ ya da $n/f_s$ yazılır: $x[n]=x(nT_s)$. Örneğin $T_s=125\ \mu s$ ise $f_s=8$ kHz.
  - Mikrofonla kaydedilen ses zaten örneklenmiş ve nicemlenmiş (quantization) bir ayrık işarettir; `plot` ile sürekli gibi görünür, `stem` ile ayrık hali görülür.
- Normalize (sayısal) frekans
  - $\hat\omega=\omega T_s=2\pi\dfrac{f}{f_s}$; birimi radyandır (radyan/saniye değil).
  - Kosinüs $2\pi$ periyotlu olduğundan $\cos(\hat\omega n)=\cos((\hat\omega+2\pi k)n)$. Bu yüzden farklı sürekli frekanslar örneklendikten sonra aynı $\hat\omega$'yı verebilir.
- Örtüşme (aliasing) ve katlanma (folding)
  - $x_1(t)=\cos(400\pi t)$, $f_s=1000$ Hz için $x_1[n]=\cos(0.4\pi n)$; $x_2(t)=\cos(2400\pi t)$ aynı hızla örneklenince $\cos(2.4\pi n)=\cos(0.4\pi n)$ olur, iki bileşen ayırt edilemez (ekrandan, 01:05:00).
  - 100 Hz kosinüs $f_s=125$ Hz ile örneklenince $\hat\omega=\pm1.6\pi$ bulunur; $2\pi$ kaydırmayla $\mp0.4\pi$'ye katlanır (ekrandan, 01:25:00).
  - 100 Hz kosinüs 80 Hz ile örneklenince $\hat\omega=\pm2.5\pi$ olur, $\pm0.5\pi$ ve $\pm1.5\pi$ gibi fazladan bileşenler görünür.
  - Örnekleme teoremi (Shannon/Nyquist): $f_s\ge 2f_{\max}$. En yüksek frekansı bulmak için işaretin Fourier dönüşümüne bakılır.
- Dijital ses depolama hesabı
  - CD: saniyede 44 100 örnek, 16 bit (2 bayt) örnek, stereo (2 kanal). Bir dakika için $2\times\frac{16}{8}\times60\times44100=10\,584\,000$ bayt (ekrandan, 01:00:00).
- MATLAB/Octave ile frekans analizi
  - Sürekli Fourier integrali bilgisayarda ayrık Fourier dönüşümü (DFT) olarak hesaplanır; doğrudan hesap iç içe iki döngüdür, karmaşıklığı $O(N^2)$'dir. FFT bunu $O(N\log N)$'e indirir.
  - `fft` çıktısı $0$–$f_s$ aralığında verilir; spektrumu sıfır merkezli görmek için `fftshift` kullanılır.
  - Octave örneği: iki kosinüslü işaretin genlik ve faz spektrumu çizdirildi; 15 Hz ve 30 Hz bileşenleri tepe olarak görüldü (ekrandan, 01:35:00).
- Yankı sistemi örneği
  - Dürtü yanıtı $h[n]=\delta[n]+0.4\,\delta[n-400]+0.4\,\delta[n-800]$ olan sistem, kaydedilen sese iki gecikmeli yankı ekler. Doğru yöntem $x[n]$'i bu $h[n]$ ile konvolüsyona sokmaktır.
- Vektörel işlem ve performans
  - MATLAB vektör/matris tabanlıdır; döngü yerine vektörel işlem kullanmak programı çok hızlandırır (ekrandan, 01:50:00).
- Temel frekans sorusu
  - $T_0=2\pi$ ise $f_0=\dfrac{1}{2\pi}$ Hz, $\omega_0=2\pi f_0=1$ rad/s; $T_0=5$ s ise $f_0=0.2$ Hz, $\omega_0=\dfrac{2\pi}{5}$ rad/s (ekrandan, 01:55:00).
  - Birden fazla bileşenli işarette temel frekans, bileşen frekanslarının en büyük ortak böleniyle (EBOB/GCD) bulunur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Formüller ezberlenmemeli
  - Ezberlenecek tek şey $y(t)\leftrightarrow Y(\omega)$, $x(t)\leftrightarrow X(\omega)$ eşleşmesidir; türev özelliği mantığıyla uygulanır.
- Konvolüsyon yerine frekansta çarpma
  - $H(\omega)$ biliniyorsa konvolüsyon integrali yerine $X(\omega)H(\omega)$ çarpımının ters dönüşümünü almak her zaman daha kolaydır.
- $u(t)$ unutulmamalı
  - $\dfrac{1}{a+j\omega}$'nın ters dönüşümü $e^{-at}u(t)$'dir; $u(t)$ olmadan cevap eksiktir. Bu yüzden $t=-300$ anında çıkış sıfırdır.
- Örneklenince işaret $n$'ye bağlı olur
  - Örneklemeden sonra elde edilen işaret mutlaka $x[n]$ biçimindedir; köşeli parantezle yazılır.
- "Sürekli" kelimesi matematikteki süreklilik değildir
  - Süreksizlik noktası olan bir işaret de işaret olarak sürekli zamanlı (analog) sayılır.
- Sınavda gelebilecek soru tipi
  - Birkaç sinüzoidal bileşenli bir $x(t)$ verilir, belirli bir $f_s$ ile örneklenmiş hali istenir ve örtüşme oluşup oluşmadığı gerekçesiyle açıklanır.
- Temelden öğrenmenin önemi
  - Bellek ve hız kullanımını en iyi C öğretir; MATLAB/Python gibi dillerde döngülerden olabildiğince kaçınıp vektörel işlem yapılmalıdır.

## Kısa Tekrar Notları

- $\dfrac{d^n x}{dt^n}\leftrightarrow (j\omega)^nX(\omega)$; $H(\omega)=Y(\omega)/X(\omega)$.
- $e^{-at}u(t)\leftrightarrow\dfrac{1}{a+j\omega}$ ($a>0$); $\delta(t)\leftrightarrow1$.
- $y'+2y=x+x'$: $h(t)=\delta(t)-e^{-2t}u(t)$.
- $y'+2y=x$, $x=e^{-t}u(t)$: $y(t)=(e^{-t}-e^{-2t})u(t)$.
- $x[n]=x(nT_s)=x(n/f_s)$; $\hat\omega=2\pi f/f_s$ (radyan).
- $\cos(\hat\omega n)=\cos((\hat\omega+2\pi k)n)$: örtüşmenin kaynağı.
- Nyquist: $f_s\ge2f_{\max}$.
- CD sesi: 1 dakika stereo 16 bit $\approx10.58$ milyon bayt.
- DFT doğrudan $O(N^2)$, FFT $O(N\log N)$; spektrumu ortalamak için `fftshift`.
- Döngü yerine vektörel işlem: aynı iş onlarca kat hızlı.

## Detaylı Açıklamalar

- Diferansiyel denklemle tanımlı bir DZD sistemde her iki tarafın Fourier dönüşümü alınırsa türevler $j\omega$ çarpanına dönüşür ve denklem cebirsel hale gelir. $y'(t)+2y(t)=x(t)+x'(t)$ için $(j\omega)Y(\omega)+2Y(\omega)=X(\omega)+(j\omega)X(\omega)$ yazılır. Parantezler alınıp oranlanınca $H(\omega)=\dfrac{1+j\omega}{2+j\omega}$ bulunur. Pay paydaya bölünerek $1-\dfrac{1}{2+j\omega}$ yazılır. Fourier dönüşümü doğrusal olduğu için ters dönüşüm terim terim alınır: $1$'in tersi $\delta(t)$, $\dfrac{1}{2+j\omega}$'nın tersi $e^{-2t}u(t)$'dir. Böylece $h(t)=\delta(t)-e^{-2t}u(t)$ olur (ekrandan, 00:25:00).
- İkinci örnekte $y'+2y=x$ için $H(\omega)=\dfrac{1}{2+j\omega}$, $h(t)=e^{-2t}u(t)$'dir. Giriş $e^{-t}u(t)$ olunca $X(\omega)=\dfrac{1}{1+j\omega}$ olur. Çarpım basit kesirlere ayrılır: $\dfrac{A}{2+j\omega}+\dfrac{B}{1+j\omega}$, payda eşitlenince $1=j\omega(A+B)+(A+2B)$. Buradan $A+B=0$, $A+2B=1$, yani $B=1$, $A=-1$. Sonuç $y(t)=(e^{-t}-e^{-2t})u(t)$'dir (ekrandan, 00:40:00). Bu bilindiğinde örneğin $y(100)=(e^{-100}-e^{-200})u(100)$ doğrudan hesaplanır; negatif zamanlarda $u(t)$ yüzünden çıkış sıfırdır.
- Örneklemede $t$ yerine $nT_s$ yazılır ve ortaya çıkan $\hat\omega=2\pi f/f_s$ normalize frekanstır. $\cos(2\pi\cdot100\,t)$ işareti $T_s=0.0005$ s ($f_s=2$ kHz) ile örneklenince $\cos(0.1\pi n)$, $T_s=0.002$ s ($f_s=500$ Hz) ile örneklenince $\cos(0.4\pi n)$ elde edilir (ekrandan, 00:55:00). Sağlıklı geri elde etmenin iki anlamı vardır: noktalar ara değerlemeyle (interpolasyon) birleştirildiğinde özgün dalga bulunmalı ve birden fazla bileşen varsa bunlar birbirine karışmamalıdır.
- Örtüşme, $2\pi$'nin katları eklendiğinde bir bileşenin başka bir bileşenle aynı $\hat\omega$'ya düşmesidir. Kosinüsün Fourier dönüşümü $\pm\hat\omega$'da iki dürtüdür ve bu dürtüler $2\pi$ aralıklarla tekrar eder. $f_s$ küçük seçilirse bu kopyalar temel aralığa ($-\pi$ ile $\pi$ arası) yanlış yerde düşer; geri çatma (reconstruction) sırasında alçak geçiren filtre bu yanlış bileşenleri de geçirir ve özgün olmayan bir işaret elde edilir.
- CD örneğinde bayt sayısı kanal sayısı, örnek başına bayt, saniye ve örnekleme hızının çarpımıdır: $2\times2\times60\times44100=10\,584\,000$ bayt. Mega burada milyon anlamındadır; 1024 ile bölünerek kilobayt ve megabayt da bulunabilir.
- Fourier integrali bilgisayarda sonsuz yerine $N$ örnekle ve iki iç içe toplamla hesaplanır, bu da ayrık konvolüsyon gibi $O(N^2)$ iş demektir. FFT matematiksel bir düzenlemeyle bunu $O(N\log N)$'e indirir. Octave örneğinde $t=0:1/100:10-1/100$ zaman vektörü, iki kosinüslü $x$, `y = fft(x)`, `m = abs(y)`, küçük değerleri sıfırlayan `y(m<1e-6) = 0`, faz için `unwrap(angle(y))` ve frekans vektörü `f = (0:length(y)-1)*100/length(y)` kullanıldı (ekrandan, 01:35:00).
- Yankı örneğinde sistemin dürtü yanıtı 0, 400 ve 800. örneklerde sıfırdan farklı bir dizidir. Ses bu diziyle konvolüsyona sokulunca sesin kendisine 400 ve 800 örnek gecikmeli iki zayıflatılmış kopyası eklenir. $x[n]$'in 400. ve 800. örneklerini toplamaya çalışmak konvolüsyon değildir ve yanlıştır.
- MATLAB'de bir matrisin her elemanına 100 eklemek için iç içe döngü yaklaşık 19.6 saniye, döngü sırası değiştirilince yaklaşık 3.5 saniye, vektörel `A=A+100` ise yaklaşık 0.45 saniye sürmüştür (ekrandan, 01:50:00). Vektörel işlemlerde elemanlar birbirinden bağımsız olduğu için paralel işlenebilir.
- Ders sonrası notlar
  - Hoca $\cos(2\pi\cdot100\,t)$'nin $T_s=0.0005$ ile örneklenmiş halini "$\cos(n\pi)$" dedi; doğrusu $2\pi\cdot100\cdot0.0005=0.1\pi$ olduğundan $\cos(0.1\pi n)$'dir.
  - Hoca $\cos(200\pi t)+\cos(400\pi t)$ için "en az 200 Hz ile örneklersek örtüşme olmaz" dedi; bileşenler 100 Hz ve 200 Hz olduğundan en az $2\times200=400$ Hz gerekir.
  - Hoca CD hesabını ikinci kez yaparken $60\times2\times44100=5\,292\,000$ bayt buldu; burada örnek başına 2 bayt ($16/8$) çarpanı unutulmuştur, doğrusu $10\,584\,000$ bayttır (slayttaki değer).
  - Hoca FFT karmaşıklığını "log n log n" diye söyledi; doğrusu $O(N\log N)$'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
