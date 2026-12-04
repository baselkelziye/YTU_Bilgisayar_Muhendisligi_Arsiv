# Ders 1 Genişletilmiş Notu: Python ile Sinyal Çizimi, Temel Sinyaller ve Sistem Özellikleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Python ile Sinyal Üretme ve Çizme
- 2. Önceki Dersin Tekrarı: Dönüşümler, Euler Bağıntısı, Üstel Sinyaller
- 3. Birim Basamak Fonksiyonu
- 4. Dikdörtgen, Rampa ve Diğer Sinyaller
- 5. Birim Dürtü (Dirac Delta)
- 6. Ayrık Sinyalin Dürtüler Cinsinden Yazılması
- 7. Sistemler ve Blok Diyagramlar
- 8. Doğrusallık
- 9. Bellek ve Nedensellik
- 10. Zamanla Değişmezlik
- 11. Kararlılık ve Terslenebilirlik
- 12. Diferansiyel ve Fark Denklemleriyle Tanımlı Sistemler

## 1. Python ile Sinyal Üretme ve Çizme

Ders çevrim içi yapıldı. Hoca önceki hafta yetiştiremediği sinyal çizimlerini Python'da göstererek başladı. Daha önce MATLAB'dan söz edilmişti; hoca bu derste ve diğer derslerde işe yarayacağı için öğrencilerin daha çok Python kullanmasını istediğini söyledi.

### 1.1 Ortam ve Kütüphaneler

Kod Spyder'da yazıldı. Spyder, Anaconda dağıtımı içinde gelen bir geliştirme ortamıdır. Anaconda Navigator'dan PyCharm, Jupyter Notebook, Orange gibi başka araçlar da kurulabilir. Spyder'da kod bir betik (script) olarak yazılıp çalıştırılabildiği gibi alttaki konsola MATLAB'daki gibi tek tek komut da yazılabilir (örneğin `x=6`, `print(x)`). Seçili bir bölüm ya da dosyanın tamamı çalıştırılabilir. Sağ panelde değişken gezgini (Variable Explorer) ve çizimler (Plots) sekmesi bulunur.

C'deki `#include` yerine Python'da `import` kullanılır. Bu ders için gerekenler:

- `numpy`: dizi işlemleri için. Her seferinde uzun ad yazmamak için `as np` ile kısa bir ad verilir.
- `matplotlib.pyplot`: çizim için, `plt` adıyla. Kütüphanenin tamamı yerine yalnız gereken alt modülü almak programı gereksiz büyütmez.
- `scipy`: sinyal işleme ve bilimsel hesaplama için; belgeleri iyidir.
- `pandas`: makine öğrenmesi gibi işler için. Kurulu değilse `pip install pandas` ile kurulur.

Python tipten bağımsız (dinamik tipli) bir dildir. `t = 5` tam sayı, `t = 5.0` ondalıklı sayı, tırnak içinde yazılan değer metin olarak algılanır. Yorum satırı `#` ile ya da üç tırnakla yazılabilir. Satır sonuna noktalı virgül konması zorunlu değildir; konsolda konursa o satırın çıktısı yazdırılmaz. Çok uzun çıktılarda bu işe yarar. Konsolda `printf(x)` yazınca `NameError` alındı; Python'da doğrusu `print(x)` (ekrandan, 00:15:00).

### 1.2 Zaman Ekseni ve Sinüs Sinyali

Bu derste genellikle tek boyutlu sinyallerle çalışılacak ve o boyut zaman olacak. Bu yüzden önce zaman dizisi, sonra ona bağlı sinyal dizisi kurulur. MATLAB'daki `-0.02:0.001:0.05` gibi bir yazım burada doğrudan yoktur; `np.linspace` kullanılır. Bu fonksiyon başlangıç ile bitiş arasını verilen sayıda eşit parçaya böler. Ekrandaki kod (ekrandan, 00:15:00 ve 00:20:00):

```python
import numpy as np
import matplotlib.pyplot as plt

t  = np.linspace(-0.02, 0.05, 30)
xt = 200*np.sin(2*np.pi*50*t);

plt.stem(t, xt);
plt.plot(t, xt);
plt.xlabel('t-time');
plt.ylabel("Amplitude");
plt.title("Cont signal using python");
plt.xlim([-0.05, 0.08]);

plt.show()
```

Burada sinyalin genliği 200, frekansı 50 Hz'dir. Bu sinyal aslında ayrıktır, çünkü yalnız 30 zaman örneği vardır; ama grafikte sürekli ya da ayrık görünümde çizilebilir. Hoca öğrencilere sürekli görünümü veren fonksiyonu sordu; bir öğrenci `plot`, ayrık görünüm için `stem` cevabını verdi. İkisi aynı eksende üst üste çizildiğinde (MATLAB'daki `hold on` etkisi) ayrık örnekler ile onları birleştiren çizgi birlikte görünür (ekrandan, 00:20:00).

> **Ek bilgi (derste anlatılmadı):** `np.linspace(-0.02, 0.05, 30)` uç noktaları dahil eder; adım $0.07/29 \approx 0.00241$ s olur. 0.07 s'lik aralık 50 Hz'lik sinüsün 3.5 periyoduna karşılık gelir (python ile kontrol edildi).

> **Hocanın vurgusu:** `plt.plot(xt)` gibi zaman dizisi verilmeden çizim yapılırsa matplotlib yatay ekseni 0'dan başlatıp örnek sayısına kadar birer birer artırır (örneğin 40 örnek için 0'dan 39'a). Bu yanlış bir zaman ölçeği verir; zaman eksenini mutlaka `plt.plot(t, xt)` biçiminde belirtin.

Grafiğe başlık ve eksen etiketi vermek, ödevlerde birden fazla grafik olduğunda Word gibi bir yerde sonradan uğraşmamak için faydalıdır. `plt.xlim` ve `plt.ylim` eksen sınırlarını köşeli parantez içinde bir aralık olarak alır. Grafikler doğrudan kaydedilebilir ve kod içinden çözünürlüğü artırılabilir.

### 1.3 Karmaşık Üstel Sinyal ve Alt Grafikler

Önceki derste görülen karmaşık üstel sinyal çizildi. Euler bağıntısına göre

$$e^{j 100\pi t} = \cos(100\pi t) + j\sin(100\pi t)$$

olduğundan sinyalin bir gerçel bir de sanal bileşeni vardır. Kodda önce `2*j*np.pi*50*t` yazıldı ve `NameError: name 'j' is not defined` hatası alındı. Bir öğrenci `j` tanımlanmadığı için olabileceğini söyledi. Python'da sanal birim sayıya bitişik yazılır: `2j`. Düzeltilmiş sinyal değişken gezgininde "Array of complex128" olarak görünür (ekrandan, 00:25:00).

Gerçel ve sanal kısım aynı eksene çizilirse karışır; bu yüzden `subplot` kullanılır. `subplot(2,1,1)` iki satır bir sütunluk ızgaranın birinci, `subplot(2,1,2)` ikinci grafiğidir. Ekrandaki kod (ekrandan, 00:30:00):

```python
t  = np.linspace(-0.02, 0.05, 100)
xt = np.exp(2j*np.pi*50*t);

plt.subplot(2,1,1);
plt.plot(t, xt.real);
plt.xlabel('t-time');
plt.ylabel("Real X(t)");
plt.title("Real part of $x(t) = e^{j 100 \pi t}$");
plt.xlim([-0.04, 0.04])
plt.subplot(2,1,2)
plt.plot(t, xt.imag);
plt.xlabel('t-time');
plt.ylabel("İmag X(t)");
plt.title("İmag part of $x(t) = e^{j 100 \pi t}$");
plt.xlim([-0.04 , 0.04])

plt.subplots_adjust(left=0.1, bottom=0.1, right=0.9, top=1.2, wspace)
```

<!-- BELİRSİZ: son satırdaki subplots_adjust çağrısı karede yazılmakta olan hâliyle görünüyor; hoca altyazıda wspace ve hspace için 0.5 değerlerini söylüyor. -->

Başlıkta `$...$` arasına yazılan ifade LaTeX olarak işlenir ve grafikte matematiksel görünümde çıkar. Hoca kosinüsü sinüse çevirmek için ne gerektiğini sordu. Bir öğrenci 180 derece dedi; hoca 90 derecenin yeterli olduğunu, 180 derecenin işareti ters çevireceğini söyledi. Gerçel ve sanal kısım arasında 90 derecelik faz farkı vardır: $t=0$'da $\cos 0 = 1$, $\sin 0 = 0$. Alt grafiklerden biri `stem` ile çizilebilir, aynı alt grafiğe ikinci bir çizim eklenip ikinci parametreyle renk verilebilir.

Hoca kaynak olarak bir çevrim içi veri bilimi eğitim platformundaki matplotlib eğitimini ve matplotlib'in kendi eğitim sayfasını gösterdi. Matplotlib özellikle görselleştirmede çok kullanılan, çok örnekli bir projedir.

## 2. Önceki Dersin Tekrarı: Dönüşümler, Euler Bağıntısı, Üstel Sinyaller

### 2.1 Sinyal Dönüşümleri

Bir sinyale genlikte ölçekleme ve zamanda üç işlem uygulanabilir: zamanda ölçekleme (scale), öteleme (shift) ve ters çevirme (reverse) (ekrandan, 00:35:00). Analog işaret sürekli zaman ve sürekli genlik, sayısal işaret ayrık zaman ve ayrık genlik değerlerine sahiptir; slaytta dört durum (sürekli/ayrık zaman ve sürekli/ayrık genlik) ayrı grafiklerle gösterildi.

Bu işlemler arasında zorunlu bir öncelik yoktur. $A\,x(-\tfrac{3}{4}t + 8)$ gibi bir ifadede istenen sırayla ilerlenebilir. Ama her işlem, orijinal $x(t)$'ye değil, bir önceki adımın sonucuna uygulanır.

<!-- BELİRSİZ: örnek ifadenin katsayıları altyazıda karışık söyleniyor ("eksi 3T artı 8 ... 3 bölü 4"); slayt karelerde görünmüyor. -->

> **Hocanın vurgusu:** En kestirme yol önce ötelemeyi yapmaktır, çünkü diğer işlemleri en az etkiler. Sonra ters çevirme ve zamanda ölçekleme, en sonda genlikte ölçekleme yapılır.

### 2.2 Euler Bağıntısı

Hoca $e^{j\pi} + 1 = 0$ eşitliğinin nereden geldiğini hatırlattı. Elektrikte akımla karışmasın diye sanal birim $j$ ile gösterilir:

$$e^{j\pi} = \cos\pi + j\sin\pi = -1 + j\cdot 0 = -1.$$

Değerler birim çemberden okunur: yatay eksen kosinüs, düşey eksen sinüs ekseni; $\pi/2$, $\pi$, $3\pi/2$ açıları çember üzerinde işaretlenir. Genel hâli Euler denklemidir:

$$e^{j\phi} = \cos\phi + j\sin\phi,$$

açı yerine $\omega t + \theta$ da yazılabilir.

### 2.3 Üstel Sinyaller

Gerçel üstel sinyalde üsteki katsayı pozitifse sinyal büyür, negatifse azalır. Önüne bir kosinüs ya da sinüs çarpanı eklenirse büyüyen ya da sönen salınım elde edilir. Karmaşık üstel sinyalin gerçel ve sanal iki bileşeni vardır; bu, az önce Python'da çizilen sinyale benzer.

## 3. Birim Basamak Fonksiyonu

### 3.1 Tanım

Herhangi bir sinyal ileride bazı özel sinyaller cinsinden yazılacaktır. Bunlardan ilki birim basamak (unit step) fonksiyonudur; Heaviside basamak fonksiyonu da denir:

$$u(t) = \begin{cases} 1, & t \ge 0 \\ 0, & t < 0 \end{cases}
\qquad
u[n] = \begin{cases} 0, & n < 0 \\ 1, & n \ge 0 \end{cases}$$

Ayrık zamanda değişken ve parantez değişir, mantık aynıdır (ekrandan, 00:40:00). Slayttaki MATLAB kodu:

```matlab
clc; clear all;
%%
n=-10:10;
x = 0.*n;
for i=1:length(n)
    if (n(i)>=0)
        x(i)=1;
    end
end
stem(n,x,'filled');
```

Kod önce $-10$ ile $10$ arasında ayrık zaman eksenini kurar, sinyali sıfırlarla başlatır, $n \ge 0$ olan elemanları 1 yapar ve `stem` ile çizer. `'filled'` seçeneği grafikteki noktaların biçimini değiştirir.

### 3.2 Ötelenmiş Basamaklar

Hoca $u[n-5]$'in nasıl çizileceğini sordu. Bir öğrenci basamağın sıfırdan değil 5'ten başlayacağını söyledi. Doğrudur: $u[n-5]$ pozitif yönde 5 birim ötelenmiştir; $n = 5, 6, 7, \dots$ için genliği 1'dir ve sonsuza kadar sürer. $u[n+5]$ ise 5 birim geriye (sola) alınmıştır. Önüne 4 gibi bir katsayı gelirse genlik 4 olur.

Ardından iki basamağın toplamı çizildi. Altyazıdaki anlatıma göre sinyal

$$g[n] = 10\,u[n+5] + 10\,u[n-5]$$

biçimindedir.

<!-- BELİRSİZ: bu örneğin slaytı karelerde görünmüyor; ifade altyazıdaki anlatımdan kuruldu. -->

- $10u[n+5]$: $n = -5$'ten itibaren genliği 10 olan basamak.
- $10u[n-5]$: $n = 5$'ten itibaren 10 eklenir.
- Toplam: $n < -5$ için 0; $-5 \le n \le 4$ için 10; $n \ge 5$ için 20.

| $n$ | $\dots, -6$ | $-5$ | $-4 \dots 4$ | $5$ | $6, 7, \dots$ |
|---|---|---|---|---|---|
| $g[n]$ | 0 | 10 | 10 | 20 | 20 |

$n<-5$ bölgesinde değerler sıfırdır, çünkü $u[n]$ doğası gereği negatif $n$ için sıfırdır; $u[n+5]$ ise bu sınırı 5 birim geriye çekmiştir (değerler python ile kontrol edildi).

### 3.3 Parçalı Fonksiyonların Basamakla Yazılması

Basamak fonksiyonu başka bir sinyalin bir kısmını seçip kalanını sıfırlamak için kullanılır (ekrandan, 00:45:00):

$$x(t) = \begin{cases} e^{-t}, & t \ge 0 \\ 0, & t < 0 \end{cases}
\quad\Longrightarrow\quad x(t) = u(t)\,e^{-t}.$$

$e^{-t}$ her yerde tanımlı, azalan bir sinyaldir. $u(t)$, $t<0$ için 0 olduğundan çarpım o bölgeyi sıfırlar; iki yazım aynı sonucu verir. Kırılma noktası 0 değil 5 olsaydı, yani $t<5$ için 0 isteseydik, $u(t-5)$ kullanılırdı: 5'ten önce 0, 5'ten sonra azalan bir sinyal.

### 3.4 Örnek: Tek Atımlık Kare Dalga

Sinyal: $t<0$ için 0, $0 \le t < 1$ için 1, $t \ge 1$ için 0. Bu tek atımlık bir kare dalgadır. $u(t)$'den, 1 birim ötelenmiş $u(t-1)$ çıkarılırsa elde edilir:

$$x(t) = u(t) - u(t-1).$$

Hoca bir soru sordu: Tam $t=1$ anında $x(t)$ kaçtır? Cevap: $u(1) = 1$ ve $u(1-1) = u(0) = 1$ olduğundan $x(1) = 1 - 1 = 0$. Bu, tanımdaki "$t \ge 1$ için 0" koşuluyla uyumludur. Grafikte $t=1$'de değer 1 gibi görünse de bu çizimin görüntüsüdür; 1'den hemen önceki noktada değer 1, tam 1'de 0'dır.

## 4. Dikdörtgen, Rampa ve Diğer Sinyaller

### 4.1 Birim Dikdörtgen

Birim dikdörtgen (unit rectangle), $-\tfrac{1}{2}$ ile $+\tfrac{1}{2}$ arasında 1 olan dikdörtgen sinyaldir; $\mathrm{rect}(t)$ ya da $\Pi(t)$ ile gösterilir. Basamağa çok benzer: iki basamağın farkı gibi düşünülebilir.

### 4.2 Birim Rampa

Rampa fonksiyonu adını görünüşünden alır (ekrandan, 00:50:00):

$$r(t) = \begin{cases} t, & t \ge 0 \\ 0, & t < 0 \end{cases}
\qquad
r(t) = \int_{-\infty}^{t} u(\tau)\,d\tau.$$

Hoca integrali iki parçaya ayırdı: $-\infty$'dan 0'a $\int 0\,d\tau = 0$, 0'dan $t$'ye $\int 1\,d\tau = t$. Yani basamağın altındaki alan sürekli toplanırsa, 0'a kadar alan yoktur, sonra alan sabit hızla artar.

> **Ders sonrası not:** Hoca bu bölümde integrali alınca "unit step bulunduğunu" ve alanın "sabit ivmeyle" arttığını söyledi. Slayttaki tanıma göre birim basamağın integrali birim rampadır (rampanın türevi de basamaktır). Alan zamanla doğrusal, yani sabit hızla (sabit eğimle) artar.

### 4.3 Birim Üçgen

Ardından üçgen sinyale geçildi. Hoca parçaları "$1 - (-t) = t+1$" ve "$1 - t$" olarak söyledi; yani $-1 \le t \le 0$ arasında $t+1$, $0 \le t \le 1$ arasında $1-t$. Bu doğrular iki noktadan geçen doğru denkleminden ya da mutlak değer açılımından çıkar.

<!-- BELİRSİZ: üçgen sinyalin slaytı karelerde görünmüyor; aralıklar altyazıdan kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Bu parçalar birlikte $\Lambda(t) = 1 - |t|$ ($|t| \le 1$), diğer yerlerde 0 biçiminde yazılan birim üçgen sinyalini verir.

### 4.4 Daha Karmaşık Sinyaller

Hoca Doppler sinyali gibi bazı aralıklarda kosinüs içeren, bazı aralıklarda sıfır olan dalga biçimlerini gösterdi. Amaç, bu tür karmaşık sinyalleri temel sinyallerle modelleyebilmektir. Darbe (pulse) sinyalinde bir dikdörtgen işaret zamanda ölçeklenerek daraltılabilir, kendi kopyalarıyla çoğaltılarak bir kare dalga katarı elde edilir. Bu katara sinyalin zarfı (envelope) da denir; haberleşmede taşıyıcı sinyallerde kullanılır, bu derste çok kullanılmayacak. Böyle bir darbe katarı sinüzoidal bir sinyalle çarpılınca belli zaman aralıklarında kendini gösteren salınımlar oluşur.

> **Ders sonrası not:** Hoca Doppler sinyallerinin hastanelerde "yanılmıyorsam tomografide" kullanıldığını söyledi. Tıpta Doppler ilkesi büyük olasılıkla tomografide değil, Doppler ultrasonografide (kan akışı ölçümü) kullanılır.

> **Hocanın vurgusu:** Birim basamak ve sinüzoidal sinyaller önemlidir; dikdörtgen ve üçgen o kadar çok kullanılmayacak. Hepsinden önemlisi dürtü (impuls) sinyalidir.

## 5. Birim Dürtü (Dirac Delta)

### 5.1 Tanım ve Gösterim

Birim dürtüye Dirac delta fonksiyonu ya da impuls fonksiyonu denir; sürekli zamanda $\delta(t)$, ayrık zamanda $\delta[n]$ ile gösterilir. Anlık bir atım, bir birim darbedir. $t = 0$'a yaklaştıkça çok büyük değerler alan, $0$'dan uzaklaştıkça sıfıra giden ve integrali 1'e giden sinyallerin aralığı çok küçük düşünülerek elde edilir. Şeklinin tam ne olduğu önemli değildir. Hoca basitleştirerek $t = 0$'da (ayrık zamanda $n = 0$'da) 1, diğer her yerde 0 diye anlattı.

> **Ek bilgi (derste anlatılmadı):** Ayrık zamanda $\delta[n]$ gerçekten $n=0$'da 1 değerini alır. Sürekli zamanda ise $\delta(0)$ bir sayı değildir; $\delta(t)$ yalnız integral içindeki davranışıyla tanımlanır ve $\int \delta(t)\,dt = 1$ olur. Grafikte okun yanına yazılan değer (alan, "şiddet") budur.

Sistemlerin modellenmesinde, karakteristik özelliklerinin çıkarılmasında ve en basit hâlde yazılmasında dürtüden çok yararlanılacak.

> **Hocanın vurgusu:** Sinyal çok basit görünüyor ama sonraki iki üç bölümün konusu (konvolüsyon vb.) bunun üzerine kurulu ve oradaki işlemler oldukça karmaşık. Bu yüzden şimdiden dikkatle öğrenilmeli.

Grafiklerde $\delta$ dolu bir okla gösterilir (ekrandan, 00:55:00). Slaytta $\delta(t)$'nin yanında $t + 1 + \delta(t)$ çizimi vardır: $t+1$ doğrusu $t=-1$'de sıfırdan geçer, kendi eğimiyle devam eder ve tam $t=0$'da üzerine bir dürtü oku eklenir.

### 5.2 Eleme (Örnekleme) Özelliği

Bir $f(t)$ sinyali $\delta(t)$ ile çarpılıp $-\infty$'dan $\infty$'a integrali alınırsa, $t \ne 0$ olan her yerde çarpım sıfırdır. Yalnız $t = 0$'da katkı vardır, o da $f(0)$'dır:

$$\int_{-\infty}^{\infty} f(t)\,\delta(t)\,dt = f(0).$$

Bunun için $f$'nin $t=0$'da sürekli olduğu varsayılır. Dürtü gerçekte belirli bir $t$ için tanımlı bir değer gibi düşünülmemeli; bu, integralin davranışıyla ilgili matematiksel bir modeldir.

Önüne pozitif bir katsayı gelirse sonuç o katsayıyla ölçeklenir. Hoca öğrencilere sordu:

$$\int_{-\infty}^{\infty} \alpha\, f(t)\,\delta(t-\theta)\,dt = \;?$$

Bir öğrenci $\alpha f(\theta)$ cevabını verdi; doğrudur. $\delta(t-\theta)$ yalnız $t = \theta$ anında katkı verir, o anda fonksiyonun değeri $f(\theta)$'dır, $\alpha$ da sabittir.

Bu yüzden hoca dürtüye örnekleme operatörü (sampling operator) dedi. Bir sinyalden $t = \alpha$ anında örnek almak için $f(t)\,\delta(t-\alpha)$, $t = -\alpha$ anında örnek almak için $f(t)\,\delta(t+\alpha)$ kullanılır.

### 5.3 Bir Fonksiyonun Dürtüyle Çarpımı

Slayt (ekrandan, 01:00:00): $\phi(t)$, $t = 0$'da sürekliyse $\phi(t)\delta(t)$ sadeleştirilebilir mi? Sürekli bir $f(t)$ ile tanımda yerine konursa

$$\int_{-\infty}^{\infty} f(t)\,[\phi(t)\delta(t)]\,dt = \int_{-\infty}^{\infty} [f(t)\phi(t)]\,\delta(t)\,dt = f(0)\,\phi(0).$$

Dolayısıyla

$$\phi(t)\,\delta(t) = \phi(0)\,\delta(t),$$

yani sonuç şiddeti $\phi(0)$ olan ölçeklenmiş bir dürtüdür. Hoca bunun bir sinyali başka bir sinyalin değeriyle ölçeklemeye de yaradığını söyledi. Dürtü $t_0$ kadar ötelenirse sonuç, ötelenen noktadaki sinyal değeridir; bu da ileride örnekleme konusunda kullanılacak.

### 5.4 Dürtünün Belirli İntegrali

$\delta(t)$ yalnız $t = 0$'da katkı verdiği için

$$\int_a^b \delta(t)\,dt = \begin{cases} 1, & a < 0 < b \\ 0, & 0 \notin [a, b] \end{cases}$$

Yani integral aralığı sıfırı içeriyorsa sonuç 1, $a$ ve $b$'nin ikisi de aynı tarafta ise 0'dır. $a = 0$ ya da $b = 0$ olduğunda matematiksel olarak belirsizlik vardır. Bunu önlemek için sınır $0^-$ ya da $0^+$ diye açıkça yazılır:

| İntegral | Aralık 0'ı içeriyor mu? | Sonuç |
|---|---|---|
| $\int_{0^+}^{1} \delta(t)\,dt$ | Hayır | 0 |
| $\int_{0^-}^{1} \delta(t)\,dt$ | Evet | 1 |
| $\int_{-1}^{0^-} \delta(t)\,dt$ | Hayır | 0 |
| $\int_{-1}^{0^+} \delta(t)\,dt$ | Evet | 1 |

### 5.5 Örnek: Dürtü İçeren Bir İntegral

Slayttaki örnekte bir $f(t)$ için $-2$ ile $3$ arasında, içinde bir sabit terim ve üç ötelenmiş dürtü bulunan bir ifadenin integrali isteniyordu. Parantez dağıtılınca dört ayrı integral çıkar. Hocanın anlatımına göre:

- Sabit çarpanlı terim ($2f(t)$ biçiminde): sınırlar sabit, $f$ bilinmeden değeri hesaplanamaz; olduğu gibi kalır.
- $f(t)\,\delta(t+1)$: dürtü $t = -1$'dedir; $-1 \in (-2, 3)$ olduğundan sonuç $f(-1)$.
- $f(t)\,\delta(t-1)$: dürtü $t = 1$'dedir; aralığın içinde, sonuç $f(1)$.
- $f(t)\,\delta(t+3)$: dürtü $t = -3$'tedir; aralığın dışında, sonuç 0.

<!-- BELİRSİZ: bu örneğin slaytı karelerde görünmüyor; dürtülerin katsayıları ve sabit terim altyazıdan tam çıkarılamadı. -->

Sonuç: $\int_{-2}^{3} 2f(t)\,dt + f(-1) + f(1)$ biçiminde (katsayılar slayta bağlı).

### 5.6 Fiziksel Yorum

Dürtü fonksiyonları, çok kısa süre etki eden ve etkisi sinyalin integraline bağlı olan fiziksel sinyalleri modellemek için kullanılır (ekrandan, 01:05:00). Slayttaki örnek: $t = 2$'de çekiç darbesi ya da sopanın topa vurması.

- $f$ kuvveti $m$ kütlesine $t = 1.999$ s ile $t = 2.001$ s arasında etki eder.
- $\int_{1.999}^{2.001} f(t)\,dt = I$ (mekanik impuls, N·s).
- Darbe hızda şu değişimi oluşturur:

$$v(2.001) - v(1.999) = \frac{1}{m}\int_{1.999}^{2.001} f(\tau)\,d\tau = I/m.$$

Çoğu uygulamada bu kuvvet, $t = 2$'de büyüklüğü $I$ olan bir dürtü olarak modellenir.

Hocanın elektrik devresi örneği: Bir devreye $t = 0$'da çok kısa süre enerji verip hemen kesmek, oraya bir birim dürtü uygulamaya eşdeğerdir. Bu kısa sürede hızlı bir akım geçer, kondansatör kısa da olsa dolmaya başlar; kondansatör gerilimi $v(t)$ hızla yükselip sonra azalır. Bu tür anlık açıp kapama davranışları konvolüsyon konusunda ayrıntılı kullanılacak.

### 5.7 Örnek: Dürtülü Bir Sinyalin İntegrali ve Türevi

Son örnekte sabit 1 değerli bir sinyale $t = 1$'de bir birimlik, $t = 2$'de eksi yönde iki birimlik dürtü eklenmişti. Altyazıdaki anlatıma göre sinyal

$$x(t) = 1 + \delta(t-1) - 2\,\delta(t-2)$$

biçimindedir.

<!-- BELİRSİZ: bu örneğin slaytı karelerde görünmüyor; sinyalin başlangıç anı (örneğin $u(t)$ çarpanı) altyazıdan kesinleştirilemedi. -->

İntegrali alan demektir. Sabit kısım yüzünden alan sürekli ve sabit eğimle artar. $t = 1$'de alan aniden 1 artar (sıçrama), sonra aynı eğimle artmaya devam eder. $t = 2$'de alan aniden 2 azalır, sonra yine aynı eğimle sürer.

Tersine, bu integral sinyalinin türevi alınırsa: eğimi 1 olan doğru parçalarının türevi 1'dir; 1 birimlik ani sıçramanın türevi bir birimlik dürtü, 2 birimlik ani düşüşün türevi eksi yönde 2 şiddetli dürtüdür. Böylece ilk sinyal geri elde edilir. Yani sinyaldeki ani sıçramalar türevde dürtü olarak görünür.

## 6. Ayrık Sinyalin Dürtüler Cinsinden Yazılması

Aradan sonra hoca, önceki derste geçen ayrık bir sinyali ele aldı: değerleri sırayla 4, 3, 8, 6 olan, $n = -1$'de 4, $n = 0$'da 3 değerini alan bir $x[n]$.

<!-- BELİRSİZ: sinyalin hangi $n$ değerlerinde 8 ve 6 olduğu altyazıda net söylenmiyor; büyük olasılıkla $n=1$'de 8, $n=2$'de 6. -->

Soru: Bu sinyal birim dürtüler cinsinden nasıl yazılır? Toplam sembolüyle:

$$x[n] = \sum_{k} x[k]\,\delta[n-k].$$

Toplam $-\infty$'dan başlayabilir ya da sinyalin sıfır olmayan bölgesini kapsayan bir aralıkta (örneğin $k = -2$'den 5'e) alınabilir. Her $k$ için $\delta[n-k]$ yalnız $n = k$'de 1'dir; bu yüzden terim, o noktadaki genlik $x[k]$'yi o konuma yerleştirir. O noktada değer yoksa terim sıfırdır. Sürekli zamandaki karşılığı $x(t)\,\delta(t-\alpha)$ gibi ötelenmiş dürtülerle çarpımlardır.

> **Hocanın vurgusu:** Konvolüsyon işlemlerinde bu tür eşitlikler, yani bir sinyalin ötelenmiş Dirac deltalarla çarpımı ve toplamı, çok çok kullanılacak; şimdiden alışın.

## 7. Sistemler ve Blok Diyagramlar

### 7.1 Sistem Kavramı

Sistem, bir giriş sinyalini bir çıkış sinyaline dönüştüren yapıdır; aslında bir fonksiyondur. Gösterim olarak $y(t) = S\{x(t)\}$ ya da $F(x)$ gibi yazımlar kullanılır. $S\,x$ yazımı çarpım gibi algılanmamalıdır. Bu derste tek girişli, tek çıkışlı sistemlere odaklanılacak; $N$ girişli, $M$ çıkışlı sistemler kapsam dışıdır.

Sistemler genellikle blok diyagramlarla gösterilir: giriş, çıkış ve sistemin davranışı oklu kutularla çizilir. Simülasyonda her sistemi uzun kodla yazmak yerine sürükle-bırak araçlar kullanmak daha kolaydır; bu özellikle haberleşme ve kontrol alanında önemlidir.

### 7.2 Temel Sistemler

- **Ölçekleyici (yükselteç, amplifier):** $y(t) = A\,x(t)$. $|A| > 1$ ise yükseltir (amplify), $|A| < 1$ ise zayıflatır (attenuate), $A < 0$ ise tersler (invert). $A$'ya kazanç ya da ölçekleme katsayısı denir.
- **Türev alan sistem:** Girişin türevini verir. Türev özünde farktır: sistemin bir andaki davranışı ile bir önceki andaki davranışı arasındaki fark.
- **İntegral alan sistem (integrator):** Türevin tersi integral, farkın tersi toplamdır. Belli aralıkta sinyalin toplam birikimini gösterir.
- **Zamanda öteleyen sistem:** Sinyali belli bir miktar öteleyip çıkışa verir.
- **Konvolüsyon sistemi:** Girişi öteleyip belli bir sinyalle çarpan sistem gibi görünür; ayrıca anlatılacak.

Çok girişli örnekler (ekrandan, 01:30:00):

| Sistem | Tanım | Blok |
|---|---|---|
| Toplayıcı (summing) | $y(t) = x_1(t) + x_2(t)$ | $x_1$ ve $x_2$, "+" düğümünde toplanır |
| Fark alıcı (difference) | $y(t) = x_1(t) - x_2(t)$ | $x_1$ "+", $x_2$ "−" işaretiyle girer |
| Çarpıcı (multiplier) | $y(t) = x_1(t)\,x_2(t)$ | "×" düğümü |

### 7.3 Ayrık Zamanlı Sistem Örneği: Banka Hesabı

Giriş ve çıkışı ayrık sinyal olan sistemler ayrık zamanlı sistemlerdir. Örnek: Bankada bir miktar paranız var ve belli bir ay sonra hesaptaki parayı bulmak istiyorsunuz. Aylar ayrık olduğu için (birinci ay, ikinci ay, ...) bu ayrık zamanlı bir sistemdir. Hocanın anlatımına göre her ay bir önceki çıkışın 1.01 katı alınır, yani yüzde 1 faiz eklenir ve para katlanarak büyür.

> **Ek bilgi (derste anlatılmadı):** Bu anlatım $y[n] = 1.01\,y[n-1] + x[n]$ biçiminde bir fark denklemiyle yazılabilir. Hoca konuşurken önce "yüzde 10" deyip sonra "yüzde 1, yani 1.01" diye düzeltti.

### 7.4 Sistem Bağlantıları

- **Ardışıl (cascade):** $F$'nin çıkışı $G$'ye girer: $y = G(F(x))$. C'de bir fonksiyonun dönüş değerini başka bir fonksiyona vermeye benzer.
- **Paralel:** $x$ hem $F$'ye hem $G$'ye girer, çıkışlar toplanır: $y = F(x) + G(x)$.
- **Geri beslemeli (feedback):** Çıkış girişe geri döndürülür ve hedefle karşılaştırılır; fark (hata) sisteme verilir. Araç hızının sabitlenmesi ya da bir ortamın sıcaklık kontrolü örnektir. Geri besleme ters işaretlidir: çıkış artıyorsa düzeltme eksi yönde olur.
- **İntegratörlü geri besleme:** O ana kadarki durumların birikimini (integral) ve ardışık durumlar arasındaki farkı (türev) birlikte kullanan sistemler gerçek hayata daha uygundur; kontrolcüler çok kullanır.

## 8. Doğrusallık

Önceki dönem diferansiyel denklemlerde denklemler doğrusal, homojen, sabit katsayılı gibi sınıflara ayrılmıştı. Sistemler de bazı işlemleri kolaylaştırmak için sınıflandırılır. İlk özellik doğrusallıktır.

### 8.1 Tanım

Bir $F$ sisteminin doğrusal olması için iki özelliği birden sağlaması gerekir (ekrandan, 01:35:00):

1. **Çarpımsallık (homojenlik, ölçeklenebilirlik):** $x$ herhangi bir sinyal, $a$ herhangi bir sayı ise $F(ax) = aF(x)$.
2. **Toplamsallık (süperpozisyon, toplanabilirlik):** $x$ ve $\tilde{x}$ herhangi iki sinyal ise $F(x + \tilde{x}) = F(x) + F(\tilde{x})$.

Sözle: sistemden önce ya da sonra ölçeklemek aynı sonucu verir; sistemden önce ya da sonra toplamak aynı sonucu verir. Girişteki genlik ölçeklemesi çıkışa birebir yansıyorsa sistem çarpımsaldır; iki sinyali ayrı ayrı vermek yerine toplamını verince aynı sonuç çıkıyorsa toplamsaldır.

İki özellik tek adımda da kontrol edilebilir (ekrandan, 01:45:00): $a x_1(t)$ girişi $a y_1(t)$, $b x_2(t)$ girişi $b y_2(t)$ veriyorsa, $a x_1(t) + b x_2(t)$ girişi $a y_1(t) + b y_2(t)$ vermelidir. Hoca öğrencilerin tek adımlı kontrolde zorlandığını, iki adımda kontrolün genelde daha kolay olduğunu söyledi.

Doğrusal sistem örnekleri: ölçekleme yapan bütün sistemler, hareketli ortalama, zamanda öteleme, konvolüsyon, modülatör ve örnekleme sistemleri. Doğrusal olmayan örnekler: işaret dedektörleri, bazı durumlarda çarpım sistemleri, karşılaştırıcılar, nicemleyiciler, uyarlanır (adaptif) filtreler.

### 8.2 Örnek: $y(t) = 2x(t) + 3$

Hoca önce $y = 2x + 3$'ün doğrusal olup olmadığını sordu. Bu bir doğru denklemidir, ama lineer değildir; buna afin fonksiyon denir. Sistem olarak $y(t) = 2x(t) + 3$ de doğrusal değildir (ekrandan, 01:40:00).

**Çarpımsallık.** Giriş $x_1(t)$ ise $y(t) = 2x_1(t) + 3$. Giriş $\alpha x_1(t)$ ise çıkış $y_1(t) = 2\alpha x_1(t) + 3$. Soru: $\alpha\,y(t) = y_1(t)$ mi?

$$\alpha\,y(t) = 2\alpha x_1(t) + 3\alpha \quad\ne\quad y_1(t) = 2\alpha x_1(t) + 3.$$

$3\alpha \ne 3$ olduğundan çarpımsallık sağlanmaz. Bir özelliğin sağlanmaması yeterlidir, ama hoca toplamsallığa da baktı.

**Toplamsallık.** $y_1(t) = 2x_1(t) + 3$, $y_2(t) = 2x_2(t) + 3$. Giriş $x_1(t) + x_2(t)$ ise

$$y_3(t) = 2\,[x_1(t) + x_2(t)] + 3 = 2x_1(t) + 2x_2(t) + 3,$$
$$y_1(t) + y_2(t) = 2x_1(t) + 2x_2(t) + 6.$$

$3 \ne 6$; toplamsallık da sağlanmaz. Sistem doğrusal değildir.

### 8.3 Örnek: $y(t) = 2x(t)$

**Toplamsallık.** $y_1 = 2x_1$, $y_2 = 2x_2$, $y_3 = 2(x_1 + x_2) = 2x_1 + 2x_2 = y_1 + y_2$. Sağlanır.

**Çarpımsallık.** $\alpha\,y(t) = 2\alpha x_1(t)$; $\alpha x_1(t)$ girişinin çıkışı $2\alpha x_1(t)$. Eşittir. Sistem doğrusaldır.

> **Hocanın vurgusu:** $y = 3x + 5$ gibi sabit terimli ifadeler afin fonksiyondur; doğru denklemi olmaları onları doğrusal sistem yapmaz.

### 8.4 Örnek: $y(t) = x(t)\cos(2\pi f t)$

Hoca $\cos(2\pi f t)$'nin bir sinyal olup olmadığını sordu. Bir öğrenci $t$'ye bağlı olduğu için sinyal olduğunu söyledi. Hoca şöyle açıkladı: $t$'ye bir değer verildiğinde bu terim sabit bir sayı olur. Burada giriş $x(t)$'dir; $\cos(2\pi f t)$ girişe bağlı değildir, zamana göre değişen bir katsayıdır. Haberleşmede sinyali ölçeklemek (modülasyon) için kullanılır (ekrandan, 01:50:00).

**Toplamsallık.**

$$x_1(t)\cos(2\pi f t) = y_1(t), \qquad x_2(t)\cos(2\pi f t) = y_2(t),$$
$$y_3(t) = [x_1(t) + x_2(t)]\cos(2\pi f t) = x_1(t)\cos(2\pi f t) + x_2(t)\cos(2\pi f t) = y_1(t) + y_2(t).$$

Sağlanır. Girişte yalnız sinyal değiştirildi, zaman değiştirilmedi.

**Çarpımsallık.** $\alpha x(t)$ girişinin çıkışı $\alpha x(t)\cos(2\pi f t)$'dir; bu, $\alpha\,y(t)$'ye eşittir. Sağlanır. Sistem doğrusaldır. Kosinüs, $y = 2x$'teki 2'den farklı değildir; yalnız zamanla değişen bir katsayıdır.

### 8.5 Örnek: $y(t) = x^2(t)$

Karesel sistemler genellikle doğrusal değildir. Çarpımsallık:

$$\alpha\,y(t) = \alpha x^2(t), \qquad \alpha x(t) \text{ girişinin çıkışı} = (\alpha x(t))^2 = \alpha^2 x^2(t).$$

$\alpha \ne \alpha^2$ olduğundan çarpımsallık sağlanmaz; toplamsallığa bakmaya gerek yoktur. Sistem doğrusal değildir.

### 8.6 Örnek: $y(t) = t\,x(t)$

Slayttaki soru: $y(t) = t\,x(t)$ sistemini doğrusallık açısından inceleyiniz (ekrandan, 01:55:00). Burada $t$ giriş değil, bir çarpandır.

**Çarpımsallık.** $\alpha\,y(t) = \alpha\,t\,x(t)$; $\alpha x(t)$ girişinin çıkışı $t\,\alpha\,x(t)$. Karede yazılan: $\alpha \cdot t \cdot x(t) = t \cdot \alpha \cdot x(t)$. Hoca sınıfa sordu; bir öğrenci sağladığını söyledi.

**Toplamsallık.** $y_1(t) = t\,x_1(t)$, $y_2(t) = t\,x_2(t)$; $x_1 + x_2$ girişi için

$$y_3(t) = t\,[x_1(t) + x_2(t)] = t\,x_1(t) + t\,x_2(t) = y_1(t) + y_2(t).$$

Sağlanır. Her iki özellik sağlandığından sistem doğrusaldır.

## 9. Bellek ve Nedensellik

### 9.1 Bellekli ve Belleksiz Sistemler

Slayttaki tanımlar (ekrandan, 02:00:00):

- **Belleksiz (memoryless):** Çıkış yalnız şimdiki girişe bağlıdır. Örnek: ideal yükselteç; mekanik sistemde ideal dişli, aktarım ya da kaldıraç.
- **Bellekli (with memory):** Çıkış geçmişteki ya da gelecekteki girişlere bağlıdır. Örnek: kapasitör ve indüktör gibi enerji depolayan devre elemanları; mekanik sistemlerde yaylar ve hareketli kütleler.

Kare üzerindeki el yazısı örnekler: $y(t) = x(t)$ belleksiz; $y(t) = x(t-1)$ ve $y[n] = x[n+1]$ bellekli.

Hafızalı sistemlerde girişi, çıkışın hesaplandığı an dışındaki zamanlarda saklayan bir mekanizma vardır. Çoğu fiziksel sistemde hafıza enerjinin depolanmasıyla doğrudan ilişkilidir (örneğin kondansatör). Belleksiz bir sistemde gelen veri başka bir yerde saklanmadan doğrudan çıkışa iletilebilir; bellekli sistemde şimdiki veriye ek olarak başka anlardaki verilere ihtiyaç vardır.

### 9.2 Nedensellik

**Nedensel (causal) sistem:** Çıkış yalnız geçmiş ve şimdiki girişlere bağlıdır. Her gerçek fiziksel devre ya da mekanik sistem nedenseldir.

Hoca zaman eksenini geçmiş, şimdi ve gelecek diye ayırdı. Bir şeyin nedeni gelecekte olamaz; ya şimdiyle ya geçmişle ilgili olmalıdır. Hiçbir fiziksel ya da mekanik sistem gelecekten bilgi alarak işlem yapamaz; yapabilseydi şans oyunlarında istenen kadar kazanılabilirdi.

**Soru:** Böyle bir sistem fiziksel olarak mümkün mü? **Cevap:** Gelecekten veri almak fiziksel olarak şu an mümkün değil ama matematiksel olarak tanımlanabilir. Hafızalılık açısından bu sistemler yine incelenir; ayrım iyi yapılmalıdır.

Örnekler: $t$ anında $y(t)$, $x(t)$ ya da $x(t-1)$'e bağlıysa nedensel; $x(t+1)$'e bağlıysa nedensel değildir. Ayrık zamanda $x[n]$ ve $x[n-1]$ nedensel, $x[n+1]$ nedensel değildir.

> **Hocanın vurgusu:** Nedensellik ve bellek incelenirken yalnız girişe ($x$) bakılır. $\cos(\cdot)$ ya da $t$ gibi zamana bağlı katsayılar giriş değildir; nedensellikle ilgileri yoktur. Bellek ile nedensellik de birbirine karıştırılmamalıdır.

<!-- BELİRSİZ: 02:02:36 civarında sorulan ve "değildir" cevabı verilen sistemin tam ifadesi karelerde görünmüyor; hoca cevabı terimdeki kosinüsün giriş olmadığını söyleyerek düzeltiyor. -->

## 10. Zamanla Değişmezlik

Bir sistemde giriş işaretine uygulanan öteleme, çıkış işaretinde de aynı miktarda ötelemeye neden oluyorsa sisteme zamanla değişmeyen (time-invariant) sistem denir (ekrandan, 02:05:00). $x(t)$ girişi $y(t)$ çıkışını veriyorsa, $x(t-t_0)$ girişi $y(t-t_0)$ çıkışını vermelidir.

### 10.1 Örnek: $y[n] = n\,x[n]$

- Normal giriş: $y_1[n] = n\,x_1[n]$.
- Giriş $n_0$ kadar geciktirilir: $x_2[n] = x_1[n-n_0]$. Sisteme verilince $y_2[n] = n\,x_1[n-n_0]$.
- Çıkış aynı miktar geciktirilir ($n$ yerine $n - n_0$): $y_1[n-n_0] = (n-n_0)\,x_1[n-n_0]$.

$$(n - n_0)\,x_1[n-n_0] \;\ne\; n\,x_1[n-n_0].$$

Eşit değildir, çünkü baştaki $n$ çarpanı çıkışta ötelemeden etkilenir ama girişteki ötelemeden etkilenmez. Sistem zamanla değişir.

Buna karşılık $y(t) = 2x(t)$ zamanla değişmez: girişe $t_0$ gecikmesi uygulamak ile çıkışı $t_0$ geciktirmek aynı sonucu verir.

Hoca bu konularla ilgili ek soruların derste çözüleceğini, ders kitabında ve önceki hafta paylaştığı bir üniversitenin DSP sitesinde örnek sorular bulunabileceğini söyledi.

## 11. Kararlılık ve Terslenebilirlik

### 11.1 Kararlılık (BIBO)

Hoca kararlılığın gündelik anlamını sordu; öğrenciler dengeli ve istikrarlı cevaplarını verdi. Sistemlerde de buna yakın bir anlam vardır. Mühendislik uygulamalarının çoğunda sistemin kararlı olması gerekir. Sistem çalışırken öngörülemeyen davranışlar oluyorsa ya da girişteki değişiklikler davranışı çok ciddi bozuyorsa kararlılıktan söz edilemez. Program test ederken uç değerlerle (örneğin sayısal analizde süreksizlik noktaları) test etmek gibi, sistemler de sınır durumlarda çalışmalıdır.

Tanım (ekrandan, 02:10:00): Sınırlı (bounded) bir giriş

$$|x(t)| \le M_x < \infty$$

her zaman sınırlı bir çıkış

$$|y(t)| \le M_y < \infty$$

veriyorsa ($M_x$ ve $M_y$ sonlu pozitif sayılar) sistem sınırlı giriş sınırlı çıkış (BIBO) kararlıdır.

> **Ders sonrası not:** Hoca bu bölümde $x(t)$'nin sınırlı olmasını "enerjisinin sonlu olması" diye de söyledi. BIBO tanımındaki koşul, slaytta görüldüğü gibi, sinyalin genliğinin her anda sınırlı olmasıdır ($|x(t)| \le M_x$); enerjinin sonlu olması farklı bir koşuldur.

**Örnek: $y(t) = e^{x(t)}$.** Giriş sınırlıysa, örneğin $x(t) = \cos t$, üstel ifade de sonlu kalır: $|x(t)| \le M$ ise $e^{x(t)} \le e^{M}$. Sınırlı giriş sınırlı çıkış verdiği için kararlıdır. Girişin kendisi sonsuza giderse çıkış da sonsuza gider, ama BIBO tanımında yalnız sınırlı girişler incelenir.

Hoca ikinci bir örnekte, sınırlı girişe rağmen ifadede $t$ büyüdükçe çıkışı sonsuza götüren bir terim olabileceğini söyledi; o zaman çıkış sınırlı olmaz ve sistem kararlı değildir.

<!-- BELİRSİZ: ikinci örneğin tam ifadesi karelerde görünmüyor. -->

Ders başındaki hız sabitleyici (cruise control) örneği tekrar hatırlatıldı: istenen hız ile ölçülen hız arasındaki fark $K$ katsayısıyla çarpılıp sisteme verilir, $K(x - y)$. Kazanç çok büyük olursa pozitif hata aşırı gaz ekler, hız hedefi aşar (overshoot) ve sistem kararsız olabilir.

### 11.2 Terslenebilirlik

Bir sistemin çıkışı başka bir sistemle giriş değerlerine dönüştürülebiliyorsa sistem terslenebilirdir (ekrandan, 02:15:00). Blok diyagram: $x(t)$ → Sistem → $y(t)$ → Ters sistem → $w(t) = x(t)$.

**Örnek:** $y(t) = 4x(t)$ ise ters sistem

$$w(t) = \frac{1}{4}\,y(t).$$

Her sistemin tersi yoktur, çünkü her fonksiyonun tersi yoktur.

### 11.3 Özellik Özeti

Hoca slayttaki özet tablodan birkaç örneğe baktı:

- Çıkışı yalnız şimdiki girişe bağlı bir sistem belleksizdir.
- Çıkışı $x[n-5], x[n-4], \dots$ gibi önceki ve sonraki değerlere bağlı bir sistem belleklidir.
- Çıkış $-\infty$'dan $n$'ye kadar toplanan değerlere bağlıysa (yani $n+1$'e gitmiyorsa) sistem nedenseldir.

<!-- BELİRSİZ: özet tablosundaki sistemlerin tam ifadeleri karelerde görünmüyor. -->

## 12. Diferansiyel ve Fark Denklemleriyle Tanımlı Sistemler

### 12.1 Sürekli Zaman: Diferansiyel Denklemler

Bazı sistemler diferansiyel denklemlerle tanımlanır. Bu derste doğrusal, sabit katsayılı adi diferansiyel denklemlerle tanımlı sistemler görülecek; giriş $x(t)$ olarak gösterilecek. Slaytta ölçekleme, integral ve türev alma sistemleri örnek olarak verildi.

Örnek: ikinci dereceden RLC devresi. Bir üreteç, bir direnç, bir bobin ve bir kapasitör vardır. Üretecin değeri zamana göre değişirse akım da değişir. Kirchhoff gerilim yasasına göre bobin gerilimi ($L$ ile akımın türevinin çarpımı), direnç gerilimi ($Ri$) ve kapasitör gerilimi toplamı üreteç gerilimine eşittir. Akım yerine $C$ ile kapasitör geriliminin türevinin çarpımı yazılınca ikinci mertebeden bir diferansiyel denklem çıkar. Bunu doğrudan çözmek zordur; Laplace dönüşümü bunun için kullanılacak. Mekanik sistem örneğinde de ikinci mertebeden doğrusal bir sistem vardı.

### 12.2 Ayrık Zaman: Fark Denklemleri

Ayrık zamanlı sistemlerde de benzer özellikler vardır; veriler diziler hâlinde saklanır. Hoca tahtadaki ayrımı hatırlattı:

| Sürekli (continuous) | Ayrık (discrete) |
|---|---|
| $t$, yuvarlak parantez $x(t)$ | $n$, köşeli parantez $x[n]$ |
| İntegral | Toplam (summation) |
| Diferansiyel denklemler | Fark denklemleri (difference equations) |

Fark denklemleri, özyinelemeli (recursive) algoritmaların karakterini gösterir: bir çıkışın bir önceki çıkışla ya da girişin önceki değerleriyle ilişkisini ifade eder.

### 12.3 Örnek: Geri Beslemeli Ayrık Zamanlı Sistem

Slayt (ekrandan, 02:20:00): $x[n]$ bir toplama düğümüne "+" ile girer; çıkış $y[n]$, $a$ katsayısıyla çarpılıp aynı düğüme "−" ile geri beslenir. Toplayıcının çıkışı "Delay by T" (bir birim gecikme) bloğuna girer.

- Gecikmenin girişi: $e[n] = x[n] - a\,y[n]$.
- Çıkış: $y[n] = e[n-1]$.
- Dolayısıyla:

$$y[n] = x[n-1] - a\,y[n-1].$$

Hoca sistemin özelliklerini sordu.

**Bellekli mi?** Belleksiz olması için çıkışın yalnız $n$ anına bağlı olması gerekirdi. Burada $n-1$ anındaki değerlere ihtiyaç var; sistem belleklidir.

**Nedensel mi?** Bir öğrenci evet dedi; gerekçesi, çıkışın yalnız geçmiş ve şimdiki değerlere bağlı olmasıydı. Doğrudur: $n+1$ gibi gelecek değer yoktur; sistem nedenseldir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:40:43): $u[n-5]$ nasıl çizilir?

> **Çözüm:** Basamak 5 birim sağa ötelenir. $n < 5$ için 0, $n \ge 5$ için 1 olur ve sonsuza kadar sürer.

**Soru 2** (derste sözlü, 00:47:13): $x(t) = u(t) - u(t-1)$ için tam $t = 1$ anında $x(t)$ kaçtır?

> **Çözüm:** $u(1) = 1$, $u(0) = 1$, dolayısıyla $x(1) = 1 - 1 = 0$.

**Soru 3** (derste sözlü, 00:58:01): $\int_{-\infty}^{\infty} \alpha\,f(t)\,\delta(t-\theta)\,dt$ nedir?

> **Çözüm:** Dürtü yalnız $t = \theta$'da katkı verir: sonuç $\alpha\,f(\theta)$.

**Soru 4** (derste sözlü, 01:36:17): $y(t) = 2x(t) + 3$ sistemi doğrusal mıdır?

> **Çözüm:** Değildir. $\alpha y = 2\alpha x + 3\alpha$, ama $\alpha x$ girişinin çıkışı $2\alpha x + 3$. Toplamsallıkta da $2x_1 + 2x_2 + 3 \ne 2x_1 + 2x_2 + 6$. Bu bir afin fonksiyondur.

**Soru 5** (ekrandan, 01:50:00): $y(t) = x(t)\cos(2\pi f t)$ sistemi doğrusal mıdır?

> **Çözüm:** Evet. $[x_1 + x_2]\cos(2\pi f t) = y_1 + y_2$ ve $\alpha x \cos(2\pi f t) = \alpha y$. Kosinüs zamana bağlı bir katsayıdır, giriş değildir.

**Soru 6** (derste sözlü, 01:52:35): $y(t) = x^2(t)$ sistemi doğrusal mıdır?

> **Çözüm:** Değildir. $\alpha x^2 \ne \alpha^2 x^2$.

**Soru 7** (ekrandan, 01:55:00): $y(t) = t\,x(t)$ sistemini doğrusallık açısından inceleyiniz.

> **Çözüm:** $\alpha\,t\,x(t) = t\,\alpha\,x(t)$ (çarpımsal) ve $t[x_1 + x_2] = t x_1 + t x_2$ (toplamsal). Sistem doğrusaldır.

**Soru 8** (derste sözlü, 02:05:12): $y[n] = n\,x[n]$ zamanla değişmez midir?

> **Çözüm:** Değildir. Gecikmeli girişin çıkışı $n\,x[n-n_0]$, ötelenmiş çıkış $(n-n_0)\,x[n-n_0]$; eşit değil.

**Soru 9** (ekrandan, 02:20:00): $y[n] = x[n-1] - a\,y[n-1]$ ile tanımlı geri beslemeli sistem bellekli midir, nedensel midir?

> **Çözüm:** Belleklidir ($n-1$ anındaki değerlere ihtiyaç var). Nedenseldir (gelecek değer kullanılmıyor).

## Dersin Toparlaması

Ders iki kısımdan oluştu. İlk kısımda Python'da `numpy` ve `matplotlib` ile zaman ekseni kurma, sinüs ve karmaşık üstel sinyal üretme, sinyali sürekli (`plot`) ve ayrık (`stem`) görünümde çizme ve gerçel ile sanal kısmı alt grafiklerde gösterme uygulamalı olarak gösterildi. Ardından temel sinyaller ele alındı: birim basamak ve parçalı fonksiyonları yazmadaki rolü, dikdörtgen, rampa ve üçgen sinyaller, en önemlisi de birim dürtü ve onun eleme (örnekleme) özelliği. Bir ayrık sinyalin ötelenmiş dürtülerin ağırlıklı toplamı olarak yazılması, konvolüsyona hazırlık olarak vurgulandı.

İkinci kısımda sistemler, blok diyagramlar ve bağlantı biçimleri tanıtıldı; sistem özellikleri (doğrusallık, bellek, nedensellik, zamanla değişmezlik, BIBO kararlılık, terslenebilirlik) örneklerle incelendi. Ders, sürekli zamandaki diferansiyel denklemler ile ayrık zamandaki fark denklemleri arasındaki karşılıkla ve geri beslemeli bir ayrık zamanlı sistem örneğiyle bitti. Hoca sonraki derste bu konularla ilgili ek sorular çözüleceğini ve konuya devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
