# Ders 9 Genişletilmiş Notu: Fourier Dönüşümüyle Sistem Analizi, Örnekleme ve Örtüşme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Fourier Dönüşümünün Tekrarı ve Dönüşümler Ailesi
- 2. Diferansiyel Denklemden Frekans Yanıtı
- 3. Fourier Dönüşümüyle Sistem Çıkışını Bulma
- 4. Örneklemenin Amacı ve Sistem Gerçeklemesi
- 5. Düzgün Örnekleme ve Örnekleme Hızı
- 6. Dijital Ses Depolama Hesabı
- 7. Normalize (Sayısal) Frekans
- 8. Örtüşme (Aliasing) ve Katlanma
- 9. MATLAB/Octave ile Frekans Analizi: DFT ve FFT
- 10. Yankı Sistemi: Dürtü Yanıtıyla Konvolüsyon
- 11. Vektörel İşlem ve Performans
- 12. Soru-Cevap: Temel Frekans
- Örnek Sorular

## 1. Fourier Dönüşümünün Tekrarı ve Dönüşümler Ailesi

Ders, bir önceki haftada büyük ölçüde tamamlanan Fourier dönüşümünün kısa bir tekrarıyla başladı. Fourier dönüşümü, periyodik olmayan işaretlerin frekans spektrumunu analiz etmek için kullanılır. Herhangi bir $x(t)$ işaretinden frekans düzlemindeki $X(\omega)$'ya geçmek için dönüşüm integrali uygulanır (ekrandan, 00:15:00):

$$
X(\omega)=\int_{-\infty}^{\infty}x(t)\,e^{-j\omega t}\,dt .
$$

Önceki derste dönüşümün özellikleri tablosu üzerinden geçilmişti: zamanda türev alma, zamanda integral alma ve konvolüsyon. Bunlardan en önemlisi, zaman düzlemindeki konvolüsyonun frekans düzleminde doğrudan çarpma olmasıdır:

$$
x(t)*h(t)\ \longleftrightarrow\ X(\omega)\,H(\omega).
$$

Hoca, paylaşılan ders klasöründe frekans düzlemi analizinin uygulamalarını içeren ek belgeler olduğunu, bazılarının haberleşme ya da kontrol alanına yönelik olduğunu ama örneklerin incelenmesinin faydalı olacağını söyledi. FIR filtrelerle ilgili kısmın Z dönüşümü görüldükten sonra okunmasını önerdi.

Bu derste kullanılan Fourier dönüşümü sürekli zamanlı işaretler içindir. Hoca dönüşümler ailesini şöyle özetledi:

- Sürekli zamanda Fourier dönüşümünün daha genel hali Laplace dönüşümüdür (sonraki ders).
- Ayrık zamanlı bir $x[n]$ için de Fourier dönüşümü vardır; orada frekans değişkeni küçük $\omega$ yerine büyük $\Omega$ ile gösterilir. Buna ayrık zamanlı Fourier dönüşümü denir.
- Ayrık zamanlı Fourier dönüşümünün daha genel hali Z dönüşümüdür.

## 2. Diferansiyel Denklemden Frekans Yanıtı

### 2.1 Problem

İlk soru şu sistemi tanımlıyordu (ekrandan, 00:20:00):

$$
y'(t)+2y(t)=x(t)+x'(t).
$$

Girişi ve çıkışı olduğu için bu bir sistemdir ve sistemin frekans yanıtı (frequency response) isteniyor. Dürtü yanıtı (impulse response) zaman düzleminde $h(t)$ ile gösterilir; onun frekans düzlemindeki karşılığı yine $h$ harfiyle, $H(\omega)$ olarak yazılır ve frekans yanıtı adını alır:

$$
h(t)\ \longleftrightarrow\ H(\omega).
$$

Diferansiyel denklem çözmeyi bilseydik önce $h(t)$'yi bulur, sonra Fourier dönüşümüyle $H(\omega)$'ya geçerdik. Denklem birinci mertebeden ve sabit katsayılıdır (terimlerin önünde $t$'ye bağlı bir katsayı yoktur; örneğin $t\,y'(t)$ gibi bir terim olsaydı sabit katsayılı olmazdı). Zor bir denklem olmasa da bu yöntem henüz bilinmediği için Fourier dönüşümünün özelliklerinden gidilir.

### 2.2 Türev Özelliği

Fourier operatörü $\mathcal{F}$ ile gösterilirse $\mathcal{F}\{x(t)\}=X(\omega)$ ve $\mathcal{F}\{y(t)\}=Y(\omega)$'dır. Türev özelliği şöyledir (ekrandan, 00:25:00):

$$
\frac{d^n x(t)}{dt^n}\ \longleftrightarrow\ (j\omega)^n\,X(\omega),
$$

burada $j=\sqrt{-1}$, $\omega$ ise frekans değişkenidir. Denklemin her iki tarafına dönüşüm uygulanır:

$$
(j\omega)\,Y(\omega)+2\,Y(\omega)=X(\omega)+(j\omega)\,X(\omega).
$$

### 2.3 Frekans Yanıtı ve Transfer Fonksiyonu

Frekans yanıtı çıkışın girişe oranıdır:

$$
H(\omega)=\frac{Y(\omega)}{X(\omega)}.
$$

Hoca bu oranın sistemin nasıl davrandığını verdiğini, Laplace dönüşümünde aynı kavramın $H(s)$ olarak yazılıp transfer fonksiyonu diye adlandırılacağını not etti. Sol tarafta $Y(\omega)$, sağ tarafta $X(\omega)$ paranteze alınır:

$$
Y(\omega)\,(2+j\omega)=X(\omega)\,(1+j\omega)
\quad\Rightarrow\quad
H(\omega)=\frac{1+j\omega}{2+j\omega}.
$$

Sorunun cevabı burada biter. Daha basit bir biçim için pay paydaya bölünür:

$$
H(\omega)=1-\frac{1}{2+j\omega}.
$$

### 2.4 Dürtü Yanıtının Bulunması

$h(t)$ bilinirse sisteme herhangi bir giriş uygulandığında zaman düzleminde nasıl çalışacağı bulunabilir. $h(t)=\mathcal{F}^{-1}\{H(\omega)\}$ olduğundan ve Fourier dönüşümü doğrusal olduğundan ters dönüşüm terim terim alınır:

- Fourier dönüşümü $1$ olan işaret Dirac delta $\delta(t)$'dir. Hoca deltanın neredeyse bütün dönüşümlerinin (Fourier, Laplace) $1$ çıktığını hatırlattı.
- $\dfrac{1}{2+j\omega}$ için bir öğrenci $e^{-2t}$ cevabını verdi. Hoca eksik olanın sağ taraflılık olduğunu, cevabın $e^{-2t}u(t)$ olması gerektiğini söyledi; bu çift tabloda $e^{-bt}u(t)\leftrightarrow\dfrac{1}{b+j\omega}$ olarak geçer.

Sonuç (ekrandan, 00:25:00):

$$
h(t)=\delta(t)-e^{-2t}u(t).
$$

Tablo yetmezse ters Fourier dönüşüm integraline $\dfrac{1}{2+j\omega}$ yerine konup integral hesaplanabilir; hoca bunun MATLAB gibi araçlarla hesaplamalı olarak da yapılabildiğini söyledi.

> **Hocanın vurgusu:** $u(t)$ unutulmamalıdır; $e^{-2t}$ tek başına doğru cevap değildir.

### 2.5 Herhangi Bir Giriş İçin Çıkış

$h(t)$ elde edildikten sonra örneğin $x(t)=\sin(3\pi t)$ gibi istenen bir giriş seçilebilir. Çıkış konvolüsyonla bulunur: $y(t)=x(t)*h(t)$. Ama $H(\omega)$ zaten elimizdeyse konvolüsyona gerek yoktur: $X(\omega)$ bulunur, $H(\omega)$ ile çarpılır, elde edilen $Y(\omega)$'nın ters dönüşümü alınır.

> **Hocanın vurgusu:** Konvolüsyon integralini hesaplamaktansa dönüşümleri alıp çarpmak ve ters dönüşüm almak her zaman daha kolaydır.

## 3. Fourier Dönüşümüyle Sistem Çıkışını Bulma

### 3.1 Problem

Doğrusal ve zamanla değişmeyen (DZD, LTI) bir sistem şöyle tanımlanıyor (ekrandan, 00:30:00):

$$
\frac{dy(t)}{dt}+2y(t)=x(t).
$$

Fourier dönüşümü kullanılarak iki farklı giriş için $y(t)$ isteniyor: a) $x(t)=e^{-t}u(t)$, b) $x(t)=u(t)$.

### 3.2 Frekans Yanıtı

Dönüşüm uygulanınca $j\omega\,Y(\omega)+2Y(\omega)=X(\omega)$ olur. Buradan (ekrandan, 00:40:00):

$$
H(\omega)=\frac{Y(\omega)}{X(\omega)}=\frac{1}{2+j\omega}
\quad\longleftrightarrow\quad h(t)=e^{-2t}u(t).
$$

> **Hocanın vurgusu:** Ezberlemeyin. Ezberlenecek bir şey varsa o da $y(t)$'nin dönüşümünün $Y(\omega)$, $x(t)$'nin dönüşümünün $X(\omega)$ olduğudur; o da aslında mantıktır.

### 3.3 a) Şıkkı: $x(t)=e^{-t}u(t)$

Giriş $e^{-bt}u(t)$ biçimindedir ($b=1$), bu yüzden:

$$
X(\omega)=\frac{1}{1+j\omega}.
$$

Çıkışın dönüşümü:

$$
Y(\omega)=X(\omega)\,H(\omega)=\frac{1}{(2+j\omega)(1+j\omega)}.
$$

Bu ifadenin ters dönüşümü için basit kesirlere ayırma yapılır (Calculus dersindeki gibi):

$$
\frac{1}{(2+j\omega)(1+j\omega)}=\frac{A}{2+j\omega}+\frac{B}{1+j\omega}.
$$

Payda eşitlenince:

$$
1=A(1+j\omega)+B(2+j\omega)=j\omega\,(A+B)+(A+2B).
$$

Sol tarafta $j\omega$'lı terim olmadığından katsayılar eşitlenir:

- $A+B=0$
- $A+2B=1$

İkinci denklemden birincisi çıkarılınca $B=1$, buradan $A=-1$ bulunur. Böylece (ekrandan, 00:40:00):

$$
Y(\omega)=\frac{1}{1+j\omega}-\frac{1}{2+j\omega}.
$$

Her terim tablodaki $e^{-bt}u(t)$ çiftine karşılık gelir. İkisi de sağ taraflı olduğu için $u(t)$ paranteze alınır:

$$
y(t)=\mathcal{F}^{-1}\{Y(\omega)\}=\left(e^{-t}-e^{-2t}\right)u(t).
$$

Bu sonuç python ile sayısal olarak doğrulandı: $(e^{-t}-e^{-2t})u(t)$'nin sayısal Fourier integrali çeşitli $\omega$ değerlerinde $\dfrac{1}{(2+j\omega)(1+j\omega)}$ ile aynı çıktı.

Hoca bu sonucun kullanımını iki soruyla gösterdi:

- $t=100$ anında sistem nasıl cevap verir? $t$ yerine $100$ yazılır: $y(100)=(e^{-100}-e^{-200})\,u(100)$.
- $t=-300$ anında? Çıkış sıfırdır, çünkü $u(t)$ sıfırdan itibaren tanımlıdır.

Hiç diferansiyel denklem çözmeden bu sonuca ulaşılması Fourier dönüşümünün sağladığı kolaylıktır.

### 3.4 b) Şıkkı: $x(t)=u(t)$

Hoca bu şıkkı öğrencilere bıraktı: önce girişin Fourier dönüşümü alınacak, $H(\omega)$ ile çarpılacak, sonra ters dönüşüm alınacak. Çözüm "Örnek Sorular" bölümünde verilmiştir (derste verilmedi).

## 4. Örneklemenin Amacı ve Sistem Gerçeklemesi

### 4.1 Neden Örnekleme?

Örnekleme (sampling), işaretin sürekli zamandan ayrık zamana dönüştürülmesi ve böylece işlenebilmesi için yapılır. Hoca, kaydedilen sesin sürekli olup olmadığına dair gelen bir soruya şöyle cevap verdi: kaydedilen ses sürekli değildir. Bir şey kaydediliyorsa orada örnekleme yapılmış demektir. Ses kaydeden bir fonksiyon (`record` gibi), bilgisayarın mikrofonundan örnekleme ve nicemleme (quantization) yaparak işareti sayısal hale getirir. Bu işaret `plot` ile çizdirilirse noktalar birleştirildiği için yaklaşık olarak sürekli görünür; ayrık hali `stem` ile görülür.

Örneklemenin ölçüsü önemlidir, çünkü yanlış örneklemede örtüşme (aliasing) denen bir durum ortaya çıkabilir (ekrandan, 00:45:00).

### 4.2 Analog ve Sayısal Gerçekleme

Hoca sistem gerçeklemesinin iki yolunu slayttan anlattı (ekrandan, 00:50:00):

- Analog/elektronik: Dirençler, kondansatörler, op-amp'ler gibi devre elemanları $x(t)$'den doğrudan $y(t)$ üretir (örneğin yükselteçler, devre teorisi derslerindeki devreler).
- Sayısal/mikroişlemci: $x(t)$ bellekte saklanan sayılara çevrilir. Akış:

```text
x(t) --> [A/D dönüştürücü] --> x[n] --> [Bilgisayar] --> y[n] --> [D/A dönüştürücü] --> y(t)
```

Bilgisayar işin içine girdiğinde işaretin önce analogdan sayısala dönüştürülmesi (ADC) ve $x[n]$ elde edilmesi gerekir. İşlemden sonra $y[n]$ tekrar sürekliye çevrilerek $y(t)$ elde edilir. $x[n]$'deki $n$, C dilindeki bir dizinin $i$'inci elemanına benzer.

### 4.3 "Sürekli" İşaret Kavramı

Bir soru üzerine hoca, sürekli zamanlı (continuous) işaretlerin her zaman analog olduğunu, ancak buradaki "sürekli" kelimesinin matematikteki sürekli fonksiyon kavramı olmadığını söyledi. Süreksizlik noktaları olan bir işaret matematikte sürekli değildir ama işaret olarak sürekli zamanlı bir işarettir. Sürekli zamanlı ile analog aynı anlamda; ayrık (discrete) ile sayısal da birbirine yakın anlamda kullanılır.

## 5. Düzgün Örnekleme ve Örnekleme Hızı

### 5.1 Düzgün Örnekleme

Düzgün (uniform) örneklemede $t$ yerine $nT_s$ ya da $n/f_s$ yazılır:

$$
x[n]=x(nT_s)=x\!\left(\frac{n}{f_s}\right),\qquad f_s=\frac{1}{T_s}.
$$

Elde edilen işaret mutlaka $n$'ye bağlıdır ve köşeli parantezle yazılır.

Örnek: $T_s=125\ \mu s$ ise $f_s=\dfrac{1}{125\times10^{-6}}=8000$ Hz $=8$ kHz. (Hoca hesap sırasında mikro önekini önce $10^{-3}$ diye karıştırdı, sonra $10^{-6}$ olduğunu doğruladı.)

### 5.2 Örnek: 100 Hz Kosinüs

Slayttaki örnek $x(t)=\cos(2\pi\,100\,t)$ işaretidir (ekrandan, 00:55:00). Frekansı formülden doğrudan $100$ Hz'dir; ya da grafikten işaretin kendini $0.01$ s'de tekrar ettiği görülür ve $f=1/0.01=100$ Hz bulunur.

- $T_s=0.0005$ s ($f_s=2$ kHz) ile örneklenince $x[n]=\cos(2\pi\cdot100\cdot0.0005\,n)=\cos(0.1\pi n)$ olur. Bir periyotta 20 örnek vardır.
- $T_s=0.002$ s ($f_s=500$ Hz) ile örneklenince $x[n]=\cos(0.4\pi n)$ olur; örnekler seyrekleşir.

> **Ders sonrası not:** Hoca birinci durumda sonucu "$\cos(n\pi)$" diye söyledi ve tahtaya da öyle yazdı; doğrusu $2\pi\cdot100\cdot0.0005=0.1\pi$ olduğundan $\cos(0.1\pi n)$'dir. Hoca ikinci örnekleme aralığını sözlü olarak "0.02" dedi; slaytta $T_s=0.002$ yazar ve hocanın söylediği $500$ Hz bu değere karşılık gelir.

### 5.3 Sağlıklı Geri Elde Etme ve Örnekleme Teoremi

Hoca "işareti sağlıklı elde etmek"in iki anlamı olduğunu söyledi:

- Örnek noktaları birleştirildiğinde (interpolasyon) özgün işaret bulunabilmeli.
- Birden fazla sinüzoidal bileşen varsa bunlar birbirine karışmadan geri elde edilebilmeli.

Örnekleme hızının ölçütü Shannon ya da Nyquist örnekleme teoremidir: işaretin içindeki en yüksek frekanslı bileşenin en az iki katı hızla örnekleme yapılmalıdır:

$$
f_s\ \ge\ 2f_{\max}.
$$

Karmaşık bir işaretin periyodunu doğrudan bulmak zordur; örneğin kaydedilen bir sesin periyodu bulunamaz. Ama sesin Fourier dönüşümü alındığında frekans bileşenleri $f_1,f_2,\dots,f_n$ kolayca görülür; bunların en büyüğünün iki katı $f_s$ olarak seçilir. Bu yüzden örnekleme hızını belirlemek için de Fourier dönüşümü gerekir.

Hoca geri çatma (reconstruction) problemini slayttaki grafikle anlattı: iki farklı kosinüs aynı noktalarda örneklenirse, geri çatılan işaretle özgün işaret farklı olabilir. Örneğin örneklenmiş $\cos(0.4\pi n)$'ye $2\pi n$ eklenirse $\cos(2.4\pi n)$, $4\pi n$ eklenirse $\cos(4.4\pi n)$ elde edilir; bunlar örnek noktalarında aynı değerleri verir ve işaretler birbirine karışır.

## 6. Dijital Ses Depolama Hesabı

Slayttaki örnek (ekrandan, 01:00:00):

- $x[n]$ örneklenmiş bir sinüzoiddir; bellekte saklanan bir sayı listesidir.
- CD hızı saniyede 44 100 örnektir.
- Örnekler 16 bittir, yani $16/8=2$ bayttır.
- Stereo kayıt 2 kanal kullanır (iki mikrofonla kayıt gibi düşünülebilir).

Bir dakikalık ses için bayt sayısı:

$$
\underbrace{2}_{\text{kanal}}\times\underbrace{\tfrac{16}{8}}_{\text{bayt/örnek}}\times\underbrace{60}_{\text{s}}\times\underbrace{44100}_{\text{örnek/s}}=10\,584\,000\ \text{bayt}\approx10.584\ \text{MB}.
$$

Burada "mega" milyon anlamında kullanılmıştır. Daha doğru yazmak için bayt sayısı 1024'e bölünerek kilobayta, tekrar 1024'e bölünerek megabayta çevrilebilir. Hoca, benzer bir hesabın daha önce görüntü üzerinde anlatıldığını belirtti.

> **Ders sonrası not:** Hoca hesabı ikinci kez yaparken $60\times2\times44100=5\,292\,000$ bayt buldu ve bunu yaklaşık 5292 kilobayt olarak yorumladı. Bu hesapta örnek başına 2 bayt çarpanı ($16/8$) unutulmuştur. Doğrusu $10\,584\,000$ bayttır; 1024 tabanında bu yaklaşık $10.09$ MiB eder (python ile doğrulandı).

## 7. Normalize (Sayısal) Frekans

Her işaret teorik olarak frekans düzleminde kosinüsler cinsinden yazılabilir. Bir bileşen $A\cos(\omega t+\varphi)$ ise $t$ yerine $nT_s$ yazılınca:

$$
x[n]=A\cos(\omega\,nT_s+\varphi)=A\cos(\hat\omega\,n+\varphi),\qquad
\hat\omega=\omega T_s=2\pi\frac{f}{f_s}.
$$

$n$ çarpımın dışında bırakılır; geriye kalan $\hat\omega$ (omega şapka) normalize frekans ya da sayısal (dijital) frekanstır. Hocanın anlatımıyla bu, işaretin frekansının örnekleme frekansına oranıdır.

- $\hat\omega$'nın birimi radyandır (radyan bölü saniye değildir), çünkü $T_s$ ile çarpılarak saniye birimi düşer.
- $f$, $0$ ile $f_s$ arasında değişirken $\hat\omega$, $0$ ile $2\pi$ arasında değişir.

Örnek: 100 Hz'lik bir bileşen 1 kHz ile örneklenirse $f/f_s=0.1$, yani $\hat\omega=2\pi\cdot0.1=0.2\pi$'dir. Fourier dönüşümünde bunun bir de karmaşık eşleniği ($-0.2\pi$) vardır.

## 8. Örtüşme (Aliasing) ve Katlanma

### 8.1 Trigonometrik Temel

Örtüşmenin kaynağı kosinüsün $2\pi$ periyotlu olmasıdır (ekrandan, 00:45:00):

$$
\cos(x+2\pi)=\cos(x).
$$

Birim çemberde bir $x$ açısına $2\pi$ eklenince aynı noktaya gelinir. Bu yüzden $\cos(\hat\omega n)=\cos\big((\hat\omega+2\pi k)\,n\big)$ her tam sayı $k$ için geçerlidir. Frekans düzlemine geçildiğinde işaretler sinüs ve kosinüs bileşenlerine ayrıldığı için, bu kosinüsler örneklemeden sonra çakışırsa frekans düzleminde işaretler birbirine karışır.

### 8.2 İki Bileşenli İlk Örnek

Hoca şu işareti yazdı (ekrandan, 00:45:00):

$$
x(t)=\cos(200\pi t)+\cos(400\pi t).
$$

Örneklemeden sonra $t$ yerine $n/f_s$ yazılınca $\cos(\alpha n)+\cos(\beta n)$ biçimi elde edilir; $\alpha$ ve $\beta$ örnekleme frekansına bağlıdır. Eğer bir gün $\alpha n$ ile $\beta n$ ($2\pi$'nin katları kadar farkla) eşit olursa, iki sinüzoidal bileşenli işaret tek bir bileşeni varmış gibi davranır.

$f_s=1000$ Hz ile örneklenince ($t=n/1000$) birinci terim $\cos(0.2\pi n)$, ikinci terim $\cos(0.4\pi n)$ olur. $0.2\pi$'ye $2\pi$'nin hangi katı eklenirse eklensin ($2.2\pi$, $4.2\pi$, ...) $0.4\pi$ elde edilemez; bu yüzden örtüşme yoktur. Bileşen frekansları $100$ Hz ve $200$ Hz'dir; 1000 Hz bunların rahatça iki katının üstündedir.

> **Ders sonrası not:** Hoca burada "en az 200 Hz ile örneklersek örtüşme olmaz" dedi. En yüksek bileşen $200$ Hz olduğundan örnekleme teoremine göre en az $2\times200=400$ Hz gerekir.

### 8.3 Örtüşme Türetimi

Slayttaki örnek (ekrandan, 01:05:00):

$$
x_1(t)=\cos(400\pi t),\ f_s=1000\ \text{Hz}\quad\Rightarrow\quad
x_1[n]=\cos\!\left(400\pi\frac{n}{1000}\right)=\cos(0.4\pi n).
$$

$$
x_2(t)=\cos(2400\pi t),\ f_s=1000\ \text{Hz}\quad\Rightarrow\quad
x_2[n]=\cos(2.4\pi n)=\cos(0.4\pi n+2\pi n)=\cos(0.4\pi n).
$$

İşaret $x(t)=x_1(t)+x_2(t)$ ise ve 1000 Hz ile örneklenirse, $x_1$'in sayısal frekansı $0.4\pi$, $x_2$'ninki $2.4\pi$ olur. $2\pi$ geri gelindiğinde ikisi tamamen örtüşür ve birbirine karışır. Örtüşmenin ortaya çıkma sebebi budur. Genel olarak, temel frekansa örnekleme frekansının katları eklendiğinde aynı sonuç elde ediliyorsa bileşenler birbirinden ayrılamaz.

Hoca bir sonraki soruyu da sordu: $\cos(1000\pi t)+\cos(2400\pi t)$ işareti en az kaç Hz ile örneklenmelidir? Bileşenler $500$ Hz ve $1200$ Hz olduğundan, cevap en yüksek frekansın iki katı olan $2400$ Hz'dir. Bu hızda elde edilen bileşenlere $\pm2\pi$ eklendiğinde birbirine karışmazlar.

<!-- BELİRSİZ: Hocanın bu soru için verdiği oranlar ("1000 bölü 2400, 2400 bölü 2400") altyazıda karışık; tam değerler kareden doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** Örnekleme hızı tam $2f_{\max}$'a eşit seçildiğinde en yüksek bileşen $\hat\omega=\pi$'ye düşer ve fazına göre sıfır örnekler verebilir. Bu yüzden pratikte $f_s>2f_{\max}$ (kesin büyük) seçilir.

### 8.4 Sınavda Gelebilecek Soru Tipi

> **Hocanın vurgusu:** Bir $x(t)$ işareti verilir, içinde belki 3-4 bileşen olur. "Bunu $f_s=500$ Hz ile örneklediğinizde elde edilen işareti bulun. Örneklendikten sonra örtüşme oluşur mu? Oluşuyorsa neden oluşuyor, oluşmuyorsa neden oluşmuyor, açıklayın" denir. Bu derste anlatılan ifadelerle çözülür.

### 8.5 Spektrum Üzerinde Örnekler

Hoca slayttaki spektrum grafikleri üzerinden üç durumu karşılaştırdı. Spektrumda $A\cos(2\pi f t+\varphi)$'nin örneklenmiş hali $\pm\hat\omega$'da $\tfrac12X$ ve $\tfrac12X^*$ çizgileri olarak görünür ve bu çizgiler $2\pi$ aralıklarla tekrar eder.

- Aşırı örnekleme: 100 Hz kosinüs 1000 Hz ile örneklenir (yaklaşık 10 katı). Bileşenler $\pm0.2\pi$'dedir; kopyaları $1.8\pi$, $-1.8\pi$, $2.2\pi$, $3.8\pi$, ... gibi yerlere düşer ve hiçbiri temel bileşenlerle örtüşmez.
- Örtüşme durumu: 100 Hz kosinüs 80 Hz ile örneklenir. $\hat\omega=2\pi\cdot100/80=2.5\pi$ olur. $2\pi$ çıkarıldığında $0.5\pi$'ye, $-2.5\pi$ ise $-0.5\pi$'ye gelir; ayrıca $\pm1.5\pi$'de de çizgiler görünür. Yüzlük bir işaret 80 ile örneklendiği için bileşenler doğru yerde kalmaz ve geri çatmada farklı bir işaret elde edilir.
- Katlanma durumu: 100 Hz kosinüs $T_s=8$ ms ($f_s=125$ Hz) ile örneklenir (ekrandan, 01:25:00). $x[n]=A\cos\!\big(2\pi(100)(n/125)+\varphi\big)$ için $\hat\omega=1.6\pi$ olur. $1.6\pi-2\pi=-0.4\pi$ ve $-1.6\pi+2\pi=0.4\pi$ olduğundan, temel aralıkta $\pm0.4\pi$'de çizgiler görünür (ekrandan, 01:10:00). Bu çizgiler eşlenik yer değiştirmiş haldedir (katlanma). Grafikte 100 Hz'lik özgün dalga ile örnek noktalarından geçen çok daha yavaş kesikli dalga görülür.

Geri çatma alçak geçiren bir filtreyle yapılır: belirli bir frekans aralığı alınıp ters Fourier dönüşümü uygulanır. Aralıkta fazladan çizgiler varsa, tek bir sinüzoidal bileşen yerine iki bileşen çıkar. Örneğin bir örnekte $\cos(1.6\pi n)$ ile birlikte $\cos(0.4\pi n)$ bileşeni de görünür. Bu fazladan bileşenler yanlış örneklemeden, yani örnekleme frekansının düşük seçilmesinden kaynaklanır. 100 Hz'lik işaretin bu sorunu yaşamaması için en az 200 Hz ile örneklenmesi gerekir.

Hoca ayrıca bir örnekte DC bileşenin nasıl ortaya çıkabileceğini anlattı: 100 Hz'lik kosinüs 100 Hz ile örneklenirse $\hat\omega=\pm2\pi$ olur ve $2\pi$ kaydırıldığında bileşen $0$ frekansına düşer. İşarette aslında DC bileşen yokken, yanlış örnekleme yüzünden geri çatılan işarete DC bileşen eklenmiş gibi olur.

<!-- BELİRSİZ: 01:02:58 civarında hocanın "DC bileşen olan bir işaret" dediği slayttaki işaretin tam ifadesi karede görülmedi. -->

> **Hocanın vurgusu:** Sağlıklı geri elde etme için işaretin içindeki en büyük frekans bileşeninin iki katı kadar örnekleme yapmak zorunludur.

## 9. MATLAB/Octave ile Frekans Analizi: DFT ve FFT

### 9.1 Sentezden Analize

Hoca, önceki derste Fourier serisi katsayılarından 75 bileşenle kare dalga sentezlenen kodu hatırlattı ve çalıştırdı. Sentezlenen işaret analiz edilerek Fourier katsayılarına yakın değerler tekrar bulunabilir; bunun yolu Fourier dönüşümünü uygulamaktır. Ancak bilgisayarda sürekli dönüşüm yapılamaz; ayrık karşılığı olan ayrık Fourier dönüşümü (DFT) kullanılır.

### 9.2 DFT'nin Karmaşıklığı ve FFT

Fourier integrali kodlanmak istendiğinde (ekrandan, 01:30:00):

$$
X(\omega)=\int x(t)\,e^{-j\omega t}\,dt\ \ \longrightarrow\ \ \sum_{\omega}\sum_{t}x(t)\,e^{-j\omega t}
$$

biçiminde iki toplam sembolüne, yani iç içe iki döngüye ihtiyaç vardır; çünkü hem $x(t)$ hem $e^{-j\omega t}$ $t$'ye göre değişir ve bu her frekans için tekrarlanır. Sonsuz örnek yerine $N$ örnek vardır ve belli bir frekans aralığında toplam alınır.

Hoca bunu ayrık konvolüsyona benzetti: $[1,2,1]$ ve $[1,2,3]$ dizileri için ikinci dizi ters çevrilip ($[3,2,1]$) kaydırılır; her kaydırmada örtüşen elemanlar çarpılıp toplanır. İlk örtüşmede sonuç $1$'dir. Bu da iç içe iki döngüdür ve karmaşıklığı $O(N^2)$'dir.

> **Ek bilgi (derste anlatılmadı):** Bu iki dizinin tam konvolüsyonu $[1,2,1]*[1,2,3]=[1,4,8,8,3]$'tür (python ile doğrulandı); hocanın söylediği ilk değer $1$ bu dizinin ilk elemanıdır.

DFT'yi hızlı hesaplayan algoritma hızlı Fourier dönüşümüdür (FFT). FFT matematiksel bir düzenlemeyle karmaşıklığı düşürür; hoca bunun algoritma analizi dersinde anlatıldığını ve bir sıralama algoritmasındaki iyileştirmeye benzediğini söyledi.

> **Ders sonrası not:** Hoca FFT'nin karmaşıklığını "log n log n'e indiriyor" diye söyledi; doğrusu $O(N\log N)$'dir.

### 9.3 `fft` ve `fftshift`

MATLAB'de `fft` varsayılan haliyle uygulandığında spektrumun kaydırılmış (0 ile $f_s$ arası) göründüğü görülür. Matematiksel hesapta çizilen sıfır merkezli spektrumu görmek için `fftshift` fonksiyonu kullanılır. Hoca Python'da da benzer `fft` ve `fftshift` fonksiyonları olduğunu söyledi. MATLAB yardım sayfasındaki örnekte iki frekans bileşenli bir işaretin genlik spektrumunda her bileşen için artı ve eksi frekansta birer tepe görülür.

### 9.4 Octave Örneği

Hoca yardım sayfasındaki örneği uyarlayarak Octave'da şu kodu yazdı (ekrandan, 01:35:00):

```matlab
t = 0:1/100:10-1/100;                        % Time vector
x = cos(2*pi*100*t) + cos(2*pi*400*t);
y = fft(x);                                  % Compute DFT of x
m = abs(y);                                  % Magnitude
y(m<1e-6) = 0;
p = unwrap(angle(y));                        % Phase

f = (0:length(y)-1)*100/length(y);           % Frequency vector

subplot(3,1,1)
plot(f,m)
title('Magnitude')
ax = gca;
ax.XTick = [15 40 60 85];

subplot(3,1,2)
plot(f,p*180/pi)
title('Phase')
ax = gca;
ax.XTick = [15 40 60 85]

subplot(3,1,3)
plot(t,x)
title('time')
```

Kodun adımları:

- Zaman vektörü $0$'dan $10$ saniyeye $1/100$ adımla oluşturulur (örnekleme hızı $100$ Hz).
- `fft` ile DFT alınır, `abs` ile genlik bulunur.
- Çok küçük değerler (sayısal hatalar) sıfırlanır ki spektrum temiz görünsün.
- `unwrap(angle(y))` ile faz bulunur.
- Frekans vektörü $0$ ile $100$ Hz arasında oluşturulur.

İlk denemede bileşenler çok az göründüğü için hoca frekansları değiştirdi ve sonunda $15$ Hz ve $30$ Hz'lik iki kosinüs kullandı. Genlik spektrumunda $15$ ve $30$'da tepeler görüldü; spektrum kaydırılmamış olduğu için $0$–$100$ aralığında ayna görüntüleri de vardır (eksi frekanslar). `fftshift` ile eksi frekanslar sıfırın soluna alınabilir.

> **Ders sonrası not:** Kodun ilk halinde örnekleme hızı $100$ Hz iken $100$ Hz ve $400$ Hz'lik kosinüsler kullanılıyordu. Bu frekanslar $f_s$'nin katları olduğundan büyük olasılıkla her ikisi de $\hat\omega=0$'a örtüştü ve işaret sabit ($x[n]=2$) çıktı (python ile kontrol edildi). Bileşenlerin görünmemesinin sebebi büyük olasılıkla bu örtüşmedir; $15$ ve $30$ Hz ise $f_s/2=50$ Hz'in altında kaldığı için doğru görünür.

Hoca bu yöntemin bir uygulamasını da anlattı: telefon tuşlarına basıldığında üretilen sesin FFT'si alınır, iki tepe frekansı bulunur ve bu frekans çiftinin bir tablodan hangi tuşa (örneğin 3, 5 ya da kare tuşu) karşılık geldiği belirlenir.

## 10. Yankı Sistemi: Dürtü Yanıtıyla Konvolüsyon

Hoca bir önceki uygulamadaki yankı sistemini yeniden açıkladı. Sistem şöyle tanımlanıyordu (ekrandan, 01:40:00):

$$
y[n]=x[n]+x[n-400]+x[n-800]
$$

ve kodda gecikmeli terimler $0.4$ katsayısıyla zayıflatılmıştı, yani:

$$
y[n]=x[n]+0.4\,x[n-400]+0.4\,x[n-800].
$$

Bu ifadeyi uygulamanın doğru yolu önce dürtü yanıtını çıkarmaktır:

$$
h[n]=\delta[n]+0.4\,\delta[n-400]+0.4\,\delta[n-800].
$$

Yani $h$ dizisi $n=0$'da $1$, $n=400$ ve $n=800$'de $0.4$, diğer her yerde $0$ olan yaklaşık 800 elemanlı bir dizidir. Ses bu diziyle konvolüsyona sokulduğunda (ekrandan, 00:50:00):

- Sıfırdaki tepe sesin kendisini verir.
- 400'deki tepe, sesin 400 örnek gecikmeli bir kopyasını ekler (ilk yankı).
- 800'deki tepe, 800 örnek gecikmeli ikinci bir kopya ekler (ikinci yankı).

Katsayının $0.4$ seçilmesinin sebebi yankının özgün sesten daha alçak olmasını sağlamaktır; aynı genlikte olursa ses çok karmaşık ve gürültülü duyulur.

> **Hocanın vurgusu:** Bu, $x[n]$'in 400. ve 800. örneklerini sese eklemek demek değildir. $x[n]$'in 400. örneğinde sıfır ya da çok büyük bir değer olabilir; onu eklemek konvolüsyon değildir. Önce $y[n]/x[n]$ ilişkisinden dürtü yanıtı $h[n]$ çıkarılmalı, sonra konvolüsyon hesaplanmalıdır.

Konvolüsyon kodda iki iç içe döngüyle yazılmıştı: her $n$ için $h[k]\,x[n-k]$ çarpımları $y[n]$'ye toplanır. Octave bu işlemi seri yaptığı için yavaş çalıştı; bu da bir sonraki konuya geçiş oldu.

## 11. Vektörel İşlem ve Performans

### 11.1 MATLAB'in Vektör Tabanlı Yapısı

Hoca MATLAB'in tam anlamıyla bir dil değil, arka planda dil gibi kullanılabilen bir paket program olduğunu ve vektör tabanlı çalıştığını söyledi (ekrandan, 01:45:00). Bu ortamda klasik döngülü programlama yapılırsa program yavaşlar, çünkü veri çok büyüktür: 10 saniyelik müzik kaydında yaklaşık 400 bin örnek vardır.

İki diziyi toplayıp üçüncüsüne atmak C'de tek döngüyle yapılır ve karmaşıklığı $O(N)$'dir. Ama $a_i+b_i$ işlemlerinin her biri diğerlerinden bağımsızdır; bu yüzden paralel işlenebilir. MATLAB'in kütüphanesi bu bağımsızlığı kullanarak vektörel toplamayı yaklaşık tek adımda yapar. Matris çarpımında da her satır-sütun çarpım toplamı diğerlerinden bağımsız olduğu için aynı paralelleştirme uygulanır. İşlemcide çok çekirdek ve boru hattı (pipeline) yapıları vardır.

Hoca bunu bir benzetmeyle açıkladı: altı şeritli bir köprüden arabaları tek tek geçirmek, daha fazlasını geçirme imkânı varken boşuna kuyruk oluşturmaktır.

### 11.2 Döngü ve Vektörel İşlem Karşılaştırması

Slayttaki ilk örnekte 1'den 10'a kadar sayıların kareleri ya da kare kökleri döngüyle tek tek hesaplanmak yerine bir $x$ vektörü oluşturulup tek ifadeyle hesaplanır. İkinci örnek, $10000\times10000$'lik sıfır matrisin her elemanına 100 eklemektir (ekrandan, 01:50:00):

```matlab
% slow.m
A=zeros(10000);
tic
[xs ys] = size(A);
for i=1:xs
  for j=1:ys
    A(i,j)=A(i,j)+100;
  end
end
toc

% slow2.m
A=zeros(10000);
tic
[xs ys] = size(A);
for j=1:ys
  for i=1:xs
    A(i,j)=A(i,j)+100;
  end
end
toc

% fast.m
A=zeros(10000);
tic
A=A+100;
toc
```

Ölçülen süreler:

| Kod | Yöntem | Süre (yaklaşık) |
|---|---|---|
| `slow.m` | önce satır, sonra sütun döngüsü | 19.6 s |
| `slow2.m` | döngü sırası değiştirilmiş | 3.5 s |
| `fast.m` | vektörel `A=A+100` | 0.45 s |

Slayttaki yüzdelerle `slow.m`, `slow2.m`'den yaklaşık %455.8, `fast.m`'den yaklaşık %4276.5 daha yavaştır; `slow2.m` de `fast.m`'den yaklaşık %687.4 daha yavaştır. Döngü sırasının etkisi, bilgisayar mimarisinde matrisin satır yönünde ya da sütun yönünde dolaşılması arasındaki performans farkından gelir. `tic` ve `toc` süre ölçmek için kullanılır.

> **Ek bilgi (derste anlatılmadı):** MATLAB matrisleri bellekte sütun sütun (column-major) saklar. İç döngünün satır indisi $i$ üzerinde dönmesi ardışık bellek adreslerine erişmek demektir ve önbelleği daha iyi kullanır; `slow2.m`'nin daha hızlı olmasının sebebi budur.

> **Hocanın vurgusu:** MATLAB ya da Python gibi dillerde optimize program yazmak için klasik döngülerden olabildiğince kaçınılmalı, işlemler vektör ya da matris işlemleri olarak yapılmalıdır. Bir bilgisayar mühendisi için ise önce C dilinin mantığını, bellek ve hız kullanımını en temelden öğrenmek önemlidir; sonrası daha kolaydır.

Hoca bu bağlamda programlama dillerinin popülerlik sıralamasını gösteren bir sitede C'nin yıllardır üst sıralarda olduğunu, bir şeyi en temelden ve tamamen kendiniz yapmanız gerektiğinde hâlâ C, C++ ve gerektiğinde assembly'nin kullanıldığını söyledi. Python'ın veri bilimi, gömülü sistemler ve web tarafında yaygın olduğu için bugün öne çıktığını ekledi.

## 12. Soru-Cevap: Temel Frekans

**Soru:** Önceki derste temel frekansla ilgili soru çözülmüştü. Temel frekans $\omega_0$ mı, yoksa $f_0$ mı? Birinde $1/T_0$, diğerinde $2\pi/T_0$ kullanılıyordu.

**Cevap:** İkisi de olur. Periyodik bir işaret için (ekrandan, 01:55:00):

- Periyot $T_0=2\pi$ ise $f_0=\dfrac{1}{T_0}=\dfrac{1}{2\pi}$ Hz, açısal frekans $\omega_0=2\pi f_0=\dfrac{2\pi}{2\pi}=1$ rad/s olur.
- Periyot $T_0=5$ s olsaydı $f_0=\dfrac15$ Hz ve $\omega_0=\dfrac{2\pi}{5}$ rad/s olurdu.

Fark birimdedir: $f_0$'ın birimi Hz'dir (saniye temel birim olduğundan $1/\text{s}=\text{Hz}$); $\omega_0$'da $2\pi$ radyan bulunur, birimi radyan/saniyedir.

İşaret Fourier serisine açılmış karmaşık bir işaretse ve frekans bileşenleri $f_1,f_2,\dots,f_n$ biliniyorsa, temel frekans bunların en büyük ortak böleni (EBOB, GCD) alınarak bulunur. Bileşenler $\omega_1,\omega_2,\dots,\omega_n$ cinsinden verilmişse de aynı şekilde EBOB alınabilir; $2\pi$ hepsinde ortak olduğu için sonuç değişmez ve $\omega_0$ ile $f_0$ arasında $\omega_0=2\pi f_0$ ile geçilir.

Formülde de durum aynıdır: Fourier serisi katsayısı formülünde üstel terim $e^{-jk\omega_0 t}$ olarak da $e^{-jk2\pi f_0 t}$ olarak da görülebilir. $\omega_0$ zaten hesaplandıysa doğrudan yazılır; elde $f_0$ varsa açık hali $2\pi f_0$ yazılır. İkisi birbirinin yerine konmaktan ibarettir.

> **Hocanın vurgusu:** Takıldığınız şeyleri sınavdan önce sorun; yanlışınızı sınavdan sonra görmek çok geç olabilir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:20:00)

$y'(t)+2y(t)=x(t)+x'(t)$ ile tanımlanan sistemin frekans yanıtını bulun.

**Çözüm (derste verildi):** Fourier dönüşümüyle $(j\omega)Y(\omega)+2Y(\omega)=X(\omega)+(j\omega)X(\omega)$. Buradan

$$
H(\omega)=\frac{Y(\omega)}{X(\omega)}=\frac{1+j\omega}{2+j\omega}=1-\frac{1}{2+j\omega},
\qquad h(t)=\delta(t)-e^{-2t}u(t).
$$

### Soru 2 (ekrandan, 00:30:00)

Bir DZD sistem $\dfrac{dy(t)}{dt}+2y(t)=x(t)$ ile tanımlanıyor. Fourier dönüşümünü kullanarak a) $x(t)=e^{-t}u(t)$, b) $x(t)=u(t)$ için $y(t)$'yi bulun.

**Çözüm a) (derste verildi):** $H(\omega)=\dfrac{1}{2+j\omega}$, $X(\omega)=\dfrac{1}{1+j\omega}$,

$$
Y(\omega)=\frac{1}{(2+j\omega)(1+j\omega)}=\frac{1}{1+j\omega}-\frac{1}{2+j\omega}
\ \Rightarrow\ y(t)=\left(e^{-t}-e^{-2t}\right)u(t).
$$

> **Çözüm b) (derste verilmedi):** Birim basamağın Fourier dönüşümü $U(\omega)=\pi\delta(\omega)+\dfrac{1}{j\omega}$'dır. Çarpım $Y(\omega)=H(\omega)U(\omega)=\pi H(0)\delta(\omega)+\dfrac{1}{j\omega(2+j\omega)}$ olur; $H(0)=\tfrac12$'dir. Basit kesirlerle $\dfrac{1}{j\omega(2+j\omega)}=\dfrac{1/2}{j\omega}-\dfrac{1/2}{2+j\omega}$. Böylece $Y(\omega)=\tfrac12\left[\pi\delta(\omega)+\dfrac{1}{j\omega}\right]-\tfrac12\cdot\dfrac{1}{2+j\omega}$ ve $y(t)=\tfrac12\left(1-e^{-2t}\right)u(t)$ bulunur. Kontrol: $t>0$ için $y'=e^{-2t}$, $y'+2y=e^{-2t}+1-e^{-2t}=1=x(t)$; basit kesir ayrışımı python ile sayısal olarak doğrulandı.

### Soru 3 (ekrandan, 00:40:00)

Soru 2a'daki sistemin $t=100$ ve $t=-300$ anlarındaki çıkışı nedir?

**Çözüm (derste verildi):** $y(100)=(e^{-100}-e^{-200})\,u(100)=e^{-100}-e^{-200}$ (çok küçük pozitif bir sayı). $t=-300$'de $u(-300)=0$ olduğundan $y(-300)=0$.

### Soru 4 (ekrandan, 00:45:00)

$x(t)=\cos(200\pi t)+\cos(400\pi t)$ işareti $f_s=1000$ Hz ile örnekleniyor. Örneklenmiş işaret nedir, örtüşme olur mu?

**Çözüm (derste verildi):** $t=n/1000$ yazılınca $x[n]=\cos(0.2\pi n)+\cos(0.4\pi n)$. $0.2\pi+2\pi k$ hiçbir tam sayı $k$ için $\pm0.4\pi$'ye (ya da onun $2\pi$ katlı kopyalarına) eşit olmadığından örtüşme olmaz. (Örnekleme teoremine göre en az $400$ Hz yeterlidir; bkz. Bölüm 8.2'deki ders sonrası not.)

### Soru 5 (ekrandan, 01:05:00)

$x(t)=x_1(t)+x_2(t)$, $x_1(t)=\cos(400\pi t)$, $x_2(t)=\cos(2400\pi t)$ işareti $f_s=1000$ Hz ile örnekleniyor. Ne olur?

**Çözüm (derste verildi):** $x_1[n]=\cos(0.4\pi n)$, $x_2[n]=\cos(2.4\pi n)=\cos(0.4\pi n)$. İki bileşen aynı sayısal frekansa düşer, birbirinden ayrılamaz: örtüşme oluşur. En yüksek bileşen $1200$ Hz olduğundan en az $2400$ Hz ile örnekleme gerekir.

### Soru 6 (derste sözlü, 01:06:45)

$\cos(1000\pi t)+\cos(2400\pi t)$ işareti en az kaç Hz ile örneklenmelidir?

**Çözüm (derste verildi):** Bileşen frekansları $500$ Hz ve $1200$ Hz'dir; en yüksek frekansın iki katı olan $2400$ Hz ile örneklenmelidir.

### Soru 7 (ekrandan, 01:00:00)

CD kalitesinde (44 100 örnek/s, 16 bit örnek, stereo) bir dakikalık ses kaç bayt yer kaplar?

**Çözüm (derste verildi, slayttaki değer):** $2\times\dfrac{16}{8}\times60\times44100=10\,584\,000$ bayt $\approx10.584$ MB.

### Soru 8 (derste sözlü, 00:51:37)

Örnekleme aralığı $T_s=125\ \mu s$ ise örnekleme frekansı nedir?

**Çözüm (derste verildi):** $f_s=1/(125\times10^{-6})=8000$ Hz $=8$ kHz.

### Soru 9 (ekrandan, 01:25:00)

100 Hz'lik kosinüs $f_s=125$ Hz ile örneklenince spektrumdaki çizgiler nereye düşer?

**Çözüm (derste verildi):** $\hat\omega=2\pi\cdot100/125=1.6\pi$. Eksi bileşen $-1.6\pi$'dedir. $2\pi$ kaydırılınca $1.6\pi\to-0.4\pi$ ve $-1.6\pi\to0.4\pi$ olur; temel aralıkta $\pm0.4\pi$'de katlanmış çizgiler görünür. Örnekleme hızı 200 Hz'in altında olduğu için işaret doğru geri çatılamaz.

### Soru 10 (derste sözlü, 01:54:00)

Periyodu $T_0=2\pi$ olan bir işaretin $f_0$ ve $\omega_0$ değerleri nedir? $T_0=5$ s olsaydı?

**Çözüm (derste verildi):** $T_0=2\pi$: $f_0=\dfrac{1}{2\pi}$ Hz, $\omega_0=1$ rad/s. $T_0=5$ s: $f_0=0.2$ Hz, $\omega_0=\dfrac{2\pi}{5}$ rad/s.

## Dersin Toparlaması

Bu derste Fourier dönüşümünün türev ve konvolüsyon özellikleri kullanılarak diferansiyel denklemle tanımlı DZD sistemlerin frekans yanıtı, dürtü yanıtı ve belirli girişler için çıkışı, hiç diferansiyel denklem çözmeden bulundu. Temel araçlar $H(\omega)=Y(\omega)/X(\omega)$ oranı, basit kesirlere ayırma ve $e^{-at}u(t)\leftrightarrow1/(a+j\omega)$ çiftiydi. Ardından örnekleme konusuna geçildi: düzgün örnekleme $x[n]=x(nT_s)$, normalize frekans $\hat\omega=2\pi f/f_s$ ve kosinüsün $2\pi$ periyodikliğinden doğan örtüşme ve katlanma olayları spektrum örnekleriyle incelendi. Sonuç, işaretin en yüksek frekans bileşeninin en az iki katı hızla örneklenmesi gerektiğiydi.

Uygulama tarafında DFT'nin doğrudan hesabının $O(N^2)$, FFT'nin $O(N\log N)$ olduğu, Octave'da `fft` ile genlik ve faz spektrumunun nasıl çizildiği, yankı sisteminin dürtü yanıtıyla konvolüsyon olarak nasıl uygulanacağı ve MATLAB'de döngü yerine vektörel işlemin neden çok daha hızlı olduğu gösterildi. Sonraki derste Fourier dönüşümünün yetmediği durumlar için sürekli zamanda Laplace dönüşümü, ardından ayrık zaman tarafı (Z dönüşümü) ele alınacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
