# Ders 6 Çalışma Özeti

## Genel Konular

- Asıl ders yaklaşık 00:04'te başlar. Kaydın başı bekleme kısmıdır. 01:09 ile 01:19 arası teneffüstür.
- Fourier serisinin hatırlatılması
  - Periyodik bir $x(t)$ işareti, kendi genliği, frekansı ve fazı olan sinüzoidlerin toplamı olarak yazılır: $x(t)=\sum_i A_i\cos(2\pi f_i t+\varphi_i)$ (ekrandan, 00:05:00).
  - Euler formülüyle $\cos(\omega t)=\tfrac12\left(e^{j\omega t}+e^{-j\omega t}\right)$, $\sin(\omega t)=\tfrac1{2j}\left(e^{j\omega t}-e^{-j\omega t}\right)$ yazılır. Böylece işaretin negatif frekanslı bileşenleri de görünür.
  - Birden çok bileşen varsa temel frekans, bileşen frekanslarının en büyük ortak böleni (EBOB) alınarak bulunur: $f_0=\mathrm{ebob}(f_1,f_2,f_3)$ (ekrandan, 00:15:00).
  - Fourier serisinin üç eşdeğer biçimi ve aralarındaki dönüşümler (ekrandan, 00:20:00):
    - Genlik-faz biçimi: $x(t)=A_0+\sum_{k=1}^{\infty}A_k\cos(k\omega_0 t+\theta_k)$.
    - Üstel biçim: $x(t)=\sum_{k=-\infty}^{\infty}c_k e^{jk\omega_0 t}$.
    - Sinüs-kosinüs biçimi: $x(t)=a_0+\sum_{k=1}^{\infty}\left[a_k\cos(k\omega_0 t)+b_k\sin(k\omega_0 t)\right]$.
    - Dönüşümler: $A_0=a_0=c_0$, $A_k=2|c_k|$, $\theta_k=\angle c_k$, $a_k=2\,\mathrm{Re}\{c_k\}$, $b_k=-2\,\mathrm{Im}\{c_k\}$.
- Kare dalga örneği (önceki bir sınavdan)
  - Periyot $T_0=4$ s: $0<t<2$ aralığında $x(t)=-1$, $2<t<4$ aralığında $x(t)=4$ (ekrandan, 00:15:00).
  - $f_0=1/4=0{,}25$ Hz, DC bileşen $c_0=3/2$, katsayılar $c_k=\dfrac{5j\left(1-(-1)^k\right)}{2\pi k}$.
  - Çift $k$ için $c_k=0$; $c_{\pm1}=\pm\dfrac{5j}{\pi}$, $c_{\pm3}=\pm\dfrac{5j}{3\pi}$ (ekrandan, 00:40:00).
  - $a_k=0$, $b_k=-\dfrac{5\left(1-(-1)^k\right)}{\pi k}$; frekans spektrumu $\pm0{,}25$, $\pm0{,}5$, $\pm0{,}75$ Hz noktalarında çizilir.
- Fourier dönüşümü
  - Periyodik olmayan işaretlerde kullanılır. İşaret $-\infty$ ile $+\infty$ arasında tek bir periyotmuş gibi düşünülür, yani periyot sonsuza gider.
  - İleri dönüşüm $X(j\omega)=\int_{-\infty}^{\infty}x(t)e^{-j\omega t}\,dt$, ters dönüşüm $x(t)=\frac{1}{2\pi}\int_{-\infty}^{\infty}X(j\omega)e^{j\omega t}\,d\omega$ (ekrandan, 00:50:00).
  - Laplace dönüşümüyle ilişki: Laplace'taki $e^{-st}$ yerine $e^{-j\omega t}$ kullanılır, yani $s=j\omega$.
  - $X(j\omega)$ genelde karmaşık değerlidir. Genliği ve fazı frekansa göre çizilir.
- Temel Fourier dönüşümü örnekleri
  - Dikdörtgen darbe $p_\tau(t)$ (genişlik $\tau$): $P_\tau(\omega)=\dfrac{2\sin(\omega\tau/2)}{\omega}$, yani bir sinc biçimi.
  - $e^{-at}u(t)$, $a>0$: $X(j\omega)=\dfrac{1}{a+j\omega}$; genlik $\dfrac{1}{\sqrt{a^2+\omega^2}}$, faz $-\tan^{-1}(\omega/a)$.
  - $\delta(t)\leftrightarrow 1$, $\delta(t-t_0)\leftrightarrow e^{-j\omega t_0}$, $1\leftrightarrow 2\pi\delta(\omega)$, $e^{j\omega_0 t}\leftrightarrow 2\pi\delta(\omega-\omega_0)$, $\cos(\omega_0 t)\leftrightarrow \pi\left[\delta(\omega-\omega_0)+\delta(\omega+\omega_0)\right]$.
  - Frekansta dikdörtgen olan bir $X(j\omega)$'nın zamandaki karşılığı sinc biçimindedir. Zamanda dikdörtgen ile frekansta sinc birbirinin ikilisidir.
- Frekans cevabı
  - Dürtü cevabı $h(t)$'nin Fourier dönüşümü $H(j\omega)$, sistemin frekans cevabıdır.
- Fourier dönüşümü özellikleri (ekrandan, 01:40:00)
  - Doğrusallık, zamanda öteleme, zamanda ölçekleme, zamanda tersleme, $t^n$ ile çarpma, karmaşık üstelle çarpma (modülasyon), sinüs ve kosinüsle çarpma, türev, integral, konvolüsyon, zamanda çarpma, Parseval teoremi, ikilik (duality).
- Konvolüsyon ve FFT
  - Zamanda konvolüsyon frekansta çarpmadır: $y(t)=x(t)*h(t)\leftrightarrow Y(\omega)=X(\omega)H(\omega)$.
  - İç içe iki döngülü konvolüsyon $O(N^2)$'dir. FFT $O(N\log N)$'dir. Hazır konvolüsyon fonksiyonlarının hızlı olması bundandır.
- Modülasyon
  - $x(t)e^{j\omega_0 t}\leftrightarrow X(\omega-\omega_0)$; $x(t)\cos(\omega_0 t)\leftrightarrow \tfrac12\left[X(\omega-\omega_0)+X(\omega+\omega_0)\right]$.
  - Radyo yayınında verici işareti bir osilatörün kosinüsüyle çarpar, alıcı tekrar çarpıp filtreler.
- Filtreleme
  - Alçak geçiren ve yüksek geçiren filtre. İdeal filtre geçirme bandında 1, dışında 0'dır.
- Fourier dönüşümüyle diferansiyel denklem çözümü
  - $\dfrac{d^n x}{dt^n}\leftrightarrow (j\omega)^n X(\omega)$ özelliğiyle denklem cebirsel hale gelir ve $H(\omega)=Y(\omega)/X(\omega)$ bulunur.
- Makine öğrenmesinde öznitelik çıkarımı
  - Ses kayıtları zaman düzleminde doğrudan kullanılmaz. Fourier dönüşümüyle seçilen frekanslardaki genlik (ve faz) değerleri öznitelik vektörü olur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kare dalga gibi bir dalga formunda önce üstel biçimdeki $c_k$ hesaplanmalıdır.
  - Hocanın tavsiyesi budur: $c_k$ bulunduktan sonra $a_k=2\,\mathrm{Re}\{c_k\}$ ve $b_k=-2\,\mathrm{Im}\{c_k\}$ ile sinüs-kosinüs biçimine geçmek kolaydır.
- $c_k$ hesabı bir integral dönüşümüdür.
  - İntegralden sonra $t$ kaybolur, sonuç yalnız $k$'ya bağlıdır.
- Frekans düzlemindeki bir sonuçta $t$ bulunmamalıdır.
  - Fourier serisi ya da dönüşümü sonucunda $t$ kalıyorsa işlem baştan yanlıştır. Hoca böyle bir cevabın sınavda doğrudan sıfır alacağını söyledi.
- $k$ büyüdükçe katsayıların genliği azalır.
  - $|c_1|=5/\pi$, $|c_3|=5/(3\pi)$'den büyüktür. Düşük frekanslı bileşenler daha baskındır.
- $e^{-at}u(t)$ dönüşümü yalnız $a>0$ iken vardır.
  - $a<0$ olursa integral ıraksar.
- Konvolüsyon özelliği çok önemlidir.
  - Zamandaki zor konvolüsyon, frekansta tek bir çarpmaya dönüşür.
- Modülasyon özelliği haberleşme ve radar için temeldir (slaytta "Super important!!!").
- Diferansiyel denklemlerin Fourier ile çözümü sınavda da çıkar.

## Kısa Tekrar Notları

- Periyodikse Fourier serisi, periyodik değilse Fourier dönüşümü kullanılır.
- $c_0=\frac1{T_0}\int_0^{T_0}x(t)\,dt$, yani bir periyottaki ortalama.
- $c_k=\frac1{T_0}\int_0^{T_0}x(t)e^{-jk\omega_0 t}\,dt$, $\omega_0=2\pi/T_0=2\pi f_0$.
- $e^{-j2\pi k}=1$, $e^{-j\pi k}=(-1)^k$.
- Kare dalga örneği: $c_k=\dfrac{5j(1-(-1)^k)}{2\pi k}$, çift $k$ için sıfır.
- $X(j\omega)=\int x(t)e^{-j\omega t}dt$; $x(t)=\frac1{2\pi}\int X(j\omega)e^{j\omega t}d\omega$.
- $e^{-at}u(t)\leftrightarrow \dfrac{1}{a+j\omega}$ ($a>0$); Laplace'ta $s\to j\omega$.
- Dikdörtgen darbe $\leftrightarrow$ sinc; $\omega=0$'daki $0/0$ belirsizliği limit (L'Hôpital) ile giderilir.
- Pozitif gerçel sayının fazı $0$, negatif gerçel sayının fazı $\pm\pi$'dir.
- Kısa (hızlı sönen) işaretlerin spektrumu yüksek frekanslara daha çok yayılır.
- Gerçel bir işarette genlik grafiği çift, faz grafiği tek simetrilidir.
- $x*h\leftrightarrow XH$, $xw\leftrightarrow \frac1{2\pi}X*W$.
- Türev: $(j\omega)^n X(\omega)$; integral: $\frac{1}{j\omega}X(\omega)+\pi X(0)\delta(\omega)$.
- Kosinüsle çarpma spektrumu $\pm\omega_0$'a kaydırır ve yarıya böler.
- $H(\omega)=Y(\omega)/X(\omega)$; basit kesirlere ayırıp tablodan ters dönüşüm alınır.

## Detaylı Açıklamalar

- **Kare dalga örneğinin çözümü.** İşaretin periyodu $T_0=4$ s, temel frekansı $f_0=0{,}25$ Hz'dir. DC bileşen bir periyottaki alanın periyoda bölümüdür: $c_0=\frac14\left(\int_0^2(-1)\,dt+\int_2^4 4\,dt\right)=\frac14(-2+8)=\frac32$ (ekrandan, 00:25:00). $c_k$ için integral iki parçaya ayrılır. $\omega_0=\pi/2$ olduğundan $\int e^{-j\frac{\pi}{2}kt}dt=\dfrac{e^{-j\frac{\pi}{2}kt}}{-j\frac{\pi}{2}k}$ kullanılır. Sınırlar yerine konunca $e^{-j2\pi k}=1$ ve $e^{-j\pi k}=(-1)^k$ olur. Sonuç $c_k=\dfrac{5j\left(1-(-1)^k\right)}{2\pi k}$ çıkar (ekrandan, 00:40:00). $k=1$ için $c_1=5j/\pi$, $k=2$ için $0$, $k=3$ için $5j/(3\pi)$; negatif $k$'lar eşlenik değerlerdir. $c_k$ saf sanal olduğundan $a_k=0$'dır. $b_k=-2\,\mathrm{Im}\{c_k\}=-\dfrac{5(1-(-1)^k)}{\pi k}$ bulunur. Bu sonuçlar python (numpy) ile sayısal integralle doğrulandı.
  - Ders sonrası not: Hoca bu işaretin "tek fonksiyon" olduğunu söyledi. İşaretin kendisi DC bileşeni ($3/2$) yüzünden tek değildir; DC bileşen çıkarıldıktan sonra kalan $x(t)-\tfrac32$ kısmı tektir. Kosinüs katsayılarının ($a_k$) sıfır çıkması bundandır.
  - Ders sonrası not: Altyazıda çift $k$ değerleri için "$k$'nın odd olduğu" denmiş; katsayıların sıfır olduğu durum çift $k$ ($k=2n$) durumudur. Bu büyük olasılıkla Whisper ya da dil sürçmesidir.
- **Fourier dönüşümünün sezgisi.** Hoca dönüşümü röntgen ya da tomografi çekmeye benzetti: aynı kişiye başka bir açıdan bakmak gibi, işarete frekans açısından bakılır. Zaman düzleminde ses olan bir işaretin hangi sinüzoidlerden oluştuğu görülür; görüntülerde de uzamsal düzlem yerine frekans düzlemine geçilir.
- **Dikdörtgen darbe.** $p_\tau(t)$ yalnız $|t|\le\tau/2$ aralığında 1'dir, bu yüzden integral bu aralıkla sınırlanır. Sonuç $\dfrac{2\sin(\omega\tau/2)}{\omega}$'dır. Pay $-2$ ile $2$ arasında salınır, payda $\omega$ büyüdükçe genliği söndürür. $\omega=0$'da $0/0$ belirsizliği vardır; limit alınınca değer $\tau$ olur (ara adım eklendi). Sonuç gerçel olsa da genlik-faz biçiminde çizilir: negatif değerli yerlerde faz $\pm\pi$ olur.
- **$e^{-at}u(t)$ örneği.** $u(t)$ integralin alt sınırını $0$ yapar. $\int_0^\infty e^{-(a+j\omega)t}dt=\dfrac{1}{a+j\omega}$ bulunur. $\omega=0$'da genlik $1/a$, $\omega=a$'da $1/(a\sqrt2)$, $\omega=4a$'da $1/(a\sqrt{17})$'dir. Faz $\omega=a$'da $-\pi/4$, $\omega=-a$'da $+\pi/4$'tür (ekrandan, 01:25:00). $b$ arttıkça (slayttaki $e^{-bt}u(t)$) işaret zamanda daha hızlı söner ve spektrumu genişler (ekrandan, 01:35:00).
- **Konvolüsyonun hızlandırılması.** Ödevdeki iç içe iki döngülü konvolüsyon kodu $O(N^2)$ karmaşıklıktadır. 8000 Hz ile örneklenmiş 10 saniyelik ses 80 000 örnek eder; buna binlerce örneklik bir $h$ eklenince işlem sayısı çok büyür. Hazır fonksiyonlar arka planda FFT ile frekans düzlemine geçer, çarpar ve ters FFT ile geri döner; FFT $O(N\log N)$'dir.
- **Kosinüs girişi.** LTI sisteme $\cos(\omega_0 t)$ uygulanınca $Y(j\omega)=H(j\omega_0)\pi\delta(\omega-\omega_0)+H(-j\omega_0)\pi\delta(\omega+\omega_0)$ olur (ekrandan, 01:55:00). Bu iki terim birbirinin eşleniğidir. Çıkışta sistemin o frekanstaki genliği ve fazı görülür.
- **Diferansiyel denklem örnekleri.** $\dot y+2y=\dot x+x$ için $H(\omega)=\dfrac{1+j\omega}{2+j\omega}=1-\dfrac{1}{2+j\omega}$, dolayısıyla $h(t)=\delta(t)-e^{-2t}u(t)$. $\ddot y+3\dot y+2y=f$ için $H(\omega)=\dfrac{1}{-\omega^2+3j\omega+2}$ (ekrandan, 02:05:00). $\dfrac{1}{(2+j\omega)(1+j\omega)}=\dfrac{1}{1+j\omega}-\dfrac{1}{2+j\omega}$ basit kesir ayrışımı ile çıkış $(e^{-t}-e^{-2t})u(t)$ bulunur.
- **Öznitelik çıkarımı.** Örneğin birkaç kişinin on farklı kelimeyi seslendirdiği bir veri seti düşünülür. Her kaydın Fourier dönüşümünden seçilen 100 frekanstaki genlik (istenirse faz) değerleri bir öznitelik vektörü oluşturur. Etiketler "hangi kelime" ve "kim söyledi" olabilir. Bu veri setiyle KNN, yapay sinir ağı gibi algoritmalar eğitilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
