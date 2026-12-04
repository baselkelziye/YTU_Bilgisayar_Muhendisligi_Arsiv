# Ders 7 Genişletilmiş Notu: Laplace Dönüşümüyle Sistem Analizi, Z Dönüşümüne Giriş ve Örnekleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laplace Dönüşümünün Tekrarı ve Yakınsaklık Bölgesi
- 2. Laplace Dönüşüm Tablosu ve Konvolüsyon
- 3. Birden Çok Terimli İşaretlerde ROC
- 4. Transfer Fonksiyonu
- 5. İki Taraflı Laplace Dönüşümünün Özellikleri
- 6. Kısmi Kesirlerle Ters Laplace Dönüşümü
- 7. Diferansiyel Denklemlerin Laplace ile Çözümü
- 8. Sıfırlar, Kutuplar ve Sıfır-Kutup Diyagramı
- 9. Ders Kitabından Örnekler: Nedensellik ve Kararlılık
- 10. Ayrık Zamanlı Fourier Dönüşümüne Kısa Giriş
- 11. Z Dönüşümü
- 12. Örnekleme ve Örtüşme
- Örnek Sorular
- Dersin Toparlaması

## 1. Laplace Dönüşümünün Tekrarı ve Yakınsaklık Bölgesi

Ders, önceki derste girilen Laplace dönüşümünün tekrarıyla başlar. Laplace dönüşümü, Fourier dönüşümünün genelleştirilmiş hâlidir. Fourier dönüşümünün çalışması için Dirichlet şartlarının sağlanması gerekir:

- İşaret mutlak integrallenebilir (absolutely integrable) olmalı, yani sonlu enerjili olmalıdır.
- Sınırlı bir aralıkta sınırlı sayıda maksimum ve minimum olmalıdır.
- Sınırlı bir aralıkta sınırlı sayıda süreksizlik olmalıdır.

Hoca, kare dalgada da süreksizlik olduğunu ama bir periyotta yalnız iki tane olduğu için sorun çıkmadığını; süreksizlikler sonsuza kadar sıklaşırsa Fourier dönüşümünün çalışmayacağını hatırlatır. Bu durumda Laplace dönüşümü kullanılır:

$$X(s)=\int_{-\infty}^{\infty}x(t)e^{-st}\,dt,\qquad s=\sigma+j\omega.$$

$\sigma$ gerçel kısım (real part), $\omega$ sanal kısımdır (imaginary part). $s$'nin gerçel kısmı sıfırsa, yani $s=j\omega$ ise, Laplace dönüşümü Fourier dönüşümüyle aynı olur. Hoca, önceki dönemde (matematik derslerinde) Laplace dönüşümünün $e^{-x}$ gibi ifadelerle verildiğini, bu derste ise işaretlerin yanında $u(t)$ ya da $u(-t)$ bulunacağını, bunların işaretin sağ taraflı ya da sol taraflı olduğunu gösterdiğini söyler.

### 1.1 Örnek: $e^{-bt}u(t)$'nin Laplace dönüşümü

Ekrandaki örnekte $x(t)=e^{-bt}u(t)$, $b\in\mathbb{R}$ işaretinin dönüşümü tanımdan hesaplanır (ekrandan, 00:05:00). $u(t)$, $t\ge 0$ için 1 olduğundan integral 0'dan başlar:

$$X(s)=\int_0^{\infty}e^{-bt}e^{-st}\,dt=\int_0^{\infty}e^{-(s+b)t}\,dt=\frac{-1}{s+b}\Big[e^{-(s+b)t}\Big]_{t=0}^{t=\infty}=\frac{-1}{s+b}\Big[\lim_{t\to\infty}e^{-(s+b)t}-1\Big].$$

Alt sınırda sorun yoktur: $t=0$ yazılınca 1 gelir. Üst sınırda ise durum $s+b$'nin gerçel kısmına bağlıdır:

- $\mathrm{Re}(s+b)<0$ ise üs pozitif sonsuza gider, $e^{+\infty}$ sonsuzdur ve integral yakınsamaz.
- $\mathrm{Re}(s+b)>0$ ise $e^{-\infty}=1/e^{\infty}=0$ olur ve sonuç $X(s)=\dfrac{1}{s+b}$ çıkar.

$s=\sigma+j\omega$ yazıldığında $j\omega$ sanal olduğundan şart yalnız gerçel kısma bağlıdır: $\sigma+b>0$, yani $\sigma>-b$. İntegralin yakınsadığı bu bölgeye **yakınsaklık bölgesi** (region of convergence, ROC) denir.

Slayttaki notta da belirtildiği gibi, Fourier dönüşümünde $b>0$ şartı konmak zorundaydı; Laplace dönüşümünde böyle bir kısıt yoktur. $b>0$ ise $-b$ negatiftir ve ROC $j\omega$ eksenini içerir; bu durumda hem Fourier hem Laplace dönüşümü vardır ve ikisi birbirine eşittir. $b<0$ ise ROC $j\omega$ eksenini içermez; Fourier dönüşümü alınamaz ama Laplace dönüşümü alınabilir.

### 1.2 ROC'un önemi

Ekrandaki iki dönüşüm çifti ROC'un neden gerekli olduğunu gösterir (ekrandan, 00:10:00):

$$e^{-\alpha t}u(t)\ \overset{\mathcal{L}}{\longleftrightarrow}\ \frac{1}{s+\alpha},\quad \sigma>-\alpha$$

$$-e^{-\alpha t}u(-t)\ \overset{\mathcal{L}}{\longleftrightarrow}\ \frac{1}{s+\alpha},\quad \sigma<-\alpha$$

Zaman düzlemindeki iki fonksiyon farklıdır ama dönüşümlerinin cebirsel ifadesi aynıdır; yalnız ROC'ları farklıdır. Bu yüzden "$1/(s+5)$'in ters Laplace dönüşümü nedir?" sorusunun cevabı hem $e^{-5t}u(t)$ hem $-e^{-5t}u(-t)$ olabilir. Hangisinin seçileceği yanında verilen ek bilgiye, yani ROC'a bakılarak belirlenir. Laplace tablolarında da dönüşümün yanında ROC bilgisi yer alır.

## 2. Laplace Dönüşüm Tablosu ve Konvolüsyon

Sık kullanılan Laplace dönüşümleri tablosunda önceki dönemden farklı olarak şunlara dikkat edilir:

- $\delta(t)\leftrightarrow 1$ (Dirac delta'nın dönüşümü 1'dir).
- $u(t)\leftrightarrow \dfrac1s$ ($u(t)$, $t\ge0$ için 1 gibi davrandığından 1'in dönüşümüyle aynıdır).
- $t^n u(t)\leftrightarrow \dfrac{n!}{s^{n+1}}$. Örneğin $t\leftrightarrow \dfrac{1!}{s^2}=\dfrac{1}{s^2}$; $n=0$ için $\dfrac{0!}{s}=\dfrac1s$ çıkar ve bu $u(t)$'nin dönüşümüdür.
- $u(t)$ içeren bütün satırlarda ROC $\sigma>-\alpha$ biçimindedir; $u(-t)$ içerenlerde $\sigma<-\alpha$ biçimindedir.

### 2.1 Konvolüsyonu çarpmaya çevirme

Fourier dönüşümünde olduğu gibi Laplace dönüşümü de konvolüsyonu kolaylaştırır:

$$y(t)=x(t)*h(t)\quad\Longrightarrow\quad Y(s)=X(s)H(s).$$

Örnek: $x(t)=u(t)$, $h(t)=e^{-4t}u(t)$. Konvolüsyon integrali analitik olarak adım adım da hesaplanabilir; ama Laplace ile çok daha kısadır:

- $X(s)=\dfrac1s$, $H(s)=\dfrac{1}{s+4}$. İkisi de $u(t)$ içerdiği için sağ taraflıdır.
- $Y(s)=\dfrac{1}{s(s+4)}$.
- Kısmi kesirler: $Y(s)=\dfrac{1/4}{s}-\dfrac{1/4}{s+4}$.
- Ters dönüşüm: $\dfrac14 u(t)$ ve $\dfrac14 e^{-4t}u(t)$.
- Sonuç: $y(t)=\dfrac14\left(1-e^{-4t}\right)u(t)$.

## 3. Birden Çok Terimli İşaretlerde ROC

Tek terimli bir işarette ROC tek bir kutbun sağı ya da solu olarak belirlenir. Kutup (pole), paydayı sıfır yapan noktadır ve $s$ düzleminde "x" ile gösterilir. İki ya da daha çok terim varsa her terimin ROC'u ayrı bulunur ve **kesişimleri** alınır. Hoca bunu, çok dereceli eşitsizlikleri çözerken kurulan işaret tablosuna benzetir.

Ekrandaki örnek (ekrandan, 00:15:00):

$$x(t)=e^{-t}u(t)+e^{2t}u(-t)$$

- $e^{-t}u(t)\leftrightarrow \dfrac{1}{s+1}$, $\sigma>-1$ (paydanın kökü $-1$, sağ taraflı).
- $e^{2t}u(-t)\leftrightarrow -\dfrac{1}{s-2}$, $\sigma<2$ (paydanın kökü $2$, sol taraflı).
- Toplam: $X(s)=\dfrac{1}{s+1}-\dfrac{1}{s-2}$, $-1<\sigma<2$.

$s$ düzleminde $s=-1$ ve $s=2$'de birer kutup vardır; ROC bu iki kutup arasındaki dikey şerittir ve $j\omega$ eksenini içerir.

Ters yönde düşünüldüğünde: $\sigma$, $-1$'den büyük olduğu için $\dfrac{1}{s+1}$ teriminin karşılığı $e^{-t}u(t)$'dir. $\sigma$, $2$'den küçük olduğu için $\dfrac{1}{s-2}$ teriminin karşılığı sol taraflıdır; $-e^{2t}u(-t)$ dönüşümünün önündeki eksi ile ifadedeki eksi birleşince $+e^{2t}u(-t)$ çıkar.

Hoca aynı mantıkla bir başka örnekte, $\dfrac{4}{s+3}$ teriminin $4e^{-3t}$'ye, paydası $s-6$ olan 10 katsayılı terimin $e^{6t}$'ye karşılık geldiğini; ROC'un $-3$ ile $6$ arasında, iki kutbun da sağında ya da ikisinin de solunda olmasına göre terimlerin $u(t)$ ya da $u(-t)$ alacağını ve sol taraflı terimde önden gelen eksi ile ifadedeki eksinin birleşip artı olacağını anlatır. <!-- BELİRSİZ: Bu örneğin tam ifadesi ve üç ROC durumu karede görülmedi; yalnız altyazıdan aktarıldı. -->

## 4. Transfer Fonksiyonu

Fourier dönüşümünde $x(t)\leftrightarrow X(\omega)$, dürtü yanıtı $h(t)\leftrightarrow H(\omega)$ idi. Zaman düzleminde konvolüsyon yerine frekans düzleminde çarpma yapılır: $Y(\omega)=X(\omega)H(\omega)$. İki taraf $X(\omega)$'ya bölününce

$$H(\omega)=\frac{Y(\omega)}{X(\omega)}$$

elde edilir; buna **frekans cevabı** (frequency response) denir, $h(t)$ ise dürtü yanıtıdır (impulse response). Laplace tarafında aynı işlem

$$H(s)=\frac{Y(s)}{X(s)}$$

verir ve buna **transfer fonksiyonu** denir. Hoca devre dersinden bir benzetme yapar: dirençler, bobinler, kondansatörlerden oluşan bir devrenin bir girişi ve bir çıkışı vardır. Çıkışın girişe $s$ düzlemindeki oranı transfer fonksiyonudur; bir girişe karşılık nasıl bir çıkış alınacağını söyler.

MATLAB'de ve Python'da transfer fonksiyonu için `tf` aracı vardır (ekrandan, 00:20:00):

```text
sys = tf(num, den)
```

`num`, $s$'nin kuvvetlerine göre pay katsayıları; `den`, payda katsayılarıdır; ikisi de azalan sıradadır. Hoca, payda eksik derece varsa katsayının 0 yazılması gerektiğini söyler. Bu araçlar transfer fonksiyonunun sıfırlarını, kutuplarını, BIBO kararlılığını gösterebilir ve ters Laplace dönüşümünü de doğrudan alabilir.

## 5. İki Taraflı Laplace Dönüşümünün Özellikleri

Özellikler Fourier dönüşümünün özelliklerine çok benzediği için hızlıca geçilir:

- **Doğrusallık:** Toplam bir işaretin dönüşümü, terimlerin dönüşümlerinin toplamıdır.
- **Zamanda öteleme:** $x(t-c)\leftrightarrow e^{-cs}X(s)$. Fourier'de $e^{-j\omega c}$ ile çarpılıyordu.
- **$s$'de öteleme:** $e^{ct}x(t)\leftrightarrow X(s-c)$. Bu ikisi birbirini tamamlayan (ikili) özelliklerdir.
- **Zamanda türev:** $\dot x(t)\leftrightarrow sX(s)$ (ekrandan, 00:25:00). Fourier'de $j\omega$ ile çarpılıyordu. Bu iki taraflı dönüşüm içindir; tek taraflı dönüşümde başlangıç değeri de çıkarılır (bkz. Bölüm 7).
- **İntegral:** $\displaystyle\int_{-\infty}^{t}x(\lambda)\,d\lambda\leftrightarrow\frac1sX(s)$. Slayttaki notta türev "$s$ ile çarpma", integral "$s$'ye bölme" olarak birbirinin tersi diye gösterilir; bu iki özellik diferansiyel denklemlerin çözümü ve sistem blok diyagramları için kritiktir.
- **Zamanda ölçekleme:** $x(\alpha t)$'nin dönüşümü $X(s)$'nin ölçeklenmiş hâline karşılık gelir.
- **$t^n$ ile çarpma:** $s$ düzleminde $n$. türev alınır ve $(-1)^n$ ile çarpılır.
- **Sinüsle çarpma:** Frekans ya da $s$ düzleminde öteleme yapar (önceki derste konuşuldu).
- **Konvolüsyon:** Çarpmaya dönüşür (Bölüm 2).

## 6. Kısmi Kesirlerle Ters Laplace Dönüşümü

Ters Laplace dönüşümünün integral formülü vardır; ama sınırlarında sanal sayılar bulunduğu için kullanımı kolay değildir. Bunun yerine bulunan $Y(s)$ kısmi (basit) kesirlere ayrılır ve dönüşüm tablosu kullanılır. Hoca üç durumu ayırır:

- Payda çarpanlarına ayrılıyor ve katlı kök yok.
- Payda çarpanlarına ayrılıyor ve katlı kök var.
- Paydanın kökleri karmaşık (sanal kısımlı).

### 6.1 Genel yöntem

$\dfrac{3s-1}{(s+1)(s+2)}=\dfrac{A}{s+1}+\dfrac{B}{s+2}$ yazılır. Paydalar eşitlenince $A(s+2)+B(s+1)=3s-1$ olur.

- $s=-2$ verilince $A$'lı terim sıfırlanır: $-B=3(-2)-1=-7$, $B=7$.
- $s=-1$ verilince $B$'li terim sıfırlanır: $A=3(-1)-1=-4$.
- $\dfrac{A}{s+1}\to Ae^{-t}$, $\dfrac{B}{s+2}\to Be^{-2t}$; sonuç $-4e^{-t}+7e^{-2t}$.

Bu katsayılara kalıntı (residue) denir. ROC verilmemişse işaret sağ taraflı kabul edilip $u(t)$ yazılır. ROC verilmişse her kutup için ayrıca karar verilir. Hoca en çok hatanın burada yapıldığını, ROC verildiğinde mutlaka dikkate alınması gerektiğini vurgular.

> **Ders sonrası not:** Hoca, ROC'un farklı verildiği durumda ikinci terimin $-7e^{-2t}u(-t)$ olacağını söyler. Kurala göre bu, ROC $-2$ kutbunun solunda ($\sigma<-2$) olduğunda geçerlidir; o durumda $\sigma$ $-1$'in de solunda kalır ve ilk terim de $4e^{-t}u(-t)$ olur. ROC $-2<\sigma<-1$ ise ikinci terim $7e^{-2t}u(t)$, ilk terim $4e^{-t}u(-t)$ olur.

### 6.2 RC devresi örneği

Bir RC devresinin cevabı olarak $\dfrac{1/RC}{s\,(s+1/RC)}$ biçiminde bir ifade verilir. $RC$ sabit bir sayıdır; kafa karıştırmamalıdır. $\dfrac{A}{s}+\dfrac{B}{s+1/RC}$ biçiminde ayrılınca $A=1$, $B=-1$ bulunur. $\dfrac1s\to u(t)$, $\dfrac{1}{s+1/RC}\to e^{-t/RC}u(t)$. Fiziksel bir devre $t=0$'da çalıştırılır, negatif zaman söz konusu olmadığından terimler $u(t)$ alır:

$$y(t)=\left(1-e^{-t/RC}\right)u(t).$$

### 6.3 Doğrudan terim

Ekrandaki örnek (ekrandan, 00:30:00):

$$Y(s)=\frac{2}{s+3}+\frac{4}{s+5}+2$$

Kutuplar $s=-3$ ve $s=-5$'tedir. Sondaki sabit $2$'ye **doğrudan terim** (direct term) denir ve ters dönüşümde $2\delta(t)$ verir. Ortak payda bulunarak ifade tek kesre çevrilebilir:

$$Y(s)=\frac{2(s+5)}{(s+3)(s+5)}+\frac{4(s+3)}{(s+3)(s+5)}+2\frac{(s+3)(s+5)}{(s+3)(s+5)}.$$

Asıl amaç ters yöne gitmektir: tek kesir hâlinde verilen bir ifadeden basit kesirlere geçmek.

> **Ders sonrası not:** Slaytta ve derste payın $2s^2+22s+47$ olduğu gösterilir. Açılım $2s+10+4s+12+2s^2+16s+30=2s^2+22s+52$ verir; doğrusu $\dfrac{2s^2+22s+52}{s^2+8s+15}$'tir (python/sympy ile doğrulandı).

### 6.4 Farklı gerçel kökler

Payda $(s-p_1)(s-p_2)\cdots$ biçiminde farklı birinci derece çarpanlara ayrılıyorsa (kare, küp yoksa):

$$Y(s)=\sum_i\frac{K_i}{s-p_i}\ \Longrightarrow\ y(t)=\sum_i K_i e^{p_i t}\quad(\text{ROC'a göre }u(t)\text{ ya da }-u(-t)).$$

Ekrandaki örnek (ekrandan, 00:35:00):

$$H(s)=\frac{10s}{(s+4)(s+9)}=\frac{K_1}{s+4}+\frac{K_2}{s+9},\qquad \sigma>-4.$$

- $K_1=\left[\dfrac{10s}{s+9}\right]_{s=-4}=\dfrac{-40}{5}=-8$.
- $K_2=\left[\dfrac{10s}{s+4}\right]_{s=-9}=\dfrac{-90}{-5}=18$.
- Sağlama: $\dfrac{-8}{s+4}+\dfrac{18}{s+9}=\dfrac{-8s-72+18s+72}{(s+4)(s+9)}=\dfrac{10s}{(s+4)(s+9)}$.
- Kutuplar $-4$ ve $-9$; ROC $\sigma>-4$ ikisinin de sağında olduğu için iki terim de sağ taraflıdır:

$$h(t)=\left(-8e^{-4t}+18e^{-9t}\right)u(t).$$

### 6.5 Katlı kök

Köklerden biri tekrarlıysa (kare, küp) yöntem biraz değişir. Ekrandaki örnek (ekrandan, 00:40:00):

$$H(s)=\frac{10s}{(s+4)^2(s+9)}=\frac{K_{12}}{(s+4)^2}+\frac{K_{11}}{s+4}+\frac{K_2}{s+9},\qquad\sigma>-4.$$

Katlı kök için hem kendisi hem karesi yazılır; böylece üç parça olur. $\dfrac{1}{s+4}$ ve $\dfrac{1}{s+9}$'un ters dönüşümleri kolaydır. $\dfrac{1}{(s+4)^2}$ için şu düşünülür: $\dfrac{1}{s^2}$, $t$'nin Laplace dönüşümüdür ($t^1\to\dfrac{1!}{s^{1+1}}$). $e^{-4t}$ ile çarpma $s$ yerine $s+4$ yazdırır. Dolayısıyla

$$\frac{1}{(s+4)^2}\ \longleftrightarrow\ te^{-4t}u(t).$$

Katsayılar paydaları eşitleyerek bulunur:

- $K_{12}=\left[\dfrac{10s}{s+9}\right]_{s=-4}=-8$.
- $K_{11}=\left[\dfrac{d}{ds}\dfrac{10s}{s+9}\right]_{s=-4}=\left[\dfrac{(s+9)10-10s}{(s+9)^2}\right]_{s=-4}=\dfrac{18}{5}$.
- $K_2=-\dfrac{18}{5}$.

Sağlama olarak ekranda pay $-8s-72+\tfrac{18}{5}(s^2+13s+36)-\tfrac{18}{5}(s^2+8s+16)=10s$ diye gösterilir. Bütün kutuplar ($-4$, $-9$) ROC'un solunda kaldığı için hepsi sağ taraflıdır:

$$h(t)=\left(-8te^{-4t}+\frac{18}{5}e^{-4t}-\frac{18}{5}e^{-9t}\right)u(t).$$

> **Hocanın vurgusu:** Paydada $(s+4)^2$ gibi bir ifade varsa ters dönüşüme mutlaka bir $t$ çarpanı eklenir.

### 6.6 Polinom bölmesi

Payın derecesi paydanınkine eşit ya da büyükse uzun kısmi kesir işlemleri yerine polinom bölmesi de yapılabilir. Bölmeden çıkan sabit, ters dönüşümde $\delta(t)$ katsayısı olur. Derste bu yolla bulunan bir $H(s)$'nin ters dönüşümünde $10\delta(t)$ ile $e^{-4t}$ ve $e^{-9t}$ terimleri çıkar; ROC $\sigma>-4$ iki kutbun da sağında olduğu için ikisi de sağ taraflıdır. Hoca bunun her zaman kolay olmadığını, temel yöntemlerin bilinmesinin yeterli olduğunu söyler. <!-- BELİRSİZ: Bu örneğin H(s)'si karede görülmedi. Altyazıda katsayılar e^{-4t} için −32, e^{-9t} için 162 diye okunuyor. H(s)=10s^2/((s+4)(s+9)) olsaydı açılım 10+32/(s+4)−162/(s+9) olurdu, yani işaretler ters çıkardı; hangisinin doğru olduğu doğrulanamadı. -->

### 6.7 Karmaşık kökler

Paydanın kökleri karmaşıksa, örneğin $s^2+2s+17$ için $s_{1,2}=-1\pm4i$, $\dfrac{A}{s+1-4i}+\dfrac{B}{s+1+4i}$ yazıp ters dönüşüm almak kolay değildir. Bunun yerine payda **tam kareye** tamamlanır ve $s$'de öteleme özelliği kullanılır (ekrandan, 00:45:00):

$$s^2+2s+17=(s+1)^2+16=(s+1)^2+4^2.$$

$\dfrac{s}{s^2+\alpha^2}\leftrightarrow\cos(\alpha t)$ olduğu bilinir. $s$ yerine $s+1$ yazılmışsa işaret $e^{-t}$ ile çarpılmıştır:

$$\mathcal{L}^{-1}\left\{\frac{s+1}{(s+1)^2+4^2}\right\}=e^{-t}\cos(4t).$$

Sabit 16 yerine 17 olsaydı da sorun olmazdı; o zaman $\alpha=\sqrt{17}$ olurdu.

İkinci örnek: $s^2-6s+34$'ün kökleri $3\pm5i$'dir. $(s-3)^2+25=(s-3)^2+5^2$ yazılır:

$$\mathcal{L}^{-1}\left\{\frac{s-3}{(s-3)^2+5^2}\right\}=e^{3t}\cos(5t).$$

Payda yalnız $s$ (ötelenmiş $s$) varsa kosinüs akla gelmelidir; payda $s^2$ gibi daha yüksek dereceli terimler varsa başka yöntemler denenir.

Üçüncü örnek (sinüslü): $s^2-6s+13$'ün kökleri $3\pm2i$'dir. $(s-3)^2+4=(s-3)^2+2^2$ yazılır; payda $2$ vardır ve bu $\alpha=2$'ye eşittir:

$$\mathcal{L}^{-1}\left\{\frac{2}{(s-3)^2+2^2}\right\}=e^{3t}\sin(2t).$$

Payda 2 yerine 4 olsaydı, $4=2\cdot2$ yazılıp 2 dışarı çarpan olarak alınırdı.

Hoca bir başka örnekte ($G(s)$) aynı yöntemlerin birlikte kullanıldığını gösterir: bir terim $e^{-3t}$ türünden basit bir üsteldir; diğer terimlerin paydası $s^2-4s+5$'tir ve gerçel çarpanlara ayrılmaz. Tam kareye tamamlanınca $(s-2)^2+1$ olur; payda $s$'li kısım $e^{2t}\cos t$, sabit kısım ($5/2$) $e^{2t}\sin t$ türünden terim verir. <!-- BELİRSİZ: G(s)'nin tam ifadesi karede görülmedi; katsayılar altyazıdan aktarıldı. -->

## 7. Diferansiyel Denklemlerin Laplace ile Çözümü

Laplace dönüşümünün bir başka kullanımı diferansiyel denklem çözümüdür. $y(t)\leftrightarrow Y(s)$ ise $\dot y(t)\leftrightarrow sY(s)$'dir (iki taraflı). Denklem $Y(s)$'ye bağlı bir cebirsel denkleme döner, $Y(s)$ yalnız bırakılır ve ters dönüşüm alınır. Ekrandaki adımlar (ekrandan, 00:50:00):

- Diferansiyel denklemin iki tarafının Laplace dönüşümü alınır.
- Uygun yerlerde Laplace özellikleri kullanılır.
- Ortaya çıkan cebirsel denklem $Y(s)$ için çözülür.
- $Y(s)$'nin ters Laplace dönüşümü alınır.

Slayttaki özetle: diferansiyel denklemi çözmek zordur, Laplace onu çözmesi kolay bir cebirsel denkleme çevirir.

Fiziksel bir sistem (örneğin elektrik devresi) incelenirken iki taraflı dönüşüme gerek yoktur: devre $t=0$ anında açılır ve analiz oradan başlar.

### 7.1 RC devresi ve genel birinci dereceden denklem

Ekrandaki RC devresi şu denklemle tanımlanır (ekrandan, 00:50:00):

$$\frac{dy(t)}{dt}+\frac{1}{RC}y(t)=\frac{1}{RC}x(t),\qquad y(0^-)=V_{IC},\qquad x(t)=0,\ t<0.$$

$V_{IC}$, giriş uygulanmadan hemen önce kondansatörde bulunan gerilimdir ve çözüm için başlangıç koşulu olarak verilmelidir. Hoca önce genel denklemi çözer:

$$\frac{dy(t)}{dt}+ay(t)=bx(t).$$

İki taraflı dönüşümle $sY(s)+aY(s)=bX(s)$, yani $Y(s)(s+a)=bX(s)$ olur. Buradan

$$H(s)=\frac{Y(s)}{X(s)}=\frac{b}{s+a}\quad\Longrightarrow\quad h(t)=be^{-at}u(t).$$

$h(t)$ bilindiğinde herhangi bir giriş için çıkış konvolüsyonla ya da $Y(s)=X(s)H(s)$ ile bulunur.

### 7.2 Tek taraflı dönüşüm ve başlangıç koşulları

Tek taraflı Laplace dönüşümünde türev alınırken $t=0$'dan önceki değerler ayrıca hesaba katılır:

$$\mathcal{L}\{\dot y(t)\}=sY(s)-y(0^-),\qquad \mathcal{L}\{\ddot y(t)\}=s^2Y(s)-sy(0^-)-\dot y(0^-).$$

$y(0^-)$ ve $\dot y(0^-)$ soruda sayı olarak verilir (3, 5, 10 ya da 0 gibi). $Y(s)$ yalnız bırakıldığında başlangıç koşulundan gelen terim $\dfrac{A}{s+a}$ biçiminde olur ($A$, başlangıç değerine bağlı bir sabit) ve ters dönüşümü $Ae^{-at}u(t)$'dir.

RC devresine birim basamak giriş ($X(s)=1/s$) uygulandığında:

$$Y(s)=\frac{y(0^-)}{s+\frac{1}{RC}}+\frac{\frac{1}{RC}}{s\left(s+\frac{1}{RC}\right)}.$$

- İlk terimin ters dönüşümü $y(0^-)e^{-t/RC}u(t)$'dir.
- İkinci terim kısmi kesirle $\dfrac1s-\dfrac{1}{s+1/RC}$ olur; ters dönüşümü $\left(1-e^{-t/RC}\right)u(t)$'dir.

$$y(t)=y(0^-)e^{-t/RC}u(t)+\left(1-e^{-t/RC}\right)u(t).$$

İlk terim **sıfır giriş cevabı** (zero-input response), ikinci terim **sıfır durum cevabıdır** (zero-state response). Belli bir $t$ anındaki değer için $t$ yerine yazılır.

> **Ders sonrası not:** Hoca ilk terimi söylerken "$e$ üzeri $1/RC$" der; doğrusu sönen $e^{-t/RC}$'dir (slayttaki grafik ve python/sympy kontrolü de bunu verir).

Ekrandaki grafik $RC=0{,}5$ s ve $V_{IC}=5$ V için çizilmiştir (ekrandan, 00:55:00):

| Cevap | $t=0$'daki değer | Davranış | Kalıcı değer |
|---|---|---|---|
| Sıfır giriş | 5 V | Üstel olarak söner, yaklaşık 2 s'de sıfıra yaklaşır | 0 V |
| Sıfır durum | 0 V | Üstel olarak yükselir | 1 V |
| Toplam | 5 V | Üstel olarak azalır | 1 V |

### 7.3 İkinci ve daha yüksek dereceden denklemler

Devreler her zaman birinci dereceden olmaz. İkinci dereceden bir denklemde başlangıç koşulu olarak $y(0^-)$ ile birlikte $\dot y(0^-)$ da verilmelidir. Girişin türevi için $\dot x(0^-)$ verilmesine gerek yoktur; giriş nedensel (causal input) kabul edildiğinden bu değer sıfırdır ve $\dot x\to sX(s)$ olur. $Y(s)$ ve $X(s)$ terimleri ortak parantezlere alınıp oranlanınca transfer fonksiyonu bulunur. Sıfır başlangıç koşullarıyla denklemden doğrudan yazılabilir (ekrandan, 01:00:00):

$$\frac{d^2y}{dt^2}+a_1\frac{dy}{dt}+a_0y=b_1\frac{dx}{dt}+b_0x\quad\Longrightarrow\quad H(s)=\frac{b_1s+b_0}{s^2+a_1s+a_0}.$$

Sol taraf paydayı, sağ taraf payı verir. Sonra paydanın köklerine bakılır: gerçel köklerde basit kesirler, karmaşık köklerde tam kareye tamamlama kullanılır. $n$. dereceden sistemler için de aynı mantık geçerlidir; hoca bunun ayrıntısının sorulmayacağını, bilgi için verildiğini söyler.

Özetle $H(s)$ bu derste üç amaçla kullanılır: konvolüsyonu çarpmaya çevirmek, diferansiyel denklemi çözmek ve sistemin kararlılığını görmek.

## 8. Sıfırlar, Kutuplar ve Sıfır-Kutup Diyagramı

$H(s)$'nin payı ve paydası, zaman düzleminde görülemeyen bilgiler taşır. Hoca, dersin ilk haftalarında söylenen "zaman düzleminde bazı bilgiler görülemez" fikrinin bir uygulamasının bu olduğunu belirtir.

- Payı sıfır yapan değerlere **sıfır** (zero) denir; $s$ düzleminde "o" ile gösterilir. Bu noktalarda sistem çıkışı sıfıra gider. Örneğin $b_1s+b_0=0$'dan $s=-b_0/b_1$ bulunur.
- Paydayı sıfır yapan değerlere **kutup** (pole) denir; "x" ile gösterilir. Bu noktalarda $H(s)$ sonsuza gider.
- Payda birinci dereceden ise gerçel bir kök vardır; ikinci dereceden ise kökler karmaşık olabilir.

### 8.1 Sık yapılan hata: toplam biçiminden sıfır okumak

Hoca, Bölüm 6.3'teki $Y(s)=\dfrac{2}{s+3}+\dfrac{4}{s+5}+2$ ifadesine geri döner. Bu biçimde bakıldığında payı sıfır yapan bir değer görünmez. Ama payda eşitlenince pay ikinci dereceden bir polinom olur ve onu sıfır yapan değerler bulunabilir. Bu bir matematik meselesidir; transfer fonksiyonunda bütün terimler tek bir pay ve tek bir payda polinomu şeklinde yazılmalıdır. Laplace dönüşümü trigonometrik ifadeleri bile ($\cos\alpha t\to\dfrac{s}{s^2+\alpha^2}$ gibi) polinomsal ifadelere çevirir.

### 8.2 Örnek

Ekrandaki örnek (ekrandan, 01:05:00):

$$H(s)=\frac{2s^2+12s+20}{s^3+6s^2+10s+8}=\frac{2(s+3-j)(s+3+j)}{(s+4)(s+1-j)(s+1+j)}.$$

- $s+3-j=0\Rightarrow s=-3+j$; eşleniği $s=-3-j$. Bunlar iki sıfırdır.
- Kutuplar: $s=-4$ ve $s=-1\pm j$.
- Gerçel katsayılı polinomlarda karmaşık kökler eşlenik çiftler hâlinde gelir.

Sıfır-kutup diyagramında (s düzlemi): $-4$'te bir "x", $-1\pm j$'de iki "x", $-3\pm j$'de iki "o" bulunur. Sıfırlar ve kutuplar bilinirse $H(s)$, bir ölçek çarpanı (kazanç $b_M$) dışında belirlenmiş olur. Diyagram sistemin davranışının grafik bir görünümünü verir: sistemin hangi noktalarda sıfıra, hangi noktalarda sonsuza gittiği, kararlı olup olmadığı ve hangi aralıkta kararlı çalıştığı buradan izlenir.

Laplace dönüşümünün bu ders için temel kısmı burada biter. Hoca, türev, çarpım gibi konuların çoğunun önceki dönemden bilindiği için sıfırdan anlatılmadığını söyler.

## 9. Ders Kitabından Örnekler: Nedensellik ve Kararlılık

Aradan sonra hoca, dönem başında önerdiği ders kitabının PDF'ini açar (Schaum serisinden "Signals and Systems"); dersin asıl kaynak kitabının Oppenheim olduğunu, bu kitabın da ona çok benzediğini belirtir.

### 9.1 ROC'un grafik gösterimi

Kitaptaki Örnek 3.1'de $x(t)=e^{-at}u(t)$, $a$ gerçel, için $X(s)=\dfrac{1}{s+a}$, $\mathrm{Re}(s)>-a$ bulunur (ekrandan, 01:20:00). ROC, $s$ düzleminde $\mathrm{Re}(s)=-a$ doğrusunun sağındaki taralı bölgedir. $a>0$ ise bu bölge $j\omega$ eksenini içerir (hem Fourier hem Laplace dönüşümü vardır); $a<0$ ise içermez (yalnız Laplace). $u(-t)$'li sol taraflı durumda tam tersidir.

### 9.2 Nedensellik

LTI bir sistem nedensel ise $t<0$ için $h(t)=0$'dır. $H(s)$ üzerinden bakıldığında: sağ taraflı bir işaretin ROC'u, kutupların gerçel kısımlarının en büyüğü $\sigma_{max}$ olmak üzere $\mathrm{Re}(s)>\sigma_{max}$ biçimindedir (ekrandan, 01:25:00).

- ROC en büyük (en sağdaki) kutbun sağındaysa işaret sağ taraflıdır.
- ROC en küçük (en soldaki) kutbun solundaysa işaret sol taraflıdır.
- ROC iki kutup arasındaysa ne sağ ne sol taraflıdır; parçalar ayrı ayrı değerlendirilir.

### 9.3 Kararlılık

BIBO (bounded input, bounded output) kararlılığı zaman düzleminde $\int|h(t)|\,dt<\infty$ ile tanımlanır. Kitaptaki problem 3.26'ya göre sürekli zamanlı LTI bir sistem BIBO kararlıysa $H(s)$'nin ROC'u $j\omega$ eksenini içerir (ekrandan, 01:30:00). Sistem hem nedensel hem kararlıysa bütün kutuplar $s$ düzleminin sol yarısındadır (gerçel kısımları negatiftir) ve ROC en büyük kutbun sağında olup $j\omega$ eksenini kapsar.

### 9.4 Sonlu süreli işaret

Kitaptaki problem 3.3'te $0\le t\le T$ aralığında $x(t)=e^{-at}$, dışında $0$ olan işaret ele alınır (ekrandan, 01:25:00):

$$X(s)=\int_0^Te^{-(s+a)t}\,dt=\frac{1}{s+a}\left[1-e^{-(s+a)T}\right].$$

İşaret sonlu süreli olduğu için ROC bütün $s$ düzlemidir. $s=-a$'da yakınsamıyor gibi görünse de integralde $s=-a$ konunca $X(-a)=\int_0^T dt=T$ bulunur.

### 9.5 Sıfır-kutup diyagramı örneği

Kitaptaki örnekte üç farklı işaret verilir; $e^{-2t}$ ve $e^{-3t}$ terimlerinin yanındaki $u(t)$ ya da $u(-t)$ durumu değiştirir. İlk durumda

$$x(t)=e^{-2t}u(t)+e^{-3t}u(t)$$

- $e^{-2t}u(t)\leftrightarrow\dfrac{1}{s+2}$, $\mathrm{Re}(s)>-2$; $e^{-3t}u(t)\leftrightarrow\dfrac{1}{s+3}$, $\mathrm{Re}(s)>-3$.
- Toplamın dönüşümü yalnız kutupları gösterir; sıfırları görmek için payda eşitlenir:

$$X(s)=\frac{1}{s+2}+\frac{1}{s+3}=\frac{2s+5}{(s+2)(s+3)}.$$

- Bir sıfır: $s=-5/2$. İki kutup: $s=-2$, $s=-3$.
- İki terim de sağ taraflı olduğundan ROC ikisinin kesişimidir: $\mathrm{Re}(s)>-2$. Bu bölge $j\omega$ eksenini içerir; Fourier dönüşümü vardır ve işaret kararlıdır.

İkinci durumda terimlerden biri $u(t)$'li, biri $u(-t)$'lidir ve ROC iki kutup arasında bir şerit olur.

### 9.6 Ters dönüşümde üç ROC durumu

Kitaptaki bir örnekte kutupları $-1$ ve $-3$ olan bir $X(s)$ basit kesirlere ayrılır ve üç ROC için ters dönüşüm verilir:

- $\mathrm{Re}(s)>-1$: iki kutbun da sağı; iki terim de $u(t)$'li.
- $\mathrm{Re}(s)<-3$: iki kutbun da solu; iki terim de $-u(-t)$'li.
- $-3<\mathrm{Re}(s)<-1$: $-3$ kutbuna ait terim sağ taraflı, $-1$ kutbuna ait terim sol taraflı.

Hoca, kitapta ROC için bazen $R$ gibi farklı bir harf kullanıldığını, ikisinin aynı şey olduğunu belirtir.

### 9.7 Sistem fonksiyonu örneği

Kitaptaki bir örnekte (ekrandan, 01:30:00):

$$H(s)=\frac{Y(s)}{X(s)}=\frac{2s}{s+3},\quad\mathrm{Re}(s)>-3.$$

- $H(s)=\dfrac{2(s+3)-6}{s+3}=2-\dfrac{6}{s+3}$, $h(t)=2\delta(t)-6e^{-3t}u(t)$.
- $x(t)=e^{-t}u(t)\leftrightarrow\dfrac{1}{s+1}$, $\mathrm{Re}(s)>-1$ için $Y(s)=\dfrac{2s}{(s+1)(s+3)}=-\dfrac{1}{s+1}+\dfrac{3}{s+3}$, $\mathrm{Re}(s)>-1$.
- $y(t)=\left(-e^{-t}+3e^{-3t}\right)u(t)$.

Kitap, $h(t)$'nin $2e^{-3t}u(t)$'nin türevine, yani sistemin basamak cevabına eşit olduğunu da not eder.

> **Hocanın vurgusu:** Finalde birkaç maddeli sorular gelebilir: bir diferansiyel denklem ya da eşitlik verilip $H(s)$'yi bulma, $H(s)$'den $h(t)$'ye geçme, sıfır-kutup diyagramını çizme ve sistemin kararlı olup olmadığını diyagram üzerinden yorumlama. Kitaptaki örnek sorulara bakmak faydalıdır.

## 10. Ayrık Zamanlı Fourier Dönüşümüne Kısa Giriş

Şimdiye kadar görülen Fourier dönüşümü sürekli zamandaydı. Ayrık bir $x[n]$ işareti için de bir Fourier dönüşümü vardır: **ayrık zamanlı Fourier dönüşümü** (discrete-time Fourier transform, DTFT). Sürekli durumda

$$X(\omega)=\int_{-\infty}^{\infty}x(t)e^{-j\omega t}\,dt$$

idi. Ayrık durumda integral yerine toplam gelir ve frekans için büyük omega ($\Omega$) kullanılır:

$$X(\Omega)=\sum_{n=-\infty}^{\infty}x[n]e^{-j\Omega n}.$$

### 10.1 İki örnekli işaret

Hoca bunu iki değerli bir işaretle gösterir (ekrandan, 01:35:00). $x[n]$ yalnız $n=0$ ve $n=1$'de sıfırdan farklıysa toplam iki terime iner:

$$X(\Omega)=x[0]e^{-j\Omega\cdot0}+x[1]e^{-j\Omega\cdot1}=x[0]+x[1]e^{-j\Omega}.$$

$e^{0}=1$ olduğundan ilk terim doğrudan $x[0]$'dır.

### 10.2 Üstel işaret

$x[n]=a^nu[n]$ biçimindeki bir işaretin DTFT'si $\dfrac{1}{1-ae^{-j\Omega}}$ biçimindedir. Hoca, işaret ayrık olduğu hâlde frekans düzlemindeki görüntünün sürekli olduğuna dikkat çeker. Üs pozitif (büyüyen) olursa durum değişir.

DTFT de konvolüsyonu çarpmaya çevirir ($H(\Omega)=Y(\Omega)/X(\Omega)$) ve diferansiyel denklemlerin ayrık karşılığı olan **fark denklemlerinin** (difference equation) çözümünde kullanılır. Fourier dönüşümünün her işaret için alınamaması gibi DTFT de her işaret için alınamaz; o zaman genelleştirilmiş hâline bakılır:

- Sürekli zamanda Fourier dönüşümünün genelleştirilmesi Laplace dönüşümüdür.
- Ayrık zamanda DTFT'nin genelleştirilmesi **Z dönüşümüdür**.

Sürekli zamandaki Fourier serisine benzer şekilde ayrık zamanda da Fourier serisi vardır ve $c_k$'lara çok benzeyen bir katsayı formülü kullanılır. Kitaptaki örnekte her 4 örnekte bir tekrar eden (0, 4, 8, ...) periyodik bir dizinin Fourier katsayıları ve birden çok kosinüsün toplamından oluşan ayrık işaretler gösterilir. Hoca, bu konuların ayrıntısının sayısal işaret işleme dersine aktarıldığını, burada yalnız giriş yapıldığını söyler.

## 11. Z Dönüşümü

### 11.1 Ayrık konvolüsyonun hatırlatılması

Ayrık zamanda iki dizinin konvolüsyonu tablo yöntemiyle, diziler karşılıklı yerleştirilip birer birim kaydırılarak ve çarpımlar toplanarak bulunuyordu (ekrandan, 01:40:00). Örneğin $\{1,2,3\}*\{1,1\}$:

| Kaydırma | Örtüşen çarpımlar | Toplam |
|---|---|---|
| 0 | $1\cdot1$ | 1 |
| 1 | $1\cdot2+1\cdot1$ | 3 |
| 2 | $1\cdot3+1\cdot2$ | 5 |
| 3 | $1\cdot3$ | 3 |

Sonuç $\{1,3,5,3\}$'tür (python ile doğrulandı). Z dönüşümü bunun daha kolay bir yolunu verir. Asıl kullanım alanı sayısal filtrelerdir: sayısal işaret işleme, donanım tasarımı, görüntü işleme ve derin öğrenmedeki filtreler.

### 11.2 Tanım

$$X(z)=\sum_{n}x[n]z^{-n}.$$

Laplace'taki $s=\sigma+j\omega$ gibi $z$ de karmaşık bir sayıdır. Toplam alındıktan sonra $n$'ler gider, yerine $z$'ler gelir; bu, integral dönüşümüne benzer bir toplam dönüşümüdür. Üç düzlem vardır: zaman ($n$), frekans ($e^{j\hat\omega}$ ya da $H(\hat\omega)$) ve $z$. Z dönüşümünün güzel tarafı, işaret ne olursa olsun sonucun bir polinom olmasıdır ve polinomlarla çalışmak diğer karmaşık ifadelerle çalışmaktan çok daha kolaydır.

**Soru:** $e^{j\omega}$ ile $z$ aynı şey değil mi, ne gerek var? **Cevap:** Dirichlet şartlarındaki gibi yakınsama ve ıraksama nedenleriyle bazı durumlarda Z dönüşümü Fourier dönüşümüne birebir eşittir, bazı durumlarda değildir; Z dönüşümü daha genel hâlidir.

### 11.3 Örnekler

**İki değerli dürtü yanıtı.** $h[n]$, $n=0$'da $1$, $n=1$'de $-1$ olsun, yani $h[n]=\delta[n]-\delta[n-1]$. DTFT'de $1\cdot e^{0}-1\cdot e^{-j\omega}=1-e^{-j\omega}$ bulunur. Z dönüşümünde aynı mantıkla

$$H(z)=1\cdot z^{0}-1\cdot z^{-1}=1-z^{-1}.$$

**Tablo ile verilen dizi** (ekrandan, 01:45:00):

| $n$ | $n<-1$ | $-1$ | $0$ | $1$ | $2$ | $3$ | $4$ | $5$ | $n>5$ |
|---|---|---|---|---|---|---|---|---|---|
| $x[n]$ | 0 | 0 | 2 | 4 | 6 | 4 | 2 | 0 | 0 |

$$X(z)=2+4z^{-1}+6z^{-2}+4z^{-3}+2z^{-4}.$$

Dizi $\delta$'lar cinsinden yazılabildiği için ($x[n]=2\delta[n]+4\delta[n-1]+\ldots$) formülü işletmeden doğrudan polinoma çevrilir. Ters yönde de örneğin $-2z^{-1}$ terimi $-2\delta[n-1]$'e karşılık gelir.

**Üstel azalan dizi.** Değerleri $1,\ 0{,}8,\ 0{,}64,\ 0{,}512,\ldots$ olan dizi. Hoca öğrencilere zaman düzlemindeki denklemi sorar; cevap $x[n]=(0{,}8)^nu[n]$'dir. Tanımda yerine konunca

$$X(z)=1+0{,}8z^{-1}+(0{,}8)^2z^{-2}+\ldots=\sum_{n=0}^{\infty}\left(0{,}8z^{-1}\right)^n.$$

Bu bir geometrik seridir: ilk terim bölü (1 eksi ortak çarpan):

$$X(z)=\frac{1}{1-0{,}8z^{-1}}=\frac{z}{z-0{,}8}.$$

Pay ve payda $z$ ile çarpılınca ikinci biçim elde edilir; bu biçim hem sıfırı ($z=0$) hem kutbu ($z=0{,}8$) doğrudan gösterir.

> **Ek bilgi (derste anlatılmadı):** Geometrik seri yalnız $|0{,}8z^{-1}|<1$, yani $|z|>0{,}8$ iken yakınsar; bu, Z dönüşümündeki yakınsaklık bölgesidir. Laplace'taki dikey şerit yerine burada $z$ düzleminde çemberlerle sınırlı bölgeler söz konusudur.

**Ters dönüşüm örneği.** Hoca $1/z$ ile başlayan bir ifadeyi pay ve paydayı $z^{-1}$ ile çarparak $\dfrac{z^{-1}}{1+1{,}2z^{-1}}$ biçimine getirir. Payda geometrik seri olarak açılınca katsayılar $1,\ 1{,}2,\ 1{,}2^2,\ 1{,}2^3,\ldots$ olur ve işaretleri sırayla $+,-,+,-$ değişir; baştaki $z^{-1}$ çarpanı diziyi bir birim geciktirir. Böylece işaret, $n=0$'da $0$ olan ve sonra $1,\ -1{,}2,\ 1{,}44,\ldots$ diye giden bir dizi çıkar, yani $x[n]=(-1{,}2)^{n-1}u[n-1]$. Hoca bu tür matematiksel çıkarımların basit ifadelerde mümkün olduğunu, her zaman yapılamayacağını söyler. <!-- BELİRSİZ: Bu örneğin başlangıç ifadesi karede görülmedi; altyazıya göre 1/(z+1,2) biçiminde olduğu düşünüldü, sympy açılımı bu diziyi veriyor. -->

### 11.4 Sistem fonksiyonu ve FIR filtre

Laplace'taki transfer fonksiyonunun karşılığına burada **sistem fonksiyonu** (system function) $H(z)$ denir. Sonlu dürtü yanıtlı (finite impulse response, FIR) filtreler bir fark denklemiyle tanımlanır ve bu denklem ayrık konvolüsyona çok benzer. Ekrandaki örnek (kitaptaki Örnek 7.3) (ekrandan, 01:50:00):

$$y[n]=6x[n]-5x[n-1]+x[n-2],\qquad \{b_k\}=\{6,-5,1\},$$

$$H(z)=\sum_k b_kz^{-k}=6-5z^{-1}+z^{-2}.$$

$H(z)$, katsayılardan doğrudan okunur.

> **Ders sonrası not:** Slaytta toplam $\sum b_kz^{-1}$ diye yazılmıştır; doğrusu $\sum_k b_kz^{-k}$'dır.

Hoca bu denklemi ödevdeki yankı sistemine benzetir. $x[n]+x[n-5000]$ gibi bir sistemde önce ses duyulur, bir süre sonra gecikmiş kopyası, yani yankısı gelir; $x[n-10000]$ gibi bir terim daha eklenirse bir yankı daha duyulur. Gecikmeli terimin önüne 2 ya da 6 gibi bir katsayı konursa yankı daha kuvvetli duyulur. Orijinal vektörün üzerine geciktirilmiş yeni bir vektör eklemek, konvolüsyonun yaptığı işin ta kendisidir.

### 11.5 Temel çiftler ve gecikme

- $\delta[n]\leftrightarrow1$.
- $\delta[n-1]\leftrightarrow z^{-1}$; genel olarak $\delta[n-k]\leftrightarrow z^{-k}$.
- $x[n-k]\leftrightarrow z^{-k}X(z)$: zamanda $k$ birim gecikme, $z$ düzleminde $z^{-k}$ ile çarpmadır.

Örneğin $x[n]=\{3,1,4,\ldots\}$ dizisi $z^{-1}$ ile çarpılınca $3z^{0}$ terimi $3z^{-1}$ olur; dizi bir birim sağa kaymış olur ve sıfır noktası bir sonraki örneğe geçer. Zamanda konvolüsyonla yapılan öteleme, $z$ düzleminde basit bir polinom çarpımıyla yapılır.

### 11.6 Konvolüsyon: polinom çarpımı

Giriş $x[n]$ ve dürtü yanıtı $h[n]$ verildiğinde $y[n]$ konvolüsyonla bulunuyordu. Z düzleminde

$$y[n]=x[n]*h[n]\quad\Longrightarrow\quad Y(z)=X(z)H(z).$$

İki polinomun bütün katsayıları karşılıklı çarpılıp aynı kuvvetler toplanır. Sonuçta $z^{-k}$'nın katsayısı, $y[n]$'nin $n=k$'daki değeridir; $z^{-1}$ terimi $\delta[n-1]$'e, $z^{-2}$ terimi $\delta[n-2]$'ye karşılık gelir. Bölüm 11.1'deki örnek:

$$(1+2z^{-1}+3z^{-2})(1+z^{-1})=1+3z^{-1}+5z^{-2}+3z^{-3}\ \Longrightarrow\ y[n]=\{1,3,5,3\}.$$

<!-- BELİRSİZ: Hocanın 01:53'te ekranda çarptığı X(z) ve H(z) polinomlarının katsayıları karede görülmedi; yukarıdaki örnek 01:40'taki tablo yöntemi örneğidir. -->

### 11.7 Seri bağlı sistemler

Ekrandaki örnek (ekrandan, 01:55:00):

```text
x[n] --> [ H1(z) ] --w[n]--> [ H2(z) ] --> y[n]
```

- $w[n]=x[n]-x[n-1]$: $x$ yerine $\delta$ yazılınca $h_1[n]=\delta[n]-\delta[n-1]$, $H_1(z)=1-z^{-1}$.
- $y[n]=w[n]+w[n-1]$: $H_2(z)=1+z^{-1}$.
- Seri bağlı sistemin sistem fonksiyonu çarpımdır:

$$H(z)=(1-z^{-1})(1+z^{-1})=1-z^{-2}.$$

Ters dönüşüm $h[n]=\delta[n]-\delta[n-2]$'dir; $\delta$ yerine $x$ yazılınca bütün sistemin giriş-çıkış ilişkisi $y[n]=x[n]-x[n-2]$ olur. Önce bir konvolüsyon, sonra diğer konvolüsyon yapmak yerine $z$ düzleminde doğrudan çarpılır.

### 11.8 Z düzleminde sıfırlar ve kutuplar

$H(z)$ sıfıra eşitlenerek sıfırlar, paydası sıfıra eşitlenerek kutuplar bulunur. İfade $z$ ile çarpılarak ya da $z^{-1}$ üzerinden çalışılabilir. Örneğin pay ve payda $z$ ile çarpılınca $z-\tfrac12=0$'dan $z=\tfrac12$'de bir sıfır bulunur. Ekrandaki genel birinci dereceden örnek (ekrandan, 02:00:00):

$$H(z)=\frac{b_0+b_1z^{-1}}{1-a_1z^{-1}}=\frac{b_0z+b_1}{z-a_1},\qquad H(z)\big|_{z=-b_1/b_0}=0\ (\text{sıfır}),\qquad H(z)\big|_{z=a_1}\to\infty\ (\text{kutup}).$$

Laplace'taki $s$ düzleminin yerini burada **birim çember** alır; çünkü $z$ düzleminde periyodik bir yapı vardır. Sıfırların ve kutupların birim çemberin üzerinde, içinde ya da dışında olmasına göre kararlılık analizi yapılır. Hoca bunların bu dersin konusu olmadığını, birim çemberin varlığını bilmenin yeterli olduğunu söyler.

Bir örnekte sıfırların $z=1$ ve $z=\tfrac12\pm j\tfrac{\sqrt3}{2}$'de olduğu, ifade $z^{-3}$'lü olduğu için $z=0$'da üç katlı kutup bulunduğu gösterilir. Sıfır-kutup diyagramlarının filtre tasarımında kullanımı ve faz-frekans analizi gibi ayrıntılar sayısal işaret işleme dersine bırakılır. Fark denklemi verilen bir sistemde $H(z)$ bulunup herhangi bir girişe uygulanması da Fourier ve Laplace'takiyle aynıdır: $Y(z)=X(z)H(z)$.

## 12. Örnekleme ve Örtüşme

Dönemin teorik olarak son konusu örneklemedir (sampling). $x(t)$'den $x[n]$ elde edilirken uygun bir örnekleme frekansı seçilmezse **örtüşme** (aliasing) oluşur. Örnekleme teoremi, dersin ilk haftasında söylendiği gibi

$$f_s>2f_{max}$$

ister. $f_{max}$'ı bilmek için frekans düzlemine geçmek gerekir; çünkü örneklenecek işaret her zaman periyodik bir kosinüs olarak verilmez.

### 12.1 Düzgün örnekleme

Örnekleme, $x(t)$'yi bir sayı dizisine çevirmektir; $n$ bir tam sayıdır ve bellekteki adres gibi düşünülebilir (ekrandan, 02:05:00). Düzgün (uniform) örneklemede

$$t=nT_s=\frac{n}{f_s},\qquad x[n]=x(nT_s).$$

Neden örnekleme yapılır? Bilgisayarda işlem yapmak, sayısal işaret işleme programı yazmak için $x[n]$ gerekir; $t$ düzleminden kurtulmak gerekir. Örneğin bir ses dijitale çevrilir, bilgisayarda temizlenir ya da filtrelenir, sonra yeniden analoğa çevrilebilir.

**Örnek** (ekrandan, 02:05:00): $x(t)=\cos(1000\pi t)$, $f_s=500$ Hz.

- $\cos(1000\pi t)=\cos(2\pi\cdot500\cdot t)$.
- $t$ yerine $n/500$ yazılır: $\cos\!\left(2\pi\cdot500\cdot\dfrac{n}{500}\right)=\cos(2\pi n)$.
- $n=0$: $\cos0=1$; $n=1$: $\cos2\pi=1$; $n=2$: $\cos4\pi=1$.
- Sürekli $\cos(1000\pi t)$ işareti örnekleme sonucunda $1,1,1,1,\ldots$ ayrık işaretine dönüşür (python ile doğrulandı).

Örnekleme periyodu $T_s$ verilirse $f_s=1/T_s$, $f_s$ verilirse $T_s=1/f_s$ bulunur.

Hoca bir başka örnekte frekansı 50 Hz (periyodu $1/50=0{,}02$ s) olan bir işaretin periyodundan çok daha kısa aralıklarla örneklenmesinin iyi bir örnekleme olduğunu, en az iki katı şartı sağlandığı ve tek bileşen bulunduğu sürece işaretin geri oluşturulabildiğini anlatır. <!-- BELİRSİZ: Bu örneğin işareti ve örnekleme periyotları karede görülmedi; altyazıda 2π100t, 0,05, 0,002, 2 kHz ve 500 Hz değerleri karışık geçiyor. -->

Ekranda siyahla çizilmiş bir işaret kırmızı noktalarla seyrek örneklenince noktaların birleştirilmesiyle elde edilen işaret orijinale benzemez: hem aradaki ayrıntılar kaybolur hem de bambaşka bir işaret görülür. Hoca örtüşmenin günlük örneklerini verir: telefon kamerasıyla bir monitöre bakıldığında görülen yatay çizgiler, uçak pervanesinin bazen ters yönde dönüyormuş gibi görünmesi, fotoğraflardaki dokuların bozulması.

### 12.2 Dijital frekans

$x(t)=A\cos(\omega t+\varphi)$ örneklenince

$$x[n]=A\cos(\omega T_sn+\varphi)=A\cos(\hat\omega n+\varphi),\qquad \hat\omega=\omega T_s=2\pi\frac{f}{f_s}.$$

$\hat\omega$'ya **dijital frekans** denir; tam ispatı DTFT'den gelir. Ekrandaki örnek (ekrandan, 02:15:00): 100 Hz'lik kosinüs $T_s=1$ ms (1000 Hz) ile örneklenince $x[n]=A\cos\!\left(2\pi(100)(n/1000)+\varphi\right)$ olur. Spektrumda $\hat\omega=2\pi(0{,}1)=0{,}2\pi$'de $\tfrac12X$, $\hat\omega=-0{,}2\pi$'de $\tfrac12X^*$ çizgileri vardır. Zaman grafiğinde 30 ms'de üç periyot görülür ve her periyotta 10 örnek bulunur.

### 12.3 Örtüşmenin matematiği

Bir $x$ açısına $2\pi$, $4\pi$ ya da genel olarak $2\pi l$ ($l$ tam sayı) eklenince birim çemberde aynı noktaya dönülür ve kosinüs değişmez:

$$\cos(\hat\omega n)=\cos\big((\hat\omega+2\pi l)n\big).$$

Dijital frekans bu yüzden 0 ile $2\pi$ (ya da $-\pi$ ile $\pi$) arasında normalize edilir. İki bileşenin dijital frekansları $2\pi$'nin katı kadar farklıysa örnekleme sonrası çakışırlar; buna **örtüşme** denir.

**Örnek:** $x(t)=x_1(t)+x_2(t)$, $x_1(t)=\cos(400\pi t)$, $x_2(t)=\cos(2400\pi t)$, $f_s=1000$ Hz.

- $x_1[n]=\cos(400\pi n/1000)=\cos(0{,}4\pi n)$.
- $x_2[n]=\cos(2400\pi n/1000)=\cos(2{,}4\pi n)=\cos(0{,}4\pi n+2\pi n)=\cos(0{,}4\pi n)$.
- İki bileşen tamamen aynı diziyi verir: örtüşme vardır.

Örtüşmenin olmaması için: $x_1$'in frekansı 200 Hz, $x_2$'ninki 1200 Hz'dir; $f_s>2\cdot\max(200,1200)=2400$ Hz olmalıdır. $f_s=2400$ Hz ile:

- $x_1[n]=\cos(400\pi n/2400)=\cos(\pi n/6)$.
- $x_2[n]=\cos(2400\pi n/2400)=\cos(\pi n)$.

$\pi n/6$'ya $2\pi$'nin hiçbir katı eklenerek $\pi n$ elde edilemez; iki bileşen örtüşmez (python ile doğrulandı). İki kat oranında bir örnekleme frekansı seçmek, bileşenleri örtüşmeden korur.

> **Ek bilgi (derste anlatılmadı):** $f_s$ tam $2f_{max}$'a eşit seçilirse en yüksek frekanslı bileşen $\cos(\pi n)=(-1)^n$ olur; kosinüs için bu dizi çözülebilir ama aynı frekanstaki bir sinüs $\sin(\pi n)=0$ verir ve kaybolur. Teoremdeki eşitsizliğin kesin ($>$) olması bu yüzdendir.

### 12.4 CD kalitesinde ses

CD kalitesinde saniyede 44 100 örnek alınır, her örnek 16 bitle saklanır ve iki kanal (iki mikrofon gibi) vardır. Her örnekleme anında $2\times2=4$ bayt saklanır. Bir dakikalık kayıt için:

$$60\cdot44100\cdot4=240\cdot44100=10\,584\,000\ \text{bayt}.$$

Hoca hesabı $240\approx2^8$ ve $44100\approx2^{15}$ gibi ikinin kuvvetlerine yaklaştırarak yapar ve sonucu megabayt düzeyinde bulur.

> **Ders sonrası not:** Hoca bir yerde örneklerin 14 bitle saklandığını söyler, sonra 16 bit üzerinden hesaplar; CD sesinde örnek başına 16 bit kullanılır. Kesin sonuç 10 584 000 bayttır, yani yaklaşık 10,6 MB (yaklaşık 10,1 MiB) (python ile hesaplandı).

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $x(t)=e^{-t}u(t)+e^{2t}u(-t)$ işaretinin Laplace dönüşümünü ve ROC'unu bulunuz.

> **Çözüm:** $e^{-t}u(t)\leftrightarrow\dfrac{1}{s+1}$, $\sigma>-1$; $e^{2t}u(-t)\leftrightarrow-\dfrac{1}{s-2}$, $\sigma<2$. $X(s)=\dfrac{1}{s+1}-\dfrac{1}{s-2}$, ROC: $-1<\sigma<2$.

**Soru 2** (ekrandan, 00:35:00): $H(s)=\dfrac{10s}{(s+4)(s+9)}$, $\sigma>-4$ için $h(t)$'yi bulunuz.

> **Çözüm:** $K_1=-8$, $K_2=18$; $h(t)=\left(-8e^{-4t}+18e^{-9t}\right)u(t)$.

**Soru 3** (ekrandan, 00:40:00): $H(s)=\dfrac{10s}{(s+4)^2(s+9)}$, $\sigma>-4$ için $h(t)$'yi bulunuz.

> **Çözüm:** $K_{12}=-8$, $K_{11}=\dfrac{18}{5}$, $K_2=-\dfrac{18}{5}$; $h(t)=\left(-8te^{-4t}+\dfrac{18}{5}e^{-4t}-\dfrac{18}{5}e^{-9t}\right)u(t)$ (sympy ile doğrulandı).

**Soru 4** (ekrandan, 00:45:00): Aşağıdakilerin ters Laplace dönüşümlerini bulunuz: $\dfrac{s+1}{s^2+2s+17}$, $\dfrac{s-3}{s^2-6s+34}$, $\dfrac{2}{s^2-6s+13}$.

> **Çözüm:** Tam kareye tamamlanır: $e^{-t}\cos(4t)$, $e^{3t}\cos(5t)$, $e^{3t}\sin(2t)$ (sağ taraflı kabul edilerek, $u(t)$ ile).

**Soru 5** (ekrandan, 01:05:00): $H(s)=\dfrac{2s^2+12s+20}{s^3+6s^2+10s+8}$ sisteminin sıfırlarını ve kutuplarını bulup sıfır-kutup diyagramını çiziniz.

> **Çözüm:** Sıfırlar $-3\pm j$; kutuplar $-4$, $-1\pm j$ (sympy ile doğrulandı). Diyagramda $-4$'te ve $-1\pm j$'de "x", $-3\pm j$'de "o" bulunur.

**Soru 6** (ekrandan, 01:30:00; ders kitabından): $H(s)=\dfrac{2s}{s+3}$, $\mathrm{Re}(s)>-3$ olan sistemin $h(t)$'sini ve $x(t)=e^{-t}u(t)$ girişine cevabını bulunuz.

> **Çözüm:** $h(t)=2\delta(t)-6e^{-3t}u(t)$; $Y(s)=\dfrac{2s}{(s+1)(s+3)}=-\dfrac{1}{s+1}+\dfrac{3}{s+3}$, $y(t)=\left(-e^{-t}+3e^{-3t}\right)u(t)$.

**Soru 7** (derste sözlü, 01:45:31): Değerleri $1,\ 0{,}8,\ 0{,}64,\ \ldots$ diye giden üstel azalan dizinin zaman düzlemindeki denklemi ve Z dönüşümü nedir?

> **Çözüm:** $x[n]=(0{,}8)^nu[n]$; $X(z)=\dfrac{1}{1-0{,}8z^{-1}}=\dfrac{z}{z-0{,}8}$.

**Soru 8** (ekrandan, 01:45:00): $n=0..4$ için $x[n]=\{2,4,6,4,2\}$, diğer yerlerde 0 olan dizinin Z dönüşümü nedir?

> **Çözüm:** $X(z)=2+4z^{-1}+6z^{-2}+4z^{-3}+2z^{-4}$.

**Soru 9** (ekrandan, 01:55:00): $w[n]=x[n]-x[n-1]$ ve $y[n]=w[n]+w[n-1]$ sistemleri seri bağlanırsa toplam sistem fonksiyonu ve giriş-çıkış ilişkisi nedir?

> **Çözüm:** $H(z)=(1-z^{-1})(1+z^{-1})=1-z^{-2}$, $y[n]=x[n]-x[n-2]$.

**Soru 10** (ekrandan, 02:05:00): $x(t)=\cos(1000\pi t)$ işareti $f_s=500$ Hz ile örneklenirse hangi dizi elde edilir?

> **Çözüm:** $x[n]=\cos(2\pi n)=1$; dizi $1,1,1,\ldots$ olur.

**Soru 11** (derste sözlü, 02:16:15): $\cos(400\pi t)+\cos(2400\pi t)$ işareti 1000 Hz ile örneklenirse ne olur? Örtüşme olmaması için $f_s$ en az kaç olmalıdır?

> **Çözüm:** İki bileşen de $\cos(0{,}4\pi n)$ verir, örtüşme olur. $f_{max}=1200$ Hz olduğundan $f_s>2400$ Hz gerekir; $f_s=2400$ Hz'de diziler $\cos(\pi n/6)$ ve $\cos(\pi n)$ olur.

## Dersin Toparlaması

Bu derste Laplace dönüşümü sistem analizinin bir aracı olarak tamamlandı. Yakınsaklık bölgesinin aynı cebirsel ifadeyi farklı işaretlerden ayırdığı, birden çok terimde ROC'un kesişimle bulunduğu ve ters dönüşümde her kutup için sağ ya da sol taraflılığın ROC'a göre seçildiği görüldü. Kısmi kesirlere ayırma farklı gerçel kökler, katlı kökler ve karmaşık kökler için işlendi. Laplace dönüşümüyle konvolüsyon çarpmaya, diferansiyel denklem cebirsel denkleme dönüştü; tek taraflı dönüşümde başlangıç koşulları sıfır giriş cevabını oluşturdu. Transfer fonksiyonunun sıfırları ve kutupları, sistemin nedenselliği ve BIBO kararlılığı hakkında bilgi verdi: nedensel ve kararlı sistemde bütün kutuplar sol yarı düzlemdedir ve ROC $j\omega$ eksenini içerir.

Dersin ikinci yarısında ayrık zamana geçildi. DTFT ve onun genelleştirmesi olan Z dönüşümüne giriş yapıldı; Z düzleminde gecikmenin $z^{-1}$ ile çarpma, konvolüsyonun polinom çarpımı, seri bağlı sistemlerin de sistem fonksiyonlarının çarpımı olduğu gösterildi. Son olarak örnekleme teoremi, dijital frekans ve örtüşmenin $2\pi$ periyodikliğinden doğduğu örneklerle anlatıldı. Hoca, bu ayrık zaman konularının ayrıntısının sayısal işaret işleme dersine bırakıldığını ve sonraki uygulama dersinde bu konuların sayısal işaret işleme uygulamalarıyla ele alınacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
