# Ders 4 Genişletilmiş Notu: Konvolüsyon Örnekleri, Sistem Modelleme ve Diferansiyel Denklemlerle Sıfır Giriş Cevabı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Konvolüsyonun Tekrarı
- 2. Sürekli Zamanda Grafik Konvolüsyon
- 3. Ayrık Zamanda Konvolüsyon Toplamı
- 4. Sistem Denkleminden Çıkışa: Önce Dürtü Yanıtı
- 5. Üstel Girişli Konvolüsyon Örnekleri
- 6. Örnek-2: Kare Darbe ile Rampa Parçasının Konvolüsyonu
- 7. Çalışma Kaynakları
- 8. Sistem Modelleme
- 9. Diferansiyel Denklemlerin Sınıflandırılması
- 10. Sıfır Giriş Cevabı ve Karakteristik Denklem
- 11. Ödevde Geçen Akademik Noktalar
- Örnek Sorular
- Dersin Toparlaması

## 1. Konvolüsyonun Tekrarı

Ders, önceki haftanın konvolüsyon konusunun kısa bir tekrarıyla başlar. Bir sistemin girişi $x(t)$ ya da $x[n]$ verildiğinde çıkış $y(t)$ ya da $y[n]$ bulunmak istenir. Sistemler pek çok özelliğe göre sınıflandırılabildiği için kapsam daraltılır: sürekli zamanda doğrusal ve zamanla değişmez (LTI), ayrık zamanda doğrusal ve ötelemeyle değişmez (LSI) sistemlerle çalışılır (ekrandan, 00:05:00).

Böyle bir sistemde önce **dürtü yanıtı** (impulse response) bulunur. Dürtü yanıtı, girişe $x(t)$ yerine $\delta(t)$, $x[n]$ yerine $\delta[n]$ verildiğinde alınan çıkıştır. Giriş için $x$, çıkış için $y$ kullanıldığı gibi dürtü yanıtı için de $h$ kullanılır: sürekli zamanda $h(t)$, ayrık zamanda $h[n]$. Sistem bir giriş-çıkış eşitliğiyle verilmiş olsa bile çıkış, $h$ üzerinden bulunur ve bu işleme **konvolüsyon** denir:

$$y(t)=x(t)*h(t),\qquad y[n]=x[n]*h[n].$$

Bu ifade yalnız LTI ya da LSI sistemler için geçerlidir.

Konvolüsyon, doğrusallık ve zamanla değişmezlik özelliklerinden türer. Sisteme bir dürtü uygulandığında bir cevap alınır. Dürtü biraz ötelendiğinde ötelenmiş bir cevap, biraz daha ötelendiğinde bir başka cevap alınır. Dürtü eksi sonsuzdan artı sonsuza kadar ötelenerek sonsuz sayıda cevap elde edilir ve bunların toplamı, ilgili girişin cevabını verir.

Önceki derste görülen özellikler hatırlatılır:

- **Yer değiştirme (komütatif):** $x*h=h*x$.
- **Birleşme (asosyatif):** Art arda konvolüsyonlarda hangisinin önce yapıldığı önemli değildir; hangisi kolay geliyorsa o önce yapılır.
- **Dağılma:** Toplam üzerinde dağılır. Hoca bunun çok kritik olmadığını, ama günün bir örneğinde kullanılacağını söyler.
- **Türev ve integral:** Konvolüsyonun türevini almak yerine işaretlerden birinin türevi alınıp konvolüsyon yapılabilir; integral için de benzer bir özellik vardır.

## 2. Sürekli Zamanda Grafik Konvolüsyon

### 2.1 Formül ve değişken değişimi

Konvolüsyon yapmak için iki işaret ya eşitlik ya da grafik olarak verilmelidir. Formülü bilmek yorumlamayı kolaylaştırır:

$$y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau=\int_{-\infty}^{\infty}h(\tau)\,x(t-\tau)\,d\tau .$$

İkinci yazım yer değiştirme özelliğinden gelir. $\tau$ değişkeni, işaretlerden birini ters çevirip örtüşme noktalarını bulabilmek için yapılan değişken değişimidir. Bazı kaynaklarda ve paylaşılan soru çözümlerinde $\tau$ yerine $\lambda$ görülebilir; fark yoktur.

### 2.2 Adımlar

Ekranda adım adım bir örnek vardır: $x(\tau)=2$ ($0\le\tau\le2$) ve $h(\tau)=3$ ($0\le\tau\le1$) (ekrandan, 00:10:00).

1. Eksenler $\tau$ yapılır: $x(t)\to x(\tau)$, $h(t)\to h(\tau)$.
2. İşaretlerden biri zamanda ters çevrilir. Strateji olarak daha kısa olan seçilir; burada $h(-\tau)$, $[-1,0]$ aralığında 3 değerindedir.
3. Ters çevrilen işaretin uç noktaları bulunur: sol uç $\tau_{L,0}=-1$, sağ uç $\tau_{R,0}=0$. $h(t-\tau)$ dönüşümünde uç noktalar $t-1$ ve $t$ olur. Örneğin $t=-2$ alınırsa işaret solda, $t=2$ alınırsa sağda görünür.
4. Ters çevrilmiş işaret eksi sonsuzdan getirilerek kaydırılır ve örtüşmenin değiştiği bölgeler belirlenir.
5. Her bölgede çarpım alınır ve integrali hesaplanır.

Önceki derste bunun bir animasyonu gösterilmişti. Ayrık zamanda kaydırma birer birer yapılır. Sürekli zamanda ise mümkün olan en küçük kaydırmalar yapıldığı için toplam yerine integral ortaya çıkar.

### 2.3 Bölge bölge çözüm

**Bölge I, $t<0$:** $h(t-\tau)$ ile $x(\tau)$ hiç örtüşmez. Bir işaretin 1 (sıfırdan farklı) olduğu yerde diğeri 0'dır; çarpım her yerde sıfırdır:

$$y(t)=\int_{-\infty}^{\infty}0\,d\tau=0 .$$

Slaytta "integrand 0 ise sınırların önemi yoktur" diye not edilir (ekrandan, 00:15:00).

**Bölge II, $0\le t\le1$:** $t$ sıfırı geçince örtüşme başlar ve $t$ arttıkça büyür. Örtüşen yerde çarpım $2\cdot3=6$'dır:

$$y(t)=\int_0^t 6\,d\tau=6t .$$

Grafikte bu bölge, eğimi 6 olan bir doğrudur (ekrandan, 00:15:00).

**Bölge III, $1\le t\le2$:** $h(t-\tau)$ penceresi (uzunluğu 1) tamamen $x$'in içindedir. Örtüşme sürer ama alan sabittir:

$$y(t)=\int_{t-1}^{t}6\,d\tau=6 .$$

> **Hocanın vurgusu:** $t$'nin aralığı $1\le t\le2$ olsa bile integral 1'den 2'ye alınmaz; örtüşme $t-1$ ile $t$ arasındadır. Sınırları $t$'nin aralığıyla yazmak çok yapılan bir hatadır.

**Bölge IV, $2\le t\le3$:** $h(t-\tau)$, $x$'in üzerinden ayrılmaya başlar; örtüşme $t-1$'den $2$'ye kadardır:

$$y(t)=\int_{t-1}^{2}6\,d\tau=-6t+18 .$$

**Bölge V, $t>3$:** Örtüşme yoktur, $y(t)=0$.

Sonuç: $y(t)$ önce 0, sonra $6t$ ile 6'ya çıkar, $[1,2]$ arasında 6'da sabit kalır, sonra $-6t+18$ ile azalarak $t=3$'te 0'a iner. Bölge sonuçları sympy ile doğrulandı.

Hoca konvolüsyonun en yüksek değerine ulaştığı bölgeyi şöyle yorumlar: Bu bölge, $h(t)$ ile $x(t)$ işaretlerinin birbirine en çok benzediği bölgedir (the most similar region). Önceki derste görüntü işleme örnekleriyle de bu anlatılmıştı.

## 3. Ayrık Zamanda Konvolüsyon Toplamı

Ayrık konvolüsyon daha basittir. Aynı mantıkla değişken $n$'den $i$'ye (ya da $k$'ya) çevrilir, işaretlerden biri ters çevrilir, eksi sonsuza götürülür ve birer birer kaydırılarak örtüşen değerler çarpılıp toplanır. Bütün sonuçlar bir vektör verir.

Örnek: $[1,2,3]$ ile $[2,3]$ konvolüsyonu (ekrandan, 00:20:00). $[2,3]$ ters çevrilip $[3,2]$ yapılır:

| Kaydırma | Örtüşen çarpımlar | Sonuç |
|---|---|---|
| örtüşme yok | — | 0 |
| 1 | $1\cdot2$ | 2 |
| 2 | $1\cdot3+2\cdot2$ | 7 |
| 3 | $2\cdot3+3\cdot2$ | 12 |
| 4 | $3\cdot3$ | 9 |
| örtüşme bitti | — | 0 |

$$y[n]=[2,\ 7,\ 12,\ 9].$$

İlk çarpımın yapıldığı yer, iki işaretin de 0 noktasından başlaması durumunda çıkışın sıfır noktasıdır. Sonuç numpy ile doğrulandı. Ekrandaki slaytta ayrıca bu tür konvolüsyonların başta bir "yükselme" (ramp-up), sonda bir "alçalma" (ramp-down) verdiği ve konvolüsyonun başında ve sonunda bu tür geçici davranışların (transient) yaygın olduğu yazılıdır (ekrandan, 00:20:00).

İki boyutlu konvolüsyon da hatırlatılır; neyin için kullanıldığı önceki derste konuşulduğu için ayrıntıya girilmez.

## 4. Sistem Denkleminden Çıkışa: Önce Dürtü Yanıtı

### 4.1 Problem

Ödevde de benzeri bulunan örnek şöyledir (ekrandan, 00:25:00):

$$y[n]=x[n]+x[n-1]+x[n-2]$$

doğrusal ve ötelemeyle değişmez bir sistemdir. Girişe $x[n]=[0.5,\ 2]$ ($0.5$ değeri $n=0$'da) uygulanırsa çıkış nedir? Slayttaki sorular: a) işaretlerin matematiksel ifadesini yazınız, b) $y[n]$ çıkış ifadesini hesaplayınız, c) çıkış işaretini çiziniz.

> **Hocanın vurgusu:** En sık yapılan hata, $x$ değerlerini doğrudan sistem denklemine koyup çıkışı bulmaya çalışmaktır. Önce $h[n]$ bulunmalıdır.

### 4.2 Dürtü yanıtı

$x$ yerine $\delta$ konur:

$$h[n]=\delta[n]+\delta[n-1]+\delta[n-2].$$

Vektör olarak $h[n]=[1,\ 1,\ 1]$, $n=0,1,2$ noktalarında 1, diğer yerlerde 0'dır. Giriş ise $x[n]=0.5\delta[n]+2\delta[n-1]$ biçiminde yazılır.

### 4.3 Tablo yöntemi

$x$ ters çevrilip $h$ üzerinde kaydırılır: önce örtüşme yoktur (0), sonra sırasıyla çarpılıp toplanır. Doğru sıralama ile sonuç

$$y[n]=[0.5,\ 2.5,\ 2.5,\ 2]\quad(n=0,1,2,3)$$

olur.

> **Ders sonrası not:** Tablo yöntemiyle yapılan ilk hesapta ekrana $y[n]=[2,\ 2.5,\ 2.5,\ 0.5]$ yazıldı ve sıfır noktası 2'nin altına konuldu (ekrandan, 00:25:00). Bu dizi ters sıradadır. Doğrusu, hocanın aşağıda birim dürtü yöntemiyle de bulduğu $[0.5,\ 2.5,\ 2.5,\ 2]$'dir; numpy ile doğrulandı.

### 4.4 Çıkışın aralığı

Çıkışın hangi aralıkta sıfırdan farklı olacağı, giriş ve sistemin aralıklarına bakılarak söylenebilir. Burada $h$ $[0,2]$, $x$ $[0,1]$ aralığındadır; sıfırın solunda değer yoksa başlangıçlar toplanır ($0+0=0$), bitişler toplanır ($2+1=3$): çıkış $[0,3]$ aralığındadır.

Hoca bunu polinom çarpımına benzetir: $h$'yi $x^0,x^1,x^2$ katsayıları, girişi $x^0,x^1$ katsayıları gibi düşünürseniz, çarpımın derecesi 3 olur ve katsayılar 0'dan 3'e kadar gider.

Genel durumda $x$ işareti $[M,N]$ ($M<0$, $N>0$), $h$ işareti $[K,L]$ ($K<0$, $L>0$) aralığındaysa, $z=x*h$ çıkışı $M+K$'dan başlar. Örneğin $h$ işaretinin $n=-1$'de de bir değeri olsaydı $h$ $[-1,2]$ aralığında olurdu; $x$ $[0,1]$ ile çıkış $-1$'den başlayıp $3$'e kadar giderdi.

> **Ders sonrası not:** Hoca genel formülün üst sınırını "$N+L-1$" diye söyledi. Uç noktalarla yazıldığında çıkış $[M+K,\ N+L]$ aralığındadır. "$-1$" eleman sayısı için geçerlidir: çıkışın uzunluğu, iki işaretin uzunlukları toplamının bir eksiğidir ($3+2-1=4$ eleman gibi).

### 4.5 Birim dürtü yöntemiyle çözüm

Konvolüsyon toplamı (ekrandan, 00:30:00):

$$y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k].$$

Bu formülle $n$'in farklı değerleri yerine konup tek tek hesaplanabilir. Örneğin $y[-1]$ için $\sum_k x[k]h[-1-k]$ yazılır; sınırlar $k=-4$'ten $4$'e gibi yeterince geniş alınabilir. $n=-1$ ve öncesinde hiç örtüşme olmadığı için sonuç hep 0'dır. Belli bir yerden sonra da örtüşme kalmaz; sonsuza kadar hesaplamanın anlamı yoktur.

Daha kısa yol, girişin yalnız $k=0$ ve $k=1$'de sıfırdan farklı olmasını kullanmaktır:

$$y[n]=x[0]h[n]+x[1]h[n-1]=0.5\,h[n]+2\,h[n-1].$$

$h[n]=\delta[n]+\delta[n-1]+\delta[n-2]$ ve $h[n-1]=\delta[n-1]+\delta[n-2]+\delta[n-3]$ yerine konup aynı terimler toplanır:

$$y[n]=0.5\,\delta[n]+2.5\,\delta[n-1]+2.5\,\delta[n-2]+2\,\delta[n-3].$$

Vektör olarak $n=0$'dan başlayarak $[0.5,\ 2.5,\ 2.5,\ 2]$.

**Soru:** Bu sisteme bu giriş uygulandığında $y[4]$ nedir? Bir öğrenci 2 diye cevap verir. **Cevap:** Sıfır noktasından sayıldığında $n=4$'te değer yoktur; örtüşme olmadığı için $y[4]=0$'dır. $n=2$ sorulsaydı cevap $2.5$ olurdu. Çıkışın bir $n$ anındaki değeri, sistemin o andaki sayısal cevabıdır.

## 5. Üstel Girişli Konvolüsyon Örnekleri

### 5.1 Ayrık zaman: $x[n]=\alpha^n u[n]$, $h[n]=u[n]$

Slayttaki soru: giriş işareti $x[n]=\alpha^n u[n]$ ve birim dürtü yanıtı $h[n]=u[n]$ ise ($0<\alpha<1$) sistemin çıkışını bulunuz (ekrandan, 00:35:00). Önce işaretler çizilir. Örneğin $\alpha=\tfrac12$ için $x[n]$: $1,\ \tfrac12,\ \tfrac14,\ \tfrac18,\dots$ biçiminde sıfıra yaklaşır. $u[n]$ çarpanı sıfırdan küçük $n$'leri sıfır yapar. $h[n]=u[n]$ ise $n\ge0$ için hep 1'dir.

Daha basit olan $u[n]$ ters çevrilir. Tablo yöntemiyle örtüşme yokken 0, sonra $1$, sonra $1+\tfrac12$, sonra $1+\tfrac12+\tfrac14$, sonra $1+\tfrac12+\tfrac14+\tfrac18$ bulunur. Kaydırma devam ettikçe aslında **kümülatif toplam** alınmaktadır. Grafik artar ama azalarak artar (önce $\tfrac12$, sonra $\tfrac14$, sonra $\tfrac18$ eklenir) ve bir yerden sonra sabitlenir.

Denklemle: $x[k]h[n-k]$ yalnız $0\le k\le n$ için $\alpha^k\cdot1$, diğer yerlerde 0'dır (ekrandan, 00:40:00). $n\ge0$ için

$$y[n]=\sum_{k=0}^{n}\alpha^k=\frac{1-\alpha^{n+1}}{1-\alpha},\qquad y[n]=\left(\frac{1-\alpha^{n+1}}{1-\alpha}\right)u[n].$$

$n=0$ için $y[0]=1$, $n=1$ için $1+\alpha$ olur. Grafikte $y[n]$, $\tfrac{1}{1-\alpha}$ değerine yaklaşan artan bir dizidir. Kapalı biçim sympy ile doğrulandı.

Hoca $\alpha>0$ ama $\alpha>1$ durumunu da sorar: örneğin $\alpha=2$ için $x[n]=2^n u[n]$ ikinin kuvvetleriyle sonsuza giden bir işarettir. Bu durumda da konvolüsyon hesaplanabilir; örneğin işaret $n=5$'e kadar alınırsa çıkış yine kümülatif toplamdır.

> **Ders sonrası not:** Hoca $\alpha=2$ için kümülatif toplamı "2, 6, 14, 30" diye saydı. $2^n u[n]$ dizisi $1,2,4,8,16,32$ olduğundan doğrusu $1,3,7,15,31,63$'tür, yani $2^{n+1}-1$. numpy ile doğrulandı.

### 5.2 Sürekli zaman: $x(t)=e^{-\alpha t}u(t)$, $h(t)=u(t)$

Giriş $t=0$'da 1 olan ve sonsuzda sıfıra giden bir üsteldir; sistem LTI'dır ve dürtü yanıtı birim basamaktır. Önce $t$'ler $\tau$ yapılır. Basit olduğu için $h(\tau)$ ters çevrilir. $t<0$ iken örtüşme yoktur, $y(t)=0$. $t>0$ iken örtüşme 0'dan $t$'ye kadardır:

$$y(t)=\int_{-\infty}^{\infty}e^{-\alpha\tau}u(\tau)\,u(t-\tau)\,d\tau=\int_0^t e^{-\alpha\tau}\,d\tau .$$

Genel kural $\int e^{ax}dx=\tfrac1a e^{ax}+C$ hatırlatılır. Buradan

$$y(t)=\left[-\frac1\alpha e^{-\alpha\tau}\right]_0^t=\frac1\alpha\left(1-e^{-\alpha t}\right),\qquad y(t)=\frac1\alpha\left(1-e^{-\alpha t}\right)u(t).$$

Sonuç iki parçalı yazılmak yerine $u(t)$ ile tek ifadede gösterilir. İşaretin sınırlı kalması için $\alpha>0$ olmalıdır; grafik $\tfrac1\alpha$'ya yaklaşarak artar. Sonuç sympy ile doğrulandı.

## 6. Örnek-2: Kare Darbe ile Rampa Parçasının Konvolüsyonu

### 6.1 Problem

Slayttaki soru (ekrandan, 00:45:00):

$$x(t)=\begin{cases}1, & 0<t<T\\ 0, & \text{aksi halde}\end{cases}\qquad h(t)=\begin{cases}t, & 0<t<2T\\ 0, & \text{aksi halde}\end{cases}$$

ise DZD (doğrusal zamanla değişmez) sistemin çıkışını bulunuz. Burada $T$ bir sabittir, periyotla ilgisi yoktur. Slaytta iki not vardır: integral alınırken farklı zaman aralıkları belirlenip her aralıktaki sonuç integralle hesaplanmalıdır; fonksiyonların hangi aralıklarda kesiştiği bilinmediği için önce aralıklar belirlenmelidir.

### 6.2 Hangisini ters çevirmeli?

Hoca derste $x(t)$'yi ters çevirmenin daha mantıklı olduğunu söyler, çünkü daha kısadır; diğeri de çevrilebilir ama integral sınırlarını belirlerken zorlanılır. Slaytta ise $h$ ters çevrilmiştir; iki yol da aynı sonucu verir. $h(t-\tau)=t-\tau$, $t-2T<\tau<t$ aralığındadır.

### 6.3 Bölgeler

Toplam beş bölge vardır:

- $t<0$: örtüşme yok, $y(t)=0$.
- $0\le t<T$: örtüşme $[0,t]$:
  $$y(t)=\int_0^t (t-\tau)\,d\tau=\frac{t^2}{2}.$$
- $T\le t<2T$: $x$ tamamen pencerenin içindedir, örtüşme $[0,T]$:
  $$y(t)=\int_0^T (t-\tau)\,d\tau=Tt-\frac{T^2}{2}.$$
- $2T\le t<3T$: örtüşme $[t-2T,\ T]$ (ekrandan, 00:50:00):
  $$y(t)=\int_{t-2T}^{T}(t-\tau)\,d\tau=-\frac12t^2+Tt+\frac32T^2.$$
- $t\ge3T$: örtüşme yok, $y(t)=0$.

Farklı görünen ifadeler yalnız integral sınırlarının değişmesinden gelir. Bölge sınırlarında süreklilik kontrol edilebilir: $t=T$'de $\tfrac{T^2}{2}$, $t=2T$'de $\tfrac32T^2$, $t=3T$'te 0. Sonuçlar sympy ile doğrulandı.

Grafik yorumu: Önce belli bir $T$'ye kadar hızlı (parabolik) bir artış, sonra hızlanmanın yavaşladığı doğrusal bir artış görülür. Bu bölgede iki kare dalganın konvolüsyonundaki gibi sabit bir değer yoktur, çünkü işaretlerden biri kendisi artmaktadır. Sonra hızlı bir azalma ve ardından sıfır gelir.

> **Hocanın vurgusu:** Bu tür sorularda amaç karmaşık integraller çözmek değil, konvolüsyonun mantığını anlamaktır. Sınavda da analiz etmesi kolay işaretler (kare dalga, üçgen, üstel) verilir.

## 7. Çalışma Kaynakları

Hoca konvolüsyon için iki kaynağı önerir: derste kullanılan Schaum serisi kitapta hem sürekli hem ayrık zamanda çok sayıda çözümlü örnek vardır; ders kitapları arasındaki "DSP First" kitabının bölümlerinde de alıştırmalar ve adım adım çözümleri bulunur. Bunlarla çalışmanın yeterli olacağını söyler.

Ayrıca dalga biçimlerinin nasıl örtüştüğünü animasyonla gösteren bir site gösterilir. Örneğin bir rampanın kendisiyle konvolüsyonunda çıkış belli bir noktaya kadar artar ve iki işaretin tam örtüştüğü yerde tepe yapar. Böyle bir grafikle örtüşmeyi anlamak çok daha kolaydır.

## 8. Sistem Modelleme

### 8.1 Dersin neresindeyiz?

Dersin başından bu yana sırasıyla sinyal ve sistem kavramı, sinyaller ve öteleme, ölçekleme gibi işlemler, sistemler ve özellikleri (doğrusallık, zamanla değişmezlik vb.) ve bunları birleştiren konvolüsyon görüldü. Bu bölümün sorusu şudur: Sistemler gerçek hayattaki problemlerde nasıl kullanılır?

Şimdiye kadar sistem denklemi $y[n]=x[n]+x[n-1]$ gibi basit biçimlerde verildi. Gerçek bir problemde ise önce sistemin denklemini yazabilmek gerekir. Buna **sistem modellemesi** denir.

### 8.2 Matematiksel modeller

Slayttaki başlık: Mühendislik tasarımı için bir devrenin ya da sistemin sayısal davranışını doğru kestirmek gerekir; bunun için matematiksel modeller gerekir (ekrandan, 00:55:00).

| Alan | Eleman kuralları | Sistem kuralları |
|---|---|---|
| Devreler | R: $v(t)=Ri(t)$; L: $v(t)=L\,\dfrac{di(t)}{dt}$; C: $\dfrac{dv(t)}{dt}=\dfrac1C i(t)$ | KVL, KCL, gerilim bölücü vb. |
| Mekanik | Kütle: $M\dfrac{d^2p(t)}{dt^2}$; yay: $k_s\,p(t)$; sönüm: $k_d\dfrac{dp(t)}{dt}$ | Kuvvetler toplamı vb. |

Her iki tarafın sonucu da bir **diferansiyel denklemdir**. Benzer fikirler hidrolik ve kimyasal sistemler için de geçerlidir; slayttaki ifadeyle "diferansiyel denklemler dünyayı yönetir".

> **Ders sonrası not:** Slaytta bobin denklemi $v(t)=L\,(di(t)/di)$ diye yazılmış; doğrusu $v(t)=L\,\dfrac{di(t)}{dt}$'dir.

Hoca direnç üzerindeki $V=IR$ ifadesinin herkesin bildiği bir şey olduğunu, ama burada akım ve gerilimin zamanla değişen işaretler olarak ele alındığını vurgular. Bobin ve kapasitörde türevli ifadeler, mekanikte ise ikinci mertebeden türevler ortaya çıkar. Bu yüzden gerçek dünya problemlerinin çoğu diferansiyel denklemlerle ifade edilir.

### 8.3 Örnek: iki bilgisayar arasındaki kablo

Bir bilgisayardan diğerine veri gönderilmek istendiğini düşünelim. Arada iki iletkenli bir kablo vardır (koaksiyel kablo ya da birbirine dolanmış bükümlü çift; "twist" bükmek demektir). İletkenler arasındaki boşluk ve yalıtkan bir kapasitif etki oluşturur; bu etki iletimde kayıplara ve bozulmalara yol açabilir. Kablolar için kilometre başına direnç ve kilometre başına kapasite değerleri verilir; kablo uzadıkça direnç artar.

Gönderilen veriler 0 ve 1 olsa da kablo üzerinde bunlar gerilim olarak gider (örneğin 1 için 5 V, 0 için 0 V). Yani iki bilgisayar arasındaki bağlantı aslında analog bir işaret taşıyan bir devredir. Hoca, devre derslerinde öğrenilen şeylerin tam da bu tür işlere yaradığını söyler; ağ derslerinde bunların ayrıntısı görülecektir.

Basit model (ekrandan, 01:00:00):

- Gönderici (1. bilgisayar): Thevenin eşdeğeri, 5 V kaynak ve anahtar; sıfır çıkış direnci (ideal).
- Kablo modeli: seri $R$ ve paralel $C$.
- Alıcı (2. bilgisayar): Thevenin eşdeğeri; sonsuz giriş direnci (ideal).
- Etkin çalışma: giriş $x(t)$, $0\,0\,1\,1\,0\,1\,0\,1\dots$ bitlerine karşılık 0 V ile 5 V arasında değişen bir kare dalgadır; çıkış $y(t)$, kapasitör üzerindeki gerilimdir.

$x(t)$'nin ürettiği gerilim, kablonun direnci ve karşı tarafta okunan $y(t)$ arasında paylaşılır. Direnç geriliminin $R\,i(t)$ olduğu, $i(t)$'nin ise kapasitörden ve okunan gerilimin zamanla değişiminden etkilendiği söylenir. Bunlar birleştirilince giriş ile çıkış arasındaki bağıntı bulunur: çıkışın zamana göre türevi artı $\tfrac{1}{RC}$ çarpı çıkış. Hoca bunun RC devresinin denklemi olduğunu, nasıl çıkarıldığını göstermenin bu dersin işi olmadığını söyler. Denklemin tamamı şöyledir (ara adım eklendi: $i=C\,dy/dt$ ve $x=Ri+y$):

$$\frac{dy(t)}{dt}+\frac{1}{RC}\,y(t)=\frac{1}{RC}\,x(t).$$

Bu diferansiyel denklem çözüldüğünde sistemin davranışı bulunur; sonra herhangi bir giriş (örneğin sinüs) uygulandığında çıkış konvolüsyonla hesaplanabilir. Yani birinci problem diferansiyel denklemin çözümüdür.

**Soru:** Diferansiyel denklemler en kolay yoldan nasıl çözülür? **Cevap:** Laplace dönüşümüyle.

Hoca, daha karmaşık devrelerde (RLC vb.) de mantığın aynı olduğunu söyler: önce sistemin denklemi yazılır, diferansiyel denklemse çözülür, sonra konvolüsyon uygulanır. Özetle: fiziksel bir sistem vardır, bunun şematik karşılığı, sonra matematiksel karşılığı ve en son bu matematiksel ifadenin çözümü bulunur.

### 8.4 Örnek: otomobil süspansiyonu

İkinci örnek otomobilin süspansiyon sistemidir: frene basıldığında oluşan hareket. Buradaki fiziksel sistem kendi parametreleriyle incelendiğinde ancak dördüncü mertebeden türevle ifade edilebilen bir diferansiyel denklem ortaya çıkar.

## 9. Diferansiyel Denklemlerin Sınıflandırılması

Diferansiyel denklemler önceki dönem ayrı bir ders olarak görüldüğü için kısaca hatırlatılır. Bir diferansiyel denklem, bir değişkeni ve o değişkenin türevlerini içeren bir eşitliktir.

### 9.1 Doğrusallık ve zamanla değişmezlik

Slayttaki genel denklem (ekrandan, 01:05:00):

$$a_n\frac{d^ny(t)}{dt^n}+a_{n-1}\frac{d^{n-1}y(t)}{dt^{n-1}}+\dots+a_0y(t)=b_m\frac{d^mf(t)}{dt^m}+\dots+b_1\frac{df(t)}{dt}+b_0f(t).$$

- Katsayılar sabitse sistem **zamanla değişmezdir** (TI). Denklemde zamana bağlı bir katsayı yoktur; örneğin bir terimin önüne $t$ çarpanı eklenseydi sistem zamanla değişen olurdu.
- Doğrusal olmayan terim yoksa sistem **doğrusaldır**. Doğrusal olmayan terim örnekleri: $f^n(t)$, $y^n(t)$ gibi kuvvetler ve $\left[\dfrac{d^ky(t)}{dt^k}\right]\left[\dfrac{d^py(t)}{dt^p}\right]$ gibi türevlerin birbiriyle çarpımı. Yani bir şey kendisiyle çarpılır, karesi alınır ya da bir türev başka bir şeyle çarpılırsa terim doğrusal olmaz.

### 9.2 Mertebe, bağımlı ve bağımsız değişken

Mertebe, denklemdeki en yüksek türevin derecesidir; örneğin terimlerden birinde ikinci, birinde üçüncü türev varsa denklem üçüncü mertebedendir. Bağımlı değişken (ör. $y$) diğerine bağlı olarak değişir; bağımsız değişken (ör. $t$) ona göre türev alınan değişkendir. Denklemler doğrusal/doğrusal olmayan, homojen/homojen olmayan, adi/kısmi olarak sınıflandırılır.

**Soru:** Adi (ordinary) ve kısmi (partial) diferansiyel denklemin farkı nedir? Bir öğrenci değişken sayısıyla ilgili olduğunu söyler. **Cevap:** Fark, $x$ ve $y$ gibi değişkenlerin sayısında değil, **bağımsız** değişken sayısındadır. Bağımlı değişken yalnız bir bağımsız değişkene göre değişiyorsa (ör. yalnız $t$) adi diferansiyel denklem (ODE) olur. İki ya da daha fazla bağımsız değişken varsa (ör. $f(x,y)$; hem $x$'e hem $y$'ye göre türevler) kısmi diferansiyel denklem (PDE) olur.

Adi diferansiyel denklemlerin genel çözümünde karakteristik denklem yöntemi kullanılır; karakteristik denklemin derecesi en yüksek mertebeli türevden gelir.

## 10. Sıfır Giriş Cevabı ve Karakteristik Denklem

### 10.1 Kapsam ve gösterim

Bu derste doğrusal, sabit katsayılı diferansiyel denklemler ve homojen durum üzerinde çalışılır. Homojen denklem, sağ tarafı (zorlayıcı fonksiyon, zorlayıcı kuvvet fonksiyonu) sıfır olan denklemdir. Türevli ifadeler karmaşık göründüğü için $k$'ıncı türev $D^k$ ile kısaltılır ("derivation"ın D'si). Çıkış $y(t)$, uygulanan giriş $f(t)$ olmak üzere $n$'inci mertebeden denklem kısaca $Q(D)\,y(t)=P(D)\,f(t)$ biçiminde yazılabilir.

### 10.2 Toplam cevabın ayrışması

Doğrusallık nedeniyle (ekrandan, 01:10:00):

$$\text{Toplam cevap}=\text{Sıfır giriş cevabı}+\text{Sıfır durum cevabı}.$$

- **Sıfır giriş cevabı (Z-I):** giriş $f(t)=0$ alınır, verilen başlangıç koşulları kullanılır.
- **Sıfır durum cevabı (Z-S):** başlangıç koşulları 0 alınır, verilen $f(t)$ uygulanır.

### 10.3 Sıfır giriş cevabının bulunması

$f(t)=0$ alınınca

$$Q(D)\,y_{zi}(t)=\left(D^n+a_{n-1}D^{n-1}+\dots+a_1D+a_0\right)y_{zi}(t)=0,\qquad \forall t>0 .$$

Yani $y_{zi}(t)$ ile türevlerinin doğrusal bir birleşimi sıfır olmalıdır. Slaytta $y_0(t)=c\,e^{\lambda t}$ denenir; $c$ ve $\lambda$ karmaşık sayı olabilir (ekrandan, 01:10:00). Yerine konunca $Q(\lambda)=0$ **karakteristik denklemi** elde edilir. $n$'inci mertebeden bir denklem için bu $n$'inci dereceden bir polinomdur. Bulunan her $\lambda_i$ kökü bir çözüm verir:

$$y_{zi}(t)=c_1e^{\lambda_1t}+c_2e^{\lambda_2t}+\dots+c_ne^{\lambda_nt}.$$

$\{e^{\lambda_it}\}_{i=1}^{n}$ kümesine **karakteristik modlar** denir (ekrandan, 01:25:00).

### 10.4 Kök türleri

Çözümde gelen sayılar her zaman gerçek olmak zorunda değildir; karmaşık da olabilir. Karmaşık sayının eşleniği ve Euler formülü daha önceki haftalarda anlatılmıştı.

- **Gerçek kök** $\lambda_i=\sigma_i+j0$: mod $e^{\sigma_it}$'dir. $\sigma_i>0$ ise büyür, $\sigma_i=0$ ise sabit kalır, $\sigma_i<0$ ise söner (ekrandan, 01:25:00).
- **Karmaşık kök** $\lambda_i=\sigma_i+j\omega_i$: mod salınımlıdır. $\sigma_i<0$ ise genliği sönen, $\sigma_i=0$ ise sabit genlikli, $\sigma_i>0$ ise genliği büyüyen bir salınım görülür.

> **Ders sonrası not:** Slaytta mod $e^{\lambda_it}=e^{\sigma_it}+e^{j\omega_it}$ diye toplam olarak yazılmış; doğrusu çarpımdır: $e^{\lambda_it}=e^{\sigma_it}\,e^{j\omega_it}$. Zarfı $e^{\sigma_it}$, salınımı $e^{j\omega_it}$ belirler; grafikler de buna uygundur.

- **Katlı kök:** Bir kök $r$ kez tekrar ediyorsa o köke karşılık gelen terimler $t$'nin kuvvetleriyle çarpılır: $c_1e^{\lambda_1t}+c_2te^{\lambda_1t}+\dots+c_rt^{r-1}e^{\lambda_1t}$.

> **Ders sonrası not:** Hoca üç kez tekrar eden kök için "$t$, $t^2$, $t^3$" ön çarpanları eklendiğini söyledi. Çarpanlar $1,t,\dots,t^{r-1}$ olduğundan üç katlı kök için doğrusu $1$, $t$, $t^2$'dir.

Bulunan sıfır giriş çözümü bir ifadedir. Hoca, bunun yalnız diferansiyel denklemden kurtulmak için yapılan bir işlem olduğunu, belli bir girişe cevap bulmak için yine konvolüsyon uygulanacağını hatırlatır.

### 10.5 Örnekler

Örneklerin sağ tarafı bu aşamada önemli değildir; önce sıfıra eşitlenip homojen kısım çözülür. Diferansiyel denklemlerde başlangıç koşullarının verilmesi gerekir.

**Örnek 1:** $(D^2+3D+2)\,y(t)=\dots$ Karakteristik denklem $\lambda^2+3\lambda+2=0$, kökler $\lambda=-1$ ve $\lambda=-2$:

$$y_{zi}(t)=c_1e^{-t}+c_2e^{-2t}.$$

Başlangıç koşulları yerine konunca katsayılardan biri $-5$, diğeri $+5$ bulunur: $y_{zi}(t)=-5e^{-t}+5e^{-2t}$. Grafikte $e^{-t}$ ve $e^{-2t}$ terimlerinin değişimleri gösterilir.

**Örnek 2:** $(D^2+6D+9)\,y(t)=\dots$ Karakteristik denklem $\lambda^2+6\lambda+9=(\lambda+3)^2=0$, katlı kök $\lambda=-3$. Bu yüzden ikinci terim $t$ ile çarpılır:

$$y_{zi}(t)=(c_1+c_2t)\,e^{-3t}.$$

Başlangıç koşullarından $c_1=3$, $c_2=2$ bulunur: $y_{zi}(t)=(3+2t)e^{-3t}$. Grafik ilk örneğe benzer, ama ikinci terimdeki $t$'nin etkisi görülür.

**Örnek 3:** Karakteristik denklemin kökleri karmaşık olabilir. Bu durumda çözüm karmaşık kökleri içerecek şekilde yazılır, sonra yine $c_1$ ve $c_2$ bulunur. Hoca böyle bir çözümün çiziminin doğrudan mümkün olmadığını, gerçek ve sanal kısımlarla iki boyutlu bir durum ortaya çıktığını söyleyip geçer.

<!-- BELİRSİZ: Bu üç örneğin denklemlerinin sağ tarafları, başlangıç koşulları ve karmaşık kök örneğinin denklemi karelerde görünmüyor; katsayılar altyazıdan alındı. -->

> **Ek bilgi (derste anlatılmadı):** Örnek 1'deki katsayılar, büyük olasılıkla $y(0)=0$, $\dot y(0)=-5$ başlangıç koşullarından gelir. Bu koşullarla $c_1+c_2=0$ ve $-c_1-2c_2=-5$ olur, buradan $c_1=-5$, $c_2=5$ çıkar. Örnek 2'deki katsayılar da büyük olasılıkla $y(0)=3$, $\dot y(0)=-7$ koşullarından gelir ($c_1=3$, $-3c_1+c_2=-7\Rightarrow c_2=2$). Her ikisi sympy ile kontrol edildi.

Hoca son olarak, ABD'de bir köprünün salınımının yanlış modellenmesi, yani diferansiyel denklemlerin yanlış çözülmesi nedeniyle yıkıldığı tarihi bir olayı anlatan bir video bağlantısı gösterir (ekrandan, 01:30:00).

> **Ek bilgi (derste anlatılmadı):** Söz edilen olay büyük olasılıkla 1940'ta ABD'de yıkılan Tacoma Narrows köprüsüdür. Köprünün rüzgârla büyüyen salınımları, mod genliğinin zamanla büyüdüğü ($\sigma>0$ benzeri) davranışın somut bir örneği olarak sık anılır.

### 10.6 Genel akış

Bir problem önce bir denkleme dönüştürülür. Bu denklem çözüldüğünde sistemin cevabı (önceki haftada görülen $y(t)$) elde edilir. Diferansiyel denklem olduğu için bu sürekli zamandadır. İleride bunun ayrık karşılığı olan **fark denklemleri** (difference equations) görülecektir. Sisteme herhangi bir $x(t)$ uygulandığında çözüme konvolüsyonla ulaşılır.

> **Hocanın vurgusu:** Önceki dönemin konusu olsa da karakteristik denklem yöntemiyle basit bir diferansiyel denklemin çözümü bu derste de sorulabilir.

## 11. Ödevde Geçen Akademik Noktalar

Dersin sonunda ödev metni ekranda açılır. Teslim ve puanlama dışındaki akademik noktalar şunlardır:

- Ayrık konvolüsyon kodu hazır fonksiyon kullanılmadan sıfırdan yazılır. Uzunlukları $N$ ve $M$ olan iki işaret (örneğin $N=5$, $M=3$) okunur; fonksiyon konvolüsyon sonucunu ve sıfır noktasını vermelidir.
- Yazılan fonksiyonun sonucu, kullanılan dildeki (MATLAB ya da Python) hazır konvolüsyon fonksiyonunun sonucuyla hem grafik hem vektör olarak karşılaştırılır.
- **Soru:** Ayrık bir işaret hangi fonksiyonla çizdirilir? Öğrenciler "plot mu, stem mi?" diye sorar. **Cevap:** Hoca kararı öğrencilere bırakır ama ayrık bir çizim gösterilmesi gerektiğini, yanlış çizimin kabul edilmeyeceğini söyler; ayrık işaret için uygun olan `stem`'dir.
- Çizimde sıfır noktası ve eksenler doğru olmalıdır. Örneğin çıkışın $n=-1$'de 1, $n=0$'da 4 olması gerekiyorsa, sıfır noktasında 1 gösteren bir çizim yanlıştır.
- Ses kaydı da yalnızca daha çok örnek içeren ayrık bir işarettir (ekrandan, 01:35:00). MATLAB'de kayıt için örnek kod:

```matlab
recObj = audiorecorder;       % kayıt başlatma nesnesi
disp('Start speaking.')       % ekrana mesaj
recordblocking(recObj, 5);    % 5 saniye kayıt
disp('End of Recording.');    % ekrana mesaj
x = getaudiodata(recObj);     % kaydedilen sesi x değişkenine saklama
```

- Bir vektörü ses olarak çalmak için `sound(x)` kullanılır. Örnekleme frekansı verilmezse varsayılan bir değer (hocanın hatırladığına göre 8192 civarı) kullanılır.
- Yazılan konvolüsyon kodu hazır fonksiyondan yavaş çalışır ve bu normaldir: $y[n]=\sum_k x[k]h[n-k]$ hesabında her $n$ için $k$ üzerinden bir toplam yapılır; $n$ de $k$ de yaklaşık $N$ değer alırsa karmaşıklık $O(N^2)$ olur. Hazır fonksiyonların nasıl daha hızlı çalıştığı, Fourier dönüşümü konvolüsyona uygulandığında anlatılacaktır.
- Ayrık zamanda çalışıldığı unutulmamalıdır; çözümde sürekli zamanı ifade eden bir şey olmamalıdır.

> **Ek bilgi (derste anlatılmadı):** MATLAB belgelerine göre `sound(y)` için varsayılan örnekleme frekansı 8192 Hz'dir. Hızlı konvolüsyon, büyük olasılıkla FFT ile frekans bölgesinde çarpma yapılarak $O(N\log N)$ karmaşıklığa indirilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $x(t)=2$ ($0\le t\le2$), $h(t)=3$ ($0\le t\le1$) ise $y(t)=x(t)*h(t)$ nedir?

> **Çözüm:** $h$ ters çevrilir, $h(t-\tau)$ penceresi $[t-1,t]$ olur. $t<0$: 0. $0\le t\le1$: $\int_0^t6\,d\tau=6t$. $1\le t\le2$: $\int_{t-1}^{t}6\,d\tau=6$. $2\le t\le3$: $\int_{t-1}^{2}6\,d\tau=18-6t$. $t>3$: 0.

**Soru 2** (ekrandan, 00:20:00): $[1,2,3]*[2,3]$ konvolüsyonunu tablo yöntemiyle bulunuz.

> **Çözüm:** $[3,2]$ kaydırılarak $0,\ 2,\ 7,\ 12,\ 9,\ 0$ bulunur; $y[n]=[2,7,12,9]$.

**Soru 3** (ekrandan, 00:25:00): Birim dürtü yanıtı $h[n]=\delta[n]+\delta[n-1]+\delta[n-2]$ ve giriş $x[n]=0.5\delta[n]+2\delta[n-1]$ olsun. a) İşaretlerin matematiksel ifadesini yazınız. b) $y[n]$ çıkış ifadesini hesaplayınız. c) Çıkış işaretini çiziniz.

> **Çözüm:** a) $h[n]$ ve $x[n]$ soruda verilen ifadelerdir; $h$ $n=0,1,2$'de 1, $x$ $n=0$'da $0.5$, $n=1$'de 2'dir. b) $y[n]=0.5h[n]+2h[n-1]=0.5\delta[n]+2.5\delta[n-1]+2.5\delta[n-2]+2\delta[n-3]$. c) $n=0,1,2,3$ noktalarında sırasıyla $0.5,\ 2.5,\ 2.5,\ 2$ yüksekliğinde çubuklar, diğer yerlerde 0.

**Soru 4** (derste sözlü, 00:33:49): Soru 3'teki sistemin $n=4$ anındaki çıkışı nedir?

> **Çözüm:** $y[4]=0$ (örtüşme yok). Karşılaştırma için $y[2]=2.5$.

**Soru 5** (ekrandan, 00:35:00): Giriş işareti $x[n]=\alpha^nu[n]$ ve birim dürtü yanıtı $h[n]=u[n]$ ise ($0<\alpha<1$) sistemin çıkış işareti $y[n]$'i bulunuz.

> **Çözüm:** $y[n]=\sum_{k=0}^{n}\alpha^k=\left(\dfrac{1-\alpha^{n+1}}{1-\alpha}\right)u[n]$ (ekrandan, 00:40:00).

**Soru 6** (derste sözlü, 00:41:00): $x(t)=e^{-\alpha t}u(t)$ girişi, dürtü yanıtı $h(t)=u(t)$ olan LTI sisteme uygulanıyor. Çıkış nedir?

> **Çözüm:** $y(t)=\int_0^te^{-\alpha\tau}d\tau=\dfrac1\alpha\left(1-e^{-\alpha t}\right)u(t)$, $\alpha>0$.

**Soru 7** (ekrandan, 00:45:00): $x(t)=1$ ($0<t<T$), aksi halde 0; $h(t)=t$ ($0<t<2T$), aksi halde 0 ise DZD sistemin çıkışını bulunuz.

> **Çözüm:** $y(t)=0$ ($t<0$); $\tfrac12t^2$ ($0\le t<T$); $Tt-\tfrac12T^2$ ($T\le t<2T$); $-\tfrac12t^2+Tt+\tfrac32T^2$ ($2T\le t<3T$, ekrandan, 00:50:00); $0$ ($t\ge3T$).

**Soru 8** (derste sözlü, 01:07:00): Adi ve kısmi diferansiyel denklemin farkı nedir?

> **Çözüm:** Adi diferansiyel denklemde tek bağımsız değişken vardır; kısmi diferansiyel denklemde iki ya da daha fazla bağımsız değişken vardır ve her birine göre türevler bulunur.

**Soru 9** (derste sözlü, 01:26:19): $(D^2+3D+2)y=\dots$ ve $(D^2+6D+9)y=\dots$ denklemlerinin sıfır giriş cevaplarının biçimi nedir?

> **Çözüm:** Kökler $-1,-2$: $y_{zi}=c_1e^{-t}+c_2e^{-2t}$ (derste $c_1=-5$, $c_2=5$). Katlı kök $-3$: $y_{zi}=(c_1+c_2t)e^{-3t}$ (derste $c_1=3$, $c_2=2$). <!-- BELİRSİZ: başlangıç koşulları karelerde görünmüyor. -->

**Soru 10** (ekrandan, 01:35:00): Ödevde verilen sistem şudur ($A=2$, $M\in\{3,4,5\}$):

$$y[n]=x[n]+\sum_{k=1}^{M}A^{-k}\cdot k\cdot x[n-3000k].$$

Bu sistemin dürtü yanıtı nedir?

> **Çözüm (derste verilmedi):** $x[n]=\delta[n]$ konur: $h[n]=\delta[n]+\sum_{k=1}^{M}k\,A^{-k}\,\delta[n-3000k]$. $A=2$ için $h$, $n=0$'da 1, $n=3000$'de $0.5$, $n=6000$'de $0.5$, $n=9000$'da $0.375$, $n=12000$'de $0.25$ ($M\ge4$), $n=15000$'de $0.15625$ ($M=5$) değerlerini alır. Sistem, girişin gecikmeli ve zayıflatılmış kopyalarını ekleyen bir yankı sistemidir; $M$ büyüdükçe daha çok yankı eklenir. Değerler python ile hesaplandı.

## Dersin Toparlaması

Ders iki parçadan oluştu. İlk parçada konvolüsyon pekiştirildi: sürekli zamanda ters çevir, kaydır, bölgeleri belirle ve her bölgede doğru sınırlarla integral al; ayrık zamanda ise tablo ya da birim dürtü yöntemiyle toplam yap. Sistem denklemi verildiğinde önce dürtü yanıtının bulunması, çıkışın aralığının uç noktalardan kestirilmesi ve üstel girişlerde konvolüsyonun bir kümülatif toplam (ya da integral) olarak ortaya çıkması örneklerle gösterildi.

İkinci parçada konvolüsyonun gerçek problemlere nasıl bağlandığı anlatıldı. Fiziksel sistemler (bir veri kablosunun RC modeli, otomobil süspansiyonu) diferansiyel denklemlerle modellenir. Sabit katsayılı doğrusal diferansiyel denklemler LTI sistemleri tanımlar. Bunların sıfır giriş cevabı karakteristik denklemin kökleriyle bulunur; kökün gerçek, katlı ya da karmaşık olması modların biçimini belirler. Bir sonraki adım bu çözümleri konvolüsyonla birleştirmek ve ileride ayrık zamandaki karşılığı olan fark denklemlerini incelemektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
