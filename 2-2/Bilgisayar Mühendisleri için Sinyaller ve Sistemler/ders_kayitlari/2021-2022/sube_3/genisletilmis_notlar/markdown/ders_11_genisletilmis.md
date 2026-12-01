# Ders 11 Genişletilmiş Notu: Z Dönüşümünde Yakınsama Bölgesi ve Dönem Sonu Tekrarı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Yakınsama bölgesi örneği: $2^n u[n]$
- 2. Dönemin genel çerçevesi
- 3. Z dönüşümü, sistem fonksiyonu ve fark denklemleri
- 4. Ters Z dönüşümü ve Z dönüşümünün varlığı
- 5. Z dönüşümünün özellikleri
- 6. Ters Z dönüşümü yöntemleri ve örnekler
- 7. Tek taraflı Z dönüşümü ve fark denklemleri
- Örnek Sorular

## 1. Yakınsama bölgesi örneği: $2^n u[n]$

Ders, bir önceki bölümde basit işaretler için konuşulan yakınsama bölgesi (ROC, region of convergence) kavramına bir örnek daha eklenerek başladı. İncelenen işaret

$$x[n]=2^n u[n]$$

ve soru, bu işaretin ROC'unun ne olduğuydu (ekrandan, 00:20:00).

Z dönüşümünde $z$ karmaşık değişkeni kutupsal biçimde

$$z=r\,e^{j\Omega}$$

olarak yazılır. Dönüşüm toplamının yakınsaması $e^{j\Omega}$ çarpanına değil, yalnız $r$'ye bağlıdır; çünkü $|e^{j\Omega}|=1$'dir. Bu yüzden toplamda $z^{-n}$ yerine doğrudan $r^{-n}$ yazılarak mutlak toplanabilirlik incelenir:

$$\sum_{n=-\infty}^{\infty}\left|2^n u[n]\,r^{-n}\right|=\sum_{n=0}^{\infty}2^n r^{-n}=\sum_{n=0}^{\infty}\left(2r^{-1}\right)^n$$

$u[n]$ nedeniyle toplam $n=0$'dan başlar ve iki üs aynı $n$ parantezine alınır (ekrandan, 00:20:00).

Bu bir geometrik seridir. Açık yazılırsa

$$1+2r^{-1}+\left(2r^{-1}\right)^2+\left(2r^{-1}\right)^3+\dots$$

olur ve sonsuza kadar sürer. Ancak $|2r^{-1}|<1$ olduğunda toplam sonludur. Buradan

$$\left|\frac{2}{r}\right|<1\quad\Rightarrow\quad r>2$$

elde edilir. Z düzleminde bu, $|z|>2$ bölgesidir: yarıçapı 2 olan çemberin dışı. Bu bölge işaretin ROC'udur (ekrandan, 00:20:00).

Hoca burada Fourier dönüşümüyle karşılaştırma yaptı. Fourier dönüşümünde yalnız $e^{j\Omega}$ ile çarpılır, yani $r=1$ alınmış olur. Bu durumda toplam $1+2+4+\dots$ olur ve sonsuza gider: $2^n u[n]$ işaretinin Fourier dönüşümü yoktur. Z dönüşümünde eklenen $r$ sayısı sayesinde, uygun $r$ değerleri için toplam sonlu hale gelir ve dönüşüm vardır. $r^{-n}$ ile çarpmak işareti bir anlamda değiştirir; ama dönüşümün varlığı için gereken ön şart bu sayede elde edilir.

> **Hocanın vurgusu:** Hem Laplace hem Z dönüşümünde sonuç, dönüşüm ifadesi ile birlikte yakınsama bölgesidir. Ters dönüşüm ancak ikisi birlikte verildiğinde mümkün olur.

> **Ek bilgi (derste anlatılmadı):** Toplam kapalı biçimde $\sum_{n=0}^{\infty}(2z^{-1})^n=\frac{1}{1-2z^{-1}}=\frac{z}{z-2}$, $|z|>2$ olarak yazılır. Bu, $\alpha^n u[n]\leftrightarrow\frac{z}{z-\alpha}$ çiftinin $\alpha=2$ için halidir.

## 2. Dönemin genel çerçevesi

Bu örnekten sonra, hocanın PDF olarak paylaşacağını söylediği slaytlar üzerinden dönemin genel bir tekrarı yapıldı. Dönem boyunca ayrık zamanlı işaretler ve onların frekans düzleminde analizi konuşuldu. Dönemin başındaki hedef, işareti yalnız zaman düzleminde (ayrık zamanda $n$ düzleminde) değil, farklı düzlemlerde de analiz edebilmekti; çünkü her düzlemin kendine göre kolaylıkları vardır.

Hoca, bu dersin devamı niteliğindeki derslerde bu bilgilerin daha anlamlı hale geleceğini söyledi: sayısal işaret işleme, haberleşme alanında haberleşme sistemleri, kontrol alanında kontrol sistemleri gibi. Bilgisayar mühendisliği öğrencisi için en yakın bağlantı sayısal işaret işleme dersidir. Bazı kavramların şu an "bir yerlerde gördük" gibi soyut kalmasını normal buldu; her birinin karşılığı vardır ve bu sistemlerle çalışılacaksa yeniden karşılaşılacaktır.

## 3. Z dönüşümü, sistem fonksiyonu ve fark denklemleri

### 3.1 DTFT'nin genelleştirilmesi

Z dönüşümünün mantığı, ayrık zamanlı Fourier dönüşümünün (DTFT) genelleştirilmesidir. DTFT'deki $e^{j\Omega}$ terimi yerine karmaşık üstel bir bileşen olan $r\,e^{j\Omega}$ konur ve bu $z$ değişkeni olarak adlandırılır. Değişken dönüşümü sayesinde analiz çok daha rahat yapılır.

### 3.2 Transfer fonksiyonu ve sistem fonksiyonu

Hoca, kullanılan kitapta Z dönüşümündeki karşılığa "sistem fonksiyonu" dendiğini belirtti. Laplace dönüşümünde ise genelde "transfer fonksiyonu" denir. İki adın kullanılmasında sorun yoktur; yalnız frekans yanıtının (frequency response) bunlardan farklı bir kavram olduğunun bilinmesi gerekir.

> **Ek bilgi (derste anlatılmadı):** Kararlı bir sistemde ROC birim çemberi içerir ve frekans yanıtı, sistem fonksiyonunun birim çember üzerindeki değeridir: $H(e^{j\Omega})=H(z)\big|_{z=e^{j\Omega}}$.

### 3.3 Fark denklemleri

Sürekli zamanda sistemler diferansiyel denklemlerle tanımlanır; gerçek anlamda türev vardır (örneğin $y$'nin ikinci türevi). Ayrık zamanda bunun yerine fark denklemleri (difference equation) kullanılır. Fark denklemlerinin Z dönüşümü kolayca alınır ve bu sayede çözümleri çok kolaylaşır.

Slayttaki örnek sistemde çıkış şöyle oluşturuluyordu: giriş $X(z)$ bir katsayıyla ölçeklenir; ayrıca girişin bir gecikmiş hali ($z^{-1}$ ile çarpılmış), iki kez gecikmiş hali vb. alınır ve her biri bir katsayıyla çarpılır. Kaç gecikme varsa o kadar "yankı" oluşur. Bu gecikmeli terimler kimi zaman doğrudan eklenir, kimi zaman fark olarak (eksi işaretle) eklenir. Hoca, zaman düzleminde böyle bir sistemin analizinin oldukça güç olduğunu, Z dönüşümünün işi çok kolaylaştırdığını vurguladı. <!-- BELİRSİZ: Slayttaki blok diyagramın katsayıları ve yapısı ($a_0$, $b_0$ vb.) karede görünmüyor; altyazı bu kısımda bozuk. -->

## 4. Ters Z dönüşümü ve Z dönüşümünün varlığı

### 4.1 Ters dönüşümün kontur integrali

Ters Z dönüşümünün tanımı bir kontur integralidir. Hoca, bu integralin doğrudan $z$'ye göre integral almak gibi olmadığını, ek karmaşıklık içerdiği için ayrı yöntemler gerektirdiğini söyledi. Derste bu yol kullanılmaz; bunun yerine Z dönüşümü çiftleri kullanılarak işlem yapılır.

> **Ek bilgi (derste anlatılmadı):** Tanım $x[n]=\frac{1}{2\pi j}\oint_C X(z)\,z^{n-1}\,dz$ biçimindedir; $C$, ROC içinde orijini çevreleyen kapalı bir eğridir. Pratikte rezidü teoremiyle hesaplanır.

### 4.2 Varlık koşulu

Z dönüşümünün varlığı, dönüşüm toplamının sonucunun sonlu olmasına bağlıdır; bu koşul $|z|$'ye göre ifade edilir. Bu noktada sağ ve sol taraflı işaretler tanımlandı (ekrandan, 00:25:00):

- Sağ taraflı işaret $x_r[n]$: herhangi bir $n<n_0$ için $x_r[n]=0$.
- Sol taraflı işaret $x_l[n]$: herhangi bir $n>n_0$ için $x_l[n]=0$.

Slayttaki grafiklerde sağ taraflı işaret, sıfırın solunda tüm örnekleri sıfır olan ve sıfırdan sonra değer alan bir dizi; sol taraflı işaret ise belli bir noktadan sonra tüm örnekleri sıfır olan bir dizi olarak çizilmişti (ekrandan, 00:25:00).

Bu tür işaretler genelde $u[n]$ ve $u[-n-1]$ gibi basamak işaretleriyle ifade edilir. $u[-n]$ işareti $n\le 0$ bölgesini gösterir; $u[-n-1]$ ise bundan $n=0$ örneği de çıkarılmış hali, yani $n\le-1$ bölgesidir. Slaytlarda ayrıca belli bir $n_0$ noktasından itibaren başlayan (öne alınmış) üstel işaretler gibi başka sağ taraflı örnekler de vardı. Bu işaretlerin dönüşümü alınırken bulunan $z$ aralığı ROC'u verir.

> **Hocanın vurgusu:** İki farklı işaretin Z dönüşümü aynı ifade olarak çıkabilir. Hangisinin hangi işaretin dönüşümü olduğunu ayırt ettiren, dönüşüm uygulanırken bulunan ROC'tur.

Örneğin tabloda $\frac{z}{z-1}$ ifadesi iki kez geçer; yalnız ROC değişir. Hoca, sonlu uzunluktaki bir işaret örneğinde (örneğin $-12$'den $12$'ye kadar tanımlı) ayrıca bir ROC bulmaya gerek olmadığını, çünkü toplamda sonsuza giden bir durum olmadığını belirtti; sonsuza uzanan işaretlerde ise ROC hesaplanmalıdır.

> **Ek bilgi (derste anlatılmadı):** $u[n]\leftrightarrow\frac{z}{z-1}$, $|z|>1$ ve $-u[-n-1]\leftrightarrow\frac{z}{z-1}$, $|z|<1$'dir. Sonlu uzunluklu bir işaretin ROC'u, $z=0$ ve/veya $z=\infty$ noktaları dışında bütün Z düzlemidir.

Tablodaki çiftler üzerinden geçerken hoca, $n$ ile çarpılmış işaretler için ayrı ezber gerekmediğini hatırlattı: Z düzleminde türev almak zamanda $n$ ile çarpmaya karşılık gelir. Sinüs ve kosinüs içeren çiftlerin gereksiz yere zorladığını, onlarla çok ilgilenmediklerini söyledi.

## 5. Z dönüşümünün özellikleri

### 5.1 Doğrusallık, kaydırma, ölçekleme

- **Doğrusallık:** İşaret parçaların toplamı olarak yazılabiliyorsa, her parçanın dönüşümü ayrı ayrı alınıp toplanabilir.
- **Zamanda kaydırma:** $g[n-n_0]\leftrightarrow z^{-n_0}G(z)$; $n_0$ kadar kaydırma dönüşüme $z^{-n_0}$ çarpanı ekler.
- **Z düzleminde ölçekleme:** $\alpha^n g[n]\leftrightarrow G(z/\alpha)$. Elde $G(z/\alpha)$ varsa, $g[n]$ bulunup $\alpha^n$ ile çarpılarak sonuç elde edilir. ROC da $|\alpha|$ ile çarpılarak ölçeklenir.
- **Zamanda ters çevirme:** $g[-n]\leftrightarrow G(z^{-1})$; $z$ yerine $z^{-1}$ yazılır ve ROC değişir (tersine döner).
- **Zamanda genişletme:** $g[n/k]$ (genişletilmiş işaret) $\leftrightarrow G(z^k)$.
- **Eşlenik alma:** Hoca bunun çok önemli olmadığını söyledi.
- **Z düzleminde türev:** $-n\,g[n]\leftrightarrow z\frac{dG(z)}{dz}$; Z düzleminde türev almak zamanda $-n$ ile çarpmak demektir ve sık kullanılır.

### 5.2 Konvolüsyon, fark ve birikim

Özellikler slaytında şu ilişkiler gösterildi (ekrandan, 00:30:00):

$$g[n]*h[n]\ \overset{\mathcal Z}{\longleftrightarrow}\ H(z)G(z)$$

$$g[n]-g[n-1]\ \overset{\mathcal Z}{\longleftrightarrow}\ \left(1-z^{-1}\right)G(z),\qquad \text{ROC}\supseteq\text{ROC}_G\cap|z|>0$$

$$\sum_{m=-\infty}^{n}g[m]\ \overset{\mathcal Z}{\longleftrightarrow}\ \frac{z}{z-1}G(z),\qquad \text{ROC}\supseteq\text{ROC}_G\cap|z|>1$$

Konvolüsyonun en çok kullanılacak özellik olduğunu söyledi. Birinci geri farkın dönüşümü doğrudan ortak paranteze almayla bulunur: $g[n]$'in dönüşümü $G(z)$, $g[n-1]$'in dönüşümü $G(z)z^{-1}$'dir; $G(z)$ parantezine alınınca $(1-z^{-1})G(z)$ elde edilir. Birikim (accumulation), işaretin $-\infty$'dan $n$'ye kadar toplamıdır ve dönüşümü $\frac{z}{z-1}G(z)$ ile ifade edilir.

### 5.3 Başlangıç ve son değer teoremleri

Slayttaki ifadeler (ekrandan, 00:30:00):

- **Başlangıç değer teoremi:** $n<0$ için $g[n]=0$ ise
$$g[0]=\lim_{z\to\infty}G(z)$$
- **Son değer teoremi:** $n<0$ için $g[n]=0$ ve $\lim_{n\to\infty}g[n]$ varsa
$$\lim_{n\to\infty}g[n]=\lim_{z\to1}(z-1)G(z)$$

Hoca bu teoremlerin önemini şöyle açıkladı: elimizde $G(z)$ varken $g[0]$'ı bulmak için ters dönüşüm alıp $n=0$ koymaya gerek yoktur; $z$'yi sonsuza götürüp limit almak yeterlidir. Aynı şekilde son değer, ters dönüşüm almadan $(z-1)G(z)$'nin $z=1$'deki limitinden bulunur.

Sezgi için sürekli zamanlı bir örnek verdi: $y(t)=10e^{-5t}u(t)$. $t=0$ anında, yani sistem açıldığı anda değer $e^0=1$ çarpı 10, yani $10$'dur. $t\to\infty$ iken $e^{-\infty}=0$ olduğundan son değer $0$'dır. İşaret 10'dan başlayıp azalarak sıfıra gider. Elimizde $y(t)$ yerine yalnız Laplace karşılığı $Y(s)$ olsaydı, aynı değerleri başlangıç ve son değer teoremleriyle değişken dönüşümü yapmadan bulabilirdik. Ayrık zamanda da $y[n]=10e^{-5n}u[n]$ için, elde $Y(z)$ varsa aynı teoremler kullanılır.

Ayrık örnek için sonuçlar (ara adım eklendi): $Y(z)=\frac{10z}{z-e^{-5}}$ olduğundan $\lim_{z\to\infty}Y(z)=10=y[0]$ ve $\lim_{z\to1}(z-1)Y(z)=0=y[\infty]$ bulunur (python ile sayısal olarak doğrulandı).

## 6. Ters Z dönüşümü yöntemleri ve örnekler

### 6.1 Polinom bölmesi ve basit kesirler

Ters dönüşümde amaç, $X(z)$'yi tablodaki çiftlere benzeyen basit kesirler biçiminde yazmaktır. Slayttaki bir örnekte önce polinom bölmesi (sentetik bölme) yöntemi kullanılmıştı: pay sürekli paydaya bölünerek $z^{-1}$'in kuvvetlerine göre bir seri elde edilir. Hoca bu yolu zor buldu. Daha kolayı, derste de çok anlatılan basit kesirlere ayırma (partial fraction expansion) yöntemidir: payda çarpanlarına göre kesirlere ayrılıp $A$, $B$ gibi katsayılar bulunur.

> **Hocanın vurgusu:** Basit kesirlere ayırmadan önce $z$ çarpanlarından biri paydaya alınır (yani $X(z)/z$ ayrıştırılır). Kesirler bulunduktan sonra bu $z$ yeniden çarpılır.

Bunun nedeni, Z dönüşümü çiftlerinin $\frac{z}{z-p}$ biçiminde olmasıdır; hoca bunu zaman gecikmesi kavramıyla ilişkilendirdi. Payda $z^2$ gibi bir çarpan varsa o da ayrılıp sonradan zaman kaydırması olarak sonuca eklenir. Slayttaki bir örnekte $Y(z)/X(z)$ oranı üzerinden zaman kaydırması yapılarak $y[n]$ ile $x[n]$ arasındaki bağıntı bulunuyordu; hoca bunun aslında basit kesirlere ayırma olmadığını, kullanılabilir ama çok tavsiye etmediğini söyledi. <!-- BELİRSİZ: Bu slayt örneğinin ifadesi (altyazıda "z-1/2", "2/9" geçiyor) karede görünmüyor. -->

Basit kesirlerle temel çift şudur:

$$K_1\frac{z}{z-p_1}\ \overset{\mathcal Z}{\longleftrightarrow}\ K_1\,p_1^n\,u[n],\qquad |z|>|p_1|$$

Hoca örnek olarak "2 bölü $z-3$" ifadesinin $2\cdot 3^n u[n]$ olduğunu söyledi.

> **Ders sonrası not:** Hoca $\frac{2}{z-3}$ için $2\cdot3^n u[n]$ dedi; bu sonuç $\frac{2z}{z-3}$ ($|z|>3$) ifadesine aittir. Payda $z$ yoksa $\frac{2}{z-3}=2z^{-1}\frac{z}{z-3}$ olduğundan ters dönüşüm, zaman kaydırmasıyla $2\cdot3^{n-1}u[n-1]$ olur (python ile doğrulandı). Bu fark, yukarıdaki "önce $z$'yi paydaya al" kuralının nedenidir.

### 6.2 Sıfır-kutup diyagramı

Bir örnekte sıfır-kutup diyagramının çizilmesi isteniyordu. Bunun için pay sıfıra eşitlenerek sıfırlar, payda sıfıra eşitlenerek kutuplar bulunur ve Z düzleminde işaretlenir.

### 6.3 Aynı ifade, üç farklı ROC

Slayttaki örnek (ekrandan, 00:35:00):

$$X(z)=\frac{z}{z-0.5}-\frac{z}{z+2}$$

Kutuplar $z=0.5$ ve $z=-2$'dir. ROC'a göre üç durum vardır.

**ROC $|z|>2$:** İki terim de sağ taraflıdır. Slayttaki çift

$$\alpha^n u[n]\ \overset{\mathcal Z}{\longleftrightarrow}\ \frac{z}{z-\alpha}=\frac{1}{1-\alpha z^{-1}},\qquad |z|>|\alpha|$$

kullanılarak

$$x[n]=\left[(0.5)^n-(-2)^n\right]u[n]$$

bulunur (ekrandan, 00:35:00). Hoca bunun tek taraflı, hatta sağ taraflı bir işaret olduğunu vurguladı; terimler paydaları sıfır yapan değerlerden ($0.5$ ve $-2$) gelir.

**ROC $0.5<|z|<2$:** İşaret iki taraflıdır. ROC, $0.5$ yarıçaplı çemberin dışında ve $2$ yarıçaplı çemberin içinde bir halkadır. $0.5$ kutbuna ait terim sağ taraflı ($(0.5)^n u[n]$), $-2$ kutbuna ait terim sol taraflı çalışır ($(-2)^n$ terimi $u[-n-1]$ ile).

**ROC $|z|<0.5$:** İki terim de sol taraflıdır. Hoca, terimlerin önüne eksi işareti gelmesinin, sol taraflı çiftteki negatiflikten kaynaklandığını söyledi.

<!-- BELİRSİZ: Halka ve iç bölge durumlarının slayttaki tam ifadeleri karede görünmüyor; aşağıdaki sonuçlar sol taraflı çift kullanılarak kuruldu ve python ile doğrulandı. -->

> **Ek bilgi (derste anlatılmadı):** Sol taraflı çift $-\alpha^n u[-n-1]\leftrightarrow\frac{z}{z-\alpha}$, $|z|<|\alpha|$'dır. Buna göre halka durumunda $x[n]=(0.5)^n u[n]+(-2)^n u[-n-1]$, iç bölge durumunda $x[n]=\left[-(0.5)^n+(-2)^n\right]u[-n-1]$ bulunur.

## 7. Tek taraflı Z dönüşümü ve fark denklemleri

Tek taraflı (unilateral) Z dönüşümünde toplam $-\infty$'dan $\infty$'a değil, $0$'dan $\infty$'a alınır. Laplace dönüşümündeki tek taraflı dönüşümün karşılığıdır ve aynı özellikler geçerlidir. Kullanıldığı yer fark denklemlerinin çözümüdür.

Fark denklemleri bir sistemi tanımlar, tıpkı diferansiyel denklemler gibi. Diferansiyel denklemler Laplace dönüşümüyle rahatça çözülmüştü. Tek taraflı dönüşümde başlangıç koşulları verilir ve dönüşümde bunların çıkarılması gerekir. Laplace'ta türevin dönüşümü $sY(s)-y(0)$ idi; burada da benzer biçimde $zY(z)$'den başlangıç değeri çıkarılır. İkinci dereceden türeve benzeyen iki adımlı kaydırmada işlem bir kez daha uygulanır; hoca slayttaki uzun yazımın ($z^2$ ile çarpılan başlangıç terimleri) bundan kaynaklandığını gösterdi.

> **Ek bilgi (derste anlatılmadı):** İleri kaydırmada $y[n+1]\leftrightarrow zY(z)-z\,y[0]$ ve $y[n+2]\leftrightarrow z^2Y(z)-z^2y[0]-z\,y[1]$; geri kaydırmada $y[n-1]\leftrightarrow z^{-1}Y(z)+y[-1]$ ve $y[n-2]\leftrightarrow z^{-2}Y(z)+z^{-1}y[-1]+y[-2]$ kullanılır.

Slayttaki örnekte fark denkleminin dönüşümü alınıp $Y(z)$ yalnız bırakıldı ve sonuç basit kesirlere ayrıldı. Dışarıdaki $z$ çarpanı $\frac{z}{z-p}$ biçimi korunsun diye dışarıda bırakıldı. Ters dönüşümde $16/3$ katsayılı $(1/4)^n$ terimi, $(1/2)^n$ ve $(2/3)^n$ terimleri elde edildi; işaret sağ taraflı olduğu için hepsi $u[n]$ ile yazıldı. <!-- BELİRSİZ: Tek taraflı Z dönüşümü örneğinin fark denklemi, başlangıç koşulları ve diğer katsayılar karede görünmüyor; katsayılar altyazıdan tam çıkarılamıyor. -->

Slaytların devamında sıfır-kutup diyagramı örnekleri ve DTFT'ye (frekans düzlemine) geçiş örnekleri vardı; hoca bunlara bakılabileceğini, sondaki örneklerin açıklamalı olduğunu söyledi. Konunun kısa olduğunu ve bu ders için gereken düzeyin bu kadar olduğunu belirtti.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): $x[n]=2^n u[n]$ işaretinin yakınsama bölgesi nedir? Fourier dönüşümü var mıdır?

> **Çözüm:** $z=r e^{j\Omega}$ ile $\sum_{n=0}^{\infty}(2r^{-1})^n$ toplamı $|2r^{-1}|<1$ iken sonludur: $r>2$, ROC $|z|>2$. Birim çember ($r=1$) ROC'ta olmadığı için Fourier dönüşümü yoktur.

**Soru 2** (ekrandan, 00:35:00): $X(z)=\frac{z}{z-0.5}-\frac{z}{z+2}$, $|z|>2$ için ters Z dönüşümünü bulun.

> **Çözüm:** İki terim de sağ taraflıdır; $\alpha^n u[n]\leftrightarrow\frac{z}{z-\alpha}$, $|z|>|\alpha|$ ile $x[n]=\left[(0.5)^n-(-2)^n\right]u[n]$.

**Soru 3** (derste sözlü, 00:29:37): $y(t)=10e^{-5t}u(t)$ (ya da ayrık zamanda $y[n]=10e^{-5n}u[n]$) işaretinin başlangıç ve son değeri nedir?

> **Çözüm:** Başlangıç değeri $10$, son değer $0$'dır. Ayrık durumda $Y(z)=\frac{10z}{z-e^{-5}}$ için $\lim_{z\to\infty}Y(z)=10$ ve $\lim_{z\to1}(z-1)Y(z)=0$.

## Dersin Toparlaması

Bu kısa derste önce $2^n u[n]$ örneğiyle yakınsama bölgesinin nasıl bulunduğu gösterildi: $r^{-n}$ çarpanı, Fourier dönüşümü olmayan büyüyen bir işaretin bile Z dönüşümünün alınabilmesini sağlar ve ROC $|z|>2$ çıkar. Ardından dönem boyunca görülen ayrık zamanlı analiz araçları özetlendi: Z dönüşümünün DTFT'nin genellemesi olması, fark denklemlerinin Z düzleminde kolay çözülmesi, sağ/sol taraflı işaretler ve ROC'un ters dönüşümü tek anlamlı yapması, temel özellikler ile başlangıç ve son değer teoremleri.

Ters dönüşümde basit kesirlere ayırma (önce $X(z)/z$) önerildi ve aynı $X(z)$ ifadesinin ROC'a göre sağ taraflı, iki taraflı ya da sol taraflı işarete karşılık geldiği gösterildi. Son olarak tek taraflı Z dönüşümünün başlangıç koşullu fark denklemlerinde kullanıldığı hatırlatıldı. Bu konular, sayısal işaret işleme gibi devam derslerinin temelini oluşturur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
