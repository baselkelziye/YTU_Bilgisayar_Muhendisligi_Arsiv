# Ders 8 Çalışma Özeti

## Genel Konular

- Fourier serisi çözümlü örneği (sınav sorusu çözümü)
  - Periyodik dikdörtgen dalga: $0<t<2$ aralığında $x(t)=-1$, $2<t<4$ aralığında $x(t)=4$, periyot $T_0=4$ s (ekrandan, 00:20:00).
  - Temel frekans $f_0=1/T_0=0.25$ Hz, $\omega_0=2\pi f_0=\pi/2$ rad/s.
  - DC bileşen: $a_0=c_0=\frac{1}{T_0}\int_0^{T_0}x(t)\,dt=\frac14(-2+8)=\frac32$.
  - Karmaşık katsayılar: $c_k=\frac{1}{T_0}\int_0^{T_0}x(t)e^{-jk\omega_0 t}dt=\dfrac{5j}{2\pi k}\left(1-(-1)^k\right)$ (ekrandan, 00:40:00).
  - Gerçel katsayılar: $a_k=2\,\mathrm{Re}\{c_k\}=0$, $b_k=-2\,\mathrm{Im}\{c_k\}=-\dfrac{5}{\pi k}\left(1-(-1)^k\right)$; tek $k$ için $b_k=-\dfrac{10}{\pi k}$, çift $k$ için $0$.
  - Değerler: $c_{\pm1}=\pm\dfrac{5j}{\pi}$, $c_{\pm2}=0$, $c_{\pm3}=\pm\dfrac{5j}{3\pi}$.
- Fourier serisinin Octave ile sentezi
  - DC değer 1.5'e tek harmoniklerin $\frac{10}{k\pi}\cos(2\pi k f_0 t+\pi/2)$ terimleri eklenerek kare dalga yeniden kuruldu (ekrandan, 00:50:00).
  - Harmonik sayısı arttıkça (5, 15, 45) dalga kareye yaklaşır; süreksizlik noktalarında Gibbs "kulakları" kalır.
- Frekans düzleminin uygulamaları
  - Bir müziğin ortalama frekansı onun hızlı ya da yavaş olduğunu gösterebilir.
  - Telefon tuşları (DTMF) frekans düzleminde iki tepe ile çözülür.
  - Saf C6 notası (yaklaşık 1047 Hz) tek tepe verir; obua ve klarnette ek harmonikler (tını) görünür (ekrandan, 01:05:00).
- Sürekli zamanlı Fourier dönüşümü
  - Fourier serisi yalnız periyodik işaretler içindir; Fourier dönüşümü periyodik olmayan işaretleri sürekli bir frekans yelpazesiyle ifade eder.
  - $X(\omega)=\int_{-\infty}^{\infty}x(t)e^{-j\omega t}dt$, $x(t)=\frac{1}{2\pi}\int_{-\infty}^{\infty}X(\omega)e^{j\omega t}d\omega$ (ekrandan, 01:10:00).
  - $X(\omega)$ karmaşık değerlidir; genlik $|X(\omega)|$ ve faz $\angle X(\omega)$ ayrı çizilir.
- Temel dönüşüm çiftleri
  - Dikdörtgen darbe ($|t|<\tau/2$'de 1): $P_\tau(\omega)=\dfrac{2\sin(\omega\tau/2)}{\omega}$ (sinc biçimli, gerçel) (ekrandan, 01:20:00).
  - $e^{-bt}u(t)\leftrightarrow\dfrac{1}{b+j\omega}$, $b>0$; $|X|=\dfrac{1}{\sqrt{b^2+\omega^2}}$, $\angle X=-\tan^{-1}(\omega/b)$ (ekrandan, 01:25:00).
  - $1\leftrightarrow2\pi\delta(\omega)$, $u(t)\leftrightarrow\pi\delta(\omega)+\frac{1}{j\omega}$, $\delta(t)\leftrightarrow1$, $\cos\omega_0t\leftrightarrow\pi[\delta(\omega+\omega_0)+\delta(\omega-\omega_0)]$, $\sin\omega_0t\leftrightarrow j\pi[\delta(\omega+\omega_0)-\delta(\omega-\omega_0)]$, $e^{j\omega_0t}\leftrightarrow2\pi\delta(\omega-\omega_0)$ (ekrandan, 01:35:00).
- Fourier dönüşümü özellikleri
  - Doğrusallık, zamanda öteleme, ölçekleme, ters çevirme, $t^n$ ile çarpma, karmaşık üstel/sinüs/kosinüs ile çarpma (modülasyon), türev, integral, konvolüsyon, çarpma, Parseval, dualite (ekrandan, 01:40:00).
- Modülasyon ve alıcı örneği
  - $x(t)\cos(\omega_0t)\leftrightarrow\frac12[X(\omega+\omega_0)+X(\omega-\omega_0)]$: spektrum $\pm\omega_0$'a taşınır (ekrandan, 01:50:00).
  - Alıcı: anten, yükselteç ve filtre, osilatörle çarpma (demodülatör), filtre, hoparlör (ekrandan, 01:55:00).
- Dürtü yanıtı, frekans yanıtı ve konvolüsyon
  - $h(t)$ dürtü yanıtı, $H(\omega)$ frekans yanıtıdır; zamanda konvolüsyon frekansta çarpmadır.
  - $\dfrac{\sin(100\pi t)}{\pi t}*\dfrac{\sin(200\pi t)}{\pi t}=\dfrac{\sin(100\pi t)}{\pi t}$: iki dikdörtgen spektrum çarpılınca dar olan kalır (ekrandan, 02:10:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Fourier integralini her seferinde çözmek gerekmez
  - Temel dönüşüm tabloları ve özellikler kullanılarak diğer dönüşümler türetilir; amaç integral çözdürmek değildir.
- Önemli özellikler
  - Türev, integral, sinüs/kosinüs ile çarpma ve karmaşık üstelle çarpma özellikleri önemlidir; Parseval ve enerji teoremlerine çok bakmaya gerek yoktur.
  - Zamanda öteleme "gerçekten önemli": genliği değiştirmez, fazı frekansla doğrusal kaydırır.
- Konvolüsyonun frekans düzleminde çarpmaya dönüşmesi
  - Zaman düzleminde integral sınırlarını bulmak zordur; dönüşümler çarpılıp ters dönüşüm alınarak konvolüsyon kolayca hesaplanır.
- Euler formülü
  - Sinüs ve kosinüs içeren dönüşümlerde $\cos$ ve $\sin$'i karmaşık üstellerle yazmak işi kolaylaştırır.
- Dönüşüm tablolarını tekrar etmek faydalıdır
  - Kosinüs dönüşümü iki gerçel dürtü, sinüs dönüşümü iki sanal dürtüdür.

## Kısa Tekrar Notları

- $T_0=4$ s $\Rightarrow f_0=0.25$ Hz, $\omega_0=\pi/2$ rad/s.
- $c_0$ bir periyottaki ortalamadır; örnekte $3/2$.
- $a_k=2\mathrm{Re}\{c_k\}$, $b_k=-2\mathrm{Im}\{c_k\}$.
- $e^{-j2\pi k}=1$, $e^{-jk\pi}=(-1)^k$.
- DC çıkarılınca tek simetrik olan işaretin yalnız sinüs bileşenleri vardır.
- Fourier serisinde az terim alınırsa süreksizliklerde Gibbs salınımları görülür; terim sayısı arttıkça dalga kareye yaklaşır.
- Fourier dönüşümünde $\omega_0$ ve $k$ yoktur; bütün frekanslar sürekli olarak taranır.
- Gerçel işaretin genlik spektrumu çift, faz spektrumu tek simetriktir.
- Dar süreli işaret geniş bant ister; süre artınca bant genişliği azalır.
- $x(t-c)\leftrightarrow X(\omega)e^{-jc\omega}$; $x(at)\leftrightarrow\frac{1}{|a|}X(\omega/a)$.
- $\frac{d^n}{dt^n}x(t)\leftrightarrow(j\omega)^nX(\omega)$; $t^nx(t)\leftrightarrow j^n\frac{d^n}{d\omega^n}X(\omega)$.
- $x(t)*h(t)\leftrightarrow X(\omega)H(\omega)$; $x(t)w(t)\leftrightarrow\frac{1}{2\pi}X(\omega)*W(\omega)$.
- Modülasyon spektrumu şeklini bozmadan başka frekans aralığına taşır; radyo frekans paylaşımı buna dayanır.

## Detaylı Açıklamalar

- Fourier serisi örneğinde katsayılar iki parçalı integralle bulunur. $a=k\pi/2$ denirse $\int_0^2(-1)e^{-jat}dt=\frac{e^{-jk\pi}-1}{jk\pi/2}$ ve $\int_2^4 4e^{-jat}dt=\frac{4(e^{-jk\pi}-e^{-j2k\pi})}{jk\pi/2}$ olur. Toplam $\frac{5(-1)^k-5}{jk\pi/2}$, $1/4$ ile çarpılınca $c_k=\frac{5j}{2\pi k}(1-(-1)^k)$ çıkar. Derste ara adımlarda birkaç işaret hatası yapıldı; hoca bir öğrencinin uyarısıyla bunları düzeltti. Sonuç python ile sayısal integralle doğrulandı.
- Frekans spektrumu: $f=0$'da $1.5$; $f=\pm0.25$ Hz'de $\pm5j/\pi$ ($|c|\approx1.59$); $f=\pm0.5$ Hz'de 0; $f=\pm0.75$ Hz'de $\pm5j/(3\pi)$ ($|c|\approx0.53$). Katsayılar saf sanaldır, dolayısıyla kosinüs bileşeni yoktur.
- Octave kodunda her tek $k$ için $x=\frac{10}{k\pi}\cos(2\pi k f_0t+\pi/2)$ eklenir. $\cos(\theta+\pi/2)=-\sin\theta$ olduğundan bu, $b_k\sin(k\omega_0t)$ terimiyle ($b_k=-10/(k\pi)$) aynıdır. Örnekleme frekansını artırmak sonucu değiştirmez; harmonik sayısını artırmak gerekir.
- Fourier dönüşümü, Fourier serisinin periyot sonsuza giderken aldığı limittir: $T_0a_k\to X(j\omega)$, $2\pi/T_0\to d\omega$, $2\pi k/T_0\to\omega$ (ekrandan, 02:00:00). Toplam integrale dönüşür, çünkü artık frekanslar ayrık katlar değil süreklidir.
- Dikdörtgen darbenin dönüşümü gerçel olduğu için tek grafikle çizilebilir; sinüs $\pm2/\omega$ zarfı arasında salınır, $\omega=0$'da değer $\tau$'dur (slaytta $\tau=1/2$ için tepe 0.5).
- $e^{-bt}u(t)$ dönüşümünde integral $0$'dan başlar; $b>0$ olmalıdır ki $t\to\infty$'da $e^{-(b+j\omega)t}\to0$ olsun. $b$ büyüdükçe işaret zamanda daha hızlı söner, spektrum genişler.
- Modülasyonda konuşma işareti osilatörden gelen kosinüsle çarpılarak kanalın taşıyabileceği frekans aralığına taşınır; alıcıda tekrar aynı frekansla çarpılıp filtrelenerek geri elde edilir. Farklı vericiler farklı taşıyıcı frekanslar kullandığından aynı anda birden fazla yayın yapılabilir (frekans paylaşımı).
- İdeal alçak geçiren filtrenin frekans yanıtı dikdörtgendir; zaman düzlemindeki karşılığı $\frac{\sin(\omega_bt)}{\pi t}$'dir (ekrandan, 02:05:00). İki sinc'in konvolüsyonu, frekans düzleminde iki dikdörtgenin çarpımıdır; dar olan dikdörtgen kalır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
