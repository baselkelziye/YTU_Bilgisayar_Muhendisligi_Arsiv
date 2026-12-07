# Ders 1 Çalışma Özeti

## Genel Konular

- Temel işaretlerin hatırlatılması
  - Birim basamak $u(t)$, $u[n]$: $t,n \ge 0$ için 1, $t,n<0$ için 0. Parçalı tanımlı bir işareti tek bir ifadeyle yazmaya yarar (ekrandan, 00:10:00).
  - Birim dürtü $\delta(t)$, $\delta[n]$: yalnız sıfır anında sıfırdan farklıdır. İdeal dürtü, aslında küçük bir $\varepsilon$ genişliğindeki darbenin limitidir.
  - Bir sisteme farklı anlarda ötelenmiş dürtüler uygulanarak sistemin davranışı ("röntgeni") çıkarılabilir. Bu davranış ayrık zamanda $h[n]$, sürekli zamanda $h(t)$ ile gösterilir.
- Sistem kavramı ve blok diyagramları
  - Sistem, bir giriş işaretini bir çıkış işaretine dönüştüren (eşleyen) yapıdır. Bu derste tek girişli, tek çıkışlı ve tek bağımsız değişkenli ($t$ ya da $n$) sistemler incelenir.
  - Gösterim: $y = S_x$ ya da blok diyagramı. Oklar işaretleri, kutular sistemleri gösterir.
  - Blok diyagramlarıyla grafiksel programlama: MATLAB Simulink ve LabVIEW. Amaç kod yazmak değil, simülasyondur (örnek: PID denetleyicili bir kontrol sistemi).
- Temel sistemler
  - Ölçekleme: $y(t)=a\,x(t)$. $|a|>1$ kuvvetlendirici (amplifier), $|a|<1$ sönümlendirici (attenuator), $a<0$ tersleyici.
  - Türev alıcı: $y(t)=x'(t)$. Zaman içindeki değişimi (ör. hatanın artıp azalmasını) gösterir.
  - İntegral alıcı: $y(t)=\int_a^t x(\tau)\,d\tau$ ($a$ çoğunlukla $0$ ya da $-\infty$). Şu ana kadar birikmiş toplamı verir (ekrandan, 00:20:00).
  - Zamanda öteleme: gecikme ya da öngörü sistemi.
  - Konvolüsyon sistemi: $y(t)=\int x(t-\tau)\,h(\tau)\,d\tau$ (ekrandan, 00:25:00).
  - Çok girişli sistemler: toplama, fark ve eleman eleman çarpma.
  - Ayrık zamanlı sistem örneği: aylık faizle banka hesabındaki para.
- Sistemlerin bağlanması
  - Seri (kaskat) bağlantı: bileşke fonksiyon gibi, $y=F(G(x))$.
  - Paralel bağlantı: çıkışlar toplanır.
  - Geri besleme: $y=F(x-Gy)$ (ekrandan, 00:30:00). Kontrol sistemlerinin temelidir.
- Doğrusallık
  - Homojenlik (ölçeklenebilirlik): $F(ax)=aF(x)$.
  - Süperpozisyon (toplamsallık): $F(x+\tilde{x})=F(x)+F(\tilde{x})$.
  - İki şartın ikisi de sağlanmalıdır (VE bağlacı). Tek adımda da sınanabilir: $x=a x_1+b x_2 \Rightarrow y=a y_1+b y_2$.
  - Doğrusal örnekler: ölçekleme, türev, integral, kayan ortalama, zamanda öteleme, konvolüsyon, modülatör, örnekleyici. Doğrusal olmayanlar: işaret dedektörü, çarpıcı (bazen), karşılaştırıcı, nicemleyici, uyarlamalı filtre (ekrandan, 00:50:00).
- Bellek ve nedensellik
  - Belleksiz sistem: çıkış yalnız o anki girişe bağlıdır (ideal kuvvetlendirici, ideal dişli ya da kaldıraç).
  - Bellekli sistem: çıkış girişin geçmiş ya da gelecek değerlerine bağlıdır (kondansatör, bobin, yay, hareketli kütle).
  - Nedensel sistem: çıkış girişin yalnız geçmiş ya da o anki değerlerine bağlıdır. Gerçek fiziksel sistemler nedenseldir (ekrandan, 01:15:00).
- Zamanla değişmezlik
  - Girişi $t_0$ kadar geciktirmek çıkışı da $t_0$ kadar geciktiriyorsa sistem zamanla değişmezdir.
  - Örnek: $y[n]=n\,x[n]$ zamanla değişen bir sistemdir (ekrandan, 01:30:00).
- Kararlılık (BIBO)
  - Sınırlı giriş için çıkış da sınırlıysa sistem kararlıdır.
  - $y(t)=e^{x(t)}$ kararlı, $y(t)=t\,x(t)$ kararsız.
- Tersinirlik
  - Sistemin tersi kaskat bağlanınca birim (identity) sistem elde edilir. Örnek: $y=4x$ ise $x=\tfrac14 y$.
  - Örnek: mod 26 aritmetiğinde 2'nin tersi yoktur. Bu yüzden şifreleme yöntemleri tersinir seçilmelidir.
- Diferansiyel ve fark denklemleriyle tanımlanan sistemler
  - Doğrusal sabit katsayılı adi diferansiyel denklem (LCCODE) ve başlangıç koşulları (ekrandan, 01:40:00).
  - Örnekler: integral alıcı, türev alıcı, geri beslemeli sistem, RLC devresi (ikinci mertebe), araba süspansiyonu (mekanik sistem).
  - Ayrık zamandaki karşılığı fark denklemidir. Türevin ayrık karşılığı $f[n+1]-f[n]$ farkıdır. Örnek: Fibonacci, $y[n]=y[n-1]+y[n-2]$.
- Dürtü yanıtı ve konvolüsyon
  - Zamanla değişmez sistemde ötelenmiş dürtünün yanıtı, ötelenmiş dürtü yanıtıdır: $h_\tau(t)=h(t-\tau)$ (ekrandan, 01:55:00).
  - Herhangi bir giriş ötelenmiş dürtülerin ağırlıklı integralidir: $x(t)=\int_{-\infty}^{\infty}x(\tau)\delta(t-\tau)\,d\tau$. Doğrusallık ve zamanla değişmezlikten $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$ çıkar (ekrandan, 02:00:00).
  - Nedensel sistem ve nedensel girişte integralin sınırları $0$ ile $t$ arasına daralır.
  - Konvolüsyonun özellikleri: değişme, birleşme, dağılma, türev ve integral özellikleri.
  - Frekans düzleminde konvolüsyon çarpmaya dönüşür (Fourier ve Laplace dönüşümleri, ekrandan, 02:05:00).
  - Basamak yanıtı $s(t)$, birim basamağa verilen yanıttır. $h(t)$ basamak yanıtının türevinden elde edilir (ekrandan, 02:10:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Doğrusallık için iki şartın ikisi de sağlanmalıdır.
  - $y=2x+3$ biçimi bir doğru denklemidir, ama sistem olarak doğrusal değil, afin bir sistemdir. Sabit terim homojenliği de süperpozisyonu da bozar.
  - Doğrusallık sınanırken $x(t)$ değiştirilir, $t$ değiştirilmez. $t\,x(t)$ ya da $\cos(2\pi f t)\,x(t)$ içindeki $t$ giriş değil, zamandır. Bu yüzden bu iki sistem doğrusaldır.
- Zamanla değişmezlik sınanırken gecikme yalnız girişe uygulanır. Sistemin kendisindeki $n$ ya da $t$ değiştirilmez.
- Belleklilik çıkışın girişe nasıl bağlı olduğuyla ilgilidir.
- Gelecekteki girişe bağlı bir sistem matematiksel olarak yazılabilir, ama gerçeklenemez.
  - Geçmiş değerler bellekte saklanabilir (ör. yankı). Gelecekteki değer henüz gelmemiştir.
- Dürtü yanıtı bilinmeden LTI sistemin çıkışı bulunamaz. Çıkış konvolüsyonla bulunur, giriş ile dürtü yanıtının çarpımıyla değil.
- Konvolüsyon yalnız doğrusal ve zamanla değişmez (LTI) sistemler için kullanılabilir.

## Kısa Tekrar Notları

- Doğrusal: $F(ax_1+bx_2)=aF(x_1)+bF(x_2)$.
  - $2x(t)$, $t\,x(t)$ ve $x(t)\cos(2\pi f t)$ doğrusaldır.
  - $x(t)+3$ ve $x^2(t)$ doğrusal değildir.
- Zamanla değişmezlik testi: $x(t-t_0)$ girişinin çıkışı $y(t-t_0)$'a eşit mi? $y[n]=n\,x[n]$ için eşit değildir, sistem zamanla değişir.
- Belleksiz: yalnız $x(t)$. Bellekli: $x(t-1)$, $x(t+1)$ gibi terimler. Nedensel: gelecek değer yok.
- Örnekler (ekrandan, 01:25:00):
  - $y(t)=2x(t)+5x(t-3)-x(t+2)$ nedensel değildir.
  - $y[n]=3x[n]-x[n-7]$, $y(t)=6x(t)$ ve $y(t)=2x(t-4)\cos(t+5)$ nedenseldir.
- BIBO: $|x|\le M<\infty \Rightarrow |y|<\infty$ ise kararlı.
- Seri bağlantı bileşke fonksiyondur, paralel bağlantı toplamdır, geri beslemede $y=F(x-Gy)$.
- Fark denklemi diferansiyel denklemin ayrık karşılığıdır (difference ile differential farklıdır).
- $y(t)=x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$. Frekans düzleminde $Y=HX$.

## Detaylı Açıklamalar

- **Doğrusallık örnekleri.** $y(t)=2x(t)$ için girişe $a x(t)$ verilince çıkış $2a\,x(t)$ olur. Bu, $a\cdot y(t)=2a\,x(t)$ ile aynıdır. $x_1+x_2$ verilince $2(x_1+x_2)=2x_1+2x_2$ elde edilir, yani sistem doğrusaldır (ekrandan, 00:40:00). $y(t)=x(t)+3$ için $\alpha x$ girişinin çıkışı $\alpha x+3$ olur, ama $\alpha y=\alpha x+3\alpha$'dır. Toplamda da $x_1+x_2+3 \ne x_1+x_2+6$ çıkar. Sistem iki şartı da sağlamaz. Tek adımlı testte ($y=2x+3$) $2\alpha x_1+2\beta x_2+3$ ile $2\alpha x_1+2\beta x_2+6$ karşılaştırılır. $y(t)=t\,x(t)$ için $t\,\alpha x_1=\alpha\,t\,x_1$ ve $t(x_1+x_2)=t x_1+t x_2$ olur, yani sistem doğrusaldır (ekrandan, 01:10:00). Modülatör $y=x(t)\cos(2\pi f t)$ da doğrusaldır. Kosinüs $-1$ ile $1$ arasında değer alır ve girişi ölçekleyen bir katsayı gibi davranır (ekrandan, 00:55:00). Kare alan sistem $y=x^2(t)$ doğrusal değildir. Bu örnek ödev olarak bırakıldı.
- **Zamanla değişmezlik örneği.** $y[n]=n\,x[n]$ için $x_2[n]=x_1[n-n_0]$ girişi $y_2[n]=n\,x_1[n-n_0]$ çıkışını verir. Çıkışı geciktirince $y_1[n-n_0]=(n-n_0)\,x_1[n-n_0]$ olur. İkisi eşit değildir, sistem zamanla değişir. Sezgisel olarak sistem her örneği zamanla büyüyen bir katsayıyla çarpar. Örneğin birim basamak girişi bir rampaya dönüşür (ekrandan, 01:30:00).
- **Kararlılık.** $|x(t)|\le M$ ise $e^{x(t)}\le e^M$ olur, çıkış sınırlıdır. $t\,x(t)$ sisteminde ise $t$ büyüdükçe sınırlı bir giriş sonsuza götürülebilir.
- **Kontrol örneği.** Hız sabitleyicide (cruise control) istenen hız $x$, ölçülen hız $y$, hata $e=x-y$'dir. Hata bir $k$ kazancıyla gaz pedalına uygulanır: $y=H(k(x-y))$. $k$ çok büyükse sistem kararsızlaşabilir (ekrandan, 01:35:00). Sistem nedensel ve bellekli bir sistemdir.
- **Geri beslemede türev ve integral.** Hatanın türevi, bir önceki andan bu yana hatanın nasıl değiştiğini gösterir. Hatanın integrali ise geçmişteki bütün hataların birikimini hesaba katar. İkisi birlikte kullanılınca sistem daha iyi "öğrenir". Öğrenen bir sistemde hata–zaman grafiği önce dalgalanır, sonra azalır ve bir değere oturur.
- **Diferansiyel ve fark denklemleri.** LCCODE: $a_n y^{(n)}(t)+\dots+a_1y'(t)+a_0y(t)=b_mx^{(m)}(t)+\dots+b_1x'(t)+b_0x(t)$. Başlangıç koşulları $y^{(n-1)}(0),\dots,y'(0),y(0)$'dır. $n$ sistemin mertebesidir. Katsayılar $t$'ye bağlı değilse denklem sabit katsayılıdır. Türev tanımındaki $h$ ayrık zamanda en küçük 1 olabilir. Bu yüzden türev $f[n+1]-f[n]$ farkına dönüşür. Fibonacci dizisi $y[n]=y[n-1]+y[n-2]$, $y[0]=0$, $y[1]=1$ ile tanımlanan bir fark denklemidir: 0, 1, 1, 2, 3, 5, 8, ...
- **Konvolüsyon uygulamaları.** Görüntüye bir çekirdekle konvolüsyon uygulanarak bulanıklaştırma, kenar bulma ya da keskinleştirme yapılabilir. Derin öğrenmedeki evrişimli ağlar da el yazısı tanıma (OCR) gibi işlerde ayırt edici özellikleri konvolüsyonla çıkarır.
- **Ders sonrası notlar**
  - Hoca 01:38:17 civarında, çıkışın geçmiş değerlerini içeren bir fark denklemini belleksiz saydı. Doğrusu: $y[n]=x[n]+a\,y[n-1]$ gibi özyinelemeli bir sistemin çıkışı, geçmiş çıkışlar üzerinden geçmiş girişlere de bağlıdır. Bu yüzden böyle bir sistem bellekli kabul edilir.
  - Hoca 01:19:30 civarında kondansatör denklemi için "belleksiz" dedi. Slaytta ise kondansatör ve bobin bellekli eleman olarak verilmiştir. Kondansatör gerilimi $v(t)=\frac1C\int_{-\infty}^{t} i(\tau)\,d\tau$ geçmiş akımlara bağlı olduğu için doğrusu bellekli olmasıdır.
  - Hoca "her nedensel sistem bellektedir" dedi. Doğrusu: her belleksiz sistem nedenseldir, ama nedensel bir sistemin belleği olabilir de olmayabilir de. Örneğin $y(t)=6x(t)$ hem belleksiz hem nedenseldir.
  - Konvolüsyon slaytında (ekrandan, 02:05:00) $y[n]=\mathcal{L}^{-1}\{H(s)X(s)\}$ yazıyor. Laplace dönüşümü sürekli zaman içindir, bu yüzden doğrusu büyük olasılıkla $y(t)$'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
