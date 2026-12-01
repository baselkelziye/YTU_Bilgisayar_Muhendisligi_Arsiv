# Ders 11 Çalışma Özeti

## Genel Konular

- Yakınsama bölgesi (ROC) örneği: $x[n]=2^n u[n]$
  - Z dönüşümünde $z=r\,e^{j\Omega}$ yazılır. $r$ çarpanı, Fourier dönüşümü olmayan işaretlerin de dönüşümünün alınabilmesini sağlar (ekrandan, 00:20:00).
  - $\sum_{n=-\infty}^{\infty}\left|2^n u[n]\,r^{-n}\right| = \sum_{n=0}^{\infty}2^n r^{-n} = \sum_{n=0}^{\infty}\left(2r^{-1}\right)^n$ toplamı $\left|2r^{-1}\right|<1$ iken sonludur. Buradan $\left|2/r\right|<1 \Rightarrow r>2$, yani ROC: $|z|>2$ (ekrandan, 00:20:00).
  - Fourier dönüşümünde $r=1$ alınır; bu durumda toplam $1+2+4+\dots$ olur ve sonsuza gider. Bu yüzden işaretin Fourier dönüşümü yoktur, Z dönüşümü vardır.
  - Toplam açık yazılırsa $1+2r^{-1}+(2r^{-1})^2+\dots$ olur. Bu sonsuz seri yalnız belli $r$ değerleri için sonludur; ROC bu aralıktır.
- Dönüşüm ve ROC birlikte verilir
  - Hem Laplace hem Z dönüşümünde sonuç, dönüşüm ifadesi ve yanında ROC'tan oluşur. Ters dönüşüm ancak ikisi birlikte bilinirse tek anlamlı olur.
  - Farklı iki işaretin Z dönüşümü cebirsel olarak aynı çıkabilir (örneğin $\frac{z}{z-1}$). Hangisinin dönüşümü olduğunu ROC belirler.
- Dönem tekrarı: ayrık zamanlı işaretlerin frekans düzleminde analizi
  - Dönemin amacı, işaretleri yalnız zaman düzleminde değil farklı düzlemlerde (frekans, $s$, $z$) incelemekti.
  - Bu konular sayısal işaret işleme, haberleşme sistemleri ve kontrol sistemleri derslerinde yeniden karşılaşılan temellerdir.
- Z dönüşümü DTFT'nin genelleştirilmesidir
  - $z=r\,e^{j\Omega}$ karmaşık değişkeni sayesinde değişken dönüşümüyle işlem kolaylaşır.
  - Kullanılan kitapta Z düzlemindeki $H(z)$ için "sistem fonksiyonu", Laplace'taki $H(s)$ için "transfer fonksiyonu" deniyor; iki ad da kullanılabilir. Frekans yanıtı ise ayrı bir kavramdır.
- Fark denklemleri
  - Sürekli zamandaki diferansiyel denklemlerin ayrık karşılığı fark denklemleridir (difference equation). Z dönüşümüyle çözümleri kolaylaşır.
  - Gecikme ($z^{-1}$) blokları, katsayılarla çarpma ve toplama/fark alma ile kurulan bir sistemin zaman düzleminde analizi zordur; Z düzleminde kolaydır.
- Ters Z dönüşümü
  - Tanımı bir kontur integralidir; doğrudan hesaplanması zordur. Pratikte Z dönüşümü çiftleri (tablo) ve basit kesirlere ayırma kullanılır.
- Sağ ve sol taraflı işaretler (ekrandan, 00:25:00)
  - Sağ taraflı işaret: $n<n_0$ için $x_r[n]=0$. Sol taraflı işaret: $n>n_0$ için $x_l[n]=0$.
  - Genelde $u[n]$ ve $u[-n-1]$ ile ifade edilirler.
  - Sonlu uzunluktaki bir işarette (örneğin $-12\le n\le 12$) sonsuza giden toplam olmadığı için yakınsama sorunu çıkmaz.
- Z dönüşümü özellikleri (ekrandan, 00:30:00)
  - Doğrusallık, zamanda kaydırma ($z^{-n_0}$ çarpanı), Z düzleminde ölçekleme ($\alpha^n g[n]\leftrightarrow G(z/\alpha)$, ROC $|\alpha|$ ile ölçeklenir), zamanda ters çevirme ($g[-n]\leftrightarrow G(z^{-1})$), zamanda genişletme ($g[n/k]\leftrightarrow G(z^k)$), Z düzleminde türev ($-n\,g[n]\leftrightarrow z\frac{dG(z)}{dz}$).
  - Konvolüsyon: $g[n]*h[n]\leftrightarrow H(z)G(z)$.
  - Birinci geri fark: $g[n]-g[n-1]\leftrightarrow(1-z^{-1})G(z)$, ROC $\supseteq$ ROC$_G\cap|z|>0$.
  - Birikim (accumulation): $\sum_{m=-\infty}^{n}g[m]\leftrightarrow\frac{z}{z-1}G(z)$, ROC $\supseteq$ ROC$_G\cap|z|>1$.
  - Başlangıç değer teoremi: $n<0$ için $g[n]=0$ ise $g[0]=\lim_{z\to\infty}G(z)$.
  - Son değer teoremi: $n<0$ için $g[n]=0$ ve $\lim_{n\to\infty}g[n]$ varsa $\lim_{n\to\infty}g[n]=\lim_{z\to1}(z-1)G(z)$.
- Ters dönüşüm yöntemleri ve örnek (ekrandan, 00:35:00)
  - Polinom bölmesi (sentetik bölme) mümkündür ama zahmetlidir. Basit kesirlere ayırma (partial fraction expansion) tercih edilir.
  - Basit kesirlere ayırmadan önce $z$ çarpanlarından biri paydaya alınır ($X(z)/z$ ayrıştırılır), sonra $z$ geri çarpılır. Böylece $\frac{z}{z-p}$ biçimli terimler elde edilir.
  - $K\frac{z}{z-p}\leftrightarrow K\,p^n u[n]$ ($|z|>|p|$).
  - Örnek: $X(z)=\frac{z}{z-0.5}-\frac{z}{z+2}$, $|z|>2$ için $x[n]=\left[(0.5)^n-(-2)^n\right]u[n]$.
- Sıfır-kutup diyagramı
  - Pay sıfıra eşitlenerek sıfırlar, payda sıfıra eşitlenerek kutuplar bulunur.
- Tek taraflı (unilateral) Z dönüşümü
  - Toplam $-\infty$'dan $\infty$'a değil, $0$'dan $\infty$'a alınır. Laplace'taki tek taraflı dönüşümün karşılığıdır.
  - Başlangıç koşulları verilen fark denklemlerinin çözümünde kullanılır; kaydırma özelliğinde başlangıç değerleri çıkarılır (Laplace'ta $sY(s)-y(0)$ gibi).

## Hocanın Özellikle Vurguladığı Kısımlar

- Dönüşüm tek başına yetmez, ROC ile birlikte verilir
  - Aynı cebirsel ifade farklı ROC ile farklı işaretlere karşılık gelir; ters dönüşümü tek anlamlı yapan ROC'tur.
- $r$ çarpanının rolü
  - Fourier dönüşümünde $e^{j\Omega}$ ile çarpmak $2^n$ gibi büyüyen işaretlerde toplamı sonsuza götürür. $r^{-n}$ çarpanı uygun $r$ değerlerinde toplamı sonlu yapar.
- $n$ ile çarpım için ezber gerekmez
  - Z düzleminde türev almak zamanda $n$ ile (işaretiyle $-n$ ile) çarpmaya karşılık gelir. Sinüs/kosinüs çiftleri üzerinde fazla durulmasına gerek olmadığını söyledi.
- Ters dönüşümde basit kesirler
  - Polinom bölmesi yerine basit kesirlere ayırma önerildi; önce $X(z)/z$ ayrıştırılmalı.
- Başlangıç ve son değer teoremleri
  - Ters dönüşüm almadan, doğrudan $G(z)$ (ya da $Y(s)$) üzerinden $g[0]$ ve $g[\infty]$ bulunur.

## Kısa Tekrar Notları

- $z=r\,e^{j\Omega}$; ROC, $\sum|x[n]|r^{-n}<\infty$ olan $r$ değerleridir.
- $2^n u[n]$: Fourier dönüşümü yok, Z dönüşümü var, ROC $|z|>2$.
- Sağ taraflı işaretin ROC'u bir çemberin dışı, sol taraflınınki içi, iki taraflınınki halkadır.
- Z dönüşümü DTFT'nin genelleştirilmesidir; $r=1$ birim çember DTFT'yi verir.
- $\alpha^n g[n]\leftrightarrow G(z/\alpha)$; $g[-n]\leftrightarrow G(z^{-1})$; $g[n-n_0]\leftrightarrow z^{-n_0}G(z)$.
- Birinci geri fark $(1-z^{-1})G(z)$; birikim $\frac{z}{z-1}G(z)$.
- $g[0]=\lim_{z\to\infty}G(z)$; $g[\infty]=\lim_{z\to1}(z-1)G(z)$.
- Ters dönüşüm: $X(z)/z$'yi basit kesirlere ayır, $z$ ile geri çarp, $\frac{z}{z-p}\leftrightarrow p^n u[n]$ çiftini kullan.
- Tek taraflı Z dönüşümü başlangıç koşullu fark denklemleri içindir.

## Detaylı Açıklamalar

Dersin ilk bölümünde $x[n]=2^n u[n]$ işaretinin yakınsama bölgesi bulundu (ekrandan, 00:20:00). Z dönüşümünde $z=r\,e^{j\Omega}$ olduğundan dönüşüm toplamının mutlak yakınsaklığı $\sum_{n=0}^{\infty}2^n r^{-n}=\sum_{n=0}^{\infty}(2r^{-1})^n$ toplamına bağlıdır. Bu geometrik seri ancak $|2r^{-1}|<1$, yani $r>2$ olduğunda sonludur. Dolayısıyla ROC $|z|>2$'dir: Z düzleminde yarıçapı 2 olan çemberin dışı. Fourier dönüşümünde $r=1$ alındığından (birim çember ROC içinde olmadığından) bu işaretin Fourier dönüşümü yoktur. $r$ çarpanı işareti bir anlamda değiştirir, ama uygun $r$ değerlerinde toplamı sonlu hale getirir. Hoca bunu Laplace dönüşümüyle de ilişkilendirdi: iki dönüşümde de sonuç, ifade ile ROC'un birlikte verilmesidir ve ters dönüşüm ancak böyle mümkün olur.

Ardından dönem boyunca görülen konuların kısa bir tekrarı yapıldı. Z dönüşümü, DTFT'nin $e^{j\Omega}$ yerine $r\,e^{j\Omega}$ kullanılarak genelleştirilmesidir. Fark denklemleriyle tanımlanan sistemlerde (gecikme blokları, katsayılarla çarpma ve toplama) zaman düzleminde analiz zordur; Z dönüşümü alınınca cebirsel bir probleme dönüşür. Ters Z dönüşümünün tanımı bir kontur integralidir, ancak bunun yerine dönüşüm çiftleri ve basit kesirler kullanılır.

Sağ taraflı işaret $n<n_0$ için sıfır, sol taraflı işaret $n>n_0$ için sıfır olan işarettir (ekrandan, 00:25:00). Aynı cebirsel dönüşüme sahip iki işaret (örneğin $u[n]$ ve $-u[-n-1]$, ikisi de $\frac{z}{z-1}$) ancak ROC ile ayırt edilir.

Özellikler slaytında (ekrandan, 00:30:00) konvolüsyon, birinci geri fark, birikim, başlangıç değer ve son değer teoremleri gösterildi. Birinci geri farkın dönüşümü, $G(z)$ ve $z^{-1}G(z)$ terimlerinden $G(z)$ ortak paranteze alınarak doğrudan $(1-z^{-1})G(z)$ olarak bulunur. Başlangıç ve son değer teoremleri için hoca $y(t)=10e^{-5t}u(t)$ örneğini verdi: $t=0$'da değer $10$, $t\to\infty$'da $0$'dır; işaret 10'dan başlayıp azalarak sıfıra gider. Aynı mantık ayrık zamanlı $y[n]=10e^{-5n}u[n]$ için de geçerlidir; elimizde yalnız $Y(z)$ (ya da Laplace'ta $Y(s)$) varsa ters dönüşüm almadan bu değerler bulunabilir.

Ters dönüşüm örneğinde (ekrandan, 00:35:00) $X(z)=\frac{z}{z-0.5}-\frac{z}{z+2}$ verilir. $|z|>2$ ise iki terim de sağ taraflıdır ve $\alpha^n u[n]\leftrightarrow\frac{z}{z-\alpha}=\frac{1}{1-\alpha z^{-1}}$, $|z|>|\alpha|$ çifti kullanılarak $x[n]=\left[(0.5)^n-(-2)^n\right]u[n]$ bulunur. ROC $0.5<|z|<2$ halkası olursa $0.5$ kutbuna ait terim sağ taraflı, $-2$ kutbuna ait terim sol taraflı olur ve işaret iki taraflıdır; ROC $|z|<0.5$ ise iki terim de sol taraflıdır ve önlerine eksi işareti gelir. <!-- BELİRSİZ: Halka ve iç bölge durumlarının slayttaki tam ifadeleri karede görünmüyor; aşağıdaki sonuçlar altyazıdaki anlatıma göre kurulup python ile doğrulandı. --> Bu iki durumun sonucu sırasıyla $x[n]=(0.5)^n u[n]+(-2)^n u[-n-1]$ ve $x[n]=\left[-(0.5)^n+(-2)^n\right]u[-n-1]$'dir.

Son olarak tek taraflı Z dönüşümüne değinildi. Toplam $0$'dan başlatılınca, Laplace'taki $sY(s)-y(0)$ gibi, kaydırma özelliğinde başlangıç koşulları ortaya çıkar. Bu, başlangıç koşulları verilen fark denklemlerinin çözümünde kullanılır. Slayttaki örnekte $Y(z)$ basit kesirlere ayrılarak $(1/4)^n$, $(1/2)^n$ ve $(2/3)^n$ terimlerini içeren sağ taraflı bir çözüm elde edildi. <!-- BELİRSİZ: Tek taraflı Z dönüşümü örneğinin fark denklemi, başlangıç koşulları ve katsayıları (altyazıda "16/3" geçiyor) karede görünmüyor. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
