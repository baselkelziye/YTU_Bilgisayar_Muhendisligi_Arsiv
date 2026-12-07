# Ders 1 Genişletilmiş Notu: Dürtü Yanıtı ve Konvolüsyon

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri ve karmaşık girişlere yanıt
- 2. Dürtü yanıtı
- 3. Zamanla değişmezlik ve doğrusallık (tekrar)
- 4. Bir sinyalin dürtüler cinsinden yazılması
- 5. Konvolüsyon integrali ve konvolüsyon toplamı
- 6. Nedensellik ve integral sınırları
- 7. Konvolüsyonun özellikleri
- 8. Grafiksel konvolüsyon: fikir ve demolar
- 9. Ayrık zamanlı grafiksel konvolüsyon örneği
- 10. Sürekli zamanlı grafiksel konvolüsyon örneği
- 11. Konvolüsyonun uygulamaları
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yeri ve karmaşık girişlere yanıt

Kayıt çevrim içi bir oturumdur; asıl anlatım yaklaşık 00:10'da başlar, 01:05 ile 01:22 arası ders arasıdır. Ders, takip edilen Signals and Systems kitabının bölümleri üzerinden ilerler. Önceki derslerde sinyal türleri, sinyaller üzerinde işlemler ve sistem kavramı (seri, paralel, hibrit, nedensel, kararlı sistemler) işlenmişti. Bu dersin konusu kitabın dördüncü bölümü olan konvolüsyondur; hem ayrık zamanlı hem sürekli zamanlı sistemler için anlatılır.

Bugüne kadar sistem denince giriş ile çıkışı birbirine bağlayan bir denklem akla geliyordu. En basit örnek $y(t)=4x(t)$'dir: sistem girişi 4 ile çarpar. Örneğin $t=5$ anında $x(5)=10$ ise $y(5)=40$ olur (ekrandan, 00:15:00). Başka bir zaman anında da aynı kural geçerlidir; $x(1000)=1$ ise $y(1000)=4$'tür. Bu sistem zamanın bir noktasındaki girişi kullanıp aynı noktadaki çıkışı ürettiği için hafızasız bir sistemdir.

Ancak her sistem bu kadar basit değildir. Örneğin $4x(t)+5x(t-1)+u(t)$ gibi daha karmaşık bir giriş-çıkış ilişkisi olabilir. Bu durumda çıkışı bulmak için daha fazla işlem gerekir; üstelik denkleme bakarak sistemin ne yaptığını anlamak zordur. Bir ses sistemi yankı ekliyor olabilir, bir görüntü sistemi kontrast artırıyor olabilir; bunlar denklemden doğrudan görülmez. Bu sorunu çözmek için yeni bir kavram tanıtılır: dürtü yanıtı.

## 2. Dürtü yanıtı

### 2.1 Kapalı kutu ve karpuz benzetmesi

Sistem, içinin nasıl çalıştığını bilmediğimiz kapalı bir kutu gibi düşünülür. Nasıl çalıştığını anlamak için ona bir işlem uygularız ve bunun sonucunda sistemin dürtü yanıtını elde ederiz. Hoca bunu yazın karpuz seçmeye benzetti: karpuzun içini göremediğimiz için ona kısa bir vuruş yaparız ve oluşan sesi dinleyerek en iyi karpuzu seçmeye çalışırız. Vuruş bir anlıktır ama çıkan ses bir anlık değildir; karpuzun karakterini yansıtır. İyi bir karpuz bir tür ses verir, kelek bir karpuz başka bir ses verir.

### 2.2 Neden basit bir giriş?

Tahtadaki örnek sistem $y(t)=4x(t)-2x(t+3)$'tür (ekrandan, 00:20:00). Girişe kare dalga gibi yükselen, sonra düşen, sonra üstel olarak azalan karmaşık bir sinyal verildiğinde çıkışı bulmak için her zaman anında hesap yapmak gerekir. Örneğin tahtadaki girişte $x(-5)=1$ ve $x(-2)=1$ olduğuna göre:

$$y(-5)=4\,x(-5)-2\,x(-5+3)=4\cdot 1-2\cdot 1=2$$

Bu hesabın tüm zaman anları için tekrarlanması gerekir; bu da analizi zorlaştırır. Bunun yerine girişe bilinen en basit sinyal uygulanır. O zaman çıkışta elde edilen şey dürtü yanıtıdır (İngilizcesi impulse response).

### 2.3 Denklemden dürtü yanıtı bulma

Denklemde $x$ görülen her yere $\delta$ yazılırsa dürtü yanıtı elde edilir. Yukarıdaki sistem için (ekrandan, 00:25:00):

$$h(t)=4\,\delta(t)-2\,\delta(t+3)$$

Burada $\delta(t)$ zamanın çok küçük bir aralığında tanımlı, altında kalan alan 1 olan sinyaldir:

$$\int_{-\infty}^{\infty}\delta(t)\,dt=1$$

Böyle çok kısa süreli bir işaret uygulandığında çıkış, sistemin nasıl davrandığını temsil eder.

### 2.4 Ayrık zamanlı örnek

Hoca ayrık zamanlı bir örnek verdi (ekrandan, 00:25:00):

$$y[n]=14\,x[n-20]+2\,x[n-2]$$

Soru iki parçalıdır: (a) $h[n]$'i bulunuz, (b) $h[n]$'i çiziniz. Küçük $h$ harfi bundan sonra dönem boyunca her zaman dürtü yanıtını gösterecektir. Girişe $\delta[n]$ verildiğinde çıkış $h[n]$ olur; bu yüzden $x$ yerine $\delta$ yazılır:

$$h[n]=14\,\delta[n-20]+2\,\delta[n-2]$$

Çizim için $\delta[n]$'in tanımı hatırlanır:

$$\delta[n]=\begin{cases}1, & n=0\\ 0, & \text{diğer}\end{cases}$$

Dürtü, içini sıfır yapan değerde 1 genlik verir. $n-20=0$ ise $n=20$; orada 14 genlikli bir örnek vardır. $n-2=0$ ise $n=2$; orada 2 genlikli bir örnek vardır. Sonuç olarak $h[n]$, $n=2$'de 2 ve $n=20$'de 14 değerini alan, diğer her yerde sıfır olan bir dizidir.

### 2.5 Dürtü yanıtının süresi

Girişe zamanın çok kısa bir aralığında basit bir sinyal uygulanması, çıkışın da kısa olacağı anlamına gelmez. Çıkış dar bir aralıkta da olabilir, çok geniş bir aralığa da yayılabilir; bu sistemin karakterine bağlıdır. Hoca köprü örneğini verdi: köprüye çok şiddetli, anlık bir rüzgar darbesi gelirse köprü salınmaya başlar, salınım giderek söner. Bu köprünün rüzgara verdiği tepkidir ve ne kadar süre salınacağı yapının kendisine bağlıdır.

## 3. Zamanla değişmezlik ve doğrusallık (tekrar)

### 3.1 Zamanla değişmezlik

Zamanla değişmez (time invariant) bir sistemde $x(t)$ girişi $y(t)$ çıkışını veriyorsa, girişi örneğin 5 saniye geciktirdiğimizde çıkış da 5 saniye gecikmiş olmalıdır; sistemin davranışı zamanla değişmemelidir. Dürtü yanıtı açısından (ekrandan, 00:30:00):

$$\delta(t)\to h(t),\qquad \delta(t-\tau)\to h_\tau(t)=h(t-\tau)$$

Yani gecikmeli dürtünün yanıtı, $h(t)$'nin biçimi korunarak $\tau$ kadar sağa kaymış halidir.

**Soru (slayttaki örnek):** Bir sisteme $t=0$'da dürtü verildiğinde belirli bir yanıt, $\tau$ anında dürtü verildiğinde biçimi farklı bir yanıt elde ediliyor. Sistem zamanla değişen mi, değişmeyen mi? **Cevap:** Bir öğrenci sohbetten, gecikmeli yanıtın negatif değerleri almadığını, dolayısıyla sistemin değiştiğini yazdı. Hoca bunu doğruladı: zamanla değişmez olsaydı yanıt $\tau$'da başlayıp aynı biçimi korumalıydı. Biçim değiştiği için sistem zamanla değişendir (time variant).

### 3.2 Doğrusallık

Bir sisteme $x(t)$ uygulandığında $y(t)$ elde ediliyorsa, doğrusal bir sistemde:

- Homojenlik (ölçeklenebilirlik): $a\,x(t)\to a\,y(t)$. Girişi iki katına çıkarırsak çıkış da aynı oranda artar.
- Süperpozisyon: $x_1(t)\to y_1(t)$ ve $x_2(t)\to y_2(t)$ ise $x_1(t)+x_2(t)\to y_1(t)+y_2(t)$.

Hoca süperpozisyonu sesle anlattı: sisteme "A" sesi verildiğinde sistem ona yankı ekliyor, "B" sesi verildiğinde ona da yankı ekliyor. İkisinin toplamı verildiğinde çıkış, ayrı ayrı çıkışların toplamıysa, ayrı ayrı uygulamakla birlikte uygulamak arasında fark yoksa süperpozisyon sağlanır.

Bu kavramların tekrar edilmesinin nedeni şudur: konvolüsyon, ancak verilen sistem doğrusal ve zamanla değişmez ise kullanılabilir.

> **Hocanın vurgusu:** Bugün yapay zekada da çok ön planda olan konvolüsyonun bir şartı vardır: yalnız doğrusal ve zamanla değişmez sistemlerde uygulanabilir.

## 4. Bir sinyalin dürtüler cinsinden yazılması

### 4.1 Tahtadaki örnek işaret

Hoca tahtaya rastgele değerlerle ayrık bir işaret çizdi (ekrandan, 00:35:00 ve 00:40:00):

| $n$ | $-1$ | $0$ | $1$ | $2$ | $3$ | $4$ | $5$ |
|---|---|---|---|---|---|---|---|
| $x[n]$ | 1 | 1 | 2 | 0.5 | 0 | 0 | 100 |

Diğer bütün $n$ değerlerinde $x[n]=0$'dır. Her örnek ayrı bir dürtü gibi düşünülebilir. $n=0$'daki örnek $\delta[n]$'in kendisidir. $n=1$'deki örnek $\delta[n]$'in bir örnek sağa ötelenmiş hali $\delta[n-1]$'dir ve genliği 2'dir. $n=2$'deki örnek $0.5\,\delta[n-2]$'dir (içini sıfır yapan değer $n=2$). $n=5$'teki örnek $100\,\delta[n-5]$'tir. $n=-1$'deki örnek ise $1\cdot\delta[n+1]$'dir. Bunların her biri yalnız kendi noktasını tanımlayan ayrı bir fonksiyondur; $x[n]$ ise hepsinin toplamıdır:

$$x[n]=1\cdot\delta[n+1]+1\cdot\delta[n]+2\,\delta[n-1]+0.5\,\delta[n-2]+100\,\delta[n-5]$$

### 4.2 Genel ifade

Katsayılar aslında $x$'in o noktalardaki değerleridir: $1=x[-1]$, $1=x[0]$, $2=x[1]$, $0.5=x[2]$, $100=x[5]$. Bu yüzden örneğin ilk terim $x[-1]\,\delta[n+1]$ diye yazılabilir. Genel terim $x[k]\,\delta[n-k]$ biçimindedir; $k=5$ alınırsa $x[5]\,\delta[n-5]$ elde edilir. Tüm $k$ değerleri için:

$$x[n]=\sum_{k=-\infty}^{\infty}x[k]\,\delta[n-k]$$

Bu ifade, bir sinyalin dürtülerin toplamı olarak yazılabileceğini söyler. $x[k]$ her dürtünün genliğini, $\delta[n-k]$ ise dürtünün nerede olduğunu (konumunu) gösterir. Örnek düzlemindeki sonsuz sayıda noktanın her biri için bir genlik değeri vardır ve bunların çarpımlarının toplamı sinyalin kendisini oluşturur.

> **Hocanın vurgusu:** Bu ifade bizim için çok önemlidir; konvolüsyon denklemi buradan türetilecektir.

### 4.3 Sürekli zaman karşılığı

Sürekli zamanda $n$ belirli değerler alan bir dizi değildir; bu yüzden toplam sembolü integrale dönüşür ve $k$ yerine $\tau$ yazılır:

$$x(t)=\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau$$

Ayrık zamanda da sürekli zamanda da sinyalin dürtüler cinsinden ifadesi aynı mantıkla tanımlanır; bu yüzden konvolüsyon da iki durumda aynı biçimde anlatılır.

## 5. Konvolüsyon integrali ve konvolüsyon toplamı

### 5.1 LTI varsayımı

Türetme için sistemin doğrusal ve zamanla değişmez olduğu varsayılır (ekrandan, 00:45:00). İngilizcede bunlara Linear and Time Invariant Systems, kısaca LTI sistemler denir.

### 5.2 Adım adım türetme

- $\delta(t)\to h(t)$: sistemin kendi dürtü yanıtı.
- Girişi 5 ile çarparsak ne olur? **Cevap (öğrencilerden):** çıkış da $5\,h(t)$ olur. 5 yerine genel bir sabit yazılırsa $a_0\,\delta(t)\to a_0\,h(t)$; bu doğrusallığın sonucudur.
- $a_0\,\delta(t)+a_1\,\delta(t-1)$ girişi: terimler ayrı ayrı girip sonra toplanıyormuş gibi düşünülür, çıkış $a_0\,h(t)+a_1\,h(t-1)$ olur. Burada hem zamanla değişmezlik (bir saniyelik gecikme çıkışta da bir saniyelik gecikme yaratır) hem doğrusallık ($a_1$ çarpanı çıkışa aynen geçer) kullanılmıştır.

Girişin herhangi bir parçası $x(\tau)\,\delta(t-\tau)$ biçimindedir (ekrandan, 00:50:00). $\delta(t-\tau)$ girişinin çıkışı $h(t-\tau)$'dur. $x(\tau)$ ise, $x$ sinyalinin $\tau$ anındaki değeri olduğu için sabit bir sayıdır; giriş sabitle çarpılınca çıkış da aynı sabitle çarpılır:

$$x(\tau)\,\delta(t-\tau)\;\to\;x(\tau)\,h(t-\tau)$$

Bütün $\tau$ değerleri için girişler toplanırsa (doğrusallık) çıkışlar da toplanır:

$$\int_{-\infty}^{\infty}x(\tau)\,\delta(t-\tau)\,d\tau\;\to\;y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau$$

Buna **konvolüsyon integrali** denir. Ayrık zamandaki karşılığı **konvolüsyon toplamıdır** (convolution sum):

$$y[n]=\sum_{k=-\infty}^{\infty}x[k]\,h[n-k]$$

Temel fikir şudur: giriş dürtüler ve onların genlikleri cinsinden yazılabiliyorsa, sistem LTI olduğunda çıkış da dürtü yanıtlarının ağırlıklandırılıp toplanmış hali olarak yazılabilir.

### 5.3 Girişin küçük parçalara ayrılması

Hoca aynı fikri bir kez daha şöyle anlattı: $\tau$ anında bir genlikle verilen dürtü, çıkışta o genlikle çarpılmış ve $\tau$ kadar gecikmiş bir dürtü yanıtı üretir. Ama giriş tek bir dar parçadan ibaret değildir. Giriş, $\tau$ genişliğinde sonsuz küçük parçalara ayrılmış gibi düşünülür; örneğin $t=10$'daki parça $t=10$'da başlayan, genliğiyle orantılı bir yanıt, $t=20$'deki daha küçük genlikli parça $t=20$'de başlayan daha küçük bir yanıt üretir. Çıkış, bütün bu yanıtların toplamıdır; integral buradan gelir.

### 5.4 Hesaplama zorluğu

Artık şu tür bir soru sorulabilir: $x(t)=2\,\delta(t-1)$ ve $h(t)=5\,\delta(t-1)$ ise $y(t)$'yi konvolüsyonla hesaplayınız. Bunun için $\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$ yazılıp hesaplanmalıdır.

Ancak integral göründüğü kadar kolay değildir: $y(t)$'nin yalnız bir anını bulmak için, örneğin $t=2$ koyup integrali çözmek gerekir. $t=3$ için integral yeniden çözülmelidir. Yani $y(t)$ tek seferde çıkmaz; her zaman anı (ayrık durumda her $n$) için hesap tekrarlanır. Bunun kolay yolu grafiksel çözümdür (Bölüm 8).

Ekranda ayrıca konvolüsyonun Fourier ve Laplace dönüşümleriyle ilişkisini gösteren bir slayt vardı: $y(t)=x(t)*h(t)$, frekans tanım kümesinde $Y(\omega)=H(\omega)X(\omega)$ ve $Y(s)=H(s)X(s)$ çarpımına karşılık gelir (ekrandan, 00:55:00). Bu kısım derste ayrıntılı anlatılmadı.

> **Hocanın vurgusu:** Konvolüsyon bu ders için hayati bir konudur ve dönem boyunca sürekli üzerinde çalışılacaktır; bu yüzden ayrıntılı anlatılmaktadır.

## 6. Nedensellik ve integral sınırları

### 6.1 Dürtü yanıtı üzerinden nedensellik

Önceki derste bir sistemin, çıkışı yalnız o anki ($t$ anındaki) ve önceki giriş değerlerine bağlıysa nedensel (causal) olduğu söylenmişti. Örnek:

$$y(t)=4\,x(t)+2\,x(t-2)$$

Bu sistem nedenseldir. Dürtü yanıtı $x$ yerine $\delta$ yazılarak bulunur:

$$h(t)=4\,\delta(t)+2\,\delta(t-2)$$

Çizimde $t=0$'da 4, $t=2$'de 2 genlikli dürtüler vardır. Nedenselliğin ikinci yorumu şudur: $h(t)$ çizildiğinde yalnız sağ tarafta kalıyorsa, yani $t<0$ için hiçbir değeri yoksa sistem nedenseldir. İki yorum aynı yere çıkar.

### 6.2 Nedensel sistemde üst sınır

Genel LTI sistem için $y(t)=\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$'dir (ekrandan, 01:00:00). Sistem nedenselse $t<0$ için $h(t)=0$'dır. $\tau=t$ noktası $h$'nin argümanını sıfır yapan kritik noktadır; integral buradan ikiye bölünür:

$$y(t)=\int_{-\infty}^{t}x(\tau)h(t-\tau)\,d\tau+\int_{t}^{\infty}x(\tau)h(t-\tau)\,d\tau$$

İkinci integralde $\tau>t$ olduğundan $t-\tau<0$ ve $h(t-\tau)=0$'dır; bu terim sıfırdır. Böylece:

$$y(t)=\int_{-\infty}^{t}x(\tau)\,h(t-\tau)\,d\tau\qquad\text{(nedensel LTI sistem)}$$

### 6.3 Nedensel giriş ve ikisinin birlikte olması

Giriş de nedensel olabilir: girişin negatif zamanlarda hiçbir değeri yoktur. İntegral $-\infty$'dan 0'a ve 0'dan $\infty$'a diye ikiye ayrılırsa, ilk parçada $x=0$ olduğundan o parça elenir ve integral 0'dan başlar. Hem giriş hem sistem nedenselse integralin sınırları $0$ ile $t$ olur:

$$y(t)=\int_{0}^{t}x(\tau)\,h(t-\tau)\,d\tau$$

Bu sınırlar işi kolaylaştırmak içindir ve soru çözdükçe daha iyi görülecektir.

## 7. Konvolüsyonun özellikleri

Konvolüsyon yıldız ($*$) ile gösterilir; $x(t)*h(t)$ görülünce $\int_{-\infty}^{\infty}x(\tau)h(t-\tau)\,d\tau$ akla gelmelidir. Slayttaki özellikler (ekrandan, 01:05:00):

- **Değişme:** $x(t)*h(t)=h(t)*x(t)$. İntegral $\int_{-\infty}^{\infty}h(\tau)\,x(t-\tau)\,d\tau$ diye de yazılabilir; sonuç değişmez. Yani $x$'in $h$ sistemine girmesiyle $h$'nin "$x$ sistemine" girmesi aynı $y(t)$'yi verir.
- **Birleşme:** $[x(t)*h_1(t)]*h_2(t)=x(t)*[h_1(t)*h_2(t)]$. Değişmeyle birlikte, ardışık iki sistemin sırasının değiştirilebileceğini söyler.
- **Dağılma:** $x(t)*[h_1(t)+h_2(t)]=x(t)*h_1(t)+x(t)*h_2(t)$.
- Slaytta ayrıca türev ve integral özellikleri vardı; hoca bunlara şimdilik girmedi.

Birleşme özelliği için hoca görüntü işleme örneği verdi: bir sistem görüntüye parlaklık, ardındaki ikinci sistem kontrast ekliyor olsun. Görüntüyü önce birinci sistemle, sonra ikinci sistemle konvolüsyona sokmak yerine $h_1*h_2$ ile tek bir toplam sistem bulunabilir. Bundan sonra parlaklık için ayrı bir sistem çalıştırmaya gerek kalmaz; tek sistem hem parlaklığı hem kontrastı artırır.

## 8. Grafiksel konvolüsyon: fikir ve demolar

### 8.1 Kitabın etkileşimli defteri

Ders arasından sonra hoca, kitabın sayfasında konvolüsyon için etkileşimli kod içeren bir defter (notebook) olduğunu gösterdi. Defterde konvolüsyonun grafiksel olarak nasıl yapıldığı ve makine öğrenmesinden bir örnek vardır: el yazısı rakamları sınıflandırmak için konvolüsyonel sinir ağları (CNN) kullanılır (Bölüm 11).

### 8.2 İntegralin fiziksel anlamı

**Soru (hocadan):** $\int_{-\infty}^{\infty}x(\tau)\,d\tau$ integrali fiziksel olarak neyi ölçer? **Cevap:** Eğrinin altında kalan alanı. Tahtadaki örnekte $x(t)$, 0 ile 1 arasında 2 genlikli bir darbedir (ekrandan, 01:30:00). Alan hesabından sonucun 2 olduğu hemen söylenebilir; integralle de:

$$\int_0^1 2\,dt=2t\,\Big|_0^1=2\cdot1-2\cdot0=2$$

Konvolüsyon integralinde de bir çarpım vardır: $x(\tau)h(t-\tau)$ çarpımı yeni bir fonksiyon oluşturur ve integral bu fonksiyonun altındaki alanı verir. Bu yalnız bir $t$ anı içindir:

$$y(0)=\int_{-\infty}^{\infty}x(\tau)\,h(0-\tau)\,d\tau=\int_{-\infty}^{\infty}x(\tau)\,h(-\tau)\,d\tau$$

$$y(5)=\int_{-\infty}^{\infty}x(\tau)\,h(5-\tau)\,d\tau$$

### 8.3 Aynala, kaydır, çarp, alan bul

$x(\tau)$, $x(t)$ ile aynı sinyaldir; yalnız değişkenin adı değişmiştir. $t$'ye hangi değer verilirse verilsin $x(\tau)$ değişmez, sabit kalır. Değişen ikinci fonksiyondur: $h(-\tau)$, $h$'nin zamanda aynalanmış halidir; $h(t-\tau)$ ise bu aynalanmış halin $t$ kadar kaydırılmış halidir. $t$ arttıkça sinyal sağa kayar. Kısacası konvolüsyon şunu söyler: birinci sinyali aynen koru, ikinci sinyali zamanda aynala, farklı $t$ değerleri için kaydır, eleman eleman çarp ve altında kalan alanı bul.

### 8.4 Sürekli zaman demosu

Hoca bir üniversitenin hazırladığı MATLAB konvolüsyon demosunu kullandı (ekrandan, 01:25:00 ve 01:35:00). Giriş olarak $u(t)-u(t-2)$ biçiminde, birim basamağın ötelenmiş halinden çıkarılmasıyla elde edilen bir darbe seçilir; genliği ve genişliği ayarlanabilir. Demoda giriş 2 genlikli, yaklaşık 3 birim genişliğinde bir darbe; dürtü yanıtı ise 1 genlikli, 2 birim genişliğinde bir darbedir. Ekranda $x(\tau)$ mavi, $h(t-\tau)$ kırmızı, ortada çarpım $x(\tau)h(t-\tau)$, altta ise $y(t)=\int x(\tau)h(t-\tau)\,d\tau$ çizilir.

- $t=-7$ gibi bir değerde kırmızı ve siyah darbeler hiç kesişmez; çarpım her yerde sıfırdır, $y(-7)=0$.
- $t=0$'da kesişme başlar. Örneğin $t=1$'de 1 genlikli ve 2 genlikli darbelerin çarpımı, 0 ile 1 arasında 2 genlikli bir dikdörtgendir; alanı $2\cdot1=2$, yani $y(1)=2$.
- Kaydırmaya devam edildikçe kesişen alan büyür ve $y(t)$ artar.
- Kısa darbe uzun darbenin tamamen içine girdiğinde (tam kesişme) kaydırma alanı değiştirmez; çıkış sabit kalır.
- Sonra kısmi kesişme gelir: darbenin bir bacağı dışarı çıkar, ortak alan küçülür ve çıkış giderek düşer.

Ekrandaki sonuç, en yüksek değeri 4 olan ve 0 ile 5 arasında tanımlı bir yamuktur (ekrandan, 01:35:00).

> **Ders sonrası not:** Demodaki sonuç python ile sayısal olarak kontrol edildi: 2 genlikli 3 birimlik darbe ile 1 genlikli 2 birimlik darbenin konvolüsyonu en fazla $2\cdot2=4$ değerini alır ve $0\le t\le5$ aralığında sıfırdan farklıdır.

### 8.5 Ayrık zaman demosu

Ayrık demoda da mantık aynıdır: birinci sinyal sabit tutulur, ikincisi aynalanır ve kaydırılır; karşılıklı gelen elemanlar çarpılıp toplanır. Örneğin yalnız bir eleman kesiştiğinde ve ikisinin de genliği 1 iken çıkış $1\cdot1=1$'dir. Genliklerden birini 2 yapıp bir kaydırınca iki eleman kesişir ve iki çarpımın toplamı olarak 4 elde edilir. Her kaydırmadan sonra bulunan değer çıkışa yazılır; hiç kesişme kalmayınca konvolüsyon tamamlanmış olur.

## 9. Ayrık zamanlı grafiksel konvolüsyon örneği

### 9.1 Adımlar

Slayttaki yöntem (ekrandan, 01:40:00):

- Adım 1: Her iki sinyali $i$ cinsinden yaz: $x[i]$ ve $h[i]$. Bu yalnız bir indis değişikliğidir, eksen artık $n$ değil $i$ eksenidir.
- Adım 2: $h[i]$'yi aynala, $h[-i]$'yi elde et (kitap buna "fold" der).
- Adım 3: İlgilenilen her $n$ için $h[-i]$'yi $n$ kadar kaydırıp $h[n-i]$'yi elde et. Pozitif $n$ sağa kaydırır.
- Adım 4: $x[i]\,h[n-i]$ çarpımını oluştur ve elemanlarını toplayarak $y[n]$'yi bul.

Adım 3 ve 4 her $n$ için tekrarlanır. Değişme özelliğine göre $x[i]$ ya da $h[i]$ aynalanabilir; sonuç aynıdır.

Formül:

$$y[n]=\sum_{i=-\infty}^{\infty}x[i]\,h[n-i]$$

### 9.2 Verilen sinyaller

Slayttaki örnek (ekrandan, 02:15:00): "$y[n]=x[n]*h[n]$'yi tüm tam sayı $n$ değerleri için bulunuz."

| $n$ | 0 | 1 | 2 | 3 | 4 |
|---|---|---|---|---|---|
| $x[n]$ | 2 | 2 | 1 | 0 | 0 |
| $h[n]$ | 3 | 3 | 3 | 3 | 3 |

Diğer bütün $n$ değerlerinde iki sinyal de sıfırdır. Hoca tahtada önce $h$'yi aynalayıp $h[-i]$'yi çizdi ($i=-4,\dots,0$ noktalarında 3 genlik) (ekrandan, 01:45:00). Slayttaki çözüm ise $h$'yi sabit tutup kısa olan $x$'i aynalar; slaytın yazarı kısa sinyali aynalamayı tercih ettiğini belirtir.

### 9.3 Her $n$ için hesap

- $n<0$: Örneğin $n=-1$ için $x[-1-i]$ bir birim sola kaymış olur ve $h[i]$ ile hiç kesişmez; bütün çarpımlar sıfırdır, $y[-1]=0$. Tüm $n<0$ için $y[n]=0$.
- $n=0$: Yalnız $i=0$'da kesişme vardır: $y[0]=h[0]\,x[0]=3\cdot2=6$. Slayt bu noktada $y[n]=0$ ($n<0$), $y[0]=6$ sonucunu verir (ekrandan, 01:55:00).
- $n=1$: Bir birim sağa kaydırınca iki eleman kesişir: $y[1]=3\cdot2+3\cdot2=6+6=12$ (ekrandan, 01:50:00).
- $n=2$: Üç eleman kesişir: $y[2]=3\cdot1+3\cdot2+3\cdot2=15$.
- $n=3$ ve $n=4$: Aynalanmış $x$'in üç elemanı da $h$'nin üç elemanıyla eşleşir (tam kesişme): $y[3]=y[4]=15$.
- $n=5$ ve sonrası: Bir eleman dışarı çıkar ve kesişme azalır; son elemanlar kesiştiğinde son sonuç elde edilir.

Derste son değerler sözlü olarak tek tek söylenmedi; aynı adımlar uygulanınca (ara adım eklendi):

- $y[5]=3\cdot1+3\cdot2=9$
- $y[6]=3\cdot1=3$
- $n\ge7$ için $y[n]=0$

Sonuç:

| $n$ | $<0$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 | $\ge7$ |
|---|---|---|---|---|---|---|---|---|---|
| $y[n]$ | 0 | 6 | 12 | 15 | 15 | 15 | 9 | 3 | 0 |

Sonuç python (`numpy.convolve([2,2,1],[3,3,3,3,3])`) ile doğrulandı: $[6,12,15,15,15,9,3]$.

### 9.4 Pratik yol

Hoca her adımı ayrı ayrı çizmek yerine şu pratik yolu gösterdi:

```text
h[n] (sabit):        3  3  3  3  3        (n = 0, 1, 2, 3, 4)
x ters çevrilmiş:    1  2  2              (x[0]=2 en sağda, n=0 hizasında)

n = 0:  3·2                     = 6
n = 1:  3·2 + 3·2               = 12
n = 2:  3·1 + 3·2 + 3·2         = 15
n = 3:  ... (tam kesişme)       = 15
n = 4:  ... (tam kesişme)       = 15
```

Bir sinyal (burada $h$) $n=0$ noktası işaretlenerek sabit yazılır. Altına diğer sinyalin ters çevrilmiş hali ($1,2,2$) yazılır; ilk konumda yalnız en sağdaki 2, $h[0]$'ın altına gelir. Her adımda alttaki dizi bir sağa kaydırılır ve karşılıklı elemanların çarpımları toplanır. Böylece çok fazla çizim yapmadan çıkış grafiği elde edilir.

## 10. Sürekli zamanlı grafiksel konvolüsyon örneği

### 10.1 Hangisini aynalamalı?

Sürekli zamanda aşamalar daha fazladır, çünkü sinyaller tek bir anda değil bir aralıkta tanımlıdır. Ayrık konvolüsyonu anlayan için sürekli durum daha kolay gelir. $y(t)=\int x(\tau)h(t-\tau)\,d\tau=\int h(\tau)x(t-\tau)\,d\tau$ olduğundan, $h$ sabit tutulup $x$ de kaydırılabilir, $x$ sabit tutulup $h$ de. Demoda iki seçenek de denendi ve çıkış grafiği değişmedi. Öneri, kısa olanı kaydırmaktır.

### 10.2 Verilenler ve aynalama

Örnekte (ekrandan, 02:05:00 ve 02:10:00):

- $x(\tau)=2$, $0\le\tau\le2$ (diğer yerlerde 0).
- $h(\tau)=3$, $0\le\tau\le1$ (diğer yerlerde 0); bir birim genişliğinde olduğu için kaydırılacak olan budur.

Adımlar: $x(\tau)$ ve $h(\tau)$ çizilir; daha kısa olan $h$ aynalanır. $h(-\tau)$'nun sağ bacağı (kenarı) $\tau=0$'da, sol bacağı $\tau=-1$'dedir (ekrandan, 02:00:00).

### 10.3 Kenarların $t$ ile kayması

$h(t-\tau)$ çizilince kenarlar $t$ kadar kayar (ekrandan, 02:00:00):

$$\tau_{L,t}=t+\tau_{L,0}=t-1,\qquad \tau_{R,t}=t+\tau_{R,0}=t+0$$

- $t=-2$ için: $h(-2-\tau)$, $\tau=-3$ ile $\tau=-2$ arasındadır (iki birim sola kaymış).
- $t=2$ için: $h(2-\tau)$, $\tau=1$ ile $\tau=2$ arasındadır (iki birim sağa kaymış).

Bu kenarlar integralin alt ve üst sınırlarını belirlediği için çok önemlidir.

### 10.4 Bölgeler

Her $t$ için ayrı integral almak sürekli zamanda imkansızdır. Bunun yerine kaydırılan sinyal soldan sağa getirilirken bölgeler belirlenir:

| Bölge | Durum | Koşul | Aralık |
|---|---|---|---|
| I | Hiç kesişme yok | sağ kenar $t<0$ | $t<0$ |
| II | Kısmi kesişme | $t>0$, sol kenar $t-1<0$ | $0<t\le1$ |
| III | Tam kesişme | $t-1>0$ ve $t\le2$ | $1<t\le2$ |
| IV | Kısmi kesişme | $t>2$ ve $t-1\le2$ | $2<t\le3$ |
| V | Hiç kesişme yok | $t-1>2$ | $t>3$ |

Bölge sınırları kenarların çakıştığı anlardan bulunur: kaydırılan sinyalin sağ kenarı sabit sinyalin sol kenarına ($t=0$), sol kenarı sabit sinyalin sol kenarına ($t-1=0\Rightarrow t=1$), sağ kenarı sabitin sağ kenarına ($t=2$), sol kenarı sabitin sağ kenarına ($t-1=2\Rightarrow t=3$) geldiğinde bölge değişir (ekrandan, 02:05:00).

### 10.5 Her bölgede integral

Örtüşen bölgede çarpım $x(\tau)h(t-\tau)=2\cdot3=6$'dır.

- **Bölge I ($t<0$):** Çarpım her yerde sıfırdır, $y(t)=0$.
- **Bölge II ($0<t\le1$):** Ortak aralık $0$ ile $t$ arasıdır. Alan, yüksekliği 6 ve genişliği $t$ olan dikdörtgendir:
  $$y(t)=\int_0^t 6\,d\tau=6t$$
- **Bölge III ($1<t\le2$):** $h(t-\tau)$ tamamen $x$'in içindedir (ekrandan, 02:10:00):
  $$y(t)=\int_{t-1}^{t}6\,d\tau=6t-6(t-1)=6$$
  Genişlik 1, yükseklik 6 olduğundan alan hesabıyla da 6 bulunur.
- **Bölge IV ($2<t\le3$):** Ortak aralık $t-1$ ile 2 arasıdır (ekrandan, 02:10:00):
  $$y(t)=\int_{t-1}^{2}6\,d\tau=6\cdot2-6(t-1)=-6t+18$$
  Alan hesabıyla: genişlik $2-(t-1)=3-t$, yükseklik 6, alan $6(3-t)=18-6t$.
- **Bölge V ($t>3$):** Kesişme yoktur, $y(t)=0$.

Sonuç:

$$y(t)=\begin{cases}0, & t<0\\ 6t, & 0<t\le1\\ 6, & 1<t\le2\\ 18-6t, & 2<t\le3\\ 0, & t>3\end{cases}$$

Bu birleştirilince hiç kesişme olmayan bölgelerde sıfır, kısmi kesişme bölgelerinde doğrusal artan ve azalan, tam kesişmede sabit 6 olan bir yamuk elde edilir. Sonuç python ile sayısal olarak doğrulandı ($t=0.5$'te 3, $t=1.5$'te 6, $t=2.5$'te 3, $t=3.5$'te 0).

### 10.6 Kaydırma yönü sorusu

**Soru (sohbetten):** $x(t-1)$ yaptığımızda sinyal bir birim sağa kayıyordu. Burada neden $t$ yerine pozitif bir değer koyunca sağa, negatif koyunca sola kayıyor gibi görünüyor; önce kaydırıp sonra aynaladığımız için mi? **Cevap:** Evet, aynalamanın burada etkisi vardır. Alt eksen $t$ değil $\tau$ eksenidir. Örneğin $t=2$ için $h(2-\tau)$ ifadesinden eksi parantezine alınırsa $h(-(\tau-2))$ elde edilir; yani aynalanmış sinyal $\tau$ ekseninde 2 birim sağa kaydırılmıştır. Kafa karıştıran yalnızca aynalamadan gelen eksi işaretidir. Ekseni $\tau$ yerine $t$ diye adlandırıp çizerek aynı şey kontrol edilebilir.

## 11. Konvolüsyonun uygulamaları

### 11.1 Sistem simülasyonu

Ayrık ya da sürekli, genel yapı aynıdır: $x(t)$ giriş, $h(t)$ sistemin dürtü yanıtı, $y(t)$ çıkıştır. Bir sistemin dürtü yanıtı bulunduğunda, girişe ne verilirse verilsin çıkış hesaplanabilir.

Hoca amortisör örneği verdi: bir araba için amortisör yay sabiti seçilecektir. Arabayı farklı arazilerde sürüp her yay sabitini tek tek denemek yerine amortisörü tanımlayan dürtü yanıtı bulunur. Sonra farklı yol koşulları (şu yükseklikte bir çukur, çok daha derin bir çukur) giriş olarak verilip konvolüsyonla çıkışa bakılır. Çıkışta salınım varsa $h$ değiştirilir, yani yay sabiti değiştirilir. Böylece sistem simüle edilir. Benzer şekilde $h$ bir yankı sistemi ise farklı seslere yankı eklenebilir.

Ancak $h$'nin nasıl tasarlanacağı hâlâ çok önemli bir sorudur.

### 11.2 Görüntü konvolüsyonu

İki boyutlu sinyallerde (görüntülerde) de aynı mantık kullanılır: bir şablon (filtre) tüm görüntü üzerinde gezdirilir, her konumda eleman eleman çarpımların toplamı ilgili yere yazılır ve şablon kaydırılır. Seçilen filtreye göre görüntü keskinleştirilebilir ya da bulanıklaştırılabilir.

### 11.3 Konvolüsyonel sinir ağları

Filtre değerlerinin ne olacağı bilinmiyorsa konvolüsyonel sinir ağları (CNN) yardımcı olur; bunlar yapay zekanın yükselişinin en büyük destekçilerinden biridir. Bir CNN konvolüsyon uygular, ardından örnek azaltma (max pooling, derste görülen downsampling) yapar, sonra yeniden konvolüsyon ve örnek azaltma uygular; en sonda bir sinir ağı sınıflandırma yapar. Sınıf kararını verirken kullandığı özellikleri bu katmanlarda kendisi çıkarır. Bu dersteki konvolüsyondan farkı, sabit bir sistem kullanmak yerine sistemin parametrelerini (filtre katsayılarını) veriden öğrenmesidir.

Hoca kitabın önerdiği el yazısı rakam (MNIST veri kümesi) örneğini Colab'de açıp çalıştırdı: GPU'ya bağlanıp hücreler adım adım çalıştırılır; veri indirilir, içinde konvolüsyon katmanı olan bir mimari kurulur ve eğitim birkaç epok sürer. Bu süreçte en uygun konvolüsyon parametreleri bulunmaya çalışılır ve sonunda öğrenilen ağırlıklar görselleştirilebilir (ekrandan, 02:20:00).

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): $y[n]=14\,x[n-20]+2\,x[n-2]$ sistemi için (a) $h[n]$'i bulunuz, (b) $h[n]$'i çiziniz.

> **Çözüm (derste verildi):** $x$ yerine $\delta$ yazılır: $h[n]=14\,\delta[n-20]+2\,\delta[n-2]$. Çizimde $n=2$'de 2 genlikli, $n=20$'de 14 genlikli birer örnek vardır; diğer tüm $n$ değerlerinde $h[n]=0$.

**Soru 2** (ekrandan, 00:20:00): $y(t)=4\,x(t)-2\,x(t+3)$ sisteminin dürtü yanıtını bulunuz. Tahtadaki girişte $x(-5)=x(-2)=1$ iken $y(-5)$ nedir?

> **Çözüm (derste verildi):** $h(t)=4\,\delta(t)-2\,\delta(t+3)$. $y(-5)=4\,x(-5)-2\,x(-2)=4-2=2$.

**Soru 3** (ekrandan, 00:40:00): $x[-1]=1$, $x[0]=1$, $x[1]=2$, $x[2]=0.5$, $x[5]=100$ (diğer yerlerde 0) işaretini dürtüler cinsinden yazınız.

> **Çözüm (derste verildi):** $x[n]=\delta[n+1]+\delta[n]+2\,\delta[n-1]+0.5\,\delta[n-2]+100\,\delta[n-5]=\sum_k x[k]\,\delta[n-k]$.

**Soru 4** (derste sözlü, 00:55:38): $y(t)=4\,x(t)+2\,x(t-2)$ sistemi nedensel midir? Dürtü yanıtını bulup çiziniz.

> **Çözüm (derste verildi):** $h(t)=4\,\delta(t)+2\,\delta(t-2)$; $t=0$'da 4, $t=2$'de 2 genlikli dürtüler. Çıkış yalnız şimdiki ve geçmiş girişe bağlı, $h(t)$ de $t<0$ için sıfır olduğundan sistem nedenseldir.

**Soru 5** (derste sözlü, 00:50:35): $x(t)=2\,\delta(t-1)$ ve $h(t)=5\,\delta(t-1)$ ise $y(t)$'yi konvolüsyonla hesaplayınız.

Derste yalnız integralin kurulması gösterildi: $y(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau$.

> **Çözüm (derste verilmedi):** $y(t)=\int 2\,\delta(\tau-1)\cdot5\,\delta(t-\tau-1)\,d\tau$. Dürtünün eleme özelliğiyle $\tau=1$ konur: $y(t)=10\,\delta(t-2)$. Genel kural: $\delta(t-a)*\delta(t-b)=\delta(t-a-b)$.

**Soru 6** (ekrandan, 02:15:00): $x[n]$: $n=0,1,2$'de $2,2,1$; $h[n]$: $n=0,\dots,4$'te 3 (diğer yerlerde 0). $y[n]=x[n]*h[n]$'yi bütün tam sayı $n$ değerleri için bulunuz.

> **Çözüm (derste verildi, son iki değer ara adım olarak eklendi):** $y[n]=0$ ($n<0$), $y[0]=6$, $y[1]=12$, $y[2]=y[3]=y[4]=15$, $y[5]=9$, $y[6]=3$, $y[n]=0$ ($n\ge7$). numpy ile doğrulandı.

**Soru 7** (ekrandan, 02:05:00): $x(t)=2$ ($0\le t\le2$) ve $h(t)=3$ ($0\le t\le1$) ise $y(t)=x(t)*h(t)$'yi bulunuz.

> **Çözüm (derste verildi):** $y(t)=0$ ($t<0$); $6t$ ($0<t\le1$); $6$ ($1<t\le2$); $18-6t$ ($2<t\le3$); $0$ ($t>3$).

## Dersin Toparlaması

Bu derste, bir sistemin denklemine bakarak her zaman anında ayrı hesap yapmak yerine sistemi dürtü yanıtıyla karakterize etmenin yolu öğrenildi. Girişe $\delta$ verildiğinde elde edilen $h$, sistemin "parmak izi" gibidir. Her sinyalin ağırlıklı ve ötelenmiş dürtülerin toplamı olarak yazılabildiği gösterildi. Sistem doğrusal ve zamanla değişmez olduğunda, bu toplamın çıkışı dürtü yanıtlarının ağırlıklı toplamı olur: konvolüsyon integrali $y(t)=\int x(\tau)h(t-\tau)\,d\tau$ ve konvolüsyon toplamı $y[n]=\sum_k x[k]h[n-k]$. Nedensel sistem ve nedensel girişte integral sınırlarının nasıl daraldığı, ayrıca değişme, birleşme ve dağılma özellikleri görüldü.

Hesaplamanın pratik yolu grafiksel konvolüsyondur: bir sinyali sabit tut, diğerini aynala, kaydır, çarp ve topla ya da alanı bul. Ayrık örnekte bu adımlar her $n$ için uygulandı ve tablo biçiminde pratik bir yol gösterildi; sürekli örnekte her $t$ için ayrı integral almak yerine beş bölge (hiç, kısmi, tam, kısmi, hiç kesişme) belirlenip $t$'ye bağlı ifadeler bulundu. Amortisör, yankı, görüntü filtreleme ve CNN örnekleriyle konvolüsyonun mühendislikteki yeri gösterildi. Konvolüsyon üzerine soru çözümüne sonraki derste devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
