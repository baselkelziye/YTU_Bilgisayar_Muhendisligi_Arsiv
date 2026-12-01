# Ders 10 Çalışma Özeti

## Genel Konular

- Fourier dönüşümünün sınırı ve Laplace dönüşümüne geçiş
  - $x(t)=e^{5t}u(t)$ için Fourier integrali $\int_0^\infty e^{(5-j\omega)t}\,dt$ sonsuza ıraksar; bu işaretin Fourier dönüşümü yoktur.
  - Fourier dönüşümü (frekans yanıtı) yalnız şu üç koşulda kullanılabilir: sistem sıfır durumdadır, $\int_{-\infty}^{\infty}|h(t)|\,dt<\infty$ ve $\int_{-\infty}^{\infty}|x(t)|\,dt<\infty$ ("mutlak integrallenebilir") (ekrandan, 00:20:00).
  - Laplace dönüşümü sürekli zamanlı Fourier dönüşümünün genelleştirilmiş halidir; bu koşullar sağlanmadığında da kullanılabilir. Ayrık zamandaki karşılığı Z dönüşümüdür.
- Laplace dönüşümünün tanımı
  - $j\omega$ yerine $s=\sigma+j\omega$ yazılır: $X(s)=\int_{-\infty}^{\infty}x(t)\,e^{-st}\,dt$. $\sigma$ gerçel kısım, $\omega$ sanal kısımdır.
  - İki taraflı dönüşümde sınırlar $-\infty$ ile $+\infty$, tek taraflı dönüşümde $0$ ile $\infty$ arasıdır.
  - Sonuç, yatay ekseni $\sigma$, dikey ekseni $j\omega$ olan $s$ düzleminde incelenir: kutuplar, sıfırlar ve yakınsama bölgesi (ROC).
- Örnek: $x(t)=e^{-bt}u(t)$ (ekrandan, 00:25:00)
  - $X(s)=\int_0^\infty e^{-(s+b)t}dt=\dfrac{-1}{s+b}\Big[e^{-(s+b)t}\Big]_0^\infty=\dfrac{1}{s+b}$, ancak $\mathrm{Re}\{s\}+b>0$, yani $\sigma>-b$ iken.
  - ROC $j\omega$ eksenini içeriyorsa ($b>0$) Fourier dönüşümü de vardır; içermiyorsa yalnız Laplace dönüşümü vardır.
  - ROC $j\omega$ eksenini içeriyorsa $X(s)$'te $s=j\omega$ konarak Fourier dönüşümü bulunur: $\dfrac{1}{s+a}\Rightarrow\dfrac{1}{j\omega+a}$.
- Aynı $X(s)$, farklı işaret (ekrandan, 00:35:00)
  - $x_1(t)=e^{-at}u(t)\ \Rightarrow\ X(s)=\dfrac{1}{s+a},\ \sigma>-a$ (sağ taraflı işaret).
  - $x_2(t)=-e^{-at}u(-t)\ \Rightarrow\ X(s)=\dfrac{1}{s+a},\ \sigma<-a$ (sol taraflı işaret).
  - İki işareti birbirinden ayıran tek bilgi ROC'tur. Kutup $s=-a$'da, çarpı ile gösterilir.
- ROC kuralları (ekrandan, 00:40:00 ve 01:45:00)
  - ROC $j\omega$ eksenini kapsıyorsa Fourier dönüşümü mevcuttur.
  - $X(s)$'i sonsuz yapan değerler kutup (pole, $\times$), payı sıfır yapan değerler sıfırdır (zero, $\circ$).
  - Sağ taraflı işarette ROC en büyük kutbun sağında, sol taraflı işarette en küçük kutbun solundadır.
  - ROC kutup içermez, sıfır içerebilir.
  - Sağ yarı düzlemde kutup varsa sistem kararsızdır; ROC $j\omega$ eksenini kapsıyorsa sistem BIBO kararlıdır.
- Örnek: $x(t)=3e^{-2t}u(t)-2e^{-t}u(t)$ (ekrandan, 00:45:00)
  - $X(s)=\dfrac{3}{s+2}-\dfrac{2}{s+1}=\dfrac{s-1}{(s+2)(s+1)}$; ROC $\sigma>-1$.
  - Kutuplar $-2$ ve $-1$, sıfır $s=1$. ROC $j\omega$ eksenini içerdiği için Fourier dönüşümü de vardır.
- Ters Laplace dönüşümü
  - Tanımı ROC içinde alınan karmaşık bir kontur integralidir; pratikte basit kesirlere ayırma ve dönüşüm tablosu kullanılır.
  - Basit kesir kuralları: birinci dereceden çarpana sabit pay, ikinci dereceden çarpana $Cs+D$ biçiminde pay, katlı köke her kuvvet için ayrı terim.
- İki taraflı Laplace dönüşümünün özellikleri (ekrandan, 00:45:00 ve 00:50:00)
  - Doğrusallık: $ax(t)+by(t)\leftrightarrow aX(s)+bY(s)$.
  - Zamanda kaydırma: $x(t-c)\leftrightarrow e^{-cs}X(s)$ (Fourier'deki $e^{-j\omega c}$'nin karşılığı).
  - Zamanda türev $\leftrightarrow$ $s$ ile çarpma; zamanda integral $\leftrightarrow$ $s$'ye bölme.
  - Zaman ölçekleme: $g(at)\leftrightarrow\dfrac{1}{|a|}G(s/a)$ (ekrandan, 02:05:00).
  - $t^n$ ile çarpma $\leftrightarrow$ $(-1)^n\dfrac{d^n}{ds^n}X(s)$; $e^{at}$ ile çarpma $\leftrightarrow$ $s$ yerine $s-a$.
  - Konvolüsyon: $x(t)*h(t)\leftrightarrow X(s)H(s)$. $h(t)$ dürtü yanıtı, $H(\omega)$ frekans yanıtı, $H(s)$ transfer fonksiyonudur; transfer fonksiyonu frekans yanıtının genel halidir. $Y(s)=X(s)H(s)$, $y(t)=\mathcal{L}^{-1}\{Y(s)\}$.
- Temel dönüşüm çiftleri (ekrandan, 01:00:00)
  - $\mathcal{L}\{a\}=\dfrac{a}{s}$, $\mathcal{L}\{t^n\}=\dfrac{n!}{s^{n+1}}$, $\mathcal{L}\{e^{at}\}=\dfrac{1}{s-a}$, $\mathcal{L}\{\delta(t)\}=1$.
  - $\mathcal{L}\{\sin at\}=\dfrac{a}{s^2+a^2}$, $\mathcal{L}\{\cos at\}=\dfrac{s}{s^2+a^2}$.
- Diferansiyel denklem çözümü (tek taraflı Laplace)
  - $\mathcal{L}\{y'(t)\}=sY(s)-y(0^-)$, $\mathcal{L}\{y''(t)\}=s^2Y(s)-sy(0^-)-y'(0^-)$, $\mathcal{L}\{y'''(t)\}=s^3Y(s)-s^2y(0^-)-sy'(0^-)-y''(0^-)$ (ekrandan, 01:35:00).
  - Birinci mertebe $y'+ay=bx$: $Y(s)=\dfrac{y(0^-)}{s+a}+\dfrac{b}{s+a}X(s)$; ilk terim sıfır giriş çözümü, ikinci terim sıfır durum çözümüdür (ekrandan, 00:55:00).
  - RC devresi, birim basamak girişi: sıfır durum kısmı $\big[1-e^{-t/RC}\big]u(t)$ (ekrandan, 01:30:00).
  - Transfer fonksiyonu örneği: $y''+3y'+7y=x'-5x\ \Rightarrow\ H(s)=\dfrac{s-5}{s^2+3s+7}$ (ekrandan, 01:50:00).
- ROC'a göre ters dönüşüm (ekrandan, 01:55:00)
  - $X(s)=\dfrac{4}{s+3}-\dfrac{10}{s-6}$: ROC'a göre her terim sağ taraflı ($u(t)$) ya da sol taraflı ($-u(-t)$) işarete döner.
- Başlangıç ve son değer teoremleri
  - $x(0^+)=\lim_{s\to\infty}sX(s)$, $x(\infty)=\lim_{s\to 0}sX(s)$.

## Hocanın Özellikle Vurguladığı Kısımlar

- ROC'un önemi
  - Laplace sonucu ROC olmadan eksiktir: $e^{-at}u(t)$ ve $-e^{-at}u(-t)$ aynı $\dfrac{1}{s+a}$'yı verir, yalnız ROC ile ayırt edilir. Ters dönüşümde de hangi işarete dönüleceği ROC'tan anlaşılır.
- Özellikler ezberlenmemeli, öğrenilmeli
  - Dönüşüm çiftleri tablo olarak verilebilir ama $t^n$ ile çarpma, $e^{at}$ ile çarpma (kaydırma), türev ve integral özelliklerini kullanarak yeni dönüşümleri türetmek beklenir.
- "Türev deyince $s$ ile çarp, integral deyince $s$'ye böl"
  - Bu özellik diferansiyel denklemleri cebirsel denkleme çevirir; Laplace dönüşümünün asıl gücü budur.
- Basit kesirlere ayırma
  - Kalkülüs konusu olsa da bilinmesi zorunludur; ters dönüşüm sorularının çoğu buna dayanır.
- Tam kareye tamamlama
  - Karmaşık kökler çıktığında paydayı tam kareye tamamlayıp $\sin$/$\cos$ ve kaydırma kurallarıyla çözmek, karmaşık katsayılı basit kesirlere göre daha kolaydır.

## Kısa Tekrar Notları

- $s=\sigma+j\omega$; $X(s)=\int x(t)e^{-st}dt$.
- $e^{-at}u(t)\leftrightarrow\dfrac{1}{s+a},\ \sigma>-a$; $-e^{-at}u(-t)\leftrightarrow\dfrac{1}{s+a},\ \sigma<-a$.
- ROC $j\omega$ eksenini içeriyorsa Fourier dönüşümü $X(s)|_{s=j\omega}$'dır ve sistem BIBO kararlıdır.
- Sağ taraflı: ROC en büyük kutbun sağında. Sol taraflı: ROC en küçük kutbun solunda. ROC kutup içermez.
- $\mathcal{L}\{t^n\}=n!/s^{n+1}$, $\mathcal{L}\{e^{at}\}=1/(s-a)$, $\mathcal{L}\{\sin at\}=a/(s^2+a^2)$, $\mathcal{L}\{\cos at\}=s/(s^2+a^2)$, $\mathcal{L}\{\delta\}=1$.
- $e^{at}x(t)\leftrightarrow X(s-a)$; $t^n x(t)\leftrightarrow(-1)^n X^{(n)}(s)$; $x(t-c)\leftrightarrow e^{-cs}X(s)$.
- Örnekler: $\mathcal{L}\{e^{3t}t^3\}=\dfrac{6}{(s-3)^4}$; $\mathcal{L}\{t\sin 2t\}=\dfrac{4s}{(s^2+4)^2}$; $\mathcal{L}^{-1}\Big\{\dfrac{2s-3}{s^2+3s+2}\Big\}=7e^{-2t}-5e^{-t}$ (sağ taraflı).
- $Y(s)=H(s)X(s)$; $H(s)=Y(s)/X(s)$ diferansiyel denklemden doğrudan okunur.
- Sıfır giriş çözümü başlangıç koşulundan, sıfır durum çözümü girişten gelir; toplamları tam yanıttır.

## Detaylı Açıklamalar

- **Neden Laplace?** $e^{5t}u(t)$ gibi zamanla büyüyen bir işaretin altındaki alan sonsuzdur; Fourier integrali $\dfrac{e^{(5-j\omega)t}}{5-j\omega}\Big|_0^\infty$ sonsuz verir. Laplace dönüşümü üstele $e^{-\sigma t}$ gibi ek bir sönüm çarpanı ekler: $e^{-st}=e^{-\sigma t}e^{-j\omega t}$. Uygun $\sigma$ seçilirse integral yakınsar. Hangi $\sigma$ değerlerinde yakınsadığı ROC'u verir. $\sigma=0$ seçilebiliyorsa (ROC $j\omega$ eksenini içeriyorsa) Laplace dönüşümü Fourier dönüşümüne indirgenir; bu yüzden Fourier, Laplace'ın özel halidir.

- **ROC'un türetilmesi:** $e^{-bt}u(t)$ için integral $\dfrac{-1}{s+b}\big[e^{-(s+b)t}\big]_0^\infty$ olur. Üst sınırda $e^{-(s+b)\infty}$'un sıfıra gitmesi için üsteki gerçel kısım pozitif olmalıdır: $\sigma+b>0$. Alt sınır $e^0=1$ verir, sonuç $\dfrac{1}{s+b}$ olur (ekrandan, 00:25:00). Sol taraflı $-e^{-at}u(-t)$ için integral $-\infty$ ile $0$ arasındadır; bu kez alt sınırdaki terimin sıfıra gitmesi için $\sigma+a<0$ gerekir ve sonuç yine $\dfrac{1}{s+a}$ çıkar (ekrandan, 00:35:00). $s$ düzleminde birincide ROC kutbun sağındaki yarı düzlem, ikincide solundaki yarı düzlemdir.

- **Kutup–sıfır diyagramı:** $x(t)=3e^{-2t}u(t)-2e^{-t}u(t)$ iki sağ taraflı terimden oluşur. Her terimin ROC'u $\sigma>-2$ ve $\sigma>-1$'dir; ortak bölge $\sigma>-1$, yani en büyük kutbun sağıdır. Ortak payda alınınca $X(s)=\dfrac{3(s+1)-2(s+2)}{(s+2)(s+1)}=\dfrac{s-1}{(s+2)(s+1)}$ bulunur: $s=1$'de bir sıfır, $-1$ ve $-2$'de kutuplar vardır. ROC sıfırı içerebilir ama kutup içeremez (ekrandan, 00:45:00).

- **Özelliklerle dönüşüm türetme:** $\mathcal{L}\{e^{at}t\}$ için önce $\mathcal{L}\{t\}=1/s^2$ bulunur, sonra $e^{at}$ ile çarpma nedeniyle $s$ yerine $s-a$ yazılır: $\dfrac{1}{(s-a)^2}$. Aynı yolla $\mathcal{L}\{e^{3t}t^3\}=\dfrac{3!}{(s-3)^4}=\dfrac{6}{(s-3)^4}$, $\mathcal{L}\{e^{at}\sin at\}=\dfrac{a}{(s-a)^2+a^2}$, $\mathcal{L}\{e^{at}\cos at\}=\dfrac{s-a}{(s-a)^2+a^2}$. $\mathcal{L}\{t\sin 2t\}$ için $\sin 2t\leftrightarrow\dfrac{2}{s^2+4}$ alınır, birinci türevi $\dfrac{-4s}{(s^2+4)^2}$ olur, $(-1)^1$ ile çarpılınca $\dfrac{4s}{(s^2+4)^2}$ elde edilir (ekrandan, 01:05:00).

- **Ters dönüşümde tabloyu tersten okumak:** $\dfrac{1}{s^3}\to\dfrac{t^2}{2!}$, $\dfrac{4}{s^6}\to\dfrac{4t^5}{5!}$, $\dfrac{1}{s+5}\to e^{-5t}$, $\dfrac{1}{s^2+25}\to\dfrac{\sin 5t}{5}$, $\dfrac{s}{s^2+7}\to\cos\sqrt7\,t$, $\dfrac{1}{(s-3)^2}\to te^{3t}$, $\dfrac{2}{(s+4)^2}\to 2te^{-4t}$, $\dfrac{1}{(s+2)^3}\to\dfrac{t^2}{2!}e^{-2t}$, $\dfrac{s+1}{(s+1)^2+7}\to e^{-t}\cos\sqrt7\,t$ (ekrandan, 01:25:00). Paydaki sabit ile paydadaki sabitin uyumuna bakılır; uymuyorsa eksik çarpan dışarı alınır.

- **Basit kesirler:** $\dfrac{2s-3}{s^2+3s+2}=\dfrac{A}{s+2}+\dfrac{B}{s+1}$. $s=-1$ konunca $B=-5$, $s=-2$ konunca $A=7$ bulunur; sonuç $7e^{-2t}-5e^{-t}$ olur (sağ taraflı varsayımıyla).

- **Diferansiyel denklem:** $y'+ay=bx$ denkleminin Laplace dönüşümü $[sY(s)-y(0^-)]+aY(s)=bX(s)$ olur. $Y(s)$ yalnız bırakılınca $Y(s)=\dfrac{y(0^-)}{s+a}+\dfrac{b}{s+a}X(s)$ çıkar. $s+a$ karakteristik polinomdur ve iki parçada da görünür (ekrandan, 00:55:00). RC devresinde $a=b=1/RC$, $x(t)=u(t)$ ($X(s)=1/s$) için sıfır giriş kısmı $y(0^-)e^{-t/RC}u(t)$, sıfır durum kısmı $\dfrac{1/RC}{s(s+1/RC)}=\dfrac1s-\dfrac{1}{s+1/RC}$'den $\big[1-e^{-t/RC}\big]u(t)$'dir. $t=0$'da $0$, $t\to\infty$'da $1$ olur (ekrandan, 01:30:00).

- **ROC'a göre ters dönüşüm:** $X(s)=\dfrac{4}{s+3}-\dfrac{10}{s-6}$ için kutuplar $-3$ ve $6$'dır. $-3<\sigma<6$ ise $x(t)=4e^{-3t}u(t)+10e^{6t}u(-t)$; $\sigma>6$ ise $x(t)=4e^{-3t}u(t)-10e^{6t}u(t)$; $\sigma<-3$ ise $x(t)=-4e^{-3t}u(-t)+10e^{6t}u(-t)$ (ekrandan, 01:55:00).

- **Karmaşık köklerde tam kare:** $G(s)=\dfrac{s}{(s-3)(s^2-4s+5)}$, $\sigma<2$ için basit kesirler $\dfrac{3/2}{s-3}-\dfrac{3}{2}\cdot\dfrac{s-5/3}{(s-2)^2+1}$ verir. $\dfrac{s-5/3}{(s-2)^2+1}=\dfrac{s-2}{(s-2)^2+1}+\dfrac{1/3}{(s-2)^2+1}$ yazılınca kosinüs ve sinüs terimleri $e^{2t}$ ile kaydırılmış olarak görünür. $\sigma<2$ olduğundan bütün terimler sol taraflıdır: $g(t)=\Big[-\tfrac32e^{3t}+\tfrac32e^{2t}\cos t+\tfrac12e^{2t}\sin t\Big]u(-t)$ (ekrandan, 02:00:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
