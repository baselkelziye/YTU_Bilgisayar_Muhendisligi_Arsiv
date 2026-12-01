# Ders 8 Genişletilmiş Notu: Fourier Serisi Çözümlü Örneği ve Sürekli Zamanlı Fourier Dönüşümü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Fourier serisi çözümlü örneği
- 2. Fourier serisinin Octave ile sentezi ve Gibbs olayı
- 3. Frekans düzleminin uygulamaları
- 4. Fourier serisinden Fourier dönüşümüne
- 5. Dikdörtgen darbenin Fourier dönüşümü ve sinc fonksiyonu
- 6. Sönümlü üstel işaretin Fourier dönüşümü
- 7. Temel Fourier dönüşüm çiftleri
- 8. Fourier dönüşümünün özellikleri
- 9. Modülasyon ve alıcı örneği
- 10. Genel tekrar: limit yaklaşımı, frekans yanıtı ve konvolüsyon örneği
- Örnek Sorular
- Dersin Toparlaması

## 1. Fourier serisi çözümlü örneği

Ders, önceki sınavda sorulan bir Fourier serisi sorusunun çözümüyle başladı. Soru ve işaret ekrandaydı (ekrandan, 00:20:00). Verilen periyodik işaret bir dikdörtgen dalgadır: bir periyot içinde $0<t<2$ aralığında $x(t)=-1$, $2<t<4$ aralığında $x(t)=4$ değerini alır ve bu desen her 4 saniyede tekrarlanır. Grafikte $-4,-2,0,2,4,6,8$ noktaları işaretlidir; yüksek seviye 4, alçak seviye $-1$'dir.

Soru dört maddedir:

- a) İşaretin temel frekansını belirleyiniz.
- b) İşaretin DC bileşeninin değerini bulunuz ($a_0$).
- c) İşaretin Fourier serisi bileşenlerini karmaşık gösterim yöntemiyle bulunuz ($c_k$), sonrasında $a_k$ ve $b_k$ katsayılarını hesaplayınız.
- d) İşaretin frekans spektrumunun ilk üç frekans bileşenini DC terimle birlikte çiziniz ($c_{\pm1},c_{\pm2},c_{\pm3}$).

### 1.1 Temel frekans

Periyot, $x(t)=x(t+T_0)$ eşitliğini sağlayan en küçük $T_0$ değeridir. Hoca, örneğin $-8$'den başlayan daha uzun bir aralığın da tekrar ettiğini ama en küçük değerin aranması gerektiğini vurguladı. $-2$'den $+2$'ye bakıldığında desen bir kez tamamlanır, dolayısıyla

$$T_0=4\ \text{s},\qquad f_0=\frac{1}{T_0}=\frac14=0.25\ \text{Hz}.$$

Birim saniyenin tersi, yani hertzdir. Açısal frekans $\omega_0=2\pi f_0=2\pi\cdot0.25=0.5\pi$ rad/s olur.

### 1.2 DC bileşen

DC bileşen, frekansı sıfır olan bileşendir ve bir periyot boyunca işaretin ortalamasıdır. $a_0$ ile $c_0$ aynı şeydir:

$$a_0=c_0=\frac{1}{T_0}\int_0^{T_0}x(t)\,dt=\frac14\int_0^2(-1)\,dt+\frac14\int_2^4 4\,dt.$$

İlk integral $\frac14\left[-t\right]_0^2=-\frac24$, ikincisi $\frac14\cdot4\left[t\right]_2^4=2$ verir. Sonuç

$$a_0=-\frac12+2=\frac32=1.5.$$

### 1.3 Karmaşık katsayılar $c_k$

Hoca önce katsayı formülünü hatırlattı: işaret bir periyot boyunca bilinen bir işaretle, yani karmaşık üstelle (sinüs ve kosinüslerle) çarpılıp integrali alınır; bu bir tür korelasyondur:

$$c_k=\frac{1}{T_0}\int_0^{T_0}x(t)\,e^{-jk\omega_0t}\,dt.$$

Bu bir integral dönüşümüdür. Genel olarak bir $x(t)$ fonksiyonu, hem $\alpha$'ya hem $t$'ye bağlı bir "ana fonksiyon" (*mother function*) $\varphi(\alpha,t)$ ile çarpılıp $t$'ye göre integrali alınırsa, sonuç yalnız $\alpha$'ya bağlı olur (ekrandan, 00:35:00):

$$X(\alpha)=\int x(t)\,\varphi(\alpha,t)\,dt.$$

Burada $\omega_0=0.5\pi$ sayısal bir değer, $k$ tam sayıdır; sonuç $k$'ya bağlı olacaktır. Üstel fonksiyonun integrali için $\int e^{\alpha t}dt=\frac{e^{\alpha t}}{\alpha}$ kuralı kullanılır.

Yerine yazınca (ekrandan, 00:30:00):

$$c_k=\frac14\left[\int_0^2(-1)\,e^{-jk0.5\pi t}dt+\int_2^4 4\,e^{-jk0.5\pi t}dt\right].$$

İntegraller alınır (ara adım eklendi):

$$\int_0^2(-1)e^{-jk0.5\pi t}dt=\frac{e^{-jk\pi}-1}{jk0.5\pi},\qquad \int_2^4 4e^{-jk0.5\pi t}dt=\frac{4\left(e^{-jk\pi}-e^{-j2k\pi}\right)}{jk0.5\pi}.$$

Şimdi üstel terimler sadeleştirilir. Birim çemberden $e^{-j2\pi k}=\cos(2\pi k)-j\sin(2\pi k)=1$ olur, çünkü $2\pi,4\pi,6\pi,\dots$ hep aynı noktaya düşer. $e^{-jk\pi}=\cos(k\pi)-j\sin(k\pi)=(-1)^k$ olur, çünkü $\pi,2\pi,3\pi,\dots$ sırayla $-1$ ve $+1$ noktalarına düşer, sinüs hep sıfırdır. Böylece köşeli parantezin içi

$$\frac{(-1)^k-1+4(-1)^k-4}{jk0.5\pi}=\frac{5(-1)^k-5}{jk0.5\pi}$$

olur. $\frac14$ ile çarpınca payda $j2\pi k$ olur; paydayı $j$'den kurtarmak için pay ve payda $j$ ile çarpılır ($j^2=-1$):

$$c_k=\frac{5(-1)^k-5}{j2\pi k}=\frac{5j}{2\pi k}\left(1-(-1)^k\right).$$

Bu sonuç ekranda çerçeve içine alındı (ekrandan, 00:40:00). Derste ara adımlarda birkaç işaret hatası yapıldı; hoca bunları ekranda düzeltti, bir öğrenci de unutulan bir işlemi fark edip uyardı. Yukarıdaki türetme düzeltilmiş hâlidir ve sonuç python ile sayısal integralle doğrulandı.

### 1.4 Gerçel katsayılar $a_k$ ve $b_k$

Karmaşık katsayılardan gerçel katsayılara geçiş:

$$a_k=2\,\mathrm{Re}\{c_k\},\qquad b_k=-2\,\mathrm{Im}\{c_k\}.$$

$c_k$'nın gerçel kısmı yoktur, dolayısıyla $a_k=0$: işaretin kosinüs bileşeni yoktur. Sanal kısım $\frac{5}{2\pi k}(1-(-1)^k)$ olduğundan

$$b_k=-\frac{5}{\pi k}\left(1-(-1)^k\right)=\begin{cases}-\dfrac{10}{\pi k}, & k\ \text{tek}\\[2mm] 0, & k\ \text{çift}\end{cases}$$

(ekrandan, 00:40:00).

### 1.5 İlk katsayılar ve frekans spektrumu

$k=1$ için $1-(-1)=2$ olur, $c_1=\frac{5j\cdot2}{2\pi}=\frac{5j}{\pi}$. $k=-1$ için $c_{-1}=-\frac{5j}{\pi}$. $k=\pm2$ için $1-1=0$, yani $c_{\pm2}=0$; bu beklenir, çünkü çift katsayılar sıfırdır. $k=3$ için $c_3=\frac{5j}{3\pi}$, $k=-3$ için $c_{-3}=\frac{5j}{-3\pi}=-\frac{5j}{3\pi}$.

Hoca, yalnız tek harmoniklerin bulunmasını işaretin simetrisiyle ilişkilendirdi: işaret bir tek işaret gibi davranır, bu yüzden yalnız sinüs bileşenleri vardır.

> **Ders sonrası not:** Hoca simetriyi "yatay eksene göre" diye tarif etti. Daha doğru ifade şudur: işaretten DC değer ($3/2$) çıkarılınca kalan $x(t)-3/2$ işareti orijine göre tek simetriktir ($0<t<2$'de $-2.5$, $-2<t<0$'da $+2.5$). Bu yüzden $a_k=0$'dır. Çift harmoniklerin sıfır olması ise ayrıca yarım dalga simetrisinden gelir.

Frekans spektrumu (ekrandan, 00:40:00), frekans ekseni hertz cinsinden:

| Frekans (Hz) | $-0.75$ | $-0.5$ | $-0.25$ | $0$ | $0.25$ | $0.5$ | $0.75$ |
|---|---|---|---|---|---|---|---|
| Katsayı | $-\frac{5j}{3\pi}$ | $0$ | $-\frac{5j}{\pi}$ | $1.5$ | $\frac{5j}{\pi}$ | $0$ | $\frac{5j}{3\pi}$ |
| Genlik | $\approx0.53$ | $0$ | $\approx1.59$ | $1.5$ | $\approx1.59$ | $0$ | $\approx0.53$ |

Frekanslar temel frekansın katlarıdır: $0.25$, $0.5$, $0.75$ ve negatif karşılıkları. İstenirse daha fazla bileşen eklenebilir.

## 2. Fourier serisinin Octave ile sentezi ve Gibbs olayı

Hoca bulunan katsayılarla işareti geri elde etmek için Octave'da (MATLAB ile aynı söz dizimi) kısa bir kod yazdı. Önceki haftada konuşulduğu gibi, frekans spektrumundan işaret elde edilirken negatif ve pozitif frekanslar birleştirilir: pozitif frekansların genliği iki ile çarpılıp toplanır. Fourier serisinin gerçel biçimi

$$x(t)=a_0+\sum_{k}A_k\cos(2\pi kf_0t+\phi_k)$$

şeklindedir. Bütün bileşenler sinüs olduğundan kosinüse $\pi/2$ faz eklenir; genlik de $c_k$'nın iki katı, yani $\frac{10}{k\pi}$ alınır.

Son kod (ekrandan, 00:50:00):

```matlab
f0=0.25;
y=1.5;
fs = 1000;
t = -5:(1/fs):(5-1/fs);
for k=1:2:15
  x = (10/(k*pi)).*cos(2*pi*k*f0*t + pi/2);
  y = y + x;
end
plot(t,y);
```

Kodda $y$ önce DC değer 1.5'tir. Döngüde $k$ yalnız tek değerleri alır (1, 3, 5, ...), çünkü çift katsayılar sıfırdır. Zaman vektörü örnekleme frekansı $f_s$'nin tersi olan örnekleme periyoduyla adım adım ilerler; sıfır dahil edildiği için üst sınır $5-1/f_s$ alınır. İlk denemede frekans değişkeninin adı yanlış yazıldığı için "f undefined" hatası alındı ve kosinüsün içine $t$ yazılması unutulmuştu; ikisi de düzeltildi (ekrandan, 00:45:00).

> **Ders sonrası not:** $\cos(\theta+\pi/2)=-\sin\theta$ olduğundan koddaki terim $-\frac{10}{k\pi}\sin(k\omega_0t)=b_k\sin(k\omega_0t)$ ile aynıdır, yani bulunan $b_k=-10/(k\pi)$ ile tutarlıdır. Python ile kontrol: 45 harmonikle $0<t<2$ aralığında toplam yaklaşık $-1$ çıkar.

Sonuç: $k$ 5'e kadar alındığında kare dalgaya yakın bir şekil çıktı. Hoca öğrencilere neyin artırılması gerektiğini sordu. Örnekleme frekansını artırmak sonucu değiştirmedi; artırılması gereken sinüzoidal bileşen sayısıdır. Üst sınır 15, sonra 45 yapıldığında dalga kareye daha da yaklaştı.

Süreksizlik noktalarında görülen "kulaklar" Gibbs olayıdır: çok sayıda sinüzoid toplandığında süreksizlikte bir birikme oluşur. Bu yüzden pratikte seri belli bir terimde kesilir.

<!-- BELİRSİZ: Hoca kesme ölçütünü "işaretin içindeki DC bileşenin %90'ına ulaşana kadar" diye anlattı; altyazıdan ölçütün tam tanımı (enerji mi, genlik mi) anlaşılmıyor. -->

> **Ek bilgi (derste anlatılmadı):** Gibbs olayında süreksizlikteki aşma, terim sayısı artsa da kaybolmaz; sıçrama yüksekliğinin yaklaşık %9'u kadar kalır, yalnız daha dar bir bölgeye sıkışır. Kesme ölçütü olarak genellikle işaret enerjisinin belli bir yüzdesini taşıyan harmonik sayısı kullanılır.

## 3. Frekans düzleminin uygulamaları

Aradan sonra hoca Fourier ayrışımının (*Fourier decomposition*) uygulamalarına geçti.

**Müziğin ortalama frekansı:** Bir işaretin pozitif frekans bileşenlerinin ortalaması alınarak bir "ortalama frekans" bulunabilir. İki müzikten ortalama frekansı düşük olanın daha yavaş (slow), yüksek olanın daha hareketli olduğu söylenebilir. Frekans düzlemine geçip özellik çıkarmak ve bunun üzerinden yorum yapmak bu tür uygulamaların temelidir.

**Telefon tuşları:** Önceki haftada konuşulduğu gibi, her tuşun işaretinin Fourier serisi ya da dönüşümü alınınca frekans spektrumunda iki bileşen görülür; bu iki frekans tuşun kodudur.

**Müzik bilgisi erişimi örneği:** Hoca bir müzik bilgisi erişimi (*music information retrieval*) sayfasındaki ses gösterimi örneğini açtı (ekrandan, 01:05:00). Üretilmiş saf bir C6 notası yaklaşık 1047 Hz'de tek bir tepe verir. Aynı nota obuayla çalındığında 1047 Hz tepesinin yanında ek bileşenler görülür; klarnette de 1047 Hz tepesi görünür ama farklı ek bileşenlerle. Bu ek bileşenler çalgının tınısıdır. Çalan kişi doğru notaya basmazsa ya da süreleri ayarlayamazsa farklı bir spektrum görülür. Sayfadaki kod parçasında spektrum `scipy.fft` ile hesaplanıp mutlak değeri çizdiriliyordu.

Hoca ayrıca sesler arasındaki farkın da frekansla ilgili olduğunu bir örnekle belirtti: İngilizcedeki "W" sesi Türkçedeki "V" sesine yakındır ama aynı değildir; frekansları farklıdır.

Basit ve periyodik işaretler Fourier serisiyle açılabilir. İşaret periyodik değilse ya da daha karmaşıksa Fourier serisinin genelleştirilmiş hâli olan Fourier dönüşümü kullanılır.

## 4. Fourier serisinden Fourier dönüşümüne

### 4.1 Fikir

Fourier serisi, işaretin temel frekansın katlarından (harmoniklerden) oluştuğu kabulüne dayanır. Periyodik olmayan işaretlerde tek bir $\omega_0$ yoktur. İşaret, farklı $\omega$ frekanslarındaki sinüzoidlerin ve önlerindeki genliklerin toplamı olarak yazılırsa ve bunların hepsi toplanırsa yine orijinal işaret bulunur. Fourier'in düşüncesi de budur. Hoca, bazı istisnalar dışında bunun pratik işaretler için çalıştığını, işaretin yaklaşık %90'ını göstermenin yeterli kabul edildiğini söyledi.

### 4.2 Dönüşüm çifti

Slayttaki tanımlar (ekrandan, 01:10:00):

$$x(t)=\frac{1}{2\pi}\int_{-\infty}^{\infty}X(\omega)\,e^{j\omega t}\,d\omega\qquad\text{(ters Fourier dönüşümü, Fourier integrali)}$$

$$X(\omega)=\int_{-\infty}^{\infty}x(t)\,e^{-j\omega t}\,dt\qquad\text{(Fourier dönüşümü)}$$

Ters dönüşümde $X(\omega)$, Fourier serisindeki $c_k$'nın rolünü oynar; $e^{j\omega t}$ ise $e^{jk\omega_0t}$'nin rolünü oynar. Toplam yerini integrale bırakır, çünkü artık frekansların sürekli bir yelpazesi toplanır. Dönüşümde $k$ yoktur, çünkü $\omega_0$ diye bir şey yoktur.

$e^{-j\omega t}=\cos\omega t-j\sin\omega t$ olduğundan dönüşüm, $x(t)$'nin sonsuz sayıda farklı frekanstaki kosinüs ve sinüslerle çarpılıp toplanmasıdır (hoca buna konvolüsyon ya da korelasyon da dedi). Bu, 1.3'teki integral dönüşümü kalıbına uyar: ana fonksiyon $e^{-j\omega t}$, $\alpha$'nın yerini $\omega$ alır.

Sentez ve analiz ayrımı: Fourier serisinde katsayıları bulmak analiz, katsayılardan işareti kurmak sentezdir. Fourier dönüşümünde de önce işaretin frekans düzlemindeki karşılığı bulunur, sonra $e^{j\omega t}$'lerle çarpılıp $2\pi$ ile normalize edilerek işaret geri elde edilir.

### 4.3 Genlik ve faz

$X(\omega)$, $\omega\in(-\infty,\infty)$ için karmaşık değerli bir fonksiyondur; Fourier serisi katsayıları da karmaşık olabiliyordu (örnekteki $5j/(3\pi)$ gibi). Bu yüzden iki grafik gerekir: $|X(\omega)|$ genlik–frekans, $\angle X(\omega)$ faz–frekans değişimini verir (ekrandan, 01:10:00). Fourier serisinde de $c_k$'nın büyüklüğü frekans bileşeninin genliğini, açısı ise faz kaymasını söylüyordu.

### 4.4 Gösterimler ve bakış açısı

Slayttaki gösterimler (ekrandan, 01:15:00):

- $x(t)\leftrightarrow X(\omega)$
- $X(\omega)=\mathcal{F}\{x(t)\}$: $\mathcal{F}\{\cdot\}$, $x(t)$'ye uygulanıp $X(\omega)$'yı veren bir operatördür.
- $x(t)=\mathcal{F}^{-1}\{X(\omega)\}$: ters operatör $\omega$'dan $t$'ye geçirir.

$\omega=2\pi f$ ve $2\pi$ sabit olduğundan dönüşüm $X(f)$ biçiminde de yazılabilir. $x(t)$ zaman düzlemi, $X(\omega)$ frekans düzlemi tanımıdır. Slayttaki benzetmeye göre $X(\omega)$'ya bakmak işaretin röntgenini çekmek gibidir: işaretin içinde hangi karmaşık sinüzoidden ne kadar olduğunu gösterir. Bu bakış bir sisteme de uygulanabilir; örneğin $y(t)=x(t)^2$ gibi bir sistemin çıkışına bakarak sistemin nasıl çalıştığı, kararlı olup olmadığı incelenebilir. $x(t)$, $X(\omega)$'yı; $X(\omega)$ da $x(t)$'yi tamamen belirler.

Dönüşümün en bilinen faydası konvolüsyondur: sınavdaki gibi iki işaretin konvolüsyonunda örtüşmeleri ve sınırları bulmak zordur; frekans düzleminde bu işlem sıradan çarpmaya dönüşür. Diferansiyel denklemleri çözmek de kolaylaşır.

## 5. Dikdörtgen darbenin Fourier dönüşümü ve sinc fonksiyonu

### 5.1 Hesap

$p_\tau(t)$ işareti $-\tau/2<t<\tau/2$ aralığında 1, dışında 0'dır. Periyodik görünse de değildir; aralık dışında hep sıfırdır, bu yüzden Fourier serisiyle değil Fourier dönüşümüyle incelenir. İşaret yalnız bu aralıkta 1 olduğundan

$$P_\tau(\omega)=\int_{-\tau/2}^{\tau/2}e^{-j\omega t}\,dt=\left.\frac{e^{-j\omega t}}{-j\omega}\right|_{-\tau/2}^{\tau/2}=\frac{2}{\omega}\cdot\frac{e^{j\omega\tau/2}-e^{-j\omega\tau/2}}{2j}.$$

Euler formülünden $\cos\theta=\frac{e^{j\theta}+e^{-j\theta}}{2}$, $\sin\theta=\frac{e^{j\theta}-e^{-j\theta}}{2j}$ olduğundan son kesir $\sin(\omega\tau/2)$'dir:

$$P_\tau(\omega)=\frac{2\sin\left(\frac{\omega\tau}{2}\right)}{\omega}$$

(ekrandan, 01:20:00). Python ile sayısal integralle doğrulandı.

### 5.2 Şekli

Hoca öğrencilere bu dönüşümün grafiğinin nasıl görüneceğini sordu. Yanıt: sönümlü bir sinüs. $\sin$ değeri $-1$ ile $+1$ arasında kalır ama $1/\omega$ ile bölündüğü için $\omega$ büyüdükçe salınımlar zayıflar. Slaytta $\tau=1/2$ için çizim vardır: eğri $\pm2/\omega$ zarfı arasında salınır, tepe değeri $\omega=0$'da $0.5$'tir. Frekans arttıkça genlikler azalır: zamanda kare olan işaretin frekans düzleminde sonsuz sayıda bileşeni vardır ama yüksek frekanslı bileşenler küçüktür.

Bu biçimdeki fonksiyona sinc denir; matematiksel olarak paydası ve payı $x$'e bağlıdır ($\sin x/x$ biçimi). $x=0$'da $0/0$ belirsizliği vardır; L'Hôpital kuralıyla pay ve paydanın türevi alınarak bu noktadaki değer bulunur.

> **Ders sonrası not:** Hoca tepe değeri için "ikiye ulaşacak" ve sinc'in "$t=0$ anında sonsuzdan başladığını" söyledi. Doğrusu: $\lim_{x\to0}\frac{\sin x}{x}=1$ olduğundan sinc sıfırda sonludur. $P_\tau(\omega)$'nın tepe değeri $\lim_{\omega\to0}\frac{2\sin(\omega\tau/2)}{\omega}=\tau$'dur; slayttaki $\tau=1/2$ için 0.5.

Slayttaki gibi pay ve payda $\pi$ ile çarpılıp bölünerek ifade normalize sinc biçimine getirilebilir; hoca bu manipülasyonun çok önemli olmadığını, fonksiyonun şeklinin bilinmesi gerektiğini söyledi.

### 5.3 Genlik ve faz gösterimi

Bu dönüşüm gerçeldir, sanal kısmı yoktur; tek bir grafikle çizilebilir. Karmaşık düzlemde pozitif gerçel bir sayının açısı 0'dır; negatif gerçel sayı ise ters yönü gösterir. Genlik–faz çizimi için dönüşümün mutlak değeri alınır (negatif loblar yukarı katlanır); dönüşümün negatif olduğu aralıklarda faz atlar.

> **Ek bilgi (derste anlatılmadı):** Gerçel bir sayı negatif olduğunda açısı $\pm\pi$ alınır. Bu yüzden $P_\tau(\omega)$'nın faz grafiği, dönüşümün işaret değiştirdiği her sıfır geçişinde 0 ile $\pm\pi$ arasında sıçrar.

Hoca, Fourier integralinin uzun bir süreç olduğunu, bunun yerine Fourier dönüşüm tablolarının kullanılacağını söyledi. $u(t)$, $\delta(t)$, $e^{-at}$ gibi temel işaretlerin dönüşümleri bilinince diğerleri türetilebilir. Amaç integral çözdürmek değildir; tabloları ve özellikleri anlamak yeterlidir.

## 6. Sönümlü üstel işaretin Fourier dönüşümü

### 6.1 İşaret

$x(t)=e^{-bt}u(t)$, $b>0$ (ekrandan, 01:25:00). $u(t)$, $t\ge0$ için 1, $t<0$ için 0'dır; bu yüzden işaret sıfırdan itibaren 1 değerinden başlar ve söner. $e^{-t}=1/e^{t}$ olduğundan $t$ büyüdükçe değer sıfıra gider. $b$, sönümün ne kadar hızlı olduğunu (eğimi) belirleyen katsayıdır.

### 6.2 Hesap

$u(t)$ yüzünden integral 0'dan başlar:

$$X(\omega)=\int_0^{\infty}e^{-bt}e^{-j\omega t}dt=\int_0^{\infty}e^{-(b+j\omega)t}dt=\left.\frac{e^{-(b+j\omega)t}}{-(b+j\omega)}\right|_0^{\infty}.$$

Hoca, "$-t$"nin bir arada görülmesi gerektiğini özellikle vurguladı: eksi işareti parantezin içine dağıtılırsa $t\to\infty$ yazıldığında ifade $e^{+\infty}$ gibi görünüp yanıltabilir. $-t$ birlikte görülürse $t\to\infty$'da üs $-\infty$'a gider ve $e^{-\infty}=0$ olur. Bunun için $b>0$ gerekir. Alt sınır $t=0$'da $e^0=1$ gelir:

$$X(\omega)=0-\frac{1}{-(b+j\omega)}=\frac{1}{b+j\omega}.$$

Python ile sayısal integralle doğrulandı.

### 6.3 Genlik ve faz

Sonuç karmaşıktır (ekrandan, 01:25:00):

$$|X(\omega)|=\frac{1}{\sqrt{b^2+\omega^2}},\qquad \angle X(\omega)=-\tan^{-1}\left(\frac{\omega}{b}\right).$$

Genlik, payın büyüklüğünün paydanın büyüklüğüne bölümüdür; paydanın büyüklüğü gerçel ve sanal kısımların karelerinin toplamının kareköküdür.

### 6.4 MATLAB ile çizim ve simetri

Slaytta $b=10$ için çizim ve komutlar vardır (ekrandan, 01:30:00):

```matlab
w=-100:0.2:100;
b=10;
X=1./(b+j*w);
subplot(2,1,1); plot(w,abs(X))
xlabel('Frequency \omega (rad/sec)')
ylabel('|X(\omega)| (volts)'); grid
subplot(2,1,2); plot(w,angle(X))
xlabel('Frequency \omega (rad/sec)')
ylabel('<X(\omega) (rad)'); grid
```

Genlik grafiğinin tepesi $\omega=0$'da $1/b=0.1$'dir (birim teknik olarak V/Hz). Faz grafiği $\omega=-100$'de yaklaşık $+1.47$ rad'dan $\omega=100$'de yaklaşık $-1.47$ rad'a iner. Slayttaki not: genlik grafiği çift simetrili, faz grafiği tek simetrilidir ve bu her gerçel değerli işaret için doğrudur. Hoca bunun ispatına girmedi.

### 6.5 $b$'nin etkisi

Hoca $b$ değiştirilirse ne olacağını sordu. $b$ büyüdükçe işaret zamanda çok daha hızlı söner; frekans düzlemindeki karşılığı ise daha açılmış (genişlemiş) bir eğridir. Hoca $b$ çok büyütüldüğünde işaretin bilinen bir işarete, dürtüye yaklaştığını ve frekans düzleminde eğrinin açıla açıla düz bir işarete (1'e) ulaşacağını söyledi; dürtünün Fourier dönüşümü de 1'dir.

> **Ders sonrası not:** $e^{-bt}u(t)$ kendisi $b\to\infty$ iken sıfıra gider (dönüşümü $1/(b+j\omega)\to0$). Dürtüye yaklaşan, alanı 1'de tutulan $b\,e^{-bt}u(t)$ işaretidir; onun dönüşümü $\frac{b}{b+j\omega}$, $b\to\infty$ iken her $\omega$ için 1'e gider. Hocanın vardığı sonuç bu normalize biçim için doğrudur.

## 7. Temel Fourier dönüşüm çiftleri

Slayttaki tablo (ekrandan, 01:35:00):

| $x(t)$ | $X(\omega)$ |
|---|---|
| $1,\ -\infty<t<\infty$ | $2\pi\delta(\omega)$ |
| $u(t)$ | $\pi\delta(\omega)+\dfrac{1}{j\omega}$ |
| $-0.5+u(t)$ | $\dfrac{1}{j\omega}$ |
| $\delta(t)$ | $1,\ -\infty<\omega<\infty$ |
| $\cos(\omega_0t)$ | $\pi[\delta(\omega+\omega_0)+\delta(\omega-\omega_0)]$ |
| $\sin(\omega_0t)$ | $j\pi[\delta(\omega+\omega_0)-\delta(\omega-\omega_0)]$ |
| $e^{j\omega_0t}$ | $2\pi\delta(\omega-\omega_0)$, $\omega_0$ gerçel |

Hocanın açıklamaları:

- **Sabit işaret 1:** Bütün zamanlarda sabit olan işaretin dönüşümü, frekans düzleminde $2\pi$ genlikli bir dürtüdür. İntegral doğrudan alınırsa $e^{-j\omega t}/(-j\omega)$ sınırlarda tanımsız kalır; hoca bunun sonucun ispatına girmedi.
- **$u(t)$:** İntegral $0$'dan $\infty$'a alınır, $\frac{e^{-j\omega t}}{-j\omega}$ ifadesinden $\frac{1}{j\omega}$ elde edilir. Buna ek olarak $\pi\delta(\omega)$ terimi gelir; $u(t)$'den $0.5$ çıkarılırsa bu terim kaybolur ve dönüşüm yalnız $1/(j\omega)$ olur. Hoca bunun ispatına girmedi.
- **$\delta(t)$:** Dürtü yalnız $t=0$'da etkili olduğundan integral, $e^{-j\omega t}$'nin $t=0$'daki değerine, yani 1'e eşittir.
- **Kosinüs:** Kosinüsün doğrudan integrali zordur; Euler formülüyle $\cos\omega_0t=\frac{e^{j\omega_0t}+e^{-j\omega_0t}}{2}$ yazılır, $e^{-j\omega t}$ ile çarpılınca iki integral çıkar. Sonuç $\pm\omega_0$'da $\pi$ genlikli iki dürtüdür.
- **Sinüs:** Euler formülünde arada eksi ve paydada $2j$ vardır. Sonuç: $-\omega_0$'da $j\pi$, $+\omega_0$'da $-j\pi$ genlikli iki dürtü.
- **Karmaşık üstel:** $e^{j\omega_0t}$, $\omega_0$ kadar ötelenmiş, $2\pi$ genlikli bir dürtü verir.

### 7.1 Ötelenmiş dürtü ve ötelenmiş sinüzoidler

$\delta(t-c)$'nin dönüşümü: integral yalnız $t=c$'de katkı verir, dolayısıyla sonuç $e^{-j\omega c}$'dir. Yani işarette $c$ kadar öteleme, dönüşüme $e^{-j\omega c}$ çarpanı ekler. Aynı mantıkla kosinüs $\phi$ kadar ötelenirse kosinüsten gelen iki dürtüye $e^{\mp j\phi}$ çarpanları gelir; sinüste de benzer şekilde $e^{-j\phi}$ ve $e^{j\phi}$ çarpanları eklenir.

> **Ek bilgi (derste anlatılmadı):** Euler formülünden $\cos(\omega_0t+\phi)=\frac{e^{j\phi}e^{j\omega_0t}+e^{-j\phi}e^{-j\omega_0t}}{2}$ olduğundan $\cos(\omega_0t+\phi)\leftrightarrow\pi\left[e^{-j\phi}\delta(\omega+\omega_0)+e^{j\phi}\delta(\omega-\omega_0)\right]$ elde edilir.

## 8. Fourier dönüşümünün özellikleri

### 8.1 Özellik tablosu

Slayttaki tablo (ekrandan, 01:40:00):

| Özellik | $x(t)$ | $X(\omega)$ |
|---|---|---|
| Doğrusallık | $ax(t)+bv(t)$ | $aX(\omega)+bV(\omega)$ |
| Zamanda öteleme | $x(t-c)$ | $e^{-j\omega c}X(\omega)$ |
| Zamanda ölçekleme | $x(at),\ a\ne0$ | $\frac{1}{a}X(\omega/a)$ |
| Zamanda ters çevirme | $x(-t)$ | $X(-\omega)$; $x$ gerçelse $\overline{X(\omega)}$ |
| $t^n$ ile çarpma | $t^nx(t)$ | $j^n\frac{d^n}{d\omega^n}X(\omega)$ |
| Karmaşık üstelle çarpma | $e^{j\omega_0t}x(t)$ | $X(\omega-\omega_0)$ |
| Sinüsle çarpma | $\sin(\omega_0t)x(t)$ | $\frac{j}{2}[X(\omega+\omega_0)-X(\omega-\omega_0)]$ |
| Kosinüsle çarpma | $\cos(\omega_0t)x(t)$ | $\frac12[X(\omega+\omega_0)+X(\omega-\omega_0)]$ |
| Zamanda türev | $\frac{d^n}{dt^n}x(t)$ | $(j\omega)^nX(\omega)$ |
| Zamanda integral | $\int_{-\infty}^{t}x(\lambda)d\lambda$ | $\frac{1}{j\omega}X(\omega)+\pi X(0)\delta(\omega)$ |
| Zamanda konvolüsyon | $x(t)*h(t)$ | $X(\omega)H(\omega)$ |
| Zamanda çarpma | $x(t)w(t)$ | $\frac{1}{2\pi}X(\omega)*W(\omega)$ |
| Parseval (genel) | $\int x(t)\overline{v(t)}dt$ | $\frac{1}{2\pi}\int X(\omega)\overline{V(\omega)}d\omega$ |
| Parseval (enerji) | $\int x^2(t)dt$ | $\frac{1}{2\pi}\int\lvert X(\omega)\rvert^2d\omega$ |
| Dualite | $X(t)$ | $2\pi x(-\omega)$ |

> **Ders sonrası not:** Slayttaki ölçekleme satırında $\frac1a$ yazıyor; genel doğru biçim $\frac{1}{|a|}X(\omega/a)$'dır. Hoca anlatırken mutlak değeri söyledi.

### 8.2 Hocanın tablo üzerindeki açıklamaları

- **$t^n$ ile çarpma:** Örneğin $x(t)=\cos t$ ise $t^2\cos t$'nin dönüşümü için $\cos t$'nin dönüşümünün $\omega$'ya göre iki kez türevi alınır ve $j^2$ ile çarpılır.
- **Karmaşık üstelle çarpma:** Ötelemenin tam tersidir; frekansta $\omega_0$ kadar öteleme demektir. Sinüs ve kosinüsle çarpma, Euler formülüyle iki karmaşık üstelle çarpmaya dönüşür; bu yüzden Euler formülü önemlidir.
- **Türev:** $y(t)$'nin dönüşümü sadece $Y(\omega)$'dır; yalnız değişken dönüşür. $y(t)$'nin ikinci türevinin dönüşümü $(j\omega)^2Y(\omega)$'dır. Diferansiyel denklemlerde bu özellik çok kullanılır: hoca örnek olarak $y$'nin türevlerinin $x$'in türevine eşitlendiği bir sistem yazdı; her türev $j\omega$ çarpanına dönüşür.
- **İntegral:** $\frac{1}{j\omega}X(\omega)$ ve buna eklenen bir terimden oluşur.
- **Konvolüsyon:** Sınavda zorlayan konvolüsyon, dönüşümler çarpılıp ters dönüşüm alınarak daha hızlı hesaplanır. Zamanda iki işareti çarpmak frekansta konvolüsyondur.

> **Hocanın vurgusu:** Parseval ve enerji teoremlerine çok bakmaya gerek yok; ama türev, integral, kosinüsle çarpma, sinüsle çarpma ve karmaşık üstelle çarpma özellikleri önemli.

Bu özellikler bilinirse Fourier integralini her seferinde almaya gerek kalmaz. Periyodik bir işareti analiz etmek de aslında katsayıları bulup işareti kosinüs ve sinüsler cinsinden yazmaktır.

### 8.3 Doğrusallık

Doğrusallık (süperpozisyon): işaret parçalar hâlinde yazılabiliyorsa, örneğin $2x(t)+4y(t)$, her parçanın dönüşümü ayrı alınıp toplanabilir: $2X(\omega)+4Y(\omega)$. Sabit çarpanlar dışarı alınır.

### 8.4 Zamanda öteleme

Slaytta "gerçekten önemli" diye işaretlenmiştir (ekrandan, 01:45:00): $x(t)\leftrightarrow X(\omega)$ ise $x(t-c)\leftrightarrow X(\omega)e^{-jc\omega}$. $c>0$ ise $x(t-c)$ bir gecikmedir.

- Genliği değiştirmez: $|X(\omega)e^{-jc\omega}|=|X(\omega)|$. Yani öteleme, işareti kurmak için her sinüzoidden ne kadar gerektiğini değiştirmez. Örneğin bir frekansta $\pi$ genlik varsa ötelemeden sonra da $\pi$ olur.
- Fazı değiştirir: orijinal faza frekansla doğrusal artan bir terim eklenir. Zamanda öteleme, frekans bileşenlerinde "doğrusal" faz kaymasına karşılık gelir. Slayta göre bu, ses, haberleşme ve radar gibi alanlardaki pratik sorunları anlamakta sık kullanılır.

> **Ders sonrası not:** Eklenen faz terimi $\angle e^{-jc\omega}=-c\omega$'dır, yani eğimi $-c$ olan bir doğru: $\angle\{X(\omega)e^{-jc\omega}\}=\angle X(\omega)-c\omega$.

### 8.5 Zamanda ölçekleme

$x(at)\leftrightarrow\frac{1}{|a|}X(\omega/a)$, $a\ne0$. Örnek: $x(t)$ işaretinde $x(2t)$ alınınca sıfırdaki değer yerinde kalır, $t=4$'teki değer $t=2$'ye, $t=7$'deki değer $t=3.5$'e gelir; işaret sıkışır. Açmak için $a=1/2$ kullanılır.

$a>1$ ise işaret daha hızlı değişir (*wiggle faster*) ve daha yüksek frekanslara ihtiyaç duyar; $a<1$ ise işaret yavaşlar, daha az frekans gerekir. $x(2t)$'de zamanda daralan işaretin spektrumu genişler; $x(t/2)$'de zamanda genişleyen işaretin spektrumu daralır. Kısaca: süre arttıkça bant genişliği azalır, süre azaldıkça bant genişliği artar.

### 8.6 Zamanda ters çevirme

$x(-t)$'nin dönüşümü $X(-\omega)$'dır; $x(t)$ gerçelse bu, $X(\omega)$'nın karmaşık eşleniğidir. Slaytta tanım integraline yerine konarak gösterilmiştir.

## 9. Modülasyon ve alıcı örneği

### 9.1 Neden modülasyon?

Bir ses radyoyla ya da telefon hattıyla aktarılacaksa, insan sesinin frekans aralığı (hocaya göre 20 kHz'e kadar) taşıma kanalının çalıştığı frekansla uyuşmaz. İşareti kanala uygun hâle getiren işleme modülasyon denir. Modülasyon bir çarpma işlemidir; işaret genellikle kosinüs ya da sinüsle çarpılır.

### 9.2 Karmaşık üstel modülasyon

İşaret $e^{j\omega_0t}$ ile çarpılınca (hem kosinüs hem sinüsle çarpmış olunur) dönüşüm $\omega_0$ kadar ötelenir: $e^{j\omega_0t}x(t)\leftrightarrow X(\omega-\omega_0)$. Ters işlem yapılınca orijinal veri geri elde edilir. Çok yüksek frekanstaki bir veri bu tür bir çarpmayla daha alt frekansa çekilebilir; radyolar bunu kullanır.

### 9.3 Gerçel sinüzoid modülasyonu

Slayttaki türetme (ekrandan, 01:50:00), Euler formülü, doğrusallık ve karmaşık üstel modülasyon özelliğine dayanır:

$$\mathcal{F}\{x(t)\cos(\omega_0t)\}=\mathcal{F}\left\{\tfrac12\left[x(t)e^{j\omega_0t}+x(t)e^{-j\omega_0t}\right]\right\}=\tfrac12\left[\mathcal{F}\{x(t)e^{j\omega_0t}\}+\mathcal{F}\{x(t)e^{-j\omega_0t}\}\right]$$

$$=\tfrac12\left[X(\omega-\omega_0)+X(\omega+\omega_0)\right].$$

Sonuç: $x(t)\cos(\omega_0t)\leftrightarrow\frac12[X(\omega+\omega_0)+X(\omega-\omega_0)]$ (birinci terim aşağı, ikinci terim yukarı kaydırma). İlgili sonuç: $x(t)\sin(\omega_0t)\leftrightarrow\frac{j}{2}[X(\omega+\omega_0)-X(\omega-\omega_0)]$.

Kosinüs $-1$ ile $+1$ arasında değer alır. Sonuçta işaretin spektrumu şekli değişmeden $\pm\omega_0$ çevresine taşınır. Sinüsle çarpılsaydı gerçel yerine sanal bir sonuç elde edilirdi. Anten ve elektromanyetik yayılımda, radyolarda bu çok kullanılır.

### 9.4 Frekans paylaşımı ve modem

Modem, modülasyon–demodülasyon demektir; gelen ve giden işaretler modüle ve demodüle edilerek bilgisayar internete bağlanır. Radyolarda frekans paylaşımı vardır: dinlenmek istenen radyonun frekansı ayarlanır, alıcı o frekanstaki veriyi alıp demodüle eder. Zaman paylaşımı olsaydı bir radyoyu dinlerken başka bir radyo dinlenemezdi; tıpkı mikrofonun kimdeyse yalnız onun konuşması gibi. Frekans paylaşımı herkesin farklı kanallardan aynı anda "konuşmasını" sağlar. Frekans hertz cinsinden verildiğinde $\omega=2\pi f$ ile açısal frekansa çevrilir.

<!-- BELİRSİZ: Hoca slayttaki yayın bantlarını (AM, FM, cep telefonu) okudu; altyazıda FM için "1100 MHz" geçiyor, slayt karesi yok. FM yayın bandı büyük olasılıkla yaklaşık 100 MHz civarındadır. -->

Osilatörler (frekans üreteçleri) farklı kullanıcıların işaretlerinin birbirine karışmamasını sağlar. Bunlara taşıyıcı işaret denir. Hoca bunu mektuba benzetti: mektup zarfa konup gönderilir; burada da işaret iki frekansın bulunduğu aralığa "bindirilir" (zarf, *envelope*) ve karşı tarafa aktarılır. Bir RLC devresi de analog açıdan böyle bir işlev görebilir.

### 9.5 Alıcı örneği

Slayttaki alıcı (ekrandan, 01:55:00) şu bloklardan oluşur:

```text
Anten -> Yükselteç ve filtre -> Çarpıcı (demodülatör) -> Yükselteç ve filtre -> Hoparlör
                                    ^
                                    |
                           Osilatör: cos(w0 t)
```

Anten girişinde istenen işaret $\pm\omega_0$ çevresindedir; yanında başka vericilerin işaretleri de vardır. Filtre bu diğer işaretleri kaldırır; slaytta filtrenin bir RLC devresiyle istenmeyen bantları bastırdığı varsayılır: $Y(\omega)=H(\omega)X(\omega)$. Ardından demodülasyon için yine osilatörden gelen $\cos(\omega_0t)$ ile çarpılır; ötelenmiş işaret eski hâline döndürülür ve karşı tarafın hoparlöründen duyulur. Filtre, taşıma sırasında oluşan bozulmaları gidermek için de kullanılır. Bilgisayarda filtrelemek, istenmeyen bileşenlerin dizideki değerlerini sıfırlamak gibidir.

### 9.6 Parseval ve dualite

Zaman düzlemindeki enerji, frekans düzlemindeki enerjinin $\frac{1}{2\pi}$ ile çarpımına eşittir. Dualite: zamandan frekansa giderken kullanılan ilişki tersten de geçerlidir. Zamanda öteleme frekansta üstel çarpana, frekansta öteleme (üstelle çarpma) zamanda ötelemeye karşılık gelir. $t^n$ ile çarpma frekansta türev, zamanda türev frekansta $(j\omega)^n$ ile çarpmadır. Konvolüsyon ve çarpma da birbirinin dualidir.

## 10. Genel tekrar: limit yaklaşımı, frekans yanıtı ve konvolüsyon örneği

### 10.1 Amaç

Hoca, öğrencilerle paylaştığı ek bir slayt üzerinden konuyu baştan tekrar etti. Amaç, herhangi bir işareti daha bilindik ve basit işaretler cinsinden yazmaktır. İşaret periyodikse Fourier serisi, periyodik değilse Fourier dönüşümü kullanılır; periyodik işaretler de Fourier dönüşümüyle incelenebilir. Hoca, derste çözülen örneği Fourier dönüşümüyle de çözmeyi alıştırma olarak önerdi.

### 10.2 Periyot sonsuza giderken

Periyodik olmayan işaret, periyodu sonsuz olan bir işaret gibi düşünülür: işaretin $-\infty$'daki noktası ile $+\infty$'daki noktası bir periyodun iki ucu sayılır. Slaytta periyodu $2T$, $4T$, $8T$ olan işaretlerin spektrumları gösterilir; periyot uzadıkça spektrumda daha fazla (daha sık) bileşen görülür. Limit ilişkileri (ekrandan, 02:00:00):

$$x_{T_0}(t)=\frac{1}{2\pi}\sum_{k=-\infty}^{\infty}(T_0a_k)\,e^{j\omega_0kt}\left(\frac{2\pi}{T_0}\right)\ \longmapsto\ x(t)=\frac{1}{2\pi}\int_{-\infty}^{\infty}X(j\omega)e^{j\omega t}d\omega\quad\text{(Fourier sentezi)}$$

$$\lim_{T_0\to\infty}\frac{2\pi}{T_0}=d\omega,\qquad \lim_{T_0\to\infty}\frac{2\pi}{T_0}k=\omega,\qquad \lim_{T_0\to\infty}T_0a_k=X(j\omega)$$

$$T_0a_k=\int_{-T_0/2}^{T_0/2}x_{T_0}(t)e^{-j\omega_0kt}dt\ \longmapsto\ X(j\omega)=\int_{-\infty}^{\infty}x(t)e^{-j\omega t}dt.$$

Literatürde $X(\omega)$ yerine $X(j\omega)$ yazımı da sık görülür. İkisi aynıdır; $j$ yalnız dönüşümün karmaşık olduğunu göstermek için yazılır, sonuç yine $\omega$'ya bağlıdır ($j=\sqrt{-1}$).

### 10.3 Dürtü yanıtı ve frekans yanıtı

Hoca öğrencilere $h(t)$'nin özel adını sordu; yanıt dürtü yanıtıdır (*impulse response*). Onun frekans düzlemindeki karşılığı $H(\omega)$ ya da $H(f)$ frekans yanıtıdır (*frequency response*). Örneğin girişin ve çıkışın türevlerini içeren bir diferansiyel denklemle verilen doğrusal ve zamanla değişmez bir sistemde $h(t)$, giriş ile çıkış arasındaki ilişkiyi verir; $H(\omega)$ aynı ilişkinin frekans düzlemindeki karşılığıdır. Bu tür denklemleri zamanda çözmek zor olabilir; önce $H(\omega)$ bulunur, sonra ters dönüşümle $h(t)$'ye geçilir. Bazen frekansta, bazen zamanda çalışmak kolaydır; dönüşümler bu açıdan faydalıdır.

Slayttaki örnek $e^{-at}u(t)$'dir: $H(\omega)=\frac{1}{a+j\omega}$, genlik $\frac{1}{\sqrt{a^2+\omega^2}}$, faz $-\tan^{-1}(\omega/a)$. Gerçel işaretlerde dönüşümün negatif frekanstaki değeri pozitif frekanstakinin karmaşık eşleniğidir.

### 10.4 Dikdörtgen spektrum ve ters dönüşüm (Örnek 3)

Zamandaki dikdörtgen darbenin dönüşümü sinc'ti. Tersine, frekans düzleminde $-\omega_b<\omega<\omega_b$ aralığında 1 olan bir işaretin ters dönüşümü (ekrandan, 02:05:00):

$$x(t)=\frac{1}{2\pi}\int_{-\omega_b}^{\omega_b}e^{j\omega t}d\omega=\frac{\sin(\omega_bt)}{\pi t}\quad\Longleftrightarrow\quad X(j\omega)=\begin{cases}1, & |\omega|<\omega_b\\ 0, & |\omega|>\omega_b\end{cases}$$

Python ile sayısal integralle doğrulandı. Slayttaki grafiğe göre $x(t)$'nin tepesi $t=0$'da $\omega_b/\pi$'dir, sıfırları $\pm\pi/\omega_b$, $\pm2\pi/\omega_b$, ... noktalarındadır. $\omega_b$ artırılırsa bant genişliği artar ve işaret daha yüksek bir tepeden başlar.

### 10.5 Ötelenmiş dürtü

$\delta(t)$'nin dönüşümü 1'dir. $t_0$ kadar ötelenirse dönüşüme üstel bir çarpan eklenir. Bu, zamanda öteleme özelliğidir; ötelenmiş işaretin ters dönüşümü alınınca integralde yerine koyarak orijinali bulunur.

> **Ders sonrası not:** Hoca çarpanı "$e^{j\omega t_0}$" diye söyledi; zamanda öteleme özelliğine göre doğrusu $\delta(t-t_0)\leftrightarrow e^{-j\omega t_0}$'dır.

Kosinüs frekans düzleminde iki gerçel dürtü, sinüs ise biri yukarıda biri aşağıda iki sanal dürtü verir. Hoca bu tabloları tekrar etmenin faydalı olacağını söyledi.

### 10.6 Konvolüsyon örneği ve alçak geçiren filtre

Slayttaki örnek (ekrandan, 02:10:00):

$$x(t)*h(t)\Longleftrightarrow H(j\omega)X(j\omega),\qquad \frac{\sin(100\pi t)}{\pi t}*\frac{\sin(200\pi t)}{\pi t}=\frac{\sin(100\pi t)}{\pi t}.$$

Bu, bant sınırlı bir sinc işaretinin alçak geçiren bir filtreden geçirilmesidir. Zamanda konvolüsyon çok zordur: biri ters çevrilip kaydırılırken sınırlara dikkat etmek gerekir ve çok parçalı integraller çıkar. Frekansta ise:

- $X(j\omega)$: $|\omega|<100\pi$ aralığında 1 olan dikdörtgen.
- $H(j\omega)$: $|\omega|<200\pi$ aralığında 1 olan dikdörtgen (slaytta noktalı çizgi).
- Çarpım: dış kısımlar sıfırlanır, yalnız ortadaki dar dikdörtgen kalır; bu da $X(j\omega)$'nın kendisidir.

Sonucun ters dönüşümü yine $\frac{\sin(100\pi t)}{\pi t}$'dir.

Hoca bu sayede alçak geçiren filtre tasarlanabileceğini söyledi: belli bir frekans aralığı tutulmak, dışındakiler atılmak istenirse işaretin spektrumu frekans düzleminde böyle bir dikdörtgenle çarpılır. Aralık dışındaki bileşenler bastırılmış (*suppressed*) olur; bilgisayarda bu, ilgili dizi elemanlarını sıfırlamak gibidir.

> **Ders sonrası not:** Hoca frekanstaki bu çarpmanın zamanda "sinüs veya kosinüs gibi bir işaretle" konvolüsyon olduğunu söyledi. Frekansta dikdörtgenle çarpmanın zamandaki karşılığı, $\frac{\sin(\omega_bt)}{\pi t}$ biçimindeki sinc işaretiyle konvolüsyondur (Örnek 3); düz bir sinüs ya da kosinüs değildir.

### 10.7 Kesilmiş kare dalga

Son olarak hoca, kare dalganın harmoniklerinden yalnız birkaçı alınıp gerisi atılırsa kare dalganın iki sinüzoidal bileşenden oluşan yuvarlak bir şekle dönüştüğünü gösteren slayta değindi. Katsayılar $a_k$ katsayılarıyla yazılabilir; ilk iki bileşenin genlik katsayıları $\frac{4}{\pi}$ ve $\frac{4}{3\pi}$'dir.

<!-- BELİRSİZ: Bu slaytta temel frekans ve terimlerin tam yazımı (altyazıda "Omega 0'ı 50 almış, 50 çarpı sinüs Pt") altyazıdan çıkarılamıyor, slayt karesi yok. -->

Çarpıcı (*multiplier*) bloğu, biraz önceki modülasyonun aynısıdır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Bir periyotta $0<t<2$ için $x(t)=-1$, $2<t<4$ için $x(t)=4$ olan periyodik işaret için:
a) temel frekansı, b) DC bileşeni ($a_0$), c) karmaşık katsayıları ($c_k$) ve ardından $a_k$, $b_k$'yı bulunuz, d) frekans spektrumunun ilk üç bileşenini DC terimle birlikte çiziniz ($c_{\pm1},c_{\pm2},c_{\pm3}$).

> **Çözüm (derste verildi):** a) $T_0=4$ s, $f_0=0.25$ Hz, $\omega_0=\pi/2$ rad/s. b) $a_0=\frac14(-2+8)=\frac32$. c) $c_k=\frac{5j}{2\pi k}(1-(-1)^k)$; $a_k=0$; $b_k=-\frac{5}{\pi k}(1-(-1)^k)$, yani tek $k$ için $-\frac{10}{\pi k}$, çift $k$ için 0. d) $c_0=1.5$, $c_{\pm1}=\pm\frac{5j}{\pi}$, $c_{\pm2}=0$, $c_{\pm3}=\pm\frac{5j}{3\pi}$; bileşenler $0$, $\pm0.25$, $\pm0.5$, $\pm0.75$ Hz'dedir. Ayrıntılar Bölüm 1'de. Python ile doğrulandı.

**Soru 2** (derste sözlü, 00:48:18): Octave'daki Fourier serisi sentezinde kare dalgaya daha çok yaklaşmak için neyi artırmak gerekir?

> **Cevap:** Örnekleme frekansını artırmak yetmez; toplanan sinüzoidal bileşen (harmonik) sayısını artırmak gerekir (5 → 15 → 45). Süreksizliklerde Gibbs salınımları kalır.

**Soru 3** (derste sözlü, 01:01:28): İki müzikten birinin ortalama frekansı düşük, diğerininki yüksekse hangisi daha hızlıdır?

> **Cevap:** Ortalama frekansı yüksek olan daha hareketlidir; düşük olan daha yavaş (slow) bir parçadır.

**Soru 4** (derste sözlü, 01:17:53): Zamanda dikdörtgen darbe olan işaretin Fourier dönüşümü $\frac{2\sin(\omega\tau/2)}{\omega}$ ise frekans düzleminde nasıl bir görüntü olur?

> **Cevap:** Sönümlü bir sinüs, yani sinc biçimi: $\omega=0$'da tepe ($\tau$), sonra $\pm2/\omega$ zarfı içinde azalarak salınır.

**Soru 5** (derste sözlü, 01:30:12 ve 01:31:00): $e^{-bt}u(t)$ işaretinde $b$ artırılırsa ne olur? $b$ çok büyütülürse hangi işarete yaklaşılır?

> **Cevap:** $b$ büyüdükçe işaret zamanda daha hızlı söner, genlik spektrumu genişler. Derste verilen yanıt: dürtüye yaklaşır, spektrum düzleşir (dürtünün dönüşümü 1). Bu sonuç alanı 1 tutulan $b\,e^{-bt}u(t)$ için doğrudur (bkz. 6.5'teki ders sonrası not).

**Soru 6** (derste sözlü, 01:41:30): $y(t)$'nin ve $y(t)$'nin ikinci türevinin Fourier dönüşümü nedir?

> **Cevap:** $y(t)\leftrightarrow Y(\omega)$; yalnız değişken dönüşür. $\frac{d^2y}{dt^2}\leftrightarrow(j\omega)^2Y(\omega)$.

**Soru 7** (derste sözlü, 02:00:49): Fourier dönüşümünden önce kullanılan $h(t)$'nin özel adı nedir?

> **Cevap:** Dürtü yanıtı (*impulse response*); frekans düzlemindeki karşılığı $H(\omega)$ frekans yanıtıdır.

**Soru 8** (derste sözlü alıştırma, 01:57:41): Soru 1'deki periyodik işareti Fourier dönüşümüyle ifade ediniz.

> **Çözüm (derste verilmedi):** Periyodik bir işaretin Fourier dönüşümü, katsayıların $2\pi$ katı genlikli dürtülerden oluşur: $X(\omega)=\sum_k 2\pi c_k\,\delta(\omega-k\omega_0)$. Burada $\omega_0=\pi/2$, $c_0=3/2$ ve tek $k$ için $c_k=\frac{5j}{\pi k}$ olduğundan
> $$X(\omega)=3\pi\,\delta(\omega)+\sum_{k\ \text{tek}}\frac{10j}{k}\,\delta\!\left(\omega-\frac{k\pi}{2}\right).$$
> Bu ifade, tablodaki $e^{j\omega_0t}\leftrightarrow2\pi\delta(\omega-\omega_0)$ çiftinin her harmoniğe uygulanmasından gelir.

**Soru 9** (derste sözlü alıştırma, 02:09:17): $\sin(100\pi t)*\cos(200\pi t)$ konvolüsyonunu frekans düzleminde bulunuz.

> **Çözüm (derste verilmedi):** $\sin(100\pi t)\leftrightarrow j\pi[\delta(\omega+100\pi)-\delta(\omega-100\pi)]$, $\cos(200\pi t)\leftrightarrow\pi[\delta(\omega+200\pi)+\delta(\omega-200\pi)]$. Konvolüsyon frekansta çarpmadır. Dürtüler farklı frekanslarda ($\pm100\pi$ ve $\pm200\pi$) olduğu için çarpım her yerde sıfırdır; sonuç genelleştirilmiş (dağılım) anlamda $0$'dır. Bu, farklı frekanstaki iki sinüzoidin "ortak frekans bileşeni" olmamasıyla tutarlıdır. Zaman düzlemindeki integral ise klasik anlamda yakınsamaz.

## Dersin Toparlaması

Dersin ilk bölümünde Fourier serisinin bütün adımları bir sınav sorusu üzerinde uygulandı: periyot ve temel frekans, DC bileşen, karmaşık katsayılar $c_k$, bunlardan $a_k$ ve $b_k$'ya geçiş ve frekans spektrumu. $e^{-j2\pi k}=1$ ve $e^{-jk\pi}=(-1)^k$ sadeleştirmeleri çözümü kolaylaştırdı; işaretin simetrisi yalnız sinüs bileşenleri olacağını önceden gösterdi. Octave'da yapılan sentez, harmonik sayısı arttıkça kare dalgaya yaklaşıldığını ve süreksizliklerde Gibbs salınımlarının kaldığını gösterdi.

İkinci bölümde periyodik olmayan işaretler için Fourier dönüşümü tanıtıldı. Dikdörtgen darbe (sinc), sönümlü üstel, sabit, birim basamak, dürtü, sinüs, kosinüs ve karmaşık üstelin dönüşümleri ile doğrusallık, öteleme, ölçekleme, ters çevirme, türev, integral, modülasyon, konvolüsyon ve dualite özellikleri işlendi. Modülasyonun radyo alıcısındaki kullanımı ve konvolüsyonun frekans düzleminde çarpmaya dönüşmesinin alçak geçiren filtre tasarımındaki önemi gösterildi. Bir sonraki derste türev özelliği kullanılarak diferansiyel denklemlerle verilen sistemlerin frekans yanıtına ve sistemin bu yanıta göre nasıl davrandığına dair örnekler yapılacak; ayrık zamanlı Fourier dönüşümü de sonraki konular arasındadır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
