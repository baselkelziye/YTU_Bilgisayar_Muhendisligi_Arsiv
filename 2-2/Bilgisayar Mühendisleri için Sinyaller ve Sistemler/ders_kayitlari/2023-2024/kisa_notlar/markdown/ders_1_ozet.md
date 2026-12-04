# Ders 1 Çalışma Özeti

## Genel Konular

- Python ile sinyal üretme ve çizme (Spyder/Anaconda)
  - Gerekli kütüphaneler: dizi işlemleri için `numpy` (`np` takma adıyla), çizim için `matplotlib.pyplot` (`plt`), sinyal işleme ve bilimsel hesaplama için `scipy`; makine öğrenmesi gibi işler için `pandas` (`pip install pandas` ile kurulur).
  - Zaman ekseni `np.linspace(baslangic, bitis, nokta_sayisi)` ile oluşturulur; sinyal bu zaman dizisine bağlı ikinci bir dizidir.
  - Sürekli görünüm `plt.plot`, ayrık görünüm `plt.stem` ile elde edilir. Eksen etiketi, başlık, eksen sınırları (`xlabel`, `ylabel`, `title`, `xlim`) eklenir.
  - Karmaşık üstel sinyal: `np.exp(2j*np.pi*50*t)`; gerçel ve sanal kısımlar `subplot(2,1,1)` ve `subplot(2,1,2)` ile alt alta çizilir. Başlıkta `$...$` ile LaTeX yazılabilir.
- Önceki dersin tekrarı
  - Sinyal dönüşümleri: genlikte ölçekleme; zamanda ölçekleme, öteleme (shift) ve ters çevirme (reverse).
  - Analog işaret sürekli zaman ve sürekli genlik, sayısal işaret ayrık zaman ve ayrık genlik değerlerine sahiptir.
  - Euler bağıntısı: $e^{j\phi} = \cos\phi + j\sin\phi$; özel hâli $e^{j\pi} = -1$.
  - Gerçel üstel sinyaller: katsayı pozitifse büyüyen, negatifse sönen sinyal.
- Temel sinyaller
  - Birim basamak $u(t)$ ve $u[n]$; ötelenmiş basamaklar ($u[n-5]$, $u[n+5]$) ve parçalı fonksiyonların basamakla yazılması.
  - Birim dikdörtgen, birim rampa $r(t)$, birim üçgen; Doppler benzeri karmaşık sinyaller ve darbe (pulse) katarları.
  - Birim dürtü (Dirac delta) $\delta(t)$, $\delta[n]$: tanımı, örnekleme (eleme) özelliği, ölçekleme, integral sınırları, fiziksel yorumu.
  - Ayrık bir sinyalin ötelenmiş dürtülerin toplamı olarak yazılması.
- Sistemler ve sistem özellikleri
  - Sistem: giriş sinyalini çıkış sinyaline dönüştüren yapı; blok diyagramlarla gösterim.
  - Temel sistemler: ölçekleyici (yükselteç), türev alan, integral alan, öteleyen, toplayan, fark alan, çarpan sistemler; ayrık zamanlı sistem örneği (banka hesabı).
  - Bağlantılar: ardışıl (cascade), paralel, geri beslemeli (feedback) sistemler.
  - Özellikler: doğrusallık, belleklilik, nedensellik, zamanla değişmezlik, kararlılık (BIBO), terslenebilirlik.
  - Diferansiyel denklemle tanımlı sistemler (RLC devresi) ve fark denklemiyle tanımlı ayrık zamanlı sistemler.

## Hocanın Özellikle Vurguladığı Kısımlar

- **Zaman eksenini mutlaka verin.**
  - `plt.plot(xt)` yazılırsa zaman ekseni 0'dan başlayıp örnek sayısına kadar birer birer artar; yanlış grafik çıkar. Doğrusu `plt.plot(t, xt)`.
- **Dönüşüm sırası:** Ölçekleme ve ötelemeler istenen sırada yapılabilir, ama her adım bir öncekinin sonucuna uygulanır, orijinal sinyale değil. En pratik yol önce ötelemeyi yapmaktır.
- **Birim basamak ve birim dürtü çok önemlidir.** Sonraki iki üç bölüm (konvolüsyon vb.) bu sinyallerle yapılan işlemlere dayanır; şimdiden iyi öğrenilmelidir.
- **Dürtünün integrali:** Sonuç yalnız dürtünün yeri integral aralığının içindeyse sıfırdan farklıdır.
- **$y = 2x + 3$ doğrusal (lineer) sistem değildir.** Bu bir doğru denklemidir ama afin fonksiyondur; sabit terim çarpımsallığı ve toplamsallığı bozar.
- **Katsayı ile giriş sinyalini karıştırmayın.** $y(t) = x(t)\cos(2\pi f t)$ ya da $y(t) = t\,x(t)$ içindeki $\cos(2\pi f t)$ ve $t$ giriş değil, zamana bağlı bir katsayıdır. Doğrusallık ve nedensellik yalnız girişe ($x$) bakılarak incelenir.
- **Bellek ile nedenselliği karıştırmayın.** Belleksiz: çıkış yalnız şimdiki girişe bağlı. Nedensel: çıkış yalnız şimdiki ve geçmiş girişlere bağlı.

## Kısa Tekrar Notları

- $u(t) = 1$ ($t \ge 0$), $0$ ($t < 0$). Ayrık zamanda aynı tanım $u[n]$ ile yazılır.
- $u[n-5]$: basamak 5 birim sağa ötelenir; $u[n+5]$: 5 birim sola ötelenir.
- $10u[n+5] + 10u[n-5]$: $n=-5$ ile $n=4$ arasında 10, $n \ge 5$ için 20, $n < -5$ için 0. <!-- BELİRSİZ: bu örneğin slaytı karelerde görünmüyor; ifade altyazıdaki anlatımdan kuruldu. -->

- Parçalı sinyal: $x(t) = e^{-t}$ ($t \ge 0$), $0$ ($t<0$) $\Rightarrow x(t) = u(t)e^{-t}$.
- Tek atımlık kare dalga: $x(t) = u(t) - u(t-1)$; $t=1$ anında $x(1) = 1 - 1 = 0$.
- Birim rampa: $r(t) = t$ ($t \ge 0$), $0$ ($t<0$); $r(t) = \int_{-\infty}^{t} u(\tau)\,d\tau$.
- Eleme özelliği: $\int_{-\infty}^{\infty} f(t)\,\delta(t - t_0)\,dt = f(t_0)$; $\phi(t)\delta(t) = \phi(0)\delta(t)$.
- $\int_a^b \delta(t)\,dt = 1$ eğer $a < 0 < b$; aralık 0'ı içermiyorsa 0.
- $x[n] = \sum_k x[k]\,\delta[n-k]$.
- Doğrusallık = çarpımsallık (ölçeklenebilirlik) + toplamsallık: $F(ax) = aF(x)$, $F(x_1 + x_2) = F(x_1) + F(x_2)$. Birinin sağlanmaması yeterli.
- Doğrusal: $y = 2x$, $y = x\cos(2\pi f t)$, $y = t\,x(t)$. Doğrusal değil: $y = 2x+3$, $y = x^2$.
- Zamanla değişmezlik: $x(t-t_0)$ girişi $y(t-t_0)$ çıkışını vermeli. $y[n] = n\,x[n]$ zamanla değişir.
- BIBO: $|x(t)| \le M_x < \infty \Rightarrow |y(t)| \le M_y < \infty$.
- Ters sistem: $y(t) = 4x(t)$ için $w(t) = \tfrac{1}{4}y(t)$. Her sistemin tersi yoktur.
- Sürekli zaman: integral, diferansiyel denklem; ayrık zaman: toplam, fark denklemi.

## Detaylı Açıklamalar

- **Python ile çizim.** Hoca Spyder'da `t = np.linspace(-0.02, 0.05, 30)` ile 30 noktalı bir zaman dizisi, `xt = 200*np.sin(2*np.pi*50*t)` ile genliği 200, frekansı 50 Hz olan bir sinüs oluşturdu (ekrandan, 00:15:00). `plt.plot(t, xt)` sinyali sürekli görünümde, `plt.stem(t, xt)` ayrık görünümde çizer; ikisi üst üste çizilebilir (ekrandan, 00:20:00). Satır sonundaki noktalı virgül konsolda çıktının yazılmasını engeller. Ardından nokta sayısı 100'e çıkarılıp `xt = np.exp(2j*np.pi*50*t)` karmaşık üstel sinyali tanımlandı. `2*j` yazınca `j` tanımsız hatası alınır; Python'da sanal birim `2j` biçiminde sayıya bitişik yazılır (ekrandan, 00:25:00). Gerçel kısım ($\cos 100\pi t$) üstte, sanal kısım ($\sin 100\pi t$) altta çizildi; aralarındaki 90 derecelik faz farkı $t=0$'da $\cos 0 = 1$, $\sin 0 = 0$ olmasından görülür (ekrandan, 00:30:00). Alt grafiklerin üst üste binmesi `plt.subplots_adjust(...)` ile düzeltildi.
- **Birim basamak ve kullanımı.** Basamak fonksiyonu parçalı tanımlı bir sinyalin bir kısmını seçip kalanını sıfırlamak için kullanılır. $e^{-t}$'yi $u(t)$ ile çarpmak $t<0$ kısmını sıfırlar (ekrandan, 00:45:00). Kırılma noktası 5 olsaydı $u(t-5)$ kullanılırdı. Slayttaki MATLAB kodu $n=-10{:}10$ aralığında sıfırlarla başlayan bir dizi kurar, $n \ge 0$ olan elemanları 1 yapar ve `stem` ile çizer (ekrandan, 00:40:00).
- **Birim dürtü.** $\delta(t)$, $t=0$ çevresinde çok dar, çok yüksek ve integrali 1 olan sinyallerin limitidir. Ayrık zamanda $\delta[n]$, $n=0$'da 1, diğer yerlerde 0'dır. Grafikte dolu okla gösterilir; $t + 1 + \delta(t)$ çiziminde $t+1$ doğrusunun üstünde $t=0$'da bir ok vardır (ekrandan, 00:55:00). Bir fonksiyonla çarpılıp integrali alındığında fonksiyonun dürtü anındaki değerini "örnekler"; bu yüzden hoca buna örnekleme operatörü (sampling operator) dedi (ekrandan, 01:00:00). Fiziksel yorumu: çok kısa süre etkiyen ve etkisi integraline bağlı olan sinyaller (çekiç darbesi, topa sopayla vurma, devreye anlık enerji verip kesme).
- **Doğrusallık örnekleri.** $y = 2x+3$ için $\alpha y_1 = 2\alpha x_1 + 3\alpha$, ama $\alpha x_1$ girişinin çıkışı $2\alpha x_1 + 3$'tür; eşit değildir. Toplamsallıkta da sol tarafta bir tane 3, sağ tarafta $3+3=6$ çıkar. $y = x^2$ için $\alpha x^2 \ne \alpha^2 x^2$. $y = t\,x(t)$ ve $y = x(t)\cos(2\pi f t)$ her iki özelliği de sağlar (ekrandan, 01:50:00 ve 01:55:00).
- **Bellek, nedensellik, zamanla değişmezlik.** $y(t) = x(t)$ belleksizdir; $y(t) = x(t-1)$ ve $y[n] = x[n+1]$ belleklidir. Kapasitör, indüktör ve yay gibi enerji depolayan elemanlar bellekli sistem örnekleridir (ekrandan, 02:00:00). Gerçek fiziksel sistemler nedenseldir; gelecekteki girişe bağlı bir sistem fiziksel olarak gerçeklenemez ama matematiksel olarak tanımlanabilir. $y[n] = n\,x[n]$ için gecikmeli girişin çıkışı $n\,x[n-n_0]$, ötelenmiş çıkış ise $(n-n_0)\,x[n-n_0]$'dır; eşit olmadığı için sistem zamanla değişir.
- **Ayrık zamanlı geri beslemeli örnek.** Toplayıcı çıkışı $e[n] = x[n] - a\,y[n]$, gecikme bloğu çıkışı $y[n] = e[n-1]$; dolayısıyla $y[n] = x[n-1] - a\,y[n-1]$ (ekrandan, 02:20:00). Bu sistem geçmiş değerlere ihtiyaç duyduğu için belleklidir, gelecekteki değer kullanmadığı için nedenseldir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
