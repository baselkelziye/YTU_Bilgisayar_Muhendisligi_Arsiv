# Ders 5 Çalışma Özeti

## Genel Konular

- Asıl ders yaklaşık 00:11'de başlar. Kaydın başı bekleme kısmıdır. 01:03 ile 01:12 arası aradır.
- Frekans düzlemindeki dönüşümlerin genel tablosu
  - Sürekli zamanda periyodik işaretler için Fourier serisi, periyodik olmayanlar için Fourier dönüşümü kullanılır. Fourier dönüşümü yakınsamadığında Laplace dönüşümü devreye girer.
  - Ayrık zamanda bunların karşılığı ayrık zamanlı Fourier dönüşümü (DTFT) ve Z dönüşümüdür.
  - Gösterimler: $h(t)$ ve $h[n]$ dürtü yanıtı, $H(\omega)$ ve $H(\Omega)$ frekans yanıtı, $H(s)$ ve $H(z)$ transfer (sistem) fonksiyonu.
- Ayrık zamanlı Fourier dönüşümü (DTFT) (ekrandan, 00:20:00)
  - Dönüşüm: $X(\Omega)=\sum_{n=-\infty}^{\infty} x[n]\,e^{-j\Omega n}$
  - Ters dönüşüm: $x[n]=\frac{1}{2\pi}\int_{2\pi} X(\Omega)\,e^{j\Omega n}\,d\Omega$
  - Örnekler: $\delta[n]\rightarrow 1$; $u[n]$; $a^n u[n]\rightarrow \frac{1}{1-a e^{-j\Omega}}$ ($|a|<1$ şartıyla).
  - Toplam sonsuza gidiyorsa DTFT hesaplanamaz. Bu sorun Z dönüşümüne götürür.
- Z dönüşümünün tanımı (ekrandan, 00:25:00)
  - $X(z)=\sum_{n=-\infty}^{\infty} x[n]\,z^{-n}$, $z=r\,e^{j\Omega}$.
  - $r=1$ alınırsa Z dönüşümü DTFT'ye indirgenir.
  - Sık kullanılan geometrik seri: $\sum_{n=0}^{\infty} r^n=\frac{1}{1-r}$, $|r|<1$.
- $a^n u[n]$ ve $-a^n u[-n-1]$ örnekleri
  - $a^n u[n]\rightarrow \frac{1}{1-az^{-1}}=\frac{z}{z-a}$, ROC: $|z|>|a|$ (sağ taraflı).
  - Sol taraflı $a^n u[-n-1]$ işaretinden işaret farkı dışında aynı cebirsel ifade çıkar ($-\frac{z}{z-a}$), ama ROC $|z|<|a|$ olur. Yani $-a^nu[-n-1]$ ile $a^nu[n]$ aynı ifadeye sahiptir; işareti belirleyen şey ROC'tur.
  - <!-- BELİRSİZ: Derste sol taraflı örneğin son adımları altyazıda bozuk; sonuç ders sonrası standart çiftle yazıldı. -->
- Yakınsama bölgesi (ROC) kuralları (ekrandan, 00:40:00)
  - Sağ taraflı dizilerde ROC en büyük kutbun tanımladığı çemberin dışındadır.
  - Sol taraflı dizilerde ROC en küçük kutbun tanımladığı çemberin içindedir.
  - İki taraflı dizilerde ROC iki çember arasında incelenir.
  - ROC birim çemberi içeriyorsa sistem kararlıdır. Sağ taraflı (nedensel) sistemlerde bütün kutuplar birim çemberin içindeyse sistem BIBO kararlıdır.
- Gecikme özelliği ve polinom gösterimi (ekrandan, 01:00:00)
  - $x[n-n_0]\leftrightarrow z^{-n_0}X(z)$; $\delta[n-1]\rightarrow z^{-1}$, $\delta[n+2]\rightarrow z^{2}$.
  - Sonlu bir dizi Z dönüşümünde $z^{-1}$'in polinomu olur.
- Konvolüsyon özelliği (ekrandan, 00:45:00 ve 01:50:00)
  - $y[n]=h[n]*x[n]\leftrightarrow Y(z)=H(z)X(z)$.
  - Örnek: $x[n]=[1,1]$, $h[n]=[2,3]$ için $Y(z)=(1+z^{-1})(2+3z^{-1})=2+5z^{-1}+3z^{-2}$, yani $y[n]=[2,5,3]$.
  - Kaskad sistemlerde eşdeğer sistem fonksiyonu çarpımdır: $H(z)=H_1(z)H_2(z)$.
- Kuvvet serisiyle ters dönüşüm (ekrandan, 00:55:00)
  - $X(z)=\frac{1}{z+1.2}=z^{-1}(1+1.2z^{-1})^{-1}=z^{-1}-1.2z^{-2}+1.44z^{-3}-1.728z^{-4}+\cdots$
  - $x[n]$ değerleri $n=0$'dan başlayarak: $0,\ 1,\ -1.2,\ 1.44,\ -1.728,\ \dots$
- $H(z)$, frekans yanıtı ve sıfır-kutup diyagramı (ekrandan, 01:15:00)
  - $z=e^{j\hat\omega}$ konulunca $H(z)$'den frekans yanıtı $H(e^{j\hat\omega})$ elde edilir. Katsayılar aynı kalır.
  - $\hat\omega=0\Rightarrow z=1$; $\hat\omega=\pm\pi\Rightarrow z=-1$; $\hat\omega=\pi/2\Rightarrow z=j$.
- Ortalama filtresi ve geri beslemeli fark denklemi (ekrandan, 01:20:00)
  - $\tfrac13[1,1,1]$ filtresi keskin noktaları yumuşatır. Örnek: $1\cdot\tfrac13+2\cdot\tfrac13+3\cdot\tfrac13=2$.
  - $y[n]=a_1 y[n-1]+b_0x[n]+b_1x[n-1]$ (IIR): $H(z)=\frac{b_0+b_1z^{-1}}{1-a_1z^{-1}}$, kutup $a_1$, sıfır $-b_1/b_0$.
  - $h[n]=b_0a_1^n u[n]+b_1a_1^{n-1}u[n-1]$.
  - MATLAB örneği: $y[n]=0.8y[n-1]+3x[n]-2x[n-1]$, $H(z)=\frac{3-2z^{-1}}{1-0.8z^{-1}}$.
- Temel Z dönüşümü çiftleri (ekrandan, 01:25:00)
  - $\delta[n]\rightarrow 1$; $u[n]\rightarrow \frac{1}{1-z^{-1}}=\frac{z}{z-1}$; $\delta[n-m]\rightarrow z^{-m}$.
  - $a^n u[n]\rightarrow \frac{1}{1-az^{-1}}=\frac{z}{z-a}$, $|z|>|a|$.
  - $n\,a^n u[n]\rightarrow \frac{az^{-1}}{(1-az^{-1})^2}$, $|z|>|a|$.
  - $\cos(\omega_0 n)u[n]\rightarrow \frac{1-\cos\omega_0\, z^{-1}}{1-2\cos\omega_0\, z^{-1}+z^{-2}}$.
- Basit kesirlerle ters dönüşüm, fark denklemi, sıfır-kutup örneği
  - $\frac{1}{1-\frac14 z^{-1}}+\frac{2}{1-\frac13 z^{-1}}$, $|z|>\frac13$ $\Rightarrow x[n]=\left(\frac14\right)^n u[n]+2\left(\frac13\right)^n u[n]$.
  - $y[n]-\frac12y[n-1]=x[n]+\frac13x[n-1]$: $H(z)=\frac{1+\frac13z^{-1}}{1-\frac12z^{-1}}$, $h[n]=\left(\frac12\right)^n u[n]+\frac13\left(\frac12\right)^{n-1}u[n-1]$.
  - $x[n]=7\left(\frac13\right)^n u[n]-6\left(\frac12\right)^n u[n]$: $X(z)=\frac{z(z-\frac32)}{(z-\frac13)(z-\frac12)}$, kutuplar $\frac13,\frac12$, sıfırlar $0,\frac32$, ROC $|z|>\frac12$ (ekrandan, 01:40:00).
- Diğer özellikler
  - Zamanda fark: $x[n]-x[n-1]\leftrightarrow (1-z^{-1})X(z)$.
  - Z düzleminde türev: $n\,x[n]\leftrightarrow -z\frac{dX(z)}{dz}$.
  - Ölçekleme: $a^n x[n]\leftrightarrow X(z/a)$, ROC $|a|R$.
  - Zamanda genişletme: $x[n/m]\leftrightarrow X(z^m)$.
- Basamak yanıtı ve "pop quiz" (ekrandan, 01:45:00 ve 01:55:00)
  - $y[n]=a_1y[n-1]+b_0x[n]$, $x[n]=u[n]$ için $y[n]=b_0(1+a_1+\dots+a_1^n)$.
  - $H(z)=\frac{2+2z^{-1}}{1-0.8z^{-1}}$: kutup $0.8$, sıfır $-1$; $x[n]=\cos(0.25\pi n)$ için çıkış soruldu.

## Hocanın Özellikle Vurguladığı Kısımlar

- Z dönüşümü konvolüsyonu polinom çarpımına çevirir
  - Ayrık konvolüsyonda "ters çevir, kaydır, çarp, topla" işlemi yerine iki dizinin Z dönüşümleri çarpılır, sonra ters dönüşüm alınır. Kaskad sistemlerde de eşdeğer sistem çarpımla bulunur.
- ROC işareti belirler
  - Aynı $X(z)$ ifadesi sağ taraflı ya da sol taraflı işarete ait olabilir. Hangisi olduğunu ROC söyler.
- Kararlılık Z düzleminde kolay okunur
  - Zaman düzleminde BIBO kararlılığını göstermek zordur. Z düzleminde kutupların birim çemberin içinde olup olmadığına bakmak yeterlidir. Laplace'ta $j\omega$ ekseninin rolünü burada birim çember üstlenir.
- Sıfırları da göstermek gerekir
  - $\frac{1}{1-0.8z^{-1}}$ gibi bir ifadede sıfır ilk bakışta görünmez. Pay ve payda $z$ ile çarpılırsa $\frac{z}{z-0.8}$ elde edilir ve $z=0$'daki sıfır ortaya çıkar. Hoca, sıfır-kutup diyagramında yalnız kutbu gösterip sıfırı unutmanın sık yapılan bir hata olduğunu söyledi.
- Fark denkleminden $H(z)$ bulma ve ters dönüşüm önemli bir soru tipidir
  - Hoca bu tarz soruların karşınıza çıkabileceğini vurguladı. $z^{-1}$ çarpanı bir birim gecikme demektir; ters dönüşümde $u[n]$ yerine $u[n-1]$ yazılır.
- Temel dönüşüm çiftlerini bilmek yeterlidir
  - Ters Z dönüşümü integrali zordur. Bunun yerine tablo çiftleri ve basit kesirlere ayırma kullanılır.

## Kısa Tekrar Notları

- DTFT: $X(\Omega)=\sum x[n]e^{-j\Omega n}$; $2\pi$ periyotlu, ters dönüşüm $2\pi$ aralığında integral.
- Z dönüşümü: $X(z)=\sum x[n]z^{-n}$, $z=re^{j\Omega}$; $r=1$ ise DTFT.
- $a^nu[n]\leftrightarrow \frac{z}{z-a}$, $|z|>|a|$; $-a^nu[-n-1]\leftrightarrow \frac{z}{z-a}$, $|z|<|a|$.
- Sağ taraflı: en büyük kutbun dışı. Sol taraflı: en küçük kutbun içi. İki taraflı: halka.
- ROC birim çemberi içeriyorsa kararlı; nedensel sistemde tüm kutuplar birim çemberin içinde ise BIBO kararlı.
- Gecikme: $x[n-n_0]\leftrightarrow z^{-n_0}X(z)$.
- Konvolüsyon: $h*x\leftrightarrow H(z)X(z)$; $[1,1]*[2,3]=[2,5,3]$.
- $H(z)=Y(z)/X(z)$ sistem (transfer) fonksiyonudur; $z=e^{j\hat\omega}$ konunca frekans yanıtı olur.
- Birinci dereceden IIR: $H(z)=\frac{b_0+b_1z^{-1}}{1-a_1z^{-1}}$, kutup $a_1$, sıfır $-b_1/b_0$.
- $n\,x[n]\leftrightarrow -z\,dX/dz$; $a^nx[n]\leftrightarrow X(z/a)$; $x[n]-x[n-1]\leftrightarrow (1-z^{-1})X(z)$.

## Detaylı Açıklamalar

- **DTFT'den Z dönüşümüne.** Ayrık zamanlı Fourier dönüşümü, sürekli zamandaki Fourier dönüşümünün ayrık karşılığıdır: integral yerine toplam, $t$ yerine $n$, $\omega$ yerine $\Omega$ gelir. $\delta[n]$ için toplamda yalnız $n=0$ terimi kalır ve sonuç $1$ olur. $a^nu[n]$ için $\sum_{n=0}^{\infty}(ae^{-j\Omega})^n$ geometrik serisi $|a|<1$ ise $\frac{1}{1-ae^{-j\Omega}}$'ya yakınsar. $|a|\ge 1$ ise toplam sonsuza gider. Sürekli zamanda Laplace dönüşümü bu sorunu $e^{-\sigma t}$ çarpanıyla çözüyordu; ayrık zamanda aynı işi $z=re^{j\Omega}$ değişkeni yapar. $r$ bir ölçekleme katsayısıdır ve Z düzleminde bir çember tanımlar.

- **ROC nasıl bulunur?** $a^nu[n]$ için $\sum_{n\ge0}(az^{-1})^n$ yakınsaması $|az^{-1}|<1$, yani $|z|>|a|$ ister. $a^nu[-n-1]$ işaretinde toplam $n=-\infty$'dan $-1$'e gider. $n\to -n$ dönüşümüyle $\sum_{n=1}^{\infty}(a^{-1}z)^n=\sum_{n=0}^{\infty}(a^{-1}z)^n-1$ elde edilir. Bu da $|z|<|a|$ şartıyla $\frac{1}{1-a^{-1}z}-1=\frac{-z}{z-a}$ olur. Yani sol taraflı işaretin dönüşümü $-\frac{z}{z-a}$ (aynı ifade, ters işaret ile) ve ROC kutbun içidir. Hoca bu farkı birim çember üzerinde kutbun içini ve dışını taratarak gösterdi.

- **Konvolüsyonun polinom çarpımıyla yapılması (ekrandan, 00:45:00).** $x[n]=\delta[n]+\delta[n-1]$ ve $h[n]=2\delta[n]+3\delta[n-1]$ için $X(z)=1+z^{-1}$, $H(z)=2+3z^{-1}$. Çarpım $2+3z^{-1}+2z^{-1}+3z^{-2}=2+5z^{-1}+3z^{-2}$'dir. Ters dönüşüm $y[n]=2\delta[n]+5\delta[n-1]+3\delta[n-2]$ verir. Aynı sonuç zaman düzleminde kaydırmalı konvolüsyonla da bulunur (python `numpy.convolve` ile $[2,5,3]$ doğrulandı).

- **Basit kesirlerle ters dönüşüm.** Paydası $(1-\frac14z^{-1})(1-\frac13z^{-1})$ olan bir $X(z)$, $\frac{A}{1-\frac14z^{-1}}+\frac{B}{1-\frac13z^{-1}}$ biçiminde ayrılır. Derste $A=1$, $B=2$ bulundu. ROC $|z|>\frac13$ olduğundan iki terim de sağ taraflıdır ve $x[n]=(\frac14)^nu[n]+2(\frac13)^nu[n]$ olur.

- **Fark denkleminden $H(z)$.** $y[n]-\frac12y[n-1]=x[n]+\frac13x[n-1]$ denkleminin her terimine Z dönüşümü uygulanır: $Y(z)(1-\frac12z^{-1})=X(z)(1+\frac13z^{-1})$. Oran $H(z)=\frac{1+\frac13z^{-1}}{1-\frac12z^{-1}}$'dir. İki parçaya ayrılırsa $\frac{1}{1-\frac12z^{-1}}\rightarrow(\frac12)^nu[n]$ ve $\frac{\frac13z^{-1}}{1-\frac12z^{-1}}\rightarrow\frac13(\frac12)^{n-1}u[n-1]$ olur. Toplam dürtü yanıtını verir (ilk değerler $1,\ 0.8\overline{3},\ 0.41\overline{6},\dots$; python ile fark denklemi çözülerek doğrulandı).

- **Sıfır-kutup örneği (ekrandan, 01:40:00).** $x[n]=7(\frac13)^nu[n]-6(\frac12)^nu[n]$ için $X(z)=\frac{7z}{z-\frac13}-\frac{6z}{z-\frac12}=\frac{z\left[7(z-\frac12)-6(z-\frac13)\right]}{(z-\frac13)(z-\frac12)}=\frac{z(z-\frac32)}{(z-\frac13)(z-\frac12)}$. Kutuplar $\frac13$ ve $\frac12$, sıfırlar $0$ ve $\frac32$'dir. İki terim de sağ taraflı olduğundan ROC en büyük kutbun dışıdır: $|z|>\frac12$. ROC birim çemberi içerir; bu dizi bir sistemin dürtü yanıtı olsaydı sistem kararlı olurdu.

- **Frekans yanıtı ve birim çember.** $H(z)$ bulunduktan sonra $z=e^{j\hat\omega}$ konulur. $\hat\omega=0$ birim çemberde $z=1$'e, $\hat\omega=\pm\pi$ ise $z=-1$'e karşılık gelir. $|H(e^{j\hat\omega})|^2$ alınarak genlik spektrumu çizilir. Kutba yakın frekanslarda yanıt büyür, sıfıra yakın frekanslarda küçülür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
