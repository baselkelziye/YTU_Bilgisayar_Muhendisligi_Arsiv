# Ders 3 Genişletilmiş Notu: Sinyal Sınıflandırma Örneği, Kuantalama Uygulaması ve Temel Sinyaller: Birim Basamak, Rampa, Dikdörtgen, Üçgen ve Birim Dürtü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geçen Haftanın Özeti
- 2. Örnek: Bir Sinyalin Enerjisi, Gücü ve Türü
- 3. Ayrık Zamanlı Bir Sinyalin Enerjisi
- 4. Analog ve Sayısal İşaretler
- 5. MATLAB Uygulaması: Tren Sesi ve Kuantalama
- 6. Sönümlü ve Büyüyen Sinüzoidler
- 7. Karmaşık Üstel Sinyaller
- 8. Birim Basamak Fonksiyonu
- 9. Örnek: Kaydırılmış Birim Basamaklar
- 10. Birim Basamak ile Parçalı Fonksiyon Yazma ve Birim Dikdörtgen
- 11. Birim Rampa ve Birim Üçgen
- 12. Temel Sinyallerden Karmaşık Sinyal: Darbeli Doppler Dalga Formu
- 13. Birim Dürtü Fonksiyonu
- 14. Dürtünün Formal Özellikleri ve Eleme Özelliği
- 15. Dürtünün Fiziksel Yorumu
- 16. Dürtü İçeren Fonksiyonların İntegrali ve Basamağın Türevi
- Örnek Sorular

## 1. Geçen Haftanın Özeti

Ders, önceki haftada görülenlerin kısa bir özetiyle başladı. Bir $f(t)$ fonksiyonu verildiğinde (artık bunlara fonksiyon değil, **işaret** deniyor) $2f(3t-4)$ gibi dönüştürülmüş hallerinin çizilmesi istenebiliyordu (ekrandan, 00:15:00). İkinci olarak sinyal türleri görülmüştü: sayısal mı analog mu, ayrık mı sürekli mi, periyodik mi aperiyodik mi, nedensel mi değil mi, tek mi çift mi, deterministik mi rastgele mi.

Hoca ayrıca MATLAB ya da Python'un bir an önce kurulmasını önerdi; ders boyunca yapılacak uygulamalar bu araçlarla ilişkili olacak.

## 2. Örnek: Bir Sinyalin Enerjisi, Gücü ve Türü

### 2.1 Soru

Ekrana şu parçalı sinyal yazıldı (ekrandan, 00:20:00):

$$
x(t)=\begin{cases}0, & t<0\\ e^{-t}, & t\ge 0\end{cases}
$$

İstenenler: gücü ($P$), enerjisi ($E$); sinyal dijital mi analog mu, ayrık mı sürekli mi, tek mi çift mi yoksa hiçbiri mi, nedensel mi, deterministik mi rastgele mi?

### 2.2 Önce çizim

Hoca böyle bir soruda ilk işin sinyali çizmek olduğunu söyledi. $t<0$ için sinyal 0'dır. $t\ge0$ için $e^{-t}$ azalan bir fonksiyondur: $t=0$'da $e^{0}=1$, $t\to\infty$ iken $e^{-\infty}\to0$. Yani sinyal $t=0$'da 1'den başlar ve giderek sıfıra yaklaşır.

### 2.3 Enerji

Enerji formülü:

$$
E=\int_{-\infty}^{\infty}|x(t)|^2\,dt
$$

Sinyal $(-\infty,0)$ aralığında sıfır olduğu için integralin alt sınırı 0'a çekilir:

$$
E=\int_0^\infty \left(e^{-t}\right)^2dt=\int_0^\infty e^{-2t}\,dt=\left.-\tfrac12 e^{-2t}\right|_0^\infty=-0.5\left[e^{-\infty}-e^{0}\right]=-0.5\,[0-1]=0.5
$$

(ekrandan, 00:25:00). Enerji sonlu bir değerdir: $0.5<\infty$.

> **Ders sonrası not:** Tahtadaki ara satırda ilkel fonksiyon $\frac{1}{-2}e^{-t}$ diye yazıldı; doğrusu $\frac{1}{-2}e^{-2t}$'dir. Sınırlarda $e^{-\infty}=0$ ve $e^{0}=1$ olduğu için sonuç (0,5) değişmez. Sonuç sympy ile kontrol edildi.

### 2.4 Güç

Güç, enerjiden kolayca bulunur:

$$
P=\lim_{T\to\infty}\frac{E}{2T}=\lim_{T\to\infty}\frac{0.5}{2T}=0
$$

Sabit bir sayı sonsuza giden bir sayıya bölündüğü için sonuç sıfırdır. Bu, önce enerjiyi bulmanın avantajını gösterir.

### 2.5 Sinyalin türü

- **Analog:** Zamanın her değerinde bir çıkış üretir; $t$ yerine ne yazılırsa bir karşılığı vardır.
- **Sürekli:** Ayrık olsaydı zamanda ayrık ayrık çizgilerle (stem plot) gösterilirdi; burada normal bir eğri vardır.
- **Ne tek ne çift:** Tek ya da çift olması için $t=0$'a göre bir simetri gerekir; burada simetri yoktur.
- **Nedensel:** Nedenselliğin şartı $t<0$ için çıkışın sıfır olmasıdır. $t<0$ için $x(t)=0$ olduğundan sinyal nedenseldir.
- **Deterministik:** Formülle tanımlıdır; $t$ yerine istenen zaman konunca değer hemen bulunur.

Hoca rastgele sinyali bir zar örneğiyle anlattı: her an bir zar atıldığını ve sonucun bir $y(t)$ fonksiyonu olduğunu düşünün. 6, 3, 3, 2, 5 gelebilir; bir sonraki değerin ne olacağı bilinemez. Deterministik sinyalde ise bu belirsizlik yoktur.

**Soru:** Enerjinin birimi joule mü, yani sonuç 0,5 joule mü?
**Cevap:** $x(t)$'nin neyi temsil ettiğini bilmiyoruz. Akım ya da gerilim olsaydı joule anlamlı olabilirdi, ama başka bir büyüklük de ölçülüyor olabilir. Bu yüzden burada enerjiye birim konmaz; yalnız bir sinyalin enerjisi ve gücü ölçülmüştür.

## 3. Ayrık Zamanlı Bir Sinyalin Enerjisi

Sinyal sürekli değil ayrık zamanlı olabilir. Hoca örnek olarak $n=0$'da $-1$, $n=1$'de $1$, $n=2$'de $0$ ve $n=3$'te $-2$ değerini alan bir sinyal verdi ve enerjisini sordu.

Sürekli zamanda integral olan enerji, ayrık zamanda toplama dönüşür; başka hiçbir şey değişmez:

$$
E=\sum_{n=-\infty}^{\infty}|x[n]|^2
$$

Bir ayrık sinyal böyle verildiğinde, değeri verilmeyen noktalar sıfırdır. Bu yüzden, integralde sınırları daralttığımız gibi, burada da toplamı $n=0$'dan $n=3$'e indiririz:

$$
E=\sum_{n=0}^{3}|x[n]|^2=(-1)^2+1^2+0^2+(-2)^2=1+1+0+4=6
$$

$n=2$'deki değer sıfır olduğu için toplama katkısı yoktur. Bir öğrencinin "tek tek mi toplayacağız" sorusunun cevabı da budur.

## 4. Analog ve Sayısal İşaretler

Hoca, analog/sayısal ayrımının sürekli/ayrık zaman ayrımıyla sık karıştırıldığını söyleyip slayt üzerinden bunu netleştirdi (ekrandan, 00:30:00):

- **Analog işaret:** sürekli zaman ve sürekli genlik değerleri.
- **Sayısal işaret:** ayrık zaman ve ayrık genlik değerleri.

Bunu ADC (analog-dijital dönüştürücü) üzerinden hatırlamak kolaydır. ADC'nin arkasında üç adım vardır:

- **Örnekleme:** sinyali zamanda ayrık hale getirir.
- **Kuantalama (nicemleme):** sinyali genlik ekseninde ayrık hale getirir.
- **Kodlama.**

Slayttaki dört grafik iki eksene göre dizilmiştir:

| | Sürekli genlik | Ayrık genlik |
|---|---|---|
| Sürekli zaman | $x(t)$, düzgün dalgalı eğri (analog) | $x(t)$, basamaklı eğri |
| Ayrık zaman | $x[n]$, farklı yüksekliklerde çubuklar | $x[n]$, yalnız birkaç seviyede (2, 1, 0) çubuklar (sayısal) |

Yalnız sol üstteki analog, yalnız sağ alttaki sayısaldır. Sağ alttaki işaret hem zamanda ayrıktır (belirli anlarda çıkış üretir) hem de genlikte yalnız üç seviye alır; bu, kuantalanmış bir çıktıdır. Hangi işaretin sürekli zamanlı olduğuna karar verirken yalnız zamana bakılır: üstteki iki işaret de zamanın her noktasında bir değere sahip olduğundan ikisi de sürekli zaman işaretidir; alttaki ikisi ayrık zaman işaretidir.

## 5. MATLAB Uygulaması: Tren Sesi ve Kuantalama

### 5.1 Sesi yükleme ve dinleme

MATLAB'ın kendi içinde tanımlı bir tren sesi vardır. Kod (ekrandan, 00:35:00):

```matlab
clear all;
load train;
t = 0:1/Fs:(length(y)-1)/Fs;
sound(y,Fs)
```

`load train` ile çalışma alanına iki değişken gelir: 12880 örnekli `y` vektörü (ayrık zaman işareti) ve örnekleme frekansı `Fs = 8192` Hz. Hoca önce "800 kHz" dedi, sonra ekrandan 8192 Hz olduğunu düzeltti. 12880 örnek 8192 Hz ile yaklaşık 1,57 saniyelik bir sese karşılık gelir (python ile hesaplandı).

### 5.2 Çizim

`plot(t,y)` ile çizildiğinde örnek sayısı çok fazla olduğu için sinyal taralı bir alan gibi görünür. İlk "düdük" yaklaşık 0 ile 0,5 saniye arasındadır, ikincisi daha uzundur ve yaklaşık 0,6 ile 1,5 saniye arasında sürer. Yakınlaştırma (zoom) ile tek tek örnekler görülebilir. Hoca bunun, bilgisayardaki sinyallerin neden ayrık olduğunu gösterdiğini vurguladı: bilgisayarda tutulan her şey bir vektördür ve ayrıktır. Ayrık işaretleri çizmek için normalde `stem` kullanılır; `plot` düz çizgi çizer.

### 5.3 Genliği ölçekleme

`2*y` dinlendiğinde ses daha yüksek duyulur, çizildiğinde genlik $[-1,1]$ yerine $[-2,2]$ aralığına çıkar. Bütün değerler iki katına çıkmıştır.

### 5.4 Kuantalama

Tren sesi ayrık zamanlıdır ama genliği 0,8, 0,6 gibi pek çok değer alabildiği için tam bir sayısal işaret değildir. Sayısal hale getirmek için nicemleme gerekir. Önce sinyalin aralığı bulunur: `max(y)` = 1, `min(y)` = $-1$. Bu aralık 4 seviyeye bölünür. Kod (ekrandan, 00:40:00):

```matlab
yQuantized = zeros(1,length(y));
Qstep = (1 - (-1))/4;
for i = 1:length(y)
   yQuantized(i) = floor(y(i)/Qstep)*Qstep + Qstep/2;
end
% sound(yQuantized,Fs)
% figure(2); stem(t,yQuantized'); grid
% ylabel('y[n]'); xlabel('n')
```

Adım $Q=2/4=0.5$'tir. Her örnek $\lfloor y/Q\rfloor Q+Q/2$ ile bir aralığın ortasına çekilir. Sonuç dört seviyedir: $-0.75$, $-0.25$, $0.25$, $0.75$. Hoca çizimde bazı noktaların bu seviyelerin üstüne çıktığını, bunu dikkate almamak gerektiğini söyledi.

> **Ders sonrası not:** Seviyelerin üstüne çıkan noktaların nedeni büyük olasılıkla tam $y=1$ olan örneklerdir: $\lfloor 1/0.5\rfloor\cdot0.5+0.25=1.25$ olur ve bu örnekler beşinci bir seviyeye gider. Formül numpy ile denendi.

4 seviyeli ses belirgin biçimde bozulur. 2 seviyede daha da kalitesizleşir. Seviye sayısı 32'ye çıkarıldığında ses neredeyse orijinal gibi duyulur ve grafik orijinale çok benzer. Kuantalama seviyesi sayısı ses kalitesini doğrudan etkiler. Hoca, bugünkü telefonlardaki ADC'lerin $2^{12}$ mertebesinde seviye kullandığını belirtti.

## 6. Sönümlü ve Büyüyen Sinüzoidler

### 6.1 Tanım

Geçen hafta üstel sinyaller görülmüştü: $e^{\sigma t}$'de $\sigma$ negatifse sinyal giderek azalır, pozitifse giderek artar. Bunun bir adım ötesi sönümlü ya da büyüyen sinüzoidlerdir (ekrandan, 00:45:00):

$$
x(t)=\underbrace{e^{\sigma t}}_{x_1(t)}\;\underbrace{\cos(\omega t+\theta)}_{x_2(t)}
$$

Bu, iki işaretin eleman eleman çarpımıdır. $x_1(t)$ üstel kısımdır, $x_2(t)$ bilinen kosinüstür. $\sigma>0$ ise üstel giderek artar ve çarpımda kosinüsün genliği giderek büyür; $\sigma<0$ ise genlik giderek küçülür. Slayttaki iki grafik $e^{\sigma t}\cos(\omega t)$'yi $\sigma<0$ (zarf daralır) ve $\sigma>0$ (zarf genişler) için gösterir.

### 6.2 MATLAB ile çizim

İstenen: $f_1(t)=e^{-0.02t}$, $f_2(t)=\sin(10\pi t/250)$ ve çarpımlarını çizmek. Hoca "New Script" ile `cizim.m` adlı yeni bir dosya açtı. Kod (ekrandan, 00:50:00):

```matlab
t = -100:0.02:100;

x1 = exp(-0.02*t);
x2 = sin(10*pi*t/250);

x3 = x1.*x2;

plot(t,x3);
```

<!-- BELİRSİZ: x2 satırının sonu karede figür penceresinin arkasında kalıyor; "/250" kısmı altyazıdan alındı. -->

Önce `plot(t,x1)` ile $e^{-t}$'ye benzeyen azalan bir üstel görüldü, sonra `x2` ile sinüs çizildi. Çarpımda çok önemli bir nokta var: `x1` ve `x2` ikisi de $1\times10001$ boyutlu vektörlerdir (hoca "10.000 değer" dedi; karede $1\times10001$). MATLAB "Matrix Laboratory" olduğu için `*` operatörü matris çarpımı yapmaya çalışır ve boyut uyumsuzluğu nedeniyle çarpamaz. İstenen, birinci elemanla birinci elemanın, ikinciyle ikincinin çarpılmasıdır; bunun için araya nokta konur: `.*`. Sonuçta genliği giderek azalan bir sinüs çıkar (karede tepe değeri $t\approx-90$ civarında yaklaşık 6'dan $t=100$'e doğru sıfıra yaklaşır). Üsteki işaret artı olsaydı genlik üstel olarak büyürdü.

## 7. Karmaşık Üstel Sinyaller

Euler açılımı:

$$
e^{j\varphi}=\cos\varphi+j\sin\varphi
$$

> **Hocanın vurgusu:** Euler formülü bizim için çok önemli, sürekli kullanacağız.

Karmaşık üstel bir işaret şöyle yazılabilir:

$$
x(t)=e^{\sigma t}e^{j\omega t}e^{j\theta}=e^{\sigma t}e^{j(\omega t+\theta)}
$$

Euler formülünde $\varphi$ yerine $\omega t+\theta$ konursa

$$
x(t)=e^{\sigma t}\cos(\omega t+\theta)+j\,e^{\sigma t}\sin(\omega t+\theta)
$$

elde edilir. Bu, içinde iki ayrı sinyal varmış gibi düşünülebilir: reel bileşen ve sanal (imajiner) bileşen. İşaret karmaşık olduğu için önceki işaretler gibi doğrudan çizilemez; reel ve sanal kısım ayrı çizilir. Reel kısım kosinüstür ve $t=0$'da en yüksek değerden başlar; sanal kısım sinüstür ve $t=0$'da sıfırdan başlar. $\sigma<0$ ise iki bileşen birlikte giderek küçülür, $\sigma>0$ ise birlikte büyür.

## 8. Birim Basamak Fonksiyonu

Aradan sonra daha basit temel fonksiyonlara geçildi. Birim basamak (unit step, Heaviside) fonksiyonu (ekrandan, 01:00:00):

$$
u(t)=\begin{cases}1, & t\ge 0\\ 0, & t<0\end{cases}
$$

Slaytta $t=0$'daki değer için $1/2$ gibi farklı tanımların da olduğu not edilmiştir. "Birim" denmesinin sebebi basamağın yüksekliğinin 1 olmasıdır.

Hoca $u(t)$'nin türünü sordu: nedenseldir ($t<0$ için sıfır), simetri olmadığı için ne tek ne çifttir, rastgele değişmediği için deterministiktir, sürekli zaman işaretidir. Analog olup olmadığı konusunda ise hoca "soru işareti, henüz bir şey söyleyemeyiz" dedi.

Ayrık zaman karşılığı $u[n]$'dir. Köşeli parantez ve $n$ değişkeni ayrık bir sinyal olduğunu gösterir. $n=0,1,2,3,\dots$ tam sayılarında 1, negatif tam sayılarda 0'dır; üst sınır verilmediği için sonsuza kadar sürer. Sürekli halinden farkı, yalnız tam sayı değerlerinde tanımlı olmasıdır.

MATLAB'da çizmek için bir `n` aralığı tanımlanır (ör. $-10$'dan $10$'a), $n<0$ için 0 ve $n\ge0$ için 1 olan bir `u` vektörü oluşturulur ve `stem(n,u)` ile çizilir. $u[n]$ aslında $[-10,10]$ ile sınırlı değildir; bu sınır yalnız görsel üretmek içindir, çünkü sonsuza kadar çizilemez.

## 9. Örnek: Kaydırılmış Birim Basamaklar

### 9.1 Soru

Aşağıdaki iki işaret çizilecek (ekrandan, 01:05:00):

- a) $f[n]=u[n-5]$
- b) $g[n]=10u[n-5]+10u[n+5]$

### 9.2 a şıkkı

İki bakış açısı var:

- **Öteleme:** $n$'den çıkarılan 5, işaretin sağa 5 birim kayacağını gösterir. $u[n]$ tam $n=0$'da 1 olmaya başladığı için $u[n-5]$ tam $n=5$'te 1 olmaya başlar; öncesindeki değerler 0 olur.
- **Tanımdan:** $u[\cdot]$, içindeki ifade sıfıra eşit ya da büyük olduğunda 1'dir. $n-5\ge0$, yani $n\ge5$ için $f[n]=1$. Zorlanıyorsanız içini sıfıra eşitleyip başlangıç noktasını bulun.

Genlik değişmez, 1 kalır. Önünde 3 olsaydı genlik 3 olurdu.

### 9.3 b şıkkı

Bu, iki sinyalin toplamıdır: $x_1[n]=10u[n-5]$ ve $x_2[n]=10u[n+5]$. Ayrı ayrı çizip toplamak en kolayıdır (ekrandan, 01:10:00):

- $x_1[n]$: $n\ge5$ için 10, öncesinde 0.
- $x_2[n]$: $n\ge-5$ için 10, öncesinde 0.

Toplam:

| Aralık | $x_1[n]$ | $x_2[n]$ | $g[n]$ |
|---|---|---|---|
| $n<-5$ | 0 | 0 | 0 |
| $-5\le n<5$ | 0 | 10 | 10 |
| $n\ge5$ | 10 | 10 | 20 |

$g[n]$ sonsuza kadar 20 olarak devam eder. (Tablo numpy ile kontrol edildi.)

### 9.4 Sürekli zaman karşılığı

Aynı ifade $g(t)=10u(t-5)+10u(t+5)$ olarak sürekli zamanda verilseydi, $t=-5$'te 0'dan 10'a, $t=5$'te 10'dan 20'ye çıkan kademeli (basamaklı) bir fonksiyon elde edilirdi. Fark yalnız, değerlerin tam sayılarda değil bütün $t$'lerde tanımlı olmasıdır.

## 10. Birim Basamak ile Parçalı Fonksiyon Yazma ve Birim Dikdörtgen

### 10.1 Çarpım ile yazma

Parçalı fonksiyonlar, bir fonksiyon ile birim basamağın çarpımı olarak yazılabilir. Dersin başındaki örnek sinyal

$$
x(t)=e^{-t}u(t)
$$

olarak yazılabilir: $u(t)$, $t\ge0$ için 1, $t<0$ için 0 olduğundan $e^{-t}$ ile çarpımı tam istenen parçalı fonksiyonu verir.

### 10.2 Fark ile yazma: darbe

Yalnız $0\le t<1$ aralığında 1 olan bir sinyal

$$
x(t)=u(t)-u(t-1)
$$

olarak yazılabilir. $u(t)$ çizilir, sonra 1 birim sağa kaymış (1 saniye gecikmeli) $u(t-1)$ çizilir ve çıkarılır:

- $t<0$: $0-0=0$
- $0\le t<1$: $1-0=1$
- $t\ge1$: $1-1=0$

Sonuç bir dikdörtgensel darbedir.

### 10.3 Birim dikdörtgen

Bu tür darbenin özel bir adı vardır (ekrandan, 01:15:00):

$$
\mathrm{rect}(t)=\begin{cases}1, & |t|\le 1/2\\ 0, & \text{diğer durumlarda}\end{cases}
$$

Genişliği 1'dir ve simetrik olsun diye eksi ve artı tarafa eşit bölünmüştür ($-1/2$ ile $1/2$ arası). Genliği de 1'dir. Sıfıra göre simetrik olduğu için çift sinyaldir.

## 11. Birim Rampa ve Birim Üçgen

### 11.1 Birim rampa

Birim rampa, birim basamağa benzer ama 1 yerine $t$ yazar:

$$
r(t)=\begin{cases}t, & t\ge0\\ 0, & t<0\end{cases}
$$

Sıfıra kadar sıfırdır, sonra $y=x$ doğrusu gibi devam eder; $t=2$'de değeri 2'dir.

Kritik bilgi: **birim rampa, birim basamağın integralidir** (unit ramp is the integral of the unit step):

$$
r(t)=\int_{-\infty}^{t}u(\tau)\,d\tau
$$

Hoca bunu alan üzerinden anlattı. İntegral alan demektir; $r(t)$'nin bir andaki değeri, $u$'nun o ana kadarki altında kalan alanıdır. $t=1$ için $u$'nun $-\infty$'dan 1'e kadarki alanı 1'dir, yani $r(1)=1$. $t=2$ için alan 2'dir, yani $r(2)=2$. Bunu her nokta için yaparsak rampa ortaya çıkar. Basamak hep aynı seviyede kaldığı için alanın artış miktarı da sabittir; bu yüzden rampanın eğimi sabittir.

### 11.2 Birim üçgen

Birim üçgen mutlak değer kullanır (ekrandan, 01:20:00):

$$
\Delta(t)=\begin{cases}1-|t|, & |t|<1\\ 0, & \text{diğer durumlarda}\end{cases}
$$

$|t|<1$, $-1<t<1$ demektir. $t=0$'da $1-0=1$; $t=1$'de $1-1=0$; $t=-1$'de $|-1|=1$ olduğundan yine 0. Aradaki değerler doğrusal olduğu için $-1$'den 0'a yükselen, 0'dan 1'e alçalan bir üçgen elde edilir.

Hoca bu temel işaretlerde şimdilik çok örnek çözülmediğini, önce nasıl olduklarını ve nasıl çizileceklerini anlamak gerektiğini söyledi.

## 12. Temel Sinyallerden Karmaşık Sinyal: Darbeli Doppler Dalga Formu

### 12.1 Sinyal

Şimdiye kadarki işaretler temel işaretlerdir; bunlar birleştirilerek daha karmaşık işaretler elde edilir. Örnek: **darbeli Doppler RF dalga formu** (Pulsed Doppler RF Waveform) (ekrandan, 01:25:00). Slayttaki tanım: RF kosinüs $\tau$ mikrosaniye boyunca açılır, her $T$ mikrosaniyede tekrarlanır, toplam $N$ darbe. Grafikte $-2T,-T,0,T,2T$ merkezli beş kısa kosinüs paketi vardır, genlik $-A$ ile $A$ arasındadır.

Hoca slayttaki ölçüm platformunu araştırdığını, bunun genellikle uydulara monte edilen bir radar olduğunu söyledi. Darbeli Doppler radarı, ultrasonik sensör gibi mesafe ölçer ama uydu üzerinden ve daha kaliteli çıktı üretir. Yani bu sinyal gelişigüzel değil, gerçek bir amaç için kullanılır.

### 12.2 Nasıl üretilir?

Hoca, sinüs, kosinüs, rampa, dikdörtgen darbe ve üstel fonksiyonlardan bu sinyalin nasıl elde edilebileceğini sordu. Cevap gelmeyince adım adım kurdu:

- Grafikte bir kosinüs vardır ve kosinüs sürekli devam eder.
- Bazı aralıklarda çıkışın sıfır olması, çarpmayı akla getirir: kosinüsün o kısmı sıfır değerli bir sinyalle çarpılırsa "kapatılmış" olur.
- Açık olan aralıklarda değeri $A$ olan bir sinyal gerekir. Yani genliği $A$, genişliği $\tau$ olan dikdörtgen darbeler gerekir.
- Tek bir darbe yoktur; beş darbe vardır.

Darbelerin kurulumu:

- Sunumdaki birim darbe $\mathrm{rect}(t)$ alınır.
- Genliği $A$ yapmak için $A$ ile çarpılır: $A\,\mathrm{rect}(t)$.
- Genişliği 1'den $\tau$'ya çıkarmak için zamanda ölçekleme kullanılır. $x(at)$'de $a$'ya göre sinyal zamanda sıkışır ya da genişler; $a=1/\tau$ seçilirse genişlik $\tau$ olur: $A\,\mathrm{rect}(t/\tau)$.
- Darbeyi $-2T$'ye taşımak için zamanda kaydırma kullanılır. Sola kaydırıldığı için artı: $A\,\mathrm{rect}\!\left(\frac{t+2T}{\tau}\right)$.
- Benzer şekilde: $-T$ için $A\,\mathrm{rect}\!\left(\frac{t+T}{\tau}\right)$, $T$ için $A\,\mathrm{rect}\!\left(\frac{t-T}{\tau}\right)$, $2T$ için $A\,\mathrm{rect}\!\left(\frac{t-2T}{\tau}\right)$.

Bunların toplamı RF taşıyıcı $\cos(\omega t)$ ile çarpılınca darbeli Doppler dalga formu elde edilir (ekrandan, 01:30:00):

$$
x(t)=\sum_{n=-2}^{2}A\,\mathrm{rect}\!\left(\frac{t-nT}{\tau}\right)\cos(\omega t)
$$

Hoca bu kısmın biraz karışık geldiğini kabul etti: yeni bir fonksiyon üzerinde aynı anda genlik çarpımı, zamanda ölçekleme ve zamanda kaydırma yapıldığı için şaşırmak normaldir.

## 13. Birim Dürtü Fonksiyonu

### 13.1 Tanım

> **Hocanın vurgusu:** Belki bu ders için en önemli fonksiyon delta (dürtü, impulse) fonksiyonudur. Çok kilit bir nokta, odaklanın.

$\delta(t)$ ile gösterilir. Kuralları basittir ama sabit bir şekli olmadığı için yorumlamak zordur:

- $t=0$ noktasında çok yüksek bir değere sahiptir.
- $t$ sıfırdan uzaklaştıkça küçük değerler üretir.
- İntegrali 1'dir:

$$
\int_{-\infty}^{\infty}\delta(t)\,dt=1
$$

Fiziksel karşılığı, altında kalan alanın 1 olmasıdır. Bu yüzden tek bir dürtü fonksiyonu yoktur: bu kurallara uyan her fonksiyon dürtü olarak düşünülebilir. Slaytta alanı 1 olan farklı şekiller gösterildi. Genişlik ($\epsilon$) çok küçülürse, alanın 1 kalması için yükseklik giderek uzar: çok küçük bir aralıkta çok yüksek bir çıktı.

### 13.2 Gösterim

Bu çeşitliliği genelleştirmek için dürtü bir ok ile gösterilir (ekrandan, 01:35:00). Ayrık zamandaki çubuk gibi görünse de ucunda ok vardır; bu, $\delta(t)$'yi gösterir. Genliği 1 ve 0 noktası civarında tanımlıdır; bu gösterim tamamen görselleştirme amaçlıdır. Bundan sonra dürtü denince, $t=0$'da bir "değer veren" ve $t\ne0$ için sıfır olan bu yapı düşünülecek.

Hoca daha önce sorulan bir soruyu aktardı:

**Soru:** Sürekli zamandayız, neden dürtüyü ayrık gibi gösteriyoruz?
**Cevap:** Ayrık değil; fonksiyonun özelliği budur. Dürtü, adı üstünde, bir anda tanımlı bir şeydir. Fiziksel olarak çekiçle demire bir anda vurulduğunda çıkan ses ya da beyzbol sopasının topa vurması gibi: o anda çok yüksek güçlü, yüksek enerjili bir olay.

### 13.3 $t+1+\delta(t)$ örneği

Slaytta $t+1+\delta(t)$ fonksiyonu çizilmiştir: $-1$'den geçen bir doğru ve $t=0$'da ayrıca bir ok. Hoca, dürtünün doğrunun değerine 1 eklenerek çizilmediğini, ayrıca gösterildiğini vurguladı; çünkü dürtünün değeri doğrudan 1 değildir, altındaki alan 1'dir.

- $t=-1$'deki değer: $-1+1+0=0$.
- $t=0$'daki değer: hoca bunu $0+1+\delta(0)$ olarak yazıp dürtüyü 1 gibi yorumladı ve $2$ buldu; hemen yanındaki noktalarda dürtünün katkısı yoktur.

> **Ders sonrası not:** Hoca $t=0$'daki değeri "2" diye yorumladı. Slaydın kendisinin de belirttiği gibi, $\delta(t)$ hiçbir $t$ için gerçek bir değerle tanımlı değildir; yalnız integral içindeki davranışı tanımlıdır. Bu yüzden "$t=0$'da 2" ifadesi, dürtünün ağırlığını (alanını) noktaya eklemiş gibi düşünen sezgisel bir yorumdur, matematiksel bir değer değildir.

**Soru:** Dürtü için $t=0$'da değeri 1 dediniz, ama genişliği $\epsilon$ olan dikdörtgen gösterimde yükseklik $1/\epsilon$ olmuyor mu?
**Cevap:** Dürtü farklı biçimlerde tanımlanabilir (dikdörtgen, üçgen ya da başka şekiller) ve bunları tek bir kalıba sokmak mümkün değildir. Ortak noktaları altlarındaki alanın 1 olmasıdır. Bu yüzden genelde dürtüyü sadece o anda, anlık olarak tanımlı kabul edip o noktaya 1 eklemiş gibi varsayıyoruz. Bunun anlık bir varsayım olduğunun altını çizmek gerekir.

### 13.4 Ayrık zaman dürtüsü

Ayrık karşılığı $\delta[n]$ çok benzerdir: yalnız $n=0$'da 1, diğer yerlerde 0 olan bir işarettir. MATLAB'da `n` $-10$'dan $10$'a tanımlanır, `x` sıfır olan noktada 1 diğer yerlerde 0 yapılır ve `stem(n,x)` ile çizilir.

### 13.5 Ötelenmiş dürtülerin çizimi

Soru: $f(t)=3\delta(t-3)+5\delta(t+1)$ nasıl çizilir?

- **Öteleme yolu:** $\delta(t-3)$, $\delta(t)$'nin 3 birim sağa ötelenmişidir; $t=3$'te genliği 3 olan bir ok çizilir. $\delta(t+1)$ 1 birim sola ötelenmiştir; $t=-1$'de genliği 5 olan bir ok çizilir.
- **Sıfıra eşitleme yolu:** $t-3=0\Rightarrow t=3$'te bir dürtü; $t+1=0\Rightarrow t=-1$'de bir dürtü.

İki yol da aynı sonucu verir; bir öğrencinin cevabı da bununla uyuştu.

## 14. Dürtünün Formal Özellikleri ve Eleme Özelliği

### 14.1 Formal tanım

Dürtü formal olarak şu özellikle tanımlanır (ekrandan, 01:40:00):

$$
\int_{-\infty}^{\infty}f(t)\,\delta(t)\,dt=f(0)
$$

Koşul: $f$, $t=0$'da sürekli olmalıdır. Fikir: $\delta$ çok küçük bir zaman aralığında etkilidir ve bu aralıkta $f(t)\approx f(0)$'dır. Slayt ayrıca $\delta(t)$'nin hiçbir $t$ için gerçekten tanımlı olmadığını, yalnız integraldeki davranışının tanımlı olduğunu; kavramsal olarak $t\ne0$ için 0 ve $t=0$'da sonsuz olmasının matematiksel olarak anlamlı olmadığını belirtir.

Hoca bunu bir çizimle anlattı (ekrandan, 01:45:00): rastgele bir $f(t)$ eğrisi ve altında $t=0$'da birim genlikli bir $\delta(t)$ oku. İkisi eleman eleman çarpılırsa, $\delta$ sıfır dışında sıfır olduğu için $f$'in diğer bölgeleri bastırılır; yalnız $t=0$ civarındaki değer kalır. Dürtü $f$'i o noktada "örneklemiş" olur. Bu yüzden dürtü içeren integraller çok kolay hesaplanır.

### 14.2 Skaler ve çarpım

Önüne bir sabit (skaler) $\alpha$ eklenirse, sabit integral dışına çıkar:

$$
\int_{-\infty}^{\infty}\alpha f(t)\delta(t)\,dt=\alpha f(0)
$$

İki fonksiyonun çarpımı varsa, çarpımın değişme özelliğiyle ilk ikisi tek bir fonksiyon gibi düşünülür:

$$
\int_{-\infty}^{\infty}f(t)g(t)\delta(t)\,dt=f(0)\,g(0)
$$

Yani iki fonksiyonun sıfırdaki değerleri çarpılır; diğer noktalar dürtü sıfır olduğu için hiç önemli değildir.

### 14.3 Eleme (sifting) özelliği

$f$'in herhangi bir noktadaki değerini almak için dürtü o konuma kaydırılır:

$$
\int_{-\infty}^{\infty}f(t)\,\delta(t-t_0)\,dt=f(t_0)
$$

Örneğin $\delta(t-5)$, $t=5$'te bir dürtüdür ve $f$'i 5 noktasında örnekler. Buna örnekleme özelliği de denir: seçilen dürtünün konumuna göre istenen noktadaki değer çekilebilir.

### 14.4 İntegral sınırları

İntegralde dürtünün bulunduğu nokta aralığın içinde olmalıdır (ekrandan, 01:50:00):

- $a<0$ ve $b>0$ ise $\int_a^b\delta(t)\,dt=1$, çünkü dürtü sınırların içindedir.
- $a>0$ ya da $b<0$ (ve $a<b$) ise $\int_a^b\delta(t)\,dt=0$, çünkü dürtü aralığın dışındadır. Örneğin sıfırın biraz sağından 1'e kadar integral alınırsa sonuç 0'dır.
- $a=0$ ya da $b=0$ ise belirsizdir (ambiguous).

Bütün bu anlatım, dürtünün tam $t=0$'da tanımlı olduğunu ve integralin bu noktayı kapsaması gerektiğini gösterir.

### 14.5 Eleme özelliği örneği

Slaytta $[-2,3]$ aralığında, bir sabit terim ve üç ötelenmiş dürtü içeren bir integral verildi. Hoca integrali parçalara ayırdı:

$$
\int_{-2}^{3}2f(t)\,dt+\int_{-2}^{3}f(t)\,\delta(t+1)\,dt-3\int_{-2}^{3}f(t)\,\delta(t-1)\,dt+2\int_{-2}^{3}f(t)\,\delta(t+3)\,dt
$$

<!-- BELİRSİZ: Slaydın kendisi kare aralığına düşmedi; integralin ilk hali ve terimlerin işaretleri yalnız altyazıdan kuruldu. -->

- İlk terim: $f(t)$ bilinmediği için olduğu gibi kalır.
- $\delta(t+1)$: $t+1=0\Rightarrow t=-1$; sonuç $f(-1)$.
- $\delta(t-1)$: $t=1$; sonuç $-3f(1)$.
- $\delta(t+3)$: $t=-3$; hoca önce $2f(-3)$ yazılması gerektiğini düşündü.

**Soru:** İntegral aralığı $[-2,3]$ olduğuna göre $-3$ aralığın dışında kalmıyor mu?
**Cevap:** Evet, doğru. $-3$ aralığın dışında olduğu için o terim sıfırdır; slayttaki sonuçta bu yüzden yoktur.

Sonuç:

$$
2\int_{-2}^{3}f(t)\,dt+f(-1)-3f(1)
$$

(Aralık dışındaki dürtünün sıfır verdiği ve $t=1$'deki dürtünün $f(1)$'i seçtiği sympy ile bir deneme fonksiyonu üzerinde kontrol edildi.)

## 15. Dürtünün Fiziksel Yorumu

Dürtü fonksiyonları fiziksel sinyalleri modellemek için kullanılır (ekrandan, 01:55:00): kısa bir zaman aralığında etkili olan ve etkisi sinyalin integraline bağlı olan olaylar.

Slayttaki örnek: $t=2$'de bir çekiç darbesi ya da sopanın topa vurması. Kuvvet $f$, $m$ kütlesine $t=1.999$ s ile $t=2.001$ s arasında etki eder:

$$
\int_{1.999}^{2.001}f(t)\,dt=I\quad(\text{mekanik impuls, N}\cdot\text{s})
$$

Darbe hızda şu değişimi yaratır:

$$
v(2.001)-v(1.999)=\frac{1}{m}\int_{1.999}^{2.001}f(\tau)\,d\tau=\frac{I}{m}
$$

Çoğu uygulamada bu kuvvet, $t=2$'de büyüklüğü $I$ olan bir dürtü olarak modellenir. Hoca tenis ya da beyzbol vuruşunun da bir anda çok yüksek etki ürettiğini ekledi.

İkinci örnek hızlı şarj olan bir kondansatördür (hoca süper kapasitörü andı). Bir devrede kondansatörün $t=0$'da anahtar kapanır kapanmaz anında şarj olması istenirse, akım çok kısa sürede çok hızlı akar; akımın çizimi bir dürtü biçimine dönüşür.

## 16. Dürtü İçeren Fonksiyonların İntegrali ve Basamağın Türevi

### 16.1 Dürtü içeren fonksiyonun integrali

Dürtü içeren bir fonksiyonun integrali her dürtüde, dürtünün büyüklüğü kadar sıçrama yapar. Örnek (ekrandan, 02:00:00):

$$
x(t)=1+\delta(t-1)-2\delta(t-2),\qquad y(t)=\int_0^t x(\tau)\,d\tau
$$

Hoca, $x(t)$'nin tanımına "$t\ge0$" koşulunun yazılması gerektiğini belirtti, çünkü sıfır öncesi için bir şey verilmemiş.

Çözüm alan mantığıyla kurulur:

- Dürtüler olmasaydı $x(t)=1$ olurdu. Basamağın integrali rampa olduğu için $y(t)$ eğimi 1 olan bir rampa gibi artardı.
- $t=1$'in hemen öncesinde alan yaklaşık 1'dir.
- $t=1$'deki dürtünün alanı 1'dir; alan anlık olarak 1 artar ve $y$ 2'ye çıkar.
- Sonraki alanlar öncekileri de içerdiği için $y$ bu seviyenin üstünden artmaya devam eder; $t=2$'nin hemen öncesinde yaklaşık 3'tür.
- $t=2$'deki dürtünün genliği $-2$'dir; $y$ anlık olarak 2 düşer ve yaklaşık 1'e iner.
- Sonra fonksiyon sonsuza kadar artmaya devam eder.

| $t$ | $y(t)$ |
|---|---|
| $0.5$ | $0.5$ |
| $1^-$ | $\approx1$ |
| $1^+$ | $\approx2$ |
| $2^-$ | $\approx3$ |
| $2^+$ | $\approx1$ |
| $3$ | $2$ |

(Değerler sympy ile hesaplandı.)

### 16.2 Birim basamağın türevi

Hoca tersini sordu: $x(t)=\dfrac{du(t)}{dt}$ nasıl çizilir? Öğrencilerden "rampa", "sıfır" ve "sıfır anında bir, diğer yerlerde sıfır" cevapları geldi; hoca en doğru cevabın sonuncusu olduğunu söyledi.

Açıklama: türev değişim demektir. Sabit bir fonksiyonun (ör. $x(t)=2$) türevi sıfırdır, çünkü değişim yoktur. $u(t)$, $t<0$'da 0'da, $t>0$'da 1'de sabit kalır; bu bölgelerde eğim sıfırdır. Ama tam $t=0$'da 0'dan 1'e ani bir değişim olur. Bu anlık değişim dürtü ile gösterilir:

$$
\frac{du(t)}{dt}=\delta(t),\qquad \int_{-\infty}^{t}\delta(\tau)\,d\tau=u(t)
$$

Türev ve integral birbirinin tersi olduğu için birim dürtünün integrali birim basamaktır. Bu, bir önceki örnekteki sıçramaların da başka bir açıdan yorumudur.

Ders sonunda hoca MATLAB ya da Python ile kendi uygulamalarını geliştirmeyi önerdi: mikrofondan birkaç saniyelik ses kaydedip görselleştirmek, genliğini artırıp azaltmak; kameradan görüntü alıp piksel değerlerini incelemek. İlerleyen haftalarda Fourier dönüşümü öğrenildiğinde bu değerlerin nasıl bir çıktı üreteceği tahmin edilebilecek; ses içeriğini önceden tanımlı bir kütüphanede arayan Shazam benzeri bir uygulama bile yapılabilecek.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): $x(t)=0$ ($t<0$), $x(t)=e^{-t}$ ($t\ge0$) sinyali için $P$ ve $E$'yi bulunuz. Sinyal dijital mi analog mu, ayrık mı sürekli mi, tek mi çift mi hiçbiri mi, nedensel mi, deterministik mi rastgele mi?

> **Çözüm (derste verildi):** $E=\int_0^\infty e^{-2t}dt=0.5$; $P=\lim_{T\to\infty}0.5/(2T)=0$. Analog, sürekli, ne tek ne çift, nedensel, deterministik.

**Soru 2** (derste sözlü, 00:26:23): $x[0]=-1$, $x[1]=1$, $x[2]=0$, $x[3]=-2$ olan (diğer yerlerde 0) ayrık sinyalin enerjisi nedir?

> **Çözüm (derste verildi):** $E=\sum_{n=0}^{3}|x[n]|^2=1+1+0+4=6$.

**Soru 3** (ekrandan, 00:30:00): Slayttaki dört işaretten hangisi analog, hangisi sayısaldır? Hangileri sürekli, hangileri ayrık zamanlıdır?

> **Çözüm (derste verildi):** Analog yalnız sürekli zaman ve sürekli genlikli olandır; sayısal yalnız ayrık zaman ve ayrık genlikli olandır. Üst sıradaki iki işaret sürekli zaman, alt sıradaki iki işaret ayrık zaman işaretidir.

**Soru 4** (derste sözlü, 00:45:53): $f_1(t)=e^{-0.02t}$ ve $f_2(t)=\sin(10\pi t/250)$ ile çarpımlarını MATLAB'da çiziniz.

> **Çözüm (derste verildi):** `t = -100:0.02:100; x1 = exp(-0.02*t); x2 = sin(10*pi*t/250); x3 = x1.*x2; plot(t,x3)`. Çarpımda `.*` kullanılmalıdır; sonuç genliği giderek azalan bir sinüstür.

**Soru 5** (ekrandan, 01:05:00): a) $f[n]=u[n-5]$, b) $g[n]=10u[n-5]+10u[n+5]$ işaretlerini çiziniz.

> **Çözüm (derste verildi):** a) $n\ge5$ için 1, öncesinde 0. b) $n<-5$ için 0, $-5\le n<5$ için 10, $n\ge5$ için 20.

**Soru 6** (ekrandan, 01:25:00): Darbeli Doppler RF dalga formu, sinüs, kosinüs, rampa, dikdörtgen darbe ve üstel fonksiyonlar kullanılarak nasıl elde edilir?

> **Çözüm (derste verildi):** $x(t)=\sum_{n=-2}^{2}A\,\mathrm{rect}\!\left(\frac{t-nT}{\tau}\right)\cos(\omega t)$: genliği $A$, genişliği $\tau$ olan ve $nT$'ye kaydırılan dikdörtgen darbelerin toplamı bir kosinüs taşıyıcıyla çarpılır.

**Soru 7** (derste sözlü, 01:35:44): $t+1+\delta(t)$ fonksiyonunun $t=-1$'deki ve $t=0$'daki değeri nedir?

> **Çözüm (derste verildi):** $t=-1$'de 0. $t=0$'da hoca dürtüyü 1 gibi yorumlayarak 2 dedi (bu yorumun sezgisel olduğu, Bölüm 13.3'teki ders sonrası notta açıklandı).

**Soru 8** (derste sözlü, 01:40:42): $f(t)=3\delta(t-3)+5\delta(t+1)$ nasıl çizilir?

> **Çözüm (derste verildi):** $t=3$'te genliği 3 olan bir ok, $t=-1$'de genliği 5 olan bir ok.

**Soru 9** (derste sözlü, 01:51:00): $[-2,3]$ aralığında $2f(t)$ terimi ile $\delta(t+1)$, $-3\delta(t-1)$ ve $2\delta(t+3)$ dürtülerinin $f(t)$ ile çarpımlarını içeren integrali çözünüz.

<!-- BELİRSİZ: Soru metni slayttan okunamadı; terimler altyazıdan kuruldu. -->

> **Çözüm (derste verildi):** $2\int_{-2}^{3}f(t)\,dt+f(-1)-3f(1)$; $t=-3$'teki dürtü aralığın dışında olduğu için katkısı sıfırdır.

**Soru 10** (ekrandan, 02:00:00): $x(t)=1+\delta(t-1)-2\delta(t-2)$ ve $y(t)=\int_0^t x(\tau)\,d\tau$ için $y(t)$'yi çiziniz.

> **Çözüm (derste verildi):** $y$ eğimi 1 olan bir rampa gibi artar, $t=1$'de 1 yukarı sıçrar (yaklaşık 1'den 2'ye), $t=2$'de 2 aşağı düşer (yaklaşık 3'ten 1'e) ve sonra artmaya devam eder.

**Soru 11** (derste sözlü, 02:00:26): $x(t)=\dfrac{du(t)}{dt}$ nasıl çizilir?

> **Çözüm (derste verildi):** $x(t)=\delta(t)$: $t=0$'daki ani değişim dürtü olarak gösterilir, diğer yerlerde türev sıfırdır.

## Dersin Toparlaması

Bu derste önce bir sinyalin enerjisi, gücü ve türü bir örnek üzerinden birlikte bulundu ve ayrık zamanda enerjinin toplamla hesaplandığı görüldü. Analog/sayısal ayrımının genliğe, sürekli/ayrık ayrımının ise yalnız zamana baktığı netleştirildi. MATLAB'da tren sesi yüklenip çizildi ve farklı seviye sayılarıyla kuantalanarak seviye sayısının ses kalitesine etkisi dinlendi. Sönümlü/büyüyen sinüzoidler ve karmaşık üstel sinyaller Euler formülüyle yorumlandı; MATLAB'da eleman eleman çarpım için `.*` kullanılması gerektiği gösterildi.

Ardından temel sinyaller (birim basamak, dikdörtgen, rampa, üçgen) tanımlandı ve bunların kaydırma, ölçekleme ve toplamayla nasıl birleştirildiği hem basit örneklerde hem de darbeli Doppler dalga formunda görüldü. Son olarak dersin en önemli fonksiyonlarından biri olan birim dürtü; tanımı, gösterimi, eleme özelliği, integral sınırları, fiziksel yorumu ve basamakla türev/integral ilişkisi üzerinden işlendi. Hoca ilerleyen derslerde Fourier dönüşümüyle bu sinyallerin frekans içeriğinin yorumlanacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
